# Tasks 749+ — Session 25 mathematical results

Branch `ccdr-derivation-audit`. Input (live) HEAD `744a75986595b2916ede70ba5a977ee45e681108` (= `8920636` + Session 24, committed verbatim; see `TASK749_PLUS_SOURCE_AUDIT.md`). Session 25 is an uncommitted working-tree continuation.

**Provenance update (Session 26, 2026-12-09):** Session 25's input HEAD was `744a759`. Its changes are now committed in `affd74188a42c7ca7c574fd5e528fdf97a10ad54` (parent `744a759`, tree `73acacd`; applying the delivered Session 25 patch to `744a759` reproduces that tree exactly). `affd741` is the HEAD at the start of Session 26. The Session 25 verification reported here was run on its working tree, whose source is identical to the committed tree; it was not rerun on the commit object by Session 25. No GitHub Actions run exists for `affd741` (commit status: pending, 0 statuses), so CI is not verified. Historical text below is unchanged.


Status vocabulary. Mathematics: PROVED, PROVED_UNDER_ASSUMPTIONS, EXACT_FINITE, NUMERICAL, CONJECTURE, OPEN, REFUTED, NO_GO. Implementation: IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED, NOT_IMPLEMENTED. A passing test is implementation evidence, not a proof.

**Gate status: 0/36 N1–N6 PASS (unchanged). No Standard Model derivation is claimed.**

New registered operations (owner `FiniteAlgebraFieldAction`, registry `CCDRFinitePathAlgebra`, flows `DAOModuleFlow` / `TwoTierFlow`; tests `Task749PlusSession25Test`, independent controls `tools/session25_controls.py`, `tools/test_task749_plus_independent.py`):

| operation | signature / dispatch | tasks | flows |
|---|---|---|---|
| `cdt-foliation-compact-real-form-certificate` | Vec→Mat, transfer | T749 (T764, T768) | DA/O |
| `majorana-first-order-subalgebra-certificate` | Mat→Mat, one-operand | T750 | DA/O |
| `connes-order-zero-representation-classification` | Vec→Mat, transfer | T755 | DA/O |
| `native-hypercharge-unimodularity-certificate` | Vec→Mat, transfer | T756, T757 | DA/O |
| `octonion-unit-selector-orbit-certificate` | Vec→Mat, transfer | T751 (T759) | DA/O and Two-Tier |
| `cdt-layered-sphere-circle-euler-index` | Vec→Mat, transfer | T752, T753 | DA/O and Two-Tier (geometry only) |

Notation (as in Session 24). `E_v` is the real span of the four edges at a vertex v of a CDT 4-simplex, with Gram matrix `G` (signature (3,1) for all 20 Lorentzian vertex types). `Λ = Λ*(E_v)` (dimension 16), `c_a = ε_a + ι^G_a`, `r_a = (ε_a − ι^G_a)Γ_deg`. `Cl_R^0` is the even right (taste) Clifford algebra. `T = T_+ ⊕ T_−` is the 4-dimensional taste multiplicity space and `O_u = C·1 ⊕ W` is O with complex structure `L_u` (W ≅ C³). `V = T ⊗ O_u` (complex dimension 16, index `m*4+o`, m ∈ (T+,T+,T−,T−), o ∈ (1,w1,w2,w3)). Sectors (Q,L,u,d,ν,e) = (T+⊗W, T+⊗1, t−⊗W, t−^⊥⊗W, t−⊗1, t−^⊥⊗1).

---

## T749 — The compact real form W

**Question.** T736 uses the compact algebra `u(T+) ⊕ u(T−) ⊕ u(O_u)`. Is the positive Hermitian structure behind it native?

**Definitions.** The CDT simplex lies between two slices of the global CDT foliation (this is part of the CDT data, not an added structure). Let `n ∈ E_v` be the vector G-orthogonal to every difference of two same-slice vertices of the simplex, oriented so that it points from slice t to slice t+1. Put `q = −G(n,n)`. Let `R_n x = x + 2G(n,x)q^{-1} n` (the G-reflection along n), `B_G` the form induced by G on Λ (`B_G(e_I,e_J) = det G[I,J]`) and `P_n = B_G · Λ(R_n)`.

