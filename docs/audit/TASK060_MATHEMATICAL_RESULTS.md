# Task 060 — repaired certificates and continued CCDR derivation research

## Executive finding

The Task060 closure code contained the reported null-entry and vectorisation defects **and an additional mathematical fixed-space error**. After repair, the actual compact action on the left-nuclear multiplication space has positive-word generated algebra dimension **18**, centralizer **24**, bicommutant **19**, and joint fixed space **4**, not 10. Adjoining the identity yields dimension 19 and bicommutant equality. The nonunital inequality is a correct mathematical result, not a failed certificate.

New work also gives a mixed derivation/product-compatible-action colour obstruction, exact spectral-compatibility intersections, a graded complex octonion double, a strict nonuniform CFS descent, a new 20-point CFS competitor, a self-adjoint conditional finite spectral model with actual inner fluctuations, and a sharp anisotropic box-completion theorem. **The physical Standard Model remains underived in every path.**

All P4/P5 statements below concern explicitly stated finite mathematical objects. P5 means the stated proof is accompanied by a separate exact implementation/derivation, not peer review or proof-assistant certification. Physical identifications remain P0/P2. Independent verification is `tools/test_task060_independent.py`; execution evidence is `docs/audit/evidence/task060/verification-summary.json` and the saved Maven/Python logs.

## A. Repository and source audit

- Live input and unchanged final committed HEAD: `ce5d8c07d8424c99d5d0c3b4a515fa3fe33e30d3`, parent `707edfc11f9594d3df49e6bd2d7ea6f608327234`, branch `ccdr-derivation-audit`. Local changes are deliberately uncommitted; no push/merge/reset/history alteration.
- `ce5d8c0` changes three files relative to its parent: `TwoTierAssociatorOperatorAlgebra.java` (+158 lines), `TASK060_RECONCILIATION.md`, `TASK060_WORKLOG.md`. The branch had not advanced at initial reconciliation. Full diffs, final changed-file inventory and final remote check are preserved in the evidence/deliverable manifest.
- Task058/059 algebra classifications and the original Task060 nucleus/Clifford results are **inputs**, not new discoveries. Current source takes precedence over stale root progress files and Task059 status records.
- Java was provisioned but absent from PATH. Setting `JAVA_HOME=/tmp/ccdr-java-toolchain/jdk` and prepending its bin plus `/tmp/ccdr-java-toolchain/maven/bin` verifies Temurin **17.0.21.1** and Maven **3.9.11**. Compilation target stays Java 8; no Java 8 runtime claim.
- The workspace filesystem made repeated source opens slow. Final verification uses a fast local snapshot with a byte-for-byte manifest comparison against the delivered source. It is the same native Maven project, not an alternative implementation. Actual command paths and exit statuses are in the verification JSON. No manual `javac` was used.

### Corrected defects and test defects

1. `kron()` skipped zero blocks in an uninitialized array; every output entry is now initialized to `Rational.ZERO`.
2. The Kronecker equations used column-major vectorisation while reconstruction used row-major. One row-major convention now governs every equation.
3. `16 - rank(D↦D|N)` was labelled the joint fixed dimension. The rank of an **operator span** is not the rank of the stacked operators. An actual joint-kernel projector replaces this inference.
4. The old action certificate used only generators and quadratic words. It now uses stabilized associative closure.
5. The original bicommutant membership loop mutated its reference span. The replacement checks exact inclusion by commutators and then equality by dimension, with independent membership tests in the regression suite.
6. Dimensionless empty centralizer inputs formerly returned fictitious zero dimensions; they now fail explicitly. A nonempty list containing a zero matrix correctly gives `[0,n²,1,0]`. Empty positive-word closure remains the empty algebra. Rectangular/mixed-size inputs fail explicitly.
7. An existing nuclear-composition test omitted the native multiplication sign, so `L_i²=-I` was compared with `+I`. The signed expected product is repaired; all nuclear associativity signs and arbitrary rational module combinations are now checked.
8. `ProbeTask060Test` is no longer print-only. It asserts closure, both centralizers, the unital distinction and fixed projector, and exports only native generator matrices for the independent oracle.
9. New binary-flow tests initially used A×B→B dispatch for A×B→C operations. They were corrected to the existing `performAlgebraUnsafe` typed dispatch and the registered `CCDRFinitePath.`-qualified names; no registry/flow architecture was added. A clean smoke rebuild was necessary to avoid preserved-timestamp stale test classes.

