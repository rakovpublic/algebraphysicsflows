# CCDR Full Two-Tier Derivation Algebra

Status: **`MATHEMATICALLY_VERIFIED` (finite, exact).** The full derivation
algebra of the 128-dimensional Two-Tier Hybrid Algebra has dimension **26** over
\(\mathbb Q\), not the factor-wise 10. It contains **16 mixed derivations**. Its
Lie structure is computed exactly. The inherited octonion \(su(3)\) stabilizer
extends only three-dimensionally. The derived algebra is semisimple of dimension
24, but it is a direct sum of four 6-dimensional ideals, not eight
rational copies of \(\mathfrak{sl}_2\). Each 6-dimensional ideal is a form of
\(\mathfrak{sl}_2\) over the quadratic field
\(\mathbb Q[t]/(t^2-6t+10)\). No non-zero \(\mathfrak{su}(3)\) embeds in the
derived algebra: abstract \(\mathfrak{su}(3)\) is `FALSIFIED`. A compact
\(\mathfrak{su}(2)\) and a split \(\mathfrak{sl}(2,\mathbb R)\) both embed and
are distinguished by Killing inertia. Consequently the full Standard Model
gauge algebra is absent from this derivation algebra (`FALSIFIED` for this
construction); no statement is made about unrelated constructions.

This report does not reopen the falsified full associative embedding and does not
import Standard Model structure. The algebra is the same finite carrier already
used by the programme.

---

## 1. Question

The earlier exact computation (`TwoTierDerivationAlgebra`) established

\[
\dim \operatorname{Der}(\mathbb O)=14,\qquad
\dim \operatorname{Der}(\mathbb H)=3,\qquad
\dim \operatorname{Der}(\mathbb O\rtimes \mathbb Z_2)=7,
\]

and therefore a **factor-wise** subalgebra of dimension \(3+7=10\) acting on
\(\mathbb H\) and on the crossed product. It explicitly did not exclude mixed
derivations. The post-obstruction question is:

> Compute the whole \(\operatorname{Der}(A)\) of the 128-dimensional algebra
> \(A=\mathbb C\otimes\mathbb H\otimes(\mathbb O\rtimes\mathbb Z_2)\), determine
> its Lie structure, and test whether it supports a commuting gauge algebra.

---

## 2. Carrier and conventions

Let

\[
D=\mathbb O\rtimes\mathbb Z_2,\qquad B=\mathbb H\otimes D,\qquad
A=\mathbb C\otimes B,
\]

with \(\mathbb C=\mathbb Q(i)\). Over \(\mathbb Q\),

\[
\dim_{\mathbb Q}D=16,\qquad \dim_{\mathbb Q}B=64,\qquad
\dim_{\mathbb Q}A=128.
\]

The multiplication table is the exact monomial table of
`TwoTierAlgebra`: for rational basis indices \(p,q\),

\[
e_p e_q = \varepsilon(p,q)\, e_{\pi(p,q)},\qquad \varepsilon(p,q)\in\{\pm1\}.
\]

The crossed-product convention is \(u^2=1\), \(u o=\alpha(o)u\), where
\(\alpha\) fixes \(o_1,o_2,o_3\) and negates \(o_4,o_5,o_6,o_7\). The
distinguished unit imaginary octonion is \(l=o_4\).

The rational basis is ordered so that \(e_{2p}\) is the \(p\)-th element of the
\(64\)-element \(B\)-basis and \(e_{2p+1}=i e_{2p}\). Thus
\(A=B\oplus iB\) as a \(\mathbb Q\)-vector space.

---

## 3. Reduction from \(A\) to \(B\)

### Lemma 3.1 (derivations annihilate the complex unit)

Every derivation \(D\) of \(A\) satisfies \(D(i)=0\).

*Proof.* Since \(i\) is central, \(i^2=-1\), and \(i\) is a unit
(\(i\cdot(-i)=1\)),

\[
0=D(-1)=D(i^2)=D(i)i+iD(i)=2iD(i).
\]

Left multiplication by \(-i\) gives \(D(i)=0\). \(\square\)

### Corollary 3.2 (every derivation is \(\mathbb C\)-linear)

For every \(x\in A\),

\[
D(ix)=D(i)x+iD(x)=iD(x).
\]

Hence \(D\) is \(\mathbb C\)-linear. \(\square\)

### Corollary 3.3 (doubling)

