# Tasks100–102: native involution selector, odd-factor parity, and factor-subset classification

**The Standard Model is not derived. No one of P1–P6 is complete.** These three tasks continue the Tasks091–099 programme without restoring any falsified construction. Task100 defines and certifies a native involution-sensitive selector that removes the exact Task099 null-product vacua from a restricted CFS fibre domain. Task101 proves that the antisymmetric chiral intersection form on an odd number of active simple factors is always singular. Task102 classifies every principal subform of the supplied six-factor A6 descriptor. None of these results selects a physical algebra, module, charge assignment, Higgs sector, generation count or continuum limit.

## 0. Conventions, authority and scope

Input is the live `ccdr-derivation-audit` working tree at `413c5a3805a7825015f29f8a4657b9d8c49f6056`, parent `8b82426a7495f52d3b8c828ab8704a1429e0f4e9`. The Task091–099 delivery is the committed input; the Task100–102 Java, test, tool and evidence files are an uncommitted research extension. All 626 entries of the prior Task091 tested-source manifest matched the committed input at session start. The final tested-source manifest has 631 entries and is recorded in `evidence/task100/tested-source-manifest.json`; it is intentionally narrower than the full delivery manifest.

P0=open/unproved; P1=heuristic or consistency check; P2=exact finite computation; P3=restricted analytic model; P4=theorem with explicit hypotheses; P5=those finite operations whose native JUnit tests AND independent controls actually passed. A P5 label is not a physical derivation and does not promote a finite computation to a general theorem. The final clean Maven and independent Python results are in `TASK100_PLUS_VERIFICATION_SUMMARY.json`; no result below depends on a claim that JDK 8 itself was executed. Source/target remain Java 8 bytecode; the actual runtime is the documented JDK 17 toolchain.

The canonical CCDR/Synthesis document hashes, the local asynchronous χ→1 convention, and the exclusion of the oscillating-crystallisation branch swap are unchanged from Tasks091–099. The work was coordinated sequentially; no parallel theorem-proving team is claimed.

## 1. Task100 — the native involution and the Hermitian defect selector

### 1.1 The involution on the actual carrier

Write the even part of the native algebra as
\[
A_0=\mathbb Q(i)\otimes H(\mathbb Q)\otimes O(\mathbb Q),
\]
with \(H\) basis \(1,i_H,j_H,k_H\) and \(O\) basis \(1,e_1,\ldots,e_7\). For
\[
x=\sum_{q=0}^{3}\sum_{o=0}^{7}a_{q,o}\,e_q f_o,\qquad a_{q,o}\in\mathbb Q(i),
\]
define
\[
x^*=\sum_{q,o}\overline{a_{q,o}}\,\overline{e_q}\,\overline{f_o},
\]
where \(\overline{e_0}=e_0\), \(\overline{e_q}=-e_q\) for \(q=1,2,3\), and \(\overline{f_0}=f_0\), \(\overline{f_o}=-f_o\) for \(o=1,\ldots,7\).

The full native algebra is the crossed product \(A=A_0\oplus A_0u\) with \(u^2=1\) and \(ua=\alpha(a)u\), where \(\alpha\) is the octonion grading involution: it fixes \(1,i_H,j_H,k_H\) and negates \(l,il,jl,kl\) (the \(o\ge4\) directions). The involution is extended by
\[
(a+bu)^*=a^*+\alpha(b^*)u.
\]
This is the map implemented by `RationalDixonZ2.conjugate()`. It is **not** the grading involution \(\alpha\) and it is not a matrix-transpose surrogate.

**Proposition 100.1 (native involution certificate, P2/P5).** On the real 128-dimensional carrier, \(*\) is real-linear and \(\mathbb Q(i)\)-antilinear, involutive, anti-multiplicative,
\[
(xy)^*=y^*x^*,
\]
isometric for the declared real coordinate inner product,
\[
\langle x^*,y^*\rangle=\langle x,y\rangle,
\]
and satisfies the adjoint identity
\[
\langle xy,z\rangle=\langle y,x^*z\rangle,
\]
equivalently \(L_{x^*}=L_x^{\mathsf T}\) for the faithful left-regular matrix \(L_x\).

