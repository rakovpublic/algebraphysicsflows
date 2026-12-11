# Session 23 mathematical results — Tasks 719–732

Starting HEAD: `f15b95ceef377cc1d01d3da0138c60a44bd77cfe`, branch `ccdr-derivation-audit`.
This is an uncommitted continuation, not a reapplication of Session 22. No Standard Model derivation is obtained; no N1–N6 gate is promoted to PASS.

## Conventions and evidence

All module classification below is over **C**, with finite-dimensional unital *-representations and unitary equivalence, unless stated otherwise. Rational matrices implement exact finite controls of complex representation-theoretic statements; they do not enumerate all complex entries. An opposite-algebra representation, a right action, an antiunitary real structure, a bilinear pairing, and a Hermitian pairing are distinct data.

For anti-Hermitian gauge Lie generators X, invariant complex bilinear forms satisfy `X^T B + B X = 0`; invariant Hermitian forms satisfy `X† H + H X = 0`. The latter are abundant on unitary modules. No nonzero Majorana coefficient follows just from existence of a bilinear channel.

Implementation follows the existing owner `FiniteAlgebraFieldAction` → `CCDRFinitePathAlgebra.unary` → `ConcreteMathematics/MathTool` → `DAOModuleFlow` (and only genuinely generic operations on `TwoTierFlow`). Native tests invoke the registered operations through typed flows. Independent Python uses SymPy exact polynomial arithmetic, exact sparse rational elimination, Smith forms, and separately labelled numerical spectral search. Final command outcomes are in `TASK719_PLUS_VERIFICATION_SUMMARY.json`; no CI was triggered or verified.

## T719 — Order-zero classification for specified semisimple algebras

**Question.** Is the displayed Session 22 commuting split unique?

**Setup / inputs.** Fix a faithful left algebra `A = ⊕_i M_(n_i)(C)` and its module `V = ⊕_i C^(n_i) ⊗ C^(m_i)`. Fix the right algebra `B = C ⊕ M_d(C)`. These algebras and the left multiplicities are assumptions, not consequences of CCDR. A right action is a *-representation of `B^op` commuting with A. Since transpose identifies each complex matrix algebra with its opposite, its simple right modules have dimensions 1 and d.

