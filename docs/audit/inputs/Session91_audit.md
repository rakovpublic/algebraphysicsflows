# Session 91 audit (T6531–T6700) and the event-rank pivot

**Auditor:** Academia Co-scientist · **Date:** 19 Dec 2026

**Inputs audited:**
- `session91.bundle`: S91-FINAL `9d6281e8b37f5ade1991ef96e28f6b84e224cfae`;
- the six-part source zip plus `UNION_MANIFEST.json`;
- `RELEASE_S91.json`;
- `SESSION91_REPORT_T6531_PLUS.md` and the handoff;
- the public branch `ccdr-derivation-audit` at `26763d8c` (19 Dec, 10:26 +02:00).

**Scope:** structural/algebraic, behind the numerology firewall. Nothing is adopted.

---

## 1. Verdict

Session 91 is **delivered, reproducible and the cleanest session so far**:
- PREREG was verified by git;
- every ★ task is terminal (92 ★, 0 violations);
- the diagram is derived from task verdicts;
- the split zip has a union manifest;
- the public-tree checker works.

Its mathematical content is honest. Most SM layers now end in **scoped no-gos or explicit premises**:

| Layer | S91 terminal | AD answer (19 Dec) |
|---|---|---|
| UPDATE | `UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE]`; all three hypotheses are necessary | AD-113: keep CONDITIONAL, with the three hypotheses visible |
| SELECTION / CASCADE | `MATCHING_SUPPLIED`; STAR-FRAME fixes the frame at **2/81** vertices only; history path-dependent at (1,1,1,2) | AD-115: search second-neighbourhood stars first |
| TRANSPORT / FIELD | `LEVI_IRREDUCIBLE[CX86-PENCIL]`; `CONNECTION_NO_GO_SCOPED`; non-abelian links NOT_DERIVED | AD-116: class C is a comparator only; NO_GO under STRICT |
| Holonomy | Fock model: order 1920, a twisted index-2 subgroup of W(B₅) | AD-114: "isomorphic to W(D₅)"; comparator PARTIAL |
| ORIENTATION | `MONODROMY_OBSTRUCTED[Z₂]` (SAME_ROLE on 94/94 triangles) | AD-117: a double cover only from native data; OBSTRUCTED stays |
| 81/73 | BLOCKED | AD-118: retire it |
| FAMILY | `INDEX_ONLY`; `FAMILY_UNDERDETERMINED` | AD-119: BWB / Kodaira MODULO only |
| SST-91 | STRICT **NOT_ESTABLISHED**; SPLIT_ALL NOT_ESTABLISHED | — |

---

## 2. Reproduction

| Check | Result |
|---|---|
| SHA256SUMS | 15/15 OK |
| `git bundle verify` | complete history; refs session80–86, 88–91; tags |
| Chain | MERGE `dd46ac1a` (parents `4e326c24`, `91b04eea`) → **PREREG `6f2335f3`** (0 files under `src/main`) → FLOW `1a17fff9` → RESULTS `ffa49bf3` → VERIFY `ead01e6f` → FINAL `9d6281e8` |
| Focused Maven (S91 + coverage manifest), audit rerun | **7/0/0/0**, EXIT 0 |
| `check_independent91`, audit rerun | **19/19** |
| `verify_session91`, audit rerun | **54/54, mutants 34/34** |
| Regression (reported) | S70–79 69/0, S80–86 57/0, S88–91 27/0; the `all1880` NPE is pre-existing |
| Lean 4.15 core | 9 theorems; 3/3 negative controls fail as required |

**Spot checks** (independent of the session code):
- b₁ = 129 − 81 + 17 = 65 ✓
- χ(Gr(2,5), O(k)) = 1, 10, 50, 175 ✓
- Betti numbers of Gr(2,5): 1,1,2,2,2,1,1 ✓
- Kostant H¹(n): dimension 6 (n is abelian) ✓
- The twisted group {∏ε = sgn π} ≅ W(D₅) through g ↦ g·(−I)^{[sgn π = −1]}, since −I is central and n is odd ✓ (consistent with AD-114).

---

## 3. Findings

### J1 — The public upload repeated the S90 loss (root cause identified)
Public `26763d8c` ("upd", single parent `4e326c24`) holds the S91 code, but `check_public_tree.py 26763d8c 9d6281e8` **FAILS**: 20 missing, 1 extra, 4 modified, 97 mode differences.

| Kind | Files |
|---|---|
| Missing again | `tools/session90/*` (6); `docs/audit/evidence/session90/*` (13); `.gitattributes` |
| Reverted again | `write_session89.py`; the S89 ABLATION / TYPED_GRAPH JSON; `.gitignore` |
| Extra | `pax_global_header` |

