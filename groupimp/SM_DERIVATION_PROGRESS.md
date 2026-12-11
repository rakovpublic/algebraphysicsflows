# SM_DERIVATION_PROGRESS

## Current status

- **Current phase:** G (final verification and consolidation)
- **Current path:** all six paths audited; no path is claimed complete; Two-Tier blocker resolved as FALSIFIED
- **Current task:** TWO_TIER_BLOCKER_004
- **Task status:** COMPLETE
- **Last completed action:** ACTION_035
- **Last source change:** exact `TwoTierAlgebra` / `TwoTierDerivationAlgebra` invariants, strengthened tests, restricted `TwoTierBridge`, `CCDR_SM_*` reports
- **Last successful test:** `mvn -f groupimp/pom.xml clean test` (1050 tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS)
- **Consecutive no-progress cycles:** 0
- **Phase B exit:** SATISFIED
- **Phase C exit:** SATISFIED (each branch has an explicit blocker; chirality device audited)
- **Phase D exit:** SATISFIED with explicit limits (no heat-kernel expansion; no zero modes)
- **Phase E exit:** SATISFIED (classifications recorded; joint representation falsified)
- **Next task:** none (blocker-resolution checkpoint; resume at ACTION_036)

## What is actually established

### Algebraic foundations (Phase B)

| Item | Result | Evidence |
|---|---|---|
| Octonion multiplication, alternativity, norm multiplicativity | exact, tested | `NativeOctonionAlgebraTest` |
| Dixon crossed product \(u^2=1,\ ux=\alpha(x)u,\ \alpha^2=1\) | exact, tested | `NativeDixonZ2AlgebraTest`, `DixonZ2GradingTest` |
| Z2 grading by crossed-product block | exact for all 64×64 basis products | `DixonZ2GradingTest` |
| Raw commutator \(ab-ba\) | exact; span dim 63; closed; **Jacobi fails** | `DixonCommutatorClosureTest` |
| HMN represented subring \(H(Q)(t)\) | associative; \(\sigma\) involutive automorphism; two-sided inverses | `TwistedHahnMalcevNeumannStructureTest` |
| Full octonion/Dixon embedding into HMN | **FALSIFIED** | `TwoTierEmbeddingObstructionTest`, `TwistedHahnMalcevNeumannStructureTest` |
| Quaternion-slice embedding | implemented and exact | `NativeTwistedHahnMalcevNeumannTest` |

### Geometry and chirality (Phase C)

- No CCDR-derived CDT, CST, or CFS dynamics existed at the 985-test checkpoint. Finite toy models for CST and CFS were added later (see below); they are not derived from CCDR.
- `CCDRChiralFold` is exact sign bookkeeping. Its projection is idempotent, but it selects the crossed-product block parity, which is **not** the Dirac grading `gamma` (`CCDRFoldChiralityAuditTest`).
- The chirality sign is an input product \(\epsilon_5\cdot\text{arrow}\), not a spectral-flow or zero-mode result.

### Dirac and spectral action (Phase D)

- Implemented finite triple: `gamma`, `J`, `D` on 128 rational coordinates.
- Exact: \(\gamma^2=J^2=D^2=I\), \(\{J,\gamma\}=0\), \(\{D,\gamma\}=0\), \([J,D]=0\) (`CCDRDynamicalDerivationTest`).
- \(D\) is an involution, hence has **trivial kernel**: no zero modes and no chiral zero modes (`FiniteDiracZeroModeAuditTest`).
- Inner fluctuations: Higgs direction is an explicit ansatz (`higgsDirectionIsAnsatz()` returns `true`).
- Spectral action at the checkpoint: only \(\operatorname{Tr}((D+\phi H)^4)\) was computed. The finite heat kernel \(\operatorname{Tr}e^{-tD^2}=128e^{-t}\) is now proven (`FiniteSpectralActionAuditTest`), but there is still **no** continuum curvature expansion and no orientability/Poincaré-duality theorem.

