# CCDR Standard Model — Two-Tier Obstruction Investigation

Status: **Tier 1 exact and source-verified. Tier 2 represented as an exact associative subring. The full Tier-1-to-Tier-2 embedding is `FALSIFIED`, not merely unimplemented. The E3 associator quotient is trivial for the full algebra (quotient dimension zero). The regular representation is faithful as a Q-linear map but is not multiplicative. No Standard Model gauge, matter, Higgs or flavour content is derived from the Two-Tier construction.**

This report is the Section 4.4 investigation required by the master directive. It separates:

- `MATHEMATICALLY_VERIFIED` finite computations (with exact test evidence),
- `MATHEMATICALLY_DERIVED_FROM_CCDR` structural statements (proofs below),
- `SUPPLIED` or `RECONSTRUCTED` physical input,
- `FALSIFIED` claims,
- `UNRESOLVED` or `NOT_IMPLEMENTED` alternatives.

The physical conclusion is negative and is stated in §9.

---

## 1. Exact reconstruction of the Two-Tier algebra

### 1.1 Tier 1

Let

\[
B=\mathbb C\otimes_{\mathbb Q}\mathbb H(\mathbb Q)\otimes_{\mathbb Q}\mathbb O(\mathbb Q),
\qquad
A=B\rtimes \mathbb Z_2=B\oplus Bu.
\]

The carrier is implemented by `mathematics/numbers/RationalDixonZ2.java`:

- 64 `RationalComplex` coordinates, i.e. 128 rational coordinates;
- factor basis \(q_a\otimes o_b\), \(a=0,\dots,3\), \(b=0,\dots,7\);
- octonion basis \(1,i,j,k,l,il,jl,kl\);
- \(u^2=1\) and \(u b=\alpha(b)u\);
- \(\alpha(q\otimes h\otimes o)=q\otimes h\otimes(o_0+o_1i+o_2j+o_3k-o_4l-o_5il-o_6jl-o_7kl)\);
- multiplication
  \[
  (a+bu)(c+du)=\bigl(ac+b\,\alpha(d)\bigr)+\bigl(ad+b\,\alpha(c)\bigr)u.
  \]

Exact verified properties (`DixonZ2GradingTest`, `NativeDixonZ2AlgebraTest`):

- \(\alpha^2=\mathrm{id}\) and \(\alpha(xy)=\alpha(x)\alpha(y)\) on all \(64\times64\) complex basis pairs;
- the even/odd block decomposition is exhaustive and disjoint;
- products of homogeneous elements have degree sum modulo two;
- \(u^2=1\) and \(ux=\alpha(x)u\).

The algebra is nonassociative. The exact witness is

\[
[i,j,l]=(ij)l-i(jl)=2\,kl=2e_7\neq 0.
\]

### 1.2 Tier 2

The intended target is the twisted Hahn–Mal'cev–Neumann ring

\[
K((G;\sigma,\tau)),\qquad K=\mathbb H(\mathbb Q),\quad G=(\mathbb Z,+),\quad
\sigma(q)=iqi^{-1},\quad \tau\equiv 1.
\]

The Java carrier `RationalTwistedHahnSeries` is **not** the full HMN completion. It is the exact rational-function subring

\[
\mathbb H(\mathbb Q)(t)\subset \mathbb H(\mathbb Q)((\mathbb Z;\sigma,1)),
\]

represented by four central \(\mathbb Q(t)\)-coordinates \(a+bi+(c+di)X\), with \(t=i^{-1}X\) central and \(Xq=\sigma(q)X\). Arbitrary well-ordered series are not represented.

Exact verified properties (`TwistedHahnMalcevNeumannStructureTest`, `NativeTwistedHahnMalcevNeumannTest`):

- associativity on all sampled triples;
- \(\sigma\) is an involutive algebra automorphism;
- \(Xq=\sigma(q)X\);
- two-sided inverses;
- \(X^mX^n=X^{m+n}\) for \(m,n\in[-4,4]\) with \(\tau\equiv1\).

### 1.3 Rational basis convention

`TwoTierAlgebra` uses the 128-element rational basis:

- index \(2p\) is the real multiple of the \(p\)-th complex basis element;
- index \(2p+1\) is its imaginary multiple;
- \(p<32\) is the even crossed-product block, \(p\ge32\) is the odd block;
- therefore rational basis index \(q\ge64\) is odd.

All dimensions below are over \(\mathbb Q\). The complex dimensions are half the rational dimensions.

---

## 2. Associator analysis

