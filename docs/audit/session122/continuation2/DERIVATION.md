# S122 continuation2 — native configuration isotropy and source Hom action

Starting commit: `72fbca6cd0900a270db8313e8c61be34c3b7b9ef`.
This construction uses **no supplied links, Wilson matrix, charge table, gauge
basis, preferred dimension or additional physical law**. It consumes the actual
S118 generated-source object, the original S85/S86 pure-spinor labels, the S109
compact Spin(10) representation and the original S109 annihilator projectors.
The core remains a working assumption. The question of which background should
be fixed by a physical gauge group is separate from these exact isotropy results.

## T15645. Three actual native stabilizers and their phase quotient

Let p_v be all the actual nonzero source vectors in S+=Lambda-even C5, not their
orthogonalized replacements. Let W=span{p_v}, with the identical S118 pivot span
E and left inverse R. On the original real compact D5 action define

- g_point = {X : X p_v=0 for every v};
- g_ray = {X : X p_v in C p_v for every v};
- g_span = {X : X W subset W}.

They are computed as complete real-linear kernels in the same 45 native generator
coordinates. This is the DIAGONAL native Spin action already used on the cochains, not a
claim that all independent vertex-wise gauge transformations have been computed.
The extra ambient scalar iI in the older 46-dimensional triple
algebra is **not** included. No generated or accepted gauge algebra is input.

**Theorem 1 (projector equivalence).** g_ray is exactly the simultaneous
stabilizer of the actual native L_v annihilator projectors in the corresponding
vector representation. In particular, this is not an inference from a polar
connection or an arbitrary choice of its completion.

*Proof.* Clifford covariance gives
`[rho_S(X),gamma(u)] = gamma(rho_V(X)u)`. If X p is proportional to p, every
u annihilating p has rho_V(X)u annihilating p, so L_p is invariant. Conversely,
if L_p is invariant, gamma(u) Xp=0 for every u in L_p. The common spinor kernel
of a maximal isotropic annihilator is the pure-spinor line Cp. Hence Xp belongs
to Cp. Since the vector action is skew-Hermitian for the existing native h,
invariance of L_p is equivalent to commuting with its h-orthogonal projector.
Production solves BOTH systems and checks complete image equality. The verifier
independently rebuilds L_p as the kernel of the bit-Clifford annihilation map.

**Theorem 2 (phase characters).** There are uniquely determined real-linear
characters lambda_v:g_ray->R with Xp_v=i lambda_v(X)p_v. Their combined map
lambda has kernel g_point. Also lambda_v=lambda_w whenever
`<p_v,p_w> != 0`, so rank(lambda) is bounded by the number of connected components
of the native **Gram graph**, not the number of connected components of the A1
source graph. Every character vanishes on [g_ray,g_ray].

*Proof.* Skew-Hermiticity forces the eigenvalue to be imaginary. Its unique value
is `<p_v,Xp_v>/<p_v,p_v>`. Acting with [X,Y] on a ray gives zero because the two
scalar actions commute. Metric invariance gives
`i(lambda_w-lambda_v)<p_v,p_w>=0`. These identities prove the kernel, graph and
abelian-quotient assertions. They also show that independent arbitrary phase
parameters must not be assigned to nonorthogonal source rays.

Actual brackets and complete center/derived spaces are obtained using the
EXISTING native D5 bracket and ExactLieAlgebra.subalgebra/centre/derived engine.
The new code is a source-specific construction, not another general Lie engine.
The matrix embedding proves inherited Jacobi; the simple reference case also
executes the existing exact Jacobi routine. Zero-dimensional kernels are retained.

## T15646. The induced action on the SAME source-generated Hom carrier

The existing S118 carrier is Hom(W,S+) with coordinates C of shape 16 by rank(W):
its label evaluation is `C I^T`, where I is the old source-profile inclusion.
The original left-only Spin action on C is unchanged.

For X in g_ray, W is invariant. Put X_W=R X E. There is also a different,
canonical **conjugation** action of the configuration stabilizer:

```text
L_X(C) = X C - C X_W.
```

**Theorem 3.** This is a representation on the entire old Hom carrier; the seed
inclusion E is fixed, and its complex trace is

