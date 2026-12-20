# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 96 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION

## FOLD-DIRECTION THEOREM (TRIGGER → E_COLL); SOURCE-CORRECT OCCUPANCY TENSOR; NATIVE GLUING AND GAPPED Q-GENERATORS; CANONICAL KEMPF/CASCADE FILTRATIONS FOR A3; STAGE-CORRECT CHAMSEDDINE–CONNES COMPARATORS; CHIRALITY FROM AN ORIENTED FOLD; E8 SUPPORT FRONTIER

**SST-96 objective:** determine whether the CCDR transition data can yield a well-defined, frame-independent fold-direction map and then feed native, gapped generators into a global Q-carrier; independently test whether canonical Kempf/cascade data can select A3; compare the resulting finite data against the two distinct Chamseddine–Connes constructions at their correct stages; and determine whether an oriented fold supplies a genuine four-dimensional chiral zero mode. Every arrow must be a typed construction with exact hypotheses, a falsifier, provenance, and a terminal verdict.

| Item | Value |
|---|---|
| Session | 96 |
| Allocation | **T7381–T7550, exactly 170 tasks** |
| Date | 20 December 2026 |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit` |
| Task pointer | T7381 |
| Mode | Structural / algebraic; implementation-first; theorem and terminal-status driven |
| Main focus | Fold-direction and transition carrier, Q-generation/gluing, A3/Kempf, stage-correct spectral comparators, fold orientation/chirality |
| Governing policy | STRICT (AD-94); SPLIT_ALL reported separately; AD-85 remains pending unless explicitly resolved by its authorized source |
| Hard core | Local, asynchronous, one-dimension-at-a-time reduction; local saturation `χ_D^sat → 1`; rank one remains `OPEN_HYPOTHESIS_RANK_ONE` |
| Decisions | AD-1–160 binding; AD-161–165 already answered and binding; AD-166–172 use the fail-closed defaults in §2 unless the author-approved Session 96 source records a different explicit answer |
| Adoption | No new premise adopted; **AD-97 = NOT YET** |
| Rules | Rules 1–135 carried; Rules 136–146 added in §3.8 |
| Next pointer | T7551 |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

The structural chain under test is

`native CCDR state → source-defined occupancy / update data → candidate extremal mode → E_coll → local fold → native Q-generators and gluing → A3 filtration/selection → (A_F, Γ, D_F) comparator → oriented fold / 4D chirality → family carrier`.

This is a test programme, not a declaration that the arrows exist. A missing arrow must remain `ABSENT`, `NOT_DERIVED`, `UNDERDETERMINED`, or `NO_GO_SCOPED` as appropriate. Do not replace a missing arrow with a supplied plane, hand-chosen eigenvector, arbitrary gap, fitted coefficient, assumed reflection, or target count.

**Primary theorem target:** establish the strongest source-faithful fold-direction theorem that the native CCDR data support. In the generic simple-gap case, test whether an invariant extremal eigenspace determines a unique unoriented spatial line. Prove separately whether the line is oriented, whether it is the actual dynamical collapse direction, and whether the same data define a stable post-fold Q-generator. Do not conflate these claims.

**Parallel SM target:** determine whether native gluing plus a genuine spectral gap yields a global Q-carrier, and whether a canonical filtration can select A3 rather than merely characterise it. Comparator calculations are not native derivations.

## 0.2 Hard-core invariants

1. Preserve local asynchrony and one-dimension-at-a-time reduction. No simultaneous global collapse or global rank-one postulate.
2. Local saturation `χ_D^sat → 1` is retained. Saturation is not rank-one purity and is not a proof of a unique fold direction.
3. Do not promote the current rank-one hypothesis: `OPEN_HYPOTHESIS_RANK_ONE` remains the status unless a native theorem proves it.
4. A fold address or geometric completion is not a selection law. A spectral line is not automatically a dynamical direction.
5. No target-shaped constants, SM matrices, charges, multiplicities, family count, or desired rank may be hard-coded in production code.
6. No new physical premise is adopted in this session. AD-97 remains `NOT_YET`.
7. STRICT governs; SPLIT_ALL is a separately recomputed comparator. Never blend their premise sets or terminals.
8. Every ★ task receives a terminal verdict, including a valid scoped no-go or exact blocker.
9. Separate `NATIVE`, `DERIVED`, `DECLARED`, `TRIVIAL_WITNESS`, `PREMISE_SUPPLIED`, `CONDITIONAL`, `NUMERIC_WITNESS`, and `EXTERNAL_COMPARATOR` provenance.
10. Never call a numerical observation a proof, a local construction a global gluing theorem, a classification a selection theorem, or an index a family count.

## 0.3 S95 baseline to be reproduced, not silently rewritten

S95's governing terminals were `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` for STRICT and SPLIT_ALL. The S95 summary relevant to S96 is:

- Q is obtained only on 2/17 graph components; global native gluing remains absent.
- A3 remains a premise; it is invariant-blind under the relevant SL(5) invariant test.
- `End_T(L)=C`; H-ISO is conditional, not native.
- There were zero joint spectral survivors under the S95 constraint system.
- Orientation and family remain underdetermined.
- The mode-to-direction map is absent.
- Termination remains conditional on symbolic `γ` / residue data.
- E8 support work remains at a frontier of four in the prior run; 3D CDT remains blocked.

S95 reported validation of 161/161 verifier checks, 62/62 mutants, and 49/49 independent checks. This does **not** imply CI ran. Record `CI_NOT_RUN` unless an actual CI execution is observed and logged.

Reproduce the S95 bundle from `session95.bundle`. The reported author-side S95 FINAL2 identifier `8bc660c5860e951c4042d91070f4a6a26eabc699` was not publicly fetchable through the GitHub API during the preceding audit. Do not claim it is a public commit unless independently verified. The previously observed public branch HEAD was `54c554d083dc91f164cac0b6f8b5091051401801`; re-fetch and record the actual live HEAD before any mutation.

## 0.4 Repository hygiene findings to verify at preflight

The previous public-tree inspection found the following missing or defective paths. Treat this as a checklist to re-check against the current live branch, not as a reason to overwrite newer work:

- `docs/prompts/SESSION93_PROMPT_T6871-T7040.md` missing;
- `docs/prompts/SESSION94_PROMPT_T7041-T7210.md` missing;
- `docs/audit/inputs/Session92_audit.md` missing;
- `docs/audit/inputs/Session95_audit.md` missing from the public tree even though S96 needs it as an input;
- `mathematics-coverage/concepts-00.json` through `concepts-05.json` and `index.json` missing;
- `.gitattributes` missing; `.gitignore` stale;
- `pax_global_header` present;
- public S95 handoff/report files were present.

Repair these through an auditable merge/delta. Do not fabricate an audit input. If `Session95_audit.md` cannot be recovered from the exact S95 bundle/source, record `SOURCE_INPUT_MISSING` and block dependent conclusions.

## 0.5 Negative results are valid

Examples of valid terminals include `OCCUPANCY_SPECIFICATION_INCOMPLETE`, `OCCUPANCY_NOT_PSD`, `DIRECTION_MAP_ABSENT`, `DIRECTION_LINE_ONLY`, `DIRECTION_DEGENERATE`, `MORSE_REFUTED`, `Q_GENERATOR_NOT_DERIVED`, `GLUING_ABSENT`, `CASCADE_FLAG_NOT_RECURSIVE`, `A3_PREMISE`, `KEMPF_SCOPE_INCOMPLETE`, `SPECTRAL_UNDERDETERMINED`, `CHIRALITY_NOT_DERIVED`, `E8_CARRIER_UNDERDETERMINED`, and `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`. A genuine no-go is preferable to a fabricated result.

---

# 1. INPUT STATE, PREFLIGHT, AND PROVENANCE

## 1.1 Mandatory source order

1. Fetch the live branch and record the full SHA, tree SHA, parent chain, commit time, and dirty state.
2. Verify `session95.bundle` and every claimed ref from the bundle. Do not rely on a GitHub object that was not fetchable.
3. Read `SESSION95_HANDOFF.md`, `SESSION95_REPORT_T7211_PLUS.md`, all S95 audit reports, and the exact S95 audit input. Record unavailable inputs explicitly.
4. Reproduce the S95 verification results before making S96 changes. Distinguish reproduction from carried claims.
5. Read current source and tests before editing. Search for existing operations and types listed in §6; extend/reuse them rather than cloning them.
6. Read the CCDR source definition of `χ_k`, the source tensor definitions, the current `CCDRBoxFoldGeometry`, and the Synthesis v3.9 / CCDR source artefacts relevant to fold, gamma, and chirality. Quote the exact source equation and page/section in the report.
7. Freeze the S96 preregistration and task graph before any production `src/main` edits.

## 1.2 S95 terminal ledger carried into S96

Keep the following distinctions visible in every downstream result:

- `H-HOL-D`: discrete, per-component invariant-plane result; never silently promote it to continuum gluing.
- `End_T(L)=C`: Tannakian endomorphism result; do not invent an extra endomorphism or a native `ι`.
- H-ISO: conditional premise branch, separate from supplied-ι and native-ι branches.
- A3: characterised but not selected; SL(5)-invariant blindness remains binding.
- Spectral triple: zero S95 joint survivors; rerun with corrected comparator stages and report any change as an explicit S96 delta.
- Orientation/family: underdetermined until constructed from native data.
- Transition: no S95 mode→direction map; S96 must prove it or leave it absent.

## 1.3 Provenance and exactness

Every output record must include: operation ID; input carrier; assumptions; source; domain predicate; exact/numeric status; proof or certificate; falsifier; provenance; dependency IDs; and terminal status. Exact arithmetic is required for finite algebraic, matrix, group, and root calculations. Numerical optimization may discover candidates but cannot establish uniqueness, globality, or exact degeneracy without an exact certificate.

---

# 2. DECISION LEDGER — AD-161–172

## 2.1 AD-161–165: author answers already supplied

AD-161–165 are **answered and binding**. Copy their literal answer values and wording from the author-approved Session 96 decision block / original prompt into the session ledger before execution. Do not reopen them, reinterpret them, or replace them with model defaults. If their literal values are not available in the input set, report `SOURCE_INPUT_MISSING[AD-161..165]`; do not guess. This rule is intentionally fail-closed.

## 2.2 AD-166–172: fail-closed defaults for this corrected version

The following defaults govern unless the author-approved Session 96 source has an explicit, different answer. These defaults add no physical premise and do not change AD-1–165.

| Decision | Default | Consequence |
|---|---|---|
| **AD-166 — Occupancy tensor admissibility** | Do not assume `U` is positive semidefinite. Prove the source weight is nonnegative and the moment kernel is PSD, or retain a signed symmetric tensor and disable minimum-eigenvalue selection. | `OCCUPANCY_PSD[PROVEN]` only with proof; otherwise `OCCUPANCY_NOT_PSD` / `OCCUPANCY_SIGNED`. |
| **AD-167 — Direction object** | A simple isolated extremal eigenspace gives an unoriented line only. Orientation is a separate datum/theorem. | Report line, orientation, and dynamics as three distinct claims. Degenerate eigenspace gives `NO_SELECTION`. |
| **AD-168 — Ellipsoid selector** | Do not assume projected boundary measure is a function only of determinant and one Rayleigh quotient. Use the complete compression spectrum or refute the proposed scalar reduction. | `MORSE_REFUTED` is an acceptable result. |
| **AD-169 — Cascade flag** | Distinguish the initial spectral flag from the recursively recomputed quotient flag. Do not identify them without a commutation/equality theorem. | Downstream use of a full cascade flag is conditional until equality is proved. |
| **AD-170 — Q-generators and gluing** | Require a native carrier, self-adjointness, equivariance, a certified gap, and overlap cocycle compatibility. Do not supply a global generator or plane. | Missing any required condition leaves Q local or not derived. |
| **AD-171 — Kempf scope** | Preregister the actual SL(5) action, linearisation, invariant norm, and instability predicate; run over every relevant full-SL(5)-unstable point among all 84 stars. Torus tests are diagnostics only. | A 63-star subset is not an exhaustive Kempf classification. |
| **AD-172 — Fold chirality** | Do not assume an orbifold reflection or a 5D chirality operator. Derive both fixed-point boundary conditions and the 4D zero-mode chirality from the actual folded geometry. | Otherwise `CHIRALITY_NOT_DERIVED`. |

## 2.3 Adoption and unresolved decisions

No AD-166–172 default is an adoption. AD-97 remains `NOT_YET`. AD-85 remains pending unless an explicit authorized source resolves it. Keep `STRICT` governing and `SPLIT_ALL` separate. Do not use a prompt default to claim user adoption of a physical principle.

---

# 3. MATHEMATICAL TARGETS AND CORRECTIONS

## 3.1 Occupancy tensor: source definition before computation

The candidate tensor is of the general form

\[
U_{ab}=\int_V w(x)\,\widehat M_{ab}(x)\,d^n x,
\qquad
w(x)=\rho_{\rm matter}(x)+\frac{c_W}{G_k}W_k(x),
\]

but this expression is **not** a complete mathematical definition by itself. The source must specify, before implementation:

1. the exact definition of `\widehat M_{ab}(x)` and whether it is local, normalized, trace-free, dimensionless, or a global second-moment kernel;
2. the integration measure and the domain `V`;
3. the origin, centroid, or other reference point used by the moment;
4. normalization and trace convention;
5. whether `W_k` is pointwise, integrated, or a curvature scalar/density;
6. the physical dimensions of every term and of `c_W`;
7. the sign conditions required for positivity.

Under conventional length dimensions, if `[ρ_matter]=L^{-k}`, `[W_k]=L^{-4}`, and `[G_k]=L^{k-2}`, then `[W_k/G_k]=L^{-(k+2)}`, not `L^{-k}`. The formula therefore needs a dimensionful coefficient/scale or a different source convention. Do not silently repair it. Report the actual dimensions from the source.

A Lorentzian curvature contraction such as `C_{μνρσ}C^{μνρσ}` need not be nonnegative pointwise. Therefore `w≥0` and `U⪰0` are not automatic. Prove positivity under the actual signature, contraction, and matter assumptions, or treat `U` as signed symmetric data and do not apply a minimum-eigenvalue selector that requires the PSD story.

### Raw versus central moments

Raw integrals with a fixed origin and fixed kernel are additive (with the usual overlap correction). Region-specific central moments are not. For disjoint regions A and B, the parallel-axis formula is

\[
M_{A\cup B}=M_A+M_B+
\frac{m_A m_B}{m_A+m_B}
(\bar x_A-\bar x_B)(\bar x_A-\bar x_B)^T.
\]

The claimed simple additivity of separately centered/normalized tensors is false. Implement the actual raw-moment or central-moment law, not a convenient substitute.

## 3.2 Rayleigh–Ritz / Schur–Horn: what it does and does not prove

For real symmetric `U`,

\[
\min_{Q\in O(n)}\min_i (Q^TUQ)_{ii}=\lambda_{\min}(U).
\]

Equality occurs when at least one frame vector is in the minimum eigenspace. This is a Rayleigh–Ritz statement; Schur–Horn gives the broader diagonal-majorization result. It proves a covariant completion **if the source rule itself calls for minimizing this quantity**. It does not derive that dynamical rule from CCDR.

- If the minimum eigenvalue is simple, the eigenspace is a unique unoriented line.
- If it is degenerate, there is no unique line: return `NO_SELECTION` and retain the full eigenspace/projective family.
- The eigenline does not determine an orientation. A sign requires a separate native oriented datum.
- It is not yet a collapse direction. A mode→direction theorem must link the mode to the actual update dynamics and the fold event.

## 3.3 Ellipsoid projection and boundary functional — corrected geometry

For `A` positive definite and the ellipsoid

\[
E_A=\{x\in\mathbb R^n:x^TA^{-1}x\le 1\},
\]

with a unit vector `v`, let `P_v=I-vv^T`. The orthogonal projection to `v^⊥` has shape operator

\[
A_{\rm proj}=P_v A P_v\big|_{v^\perp}.
\]

Its `(n−1)`-volume is

\[
\operatorname{Vol}_{n-1}(\operatorname{proj}_{v^\perp}E_A)
=\omega_{n-1}\sqrt{\det A}\sqrt{v^T A^{-1}v}.
\]

**Do not** use the proposed matrix

\[
A-\frac{(Av)(Av)^T}{v^TAv}
\]

as the general orthogonal projection shape matrix; it is not the correct compression in general.

Also, the boundary measure of the projected ellipsoid is not determined in general by only `det(A)` and `v^T A^{-1}v`. It depends on the full spectrum of the compression `P_v A P_v|_{v⊥}`. The following exact counterexample is a mandatory regression:

- `A=diag(1,2,4)`;
- `v₁=e₂`;
- `v₂=(1/√3,0,√(2/3))`.

Both have `det(A)=8` and `vᵀA⁻¹v=1/2`. The projected ellipses have semiaxes `(1,2)` and `(√2,√2)` respectively. Their areas agree, but their perimeters differ. In 3D the quotient boundary measure is the perimeter, so a proposed `Φ` using that measure cannot be a function of only the determinant and this Rayleigh quotient.

T7405–T7408 must prove the applicable formula, run this counterexample, and then either prove the proposed scalar reduction with additional hypotheses or return `MORSE_REFUTED`. Do not assume the desired Morse/eigenline theorem.

## 3.4 Box quotient and coarea: two conventions, no silent mixture

For a k-dimensional box with side lengths `l_i`, volume `V=∏l_i`, and an axis fold along `a`, the pre-event boundary measure is

\[
A_{\rm pre}=2V\sum_i l_i^{-1}.
\]

If coarea preserves integrated content (`S'=S`), the post-event boundary measure is

