# CONNECTION-055: admissible finite connections, not a selected physical module

## Status and scope

**PROVED** below: an actual scalar-base first-order connection exists for each of the six finite inputs, outside the site-mixing internal-derivation obstruction. Its exact gauge covariance, product-compatibility criterion and kernel characterization are elementary. This is a finite kinematic construction, **not** a physical Standard Model derivation, continuum Dirac operator, spinor identification or variational selection of gauge links. Its new free data are stated rather than hidden. Native implementation and tests are recorded in the active checkpoint.

## Definitions and source/target

Let the route's actual finite kernel be K in M_N(Q), its algebra A be O(Q) or the actual 128-dimensional RationalDixonZ2, and d=dim_Q A. Put B=Q^N with pointwise associative product, E=B tensor_Q A as a **B-module**, and directed support R={(r,s):r!=s,K_rs!=0}. This use of E does not assert an associative representation of the nonassociative algebra A. Coordinates on E are Mat_(N,d)(Q).

Let Omega^1_R(B)=Q^R, with (b omega c)_rs=b_r omega_rs c_s and (db)_rs=K_rs(b_s-b_r). This is a genuine associative B-bimodule and d:B->Omega^1_R(B) satisfies the Leibniz rule. Nonzero edge weights are invertible over Q and merely rescale the edge basis. For storage the implementation uses N^2 rows, with diagonal/absent-edge rows identically zero; these zero rows are not extra differential degrees of freedom. No higher differential or d^2=0 is claimed by the first-order implementation.

For each edge choose U_rs in GL_Q(A), mapping target-fibre coordinates to source-fibre coordinates. Define

    (nabla_U psi)_rs = K_rs (U_rs psi_s - psi_r).

Source is E; target is E tensor_B Omega^1_R(B), with the edge right B-action at s. Scalar multiplication is central and rational. The right connection equation is

    nabla_U(psi b)_rs = (nabla_U psi)_rs b_s + psi_r (db)_rs.

**Proof.** Expand both sides as K_rs(U_rs psi_s b_s-psi_r b_r). No product of three fibre elements and no associative fibre hypothesis is used. Subtracting the U=I connection gives K_rs(U_rs-I)psi_s, a right B-linear map. Conversely, every difference of two right B-connections has this form with arbitrary endomorphisms U_rs-I, though invertibility of U is an additional transport hypothesis. Thus this is a genuine base connection, not a renamed ordinary derivation E->E. Its different codomain is essential.

The canonical kinematic choice U=I is available after the explicit trivialization of E. It is not invariant under changing that trivialization without transforming the links. The graph itself is selected only **relative to the supplied finite K**; no claim of unique physical K follows.

## Gauge covariance and compatibility

