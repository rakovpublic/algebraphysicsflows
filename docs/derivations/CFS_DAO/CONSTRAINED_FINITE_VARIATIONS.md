# Constrained finite CFS chart: derivation and falsification checks

Status: IMPLEMENTED; exact proofs below are PROVED for the declared finite chart. Executed verification is recorded in `../../audit/GEMMA_PROGRESS.md`; tests are not a formal proof or an independently reviewed physical derivation. No CFS-to-DA/O representation is inferred. The same **spacetime** primitive may be used by CFS–Two-Tier without transferring either route's algebraic conclusions.

## 1. Domain and explicit assumptions

Let rho = sum_i w_i delta_(x_i), with N fixed, w_i>0, and real symmetric 2x2 matrices x_i of determinant <0. Assume every pair discriminant Delta_ij = tr(x_i x_j)^2 - 4 det(x_i)det(x_j) is nonzero. These conditions define an open real coordinate chart, represented exactly at rational inputs. Atoms are labelled; coincident atoms are not claimed to give an injective coordinate chart on the space of measures. A descent curve in these parameters still gives a feasible measure curve.

Coordinates at atom i are `(w_i, x_i00, x_i01=x_i10, x_i11)`. This choice is a coordinate metric, not a derived physical inner product. Constraints are

- V=sum_i w_i=V0,
- T=sum_i w_i tr(x_i)=T0,
- B=sum_ij w_i w_j |x_i x_j|^2 <= C,

with V0 and T0 fixed at the input system's values and the supplied feasible C>=B. In particular the implementation does not claim to select a physical trace normalization. The equality Jacobian includes B only if B=C. It describes two-sided tangents to the active level surface, not the entire inequality tangent cone.

## 2. Simultaneous jets, including mixed terms

For x_i(t)=x_i+t v_i, w_i(t)=w_i+t eta_i, write

- tr(x_i(t)x_j(t)) = t0+t1 t+t2 t^2,
- det(x_i(t))=d_i0+d_i1 t+d_i2 t^2.

Here t1=tr(v_i x_j+x_i v_j), t2=tr(v_i v_j), and d_i1 is the explicit determinant bilinear cross coefficient. Put D(t)=det(x_i(t))det(x_j(t)). On a fixed certified branch,

L_ij(t) = 0 if Delta_ij<0, otherwise (tr(x_i(t)x_j(t))^2-4D(t))/2;

b_ij(t) = 4D(t) if Delta_ij<0, otherwise tr(x_i(t)x_j(t))^2.

The second formula is the **square of the spectral weight**, not the sum of squared moduli. Strict indefiniteness makes det(x_i(t)x_j(t)) positive locally. The sign of the nonzero discriminant is locally constant, so both formulas are ordinary polynomials there.

If f=f0+f1 t+f2 t^2+..., and w_i(t)w_j(t)=p0+p1 t+p2 t^2, its weighted contribution is

- constant p0 f0,
- first derivative p0 f1+p1 f0,
- second derivative 2(p0 f2+p1 f1+p2 f0).

Thus the implementation must include `p1*f1`. The older fixed-weight derivative is recovered by eta=0, not replaced. Full straight-line S and B have degree at most six; the implementation computes only the needed low coefficients.

The other jets are

V'=sum eta_i, V''=0;

T'=sum (eta_i tr x_i+w_i tr v_i), T''=2 sum eta_i tr v_i.

These equations prove the implemented formulas by finite polynomial multiplication; no finite-difference approximation is used by Java.

## 3. Tangents and exact descent certificates

Let C_a be the matrix of active constraint gradients, g=grad S, P=I-C_a^+ C_a. Existing rational Moore–Penrose arithmetic gives P^T=P, P^2=P, C_a P=0 and image P=ker C_a. Therefore

`d=-P g`, `C_a d=0`, `g^T d=-d^T d`.

