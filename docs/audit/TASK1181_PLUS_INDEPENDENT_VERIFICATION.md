# TASK1181+ independent verification (Session 51)

`tools/task1181_plus_controls.py` recomputes, without the Java engine and by different routes:

- crystallographic restriction via psi(n) from Euler phi on prime powers (rank 3: 5 orders; rank 4: 9 orders up to 12) (T1190);
- slice automorphism orders 120 / 384 / 48 / 200 / 384 (C4*C4 = 16-cell) by facet-preserving vertex permutations (T1191);
- the KK chain rule by explicit sequential Weyl rescaling in sympy: every radius exponent = -2/(D-k-2) for D = 5..12 (T1185);
- BD coefficients from the product form of the vanishing polynomial (d = 2, 4, 6; sum zero for d = 8) (T1207);
- Gauss-Bonnet sum (6 - deg) = 6 chi on the icosahedron and a torus (T1198);
- Hantzsche-Wendt torsion-freeness by the diagonal fixed-point criterion (T1190);
- Epstein ordering Z_hex < Z_square < Z_rect for D = 3, 5, 8 (T1204);
- N* = 168, 1130, 30 from Vol(S^n) (T1187);
- the degree-30 CFS witness: g_l >= 0 and L - g > 0 on a 200001-point grid; the LP re-solved with HiGHS at degrees 30 and 40 differs by < 1e-6 and stays below 0.960767 (T1208).