**Derivation.** Central left idempotents force a commuting right action to preserve each left isotypic summand. By Schur's lemma its image lies in `A' = ⊕_i I_(n_i) ⊗ M_(m_i)(C)`. The finite-dimensional semisimple module theorem then decomposes each multiplicity space uniquely, up to unitary equivalence, as `C^(s_i) ⊕ (C^d ⊗ C^(t_i))`, with `s_i + d t_i = m_i`. Conversely each such nonnegative integer table gives a commuting *-action. Faithfulness of B is exactly `Σ s_i > 0` and `Σ t_i > 0`. Distinct tables cannot be conjugate by A-commutant unitaries: the ranks of B's central idempotents on each left isotypic block are invariants. The joint commutant is `⊕_i (M_(s_i)(C) ⊕ M_(t_i)(C))`, with zero-size factors omitted.

For Session 22's **fixed** `rho = su(2)_L + T3_R + 1`, its associative envelope is `M2 ⊕ C ⊕ C` on multiplicities `(4,4,4)`. Its dimension is 6 and its commutant dimension is 48. Fixing the candidate right envelope `C ⊕ M3`, each `t_i` is 0 or 1 and faithfulness excludes only `(0,0,0)`. There are exactly **seven** unitary-equivalence classes. The natural colour/lepton split is `(1,1,1)`, with joint commutant `C^6`; it is not unique under order zero alone.

**General solution parameterization.** More generally, for any specified finite-dimensional complex C*-algebra `B=⊕_j M_(d_j)(C)`, replace the two columns by a nonnegative integer matrix `r_ij` satisfying `Σ_j d_j r_ij=m_i`. Faithfulness requires every column nonzero. These matrices classify **all** commuting unital *-actions up to A-commutant unitary equivalence; if the right algebra is specified only up to isomorphism, also quotient by permutations of equal-dimensional right factors. If B is allowed to vary, all right-image possibilities are the multisets of nonzero columns `(d_j,(r_ij)_i)` satisfying those same row equations. For the fixed rho with multiplicities `(4,4,4)`, every d_j≤4 and at most 12 columns occur, so this is a finite, complete parameterization of all finite-dimensional associative *-right images, not just the candidate colour algebra. The native enumeration operation implements the C+M_d specialization; the more general parameterization is a proof-level classification, not a claim that its full enumeration is implemented.

If instead the fixed left action is the **whole** six-sector gauge image, its commutant is `C^6`. No faithful noncommutative right algebra can embed there. In fact all unital *-right images are exactly the subalgebras of C^6 constant on the blocks of a partition of the six labelled sectors. To prove this, define sectors equivalent when all functions in the subalgebra agree on them; finite-dimensional spectral projections separate distinct equivalence classes and generate every block indicator. Conversely those block indicators define a unital *-subalgebra. Since A-commutant unitaries are sector scalars, they cannot exchange distinct left-sector labels. Thus there are Bell(6)=**203** labelled image embeddings, with abstract right algebra C^k for a k-block partition (right-factor relabellings do not create a new image). Nonfaithful abstract B may additionally have arbitrary invisible kernel, so it cannot be classified from this representation alone. These different left-action questions must not be conflated.

**Opposite correction.** `a ↦ a^T` reverses multiplication, so `V^T` in T714 was not a left A-module under that prescription. `Hom_A(V,V^T)=0` was ill-typed. Its computed equations `Xa=a^T X` do have only zero solution for n>1: diagonal units force X diagonal, and off-diagonal units force all diagonal entries to zero. A faithful right `M_n` on the fundamental left `M_n` module is impossible by its scalar commutant, but scalar right actions are not excluded.

**Status.** PROVED UNDER ASSUMPTIONS (complete classification for the specified A,B and V); EXACT FINITE / IMPLEMENTED for supplied integer multiplicities. The general parameterization above covers finite-dimensional complex C*-right images; it does NOT classify arbitrary nonunitary/nonsemisimple actions, real forms, or nonassociative octonion module categories.

**Control / implementation.** `semisimple-commuting-right-actions`; JUnit `task719AllSevenSplits`, `task719NonSMAndRejectedDomains`; independent enumeration and commutant dimension control. General input supports `d=2..24`, 1..6 left factors, multiplicities 1..24, at most 100000 tables; mathematically the theorem has no such finite implementation cutoff.

**Paths/layers/dependencies.** P1 conditional module/H8 result. The abstract finite associative classification is available on both flows, but does not identify any Two-Tier fibre with an associative algebra. Dependencies: specified rho, specified B, semisimple module theorem, Schur lemma. Open: native selection of A,B, multiplicities, chirality, and real form.

## T720 — First order plus full rank selects the split; Yukawa space

**Question.** Can another mathematical consistency requirement distinguish the seven cases?

**Setup.** Use T719's three left blocks. The 8-dimensional weak-doublet block has positive grading and the two 4-dimensional right-singlet blocks negative grading. This grading and the algebras are inputs. D is odd and self-adjoint, so its data are a complex map `T: V+ → V-` and its adjoint. Impose the full associative first-order condition `[[D,rho(a)],sigma(b)]=0`.

**Derivation.** The central projection of A onto V+ acts as identity on V+ and zero on V-. Its first-order equation forces T to intertwine B. Conversely for this block pattern, rho(a) acts on V+ through its M2 factor and on each negative block scalarly. If T is B-linear, each commutator `[D,rho(a)]` is B-linear, so all first-order equations hold. Thus first order is exactly B-linearity of T here.

Let `s_i=4-3t_i`. B-multiplicities are `(2s_0,2t_0)` on V+ and `(s_1+s_2,t_1+t_2)` on V-. Complete reducibility gives

`rank_max(T) = min(2s_0,s_1+s_2) + 3 min(2t_0,t_1+t_2)`.

An invertible T exists iff `2t_0=t_1+t_2` (and then also `2s_0=s_1+s_2`). With `t_i∈{0,1}`, the solutions are all zero or all one. Faithfulness removes all zero. Therefore **invertible odd first order selects the natural split uniquely, up to the T719 equivalence**. In the other six faithful classes, maximal ranks are `2,2,5,5,5,5`; the natural one has rank 8.

For the natural split, `Hom_B(V+,V-) = M2(C) ⊕ M2(C)` (lepton and colour-preserving quark maps), of complex dimension 8. The colour block is tensored with `I3`. This derives the usual block shape **from these input modules**, not the coefficients, a selected Higgs potential, or a nonzero/neutrino mass. Arbitrary complex coefficients remain possible.

**Status.** PROVED UNDER ASSUMPTIONS, including full rank when uniqueness is asserted. Full rank is not forced by the zero/first-order equations: D=0 always solves them. Consequently H8 becomes conditionally unique, not unconditionally derived.

**Control / implementation.** `semisimple-odd-intertwiner-rank` is a reusable exact rank/solution-dimension operation for supplied graded `C⊕M_d` multiplicities. Native tests classify all seven and select exactly one rank-8 case through both flows. Independent control constructs actual invertible blocks and checks commutation.

**Paths/layers/dependencies.** P1 H3/H8/Higgs-Yukawa, conditional on T719, grading, first order, and the extra invertibility selection. Generic rank theorem on both flows does not transfer P1 matter to P4–P6. Open: native nondegeneracy, first-order selection, coefficient constraints and scalar dynamics.

## T721 — Symbolic anomaly ideal and the precise left-blind obstruction

**Question.** What exactly follows from the anomaly equations, neutral singlet and invariant pairing?

**Setup.** Sector order `(Q,L,u,d,nu,e)`, dimensions `(6,2,3,3,1,1)`, left/right signs `(+,+,-,-,-,-)`, with right particles in colour 3 and the chirality sign accounting for conversion to left-conjugate fields in anomaly sums. Charges are `(Q,-3Q,Q+a,Q-a,-3Q-b,-3Q+b)`. Their three-parameter form already imposes mixed-colour, mixed-weak and gravitational linear conditions within the chosen multiplets; those multiplets are inputs.

**Derivation.** The linear signed sum is `6Q-6Q-3(Q+a)-3(Q-a)+3Q+b+3Q-b=0`. The identities `(Q+a)^3+(Q-a)^3=2Q^3+6Qa^2` and `(-3Q-b)^3+(-3Q+b)^3=-54Q^3-18Qb^2` give the cubic `18Q(b^2-a^2)`. This is a coefficient identity in `Q[Q,a,b]`, now also evaluated as a polynomial identity in Java's existing `MultivariatePolynomial`, not inferred from integer-grid samples.

Over Q, R, or C, which all have characteristic zero, its reduced zero variety is `V(Q) ∪ V(b-a) ∪ V(b+a)`. The factors are distinct irreducibles; the principal ideal is square-free/radical. In characteristic 2 or 3 the factor 18 vanishes, so this statement is not transferred to those coefficient fields.

On `b=-a`, `nu=0` gives `b=-3Q`, `a=3Q`, hence `(Q,-3Q,4Q,-2Q,0,-6Q)`. The other non-left-blind plane is the right-singlet label image, with attention to which singlet is declared neutral. On `Q=0`, neutrality of nu gives b=0 but leaves a arbitrary. In particular `(0,0,1,-1,0,0)` is an anomaly-free, nonzero abelian generator, compatible with the displayed commuting split, a neutral nu and nonzero nu pairing. The whole module remains faithful for the direct-product Lie algebra: su3, su2 and the nonzero abelian action are independent. Mere module faithfulness, order zero, anomaly cancellation and existence of a Majorana channel therefore do **not** exclude this plane.

A useful stronger conditional criterion exists: when Q=0 and nu=0, **both** nu and e are neutral trivial one-dimensional modules. Their symmetric invariant forms include `Sym²(C²)`, dimension 3. Thus requiring the **entire symmetric invariant pairing space to be one-dimensional** excludes this branch. That uniqueness condition is additional input, not implied by existence of one pairing or by CCDR. On the SM ray all charges except nu have no opposite counterpart; the full bilinear invariant space is one-dimensional on nu, while invariant Hermitian forms remain a six-parameter commutant family.

**Status.** Symbolic identity and radical variety PROVED; hypercharge selection PROVED UNDER ASSUMPTIONS; H7 remains OPEN natively. Scoped NO-GO: the listed weaker conditions cannot exclude the explicit left-blind model.

**Control / implementation.** `six-sector-anomaly-polynomial` accepts arbitrary six linear forms (1..8 variables) and returns the actual coefficient table. T715's native grid comparison was replaced by exact sparse polynomial expansion. Its documented 6Y row, formerly the mixed-convention `(1,-3,-4,2,0,6)`, is corrected to `(1,-3,4,-2,0,-6)`. Independent SymPy expansion and explicit countermodel checks.

**Paths/layers/dependencies.** P1 gauge/anomaly/Majorana; no independent foundation-to-module transfer. Dependencies: sector/chirality assumptions and neutral condition. Open: native selection of a one-dimensional Majorana space, H5 charge lattice, non-left-blind selection without inserting it.

## T722 — Continuous global kernel and every sector-removal case

**Question.** Is the sixth-root census the actual group kernel?

**Setup.** Fix the compact group `G=SU3×SU2×U1` and the **fixed** integral lattice `y=6Y=(1,-3,4,-2,0,-6)`. Do not renormalize U1 separately after deleting sectors. For a retained subset S, use the actual tensor representations of that subset. Let `c=(1,0,1,1,0,0)` and `w=(1,1,0,0,0,0)` be centre characters.

**Derivation.** The central kernel is the annihilator in `Z3×Z2×U1` of the retained characters. Its character-group presentation is

`Z³ / <(3,0,0),(0,2,0),(c_s,w_s,y_s), s∈S>`.

Smith normal form gives `U1^(3-r)` times the dual finite torsion group, where r is the relation rank. Here the first two rows guarantee r≥2. If some charge is nonzero, r=3 and the finite central-kernel order is the gcd of all 3×3 minors. If all retained charges are zero, r=2 and the component count is the gcd of all 2×2 minors; there is a continuous U1 factor. This follows from the Smith determinantal-divisor theorem, not root-of-unity sampling.

If some coloured sector is retained, any element of the SU3 factor in the full kernel must be central: its action on that fundamental factor must be scalar. The same holds for SU2 when a doublet is retained. If no coloured/doublet sector is retained, the respective **whole** SU3/SU2 lies in the kernel; central-component counts must not be misread as full-kernel component counts in those cases. The full kernel's Lie dimension is `8*(no colour)+3*(no weak)+(all y=0)`.

For all six sectors the kernel is cyclic order 6. Writing a central element as `(omega^k,(-1)^l,exp(2pi i theta))`, the Q equation gives `theta=-k/3-l/2 mod 1`; u,L,e then impose no additional condition, and the resulting six elements are generated by `(k,l,theta)=(1,1,1/6)`. This proves the actual full kernel is Z6 and the represented group is `G/Z6`. Each single deletion still has both nonabelian factors active and gcd minors 6 (all six cases exactly checked).

For **only nu**, every group element acts trivially: kernel **G**, not Z36. The intersection with the centre is `Z3×Z2×U1`, one-dimensional, six components. For **only e**, kernel is `SU3×SU2×mu6`; the central intersection has 36 elements, but the full kernel is continuous of dimension 11. Rescaling all charges by 2 changes the fixed-lattice full-module kernel order to 12, illustrating why normalization cannot be silently changed.

**Status.** PROVED UNDER ASSUMPTIONS (specified compact group/lattice/representations), all 64 subsets EXACT FINITE / INDEPENDENTLY VERIFIED. This does not select the input lattice or hypercharge.

**Control / implementation.** `six-sector-continuous-kernel` computes all 64 subsets by determinant gcds, outputs centre dimension/components and full Lie-kernel dimension. Independent SymPy Smith form checks all subsets. Native tests cover every single deletion, neutral-only, electron-only and doubled normalization. The old helper remains for backward-compatible finite censuses only; its output 36 is explicitly not called a group kernel on a neutral-only module.

**Paths/layers/dependencies.** P1 global form/H5, conditional on T721's selected charges and supplied compact factors. No transfer to Two-Tier modules. Open: deriving those factors/lattice natively.

## T723 — Faithful triality does not select generation divisibility

**Question.** Did T717 prove `3 | N_g` under faithfulness?

**Counterexample / proof.** On four labels the permutation `(123)(4)` has exact order 3 and gives a faithful C3 action, but 3 does not divide 4. More generally `(123)` with any number of fixed labels is faithful for every N≥3. A C3 action has `N=f+3k`; faithfulness requires k≥1, not f=0. Only a **free** C3 action forces f=0 and divisibility. Even freeness selects any positive multiple of 3; the minimum requires a separate minimality condition. Identifying generations with a stipulated three-slot set already inserts the cardinality.

The simultaneous index permutation of `J3(O)` is still an automorphism: reindexing the single summation in each matrix product proves `sigma(A∘B)=sigma(A)∘sigma(B)` without associativity. Its cube is identity. A fixed matrix has one real diagonal coefficient and one arbitrary octonion off-diagonal coefficient, hence dimension 9. The 27-basis exact checks and signed orbits remain valid. The inverse cyclic permutation would ALSO be an order-three automorphism with the same fixed dimension; describing that inverse as a mathematical defect in the old source audit was misleading.

**Status.** PROVED counterexample; the former faithful-action divisibility claim is REFUTED. The corrected free-action/minimality conclusion is PROVED UNDER ASSUMPTIONS, not a generation derivation.

**Control / implementation.** T717's implementation in fact checked `noFixed`, not faithfulness. Its Javadoc/row meaning is corrected without changing that tested free-action flag. Independent exact permutations for N=3..19 include N=4,5; the existing independent full Albert basis test is rerun in full discovery.

**Paths/layers/dependencies.** P1 generations; an abstract group-action correction valid wherever its assumptions are used, not a transfer of generation structure to P2–P6. Open: native slot action, freeness and minimality.

## T724 — Opposite octonion actions and the correct Clifford quotient

**Question.** Do combined regular left/right actions canonically distinguish chiral species?

**Derivation.** Octonion conjugation C obeys `C(ab)=C(b)C(a)` and `C²=1`. Hence `C L_a C=R_(bar a)`. For imaginary units, `C L_i C=-R_i`. Alternativity gives `L_i L_j+L_j L_i=-2delta_ij`; conjugation gives the same relation for R_i. In the declared orientation `omega_L=-I`, `omega_R=+I`, while `omega_(-R)=-I`.

The **abstract** real algebra `Cl(0,7)=M8(R)⊕M8(R)` and the complex algebra `Cl7(C)=M8(C)⊕M8(C)` are not M8. The left module is irreducible but **nonfaithful**: its image is one M8 summand, selected by volume sign. The exact span of its 128 ordered subset products has rank 64. The left and unmodified right modules are inequivalent with the Clifford generator labels held fixed (opposite volume sign); they become equivalent after the generator sign automorphism. This is a genuine larger comparison than the scalar-commutant observation, but is not a selection of physical V_L/V_R.

Adding right multiplication to the already full M8 operator image cannot create a larger associative algebra on O or a nonscalar commutant; it remains M8. Thus this particular enlargement cannot supply an internal weak factor commuting with the full left Clifford image. Conversely replacing left by conjugated right is an explicit opposite identification, not an inequivalent native species. For H2, G2 is transitive on the imaginary unit sphere and sends u to -u; no G2-invariant scalar function of a single unit u alone can select a point or orientation. Additional CDT coupling data would be needed and have not been derived here.

For T718 branching, a dimension flag is not a standalone branching proof: it must be combined with absence of complement singlets and the dimensions of compact SU3 irreducibles (the only nontrivial possibilities below dimension 8 are 3, bar3, 6, bar6). Dimension six with commutant C² then gives `3+bar3`; two identical triplets would instead have M2 commutant of dimension four. Alternatively the **real origin** forces conjugate multiplicities. The branching conclusion is valid with these standard representation-theoretic dependencies made explicit.

**Status.** PROVED identities and scoped NO-GO for enlarging the operator image this way; EXACT FINITE Clifford image/volume controls; H1/H2 still OPEN natively.

**Control / implementation.** `octonion-opposite-clifford-certificate`, DA/O-only. Native and independent Cayley-Dickson constructions compute both volumes and conjugation. T718 Javadoc now distinguishes abstract algebra from represented image.

**Paths/layers/dependencies.** P1 Clifford/H1/H2; octonion identity alone may be used algebraically elsewhere only with the same octonion object, not as a foundation map or Dixon equivalence. Open: derived module enlargement, grading, selected complex structure.

## T725 — The native Two-Tier derivation computation is complete on its finite boundary

**Question.** Is the 26-dimensional result restricted to a C/H-trivial block ansatz?

**Setup.** Use exactly `RationalDixonZ2`: 128 rational coordinates for `(C⊗H⊗O)⋊Z2`, with the actual nonassociative crossed product and grading twist. No boundary fold is treated as multiplicative, and no statement here identifies this finite boundary with the full twisted Hahn completion.

**Completeness proof.** The native basis has signed XOR multiplication `e_i e_j = s(i,j)e_(i xor j)`, with grading group `(Z2)^7`. Every linear endomorphism decomposes uniquely into all 128 homogeneous shifts `D_w(e_i)=v_i e_(i xor w)` (each has 128 unknown coefficients). Projecting the derivation identity onto homogeneous degrees proves each D_w is a derivation iff

`s(i,j)v_(i xor j) - s(i xor w,j)v_i - s(i,j xor w)v_j = 0`

for every ordered basis pair i,j. Thus the 128 weight systems exhaust **all** linear derivations, including C/H-mixing and crossed-block shifts. This argument uses the grading and bilinearity, not associativity.

The current Java source actually loops over **every w=0..127** and every pair i,j, computes a modular rank upper bound on characteristic-zero nullity, reconstructs rational candidate basis vectors, and checks every original rational equation. Equality of the 26 lifted independent solutions with the 26-dimensional modular upper bound proves completeness for the finite rational algebra. The independent control reconstructs C/H/O products recursively and solves every weight system by sparse **Fraction Gaussian elimination**, without modular arithmetic or floating SVD. It independently obtains dimension 26 in 20 nonzero weights.

The exact bracket computation splits it into two commuting 12-dimensional ideals A,B and a 2-dimensional centre. Each 12-dimensional ideal has nondegenerate Killing form of inertia (6 positive,6 negative). A compact su3 cannot embed into either: the ambient adjoint representation restricted to a nonzero compact simple subalgebra has negative-definite Killing trace form, requiring negative index at least 8. Projection of a simple su3 to each direct-sum ideal is zero or injective; both projections must be zero, and its projection to the abelian centre is zero. Therefore there is no su3 subalgebra of this derivation algebra.

A differentiable faithful SU3 action **by algebra automorphisms** would differentiate to such a Lie injection; product-preserving connected SU3, including any well-defined inner-automorphism construction, is ruled out on this finite algebra. An action on a vector-space module that is **not product preserving** is not ruled out. The existing multiplication-envelope/supplied-su3 operations are precisely such larger-operator mechanisms, with no canonical gauge selection. Product+involution-preserving symmetries form a subgroup of product automorphisms, so cannot evade the Lie obstruction. This does not classify all discrete automorphisms or all representations of the 26-dimensional algebra, and does not rule out a module gauge action.

**Status.** Completeness reduction PROVED. Dimension and bracket/Killing classification EXACT FINITE / INDEPENDENTLY VERIFIED. Compact-su3 NO-GO under that exact finite classification. The stale block-diagonal caveat in S21/S22 is withdrawn **for the actual finite-boundary source**, not by silently extending an ansatz. No full Hahn-completion derivation theorem is claimed.

**Control / implementation.** Reuses, rather than duplicates, `two-tier-full-derivation-certificate` via `TwoTierFlow`. New JUnit asserts nullity/lift equality, weight coverage and ideal data. New independent exact Fraction test controls all weights, bracket closure, ideals, centrality and Killing signs. Previous independent S21 full-weight control used floating eigenspectra; it is not labelled exact.

**Paths/layers/dependencies.** P4/P5/P6 on their identical **specified finite internal Dixon boundary**, not transferred foundation spinors. This supplies substantive algebraic information on all three Two-Tier paths. Gate N4 as a whole remains OPEN/PARTIAL: only a derivation/automorphism route is NO-GO. Open: canonical non-derivation module representation, full completion, full automorphism group.

## T726 — Restricted SJ reconstruction, and why time reversal does not repair C5

**Question.** Which labelled causal data survive the SJ construction?

**Derivation.** Let Delta be a finite real skew matrix, H=iDelta Hermitian, and `W=H_+=(|H|+H)/2`. Since `H²=-Delta²` is real symmetric PSD, its unique PSD square root |H| is real. Therefore `Im W = Delta/2` entrywise. This is an identity for **labelled matrices with specified conjugation**. If Delta's positive support is exactly a transitive strict order (for example Delta=C-C^T for its indicator C), it recovers that order. If an arbitrary retarded propagator has cancellations/zero support on related pairs, recovering Delta is not by itself recovering the order. The implementation explicitly validates skewness and transitivity, rather than asserting an arbitrary CFS operator determines an order.

For the two-point chain, `W=(I+iDelta)/2`. Swapping its two labels maps W to its complex conjugate, preserving its abstract spectrum and forgetting the labelled time direction. Unitary equivalence alone cannot define the original entrywise imaginary part without a labelled real structure. This does not prove every inequivalent poset is lost, or establish a general SJ-to-local-correlation CFS functor; a positive matrix by itself is not the whole CFS measure.

The existing native CFS timelike graph can be C5. Any transitive orientation of a chordless cycle of length ≥4 must avoid directed paths of length two, because their endpoints are nonadjacent. Thus its vertices must alternate source/sink. An odd cycle cannot do this. Reversing all arrows does not change the obstruction. Consequently **exact relation-preserving** CFS→CST reconstruction remains impossible even if the answer is allowed only up to global time reversal. Weaker maps that delete edges or add comparabilities are not covered and remain OPEN.

**Additional foundation-domain correction.** Transitive closure of future CDT edges is a causal set only when that directed graph is acyclic. A periodic future-directed ring has a closed future path; its closure contains diagonal pairs and cannot be a strict order. Thus CDT→CST must exclude such periodic causal loops or supply a lift/cut/unwrapping; a periodic layer label alone is not an order. Conversely height slicing of a poset is canonical under isomorphisms, so nonuniqueness of slicing choices alone is not a proof that no isomorphism-natural slicing exists. What the known forgetful noninjectivity proves is that no inverse recovers *all* original incidence/spin data.

**Status.** PROVED UNDER ASSUMPTIONS (labelled Delta and support); scoped NO-GO strengthened for C5/time reversal and periodic-loop transitive closure. No equivalence of foundations is claimed.

**Control / implementation.** `labelled-skew-order`, shared as algebra-independent matrix validation, accepts nonuniform positive edge weights and rejects a directed triangle and nontransitive path support. Independent exact 2-chain SJ check. Full CFS C5 operation remains the earlier native one; no duplicate engine.

**Paths/layers/dependencies.** P2/P5 labelled causal-order input, P3/P6 restricted reconstruction interface; no transfer of internal DA/O or Two-Tier modules. All six foundation directions are separately accounted in the substitution graph. Open: native propagator hypotheses, local correlation construction, weaker relation-changing maps.

## T727 — CST grading is a holonomy problem; doubling cannot create index

**Question.** Can fibre structure remove the CST grading obstruction without inserting chirality?

**Setup.** On a connected undirected support graph, use unitary links `U_xy` with reverse adjoints and site-local Hermitian involutions Gamma_x. The anticommutation condition for H has edge form `Gamma_x U_xy = -U_xy Gamma_y`.

**Derivation.** Along a path p of length l, transporting the equation gives `Gamma_x U_p=(-1)^l U_p Gamma_y`. Choose a rooted spanning tree. Gamma at every vertex is uniquely determined by a root Hermitian involution and its tree path. The remaining edge equations hold iff each fundamental-cycle holonomy W satisfies `Gamma_root W=(-1)^(cycle length) W Gamma_root`. These equations are necessary and sufficient; unitarity preserves Hermiticity and squaring to one. Thus even holonomies must commute and odd holonomies must anticommute with the root grading. Flat fibres allow a nonzero involution exactly on bipartite support. For a full causal comparability graph, a chain of length three is a triangle, and height≤2 is bipartite, recovering T551's precise full-support scope.

A nonflat two-dimensional fibre with each triangle link sigma1 has odd holonomy sigma1, anticommuting with sigma3, so it admits a local block grading. But adjoining an arbitrary doubling `H'=sigma1⊗H`, `Gamma=sigma3⊗I` works for **any** H and has equal ± dimensions, hence finite odd index zero. It manufactures a grading, not a chiral generation count or an overlap topological index. On any finite odd operator the Fredholm index of the off-diagonal block is `dim V+ - dim V-`, by rank-nullity, irrespective of its link coefficients.

