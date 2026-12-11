# CCDR Standard Model — Architecture Audit

Status: **audit complete. The repository contains exact finite algebraic, geometric and phenomenological computations. It does not contain a single pipeline that derives the Standard Model from CCDR. The six paths are independent and none is complete. Supplied Standard Model content is labelled as supplied and is not counted as derived.**

This audit maps the actual source tree to the mathematical claims. It is the source-to-mathematics companion to `CCDR_SM_TWO_TIER_OBSTRUCTION_INVESTIGATION.md` and `CCDR_SM_SIX_PATH_STATUS.md`.

---

## 1. Build and test architecture

| Item | Value |
|---|---|
| Module | `groupimp` |
| Build | Maven, Java 8 source/target, JUnit 4.13.2, Surefire 3.2.5 |
| Main source root | `groupimp/src/main/java` |
| Test source root | `groupimp/src/test/java` |
| Authoritative command | `mvn -f groupimp/pom.xml clean test` |
| Latest result | **1050 tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS** |
| Warnings | 6 build-environment warnings (platform encoding, bootstrap class path); no test failures |

The suite is a collection of independent exact checks. Passing tests establish finite computations and consistency checks, not a physical derivation.

---

## 2. Algebraic carriers

| Source | Mathematical object | Status | Evidence |
|---|---|---|---|
| `mathematics/numbers/RationalOctonion.java` | Octonion algebra over Q | `MATHEMATICALLY_VERIFIED` finite | `NativeOctonionAlgebraTest` |
| `mathematics/numbers/RationalQuaternion.java` | Quaternion algebra over Q | `MATHEMATICALLY_VERIFIED` finite | native algebra tests |
| `mathematics/numbers/RationalDixonZ2.java` | \((\mathbb C\otimes\mathbb H\otimes\mathbb O)\rtimes\mathbb Z_2\), 128 rational coordinates | `MATHEMATICALLY_VERIFIED` finite | `NativeDixonZ2AlgebraTest`, `DixonZ2GradingTest` |
| `mathematics/numbers/RationalTwistedHahnSeries.java` | Represented subring \(\mathbb H(\mathbb Q)(t)\subset\mathbb H(\mathbb Q)((\mathbb Z;\sigma,1))\) | `MATHEMATICALLY_VERIFIED` finite subring | `TwistedHahnMalcevNeumannStructureTest` |
| `mathematics/numbers/FiniteDimensionalAlgebra.java` | Finite-dimensional rational algebra with structure constants | `MATHEMATICALLY_VERIFIED` primitive | `AssociativeQuotientTest` |
| `mathematics/numbers/TwoTierAlgebra.java` | Exact invariants of the 128-dimensional Two-Tier algebra | `MATHEMATICALLY_VERIFIED` finite | `TwoTierMultiplicationAlgebraTest` |
| `mathematics/numbers/TwoTierDerivationAlgebra.java` | Exact derivation dimensions for \(\mathbb O\), \(\mathbb H\), \(\mathbb O\rtimes\mathbb Z_2\) | `MATHEMATICALLY_VERIFIED` finite | `TwoTierDerivationAlgebraTest` |

The Two-Tier invariants are:

- associator span 112; octonion associator span 7;
- nucleus 16; centre 2; commutant 2;
- generator span 254;
- associator ideal 128; E3 quotient 0;
- \(\operatorname{Der}(\mathbb O)=14\), \(\operatorname{Der}(\mathbb H)=3\), \(\operatorname{Der}(\mathbb O\rtimes\mathbb Z_2)=7\), factor-wise 10.

---

## 3. Geometry and causal structure

| Source | Mathematical object | Status | Limit |
|---|---|---|---|
| `FiniteSimplicialComplex` and related classes | Finite simplicial topology | `MATHEMATICALLY_VERIFIED` finite | Generic topology, not CDT dynamics |
| `FiniteCausalSet.java` | Finite poset with reflexive-transitive closure, intervals, links, chains, ordering fraction | `FINITE_TOY_ONLY` | No continuum limit, no causal-set dynamics |
| `MyrheimMeyerDimension.java` | Myrheim–Meyer ordering-fraction estimator | `FINITE_TOY_ONLY` | Defined for manifold-like posets; no sprinkling theorem |
| `FiniteCausalFermionSystem.java` | Finster causal Lagrangian on \(2\times2\) operators, spin dimension \(n=1\) | `FINITE_TOY_ONLY` | No continuum limit; \(2\times2\) data cannot be lightlike |
| `CCDRChiralFold.java` | Crossed-product block-parity sign bookkeeping | `MATHEMATICALLY_VERIFIED` finite | Not the Dirac grading |

