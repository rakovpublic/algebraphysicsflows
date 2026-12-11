# Session 21: mathematical results for Tasks 440–713

The input is HEAD `f89f61732ed0c3cccf18b5ea957eb08ea9f6c437` (tree `a25c1b54`). It equals a0f6a28 + session20.patch byte-for-byte; see T440. Every item below is one of: an exact finite statement, a proof with its hypotheses written out, a no-go, a numerical observation, a conjecture, or an open item. **No path yields a derived Standard Model, and no N1–N6 gate passes.**

**Status labels:** PROVED · PROVED UNDER ASSUMPTIONS · EXACT FINITE · NUMERICAL · COUNTEREXAMPLE · NO-GO · CONJECTURE · OPEN.

**Grades:**
- P0: open.
- P1: numerical or heuristic.
- P2: exact finite computation.
- P3: restricted analytic theorem.
- P4: complete proof under the stated hypotheses.
- P5: native implementation, plus JUnit through the typed flows, plus an independent control.

P5 is not a physical derivation. "Shared" means an algebra-blind identity that can be reached from both facades. A shared result is never evidence for a claim specific to DA/O or to Two-Tier. A forgetful map is never called an equivalence.

**New native operations.** All six are in `CCDRFinitePathAlgebra`, with owner methods in `mathematics.topology.FiniteAlgebraFieldAction`. Tests are in `Task440To713CampaignExactTest` (6 tests). The independent controls are in `tools/test_task440_plus_independent.py` (11 tests); they use Cayley–Dickson octonions, a representation-theoretic sector model, floating-point linear algebra and brute force.

| operation | facades | tasks | output (exact) |
|---|---|---|---|
| `octonion-complex-structure-selection-certificate` | **DA/O only** | 440–459 | so(8) decomposition, Casimir spectrum, argmin census, conjugation |
| `octonion-chiral-protection-hypercharge-certificate` | **DA/O only** | 460–534, 654–669 | protection census, anomaly variety, Majorana rays, KO census, order zero and first order, N_g |
| `cdt-overlap-pairwise-admissibility-certificate` | both (shared) | 490–506, 670–679 | d = 2 and 4 pairwise identity, ε, bounds, exact 2D inertia |
| `two-tier-full-derivation-certificate` | **Two-Tier only** | 590–609 | full Der of the actual crossed product |
| `cst-chirality-grading-certificate` | both (shared; used by P2 and P5) | 550–569 | grading ⇔ height ≤ 2; U(2) fibre lift; SJ realness |
| `cfs-conjugation-orientation-certificate` | both (shared; used by P3 and P6) | 570–589 | conjugation invariance of the CFS action; not inner |

**Effort.** Tasks 440–549 and 654–693 are P1 work: 150 of 274 tasks, about 55%. The task count is an allocation, not a time measurement.

---

## A. Task table

