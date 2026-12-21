# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 100 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION

## DIRECTIONAL OCCUPANCY TENSOR AND SELECTION SUBSPACE (WHICH DIRECTION, HOW MANY AT ONCE); CAPACITY-DROP / BURST THEOREM (WHEN THE NEXT FOLD FIRES); NATIVE PARTIAL RESET FROM §3.7.1b; NEW MANDATORY `CompactificationCascadeAlgebra`; CEEA OPERATION GROUPS (SPATIAL FIBRATION, DIRECTIONAL SATURATION, FIRST-HIT, RESET, CONSTRAINT PRESERVATION); P7: `EquivariantLocalCarrierDescentAlgebra` (Q GLUING, PATH INDEPENDENCE, GLOBAL DESCENT), A3 SELECTOR THEOREM, FERMIONIC / LORENTZ REALISATION; E8 KAC-GRADING CHIRALITY SCAN; KK ACTION CRITERION (AD-217)

**SST-100 objective.** Resolve, from quoted CCDR source structure and nothing else, the three questions the S99 run left as `ABSENT`:

1. **Which direction folds** — E3. The source defines a symmetric tensor: the normalised content-extent second-moment tensor `M_ab` (Q99-3.7.2w) inside the occupancy functional `U_a` (Q99-3.7.2a), with the rule `n_k = e_{a*}`, `a* = argmin_a U_a` (Q99-3.7.2s). S99 typed this `DIRECTIONAL_SATURATION_DATA_ABSENT`. S100 builds the **occupancy tensor** `U_ab` and its **selection subspace** `E_min`.
2. **How many directions at once** — the event rank. Separate four quantities:
   - `q_sel = dim E_min`, the selection multiplicity;
   - `q_event^native`, the spatial fibre rank of a derived reset;
   - `q_source = 1`, the hard core;
   - `q_burst`, the number of rank-one events in one zero-duration burst.

   Compute them, prove what follows generically, and type the exceptions.
3. **When the next fold fires** — E6 and Bottleneck 5. The post-fold trigger value follows from a **capacity-drop lemma** for regions that are products along the folded direction. That lemma turns the three timing branches into one sign condition, `f_i ⋚ φ_i`.
4. **P7 structural work (in parallel).** AD-212–214 block claims about the compactification mechanism; they do not stop the local P7 algebraic construction. S100 attacks its four bottlenecks:
   - **Q gluing** (AD-215): 16 complexes, 17 components, 13 shared fibres, 277 overlap candidates, 1 certified. Attacked by the new `EquivariantLocalCarrierDescentAlgebra`.
   - **A3 selector theorem.** Invariant distinction ≠ native selection; the theorem requires equivariance, existence, uniqueness and compatibility.
   - **Fermionic / Lorentz realisation.** Five separately certified components: gauge representation, fermionic state carrier, Lorentz compatibility, chirality, Dirac/real structure.
   - **Family number and chirality.** Bounded E8 Kac scan (AD-216); never infer three generations from three attractive sectors.

Every arrow is a typed construction with exact hypotheses, a falsifier, provenance and a terminal verdict.