Restriction to \(B\subset A\) is an isomorphism of \(\mathbb Q\)-vector spaces

\[
\operatorname{Der}_{\mathbb Q}(A)\;\cong\;\mathbb C\otimes_{\mathbb Q}
\operatorname{Der}_{\mathbb Q}(B),
\]

where a \(B\)-derivation \(d\) gives the two \(A\)-derivations

\[
d_1(c\otimes b)=c\otimes d(b),\qquad
d_i(c\otimes b)=ic\otimes d(b).
\]

Therefore

\[
\dim_{\mathbb Q}\operatorname{Der}(A)
=2\,\dim_{\mathbb Q}\operatorname{Der}(B).
\]

This is an exact reduction, not an approximation. The two copies are
\(\mathbb Q\)-linearly independent because one preserves the real part \(B\) and
the other maps it to \(iB\). \(\square\)

---

## 4. Exact computation of \(\operatorname{Der}(B)\)

### 4.1 Generator/relation presentation

\(B=\mathbb H\otimes D\) is generated as a \(\mathbb Q\)-algebra by eleven
elements

\[
h_i,h_j,h_k,\ o_1,\dots,o_7,\ u.
\]

A derivation is determined by the images of these generators. The defining
relations are binary:

| Relation family | Count |
|---|---:|
| quaternion relations \(h_i^2=h_j^2=h_k^2=-1\), \(h_ih_j=h_k\), \(h_jh_k=h_i\), \(h_kh_i=h_j\) | 6 |
| octonion multiplication table \(o_ao_b=\pm o_c\) or \(\pm1\) | 49 |
| \(u^2=1\) | 1 |
| \(u o_a=\alpha(o_a)u\) | 7 |
| \(h\) commutes with \(o_a\) | 21 |
| \(h\) commutes with \(u\) | 3 |
| **total** | **87** |

Applying \(D\) to each relation and expanding by the Leibniz rule gives a linear
system in the \(11\cdot 64=704\) unknown components of
\(D(h_i),D(h_j),D(h_k),D(o_1),\dots,D(o_7),D(u)\). There are
\(87\cdot 64=5568\) scalar equations.

### 4.2 Exact rank and nullity

The system has integer coefficients. A modular elimination at the prime
\(p=1000003\) gives rank \(691\), hence nullity \(704-691=13\). The Java
implementation selects the \(691\) independent rows, computes the nullspace of
that subsystem **exactly over \(\mathbb Q\)**, and then verifies every one of
the resulting rational vectors against **all** \(5568\) rows. The verification
passes. Therefore

\[
\dim_{\mathbb Q}\operatorname{Der}(B)=13.
\]

The upper bound follows from rank\(_{\mathbb Q}\ge\) rank\(_{\mathbb F_p}=691\);
the lower bound is the explicit thirteen-dimensional rational nullspace. Both
bounds are exact.

The same system can be written directly on the 128-dimensional algebra \(A\):
\(12\) generators, \(99\) relations, \(1536\) unknowns, \(12672\) equations,
rank \(1510\), nullity \(26\). That direct computation agrees with the doubling
theorem.

### 4.3 Basis

The exact nullspace supplies thirteen \(64\times64\) rational matrices, each
checked to satisfy the Leibniz rule on all \(64^2\) basis products. The
factor-wise ten are the images of \(\operatorname{Der}(\mathbb H)\) and
\(\operatorname{Der}(D)\); the remaining three are mixed derivations that act
simultaneously on the quaternion factor and the crossed product. The three
mixed derivations are the new content of the full computation.

---

## 5. The full derivation algebra

By Corollary 3.3,

\[
\boxed{\dim_{\mathbb Q}\operatorname{Der}(A)=2\cdot 13=26.}
\]

The factor-wise subalgebra is

\[
\operatorname{Der}(\mathbb H)\oplus\operatorname{Der}(D)
\quad\text{of dimension }3+7=10.
\]

Hence the mixed part has dimension

\[
26-10=\boxed{16}.
\]

Explicitly, inside \(\mathbb C\otimes\operatorname{Der}(B)\):

\[
1\otimes\bigl(\operatorname{Der}(\mathbb H)\oplus\operatorname{Der}(D)\bigr)
\;\cong\;10,
\]

\[
i\otimes\operatorname{Der}(B)\;\cong\;13,\qquad
1\otimes(\text{the three mixed }B\text{-derivations})\;\cong\;3,
\]