**Theorem T749.1 (foliation Cartan form; PROVED for all 20 Lorentzian vertex types at α=1 and α=7/12, EXACT_FINITE certificates).**
(a) n is unique up to scale and timelike: q > 0.
(b) `B_G` has signature (8,8); every `c_a`, `r_a` is `B_G`-self-adjoint.
(c) `P_n` is symmetric positive definite (inertia (16,0)).
(d) The `P_n`-compact part of `Cl_R^0` (elements X with `XᵀP_n + P_nX = 0`) has dimension 4 (`u(2)_n`: rotations about n and the volume element). With the octonion complex structure (`Cl_R^0 ⊗ span(1, L_u)`) the compact part has dimension 8 and derived algebra of dimension 6: it is `u(2) ⊕ u(2) = u(T_+) ⊕ u(T_−)`, realised by the Weyl unitary trick `k ⊕ L_u·p` (rotations and `L_u`-twisted boosts).
(e) The Cartan form of the foliation, `G_n = G + 2(Gn)(Gn)ᵀ/q`, is positive definite but is **not** the Wick-rotated Gram `G(t2 → −t2)`.

*Proof.* (a) The same-slice differences span a 3-dimensional subspace S of E_v; `n` spans its G-orthogonal complement. Because all edges in one slice are spacelike with squared length 1 and G has signature (3,1), `G|_S` is positive definite (Sylvester inertia computed exactly for every vertex type), so the complement is negative: q > 0. (b) `Λ^k G` has signature `Σ` over k: (1,0),(3,1),(3,3),(1,3),(0,1), total (8,8). Self-adjointness of `ε_a ± ι_a` with respect to `B_G` is the defining duality `B_G(ε_a x, y) = B_G(x, ι^G_a y)`; Γ_deg is a `B_G`-isometry. (c) `R_n` is a G-isometric involution with `G(x, R_n y)` positive definite (it is `G_n` up to the sign flip on n); its exterior power therefore makes `B_G(·, ΛR_n ·) = Λ(G_n)` positive definite. (d) The P_n-adjoint is `X ↦ R_n X^{*B} R_n`: rotations about n are P_n-antisymmetric, boosts `r(n)r(s)` are P_n-symmetric (they square to the positive scalar `q·G(s,s)`), the volume element is antisymmetric. Hence the compact part of `Cl^0 = C ⊗ (rotations + boosts)` is the 4-dimensional `u(2)`. With `L_u` (which is P-antisymmetric on the octonion factor and squares to −1), `L_u·boost` becomes antisymmetric; this is the compact form of `Cl^0 ⊗ C ≅ M2(C) ⊕ M2(C)` and the central idempotents `(1 ∓ ω̂ L_u)/2` (`ω̂ = ω/√(−det G)`) split it as `u(T_+) ⊕ u(T_−)`. All dimensions are checked by exact rational nullspaces. (e) `G_n` differs from G only along n, while the Wick rotation changes the timelike edge lengths; they differ on every vertex type (exact comparison). ∎

**Theorem T749.2 (no foliation-free compact form; NO_GO, PROVED).** There is no positive definite form on Λ invariant (in the sense `XᵀP + PX = 0`) under the even Clifford image of `spin(3,1)`. *Proof.* Boosts `r(n)r(s)` square to positive scalars; a P-antisymmetric operator squares to a negative semidefinite operator, so no boost is P-antisymmetric. ∎
Hence every compact real form of the T736 type requires a choice of timelike direction; the set of such choices is the hyperboloid `H³ = SO(3,1)/SO(3)`. In CDT this choice is supplied natively by the foliation; in a foliation-free foundation (CST, CFS) it is an additional datum.

**Theorem T749.3 (native quaternionic structure; PROVED).** Let σ be octonion conjugation and `j = r(n) ⊗ σ`. Then `j² = −q`, j anticommutes with `L_u` on `span(1,u)` and commutes with `L_u` on W, j commutes with all rotations about n, with all `L_u`-boosts and with `ω_R ⊗ L_u` (hence preserves T±). The j-commuting compact part has dimension 6 with derived dimension 6: `sp(1) ⊕ sp(1)`. On the lepton line, j is a quaternionic structure (`T_± ≅ H`), so the `W_Q` real form `sp(1) ⊕ sp(1)` is natively available.

