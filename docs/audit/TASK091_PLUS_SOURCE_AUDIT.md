# Tasks091–099 source, provenance and architecture audit

## Live source and historical reconciliation

The live branch resolved to8b82426a7495f52d3b8c828ab8704a1429e0f4e9, parentf1a50a4f27a65bf49158bee02c7b92b7b38a53a1. The clone was initially clean; older user checkouts were not modified. Complete available Git ancestry, parent diff inventory and public GitHub responses are retained in evidence/task091/. No shallow clone was used. No commit/push/reset/merge/history rewrite occurred; new work is uncommitted on local research/task091-plus.

All623 Task084 frozen manifest entries match the committed input. All11 source/test/tool/resource paths changed by f1a50a4f→8b82426a are in that matching manifest; no relevant changed file is outside it. The separately reported post-freeze six-factor/FRG scripts also match their recorded hashes. Thus no production/test/resource/tool byte change AFTER the reported1494-test snapshot is identified. This proves snapshot identity for the enumerated inputs, not that an old remote check verified8b82426a. A separate untouched clean Maven baseline freshly passed1494 tests/187 suites,0 failures/errors/skips,exit0,1494.642s on this HEAD.

Public branch metadata says protected=false. The detailed protection endpoint returned401, so authenticated rules were not inspected. Status API contains0 statuses; checks0 and Actions runs0 for the input SHA. There is no GitHub CI evidence to claim. Final remote resolution is separately retained in the verification summary.

## Original execution chain retained

`Algebra<T> → ConcreteAlgebra.binary/unary → OperationRegistration → ConcreteMathematics.mathTool → IAlgebraFlow/AlgebraFlow → DAOModuleFlow and TwoTierFlow`.

ConcreteMathematics already instantiates CCDRFinitePathAlgebra and registers it; MathTool/operation interfaces and carriers remain unchanged. Four operations extend existing owners, no new production class, registry, engine, rational/matrix arithmetic or six-path framework was introduced. Both typed facades execute the actual registration, not a static side channel. Native products remain the actual Cayley and Dixon/Z2 products. The shared private pair-potential helper avoids a duplicate multiplication implementation and preserves the old commutator operation.

## Every production addition

| Owner/method | Operation identifier | Facade method in BOTH facades | Function/limitation | Exact test / independent algorithm |
|---|---|---|---|---|
|`mathematics.numbers.FiniteDiracSpectralAction.semisimpleOddScalarChannels`|`CCDRFinitePath.semisimple-odd-scalar-channels`|`oddScalarChannels`|All factor-changing odd common-right channels for a supplied graded complex bimodule, with multiplicity labels/dimensions/charges; not same-factor adjoints, actual Ω rank, physical scalar selection or native algebra derivation|Task091SixFactorExactTest; independent endpoint enumeration and sparse matrix-unit Ω elimination|
|`mathematics.topology.FiniteAlgebraFieldAction.nativeAnticommutatorPotential`|`CCDRFinitePath.field-native-anticommutator-potential`|`nativeAnticommutatorPotential`|Actual native `||ab+ba||²` using declared coordinate norm; diagonal generally nonzero; O moment theorem not full-Dixon theorem|Task092NativeMatterExactTest on all six base/fibre inputs and14-point fibre; independent Fano/twisted-product controls; Task099 extra native nilpotent checker is post-freeze P2, not an additional JUnit claim|
|Same owner `nativeOrderThreeAutomorphism`|`CCDRFinitePath.field-native-order-three-automorphism`|`nativeOrderThreeAutomorphism`|Native order3 automorphism cycling quaternionic octonion axes in every coefficient block, commuting with actual twist; not selected physical weak/flavour symmetry|Task092NativeMatterExactTest separate six fields and mixed full128 coordinates; independent all64 O/all16384 Dixon basis products|
|Same owner `z2SexticFrgJet`|`CCDRFinitePath.finite-z2-gft-sextic-frg`|`finiteZ2GftSexticFrg`|Specified4-real-mode projection:3 betas,full Jacobian,generated octic; not closed flow, larger native-matter beta system or AS equivalence|Task092NativeMatterExactTest exact jet/old fixedpoint/pole/domain/shape/both facades; independent inverse-Hessian series with dual coefficients|

