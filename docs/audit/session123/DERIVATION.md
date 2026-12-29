# Session123 — native character, anomaly-filter and global-kernel theorems

## Result and logical scope

This continuation derives three results on the **actual existing S109/S118/S122
source**, without charge, gauge-basis, scalar, family-number or field-table input:

1. Complete linear/cubic trace tensors on the original full source-generated
   `Hom(W,S+)` conjugation representation; an exact greatest trace-free-subalgebra
   theorem when the native Gram graph is connected.
2. A canonical character twist recovering the existing, mathematically different,
   left-only action. No determinant root, arbitrary phase or new family factor
   is chosen.
3. The **full global representation kernel**, not just a Lie algebra calculation:
   the conjugation action factors faithfully through `G_ray/Z(Spin(10))`, whereas
   the left-only action is faithful on `G_ray`. The character twist is already
   global on this native Spin-level stabilizer, but cannot descend through the
   first quotient. Using it on bundles for THAT quotient requires a lift.

Theorems are structural. Interpreting the ungraded traces as four-dimensional
same-chirality complex-Weyl anomalies is **CONDITIONAL**. Neither physical
chirality nor an action/background selection rule is adopted. A complete
Standard Model derivation is **NOT_DERIVED**. In particular, trace cancellation
alone does not select which of these two representations describes fields.

Baseline: `b5a6450dc4cd123c876fe92e3cc0b2163e0c4711`, tree
`aee3aa8b77c2cbf9224b9aea8a140cc2ffa67e5b`. This is the actual fetched public
`ccdr-derivation-audit` head at initialization. It is tree-identical to retained
local S122 tip `f13739430c8d4ba7173381c907984210a9da750a`, not ancestry-identical.
The latest S122 continuation2 ledger, not the earlier core handoff, supplies
next task **T15648**. No historical task is reused.

## Exact parents and provenance

Let `S=S+=Lambda-even C^5`, with the SAME compact Spin(10) action `rho` represented
by the existing 45 products in `Session88Clifford.kS()` and verified by
`Session109SourceMultiplicity.Spinor`. Let `p_v` be the original nonzero S85/S86
source vectors, `W=span{p_v}`, `r=dim_C W>0`, and `E,R` the existing S118 pivot
span and retraction. Nothing is orthogonalized before choosing the source.
The old S122 result computes

`g_ray={X : X p_v in C p_v for every v}`, `Y_X=R rho(X) E`,

and the actual representation on the FULL carrier

`L_X(C)=rho(X) C-C Y_X`, `C in Hom(W,S)`.

These labels, ambient action, parent identities and seed-span maps are NATIVE
existing inputs; restrictions, traces, character and kernels are DERIVED.
The group character used below is unrelated to the core saturation functional
`chi_D^sat`; no update or saturation law is changed.
The uniform complex-Weyl interpretation is a stated conditional READING, not a
supplied physical grading hidden in the constructor. The new operation does
not consume the equipped S120 metric/J/Wilson/grading as a physical selector.

## T15648. Full trace theorem and greatest local-trace-free subalgebra

### Proposition 1 — exact factored traces, arbitrary finite representations

Let `A_a` act on an n-dimensional space and `B_a` on an r-dimensional space.
No commutativity or semisimplicity assumption is needed for the trace identity.
On `Hom(B,A)`, set `T_a(C)=A_a C-C B_a`. Write

`a_a=tr A_a`, `b_a=tr B_a`,
`qA_ab=tr(A_a A_b)`, `qB_ab=tr(B_a B_b)`,
`dA_abc=tr(A_a{A_b,A_c})`, `dB_abc=tr(B_a{B_b,B_c})`.

Then

```
tr T_a = r a_a - n b_a,

tr(T_a{T_b,T_c}) = r dA_abc - n dB_abc
 -2(qA_ab b_c + qA_ac b_b + qA_bc b_a)
 +2(a_a qB_bc + a_b qB_ac + a_c qB_ab).
```

**Proof.** Vectorize `C` to obtain `T_a=A_a tensor I-I tensor B_a^T`.
Expand the two ordered triple products, use `tr(U tensor V)=tr U tr V`, and
cyclicity of trace. Symmetrization retains the reversed right-product order.
No kinetic/Wilson/zero-mode relation is used. The new helper in the EXISTING
`Session121GradedAnomalies` engine evaluates these formulas without materializing
a second large representation engine. JUnit checks all components against
explicit noncommuting rectangular Hom matrices; Python instead constructs the
actual elementary Hom action and directly multiplies its sparse matrices.

