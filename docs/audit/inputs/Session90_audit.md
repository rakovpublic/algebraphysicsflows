# Session 90 audit (T6361–T6530)

**Auditor:** Academia Co-scientist · **Date:** 19 Dec 2026  
**Input:** `session90.bundle` (S90-RESULTS `91b04eea`), `algebraphysicsflows_session90_source.zip` plus its three part zips, `session90_evidence.zip`, `SESSION90_REPORT_T6361_PLUS.md`, and the public branch `ccdr-derivation-audit` at `4e326c24`.  
**Scope:** structural/algebraic only, with the numerology firewall. Nothing is adopted (AD-97).

---

## 1. Verdict

Session 90 is **delivered and reproducible**, and mathematically the most informative session of the stream. Its five theorems are correct as stated (Th 1–7, checked below). They turn the four cascade premises into sharply typed residuals:

| Layer | S90 label | Residual |
|---|---|---|
| UPDATE | `UPDATE_UNDERDETERMINED[{U0, U1}; BASE + COMM]` | STATE_TYPE (AFF ⇒ U0; BODY ⇒ U1) |
| SPECTRAL | `SPECTRAL_FLAG[U0]` + tie locus | S-EIG-1 (fails under S-FRAME: 0/15 rotated) |
| A1 edge | `CONDITIONAL[ι ∈ U(5)/O(5)]` | D_FOLD ≡ choice of Q ⊂ L_x (Th 4: no invariant real structure) |
| ORIENTATION | `ORIENTATION_TORSOR` | section of Or(Λ²z_e) |
| X_GAUGE | `LINK_TORSOR[U(1), charge 2]`; POLAR `TRANSPORT_SINGULAR` | torsor section and triangle composition (60/94) |
| FAMILY | `UNDERDETERMINED`; `INDEX_ONLY` | multiplicity |
| SST-90 (STRICT, governing) | `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` | — |
| SST-90 (SPLIT_ALL, separate) | `SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]` | — |

**Release quality got worse.**
- The public tree lost the S90 tools and evidence and reverted the G2 fix (H1).
- The delivered "source" zip is a 2899-file subset of a 16989-file tree (H2).
- Preregistration came after implementation (H3).

Several narrative labels are stronger than the evidence supports (H4–H7).

---

## 2. Provenance and reproduction

| Check | Result |
|---|---|
| SHA256SUMS (9 files) | 9/9 OK |
| `git bundle verify` | complete history; refs session80–86, 88–90 |
| Chain | MERGE `4b4a297d` (parents `ef199e8a`, `86d1dc09`; tree == S89 tree) → FLOW `0d2bafcc` → G2 fix `39586669` → RESULTS `91b04eea`. **No PREREG commit.** |
| Focused Maven (`Session90CriticalDerivationTest` + coverage manifest) | **8/0/0/0** (audit rerun) |
| `check_independent90` | **14/14** (audit rerun) |
| `verify_session90` | **34/34, mutants 25/25** (audit rerun) |
| Regression (reported) | 78/0, but the S70–S79 suites were not run (S89 ran 140) |
| Lean 4.15 core | S90Certificates 12 theorems; negative controls exit 1/1 (reported) |

### H1 — Public HEAD `4e326c24` (fourteenth squash, single parent `ef199e8a`) drops the S90 evidence trail
Against S90-RESULTS: 113 files, +38 / −5912.

**Deleted:**
- `tools/session90/*` (6 files: writer, verifier, independent check, register, reproduce, `ops90.tsv`);
- `docs/audit/evidence/session90/*` (8 TASK JSON and 5 PR files);
- `.gitattributes`.

**Reverted:** the S90-G2 fix. `tools/session89/write_session89.py` and the S89 `ABLATION` / `TYPED_GRAPH` JSON are back to their pre-fix versions.

**Added:** `pax_global_header`.

The S90 Java code and its registrations are present. S90-MERGE `4b4a297d` is unreachable from the public branch, which confirms GPT's B5 observation.

### H2 — The delivered zip is not the tree
`algebraphysicsflows_session90_source.zip` holds 2899 files, all byte-identical to the tree. The tree has 16989 files; the zip excludes `docs/audit/evidence/**` (14058 files), the TYPED_GRAPH archives and others.

T6529 calls it a "git archive zip (source only, evidence bulk excluded)", and the handoff calls it a "git archive of the session90 ref". Neither is a zip == tree certificate. The evidence travels separately in `session90_evidence.zip` (46 files), which is likely why the public upload lacks it.

### H3 — Preregistration after implementation
T6375 is `NOT_DONE_AS_SPECIFIED`; the PR files live in S90-RESULTS. T6369–T6373 are `RECORDED_POST_HOC`. Acceptance criterion 3 failed, and the report says so honestly. S91 needs a git-verifiable order: the PREREG commit is an ancestor of FLOW and touches no `src/main`.

