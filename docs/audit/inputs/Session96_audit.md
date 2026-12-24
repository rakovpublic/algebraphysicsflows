# Session 96 audit (T7381–T7550)

**Audited:** S96-FINAL `388a89f0fd98c96a3d5cbf55e5d64b3bfadae069` (tree `6f7b32e1…`) from `session96.bundle`, against the live public head `9dfcbf5a8fb8f1ddb8fdd6ca8926a23af9f43a7f`.
**Verdict:** the mathematics is substantially sound and honestly labelled. Terminal `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` (STRICT and SPLIT_ALL) is justified. There are four defect classes:
1. Architecture: partial conformance with corrected-prompt §6.
2. Public-tree omissions: the 5th consecutive session with the same omissions.
3. A missing reproduction script.
4. Two mislabelled verdicts.

None changes a terminal.

## 1. Reproduction

| Check | Reported | Reproduced here |
|---|---|---|
| `git bundle verify` + release chain MERGE→PREREG→FLOW→FLOW2→RESULTS→VERIFY→FINAL | OK | OK (FLOW2 is a label-only change, disclosed) |
| `verify_session96.py` | 152/152, mutants 74/74 | 152/152, 74/74; Rules 136–146 tested ±11 |
| `check_independent96.py` | 25/25 | 25/25 |
| `rule121_scan` | 0 | 0 |
| Maven focused `Session96CriticalDerivationTest` | 11/0 (535 s) | `Session96CriticalDerivationTest` 9/0, BUILD SUCCESS (§6) |
| `tools/session96/reproduce96.sh` (cited in handoff) | — | **absent from the tree** |
| PREREG | not blind (disclosed) | confirmed: no `src/main` change in PREREG |

## 2. Public tree (live head `9dfcbf5a`, "upd")

The content equals S96-FINAL except for these problems.

Missing:
- `.gitattributes`;
- `docs/audit/SST96_LAYERED_STRUCTURAL_THEOREM.md` (new in S96);
- `docs/audit/inputs/Session92_audit.md` and `Session93_audit.md`;
- `docs/prompts/SESSION93_PROMPT_T6871-T7040.md` and `SESSION94_PROMPT_T7041-T7210.md`;
- the 7 `mathematics-coverage/` shards.

Defective:
- `.gitignore` is stale;
- `mathematics-coverage.json` is tracked;
- `pax_global_header` is present;
- 102 files have changed modes.

`PUBLIC_FIX_S95` was not applied. `PUBLIC_FIX_S96_missing_paths.zip` (in this folder) is built byte-identically from S96-FINAL by `git archive`. The S97 prompt makes the two-parent merge mandatory (T7554).

## 3. Architecture vs corrected-prompt §6 (partial conformance)

Present:
- the registrar is in `CCDRFinitePathAlgebra` (line 760);
- the 26 operations are in the catalogue and coverage;
- the MathTool route is `performAlgebraTransfer`;
- the test uses flow calls (33), with no direct builder calls.

Deviations:
1. **20 of the 26 operations are session-suffixed `Vec(Q) → Mat(Q)` row tables.** These are `fold-*-96`, `q-*-96`, `a3-kempf-96`, `comparator-*-96`, `fold-chirality-96`, `e8-*` and `provenance/gate/diagram/export-96`. None of the §6.5 typed results exists (`QGeneratorResult`, `KempfFiltrationResult`, `ComparatorResult`, `FoldChiralityResult`, `E8SupportResult`, …).
2. **The domain predicates are `x -> true`** for both typed carriers, `OccupancyTensor` and `FoldDirection`.
3. **Domain mathematics sits in `Session96{Base,Fold,Q,Kempf,Comparator,Chirality,E8,Terminal,Export}.java` static helpers.** The reuse-map algebras (GraphHolonomyStar, ReductiveIncidenceInvariant, Tannakian, SpinGeometry, CliffordSpinorModule) are unchanged.
4. **There is no typed-graph or scenario-matrix change** (only `concrete-catalog.tsv` +26), and the test has 0 typed-graph references.
5. **The existing operations `compactification-selection-tensor` and `op19-occupancy-isoperimetry` were not audited or reused.**
   - `compactification-selection-tensor` (S50 T1165) is the Bianchi-I tidal tensor `E_i = −(dH_i+H_i²)`, with selection by min `uᵀSu`, CONDITIONAL on an anisotropic seed.
   - `op19-occupancy-isoperimetry` (S50 T1166) gives the GR response `−(D−3)/(D−2)κ` and carries the flag "OP19 sign not derived from GR".
   - These are the repository's only dynamics-level fold-selection results. They bear directly on `UPDATE_LAW_ABSENT`.
6. **The report calls `CCDRFinitePathAlgebra` "Layer 1 Algebra"**; it is only the registrar.

The S96 prompt (corrected) required all four layers, so this is a compliance gap, not a mathematical error. AD-185 and Rule 157 make remediation binding in S97 (T7561, T7711–T7713).

## 4. Mathematical findings

