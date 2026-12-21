# Session 97 audit (T7551–T7720) — input to Session 98

**Date:** 21 December 2026
**Audited:** `session97.bundle` (sha256 `d17115055c1d0548…`), S97-FINAL `2a003d88d878afcaa3355542833d371348d65ab8` (tree `9c7c96b6…`), the S97 deliverables and the live public head `dce43eb2c248ef76117f1e3d409437dcffaf49fe`.
**Prompt used:** the author's revised S97 prompt. The copy committed in `docs/prompts/` is byte-identical (sha256 `2a52bb1903eb…`).

## 1. Verdict

S97 is a sound, honest session. Its mathematics reproduces, and its no-go and underdetermination verdicts are justified. Two defects stop it from being a clean baseline:

- **Reproducibility.** The bundle does not contain the WIP ref that the verifier checks. Five Maven regression chunks ran on a non-FINAL tree.
- **Integration.** The SST-97 gate runs on internal fixtures (`Session97Integration.standardInputs()`), not on the outputs of the registered operations. "0/9 arrows" is therefore a fixture census, not a pipeline result.

GPT's reading of S97 is correct on every point checked. Its four tracks are adopted in S98 as Tracks A–D.

## 2. Reproduction

| Check | Reported | Reproduced from bundle |
|---|---|---|
| `verify_session97.py` | 149/149 | **148/149.** The failing check is "non-blind preregistration disclosed with the WIP ref". It needs `refs/heads/session97-wip`, but that ref and commit `5196969d…` are absent from the bundle. |
| Mutants | 73/73 | 73/73 |
| Rules 147–157 | ±11 | ±11 |
| `check_independent97.py` | 48/48 | 48/48 |
| Maven (7 chunks) | 207/0 | Not re-run. Per `MAVEN_S97.md`, s95, s94, s88_93, s80_86 and s70_79 ran on the WIP-4 tree; only focused and s96 ran on FLOW. |
| Prompt in repo | — | Identical to the author's revised S97 prompt. |

## 3. Code and architecture findings

1. **E18.** `docs/audit/ARCHITECTURE_INVENTORY_S97.md` is malformed: the component table has one row per character of a string.
2. **E19.** `CCDRFinitePathSession97Operations` lines 83–84 make `sst97-arrow-certificate` and `sst97-gate` call `Session97Integration.standardInputs()`. That method hard-builds sample inputs, for example Kasner `p = (−2/7, 3/7, 6/7)`. No registered operation's output reaches the gate.
3. **E20.** `FoldEventRankAnalysis.avalanche` (`mathematics/topology`) has three built-in simplifications:
   - it uses one `(χ₀, f, γ)` fixture for every stage;
   - it assumes immediate re-triggering;
   - it picks the shortest remaining extent at each stage, which is an undeclared selection rule.
4. **E21.** The WIP ref is missing from the bundle, and the Maven regression chunks ran on the WIP-4 tree (see §2).
5. **The four proposed algebras do not yet exist.** No `EquivariantBifurcation*`, `SpectralTripleDeformation*`, `ExceptionalLieRepresentation*` or `EquivariantIndex*` classes are present. GPT's limitation claims are confirmed:
   - `RootSystemAlgebra` Chevalley realisation covers only A, C and D up to dimension 16;
   - `MatrixLieRepresentationAlgebra` is limited to dimension ≤ 80;
   - `FiniteHochschildAlgebra` only handles `Q[G]` with `|G| ≤ 4`.

   The pattern to follow is the existing one: a `ConcreteAlgebra<T>` subclass, then `x=new XAlgebra(this); values.add(x);` in `ConcreteMathematics` (~line 336), then a registrar after `CCDRFinitePathAlgebra` line 763.

## 4. Public tree (sixth consecutive session)

The live head `dce43eb2` ("upd") has S97's source code; `groupimp/` is identical to FINAL. Against S97-FINAL it has:

- **47 paths missing:**
  - all S97 `docs/audit/*` documents and `evidence/session97/**` (32 files);
  - `inputs/Session92/93/96_audit.md`;
  - prompts SESSION93, SESSION94 and SESSION97;
  - `SST96_LAYERED_STRUCTURAL_THEOREM.md`;
  - 7 coverage shards;
  - `.gitattributes`.
- **2 extra files:** `mathematics-coverage.json` and `pax_global_header`.
- **A stale `.gitignore`.**
- **104 tool files with the executable bit dropped.**

`PUBLIC_FIX_S97_missing_paths.zip` restores these from FINAL and includes the mode list.

## 5. Mathematical checks done in this audit

