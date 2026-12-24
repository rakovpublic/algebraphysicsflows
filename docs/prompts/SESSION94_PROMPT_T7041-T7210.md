# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 94 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION
## ONE NATIVE CONNECTION FOR A3, Q AND THE GAUGE FIELD; A REPAIRED FINITE SPECTRAL TRIPLE; A SPINORIAL PHYSICAL→P7 CARRIER; THE χ-SHAPE ROUTE TO THE TRANSITION

**SST-94:**
- Replace the three method-invalid S93 SM verdicts (D_F, bundle cocycle, transport) with correct computations.
- Test whether one native object, the induced (Kato/Berry) connection on the tautological bundle, simultaneously selects Q, forces A3 and supplies the gauge connection through holonomy reduction.
- Derive the finite spectral triple from (L, Q, h, J) data with a genuine first-order kernel.
- Replace "rank by fiat" with the shape expansion of the source χ_k functional.

| Item | Value |
|---|---|
| Session | 94 |
| Allocation | T7041–T7210, exactly 170 tasks |
| Date | 19 December 2026 |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit` |
| Task pointer | T7041 |
| Mode | Structural / algebraic, implementation-first, terminal-theorem; **SM chain first** (Blocks B–F); transition mechanism second (G) |
| Governing policy | STRICT (AD-94); SPLIT_ALL separate; AD-85 pending |
| Hard core | AD-120 (rank one is `OPEN_HYPOTHESIS_RANK_ONE`); locality, asynchrony, saturation retained |
| Decisions | AD-1–142 binding (AD-139–142 answered 19 Dec); AD-130 pending (default YES); AD-143–148 new (defaults, §2) |
| Adoption | Nothing adopted; AD-97 NOT YET |
| Rules | 1–104 carried (S93 revised rulebook); **105–116 new** |
| Next pointer | T7211 |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

The SM dependency chain is:

\[
\text{A3 / native star structure}\;\to\;E_{\rm coll}\to Q\;\to\;\text{bundle + connection}\;\to\;\text{orientation, fermion module}\;\to\;D_F\neq0,\ \text{Higgs},\ \text{Yukawa}\;\to\;\text{three generations}.
\]

S93 left every link open. The audit (`Session93_audit.md`) shows that three of the S93 "no-go" verdicts were produced by the method, not by the mathematics:
- **M3:** \(D_F=0\) came from a hard-coded first-order kernel, a particle/antiparticle grading and imposed \(G_{\rm SM}\)-invariance.
- **M4:** "cocycle failure" was curvature of a non-unitary raw-projection transport.
- **M6:** the orientation test used determinants of that non-unitary holonomy.

The A3 GIT result is structural (M7): the constant-label configuration is maximally unstable for every symmetric linearisation. GIT is therefore retired as a selector (AD-147).

Session 94 has one central hypothesis, to be **proved or refuted, never assumed**:

\[
\boxed{\text{H-HOL: the native induced connection }\nabla=P\,d\text{ on }L\to OG^+(5,10)\text{, restricted to the star complex, has holonomy algebra }\mathfrak{hol}\subset\mathfrak u(5)\text{ that fixes a unique 2-plane }Q.}
\]

If H-HOL holds, Ambrose–Singer gives three results from a single native object:
1. a reduction of the structure group to \(S(U(2)\times U(3))\);
2. a **derived** Q (no \(E_{\rm coll}\) map needed for selection);
3. parallel labels along the star, which is A3 as descent rather than as a premise.

If H-HOL fails, the computed \(\mathfrak{hol}\) and its invariant subspaces are themselves the decisive structural datum (e.g. \(\mathfrak{hol}=\mathfrak{su}(5)\) gives a GUT-type no-go for native SM reduction on this complex).

The finite spectral triple is then derived on the reduced data (Block E). Orientation and family are recomputed with the correct operators (Block F). The transition mechanism gets a native deformation space through the source χ_k functional (Block G).

Valid negative results are successful outputs. A fabricated connection, selector, grading, algebra, operator or count is not.

## 0.2 S93 baseline (carried; cite by artefact)

| Layer | S93 terminal | S94 treatment |
|---|---|---|
| RANK | `RANK_UNDERDETERMINED[premise-independent d ≥ 5; endpoint-determined d = 4; ordering-dependent identifiability]` | Carried. AD-139 NO: ordering stays symbolic. Block G supplies a native deformation space. |
| LOCAL_MAP | `CANDIDATE_LOCAL_MAP` (collar); exclusion BLOCKED (χ is a region functional) | Regional event \(\Pi_{k,r}:U\to U/E\) and foliation quotient (G) |
| CAPACITY | Triad: pre REINDEXED, post CONDITIONAL, direct NOT_DERIVED | Carried; χ-shape expansion (G) |
| TENSOR | FRAME_LABELLED; X-UTENSOR extension | AD-141 CANDIDATE ONLY |
| OP19 | Corrected: 196/798; d = 3 theorem | Selector-separation theorem (G) |
| A3 | `A3_PREMISE[GIT polarity mismatch; closed orbit = max isotropy; gluing countermodel]`; multi-line 68/71, 3 uncertified | AD-142 certification; GIT retired; holonomy / descent / stabiliser / Gram routes (B, C) |
| Q-CARRIER | `HOM_NO_GO` (vacuous under product action, M5); Clifford conditional on ι | Holonomy-derived Q (B); spinorial functor (D); ι branch conditional (AD-140) |
| BUNDLE/CONNECTION | `NO_GO` (mislabelled, M4) | Kato/Berry connection (B) |
| ORIENTATION | `ORIENTATION_NOT_DERIVED` (non-unitary det, M6) | Spin-lift / Pfaffian sign of the unitary holonomy (F) |
| SPECTRAL_TRIPLE | `DF_NONZERO NOT_DERIVED` (method-invalid, M3); KO 6; Yukawa 4 doublet / 7 triplet | Full repair (E) |
| FAMILY | `FAMILY_UNDERDETERMINED[missing kernel theorem]` | Kernel of the twisted discrete Dirac operator (F) |
| STRATIFICATION | k = 5 BLOCKED ("needs ℚ(ζ₅)": wrong reason, M8) | Integer inner grading (H) |
| SST-93 | STRICT and SPLIT_ALL `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` | Recompute |

## 0.3 Hard core, endpoint, firewall

Carried unchanged:
- AD-120;
- endpoint \(r\le D-4\) (Rule 80);
- \(r_{\rm direct}\) vs \(m_{\rm cascade}\) (Rules 84, 98);
- the six quantities \(n_{\rm enc}, n_{\rm geom}, n_{\rm large}, n_{\rm retrig}, N_{\rm events}, n_{\rm peaks}\), never identified with each other;
- the numerology firewall: no rates, masses, couplings or cosmological numbers; Yukawa entries stay symbolic.

Convention AD-121: \(D=k\), \(n=D-1\).

## 0.4 Status vocabulary additions

**Connection:**
- `CONNECTION_NATIVE[Kato | Berry]`
- `HOLONOMY_ALGEBRA[dim; decomposition]`
- `HOL_REDUCTION[S(U2×U3); Q derived]`
- `HOL_NO_REDUCTION[hol ⊇ …]`
- `DESCENT[labels parallel | obstruction]`

**A3:**
- `A3_DERIVED[holonomy | descent | stabiliser]`
- `A3_EQUIVALENT_TO[premise]`
- `A3_PREMISE`
- `CATALOGUE_CERTIFIED[71/71]`

**Carrier:**
- `CLIFFORD_FUNCTOR[native | conditional]`
- `COMMON_SUBGROUP[…]`
- `PS_BRANCH_CONDITIONAL[ι supplied]` (never closes the native gate, AD-140)

**Spectral:**
- `GAMMA_NATIVE[candidate]`
- `AF_DERIVED[…]`
- `FIRST_ORDER_KERNEL[dim]`
- `DF_NONZERO[derived]`
- `HIGGS_FROM_FLUCTUATION[doublet count]`
- `LEPTOQUARK_EXCLUDED[first order]`
- `METHOD_INVALID[S93 task]`

**Transition:**
- `CHI_SHAPE_EXPANSION[order]`
- `MORSE_INDEX[mult]`
- `SPECTRAL_FLOW[crossing pattern]`
- `MODE_DIRECTION_MAP[native | absent]`
- `REGIONAL_EVENT`
- `FOLIATION_QUOTIENT[integrable; Hausdorff; bundle-like]`

All earlier labels are carried.

## 0.5 Anti-laundering rules — Rules 105–116

- **Rule 105 — Transport is not transition.** Holonomy ≠ id is curvature, not cocycle failure. Bundle cocycles are tested on transition functions of local trivialisations; connections are tested by metric compatibility, unitarity and curvature. Mixing the two is a verifier failure (M4).
- **Rule 106 — Unitary transport only.** Transport between fibres uses the polar part \(U_{yx}=P_yP_x(P_xP_yP_x)^{-1/2}\) of native projector products (Kato). Raw projection products are reported as `NON_POLAR` and never feed orientation, holonomy or connection claims.
- **Rule 107 — Holonomy reduction is computed, not chosen.** \(\mathfrak{hol}\) is the Lie algebra generated by native holonomies (Ambrose–Singer: plus curvature transported). An invariant subspace counts only if computed from \(\mathfrak{hol}\); no subspace is supplied. If several invariant 2-planes exist, Q is *not* derived.
- **Rule 108 — Real first-order computations.**
  - The order-zero and first-order conditions \([a,Jb^*J^{-1}]=0\) and \([[D,a],Jb^*J^{-1}]=0\) are solved as linear systems over a spanning set of \(A_F\) (identity excluded as vacuous).
  - The solution space comes from that system; no constraint list may be hard-coded.
  - The verifier recomputes the kernel independently (M3).
- **Rule 109 — D_F symmetry is computed.** D_F is required only to be self-adjoint, Γ-odd, \(JD=\epsilon' DJ\) (KO table) and first-order. Its invariance group is an *output*. Imposing \(G_{\rm SM}\)- or \(SU(2)\times U(1)\)-invariance on D_F is forbidden.
- **Rule 110 — Grading provenance.** \(\Gamma_F\) is computed from native data (e.g. \(\Lambda(R_Q)\), \(R_Q=-1_Q\oplus1_{Q^\perp}\), or another native involution), and every candidate is reported. A grading chosen because it yields Yukawas is a Rule 110 breach.
- **Rule 111 — Algebra provenance.** \(A_F\) is derived from native (L, Q, h, J) data. The enveloping algebra of a gauge group is not an \(A_F\) candidate unless derived. External classifications (Chamseddine–Connes, Krajewski diagrams) are `EXTERNAL_COMPARATOR` only.
- **Rule 112 — Retired selectors.** GIT / Hilbert–Mumford stability, closed orbits, maximum isotropy, moment-map norms, DEG, simple rank/degree selectors and derived-Tor refinements cannot select A3 (M7, Rule 90). Any functional minimised by the constant label map is a selector only if it is native and its minimisation is *forced* by a derived dynamics, never by fiat.
- **Rule 113 — Conditional branches stay typed.**
  - A supplied ι (AD-140), the X-UTENSOR (AD-141) and the relax-before-re-trigger ordering (AD-139) live in separately typed branches.
  - Their results carry `CONDITIONAL[...]` through every downstream layer and never close a native gate.
  - Exhaustive claims need complete catalogues (AD-142).
- **Rule 114 — Shape-expansion provenance.** χ_k is used exactly as in the source (quote, blob, line). The deformation space and its parametrisation are declared. Volume preservation is imposed only if the source fixes it; otherwise both families are reported. Unstable modes map to spatial directions only through a proved map (principal axes of the deformation tensor), never by naming.
- **Rule 115 — Release fixpoint (M2).**
  - Documents are regenerated after the final verifier and committed.
  - The verifier is rerun on the committed tree until committed = fresh (R96).
  - No release claim may name a verifier count that the committed report does not show.
- **Rule 116 — Upload size and completeness (M1).**
  - No tracked file may exceed 20 MiB; `mathematics-coverage.json` is sharded or generated, and the coverage test is unchanged in content.
  - The public check lists every missing or stale CONTENT path by name, and a missing content file fails the check.

## 0.6 Do not repeat except as regression

Do not repeat:
- S93 Blocks B–D (rank, collar, capacity, OP19);
- S93 Block E GIT computations;
- S83 incidence tables;
- S86 NPU census;
- S78 maximum isotropy;
- the Λ(5) × Gr(2,5) index table;
- Hom computations under the product action.

Cite them.

---

# 1. INPUT STATE, PREFLIGHT AND PROVENANCE

## 1.1 Repository

Re-fetch and record every SHA in full. At prompt preparation, the public head was `347962fcba53dc4e9b1c18d2accf6cce1920dfdf` (parent `0608b0b4…`). Compared with S93-FINAL `71334619600519c82f1e19df27262c854705c25b` (tree `241e61fea299010b4c55efb53d51c2c60af849e3`), the CONTENT differences are:
- `mathematics-coverage.json` is the S92 blob `6ef048e1…`, which lacks the 1,974 S93 lines;
- `docs/audit/inputs/Session92_audit.md` is absent;
- `docs/prompts/SESSION93_PROMPT_T6871-T7040.md` is absent.

The remaining differences are:
- DOTFILE: `.gitattributes` missing, `.gitignore` old;
- EXTRA: `pax_global_header`;
- MODE: 100 changes.

**S94-MERGE** is a two-parent merge of the actual public head and `71334619` that keeps the S93-FINAL tree.

## 1.2 Session 93 chain

| Ref | Commit |
|---|---|
| MERGE | `c6f41162d0fd127779bddc78ee09301cd5911a5a` |
| PREREG | `b792258a2bbe4ebc68393ebec19accaaf64e4fd5` |
| FLOW | `74994b5a9b6175035dc2cb12554c2037b8a9e589` |
| RESULTS | `d00c3eb83bb8565036fdd23dcd2872adb25f0e3d` |
| VERIFY | `4ab3e113ed5c660bd2263f1a060ab6459e52d050` |
| FINAL | `71334619600519c82f1e19df27262c854705c25b` |

**Audit reproduction:**
- focused 9/0;
- independent 29/29;
- verifier 117/118 at FINAL (R96, M2);
- mutants 83/83.

Session 87 is void (AD-86).

## 1.3 Audit findings binding on S94

M1–M10 from `Session93_audit.md`:

| ID | Short form | Tasks |
|---|---|---|
| M1 | Incomplete public upload; coverage file near the 25 MiB web limit | T7043, T7202–T7203 |
| M2 | T7033 stale verdict; R96 fails at FINAL | T7045, T7204 |
| M3 | D_F = 0 is method-invalid (hard-coded first-order kernel, particle/antiparticle Γ, imposed G_SM invariance, enveloping-algebra A_F) | T7046, Block E |
| M4 | Cocycle failure is curvature; raw projection transport is non-unitary | T7046, Block B |
| M5 | Hom no-go vacuous under product action | T7047, Block D |
| M6 | Orientation from non-unitary determinant has no Z₂ content | T7047, Block F |
| M7 | A3 is maximally GIT-unstable for every symmetric linearisation: retire GIT | T7047, Block C |
| M8 | E₈/ℤ₅ grading is inner, so the bracket is integral (ℚ(ζ₅) not needed) | T7181–T7184 |
| M9 | Duplicate rows in `STRATIFICATION_S93.md` | T7047, T7200 |
| M10 | χ_k is a native region functional, so a shape expansion is available | Block G |

## 1.4 Required inputs

**S93 deliverables:**
- `Session93{A3,Bundle,Carrier,Rank,Local,Capacity,Terminal}.java`;
- evidence `session93/*`, tools `session93/*`;
- the block documents.

**S77, S83, S86 and S89–S92 star, building and orientation data:**
- the 81 vertices with \(L_x\);
- the 129 edges, 94 triangles and 65 fundamental cycles;
- the 84-star catalogue.

**S74/S77 spectral and sector data:**
- W six sectors;
- the anomaly code.

**Texts (quote by blob and line; no amendment):**
- CCDR v7.10 `6ed06504`: §§1.1, 3.1, 3.6, 3.7, OP19, OP20;
- Synthesis v3.9 `9ac4bba1`, including the statement that its seven-stage SM derivation is a separate subprogramme.

---

# 2. AUTHOR DECISIONS

`docs/audit/AUTHOR_DECISIONS_S94.json`:
- AD-1–138 carried;
- AD-139–142 answered (below);
- AD-130 and AD-85 pending.

## 2.1 Answered by the author (binding)

| AD | Answer |
|---|---|
| **AD-139** | **NO.** No native \(O_{\rm term}\) ordering. AD-133 stays a symbolic ordering; relax-before-re-trigger identifiability is a conditional result. Promotion needs a derivation from the transition dynamics. |
| **AD-140** | **NOT YET.** A supplied ι is allowed only in a separately typed conditional-feasibility branch. It never closes the native physical→Q gate and is never a derived premise. The native branch must derive ι or an equivalent map. |
| **AD-141** | **CANDIDATE ONLY.** X-UTENSOR may be investigated as a route to a covariant occupancy tensor. It is not a capacity premise or a direct-rank selector until tensor derivation, frame covariance, overlap consistency, degeneracy handling and an independent capacity relation are all established. |
| **AD-142** | **YES.** The 3 uncertified multi-line stars must be certified before any exhaustive A3-exclusion claim. Keep "13/13 one-line unstable". Until then, report 68/71 destabilised and 3 unresolved. |
| **Governance** | No decision promotes a conditional result, a supplied structure or an incomplete catalogue to a native derivation. Native, conditional and unresolved results stay in separate typed branches. |

## 2.2 New for S94 (defaults apply)

| AD | Question | Default |
|---|---|---|
| **AD-143** | The induced Kato/Berry connection on \(L\to OG^+(5,10)\) | **CANDIDATE_NATIVE.** Admissible as native once all projectors come from native \(L_x\) data. The discrete transport is polar (Rule 106). |
| **AD-144** | Native finite grading \(\Gamma_F\) | Computed from native involutions (e.g. \(\Lambda(R_Q)\), \(\Lambda(-1)\), Clifford volume elements); every candidate is reported; none is chosen for its result. |
| **AD-145** | Finite algebra \(A_F\) | Derived from (L, Q, h, J). Primary candidate: \(\mathbb C\oplus\mathbb H_Q\oplus\mathrm{End}(Q^\perp)\), with \(\mathbb H_Q=\mathbb R\)-span of \(SU(Q)\) and the representation derived from the Λ-functor. The Chamseddine–Connes classification is EXTERNAL_COMPARATOR. |
| **AD-146** | χ_k shape expansion | Source χ_k as written, with declared deformation families; CANDIDATE_DYNAMICS until the source fixes the deformation space. |
| **AD-147** | GIT for A3 | **Retire** as a selector (M7); regression only. |
| **AD-148** | `mathematics-coverage.json` | Sharding allowed; the coverage-manifest test is unchanged in content. |

Ask AD-149 onward only for genuine decisions.

---

# 3. MATHEMATICAL TARGETS

## 3.1 Native connection and holonomy reduction (Block B) — the central test

1. **Projectors.** \(P_x\) is the orthogonal projector of \(\mathbb C^{10}\) (or the 16) onto \(L_x\), from native data at all 81 vertices. Hermitian form h: native, with quoted provenance.
2. **Kato transport.** \(U_{yx}=P_yP_x(P_xP_yP_x)^{-1/2}\) on \(L_x\to L_y\) (Rule 106).
   - Unitarity on every edge where \(P_xP_y|_{L_x}\) is invertible (S93: 127/129).
   - The two singular edges are characterised exactly (dim of \(L_x\cap L_y^\perp\)).
   - Continuum limit: \(\nabla=P\,d\) (Berry), with curvature \(F=P\,dP\wedge dP\,P\).
3. **Holonomy.**
   - The holonomy on all 94 triangles and 65 fundamental cycles, as elements of \(U(L_x)\).
   - **\(\mathfrak{hol}_x\)** = the Lie algebra generated by \(\log\) of the holonomies (plus transported curvature at the base vertex). Compute its dimension, its decomposition, and its invariant subspaces of \(L_x\cong\mathbb C^5\).
4. **Reduction test (H-HOL).**
   - Is there a *unique* \(\mathfrak{hol}\)-invariant 2-plane \(Q_x\)? Is \(\mathfrak{hol}\subseteq\mathfrak s(\mathfrak u(2)\oplus\mathfrak u(3))\)? Does \(Q_x\) coincide with the S83/P7 label line \(N(y)\) (compared *after* derivation, Rule 91)?
   - Possible outcomes: `HOL_REDUCTION[Q derived]`, or `HOL_NO_REDUCTION[hol = su(5) / u(5) / other]`, or a degenerate case (several invariant planes, so not derived).
5. **Descent and A3.** If \(Q\) is \(\mathfrak{hol}\)-invariant, it is parallel, and labels transported along edges agree. Test whether parallel transport maps \(N(y)\) to \(N(y')\) on the star, and whether this forces equal labels on overlaps (the missing S83 two-patch datum).
6. **Gauge content.**
   - Restrict ∇ to the reduced bundle: curvature components in \(\mathfrak{su}(3)\), \(\mathfrak{su}(2)\) and \(\mathfrak u(1)\).
   - Action on \(\Lambda^{\rm even}L\) (the 16).
   - Compare with the S86 identity transport and the twisted W(D₅) (AD-114, comparator).
7. **Spin lift.** Lift each loop holonomy to Spin(10) on the 16. The lift sign is a ℤ₂ cocycle, which feeds Block F.

## 3.2 A3 alternatives (Block C)

- **AD-142 certification:** certify the 3 multi-line stars with no family witness (exact Hilbert–Mumford over all 1-PS, or a proof), as **regression** of the retired selector. Report 71/71, or the exact residue.
- **Whole-star stabiliser theorem:** for every star, compute \(\mathrm{Stab}_{\mathfrak u(5)}(\{N(y)\})\) (intersection) and the algebra *generated* by the label stabilisers (sum). Conjecture to prove or refute: the intersection is \(\cong\mathfrak s(\mathfrak u(2)\oplus\mathfrak u(3))\) iff A3; the generated algebra is \(\mathfrak{su}(5)\) for multi-line stars. This decides whether "drop A3 and use the whole star" can yield the SM algebra.
- **Descent:** formalise overlap data carrying a common label as a native descent datum from the Block B connection. Test the S83 two-patch configuration under transported labels.
- **Plücker–Gram:** \(G_{yz}=h(p(N_y),p(N_z))\) with h induced on \(\Lambda^2L\). A3 ⇔ rank G = 1 (prove). Record it as a restatement unless a native mechanism forces rank 1 (Rule 112).
- **GIT retirement:** the structural theorem that the constant label configuration is unstable for every positive symmetric weight (\(\sum\dim P_i\cap U=2k>4k/5\)). Close the Route A ledger.

## 3.3 Physical → P7 carrier through a shared spinorial structure (Block D)

1. **Scope of the no-go.** Under the product action, Schur gives zero, so the no-go is vacuous (M5). State the correct scope.
2. **Homomorphisms.** Classify the homomorphisms \(\mathrm{Spin}(n)\to SU(5)\) and \(\mathrm{Spin}(n)\to\mathrm{Spin}(10)\) (n = 2, 3, 4) up to conjugacy, together with the induced decompositions of \(\mathbb C^5\) and the 16. Which homomorphisms fix a unique 2-plane?
3. **Clifford functor.**
   - Can a Clifford module of \(S_x\) (real, rank n, AD-130) be mapped *natively* into the P7 spinor module (16), e.g. through a native real form \(\mathbb R^{10}\) underlying \(OG(5,10)\)?
   - Derive the map or prove its absence. This is the native route to ι.
4. **Pati–Salam branch (AD-140, conditional only).**
   - With ι supplied: \(\mathbb R^{10}=\iota(S_x)^{(4)}\oplus\mathbb R^6\) gives \(\mathrm{Spin}(4)\times\mathrm{Spin}(6)\cong SU(2)^2\times SU(4)\).
   - Compute the induced Q candidates and their compatibility with Block B's \(Q\).
   - Label `PS_BRANCH_CONDITIONAL[ι supplied]`.
5. **Holonomy compatibility.** If Block B derives Q, test whether the physical rotations (via any native homomorphism) commute with \(\mathfrak{hol}\). The result is a common-subgroup theorem or its failure.

## 3.4 Finite spectral triple, repaired (Block E)

1. **METHOD_INVALID.** Reclassify S93 T7002, T7003, T7004 and T7006. Reproduce the S93 numbers under the old constraints as a regression only.
2. **H_F.** \(H_F=W\oplus\bar W\), \(W=\Lambda^{\rm even}L\), with sectors from the reduced structure (Q from Block B if derived, else the P* premise, labelled).
3. **Grading candidates (AD-144).**
   - \(\Gamma_1=\Lambda(R_Q)\oplus(-\overline{\Lambda(R_Q)})\), where \(R_Q\) is −1 on Q: doublet-count parity, which commutes with \(S(U2\times U3)\);
   - \(\Gamma_0\) = particle/antiparticle (S93);
   - others found natively.

   For each, give the KO-dimension from \((J^2, J\Gamma)\).
4. **Algebra (AD-145).**
   - \(A_F=\mathbb C\oplus\mathbb H_Q\oplus\mathrm{End}(Q^\perp)\), derived. Show that \(\mathbb H_Q\) is canonical (real span of \(SU(Q)\), independent of phase).
   - The representation on W and \(\bar W\) is derived from the Λ-functor and J.
   - Order zero, as a computed linear system (Rule 108).
5. **First-order kernel.** Solve for all self-adjoint, Γ-odd, \(J\)-compatible \(D\) with \([[D,a],Jb^*J^{-1}]=0\) over a spanning set of \(A_F\). Report the dimension, a basis, and the block structure (Yukawa W→W blocks, Majorana W→\(\bar W\) block).
6. **Higgs.**
   - Inner fluctuations \(\sum a_i[D,b_i]\): their representation content.
   - Is there exactly one \((1,2)_{\pm1/2}\) doublet?
   - Are colour-triplet (leptoquark) scalar fluctuations excluded by first order (`LEPTOQUARK_EXCLUDED`)?
7. **Yukawa.** The Yukawa structure of D: which sector pairs couple, recomputed with the true kernel. The S93 "7 triplet couplings not excluded" is re-tested.
8. **Gauge group.** \(SU(A_F)\) with the unimodularity condition gives \(G_{\rm SM}\) up to a finite group (computed).
9. **Anomalies.** Anomaly cancellation per generation (regression).
10. **Spectral terminal.**
    - Outcome: `DF_NONZERO[derived]` + `HIGGS_FROM_FLUCTUATION[n]` + `LEPTOQUARK_EXCLUDED`, or the exact blocker.
    - Conditionality on Q (native from B, or P*) is carried.

## 3.5 Orientation and family (Block F)

- **Orientation:**
  - the det and Pfaffian of the *unitary* holonomy on the 16 (phases, not positive reals);
  - the spin-lift sign cocycle (B7);
  - the spectral flow of a native Dirac-type operator family around cycles.

  Test reproduction of SAME_ROLE −1 on 94 triangles and 65 cycles. Rule 103: \(w_1\) is distinct from the local system.
- **Family:**
  - The discrete Dirac operator on the star complex, twisted by the Block B connection on the 16.
  - Compute its chiral kernel and cokernel *as representations* (not the index alone), and the common multiplicity over the full generation.
  - Kernel theorem or `FAMILY_UNDERDETERMINED[missing]`.
  - No flux, no "three directions ⇒ three families", no index-as-count (Rule 95).

## 3.6 Transition mechanism (Block G)

1. **χ_k.** Quote the source definition of χ_k(V). Declare the deformation families: the volume-preserving log-extent family \(\sum s_i=0\); general symmetric strain.
2. **Shape expansion.**
   - Compute \(\chi_k\) to fourth order around boxes, balls and ellipsoids: gradient, Hessian \(H_k\), cubic \(C_k\), quartic \(D_k\), symbolically.
   - Does a native cubic sign exist (the S93 T6900 gap)?
3. **Spectral flow.**
   - Track the eigenvalues of \(H_k\) as the region approaches saturation along the source growth.
   - Simple vs degenerate crossing; **Morse index at saturation**.
   - Isotropic degeneracy and its splitting by anisotropy.
4. **Mode → direction.** The principal axes of a deformation tensor give the spatial directions: prove the map from unstable mode to \(E_{\rm coll}\), or record `ABSENT`.
5. **Regional event.**
   - \(\chi_k(U)\ge1\), \(\Pi_{k,r}:U\to U/E\); the post-event regional capacity.
   - Re-trigger conditions as regional statements (replaces the pointwise exclusion, T6915).
6. **Foliation quotient.** For candidate \(E\subset TV\) of rank r:
   - integrability (Frobenius);
   - regularity, compact leaves, Hausdorff leaf space;
   - a bundle-like metric.

   Show that a direct rank-r quotient differs from composed lower-rank quotients exactly when … (prove). Regression on the S85 contact, radial and non-Hausdorff examples.
7. **OP19 selector separation.**
   - The occupancy functional (source contraction) and the residual isoperimetric functional are derived independently.
   - A stratified theorem on when their minimisers agree, disagree or are degenerate; degeneracy is a multi-direction candidate.
   - The polarisation-reconstructed \(U_{ab}\) (all frames) is the only tensor source (AD-141).
8. **Fibre topology.** Can a native reflection involution on the fold fibre be derived? Report fixed points; the induced boundary condition; one chiral zero mode or not. \(S^1/\mathbb Z_2\) is never used because it yields chirality.

## 3.7 Common-origin gate and synthesis (Block H)

- **E₈/ℤ₅ (M8):**
  - the integer inner grading via a coweight;
  - an integral Chevalley / Frenkel–Kac bracket \(g_1\times g_1\to g_2\);
  - the Cartan subspace;
  - nilpotent orbits as far as feasible.

  This is classification only (Rule 90).
- **Common-origin theorem gate.** Synthesis v3.9 treats the SM derivation as a separate subprogramme. A common CCDR origin requires a typed theorem linking the Block G transition output (\(E_{\rm coll}\), fibre topology) to the Block B–E SM objects. Compute which links exist; the result is `COMMON_ORIGIN[links]`, or `SEPARATE_PROGRAMMES[missing link]`.
- **SST-94:** STRICT governing; SPLIT_ALL separate; gate v29; the diagram comes from T-verdicts.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Focus |
|---|---|---:|---|
| A | T7041–T7055 | 15 | Preflight, S94-MERGE, errata M1–M10, ADs, rules 105–116, prereg |
| B | T7056–T7080 | 25 | Kato/Berry connection, holonomy algebra, Ambrose–Singer reduction, descent, gauge content, spin lift |
| C | T7081–T7100 | 20 | A3: AD-142 certification, stabiliser theorem, descent, Plücker–Gram, GIT retirement |
| D | T7101–T7120 | 20 | Spinorial carrier: no-go scope, homomorphisms, Clifford functor, PS branch (conditional), compatibility |
| E | T7121–T7145 | 25 | Spectral triple repair: Γ_F, A_F, first-order kernel, D_F, Higgs, leptoquarks, Yukawa, SU(A_F), anomalies |
| F | T7146–T7160 | 15 | Orientation from unitary holonomy and spin lift; family kernel of the twisted Dirac operator |
| G | T7161–T7180 | 20 | χ_k shape expansion, spectral flow, mode→direction, regional event, foliation quotient, OP19 separation, fibre topology |
| H | T7181–T7210 | 30 | E₈/ℤ₅ integer grading; common-origin gate; SST-94; verification; release fixpoint; coverage sharding |
| **Total** | **T7041–T7210** | **170** | |

All task IDs are unique. ★ marks a critical task, which needs a terminal verdict (Rule 55).

## Block A — preflight, S94-MERGE, errata M1–M10, decisions, rules 105–116, preregistration (T7041–T7055; 15 tasks)

**T7041 — Branch and input snapshot.** Record the branch, actual HEAD, parents, tree, public HEAD, runtimes, operation and graph counts, and the pointer, all with full SHAs. Expected public HEAD: `347962fc…` (refetch; do not assume).

**T7042 — S93 bundle verification.** Verify the bundle and resolve S93 MERGE…FINAL `71334619` (tree `241e61fe`), refs session80–86 and 88–93, and the tags.

**T7043 — S94-MERGE (M1).** A two-parent merge of the actual public head and `71334619` that keeps the S93-FINAL tree. It restores `mathematics-coverage.json` (S93 blob), `docs/audit/inputs/Session92_audit.md`, `docs/prompts/SESSION93_PROMPT_T6871-T7040.md`, `.gitattributes`, `.gitignore` and the modes, and removes `pax_global_header`. Record the CONTENT / DOTFILE / MODE / EXTRA classes **by path**.

**T7044 — Baseline reproduction.** - Focused S93 test plus coverage (9/0).
- `check_independent93` 29/29.
- `verify_session93`: record 117/118 with the R96 failure (M2) honestly, together with the mutants.
- `all1880` NPE scope.
- CI_NOT_RUN unless run.

**T7045 — Errata M1–M2.** `ERRATA_S93_IN_S94.md`: the incomplete upload (paths listed); the stale T7033 row and the R96 failure at FINAL. The S93 record is immutable; corrections go only into S94 records.

**T7046 — Errata M3–M4.** Reclassify T7002, T7003, T7004 and T7006 as `METHOD_INVALID`, giving the exact code lines and the reason for each:
- (a) the hard-coded first-order constraint list;
- (b) the particle/antiparticle Γ;
- (c) imposed G_SM-invariance of D_F;
- (d) the enveloping-algebra A_F.

Reclassify T6993, T6994 and T6998 as `MISLABELLED[curvature; non-polar transport]`. AD-116 scope: raw projection transport only.

**T7047 — Errata M5–M10.** - **M5:** Hom no-go vacuous under the product action.
- **M6:** the orientation determinant is non-unitary.
- **M7:** the GIT polarity mismatch is structural.
- **M8:** E₈/ℤ₅ grading is inner, with an integral bracket.
- **M9:** duplicate STRATIFICATION rows.
- **M10:** χ_k shape route.

**T7048 — AD file.** `AUTHOR_DECISIONS_S94.json`: AD-1–138 carried; AD-139–142 ANSWERED_BY_AUTHOR (verbatim, with the governance rule); AD-130 and AD-85 pending; AD-143–148 defaults.

**T7049 — ★ Rulebook 105–116.** Implement rules 105–116 in the verifier with positive and negative tests:
- transport vs transition;
- polar transport;
- computed invariant subspaces;
- recomputed first-order kernel;
- D_F symmetry as output;
- grading and algebra provenance;
- retired-selector blacklist (GIT added);
- typed conditional branches;
- shape-expansion provenance;
- release fixpoint;
- file-size and upload completeness.

**T7050 — ★ Freeze data.** Freeze by hash:
- the 81 vertices with \(L_x\) and native projectors;
- the 129 edges, 94 triangles, 65 cycles and 16 complexes;
- the 84-star catalogue plus the 3 uncertified stars;
- the S83 two-patch configuration;
- W sectors;
- S93 rank/collar/OP19 data (regression);
- source χ_k quotes.

**T7051 — ★ Freeze PR-CONN94 and PR-A3-94.** Freeze:
- the Kato transport formula;
- the holonomy-algebra algorithm (Lie closure, base point, tolerance-free exact arithmetic or certified intervals);
- the H-HOL decision table;
- descent tests;
- stabiliser and Gram definitions;
- the AD-142 certification method.

**T7052 — ★ Freeze PR-CARRIER94 and PR-SPEC94.** Freeze:
- the homomorphism classification scope;
- the Clifford-functor admissibility conditions;
- the PS conditional branch typing;
- the Γ candidate list rule (all native involutions found by the declared search);
- the A_F derivation;
- the first-order linear-system specification;
- fluctuation and leptoquark tests;
- **acceptance tests for every SM link**.

**T7053 — ★ Freeze PR-TRANS94.** Freeze:
- the χ_k quote;
- the deformation families;
- the expansion order;
- the growth path for spectral flow;
- the mode→direction map criterion;
- the regional event definition;
- the foliation conditions;
- the OP19 separation classes;
- the fibre-involution derivation criterion.

**T7054 — ★ Freeze PR-GATE-29, ledger and DAG.** - Truth tables for the new layers (CONNECTION, A3, CARRIER, SPECTRAL, ORIENTATION, FAMILY, TRANSITION, COMMON_ORIGIN).
- 170 tasks, stars and an acyclic dependency graph.

**T7055 — ★ S94-PREREG (git-verified).** Commit all PR files, the errata, the AD file and the ledger. No `groupimp/src/main` change. PREREG must be an ancestor of FLOW. Disclose any exploratory runs.


## Block B — native Kato/Berry connection, holonomy algebra, Ambrose–Singer reduction (H-HOL), descent, spin lift (T7056–T7080; 25 tasks)

**T7056 — ★ Native projector field.** Build \(P_x\) (orthogonal projector onto \(L_x\)) at the 81 vertices from native data. Quote the provenance of h. Prove \(P_x^2=P_x=P_x^*\) and rank 5.

**T7057 — ★ Kato transport.** Implement \(U_{yx}=P_yP_x(P_xP_yP_x)^{-1/2}\) restricted to \(L_x\), in exact or certified arithmetic. Prove unitarity on every invertible edge (expect 127/129) and \(U_{xy}=U_{yx}^{-1}\).

**T7058 — ★ Singular edges.** Characterise the two non-invertible edges: \(\dim(L_x\cap L_y^{\perp})\) and their position in the complex. Holonomy is defined only on cycles avoiding them, or through a declared regularisation (reported separately).

**T7059 — ★ Chart independence.** The transport is independent of basis choices in \(L_x\), \(L_y\) (it depends only on the projectors). Certify this on all edges.

**T7060 — ★ Continuum connection.** Symbolically: \(\nabla=P\,d\) on the tautological bundle over \(OG^+(5,10)\), with curvature \(F=P\,dP\wedge dP\,P\). Prove that the Kato transport is the discrete parallel transport of \(\nabla\) to second order along geodesic edges.

**T7061 — ★ Triangle holonomies.** The holonomy \(\in U(L_x)\) on all 94 triangles: eigenphases, determinant phase, and \(\dim\ker(\mathrm{hol}-1)\).

**T7062 — ★ Cycle holonomies.** The same on the 65 fundamental cycles, all transported to a common base vertex.

**T7063 — ★ Holonomy algebra.** \(\mathfrak{hol}_x\) = the Lie closure of \(\{\log\mathrm{hol}_\gamma\}\) (principal logs, certified) at the base vertex. Report its dimension and structure (semisimple part, centre).

**T7064 — ★ Invariant subspaces.** Decompose \(L_x\cong\mathbb C^5\) under \(\mathfrak{hol}_x\): irreducible summands, their dimensions and the multiplicity of each isotypic component.

**T7065 — ★ Base-point independence.** Conjugation along paths maps \(\mathfrak{hol}_x\) to \(\mathfrak{hol}_{x'}\) on all vertex pairs; certify it.

**T7066 — ★ H-HOL decision.** Is there a unique \(\mathfrak{hol}\)-invariant 2-plane \(Q_x\), with \(\mathfrak{hol}\subseteq\mathfrak s(\mathfrak u(2)\oplus\mathfrak u(3))\)? Outcome: `HOL_REDUCTION[Q derived]`, `HOL_NO_REDUCTION[hol = …]` or `DEGENERATE[k invariant planes]` (Rule 107).

**T7067 — ★ Comparison with P7 labels.** Only after T7066: compare the derived \(Q_x\) with the P7 / S83 label \(N(y)\) at every vertex. Equality is a result, never an input (Rule 91).

**T7068 — ★ Star-subcomplex holonomy.** Holonomy algebras restricted to each star's subcomplex (84 stars) and to the S83 patches. Does the reduction hold locally where it fails globally, or the reverse?

**T7069 — ★ Descent.** If \(Q\) is parallel, test whether transported labels agree, i.e. whether \(U_{yy'}N(y)=N(y')\) along star edges, and whether this forces a common label on overlaps.

**T7070 — ★ Two-patch under transport.** Apply T7069 to the S83 two-patch configuration. Does transport force the missing overlap label (A3 by descent), or does the countermodel survive with a non-parallel label?

**T7071 — ★ Reduced bundle and curvature.** If reduced: curvature components in \(\mathfrak{su}(3)\), \(\mathfrak{su}(2)\) and \(\mathfrak u(1)\) on each triangle, and which are non-zero. If not reduced: curvature components outside \(\mathfrak s(\mathfrak u(2)\oplus\mathfrak u(3))\) relative to the best candidate.

**T7072 — ★ Action on the 16.** The induced connection on \(\Lambda^{\rm even}L\) and its sector content under \(\mathfrak{hol}\).

**T7073 — ★ Comparators.** Compare with the S86 identity transport and the twisted W(D₅) (AD-114, PARTIAL); unitary holonomy can now be compared.

**T7074 — ★ Spin-lift cocycle.** Lift each loop holonomy to Spin(10) on the 16. The sign cocycle \(\epsilon(\gamma)\in\{\pm1\}\) on triangles and cycles goes to Block F.

**T7075 — ★ Discrete Ambrose–Singer.** Prove that on the complex the algebra generated by the loop holonomies equals the algebra generated by the transported triangle curvatures (or the exact discrepancy).

**T7076 — ★ Complex robustness.** Repeat T7063–T7066 on the 16 complexes (S93 T6981). Is the outcome complex-independent?

**T7077 — Lean and formal certificates.** Unitarity identities, finite Lie-closure certificates and invariant-subspace certificates where finite.

**T7078 — Independent recomputation.** Python, without session code: the projectors, Kato transport, holonomies, Lie closure and invariant subspaces.

**T7079 — Provenance rows.** Every Block B verdict.

**T7080 — ★ CONNECTION / HOLONOMY terminal and document.** `CONNECTION_NATIVE[Kato]` + `HOLONOMY_ALGEBRA[…]` + `HOL_REDUCTION` or `HOL_NO_REDUCTION`, with the descent result. Write `CONNECTION_HOLONOMY_S94.md`.


## Block C — A3 alternatives: AD-142 certification, whole-star stabiliser theorem, descent, Plücker–Gram, GIT retirement (T7081–T7100; 20 tasks)

**T7081 — ★ AD-142 star 1.** Exact Hilbert–Mumford over all one-parameter subgroups (weight polytope / Hesselink), or a proof for the first uncertified multi-line star. Regression of the retired selector only.

**T7082 — ★ AD-142 star 2.** The same for the second star.

**T7083 — ★ AD-142 star 3.** The same for the third star.

**T7084 — ★ Catalogue status.** Report `CATALOGUE_CERTIFIED[71/71]` or the exact residue. Keep 13/13 one-line unstable. No exhaustive claim without completeness (Rule 102).

**T7085 — ★ GIT retirement theorem.** Prove for all k and every positive weight vector: a configuration with a common 2-plane U is unstable, since \(\sum\dim P_i\cap U=2k>\tfrac{2}{5}\cdot2k\). Hence GIT cannot select A3 (AD-147). Close the Route A ledger.

**T7086 — ★ Intersection stabilisers.** For every star, compute \(\bigcap_y\mathrm{Stab}_{\mathfrak u(5)}(N(y))\): dimension and structure.

**T7087 — ★ Stabiliser theorem.** Prove or refute that the intersection is \(\cong\mathfrak s(\mathfrak u(2)\oplus\mathfrak u(3))\) iff all labels are equal (A3). Give the dimension drop per extra distinct label.

**T7088 — ★ Generated algebras.** For every star, the algebra generated by \(\{\mathrm{Stab}(N(y))\}\): \(\mathfrak{su}(5)\) for multi-line stars? This is the GUT-type alternative, reported without promotion.

**T7089 — ★ Whole-star route terminal.** Can the multi-line star yield the SM algebra without A3? Result: `NO_GO[intersection shrinks; generated = su(5)]`, or a construction.

**T7090 — ★ Plücker–Gram matrix.** \(G_{yz}=h(p(N_y),p(N_z))\), with h induced on \(\Lambda^2L\) from native h. Compute it on the catalogue.

**T7091 — ★ A3 ⇔ rank one.** Prove rank G = 1 ⇔ A3. Report the Gram spectra of the multi-line stars.

**T7092 — ★ Gram forcing.** Search for a native mechanism forcing rank 1 (e.g. G as a reduced state of a native pure state). Otherwise record `RESTATEMENT_ONLY` (Rule 112).

**T7093 — ★ Descent datum.** Formalise native overlap data with transported labels (from T7069) as a descent datum on the star cover.

**T7094 — ★ Descent on the two-patch.** Apply the T7093 datum to the S83 two-patch configuration (shared with T7070).

**T7095 — ★ Gluing with transported labels.** Prove that local A3 plus the descent datum gives global A3, or construct a stronger countermodel.

**T7096 — ★ Cross-route matrix.** Compare holonomy (B), stabiliser, descent and Gram, with the forcing status of each.

**T7097 — Effect on P7.** Which P7 / L1–L4 premises change.

**T7098 — Lean and independent checks.** Stabiliser dimensions, Gram ranks and certificates for the 3 stars.

**T7099 — Provenance rows.** Every Block C verdict.

**T7100 — ★ A3 terminal and document.** `A3_DERIVED[holonomy | descent]`, `A3_EQUIVALENT_TO[…]` or `A3_PREMISE[reason]`. Write `A3_ROUTES_S94.md`.


## Block D — physical → P7 carrier through a shared spinorial structure (T7101–T7120; 20 tasks)

**T7101 — ★ No-go scope.** Restate the S93 Hom no-go as `HOM_NO_GO[product action]`, with the Schur proof that it is forced by the action assumption (M5).

**T7102 — ★ Spin(n) → SU(5).** Classify homomorphisms for n = 2, 3, 4 up to conjugacy, with the induced decompositions of \(\mathbb C^5\).

**T7103 — ★ Spin(n) → Spin(10).** The same with the induced decompositions of the 16.

**T7104 — ★ Unique invariant 2-planes.** Which homomorphisms fix a unique 2-plane in \(\mathbb C^5\)? Give the list and the proofs.

**T7105 — ★ Native real form.** Derive the real form \(\mathbb R^{10}\) underlying \(OG(5,10)\) from σ (\(L\oplus\sigma L=\mathbb C^{10}\)), together with its quadratic form.

**T7106 — ★ Clifford module of S_x.** The real Clifford module of \(S_x\) (AD-130) and the candidate native maps \(Cl(S_x)\to Cl(\mathbb R^{10})\). List what each requires.

**T7107 — ★ Native ι.** Derive a native embedding \(S_x\to\mathbb R^{10}\) (or an equivalent map), or prove that none exists in the declared class. This is the only native closure of the carrier gate.

**T7108 — ★ PS branch (AD-140).** With ι supplied: \(\mathbb R^{10}=\iota(S_x)\oplus\iota(S_x)^\perp\) gives \(\mathrm{Spin}(4)\times\mathrm{Spin}(6)\) for n = 4; analogous splittings for n = 2, 3. Typed `PS_BRANCH_CONDITIONAL[ι supplied]`.

**T7109 — ★ PS-induced Q.** In the PS branch, the Q candidates induced in \(L_x\) and their uniqueness.

**T7110 — ★ PS vs holonomy Q.** Compare the PS-branch Q with the Block B Q (if derived). The comparison is a result only; it never closes the native gate.

**T7111 — ★ Physical rotations vs hol.** For each native homomorphism (if any), do the physical rotations commute with \(\mathfrak{hol}\)?

**T7112 — ★ Common-subgroup theorem.** State the common subgroup of the physical and P7 symmetry, or `NO_COMMON_SUBGROUP[native]`.

**T7113 — ★ Clifford projection re-evaluated.** Re-run the S93 T6972 construction with a derived ι if one exists; otherwise it stays CONDITIONAL.

**T7114 — ★ Incidence fibre cut.** Does \(\mathfrak{hol}\)-invariance cut the 6-dimensional incidence fibre (T6975) to a point?

**T7115 — ★ Q-CARRIER terminal.** `Q_DERIVED[holonomy | Clifford functor]`, `Q_CONDITIONAL[PS branch]` or `NO_NATIVE_CARRIER[…]`, with the native and conditional branches kept separate.

**T7116 — Non-claims.** Groups are never identified by isomorphism type alone, e.g. \(\mathrm{Spin}(3)\cong SU(Q)\) (Rule 91). The orientation of \(E_{\rm coll}\) does not orient Q.

**T7117 — Lean and formal checks.** Homomorphism branching tables and Clifford identities.

**T7118 — Independent checks.** Branching rules recomputed independently.

**T7119 — Provenance rows.** Every Block D verdict.

**T7120 — Document.** `PHYSICAL_P7_CARRIER_S94.md`.


## Block E — finite spectral triple repaired: grading, derived A_F, true first-order kernel, D_F, Higgs, leptoquarks, Yukawa (T7121–T7145; 25 tasks)

**T7121 — ★ METHOD_INVALID and regression.** Reclassify S93 T7002, T7003, T7004 and T7006 (M3). Reproduce the old numbers under the old constraints and label them as a regression of the invalid method.

**T7122 — ★ H_F sectors.** \(H_F=W\oplus\bar W\), \(W=\Lambda^{\rm even}L\), with sectors relative to Q (derived in B, or the P* premise, labelled). Hypercharges are computed, not assigned.

**T7123 — ★ Γ candidates (AD-144).** Enumerate the native involutions commuting with the reduced structure: \(\Lambda(R_Q)\) (doublet-count parity), \(\Lambda(-1)\), particle/antiparticle, and Clifford volume elements. Give the construction of each.

**T7124 — ★ KO-dimension per Γ.** For each candidate, compute \(J^2\), \(J\Gamma=\pm\Gamma J\) and the KO-dimension (mod 8).

**T7125 — ★ ℍ_Q canonical.** Prove that the real span of \(SU(Q)\) in \(\mathrm{End}(Q)\) is a quaternion algebra independent of phase choices, and native given (Q, h).

**T7126 — ★ A_F derived (AD-145).** \(A_F=\mathbb C\oplus\mathbb H_Q\oplus\mathrm{End}(Q^\perp)\), with the representation on W and \(\bar W\) derived from the Λ-functor and J; every step has provenance.

**T7127 — ★ Order zero.** Solve \([a,Jb^*J^{-1}]=0\) as a computed linear system on a spanning set (Rule 108).

**T7128 — ★ First-order system.** Build the linear system \([[D,a],Jb^*J^{-1}]=0\) for a spanning set of \(A_F\) (identity excluded as vacuous). Unknowns: self-adjoint, Γ-odd D with \(JD=\epsilon'DJ\). **No hard-coded constraints.**

**T7129 — ★ First-order kernel.** Compute the dimension and an explicit basis for each Γ candidate. The verifier recomputes independently.

**T7130 — ★ Block structure.** Decompose the kernel into W→W (Yukawa-type) and W→\(\bar W\) (Majorana-type) blocks, with sector-pair support.

**T7131 — ★ D_F ≠ 0.** `DF_NONZERO[derived; Γ; A_F]` or the exact obstruction.

**T7132 — ★ D_F invariance group.** Compute the subgroup of \(SU(A_F)\) commuting with a generic kernel element, as an output (Rule 109).

**T7133 — ★ Inner fluctuations.** Compute \(\sum a_i[D,b_i]\) over \(A_F\) for a generic kernel D: the fluctuation space and its representation under \(SU(A_F)\).

**T7134 — ★ Higgs content.** The number of \((1,2)_{\pm1/2}\) doublets in the fluctuations: `HIGGS_FROM_FLUCTUATION[n]`.

**T7135 — ★ Leptoquark exclusion.** Are colour-triplet scalar fluctuations absent by the first-order condition? Give a proof or a witness (re-tests S93 T7004).

**T7136 — ★ Yukawa structure.** The sector pairs coupled by the true kernel, compared with S93's 4 doublet and 7 triplet pairs.

**T7137 — ★ Gauge group from A_F.** \(SU(A_F)\) with unimodularity gives \(G_{\rm SM}\) up to a computed finite group.

**T7138 — ★ Anomaly regression.** Per-generation anomaly cancellation on the derived H_F.

**T7139 — ★ External comparator.** Chamseddine–Connes classification (KO 6, \(\mathbb C\oplus\mathbb H\oplus M_3(\mathbb C)\)) as EXTERNAL_COMPARATOR (MODULO): agreement or disagreement only, never as a premise.

**T7140 — ★ Alternative algebras.** Report the enveloping algebra (S93) and the PS algebra \(\mathbb H\oplus\mathbb H\oplus M_4(\mathbb C)\) as alternatives: first-order kernels and fluctuations of each, unpromoted.

**T7141 — ★ SPECTRAL terminal.** `DF_NONZERO` + `HIGGS_FROM_FLUCTUATION[n]` + `LEPTOQUARK_EXCLUDED`, or the exact blocker. Conditionality on Q (native or P*) is carried.

**T7142 — Kernel recomputation.** Independent recomputation of every first-order kernel (Rule 108), plus mutation tests: a hard-coded zero kernel must fail.

**T7143 — Independent checks.** Python recomputation of Γ, KO, order zero, first order and fluctuations.

**T7144 — Provenance rows.** Every Block E verdict.

**T7145 — Document.** `SPECTRAL_TRIPLE_S94.md`.


## Block F — orientation from unitary holonomy and spin lift; family kernel of the twisted Dirac operator (T7146–T7160; 15 tasks)

**T7146 — ★ Unitary det and Pfaffian phases.** Det and Pfaffian phases of the Kato holonomy on \(L_x\) and on the 16, over 94 triangles and 65 cycles.

**T7147 — ★ Spin-lift sign vs SAME_ROLE.** Compare the T7074 sign cocycle with the SAME_ROLE −1 assignment, triangle by triangle.

**T7148 — ★ Spectral flow.** A native Dirac-type operator family (Clifford action of the transported structure) around each cycle; its spectral flow and its mod-2 index.

**T7149 — ★ Local system vs w₁.** Compute the orientation local system and \(w_1\) separately (Rule 103).

**T7150 — ★ ORIENTATION terminal.** `ORIENTATION_NATIVE[spin-lift | Pfaffian | spectral flow]` or `NOT_REPRODUCED[…]`.

**T7151 — ★ Twisted discrete Dirac operator.** The discrete Dirac operator on the star complex (cochains ⊗ 16) twisted by the Block B connection; Γ from Block E.

**T7152 — ★ Chiral kernel and cokernel.** Kernel and cokernel as representations of \(\mathfrak{hol}\) / \(SU(A_F)\), not only the index.

**T7153 — ★ Common multiplicity.** The multiplicity space common to all sectors of one generation (complete-generation requirement).

**T7154 — ★ Kernel vs index.** Index vs kernel dimensions; vanishing theorem for the cokernel, or its failure.

**T7155 — ★ Complex dependence.** Kernel multiplicity over the 16 complexes: is it complex-independent?

**T7156 — ★ Anomaly constraints.** Constraints on the kernel module (constraints only, Rule 95).

**T7157 — ★ FAMILY terminal.** `FAMILY_KERNEL[dim; theorem]` or `FAMILY_UNDERDETERMINED[missing]`. No flux, index-as-count, or direction-count arguments.

**T7158 — Lean and independent checks.** Kernel ranks and sign cocycles.

**T7159 — Provenance rows.** Every Block F verdict.

**T7160 — Document.** `ORIENTATION_FAMILY_S94.md`.


## Block G — transition mechanism: χ_k shape expansion, spectral flow, mode→direction, regional events, foliation quotients, OP19, fibre topology (T7161–T7180; 20 tasks)

**T7161 — ★ χ_k and deformation families.** Quote the source χ_k (blob, line). Declare the families: the volume-preserving log-extent family and general symmetric strain (Rule 114, AD-146).

**T7162 — ★ Box Hessian.** Gradient and Hessian of χ_k on the volume-preserving family around boxes, symbolically in \(\ell_a\).

**T7163 — ★ Ball and ellipsoid Hessian.** The same around balls and ellipsoids: the isotropic degeneracy and its eigenspaces.

**T7164 — ★ Cubic term.** \(C_k\) on the deformation space and its sign on axial branches. Does the source χ_k fix the oblate/prolate choice (closes or keeps S93 T6900)?

**T7165 — ★ Quartic term.** \(D_k\) and the stability of the branches; continuous vs discontinuous transition.

**T7166 — ★ Spectral flow along growth.** Eigenvalues of \(H_k\) along the source growth path to saturation: simple or degenerate crossings; the **Morse index at saturation**.

**T7167 — ★ Isotropic splitting.** How anisotropy (matter \(M_{ab}\), tidal) splits the isotropic degeneracy, to first order.

**T7168 — ★ Mode → direction map.** Prove that the principal axes of an unstable strain mode define \(E_{\rm coll}\) (with rank = number of axes of the mode's distinguished eigenvalue), or record `ABSENT`.

**T7169 — ★ Rank implication.** What the Morse index and crossing pattern imply for \(r_{\rm direct}\), with a Rule 86 identifiability label and the AD-139 restriction (ordering symbolic).

**T7170 — ★ Regional event.** Define the event via \(\chi_k(U)\ge1\), \(\Pi_{k,r}:U\to U/E\), with the post-event regional capacity. This replaces the pointwise trigger (T6915).

**T7171 — ★ Regional re-trigger.** Re-trigger conditions as regional inequalities, under both fibre topologies.

**T7172 — ★ Foliation integrability.** Frobenius for candidate \(E\) of rank r; regular leaves.

**T7173 — ★ Hausdorff and bundle-like.** Hausdorff leaf space and bundle-like metric conditions; regression on the S85 contact, radial and non-Hausdorff examples.

**T7174 — ★ Direct vs composed quotients.** Prove when \(V/E\) for rank-r E differs from iterated rank-1 quotients (non-integrable partial flags, holonomy of leaves).

**T7175 — ★ OP19 selector separation.** Derive the occupancy and residual-isoperimetric functionals independently, and prove a stratified agreement / disagreement / degeneracy theorem (boxes d = 3–5, ellipsoids) under each fibre topology.

**T7176 — ★ Degeneracy as multi-direction.** Classify degenerate minimiser sets as multi-direction candidates (not resolved numerically); the polarisation \(U_{ab}\) is the only tensor (AD-141).

**T7177 — ★ Fibre reflection involution.** Derive or refute a native reflection involution on the fold fibre (fixed points, causal boundary condition).

**T7178 — ★ Zero modes.** Only with a derived involution: the number and handedness of chiral zero modes of the native fibre Dirac operator. Otherwise `NOT_DERIVED`.

**T7179 — Independent, formal and provenance.** Symbolic expansions recomputed independently; Lean for finite identities.

**T7180 — ★ TRANSITION terminal and document.** `CHI_SHAPE_EXPANSION` + `MORSE_INDEX` + `MODE_DIRECTION_MAP` + `FOLIATION_QUOTIENT` + OP19 separation + fibre topology. Write `TRANSITION_MECHANISM_S94.md`.


## Block H — E₈/ℤ₅ integer grading, common-origin gate, SST-94, verification, release fixpoint, coverage sharding (T7181–T7210; 30 tasks)

**T7181 — ★ Integer inner grading.** A coweight x with \(\theta=\exp(2\pi i x/5)\) realising \(248=(24,1)+(1,24)+(5,\bar{10})+(\bar5,10)+(10,5)+(\bar{10},\bar5)\). Root sets per grade (M8).

**T7182 — ★ Integral bracket.** E₈ structure constants via a Frenkel–Kac cocycle on the root lattice. Verify Jacobi on all grade triples (or a certified complete sample with a proof of sufficiency).

**T7183 — ★ Bracket and Cartan subspace.** \(g_1\times g_1\to g_2\) explicitly; a Cartan subspace of \(g_1\) (dimension compared with Springer, MODULO).

**T7184 — ★ Nilpotent orbits.** The feasible part of the 106-orbit classification (Vinberg), with certificates, or the exact remaining blocker (not ℚ(ζ₅)).

**T7185 — Stratification terminal.** Classification with layer support; not a selector (Rule 90).

**T7186 — ★ Common-origin gate.** The typed links Block G → Blocks B–E: does \(E_{\rm coll}\), the fibre topology or the regional event feed any SM object? Result: `COMMON_ORIGIN[links]` or `SEPARATE_PROGRAMMES[missing link]` (Synthesis v3.9 statement quoted).

**T7187 — ★ Cross-workstream matrix.** Connection ↔ A3 ↔ carrier ↔ spectral ↔ orientation ↔ family ↔ transition, computed from verdicts.

**T7188 — ★ L1–L4 / L2.** Recompute over the S94 pool; L2 proof objects where they are premise-liftable.

**T7189 — ★ Comparator v2.6.** Add the connection, holonomy and spectral rows.

**T7190 — ★ STRICT terminal.** Computed from S94 verdicts under AD-94.

**T7191 — ★ SPLIT_ALL and AD-85.** Computed separately; AD-85 pending.

**T7192 — ★ SST-94 and gate v29.** New layers, provenance and non-claims; synthetic terminals reachable; negative controls rejected.

**T7193 — ★ Diagram from T-verdicts.** Edges: native data → connection → holonomy reduction → Q / A3 → carrier → Γ, A_F → D_F → Higgs, Yukawa → orientation → family, with the transition and common-origin edges. Each status is a declared function of the verdicts.

**T7194 — ★ Star discipline.** 170 verdicts, 0 non-terminal ★.

**T7195 — Writer and narrative map.** `write_session94.py` reads JSON only; every displayed number is mapped and recomputed (Rule 96).

**T7196 — Focused Maven and regression.** `Session94CriticalDerivationTest` plus coverage; S70–S94 in chunks; the `all1880` scope; CI status.

**T7197 — Independent checks.** `check_independent94.py`: Blocks B–G recomputed without session code.

**T7198 — Verifier.** `verify_session94.py` ≥ 90 checks: Rules 55–116, prereg order, M2–M4 regressions, kernel recomputation, Lie closure recomputation, typed conditional branches.

**T7199 — Formalisation summary.** Lean certificates and negative controls (they must fail).

**T7200 — Writer uniqueness (M9).** No duplicated task rows in any document; verifier check.

**T7201 — Mutation suite.** Add mutants: a hard-coded zero first-order kernel; a non-polar transport; a supplied invariant plane; a stale verifier count. Each must be killed.

**T7202 — ★ Coverage sharding (AD-148).** Shard or generate `mathematics-coverage.json` so that no tracked file exceeds 20 MiB. The runtime-registration test passes with identical content (Rule 116).

**T7203 — ★ Size and completeness gate.** Tree-wide file-size check; the upload checklist lists every CONTENT path the web UI must receive.

**T7204 — ★ Release fixpoint (Rule 115).** Regenerate the documents after the final verifier, commit, and rerun the verifier on the committed tree until committed = fresh. T7198 must show the committed count.

**T7205 — ★ Archive of FINAL.** `git archive` of FINAL with a union manifest equal to `ls-tree`.

**T7206 — ★ Public delta.** Against the actual public head: adds/modifies, DELETE_LIST, MODES and `apply_public_delta.sh`; dry-run = FINAL tree; `WEB_UPLOAD_FIXUP.md` listing every content path.

**T7207 — ★ Public tree checks.** CONTENT profile (public vs FINAL; dry-run vs FINAL must PASS) and WEB_UPLOAD profile; missing paths named; no self-comparison.

**T7208 — Bundle and RELEASE.** `session94.bundle` (refs session80–86, 88–94 and tags); `RELEASE_S94.json` with full SHAs, trees and hashes.

**T7209 — Author questions.** AD-149 onward, only for genuine decisions, each with a default.

**T7210 — Report, handoff and pointer.** `SESSION94_REPORT_T7041_PLUS.md` and `SESSION94_HANDOFF.md`; next pointer T7211.


---

# 5. REQUIRED DEPENDENCY ORDER

1. **Block A first.** T7055 (PREREG) is an ancestor of FLOW and makes no `src/main` change.
2. **Block B:** T7056–T7060 → T7061–T7065 → T7066 → T7067–T7076. T7069–T7070 need T7066.
3. **Block C:** T7081–T7085 are independent of B. T7093–T7095 need T7069. T7096 needs T7080.
4. **Block D:** T7101–T7107 are independent. T7110, T7111 and T7114 need T7066. T7108–T7109 are the conditional branch only.
5. **Block E:** T7122 uses the T7066 outcome (Q native, or P* labelled). T7123–T7127 → T7128–T7131 → T7132–T7141.
6. **Block F:** T7146–T7147 need T7057 and T7074. T7151 needs T7080 and T7123.
7. **Block G:** independent of B–F except for T7186.
8. **Block H:**
   - T7181–T7184 are independent.
   - T7186–T7194 follow every block terminal.
   - T7202–T7204 come before T7205–T7208.
   - T7204 (fixpoint) comes before the FINAL commit.

A failed prerequisite makes its dependent ★ tasks `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Architecture

The pipeline is **Algebra → concrete builder / registered operations → MathTool → typed flow**.
- Extend `CCDRFinitePathAlgebra`, `CCDRFinitePathSession*Operations`, `DAOModuleFlow`, the typed graph, the extension register and the scenario catalog.
- Every Block B–G operation is registered, MathTool-visible, typed, certificate-emitting, tested positively and negatively, and reachable from the typed graph.

Operations never take any of the following as input:
- Q, a target invariant plane or a target holonomy;
- Γ_F or A_F chosen for the result;
- D_F entries, a Higgs content or a family count;
- a target rank or target direction.

The Block B operation takes projectors and returns \(\mathfrak{hol}\) and its invariant subspaces. Comparison with P7 labels is a separate operation (Rule 91).

## 6.2 Exactness

- Holonomies and Lie closures use exact algebraic arithmetic (ℚ(i), or number fields with certified square roots), or certified interval arithmetic with explicit enclosure proofs.
- Floating-point results are never evidence on their own.
- First-order kernels use exact rational / Gaussian-rational linear algebra.

## 6.3 Certificates

| Area | Certificate |
|---|---|
| Connection | projector identities; unitarity; inverse consistency; holonomy eigen-data; Lie-closure basis; invariant-subspace proofs; base-point conjugation; Ambrose–Singer check |
| A3 | Hilbert–Mumford certificates for the 3 stars; stabiliser dimensions; Gram ranks; descent datum; gluing proof or countermodel |
| Carrier | branching tables; Clifford maps; ι derivation or no-go; PS branch typed CONDITIONAL |
| Spectral | Γ / KO tables; ℍ_Q proof; order-zero and first-order systems with kernels (independently recomputed); fluctuation representations; SU(A_F) finite group |
| Orientation / family | phase tables; spin-lift cocycle; spectral flow; kernel representations |
| Transition | symbolic expansions; eigenvalue flows; mode→direction proof; foliation conditions; OP19 strata |
| E₈ | grading roots; cocycle signs; Jacobi checks |
| Release | prereg chain; fixpoint; size gate; archive = FINAL; delta dry-run; CONTENT and WEB_UPLOAD profiles |

## 6.4 Discipline

- **Texts:** quoted by blob and line; no amendment.
- **External results** carry `EXTERNAL_COMPARATOR` / MODULO with assumptions stated: Ambrose–Singer, Kato, Chamseddine–Connes, Vinberg / Springer, Frobenius, Reeb / Molino.
- **Numerology firewall:** unchanged.
- **CI:** claim it only if it was actually run.

---

# 7. OUTPUT FILES

```text
SESSION94_REPORT_T7041_PLUS.md
SESSION94_HANDOFF.md
RELEASE_S94.json
WEB_UPLOAD_FIXUP.md
docs/prompts/SESSION94_PROMPT_T7041-T7210.md
docs/audit/AUTHOR_DECISIONS_S94.json
docs/audit/ERRATA_S93_IN_S94.md
docs/audit/CONNECTION_HOLONOMY_S94.md
docs/audit/A3_ROUTES_S94.md
docs/audit/PHYSICAL_P7_CARRIER_S94.md
docs/audit/SPECTRAL_TRIPLE_S94.md
docs/audit/ORIENTATION_FAMILY_S94.md
docs/audit/TRANSITION_MECHANISM_S94.md
docs/audit/STRATIFICATION_S94.md
docs/audit/SST94_LAYERED_STRUCTURAL_THEOREM.md
docs/audit/PROVENANCE_S94.md
docs/audit/evidence/session94/TASK7041_PLUS_*.json
docs/audit/evidence/session94/preregistration/PR-*.json
formal/session94/
tools/session94/{check_independent94.py, verify_session94.py, write_session94.py, reproduce94.sh, check_public_tree.py, make_public_delta.py, shard_coverage.py, ops94.tsv}
session94.bundle
zip/algebraphysicsflows_session94_source.partNN.zip + UNION_MANIFEST.json   (archive of FINAL)
PUBLIC_DELTA_S94.zip + DELETE_LIST.txt + MODES.txt + apply_public_delta.sh  (against the actual public head)
```

## 7.1 Required report tables

All tables are generated from JSON:

1. Input/ref state and S94-MERGE classes by path.
2. AD-139–148, AD-130 and AD-85.
3. Errata M1–M10 with METHOD_INVALID / MISLABELLED rows.
4. Projectors and Kato transport.
5. Holonomies (triangles, cycles).
6. \(\mathfrak{hol}\) and invariant subspaces.
7. **H-HOL decision.**
8. Star-subcomplex holonomy.
9. Descent and two-patch.
10. Curvature components and the 16.
11. Spin-lift cocycle.
12. AD-142 certification.
13. GIT retirement.
14. Stabiliser theorem.
15. Plücker–Gram.
16. **A3 terminal.**
17. Homomorphisms and branching.
18. Clifford functor and ι.
19. PS branch (conditional).
20. **Q-CARRIER.**
21. Γ / KO.
22. A_F, order zero.
23. First-order kernels.
24. D_F block structure.
25. Fluctuations, Higgs, leptoquarks.
26. Yukawa.
27. SU(A_F).
28. **SPECTRAL terminal.**
29. Orientation phases, spin lift, spectral flow.
30. **ORIENTATION.**
31. Twisted Dirac kernel.
32. **FAMILY.**
33. χ_k expansion.
34. Spectral flow and Morse index.
35. Mode→direction.
36. Regional event.
37. Foliation quotient.
38. OP19 separation.
39. Fibre involution.
40. **TRANSITION.**
41. E₈ grading and bracket.
42. Common-origin gate.
43. Cross-workstream matrix.
44. L1–L4.
45. Comparator v2.6.
46. **SST-94: STRICT (governing) and SPLIT_ALL (separate).**
47. Gate v29 and the diagram.
48. All 170 verdicts with the ★ check.
49. Verification (committed = fresh).
50. Release (size gate, archive, delta, profiles).
51. Limitations and T7211 onward.

## 7.2 Handoff first line

If verified:

> `HISTORY: session94.bundle VERIFIED (refs session80..86, session88..94; Session87 void per AD-86). Preferred: git fetch session94.bundle session94 && git push origin session94:ccdr-derivation-audit (preserves modes, dotfiles and large files). If using the GitHub web UI: apply PUBLIC_DELTA_S94.zip on top of public head <sha>, upload EVERY path in WEB_UPLOAD_FIXUP.md (including docs/prompts and docs/audit/inputs), delete pax_global_header, create .gitattributes/.gitignore in the editor, then run python3 tools/session94/check_public_tree.py --profile WEB_UPLOAD <new head> <FINAL>; CONTENT must PASS with 0 missing paths.`

Otherwise, state exactly what was delivered.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

1. Exactly 170 tasks, T7041–T7210, with one verdict each; every ★ terminal; 0 violations.
2. S94-MERGE restores all three missing content files plus the dotfiles and modes. PREREG precedes FLOW with no `src/main` change.
3. **Errata:** M3/M4 verdicts reclassified; the old numbers reproduced only as a regression.
4. **Connection:** polar transport; exact holonomies; Lie closure; invariant subspaces computed (Rule 107); the H-HOL decision is unambiguous; descent and two-patch decided; spin-lift cocycle produced.
5. **A3:** AD-142 certification (71/71 or the exact residue); GIT retired by theorem; stabiliser theorem; Gram rank; terminal with forcing status.
6. **Carrier:** no-go correctly scoped; homomorphisms classified; native ι derived or proved absent; the PS branch typed CONDITIONAL and kept out of the native gate.
7. **Spectral:**
   - Γ and A_F derived with provenance;
   - first-order kernel computed by linear algebra and recomputed independently;
   - D_F invariance group as an output;
   - Higgs count, leptoquark exclusion and Yukawa from the true kernel;
   - no hard-coded constraint.
8. **Orientation / family:** unitary phases; spin lift; spectral flow; kernel as a representation; no index-as-count.
9. **Transition:** source χ_k quoted; expansions to fourth order; Morse index; mode→direction proved or ABSENT; regional event; foliation conditions; OP19 separation; involution derived or NOT_DERIVED.
10. **E₈:** integer grading and bracket; the orbit status has an exact reason.
11. **SST-94:** STRICT governs; SPLIT_ALL separate; AD-85 pending; the common-origin gate computed; the diagram from verdicts.
12. **Verification:** focused tests and regression; independent checks; verifier ≥ 90 checks and mutants (including the four new ones); committed = fresh (fixpoint).
13. **Release:** no file over 20 MiB; archive = FINAL; delta dry-run = FINAL; CONTENT and WEB_UPLOAD profiles with missing paths named; full SHAs; bundle; handoff with the T7211 pointer.

Any breach fails acceptance. A valid no-reduction, no-carrier or underdetermined result is acceptable; a fabricated plane, grading, algebra, operator, rank or count is not.

---

# 9. FINAL RESPONSE FORMAT

1. **H-HOL:** Kato connection, \(\mathfrak{hol}\), invariant subspaces, reduction, descent, spin lift.
2. **A3:** certification, GIT retirement, stabiliser theorem, Gram, terminal.
3. **Physical→P7 carrier:** homomorphisms, Clifford functor / ι, PS branch (conditional), terminal.
4. **Spectral triple:** Γ, A_F, first-order kernel, D_F, Higgs, leptoquarks, Yukawa, SU(A_F).
5. **Orientation and family.**
6. **Transition:** χ_k expansion, Morse index, mode→direction, regional event, foliation, OP19, fibre involution.
7. **E₈/ℤ₅; common-origin gate; SST-94** (STRICT governing, SPLIT_ALL separate).
8. **Errata M1–M10 and AD compliance** (AD-139–142 answered; AD-130 and AD-85 pending).
9. **Verification and release:** fixpoint, size gate, tests, verifier and mutants, archive, delta, profiles, full SHAs.
10. **Author questions:** AD-149 onward, each with a default.
11. **Next pointer:** T7211.

**END OF SESSION 94 PROMPT — T7041–T7210 (EXACTLY 170 TASKS).**
