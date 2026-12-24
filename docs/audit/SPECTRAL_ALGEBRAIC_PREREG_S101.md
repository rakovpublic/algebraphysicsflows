# Algebraic spectral integration preregistration — S101

Follow-up wave: T8254–T8262, revisiting these nine task IDs, not adding tasks to the170 allocation. Previous recovery: S101-SPECTRAL-WAVE-RECOVERY. Physical/source adoption and all author decisions remain unchanged.

## Reuse and exact representation

Extend the established mathematics.linear.SymmetricTensorSelection engine in place: sharp, characteristic polynomial, gcd/derivative chain, Sturm variations, Cauchy bound and polynomial matrix evaluation already exist. Use mathematics.calculus.Polynomial for Euclidean arithmetic. Do not introduce another root-isolation or matrix engine.

For rational positive-definite g and symmetric U, set A=g^-1U and q=squarefree(char(A)). Ordered distinct roots are exact pairs (q,(lo,hi]) with Sturm count1; no decimal approximation or irreducibility assumption. The characteristic derivative-gcd chain determines each root multiplicity.

Let D(A,t)=(q(A)-q(t)I)/(A-tI), interpreted as the polynomial divided difference, and let b(t)q'(t)=1 modulo q(t). Compute E(t)=D(A,t)b(t) modulo q(t), as explicit rational matrix coefficients. For each isolated root alpha, E(alpha) is the entire eigenspace projector. A selected projector is an exact finite sum of these matrix-polynomial evaluations, not a floating-point matrix or an arbitrary eigenbasis.

## Proof obligations

Self-adjointness in a positive metric gives a real diagonalizable A and q(A)=0. On a lambda-eigenvector D(A,alpha) is zero for lambda!=alpha and q'(alpha) for lambda=alpha. Thus E(alpha) is the unique g-orthogonal projector onto ker(A-alpha I), has rank equal to the multiplicity, and provides exact eigenspace spanning columns. This proves idempotence, g-adjointness, commutation, orthogonality/completeness and covariance. Sum whole clusters up to a certified cut; if a multiplicity block straddles the cut, return that whole cluster and Grassmann dimension r(d-r), never a rank-k choice.

## Bounds and frontier

Preserve spatial dimension1..32. Before arithmetic, input coefficient numerator/denominator bit lengths <=4096. Characteristic coefficient bit lengths <=131072. Default isolation partition budget16384; reduced positive budgets are allowed in the primitive for actual resource-policy boundary tests, not as physical parameters. Count each processed isolation interval. Report an explicit resource-limit result if a declared budget is exhausted, never an incomplete spectrum, scientific absence or mathematical no-go. These are declared computational bounds, not a claim that system memory/CPU has been exhausted.

## Actual checks required before acceptance

All positive production cases go through the existing NativeLocalDynamics.spectral-flag registered operation and MathTool typed flow. Execute Maven for irrational quadratic, irreducible cubic, repeated irrational blocks/tie cuts, mixed rational/algebraic spectra, zero/full cuts, metric covariance, signed zero-trace inputs, immutability and actual primitive-budget exhaustion. Preserve existing transition/reset/safeguard and S100 focused regressions.

Export actual operation/run/input/output records and the full rational coefficient/isolating-interval certificates. Independent Python uses Fraction arithmetic, determinant expansion for characteristic polynomials, polynomial residue identities for projector/eigen/metric-adjoint equations, independent Sturm counts/multiplicities, and semantic cut checks. It must not import Java expected values. General proofs above, not fixture counts, justify the mathematical implications.

No native update law, tensor transport, reset, source eigenframe adoption or P7 bridge follows from this work. Persist live ledgers/status/dependencies/frontiers and a new reproducible Git checkpoint after executing checks.
