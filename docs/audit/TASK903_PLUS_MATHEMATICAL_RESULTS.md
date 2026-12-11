# Session 35 mathematical results — T903–T910

**Standard Model NOT DERIVED. P1–P6 OPEN; no new SM gate passes (0/36).**

Input is the live `ccdr-derivation-audit` tip `002f630f574dc16b0bb5f206ab4690facf7ebb93`, not the old Campaign 33 input. Session 34 is already committed. Theorems below are additive; historical reports remain untouched. `PROVED` refers to the arguments below; finite software certificates are separately `EXACT_FINITE`. Analytic statements are conditional on the smooth, closed Riemannian hypotheses explicitly stated, not on the mere existence of a finite CDT carrier.

## Executive mathematical conclusion

1. **No geometry-selected physical independent colour carrier or selected finite matter algebra was obtained.** But the broad proposed nonexistence statement over *all tensor/Clifford-generated carriers is false*: native operator direct sums exist, and the functor `E ↦ E⊗E` gives a separate colour-carrying tensor slot with commuting chiral derivations. These are constructions, not a selection of the physical matter representation.
2. T903 proves a precise **data-preserving tensor-naturality no-go**, and exhibits explicit counterexamples to extending that theorem to arbitrary automorphisms of individual functorially constructed carriers. T903 is **PARTIAL at the requested unrestricted selection frontier**, with four finite, explicit remaining proof obligations below. It is not reported as a universal no-go or a completed SM construction.
3. The native chiral derivations generate the associative **operator** algebra `B_d ≅ R⊕H`, dimension 5, on `O`. Its centre contains the canonical `H_ε/V` projectors. This is not a quotient of the original `C⊗H`, nor is it an `A_F` matter-algebra selection. The full even Clifford image is `H⊕H`, dimension 8, also native. Consequently “there are no native direct sums” is incorrect.
4. T904 gives the properly normalized global self-dual deformation Dirac operator on a supplied smooth closed oriented Riemannian slice, its domain, symbol and conditional Fredholm index. The unnormalized restriction of `d+d*` in T898 needs a metric/normalization qualification. Its native octonion conjugation is **not** a KO real structure for this Clifford symbol. There is still no native CDT refinement/continuum construction or J0-real spectral triple.
5. T905 describes the entire formal rational Hermitian anomaly locus in the Session 34 commutant, including its rational charts, diagonal integral charge locus and charge-dependent global kernel. It remains a formal calculation with the old, J0-incompatible `Γ_u`, not a physical chiral hypercharge selection.
6. T906/T907 retain independent CST orientation and CFS symmetry-selection obstructions without asserting that CFS lacks all canonical pointwise symmetries. T908 computes genuine Dixon Peirce corners and excludes the proposed escape through those corners. T909 corrects **normalization/preservation versus pointwise commutation** in crystallography: all native SO(4) lifts preserve the chiral split; only C1/Ci centralize the chiral algebra pointwise in the stated point-group embedding.

## Common native data, morphisms and products

An object `D` is an oriented Euclidean real four-space `(V,g,or)`, a fixed bulk time-normal reduction to SO(4), an oriented unit fold vector `n∈V`, and any specified fold transition/cocycle. These are distinct inputs: the bulk normal reduces SO(4,1) to SO(4); it does not itself orient V or select n within V. Morphisms are isometries preserving all these data, with coherent conjugating morphisms between the two orientation/fold-sign objects when such morphisms are allowed. At a point the connected automorphism group is `SO(4)` without n and `SO(3)_n` with n. Discrete fold extensions do not change its Lie algebra. Extra decorations can only reduce that group.

`E=R⊕Λ²_εV⊕V` has the actual T861 composition product. Its parity is `α=(+1 on H_ε,−1 on V)`. `c(v)=L_v`, `ω4=−εα`. The T879 derivation half `d=sp_d` fixes `H_ε` pointwise and acts quaternionically on V. The other *Clifford* half is not the other *geometric derivation* half: the latter includes an action on Λ²_εV. This distinction is retained throughout.

`A=C⊗H_ext⊗E` is the original carrier; its factor identification remains subject to the T865 assumptions. `H_ext` is not `H_ε⊂E`. `W=A⋊_α Z2` always means the actual nonassociative Dixon product. The geometric fold action on E selects `SU(3)_n=Stab_G2(n)` and its standard real six-space `K=(R1+Rn)^⊥`, with complex structure `L_n|K`. This is still a subspace of E, not a second colour space. Geometric transformations fixing n form only the SO(3) subgroup of that SU(3). The old full SU(3) is a fibre-product stabilizer, not a group of transformations preserving every soldering tensor.

## T903 — native carriers, precise no-go, and its sharp limitations

### T903.1 Clifford comparison and native block algebra — PROVED / EXACT_FINITE

Set `P=(1−α)/2`, `Q=1−P`. Clifford relations imply a faithful real representation

`Cl(0,4)≅M2(H) → End_R(E)`,

of dimension 16. Faithfulness follows from simplicity and the nonzero unit; independently the 16 represented blades have exact rank 16. The even image is `H⊕H`, dimension 8, with centre dimension 2 and central projectors of rank 4. These are central in the **even operator algebra**, not in E or A.

Let `B_d` be the unital associative envelope of d in `End_R(E)`. On Q E, d acts trivially; on P E it is the defining real quaternionic module. Products of a nonzero d-generator with itself yield a nonzero scalar multiple of P. Its three imaginary directions together with P therefore span H on P E, while `1−P` supplies a scalar on Q E. Thus

`B_d=R Q ⊕ H P`, `dim_R B_d=5`, `Z(B_d)=R Q⊕R P`.

Schur's lemma gives

`B_d' = M4(R)⊕H^op`, `dim=20`,

`B_d''=R⊕H`, `dim=5`,

`skew(B_d')=so(4)⊕sp(1)`, `dim=9`.

The two Clifford halves together have commutant `H⊕H` (dimension 8, skew 6); the full Clifford image has commutant H (dimension 4, skew 3). These are real commutants. Complexification changes their dimensions/types in the usual way and is never conflated with the real computation.

The projectors commute with octonion conjugation `j_O`. Since `P(1)=0` and `P≠0`, P cannot equal `L_a` or `R_a`: evaluating on 1 would give a=0. Nor is P an algebra homomorphism: for a unit `v∈V`, `P(v²)=P(−1)=0` but `(Pv)²=−1`. The image V is not an ideal (`v²=−1`); the kernel H is not an ideal (`H·V⊂V`).

**Consequence.** A genuinely native proper-corner **operator** weak algebra exists, so the stronger claim “native geometry cannot produce any weak-singlet block algebra” is refuted. However it still acts on the old E, where T879.A2 excludes commuting colour. It does not produce a homomorphism or quotient taking `C⊗H_ext≅M2(C)` to `C⊕M2(C)`, or select that new algebra as the physical matter algebra. Complexifying gives `C⊕M2(C)` of real dimension 10, whereas `C⊗H_ext` has real dimension 8 and is simple. They are neither isomorphic nor Morita equivalent (their centres have different numbers of simple components). The H-free theorem is not contradicted: the H-corner has unit P, not 1 on E.

