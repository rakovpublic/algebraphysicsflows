# Session109 — native linear source multiplicity and external Levi comparison

## Scope and provenance

This corrects the earlier stopping statement that no common action was available at all. The pre-existing native Session88Clifford.kS supplies the compact so(10) Clifford-bivector action on S+=Lambda-even C5. X_TENSOR_alg supplies the linear field carrier C0(K;S+). The original admitted graph and native metric/fibre parents are consumed through Session109SourceIncidence;its L-valued sections are **not** reinterpreted as spinors.

The statements below concern this native **ambient linear field representation before nonlinear admissible-state restriction**. They do not identify the full compact ambient spin group with every fixed-background stabilizer or prove that all linear sections are admissible pure/unit field configurations. They do not identify raw vertex-slot multiplicity with physical generations. AD81 remains binding:arbitrary sums/labels are not evidence for physical family-three.

Execution acceptance is recorded in verification/SOURCE_EXTENSION_D1_PASS.json:6 Java tests and3276 independent equations/19522 entries/4 semantic/41 parent checks PASS. D0 was interrupted without an acceptance result;the single D1 follow-up used identical mathematics. Earlier H0/H1/C0 receipts retain their original source bindings.

## A. Actual source action and Schur certificate

Let Gamma_a be the existing native ten Hermitian Clifford matrices,restricted in even degree after taking products,and K_ab=Gamma_a Gamma_b for a<b. The producer consumes their actual16x16 matrices,not a dimension or a target-labelled free tuple. It verifies skew-Hermitianity and all990 distinct brackets

[K_ab,K_cd]=2(delta_bc K_ad-delta_ac K_bd+delta_ad K_bc-delta_bd K_ac),

with K_ba=-K_ab and K_aa=0. This is the native compact spin action and its complexification so(10,C). Its faithful half-spin realization is already available in the Clifford source;no new exceptional root system or associative E8 product is introduced.

Existing ActualAction.hom solves the complete commutant equations in256 complex variables and returns a one-dimensional scalar endomorphism space. The expected equation rank is255. Skew-Hermitianity gives a positive invariant form and complete reducibility after complexification;therefore scalar commutant implies irreducibility. The rank calculation is over Q(i) and remains the same under characteristic-zero scalar extension to the declared multiquadratic field and C. Neither a nonsemisimple scalar-commutant shortcut nor a new Hom solver is used.

## B. Intrinsic raw multiplicity,rank and evaluation

For each actual admitted finite source complex K define

H0(K)=C0(K;S+), rho_K(X)s(v)=rho_S(X)s(v),
M0(K)=Hom_so10(S+,H0(K)).

Point evaluation at v sends an intertwiner S+->H0(K) to an endomorphism of S+,hence to a unique scalar a_v by A. Conversely each function a:V(K)->C defines the actual intertwiner

j_a(s)(v)=a_v s.

These are inverse linear constructions. Thus

M0(K) canonically equals C^{V(K)}, dim_C M0(K)=|V(K)|,
Ev:S+ tensor M0(K) -> H0(K), Ev(s tensor a)(v)=a_v s,

and Ev is an isomorphism,with the explicit sixteen spinor-coordinate functions as inverse. This is a computed isotypic object of an actual carrier,not a supplied C3. Its copies are equivalent complex internal half-spin representations;Lorentz/Weyl/fermion interpretation and exactly-three physical copies do not follow. In particular End_so10(H0(K))=End(M0(K));ambient spin intertwining alone supplies no family-coefficient selection law.

The implementation keeps the sixteen-dimensional spinor block and actual vertex-function space factored. A source of dimension16|V| exceeding64 is not silently instantiated as a new dense ActualAction. The only new complete Hom solve is16x16 (256 variables,45 generators);no unfactored768-variable source/quotient Hom solve is attempted.

## C. Actual source maps,not missing-history placeholders

For a label-preserving simplicial vertex map f:K->L,using the actual native spinor labels and edges,the operation checks the parents and defines

f* s(v)=s(f(v)), (M0(f)a)(v)=a(f(v)).

Then f* Ev_L=Ev_K(1 tensor M0(f)),and f* commutes with all native spin generators. Composition and identities follow by actual function composition. These are genuine cochain maps in the explicitly stated category. They are not a universal P7 history transporter,selected connection,arbitrary polar inverse or identity-filled missing source arrow.