| Item | Value |
|---|---|
| Session | 100 |
| Allocation | **T8061–T8230, exactly 170 tasks** |
| Date | 21 December 2026 |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit` |
| Task pointer | T8061 |
| Mode | Structural / algebraic; implementation-first; theorem- and terminal-status-driven; numerology firewall |
| Main focus | Occupancy tensor, selection subspace, event rank, capacity drop and burst; `CompactificationCascadeAlgebra`; CEEA operation groups; P7 local-carrier descent and Q gluing; A3 selector theorem; fermionic/Lorentz realisation; E8 Kac gradings; KK action criterion |
| Governing policy | STRICT (AD-94); SPLIT_ALL recomputed separately; AD-85 pending |
| Hard core | Local, asynchronous reduction. §3.7.1: "The k → k−1 reduction removes one spatial direction" ⇒ `q_source = 1` (**HARD_CORE source assertion; never a derived result, C35**); local saturation `χ_D → 1`. The **author asks that the hard core be tested**: S100 must state exactly when `q_sel = 1` is forced, generic, or violated, and whether the hard core is observable at all (§3.4). |
| Decisions | AD-1–211 as recorded (AD-195–199, AD-207–211 DEFAULT_PENDING_AUTHOR unless answered); **AD-212–217 ANSWERED_BY_AUTHOR (21 Dec 2026, §2.1)**; **AD-218 ANSWERED_BY_AUTHOR (algebra architecture incl. P7 descent algebra, §2.1)**; AD-219–223 new fail-closed defaults (§2.2) |
| Adoption | No new premise adopted; **AD-97 = NOT YET** |
| Rules | Rules 1–181 carried (locks C1–C39); Rules 182–196 added (§3.12); locks C40–C52 added (§3.13) |
| Next pointer | T8231 |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

The structural chain under test is:

`native constrained state C_D → evolution Φ_t → scalar trigger χ_D → trigger surface Σ_D → occupancy tensor U_ab (source) → selection subspace E_min (q_sel) → reset R (metric part from §3.7.1b; content part) → q_event^native → post-fold carrier C_{D−1} → capacity ratio / post-fold χ⁺ → burst or delay (q_burst, N_events, q_eff) → Q-fibres and descent → A3 selector → finite spectral data → E8 graded pieces → native action, index, chirality, anomalies`.

The P7 chain is tested independently of compactification dynamics:

`P7 local atlas → equivariant transport / path independence → global descent (Q gluing) → A3 selector theorem → gauge representation → fermionic carrier → Lorentz compatibility → chirality → Dirac / real structure`.

This is a test programme. A missing arrow stays `ABSENT`, `NOT_DERIVED`, `UNDERDETERMINED` or `NO_GO_SCOPED`. Never replace a missing arrow with any of the following:

- a supplied metric, plane, eigenvector, kernel, content distribution or trigger surface;
- an invented update, relaxation, redistribution or selection law;
- a numeric ν, f, c_W, c_g, length, tolerance or threshold;
- fixture integration input;
- an inserted orbifold, action, spin lift or boundary condition;
- a preconstructed star;
- a hard-coded SM subgroup, hypercharge, family count or target rank.

**Primary theorem targets (ASAP).**

| ID | Statement (prove exactly under stated hypotheses) | Provenance target | Entering S100 |
|---|---|---|---|
| **OT1 occupancy tensor** | `U_ab := ∫_{V_k} ρ_eff(x) M̂_ab(x) d^k x` with `ρ_eff = ρ_matter + (c_W/G_k)W_k` and `M̂ = M / tr M`. Then (i) `U_a = e_aᵀ U e_a` in every orthonormal frame (Q99-3.7.2a/w); (ii) `tr U = S_total`, so `χ_k = tr U / (A_{k−1}/4G_k)`: **the scalar trigger is the trace of the directional object**; (iii) symmetric; PSD when `ρ_eff ≥ 0`. | SOURCE_DERIVED[Q99-1.1a,b; Q99-3.7.2a,w] | S99: `DIRECTIONAL_SATURATION_DATA_ABSENT` (E30) |
| **OT2 covariant selection** | `min_a U_a ≥ λ_min(U)` in every orthonormal frame, with equality iff `e_a ∈ E_min := ker(U − λ_min)`. With the source's "frame adapted to the local cascade geometry" (Q99-3.7.1a), the least-occupancy rule selects `E_min`. **`q_sel := dim E_min`.** The result is independent of the averaging kernel defining `⟨·⟩_content`. | SOURCE_DERIVED (kernel-independent) | new |
| **OT3 genericity of `q_sel = 1`** | In `Sym(n)` the set `{mult λ_min ≥ q}` has codimension `q(q+1)/2 − 1`; in the diagonal (Bianchi-I-aligned) sector it has codimension `q − 1`. Hence `q_sel = 1` off a proper algebraic subset. `q_sel = m` is forced on flow-invariant isotropy strata (content isotropic in an m-plane). | DERIVED (genericity) + typed exceptions; **supports, never derives, `q_source = 1` (C31, C35)** | S99 G1 on ties only |
| **OT4 uniform content ⇒ shortest extent** | For uniform content on a box, `M̂ = diag(L_a²)/ΣL_b²`, so `argmin U_a = argmin L_a`. **S99's `SHORTEST_AT_TRIGGER` rule is derived from §3.7.2** in this case, with no OP19 (`c_g`) needed. | SOURCE_DERIVED[uniform content] | S99: declared selection rule |
| **SF1 bridging counterexample** | The source claim "argmin U_a = argmin I_{k−1}(fold a)" (§3.7.2 bridging proposition) **fails** for uniform boxes, where U-order = L-order exactly. Exact witness `L = (1, 1, 1, 3)` (k = 5): folding the longest axis gives the lower residual isoperimetric ratio, under both exponent readings. Least occupancy and lowest area-to-volume are **different rules** (AD-219). | DERIVED (exact counterexample) | new; source-level finding |
| **CD1 capacity drop** | For a region that is a product `V = V′ × I_ℓ` along the folded direction, under the KK relation `G_{k−1} = G_k/ℓ`: `A(∂V) = ℓA(∂V′) + 2Vol(V′)`, and the post-fold trigger is `χ⁺ = (1 − f)·χ⁻·(1 + 2Vol(V′)/(ℓA(∂V′)))`. Define `φ := A_⊥/A = 2Vol(V′)/A(∂V)`. For boxes, `φ_a = 2V/(L_a A)` is maximal on the shortest axis, which formalises the source's "consistency with the holographic trigger" remark. | SOURCE_CONDITIONAL[KK: Q99-3.7.1c; product region] | S99: `RETRIGGER_IMMEDIATE[61/31]` typed FIXTURE (E31) |
| **CD2 timing trichotomy** | At `χ⁻ = 1`: immediate retrigger ⇔ `f < φ`; exact coincidence ⇔ `f = φ`; delayed (relaxation matters) ⇔ `f > φ`. The three S98/S99 timing branches reduce to `sign(φ_i − f_i)`, independent of the content law. | SOURCE_CONDITIONAL[KK, product region] | `TIMING_ORDER_UNDERDETERMINED` |
| **CD3 burst theorem** | If `f_i < φ_i` at every stage, and content is transported by compression (no redistribution; homogeneous `M̂`), then all `D − 4` events occur in one zero-duration burst. The set of folded directions is the span of the `D − 4` lowest eigenvectors of `U` at the first trigger (Cauchy compression); the retained 3-space is the top-3 eigenspace. With S99's direct-`T^q` = sequential identity, **the burst's carrier equals a single direct `T^{D−4}` reduction** (`HARD_CORE_INDISTINGUISHABLE` at carrier level). | CONDITIONAL[f_i < φ_i, H-hom, KK] | new |
| **CD4 burst endpoint tension** | Under CD3 the burst does not stop at d = 4 unless `f_{5→4} ≥ φ` or the 4 → 3 trigger differs. The source identifies 4 → 3 with BH formation (Q99-1403). Classify as `BURST_ENDPOINT_TENSION` or derive the stop. | DERIVED tension / falsifier | new |
| **NR1 native metric reset** | Q99-3.7.1b, `h_ab = g_ab − n_a n_b/|n|²`, is a native reset on the **metric component** of the state. Its spatial fibre rank is the number of projected co-vectors. The content component is still absent. With a single `n_k` this returns `q_source`. It is not a derivation (C35). With `dim E_min = m > 1`, `n_k` is not unique: two covariant completions exist (AD-220). | SOURCE_QUOTED partial reset | S99: `NATIVE_RESET_ABSENT` |
| **KA1 KK action criterion** | Evaluate Q99-3.7.1c ("the isometry spent by the fold is the one along n_k"; tower `m_n ~ n/r(n_k)`) against the AD-217 criterion. | criterion evaluation; adoption NOT YET | S99: `NATIVE_ACTION_ABSENT` without evaluating the quote (E32) |
| **E8-K Kac scan** | All inner Kac-coordinate gradings of E8 of order `m ≤ 16` (3285 coordinate vectors including non-primitive ones; **below the 4000 cap**). For each: `G_0`, `g_1` as a `G_0`-module, self-conjugacy, cubic anomaly traces on `SU(n)` factors, multiplicity structure of irreducible constituents. Report; never insert family counts. | DERIVED scan; comparator unless induced by native carriers | S99: 2A4 Z5 only |
| **QD1 descent determines local data** | Where a component has no unique invariant 2-plane, the local datum is the **variety** `Inv_2(component)`. The global Q is the fibre product over overlaps. If that is a single point, the gluing **determines** the missing local data natively. | DERIVED or exact obstruction | S99: 276 `LOCAL_DATA_ABSENT` |
| **P7-D global descent** | On the typed `LocalCarrierAtlas`: (i) Q at non-root vertices determined uniquely by native root/edge/transporter data, or not; (ii) overlap compatibility and cocycle; (iii) path independence over **all** P7 graph paths; (iv) existence and uniqueness of global descent, or an explicit obstruction witness; (v) absent data stay absent. | DERIVED / obstruction / UNDERDETERMINED | S99: `GLUING_ABSENT` |
| **P7-A A3 selector theorem** | A selector map built only from native fold (`E_min`), edge and local-geometry data that is equivariant, exists, is unique and is compatible with the P7 source structures selects the star and its local A1 edge. Otherwise A3 stays `TARGET_SHAPED`. | DERIVED or typed failure of (i)–(iv) | S99: `A3_NOT_SELECTED`; invariants distinguish only |
| **P7-F fermionic realisation** | Separate certificates for (1) gauge representation, (2) fermionic state carrier (Z2-grading, Clifford/CAR module), (3) Lorentz compatibility (Spin(1,3) commuting with gauge action; STRICT Lorentz restriction re-examined), (4) chirality of the actual fermionic representation, (5) `J`/`γ`/`D` consistency. A bosonic carrier with matching dimensions is not a fermionic realisation. | per component | S99: gauge table + 16 Weyl charges only |

**Exit criterion.**
- The compactification-amount table (§3.3) separately reports, per D = 5..11 and per branch: `q_source`, `q_sel`, `q_sat`, `q_event^native`, `q_event^cmp`, `q_burst`, `N_events` and `q_eff`, each with provenance.
- OT1–OT4, SF1, CD1–CD4, NR1, KA1, E8-K, QD1, P7-D, P7-A and P7-F each carry a terminal verdict.
- No GR comparator closes a native arrow.

## 0.2 Hard-core invariants

1. **The hard core stays fixed.** `q_source = 1` per elementary native event (HARD_CORE). S100 *tests* it: it computes `q_sel` and `q_event^native` independently and reports agreement, generic agreement, forced violation (`HARD_CORE_TENSION[...]`) or unobservability (`HARD_CORE_INDISTINGUISHABLE[...]`). Nothing replaces the hard core without author adoption.
2. **The rank quantities stay distinct.** Never identify one with another without a map certificate:
   - `q_sel` (selection multiplicity);
   - `q_sat` (directional saturation multiplicity; AD-213 NOT YET — stays `DIRECTIONAL_SATURATION_DATA_ABSENT`);
   - `q_event^native`;
   - `q_burst`;
   - `q_shrink`, `q_mode`, `N_events`, `q_eff`.
3. **A burst is not a rank-q event (C38).** A zero-duration sequence of rank-one events in the same region is a burst of `N` events, not one rank-`N` event. Carrier-level equivalence with a direct `T^q` reduction is reported as indistinguishability, not as an event rank.
4. **Selection ≠ saturation.** `U_ab` is occupancy (selection) data from §3.7.2. It is not the directional saturation functional `χ_a` that AD-213 declined to declare. Do not relabel it.
5. Local saturation `χ_D → 1` is retained. Selection ≠ dynamics (Rule 149); degenerate eigenspace ≠ simultaneous fold (Rule 152); genericity ≠ derivation (Rule 175).
6. **No target-shaped constants in production code:**
   - no `q = 1`, `D − 4` or burst length;
   - no numeric `ν`, `f`, `c_W`, `c_g`, `γ`, `τ`, length, kernel width or tolerance;
   - no family count, SM subgroup, hypercharge, representation dimension or selected star.
7. No new physical premise. AD-97 = NOT YET.
8. STRICT governs; SPLIT_ALL separate.
9. Every ★ task gets a terminal verdict.
10. **Provenance classes:**
    - `NATIVE`, `DERIVED`;
    - `SOURCE_DERIVED[quotes]` (new: a mathematical consequence of quoted source formulas with no added input);
    - `SOURCE_QUOTED` (the formula itself), `SOURCE_CONDITIONAL[quote; extra premise]`;
    - `EXTERNAL_THEOREM[citation; hypotheses checked]`;
    - `DECLARED`, `TRIVIAL_WITNESS`, `BY_CONSTRUCTION`, `HARD_CORE`, `FIXTURE`, `PREMISE_SUPPLIED`, `CONDITIONAL`, `NUMERIC_WITNESS`, `EXTERNAL_COMPARATOR`.

    `SOURCE_DERIVED` requires the quote IDs and a proof that no unquoted input enters.
11. Never call any of the following by the name on the right:

    | This | is not |
    |---|---|
    | a numerical observation | a proof |
    | a fixture | a native input |
    | a census | a selection |
    | an invariant | a selector |
    | an index | a family count |
    | a multiplicity in a graded piece | a generation number |
    | a GR comparator | a CCDR law |
    | a burst | a rank-q event |
    | a genericity theorem | a derivation of `q_source` |
12. **Terminal statuses.** A task is terminal only when its evidence and limitations are recorded. Non-success terminals are permitted:
    - `NOT_RUN_RESOURCE_LIMIT`, `NOT_IMPLEMENTED_RESOURCE_LIMIT`;
    - `SOURCE_INPUT_MISSING`, `UNDERDETERMINED`;
    - `NO_GO_SCOPED`, `NOT_DERIVED`.
13. **Vertical slices on CCDR input.** A class skeleton, empty operation, placeholder predicate, or `law(...)` text without an executable check is not implementation. Every new algebra and op group needs a vertical slice through the production pipeline **on native, source-derived or source-conditional CCDR input**.

## 0.3 S99 baseline to be reproduced, not silently rewritten

**S99 terminals.**
- STRICT 0/10, SPLIT_ALL 1/10, FIXTURE 0/10.
- `COMMON_ORIGIN_NOT_DERIVED[fold→Q false, Q→A3 false, E8 chain false]`; SM terminal unchanged.
- Ledger: PROVEN 105, CONDITIONAL 30, NOT_DERIVED 30, PATH_DEPENDENT_OR_NO_GO 3, UNDERDETERMINED 2.

**Carried results.** Reproduce these; do not re-derive by assertion.

- **Algebra.** `ConstrainedEvolutionEventAlgebra` (carrier `ConstrainedEvolutionSystem`, ideal-membership predicate, 17 ops, 6 laws). Instances I1 (Kasner-scalar `K_{5,0}`, GR_BULK) and I3 (CCDR, `ABSENT` statuses).
- **Event theorem `FOLD_EVENT_THEOREM`:**

  | Part | S99 verdict |
  |---|---|
  | E1 | SOURCE_CONDITIONAL+FIXTURE — but see E29 |
  | E2 | SOURCE_CONDITIONAL+FIXTURE |
  | E3 | NOT_DERIVED |
  | E4 | `q_source = 1` HARD_CORE; `q_event^native` NOT_COMPUTABLE; `q_event^cmp = 1` BY_CONSTRUCTION |
  | E5 | SOURCE_CONDITIONAL[GR_BULK, KK] |
  | E6 | RELAXATION_LAW_ABSENT |
- **Homogeneous no-go and metric.**
  - H1: `NO_GO_SCOPED[homogeneous]`. `A(p) = −I − p𝟙ᵀ` has eigenvalue −1 on `𝟙^⊥` and −2 on `p`.
  - DeWitt `I − 𝟙𝟙ᵀ`, inertia `(n−1, 1, 0)`, Euclidean on volume-preserving variations: SOURCE_CONDITIONAL[GR_BULK].
- **Symmetry and genericity.**
  - `NO_MAP_THEOREM`: KK circle on axis 1 vs axis 2 are both consistent with the source.
  - G1/G2 CONDITIONAL.
- **GR comparators** (EXTERNAL_COMPARATOR only):
  - BKL bounce;
  - billiard witness D = 11, min wall 506/14545 (firewall);
  - KK landing;
  - Bianchi II `NOT_INTEGRABLE_EXACTLY`.
- **Cascade.**
  - `RETRIGGER_IMMEDIATE[χ⁺ = 61/31]` on I1.
  - Conditional `N_events = q_eff = D − 4` under SHORTEST_AT_TRIGGER, RETRIGGER_BEFORE_RELAX.
  - Direct `T^q` = sequential after field redefinition (diagonal truncation, Z2^q fixed set).
- **Q.**
  - Transport consistent (holonomy 6/6).
  - 1 certified identity overlap; 276 `LOCAL_DATA_ABSENT`.
  - 15/17 components lack a unique invariant 2-plane.
  - Global descent obstructed (16 overlap components).
- **A3 / spectral.** `A3_NOT_SELECTED`; `A3_FINITE_MAP_NOT_DERIVED`; `NATIVE_DEFORMATION_NOT_DEFINED`.
- **E8.**
  - 77 W(E8)-classes (72 types, 5 same-type non-conjugate pairs) from 921 generated.
  - 87/87 carriers covered; Vinberg scope empty (nilpotent carriers).
  - `CHIRAL_CANDIDATE` on the 2A4 Z5-grading.
  - `EMBEDDING_NOT_DERIVED` (22/87 reach A2+A1).
- **Chiral.**
  - `NATIVE_ACTION_ABSENT`; spin lifts both.
  - K1a `U(1)^q`; K1b flat index 0 (even dimension), odd dimension not defined.
  - Anomalies only on the derived graded piece.

## 0.4 Audit findings binding on S100 (from `Session99_audit.md`)

**Reproduction facts.**
- **Bundle.** `session99.bundle` (sha256 `119da6fb…5255121`) verifies; refs include `session99` `e588deb5` and `session97-wip`.
- **S99-FINAL.** `e588deb5`, tree `974124fa…`, groupimp tree `0ac95497…`.
- **Public head.** Live head `fa02f96d` ("upd", 21 Dec 14:16 +0200) has the identical groupimp tree.
- **Audit reruns.**
  - `check_independent99.py`: 117/117.
  - Maven `Session99CriticalDerivationTest` (offline, public tree): 23/23 pass.
  - `verify_session99.py` on the **public** tree: 214/218. The four failures are `GIT.prereg_before_flow` and `GIT.merge_before_prereg` (history flattened to "upd"), `FILES.no_20MiB` (tracked `mathematics-coverage.json`, 24.7 MiB) and `DOC.SST99_GATES.md` (missing).

| ID | Finding | Repair |
|---|---|---|
| E29 | **E1 vacuous on I1.** The base point is placed on Σ (`χ(base) = 1` by construction), and the flow finds no crossing forward or backward (`ConstrainedEvolutionTheory` l.199). "Trajectory reaches Σ" therefore holds only by initial placement. | Relabel E1 on I1 `BY_CONSTRUCTION[initial datum on Σ]`. Add an instance whose admissible initial datum lies off Σ and reaches it by the flow, or type `TRIGGER_NOT_REACHED`. |
| E30 | **Directional object misclassified ABSENT.** Q99-3.7.2a/w define a symmetric tensor `M_ab` and the functional `U_a`. S99 treated the kernel/normalisation underdetermination as blocking, but `E_min`, `q_sel` and their genericity are kernel-independent (OT1–OT3). | Block B. This is **not** a declaration of `χ_a` (AD-213 respected). |
| E31 | **Retrigger mis-provenanced.** `RETRIGGER_IMMEDIATE[61/31]` is CD1 with `f = 0`, `L_1 = 1`: `χ⁺ = A/(A − A_⊥) = 122/62` for the box `(1, 2, 3, 5)`. It is not a property of the FIXTURE content law. | Block C (CD1, CD2). |
| E32 | **AD-217 criterion not evaluated.** The S99 quote pack contains Q99-3.7.1c (isometry along `n_k`; KK tower), yet `fold-kk-action` returned `NATIVE_ACTION_ABSENT` without testing the quote against the criterion. | T8186–T8187 (KA1). |
| E33 | **Extension scope narrower than AD-206.** Q ops sit only on `TannakianReconstruction` (`FiniteCategoryAlgebra` was skipped "for field initialisation order"). E8 ops sit only on `ExceptionalLieRepresentation`; chiral ops only on `EquivariantIndex`. `RootSystem`, `MatrixLieRepresentation`, `SpinGeometry`, `LocalBRSTCohomology` and `FiniteDiracModuli` were not extended. | Blocks E–G (audit T8199): complete, or a written negative proof per algebra. |
| E34 | **Evidence collapse persists.** Identical status strings serve as the only evidence for T7987/T7989–T7992 (`a3-native-fold-q-selector`), T7974–T7976 (`q-cocycle`), T7953/T7954, T7926/T7929 and T8007/T8014/T8015. | Rule 181 scan with per-task assertion IDs. |
| E35 | **Documentation defect.** `FOLD_EVENT_THEOREM_S99.md` H1 table duplicates the n = 3 row. | Regenerate. |
| E36 | **Public tree (eighth session).** Live head `fa02f96d` vs S99-FINAL: <ul><li>42 missing paths: the 41 listed in S98 plus `docs/audit/SST99_GATES.md`;</li><li>coverage shards **regressed**: `index.json` concept_count 5507→5423; sst99 ops absent from coverage;</li><li>tracked `mathematics-coverage.json` (24.7 MiB, over the 20 MiB limit) and `pax_global_header`;</li><li>stale `.gitignore`; 118 executable-bit losses;</li><li>`docs/CROSS_DOMAIN_OPERATION_CATALOG.md` and `docs/MATHEMATICS_COVERAGE.md` modified;</li><li>S99 chain not public (flattened).</li></ul> | T8064 merge; T8222 fixup. |
| SF1 | **Source finding.** The §3.7.2 bridging equivalence `argmin U_a = argmin I_{k−1}(fold a)` is false for uniform boxes. Exact witness `(1, 1, 1, 3)`. Random-box disagreement rates are below. | AD-219; T8091–T8093. |

SF1 random-box disagreement rates:

| Exponent reading | Disagreement rate |
|---|---|
| Scale-invariant exponent `(m−1)/m` | 35 % (k = 4) to 6 % (k = 11) |
| Literal exponent `(k−2)/(k−1)` | 1–3 % |

## 0.5 Correction locks carried (binding)

C1–C39 carry over unchanged from S97–S99. In particular:

| Lock | Rule |
|---|---|
| C2/C26 | tidal ≠ ADM |
| C20 | `r_i = A_pre/A_post` |
| C28 | enum ≠ implemented |
| C29 | no fixtures in production ops |
| C30/C37 | `q_event` is the spatial fibre dimension |
| C31 | genericity ≠ derivation |
| C35 | `q_source` is a source assertion |
| C36 | a scalar trigger is not directional saturation |
| C38 | exact simultaneity; a burst ≠ one event |
| C39 | two-time flows; torus field content |

## 0.6 Negative results are valid

Valid outcomes include:
- `BURST_ENDPOINT_TENSION`;
- `HARD_CORE_TENSION[forced isotropy]`;
- `HARD_CORE_INDISTINGUISHABLE[burst]`;
- `SELECTION_RULES_DISTINCT[SF1]`;
- `NATIVE_ACTION_CRITERION_NOT_MET`;
- `Q_DESCENT_OBSTRUCTED[fibre product empty]`;
- `E8_KAC_SCAN_NO_CHIRAL_NATIVE`;
- `GLUING_ABSENT[exact reason]`, `A3 TARGET_SHAPED[failing condition]`;
- `BOSONIC_DIMENSION_MATCH_ONLY`, `LORENTZ_BLOCKED[reason]`;
- `SEARCH_INCOMPLETE[cap]`;
- all S99 terminals reproduced.

None of these is a failure of the session.

## 0.7 Execution priority and resource discipline

**Priority order** if capacity binds:
1. A: preflight and hygiene merge.
2. **B: occupancy tensor / selection / event rank.**
3. **C: capacity drop / burst / cascade algebra.**
4. **E: P7 descent, Q gluing, A3 selector theorem.**
5. D: reset and first-hit.
6. G core: fermionic five-way record (T8188–T8193).
7. H core release.
8. F: E8 Kac.
9. G remainder: extensions.

**Breadth tasks** in F and G may terminate `NOT_IMPLEMENTED_RESOURCE_LIMIT`. Block B/C core tasks, the E-block descent core, the A3 theorem (T8157–T8161) and the fermionic five-way record may not.

**Capacity ledger.** Publish one at every block boundary (completed / conditional / exact no-go / source-blocked / resource-limited).

**Budgets.** E8 work stays within 4000 candidates (AD-204/216). The Kac scan uses at most 3285 coordinate vectors (order ≤ 16).

---

# 1. INPUT STATE, PREFLIGHT, AND PROVENANCE

## 1.1 Mandatory source order

Use these sources, in this order:
1. live repository;
2. `session99.bundle`;
3. `RELEASE_S99.json`;
4. `docs/audit/inputs/Session99_audit.md` (place it);
5. this prompt;
6. the CCDR source `CCDR_v7_10_EN.docx` (§1.1, §1.3, §3.6, §3.7.1–§3.7.3, line ~311, ~729, ~1403);
7. the companion Synthesis §9.3.

**Quote IDs.** Q100-* IDs carry the line hash of the source line. Q99-* quotes are re-verified, not copied.

**Mandatory quotes for S100:**
- Q99-1.1a,b (χ_k, S_total);
- Q99-3.7.1a,b,c (frame, induced metric, KK tower and isometry);
- Q99-3.7.2s,a,w,t,c (selection, U_a, ω_a / M_ab, consistency remark, ordering);
- the §3.7.2 **bridging proposition** including `I_{k−1}` and OP19 (new Q100-3.7.2b);
- §3.6 (round residual boundary);
- Q99-311, Q99-1403.

## 1.2 S99 terminal ledger carried into S100

Carry the S99 ledger verbatim with S99-FINAL `e588deb5`. Any S100 change to an S99 verdict is a new, separately evidenced record (`RECLASSIFIED_S100[...]`), never an edit in place.

## 1.3 Provenance and exactness

- **Exactness.** All rational algebra is exact over ℚ (or ℚ(i) where needed). Eigen-multiplicities are certified exactly by the characteristic or minimal polynomial and gcd with its derivative, never numerically.
- **Codimension statements.** Each is proved and also checked by exact dimension count on instances.
- **Firewall.** Numbers such as 3 (retained directions), 7 (`D − 4` at D = 11) or multiplicities in graded pieces are reported structurally. Never compare them to observed physics.

---

# 2. DECISION LEDGER — AD-212–223

## 2.1 Answered by the author (21 December 2026) — binding

| AD | Answer | Consequence in S100 |
|---|---|---|
| AD-212 | **YES — keep I3 ABSENT.** Do not invent a nonlinear update law for `V_k`. | Native E1/E2 and a native vector field on I3 stay `ABSENT`. CD1–CD3 need no vector field: the post-fold value is evaluated at `x⁺` itself. |
| AD-213 | **NOT YET** — directional saturation data are not declared source input. | `q_sat` stays `DIRECTIONAL_SATURATION_DATA_ABSENT`. OT1–OT4 use **occupancy** (§3.7.2 selection) data that are already quoted. This is selection, not saturation (§0.2.4). |
| AD-214 | **NOT YET** — no source-established state reset map. | `q_event^native` stays `NOT_COMPUTABLE` for the full state. NR1 types the metric-only reset from Q99-3.7.1b as `SOURCE_QUOTED_PARTIAL`, with the content component `ABSENT`. The comparator reset stays external. |
| AD-215 | **INVESTIGATE ONLY** — no Q assignment at non-root vertices and no manufactured transport rule. | **High priority for P7.** `EquivariantLocalCarrierDescentAlgebra` tests extension uniqueness, overlap compatibility, cocycle, path independence and global descent. QD1 computes invariant-plane **varieties** and their fibre product from native data only. |
| AD-216 | **YES, investigate only** — extend graded chirality to other Kac-coordinate gradings; 4000 cap; all negative-result rules kept. | E8-K scan, order ≤ 16 (3285 vectors). A parallel, bounded investigation, not a new P7 foundation. A cap hit is `SEARCH_INCOMPLETE`, not a negative result. |
| AD-217 | **SOURCE_CONDITIONAL** — do not admit the KK `U(1)` as native until an exact source passage establishes the circle isometry and its role. | KA1 evaluates Q99-3.7.1c against this criterion. Admission itself is AD-222. |
| AD-218 | **Algebra architecture (the author's adopted recommendation).** See the list below. | §6. |

AD-218 in full:

1. **`ConstrainedEvolutionEventAlgebra` remains the main concrete algebra.** It orchestrates operation groups, each backed by existing builders or a general-mathematics theory class:
   - SpatialFibration;
   - DirectionalSaturation, including the occupancy tensor and selection subspace;
   - FirstHit/Transversality;
   - Nonlinear ResetMap;
   - ConstraintPreservation.

   These are **not** separate top-level engines.
2. **`CompactificationCascadeAlgebra`** (high priority) is a **new concrete algebra**. It composes native events, capacity ratio, retrigger/relaxation timing, bursts and cumulative `q_eff`.
3. **`ConstrainedVariationalStabilityAlgebra`** is **conditional**. It is created only if the source search (T8131) finds a native action or kinetic structure that yields a Hessian/stability operator. Otherwise it is not created, and GR_BULK Hessians stay comparator-only inside CEEA.
4. Required pipeline: native source structures → CEEA (op groups) → CompactificationCascade operations → MathTool → TypedFlow → theorem or counterexample.
5. **`EquivariantLocalCarrierDescentAlgebra` (P7)** is a **new concrete algebra**: one specific capability, not a broad engine. It covers:
   - local carrier and Q-plane overlap comparisons;
   - equivariant transport under existing native transformations;
   - cocycle and path-independence checks;
   - existence and uniqueness of global descent;
   - obstruction witnesses;
   - edge-selector compatibility;
   - fermionic carrier descent;
   - provenance for every local datum and transport map.

   Pipeline: existing P7 local algebra → descent algebra → MathTool → typed P7 flow → global theorem, obstruction or underdetermination. It reuses existing algebra, builder and registration infrastructure: no parallel engine, no assigned Q values, no hidden transport assumptions.
6. **A3 selector.** Extend the existing selection operations to test the full A3 selector theorem (P7-A). No new selector framework.

**Effect of AD-212–217 on P7.**

| AD | Effect |
|---|---|
| AD-212–214 | Keep compactification dynamics, directional saturation and the reset map absent. This prevents a common-origin claim but does not invalidate the conditional local P7 construction. |
| AD-215 | Directly attacks the Q-gluing bottleneck. |
| AD-216 | Parallel E8 chirality candidates. |
| AD-217 | KK `U(1)` stays external; never used to complete P7. |

## 2.2 New fail-closed defaults (DEFAULT_PENDING_AUTHOR)

| AD | Question | Default |
|---|---|---|
| AD-219 | SF1 shows that least occupancy (§3.7.2a/w) and lowest residual area-to-volume (bridging proposition) are different rules. Which is primary? | **Least occupancy is primary** (it is the defining formula `n_k = e_{argmin U_a}`). The isoperimetric reading is a comparator. Report the disagreement set. |
| AD-220 | When `dim E_min = m > 1`, how is the single co-vector `n_k` of §3.7.1 completed covariantly? | **Report both readings; adopt neither:** (i) **SINGLE** — pick one `n ∈ E_min`, residual moduli `S^{m−1}` (`q_event = 1`, spontaneous choice); (ii) **PROJECTOR** — project out all of `E_min` (`q_event = m`, `HARD_CORE_TENSION`). |
| AD-221 | KK coupling relation `G_{k−1} = G_k/ℓ` in CD1. | SOURCE_CONDITIONAL[KK: Q99-3.7.1c]. A CD1 result never becomes NATIVE through this premise. |
| AD-222 | If KA1 finds that Q99-3.7.1c meets the AD-217 criterion, is the KK `U(1)` admitted as a native action? | **NOT YET.** Label `SOURCE_QUOTED_ACTION_CANDIDATE`; the K1 comparator no-go is unchanged. |
| AD-223 | How is CD4 (burst would not stop at d = 4) handled? | Record as `BURST_ENDPOINT_TENSION` with the exact stop condition (`f_{5→4} ≥ φ_{5→4}`). No premise added. |

## 2.3 Adoption and unresolved decisions

- AD-97 = NOT YET; AD-85 pending (SPLIT_ALL separate).
- AD-130 default YES.
- AD-166–172, AD-180–186, AD-195–199 and AD-207–211 are DEFAULT_PENDING_AUTHOR.
- Next AD: AD-224.

---

# 3. MATHEMATICAL TARGETS AND CORRECTIONS

## 3.1 Architecture of S100 algebra work (AD-218)

**CEEA operation groups.** Each op group is a set of `unary`/`binary` operations on `ConstrainedEvolutionEventAlgebra`. Each is backed by a general-mathematics theory class in `mathematics/analysis` or `mathematics/topology` that has no CCDR constants.

| Op group | New / extended ops | Backing class |
|---|---|---|
| SpatialFibration | `spatial-fibration` (S99), `product-region-decomposition` (`V = V′ × I_ℓ`, certificate), `fibre-volume-area` | `SpatialFibrationTheory` (new) |
| DirectionalSaturation | `directional-saturation-data` (S99; `χ_a` stays ABSENT), **`occupancy-tensor`** (`U_ab` from a typed content model + kernel, or symbolic), **`selection-subspace`** (`E_min`, `q_sel`, exact multiplicity certificate), **`selection-codimension`** (stratum codimension, isotropy group, flow invariance), **`selection-rule-compare`** (occupancy vs capacity vs isoperimetric) | `SymmetricTensorSelection` (new; uses `MatrixSpectralOperations`) |
| FirstHit/Transversality | `event-transversality` (S99), **`first-hit`** (exact first positive root; multi-direction exact coincidence), **`trigger-reached`** (E29 repair) | `ConstrainedEvolutionTheory` |
| ResetMap | `fold-reset-map` (S99), **`metric-projection-reset`** (Q99-3.7.1b; spatial fibre rank; SINGLE/PROJECTOR completions), `post-fold-carrier` | `FoldEventTheory` |
| ConstraintPreservation | `constraint-preservation` (S99), **`reset-constraint-transport`** (constraint after metric projection) | `PolynomialIdealCertificates` |

**New algebra `CompactificationCascadeAlgebra`.**
- **Carrier.** `CascadeHistory`: a finite word of typed events `(stage k, region, selection subspace, reset completion, q_i, χ⁻, χ⁺, f_i, φ_i, timing branch, Δτ_i, provenance)`.
- **Ops:**
  - `compose-event`;
  - `capacity-ratio` (CD1);
  - `timing-branch` (CD2);
  - `burst-decomposition` (maximal zero-duration subwords);
  - `q-eff` (additive: `q_eff(w₁w₂) = q_eff(w₁) + q_eff(w₂)`);
  - `endpoint-check` (CD4);
  - `direct-vs-burst` (CD3 carrier equivalence);
  - `compression-order` (Cauchy compression);
  - `history-normal-form`.
- **Laws:**
  - associativity of composition;
  - `q_eff` is a monoid homomorphism to (ℕ, +);
  - a burst decomposition is unique;
  - every event satisfies `q_i = fibre rank of its reset`;
  - no event without a producing reset op ID.

**New algebra `EquivariantLocalCarrierDescentAlgebra` (P7; AD-218 item 5).**
- **Carrier.** `LocalCarrierAtlas`: complexes, components, shared fibres, local data with provenance or `ABSENT`, transporters with provenance.
- **Ops:**
  - `overlap-compare`, `equivariant-transport`, `path-independence`, `cocycle`;
  - `descent-existence`, `descent-uniqueness`, `obstruction-witness`;
  - `edge-selector-compatibility`, `fermionic-carrier-descent`.
- **Laws:**
  - transport is functorial;
  - cocycle ⇔ path independence on simply connected overlaps;
  - unique descent ⇒ unique global section;
  - absent data stay absent.
- **Reuse.** `QDescentTheory`, `TannakianReconstructionAlgebra` and `FiniteCategoryAlgebra`; no parallel engine.

**Conditional `ConstrainedVariationalStabilityAlgebra`.**
- It is created only after T8131 returns a quoted native action or kinetic form.
- **Ops:**
  - `constrained-second-variation`;
  - `eigenvalue-crossing`;
  - `multiplicity`;
  - `spectral-gap`;
  - `degeneracy-stratum`.
- Without such a quote, record `NOT_CREATED[no native action; written proof]`. S99's `constrained-hessian` remains the GR_BULK comparator.

## 3.2 Occupancy tensor theorems (OT1–OT4)

**OT1 statement.**
- Content model: a positive (or signed) measure `μ = ρ_eff d^k x` on `V_k`.
- Local second moment `M(x)` with respect to a kernel `K` (unspecified). `M̂ = M/tr M` wherever `tr M > 0`.
- Then:
  - `U_ab = ∫ M̂_ab dμ` is symmetric;
  - `U_a = e_aᵀ U e_a`;
  - `Σ_a U_a = tr U = μ(V_k) = S_total` (Q99-1.1b);
  - therefore `χ_k = tr U / (A/4G_k)`.

**OT1 branches.**
- **POSITIVE_MEASURE** (`ρ_eff ≥ 0`): `U ⪰ 0`.
- **SIGNED** (`W_k` may be negative): `U` is symmetric and may be indefinite. Report the inertia; `λ_min` is still defined.
- **SOURCE_FAITHFUL**: the kernel `K` is unspecified. All results must hold for every admissible `K` (kernel-independence certificate).

**OT2.**
- Prove `min_a U_a ≥ λ_min(U)` (Rayleigh / Schur–Horn), with equality iff some `e_a ∈ E_min`.
- The frame of Q99-3.7.1a is "adapted to the local cascade geometry". Show that the adapted frame making the selection rule frame-independent is any orthonormal eigenframe of `U`.
- If another reading of "adapted" is admissible, list it and show the selection set it gives.
- `q_sel := dim E_min`. Certify it exactly.

**OT3.**
- Prove `codim{U ∈ Sym(n) : mult λ_min ≥ q} = q(q+1)/2 − 1` (dimension count `(n−q)(n−q+1)/2 + 1 + q(n−q)`), and `q − 1` in the diagonal sector.
- Consequences for a trajectory meeting Σ transversally:
  - generic data have `q_sel = 1` at the event;
  - `q_sel ≥ 2` occurs at the trigger only on a set of initial data of codimension ≥ 1 (diagonal sector) or ≥ 2 (general);
  - **unless** the isotropy stratum is flow-invariant.
- Classify the flow-invariant strata for I1 (Kasner box) and I3:
  - equal exponents together with equal initial extents;
  - isotropic content.
- On such a stratum, `q_sel = m` is forced. The verdict is `HARD_CORE_TENSION[forced isotropy, m]` under the PROJECTOR reading, or a spontaneous `S^{m−1}` choice under SINGLE.

**OT4.**
- For a uniform box, `M̂ = diag(L_a²)/ΣL²` (exact integral; with a kernel, for any kernel that is even in each coordinate).
- Hence `argmin U_a = argmin L_a`.
- The relabel `SHORTEST_AT_TRIGGER: DECLARED → SOURCE_DERIVED[uniform content]` holds; OP19 is not needed in this case.

**SF1.**
- Exact witness `L = (1, 1, 1, 3)`: the isoperimetric rule selects the long axis under both exponent readings.
- Random disagreement rates are reported as `NUMERIC_WITNESS`.
- Slab-limit agreement is proved.
- Verdict: `SELECTION_RULES_DISTINCT[occupancy vs isoperimetric]`. The capacity rule (CD1) agrees with the occupancy rule on uniform boxes (`φ_a = 2V/(L_a A)`).

## 3.3 Compactification amount (per D = 5..11, per branch)

| Quantity | Definition | S100 source |
|---|---|---|
| `q_source` | §3.7.1 assertion | `1` HARD_CORE |
| `q_sel` | `dim E_min(U)` at the trigger | OT2/OT3: generic 1; forced `m` on isotropy strata |
| `q_sat` | directional saturation multiplicity | `DIRECTIONAL_SATURATION_DATA_ABSENT` (AD-213) |
| `q_event^native` | spatial fibre rank of a derived reset | metric part NR1: SINGLE → 1, PROJECTOR → `q_sel`; full state `NOT_COMPUTABLE` (AD-214) |
| `q_event^cmp` | KK circle / direct `T^q` | 1 / q, BY_CONSTRUCTION |
| `q_burst` | events in one zero-duration burst | CD2/CD3: `D − 4` if `f_i < φ_i` ∀i; otherwise the burst decomposition per history |
| `N_events` | completed events | ≤ D − 4 (endpoint rule); conditional per branch |
| `q_eff` | `Σ q_i` | `= N_events` under SINGLE; conditional |

"How many dimensions compactify at once" has two distinct answers, and S100 reports both:

1. **Per elementary event:** `q_sel` / `q_event`. Generically 1; forced `m` only on isotropy strata.
2. **Per instant:** `q_burst`. Up to `D − 4` under CD3.

## 3.4 Testing the hard core

S100 issues one of the following records, or a scoped combination of them:

| Record | Meaning |
|---|---|
| `HARD_CORE_CONSISTENT_GENERIC` | `q_sel = 1` off codimension ≥ 1 (OT3) |
| `HARD_CORE_TENSION[forced isotropy]` | flow-invariant isotropy with the PROJECTOR reading |
| `HARD_CORE_INDISTINGUISHABLE[burst]` | under CD3 the sequential rank-one burst and a direct `T^{D−4}` reduction give the same carrier, so the hard core has no carrier-level consequence in that branch; it matters only in the delayed branch `f_i > φ_i` |
| `HARD_CORE_UNTESTABLE[native reset absent]` | for the content component of the reset |

## 3.5 Capacity drop and cascade (CD1–CD4)

**CD1.**
- Prove `A(∂(V′ × I_ℓ)) = ℓ A(∂V′) + 2Vol(V′)` for any product region (boxes for n = 2..10 exactly, plus the general product formula).
- With `G_{k−1} = G_k/ℓ` (AD-221): `cap_{k−1}/cap_k = 1 − φ`.
- Reproduce S99: box `(1, 2, 3, 5)`, `f = 0` gives `χ⁺ = 122/62 = 61/31`.
- For boxes, `argmax_a φ_a = argmin_a L_a`.
- **Content transport.**
  - The matter integral is preserved by fibre integration.
  - The `W` term is preserved iff `W_{k−1}` is the fibre average of `W_k`; otherwise the deviation enters `f`.
  - Type `f` as the stage-indexed unknown (C20) with these components.

**CD2.** At `χ⁻ = 1`, the trichotomy follows from `χ⁺ = (1 − f)/(1 − φ)`. Relaxation is irrelevant in the immediate branch, because the retrigger happens at Δτ = 0.

**CD3.**
- **Compression lemma.** If `n` is an eigenvector of `U`, the spectrum of `U|_{n^⊥}` is the remaining spectrum. With pointwise renormalisation `M̂′ = PMP/tr(PMP)`, the lemma is exact when `M̂` is spatially homogeneous (H-hom). Otherwise give the exact deviation.
- Under `f_i < φ_i` ∀i and H-hom:
  - the folded set is `span{v_1..v_{D−4}}` (the lowest eigenvectors);
  - the burst carrier equals the direct `T^{D−4}` carrier (S99 identity);
  - the retained subspace is the top-3 eigenspace.
- Ties between `λ_{D−4}` and `λ_{D−3}` leave the retained 3-space undetermined; the codimension follows OT3.

**CD4.**
- Evaluate the burst at k = 4 (3 spatial). Immediate continuation to 4 → 3 holds unless `f_{5→4} ≥ φ`.
- Record `BURST_ENDPOINT_TENSION[stop requires f_{5→4} ≥ φ_{5→4}]`.
- Cross-reference Q99-1403 (4 → 3 = BH formation) **structurally only**.

**Delayed branch.**
- Where some `f_i > φ_i`, the next event needs the post-fold flow, which is absent natively (AD-212).
- Under the GR_BULK comparator, compute `τ_retrig` exactly on I1-type instances or type it `NO_RETRIGGER`.

## 3.6 Reset map and first hit (Bottleneck 1, NR1)

- **NR1.** Implement `metric-projection-reset` (`h = PgP`, `P = I − Π`):
  - SINGLE: `Π = nnᵀ` with `n ∈ E_min`;
  - PROJECTOR: `Π = Π_{E_min}`.

  Report the spatial fibre rank and constraint transport. Typed `SOURCE_QUOTED_PARTIAL[metric]`; content component `ABSENT` (AD-214).
- **First hit.** Exact first positive root of `χ(Φ_t x) − 1` on instances with a flow (GR_BULK comparator). Exact coincidence test for multi-direction events (C38).
- **E29 repair.** Use an instance with the initial datum off Σ.
- **Nonlinear law search (AD-212).** Repeat the source scan for a local update law, adding the RVM exchange `dρ_vac/dt = −dρ_matter/dt` (Q99-1.3b, Q99-519). Report whether RVM + GR_BULK gives a SOURCE_CONDITIONAL flow for `χ`. I3 stays ABSENT natively.

## 3.7 P7 local-carrier descent and Q gluing (P7-D, QD1; AD-215)

- **Atlas.** Type the existing P7 local construction as a `LocalCarrierAtlas`: 16 complexes, 17 components, 13 shared fibres, local Q planes, edge selectors and local fermionic carriers, each with provenance or `ABSENT`.
- **Extension uniqueness.** For each non-root vertex: `DETERMINED`, `MODULI[dim]` or `UNDERDETERMINED[missing datum]`.
- **Path independence.** Over all paths in the P7 graph between the same vertices, computed exactly (not sampled); holonomy group per loop.
- **Cocycle and descent.** The cocycle gives the obstruction class or a trivialisation. Report global existence and uniqueness, or an obstruction witness.
- **Invariant-plane varieties:**

- For each of the 15 components without a unique invariant 2-plane, compute the variety `Inv_2` of holonomy-invariant 2-planes exactly (a Grassmannian subvariety: points, P¹, or larger).
- Glue across shared fibres as an equaliser or fibre product.
- **Outcomes:**
  - a unique point: Q **determined by descent** (DERIVED);
  - a positive-dimensional fibre product: `Q_DESCENT_MODULI[dim]`;
  - an empty fibre product: `Q_DESCENT_OBSTRUCTED`.
- No assignment; no new transport rule. Missing values stay absent when the source does not determine them; never assign the 276 to obtain a gluing.

## 3.8 E8 Kac-grading scan (AD-216)

- **Enumeration.** Enumerate Kac coordinates `(s_0..s_8)` with `Σ a_i s_i = m`, marks `(1; 2, 3, 4, 5, 6, 4, 2, 3)`, for `m ≤ 16`. That is 3285 vectors including non-primitive ones; keep primitive `gcd = 1` and report the counts.
- **Per grading:**
  - `G_0` (nodes with `s_i = 0`, plus torus);
  - `g_1` root multiset;
  - irreducible `G_0`-constituents with multiplicities (highest weights, exact);
  - self-conjugacy;
  - cubic anomaly trace on each `SU(n)` factor;
  - whether the grading is **induced by a native carrier** (S96/S97 θ-group data) or is scan-only (comparator).
- **Firewall.** A multiplicity of 3 (e.g. the Z3 grading `E6 × A2` with `g_1 = (27, 3)`) is reported as a structural multiplicity, never as a generation count.
- **Cap honesty.** If the 4000 cap binds, record `SEARCH_INCOMPLETE[cap]` with the uncovered range (C51).

## 3.9 KK action criterion (KA1; AD-217/222)

- Split Q99-3.7.1c into three claims: (a) a circle-type compact direction with radius `r(n_k)`; (b) KK tower `m_n ~ n/r`; (c) "the isometry spent by the fold is the one along `n_k`".
- Check each against the AD-217 criterion ("exact source passage establishes the relevant circle isometry and its role").
- Verdict:
  - `CRITERION_MET` → `SOURCE_QUOTED_ACTION_CANDIDATE` (AD-222 NOT YET);
  - `CRITERION_PARTIAL[...]`;
  - `CRITERION_NOT_MET`.
- K1a/K1b stay as comparator statements in any case.

## 3.10 A3 selector theorem (P7-A) and spectral bridge

- **Invariant distinction ≠ native selection (Rule 194).** An invariant that marks the star as special does not explain why CCDR dynamics chooses it.
- **Candidates.** Selector candidates are built only from:
  - native fold data `E_min(U)` (SOURCE_DERIVED, content-dependent);
  - edge data;
  - local geometry from the descent output.
- **Conditions.** For each candidate, test (i) equivariance under the native symmetry group, (ii) existence, (iii) uniqueness of the star **and** its local A1 edge, (iv) compatibility with the P7 source structures.
- **Verdict.** `A3_SELECTED_NATIVE[candidate]` only if all four hold. Otherwise A3 stays `TARGET_SHAPED` with the failing condition recorded.
- Implement by extending the existing A3 selection ops (`a3-native-fold-q-selector` → `a3-selector-theorem`). No star index.

## 3.10b Fermionic and Lorentz-compatible realisation (P7-F)

Keep these five components separate. None is inferred from another.

1. **Gauge representation.** Provenance of the existing gauge algebra and the 16-Weyl-charge table.
2. **Fermionic state carrier.** Z2-grading, Clifford/CAR-module structure and spin–statistics data. A bosonic carrier with the right dimensions is `BOSONIC_DIMENSION_MATCH_ONLY`.
3. **Lorentz compatibility.**
   - A Spin(1,3) action on the carrier commuting with the gauge action.
   - Locate the STRICT-path Lorentz restriction exactly and state its premise.
   - Verdict: `LORENTZ_COMPATIBLE`, `LORENTZ_BLOCKED[reason]` or `UNDERDETERMINED`.
4. **Chirality** of the actual fermionic representation, from its grading operator, not from the gauge table.
5. **Dirac and real-structure consistency.** `J`, `γ`, `D` sign table, first-order condition and KO-dimension, checked structurally.

Finally, descend the fermionic carrier through `EquivariantLocalCarrierDescentAlgebra`.

## 3.11 Extensions not completed in S99 (E33)

Complete, each with a CCDR-carrier vertical slice, or give a written negative proof (field-initialisation order is not a proof; fix the order):

| Algebra | Required ops |
|---|---|
| `FiniteCategoryAlgebra` | Q-fibre category, invariant-plane variety objects |
| `RootSystemAlgebra` | Kac coordinates, grading by node labels |
| `MatrixLieRepresentationAlgebra` | `g_1` constituents |
| `SpinGeometryAlgebra` | spin lifts on the fold fibre |
| `LocalBRSTCohomologyAlgebra` | anomaly descent on derived pieces |
| `FiniteDiracModuliAlgebra` | constructor input |

## 3.12 Rules 182–196

| Rule | Statement |
|---|---|
| 182 | Selection data (`U_ab`, §3.7.2) and saturation data (`χ_a`) are distinct types; neither is coerced to the other. |
| 183 | `q_sel` is certified by exact eigen-multiplicity, never numerically. |
| 184 | Every SOURCE_DERIVED result carries a kernel-independence or content-independence certificate, or names the extra input. |
| 185 | A burst is a word of events; `q_burst` is never stored as an event rank. |
| 186 | `χ⁺` after a fold is computed from the capacity ratio of the actual post-fold region; the content-law fixture never decides timing. |
| 187 | `f_i` and `φ_i` are typed, stage-indexed quantities; `f_i` is never numeric in production. |
| 188 | The reset completion (SINGLE / PROJECTOR) is explicit on every event; the default is "both reported". |
| 189 | Source-internal contradictions (SF*) are recorded with exact witnesses and an AD question; never silently resolved. |
| 190 | Kac-scan gradings are labelled NATIVE-INDUCED or SCAN; only NATIVE-INDUCED may feed the SST arrow. |
| 191 | Q determined by descent requires a fibre-product certificate; no local choice. |
| 192 | `CompactificationCascadeAlgebra` events must reference a producing reset op ID and a capacity-ratio op ID. |
| 193 | A quote-criterion evaluation (KA1) never changes an adoption status. |
| 194 | An invariant that distinguishes a candidate is never a selector; A3 selection needs equivariance, existence, uniqueness and compatibility certificates. |
| 195 | Fermionic realisation is five separately certified components; a gauge representation or matching dimensions never certify a fermionic carrier, Lorentz compatibility or chirality. |
| 196 | Every local datum and transport map in the P7 atlas carries provenance; the descent algebra never fills an absent datum. |

## 3.13 Correction locks C40–C52

| Lock | Rule |
|---|---|
| C40 | `tr U = S_total`; the scalar trigger is the trace of the occupancy tensor. Do not present `χ` and `U` as independent inputs. |
| C41 | `min_a U_a` depends on the frame; the frame-covariant selection object is `E_min`. Never select from the diagonal of an arbitrary frame. |
| C42 | Codimension of eigenvalue multiplicity: `q(q+1)/2 − 1` in general, `q − 1` in the diagonal sector. Do not use the diagonal value for general content. |
| C43 | `argmin U_a = argmin L_a` only for uniform content (or kernel-even homogeneous content). |
| C44 | Least occupancy ≠ lowest residual isoperimetric ratio (SF1). |
| C45 | The capacity ratio needs a product region and the KK relation; both are stated premises. |
| C46 | Immediate retrigger is `f < φ`, not "χ⁺ > 1 under the fixture". |
| C47 | The compression lemma needs H-hom; otherwise report the deviation. |
| C48 | `BURST_ENDPOINT_TENSION` is a structural statement; no physical identification of 4 → 3. |
| C49 | An E8 multiplicity is not a family number; a Kac grading is not native unless induced by native carrier data. |
| C50 | A gauge algebra plus a table of 16 Weyl charges is not a fermionic Standard Model. |
| C51 | A capped search that hits its cap is `SEARCH_INCOMPLETE`, never a negative result. |
| C52 | Path independence is checked over all P7 graph paths, never a sample. |

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Content |
|---|---|---|---|
| A | T8061–T8075 | 15 | Preflight, S99 reproduction, hygiene merge, errata E29–E36, SF1, ADs, rules, preregistration |
| B | T8076–T8105 | 30 | Occupancy tensor, selection subspace, event rank, genericity, SF1, hard-core test, CEEA op groups |
| C | T8106–T8130 | 25 | Capacity drop, timing trichotomy, burst theorem, endpoint, `CompactificationCascadeAlgebra` |
| D | T8131–T8142 | 12 | Reset map (NR1), first hit, E29 repair, nonlinear-law search, conditional variational algebra |
| E | T8143–T8167 | 25 | P7 local-carrier descent (`EquivariantLocalCarrierDescentAlgebra`), Q gluing, A3 selector theorem |
| F | T8168–T8185 | 18 | E8 Kac-grading scan, chirality, anomalies, multiplicities |
| G | T8186–T8205 | 20 | KK action criterion, fermionic / Lorentz realisation, completion of the E33 extensions |
| H | T8206–T8230 | 25 | SST-100 integration, regressions, architecture acceptance, verification, release |

## Block A — Preflight, S99 reproduction, hygiene merge, errata E29–E36, SF1, ADs, rules, preregistration (T8061–T8075; 15 tasks)

**Execution control:** TIDs/counts remain fixed. Use §0.7 priority order; if capacity is insufficient, record explicit resource/source terminals rather than placeholder methods, incomplete proofs presented as completed, or unverified claims. Publish the capacity ledger at every block boundary.

**T8061 — ★ Live repository preflight.** Fetch `ccdr-derivation-audit`; record full SHAs, tree, parents, time, dirty state and divergence. Expected live head `fa02f96d…` ("upd", groupimp tree `0ac95497…` = S99-FINAL); refresh, do not assume.

**T8062 — ★ S99 bundle and release verification.** `git bundle verify session99.bundle` (sha256 `119da6fb…5255121`); refs session80–86, 88–99, `session97-wip`; chain MERGE `fde22ca4` → PREREG `ac472477` → FLOW `80e597d8` → FLOW-FIX `63e3d4a3` → RESULTS `224260f9` → VERIFY `8f7dbe66` → FINAL `e588deb5` against `RELEASE_S99.json`. CI_NOT_RUN unless observed.

**T8063 — ★ Audit-input recovery.** Place `Session99_audit.md` at `docs/audit/inputs/`; verify S90–S98 inputs and S93–S99 prompts (restore from the bundle where the live head lacks them); SHA-256 each. Missing inputs reported, never synthesised.

**T8064 — ★ S100-MERGE public reconciliation.** Two-parent merge of S99-FINAL and the live head. Restore the 42 missing paths (S98 list + `docs/audit/SST99_GATES.md`); restore the S99 coverage shards (5507 concepts) and the two modified docs; untrack `mathematics-coverage.json` (24.7 MiB) and `pax_global_header`; restore `.gitignore`, `.gitattributes` and 118 modes. Merged tree must equal S99-FINAL except S100 inputs.

**T8065 — ★ S99 reproduction at S100-MERGE.** `check_independent99.py` (117/117), `verify_session99.py` (218/218, mutants 76/76) and `reproduce99.sh` from a fresh clone of `session99.bundle`; S99 Maven chunks on the S99-FINAL groupimp tree; `all1880` NPE classified. Record that the public tree alone gives 214/218 and why (E36).

**T8066 — ★ Correction register E29–E36 and SF1.** Write `CORRECTIONS_S100.md`: E29 (E1 vacuous on I1), E30 (directional object misclassified), E31 (retrigger mis-provenanced), E32 (AD-217 criterion not evaluated), E33 (extension scope), E34 (evidence collapse), E35 (H1 table), E36 (public tree), SF1 (bridging counterexample). File/line, repair task, regression test each.

**T8067 — ★ AD ledger.** Record AD-212–218 ANSWERED_BY_AUTHOR (21 Dec 2026) verbatim with §2.1 consequences (AD-218 includes the P7 `EquivariantLocalCarrierDescentAlgebra` and the A3-selector extension); AD-219–223 DEFAULT_PENDING_AUTHOR; carry AD-1–211; AD-97 NOT YET; AD-85 pending; next AD-224. Emit `docs/audit/AUTHOR_DECISIONS_S100.json`.

**T8068 — ★ Rulebook 182–196 and locks C40–C52.** Encode in `RULEBOOK_S100.json` with one positive and one negative executable test each, plus carried Rules 1–181 and C1–C39.

**T8069 — ★ Architecture inventory.** Regenerate `ARCHITECTURE_INVENTORY_S100.md`: CEEA (17 ops, 6 laws), `ConstrainedEvolutionTheory`, `FoldEventTheory`, `BianchiCosmology`, `EventResults`, `PolynomialIdealCertificates`, `QDescentTheory`, `E8SubsystemClassification`, `ChiralSectorTheory`, `A3SpectralBridge`, `MatrixSpectralOperations`; existing P7 local algebra, A3 selection ops, fermionic/Weyl-charge carrier and the STRICT Lorentz restriction (exact file/line); the six E33 algebras; `FiniteCategoryAlgebra` initialisation order.

**T8070 — ★ Source quote pack S100.** Re-verify Q99 quotes with line hashes; add Q100-3.7.2b (bridging proposition with `I_{k−1}`, `c_g`, OP19), Q100-3.6 (round residual boundary), Q100-3.7.3 (orientation ε_k), and every source passage on fermions, spin/Lorentz structure, chirality and generations. Record `SOURCE_INPUT_MISSING` for: averaging kernel; content redistribution at a fold; `f_i`; nonlinear local update law; relaxation criterion; Q at non-root vertices; native A3 selector; native fermionic carrier.

**T8071 — ★ Typed schema plan.** Records: `OccupancyTensorResult`, `SelectionSubspaceResult`, `SelectionCodimensionResult`, `SelectionRuleComparison`, `ProductRegionResult`, `CapacityRatioResult`, `TimingBranchResult`, `BurstResult`, `CascadeHistory`, `MetricResetResult`, `FirstHitResult`, `HardCoreTestResult`, `LocalCarrierAtlas`, `InvariantPlaneVariety`, `QExtensionResult`, `PathIndependenceResult`, `DescentResult`, `A3SelectorTheoremResult`, `FermionicRealizationResult`, `KacGradingResult`, `QuoteCriterionResult`, `SST100Inputs`/`SST100Result`.

**T8072 — ★ SF1 / CD1 preregistration witnesses.** Before production code, record the exact SF1 witness `(1,1,1,3)` (both exponent readings) and the CD1 reproduction `122/62` for box `(1,2,3,5)`; recomputed later by production ops and the checker.

**T8073 — ★ Capacity plan.** Publish §0.7 order; pre-assign tasks permitted `NOT_IMPLEMENTED_RESOURCE_LIMIT` (F/G breadth only; never the E-block descent core, the A3 theorem or the fermionic five-way record).

**T8074 — ★ Preregistration.** Freeze predictions: OT1 trace identity; OT2 equality iff eigenvector; OT3 codimensions; OT4; SF1; CD1 and 61/31; CD2; CD3; CD4; NR1 ranks; QD1 outcome classes; A3 selector theorem requirements (equivariance, existence, uniqueness, compatibility); fermionic five-way split; E8-K counts. Limits and stopping rules.

**T8075 — ★ S100-PREREG commit.** Commit preregistration (S100-PREREG) as ancestor of every production FLOW commit; record SHA/tree and every probing command run before it.


## Block B — Occupancy tensor, selection subspace, event rank, genericity, SF1, hard-core test, CEEA op groups (T8076–T8105; 30 tasks)

**T8076 — ★ `SymmetricTensorSelection` theory class.** General mathematics in `mathematics/analysis`: exact symmetric rational matrices, characteristic/minimal polynomial, `λ_min` isolation, eigenspace basis, multiplicity by gcd(p, p′); no CCDR constants. Unit tests on Sym(n), n ≤ 10.

**T8077 — ★ Op `occupancy-tensor`.** On CEEA: input a typed content model (measure, region, kernel or `KERNEL_UNSPECIFIED`); output `U_ab` exactly or symbolically, branch (POSITIVE_MEASURE / SIGNED / SOURCE_FAITHFUL), provenance SOURCE_DERIVED[Q99-1.1b, 3.7.2a, 3.7.2w].

**T8078 — ★ OT1(i): frame identity.** Prove `U_a = e_aᵀUe_a` for every orthonormal frame from Q99-3.7.2a/w; exact check on instances (rotated frames over ℚ via Cayley transforms).

**T8079 — ★ OT1(ii): trace identity.** Prove `Σ_a U_a = tr U = S_total` (normalisation `M̂ = M/tr M`, Q99-3.7.2w "fraction"), hence `χ_k = tr U/(A/4G_k)` (C40). If the source normalisation admits another reading, record it and its consequence.

**T8080 — ★ OT1(iii): sign structure.** POSITIVE_MEASURE ⇒ `U ⪰ 0` (proof); SIGNED ⇒ symmetric, inertia reported; exact witnesses of indefinite `U` when `W_k < 0` dominates.

**T8081 — ★ Kernel-independence certificate.** Show which OT statements hold for every admissible kernel (even, normalised, positive) and which require more; typed `KERNEL_INDEPENDENT[...]` / `KERNEL_DEPENDENT[...]` per statement (Rule 184).

**T8082 — ★ Op `selection-subspace`.** `E_min`, `λ_min`, `q_sel` with exact multiplicity certificate (Rule 183); typed `SelectionSubspaceResult`.

**T8083 — ★ OT2: Rayleigh/Schur–Horn selection.** Prove `min_a U_a ≥ λ_min` in every orthonormal frame, equality iff some `e_a ∈ E_min`; exact instances incl. non-diagonal `U`; frame-dependence counterexample for diagonal-entry selection in a non-eigenframe (C41).

**T8084 — ★ "Adapted frame" readings.** Enumerate admissible readings of Q99-3.7.1a "adapted to the local cascade geometry"; show the eigenframe reading makes selection frame-independent; for any other admissible reading give its selection set; verdict per reading.

**T8085 — ★ Op `selection-codimension` and OT3 proof.** Stratum `{mult λ_min ≥ q}`: codimension `q(q+1)/2−1` (general), `q−1` (diagonal sector), isotropy `O(q)`, flow-invariance test for a supplied flow; proofs plus exact dimension checks n = 3..10, q = 1..n (C42).

**T8086 — ★ OT3: genericity at the trigger.** For a C¹ flow crossing Σ transversally, prove that initial data with `q_sel ≥ 2` at the first event form a set of codimension ≥ 1 (diagonal) / ≥ 2 (general) unless the stratum is flow-invariant. Label DERIVED (genericity) — supports, never derives, `q_source` (C31, C35).

**T8087 — ★ Flow-invariant isotropy strata on I1.** Kasner box: stratum `{p_a = p_b, L_a = L_b}` is flow-invariant; exact proof; with uniform content `q_sel = m` forced on it; contrast `{p_a = p_b, L_a ≠ L_b}` (not a tie).

**T8088 — ★ Flow-invariant isotropy strata on I3.** CCDR instance: isotropic content in an m-plane forces `q_sel = m`; native flow absent (AD-212) ⇒ invariance `UNDERDETERMINED`; typed.

**T8089 — ★ OT4: uniform-content box.** Exact `M̂ = diag(L_a²)/ΣL²` (integral; kernel-even generalisation); `argmin U_a = argmin L_a`; relabel S99 `SHORTEST_AT_TRIGGER` as SOURCE_DERIVED[uniform content]; OP19 not needed here (C43).

**T8090 — ★ Non-uniform content witnesses.** Exact content models where `argmin U_a ≠ argmin L_a` (thin but matter-rich direction); shows the OT4 hypothesis is necessary; relation to OP19 `c_g` stated.

**T8091 — ★ Op `selection-rule-compare`.** Compare occupancy (`argmin U_a`), capacity (`argmax φ_a`) and isoperimetric (`argmin I_{k−1}`) rules on typed regions; output agreement table.

**T8092 — ★ SF1: exact counterexample and scope.** Prove `(1,1,1,3)` (k = 5) selects the long axis under the isoperimetric rule with both exponent readings while occupancy/capacity select a short axis (exact, powers cleared); prove slab-limit agreement; random-box disagreement rates per k as NUMERIC_WITNESS; verdict `SELECTION_RULES_DISTINCT` (C44); feeds AD-219.

**T8093 — ★ Capacity rule = occupancy rule on uniform boxes.** Prove `φ_a = 2V/(L_a A)` hence `argmax φ_a = argmin L_a = argmin U_a` (uniform); formalises the §3.7.2 "consistency with the holographic trigger" remark.

**T8094 — ★ NR1 interface for selection.** Feed `E_min` into `metric-projection-reset` (T8133) under SINGLE and PROJECTOR; record the resulting `q_event` per reading (Rule 188).

**T8095 — ★ Hard-core test record.** Issue `HardCoreTestResult` (§3.4): HARD_CORE_CONSISTENT_GENERIC / HARD_CORE_TENSION[forced isotropy] / HARD_CORE_INDISTINGUISHABLE[burst] (from T8115) / HARD_CORE_UNTESTABLE[content reset]; per instance and branch; states which objective (§3.4: deeper-premise derivation vs consistency test) each record serves.

**T8096 — ★ I1 vertical slice with occupancy.** I1 Kasner box with uniform content: occupancy tensor → selection subspace → codimension → hard-core test, through MathTool/typed flow; exact.

**T8097 — ★ I3 vertical slice with occupancy.** I3 CCDR instance: occupancy tensor SOURCE_FAITHFUL (kernel unspecified, content symbolic); `E_min` as a function of the symbolic content; `q_sel` generic 1 with typed exceptions; no fixture.

**T8098 — ★ E3 reclassification.** Re-issue E3: `DIRECTION_RULE_SOURCE_DERIVED[E_min(U); content-dependent]` replacing `DIRECTION_RULE_NOT_DERIVED` where justified; separate record `RECLASSIFIED_S100`; GR_BULK branch unchanged.

**T8099 — ★ SpatialFibration op group.** Ops `product-region-decomposition` (certificate that `V = V′ × I_ℓ` along a direction), `fibre-volume-area`; backing `SpatialFibrationTheory`; positive/negative tests (non-product region).

**T8100 — ★ Compactification-amount table.** Re-run `simultaneous-event-rank` with `q_sel` (exact first-hit coincidence, C38) and issue `CompactificationAmountResult` v2 (§3.3) for D = 5..11 and branches (SINGLE/PROJECTOR × immediate/coincident/delayed): `q_source`, `q_sel`, `q_sat`, `q_event^native`, `q_event^cmp`, `q_burst`, `N_events`, `q_eff` with provenance.

**T8101 — ★ Registration: selection family.** Register `fold-occupancy-tensor`, `fold-selection-subspace`, `fold-selection-codimension`, `fold-selection-rules`, `fold-hard-core-test`, `fold-compactification-amount` (v2), `fold-product-region` in `CCDRFinitePathSession100Operations`; graph edges.

**T8102 — ★ Typed graph rejections (selection).** Graph rejects: selection from a non-eigenframe diagonal; numeric multiplicity; `q_sat` computed from `U` (`directional-saturation-data` still returns `DIRECTIONAL_SATURATION_DATA_ABSENT`, AD-213, Rule 182); uniform-content result on non-uniform input; isoperimetric rule labelled equivalent.

**T8103 — ★ Independent checker: Block B.** Python, no session imports: OT1 trace/frame identities, OT2 inequality, codimension counts n = 3..10, OT4 integral, SF1 witness (exact), capacity/occupancy agreement on boxes.

**T8104 — ★ Mutants: Block B.** ≥ 12: diagonal selection in rotated frame; numeric multiplicity; drop trace normalisation; diagonal-sector codimension used generally; OT4 on non-uniform content; SF1 claimed equivalent; `q_sat := q_sel`; hard core derived from genericity; kernel-dependent result labelled independent; PROJECTOR silently chosen; E3 native without content; signed branch forced PSD.

**T8105 — ★ Regression and Block B ledger.** S99 E1–E6 records reproduced; S100 records additive (`RECLASSIFIED_S100`); counts for T8076–T8105; OT1–OT4/SF1 verdict table.


## Block C — Capacity drop, timing trichotomy, burst theorem, endpoint, `CompactificationCascadeAlgebra` (T8106–T8130; 25 tasks)

**T8106 — ★ `CompactificationCascadeAlgebra`.** Carrier `CascadeHistory` (finite word of typed events, §3.1) with domain predicate (reset and capacity-ratio op IDs present; consecutive stages; non-empty provenance); `CompactificationCascadeAlgebra extends ConcreteAlgebra<CascadeHistory>`; laws: associativity, `q_eff` monoid homomorphism, unique burst decomposition, `q_i` = reset fibre rank, executable checks; instantiate in `ConcreteMathematics`; MathTool discovery test.

**T8107 — ★ Op `capacity-ratio` (CD1).** Input product-region certificate + KK relation premise (AD-221); output `cap_{k−1}/cap_k = 1 − φ`, `φ = 2Vol(V′)/A(∂V)`, exact.

**T8108 — ★ CD1: product-area identity.** Prove `A(∂(V′×I_ℓ)) = ℓA(∂V′) + 2Vol(V′)` for general product regions; exact box check n = 2..10 (C45).

**T8109 — ★ CD1: S99 reproduction.** Production op reproduces `χ⁺ = 122/62 = 61/31` for box `(1,2,3,5)`, f = 0; relabel S99 RETRIGGER_IMMEDIATE provenance (E31).

**T8110 — ★ CD1: content transport.** Fibre integration preserves the matter integral; the `W` term preserved iff `W_{k−1}` = fibre average of `W_k` (with `c_W/G_{k−1} = ℓ c_W/G_k`); deviation typed into `f` components; no numeric f (Rule 187).

**T8111 — ★ Op `timing-branch` and CD2 trichotomy.** Prove `χ⁺ = (1−f)/(1−φ)` at `χ⁻ = 1`; immediate ⇔ `f < φ`, coincident ⇔ `f = φ`, delayed ⇔ `f > φ`; typed branch with the inequality certificate; relaxation irrelevant in the immediate branch (Δτ = 0); the three S98/S99 branches are exactly these (C46).

**T8112 — ★ Shortest axis maximises φ.** Prove `argmax_a φ_a = argmin_a L_a` for boxes; for general product regions state the condition; connects CD1 to OT4.

**T8113 — ★ Op `compression-order` (CD3 lemma).** If `n` is an eigenvector of `U`, `spec(U|_{n^⊥})` = remaining spectrum; with pointwise renormalisation exact under H-hom; exact deviation formula otherwise (C47).

**T8114 — ★ CD3: burst theorem.** Under `f_i < φ_i` ∀i and H-hom: all `D−4` events at Δτ = 0; folded set = span of the `D−4` lowest eigenvectors at the first trigger; retained = top-3 eigenspace; proof by induction with compression.

**T8115 — ★ CD3: burst vs direct T^q.** Using the S99 direct-vs-sequential identity (full field content, declared truncation), prove the burst carrier equals the direct `T^{D−4}` carrier; verdict `HARD_CORE_INDISTINGUISHABLE[burst]`; event rank stays 1 per event (C38, Rule 185).

**T8116 — ★ CD3: retained-space ties.** Tie `λ_{D−4} = λ_{D−3}` leaves the retained 3-space undetermined; codimension per OT3; typed.

**T8117 — ★ Ops `burst-decomposition`, `history-normal-form`, `q-eff`.** Unique decomposition into maximal zero-duration subwords; `q_burst` per burst; normal form; `q_eff` additive; `N_events` and `q_eff` per branch D = 5..11; law tests.

**T8118 — ★ Op `endpoint-check` and CD4.** Prove that under CD3 hypotheses the cascade does not stop at d = 4; output `BURST_ENDPOINT_TENSION[stop requires f_{5→4} ≥ φ_{5→4}]` or a derived stop; list which source items could stop it (endpoint rule Q99-311, f, non-product region); Q99-1403 structurally only (C48).

**T8119 — ★ Delayed branch.** Where `f_i > φ_i`: compute `τ_retrig` exactly on I1-type instances (post-fold Kasner-scalar flow) or `NO_RETRIGGER`, EXTERNAL_COMPARATOR; natively `TIMING_DELAYED_UNDERDETERMINED` and `RELAXATION_LAW_ABSENT` (AD-212).

**T8120 — ★ Op `direct-vs-burst`.** Compare a burst history with the direct `T^q` reduction on the same data; typed equality certificate.

**T8121 — ★ Cascade on I1.** Full history D = 5..11 on I1-type boxes with uniform content: selection by `E_min`, capacity ratio, branch from symbolic `f`; table per branch.

**T8122 — ★ Cascade on I3.** CCDR instance with symbolic content and `f`: branch conditions as inequalities; no numeric f; typed.

**T8123 — ★ Hard-core test from cascade.** Feed CD3 into `fold-hard-core-test`: per branch whether the hard core has carrier-level consequences.

**T8124 — ★ Registration: cascade family.** Register `cascade-capacity-ratio`, `cascade-timing-branch`, `cascade-burst`, `cascade-endpoint`, `cascade-direct-vs-burst`, `cascade-history` (delegating to `CompactificationCascadeAlgebra`); `fold-cascade-dynamics` (S99) becomes a wrapper; graph edges from `fold-selection-subspace` and `fold-reset-map`.

**T8125 — ★ Typed graph rejections (cascade).** Graph rejects: χ⁺ from the fixture content law; numeric f; burst stored as event rank; event without reset/capacity op IDs; compression without H-hom flag.

**T8126 — ★ AD-205 and S99 cascade regression.** S99 `fold-cascade-dynamics`, `fold-avalanche` (hash `b9518643…`) and six AD-205 tests reproduced through the new algebra.

**T8127 — ★ Independent checker: Block C.** Product-area identity, 61/31, trichotomy, compression lemma, burst order on exact instances, endpoint condition.

**T8128 — ★ Mutants: Block C.** ≥ 10: χ⁺ from fixture; numeric f; ignore `2Vol′` term; compression without H-hom; burst as rank-(D−4) event; relaxation consulted in immediate branch; endpoint stop asserted; non-product region accepted; φ from longest axis; q_eff non-additive.

**T8129 — ★ Vertical slice: cascade algebra.** End-to-end MathTool/typed flow: I1 box → occupancy → selection → capacity → branch → burst → endpoint, typed results and hashes.

**T8130 — ★ Block C capacity ledger.** Counts for T8106–T8130; CD1–CD4 verdict table.


## Block D — Reset map (NR1), first hit, E29 repair, nonlinear-law search, conditional variational algebra (T8131–T8142; 12 tasks)

**T8131 — ★ Native action / kinetic search (AD-218 iii).** Scan the source for an action, kinetic term or variational principle for occupancy or extents; quote or `SOURCE_INPUT_MISSING`. Decide creation of `ConstrainedVariationalStabilityAlgebra` (create with the §3.1 ops, or `NOT_CREATED[written proof]` / `NATIVE_ROUTE_UNDERDETERMINED`).

**T8132 — ★ Conditional variational algebra or comparator.** If created: carrier, predicate, ops, laws, vertical slice on quoted structure. If not: S99 `constrained-hessian` remains GR_BULK comparator; test that it cannot feed STRICT.

**T8133 — ★ Op `metric-projection-reset` (NR1).** `h = PgP`, `P = I − Π`; SINGLE (`Π = nnᵀ`, `n ∈ E_min`) and PROJECTOR (`Π = Π_{E_min}`); spatial fibre rank; provenance SOURCE_QUOTED_PARTIAL[Q99-3.7.1b]; content component ABSENT.

**T8134 — ★ NR1: rank theorem and q_event status.** Prove fibre rank = rank Π; SINGLE → 1 (= q_source; not a derivation, C35), PROJECTOR → `q_sel`; issue `q_event^native`: metric part per completion, full state `NOT_COMPUTABLE[content reset ABSENT]` (AD-214); `HARD_CORE_TENSION` only under PROJECTOR with `q_sel > 1`.

**T8135 — ★ NR1: constraint transport.** Op `reset-constraint-transport`: Kasner constraints after projection on I1 (vacuum and scalar), compare with S98/S99 KK map; typed difference (projection ≠ KK reduction).

**T8136 — ★ SINGLE completion moduli.** For `q_sel = m > 1`, the SINGLE choice space is `P(E_min) ≅ RP^{m−1}`; post-fold states for different choices isometric when the stratum has `O(m)` isotropy (extends G2); otherwise typed non-isometry.

**T8137 — ★ Op `first-hit`.** Exact first positive root of `χ(Φ_t x) − 1` (Sturm isolation) for flows with closed form; multi-direction exact coincidence test (C38).

**T8138 — ★ E29 repair and E1/E2 re-issue.** Construct an I1-type instance with admissible initial datum off Σ that reaches Σ by the GR_BULK flow (or prove none exists for the fixture content law → `TRIGGER_NOT_REACHED`); relabel S99 E1 on I1 `BY_CONSTRUCTION`; re-issue E1/E2 per branch; native stays UNDERDETERMINED (AD-212).

**T8139 — ★ RVM-conditional flow search.** Test whether RVM exchange (Q99-1.3b, Q99-519) + GR_BULK yields a SOURCE_CONDITIONAL evolution for `S_total` and `A`; if so build `χ(t)` symbolically; else typed missing items.

**T8140 — ★ No-map theorem update.** Re-run `fold-no-map` with occupancy selection: does `E_min` remove the S99 non-uniqueness (for non-degenerate U)? Verdict per stratum.

**T8141 — ★ Independent checker and mutants: Block D.** Projection ranks, constraint transport, first-hit roots; ≥ 6 mutants (projection as KK map; PROJECTOR silently; numeric root; trigger by placement labelled reached; variational algebra with invented functional; RVM law labelled native).

**T8142 — ★ Registration and Block D ledger.** Register `fold-metric-reset`, `fold-first-hit`, `fold-trigger-reached`, `fold-variational-stability` (if created); graph edges; counts for T8131–T8142.


## Block E — P7 local-carrier descent (`EquivariantLocalCarrierDescentAlgebra`), Q gluing, A3 selector theorem (T8143–T8167; 25 tasks)

**T8143 — ★ `FiniteCategoryAlgebra` initialisation fix.** Fix `ConcreteMathematics` field-initialisation order so `FiniteCategoryAlgebra` can host local-carrier and Q-fibre objects (E33); regression of all dependants.

**T8144 — ★ `LocalCarrierAtlas` carrier.** Typed atlas of the existing P7 local construction: 16 complexes, 17 components, 13 shared fibres, local data (Q planes, edge selectors, fermionic local carriers) each with provenance or `ABSENT`, transporters with provenance; domain predicate rejects any datum without provenance (Rule 196).

**T8145 — ★ `EquivariantLocalCarrierDescentAlgebra` (AD-218 v).** `extends ConcreteAlgebra<LocalCarrierAtlas>`; ops `overlap-compare`, `equivariant-transport`, `path-independence`, `cocycle`, `descent-existence`, `descent-uniqueness`, `obstruction-witness`, `edge-selector-compatibility`, `fermionic-carrier-descent`; laws (transport functorial; cocycle ⇔ path independence on simply connected overlaps; descent unique ⇒ unique global section; absent data stay absent) with executable checks; reuses `QDescentTheory`, `TannakianReconstructionAlgebra`, `FiniteCategoryAlgebra`; instantiated in `ConcreteMathematics`; MathTool discovery.

**T8146 — ★ Op `invariant-plane-variety`.** For each component, the variety `Inv_2` of holonomy-invariant 2-planes (exact Plücker equations); dimension and irreducible components.

**T8147 — ★ Compute the 15 varieties.** For the 15 components without a unique plane: exact varieties, dimensions, rational points.

**T8148 — ★ Q at non-root vertices: extension uniqueness.** AD-215 test 1: does Q at each non-root vertex follow uniquely from native root, edge and transporter data? Op `q-extension`; per vertex `DETERMINED` / `MODULI[dim]` / `UNDERDETERMINED[missing datum]`; no assignment.

**T8149 — ★ Equivariant transport and path independence.** AD-215 test 3: for every pair of P7 graph paths between the same vertices (all paths, not a sample; C52), compare transported Q and edge data exactly; `PathIndependenceResult` with the holonomy group per loop.

**T8150 — ★ Op `q-fibre-product`.** Equaliser/fibre product of local varieties over the 13 shared fibres via native transport; exact.

**T8151 — ★ QD1 run.** Outcome: unique point (Q DETERMINED by descent), `Q_DESCENT_MODULI[dim]`, or `Q_DESCENT_OBSTRUCTED`; certificate (Rule 191).

**T8152 — ★ Overlap recount.** 277 candidates recounted: certified / failing / determined-by-descent / moduli / undecided, each with reason; 276 S99 LOCAL_DATA_ABSENT cases individually typed.

**T8153 — ★ Cocycle and obstruction class.** Cocycle on the enlarged certified data; obstruction class (Čech H¹ in the transport group) or trivialisation; obstruction witness when non-trivial.

**T8154 — ★ Global descent existence and uniqueness.** Existence and uniqueness of the global gauge carrier; Tannakian reconstruction of its symmetry object if it exists; else `GLUING_ABSENT[exact reason]` preserved.

**T8155 — ★ Edge-selector compatibility.** Required local A1 edge data compared across overlaps through `edge-selector-compatibility`; compatible / incompatible / underdetermined per overlap.

**T8156 — ★ No-assignment scan.** Static and runtime: no Q plane, edge or fermion datum enters except via atlas provenance, variety, extension or fibre-product ops (AD-215).

**T8157 — ★ A3 selector theorem specification.** Extend the existing A3 selection ops (no new selector framework): op `a3-selector-theorem` checks, for a candidate selector map from native data, (i) equivariance, (ii) existence, (iii) uniqueness, (iv) compatibility with P7 source structures, and outputs the star and its A1 edge only if all four hold (Rule 194).

**T8158 — ★ A3 selector candidates.** Enumerate selector candidates built only from native fold data (`E_min`, T8082), edge data and local geometry (descent output); each typed with provenance; invariants that merely distinguish the star are listed as `INVARIANT_DISTINCTION_ONLY`.

**T8159 — ★ A3 equivariance test.** Each candidate tested for equivariance under the native symmetry group of the P7 local structure; exact.

**T8160 — ★ A3 existence and uniqueness.** Existence and uniqueness of the selected star and its local A1 edge per candidate; ties and empty outputs typed.

**T8161 — ★ A3 compatibility and verdict.** Compatibility with the actual P7 source structures; verdict `A3_SELECTED_NATIVE[candidate]` only if (i)–(iv) hold, otherwise A3 stays `TARGET_SHAPED` with the failing condition; no star index inserted.

**T8162 — ★ Spectral constructor rerun.** `a3-spectral-triple-constructor` on the selector/descent output; axioms on any output; `FiniteDiracModuliAlgebra` extension slice (E33).

**T8163 — ★ Registration: descent/Q/A3 family.** Register `p7-local-atlas`, `p7-path-independence`, `p7-descent`, `q-invariant-plane-variety`, `q-extension`, `q-fibre-product`, `q-descent-determined`, `a3-selector-theorem`; graph edges to A3 and to the fermionic family.

**T8164 — ★ Typed graph rejections (descent/A3).** Graph rejects: an assigned Q plane; a datum without provenance; descent with moduli labelled unique; sampled-path independence; an invariant labelled a selector; a star index in the selector.

**T8165 — ★ Independent checker: Block E.** Varieties, extensions, path comparisons, fibre products, recount, A3 condition checks.

**T8166 — ★ Mutants: Block E.** ≥ 8: assign a plane; skip holonomy; fibre product without transport; descent claimed with moduli; sampled paths; invariant as selector; star index inserted; absent datum filled by default.

**T8167 — ★ Block E capacity ledger.** Counts for T8143–T8167; Q/descent/A3 verdict table.


## Block F — E8 Kac-grading scan, chirality, anomalies, multiplicities (T8168–T8185; 18 tasks)

**T8168 — ★ `RootSystemAlgebra` Kac extension.** Ops `kac-coordinates` (enumerate `Σ a_i s_i = m`, marks (1;2,3,4,5,6,4,2,3)), `grading-by-labels`; primitive filter; counts per m ≤ 16 (total 3285 incl. non-primitive).

**T8169 — ★ Op `grade-zero-subalgebra`.** `G_0` from nodes with `s_i = 0` plus torus; type and dimension exactly.

**T8170 — ★ Op `graded-piece-roots`.** Root multiset of `g_j`, dimensions; check `Σ_j dim g_j = 248`.

**T8171 — ★ `MatrixLieRepresentationAlgebra` constituent extension.** Op `graded-constituents`: irreducible `G_0`-constituents of `g_1` with highest weights and multiplicities, exact (exact branching).

**T8172 — ★ Op `graded-self-conjugacy`.** Conjugate pairing of `g_1` constituents as `G_0`-module; CHIRAL_CANDIDATE or vector-like per grading.

**T8173 — ★ Op `graded-cubic-anomaly`.** Cubic anomaly trace of `g_1` on each `SU(n)` factor of `G_0`; exact.

**T8174 — ★ Scan orders 2–10.** Run all gradings m ≤ 10; table.

**T8175 — ★ Scan orders 11–16.** Run m = 11..16; table; total candidates ≤ 4000 (AD-216). If the cap binds, `SEARCH_INCOMPLETE[cap]`, never a negative result (C51).

**T8176 — ★ Native-induced classification.** Mark each grading NATIVE-INDUCED (from S96/S97 θ-group carrier data) or SCAN (Rule 190); S99 2A4 Z5 status re-derived.

**T8177 — ★ Multiplicity structure report.** For each CHIRAL_CANDIDATE: multiplicities of repeated irreducible constituents (e.g. Z3 `E6×A2`, `g_1 = (27,3)`); firewall: structural multiplicity, not family count (C49).

**T8178 — ★ Anomaly-free chiral candidates.** List gradings with complex `g_1` and vanishing cubic traces on all `SU(n)` factors; structural only.

**T8179 — ★ E8 → SM chain recompute.** Recompute `e8-sm-chain` over NATIVE-INDUCED gradings only; `EMBEDDING_NOT_DERIVED` unless derived; no SM data.

**T8180 — ★ SM-data non-insertion scan.** No hypercharge, family count, SM subgroup or representation dimension in production.

**T8181 — ★ `LocalBRSTCohomologyAlgebra` extension.** Op `anomaly-descent` on derived graded pieces (E33); slice on a NATIVE-INDUCED grading or typed NOT_APPLICABLE.

**T8182 — ★ Typed `KacGradingResult`.** Per grading: Kac vector, order, `G_0`, pieces, constituents, conjugacy, anomalies, induced/scan label.

**T8183 — ★ Registration: E8 family.** Register `e8-kac-scan`, `e8-graded-constituents`, `e8-graded-anomaly`; graph edges.

**T8184 — ★ Independent checker: E8.** Independent Kac enumeration counts; `G_0` dimensions; `Σ dim g_j = 248`; conjugacy of selected cases.

**T8185 — ★ Budget and Block F ledger.** Candidates, runtime, memory, stopping condition, cap status; counts for T8168–T8185.


## Block G — KK action criterion, fermionic / Lorentz realisation, completion of the E33 extensions (T8186–T8205; 20 tasks)

**T8186 — ★ KA1: quote decomposition.** Split Q99-3.7.1c into claims (a) compact circle direction with radius `r(n_k)`, (b) tower `m_n ~ n/r`, (c) isometry along `n_k`; line hashes.

**T8187 — ★ KA1: criterion evaluation and consequence.** Evaluate (a)–(c) against AD-217; verdict `CRITERION_MET` / `CRITERION_PARTIAL[...]` / `CRITERION_NOT_MET` (Rule 193); if met: `SOURCE_QUOTED_ACTION_CANDIDATE` (AD-222 NOT YET); `fold-kk-action` returns the candidate status; K1a/K1b comparator unchanged.

**T8188 — ★ Fermionic realisation: five-way record.** Op `fermionic-realization` issuing `FermionicRealizationResult` with five separately certified components: (1) gauge representation, (2) fermionic state carrier, (3) Lorentz compatibility, (4) chirality of the actual fermionic representation, (5) Dirac and real-structure consistency; no component inferred from another (Rule 195, C50).

**T8189 — ★ (1) Gauge representation provenance.** Audit the existing P7 gauge algebra and 16-Weyl-charge table: construction path, provenance per entry, which entries are NATIVE/DERIVED/TARGET_SHAPED; exact.

**T8190 — ★ (2) Fermionic state carrier.** Test whether the existing carrier is fermionic: Z2-grading, Clifford/CAR-module structure, spin–statistics data; a bosonic carrier with matching dimensions is `BOSONIC_DIMENSION_MATCH_ONLY`.

**T8191 — ★ (3) Lorentz compatibility.** Construct or rule out a Spin(1,3) action on the carrier commuting with the gauge action; re-examine the STRICT-path Lorentz restriction (exact location and premise); verdict `LORENTZ_COMPATIBLE` / `LORENTZ_BLOCKED[reason]` / `UNDERDETERMINED`.

**T8192 — ★ (4) Chirality of the actual representation.** Chirality from the grading operator on the certified fermionic carrier (Weyl split, conjugate pairing of gauge charges per chirality), not from the gauge table; exact.

**T8193 — ★ (5) Dirac and real-structure consistency.** On any certified carrier: `J`, `γ`, `D` axioms (commutation signs, first-order condition, KO-dimension sign table) checked structurally against `FiniteDiracModuliAlgebra`; no insertion of SM data.

**T8194 — ★ Fermionic carrier descent.** Run `fermionic-carrier-descent` (T8145) on the local fermionic carriers; global existence/uniqueness or obstruction witness.

**T8195 — ★ `SpinGeometryAlgebra` extension.** Op `fold-fibre-spin-lift` (both structures, lift cocycle) on the NR1 reset fibre (E33).

**T8196 — ★ Equivariant Dirac on the candidate action.** If KA1 met: equivariant Dirac on the circle fibre with the quoted action; index data; vector-like statement re-derived; else NOT_APPLICABLE.

**T8197 — ★ Index transport along the burst.** Index data along a CD3 burst history (sequence of circles) vs direct `T^q`; equality certificate.

**T8198 — ★ Anomalies on derived pieces.** Only on F-block NATIVE-INDUCED chiral candidates or a certified fermionic carrier; else `ANOMALY_NOT_APPLICABLE`.

**T8199 — ★ E33 completion audit.** FiniteCategory/RootSystem/MatrixLie/SpinGeometry/LocalBRST/FiniteDiracModuli: ops added, laws, vertical slice on a CCDR carrier, or written negative proof.

**T8200 — ★ ExceptionalLie / EquivariantIndex consolidation.** S99 ops on these classes delegate to the extended algebras where appropriate; no duplicate paths.

**T8201 — ★ Typed results v2.** `ChiralSectorResult` v2 (action status, spin lifts, Dirac, index transport, anomalies) and `FermionicRealizationResult` with per-component provenance.

**T8202 — ★ Registration and graph rejections: chiral/fermion family.** Register `fold-kk-action-criterion`, `fold-fibre-spin-lift`, `fold-burst-index`, `p7-fermionic-realization`, `p7-lorentz-compatibility`; graph rejects a gauge table as fermionic carrier, chirality from the gauge table, Lorentz compatibility asserted without an action.

**T8203 — ★ Independent checker: Block G.** Quote hashes; spin-lift counts; Z2-grading and Clifford checks; Lorentz commutation; J/γ/D sign table.

**T8204 — ★ Mutants: Block G.** ≥ 8: criterion evaluation changes adoption; action inserted without quote; chirality from flat torus; spin structure chosen silently; anomaly on underived rep; bosonic carrier accepted as fermionic; chirality read from gauge table; Lorentz restriction silently dropped.

**T8205 — ★ Regression and Block G ledger.** S99 K1a/K1b, spin lifts, E24 repair reproduced; counts for T8186–T8205.


## Block H — SST-100 integration, regressions, architecture acceptance, verification, release (T8206–T8230; 25 tasks)

**T8206 — ★ `SST100Inputs`.** Same-run MathTool results only: run ID, op ID, input/result hashes, upstream hashes, provenance per field.

**T8207 — ★ Arrow certificates.** 13 arrows: event; selection; mode→fold; fold→carrier; carrier→retrigger (capacity); retrigger→cascade; fold→Q; Q local→global (descent); Q→A3 (selector theorem); A3→finite; gauge rep→fermionic carrier (Lorentz, real structure); finite→SM (E8); index/chirality. Each independently certified.

**T8208 — ★ STRICT gate.** NATIVE/DERIVED/SOURCE_DERIVED (kernel-independent) with closing prefix; SOURCE_CONDITIONAL and comparators never close.

**T8209 — ★ SPLIT_ALL gate.** Separate record (AD-85 pending).

**T8210 — ★ FIXTURE gate.** Never closes an arrow; test.

**T8211 — ★ Common origin.** fold→Q, Q→A3, E8 chain; `COMMON_ORIGIN_NOT_DERIVED` unless typed evidence.

**T8212 — ★ Evidence granularity (E34).** Every task: task-specific assertion ID; scan rejects identical status strings as sole evidence for several tasks.

**T8213 — ★ Regressions S93–S99.** All prior typed outputs reproduced; changes listed as `RECLASSIFIED_S100`.

**T8214 — ★ Architecture acceptance (§6.7).** Per family, per algebra, per op group end-to-end tests through MathTool/typed graph.

**T8215 — ★ Maven focused.** Offline from module root on S100-FINAL groupimp tree; tree SHA recorded.

**T8216 — ★ Maven regression chunks.** s99, s98, s97, s96, s95, s94, s88_93, s80_86, s70_79 on FINAL; `all1880` NPE classified.

**T8217 — ★ Independent checker.** `check_independent100.py` (no session imports, no Java-generated expectations); exact count.

**T8218 — ★ Verifier.** `verify_session100.py` ≥ 130 environment-independent checks incl. Rules 182–196, C40–C52, §6.7 scans; exact count; runs on the bundle and on the public tree (reports which checks need history).

**T8219 — ★ Mutation suite.** ≥ 80 mutants (§7.1); exact kill count.

**T8220 — ★ Coverage.** Shards/index regenerated; concept count ≥ S99 (5507); no file ≥ 20 MiB; no tracked monolith.

**T8221 — ★ Public-tree profile check.** `check_public_tree100.py` CONTENT and WEB_UPLOAD profiles: missing paths, deletions, modes, coverage shard hashes, `.gitattributes`.

**T8222 — ★ Public delta and WEB_UPLOAD_FIXUP.** Delta against the actual live head; per-path fixup incl. deletions, modes and the coverage shards explicitly (E36); directory creation list.

**T8223 — ★ Bundle.** `session100.bundle` with refs session80–86, 88–100, `session97-wip` and every cited ref.

**T8224 — ★ Release fixpoint.** `reproduce100.sh` from a fresh clone; regenerated tree equals committed tree.

**T8225 — ★ Fold-event theorem document.** `FOLD_EVENT_THEOREM_S100.md`: OT1–OT4, SF1, NR1, E1–E6 re-issued, hard-core test, q table v2.

**T8226 — ★ Cascade and P7 documents.** `CASCADE_S100.md` (CD1–CD4, histories, burst vs direct); `P7_DESCENT_A3_S100.md` (atlas, path independence, descent, A3 theorem); `FERMIONIC_REALIZATION_S100.md` (five-way record).

**T8227 — ★ Report, handoff, release manifest.** `SESSION100_REPORT_T8061_PLUS.md`, `SESSION100_HANDOFF.md`, `RELEASE_S100.json`, full SHA-256s.

**T8228 — ★ Hash consistency.** FINAL, release JSON, bundle, delta, handoff mutually consistent.

**T8229 — ★ Author questions.** AD-224 onward only, each with a default; answered ADs not reopened.

**T8230 — ★ Terminal.** Ledger of all 170 verdicts; next pointer T8231.

---

# 5. REQUIRED DEPENDENCY ORDER

1. **Block A comes first.**
   - T8061–T8073 establish inputs, the hygiene merge (T8064) and S99 reproduction (T8065), plus the errata, ADs, rules, inventory, quotes and schemas.
   - T8072 preregisters the SF1/CD1 witnesses; T8074 freezes the predictions.
   - T8075 (PREREG) is an ancestor of every production FLOW commit.
2. **Block B — theory class before ops, ops before theorems.**
   - T8076 → T8077 → T8078–T8081 (OT1).
   - T8082 → T8083 → T8084 (OT2).
   - T8085 → T8086 → T8087–T8088 (OT3).
   - T8089 → T8090 (OT4).
   - T8091 → T8092 → T8093 (SF1, capacity = occupancy).
   - T8094 needs T8133 (NR1) and is final after Block D.
   - T8095 is final after T8115–T8116.
   - T8096–T8098 → T8099 → T8100.
   - T8101–T8105 follow.
3. **Block C** needs T8082 (selection subspace) and T8099 (product-region decomposition).
   - T8106 → T8107 → T8108 → T8109 → T8110.
   - T8111 → T8112.
   - T8113 → T8114 → T8115 → T8116.
   - T8117 → T8118.
   - T8119 is independent of T8114–T8118.
   - Then T8120 → … → T8130 in order.
4. **Block D.**
   - T8131 decides T8132.
   - T8133 needs T8082.
   - T8133 → T8134 → T8135 → T8136.
   - T8137 → T8138.
   - T8139 and T8140 are independent; T8140 needs T8083.
   - T8141–T8142 follow.
5. **Block E (P7) is independent of B–D** except as noted.
   - T8143 → T8144 → T8145 (the descent algebra precedes every descent op).
   - T8146 → T8147.
   - T8148 → T8149 → T8150 → T8151 → T8152 → T8153 → T8154 → T8155 → T8156.
   - The A3 theorem: T8157 → T8158 → T8159 → T8160 → T8161. T8158 needs T8082 (`E_min`) and T8154 (descent output).
   - T8162 needs T8161; then T8163–T8167.
6. **Block F** is independent of B–E.
   - T8168 → T8169 → T8170 → T8171 → T8172 → T8173.
   - Scans T8174 → T8175.
   - Then T8176 → T8177 → T8178 → T8179.
7. **Block G.**
   - T8186 → T8187.
   - Fermionic record: T8188 → T8189 → T8190 → T8191 → T8192 → T8193 → T8194. T8194 needs T8145 and T8154.
   - T8195 needs T8133; T8196 needs T8187; T8197 needs T8117; T8198 needs T8178 or T8192.
8. **Block H** runs after every block terminal.
   - T8206 → T8207 → T8208–T8211.
   - Then T8212–T8221.
   - Then T8222–T8223.
   - The T8224 fixpoint precedes T8225–T8230.

**Ordering exception.** After T8075, Blocks E, F and G (except the stated dependencies) may run in parallel with B–D. P7 work in Block E does not wait for compactification results.

**Failed prerequisites.** A dependent ★ task becomes `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`. It is never silently skipped or replaced by a hand-supplied object.

**Algebra order (AD-218).**
1. CEEA op groups (SpatialFibration, DirectionalSaturation, FirstHit, ResetMap, ConstraintPreservation).
2. `CompactificationCascadeAlgebra`.
3. `EquivariantLocalCarrierDescentAlgebra` (after the `FiniteCategoryAlgebra` initialisation fix).
4. The conditional `ConstrainedVariationalStabilityAlgebra`.
5. The E33 extensions in their blocks.

---

# 6. IMPLEMENTATION REQUIREMENTS — MANDATORY ARCHITECTURE

## 6.1 Non-negotiable pipeline

**All production code MUST follow:**

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

This is an implementation constraint, not a style suggestion.

- **Bypassing the pipeline fails the task.** A method that computes the right number but bypasses the Algebra/MathTool/typed-flow path does **not** satisfy a task.
- **Direct builder calls** are permitted only inside unit tests and independent checkers.
- **What S99 left open.**
  - Five of the AD-206 extension targets were not touched (E33).
  - `FiniteCategoryAlgebra` was skipped "for field initialisation order".
  - Several tasks still share one status string as evidence (E34).
- **What S100 must do.**
  - Satisfy all four layers.
  - Feed the gate from same-run typed results (Rule 164).
  - Exercise every new op group and algebra **on native, source-derived or source-conditional CCDR carriers**.

**AD-218 pipeline:**

```
Native CCDR source structures (quoted: Q99-1.1a,b; 3.7.1a,b,c; 3.7.2s,a,w,t,c)
          |
          v