### T903.2 Strict tensor-naturality theorem — NO_GO (PROVED, stated category only)

Define `T_D` to be the rigid tensor category generated by the **marked** V and, if included, the fixed complex algebra with its distinguished unit i, using finite sums, duals, tensor/exterior powers, Clifford algebra objects, the soldered E and its product, kernels/images of equivariant maps, and invariant subquotients. Include all structural maps, especially the original inclusions, evaluation/coevaluation, metric, orientation and n. Natural idempotents/corners must be included together with their inclusion/projection maps. A fixed parity extension includes its generator and its actual multiplication relations. Spin objects, if supplied, must be accompanied by their chosen lift; they are not obtained from an SO tensor representation by dimension matching.

A **data-preserving tensor symmetry** is a tensor-natural automorphism of the fibre functor preserving every marked tensor and algebra map. It is not an arbitrary endomorphism of one selected carrier.

**Theorem.** Its identity component has Lie algebra a subalgebra of so(4), or of so(3) when n is fixed. On the ordinary full generated tensor category it is exactly the corresponding geometric group. Adding a specified finite fold extension or a chosen spin double cover cannot add a Lie-algebra direction. In particular no nonzero homomorphism from compact simple su(3) can occur as an independent internal data-preserving symmetry in this category.

**Proof.** A tensor-natural automorphism is determined by its value R on V: on duals it is `(R^-1)^t`, on tensors the tensor power, and on invariant subobjects the restriction. Preservation of g,or,n imposes `R∈SO(4)`, `Rn=n`. Clifford functoriality follows from its defining quadratic relation; the soldered product is built from those tensors, so its induced map is fixed as well. Inclusions/quotient maps determine the induced maps on subquotients and natural corners. Conversely these geometric maps preserve all the defining tensors. A spin lift adds a discrete kernel, and a fixed fold generator adds only the stated discrete data. The fixed C factor has no connected real-algebra automorphisms. Finally any nonzero Lie homomorphism from simple su(3) would be injective; dimensions 8>6>3 preclude it. ∎

**Essential hypotheses.** This is a theorem about simultaneous preservation of the marked geometry and all generating maps. It does not identify all allowed internal gauge transformations with geometric transformations. In particular it does not invalidate the old SU(3) obtained after retaining the octonion product and n but forgetting the soldered subspace maps. No assertion about all conceivable emergent/quantized/dynamical categories follows.

A complementary Schur classification covers all finite generated *individual* compact geometric representations: `M=⊕_λ R_λ⊗_{D_λ} D_λ^{m_λ}` and `End_G(M)=⊕_λ M_{m_λ}(D_λ)`, with `D_λ=R,C,H`. Hence multiplicity spaces can have U(m), O(m) or Sp(m) symmetries, including SU(3) once sufficient multiplicity exists. Such automorphisms of an individual object do not automatically extend to tensor-natural automorphisms of the marked generated category. This is precisely why a universal carrier nonexistence theorem cannot be inferred from the previous paragraph.

### T903.3 A geometric triplet and associated bundle — PROVED, physical selection OPEN

Let `Q_n=n^⊥⊂V`. Orientation of V and n orients Q_n. Given the native-candidate C of T865 (with its stated Clifford-sign and factor-identification assumptions), `F=Q_n⊗_R C` has complex dimension 3, a Hermitian metric and a complex volume form. Its Hermitian-volume frame bundle is canonically an SU(3) extension

`P_SU3 = P_SO3(Q_n) ×_SO3 SU(3)`.

No external topological gauge bundle is needed to *form this extension*. The connection induced by the native SO(3) connection has holonomy contained in SO(3). The canonical real form `Q_n⊂F`, or conjugation κ, is extra retained native structure. Requiring it to be preserved reduces `SU(3)∩GL(3,R)` to SO(3). Enlarging to all SU(3) transformations therefore forgets a real-form tensor; it is not forced while preserving every input. As a real carrier F is `Q_n⊕Q_n`; geometric commutant is M2(R), and as a complex SO(3)-module its commutant is C. Under the enlarged SU(3), F is the fundamental and its complex commutant is C.

Globally with a nonvanishing fold, `TΣ=R⊕Q_n`, so

`c1(F)=0`, `c2(F)=−p1(Q_n)=−p1(TΣ)`, `∫c2=−3σ(Σ)`.

The same characteristic class was already obtained for the old colour K in T864. This associated bundle is not a freely specifiable independent SU(3) gauge bundle, and a separate colour *slot* is not a freely selectable colour topology/connection. κ is anti-linear; allowing a charged complex triplet while retaining a real structure requires its conjugate sector (or a specified real representation), not declaring that κ commutes with every SU(3) matrix.

### T903.4 Counterexample to a broad tensor-carrier no-go — PROVED (conditional use as matter)

There is an especially direct counterexample requiring no preloaded generator or charge table. Apply the existing functor twice and form

`M=E(V)⊗_R E(V)`, `dim_R M=64`.

Use the **actual tensor product of the two soldered octonion products**. Let d act on the first slot and the actual `su(3)_n⊂Der(E)` act on the second. Then

`[D⊗1,1⊗T]=0`

identically. Both are derivations of that tensor product by the Leibniz rule in each slot, regardless of nonassociativity. `Γ=α⊗1` commutes with both; `j_O⊗j_O` is an involutive anti-automorphism, and commutes with the real derivations and Γ. Adding the stated C gives the corresponding anti-linear conjugation. No SU(3) generator has been inserted: it is the original product stabilizer acting on the second functorial slot. In particular this does **not** assert a commuting su(3) on the original single E.

The exact complex representation is

`M_C = (4·1 ⊕ 2·2)_weak ⊗ (2·1 ⊕ 3 ⊕ 3bar)_colour`,

with Γ=+ on the first summand and − on the second. Dimensions are 32+32 complex. Schur's lemma gives the real joint commutant

`M8(R) ⊕ M4(C) ⊕ M2(H) ⊕ M2(C)`, dimension120,

and the real double commutant `R ⊕ M3(C) ⊕ H ⊕ M6(C)`, dimension95. Indeed `(M4(R)⊕H)⊗(M2(R)⊕C)` is the first algebra; the tensor product of the weak and colour associative envelopes `(R⊕H)⊗(R⊕M3(C))` is the second. These are analytic representation-theory deductions, not new full64 matrix rank runs. The tensor product algebra itself has centre R and nucleus R: testing associators against `x⊗1,y⊗1` first restricts a nuclear element to `R⊗E`, and testing against `1⊗x,1⊗y` restricts it to R; the same factorwise commutation argument gives the centre. Thus operator blocks are not central-ideal decompositions of this tensor product either. Its complex extension has centre/nucleus C. Thus there are weak singlets and doublets, with commuting compact colour. There is no SM charge table, no derived physical fermion identification, no first-order Dirac/Yukawa sector, and no generation selection. Colour is conjugate-paired. The old `(2,2)` representation is not renamed a spinor. This new M is **not** the original `C⊗H_ext⊗E`-unital matter module, and its conjugation is not literally the old J0 on that different vector space.