### Proposition 2 — native half-spin linear and cubic tensors vanish

For the actual compact D5 action on `S`, `tr rho(X)=0` and
`tr rho(X){rho(Y),rho(Z)}=0` for all `X,Y,Z`.

**Proof.** On a Cartan subalgebra the Fock weights are the half-sign vectors in
five axes of fixed parity. A monomial of total degree one or three involves,
after cancelling squares, fewer than all five sign coordinates. Its sum on the
fixed-parity sign set is zero: flip one involved and one uninvolved sign, or
use the corresponding character sum. Thus the trace-linear and trace-cubic
invariant polynomials vanish on the Cartan. Every element of a compact Lie
algebra is conjugate to a Cartan element. Polarization gives the whole symmetric
trilinear tensor. This is a proof for the native representation, not an inference
from a physical particle table. Production also computes all tensor components
on every actual source stabilizer; the independent verifier rebuilds the action
from bit creation/contraction operators.

### Theorem 3 — a connected native Gram graph forces an exact obstruction

Define the Gram graph by `<p_v,p_w> != 0`. If it is connected, the source ray
stabilizer has a single real character `lambda` with

`rho(X)|W=i lambda(X) I_W`.

Consequently

```
tr_Hom L_X = -16 r i lambda(X),
ker(tr_Hom L) = g_point,
tr_Hom L_X^3 = r[ -3 i lambda(X) tr_S rho(X)^2
                              +16 i lambda(X)^3 ].
```

The last expression is a cubic trace, not the twice-cubic polarization convention
used by `HomTraces.cubic(a,a,a)`.

**Proof.** S122's metric identity forces equal eigencharacters at each nonzero
Gram edge; connectivity gives a common character. Since source labels span W,
the restriction is exactly the scalar displayed above. Proposition 1 and
Proposition 2 give the trace identities. The nonzero factor `16r` implies that
the full mixed trace vanishes precisely when the character vanishes, which is
exactly the S122 point stabilizer. There `Y_X=0`, so the entire restricted cubic
tensor is `r` times the native spin tensor and vanishes.

It follows that `g_point` is the **greatest**, by inclusion, Lie subalgebra on
which BOTH ungraded trace tensors vanish. Indeed every such subalgebra lies in
the linear-trace kernel, while the whole kernel has zero cubic tensor. This is
stronger than testing one preferred generator or merely showing a candidate
works. The kernel is an ideal because trace vanishes on commutators.

**Stronger cubic-only criterion.** Compactness supplies an additional shortcut:
`-tr_S rho(X)^2 = ||rho(X)||_HS^2 >= 0`. Therefore the diagonal cubic is

`tr_Hom L_X^3 = r i lambda(X) [3 ||rho(X)||_HS^2 +16 lambda(X)^2]`.

The bracket is strictly positive whenever `lambda(X)!=0`. Hence the cubic
functional ALONE vanishes on X exactly when lambda(X)=0. By polarization,
`g_point` is also the greatest subalgebra on which the entire cubic tensor
vanishes, without using the mixed-gravitational linear condition. This is a
corollary of the already implemented complete trace formula and native compact
Hermitian action, not a claim inferred from a finite sample. Its executable
positive-factor checks are recorded in `evidence/CUBIC_PHASE_POSITIVITY.json`.
The positive Hermitian norm here is native mathematical equipment, not a newly
selected physical spacetime or field metric.

**Conditional no-go.** If all of `Hom(W,S)` were interpreted as complex Weyl
fermions of one chirality, with exactly this conjugation action and no additional
fermions/inflow/cancellation mechanism, the full ray algebra with `lambda != 0`
could not be locally anomaly-free: the cubic condition alone already excludes
its nonzero phase direction. No physical gravitational-source identification is
needed for that conditional cubic obstruction. In the actual reference pencil, the 12-to-11
trace-kernel reduction removes its phase direction, not an unwanted fermion.
This does NOT prove that CCDR cannot yield hypercharge by another source action.
No production constructor deletes the direction or a field. Adding a positive
number of identical same-chirality copies only multiplies these nonzero traces;
it cannot repair this phase anomaly or select a positive family number. This
statement does not concern adding different representations or opposite chirality.