**Status.** PROVED UNDER ASSUMPTIONS (unitary linked graph and specified site-local grading); scoped NO-GO for obtaining a nonzero finite index merely by equal doubling. A CST overlap index remains OPEN.

**Control / implementation.** Existing shared `cst-chirality-grading-certificate` already implements the triangle/flat distinction; no competing operation is added. New independent exact matrix controls check the lift and the doubled anticommutation/zero trace. Full earlier native suites are rerun.

**Paths/layers/dependencies.** P2 and P5, with their **own supplied links**; identical graph linear algebra is not identification of their internal algebras. Does not transfer CDT incidence/spin data or select Weyl matter. Open: native nonflat fibre, grading choice, overlap/index construction.

## T728 — Sharp overlap bound remains a research obligation

**Question.** Can `P >= -eps_p` be established or falsified beyond S22 samples?

**Work.** A reproducible numerical script constructs row-oriented unitary link shifts (matching the Java Wilson kernel), the actual Wilson X and `lambda_min(X†X)`, and the actual maximum plaquette spectral norm. It searches U1 and stereographic SU2 fields at L=2,3,4, five scales and seed 719, then applies differential evolution to L=2 in both groups. The full configuration, seed, optimization counts and best ratio are retained in `verification/overlap-search.json`. These are floating-point spectra/optimization, not exact certificates. The S22 native exact inertia samples and identity are reproduced by Maven.

