# Session 120 — full-coefficient source transfer and unresolved physical construction

## Status and quantifiers

**Partial research/implementation, not a full Standard Model derivation and not completion of the 6–10-hour mandate.** The CCDR/synthesis core is retained as assumed. No AD238, new physical adoption, chosen family number, chosen Higgs profile, or manuscript amendment is used. The theorem below is nonempty mathematics for explicitly equipped finite data on the existing S118/S119 source. It is NOT a theorem that the physical source has these data, that every completion of the core belongs to this class, or that the source-to-P7 comparison has been identified. A q-dimensional coefficient block is not called a spinor, internal module or family from its dimension.

The latest public branch remains 05ca756e48a5a527b986a3fe69189056c0020015. The accepted local parent is 477450e670f8c8b513ceb25397aaf89e3b90f6f6. The public/local production, tests and tools/session119 have no delta. Local retained historical raw logs are not erased to force whole-tree equality.

## Bounded source discovery

The current uploads contain the same named CCDR/synthesis sources and historical supplemental manuscript, plus the current mandate; no separately named companion technical document was found in that inventory. The existing repository tree contains the named DOCX sources and historical overlap implementations, but this pass did not recover a newer authorized represented physical construction. This is a bounded recovery result, not a theorem of absence or independence. The accepted C2 source-evidence and its 44 exact quotations remain the authority for unchanged paragraphs; their XML inventory was not rerun. In particular the simplicial-overlap instruction, schematic spectral action, prototype-only graph warning and local orbifold parity are not complete represented definitions.

## S120:D89 — finite full odd-action dictionary (implemented)

Let the SAME accepted generated source supply I:C^r→C^n and R:C^n→C^r, RI=1. For each label v let E_v=C^q, q>0, and supply an invertible X_v, an antilinear J_v(z)=M_v conjugate(z), and a Hermitian pairing matrix G_v. We retain degenerate and indefinite G_v. Require M_v conjugate(M_v)=epsilon 1, epsilon in {+1,-1}, and M_v† G_v M_v=conjugate(G_v). These are checked represented equations, not caller-supplied success flags. The implemented family is site-local in J/G but permits an arbitrary finite nonlocal block operator D_vw. All domains are the actual finite coordinate spaces; no unbounded-domain conclusion is asserted.

Define E_va=I_va X_v and T_av=R_av X_v^{-1}. Then TE=1. For independent Grassmann-odd generators psi_v^i over any characteristic-zero supercommutative coefficient algebra, and supplied complex alpha,

B_vw=M_v† G_v D_vw,
H_vw=alpha(B_vw-B_wv^T),
S=alpha sum psi_v^T B_vw psi_w=(1/2) sum psi_v^T H_vw psi_w.

**Proof.** J is antilinear, so conjugating Jpsi in the first slot of the Hermitian pairing produces psi^T M†, not psi† or M^T. Exchanging two independent odd generators changes sign; consequently the symmetric transpose part contributes zero. H_wv^T=-H_vw. With left odd variation the Euler coefficient is Hpsi. These polynomial identities hold in the universal exterior algebra and hence under every coefficient-algebra substitution. They do not identify J, G, alpha or D physically, and no reality of the complex action is implied merely by these equations.

The exact reduced coefficients on psi=E chi are B_red=E^T B E and H_red=E^T H E=alpha(B_red-B_red^T). The transpose includes both label and full coefficient indices. The implementation sums q×q blocks and never passes one scalar profile block as the full odd Hessian. This directly addresses the scope gap in C1. Zero alpha or zero/degenerate G gives a zero/degenerate action, not deletion of the underlying off-shell fields.

The class is nonempty: M=1,G=1,X=1,D arbitrary gives epsilon=+1 for every q; direct sums of the real 2×2 matrix [[0,1],[-1,0]] with G=1 give epsilon=-1 in every positive even q. These are mathematical equipped examples, not chosen physical completions.

## S120:D90 — nonlocal D/J leakage and moving-frame covariance (implemented)

Define D_red=TDE, J_red=T M conjugate(E),

L_D=DE-E D_red,
L_J=M conjugate(E)-E J_red.

Then D preserves im E iff L_D=0; J preserves im E iff L_J=0. Necessity follows by applying T to the presumed image factorization; sufficiency is the displayed equation. For J the reduced action is antilinear. Under L_J=0, conjugating the factorization and using TE=1 gives J_red conjugate(J_red)=epsilon 1. Both leakage tests quantify over all reduced off-shell coordinates; independent odd generators establish necessity just as independent complex coordinates do. The finite operator has the full finite domain, not a formal first-order differential substitute. No condition L_D=0 or L_J=0 is needed merely to pull back S.