```text
tr_Hom(L_X) = rank(W) tr_S+(X) - 16 tr_W(X_W)
            = -16 tr_W(X_W).
```

*Proof.* E X_W=X E follows from actual invariance, so X->[X_W] is a Lie
representation. Expanding commutators gives [L_X,L_Y]=L_[X,Y], and L_X(E)=0.
The elementary matrix basis of Hom gives the trace formula; native D5 matrices
are traceless. No field slot is discarded and no invariant seed line is renamed
a physical singlet. If the Gram graph is connected, X_W=i lambda(X) I_W, making
the action a uniform character twist of rank(W) copies of the spin action.
Nonzero trace then distinguishes it from the old trace-free left-only action.
This is not a claim about physical chirality, anomaly cancellation or gauging.
The two mathematically different actions are not silently identified or adopted.

**Positive multiplicity/character decomposition.** Let W_c be the span of the
labels in native Gram component c, with r_c=dim W_c. Distinct W_c are orthogonal
(otherwise a Gram edge would join the components), so W is their direct sum.
The phase theorem gives X|W_c=i lambda_c(X) I. Therefore the complete conjugation
module decomposes as `Hom(W,S+) = direct_sum_c (S+ tensor chi_c^-1)^{r_c}` at the
infinitesimal level. In particular its restriction to the DERIVED algebra is
exactly rank(W) copies of the existing native spin representation: every lambda_c
vanishes on the derived algebra, so its action on W is ZERO. This is genuine
algebraic multiplicity universality for the COMPUTED native derived algebra,
without supplying a family factor or a charge. It is not a physical family-three
selection. All possible source-dependent twists occur in the center characters.
For the reference pencil the common 11-dimensional derived algebra is precisely
the shared su2+su3 part; the differing one-dimensional central embeddings are the
remaining distinction between the raw and marked gauge candidates.

**Theorem 4 (actual native arrows).** Let f:K_from->K_to be an existing
label-preserving S109 arrow, and use its identical S118 generated-source arrow.
Then g_to is a subalgebra of g_from. Its inclusion J and the old multiplicity
pullback A_f satisfy `lambda_from J = A_f lambda_to`. The seed-span inclusion is
exactly the transpose of the **existing** S118 family map, not a new transporter:

```text
B = R_to E_from = old_family_map^T
E_to B = E_from
X_W_to B = B X_W_from.
```

Consequently C_to->C_to B intertwines the two conjugation representations.

*Proof.* Every source label equals its image target label, so preserving all target
rays preserves all source rays and their characters pull back. The original label
square and pivot retractions give E_to B=E_from and B=old_family_map^T. Apply the
same native X to this identity and use the seed-span actions. This proves the
Hom square. The maps compose by uniqueness of their actual coordinate embeddings.
This finite contravariance is not AD229 induction or an all-P7 physical transporter.

## T15647. Native raw edge versus the existing marked-pair algebra

For an actual A1 edge (p,q), keep three DIFFERENT equations:

1. preserve the two original rays Cp,Cq;
2. preserve Cp and the orthogonalized ray Cq_perp;
3. fix the vector p and preserve Cq_perp.

The last algebra is compared with the actual gDoublePrime returned by the
EXISTING Session88Clifford.chainAt/BiCayleyStandardModelChain, converting its
operators back into the SAME native 45-coordinate representation. Full image
equality is required; matching dimensions is not accepted. The common algebra
and all marked-versus-raw/source failure maps are computed, not guessed.

**Reference calculation (a finite exact distinction, not a physical no-go).**
The original CX-LINE4 labels are `1, 1+e12, 1+2e12, 1+3e12`.
Use the first actual edge. Nonorthogonality forces equal ray characters on
1 and e12. In the standard compact u5 oscillator notation, preserving their
orthogonal rays gives u2+u3. Preserving the RAW nonorthogonal rays additionally
requires tr(A_2)=0, giving su2+u3 (dimension 12). The existing MARKED reading
requires tr(A_2)+tr(A_3)=0, giving s(u2+u3) (also dimension 12). Their intersection
has both traces zero and dimension 11. The orthogonal-ray algebra has dimension
13. Thus the two 12-dimensional embedded representations are NOT interchangeable.
Their distinct centers act differently on the native spinors. This is stronger
than a failure of literal embedding equality: on a one-dimensional center the
quantity `tr(Z^4) / tr(Z^2)^2` is invariant under change of representation basis,
nonzero central normalization and any Lie isomorphism. The reference raw center
has value `7/48`, whereas the existing marked center has `19/120`. Both numbers
are computed from the actual central matrices using the existing exact Lie engine,
not supplied as charges. Hence these two native 16-dimensional representations
cannot be identified even by a different normalization or an abstract Lie
isomorphism. This does not rule out another physical gauge/source reading.

