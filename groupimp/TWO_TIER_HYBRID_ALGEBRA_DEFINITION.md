# Two-Tier Hybrid Algebra — Definition and Establish Status

Status: **Tier 1 implemented and source-verified. Tier 2 implemented as a rational-function subring. The proposed full embedding is FALSIFIED. The E3 associator quotient is implemented and verified on finite examples, but it is not faithful.**

This document defines the two objects precisely, maps them to actual Java source, and records the mathematical obstruction. It is not a substitute for the implementation or tests cited.

## 1. Tier 1 — the nonassociative crossed product

Definition:

\[
A_1=\bigl(\mathbb C\otimes_{\mathbb Q}\mathbb H(\mathbb Q)\otimes_{\mathbb Q}\mathbb O(\mathbb Q)\bigr)\rtimes\mathbb Z_2 .
\]

Implementation: `groupimp/src/main/java/mathematics/numbers/RationalDixonZ2.java`, exposed through
`algebra/concrete/RationalDixonZ2Algebra.java`.

- Coordinates: two blocks of 32 `RationalComplex` values, i.e. 64 coordinates over \(\mathbb Q(i)\) and 128 over \(\mathbb Q\).
- Factor basis: \(q_a\otimes o_b\) with \(a=0,\dots,3\), \(b=0,\dots,7\); the octonion basis is \(1,i,j,k,l,il,jl,kl\).
- The generator \(u\) satisfies \(u^2=1\) and \(u a=\alpha(a)u\).
- The \(C_2\) action is
  \[
  \alpha(q\otimes o)=q\otimes(o_0+o_1i+o_2j+o_3k-o_4l-o_5il-o_6jl-o_7kl).
  \]
- Multiplication:
  \[
  (a+bu)(c+du)=(ac+b\,\alpha(d))+(ad+b\,\alpha(c))u.
  \]

Evidence (`EXACT_IDENTITY_VERIFIED` on all basis pairs):

- `DixonZ2GradingTest`: the even/odd block decomposition is exhaustive and disjoint; products of homogeneous elements have degree sum mod 2.
- `DixonZ2GradingTest`: \(\alpha^2=\mathrm{id}\) and \(\alpha(xy)=\alpha(x)\alpha(y)\) for all 64 basis pairs.
- `NativeDixonZ2AlgebraTest`: \(u^2=1\), \(u x=\alpha(x)u\), and \(\alpha^2=\mathrm{id}\).
- `RationalDixonZ2Algebra` explicitly states that the carrier is nonassociative and makes no division-algebra claim.

\(A_1\) is nonassociative. Exact witness (`TwoTierEmbeddingObstructionTest`):

\[
[i,j,l]=(ij)l-i(jl)=2\,KL\neq 0 .
\]

## 2. Tier 2 — the twisted Hahn–Mal'cev–Neumann construction

Full target:

\[
K((G;\sigma,\tau)),\qquad K=\mathbb H(\mathbb Q),\quad G=(\mathbb Z,+),\quad \sigma(q)=i\,q\,i^{-1},\quad \tau\equiv 1 .
\]

Implementation: `mathematics/numbers/RationalTwistedHahnSeries.java`, exposed through
`algebra/concrete/RationalTwistedHahnMalcevNeumannAlgebra.java`.

**Important scope limitation.** The Java carrier is not the full HMN completion. It is the exact rational-function subring

\[
\mathbb H(\mathbb Q)(t)\subset \mathbb H(\mathbb Q)((\mathbb Z;\sigma,1)),
\]

represented by four central \(\mathbb Q(t)\)-coordinates \(a+bi+(c+di)X\), with \(t=i^{-1}X\) central and \(Xq=\sigma(q)X\). Arbitrary well-ordered series are not represented.

Evidence (`EXACT_IDENTITY_VERIFIED` on exact samples; `ACTION_006`):

