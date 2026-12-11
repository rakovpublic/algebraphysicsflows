# Session 34 — T879–T902: mathematical results

Input HEAD `5e93219387d09b1fdefe1213776c5d57dadea867` (branch `ccdr-derivation-audit`; = Session 31 `18e7359` + Campaigns 31/31b `fe985c8`, 32 `249fec3`, 33 `5e93219`). Output: uncommitted working-tree patch. **The Standard Model is NOT derived.**

Status vocabulary. Mathematical: `PROVED`, `PROVED_UNDER_ASSUMPTIONS`, `EXACT_FINITE`, `NUMERICAL`, `CONJECTURE`, `PARTIAL`, `OPEN`, `REFUTED`, `NO_GO`. Implementation: `IMPLEMENTED`, `TESTED`, `INDEPENDENTLY_VERIFIED`, `PARTIAL`, `NOT_IMPLEMENTED`. A passing test is evidence for an `EXACT_FINITE` statement, never the proof of a general theorem.

Notation. `O_ε = R ⊕ Λ²_ε V ⊕ V` is the Session 30 soldered octonion (index 0 = 1, 1..3 = Ω_a, 4..7 = V), `ε = ±1` the orientation. `A = C ⊗ H ⊗ O_ε` (real index `p·32+q·8+o`), `W = A ⋊_α Z₂` the actual Dixon crossed product (`RationalDixonZ2`, `U² = 1`, `U a = α(a) U`). `α = diag(1,1,1,1,−1,−1,−1,−1)` is the CD parity (fixes `H_ε = R ⊕ Λ²_ε`, negates `V`). `Γ_u = R_{i_C u}` is the Session 31 weak-blind grading, `J₀ = c̄ ⊗ h̄ ⊗ ō` the canonical conjugation. Native gauge algebra `g = u(1)_C ⊕ su(2)_L ⊕ su(3)_n` with `u(1)_C = L_{i_C}`, `su(2)_L = L_{Im H}`, `su(3)_n = Stab_{Der O}(n)`, `n = e₄`.

Java: `FiniteAlgebraFieldAction` Session 34 section — `cliffordChiralityExclusionCertificate` (DA/O), `nativeGaugeAnomalyCertificate` (DA/O), `dixonCliffordParityCertificate` (Two-Tier), registered as `CCDRFinitePath.*` and exposed by `DAOModuleFlow` / `TwoTierFlow`. Independent controls: `tools/session34_controls.py` (own Cayley–Dickson model, own crossed product, Fraction/GF(p) linear algebra, own CE complex).

---

## T879 — the weak-blind obstruction (P1, primary)

### T879.A1 Native Clifford chirality on `O_ε` — PROVED / EXACT_FINITE (both ε)

*Statement.* For `v, w ∈ V`, `L_v L_w + L_w L_v = −2⟨v,w⟩` on `O_ε`, so `O_ε` is a `Cl(V)`-module (8 = irreducible `M₂(H)`-module). The Clifford volume element `ω₄ = L_{v₀}L_{v₁}L_{v₂}L_{v₃}` (oriented orthonormal basis) equals `−ε·α`. Hence `Cl⁰(V)₂ = so(4)` splits as `sp₊ ⊕ sp₋` (`sp_± = (1 ± ω₄)/2 · Cl⁰(V)₂`, each 3-dimensional). Exactly one half, `sp_d`, consists of derivations: `sp_d = (1−α)/2 · Cl⁰(V)₂`, it acts on `V` only and equals the Session 30 lift of `Λ²_{−ε}V` (the native `H₋`). The other half meets `Der O` trivially; `dim (Cl⁰(V)₂ ∩ Der O) = 3`. Each half fixes a 4-dimensional subspace (`sp_d` fixes `H_ε` pointwise).

*Derivation.* `ω₄` commutes with `Cl⁰` and squares to `1`; on `H_ε` it acts by a scalar fixed by orientation (`v₀v₁v₂v₃` is `±1` for the composition product) and anticommutes with every `L_v`, so it is `∓1` on `V`. The identification with `α` is then exact; the sign `−ε` is checked on the actual soldered product. `Cl⁰(V)₂ = Λ²V = Λ²₊ ⊕ Λ²₋`, and `(1−α)/2·X` vanishes on `H_ε`, so it is a derivation iff it is the `Λ²_{−ε}` lift (Session 30 T862).