**Classification and status of W.**
- `W_U` (u(2)⊕u(2) on T, u(3)⊕u(1) on O_u): **PROVED_UNDER_ASSUMPTIONS** — derived from (CDT foliation, H2). The positive Hermitian form is `P_n ⊗ (octonion norm)`, unique given the slice normal (n is unique up to positive scale; the form is unique up to scale on each irreducible block). No external Hermitian form is introduced. It is compatible with Lorentzian KO-6: J of T735 is untouched; P_n is an auxiliary Cartan form, not a replacement of `B_G`.
- `W_Q` (sp(1)⊕sp(1)): requires the additional principle **Q** "the gauge algebra commutes with the native quaternionic structure j". j itself is native (foliation + σ); the principle is not derived. Status of W_Q: PROVED_UNDER_ASSUMPTIONS (foliation, H2, Q).
- Wick rotation: neither a canonical algebraic equivalence nor the Cartan form; it is a change of the simplex data (`t2 → −t2`). Using it would be extra structure. Session 24's suggestion of a Wick-rotated H⊕H form is superseded by the native `j`.

**Further consequence (T764/T768).** `(Λ, B_G)` is a split (8,8) space carrying the commuting B_G-self-adjoint actions `Cl_L ⊗ Cl_R`: it is an algebraic CFS-type spin space of spin dimension n=8, attaining the T747 lower bound (see T764).

Implementation: `cdt-foliation-compact-real-form-certificate` (TESTED for all 20 Lorentzian types and the Euclidean control; INDEPENDENTLY_VERIFIED by `session25_controls.t749` with a different exterior basis order).

Paths: P1 (primary). The foliation argument applies to P4's CDT factor as an identical CDT datum; it is not transferred to CST/CFS.

---

## T750 — H6′: why the Majorana channel lies in the minimal orbit

**Correction to T736 (audit).** T736 restricted attention to *rank-one* forms `β = φφᵀ`. The Lie-stabiliser criterion does not select rank one: the rank-two forms `β = t_1 t_2ᵀ + t_2 t_1ᵀ` on `T_−⊗1` and `t_1t_1ᵀ + t_2t_2ᵀ` have the **same** abstract/effective stabiliser (15/14 in `u(2)+u(2)+u(4)`, 13/13 in `sp(1)+sp(1)+u(4)`) as the Segre channel (exact computation). H6′ therefore also presupposed rank one.

**Theorem T750.1 (rank-one orbit stratification; PROVED).** Under `U(T+)×U(T−)×U(O_u)` (complex-bilinear action `β ↦ gᵀβg`) the rank-one symmetric forms `φφᵀ` (`φ ≠ 0`) fall into: (i) Segre orbits `t ⊗ x` with `t ∈ T_+` or `t ∈ T_−` pure (real orbit dimension of φ equal to 23 − 14 = 9, effective stabiliser dimension 14); (ii) chirality-mixed φ (orbit dimension 12); (iii) entangled φ of taste-Schmidt rank 2 within one chirality (orbit dimension 12). Proof: the rank-one locus is the cone over the image of V; the stabiliser of `φφᵀ` is the stabiliser of φ up to sign (T736); the orbit dimension of φ equals dim G − dim Stab, and Stab is computed from the Schmidt decomposition of φ ∈ T±⊗O_u (pure tensors are the unique closed orbits of minimal dimension in a product of two unitary groups acting on a tensor product). The colour-singlet/non-singlet distinction within (i) is a U(O_u)-orbit equivalence (U(4) is transitive on the unit sphere of O_u), so the stabiliser is the same; the *first-order* data below distinguish them because `O_u = C ⊕ W` is split by B. ∎

**Theorem T750.2 (KO-6 forces chirality purity; PROVED).** In the Lorentzian KO-6 real structure (`Jγ = −γJ`, T735) a Majorana term `D_M = M J`-type with `γ D_M = −D_M γ` must have `M` block-diagonal in chirality; in KO-0 (`Jγ = γJ`) M must pair T+ with T−. Hence in KO-6 the Majorana channel is chirality pure; class (ii) is excluded. (Proof: `γ (M J) = −(M J)γ` and `Jγ = −γJ` ⇒ `γM = Mγ`.) Operation flags `KO-6 compatible`/`KO-0 compatible` implement exactly this block test.

