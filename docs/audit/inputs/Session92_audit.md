# Session 92 audit (T6701–T6870) and design of Session 93

Audited 19 Dec 2026, against the Session 92 deliverables in `co-scientist-outputs/Session 92 Maven and Java toolchain check/` and the live public branch.

## 1. Verdict

Session 92 is **reproducible and mostly sound**. The governing results stand:

| Item | Result |
|---|---|
| EVENT-RANK | `RANK_UNDERDETERMINED[no native one-trigger rank law]` |
| STRICT | `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` |
| SPLIT_ALL | `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` (AD-85 pending) |
| Path A | no native stability operator; candidate dynamics give m ∈ {1, n}; no mode→direction map |
| Path B | Ky Fan selects E given r; r supplied; U_ab is a candidate extension (PSD only for w = 1) |
| Path C | box ρ > 1; ball ρ_n = π/2, 1, π/4, 2/3, 3π/16; cascade length is not direct rank |
| Path D | c = 1 boxes: every direct record is outcome-equivalent to an admissible sequential history |
| SM chain | stars 2/81 frames; matching 0/81; E_coll→Q `NO_NATIVE_MAP`; no native double cover; FAMILY UNDERDETERMINED |

There is one **reporting defect** (K2: an inverted OP19 count). There are also two **labelling issues** (K3: capacity; K4: the meaning of the m = n candidate branch). None of these changes a terminal.

## 2. Reproduction

| Check | Result |
|---|---|
| SHA256SUMS | all OK |
| Bundle | fetched; 50 refs; session92 = FINAL `aed7522f15e813d615ce96c8645a6080b542405d` |
| Focused Maven (`Session92CriticalDerivationTest` + coverage manifest) | 8 + 1 tests, 0 failures |
| `check_independent92.py` | 26/26 |
| `verify_session92.py` | 81/81, mutants 51/51 |
| Zip union vs FINAL tree | 17105 = 17105 (ZIP_CHECK_FINAL) |
| `apply_public_delta.sh` dry-run on `26763d8c` | tree `8b76c2d6` = FINAL tree ✔ |
| Chain | MERGE 8699e4c1 → PREREG 01226776 → FLOW edff4152 → RESULTS 6a026145 → VERIFY b30712be → FINAL aed7522f |

## 3. Findings

### K1 — Public head `0608b0b4` is content-complete; the remaining differences are upload-channel artefacts

The public head is `0608b0b4fe3bf9dd6a44a5c8043cf018a82d553e` ("upd", parent `26763d8c`). Its diff against S92-FINAL contains no content regression in `tools/`, `docs/`, `groupimp/` or `formal/`. The only differences are:

| Difference | Count |
|---|---|
| `.gitattributes` | missing |
| `.gitignore` | old version (the S80 lines are missing) |
| `pax_global_header` | added |
| file modes 100755 → 100644 | 99 |

These are exactly the losses of a web (drag-and-drop) upload: dotfiles are skipped, the executable bit cannot be set, and tar metadata is included. The delta package itself is correct; I re-ran its dry-run. Fixes:
- Push the bundle (`git fetch session92.bundle session92 && git push`). This is the only way to keep file modes.
- Otherwise, after the upload:
  - delete `pax_global_header`;
  - create `.gitattributes` and `.gitignore` in the GitHub editor;
  - add a `WEB_UPLOAD` profile to `check_public_tree.py` that reports mode-only differences separately;
  - invoke every tool through an explicit interpreter (`python3 …`, `bash …`), so the executable bit is never load-bearing.

### K2 — Wrong numbers in the generalised-OP19 verdict (T6773)

The evidence rows are `[6773, d, r, n, eq]`. `Session92Terminal` reads column 4 (eq) as n and column 5 (zero padding) as eq. So "argmin U_r ≠ argmin I_{n−r} on 196/196" actually means **equality on 196 of 798 (box, r) cases**, and failure on 602/798. My independent recomputation gives the same rows:

| (d, r) | 3,1 | 3,2 | 4,1 | 4,2 | 4,3 |
|---|---|---|---|---|---|
| boxes | 84 | 84 | 210 | 210 | 210 |
| equal arg-sets | 38 | 7 | 77 | 67 | 7 |

The terminal (`GENERALISED_OP19_FAILS`) is still correct. The verdict text is wrong, and the verifier did not catch it.

