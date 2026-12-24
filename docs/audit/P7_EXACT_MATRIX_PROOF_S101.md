# Exact finite-model P7 component certificate — T8321–T8330

## Scope and actual execution

The producer is the newly registered **LocalCarrierAtlas.p7-matrix-presentation** in the existing EquivariantLocalCarrierDescentAlgebra. Its implementation extends LocalCarrierDescentTheory and returns the existing typed InvariantPlaneVariety. No new algebra, registrar, holonomy, field, polynomial or decomposition engine was introduced. The older summary operation now points to this exact-presentation operation.

Accepted mathematical/test source: `7e37f3431d058fdba52381da277e6fcd42e131f3`. Actual Maven: **112 tests,0 failures,0 errors**, including9 P7 tests and the previous103 focused tests. Fresh same-input Session95Wedderburn.certify calls were compared with Session95Holonomy.cert for every actual component. Numerical observations contain the actual registered operation/run/input/output identity, not invented IDs on the legacy cached certifier. See P7_MATRIX_EXECUTION_S101.json and P7_MATRIX_OBSERVATIONS_S101.json.

The independent checker performs **7,809 exact checks on the actual17 components**, plus5,308 fresh exact checks on the prior spectral/reset/queue/history observations: **13,117 total**, not a sum of historical reruns. It imports no Java implementation or expected-value fixtures. Its field arithmetic uses rational mask coefficients, independent linear algebra and explicit projective equations. Its checks include generated algebra/product/* closure, independently solved commutant and centre, field square-class independence, native root Gram and pivots, cycle unitarity, central idempotents/ranks/block algebras, complete dimension vectors, all exterior-square minors and every exported ideal generator. Every nonempty variety component has an exact field point and an independently checked projective Jacobian tangent dimension.

## Exact mathematical presentation

The exporter reads actual Session94Kato.Comp objects, native root rref vectors, coefficient fields and cycle matrices. Field generators may be composite squarefree representatives (for example2 and6), not necessarily primes; the displayed independent square classes and mask multiplication determine the field. Complex conjugation fixes the positive real radicals and sends i to−i. Column coordinates give h(x,y)=conjugate-transpose(x)Gy and X*=G^-1 conjugate-transpose(X)G.

Coordinates p_ij,0≤i<j<5, follow lexicographic increasing pairs. The5 decomposability generators are p_ab p_cd−p_ac p_bd+p_ad p_bc for a<b<c<d. For each **actual invertible** cycle H, the existing Session94Connection.wedge computes W=Lambda²H. Every nonzero polynomial (Wp)_i p_j−(Wp)_j p_i is exported, as exact field-coefficient/exponent terms. Zero generators are omitted. The variety is projective in P^9: the all-zero cone point is excluded and the ten charts are p_j=1.

For a nonzero decomposable p=u∧v and invertible H, these line-invariance equations hold iff H(span(u,v))=span(u,v). Thus the displayed ideal cuts out exactly the invariant2-plane locus, not just a dimension estimate. The graph is the nonsingular-edge **free path groupoid**; no triangle flatness relation is silently imposed. A complete edge/forest/candidate-transport presentation remains the next wave's obligation.

The exact split semisimple representation is V=direct_sum(K^n_i tensor K^m_i), verified here over the displayed field and hence its algebraic closure. Each invariant2-plane component is product_i Gr(d_i,m_i), with sum_i n_i d_i=2, dimension sum_i d_i(m_i−d_i). These components are irreducible, disjoint by isotypic dimension vector and smooth. Their actual field points satisfy every exported equation; tangent ranks independently match the stated dimensions. The exporter does not run or claim a general multiquadratic Groebner solver: it reuses the exact existing semisimple classification and independently checks its hypotheses and equations.

## Actual classification — not a uniform obstruction

| Component | Native complex | dim A | dim A' | dim Z | Exact Inv₂ status |
|---|---|---:|---:|---:|---|
|0:0|CX-LINE4|1|25|1|MODULI,Gr(2,5),dim6|
|1:0|CX-PLANE|3|11|3|MODULI,4 components,dimensions2,2,2,0|
|2:0|CX-TWOLINE|1|25|1|MODULI,Gr(2,5),dim6|
|3:0|CX-C4|1|25|1|MODULI,Gr(2,5),dim6|
|4:0|CX-C6|3|11|3|MODULI,4 components,dimensions2,2,2,0|
|5:0|CX-C4-REF|1|25|1|MODULI,Gr(2,5),dim6|
|6:0|CX-LINE4-REF|1|25|1|MODULI,Gr(2,5),dim6|
|7:0|CX-PL|10|5|2|DETERMINED,one point|
|8:0|CX-2CH|3|11|3|MODULI,4 components,dimensions2,2,2,0|
|9:0|CX-MIX|3|11|3|MODULI,4 components,dimensions2,2,2,0|
|10:0|CX86-2COMP|1|25|1|MODULI,Gr(2,5),dim6|
|10:1|CX86-2COMP|1|25|1|MODULI,Gr(2,5),dim6|
|11:0|CX86-PROP|1|25|1|MODULI,Gr(2,5),dim6|
|12:0|CX86-TRI|1|25|1|MODULI,Gr(2,5),dim6|
|13:0|CX86-PROP-REF|1|25|1|MODULI,Gr(2,5),dim6|
|14:0|CX86-PLANE3|10|5|2|DETERMINED,one point|
|15:0|CX86-PENCIL|17|2|2|OBSTRUCTED_EMPTY|

Only15:0 has the verified split(1,1)(4,1), and hence invariant submodule ranks{0,1,4,5}. On that component alone the native cycle algebra excludes an invariant2-plane. Nonidentity cycle holonomy does **not** imply obstruction: other actual components have nontrivial holonomy and nonempty invariant varieties. The two unique component planes do not select a global Q datum, A3 star, physical gauge group or fermionic carrier.

## Bounds, falsifiers and outstanding scope

All actual inputs satisfy the declared5-dimensional fibre,≤256 masks and≤4096 cycles/component bounds; every component output shard is below16MiB. No missing/resource-limited actual component occurred. This does not establish an unbounded algorithm. Quadratic-extension or unsupported profiles must not be filled with these split examples.

Exact coefficient corruption, missing algebra directions, a noncentral idempotent, omitted action/ideal generators, a cone-zero sample or a wrong tangent dimension falsify named independent checks. Maven includes nondecomposable-bivector controls, invalid atlas rejection, deep immutability, new execution identities on a restricted atlas, and an actual counterexample to nonidentity⇒obstruction. These are functional controls, **not production-code mutants**. Existing PIT counts remain87 unique executed,83 killed,4 surviving,2 uncovered, and the all-area gate remains false.

**T8327 remains PARTIAL**: exact equations for every native cycle/component are implemented and checked, but distinct FOLD/SIGMA/PAIRING/INTERTWINER candidate maps/varieties still require the T8333–T8338 investigation; POLAR is the current native-cycle input, not a winner selected over the other candidates. Other T8321–T8330 acceptances are explicitly scoped to the existing finite P7 model. No compactification or SpectralFlag bridge was used.

Rejections and deviation are preserved in P7_MATRIX_REJECTIONS_S101.json. The initial rational-only regression checker was incorrectly routed all10 spectral records while expecting9; it rejected before checking. The existing declared rational9-record filter was restored while preserving all10 raw records and the separate algebraic checks. Production candidate coding also preceded the planned observer-only first compilation; no result was accepted on that basis. Actual exports and independent checks, not planned counts/types, control this certificate.

The full170-task/original DoD, complete typed dependency graph, candidate transport/orientation/descent/A3/family/fermion gates, source/reset gaps, all-area mutants, CI and final release remain open. No FINAL tag or replacement of the preserved7e448c9 release is authorized by this wave.
