# Structural SM — decisive classification (Session 80)

**Session 80 CURRENT (T4661–T4830) — input `f34352b9` + Session 79 tip `bb9e8c57`, structural mode, gate v15 (2026-12-17):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; 0/54 N-gates.** D-STRAT scoped: pure strata and the 34 torus-stable star types complete, generic moduli exact for every rank (1-dim only at r = 6), special non-pure remainder OPEN. Σ_SM multiple (6 types, ranks 2, 4, 5, 7, 8, 10): uniqueness falsified; irreducible TARGET_SHAPED selector A3 (relabellings SP-2 + N-DIST, T-COLL). Family: sector-wise X-TENSOR({F_λ}), commutant ∏ End(F_λ); anomaly forces equal charged multiplicities, singlet free; MULT-F(m) consistent for every m; X16 ≡ MULT-F(3) only under the uniform aligned schema; S6 NO_GO[UNDERDETERMINED]. One sterile Majorana channel (rank 1, radical 15 per copy). P7 STRUCT80: author BLOCKED, all-extensions CONDITIONAL, NTS UNDERDETERMINED, NTS + A3 BLOCKED. +11 operations (4295).

**Verification:** compile clean offline, exit 0, 22.1 s; focused Maven PASS 73/73 (failures 0, errors 0, skipped 0), exit 0, 241.3 s; independent Python PASS 12/12 (3.5 s); verify_session80 PASS 21/21. Full suite NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## P7 STRUCT80 gate table (v15)

