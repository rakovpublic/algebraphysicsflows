# NEW_ALGEBRAS_S98 — four AD-194 algebras and six extensions (T7736–T7748, T7811–T7825, T7836–T7845, T7856–T7864)

Each algebra is a `ConcreteAlgebra` subclass with executable predicates, instantiated in `ConcreteMathematics` in AD-194 order, discoverable by MathTool and exercised through `DAOModuleFlow.algebra98` (typed flow).

## EquivariantBifurcationAlgebra — `EquivariantBifurcation(Q)`

- operations (14): `crossing-classify`, `isotropy-lattice`, `isotypic-decomposition`, `kasner-circle-tidal-family`, `linear-only-branching`, `morse-index`, `operator-family`, `persistence`, `spectral-decomposition`, `spectral-flow`, `symmetric-standard-admissibility`, `symmetric-standard-branching`, `symmetric-standard-family`, `symmetric-standard-lyapunov-schmidt`
- laws: group closure / identity / inverse on the declared finite group; Γ-equivariance of the operator family; projector idempotence and completeness; spectral-flow additivity
- typed-flow evidence:
  - `isotropy-lattice`(3): `ISOTROPY_CENSUS[|Gamma| = 6: 4 conjugacy classes of subgroups (6 subgroups, enumeration complete by the maximal-subgroup join lemma); axial classes (dim Fix = 1) 2: [order 3, orbits [3], order 6, orbits [3]]; lattice inc`
  - `isotypic-decomposition`(3): `REDUCIBLE_OR_NOT_ABSOLUTELY_IRREDUCIBLE[|Gamma| = 6, dim 3, <chi,chi> = 2, dim Fix(Gamma) = 1, isotypic components (dim, <chi_W,chi_W>) [[2, 1], [1, 1]]]`

## SpectralTripleDeformationAlgebra — `SpectralTripleDeformation(Q)`

- operations (8): `algebra-problem`, `deformation-cohomology`, `hochschild-cohomology`, `q-carrier-deformation`, `representation-deformation`, `representation-problem`, `separability-certificate`, `two-point-problem`
- laws: d² = 0 on the deformation complex; Hochschild differential d² = 0; dimension bookkeeping H^k = ker − im; separability ⇒ HH^{≥1} = 0 (with trace-form certificate)
- typed-flow evidence:
  - `deformation-cohomology`(1): `DEFORMATION_COMPLEX[D_MODULI two-point R+R: dim C = (0, 1, 0), H^0 = 0, H^1 = 1, H^2 = 0 (unobstructed); local moduli dimension 1]`
  - `hochschild-cohomology`(1): `HOCHSCHILD[dual numbers: dim A = 2, center 2, HH^1 = 1 (Der 1 / Inn 0), HH^2 = 1]`
  - `hochschild-cohomology`(3): `HOCHSCHILD[M2(Q): dim A = 4, center 1, HH^1 = 0 (Der 3 / Inn 3), HH^2 = 0 (algebra rigid)]`
  - `representation-deformation`(3): `REPRESENTATION_DEFORMATION[M2(Q): H^1(A, End H) = 0 (derivations 3, inner 3, commutant 1); representation rigid]`

## ExceptionalLieRepresentationAlgebra — `ExceptionalLieRepresentation(Q)`

- operations (9): `carrier-branching`, `carrier-classification`, `carrier-subalgebra`, `exceptional-type`, `fundamental-of-dimension`, `highest-weight-module`, `jacobi-certificate`, `lie-dimension`, `weyl-dimension`
- laws: antisymmetry and Jacobi of the integral bracket (exhaustive); Weyl dimension = Freudenthal total; branching totals equal module dimension
- typed-flow evidence:
  - `jacobi-certificate`(2): `JACOBI_VERIFIED[E8: 2511496 unordered basis triples, 0 failures; antisymmetry failures 0; integral structure constants, max |c| = 6; Frenkel-Kac sign cocycle eps of S94]`

## EquivariantIndexAlgebra — `EquivariantIndex(Q)`

- operations (8): `dirac-index`, `equivariant-index`, `eta-boundary`, `figure-eight-cover`, `graph-geometry`, `graph-with-action`, `graph-with-boundary`, `spectral-flow-index`
- laws: index = V − E on graphs; Lefschetz localisation on fixed cells; free action ⇒ characters vanish off identity (−1 × Reg), never zero index
- typed-flow evidence:
  - `equivariant-index`(3): `EQUIVARIANT_INDEX_REGULAR_REPRESENTATION[figure-eight 3-cover: |Gamma| = 3, ordinary index -3, virtual index = -1 x Reg; characters vanish off identity (free action, no fixed cells); this does not imply zero ordinary ind`

## Six extensions (in place)

| algebra | op | task | carrier input |
|---|---|---|---|
| `ReductiveIncidenceInvariantAlgebra` | `kempf-certification-scope` | T7831 | existing |
| `TannakianReconstructionAlgebra` | `native-descent-scope` | T7825 | existing |
| `MatrixLieRepresentationAlgebra` | `carrier-embedding-branching` | T7844 | existing |
| `FiniteDiracModuliAlgebra` | `derived-carrier-constraints` | T7824 | existing |
| `SpinGeometryAlgebra` | `post-fold-spin-support` | T7862 | existing |
| `LocalBRSTCohomologyAlgebra` | `derived-mixed-anomaly` | T7863 | existing |
