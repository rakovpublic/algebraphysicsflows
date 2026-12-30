# S124c4 — local support, observability, and serial descent obstruction

**Scope:** actual finite CCDR source-label configurations and their existing generated first jets. The complete Standard Model and the native asynchronous reset-to-spinor map remain unproved. The new obstruction concerns a fixed labelled object; it does not identify a native physical event with a site in that object.

## T15683: native bridge boundary

`CascadeHistory` preserves declared rank-one sequencing and distinguishes it from a native history. `TriggerCascadeAdmission`, `CascadeState`, `TransitionState`, `UpdateLaw`, and `ResetDifferentialCertificate` do not furnish an actual native post-state and its derivative into S124's labelled spinor jet carrier. The finite S90 `BASE+COMM` profile still permits two state-update readings with different later folds; neither is adopted. In particular, it would be unjustified to equate a support index with a spacetime region or event based on rank or count. We test the extra hypothesis of a fixed-object change depending on one actual labelled site, without adopting that hypothesis as CCDR. AD-226 one-dimension-per-local-event reduction and `χ_D^sat → 1` remain separate from jet provenance.

## T15684–T15688: exact support and pullback

Let `G` be the S124c1 generated affine jet space, `B=h(G)` its horizontal projectivization, `O` the common complexified Spin orbit in `B`, `Q=B/O`, and `π:G→Q`. For a subset `S` of actual labels let `X_S` be the coordinate subspace of tuples vanishing outside `S`. The typed `local-jet-support-s124-c4` operation computes

```
G_S = G ∩ X_S;      B_S = B ∩ X_S;      Q_S = π(G_S).
```

The support restriction is the exact kernel of the complement evaluation on the stored basis. All generated tuples factor as `u_v=T p_v` for a linear map from the source label span `W`; fixing the complement imposes `T|span{p_v:v∉S}=0`. Therefore `dim G_S ≤ 16(rank W−rank W_outside)` before cone and incidence equations further reduce it. For a singleton whose label lies in the span of the others this forces `G_S=0`.

Componentwise horizontalization proves `h(G_S)⊂B_S`, not the reverse. On source0 at sites `{0,1}` the label freedom is zero and `G_S=0`, but `B_S` is one-dimensional. There are 344 strict affine-to-ray support gaps among 936 subsets. The distinction is not a substitute for the previously derived strict-horizontal/global explanation. It comes from allowing radial corrections at *unselected* vertices before projectivization.

For disjoint sites the singleton affine spaces add directly. Their sum is proper in `G` at **every** catalogue object; the full-support dimension deficits, in order 0–15, are `19,25,19,12,20,31,19,10,31,25,6,19,19,27,13,10`. At sources 0, 1, 5, 6, 12 and 13, all singleton affine spaces vanish. Consequently even allowing arbitrary one-site displacements preserving the fixed affine jet space cannot connect arbitrary affine jets by any finite sequence of such changes. On the other hand the images of the singleton affine spaces span `Q` everywhere (including both objects where it is nonzero). This is an output-span statement, not a statement about a local rule on quotient classes.

`local-jet-pullback-s124-c4` uses an actual S124c1 arrow with object-identical target and pulls `S` back through its label matrix. In this catalogue the arrows are genuine injections on the label indices, so supported affine/projective fields restrict into the inverse image support; the inverse image of a composite agrees with the iterated inverse image. The operation compares the restricted columns with the actual target-side profile after pullback, rather than just assigning matching dimensions. Independent verification covered 209 arrow/support cases and 42 compositions.

## T15689–T15690: input observability and a shape-independent singleton theorem

Put `e=e_S:G→X_S` for evaluation on `S`, `N=ker π`, and define

```
Obs(S) = e(G)/e(N) ≅ Q / π(G_{S^c}).
```

The isomorphism sends `π(u)` to `e(u)` modulo `e(N)`; its kernel is exactly `π(ker e)`. For a change `u ↦ u+δ(e(u))`, with `δ(0)=0`, all-affine admission and strict output locality imply `δ(e(u))∈G_S`. If the update descends to a function on `Q`, its quotient displacement factors through `Obs(S)` and lands in `Q_S`. Thus the maximum rank of an unrestricted linear local quotient displacement is at most `min(dim Obs(S),dim Q_S)`. In the class of all abstract linear local rules this bound is sharp: choose a linear map of that rank between these two spaces, then lift its range through a linear section of `G_S→Q_S`. This proves only a linear-algebra existence theorem, not incidence-preserving finite spinor motion, a bounded block model, or a physical reset selector.

At every one of the 81 addresses, the evaluation of **affine common Spin orbit directions alone** has complex rank 11, equal to the full pure tangent and generated evaluation. These orbit directions lie in `N`. Therefore `Obs({v})=0` at every address. A descending normalized one-site rule that depends only on that site's jet data is the identity on `Q`: for any `u`, choose `k∈N` with `e_v(k)=e_v(u)`, and compare its displacement with that for input zero. The argument does not require linearity, a bound on block sizes, or real rather than complex matrices. It *does* require a fixed configuration, all affine lifts, strict support, and dependence only on local jet data. It does not cover input regions with additional state, changes of configuration, or maps that never descend.

Source4 requires at least four observed sites for a nonzero abstract linear displacement on `Q` (e.g. `{0,1,3,4}` achieves the rank-one bound). Source10 requires at least three; `{0,1,2}` and `{0,1,3}` achieve rank two over `Q(i)` in this unrestricted model, and all four sites are needed for full observation. Yet a *single* site can support all output quotient directions at each source. These distinct input and output calculations explain why a one-site nontrivial declared relation can exist without giving a one-site quotient map.

