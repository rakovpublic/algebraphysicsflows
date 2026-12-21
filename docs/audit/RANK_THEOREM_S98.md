# RANK_THEOREM_S98 — compactification-rank theorem R1–R5 (T7749–T7770)

Typed result `fold-rank-theorem` (DERIVED): `RANK_THEOREM_R1_R4[n = 3: R1 PROVEN (2 <= q_shrink_fwd <= n-1, 1 <= q_shrink_bwd <= n-2; exhaustive rational box 5 points, bounds true); R2 ADM operator DERIVED (E22: S97 placeholder superseded); R3 q_fold = 1 HARD_CORE; R4 q_eff <= D-4 SOURCE_ENDPOINT_RULE; identification lemmas NOT_IDENTIFIED]`

## R1 (sign counts of nontrivial vacuum Kasner points)

Sum p = 1, sum p^2 = 1. (i) p_i <= 1 since p_i^2 <= sum p^2 = 1; (ii) nontrivial => no p_i = 1 (else the others vanish), so every p_i < 1; then sum p^2 = 1 = sum p forces sum p_i(1 - p_i) = 0 with p_i(1 - p_i) > 0 for 0 < p_i < 1 and < 0 for p_i < 0, so at least one p_i < 0; (iii) one positive entry p_j alone would give p_j = 1 - sum(neg) > 1, contradicting (i), so #pos >= 2; (iv) hence 1 <= #neg <= n - 2 and 2 <= #pos <= n - 1 for nontrivial points. Bounds attained by W1 = (-(n-2)/n, 2/n, ..., 2/n) and by a two-positive witness.

Certificate (n = 3): W1 = ['-1/3', '2/3', '2/3'], W2 = ['2/3', '-1/3', '2/3'], exhaustive box 5 points, bounds hold = True. Independent checker: witnesses, attainment for n = 3..10 and exhaustive rational boxes (n = 3, 4, 5) all pass (109/109).

## R2 (ADM linearisation)

Bianchi I vacuum, lapse N = 1, shift 0, g_ij = diag(exp(2 beta_i)), H_i = d beta_i/dt. R_ij = 0 gives d/dt(V H_i) = 0 with V = exp(sum beta); G_00 = 0 gives (sum H)^2 - sum H^2 = 0. Background beta_i = p_i ln t, H_i = p_i/t. Perturbation: dot(delta H_i) = -delta H_i (sum H) - H_i sum(delta H). In s = ln t with delta h = t delta H: d(delta beta)/ds = delta h, d(delta h)/ds = delta h - delta h - p (1^T delta h) = -p 1^T delta h. Full state matrix [[0, I], [0, -p 1^T]]; the S97 placeholder [[0, I], [0, -I - p 1^T]] is the delta H block A = -I - p 1^T in t-scaling, not the state operator in log time.

- A = −I − p1ᵀ: `DIAGONALISABLE[dim 3; rational eigenvalues [-2, -1] with algebraic multiplicities [1, 2]; residual factor degree 0; self-adjoint fast path not available]`
- constrained: `DIAGONALISABLE[dim 2; rational eigenvalues [-2, -1] with algebraic multiplicities [1, 1]; residual factor degree 0; self-adjoint fast path not available]`
- full log-time state: `NON_DIAGONALISABLE[dim 6; rational eigenvalues [-1, 0] with algebraic multiplicities [1, 5]; residual factor degree 0; self-adjoint fast path not available]`
- inner product: ONLY_INDEFINITE[G = diag(1/p)]; q_mode depends on the perturbation scaling (delta H vs delta h = t delta H): not invariant

## R3, R4

- R3: q_fold = 1 — **HARD_CORE** (elementary fold removes one direction (source rule, not derived)); quotes Q98-3.7.2c, Q98-311.
- R4: q_eff <= D - 4 — SOURCE_ENDPOINT_RULE (terminal 5 -> 4); table (D, bound) [[5, 1], [6, 2], [7, 3], [8, 4], [9, 5], [10, 6], [11, 7]].

## R5 (carrier transition)

`fold-kk-reduce`: `CARRIER_PRESERVED[K_{4,1},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]][1 step(s) from K_{5,0}; sum rule and full constraint transported exactly (polynomial identity); G'_{sigma sigma} = 2(d-2)/(d-3); vacuum preserved iff p_a = 0: true]` — see CARRIER_KK_S98.md.

## Identification lemmas

- q_fold = q_shrink: NOT_IDENTIFIED (q_shrink >= 2 forward for every nontrivial point while q_fold = 1 by R3; counterexample W1)
- q_fold = q_mode: NOT_IDENTIFIED (q_mode is scaling-dependent: n-1 vs 1 backward in delta H vs delta h; no native mode-to-fold map)
- q_fold = number of tied extents: NOT_IDENTIFIED (worked point (-1/3, 2/3, 2/3) has tie {2,3} of size 2 vs q_fold = 1; tie group S_2 does not select an axis)

## Worked point

p = ['-1/3', '2/3', '2/3']: q_shrink forward 2, backward 1; q_mode (δH, backward) 2; q_fold 1; tie stabiliser order 2; AXIS_SELECTION_RULE_ABSENT.

## The four quantities (Rule 158)

| quantity | meaning | value / range | provenance |
|---|---|---|---|
| q_mode | unstable/selected linear modes | scaling-dependent (δH vs δh) | DERIVED (R2) |
| q_shrink | shrinking extents, both orientations | 2..n−1 forward, 1..n−2 backward | PROVEN (R1) |
| q_fold | directions removed per elementary fold | 1 | HARD_CORE (R3) |
| q_eff | effective compactified directions after the cascade | ≤ min(D−4, j*) | CONDITIONAL (R4 + cascade) |

Both time orientations are reported (Rule 161); fixing future-pointing e₀ does not select expanding/contracting local data (AD-195 default).
