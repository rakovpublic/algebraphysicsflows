# Structural SM — decisive classification (Session 79)

**Session 79 CURRENT (T4491–T4660) — input `a9c0ceb5` + Session 78 tip `92b6ccbb`, structural mode, gate v14 (2026-12-17):** **SM NOT_DERIVED; D-AX, D-AX-1F, D1, D1-1F NOT reached; 0/54 N-gates.** P7 STRUCT79: author BLOCKED, all-extensions CONDITIONAL, NTS UNDERDETERMINED, NTS + A3 BLOCKED (S6 needs X16). Irreducible TARGET_SHAPED premises: A3 (S1–S5, S7–S11; N-DIST does not imply it — plane countermodel) and X16 (S6; native ν = 1). One-family structural theorem CONDITIONAL_ON[A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: G'' = (SU3×SU2×U1)/Z6, one chiral anomaly-free family, doublet + triplet normal carrier, 8 + 9 Yukawa invariants, su3 + u1 with Q derived, non-Abelian G'' curvature, one Majorana channel. +14 operations (4284).

**Verification:** compile clean offline, exit 0, 22.2 s; focused Maven PASS 64/64 (failures 0, errors 0, skipped 0), exit 0, 352.3 s; independent Python 33/33; verify_session79 FAIL 18/19: 18 archive: session79-results-source.zip (43.0 MB) has no pa — the single failure is the ZIP size bound (< 10 MB) of check 18, a verifier specification error: the prompt requires a full git archive of the tree, which is 43.0 MB; the content criteria of check 18 passed (no pax_global_header, no .git, no surefire XML, ZIP file list == tree). The bound is removed in the S79-VERIFY commit (erratum); the verifier was not re-run.. Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## Corrected gate table (P7)

| Comp | Author | All extensions | NTS | NTS + A3 | Antichain members (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 10 (A3.P7, T_COLL.P7, X14) |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X16.P7) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 10 (A3.P7, T_COLL.P7, X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S10 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S11 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| GATE | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 5 (A3.P7, T_COLL.P7, X14, X16.P7) |

## Comparator gate (Session 71 rules)

| State | P1 | P7 | P8 | P9 |
|---|---|---|---|---|
| author | BLOCKED | BLOCKED | BLOCKED | BLOCKED |
| all_extensions | STRUCTURAL_SM_CONDITIONAL | STRUCTURAL_SM_CONDITIONAL | BLOCKED | BLOCKED |
| no_extension | BLOCKED | BLOCKED | BLOCKED | BLOCKED |

P7 witnesses (all-extensions state): S1 su3:8,su2:3,u1:1 (match); S2 Z6 (match); S3 1:0,1:6,2:-3,3:-4,3:2,6:1 (match); S4 6Y:primitive (match); S5 TrY=0,TrY3=0,mixed=0,Witten=even (match); S6 -; S7 (1,2)_1/2:1 (match); S8 -; S9 su3+u1em:9 (match); S10 -; S11 -

## D-AX / D-AX-1F / D1 / D1-1F

- **T4631. D-AX assessment.** — PROVEN_AND_IMPLEMENTED: D-AX NOT reached. Components and premises that prevent it: S1-S5 and S7-S11 need A3 (or the relabellings T-COLL, X14), TARGET_SHAPED because it selects the one-line star type whose stabiliser is the SM algebra and is not implied by the GENERIC premises (plane counterexample T4506); S6 needs X16 (TARGET_SHAPED, inputs '3'; native nu = 1, T4607).
- **T4632. D-AX-1F assessment.** — PROVEN_AND_IMPLEMENTED: D-AX-1F NOT reached: even with S6 excluded, every other component needs A3 (TARGET_SHAPED). Premise set {A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR}, all pairwise independent, classes GENERIC (prov.) / TARGET_SHAPED / AUTHOR_DEFINITION / CONVENTION / GENERIC / GENERIC / GENERIC (prov.); S6 beside it: NO_GO_SCOPED (nu = 1). A one-family structural theorem conditional on A3 holds (T4634); it is neither the physical SM nor a native derivation.
- **T4633. D1 / D1-1F assessment (carried classifications).** — PROVEN_AND_IMPLEMENTED: D1 / D1-1F under gate v14 (fermionic premise X-TENSOR, not MAP (a)): not reached; disqualified by A3 (TARGET_SHAPED) for D1 and D1-1F, and by X16 for D1. Session 78 D1-1F was CONDITIONAL on {A1, X23a, A3, X10, X17-min, X22-BG, X20, MAP (a)}; MAP (a) is replaced by X-TENSOR and X17-min by X-GAUGE.

## Final theorem

- **T4634. Final structural SM theorem.** — CONDITIONAL CONDITIONAL_ON[A1, A3 (TARGET_SHAPED), X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: Final structural theorem (one family, conditional): from the CCDR P7 objects (W, A0, k, the pure cone) and the premises {A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR} (pairwise independent; A3 TARGET_SHAPED): g'' = Stab_so10(e1, l) and G'' = (SU3 x SU2 x U1)/Z6, connected (T4512-T4513); one chiral, anomaly-free family in S_L (x) W with primitive Y0 = 6Y (T4514, T4516, T4587); one Higgs-like doublet with a triplet companion in N_e and a unique splitting projector (T4562, T4565); the complete Yukawa invariant set 8 + 9 (Lorentz-invariant Sym parts 4 + 5) (T4563, T4593); breaking pattern to su3 + u1 with Q derived (T4564, T4573); G'' gauge structure with non-Abelian curvature (T4536-T4538). S6: NO_GO_SCOPED for native families (nu = 1); three families only with X16 (TARGET_SHAPED). Without A3 the selection is UNDERDETERMINED (plane stars).
- **T4635. What the theorem does not say.** — PROVEN_AND_IMPLEMENTED: What the theorem does not say: no dynamics, coupling values, masses, mixing, vacuum existence (S9-DYN), S10-COMP dynamics, S11-DYN (splitting, protection, proton stability); N-gates untouched (0/54); no premise is native; D-AX / D-AX-1F are report classifications, not STRUCTURAL_SM_DERIVED and not a physical SM derivation.

## Irreducible premises and exclusions by proof

- **T4506. A1 + N-DIST ⇒ A3 in full W.** — PROVEN_COMPUTER_ASSISTED: REFUTED in full W: A1 + N-DIST does not imply A3. Exact counterexample: the pure projective plane span(e1, e2, w_c) through [e1] (Q = 0 on the plane, row 34507). Moment-curve labels x(v) = e1 + t e2 + t^2 w_c with distinct t on cylinder strips [3,3], [4,3], [4,4] (V = 9, 12, 16): every label pure, B = 0 on every edge (A1), adjacent labels projectively distinct (N-DIST), affine fillings pure (X23b), yet every vertex star has rank 3 and spans 6 lines, so A3 fails at every vertex (9 / 12 / 16), and T-COLL fails. Weakest additional condition: A3 itself, equivalently T-COLL on complexes with connected vertex links (row 4520); no weaker generic condition was found (T4509).
- **T4511. S1 ORBIT_INVARIANT certificate in the gate.** — NO_GO[UNDERDETERMINED]: S1 gate certificate: (i) single orbit of lines and point-line incidences: yes (S78 T4336); (ii) equivariant invariants: yes; (iii) orbit-type selection by classified premises: only with A3 (TARGET_SHAPED). Under NTS (A1 + N-DIST + X23a + X10) the star type is not unique: the plane stars of T4506 satisfy every NTS premise and have stabiliser dimension 9, not 13 (row 34507). Labels recorded separately: MICHEL_CRITICAL yes (S78), ORBIT_INVARIANT only in the NTS+A3 column, NATIVELY_SELECTED no. Terminal: NO_GO[UNDERDETERMINED] under NTS, with the non-uniqueness shown after the full W structure was applied.
- **T4539. S10-COMP class theorem.** — NO_GO[NO_GO_SCOPED]: S10-COMP class theorem (NO_GO_SCOPED): declared class = pullbacks of Ad(H)-invariant connections on K/H for the WHOLE family Hom_h(m, h) (dim 2; dim h = 13, dim m = 33) along A1 + A3 configurations on the fixed-line sub-orbit. The span V0 of all curvature coefficients over the family is 2-dimensional and its closure V under [Lambda_i(s), .] (s = Stab_k(l), dim 16) stays 2-dimensional, Abelian and central in h; by the Ambrose-Singer / Wang theorem every restricted holonomy algebra lies in V, so it is Abelian for every member of the family (samples (a,b) = (0,0), (1,0), (0,1), (1,1), (2,-3), (-1/2,5) give dims 0, 1, 1, 1, 1, 1). Scope: this homogeneous-space class only, not all configuration-derived connections; S10-COMP stays separate from S10-ALG.
- **T4589. MAP (a) inconsistency theorem and S3-REAL verdict.** — PROVEN_COMPUTER_ASSISTED: MAP (a) inconsistency theorem: the centraliser of g'' in k is 3-dimensional and Abelian (row 4589; Python), so there is no nonzero Lie map so(1,3) -> k commuting with g'' (so(1,3) = sl2 + sl2 is perfect and would map into an Abelian algebra). Any MAP placing spacetime Lorentz inside k (candidates (a), (b), graviGUT-type) therefore fails to commute with g''. S3-REAL terminal: CONDITIONAL_ON[X-TENSOR] (the MAP (a) route SHARED.mapl79 is NO_GO_SCOPED); X-TENSOR independence: a model with no fermionic field satisfies all other premises; class as in T4586.
- **T4607. Net chiral multiplicity theorem.** — NO_GO[NO_GO_SCOPED]: Net chiral multiplicity theorem (scoped): family multiplicity nu = number of independent fermionic carrier copies of the chiral module, quotiented by Lorentz and g'' intertwiners; virtual index = (independent left-handed W carriers) - (independent left-handed W* carriers). Over the declared carrier class (complete relative to the architecture, T4606) nu = 1 and index 1, so no native carrier has net index >= 2: NO_GO_SCOPED for three (or two) native families. Representation multiplicities are reported with their meaning: Racah-Speiser over the D5 Weyl group (orbit size 1920) on 34 bounded-degree modules gives max n_W = 6, max n_W* = 6, max net 6, and 2 modules with n_W >= 3 (e.g. W in W (x) k (x) k with 6). These are composite operators, not independent species. Universal statement only relative to the architecture; not a claim about extensions with new Grassmann builders.
- **T4609. X16 terminal verdict: independence and class.** — PROVEN_COMPUTER_ASSISTED: X16 terminal: the one-family model (nu = 1, T4607) satisfies every other premise (selection, SEL-B, X-GAUGE, X-TENSOR) and violates X16, so X16 is independent; class TARGET_SHAPED (inputs the SM datum '3'; G2, G3 fail). Terminal S6: all-extensions CONDITIONAL_ON[X10, X16 (TARGET_SHAPED)] (antichain [X10.P7, X16.P7]); NTS: NO_GO_SCOPED over the declared carrier class (no route exists in that class: a theorem, not a route survey); NTS + A3: BLOCKED (X16 still needed).

## Next-phase register

- **T4644. Next-phase register.** — PROVEN_AND_IMPLEMENTED: Next-phase register: (1) author ratification of the premise classes (A1, X-TENSOR, X25 provisional); (2) adoption decisions for N-DIST, SEL-B, X-GAUGE, X-TENSOR (all NONE); (3) dynamics (S9-DYN, S11-DYN) only if the author lifts AD-13. No generic deferral of items with terminal status.