and \(10+13+3=26\). The naive factor-wise count is therefore not the whole
algebra; the sixteen mixed directions are genuine.

---

## 6. Lie structure

The commutator of two derivations is again a derivation. The exact structure
constants of the 26-dimensional basis were computed by solving the trace-form
Gram system. The following invariants are exact over \(\mathbb Q\):

| Invariant | Value |
|---|---:|
| \(\dim\operatorname{Der}(A)\) | 26 |
| factor-wise subalgebra | 10 |
| mixed derivations | 16 |
| bracket closure | yes |
| Jacobi identity | yes |
| centre | 2 |
| derived algebra | 24 |
| Killing form rank | 24 (computed from the structure constants) |
| trace form \(\langle X,Y\rangle=\operatorname{tr}(X^TY)\) | non-degenerate (rank 26) |
| derivations annihilating \(u\) | 26 |
| grading-preserving | 18 |
| grading-reversing | 8 |

The centre is two-dimensional, corresponding to the two \(\mathbb Q\)-directions
of \(\mathbb C\) times the one-dimensional centre of \(\operatorname{Der}(B)\).
The derived algebra is 24-dimensional.

The trace-form rank and the Killing-form rank are computed by the Java
implementation.  The complex semisimple decomposition of
\(\operatorname{Der}(A)\otimes\mathbb C\) is **not** computed, and no summand
decomposition is claimed here.

---

## 7. The \(u\)-annihilation and the grading

Every one of the 26 derivations annihilates the \(\mathbb Z_2\) generator \(u\):

\[
\dim\{D\in\operatorname{Der}(A):D(u)=0\}=26.
\]

The crossed-product grading splits the algebra into even and odd blocks
(\(B\) and \(uB\)). The derivations split as

\[
18\ \text{preserving}+8\ \text{reversing}=26.
\]

This is the doubling of the \(B\)-result \(9+4=13\).

---

## 8. Restriction to the octonion factor and colour

The octonion factor \(\mathbb O\) sits in \(B\subset A\) on the rational
coordinates \(e_0,e_2,\dots,e_{14}\). A derivation is **octonion-preserving**
when it maps \(\mathbb O\) into itself.

| Invariant | Value |
|---|---:|
| octonion-preserving derivations | 12 |
| kernel of restriction to \(\mathbb O\) | 6 |
| image of restriction inside \(\operatorname{Der}(\mathbb O)\) | 6 |

The image is a six-dimensional subspace of the fourteen-dimensional
\(\operatorname{Der}(\mathbb O)=g_2\). The colour stabilizer is the
eight-dimensional compact \(su(3)\subset g_2\) fixing \(l=o_4\). Its
intersection with the restriction image has dimension

\[
\boxed{3}.
\]

Since the full image has dimension six, it cannot contain the eight-dimensional
colour stabilizer at all; the intersection computation records how much of the
specific inherited stabilizer survives. Therefore:

- the colour \(su(3)\) **inherited from \(\operatorname{Der}(\mathbb O)\)** does
  not extend to \(\operatorname{Der}(A)\);
- only a three-dimensional subspace of that specific stabilizer survives;
- consequently the inherited colour directions cannot supply the \(su(3)\)
  factor of an \(su(3)\oplus su(2)\oplus u(1)\) gauge algebra.

This is a negative result for the inherited colour stabilizer.  The global
question — whether **any** abstract \(\mathfrak{su}(3)\) embeds in
\(\operatorname{Der}(A)\), not only the inherited one — is settled in Section
8b below, and the answer is also negative, by an exact structural obstruction.

---

## 8b. Classification of abstract \(\mathfrak{su}(3)\) subalgebras

The class `TwoTierGaugeEmbeddingAnalysis` works directly with the exact
structure constants \(f_{ab}{}^{e}\) of the 26-dimensional algebra
\(g=\operatorname{Der}(A)\) and establishes the following, all exact over
\(\mathbb Q\).

**Reductive splitting.** The centre \(Z\) has dimension 2, the derived algebra
\(s=[g,g]\) has dimension 24, and \(Z\cap s=0\), so

\[
g=Z\oplus s,\qquad \dim s=24 .
\]

The Killing form of \(g\) has rank 24, so its radical is exactly \(Z\) and the
restriction of the Killing form to \(s\) is non-degenerate.  By Cartan's
criterion \(s\) is **semisimple**.