**Definition (associative first-order subalgebra).** For the order-zero representation `π_C` (T755: taste A on V, colour B = C⊕M3 on V̄) and a symmetric M, `K_M = {x ∈ A⊕B : M π_V(x) = π_{V̄}(x) M}` and `K*_M = K_M ∩ K_M^*`. This is the subalgebra for which `D_M` satisfies the first-order condition (the Chamseddine–Connes mechanism); it is defined from the algebra, J and M only — no potential, no coefficients.

**Theorem T750.3 (EXACT_FINITE on all tested families; maximality principle is an input).** Real dimensions (A = M2(C)⊕M2(C) for W_U; A = H⊕H for W_Q):

| channel M | rank | K_U | K*_U | K_Q | K*_Q |
|---|---|---|---|---|---|
| Segre singlet `t−⊗1` (or `t+⊗1`) | 1 | **32** | **30** | **24** | **24** |
| `t−⊗w` (coloured) | 1 | 28 | 22 | 20 | 16 |
| `t−⊗(1+w)` | 1 | 26 | 20 | 18 | 14 |
| entangled `t−⊗1 + t−^⊥⊗w` | 1 | 22 | 18 | 17 | 13 |
| rank 2 on `T−⊗1` | 2 | 28 | 28 | 23 | 23 |
| Segre+ & Segre− | 2 | 28 | 24 | 20 | 20 |
| chirality mixed (KO-0 type) | – | 28 | 24 | 20 | 20 |

In a floating-point exploration over 300 random structured symmetric channels the value 32 occurred only for rank-one Segre channels (NUMERICAL, not a proof). `K*_U = M2(C) ⊕ C ⊕ C ⊕ M3(C)` (the singlet's λ shared between t− and the C summand of B) and `K*_Q = H ⊕ C ⊕ M3(C)` — exactly the Chamseddine–Connes algebra. **Hence the principle "the Majorana channel maximises the associative first-order algebra" selects, among all families checked, exactly the chirality-pure, colour-singlet, rank-one Segre channel.** The principle itself is the remaining input (replacing H6′'s "minimal Segre orbit"); a general proof that every symmetric M ≠ Segre has `dim K_M < 32` is OPEN (proof sketch: complex codimension ≤ 2 in A⊕B forces `p_B(K_M) ⊇ M3` or a parabolic, and the intertwining equation then forces M to factor through the singlet — not completed).

Consequences (answers to the T750 checklist): symmetric complex-bilinear, real-bilinear and Hermitian forms are distinguished (only the complex-bilinear transpose action is used; Hermitian forms are invariant under the full unitary group and select nothing); no invariant polynomial/variational functional with these minima was derived — a natural one would be `−dim K_M` (upper-semicontinuous, integer valued), which is not a polynomial functional; existence of the rank-one channel is distinct from a nonzero term using it (the latter requires `D_M ≠ 0`, which is an input); **neutral-singlet compatibility follows** (the Segre singlet is annihilated by its stabiliser and is a colour singlet by maximality; T756 shows ν has zero charge on every centre element).

Implementation: `majorana-first-order-subalgebra-certificate` (TESTED; INDEPENDENTLY_VERIFIED by `session25_controls.t750`).

Status of H6′: **reduced, not derived** — H6′ ⇐ (KO-6 ⇒ chirality purity, PROVED) + (first-order maximality principle, input) on the families checked.

---

## T751 — H2: selection of the octonion unit

**Theorem T751.1 (NO_GO for an equivariant selector; PROVED).** `Der(O) = g2` has no nonzero fixed vector in Im O (exact: fixed space 0). G2 acts transitively on the unit sphere S⁶ ⊂ Im O (tangent rank of `g2·u` is 6 at every tested unit; G2 compact connected ⇒ the orbit is open and closed). Therefore no G2-equivariant map from the native data (O alone, or O with G2-invariant structures such as the associative 3-form, which is G2-invariant and has no invariant vector) to S⁶ exists.

**Theorem T751.2 (H2 is a gauge choice, not an assumption with content; PROVED).** Every construction of T733–T740 uses u only through octonion multiplication, `Der(O)` and the stabiliser `su(3)_u`; all are G2-equivariant. For `g ∈ G2`, the outputs for `gu` are the images under g (acting on the O factor) of the outputs for u. Hence all derived representations, commutants, stabilisers, charges and dimensions are independent of u up to conjugacy, and the colour envelope `C ⊕ M3(C)` is unique up to G2-conjugacy (one member of an S⁶-family). The operation confirms identical invariants for `e7`, `e1`, `e4` and the non-basis unit `(3/5)e1 + (4/5)e7` (dim su3_u 8, envelope 20, commutant 4).