The construction is functorial under the native geometric morphisms, but its *independent* factor gauge transformations do not preserve all the diagonal soldering/fold inclusions. It is consequently a counterexample to a universal statement excluding all possible independent factor actions on tensor-generated carriers, not to T903.2 or T879.A2. The extra axiom would be to select this enlarged module and this forgetful notion of gauge symmetry as the physical carrier rather than the original A module. Native geometry supplies no uniqueness/minimality/matter principle making that choice in this run. The fold-block candidate in T903.5 similarly constructs an abstract algebra without selecting its physical represented role.

### T903.5 Fold-selected endomorphism blocks and an abstract AF-type candidate — PROVED_UNDER_ASSUMPTIONS

There is a further native block construction that must not be hidden by a negative answer. Let C be the T865 complex factor, with its recorded signature convention/identification assumption. The fold gives `V_C=C n⊕Q_{n,C}` and the Hermitian rank-one projector `p_n=n n*/|n|²`. In the **derived geometric endomorphism algebra** `End_C(V_C)`,

`B_n = C_{End_C(V_C)}(p_n) = End_C(C n) ⊕ End_C(Q_{n,C}) ≅ C⊕M3(C)`.

Its complex dimension is10 (real20), its real centre dimension4, and its two simple ideals have real dimensions2 and18. The compact skew algebra is `u1⊕u3`, dimension10. The projectors p_n and 1−p_n are central in B_n, not in the full simple End_C(V_C). This is naturally selected **within the specified endomorphism-algebra construction** by the actual fold, not by inserting a colour generator. A separately native quaternion object H_- from T865 can be placed in direct sum to form

`F_geo=H_-⊕B_n ≅ H⊕C⊕M3(C)`, real dimension24.

Thus, fibrewise, an abstract real algebra of the usual AF isomorphism type is a functorial **candidate**. Globally it is the algebra bundle `H_-⊕C⊕End_C(Q_{n,C})`, not automatically a constant finite internal algebra: no trivialization or independent internal bundle is selected, and `c2(Q_{n,C})=−p1(TΣ)` remains constrained. Its centre is `R⊕C⊕C`, real dimension5; its three primitive central idempotents have ideal dimensions4,2,18. This does not derive a quotient/corner replacement of the original simple `C⊗H_ext`, nor select F_geo and its representation as the physical finite algebra. Taking this particular additional direct sum with H_- is a permitted construction, not a native rule forcing it instead of many other finite sums/tensors. No specified fermion bimodule, J lift, unimodular character, hypercharge, finite Dirac operator or Yukawa sector follows merely from this abstract algebra.

**Common-operator-envelope obstruction (PROVED).** The displayed H_- is itself naturally represented on V, not originally an independent external direct-sum slot. In that common representation,

`H_- ∩ C_End_R(V)(p_n)=R·1`,

and `alg_R(H_-,p_n)=End_R(V)`, hence its complex closure is `M4(C)`, **not** `H⊕C⊕M3(C)`.

To prove this, any quaternion multiplication preserving the real line Rn must send n to a real multiple of n; freeness of the quaternion action implies that quaternion is real. For the closure choose an orthonormal quaternion basis h_a and let `w_a=h_a n`; the w_a form an orthonormal basis of V. Then

`L_{h_a} p_n L_{h_b}* = |w_a><w_b|`

are all sixteen real matrix units. Thus adjoining the fold projector to the retained native quaternion action fills the entire simple endomorphism algebra. It does not generate three central blocks. Restricting instead to B_n discards the non-scalar native quaternion action; moving H_- into a new external direct sum changes its represented role. This gives a precise no-go for producing AF by **associative closure on this same geometric V** while retaining those actions. It is not a universal no-go for all new modules, and does not exclude the explicitly constructed external direct-sum candidate.

The distinction from a fully data-preserving internal gauge group is explicit. F_geo has unitary Lie algebra `sp1⊕u1⊕u3`, dimension13; imposing a trace constraint requires a **chosen represented module**, and is not a native hypercharge derivation. Moreover the native real-form tensor κ on Q_C, if retained pointwise in the selected symmetries, reduces its U3 to O3 (connected SO3). Forgetting κ is the same additional gauge-forgetting issue as T903.3. The old colour SU3_n representation on K and this endomorphism action on Q_C must be identified by a proved map if they are to be used interchangeably.

Under the T865 factor identification `H_ext≈H_-`, the *abstract* Dixon diagonal corner from T908, `C⊗H_ext⊗H_ε≈End_C(V_C)`, can therefore contain such a fold-block subalgebra after the explicit left/right-opposite identification. This does not make it a direct-sum ideal of W or remove its original unital H_ext action. Treating the block-diagonal subalgebra as the new whole matter algebra would change that action/category and still requires selection. The existing Dixon product is not replaced in this argument.

An independent exact matrix-unit control derives the rank1+rank3 block centralizer from p_n (not a preloaded SU3 table): complex dimension10, centre2 complex, real skew part3; adding the imaginary symmetric part gives compact skew dimension10. Its results are appended to `TASK903_PLUS_ADDITIONAL_CONTROLS.json`. No new Java operation is claimed for this abstract block construction. Reproduce after the same imports used in T910:

```python
p = np.diag([1,0,0,0]).astype(object)
b = c.commutant([p], 4)  # all matrix units, then exact commuting equations
assert len(b) == 10
assert len(c.commutant_within(b,b)) == 2
assert c.skew_dim(b) == 3
# Complex skew-Hermitian = real skew plus i*(real symmetric): 3+7=10.
H = [c.left(c.QT,i) for i in range(4)]
assert len(c.commutant_within(H,[p])) == 1
assert c.span_dim([a.dot(p).dot(b.T) for a in H for b in H]) == 16
```

### T903.6 Candidate audit

`NA` for centre/ideals means that a representation space alone has no algebra product; End-algebra data are supplied instead. J means the stated canonical conjugation, not an assumed KO structure.