| Tasks | Subject | Status | Grade | Result |
|---|---|---|---|---|
| 440 | provenance | done | P2 | f89f617 = a0f6a28 + session20.patch (tree a25c1b54 reproduced exactly). The S20 "uncommitted" wording is stale; a correction block has been appended |
| 441–443 | complex-structure selection on 𝕆 | **PROVED** | P4/P5 | T441–T443 (§B.1) |
| 444–459 | selection-functional candidates | done | P3 | Casimir functional = least G₂-breaking. Every other g₂-built functional also cannot see orientation (T443) |
| 460–475 | chiral protection | **PROVED** | P4/P5 | T460: protection replaces the S20 "one chirality" input (§B.2) |
| 476–477 | order zero on the diagonal module | **PROVED** | P4/P5 | T476 explains T365 (§B.4) |
| 478–489 | first order on the split bimodule | **EXACT FINITE** | P5 | T478: dims 8 / 8 / 64; the gauge u(1)s equal Π_SM (§B.4) |
| 490–506 | pairwise admissibility identity | **PROVED** + EXACT FINITE | P4/P5 | T491: H² = 1 + Σ P_{μν} in d = 2, 4. The bound is 1 − 5ε in 2D (improves T335) and 1 − 30ε in 4D (HJL) (§B.5) |
| 507–508 | anomaly variety of the commutant | **PROVED** | P4/P5 | T507: cubic = 18Q(b² − a²); three planes (§B.3) |
| 509–524 | Majorana-channel hypercharge selection | **PROVED UNDER ASSUMPTIONS** | P4/P5 | T509: Y = Y_SM up to sign and R-label swap; KO 6 forced (§B.3) |
| 525–534 | generations | **NO-GO** (for these data) + CONJECTURE | P4/P5 | T525: N_g-homogeneous; with generation-dependent charges the linear-anomaly-free space at N_g = 2 has dim 9 |
| 535–549 | P1 Yukawa/Higgs audit and literature | done | P3 | Yukawa block M₂(ℂ)⊗1₃ ⊕ M₂(ℂ), coefficients free; comparison with Chamseddine–Connes and Boyle–Farnsworth (§B.6) |
| 550–569 | CST chirality grading | **PROVED** + **NO-GO** | P4/P5 | T551–T553 (§C) |
| 570–589 | CFS orientation | **NO-GO** | P4/P5 | T571 (§D) |
| 590–609 | Two-Tier full derivations | **EXACT FINITE** + **NO-GO** | P5 | T590–T592 (§E) |
| 610–629 | foundation swaps | partial | P3/P4 | CST→CFS correction (T612); CDT→CFS D_ov reconstruction (T615); CFS→CST weaker form OPEN (§F) |
| 630–645 | layer swaps | audited | P3 | no new layer map. SSM→LGT admissibility is now controlled in 4D on hypercubic carriers (§G) |
| 646–653 | optional branches | audited | — | no interface derived; T571 recorded as an interface constraint (§H) |
| 654–669 | P1 consolidation: KO parity, split gauge plane | **PROVED** | P4/P5 | T660, T665 (§B.3/B.4) |
| 670–679 | P1 admissibility optimality | **NUMERICAL** + OPEN | P1 | worst found ratio about 0.86 (§B.5) |
| 680–693 | P1 conditional synthesis theorem and gate audit | **PROVED UNDER ASSUMPTIONS** | P4 | T680 (§B.7) |
| 694–713 | verification, documents, checkpoint | done | — | `TASK440_PLUS_VERIFICATION_SUMMARY.json` |

---

## B. P1 CDT–DA/O (≈55% of the session)

### B.1 Complex structure and orientation (T441–T443): DA/O only

The setting is the octonions 𝕆 with the Euclidean norm, L_u and R_u for imaginary u, and g₂ = Der 𝕆. Op A computes everything below exactly in the native table. The control uses a Cayley–Dickson table instead.

**T441 (PROVED, P5).** so(8) = L(Im 𝕆) ⊕ R(Im 𝕆) ⊕ g₂, with dimensions 7 + 7 + 14 = 28. The g₂ Casimir, normalised by the inverse trace-form Gram matrix, acts by 2 on L and R and by 4 on g₂.

**T442 Lemma (PROVED).** Let u, v ∈ Im 𝕆. If J = L_u + R_v satisfies J² = −1, then u = 0 or v = 0.

*Proof.*
1. Apply J twice to the unit: J²(1) = u² + 2uv + v². This must equal −1, so u × v = 0. Hence v = t·u for some real t (assume u ≠ 0).
2. Let s = |u|, and take x orthogonal to 1 and u. Then
   - u(ux) = (xu)u = −s²x,
   - (ux)u = u(xu) = s²x,
   - so J²x = −s²(1 − t)²x.
3. Similarly J²(1) = −s²(1 + t)².
4. Both values must be −1. Then |1 − t| = |1 + t|, which forces t = 0. ∎

**Theorem T441′ (PROVED, P4/P5).** Let F(J) = ⟨J, Cas_{g₂} J⟩ on orthogonal complex structures (J ∈ so(8), J² = −1). Then:
- F ≥ 16;
- F = 16 exactly on {±L_u, ±R_u : |u| = 1}.

