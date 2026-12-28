# Session119 — post-freeze analytical scope checks

This note was written after source/freeze commits `4cfd60d0` / `9e8108f7`, while the final focused pair was running. It is **not** an as-used frozen input, not a new numerical acceptance epoch, and not counted in the independent finite identity totals. No production/test/driver/proof bytes bound by that freeze were altered.

## 1. Source locality is not spacetime locality

LOC119 concerns pointwise matrices indexed by the source vertices v. It does not say that an admitted four-dimensional gauge transformation must be constant in spacetime x. With a fixed source profile inclusion I and a common internal matrix g(x) at all source vertices,

`(g(x) Z(x)) I^T = g(x) (Z(x) I^T)`.

Thus every smooth spacetime-local represented gauge transformation acting identically on the source profiles preserves U. Its spacetime derivative produces the usual inhomogeneous gauge-potential law on the W factor when an actual gauge connection is supplied. Neither a physical connection nor gauging is selected by this observation; the existing ordinary finite-jet theorem is the appropriate conditional transfer.

The component-phase comparison in MET119 concerns independently acting **source/family component** phases. A common internal unitary on W remains unitary for a product metric h_W tensor H regardless of whether H mixes family components. Therefore the two-line phase result is not an obstruction to the diagonal represented GSM action and does not remove or select an SM gauge factor. It diagnoses the illegitimate inference that every pointwise domain stabilizer is automatically an intrinsic-unitary physical gauge symmetry.

## 2. Invariant restriction is not the only possible effective-field construction

LEAK119 gives necessary and sufficient conditions for a **literal invariant subspace restriction** of a specified source operator. Physical normal/internal effective reduction can instead involve elimination of equipped heavy variables. It would be incorrect to impose literal invariance as a new universal physical gate.

Reuse the existing supported-heavy-block/Schur mathematics. On an actual split domain, write an operator as

`D = [[A,B],[C,E]]`.

If the heavy block E is invertible between its specified domains and its inverse has the required regularity/boundary properties, the heavy equation gives chi=-E^-1 C phi and the effective operator is

`D_eff=A-B E^-1 C`.

When C is nonzero, the light subspace alone is not invariant. Nevertheless this equipped elimination can define a legitimate effective operator. Its source hypotheses are substantially different from selecting a projector and calling A the physical restriction. The inverse and the split must come from the actual source normal/operator law; no spectral window, gap or inverse is assumed merely to obtain three light families.

For a classical odd quadratic form, the complete coefficient matrix must retain its antisymmetry and the actual charge/density/boundary pairing. With blocks `[[A,B],[-B^T,E]]` and invertible antisymmetric E, the induced light coefficient is `A+B E^-1 B^T`, also antisymmetric. This is the ordinary Schur formula with its correct odd transpose convention, not a bosonic heat-coefficient calculation. A vanishing light-heavy coupling is not required; nor does this procedure erase independent physical fields from the original off-shell theory. It is a derived effective description at its stated domain and scale.

No new Schur solver or acceptance cohort was written. The actual source split/operator/domain is still missing, so this alternative is neither adopted nor advertised as a completed physical reduction.

## 3. A genuine odd seed comparison needs parity and parameter scope

The native p_v are even background spinors. They do not become odd fermions by closing their complex linear span. One can state a mathematically consistent odd comparison using an auxiliary Grassmann parameter eta: eta p_v is odd. But admission of one fixed eta times the seed is weaker than an off-shell field functor admitting arbitrary odd coefficients.

To use the generated-module containment argument physically, a source law would have to provide a parity-preserving comparison natural under changes of the allowed classical Grassmann coefficient algebra, or an equivalent specified odd-field convention. Under that premise, matrix closure and linearity extend the odd seed orbit to the corresponding odd coefficients on U. No such comparison is supplied here. This is not a demand for a quantum spin-statistics derivation; it is the elementary parity/domain distinction in the authorized classical odd convention.

## 4. Source identity and actual operator-domain equivalence

A finite pointwise intertwiner is insufficient for a global operator-domain equivalence even when it is an isometry. Let E:H_eff->H_src be a specified bounded Hilbert-space identification onto a closed candidate subspace and let D_src be a densely defined operator. A genuine restriction comparison requires

`E Dom(D_eff) = Dom(D_src) intersect im(E)`,

and `D_src E = E D_eff` on that domain, with the image invariant as required. If only inclusion of domains is proved, it is an operator embedding, not an equivalence. For a quotient or Schur reduction the domain statement must be reformulated for that construction rather than borrowed from an invariant-subspace theorem.

The distinction matters for normal boundaries: the same finite kernel may accompany different self-adjoint/skew-adjoint extensions or different global gluing. A finite family coisometry T does not select any of those domains. The accepted complete endpoint reduction remains available once actual connection, twist, parity and boundary data are supplied.

This observation introduces no demand to classify all spacetime PDE solutions. Species remain off-shell sections in the specified domain. It prevents only the promotion of a finite coordinate square into a full source-domain theorem.

## 5. Scientific boundary after these checks

These checks preserve two potentially useful routes: a literal invariant source-domain theorem using the exact leakage conditions, or an actually sourced effective elimination using existing heavy-block mathematics. Neither route presently supplies sufficient physical eligibility, uniform rank three or a selected common [B]. They also explain why the new multiplier/phase obstructions must not be promoted to universal physical no-go results.