For arbitrary invertible site coordinate changes psi_v=U_v psi'_v, set

D'_vw=U_v^{-1}D_vw U_w,
M'_v=U_v^{-1}M_v conjugate(U_v),
G'_v=U_v†G_v U_v,
X'_v=U_v^{-1}X_v.

The represented J equations persist. Direct multiplication gives B'_vw=U_v^T B_vw U_w and the same congruence for H. E'=U^{-1}E and T'=TU. Thus all four reduced blocks B_red,H_red,D_red,J_red are unchanged, while L'_D=U^{-1}L_D and L'_J=U^{-1}L_J. This is equivalence of coordinate presentations, not a new fixed-metric gauge symmetry, a physical connection or a proof of all source-arrow naturality. Holding X fixed under arbitrary site frame changes would generally change the admitted subspace; the implementation explicitly transports it.

## S120:D91 — weighted overlap, zero strata and exact defect (analytic only)

Let V be a finite positive-Hermitian space with metric G, Gamma^sharp=Gamma, Gamma²=1, and A^sharp=A, where sharp=G^{-1}(.)†G. For rho>0 define Z=projection onto ker A and S=sign(A), with sign(0)=0, by the ordinary finite spectral theorem in the G-inner product. Then S^sharp=S and S²=1-Z. The overlap expression D=rho(1+Gamma S) satisfies

D^sharp=Gamma D Gamma,
Gamma D+D Gamma-rho^{-1}D Gamma D=rho Gamma Z.

**Proof.** The adjoint reverses the product; expand the three products and cancel. No commutation of Gamma and S is used. Hence exact Ginsparg–Wilson holds for this zero prescription iff Z=0. The putative modified grading Gamma_hat=Gamma(1-D/rho)=-S has Gamma_hat²=1-Z, so (1±Gamma_hat)/2 fails idempotence by -Z/4 when Z is nonzero. One may instead choose a self-adjoint involution on ker A and extend S with it; that restores S²=1, but is additional equipment, not a sourced zero-sign choice. Zero modes cannot silently be dropped.

All these expressions conjugate naturally with G,Gamma,A transported together. A G-orthogonal projection commuting with Gamma and A commutes with their spectral projectors and D, giving a sufficient invariant-domain transfer. The converse for an arbitrary nonorthogonal supplied profile is not claimed. This theorem neither produces the actual A/weights/links/Wilson parameters nor justifies a Lorentzian-to-positive-Hermitian Wick rotation. It does not turn an overlap index into complete family content. No new spectral engine is implemented.

## S120:D92 — off-shell odd configuration functor (analytic only)

For a finite presented even vector space V and supplied linear constraints C, the independent odd field functor is A↦A_odd tensor ker C (with tensor products over the even ground field). Injectivity, surjectivity and equality of complex linear presentations lift to this functor, and can be tested using an exterior algebra with sufficiently many independent degree-one generators. The operator solution functor ker D is a different construction and does not determine the off-shell species. A natural choice of an odd seed from an even background alone is zero: naturality from the initial coefficient algebra C, whose odd part is zero, forces it to be the image of zero. Thus an even p_v does not supply a distinguished odd matter field without an additional parity-correct construction. None of this proves that the actual source constraints are C or that ker C=im E.

## S120:D93 — exact whole-polynomial-action invisibility (analytic only)

Let the complete finite even scalar space be V, Y:V→W one observable/Yukawa map, and P the complete polynomial action on V and the other independent fields. For N=ker Y, P descends to V/N iff directional_derivative_n P=0 as a polynomial in ALL fields for every n in N. Equivalently every symmetric coefficient tensor of P vanishes whenever any scalar slot lies in N.

**Proof.** Descent implies translation invariance and hence zero derivatives. Conversely a polynomial whose derivative along every fibre direction vanishes is constant on each affine fibre in characteristic zero; in coordinates V=N⊕C every positive N-degree coefficient vanishes. The quotient polynomial is unique and independent of the chosen complement. Apply the same statement to all independent spacetime jets and boundary variables if the finite polynomial presentation includes them; integration-by-parts/total-derivative equivalence requires a separate boundary law. Vanishing at one configuration or in Y alone is insufficient. For example Y(x,z)=x but P=z² has nonzero derivative 2z and does not descend; no scalar z can be removed. This proves a usable whole-action criterion, not that the actual physical coefficient kernel satisfies it.

