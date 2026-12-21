# CARRIER_KK_S98 — post-fold carrier by KK reduction (T7771–T7780)

`fold-kk-reduce` (SOURCE_CONDITIONAL): `CARRIER_PRESERVED[K_{4,1},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]][1 step(s) from K_{5,0}; sum rule and full constraint transported exactly (polynomial identity); G'_{sigma sigma} = 2(d-2)/(d-3); vacuum preserved iff p_a = 0: true]`

## Derivation

ds_d^2 = e^{-2 sigma/(d-3)} g_E + e^{2 sigma}(dx_a + A)^2 with sigma = ln R_a, A = 0 for diagonal Kasner; g_{d-1,E} = e^{2 sigma/(d-3)} g_hat with g_hat the induced (d-1)-metric; lapse becomes t^{p_a/(d-3)} so d tau = t^{p_a/(d-3)} dt, tau ~ t^s, s = 1 + p_a/(d-3); spatial factors t^{2 p_i + 2 p_a/(d-3)} = tau^{2 p'_i}; reduced action R - (1/2) G_AB d phi d phi - ((d-2)/(d-3)) (d sigma)^2 - (1/4) e^{2 sigma (d-2)/(d-3)} F^2, so G'_{sigma sigma} = 2(d-2)/(d-3) and the old block is preserved; in tau: phi^A = (v^A/s) ln tau, sigma = (p_a/s) ln tau.

## Chain

| carrier | d | exponents p | scalar velocities v | field metric G | constraint | q_shrink t→0 | q_shrink t→∞ |
|---|---|---|---|---|---|---|---|
| K_{5,0} | 5 | ['-1/2', '1/2', '1/2', '1/2'] | [] | [] | True | 3 | 1 |
| K_{4,1} | 4 | ['1/3', '1/3', '1/3'] | ['-2/3'] | [['3']] | True | 3 | 0 |

Denominator d−3+p_a = 3/2 (lower bound from the full constraint first: p_a ≥ -1/2; C15). Constraint and sum identities exact: True, True. Renormalised exponents: False.

## Not derived (scope of SOURCE_CONDITIONAL)

- background_vector: A_mu = 0 (diagonal Kasner)
- vector_fluctuations: NOT_REMOVED
- massive_KK_tower: TRUNCATED_NOT_SHOWN_ABSENT
- radius_stabilisation: NOT_DERIVED
- matter_content: NOT_DERIVED
- truncation_consistency_beyond_sector: NOT_DERIVED
- fold_is_circle_reduction: SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]
- later_stage_compactification: ASSUMED_PER_STAGE (not inherited)

Independent checker: KK map constraint/closure on 4 carriers (19 axis reductions) and p_a lower bounds d = 5..11 pass.
