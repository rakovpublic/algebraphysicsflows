# Task059 mathematical results

Scope: exact finite computations on the committed Task058 source
(`2ad883f3270054163a491df40c99a50da8938145`, parent `49d4fd89723af8c97e63787950e1c48c049aa73b`).
Nothing here derives the Standard Model, a continuum limit, a physical gauge
group, a chiral spinor bundle, or a selected CFS vacuum. The hard core
`chi -> 1` local asynchronous dimensional reduction remains a physical
hypothesis; no oscillating-crystallisation swap is used.

This task completes ledger item 4a (native 18-point mixed-measure regression)
and advances priority 4 (admissible mixed Two-Tier actions) by exactly
classifying the **compact** part of the solved binary/ternary operator spaces.
It does not repeat Task058's classifications: `Der(A)` dimension 26, centre 2,
the four 6-dimensional ideals, the ternary dimension 282, the
`gl(16) + Der` splitting, or the cyclic-shell calculation are used only as
inputs or cross-checks.

## 059-A. Native eighteen-point mixed CFS measure

### Construction

`FiniteCausalFermionSystem.mixedRankOneShellMeasure(V,T,q,epsilon)` builds an
18-atom rational-Hermitian measure through the existing `fromPauliTable` /
`ofHermitian` carrier. Rows are `[weight,a,vx,vy,vz]`.

- Six core atoms: one per Pauli axis sign, with
  `a = (T/V)/2`, `v = (+-1/2,0,0)` up to axis permutation, and weight
  `(1-epsilon)V/6`.
- Twelve shell atoms: cyclic permutations of `(0,+-1/2,+-q)`, again
  `a = (T/V)/2`, with weight `epsilon V/12`.

`epsilon = 0` recovers the six-point rank-one core; `epsilon = 1` recovers the
existing twelve-point `cyclicShellMeasure`. Valid inputs require `V > 0`,
`q >= 1/2`, `0 <= epsilon <= 1`; invalid inputs raise the framework's explicit
`MathFailure`.

The exact normalized action and boundedness functional are

```
S = (1-epsilon)^2 / 6
  + 2 epsilon (1-epsilon) (1+q^2) / 6
  + epsilon^2 S12(q),
B = 2 S + 4 (epsilon q^2)^2,
```

where `S12(q)` is the Task058 cyclic-shell curve. The middle term is the
ordered core-to-shell cross action; the shell determinant depth is
`epsilon q^2` after volume/trace normalization.

### Certified rational witness

For `V = T = 1`, `q = 17/21`, `epsilon = 14/15`:

| quantity | exact value |
|---|---|
| core weight (each of 6) | `1/90` |
| shell weight (each of 12) | `7/90` |
| action `S` | `7081/42525` |
| boundedness `B` | `1633738/893025` |
| depth `D` | `578/945` |

Thus `S < 1/6` and `B < 1111063201/600000000`, strictly improving the
Task058 twelve-point rational witness inside this restricted family. All 324
ordered pair actions are nonnegative; the cross term is
`(1-epsilon) epsilon (1+q^2)/6`; weights sum to one; and volume/trace scaling
is exact: `S -> (T^4/V^2) S`, `D -> (epsilon T^2/V) q^2`.

This is a **variational competitor family**, not a selected vacuum, not a
global optimum, and not an exact transition. The Task058 threshold-infimum
bound `(1168+360*sqrt(5))/1083` and the global transition question are not
re-derived or improved here.

### Implementation and test mapping

- Production: `FiniteCausalFermionSystem.mixedRankOneShellMeasure`.
- Registration: existing `CCDRFinitePathAlgebra`,
  `CCDRFinitePath.cfs-mixed-rank-one-shell` (`Vec(Q) -> FiniteCFSMeasure`).
- Native test: `CFSMixedMeasureExactTest` (7 methods): witness values, all-pair
  nonnegativity and cross term, exact weights, scaling, endpoint recovery, and
  invalid-input failure; one method runs the constructor through the typed
  `ConcreteMathematics` algebra transfer.
- Independent oracle: `tools/test_task059_independent.py` (3 methods) using
  `fractions.Fraction` and the Task057 Pauli/lagrangian oracles, including all
  324 pairs and the closed-form comparison over several `(q,epsilon)`.

Grade: **P3** exact machine-checked finite evaluation; **P4** only the scoped
statement "this 18-point family contains an exact rational measure with the
stated caps". No global optimality claim.

## 059-D. Compact structure of the Two-Tier operator classes

### Question and definitions

Task058 solved the ordinary binary derivations and the ternary
associator-preserving operators on the 128-dimensional rational Two-Tier
boundary, and proved `Der(A)` dimension 26, centre 2, ternary dimension 282
with a `gl(16) + Der` splitting. It explicitly left mixed and non-derivation
actions open.

Here the **coordinate-skew (compact-type) subspace** of a solved operator space
is `{X : X^T = -X}` for the standard Euclidean coordinate form. Each solved
operator is a direct sum of shift components `X_s` with
`X_s[r,c] = x[c]` at `r = c ^ s`; the skew condition is
`x_s[r] + x_s[r ^ s] = 0` on every column.

