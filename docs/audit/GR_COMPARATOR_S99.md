# GR comparator suite S99 (EXTERNAL_COMPARATOR, firewall-flagged)

Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

| comparator | input | status | closes native arrow | explains N <= 11 |
|---|---|---|---|---|
| fold-gr-comparator | [1, -1/3, 2/3, 2/3] | BKL_BOUNCE[axis 1 (p_a < 0): p' = [1, 0, 0]; constraints preserved true; formula = Bianchi-II orbit endpoint = DeWitt wall reflection: true; bounce (dimension unchanged)] | False | False |
| fold-gr-comparator | [2, 10, -5421/14545, -5421/14545, -4776/ | BILLIARD[D = 11: witness STABLE (min gravitational wall 506/14545 > 0); D <= 10: no stable vacuum Kasner point (Demaret-Henneaux-Spindel, EXTERNAL_THEOREM); FIREWALL: not an explanation of N <= 11] | False | False |
| fold-gr-comparator | [3, 11] | QUIESCENCE_COMPARATOR[{d=11, isotropic_point=[1/10, 1/10, 1/10, 1/10, 1/10, 1/10, 1/10, 1/10, 1/10, 1/10], scalar_energy=9/10, min_wall=9/10, quiescent=true, provenance=EXTERNAL_COMPARATOR[Andersson-R | False | False |
| fold-gr-comparator | [4, 5, -1/2, 1/2, 1/2, 1/2, 0] | KK_LANDING_COMPARATOR[{d=5, axis=1, p_out=[1/3, 1/3, 1/3], all_positive_out=true, region_condition=true, equivalence_holds=true, proof=p'_i = ((d - 3) p_i + p_a) / (d - 3 + p_a) with d - 3 + p_a > 0 ( | False | False |

- Bianchi II (`ConstrainedEvolutionSystem.bianchi-ii-system > flow`): `NOT_INTEGRABLE_EXACTLY[NO_EXTENT_RATE_PAIRS; no rational closed form from the field structure]`; constraint preservation `CONSTRAINTS_PRESERVED[L_F h_j in (h_1..h_k) over Q, 2 certificates]`.
- G1 genericity: `GENERICITY[tie locus {p_a = p_b} (and equal extents at the trigger) is a proper algebraic subset of C_D, invariant under the flow (rates constant on C_D); generic data have a unique shortest axis; supports, never derives, q = 1; ties at this point [2=3]]`
- G2 tie orbit: [4, -1/3, 2/3, 2/3]: `TIE_ORBIT[0 tied pairs; isometric 0; failing 0: the post-fold state is unique up to isometry, so a tie does not need a selection rule; G2 is not a selection rul`; [4, 0, 0, 1]: `TIE_ORBIT[0 tied pairs; isometric 0; failing 0: the post-fold state is unique up to isometry, so a tie does not need a selection rule; G2 is not a selection rul`; [5, 0, 0, 0, 1]: `TIE_ORBIT[3 tied pairs; isometric 3; failing 0: the post-fold state is unique up to isometry, so a tie does not need a selection rule; G2 is not a selection rul`; [7, 0, 0, 0, 0, 0, 1]: `TIE_ORBIT[10 tied pairs; isometric 10; failing 0: the post-fold state is unique up to isometry, so a tie does not need a selection rule; G2 is not a selection r`

Comparator-to-theorem map: the BKL bounce is a wall reflection (n unchanged), not a fold; the billiard D = 11 threshold is recorded with the firewall (no inference to N <= 11); scalar
quiescence is a truncated statement; KK landing holds iff p_i > -p_a/(d-3). None closes a STRICT arrow (Rule 174).
