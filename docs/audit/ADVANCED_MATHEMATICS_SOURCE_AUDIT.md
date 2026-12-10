# Scoped source-code and repository audit — advanced mathematics campaign

Input: `18e735991e10028f7c858bfcf29b573fa4daf831`, `ccdr-derivation-audit`, 2026-12-10.

## Repository and build inventory

- A fresh single-branch clone was made from the requested remote; `git ls-remote` and local HEAD agreed at the input hash. The initial status, staged diff, unstaged diff and untracked set were empty. No existing checkout/user modifications were reset or cleaned. Recent commits were inspected (`18e7359`, `7cb265e`, `b7f906f`, `fa9ab29`).
- Maven POMs exist in `groupimp` and legacy `testjson`. The active documented build is `mvn -f groupimp/pom.xml ...`; this is the module extended and verified. Its Java source/target remains 8. No POM or dependency was changed. Existing JUnit 4 and Log4j dependencies are retained.
- Provisioned `/tmp/ccdr-java-toolchain/jdk/bin/java` and `/tmp/ccdr-java-toolchain/maven/bin/mvn` were checked directly rather than concluding absence from PATH. Java reported Temurin 17.0.21.1+2; Maven 3.9.11 required setting JAVA_HOME. Repository bootstrap/environment commands were executed. The untouched input compiled successfully with tests skipped; that is NOT described as a completed untouched full regression run.
- Required navigation documents were inspected, including README, MANUAL, CURRENT_ARCHITECTURE, MATHEMATICAL_OPERATION_MODEL, CONCRETE_ALGEBRAS, MATHEMATICS_COVERAGE, IMPLEMENTATION_STATUS, ADDING_MATHEMATICS, CCDR_SM_DERIVATION_VERIFICATION_REPORT, CRYSTALLOGRAPHY and both derivation ledgers. Large historical/generated documents were inspected in relevant sections rather than treated as implementation proof.

## Actual implementation and test sources inspected/reused

- `algebra/concrete/ConcreteAlgebra.java`: actual `closed`, `unary`, `binary`, `flat`, `unaryFlat`, registration/alias/partiality conventions. `Algebra`, `IAlgebraItem`, `IAlgebraFlow`, `ListAlgebraInput` and the default `ConcreteMathematics` initializer were inspected for execution and actual Algebra-instance identity.
- `RationalExteriorAlgebra` and `mathematics/linear/RationalExterior`: ordered masks, sparse support budgets, existing wedge/grade/reversion/insertion/map implementation reused rather than duplicated.
- `RationalMatrix` and `RationalMatrixFamily`: exact products, rank/nullspace, spectral operations, positive-shape constraint. Existing rational-vector/tensor constructors and shape/order conventions inspected. Zero-row/column sentinel matrices in rank-only calculations are explicit implementation devices; no fictitious chain group is counted.
- `MultivariatePolynomial` and `PolynomialDifferentialForm`: exact partials/products, coefficient and aggregate budgets, left insertion, parity conventions. BV reuses the existing graded-algebra coordinates; it explicitly does not reuse differential-form geometric pullbacks as odd-cotangent transformations.
- `DAOJointModuleDecomposition.commutant`: existing exact solver reused by the new finite operator wrapper, with its actual returned matrices checked. No duplicate commutant engine added.
- `RationalOctonion`, `RationalOctonionAlgebra`, `RationalDixonZ2Algebra` and their actual conversion/left-matrix registrations; the probe uses the actual `DixonZ2(Q).embed-octonion` alias, not a guessed conversion name.
- Existing specialized spin/Clifford and finite spectral test inventory was inspected, including native extended Clifford tests and `SelfAdjointTwoPointSpectralExactTest`. That pre-existing conditional eight-real-dimensional complex model is different from, and not replaced by, the supplied real-matrix carrier/two-dimensional counterexample added here.
- Actual cyclotomic implementation `RationalCyclotomic` supports bounded general orders, not merely the default order-12 builder. The new squarefree quadratic family does not claim to replace or newly implement cyclotomic arithmetic.
- Existing `NativePolynomialFormsTest`, `NativeTensorTest`, complete registration fixture and crystallography native-dispatch fixture were inspected for independent laws, interface selection and integration conventions.
- Every added production class and focused test was inspected after the initial test pass. Every new native registration is executed by the test-only flow fixture; six suites supply exact identities, domain failures, counterexamples and serialization/cross-category checks.