*Proof status.* The identities are polynomial identities in the native structure constants. They were checked exactly on all 64 complex basis vectors and all \(64^2\) basis products by `Task100HermitianSelectorExactTest`, and independently over the same basis pairs by `tools/test_task100_independent.py`. Antilinearity and bilinearity extend the checked identities to the whole real form. The adjoint identity is checked as the exact matrix equality \(L_x^{\mathsf T}=L_{x^*}\) over the declared coordinate inner product. ∎

The same certificate is available through the registered operations `nativeInvolutionCertificate` and `nativeAdjointCertificate` on all six native fields and both typed facades.

### 1.2 No self-adjoint or anti-self-adjoint nilpotent

**Lemma 100.2 (P4).** If \(x^*=x\) and \(x^2=0\), then \(x=0\). If \(x^*=-x\) and \(x^2=0\), then \(x=0\).

*Proof.* In either case \(x^*x=\pm x^2=0\). Using Proposition 100.1 with \(y=1\) and \(z=x\),
\[
\langle x,x\rangle=\langle x\cdot1,x\rangle=\langle1,x^*x\rangle=0.
\]
The coordinate inner product is positive definite, so \(x=0\). ∎

The proof uses only the adjoint identity and positive definiteness. It does not use associativity, so it applies to the nonassociative Dixon carrier exactly as stated. This is the key difference from the Task099 null-product argument: the null-product circle consists of elements that are neither self-adjoint nor anti-self-adjoint.

For the Task099 unit nilpotent
\[
a=\frac{1+i_C}{2}i_H+\frac{1-i_C}{2}j_H,
\]
the flattened coordinates are \(a_{16}=a_{17}=a_{32}=1/2\), \(a_{33}=-1/2\), all others zero. Exact native computation gives
\[
\|a\|^2=1,\qquad a^2=0,\qquad \|a-a^*\|^2=2,\qquad \|a+a^*\|^2=2.
\]
Thus \(a\notin S_+\cup S_-\), where
\[
S_\pm=\{x:x^*=\pm x\}.
\]
The self-adjoint projection \(h=(a+a^*)/2\) is nonzero, is not nilpotent, and satisfies
\[
\|h\|^2=\tfrac12,\qquad \|h^2\|^2=\tfrac14.
\]
The normalized two-point measure on \(\{\pm h\}\) therefore has anticommutator energy
\[
\frac14\sum_{x,y\in\{\pm h\}}\|xy+yx\|^2
=4\|h^2\|^2=1>0.
\]

### 1.3 Dimensions and exact finite energies

**Proposition 100.3 (locus dimensions, P2/P5).** For the native Dixon carrier,
\[
\dim_{\mathbb R}S_+=\dim_{\mathbb R}S_-=64,\qquad S_+\oplus S_-=A,\qquad S_+\perp S_-.
\]
For the division-octonion carrier,
\[
S_+=\mathbb R\cdot1\quad(\dim1),\qquad S_-=\operatorname{Im}O\quad(\dim7).
\]
These ranks were computed exactly from the native projection matrices: rank \(64/64\) with zero cross-Gram for Dixon, and rank \(1/7\) for octonions.

**Exact finite energies.**

1. **Embedded \(M_2(\mathbb C)\) Bloch measure.** In the even block take the six self-adjoint unit points
\[
\pm i_C i_H,\quad \pm i_C j_H,\quad \pm i_C k_H
\]
with equal weights \(1/6\). Of the 36 ordered pairs, 6 are diagonal and 6 are antipodal, each contributing \(\|2x^2\|^2=4\); the remaining 24 pairs anticommute and contribute zero. Hence
\[
E_+=\frac{6\cdot4+6\cdot4}{36}=\frac{4}{3}>0.
\]
This is an exact witness on the Dixon self-adjoint locus, not a claim that \(4/3\) is the global minimum.