Two additional results:
- **Exact restricted theorem (d = 3, r = 1, boxes a ≤ b ≤ c).** For a box residual, P²/A = 2 + x/y + y/x. Removing a leaves the ratio c/b; removing c leaves b/a. So
  \[\arg\min U_1=\arg\min I_2 \iff b^2>ac\ \text{or}\ a=b=c,\]
  that is, the middle extent is strictly above the geometric mean. This matches 84/84 on TS89. The S92 countermodel (1, 1, 10) has b² = 1 < 10.
- **Degenerate rank.** For r = n − 1, the residual is one-dimensional and I_1 ≡ 2. Every subset then ties, and equality holds only on cubes (the 7s). The generalised OP19 is vacuous at r = n − 1 and must be excluded, not counted as a failure.

### K3 — "CAPACITY_DERIVED_CONDITIONAL" overstates what was derived (T6786, T6789)

What S92 actually established:
1. the source rank-one capacity, re-indexed under AD-121;
2. a post-fold ratio under the KK premise;
3. dimensional consistency.

No **direct rank-r capacity** follows from the information principle: the trigger capacity A_{D−2}/4G_D does not depend on r. Under Rule 75, (1) is `CAPACITY_REINDEXED`, (2) is `POST_CAPACITY_CONDITIONAL[KK fibre; area law in D−r]`, and a direct rank-r capacity is `NOT_DERIVED`. S92 also records that no source quote states S conservation (T6790), so S_active + S_residue = S_total is a premise (AD-124), not a derived identity.

### K4 — The m = n candidate branch is the dilation, not a collapse (T6747/T6750)

T6750 itself identifies the m = n equal-amplitude mode with the dilation (kernel 1). In the volume-preserving log-extent family of T6737, Σ s_i = 0, so equal amplitudes are excluded. That leaves the m = 1 branches (oblate/prolate by the cubic sign) as the only direction-selecting strict minima. So "candidate dynamics select m ∈ {1, n}" means "candidate dynamics select a single axial branch". This is still `CANDIDATE_DYNAMICS`, and the axial branch can have rank 1 or n − 1 (T6746). Session 93 must restate it this way.

### K5 — The avalanche sign is set by the fibre topology, not by the geometry alone

AD-122 requires ℓ to be the compact-fibre circumference. S92's c = 1 / c = 2 conventions correspond to two different fibres:
- an S¹ fibre whose circumference equals the extent (c = 1);
- an S¹/ℤ₂ orbifold fibre, whose doubled circumference is 2 × extent (c = 2).

Consequences:
- **Ball:** ρ_n = nω_n / (2c(n−1)ω_{n−1}). At c = 1 the values are π/2, **1**, π/4, …, so n = 3 is exactly marginal. At c = 2 every ρ_n < 1.
- **Boxes:** c = 2 makes 966/1092 first stages subthreshold, and it creates the only Path D irreducibility witnesses (269 for d = 4, r = 2).

So the fibre topology is a genuine author decision (AD-131), not a convention to fix silently.

### K6 — r_direct is not outcome-identifiable wherever the ratios telescope

Combine:
- T6797: on boxes, the direct ratio equals the product of the sequential ratios;
- T6816: under c = 1, every direct record is outcome-equivalent.

Together they imply that on every telescoping model **no outcome invariant distinguishes a direct rank-r event from its sequential history**. There, r_direct is a history-only quantity. The retained premises alone cannot determine it, because they constrain outcomes and triggers, not event bookkeeping.

**The regime where rank becomes physical is relaxation.** If the §3.7 relaxation acts between stages, telescoping fails. Witness: a unit 4-cube with c = 1.
- Direct rank-2: ρ = (4/3)(3/2) = 2, and the residual is a unit square.
- Sequential with relaxation (cube³ → ball of volume 1, ρ₃ = 1): ρ = 4/3, and the residual is a disc.

The two outcomes differ. So r_direct is outcome-identifiable exactly when relaxation intervenes before the next trigger, which turns on a symbolic ordering of τ_relax and τ_retrigger (AD-133). This is the strongest available form of GPT's "two countermodels" proposal:
- the countermodels exist trivially on telescoping models (independence);
- the only place a rank law can have observable content is the relaxation regime.

### K7 — The local-map failures come from a sharp cutoff, not from the update theorem

jump² = 32 (T6718) comes from a sharp cutoff at ∂U. A collar map x ↦ x − φ(x) P_E x, with φ continuous, equal to 1 on the core and 0 outside U, has the following properties:
- it is continuous;
- its pushforward is automatically affine, weak*-continuous (on compact K) and Dirac-compatible.