*Independent verification.* CD model: `ω₄ = +α` (orientation of the CD basis), halves 3+3, fixed spaces 4+4, one half ⊂ Der, other half ∩ Der = 0, `Cl⁰ ∩ Der = 3`, `sp_d` supported on `V`.

*Physical reading.* `O_ε = H_ε ⊕ V` carries a genuinely chiral `su(2)`: `sp_d ≅ sp(1)` acts on `V ≅ H` as a doublet and on `H_ε` as **four real singlets**. This is the first native operator in the programme whose action has singlets.

### T879.A2 Colour exclusion — PROVED

*Statement.* The centraliser of `su(3)_n` in `Cl⁰(V)₂` is `0`; `C_{Der O}(sp_d) = 3` (the complementary `su(2)` of `so(4)_α ⊂ g₂`); the full `End(O)`-commutant of `sp_d` has dimension 20 with skew part 9 (`so(4) ⊕ sp(1)`). Consequently **no compact `su(3)` acting on `O` commutes with `sp_d`**.

*Proof.* Any compact Lie algebra commuting with `sp_d` lies in the skew commutant `so(4) ⊕ sp(1) ≅ su(2)³`. A nonzero homomorphism `su(3) → su(2)³` would have a proper nonzero kernel (dimension `8 > 3` per factor), impossible for a simple algebra. EXACT_FINITE certificates: centraliser 0, `C_Der = 3`, commutant `20/9` (Java, both ε; Python, CD).

*Consequence.* Taking the native Clifford chirality as the weak algebra forces it into `O`, the same factor that carries colour, and colour cannot commute with it. The Clifford/derivation chirality and native colour are mutually exclusive on `O`.

### T879.A3 The real structure breaks `Γ_u` — PROVED / EXACT_FINITE

*Statement.* `J₀` is an antilinear (`J₀L_{i_C}J₀ = −L_{i_C}`) involutive anti-automorphism of `A` (checked on all 4096 basis pairs). It satisfies `J₀ R_a J₀ = L_{J₀ a}`, hence `J₀ Γ_u J₀ = L_{i_C u}`, which does **not** commute with `L_{Im H}`. Thus `Γ_u` is not `J₀`-compatible (neither `J₀Γ = ΓJ₀` nor `J₀Γ = −ΓJ₀`). Every grading that commutes with `L_{C⊗H}` and is `J₀`-compatible lies in `comm(L_{C⊗H}) ∩ comm(R_{C⊗H}) = Z(C⊗H) ⊗ End(O) = C ⊗ End(O)` (factor commutant dimension 2), so both eigenspaces are `(C⊗H)`-bimodule multiples of the `(2,2)` bimodule. On `C ⊗ H`, `L_{Im H}` and `R_{Im H}` have fixed space 0.

*Consequence.* With the native real structure imposed, the weak-blind gradings are not even admissible, and the admissible ones are vector-like `(2,2)`.

### T879.B Super-representation route — NO_GO (PROVED, scoped)

Any `Z₂`-graded (super) module on which `C ⊗ H` acts unitally through even operators restricts, after forgetting the grading, to a unital `C⊗H`-module, which is `H`-free (Session 31 T891 lemma: `H` is a division algebra). A super grading cannot create weak singlets. Implementation bound: `RationalSuperMatrix` accepts total dimension ≤ 4 and `SuperRep(Q)` ≤ 16, so neither can hold the 64-dimensional carrier; the even Lie structure of `g` was built through `LieSuperElement.Structure` (Jacobi re-verified by the builder).

### T879.C DGA / CE route — PROVED / EXACT_FINITE

*Statement.* `dim g = 12`, `dim [g,g] = 11`, `dim Z(g) = 1`, Killing rank 11. Chevalley–Eilenberg cohomology with trivial coefficients: `H¹ = 1`, `H² = 0`, `H³ = 2` (Java: `LieSuperElement.Structure.chevalleyEilenberg()` + `SemiFreeDGA.cohomologyDimension`; Python: own CE complex mod p). Since `X₊ ≅ X₋` as `g`-modules (Session 31 T876.D), `H*(g; X₊) ≅ H*(g; X₋)`: no native cohomology class distinguishes the sectors. `H²(g) = 0`: `g` has no nontrivial central extension, so no new abelian charge is produced cohomologically.