**Theorem T751.3 (Two-Tier refinement; PROVED).** The Two-Tier involution α (fixing 1,e1,e2,e3) reduces G2 to `so(4)_α` (dim 6, no fixed imaginary vector). Units split into α-even (S², `so(4)` tangent rank 2), α-odd (S³, tangent rank 3) and mixed. In the actual `RationalDixonZ2`, `U u = α(u) U` for every unit (checked on the product), so `U u = −u U` exactly for α-odd u. Consequently the odd block's right action by u equals `R_{α(u)} = −R_u` and the i-eigenspace of `R_u` on the odd block carries the complex-conjugate colour representation: this is the **proof** (not a cubic-trace sample) of the T745 colour/anticolour pairing, and it holds iff u is α-odd. Within the α-odd S³ the choice is again a conjugacy choice (SO(4) transitive). `dim(su3_u ∩ so(4)_α)` = 3 (α-odd), 4 (α-even).

Status: **H2 is removed as a content assumption** (PROVED: outputs independent up to conjugacy); a canonical *selector* does not exist (NO_GO). For P4, colour/anticolour forces the α-odd class.

Implementation: `octonion-unit-selector-orbit-certificate` (both flows; TESTED; INDEPENDENTLY_VERIFIED by `session25_controls.t751`).

---

## T752 — Multi-fibre generation multiplicity

