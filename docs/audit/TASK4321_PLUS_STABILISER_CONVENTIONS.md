# Stabiliser conventions (Session 78, audit L3)

| Object | dim in so(10) | dim in k = so(10) ⊕ u(1) |
|---|---|---|
| e1 | 24 | 25 |
| [e1] | 25 | 26 |
| l | 15 | 16 |
| (e1, l) | 12 | 13 |
| ([e1], l) | 13 | 14 |
| ([e1], [e2]) | 13 | 14 |
| (e1, e2) | 11 | 12 |
| (e1, [e2]) | 12 | 13 |

- g'' (12) = Stab_so10(e1, l) = Stab_k([e1], [e2]) ∩ ker Tr_W ∩ ker Tr(P½(e1) ·); Stab_k(p) = H (13).
- Charge convention: labels are eigenvalues of −iX; T3R normalised +½ on e1, B−L = −1 on L; Y = −T3R + (B−L)/2 (standard Y = T3R_std + (B−L)/2 with T3R_std = −T3R).

Source: `CCDRFinitePath.line-stabiliser-78` rows 4332–94332; independent Python check T4331/T4332.
