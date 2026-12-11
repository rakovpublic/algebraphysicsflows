# Campaign 34 (user Session 40): non-associative representations, KO spectral data, local BRST cohomology, twisted simplicial Dirac

**Status: PARTIAL, scoped. SM: NOT_DERIVED. P1–P6: OPEN.** The campaign adds exact, native mathematics for four packages and a crystallographic share. Each package has a real carrier, registered operations that run through `MathTool` and typed `AlgebraFlow`, exact Maven tests and independent Python `Fraction` controls. Nothing in this campaign selects a gauge group, a fermion content or a Dirac operator.

- **Input:** `77ff4c7cd51aafe487bd71afda56194c460157ed` (branch `ccdr-derivation-audit`, parent `b6b8de2`; tree equal to the delivered Session 39 audit).
- **Delta:** +8 builders, +159 operations. The runtime catalog is now **142 builders / 3,587 operations** (it was 134 / 3,428 at the input).
- **Architecture:** unchanged: mathematical class → `ConcreteAlgebra` builder in `ConcreteMathematics` → `MathTool` → typed `AlgebraFlow`. There is no second engine, registry or MathTool, and no new dependency. The code is Java 8 source.
- **New packages:** `mathematics.representation` (sparse algebras, bimodules, matrix Lie algebras, Clifford ideals, Dirac moduli, finite groups) and `mathematics.topology` (twisted Kähler–Dirac). `mathematics.geometry` gains `LocalBRSTCohomology`.
- **Failure semantics:** `MathFailure.invalid` = malformed input. `MathFailure.undefined` = mathematically undefined, or refused (for example a non-cocycle twist, a non-ideal quotient, or a sector beyond the jet bound). `IMPLEMENTATION_FAILURE` = a declared resource bound was hit (sector size, Norton dimension, group order).

## 1. Status matrix

| Package | Carrier / builder (ops) | Computed exactly | Status |
|---|---|---|---|
| A. Non-associative algebras | `NAAlgebra(Q)` / `NonAssociativeStructureAlgebra` (34) | Identity checks on all basis tuples, with violating tuples. Associator counts and spans. Left, middle and right nuclei, nucleus and centres. Derivations (n ≤ 64), automorphism tests, ideals, quotients, tensor/opposite/commutator/Jordan constructions. Native O, Dixon (64) and Two-Tier (128) tables. | PROVEN_EXACT_FINITE for the listed tables |
| A. Bimodules | `NABimodule(Q)` / `NonAssociativeBimoduleAlgebra` (23) | Eilenberg bimodules (split null extension in a variety). Module laws with violating tuples, intertwiners and commutants, isomorphism certificates, submodules/quotients, annihilators, twists, multiplication algebras. Norton irreducibility (dim ≤ 40), with a Dickson-semisimple division-commutant fallback. | PROVEN_EXACT_FINITE; regular Dixon bimodule irreducibility OPEN (dim 64 > 40) |
| A. Lie / compact data | `MatrixLie(Q)` / `MatrixLieRepresentationAlgebra` (17) | Closure, Killing/trace forms and compactness certificates (metric positive definite, skew basis, negative trace form). Centre and derived algebra. Q-simple ideals by centroid, Casimir spectra by exact factorisation, stabilisers. | PROVEN_EXACT_FINITE |
| B. Clifford spinors | `CliffordMinimalIdeal(Q)` / `CliffordSpinorModuleAlgebra` (14) | Primitive idempotents, minimal left ideals, gamma matrices on S, certified R/C/H commutant, split centres, for all p+q ≤ 7. | PROVEN_EXACT_FINITE (reproduces the ABS table; checked p+q ≤ 6 and three n = 7 signatures in tests) |
| B. Finite Dirac moduli | `FiniteDiracModuli(Q(i))` / `FiniteDiracModuliAlgebra` (17) | The complete real solution space of Hermitian D for supplied (A, J = UK, γ): JD = ε′DJ, Dγ = −γD and the full first-order condition. Order zero, ε and ε″ are computed. Compatible KO dimensions. Native Dixon-nucleus data. | PROVEN_EXACT_FINITE for supplied data; selection of D OPEN |
| C. Local BRST cohomology | `LocalBRSTComplex(Q)` / `LocalBRSTCohomologyAlgebra` (15) | H^{g,p}_w(s\|d) and H(s) on x-independent jet polynomials (n ≤ 4), by weight and direction-multidegree sectors. Sectors are exact direct summands; a sector beyond the jet bound is refused. Chevalley–Eilenberg. Abelian anomaly candidates C(dA)^{n/2}. | PROVEN_EXACT_FINITE per sector; full 4D su(2) H^{1,4} OPEN (sector > 60,000) |
| D. Twisted simplicial Dirac | `TwistedKahlerDirac(Q)` / `TwistedKahlerDiracAlgebra` (22) | D = δ_ρ + δ_ρ* on all cochains for a Z/2 cocycle ρ, with supplied weights. Twisted Betti numbers, kernel and index, self-adjointness, Laplacian blocks. H¹(Z/2) bases. Barycentric refinement with last-vertex pullback checks. Arf counts. | PROVEN_EXACT_FINITE; spin structures from triangulations OPEN |
| Crystallographic share | `FiniteMatrixGroup(Q)` / `FiniteTensorInvariantAlgebra` (17) | Tensor, symmetric, exterior and elasticity invariants, each with an independent Molien character count. O_h, D_4h, D_2h. Signed-permutation Aut(O) with the φ 3-form. | PROVEN_EXACT_FINITE |