2. **Division-octonion self-adjoint locus.** The unit sphere of \(\mathbb R\cdot1\) is \(\{\pm1\}\). The only centred probability measure is the equal pair, and every ordered pair has anticommutator norm squared \(4\). Hence
\[
m_+^{(O)}=4.
\]

3. **Division-octonion imaginary locus.** On \(S_-=\operatorname{Im}O\), the Tasks091–099 centred isotropic moment theorem gives
\[
m_-^{(O)}=\frac47,
\]
with equality iff the second-moment matrix is \(I_7/7\). This is the prior result, now placed on the anti-self-adjoint locus rather than on the full carrier.

4. **Full Dixon self-adjoint locus.** The exact minimum is not computed in this task. It is strictly positive by the compactness theorem below, and the Bloch witness gives
\[
0<m_+^{(D)}\le \frac43.
\]
The central isometry \(x\mapsto i_Cx\) maps \(S_+\) bijectively to \(S_-\) and multiplies the anticommutator by \(-1\), so \(m_-^{(D)}=m_+^{(D)}\).

### 1.4 The restricted CFS gap

Let
\[
K_\pm=S_\pm\cap\{x:\|x\|=1\},
\]
and let \(\mathcal P(K_\pm)\) be the compact convex set of Borel probability measures on \(K_\pm\) in the weak-* topology. Define
\[
E_\pm(\mu)=\int_{K_\pm}\int_{K_\pm}\|xy+yx\|^2\,d\mu(x)\,d\mu(y).
\]
The integrand \(f(x,y)=\|xy+yx\|^2\) is continuous and nonnegative.

**Theorem 100.4 (uniform positive gap, P3/P4).** For either sign,
\[
m_\pm:=\min_{\mu\in\mathcal P(K_\pm)}E_\pm(\mu)>0.
\]
The minimum is attained. The same conclusion holds on the closed subset of centred measures \(\int x\,d\mu=0\).

*Proof.* By Lemma 100.2, \(f(x,x)=4\|x^2\|^2>0\) for every \(x\in K_\pm\). Suppose a sequence \(\mu_n\) satisfied \(E_\pm(\mu_n)\to0\). Since \(K_\pm\) is compact, \(\mathcal P(K_\pm)\) is compact; pass to a weak-* limit \(\mu\). Continuity of \(f\) gives \(E_\pm(\mu)=0\). Hence \(f=0\) for \(\mu\times\mu\)-almost every pair, and by continuity \(f=0\) on \(\operatorname{supp}\mu\times\operatorname{supp}\mu\). In particular \(f(x,x)=0\) for every \(x\in\operatorname{supp}\mu\), contradicting \(f(x,x)>0\) on \(K_\pm\). Therefore no sequence tends to zero; compactness and continuity give attainment and a strictly positive minimum. The centred subset is closed in \(\mathcal P(K_\pm)\), so the same argument applies. ∎

This is the correct measure-theoretic statement. The pointwise diagonal value alone does **not** give the bound \(E_\pm\ge4m^2\) for a spread-out measure: a measure supported on pairwise anticommuting unit elements can have a small energy even though every diagonal value is positive. The uniform gap is obtained from compactness of the measure space and the absence of a zero measure, not from a false pointwise inequality.

**Corollary 100.5 (restricted CFS selection).** On the same fixed-\(C^2,n=1\) base domain and with the same supplied compactness/coercivity hypotheses as Tasks091–099, impose the additional native constraint that the fibre marginal be supported in \(K_+\) (or \(K_-\)) and have fibre mean zero. Then the CFS functional
\[
J_\pm(\rho)=S(\pi_*\rho)+\eta\,E_\pm(\rho_{\mathrm{fibre}})
\]
attains its minimum and
\[
\min J_\pm=\min S_{\mathrm{base}}+\eta\,m_\pm>\min S_{\mathrm{base}}.
\]
In particular the Task099 null-circle measures are not admissible: every nonzero element of the complex null line \(C a\) has Hermitian and anti-Hermitian defect \(2|\lambda|^2>0\), so \(C a\cap S_\pm=\{0\}\), which is outside the unit sphere.

