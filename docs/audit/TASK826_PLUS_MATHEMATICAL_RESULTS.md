# Session 28 — Tasks T826–T847: mathematical results

> **Provenance correction (Session 29, 2026-12-09):** Session 28 (T826–T847, T790 repair, T789.5 lemma, four operations, tests, controls, reports) is committed in `fa9ab29deb56befdaa261e142964fb0a15df3f40` (parent `f0cd6c05`, placeholder author/committer `Your Name <you@example.com>`, unsigned, message `upd`, 35 files +4801/−568). Statements below that call Session 28 an "uncommitted working-tree patch against f0cd6c0" are historical. Its verification counts (1710 Maven / 221 suites / 370 Python / 2444 ops / 86 builders / 2937 concepts) are a local working-tree run, not a GitHub Actions run on fa9ab29. Session 29 did not reapply Session 28.

Input HEAD `f0cd6c05014c6515a19b656138dad4d8dcaaf021` (branch `ccdr-derivation-audit`, parent `578afe81`, tree `95af018c`; author/committer placeholder `Your Name <you@example.com>`, unsigned, 2026-12-09 23:30:34 +0200, message "upd"). `f0cd6c0` already contains Session 27 (T789–T825); nothing from Session 27 was re-applied.
Output: uncommitted working-tree patch against `f0cd6c0` (see `TASK826_PLUS_CHANGED_FILES.txt`). **No Standard-Model derivation is claimed. 0/36 N1–N6 gates PASS.**

Mathematical status ∈ {PROVED, PROVED_UNDER_ASSUMPTIONS, EXACT_FINITE, NUMERICAL, CONJECTURE, OPEN, REFUTED, NO_GO}; implementation status ∈ {IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED, NOT_IMPLEMENTED}. The two are reported separately. (Session 27 documents abbreviate PROVED_UNDER_ASSUMPTIONS as "PUA"; this session writes it in full and introduces no new status.)

Fixed conventions (unchanged): ν = 0.00508 ± 0.0012; CFS ≠ CFT; the oscillating-crystallisation swap is excluded; DA/O and Two-Tier are kept separate; the Two-Tier product is the native non-associative Dixon/Z2 product `(a+bU)(c+dU) = (ac + bα(d)) + (ad + bα(c))U`.

Independent controls: `tools/session28_controls.py` (own Cayley–Dickson octonions and Dixon table from `session27_controls.py`, own holonomy/fold/causal-set/strip/polyomino/holohedry code, Fractions or guarded int64) and `tools/test_task826_plus_independent.py` (9 tests). None of them calls Java.

---

## Allocation actually spent (approximate)

| area | share | main output |
|---|---:|---|
| Preflight, provenance, T790 repair, T789.5 audit | 20% | T790 source repaired (every degree computed); T789.5(iv) exact lemma |
| P1 crystallographic reduction programme T831–T842 | 40% | T831–T842 below; 3 new operations |
| P4 | 8% | T837/T839 α-parity holonomy obstruction (new op) |
| P2/P5 (T826), P3/P6 (T830) | 12% | CST link-fibre naturality (new op); strip reconstruction counterexample |
| T828 | 5% | NUMERICAL search L=3,4; still CONJECTURE |
| 22 swaps | 7% | composition with the reduction map; no status promoted |
| conventional crystallography T843–T847 | 6% | orientation-reversing audit test; holohedry axis-class census |
| verification | 2% | Maven/Python/catalogue/coverage/diff |

The prompt's 55% target for P1 was not fully reached: the T790 repair and its runtime fix took more time than planned.

---

## A. T790 implementation-scope audit and repair

**Defect found (source, `FiniteAlgebraFieldAction.dixonHahnCompletionCommutantCertificate` at `f0cd6c0`).** The operation advertised a window `K ≤ 64`, but:

1. it checked twisted degrees only for `g < min(K,4)`;
2. it reported the degreewise dimension as `K·dim C` without computing it;
3. the right- and two-sided dimensions for modes 0 and 2 were hardcoded (64), not computed;
4. the Python control (`session27_controls.t790`) checked only C=64, C_α=32 and the per-degree `[4,4]` pattern.

The implementation status in Session 27 ("TESTED") therefore overstated the scope for K>4.

**Repair (IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED).** The operation now computes every degree `g < K` for K=1..64:

- σ (trivial, α-parity, or quaternion Ad(i)) is represented as a sign vector and checked to be an automorphism on the exact 128×128 Dixon product table;
- every module-axiom operator is conjugated by σ^g and factor-checked (both `1⊗a`, envelope 64, and `y⊗1` forms);
- each degree commutant C_g is an exact rational nullspace. Results are memoised only on entrywise-identical operator families: `HashMap` keys use `RationalMatrix.equals`, so no degree is skipped without an exact equality check;
- right-equivariance is the commutant of **all** twisted `y`'s that occur. Two-sided equivariance adds `[c, α_red] = 0` exactly when `K ≥ 2` and σ is of `y⊗1` type;
- a new row 2 reports `[K, σ automorphism, ord σ, a-factor checks, y-factor checks, σ type (0 id, 1 y⊗1, 2 1⊗a), periodic, K≥2]`.

Runtime: σ powers are int sign vectors (the earlier 128×128 rational matrix product per degree was removed). K=64 takes seconds per mode.

**Lemma T790.L (PROVED).** Let σ be a Dixon automorphism with σ² = 1, and let the twisted axiom family at degree g be F_g = σ^g F σ^{−g}. Then F_g = F_{g mod 2}. Hence for every K ≥ 2 the set of distinct families is {F_0, F_1}, and the right- and two-sided commutants are independent of K.
*Proof.* σ^g depends only on g mod 2. ∎ The Java operation does not rely on the lemma; it computes all K degrees and reports `periodic` as a check.

**Results (EXACT_FINITE at K = 1,2,3,4,8,16,64; Lemma T790.L for all K ≥ 2):**

| σ | K | degreewise | right | two-sided |
|---|---|---|---|---|
| trivial (mode 0) | any | 64K | 64 | 64 |
| Ad(i) (mode 2, `1⊗a` type) | any | 64K | 64 | 64 |
| α-parity (mode 1) | 1 | 64 | 64 | **64** |
| α-parity (mode 1) | ≥ 2 | 64K | 64 | 32 = M4(R)⊕M4(R) |

**Correction to Session 27.** At K = 1 the translation constraints are vacuous, so the two-sided commutant is 64, not 32. The Session 27 statement "two-sided M4(R)+M4(R)" holds for every K ≥ 2 and is REFUTED at K = 1. The completion theorem (T790.2/T790.3) for infinite windows is unaffected, because those windows have K ≥ 2.

Independent control: `t790_window` (Python, own tables) gives mode 1 K=1 → (64, 64, 64), K=3 → (192, 64, 32); modes 0 and 2 at K=4 → (256, 64, 64). The Java tests run every mode at K ∈ {1,2,3,4,8,16,64}, plus u=4 and the invalid windows 0 and 65.

---

## B. T789.5 audit — the Λ⊗D first-order statement

The Session 27 claim had four parts, now separated as follows.

| part | content | status | implementation |
|---|---|---|---|
| (i) | factor-level facts (KO row, Λ row) | EXACT_FINITE | TESTED (Java) |
| (ii) | the colour content of the Λ⊗D datum is vector-like | PROVED | INDEPENDENTLY_VERIFIED |
| (iii) | assumptions: spacelike s (G(s,s)=1) and the algebra A_sm are supplied | — | — |
| (iv) | first order for **every** C-linear odd D_F | was NUMERICAL (< 1e-10 for random D_F); now **PROVED_UNDER_ASSUMPTIONS (s, A_sm)** by Lemma B.1 with an exact certificate | INDEPENDENTLY_VERIFIED (Python exact); Java full-carrier NOT_IMPLEMENTED |

**Lemma B.1 (PROVED).** Let H = H₊ ⊕ H₋ with projections P_±, a complex structure I preserving both blocks, an antilinear J with J² = 1, JIJ = −I and JP₊J = P₋. Let A be a real algebra of operators such that:

- (a) every a ∈ A commutes with P₊ and I;
- (b) every JbJ (b ∈ A) restricted to H₊ lies in span_R{P₊, IP₊};
- (c) every a ∈ A restricted to H₋ lies in span_R{P₋, IP₋}.

Then [[D, a], JbJ] = 0 for every I-linear D that preserves H₊ ⊕ H₋.

*Proof.* Write D = D₊ ⊕ D₋, a = a₊ ⊕ a₋ and b° = JbJ = b°₊ ⊕ b°₋. Block-diagonality of b° follows from (a) and JP₊J = P₋.