| ID | Construction/provenance | Product, dimension and centre/ideals | Weak / colour / commutant | J, fold, chirality and exact outcome | Evidence/status |
|---|---|---|---|---|---|
| C1 | E and stabilizer K; native after T861/T862 inputs | O, R-dim8; centre R; no proper ideals | d: `4·1+H`; colour on same E; d'=M4R+H | J,α natural; no commuting compact su3 | T879.A2 preserved, NO_GO; S34 controls retained |
| C2 | K=(1,n)^⊥; native subspace | C-dim3 under L_n; NA | colour3; real commutant C | n→−n conjugates; d does not preserve n/K in general | not independent; PROVED T862 |
| C3 | half-spin, Pin, split-spinor | `Cl0,4=M2H`, even H+H | two half-spin factors distinct from vector `(2,2)` | a global spin lift is not forced; Pin reflection exchanges orientations | category comparison PROVED; split Cl(n,n) not substituted for Euclidean |
| C4 | actual even Clifford image | R-dim8, centre R², ideals H+H | both halves; commutant H+H (8) | projectors rank4; J not compatible with full Clifford symbol | new finite rank/basis proof; TESTED |
| C5 | `B_d` envelope | R+H, dim5, centre R²; ideals dimensions1,4 | weak singlet block + quaternion block; commutant20, bicommutant5 | J commutes; P not multiplication/homomorphism; no colour on E | new PROVED/EXACT_FINITE, TESTED + independent |
| C6 | centre/quotient/annihilator of original C⊗H | M2C simple, centre C; annihilator of nonzero simple module0 | unital H-free; commutant multiplicities only | no weak singlets from old actions | T879 unchanged; Morita does not create a second centre component |
| C7 | nuclear e=(1+i_Cu)/2 and Ae | original product; proper left ideals, not two-sided factors | Ae is still H-free; eAe unit e, not 1 | picking u is not native from this separate H without identification | Session31 scope retained; no corner loophole |
| C8 | fold α, volume, orientation cocycle | operators not central elements of A | α-derived B_d as above; no new colour | volume=−εα; cocycle gluing can obstruct a global sign | no independent factor; PROVED |
| C9 | `F=Q_n⊗C` | C-dim3; NA; End_C(F)=M3C | geometric SO3; enlarged SU3 after dropping real-form constraint | κ preserved only by SO3; fold reversal conjugates/orients | associated extension PROVED, physical gauge choice OPEN |
| C10 | `E⊗E` | actual tensor product, R-dim64, complex extension as stated; no central-idempotent inference | d on first, su3 on second commute; multiplicities given above | induced conjugation and α⊗1 work algebraically | broad no-go counterexample PROVED; not selected A module; no new Java op |
| C11 | tensor/ext/subquotient/equivariant bundles | Schur factors `M_m(D)` | arbitrary multiplicities can have su3 symmetries | natural simultaneous symmetries remain geometric | T903.2 PROVED, unrestricted physical selection OPEN |
| C12 | Dixon U and p± corners | W actual128; corners32 each ≅M4C, centre C | H_ext p± still free; offdiagonal32 each | nuclear p± not central; no W direct-sum splitting | T908 new EXACT_FINITE + proof; TESTED + independent |
| C13 | bimodule/first-order completion | original A/W unit embeddings retained | H-free if H acts associatively/unitally; abandoning this needs a native new category | no supplied rectangular SM bimodule treated as derived | finite proof obligation, OPEN outside stated class |
| C14 | fold-selected B_n inside End_C(V_C), then H_-⊕B_n | C+M3C (real20); H+C+M3C (real24) abstract candidate | unitary algebra dim13 before representation-dependent trace/central quotient | κ retention reduces U3 to O3; no chosen matter bimodule/J/Dirac | abstract construction PROVED_UNDER_ASSUMPTIONS; physical replacement not selected |

**Remaining T903 proof obligations (finite list, not a claim to enumerate all imaginable structures):**

1. A native selection rule for the matter carrier among A, B_d-modules, E⊗E and the associated-triplet constructions; exhibit invariance/uniqueness or an actual dynamical selection, not a dimension match.
2. A precise internal-gauge forgetful functor/connection principle explaining why a real-form/soldering constraint may be dropped and why independent factor automorphisms are gauged. The strict category cannot do this by T903.2.
3. On any selected changed carrier, derive the canonical real, grading and first-order/Dirac structures; prove compatibility with fold gluing and derive—not prescribe—the matter multiplicities.
4. For a genuinely new W module not covered by the unital H restriction, derive its nonassociative action/associator axioms from CCDR and verify them on the Dixon product. Native Peirce corners do not suffice (T908).

These are why T903 overall is PARTIAL, rather than falsely CLOSED by the strict theorem. All constructions A–E in the mandate have been addressed at the category/candidate level above; this is not an assertion that arbitrary future emergent categories have been classified.

## T904 — global normalized spin-h module, analytic operator and index

### T904.1 Convention and lift — PROVED_UNDER_ASSUMPTIONS

Here spin-h means `Spin^h(4)=(Spin(4)×Sp(1))/⟨(−1,−1)⟩`, not spin-c and not an arbitrarily chosen spin structure. For auxiliary oriented three-plane bundle E3 the lifting obstruction is `w2(TΣ)+w2(E3)`. Taking `E3=Λ²_εTΣ` gives `w2(E3)=w2(TΣ)`; the obstruction cancels. Equivalently the homomorphism from SO(4) induced by `[(a,b)]↦[(a,b),a]` (or the other chiral factor for opposite ε) is well-defined since simultaneous sign changes cancel in Spin^h. Its associated real rank8 module is the soldered `R⊕Λ²_ε⊕T`, with geometric transition maps `1⊕Λ²_εR⊕R`.

This is the canonical *twisted* Clifford module, not two freely chosen global half-spin bundles. Local spin lifts may have a sign-valued triple-overlap defect; the same defect in the auxiliary Sp(1) lift cancels. Regge transport from T861 is the product-compatible finite transport. Canonical orientation-reversing simplex transitions are a different transport and cannot be used to glue a single oriented E without the recorded orientation twist. Orientation reversal exchanges Λ²_+ and Λ²_- and therefore exchanges the two index formulas. A supplied fold cocycle must preserve these gluings or carry this exchange explicitly.

### T904.2 Normalization correction and global construction — PROVED_UNDER_ASSUMPTIONS

Let Σ now be **smooth, closed, oriented, Riemannian, dimension4**. This is additional analytic input relative to a finite equilateral PL/CDT complex. Define

`B_ε=d*⊕sqrt(2) d_ε : Ω¹ → Ω⁰⊕Ω²_ε`, `d_ε=P_ε d`.

With the usual form metrics the sqrt(2) is necessary. In the rational soldered coordinates Ω_a of norm1 (their ordinary form norm is sqrt(2)), the same operator is represented by `d*⊕2d_ε` and the two-form metric is half the ordinary one. The actual octonion basis identification uses Ω↦−Ω, a harmless orthogonal sign on the codomain. The unscaled `d*⊕d_ε` has the same elliptic index but is **not** the unit-speed soldered Clifford symbol in the standard metric. Session34 T898's “restriction of d+d*” must be read with this correction; its index is unchanged.

For a covector ξ the rational symbol matrix has first row `−ξ^t` and the other rows `−ξ^tΩ_a`. The composition identities for Ω yield

`B(ξ)^t B(ξ)=|ξ|²I4`, `B(ξ)B(ξ)^t=|ξ|²I4`.

These are polynomial identities in ξ. They agree with the upper-right block of the **actual** `L_ξ` in the soldered table, not a generic copied Clifford representation. On `Ω¹⊕(Ω⁰⊕Ω²_ε)` take the formally self-adjoint offdiagonal operator

`D_ε = [[0,B_ε*],[B_ε,0]]`.

Its connection is induced from Levi-Civita on the associated spin-h module; the principal symbol is the preceding Clifford symbol (with the standard factor i for the differential symbol). The globally defined exterior derivative, adjoint and Hodge projection prove coordinate gluing directly. On smooth sections, Green's identity gives formal self-adjointness; elliptic estimates on a closed manifold give its unique self-adjoint closure with domain H¹. The closure has compact resolvent, and `B:H¹→L²` is Fredholm. Thus the actual conditional smooth operator gives a complex K-homology/Fredholm class after complexification, and a bounded transform `D(1+D²)^−1/2`. This is a genuine operator construction under these hypotheses, not a Laurent/Toeplitz proxy. No numerical eigenvalues, explicit heat/zeta coefficients, real KK class or CDT continuum convergence were computed.