### 2.1 Octonion associator span

`TwoTierAlgebra.octonionAssociatorSpanDimension()` computes the span of all \(8^3\) octonion associators by exact row reduction. The result is

\[
\dim_{\mathbb Q}[\mathbb O,\mathbb O,\mathbb O]=7.
\]

The span is the imaginary octonion subspace. The computation is exact (`TwoTierMultiplicationAlgebraTest.octonionAssociatorSpanIsSevenDimensional`).

### 2.2 Full associator span

Write an element of \(A\) as \(x=a+bu\) with \(a,b\in B\). The eight parity cases give, with \(a,c,e\in B\):

| Case | \(x\) | \(y\) | \(z\) | Associator |
|---|---|---|---|---|
| EEE | \(a\) | \(c\) | \(e\) | \([a,c,e]\) |
| EEO | \(a\) | \(c\) | \(eu\) | \([a,c,e]u\) |
| EOE | \(a\) | \(cu\) | \(e\) | \([a,c,\alpha(e)]u\) |
| EOO | \(a\) | \(cu\) | \(eu\) | \([a,c,\alpha(e)]\) |
| OEE | \(au\) | \(c\) | \(e\) | \([a,\alpha(c),\alpha(e)]u\) |
| OEO | \(au\) | \(c\) | \(eu\) | \([a,\alpha(c),\alpha(e)]\) |
| OOE | \(au\) | \(cu\) | \(e\) | \([a,\alpha(c),e]\) |
| OOO | \(au\) | \(cu\) | \(eu\) | \([a,\alpha(c),e]u\) |

Every entry is an element of \(B_{\mathrm{assoc}}=[B,B,B]\) in the even block or \(B_{\mathrm{assoc}}u\) in the odd block. Because \(B=\mathbb C\otimes\mathbb H\otimes\mathbb O\) is a tensor product with associative commuting factors \(\mathbb C\otimes\mathbb H\),

\[
[B,B,B]=\mathbb C\otimes\mathbb H\otimes[\mathbb O,\mathbb O,\mathbb O],
\]

so

\[
\dim_{\mathbb Q}B_{\mathrm{assoc}}=2\cdot 4\cdot 7=56,
\]

and

\[
\dim_{\mathbb Q}[A,A,A]=56+56=112.
\]

The computation `TwoTierAlgebra.getAssociatorSpanDimension()` constructs the explicit spanning set \(\mathbb C\otimes\mathbb H\otimes[\mathbb O,\mathbb O,\mathbb O]\) in both blocks and returns rank \(112\). The exact assertion is `TwoTierMultiplicationAlgebraTest.fullAssociatorSpanIsOneHundredTwelveDimensional`.

A caution established by the computation: **all eight parity patterns can be nonzero**. In particular `everyParityPatternCanProduceANonZeroAssociator` exhibits witnesses for EEE, EEO, EOE, EOO, OEE, OEO, OOE and OOO. There is no parity shortcut that removes the obstruction.

### 2.3 Consequence

The associator span has codimension \(128-112=16\). It is not zero, and it is not confined to a small corner of the algebra. The algebra is nonassociative in both crossed-product blocks.

---

## 3. Nucleus, centre and commutant

### 3.1 Octonion nucleus

`TwoTierAlgebra.octonionNucleusDimension()` solves the three nucleus identities by exact linear algebra on all \(8^3\) basis triples. The left, middle and right nuclei are each one-dimensional:

\[
N_l(\mathbb O)=N_m(\mathbb O)=N_r(\mathbb O)=N(\mathbb O)=\mathbb Q\cdot1.
\]

This is the standard fact that the nucleus of a division algebra is its centre, verified here by exact computation (`TwoTierMultiplicationAlgebraTest.octonionNucleusIsOneDimensional`).

### 3.2 Nucleus of \(B\)

For a tensor product with an associative factor, the nucleus is

\[
N(B)=N(\mathbb C\otimes\mathbb H\otimes\mathbb O)
=\mathbb C\otimes\mathbb H\otimes N(\mathbb O)
=\mathbb C\otimes\mathbb H\otimes\mathbb Q
\cong\mathbb C\otimes\mathbb H,
\]

of dimension \(2\cdot4=8\) over \(\mathbb Q\).

### 3.3 Nucleus of \(A\)

Let \(n=b+cu\in A\). The left nucleus identity with \(x,y\in B\) reads

\[
(nx)y-n(xy)=0.
\]

Using the crossed-product rules,

