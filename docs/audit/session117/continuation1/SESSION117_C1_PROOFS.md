# S117 continuation 1 — actual source-fold normal modes and family extraction

## Scope and source equation (FOLD117A)

CCDR v7.10 §3.7.3 Step2 states `P ψ(y)=epsilon5 gamma5 ψ(-y)` on an S1/Z2 terminal fibre. Step3 multiplies fold and foliation orientations to give one handedness sign. We use that equation as the authorized fold ANSATZ, without promoting the native quotient map to a reflection or declaring a particular kinetic/domain comparison proved. The already accepted S96 constant-boundary calculation is not rerun. The new construction supplies an actual reflection, canonical normal differential expression, complete Fourier-domain zero theorem, source-family evaluation and interaction comparison. S113 fixes Lorentz gamma5=diag(-1,-1,+1,+1); its SL/SR and charge dictionary are reused.

Parents: the actual released source `M(K)=C^0(K;S+)`, its actual label-preserving pullbacks, and the SAME supplied S113 ordinary Lorentzian Weyl object. Additional mathematical hypotheses are a product circle of radius R>0, its explicitly periodic or antiperiodic spin structure, no normal gauge holonomy/potential/mass, and the canonical product normal expression. These are NOT recovered source D_CDT data. Epsilon is the combined orientation sign, retained explicitly; neither its native value nor an identification of this product model with all native source states is derived. The two circle spin structures must not be silently conflated.

## Complete normal operator, not a constant-mode guess (FOLD117B)

Let a=0 (periodic) or1/2 (antiperiodic). For k=0,1,... set nu=(k+a)/R and write a finite Fourier polynomial as sums of

    c_k cos((k+a)y/R)+s_k sin((k+a)y/R),

with coefficients in C4 tensor M(K). The nonexistent sine-zero coefficient is constrained to zero when a=k=0. Such polynomials are a dense invariant core of the circle Sobolev domain with the stated spin structure. On the cosine/sine coefficient factor,

    partial_y = [[0,nu I4],[-nu I4,0]],
    P = diag(epsilon gamma5,-epsilon gamma5),
    N = -gamma5 partial_y = [[0,-nu gamma5],[nu gamma5,0]].

P^2=1, NP=-PN and -N^2=nu^2 I. The actual5D Clifford matrices are Gamma^mu=gamma^mu for mu0..3 and Gamma^4=i gamma5; signature is(+----), volume Gamma0...Gamma4=1. This is a four-dimensional representation dictionary, not a new Clifford-algebra engine or proof of a native5D field. The bulk differential expression `i gamma^mu D_mu+N` anticommutes with P for y-independent tangential connections, so it maps the kept orbifold sector to its opposite target sector; claiming that it preserves the same parity space would be incorrect.

On P=+1, ker N consists exactly of the constant gamma5=epsilon coefficients for the periodic structure, and is zero for the antiperiodic structure. Proof: for every nonzero nu the displayed invertible coefficient matrix has zero kernel; Fourier completeness excludes other H1 solutions. Equivalently partial_y psi=0 gives a constant, incompatible with antiperiodicity unless zero. This proves the complete canonical normal kernel, not only an index or a truncated numerical observation. It does not classify the kernel of the full four-dimensional dynamical operator or a source D_CDT.

## Actual source family evaluation (FAM117C)

For periodic spin structure the explicit inclusion/retraction gives

    ker(N|P+) = S_epsilon tensor M(K)
               = S_epsilon tensor S+ tensor C^{V(K)},

where dim_C S_epsilon=2. Inclusion places each of the two actual source-cochain coefficients into the appropriate cosine-zero Weyl rows; extraction is the inverse projection. All other Fourier coefficients and sine-zero rows vanish. The canonical raw multiplicity is exactly the ACTUAL source-vertex space, not an externally chosen C3. Antiperiodic zero space is0. Every constant internal16 linear map commutes with P,N and evaluation. Consequently all six existing actual pair-sector inclusion/retraction maps commute with these zero maps. This yields an actual common raw factor C^{V(K)} for every retained sector, including the sterile sector, without identifying generation triplet, dual and root characters in the adjoint. It is a NON-ADJOINT route; the S117 torus obstruction does not apply to this tensor product, nor is that obstruction falsified.