A nonzero d is a strict **linearized** descent direction, independently of any claim of a minimizing measure. If rank C_a equals its number of rows (LICQ), the real implicit-function theorem makes the active level set a smooth submanifold with tangent ker C_a. Every such d is the velocity of a real feasible curve. Positivity, indefiniteness and the spectral signs persist on a sufficiently small interval. Inactive boundedness remains slack; active boundedness remains equal along that curve. Thus nonzero d at LICQ is a rigorous local nonminimality certificate in this chart.

A straight line along d generally does **not** preserve nonlinear constraints to second order. The tests explicitly exhibit that failure and a separate rational orthogonal-conjugation curve preserving the constraints. Rational tangent and derivative calculations extend to the real chart because all coefficients are rational and all sign hypotheses are strict; no rational parametrization of every feasible curve is claimed.

## 4. KKT versus equality stationarity

Our sign convention is

L_eff = S + lambda_V(V-V0) + lambda_T(T-T0) + kappa(B-C).

When B is active, kappa>=0 is necessary at a constrained local minimum under LICQ. When B is inactive it is omitted (equivalently kappa=0). The native affine solver returns **all solutions** of `C_a^T lambda=-g`. A solution with negative active kappa is not a KKT certificate. A zero projected gradient alone likewise does not prove a minimum.

For one atom w=1, x=diag(2,-1), V0=T0=1, B=C=25, the active Jacobian has rank 3. Equality stationarity has a unique multiplier with kappa=-1/10. Proof: on fixed trace t=1, write r=a-d=3, so S=r^2/2, B=(1+r^2)^2/4. Stationarity in r gives r+kappa*r*(1+r^2)=0. Hence kappa=-1/10. Reducing r slightly preserves indefiniteness and trace and decreases both S and B. This point is **not** a constrained vacuum even though its active-equality tangent projection vanishes.

## 5. Second variation

The complete coordinate Hessian H of L_eff is computed by exact polarization:

H_ii=q(e_i), H_ij=(q(e_i+e_j)-q(e_i)-q(e_j))/2,

where q(v)=S''[v]+lambda_T T''[v]+kappa B''[v]. It is well-defined for any supplied multiplier of the proper size; it is not automatically a second-order optimality certificate. At a KKT point under LICQ, H must be nonnegative on tangents to the active level set. Full necessary inequality conditions involve the critical cone, especially at kappa=0. PSD on a tested subset, or on all these equality tangents, is not sufficiency or a vacuum derivation. No PSD solver or minimizer search is claimed here.

## 6. Independent verification and source

- `CFSCausalActionVariation`: exact simultaneous S,B,V,T jets; legacy fixed-weight constructor retained.
- `CFSConstraintAnalysis`: gradient rows, active Jacobian, complete tangent basis/projector, descent, affine multipliers, sign-aware KKT check and polarized Hessian.
- `CFSConstrainedExactTest`: independent degree-six seven-point rational interpolation of the **native functionals**, timelike and spacelike pairs, all cross terms, sign failure, projector certificates, native flow/item dispatch and invalid-input tests.
- Native owner `CCDRFinitePathAlgebra` registers all queries in the original MathTool and returns existing Mat(Q), Vec(Q), Q, Boolean and Affine(Q) values.

## 7. Literature and scope boundary

Yann Bernard and Felix Finster, *On the Structure of Minimizers of Causal Variational Principles in the Non-Compact and Equivariant Settings*, Advances in Calculus of Variations (2014), DOI [10.1515/ACV-2012-0109](https://doi.org/10.1515/ACV-2012-0109), [arXiv:1205.0403v4](https://arxiv.org/html/1205.0403v4), inspected directly: equations (1.3)–(1.8), Theorem 1.3, Section 3.1 and Theorems 3.13–3.17.

That work proves constrained measure results under its own hypotheses and explains why naive infinite-dimensional Lagrange multipliers fail for positive measures. Our finite positive-weight open chart avoids that particular boundary issue but is **not** an implementation of their full measure theorem. Our `regular()` means LICQ of this chart, not their Definition 3.12. Rank boundaries, zero discriminants, atom insertion/deletion, complex Hermitian directions outside the real-symmetric slice, continuum control and a minimizing universal measure remain UNRESOLVED. No physical gauge group, chiral module, hypercharge, generations or Higgs follows from this calculation.