**Status.** NUMERICAL search; universal inequality CONJECTURE unless a separately certified counterexample is reported in the verification record. No proof is obtained here, no simplicial/refinement extension is established, and no bound from finite samples closes N1. The known proved constant-5 bound remains the safe universal input. The identity `H²=I+ΣP` relies on the hypercubic directional shifts, Clifford anticommutation, unitarity and r=m=1; arbitrary simplicial incidence is not silently substituted.

**Paths/layers/dependencies.** P1/P4 shared overlap operator only. No internal-algebra or foundation equivalence. Open: universal sharp inequality, counterexample certification if needed, native simplicial directional replacement and uniform refinement.

## T729 — The commuting split alone is not a real spectral triple

**Question.** Can the two displayed commuting actions be exchanged by a same-algebra real structure J on the 16-dimensional particle space?

**Derivation.** The complex associative envelopes have dimensions 6 (`M2⊕C⊕C`) and 10 (`C⊕M3`). Conjugation by an antiunitary preserves real and complex linear image dimensions and algebra isomorphism type (with appropriate conjugation/opposite). Therefore no antiunitary J can conjugate the first image into **exactly** the second as a same-algebra opposite image. Merely proving that these two different algebras commute has not supplied the Connes relation `pi^o(a)=J pi(a*) J^-1` for one pi(A).