---

## 3. Mathematical check

| Theorem | Audit view |
|---|---|
| Th 1 compression = pushforward | Correct (cov is quadratic in the affine map). |
| Th 2 SPECTRAL-FLAG | Correct; it was the G7 prediction. It holds only when each fold is along an eigenvector (S-EIG-1). Under S-FRAME (AD-58 primary) the folded axis is not an eigenvector (0/15 rotated cases), so U0 compression does not give the flag. |
| Th 3 no-uniqueness | Correct. The AFF/BODY dichotomy is sharp: the Dirac pair has variances 1/4 vs 1/12; 139/3977 strict disagreements; W90 stable. **AFF as defined is close to tautological** ("commutes with affine pushforward"). GPT's barycentric route replaces it with a real theorem: if U: P(K) → P(K′) is affine, weak*-continuous and sends δ_x ↦ δ_{F(x)}, then U = F_#, because finitely supported measures are weak*-dense in P(K) for compact metrisable K and F is continuous. That is the S91 target (AD-104). |
| Th 4 no invariant real structure | Correct: the u(5) stabiliser acts on L_x ≅ C⁵ irreducibly of complex type, so no Q is selectable from U(5)-invariant data. **Consequence for S91:** stop searching invariant data (GPT B2); any selector must come from a non-scalar native tensor. |
| Th 5 polar singularity | Correct; G6 confirmed on 258/258. |
| Th 6 intertwiner torsor | Correct: Hom_su(2)(Q_x, σQ_x) is 1-dimensional (pseudo-reality via ε); the centre acts by conj(c)². |
| Th 7 orientation torsor | Correct as stated, but see H5. |

---

## 4. Findings

### H4 — The diagram is still not generated from task verdicts (rule 48)
The S90 diagram statuses come from operations (`ARROW_SRC`), not from T-verdicts. "coherence → NPU/A3" is sourced from the S89 op `cascade-terminal-89` and prints **PROVEN_AND_IMPLEMENTED**. That contradicts T6242 `CONDITIONAL[H_UNIQUE]` and S90's own T6420 (H_UNIQUE across stars BLOCKED) and T6421 (CARRIED).

The narrative-evidence check passes because the narrative matches the JSON; the JSON itself is inconsistent with the verdict ledger. **S91:** each arrow status is a declared function of named T-verdicts, and the verifier recomputes it.

### H5 — Two orientation labels are stronger than their evidence
- **T6440 "overlap consistency (AD-100 satisfied)" is vacuous.** The local system lives on 129 discrete objects with zero overlaps, so the consistency proof is empty. AD-100's condition was meant to test the overlaps that matter: oriented edges at a shared vertex, and transport along edges. It is not met.
- **T6434 `FLIP_IS_GAUGE`.** The flip is an inner element of the *ambient* Spin(10) normaliser. Spin(10) is not a derived gauge symmetry of the flow, whose derived algebra is su(3) ⊕ su(2) ⊕ u(1). The correct label is `FLIP_INNER[Spin(10) ambient]`; "gauge" is a naming jump (rule 53 spirit).

### H6 — An intertwiner torsor is an identification, not a gauge residual of type U(1)
Th 6 fixes a canonical identification T: Q_x → Q_y up to U(1). A gauge connection is then a G-valued link *relative* to T (T∘g, g ∈ SU(2) × U(1), with colour on N). So the honest residual is "a G_SM-valued link field, plus the U(1) phase ambiguity of T", not "a U(1) link field". `LINK_TORSOR[U(1)]` as the X_GAUGE terminal understates what is missing.

### H7 — The family carrier is frame-free by construction
`CARRIER_FRAME_FREE` is the quotient stack [histories / S_d] over **box axes**. It is a single point with an automorphism group, so its frame invariance is tautological. The S89 4/10 frame defect is "explained by the stabiliser" without proof.

The physically relevant auxiliary-frame space is Th 4's ι ∈ U(5)/O(5) (the Lagrangian Grassmannian Λ(5), compact), together with Gr₂(L_x) for Q. Neither is used. This agrees with GPT's B4.

### H8 — ★ discipline
Of the 83 ★ tasks, 11 end with non-terminal statuses:
- RECORDED ×4;
- RECORDED_POST_HOC ×5;
- CARRIED ×1 (T6414 A1_GENERIC: symbolic proof not done);
- OPEN ×1 (T6419 locality).

Not done (from the report): U-ISO-RELAX, symbolic families, locality, Q*_90 minimality, S⁺ transport, Hom_h(N,N) and Hom_h(S⁺_x, S⁺_y), gate v25, L1–L4 re-run.

---

## 5. Audit computations that resolve or sharpen GPT's blockers

