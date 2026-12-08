# Tasks103–107: native trace form, the Dixon self-adjoint gap 4/9, a native Cl(9,0) system, and its su(3)⊕su(2)⊕u(1) centraliser

**The Standard Model is not derived. None of P1–P6 is complete.** Tasks103–107 continue the Tasks100–102 programme from live input `447e285a9dbb9e91296d47f46fada13703e03c59` (`ccdr-derivation-audit`, parent `413c5a38`). The Task100–102 results were committed in that input, so this campaign starts at Task103, not Task100. No commit, push, reset or history rewrite was made.

Proof grades are the Task100 conventions: P0 open; P1 heuristic; P2 exact finite computation; P3 restricted analytic model; P4 theorem with stated hypotheses; P5 finite operation with native JUnit tests **and** independent controls passing. "P2-num" marks floating-point evidence that is not a proof.

## Summary of new results

| Task | Result | Grade |
|---|---|---|
| 103 | \(\lVert x-x^*\rVert^2=2(\lVert x\rVert^2-\tau(x^2))\) and \(\lVert x+x^*\rVert^2=2(\lVert x\rVert^2+\tau(x^2))\), \(\tau(y)=\langle 1,y\rangle\), on both carriers. The Task100 involution penalty is the native trace potential \(-2\lambda\,\tau(x^2)\). | P4 + P5 |
| 103 | Every unit square-zero element has Hermitian defect exactly 2 (Task099's value is universal). | P4 |
| 103 | Trace-form signature: (1,7) on O(Q), (64,64) on the Dixon carrier. | P2/P5 |
| 103 | Octonion penalised fibre problem solved exactly: \(m^{O}(\lambda)=\min(4,\;4/7+4\lambda)\), first-order switch at \(\lambda^*=6/7\). | P4 + P5 |
| 104 | Centred anticommutator energy depends only on the second-moment matrix; centring is free. | P4 |
| 104 | **Correction to Task100:** \(m_+^{(D)}\le 4/9\) (not only \(\le 4/3\)), attained by nine pairwise anticommuting self-adjoint involutions. Exact witness. | P2/P5 |
| 104 | Exact clique profile of the 64 self-adjoint basis units: maximal cliques of sizes 1,3,5,7,9 with counts 1,165,1152,1616,80. Clique number 9. | P2/P5 |
| 104 | For basis-diagonal moment matrices the energy is \(4\,p^{\mathsf T}(I+A_{\rm comm})p\); by Motzkin–Straus its minimum is exactly \(4/\omega=4/9\). | P4 + P5 |
| 104 | Global \(m_+^{(D)}=4/9\) for arbitrary moment matrices. | P2-num (conjecture) |
| 104 | Penalised Dixon curve \(m^{D}(\lambda)=2\lambda-\tfrac94\lambda^2\) for \(\lambda\le4/9\), \(=4/9\) after: a continuous transition at \(\lambda_c=4/9\). The complexified spin factor \(\mathbb C\otimes V_9\) provably cannot reach it. | P2-num; sector bound P4/P5 |
| 105 | The nine involutions give genuine Cl(9,0) representations by **both** native left and right multiplication on \(\mathbb R^{128}\). Volume element \(=\pm I\), so \(\mathbb R^{128}\cong 8\times\mathbf{16}\) (isotypic). \(V_9\) is a maximal spin factor in the self-adjoint locus. | P2/P5 |
| 106 | In the native \(\mathfrak{so}(9)=\mathrm{span}\{L_aL_b\}\), the centraliser of \(J=R_{e_4}\) is 12-dimensional, with Killing eigen-ideals of dimensions 8, 3 and a 1-dimensional centre: \(\mathfrak{su}(3)\oplus\mathfrak{su}(2)\oplus\mathfrak u(1)\). | P2/P5 + P4 classification |
| 106 | The centre \(Y\) satisfies \(Y^2=-9/4\) exactly on the 32-dimensional colour-singlet space and \(-1/4\) on its 96-dimensional complement: \(\lvert Y_{\rm singlet}\rvert:\lvert Y_{\rm triplet}\rvert=3:1\), the \(L_L:Q_L\) ratio. su(2) has no invariant vector (no weak singlets). The \(J\)-complex module is vector-like. | P2/P5 (ratios); P2-num (vector-likeness) |
| 106 | Not selected: \(J=R_{e_1}\) gives a 10-dimensional centraliser with a 9-dimensional semisimple part. | P2/P5 |
| 107 (P1–P3) | On O(Q), the seven imaginary units give native Cl(0,7) and \(\mathfrak{so}(7)\). For every \(J=R_{e_b}\), the centraliser is \(\mathfrak{su}(3)\oplus\mathfrak u(1)\) (dimension 9), with \(Y^2=-9/4\) on a 2-dimensional colour singlet and \(-1/4\) on a 6-dimensional triplet. There is **no su(2)**. | P2/P5 + P4 classification |

## 1. Task103 — the Hermitian defect is a native trace form

**Proposition 103.1 (P4).** Let \(A\) be either native carrier, with the declared coordinate inner product, native involution \(*\) and unit \(1\). Let \(\tau(y)=\langle1,y\rangle\). Then for every \(x\):
\[
\lVert x-x^*\rVert^2=2\big(\lVert x\rVert^2-\tau(x^2)\big),\qquad \lVert x+x^*\rVert^2=2\big(\lVert x\rVert^2+\tau(x^2)\big).
\]
*Proof.* Since \(*\) is an isometry, \(\lVert x\mp x^*\rVert^2=2\lVert x\rVert^2\mp2\langle x,x^*\rangle\). Apply the Task100 adjoint identity \(\langle xy,z\rangle=\langle y,x^*z\rangle\) with \(y=1\), \(z=x^*\): \(\langle x,x^*\rangle=\langle 1,x^*x^*\rangle=\langle1,(xx)^*\rangle\), by anti-multiplicativity. Isometry and \(1^*=1\) give \(\langle 1,(x^2)^*\rangle=\langle1,x^2\rangle=\tau(x^2)\). No associativity is used. ∎

**Corollaries.**
1. If \(x^2=0\) and \(\lVert x\rVert=1\), then \(\lVert x-x^*\rVert^2=\lVert x+x^*\rVert^2=2\). The Task099/Task100 value 2 is universal for unit nilpotents.
2. On the unit sphere, \(\lambda\int\lVert x-x^*\rVert^2d\mu=2\lambda-2\lambda\int\tau(x^2)\,d\mu\). The involution penalty is therefore the native quadratic **trace potential** \(-2\lambda\tau(x^2)\). It needs only the product, the unit and the metric, not the involution. This is a reformulation of Task100's open problem 1, not a physical justification. The physical origin of \(\lambda\) remains open.
3. On self-adjoint units \(\tau(x^2)=1\); on anti-self-adjoint units \(\tau(x^2)=-1\). The trace form has signature (1,7) on O(Q) (the Lorentzian octonion norm form) and (64,64) on the Dixon carrier. These were checked exactly on all basis vectors.

**Theorem 103.2 (octonion moment formula, P4).** For every probability measure on O, with \(a=E[x_0^2]\) and \(N=E[vv^{\mathsf T}]\) (\(v=\mathrm{Im}\,x\)),
\[
E(\mu)=4\big[a^2+\operatorname{tr}N^2+2a\operatorname{tr}N\big].
\]
The mixed moment \(E[x_0v]\) cancels. *Proof:* \(xy+yx=2(x_0y_0-v\cdot w)+2(x_0w+y_0v)\); expand and integrate. ∎ It was checked exactly on an asymmetric, uncentred rational design in Java and in Python.

**Theorem 103.3 (penalised octonion fibre, P4).** On the unit sphere, \(m^O(\lambda)=\min_\mu\big[E+\lambda\int\lVert x-x^*\rVert^2\big]=\min(4,\;4/7+4\lambda)\).
*Proof.* Put \(t=\operatorname{tr}N\in[0,1]\), so \(a=1-t\) and \(\operatorname{tr}N^2\ge t^2/7\) (Cauchy–Schwarz). Then \(E/4\ge1-\tfrac67t^2\), and the penalty is \(4\lambda t\). The function \(t\mapsto4(1-\tfrac67t^2)+4\lambda t\) is concave, so the minimum is at \(t\in\{0,1\}\). Both endpoints are attained by centred measures (\(\{\pm1\}\) and \(\{\pm e_i\}\)). ∎

The switch at \(\lambda^*=6/7\) is first order: the isotropic imaginary measure jumps to the trivial scalar pair. On O, the involution penalty therefore either does nothing (\(\lambda<6/7\)) or selects the physically trivial real line. This is a negative result for DA/O selection.

## 2. Task104 — the self-adjoint Dixon gap

**Lemma 104.1 (moment reduction, P4).** \(E(\mu)=\sum_k\operatorname{tr}(C_kMC_kM)\), where \(M=\int xx^{\mathsf T}d\mu\) and \(C_k\) is the symmetric matrix of the \(k\)-th coordinate of the anticommutator. Every density matrix \(M\) on \(S_\pm\) arises from a centred measure (put atoms \(\pm\sqrt{\lambda_i}u_i\) at the eigenvectors), so
\[
m_\pm=\min\{Q(M):M\succeq0,\ \operatorname{tr}M=1,\ \operatorname{ran}M\subseteq S_\pm\},\quad Q(M)=\sum_k\operatorname{tr}(C_kMC_kM).
\]
\(Q\) is **not** convex on symmetric matrices: the restricted operator has negative eigenvalues (≈ −40.3). The minimum is therefore not found by symmetry averaging. Indeed \(Q(I/64)=65/32\) exactly.

**Proposition 104.2 (exact witness, P2/P5).** The self-adjoint basis units
\[
c_1..c_9=i_Ce_1,\ i_Ce_2,\ i_Ce_3,\ i_Ce_4,\ i_Ck_He_4u,\ i_Cj_He_4u,\ i_He_5,\ i_He_6,\ i_He_7
\]
satisfy \(c_i^*=c_i\), \(c_i^2=1\) and \(c_ic_j+c_jc_i=0\) for \(i\ne j\). The uniform measure on \(\{\pm c_i\}\) is centred, and only diagonal and antipodal pairs contribute, so \(E=4/9\). Hence \(m_+^{(D)}\le4/9\), which improves Task100's \(4/3\). Multiplying by the central \(i_C\) gives \(m_-^{(D)}\le4/9\).

**Proposition 104.3 (clique profile, P2/P5).** All 64 self-adjoint basis units are involutions. Their exact anticommutation graph has maximal cliques of sizes \(1,3,5,7,9\), occurring \(1,165,1152,1616,80\) times (Bron–Kerbosch with pivoting, Java and an independent Python enumeration). All maximal cliques are odd. The clique number is \(\omega=9\).

**Theorem 104.4 (basis-diagonal gap, P4).** For distinct self-adjoint basis units, \(\lVert\{b_a,b_b\}\rVert^2=4\) if they commute and \(0\) if they anticommute. This was verified exactly over all \(64^2\) pairs. For a moment matrix \(M=\mathrm{diag}(p)\) in this basis,
\[
Q(M)=4\Big(1-\sum_{a\ne b\ \text{anticommuting}}p_ap_b\Big)\ \ge\ \frac4\omega=\frac49
\]
by the Motzkin–Straus theorem (Motzkin & Straus, *Canad. J. Math.* 17, 1965), with equality at the uniform weight on a maximum clique. ∎ This settles the coordinate-diagonal case exactly. It does not settle general \(M\), because \(Q\) is nonconvex.

**Numerical evidence for the global value (P2-num).** L-BFGS on the spectraplex with \(M=YY^{\mathsf T}/\operatorname{tr}\) and ranks 1, 2, 4, 8, 64 (three random starts each) converges to \(4/r\) at rank \(r\le8\) and to \(0.444444444\) at full rank. At the full-rank optimum, \(M\) is \(\Pi_{V}/9\) for a 9-dimensional subspace \(V\) on which every unit element squares to 1. First-order KKT holds: the gradient's eigenvalue on \(V\) is \(8/9=2m\), and the next eigenvalue is \(8/3\). **Conjecture 104.C:** \(m_+^{(D)}=4/9\). A stronger form fits all penalised data: \(E(\mu)\ge\tfrac49\big(\int\tau(x^2)d\mu\big)^2\) on the full unit sphere.

**Penalised Dixon curve (P2-num).** Over the full 128-dimensional unit sphere, \(\min[E+\lambda\int\lVert x-x^*\rVert^2]\) was computed for \(\lambda\in\{0.05,0.1,0.2,2/9,0.25,0.3,0.5,1\}\), with ranks 2–32 and two starts each. The minima match \(2\lambda-\tfrac94\lambda^2\) to 8 digits for \(\lambda\le4/9\), and \(4/9\) for \(\lambda\in\{0.5,1\}\). The minimiser's mean trace is \(9\lambda/4\) (for example 0.45 at \(\lambda=0.2\)). The transition at \(\lambda_c=4/9\) is continuous: it interpolates between the Task099 null measures and the Hermitian clique. The earlier guess \(\min(2\lambda,4/9)\) is **false**.

**Sector bound (P4/P5).** For \(x=A+i_CB\) and \(y=A'+i_CB'\) with \(A,B,A',B'\in V_9\), \(\{x,y\}=2z^{\mathsf T}w\cdot1\) where \(z=A+iB\in\mathbb C^9\). So \(E=4\lVert E[zz^*]\rVert_F^2\ge4/9\). The complexified spin factor cannot realise the penalised curve. This was confirmed exactly on a 36-point rational design: \(E=4/9\), mean defect \(36/25\). The minimising family lies outside \(\mathbb C\otimes V_9\). Its exact form is OPEN.

## 3. Task105 — a native Cl(9,0) system

**Proposition 105.1 (P2/P5).** For the nine \(c_i\),
\[
L_{c_i}L_{c_j}+L_{c_j}L_{c_i}=2\delta_{ij}I_{128},\qquad R_{c_i}R_{c_j}+R_{c_j}R_{c_i}=2\delta_{ij}I_{128},
\]
exactly. Each \(L_{c_i}\) is symmetric. The relation \(\{x,y\}=2\langle x,y\rangle1\) holds on the span, so \(V_9=\mathrm{span}\{c_i\}\) is a spin factor. A rotated rational unit, \((3c_1+4c_7)/5\), also squares to 1.

These are genuine associative Clifford representations obtained from a nonassociative algebra. This is a property of these nine elements, not a general fact about the carrier.

**Proposition 105.2 (P2/P5).** The volume element \(L_{c_1}\cdots L_{c_9}\) equals \(\pm I_{128}\); the sign depends on the ordering. Since \(\mathrm{Cl}(9,0)\cong M_{16}(\mathbb R)\oplus M_{16}(\mathbb R)\) and the central element acts as a scalar, \(\mathbb R^{128}\) is isotypic: 8 copies of one irreducible 16-dimensional real Cl(9,0)-module, with commutant \(M_8(\mathbb R)\). The 16 is the real Spin(9) spinor (\(\mathbb O^2\) in the octonionic model).

**Proposition 105.3 (maximality, P2/P5).** No nonzero self-adjoint \(x\) anticommutes with all nine \(c_i\): the linear map \(x\mapsto(\{x,c_i\})_i\) on \(S_+\) has exact rank 64. Splitting into Hermitian and anti-Hermitian parts shows that no nonzero \(x\) at all does.

## 4. Task106 — the centraliser of a native complex structure

Let \(\mathfrak g=\mathrm{span}\{\tfrac12L_{c_a}L_{c_b}:a<b\}\). Its exact rank is 36, and the Clifford relations make it \(\mathfrak{so}(9)\). Let \(J=R_{e_4}\), right multiplication by the octonion unit \(e_4\); exactly, \(J^2=-I\).

**Theorem 106.1 (P2/P5 computation, P4 classification).** The centraliser \(\mathfrak z(J)=\{X\in\mathfrak g:[X,J]=0\}\) is computed by exact rational nullspace. Its Lie algebra is computed from exact structure constants in a rational basis:
- \(\dim\mathfrak z(J)=12\); centre dimension 1; derived algebra dimension 11.
- \(\Phi=G^{-1}K\), where \(K\) is the Killing form and \(G\) the positive trace form, has rational eigenvalues \(-3/16\) (multiplicity 8), \(-1/16\) (multiplicity 3) and \(0\) (multiplicity 1).
- The \(-3/16\) ideal fixes exactly a 32-dimensional subspace (the colour kernel). The \(-1/16\) ideal fixes only 0.

*Classification.* \(G\) is positive definite on the antisymmetric matrices \(L_aL_b\), so \(\mathfrak z(J)\) is compact and reductive. The eigenspaces of \(G^{-1}K\) are ideals because both forms are invariant. The 3-dimensional ideal has a nondegenerate Killing form, so it is \(\mathfrak{su}(2)\). The 8-dimensional ideal is compact semisimple with a single Killing eigenvalue; the only compact semisimple Lie algebra of dimension 8 is \(\mathfrak{su}(3)\), since compact simple dimensions are \(3,8,10,14,15,\dots\) and \(8\) is not a sum of 3s. Hence
\[
\mathfrak z(R_{e_4})\cong\mathfrak{su}(3)\oplus\mathfrak{su}(2)\oplus\mathfrak u(1).\ ∎
\]

**Proposition 106.2 (charges, P2/P5).** For the central generator \(Y\), exactly, \(Y^2=-\tfrac94\) on a 32-dimensional space, which equals the colour kernel (exact intersection 32), and \(Y^2=-\tfrac14\) on its 96-dimensional complement (intersection with the colour kernel 0). So \(|Y|\) on colour singlets is exactly 3 times \(|Y|\) on colour triplets. In the normalisation \(Y\to Y/3\) these are \(1/2\) and \(1/6\): the magnitudes of the hypercharges of \(L_L\) and \(Q_L\). su(2) has no invariant vector, so every state is in a weak doublet. As a real \(\mathfrak z(J)\)-module, \(\mathbb R^{128}\cong 8\cdot[(\mathbf3,\mathbf2)\oplus(\mathbf1,\mathbf2)]_{\mathbb R}\). Floating checks give multiplicities 96 = triplet doublets and 32 = singlet doublets.

**Proposition 106.3 (vector-like, P2-num).** With the commuting complex structure \(J\), the eigenspaces \(V_{\pm y}\) of \(H=JY\) carry su(3) cubic traces of equal magnitude and opposite sign (independent Python). The \(J\)-complex module is therefore \(4[(\mathbf3,\mathbf2)\oplus(\bar{\mathbf3},\mathbf2)\oplus(\mathbf1,\mathbf2)_+\oplus(\mathbf1,\mathbf2)_-]\): **vector-like**. There are no SU(2)-singlet (right-handed) fields and no chirality. The relative sign of \(Y_Q\) and \(Y_L\) is not defined by the real module alone.

**Relation to published work.** Krasnov proved that the SM gauge group is the subgroup of Spin(9) commuting with a complex structure \(J_R\) on the Spin(9) spinor space \(\mathbb O^2\), parametrised by a unit imaginary octonion. Theorem 106.1 is a native realisation of that mechanism inside the actual Dixon/Z₂ carrier: the Spin(9) comes from a Clifford system of self-adjoint involutions, and \(J\) is the native right multiplication. The group-theoretic fact is Krasnov's; the new content is its appearance in this carrier, its link to the Task104 minimiser, and the exact non-selection data. The pattern is consistent with Krasnov, but the two complex structures have not been proved identical.

**Non-selection (P2/P5).** \(J=R_{e_1}\) gives a 10-dimensional centraliser (centre 1, derived 9, single Killing eigenvalue \(-1/8\) of multiplicity 9; \(Y^2\in\{-1,0\}\) on 64+64). A floating scan over the 128 basis operators \(L_b,R_b\) (of 256) with \(J^2=-I\) gives centraliser dimensions \(\{10^{48},12^{8},16^{18},18^{30},22^{6},28^{9},36^{9}\}\) (superscripts are counts). Only 8 right multiplications give 12. Neither the clique (80 maximal basis cliques, plus continuous rotations) nor \(J\) is selected by any derived principle.

## 5. Task107 — the DA/O carrier (P1–P3)

**Proposition 107.1 (P2/P5, P4 classification).** On O(Q), \(L_{e_i}L_{e_j}+L_{e_j}L_{e_i}=-2\delta_{ij}I_8\) (alternativity), giving native Cl(0,7) and \(\mathfrak{so}(7)\) of exact dimension 21. For **every** \(J=R_{e_b}\), \(b=1..7\), the exact profile is: centraliser 9, centre 1, derived 8, single Killing ideal \(\Phi=-3\) of multiplicity 8, which fixes a 2-dimensional subspace. With \(Y^2=-9/4\) on that 2-dimensional colour singlet and \(-1/4\) on the 6-dimensional complement, \(\mathfrak z(R_{e_b})\cong\mathfrak{su}(3)\oplus\mathfrak u(1)\) and \(\mathbb O\cong\mathbb C\oplus\mathbb C^3\) with charge ratio 3. This is the familiar colour/charge pattern (Günaydin–Gürsey; Furey).

**Consequence for P1.** On the bare DA/O carrier, this mechanism yields at most colour × one U(1), with all seven choices equivalent. Weak su(2) is absent. In the present constructions it appears only in the Two-Tier/Dixon carrier, which contains the quaternionic factor. This is a precise P1 obstruction, not a no-go for all DA/O constructions.

## 6. Paths, layers and what did not change

- P1–P3 (DA/O): Task103 identity and exact octonion phase diagram; Task107 su(3)⊕u(1) with no su(2). No CDT/CST/CFS physical map, Dirac operator or continuum limit.
- P4–P6 (Two-Tier): Task103–106. The Task100 restricted CFS gap is improved to \(\le4/9\) (conjecturally \(=4/9\)). The minimiser is a Cl(9) system whose centraliser under a native \(J\) is \(\mathfrak{su}(3)\oplus\mathfrak{su}(2)\oplus\mathfrak u(1)\). The foundation layers are untouched: the result uses only the fibre algebra, so it transfers to P4/P5/P6 only as a fibre statement.
- Preserved: the unrestricted Task099 minimum 0; the five-factor rank-4 and odd-parity obstructions; the A6 non-selection; all Tasks060–102 negative controls; the exclusion of the oscillating-crystallisation branch swap; the local asynchronous χ→1 core.
- Not derived: hypercharge sign/normalisation; the global quotient \(\mathbb Z_6\); right-handed fields; chirality; generation count (the multiplicity 8 is a commutant multiplicity, **not** a generation count); Higgs; Yukawas; spectral action; continuum.

## 7. Next problems (Task108+)

1. Prove or refute Conjecture 104.C, and \(E\ge\tfrac49\bar\tau^2\). Possible routes: an SDP certificate with \(\mathrm{tr}(AMAM)\ge0\) terms, or a noncommutative Motzkin–Straus argument.
2. Find the exact penalised minimising family (it lies outside \(\mathbb C\otimes V_9\)) and its rational witnesses.
3. Derive a selection of \(J\) and of the 9-clique from native dynamics (e.g. a CFS or spectral functional on the pair \((V_9,J)\)), or prove degeneracy.
4. Chirality: look for a native grading commuting with \(\mathfrak z(J)\) that splits the vector-like module, and for the missing SU(2)-singlet sector (the Spin(9) → Spin(10)/Spin(11) extensions used in the literature).
5. Compute the global group: the kernel of \(SU(3)\times SU(2)\times U(1)\to\mathrm{End}(\mathbb R^{128})\), and test for \(\mathbb Z_6\).
6. Attach the Cl(9) module to the CDT/CST/CFS foundation operators (P4–P6 physical maps remain P0).