For the division-octonion carrier the gap is exact: \(m_+=4\) on the real self-adjoint sphere and \(m_-=4/7\) on the imaginary sphere. For the full Dixon carrier the gap is strictly positive but its exact value is OPEN; the embedded \(M_2(\mathbb C)\) Bloch measure gives the explicit upper bound \(4/3\).

### 1.5 What Task100 does and does not establish

- The selector is natively defined by the actual involution and the actual product. It is not a matrix model, a transplanted octonion identity, or a hand-inserted SM field.
- It removes the exact Task099 zero-energy measures by changing the fibre domain, not by declaring the unrestricted theorem false. The full 128-dimensional unrestricted Task099 minimum \(0\) remains valid.
- It does not select a unique measure. The minimisation can retain nonuniqueness, and no base/fibre correlation is selected.
- It does not derive the self-adjoint restriction from CCDR dynamics. The restriction (or an equivalent involution-sensitive penalty) is a new hypothesis whose physical justification is OPEN. This is the central remaining dependency.
- It does not select \(A_6\), a real form, a module, a Dirac operator, a gauge group, hypercharge, a Higgs sector or a generation count.
- It does not suppress an extra \(U(1)\) by fiat and does not restore any falsified scalar channel.
- The exact full-Dixon number \(m_+^{(D)}\) is not claimed. Only positivity and the witness \(4/3\) are proved.

## 2. Task101 — odd-factor parity of the antisymmetric intersection form

### 2.1 The parity theorem

Let \(Q\) be an \(n\times n\) matrix over a field of characteristic not \(2\), with
\[
Q^{\mathsf T}=-Q.
\]

**Theorem 101.1 (odd-factor singularity, P4).** If \(n\) is odd, then
\[
\det Q=0,\qquad \operatorname{rank}Q\ \text{is even},\qquad \operatorname{nullity}Q=n-\operatorname{rank}Q\ \text{is odd and at least }1.
\]

*Proof.*
\[
\det Q=\det Q^{\mathsf T}=\det(-Q)=(-1)^n\det Q=-\det Q,
\]
so \(\det Q=0\). The rank of an antisymmetric matrix is even: the row space carries a nondegenerate alternating form, hence has a symplectic basis of even size; equivalently the Pfaffian expansion exhibits the rank as twice the largest nonzero Pfaffian order. The nullity is therefore \(n-\text{even}\), which is odd for odd \(n\), and it is at least one because \(\det Q=0\). ∎

### 2.2 The actual A5 and A6 forms

The supplied A6 descriptor has factor sizes \((3,2,1,1,1,1)\) and seven independent positive edges. The rank-one-minimal-projection intersection is
\[
Q_{ij}=\sum_{r:\,(i,j)\text{ on row }r}\frac{\varepsilon_r}{n_i n_j}.
\]
The descriptor contains \(n_i n_j\) copies of each factor pair, so the copies cancel the denominator and \(Q\) is the signed adjacency matrix with entries \(\pm1\) on the seven edges.

Exact native computation gives:

- **Six-factor A6:** \(Q\) is \(6\times6\), antisymmetric, \(\det Q=1\), \(\operatorname{rank}Q=6\), Pfaffian \(-1\), and \(\operatorname{Pf}(Q)^2=\det Q=1\). The form is nondegenerate.
- **Five-factor locked A5:** after the scalar locking \(a_2=a_5\) (merge factors 2 and 5) the form is \(5\times5\), antisymmetric, \(\det Q=0\), \(\operatorname{rank}Q=4\), nullity \(1\). This is the actual low-energy locked descriptor, not a generic example.
- **Generic odd forms:** the test also checks \(n=1,3,5,7,9\) for a generic antisymmetric matrix; all are singular with even rank.

