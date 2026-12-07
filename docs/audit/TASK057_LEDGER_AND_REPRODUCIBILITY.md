# CCDR → Algebra Physics → Standard Model: Task057 research brief

## Executive summary

Java and Maven are available and working. The current remote audit branch was used, not the historical Task056 input. This session advances four native mathematical packages plus independent bridge/obstruction calculations: the actual16D occupation module splits into **two equivalent complex triplets and two trivial complex lines**; compact multiplicity actions have explicit product/vacuum and conditional anomaly obstructions; the CFS C²,n=1 domain has a **full-Hermitian global boundedness minimum**, a global action minimum for T⁴/(3V²)≤C_b≤7T⁴/(12V²), a rational twelve-point lower-action counterexample at a looser cap, and a moment-controlled local action theorem; Two-Tier compact radical operators and volume-preserving box relaxation are implemented and tested.

**The physical Standard Model is not derived.** The selected internal J is not Weyl chirality. No physical hypercharge, generations, Higgs, continuum action or gravity is claimed. The CFS theorem does not determine the general action optimum above the proven cap interval; the twelve-point support falsifies a universal extension of the rank-one value. No P5 grades are awarded.

Detailed statements and proofs are in `Task057_mathematical_results.md`; machine-readable substitution contracts are in `Task057_typed_architecture.json`. The complete isolated source, old and new evidence, native tests and independent Python checks are in the accompanying source archive; the incremental patch and compiled JAR are also supplied separately.

## A. Repository/source audit and verification

- Repository: https://github.com/rakovpublic/algebraphysicsflows.git, branch `ccdr-derivation-audit`.
- Resolved input HEAD: `714c64dd3fdb2569f063709ce143c49e80a5a93a`.
- Parent: `c33c22e3f209dfabb75310bc716f532045cccd3d`, the supplied historical Task056 input.
- The714c HEAD commits the Task056 checkpoint (655 changed files, largely preserved evidence). There was no newer remote source after it at initial resolution. Initial isolated clone was clean.
- The older checkout in the separate toolchain-check output directory contains uncommitted Task056 work at c33c; it was inspected but not changed. This session did not commit, push, merge, reset, delete or publish anything.
- CCDR repository HEAD observed: `1f8f97f1b5c89d5d915ea157be382336b7720f2e`.
- Complete Synthesis v3.9 text was read via Pandoc; upload SHA256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`. Relevant companion §§1–3.7 were inspected; SHA256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`. This is not a claim to have read the entire companion.
- The complete current GEMMA_PROGRESS and required Task055/056 ledgers, ARCHITECTURE_MAP/056, current SM synthesis and Task056 verification JSON were read. Actual relevant Java sources and tests, not just these documents, were audited.

### Toolchain and build integrity

Temurin JDK17.0.21.1+2 and Maven3.9.11 are provisioned outside the default PATH under `/tmp/ccdr-java-toolchain/`. JAVA_HOME must point at its `jdk` directory. A first Maven launch without JAVA_HOME failed; setting it corrected the environment without installing a new toolchain. Java source/target1.8 is unchanged. **No JDK8 runtime test is claimed.**

The baseline clean verify passed **1271 tests**, zero failures/errors/skipped. Procedural deviation: the baseline was launched and compiled from untouched source, but initial source edits began while its already-compiled tests were still running, rather than waiting for the entire build to finish. No changed class was executed in that baseline; the original XML/log evidence is preserved. This does not satisfy the stricter sequencing instruction literally, and is disclosed rather than concealed.

The final clean verify passed **1299 tests, zero failures/errors/skipped**, in13m52s, in a scratch execution copy to avoid mounted-filesystem overhead, using `mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` (the actual command uses the absolute scratch POM path). Every Java source, test, resource, POM and coverage input is SHA256-checked byte-identical to the delivered source; see `verified-source-sha256.json`. No Java changes were made after that source freeze. The full Python suite passed60 tests (13 new); catalog and coverage checks and104 reference fixtures passed. Final outcomes, source identity and Java8 class-file target checks are recorded in Task057_verification_summary.json.