ConstrainedEvolutionEventAlgebra
          +-- SpatialFibration ops       (spatial-fibration, product-region-decomposition, fibre-volume-area)
          +-- DirectionalSaturation ops  (directional-saturation-data [χ_a ABSENT], occupancy-tensor,
          |                               selection-subspace, selection-codimension, selection-rule-compare)
          +-- FirstHit/Transversality ops (event-transversality, first-hit, trigger-reached)
          +-- ResetMap ops               (fold-reset-map, metric-projection-reset, post-fold-carrier)
          +-- ConstraintPreservation ops (constraint-preservation, reset-constraint-transport)
          |
          v
CompactificationCascadeAlgebra   (capacity-ratio, timing-branch, compression-order, burst-decomposition,
                                  endpoint-check, direct-vs-burst, q-eff, history-normal-form, compose-event)
          |
          v
MathTool -> TypedFlow -> Theorem / Counterexample

Existing P7 local algebra (LocalCarrierAtlas, provenance per datum)
          |
          v
EquivariantLocalCarrierDescentAlgebra
          +-- Q overlap compatibility      (overlap-compare, invariant-plane-variety, q-extension, q-fibre-product)
          +-- Edge selector compatibility  (edge-selector-compatibility)
          +-- Transport and cocycle checks (equivariant-transport, path-independence, cocycle, obstruction-witness)
          +-- Fermionic carrier descent    (fermionic-carrier-descent)
          |
          v
