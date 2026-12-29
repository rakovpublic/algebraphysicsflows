# S122 — certified finite overlap and the same source action

## Scope and mathematical parents

This is a general, equipped, finite-dimensional construction on an **existing S119/S120 source**, not a newly selected physical source. It consumes the entire full coefficient carrier, all nonlocal Wilson blocks, the actual represented J and pairing, a supplied grading, mass and positive spacing. No particle list, gauge generators, hypercharge table, target dimension, family count or scalar selection is consumed. Every output remains conditional on those actual inputs.

The exact sign certificate is a rational polynomial evaluated on the actual Wilson kernel and then verified, not an adopted spectral flag. General Hermitian rational kernels need not have rational sign matrices. Failure to supply a valid rational certificate is NOT a theorem that an overlap operator does not exist. The existing `FiniteAlgebraFieldAction.exactHermitianInertia` is reused for positivity; there is no new spectral or arithmetic engine.

## 1. Unique sign from checked operator data

Let V be the complete finite coefficient space, G a positive Hermitian pairing, gamma a G-self-adjoint involution, and D_W the supplied full Wilson operator. Set

    H = gamma (D_W - m I).

Require H to be G-self-adjoint. Given rational coefficients p, evaluate epsilon=p(H) by Horner evaluation. Verify, exactly:

    epsilon^2 = I;
    epsilon^dagger G = G epsilon;
    [H,epsilon] = 0;
    G H epsilon is positive definite.

These conditions imply that H has no zero eigenvalues and epsilon is its unique spectral sign. Indeed, the G-spectral theorem decomposes V into the real eigenspaces of H. On each eigenspace H=lambda I, epsilon is a self-adjoint involution; positivity of lambda epsilon forces epsilon=sign(lambda) I. Consequently every valid polynomial certificate gives the SAME operator; selecting the polynomial is not selecting a physical spectral flag. The theorem applies in any positive metric and is unchanged by invertible coordinates.

The strict positivity check rejects zero strata and wrong sign branches. Neither singular nor indefinite pairing is silently replaced by a positive one. Positive Euclidean finite coefficient pairing does not derive physical Lorentz signature or a spacetime operator domain.

## 2. Overlap, two different gradings, and actual zero modes

For a>0 define

    D = (I + gamma epsilon)/a;
    gamma_hat = gamma (I-aD) = -epsilon.

Direct multiplication gives

    gamma D + D gamma = a D gamma D;
    D^sharp = gamma D gamma,   sharp = G^{-1}(dagger)G;
    gamma_hat^2 = I;
    D gamma_hat = -gamma D;
    [D,D^sharp] = 0.

In particular the domain grading gamma_hat and the codomain grading gamma are generally different. Ordinary anticommutation with gamma must not be substituted for the Ginsparg–Wilson relation. Production computes every identity without projecting defects.

The exact finite index is

    index = (Tr gamma - Tr epsilon)/2
          = Tr[gamma (I-aD/2)]
          = Tr(gamma | ker D).

For the last equality let U=gamma epsilon, a G-unitary operator. Gamma interchanges U-eigenspaces with reciprocal/conjugate eigenvalues; nonreal pairs contribute no net trace. On U=+1, epsilon=gamma and gamma-epsilon vanishes. On U=-1, epsilon=-gamma and ker D is exactly that eigenspace. The formula is therefore integer valued. Production independently computes the full kernel, its gamma action and trace and checks the equality.

**A finite index is not a physical family count.** The off-shell field space remains all of V, not ker D. Examples with different indices establish variability of the specified equipped mathematical class only, not two admissible completions of the complete CCDR physical premises.

## 3. Same-object fermion coefficient, not D by notation

Construct the existing S120 request with the SAME source, local real structure M, metric G, frames, normalization alpha and the newly calculated full D blocks. The registered S120 action constructor then gives

    B_vw = M_v^dagger G_v D_vw;
    Hodd_vw = alpha (B_vw - B_wv^T).

All coefficients and profile leakages are retained. No operator restriction, physical quotient, stationary reduction or mirror removal is inferred. The action extraction operation returns this actual result, rather than rebuilding a lookalike input of the same dimension.

For any invertible block-local coordinate family T with psi=T psi', transport ALL equipment by the existing S120 inFrame map:

    M' = T^{-1} M conjugate(T), G'=T^dagger G T,
    D_W'=T^{-1} D_W T, gamma'=T^{-1} gamma T,
    E'=T^{-1}E.

