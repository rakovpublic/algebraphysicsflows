# Corrections C1–C12 (S97)

| Id | Correction | Resolved in | Verdict (first task) |
|---|---|---|---|
| C1 | R-ENT is not automatically dimensionally closed. | T7567, T7569 | CONDITIONAL[R-ENT: [chi] = L^0, [c_W] = L^3 for every k = 4..11 (matter summand matches the source's entropy density); a dimensionless chi needs [c_W] = L³, against the source's O(1) c_W] |
| C2 | Tidal operator is not ADM evolution linearisation. | T7597, T7598 | CONDITIONAL[UPDATE_OPERATOR_HOMOGENEOUS_ONLY[ADM Bianchi-I linearisation: spectrum t*lambda in {0 (x3, semisimple true), -1 (x2), -2 (x1)}; non-normal; direction-blind; constraint-reduced multipliciti |
| C3 | Kasner geometry does not specify content evolution. | T7601, T7602 | CONDITIONAL[chi_k(t) on a comoving Kasner box: geometry-only area A(t) exact; content (a) constant comoving S as a labelled FIXTURE, (b) no source content law found, (c) otherwise UNDERDETERMINED (C3) |
| C4 | Three ranks, not one. | T7632, T7634 | PROVEN[EventRankResult keeps q_mode, q_fold, q_eff and the tau provenance distinct (C4); 5 records] |
| C5 | Rank-q re-triggering uses rank-q couplings. | T7629, T7631 | CONDITIONAL[chi_(k-q)/chi_k = gamma_(k,q) (1 - f_(k,q)) R_S in R-ENT with gamma_(k,q) = G_(k-q)/G_k symbolic (C5); R-MASS needs a source shape scale R (UNDERDETERMINED)] |
| C6 | Avalanche timing is a three-case problem. | T7645 | UNDERDETERMINED[the Kasner avalanche needs the content law and the order of tau_retrig and tau_relax (three cases, C6): TIMING_ORDER_UNDERDETERMINED; fixture chains give (D, q_eff) [(5, 1), (6, 2), (7 |
| C7 | Kato transport requires a continuous gapped family. | T7654 | PROVEN[DISCRETE_PROJECTOR_TRANSPORT: intertwining True, isometric True, groupoid inverse True; Kato transport not applicable (no continuous gapped family, C7)] |
| C8 | Mumford supermodularity does not by itself give finitely many candidate subspaces. | T7673, T7674 | PROVEN[supermodularity of U -> sum dim(N_i ∩ U) (dim(N ∩ (U+V)) + dim(N ∩ U ∩ V) >= dim(N ∩ U) + dim(N ∩ V)); used for the uniqueness of vertex realisers, not for finiteness (C8)] |
| C9 | Kempf = HN is gated by model equivalence. | T7679, T7681 | NOT_DERIVED[model equivalence with the quiver HN problem not proved, so Kempf = HN stays EXTERNAL_COMPARATOR_ONLY (C9)] |
| C10 | Vinberg support is not a carrier. | T7692–T7702 | PROVEN[graded carrier construction: e_S = sum of the root vectors of S (Frenkel-Kac cocycle), graded closure Psi-hat, exact dimensions of c_0 and c_1] |
| C11 | AD-181 transcription repair is not an author decision. | T7580 | CONDITIONAL[positive super-energy candidate: T_0000 >= 0 on all fixtures (True); k = 4 Bel-Robinson fit verified (True); positivity for k > 4 cited (Senovilla), not derived; kept separate from the sig |
| C12 | Architecture roles are not to be blurred. | T7560 | PROVEN[registrar CCDRFinitePathAlgebra (registrar, not the domain Algebra; Rule 157); 20 S96 row ops; x -> true predicates in the S96 registrar before S97: 0; builders and domain algebras classified b |