Existing A3 selection ops extended (a3-selector-theorem)  /  fermionic-realization (five-way)
          |
          v
MathTool -> Typed P7 flow -> Global theorem / Obstruction / Underdetermination
```

### Layer 1 — Algebra

**CEEA op groups.** These are new `unary`/`binary` registrations in `ConstrainedEvolutionEventAlgebra` (`algebra/concrete/`, S99 class), with laws added as `law(...)` text **backed by executable checks**:

- `tr(occupancy-tensor) = saturation numerator` (C40);
- `selection-subspace` multiplicity = exact eigen-multiplicity;
- `metric-projection-reset` fibre rank = rank of the projector;
- `first-hit` root is the least positive root.

**Backing classes.** These are general mathematics with no CCDR constants:

| Class | Location | Status |
|---|---|---|
| `SymmetricTensorSelection` | `mathematics/analysis/` | new; may delegate to `MatrixSpectralOperations` |
| `SpatialFibrationTheory` | `mathematics/topology/` | new |
| `ConstrainedEvolutionTheory`, `FoldEventTheory`, `PolynomialIdealCertificates` | existing | extend |

**New concrete algebra:**

```java
public final class CompactificationCascadeAlgebra extends ConcreteAlgebra<CascadeHistory> {
    public CompactificationCascadeAlgebra(ConcreteMathematics m) {
        super(carrier("CascadeHistory(Q)", CascadeHistory.class,
              "Finite word of typed compactification events with capacity ratios, timing branches and resets",
              CascadeHistory::isValid), m.unit);
        binary("compose-event", ...);
        unary("capacity-ratio", ...);
        unary("timing-branch", ...);
        unary("compression-order", ...);
        unary("burst-decomposition", ...);
        unary("endpoint-check", ...);
        unary("direct-vs-burst", ...);
        unary("q-eff", ...);
        unary("history-normal-form", ...);
        law("composition is associative");
        law("q_eff is a monoid homomorphism to (N,+)");
        law("burst decomposition is unique");
        law("each event's q_i equals the spatial fibre rank of its producing reset");
        law("each event references producing reset and capacity-ratio op IDs");
    }
}
```

**Placement and instantiation.**
- `CascadeHistory` goes in `mathematics/topology/`.
- Declare a field `compactificationCascades` in `ConcreteMathematics` and instantiate it **after** `constrainedEvolutionEvents`. No duplicates.

**New concrete algebra `EquivariantLocalCarrierDescentAlgebra`:**

```java
public final class EquivariantLocalCarrierDescentAlgebra extends ConcreteAlgebra<LocalCarrierAtlas> {
    public EquivariantLocalCarrierDescentAlgebra(ConcreteMathematics m) {
        super(carrier("LocalCarrierAtlas(Q)", LocalCarrierAtlas.class,
              "Local P7 carriers, Q planes, edge selectors and transporters, each with provenance or ABSENT",
              LocalCarrierAtlas::isValid), m.unit);
        binary("overlap-compare", ...);
        unary("equivariant-transport", ...);
        unary("path-independence", ...);
        unary("cocycle", ...);
        unary("descent-existence", ...);
        unary("descent-uniqueness", ...);
        unary("obstruction-witness", ...);
        unary("edge-selector-compatibility", ...);
        unary("fermionic-carrier-descent", ...);
        law("transport is functorial along composable paths");
        law("cocycle condition iff path independence on simply connected overlaps");
        law("unique descent implies a unique global section");
        law("an ABSENT local datum is never filled");
    }
}
```

- `LocalCarrierAtlas` goes in `mathematics/topology/`.
- The field `localCarrierDescent` is instantiated after `finiteCategories` (fixed order) and `tannakianReconstructions`.
- Backing mathematics comes from `QDescentTheory` and `TannakianReconstructionAlgebra`.
- **A3 selector.** Extend the existing A3 selection ops with `a3-selector-theorem`; no new selector class hierarchy.
- **Fermionic realisation.** `fermionic-realization` and `lorentz-compatibility` are ops on existing algebras: `SpinGeometryAlgebra` / `FiniteDiracModuliAlgebra` / `MatrixLieRepresentationAlgebra`.

**Conditional `ConstrainedVariationalStabilityAlgebra`.**
- Created only if T8131 returns a quoted native action or kinetic form.
- Carrier: `ConstrainedVariationalProblem` (functional, constraint ideal, metric with provenance).
- Ops: `constrained-second-variation`, `eigenvalue-crossing`, `multiplicity`, `spectral-gap`, `degeneracy-stratum`.
- If it must invent a functional or metric, it is **not created**. A comparator stays inside CEEA's `constrained-hessian` with GR_BULK provenance and never reaches the STRICT gate.

**Algebra content rules:**

- The carrier declares a real domain predicate (never `a -> true`), its exactness conditions, and its laws backed by executable checks.
- No CCDR scenario, expected verdict, target count or session constant may sit inside an algebra or backing class. That includes no `D − 4`, no `q = 1`, no `61/31` and no `(1, 1, 1, 3)`; witnesses live in tests and checkers.
- `CCDRFinitePathAlgebra` is the **registrar**, not a domain algebra.
- No new `Session100*` static helper class may hold domain mathematics. Session classes orchestrate only.

**Extensions completing AD-206 (E33), in place, with new ops and laws:**

| Algebra | New ops |
|---|---|
| `FiniteCategoryAlgebra` (fix field initialisation, `ConcreteMathematics` line 28) | `invariant-plane-variety`, `q-fibre-product` (or delegate from `TannakianReconstruction` with an adequacy proof) |
| `RootSystemAlgebra` | `kac-coordinates`, `grading-by-labels` |
| `MatrixLieRepresentationAlgebra` | `graded-constituents` |
| `SpinGeometryAlgebra` | `fold-fibre-spin-lift` |
| `LocalBRSTCohomologyAlgebra` | `anomaly-descent` |
| `FiniteDiracModuliAlgebra` | constructor input |

`ExceptionalLieRepresentationAlgebra` and `EquivariantIndexAlgebra` keep their S99 ops and delegate where appropriate.

### Layer 2 — Concrete builder / registered operations

- **Registrar.** CCDR-specific operations are registered by a new `CCDRFinitePathSession100Operations.register(this, math)`. Call it from `CCDRFinitePathAlgebra` immediately after the S99 registration (`session99=CCDRFinitePathSession99Operations.register(this,math);`).
- **Result records carry:**
  - certificate;
  - hypotheses with their check results;
  - provenance class with quote IDs;
  - kernel- or content-independence flag (Rule 184);
  - terminal status;
  - op ID, run ID and result hash.
- **Results may not be:**
  - `Object`;
  - an untyped map;
  - a stringly-typed boolean;
  - a status string used as the primary result.
- Production ops consume typed carriers; no fixed sample points inside production ops (C29).
- No second path engine, hidden registry or side-channel store.

### Layer 3 — MathTool

- Every new op and registration must be discoverable and executable by MathTool. Use `math.flow(...).performAlgebraTransfer("CCDRFinitePath.<operation>")`, or the exact equivalent for algebra-level ops.
- Errors are typed, deterministic and fail-closed.
- `NOT_IMPLEMENTED` ≠ `NOT_DEFINED` ≠ `UNDERDETERMINED`.

### Layer 4 — Typed flow

**Graph wiring.** Add every new operation to the typed graph (`session100-typed-graph.tsv`) with real upstream and downstream types. New edges:

- **Selection and reset:**
  - `fold-occupancy-tensor → fold-selection-subspace → fold-metric-reset → fold-reset-map`;
  - `fold-selection-subspace → fold-selection-codimension → fold-hard-core-test`.
- **Cascade:**
  - `fold-product-region → cascade-capacity-ratio → cascade-timing-branch → cascade-burst → cascade-endpoint`;
  - `cascade-burst → cascade-direct-vs-burst → fold-hard-core-test`.
- **Q and A3:**
  - `q-invariant-plane-variety → q-fibre-product → q-descent-determined → a3-native-fold-q-selector`;
  - `fold-selection-subspace → a3-native-fold-q-selector`.
- **E8 and chiral:**
  - `e8-kac-scan → e8-graded-constituents → e8-graded-anomaly → sm-anomaly-derived`;
  - `fold-kk-action-criterion → fold-equivariant-dirac`.

**Required graph rejections.** The graph must reject:

- selection from the diagonal of a non-eigenframe;
- a numeric eigen-multiplicity;
- `q_sat` computed from `U`;
- an OT4 result on non-uniform input;
- an isoperimetric rule labelled equivalent to occupancy;
- `χ⁺` from the fixture content law;
- a numeric `f`;
- a burst stored as an event rank;
- an event without producing reset/capacity op IDs;
- compression without the H-hom flag;
- the PROJECTOR completion used silently;
- a Q plane not produced by the variety / fibre-product ops;
- a Kac grading labelled NATIVE without carrier induction;
- a multiplicity labelled as a family count;
- a quote-criterion result altering an adoption status;
- a comparator in STRICT;
- a gate input without producing op ID, run ID and hash.

## 6.2 Explicit repository reuse map

Re-verify each item on the live branch before coding.

| Existing component | S100 treatment |
|---|---|
| `ConstrainedEvolutionEventAlgebra` (49 lines, 17 ops) | Add the op groups of §6.1. Keep the S99 op IDs. |
| `ConstrainedEvolutionSystem` / `ConstrainedEvolutionTheory` / `FoldEventTheory` / `EventResults` | Extend with occupancy, selection, first-hit and metric-reset records. E29 repair in `ConstrainedEvolutionTheory` (l.199 path). |
| `BianchiCosmology` | GR_BULK flows for the first hit and the delayed branch; comparator only. |
| `CascadeRecurrence`, `fold-cascade-dynamics`, `fold-avalanche` | Become wrappers over `CompactificationCascadeAlgebra`. The AD-205 hash is preserved. |
| `CompactificationRankTheory`, `KaluzaKleinReduction` | Reuse the KK map, the direct-vs-sequential identity and `G_{k−1}` relations. |
| `MatrixSpectralOperations`, `OperatorEvolutionAlgebra` | Exact spectra and multiplicities for `SymmetricTensorSelection`. |
| `PolynomialIdealCertificates` | Constraint transport after metric projection. |
| `QDescentTheory`, `TannakianReconstructionAlgebra`, `FiniteCategoryAlgebra` | Invariant-plane varieties and fibre products (QD1). |
| `E8SubsystemClassification`, `ExceptionalLieRepresentationAlgebra`, `RootSystemAlgebra`, `MatrixLieRepresentationAlgebra` | Kac scan; S99 classification kept as regression. |
| `ChiralSectorTheory`, `EquivariantIndexAlgebra`, `SpinGeometryAlgebra`, `LocalBRSTCohomologyAlgebra` | KA1, spin lifts on the reset fibre, anomaly descent. |
| `A3SpectralBridge`, `SpectralTripleDeformationAlgebra`, `FiniteDiracModuliAlgebra` | Extend the existing A3 selection ops to the selector theorem; constructor rerun; J/γ/D checks. |
| Existing P7 local algebra, gauge algebra, 16-Weyl-charge table, STRICT Lorentz restriction | Typed into `LocalCarrierAtlas`; provenance audit; five-way fermionic record. Locate each on the live branch first. |
| `Session99Integration`, `Session99Pipeline`, `Session99TypedGraph`, `SST99Inputs` | Regression wrappers; `SST100Inputs` is new. |
| `CCDRFinitePathSession99Operations` | Keep the IDs. `fold-kk-action`, `fold-directional-saturation`, `fold-reset-map` and `fold-compactification-amount` gain S100 fields additively. |

**Existing op IDs to audit and reuse.**
- **S99 registrar ops:**
  - **Event:** `fold-event-system`, `fold-event-theorem`, `fold-gauge-reduced-spectrum`, `fold-kinetic-metric`, `fold-event-genericity`, `fold-tie-orbit`, `fold-no-map`, `fold-compactification-amount`, `fold-directional-saturation`, `fold-spatial-fibration`, `fold-reset-map`, `fold-retrigger`.
  - **Comparator and cascade:** `fold-gr-comparator`, `fold-cascade-dynamics`.
  - **Q:** `q-local-fibre`, `q-plane-transport`, `q-overlap-intertwiner`, `q-cocycle`, `q-global-descent`.
  - **A3 / spectral:** `a3-*`.
  - **E8:** `e8-subsystem-parametrisation`, `e8-vinberg-closure`, `e8-graded-chirality`.
  - **Chiral:** `fold-kk-action`, `fold-spin-lift`, `fold-equivariant-dirac`, `fold-torus-gauge-index`.
  - **Gates:** `sst99-*`.
- **S98 / S97 / S96 ops.** All of them; the S50 ops are never a direction source.

If an equivalent op exists, extend it; do not duplicate it under a new name.

## 6.3 Required S100 operation families

1. **Selection:** `fold-occupancy-tensor`, `fold-selection-subspace`, `fold-selection-codimension`, `fold-selection-rules`, `fold-hard-core-test`, `fold-compactification-amount` (v2), `fold-product-region`.
2. **Cascade:** `cascade-capacity-ratio`, `cascade-timing-branch`, `cascade-burst`, `cascade-endpoint`, `cascade-direct-vs-burst`, `cascade-history`.
3. **Reset/first hit:** `fold-metric-reset`, `fold-first-hit`, `fold-trigger-reached`; `fold-variational-stability` only if created.
4. **P7 descent / Q / A3:** `p7-local-atlas`, `p7-path-independence`, `p7-descent`, `q-invariant-plane-variety`, `q-extension`, `q-fibre-product`, `q-descent-determined`, `a3-selector-theorem`.
5. **E8:** `e8-kac-scan`, `e8-graded-constituents`, `e8-graded-anomaly`.
6. **Chiral / fermionic:** `fold-kk-action-criterion`, `fold-fibre-spin-lift`, `fold-burst-index`, `p7-fermionic-realization`, `p7-lorentz-compatibility`.
7. **Integration:** `sst100-inputs`, `sst100-arrow-certificate`, `sst100-gate`, `sst100-fixture-gate`. These do verdict orchestration only.

These IDs do not license placeholder methods. Every op has:

- a valid domain predicate;
- typed input and output;
- an exact law;
- at least one positive test and one negative test;
- task-specific evidence (Rule 181).

## 6.4 Required code-change sequence

1. `SymmetricTensorSelection` and `SpatialFibrationTheory`, with unit tests.
2. CEEA op groups (DirectionalSaturation, SpatialFibration, then FirstHit, ResetMap, ConstraintPreservation), each with laws and tests.
3. `CascadeHistory` carrier and `CompactificationCascadeAlgebra`; `ConcreteMathematics` field; MathTool discovery test.
4. Vertical slices: I1 (uniform box), I3 (symbolic content), then the cascade slice.
5. Conditional variational algebra decision (T8131).
6. Typed result records; `CCDRFinitePathSession100Operations`; the call from `CCDRFinitePathAlgebra`.
7. Repairs E29, E31 and E32 in place, each with a regression test.
8. Typed graph resource diff.
9. `FiniteCategoryAlgebra` initialisation fix; `LocalCarrierAtlas` and `EquivariantLocalCarrierDescentAlgebra`; the A3 selector-theorem extension; the fermionic five-way ops.
10. Extensions (E33) in Blocks E, F and G, each with a CCDR-carrier slice.
11. Independent Python verification: no session Java imports and no Java-generated expectations.
12. Coverage shards/index (concept count must not regress) and verifier assertions.
13. Maven offline from the module root on the FINAL tree.

## 6.5 Concrete typed result requirements

**Selection:**
- `OccupancyTensorResult`: content-model ref, kernel status, `U`, branch, trace identity check, provenance with quotes.
- `SelectionSubspaceResult`: `λ_min`, `E_min` basis, `q_sel`, multiplicity certificate (characteristic polynomial, gcd), frame used.
- `SelectionCodimensionResult`: stratum, codimension (general/diagonal), isotropy group, flow-invariance status.
- `SelectionRuleComparison`: per rule (occupancy, capacity, isoperimetric with exponent reading) the selected set; agreement flags; witness.

**Cascade:**
- `ProductRegionResult` / `CapacityRatioResult`: `V′`, `ℓ`, `A(∂V′)`, `Vol(V′)`, `φ`, ratio, KK premise flag.
- `TimingBranchResult`: `f` (symbolic, typed components), `φ`, branch, inequality certificate.
- `BurstResult` / `CascadeHistory`: events, bursts, `q_burst`, `N_events`, `q_eff`, folded/retained subspaces, H-hom flag, endpoint status.

**Reset and hard core:**
- `MetricResetResult`: completion (SINGLE/PROJECTOR), `Π`, fibre rank, constraint transport, content status ABSENT.
- `HardCoreTestResult`: record type (§3.4), branch, evidence refs.

**Q, E8 and quotes:**
- `InvariantPlaneVariety` / `QFibreProductResult`: equations, dimension, points, outcome class.
- `KacGradingResult`: Kac vector, order, primitive flag, `G_0`, pieces, constituents, self-conjugacy, anomalies, NATIVE-INDUCED/SCAN.
- `QuoteCriterionResult`: claims, line hashes, criterion, verdict; adoption unchanged.

**P7:**
- `LocalCarrierAtlas`: complexes, components, fibres, local data and transporters with provenance.
- `QExtensionResult`: per vertex DETERMINED / MODULI / UNDERDETERMINED.
- `PathIndependenceResult`: all path pairs, holonomy.
- `DescentResult`: existence, uniqueness, obstruction witness.
- `A3SelectorTheoremResult`: candidate, the four conditions with certificates, verdict.
- `FermionicRealizationResult`: five components, each with certificate and provenance.

**Integration:**
- `SST100Inputs` / `SST100Result`: per field the producing op ID, run ID, hashes and provenance; 13 arrows; STRICT/SPLIT_ALL terminals.

## 6.6 Prohibited implementation shortcuts

**Architecture:**

- No second engine, wrapper-only algebra, shadow registry or docs-only pseudo-code.
- No algebra placed anywhere other than a `ConcreteAlgebra` subclass instantiated in `ConcreteMathematics`.
- No `a -> true` predicates.
- No direct production calls bypassing MathTool and the typed graph.
- No fixture point inside a production op.
- No declared enum value without an implementation or a typed `NOT_IMPLEMENTED`.

**Selection and reset:**

- No selection from a non-eigenframe diagonal.
- No numeric multiplicity.
- No `χ_a` fabricated from `U` (AD-213).
- No kernel, content distribution or `c_g` value inserted.
- No PROJECTOR completion used silently.
- No `q = 1` written into the reset.

**Cascade:**

- No numeric `f`.
- No fixture content law deciding timing.
- No burst recorded as one event.
- No compression without H-hom.
- No endpoint stop asserted without a derivation.

**Q, E8 and chiral:**

- **Q / P7:**
  - no assigned Q plane, edge or fermion datum;
  - no descent without a fibre-product certificate;
  - no sampled path independence;
  - no hidden transport assumption;
  - no invariant used as an A3 selector;
  - no star index.
- **Fermionic:**
  - no gauge table or dimension match accepted as a fermionic carrier;
  - no chirality read from the gauge table;
  - no Lorentz compatibility asserted without an explicit action.
- **E8:**
  - no Kac grading promoted to NATIVE without carrier induction;
  - no family number read off a multiplicity;
  - no SM subgroup, hypercharge or representation inserted.
- **Chiral:**
  - no adoption change from a quote-criterion evaluation;
  - no chirality from a flat torus;
  - no orbifold, fixed point or boundary condition inserted.

**Governance:** no change to premise status or AD adoption without explicit authorisation.

## 6.7 Acceptance tests for the architecture

**Per family.** At least one end-to-end test per §6.3 family (7 families), per CEEA op group (5), for `CompactificationCascadeAlgebra`, for `EquivariantLocalCarrierDescentAlgebra`, and per completed E33 extension. Each must:

1. instantiate the production `ConcreteMathematics`/MathTool wiring;
2. discover the op;
3. invoke it through `math.flow(...).performAlgebraTransfer(...)` or the exact equivalent;
4. pass through the public typed graph;
5. obtain the typed result with its provenance;
6. match an independent exact computation;
7. fail with the expected typed error/status on invalid input.

**Vertical-slice requirement.** Slices for the op groups run on I1 (uniform box) **and** I3 (CCDR, symbolic content). The cascade slice runs I1 → burst → endpoint.

**Extra tests:**

- `CompactificationCascadeAlgebra` and `EquivariantLocalCarrierDescentAlgebra` appear in `ConcreteMathematics.values` and in MathTool discovery.
- The descent algebra runs on the actual P7 atlas (16 complexes / 17 components / 13 fibres), not a toy.
- `FiniteCategoryAlgebra` initialisation is fixed and regression-tested.
- The S100 gate inputs all carry producing op IDs, run ID and hashes.
- Neither the fixture gate nor a comparator can close an arrow.
- The SF1 and CD1 witnesses are recomputed by production ops and match the preregistration.
- The evidence-granularity scan passes (E34).
- Coverage concept count ≥ 5507.
- The regenerated inventory is well-formed.

A unit test calling a builder directly is not sufficient.

**The verifier fails if:**

- an op group, `CompactificationCascadeAlgebra` or `EquivariantLocalCarrierDescentAlgebra` is missing;
- the S100 registrar is omitted;
- an op is unreachable from MathTool/typed flow;
- any new predicate is trivially true;
- the gate references a fixture or a comparator;
- a production op contains a witness constant.

---

# 7. VERIFICATION, GOVERNANCE, AND RELEASE

## 7.1 Required verification

1. **Maven.**
   - Focused tests for every touched algebra, op group, registrar, typed graph and adapter.
   - Regression chunks s99, s98, s97, s96, s95, s94, s88_93, s80_86, s70_79.
   - **All on the S100-FINAL source tree**, offline from the module root, with the tree SHA recorded.
   - The `all1880` NPE is classified, not masked.
2. **Independent Python checker (`check_independent100.py`).** No session imports and no Java-generated expectations. It must cover:
   - OT1 trace and frame identities; OT2 inequality and equality cases;
   - codimension counts (n = 3..10, q = 1..n); OT4 integral;
   - the SF1 witness and slab limit;
   - product-area identity; `61/31`; trichotomy; compression lemma; burst order and endpoint condition;
   - NR1 ranks;
   - invariant-plane varieties and fibre products;
   - Kac enumeration counts, `G_0` dimensions and `Σ dim g_j = 248`;
   - the KA1 quote hashes;
   - P7 extension, path and descent results; the A3 conditions; the fermionic Z2/Clifford, Lorentz commutation and J/γ/D sign checks;
   - the S99 R-checks carried.
3. **`verify_session100.py`.** At least 130 environment-independent checks, including:
   - Rule 182–196 and C40–C52 positive/negative scans;
   - the §6.7 scans.

   It runs on the bundle **and** on the public tree, and lists the checks that need git history. State the exact counts.
4. **Mutation suite.** At least 80 mutants, covering the Block B/C/D/E/F/G mutant lists plus:
   - drop a CEEA op group;
   - trivially true predicate;
   - omit `CompactificationCascadeAlgebra` or `EquivariantLocalCarrierDescentAlgebra` from `ConcreteMathematics`;
   - omit the S100 registrar;
   - bypass MathTool;
   - witness constant inside a production op;
   - shared generic evidence;
   - Maven on a non-FINAL tree;
   - cite a ref absent from the bundle;
   - coverage concept count regressed;
   - tracked file ≥ 20 MiB.
5. **CI status.** Report `CI_NOT_RUN` unless CI actually ran.
6. **Release fixpoint.** The committed tree must equal a freshly regenerated tree. `reproduce100.sh` must succeed from a fresh clone of `session100.bundle`.

## 7.2 Public-tree and archive rules

- **Size.** No file may exceed 20 MiB. `mathematics-coverage.json` stays untracked; the shards are authoritative.
- **Bundle.** It contains refs session80–86, 88–100, `session97-wip`, and every ref cited by the release, handoff or verifier. Session87 is void (AD-86).
- **Public delta.** It is generated against the actual live head. Its dry-run equals FINAL, **including coverage shards and modes**.
- **CONTENT and WEB_UPLOAD profiles** check:
  - `docs/prompts/` (S93–S100);
  - `docs/audit/inputs/` (S90–S99);
  - the S97/S98/S99/S100 `docs/audit/*` and `evidence/**`;
  - `SST96_*`, `SST98_GATES.md`, `SST99_GATES.md`;
  - all coverage shards **with hashes**;
  - `.gitattributes` and `.gitignore`;
  - absence of `pax_global_header` and of a tracked monolith;
  - file modes.
- **Upload route.**
  - `git push` is primary.
  - A web upload needs a per-path WEB_UPLOAD_FIXUP, including directory creation, deletions, mode restoration and **"do not upload a local mathematics-coverage.json or older shards"**.
  - The public tree has missed paths for eight sessions running.
- **Hashes.** Record full SHA-256 for: prompt, report, handoff, audit inputs, shards, verifier, checker, archive, bundle and release manifest.

## 7.3 Required deliverables

- **Inputs:**
  - `docs/prompts/SESSION100_PROMPT_T8061-T8230.md`;
  - `docs/audit/inputs/Session99_audit.md`.
- **Release:**
  - `SESSION100_REPORT_T8061_PLUS.md`, `SESSION100_HANDOFF.md`, `RELEASE_S100.json`, `session100.bundle`;
  - `PUBLIC_DELTA_S100.zip`, `WEB_UPLOAD_FIXUP_S100.md`.
- **Documents:**
  - `ARCHITECTURE_INVENTORY_S100.md`, `CORRECTIONS_S100.md`;
  - `FOLD_EVENT_THEOREM_S100.md` (OT1–OT4, SF1, NR1, E1–E6, hard-core test, q table v2);
  - `CASCADE_S100.md` (CD1–CD4);
  - `P7_DESCENT_A3_S100.md`, `FERMIONIC_REALIZATION_S100.md`, `E8_KAC_SCAN_S100.md`, `CHIRAL_SECTOR_S100.md`;
  - `NEW_ALGEBRA_S100.md` (op groups, `CompactificationCascadeAlgebra`, `EquivariantLocalCarrierDescentAlgebra`, conditional algebra decision, E33 completion);
  - `SST100_GATES.md`.
- **Tools:**
  - `tools/session100/reproduce100.sh`, `verify_session100.py`, `check_independent100.py`, `check_public_tree100.py`;
  - mutation report;
  - Maven chunk reports with tree SHA.
- **Records:**
  - updated coverage shards and index;
  - complete ledger;
  - dependency diagram;
  - STRICT/SPLIT_ALL gates;
  - provenance matrix.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

1. **Task accounting.** Exactly 170 tasks T8061–T8230, contiguous, with one verdict each; every ★ task terminal; zero unclassified.
2. **S99 inputs.** S99 inputs are verified and the S99 reproduction recorded, including the public-tree verifier delta (214/218) with its reasons.
3. **Preregistration.** PREREG precedes all production FLOW commits. Budgets are unchanged (E8 4000; Kac ≤ 3285).
4. **Occupancy and selection.**
   - OT1–OT4 are proved with provenance and kernel-independence flags.
   - `q_sel` is certified exactly on I1 and I3.
   - SF1 is proved with an exact witness, and AD-219 is recorded.
5. **Capacity drop and burst.**
   - CD1–CD3 are proved under their stated premises; 61/31 is reproduced by the production op.
   - CD4 is classified.
   - `HardCoreTestResult` is issued per branch.
6. **Compactification amount.** The q table v2 (D = 5..11 × branches) is issued with all eight quantities separate.
7. **Reset and first hit.**
   - NR1 is implemented with both completions; `q_event^native` status is per AD-214.
   - E29 is repaired; E1/E2 are re-issued.
8. **New algebras.**
   - `CompactificationCascadeAlgebra` is complete with laws, MathTool discovery and a vertical slice.
   - The CEEA op groups are complete.
   - The conditional variational algebra is created or `NOT_CREATED` with a written proof.
9. **P7.**
   - Descent algebra complete; extension uniqueness and all-path independence computed; QD1 and global descent have an outcome class and certificate (or an obstruction witness).
   - The A3 selector theorem is evaluated on all four conditions.
   - The fermionic five-way record is issued with per-component certificates.
10. **E8 Kac scan.** The scan is complete to order 16 within budget, with NATIVE-INDUCED/SCAN labels and the multiplicity firewall respected.
11. **KK action.** The KA1 verdict is recorded; adoption is unchanged.
12. **E33 extensions.** Each is completed with a CCDR slice or has a written negative proof.
13. **Integration.** The SST-100 gate consumes only same-run typed results; fixtures and comparators are separated.
14. **Verification.**
    - Maven (FINAL), verifier (bundle and public), checker, mutants, regressions, coverage (no regression) and profiles all have exact outcomes.
    - `CI_NOT_RUN` unless observed.
    - The fixpoint is proven.
    - The bundle includes every cited ref.
15. **Governance.** STRICT governs; SPLIT_ALL is separate; no adoption; AD-97 NOT YET.
16. **Hash consistency.** FINAL, the release JSON, bundle, delta, handoff and the T8231 pointer are consistent.

Any breach fails acceptance.

**Acceptable outcomes:**
- `SELECTION_RULES_DISTINCT`;
- `GLUING_ABSENT`, A3 `TARGET_SHAPED`, `BOSONIC_DIMENSION_MATCH_ONLY`, `LORENTZ_BLOCKED`, `SEARCH_INCOMPLETE`;
- `HARD_CORE_TENSION`, `HARD_CORE_INDISTINGUISHABLE`;
- `BURST_ENDPOINT_TENSION`;
- `Q_DESCENT_OBSTRUCTED`;
- `CRITERION_NOT_MET`;
- `E8_KAC_SCAN_NO_CHIRAL_NATIVE`;
- an unchanged SM terminal.

**Not acceptable:** fabricated kernels, content distributions, f values, update laws, planes, Q values, transport rules, selectors, fermionic carriers, actions, gradings or chiral spectra.

---

# 9. FINAL RESPONSE FORMAT

1. **Preflight and S99:** live head, bundle, inputs, reproduction, hygiene merge, Maven, the public-tree verifier delta.
2. **AD/rulebook:** AD-212–223; Rules 182–196; C40–C52.
3. **Architecture:** CEEA op groups, `CompactificationCascadeAlgebra`, `EquivariantLocalCarrierDescentAlgebra`, conditional variational algebra decision, E33 completion, wiring, slices, tests.
4. **Occupancy and selection:** OT1–OT4, SF1, kernel independence, E3 reclassification.
5. **How many at once:** the q table v2; per-event (`q_sel`, `q_event`) vs per-instant (`q_burst`) answers; the hard-core test.
6. **When:** CD1–CD4, trichotomy, burst theorem, endpoint tension, delayed branch.
7. **Reset/first hit:** NR1, E29 repair, E1/E2, RVM search, no-map update.
8. **P7:** atlas, extension uniqueness, path independence, Q gluing / descent / obstruction, A3 selector theorem (four conditions).
9. **E8 Kac scan:** counts, chiral candidates, anomaly-free list, multiplicity table (firewalled), SM chain.
10. **Chiral and fermionic sector:** KA1 verdict, the five-way fermionic record (gauge, carrier, Lorentz, chirality, J/γ/D), fermionic descent, spin lifts, index along bursts, anomalies.
11. **Integration / SST-100:** 13 arrows, STRICT, SPLIT_ALL, common origin, diagram.
12. **Code architecture:** classes, registrar, typed results, graph diff, repairs, acceptance tests.
13. **Verification/release:** Maven (tree SHA), verifier (bundle and public), checker, mutants, CI, fixpoint, archive, bundle, delta, profiles, SHAs.
14. **All 170 task verdicts,** each with status, provenance, dependency and task-specific evidence pointer.
15. **Remaining author questions:** AD-224 onward only, each with a default.
16. **Next pointer:** T8231.

## 9.1 Handoff first-line rule

The handoff states the exact verified release state.

- It may say `session100.bundle VERIFIED` only after verification.
- It names:
  - the actual live public head;
  - the final commit;
  - every missing or upload-fixup path.
- Every script and ref it cites must exist in FINAL and the bundle.
- Never copy a previous session's SHA. Never claim a push or upload succeeded without observing it.

**END OF SESSION 100 PROMPT — T8061–T8230 (EXACTLY 170 TASKS).**