*Proof.*
1. |J|² = 8, so F = 2|J_{L⊕R}|² + 4|J_{g₂}|² ≥ 16.
2. Equality holds iff J_{g₂} = 0, that is, J = L_u + R_v.
3. Apply T442. ∎

Further facts:
- The native census finds 28 minimising lattice structures. A non-minimal comparison structure (the e₁↔e₂ conjugate of L₇) has F = 80/3 and g₂-stabiliser dimension 4.
- The stabilisers of L_u and R_u have dimension 8 (su(3)).

**T442′ (PROVED).** The point u inside the minimising orbit is a gauge choice. F is G₂-invariant, and G₂ acts transitively on the unit sphere S⁶.

**T443 NO-GO (PROVED, P5).** Let C be octonion conjugation. Then:
- C commutes with every element of g₂;
- C L_u C = −R_u.

So every functional built G₂-equivariantly from g₂ data and the norm takes equal values on the L-type and R-type orbits.

The L/R orientation is therefore exactly the 𝕆 versus 𝕆^op convention, and no such functional selects it. The su(3)_{e₇} commutant inside the module algebra has dimension 6.

*Reframing of S20.* T346 and T348 stand, but they are now sharpened:
- the **orbit type** is selected by least G₂-breaking (T441′);
- the point is gauge (T442′);
- only the orientation is a convention (T443).

### B.2 Chiral protection (T460, PROVED, P5): DA/O only

The weak su(2) may act on any of four blocks: (colour, singlet) × (L, R). Write the choice as bits (c_L, s_L, c_R, s_R); there are 15 non-empty embeddings.

**Chiral protection** means Hom_{su(3)⊕su(2)}(V_L, V_R) = 0, so that there is no gauge-invariant bare mass. It holds iff c_L ≠ c_R and s_L ≠ s_R. The exact census:
- 4 embeddings are protected, with mask {3, 6, 9, 12};
- all 4 are Witten-safe (4 doublets);
- 7 of the 15 embeddings are Witten-safe in total;
- all 4 protected embeddings are related to the SM pattern (1, 1, 0, 0) by per-block chirality flips. A flip conjugates one colour block or the singlet block, and is a convention for su(3) ⊕ su(2) representations because **2** is pseudoreal.

**Consequence.** The S20 input "one chirality" (T353) is replaced by a physical requirement, chiral protection, and that requirement forces the SM doublet pattern up to convention.

### B.3 Hypercharge (T507, T509, T660)

**T507 (PROVED, P5).** The diagonal u(1)s commuting with su(3) ⊕ su(2) on the six sectors (Q, L, u, d, ν, e) form a space of dimension 6. The linear conditions (gravitational, su(3)²u(1), su(2)²u(1)) cut this to dimension 3, parametrised by (Q, a, b):

u = Q + a, d = Q − a, L = −3Q, ν = −3Q − b, e = −3Q + b.

The cubic anomaly equals 18Q(b² − a²) (verified exactly, and symbolically in the control). So the anomaly-free variety is three planes:
- Π_SM = span(Y_SM, B−L), where b = −a;
- its R-label-swap image Π′, where b = a;
- the left-blind plane Π₀, where Q = 0.

This refines S20 T358/T359, which found only Π_SM.

**T509 (PROVED UNDER ASSUMPTIONS, P5).** Hypothesis M (Majorana channel): some same-chirality, colour-singlet, su(2)-invariant pair is u(1)-neutral and allowed by a real structure J.

*Candidates.* Four pairs qualify: νν and ee (ε = +1), eν (either ε), and LL (ε = −1). Each needs ε″ = −1.

*Rays on Π_SM.* The neutral rays are:
- Y_SM (from νν);
- Y_SM − (B−L) (from ee), which is the R-label-swap image of −Y_SM;
- T3R = Y_SM − (B−L)/2 (from eν and LL), which is left-blind.

*Theorem.* Assume: anomaly-free (T507), M, and not left-blind. Then the hypercharge is Y_SM, up to normalisation, overall sign and the R-label swap.

*KO census.*

