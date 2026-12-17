# PR-OCT-1 — line <-> (sigma, ±J6) <-> octonionic unit; point <-> SU(2)_R unit; left-right reading

Operation: `CCDRFinitePath.octonion-unit-78`; tasks: T4338, T4339, T4340, T4344, T4346, T4352.

Session 78 pre-registration (prompt section 0.9: S78-PREREG commit, strict ancestor of every result commit; first parent f4cdfe22 = live public HEAD, second parent cd82deed = verified Session 77 bundle tip). Written before any Session 78 implementation code exists and before any statistic below is evaluated. Never edited after its result is known: revisions are new files with new ids. Infrastructure known before registration (disclosed): Session 69-77 objects (W = C^16 bi-Cayley Peirce-1/2 triple, k = so(10)+u(1) (46), so(10) (45), g'' (12), Stab_k(p) (13), frame e1, e2 (q-colinear weight pair), f1, A0 = C^10, q (covector-valued, S77), Phi, real structure c, S77 isotropy strata, S77 composite connection and carriers, S77 6Y lattice), the audit findings L1-L10 of the S77 audit, and the expectations written in the prompt. Toolchain probes only reproduced previously certified facts. Provenance (section 0.10): each principle is a test hypothesis and not a native constraint. AD-13 structural mode applies.

## Definitions (fixed before computation)
- Line l = span(e1, e2); N = L(e1) cap L(e2) (isotropic 3-plane of A0, S77); sigma = (V6 = N + cN, V4 = V6^perp) with c the native real structure of A0; J6 = +i on N, -i on cN.
- Stabilisers are taken as real coefficient subspaces of so(10) (45) and k (46); projective (line / subspace) and vector conventions are always both stated (STABILISER_CONVENTIONS).
- Left/right ideals of Stab(l): su(2)_R := the simple ideal acting non-trivially on P(l); su(2)_L := the 3-dim ideal acting trivially on P(l) and on N; su(3) := the remaining simple ideal.
- E22 / X10: the Albert-frame real unit n in A0 (stabiliser so(9) = Stab_f4(E22), dim 36), found from the native frame vectors E00, E11 and c.
- DVT comparison subalgebra: Stab_so10(n) cap Stab_so10(l) for n in V4 (line compatible with the frame).

## Competing outcomes
- LR-T: Stab_so10(l) = su(3) + su(2) + su(2) + u(1) (15), Stab_k(l) = 16, P(l) = SU(2)_R/U(1), su(2)_L fixes every point of l / LR-F (any other decomposition or action).
- OC-1: line <-> (sigma, J6) bijective with sign (l_N <-> +J6, l_cN <-> -J6) / OC-2: (sigma, J6) loses data / OC-3: sign not determined.
- OU-a: the line alone determines E22 (n) / OU-b: it does not, so the octonionic reading is CONDITIONAL_ON[X10].
- DVT-1: Stab(n, l) conjugate to g'' (same fixed vectors in W and A0) / DVT-2: same abstract type, not conjugate (fixed vectors differ) / DVT-3: different type.
- PT-1: point on l <-> complex structure J4 in su(2)_R (L(e1) cap V4_C = +i eigenspace) / PT-2: fails.
- ID-1: the point breaks su(2)_R only (su(2)_L survives in g'') / ID-2: breaks su(2)_L / ID-3: other. OUT-1: an element of Stab_SO(10)(l) exchanging the two ideals exists natively on W / OUT-2: none (exchange requires O(10) \ SO(10), which swaps the half-spinors).
- JC: pairs on l are (i) all q-colinear and Jordan collinear exactly when h-orthogonal, (ii) q-colinear but never Jordan collinear, (iii) other. Decided exactly.
- BR (T4352): Spin(10) Weyl restricted to the repository Spin(9) = Stab(n) is irreducible (BR-T) / reducible (BR-F); the Spin(2m+1) -> Spin(2m) splitting is checked on explicit Clifford models m = 2..5.

An equivalence moves a gap; it never supplies a native source.