### Standard Model phenomenology (Phase E)

| Component | Status | Basis |
|---|---|---|
| Color sector | `PARTIAL` | Eight restricted generators close as compact su(3); Casimir 4/3 on octonion module, 2/3 on the 16-dim occupation module; computed with inverse trace metric |
| Weak sector | `FALSIFIED` for the proposed module | Adjoint weak action has no doublet; proposed plane not invariant |
| Hypercharge | `FALSIFIED` as joint generator | Dictionary hypercharge does not commute with color |
| Joint \(SU(3)\times SU(2)\times U(1)\) representation | `FALSIFIED` for the historical construction; `SUPPLIED_CONSISTENCY_MODULE` otherwise | `DerivedGaugeObstruction.status()` = `FALSIFIED`; `StandardModelGaugeModule` verifies the supplied 16-state content exactly but does not derive it |
| Color cubic anomaly | vanishes | `RestrictedColorStabilizer.cubicAnomalyVanishes()` |
| Full anomaly cancellation | `VERIFIED FOR THE SUPPLIED 16-STATE MODULE` | `StandardModelGaugeModule.allAnomalyCoefficientsVanish()`; not derived from CCDR |
| Three generations | `CONDITIONALLY_DERIVED` | Order-3 triality phase; tested (`TrialityFlavorModule`) |
| CKM / Jarlskog | `EXACT AUDIT WITH SUPPLIED ANGLES` | `CkmMixingAudit`: exact unitarity and `J = c12 c23 c13^2 s12 s23 s13 sin(delta)`; angles/phase are inputs |
| Higgs mass relation \(m_H^2=2\lambda v^2\) | `PROVEN FROM SUPPLIED PARAMETERS` | `StandardModelElectroweakSector`: exact stationary minimum and curvature; parameters are not derived |
| Yukawa mass relation \(m_f^2=y_f^2v^2/2\) | `PROVEN FROM SUPPLIED COUPLINGS` | `StandardModelYukawaSector`; exact inverse relation and `v`-independent squared ratios |
| RG flow | `RECONSTRUCTED` | `OneLoopRGEFlow.RESULT_KIND = "reconstruction"` |
| Propagators / chiral zero modes | `FINITE_PROPAGATOR_VERIFIED`; zero modes `FALSIFIED` | `G(m^2)=I/(1+m^2)`; `D^2=I` gives an empty kernel and no massless pole; a continuum lightlike pole is not produced |

## Six-path matrix

| Branch | Approach A (Dixon) | Approach B (Two-Tier) |
|---|---|---|
| CDT | `PARTIALLY_IMPLEMENTED` | `BLOCKED` |
| CST | `FINITE_TOY_ONLY` | `BLOCKED` |
| CFS | `FINITE_TOY_ONLY` | `BLOCKED` |

No equivalence between any two paths is claimed. See `SM_DERIVATION_BRANCH_COMPARISON.md`.

## Post-checkpoint exact extensions (ACTION_021–ACTION_031)

These results extend the programme after the 985-test checkpoint. They are exact
computations; the origin of the Standard Model input content is stated explicitly.

### Octonion derivations and the colour stabilizer

- `OctonionDerivationAlgebra` verifies all 21 inner derivations on every 8×8 basis
  product, closes at dimension **14** over Q, satisfies Jacobi, and has a negative-definite
  trace form (compact \(g_2\)). The structure constants reproduce every commutator and are
  antisymmetric (`OctonionDerivationAlgebraTest`, 5 tests).
- The stabilizer of \(l=e_4\) is 8-dimensional, closed, compact, not an ideal of \(g_2\),
  and every generator fixes \(l\). The inverse-trace-form Casimir on the octonion module
  has \(\operatorname{Tr}(C)=8\) and eigenvalues \(0\) (multiplicity 2) and \(4/3\)
  (multiplicity 6).

### Supplied Standard Model gauge module

