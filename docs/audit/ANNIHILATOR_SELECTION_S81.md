# Annihilator selection, Clifford-fold bridge and descent (Session 81, Block B)

**Session 81 CURRENT (T4831–T5000) — input `012be2a9` + Session 80 tip `49e9db4e`, structural mode, gate v16 (2026-12-17):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; 0/54 N-gates.** Selection: pair theorem (dims 5 / 3 / 1) and CA-A3 proved; CA-Σ M3 falsified; Clifford-fold realisations exist but are not unique; no native fold→A0 map (NO_GO_SCOPED); descent blocked; X-CLIFFOLD + DESCENT ≡ A3 (R1), A3 stays TARGET_SHAPED. D-STRAT: remainder reduced to Stab([p])-orbits on Gr(k, Λ²C⁵); k ∈ {0, 1, 9, 10} and generic strata closed, special loci 2 ≤ k ≤ 8 BLOCKED; Σ_SM still 6 types. Families: finite graded index fixed by input; T² / scalar flux / lattice attain every integer (MECHANISM_INSERTED); CP¹, Gr(3,5), OG(5,10) MECHANISM_FAILS; Gresnigt Cl(10)-S₃ reproduced only with Q₁ → −Q₁, sectors W ⊕ W*, MECHANISM_INSERTED; triality / E8 / Jordan NO_GO_SCOPED. P7 STRUCT81 GATE: author BLOCKED, all extensions CONDITIONAL, NTS UNDERDETERMINED, NTS + A3 BLOCKED. +15 operations (4310).

Preregistration: PR-CA-1, PR-CLF-1, PR-DESC-1, PR-NATSRC-2 (S81-PREREG `d7696a03`). Operations: annihilator-81, ca-a3-81, ca-sigma-81, clifford-fold-81, native-map-81.

## Pairwise annihilator theorem and degeneracies

- **T4846. ★ Implement the Clifford action and the annihilator map.** — PROVEN_AND_IMPLEMENTED: Registered exact Clifford action of A0 = C^10 on S+ (+) S- (M(a), N(a) from the builders, g-orthogonal basis): Clifford defects 0, twisted-adjoint defect 0, Phi invariance 0; dim L_x = 5 and Ann(L_x) = [x] for pure x; dim L_x = 1 for the three non-pure test kinds (Ann of dim 8); isotropic n: rank M(n) = 8, M(n)N(n) = N(n)M(n) = 0. [proved on the declared class]
- **T4847. ★ Pairwise intersection theorem.** — PROVEN_AND_IMPLEMENTED: Pair theorem for arbitrary complex pure x, y of one chirality: dim(L_x cap L_y) in {5, 3, 1}; 5 iff [x] = [y]; B(x, y) = 0 iff dim >= 3. Proof: two maximal isotropic subspaces admit a common Witt basis, so (x, y) is conjugate to weight vectors (w_I, w_J) with dim = 5 - |I ^ J|, |I ^ J| even; Stab_W(p) orbits 1 / 5 / 10 give dims 5 / 1 / 3; 15 random spin-conjugated pairs, 0 violations. [proved on the declared class]
- **T4870. Falsification watch for Block B.** — PROVEN_COMPUTER_ASSISTED: Falsification watch: intersection dim 2 or 4 impossible (parity of |I ^ J|); non-constant-N A3 star impossible (CA-A3); a Sigma_SM type not encoding the split found (M3 refuted, T4850); isotropic 'reflection' refuted (M(n) nilpotent of rank 8, not invertible). [computer-assisted on a finite declared class]

## CA-A3 and profiles

- **T4848. ★ Experiment A: CA-A3 equivalence.** — PROVEN_AND_IMPLEMENTED: CA-A3 on stars under A1: A3 (labels on one projective line through x) iff all non-degenerate N_vu coincide. (=>) N = L_x cap L_q for every label on the line (all 10 neighbour types, Ann(N_j) = span(w_p, w_j)); (<=) the same-chirality maximal isotropic subspaces containing a fixed isotropic 3-plane N form one projective line. Equal-label edges: 5-plane, excluded; B != 0 edges: 1-dim, excluded (degenerate); vacuous star (all labels equal): A3 trivially. Equivalence only (R1). [proved on the declared class]
- **T4849. ★ Annihilator profile of every D-STRAT stratum.** — PROVEN_COMPUTER_ASSISTED: Annihilator profiles: 34 torus-stable types with common N of dim 5 - |vertex support| (3-plane: 1 type, 2-plane: 2, line: 7, zero: 23); generic labels k = 1..5 give common N of dims 3, 1, 0, 0, 0; star models line [3,1,1,3,1,1], two-line [4,0,0,1,0,0], vacuous [0,2,0,-1,1,1], plane [4,0,0,2,0,0]. [computer-assisted on a finite declared class]
- **T4851. ★ Experiment B: the plane countermodel in annihilator terms.** — PROVEN_COMPUTER_ASSISTED: Session 79 full-W moment-curve plane model rebuilt from current builders: 4 non-degenerate edges, pairwise N intersections 2, common 2-plane, union rank 4: the N form a pencil (rank-2 family); A1, N-DIST hold, A3 fails, N not constant (consistent with CA-A3). [computer-assisted on a finite declared class]
- **T4859. Refinement behaviour of the annihilator profile.** — PROVEN_COMPUTER_ASSISTED: Refinement of the annihilator profile (edge subdivision of three star models: line-type pair, two-label pair, plane star): rule 1 (new vertex inherits the centre label) makes every star vacuous, so A3 flips from failing to vacuously holding on the two-label and plane stars; rules 2 (neighbour label) and 3 (combination on the edge line) keep the set of non-degenerate N and the A3 status in all three models. [computer-assisted on a finite declared class]