| ray | KO dimensions admitting a Majorana pair |
|---|---|
| Y_SM | 6 only (dim 1) |
| Y′ | 6 (dim 1) |
| T3R | 2 (dim 2), 6 (dim 1) |
| B−L | none |

**T660 (PROVED).** A nondegenerate KO-2 Majorana form (ε = −1) on N_g copies of a single neutral sector is antisymmetric, so N_g must be even. Hence KO 6 is forced for odd N_g. This is consistent with the Connes/Barrett KO dimension 6. Here it is derived from the Majorana hypothesis, not assumed.

### B.4 Order zero and first order (T476, T478, T665)

**T476 (PROVED, P5).** On the diagonal module H = V ⊕ V̄ with π = ρ ⊕ ρ̄ and the standard J, one has Jπ(b)J⁻¹ = π(b). The order-zero condition then forces π(A) to be commutative. This explains the S20 T365 failure with the associative envelope. A split bimodule ρ ⊕ σ̄ with ρ ≠ σ is necessary.

**T478 (EXACT FINITE, P5).** Take ρ = ⟨su(2)_L, T3R, 1⟩ and σ = ⟨su(3), B−L, 1⟩. The first-order D_LR solution spaces have complex dimension:
- 8 for the split bimodule;
- 8 for the reversed bimodule;
- 64 for the all-left bimodule (vacuous).

Split solutions commute with su(3) and B−L. The Yukawa entries are M₂(ℂ)⊗1₃ ⊕ M₂(ℂ) (quark and lepton blocks), with free coefficients.

**T665 (PROVED, P5).** The Ad-gauge u(1)s of the split bimodule are span(T3R, B−L) = Π_SM. The plane found by anomalies (T507) and the plane found by first order agree.

### B.5 CDT layer: pairwise admissibility (T491; numerics T670–T679)

**T491 (PROVED; EXACT FINITE, P5).** Work with Wilson r = 1, mass m = 1 (−1 shift), and X = −1 + Σ_μ (a_μ + i s_μ γ_μ). Here
- a_μ = 1 − (T_μ + T_μ†)/2,
- s_μ = (T_μ − T_μ†)/2i,
- T_μ the unitary shift.

Then in any dimension d:

H² = X†X = 1 + Σ_{μ<ν} P_{μν},

where P_{μν} = {a_μ, a_ν} + [s_μ, s_ν]γ_μγ_ν + i[a_ν, s_μ]γ_μ + i[a_μ, s_ν]γ_ν. The diagonal terms cancel because a² + s² = 2a.

With ε = max‖1 − U(p)‖, the pairwise lemma P_{μν} ≥ −5ε gives

H² ≥ 1 − (5/2)d(d−1)ε.

- **2D:** 1 − 5ε, which improves T335's 1 − 7ε.
- **4D:** 1 − 30ε, which reproduces Hernández–Jansen–Lüscher.

*Native certificates:*
- 2D U(1) L = 3 and 2D SU(2) L = 2: exact identity; exact inertia for P₀₁ + 5ε̂ ≥ 0, for the bound, and for the Neuberger-constant bound; certified gap 1/2; index 0.
- 4D U(1) L = 2 (dimension 64): exact identity, and ε̂ with 1 − 30ε̂ > 0. No inertia certificates are run in 4D, for performance.

Neuberger (hep-lat/9911004) has the sharper per-pair constant 2 + √2, so neither T335 nor T491 is optimal.

**T670–T679 (NUMERICAL, P1).**
- A random U(1) hill-climb on 4×4 lattices gave a worst ratio (1 − min H²)/ε ≈ 0.86, far from the proved 5.
- In the tested flux-concentration families, index changes occurred only at ε ≈ 1.99.
- The optimal constant is OPEN.
- Extension to the native simplicial carrier is OPEN, because of curvature (deficit) terms.

### B.6 Yukawa, Higgs and literature (T535–T549)

The P1 first-order Yukawa structure (T478) has the Chamseddine–Connes shape:
- the Higgs is the M₂(ℂ) doublet block;
- Majorana appears only in the νν channel at KO 6 (T509).