There is a conditional minimal completion. Take `A_total=A_left⊕B_right`, five labelled simple factors with dimensions `(2,1,1,1,3)`. The particle bimodule has one copy for each of the six off-diagonal pairs `i∈{0,1,2}, j∈{3,4}`. A real structure exchanging left and right supports forces the multiplicity matrix to be symmetric: if H_ij is present, so is its conjugate transpose H_ji with the same multiplicity. No transposed support occurs in the original rectangular block. Consequently preserving the full original bimodule requires at least another 16 dimensions. Adding exactly its conjugate transpose gives dimension **32**, and swap-conjugation realizes J; either sign of J² can be chosen using a signed swap on this doubled support. Compatible grading signs must still be specified and checked. This does not select a KO-dimension or prove full spectral-triple axioms, orientability, Poincare duality, a Higgs action, or SM uniqueness.

**Status.** NO-GO on the uncompleted 16-dimensional specified images; PROVED UNDER ASSUMPTIONS for the minimal 32-dimensional real completion with fixed labelled A_total and retained particle submodule.

**Control / implementation.** No duplicate certificate wrapper is added. The new JUnit calls the **existing registered** `semisimple-graded-first-order-certificate` through `DAOModuleFlow` on all actual bimodule coordinates: it checks dimension 16, grading dimensions 8/8, full complex odd first-order space dimension 16 (8 complex coefficients plus the independent reverse block before self-adjointness), and opposite-J closure false; after conjugate-transpose completion it checks dimension 32, grading dimensions 16/16 and opposite-J closure true. Independent exact 5×5 multiplicity matrices verify asymmetry and weighted dimensions. No J is described as natively selected.