`StandardModelGaugeModule` is a **supplied-content consistency construction**, not a CCDR
derivation of the gauge group. On the 16 left-handed Weyl states it verifies exactly:
Hermitian generators, structure constants and the representation homomorphism, mutual
commutation of the three factors, the rational trace form, Casimir values \(4/3\) (colour
triplet/antitriplet), \(3/4\) (weak doublet), vanishing \(\operatorname{Tr}Y\),
\(\operatorname{Tr}Y^3\), mixed \(Y\)-gauge traces and cubic anomalies, four weak doublets
(no Witten anomaly), a complex representation, no charged gauge-invariant Dirac bilinear,
and the GUT normalisation \(3\operatorname{Tr}Y^2=5\operatorname{Tr}T_3^2=10\)
(`StandardModelGaugeModuleTest`, 7 tests).

### Finite CST and CFS branches

- `FiniteCausalSet` implements exact finite posets: reflexive-transitive closure,
  antisymmetry and cycle rejection, chains, antichains, product grids, causal diamonds,
  intervals, links, \(k\)-chains, ordering fractions and the Myrheim–Meyer estimate.
  Exact ordering fractions \(1,\ 1/2,\ 8/35,\ 1/10,\ 128/3003\) for \(d=1,\dots,5\) invert
  exactly (`FiniteCausalSetTest`, 5 tests). **No continuum limit or causal-set dynamics is
  claimed.**
- `FiniteCausalFermionSystem` implements Finster's causal Lagrangian on 2×2 operators with
  spin dimension \(n=1\). The three exact branches are derived, the action and boundedness
  functionals are exact, and the complex-eigenvalue branch uses \(2\det\) rather than the
  invalid \(T^2-2\det\) shortcut (`FiniteCausalFermionSystemTest`, 5 tests). **This is a
  finite toy model; no continuum limit is claimed, and 2×2 data cannot be lightlike.**

### Electroweak, spectral action, mixing and Yukawa