No CDT-specific dynamics, foliation operator, transfer matrix, or continuum causal-set measure is implemented. The CST and CFS entries are finite toy models, not CCDR derivations.

---

## 4. Dirac, spectral action and propagator

| Source | Result | Status | Limit |
|---|---|---|---|
| `FiniteDiracSpectralAction.java` | \(\gamma^2=J^2=D^2=I\), \(\{J,\gamma\}=0\), \(\{D,\gamma\}=0\), \([J,D]=0\) | `MATHEMATICALLY_VERIFIED` finite | \(D^2=I\) gives a trivial kernel |
| `FiniteDiracZeroModeAudit` | \(\ker D=\{0\}\), no zero modes | `FALSIFIED` for the zero-mode claim | No chiral zero modes |
| `FiniteSpectralActionAudit.java` | \(\operatorname{Tr}e^{-tD^2}=128e^{-t}\), \(a_{2n}=128\) | `MATHEMATICALLY_VERIFIED` finite | No Seeley–DeWitt curvature expansion; orientability and Poincaré duality `NOT_IMPLEMENTED` |
| `FinitePropagatorAudit.java` | \(G(m^2)=(D^2+m^2I)^{-1}=I/(1+m^2)\) | `MATHEMATICALLY_VERIFIED` finite | No massless pole; no continuum lightlike pole |

The finite Dirac operator is a sign-one involution. Its heat kernel is trivial and its propagator is scalar. These are exact finite facts, not a continuum quantum field theory.

---

## 5. Gauge sector

| Source | Result | Status |
|---|---|---|
| `OctonionDerivationAlgebra.java` | 21 inner derivations; span 14; compact \(g_2\); Jacobi; structure constants | `MATHEMATICALLY_VERIFIED` |
| `OctonionDerivationAlgebra.java` | Stabilizer of \(l=e_4\): dimension 8, compact \(su(3)\), Casimir \(4/3\) on the octonion module | `MATHEMATICALLY_VERIFIED` |
| `DixonCommutatorClosureTest` | Raw commutator span 63, closed, Jacobi fails on 7424 triples | `FALSIFIED` as a Lie algebra |
| `StandardModelGaugeModule.java` | Supplied 16-state Weyl module: Hermitian generators, homomorphism, commuting factors, Casimirs, anomaly cancellation, GUT normalization | `SUPPLIED_CONSISTENCY_MODULE` |
| `DerivedGaugeObstruction.java` | Historical joint \(SU(3)\times SU(2)\times U(1)\) representation | `FALSIFIED` |
| `TwoTierDerivationAlgebra.java` | \(\operatorname{Der}(D)=7\) with a 7-dimensional restriction image in \(\operatorname{Der}(\mathbb O)\); colour \(su(3)\) (dim 8) does not fit; factor-wise 10 | `MATHEMATICALLY_VERIFIED` finite; no SM derivation |

The supplied 16-state module is a benchmark: it shows that the Standard Model content is internally consistent when supplied. It is not a CCDR derivation of that content.

---

## 6. Electroweak, flavour and dynamics