## T15691–T15694: bounded block algebra, admission audit, and serial no-go

For a singleton, restrict to the existing ordered interleaved `16 × (2×2)` block shape and write the comparator as `J=I+K` at that site, identity off it. The unknowns are the 64 rational entries of `K`, with no complex-linearity assumption. Let `p_v` be the displayed base label, `E=e_v|G`, `C` an annihilator of the evaluated localized affine space `G_{\{v\}}`, and `F` the projection of that localized space to the actual quotient via an arbitrary linear extension to the local ambient array. The exact equations are

```
K p_v = 0,          C K E = 0             (base and transport of every affine lift),
F K e_v|ker π = 0                         (single-valued quotient transport).
```

The extension of `F` does not affect admitted outputs. The solution spaces are associative under multiplication of displacements: in ambient coordinates `K p=0` and `K G⊂G` are preserved by products; preservation of `ker π` is also closed under products. No nonsingularity is required; after choosing a nonzero parameter perturbation, `I+tK` is invertible off finitely many roots of its determinant. `local-jet-block-audit-s124-c4` checks an actual registered S110 declared comparator for site identity, offsite identity, and exact shape, then compares parameter membership with the earlier direct relation solver. The known single-coordinate `2I₂` controls at source4/site0 and source10/site0 transport every affine lift but do not descend.

The exact 81-address chart verification finds trivial individually descended action everywhere. At source4/site0 the all-affine and descending parameter dimensions are 42 and 38; at source10/site0 they are 50 and 34. The all-affine image of potential quotient displacements has real dimension two and eight respectively. Source10/site3 has a four-real-dimensional localized quotient, only two of which occur as displacements in this bounded class.

`local-jet-joint-blocks-s124-c4` computes the complete simultaneous descent equations for distinct addresses, requiring affine admission at each individual step. Disjoint displacements have zero product in either order on the ambient labelled space; their affine serial composite is exactly `I+Σ K_v`. The joint quotient condition is `Σ πK_v|N=0`; its induced displacement is evaluated only after the affine composition. In principle defects could cancel. For all **78** nonempty address subsets of the only two nonzero residual objects, the exact kernel has dimension equal to the sum of the individual descending parameter dimensions; hence it is the direct sum of those individual kernels. On the full address sets the dimensions are `102→94` and `122→78`, with **zero induced quotient displacement**. Repeated factors at one address may be grouped by associativity since each preserves `G` and the fixed base: this proves a no-go for *any* finite fixed-object sequence in the stated separately admitted shape whenever its affine composite descends. It is not a limit on all native asynchronous reduction.

The earlier common Spin-circle unitary has nontrivial quotient action and preserves the entire affine object, but its literal one-address factors each fail individual affine admission on both residual objects. Thus it does not contradict the serial no-go. This identifies the precise hypothesis violated by a genuine example rather than dismissing it as an abstract shape mismatch.

## T15695–T15696: exact finite line test and nonlinear obstruction

`local-straight-jet-s124-c4` tests a supplied admitted singleton affine direction `u` on the prescribed line `p_v+t u`, keeping every other label fixed. Profile equations are linear; base and first derivative give zero mixed edge polarization along the line. For the moving label, pure-cone polarization expands exactly as `β(p_v+t u,p_v+t u)=t²β(u,u)`. Tested incident edges have rank seven at zero; remaining rank at most seven is certified by evaluating the matrix of the two native Clifford annihilation maps at nine distinct rational parameters. All 8-minors have degree at most eight. If all vanish there they vanish identically, and the rank-seven and nonzero-purity requirements hold on the open stratum containing zero. A nonzero quadratic or a higher-rank sample is an explicit obstruction to *this line*, not to any curved lift with that derivative.

In fact, on the nonzero pure locus mixed polarization implies the weak rank condition: by complex Spin equivariance put the fixed neighbour in the vacuum frame, in which `β(1,z)=0` leaves only scalar and two-form parts of `z`. For `z=a+ω`, self-polarization is exactly the five Plücker quadrics `ω∧ω=0`, so `ω` is zero or decomposable. Contractions annihilating `ω` give at least a three-dimensional common annihilator. The existing native Fock tensor was checked symbolically in these vacuum coordinates (66 monomials; five independent quadrics). Production retains the edge-rank check so its conclusion is independently certified on the actual ordered edges.

Of 321 checked chart-derived local directions, 289 pass the straight-line test and 32 fail the pure quadratic; none first fail by edge rank. For example source4/site0 has `u=e₂+e₉` (zero-based native even spin coordinates) in its generated supported first-jet space, but `β(u,u)≠0`. A first-order supported tangent is therefore not sufficient even for this explicit finite motion.

## T15697: execution status

Seven new independent checkers passed; the eight inherited Session124 receipts reproduced byte for byte. Java test source covers parent/shape rejection, support and pullback ranks, explicit quadratic obstruction, single-site relation admission, and full-address composition ranks. The focused command and full clean Maven tests for both tracked modules were attempted and stopped with exit 127 before compilation. Java/Python runtime comparison, CI, and Lean were not run.

**Next unused task T15698:** either derive a parent-marked source-changing event and affine lift, or show precisely which actual source change or extra local state could evade the fixed-object hypotheses. None is provided here. Physical gauge/quotient, charge, chiral matter and family count, scalar/interactions, anomalies, and Lorentz/continuum gauging remain open. P7 fixed atlas `UNREPAIRED 15:0 / DNT`, original fixed-`(A,J)` AD150, native AD229, completed-S-only elimination, and AD-85 are unchanged. No original physical closure or new physical premise.
