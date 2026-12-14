# Session 58 — T1391–T1420 — mathematical results (P1 = CDT–DA/O only)

Input `45fef8cadcbee7d199d1646d0b445011f0732f0d`. Everything below is exact (rational or number-field arithmetic) and runs through Algebra → operation → MathTool → typed flow (`DAOModuleFlow`). **SM NOT_DERIVED · 0/36 · P1 OPEN · P2–P6 OPEN (unchanged).** No SM table, charge, Z3, flux or generation number is supplied anywhere.

Notation: carrier = native four-copy carrier `CDTGluedCarrier.Four` at (face, α); C = colour, J (J² = γ·1), Γ, D₀, h (invariant form), weak eᵢ, isotype projectors P_s (colour singlet), P_t (triplet), π₊, π₃, π₄; S = the Session 57 swap; k = h-skew part of Comm(C, J, Γ, D₀).

## 1. Exact scalar extensions and linear algebra over number fields (T1391, T1393)
- `ExactScalarExtension`: Q(√d) with squarefree d, square classes of rationals, field-checked embedding of `NumberField(Q)` elements.
- `NumberFieldMatrix(K)` (new builder, 142 → 143): arithmetic with field checks, rank, inverse, kernel, solve, determinant, Weil restriction to Q (verified: restriction is a ring homomorphism on the tested inputs), intertwiner systems/spanning sets and dimensions, block assembly.

## 2. Type-dependent bridge field (T1394, T1396, T1397)
**Proposition.** On every admissible carrier, L_σ = Q(√−γ_σ) with class(−γ_σ) = 3 on types 2, 3 and 2 on types 1, 4 (face 5: γ = −12; face 4: γ_s = −12, γ_t = −16/3; face 16: γ = −18). L_σ ≠ K = Q(√γ) (the native centre field) and √−1 ∉ L_σ. *PROVEN_AND_IMPLEMENTED; L_σ is ADJOINED, not native.*

**Over L.** Ĵ = J/√−γ satisfies Ĵ² = −1, commutes with C, Γ, D₀, the weak and k, is h-skew and has irrational entries. Bridge M₊ (16) → M_D (16):

| space | dim |
|---|---|
| Q-linear X with X J₊ = J_D X | 0 (rational NO_GO stands) |
| L-linear X with X Ĵ₊ = J_D X | 128 |
| … also intertwining the colour Killing Casimirs | 80, with an invertible witness |

The colour bases on the two sides have **different structure constants**, so generator-level equivariance needs a supplied Lie isomorphism ψ. Graph node 2: NO_GO → **CONDITIONAL** on two SUPPLIED premises (node 37 = L_σ, node 38 = ψ). *CONDITIONAL.*

## 3. Graded Clifford / spectral / real structure (T1398–T1402)
- Face 5 and face 16: (D₀, H₁, H₂, H₃) generate a 32-dimensional Clifford module over L with a 16-dimensional commutant (not regular). (D₀, Γ, h) with algebra ⟨1, Ĵ, e₁, e₂, e₃⟩ is an even triple: D₀ is h-self-adjoint, Γ is a grading, first order holds.
- Face 4 (mixed): D₀ is **not** h-self-adjoint; F_sa is 1-dimensional.
- Real structure: for U = Ĵ and U = ĴΓ, the order-zero condition fails 6 times and the first-order condition 9 times, so no KO dimension is satisfied. *NO_GO (scoped; linear Ĵ, weak in the algebra).*
- Chirality: rank Γ± = 16/16; the weak acts only on Γ = +1 (4 real-4 doublets); Γ = −1 has 12 + 4 (triplet + singlet). This is internal chirality only. **4D chirality is not established.**

## 4. Commutant chain and the rank jump (T1403, T1404) — main theorem of the session
**Theorem (rank-jump cause).** Let M = h⁻¹D₀ᵀhD₀ (D₀^† D₀ with D₀^† the h-adjoint) and ρ = γ_s/γ_t. Then:
1. (M − 1)(M − ρ)(M − 1/ρ) = 0, and M commutes with C, J, Γ.
2. Equal types (ρ = 1): M = 1, D₀ is h-self-adjoint, and k = su(2)_s ⊕ su(2)_t ⊕ u(1)² (dim 8, derived 6).
3. Mixed 2|3: ρ = 9/4 for every α (from the closed forms γ₂, γ₃). Only e₁ among the weak generators commutes with M.
4. Each explicit candidate sym(eᵢP), JP (P = P_s, P_t) is h-skew **iff** it commutes with M, and k = span of the h-skew candidates. Hence k = u(1)⁴ (abelian) exactly when the types differ.