For any supplied G_r in GL_d(Q), let psi'_r=G_r psi_r and U'_rs=G_r U_rs G_s^-1. Then

    nabla_(U') psi' |_rs = G_r (nabla_U psi)_rs.

**Proof.** Substitute and cancel G_s^-1 G_s. This is covariance under changes of fibre frame. It is not a proof that GL_d is a physical gauge group.

If every G_r preserves a declared positive rational Gram form H_r and each U is H-isometric, compatibility is preserved under isometric frame changes. With the implementation's explicitly chosen coordinate form I, the quadratic edge norm sum_rs ||nabla_U psi_rs||^2 is invariant under orthogonal G_r. It is not invariant under arbitrary GL frame changes unless the fibre metric is transformed too. Positivity here is Euclidean finite-coordinate positivity, not a Lorentzian kinetic-action theorem.

For the **native nonassociative binary product**, write x=psi, y=chi. The exact shifted product identity is

    nabla_U(xy)_rs
      = (nabla_U x)_rs (U_rs y_s) + x_r (nabla_U y)_rs

if and only if U_rs(ab)=(U_rs a)(U_rs b) for all a,b in A on every active edge. Necessity follows by setting x_r=y_r=0 and x_s=a,y_s=b; sufficiency follows by expanding the two binary products and cancellation, retaining their original parentheses. Because U is invertible and A is unital, multiplicativity implies U(1)=1: its image acts as an identity on all of A. The executable compatibility check independently verifies the unit and every pair of basis elements, then uses bilinearity. General GL links usually fail it; even U=2I fails the unit condition. Thus connection existence does **not** evade product compatibility by terminology.

For multiplicative U, applying U twice to the two parenthesized products gives U([a,b,c])=[Ua,Ub,Uc]. Automorphism links therefore preserve the associator. The converse from associator preservation to binary multiplicativity is false; the existing Two-Tier radical projector illustrates the strict distinction. Algebra automorphisms are a possible admissibility class, not a physically selected class. Restricting infinitesimal product-compatible links back to ordinary derivations does not overcome the existing Two-Tier ordinary-Der-only colour obstruction. More general matter representations require a separately derived compatibility principle.

A supplied fibre grading, complex structure J, or real structure is parallel iff the links intertwine it (for a constant structure, [U_rs,J]=0). No J or physical chiral grading is generated by the connection formula. Scalar I links commute with every supplied such structure, demonstrating compatibility but also underselection. The coordinate rank is 8 real/rational for DA/O and 128 for Two-Tier, not an inferred Weyl multiplicity.

## Kernel, image, invariant subspaces, quotients

The kernel is exactly the space of parallel sections satisfying U_rs psi_s=psi_r on each edge. The image is the column space of this explicitly stated linear system. For flat I links the kernel consists of componentwise constant A-values on weak connected components, hence dimension c*d (isolated sites included). If N=1 or R is empty then nabla=0, kernel=E and image=0. For an individual directed cycle the transport product must fix the section value. Arbitrary directed graphs require all edge equations, not just one chosen cycle. The native method returns the full rational connection matrix, so exact nullspace/image routines remain the existing RationalMatrix operations.

For a triangle with all required directed edges, U_rs U_st-U_rt is a two-path curvature comparison (not a continuum curvature 2-form). Under a frame change it transforms as G_r (...) G_t^-1. It vanishes for pure-gauge links. A general graph need not contain triangles; absence of triangles is not a flatness theorem. No public API silently reports zero for an absent requested triangle.

If each link preserves a supplied subspace W, then W-valued sections and edge fields are invariant under the connection. For general source/target quotient maps F0 and F1, descent is possible precisely when F1 nabla ker(F0)=0; the existing rational operator descent/intertwiner primitives apply to its actual linear matrix. An averaging map does not automatically preserve B's product or edge endpoints; linear quotient descent is not differential-algebra descent.

## Relabelling and refinement

For a permutation p, set K'_(p(r),p(s))=K_rs, U'_(p(r),p(s))=U_rs and psi'_(p(r))=psi_r. Direct substitution proves edge permutation intertwining. This covers arbitrary relabellings that also transport all input data. For non-bijective refinements pi, pullback of a scalar first-order calculus needs every active fine edge either to collapse or project to a coarse edge and needs compatible edge scaling; pullback of a connection additionally requires matching transported links. These are hypotheses, not consequences of CDT/CST/CFS names. Full continuum/refinement convergence is **UNRESOLVED**. The matrix kernel condition alone does not prove it.

## Six independent instantiations

| Route | Its own source of K and indices | Its own fibre | Additional unmet physical obligation |
|---|---|---|---|
| CDT–DA/O | Cochain Hodge–Dirac of its supplied causal triangulation; indices are cochains | Actual O(Q), dimension 8 | Physical CDT ensemble/refinement; octonionic spin/chiral module and coupling selection |
| CST–DA/O | Cover-link skew operator of its supplied causal order; indices are order elements | Actual O(Q), dimension 8 | Lorentzian order/continuum differential dynamics; octonionic chiral module selection |
| CFS–DA/O | Weight Hessian of its own supplied finite causal-action measure; indices are atoms | Actual O(Q), dimension 8 | Minimized/regularized CFS geometry and a derived octonionic matter identification |
| CDT–Two-Tier | Independently constructed CDT cochain Hodge–Dirac | Actual RationalDixonZ2, dimension 128 | CDT dynamics plus admissible boundary matter and compact/global selection |
| CST–Two-Tier | Independently constructed order-link skew operator | Actual RationalDixonZ2, dimension 128 | Order-continuum limit and independently selected boundary action/descent |
| CFS–Two-Tier | Independently evaluated CFS finite measure Hessian | Actual RationalDixonZ2, dimension 128 | CFS minimization plus selected boundary representation/descent |

The common theorem shares software and a proof, not a physical construction. Diagonal entries of K do not define graph edges and are deliberately omitted: graph connections capture a differential part, not all of K. For each path, both finite K and algebra product are actual native objects. All global gauge, generation, hypercharge, Higgs, interaction and anomaly conclusions remain **UNRESOLVED**. In particular GL transport does not derive an admissible enlarged Two-Tier colour algebra.

## Literature and novelty boundary

The finite-set differential calculus is a **LITERATURE RESULT**, not claimed new: A. Dimakis and F. Müller-Hoissen, arXiv:hep-th/9401150v1, section 3, equations (3.1)–(3.7), directly read at https://arxiv.org/html/hep-th/9401150v1 . That source works with complex functions; the first-order finite algebra formulas used here are rational and their proof above verifies the base-change adaptation. We use no continuum theorem, Higgs claim, or quantum-group assumption from it. The project's weighted graph, actual two independent nonassociative fibres, production integration and compatibility limits are explicitly specialized here. Gauge covariance is proved directly rather than imported without hypotheses.

## Counterexamples and exact tests

Tests must check: nonzero connections in all six routes; scalar Leibniz by independently multiplying fields; full connection matrix versus direct action; flat component constants; non-GL transport and malformed inputs rejected; rational nonorthogonal frame covariance but noninvariant coordinate energy; orthogonal-frame energy invariance; nonmultiplicative invertible links rejected by the separate compatibility predicate; nonzero actual fibre associators retained; triangle covariance; absent triangle rejection; permutation covariance. Passing tests supply finite exact evidence, not physical selection or proof-assistant verification.