- On H₊, b°₊ = α + βI is a complex scalar. It commutes with every I-linear operator, in particular with [D₊, a₊].
- On H₋, a₋ is a complex scalar, so [D₋, a₋] = 0.

∎ Every D_F = D₊ + JD₊J with D₊ = P₊XP₊ I-linear satisfies the hypothesis on D.

**Exact certificate (Python `t789_lambda_exact`, rational, ~8 s).** On the 256-dimensional realified Λ⊗N (apex (4,1) Gram with t² = −13/8, s = e₀ − e₁, G(s,s) = 1), the following hold exactly:

- J² = 1, JP₊J = P₋, JIJ = −I;
- every generator of A_sm (4 weak, 2 hypercharge-type, 2 anti) is block-diagonal and I-linear;
- order zero holds;
- (b) and (c) hold, verified by rank tests;
- the weak generators are nonzero on H₊.

**Remark.** The lemma shows *why* first order holds: the opposite action is scalar on the particle block. This is the same degeneracy that makes colour vector-like, so first order is satisfied for a structural reason, not a dynamical one. C-linearity of D_F is necessary; the Session 27 numerical control shows failure for non-C-linear D_F.

---

## C. Carry-over tasks

### T826 — CST-native Lorentzian fibre (P2, P5)

**Definitions.** For a finite causal set (C, ≺) and x ∈ C:

- the link is L(x) = L₊(x) ⊔ L₋(x), the future and past covering elements;
- Stab(x) ⊂ Aut(C, ≺) is the stabiliser of x;
- a *natural fibre* at x is a Stab(x)-invariant subspace V ⊂ R^{L(x)}.

**Theorem T826.1 (PROVED; EXACT_FINITE certificates).** The natural subspaces are exactly the Stab(x)-subrepresentations of the permutation representation. If Stab(x) acts on L(x) as the full symmetric group S_m (for example a star with m future covers and no other structure), the natural subspaces have dimensions {0, 1, m−1, m}. Consequently:

1. a natural 4-dimensional fibre exists for m ∈ {4, 5} and does **not** exist for m = 6 or 7 (full-S6 and S7 stars: dims {0,1,5,6} and {0,1,6,7});
2. if Stab(x) is trivial (the generic situation for sprinkled causets) and |L(x)| > 4, every 4-subspace is natural, so the choice is a point in Gr(4, |L(x)|) of positive dimension. No canonical choice exists.

A fibre determined by order data alone is therefore **NO_GO** in general. Link valence is unbounded in CST (Poisson sprinklings in Minkowski space have infinite links almost surely), so case 2 or an obstruction like case 1 is unavoidable.

**Lorentzian form.** Even when a natural 4-dimensional V exists, the invariant symmetric forms on V make up a space of dimension ≥ 2 (e.g. S4 star: aI + bJ). Signature (1,3) is an open condition, so the form is not unique, even up to scale. NO_GO for uniqueness (PROVED).

**Theorem T826.2 (PROVED_UNDER_ASSUMPTIONS).** Assume the decoration 𝔇_x = (an injective frame ι: {0,1,2,3} → L(x), a Gram G of signature (1,3), a timelike unit n). Then the Session 25–27 fibre constructions transfer, because they depend only on (V, G, n) and the octonion factor:

- T778 grading (needs n);
- T779 Goursat maximality;
- T780–T783;
- T789 D-only results (D does not use V at all);
- T789.5 (needs s, now a further decoration).

Hypotheses checked individually:

- (h1) V is real and 4-dimensional;
- (h2) G is nondegenerate Lorentzian;
- (h3) n exists. In CDT, n is the foliation normal; in CST it is part of 𝔇_x;
- (h4) no constant-valence assumption is used: each point has its own decoration.

*Op:* `CCDRFinitePath.cst-link-fibre-naturality-certificate` (TESTED; Python `cst_naturality` INDEPENDENTLY_VERIFIED).

### T827 — spin-frame gluing and the Q-dependent index

Not completed in code; status **OPEN**. New obstruction:

**Theorem T827.1 (PROVED).** Let the frame and U(1) gluing on a closed oriented surface Σ (S², T²) take values in a finite group Γ (for example local crystal symmetry groupoid data, T832) acting on the U(1) fibre through a character χ: Γ → μ_n.

