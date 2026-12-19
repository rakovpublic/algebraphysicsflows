# Q_CARRIER_ORIENTATION_S93 — E_coll → Q constructions, Hom no-go, operator determinant (T6971–T6990)

**Q-carrier (T6979): HOM_NO_GO[no native SO(n) -> U(5) homomorphism: linear and bilinear maps vanish]; Clifford / projection CONDITIONAL on iota; incidence fibre dim 6**

**ORIENTATION (T6986): ORIENTATION_NOT_DERIVED[native determinant line real-positive on every cycle; SAME_ROLE -1 not reproduced; w1 = 0 (no global obstruction)]**

## Hom spaces (Hom_(so(n) × u(5)))
| n | kind (1 Λ²→Λ², 2 Sym²→Sym², 3 Sym²→End) | dim |
|---|---|---|
| 2 | 1 | 0 |
| 2 | 2 | 0 |
| 2 | 3 | 1 |
| 3 | 1 | 0 |
| 3 | 2 | 0 |
| 3 | 3 | 1 |
| 4 | 1 | 0 |
| 4 | 2 | 0 |
| 4 | 3 | 1 |

## Determinant holonomy on triangles / fundamental cycles
| cycles | positive | zero | negative | non-real |
|---|---|---|---|---|
| 94 | 92 | 2 | 0 | 0 |
| 65 | 61 | 4 | 0 | 0 |

w₁ of the native determinant line vanishes (global statement); the SAME_ROLE −1 local system is tested separately and is not reproduced (Rule 103).

## Non-claims (T6987)
- the orientation of E_coll does not orient Q
- a chosen order of two projective lines is not chirality
- Segre scalars are representative-dependent (Rule 93)
- w1 = 0 of the native determinant line is a global statement; the absent SAME_ROLE local system is tested separately (Rule 103)

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6971 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[typing: S_x real (AD-130), L_x complex with sigma; L cap sigma L = 0 at 81/81] |
| T6972 | ★ | CONDITIONAL | PREMISE_SUPPLIED | CONDITIONAL_CONSTRUCTION[pi_L(span_C(iota u, iota v)): real-injective at 81/81; requires an embedding iota: S_x -> sigma-real form (none native)] |
| T6973 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[U(5)-equivariant: 18/18] |
| T6974 | ★ | NOT_DERIVED | FINITE_COMPUTATION | Q_NOT_DERIVED[recovery without Q 0/129; 129/129 only with Q supplied (circular)] |
| T6975 | ★ | PROVEN | THEOREM | PROVEN[incidence fibre: L containing a fixed isotropic line form a 6-dimensional locus of OG+(5,10) (dim 10); not a point] |
| T6976 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[dim(L cap E_C) <= 1 for real 2-planes E (max 1 over 54); never a 2-plane] |
| T6977 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | HOM_NO_GO[linear: Hom_(so(n) x u(5))(C^n, C^5) = 0, n = 2..4] |
| T6978 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | HOM_NO_GO[bilinear: Lambda^2 -> Lambda^2 C^5 0, Sym^2 -> Sym^2 C^5 0, Sym^2 -> End C^5 1 (delta -> id, no 2-plane); n = 2..4] |
| T6979 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | HOM_NO_GO[no native SO(n) -> U(5) homomorphism: linear and bilinear maps vanish]; Clifford / projection CONDITIONAL on iota; incidence fibre dim 6 |
| T6980 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[native operator family: J_x at 81 vertices; projection transport invertible on 127/129 edges] |
| T6981 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[Pfaffian / OG+ family parity constant: 81/81 (16 complexes)] |
| T6982 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[det-holonomy: triangles 92 positive, 2 zero, 0 negative, 0 non-real (of 94); fundamental cycles 61 positive, 4 zero (of 65)] |
| T6983 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[native sign equals the SAME_ROLE monodromy -1 on 0/94 triangles] |
| T6984 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[sigma involutive; sigma L cap L = 0 at 81/81; sigma-induced cocycle constant] |
| T6985 | ★ | NOT_DERIVED | FINITE_COMPUTATION | NOT_REPRODUCED[SAME_ROLE -1 from native candidates: 0/94] |
| T6986 | ★ | NOT_DERIVED | FINITE_COMPUTATION | ORIENTATION_NOT_DERIVED[native determinant line real-positive on every cycle; SAME_ROLE -1 not reproduced; w1 = 0 (no global obstruction)] |
| T6987 |  | PROVEN | FINITE_COMPUTATION | PROVEN[the orientation of E_coll does not orient Q; a chosen order of two projective lines is not chirality; Segre scalars are representative-dependent (Rule 93); w1 = 0 of the native determinant line is a global statement; the absent SAME_ROLE local system is tested separately (Rule 103)] |
| T6988 |  | PROVEN | THEOREM | PROVEN[check_independent93 area F: 1/1 (Hom spaces by own representation code); Lean (version 4.15.0) core certificates] |
| T6989 |  | PROVEN | FINITE_COMPUTATION | PROVEN[16 Block F verdicts carry provenance codes] |
