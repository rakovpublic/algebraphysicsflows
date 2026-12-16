#!/usr/bin/env python3
"""Session 73 independent checks of the selector-pair structure (no Java): the u(5)-model of W = L^0 + L^2 + L^4 (C^5).

Under E6 > SO(10) x U(1) the 16 carries a single U(1) charge, so stab_k(e1) (e1 = the L^0 vacuum) acts on L^2 C^5 and L^4 C^5 naturally (the
det^{-1/2} twist of the spinor action is cancelled by the k-centre). The Peirce spaces of e1 are then the L-grading (dims 1, 10, 5) and the
isotropy algebras of second selectors are stabilisers in u(5) of 2-vectors (V1 = L^2) or 4-vectors (V0 = L^4 = C^5*). Computed numerically by SVD rank
over the 25-dim real Lie algebra u(5); exact integers are expected."""
import itertools, json, sys
import numpy as np

n = 5
def basis_u5():
    B = []
    for i in range(n):
        M = np.zeros((n, n), complex); M[i, i] = 1j; B.append(M)
    for i, j in itertools.combinations(range(n), 2):
        M = np.zeros((n, n), complex); M[i, j] = 1; M[j, i] = -1; B.append(M)
        M = np.zeros((n, n), complex); M[i, j] = 1j; M[j, i] = 1j; B.append(M)
    return B
U5 = basis_u5(); assert len(U5) == 25
def wedge_basis(k): return list(itertools.combinations(range(n), k))
def ext_action(A, k):
    idx = wedge_basis(k); pos = {s: t for t, s in enumerate(idx)}; M = np.zeros((len(idx), len(idx)), complex)
    for c, s in enumerate(idx):
        for slot in range(k):
            for r in range(n):
                a = A[r, s[slot]]
                if a == 0: continue
                t = list(s); t[slot] = r
                if len(set(t)) < k: continue
                perm = sorted(range(k), key=lambda q: t[q]); sign = np.linalg.det(np.eye(k)[perm]); M[pos[tuple(sorted(t))], c] += sign * a
    return M
ACT = {k: [ext_action(A, k) for A in U5] for k in (2, 4)}
def vec2(pairs):
    v = np.zeros(10, complex); idx = {s: t for t, s in enumerate(wedge_basis(2))}
    for (i, j), c in pairs: v[idx[(i, j)]] += c
    return v
def vec4(c5):
    v = np.zeros(5, complex); idx = {s: t for t, s in enumerate(wedge_basis(4))}
    for missing, c in c5: v[idx[tuple(x for x in range(5) if x != missing)]] += c
    return v
def stab(v2=None, v4=None):
    cols = []
    for a in range(25):
        parts = []
        if v2 is not None: parts.append(ACT[2][a] @ v2)
        if v4 is not None: parts.append(ACT[4][a] @ v4)
        x = np.concatenate(parts); cols.append(np.concatenate([x.real, x.imag]))
    M = np.array(cols).T; s = np.linalg.svd(M, compute_uv=False); r = int((s > 1e-9 * max(1, s[0])).sum()); return 25 - r
out = {
    "peirce_dims": [1, len(wedge_basis(2)), len(wedge_basis(4))],
    "colinear_e2_decomposable": stab(v2=vec2([((3, 4), 1)])),
    "orthogonal_f_in_V0": stab(v4=vec4([(0, 1)])),
    "rank4_equal": stab(v2=vec2([((0, 1), 1), ((2, 3), 1)])),
    "rank4_unequal": stab(v2=vec2([((0, 1), 1), ((2, 3), 0.5)])),
    "mixed_V1_plus_V0": stab(v2=vec2([((3, 4), 1)]), v4=vec4([(0, 1)])),
}
out["pr_min_removed"] = {"orthogonal": 25 - out["orthogonal_f_in_V0"], "colinear": 25 - out["colinear_e2_decomposable"]}
# P7 frustration: orthogonality graph on the rank-1 labels {e1, e2, v, w} of the quadrangle frame is a perfect matching (e1-w, e2-v): triangle-free
labels = ["e1", "e2", "v", "w"]; orth = {("e1", "w"), ("e2", "v")}
tri = [t for t in itertools.combinations(labels, 3) if all(tuple(sorted(p, key=labels.index)) in orth for p in itertools.combinations(t, 2))]
out["orthogonality_triangles"] = len(tri)
expect = {"peirce_dims": [1, 10, 5], "colinear_e2_decomposable": 12, "orthogonal_f_in_V0": 16, "rank4_equal": 11, "rank4_unequal": 7, "orthogonality_triangles": 0,
          "pr_min_removed": {"orthogonal": 9, "colinear": 13}}
ok = all(out[k] == v for k, v in expect.items())
out["ok"] = ok
print(json.dumps(out)); sys.exit(0 if ok else 1)