## CA-Σ / M3

- **T4850. ★ CA-Σ: Σ_SM as a 3|2 splitting.** — FALSIFIED: CA-Sigma: compact stabilisers of the six Sigma_SM types equal G_N = G_M = G_NM (dim 14) [proved on the 6 types]; claim M3 (all six encode the same N + M splitting at the complex level) refuted: complex stabilisers (dims 30 / 30 / 24) encode N for ranks 2, 8, M for ranks 4, 10 and the split for ranks 5, 7; dim N = 3, dim M = 2, orthogonal; e1-fixing part of G_NM has dim 13 and trace-free part g'' (12). [counterexample/falsified]

| Σ_SM rank | complex stabiliser dim | encodes |
|---|---|---|
| 2 | 30 | N |
| 4 | 30 | M |
| 5 | 24 | N + M split |
| 7 | 24 | N + M split |
| 8 | 30 | N |
| 10 | 30 | M |

## Clifford folds

- **T4852. ★ Clifford-fold realisation of A1 edges.** — PROVEN_COMPUTER_ASSISTED: Pin reflections use non-isotropic normals (q(n) != 0); every A1 edge of the tested stars (13/13) has a two-reflection realisation with N = L_x cap Pi^perp; realisation never exists for B != 0 pairs (7 pairs, cap dim 1); 6/6 random lifts map pure to pure with containment. [computer-assisted on a finite declared class]
- **T4853. ★ Fold plane versus edge annihilator.** — PROVEN_COMPUTER_ASSISTED: Fold plane vs edge annihilator: N_vu = L_x cap Pi_vu^perp holds for every valid pair, but Pi is not determined by N (lambda = 1 and 2 give different planes, same N): the map fold plane -> N is many-to-one; the quotient mod L_x is computed per edge. [computer-assisted on a finite declared class]
- **T4856. Experiment D: two-fold-plane counterexample search.** — PROVEN_COMPUTER_ASSISTED: Two-fold-plane countermodels: the two-line star (4 edges, 4 fold planes, 2 distinct N) and the plane star (4 edges, 4 planes, 4 N) satisfy A1, N-DIST, X23a, X10, SP-3, SP-9 and admit valid fold realisations; the plane star violates A3. [computer-assisted on a finite declared class]
- **T4861. H-RANK1 versus fold planes.** — FALSIFIED: H-RANK1 vs fold planes: rank-one vertex projectors [x_v] do not determine the fold plane (two planes with the same N, T4853); the proposed correspondence 'rank-one projector <-> fold plane' is refuted; SHARED.hrank1_80 stays a candidate for the rank statements only. [counterexample/falsified]
- **T4867. Correspondence dictionary update.** — PROVEN_AND_IMPLEMENTED: 'folded two <-> SU(2), unfolded three <-> SU(3)' and 'fold address <-> reflection' recorded only as CORRESPONDENCE (no registered native map, T4854). [proved on the declared class]

## Native-map inventory (PR-NATSRC-2)

| Group | dim_R | dim End_G(A0) | fixed vectors | L_p inv. | N inv. | M inv. |
|---|---|---|---|---|---|---|
| so(10) | 45 | 1 | 0 | 0 | 0 | 0 |
| Stab([p]) | 26 | 2 | 0 | 1 | 0 | 0 |
| h(e1,l) | 14 | 4 | 0 | 1 | 1 | 1 |