### T879.D Categorical / quotient route — NO_GO (PROVED, scoped)

`A` is simple (Session 31), so no nontrivial quotient algebra exists. In the category of unital modules over any (possibly nonassociative, graded, DG, Hopf-module or crossed-product) algebra `B` with a unital map `C⊗H → B` acting associatively on the module, every object, subobject, quotient, extension and Morita-image retains a free `H`-action: weak singlets are impossible. `Fusion(Qbar)` is multiplicity-free and cannot hold the multiplicity-2 regular module; it was not used.

### T879.E Final theorem — NO_GO (scoped) + minimal missing structure (CONJECTURE)

**Theorem (T879.E).** Let the weak algebra be `su(2)` acting through a unital `C⊗H` action, in any of the categories of T879.B–D, on the native carriers `A` or `W`. Then every representation is a direct sum of weak doublets, every grading commuting with the weak action has weak-isomorphic eigenspaces, and every `J₀`-compatible such grading is `(2,2)`-isotypic. If instead the weak algebra is taken from the native Clifford chirality `sp_d ⊂ Der O` (which does have singlets), no compact `su(3)` commutes with it on `O`. Hence **no chiral `SU(3)×SU(2)` representation exists in the current native CDT/DA/O category.**

*Vector vs spinor obstruction.* Natively, `A ≅ C²_L ⊗ C²_R ⊗ (1 ⊕ 1 ⊕ 3 ⊕ 3̄)` (32 complex): the `C⊗H` factor is the `(2,2)` bimodule, i.e. the complexified vector of `Spin(4) = Sp(1)_L × Sp(1)_R`. One SM generation with `ν_R` and conjugates has the same complex dimension but carries `(2,1) ⊕ (1,2)` — the spinor. Same dimension, different module.

**Minimal missing structure (CONJECTURE / OPEN).** Replace the tensor factor `C ⊗ H` by a direct sum (an `A_F`-type corner: `H` acting on a proper corner, non-unitally on the whole space), or equivalently obtain the weak `su(2)` from a Clifford chirality `Sp(1)₋ ⊂ Spin(V)` that acts on a factor other than the colour factor. T879.A1 shows the spinor-type chirality is native on `O_ε` itself; what is missing is a native colour carrier independent of `O_ε` (e.g. `C ⊗ (H_ε ⊕ V) ⊗ (colour carrier)`, a "graviweak + separate colour" arrangement). Whether CDT data force such a carrier is OPEN.

---

## T880 — derivations and the exact representation infrastructure

### T880.A `Der(A)` — PROVED / EXACT_FINITE (closes the Session 31 OPEN item)

*Statement.* `Der_R(H ⊗ O) = Der H ⊗ 1 ⊕ 1 ⊗ Der O` (dimension `3 + 14 = 17`) and `Der_R(A) = C ⊗ (Der H ⊕ Der O)` (real dimension 34, compact/skew part 17). `u(1)_C` is not a derivation (`L_{i_C}` is a multiplication operator).

*Proof.* (i) Derivations preserve the nucleus and the centre. `Nuc(H⊗O) = H ⊗ 1` (dimension 4, certified), so `D(H⊗1) ⊆ H⊗1`. (ii) If `D(N) ⊆ N`, `D` preserves the centraliser of `N`: `[Dx, n] = D[x,n] − [x, Dn] = 0`. `C_{H⊗O}(H⊗1) = 1⊗O` (dimension 8, certified), so `D(1⊗O) ⊆ 1⊗O`. (iii) `D(h⊗o) = D((h⊗1)(1⊗o)) = d_H h ⊗ o + h ⊗ d_O o`. (iv) In `A`, `i_C` is central with `i_C² = −1`, so `D(i_C)` is central and `2 i_C D(i_C) = 0`, hence `D(i_C) = 0` and `D` is `C`-linear; `Der_C(C⊗B) = C ⊗ Der B`. Finite certificates: 17 explicit derivations of `H⊗O` on all 1024 pairs, 34 lifts on all 4096 pairs of `A`, all killing `i_C` (Java); Python: GF(p) nullity of the derivation system of `H⊗O` on generator pairs ≤ 17 with 17 independent witnesses.

