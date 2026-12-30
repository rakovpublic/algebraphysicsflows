# S124c5 — actual source-changing arrows, finite radial lifting, and coherent descent

## T15698 — what changes source, and what still does not

This continuation starts at S124c4 delivery `20efea59cc3558177cbdfa364982f3e0c30f0054`. The S109/S124 labelled restriction is an actual source-changing algebraic arrow: for labelled injection `i:C→F`, it pulls fine fields back to retained coarse fields. The inverse lifting problem asks for a fine field with that restriction, not for a reversal of physical time. The typed incidence producer identifies a graph address and its given spinor labels; it does not bind them to pre/post states of a native asynchronous event. The existing topology transition, update-law and reset producers still do not supply that state-to-label marking. Neither the direction of the label map nor the existence of a fine lift marks a physical event. No update law, global selector, rate, time parameter, or gauge premise is adopted. AD-226 and `χ_D^sat → 1` remain unchanged.

## T15699–T15704 — affine liftability, its exact cause, and ray repair

`source-jet-extension-s124-c5` takes the actual S124c1 arrow and computes kernel, image and cokernel of its native field restriction in each existing domain (full horizontal, generated affine, projectivized generated, strict horizontal, common Spin orbit). A coarse vector is liftable iff its exact coordinates in the image complement vanish; returning an affine lift means returning one representative plus the separately available free-fibre basis, not selecting a physical value. The kernel is supported precisely *within* the introduced sites (zero at all retained sites); it need not use every introduced site. Zero-padding coarse coordinates is not a profile extension: every one of the 12 nonidentity arrows has positive zero-fill defect.

For the unrestricted profile the generated tuples are evaluations of a linear map on the actual fine label span. Restriction to its retained label span is surjective, with free dimension `16(rank W_fine−rank W_coarse)`. For a choice of unrestricted lift `s` and raw invisible subspace `K`, a constraint matrix `A` admits that coarse generated affine jet exactly when `A s` vanishes modulo `A K`. This obstruction class does not depend on the particular lift `s`. The operation builds the residual covectors by exact linear elimination, and proves equality with the direct restriction cokernel. It separately filters by pure cone, mixed edge polarization and rank-seven derivative, instead of treating all zeroes equally. In the 28-arrow category:

- Ten of twelve nonidentity arrows have no affine cokernel and two do: `3→5` and `3→8`, both one-dimensional. The loss first occurs at mixed edge polarization; rank-seven derivatives add no further restriction to these relative fibres and add no further affine loss on the tested arrows.
- All twelve nonidentity arrows are surjective in the projectivized generated domain. Strict horizontal restriction is not interchangeable with this: four nonidentity arrows have a strict cokernel (`1→9`, `3→5`, `3→8`, `11→13`, dimensions `1,2,1,1`).
- For both obstructed arrows, the loss is entirely in coarse radial representatives: on the four original source3 sites its functional is, up to nonzero scale, `c₀−c₁+c₂−c₃` on `u_v=c_v p_v`. The first fine object has no raw profile freedom, the second has 16 raw freedoms and six admitted affine freedoms, yet its extra dimensions do not remove this coarse obstruction.

The diagram `G_fine→G_coarse` and its projectivized version commute under componentwise horizontalization. Both vertical maps onto their projectivizations are surjective. Thus the affine cokernel surjects onto the ray cokernel; its kernel consists of radial-only failures. `source-jet-representative-s124-c5` gives an exact lift if the supplied affine representative is liftable, and otherwise checks the relaxed ray problem and returns a fine affine lift plus the actual radial correction at retained labels. For the obstructed isolated radial direction at site 0 of source3, there is no exact affine lift down either branch; its ray jet is zero and lifts as zero. Thus lifting the ray does not reproduce the specified representative.

## T15705 — composable relative fibres

`source-jet-sequence-s124-c5` requires identity of the actual coarse, middle, and fine parents and equality of the certified direct arrow with ordered composition. For fine-to-middle `g` and middle-to-coarse `f`, it constructs the actual maps of the six-term sequence

```
0 → ker g → ker(fg) → ker f → coker g → coker(fg) → coker f → 0.
```

The maps are inclusion, `g` restricted to `ker(fg)`, projection from `ker f` to `coker g`, `f` on cokernel representatives, and final quotient. The sequence is exact: a middle kernel vector lifts iff it lies in `im g`; a middle cokernel class maps to zero iff its representative differs from a `ker f` vector by `im g`; the last map is the quotient `C/im(fg)→C/im f`. Code verifies adjacent zero compositions and ranks in each actual domain. Across all 42 catalogue compositions, the affine contribution `rank f−rank(fg)` is zero. The strict domain on `12→11→13` still has a nonzero connecting map of rank one, even though no new coarse target loss appears on that path. These are statements about labelled restriction, not temporal reset composition.

## T15706–T15708 — finite same-span extension and a quadratic obstruction

On equal label spans a prescribed coarse radial tuple in the coarse fixed profile has exactly one candidate fine tuple in the fine fixed profile. `fine-radial-extension-s124-c5` constructs it, then checks nonzero pure labels, mixed polarization and rank seven on the actual fine edges. Failed candidates are kept separate from admitted outputs.

For `3→5` the coarse labels are the four independent points of the actual two-mode chart rectangle, and the additional fine labels are at edge midpoints. With nonzero coarse scales `λ=(λ₀,λ₁,λ₂,λ₃)`, the unique candidate's pure quadratic conditions vanish identically. Its mixed polarization equations span the single polynomial

