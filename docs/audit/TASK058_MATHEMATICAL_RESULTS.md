# Task 058 — product-extension obstructions, CFS shell optimization and spectral admissibility

## Scope and proof accounting

Input: `49d4fd89723af8c97e63787950e1c48c049aa73b`, branch `ccdr-derivation-audit`, parent `714c64dd3fdb2569f063709ce143c49e80a5a93a`. The actual 571-file Task057 manifest and its 2042-operation runtime catalog were reconciled against committed input and reproduced. None of the results below selects the physical Standard Model. The original χ→1 local asynchronous dimensional-reduction hypothesis is retained as a hypothesis. No oscillating-crystallisation replacement is used.

All products below retain their binary parentheses. Native production uses existing Rational, RationalMatrix, RationalHomogeneousSystem and RationalDixonZ2; independent Python checks are verification code, not an alternative production engine. P4 labels apply to the stated mathematical arguments; exact finite certificate evaluations are P3. No P5, external review or proof-assistant verification is claimed. Novelty relative to the broader literature is not asserted.

## 058-B. Ambient extension of the actual compact DA/O multiplicity actions

### Statement

Let B:Q^16→A_even be the actual occupation inclusion, where A_even=Q(i)⊗H(Q)⊗O(Q) is the 64-dimensional real-rational even subalgebra of the existing native carrier. Let G=BᵀB, J the existing selected central complex structure and T_a the eight actual restricted octonion-stabilizer generators. Define

K={X∈End_Q(Q^16): XᵀG+GX=0, [X,J]=0, [X,T_a]=0 for every a}.

The native complete homogeneous system gives dim_Q K=8. For this **specific** inclusion, product, colour action and J, no nonzero X∈K is the restriction of an ambient ordinary derivation preserving this occupation space. Explicitly, there is no linear D on A_even (or any containing algebra with the same products) satisfying

D(Bv)=BXv,  D(xy)=(Dx)y+x(Dy)

for a nonzero X∈K. Ambient compactness, metric preservation, e4 fixing, grading and vacuum conditions are not required for this necessary-condition obstruction. Adding them cannot repair it.

This does **not** say every ambient derivation is zero: the eight colour derivations themselves have nonzero restrictions outside their colour commutant. Nor does zero restriction force an ambient map to vanish. The result does not exclude non-derivation module actions, bimodule/gauge actions with a different admissibility law, enlarged matter spaces, changed internal J or different physical spinor assignments.

### Exact construction and proof

Choose a basis X_k of K. Assign to each initial word w_j=B e_j its value and formal derivative δ_k(w_j)=B X_k e_j. For every parenthesized product set

δ_k((uv))=δ_k(u)v+uδ_k(v).

Suppose selected words have independent value columns C and formal derivative columns H_k. Any expanded word-value matrix P has exact coordinates R=(CᵀC)^−1 CᵀP, checked by CR=P. An ambient derivation must respect every linear relation among word values. Hence its coefficients z_k must satisfy

Σ_k z_k [Y_k−H_kR]=0,

where Y_k contains expanded formal derivatives. Every scalar entry is a necessary homogeneous constraint. No arbitrary projection is declared to be a derivation: the residual is retained and solved, not discarded.

Two bounded native rounds suffice:

| Round | Input independent words | Compact parameters | Expanded value rank | Cumulative constraint rank |
|---|---:|---:|---:|---:|
| 0: initial words and their binary products | 16 | 8 | 28 | 6 |
| 1: independent words from round 0 and their binary products | 28 | 8 | 32 | 8 |

Full parameter rank implies z=0. These are necessary relations only; no claim of a general symbolic-extension solver or completed classification of all ambient operators is needed. When intermediate derivative representatives differ modulo earlier constraints, every genuine extension still obeys those constraints and therefore the later equations. The argument is sound without assuming those representatives are consistent for rejected parameters.

`occupationCompactExtensionRelations()` returns the eight independent constraints as rows `[round,wordColumn,ambientCoordinate,coefficient_0,...,coefficient_7]`. Word order is the old independent list followed by all its binary products in row-major order; new independent values are selected by native pivot columns. Thus the actual relations are reproducible, not a hard-coded rank claim.

### Independent exact check

The Fraction verifier uses a different explicit basis of K: the two diagonal phases and real/imaginary off-diagonal matrix directions on each of the singlet and triplet multiplicity spaces. It uses independently coded Fano/quaternion/complex multiplication and streamed sparse relation reduction, not Java's dense pivot/Gram algorithm. Its cumulative ranks are again (28,6) and (32,8). In that basis the independent necessary equations reduce to z2=z0=z3=z1=0, z4−z5=0, z7=0, followed by z5=z6=0. Thus the coefficient determinant is nonzero without a floating-point rank tolerance.