Build caveats retained: platform-default UTF-8 warnings, JDK17 source8 bootstrap warning, legacy unchecked/deprecated API warnings, and Log4j's missing implementation fallback. These are not silently presented as a warning-free build.

### Correctness/architecture assessment

New code extends existing owners: DAOModuleDecompositionAlgebra, CCDRFinitePathAlgebra and TwoTierAssociatorRegistration. Native Rational/RationalMatrix/ComplexRationalMatrix and the existing partial-failure mechanism are reused. Existing Algebra<T>, ConcreteAlgebra, MathTool, operation descriptors and AlgebraFlow remain in place; DAOModuleFlow/TwoTierFlow stay thin. New finite CFS operations use its existing registered measure carrier and original typed AlgebraFlow. There is no second registry, carrier family, rational library, matrix engine or physical six-route dispatch replacement.

A real documentation/source issue was found in FiniteSpectralActionAudit: unweighted moments had been called Seeley-DeWitt coefficients and its analytic series said to terminate. The comments are corrected and the misleadingly named legacy method deprecated **without changing its return value or weakening old tests**. Its finite heat-trace coefficient method remains the correct API for Taylor coefficients.

## B. Canonical layered architecture and substitutions

The full retained reconstruction is `algebraphysicsflows/docs/audit/ARCHITECTURE_056.md`, with Task057 updates in ARCHITECTURE_057.md and the typed JSON. The synthesis's inventory counts GFT+EPRL together; expanding them for analysis must not create an extra ontology. It also literally lists an endpoint alternative in addition to the three older geometry/gravity substitutions: the headline12-primary/three-substitution language is not a reason to erase §2.4.

| Layer/slot | Components and roles | Preservation/re-derivation boundary |
|---|---|---|
| Hard core | χ→1 local asynchronous dimensional reduction | Retained physical hypothesis; no oscillating-crystallization replacement |
| Foundational causal geometry | CDT primary; CST/CFS alternatives | Each needs its own measure, causal/dimensional observables, matter/spinor maps and continuum theorem |
| Algebra realization | DA/O; independent mandate comparison Two-Tier | Native products differ; no physical equivalence or gauge transfer assumed |
| Quantum geometry | GFT field dynamics + specific EPRL amplitudes + TGFT-RG scale flow | Complementary, not three interchangeable foundations; action/amplitude/coarse-graining bridges missing |
| Entanglement representation | General TN; HaPPY special code | TN→HaPPY requires actual isometry/code/entropy dictionary |
| Spectral/UV/computation | SSM + AS + LGT | Spectral triple selection, UV dynamics and lattice computation have distinct roles |
| Cosmology/dark sectors | RVM + AQN; optional DCNk>4 | ν/ν_bulk, QCD/PQ, binding, asymmetry and abundance are not determined by internal modules |
| Gravity alternative | EG replaces the combined CDT+TN gravity account | Not a fourth foundational slot; metric/matter substrate and changed predictions need independent derivation |
| Endpoint | Evaporation default ↔ eternal attractor | Mutually alternative late-time conditions, not simultaneous outcomes |
| Geometric extensions | Isoperimetric completion, oriented fold; optional Dark-Cone | Need constraints, axis, spinors, endpoint parity and separate causal-cone assumptions |

Typed dependency graph: `core -> one foundation -> separate algebra/matter coupling -> selected chiral representation -> global group/charges -> anomalies/Higgs/action -> continuum`. Complementary GFT/EPRL/RG, TN/HaPPY and SSM/AS/LGT attach only through proved interfaces. `GFT/TGFT -> ν -> RVM -> endpoint/residue production` is unresolved. `CDT+TN gravity -> EG` is a cross-layer replacement. Questioned arrows are obligations, not inheritance rules.