All 17 newly exposed native operations belong to the existing three builders; the runtime catalog is **2085 operations / 83 owners**. The input manifest still described2053 operations:15 previously committed Task060 registrations were also missing from that manifest. Consequently the manifest/coverage delta is32, comprising those15 reconciled operations plus17 new ones; it is not a claim of32 new mathematical operations. `ConcreteAlgebra`, `ConcreteMathematics`, `MathTool`, operation interfaces and thin `DAOModuleFlow`/`TwoTierFlow` are retained. Generic matrix helpers reuse the existing exact rational/matrix solver and are utilities, not a new carrier or engine.

### Completed verification

Final native **clean verify: BUILD SUCCESS, 1376 tests in 172 suites, zero failures/errors/skips**, runtime 17:52 min. All78 Python tests pass, including seven independent Task060 tests with the stronger CFS witness. All104 reference fixtures, runtime catalog2085/83, coverage2575/112/9 and whitespace checks pass. The final native source, test, pom and tool snapshot matches all601 delivered files. Earlier failed development runs and the superseded interrupted run are retained and are not counted as successes. See the verification JSON for exact commands, UTC times, suite counts and logs.

### Remaining technical risks

Generic centralizer helpers form dense Kronecker equations and are intended for the small restricted modules tested here; no tractable generic128-dimensional full operator closure is claimed. Existing platform-encoding/bootstrap and Log4j implementation warnings are not repaired by this mathematical task. Runtime Java8 compatibility, continuum numerical conditioning and any physical dynamics are not established by Java8-target bytecode. There was no successful untouched-live baseline run in this session; completed final runs and development failures are recorded separately.

## B1. Closure, centralizers and fixed space — corrected/reproduced/new

### Definitions and equations

For G⊂End_Q(V), let A_+(G) be the span of all **positive-length words**, C(G) its commutant and C²(G)=C(C(G)). No identity is adjoined to A_+ by definition. For row-major `v(X)[rn+c]=X_rc`,

```
(GX)_rc = sum_k G_rk X_kc  => v(GX)=(G⊗I)v(X),
(XG)_rc = sum_k X_rk G_kc  => v(XG)=(I⊗G^T)v(X).
```

Both follow by comparing the coefficient of X_kl at index kn+l. The equations `(G⊗I-I⊗G^T)v(X)=0` are solved over Q. Since `[X,AB]=[X,A]B+A[X,B]`, commuting with G is equivalent to commuting with every generated word and therefore the full generated algebra. Iteratively queuing every new independent product terminates within dim End(V); stability under multiplication by each queued basis element establishes associative closure. Tests independently verify all basis-by-basis products in both orders.

### Exact result and independent proof

On the actual 16-dimensional nuclear multiplication space N_L, the compact derivation action has operator-image dimension 6. The unit argument and the native multiplication table identify

`N_L = Q(i) ⊗ H(Q) ⊗ Q[C2] ≅ M2(Q(i)) ⊕ M2(Q(i))`.

Here the fold generator u=e_64 squares to 1 and commutes with N_L, but is **not central in the full 128-dimensional algebra**. Its idempotents `(1±u)/2` belong to the nuclear subalgebra, not the full centre. Derivations preserve the nucleus and fix its separable centre. Their compact restriction exhausts the two su(2) adjoint actions (the native rank is 6). Thus after real extension,

`N_L ≅ R^4_trivial ⊕ (R^3⊗R^2) ⊕ (R^3⊗R^2)`.

Each R² factor records real/imaginary multiplicity. Consequently

```
A_+ ≅ 0_(R4) ⊕ M3(R) ⊕ M3(R),                 dim 18,
C(A_+) ≅ M4(R) ⊕ M2(R) ⊕ M2(R),               dim 24,
C²(A_+) ≅ R I_(R4) ⊕ M3(R) ⊕ M3(R),           dim 19.
```

The fixed projector P0 has rank 4, P0*=P0=P0², and is killed on both sides by every generator. `C²(A_+)=A_+⊕Q P0=A_++Q I`. The nonunital certificate is `[18,24,19,0]`; for G∪{I} it is `[19,24,19,1]`. The corrected older action row is `[26,13,16,1,6,4,18,24]`.