**Disconnected inputs.** In general
`W=direct_sum_c W_c`, `Y_X|W_c=i lambda_c(X) I`, and
`tr L_X=-16i sum_c r_c lambda_c(X)`. Different components can cancel in this
linear sum while leaving cubic traces. Production solves the entire actual
linear kernel, evaluates the complete cubic tensor there and reports whether
that ideal is the greatest locally trace-free algebra. It never substitutes a
mean phase for an independently justified common character. The untwist operation
rejects every disconnected input, even if a special extra theorem could exist.

## T15649. Canonical untwist and exact global representation comparison

### Theorem 4 — character untwist is intrinsic, but changes representation

Under Theorem 3's hypotheses define

`L'_X(C)=L_X(C)+i lambda(X) C`.

Then `L'_X(C)=rho(X)C` for EVERY full coefficient C. Thus the old S118 left-only
action is recovered exactly, not just by matching dimensions or characters.
All its ungraded linear/cubic tensors vanish. Among scalar infinitesimal
character twists of L it is uniquely characterized by zero full linear trace:
if `L+c(X)I` is trace-free, then `16r c(X)=16r i lambda(X)`.

This is NOT coordinate equivalence. A nonzero linear trace cannot be changed to
zero by similarity. It is tensoring by a genuine one-dimensional representation.
The source-native construction supplies that representation; it does not prove
that tensoring is the physical field rule or preserves the existing S120 action.

### Theorem 5 — integration needs no arbitrary determinant root

Let `G_ray={g in Spin(10): rho(g)p_v in C p_v for every v}` and
`G_point={g:rho(g)p_v=p_v for every v}`. These are the labelled (not label-permuting)
compact stabilizers of the SAME source. If the Gram graph is connected, there is
a continuous group character `chi:G_ray->U(1)` such that

`rho(g)|W=chi(g)I_W`, `ker chi=G_point`.

**Proof.** Unitarity forces unit-modulus eigenphases. Preservation of every nonzero
Gram pairing makes them equal on edges and hence everywhere. Their common value
is multiplicative and continuous, for example by evaluating it on any fixed
nonzero label. Its kernel is exactly vector fixing. No root of `det_W` is selected.
Tensoring the conjugation representation by chi gives the left-only action on
ALL group elements, including disconnected components.

Uniqueness from the infinitesimal trace condition holds on the identity component;
on a disconnected group it holds only up to locally constant characters. The
canonical chi above is nevertheless defined on the whole labelled stabilizer.

### Theorem 6 — full global kernel, including disconnected/zero-Lie cases

For ANY nonzero source span W (Gram connectivity is unnecessary), the full
conjugation representation

`R(g)C=rho(g) C (rho(g)|W)^-1`

has kernel EXACTLY `Z(Spin(10))`. The effective mathematical group is therefore
`G_ray/Z(Spin(10))`. The left-only representation on the same coefficient carrier
is faithful on `G_ray`. These are complex-linear labelled stabilizers inside
Spin(10); a label-permuting, Pin or antiunitary enlargement is a different group
and is not asserted to have this kernel.

**Proof of completeness, not finite sampling.** If invertible A,B satisfy
`AC=CB` for every rectangular C, elementary matrix units force A and B to be the
same scalar. Thus an element in `ker R` acts by a scalar on the whole native S.
The native half-spin representation is faithful: its nonzero differential on the
simple Lie algebra so(10) is injective; its group kernel is discrete and central;
and the four central elements have distinct half-spin matrices. To see the last
claim and identify the center directly, use the Spin double cover of SO(10): a
central element maps into `{I,-I}`, with preimages `{1,-1}` and `{Omega,-Omega}`.
The ordered ten-axis Clifford volume Omega covers `-I`, has `Omega^2=-1`, and acts
on S by a primitive fourth-root scalar. These are all central elements. Their
four matrices are distinct, so the half-spin group kernel is trivial. If rho(g)
is scalar, faithfulness implies that g commutes with every Spin element and hence
is central. Conversely all four central elements preserve every source ray and
act on S and W by the SAME scalar, so all act trivially on Hom. This proves both
inclusions, and applies even when the computed stabilizer Lie algebra is zero.

In particular the two global representations are NEVER equivalent for nonzero
W: their kernels differ. This remains true when the infinitesimal common
character vanishes or the source stabilizer Lie algebra is zero. Local trace
cancellation or equal local actions therefore cannot identify their global
forms. This is a global invariant comparison, not a claim of global anomaly.