Every JSON contract gives changes, preserved components, eligible inheritance, mathematical objects, interface, existing implementation, missing bridge and prediction effects. A shared method signature permits reuse of finite arithmetic, not inheritance of a physical result.

## C. Six independent core paths

| Path | Completed finite mathematics retained | Task057 additions available under explicit same-input conditions | First unresolved physical obligations |
|---|---|---|---|
| P1 CDT–DA/O | Own triangulation/cochain kernels, native octonions, finite actions/connections | Actual chosen-J occupation decomposition, compact/vacuum/product residuals; relaxation theorem is a box model, not a CDT ensemble result | Physical3+1 ensemble/refinement, e₄/J/vacuum selector, spinor map, chiral matter/action |
| P2 CST–DA/O | Own poset/incidence kernel, native octonions, own finite connection | Same internal algebra theorem if exactly that module is supplied; no CDT geometry transfer | Order-to-Lorentzian approximation, propagator/spin bundle and selected module coupling |
| P3 CFS–DA/O | Own operator measure/action, own finite connection | Full native C² Hermitian integration; global B bound/bounded-cap-interval action theorem and explicit looser-cap counterexample; separate internal module result | Physical vacuum/Hilbert space, general action optimum above the proven cap interval, vacuum-to-module and continuum maps |
| P4 CDT–Two-Tier | Actual128D product, own finite kernel/connection; prior Der obstruction | Compact J-linear radical64, graded32 and binary witnesses, independent of DA/O | Physically admissible product-compatible operators, spinor/gauge selection, CDT continuum |
| P5 CST–Two-Tier | Own order kernel with actual Two-Tier fibre | Same native radical operator result only; no DA/O spectrum | Order-to-boundary algebra map, physical action and continuum |
| P6 CFS–Two-Tier | Own finite measure kernel/connection and native fibre | C² CFS theorem and independent Two-Tier radical result, **not** a proof of their physical coupling | Selected vacuum-to-boundary map, full action, physical admissibility and continuum |

The route labels P1–P6 here are configurations; the proof grades P0–P5 are a separate notation. Mathematical identities for unchanged algebra inputs can be reused, but physical conclusions and foundational continuum claims cannot.

## D. Additional frameworks: work performed and exact blockers

The following are separate roles, not six fake physical Standard Models. Results refer to explicit finite/conditional domains. Where no new full physical implementation exists, it is stated.