For the full CX-LINE4 configuration, g_point has dimension 11, g_ray 12 and g_span
15. The ray character has rank one. Its nonzero induced-Hom trace is an exact
representation invariant distinguishing the conjugation action from a trace-free
left-only spin representation. It is not a computed physical anomaly, nor proof
that no other CCDR completion can yield the SM. Orthogonal native edges are also
retained, where the marked algebra really is a subalgebra of the raw-ray algebra.
Reversing an edge preserves raw isotropy but need not preserve the marking.

**Constructive source-object characterization.** The marked algebra is exactly
the compact stabilizer of `(p, span{p,q})`: it fixes the FIRST vector but only the
TWO-DIMENSIONAL source pencil, not the second raw ray. Indeed a unitary operator
fixing p and preserving that pencil preserves its orthogonal complement Cp_perp
inside the pencil; the converse is immediate. Thus forgetting the second ray from
`(p,[q])` to `(p,span{p,q})` enlarges the reference 11-dimensional vector/ray
stabilizer to the existing 12-dimensional marked algebra. This uniformly explains
which source object supports the old SP1 result without inserting a gauge basis
or charges. It is not an adoption that the physical source is this forgetful flag,
or that an operationally active edge is already its physical gauge selector.

## Verification and scope

Controls are written alongside implementation and run only at the final gate.
The new gate evaluates the entire ORIGINAL 16-object S85/S86 catalog, not just
one favorable edge. Independent Python reconstructs exterior creation/annihilation,
original chart exponentials, maximal-isotropic projectors, all full stabilizer
kernels, phases, center/derived, Hom action and native arrow squares. It rejects
same-dimension replacement of the marked algebra by the raw one, among other
corruptions. See VERIFICATION.json for actual epochs/results, not assumed passes.

Three operations are registered on the SAME S120 owner using the existing source
carrier, MathTool and typed-flow graph:

- native-source-isotropy-s122-c2
- native-isotropy-restriction-s122-c2
- native-edge-isotropy-s122-c2

No source background, phase convention, dynamics, Lorentz signature, field
quotient or gauge group is adopted. Existing links/Wilson work is untouched.
Physical gauge selection, eligible family-three and the complete native source
comparison remain unresolved. P7 remains UNREPAIRED 15:0 / DNT; fixed-(A,J), n>0
AD150 remains `12n <= rank_C(L+R-LR) <= 24n < 32n`; native AD229 induction and
completed-S-only equipment elimination remain unproved. STRICT/AD94 governs,
AD85's separate clause is pending, effective AD224-237 are unchanged and AD238 is
unused. The local sequential operational q_source reading is unchanged. Original
4096 obligations/2207 references are preserved with zero new full physical closures.
Next unused on this branch: T15648.

From the same repository root and provisioned environment, reproduce with a NEW
evidence directory (explicit incremental build cache reuse, not a clean build):

```sh
export JAVA_HOME=/tmp/ccdr-java-toolchain/jdk
export PATH="$JAVA_HOME/bin:/tmp/ccdr-java-toolchain/maven/bin:$PATH"
export MAVEN_OPTS=-Xmx768m
export PYTHONPYCACHEPREFIX=/tmp/s122-c2-recheck-pycache
python3 tools/session122/verify122_c2.py \
 --evidence /tmp/s122-c2-recheck --build /tmp/s122-baseline-build \
 --m2 /tmp/ccdr-java-toolchain/m2
```

No full-module, CI, Lean or Java8-runtime pass is asserted. Older failed/partial
module epochs remain historical, not acceptance of this continuation.