Verified exactly on **all 216** admissible carriers by the Java scan (`carrier-scan-58`) and independently by the Python scan from raw generator dumps (`tools/session58/s58_domain_scan.py`). The chain is 96 > 64 > 32 > 16 everywhere. *PROVEN_COMPUTER_ASSISTED (216 carriers); mechanism exact.*

**Ray separation (new; F58-1).** On mixed carriers M acts by ρ = 9/4 on P_s π₃ and by 1 on P_s π₄. S is not an h-isometry (SᵀhS ≠ h) and does not commute with M. The two right-neutral rays are therefore natively **inequivalent** there. Session 57's S-pair NO_GO holds only on equal-type carriers. But mixed carriers have abelian k (no weak su(2) in the compact commutant) and dim F_sa = 1 (no Higgs doublet). This is therefore **not** a hypercharge selection and has no SM consequence.

## 5. Representation and invariant theory (T1405, T1406, T1408, T1412)
- `MatrixLieAlgebra`:
  - representation checks, intertwiner spaces, isotypic decomposition (a trivial isotype gets End dimension d²), invariant bilinear forms and the associative envelope;
  - commutant centre: the double-commutant theorem when the envelope is semisimple (Dieudonné trace-form test); throws UNDEFINED otherwise.
- `RootSystem`: dominant conjugates with reducing-word length, Freudenthal multiplicities with Weyl invariance, character products, congruence classes (A₂: |P/Q| = 3).
- `PolynomialLieInvariants`: exact infinitesimal actions on Sym^d(V*), invariants by degree, product closure, orbit/stabiliser dimensions.
- Weak over the domain (T1406):
  - Equal types: dim 3, compact, faithful, two isotypes (16 trivial with End 256, 16 doublet with End 64). The orbit identity holds with K ∈ k.
  - Mixed types: K ∉ k, so the Session 57 uniqueness theorem does **not** extend (F58-3).

## 6. Gauge algebra, global form, anomalies (T1407, T1409, T1410)
- **Gauge algebra.** g_A = colour + weak + span(T3R, B−L): dim 13, compact (certificate with h), centre 2, derived 11, Q-simple ideals of dims 8 and 3. Its centraliser on the carrier has dim 12.
- **Block charges** (rank, triality, duality, Γ, q_T3R, q_BL):

  | rank | triality | duality | Γ | q_T3R | q_BL |
  |---|---|---|---|---|---|
  | 4 | 0 | 1 | +1 | 0 | −1 |
  | 2 | 0 | 0 | −1 | +1 | −1 |
  | 2 | 0 | 0 | −1 | −1 | −1 |
  | 12 | 1 | 1 | +1 | 0 | 1/3 |
  | 6 | 1 | 0 | −1 | +1 | 1/3 |
  | 6 | 1 | 0 | −1 | −1 | 1/3 |

- **Global form.** The kernel of SU(3) × SU(2) × T² on the carrier has order 6. It also has order 6 for each right-neutral ray Y = T3R ± B−L. *CONDITIONAL on choosing the ray.*
- **Anomalies.** All 1183 anomaly components computed from block characters agree with the operator tensor Tr(ΓJX{Y, Z}). The whole (T3R, B−L) plane is anomaly-free, gravitational anomalies vanish, Witten parity is even (4 doublets), and anomaly cancellation selects no ray. *PROVEN_AND_IMPLEMENTED.*