**Corollary 101.2 (scope).** Within the rank-one-minimal-projection antisymmetric intersection hypothesis, no choice of edges on the five active factors can make the locked form nondegenerate. The parity obstruction is structural, not an artefact of the particular seven-edge list. To evade it one must change the number of active factors (to an even number), change the antisymmetry of the intersection form, or change the rank-one-minimal-projection definition. Merely searching another unchanged four-factor edge set cannot repair the five-factor locked form.

This sharpens, but does not replace, the Task091 result that the low-energy five-factor form has rank \(4\). The new content is the general parity theorem and its exact application to the supplied descriptor.

## 3. Task102 — exact classification of all factor subsets

### 3.1 Principal subforms

For \(S\subseteq\{0,1,\ldots,5\}\), let \(Q[S]\) be the principal submatrix with rows and columns indexed by \(S\) in ascending order. The 63 nonempty subsets are classified by exact rational rank and Pfaffian. The computation is finite linear algebra on the actual six-factor descriptor; it selects no physical factor set.

### 3.2 Exact rank table

| \(|S|\) | rank distribution | count |
|---:|---|---:|
| 1 | \(0:6\) | 6 |
| 2 | \(0:8,\ 2:7\) | 15 |
| 3 | \(0:3,\ 2:17\) | 20 |
| 4 | \(2:9,\ 4:6\) | 15 |
| 5 | \(4:6\) | 6 |
| 6 | \(6:1\) | 1 |

Every odd-sized subset is singular; every rank is even. For even-sized subsets,
\[
\det Q[S]=\operatorname{Pf}(Q[S])^2,
\]
and \(Q[S]\) is nondegenerate iff its Pfaffian is nonzero. The full form has \(\operatorname{Pf}(Q)=-1\) and determinant \(1\). Each five-factor deletion has rank \(4\), nullity \(1\), and determinant \(0\).

### 3.3 Nondegenerate subsets

The nondegenerate subsets (rank \(=|S|\)) are exactly:
\[
\{3,5,6,9,12,20,40\}
\]
(the seven two-element subsets, which are exactly the seven supplied edges), the six four-element subsets
\[
\{23,29,43,45,46,60\},
\]
and the full set
\[
\{63\}.
\]
In factor labels the six nondegenerate quartets are
\[
\{0,1,2,4\},\ \{0,2,3,4\},\ \{0,1,3,5\},\ \{0,2,3,5\},\ \{1,2,3,5\},\ \{2,3,4,5\}.
\]
The other nine quartets have rank \(2\) and a two-dimensional kernel; their Pfaffians vanish by cancellation of the three perfect matchings of the signed four-vertex graph.

**Nonmonotonicity.** Nondegeneracy is not monotone under adding factors. The edge \(\{0,1\}\) is nondegenerate, but the quartet \(\{0,1,2,5\}\) has rank \(2\) and a two-dimensional kernel. Conversely the pair \(\{0,4\}\) has rank \(0\), while the quartet \(\{0,2,3,4\}\) has rank \(4\). Thus neither adding nor removing factors alone decides nondegeneracy.

### 3.4 Scope and limits

Theorem 101.1 is general for antisymmetric forms. The Task102 table is a finite classification of the **supplied** A6 descriptor only. It does not prove that another descriptor has the same table, does not select a physical factor subset, and does not turn the five-factor rank-4 obstruction into a derivation. Its value is diagnostic: it identifies exactly which subsets are nondegenerate and shows that the five-factor locked singularity is forced by parity, while the six-factor form can be nondegenerate.

## 4. Integration across the six paths and sixteen layers

The path labels remain P1=CDT–DA/O, P2=CST–DA/O, P3=CFS–DA/O, P4=CDT–Two-Tier, P5=CST–Two-Tier, P6=CFS–Two-Tier. The foundation and algebra substitutions remain independent; no new physical equivalence is asserted.

### 4.1 What changes on each path