- If the gluing is globally flat (no defects), the associated line bundle has degree 0, so Q = 0. *Reason:* Chern–Weil; H²(Σ; Z) is torsion-free.
- If defects carry holonomies χ(γ_p) = e^{2πi k_p/n}, the integer Q is determined by the finite data only modulo n. Each defect requires a lift k_p + n·m_p ∈ Z, and the m_p are extra data.

Hence finite crystallographic transition data cannot determine the integer topological charge of the chiral-index problem. A Q-dependent index needs a continuous connection or an integer lift (an additional decoration).

### T828 — exact c = 1 admissibility inequality

Status remains **CONJECTURE**. NUMERICAL evidence (`tools/session28_controls.t828_numerical`, Nelder–Mead on the 2D Wilson-overlap kernel; `/tmp` search logs summarised here):

| L | best ratio (1−λ_min)/ε | note |
|---|---|---|
| 2 | 1.00000005 | sharp; excess is floating-point noise at ε ~ 1e-8 |
| 3 | 0.979 | |
| 4 | 0.85 | |

No counterexample was found. No exact proof; the proved c = 5 bound stands.

### T829 — native s, A_sm and Two-Tier colour chirality

- **s.** At a (4,1) apex, S₄ permutes the four apex edges. The fixed subspace of the permutation representation is the line spanned by the sum of the edges, the timelike normal (T820). Its complement is the irreducible 3-dimensional standard representation. **No S₄-fixed spacelike vector exists (PROVED).** The vector s = e₀ − e₁ has an orbit of 12 vectors (6 up to sign). An apex-local equivariant selection of s is therefore NO_GO; s is symmetry-breaking data.
- **A_sm.** No native selector was found: **OPEN**.
- **Colour chirality in Two-Tier.** See T837.2: block-diagonal coefficientwise holonomy lifts cannot act chirally on α-odd colour (NO_GO at that scope).

### T830 — CFS minimiser splitting; graded CST → CDT reconstruction

- **CFS splitting:** not advanced; **OPEN**.
- **Graded reconstruction (1+1D, exact).** In a 1+1 CDT strip between slices t and t+1, the covering relations of the causal order are exactly the timelike edges (future paths are monotone in slice index).

**Proposition T830.1 (EXACT_FINITE, `strip_reconstruction`).**

- *Unlabelled:* for p, q ≤ 5, isomorphism classes of covering graphs are in bijection with strip types up to rotation and reflection. The unlabelled type is recovered.
- *Labelled:* this fails. For p = 4, q = 3 the strip `UUUUDDD` has timelike edges {(0,0),(0,1),(0,2),(1,0),(2,0),(3,0)}. The swap b₂ ↔ b₃ preserves the covering graph but not the spatial cycle 0–1–2–3.

So a single-strip graded causal order does not determine spatial adjacency (**NO_GO** for strip-level labelled reconstruction). The minimal sufficient decoration is the cyclic order on each slice. Whether multi-strip data resolve the ambiguity in general is OPEN. This refines T796 (CST → CDT).

---

## D. The crystallographic dimensional-reduction programme (P1 core; compared in P2–P6)

Source reading (Synthesis v3.9 §8, App. B.1, §21.2; CCDR v7.10 §1.2, §3.6, §3.7, §8):

- The universe is a "spacetime crystal formed by local, asynchronous dimensional reductions". The BAO scale r* ≈ 147 Mpc is the lattice constant; filaments and walls are grain boundaries and voids are grains (r_grain ≈ r*/2).
- χ_k = S_total/(A/4G_k) → 1 triggers reduction k → k−1.
- §3.6: isoperimetric selection (a round sphere in the isotropic case).
- §3.7: each reduction has a fold address (n_k, ε_k); chirality = sign(ε₅ · foliation arrow) from S¹/Z₂.
- The internal fibre C⊗H⊗O is a *preserved assumption* of the core, not an output.

Nothing in the sources asserts a global translation group in the internal directions, a specific defect group, or a map from defects to Aut(O).

### T831 — the native CCDR crystal object (PROVED as a definition-consistency result; minimal)

**Definition.** A CCDR crystal of dimension D is 𝒞_D = (K, 𝒫, ε, 𝒜) where:

- K is a locally finite regular CW complex (CDT: a simplicial manifold with foliation t: K⁰ → Z);
- 𝒫 is the patch groupoid: objects are cells, morphisms are germs of incidence- and metric-preserving cellular isomorphisms between stars;
- ε: {reduction events} → {±1} × N records the fold addresses (n_k, ε_k) of §3.7;
- 𝒜 is a bundle of local fibre algebras over K, with transition isomorphisms in Aut(𝒜_c).

