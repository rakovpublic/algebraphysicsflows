# TASK1211+ independent verification (Session 52)

`tools/task1211_plus_controls.py` (exact Fractions, no Java) recomputes by different routes:

- an own Cayley–Dickson implementation of Q(i) ⊗ H ⊗ O: left-ideal ranks O e = 8, (C ⊗ O) e = 8, principal ideal 32; Der(O) fixing e_l = 8 (fixing 1: 14) (T1214/T1215);
- from the matrix fixture `session52_p1_dixon_matrices.txt` (35 matrices dumped from the Java model): J² = −12 vs −1, square classes 3 vs 1; commutant dimensions 24, 16, C(J, weak) = 4; 4 singlets (T1213/T1216/T1217);
- closed forms γ_k(α): square class 2 or 3 whenever the Euclidean determinant is a square, on a 199-point α grid (T1213);
- the cubic anomaly on P identically 0 (sympy), all four anomalies on 80 integer rays, kernel orders 6/6/1/3/2/1 by enumeration (T1218/T1219/T1222);
- Higgs charge |p| on every D0 pair, sin²θ = 1/(2 + 6(q/p)²), b = (−29/3, −35/6, 43/18) (T1225/T1230);
- the KK operator identity D² − D_M² − D_F² = εkJc Σγ_μγ_3∂_μm by sympy with generic m, A1, A2 (T1220);
- tower index Π s_j with an independent block order and under refinement (T1221/T1238);
- holonomy census 216/48/48/0/40 and r = 2, B = 2 control (T1227);
- the Bianchi identity for N = 2, 3, 4 and the frozen-fibre relation (T1234);
- the minimum vertex cut {2, 8, 16, 19} by brute force over subsets; area-law KK invariance; N_B = 45, N_F = 64; Poincaré polynomial (T1212/T1236/T1237/T1224).