**Grades:** P5 for these finite dimensions/inclusions and fixed-space statement: explicit decomposition proof, native rational computations, independent entrywise Java equations, and a separate Fraction right-word closure/centralizer implementation on exported native generators. The 18 and 24 values are **reproduced**, not new classifications; 19, the nonunital explanation and fixed dimension 4 correct/extend the previously unsupported certificate.

**Scope:** the representation is the derivation action on the space of nuclear multiplications, not a physical fermion representation. It cannot be read as a generation count.

**Tests/source:** `AssociativeClosureExactTest` (10), `ProbeTask060Test` (3), updated `TwoTierModuleEndomorphismExactTest` (9); `TwoTierAssociatorOperatorAlgebra`, registered compact-action operations and `TwoTierFlow`. Analytic small tests include identity, zero, nonsymmetric nilpotent, noncommuting full M2, reducible diagonal/projection, cubic-word closure, and a unital triangular algebra with bicommutant strictly larger. Thus equality is never assumed merely from finite dimensionality or unitality.

## B2. Product-compatible mixed actions and their scoped colour obstruction — new

For a unital possibly nonassociative algebra, the identity

`T(xy)=(Tx)y`

implies `T=L_a`, a=T(1), and `a(xy)=(ax)y`, so a lies in the left nucleus. Conversely that nuclear identity suffices. The alternative identity `T(xy)=x(Ty)` gives T=R_a with a in the right nucleus. Satisfying both gives a central multiplication. These are explicit conventions, not unnamed ordinary module morphisms.

Composition closure of the left class follows from its defining identity, and `[D,L_a]=L_{D(a)}` for an ordinary derivation D follows directly from Leibniz. A product-compatible left multiplication which is a derivation must annihilate the unit; hence a=0. For this native algebra the compact mixed sum therefore has

`k = Der_skew(A) + L(N_L)_skew`, `dim k=13+8=21`,

with compact nuclear class invariant under the derivation action. The new exact certificate is `[13,8,0,1,21]`.

**Scoped no-go theorem (P4).** No su(3) embeds in this mixed Lie algebra, or in its unrestricted `Der(A)+L(N_L)` analogue. Projection to Der(A) annihilates any homomorphism from simple su(3), by the established four-small-ideal obstruction. Its image must then lie in the nuclear multiplication ideal. But that ideal is `gl2(C)⊕gl2(C)` as a real Lie algebra: each simple derived summand has dimension 6, and the centre is abelian. Every component of a map from simple dimension-8 su(3) is again zero. Thus adding product-compatible left actions to ordinary derivations does not repair colour.

The native left/right/two-sided nuclear spaces coincide here (dimension 16, established input). For a in that full nucleus, `ad_a=L_a-R_a` is a derivation: expanding the Leibniz defect uses only the three nuclear associativity identities. Therefore `R_a=L_a-ad_a` already lies in `Der(A)+L(N_L)`. The same obstruction covers adding **both** product-compatible sides under these hypotheses. It does not exclude arbitrary non-nuclear, tensor-stabilizing, covariant or larger multiplication-algebra actions.

Do not confuse this adjoint action on N_L with the action of L(N_L) on the full carrier. After complexification each fold-eigenspace of the full carrier has dimension 32 over C and contains 16 fundamental doublets of the corresponding SU(2) factor of U(2)×U(2). Relative to just one factor the other sector is singlet. This follows from the left regular M2(C) module and the eight octonion multiplicities; it is a conditional multiplicity statement, **not observed matter/generations**. A diagonal SU(2) gives a different doublet/singlet allocation. No physical factor or chiral spectrum is selected, and colour remains absent from the proved mixed class.

**Independent check/tests:** native coefficient invariance, unit argument, independent nuclear axes/Fano product oracle, prior verified ideal structure; `TwoTierMixedModuleSpectralExactTest` and the rational-combination/nuclear-composition tests. Grade P3 for the new native mixed certificate, P4 for the extension/no-go proof; no independent full 128-dimensional derivation reclassification is claimed.

## B3. Complex, grading and fixed-Dirac compatibility — new

