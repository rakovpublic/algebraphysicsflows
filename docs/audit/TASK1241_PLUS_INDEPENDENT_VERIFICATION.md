# TASK1241+ independent verification (Session 53)

`tools/task1241_plus_controls.py` (Fractions / sympy; numpy only for floating continuum checks; no Java) recomputes by different routes:

- closed forms D_k(alpha), gamma_k(alpha) from the Gram matrix of the causal simplex, Java values at six (k, alpha) points, square class of -gamma/D constant (2, 3, 3, 2) (T1245/T1246);
- intersection dimension via the sympy kernel of [B1 | -B2] and the Grassmann formula (T1244);
- Hurwitz eta(theta) = 1 - 2 theta and orientation reversal (T1251);
- equivariant index with complex characters (Atiyah-Bott) vs cohomology; |index| <= 1, character sum 0, det(1 - g) = 4, 3, 2, 1 (T1259);
- symbolic Einstein tensor for n = 2, 3, 4 and the frozen-fibre relation (T1255);
- cascade by permutation brute force (T1257); Omega^3 = 1 on a companion matrix (T1258);
- regular causal torus: Betti (1, 2, 1) by sympy ranks, lambda_1 = 4 - 2 sqrt 2 (N = 8) by numpy (T1263);
- 2D CDT mean slice length by numpy eigh (T1262);
- anomaly and Dynkin sums from the block table, b_3 = -29/3, b_2 = -35/6 (T1267/T1269);
- minimum vertex cut 6 by exhaustive search, edges parsed from the Java source (T1270).
