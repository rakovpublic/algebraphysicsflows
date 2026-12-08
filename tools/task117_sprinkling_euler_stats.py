"""Task117 (P2/P5) NUMERICAL evidence: order-complex homology of random 2-dimensional
orders (uniform sprinklings into the interior of a 1+1 causal diamond = uniformly random
permutation orders). Euler characteristics are EXACT (alternating chain counts). Betti numbers use ranks
modulo the prime 2^31-1; a rank mod p is <= the rational rank, so they are upper bounds
for the rational Betti numbers (equal unless p divides a torsion-related minor).
Seeded and reproducible. Statistical evidence only, not a proof.
Usage: python3 tools/task117_sprinkling_euler_stats.py --output out.json
"""
import argparse, json, random, statistics
P = 2147483647

def rank_mod(rows):
    piv = {}; r = 0
    for row in rows:
        row = {c: v % P for c, v in row.items() if v % P}
        while row:
            c = min(row)
            if c in piv:
                prow = piv[c]; f = row[c]
                for cc, vv in prow.items():
                    row[cc] = (row.get(cc, 0) - f * vv) % P
                    if row[cc] == 0: del row[cc]
            else:
                inv = pow(row[c], P - 2, P); piv[c] = {cc: vv * inv % P for cc, vv in row.items()}; r += 1; break
    return r

def betti(n, prec):
    chains = [[(a,) for a in range(n)]]
    while True:
        nxt = [c + (b,) for c in chains[-1] for b in range(n) if prec(c[-1], b)]
        if not nxt: break
        chains.append(nxt)
    idx = [{c: i for i, c in enumerate(L)} for L in chains]
    ranks = [0] * (len(chains) + 1)
    for k in range(1, len(chains)):
        ranks[k] = rank_mod([{idx[k-1][c[:o] + c[o+1:]]: (1 if o % 2 == 0 else -1) for o in range(len(c))} for c in chains[k]])
    return [len(chains[k]) - ranks[k] - ranks[k+1] for k in range(len(chains))], [len(L) for L in chains]

def main():
    ap = argparse.ArgumentParser(); ap.add_argument("--output", required=True); ap.add_argument("--seed", type=int, default=11)
    a = ap.parse_args(); random.seed(a.seed); out = {"seed": a.seed, "method": "random permutation orders, Betti via ranks mod 2^31-1", "sizes": {}}
    for n, trials in ((8, 200), (12, 200), (16, 200), (20, 80)):
        chis, cap, top = [], 0, 0
        for _ in range(trials):
            p = list(range(n)); random.shuffle(p)
            b, c = betti(n, lambda x, y: x < y and p[x] < p[y])
            chi = sum((-1) ** k * x for k, x in enumerate(c))
            assert chi == sum((-1) ** k * x for k, x in enumerate(b))
            chis.append(chi)
            ev = sum(x for k, x in enumerate(b) if k % 2 == 0); od = sum(x for k, x in enumerate(b) if k % 2 == 1)
            cap += (ev >= 2 or od >= 2); top = max(top, max([k for k in range(len(b)) if b[k] > 0]))
        out["sizes"][str(n)] = {"trials": trials, "chi_mean": statistics.mean(chis), "chi_sd": statistics.pstdev(chis), "chi_min": min(chis),
                                "chi_max": max(chis), "fraction_chi_not_1": sum(1 for x in chis if x != 1) / trials,
                                "fraction_capacity_bev_or_bodd_ge_2": cap / trials, "max_homology_degree": top}
    json.dump(out, open(a.output, "w"), indent=1); print(json.dumps(out, indent=1))

if __name__ == "__main__":
    main()