### Interpretation and implementation

The Task057 kinematic u(2)⊕u(2) multiplicities cannot be promoted to native-product gauge derivations by supplying a clever action on the ambient complement. In particular their triplet multiplicity su(2) fails this stricter extension test; the pre-existing vacuum-fixing subspace of dimension5 is a subspace of an already excluded space. This closes a finite algebraic obligation, not the physical weak sector.

Proof: P4 implication plus explicit finite algebra certificate; native/independent evaluation: P3. Affected routes: CDT–DA/O, CST–DA/O, CFS–DA/O **only when exactly these internal inputs are supplied**; no foundation selects them here.

Production: DAOModuleDecomposition.java. Registration: existing DAOModuleDecompositionAlgebra, `DAOJointModule.occupation-compact-extension-certificate` and `...occupation-compact-extension-relations`, Unit→Mat(Q). Existing vacuum-stabilizer API retains its semantics. Tests: DAOAmbientExtensionExactTest (3 methods), independent Task058 word oracle. Downstream: seek justified non-derivation module/bimodule actions and a foundation-specific spinor/internal map, not another ordinary extension of these same nonzero compact restrictions.

## 058-D. Two-Tier: recovery of all radical-supported operators from binary defects

### Statement and hypotheses

Use the actual 128D crossed carrier A and the established common associator radical N and complementary associator image W. This is not a reclassification of Der(A) or the 282D ternary algebra. For every native coordinate axis e_c of N there are native axes e_i,e_j in W and sign s_c∈{−1,1} with

e_i e_j=s_c e_c.

The new native certificate constructs these pairs from the actual multiplication table and throws if a pair is unavailable. All sixteen radical axes are covered exactly once.

For any X=P_N X P_N define its binary Leibniz defect

Δ_X(u,v)=X(uv)−(Xu)v−u(Xv).

Because X vanishes on W,

s_c Δ_X(e_i,e_j)=X e_c.

Consequently this selected-pair defect map is injective on **all** End(N), dimension256, not just on the64-dimensional compact J-linear or32-dimensional graded candidates. Moreover

Σ_c ||Δ_X(e_i,e_j)||²=||X||²_F

for the explicitly used coordinate Euclidean norm. Thus no nonzero linear combination of the compact radical directions can cancel every binary defect. The supplied basis-by-basis failures are strengthened to an entire-space obstruction.

### Finite group statement

If F is a binary-product automorphism of A and F|_W=identity, then

F(e_c)=s_c F(e_i e_j)=s_c F(e_i)F(e_j)=e_c.

Hence F=identity on N⊕W. This excludes disconnected as well as infinitesimal nontrivial binary automorphisms supported solely on N. No assumption about integration of an arbitrary rational Lie algebra is hidden here. After real extension the kinematic U(8), or graded U(4)×U(4), acts on N and fixes W, but its only binary automorphism is identity. These compact groups remain valid ternary-tensor symmetries under their old hypotheses; they are not binary-product gauge groups.

### Scope, failures and tests

Native recovery domain: 128×128 rational X supported N→N and zero on W. Output: 128×16 sign-normalized defect columns. Wrong shape or unsupported blocks fail explicitly. Mixed N/W actions are outside this theorem, not proved impossible. No DA/O colour result is used.

Production: TwoTierAssociatorOperatorAlgebra.java. Existing owner operations: `TwoTierTensorOperators.radical-product-recovery-certificate` and `...radical-binary-defect-recovery`. Tests: TwoTierRadicalRecoveryExactTest (5 methods): native product pair identities, arbitrary noncompact End(N) coefficients, mixed compact combinations, zero and invalid cases, original typed flows. Independent Fano/twisted-product oracle verifies the recovery pairs and signed injectivity. P4 elementary proof, P3 actual-carrier evaluation. Affects all three Two-Tier routes as an internal algebra constraint, not a new spacetime result.

## 058-C. Full Hermitian CFS: an exactly optimized twelve-point competitor family

### Domain and pair classification

Use the native H=C², spin n=1 positive atomic measure, V=T=1 initially. For q≥1/2 take twelve atoms of weight1/12,

x=(1/2)I+v·σ,  v∈cyclic(0,±1/2,±q).

Let r²=1/4+q² and determinant depth per point d=q². The signature condition det x=−q²≤0 holds. For each point, the twelve vector dot products comprise: r² once, −r² once, +(q²−1/4) once, −(q²−1/4) once, +q/2 four times, −q/2 four times. In the exact n=1 Lagrangian

