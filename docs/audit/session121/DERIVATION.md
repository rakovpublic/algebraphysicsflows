# Session121 — executable simultaneous finite-action symmetry

## Scope and terminal physical status

`UNRESOLVED_ACTUAL_SOURCE[physical_carrier,represented_overlap,complete_off_shell_fields,physical_J_pairing,global_realization,physical_source_to_P7]`.

The new operations compute two maximal real linear solution spaces and the strict space's actual represented Lie algebra, plus graded local anomaly traces. They do **not** identify these finite spaces with the physical source, construct a gauge connection, establish spacetime-local gauge invariance, select physical chirality/families/one Higgs, or prove global consistency. This is not `SM_STRUCT_DERIVED`, a source-relative conditional SM theorem, or a mathematical underdetermination result.

## Same object, not independent attractive sectors

The input is the existing `Session120ScalarActionRadical.Request`: one private-parent full S120 finite action, all its affine operator coefficients on the identical source/domain, the same represented J/pairing/frame/normalization, a real symmetric scalar kinetic matrix K, and the complete supplied polynomial V. Every original odd coefficient and every original real scalar remains present. No scalar-action quotient is taken.

Write D(phi)=D0+sum_a phi_a Da; H_a=alpha(B_a-B_a^T), B_a=M^dagger G D_a, and E for the actual framed profile inclusion. Its existing retraction T gives P=ET. X is a general block-local complex matrix on the full coefficient carrier, not a list of proposed gauge generators. S is a general real matrix on **all** scalar coordinates. The ambient real coordinates contain Re/Im of every local X entry followed by every real S entry. There is no gauge-algebra dimension input.

The action-only equations are:

- X^T H0 + H0 X = 0;
- X^T Hb + Hb X + sum_a Ha S_ab = 0 for every affine coefficient b;
- S^T K + K S = 0;
- sum_ab S_ab phi_b partial_a V = 0 as a complete polynomial identity.

The strict same-object equations append:

- [D0,X]=0;
- [Db,X]+sum_a Da S_ab=0;
- M conjugate(X)-XM=0;
- X^dagger G+GX=0;
- (1-P)XE=0.

Scalar kinetic and potential terms and every Yukawa/neutral contribution actually supplied among the affine coefficients are therefore constrained simultaneously. Unspecified gauge kinetic, boundary, gravitational, nonpolynomial and global terms are **not** silently asserted to be included. The strict D/J/G equations imply the odd-action equations at this scope; the latter are still assembled and independently checked, rather than relying on that implication as a success default. The profile condition preserves a candidate subspace; it does not authorize removing its complement.

## Maximality, closure and real form

For each ambient real matrix unit, production computes all defects using Qi. It assembles the exact real coefficient matrices of these equations, splitting complex defects into real and imaginary parts. Only identically zero equation rows are discarded, not failed generators. The exact kernels over Q, equivalently real solution spaces of these rational equations, are maximal within this explicitly stated block-local/linear transformation class. No claim is made about nonlinear or derivative-dependent symmetries.

The strict basis acts on both the actual full fermion carrier and scalar carrier. Every pair's **unprojected** commutator ([X,Y],[S,T]) must satisfy every strict equation. `Qi.solve` reconstructs it in the kernel basis; failure throws. Production then checks every structure-constant Jacobi identity, computes the center kernel and derived-algebra rank, and verifies ad-invariance of the real trace form

    g((X,S),(Y,T)) = -Re tr(XY) - tr(ST).

Exact positive-definiteness of this faithful invariant form certifies **compact type** of the resulting real Lie algebra. A failed positivity test reports `NOT_CERTIFIED_BY_TRACE_FORM`, not a theorem of noncompactness. The zero algebra is explicitly separate. No global group or quotient is inferred from this certificate.

These conclusions also follow analytically: the strict kernel is the infinitesimal stabilizer of the same finite tensors, equivariant affine operator, and profile subspace. Tensor and subspace stabilizers are Lie subalgebras. The computed bracket reconstruction verifies this statement for the actual supplied coefficients; Jacobi follows from associative matrix commutators and is checked again in the output basis. The trace identity tr([A,B]C)+tr(B[A,C])=0 proves invariance without assuming positive input metrics.

## Graded anomaly operation

A second registered operation accepts the actual symmetry result and a **supplied** complex-linear involution C on its entire fermion carrier. It rejects C^2 != 1 or failure to commute with any derived generator. It computes

    L_a = tr(C X_a),
    A_abc = tr(C X_a (X_b X_c + X_c X_b)).

The +/- eigenspace dimensions follow from ranks of 1+/-C. Production verifies full symmetry of A and the linear/cubic adjoint Ward identities. Zero/nonzero results are computed from the tensors, including a genuine nonzero chiral trace control. These are the local mixed-gravitational/cubic obstructions for a hypothetical 4D complex Weyl interpretation of that grading. This operation does not derive that interpretation, a physical Weyl quotient, reality/Pfaffian normalization, global anomalies, anomaly inflow, or a global gauge group. In particular, vacuous cancellation of a zero algebra is never an SM derivation.

## Existing execution path

The owner is still

`localCarrierDescent.session115.session116.session117.session118.session119.session120`.

`CCDRSession120Operations` adds typed carriers and unary operations to that same initialized owner. Existing extension discovery, `ConcreteMathematics`, `MathTool`, the `Session107TypedGraph` scenario nodes and `Session105TypedGraph.transfer` execute them. No second registry, dispatcher, algebra engine, Frame, event engine or descent engine was added.

Registered keys:

1. `same-object-action-symmetry-s121`: existing scalarInputs -> actionSymmetries.
2. `same-object-graded-anomalies-s121`: anomalyInputs -> gradedAnomalies.

All input equipment remains inspectable through the immutable parent chain; every result has a private constructor and defensive array access. Invalid generators are rejected rather than projected onto a wanted answer.

## Physical dependencies and unchanged historical results

The real physical geometry/operator and full field presentation must instantiate these constructors before their output can be interpreted physically. A physical scalar/gauge action may require a larger transformation class and further terms. Physical family eligibility, both comparisons with U, nonempty physical eligibility, common B and a source-authorized rank/uniqueness principle remain unresolved. The new code neither identifies q with a family count nor inserts a family value. Hypercharge/electric-charge normalization and particle content are not inferred from arbitrary eigenbases.

The four historical conclusions remain separate and unchanged:

1. Full P7: `UNREPAIRED 15:0 / DNT`.
2. Fixed-(A,J), n>0 AD150: `12n <= rank_C(L+R-LR) <= 24n < 32n`.
3. Native AD229 induction: unproved; no external E8 substitute.
4. Completed-S-only equipment elimination: unproved.

No manuscript, hard-core local/asynchronous sequential saturation principle, or AD224–237 decision was changed. Verification details and actual finite outputs belong to the execution receipt, not to an assumed Standard Model target table.