| Item | Result |
|---|---|
| **R1** (Kasner sign counts) | Holds. One positive exponent forces `p = e_i`. All exponents nonnegative forces the trivial solution. Bounds `2 ≤ #{p>0} ≤ n−1` and `1 ≤ #{p<0} ≤ n−2` are attained. |
| **R2** (ADM spectrum) | `A p = −p − p(𝟙ᵀp) = −2p`. Eigenvalue −1 on `𝟙ᵀv = 0`. After the constraint, `q_mode^bwd = n−1` and `q_mode^fwd = 0`. Matches S97 for n = 3. |
| **Carrier fix** (new) | Einstein-frame KK reduction along axis `a` gives `p'_i = ((n−2)p_i + p_a)/(n−2+p_a)` and scalar exponent `π = p_a/(1+p_a/(n−2))`. Then `Σp' = 1` and `Σp'² + ((n−1)/(n−2))π² = 1`. Checked exactly on 12 rational n = 3 cases. Example: `(−1/3, 2/3, 2/3)` reduced along a 2/3 axis gives `(1/5, 4/5)`, all positive, so `q_shrink` changes after the first fold. This removes `CARRIER_NOT_PRESERVED`, conditional on GR and a KK reading of the source's "Kaluza–Klein tower on the folded direction". |
| **Orientation** | Source line ~273 says the CDT foliation supplies the future-pointing `e_0` and that the reduction flows high → low (RVM cooling). This fixes the arrow, not whether the region is expanding or contracting. AD-190 stands (AD-195). |
| **ν** | The source separates `ν` (4D slice, OP11) from `ν_bulk` (bulk, "much slower clock") and states `dρ_vac/dt = −dρ_matter/dt`. A bulk trigger cannot use 0.00508. In the R-MASS hoop reading at k = 4, a homogeneous expanding comoving region has `χ ∝ a^{3ν−1}`. Expected result: no homogeneous trigger for `ν < 1/3`; only local collapse (4 → 3, black-hole formation) can trigger. |
| **Deformation** | A finite-dimensional semisimple algebra over characteristic 0 is separable, so `HH^n = 0` for `n ≥ 1`. The algebra and its representation are rigid, and continuous moduli live only in `D` and in the subalgebra-embedding variety. This answers GPT's Q1 conditionally. |
| **Index** | For a free finite group action, the equivariant index character is supported at the identity: the index is a multiple of the regular representation. A fixed-point-free native fold cannot by itself produce chiral asymmetry. The boundary (APS) route stays open. |
| **Bifurcation** | `S_m` on a tied cluster has axial subgroups of type `S_{m−j} × S_j`. The equivariant branching lemma gives the precise test of whether a rank-m critical space resolves into rank-one events. |

## 6. Answers recorded

AD-187–193 are recorded as ANSWERED_BY_AUTHOR (21 December):

| AD | Answer |
|---|---|
| AD-187 | YES |
| AD-188 | KEEP OPEN |
| AD-189 | FIXTURE ONLY |
| AD-190 | NOT DETERMINED |
| AD-191 | INVESTIGATE ONLY |
| AD-192 | INVESTIGATE ONLY |
| AD-193 | YES, BOUNDED |

AD-194 (all four algebras mandatory) is also answered.

New defaults AD-195–199 cover:
- line-273 orientation;
- the KK carrier reading;
- ν versus ν_bulk;
- external theorems used with checked hypotheses;
- release reproducibility.

The next open number is AD-200.

## 7. S98 design (T7721–T7890)

| Block | Tasks | Content |
|---|---|---|
| A | 15 | Preflight, reproduction (WIP ref, Maven on FINAL), merge, E18–E21, ADs, Rules 158–169, algebra plan, preregistration |
| B | 35 | EquivariantBifurcationAlgebra; rank theorem R1–R4; identification lemmas; S_m branching → mode→fold verdict |
| C | 25 | KK carrier R5 and `K(n,m)` closure; occupancy Hessian; ν bridge |
| D | 15 | Stage-indexed cascade recurrence, three timing branches, sharp `q_eff` bound |
| E | 25 | SpectralTripleDeformationAlgebra; Q morphisms and holonomy; star 71; A3 → finite |
| F | 20 | ExceptionalLieRepresentationAlgebra; bounded E8 classification and `G_0`-conjugacy; E8 → SM-object test |
| G | 15 | EquivariantIndexAlgebra; free-quotient index; boundary route; anomalies |
| H | 20 | Typed `SST98Inputs` gate, regressions, adapters, Maven on FINAL, verifier, release |

**Current answer on "how many dimensions at once":**
- One per event (`q_fold = 1`, hard core).
- At most `D − 4` sequential events.
- Several axes may contract simultaneously (`q_shrink` up to `n−1`), and the GR backward mode count is `n−1`. Neither is a multi-dimensional fold without a mode→fold map, which S98 Block B tests.