### T880.B Exact representations — IMPLEMENTED / TESTED

Exact rational 64×64 (`A`) and 128×128 (`W`, actual Dixon table) matrices are now produced for: `L_v` (Clifford), `ω₄`, `α`, `J₀`, `Γ_u`, `L_{i_C u}`, `L_U`, `P₃`, `P₃̄`, `B−L`, `T₃R`, all `g` generators, the Casimirs and the `sp_d` lifts. Reductions are proved, not assumed: lifts are Kronecker products, and `comm(S⊗1 ∪ 1⊗T) = comm(S) ⊗ comm(T)` (tensor-commutant lemma), so commutants are computed factorwise. Out of scope: `RationalSuperMatrix` (≤ 4), `SuperRep` (≤ 16), `OperatorExponential` (≤ 8) — none can hold `A` or `W`; no truncation was performed.

---

## T894 — hypercharge beyond B−L — PARTIAL (exact ambiguity established)

* **Centraliser.** `dim comm(g) = 48` (`8 × 6`), `dim comm(g, Γ_u) = 24` (`4 × 6`), EXACT_FINITE. Over `C`, `comm(g,Γ_u) = ⊕_{±} [M₂(C)_{lepton} ⊕ C_3 ⊕ C_{3̄}]`; the Hermitian abelian charges are `Y = Σ_± P_± (y_{ℓ}^{±} ∈ Herm₂, y_3^±, y_{3̄}^±)` (12 real parameters). A native right isospin exists: `T₃R = Γ_u/2 = R_{i_C u}/2` (generated by `R_{Im H}` in the commutant).
* **Theorem T894.A (PROVED).** For `Y = a(B−L) + b·T₃R` with chirality `Γ_u`, the mixed `SU(2)_L²Y` (equivalently gravitational) anomaly is `tr(Γ_u Y)/2 = 16 b`; the `SU(3)²Y` anomaly is `12 b`; `Y³` gives `4b³ + …`. Anomaly freedom forces **`b = 0`**, i.e. `Y ∝ B−L`. (`B−L`: `(0,0,0)`; `T₃R`: `(16,12,4)`.)
* **Theorem T894.B (PROVED).** Without chirality (vector-like reading) every anomaly vanishes identically and `[a:b] ∈ P¹` is undetermined. Unimodularity (`tr Y = 0`) holds for both generators and does not select.
* **Theorem T894.C (EXACT_FINITE counterexample).** Anomaly cancellation does not select a charge: `X₊: ℓ = (1,0), 3: 1, 3̄: 0`; `X₋: ℓ = (9/7, −2/7), 3: 6/7, 3̄: 1/7` is anomaly-free `(0,0,0)` and not vector-like (`tr(Γ_u Y⁴)/2 = −1728/2401 ≠ 0`). The anomaly-free set is a cubic variety with non-vector-like rational points (parametrised by rational points of `a² + 3b² = 4`).
* **Global quotient (PROVED / EXACT_FINITE).** All sectors are weak doublets. With the colour centre `Z₃` (lepton plane: triality 0; `P₃`, `P₃̄`: conjugate trialities, `J₀P₃J₀ = P₃̄`) and charges `3(B−L) ∈ {±3, +1, −1}`, the kernel of `Z₃ × Z₂ × U(1)_{B−L}` is **`Z₆`**; for `U(1)_C` it is `Z₂`. So `(SU(3)×SU(2)×U(1)_{B−L})/Z₆` acts faithfully — the `Z₆` appears for **B−L**, not for hypercharge.
* **Conclusion.** Hypercharge is not derived beyond B−L. The exact remaining ambiguity: within the native span the anomaly forces B−L (if `Γ_u` is the chirality); in the full abelian commutant anomalies leave a cubic variety. Neither `a` nor `b` was inserted.

## T895 — fermion representation — NO_GO (PROVED, native unital categories)