Integration edits are only `algebra.concrete.CCDRFinitePathAlgebra`, `algebraflow.imp.DAOModuleFlow`, `algebraflow.imp.TwoTierFlow`, the two owners above and native catalogue tooling/resources. `tools/sync_native_catalog.py` explicitly records new operation limits and correct test/source provenance. Runtime catalogue and coverage are regenerated, not manually padded:2121 operations/83 builders and2611 concepts/112 domains/9 extension proposals.

## Exact tests and independent controls

New JUnit suites:

- `groupimp/src/test/java/mathematics/numbers/Task091SixFactorExactTest.java`:13 tests, actual17/34-state descriptors, all mixed anomalies,detQ1/rank6,oddFO84,J/Γ/self-adjoint/first-order actual D,Ω2/18,rank4 singlet mass/trace polynomial,forbidden direct extra-pair mass,lockedQ rank4,common-kernel unimodularity repair,light30-state oddFO60/Ω12 and facade/invalid/sentinel controls.
- `groupimp/src/test/java/mathematics/numbers/Task092NativeMatterExactTest.java`:13 tests, native potentials/C3 on all six inputs, centered14-point O fibre,mixed full-Dixon covariance,both facades,sextic beta/Jacobian/octic and negative-domain controls.

All old tests remain unmodified; focused26/26 passed,0 failures/errors/skips,exit0. `tools/test_task091_independent.py` adds24 tests. It uses exact Fraction polynomial coefficients, independent sparse matrix-unit generation/elimination, Fano/twisted basis products and integer stabilizer-code tensors. Pole,heat-trace,fission,speed and ladder eigenvalue tests using floats are explicitly numerical controls of analytic formulae, not exact proofs. Full independent discovery passes178 tests (the final summary records exit/runtime).

Task099's `evidence/task091/check_centered_dixon_nilpotent.py` is a separate post-freeze exact certificate through the retained independent native twisted-product oracle. It verifies a unit square-zero native128-coordinate element and distinct centered zero-energy measures. Its hash and result are retained separately, without adding it retroactively to the626-entry tested native freeze or claiming a new candidate-specific Maven regression.

## Freeze, bytecode and failures

The626-entry source manifest includes all623 inherited native/pom/tool/resource/database inputs plus the two new JUnit sources and new independent tool. It matches the fast execution tree byte-for-byte before final clean verify. The final summary gives post-run comparison, full XML/logs/exit/runtime and Java class-file major versions. No frozen source changes after launch are permitted. Report/ledger/evidence edits after freeze are not represented as additional Java execution.

Development failures are preserved: the first baseline shell launcher referenced unavailable `/usr/bin/time` and did not execute Maven; the next local clone attempt used hardlinks across filesystems and failed, corrected with `--no-hardlinks`. The actual baseline used Python process timing/exit capture in a byte-identical fast clone. One independent expected left-determinant coefficient was initially mistyped6 instead of16; direct enumeration exposed it, the exact expected value was corrected, and the original failing log remains. An optional SymPy probe found it absent; no dependency was installed or assumed. A provenance-script path-prefix typo was corrected; it was not a build or scientific result. Native focused implementation passed on its first actual focused Maven run. Existing Log4j fallback and Java8 bootstrap/encoding warnings remain disclosed. Legacy diagnostic stdout includes `window=FAIL_3SIGMA`, `Jinside=false` and `Qinside=false`; these are not JUnit failures and do not validate empirical agreement. Green execution verifies the assertions actually present, not every historical interpretation printed by a test.

Actual runtime is Temurin17.0.21.1+2 and Maven3.9.11, with source/target1.8. Class-file major52 means Java8 bytecode, NOT an executed JDK8 runtime. No standalone javac substitutes for Maven verification. Final source patch replay and ZIP member/CRC verification belong to the outer delivery-integrity record.
