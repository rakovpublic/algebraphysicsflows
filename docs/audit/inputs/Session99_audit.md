# Session 99 audit (T7891–T8060) and Session 100 design

**Audited:** S99 release (`session99.bundle`, FINAL `e588deb5`) and the live public head `fa02f96d` ("upd", 21 Dec 2026 14:16 +0200).
**Date:** 21 December 2026.

## 1. Verdict

S99 is **reproducible and honestly typed at the code level**.

- **Ledger:**

  | PROVEN | CONDITIONAL | NOT_DERIVED | PATH_DEPENDENT_OR_NO_GO | UNDERDETERMINED |
  |---|---|---|---|---|
  | 105 | 30 | 30 | 3 | 2 |

- **Gates:** STRICT 0/10, SPLIT_ALL 1/10.
- **SM terminal:** unchanged (`COMMON_ORIGIN_NOT_DERIVED`).

Its main mathematical shortfall is a **misclassification**. S99 typed the directional object `DIRECTIONAL_SATURATION_DATA_ABSENT`, yet the source's own §3.7.2 formulas already define a symmetric tensor. From that tensor the selection subspace, the event multiplicity and its genericity follow without any kernel choice (E30). This, plus a capacity-drop identity hidden inside S99's `61/31` result (E31), is the basis of the S100 design.

The public tree is still not the release (E36, eighth consecutive session).

## 2. Reproduction

| Check | Result |
|---|---|
| `session99.bundle` | sha256 `119da6fbd278cc3572ba8ff0e256c8b8a9e693aa50a38e32d8da0a4d52255121`; `git bundle verify` OK |
| Release chain | MERGE `fde22ca4` → PREREG `ac472477` → FLOW `80e597d8` → FLOW-FIX `63e3d4a3` → RESULTS `224260f9` → VERIFY `8f7dbe66` → FINAL `e588deb5` (tree `974124fa`) |
| groupimp tree | `0ac95497` on FINAL **and** on the public head (identical) |
| `check_independent99.py` (public tree) | 117/117 |
| `verify_session99.py` (public tree) | **214/218**, mutants 76/76. The 4 failures are public-tree artefacts: `GIT.prereg_before_flow`, `GIT.merge_before_prereg` (history flattened), `FILES.no_20MiB` (tracked `mathematics-coverage.json`, 24,717,340 B), `DOC.SST99_GATES.md` (missing) |
| Maven `Session99CriticalDerivationTest` (offline, public groupimp tree) | 23/23 pass |
| Maven per release report | focused 25/0; s98–s94 pass; s88_93 42/0; s80_86 57/0; s70_79 69/0; `all1880` 1 known NPE (`ConcreteAlgebrasTest:524`) |

## 3. Public tree (live head vs S99-FINAL)

| Category | Count | Detail |
|---|---|---|
| Missing paths | 42 | the 41 S98 paths + `docs/audit/SST99_GATES.md` |
| Content regressions | 8 | `.gitignore`, `docs/CROSS_DOMAIN_OPERATION_CATALOG.md`, `docs/MATHEMATICS_COVERAGE.md`, coverage shards `concepts-02..05.json` and `index.json` (concept_count 5507 → 5423; sst99 ops absent) |
| Extra tracked files | 2 | `mathematics-coverage.json` (24.7 MiB > 20 MiB), `pax_global_header` |
| Mode losses | 118 | 100755 → 100644 |
| History | — | S99 chain not public (single "upd" commit) |

`PUBLIC_FIX_S99_missing_paths.zip` restores all of this from the bundle: 50 files, plus a delete list, a modes list and a README.

## 4. Findings binding on S100

| ID | Finding |
|---|---|
| **E29** | **E1 is vacuous on I1.** The base point is placed on Σ (`χ(base) = 1`), and the flow finds no crossing (`ConstrainedEvolutionTheory` l.199). "Reaches Σ" holds by initial placement only, so it should be `BY_CONSTRUCTION`. |
| **E30** | **Directional object misclassified.** Q99-3.7.2a/w define `M_ab` and `U_a`. `U_ab = ∫ρ_eff M̂_ab` is a symmetric tensor, and `E_min`, `q_sel` and their genericity are kernel-independent. This is selection data, not saturation data, so AD-213 is respected. |
| **E31** | **`RETRIGGER_IMMEDIATE[61/31]` is mis-provenanced.** It is the capacity-drop identity with `f = 0`, not a fixture property: box `(1,2,3,5)`, `χ⁺ = A/(A−A_⊥) = 122/62`. |
| **E32** | **AD-217 criterion not evaluated.** `fold-kk-action` returned `NATIVE_ACTION_ABSENT` without testing Q99-3.7.1c (circle isometry along `n_k`, KK tower) against the criterion. |
| **E33** | **AD-206 extensions incomplete.** <ul><li>Q ops sit only on `TannakianReconstruction`; `FiniteCategoryAlgebra` was skipped "for field initialisation order".</li><li>`RootSystem`, `MatrixLieRepresentation`, `SpinGeometry`, `LocalBRSTCohomology` and `FiniteDiracModuli` were not extended.</li></ul> |
| **E34** | **Evidence collapse persists.** Identical status strings serve as sole evidence for T7987/T7989–T7992, T7974–T7976, T7953/T7954, T7926/T7929 and T8007/T8014/T8015. |
| **E35** | **Documentation defect.** `FOLD_EVENT_THEOREM_S99.md` H1 table duplicates the n = 3 row. |
| **E36** | **Public tree** (§3). |
| **SF1** | **Source-level finding.** The §3.7.2 bridging claim `argmin U_a = argmin I_{k−1}(fold a)` is **false** for uniform boxes (§5). |