For boundary/noncompact/singular spaces these conclusions need elliptic boundary conditions/completeness/domain analysis and are **not asserted** here. The finite source certificate verifies symbols only; it does not implement L² closures.

### T904.3 Canonical J0 obstruction for this operator — NO_GO at the stated reality axiom

Octonion conjugation `j_O=diag(1,−1,−1,−1,−1,−1,−1,−1)` is not complex conjugation of real coefficient forms. It satisfies `j_O L_v j_O=−R_v`, neither `+L_v` nor `−L_v` on all E. For example evaluate on 1 and on an imaginary quaternion `h∈H_ε` with `vh≠0`: the two required signs disagree. Hence a differential operator with this fixed principal symbol cannot obey `J0 D=±D J0` with the old canonical factorwise J0. Lower-order corrections cannot repair a principal-symbol obstruction. Ordinary conjugation of complexified real forms does give a different reality operation; replacing J0 by it is **not** a native real-spectral-triple derivation. This preserves rather than circumvents T879.A3.

### T904.4 Index and generation variability — PROVED_UNDER_ASSUMPTIONS

The elliptic complex is `0→Ω⁰ --d→ Ω¹ --d_ε→ Ω²_ε→0`. For closed Σ,

`ind(B_ε)=b1−b0−b2^ε=−(χ+εσ)/2`.

An adjoint-domain argument or Hodge decomposition gives the same result: `ker B` is harmonic one-forms; `ker B*` consists of constants plus harmonic ε-self-dual two-forms. The sqrt(2) normalization and the codomain sign do not change kernels or index. This justifies, rather than merely repeats, the T899 formula for the now specified conditional analytic operator.

A grading-sign qualification is essential: this displayed deformation-complex index declares V to be the domain/positive block, so its block grading is `Γ_B=−α`. With the fixed reference-basis convention of the source, native `ω4=−εα=εΓ_B`. Thus the same even Fredholm cycle paired using **native ω4** has index `ε ind(B_ε)=−(εχ+σ)/2`; for ε=−1 the domain/codomain are exchanged relative to B. T899's recorded `−(χ±σ)/2` is the deformation-complex convention. We do not silently identify the two conventions or count a grading sign as a new index mechanism. Orientation reversal also exchanges the self-dual sectors and reverses signature. None of these bookkeeping signs selects a multiplicity.

A **global nonvanishing fold** forces χ=0, so the unrestricted S4 example is not the right counterexample within the global-fold subclass. Instead use

`M_k = #(2k) CP² # (k+1)(S¹×S³)`, `k≥0`.

For k=0 this is S¹×S³. For k=1 the intersection form is diag(1,1), so w2 is nonzero by the Wu parity formula: this is a concrete fold-compatible **non-spin** example. Thus the fold does not force a Spin(4) lift or globally defined ordinary half-spin bundles; the canonical spin-h construction and its auxiliary cancellation are genuinely different. Direct connected-sum bookkeeping gives `b1=k+1`, `b2+=2k`, `b2−=0`, `χ=0`, `σ=2k`, hence `ind B_+=−k`, `ind B_−=k`. All are smooth closed oriented and admit a nowherezero vector field, so the fold-compatible oriented class has different indices, including 0, ±1 and ±3. Choosing k=3 is not a mechanism selecting three. If a **spin** slice is additionally required, Rokhlin gives σ∈16Z and these indices lie in 8Z; `K3#12(S1×S3)` has χ=0,σ=−16,index8. No nonzero ±3 follows in that subclass. If a CDT ensemble fixes spatial topology externally, its index can of course be fixed within that ensemble; the missing step is a native selection of that topology, not index invariance on an already fixed topology. No such selector was found in the audited input. Real/quaternionic multiplicities and a physical generation interpretation would require still further identification; none is inferred from this index.

## T905 — full formal anomaly variety, integrality and kernel

The starting representation is precisely T894's old `Γ_u` sectors. Its J0 incompatibility remains. This section is a **representation-theoretic consistency calculation**, not a new admissible physical grading.

On each chirality the colour/weak commutant is `Herm2(C)⊕R⊕R`. Write the lepton blocks

`H+ = 1/2 [[s+u,2(A+iB)],[2(A−iB),s−u]]`,

`H− = 1/2 [[s+v,2(C+iD)],[2(C−iD),s−v]]`,

and triplet/antitriplet charges `(t+r)/2,(t−r)/2` and `(t+w)/2,(t−w)/2`. All displayed variables can be rational. Equality of the two lepton traces s and two colour sums t is **derived** from the two independent mixed linear anomaly equations, not an input charge table.

Set `δ+=u²+4(A²+B²)`, `δ−=v²+4(C²+D²)`. For a 2×2 Hermitian block,

`tr H³=(s³+3sδ)/4`.

The independent local one-U(1) anomaly equations are therefore exactly

`tr H+−tr H−=0`, `a+b−c−d=0`,

`s(δ+−δ−)+3t(r²−w²)=0`.  (1)

The weak/gravitational equations give the first line; colour²-U(1) gives the colour sum; U(1)³ gives the last line. The one-nonabelian/two-U(1) traces vanish since each nonabelian generator is traceless on its irreducible sector. Pure nonabelian cubic anomalies cancel between conjugate colour sectors, and SU(2) has no cubic invariant. This is not a 4D BRST descent implementation. The number of weak doublets is even in this fixed representation, so it introduces no additional Witten parity obstruction here.

### Rational charts — PROVED (all rational Hermitian matrices in this fixed commutant)

Put `m=u−v,n=u+v,l=A−C,k=A+C,h=B−D,j=B+D,p=r−w,q=r+w`. Then (1) becomes the split quadric

`s(mn+4lk+4hj)+3tpq=0`.  (2)

This gives a complete rational locus, not just a sampled conic. On `sm≠0`, take the nine rational parameters `s,t,m,l,k,h,j,p,q` freely and set

`n=−[4s(lk+hj)+3tpq]/(sm)`.

Recover all original variables by half-sums/differences. Boundary charts are explicit: if s=0, require `tpq=0` and leave all other variables free; if s≠0,m=0,l≠0 solve for k; if s≠0,m=l=0,h≠0 solve for j; if s≠0,m=l=h=0 require `tpq=0`. These disjoint conditional charts cover every rational solution. Generic dimension is 9 in the original 12 real parameters (two independent linear and one cubic constraints). A fixed maximal diagonal torus has A=B=C=D=0; it is the dimension-5 spectral locus

`s(u²−v²)+3t(r²−w²)=0`,

or `smn+3tpq=0`. Its generic five-parameter chart is `n=−3tpq/(sm)`; its boundary `sm=0` requires `tpq=0`.

