# CCDR Standard Model — Predictions and Falsification

Status: **the programme has produced exact finite theorems, consistency checks and falsifications. It has not produced a new physical prediction that follows from CCDR without Standard Model input. The central physical claims are either `FALSIFIED` or `UNRESOLVED`.**

This report records the falsifications and distinguishes them from consistency checks of supplied content.

---

## 1. Falsified claims

| ID | Claim | Status | Exact reason | Evidence |
|---|---|---|---|---|
| F1 | Full Tier-1-to-Tier-2 multiplicative embedding | `FALSIFIED` | \([i,j,l]=2kl\neq0\); injective multiplicative maps into associative algebras force associativity | `TwoTierEmbeddingObstructionTest` |
| F2 | Raw Dixon commutator is a Lie algebra | `FALSIFIED` | Span 63 is closed, but Jacobi fails on 7424 triples | `DixonCommutatorClosureTest` |
| F5 | Finite Dirac operator supplies chiral zero modes | `FALSIFIED` | \(D^2=I\), \(\ker D=\{0\}\) | `FiniteDiracZeroModeAuditTest` |
| F6 | Fold chirality is the Dirac grading | `FALSIFIED` | Fold selects block parity; the even block contains both \(\gamma\) signs | `CCDRFoldChiralityAuditTest` |
| F7 | Historical joint Standard Model gauge representation | `FALSIFIED` | Weak adjoint has no doublet; weak plane not invariant; hypercharge not colour-invariant; module dimensions mismatch | `CCDRGaugeResolutionTest` |
| F13 | E3 associator quotient is faithful | `FALSIFIED` | Quotient is not faithful; for the full Two-Tier algebra the associator ideal is the whole algebra and the quotient is zero | `AssociativeQuotientTest`, `TwoTierMultiplicationAlgebraTest` |
| F14 | Finite propagator has a massless pole | `FALSIFIED` | \(G(m^2)=I/(1+m^2)\), denominator 1 at \(m^2=0\) | `FinitePropagatorAuditTest` |
| F15 | Colour \(su(3)\) extends to the Two-Tier crossed product by fixing \(u\) | `FALSIFIED` | Every crossed-product derivation annihilates \(u\), giving a 7-dimensional restriction image in \(\operatorname{Der}(\mathbb O)\); the colour stabilizer has dimension 8 and cannot lie in that image | `TwoTierDerivationAlgebraTest` |
| F16 | The full Two-Tier algebra has a nontrivial associative quotient | `FALSIFIED` | Associator ideal is the whole 128-dimensional algebra; quotient dimension 0 | `TwoTierMultiplicationAlgebraTest` |
| F17 | A parity shortcut removes the associator obstruction | `FALSIFIED` | All eight parity patterns EEE, EEO, EOE, EOO, OEE, OEO, OOE, OOO can produce nonzero associators | `TwoTierMultiplicationAlgebraTest` |

---

## 2. What is not falsified but also not derived

| Claim | Status |
|---|---|
| Standard Model gauge group from CCDR | `UNRESOLVED` |
| Matter representation and hypercharges from CCDR | `UNRESOLVED` |
| Higgs parameters from CCDR | `UNRESOLVED` |
| Yukawa couplings and fermion masses from CCDR | `UNRESOLVED` |
| CKM angles and CP phase from CCDR | `UNRESOLVED` |
| Three generations from CCDR | `CONDITIONALLY_DERIVED` (order-3 triality assumed) |
| Continuum dynamics from the finite model | `NOT_IMPLEMENTED` |
| Massless pole from the finite propagator | `FALSIFIED` |
| Full Two-Tier embedding | `FALSIFIED` |

---

## 3. Consistency checks of supplied content

These are exact and useful, but they are **not** predictions of CCDR. They check that supplied Standard Model content is internally consistent.

| Check | Result | Evidence |
|---|---|---|
| 16-state module is anomaly-free | \(\operatorname{Tr}Y=\operatorname{Tr}Y^3=0\), mixed traces vanish, cubic anomalies vanish | `StandardModelGaugeModuleTest` |
| Colour Casimir | \(4/3\) on triplets/antitriplets | same |
| Weak Casimir | \(3/4\) on doublets | same |
| Witten anomaly | Vanishes (four doublets) | same |
| GUT normalization | \(3\operatorname{Tr}Y^2=5\operatorname{Tr}T_3^2=10\) | same |
| Electroweak relations | \(m_H^2=2\lambda v^2\), \(m_W^2=g^2v^2/4\), \(m_Z^2=(g^2+g'^2)v^2/4\), \(\rho=1\) | `StandardModelElectroweakSectorTest` |
| Yukawa relation | \(m_f^2=y_f^2v^2/2\) | `StandardModelYukawaSectorTest` |
| CKM unitarity and Jarlskog | Exact for supplied angles; \(J=27648/830297\) | `CkmMixingAuditTest` |
| Finite heat kernel | \(\operatorname{Tr}e^{-tD^2}=128e^{-t}\) | `FiniteSpectralActionAuditTest` |
| Finite propagator | \(G(m^2)=I/(1+m^2)\) | `FinitePropagatorAuditTest` |

These checks confirm that the Standard Model content is consistent when supplied. They do not show that it follows from CCDR.

---

## 4. What would count as a genuine prediction

A genuine CCDR prediction would be a statement that:

1. follows from the CCDR algebra or dynamics without inserting the Standard Model answer;
2. is not merely a consistency check of supplied content;
3. is falsifiable by an independent computation or observation.

Examples that are **not** currently available:

- a derived value of \(\sin^2\theta_W\);
- a derived Higgs quartic or mass;
- a derived top Yukawa or fermion mass hierarchy;
- a derived CKM angle or CP phase;
- a derived number of generations;
- a derived gauge coupling unification scale;
- a derived cosmological constant or gravitational constant.

None of these is established.

---

## 5. What would falsify the programme

The programme would be falsified or decisively weakened by:

1. a proof that the full Two-Tier embedding exists despite the associator obstruction (impossible under the stated theorem);
2. a proof that the raw Dixon commutator satisfies Jacobi (it does not);
3. a proof that the finite Dirac operator has zero modes (it does not);
4. a proof that the finite propagator has a massless pole (it does not);
5. a proof that the supplied 16-state module is anomalous (it is not);
6. a proof that the colour stabilizer extends to the crossed product (it does not, by dimension count);
7. a proof that the Standard Model gauge group follows from the current algebra without additional input (not available).

The existing falsifications are preserved. They are not rewritten as successes.

---

## 6. Negative results as scientific output

The programme's negative results are substantive:

- the full Two-Tier embedding is impossible;
- the raw commutator is not a Lie algebra;
- the finite Dirac operator has no zero modes;
- the finite propagator has no massless pole;
- the historical joint gauge representation fails;
- the colour stabilizer does not extend to the crossed product;
- the E3 quotient is trivial for the full algebra.

These results constrain any future CCDR derivation. They are not failures of implementation; they are mathematical obstructions.

---

## 7. Verdict

The programme has exact finite theorems, consistency checks and falsifications. It does not have a new physical prediction derived from CCDR. The central physical claims remain `UNRESOLVED` or `FALSIFIED`.

Any statement that the Standard Model has been derived from CCDR is not supported by the current source or tests.

---

## 8. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierEmbeddingObstructionTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierMultiplicationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=DixonCommutatorClosureTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteDiracZeroModeAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=FinitePropagatorAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=StandardModelGaugeModuleTest
```