### R1 — Typed composability needs no plane equality (AD-106)
Use the **vertex fibre** L_x (or S⁺_x) instead of Q.
- The edge map Φ_xy = id_N ⊕ T_xy : L_x = N ⊕ Q_x → L_y = N ⊕ Q_y is canonical up to the U(1) phase.
- It is an isometry onto L_y (checked).
- It is composable along every path, so every triangle has a defined holonomy. The 60/94 issue exists only if the fibre is Q.

### R2 — Prediction: the canonical holonomy is the Weyl group, not the SM
On the 16-label Fock model (even subsets of 5 Witt indices; edges = 2-flips), Φ with the quaternionic j gives:
- the triangle holonomy on L_x for x = ∅, y = {0,1}, z = {0,2}: diag(−1) ⊕ [[0,−1],[−1,0]] ⊕ 1 ⊕ 1, i.e. a signed permutation exchanging a Q-direction with an N-direction;
- 40 distinct triangle holonomies at x, which generate a group of **order 1920 = |W(D₅)|**.

Edge phases act diagonally on Q, so the **permutation image is the full S₅ for every U(1) choice**. No phase section makes the canonical transport preserve a 3 + 2 split.

If this reproduces on the native 81-vertex / 129-edge complex:
- X_GAUGE and D_FOLD are **one residual**: a coherent section x ↦ Q_x ∈ Gr₂(L_x) which the canonical transport does not preserve;
- the canonical transport is a discrete Weyl-type structure.

That is a clean, decisive statement (AD-110).

### R3 — Q-selection: the building star gives a native frame up to S₅
Th 4 forbids selection from U(5)-invariant data. But the native building (U86-BLD) is **not** U(5)-invariant: the star of x (its A1 neighbours) is a configuration of 3-planes N ⊂ L_x that determines a Witt frame of L_x up to its Weyl stabiliser S₅. This reduces the frame space from ι ∈ U(5)/O(5) to a finite set.

Consequences:
- D_FOLD becomes a finite S₅-equivariant matching of box axes with star lines. The S85 native `G_k matching` is the first object to test for it.
- Q becomes 2 of 5 star lines (10 choices, the S89 "10 labels").
- **S-FRAME becomes frame-native relative to the building.** Its "frame" is the star frame, and S₅ is exactly the S90 family group S_d with d = 5.
- Nativeness requires equivariance under conjugated realisations of the building (AD-108).

### R4 — AD-104 makes the update conditionally forced
CascadeState = (K, μ, M, h), with K ↦ F(K) (BODY for geometry), μ ↦ F_#μ (AFF for measure) and M = cov(μ). The barycentric theorem then forces U0 inside the full affine, weak*-continuous, Dirac-respecting class. The label is `UPDATE_FORCED_GIVEN[STATE_TYPE(AD-104)]`, with STATE_TYPE carried as EXPLICIT_USER_DECISION provenance.

### R5 — The family needs a compact parameter space
Use Λ(5) = U(5)/O(5) (the D_FOLD frame space) and Gr(2,5) (the Q space). The tautological N (rank 3) and Q (rank 2) and S⁺ are honest bundles there for a Dolbeault/Dirac family. Rule 54 still applies, and rank N = 3 is colour, never a family count.

---

## 6. Session 91 design (T6531–T6700)

| Block | Count | Content |
|---|---:|---|
| A | 15 | preflight; merge of `4e326c24` + `91b04eea` keeping the S90 tree; errata H1–H8; ADs; **git-verified** prereg; LCG/W90 + TS89 frozen (AD-107) |
| B ★ | 25 | state (K, μ, M, h) (AD-104); barycentric uniqueness theorem; hypothesis-drop countermodels; S-FRAME vs S-EIG-1 under U0; history re-run |
| C ★ | 30 | Q-selection: native non-scalar tensors and their stabiliser reductions; STAR-FRAME (R3); G_k matching; spectral vs star planes; A1_CANONICAL relative to the building; locality = star; H_UNIQUE; symbolic genericity |
| D ★ | 20 | transport: vertex-fibre Φ (R1); comparison maps on the 34 triangles; holonomy group (R2); Levi reduction test; Hom_h(N,N), S⁺; full residual (H6) |
| E ★ | 20 | orientation: non-vacuous overlaps (stars, Φ); centre transport X_x ↦ X_y; FLIP label fix (H5) |
| F ★ | 25 | family over Λ(5) and Gr(2,5): frame group, bundles, Fredholm family, index with multiplicity, forbidden-source scan |
| G | 25 | provenance, SST-91, diagram from T-verdicts (H4), ★ discipline (H8), comparator v2.3, formal |
| H | 10 | full regression S70–S91; full zip == tree (split with union manifest allowed); `check_public_tree.py`; release metadata |

AD-104..107 are recorded as binding author answers. AD-85 and AD-98..103 remain pending with defaults. New questions: AD-108..112.