This distinguishes rational **entries** from rational **eigencharges**: δ± can be nonsquare rational numbers, giving irrational eigenvalues. For a rationally normalized charge lattice, √δ± must be rational and the eigencharges commensurate; rational matrix entries alone do not suffice. More generally, if arbitrary real rescaling of the generator is allowed, the exact closed-U(1) criterion is that all nonzero eigencharges have rational pairwise ratios. An exceptional purely irrational common scale is possible: with s=t=r=w=0, traceless lepton blocks with δ+=δ−=2 have eigenvalues ±sqrt(2)/2 and still define a periodic subgroup. Such a subgroup becomes integral only after an irrational overall rescaling. If a nonzero rational eigencharge is present, closedness instead forces all eigencharges rational in that scale. Up to compact lepton-basis conjugacy and an allowed overall normalization, every periodic U(1) is represented by the integral diagonal spectral locus. The conjugating matrix need not have rational entries.

For integral eigencharges let `s,u,v` have the same parity and `t,r,w` the same parity. These congruences plus the diagonal equation characterize integer charges. Divide the eight charges by their gcd for a primitive lattice. The solution set is an algebraic integer locus, **not itself a single additive lattice**. For the full Hermitian presentation impose rational-square δ± and the corresponding parity after clearing denominators. No native charge normalization or preferred integral point is selected.

Complex unimodularity `tr_C Y=0`, **if imposed**, gives `s+3t=0`; it reduces the generic diagonal family to dimension4, with equation `t[(r²−w²)−(u²−v²)]=0`. It does not select a ray. It is an additional complex-trace condition, not the automatically zero real trace of skew generators. `t=s=0` is a dimension4 component of the diagonal trace-zero locus. Native J0 does not repair Γ_u, so treating this family as a physical J0-real chiral hypercharge would be invalid. More precisely, if one simultaneously retains this Γ_u and imposes the required relation `J0Γ=±ΓJ0`, the set of admissible `(Γ_u,Y)` pairs is empty for every Y by T879.A3: a charge constraint cannot fix a grading obstruction. Within the old restricted span `a(B−L)+bT3R`, T894's `b=0` theorem remains unchanged.

### If the native central phase is gauged simultaneously — PROVED_UNDER_ASSUMPTIONS

The preceding locus treats Y as the **one** abelian gauge generator, replacing/choosing the abelian direction. It must not silently be presented as the anomaly locus for two simultaneously gauged U(1)s. If the native central phase `X=I` is retained as an independent gauge generator as well as Y, mixed abelian anomalies add

`tr ΓXY²=tr ΓY²=0`, or `δ+−δ−+3(r²−w²)=0`.

The `X²Y` condition is the already imposed linear anomaly; `X³` vanishes because the two Γ sectors have equal dimensions. Combining this quadratic equation with (1), put `R=r²−w²` and obtain

`δ+−δ−=−3R`, `(t−s)R=0`.

This completely decomposes the rational simultaneous-two-U(1) locus into two branches:

* `R=0`, `δ+=δ−`, with s,t free;
* `s=t`, `δ+−δ−+3R=0`.

Their generic dimensions are 8 in the full Hermitian presentation and 4 on the split diagonal eigencharge locus. Boundary intersections and vanishing charges are included by these exact equations. On the diagonal first branch `r=±w,u=±v`; on the full second branch use `mn+4lk+4hj+3pq=0`, independent of the common s=t. For m≠0 solve for n; for m=0 solve for k if l≠0, then j if h≠0, and otherwise require pq=0. These charts also cover s=t=0 without incorrectly dropping the extra quadratic equation. Thus adding the phase constraint still does not select a unique charge. T894's chiral rational example has s=t=1 and `δ+−δ−=−72/49`, `R=24/49`, so it satisfies this additional quadratic anomaly too; its fourth chiral moment remains nonzero. This is an explicit surviving ambiguity, not only a dimension argument.

If trace-zero Y is additionally imposed the generic dimensions fall to 7/full and 3/diagonal. That is a condition on the proposed Y, not a claim that the identity generator X itself has zero complex trace. Requiring complex unimodularity of the *whole* gauge algebra would remove the central phase rather than retain both generators. Real skew trace and complex unimodularity must not be conflated.

For two independent integral U(1)s the global-kernel character presentation has four columns: `(3,0,0,0),(0,2,0,0),(τ_i,1,1,q_i)`. Its Smith form gives the finite kernel if rank4; rank deficiency gives a continuous kernel. The one-U(1) kernel numbers below are not asserted to be those of this different two-U(1) group.

### Charge-dependent global kernel — PROVED / exact integer control

For primitive integral charges q on the eight sectors, the centre acts by characters `(τ,1,q)`, where `τ=0,0,1,2` on lepton1,lepton2,3,3bar in each chirality. The full kernel lies in `Z3×Z2×U1`: noncentral SU factors cannot act scalarly on their nontrivial irreducible sectors. Its Pontryagin-dual character group is presented by the integer rows

`(3,0,0), (0,2,0), (τ_i,1,q_i)`.

For nonzero charge vector these rows have rank3. Let Δj be the gcd of all j×j minors. The finite kernel is the group with Smith factors `Δ1, Δ2/Δ1, Δ3/Δ2`; its order is Δ3. This proves completeness without a guessed finite phase grid. With all charges zero there is a continuous U(1) kernel and it must not be reported as a finite group.

**Complete congruence classification for integral eigencharges.** Let d be the gcd of the eight charges. If d=0, the kernel is the continuous U1 with no further nontrivial nonabelian central kernel. Otherwise put q=d q0, with q0 primitive. The kernel is cyclic: its projection to U1 is injective, since at phase1 the lepton doublets force the weak centre to be1 and the triplets force the colour centre to be1. For primitive q0 its order divides6: otherwise an element with trivial nonabelian central part contradicts primitivity. More explicitly:

* a factor2 occurs iff **all eight q0 are odd**;
* a factor3 occurs iff there is κ=±1 with `q0_i≡κ τ_i (mod3)` for every sector (τ=0,0,1,2 in each grading);
* hence `|K|=d · (2 if odd, else1) · (3 if triality-congruent, else1)` and K is cyclic.

These conditions follow by evaluating the order2/order3 phase elements; the Smith presentation above gives the same criterion without a phase-grid approximation. Thus primitive faithful global-form intersections are completely described by these finite congruence predicates, together with the displayed anomaly equations and any trace/quadratic constraints. They are not a unique charge table. All 6560 nonzero charge arrays in {−1,0,1}^8 were separately checked against exact integer Smith minors; scaled arrays and the explicit Z6 examples cover nonprimitive/order6 cases. These are finite control points, **not** additional unittest cases. The control is reproducible from the repository root:

```python
import sys
sys.path.insert(0,'tools')
import session35_controls as s35
from itertools import product
from functools import reduce
from math import gcd
for q in product((-1,0,1), repeat=8):
    d = reduce(gcd,q,0)
    if not d: continue
    z = [x//d for x in q]
    odd = all(x%2 for x in z)
    tri = any(all((x-k*t)%3==0 for x,t in zip(z,[0,0,1,2]*2))
              for k in (-1,1))
    expected = d*(2 if odd else 1)*(3 if tri else 1)
    assert s35.central_kernel_invariants(q[:4],q[4:])['order']==expected
```

The following *chiral formal* points obey the one-U1 anomalies, the extra simultaneously-gauged-phase quadratic condition, and complex trace zero in each Γ sector:

* `q+=(−7,7,−7,7)`, `q−=(−11,11,−5,5)`: Smith `(1,1,2)`, kernel Z2, fourth chiral moment −13824.
* `q+=(3,−3,7,−7)`, `q−=(9,−9,−5,5)`: Smith `(1,1,6)`, kernel Z6, fourth moment −2304.

Moments use colour multiplicities1,1,3,3 and omit the common weak-doublet factor2. The nonzero fourth moments prove that positive and negative U1 spectra differ, not vector-like re-labellings. Thus even imposing these global forms plus complex unimodularity does not select hypercharge. The original J0/Γ_u incompatibility still prevents promoting these formal examples to physical matter sectors. An infinite Z2-kernel chiral family without trace-zero restriction is `Y=I+2a Z`, any nonzero integer a, where Z has q+=(7,0,7,0),q−=(9,−2,6,1): the first three moments vanish, the fourth is `−864(2a)^4`, and the charge1 lepton/triplet entries force precisely Z2.

Examples computed independently:

* B−L primitive charges `(-3,3,1,−1)` in both chiralities: kernel Z6, as before.
* Central phase `(1,1,1,1)` in both chiralities: kernel Z2.
* T894's rational chiral example after multiplication by7: plus `(7,0,7,0)`, minus `(9,−2,6,1)`: all anomalies vanish, primitive kernel is trivial. Thus even the global quotient varies across the anomaly locus.

The equations, rational charts, closed-U(1) condition and kernel formula completely characterize this fixed formal representation's abelian ambiguity. They do not derive the representation, fix its real grading, choose a gauge connection or select hypercharge.

## T906 — CST orientation/soldering — NO_GO at native order-only scope

In a time-oriented causally distinguishing continuum spacetime with a spatial reflection symmetry, `(t,x)↦(t,Rx)` with detR=−1 preserves the causal order and time direction while reversing slice orientation. In a finite reflection-symmetric sprinkling/poset the same is an order automorphism. If an order-functorial rule selected a spatial orientation, equivariance under this automorphism would require that orientation equal its negative. No such selection exists on the category containing this object. This is the torsor/fixed-point obstruction, not a numerical loss of accuracy.

Causal order **does** distinguish future from past on a nontrivial ordered set; it does not supply an actual unit normal without metric/foliation information. An unoriented fold line and a sign cocycle need not break the spatial reflection, so they do not cure the obstruction on the reflection-fixed subclass. If an oriented frame/volume form is added as a decoration, the obstruction is removed precisely because orientation is then supplied. Continuum order-plus-volume reconstruction results, with their causal/smooth hypotheses, do not give a finite faithful reconstruction of the required oriented Euclidean slice and soldered product in the present code. This does not close the graded CST→CDT reconstruction problem.

P2 and P5 therefore receive a sharper selection statement but no native S_sol; actual DA/O or Dixon algebraic identities transfer only once the missing data/product identifications are supplied. This proof does not assert that every individual asymmetric causal set lacks every possible orientation convention; it rules out a functorial rule on the stated whole category.

## T907 — CFS fundamental symmetry and orientation — scoped NO_GO / PARTIAL

CFS is not CFT. The actual finite Hermitian implementation is n=1 (2×2 operators), not an implementation of the supplied signature-(2,2) n=2 construction. Its pair-spectral action, boundedness and trace constraint are invariant under simultaneous complex conjugation. In Pauli coordinates this is a spatial reflection. If mirror covariance is required (or antiunitary conjugation is included among the permitted data morphisms), then on a conjugation-fixed configuration there can be no equivariant nonzero orientation-odd selector. This proviso is essential: invariance of a pair-spectral action alone does not identify a mirror with the original object in a category allowing only complex-linear unitary morphisms. Full operator-product data can contain orientation-odd higher traces such as Im tr(xyz), as already recognized by the existing code; we do not claim these data are absent or order/pair-spectrally determined. On a non-fixed minimizer an equally admissible conjugate minimizer has the same values; symmetry of the action does **not** prove that every minimizer is fixed or prohibit spontaneous symmetry breaking. Existence, uniqueness, orientation and module selection remain distinct questions.

Canonical *pointwise* Euclidean sign operators can exist for nondegenerate CFS spin operators (and the code has native spin-projector operations). We do **not** claim that all fundamental symmetries are external or absent. Such a pointwise operator alone does not yield the missing 4D oriented soldering, a global compatible spin-h connection, or a change of the original A/W module category. If a CFS minimizer supplies a J0-compatible gauge-commuting grading on the original A module, T879.A3 still makes it (2,2)-isotypic; the H-free obstruction is independent of minimization. Thus the desired grading is excluded **inside that retained carrier/action/reality class**, not for all possible CFS models.

P3/P6 remain OPEN. P6 also retains the actual Dixon product and the T901 weak-blind involution. No new CFS variational uniqueness theorem is claimed.

## T908 — actual Dixon Peirce corners — PROVED / EXACT_FINITE

Let `p±=(1±U)/2`. On the **actual Dixon table**, U is nuclear and U²=1, so p± are nuclear orthogonal idempotents. They are not central: for an α-odd a, `Ua=−aU`. Define `P_st=L_p_s R_p_t`. Nuclearity makes these four orthogonal linear idempotents with sum1. Their exact ranks are

`dim p+Wp+ = dim p+Wp− = dim p−Wp+ = dim p−Wp− = 32`.

For the plus diagonal corner, `a↦ap+` identifies it with `A^α`. Indeed `p+ a p+=a_even p+`, and for α-even a,b,

`(ap+)(bp+)=(ab)p+`

by the actual crossed-product relations and nuclearity. Since `O^α=H_O`,

`A^α=C⊗H_ext⊗H_O ≅ M4(C)`, real dimension32, centre C.

The minus diagonal corner is isomorphic. The source checks all 1024 model basis products, all 32³ associativity triples of its signed table, U nuclearity on the full table, and the four exact Peirce projectors. Python constructs a separate crossed product in a different basis order and checks the same identities independently.

There are no new weak singlets in either diagonal corner: `h↦hp±` is a **unital corner** H_ext action, and `(ip±)²=−p±`. Therefore its imaginary-unit action has no fixed vector. The fact that it is nonunital on the *whole W* is not a loophole; its corner unit is the identity on its own corner carrier. Nonzero offdiagonal Peirce blocks prevent interpreting W as the direct sum of its diagonal corners. No simplicity theorem for arbitrary nonassociative skew-group algebras is needed for this argument. We do not promote Session31's outer-action simplicity analogy to a new general theorem.

This strengthens P4 specifically at the native U-corner route. It transfers algebraically to P5/P6 when their actual W is supplied; it does not produce their native geometry or symmetry selection.

## T909 — bidirectional crystallography: preserve versus centralize

For `R∈O(3)` the stated lift `g=R⊕det(R)` lies in **SO(4)**. Its soldered lift is an automorphism of E and commutes with α. Because d is an SO(4)-invariant chiral ideal under the soldered geometric action,

`g d g^-1=d`

for **every** such lift. Thus every point-group lift in this setting preserves the *subspace/chiral split*, even though a generic one rotates its three generators nontrivially. A C2 example in the new source has `g d g^-1=d` but does not commute pointwise with d. The Session34 numerical tests were commutation tests, not normalizer tests.