- **P1/P2 (CDT/CST–DA/O):** the native octonion involution, its adjoint identity, the exact loci \(S_+=\mathbb R\), \(S_-=\operatorname{Im}O\), and the exact gaps \(m_+=4\), \(m_-=4/7\) are new finite/native controls. No physical spinor, transport, Dirac operator or continuum map is added.
- **P3 (CFS–DA/O):** the restricted CFS theorem places the prior \(4/7\) imaginary-octonion minimum on the anti-self-adjoint locus and gives the exact real self-adjoint gap \(4\). This is a genuine restricted-domain selection result, not a physical spectral action.
- **P4/P5 (CDT/CST–Two-Tier):** the native crossed-product involution, the 64/64 locus splitting, the exclusion of the Task099 null line from the self-adjoint and anti-self-adjoint spheres, and the strict positive gap \(m_+^{(D)}\in(0,4/3]\) are new. The unrestricted Task099 minimum \(0\) is preserved.
- **P6 (CFS–Two-Tier):** the restricted CFS theorem gives a strictly positive fibre gap on both \(K_+\) and \(K_-\), while the unrestricted full-128 sphere still has minimum \(0\). The selector changes the hypothesis; it does not delete the counterexample.
- **All paths (shared supplied data):** Task101/102 prove that the five-factor locked intersection is singular by parity and classify all 63 principal subforms. No path thereby obtains a physical nondegenerate low-energy intersection.

### 4.2 What does not change

- \(A_6\) remains supplied, not native-selected.
- The only colour-and-weak-singlet factor-changing scalar remains \((-6,-1)\); there is no pure-\(X\) singlet retaining the original \(t\).
- The \(S\)-vev re-embedding \(x=-6t\), the old23+new35 massive pair, and the conditional 15-state/\(Z_6\) spectrum are unchanged. The direct new24↔new35 mass remains forbidden.
- The five-factor rank-4 obstruction remains; Task101 explains it as parity-forced, and Task102 shows the six-factor form is nondegenerate.
- The complex common-kernel determinant repair \(c=-8t/17\) remains valid; no universal left-determinant no-go is claimed.
- The Wess–Zumino matching remains local perturbative; no global boundary completion is claimed.
- The native \(C_3\) bosonic GFT, sextic projected flow, two-node nonlocal code, geometry/shape, reservoir, fission, cone and all nine direction results are unchanged.
- No physical CDT/CST/CFS spin, transport, Clifford, grading, two-endpoint, anomaly or continuum map is constructed.
- No generation count, Higgs uniqueness, Yukawa matrix, \(\bar\theta\) protection, dark sector or empirical prediction is obtained.

### 4.3 Sixteen layers

Only the `SSM` layer and the native/intersection rows of the six-path matrix receive new Task100–102 content. The other fifteen layers retain their Tasks091–099 status and dependencies. This is deliberate: a finite involution certificate and a parity theorem do not build an EPRL vertex, a TGFT flow, an AS map, a Bahr–Steinhaus bulk, a HaPPY tiling, an EG response, an LGT measure, an RVM clock, a PQ sector, a dark cone, an evaporation law or a compactification selector. The full cell-by-cell record is in `TASK100_PLUS_SIX_BY_LAYER_MATRIX.json`.

## 5. Proof grades, dependencies and next open problems

### 5.1 Grades

| Result | Grade | Dependency |
|---|---|---|
| Proposition 100.1 native involution certificate | P2/P5 finite, P4 identity | native structure constants; JUnit + Python |
| Lemma 100.2 nilpotent exclusion | P4 | adjoint identity and positive definiteness |
| Proposition 100.3 locus dimensions | P2/P5 | exact rank of native projections |
| Task100 exact finite energies | P2/P5 | native products; JUnit + Python |
| Theorem 100.4 uniform gap | P3/P4 | compactness of measures, continuity, Lemma 100.2 |
| Corollary 100.5 restricted CFS selection | P3/P4 | Task092/099 compactness/coercivity hypotheses plus the new closed fibre constraint |
| Theorem 101.1 odd parity | P4 | antisymmetry, characteristic not 2 |
| Actual A5/A6 ranks | P2/P5 | existing `semisimpleChiralIntersection`; JUnit + Python |
| Task102 rank table | P2/P5 finite | supplied A6 descriptor; JUnit + Python |