The actual CX-LINE4 -> CX-LINE4-REF inclusion sends vertices to[0,2,4,6]. Its multiplicity pullback is4x7 and has rank4;the raw multiplicities are4 and7. Thus this raw cochain object is not already a rank-preserving constant physical K3 descent object. This is a theorem about this candidate and these actual source maps,not a full-B_work countermodel or a no-go for a future independently sourced quotient/dynamical construction.

## D. Genuine source-to-external D5 Lie embedding

Consume actual S106Generated g,its S89 native comparison,and its external parabolic parent p. Let A_1,...,A_45 be the actual D5 root/Cartan actions in the order used by g;let N=g.spinToNative. The existing nativeLieCoordinates C satisfies

N A_j N^-1=sum_i K_i C_ij.

Its inverse is computed,not inserted. Let B0 consist of the same forty actual E8 D5-root generators followed by the five actual D5 coroots,expanded in the existing eight Cartan coordinates. Define

iota(K_i)=sum_j (B0)_j (C^-1)_ji.

The result stores these exact sparse images in the restricted48-element D5-root/Cartan support. Rank45 proves injectivity. The producer directly verifies all990 bracket pairs with the existing E8 sparse bracket,including its cocycle signs. The independent gate reconstructs those restricted brackets from actual roots/simple coordinates and also checks the actual quotient action,so equality in an unfaithful representation is not substituted for an E8 bracket proof.

This is an actual bracket-preserving map from the native complexified source spin Lie algebra to the **externally supplied** E8 Levi. It does not construct an independently source-generated E8,prove source landing necessity,or satisfy AD229 base/successor/closure/flow induction. Those remain separate source obligations. The prior opposite-root obstruction to inheriting the full E8 adjoint quotient action remains valid;it is not contradicted by this legitimate Levi comparison.

## E. All source-family comparisons and the six common evaluation squares

The accepted quotient has its actual evaluation E:S_external tensor K_external -> Q_external,with dim S_external=16 and its previously generated common family object K_external. No copy count is an input to the new source construction. With N as above,for every actual coefficient map B:M0(K)->K_external define

Phi_B(s)=sum_v E(N^-1 s(v) tensor B(delta_v)).

Schur's lemma and the actual target factorization imply that B->Phi_B is an isomorphism

Hom(M0(K),K_external) = Hom_so10(H0(K),Q_external).

This classifies **all** intertwining comparisons,not just the exhibited ranks. Dimension is|V(K)| dim K_external. Surjectivity onto the external quotient is equivalent to rank B=dim K_external. Zero and deficient B are retained. The classification therefore does not select a nonzero/full-rank B or prove family-three from the core.

For each of the actual six exterior sectors J_s,put S_s=T J_s using the existing S89 intertwiner T. The producer verifies the actual native SM action on S_s and the existing block action. For each vertex v,the concrete48x16 map V_v defining Phi_B obeys

V_v S_s = E_s (1_{d_s} tensor B(delta_v)),

where E_s is the genuine existing quotient-sector embedding. **Exactly the same B** occurs in every charged and neutral sector. The six source embeddings reconstruct the whole internal spinor because T is invertible and the J_s partition its even Fock basis. These are actual source evaluations and an actual common raw M0,not three labelled families supplied by hand.

For an actual refinement f,the coefficient relation B_L=B_K M0(f) gives Phi_{B_L}=Phi_{B_K} f*. This is the checked cochain comparison square,not complete history descent. The target common K3 remains genuine in its accepted external category;there is no canonical B,physical source-to-K3 identification or required rank3 selection in the present construction.

## Exact remaining interfaces

1. An independently justified constrained/dynamical/cohomological source object,or source quotient/locus,whose multiplicity is physically eligible and canonically3. Raw cochain slot counts are not that identification.
2. A source-defined B or equivalent actual comparison/selection law,including nonvanishing/full-rank,full permitted-arrow naturality and P7/history descent. The new B-classification is not a selected B.
3. Physical source/history -> interaction/scalar map and support/minor/nonzero pullbacks.
4. Native exceptional admission/AD229 induction and spacetime Spin/Weyl/chiral functor.
5. Original-stage AD150 repair,if any,and native sequential dynamics/trigger/reset/timing/compact quotient/event-to-matter laws.

GLOBAL_SPURION,conditional v6,original AD150 and operational q_source=1 retain their earlier meanings. No author answer,physical premise adoption or new question is invented.