`A ≅ C²_L ⊗ C²_R ⊗ (1 ⊕ 1 ⊕ 3 ⊕ 3̄)` over `C` with `u(1)_C` charge 1, `B−L = ∓1` on the lepton plane, `±1/3` on `3`/`3̄`; colour Casimir (inverse Killing) `= 4/9` on `W_O` and `0` on the lepton plane, matching `RootSystem A₂`: `C(ω₁)/C(θ) = 4/9`; weak Casimir `= 3/8` on all of `A`, matching `A₁`: `C(ω)/C(θ) = 3/8`; Weyl dimension of `(1,0)` is 3; colour singlets: 16 real dimensions; weak singlets: 0 (the `A₁` doublet has no zero weight). `J₀` exchanges `3 ↔ 3̄` and `L ↔ R`. The SM generation module `(2,1) ⊕ (1,2)`-type is not a `C⊗H`-unital module (T879.E), so it cannot be constructed natively. SU(3)³ and SU(2)³ anomalies vanish identically (vector-like colour per chirality, pseudoreal doublets).

## T896 — Higgs/Yukawa — NO_GO (PROVED, scoped)

If `D` is `C`-linear and invariant under the native gauge group, it commutes with `u(2) = span(L_{i_C}, L_{Im H})` and therefore with `L_{C⊗H} = u(2) ⊗_R C`; all weak inner fluctuations `Σ a[D,b]` vanish. Gauge-invariant `Γ_u`-odd `D` exist (`Hom_{C⊗H}(X₊,X₋) ≠ 0`) but generate no scalar doublet. A Higgs doublet needs a `D` that intertwines inequivalent weak modules — unavailable while all modules are doublets. There is no weak-singlet neutral channel, so no native Majorana `ν_R` channel. The W_Q + Y_C single-Higgs theorem stays conditional: its hypotheses are not derived.

## T897 — anomalies and BRST — PARTIAL

CE: `H¹,H²,H³ = 1,0,2` (exact, two builders). Anomaly polynomials computed exactly on the carrier (T894). `JetBicomplex(Q)` (n ≤ 3, gauge dim ≤ 8) was **not** extended: the 4D consistent anomaly of this spectrum is fixed by the symmetric cubic invariants, which are computed exactly and vanish for every nonabelian piece, so an `n=4` descent implementation would not change any conclusion; recorded `NOT_IMPLEMENTED` with this justification. No claim of anomaly cancellation for an SM spectrum is made (none exists natively).

## T898 — global spinor/Dirac structure — PROVED_UNDER_ASSUMPTIONS

The soldered bundle `R ⊕ Λ²_ε ⊕ T` exists on every oriented Riemannian 4-manifold (associated to the SO(4) frame bundle); by T879.A1 it is an irreducible `Cl(T)`-module bundle with globally defined chirality `ω₄ = −εα` — the canonical spin^h module `S ⊗_H S_ε` (no spin structure needed). Its Dirac operator is `d + d^*` restricted to `Ω⁰ ⊕ Ω²_ε ↔ Ω¹`. Local exact facts are certified (Clifford relations, `ω₄`); the global identification uses standard 4-manifold spin geometry and is not implemented (`SpinAtlas(Q)` is chart-local, dim ≤ 4, no `Λ²_ε` twisting). Global orientation remains necessary (T795 orientation loss persists). Crystallographic inversion lifts to `−1_V = α`, so orientation reversal acts as the chirality operator.

## T899 — generations — NO_GO for a forced three (PROVED_UNDER_ASSUMPTIONS)

The native index class of T898 is that of `d^* + d_ε : Ω¹ → Ω⁰ ⊕ Ω²_ε`, `ind = b₁ − b₀ − b₂^ε = −(χ ± σ)/2`: topology-dependent (−1 on S⁴), not three in general and not forced by CDT data. Session 31 NO_GOs (central idempotents, `μ₃`, regular multiplicity) and T870/T886 stand. Finite K₀: `K₀(Nuc A) = K₀(M₂(C)) = Z`, class of `A_left` = 2 (the regular multiplicity, not a family index). No native loop exists for a Laurent winding pairing; none was manufactured.

## T900 — spectral structure — EXACT_FINITE (finite part)

All finite spectra arising are rational: `ω₄, α, Γ_u, L_U ∈ {±1}`, `B−L ∈ {±1, ±1/3}`, Casimirs `4/9, 3/8, 0`. No number-field extension is needed (Galois data trivial). Heat/zeta data of the T898 operator are not computable with `DiagonalSpectrum(Q)` beyond its S² control; NOT_IMPLEMENTED.

## T901 / P4 — Dixon Clifford parity — PROVED / EXACT_FINITE

