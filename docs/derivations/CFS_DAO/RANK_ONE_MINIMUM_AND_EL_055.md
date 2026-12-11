# CFS-RANKONE-055: exact noncommuting restricted minimum and full-support first variation

## Verdict and hypotheses

**PROVED:** for finite positive measures of real-symmetric positive-semidefinite 2x2 operators of rank at most one, with volume V>0 and integrated trace T>=0, the n=1 causal action has exact minimum

    S_min = 3 T^4 / (16 V^2),     B_min = 3 T^4 / (8 V^2).

Both are attained simultaneously by four rational noncommuting projectors with equal weights and common scale T/V. Operator traces are allowed to vary in the lower-bound theorem. This solves a noncommuting constrained minimization **on the stated subclass**, not the full Hermitian/indefinite CFS problem. The next theorem verifies an Euler–Lagrange supporting inequality against *every real-symmetric admissible insertion*, but does not turn this into full second-order stability or global minimality outside the subclass.

This is CFS spacetime mathematics. Its directory location supplies no DA/O matter theorem, and reuse in CFS–Two-Tier supplies no identification between algebraic approaches. No claim of literature-wide novelty is made. The proof uses only the project's native n=1 functional and elementary moment identities, not an unverified external theorem.

## Definitions

For each positive-weight atom write

    x_i = 1/2 [ [t_i+v_i1, v_i2], [v_i2,t_i-v_i1] ].

Real-symmetric PSD rank<=1 means t_i>=0 and |v_i|^2=t_i^2. This includes x_i=0. Let

    V = sum w_i,        T = sum w_i t_i,
    M = sum w_i t_i^2,  m = sum w_i t_i v_i,
    Q = sum w_i v_i v_i^T.

Then tr Q=M. For a zero-weight atom its operator is irrelevant to the measure, so the certificate ignores its rank/positivity when checking this subclass. The existing carrier still checks its n=1 admissibility.

Since det x_i=0, the actual spectral formula gives

    L(x_i,x_j) = tr(x_i x_j)^2 / 2
               = (t_i t_j + v_i dot v_j)^2 / 8,
    |x_i x_j|^2 = 2 L(x_i,x_j).

Products may be nonsymmetric, but this trace/determinant formula is valid; no eigenvalue square roots are approximated.

## Exact sum-of-squares gap identity

Summing the expanded square and completing the trace part of Q gives

    S = (M^2 + 2|m|^2 + ||Q||_F^2)/8
      = 3M^2/16 + |m|^2/4 + ||Q-(M/2)I_2||_F^2/8.

Weighted Cauchy–Schwarz, or the identity sum w_i(t_i-T/V)^2=M-T^2/V, gives M>=T^2/V. Therefore

    S - 3T^4/(16V^2)
      = (3/16)(M^2-T^4/V^2)
        + |m|^2/4
        + ||Q-(M/2)I_2||_F^2/8 >= 0.

This is a complete proof including variable traces, zero operators and zero weights. Equality requires all positive-weight traces equal T/V, m=0 and Q=(M/2)I. For T>0 these conditions say that the normalized direction measure on the real Bloch circle has zero first moment and isotropic second moment. For T=0 all positive-weight PSD atoms are zero and the action is zero.

The production query returns a 1x9 rational certificate with columns

    V, T, M, S, lower_bound, trace_variance_gap,
    first_moment_gap, second_moment_gap, residual.

The last column is S-lower_bound minus the three gap terms and must vanish exactly; a mismatch is an explicit failure, not a tolerated numerical residual. Negative-gap checks also fail explicitly. The independent pair-spectral action is reused instead of defining S by the moment identity under test.

## Rational attaining measure and constrained feasibility

Let

    P0=[[1,0],[0,0]], P1=[[0,0],[0,1]],
    P+=[[1/2,1/2],[1/2,1/2]], P-=[[1/2,-1/2],[-1/2,1/2]].

Use operators x=(T/V)P and weights V/4. Their directions are (+/-1,0),(0,+/-1); the moments meet every equality condition. P0 and P+ do not commute. For rational V,T the entire certificate is rational; no sqrt(2) or irrational rotation is needed. For real parameters the same elementary proof applies without claiming executable exact real arithmetic.

Thus the rank<=1 PSD subclass with the upper bound B<=C is feasible **iff** C>=3T^4/(8V^2), and whenever feasible the four-atom measure minimizes S in that subclass. This is not merely a stationary input or a four-atom-only search. It improves the previous rational competitor's coefficient 481/2500 to 3/16, but does not contradict the old commuting lower bound 1/4: the attaining support is noncommuting.

For the analogous complex Hermitian rank<=1 subclass the Bloch vector has three coordinates, yielding coefficient 1/6, not 3/16; the real theorem must not be called a full complex CFS lower bound. That complex extension is not implemented by the real-symmetric production carrier. In particular the real four-atom measure is not certified against imaginary off-diagonal insertions.

## A precise complex-support falsification, not just a scope warning

**PROVED and independently EXACTLY VERIFIED:** the real four-projector minimum is **not even stationary** against all complex-Hermitian support insertions in H=C^2. Let P_y^+=[[1/2,-i/2],[i/2,1/2]] and P_y^-=[[1/2,i/2],[-i/2,1/2]], and put nu_y=(delta_(P_y^+)+delta_(P_y^-))/2. All six operators are valid rank-one PSD complex-Hermitian n=1 support. Their traces are one. The overlaps of either y-projector with each real x/z-projector equal1/2, so every cross L equals1/8. S(nu_y)=1/4. The genuine positive measure path rho_e=(1-e)rho_*+e nu_y obeys

    V=T=1,
    S(rho_e)=3/16-e/8+3e^2/16,     B(rho_e)=2S(rho_e).

