#!/usr/bin/env python3
"""Exact independent replay for the T15740 reduced-balance counterexamples."""
from fractions import Fraction as Q
from hashlib import sha256
import json
from pathlib import Path


def convolution(a, b):
    out = [Q(0)] * (len(a) + len(b) - 1)
    for i, x in enumerate(a):
        for j, y in enumerate(b):
            out[i+j] += x*y
    return out


def evaluate(coefs, t):
    out = Q(0)
    for x in reversed(coefs):
        out = out*t + x
    return out


def jet(num, den, k):
    result = []
    for i in range(k+1):
        result.append(((num[i] if i < len(num) else 0) -
                       sum(den[j] * result[i-j] for j in range(1, min(i+1, len(den))))) / den[0])
    return result


def main():
    cases = []
    for k, x, t in [(0, Q(1, 3), Q(1, 2)), (1, Q(7, 10), Q(3, 2)),
                    (4, Q(1, 2), Q(2, 3)), (8, Q(0), Q(5, 2))]:
        den = [Q(1)]
        for _ in range(k+1):
            den = convolution(den, [Q(1), Q(1)])
        power = [Q(1)]
        for _ in range(k):
            power = convolution(power, [Q(1), Q(1)])
        base = convolution([x, Q(1)], power)
        c = (1-x) * evaluate(power, t) / t**(k+1)
        hit = base[:]
        hit[-1] += c
        assert jet(base, den, k) == jet(hit, den, k)
        assert jet(base, den, k+1) != jet(hit, den, k+1)
        for num in (base, hit):
            for u in (Q(0), t/2, t, 2*t):
                derivative = evaluate([i*a for i,a in enumerate(num) if i], u) * evaluate(den, u)
                derivative -= evaluate(num, u) * evaluate([i*a for i,a in enumerate(den) if i], u)
                assert derivative > 0
        assert all(evaluate(base,u) < evaluate(den,u) for u in (t/2,t,2*t))
        assert evaluate(hit,t) == evaluate(den,t)
        assert evaluate(hit,t/2) < evaluate(den,t/2) and evaluate(hit,2*t) > evaluate(den,2*t)
        wrong_time = hit[:]
        wrong_time[-1] += c
        assert evaluate(wrong_time,t) != evaluate(den,t)
        wrong_jet = hit[:]
        wrong_jet[0] += c
        assert jet(wrong_jet,den,k) != jet(base,den,k)
        cases.append({'jet_order':k, 'initial_chi':str(x), 'first_hit_time':str(t),
                      'chosen_coefficient':str(c), 'controls': ['wrong-time coefficient', 'wrong initial jet']})
    quotes_path = 'docs/audit/evidence/session99/preregistration/SOURCE_QUOTES_S99.json'
    quotes = {q['id']: q for q in json.loads(Path(quotes_path).read_text())['quotes']}
    occupancy = quotes['Q99-3.7.2a']
    assert sha256(occupancy['text'].encode()).hexdigest() == occupancy['line_sha256']
    assert 'ρ_matter' in occupancy['text'] and 'ρ_entropy' not in occupancy['text']
    matter, entropy = (Q(1), Q(2)), (Q(2), Q(1))
    assert matter.index(min(matter)) != entropy.index(min(entropy))
    inputs = [quotes_path, 'docs/audit/session126/DERIVATION.md',
              'groupimp/src/main/java/mathematics/topology/FoldEventTheory.java',
              'groupimp/src/main/java/mathematics/topology/SourceMechanismCertificate.java']
    print(json.dumps({'scope':'rational controls for reduced balance only; not native solutions',
                      'cases':cases, 'cases_passed':len(cases), 'corruption_controls':2*len(cases),
                      'occupancy_quote':occupancy['id'], 'occupancy_quote_line_sha256':occupancy['line_sha256'],
                      'occupancy_scope':'quoted density verified; declared two-site reversal only',
                      'inputs_sha256': {p:sha256(Path(p).read_bytes()).hexdigest() for p in inputs},
                      'checker_sha256': sha256(Path(__file__).read_bytes()).hexdigest()}, indent=2, sort_keys=True))


if __name__ == '__main__':
    main()
