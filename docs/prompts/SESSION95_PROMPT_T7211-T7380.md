# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 95 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION

## THREE FINITE, EXACT ALGEBRA LAYERS (GRAPH HOLONOMY *-ALGEBRA, REDUCTIVE INCIDENCE INVARIANTS, TANNAKIAN RECONSTRUCTION); THE H-ISO ORBIT TEST (NOT AN AUTOMATIC NATIVE CARRIER); FIELD-COUNT SPECTRAL REPAIR; A DYNAMICS-TYPED TRIGGER STREAM; ONE TYPED INTEGRATION CHAIN

**SST-95:**

- Replace the two S94 method-invalid artefacts with audited computations: T7166 is hard-coded (N2), and the Higgs count used a block-count criterion (N3).
- Build three finite, exact algebra layers for the explicitly bounded S95 data profile (AD-153); do not claim unrestricted general-purpose classification beyond the certified domain.
- Test H-ISO (N9) as a conditional geometric hypothesis. Prove its fixed-dimension orbit consequences, while keeping the existence and native selection of ι and the choice n = 2 versus n = 3 as separate unresolved questions.
- Run the trigger stream with geometry, deformation family and dynamics kept apart; derive homogeneity and thresholds from the actual CCDR source functional rather than importing assumed exponents or reset laws.
- Assemble the integration chain χ → E_coll → (Q, ι) → (A_F, Γ, D_F) → gauge/Higgs/matter → chirality/families. Every arrow carries a construction, proof conditions and a falsification test.

| Item                | Value                                                                                                                                            |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| Session             | 95                                                                                                                                               |
| Allocation          | T7211–T7380, exactly 170 tasks                                                                                                                   |
| Date                | 20 December 2026                                                                                                                                 |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit`                                                                   |
| Task pointer        | T7211                                                                                                                                            |
| Mode                | Structural / algebraic, implementation-first, terminal-theorem. Two streams (SM: Blocks B–F; trigger: G) plus a mandatory integration stage (H). |
| Governing policy    | STRICT (AD-94); SPLIT_ALL separate; AD-85 pending                                                                                                |
| Hard core           | AD-120 (rank one is `OPEN_HYPOTHESIS_RANK_ONE`); locality, asynchrony, saturation retained                                                       |
| Decisions           | AD-1–148 binding; AD-149–152 defaults applied (no explicit author answer); AD-130 pending (default YES); **AD-153–160 new** (defaults, §2)       |
| Adoption            | Nothing adopted; AD-97 NOT YET                                                                                                                   |
| Rules               | 1–116 carried; 117–127 retained/updated; **128–135 new**                                                                                      |
| Next pointer        | T7381                                                                                                                                            |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

S94 replaced three method-invalid S93 verdicts with real computations. Kato transport is unitary and exact on 127/129 edges. Holonomy reduction is derived on 2/17 components. A3 is exactly characterised by stabiliser dimension 13 and by Plücker–Gram rank 1. The first-order kernel is computed by linear algebra. The terminals are unchanged: `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`, A3 a premise, Q not derived at the vacuum fibre, no native ι, spectral data underdetermined, orientation and family not derived, mode→direction absent.

The S94 audit ([`Session94_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession94_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session94_audit.md")) and the external (GPT) review agree on what blocks a derivation:

1. **Q carrier.** No native map links the physical collapse to the P7 plane. N9 supplies a conditional geometry test, not a construction of that map. For fixed n and a supplied real-linear isometric embedding ι satisfying ι* h_L = g as a real Hermitian pullback, the image is totally real and U(5) is transitive on such orthonormal n-frames. This is one U(5)-orbit for that fixed n and gives the splitting ℂ⁵=E_C⊕E_C^⊥, with dimensions (n,5−n). For n=3 the complement is a 2-plane; for n=2, E_C itself is. This does **not** select n, construct a native ι, or derive a native Q. Matching a chosen holonomy plane by choosing ι after the fact is not evidence of a native carrier. The open questions remain: is H-ISO implied by the frozen native data, is n fixed by those data, and is ι itself native/unique?
2. **A3.** It is characterised but not selected. **N5:** A3 lies in the SL(5) nullcone, so no SL(5)-invariant can select it. Only covariants (incidence) or Hermitian U(5) data can see it. Work on the reductive invariant layer is valuable for certificates, covariants, descent and the final classification theorem, not for reviving a selector.
3. **Spectral triple.** It is underdetermined, and the Higgs criterion was invalid (N3). The repair counts *fields* (irreducible summands of the fluctuation module), not blocks. It then applies the AD-150 joint constraints, with the SM Higgs content as a comparison only.
4. **Trigger.** A shape expansion of χ_k is not a dynamics (N2). The open steps are:
   - derive the homogeneity exponent from the exact source measures in each dimension convention;
   - the anisotropy tensor U_ab → mode → (E\_{\rm coll}), with the response and selected eigenspace derived for each declared dynamics;
   - τ_relax vs τ_retrig, without treating finite-cutoff comparators as physical rates;
   - the direct capacity χ\_{k,r};
   - the full post-event state map, residue fraction and resulting f-dependent termination condition;
   - regional saturation support, quotient regularity, and asynchronous confluence (global Newman confluence only on a terminating reduction system).

Session 95's central objects:

[ \boxed{\textbf{H-HOL-D}\ (\text{per component, discrete; never promoted to the continuum}),\quad \textbf{End}\_{\mathcal T}(L)\ (\text{Tannakian test for a native orthogonal }P_Q),\quad \textbf{H-ISO}\ (\text{fixed-}n\text{ orbit-level splitting only; native }\iota,n,Q\text{ remain separate}).} ]

Valid negative results are successful outputs. A fabricated plane, selector, grading, algebra, operator, stability parameter, rank, scaling exponent, field multiplicity or count is not. Orbit-level existence is not native derivation.

## 0.2 S94 baseline (carried; cite by artefact)

| Layer          | S94 terminal                                                                                                                                   | S95 treatment                                                                                                                                                                                |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| CONNECTION     | `CONNECTION_NATIVE[Kato, unitary, 127/129]` + `HOL_REDUCTION_COMPLEX_DEPENDENT[2/17; continuum u(5)]`                                          | GraphHolonomyStarAlgebra with certified Wedderburn decomposition; H-HOL-D per component; inter-component gluing (N6); Kato Dirichlet energy (B)                                              |
| A3             | `A3_PREMISE[not forced by GIT, stabiliser, Gram or transport; dim 13 / rank 1]`; star 71 GIT-stable, 78 and 83 unstable                        | ReductiveIncidenceInvariantAlgebra: nullcone theorem (N5), covariants, U(5) / Jordan–Peirce invariants, descent (C)                                                                          |
| Q-CARRIER      | `Q_CARRIER_NOT_NATIVE[no native ι; PS conditional]` | Tannakian End_𝒯(L); fixed-n H-ISO orbit theorem (N9) without native ι/n selection; Spin(3) 3+2 only if separately derived (D) |
| SPECTRAL       | `SPECTRAL_UNDERDETERMINED[5 A_F, 3 Γ, KO {0,2,4,6}; 5464/5568 D_F≠0]`; "single Higgs 0"                                                        | T7134 METHOD_INVALID (N3); fluctuation-module decomposition; AD-150 joint constraints (E)                                                                                                    |
| ORIENTATION    | `NOT_REPRODUCED[spin lift +1; Pfaffian N/A; spectral flow 0]`                                                                                  | From the quotient's normal orientation, boundary and reflection (F)                                                                                                                          |
| FAMILY         | `FAMILY_UNDERDETERMINED[ker d multiplicity ≤ 1]`                                                                                               | Internal Dirac operator with full data; kernel and cokernel as representations (F)                                                                                                           |
| TRANSITION     | `TRANSITION[CHI_SHAPE_EXPANSION; MODE_DIRECTION_MAP ABSENT; composed ≠ direct; OP19 stratified; re-trigger automatic]` | Source-derived χ homogeneity; three typed axes; dynamics-dependent mode map; U_ab polarisation; full f-dependent post-event map; CDT finite-cutoff comparators; regional support; coarea; scoped confluence (G) |
| STRATIFICATION | E₈ nullcone dim 48; orbits BLOCKED (Vinberg support enumeration)                                                                               | Support enumeration (H)                                                                                                                                                                      |
| COMMON ORIGIN  | `SEPARATE_PROGRAMMES[MODE_DIRECTION_MAP absent; no native ι; Q not derived]`                                                                   | Typed integration chain (H, Rule 126)                                                                                                                                                        |
| SST-94         | STRICT and SPLIT_ALL `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`                                                                                    | Recompute                                                                                                                                                                                    |

## 0.3 Hard core, endpoint, firewall

Carried unchanged:

- AD-120;
- the endpoint (r\le D-4) (Rule 80);
- (r\_{\rm direct}), (m\_{\rm cascade}), (n\_{\rm enc}) and (n\_{\rm geom}) are separate variables (Rules 84, 98), never identified with each other;
- the numerology firewall: no rates, masses, couplings or cosmological numbers; Yukawa entries and the residue fraction f stay symbolic.

Convention AD-121 ((D=k), (n=D-1)) is primary. The literal-index reading (k spatial axes) is reported alongside it (AD-155, N8).

## 0.4 Status vocabulary additions

**Holonomy and *-algebra:**

- `STAR_ALGEBRA[dim; centre; blocks (n_i, m_i)]` (certified Wedderburn)
- `H_HOL_D[component; Q unique | family dim d | none]`
- `GLUING[native | absent]`
- `DIRICHLET_ZERO_SET[…]`

**Invariants:**

- `NULLCONE[group; stratum]`
- `INVARIANT_BLIND[group]`
- `COVARIANT_SEPARATES[…]`
- `PEIRCE_INVARIANT[…]`
- `ORBIT_CLOSURE_CERT`

**Tannakian:**

- `NATIVE_TENSOR_SET[𝒯; provenance]`
- `END_T(L)[dim]`
- `RECONSTRUCTED_GROUP[G; Lie; centre]`
- `MULTIPLICITY_SPACE[Hom_G(V, H); dim]`

**Carrier:**

- `H_ISO[native | conditional | refuted]`
- `IOTA_NATIVE[native | supplied | absent]`
- `IOTA_DIMENSION[n | not selected]`
- `IOTA_ORBIT[one U(5)-orbit for fixed n | moduli dim]`
- `Q_FROM_IOTA[n; E_C or E_C^⊥; orbit-level | native]`
- `Q_MATCH[forced equivariant match | post-hoc match | no match]`

**Spectral:**

- `FLUCTUATION_MODULE[decomposition]`
- `HIGGS_FIELDS[#(1,2)_{±1/2}]`
- `LEPTOQUARK_FIELDS[#]`
- `JOINT_CONSTRAINTS[survivors]`
- `METHOD_INVALID[S94 T7134]`

**Trigger:**

- `HARD_CODED[S94 T7166]`
- `AXIS[geometry | family | dynamics]`
- `DYNAMICS_DECLARED[gradient | Hamiltonian | stochastic]`
- `ANISOTROPY_TENSOR[native | supplied]`
- `GENERIC_RANK[r; codim]`
- `TERMINATION[f-threshold]`
- `RUNAWAY_OBSTRUCTION`
- `TRANSFER_GAP[…]`
- `CONFLUENCE[order-independent | obstruction]`

**Integration:**

- `ARROW[construction; conditions; falsifier; status]`

All earlier labels are carried.

## 0.5 Anti-laundering rules — Rules 117–135

- **Rule 117 — Invariant blindness.** Every invariant-theoretic claim names its group (SL5, U5, a finite group) and the representation it uses.
  - A selector built from SL(5)-invariants is invalid on configurations in the SL(5) nullcone. In particular A3 lies there (N5), and the verifier checks this.
  - A3 statements use covariants or Hermitian invariants. Moment-map norms stay retired (Rule 90).
- **Rule 118 — Tannakian native-tensor discipline.** A reconstructed group is the stabiliser of a **frozen** native tensor set 𝒯 (AD-154). Each tensor carries source provenance (text blob and line, or a prior native artefact).
  - Adding a tensor (e.g. P_Q) is a premise and is labelled as one.
  - End_𝒯(L) is computed. “Q native” requires a rank-2 **orthogonal projection** P_Q with P_Q²=P_Q=P_Q* generated by the frozen native category, not merely appended as an input. Its image and compatibility with the frozen tensors must be certified.
  - Keep the target complex structure I_L distinct from the spectral charge-conjugation operator J_ch.
- **Rule 119 — Finite *-algebra exactness.**
  - Generated \*-algebras are closed exactly under products and adjoints.
  - The Wedderburn decomposition is certified by central idempotents and explicit matrix units, not inferred from (dim, commutant, centre) (N7).
  - Commutants and invariant subspaces come from exact linear algebra.
- **Rule 120 — Discrete is not continuum.** Graph results (H-HOL-D, Dirichlet zero sets, graph Dirac kernels) are scoped to the graph or component. A continuum statement needs its own proof (Ambrose–Singer on the continuum bundle) and is labelled separately.
- **Rule 121 — No hard-coded verdicts.** No boolean or integer in a ★ verdict row may be a literal in the code. The verifier scans the `t.row(...)` calls of ★ tasks for literal `true`/`false` and constant counts, and a mutant replacing each computed value must be killed (N2).
- **Rule 122 — Axis separation.** Geometry (box, ellipsoid, ball), deformation family (volume-preserving, dilation, general strain) and dynamics (static functional, gradient, Hamiltonian, stochastic) are three separate typed axes. One loop index may not stand for two axes. A Morse index is reported only together with the declared dynamics and variation space.
- **Rule 123 — Fields, not blocks.** Scalar and fermion content is counted as multiplicities of irreducible summands of the relevant module (fluctuation module, kernel) under the declared group. Counting sector-pair blocks is a regression only (N3).
- **Rule 124 — Termination needs a post-event map.**
  - A re-trigger or termination statement must use an explicit post-event state map (entropy, information and capacity redistribution) with its residue term.
  - A ratio that holds identically under a normalisation is labelled `TAUTOLOGICAL` (N4).
  - Runaway is recorded as an obstruction, never repaired by a supplied reset.