| Source | Result | Status |
|---|---|---|
| `StandardModelElectroweakSector.java` | \(v^2=-\mu^2/\lambda\), \(m_H^2=2\lambda v^2\), \(m_W^2=g^2v^2/4\), \(m_Z^2=(g^2+g'^2)v^2/4\), \(m_\gamma=0\), \(\sin^2\theta_W=g'^2/(g^2+g'^2)\), \(\rho=1\) | `PROVEN_FROM_SUPPLIED_PARAMETERS` |
| `StandardModelYukawaSector.java` | \(m_f^2=y_f^2v^2/2\), exact inverse, \(v\)-independent squared ratios | `PROVEN_FROM_SUPPLIED_COUPLINGS` |
| `CkmMixingAudit.java` | Exact unitarity and Jarlskog identity for supplied angles; \(J=27648/830297\) | `EXACT_AUDIT_WITH_SUPPLIED_ANGLES` |
| `TrialityFlavorModule` | Three generations conditional on an order-3 triality phase | `CONDITIONALLY_DERIVED` |
| `OneLoopRGEFlow.java` | One-loop flow reconstruction | `RECONSTRUCTED_FROM_EMPIRICAL_INPUT` |
| `StandardModelGaugeModule.java` | Anomaly cancellation and GUT normalization of the supplied module | `SUPPLIED_CONSISTENCY_MODULE` |

None of the numerical Higgs parameters, Yukawa couplings, CKM angles, CP phase or fermion masses is derived from the CCDR algebra.

---

## 7. Six-path architecture

The six paths are independent. No equivalence is asserted.

| Path | Approach | Status |
|---|---|---|
| CDT-Dixon | Shared Dixon algebra + finite simplicial topology + finite Dirac + fold | `PARTIALLY_IMPLEMENTED` |
| CDT-TwoTier | Finite triangulation + restricted Two-Tier toy bridge | `FINITE_TOY_ONLY` |
| CST-Dixon | Finite causal sets + Myrheim–Meyer | `FINITE_TOY_ONLY` |
| CST-TwoTier | Finite causal-set + restricted Two-Tier toy bridge | `FINITE_TOY_ONLY` |
| CFS-Dixon | Finite causal fermion system \(2\times2\), \(n=1\) | `FINITE_TOY_ONLY` |
| CFS-TwoTier | Finite CFS spectral + restricted Two-Tier toy bridge | `FINITE_TOY_ONLY` |

The shared algebra cannot be used to attribute a result to CST or CFS. The finite CST and CFS models are not derived from CCDR and do not establish a continuum limit.

---

## 8. Supplied versus derived content

### Derived or exactly verified from the implemented algebra

- Octonion arithmetic and alternativity.
- Dixon crossed product, \(\alpha^2=1\), Z2 grading.
- Raw commutator closure (but not Jacobi).
- Represented HMN subring associativity and skew law.
- Two-Tier associator, nucleus, centre, commutant, generator span, associator ideal and quotient.
- Octonion derivations \(g_2\), colour stabilizer \(su(3)\), Casimir.
- Crossed-product derivation dimensions.
- Finite Dirac signs, heat kernel, spectral action, propagator.
- Finite causal-set observables and finite causal-fermion Lagrangian.
- Electroweak and Yukawa relations **given** the supplied parameters.

### Supplied, reconstructed or empirical

- The 16-state Standard Model gauge module and its charges.
- The Higgs potential parameters \(\mu,\lambda\) and the gauge couplings \(g,g'\).
- Yukawa couplings and fermion masses.
- CKM angles and CP phase.
- The order-3 triality phase used for three generations.
- The one-loop RG flow.
- All continuum limits and dynamics.

### Falsified

- Full Tier-1-to-Tier-2 embedding.
- Raw Dixon commutator as a Lie algebra.
- Historical joint Standard Model gauge representation.
- Chiral zero modes from the finite Dirac operator.
- Fold chirality identified with the Dirac grading.
- Massless pole from the finite propagator.
- Faithful E3 quotient.

---

## 9. Architecture verdict

The repository is a **verification and falsification architecture**, not a completed derivation. Its strongest results are exact finite theorems about the algebraic carriers and finite toy models. Its central physical claims are blocked:

1. no derivation of the Standard Model gauge group;
2. no derivation of the matter representation or hypercharges;
3. no derivation of the Higgs parameters or Yukawa couplings;
4. no derivation of the CKM angles or CP phase;
5. no continuum dynamics or massless pole;
6. no faithful Two-Tier embedding.

This is the correct architectural reading of the source and tests. Any stronger reading would import the Standard Model as a hidden premise.

---

## 10. Reproduce

```
mvn -f groupimp/pom.xml clean test
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierMultiplicationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=OctonionDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=StandardModelGaugeModuleTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteSpectralActionAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=FinitePropagatorAuditTest
```