**Paths/layers/dependencies.** P1 H8/real/KO/first-order prerequisites. Open: deriving the enlarged algebra and completion from CCDR and fixing KO signs; no transfer to Two-Tier by dimensional analogy.

## T730 — Restricted-sector reconstruction criteria, not invented construction swaps

**Question.** What can the currently partial layer maps legitimately reconstruct?

**Theorem and proof.** Let E be an ambient vector space of operator/coupling data, F a retained sector and `p:E→F` a linear projection with nonzero kernel. Every nonempty fibre is `x+ker p`; there is no inverse recovering the original E-data from p(x). A chosen section is not an inverse on E. For a bilinear composition B, the retained sector is closed exactly when `(I-p)B(f,g)=0` for all f,g∈F; testing this on a basis suffices in a finite-dimensional model. For full RG vector fields closure instead requires `(I-p)beta(f)=0` identically on F, including all generated operators, and an intertwining map of full scale evolutions. Equality of one restricted melonic rule is insufficient.

For tensor-network boundary contraction, an internal invertible G inserted on one edge and G^-1 on its neighbour leaves the contraction unchanged. Thus reconstruction of raw internal tensors is nonunique even before omitted interactions or scale data are considered. Quotienting these gauge transformations does not provide an RG semigroup, a regulator, perfect-tensor conditions, or recovery maps. Entropies are also invariant under local boundary unitaries; a construction depending only on entropy data cannot reconstruct all boundary tensors. For product states, all bipartite entropies vanish on arbitrary underlying network/CDT graphs, so entropy-only geometry is noninjective unless extra graph restrictions/data are imposed. No Ryu–Takayanagi identity is assumed.