- **Rule 125 — Derived parameters only.** Quiver stability θ, GIT linearisations, anisotropy directions, mobility coefficients, Landau potentials and reset constants are admissible only if derived from CCDR/P7 data with provenance. A supplied parameter makes the result `CONDITIONAL[supplied θ]`.
- **Rule 126 — Typed integration chain.** A common-origin claim requires each arrow of the chain to have:
  - a registered construction (operation);
  - proof conditions (hypotheses listed);
  - a falsification test that runs and could fail.

  Any arrow without all three keeps the verdict `SEPARATE_PROGRAMMES[arrow]`.
- **Rule 127 — Upload completeness.** The public check must assert the presence of:
  - `docs/prompts/SESSION9x_*`;
  - `docs/audit/inputs/*`;
  - every `mathematics-coverage/` shard;
  - the absence of a tracked monolithic `mathematics-coverage.json`.

  The handoff recommends `git push` from the bundle as the primary channel and says plainly that the web UI drops new directories (N1).
- **Rule 128 — Exact invariant-plane variety.** For a finite-dimensional unital *-algebra representation
  (A = ⊕_i M_{n_i}(ℂ), H = ⊕_i ℂ^{n_i} ⊗ ℂ^{m_i}), the invariant k-plane variety is
  (coprod_{d: 0≤d_i≤m_i, Σ_i n_i d_i=k} prod_i Gr(d_i,m_i)).
  It is a single point iff there is exactly one admissible dimension vector and every factor is a point (d_i=0 or d_i=m_i). “Multiplicity one” by itself is not a uniqueness criterion.
- **Rule 129 — H-ISO orbit is not a native carrier.** U(5)-transitivity is stated only for fixed n and a supplied Hermitian-isometric ι. It neither derives ι nor selects n. A post-hoc U(5) match to a specified 2-plane is not a native Q derivation. Distinguish pointwise stabilisers, setwise stabilisers and the stabiliser of the complex splitting.
- **Rule 130 — Physical field counting.** Report complex irreducible multiplicities and the real structure separately. Count independent physical scalar multiplets only after Hermitian, J_ch, reality and gauge identifications. Do not double-count conjugate ±Y representations as independent physical multiplets without proof.
- **Rule 131 — Source-derived scaling.** Derive the homogeneity exponent of χ_k from the exact numerator, denominator, density weights and measure transformations in each convention. No scaling law (including exponent 1) is assumed. A Hessian scaling statement is valid only after exact homogeneity is established.
- **Rule 132 — Full post-event threshold.** Derive re-trigger conditions from the complete f-dependent post-event map. The formula (f < (1−ρ^{-1})/η) is available only under the explicitly proved factorisation χ_post(f)=ρ(1−fη), with χ_pre=1, ρ>0, η=S_E/S>0 and the remaining factors independent of f. Otherwise solve the actual inequality or report the threshold as underdetermined.
- **Rule 133 — Regional saturation support.** CCDR supplies a regional functional χ_k(V), not a pointwise field χ(x), unless a pointwise density is separately derived. Define support from a specified family of regions and prove its regularity; do not silently use {x:χ(x)≥1}.
- **Rule 134 — Confluence and termination.** Newman’s lemma requires termination/well-foundedness as well as local confluence. For ongoing/nonterminating cascades, prove a stronger direct confluence property or restrict the conclusion to terminating subdomains/finite prefixes; do not infer global confluence from local confluence alone.
- **Rule 135 — Bounded exact-algebra scope.** Every algebraic algorithm declares its carrier, coefficient field, degree/arity/dimension bounds, resource budget and certificate. A result outside the certified profile is `BLOCKED_WITH_EXACT_REASON` or `OPEN`, not a general theorem inferred from bounded experiments.

## 0.6 Do not repeat except as regression

Do not repeat:

- S94 Kato edge certification;
- the cycle enumeration;
- the AD-142 stars;
- the stabiliser and Gram iff theorems;
- the Spin(n) homomorphism tables;
- the order-zero census (5568);
- the χ_k fourth-order coefficients;
- Frobenius / contact witnesses;
- S93 GIT, rank, collar and OP19 work.

Cite them. New code may *reuse* their data through registered operations.

---

# 1. INPUT STATE, PREFLIGHT AND PROVENANCE

## 1.1 Repository

Re-fetch and record every SHA in full. At prompt preparation, the public head was `b8f6c2687e5743a51d8dae8f1862905877a08082` ("upd", parent `347962fc…`). Compared with S94-FINAL `5d8c6426cd19e35a6b11f7d95873b19bdec2db62` (tree `d5dd896a190472d25b328d70eb00cb0ed3de59ae`), the differences are:

- **CONTENT missing:**
  - `docs/prompts/SESSION93_PROMPT_T6871-T7040.md`;
  - `docs/prompts/SESSION94_PROMPT_T7041-T7210.md`;
  - `docs/audit/inputs/Session92_audit.md`;
  - `mathematics-coverage/{concepts-00..05,index}.json` (7 shards).
- **CONTENT stale/extra:** a tracked `mathematics-coverage.json` (S92 blob `6ef048e1…`, ignored at FINAL).
- **DOTFILE:** `.gitattributes` missing, `.gitignore` old (the S94 coverage rule is absent).
- **EXTRA:** `pax_global_header`.
- **MODE:** 100 changes.

**S95-MERGE** is a two-parent merge of the actual public head and `5d8c6426` that keeps the S94-FINAL tree.

## 1.2 Session 94 chain

| Ref     | Commit                                                                         |
| ------- | ------------------------------------------------------------------------------ |
| MERGE   | `c70354e6e32ac63bbc697280d6496a5414a71df0`                                     |
| PREREG  | `a11b47bce3f8a23369f24760899f552f6e58e5cc`                                     |
| FLOW    | `1081cd471c8cca0fe7f052569c50d0c301c9c132`                                     |
| FLOW2   | `4169a34213a61c96bf5a79a0ec40a2e36cd0069b` (disclosed post-FLOW change, T7132) |
| RESULTS | `b77848bfbd604b337aef764e14a76f55d861d051`                                     |
| VERIFY  | `da75dd226d9558da162425075b1f9f8cb633fd36`                                     |
| FINAL   | `5d8c6426cd19e35a6b11f7d95873b19bdec2db62`                                     |

**Audit reproduction:**

- release hashes 10/10;
- focused Maven 10/0;
- `check_independent94` 48/48;
- `verify_session94` **134/134** with mutants 49/49 at FINAL (release fixpoint holds);
- coverage assemble OK.

Session 87 is void (AD-86).

## 1.3 Audit findings binding on S95