On the actual Dixon product (RationalOctonion/CD basis): `ω₄ = L_{e₄}L_{e₅}L_{e₆}L_{e₇} = α`, and `(U e)U = α(e)` for all 64 even basis elements, so **the Clifford chirality is inner in W (conjugation by U)**. `sp_d` = derivations fixing `H_O` (3); its graded lifts `1 ⊗ 1 ⊗ D` are derivations of the Dixon product on all 16384 pairs; their joint fixed space in `W` is exactly the 64-dimensional α-even subspace. `sp_d ⊂ su(3)_{e₁}` (α-even colour) but `sp_d ∩ su(3)_{e₄} = 0` and `C_{su(3)_{e₄}}(sp_d) = 0` (the α-odd obstruction survives); `C_{Der O}(sp_d) = 3`. `L_U` is a traceless involution commuting with `L_{i_C}, L_i, L_j`: the native Two-Tier chirality is weak-blind. No weak singlets in `W`. **Stronger P4 no-go:** the Two-Tier layer internalises the chirality operator but every chirality it supplies commutes with the weak action; no contradiction with Session 31 (no hypothesis changed).

## T902 — central extensions / higher structures — PROVED (negative)

`H²(g; R) = 0`: no nontrivial central extension of the native `g`; Lie-conformal (affine) levels correspond to invariant forms only. No native higher bracket is produced: `A` is alternative-free-nonassociative but its derivation and gauge algebras are ordinary Lie algebras (Jacobi verified). Kontsevich order-three weights and lambda-brackets have no native input; not used.

---

## Other paths (4% each)

* **P2 (CST+DA/O).** T879.A1 requires orientation + metric on V; causal order does not fix orientation (T795). Transfers: all algebraic theorems once `S_sol` is supplied; lost: the sign of `ω₄` (`−εα`). OPEN.
* **P3 (CFS+DA/O).** A CFS fundamental symmetry would play the role of `Γ`; T879.A3 shows a `J₀`-compatible gauge-commuting symmetry is `(2,2)`-isotypic. Supplied symmetries are not native. OPEN, with the A3 no-go applying.
* **P5 (CST+Two-Tier), P6 (CFS+Two-Tier).** The T901 results are foundation-independent (pure algebra of `W`); what fails to transfer is orientation (P5) and native symmetry selection (P6). OPEN.

## Swaps (8%)

No verdict changed. The new chirality `ω₄ = −εα` survives exactly where orientation survives: preserved by T796, T797/T798 (finite algebraic level), T799/T800 only with supplied orientation; lost through T795, T802, T809, T810 (as before). All T879/T880/T894–T897/T901 algebraic theorems are foundation-independent. The oscillating-crystallisation swap remains excluded. See `TASK879_PLUS_SWAP_MATRIX.json`.

## Crystallography (8%)

* **Crystal → derivation (PROVED / EXACT_FINITE).** Point operations enter as `R ⊕ det R ∈ SO(V)` lifted to automorphisms of `O_ε`. The inversion `−I₃` lifts to `−1_V = α = −εω₄`: **centrosymmetric classes contain the chirality operator**. No nontrivial proper rotation (`C₂, C₃, C₄`) or mirror lifts to an element commuting with `sp_d` (a rotation `R ⊕ 1` commutes with `Λ²_{−ε}` only if it is isoclinic, which for a non-identity crystallographic `R ⊕ det R` forces `R ⊕ det R = −1`).
* **Derivation → crystal (PROVED).** Requiring a point group to preserve the native chiral split `sp_d` restricts it to `{1, −1}` (`C_i` or `C_1`); requiring it to preserve `ω₄` excludes improper elements other than via the inversion's identification with `α`.
* No weak-breaking, hypercharge or generation mechanism arises from crystallography.

## Dependency summary

T879.A1 ← S30 T862 (soldered product, `H₋` lift), S31 T876.E (`α` automorphism). T879.A3 ← S31 T876.D. T879.E ← S31 T891 (H-free), T879.A2. T880.A ← S31 T876.B (nucleus, centre). T894 ← T880.A, S31 T877 (B−L), S31 T876.D (`Γ_u`). T901 ← S31 T878, T879.A1. Full graph: `TASK879_PLUS_PROOF_DEPENDENCIES.json`.