L(x,y)=2 max((1/4+v·u)²−q⁴,0),

only the self term and the four +q/2 terms can contribute for q≥1/2. Boundary coincidences at q=1/2 are counted with multiplicity and cause no problem.

Therefore

S(q)=(1/4+q²)/6 +(2/3) max((1/4+q/2)²−q⁴,0),

B(q)=2S(q)+4q⁴.

The switch is q_g=(1+√5)/4. For rational q the cusp is never an input; no unsupported rational square root or fake differentiability is used. The normalized curve operation returns q,S,B,S′,B′ and the clipping branch.

### Restricted optimum and first crossing

For 1/2≤q≤q_g,

S=1/12+q/6+q²/3−2q⁴/3,

S″=2/3−8q²<0.

For q≥q_g, S=(1/4+q²)/6 is increasing. Strict concavity on the first interval puts its minimum at an endpoint; comparison gives the unique real-family minimum at q_g:

S_family,min=(5+√5)/48,

B(q_g)=(13+5√5)/12.

These are real-Hermitian family values; the rational-coordinate subfamily has this infimum but cannot attain it at an irrational q. Native rational constructors do not claim to produce an algebraic-irrational support.

On [1/2,3/4], concavity and the endpoint values5/24 and71/384 show S>1/6. On [3/4,q_g], the first crossing of the rank-one value is the unique root q0 of

P(q)=8q⁴−4q²−2q+1=0.

Indeed P′(3/4)>0 and P″>0 there. Exact rational sign isolation gives

98/125 < q0 < 157/200.

Also B′>0 on the unclipped branch: B=1/6+q/3+2q²/3+8q⁴/3. Thus the first cap in this **fixed competitor family** admitting strictly lower action is the infimum C_family=1/3+4q0⁴. At equality this family only ties; strict improvement occurs above it. This is not the exact transition of the full measure problem, because other supports, traces, weights or anisotropies may beat this family.

### Sharper fully rational witness

At q=157/200,

S=399406799/2400000000 <1/6,

B=1111063201/600000000 ≈1.851772002.

The action gap is −593201/2400000000. This improves the Task057 upper witness cap100595/49152≈2.0466. Unlike the old q=13/16 example, some off-diagonal pair actions are positive and must be retained; neither implementation nor proof sets them all to zero.

If C_transition denotes the infimum cap at which the full normalized problem admits S<1/6, the preserved global theorem and this witness give the rigorous bracket

7/12 ≤ C_transition ≤1111063201/600000000.

The true optimum, exact full-domain transition, optimal support and whether there is an attaining measure at the infimum remain OPEN. The old q=13/16 support is recovered exactly as one member, not reintroduced as a general optimum.

### Scaling, implementation and limits

For V>0 and any real trace T, multiply atoms by T/V and weights by V: S and B scale by T⁴/V². T=0 gives zero atoms and zero action; the competing-phase interpretation then degenerates. Negative T is allowed by simultaneous sign reversal. q<1/2 and V≤0 are rejected by the new constructor.

Production: FiniteCausalFermionSystem.cyclicShellMeasure and cyclicShellCurve, registered through existing CCDRFinitePathAlgebra as `cfs-cyclic-shell` ([V,T,q]→measure) and `cfs-cyclic-shell-curve` (q→Mat(Q)). Tests: CFSCyclicShellExactTest (6), literal Gaussian-rational all-pair independent checks and exact root isolation. P4 restricted-family proof, P3 native evaluations. This foundational CFS result can be used in CFS–DA/O and independently CFS–Two-Tier, but selects neither internal representation nor their physical coupling.

### Continuation: mixing the shell with the rank-one six-point core

Continued analysis, after the native Java source was frozen, gives a stronger **analytical/independent-Python** bound without a new Java operation. Let mu0 be the six equal rank-one Pauli-axis atoms and muq the cyclic shell. Put mu=(1-epsilon)mu0+epsilon muq, with0≤epsilon≤1. The cross action is exactly

S(mu0,muq)=(1+q²)/6:

one rank-one factor has determinant zero, so each pair contributes2(1/4+v·u)²; averaging the six axes gives1/8+||v||²/6. Therefore, writing s=S(q) and delta=1/6-s,

S_mix=1/6+epsilon*q²/3-epsilon²*(q²/3+delta),

B_mix=2S_mix+4epsilon²q⁴.