## 5. Mathematics checked for S100 (exact unless stated)

| Item | Result |
|---|---|
| **OT1** | `tr U = Σ U_a = S_total`, so `χ_k = tr U/(A/4G_k)`: the scalar trigger is the trace of the occupancy tensor. |
| **OT2** | `min_a U_a ≥ λ_min(U)` (Rayleigh), with equality iff `e_a ∈ E_min`. Selection is the eigenspace `E_min`, and `q_sel = dim E_min`. |
| **OT3** | `codim{mult λ_min ≥ q} = q(q+1)/2 − 1` in Sym(n) (verified n = 3..7) and `q − 1` in the diagonal sector. Hence `q_sel = 1` generically; `q_sel = m` is forced only on flow-invariant isotropy strata. |
| **OT4** | Uniform box: `M̂ = diag(L_a²)/ΣL²` (second moment `diag(a²/12, …)`), so least occupancy = shortest extent. S99's declared `SHORTEST_AT_TRIGGER` follows from §3.7.2 here. |
| **SF1** | Witness `(1,1,1,3)` (≡ `(½,½,½,3/2)`), k = 5: the isoperimetric rule picks the longest axis under both exponent readings. Random disagreement (numeric witness): see table below. |
| **CD1** | `A(∂(V′×I_ℓ)) = ℓA(∂V′) + 2Vol(V′)` (verified n = 2..10). With `G_{k−1} = G_k/ℓ`: `χ⁺ = (1−f)/(1−φ)`, `φ = A_⊥/A`. Reproduces 61/31. For boxes the shortest axis maximises φ. |
| **CD2** | Immediate retrigger ⇔ `f < φ`; coincidence ⇔ `f = φ`; delayed ⇔ `f > φ`. |
| **CD3** | If `f_i < φ_i` at every stage and the content is homogeneous, compression preserves the remaining spectrum. All `D−4` rank-one events then fire at Δτ = 0. The burst carrier equals the direct `T^{D−4}` carrier, and the retained 3-space is the top-3 eigenspace. |
| **CD4** | Under CD3 the burst does not stop at d = 4 unless `f_{5→4} ≥ φ`: `BURST_ENDPOINT_TENSION`. |
| **E8 Kac** | Marks (1;2,3,4,5,6,4,2,3): cumulative 3285 coordinate vectors for m ≤ 16 (incl. non-primitive), below the 4000 cap. Per-order counts: m = 2: 3, 3: 5, 4: 10, …, 16: 902. |

SF1 random-box disagreement rates (numeric witness):

| Exponent reading | Disagreement rate |
|---|---|
| Scale-invariant | 35 % (k = 4) → 6 % (k = 11) |
| Literal `(k−2)/(k−1)` | 1–3 % |

**Consequence for the hard core.** The answer to "how many dimensions compactify at once" splits in two:

- **Per event:** `q_sel = 1` generically, but this is not a derivation of `q_source`.
- **Per instant:** up to `D − 4` in one burst whenever `f < φ`. In that branch the one-at-a-time hard core has **no carrier-level consequence** (`HARD_CORE_INDISTINGUISHABLE`). It is testable only in the delayed branch or on isotropy strata.

## 6. Author decisions recorded

**Answered by the author:**

| AD | Answer |
|---|---|
| AD-212 | YES, I3 stays ABSENT |
| AD-213 | NOT YET |
| AD-214 | NOT YET |
| AD-215 | INVESTIGATE ONLY (high P7 priority) |
| AD-216 | YES, investigate only (4000 cap) |
| AD-217 | SOURCE_CONDITIONAL |

AD-218 (architecture) adopts the recommendations:

- CEEA stays the main algebra, with five op groups;
- new `CompactificationCascadeAlgebra`;
- conditional `ConstrainedVariationalStabilityAlgebra`;
- new P7 `EquivariantLocalCarrierDescentAlgebra`;
- the A3 selector theorem is built by extending the existing selection ops.

**New defaults, pending the author:**

| AD | Default |
|---|---|
| AD-219 | least occupancy is primary (SF1) |
| AD-220 | report SINGLE and PROJECTOR completions; adopt neither |
| AD-221 | the KK relation stays SOURCE_CONDITIONAL |
| AD-222 | KK action candidate: NOT YET |
| AD-223 | record BURST_ENDPOINT_TENSION |

The next AD is AD-224.

## 7. Session 100 design (T8061–T8230, 170 tasks)

| Block | Tasks | Focus |
|---|---|---|
| A | 15 | preflight, hygiene merge, errata, ADs, Rules 182–196, locks C40–C52, preregistration |
| B | 30 | occupancy tensor, selection subspace, `q_sel`, genericity, SF1, hard-core test, CEEA op groups |
| C | 25 | capacity drop, timing trichotomy, burst theorem, endpoint, `CompactificationCascadeAlgebra` |
| D | 12 | metric-projection reset (§3.7.1b), first hit, E29 repair, native-action search, conditional variational algebra |
| E | 25 | P7 descent algebra, Q extension / path independence / gluing, A3 selector theorem (four conditions) |
| F | 18 | E8 Kac scan m ≤ 16, conjugacy, anomalies, multiplicity firewall |
| G | 20 | KA1 criterion; fermionic five-way record (gauge, carrier, Lorentz, chirality, J/γ/D); E33 completion |
| H | 25 | 13-arrow SST-100 gate, verification, release; next pointer T8231 |