Thus S'(0+)=-1/8<0; for0<e<2/3 both S and B improve. If the real measure was feasible with upper bound C>=3/8, the small complex insertion is feasible too. At e=1/3 the six weights are all1/6 and S=1/6, attaining the complex rank-one comparison bound. This is an explicit feasible complex-support descent curve, not an unsupported dimension argument or a failure of the real theorem.

For completeness, in the complex rank-one class use v in R^3 in the moment derivation above. Then tr Q=M and ||Q||^2>=M^2/3, yielding S>=M^2/6>=T^4/(6V^2); the six Pauli projectors attain equality. This proves that *restricted* complex bound, not a full indefinite complex CFS minimum. Exact rational complex entries suffice for the attaining and descending examples. The independent Fraction/Bloch comparison fixture checks the entire polynomial at exact rational e, including e=0,1/3,1. This computation is **not** represented as a new production complex-CFS carrier: the Java CFS class remains honestly real-symmetric. The real native certificates reject rather than silently encode imaginary off-diagonal operators.

## Continued result: six-projector full-complex supporting EL inequality

The complex counterexample is not the stopping point. Let rho_6 be the equal measure on the six rational-complex Pauli projectors. For a general Hermitian n=1 insertion x=(tI+v dot sigma)/2, t in R, v in R^3, admissibility is det x=(t^2-|v|^2)/4<=0. Each test projector has rank one, so L(x,P(n))=(t+v dot n)^2/8, including indefinite x. Summing over the six axes gives

    U_6(x)=(t^2-det x)/6,
    ell_6(x)=U_6(x)-t/3+1/6=((t-1)^2-det x)/6>=0.

This is **PROVED** for the full Hermitian2x2 insertion domain, with equality exactly on all trace-one rank-one PSD operators. For any positive admissible complex measure nu with V=T=1 and finite relevant moments, integrating gives mixed action C(rho_6,nu)>=1/6. Consequently every actual volume/trace preserving mixture has S'(0+)>=0. The boundedness value at rho_6 is1/3; for an inactive upper bound C>1/3 small finite-support mixtures remain feasible by continuity. For active C=1/3 the inequality still holds on the subset of feasible variations. The boundedness multiplier can again be zero for this supporting first-variation certificate.

The independent Fraction fixture evaluates the six mixed Lagrangians directly from the Pauli traces on a rational grid of general Hermitian (including nonzero sigma_y) directions and checks the supporting polynomial. This is executable **independent exact comparison evidence**, not an integrated Java complex-measure solver. It does not prove full complex global minimality, second-order/critical-cone stability or continuum physical selection. The full constrained second-order/minimization problem remains the next unresolved CFS dependency; the excluded real-four-projector full-complex ansatz must not be reopened as a stationary candidate.

## Supporting Euler–Lagrange inequality beyond the PSD subclass

Normalize V=T=1 and use the four projectors above as rho_*. For **any real-symmetric** n=1 admissible operator x, equivalently det x<=0, define U(x)=sum_j (1/4)L(x,P_j). Since each P_j has determinant zero,

    U(x) = [3 tr(x)^2 - 4 det(x)] / 16.

Consequently

    ell(x) = U(x) - (3/8)tr(x) + 3/16
           = 3(tr(x)-1)^2/16 - det(x)/4 >=0.

Equality holds exactly at every trace-one rank-one PSD operator, not just the four support points. This is an exact, global, real-support first-variation inequality. For any other admissible positive finite real-symmetric measure nu with V=T=1, the mixed action C(rho_*,nu)=integral U dnu is at least 3/16. Along the actual feasible volume/trace mixture rho_e=(1-e)rho_*+e nu,

    S'(0+) = 2[C(rho_*,nu)-S(rho_*)] >=0.

This applies to support insertion/removal and rank boundaries, not only affine operator variations at fixed atom count. With an upper bound C>3/8, sufficiently small mixtures remain boundedness-feasible by continuity. At active bound C=3/8 only boundedness-feasible competitors/mixtures are permitted; nonnegativity still holds for all of them. KKT boundedness multiplier zero is sufficient for this first-variation certificate, including the active case. The equality locus is a whole circle, so uniqueness is not proved.

**What this does not prove:** for a signed difference delta, the quadratic term S(delta) need not be nonnegative on the full indefinite-operator domain. First-order EL inequalities alone do not certify full second-order stability, curved critical-cone feasibility, or global minimality in that domain. For variations within the rank-one PSD subclass, the global moment bound already proves stability without a smooth-chart assumption. No CFS continuum, physical matter module, compact gauge selection or Standard Model spectrum follows.

## Exact validation and failure semantics

Native certificate: existing FiniteCausalFermionSystem, exposed by existing CCDRFinitePathAlgebra through an original-framework supporting carrier for that already existing mathematical object (not a duplicate measure implementation). Full-support potential query: supplied real-symmetric 2x2 det<=0 matrix -> 1x3 matrix [U,ell,SOS_identity_residual], using the actual mixed pair Lagrangians and rejecting other domains. Tests compare independent actual action sums, exact gap decompositions, scaled V/T, variable trace examples, zero trace, irrelevant zero weights, invalid rank/PSD/operator inputs, real noncommuting support, and boundary insertions. An independent Python Fraction suite enumerates rational projectors and varied measures. Finite exact verification complements but does not replace the proof above.
