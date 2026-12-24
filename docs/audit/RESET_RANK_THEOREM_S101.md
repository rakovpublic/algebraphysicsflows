# Session101 v2: full reset, spatial rank and post-state transport

## Exact block theorem

For a declared block differential J=[[P,A],[B,C]] and explicitly embedded variations(v,0), J(v,0)=(Pv,Bv). Hence ker(J restricted to spatial)=ker(P) intersection ker(B). If ker(P)=span(n), spatial nullity is1 exactly when Bn=0; otherwise0. Full Jacobian nullity may remain1 because a compensating nonspatial variation is allowed. Neither dimension is automatically a nonlinear fibre dimension or a native physical rank.

## Addressed polynomial maps and actual tangent leaves

ResetMapDefinition now stores an immutable finite-dimensional declaration R:R^n→R^m with rational polynomial components,unique addressed input/output field components,fibre address,locality,declared coordinate-orientation description and constraint declarations. Each output is explicitly supplied. Geometry,matter,Weyl,gauge and content component labels are not preservation proofs. Missing physical state components or a native source law are not filled by this mathematical declaration.

SpatialTangentEmbedding supplies an explicit affine leaf φ(t)=x+I t,with rational x and an injective n×k inclusion I. Constructor validation proves rank(I)=k and binds the leaf to its addressed domain,fibre and region. Thus φ is an affine embedding and Dφ=I; D(R∘φ)(0)=DR(x)I. A named coordinate block is not substituted for a supplied leaf. The leaf remains declared,not a source-native spatial identification.

Polynomial evaluation and analytic differentiation are exact. Rank and kernel use the existing SymmetricTensorSelection engine; there is no second rank or ideal-solving engine. Bounds: dimensions1..12,degree0..8,at most256 distinct terms per output. Unsupported sizes are resource/domain frontiers,not nonexistence theorems. Coefficients are arbitrary exact Rational values; no finite bit-complexity/runtime theorem is claimed.

## Two different local constant-rank conditions

For an affine R,both DR and its restriction to the fixed affine leaf are constant. Otherwise,if rank(DR(x))=min(m,n),a nonzero maximal minor stays nonzero near x by continuity,and the dimensional upper bound forces locally constant rank. Apply the real constant-rank theorem to obtain local full fibre dimension n−rank(DR(x)).

Independently,if rank(DR(x)I)=min(m,k),the same argument applies to R∘φ near t=0 and gives local leaf-fibre dimension k−rank(DR(x)I). A full-map constant-rank certificate does NOT establish the restricted one. If neither sufficient condition is established,the corresponding fibre dimension is absent/UNKNOWN. This is a conservative certificate,not a complete fibre-decomposition algorithm.

Decisive falsifiers:

- R(x,y)=x²+y at(0,0),I=(1,0)^T: full rank1 is locally constant and full fibre dimension1; restricted derivative is zero and restricted rank is not locally constant. No leaf-fibre dimension is inferred.
- Generic polynomial R(x)=x² at0: derivative nullity1 does not determine fibre dimension. The existing separately analyzed scalar square branch does certify its exact zero-dimensional level set; the generic branch does not pretend to have performed that classification.
- |x| at0 retains DIFFERENTIAL_NOT_DEFINED and no ordinary Jacobian. Its explicitly analyzed scalar level set is zero-dimensional.

qMetric,qFullJac,qEventNative and qFibre are separate accessors. Declared maps never populate qMetric or qEventNative. Hard-core q_source=1 is not used to manufacture a computed event rank.

## Actual post-state and supplied constraint identity

Apply-reset uses the actual polynomial R(x),not DR(x)x. The input state must equal the derivative's bound point. Affine offsets and nonlinear values are retained. Missing map/point gives RESET_TRANSPORT_NOT_DERIVED,not a pre-state fallback.

For supplied affine constraints A x−b and C y−d,and a supplied constant matrix T,check the polynomial identity

    C R(x)−d − T(A x−b) = 0.

The implementation compares every exact rational coefficient. Over R,this is equivalent to the asserted polynomial identity. It proves residual commutation at every point and constraint preservation when the precondition holds. It neither searches for T nor solves generic nonlinear ideal membership. Nonlinear terms may cancel; affine offsets may cancel the separate Tb−d fragment. Agreement at one point is insufficient. Failure means the supplied identity fails,not universal impossibility of another constraint transport.

ResetStateCertificate validation purely recomputes the actual map value and identity. It retains the actual typed differential parent and its execution reference,rejects consistently rehashed false states/flags/parents,and allocates no DerivationIdentity during validation. Execution/provenance binding is not authentication or a substitute for mathematics.

## Current-source execution

Current Java source passed375 focused methods and127 regression methods across13 established classes,with zero failures/errors/skips. Source snapshots,actual selected methods,commands and exits are in evidence/session101/V2_FINAL_MAVEN_FOCUSED.json and V2_FINAL_MAVEN_REGRESSIONS.json. V2_FINAL_INDEPENDENT.json binds the independent polynomial,component-record,constraint-module and rank-admission reconstructions;V2_FINAL_CONTROLS.json records actual counterexample controls. These are scoped supplied-map/finite-model checks,not native reset admission. Mutation/release acceptance is separate.

## Historical production and executed checks

Existing NativeResetDifferentialAlgebra is extended in place. validate-map and rank-comparison join differentiate,spatial-kernel,full-nullity,fibre-analysis,apply-reset and constraint-transport. All execute through actual MathTool typed flows. Native-positive closure is never inferred from these declared/comparator certificates.

- Production implementation3d8e36c5: actual228-test focused Maven cohort PASS,zero failures/errors/skips at1GiB.
- Expanded test-only class: actual18-method Maven followup PASS,including dimension1/12/13,256/257-term and degree8 rational endpoints,and kernel exports. Production and all other test inputs match the228-run manifest. That intermediate unique aggregate was228−17+18=229,not a newly executed single229-test suite. Subsequent actual70-method changed/new baseline (19 polynomial,18 local-transition/reset,26 queue,7 explicitly nonnative predicate controls) passes at production tree b5bf2b67 and test tree fc28eb02. Production and every other module input match the original228-run manifest: latest unique methods=228−58+70=240,with170 unaffected methods reused. NOT a newly executed single240-test suite.
- An interrupted expanded whole-cohort attempt has31 completed tests and no observed Maven exit. It is preserved,not counted as a successful run or added to unique totals.
- Independent exact checks:362 on13 actual polynomial producer cases,207 on12 actual legacy parent/child reset records,and97 pure scoped B/C/D mathematical checks. These counts overlap foundations and are not distinct theorems.
- Current runtime coverage regeneration validates5065 operations,5628 concepts,231 domains and9 proposals. Production mutation results are reported separately and cannot be replaced by invalid-input tests.

Evidence: V2_RESET_MAP_EXECUTION_R1.json,V2_RESET_MAP_FOLLOWUP_EXECUTION.json,V2_RESET_MAP_INDEPENDENT_CURRENT.json,V2_RESET_STATE_INDEPENDENT_CURRENT.json,V2_RESET_SCOPED_MATH_CURRENT.json under docs/audit/evidence/session101/. Prospective contract: SESSION101_V2_RESET_COMPLETION_PREREG.md.

## Remaining scope

A complete source-native multi-field reset,physical spatial leaf and all matter/Weyl/gauge/content transformations are still not supplied by these declarations. General nonlinear ideal/module transport and arbitrary fibre decomposition are not implemented. The actual cascade currently admits its established declared linear shape; polynomial differential support does not silently expand physical queue/burst compatibility. No new source premise or hard-core law is adopted,and full170 acceptance remains false.