Grain and defect data are *derived*, not primitive: a grain is a maximal connected union of cells on which 𝒫 restricts to a free transitive action by a lattice of translations (a "locally periodic domain"); a defect is a cell outside all grains, or a nontrivial holonomy class (T836).

Properties:

1. **Well-definedness.** Germs compose, so 𝒫 is a groupoid. It is étale because K is locally finite.
2. **Local finiteness.** Isotropy groups are finite (automorphisms of a finite star).
3. **Refinement.** Barycentric subdivision induces an injective functor 𝒫(K) → 𝒫(sd K) on isotropy. It need not be surjective, because subdivision can create new symmetries of stars. Refinement-invariance is therefore NOT automatic.
4. **No global lattice is required.** Grains may differ, and K with all isotropy trivial is a valid 𝒞_D. A global Bravais lattice exists iff there is a single grain covering K. That is a property of a solution, not an axiom of CCDR.

Status: the definition is PROVED consistent. That it is the *unique* minimal object is not provable from the source, which leaves 𝒜 as an input (see T835).

### T832 — local symmetry groupoid

Isotropy groups of 𝒫 at CDT cells were computed in T820 (S₄ at a (4,1) apex; smaller at base and (3,2) vertices). **PROVED:** 𝒫-equivariant matter bundles exist (take trivial representations). A *nontrivial* representation of 𝒫 on fibres requires a functor 𝒫 → Aut(𝒜). The source supplies none; this is the coupling axiom A_hol below. Monodromy of 𝒫 around defects is the holonomy of T836.

### T833 — χ → 1 as a reduction map

**Definition.** Reduction at a region R ⊂ K with χ(R) ≥ 1 is a cellular quotient q_R: K → K' that collapses the fold direction. Locally this is the orbifold map S¹ → S¹/Z₂ ≅ [0, π] in the fold coordinate, recording ε_R.