| Direction | Session result or checked obligation | Grade/status and remaining bridge |
|---|---|---|
| GFT | A condensate equation δS/δφ̄=0 requires a specified kinetic kernel, interaction and state; the synthesis's intended ν output is not fixed by merely naming GFT | Physical kernel, amplitudes and ν extraction UNDERDETERMINED; no full new GFT solver |
| EPRL | A specific boundary amplitude with simplicity/Immirzi/face/edge data is required; the existing finite RG maps are not that amplitude | Matter/chiral coupling and controlled semiclassical sum NOT IMPLEMENTED here |
| TGFT-RG | Linearized exponents are eigenvalues of ∂β at a selected fixed point; under RG-time reparametrization t'=αt they scale by1/α | Matching to AS requires a common physical scale map, not numerical proximity of proxies; physical β/kernels unresolved |
| TN | Entanglement representation requires explicit state and bonds plus a refinement map | No physical CDT ensemble→network convergence theorem; inherited finite entropies insufficient |
| HaPPY | Exact necessary bulk≤boundary dimension condition and explicit failed2×3 isometry; an area law alone does not construct a code | P4/P3 necessary obstruction, not a code/geometry theorem |
| SSM | Same D/spectrum but different represented algebras gives different one-forms; finite heat trace cannot supply4D continuum coefficients | P4/P3 underdetermination; finite algebra, real triple axioms, physical D/continuum/Higgs still input or unresolved |
| AS | Critical exponents need a derived effective-action flow and physical scale; finite affine fixed points do not supply UV completion | Physical matter-gravity trajectory NOT DERIVED |
| LGT | Exact finite connections retained; chiral continuum theory needs discretization/index/control beyond links/plaquettes | No production Monte Carlo or continuum extrapolation claimed |
| RVM | Conservation requires ρ̇_m+3H(ρ_m+p_m)=−ρ̇_v, not just ρ̇_m=−ρ̇_v in expanding spacetime | P4 identity; ν, projection and coupled Friedmann solution remain inputs; no fit/endpoint established |
| AQN | Positive surface/curvature/repulsion energy admits stationary size but does not bind against free constituents | P4 theorem/P3 finite tests, not QCD; PQ/axion, dense matter and abundance missing |
| EG | δQ=TδS requires local equilibrium, area coefficient and appropriate horizon family; without microscopic geometry the matter/spectral substrate must be rebuilt | CONDITIONAL gravity replacement, no equivalence or Einstein/matter derivation this session |
| Eternal attractor | A positive asymptotic vacuum source vs a decaying source changes endpoint conditions, not the internal algebra theorem | Alternative, not simultaneous evaporation; bulk drift not derived |
| DCNk>4 | Same binding/fission counterargument applies only when its assumed energy functional is used | Sector-specific charge, confinement, binding and abundance required; no automatic AQN replacement |
| Dark-Cone | Canonical optional A1–A5/preferred-time/mixing assumptions retained as optional, not adopted | No transplant of CDT causal ordering into CST/CFS; physical dynamics NOT IMPLEMENTED |
| Isoperimetric completion | Full volume-preserving residual-box isotropization ties all axes rather than restoring selection | P4/P3 scoped negative theorem; field-equation-constrained completion still open |
| Oriented fold | Both endpoint parities required for constant chiral zero mode; spin-only projector cannot select internal gauge factor | P4/P3 conditional bridge obstruction; axis/spinor/internal boundary map missing |

The DCNk necessary-condition stack (§8.2) is preserved explicitly: approximately conserved sector charge; attractive/confining interaction; stabilizing phase boundary/surface; asymmetry or trapping against annihilation; stability against evaporation/fission/gravitational collapse. None follows just from a stationary E/A. The optional Dark-Cone stack (§9.4) is also separate: A1 nested sector cones with finite c_D>c; A2 preferred cascade time with dτ>0; A3 cold bulk density but faster excitations; A4 weak, localized baryon–dark conversion; A5 luminal radiative gravitational propagation in the baryonic metric. These are canonical assumptions, not observational constraints revalidated in this session. The branch is not adopted.

### All nine canonical resolution paths

These are mechanisms, not extra foundations. The exact canonical assumptions in §§6–7 were inspected; no claim is made that all have been physically solved or fully implemented.

