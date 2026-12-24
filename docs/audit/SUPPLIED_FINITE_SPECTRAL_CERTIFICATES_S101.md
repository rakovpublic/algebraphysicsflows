# Supplied finite spectral certificates — B8

## Domain and distinction from native fermions

Existing `FiniteComplexSpectralTriple` and `FiniteComplexRealStructure` supply actual operators on declared H=C^n,1<=n<=8, at most8 supplied represented generators. The operator domain is the entire finite Hilbert space. The triple constructor checks Hermiticity, grading and representation compatibility; J=UK has unitary U and the prescribed KO square. The new certificate requires matching dimensions and matching even/odd KO parity. KO dimension is supplied and its relations are checked; it is not claimed to be uniquely inferred from dimension or from degenerate D.

The source-native carrier, spacetime Spin action, compatible connection and analytic domain in T8360 are not manufactured by this finite model. Positive finite relation verification is real software, but it is neither a fermionic CAR module construction nor a native P7-to-A3 bridge. The B7 native missing-input route and its false positive-native-verifier flags are unchanged. No analytic index, anomaly cancellation or module descent follows from finite matrix dimensions.

## Existing production family, not another solver

`ComplexOperatorAlgebra` now exposes:

- `ComplexOperator(Qi).certify-real-triple`: actual typed finite triple and actual antiunitary -> `SuppliedFiniteSpectralCertificate`.
- `ComplexOperator(Qi).transport-real-triple-certificate`: valid typed certificate and matching unitary -> a child certificate with actual typed parent and transformed data.
- `ComplexOperator(Qi).certificate-relations-hold`: inspect the verified finite verdict; a valid failed-relation report returns false.

These operations retain the existing exact Gaussian-rational matrix arithmetic and `FiniteComplexRealStructure.verify`. They do not solve for a representation, Dirac modulus or general polynomial/ideal system. All production execution remains through the existing registrar, MathTool and AlgebraFlow. The existing catalog and operation-family sampler were extended in place.

## Exact checks

The certificate exports raw D,U,gamma,generators; residual matrices and zero/nonzero results for unitarity, J-square, Hermiticity, JD, gamma-square/Hermiticity, gamma-D/J-gamma, gamma-representation commutation, order zero and first order. Each residual is computed from the actual typed data. All-zero residuals must agree with the existing core verifier; disagreement is an implementation error, not a physical obstruction.

For the declared standard convention, epsilon=(+,+,-,-,-,-,+,+), epsilon_D=(+,-,+,+,+,-,+,+), and even epsilon_gamma=(+,-,+,-). These are conventions checked against matrices, not an assumed sign-pattern answer.

The tested star set includes each original generator and its adjoint. Order zero `[a,J b* J^-1]=0` is checked on every pair, as is `[[D,a],J b* J^-1]=0`. This covers the generated unital star algebra: commutation extends to words by the commutator product rule. Under order zero, the Leibniz identity `[D,aa']=[D,a]a'+a[D,a']` extends first order in its first argument; the commutator product rule extends it in the opposite-algebra argument. First order without order zero is not asserted to suffice. A noncommutative positive example has nonzero [D,a]; separate counterexamples fail first order or order zero, including a false-positive trap if adjoints were omitted.

## Unitary covariance is not descent or index transport

For a supplied unitary W:

`D'=W D W*`, `a'=W a W*`, `gamma'=W gamma W*`, **`U'=W U W^T`**.

Indeed `W(UK)W*=WU overline(W*)K=WUW^T K`. Replacing the final transpose with an adjoint is wrong for a genuine complex change of basis. The targeted phase example makes that mistake detectable through JD. Unitary conjugation takes every order-zero/first-order and grading residual to its conjugate and preserves zero/nonzero status. The child recomputes all finite relations, retains its typed parent and checks the actual transformed matrices; both positive and failed-relation reports retain their verdict. Transport depth is capped at8. This is finite coordinate covariance, not spatial-leaf transport, P7 module descent, a common-origin bridge or a sequential/direct analytic-index theorem.

## Validity, provenance and independent verification

A certificate is valid only if its complete frozen data, status, hypotheses, execution binding and parent/basis data agree with recomputation from its actual typed inputs. Validity can hold for a failed-relation report; positive acceptance additionally requires `finite_relations_hold=true`. Neither case enters STRICT as a native physical claim: provenance is always `PREMISE_SUPPLIED`, native module/verifier flags are false and `analytic_index_claimed=false`. Caller-supplied verdicts, raw hashes or fresh execution rebinding alone cannot establish those predicates.

The designated independent checker profile is `--profile supplied-finite-spectral`. It uses Python Fraction pairs, independently multiplies/conjugates matrices, rebuilds the adjoint-closed generator set and recomputes all residuals and unitary covariance from actual observations. It compares the emitted conclusions to those calculations, never imports them as expected-answer oracles. It also checks finite input bounds and the no-native/no-index firewall. Rebound-observation falsifiers are verifier controls, not production bytecode mutants.

Only packet-specific checks accompany implementation. Full focused/regression, all-area mutations and complete current-source release acceptance remain deferred and uncredited until the final phase.