The real obstruction is **overlap**:
- Collar maps with non-orthogonal, non-nested E on intersecting supports do not commute (cf. 8/21, T6731).
- Asynchrony without a global order therefore needs either a commutation theorem or an exclusion law: overlapping supports must not trigger together.

Session 93 has to decide which the source supports.

### K8 — Minor ledger issues

- The T6867/T6868 verdict texts name VERIFY (`b30712be`, tree `8a3859e2`), whereas the delivered archive and delta are of FINAL (`8b76c2d6`, correct in RELEASE_S92.json and ZIP_CHECK_FINAL). These are cosmetic but should be fixed by a post-FINAL release record.
- The cluster rule gives U = cI ⇒ r = n (T6775). This conflicts with the endpoint exactly at isotropy, which is where Path A symmetry-breaking should decide. The prompt treats the cluster rule as refuted *as a law* at isotropy unless anisotropy is regenerated.

### K9 — State of the SM chain relevant to GPT's blockers

- **A3:** S77 found that multi-line stars are abundant. S78 maximum isotropy fixes the orbit type, not the configuration. S83 has a two-patch counterexample to local ⇒ global. S86 proves NPU ≡ A3 (84 stars, 13 NPU) but NPU is not derived.
- **D-STRAT:** S83's irrelevance lemma says A3 depends only on the k = 1 stratum, so D-STRAT k ≥ 2 is **off the selection path**. Completing k = 5 (blocked on the g₁ × g₁ → g₂ bracket) can help only the field and family layers, and must say which.
- **Other layers:** E_coll→Q fails because L_x ∩ σL_x = 0 at 81/81 vertices. The gauge layer has only identity transport. Orientation fails on 94/94 triangles. The finite D_F is 0. FAMILY is INDEX_ONLY.

## 4. Decisions for Session 93

The S92 prompt was revised to cover AD-121–130 and Rules 71–85. Session 93 therefore uses AD-131+ and Rules 86+.

| AD | Question | Default |
|---|---|---|
| AD-130 | spatial distribution S_x | carried, PENDING default YES |
| AD-131 | KK fibre topology: S¹ (c = 1) vs S¹/ℤ₂ (c = 2) | no selection; every avalanche or irreducibility claim carries the topology |
| AD-132 | Formal premise set P-RET (locality, asynchrony, saturation trigger, re-encoding) as frozen axioms for independence proofs | YES, from quotes only |
| AD-133 | Order of §3.7 relaxation relative to re-trigger | symbolic; report both orderings |
| AD-134 | Collar local map | CANDIDATE_LOCAL_MAP; not native |
| AD-135 | Occupancy tensor route | try a native U_ab; otherwise STRICT uses the frame-labelled U_a; X-UTENSOR only as an extension |
| AD-136 | A3 by GIT | only with a linearisation derived from P7 data (Φ, Jordan, Peirce, incidence); no inserted character |
| AD-137 | Finite spectral triple | H_F generated from P7 modules; KO-dimension computed, not inserted; Higgs only from inner fluctuations of a derived D_F ≠ 0 |
| AD-138 | Family acceptance | dim F_charged = 3 only from a kernel theorem; no index-as-count, no inserted flux or m = 3 |

## 5. Session 93 design (T6871–T7040)

| Block | Tasks | Content |
|---|---|---|
| A | 15 | preflight, K1 web-upload profile, errata K2–K8, ADs, prereg |
| B ★ | 20 | rank identifiability: P-RET axioms, the two countermodels, outcome-unidentifiability under telescoping, the relaxation regime, audits of the inputs to the dynamical and information routes |
| C ★ | 20 | local event geometry: S_x, collar maps, continuity and measure axioms, overlap commutation or exclusion, asynchrony, cocycle |
| D ★ | 20 | capacity triad, entropy partition, KK fibre topology, native U_ab, PSD, anisotropy regeneration, cluster rule at isotropy, OP19 restricted theorems |
| E ★ | 25 | A3: GIT / Hilbert–Mumford from P7 data, incidence schemes, local→global gluing against S83, countermodel exclusion |
| F ★ | 20 | E_coll→Q (Clifford-bilinear, incidence correspondence, Hom-space no-go); orientation from a fermionic determinant/Pfaffian line |
| G ★ | 25 | equivariant bundle + connection + cocycle; finite spectral triple (H_F, D_F ≠ 0, J, Γ), Higgs and Yukawa; family kernel theorem |
| H | 25 | stratification restricted to its use; synthesis; SST-93; verification; release |