The stronger demand `[g,D]=0 for every D∈d` requires the SO(4) action on V to lie in the opposite quaternionic isoclinic factor. The block form `R⊕detR` has a real eigenvalue ±1; an isoclinic quaternion multiplication with a real eigenvector is ±I. Hence its intersection with the pointwise centralizer is `{I,−I}`. Exactly the C1/Ci point groups satisfy that stronger requirement. Inversion has lift −I4 and equals α on E; it is orientation-preserving in dimension4. It must not be called a reversal of the four-dimensional orientation merely because the original three-dimensional inversion has determinant−1.

**Additive correction to Session34 prose:** retain its exact inversion and noncommutation certificates, but replace “preserving the chiral split restricts the point group to C1/Ci” by “centralizing the chiral algebra pointwise restricts it to C1/Ci.” Preserving α or the chiral subspace is weaker and is satisfied by all the stated lifts. This is a demonstrated counterexample, not an unexplained change of verdict. No crystallographic colour, Higgs, hypercharge or generation theorem follows.

## T910 — no naturally selected minimal complex weak doublet — PROVED (scoped)

This is a new obstruction, distinct from absence of weak singlets on a unital H module. The real quaternionic weak space V **does** admit many weak-commuting complex structures; none is selected by the retained geometric fold data.

Fix n and identify `H_ε → V` by `h↦h n`. The native geometric stabilizer `SO(3)_n` acts by quaternion conjugation on H_ε and, under this identification, by quaternion conjugation on V. The chiral weak derivations d act on V by one quaternionic multiplication side. Their real commutant on V is the opposite quaternion algebra. The geometric SO(3) acts on that commutant by quaternion conjugation, whose fixed algebra is R. Thus

`End_{d,SO(3)_n}(V)=R`,

so no invariant I in it can satisfy `I²=−1`. Weak-commuting orthogonal complex structures alone form the sphere of unit imaginary quaternions S²; the fold stabilizer acts transitively on that sphere, with no fixed point. Choosing one requires an additional spatial/auxiliary axis or a different independently derived structure. This is not implied just by selecting n in V.

On all of E, d separates the weak-fixed H_ε and the quaternionic V. The geometric action on H_ε is `R⊕R³`. Hence

`End_{d,SO(3)_n}(E)=R⊕R⊕R`, dimension3, skew part0.

After complexification, V_C is two copies of the complex weak doublet. A rank-one multiplicity projector would amount to a chosen axis in `C⊗H≅M2(C)`. The only SO(3)-invariant elements of this factor are complex scalars; its only scalar idempotents are 0 and1. Therefore a **single minimal complex doublet cannot be selected by such an equivariant projector**. The preexisting scalar C on the larger complexification does not itself resolve the repeated-doublet selection problem. This is a selection statement, not a claim that abstract complex doublets do not exist. A supplied spinor lift, additional axis, symmetry-breaking datum or changed matter category lies outside its hypotheses and must be justified separately.

Independent exact verification (not an additional JUnit/unittest count) is in `TASK903_PLUS_ADDITIONAL_CONTROLS.json`. In the independent CD model `H⊕H*l`, take `d_i=diag(0,L_i)` and `g_i=diag(L_i−R_i,L_i−R_i)` for i,j,k. All six are checked against the independent octonion product on every basis pair. Fraction nullspaces give joint commutant dimension3, skew0; restriction to V gives dimension1. Reproduction from the repository root:

```python
import sys; sys.path.insert(0, 'tools')
import numpy as np
import session34_controls as c
z = np.zeros((4,4), dtype=object)
d = [np.block([[z,z],[z,c.left(c.QT,i)]]) for i in (1,2,3)]
g = [np.block([[c.left(c.QT,i)-c.right(c.QT,i),z],
               [z,c.left(c.QT,i)-c.right(c.QT,i)]]) for i in (1,2,3)]
assert all(c.is_derivation(c.OT,x) for x in d+g)
k = c.commutant(d+g, 8)
assert (len(k), c.skew_dim(k)) == (3,0)
```

Production implementation status: NOT_IMPLEMENTED as a new registered operation; the proof and independent exact calculation are complete at the stated scope. Applies to P1, and conditionally to P2/P3 when the oriented soldered/fold data are supplied. For P4/P5/P6 it is only a factor-level obstruction, not a classification of all Dixon modules.

## Evidence, dependencies and limits

New production operations (existing `FiniteAlgebraFieldAction → CCDRFinitePathAlgebra → shared MathTool → typed flow`):

* `native-carrier-category-certificate` (DAOModuleFlow): T903 finite envelopes, commutants, marked fold stabilizer, Clifford comparison and T909 normalizer/centralizer distinction.
* `soldered-dirac-symbol-certificate` (DAOModuleFlow): T904 arbitrary rational covector symbol and normalization; analytic/global proofs are text, NOT_IMPLEMENTED analytically.
* `dixon-peirce-corner-certificate` (TwoTierFlow): T908 actual Dixon products and corners, not a matrix replacement of W.

Six new JUnit tests cover both orientations, zero/nonzero/rational covectors, actual Dixon product, invalid input shapes/signs, registrations and existing split-spinor bounds. Ten new independent Python tests cover the CD envelope, J0 symbol obstruction, exterior/Hodge form symbols, independent Dixon corners, generic/boundary anomaly charts, full Hermitian charts, integral kernel minors and fold-topology examples. Significant text-only theorems are not mislabeled as new Java implementations. The tensor-carrier counterexample uses the already independently checked factor derivations and the exact tensor Leibniz/commutation proof, not a new full128 matrix test.

The finite Clifford comparison **uses** Campaign31/32 `RationalClifford.basis/multiply` on signature(0,4), dimension4; all 256 blade products are compared with actual soldered left-multiplication products. This is a universal-property check, not substitution of a generic Clifford algebra for O. The split-spinor implementation accepts only Cl(n,n), n≤3; Pin and spin-atlas source bounds were inspected, not applied as a physical lift. No infrastructure-only builder was added. Generic heat/zeta, Laurent-loop, K-theory and BRST builders were not passed a manufactured native input.

Dependency direction: T861/T862 and T879.A1/A2 → T903; T876.B/T891 and T879.A3 → its retained-module/reality scope; T898/T899 + normalized symbol + smooth closed hypotheses → T904; T894/T897 + formal Γ_u representation → T905; T795 orientation loss → T906; CFS mirror invariance + T879.A3 → T907; actual T878/T901 Dixon multiplication → T908; T861 equivariance + T879.A1 and actual commutation tests → T909. T880 remains a preserved input, not rederived. No node assumes an SM representation as its answer.

**Next highest-value task T911:** formulate and prove/refute a native matter-carrier/gauge-forgetting selection principle distinguishing the explicit T903 constructions. In particular determine whether a variational/connection principle selects B_d and a separate tensor slot while retaining the requisite real, first-order, fold and global bundle conditions. Absent that selection, larger natural representation spaces do not constitute a CCDR→SM derivation. Further independent frontiers: T912 refinement-compatible discretization of the normalized B_ε with a specified domain/boundary prescription; T913 admissible real structure and anomaly locus on a *selected* carrier, rather than physical interpretation of the rejected Γ_u family.