- **T4854. ★ Experiment C: native map search (PR-NATSRC-2).** — NO_GO[NO_GO_SCOPED]: PR-NATSRC-2: no native map from CCDR reduction data to A0: so(10) has End = 1 and no fixed vector on A0, Stab([p]) (dim 26) has End = 2 with only L_p invariant (N not invariant); N, M invariant only under h(e1,l) (dim 14, itself the line stabiliser); catalogue scan: no registered operation outputs an A0-typed fold normal. Scope: registered catalogue + equivariant linear maps of the three groups. [scoped no-go]
- **T4866. Portability of the annihilator route.** — PROVEN_COMPUTER_ASSISTED: Portability of the annihilator route (own invariants): Clifford route requires a non-degenerate invariant symmetric form on the vector module: U(5) on L_p 0 forms, so(10) on A0 1, h on N 0, Spin(10) on W 0 scalar forms but a vector-valued B (defines purity); for (SU(5), C^5) and (SU(3), C^3) the route is undefined; (E6, 27) and (Spin(8), 8_s) not computed (no registered annihilator builder for them). [computer-assisted on a finite declared class] on 4 pairs.

## Descent, transport and hard core

- **T4857. Descent and holonomy of the N-field.** — BLOCKED_WITH_EXACT_REASON: Descent / holonomy of the N-field: no native transport of N between vertices exists in the registered inventory (no connection on the edge-annihilator bundle); holonomy is undefined natively. Missing object: a transport map L_x cap ... -> L_y cap ... along edges supplied by CCDR data. [exactly blocked]
- **T4858. Descent from predating native principles.** — NO_GO[UNDERDETERMINED]: Locality (v7.10 1.2), X23a refinement and asynchronous events do not force descent: the plane star satisfies all three with a non-constant N; descent is therefore an added premise (X.DESCENT.P7, first formulated in Session 81, fails G6). Scope: the three principles as stated in v7.10 and AD-2. [scoped no-go]
- **T4860. One-event-per-vertex reading of the hard core.** — PARTIALLY_PROVEN: 'A vertex is the support of one local reduction event' is not v7.10 text: 1.1 states the rule per region V, 1.2 states locality / asynchrony per patch, 3.7.1 assigns a fold address (n_k, eps_k) per reduction step; no vertex-support statement exists; formalised as a new premise (fails G6). [computer-assisted on a finite declared class] (text audit).
- **T4862. Fold-direction transport and local-to-global assembly.** — BLOCKED_WITH_EXACT_REASON: Fold-direction transport and local-to-global assembly: blocked by the absence of a native fold-to-A0 map (T4854) and of a connection (T4857). Missing objects: the registered map and the transport. [exactly blocked]
- **T4863. Classify X-CLIFFOLD under PR-TS-1.** — PROVEN_AND_IMPLEMENTED: X-CLIFFOLD class TARGET_SHAPED (G-vector 110100): G1, G2 hold; G3 fails (formulated to recover the 3|2 split); G4 holds only for pairs with an invariant quadratic form; G5 fails (R1: with descent equivalent to A3); G6 fails (first stated in the Session 81 prompt; no predating text). [proved on the declared class]
- **T4864. Classify any descent premise under PR-TS-1.** — PROVEN_AND_IMPLEMENTED: DESCENT class TARGET_SHAPED (111100): first formulated in Session 81 (G6 fails), with A1 a relabelling of A3 on stars (G5). [proved on the declared class]
- **T4865. Independence of the new premises.** — PARTIALLY_PROVEN: Independence: X-CLIFFOLD without DESCENT does not select (plane star admits fold realisations and violates A3; mutation test); DESCENT + A1 is equivalent to A3 (not independent); A1, N-DIST, X23a, X10 are each satisfied by the plane star. Higher-order joint violation models not built beyond the star models (exact reason: no classified universe of fold-realised links). [computer-assisted on a finite declared class] for the pairwise models.

## Terminal outcome

- **T4855. ★ Selection terminal theorem (Session 81).** — NO_GO[UNDERDETERMINED]: Selection terminal (Session 81): outcome (b) only as a relabelling: X-CLIFFOLD + DESCENT + A1 select the line (P7.L4.cliffold_route81) because, by CA-A3, they are equivalent to A3 (R1); no native predating source and no native fold-to-A0 map exist (T4854); hard-core-compatible countermodels with several fold planes exist (T4856). A3 stays TARGET_SHAPED; native selection UNDERDETERMINED over U80. [scoped no-go]
- **T4875. Block B summary.** — PROVEN_AND_IMPLEMENTED: Block B summary: pair theorem and CA-A3 proved; CA-Sigma M3 falsified; fold realisations exist but are not unique; no native fold-to-A0 map; descent blocked; X-CLIFFOLD TARGET_SHAPED; selection outcome (b) only via R1 relabelling, A3 irreducible; next blocker: a registered native map from fold data to A0. [proved on the declared class]