For an existing source restriction r:K->L, each Fourier coefficient is pulled back by the existing cochain r*. It commutes with N,P, normal-kernel inclusion/extraction, and every fixed internal sector split. Ordered source compositions use the existing pullbacks, not a new path engine. Thus the raw common-family factor and evaluation are actually natural on these actual arrows. The coefficient map is exactly the source multiplicity pullback, not a caller-supplied common B.

This does NOT prove a physical eligible U or rank3. It computes raw periodic zero multiplicity as |V(K)|, while the antiperiodic model has none. Varying those hypotheses is not an eligibility-preserving fixed-base independence theorem. To obtain three physical families still requires authorized source constraints and sufficient eligibility on the SAME source domain, or another proved physical carrier. The explicit candidate `matter=the ENTIRE canonical periodic raw-fold normal kernel on every released raw source object` therefore fails the claimed uniform-three conclusion: the actual4-vertex and7-vertex parents used on the new source-arrow path give multiplicities4 and7. This rejects that specific all-raw-object admission ansatz, not a source-derived physical eligibility predicate, not the existence of physical three families, and not an eligibility-preserving independence theorem. The source fold alone cannot be counted three times because there are three BZ direction labels. AD236 remains unchanged.

## Bilinear and interaction comparison (BIL117D)

Let Q_epsilon=(1+epsilon gamma5)/2. The ordinary Dirac overlap on identical zero-mode chirality is

    Q_epsilon^dagger gamma0 Q_epsilon = 0,

because gamma0 exchanges SL and SR. Hence a y-independent internal scalar T inserted into the SAME bulk Dirac bilinear barPsi T Psi has zero zero-mode compression. This is an exact statement about this bilinear channel, not a no-Yukawa theorem: for the existing Lorentz charge bilinear C, `Q_epsilon^T C Q_epsilon` has rank2. A same-chirality Grassmann charge-contracted bilinear can therefore survive, subject to the actual internal gauge/scalar tensor and source law. In particular one must not conflate the Dirac overlap and charge-contracted Yukawa/Majorana channels.

Before projection the bulk Dirac scalar overlap changes sign under the combined reflection because gamma5 gamma0=-gamma0 gamma5. A compatible scalar/background profile must have the corresponding odd transformation, or the source must supply a different boundary/charge-contracted interaction. No such source species/profile/coefficient law is invented here. The full kinetic expression has the opposite-parity target needed for a nonzero Dirac kinetic pairing; its zero-mode four-dimensional kinetic term is not ruled out by the same-chirality scalar-overlap calculation.

## Actual native polarization on the folded odd fields (INT117E)

The SAME source-incidence parent already produces the S110 complex-bilinear tensor beta:Splus x Splus -> V10 in its FIXED native Spin/ordered-volume trivialization. The raw GL5 determinant-line scope is retained; no global epsilon or determinant trivialization is derived. This tensor is reused, not recomputed/classified. For an explicit native vector-DUAL coefficient ell, put T(ell)=sum ell_a beta_a. T is symmetric. Composing with the computed normal-zero spin inclusion j gives C_epsilon=j^T C j, and the actual factored coefficient is

    A(ell)=C_epsilon tensor T(ell).

For the periodic normal-zero sector A is an antisymmetric32x32 matrix; for the antiperiodic zero space it is the empty0x0 form. It defines an honest element of Lambda2 of the dual odd-variable space: `(1/2) theta^T A theta=sum_(I<J) A_IJ theta_I theta_J`. Its nonvanishing as an exterior2 coefficient is not tested by substituting the same commuting numerical vector twice, which would vanish. The implementation exposes the full unprojected coefficient matrix and its value on TWO independent arguments at every actual source vertex.

The actual source pullback commutes with this pointwise form because it preserves evaluation and multiplication. Its parent validation requires the SAME source-incidence/polarization object; the raw cochain16 is the existing native even Fock coordinate space. No adjoint-sector identification is involved. The independent control reconstructs the one required full-support vector-dual combination directly from wedge/contraction and the top exterior coefficient; no45-generator or all-channel tensor census is rerun.