The coefficients (masses, mixings) are free inputs. No Higgs potential or vacuum is derived.

The comparison with Boyle–Farnsworth (the non-associative / 𝕆 bimodule route) and with Dubois-Violette–Todorov (exceptional J₃(𝕆), three generations) is recorded in the source audit. These are comparisons only; nothing is imported.

### B.7 Conditional P1 synthesis (T680, PROVED UNDER ASSUMPTIONS, P4)

**Hypotheses** (each labelled as an input):
- H1: the module 𝕆²_L ⊕ 𝕆²_R;
- H2: the least-G₂-breaking complex structure (T441′), with gauge point u = e₇ and orientation convention 𝕆 (not 𝕆^op);
- H3: chiral protection;
- H4: the Witten condition;
- H5: diagonal commuting u(1), all anomalies cancel;
- H6: the Majorana channel;
- H7: not left-blind;
- H8: a split bimodule for first order.

**Conclusion.** Under H1–H8 the following hold:
- the gauge algebra su(3) ⊕ su(2) ⊕ u(1) acts with the one-generation SM charges, up to sign, normalisation and per-block or R-label conventions;
- KO dimension 6 is forced for odd N_g;
- the Yukawa block shape is the SM one.

**Not derived:**
- N_g (T525 no-go for these data);
- Yukawa coefficients;
- the Higgs potential;
- the global form (Z₆) and its normalisation;
- the continuum limit;
- why H1–H8 hold;
- uniqueness of the orientation (a convention, T443).

---

## C. P2/P5: CST chirality (T551–T553)

**T551 (PROVED, P5).** A site-local grading Γ that anticommutes with the Pauli–Jordan operator iΔ exists iff the comparability graph is bipartite, which holds iff the height is ≤ 2. This is for U(1) links, and the operator is supported on all related pairs. The control is a brute-force check of all permutation orders with n ≤ 6.

**T552 (PROVED, P5).**
- With U(2) fibres whose links are σ₁, the grading Γ = σ₃ ⊗ 1 survives odd cycles.
- Flat fibres give a NO-GO: the holonomy must anticommute with the fibre grading.

**T553 (PROVED).** A Γ-odd finite operator has index n_A − n_B, the colour-class difference. This is a count, not a topological invariant. An overlap-type construction is needed for a CST index. OPEN.

**T612 / SJ correction (PROVED, P5 flag).** iΔ is purely imaginary Hermitian. Therefore W̄ = Pos(−iΔ) = W − iΔ, which gives Im W = Δ/2.

The causal order is recoverable from the SJ two-point function W when point labels are kept. This **corrects S20 T402** ("not from its positive part"). Information is lost only at the unlabelled or unitary level, where time reversal sends W ↦ W̄.

## D. P3/P6: CFS orientation (T571, NO-GO, PROVED, P5)

1. Every CFS Lagrangian that depends only on the spectrum of xy is invariant under complex conjugation x ↦ x̄. This is because spec(x̄ȳ) is the complex conjugate of spec(xy).
2. Conjugation maps J to −J and **3** to **3̄**.
3. Conjugation is not inner: the unitary invariant Im tr(xyz) changes sign and is nonzero on the native samples.

Hence the CFS action cannot select an orientation or chirality convention. This mirrors T443 on the DA/O side. (CFS ≠ CFT.)

## E. P4: Two-Tier full derivations (T590–T592, EXACT FINITE, P5): Two-Tier only

**Structure.**
- In the Dixon basis the product is e_i e_j = ±e_{i⊕j} (XOR), so the algebra is a twisted group algebra of Z₂⁷.
- Real index bits: bit 0 = ℂ, bits 1–3 = 𝕆, bits 4–5 = ℍ, bit 6 = u.

**Result.** Der((ℂ⊗ℍ⊗𝕆) ⋊ Z₂) has dimension **26**, on 20 weights:
- A_O, of dimension 12 (weights 2–7, 12–13);
- B_H, of dimension 12;
- the centre Z, of dimension 2 (weights 64 and 65).