\[
(nx)y=\bigl((bx)y\bigr)+\bigl((c\alpha(x))\alpha(y)\bigr)u,
\qquad
n(xy)=b(xy)+c(\alpha(x)\alpha(y))u.
\]

The even part forces \(b\in N_l(B)=N(B)\); the odd part is automatically satisfied, so the left identity alone does not constrain \(c\). The middle identity with \(x,y\in B\),

\[
(xn)y-x(ny)=0,
\]

gives

\[
(xn)y=(xb)y+\bigl((xc)\alpha(y)\bigr)u,
\qquad
x(ny)=x(by)+\bigl(xc\,\alpha(y)\bigr)u.
\]

Its even part forces \(b\in N_m(B)=N(B)\), and its odd part gives \((xc)\alpha(y)=xc\,\alpha(y)\) for all \(x,c,y\in B\). Since \(\alpha\) is bijective, \(c\in N_m(B)=N(B)\). Hence

\[
N(A)\subseteq N(B)\oplus N(B)u,\qquad \dim_{\mathbb Q}N(A)\le 16.
\]

Conversely, the 16 rational basis elements of \(N(B)\oplus N(B)u\) satisfy all three nucleus identities against every basis pair. `TwoTierAlgebra.nucleusLowerBoundDimension()` checks this exactly and returns 16. Therefore

\[
\dim_{\mathbb Q}N(A)=16.
\]

### 3.4 Centre and commutant

The commutant is computed exactly, not merely bounded below. Starting from the
whole 128-dimensional space, the computation intersects the kernel of each
commutation map \(x\mapsto xe_j-e_jx\) for all 128 basis elements, using exact
rational nullspace computations. The result is

\[
\dim_{\mathbb Q}\operatorname{Com}(A)=2.
\]

The two scalar directions are the complex line \(\mathbb C\). For the centre, let
\(n=b+cu\). Commutation with even \(x\in B\) gives \(b\in Z(B)=\mathbb C\) and

\[
c\,\alpha(x)=x\,c\qquad\text{for all }x\in B. \tag{1}
\]

Commutation with odd \(d u\) gives, in its even part,

\[
c\,\alpha(d)=d\,\alpha(c)\qquad\text{for all }d\in B. \tag{2}
\]

Setting \(d=1\) in (2) gives \(c=\alpha(c)\). Then (1) with \(\alpha(x)=x\) says
that \(c\) commutes with the \(\alpha\)-fixed subalgebra
\(\mathbb C\otimes\mathbb H\otimes\operatorname{span}\{1,i,j,k\}\), whose centre
is \(\mathbb C\); hence \(c\in\mathbb C\). With \(c\in\mathbb C\), (1) reads
\(c(\alpha(x)-x)=0\) for all \(x\), and choosing \(x=l\) forces \(c=0\). Therefore

\[
Z(A)=Z(B)=\mathbb C,\qquad \dim_{\mathbb Q}Z(A)=2.
\]

The complex scalars are nuclear, so the centre agrees with the commutant on the
two-dimensional scalar line. `getCommutantDimension()` and `getCenterDimension()`
both return 2.

---

## 4. Multiplication algebra and regular representations

Let \(L_x(y)=xy\) and \(R_x(y)=yx\).

- \(L:A\to\operatorname{End}_{\mathbb Q}(A)\), \(x\mapsto L_x\) is injective because \(L_x(1)=x\). Its image has dimension 128 and its kernel is zero.
- \(R:A\to\operatorname{End}_{\mathbb Q}(A)\), \(x\mapsto R_x\) is injective for the same reason.
- If \(L_x=R_y\), then evaluating at 1 gives \(x=y\), so \(L_x=R_x\). This holds exactly when \(x\) commutes with every element of \(A\), i.e. when \(x\in Z(A)\). Thus
  \[
  L(A)\cap R(A)=Z(A),\qquad \dim_{\mathbb Q}(L(A)\cap R(A))=2.
  \]

Therefore the **linear span of the left and right multiplication operators** has dimension

\[
128+128-2=254.
\]

This is what `getGeneratorSpanDimension()` and the historical `getMultiplicationAlgebraDimension()` return. It is the span of the generators, not the composition-generated subalgebra. The composition-generated multiplication algebra is not computed in this audit; no dimension is claimed for it.

The regular representation is faithful as a Q-linear map but is **not** a multiplicative representation when the algebra is nonassociative. This is the E3 alternative: it preserves the vector space and the operators, not the product.

---

## 5. Embedding obstruction

### 5.1 Theorem