### Exact result

The native engine recomputes the structure constants of the compact-type
binary derivation subspace from the shift product rule. The certificate row is
`[dim, closed, derivedDim, centerDim, killingPositive, killingNegative,
killingZero]`.

| operator class | dim | closed | derived | centre | Killing inertia | abstract compact type |
|---|---|---|---|---|---|---|
| ordinary derivations `Der(A)` | 26 (Task058) | yes (Task058) | not recomputed here | 2 (Task058) | not recomputed here | used only as input |
| compact-type binary `k` | **13** | **yes** | **12** | **1** | `(0,12,1)` | **`u(1) + su(2)^4`** |
| ternary stabilizer | 282 (Task058) | yes (Task058) | not recomputed here | — | — | used only as input |
| compact-type ternary | **133** | **yes** | — | — | — | **`so(16) + u(1) + su(2)^4`** |

The binary compact certificate is exactly
`[13,1,12,1,0,12,1]`. The 133-dimensional compact ternary space is
`so(16)` (120) plus the compact binary derivations (13), using Task058's
verified block splitting; this is a corollary, not a new splitting theorem.
Both classes remain block-diagonal for the associator radical `N` and image
`W`; that no-mixed fact is Task058's ternary block-diagonality, independently
re-certified here on the derivation subspace (`mixedProjectionRank = 0`).

### Why the abstract type follows

The compact-type binary subspace is closed under the commutator (checked
exactly) and its Killing form has inertia `(0,12,1)`. The one-dimensional
radical of the Killing form is the centre, so the algebra is reductive:
`k = z(k) + [k,k]` with `z(k)` one-dimensional and `[k,k]` semisimple. The
restriction of the Killing form to `[k,k]` is negative definite, so `[k,k]` is
a compact semisimple Lie algebra of dimension 12. Every compact simple Lie
algebra of dimension at most 12 has dimension 3, 8 or 10; dimension 12
therefore forces four copies of `su(2)`. Hence `k` is abstractly
`u(1) + su(2)^4`. This is an abstract Lie-algebra type, not a physical gauge
group, not a complex structure, and not an admissible module action.

### Independent cross-checks

Two independent exact formulations agree:

1. structure constants in the engine's 26-dimensional derivation basis
   (Gram projection), and
2. structure constants directly in the 13-dimensional skew basis with global
   index mapping.

Both give dimension 13, closure true, derived 12, centre 1, Killing inertia
`(0,12,1)`, and reconstruction of every expanded bracket. A generic
rational-element computation of the centralizer rank gave 5, consistent with
`u(1) + su(2)^4`; the certificate itself does not use randomness. Independent
`X + X^T = 0` nullity over the full 128x128 operator spaces agrees with the
shift-wise nullspace count (13 and 133).

An earlier scratch modular computation had suggested that no nonzero compact
binary derivations exist. That scratch result was wrong (its nullspace routine
did not back-eliminate new pivots). The native exact computation above
supersedes it; no committed Task058 result is contradicted.

### What this does and does not exclude

- It exactly classifies the compact-type part of the solved **ordinary
  derivation** and **ternary stabilizer** spaces.
- It shows the compact derivations are not the Task058 compact **radical**
  operators (64 J-linear / 32 graded): those are supported on `N` and every
  graded direction has a nonzero binary defect, hence none is a derivation.
- It does **not** exclude non-derivation module/bimodule actions, non-standard
  inner products, complex-linear or `J`-compatible refinements, or larger
  admissibility laws. Those remain the open part of priority 4.

### Implementation and test mapping

- Production: `TwoTierAssociatorOperatorAlgebra` gains
  `binaryStructureCertificate`, `ternaryStructureCertificate`,
  `compactDerivationStructureCertificate`, and the shared exact helpers.
- Registration: existing `TwoTierAssociatorRegistration`, operations
  `TwoTierTensorOperators.binary-structure-certificate`,
  `...ternary-structure-certificate` and
  `...compact-derivation-structure-certificate`.
- Native tests: `TwoTierMixedActionNoGoExactTest` (5 methods), including a
  direct `X + X^T` nullity independent of the shift decomposition, the exact
  certificate rows, the `120 + 13 = 133` split, and all three operations
  through the typed engine.
- Independent oracle: none for the 282/128-dimensional solve; the engine's
  exact solver is the native source of truth, and the two independent
  structure-constant formulations plus the direct skew-nullity check provide
  the cross-validation.

Grade: **P3** exact native certificates; **P4** for the scoped compact
classification and its abstract-type deduction, with the explicit limits
above.

## Verification

Final Maven and Python evidence is recorded in
`docs/audit/AUTONOMOUS_RESEARCH_STATUS.json` and the Task059 ledger section.
The final source must pass the full `mvn -B -f groupimp/pom.xml
-DargLine=-Xmx2g clean verify` run, Python discovery, the three catalog
checks, and `git diff --check`. Do not claim the Standard Model is derived.