**Cause:** `session91_changed_files_MERGE_to_FINAL.zip` (88 files) is computed **from S91-MERGE**, whose tree already equals S90-RESULTS. The files that S91-MERGE restored *relative to the public tree* are therefore not in it. Applied to the stale public copy, it cannot repair the S90 loss.

**Fix (S92):** compute the delta package against the **actual public head** (`26763d8c → FINAL`), with an explicit delete list and a mode script.

### J2 — The zip is of S91-VERIFY, not S91-FINAL; the "delivered" tree check is circular
- The union manifest equals the tree of `ead01e6f` (VERIFY). Six files differ in FINAL: report, handoff, ledger, telemetry and verify JSON, and `archive91.py`. A zip-based upload would publish a stale report.
- `PUBLIC_TREE_CHECK_delivered.json` compares FINAL with itself (public = release = `9d6281e8`), so the "PASS" is vacuous.

**S92:** archive FINAL, or produce a post-FINAL release commit whose tree is the archive.

### J3 — The S91 history counts are exactly a spectral-gap classification
For box states (sorted extents a₁ ≤ a₂ ≤ …), the S91 projector-form counts (T6561 / T6596) are:

| S91 class | Condition | d = 3 | d = 4 |
|---|---|---:|---:|
| unique | a₁ < a₂ < a₃ | 35 | 70 |
| order-only | a₁ = a₂ < a₃ | 21 | 56 |
| different plane | a₂ = a₃ | 28 | 84 |

The "tie locus 28, 84" of T6560 (min-tie a₁ = a₂) has the **same counts but is a different set**: the overlap is 7/28 and 28/84 (audit recomputation). Two consequences:

- Rank-1 ambiguity (a₁ = a₂) is **resolved by a direct rank-2 event**: the 2-plane is unique when a₂ < a₃.
- The genuine path dependence (a₂ = a₃) is a Ky Fan gap failure, λ₂ = λ₃.

**This is the first native evidence for the event-rank question.** Every S89–S91 path-dependence witness, including (1,1,1,2), sits on an eigenvalue-degeneracy stratum. The "spectral-cluster" rule *r = multiplicity of the minimal eigenvalue* makes these histories canonical.

### J4 — The source text forces degeneracy at the next trigger
CCDR v7.10 §3.7 (scope paragraph): "once the least-occupied axis is removed, the residual directions relax to the isotropic configuration whose extremal boundary is the (k−1)-sphere of §3.6".

After relaxation, the occupancy tensor is ∝ I on the remaining directions. At the next trigger, argmin_a U_a is **fully degenerate** (multiplicity n), unless anisotropy is regenerated. So the degenerate case of Path A is not a corner case: under the source's own composition rule it is the **native** case for every fold after the first. The rank at the next event is then decided by O(n)-equivariant symmetry breaking, not by a generic simple eigenvalue.

### J5 — A post-fold saturation ("avalanche") ratio follows from the trigger plus Kaluza–Klein
Take:
- S conserved (§1.1: "Information is not lost");
- the Kaluza–Klein relation G_{k−1} = G_k/ℓ_a (an external standard premise);
- χ_k = 4G_k S / A_{k−1}.

Then, immediately after folding a:

χ_{k−1}^{post} = χ_k · ρ_a, with ρ_a = A_{k−1}(∂V) / (ℓ_a · A_{k−2}(∂V′)).

| Body | ρ_a | Consequence |
|---|---|---|
| Box (extents ℓ_i) | 1 + ℓ_a⁻¹ / Σ_{i≠a} ℓ_i⁻¹ > 1 **always**, largest for the least-extent fold | Under conservation, every fold leaves the residue supersaturated, so it re-triggers immediately (an avalanche) |
| Ball (shadow, ℓ = 2R) | n·ω_n / (2(n−1)·ω_{n−1}) = π/2, 1, π/4 for n = 2, 3, 4 | Geometry-dependent; no avalanche for n ≥ 4 |

So the source already contains a candidate mechanism for **state-dependent r**: an event continues while χ ≥ 1, and it stops through geometry (ρ < 1) or through residue-entropy shedding. This is a Path C / D target with explicit premises (KK, S conservation, body convention). It is structural only, with no numbers. It also shows that "direct vs dynamically unresolved sequential" (Case 3) is a real distinction inside CCDR.

### J6 — Dimension typing in the sources must be fixed before any rank formula
The three statements below are typed differently:

| Location | Statement |
|---|---|
| §1.1 | V is a "k-dimensional spatial region", ∂V is (k−1)-dimensional, G_k is k-dimensional *spacetime* |
| §3.1 | ∫ … d^{k−1}x dt |
| §3.7 | "(k−1) candidate spatial directions" |

A rank-r formula (capacities, the endpoint r ≤ k − 4, ρ_a) changes with the convention. S92 needs a convention gate (AD-121, default: k = spacetime dimension, n = k − 1 spatial) and must report both readings where they differ. This is not a text amendment; the author maintains the texts.

### J7 — Smaller points
- **Family.** The carrier Λ(5) × Gr(2,5) is a *trivial product*, so the "family" over Λ(5) is constant. T6657 (spectral flow zero) is automatic, and Λ(5) adds no index information.
- **STAR-FRAME.** It is effectively negative: the frame is fixed at 2/81 vertices with Π ≠ S₅. The native-complex star fixes Q at 31/81 (T6573). AD-115 searches second neighbourhoods before accepting MATCHING_SUPPLIED at the 79 remaining vertices.
- **D_FOLD.** D_FOLD is the *two-fold* A1 edge. If a direct rank-2 event exists, its collapse plane E_coll is a natural *candidate* source of Q. GPT's B5 rule applies: this needs an explicitly proved map E_coll → Q, because the physical and algebraic planes are typed differently (real tangent 2-plane vs complex 2-plane in L_x = C⁵).
- **T6534** (non-★) ended "UNDERDETERMINED" although the baseline passed. This is a cosmetic ledger issue.

---

## 4. Effect of the author's event-rank direction

GPT's bottleneck 1 is correct: the S91 prompt §0.3 forbade replacing one-dimension-per-fold reduction, so T6567 and T6596 could only record multi-dimensional readings. S92 records the author's directive as **AD-120**:

| Kept | Changed |
|---|---|
| Locality, asynchrony, the saturation principle χ → 1 | Rank-one collapse becomes **`OPEN_HYPOTHESIS_RANK_ONE`** |
| Numerology firewall; nothing adopted | AD-54 is narrowed: k → k−1 becomes the r = 1 instance of F_{k,r,E} |
| | AD-59 is superseded: rank-r events become first-class hypotheses, each reported per path |

The endpoint condition r ≤ k − 4 constrains only the terminal; it is not an event law.

---

## 5. Session 92 design (T6701–T6870)

| Block | Count | Content |
|---|---:|---|
| A | 15 | preflight; MERGE `26763d8c` + `9d6281e8`; **public-delta package against the real public head** (J1); FINAL archive (J2); AD-113..120 binding; convention gate (J6); git-verified PREREG |
| B ★ | 20 | event-rank foundations: `PhysicalCollapseSubspace` ≠ `AlgebraicFoldPlane`; F_{k,r,E}; direct / sequential / unresolved-sequential; the physical equivalence relation; irreducibility; update functoriality; Λ^r orientation; the six quantities with r |
| C ★ | 25 | **Path A**, critical modes: native functional audit (§3.6 F, I_k, χ_k, U_ab); second variation; genericity (codimension of eigenvalue multiplicity); **isotropy-forced degeneracy (J4)**; O(n) equivariant branching (axial subgroups O(p) × O(n−p)); cubic and quartic mode couplings; mode → direction map; RANK_FROM_INSTABILITY |
| D ★ | 25 | **Path B**, Grassmannian selector: U_ab with correlations; Ky Fan nesting (linear functionals cannot pick r; direct = sequential); nonlinear candidates; a dimensionless cross-rank currency; generalised OP19; spectral-cluster rule (J3); Λ^r orientation |
| E ★ | 25 | **Path C**, information saturation: χ_{k,r} and capacities B_{k,r}; the r = 1 reduction; **avalanche ratio ρ (J5)** for boxes, balls and convex bodies; residue-entropy shedding; channel / Schmidt / transfer spectra on independent finite constructions; the channel → direction map |
| F ★ | 25 | **Path D**, exact enumeration: boxes d = 3..6 symbolically, simplices, ellipsoids, LCG; all direct and sequential histories; the invariants table; irreducible events; rank distributions and r_max(k) per candidate rule; conjectures turned into proofs |
| G | 20 | SM chain under AD-113..119 (second-neighbourhood stars, class C comparator, native double cover, retire 81/73, MODULO family); L1–L4 recomputed; **E_coll → Q map test** |
| H | 15 | event-rank synthesis (**r_max(k) theorem or classification**, cross-path agreement matrix); SST-92; diagram; verification; release |