The full requested-category gap inventory is in `docs/ADVANCED_MATHEMATICS_CAMPAIGN_REPORT.md`; absence of an implementation is not inferred from documentation alone. The additions are deliberately scoped. Generic primitives are not counted as a complete specialized theory.

## Post-implementation source-audit findings and repairs

1. **BV zero-domain compatibility:** a zero first operand could bypass all parity terms and return a zero in the wrong coordinate domain. Added an explicit dimension check before the bracket loop, and a native-flow regression with two differently dimensioned zero elements.
2. **Bounded Connes output:** added a degree-4 output precheck before attempting degree-5 construction. The native regression asserts IMPLEMENTATION_FAILURE rather than returning a bogus zero.
3. **Higher-algebra candidates:** a degree-valid but non-Stasheff candidate must not be certified as admitting a strict A-infinity endomorphism. Strict-endomorphism verification now returns false when the underlying candidate fails its complete bounded identities.
4. **Twisted adjoint parity:** rejects mixed-parity Clifford elements; reverse-norm inversion checks both products and nonzero scalar norm. It is not a full Pin/Spin membership algorithm, and the report says so.
5. **Spectral *-closure:** checking only supplied non-self-adjoint generators can incorrectly certify order zero. With generator E12 and swapping orthogonal J, its opposite is again E12, but the adjoint E21 also belongs to the represented *-algebra and gives a nonzero commutator. The real-J check now includes every generator adjoint. A native assertion was added to the integrity suite; all 32 focused tests passed using isolated compiled override classes so the already running Maven target was not modified.
6. **Labels and bounds:** all new concrete carriers retain their mathematical context and explicit resource limits. Native BigInteger-to-index conversions are checked exact conversions, never silent truncations; caller-selected legacy generic interface types still have the pre-existing limitations documented by the repository.

An early full Maven run was superseded after the first repairs. The complete online run began before the last spectral *-closure repair and is labelled accordingly; its input hashes were preserved before either changed file was edited. The complete offline run recompiles/tests the final source, and its source snapshot is reported separately. No earlier successful run is attributed to later source bytes.

## Code-quality conclusions within this scope

- No empty mathematical methods, TODO skeletons, dummy result registrations, second registry/initializer/executor, new production unchecked casts or floating-point arithmetic were added.
- Finite outcomes are computed from actual algebraic data: DGA/HH/HC use exact ranks/nullspaces, Hopf laws use actual products/coproducts, pointed coherence is checked on every tuple, A-infinity checks actual higher-operation compositions, Heisenberg/Virasoro modes use occupation algebra rather than lookup answers. A quadratic field's degree two and a fixed example's central charge one are mathematical type/example parameters, not inferred physical dimensions.
- Sparse Clifford work and dense materialization have distinct caps. Operator positivity includes singular cases, not only positive leading minors. Unsupported irrational norms are undefined, not rounded. Moyal order is retained and mismatched truncations rejected. Fock boundary errors are exposed as a tested limitation rather than hidden by a claim that the finite truncation is a VOA.
- New finite real operators live in rational slices of real matrix algebras; the code/report do not assert Q is norm-complete. The simple two-point triple's first-order failure is intentional evidence, not an SM geometry.
- K0 is explicitly only a matrix projection-rank coordinate; no named KK placeholder was created. Bounded A-infinity is not labelled L-infinity. Ordinary Hopf and pointed braiding are not labelled quantum groups.
- Existing mathematical implementations, derivation ledgers/proof dependencies and the three crystallography builders were not modified. Their 210 registrations remain unchanged.

This is an automated source inspection and exact machine-testing campaign by Academia Co-scientist, not independent human mathematical review or formal verification.