**Ideals, not eight rational lines.** The space of invariant symmetric bilinear
forms on \(s\) has dimension \(m=8\). That dimension is not, by itself, the
number of rational simple ideals. A generic centroid element \(z=K^{-1}B\) has
no rational eigenvalue. Its cyclic minimal polynomial is

\[
t^6-34t^5+546t^4-4768t^3+24128t^2-60288t+74880
=(t^2-4t+8)(t^2-12t+72)(t^2-18t+130),
\]

with each quadratic irreducible over \(\mathbb Q\). The kernels of these factors
are ideals of dimensions \(6\), \(6\) and \(12\). A square-free factor of degree
8 in a degree-24 characteristic polynomial does not mean eight rational
eigenspaces of dimension 3, and it does not prove

\[
s\otimes\overline{\mathbb Q}\cong\mathfrak{sl}_2(\mathbb C)^8.
\]

That isomorphism is withdrawn. The rank of \(s\) is still 8.

**The 12-dimensional block splits exactly.** The 12-dimensional kernel has a
four-dimensional centroid, and that centroid is not a field. Exact rational
centroid idempotents \(e\) and \(1-e\) exist; their images are ideals of
dimension 6, and the block is their direct sum. Repeating the exact
centroid-idempotent split and the ideal checks gives

\[
s=I_1\oplus I_2\oplus I_3\oplus I_4,\qquad \dim_{\mathbb Q} I_j=6 .
\]

The four summands are independent, pairwise commuting ideals that span \(s\).
Each \(I_j\) is semisimple, has trivial centre, and has Killing form of rank 6.
Its centroid is two-dimensional. For each \(I_j\) the audit exhibits a centroid
element whose minimal polynomial is the irreducible quadratic
\(t^2-6t+10\), of degree equal to the centroid dimension; hence the centroid is
the field \(\mathbb Q(i)\cong\mathbb Q[t]/(t^2-6t+10)\), and \(I_j\) is simple.
The field is three-dimensional over its centroid, so \(I_j\) is a form of
\(\mathfrak{sl}_2\). Its complexification is
\(\mathfrak{sl}_2(\mathbb C)\oplus\mathfrak{sl}_2(\mathbb C)\): the quadratic
centroid complexifies to \(\mathbb C\times\mathbb C\).

A union of two of these 6-dimensional summands is the 12-dimensional block
considered above. Its centroid is
\(\mathbb Q(i)\times\mathbb Q(i)\), not a field. It contains the non-trivial
idempotents \(e\) and \(1-e\). A generic centroid element has minimal polynomial

\[
t^4-20t^3+168t^2-584t+740=(t^2-6t+10)(t^2-14t+74),
\]

which is reducible. The claim that this 12-dimensional ideal is a form of
\(\mathfrak{sl}_2\) over a degree-four field is therefore false and is
withdrawn. The 12-dimensional block is not simple over \(\mathbb Q\).

**Non-compactness.** The Killing form of \(s\) is indefinite (nullity 0), so
\(s\) is a non-compact real form. It is not the compact algebra
\(\mathfrak{su}(3)\oplus\mathfrak{su}(2)\oplus\mathfrak u(1)\).

**The \(\mathfrak{su}(3)\) question.** Let
\(\varphi\colon\mathfrak{su}(3)\to s\) be a Lie algebra homomorphism.
\(\mathfrak{su}(3)\) is simple of dimension 8. Since
\(s=I_1\oplus\cdots\oplus I_4\) and each \(I_j\) has dimension \(6<8\), the
component \(\varphi_j\colon\mathfrak{su}(3)\to I_j\) is either zero or
injective; injectivity is impossible by dimension. Hence every component is
zero and \(\varphi=0\). No non-zero abstract \(\mathfrak{su}(3)\) embeds in
\(s\). The same holds in \(g=Z\oplus s\): a homomorphism into the abelian centre
is zero on \([\mathfrak{su}(3),\mathfrak{su}(3)]=\mathfrak{su}(3)\). The status
`FALSIFIED` is therefore an exact structural obstruction, not a failed search.
The inherited octonion stabilizer remains a separate, already falsified
extension.