**Status.** PROVED elementary conditional reconstruction/closure criteria. Actual GFT↔EPRL, full TGFT↔AS/TN, EG↔CDT+TN, Geometry↔Compactification, and Endpoint↔Geometry maps remain OPEN. The theorem identifies what would need checking; it is not substituted for the missing native maps. HaPPY→TN remains forgetful; bounded-slice TN→HaPPY is not repaired by this observation. SSM→overlap remains partial; reverse reconstruction still lacks A,H,J. A c*r^-k term is not derived.

**Control / implementation.** Independent exact finite projection, tensor-edge gauge and product-state countermodels are included; these are proof-level obstructions, not a new project-specific map registry. Every one of the 16 construction directions has a separate graph entry and explicit unresolved dependencies. The excluded oscillating-crystallisation swap is not used.

**Paths/layers/dependencies.** Conditional interface statements applicable only once a specified sector map is supplied on a path; no claimed native six-path layer equivalence. Open: actual CCDR data and full closure in each direction.

## T731 — A natural nonhomogeneous invariant exists, but it does not select three

**Question.** Is all generation-dependent invariant-form data homogeneous in N?

**Derivation.** If the one-generation module has a unique invariant symmetric neutral pairing b, on `V⊗C^N` its invariant bilinear forms are `b⊗M_N(C)`, dimension N². Restricting the physically relevant symmetry type gives symmetric dimension **N(N+1)/2** and alternating dimension **N(N-1)/2**, by counting diagonal and off-diagonal entries of a matrix equal/opposite to its transpose. These are natural nonhomogeneous polynomials in N. Thus the blanket statement that all relevant invariant-form dimensions are homogeneous is too broad once the Majorana symmetry type is retained.

A nonsingular complex symmetric form exists for **every** N≥1 (identity); a nonsingular alternating form exists iff N is even (odd skew determinant is zero and standard 2×2 blocks give the converse). Neither condition singles out N=3. Requiring the symmetric form space itself to be one-dimensional would instead select N=1. On the fixed SM content the Witten doublet count is `4N`, always even; local anomaly cancellation amplifies linearly. Those checks do not distinguish N=3. This is a no-go only for these named existence/parity/vanishing conditions, not for every possible CCDR functional. An actual nonhomogeneous minimisation principle or index/multiplicity theorem remains to be found.

**Status.** PROVED dimension/existence theorem under the specified one-generation pairing input; scoped generation-selection NO-GO. The S22 N² count is retained for **all** bilinear forms but not falsely assigned to symmetric Majorana coefficients.

**Control / implementation.** Independent exact nullspace ranks for transpose-symmetry equations for N=1..8, not merely numerical evaluation of the dimension formula. No new wrapper operation is necessary for this proof-level restriction of an existing invariant-form space.

**Paths/layers/dependencies.** P1 Majorana/generations, conditional on the one-generation module; no new foundation transfer. Open: a native N-selecting invariant, physical generation interpretation, nonzero Majorana coefficient.

## T732 — Central gauge lift selects the anomaly plane and removes independent H7 conditionally

**Question.** Is the left-blind countermodel in T721 a gauge generator of the completed split bimodule, or only a commuting endomorphism?

**Setup.** Retain T719–720's natural rectangular bimodule and T729's same-algebra real completion. Use the **canonical unitary bimodule lift**: on a particle rectangle H_ij the lifted central phase is `exp(i(x_i-z_j))`. This follows from `pi(u) J pi(u) J^-1` with the conjugate-transpose real completion, not from arbitrarily assigning six unrelated charges. Selecting that bimodule and identifying gauge symmetry with this lift remain conditional inputs.

**Derivation.** In sector order `(Q,L,u,d,nu,e)` the centre-character incidence map is

```
Q  = x0-z_colour       L  = x0-z_lepton
u  = x1-z_colour      d  = x2-z_colour
nu = x1-z_lepton      e  = x2-z_lepton.
```

Equivalently the six rows of the exact incidence matrix are `(1,0,0,0,-1)`, `(1,0,0,-1,0)`, `(0,1,0,0,-1)`, `(0,0,1,0,-1)`, `(0,1,0,-1,0)`, `(0,0,1,-1,0)` on `(x0,x1,x2,z_lepton,z_colour)`. Its rank is four and its kernel is the common scalar phase. Thus the effective abelian lift space has dimension four, not the full six-dimensional diagonal commutant. The compact gauge image before anomaly constraints has dimension `3+8+4=15` for this complex algebra; its nonabelian factors and complex (rather than quaternionic) algebra are still input choices.

Mixed SU3²-U1 and SU2²-U1 anomalies give `2Q-u-d=0` and `3Q+L=0`; gravitational anomaly is dependent on the first equation in this lifted space. Their vertex-potential rank is two. Write `a=x1-x0`, so `x2=x0-a`, and let Q=x0-z_colour. Then `z_lepton=x0+3Q`, giving

`(Q,L,u,d,nu,e)=(Q,-3Q,Q+a,Q-a,-3Q+a,-3Q-a)`.