For the ACTUAL S113 properSpin lift S=diag(g,(g^-1)^dagger), S commutes with gamma5 and satisfies S^T C S=C. Its duplicated cosine/sine action therefore commutes with P,N and normal-kernel evaluation. The new implementation uses the existing spinLift, and checks the odd-form/source-field square with a nonunitary SL2(C) lift, not just compact rotations. These maps give a conditional associated-Weyl/pointwise-charge-form assembly on the supplied ordinarySpin background with the fixed product-circle equipment; they do not select that background or establish original-source coverage. A change of orientation sign is not silently admitted as a properSpin-preserving arrow.

This gives a new SAME-source normal-zero/odd-bilinear interaction map rather than only a nonzero Lorentz rank. It is still the pointwise algebraic polarization envelope, not a proof that ell is the physical scalar, one doublet, a specified species/copy law, or the source functional/coefficient image. Native nonlocal interactions/family mixing and the measure/weight law for an integrated action remain distinct. No generic Mat3 Yukawa matrices or physical vanishing of all Yukawas follows from this construction.

## Scientific decision and unchanged package

FOLD/FAM/BIL provide actual new source-labelled operator/domain/evaluation maps, not a desired-rank or success-flag factory. They improve S_alg and a conditional non-adjoint chiral field theorem. They do NOT complete S or a new complete S[E]. T10038 stays UNRESOLVED_FAMILY_SELECTION. Physical matter identification, pre-rank eligibility, source constraints giving complete rank3/common[B], native gauging, physical scalar-copy/exclusivity/coefficient laws and original global source coverage remain unproved. Original fullP7 remains15:0/DNT, fixed(A,J) AD150 unchanged, native AD229 unproved, and completed-S-only elimination unproved. No metric/flag/author adoption or AD238 is introduced.

## STATIC continuation table

The implementation uses one new concrete operation on the existing S117 owner, before the unchanged normal registration. Factor matrices are at most20x8 for a normal-kernel certificate and4x4 for Lorentz bilinears; the odd-form coefficient is a factored32x32 matrix, with raw vertex coefficients kept separately. It does not initialize E7, enumerate an exceptional algebra, construct a new Clifford/Frame/path engine or replay predecessor tests. Exact declarations/callers and checked exceptions are reviewed before the fresh continuation gate. Actual acceptance, unrun scopes and immutable continuation bindings are recorded separately; this proof is not runtime evidence.

| Family | Actual declarations and direct callers | Static domain/variance/phase review |
|---|---|---|
| Normal/source maps | Request(Cochains,Weyl,SpinStructure,orientation,R); private Result/Mode; kernelEquations/Inclusion, mode/normal/project/includeZero/extractZero/pullback | Existing Qi kernel uses at most8 variables; zero-sine excluded; N maps to opposite parity; periodic/antiperiodic zeros distinct; same actual Weyl/source parents on arrows; defensive nested copies. |
| Pointwise odd interaction | Result.polarization(actual S110 result) -> private ChargeTensor; spinForm/internalForm/oddForm/pointwise; Result.spinAction uses existing Weyl.spinLift | SAME source-incidence identity; native16 and vector-DUAL10, fixed native volume scope; transpose not adjoint for charge tensor; empty0x0 form handled without calling Qi.transpose on a zero-row matrix; no ordinary-commuting self-substitution used as a Grassmann nonvanishing test. |
| Architecture and controls | SAME S117 registrar gains foldInputs/folds and one unary operation; Session107 graph and required-name list extended | S109/S113 prerequisites already initialized, before existing snapshot/single registration loop; no second owner or event hook. New test calls only the declared throws-Exception parents fixture; no old @Test/run/main. All source scopes remain typed. |
| Independent reconstruction | independent117_c1 imports arithmetic definitions only | Separate Pauli/Fourier/wedge/top-form formulas; all-domain factored matrix comparisons and exact preserved-record bindings. No private Java identity/discovery claim, generic field/path/solver engine or old census. |