- `TwistedHahnMalcevNeumannStructureTest`: multiplication is associative on all \(6^3\) sampled triples.
- \(\sigma\) is an involutive algebra automorphism; \(Xq=\sigma(q)X\); two-sided inverses hold.
- \(X^mX^n=X^{m+n}\) for \(m,n\in[-4,4]\) with \(\tau\equiv1\).
- `NativeTwistedHahnMalcevNeumannTest`: exact group law, valuation, leading coefficient, and scalar/quaternion/Dixon-slice round trips.

## 3. The proposed embedding and its obstruction

Proposed claim investigated: \(A_1\) embeds as a multiplicative algebra into the associative Tier 2.

**Theorem (obstruction).** Let \(f:A\to B\) be an injective algebra homomorphism and let \(B\) be associative. Then \(A\) is associative.

Proof. For all \(a,b,c\in A\),

\[
f((ab)c)=f(a)f(b)f(c)=f(a(bc)).
\]

Injectivity gives \((ab)c=a(bc)\). \(\square\)

**Corollary.** No injective multiplicative map exists from \(A_1\) to the associative Tier 2, because \(A_1\) has the nonzero associator \([i,j,l]=2KL\).

Therefore the full two-tier embedding is **FALSIFIED**, not merely unimplemented. The registered partial maps are consistent with this: `embed-octonion` is marked partial, and `fromOctonion(L)`, `fromOctonion(IL)`, `fromDixonZ2(U)` all throw `MathFailure` (`TwistedHahnMalcevNeumannStructureTest`).

## 4. What is genuinely available instead

Distinct constructions, not equivalent to the falsified embedding:

1. **Restricted associative subalgebra embedding.** The quaternion slice \(\mathbb H(\mathbb Q)\) embeds in Tier 2. This is implemented and tested (`embed-quaternion`, round trip exact). It does not carry the octonion directions \(l,il,jl,kl\) or the odd crossed-product block.
2. **Regular representation on a module.** `RationalDixonZ2.leftMultiplicationMatrix()` is a faithful \(\mathbb Q\)-linear map to \(128\times128\) matrices. It is explicitly documented as *not* a multiplicative representation when the algebra is nonassociative.
3. **Associative quotient by the associator ideal.** Implemented exactly for finite-dimensional rational algebras (`FiniteDimensionalAlgebra`, `AssociativeQuotient`) and verified on two examples (`AssociativeQuotientTest`). For the 3-dimensional witness \(1,x,y\) with \(x^2=y\), \(xy=y\), \(yx=y^2=0\), the associator \((xx)y-x(xy)=-y\) generates a 1-dimensional ideal and the quotient is a genuine 2-dimensional associative algebra. For the rational octonions the associator ideal is the whole algebra, because the octonions are simple, so the quotient is zero. The quotient is **not faithful**: it removes the obstruction by discarding information and does not reopen the full embedding.
4. **Non-faithful representation.** Viable but does not establish an embedding.

## 5. Six-path consequence

| Branch | Approach B (Two-Tier) status |
|---|---|
| CDT–Two-Tier | `FINITE_TOY_ONLY` at the finite volume-profile bridge; the full embedding is `FALSIFIED`; only the quaternion-slice embedding survives |
| CST–Two-Tier | `FINITE_TOY_ONLY` at the finite causal-order bridge; the full embedding is `FALSIFIED`; only the quaternion-slice embedding survives |
| CFS–Two-Tier | `FINITE_TOY_ONLY` at the finite spectral bridge; the full embedding is `FALSIFIED`; only the quaternion-slice embedding survives |

No branch may claim a Tier-1-to-Tier-2 algebra embedding. Any downstream construction that assumes one is invalid until it is reformulated as a restricted embedding, representation, quotient, or non-faithful map with its own proof.

## 6. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=DixonZ2GradingTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierEmbeddingObstructionTest
mvn -f groupimp/pom.xml -q test -Dtest=TwistedHahnMalcevNeumannStructureTest
mvn -f groupimp/pom.xml -q test -Dtest=AssociativeQuotientTest
```
