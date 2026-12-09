# Crystallography and solid-state mathematics

Three native builders add exact crystallography to the existing architecture. Each one is a `ConcreteAlgebra` with its carriers registered on the shared `MathTool`, and it executes through `Algebra` items and `AlgebraFlow`. There is no parallel registry, engine or flow.

| builder | main carrier | further carriers |
|---|---|---|
| `CrystalLatticeAlgebra` | `Lattice3` | `BravaisType`, `MillerIndex`, `VoronoiCell3` |
| `CrystalSymmetryAlgebra` | `SpaceGroup3` | `SymOp3`, `PointGroup3`, `CrystalStructure`, `ScatteringModel`, `DiffractionExperiment`, `DiffractionGeometry`, `Q(zeta_n)`, `PointGroupRep(Q)` |
| `CrystalPhysicsAlgebra` | `MaterialTensor3` | `PeriodicField`, `ForceConstantModel`, `PhononWavevector`, `DynamicalMatrix`, `CertifiedRealRoots`, `AnharmonicExpansion`, `Bicrystal`, `Dislocation` |

Scalars, vectors, matrices, tensors and polynomials reuse `Q`, `N`, `Z`, `Boolean`, `Vec(Q)`, `Mat(Q)`, `Tensor(Q)` and `Q[x]`. The mathematics lives in `groupimp/src/main/java/mathematics/crystallography/`.

## Conventions

- **Coordinates.** Direct-space vectors are fractional column vectors. Miller indices and reciprocal vectors are integral row vectors, and the pairing is `h·x` (cycles).
- **Lattices.** A lattice is an exact symmetric positive-definite rational metric `G`, so hexagonal cells are exact. A rational Cartesian basis `B` with `BᵀB = G` is optional.
  - `volume` and `handedness` need `B` or a rational `sqrt(det G)`. Otherwise they fail with `OPERATION_UNDEFINED`.
- **Reciprocal lattice.** It uses the crystallographic (cycles) convention `G* = G⁻¹`. The physics convention multiplies by `(2π)²`. That factor is documented but never applied numerically.
- **Bravais classification.**
  1. Reduce the basis with exact LLL.
  2. Compute the exact holohedry by enumerating short vectors.
  3. The holohedry order fixes the crystal system.
  4. Build an integral conventional cell from the symmetry axes. The centring is read from its index and coset.
  - Bravais types are returned as `N` indices into `BravaisType.ALL_SYMBOLS` (`aP, mP, mS, oP, oS, oI, oF, tP, tI, hR, hP, cP, cI, cF`).
- **Point groups.** A point group is a finite group of integral matrices in a lattice basis. The 32 classes are generated from ITA Hermann–Mauguin generators: a hexagonal basis for trigonal and hexagonal classes, a cubic basis otherwise. `crystal-class` and `crystal-class-index` use the order of `PointGroup.CrystalClasses.symbols()`.
- **Space groups.**
  - A space group is stored as coset representatives `(W,w)` modulo `Z³`, with centring translations included.
  - **Symmorphy.** A group is symmorphic iff a common origin solves `(W−1)p ≡ −w` modulo the translations. This is decided by Smith normal form in the primitive basis.
  - **Extension classes.** `H¹(P, R³/Z³)` is the group of Smith invariant factors of the Cayley-graph cocycle congruences.
  - Generator input for `space-group-generate` is a `k × 12` matrix whose rows are `(W row-major, w)`. `point-group-generate` takes `(3k) × 3` stacked generators.
- **Diffraction.**
  - The structure factor is `F(h) = Σ occ · f(s²) · exp(2πi h·x)`, computed exactly in `Q(ζ_N)` with `N ≤ 4096`.
  - Intensities are `F·F̄`. Neutron weights are rational constants. X-ray and electron weights are rational polynomials in `s² = |h|²/4`.
  - `powder-pattern` rows are `(|h|², sin²θ, multiplicity, multiplicity·I)` and need rational intensities.
  - Geometry uses `λ²`, and the incident `k0` must satisfy `|k0|² = 1/λ²`.
- **Lattice dynamics.**
  - The force-constant key is `i,j,R1,R2,R3`, in lattice coordinates. `Phi(j,i,−R) = Phi(i,j,R)ᵀ` is enforced.
  - The phase convention is `D(q) = Σ_R Phi(i,j,R) exp(2πi q·R)`, with mass matrix `diag(m) ⊗ G`.
  - The characteristic polynomial of the pencil comes from Faddeev–LeVerrier over `Q(ζ_N)` and must be rational. This holds for `N ∈ {1,2,3,4,6}`; other `N` fail.
  - Spectra are Sturm-isolated with exact multiplicities from Yun square-free factorisation. Rational roots are exact; irrational roots are certified intervals no wider than the tolerance.
  - `phonon-eigenvectors` returns a real basis `(Re, Im)` of the complex eigenspace, so the count is twice the complex multiplicity. It is implemented for `N | 4`.