| # / mechanism | Equation/tractable conclusion | Applicability and status |
|---|---|---|
| 1 Swampland timing | For a potential V(φ), the conjectured bound involves its **canonically normalized scalar** gradient. Replacing it by dρ(H)/dH requires a derived φ↔H field map, not dimension counting alone | Optional conjectural timing constraint; missing field map, BLOCKED; no derived ν |
| 2 Flavour/SSM see-saw | In a specified invertible heavy block M_R, the Schur complement is −m_D M_R⁻¹m_Dᵀ. This identity does not select m_D,M_R, hierarchy or flavour group | Complementary conditional algebra, P4 identity; physical inputs NOT DERIVED |
| 3 Sorkin/HH/unimodular endpoint | Literal Λ∝N^−1/2 and N≈10^122 gives a10^−61 factor, not10^−122 in the same normalization;10^−122 requires N≈10^244. Canonical §6's quoted pair needs a volume/unit definition or correction | Arithmetic mismatch under literal same-variable reading, not a rejection of all causal-set scaling; distinct CST/HH measures and bulk projection remain unresolved |
| 4 Algebraic renormalization/overlap strong CP | A Ginsparg–Wilson relation constrains D; it alone does not fix an independent θ coefficient or arg det of nonzero complex mass matrices | Exact chiral regulator ≠ θ_phys=0 theorem; massless-quark/PQ/CP assumptions or a selecting action required; no strong-CP solution claimed |
| 5 Diósi–Penrose measurement | Rate E_G/ħ depends on the gravitational energy of a *difference* of mass densities; identical densities give E_G=0 | Optional collapse postulate, not derived from χ alone; state metric/density map missing |
| 6 Bahr–Steinhaus RG | Coarse-graining maps, amplitudes, truncation errors and physical scale matching are needed to calculate ν_bulk; arbitrary finite-map eigenvalues cannot substitute | Complementary essential-to-this-proposed-ν-output mechanism; NOT IMPLEMENTED as full amplitude RG |
| 7 Bootstrap/CDT universality | Crossing/unitarity bounds are conditional on a conformal continuum with the required positivity and operator identification | No proof physical CDT IR is that CFT; BLOCKED BY MISSING ASSUMPTION |
| 8 Quantum simulator analogue | A finite-dimensional bounded Hamiltonian has Z_N(β)=Σexp(−βE_j)>0 and analytic free energy for finite real β: no genuine finite-size thermodynamic nonanalyticity | P4 finite-size limitation; controlled crossover analogue possible, but not a continuum dimensional-reduction proof |
| 9 DP/coherence-volume | A relation ν∝g L_coh^−2 requires dimensionful g with length² and a derived density/geometry/coherence map | Optional complementary dimensional constraint; neither L_coh nor ν_bulk selected |

These conclusions were obtained by exact algebra/identities and canonical assumption checking, not new numerical physical parameter estimates. Novelty is not claimed for standard mathematical identities. The strongest new implementation effort went to packages A/B/E/J; other packages received bridge falsification/assumption analysis, not complete amplitude/continuum solvers. The overall mandate remains a research programme beyond this session.

## E. New mathematics and proof grades

Full proofs, domains, parenthesisation, zero/negative-trace cases, counterexamples and interpretation limits are in the mathematical-results document.

1. Actual chosen-J complex decomposition, equivalence/non-conjugacy, complete intertwiner dimensions: P4 plus exact independent P3 checks.
2. Explicit compact multiplicity su(2), no simultaneous triplet doublet-and-singlet at multiplicity2, vacuum/product residuals: P4 structural proofs; P3 exact native/Fano evidence for the finite witnesses; ambient product-compatible extension unresolved.
3. Nonzero complex cubic, free multiplicity-charge constraints and conditional uniform-left anomaly obstruction: P4/P3, explicitly conditional on an unproved spacetime assignment.
4. Full C² Hermitian moment identity, moment-controlled local minimum, exact Hessian and unrestricted global B minimum: P4 with independent literal Gaussian-rational P3 tests. Global action minimum for caps from B_min through7T⁴/(12V²); rational twelve-point support gives S=233/1536<1/6 at V=T=1 with B=100595/49152. General optimum/transition beyond the interval remains open.
5. Two-Tier compact radical u(8), graded u(4)⊕u(4), and actual binary candidate residuals: P4/P3; not physical gauge selection.
6. Volume-preserving residual-box relaxation theorem: P4/P3 scoped negative selector result.
7. Endpoint parity, factorized gauge-selection, HaPPY dimension, finite spectral/one-form and toy binding limitations: P4 with independently checked P3 examples where executable.

## F. Implementation and reproducibility

Production files extended (all under `groupimp/src/main/java/`):