```
λ₀ λ₂ − λ₁ λ₃ = 0.
```

The exact coefficient table on the ten quadratic monomials derives this from fine edges `(1,5)` and `(3,7)`; it is not imposed as a target condition. At the given base all edge ranks are seven. Along the indicated finite determinant locus pure/mixed conditions imply rank at most seven, and exact rank seven holds on the open stratum around the original point (the nonvanishing base minors stay nonzero there). The five independent off-base checks also confirmed it for the curved family below. Linearizing the equation gives the alternating covector above. For `λ=(1+t,1,1−t,1)`, the derivative is admissible, but the straight radial path fails the fine extension test by `−t²`. The distinct curve `λ=(1+t,1,(1+t)⁻¹,1)` has the same first derivative and admits the fine extension on the open stratum; neither curve is selected by CCDR. The coarse rays in both curves stay fixed. This is an obstruction to this prescribed finite representative motion, **not** to every curve with that velocity.

## T15709–T15710 — an actual failure of simultaneous affine gluing

For two refinements of one object with identical retained parent, take two fine affine lifts of compatible fine ray jets. Their coarse difference `δ` is radial. Changing either fine lift without changing its ray jet changes `δ` by an element of

```
C = r₁(rad G₁) + r₂(rad G₂).
```

Therefore the class of `δ` modulo `C` is a well-defined obstruction; it vanishes exactly when the two fine ray jets can be realized by affine lifts with the same actual retained velocities. `source-jet-fork-s124-c5` computes the possible-gap basis, radial-adjustment basis and coherent fine lift coefficients, returning lift data only on the admitted class. The resulting projective cokernel is `possible gaps / C`.

Exactly one of the 16 nontrivial fork pairs has a nonzero obstruction: `5 ← 3 → 8` in label-injection orientation. The projective pair space has dimension 36; the affine pair space has dimension 37 with a two-dimensional horizontalization kernel, so its image is dimension 35. The possible radial gaps have dimension three and the corrections span the two explicit coarse radial vectors `(1,1,0,0)`, `(0,0,1,1)`. The gap `(1,0,0,1)` lies in the shared affine lifting hyperplane and is not a correction. Lifting it on branch 5 and taking zero on branch 8 gives nonzero fine ray velocity on branch 5 with zero retained ray and zero other branch. These compatible ray fields have no coherent affine lift. Pairwise ray surjectivity is therefore not a guarantee of global compatible affine reconstruction.

## T15711–T15715 — complete catalogue, coherent reduction, and continuous symmetry

`source-jet-diagram-s124-c5` forms the exact compatible-section kernel for an explicit list of actual objects and arrows; it does not claim completeness for arbitrary submitted lists. The independent catalogue verifier reconstructs all 16 objects and 28 arrows, merges only the retained-label occurrences identified by those arrows, and solves local incidence normals in that actual common ambient field. It finds six components. The coherent generated affine, projective, strict-horizontal and common-orbit dimensions are **232, 209, 198, 204**. There is a one-dimensional failure of coherent affine-to-projective lifting, exactly the fork above, and a 24-dimensional coherent radial kernel. The strict-horizontal sections at source8 lose one additional dimension globally beyond its one-arrow local availability.

`source-jet-reduction-s124-c5` compares the actual identical four diagram modes. The kernel of the coherent projective-to-objectwise-quotient map consists of compatible orbit fields. In this catalogue the map is onto the five-dimensional coherent quotient, supported only by the isolated source4 and source10 objects. Dividing the coherent projective space instead by **one simultaneous diagonal Spin orbit** removes only 45 dimensions and leaves 164, not five. The difference of 159 is compatible orbit freedom beyond the simultaneous diagonal group. These are two inequivalent algebraic reductions; neither is a physical gauge adoption.

The one diagonal ambient Spin raw-ray stabilizer has zero Lie algebra (direct reconstruction from all labelled points, agreeing with orbit rank 45). Thus this particular recipe cannot produce a connected weak or colour group; it says nothing about possible finite stabilizer components. Allowing a separate simultaneous stabilizer for each connected component still acts on the five-dimensional quotient with only a two-dimensional **abelian** Lie image: the nonzero factors come from the two isolated objects. No nonidentity native label arrow carries a nonzero residual class. This strengthens the finite route's obstruction without excluding source-changing dynamics outside this labelled catalogue.

## T15716 — verification and remaining scope

Five new independent exact checkers passed. All 15 inherited Session124 receipts reproduced byte for byte. The focused Java test command and full clean test commands for both `groupimp` and `testjson` were attempted and exited 127 before compilation: Java and Maven are absent. No Java runtime, cross-language compiled comparison, CI or Lean result is claimed.

The **next unused task is T15717**: locate or obstruct a genuinely parent-marked physical event map outside the finite label-restriction route, preserving one-dimension-at-a-time asynchronous state provenance. The full Standard Model is not derived. Physical gauge/quotient, hypercharge, chiral matter and families, Higgs/interactions, anomalies and Lorentz/continuum gauging remain open. P7 fixed atlas `UNREPAIRED 15:0 / DNT`, original fixed-`(A,J)` AD150 bound, native AD229 induction, completed-S-only elimination and AD-85 are unchanged. No original physical closure or new physical premise.