## 7. S-odd search, Higgs, B−L, Yukawa (T1411, T1413–T1415)
- **S-odd search.** Equal types: 9 candidates, all S-even, so no S-odd datum. The candidates are M, the colour Casimir, the weak Casimir, k, the isotype projectors with JP, F_sa, Γ, the S-average of D₀, and h acted on by congruence SᵀhS. Signatures of sym(hD₀) on the two ray blocks are equal (2, 2). *NO_GO (scoped).*
- **Higgs.** g = ⟨e₁, e₂, e₃, T3R⟩ acts on F_sa (dim 4, Clifford, q = diag(1, 12, 1, 12) on face 5 and diag(1, 18, 1, 18) on face 16).
  - The Hilbert function of invariants is 1, 0, 1, 0, 1, generated by q.
  - The D₀ orbit has dim 3 and equals the q-sphere, with stabiliser span(e₁ + T3R).
  - B−L acts trivially (an extra unbroken U(1)_{B−L}).
  - *CONDITIONAL (truncated potential).*
- **B−L / Majorana.** h-self-adjoint operators commuting with colour and weak form a 16-dim space, of which 6 change B−L. All 6 are Γ-even and supported on P_s (Majorana-type). They are allowed by the symmetries, but no native datum selects one, and F_sa preserves B−L. *NO_GO (scoped).*
- **Yukawa.** Dirac-type couplings compatible with C and J form a 16-dim space with Y_w = 0. D₀² is scalar, and n_f = 1 (0 CP phases, 0 mixing angles). *NO_GO (scoped).*

## 8. DGA / CE and non-abelian antifield jet BV (T1416–T1418)
`ExactGradedComplex` builds exact sparse complexes (d² = 0 checked, Betti numbers, representatives). `LocalBRSTCohomology` antifield mode derives s_BV from the master action with k_ab = −Tr(X_aX_b); (S, S) = 0 is checked via Euler–Lagrange derivatives. P1 sectors at face 5, α = 3/4 (H^{1,n}_w(s_BV|d), N even):

| sector | n | w | dim g | dim V | H | time |
|---|---|---|---|---|---|---|
| u(1)_{B−L} | 2 | 0 | 1 | 6 | 1 | 2 s |
| weak su(2) | 2 | 0 | 3 | 66 | 1 | 2 s |
| colour su(3) | 2 | 0 | 8 | 776 | 1 | 386 s |
| span(T3R, B−L) | 2 | 0 | 2 | 26 | 3 | <1 s |
| **g_A** | 2 | 0 | 13 | 2886 | **5** | 303 s |
| span(T3R, B−L) | 2 | 2 | 2 | 436 | 0 | 2 s |
| u(1)_{B−L} | 4 | 0 | 1 | 104 | 3 | 2 s |
| span(T3R, B−L) | 4 | 0 | 2 | 850 | 22 | 2 s |
| weak su(2) | 4 | 0 | 3 | 3288 | 0 | 57 s |

The g_A value 5 = 3 + 1 + 1 is additive over the factors. The CE Betti numbers of g_A are [1,2,1,2,4,3,3,3,3,4,2,1,2,1], exactly the Künneth product (1+t³)(1+t⁵)·(1+t³)·(1+t)². In Python the same check is done independently for su(2), su(2)⊕u(1) and su(2)². *Bounded sectors PROVEN_COMPUTER_ASSISTED; all weights OPEN.*

## 9. Equivariant index (T1419)
`EquivariantFiniteIndex.chiralIndexCertificate` is the finite McKean–Singer certificate with group characters. On the carrier, D₀ is invertible (16|16, index 0), and the native involutions commuting with D₀ and Γ generate a Klein 4-group with no element of order 3. Every index character equals the supertrace (0). *BLOCKED_WITH_EXACT_REASON: no native order-3 datum (none supplied).*

## 10. P1 graph 58 (T1420)
45 nodes, 82 edges, acyclic, longest chain 16.

| status | count |
|---|---|
| derived | 14 |
| conditional | 15 |
| supplied | 2 |
| NO_GO (scoped) | 8 |
| blocked/open | 6 |

- Cut 6; 29 unresolved ancestors of the 4D action (7 of them NO_GO).
- Largest non-derived descendant set: node 37 (L_σ supplied, 27 descendants).
- New nodes 37–44: L_σ (supplied), ψ (supplied), rank-jump classification (derived), charge lattice (conditional), S-odd (NO_GO), B−L (NO_GO), bounded BV (derived), order-3 index (blocked).
- **SM NOT_DERIVED.**
