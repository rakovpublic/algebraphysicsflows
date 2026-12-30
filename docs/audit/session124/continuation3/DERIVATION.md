# S124c3 — exact serial lift matching and common pairing obstruction

## Provenance boundary (T15672)

This continuation starts at local S124c2 delivery `5dc2ff54a67cc413c0b5ceed610495f3acbecbe6`. It uses the S124c1 realification of the generated first-jet and orbit quotients, and actual S110 **declared** block comparators admitted by S124c2. The registered transition producer still has only `UPDATE_LAW_ABSENT` (null post-state) or `TRANSITION_COMPARATOR`; `TransitionState.nativeTransition()` is false. `ResetDifferentialCertificate.nativeMap()` is false, and `Session110Maps.ResetRequest` expressly admits registered `DECLARED_LINEAR_MAP` blocks, not native pre/post reset-state maps. None of those outputs supplies a parent-stamped map from the asynchronous CCDR pre/post state into the labelled spinor coordinates. Thus a theorem using these producers as a native spinor reset is blocked. This is a producer obstruction at the frozen code epoch, not a nonexistence theorem for all future admissible dynamics.

No native update rule, event order, rate, global selector, extra physical metric, or physical orbit quotient is adopted. AD-226 sequential local reduction and saturation `χ_D^sat → 1` are unchanged; neither implies assignment of an infinitesimal jet to a reset.

## T15673–T15675 — matching and the defect exact sequence

For two declared comparators, write `K₁,K₂` for their admitted affine lift spaces. In each stored coefficient basis let `S₁,T₁` and `S₂,T₂` be the affine initial and landing maps. Let `πᵢ` be the actual quotient projection at endpoint `i`; define `L₁=π₀S₁`, `R₁=π₁T₁`, `L₂=π₁S₂`, `R₂=π₂T₂`. The Java request uses the existing S124c2 composition output and identical middle configuration parent. The middle affine array uses that object's realification order, not a dimension-only comparison. On `K₁⊕K₂` set

```
W = ker[R₁,−L₂]       (matches only the middle quotient class)
D = [T₁,−S₂]|W        (actual affine middle gap)
V = ker D in W         (matches the same affine intermediate lift)
E = (L₁,R₂)|W          (endpoint pair)
Γr = E(W), Γs = E(V).
```

`Γs ⊆ Γr` since equality of the middle lift implies equality of its quotient class. On `W`, both quotients `Γr/Γs` and `D(W)/D(ker E)` are isomorphic to `W/(ker E + ker D)` by the elementary image/quotient theorem. Therefore

```
dim(Γr/Γs) = rank D − dim D(ker E),    dim V = dim W − rank D.
```

Equivalently, for any representation `w` of a relaxed endpoint pair, `D(w)` modulo the endpoint-invisible gaps is independent of that representation. The obstruction vanishes exactly when an invisible change of representatives can make the affine middle agree. A raw nonzero gap is not itself an endpoint obstruction: identity followed by identity has a nontrivial raw gap at both residual objects but zero defect.

`Session124LiftMatching` computes these ranks and exposes paired defect endpoints, middle gaps, and lift coefficients. It computes an endpoint obstruction in a basis extended from strict endpoints to the relaxed graph. `matchedLiftCoefficients` rejects outside points or nonzero obstruction and otherwise returns two coefficient blocks with the same actual intermediate affine vector. Complement representatives are coordinate choices made for the certificate, not a native velocity choice.

## T15676–T15677 — arbitrary finite declared paths; exact controls

`Session124LiftPath` uses only ordered, nonempty, actual S124c2 result parents. For each prefix the coefficients describe simultaneous equalities between actual affine landing and initial jets. The next step intersects the last landing with the next step's admitted input by one kernel calculation. Initial projection on such coefficient paths is injective: each declared comparator is a single affine linear map on its admitted domain and the next step's stored initial lift basis is injective. Thus each prefix dimension is nonincreasing. Grouping consecutive steps gives the same full path space, as both groupings are the kernel of the same list of interface equalities, before endpoint projection. This does not make the *quotient-only* relations a functor of the affine paths. It also does not assert flatness or select which physical events occur.

Independent verification used two different linear descriptions: a simultaneous coefficient pullback, and direct application of the declared Jacobians to the chart-derived initial jets with all pulled-back intermediate admission equations. It passed 50 bounded two-step cases on sources 4 and 10, 48 identity/radial controls across the 16-source catalogue, and 12 bounded paths of length 3–5. Among the 25 ordered bounded pairs on each nonzero source, four have a defect: both orders of `double`/`half` (dimension two) and `real>double` / `real>half` (dimension one, with `>` denoting time order). The former paths' actual composed affine map is identity. The real-projection probes in the wider radial catalogue are algebraic controls; no claim is made that arbitrary radial probes fit S110's bounded block encoding.