Let \(f:A\to B\) be an injective algebra homomorphism and let \(B\) be associative. Then for all \(a,b,c\in A\),

\[
f((ab)c)=f(a)f(b)f(c)=f(a(bc)).
\]

Injectivity gives \((ab)c=a(bc)\). Hence \(A\) is associative. \(\square\)

### 5.2 Corollary for the Two-Tier algebra

\(A\) is not associative: \([i,j,l]=2kl\neq0\). Therefore there is **no injective multiplicative map** from \(A\) into the associative Tier 2 ring. The full embedding is

\[
\boxed{\text{FALSIFIED}}.
\]

This is a mathematical obstruction, not a missing implementation. No amount of additional series, completions or basis choices can remove it while preserving injectivity and multiplicativity.

### 5.3 What survives

1. **Quaternion-slice inclusion.** \(\mathbb H(\mathbb Q)\hookrightarrow A\) and \(\mathbb H(\mathbb Q)\hookrightarrow B\) are exact. The round trip is tested. This slice does not carry the octonion directions \(l,il,jl,kl\) or the odd crossed-product block.
2. **Regular representation.** \(L:A\to\operatorname{End}_{\mathbb Q}(A)\) is faithful Q-linear, kernel zero, image 128. It is not multiplicative.
3. **Non-faithful maps.** The bridge in `TwoTierBridge` is defined only on the complex scalar slice and rejects non-scalar Dixon coordinates. It is not a full embedding and is tested as a restricted map (`TwoTierBridgeTest`).
4. **Quotients.** See §6.

---

## 6. Associative envelopes and the E3 quotient

### 6.1 The associator ideal is the whole algebra

Let \(\operatorname{Ass}(A)\) be the two-sided ideal generated by all associators. `TwoTierAlgebra.getAssociatorIdealDimension()` starts from the exact witness \([i,j,l]\) and closes under left and right multiplication by the 128 basis elements, using incremental exact row reduction. The result is

\[
\dim_{\mathbb Q}\operatorname{Ass}(A)=128.
\]

Hence

\[
\operatorname{Ass}(A)=A,\qquad A/\operatorname{Ass}(A)=0.
\]

The E3 quotient is therefore **zero** for the full Two-Tier algebra. This is stronger than the earlier octonion-only statement: the crossed product does not produce a nontrivial associative quotient either. The computation is `TwoTierMultiplicationAlgebraTest.associatorIdealIsTheWholeAlgebraAndTheE3QuotientIsZero`.

### 6.2 Universal associative envelope

The universal associative envelope \(U(A)\) of a nonassociative algebra is the quotient of the tensor algebra by the two-sided ideal generated by \(xy-\{x,y\}\) for \(x,y\in A\). The canonical map \(\iota:A\to U(A)\) has kernel containing \(\operatorname{Ass}(A)\). Since \(\operatorname{Ass}(A)=A\), the canonical map is zero:

\[
\iota=0.
\]

Thus the universal associative envelope gives no useful faithful image of \(A\). This is a standard consequence of the associator-ideal computation; it is recorded here as `MATHEMATICALLY_DERIVED_FROM_CCDR`, not as a new physical result.

### 6.3 Non-faithful representations

A non-faithful representation can exist, but it necessarily identifies elements whose difference lies in a nonzero kernel. It does not establish an embedding and does not by itself produce a gauge group. No such representation is used to claim a Standard Model derivation.

---

## 7. Crossed product and twisted series audit

| Property | Tier 1 \(A\) | Tier 2 represented subring |
|---|---|---|
| Carrier | \(B\oplus Bu\), 128 rational coordinates | \(\mathbb H(\mathbb Q)(t)\), four \(\mathbb Q(t)\)-coordinates |
| Associative | No; \([i,j,l]=2kl\neq0\) | Yes on tested samples |
| \(u^2=1\) | Yes | Not applicable |
| \(u b=\alpha(b)u\) | Yes | Not applicable |
| \(\alpha^2=1\), \(\alpha\) automorphism | Yes, all 64×64 complex basis pairs | Not applicable |
| Z2 grading | Block parity, exact | Not applicable |
| Full embedding \(A\to\) Tier 2 | `FALSIFIED` | — |
| Quaternion slice | Embeds | Embeds, round trip exact |
| Octonion / odd directions | Not embeddable | Not represented |
| Gauge derivation | Raw commutator closed (dim 63) but Jacobi fails | No commutator construction registered |

The crossed product itself is a genuine algebra and is exactly implemented. The failure is specifically the multiplicative embedding into an associative target.

---