**Theorem T752.1 (zero-mode multiplicities are Betti numbers; PROVED).** On a finite simplicial complex K with any positive inner products on cochains (supplied natively in CDT by T749's P_n / G_n structure), the Kähler–Dirac operator `d + δ` has kernel isomorphic to `⊕_p H^p(K; R)`, so the degree-p zero-mode multiplicity is `b_p(K)`; it is invariant under subdivision and depends only on topology.

**Theorem T752.2 (NO_GO for native N=3 from KD zero modes; PROVED).** For CDT topology `Σ × S¹` (closed spatial 3-manifold Σ), `b_p(Σ×S¹) = b_p(Σ) + b_{p−1}(Σ)`. For the standard `Σ = S³` the multiplicities are (1,1,0,1,1) (computed exactly on the layered triangulation for k = 3,4,5 time slices: f-vector (5k, 25k, 50k, 50k, 20k), types (4,1)+(1,4) = (3,2)+(2,3) = 10k). A multiplicity 3 occurs in degree 1 iff `b_1(Σ) = 2`, i.e. only when the spatial topology is chosen to produce it: an inserted topological datum, not a derivation.

Per-simplex/per-vertex/per-refinement multiplicities grow with the number of simplices (not stable under refinement: they are counts of objects, not representation multiplicities). Automorphism groups of the decorated complex can act faithfully on 3-element sets, but T723 already shows faithful ≠ free; nothing here supplies a free C3 action. Triality (T731/T723) is unchanged. **N=3 remains underived**; status of the generation problem on P1: NO_GO for the single fibre (T741) and for KD zero modes of `Σ×S¹`; other multi-fibre mechanisms OPEN.

Implementation: `cdt-layered-sphere-circle-euler-index` (TESTED; INDEPENDENTLY_VERIFIED by own boundary-rank computation `session25_controls.t752`).

---

## T753 — Doubled Kähler–Dirac / overlap on the CDT complex

**Theorem T753.1 (balanced-grading index; PROVED).** For any odd operator D on a finite-dimensional graded space with grading γ, `Ind D|_{even} = tr γ`. For the form-degree grading on a simplicial complex `tr γ = Σ(−1)^p f_p = χ(K)`. For CDT topologies `Σ×S¹` and `Σ×I` with closed Σ, `χ = 0`. For the vertex-fibre grading (spin chirality ω_L) `tr ω̂_L = 0` (T734). Hence every native KD/Dirac-type operator with these gradings has **zero index**, independently of the operator — a nonzero global chiral index cannot come from these gradings (NO_GO at this scope).

**Existing overlap results reused, not duplicated.** On hypercubic backgrounds the repository's exact overlap machinery already proves `Ind = −Q` with nonzero Q for flux fields (Sessions 18–19). That index is generated by the gauge background (topological charge), not by a native mirror-free grading. Constructing a simplicial Ginsparg–Wilson overlap on CDT with proved locality is OPEN; the T728 identity `H² = I + ΣP` uses hypercubic directional shifts and is not transferred.

Mirror removal: not obtained natively (Σ remains; see T755 where Σ is identified with the J-mirror of π_C).

---

## T754 — The c=1 overlap inequality

Lemma (PROVED, elementary): since `H² = I + ΣP ≥ 0`, `ΣP ≥ −I` always; therefore the conjectured bound `P ≥ −ε` is automatic whenever ε ≥ 1, and the conjecture has content only for ε < 1. No proof or exact counterexample was obtained this session. Status: **CONJECTURE** (NUMERICAL evidence from T728 unchanged). Not advanced beyond this lemma.

---

## T755 — π_C from the native representation theory

**Theorem T755.1 (uniqueness up to the J-mirror; PROVED within native-operator representations).** Consider `H = V ⊕ V̄`, `J(v,w) = (w̄, v̄)`, and the algebra `A ⊕ B` (A = M2⊕M2 or H⊕H, B = C⊕M3), where each simple summand acts by its native operator (taste blocks on T±, colour on O_u) on V, on V̄, on both, or not at all (256 placements). Exactly two placements are unital, faithful and homomorphic (direct-sum algebra homomorphisms need orthogonal supports; taste and colour supports overlap, so they must sit on different blocks; unitality on each block then forces "all taste on one block, all colour on the other"). Both satisfy order zero; they are exchanged by J: `π_C` (taste on V, colour on V̄) and its mirror. The tensor (diagonal) native action violates order zero (taste algebra non-commutative).

Proof is the support argument above; the exact enumeration (operation and independent control) confirms 2 admissible / 2 order-zero for both A-types.

Consequence: **π_C is derived up to one binary choice, which is exactly the mirror choice Σ** (the mirror representation is `J π_C J⁻¹`, i.e. the same triple with γ → JγJ⁻¹ = −γ in KO-6). The two former inputs π_C and Σ collapse to one (Σ). The first-order constraints are those of T750 (`K_M`) and T757. The full spectral triple exists on the same native module `V ⊕ V̄` used by T733–T740 (same operators, J of T735). The 32-dimensional completion of T729 is not revisited: `V ⊕ V̄` *is* that completion for the natural split.

Implementation: `connes-order-zero-representation-classification` (TESTED; INDEPENDENTLY_VERIFIED).

---

## T756 — Anomaly, unimodularity and hypercharge

Setting: the unitary Lie algebra of `K*_M` for the Segre channel; gauge action on V: `X ↦ π_V(X) + conj(π_{V̄}(X))`. Charges are read from the centre.

**Theorem T756.1 (W_U; PROVED_UNDER_ASSUMPTIONS).** `dim_R K*_U = 30`, `dim u(K*_U) = 15`, centre dimension 4, effective charge rank on V 3 (one central direction acts trivially). Linear anomalies (su3², su2², grav) cut the charge space to the single ray `(Q,L,u,d,ν,e) = (1,−3,4,−2,0,−6)`; the cubic anomaly then vanishes identically. Unimodularity (`Im tr_H π(X) = 0`) is **vacuous** on charges (the trivially acting central element has nonzero trace), so A is needed.

**Theorem T756.2 (W_Q; PROVED_UNDER_ASSUMPTIONS).** `dim_R K*_Q = 24`, `dim u(K*_Q) = 13`, centre 2, effective rank 2, charges `(−ψ, −θ, θ−ψ, −θ−ψ, 0, −2θ)`. su3² vanishes identically; su2² alone gives the ray; **unimodularity alone gives the same ray**; A ⇔ U. Cubic vanishes.

So in W_Q the anomaly-cancellation input A can be replaced by the algebraic unimodularity condition (a determinant-line condition on the represented unitary group), which is a standard spectral-triple axiom candidate but is itself not derived from CCDR. ν is neutral on **every** centre element (consequence, not imposed). The lattice/kernel results (Z6, T722/T739) are unchanged (same ray, same sectors); they were not recomputed beyond the existing operations.

Implementation: `native-hypercharge-unimodularity-certificate` (TESTED; INDEPENDENTLY_VERIFIED by an explicit parametrisation of the centre — a different route).

---

## T757 — Higgs doublets

**Theorem T757.1 (PROVED_UNDER_ASSUMPTIONS; dimensions exact for fixed rational Yukawa blocks, generic in the sense of not commuting with the Cartan).** Real dimension of the inner-fluctuation space `span{P_− a[D_Y,b]P_+}` with `a,b ∈ K*`:

| | generic Υ | Υ commuting with the T− Cartan (CC condition Y_C) |
|---|---|---|
| W_U | 16 | 8 (two doublets) |
| W_Q | 8 | **4 (one doublet)** |

So: the T740 two-doublet result is robust in W_U; a single Higgs doublet arises iff W_Q **and** Y_C ("D_Y commutes with the vectorial subalgebra C_F", equivalently D_Y lies in the gauge orbit of a Cartan-aligned operator). Y_C is a vacuum-alignment condition, not a field-content input, but it is not derived. T740's NO-GO is **refined**: it was scoped to quaternionic structures commuting with all of `Cl_R^0`; the native j of T749.3 commutes with rotations and `L_u`-boosts and supplies W_Q in Lorentzian signature without Wick rotation. Yukawa coefficients remain free.

---

## T758 — P1 integration (status after Session 25)

Chain: CDT data (incl. foliation) → native fibre `Λ⊗O` → left/right algebras (T733) → bimodule V ⊕ V̄ with J (T735) and π_C (T755, up to Σ) → compact form (T749: W_U native; W_Q needs Q) → Majorana channel (T750: KO-6 + first-order maximality) → gauge algebra K*_M (T750/T756) → charges (A; or U in W_Q) → Higgs (T757: W_Q + Y_C for one doublet).

| former input | Session 25 status |
|---|---|
| H2 | removed as content assumption (conjugacy, T751.2); no selector exists (NO_GO) |
| W | W_U derived from CDT foliation (PROVED_UNDER_ASSUMPTIONS); W_Q needs principle Q |
| H6′ | replaced by first-order maximality principle (+ PROVED KO-6 purity); general bound OPEN |
| π_C, Σ | π_C derived up to J-mirror; the mirror choice Σ remains |
| A | in W_Q equivalent to unimodularity U; in W_U still needed |
| N=3 | NO_GO (single fibre; KD zero modes of Σ×S¹ unless b1(Σ)=2 is inserted) |
| nonzero index | NO_GO for native gradings (χ=0); gauge-background index exists but is not mirror-freeness |
| single Higgs | W_Q + Y_C |

Remaining minimal assumption set for the conditional SM-like algebra on P1: {CDT foliation (native), Q, first-order maximality, Σ, U-or-A, Y_C (Higgs only)}, plus the open generation and index problems. Circularity check: no SM representation, hypercharge, or generation number enters any operation input; the Segre channel is an *input* of `native-hypercharge-unimodularity-certificate` (it is the output of T750 under the maximality principle). **P1 status: conditional partial derivation (gauge algebra, one-generation representation and hypercharge ray under the listed principles); no complete derivation.** Gate statuses unchanged.

---

## P4 — CDT–Two-Tier (T759–T761)

**T759/T761 Theorem (coefficientwise lifts; PROVED).** Let `K((G;σ,τ))` be a twisted group/Hahn algebra with (possibly nonassociative) coefficient algebra K, `(a g)(b h) = a σ_g(b) τ(g,h) gh`, τ central-valued and annihilated by D. For `D ∈ Der(K)`, the coefficientwise lift `D̂(Σ a_g g) = Σ D(a_g) g` is support preserving (hence defined on Hahn series with well-ordered support and continuous in the valuation topology) and has Leibniz defect
`D̂((a g)(b h)) − D̂(a g)(b h) − (a g)D̂(b h) = a·[D, σ_g](b)·τ(g,h) gh`.
So D̂ is a derivation iff `[D, σ_g] = 0` for all g in the support group. For the Dixon algebra (`G = Z2`, `σ_U = α`) and `D ∈ su(3)_u`: derivation iff `D ∈ su(3)_u ∩ so(4)_α` (dim 3 for α-odd u, 4 for α-even u; T751.3); the other 5 (resp. 4) generators act as **non-derivation module actions** with the displayed defect. The statement is identical on the finite algebra and on any completion with the same σ-image, so the finite T745 module action extends uniquely (coefficientwise) to the completion. For the repository's implemented completion `H(Q)((Z; Ad(i), 1))`, `Der(H) = so(3)` and the derivation lifts are `span(ad i)` (dim 1).

Module axiom adopted (stated explicitly): an su(3) action on the carrier X = algebra is a *module action* if it commutes with the right complex structure `R_u`, with `R_U`, with κ and with left/right quaternion multiplications (the operators used to build J, the eigenspace and chirality in T745). Under this axiom the coefficientwise action is admissible (T745 flags) and is not a derivation. Classification of *all* such actions (non-coefficientwise) is OPEN.

**T760 (PROVED_UNDER_ASSUMPTIONS, structural).** On `X = Λ ⊗ D` with product `(c⊗a)(c'⊗a') = cc' ⊗ aa'` (Clifford factor associative), the associator is `cc'c'' ⊗ [a,a',a'']`: nonassociativity is confined to and preserved by the Dixon factor; α extends as `1⊗α` and commutes with Γ_deg, `Cl_L`, `Cl_R`. The CDT taste factor `M2⊕M2` acting as `T⊗1` is chiral (spin/taste locking, T734) and commutes with every `1⊗L_a, 1⊗R_a`, and with the coefficientwise colour; so a chiral weak action and the T745 non-derivation colour coexist on X, circumventing the multiplication-only vector-like NO-GO of T745. A real structure on X compatible with both J's, order zero and first order were not established (OPEN); no SM content is claimed.

---

## P2/P5 — CST (T762–T763)

**T762 (EXACT_FINITE + scoped NO_GO).** Order-native symmetric forms (`ζ+ζᵀ`, `L+Lᵀ`) are global (dimension |C|) and their signatures vary with the causal set: diamond (4,0)/(1,1); 2D sprinklings n = 6,8,10,12 give (6,0),(7,1),(8,1),(10,2) and (2,2),(3,3),(5,4),(4,4). No uniform local (3,1) Gram — hence no uniform native Clifford type — arises from these order forms (scoped to these forms; T746 covers local link forms). The Pauli–Jordan operator gives a native complex structure on its range (SJ), which is a CST-native analogue of `L_u` on the spinor side but not a Clifford action. A CST-native taste Clifford action remains OPEN.

**T763 (not advanced beyond inheritance).** Internal facts inherited from the Two-Tier algebra (T745, T751.3, T759 lift theorem) are algebra-only and apply verbatim; a CST-native carrier/gluing (e.g. via causal height as the twisted Hahn grading) is only a candidate (CONJECTURE, not developed).

## P3/P6 — CFS (T764–T765)

**T764 (PROVED, algebraic).** `(Λ*(R^{3,1}), B_G)` is a spin space of signature (8,8) with commuting B_G-self-adjoint `Cl(3,1)` actions `Cl_L ⊗ Cl_R` and 4-dimensional taste multiplicity: the T747 conditional lower bound n ≥ 8 is **attained** by an explicit algebraic spin space with the required splitting. Existence of a CFS *minimiser* whose local correlation operators have this spin space and splitting is OPEN (not claimed). CFS ≠ CFT throughout.

**T765.** Not advanced (a CFS spin space carrying the Dixon module would have spin dimension multiplied by the Dixon carrier; no construction).

## Foundation and construction swaps (T766–T776)

- T768 CDT→CFS: fibre-level map `F_v ↦ (Λ, B_G)` into a CFS-type (8,8) spin space with Clifford/taste data preserved (PROVED at fibre level; the global measure/minimiser is not constructed; foliation needed for the positive form P_n, which CFS does not use).
- T774 SSM→LGT: π_C classification fixes the order-zero representation of the native module up to the mirror; LGT→SSM no-go unchanged.
- All other directed foundation (CDT↔CST both directions, CST↔CFS both directions, CFS→CDT) and construction edges (T769–T773, T775, T776, both directions each): **not advanced in Session 25**; Session 24 statuses stand (see `TASK749_PLUS_SUBSTITUTION_GRAPH.json`).

## T777 — Cross-path

Common algebraic lemmas proved this session: T751 (shared by P1/P4; Two-Tier refinement α-specific), T752/T753 (CDT geometry, P1/P4), T759 lift theorem (Two-Tier internal, P4/P5/P6 verbatim as internal algebra facts only). DA/O-specific: T749–T750, T755–T757. No CDT result is transferred to CST/CFS without the map (T768 fibre-level map is the only one). No restricted equivalence of paths established.