For delta>0 the first nonzero equal-action mixture weight is epsilon*=q²/(q²+3delta); strict improvement holds for epsilon>epsilon*. On the improving interval q>3/4, the epsilon² coefficient4q⁴-2q²/3-2delta of B_mix is positive (use0<delta≤1/6), so B_mix is strictly increasing for epsilon≥0. Thus its strict-improvement cap infimum is at that equality weight. At equality the cap is1/3+4E(q)², E=q⁴/(q²+3delta). On the unclipped branch E=q⁴/(2q⁴-q/2+1/4), whose derivative has sign1-3q/2; it decreases throughout the improving interval q>q0>3/4. On the clipped improving branch E=q⁴/(3/8+q²/2) is increasing. Hence the mixed family's unique best **threshold infimum**, not a strictly improving measure at equality, occurs at qg:

C_mix,inf=(1168+360sqrt5)/1083≈1.8217769824.

For every slightly larger cap a nearby rational q and rational epsilon give a strict competitor. Thus the strongest analytical full-problem transition bracket obtained here is

7/12 ≤ C_transition ≤(1168+360sqrt5)/1083.

This remains an upper bound from a restricted mixed family, not the exact transition or a globally optimal measure. The irrational limiting support is not claimed as a native rational Java output.

A compact fully rational18-point witness uses q=17/21, epsilon=14/15: six Pauli-axis atoms each have weight1/90 and twelve shell atoms each have weight7/90. Its exact values are

S=7081/42525=1/6-13/85050,

B=1633738/893025≈1.8294426248,

strictly improving the native twelve-point cap witness. `test_mixing_rank_one_core_with_shell_lowers_cap_further` checks all324 literal Gaussian-rational pairs, the cross action, weights, determinant depth and exact cap. The native general weighted-measure carrier can represent this support, but **no dedicated Java mixture constructor or Java regression was added after the source freeze**. Native18-test verification remains for the four implemented packages; this extra continuation has P4 analytic proof and independent Fraction verification only. It should be integrated through the existing general measure construction and a native regression in the next session, without adding an unnecessary registry or duplicate carrier.

## 058-S. The legacy finite Higgs trace uses non-self-adjoint fluctuations

### Exact actual-source identities

This is an additional mathematical audit, not a new Standard Model Higgs derivation. In the existing128D model let D be its grade/block-flipping signed permutation and B its crossed-block signature. Directly from those permutations,

Dᵀ=D, D²=I, Bᵀ=B, B²=I, BD=−DB.

The existing real-structure conjugation commutes with B and D. Thus symmetrizing the legacy rawHiggs=BD leaves H=BD unchanged. It follows that

Hᵀ=−H, H²=−I, DH+HD=0.

For real φ, A_φ=D+φH therefore obeys

||A_φ−A_φᵀ||²_F=512φ²,

A_φ²=(1−φ²)I,

Tr(A_φ⁴)=128(1−2φ²+φ⁴).

The negative quadratic coefficient −256 is real as a polynomial fact, but the fluctuated matrix is self-adjoint **only at φ=0**. At φ=±1 it is a nonzero nilpotent matrix, impossible for a nonzero finite self-adjoint operator. Hence that negative coefficient does not establish a tachyonic mass in an admissible self-adjoint spectral-action Higgs sector.

For comparison only, replacing H by iH on the complexified space would make the direction Hermitian, but yields (D+iφH)²=(1+φ²)I and a positive quadratic term. This is not adopted as a physical fix or a selected inner fluctuation; it isolates why the old negative term cannot be promoted.

### Correction and scope

The legacy matrices and polynomial APIs are preserved to avoid silently changing mathematics or weakening old tests. Misleading comments identifying the coefficient as a physical tachyonic mass are corrected. The new native audit computes the actual squared adjoint defect rather than returning512φ² by fiat.

Production: FiniteSpectralActionAudit.fluctuationSelfAdjointDefect; documentation correction in FiniteDiracSpectralAction; registered original-owner operation `CCDRFinitePath.finite-dirac-fluctuation-adjoint-defect`: Q→Q. Tests: FiniteSpectralAdjointExactTest (4), exact signed-permutation independent oracle. P4 algebraic proof and P3 matrix checks. This falsifies physical self-adjoint spectral-Dirac admissibility of that particular real ansatz, not all spectral-action, DA/O, Two-Tier or CCDR Higgs constructions.

## Physical bottlenecks remaining

No six-path foundation-specific Lorentzian spinor/internal bundle map, chirality selector, physical gauge/global group, hypercharge, generation count, derived-spectrum anomaly cancellation, Higgs/Yukawa sector, physical continuum or parameter prediction follows. Ordinary derivations are only one operator-admissibility class; rejecting it on a selected module is not permission to gauge arbitrary GL actions. The next task is to specify a physically justified larger module/bimodule or action-preserving class and independently prove its foundation-specific spinor and product/action compatibility.