For X in the entire eight-dimensional compact-left coefficient space, solve the full linear systems `[X,T]=0`, rather than filtering a chosen basis. For central complex i, the legacy grading Γ, fixed D and the antilinear spectral real structure J_F, respectively, the nullities are

`[8, 8, 4, 4]`, with simultaneous nullity **3**.

The certificate is `[8,8,8,4,4,3]`: total dimension, four individual nullities, joint nullity. The signed-permutation equations are evaluated in O(n² times coefficient dimension) directly from native matrices. A separate Fraction implementation derives nuclei, compact axes and all four target permutations and reproduces the same row. **P5 for this finite linear result.**

A central linear complex structure is not the antilinear real structure. Also `[X,D]=0` is a symmetry of a **fixed Dirac background**, not a necessary condition on the whole gauge group when D transforms with inner fluctuations. This calculation alone is not a general spectral-gauge no-go. Source: `compactLeftSpectralCompatibilityCertificate`; native registered operation and `TwoTierMixedModuleSpectralExactTest`.

## B4. Opposite-volume octonion doubling and central complexification — new

The original real O module has L_iL_j+L_jL_i=-2δ_ij, ω=L_1…L_7=-I, scalar commutant and no anticommuting grading; these are established inputs. Calling this ungraded odd-Clifford module a Weyl module is corrected in source documentation.

Define on O⊕O,

`G_i=diag(L_i,-L_i)`, `Γ=[[0,I],[I,0]]`.

Then `{G_i,G_j}=-2δ_ij I`, `{Γ,G_i}=0`, Γ²=I and `ω=diag(-I,+I)`. Its commutant is R⊕R, so the 16-real-dimensional opposite-volume double still has no commuting real complex structure. By contrast same-volume doubling admits multiplicity complex structures but still cannot admit an anticommuting grading, because its volume stays -I.

Central complexification, represented by repeating each coordinate as real/imaginary, gives dimension 32 over R with

`J_C=[[0,-1],[1,0]]` on each coordinate pair, `J_C²=-I`, `[J_C,G_i]=[J_C,Γ]=0`.

Complex conjugation K is antilinear relative to J_C, satisfies K²=I, anticommutes with J_C, and commutes with the real Clifford and grading matrices. The exact certificate is `[32,0,0,0,16,16]`.

**Minimality within the stated module category (P4).** A real Cl(0,7) module is a sum of the two 8-dimensional volume-sign modules. An invertible anticommuting grading exchanges signs, forcing equal multiplicities a=b. A commuting J_C with square -I restricts to each multiplicity space; its existence over R requires a,b even. Hence the least nonzero real dimension admitting both is `8(2+2)=32`. This is not a universal minimum for every possible Clifford signature or physical spacetime spinor.

**Grades/verification:** P5 for the displayed lifted identities, checked by native matrices and an independent Fano-table implementation; P4 for minimality. Source: existing `OctonionSpinorModule`, `RationalOctonionAlgebra`, thin `DAOModuleFlow`; `OctonionGradedDoubleExactTest` (4). Neither Γ eigenspace is selected; this supplies algebraic grading, **not physical chirality, a Lorentzian spin bundle or a generation count**. All three DA/O foundations still need independent physical maps.

## B5. Nonuniform CFS descent — new, beyond the orbit-weight ansatz

Keep the prior 18 native Hermitian atoms at q=17/21, ε=14/15, in their existing order: six signed Pauli axes, then twelve cyclic shell atoms. Perturb their weights by w(t)=w+t d, with

`d=(1,1,1,2,3,-8, -1,2,-1,2,-1,-1,1,1,0,0,0,-2)`.

Both orbit sums of d vanish. Therefore volume, trace and determinant-depth moment remain fixed. The action, being quadratic in fixed-support weights, is **exactly**

```
S(t)=7081/42525 - (33853/1764)t²,
B(t)=1633738/893025 - (33853/882)t².
```

Every weight is nonnegative throughout `-1/270 ≤ t ≤ 1/720`. At every nonzero sufficiently small t both S and B decrease. Thus the previous 18-point witness is **not even a local minimum with respect to nonuniform weights at its own boundedness cap**. No previous report asserted that it was a global minimum; its role as a valid competitor remains intact.