The 6–10-hour mandate is not inferred from the frozen files, the number of obligations, the build duration or this note. Actual wall time and the absence of a separately measured pure-mathematics timer belong to the final handoff. No continuation is promised after delivery, and no claim of exhaustive mathematical impossibility or fixed-law underdetermination is made.

## 6. Further analytical result after the accepted pair: local family blindness

The following consequence was developed after the finite pair completed. It is analytical only: the pair is not rerun and is not claimed to accept a new numerical implementation of this theorem.

### 6.1 Label components and the local action factorization

Let the label-matroid components have profile factors F_c of ranks r_c. Their characteristic masks give the direct sum `F=direct_sum_c F_c`, with r_c equal to the number of pivot vertices in that component. The sum is algebraically direct even when it is not orthogonal for the intrinsic metric.

LOC119 says every pointwise internal operator preserving the entire generated U has the form

`direct_sum_c (g_c tensor 1_(F_c))`.

This follows not merely from a dimension count: the local entry functions are constant on each component, so on each source-supported profile factor the same internal matrix multiplies every family coordinate. In particular, on a connected label matroid every such local operator is `g tensor 1_F`. It is **family-blind**.

Any finite set of linear constraints built only from such operators on a connected component has common kernel

`(intersection_j ker g_j) tensor F`.

Finite sums and compositions remain family-blind. A source law of this particular kind cannot select a proper nonzero family subspace while retaining one complete internal W factor: if its common internal kernel is all W it retains all r families, and otherwise it changes the internal representation rather than selectively retaining three equivalent complete W families. This is a statement about these specified local constraints on this U, not every possible source constraint.

### 6.2 Intrinsic self-adjointness merges further components

Equip W with its existing positive Hermitian form h_W and F with the mathematical intrinsic H. For a componentwise local operator g_c, the adjointness equation in family entries i in c, j in d is

`H_ij h_W g_d = H_ij g_c† h_W`.

Diagonal entries H_ii>0 first force each g_c to be h_W-self-adjoint. Whenever H_ij is nonzero, the remaining equation then forces g_d=g_c. Therefore self-adjoint local preserving operators are constant on the **metric-connected groups** of matroid components. Conversely, this condition is sufficient by the same displayed entrywise equality.

For scalar local operators this reduces to the phase-generator equations already implemented: real values must coincide across every nonzero intrinsic cross-block. For the actual TWO source the two algebraic components are metric-connected, so every intrinsic-self-adjoint local preserving operator again acts as one common internal matrix tensored with the identity on the entire rank-three F. It cannot isolate the rank-one coloop by a self-adjoint local projection in this metric.

This is not a physical kinetic assumption: H is not promoted to the physical form. It diagnoses the combination of the proposed local-preserver route **and** a proposed intrinsic-self-adjoint identification. A different actual source metric, a nonlocal operator or a different admitted domain requires its own comparison.

### 6.3 Complete normal kernels retain the same family factor

Suppose an actually equipped normal Hilbert space H_0 and a closed operator A_0 with specified domain are given, and the source-normal operator/domain truly factor as

`A=A_0 tensor 1_F`, `Dom A=Dom A_0 tensor F`.

Because F is finite dimensional, taking any basis identifies A with r copies of A_0. Therefore

`ker A=(ker A_0) tensor F`.

This proof is complete for the unbounded-operator domain as stated; it is not a numerical cutoff or an index-only argument. The same statement applies separately to both normal parities when their domains factor. If a kept normal spin/Weyl mode is present once, its family multiplicity remains r. If it is absent, the result is empty rather than an alternative SM. A family-independent twist/boundary law does not break this factorization; a genuinely family-dependent one may, but cannot be inserted to obtain three.

Thus on the actual connected rank-two line or its refinement, a completely family-independent local normal route cannot yield exactly three equivalent complete families. On a rank-three plane it can retain three, but that is still not uniform physical rank-three selection, eligibility or common-[B] coverage. This preserves the mandatory unresolved decision rather than using one positive source address as the theorem.

### 6.4 Family-blind Schur elimination does not evade the result

The effective-field alternative in §2 avoids demanding literal invariant restriction. However, if its actual light/heavy split and all four operator blocks remain family-blind,

`A=A_0 tensor 1_F`, `B=B_0 tensor 1_F`, `C=C_0 tensor 1_F`, `E=E_0 tensor 1_F`,

with an actual domain-preserving inverse E_0^-1, then

`D_eff=(A_0-B_0 E_0^-1 C_0) tensor 1_F`.

The inverse identity follows componentwise on the specified finite family copies. Thus that source-justified style of heavy elimination preserves the same family multiplicity too. This is a consequence of the existing Schur reduction plus LOC119, not a new solver or a claim that physical effective reduction must be family-blind.

The exact remaining alternatives are source-defined nonlocal family operators, a source-defined different off-shell constraint/domain, actual family-dependent normal transport/boundary data, or actual additional source generators/interactions. No new physical choice of any of these is made. Failed family-blind routes neither prove physical underdetermination nor justify choosing a rank-three projector.