## 2. Main exact results (all asserted in tests)

**Package A (P1/P3 DA/O and P4–P6 Two-Tier carriers).**
- O(Q): alternative, not associative. 168 nonzero basis associators, associator span 7. All nuclei and centres have dimension 1. Der(O) has dimension 14; Der ∩ so(8) is compact with one simple ideal of dimension 14, labelled g2. Casimir spectrum on O: {0:1, 1/2:7}.
- The stabiliser of e1 in Der(O) has dimension 8, Casimir spectrum {0:2, 4/9:6} and commutant 6 on O.
- The regular O-bimodule is an alternative bimodule but not an associative one (first violation at basis tuple (1,2,12)). It has left-defect rank 21, commutant 1, multiplication algebra of dimension 64 = End(O), and it is Norton-irreducible.
- Dixon (64): not alternative and not flexible. Associator span 56. Nucleus 8 (= Q(i)⊗H), centre 2. Der has dimension 34.
- Der ∩ so(64) for the Dixon table has dimension 17. It is compact with zero centre and splits into simple ideals of dimension 3 and 14. Their Casimir spectra are {0:16, 1:48} and {0:8, 1/2:56}.
- Two-Tier (128): associator span 112, not left-alternative, nucleus 16.
- The O commutator algebra is not Lie: Jacobi fails, with a witness.
- Probe-only facts, not in the Maven suite because of run time: the Dixon regular-bimodule commutant is 16 (about 90 s), and the Two-Tier regular-bimodule commutant is 2.

**Package B.**
- Cl(p,q) minimal ideals match the (p−q) mod 8 table. Examples: Cl(1,3) gives H with dim S = 8; Cl(3,1) gives R with dim S = 4; Cl(0,7) splits as R+R with dim S = 8; Cl(7,0) gives C with dim S = 16.
- The Cl(1,3) spinor module viewed as a bimodule is irreducible with End = H. Norton has no split factor here, so this is certified by Dickson semisimplicity plus the division commutant.
- Native Dixon nucleus data: H = Q(i)⊗H⊗O (N = 32), A = left multiplication by Q(i)⊗H, J = Dixon conjugation. Order zero holds and ε = +1. The solution space has dimension 228 for ε′ = +1 (KO 7) and 220 for ε′ = −1 (KO 1), and 228 + 220 = 448 = 7k² with k = 8.

**Package C.**
- su(2) Chevalley–Eilenberg cohomology is (1,0,0,1).
- 2D u(1): H^{1,2} = H^{0,1} = H^{0,0} = H^{1,0} = 1.
- 2D su(2): H^{1,2} = H^{2,1} = H^{0,0} = 1. For non-abelian su(2), C dA is not a cocycle.
- 4D u(1): H^{1,4}_0 = 21 (V = 1442, Z = 1087, B = 1066) and H^{0,4}_0 = 20. In the torus-invariant summand, H^{1,4} = 3 and H^{0,4} = 2. C dA dA is a nontrivial class.
- 4D su(2), torus-invariant summand: H^{1,4}_0 = 0, i.e. no consistent anomaly. This is consistent with d_abc = 0 for su(2); it is not a statement about any matter content.

