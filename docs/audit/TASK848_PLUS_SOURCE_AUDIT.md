# Session 29 source audit (T848–T860)

**Input:** `fa9ab29deb56befdaa261e142964fb0a15df3f40`. **Output:** an uncommitted patch.

All new code follows the required chain: Algebra → registered operation → MathTool → typed flow. It uses no parallel registry, dispatcher, matrix package or flow framework.

## New registered operations

All three live in `CCDRFinitePathAlgebra` (registered after `cst-link-fibre-naturality-certificate`) and are implemented in `FiniteAlgebraFieldAction`.

| operation | flows | input | output | mathematical claim certified (finite scope) | impl. status |
|---|---|---|---|---|---|
| `g2-patch-holonomy-functor-certificate` | DAOModuleFlow | [s = ±1] | 8×8 rational rows | 848.A–F and H instances, T851 dimensions, P4 α = (1,−1) | IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED |
| `simplicial-canonical-monodromy-certificate` | DAOModuleFlow, TwoTierFlow | [d, m, vertex lists], d ≤ 4, m ≤ 4000 | [\|M\|, \|M^ab\|, generated-by-transpositions, has order 3, odd hinges, hinge rule holds, vertices, χ] | 848.G on the given complex | IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED |
| `fibre-functional-invariance-certificate` | DAOModuleFlow, TwoTierFlow | [t], 2 ≤ t ≤ 1000 | associator and commutator densities, scaling witness | 849.A/B | IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED |

## Rows of `g2-patch-holonomy-functor-certificate`

- **Row 0:** frame-free commutant, the Z(G₂) automorphism count, and the κ/γ automorphism checks on the actual Dixon table.
- **Rows 1–2:** tensorial and spinorial A₄/2T, showing the classes, fixed dimensions and centralisers.
- **Row 3:** the (3,2) inversion τ, showing S₃ and a centraliser of dimension 3.
- **Row 4:** the abelianisation coupling, giving su(3)_u = stab(u) for orientation s.
- **Row 5:** T851, with the antilinear dimension 0, linear dimension 18 and the class census.
- **Row 6:** S_sol, with stab(n) = 8, slice rotations inside SU(3)_n, Schur scalars 3 and the L_n sign.
- **Row 7:** α = (1,−1), α n = −n, α central, α an automorphism.

## Implementation notes

- The Dixon product used in row 0 is the native nonassociative `(a+bU)(c+dU) = (ac + bα(d)) + (ad + bα(c))U` table already in the repository. It is not replaced by matrix multiplication.
- Invalid inputs are rejected:
  - s ∉ {±1};
  - d ∉ [1, 4];
  - simplices with the wrong arity or repeated vertices;
  - more than 4000 simplices;
  - t outside [2, 1000];
  - non-integer entries.
- All arithmetic is exact rational.

## Tests

- **`Task848PlusSession29Test`** (3 tests):
  - all g2 rows for s = ±1;
  - the monodromy table ∂Δ³, ∂Δ⁵, octahedron, Möbius torus and Kuhn T²/T³/T⁴, with invalid-input cases;
  - fibre densities and the scaling witness, with invalid inputs;
  - registration and flow facades.
- **`Session29CrystallographyAuditTest`** (1 test): the 32-class three-fold census using the existing `PointGroup.CrystalClasses`.
- **`tools/test_task848_plus_independent.py`** (11 tests): independent Python recomputation using separate octonion, quaternion-pair, closure, nullspace and dual-graph code.

## Catalog and coverage

- 3 TSV rows were added.
- `sync_native_catalog.py` CONDITIONS and test mappings were updated.
- The totals are now 2447 operations, 86 builders and 2940 concepts.

## Not implemented

- A general (non-finite) proof checker. The general theorems are proved in `TASK848_PLUS_MATHEMATICAL_RESULTS.md`.
- The full-carrier Java implementation of T789.5 remains NOT_IMPLEMENTED (carried).
- The simplicial S_sol bundle with its refinement behaviour (OPEN).