**Proposition T833.1 (PROVED, elementary).** Local reductions on overlapping regions glue to a global oriented fold iff the Z₂ orientation cocycle {ε_R ε_{R'}} on overlaps is a coboundary. This is the vanishing of a class in H¹(K; Z₂) (w₁-type).

- With nonzero class there is no global oriented fold, and chirality is only locally defined.
- Asynchronous reductions commute when their regions are disjoint. On overlaps, the order matters only through ε, and the obstruction is the same cocycle.
- Functoriality: q_R composes; commutation with subdivision holds for subdivisions compatible with the fold coordinate.

Status: PROVED at this combinatorial scope. The identification with the physical χ → 1 dynamics is an assumption (CCDR core).

### T834 — boundary/volume selection

The source principle (§3.6) is isoperimetric. **Discrete counterexample to uniqueness (EXACT_FINITE, `polyomino_min_perimeter`).** Among free polyominoes (cells of the Z² crystal) of area n, the numbers of minimum-perimeter shapes are:

| n | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 |
|---|---|---|---|---|---|---|---|---|
| minimisers | 1 | 1 | 2 | 1 | 1 | 1 | **4** | 2 |

(free polyomino counts 1, 1, 2, 5, 12, 35, 108, 369 reproduced). So discrete isoperimetric selection on a crystal is **non-unique** (NO_GO for uniqueness at the discrete level). The continuum round-sphere uniqueness does not transfer to the lattice without extra tie-breaking data.

### T835 — residual algebra bundle

The χ_k functional depends only on S_total, A and G_k; it contains no term that depends on the fibre algebra 𝒜. **Proposition T835.1 (PROVED).** The reduction data (K, 𝒫, ε) and χ_k are invariant under replacing 𝒜 by any other fibre bundle over K. Hence the reduction mechanism as stated **does not select** C⊗H⊗O, DA/O or Dixon/Z₂ (**NO_GO** for selection from the stated functional). The fibre remains the core's preserved assumption. Selection needs an additional functional coupling fibre data to geometry; none is in the source (OPEN).

### T836 — defects, holonomy and gauge emergence (DA/O)

**Axiom A_hol (conditional input).** Defect transition maps act on the octonion fibre through a homomorphism ρ: π₁(K∖defects) → Aut(O) = G₂.

**Theorem T836.1 (PROVED; EXACT_FINITE certificates; op `octonion-defect-holonomy-centraliser-certificate`).** Let g ∈ G₂ have order 3 with dim Fix_O(g) = 2. Then:

1. Fix_O(g) = span(1, u) for a unit u. In the certificate g = P_line − ½P_W + (1/(2r)) L_{u′} P_W, with u′ = r√3·u and r rational.
2. The centraliser of g in Der(O) = g₂ is su(3)_u (dim 8), equal to Stab(u).
3. Orientation: g(−u) = g⁻¹. The holonomy class therefore fixes the sign of u, a selection of u *up to orientation* from defect data.
4. Two Z₃ holonomies with parallel units (v′ = λu′, λ ≠ 0) commute and have centraliser 8. With orthogonal units they do not commute, and the centraliser drops to 3 with Fix dimension 1.
5. An involution holonomy (Fix dimension 4, e.g. diag(1,1,1,1,−1,−1,−1,−1)) has centraliser 6 = su(2)⊕su(2). The native `orderThreeAutomorphism` of `RationalOctonion` (Fix dimension 4) has centraliser 4. Only the Fix-2 Z₃ class gives su(3).
6. On C⊗H⊗O, the compact factor derivations are Der(H) ⊕ Der(O) = so(3) ⊕ g₂ (dim 3 + 14). C-linear extensions only complexify both summands, and the centraliser of su(3)_u in g₂ ⊗ C is still 0. The largest holonomy centraliser containing su(3)_u is su(3)_u ⊕ so(3) (dim 11), with **centre 0**. An H-factor holonomy (quarter turn) cuts so(3) down to its 1-dimensional centraliser u(1).

**Corollary T836.2 (PROVED).** Under A_hol, su(3)_u arises as the **centraliser** of a Z₃ holonomy in G₂, iff the holonomy group lies in Z(SU(3)_u) ≅ Z₃ and is nontrivial. This is the precise mathematical content available for Synthesis §21.2.1(a), "Z₃ extends to SU(3)". There is no canonical "extension" of a finite group to a Lie group. What exists is the centraliser statement, and it needs A_hol.

**Corollary T836.3 (PROVED).** su(3) ⊕ su(2) ⊕ u(1) is never a holonomy centraliser in so(3) ⊕ g₂:

- a centraliser containing su(3)_u ⊕ so(3) equals it and has centre 0;
- a u(1) appears only by reducing so(3) to u(1), which loses su(2).

A hypercharge commuting with colour and weak isospin cannot come from automorphism holonomy alone.

**Groups kept distinct.** (1) the geometric isotropy groups of 𝒫, (2) the structure group of 𝒜, (3) Aut(O) = G₂, (4) the commutant of the matter representation, and (5) the admissible gauge group preserving (J, Γ, D, product). T836.1 concerns (3) only. The inclusion (1) → (3) is A_hol, which is not derived.

Independent control: `t836` (Python, own Cayley–Dickson) reproduces: automorphism, g³ = 1, Fix 2, centraliser 8 = Stab(u) 8, orientation, involution 6, pair (orthogonal) 3 with Fix 1, pair (parallel) 8.

### T837 — native selection of complex/quaternionic/octonionic structure

- **DA/O (PROVED).** G₂-equivariance alone gives no invariant imaginary vector (preserved). Under A_hol, a Z₃-holonomy class with 2-dimensional fixed space selects ±u, with the sign fixed by orientation (T836.1(3)). Without A_hol: NO_GO (preserved).
- **Two-Tier, Theorem T837.2 (PROVED; EXACT_FINITE; op `dixon-defect-holonomy-alpha-certificate`).**
  - If u′ is α-even (in the quaternion part), g commutes with α and lifts coefficientwise to a Dixon automorphism. The α-compatible centraliser is then only 4-dimensional.
  - If u′ is α-odd (the colour units e₄…e₇), α g α = g⁻¹. Neither the coefficientwise lift nor the block-twisted lift (g, αgα) is a Dixon automorphism.
  - *Proof of the general statement:* a block-diagonal lift (g, g′) must satisfy g(b α(d)) = g′(b) α(g′(d)). Putting b = 1 gives g′ = αgα, and then g = αgα. ∎
  - So a Two-Tier colour holonomy acts on the U-block as the conjugate representation. This explains the vector-like colour of T789.5 and blocks chiral colour from block-diagonal holonomy lifts (NO_GO at that scope; non-block-diagonal module actions remain OPEN).

### T838 — global gluing of the local S₄ apex structure

**Proposition T838.1 (PROVED).** The native gluing of apex S₄ data acts through ρ ⊗ 1 on Λ(E_v) ⊗ O, trivially on O (T820). Any holonomy built from it therefore lies in GL(Λ) ⊗ 1. Its centraliser in Der(O) is all of g₂ (dim 14), and it selects no colour unit. Gluing, transport and refinement of apex data produce only geometric orientation information, namely the normal n and, via T833, ε. Internal holonomy requires A_hol.

### T839 — compatible residual gauge algebra

- **DA/O under A_hol:** g_eff ⊂ centraliser = su(3)_u (T836). Without A_hol: the full g₂ or a choice-dependent su(3)_u (preserved T751).
- **Two-Tier:** derivation-type su(3) is blocked (T745/T790 scope, preserved). Holonomy-type su(3) is blocked for α-odd units (T837.2). The α-even case gives a 4-dimensional centraliser.
- **Non-derivation module actions** (T733 coefficientwise colour) remain available and are not holonomies.

### T840 — matter modules and chirality from the reduced crystal

**Theorem T840.1 (PROVED; op `oriented-fold-chiral-index-certificate`, EXACT_FINITE for L ≤ 48).**

- The discrete S¹/Z₂ oriented-fold operator has exact index ε, independent of L, of the coefficients and of the number of domain walls.
- The graded product of two folds has index ε₁ε₂.

This supports CCDR §3.7 (chirality = sign of the fold address). It is a fold-model statement and not the 4D Q-dependent index (T827). The T778/T789 carrier results are preserved; frame gluing does not supply the missing spin connection (T827.1).

### T841 — charges, anomaly, global structure

- By T836.3, a u(1) commuting with su(3)⊕su(2) does not arise from derivation holonomy.
- **Synthesis §21.2.1(c) (PROVED, type obstruction).** Y = Im S_Regge[σ]/(2π) mod 1 assigns one real number to each simplex. On any fibre it acts as a scalar multiple of the identity, so all sectors carry the same charge. It cannot produce sector-dependent hypercharges without an added module structure.
- **§21.2.1 (REFUTED as stated).** The chain "S₅ ⊃ … ⊃ Z₃ × Z₂ × U(1)_phase" is impossible: U(1) is not a subgroup of a finite group.
- The T782 and Z₆ results stay at their stated (non-crystal-derived) scope. A crystal-derived representation has not been established, so the global form is OPEN.

### T842 — Higgs, Yukawa, generations and index

**Theorem T842.1 (NO_GO in the fold model).** |index| ≤ 1 per fold and folds multiply (T840.1). Stacking the N − 4 reductions therefore gives index ±1, never 3.

**Synthesis §21.2.2 (EXACT_FINITE census + PROVED type argument).** The rotation-axis classes of the seven holohedries are:

| holohedry | −1 | 2/m | mmm | 4/mmm | −3m | 6/mmm | m−3m |
|---|---|---|---|---|---|---|---|
| order | 2 | 4 | 8 | 16 | 12 | 24 | 48 |
| axis classes | 0 | 1 | 3 | 3 | 2 | 3 | 3 |

"Three inequivalent directions" therefore holds for 4 of the 7 holohedries; it is not specific to hcp. More importantly, Bloch states along different k-directions belong to the **same** field (one band structure). The number of independent species is the number of bands, which is fixed by the cell basis, not by BZ directions. The BZ argument gives no generation multiplicity (**NO_GO** for that mechanism).

Higgs, Yukawa and the nonzero Majorana term: no new native constraint (T780/T783 preserved; Y_C still a gap).

---

## E. Six paths (P1–P6)

| path | Session 28 result |
|---|---|
| P1 CDT+DA/O | T831–T836, T838–T842. Under A_hol, su(3)_u is the centraliser of a Z₃ defect holonomy, with orientation fixing ±u. The centraliser can never be su(3)⊕su(2)⊕u(1). Fold index ±1. Generations not produced. Reduction leaves the fibre unselected. |
| P2 CST+DA/O | T826.1 NO_GO for a canonical link fibre. T826.2 transfer PROVED_UNDER_ASSUMPTIONS with decoration 𝔇_x (frame, G, n). T836 applies verbatim given A_hol on the causal-set link complex. |
| P3 CFS+DA/O | T830 CFS splitting OPEN. T835 applies: the χ functional is fibre-blind. |
| P4 CDT+Two-Tier | T790 repaired (K=1 correction). T789.5(iv) exact lemma. T837.2 α-odd holonomy obstruction explains vector-like colour. |
| P5 CST+Two-Tier | T826.2 with decoration plus T837.2. Fibre non-canonical. |
| P6 CFS+Two-Tier | T837.2 is algebraic and transfers. CFS splitting OPEN. |

No gate is promoted; 0/36.

## F. Foundation swaps (6) — composition with the reduction map

| task | direction | Session 27 status (kept) | Session 28 addition |
|---|---|---|---|
| T795 | CDT→CST | PROVED (faithful on isos, not full) | Fold addresses ε survive only as the time orientation. Spatial adjacency is lost even with grading (T830.1). |
| T796 | CST→CDT | NO_GO unrestricted; OPEN graded | Strip-level labelled reconstruction NO_GO (EXACT_FINITE). Unlabelled strip types recovered for p, q ≤ 5. Decoration: slice cyclic order. |
| T797 | CST→CFS | PROVED_UNDER_ASSUMPTIONS (isos) | The link-fibre decoration 𝔇_x (T826.2) is needed for a fibre-valued measure. |
| T798 | CFS→CST | NO_GO exact order | unchanged |
| T799 | CDT→CFS | PROVED_UNDER_ASSUMPTIONS | The holonomy data of A_hol (T836) is extra data not encoded by the measure. |
| T800 | CFS→CDT | NO_GO full | unchanged |

## G. Construction swaps (16)

T801–T816 statuses are carried forward unchanged (see `TASK826_PLUS_SUBSTITUTION_GRAPH.json`, field `session28`). The single new statement applying to all of them is:

**Proposition G.1 (PROVED).** Each swap acts on construction layers above the fibre. By T835.1 the reduction map does not see the fibre, so composing any swap with q_R commutes on the fibre component. None of the swaps can therefore select the fibre.

No edge changed status. The oscillating-crystallisation swap remains excluded.

## H. Conventional crystallography (T843–T847)

- **T843.** New `Session28CrystallographyAuditTest`:
  - all 14 Bravais types are classified correctly under 4 deterministic orientation-reversing unimodular basis changes (det −1);
  - the documented failure modes throw: det-2 change, non-integral change, singular supercell, centring 'X', 3 parameters, indefinite metric.
  - The Session 27 fixes (index guards, metric-aware `isInvariantUnder`) re-pass.
  - Wording corrected: the Session 27 test uses 4 *deterministic* test matrices (identity, two explicit unimodular skews, a cyclic permutation), not "random" ones.
  - T819's scoped NO_GO is preserved.
- **T844.** The existing tools are periodic (space groups, Bravais lattices). The aperiodic and groupoid objects of T831 (patch groupoid, grains as locally periodic domains) are **NOT_IMPLEMENTED** in the crystallography package. The definitions are in T831.
- **T845.** No new invariant-theory result. T820 S₄ invariants are reused in T829 (no fixed spacelike vector).
- **T846.** Crystallographic transition data determine U(1) charge only mod n (T827.1).
- **T847.** Contribution assessment:

| result | classification |
|---|---|
| T820 apex S₄ (normal n) | directly used (T829, T838) |
| holohedry axis census | proved obstruction (§21.2.2 generation mechanism) |
| polyomino minimisers | proved obstruction (T834 uniqueness) |
| Bravais/space-group library | reusable exact method; not used in derivation |
| material tensors, phonons, CSL | irrelevant to the derivation (restricted analogy at most) |

## I. N1–N6

All 36 gate definitions are preserved verbatim from `TASK789_PLUS_SIX_PATH_MATRIX.json`; the 0/36 PASS count is unchanged (see `TASK826_PLUS_SIX_PATH_MATRIX.json`).

## J. Tasks not reached

- T827: no ω_L construction or Q-dependent overlap index; only the obstruction T827.1.
- T828: no exact proof.
- T830: CFS splitting not advanced; multi-strip graded reconstruction not settled.
- T844: aperiodic structures not implemented.
- T829: no A_sm selector.

**Next task: T848** — derive or refute A_hol from native data, i.e. a functor 𝒫 → G₂ from CDT patch germs. Carry-over: T827 (ω_L and the integer-lift decoration), T828, T830 (multi-strip), T829 (A_sm).