| # | Item | Finding |
|---|---|---|
| M1 | T7440 "one dimension at a time" | True **by construction** of the implemented quotient. It is not evidence about the physical process. Relabel `BY_CONSTRUCTION` (Rule 152). |
| M2 | T7432 `[χ] = L⁻¹` (k-dim region) | χ is not dimensionless in S96's reading. The source mixes an entropy/area reading (dimensionless with a (k−1)-region and boundary `A_{k−2}`) with a mass/hoop reading (`G_k M/R^{k−3}`). `[c_W]` is L³ vs L² by reading. This is a sharper form of Bottleneck A (AD-182). |
| M3 | Re-trigger notation | The code is correct: `(1−f)·γ_k·r_a` with `r_a = A_pre/A_post` (one γ). Writing `(1−f)γ_k χ'/χ` with `χ'/χ` already containing γ double-counts it. Notation only. |
| M4 | Corrected quotient `γ_k(l_a + 1/Σ'_a) = γ_k l_a Σ/Σ'_a` | Verified algebraically. The shortened form fails 9/16, as reported. |
| M5 | Direct vs sequential (T7446) | Final region equality is immediate for boxes. The process content is the residue bookkeeping: `(1−f)` once vs `(1−f)^q`. Intermediate legality (`χ^{(j)} ≥ 1`) also matters. S96 tested only order-vs-order, not direct-vs-sequential with residue. Both are now S97 tests (T7640–T7641). |
| M6 | Kempf 13/64 | The single-weight criterion is valid where it applies, but scope is incomplete. An exact finite route exists through two steps: Mumford's subspace criterion with a supermodular reduction, then HN = Kempf (Zamora 2014). The latter applies only after proving the model equivalent (AD-184). |
| M7 | T7491 (2,3) selector | It is correctly flagged as target-shaped, and that should stay. |
| M8 | E8 107/107 "generic nilpotent carrier data" | These are carrier *data*, not carriers. Completeness and local flatness are absent, as reported (T7539). |
| M9 | Occupancy sign | Correct: Lorentzian `C²` is signed. The source's own frame `{e_0, …}` (§3.7.1) permits an E/B split, which yields a Bel–Robinson positive candidate. It is CONDITIONAL on `e_0` and must not replace `C²` (AD-181). |
| M10 | q_max | Nothing in S96 bears on simultaneous collapse. The source states "the k → k−1 reduction removes one spatial direction" (§3.7.1). That is a hard-core definition, not a theorem. |

## 5. AD status

**AD-173–179** were not answered by the author. The S96 defaults are applied (`DEFAULT_APPLIED`), refined by the external review:

| AD | Applied default |
|---|---|
| 173 | Three typed branches |
| 174 | No new length; `ℓ_k` comparator only |
| 175 | YES, text search, top priority |
| 176 | Investigate-only |
| 177 | All 64 + 3 |
| 178 | 107 representatives |
| 179 | NO |

**New AD-180–186** (`DEFAULT_PENDING_AUTHOR`):

| AD | Default |
|---|---|
| 180 | GR-bulk dynamics branch as SOURCE_CONDITIONAL |
| 181 | E/B split and Bel–Robinson candidate |
| 182 | Report both χ readings |
| 183 | Hard core governs; `q_eff` reported; `q > 1` ⇒ HARD_CORE_TENSION |
| 184 | Kempf via HN after model equivalence |
| 185 | Architecture remediation |
| 186 | `G_k` recurrence by text search only |

The next AD is AD-187.

## 6. Maven

Offline `mvn -o test -Dtest=Session96CriticalDerivationTest` at S96-FINAL: **9 run, 0 failures, 0 errors, BUILD SUCCESS** (266 s; full compile of 928 sources). The reported focused chunk (11/0) contains two further test classes, which were not re-run here; the regression chunks were not re-run either. CI_NOT_RUN.

## 7. Session 97 design

| Block | Tasks | Target |
|---|---|---|
| A | T7551–7565 (15) | Preflight, merge, S96 reproduction, errata E1–E6, ADs, Rules 147–157, architecture remediation plan, PREREG |
| B | T7566–7590 (25) | χ dimensional readings; three occupancy branches; Weyl E/B and super-energy; signed selectors |
| C | T7591–7620 (30) | Update-law search; audit of the S50 operations; GR-bulk branch; tidal operator; exact Bianchi-I/Kasner model; SELECTION vs DYNAMICS |
| D | T7621–7650 (30) | Four trigger theorems; rank-q quotient; event rank `q`; decisive tests 1–7; degenerate cluster `(−1/3, 2/3, 2/3)`; avalanche `q_eff`; `q_max` verdict |
| E | T7651–7670 (20) | Q descent via Kato transport, holonomy and cocycle; inter-component investigation |
| F | T7671–7690 (20) | Mumford certificates, reduction lemma, HN = Kempf on all 64 + 3, A3 status |
| G | T7691–7702 (12) | Vinberg carriers on the 107 representatives |
| H | T7703–7720 (18) | Integration, SST-97, architecture acceptance, verification, release |

Next pointer: T7721.