Proof: for fixed support set K_ij=L(x_i,x_j) and H_ij=|x_ix_j|². Expanding w(t)^T K w(t) gives constant, `2d^TKw`, and `d^TKd`; the native and independent all-324-pair computations give linear coefficient zero and quadratic coefficient -33853/1764. The exact identity `B=2S+4D²` and invariant D give the second formula. Positive-weight inequalities yield the stated t interval. **P5 finite descent theorem.**

New `hermitianWeightJet` returns the exact coefficient table with rows S,B,V,T and columns t^0,t^1,t^2 for any fixed Hermitian support, including unequal traces/radii. Weight positivity and cap feasibility remain explicit obligations. `CFSNonuniformExtensionExactTest` checks both signs, an endpoint, actual reevaluation, unequal traces/radii and native typed dispatch.

## B6. Twenty-point unequal-radius CFS competitor — new

Let q=17/21, e=1851/2000. Use twelve existing shell atoms `a=1/2, v∈cyclic(0,±1/2,±q)`, each weight `e/12=617/8000`, together with eight cube atoms `a=1/2, v=(±1/3,±1/3,±1/3)`, each weight `149/16000`. Total volume and trace are one. The two radii differ and every atom is admissible: determinants are -q² and -1/12.

Literal all-400-pair evaluation gives

```
S = 3468082669/21168000000  ≈ 0.1638361049,
B = 1897461978989/1037232000000 ≈ 1.8293515616.
```

Both are strictly below the old 18-point witness. The 20-point support is not that 12/18-point family. It is representable through the existing general Pauli-table carrier; no special family/carrier/registry was added. **P5 for this exact competitor**, checked independently with Gaussian rational pair products.

### Continued cap minimization: a genuinely improved transition bound

The first e value above optimizes action near the old witness cap, not the threshold. Continuing within the same20-atom support gives the exact orbit averages

`S_cube=5/27`, `S_shell=1597/10584`, `S_cross=15457/63504`.

Therefore, for arbitrary shell mass e in [0,1],

```
S(e)=5/27+(3697/31752)e-(2393/15876)e²,
D(e)=1/12+(1009/1764)e,
B(e)=2S(e)+4D(e)²,
B'(e)=199/324+(29021/14406)e > 0.
```

These coefficients come from literal orbit-pair sums, not numerical interpolation. The positive root of `4786e²-3697e-588=0` is

`e*=(3697+sqrt(24924481))/9572 ≈0.9077979929`.

Here S(e*)=1/6, and S(e)<1/6 for e>e*. Thus this **fixed20-support family's** strict-improvement cap infimum is

`C20*=1/3+4[1/12+(1009/1764)e*]² ≈1.7857905666`.

It is an upper bound on the full-domain transition, not an exact full-domain transition. Rational e slightly above e* gives strict improvement. An explicitly native-tested rational witness is **e=227/250**, with twelve shell weights227/3000 and eight cube weights23/2000:

```
S=82671739/496125000 = 1/6 -15761/496125000,
B=86849579693/48620250000 ≈1.7862841037.
```

Both native all400-pair evaluation and the separate Gaussian-rational oracle verify these values. Since B<9/5 whereas the older `(1168+360√5)/1083` bound exceeds9/5, this **strictly improves the previous analytical upper bound**. The maintained global bracket is now

`7/12 ≤ C_transition ≤ C20* < 86849579693/48620250000 < 9/5`.

**Grades:** P5 exact rational witness; P4 for the displayed restricted-family threshold and its implication for the global upper bound, with independent Fraction verification of all coefficients, derivative positivity, five literal measures and rational root/cap isolation in `evidence/task060/cfs-cap-proof-check.json`. The optimum beyond this support, minimal support, selected vacuum and unequal-trace optimum remain open. Unequal-trace directions are supported/tested by the jet API, not claimed optimized. Arbitrary-support stationarity and cap-constrained critical-cone stability remain missing.

## B7. Self-adjoint finite spectral construction — new, explicitly conditional

To establish existence beyond the rejected ansatz, take the **supplied associative algebra** A_F=C⊕C on H_F=C²_L⊗C²_R, with π(a_0,a_1)|l,r>=a_l|l,r>. Define

```
J(z|l,r>)=conj(z)|r,l>,   Γ|l,r>=(-1)^(l+r)|l,r>,
L(h)|0,r>=h|1,r>,        L(h)|1,r>=conj(h)|0,r>,
D(h)=L(h)+J L(h) J.
```

