# TASK1151+ independent verification (Session 50)

`tools/task1151_plus_controls.py` recomputes, without the Java engine:

- sympy Einstein-tensor divergence of Bianchi-I (n = 2, 3) = 0 (T1154);
- sympy RVM dilution exponent (D-1)(1+w)(1-nu), incl. 99/25 (T1153);
- sympy KK reduction of independent explicit metrics (d = 2, F != 0) = R_d - 2 box phi/phi - phi^2 F^2/4 (T1162);
- sympy RVM fixed points 1/4, 3/4 (T1156);
- numpy Kronecker Clifford matrices D = 2..10 (T1170);
- mpmath Hurwitz-zeta eta invariants and spectral flow (T1172);
- Fraction BD next-order constants (T1179) and numpy centraliser dimensions (T1178);
- DFS cascade reachability (T1161);
- mpmath: max g on [16, 30] = -10.3755 < -10.0755 (Java bound), sup|h| = 131.09 < 131.69, exact G_l by Legendre quadrature (l = 300, 450) negative with |G_l - g - h/l| = O(1/l^2) << E* = 7.707 (T1180).
