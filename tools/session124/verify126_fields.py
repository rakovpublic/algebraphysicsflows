#!/usr/bin/env python3
"""Check the field witness by exact evaluation/degree bounds on raw coefficients."""
from fractions import Fraction as Q
from hashlib import sha256
import json
from pathlib import Path


def evaluate(coeffs, x):
    return sum(a*x**i for i,a in enumerate(coeffs))


def main():
    # Three distinct samples determine a quadratic difference identically.
    reset, field, normal, field_factor, post_factor = (0,0,1), (0,1), (-1,1), (0,1), (1,1)
    points = [Q(-3,2), Q(1), Q(5,2)]
    assert len(set(points)) == 3
    rows = []
    for x in points:
        post = evaluate(reset,x)
        n = evaluate(normal,x)
        delta = post-evaluate(field,x)
        assert delta == evaluate(field_factor,x)*n
        assert post-1 == evaluate(post_factor,x)*n
        rows.append(dict(x=str(x),pre_constraint_residual=str(n),ambient_field_residual=str(delta)))
    assert any(r['ambient_field_residual']!='0' for r in rows)
    assert any(evaluate(reset,x)-x != evaluate(post_factor,x)*evaluate(normal,x) for x in points)
    assert any(evaluate(reset,x)-x != evaluate(field_factor,x)*(x-2) for x in points)
    # A lone coincidence at x=1 cannot imply an ambient identity; the polynomial samples exclude it.
    assert evaluate(reset,Q(1)) == 1 and evaluate(reset,Q(2)) != 2
    inputs=['groupimp/src/main/java/mathematics/topology/ResetFieldTransferCertificate.java',
            'groupimp/src/test/java/mathematics/jordan/ResetFieldRankRecordTest.java']
    print(json.dumps(dict(scope='degree-two declared coordinate fixture only, not native transport',
                          rows=rows,controls=['wrong multiplier','wrong affine constraint constant','point-only coincidence'],
                          inputs_sha256={p:sha256(Path(p).read_bytes()).hexdigest() for p in inputs},
                          checker_sha256=sha256(Path(__file__).read_bytes()).hexdigest()), indent=2,sort_keys=True))


if __name__ == '__main__':
    main()