| Comp | Author | All extensions | NTS | NTS + A3 | Antichains (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 14 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 2 (F_ALIGN.P7, MULT_F_3.P7, X16.P7) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 14 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S10 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S11 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| GATE | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 10 (A3.P7, F_ALIGN.P7, MULT_F_3.P7, T_COLL.P7, X14, X16.P7) |

## Comparator gate (Session 71 rules)

| State | P1 | P7 | P8 | P9 |
|---|---|---|---|---|
| author | BLOCKED | BLOCKED | BLOCKED | BLOCKED |
| all_extensions | STRUCTURAL_SM_CONDITIONAL | STRUCTURAL_SM_CONDITIONAL | BLOCKED | BLOCKED |
| no_extension | BLOCKED | BLOCKED | BLOCKED | BLOCKED |

## Terminal objectives

- **T4801. Integrate D-AX result.** — NO_GO[UNDERDETERMINED]: D-AX (three families) not reached: every antichain of P7.L5.families80 contains MULT_F_3 or X16 (TARGET_SHAPED) and the GATE needs A3 or a relabelling; native sources leave m free. [scoped no-go]
- **T4802. Integrate D-AX-1F result.** — CONDITIONAL CONDITIONAL_ON[A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: D-AX-1F (one family, no MULT-F(3)): conditional; minimal TARGET_SHAPED set {A3} (SP-2 + N-DIST is a relabelling); X-TENSOR stays provisional. [conditional]
- **T4803. Integrate D-STRAT result.** — PARTIALLY_PROVEN: D-STRAT: scoped classification DERIVED (P7.DSTRAT80: pure strata and the torus-stable class finite and complete, generic moduli dimension for every rank); complete classification not reached (P7.DSTRAT80_FULL BLOCKED by the OPEN node SHARED.nonpure_special80: special non-generic, non-torus-stable remainder); Sigma_SM multiple (6 types). [computer-assisted on a finite declared class] for the scoped part.
- **T4804. Integrate D1 result.** — NO_GO[UNDERDETERMINED]: D1 (meaning unchanged from Session 78: structural SM on P7 without TARGET_SHAPED premises) not reached: NTS UNDERDETERMINED on every P7 STRUCT80 component. [scoped no-go]
- **T4805. Integrate D1-1F result.** — CONDITIONAL CONDITIONAL_ON[A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: D1-1F: one-family structural classification conditional on {A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR} (Session 79 fermionic correction: X-TENSOR, not Lorentz x gauge commutation). [conditional]

## Σ_SM and selection

- **T4701. Define Σ_SM.** — PROVEN_COMPUTER_ASSISTED: Sigma_SM over all of U80 (not only torus-stable): any stratum with stabiliser h(e1, l) is h(e1, l)-invariant, hence spanned by h-invariant weight spaces: 2 invariant points, 16 invariant spans, 12 members with Stab = h(e1, l), in 6 Weyl types; classes are K-orbit types of ([p], S). [computer-assisted on a finite declared class]
- **T4702. Test uniqueness of Σ_SM.** — FALSIFIED: Uniqueness of Sigma_SM is false: 6 orbit types share the complete package (ranks 2, 4 (maximal P^3), 5, 7, 8, 10); result SM-b (multiple). Rank 2 (or minimality) singles out the line, i.e. a selection premise is needed. Independent C6 reproduces the 6 types. [counterexample/falsified]
- **T4703. Exhaust native selection sources.** — NO_GO[NO_GO_SCOPED]: PR-NATSRC-1 evaluation: 12 native K-invariant stratum functions (rank, purity, edges, P1-P4, orbit dim, maximality, Weyl orbit size, chirality, anomaly); only rank isolates the line and its level set is the rank-2 set (using it is SP-2 = A3 under N-DIST); 4 invariants have level set exactly Sigma_SM. Scope: the inventory of registered builders / operations in NATSRC_EVALUATION.json and the 12 functions. [scoped no-go]
- **T4705. Prove Selection Irreducibility within scope.** — PROVEN_COMPUTER_ASSISTED: Selection irreducibility (scope: U80, PR-NATSRC-1, PR-SELP-1, PR-TS-1): the moment-curve plane model satisfies A1, N-DIST, X23a, X10, SP-3..SP-7 and SP-9 and is not in the line stratum; every route that selects the line contains A3 or a relabelling of it (T-COLL, SP-2 + N-DIST); the irreducible TARGET_SHAPED premise is A3. [computer-assisted on a finite declared class]

## Family and mass

- **T4713. State the exact F-uniformity theorem.** — PROVEN_AND_IMPLEMENTED: F-uniformity theorem: one F acts on all sectors iff (i) dim F_lambda equal and (ii) isomorphisms F_lambda ~ F are chosen (F_ALIGN); (i) is forced for the charged sectors by anomaly freedom (SP-9), not for the charge-0 singlet; (ii) is an added premise, classed TARGET_SHAPED by default (G6 not evidenced). [proved on the declared class]
- **T4745. Classify sector multiplicities.** — PROVEN_COMPUTER_ASSISTED: Sector multiplicities: the anomaly matrix (5 x 6) has rank 4 and kernel span(charged all equal, charge-0 singlet): anomaly freedom (SP-9) forces equal charged dimensions m, the singlet dimension is free; Witten parity even. Independent C7. [computer-assisted on a finite declared class]
- **T4752. Classify MULT-F(m).** — PROVEN_COMPUTER_ASSISTED: MULT-F(m): every m >= 0 is consistent (charged dims m, singlet free) for m = 0..6 by computation and for all m by linearity of the anomaly conditions; no rigid finite set. [computer-assisted on a finite declared class]
- **T4753. Test X16 ≡ MULT-F(3).** — PROVEN_AND_IMPLEMENTED: X16 == MULT-F(3) exactly under the uniform aligned schema (all d_lambda = 3); sector-wise, X16 is strictly stronger (it fixes the singlet multiplicity, which anomaly freedom leaves free); separate nodes kept. [proved on the declared class]
- **T4754. Produce terminal S6 classification.** — NO_GO[UNDERDETERMINED]: S6 terminal: native family number not fixed (bounded grammar), uniform multiplicity m free, sector-wise charged multiplicities equal by anomaly freedom and singlet free; three families need MULT-F(3) or X16 (TARGET_SHAPED); nu = 1 is used only in the Session 79 carrier class. Scope: X-TENSOR({F_lambda}) over the degree <= 3 grammar. [scoped no-go]
- **T4735. Enumerate all invariant mass bilinears.** — PROVEN_COMPUTER_ASSISTED: Invariant bilinears: among the 21 sector pairs only the charge-0 singlet self-pairing is g''-invariant (dim 1, symmetric); Lorentz (1/2,0) (x) (1/2,0) -> (0,0) is antisymmetric (dim 1); total channel = epsilon (x) symmetric form on F_singlet. Independent C8. [computer-assisted on a finite declared class]
- **T4738. Compute the mass-bilinear rank and radical.** — PROVEN_AND_IMPLEMENTED: Mass form rank 1 per copy of W (the singlet), radical of dim 15 per copy (15 m for m charged copies); a Majorana singlet mass is not a mass for the chiral multiplet. [proved on the declared class]

## Hard core

- **T4782. Audit one-dimension-at-a-time hard core.** — PROVEN_AND_IMPLEMENTED: Hard-core audit: the local event is a threshold chi_D^sat -> 1 per direction; the projector algebra imposes no sequential single-direction rule; 'one dimension at a time' is retained as an author hard-core axiom (AD-26), not as a theorem. [proved on the declared class]
- **T4783. Test simultaneous multi-direction collapse.** — FALSIFIED: Claim 'the projector / commutation algebra excludes simultaneous multi-direction collapse' is false: for orthogonal directions the simultaneous collapse I - P1 - P2 equals both sequential orders (SHARED.one_at_a_time80 FALSIFIED). [counterexample/falsified]
- **T4786. Prove or bound H-RANK1 correspondence.** — PARTIALLY_PROVEN: H-RANK1: rank-one projectors <-> fold directions holds at vertices; the geometric selection condition is not derived from it; status candidate (SHARED.hrank1_80 OPEN). [computer-assisted on a finite declared class] for vertices; correspondence candidate.
- **T4787. Audit interior purity.** — FALSIFIED: Interior purity is not entailed: the barycentric interior state has rank 2 on a line edge and 3 on a plane triangle (rank one only at vertices or on equal-label edges). [counterexample/falsified]

Next: T4831 — author decisions on the provisional GENERIC classes (SP-3, SP-9, X_TENSOR_SECT, A1, X-TENSOR, X25), on F_ALIGN and MULT-F(m) as inputs, and on the D-STRAT special remainder; no physical gate without a dynamics phase.