In T715 variables this is **b=-a**, so the canonical lifted gauge space lies on the anomaly-free SM plane automatically; all coefficients of the cubic, including mixed cubic terms between its two generators, vanish identically. No finite-box inference is used. The other two-plane parameters of a general commuting diagonal action are not all genuine lifted gauge directions.

The neutral condition `nu=0` now forces `a=3Q`. Its effective charge image is one-dimensional, generated by `(1,-3,4,-2,0,-6)`. If Q=0 then a=0 and **every** charge vanishes: this is the trivial gauge generator, not a nonzero left-blind U1. Hence **H7 is redundant given the specified split bimodule, its canonical central gauge lift, the mixed anomaly constraints, a neutral nu, and a nonzero effective U1**. This is stronger than adding a non-left-blind axiom, and does not require the full symmetric-pairing uniqueness assumption proposed in T721.

The earlier explicit countermodel `(0,0,1,-1,0,0)` has augmented incidence rank five and is not in this lift space. It commutes with the chosen nonabelian action and satisfies anomalies, but does **not** arise from the completed bimodule's centre-character gauge lift. This resolves, rather than hides, the apparent conflict with T721. Neutrality and the choice of real bimodule/gauge interpretation are not derived from bare CCDR.

**Rank-one Majorana corollary (one generation).** One can avoid naming the neutral right singlet in advance if instead one assumes existence of a **rank-one symmetric invariant bilinear form**. On the lifted two-plane, the only potentially symmetric gauge-singlet blocks are the two right singlets: their matrix entries obey `2(a-3Q)B_nunu=0`, `(-6Q)B_nue=0`, `2(-a-3Q)B_ee=0`. Colour triplet pairs have no singlet, and the weak-doublet invariant is alternating, not symmetric for one copy. For a nonzero abelian generator this leaves three possible symmetric-pairing rays: a=3Q (rank-one nu pairing), a=-3Q (rank-one e pairing), and Q=0 (the off-diagonal opposite-charge pairing). On the latter nonzero ray every nonzero symmetric form has matrix `[[0,b],[b,0]]` and rank two, not one. Consequently a rank-one symmetric invariant channel selects the SM-like ray up to exchanging the two right branches `(u,nu)` and `(d,e)`, without adding H7 or predeclaring which singlet is neutral. Existence of that rank-one channel is STILL an additional H6-type condition, not a native CCDR theorem; a symmetric rank-two charged-pair Dirac channel must not be called the same condition. Independent exact symbolic coefficient/rank controls are retained separately from the full test suite.

**Status.** PROVED UNDER ASSUMPTIONS. H7 is removed as an **independent** obligation in this conditional chain; the native derivation of the antecedents remains OPEN. H1–H8 are not all solved and no SM gate passes.

**Control / implementation.** No new engine or certificate wrapper is added. New JUnit invokes existing registered `semisimple-chiral-anomaly-coefficients`, `semisimple-restricted-anomaly-coefficients`, and `semisimple-bimodule-gauge-certificate` through `DAOModuleFlow` on the actual sixteen supplied bimodule coordinates. It derives the linear constraint matrix from native anomaly coefficients, computes its neutral nullspace, verifies all nonzero charge images have nonzero Q and the normalized six charges, and checks the entire two-generator cubic coefficient table vanishes. Independent exact SymPy incidence/nullspace/polynomial calculations use a different construction. This result was found after initial full verification began; that intermediate run was deliberately interrupted, recorded as such, and the final full suite restarted with this test included.

**Paths/layers/dependencies.** P1 H5/H7/H8, real structure and gauge/matter synthesis. Dependencies T719–721,T729, canonical unitary lift, mixed anomalies and neutral-singlet input. Not transferred to P2–P6 without deriving their own bimodule and gauge-lift map. Open: native selection of these algebras and the rank/nondegeneracy criterion; forcing a neutral Majorana sector rather than postulating it.

## Synthesis and obligations after this session

- **H1:** Opposite actions are explicitly related; fixed-generator Clifford volumes differ but no physical chiral-module selection follows. Combined right multiplication does not enlarge M8. OPEN.
- **H2:** G2-invariant single-unit data cannot select a point/orientation; least-breaking functional still input. OPEN.
- **H3:** First-order/Yukawa classification conditional on the chosen grading/modules; mirrors not excluded natively. OPEN.
- **H4:** Witten count on the supplied content is even for all N. Same-algebra J and KO signs are not supplied by a commuting pair. OPEN natively.
- **H5:** Symbolic anomaly ideal and fixed-lattice kernel now explicit; charge lattice and compact factors not selected. OPEN natively.
- **H6:** Unique symmetric neutral channel conditional on selected content, but zero coefficient remains allowed; enlargement changes pairing dimensions. OPEN as forcing a channel.
- **H7:** T732 removes H7 as an independent assumption **within the specified real split-bimodule central-gauge-lift chain**: mixed anomalies plus neutral nu leave only the SM-like nonzero ray, and the left-blind countermodel is not a lifted generator. Native selection of that chain and neutrality remain OPEN.
- **H8:** Seven classes for the specified A,B; unique under added invertible odd first-order assumption; original 16-space is not already a same-algebra real triple. Conditional progress, not eliminated.

P1 receives the dominant mathematical work (T719–724,729,731–732; shared overlap also P1/P4). P2/P5 receive the holonomy criterion and restricted labelled-order interface; P3/P6 receive the precise labelled/conjugation distinction and C5 no-go even up to time reversal. P4/P5/P6 receive the complete finite Dixon derivation audit with a separate exact rational computation. These shared theorems concern identical specified input objects; no foundation, fibre, module category or physical SM proof is transferred without a map. Effort shares were not instrumented and are not invented as measured percentages.

`nu=0.00508±0.0012` remains fixed. CFS is not CFT. Optional RVM/AQN/PQ-QCD/DCN/Dark-Cone interfaces are not expanded without a concrete derived algebraic dependency. All remaining full SM and continuum gates remain unsatisfied.