## 8. Derivation algebra of the crossed product

The derivation algebra is computed exactly by solving the linear Leibniz equations (`TwoTierDerivationAlgebra`).

| Algebra | Dimension over Q | Interpretation |
|---|---|---|
| \(\operatorname{Der}(\mathbb O)\) | 14 | compact \(g_2\) |
| \(\operatorname{Der}(\mathbb H)\) | 3 | \(su(2)\) |
| \(D=\mathbb O\rtimes\mathbb Z_2\) | 7 | exact computation |
| \(D\), derivations annihilating \(u\) | 7 | every derivation annihilates \(u\) |
| \(D\), grading-preserving | 6 | — |
| \(D\), grading-reversing | 1 | — |
| Factor-wise derivations of \(A\) | \(3+7=10\) | \(\operatorname{Der}(\mathbb H)\oplus\operatorname{Der}(D)\) |

The colour stabilizer of a unit imaginary octonion has dimension 8 (`OctonionDerivationAlgebra`). Every derivation of \(D\) annihilates \(u\), so restriction to the even block \(\mathbb O\) is injective and gives a 7-dimensional image inside \(\operatorname{Der}(\mathbb O)\). The colour stabilizer has dimension 8, so it cannot be contained in that image. The natural colour action therefore does not extend to the crossed product by fixing \(u\). The factor-wise derivation algebra has dimension 10, not the 12-dimensional Standard Model gauge algebra.

The full \(\operatorname{Der}(A)\) is not computed here. Mixed derivations that act simultaneously on the associative \(\mathbb C\otimes\mathbb H\) factor and on \(D\) are not excluded. No claim is made that the factor-wise algebra is all of \(\operatorname{Der}(A)\).

---

## 9. Comparative decision matrix

| Alternative | Mathematical status | Evidence | Physical usefulness |
|---|---|---|---|
| **E1** Full faithful embedding into an associative algebra | `FALSIFIED` | \([i,j,l]=2kl\neq0\); injective multiplicative maps preserve associativity | None |
| **E2** Non-faithful quotient | Trivial: quotient by the associator ideal is zero | Associator ideal = whole algebra, dimension 128 | None for the full algebra |
| **E3** Regular representation \(L,R\) | Valid faithful Q-linear representation; not multiplicative | Kernel 0, image 128, generator span 254 | Limited: operators, no product, no gauge derivation |
| **E4** Multiplication / derivation algebra | Exact finite invariants: generator span 254, \(\operatorname{Der}(D)=7\), factor-wise 10 | `TwoTierDerivationAlgebraTest`, `TwoTierMultiplicationAlgebraTest` | Partial: colour \(su(3)\) does not extend; no SM gauge algebra |
| **E5** Nonassociative bimodules | `NOT_IMPLEMENTED` | — | Unknown; not used as a claim |

The strongest mathematically valid alternatives are E3 and E4. Neither produces the Standard Model gauge group, matter content, hypercharges, Higgs parameters or flavour data.

---

## 10. Conclusion

1. The full Two-Tier embedding is **`FALSIFIED`** by the exact associator \([i,j,l]=2kl\).
2. The associator span of the full algebra is **112**; the octonion associator span is **7**.
3. The nucleus has dimension **16**; the centre and commutant have dimension **2**.
4. The span of left and right multiplication operators has dimension **254**.
5. The associator ideal is the whole algebra; the E3 quotient is **zero**.
6. The crossed-product derivation algebra has dimension **7**; the factor-wise derivation algebra has dimension **10**, not 12.
7. Every derivation of \(D\) annihilates \(u\), so restriction to \(\mathbb O\) gives a 7-dimensional image in \(\operatorname{Der}(\mathbb O)\). The colour \(su(3)\) stabilizer has dimension 8 and cannot lie in that image, so the natural colour action does not extend to the crossed product by fixing \(u\).
8. No Standard Model gauge, matter, Higgs or flavour content is derived from the Two-Tier construction. The full multiplicative embedding is `FALSIFIED`; all three Two-Tier paths exist only as finite toy bridges (`FINITE_TOY_ONLY`).

---

## 11. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierMultiplicationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierEmbeddingObstructionTest
mvn -f groupimp/pom.xml -q test -Dtest=TwistedHahnMalcevNeumannStructureTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierBridgeTest
mvn -f groupimp/pom.xml -q test -Dtest=OctonionDerivationAlgebraTest
```

Full authoritative verification is recorded in `CCDR_SM_BLOCKER_RESOLUTION_REPORT.md`.