## S120:D94 — varying-normal Schur image (analytic only)

For a finite full Hessian K(t)=[[A(t),B(t)],[C(t),E(t)]] on a genuinely supplied split, the open domain det E(t)≠0 has exact stationary lift [1;-E^{-1}C] and effective coefficient S(t)=A-BE^{-1}C. The complementary Euler equation determines the eliminated coordinate uniquely; substitution gives the kernel isomorphism as in C1. Differentiation yields

S'=A'-B'E^{-1}C-BE^{-1}C'+BE^{-1}E'E^{-1}C.

Thus an affine source can have a rational, not merely quadratic, effective image when its normal block varies. The inverse derivative follows by differentiating EE^{-1}=1. Singular strata remain outside this inverse theorem, not outside the field space. For a full alternating Hessian an invertible eliminated block has even dimension. No physical heavy split, gap, inverse or EFT truncation is adopted, and higher scalar interactions cannot be removed by declaring only a renormalizable catalogue.

## S120:D95 — simultaneous finite gluing (analytic only)

On a supplied cover/category of invertible atlas changes, let psi_i=T_ij psi_j and T_ik=T_ij T_jk on triple overlaps. Local full Hessians define one scalar-valued quadratic action iff H_j=T_ij^T H_i T_ij, with corresponding domain/field equations. Congruence composes in the same ordered product, proving sufficiency; independent odd generators prove equality of alternating coefficients is necessary. Nonalternating raw B is determined only modulo its symmetric transpose part by the odd action. If the action is line-valued, the line transitions enter this equation and must themselves satisfy their cocycle; a local scalar presentation does not select a global volume/determinant section. A rank-losing P7 arrow is not an invertible atlas transition and instead requires actual radical/descent conditions. No actual source cover, line or P7 comparison is supplied by this theorem.

## Scope of the strongest new theorem

D89–D90 construct a nonempty, finite, equipped source-profile action/real-structure/operator diagram, independent of a desired invariant kernel. They remove a real type error: full nonlocal coefficient transfer need not be modelled by scalar profile C1 inputs. D91–D95 are additional conditional analytic implications at printed hypotheses. None is a classification of all authorized completions or an actual six-packet physical construction. Their implementations, analytic proofs, finite examples and physical identification are four different scopes.

## Mandatory decisions

- **T12819:** UNRESOLVED_ACTUAL_SIX_PACKET. The finite D89–D90 class is a parameterized equipped subclass, not a fully sourced six-packet theorem.
- **T13331:** UNRESOLVED_FAMILY_SELECTION. Actual V_phys, both U comparisons, sufficient nonempty physical eligibility, uniform physical three and common [B] are not proved. No eligibility-preserving independence claim is made.
- **T14995:** FULL_S_UNPROVED. Same-object gauge/marking/ordinary-Weyl/fold/J/domain/mirror/one-Higgs/whole-action/global arrows are not all available.

S_alg remains scoped to the earlier algebraic constructions; no new complete S, complete S[E], SP1, C or A_source is proved. Symmetry-allowed A_allowed is not the actual coefficient image. The arbitrary equipped examples here are not complete S[E].

## Four original conclusions — separate

1. Original full P7 remains UNREPAIRED 15:0/DNT; no rank-losing arrow is deleted.
2. Original fixed-(A,J) AD150 with n>0 retains 12n≤rank_C(L+R−LR)≤24n<32n, including its allowed entangled J scope.
3. Native AD229 induction remains unproved; no imported E8 identification is adopted.
4. Completed-S-only equipment elimination remains unproved; the new supplied J/G/D/frames/normalization are retained equipment, not removed by not naming them.

## Architecture and acceptance boundary

The sole new registered family is LocalCarrierAtlas.full-source-fermion-action-s120. It is initialized on owner.session115.session116.session117.session118.session119.session120 before the existing carrier snapshot and single algebra.register loop. It uses the existing Qi arithmetic, source I/R, inverse, MathTool and Session105TypedGraph transfer; no new frame type, sign engine, dispatcher or event hook exists. The existing Session107FluctuationMap.Frame is not reinterpreted as an arbitrary q-dimensional physical frame: its separate internal-module hypotheses are not supplied here. All 115 inherited graph keys remain, with one new key.

Runtime status and counts are exclusively those in VERIFICATION_S120.json. No old acceptance cohort is invoked. Analytic D91–D95 are not represented as Java production implementations or physical proofs. The complete 4096-obligation mandate is not declared discharged by this finite family.