**\(\mathfrak{su}(2)\) and \(\mathfrak u(1)\).** A compact \(\mathfrak{su}(2)\)
is exhibited by three generators whose Killing form has inertia \((0,3,0)\).
A split \(\mathfrak{sl}(2,\mathbb R)\) is exhibited separately, with inertia
\((2,1,0)\). The implementation no longer accepts the split inertia as a
compact real form. The two-dimensional centre supplies a central direction.
Neither is identified with electroweak \(\mathfrak{su}(2)\) or physical
hypercharge. Because no \(\mathfrak{su}(3)\) factor is present, the full
commuting Standard Model gauge algebra does not arise in this derivation algebra
(`FALSIFIED` for this construction); no statement is made about unrelated
constructions.

---

## 9. What is and is not claimed

**Established exactly:**

- \(\dim_{\mathbb Q}\operatorname{Der}(A)=26\);
- factor-wise \(10\), mixed \(16\);
- every derivation annihilates \(u\);
- grading split \(18+8\);
- centre \(2\), derived \(24\), Jacobi holds;
- octonion-preserving \(12\), restriction image \(6\), kernel \(6\);
- colour extension dimension \(3\), so the inherited colour \(su(3)\) does not
  extend to \(\operatorname{Der}(A)\);
- \(g=Z\oplus s\) with \(s\) semisimple of dimension 24, indefinite Killing form
  of nullity 0, and rank 8;
- \(s\) is the direct sum of four ideals of dimension \(6\), each a form of
  \(\mathfrak{sl}_2\) over a quadratic centroid field; the earlier reading of a
  single degree-four field on a 12-dimensional ideal is false;
- the reading \(s\otimes\overline{\mathbb Q}\cong\mathfrak{sl}_2(\mathbb C)^8\)
  is withdrawn;
- abstract \(\mathfrak{su}(3)\) is `FALSIFIED` by the exact ideal decomposition;
- a compact \(\mathfrak{su}(2)\) and a split \(\mathfrak{sl}(2,\mathbb R)\) both
  embed, and the centre supplies a central direction that is not hypercharge.

**Not established and not claimed:**

- the compact \(\mathfrak{su}(2)\) is **not** identified with the electroweak
  factor, and the central \(\mathfrak u(1)\) is **not** identified with the
  physical hypercharge; no charge normalization is derived;
- no Standard Model gauge group, matter content, hypercharges, Higgs sector,
  Yukawa couplings, mixing angles, generation count or continuum dynamics;
- no physical derivation from the 26-dimensional algebra;
- no promotion of the finite result to a continuum field theory;
- no reopening of the falsified full associative embedding.

The correct classification is:

\[
\text{derivation algebra result}:\ \texttt{MATHEMATICALLY\_DERIVED\_FROM\_CCDR},
\qquad
\text{abstract } \mathfrak{su}(3):\ \texttt{FALSIFIED},
\qquad
\text{full gauge emergence from } g:\ \texttt{FALSIFIED}.
\]

The last entry is scoped to the algebra \(g=\operatorname{Der}(A)\). It is not a
claim that no other CCDR carrier can ever produce a colour factor.

---

## 10. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=FullTwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierGaugeEmbeddingAnalysisTest
```

Expected: 15 tests and 9 tests respectively, 0 failures, 0 errors, 0 skipped.
`FullTwoTierDerivationAlgebra` builds the exact rational nullspace and the Lie
structure; its test checks the dimension, the factor-wise/mixed split,
\(u\)-annihilation, the grading, the centre and derived algebra, Jacobi, the
Leibniz rule for every basis matrix, the octonion restriction, the
colour-extension failure, the structured statuses, and the structure-constant
antisymmetry.  `TwoTierGaugeEmbeddingAnalysis` classifies the abstract
subalgebra question; its test verifies the reductive splitting, the four
6-dimensional rational ideals, the non-compact Killing form, the explicit
compact \(\mathfrak{su}(2)\), the exact centroid field certificate for each
ideal, the non-field centroid of the 12-dimensional union, and the
\(\mathfrak{su}(3)\) obstruction.

The implementations are
`groupimp/src/main/java/mathematics/numbers/FullTwoTierDerivationAlgebra.java`
and
`groupimp/src/main/java/mathematics/numbers/TwoTierGaugeEmbeddingAnalysis.java`;
the tests are
`groupimp/src/test/java/mathematics/numbers/FullTwoTierDerivationAlgebraTest.java`
and
`groupimp/src/test/java/mathematics/numbers/TwoTierGaugeEmbeddingAnalysisTest.java`.