**Package D.**

| Complex | Trivial ρ (Betti, ker D) | Nontrivial ρ (Betti, ker D) |
|---|---|---|
| Circle | (1,1), 2 | (0,0), 0 |
| Torus | (1,2,1), 4 | (0,0,0), 0 for both H¹ twists |
| RP² | (1,0,0), index 1 | (0,0,1), index 1 |

- Barycentric refinement (RP²: 31/90/60 simplices) preserves the twisted cohomology through a chain-map pullback.
- Arf counts for g = 1…4: (3,1), (10,6), (36,28), (136,120).

**Crystallographic share.**

| Group | Order | S² | S³ | S⁴ | Elasticity |
|---|---|---|---|---|---|
| O_h | 48 | 1 | 0 | 2 | 3 |
| D_4h | 16 | 2 | 0 | 4 | 6 |
| D_2h | 8 | 3 | 0 | 6 | 9 |

- The signed-permutation automorphism group of the native O table has order 1344. Λ³ invariants: 1, spanned by φ.
- S⁴ invariants of that group: 2. So the finite subgroup does **not** reproduce the G2 invariant ring (counterexample).

## 3. Tests and controls

- Maven: six new classes with 26 methods: `Campaign34NativeFlowExactTest` (every new registration through AlgebraFlow, plus cross-builder chains), `Campaign34NonAssociativeExactTest`, `Campaign34SpectralKOExactTest`, `Campaign34BRSTExactTest` and `Campaign34GeometryInvariantExactTest`, together with `Campaign34NativeTestSupport`, which is wired into `AdvancedNativeTestSupport` so that `ConcreteAlgebrasTest` exercises all 159 operations. Targeted run: 26/26 pass.
- Python: `tools/test_campaign34_independent.py`, 14 tests, all pass. The controls are independent of the Java code:
  - Cayley–Dickson octonions (168 associators, Der = 14, |Aut_signed| = 1344).
  - Clifford centres and volume squares.
  - The Dirac toy problem.
  - An independent abelian jet algebra (2D sectors; 4D N = 0: (104, 3) and (41, 2)).
  - Twisted Betti numbers.
  - Molien series and the S²(S²V) character formula.
- Full Maven and Python outcomes are recorded in the delivery verification file, not here.

## 4. Six paths (map only; no physics derived)

| Path | What this campaign adds |
|---|---|
| P1 CDT–DA/O | Twisted Kähler–Dirac on triangulations with refinement checks; O bimodules, g2/su(3) Casimir data. |
| P2 CST–DA/O | Local BRST sector machinery and O representation data are foundation-independent inputs; no causal-set construction. |
| P3 CFS–DA/O | Finite Dirac moduli with KO signs for supplied (A, J); O module commutants. |
| P4 CDT–Two-Tier | Dixon/Two-Tier nuclei and derivations; Dixon-nucleus Dirac spaces 228/220; twisted simplicial Dirac. |
| P5 CST–Two-Tier | Two-Tier structure data only. |
| P6 CFS–Two-Tier | Dixon-nucleus finite Dirac spaces (KO 7 / KO 1) as candidate finite geometries; no selection. |

The 22 directed transfer verdicts and all earlier no-go results are unchanged: no file under `docs/audit` was modified.

## 5. Blockers (next)

1. Selecting D in the 228/220-dimensional Dixon-nucleus spaces needs a native principle. A spectral action or another selection is not derived.
2. Regular Dixon bimodule irreducibility (dim 64 > Norton limit 40) and its commutant decomposition (dim 16).
3. Full 4D non-abelian local BRST cohomology beyond the torus-invariant summand (sector > 60,000; this needs Lorentz-covariant reduction or sparse modular rank with exact lifting).
4. Combinatorial spin structures on triangulations (Kuperberg / Cimasoni–Reshetikhin) to replace the Z/2-twisted Kähler–Dirac stand-in.

## 6. Non-claims

- Bounds are part of the semantics.
- Passing tests do not prove the laws in general.
- A named compact type is a labelled candidate, not a gauge selection.
- The Arf/spin-structure identification is cited (Johnson), not computed.
- No continuum limit is claimed for refinements.
- No human review or formal verification has been done.