**Checks.**
- The bracket closes; [A, B] = 0; Z is central.
- Killing inertia is (6, 6, 0) on each ideal; the derived algebra has dimension 24.
- All 26 derivations commute with α: there are no odd derivations.
- Numerically Der ≅ sl₂(ℂ)⁴ ⊕ ℝ², consistent with the 2026-12-05 base decomposition into four 6-dimensional ideals.

**NO-GO.** No su(3) arises. su(3) is simple of dimension 8, and every simple ideal has dimension 6. Equivalently, the compact part of each ideal has dimension 6 < 8.

This completes S20 T382 (𝕆 factor only) for the whole crossed product. The control is an independent Cayley–Dickson crossed product: dimension 26, Killing (12, 12, 2), derived dimension 24.

## F. Foundation swaps (T610–T629)

| edge | status | grade | content |
|---|---|---|---|
| CDT→CST | map exists | P4 | unchanged (loses spin classes) |
| CST→CDT | non-canonical | P4 | unchanged |
| **CST→CFS (SJ)** | **corrected** | **P4/P5** | T612: order recoverable from W with labels kept (Im W = Δ/2). Corrects T402 |
| CFS→CST | no relation-preserving map (T403) | P4/P5 | weaker reconstruction (order up to time reversal from the unlabelled spectrum data): OPEN |
| **CDT→CFS** | **reconstruction** | **P4** | T615: the sea projector P₋ together with γ₅ (a labelled input) gives D_ov = 1 + γ₅(1 − 2P₋) exactly, so the overlap and the index are retained. Only the H spectrum is lost |
| CFS→CDT | no-go | P4 | unchanged |
| CDT→CFS (orientation) | NO-GO | P4 | T571: the CFS action does not see the J sign that CDT/DA/O fixed by convention |

## G. Layer swaps (T630–T645)

No new layer-level map was derived; the statuses are in `TASK440_PLUS_SUBSTITUTION_GRAPH.json`.

- **SSM→LGT/overlap is strengthened.** T491 controls 4D hypercubic admissibility for ε < 1/30 (and 2D for ε < 1/5). It is still not simplicial in 4D.
- **LGT→SSM stays blocked.** It is reinforced by T443 and T571: links and actions see neither the orientation nor J's sign.
- **Commuting diagrams.**
  - CDT→CST→CFS now retains order (by T612) but still loses spin (T400).
  - CDT→CFS retains the index (T615).
  - Neither diagram commutes with the other. No commuting pair of layer swaps was found.

## H. Optional branches (T646–T653)

- No algebraic interface to RVM, AQN, PQ/QCD, DCN or Dark-Cone was derived.
- Interface constraint (PROVED, from T571): any CP-orientation or θ-type input for the PQ branch must be external to the CFS action.
- ν = 0.00508 ± 0.0012 is unchanged.
- The oscillating-crystallisation swap stays excluded.

## I. Gates (T680–T693)

N1–N6 are as defined in S20. **No gate passes on any path (36/36 not PASS).**

P1 improved on N2, N3 and N4 (T441′, T460, T509, T665), but every improvement remains conditional on H1–H8.

**Blockers:**
1. the continuum or uniform limit (N1);
2. orientation, which is a convention by T443 and T571, so no native selector can exist with the present symmetry content;
3. N_g (T525);
4. su(3) on Two-Tier (T592).

## Literature

- Hernández, Jansen, Lüscher, Nucl. Phys. B 552 (1999) 363 (hep-lat/9808010).
- Neuberger, Phys. Rev. D 61 (2000) 085015 (hep-lat/9911004).
- Chiu, hep-lat/9911010.
- Chamseddine and Connes, "Why the Standard Model", J. Geom. Phys. 58 (2008) 38.
- Barrett, J. Math. Phys. 48 (2007) 012303.
- Boyle and Farnsworth, New J. Phys. 16 (2014) 123027.
- Dubois-Violette and Todorov, Nucl. Phys. B 938 (2019) 751.
- Sorkin and Johnston (SJ vacuum), Johnston, Phys. Rev. Lett. 103 (2009) 180401.