N1–N9 from [`Session94_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession94_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session94_audit.md"):

| ID | Short form                                                                                                                       | Tasks                     |
| -- | -------------------------------------------------------------------------------------------------------------------------------- | ------------------------- |
| N1 | Public upload drops new directories, docs/prompts and docs/audit/inputs; a stale tracked monolith                                | T7213, T7215, T7375–T7378 |
| N2 | T7166 hard-coded (`t.row(7166, k, true, k - 1)`); `fam` = geometry, not deformation family; the Morse index is that of a maximum | T7216, T7326–T7329        |
| N3 | Higgs criterion counts blocks (`doubletHalf == 1 && doublets == 1`); CC has 4 doublet blocks                                     | T7216, T7296–T7301        |
| N4 | Re-trigger ratio is tautological under the KK normalisation; termination depends on f                                            | T7217, T7338–T7340        |
| N5 | A3 lies in the SL(5) nullcone: SL5-invariant selectors are blind                                                                 | T7217, T7259–T7262        |
| N6 | 17 disconnected components: no inter-component transport                                                                         | T7217, T7241–T7243        |
| N7 | Toeplitz-only C\*-algebra; inferred (not certified) Wedderburn types; L∞ bounded (dim ≤ 4, arity ≤ 3); Gröbner only ad hoc       | T7218, Blocks B–D         |
| N8 | χ_k convention unlabelled (k spatial axes vs AD-121)                                                                             | T7218, T7328              |
| N9 | T7107 moduli come from real isometry; Hermitian isometry gives one U(5)-orbit and a canonical 2+3 splitting                      | T7218, T7283–T7289        |

## 1.4 Required inputs

**S94 deliverables:**

- `Session94{Field,Kato,Connection,A3,Carrier,Spectral,Family,Transition,Strat,Terminal,Export}.java`;
- `CCDRFinitePathSession94Operations`;
- evidence `session94/*`, tools `session94/*`;
- the block documents.

**Data:**

- the 81 vertices with (L_x) and native projectors;
- the 129 edges (2 singular), 94 triangles and 63 usable cycles;
- the 17 components;
- the 84-star catalogue;
- the S83 two-patch configuration;
- W sectors;
- the 5568-branch order-zero census;
- χ_k series data.

**Existing algebras to extend, not duplicate:**

- `MatrixLieRepresentationAlgebra` (closure, commutant, stabiliser, simple-ideal-summary);
- `FiniteCategoryAlgebra` (is-groupoid);
- `OperatorAlgebraCStarAlgebra` (Toeplitz);
- `CCDRFinitePathAlgebra`;
- `FiniteTensorInvariantAlgebra` (finite groups only);
- `ExceptionalJordanPairAlgebra` (Peirce certificates);
- `CliffordSpinorModuleAlgebra`, `SpinGeometryAlgebra`;
- `BoundedLInfinityAlgebra`;
- `RationalMultivariatePolynomialAlgebra`;
- `NCCompletionAlgebra`;
- `groebner-84`.

**Texts (quote by blob and line; no amendment):**

- CCDR v7.10 `6ed06504`: §§1.1, 3.1, 3.6, 3.7, OP19, OP20; χ_k at line 39, S_total at line 45, selector at line 249;
- Synthesis v3.9 `9ac4bba1`, line 9 ("dimensional reductions are local, asynchronous, and potentially ongoing").

---

# 2. AUTHOR DECISIONS

`docs/audit/AUTHOR_DECISIONS_S95.json`:

- AD-1–148 carried;
- AD-149–152 DEFAULT_APPLIED;
- AD-153–160 new;
- AD-130 and AD-85 pending.

## 2.1 S94 questions — defaults applied (no explicit author answer; the external review endorses AD-149 and AD-150)

| AD         | Applied default                                                                                                                                                                                                                                                          |
| ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **AD-149** | Keep P\* as a premise. No new connection (Berry or otherwise) is introduced unless a native, gapped Hermitian eigenbundle is first established. Q is derived only by global descent from native data.                                                                    |
| **AD-150** | **YES.** Jointly constrain (A_F, Γ, D_F) by first order, unimodularity, reality/KO, anomaly cancellation, irreducibility and separating vector. The single Higgs doublet is a **comparison** output, never a constraint. A non-SM survivor set is an admissible outcome. |
| **AD-151** | **YES.** Identify the invariance algebra of the full Hermitian J_ch-compatible D_F family per branch, as an output.                                                                                                                                                         |
| **AD-152** | Both deformation families (volume-preserving, dilation) are declared; neither is the source growth path (NOT_SOURCE_SPECIFIED).                                                                                                                                          |

## 2.2 New for S95 (defaults apply)

| AD         | Question                                                                                            | Default                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------- | --------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **AD-153** | New algebra layers                                                                                  | **YES:** `GraphHolonomyStarAlgebra` (extending CCDRFinitePath / FiniteCategory / MatrixLie), `ReductiveIncidenceInvariantAlgebra`, `TannakianReconstructionAlgebra`, all as concrete algebras in `ConcreteMathematics`. `QuiverRepresentationAlgebra` is **optional**, and its stability parameter must be derived (Rule 125). Jordan/Peirce, Clifford/Spin and DGA/L∞ are **extended**, not duplicated. |
| **AD-154** | Native tensor set 𝒯                                                                                | A frozen list with provenance: q (split form on ℂ^{10}), σ, h = q(σ·,·), ε_L (volume on L), J_ch (spectral charge conjugation), the target complex structure I_L as a separately named structure, Clifford action on the 16, the projector field P_x, Kato transports and the Plücker embedding. Include only items actually present in native artefacts; absent/unverified items remain absent. Any addition (especially P_Q) is a labelled premise.                                                                                                                                                     |
| **AD-155** | χ_k dimension convention                                                                            | Both readings reported; AD-121 primary.                                                                                                                                                                                                                                                                                                                                                                  |
| **AD-156** | Higgs count                                                                                         | First report complex irreducible multiplicities (1,2)_{+1/2} and (1,2)_{−1/2} in Ω¹_D(A_F) under the unimodular reconstructed group; then impose Hermitian/reality/J_ch identifications and report the number of independent real physical scalar multiplets. The one-Higgs-doublet result is a comparison only (AD-150), never a constraint.                                                                                                                                                                                                                                                                            |
| **AD-157** | Kato Dirichlet label energy (\mathcal E(N)=\sum\_{(y,y')}\lVert P\_{N(y')}-U P\_{N(y)}U^\*\rVert^2) | CANDIDATE. It selects A3 only if its minimisation is derived from the dynamics (Rule 112).                                                                                                                                                                                                                                                                                                               |
| **AD-158** | Residue fraction f (post-event)                                                                     | Symbolic. The termination threshold is derived as a function of f; no value is supplied.                                                                                                                                                                                                                                                                                                                 |
| **AD-159** | Extremal-eigenspace genericity for rank                                                             | CONDITIONAL on the extremal-eigenspace rule (AD-141 candidate). Never a rank law by itself (Rule 74).                                                                                                                                                                                                                                                                                                    |
| **AD-160** | H-ISO (Hermitian isometry ι* h_L = g) | CONDITIONAL_PREMISE in its own typed branch, separate from supplied-ι (AD-140). H-ISO alone does not select n or construct ι/Q. The native gate closes only if H-ISO, the relevant n, and ι are derived from frozen native data with a unique/equivariant carrier construction. |

Ask AD-161 onward only for genuine decisions.

---

# 3. MATHEMATICAL TARGETS

## 3.1 GraphHolonomyStarAlgebra (Block B) — GPT priority 2

1. **Carrier.** A finite graph with:
   - vertex fibres ((L_x) with h);
   - edge transports (U_e) (unitary, exact; singular edges flagged);
   - the path groupoid (a `FiniteCategory` with `is-groupoid` true);
   - connected components and basepoints.
2. **Operations:**
   - `path-transport`, `cycle-basis`, `holonomy-group-generators`;
   - `generated-star-algebra` (exact closure under ·, +, \*);
   - `centre`, `commutant`, `wedderburn` (central idempotents and matrix units; certified);
   - `invariant-subspaces(k)` (classification of common invariant k-planes as a variety: points, families, empty);
   - `projector-lattice`;
   - `path-independence`, `cocycle-check`, `unitarity-check`;
   - `basepoint-conjugation`.
3. **H-HOL-D.** Per component, decide unique, family (with dimension) or none, from certified Wedderburn data. If the generated unital *-algebra is (A=⊕_i M_{n_i}(ℂ)) on (H=⊕_i ℂ^{n_i}⊗ℂ^{m_i}), prove that its invariant k-plane variety is (coprod_{d:0≤d_i≤m_i, Σ_i n_i d_i=k} prod_i Gr(d_i,m_i)). It is unique iff this disjoint union has exactly one admissible dimension vector and every Grassmannian factor is a point (d_i=0 or d_i=m_i). Multiplicity one alone is not sufficient. Reconcile with T7064 and T7066.
4. **Inter-component gluing (N6).**
   - Is there native data relating fibres of different components: shared vertices, the (OG^+) ambient geodesic transport (the continuum ∇ between base points), or star overlaps?
   - Decide whether a common invariant plane across components is definable. If not: `GLUING[absent]`, with the exact missing datum.
5. **Kato Dirichlet energy (AD-157).**
   - The zero set of (\mathcal E) is exactly the set of parallel label sections (prove).
   - On each component, relate the zero set to the invariant-plane variety.
   - On stars: zero set vs A3. Expect: on components with a unique Q the only parallel constant section is Q; one-line stars are zeros only if Q is parallel there.
   - Report whether (\mathcal E)-minimisation would select A3, and which dynamics would be needed (Rule 112).
6. **Discrete ≠ continuum (Rule 120).** The continuum curvature span (𝔲(5)) (T7075) is carried. No finite-graph result is promoted to a continuum statement.

## 3.2 ReductiveIncidenceInvariantAlgebra (Block C) — GPT priority 1

1. **Plücker ring.** (\mathbb Q[p\_{ij}]\_{i\<j\le5}) modulo the Plücker ideal of (Gr(2,5)) (5 quadrics). Provide:
   - an exact Gröbner basis (Buchberger over ℚ, registered);
   - Hilbert function (degree 5, dim 6);
   - membership and normal forms;
   - a decomposability test.
2. **Incidence.**
   - Lines (\ell_i,\ell_j\subset\mathbb P^4) meet ⇔ (p_i\wedge p_j=0\in\Lambda^4\cong(\mathbb C^5)^\*).
   - Star incidence varieties: coordinate rings for the 84 stars as ideals in (\prod Gr(2,5)), with exact dimension and degree where feasible.
3. **SL(5) invariants and covariants (bounded profile).**
   - Implement the relevant bracket/covariant constructions for the declared copies of (Λ²ℂ⁵), and state exactly which part of the first fundamental theorem is implemented.
   - Compute exact multigraded character decompositions for ( (Λ²ℂ⁵)^{⊕k} ) in the preregistered range (k≤4, each copy degree ≤3); use exact weight multiplicities and dominant-weight peeling.
   - Invariant dimension is the trivial-representation multiplicity, cross-checked by Molien–Weyl only where the contour/residue calculation is fully specified. Do not claim an unrestricted invariant-theory engine from this bounded profile.
4. **Nullcone theorem (N5).**
   - Prove that the one-line configuration lies in the SL(5) nullcone (Hilbert–Mumford one-parameter subgroup), so every non-constant invariant vanishes there and on every unstable configuration.
   - Compute the Hesselink stratum of A3 and of the 70 unstable multi-line stars.
   - Conclusion: `INVARIANT_BLIND[SL5]` for A3 selection.
5. **What can see A3.**
   - **(a)** Incidence covariants (p_i\wedge p_j) and (p_i\otimes p_j) modulo the line: A3 ⇔ all (p_i) proportional ⇔ (\mathrm{rank},[p_1\ldots p_k]=1). This restates Gram rank 1 (Rule 112).
   - **(b)** Hermitian U(5) invariants (\mathrm{tr}(P_iP_j)), the Gram spectrum and higher traces (\mathrm{tr}(P\_{i_1}\cdots P\_{i_m})). Compute the generated invariant algebra (trace invariants of k projectors: Procesi–Razmyslov) and its separating power on the 84 stars.
   - **(c)** Jordan–Peirce invariants. Using the existing `ExceptionalJordanPairAlgebra` Peirce machinery, give the Peirce decomposition of each star label relative to the vacuum tripotent and the joint Peirce spaces, and decide whether a Peirce condition is equivalent to A3 *without encoding one line*.
6. **Orbit-closure and stabiliser certificates.**
   - Closures of the 84 star orbits under SL5 (containment via one-parameter-subgroup limits).
   - Stabiliser Lie algebras (regression T7086).
   - A Hasse diagram of orbit closures.
7. **Overlap and descent.** Algebraic conditions on overlaps of local configurations (two-patch, star overlaps) for a common label, in the Plücker ring: an ideal (I\_{\rm desc}). Decide whether (I\_{\rm desc}) is generated by native relations or needs the A3 generator.
8. **Last stable star.** Star 71 (the GIT-stable one) gets a full invariant profile; decide whether any native invariant separates it from A3 without a weight.
9. **A3 terminal.** `A3_DERIVED[mechanism]`, `A3_PREMISE` with an exact characterisation list, or `A3_REFUTED`.

## 3.3 TannakianReconstructionAlgebra and the H-ISO carrier (Block D) — GPT priority 3 + N9

1. **Category.** The rigid symmetric tensor category (\langle\mathcal T\rangle) generated by (L), (\bar L), (\Lambda^kL), the 16, (H_F), (S_x) (physical) and the morphisms in 𝒯 (AD-154). Fibre functor: forgetful to finite-dimensional vector spaces.
2. **Reconstruction.**
   - (G\_{\mathcal T}=\mathrm{Aut}^\otimes(\omega)) = the stabiliser of 𝒯 in (\prod GL) (computed by linear equations on the Lie algebra plus a component check).
   - Its Lie algebra, compact real form, centre, and (\pi_0) where computable.
   - Branching of every object.
3. **Decisive Schur test.** Compute (End_{<𝒯>}(L)).
   - If it is isomorphic to ℂ, there is no nontrivial native idempotent in End_{<𝒯>}(L), hence no rank-2 projector arising as a morphism of this generated category (theorem).
   - If it contains a rank-2 idempotent, exhibit its image, rank and provenance; this is a native Q only if the idempotent is generated by the frozen native category, not appended as a premise.
   - Repeat with native holonomies added per component (𝒯∪{U_γ}); compare with H-HOL-D.
4. **Matter and families.**
   - Multiplicity spaces (\mathrm{Hom}*{G}(V*\lambda,H_F)) for each irreducible (V\_\lambda) of the reconstructed (or reduced) group.
   - The family number is (\dim\mathrm{Hom}*G(V*{\rm gen},\ker D)), not an index.
   - State exactly which object would have to carry a 3-dimensional multiplicity space.
5. **H-ISO carrier test (N9; AD-160).** Keep three objects distinct: the target complex structure I_L, the spectral charge-conjugation operator J_ch, and the real-linear candidate map ι:S_x→L_R.
   - **(a)** For a real-linear isometric ι, prove that the vanishing Kähler form on ι(S_x), equivalently ι* h_L = g as a real Hermitian pullback, is equivalent to total reality of the image. Define Kähler angles using I_L. Do not use J_ch in this geometric construction.
   - **(b)** For each fixed n, prove U(5)-transitivity on ordered Hermitian-orthonormal real n-frames. State separately the pointwise stabiliser, the setwise stabiliser of the real image (O(n)×U(5−n)), and the stabiliser of its complex span. This is one orbit for fixed n; it does not select n or construct a native ι.
   - **(c)** Define E_C=span_C(ι(S_x)). Under total reality it has complex dimension n and gives ℂ⁵=E_C⊕E_C^⊥. For n=2, the orbit-level candidate Q is E_C; for n=3, it is E_C^⊥; for n≥4 no canonical 2-plane follows. These are conditional orbit-level constructions only.
   - **(d)** Compare with T7102: a faithful Spin(3) 3+2 representation requires both the complexified vector action on E_C and a separately established spinor action on the candidate 2-plane. Test the induced action on the 16; do not infer the spinor map from the splitting alone.
   - **(e)** Seek a derivation of H-ISO, n and ι from the frozen native data (q, σ, h, ε_L, I_L, Clifford action and native morphisms), or construct a countermodel satisfying every frozen native condition with nonzero Kähler angle. A supplied ι is a conditional premise, not a native derivation.
   - **(f)** Compare with Q_hol only after independently derived carrier data exist. A post-hoc choice of ι that maps E_C or E_C^⊥ to a prescribed Q_hol is expected from U(5)-transitivity and is not a matching theorem. A meaningful match must preserve/intertwine the frozen native tensor set and be unique/equivariant under its stabiliser (Rule 129).

## 3.4 Spectral triple: fields, not blocks (Block E)

1. **METHOD_INVALID (N3).** T7134 reclassified; the regression shows that the CC comparator branch has ≥ 4 doublet blocks.
2. **Fluctuation module.**
   - Compute (Ω¹_D=span{a[D,b]}) per branch (exact span); then its Hermitian part and J_ch-symmetrised part (A+J_ch A J_ch^{-1}), with the correct KO sign.
   - Decompose under the reconstructed unimodular gauge group into complex irreducibles. Report (1,2)_{+1/2} and (1,2)_{−1/2} multiplicities separately, as well as colour-triplet and other scalar summands.
   - Determine the induced real structure, conjugate pairing, gauge equivalences and independent physical multiplets. Do not automatically count a conjugate pair as two independent Higgs fields.
3. **Comparator check.** On A1=(ℂ⊕ℍ⊕M₃), KO-6 branches with the CC D_F support, recover exactly one independent complex Higgs doublet after the reality/conjugation identification, with no independent leptoquark multiplet (EXTERNAL_COMPARATOR sanity). If this fails, the method is wrong.
4. **AD-150 joint constraints** on all 5464 D_F≠0 branches, applied jointly and also separately:
   - first order (done);
   - unimodularity;
   - reality/KO;
   - anomaly cancellation of the represented fermions under the reconstructed gauge group;
   - irreducibility of (A_F, H_F, J);
   - existence of a separating vector (CC 2008 conditions, EXTERNAL_COMPARATOR for the theorem; the computation is native);
   - generic D_F (no accidental zero blocks).

   Report the survivor set. The Higgs count is computed on survivors, never imposed.
5. **AD-151.** The invariance algebra of the full Hermitian J_ch-compatible D_F family per surviving branch; identify it (ideal summary) and compare with (𝔰𝔲(3)⊕𝔰𝔲(2)⊕𝔲(1)) as a comparator, not a target.
6. **Spectral terminal.** `SPECTRAL_SELECTED[branch set]`, `SPECTRAL_UNDERDETERMINED[survivors]` or `SPECTRAL_NON_SM[survivors]`, with the conditionality on Q (P\*, holonomy, or H-ISO branch) carried.

## 3.5 Orientation and internal Dirac operator (Block F)

- **Orientation from geometry:**
  - The normal orientation of the leaf quotient (U\to U/E) (orientable distribution? (w_1(E)) on the support).
  - Boundary orientation of the event region.
  - A reflection on the fibre induced by a native isometry (or its absence).
  - The induced (\mathbb Z_2) on spinors.

  Do not force the sign into Kato holonomy (spin lift +1 carried).
- **Internal Dirac operator:**
  - Declare the fibre manifold/finite graph, Hilbert space, dense domain (or full finite-dimensional domain), inner product, boundary conditions, connection, Clifford action and grading. Construct an actual self-adjoint Dirac-type operator (or a stated finite-dimensional self-adjoint analogue) and verify its symmetry/KO relations.
  - A curved connection may have nonzero curvature (d_∇² need not vanish); do not treat it as a flat cochain complex or infer a cohomology complex without an independently proved differential.
  - Compute kernel and cokernel as representations of the reconstructed group. The family multiplicity is the dimension of the generation-multiplicity space; the index alone is never a count (Rule 95).
- **Optional quiver (AD-153):**
  - The star quiver (k arms (\mathbb C^2\hookrightarrow\mathbb C^5)), with dimension vectors, decomposition, (\mathrm{Ext}^1) and (\mathrm{Ext}^2);
  - stability chambers only with derived θ;
  - test whether A3 is a distinguished module (e.g. a maximal direct summand of type (Q^{\oplus k})) or a forced multiplicity.

## 3.6 Trigger stream (Block G)

1. **T7166 repair and source homogeneity (N2; Rules 122, 131).**
   - Recompute χ_k from the exact CCDR v7.10 source definition, with numerator, denominator, densities, spatial measures and time measure written explicitly.
   - For each dimension convention and each declared scaling (spatial homothety with time fixed; joint space-time scaling where the source permits it), derive the homogeneity weight w from the transformation of every term. Report χ_k(λV)=λ^wχ_k(V) only when the exact source formula proves it. Do not assume w=1, and do not transfer an exponent from one convention or measure to another.
   - Derive the shape-Hessian scaling from that proved homogeneity and state the hypotheses under which its sign/eigenvalue crossings are unchanged. Compute rather than hard-code.
   - Separate geometry, deformation family and dynamics. A Morse index is stated only for a specified functional, critical point, constraint manifold and second-variation convention; do not carry forward “k−1 is a maximum” without recomputation.
2. **Dynamics declared.** Gradient ascent, gradient descent, Hamiltonian and stochastic (Langevin/transfer) versions are separate models. For each, state its actual state space, functional, mobility/symplectic/noise data and well-posedness assumptions. Decide stability/attraction/repulsion from the linearised evolution, not from labels alone. No arbitrary Landau potential or mobility constant (Rule 125); any coefficient not derived remains symbolic/supplied.
3. **Native anisotropy tensor.**
   - Derive U_ab from the source contraction (occupancy M_ab and the Weyl/matter terms) by polarisation over all frames (S93 T6935).
   - Prove that the source data define a quadratic form on the full vector space. Values on a finite set of adapted-frame diagonal directions do not determine off-diagonal entries unless the quadratic identity/polarisation theorem is proved.
   - Prove the tensor law under O(n) and overlap consistency. Record `native`, `supplied` or `not constructed` with provenance.
4. **Hessian response.** At the symmetric point, derive the exact constrained expansion F(s;U) on the trace-free shape space for boxes and ellipsoids in both dimension conventions.
   - Let H be the actual constrained Hessian. A linear-response formula of the form s* = −H^{-1}g_0 is allowed only if H is invertible on the stated subspace and g_0 is derived as the actual first-order forcing; record the sign convention and remainder estimate.
   - A cubic/eigenvalue splitting term is used only if it occurs in the derived expansion with its exact coefficient. Do not assume a term tr(s²U⁰) or infer eigenvector alignment without calculation.
5. **Mode → direction theorem.** Under each declared dynamics, compute the linearised evolution operator around the symmetric state, including the mobility/constraint projection. Derive which eigenspace, if any, is unstable/fastest/selected. It may coincide with an extremal eigenspace of U⁰ only under proved hypotheses. Define E_coll and r from that result; retain AD-159 as CONDITIONAL and otherwise report `MODE_DIRECTION_MAP ABSENT`.
6. **Genericity theorem (conditional use).** For real symmetric n×n U, prove that the stratum with an extremal eigenvalue of multiplicity r has codimension r(r+1)/2−1 (with the hypotheses and the distinction between a specified repeated eigenvalue and the extremal ordering stated). Thus simple extremal spectrum is generic; r≥2 is nongeneric. This is a statement about generic symmetric tensors, not a CCDR rank law and not evidence that the mode-selection premise holds.
7. **Post-event state map (N4; Rules 124, 132).**
   - Define the complete map (S,A,G,μ,…)↦(S_post,A_post,G_post,μ_post,…) with the residue term S_residue=fS_E and all redistribution/normalisation rules. Keep f symbolic and define its admissible range from the source.
   - If, and only if, the derived map gives S_post=S(1−fη), the other factors are independent of f, χ_pre=1, and χ_post(f)=ρ(1−fη) with ρ=χ_post(0)>0 and η=S_E/S>0, then strict re-trigger χ_post>1 is equivalent to f<(1−ρ^{-1})/η. State equality separately for a ≥1 threshold and check whether the threshold lies in the allowed f-range.
   - If A_post, G_post, μ_post or η depend on f, derive the full inequality χ_post(f)>1 and its solution set. ρ at f=0 alone is insufficient. No universal threshold f<1−ρ^{-1} is permitted.
8. **CDT transfer operator (comparator only).**
   - Compute exact finite-cutoff 2D CDT transfer matrices (Ambjørn–Loll) and declared small 3D slice-space matrices. State boundary conditions, cutoff and coupling domain.
   - Prove positivity/Perron–Frobenius and calculate exact characteristic polynomials or certified spectral intervals and finite-cutoff gaps.
   - Label these `FINITE_CUTOFF_COMPARATOR`; do not identify them with the P7 physical dimension, continuum relaxation rate or τ_relax without a controlled scaling/continuum argument. Decide whether τ_relax≶τ_retrig follows without rates; otherwise AD-139 remains symbolic.
9. **Direct capacity χ_{k,r}.** Attempt derivation from the same entropy-area functional on the quotient using coarea and the derived fibre measure, not from KK normalisation. Report `DERIVED` or `NOT_DERIVED[exact missing datum]`. S_active+S_residue=S_total remains AD-124 unless derived.
10. **Saturation support, quotient and confluence.**
    - CCDR supplies a regional functional χ_k(V). Define the family of saturated regions V with χ_k(V)≥1 and, only if mathematically justified, its union/closure as a regional support U_sat. A pointwise superlevel set {x:χ(x)≥1} requires a separately derived local density χ(x); otherwise it is invalid.
    - Prove integrability of E_coll from Frobenius (involutivity) for the actual smooth distribution. Give polynomial integrable and non-integrable witnesses, without assuming a global distribution exists across eigenvalue crossings.
    - Prove Hausdorff/regular leaf-space and bundle-like metric conditions where claimed; track volume, mass, entropy and fibre measure by coarea.
    - For asynchronous overlaps, distinguish local diamond property, termination/well-foundedness and global confluence. Newman gives local confluence ⇒ global confluence only when termination holds. Since CCDR permits ongoing cascades, prove a stronger direct confluence property or restrict conclusions to terminating subdomains/finite prefixes. Keep the contact witness as a non-confluence counterexample.
11. **Arrow 1.** χ_k→1 ⇒ critical dynamics ⇒ E_coll as a typed arrow, with its exact construction, hypotheses, falsifier and scope (Rule 126).

## 3.7 Integration chain and release (Block H)

- **The typed chain.**
  1. (\chi_k\to1)
  2. → critical dynamics
  3. → (E\_{\rm coll})
  4. → (Q, ι) only if a native, unique/equivariant map derives both ι and n from frozen data; otherwise keep Q_hol and the supplied-ι H-ISO orbit candidate as separate conditional branches, not as an E_coll arrow.
  5. → (A_F, Γ, D_F) only along the corresponding typed carrier branch
  6. → gauge, Higgs, matter
  7. → chirality, families

  For each arrow record the construction (operation id), hypotheses, falsification test, test result and status. Compose. Any non-native arrow keeps `SEPARATE_PROGRAMMES[arrow]`.
- **E₈/ℤ₅.** Vinberg support enumeration (θ-group nilpotent orbits via supports of the graded root system) as far as feasible; classification only.
- **SST-95:** STRICT governing; SPLIT_ALL separate; gate v30.
- **Verification and release:** Rules 115, 121 and 127.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block     | Tasks           |   Count | Focus                                                                                                                                           |
| --------- | --------------- | ------: | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| A         | T7211–T7225     |      15 | Preflight, S95-MERGE, errata N1–N9, ADs, rules 117–135, prereg                                                                                  |
| B         | T7226–T7250     |      25 | GraphHolonomyStarAlgebra: path groupoid, certified Wedderburn, invariant planes, H-HOL-D, gluing, Dirichlet energy                              |
| C         | T7251–T7275     |      25 | ReductiveIncidenceInvariantAlgebra: Plücker ring, incidence, SL5 / U5 invariants, nullcone, Peirce, closures, descent, A3                       |
| D         | T7276–T7295     |      20 | TannakianReconstructionAlgebra; End_𝒯(L); H-ISO carrier theorem; Spin(3) 3+2; multiplicity spaces                                              |
| E         | T7296–T7315     |      20 | Fluctuation module; Higgs/leptoquark fields; CC sanity; AD-150 joint constraints; AD-151                                                        |
| F         | T7316–T7325     |      10 | Orientation from quotient geometry; internal Dirac operator; optional quiver                                                                    |
| G         | T7326–T7355     |      30 | Trigger stream: T7166 repair, axes, dynamics, U_ab, Hessian response, genericity, termination, CDT gap, χ\_{k,r}, quotient, confluence, arrow 1 |
| H         | T7356–T7380     |      25 | Integration chain; E₈ supports; SST-95; verification; release                                                                                   |
| **Total** | **T7211–T7380** | **170** |                                                                                                                                                 |

All task IDs are unique. The allocation remains exactly 170 tasks, T7211–T7380. ★ marks a critical task, which needs a terminal verdict (Rule 55). New Rules 128–135 are included in the T7220 verifier.

## Block A — preflight, S95-MERGE, errata N1–N9, decisions, rules 117–135, preregistration (T7211–T7225; 15 tasks)

**T7211 — Branch and input snapshot.** Record the branch, actual HEAD, parents, tree, public HEAD, runtimes, operation and graph counts, and the pointer, all with full SHAs. Expected public HEAD: `b8f6c268…` (refetch; do not assume).

**T7212 — S94 bundle verification.** Verify the bundle and resolve S94 MERGE…FINAL `5d8c6426` (tree `d5dd896a`), refs session80–86 and 88–94, and the tags.

**T7213 — S95-MERGE (N1).** A two-parent merge of the actual public head and `5d8c6426` that keeps the S94-FINAL tree. It restores:

- `docs/prompts/SESSION93_…` and `SESSION94_…`;
- `docs/audit/inputs/Session92_audit.md`;
- the 7 `mathematics-coverage/` shards;
- `.gitattributes`, `.gitignore` and the modes.

It untracks `mathematics-coverage.json` and removes `pax_global_header`. Record the classes **by path**.

**T7214 — Baseline reproduction.** - Focused S94 test plus coverage (10/0).

- `check_independent94` 48/48.
- `verify_session94` 134/134 with mutants 49/49.
- Coverage assemble.
- CI_NOT_RUN unless run.

**T7215 — Errata N1.** `ERRATA_S94_IN_S95.md`: the upload channel drops new directories and docs paths (3 sessions running); a stale tracked monolith. The S94 record is immutable.

**T7216 — Errata N2–N3.** - **T7166 → `HARD_CODED`** (`Session94Transition.java`, `t.row(7166, k, true, k - 1)`; the `fam` loop is geometry, not deformation family).

- **T7134 → `METHOD_INVALID`** (`Session94Spectral.java`, `doubletHalf == 1 && doublets == 1` counts blocks; the CC model has 4 doublet blocks).

Give exact lines and the reason for each.

**T7217 — Errata N4–N6.** - **N4:** T7171 is `TAUTOLOGICAL` under the KK normalisation.

- **N5:** A3 lies in the SL5 nullcone (invariant blindness).
- **N6:** the 17 components are disconnected; vacuum-fibre Q needs gluing data.

**T7218 — Errata N7–N9.** - **N7:** infrastructure gaps (Toeplitz-only C\*, inferred Wedderburn types, bounded L∞, ad hoc Gröbner).

- **N8:** χ_k convention unlabelled.
- **N9:** T7107 moduli are a real-isometry artefact; Hermitian isometry leaves one orbit.

**T7219 — AD file.** [`AUTHOR_DECISIONS_S95.json`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FAUTHOR_DECISIONS_S95.json "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S95.json"): AD-1–148 carried; AD-149–152 DEFAULT_APPLIED (with the external-review endorsement noted); AD-130 and AD-85 pending; AD-153–160 defaults.

**T7220 — ★ Rulebook 117–135.** Implement rules 117–135 in the verifier with positive and negative tests:

- invariant group declared and nullcone check;
- frozen 𝒯 with I_L/J_ch distinction;
- certified Wedderburn and exact invariant-plane variety/point criterion;
- discrete/continuum labels;
- **literal-verdict scan of ★ `t.row` calls**;
- geometry/family/dynamics axis typing;
- complex and real physical field counts without conjugate double-counting;
- source-derived homogeneity exponent;
- full f-dependent post-event map and threshold;
- regional-vs-pointwise saturation typing;
- Newman termination precondition;
- bounded algebra scope/budget;
- derived-parameter provenance;
- arrow triples;
- upload-completeness assertions.

**T7221 — ★ Freeze data.** Freeze by hash:

- 81 vertices, projectors, 129 edges (2 singular), 94 triangles, 63 cycles, 17 components;
- the 84 stars and the two-patch configuration;
- W sectors and the 5568 order-zero census;
- the χ_k series;
- source quotes (χ_k at line 39, S_total at line 45, line 249; Synthesis line 9).

**T7222 — ★ Freeze PR-ALG95.** Specifications for the three new finite exact algebras (AD-153):

- carriers, operations, laws and explicit supported domains;
- coefficient fields, number fields and certified square roots;
- Wedderburn certificate format and invariant-plane variety algorithm;
- Buchberger order, degree/variable bounds and termination/resource budget;
- character range (k≤4, per-copy degree≤3) and exact method;
- Tannakian category generation bound;
- mandatory frontier labels for computations outside the certified profile.

Also the optional quiver spec with the derived-θ requirement.

**T7223 — ★ Freeze PR-SM95.** Freeze:

- the 𝒯 list with provenance (AD-154), with I_L distinct from J_ch;
- the End_𝒯(L) decision rule;
- H-ISO theorem statements (a)–(f), explicitly separating fixed-n orbit geometry from a native ι/n derivation;
- the fluctuation-module algorithm and complex/real physical Higgs field definitions (AD-156);
- the CC sanity test;
- the joint-constraint list and order (AD-150);
- the invariance-algebra identification (AD-151);
- the internal Dirac data checklist.

**T7224 — ★ Freeze PR-TRIG95, gate v30, ledger and DAG.** Freeze:

- the three axes;
- the dynamics list;
- the fully polarised U_ab construction and its all-frame validation;
- source-derived homogeneity exponents and Hessian response conditions;
- dynamics-dependent mode selection and genericity assumptions;
- the full post-event map with symbolic f and η;
- the transfer-matrix cutoffs;
- the χ\_{k,r} attempt specification;
- the quotient and confluence tests;
- the arrow template (construction, conditions, falsifier);
- truth tables, 170 tasks and stars, and an acyclic DAG.

**T7225 — ★ S95-PREREG (git-verified).** Commit the PR files, errata, AD file and ledger. No `groupimp/src/main` change. PREREG must be an ancestor of FLOW. Disclose any exploratory runs.

## Block B — GraphHolonomyStarAlgebra: path groupoid, certified Wedderburn, H-HOL-D, gluing, Kato Dirichlet energy (T7226–T7250; 25 tasks)

**T7226 — ★ Carrier `GraphHolonomyStarAlgebra`.** A concrete algebra over the transport-graph carrier: vertex fibres with h, unitary edge transports in exact number fields, and singular-edge flags. Register it in `ConcreteMathematics`. It reuses `FiniteCategoryAlgebra`, `MatrixLieRepresentationAlgebra` and `CCDRFinitePathAlgebra` data rather than copying them.

**T7227 — ★ Path groupoid.** Build the path groupoid as a `FiniteCategory` (is-groupoid = true, computed), with components and basepoints. Regression: 17 components.

**T7228 — ★ Transport checks.** Registered `unitarity-check`, `inverse-check` ((U\_{xy}U\_{yx}=P_x)) and `cocycle-check` on triangles, which reports curvature, not failure (Rule 105). Regression: 127/129.

**T7229 — ★ Path transport and path dependence.** `path-transport` composes along paths. `path-independence` decides, per component, whether transport is path independent (flat). Report the curvature witnesses.

**T7230 — ★ Holonomy generators.** `cycle-basis` and `holonomy-group-generators` at the basepoint (63 cycles; 24 non-identity; det 1). Regression only for the numbers; new operations.

**T7231 — ★ Generated *-algebra.** `generated-star-algebra`: exact closure of the holonomy generators under products, sums and adjoints, per component. Report dimensions; compare with T7063 {1:10, 3:4, 10:2, 17:1}.

**T7232 — ★ Centre.** `centre` together with central idempotents (exact) per component.

**T7233 — ★ Commutant.** `commutant` (exact linear algebra), with dimension and basis.

**T7234 — ★ Certified Wedderburn.** `wedderburn`: matrix units (e^{(i)}*{ab}) satisfying (e*{ab}e\_{cd}=\delta\_{bc}e\_{ad}), (e^\**{ab}=e*{ba}) and (\sum e\_{aa}=1), with block sizes (n_i) and multiplicities (m_i) on (\mathbb C^5) (Rule 119).

**T7235 — ★ Reconciliation.** Compare the certified types with the inferred T7064 types on 17/17 components. Any mismatch is an S94 erratum.

**T7236 — ★ Invariant-plane classification theorem (Rule 128).** For (A=⊕_i M_{n_i}(ℂ)) acting on (H=⊕_i ℂ^{n_i}⊗ℂ^{m_i}), prove that every invariant k-plane is (⊕_i ℂ^{n_i}⊗W_i), with W_i⊂ℂ^{m_i} and Σ_i n_i dim(W_i)=k. The full variety is the disjoint union (coprod_{d:0≤d_i≤m_i, Σ_i n_i d_i=k} ∏_i Gr(d_i,m_i)). Implement `invariant-subspaces(k)` returning the complete variety and its dimension. It is a single point iff exactly one admissible dimension vector exists and each factor is a point (d_i=0 or d_i=m_i); “multiplicity one” alone is insufficient.

**T7237 — ★ H-HOL-D per component.** Apply the classification at k = 2 on the 17 components: unique, family (with dimension) or none. Regression: 2 unique / 14 degenerate / 1 none. Scoped to the graph (Rule 120).

**T7238 — ★ Projector lattice.** Native invariant projectors per component (central and block projectors). The lattice they generate; which elements have rank 2.

**T7239 — ★ Functorial actions.** Actions on (\Lambda^2L), (\Lambda^{\rm even}L) (16) and (\bar L) through the functor, with certified Wedderburn decomposition of each. Regression: T7072.

**T7240 — ★ Basepoint conjugation.** Prove that all invariants (dimension, centre, blocks, invariant-plane varieties) are conjugation-invariant along transports.

**T7241 — ★ Inter-component data inventory (N6).** List every native datum relating different components: shared vertices, star overlaps, ambient (OG^+) geodesics between basepoints, and common vacuum fibre. Each with provenance.

**T7242 — ★ Ambient transport.** Continuum ∇ = P d along (OG^+) geodesics between component basepoints, computed exactly where possible and labelled CONTINUUM. Does it intertwine the unique planes of CX-PL and CX86-PLANE3?

**T7243 — ★ GLUING verdict.** `GLUING[native]` if a common invariant plane across components is defined by native data; otherwise `GLUING[absent]`, with the exact missing datum.

**T7244 — ★ Kato Dirichlet energy.** `dirichlet-label-energy`: (\mathcal E(N)=\sum_e\lVert P\_{N(y')}-U_eP\_{N(y)}U_e^\*\rVert^2). Prove: (\mathcal E=0) ⇔ N is a parallel section of the induced bundle on (Gr(2,L)) (AD-157).

**T7245 — ★ Zero set vs invariant variety.** Per component: the zero set of (\mathcal E) restricted to constant-at-basepoint data equals the invariant-plane variety (prove). Hence it is unique on the 2 reducing components.

**T7246 — ★ Zero set on stars.** On the 84 star subcomplexes: which label assignments are zeros. Compare with A3 (13 one-line) and with the 26 parallel-label stars (T7069). The equality to A3 is an output (Rule 91).

**T7247 — ★ Minimisation status.** Which dynamics would minimise (\mathcal E) (a gradient flow on label sections), and whether CCDR/P7 supplies it natively. Otherwise `CANDIDATE` (Rule 112).

**T7248 — Independent recomputation.** An independent Wedderburn decomposition (own code, numpy/sympy exact) of the 17 component algebras, the H-HOL-D counts and the Dirichlet zero sets. No session code.

**T7249 — Certificates and provenance.** Lean `decide` certificates for the invariant-plane decision rule (with negative controls); provenance rows; `CONNECTION_HOLONOMY_S95.md` generated from JSON.

**T7250 — ★ Connection terminal.** `H_HOL_D[...]` + `GLUING[...]` + `DIRICHLET_ZERO_SET[...]`, giving Q at the vacuum fibre derived or P\* carried, with the exact reason.

## Block C — ReductiveIncidenceInvariantAlgebra: Plücker ring, incidence, SL5 / U5 invariants, nullcone, Jordan–Peirce, closures, descent, A3 (T7251–T7275; 25 tasks)

**T7251 — ★ Carrier `ReductiveIncidenceInvariantAlgebra`.** Polynomial rings with a declared reductive group action (SL5, U5 via the Hermitian form, finite subgroups) and weight data. Register it. It extends `RationalMultivariatePolynomialAlgebra`; it does not duplicate `FiniteTensorInvariantAlgebra`.

**T7252 — ★ Gröbner engine.** Implement registered exact Buchberger operations (grevlex/lex) over ℚ and ℚ(i), with normal form and ideal membership, under the declared degree, variable-count, coefficient-height and resource budgets (Rule 135). The Plücker ideal of Gr(2,5) (5 quadrics) gets a reduced Gröbner basis. Regression: `groebner-84`; inputs outside the certified budget are explicitly blocked, not silently generalized.

**T7253 — ★ Hilbert function.** Hilbert series of the Plücker ring: dimension 7 affine (6 projective), degree 5. Exact.

**T7254 — ★ Decomposability and normal forms.** Decomposability test of (p\in\Lambda^2) ((p\wedge p=0)), plus normal forms; certify all 84-star labels. Regression: T7090.

**T7255 — ★ Incidence covariant.** Prove that (\ell_i\cap\ell_j\neq\emptyset) ⇔ (p_i\wedge p_j=0\in\Lambda^4) and (\ell_i=\ell_j) ⇔ (p_i\parallel p_j). The incidence graph of each star is computed from covariants.

**T7256 — ★ Star incidence ideals.** Ideals in (\prod Gr(2,5)) for the incidence pattern of each star type: exact dimension and degree where feasible, with a budget and an honest report.

**T7257 — ★ Character decomposition.** Compute exact multigraded weight multiplicities for the k-copy representation (Λ²ℂ⁵)^{⊕k}, k≤4 and per-copy degree≤3, and decompose into SL5 irreducibles by dominant-weight peeling. State the coefficient field and basis ordering; do not leave the tensor-power notation ambiguous.

**T7258 — ★ SL5 invariants.** Within the preregistered profile of T7257, compute invariant dimensions (trivial multiplicity), cross-check by Molien–Weyl residues only when the contour/residue calculation is fully specified, and produce bracket (two-ε) generators/bases in the certified low-degree range. State exactly which first-fundamental-theorem consequences are implemented; no unrestricted FFT engine is claimed.

**T7259 — ★ Nullcone membership of A3 (N5).** A one-parameter subgroup λ with weights making every (p_i) (all equal to one line) have positive weight; hence A3 ⊂ nullcone. Certificate. Every non-constant SL5-invariant vanishes on A3.

**T7260 — ★ Hesselink strata.** Optimal destabilising 1-PS (Kempf) and Hesselink stratum for the 13 one-line stars, the 70 unstable multi-line stars, and the semistable status of star 71. Regression: T7081–T7085.

**T7261 — ★ INVARIANT_BLIND theorem.** SL5-invariant polynomials cannot separate A3 from any other nullcone configuration. Therefore no SL5-invariant selector of A3 exists. `INVARIANT_BLIND[SL5]`.

**T7262 — ★ Selector regression in the verifier.** Rule 117 check: any S95 selector built from SL5-invariants that is evaluated on nullcone configurations fails the verifier. A mutant that inserts one must be killed.

**T7263 — ★ U5 trace invariants.** Trace invariants (\mathrm{tr}(P\_{i_1}\cdots P\_{i_m})) of k rank-2 projectors on (\mathbb C^5): generators up to the Razmyslov–Procesi degree bound, and their separating power on the 84 stars (orbit classes distinguished).

**T7264 — ★ What separates A3.** List every invariant or covariant characterisation of A3 found (Gram rank 1, stabiliser dim 13, (p_i\parallel p_j), trace identities such as (\mathrm{tr}(P_iP_j)=2\ \forall i,j)). Classify each as RESTATEMENT unless a native mechanism forces it (Rule 112).

**T7265 — ★ Peirce decomposition of labels.** Using `ExceptionalJordanPairAlgebra` (`ejp-peirce-certificate`, `ejp-nested-peirce-flag`), compute the Peirce decomposition of each star label relative to the vacuum tripotent, and the joint Peirce spaces of the star.

**T7266 — ★ Peirce A3 test.** Is there a Peirce condition (e.g. joint Peirce-2 space of dimension d, compatibility of Peirce frames) equivalent to A3 that does not encode one line? Prove it or give a counterexample star.

**T7267 — ★ Orbit closures.** SL5 orbit-closure containments among the 84 star orbits via 1-PS limits, with certificates and a Hasse diagram.

**T7268 — ★ Stabiliser types.** Stabiliser Lie algebras per orbit (regression T7086–T7088), with types identified by `simple-ideal-summary`.

**T7269 — ★ Descent ideal.** For the two-patch configuration and every star overlap: the ideal (I\_{\rm desc}) in the Plücker ring that expresses "the local labels agree on the overlap". Exact generators.

**T7270 — ★ Descent decision.** Is (I\_{\rm desc}) generated by native relations (incidence, Plücker, transport), or does it need the A3 generator (p_i\wedge p_j) as an extra premise? Verdict.

**T7271 — ★ Star 71 profile.** Full invariant, covariant, trace and Peirce profile of the GIT-stable star 71. Does any native invariant separate it from A3 without a weight?

**T7272 — ★ A3 terminal.** `A3_DERIVED[mechanism]`, `A3_PREMISE[exact characterisation list; INVARIANT_BLIND[SL5]]` or `A3_REFUTED`.

**T7273 — Independent recomputation.** sympy Gröbner and Hilbert series, characters by brute-force weight counting, nullcone 1-PS certificates, and trace invariants on the 84 stars. No session code.

**T7274 — Certificates and provenance.** Lean certificates for the nullcone weight inequalities (with negative controls); provenance; `INVARIANTS_A3_S95.md` from JSON.

**T7275 — ★ Reductive-layer terminal.** A summary of what the new algebra proved (FFT basis, nullcone, Hesselink, trace separation, Peirce, descent), each with its certificate.

## Block D — TannakianReconstructionAlgebra; End_𝒯(L); H-ISO carrier theorem; Spin(3) 3+2; multiplicity spaces (T7276–T7295; 20 tasks)

**T7276 — ★ Carrier `TannakianReconstructionAlgebra`.** Objects: finite-dimensional representations given by Lie-algebra and group generators; tensor, dual, Hom by exact linear equations; fibre functor = forgetful. Register it. It is distinct from `FusionCategoryAlgebra` (symmetric, with a fibre functor).

**T7277 — ★ Native tensor set 𝒯.** Freeze 𝒯 (AD-154) with provenance per tensor: q, σ, h, ε_L, target complex structure I_L, spectral charge conjugation J_ch, Clifford γ on the 16, P_x, Kato U_e, the Plücker map. Each entry has a blob/line or prior-artefact reference.

**T7278 — ★ Hom spaces.** Generate (\langle\mathcal T\rangle) up to the frozen bound, with exact Hom spaces between L, (\bar L), (\Lambda^kL), 16, (H_F) and (S_x).

**T7279 — ★ Reconstructed group.** Compute 𝔤_𝒯={X:X·T=0 for all T∈𝒯} using the MatrixLie stabiliser, with a component check. Identify the actual Lie algebra, compact form and group components. u(5) and su(5) are comparators only, not expected targets or imposed answers.

**T7280 — ★ Compact form and branching.** Compact real form, centre and branching of every object of the category.

**T7281 — ★ Schur test.** Compute End_{<𝒯>}(L) at a vertex. If it is ℂ, prove `NO_NATIVE_P_Q[vertex data]` for this generated category. A native Q requires an orthogonal rank-2 projection P_Q satisfying P_Q²=P_Q=P_Q*, with certified image/rank and proof that it is generated by frozen native morphisms; an arbitrary/non-self-adjoint idempotent or appended projector is a premise, not a native Q.

**T7282 — ★ Holonomy-enlarged categories.** Per component, (\mathcal T\cup{U\_\gamma}): End(L) = the commutant of the generated \*-algebra. Recover H-HOL-D (B) as a Tannakian theorem, and check consistency.

**T7283 — ★ H-ISO (a).** For real-linear isometric ι:S_x→L_R, prove the equivalence between vanishing Kähler form on ι(S_x), the Hermitian pullback being the real metric, and total reality. Define the target complex structure as I_L, not J_ch. Proof plus exact witnesses (regression T7107 ω = −2 for the older real-isometry branch).

**T7284 — ★ H-ISO (b).** For each fixed n=2,3,4, prove U(5)-transitivity on ordered Hermitian-orthonormal real n-frames. Distinguish stabiliser of the map (pointwise), setwise stabiliser of its real image (O(n)×U(5−n)), and stabiliser of the complex span. Report `IOTA_ORBIT[one U(5)-orbit for fixed n]`; do not claim H-ISO selects n or provides a native ι.

**T7285 — ★ H-ISO (c).** Let I_L be the target complex structure (not J_ch) and E_C=span_C(ι(S_x)); under H-ISO, dim_C E_C=n. The complex splitting stabiliser in SU(5) is S(U(n)×U(5−n)). The orbit-level 2-plane candidate is Q_ISO=E_C for n=2 and Q_ISO=E_C^⊥ for n=3; no 2-plane follows for n≥4. Report both dimension conventions (N8), but do not select physical n unless the native source determines it.

**T7286 — ★ H-ISO (d): Spin(3) 3+2.** For n=3, test whether SO(S_x) acts on E_C as the complexified vector representation. A faithful 3+2 also needs an independently native spinor action on Q_ISO: is there a native Spin(S_x)→U(Q) map? Give the action on the 16 and its branching (regression T7102). The splitting alone does not imply this map.

**T7287 — ★ H-ISO (e): native or independent.** Seek a native derivation of the H-ISO condition, the dimension n and the map ι from the frozen tensors (compatibility with σ,q,h,ε_L,I_L, Clifford action and native morphisms), or construct a countermodel satisfying every frozen native condition with a nonzero Kähler angle. Use J_ch only in spectral compatibility tests. Verdict `H_ISO[native | conditional | refuted]` plus `IOTA_NATIVE[...]` and `IOTA_DIMENSION[...]`.

**T7288 — ★ H-ISO (f): comparison.** First record the vacuity control: by U(5)-transitivity, for fixed n=2 or 3 a supplied ι can be chosen to realise any prescribed 2-plane (directly or as E_C^⊥), so existence of a post-hoc ι matching Q_hol is not evidence. Then test whether a unique/equivariant ι and Q are forced by the frozen tensor set and its stabiliser, and whether the resulting map intertwines the holonomy data on CX-PL and CX86-PLANE3. Report `Q_MATCH[forced equivariant match | post-hoc match | no match]` (Rules 91, 129).

**T7289 — ★ H-ISO downstream.** Add P_{Q_ISO} to 𝒯 only as an explicitly labelled premise (AD-160), with P_{Q_ISO}²=P_{Q_ISO}=P_{Q_ISO}*. Compute the new stabiliser as the actual intersection G_𝒯∩Stab(P_Q). S(U(2)×U(3)) is only the benchmark stabiliser of a 2-plane inside an ambient SU(5); do not impose equality if G_𝒯 is smaller/different or if ε_L/other tensors alter the stabiliser. Feed any resulting A_F and Γ candidates to Block E as a separate conditional branch.

**T7290 — ★ Matter multiplicity spaces.** (\mathrm{Hom}*G(V*\lambda,H_F)) for each irreducible of the reduced group, with exact dimensions.

**T7291 — ★ Family requirement.** State exactly which object would need a 3-dimensional multiplicity space for three generations. Check whether any native object in (\langle\mathcal T\rangle) has one. No index-as-count.

**T7292 — ★ PS branch regression.** Compare the supplied-ι Pati–Salam branch (AD-140, conditional) with the H-ISO branch; record overlaps and differences. Neither closes the native gate.

**T7293 — Independent recomputation.** Independent stabiliser Lie algebra of 𝒯, End(L), the H-ISO orbit (random Hermitian-isometric frames conjugated exactly) and the (E\_{\mathbb C}) splitting. No session code.

**T7294 — Certificates and provenance.** Certificates; provenance; `TANNAKIAN_CARRIER_S95.md` from JSON.

**T7295 — ★ Q-CARRIER terminal.** `Q_CARRIER[native | H_ISO-conditional | not native]`, with End_𝒯(L), the H-ISO verdict and the holonomy comparison.

## Block E — spectral triple: fluctuation module, Higgs and leptoquark fields, CC sanity, AD-150 joint constraints, AD-151 (T7296–T7315; 20 tasks)

**T7296 — ★ METHOD_INVALID T7134 (N3).** Reclassify. Regression: the CC comparator branch has ≥ 4 doublet blocks under the S94 criterion, which rejects it.

**T7297 — ★ Fluctuation module.** Per order-zero branch with D_F≠0: an exact basis of (\Omega^1_D=\mathrm{span}{a[D,b]}) over the 24 real generators.

**T7298 — ★ Physical fluctuations.** Hermitian part and J-symmetrisation (A+\epsilon'JAJ^{-1}); real dimension.

**T7299 — ★ Decomposition.** Decompose as a representation of (SU(A_F)) (unimodular version as well) into irreducibles: characters plus explicit isotypic projectors.

**T7300 — ★ Higgs fields.** Report complex multiplicities (1,2)_{+1/2} and (1,2)_{−1/2} separately, then the number of independent physical scalar multiplets after the induced real structure/reality and gauge identifications (AD-156). Comparison output only.

**T7301 — ★ Other scalar fields.** Colour-triplet (leptoquark), colour-octet and singlet scalar summands per branch.

**T7302 — ★ CC sanity check.** On A1=(ℂ⊕ℍ⊕M₃), KO-6, with D_F supported on the CC Yukawa and Majorana blocks: after reality/conjugation identification, the method must return exactly one independent complex Higgs doublet and no independent leptoquark multiplet. Failure means METHOD_INVALID and stops E.

**T7303 — ★ Constraint: unimodularity.** (\lambda^a\det(m)^b=1) classes (121 regression). Effect on the field content and the gauge group per branch.

**T7304 — ★ Constraint: reality and KO.** J, ε, ε', ε'' consistency per Γ and branch.

**T7305 — ★ Constraint: anomaly.** Anomaly cancellation of the represented fermions under the reconstructed (unimodular) gauge group, per branch, exact.

**T7306 — ★ Constraint: irreducibility.** Irreducibility of ((A_F,H_F,J)) (no proper invariant subspace commuting with A_F and J).

**T7307 — ★ Constraint: separating vector.** Existence of a separating vector for the A_F action (CC 2008 condition, EXTERNAL_COMPARATOR for the theorem; native computation).

**T7308 — ★ Constraint: generic D_F.** Survivors are evaluated at a generic point of the D_F family (no accidental zero blocks); certify genericity by rank.

**T7309 — ★ Joint survivor set.** The constraint matrix (each alone, all jointly) over the branches. Joint survivors, with algebra, Γ, KO and counts.

**T7310 — ★ Field content on survivors.** Higgs, leptoquark and other scalars, plus the fermion representation, on the survivors. Output only; never used to filter.

**T7311 — ★ AD-151 invariance algebra.** The invariance algebra of the full Hermitian J_ch-compatible D_F family per survivor; `simple-ideal-summary`; compare with su(3)+su(2)+u(1) as a comparator only.

**T7312 — ★ Q conditionality.** Repeat on the H-ISO branch (D) and the holonomy-Q components (B). Report the differences.

**T7313 — Independent recomputation.** Independent fluctuation span, decomposition and constraint matrix (own tensor model, rank mod p). No session code.

**T7314 — Provenance and document.** Provenance; `SPECTRAL_TRIPLE_S95.md` from JSON.

**T7315 — ★ Spectral terminal.** `SPECTRAL_SELECTED`, `SPECTRAL_UNDERDETERMINED` or `SPECTRAL_NON_SM`[survivors], with conditionality on Q and the field counts as comparisons.

## Block F — orientation from quotient geometry; internal Dirac operator; optional quiver (T7316–T7325; 10 tasks)

**T7316 — ★ Normal orientation.** Orientability of (E\_{\rm coll}) and of the normal bundle on the event support ((w_1)), computed on the Block G candidate distributions. Rule 103: (w_1) is not a local system.

**T7317 — ★ Boundary and reflection.** Boundary orientation of the event region; a native fibre isometry (reflection) or a proof of its absence. Fixed-point set.

**T7318 — ★ Induced spinor ℤ₂.** The induced involution on spinors and on the 16 (if any). Relation to the Γ candidates (\Gamma\_{pa}), (\Gamma_Q), (\Gamma\_{pa}\Gamma_Q).

**T7319 — ★ Orientation terminal.** `ORIENTATION[derived | NOT_DERIVED[missing datum]]`; spin lift +1 carried.

**T7320 — ★ Internal Dirac data.** Declare the fibre graph/manifold, Hilbert space, dense domain (or finite-dimensional full domain), inner product, boundary conditions, connection, Clifford action, grading and reality data. Construct an actual self-adjoint Dirac-type operator (or a clearly stated finite-dimensional self-adjoint analogue) and verify its required commutation/KO relations. Curvature of the connection is allowed; do not assume d_∇²=0 or treat a curved connection as a cochain differential. A missing operator/domain item makes the result BLOCKED.

**T7321 — ★ Kernel as a representation.** Compute kernel and cokernel of the declared self-adjoint operator and decompose them as representations of the reconstructed group (D). Compute generation multiplicity spaces Hom_G(V_gen,ker D); do not infer the family number from an index.

**T7322 — ★ Family terminal.** `FAMILY[derived n | UNDERDETERMINED[missing multiplicity space]]`. Index ≠ count (Rule 95).

**T7323 — ★ Quiver (optional).** `QuiverRepresentationAlgebra`: star quiver with k arms (\mathbb C^2\to\mathbb C^5); representations of the 84 stars; indecomposable decomposition; (\mathrm{Ext}^1) and (\mathrm{Ext}^2).

**T7324 — ★ Quiver stability and A3.** Stability only for θ derived from CCDR/P7 data (Rule 125); else `CONDITIONAL[supplied θ]`. Is A3 a forced module type (e.g. a maximal (Q^{\oplus k}) summand)? Does any forced multiplicity appear?

**T7325 — Independent recomputation and provenance.** Independent kernel and quiver decomposition; provenance; `ORIENTATION_FAMILY_S95.md` from JSON.

## Block G — trigger stream: T7166 repair, axes, dynamics, U_ab, Hessian response, genericity, termination, CDT transfer gap, χ\_{k,r}, quotient, confluence, arrow 1 (T7326–T7355; 30 tasks)

**T7326 — ★ HARD_CODED T7166.** Reclassify. Add a mutant (flip the literal) that the S95 verifier kills through Rule 121.

**T7327 — ★ Homogeneity lemma.** Compute the exact source-derived homogeneity exponent w for χ_k(λV)=λ^wχ_k(V), separately for both dimension conventions and for spatial-only versus joint space-time scaling where applicable. Derive w from the actual measures and density weights; do not assume w=1. Derive Hessian scaling and any no-crossing conclusion only under proved exact-homogeneity and positivity hypotheses. Box and ellipsoid; replaces T7166.

**T7328 — ★ Conventions (N8).** Every χ_k coefficient (gradient, Hessian, cubic, quartic) under both readings: literal (k spatial axes) and AD-121 (n = k − 1 spatial). Table.

**T7329 — ★ Axis separation.** Refactor geometry, deformation family and dynamics as separate typed parameters (Rule 122). Recompute the constrained Morse index for each declared functional/family and state maximum/minimum/saddle only from the second variation. Do not carry the S94 “k−1 maximum” statement without a fresh derivation.

**T7330 — ★ Gradient dynamics.** Derive gradient ascent/descent on the declared shape space with symbolic positive mobility. Compute the linearised flow operator and determine attraction/repulsion and collapse-direction candidates from its spectrum, not from a preassigned sign or extremal eigenvalue.

**T7331 — ★ Hamiltonian and stochastic dynamics.** Derive Hamiltonian and stochastic (transfer/Langevin) versions with all symplectic/noise/drift assumptions explicit. A conservative Hamiltonian flow has no dissipative attractor absent additional structure; stochastic mode selection requires an invariant-measure/large-deviation argument. No supplied Landau potential (Rule 125).

**T7332 — ★ Native U_ab.** Derive the quadratic form from the source contraction (occupancy M_ab, Weyl and matter terms) and recover U_ab by exact polarisation over all frames (S93 T6935). Prove the quadratic identity and determine every off-diagonal coefficient; adapted-frame diagonal samples alone are insufficient. Record native, supplied or not constructed.

**T7333 — ★ Tensor law and overlap.** (U\mapsto RUR^T) under O(n) (prove) and consistency on chart overlaps.

**T7334 — ★ Linear response.** Derive the constrained expansion F(s;U) for box and ellipsoid in both conventions. Only if the constrained Hessian H is invertible on the trace-free variation space and the forcing g_0 is derived may the response be written s*=−H^{-1}g_0. Prove any alignment with U⁰ rather than assume it; give exact coefficients and remainder conditions.

**T7335 — ★ Cubic splitting.** Determine whether the exact derived expansion contains a quadratic-shape coupling of the form tr(s²U⁰) or another splitting term. Compute its coefficient and resulting Hessian spectrum; do not assume this term or conclude splitting from U⁰ eigenvalues without derivation. Regression: T7167 block counts.

**T7336 — ★ Mode → direction.** Under each declared dynamics compute the actual linearised evolution operator (including mobility, constraints and the derived U coupling). E_coll is the selected eigenspace only if the calculation proves it coincides with an extremal eigenspace of U⁰. Define r as its multiplicity only after that proof; keep AD-159 conditional. Otherwise `MODE_DIRECTION_MAP ABSENT`.

**T7337 — ★ Genericity theorem.** For real symmetric n×n tensors, prove the codimension r(r+1)/2−1 of the stratum with a repeated eigenvalue of multiplicity r, and state the open inequalities needed for that eigenvalue to be extremal. Simple extremal spectrum is generic; isotropy is maximally special. Exact proof plus Lean arithmetic. This is not a CCDR rank law and does not establish mode selection (Rules 74, 159).

**T7338 — ★ Post-event state map.** Derive the complete map (S,A,G,μ,…)↦(S_post,A_post,G_post,μ_post,…) with symbolic f (AD-158), S_residue=fS_E (AD-124), and explicit redistribution/normalisation rules. Do not assume A_post, G_post or μ_post are independent of f; state the source for every component.

**T7339 — ★ Termination threshold.** Derive χ_post(f)>1 (or ≥1, with the convention stated) from T7338 for boxes and interval/circle fibres. Only under the proved factorisation χ_post(f)=ρ(1−fη), χ_pre=1, ρ>0, η>0 and f-independent remaining factors may the strict threshold be written f<(1−ρ^{-1})/η; handle η=0, ρ≤1, allowed f-range and equality. If factors depend on f, solve the full inequality. T7171 is `TAUTOLOGICAL` only at the normalisation point where the identity is actually shown.

**T7340 — ★ Sequence classification.** Classify bounded, terminating and runaway sequences using the full f-dependent post-event map and its admissible parameter range. Prove monotonicity/contractivity or an alternative criterion; do not use an unproved universal threshold. Runaway with an undetermined residue/map is `RUNAWAY_OBSTRUCTION`.

**T7341 — ★ 2D CDT transfer matrix.** Compute the exact finite-cutoff 2D CDT transfer matrix with declared spatial-length cutoff and boundary conditions (Ambjørn–Loll is an EXTERNAL_COMPARATOR for the continuum Hamiltonian). Prove positivity/Perron–Frobenius only on the stated parameter domain. Label all spectra finite-cutoff comparators.

**T7342 — ★ Small 3D transfer.** Compute transfer matrices on explicitly declared small 3D slice spaces and cutoffs. Prove positivity and report the exact/certified spectrum. These are finite-dimensional comparison data, not a derivation of a 4D/5D P7 continuum operator.

**T7343 — ★ Gap and ordering.** Compute finite-cutoff spectral gaps and symbolic relaxation scales in lattice units. Do not identify them with a physical τ_relax without a controlled scaling/continuum map to the CCDR sector. Decide whether τ_relax≶τ_retrig is derivable without rates; otherwise AD-139 stays symbolic (`TRANSFER_GAP[finite-cutoff comparator only | missing scaling map]`).

**T7344 — ★ χ\_{k,r} attempt.** Post-event capacity from coarea on the quotient with fibre measure, not from KK normalisation. `DERIVED` or `NOT_DERIVED[missing datum]`.

**T7345 — ★ Residue entropy status.** (S\_{\rm active}+S\_{\rm residue}=S\_{\rm total}): a derivation or AD-124 carried.

**T7346 — ★ Regional support.** Starting from regional χ_k(V), define the saturated-region family {V:χ_k(V)≥1} and, if justified, U_sat=closure(union of those V). Prove regularity and state the region class. Do not define {x:χ(x)≥1} unless a pointwise density χ(x) is independently derived.

**T7347 — ★ Integrability.** On each open regular stratum where the selected eigenvalue multiplicity is constant and its eigenspaces form a smooth constant-rank distribution, prove by Frobenius that the distribution is integrable iff it is involutive. Give polynomial integrable and non-integrable witnesses. At eigenvalue-crossing or rank-change loci, stratify separately; do not apply the regular-distribution theorem across those loci.

**T7348 — ★ Leaf space.** Hausdorff and regular conditions; bundle-like metric; S85 regressions.

**T7349 — ★ Coarea tracking.** Volume, mass, entropy and fibre measure through (U\to U/E) by the coarea formula (exact on boxes and ellipsoids).

**T7350 — ★ Asynchronous confluence.** Prove local diamond properties for the specified commuting rank-1 events. Apply Newman’s lemma only after proving termination/well-foundedness. Since the CCDR source allows ongoing cascades, otherwise prove a stronger direct confluence property or limit the claim to terminating subdomains/finite prefixes. Retain the contact witness as a non-confluence counterexample.

**T7351 — ★ History vs rank.** Prove that telescoping (direct vs sequential giving the same final observable) does not identify (r\_{\rm direct}) or (m\_{\rm cascade}). The four variables stay separate (Rule 84).

**T7352 — ★ Arrow 1.** (\chi_k\to1\Rightarrow) critical dynamics (\Rightarrow E\_{\rm coll}): construction, conditions and a falsifier (e.g. isotropic U gives no selection), all typed (Rule 126).

**T7353 — Independent recomputation.** Homogeneity, both conventions, response coefficients, the threshold, transfer gaps and the genericity arithmetic. No session code.

**T7354 — Certificates and provenance.** Lean arithmetic; provenance; `TRIGGER_MECHANISM_S95.md` from JSON.

**T7355 — ★ Transition terminal.** `TRANSITION[...]` with the axes, dynamics, U_ab status, mode→direction, genericity, termination, gap, χ\_{k,r}, quotient and confluence.

## Block H — typed integration chain, E₈ supports, SST-95, verification, release (T7356–T7380; 25 tasks)

**T7356 — ★ Arrow 2: E_coll → (Q, ι).** Test the H-ISO and holonomy branches separately. H-ISO supplies only a fixed-n orbit-level Q_ISO from a supplied ι; H-HOL-D supplies componentwise Q_hol only where the invariant-plane variety is a point. Neither alone constructs a native ι or an E_coll-to-carrier map. Derive a native arrow only from a unique/equivariant construction using frozen native data that connects E_coll to both ι and Q; otherwise report the exact conditional branches and missing map. Include a Kähler-angle countermodel as a falsifier.

**T7357 — ★ Arrow 3: (Q, ι) → (A_F, Γ, D_F).** From Block D and E survivors, distinguish the native-carrier branch from the explicitly premise-labelled P_Q / supplied-ι branches. Give the construction, conditions, falsifier and status for each; no conditional input may be relabelled native.

**T7358 — ★ Arrow 4: → gauge, Higgs, matter.** Reconstructed group, field content and multiplicity spaces: construction, conditions, falsifier and status.

**T7359 — ★ Arrow 5: → chirality, families.** From Block F: construction, conditions, falsifier and status.

**T7360 — ★ Chain composition.** Compose the arrows. `COMMON_ORIGIN[typed chain]` only if every arrow is native; otherwise `SEPARATE_PROGRAMMES[arrows]` with the exact missing items (Rule 126).

**T7361 — ★ E₈ Vinberg supports.** Enumerate supports in the ℤ₅-graded root system (integer inner grading, S94), with θ-group nilpotent-orbit candidates as far as feasible. Classification only (Rule 90).

**T7362 — ★ E₈ orbit status.** Orbits classified, or `BLOCKED_WITH_EXACT_REASON` with the enumeration frontier.

**T7363 — ★ Cross-workstream matrix.** L1–L4; comparator v2.7; the cross-workstream matrix from verdicts.

**T7364 — ★ SST-95 STRICT.** Governing terminal recomputed from the block terminals.

**T7365 — SPLIT_ALL.** Separate terminal; AD-85 pending.

**T7366 — ★ Gate v30 and diagram.** Truth tables; the diagram generated from T-verdicts.

**T7367 — ★ Ledger.** All 170 verdicts, with the ★ check and 0 violations.

**T7368 — ★ Operations and coverage.** All new operations registered (three algebras, optional quiver, session ops), MathTool-visible and in the typed graph; coverage shards updated; the coverage test passes.

**T7369 — ★ Focused tests.** Focused Maven for the S95 tests, the coverage test and the S94 regression; chunked if needed.

**T7370 — ★ Independent checks.** `check_independent95.py` (no session code), all blocks.

**T7371 — ★ Verifier and mutants.** `verify_session95.py` with ≥ 100 checks, including the Rule 121 literal scan, plus mutants (hard-coded verdict, block-count Higgs, conjugate-field double count, SL5-invariant selector on nullcone, false invariant-plane uniqueness by multiplicity-one, post-hoc H-ISO match, assumed homogeneity exponent, omitted η in the threshold, pointwise χ superlevel without density, Newman without termination, supplied θ, untyped arrow).

**T7372 — ★ RESULTS and VERIFY commits.** Evidence, telemetry and regenerated documents.

**T7373 — ★ Release fixpoint.** Committed = fresh (Rule 115).

**T7374 — ★ Archive.** Parts plus union manifest = FINAL.

**T7375 — ★ Public delta.** Against the *actual* public head; dry-run tree = FINAL tree.

**T7376 — ★ Public-tree profiles.** CONTENT and WEB_UPLOAD profiles assert docs/prompts, docs/audit/inputs and the coverage shards, and that no monolith is tracked (Rule 127).

**T7377 — ★ Bundle and push.** `session95.bundle` (refs session80–86, 88–95). `git push` is the primary channel; the handoff states that the web UI drops new directories.

**T7378 — ★ WEB_UPLOAD_FIXUP.** A per-path checklist, including the directories that must be created by hand.

**T7379 — ★ FINAL commit.** `RELEASE_S95.json` with the artefact hashes.

**T7380 — ★ Handoff.** Handoff with the T7381 pointer and author questions AD-161 onward, each with a default.

---

# 5. REQUIRED DEPENDENCY ORDER

1. **Block A first.** T7225 (PREREG) is an ancestor of FLOW and makes no `src/main` change.
2. **Block B:** T7226–T7230 → T7231–T7235 → T7236–T7240 → T7241–T7243. T7244–T7247 need T7237.
3. **Block C:**
   - T7251–T7258 are independent of B.
   - T7259–T7262 need T7257–T7258.
   - T7265–T7266 reuse the existing EJP Peirce operations.
   - T7269–T7270 need T7255 and T7244.
   - T7272 needs T7246, T7261, T7264 and T7266.
4. **Block D:**
   - T7276–T7280 → T7281. T7282 needs T7234.
   - T7283–T7286 are independent of B and C. T7287 comes before T7288–T7289.
   - T7288 needs T7237 and the frozen 𝒯 stabiliser from T7279–T7281; a post-hoc match alone cannot satisfy it.
5. **Block E:**
   - T7296–T7300 → T7302 (CC sanity). A failure stops E as METHOD_INVALID.
   - T7303–T7309 → T7310–T7312. T7312 needs T7289.
6. **Block F:** T7316 needs T7347. T7321 needs T7279. T7323–T7324 are optional.
7. **Block G:**
   - T7326–T7329 first.
   - T7332–T7333 → T7334–T7337.
   - T7338–T7340 are independent of the U_ab tasks.
   - T7341–T7343 are independent.
   - T7347 needs T7336.
8. **Block H:**
   - T7356–T7360 follow every block terminal.
   - T7361–T7362 are independent.
   - T7375–T7378 come before T7379.
   - T7373 (fixpoint) comes before FINAL.

A failed prerequisite makes its dependent ★ tasks `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Architecture

The pipeline is **Algebra → concrete builder / registered operations → MathTool → typed flow**.

**New concrete algebras** (AD-153), registered in `ConcreteMathematics`, each with carrier predicate, operations, laws, coverage-manifest entries and positive and negative tests:

| Algebra                                  | Carrier                                                          | Minimum operations                                                                                                                                                                                                                                                                                     |
| ---------------------------------------- | ---------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `GraphHolonomyStarAlgebra`               | transport graph with fibres, exact unitary edges, singular flags | path-groupoid, components, path-transport, path-independence, cycle-basis, holonomy-group-generators, generated-star-algebra, centre, commutant, wedderburn, invariant-subspaces, projector-lattice, unitarity-check, cocycle-check, basepoint-conjugation, dirichlet-label-energy, dirichlet-zero-set |
| `ReductiveIncidenceInvariantAlgebra`     | polynomial ring with reductive action data                       | groebner-basis, normal-form, ideal-member, hilbert-series, plucker-ideal, decomposable, incidence-covariant, character-decomposition, invariant-dimension, molien-weyl, bracket-invariants, one-ps-weights, nullcone-certificate, hesselink-stratum, trace-invariants, orbit-closure, descent-ideal    |
| `TannakianReconstructionAlgebra`         | finite symmetric tensor category with fibre functor              | object, tensor, dual, hom, end, generate, reconstruct-lie, compact-form, centre, branching, multiplicity-space, schur-test, add-tensor (premise-labelled)                                                                                                                                              |
| `QuiverRepresentationAlgebra` (optional) | quiver plus representation                                       | dimension-vector, decompose, ext1, ext2, stability (θ input must carry provenance; otherwise result CONDITIONAL)                                                                                                                                                                                       |

**Extensions, not new families:**

- `ExceptionalJordanPairAlgebra`: joint Peirce operations for stars.
- `CliffordSpinorModuleAlgebra` / `SpinGeometryAlgebra`: an H-ISO test and (E\_{\mathbb C}) splitting.
- `BoundedLInfinityAlgebra`: no change unless the χ variational problem needs it, and then only with the bound raised and justified.
- `CCDRFinitePathSession95Operations`: session operations.
- `DAOModuleFlow`, typed graph, extension register and scenario catalog.

**Operations never take any of the following as input:**

- Q, a target plane or a target holonomy;
- A3 as a constraint;
- a stability θ, a linearisation or an anisotropy direction without provenance;
- Γ_F or A_F chosen for the result;
- D_F entries, a Higgs count, a family count;
- a rank or a direction.

Comparisons with targets are separate operations (Rule 91).

## 6.2 Exactness and bounded scope

- Number fields with certified square roots (Kato), ℚ(i) and exact rationals.
- Gröbner over ℚ/ℚ(i) with explicit variable, degree and resource budgets; the implemented core may be reusable, but only completed bounded profiles are certified.
- Characters by exact weight counting in the preregistered k≤4, per-copy degree≤3 profile.
- No floating-point evidence for exact algebraic claims.
- Transfer-matrix spectra: exact characteristic polynomials or certified intervals, explicitly labelled finite-cutoff comparators.
- Any computation outside a certified domain reports `BLOCKED_WITH_EXACT_REASON`, `OPEN` or `UNDERDETERMINED`; do not extrapolate bounded samples into a general theorem.

## 6.3 Certificates

| Area        | Certificate                                                                                                                                                       |
| ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| \*-algebra  | closure basis; central idempotents; matrix units; commutant basis; invariant-plane varieties                                                                      |
| Invariants  | Gröbner basis (with S-pair log); Hilbert series; character tables; Molien–Weyl residue; 1-PS weights; Hesselink data; trace-invariant evaluations; descent ideals |
| Tannakian   | 𝒯 provenance; Hom bases; Lie stabiliser basis; End(L); branching                                                                                                 |
| H-ISO       | orbit-transitivity proof; witnesses; splitting stabiliser; comparison                                                                                             |
| Spectral    | fluctuation basis; isotypic projectors; constraint matrix; CC sanity                                                                                              |
| Trigger     | symbolic expansions per axis and convention; response coefficients; genericity arithmetic; threshold proof; transfer matrices; coarea identities; confluence      |
| Integration | an arrow table with operation ids and falsifier results                                                                                                           |
| Release     | prereg chain; fixpoint; size gate; archive; delta; Rule 127 profiles                                                                                              |

## 6.4 Discipline

- **Texts:** quoted by blob and line; no amendment.
- **External results** carry `EXTERNAL_COMPARATOR` / MODULO with assumptions stated: Wedderburn–Artin, Ambrose–Singer, the first fundamental theorem (Weyl), Hilbert–Mumford / Kempf / Hesselink, Procesi–Razmyslov, Deligne–Milne Tannakian duality, Chamseddine–Connes 2008, Ambjørn–Loll, von Neumann–Wigner, Frobenius, Newman, the coarea formula.
- **Numerology firewall:** unchanged.
- **CI:** claim it only if it was actually run.

---

# 7. OUTPUT FILES

```text
SESSION95_REPORT_T7211_PLUS.md
SESSION95_HANDOFF.md
RELEASE_S95.json
WEB_UPLOAD_FIXUP.md
docs/prompts/SESSION95_PROMPT_T7211-T7380.md
docs/audit/inputs/Session94_audit.md
docs/audit/AUTHOR_DECISIONS_S95.json
docs/audit/ERRATA_S94_IN_S95.md
docs/audit/CONNECTION_HOLONOMY_S95.md
docs/audit/INVARIANTS_A3_S95.md
docs/audit/TANNAKIAN_CARRIER_S95.md
docs/audit/SPECTRAL_TRIPLE_S95.md
docs/audit/ORIENTATION_FAMILY_S95.md
docs/audit/TRIGGER_MECHANISM_S95.md
docs/audit/INTEGRATION_CHAIN_S95.md
docs/audit/STRATIFICATION_GATE_S95.md
docs/audit/SST95_LAYERED_STRUCTURAL_THEOREM.md
docs/audit/PROVENANCE_S95.md
docs/audit/evidence/session95/TASK7211_PLUS_*.json
docs/audit/evidence/session95/preregistration/PR-*.json
formal/session95/
tools/session95/{check_independent95.py, verify_session95.py, write_session95.py, reproduce95.sh, check_public_tree.py, make_public_delta.py, ops95.tsv}
session95.bundle
zip/algebraphysicsflows_session95_source.partNN.zip + UNION_MANIFEST.json
PUBLIC_DELTA_S95.zip + DELETE_LIST.txt + MODES.txt + apply_public_delta.sh

```

## 7.1 Required report tables

All tables are generated from JSON:

1. Input/ref state and S95-MERGE classes by path.
2. AD-149–160, AD-130 and AD-85.
3. Errata N1–N9.
4. New algebras: carriers, operations, laws.
5. Path groupoid and transport checks.
6. Generated \*-algebras and certified Wedderburn.
7. Invariant-plane varieties and **H-HOL-D**.
8. Gluing.
9. Dirichlet zero sets.
10. **Connection terminal.**
11. Plücker / Gröbner / Hilbert.
12. Incidence covariants.
13. Characters and SL5 invariants.
14. **Nullcone / Hesselink / INVARIANT_BLIND.**
15. U5 trace invariants.
16. Peirce.
17. Orbit closures.
18. Descent ideals.
19. **A3 terminal.**
20. 𝒯 and Hom spaces.
21. Reconstructed group.
22. **End_𝒯(L).**
23. **H-ISO (a)–(f).**
24. Multiplicity spaces.
25. **Q-CARRIER.**
26. Fluctuation modules.
27. Field counts.
28. CC sanity.
29. Constraint matrix.
30. Survivors.
31. Invariance algebras.
32. **SPECTRAL terminal.**
33. Orientation.
34. Internal Dirac kernel.
35. **FAMILY.**
36. Quiver (optional).
37. T7166 repair and conventions.
38. Dynamics.
39. U_ab.
40. Response.
41. Genericity.
42. Post-event and termination.
43. Transfer gap.
44. χ\_{k,r}.
45. Quotient, coarea, confluence.
46. **TRANSITION.**
47. **Integration arrows.**
48. E₈ supports.
49. Cross-workstream matrix.
50. L1–L4.
51. Comparator v2.7.
52. **SST-95: STRICT (governing) and SPLIT_ALL (separate).**
53. Gate v30 and the diagram.
54. All 170 verdicts with the ★ check.
55. Verification (committed = fresh).
56. Release (size gate, archive, delta, Rule 127 profiles).
57. Limitations and T7381 onward.

## 7.2 Handoff first line

If verified:

> `HISTORY: session95.bundle VERIFIED (refs session80..86, session88..95; Session87 void per AD-86). PRIMARY: git fetch session95.bundle session95 && git push origin session95:ccdr-derivation-audit (the GitHub web UI has dropped new directories, docs/prompts and docs/audit/inputs in S92, S93 and S94). If the web UI must be used: apply PUBLIC_DELTA_S95.zip on top of public head <sha>; create every directory listed in WEB_UPLOAD_FIXUP.md (mathematics-coverage/, docs/prompts/, docs/audit/inputs/) and upload each file; delete pax_global_header and the tracked mathematics-coverage.json; create .gitattributes/.gitignore in the editor; then run python3 tools/session95/check_public_tree.py --profile WEB_UPLOAD <new head> <FINAL>; CONTENT must PASS with 0 missing paths.`

Otherwise, state exactly what was delivered.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

1. Exactly 170 tasks, T7211–T7380, with one verdict each; every ★ terminal; 0 violations.
2. S95-MERGE restores every missing path (N1) and untracks the monolith. PREREG precedes FLOW with no `src/main` change.
3. **Errata:** T7166 is HARD_CODED and T7134 METHOD_INVALID, with lines; N4–N9 recorded.
4. **New algebras:** the three layers registered, MathTool-visible, typed, tested and in coverage; the quiver optional, with derived θ only.
5. **Connection:** certified Wedderburn on 17/17 components; the invariant-plane classification theorem; H-HOL-D per component; gluing decided; Dirichlet zero sets; no continuum promotion.
6. **A3:** Plücker Gröbner/Hilbert; nullcone and Hesselink certificates; INVARIANT_BLIND theorem; trace and Peirce tests; descent ideal decided; terminal with exact status.
7. **Carrier:** 𝒯 frozen with provenance and I_L/J_ch distinguished; End_𝒯(L) computed; H-ISO (a)–(f) proved/refuted; fixed-n orbit separated from native ι and n selection; Q_ISO/Q_hol comparison rejects post-hoc matching as proof; typed separately from supplied-ι.
8. **Spectral:** complex irreducible multiplicities, real physical multiplets after reality/conjugation identifications, CC sanity; joint constraint matrix; survivors; invariance algebras; Higgs count is a comparison only.
9. **Orientation / family:** geometric orientation decided; internal Dirac data complete; kernel as a representation; no index-as-count.
10. **Trigger:**
    - T7166 replaced by source-derived homogeneity exponents (not an assumed exponent);
    - axes separated, both conventions reported;
    - dynamics declared and the linearised mode-selection calculation completed or explicitly blocked;
    - U_ab status;
    - constrained response, conditional genericity, and full f-dependent termination theorem;
    - finite-cutoff transfer comparator with no unsupported continuum/rate promotion;
    - χ\_{k,r} attempt;
    - regional support, quotient, coarea, and confluence with termination caveat.
11. **Integration:** every arrow has a construction, conditions and a falsifier (with result); COMMON_ORIGIN only if all are native.
12. **SST-95:** STRICT governs; SPLIT_ALL separate; AD-85 pending; gate v30; the diagram from verdicts.
13. **Verification:** focused tests and regression; independent checks; verifier ≥ 100 checks (Rule 121 scan) and mutants; committed = fresh.
14. **Release:** no file over 20 MiB; archive = FINAL; delta dry-run = FINAL; Rule 127 profiles; full SHAs; bundle; handoff with the T7381 pointer.

Any breach fails acceptance. A valid no-go (no native P_Q, H-ISO independent, non-SM survivors, runaway obstruction) is acceptable; a fabricated plane, selector, stability parameter, algebra, operator, rank or count is not.

---

# 9. FINAL RESPONSE FORMAT

1. **New algebras:** what each proved.
2. **Holonomy:** Wedderburn, H-HOL-D, gluing, Dirichlet energy, connection terminal.
3. **A3:** nullcone / INVARIANT_BLIND, trace and Peirce, descent, terminal.
4. **Carrier:** End_𝒯(L), H-ISO (a)–(f), fixed-n orbit versus native ι/n selection, post-hoc versus equivariant Q_ISO/Q_hol comparison, terminal.
5. **Spectral:** field counts, CC sanity, joint survivors, invariance algebras, terminal.
6. **Orientation and family.**
7. **Trigger:** source-derived homogeneity, dynamics, U_ab, constrained response, genericity, full residue-dependent termination, finite-cutoff transfer comparator, χ_{k,r}, regional support, quotient, coarea, scoped confluence, terminal.
8. **Integration chain, E₈, SST-95** (STRICT governing, SPLIT_ALL separate).
9. **Errata N1–N9 and AD compliance** (AD-149–152 defaults; AD-153–160; AD-130 and AD-85 pending).
10. **Verification and release:** fixpoint, tests, verifier and mutants, archive, delta, profiles, full SHAs.
11. **Author questions:** AD-161 onward, each with a default.
12. **Next pointer:** T7381.

**END OF SESSION 95 PROMPT — T7211–T7380 (EXACTLY 170 TASKS).**