- **Material tensors.**
  - The kind fixes the rank, variance and axial parity (pseudo-tensors pick up `det W`).
  - Invariance is decided under integral `W` in any frame metric, using the tensor's variance. `invariant-basis` solves the exact linear invariance equations, so its size is the number of independent constants.
  - Voigt maps, moduli and Young's modulus require an orthonormal frame (`G = I`). Moduli are returned as `(K_V, G_V, K_R, G_R, K_H, G_H)`.
- **Orientations and interfaces.** Rotations are rational orthogonal `Mat(Q)` values, and `quaternion-rotation` maps an integral quaternion to one. The CSL is `L ∩ RL` and the DSC is `L + RL`, both computed with integral kernel and image bases. `Σ = [L : CSL]`. `translation-state-count = [DSC : CSL] = Σ²`.
- **Dislocations.** The character index order is `edge, screw, mixed`.

## Exactness and partiality

No floating point is used. Every result is a rational, an integer, a cyclotomic number, or a certified rational interval.

Undefined mathematics raises `MathFailure(OPERATION_UNDEFINED)`. Examples: a nonsymmorphic `symmorphic-origin`, an irrational `cyclotomic-to-rational`, `d`-spacing at `h = 0`, or an Ewald test without `k0`.

Invalid members or shapes raise `INVALID_MEMBER`. Resource caps raise `IMPLEMENTATION_FAILURE`: 4096 grid points, cyclotomic order 4096, and tensor products up to dimension 144.

## Examples (all exercised by tests)

```java
ConcreteMathematics math=new ConcreteMathematics();
Lattice fcc=Lattice.fromConventional('F',new Rational[]{one,one,one,zero,zero,zero});
BravaisType t=math.flow(math.crystalLattices,Collections.singletonList(fcc))
        .<BravaisType>performAlgebraTransfer("bravais").<BravaisType>collectAlgebraItems().get(0).getResult();   // cF
VoronoiCell bz=math.crystalLattices.algebra().buildAlgebraItem(fcc)
        .<VoronoiCell>performAlgebraTransfer("brillouin-zone").perform().getResult();                         // 14 faces, 24 vertices, 36 edges
BigInteger sigma=math.crystalPhysics.bicrystals.buildAlgebraItem(new Rotations.Bicrystal(cubic,Rotations.fromQuaternion(5,1,1,1)))
        .<BigInteger>performAlgebraTransfer("MaterialTensor3.sigma").perform().getResult();                      // 7
```

Further regressions are in `CrystallographyExactTest` and `CrystallographyNativeTest`:

- **Lattices.**
  - Brillouin zones: sc 6/8/12, bcc 12/14/24, fcc 14/24/36, hexagonal 8/12/18 (faces/vertices/edges).
  - All 14 Bravais types are recovered from skewed primitive bases.
- **Space groups.**
  - P2₁/c: 0k0 with k odd and h0l with l odd are absent. P2/a is nonsymmorphic.
  - Im-3m has 96 representatives. The site (0,½,½) has multiplicity 6 and site symmetry of order 16.
  - Extension cohomology: `H¹` is `[2]` for 2, `[4]` for 4, `[2,2,2]` for 222 and 2/m, `[2,2]` for m-3m, and `[]` for −1 and −4.
- **Diffraction.** CsCl neutron: `F(100)=38`, `F(110)=72`, with exact powder rows.
- **Lattice dynamics.** In the diatomic chain the acoustic sum rule holds. The spectrum is `{0³, 21/5³}` at Γ and `{6/5³, 3³}` at X; q=⅓ and q=¼ give certified irrational roots.
- **Material tensors.** Invariant counts match Nye:
  - Elastic: 21/13/9/6/5/6/3.
  - Piezoelectric: −43m 1, 4mm 3, 6mm 3, 32 2, 1 18.
  - Gyration: 32 2, 1 6.
  - Pyroelectric: 10 polar classes.
- **Elasticity.** Isotropic λ=2, μ=3 gives K=4, G=3, E=36/5. Cubic (5,3,2) gives E100=11/4 and E111=66/13.
- **Coincidence-site lattices.** Σ is the odd part of `a²+b²+c²+d²`. The DSC determinant is `1/Σ` and there are `Σ²` translation states.
- **Fourier analysis.** The DFT inverse, Parseval and convolution identities hold exactly.
- **Representations.** Frobenius reciprocity and the dipole selection rule hold.

## Gaps (not implemented; reported honestly)

- **Space groups.** There is no full catalogue of the 230 space-group types with ITA settings and Wyckoff letters. Groups are generated from user-supplied generators and analysed exactly. Normalisers and affine equivalence classification of `H¹` orbits are also missing.
- **Representation theory.** Missing pieces:
  - space-group irreps and little-group projective representations;
  - full character tables (Burnside–Dixon);
  - splitting into Q-irreducibles beyond isotypic projectors for absolutely irreducible characters.
- **Lattice dynamics.**
  - Exact eigenvectors are only available when the phases lie in `Q(i)`.
  - There is no symmetry-tracked branch connectivity: `phonon-branches` lists sorted certified eigenvalue intervals along a path.
  - The anharmonic expansion is limited to finite Taylor coefficients (energy, couplings, translation invariance). There is no many-body anharmonic dynamics, thermal conductivity or self-energy.