- `StandardModelElectroweakSector` proves, from supplied rational couplings,
  \(x_{\min}=v^2/2=-\mu^2/(2\lambda)\), \(m_H^2=2\lambda v^2=-2\mu^2\),
  \(m_W^2=g^2v^2/4\), \(m_Z^2=(g^2+g'^2)v^2/4\), \(m_\gamma=0\),
  \(\sin^2\theta_W=g'^2/(g^2+g'^2)\), \(\rho=1\), and \(v^2=4m_W^2/g^2\)
  (`StandardModelElectroweakSectorTest`, 5 tests).
- `FiniteSpectralActionAudit` proves \(D^2=I\), \(D=D^T\), the grading/real-structure signs,
  \(\operatorname{Tr}(e^{-tD^2})=128e^{-t}\), \(a_{2n}=128\), and the closed-form
  polynomial spectral action (`FiniteSpectralActionAuditTest`, 5 tests). **Orientability,
  Poincaré duality and a continuum curvature expansion are not implemented.**
- `FinitePropagatorAudit` proves the exact Euclidean propagator
  \(G(m^2)=(D^2+m^2I)^{-1}=I/(1+m^2)\) by direct matrix multiplication
  (`FinitePropagatorAuditTest`, 4 tests). **The finite operator has no zero eigenvalue, so
  there is no massless pole; a continuum lightlike pole is not produced.**
- `AssociativeQuotient` implements the E3 alternative exactly. A 3-dimensional witness
  quotients to a 2-dimensional associative algebra; the octonion associator ideal is the
  whole algebra, so that quotient is zero (`AssociativeQuotientTest`, 2 tests). The
  quotient is not faithful and does not reopen the full embedding.
- `CkmMixingAudit` verifies exact unitarity and the Jarlskog identity for a supplied
  standard parametrisation; the representative has \(J=27648/830297\), while real mixing
  has \(J=0\) (`CkmMixingAuditTest`, 4 tests). `StandardModelYukawaSector` proves
  \(m_f^2=y_f^2v^2/2\) and its exact inverse (`StandardModelYukawaSectorTest`, 3 tests).
  **All angles, phases and Yukawa couplings are supplied, not derived.**

## Blocker-resolution cycle (ACTION_032–ACTION_035)

- **Full Two-Tier embedding:** `FALSIFIED` by the exact associator
  \([i,j,l]=(ij)l-i(jl)=2kl\neq0\). An injective multiplicative map into an
  associative algebra would force associativity, so no such embedding exists.
- **Exact invariants (`TwoTierMultiplicationAlgebraTest`, 11 tests):** octonion
  associator span 7; full associator span 112; octonion nucleus 1; nucleus 16;
  centre 2; commutant 2; left/right representation kernels 0 with images 128;
  generator span 254; associator ideal 128; E3 quotient 0. All eight parity
  patterns admit nonzero associator witnesses, so no parity shortcut removes
  the obstruction.
- **Exact derivations (`TwoTierDerivationAlgebraTest`, 7 tests):**
  \(\operatorname{Der}(\mathbb O)=14\) (compact \(g_2\)),
  \(\operatorname{Der}(\mathbb H)=3\), \(\operatorname{Der}(\mathbb O\rtimes\mathbb Z_2)=7\);
  every crossed-product derivation annihilates \(u\); the grading splits \(6+1\);
  factor-wise derivations are 10, not 12. The colour stabilizer has dimension 8
  and therefore does **not** extend to the crossed product by fixing \(u\) (F15).
  The full \(\operatorname{Der}(A)\) is not computed; mixed derivations are not excluded.
- **Restricted bridge (`TwoTierBridgeTest`, 2 tests):** the bridge is defined only
  on the complex scalar slice and rejects non-scalar Dixon coordinates. It is not
  a full embedding.
- **Reports:** `CCDR_SM_BLOCKER_RESOLUTION_REPORT.md`, `CCDR_SM_ARCHITECTURE_AUDIT.md`,
  `CCDR_SM_TWO_TIER_OBSTRUCTION_INVESTIGATION.md`, `CCDR_SM_SIX_PATH_STATUS.md`,
  `CCDR_SM_GAUGE_EMERGENCE.md`, `CCDR_SM_HIGGS_FLAVOR_DERIVATION.md`,
  `CCDR_SM_DYNAMICS_DERIVATION.md`, `CCDR_SM_PREDICTIONS_AND_FALSIFICATION.md`,
  `CCDR_SM_BLOCKER_RESOLUTION_STATUS.json`,
  `CCDR_SM_BLOCKER_RESOLUTION_EXECUTIVE_SUMMARY.md`.
- **No physical derivation is claimed.** Gauge, Higgs, flavour and dynamics remain
  supplied, conditional or unresolved. All six paths remain incomplete; the three
  Two-Tier paths have finite toy bridges (`FINITE_TOY_ONLY`), while the full
  Tier-1-to-Tier-2 multiplicative embedding is `FALSIFIED`.

## Verification commands

```
mvn -f groupimp/pom.xml clean test-compile -DskipTests     # exit 0
mvn -f groupimp/pom.xml clean test                         # 1050 tests, 0 failures, 0 errors, 0 skipped
mvn -f groupimp/pom.xml -q test -Dtest=DixonCommutatorClosureTest
mvn -f groupimp/pom.xml -q test -Dtest=DixonZ2GradingTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierEmbeddingObstructionTest
mvn -f groupimp/pom.xml -q test -Dtest=TwistedHahnMalcevNeumannStructureTest
mvn -f groupimp/pom.xml -q test -Dtest=CCDRFoldChiralityAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteDiracZeroModeAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=OctonionDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=StandardModelGaugeModuleTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalSetTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalFermionSystemTest
mvn -f groupimp/pom.xml -q test -Dtest=StandardModelElectroweakSectorTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteSpectralActionAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=FinitePropagatorAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=AssociativeQuotientTest
mvn -f groupimp/pom.xml -q test -Dtest=CkmMixingAuditTest,StandardModelYukawaSectorTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierMultiplicationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierBridgeTest
```