Then D(h)*=D(h), J²=1, JD=DJ, JΓ=ΓJ, ΓD=-DΓ, and π is a faithful *-representation commuting with Γ. The opposite action is by the right label, so order zero holds. `[D,π(a)]` changes only the left label and consequently commutes with the opposite algebra: first order holds for **all** a,b. Native tests include the four real basis elements of C⊕C, not only real projections.

This is genuinely an inner fluctuation. For p=π(1,0), D0=D(1), let

`A=π(1-conj(h), h-1)[D0,p]`.

Directly A*=A and `D0+A+JAJ=D(h)`. No rejected skew-adjoint Higgs direction is reused. Unitaries act through U=π(u)Jπ(u)J^-1, and

`h -> u_1 h conj(u_0)`.

The common diagonal phase is the kernel, so this **toy model's** faithful gauge group is relative U(1), not the Standard Model. Native gauge covariance is checked explicitly at a nonreal Gaussian-rational h and phase.

The eigenvalues on C^4 are `2|h|, -2|h|, 0, 0`; in the 8-real-coordinate implementation

`Tr D²=16|h|²`, `Tr D⁴=64|h|⁴`.

Thus a conditional polynomial spectral potential `64c4|h|⁴-16c2|h|²`, c2,c4>0, has a stable radial minimum at `|h|²=c2/(8c4)` with a phase gauge orbit. The coefficients and scalar link are not derived from CCDR. The bimodule intersection form has entries proportional to `[[1,-1],[-1,1]]` and is singular; no Poincare-dual finite noncommutative manifold is claimed. No weak doublet, colour, physical fermion spectrum or full spectral Standard Model is obtained.

**Grade:** P4 for the model and all-parameter identities/proofs; P3 native first-order/self-adjoint/trace/gauge certificates with an independent spectral decomposition/trace check. `SelfAdjointTwoPointSpectralExactTest` (4), existing `FiniteDiracSpectralAction` extended additively, four existing-owner registrations. The original 128-dimensional legacy model is untouched and remains inadmissible at nonzero legacy fluctuation.

## B8. Sharp conditional anisotropic completion — new

For positive box extents ell_i and supplied positive orientation tensions γ_i at fixed volume V, define

`F=2V sum_i γ_i/ell_i`.

In log lengths x_i=log ell_i, the volume constraint is Σx_i=logV. The Euler–Lagrange equations are

`-2V γ_i e^-x_i + λ=0` for every i.

Hence **all** stationary solutions satisfy ell_i=c γ_i, with c uniquely fixed by volume. AM–GM gives the sharp root-free bound

`F^n/V^(n-1) >= (2n)^n prod_i γ_i`,

with equality only at those aspect ratios. The constrained Hessian is `2V diag(γ_i/ell_i)` on Σδx_i=0, positive definite. Equivalently `F''=2V q Σ(δx_i)²>0` at the stationary shape for nonzero volume-preserving log tangents. This proves a unique global box-shape minimum at fixed V, not just an isotropic relaxation.

The native certificate returns volume, weighted area, root-free score, sharp lower bound, gap and stationary flag. For ell=(2,4,6), γ=(1,2,3), V=48, the score equals 1296; another box of volume 48 has strictly positive gap. Arbitrary positive rationals are supported without pretending irrational optimum roots are rational.

**Grades:** P4 sharp bound/uniqueness/stability; P3 native certificates and an independent Fraction sample check. Existing `CCDRBoxFoldGeometry`, existing owner registration and `AnisotropicCompletionExactTest` (4). The physical source of γ, free-boundary/contact-angle conditions, unrestricted surface geometries, occupancy dependence and any fold-axis/chirality selection are still absent. This is a fixed-volume weighted-area theorem, not a proof of unconstrained simultaneous volume maximization.

## C. Six independent paths