- **Diffraction.** X-ray Gaussian (Cromer–Mann) form factors, Lorentz–polarisation and Debye–Waller factors are not built in, because they are transcendental. The user supplies polynomial weights.
- **Interfaces.** Irrational or incommensurate interfaces are out of scope. Rotations must be rational, and an irrational quantity raises a `MathFailure`.
- **Inputs.** Point and space groups are 3D only.

## Operation reference

Generated from `groupimp/src/test/resources/mathematics/concrete-catalog.tsv`. For an operation whose first operand is not the builder's main carrier, the flow alias is the full id.

### `CrystalLatticeAlgebra` (51 operations)

| id | flow alias | A | B | result | shape | partiality | interface |
|---|---|---|---|---|---|---|---|
| `Lattice3.from-metric` | `Lattice3.from-metric` | Mat(Q) | - | Lattice3 | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.from-cartesian-basis` | `Lattice3.from-cartesian-basis` | Mat(Q) | - | Lattice3 | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.metric` | `metric` | Lattice3 | - | Mat(Q) | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.cartesian-basis` | `cartesian-basis` | Lattice3 | - | Mat(Q) | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.volume-squared` | `volume-squared` | Lattice3 | - | Q | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.volume` | `volume` | Lattice3 | - | Q | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.handedness` | `handedness` | Lattice3 | - | Z | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.reciprocal` | `reciprocal` | Lattice3 | - | Lattice3 | SCALAR | TOTAL | IOneOperandOperation |
| `Lattice3.reciprocal-metric-cycles` | `reciprocal-metric-cycles` | Lattice3 | - | Mat(Q) | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.lll-reduced` | `lll-reduced` | Lattice3 | - | Lattice3 | SCALAR | TOTAL | IOneOperandOperation |
| `Lattice3.lll-reduction-matrix` | `lll-reduction-matrix` | Lattice3 | - | Mat(Q) | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.holohedry` | `holohedry` | Lattice3 | - | Mat(Q) | LIST | PARTIAL | ITransferFlatOperation |
| `Lattice3.holohedry-order` | `holohedry-order` | Lattice3 | - | N | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.transform` | `transform` | Lattice3 | Mat(Q) | Lattice3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `Lattice3.change-basis` | `change-basis` | Lattice3 | Mat(Q) | Lattice3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `Lattice3.supercell` | `supercell` | Lattice3 | Mat(Q) | Lattice3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `Lattice3.isometric` | `isometric` | Lattice3 | Lattice3 | Boolean | SCALAR | PARTIAL | ICustomResultOperation |
| `Lattice3.isometry-matrix` | `isometry-matrix` | Lattice3 | Lattice3 | Mat(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `Lattice3.contains` | `contains` | Lattice3 | Vec(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.length-squared` | `length-squared` | Lattice3 | Vec(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.cosine-squared-and-sign` | `cosine-squared-and-sign` | Lattice3 | Mat(Q) | Vec(Q) | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.d-spacing-squared` | `d-spacing-squared` | Lattice3 | Vec(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.sublattice-index` | `sublattice-index` | Lattice3 | Mat(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.quotient-representatives` | `quotient-representatives` | Lattice3 | Mat(Q) | Vec(Q) | LIST | PARTIAL | IUnsafeFlatOperation |
| `Lattice3.bravais` | `bravais` | Lattice3 | - | BravaisType | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.bravais-index` | `Lattice3.bravais-index` | BravaisType | - | N | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.bravais-system-index` | `Lattice3.bravais-system-index` | BravaisType | - | N | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.conventional-basis` | `Lattice3.conventional-basis` | BravaisType | - | Mat(Q) | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.conventional-multiplicity` | `Lattice3.conventional-multiplicity` | BravaisType | - | Q | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.bravais-holohedry-order` | `Lattice3.bravais-holohedry-order` | BravaisType | - | N | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.miller` | `miller` | Lattice3 | Vec(Q) | MillerIndex | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.miller-indices` | `Lattice3.miller-indices` | MillerIndex | - | Vec(Q) | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.miller-d-spacing-squared` | `Lattice3.miller-d-spacing-squared` | MillerIndex | - | Q | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.miller-normal-direction` | `Lattice3.miller-normal-direction` | MillerIndex | - | Vec(Q) | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.zone-axis` | `Lattice3.zone-axis` | MillerIndex | MillerIndex | Vec(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `Lattice3.plane-normal-cosine-squared-and-sign` | `Lattice3.plane-normal-cosine-squared-and-sign` | MillerIndex | MillerIndex | Vec(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `Lattice3.weiss-zone-law` | `Lattice3.weiss-zone-law` | MillerIndex | Vec(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.plane-of-directions` | `plane-of-directions` | Lattice3 | Mat(Q) | MillerIndex | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.wigner-seitz-cell` | `wigner-seitz-cell` | Lattice3 | - | VoronoiCell3 | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.brillouin-zone` | `brillouin-zone` | Lattice3 | - | VoronoiCell3 | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.face-count` | `Lattice3.face-count` | VoronoiCell3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.vertex-count` | `Lattice3.vertex-count` | VoronoiCell3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.edge-count` | `Lattice3.edge-count` | VoronoiCell3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.euler-characteristic-holds` | `Lattice3.euler-characteristic-holds` | VoronoiCell3 | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.fractional-volume` | `Lattice3.fractional-volume` | VoronoiCell3 | - | Q | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.cell-volume-squared` | `Lattice3.cell-volume-squared` | VoronoiCell3 | - | Q | SCALAR | TOTAL | ITransferOperation |
| `Lattice3.vertices` | `Lattice3.vertices` | VoronoiCell3 | - | Vec(Q) | LIST | TOTAL | ITransferFlatOperation |
| `Lattice3.relevant-vectors` | `Lattice3.relevant-vectors` | VoronoiCell3 | - | Vec(Q) | LIST | TOTAL | ITransferFlatOperation |
| `Lattice3.special-points` | `Lattice3.special-points` | VoronoiCell3 | - | Mat(Q) | SCALAR | PARTIAL | ITransferOperation |
| `Lattice3.cell-contains` | `Lattice3.cell-contains` | VoronoiCell3 | Vec(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
| `Lattice3.little-group-order` | `Lattice3.little-group-order` | VoronoiCell3 | Vec(Q) | N | SCALAR | PARTIAL | IUnsafeOperation |

### `CrystalSymmetryAlgebra` (87 operations)

| id | flow alias | A | B | result | shape | partiality | interface |
|---|---|---|---|---|---|---|---|
| `SpaceGroup3.symmetry-operation` | `SpaceGroup3.symmetry-operation` | Mat(Q) | Vec(Q) | SymOp3 | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.op-inverse` | `SpaceGroup3.op-inverse` | SymOp3 | - | SymOp3 | SCALAR | TOTAL | IOneOperandOperation |
| `SpaceGroup3.op-reduce` | `SpaceGroup3.op-reduce` | SymOp3 | - | SymOp3 | SCALAR | TOTAL | IOneOperandOperation |
| `SpaceGroup3.op-compose` | `SpaceGroup3.op-compose` | SymOp3 | SymOp3 | SymOp3 | SCALAR | TOTAL | ICustomResultOperation |
| `SpaceGroup3.op-apply` | `SpaceGroup3.op-apply` | SymOp3 | Vec(Q) | Vec(Q) | SCALAR | PARTIAL | ILeftProjectionOperation |
| `SpaceGroup3.op-apply-reciprocal` | `SpaceGroup3.op-apply-reciprocal` | SymOp3 | Vec(Q) | Vec(Q) | SCALAR | PARTIAL | ILeftProjectionOperation |
| `SpaceGroup3.op-linear-part` | `SpaceGroup3.op-linear-part` | SymOp3 | - | Mat(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.op-translation-part` | `SpaceGroup3.op-translation-part` | SymOp3 | - | Vec(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.op-rotation-order` | `SpaceGroup3.op-rotation-order` | SymOp3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.op-determinant` | `SpaceGroup3.op-determinant` | SymOp3 | - | Z | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.op-intrinsic-translation` | `SpaceGroup3.op-intrinsic-translation` | SymOp3 | - | Vec(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.op-screw-or-glide` | `SpaceGroup3.op-screw-or-glide` | SymOp3 | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.op-isometry-of` | `SpaceGroup3.op-isometry-of` | SymOp3 | Lattice3 | Boolean | SCALAR | TOTAL | IUnsafeOperation |
| `SpaceGroup3.point-group-generate` | `SpaceGroup3.point-group-generate` | Mat(Q) | - | PointGroup3 | SCALAR | PARTIAL | ITransferOperation |
| `SpaceGroup3.crystal-class` | `SpaceGroup3.crystal-class` | N | - | PointGroup3 | SCALAR | PARTIAL | ITransferOperation |
| `SpaceGroup3.crystal-class-index` | `SpaceGroup3.crystal-class-index` | PointGroup3 | - | N | SCALAR | PARTIAL | ITransferOperation |
| `SpaceGroup3.point-group-order` | `SpaceGroup3.point-group-order` | PointGroup3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.point-group-elements` | `SpaceGroup3.point-group-elements` | PointGroup3 | - | Mat(Q) | LIST | TOTAL | ITransferFlatOperation |
| `SpaceGroup3.group-axioms` | `SpaceGroup3.group-axioms` | PointGroup3 | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.centrosymmetric` | `SpaceGroup3.centrosymmetric` | PointGroup3 | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.laue-group` | `SpaceGroup3.laue-group` | PointGroup3 | - | PointGroup3 | SCALAR | PARTIAL | IOneOperandOperation |
| `SpaceGroup3.proper-subgroup` | `SpaceGroup3.proper-subgroup` | PointGroup3 | - | PointGroup3 | SCALAR | TOTAL | IOneOperandOperation |
| `SpaceGroup3.conjugacy-class-count` | `SpaceGroup3.conjugacy-class-count` | PointGroup3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.invariant-metric-basis` | `SpaceGroup3.invariant-metric-basis` | PointGroup3 | - | Mat(Q) | LIST | TOTAL | ITransferFlatOperation |
| `SpaceGroup3.point-group-extension-cohomology` | `SpaceGroup3.point-group-extension-cohomology` | PointGroup3 | - | N | LIST | TOTAL | ITransferFlatOperation |
| `SpaceGroup3.preserves-metric` | `SpaceGroup3.preserves-metric` | PointGroup3 | Lattice3 | Boolean | SCALAR | TOTAL | IUnsafeOperation |
| `SpaceGroup3.subgroup-of` | `SpaceGroup3.subgroup-of` | PointGroup3 | PointGroup3 | Boolean | SCALAR | TOTAL | ICustomResultOperation |
| `SpaceGroup3.point-group-conjugate` | `SpaceGroup3.point-group-conjugate` | PointGroup3 | Mat(Q) | PointGroup3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `SpaceGroup3.point-orbit` | `SpaceGroup3.point-orbit` | PointGroup3 | Vec(Q) | Vec(Q) | LIST | PARTIAL | ILeftProjectionFlatOperation |
| `SpaceGroup3.reciprocal-orbit` | `SpaceGroup3.reciprocal-orbit` | PointGroup3 | Vec(Q) | Vec(Q) | LIST | PARTIAL | ILeftProjectionFlatOperation |
| `SpaceGroup3.point-stabilizer` | `SpaceGroup3.point-stabilizer` | PointGroup3 | Vec(Q) | PointGroup3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `SpaceGroup3.little-co-group` | `SpaceGroup3.little-co-group` | PointGroup3 | Vec(Q) | PointGroup3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `SpaceGroup3.miller-family` | `SpaceGroup3.miller-family` | PointGroup3 | MillerIndex | MillerIndex | LIST | PARTIAL | ILeftProjectionFlatOperation |
| `SpaceGroup3.space-group-generate` | `SpaceGroup3.space-group-generate` | Mat(Q) | - | SpaceGroup3 | SCALAR | PARTIAL | ITransferOperation |
| `SpaceGroup3.representative-count` | `representative-count` | SpaceGroup3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.representatives` | `representatives` | SpaceGroup3 | - | SymOp3 | LIST | TOTAL | ITransferFlatOperation |
| `SpaceGroup3.point-group` | `point-group` | SpaceGroup3 | - | PointGroup3 | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.translation-lattice-basis` | `translation-lattice-basis` | SpaceGroup3 | - | Mat(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.quotient-is-point-group` | `quotient-is-point-group` | SpaceGroup3 | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.symmorphic` | `symmorphic` | SpaceGroup3 | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.symmorphic-origin` | `symmorphic-origin` | SpaceGroup3 | - | Vec(Q) | SCALAR | PARTIAL | ITransferOperation |
| `SpaceGroup3.screw-and-glide-operations` | `screw-and-glide-operations` | SpaceGroup3 | - | SymOp3 | LIST | TOTAL | ITransferFlatOperation |
| `SpaceGroup3.factor-system-cocycle-identity` | `factor-system-cocycle-identity` | SpaceGroup3 | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.extension-cohomology` | `extension-cohomology` | SpaceGroup3 | - | N | LIST | TOTAL | ITransferFlatOperation |
| `SpaceGroup3.compatible-with-lattice` | `compatible-with-lattice` | SpaceGroup3 | Lattice3 | Boolean | SCALAR | TOTAL | IUnsafeOperation |
| `SpaceGroup3.orbit` | `orbit` | SpaceGroup3 | Vec(Q) | Vec(Q) | LIST | PARTIAL | ILeftProjectionFlatOperation |
| `SpaceGroup3.multiplicity` | `multiplicity` | SpaceGroup3 | Vec(Q) | N | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.site-symmetry` | `site-symmetry` | SpaceGroup3 | Vec(Q) | SymOp3 | LIST | PARTIAL | IUnsafeFlatOperation |
| `SpaceGroup3.systematically-absent` | `systematically-absent` | SpaceGroup3 | Vec(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.equivalent-reflections` | `equivalent-reflections` | SpaceGroup3 | Vec(Q) | Vec(Q) | LIST | PARTIAL | ILeftProjectionFlatOperation |
| `SpaceGroup3.structure-lattice` | `SpaceGroup3.structure-lattice` | CrystalStructure | - | Lattice3 | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.site-count` | `SpaceGroup3.site-count` | CrystalStructure | - | N | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.expand-by-space-group` | `SpaceGroup3.expand-by-space-group` | CrystalStructure | SpaceGroup3 | CrystalStructure | SCALAR | PARTIAL | ICustomMemberOperation |
| `SpaceGroup3.invariant-under-space-group` | `SpaceGroup3.invariant-under-space-group` | CrystalStructure | SpaceGroup3 | Boolean | SCALAR | TOTAL | IUnsafeOperation |
| `SpaceGroup3.translation-equivalence` | `SpaceGroup3.translation-equivalence` | CrystalStructure | CrystalStructure | Vec(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `SpaceGroup3.structure-supercell` | `SpaceGroup3.structure-supercell` | CrystalStructure | Mat(Q) | CrystalStructure | SCALAR | PARTIAL | ICustomMemberOperation |
| `SpaceGroup3.experiment` | `SpaceGroup3.experiment` | CrystalStructure | ScatteringModel | DiffractionExperiment | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.structure-factor` | `SpaceGroup3.structure-factor` | DiffractionExperiment | Vec(Q) | Q(zeta_n) | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.intensity` | `SpaceGroup3.intensity` | DiffractionExperiment | Vec(Q) | Q(zeta_n) | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.powder-pattern` | `SpaceGroup3.powder-pattern` | DiffractionExperiment | Q | Mat(Q) | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.finite-crystal-amplitude` | `SpaceGroup3.finite-crystal-amplitude` | DiffractionExperiment | Mat(Q) | Q(zeta_n) | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.diffraction-geometry` | `SpaceGroup3.diffraction-geometry` | Lattice3 | Q | DiffractionGeometry | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.diffraction-geometry-with-incident` | `SpaceGroup3.diffraction-geometry-with-incident` | Lattice3 | Mat(Q) | DiffractionGeometry | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.bragg-sin-squared` | `SpaceGroup3.bragg-sin-squared` | DiffractionGeometry | Vec(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.on-ewald-sphere` | `SpaceGroup3.on-ewald-sphere` | DiffractionGeometry | Vec(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.limiting-sphere-reflections` | `SpaceGroup3.limiting-sphere-reflections` | DiffractionGeometry | - | Vec(Q) | LIST | PARTIAL | ITransferFlatOperation |
| `SpaceGroup3.cyclotomic-to-rational` | `SpaceGroup3.cyclotomic-to-rational` | Q(zeta_n) | - | Q | SCALAR | PARTIAL | ITransferOperation |
| `SpaceGroup3.cyclotomic-is-zero` | `SpaceGroup3.cyclotomic-is-zero` | Q(zeta_n) | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.cyclotomic-conjugate` | `SpaceGroup3.cyclotomic-conjugate` | Q(zeta_n) | - | Q(zeta_n) | SCALAR | TOTAL | IOneOperandOperation |
| `SpaceGroup3.cyclotomic-order` | `SpaceGroup3.cyclotomic-order` | Q(zeta_n) | - | N | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.trivial-representation` | `SpaceGroup3.trivial-representation` | PointGroup3 | - | PointGroupRep(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.vector-representation` | `SpaceGroup3.vector-representation` | PointGroup3 | - | PointGroupRep(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.axial-vector-representation` | `SpaceGroup3.axial-vector-representation` | PointGroup3 | - | PointGroupRep(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.determinant-representation` | `SpaceGroup3.determinant-representation` | PointGroup3 | - | PointGroupRep(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.mechanical-representation` | `mechanical-representation` | SpaceGroup3 | Mat(Q) | PointGroupRep(Q) | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.character` | `SpaceGroup3.character` | PointGroupRep(Q) | - | Vec(Q) | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.representation-dimension` | `SpaceGroup3.representation-dimension` | PointGroupRep(Q) | - | N | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.absolutely-irreducible` | `SpaceGroup3.absolutely-irreducible` | PointGroupRep(Q) | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `SpaceGroup3.direct-sum` | `SpaceGroup3.direct-sum` | PointGroupRep(Q) | PointGroupRep(Q) | PointGroupRep(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `SpaceGroup3.tensor-product` | `SpaceGroup3.tensor-product` | PointGroupRep(Q) | PointGroupRep(Q) | PointGroupRep(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `SpaceGroup3.intertwiners` | `SpaceGroup3.intertwiners` | PointGroupRep(Q) | PointGroupRep(Q) | Mat(Q) | LIST | PARTIAL | ICustomResultFlatOperation |
| `SpaceGroup3.restrict` | `SpaceGroup3.restrict` | PointGroupRep(Q) | PointGroup3 | PointGroupRep(Q) | SCALAR | PARTIAL | ICustomMemberOperation |
| `SpaceGroup3.induce` | `SpaceGroup3.induce` | PointGroupRep(Q) | PointGroup3 | PointGroupRep(Q) | SCALAR | PARTIAL | ICustomMemberOperation |
| `SpaceGroup3.isotypic-projector` | `SpaceGroup3.isotypic-projector` | PointGroupRep(Q) | Vec(Q) | Mat(Q) | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.character-multiplicity` | `SpaceGroup3.character-multiplicity` | PointGroupRep(Q) | Vec(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `SpaceGroup3.invariant-subspace` | `SpaceGroup3.invariant-subspace` | PointGroupRep(Q) | - | Vec(Q) | LIST | TOTAL | ITransferFlatOperation |
| `SpaceGroup3.selection-rule-allowed` | `SpaceGroup3.selection-rule-allowed` | PointGroup3 | Mat(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |

### `CrystalPhysicsAlgebra` (72 operations)

| id | flow alias | A | B | result | shape | partiality | interface |
|---|---|---|---|---|---|---|---|
| `MaterialTensor3.components` | `components` | MaterialTensor3 | - | Tensor(Q) | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.kind-index` | `kind-index` | MaterialTensor3 | - | N | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.transform` | `transform` | MaterialTensor3 | Mat(Q) | MaterialTensor3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `MaterialTensor3.invariant-under` | `invariant-under` | MaterialTensor3 | PointGroup3 | Boolean | SCALAR | TOTAL | IUnsafeOperation |
| `MaterialTensor3.symmetrize` | `symmetrize` | MaterialTensor3 | PointGroup3 | MaterialTensor3 | SCALAR | PARTIAL | ICustomMemberOperation |
| `MaterialTensor3.invariant-basis` | `invariant-basis` | MaterialTensor3 | PointGroup3 | MaterialTensor3 | LIST | PARTIAL | ICustomMemberFlatOperation |
| `MaterialTensor3.independent-constant-count` | `independent-constant-count` | MaterialTensor3 | PointGroup3 | N | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.stiffness-from-voigt` | `MaterialTensor3.stiffness-from-voigt` | Mat(Q) | - | MaterialTensor3 | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.compliance-from-voigt` | `MaterialTensor3.compliance-from-voigt` | Mat(Q) | - | MaterialTensor3 | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.isotropic-stiffness` | `MaterialTensor3.isotropic-stiffness` | Q | Q | MaterialTensor3 | SCALAR | PARTIAL | ICustomResultOperation |
| `MaterialTensor3.voigt` | `voigt` | MaterialTensor3 | - | Mat(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.invert-elastic` | `invert-elastic` | MaterialTensor3 | - | MaterialTensor3 | SCALAR | PARTIAL | IOneOperandOperation |
| `MaterialTensor3.elastic-positive-definite` | `elastic-positive-definite` | MaterialTensor3 | - | Boolean | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.bulk-shear-moduli` | `bulk-shear-moduli` | MaterialTensor3 | - | Vec(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.youngs-modulus` | `youngs-modulus` | MaterialTensor3 | Vec(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.stress-from-strain` | `stress-from-strain` | MaterialTensor3 | Mat(Q) | Mat(Q) | SCALAR | PARTIAL | ILeftProjectionOperation |
| `MaterialTensor3.elastic-energy-density` | `elastic-energy-density` | MaterialTensor3 | Mat(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.tensor-symmetric-part` | `MaterialTensor3.tensor-symmetric-part` | Mat(Q) | - | Mat(Q) | SCALAR | PARTIAL | IOneOperandOperation |
| `MaterialTensor3.tensor-antisymmetric-part` | `MaterialTensor3.tensor-antisymmetric-part` | Mat(Q) | - | Mat(Q) | SCALAR | PARTIAL | IOneOperandOperation |
| `MaterialTensor3.tensor-deviatoric-part` | `MaterialTensor3.tensor-deviatoric-part` | Mat(Q) | - | Mat(Q) | SCALAR | PARTIAL | IOneOperandOperation |
| `MaterialTensor3.tensor-invariants` | `MaterialTensor3.tensor-invariants` | Mat(Q) | - | Vec(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.principal-values` | `MaterialTensor3.principal-values` | Mat(Q) | - | CertifiedRealRoots | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.rotate-tensor` | `MaterialTensor3.rotate-tensor` | Mat(Q) | Mat(Q) | Mat(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `MaterialTensor3.isolate-real-roots` | `MaterialTensor3.isolate-real-roots` | Q[x] | Q | CertifiedRealRoots | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.root-table` | `MaterialTensor3.root-table` | CertifiedRealRoots | - | Mat(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.real-root-count` | `MaterialTensor3.real-root-count` | CertifiedRealRoots | - | N | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.negative-root-count` | `MaterialTensor3.negative-root-count` | CertifiedRealRoots | - | N | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.zero-root-count` | `MaterialTensor3.zero-root-count` | CertifiedRealRoots | - | N | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.fourier` | `MaterialTensor3.fourier` | PeriodicField | - | PeriodicField | SCALAR | PARTIAL | IOneOperandOperation |
| `MaterialTensor3.inverse-fourier` | `MaterialTensor3.inverse-fourier` | PeriodicField | - | PeriodicField | SCALAR | PARTIAL | IOneOperandOperation |
| `MaterialTensor3.field-norm-squared` | `MaterialTensor3.field-norm-squared` | PeriodicField | - | Q(zeta_n) | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.reciprocal-support` | `MaterialTensor3.reciprocal-support` | PeriodicField | - | N | LIST | TOTAL | ITransferFlatOperation |
| `MaterialTensor3.field-add` | `MaterialTensor3.field-add` | PeriodicField | PeriodicField | PeriodicField | SCALAR | PARTIAL | ICustomResultOperation |
| `MaterialTensor3.convolve` | `MaterialTensor3.convolve` | PeriodicField | PeriodicField | PeriodicField | SCALAR | PARTIAL | ICustomResultOperation |
| `MaterialTensor3.correlate` | `MaterialTensor3.correlate` | PeriodicField | PeriodicField | PeriodicField | SCALAR | PARTIAL | ICustomResultOperation |
| `MaterialTensor3.multiply-pointwise` | `MaterialTensor3.multiply-pointwise` | PeriodicField | PeriodicField | PeriodicField | SCALAR | PARTIAL | ICustomResultOperation |
| `MaterialTensor3.field-translate` | `MaterialTensor3.field-translate` | PeriodicField | Vec(Q) | PeriodicField | SCALAR | PARTIAL | ICustomMemberOperation |
| `MaterialTensor3.field-symmetry-action` | `MaterialTensor3.field-symmetry-action` | PeriodicField | Mat(Q) | PeriodicField | SCALAR | PARTIAL | ICustomMemberOperation |
| `MaterialTensor3.acoustic-sum-rule` | `MaterialTensor3.acoustic-sum-rule` | ForceConstantModel | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.impose-acoustic-sum-rule` | `MaterialTensor3.impose-acoustic-sum-rule` | ForceConstantModel | - | ForceConstantModel | SCALAR | PARTIAL | IOneOperandOperation |
| `MaterialTensor3.force-constants-symmetric` | `MaterialTensor3.force-constants-symmetric` | ForceConstantModel | SpaceGroup3 | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.at-wavevector` | `MaterialTensor3.at-wavevector` | ForceConstantModel | Vec(Q) | PhononWavevector | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.dynamical-matrix` | `MaterialTensor3.dynamical-matrix` | PhononWavevector | - | DynamicalMatrix | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.hermitian` | `MaterialTensor3.hermitian` | DynamicalMatrix | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.dynamical-characteristic-polynomial` | `MaterialTensor3.dynamical-characteristic-polynomial` | DynamicalMatrix | - | Q[x] | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.phonon-spectrum` | `MaterialTensor3.phonon-spectrum` | DynamicalMatrix | Q | CertifiedRealRoots | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.dynamically-stable` | `MaterialTensor3.dynamically-stable` | DynamicalMatrix | - | Boolean | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.phonon-eigenvectors` | `MaterialTensor3.phonon-eigenvectors` | DynamicalMatrix | Q | Vec(Q) | LIST | PARTIAL | IUnsafeFlatOperation |
| `MaterialTensor3.phonon-branches` | `MaterialTensor3.phonon-branches` | ForceConstantModel | Mat(Q) | Mat(Q) | SCALAR | PARTIAL | ILeftProjectionOperation |
| `MaterialTensor3.anharmonic-energy` | `MaterialTensor3.anharmonic-energy` | AnharmonicExpansion | Vec(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.anharmonic-translation-invariant` | `MaterialTensor3.anharmonic-translation-invariant` | AnharmonicExpansion | Vec(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.cubic-mode-coupling` | `MaterialTensor3.cubic-mode-coupling` | AnharmonicExpansion | Mat(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.quartic-diagonal-coupling` | `MaterialTensor3.quartic-diagonal-coupling` | AnharmonicExpansion | Mat(Q) | Q | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.quaternion-rotation` | `MaterialTensor3.quaternion-rotation` | Vec(Q) | - | Mat(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.rotation-cos-angle` | `MaterialTensor3.rotation-cos-angle` | Mat(Q) | - | Q | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.rotation-axis` | `MaterialTensor3.rotation-axis` | Mat(Q) | - | Vec(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.misorientation` | `MaterialTensor3.misorientation` | Mat(Q) | Mat(Q) | Mat(Q) | SCALAR | PARTIAL | ICustomResultOperation |
| `MaterialTensor3.disorientation` | `MaterialTensor3.disorientation` | Mat(Q) | PointGroup3 | Mat(Q) | SCALAR | PARTIAL | ICustomMemberOperation |
| `MaterialTensor3.bicrystal` | `MaterialTensor3.bicrystal` | Lattice3 | Mat(Q) | Bicrystal | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.csl-basis` | `MaterialTensor3.csl-basis` | Bicrystal | - | Mat(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.sigma` | `MaterialTensor3.sigma` | Bicrystal | - | N | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.dsc-basis` | `MaterialTensor3.dsc-basis` | Bicrystal | - | Mat(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.translation-state-count` | `MaterialTensor3.translation-state-count` | Bicrystal | - | N | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.boundary-plane-csl` | `MaterialTensor3.boundary-plane-csl` | Bicrystal | Vec(Q) | Mat(Q) | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.planar-sigma` | `MaterialTensor3.planar-sigma` | Bicrystal | Vec(Q) | N | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.frank-bilby` | `MaterialTensor3.frank-bilby` | Bicrystal | Vec(Q) | Vec(Q) | SCALAR | PARTIAL | ILeftProjectionOperation |
| `MaterialTensor3.dislocation` | `MaterialTensor3.dislocation` | Lattice3 | Mat(Q) | Dislocation | SCALAR | PARTIAL | IUnsafeOperation |
| `MaterialTensor3.dislocation-perfect` | `MaterialTensor3.dislocation-perfect` | Dislocation | - | Boolean | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.dislocation-character-index` | `MaterialTensor3.dislocation-character-index` | Dislocation | - | N | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.dislocation-energy-measure` | `MaterialTensor3.dislocation-energy-measure` | Dislocation | - | Q | SCALAR | TOTAL | ITransferOperation |
| `MaterialTensor3.glide-plane` | `MaterialTensor3.glide-plane` | Dislocation | - | Vec(Q) | SCALAR | PARTIAL | ITransferOperation |
| `MaterialTensor3.dislocation-reaction-favourable` | `MaterialTensor3.dislocation-reaction-favourable` | Lattice3 | Mat(Q) | Boolean | SCALAR | PARTIAL | IUnsafeOperation |