\[
A_{\rm post}=2(V/l_a)\sum_{b\ne a}l_b^{-1}.
\]

Consequently, for `χ=G_k S/A`,

\[
\frac{\chi'}{\chi}
=\frac{G_{k-1}}{G_k}\,l_a\,
\frac{\sum_i l_i^{-1}}{\sum_{b\ne a}l_b^{-1}}
=\gamma_k l_a\,
\frac{\sum_i l_i^{-1}}{\sum_{b\ne a}l_b^{-1}},
\qquad \gamma_k=G_{k-1}/G_k.
\]

The shortened expression without `γ_k l_a` is not compatible with this coarea convention. If the alternative convention keeps quotient density fixed, derive that formula separately and label it. T7434–T7437 must compute both conventions and select only the one consistent with the exact source definition used in T7433. No coefficient is fitted to produce termination.

## 3.5 Perturbation stability and genericity

For a simple minimum eigenvalue separated by `Δ=λ₂−λ₁>0`, a conservative Davis–Kahan-type statement is, under the relevant hypotheses and `||E||<Δ`,

\[
\sin\theta\le \frac{\|E\|}{\Delta-\|E\|}.
\]

In particular, if `||E||≤Δ/2`, then `sinθ≤2||E||/Δ`. A bound `||E||/Δ` with unperturbed `Δ` is not to be asserted without a theorem whose denominator is the appropriate actual perturbed separation. State the exact theorem, convention, and subspace dimensions used.

In the space of real symmetric matrices, the stratum with an eigenvalue of multiplicity `r` has codimension `r(r+1)/2−1` under the usual exact-multiplicity assumptions. This codimension does **not** automatically transfer to the physical CCDR state space. The map from physical states to symmetric matrices must satisfy the relevant submersion/transversality/rank hypothesis. Prove it or report only the matrix-space codimension.

## 3.6 Spectral flag versus recursive cascade flag

An initial simple-spectrum symmetric matrix defines an ordered eigenframe/flag. Sequential quotienting followed by recomputation can change the operator and its eigenspaces. Therefore:

- `INITIAL_SPECTRAL_FLAG` means the flag of the initial `U`;
- `RECURSIVE_CASCADE_FLAG` means the flag rebuilt at each post-fold state;
- the two are equal only if a proved update/commutation theorem establishes it.

Do not pass the initial flag downstream as though it were a recursively generated cascade. Test the update law and report the exact comparison.

## 3.7 Kempf/Hesselink: correct scope

S95's T7260 diagnostics recorded:

- flag-torus unstable: 13 one-line + 50 multi-line = 63;
- standard-torus unstable: 64;
- torus-semistable in both tests: 20.

The 63/64 discrepancy is not a rounding detail. T7480–T7481 must not run only on the 63 flag-unstable stars and call the result exhaustive. Re-evaluate all 84 stars under a preregistered full SL(5) action, linearisation/line bundle, and invariant norm. Distinguish a torus diagnostic from full-group instability. A point semistable for two chosen torus tests is not thereby proved SL(5)-semistable.

For unstable points, compute the Kempf optimal parabolic and its uniqueness. Do not claim a unique 1-PS globally: adapted 1-PS choices are conjugate within the optimal parabolic under the theorem's hypotheses. Report the associated filtration and its equivariance. The theorem yields canonical instability data for points already known to be unstable; it does not by itself produce a native physical selector or prove A3.

## 3.8 Chamseddine–Connes comparator: two branches, correct stages

Keep these as two separately typed external comparators.

### CC08 — “Why the Standard Model” (arXiv:0706.3688; JGP 58 (2008))

The sequence is: classify irreducible triples `(A,H,J)` including the separating-vector condition; impose the grading; then classify subalgebras `A_F⊂A` admitting a Dirac operator satisfying order one. The resulting finite algebra is `A=M₂(H)⊕M₄(C)`, with `A_F` a subalgebra of its even algebra. Irreducibility/separating-vector conditions belong to this initial algebra/triple stage in this account.

### CCM07 — “Gravity and the Standard Model with Neutrino Mixing” (hep-th/0610241)

This is the branch with

\[
A_{LR}=\mathbb C\oplus\mathbb H_L\oplus\mathbb H_R\oplus M_3(\mathbb C),
\]

finite bimodule `\mathcal M_F=E\oplus E^0` of dimension 32, off-diagonal block `T`, and maximal algebra `A(T)\simeq\mathbb C\oplus\mathbb H\oplus M_3(\mathbb C)`. The number of generations `N=3` is an input in that construction, not a result of this S96 comparator.

Do not transplant the CC08 irreducibility/separating-vector result onto the initial CCM07 `A_LR` stage without a proof. Record each comparator's input, conditions, output, and assumptions separately. Comparator success is not a native CCDR theorem and cannot change STRICT's premise set.

## 3.9 Chirality: distinguish 5D Clifford volume from 4D chirality

In a five-dimensional bulk, the Clifford volume element is central (up to convention) and is not an independent 5D chirality operator. Distinguish:

- `Γ(5)` / bulk Clifford multiplication and any Pin lift;
- the four-dimensional chirality operator `γ⁵_(4)` acting on the zero-mode spinor;
- the orientation/local-system data of the fold;
- the two orbifold/fold fixed-point boundary conditions, if the geometry actually has two such fixed points.

The expression `Pψ(y)=ε γ⁵ ψ(−y)` alone does not prove a single chiral zero mode. Derive the allowed parity at both fixed points, solve the zero-mode equation with the induced boundary conditions, and compute kernel/cokernel as representations. Do not assume `S¹/Z₂` as a chirality mechanism or use a boundary condition whose desired chirality was inserted by hand.

## 3.10 E8 support enumeration versus carrier classification

The prior candidate enumeration has the following regression counts, which must be independently reproduced before they can be frozen:

| Support size | Candidate supports | Candidate W₀-orbits |
|---:|---:|---:|
| 1 | 50 | 1 |
| 2 | 975 | 3 |
| 3 | 9,600 | 6 |
| 4 | 51,900 | 14 |
| 5 | 156,600 | 21 |
| 6 | 262,500 | 30 |
| 7 | 231,600 | 22 |
| 8 | 97,200 | 10 |
| **Total** | **810,425** | **107** |

These are regression targets, not accepted facts until two genuinely different algorithms reproduce them. Reuse S94's exact E8 roots, brackets, and Jacobi certificate (`mathematics.jordan.Session94Strat`) as a checked input. Do not pretend the generic `RootSystemAlgebra` handles exceptional E8 if its registered law refuses exceptional types.

A Vinberg support is not merely a root subset whose generated set happens to close. The carrier must identify a generic nilpotent element `e`, the accompanying torus/character/coweight, the graded support algebra, and the relevant completeness, regularity, local-flatness, and semisimple graded-subalgebra tests. Enumeration and carrier classification are separate deliverables.

**Explicit resource budget:** record wall time, peak memory, candidate count, root-subset count, and per-size truncation. Default budget: 900 seconds total CPU/wall-clock for the bounded enumeration stage, 4 GiB process memory, and 1,000,000 candidate objects; stop safely at the cap and report `BLOCKED_WITH_EXACT_REASON[RESOURCE_BUDGET]`. The budget is a reproducibility cap, not evidence that omitted cases do not exist. Use two independent algorithms with different traversal/representation strategies.

## 3.11 Added rulebook — Rules 136–146

136. **Source-first tensor rule:** no occupancy tensor enters a proof until its kernel, measure, origin, normalization, signature, and units are fixed from source.
137. **Positivity rule:** PSD is proved, never assumed from a symbol or from a Lorentzian curvature contraction.
138. **Moment rule:** raw fixed-origin moments and region-specific central moments are distinct; use the parallel-axis term.
139. **Projection rule:** orthogonal projection uses `P_v A P_v|_{v⊥}`; no substituted Schur-complement shape matrix.
140. **Boundary-spectrum rule:** projected boundary measures generally depend on the full compression spectrum, not only determinant and Rayleigh quotient.
141. **Rayleigh rule:** minimum Rayleigh quotient selects an eigenspace only when the source dynamics justify that minimisation; degeneracy means no unique line.
142. **Genericity rule:** matrix-space codimension transfers to physical-state space only with a proved transversality/submersion condition.
143. **Stability rule:** use a correctly stated Davis–Kahan bound with its actual gap hypotheses; distinguish an unoriented line from an oriented vector.
144. **Cascade rule:** initial spectral flags and recursively recomputed cascade flags are different objects until equality is proved.
145. **Comparator/chirality rule:** CC08, CCM07, bulk five-dimensional Clifford volume, and four-dimensional chirality remain separately typed.
146. **Architecture rule:** all S96 code follows `Algebra → concrete builder / registered operations → MathTool → typed flow`; no parallel engine, direct-bypass production path, or docs-only implementation.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Focus |
|---|---:|---:|---|
| A | T7381–T7395 | 15 | Preflight, S95 reproduction, errata, ADs, rules, preregistration, architecture plan |
| B | T7396–T7430 | 35 | Occupancy tensor, corrected ellipsoid geometry, extremal mode, direction theorem, stability, cascade flag |
| C | T7431–T7450 | 20 | Gamma/units, coarea, exact box quotient, local update, saturation, termination, confluence |
| D | T7451–T7475 | 25 | Q-generators, gap, native gluing, Tannakian/H-ISO comparison |
| E | T7476–T7495 | 20 | SL(5) instability, full Kempf scope, A3 filtration and selection status |
| F | T7496–T7515 | 20 | Correctly staged CC08 and CCM07 finite spectral comparators |
| G | T7516–T7530 | 15 | Fold orientation, Pin/Clifford lift, 4D chirality and zero modes |
| H | T7531–T7550 | 20 | E8 frontier, common-origin integration, SST, verification, release |
| **Total** | **T7381–T7550** | **170** | |

## Block A — Preflight and preregistration (T7381–T7395)

**T7381 — ★ Live repository preflight.** Fetch the actual `ccdr-derivation-audit` head. Record full commit/tree SHAs, parents, timestamp, working tree state, remotes, and divergence. Do not rely on the previously observed HEAD without refreshing it.

**T7382 — ★ S95 bundle verification.** Verify `session95.bundle`, refs session80–86 and session88–95, handoff/report hashes, and the claimed S95 FINAL2 data. Explicitly distinguish bundle objects from public GitHub objects. Record `CI_NOT_RUN` unless CI actually ran.

**T7383 — ★ S95 source/audit input recovery.** Recover the exact `Session95_audit.md` from the S95 source/bundle if present. If absent, record `SOURCE_INPUT_MISSING`; never synthesize a replacement audit. Verify the other S92–S95 audit inputs.

**T7384 — ★ Public-tree reconciliation.** Compare actual public tree with the authoritative S95 FINAL tree and current work. Produce a two-parent merge or minimal reproducible repair. Restore missing prompt/audit/coverage paths only from verified sources; remove `pax_global_header`; repair `.gitattributes` and `.gitignore`; do not discard later valid work.

**T7385 — ★ S95 regression reproduction.** Re-run the S95 verifier, mutants, and independent checks from source. Record reproduced counts separately from inherited report counts and reconcile any mismatch before proceeding.

**T7386 — ★ AD ledger.** Record AD-161–165 exactly from the author-approved source. Add AD-166–172 defaults from §2 unless an explicit author answer overrides them. Show source and provenance for every answer.

**T7387 — ★ Rulebook merge.** Carry Rules 1–135 without semantic drift and add Rules 136–146. Check duplicate numbering, cross-references, and contradictions.

**T7388 — ★ Mathematical correction register.** Freeze the occupancy specification gaps, dimensional audit, moment additivity correction, projection-shape correction, perimeter counterexample, coarea formula correction, Davis–Kahan conditions, genericity caveat, cascade-flag distinction, Kempf scope discrepancy, CC08/CCM07 stage separation, and 5D/4D chirality distinction.

**T7389 — ★ Task and evidence preregistration.** Freeze the 170-task ledger, dependencies, exact inputs, expected output schemas, negative-test cases, and proof obligations. No production implementation before this commit.

**T7390 — ★ Architecture inventory.** Inspect current `CCDRFinitePathAlgebra`, `ConcreteMathematics`, `CCDRBoxFoldGeometry`, `CCDRFinitePathSession95Operations`, `TypedGraph`, MathTool registration, existing fold/selection operation IDs, tests, and coverage. Publish an explicit reuse/extension map per §6. No duplicate engine or operation family.

**T7391 — ★ Data fixture freeze.** Identify source-backed native CCDR state fixtures and S95 regression fixtures. Separate test fixtures from production data; freeze 84-star census and exact graph components as inputs only after validating hashes.

**T7392 — ★ Units and convention preregistration.** Freeze dimension symbols and unit conventions for `χ_k`, `G_k`, `ρ`, `W_k`, `c_W`, moment kernels, and both quotient-density conventions. Do not assign a numerical `γ` or `f`.

**T7393 — ★ Provenance schema.** Define typed provenance/status records and schemas for occupancy, direction, Q-generator, filtration, comparator, orientation, and E8 results. Reject untyped booleans or free-form claims as proof certificates.

**T7394 — ★ PREREG commit.** Commit only the preregistration, input hashes, source inventory, and tests/fixtures that do not alter production behaviour. Record full SHA. It must precede FLOW.

**T7395 — ★ A-block stop gate.** Confirm 15/15 tasks terminal, all source gaps explicit, and PREREG is an ancestor of implementation. If core S95 source is unavailable, continue only on independent tasks and mark dependent tasks blocked.

## Block B — Occupancy, ellipsoid geometry, fold-direction theorem (T7396–T7430)

**T7396 — ★ Occupancy carrier.** Implement the source-backed typed input for `U_ab`; reject missing measure, domain, kernel, reference point, normalization, or provenance.

**T7397 — ★ Moment kernel definition.** Extract and encode the exact source definition of `Mhat_ab`. If unavailable or ambiguous, return `OCCUPANCY_SPECIFICATION_INCOMPLETE`; do not substitute `x_a x_b` by convenience.

**T7398 — ★ Origin and normalization.** Determine fixed-origin versus centroid-based moments, trace convention, scaling, and coordinate covariance. Prove the transformation law.

**T7399 — ★ Raw-moment additivity.** Derive the fixed-kernel raw-integral union/intersection rule, including overlap correction. Test on exact disjoint and overlapping domains.

**T7400 — ★ Central-moment parallel-axis law.** Implement and verify the parallel-axis term for disjoint regions. Include an explicit counterexample to naive central-moment additivity.

**T7401 — ★ Dimensional audit.** Compute dimensions term-by-term for `ρ_matter`, `W_k`, `G_k`, `c_W`, `Mhat`, and `U`. Report mismatch or exact source-consistent rescaling. No hidden units.

**T7402 — ★ Positivity audit.** Prove or refute `w≥0` and `U⪰0` under source signature and assumptions. If not proven, switch to signed symmetric tensor status and block PSD-only selection.

**T7403 — ★ Frame covariance.** Prove `U→RURᵀ` under orthogonal frame change, with all measure/kernel transformations included. Test exact random rational orthogonal transformations where feasible.

**T7404 — ★ Exact occupancy regression.** Compute `U` for source-authorized boxes, balls, and ellipsoids; compare independent symbolic and exact rational implementations.

**T7405 — ★ Ellipsoid projection volume theorem.** Prove the stated `(n−1)`-volume formula. Check edge dimensions and degeneracy limits.

**T7406 — ★ Projected shape matrix.** Replace any incorrect Schur-complement-like expression by `P_v A P_v|_{v⊥}`; verify its spectrum and projection geometry on exact examples.

**T7407 — ★ Boundary-measure counterexample.** Run the mandatory `diag(1,2,4)` / `v₁` / `v₂` example. Reproduce equal determinant and Rayleigh quotient, equal area, and unequal perimeter exactly or with certified interval bounds.

**T7408 — ★ Proposed scalar Phi audit.** Test whether the proposed boundary functional depends only on the advertised scalar invariants. Prove additional hypotheses or return `MORSE_REFUTED`; do not assume a unique eigenline.

**T7409 — ★ Shape functional definition.** Define the exact source `Φ`/`χ` functional, variables, admissible deformations, normalisation, and differentiability. If source does not define it, mark the missing premise.

**T7410 — ★ Rayleigh–Ritz identity.** Prove `min_Q min_i (QᵀUQ)ii = λ_min(U)` for symmetric U. Cite the exact algebraic argument and distinguish it from the stronger Schur–Horn theorem.

**T7411 — ★ Equality locus.** Characterise all minimising frames and the minimum eigenspace. Verify that equality gives a line only in the simple-eigenvalue case.

**T7412 — ★ Degenerate minimum.** Compute the minimiser variety when multiplicity exceeds one. Return `NO_SELECTION` for a unique line; do not break ties by coordinate order.

**T7413 — ★ Candidate direction object.** Define an O(n)-equivariant typed `DirectionLine` from the simple minimum eigenspace, with no orientation field unless a separate orientation proof exists.

**T7414 — ★ Line versus vector.** Prove sign ambiguity under eigenvector replacement and classify what additional oriented datum would be required. No coordinate-sign convention counts as native orientation.

**T7415 — ★ Native update-law inventory.** Identify the exact native state update `U_λ` (or prove none is present). Separate state transition law from a diagnostic recomputation.

**T7416 — ★ Mode-to-direction bridge.** Derive or refute the map from a dynamical unstable mode to the spatial fold direction. The Rayleigh selector alone is insufficient.

**T7417 — ★ Eigenmode classification.** Compute simple, degenerate, and crossing cases of the relevant Hessian/operator. Record multiplicity and symmetry stabilisers.

**T7418 — ★ Deformation families.** Separate the volume-preserving log-extent family (`Σs_i=0`) from general symmetric strain. Compute which family the source actually authorizes.

**T7419 — ★ Curvature coefficient audit.** Determine the dimensions/sign of `c_W W_k/G_k` from the source. Keep `c_W` symbolic unless derived; no numerical fitting.

**T7420 — ★ Gamma relation.** Derive `γ_k=G_{k−1}/G_k` and its units. If the source defines a different relation, document both and identify the governing one.

**T7421 — ★ Shape Hessian.** Compute the Hessian of the exact source functional around boxes, balls, and ellipsoids where defined. Include symbolic eigenvalues and degeneracies.

**T7422 — ★ Morse hypotheses.** State differentiability, compactness, nondegeneracy, and boundary assumptions needed for a Morse conclusion. Prove them or mark the theorem conditional/refuted.

**T7423 — ★ Matrix-space multiplicity codimension.** Verify the codimension `r(r+1)/2−1` for the exact symmetric-matrix stratum and state its multiplicity assumptions.

**T7424 — ★ Pullback genericity.** Check rank/submersion/transversality of the physical-state-to-U map. Do not claim matrix-space codimension in state space without this proof.

**T7425 — ★ Davis–Kahan bound.** State and apply the correct subspace perturbation bound with the exact gap definition and `||E||` hypotheses. Reject the unsupported `||E||/Δ` form.

**T7426 — ★ Local selector stability.** Prove continuity/stability of the simple eigenline under the stated perturbation bound; distinguish stability of the line from the orientation and dynamics claims.

**T7427 — ★ Initial versus recursive flag.** Construct both `INITIAL_SPECTRAL_FLAG` and `RECURSIVE_CASCADE_FLAG` on the same fixtures. Compare them directly.

**T7428 — ★ Cascade commutation.** Determine whether the quotient/update operation preserves the initial eigenflag. Prove a commutator/equality theorem or return `CASCADE_FLAG_NOT_RECURSIVE`.

**T7429 — ★ Rank and saturation separation.** Verify no inference from `χ_D^sat→1` to rank-one purity. Keep `OPEN_HYPOTHESIS_RANK_ONE` unless a separate native proof succeeds.

**T7430 — ★ Fold-direction terminal.** Output the strongest valid theorem: `DIRECTION_DERIVED[unoriented-line]`, `DIRECTION_DERIVED[oriented-vector]`, `DIRECTION_CONDITIONAL[...]`, `DIRECTION_DEGENERATE`, `MORSE_REFUTED`, or `DIRECTION_MAP_ABSENT`, with exact assumptions and falsifier.

## Block C — Gamma, units, coarea, update and termination (T7431–T7450)

**T7431 — ★ Source chi definition.** Quote the exact source definition of `χ_k` and distinguish it from any reconstructed or normalized version.

**T7432 — ★ Gamma dimensions.** Compute dimensions of `G_k`, `G_{k−1}`, and `γ_k`; reconcile with the units in the quotient law.

**T7433 — ★ Coarea convention.** Define whether integrated content, density, or another source quantity is preserved by quotienting. Freeze the convention before deriving ratios.

**T7434 — ★ Box pre-event derivation.** Derive `A_pre=2VΣ_i l_i^{-1}` and the corresponding source `χ_k` for the stated box convention.

**T7435 — ★ Box post-event derivation.** Derive `A_post=2(V/l_a)Σ_{b≠a}l_b^{-1}` under the coarea-preserved-content convention.

**T7436 — ★ Corrected quotient ratio.** Derive the ratio with `γ_k l_a`; identify and reject the shorter inconsistent expression under this convention.

**T7437 — ★ Alternative fixed-density convention.** Derive the alternative quotient law independently and explain exactly when it applies. No mixing of conventions.

**T7438 — ★ Exact box regression.** Test isotropic and anisotropic boxes, all axes, and dimension changes using exact rational side lengths.

**T7439 — ★ Native update operator.** Type the transition update `U_λ`; identify whether it is local, deterministic, continuous, and composable. If not supplied by source, return `UPDATE_LAW_ABSENT`.

**T7440 — ★ One-dimension-at-a-time check.** Prove each permitted update lowers dimension by exactly one and is local/asynchronous. Reject simultaneous multi-axis collapse as a substitute.

**T7441 — ★ Local saturation condition.** Derive the local saturation predicate from source. Do not reinterpret it as global purity or as a rank statement.

**T7442 — ★ Regional event.** Define `χ_k(U)≥1` and `Π_{k,r}:U→U/E` with exact domain/codomain and regularity hypotheses. Keep local and global events distinct.

**T7443 — ★ Re-trigger conditions.** Derive post-event regional re-trigger conditions from the actual update, replacing pointwise exclusions only where proven.

**T7444 — ★ Residue fraction.** Keep `f` symbolic; derive its allowed range and where it enters the termination theorem. No author-supplied numerical value.

**T7445 — ★ Termination threshold.** Derive the stopping inequality as a function of `γ_k` and `f`; list sufficient and necessary conditions separately.

**T7446 — ★ Sequential versus direct quotient.** Compare direct rank-r and composed rank-one quotients. Characterise precisely when they differ; test contact, radial, and non-Hausdorff regressions.

**T7447 — ★ Confluence.** Test whether different legal local update orders yield isomorphic outcomes. If not, classify nonconfluence; do not assume order independence.

**T7448 — ★ CDT transfer gap.** Recompute the transfer estimate with corrected units and coarea. Report symbolic lower/upper bounds and failure cases.

**T7449 — ★ Perturbed event stability.** Determine conditions under which the local threshold and selected direction survive perturbations. Use the proven spectral gap only.

**T7450 — ★ Transition terminal.** Report local update, saturation, quotient, re-trigger, termination and confluence as separate verdicts. No single `TRANSITION_DERIVED` label may conceal a missing component.

## Block D — Q-generators, spectral gap and native gluing (T7451–T7475)

**T7451 — ★ Q input carrier.** Define the native state/fibre/edge carrier from which a candidate Q-generator is supposed to arise. Keep supplied-ι and H-ISO branches separate.

**T7452 — ★ Local generator construction.** Construct the local candidate generator from the derived fold state and no additional plane. If there is no native construction, report `Q_GENERATOR_NOT_DERIVED`.

**T7453 — ★ Self-adjointness.** Prove the generator is self-adjoint on its actual domain, with boundary/domain conditions stated. A symmetric matrix on a sample does not prove the global operator theorem.

**T7454 — ★ Equivariance.** Prove covariance under the native gauge/frame group and compatibility with transition maps.

**T7455 — ★ Gap definition.** Define the spectral gap (operator, spectrum, essential spectrum, multiplicity, and interval). Do not insert an arbitrary positive constant.

**T7456 — ★ Isolated eigenspace.** Prove the candidate extremal eigenspace is isolated and of the required multiplicity. Degenerate cases remain families.

**T7457 — ★ Gap stability.** Derive the gap perturbation bound and the admissible perturbation range. Keep it separate from the direction-line bound.

**T7458 — ★ Local Q projector.** Construct the local projector only from the certified isolated eigenspace; provide exact idempotence, rank, and equivariance checks.

**T7459 — ★ Overlap data.** Identify native overlaps, transition maps, and their provenance between the 17 S95 components. No artificial shared basepoint.

**T7460 — ★ Cocycle condition.** Test exact overlap cocycle/composability on all available triples. Report failed triangles and pair dependence.

**T7461 — ★ Gluing construction.** Attempt the global Q-carrier from T7458–T7460. A global object requires a proved sheaf/vector-bundle or equivalent descent condition.

**T7462 — ★ Gluing obstruction.** Compute the precise obstruction class/cocycle or exact missing datum. Do not call local existence global existence.

**T7463 — ★ Path-independence.** Test path independence and holonomy action on the local eigenspaces. Distinguish unitary transport from preservation of the candidate plane.

**T7464 — ★ Q versus holonomy plane.** Compare the spectrally selected Q with S95 holonomy-derived planes on each component. Record equality, mismatch, or absence.

**T7465 — ★ Connection compatibility.** Determine whether the induced connection preserves the local Q subbundle and whether its holonomy reduces to the proposed stabiliser.

**T7466 — ★ Tannakian tensor category.** Reuse S95 `TannakianReconstructionAlgebra`; determine the category generated by the frozen native tensor family and its morphisms.

**T7467 — ★ Endomorphism algebra.** Recompute `End_T(L)` exactly and verify the S95 result `C` or report a sourced discrepancy.

**T7468 — ★ H-ISO branch.** Re-run H-ISO theorem checks as a separately typed conditional branch. Do not silently make it native.

**T7469 — ★ Q_ISO versus Q_hol.** Compare the H-ISO orbit plane with holonomy and spectral candidates on CX-PL and CX86-PLANE3. Prove uniqueness only modulo the correct stabiliser.

**T7470 — ★ Native compatibility test.** Test whether the native `σ,q,h,J`, Clifford action, and projectors force H-ISO. Otherwise provide a countermodel satisfying native conditions with nonzero Kähler angle.

**T7471 — ★ Common-plane criterion.** State necessary and sufficient conditions for a common Q over components; check whether they are satisfied by native data.

**T7472 — ★ Q-generator countermodels.** Construct negative tests: no gap, degenerate eigenspace, non-self-adjoint candidate, non-equivariant update, and failed cocycle.

**T7473 — ★ Typed Q arrow.** Construct the typed output arrow from fold state to local/global Q, including exact conditional premises and source provenance.

**T7474 — ★ Q terminal matrix.** Per component report `Q_NATIVE`, `Q_LOCAL_ONLY`, `Q_CONDITIONAL`, `Q_NOT_DERIVED`, or `Q_NO_GO_SCOPED` and the reason.

**T7475 — ★ Q-carrier terminal.** Give the global Q result; no supplied global plane or assumed gluing is permitted.

## Block E — A3, Kempf filtration and selector status (T7476–T7495)

**T7476 — ★ 84-star census.** Reproduce the frozen 84-star census and classify data completeness, one-line/multi-line strata, and S95 provenance.

**T7477 — ★ Torus discrepancy audit.** Reproduce the 63 flag-torus unstable, 64 standard-torus unstable, and 20 semistable-in-both diagnostics. Identify the exact one-star discrepancy.

**T7478 — ★ SL(5) action preregistration.** Specify the precise action on the relevant projective/Grassmannian/Plücker carrier, the line bundle/linearisation, and invariant norm before classifying points.

**T7479 — ★ Full instability predicate.** Evaluate full SL(5) instability for all 84 stars; a torus diagnostic may screen candidates but cannot serve as the exhaustive predicate without proof.

**T7480 — ★ Kempf optimal parabolic.** For every full-SL(5)-unstable point, compute/certify the optimal parabolic and its uniqueness. Include the previously missed standard-torus-only unstable candidate.

**T7481 — ★ Adapted one-parameter subgroups.** Compute the adapted 1-PS classes inside each optimal parabolic. Do not claim a unique 1-PS where the theorem only gives a unique parabolic.

**T7482 — ★ Kempf filtration.** Extract the induced weighted filtration and associated graded object for every unstable star. Verify exact weights and equivariance.

**T7483 — ★ Hesselink strata.** Classify instability strata and orbit closures; report semistable, unstable, and unclassified points separately.

**T7484 — ★ Initial versus recursive filtration.** Compare Kempf filtration, initial spectral flag, and recursively recomputed cascade flag. Prove equivalence or keep three distinct objects.

**T7485 — ★ Plücker–Gram certificate.** Reproduce exact rank-one Plücker–Gram conditions and stabiliser dimensions, including S95 regressions. Characterisation does not equal selection.

**T7486 — ★ Invariant blindness.** Reconfirm that SL(5) invariants cannot select the relevant nullcone locus where the theorem applies. Do not resurrect a selector from an invariant that is constant/vanishing there.

**T7487 — ★ Incidence covariants.** Compute available incidence covariants and their transformation laws. Test whether they separate A3 from competing loci.

**T7488 — ★ U(5)/Hermitian data.** Determine whether the native Hermitian structure supplies a legitimate selector beyond SL(5) invariants. Any added datum must be native or explicitly conditional.

**T7489 — ★ Stabiliser theorem.** Verify exact stabiliser dimensions and compare against the S95 value 13. Explain every exceptional point.

**T7490 — ★ Descent.** Compute descent of the selected/characterised locus under the relevant equivalence relation and identify unresolved gluing.

**T7491 — ★ Candidate selector.** State the exact candidate rule from the Kempf/cascade data and list all assumptions it needs.

**T7492 — ★ Falsification suite.** Test the selector against multi-line stars, the 63/64 discrepancy, semistable points, nullcone invariants, and frame changes.

**T7493 — ★ Native status.** Decide whether each selector ingredient is `NATIVE`, `DERIVED`, `DECLARED`, or `PREMISE_SUPPLIED`.

**T7494 — ★ A3 decision.** Return `A3_DERIVED`, `A3_CONDITIONAL`, `A3_PREMISE`, `A3_NOT_SELECTED`, or `A3_NO_GO_SCOPED`; no status inflation.

**T7495 — ★ A3/Kempf terminal.** Summarise classification, optimal parabolics, cascade equality, selection and the exact remaining obstruction.

## Block F — Stage-correct finite spectral comparators (T7496–T7515)

**T7496 — ★ Comparator branch types.** Define separate typed branches `CC08_WHY_SM` and `CCM07_ALR`; reject a single merged comparator object.

**T7497 — ★ CC08 initial triple.** Encode the initial `(A,H,J)` problem and its irreducibility/separating-vector conditions at the correct stage.

**T7498 — ★ CC08 grading stage.** Impose and check the grading after the initial triple stage; report any dependence on assumptions.

**T7499 — ★ CC08 order-one subalgebra.** Classify candidate `A_F⊂A` satisfying order one at the appropriate stage. Compare the result with `A=M₂(H)⊕M₄(C)` and its even algebra.

**T7500 — ★ CC08 finite data.** Construct the finite Hilbert-space representation and reality data with exact dimensions and multiplicities; distinguish input from output.

**T7501 — ★ CCM07 A_LR stage.** Encode `A_LR=C⊕H_L⊕H_R⊕M₃(C)` without transplanting CC08's initial irreducibility/separating-vector conclusion.

**T7502 — ★ CCM07 bimodule.** Construct `M_F=E⊕E⁰`, verify its dimension 32 and its left/right actions.

**T7503 — ★ CCM07 off-diagonal T.** Encode the off-diagonal block `T`, its allowed components, and its source restrictions.

**T7504 — ★ CCM07 maximal A(T).** Compute and verify `A(T)≃C⊕H⊕M₃(C)` under the actual conditions.

**T7505 — ★ Generation count input audit.** Mark `N=3` as an input of the relevant CCM07 construction, not as a derived S96 family count.

**T7506 — ★ Comparator-stage separation.** Demonstrate with typed tests that CC08 irreducibility/separating-vector constraints are not automatically imposed at the initial CCM07 A_LR stage.

**T7507 — ★ Native finite algebra candidates.** Feed only the S96 native Q/A3 outputs into the separate comparator branches. Keep missing inputs missing.

**T7508 — ★ Representation and multiplicity.** Compute irreducible representation content and multiplicity spaces exactly for each comparator branch.

**T7509 — ★ First-order condition.** Check the order-one condition for each branch at the stage where its source construction requires it.

**T7510 — ★ Real structure and grading.** Check `J`, grading, KO-dimension, and compatibility conditions independently for both branches.

**T7511 — ★ D_F constraints.** Compute the allowed finite Dirac blocks and first-order kernel; do not insert a desired nonzero block.

**T7512 — ★ Higgs/fluctuation module.** Count irreducible Higgs doublet representations via the S95/AD-156 criterion, not by block count. Comparator-only results remain external.

**T7513 — ★ Yukawa and family status.** Separate permitted Yukawa blocks from their values; mark `N=3` as input where applicable. Do not derive three generations from the comparator.

**T7514 — ★ Cross-branch comparison.** Produce a table of CC08, CCM07, and native CCDR finite data, with every mismatch and assumption visible.

**T7515 — ★ Spectral comparator terminal.** Report what is reproduced, what is input, and what remains underdetermined. Do not change the native STRICT terminal based on comparator success.

## Block G — Fold orientation and chirality (T7516–T7530)

**T7516 — ★ Fold orientation carrier.** Define the orientation line/local system of the actual fold from native geometric data. Separate local orientability from a global orientation choice.

**T7517 — ★ Clifford dimension audit.** Define the bulk Clifford module and distinguish `Γ(5)`/volume element from four-dimensional `γ⁵_(4)`. State signature conventions.

**T7518 — ★ Pin/spin lift.** Determine whether the fold reflection admits a native Pin or spin lift. Compute the sign cocycle and its provenance.

**T7519 — ★ Fixed-point geometry.** Identify whether the native fold has one or two fixed-point/boundary components. Do not presume an orbifold quotient.

**T7520 — ★ Boundary condition at first fixed point.** Derive the allowed spinor boundary condition from the geometric lift and native data.

**T7521 — ★ Boundary condition at second fixed point.** Derive the second condition independently. Check compatibility and global consistency.

**T7522 — ★ Zero-mode equation.** Solve the actual bulk Dirac zero-mode equation with both derived boundary conditions.

**T7523 — ★ Chiral kernel/cokernel.** Compute 4D chiral kernel and cokernel as representations, not merely the index.

**T7524 — ★ Single chiral mode test.** Determine whether exactly one chiral zero-mode sector is forced, permitted, excluded, or underdetermined.

**T7525 — ★ Orientation/holonomy comparison.** Compare fold orientation, spin-lift cocycle, S95 holonomy orientation, and spectral flow without conflating them.

**T7526 — ★ Reflection countermodels.** Test parity assignments that would insert chirality by hand; ensure the verifier rejects them as non-native.

**T7527 — ★ 5D/4D notation test.** Add regression tests preventing `Γ(5)` from being used as an independent 5D chirality operator or confused with `γ⁵_(4)`.

**T7528 — ★ Local-to-global orientation.** Prove the orientation local system glues globally or report its obstruction class.

**T7529 — ★ Chirality provenance.** Label each boundary condition, sign, and zero-mode result as native, derived, supplied, or conditional.

**T7530 — ★ Chirality terminal.** Return `CHIRALITY_DERIVED`, `CHIRALITY_CONDITIONAL`, `CHIRALITY_NOT_DERIVED`, or a scoped no-go, with the actual zero-mode representation.

## Block H — E8 support frontier, integration, SST and release (T7531–T7550)

**T7531 — ★ E8 exact carrier/input.** Load S94 `Session94Strat` exact E8 root vectors, bracket data, and Jacobi certificate. Verify hashes and bracket identities before using them.

**T7532 — ★ E8 bounded enumeration.** Run the support enumeration under the explicit §3.10 budget. Record per-size counts, wall time, memory, truncations, and failure reasons.

**T7533 — ★ Independent enumeration A.** Implement/execute the first support enumeration algorithm with deterministic ordering and exact duplicate handling.

**T7534 — ★ Independent enumeration B.** Implement a genuinely different algorithm/data representation. It must not reuse the primary traversal as its proof of completeness.

**T7535 — ★ Support-count reconciliation.** Compare both algorithms against the 810,425 and 107-orbit regression table. Any discrepancy is an erratum, not a tolerance.

**T7536 — ★ W₀ orbit certification.** Certify orbit representatives and stabilisers; no floating-point canonicalisation.

**T7537 — ★ Grading/coweight.** For each candidate support, compute the integral coweight/character and exact integer grading.

**T7538 — ★ Generic nilpotent carrier.** Construct the generic nilpotent element `e` and its graded algebra carrier for candidate supports. Distinguish the element from the support set.

**T7539 — ★ Vinberg criteria.** Test completeness, regularity, local flatness, and semisimple graded-subalgebra conditions with exact certificates.

**T7540 — ★ E8 carrier terminal.** Separate `SUPPORT_ENUMERATED` from `VINBERG_CARRIER_CLASSIFIED`; report frontier and blockers.

**T7541 — ★ Integration graph.** Assemble only arrows with completed certificates: occupancy → mode → direction → fold → Q → A3 → finite comparator → orientation/chirality. Each edge includes conditions and falsifier.

**T7542 — ★ Provenance closure.** Verify there is no hidden `PREMISE_SUPPLIED` object entering a claimed native/derived arrow. Trace every terminal to its input sources.

**T7543 — ★ STRICT synthesis.** Recompute the STRICT Standard Model terminal from the task ledger. Preserve any remaining `P*` and missing links.

**T7544 — ★ SPLIT_ALL synthesis.** Recompute SPLIT_ALL separately. Report differences from STRICT and do not allow it to govern.

**T7545 — ★ Common-origin theorem gate.** Determine whether the transition objects are actually linked to the SM objects by typed, native arrows. Otherwise report `SEPARATE_PROGRAMMES[missing link]`.

**T7546 — ★ Gate and diagram.** Update the gate version and generate the dependency diagram from task verdicts, never from a manually curated desired conclusion.

**T7547 — ★ Complete ledger.** Produce all 170 task verdicts, ★ checks, dependencies, status/provenance, and zero unclassified tasks.

**T7548 — ★ Code, test, and coverage acceptance.** Verify every new operation is registered, MathTool-visible, reachable through the typed graph, covered, and exercised by public-path integration tests. No direct-builder-only acceptance.

**T7549 — ★ Independent verification and release fixpoint.** Run focused Maven tests, S95 regressions, independent Python verifier, mutation suite, archive/hash checks, public-tree profiles, and fixpoint check. Commit only after `committed = fresh`.

**T7550 — ★ FINAL and handoff.** Create `RELEASE_S96.json`, `session96.bundle`, release manifest, public delta, WEB_UPLOAD_FIXUP, handoff with T7551 pointer, all unresolved AD questions with defaults, exact terminals, and verified SHAs.

---

# 5. REQUIRED DEPENDENCY ORDER

1. **Block A first.** T7381–T7394 establish inputs, source integrity, corrections, architecture inventory and preregistration. T7394 is an ancestor of every production FLOW commit. T7395 is the stop gate.
2. **Block B:** T7396–T7404 (occupancy carrier and exact moment data) → T7405–T7408 (projection/shape audit) → T7409–T7414 (functional and Rayleigh candidate) → T7415–T7422 (native dynamics and Morse analysis) → T7423–T7426 (genericity/stability) → T7427–T7430 (cascade and terminal).
3. **Block C:** T7431–T7433 before T7434–T7437; T7438 regression after both conventions; T7439–T7445 update/termination chain; T7446–T7449 direct/sequential, confluence, transfer and stability; T7450 terminal.
4. **Block D:** T7451–T7457 (carrier, generator, self-adjointness, equivariance, gap) → T7458–T7460 (local projectors and overlap cocycle) → T7461–T7465 (gluing and holonomy) → T7466–T7470 (Tannakian/H-ISO) → T7471–T7475 terminal. A global Q task cannot pass if a required local eigenspace/gap is absent.
5. **Block E:** T7476–T7477 census and torus discrepancy → T7478–T7479 preregistered full SL(5) predicate → T7480–T7483 Kempf/Hesselink → T7484–T7489 flag, Plücker, invariants, covariants, stabilisers → T7490–T7495 descent, selector and terminal.
6. **Block F:** T7496 branch types first. CC08 chain T7497–T7500. CCM07 chain T7501–T7505. Separation T7506 before feeding native data T7507–T7514. T7515 terminal.
7. **Block G:** T7516–T7518 orientation/Clifford lift → T7519–T7521 fixed-point boundary data → T7522–T7524 zero modes → T7525–T7529 comparison/provenance → T7530 terminal.
8. **Block H:** T7531 input/Jacobi verification → T7532 budget → T7533 and T7534 independent enumerations → T7535–T7540 E8 classification. T7541–T7547 integration and synthesis after relevant block terminals. T7548–T7550 implementation, verification and release. T7549 fixpoint must precede FINAL.

A failed prerequisite makes dependent ★ tasks `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`; it must never be silently skipped or replaced by a hand-supplied object. Independent blocks may continue where mathematically independent.

---

# 6. IMPLEMENTATION REQUIREMENTS — MANDATORY ARCHITECTURE

## 6.1 Non-negotiable pipeline

**All production code MUST follow:**

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

This is an implementation constraint, not a suggested style. A method that computes the right number but bypasses the existing Algebra/MathTool/typed-flow path does **not** satisfy a task. Direct builder calls are permitted only inside unit tests and independent checkers, never as the only production execution path.

### Layer 1 — Algebra

- Put domain mathematics, carriers, laws, exact predicates, and reusable algorithms in the existing concrete mathematics algebra(s).
- Each carrier must declare its domain predicate, invariance/equivariance law, exactness conditions, and output type.
- Do not put session-specific orchestration, expected verdicts, target counts, or scenario-specific constants inside an algebra.
- Preserve the existing separation between source data, algebraic laws, and typed execution.

### Layer 2 — Concrete builder / registered operations

- Build typed values from existing algebra results. Do not create a second path engine, hidden singleton registry, wrapper framework, or side-channel result store.
- Register each new operation through the established `CCDRFinitePathAlgebra` registration path.
- Operation result records must carry proof/certificate data, assumptions, provenance, and terminal status. No `Object`, untyped map, stringly-typed boolean, or hard-coded status result.
- Reuse existing fold geometry and operation registrations; do not duplicate equivalent operations under new names.

### Layer 3 — MathTool

- All operations must be discoverable and executable by MathTool through the established algebra-transfer mechanism.
- Follow the existing execution pattern used by S95 session operations, including the established `math.flow(...).performAlgebraTransfer("CCDRFinitePath.<operation>")` route where appropriate.
- Ensure inputs/outputs are serializable/inspectable by the tool and errors are typed, deterministic, and fail closed.
- No operation may return a precomputed conclusion merely because the scenario key matches a fixture.

### Layer 4 — Typed flow

- Add each operation to the existing typed graph/scenario matrix and connect it to its real upstream/downstream types.
- Declare prerequisites and constraints in the typed graph. The flow graph must reject missing occupancy definitions, missing gap certificates, unglued local Q, non-recursive flags, and premise-supplied orientation where a native result is required.
- Make every dependency edge explicit and test the actual public typed-flow path.

## 6.2 Explicit repository reuse map

Before coding, inspect current source and implement against the actual branch. The prior source audit found these relevant classes/components; re-verify they still exist and have not changed:

| Existing component | Required S96 treatment |
|---|---|
| `CCDRFinitePathAlgebra.java` | Main registration point. Add the S96 registrar here; do not create a parallel algebra registry. |
| `CCDRFinitePathSession95Operations.java` | Follow its existing session-operation registration/execution pattern. |
| `CCDRFinitePathSession96Operations.java` | Create the S96 registrar and operation definitions; register it from `CCDRFinitePathAlgebra`. |
| `CCDRBoxFoldGeometry.java` | Reuse and correct/extend for projection, coarea, box quotient, and fold geometry. Do not create a parallel box/fold engine. |
| `ConcreteMathematics.java` | Wire only genuinely needed existing/new algebra instances. Do not instantiate duplicate abstractions. |
| `BoundedLInfinityAlgebra` | Reuse only if the exact update/generator laws require its higher-bracket capability; do not force a fit. |
| `SpinGeometryAlgebra` | Reuse for native spin/Pin geometry and Clifford lift where its carrier matches. |
| `CliffordSpinorModuleAlgebra` | Reuse for Clifford modules and zero-mode representation data. |
| `GraphHolonomyStarAlgebra` | Reuse for path groupoid, graph holonomy, invariant subspaces, and gluing diagnostics. |
| `ReductiveIncidenceInvariantAlgebra` | Reuse for SL(5)/U(5) incidence, nullcone, covariants, and A3 classification. |
| `TannakianReconstructionAlgebra` | Reuse for `End_T(L)`, reconstructed group, and H-ISO/Tannakian comparisons. |
| `RootSystemAlgebra` | Do not claim it supports E8 if the registered law rejects exceptional types; use S94 `Session94Strat` exact E8 data. |
| `TypedGraph` / scenario matrix | Add actual nodes, typed edges, preconditions and terminal rules. |

### Required registration change

Add the S96 session registrar in `CCDRFinitePathAlgebra` alongside the existing session registration, explicitly after S95 in the same initialization path, e.g. `CCDRFinitePathSession96Operations.register(this, math)`. Preserve initialization order and existing box/fold registrations. Do not register the same operation twice.

### Existing operation IDs to audit and reuse

Search and reuse (or extend) these existing operations rather than clone them:

- `compactification-selection-tensor`
- `op19-occupancy-isoperimetry`
- `fold-holonomy-action`
- `fold-orientation-rule`
- `native-gamma-f-lift`
- `clifford-arbitrary-dimension`

Also inspect all S95 session operation IDs and `CCDRBoxFoldGeometry`. If an existing ID has incorrect mathematics, preserve compatibility where needed but introduce a versioned corrected law and an explicit deprecation/erratum path; do not silently change semantics.

## 6.3 Required S96 operation families

Implement only where the mathematical task proves the carrier exists. Names below are suggested stable operation IDs; follow repository naming conventions and avoid collisions.

1. **Occupancy:** `fold-occupancy-spec`, `fold-occupancy-moment`, `fold-moment-parallel-axis`, `fold-occupancy-positivity`, `fold-frame-covariance`.
2. **Projection/direction:** `fold-ellipsoid-projection`, `fold-projection-spectrum`, `fold-rayleigh-minimum`, `fold-direction-line`, `fold-direction-stability`, `fold-mode-direction-map`.
3. **Transition:** `fold-coarea-law`, `fold-box-quotient`, `fold-update-law`, `fold-local-saturation`, `fold-regional-retrigger`, `fold-termination-bound`, `fold-confluence`.
4. **Q:** `q-generator-carrier`, `q-generator-self-adjoint`, `q-generator-gap`, `q-local-projector`, `q-overlap-cocycle`, `q-gluing`, `q-holonomy-compatibility`.
5. **A3/Kempf:** `a3-sl5-instability`, `a3-kempf-parabolic`, `a3-kempf-filtration`, `a3-cascade-flag-compare`, `a3-selector-audit`.
6. **Comparators:** `cc08-initial-triple`, `cc08-order-one-subalgebra`, `ccm07-alr-bimodule`, `ccm07-maximal-aT`, `finite-comparator-stage-check`.
7. **Chirality/E8:** `fold-pin-lift`, `fold-boundary-zero-mode`, `fold-chiral-kernel`, `e8-support-enumerate`, `e8-vinberg-carrier`.

These IDs are not permission to create placeholder methods. Every registered operation must have a mathematically valid domain, typed input/output, exact law, at least one positive test, and negative tests for its invalid cases.

## 6.4 Required code change sequence

1. Add/fix mathematical carrier and law in the existing Algebra class.
2. Add typed builder/result records in the established concrete builder layer.
3. Register operation through `CCDRFinitePathSession96Operations` and `CCDRFinitePathAlgebra`.
4. Add MathTool operation discovery and `performAlgebraTransfer` execution tests.
5. Connect operation to `TypedGraph` and scenario matrix.
6. Add unit tests for exact laws and negative cases.
7. Add integration test invoking the operation through the public typed-flow path.
8. Add independent Python verification that does not import or execute session Java code.
9. Update coverage shards/index and verifier assertions.
10. Run Maven tests from the proper module/build root. Do not use manual `javac` as a substitute.

## 6.5 Concrete typed result requirements

Use named immutable result types (or the repository's equivalent records) such as:

- `OccupancyTensorResult`: source definition ID, dimensions, symmetry, PSD status, frame law, exact tensor/certificate, provenance;
- `FoldDirectionResult`: line/eigenspace, multiplicity, spectral gap, stability certificate, orientation status, dynamics-link status;
- `FoldUpdateResult`: local state transition, dimension delta, saturation result, coarea convention, termination condition;
- `QGeneratorResult`: operator/carrier, domain, self-adjointness certificate, equivariance, gap certificate, local/global status;
- `QGluingResult`: cover/overlaps, transition maps, cocycle values, obstruction, global carrier status;
- `KempfFiltrationResult`: point ID, full-group unstable status, optimal parabolic, adapted 1-PS class, weights, associated graded, proof status;
- `ComparatorResult`: branch enum (`CC08_WHY_SM` or `CCM07_ALR`), stage, input assumptions, finite algebra, representation data, external-comparator provenance;
- `FoldChiralityResult`: actual dimension, Pin/spin lift, fixed-point conditions, 4D zero-mode kernel/cokernel, orientation provenance;
- `E8SupportResult`: support, orbit, coweight/grading, nilpotent carrier, criteria and resource-budget record.

These are illustrative names; match existing Java conventions. All required fields must be strongly typed and validated.

## 6.6 Prohibited implementation shortcuts

- No second engine, wrapper-only implementation, shadow registry, or docs-only pseudo-code.
- No direct production calls that bypass `MathTool` and the typed graph.
- No hard-coded target values such as a desired family count, eigenspace dimension, number of gauge factors, or selected star.
- No fixture-key-to-verdict mapping.
- No `double`-only equality for exact algebraic identities.
- No global Q plane inserted as a convenient test value.
- No assumed PSD, spectral gap, unique eigenline, recursive cascade equality, Kempf stability, H-ISO, reflection, or chirality.
- No modifications to user-approved premise status or AD adoption without explicit authorization.

## 6.7 Acceptance tests for the architecture

At least one end-to-end test per operation family must:

1. instantiate the existing production Algebra/MathTool wiring;
2. discover the registered S96 operation;
3. invoke it through `math.flow(...).performAlgebraTransfer(...)` or the repository's exact established equivalent;
4. pass through the public typed graph;
5. obtain the typed result and provenance;
6. verify the result matches an independent exact/reference computation;
7. verify invalid inputs fail with the expected typed error/status.

A unit test that calls the builder directly is not sufficient. The verifier must fail if the S96 registrar is omitted from `CCDRFinitePathAlgebra` or if an operation is not reachable from MathTool/typed flow.

---

# 7. VERIFICATION, GOVERNANCE, AND RELEASE

## 7.1 Required verification

1. Maven focused tests for every touched algebra, builder, operation registrar, typed graph, and comparator. Run from the repository's Maven root/module with Maven; no manual `javac` substitution.
2. Full relevant regression for S94/S95 operation families and all frozen fixtures.
3. Independent Python verifier with no imports from session Java source and no reading of Java-generated expected verdicts. It should independently implement key matrix, geometry, coarea, Kempf-count, and E8 enumeration checks where feasible.
4. Verifier target: at least 110 independent assertions/checks, including Rule 136–146 scans and source/architecture checks. State exact count.
5. Mutation suite: at least 60 mutants, including at minimum:
   - assume occupancy PSD without proof;
   - remove the `c_W` unit factor;
   - replace central moment with naive additivity;
   - use the incorrect ellipsoid shape matrix;
   - force equal perimeter from equal area/Rayleigh invariants;
   - omit `γ_k l_a` from the coarea quotient;
   - claim `||E||/Δ` without hypotheses;
   - propagate matrix-space codimension to state space without transversality;
   - equate initial and recursive cascade flags;
   - skip the 64th standard-torus unstable candidate;
   - use torus tests as full SL(5) proof;
   - claim unique 1-PS instead of optimal parabolic;
   - transplant CC08 conditions to CCM07 initial stage;
   - treat N=3 as derived;
   - use 5D volume element as 5D chirality;
   - insert a boundary parity by hand;
   - claim local Q implies global Q;
   - call E8 support enumeration a Vinberg carrier classification;
   - bypass S96 registry / MathTool / typed graph.
6. Record `CI_NOT_RUN` unless CI actually ran. Do not infer CI success from local Maven tests.
7. Release fixpoint: committed tree must equal freshly regenerated tree (`committed = fresh`).

## 7.2 Public-tree and archive rules

- No file over 20 MiB unless explicitly justified and separately approved.
- Archive parts plus union manifest must equal FINAL tree.
- Bundle must contain refs session80–86 and 88–96; Session87 remains void per AD-86.
- Public delta must be generated against the actual live public head; dry-run resulting tree must equal FINAL.
- CONTENT and WEB_UPLOAD profiles must check `docs/prompts/`, `docs/audit/inputs/`, all `mathematics-coverage` shards, `.gitattributes`, `.gitignore`, and absence of `pax_global_header` / tracked coverage monolith.
- `git push` is the primary publication channel. If web UI upload is required, provide per-path WEB_UPLOAD_FIXUP instructions including directory creation.
- Record full SHA-256 hashes for prompt, reports, audit inputs, coverage shards, verifier, archive, bundle, and release manifest.

## 7.3 Required deliverables

- `docs/prompts/SESSION96_PROMPT_T7381-T7550.md`
- `docs/audit/inputs/Session95_audit.md` (only if exact source is recovered; otherwise a blocker note, not a fabricated audit)
- `SESSION96_REPORT_T7381_PLUS.md`
- `SESSION96_HANDOFF.md`
- `RELEASE_S96.json`
- `session96.bundle`
- `PUBLIC_DELTA_S96.zip` or equivalent patch/delta
- `WEB_UPLOAD_FIXUP_S96.md`
- S96 verifier, independent Python checker, mutation report, focused test report
- updated mathematics-coverage shards and index
- complete task ledger, dependency diagram, STRICT/SPLIT_ALL gates, and provenance matrix

---

# 8. TERMINAL ACCEPTANCE CRITERIA

1. Exactly 170 tasks T7381–T7550, contiguous, one verdict each, every ★ terminal, zero unclassified tasks.
2. S95 bundle and exact source inputs are verified; missing audit material is reported and not fabricated.
3. S96 PREREG commit precedes all production FLOW commits.
4. Occupancy tensor definition, units, normalization, origin, sign, and PSD status are explicit. No unsupported positivity.
5. Ellipsoid projection uses the correct compression; the mandatory equal-area/unequal-perimeter counterexample is executed; scalar `Φ` is proved or refuted.
6. Box quotient obeys the chosen coarea convention and includes `γ_k l_a` where required; alternative convention separately derived.
7. Rayleigh–Ritz only yields an eigenspace under a justified source rule; degenerate minima are not tie-broken.
8. Perturbation stability and genericity use correct gap/transversality assumptions.
9. Initial spectral and recursive cascade flags are distinct unless equality is proved.
10. Q-generator is native only with a real carrier, self-adjointness, equivariance, gap, and global gluing/cocycle proof. Local Q is not global Q.
11. Full SL(5) Kempf analysis accounts for the 63/64 discrepancy and covers every relevant unstable point among 84 stars. A unique optimal parabolic is not misreported as a unique 1-PS.
12. CC08 and CCM07 comparator stages remain distinct; generation count is labelled as input where applicable.
13. Fold orientation, Pin/spin lift, 5D Clifford volume, 4D chirality, both boundary conditions, and actual zero-mode representations are separated.
14. E8 support counts are independently reproduced by two algorithms or reported as unverified; support enumeration is not conflated with Vinberg carrier classification; resource budget is recorded.
15. All new code follows the mandatory four-layer architecture and is tested through registered MathTool/typed flow.
16. Focused Maven tests, independent Python verifier, mutation suite, S94/S95 regressions, coverage checks, and public-tree profiles have exact recorded outcomes.
17. `CI_NOT_RUN` is reported unless CI ran; release fixpoint is proven.
18. STRICT remains governing; SPLIT_ALL remains separate; no new premise/adoption; AD-97 remains NOT YET.
19. Final terminal is computed from task verdicts, not selected in advance. The expected conservative baseline remains `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` unless every missing theorem is genuinely closed.
20. FINAL commit, release JSON, archive, bundle, delta, handoff, and T7551 pointer are hash-consistent.

Any breach fails acceptance. A valid no-go, underdetermination, resource-bounded E8 frontier, absent mode-direction map, absent Q, or unchanged conditional SM terminal is acceptable. Fabricated premises, planes, coefficients, gaps, ranks, counts, or chirality are not.

---

# 9. FINAL RESPONSE FORMAT

1. **Preflight and S95:** actual head, bundle/source verification, missing inputs, reproduced checks, public-tree repairs.
2. **AD/rulebook:** AD-161–172 ledger and Rules 136–146 compliance.
3. **Occupancy:** exact source definition, moments, units, positivity, covariance, provenance.
4. **Ellipsoid/direction:** projection theorem, counterexample, Rayleigh identity, degeneracy, mode→direction verdict, stability, genericity.
5. **Transition:** coarea convention, both box formulas, update law, local saturation, re-trigger, termination, confluence.
6. **Q carrier:** generator, self-adjointness, gap, local projectors, gluing/cocycle, Tannakian/H-ISO comparison, terminal.
7. **A3/Kempf:** 84-star census, 63/64 discrepancy, full SL(5) instability, parabolics/filtrations, selector status.
8. **Comparators:** CC08 and CCM07 separately, correct stages, finite data, inputs versus outputs, family count provenance.
9. **Chirality:** fold orientation, Pin/spin, 5D/4D distinction, fixed-point conditions, zero-mode representations, terminal.
10. **E8:** two algorithms, counts/orbits, resource budget, nilpotent carrier, Vinberg criteria, frontier.
11. **Integration/SST:** arrow-by-arrow certificates, STRICT governing, SPLIT_ALL separate, common-origin status, gate and diagram.
12. **Code architecture:** changed classes, registered operations, MathTool route, typed graph edges, integration tests and coverage.
13. **Verification/release:** Maven, independent Python, mutants, CI status, fixpoint, archive, delta, profiles, full SHAs.
14. **All 170 task verdicts:** table or machine-readable ledger with status, provenance, dependency, and evidence pointer.
15. **Remaining author questions:** AD-173 onward only, each with a recommended default; do not reopen answered ADs.
16. **Next pointer:** T7551.

## 9.1 Handoff first-line rule

The handoff must state the exact verified release state. It may say `session96.bundle VERIFIED` only after bundle verification. It must name the actual live public head, final commit, and every missing/upload-fixup path. Never copy a previous session's SHA or claim that the GitHub web UI/push succeeded without observing the result.

**END OF SESSION 96 PROMPT — T7381–T7550 (EXACTLY 170 TASKS).**