### 5.2 Dependency graph

```
native structure constants
  -> Proposition 100.1 (*-certificate)
  -> Lemma 100.2 (no self-adjoint nilpotent)
  -> Theorem 100.4 (positive restricted CFS gap)
  -> Corollary 100.5 (restricted CFS selection)

supplied A6 descriptor
  -> antisymmetric Q (rank-one minimal projection)
  -> Theorem 101.1 (odd parity)
  -> Corollary 101.2 (five-factor locked singularity)
  -> Task102 principal-subform table (all 63 subsets)
```

No arrow in this graph is a physical foundation map. The A6 descriptor is supplied data; the native involution is an operation on the carrier, not a selector of the carrier.

### 5.3 Next open problems

1. **Justify the self-adjoint restriction physically.** Derive it from a native dynamics, a positive native functional, or a boundary condition. A hard domain restriction is mathematically clean but not yet a physical selector.
2. **Compute \(m_+^{(D)}\) exactly and classify the minimisers on \(K_+\).** The value lies in \((0,4/3]\). Determine whether the embedded \(M_2(\mathbb C)\) Bloch measure is globally minimal or whether a lower full-Dixon configuration exists.
3. **Replace the hard restriction by an involution-sensitive penalty.** Study \(\lambda\|x-x^*\|^2\) or a constrained correlation and re-prove existence, coercivity and the gap. Check whether the penalty changes the base/fibre minimisers or only excludes the null circle.
4. **Extend the parity theorem beyond antisymmetric forms.** Determine which alternative intersection forms (symmetric, non-minimal-projection, multiplicity-resolved) avoid the odd-factor singularity, and whether any is natively selected.
5. **Reconcile the six-factor nondegenerate form with the five-factor locked singularity.** The parity theorem says the low-energy singularity cannot be removed by edge search on five factors. A physically justified change of the active factor count or of the locking pattern is required.
6. **All six physical paths remain open.** In particular: native real-form/module selector; physical CDT/CST/CFS spin/transport/Clifford/grading/two-endpoint/anomaly maps; a controlled nonpolynomial RG; local gauge-compatible encoding; derived metric/stress/entropy matching; native parity-odd boundary data; continuum limits.

## 6. Preserved negative controls and failures

- The Task099 full-128 centred nilpotent measure with zero fibre energy is **not** withdrawn. It is excluded only by the new restricted domain.
- The imaginary-octonion \(4/7\) bound is not transferred to the full Dixon carrier.
- No nonzero self-adjoint or anti-self-adjoint nilpotent exists; the finite grid is a control, not the proof.
- The five-factor A5 form remains singular; Task101 explains why and does not repair it.
- The six-factor A6 form remains nondegenerate with determinant \(1\); this does not make the low-energy five-factor form nondegenerate.
- The \(S\)-only and generic colour-preserving scalar sectors, the three-doublet \(\Omega^{1}\) dimension 12, the old23+new35 pairing, and the forbidden direct new24↔new35 mass are unchanged.
- No extra \(U(1)\) is removed by fiat; no SM charge, Higgs or generation data is inserted.
- The excluded oscillating-crystallisation branch swap is not investigated or restored.

## 7. Verification pointer

The focused Maven run `Task100HermitianSelectorExactTest`, `Task101OddFactorParityExactTest`, `Task102FactorSubsetParityExactTest` executes 19 tests with zero failures, errors or skips. The independent Python controls execute 14 tests (`test_task100_independent.py`) and 7 tests (`test_task102_independent.py`) with zero failures. The final full clean Maven run and the 631-entry source freeze are recorded in `TASK100_PLUS_VERIFICATION_SUMMARY.json` and `evidence/task100/`. The exact final test/suite totals, exit code and runtime are read from that record, not asserted here in advance.