- `mathematics/numbers/DAOJointModuleDecomposition.java`: Hermitian commutant, partial rational complex splitter, linear/antilinear self and cross intertwiners.
- `mathematics/numbers/DAOModuleDecomposition.java`: native occupation product residuals and compact vacuum stabilizer.
- `algebra/concrete/DAOModuleDecompositionAlgebra.java`, `algebraflow/imp/DAOModuleFlow.java`: original registrations and thin typed flow.
- `mathematics/numbers/FiniteCausalFermionSystem.java`, `algebra/concrete/CCDRFinitePathAlgebra.java`: native Hermitian carrier integration, Pauli chart, action/B certificates, Hessian and finite geometry operation.
- `mathematics/numbers/TwoTierAssociatorOperatorAlgebra.java`, `algebra/concrete/TwoTierAssociatorRegistration.java`, `algebraflow/imp/TwoTierFlow.java`: compact radical bases and native binary witnesses.
- `mathematics/topology/CCDRBoxFoldGeometry.java`: isotropic relaxation limit.
- `mathematics/numbers/FiniteSpectralActionAudit.java`: truthful finite-moment/Taylor documentation and deprecated misleading legacy name.

Four new exact Java test classes: DAOOccupationComplexExactTest (9 tests), CFSHermitianMomentConeExactTest (13), TwoTierCompactRadicalExactTest (4), CCDRRelaxationSelectionExactTest (2). No old tests are deleted or weakened. The32-test early focused run,24-test expanded batch and26-test strengthened batch passed. A complete1297-test clean verify then passed; the subsequent stronger CFS interval/counterexample has a13-test focused pass, and the final full clean verify after those two added tests passed1299 tests with zero failures/errors/skipped. The initial focused compile failure caused by three flow API misuses is preserved; it was fixed using the existing ListAlgebraInput/AlgebraFlow API, not bypassed.

New operations:8 under DAOJointModule,8 CFS operations plus1 geometry operation under CCDRFinitePath,3 under TwoTierTensorOperators: **20 new registrations**. Runtime catalog now has **2042 operations /83 owners**, coverage **2532 scoped concepts /112 descriptors /9 extension proposals**. These counts measure software inventory, not Standard Model derivation progress. Catalog and coverage are regenerated from actual runtime registrations.

Independent Python uses Fraction, reduced complex weights/connected-root proof, independently coded Fano/tensor products, literal2×2 Gaussian-rational pair products, and native-product associator support. It is a verifier, not a second production math engine. SymPy was checked and is absent; none was installed or required. Exact final test/check counts, exits, SHA256 source manifest and class-file target checks are in `Task057_verification_summary.json` and the evidence tree.

## G. Physical Standard Model status

| Requirement | Actual status after Task057 |
|---|---|
| Gauge group | Selected internal compact algebras constructed; physically admissible SM gauge group NOT DERIVED |
| Global group/quotient | Physical representation, centre/kernel and global periodicities unresolved |
| Colour | Selected octonionic stabilizer and actual complex triplets independently verified; physical selector and gauge identification missing |
| Weak isospin | Kinematic su(2) actions explicit; product/vacuum and multiplicity restrictions; SU(2)_L NOT DERIVED |
| Hypercharge | Free commuting charges analyzed conditionally; no physical generator/charge quantization derived |
| Fermions | Internal W⊕W⊕1⊕1 under chosen J; no particle identity or spacetime assignment |
| Chirality | Two-endpoint and factorization obstructions; no selected spinor/module map |
| Generations | No derived generation count; repeated internal modules are not generations |
| Anomalies | Nonzero cubic rules out one conditional all-left interpretation; no complete anomaly-free derived spectrum |
| Higgs | Existing ansatz remains an ansatz; no selected scalar representation/potential |
| Yukawas | No derived couplings or flavour matrices |
| Masses | No derived mass-generation/SSM see-saw inputs |
| Gauge interactions | Finite connections/actions retained; no selected physical gauge dynamics |
| Effective action | Finite spectral computations, not continuum SM Lagrangian |
| Continuum | Physical CDT/CST/CFS limits independently unresolved |
| Gravity | No derived Einstein/modified gravity with selected SM matter; EG remains conditional alternative |