Production constructs Omega by multiplying the SAME five disjoint native
`Gamma_a Gamma_b` matrices, derives its finite order and checks its full source
restriction. Python reconstructs all ten gamma matrices independently and checks
finite center action on EVERY elementary Hom coefficient. The universal kernel
claim rests on the proof above, not on enumerating four good cases.

### Corollary 7 — the local trace repair does not descend through the old quotient

When the Gram graph is connected, `chi(Omega)` is the same primitive scalar as
`rho(Omega)`, so chi is nontrivial on `ker R`. Hence chi, and the faithful
untwisted left-only action, do **not** descend to `G_ray/Z(Spin(10))`.
A global use of that untwist on bundles for the effective conjugation group needs
a lift or other explicitly proved global replacement. Local anomaly repair is
therefore NOT a proof of physical global consistency. In particular it cannot
silently fix the physical quotient, Weyl measure, or a global anomaly.

The native Spin-level action and character in Theorem 5 are already global.
Corollary 7 is NOT a theorem that quotient bundles fail to lift, nor that existing
source arrows lack their already-specified Spin lifts. It concerns descent of a
representation through a particular effective quotient. Bundle-lift existence,
uniqueness and physical selection depend on the actual base and bundle; the
older X19 slab-spin result retains its own scope. No new physical lifting
obstruction is asserted for an unspecified spacetime.

This gives an exact finite central-charge distinction (trivial on the Hom center,
primitive on S), not a complete hypercharge lattice or an SM Z6 quotient.

## T15650. Implementation, independent controls and limits

The existing pipeline remains
`Algebra -> same CCDRSession120Operations owner -> MathTool -> Session105TypedGraph`.
Three genuinely typed operations are added:

- `native-source-character-traces-s123`;
- `native-source-character-untwist-s123`;
- `native-source-global-kernel-s123`.

The exact required-graph inventory is enlarged, not weakened. No new registry,
arithmetic, general Lie, spectral or wrapper execution engine is introduced.
`Session121GradedAnomalies.HomTraces` extends its existing trace engine with the
factorization of the same functionals; the earlier graded request/result path is
unchanged. The source-specific new class consumes actual S122 parents only.

The native verifier rebuilds original chart exponentials, annihilator projectors,
full isotropy kernels, phases and seed actions through the earlier independent
bit-Clifford reconstruction, then constructs full elementary Hom matrices and
multiplies them directly. It checks the complete original 16-object catalog,
actual trace-kernel image, all cubic components, canonical twist and global
central matrices; corruption controls alter inputs and outputs. The verifier
checks the exact linkage of its two exported kernel-coordinate matrices and also
accepts a consistently invertible rebasing; it does not confuse equal subspaces
with coordinated certificate data. All original configurations have connected
Gram graph. Separate `TRIVIAL_WITNESS` controls in `DISCONNECTED_CONTROLS.md`
show that point/trace-kernel equality can fail and zero linear trace can coexist
with nonzero cubic trace when that hypothesis is removed. These are not extra
physical source configurations or a claim of Java disconnected-constructor
coverage. Actual commands,
counts, failed epochs (if any), logs and exclusions belong to VERIFICATION.json.

## Adaptive outcome and preserved gates

The S122 raw/marked moment distinction made another preferred-SM-generator search
redundant. The new common-character theorem now resolves the exact relation
between the two existing source actions, proves the scoped one-chirality
conjugation obstruction, and exposes its previously missing global lift condition.
Repeating conditional overlap calculations would not answer that question.

No global physical selection theorem is claimed. Native local state/update,
source geometry/domain/fields/J and the physical gauge representation remain the
common upstream blockers. Metric/real-structure/Wilson equipment is not eliminated
by these representation results. No numerical predictions or physical rates are
introduced. The local asynchronous one-dimension-at-a-time saturation mechanism,
`chi_D^sat -> 1` (not rank-one purity), remains untouched.

Separately unchanged: P7 `UNREPAIRED 15:0 / DNT`; original fixed-(A,J), n>0 AD150
`12n <= rank_C(L+R-LR) <= 24n < 32n`; native AD229 induction and completed-S-only
equipment elimination unproved. STRICT/AD94 governs, AD85 remains separately
pending, AD224–237 retain their effective scopes, AD238 remains unused. No author
adoption, extension-status change or new physical premise is made. All 4,096
inherited obligations and 2,207 references remain unchanged; zero complete
original physical obligations are discharged. New supporting partial mappings
are append-only and are not promoted to full original closures.