| Path | New usable finite constraint | Independent physical obligation still unmet |
|---|---|---|
| CDT–DA/O | Conditional graded complex octonion double and its minimality | CDT ensemble/continuum, Lorentzian spin bundle, endpoint-selected chirality and internal matter map |
| CST–DA/O | Same internal construction applied separately to the specified O module | CST spin transport, continuum reconstruction and causal-order-to-matter map; no CDT transfer |
| CFS–DA/O | Internal double plus strict nonuniform/base-measure CFS improvements | Selected global CFS vacuum/continuum and its independent O spinor/matter coupling |
| CDT–Two-Tier | Corrected action/bicommutant, mixed-class no-colour theorem, spectral intersections | Physical non-derivation action outside the excluded class and a CDT-specific spinor/matter map |
| CST–Two-Tier | Same algebraic constraints, independently with actual Two-Tier product | CST-specific spinor/transport/continuum and an admissible internal representation |
| CFS–Two-Tier | Algebraic constraints plus the new CFS base-measure competitors | CFS vacuum/continuum, spinor/internal map and physical gauge selection |

The root comparison/status contains separate geometric, algebraic, spinor, gauge, matter, chirality, hypercharge, spectral, Higgs, anomaly, RG and continuum fields per route. Algebraic sharing is conditional on identical internal inputs. The only CFS cross-algebra transfer asserted is the identity on the **base measure**, preserving S,B,V,T but not selecting a coupling.

## D. Layer substitutions and nine directions

`TASK060_LAYER_CONTRACTS.md` supplies the dependency graph, three separate foundation contracts, equations and missing premises for GFT/EPRL and other amplitudes, TGFT-RG, TN/HaPPY, CDT+TN versus EG, SSM, AS, LGT, RVM, AQN, both endpoint laws, DCNk>4 and Dark-Cone. It also audits all nine requested resolution directions individually. CONDITIONAL there means an explicit mathematical implication under added assumptions, **not an implemented positive compatibility theorem**.

New exact statements include a β-coordinate/scale matching condition, a finite-graph heat-kernel saturation obstruction for simulator interpretation, and bare-core internal-sector underdetermination. Actual EPRL/TGFT amplitudes, gravitational continuum limits, vacuum/endpoint selection and dark-sector dynamics remain NOT_STARTED or unresolved. The self-adjoint spectral example is the implemented advance at the SSM layer, not evidence that the other layers are completed.

## E. Standard Model status and anomaly accounting

| Required item | Current status |
|---|---|
| Full gauge algebra | NOT_DERIVED. DA/O has earlier selected colour structure; the proved Two-Tier mixed class is OBSTRUCTED for su(3), not all conceivable actions. |
| Global SM gauge group/discrete quotient | NOT_DERIVED. Only the conditional two-point relative U(1) quotient is calculated here. |
| Lorentzian spinor module | NOT_DERIVED. New internal Cl(0,7) extension is algebraically graded/complex. |
| Physical chirality | NOT_DERIVED; neither Γ eigenspace is selected by an endpoint law. |
| Colour | Earlier DA/O conditional colour survives; no colour in the scoped Two-Tier class. |
| Weak sector | Compact SU(2) factors/doublets exist conditionally, but no observed chiral weak representation is selected. |
| Hypercharge | NOT_DERIVED; no arbitrary diagonal operator is renamed Y. |
| Matter/generations | NOT_DERIVED; neither 16 nor 32 is treated as a generation count. |
| Full derived-spectrum anomalies | NOT_EVALUABLE until a spectrum is obtained; supplied-module consistency tests remain conditional inputs. |
| Gauge fields/interactions | Earlier finite scalar-base covariant actions remain conditional, no selected physical connection. |
| Higgs | Self-adjoint charged scalar link exists in a supplied finite model; no SM Higgs doublet or CCDR-selected finite algebra. |
| Fermion masses/mixing | NOT_DERIVED; no empirical Yukawa/CKM/PMNS values inserted. |
| Renormalisation | NOT_DERIVED for a selected CCDR spectrum; RG matching conditions alone are insufficient. |
| Low-energy/continuum limit | NOT_DERIVED in all six paths. |

### Exact anomaly equations; what they do and do not establish

For an **assumed** one-generation left-handed spectrum Q=(3,2)_q, U=(bar3,1)_u, D=(bar3,1)_d, L=(1,2)_l, E=(1,1)_e and optional N=(1,1)_n:

```
SU(3)^3:       2-1-1=0,
SU(3)^2 U(1):  2q+u+d=0,             [common Dynkin factor 1/2 omitted]
SU(2)^2 U(1):  3q+l=0,               [common Dynkin factor 1/2 omitted]
grav^2 U(1):   6q+3u+3d+2l+e+n=0,
U(1)^3:       6q^3+3u^3+3d^3+2l^3+e^3+n^3=0,
SU(2) global:  3+1=4 is even.
```

Without N, the linear equations give l=-3q, e=6q, u+d=-2q; the cubic becomes `18q(8q²+ud)=0`. For q≠0 this fixes `{u,d}={-4q,2q}` but leaves their identification and overall normalization to additional input. The exceptional q=0 branch has l=e=0 and u=-d free. Adding N admits further freedom. This calculation does not derive the assumed representations or show that CCDR selects the non-exceptional branch.

The conditional two-point bimodule has relative charges 0,+1,-1,0; its charged conjugate pair has Σq=Σq³=0 (including the common grading sign), so its U(1) cubic and mixed gravitational anomalies cancel if interpreted as that toy chiral spectrum. SU(3)/SU(2) anomalies are NOT_APPLICABLE there, not evidence for an SM spectrum. There is no derived full SM candidate in the new Two-Tier class on which to assert all anomaly cancellations.

## F. Remaining gaps, ranked

1. **Physical admissibility and spinor/internal map** (highest importance; hard): explicit foundation-dependent H, π, J, Γ, endpoint domain and gauge covariance beyond the excluded product-derivation extension. Reusing dimensions does not supply this map.
2. **Colour plus weak plus Y on one chiral module** (highest importance; hard): exhibit commuting representations and a product/covariance law outside the proved no-go, or prove a stronger obstruction. Then compute all anomalies of that actual spectrum.
3. **CFS global cap problem** (high importance; tractable next finite steps): exploit the negative weight direction; optimize the fixed-support quadratic cap problem with nonuniform weights, extend support, then vary trace/radius. Full supporting-potential/KKT inequalities on arbitrary insertions and critical-cone second variation are missing.
4. **Select a physical finite spectral algebra** (high importance; intermediate): embed/derive an associative represented algebra from the actual internal action, rather than adopting C⊕C. Enforce real/first-order conditions, test Poincare duality/orientability where demanded, and obtain a weak doublet and Yukawa structure.
5. **Foundation dynamics/continuum and χ dependence** (high importance; hard): derive each ensemble/action and scaling limit. CDT/CST/CFS are not connected by an already proved common spinor map.
6. **Geometric physical tensions and endpoint boundary law** (intermediate): derive γ_i(occupancy,χ,fields), interface/free-boundary variations and spinor boundary conditions. Weighted box aspect selection does not select a fold axis.
7. **Cross-framework RG/gravity/cosmology maps** (intermediate-to-hard): give amplitude kernels, an actual TGFT→AS coordinate/scale map, conserved vacuum exchange, endpoint dynamics and optional-sector stability/formation. Contracts are not completed constructions.

## G. Continuation checkpoint and commands

1. Confirm live branch/head again, preserve this uncommitted patch, read this report and the two authoritative status files. No commit/push/reset.
2. Do not recompute Der(A)=26, four 6D ideals, ternary 282, compact 13/133, or the original octonion 64-dimensional closure as new results.
3. Use `compactActionBicommutantCertificate()=[18,24,19,0]`, the rank-4 fixed projector and the correct nonunital convention. Use independent fixture `docs/audit/evidence/task060/compact-actions.json` if extending the centralizer calculation.
4. Continue CFS with `hermitianWeightJet`, the exact d vector and the 20-point Pauli table in `CFSNonuniformExtensionExactTest`. A global result needs support/operator variations and cap critical-cone conditions, not just a weight minimum.
5. For spinors extend the new opposite-volume/complex module only through an independently supplied physical map; do not silently project onto one grading sector.
6. For spectral work retain the new self-adjoint model as an existence/control example, not the SM candidate or a repair of the rejected legacy matrices.
7. Toolchain/build from the repository (prefix the pom path if the shell starts above it):

```
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/generate_reference_fixtures.py --check
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
git diff --check
```

Regenerate `ConcreteAlgebrasExample --catalog` and coverage after registration changes. Exact final commands, completed exits/counts/timings, failed development runs, source hashes and file inventory are recorded in the verification JSON; they override anticipated counts in old records. No successful verification may be inferred merely from this command list.