## H. Progress assessment without misleading percentages

- **Infrastructure:** substantial exact native extension and reproducibility improvement; not itself physical progress.
- **Foundational geometry:** new CFS feasibility/global-B theorem, a proven finite-cap global action interval, an exact unrestricted-rank-one counterexample and local action control. CDT/CST physical continua not solved.
- **DA/O:** actual selected module decomposition and conjugacy resolved; compact multiplicity/product/chirality obstructions sharpened.
- **Two-Tier:** compact generalized operator candidates constructed and their binary defects retained; physical admissibility still open.
- **Six paths:** separate finite routes preserved; none upgraded to physical completion by shared algebra code.
- **Other layers:** several necessary-condition/underdetermination results; no full GFT/EPRL/TGFT/AS/TN/RVM/AQN physical derivation.
- **Physical SM:** still incomplete; the session eliminates particular unjustified shortcuts and strengthens exact algebra/variational foundations.

## I. Highest-value next mathematics

1. **Ambient multiplicity extension.** In DAOModuleDecomposition/HistoricalIdealInvariance and native C⊗H⊗O multiplication, solve for ambient G-skew,J-linear maps restricting to the triplet multiplicity action and satisfying D(xy)=(Dx)y+x(Dy), with the intended vacuum/e₄ fixing assumptions explicit. Current module nonclosure forbids pretending this is already done.
2. **Spacetime/internal map.** In CCDRFinitePath/FiniteCausalTriangulation/FiniteCausalSet and selected spinor data, construct a genuine Clifford bundle/module map and both fold boundary parities, then recompute left/right anomaly tensors. Do not relabel J as γ5.
3. **CFS beyond the proven cap interval.** In FiniteCausalFermionSystem, minimize S for C_b>7T⁴/(12V²), using B=2S+4D² and the positive B-gap. The twelve-point rational support already beats rank one at C_b≥100595T⁴/(49152V²). Determine the first transition and optimal support; the true global optimum is not known here.
4. **Two-Tier product/dynamics admissibility.** Use firstBinaryLeibnizDefect with full operator combinations, existing ternary support and a specified action/metric. Explain why an admissible class beyond ordinary derivations should be gauged; compact ternary symmetry alone is insufficient.
5. **Continuum separately by foundation.** Select a physical3+1 CDT ensemble with matter/refinement, an independent CST Lorentzian approximation/propagator, and a CFS vacuum/continuum action. Establish norm/observable convergence before transferring finite kernels into SSM.
6. **Constrained geometric relaxation.** Derive allowed residual geometries/constraints from actual field equations. Independent unconstrained isotropization loses the axis selector; prove a different constrained selector before using it for a fold.
7. **Downstream physical closures.** Specify the GFT/EPRL action and RG normalization, selected spectral algebra/real triple, RVM projection and QCD/PQ/binding functional. These are missing mathematical inputs, not work that can be honestly replaced by more catalog operations.

## Reproduction commands

From the extracted `algebraphysicsflows` source root, with a provisioned JDK17 and Maven3.9.x on PATH (or the workspace's existing `tools/java-env.sh` setup):

```bash
mvn -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
python3 -m unittest discover -s tools -p 'test_*.py' -v
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
python3 tools/generate_reference_fixtures.py --check
# For a Git checkout only (the ZIP intentionally excludes .git):
git diff --check
```

The ZIP excludes `.git`, `target` and Python caches but includes source, old/new evidence and the separate compiled JAR. The JAR is a Maven library artifact, not a dependency-free executable application. For incremental use, apply the patch to a separate clean714c64d checkout with `git apply --check` before `git apply`; this session only checks application in scratch and does not modify the user's older checkout. Use SHA256SUMS to verify downloaded artifacts. Reproduction needs no SymPy or new Java dependency. Legacy real-object API tests pass; migration of previously serialized Java objects was not tested, so no binary-serialization backward-compatibility claim is made.
