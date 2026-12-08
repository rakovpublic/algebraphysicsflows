"""Exact enumeration of induced factor sub-intersection forms of the supplied A6 descriptor."""
from fractions import Fraction
from itertools import combinations
import json

SIZES = [3, 2, 1, 1, 1, 1]
EDGES = [(0, 1), (2, 0), (3, 0), (1, 2), (2, 3), (2, 4), (3, 5)]


def rows():
    out = []
    for i, j in EDGES:
        out.append((i, j, 1))
        out.append((j, i, -1))
    return out


def q_for(subset):
    ids = sorted(subset)
    n = len(ids)
    q = [[Fraction(0) for _ in range(n)] for _ in range(n)]
    for i, j, eps in rows():
        if i in subset and j in subset:
            q[ids.index(i)][ids.index(j)] += Fraction(eps, SIZES[i] * SIZES[j])
    return q


def rank(q):
    a = [row[:] for row in q]
    n = len(a)
    m = len(a[0]) if n else 0
    r = 0
    for c in range(m):
        pivot = next((i for i in range(r, n) if a[i][c] != 0), None)
        if pivot is None:
            continue
        a[r], a[pivot] = a[pivot], a[r]
        pv = a[r][c]
        a[r] = [v / pv for v in a[r]]
        for i in range(n):
            if i != r and a[i][c] != 0:
                f = a[i][c]
                a[i] = [x - f * y for x, y in zip(a[i], a[r])]
        r += 1
    return r


def det(q):
    a = [row[:] for row in q]
    n = len(a)
    if n == 0:
        return Fraction(1)
    sign = 1
    d = Fraction(1)
    for c in range(n):
        pivot = next((i for i in range(c, n) if a[i][c] != 0), None)
        if pivot is None:
            return Fraction(0)
        if pivot != c:
            a[c], a[pivot] = a[pivot], a[c]
            sign = -sign
        pv = a[c][c]
        d *= pv
        for i in range(c + 1, n):
            if a[i][c] != 0:
                f = a[i][c] / pv
                a[i] = [x - f * y for x, y in zip(a[i], a[c])]
    return sign * d


def main():
    by_size = {}
    details = []
    for size in range(1, 7):
        counts = {}
        for subset in combinations(range(6), size):
            q = q_for(set(subset))
            r = rank(q)
            d = det(q) if size % 2 == 0 else Fraction(0)
            counts[r] = counts.get(r, 0) + 1
            details.append({"subset": list(subset), "size": size, "rank": r,
                            "det": str(d), "singular": r < size})
        by_size[str(size)] = {"by_rank": {str(k): v for k, v in sorted(counts.items())},
                              "count": sum(counts.values()),
                              "nondegenerate": sum(v for k, v in counts.items() if k == size)}
    summary = {
        "factor_sizes": SIZES,
        "edges": EDGES,
        "by_size": by_size,
        "every_odd_subset_singular": all(
            d["singular"] for d in details if d["size"] % 2 == 1),
        "nondegenerate_subsets": [d["subset"] for d in details if d["rank"] == d["size"]],
        "details": details,
    }
    import pathlib
    out = pathlib.Path(__file__).with_name("task102-counts.json")
    out.write_text(json.dumps(summary, indent=2) + "\n", encoding="utf-8")
    print(f"wrote {out}")


if __name__ == "__main__":
    main()