Then H', epsilon', D', gamma_hat' and the spectral square below are conjugates by T. The actual Grassmann coefficient and Hessian transform by T^T B T and T^T Hodd T. This proof uses the represented J and pairing; replacing B by D would give the wrong variance. Production reconstructs the transported object and verifies these identities.

This is **coordinate naturality**, not an adopted universal physical transporter, source-to-P7 arrow, connection or spacetime gauge theorem. In real orthogonal examples preserving J/G/gamma, local endpoint transformations change the background D while preserving covariant spectral quantities. They need not lie in the fixed-background S121 stabilizer. Thus a small S121 kernel alone cannot rule out a gauge theory of variable links. Actual allowed link fields, group, curvature and action must still be derived.

## 4. A justified auxiliary self-adjoint spectral object

An overlap D need not be self-adjoint: its nonreal spectrum lies on a circle. The source's smooth real-cutoff expression Tr f(D/Lambda) cannot automatically be interpreted as the ordinary self-adjoint spectral action of the same D. A choice of holomorphic/normal functional calculus or a distinct self-adjoint realization is additional structure; finite spectral moments are not continuum Seeley–DeWitt coefficients.

A target-independent auxiliary construction is

    Q = D^sharp D >= 0;
    K = [[0,D^sharp],[D,0]],  metric diag(G,G).

K is self-adjoint for the doubled metric and

    K^2 = diag(Q,Q),
    Tr K^(2r) = 2 Tr Q^r,  Tr K^(2r+1) = 0.

The equality of the two diagonal squares uses overlap normality. Production constructs K, the doubled metric and exact polynomial traces Tr p(Q). This independently proved auxiliary spectral realization is a **conditional revision candidate** under AD233/234; it is not automatically an author-adopted physical action. In particular K's auxiliary doubling is NOT an additional physical fermion spectrum and NOT a solution of the mirror problem. No complete Higgs potential, Yukawa coefficient image, continuum heat expansion, gauge curvature action or physical cutoff is derived by these finite moments.

## 5. Reuse, rather than duplicate, the S121 anomaly engine

The adapter consumes the actual overlap result and the S121 symmetry of its actual action (identity of the base parent is checked). It supplies the **derived finite** gamma_hat to the existing S121 anomaly request. That request must still verify commutation with the computed representation. Failure rejects rather than deleting generators or averaging the grading. The existing registered anomaly operation then calculates the actual traces.

This removes a separately arbitrary grading input at this **conditional finite** scope only. It does not select the physical grading from CCDR, establish a Weyl/Pfaffian normalization, identify the physical gauge representation or prove global anomalies vanish.

## 6. Shortcuts and remaining physical dependencies

- The recovered oriented A1 theorem and S104/S114 comparisons already provide a local, parent-dependent Standard Model algebra/module theorem. Reconstructing its desired generators is unnecessary. Its physical source edge/field selection is still missing.
- Sector-associated family bundles already exist. A universal common B is not required merely to define a direct sum of matter sectors and compatible interaction tensors; it IS additional structure when a common family identification is claimed. Separate carriers do not prove equal physical ranks or select three.
- Existing native simplicial overlap certificates are finite two-dimensional Euclidean controls, with explicit shape/spin/flux choices. They are not automatically the physical four-dimensional source. S122 adds source-action integration and checked rational functional calculus, not a second copy of those engines.
- The original P7 15:0/DNT result, fixed-(A,J) AD150 inequality for n>0, unproved native AD229 induction and unproved completed-S-only equipment elimination remain separately unchanged.
- AD94 STRICT governs; AD85's separate SPLIT_ALL/Lorentz clause remains pending. The orientation datum of the AD92 local theorem is not suppressed. AD81's direct-sum restriction, AD96's physical multiplicity requirement for an index and AD97's non-adoption remain in force. Positive finite coefficient pairing does not decide the physical Lorentz clause.
- The local asynchronous one-dimension-at-a-time saturation invariant is untouched. No simultaneous collapse, KK zero-mode law, native update law, physical signature, spectral flag, metric or universal transporter is adopted.

The full physical carrier/operator/domain, complete off-shell fields, physical J/pairing/duality, global bundle/anomaly realization, physical family/scalar/Yukawa selection and source-to-P7 (or justified revised-source) comparison are not established here. The physical terminal status remains `UNRESOLVED_ACTUAL_SOURCE[...]`, not a complete conditional SM theorem, physical no-go or underdetermination theorem.