## T15678–T15679 — the least quotient for a particular declared family

On a single actual object `Q`, let `Γⱼ ⊂ Q⊕Q` be the listed declared endorelations. Starting at `U₀=0`, put

```
Uₙ₊₁ = Uₙ + Σⱼ Γⱼ(Uₙ) + Σⱼ Γⱼ⁻¹(Uₙ).
```

Here images are relational images of a subspace, including the image of zero. Each strict inclusion raises dimension, so the increasing chain stabilizes. On `Q/U∞`, each imaged relation has zero kernel and zero indeterminacy, hence is a linear isomorphism of its domain onto its image (not necessarily total). Conversely, a quotient of `Q` by a subspace `N` on which all the relations become partial bijections must satisfy `Γⱼ(N),Γⱼ⁻¹(N) ⊂ N`; induction gives `U∞⊂N`. This is a factorization property for the supplied family, not permission to discard physical degrees of freedom. `Session124ResetCommonCarrier` returns the trace, the forced-zero basis, and the actual descended graphs. The independent implementation uses left annihilators and graph-basis compression instead of the Java block-coefficient kernel.

The exact carrier check covers all **126 nonempty families** of six bounded comparators on the two residual objects (63 per object): identity, double, half, conjugation, real projection, and the rational circle unitary of S124c2. All descended graphs in these controls were total bijections on their own reduced carriers. For the full six-map list all descend as identity:

| Object | real `dim Q` | full closure dimensions | survivor | survivor with only real projection and unitary |
| --- | ---: | --- | ---: | ---: |
| source4 | 2 | 0 → 2 | 0 | 0 |
| source10 | 8 | 0 → 5 → 7 | 1 | 2 |

The source10 scaling direction at site 0, spinor coordinate 2, has relative circle weight **zero**; it removes one of the two neutral-real directions that would survive with real projection and unitary alone. The initially tested two-survivor hypothesis for the full family was rejected. At source4 the scaled direction has relative weight −4. The independent checker proved that the full forced-zero space is generated by the image of unitary minus identity, the real projection's kernel, and the scaler's vertical indeterminacy. These are declared equipment comparisons, not a neutral particle or hypercharge identification.

## T15680–T15681 — compatible symmetric forms and scoped no-go

Require a single symmetric form `H` on the realified `Q` to have equal pullbacks by the two projections of each supplied relation. On a graph basis with endpoint matrices `A,B`, the compatibility equations are `Aᵀ H A−Bᵀ H B=0`. The Java result computes the full linear spaces of symmetric solutions before and after the common quotient, without selecting a form. The verifier instead tests equality of quadratic energies on basis vectors and their pairwise sums; polarization makes the two systems equivalent over the rationals.

If `H` is positive semidefinite, `x∈rad H` is equivalent to `H(x,x)=0`. Thus endpoint energy equality propagates its radical forward and backward through every declared relation, proving `U∞ ⊂ rad H`. Every compatible PSD form therefore pulls back from the common carrier. For the actual six-map families the independent check additionally gives **all** symmetric forms: the original and descended form dimensions agree (zero at source4, one at source10). Pullback is injective, so every compatible symmetric form in these full families is descended, including indefinite candidates. All symmetric forms on the survivor are permitted, since all six descended maps are identity. There is no positive-definite compatible form on either **original** nonzero residual quotient for these families; the survivor at source10 allows an arbitrary nonnegative coefficient, not a selected kinetic normalization. This conclusion is conditional on demanding simultaneous equality for the supplied comparators; it does not prove that a future native pairing must obey this test.

## T15682 — verification and scope

Three exact suites passed (236 counted cases in total, separate from task accounting). Five inherited Session124 receipts matched byte for byte on fresh execution. Java regression source was added, but the focused Maven command and full clean test commands for both repository POMs exited 127 at launch: Java and Maven were not present. No Java build/test result, Java 8 runtime result, CI, Lean or Java/Python agreement is claimed.

The actual native bridge, marked physical gauge selection, charges, chiral family multiplicity, Higgs/interactions, physical anomaly and Lorentz/continuum gates remain open. P7 fixed atlas `UNREPAIRED 15:0 / DNT`, original fixed-`(A,J)` AD150 bound, native AD229 induction, completed-S-only elimination, and AD-85 are unchanged. No original physical obligation was newly closed. Next unused task: **T15683** — derive or obstruct a native local update/state marking with an actual map to admitted lift paths; paired or common-carrier diagnostics cannot substitute for it.
