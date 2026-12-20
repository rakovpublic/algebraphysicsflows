"""Synchronize native registration facts; preserve the separately authored survey."""
import argparse
import copy
import csv
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
DATABASE = ROOT / "mathematics-coverage.json"  # legacy name; stored sharded under mathematics-coverage/ (tools/coverage_store.py, S94 T7202)
import sys as _cs_sys; _cs_sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
MANIFEST = ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv"
DATE = "2026-12-08"
CRYSTALLOGRAPHY_SOURCES = {
    "CrystalLatticeAlgebra": ("Cx", "Lattice", "BravaisType", "MillerIndex", "VoronoiCell", "Diffraction", "CrystalStructure"),
    "CrystalSymmetryAlgebra": ("Cx", "SymmetryOperation", "PointGroup", "SpaceGroup", "CrystalStructure", "Diffraction", "Representation", "PeriodicField"),
    "CrystalPhysicsAlgebra": ("Cx", "MaterialTensor", "PeriodicField", "Phonons", "RealRoots", "Rotations", "Lattice", "SpaceGroup"),
}
OWNERS = {
    "DAOModuleDecompositionAlgebra": ("DAOJointModule", "Supplied rational representation: exact commutant, invariant blocks, positive-metric real/complexification and chosen-complex-module certificates, conjugate complex eigenspace projectors, rational chosen-J primitive projectors, linear/antilinear intertwiners and actual occupation product/vacuum residuals, plus finite action/trace diagnostics; J and physical Weyl matching remain inputs or unresolved"),
    "TwoTierAssociatorRegistration": ("TwoTierTensorOperators", "Exact binary and ternary tensor-derivation equations on the actual 128-dimensional rational boundary, with verified grading reduction and compact radical J-linear/graded operators tested separately against the actual binary Leibniz equation; no physical gauge identification"),
    "CCDRFinitePathAlgebra": ("CCDRFinitePath", "Six finite combinations, strip dynamics, incidence inversion, CFS jets/boundary germs/constraints, exact real PSD rank-one minima and real-support EL insertion certificates; actual octonion/Dixon field actions and scalar-base graph connections with separately checked product compatibility and supplied frame covariance; full rational-Hermitian C2 integration, moment-cone action and unrestricted boundedness certificates; optional occupancy-axis claim and fully isotropic relaxation tested by exact normalized box fold geometry; physical selection, continuum and SM derivation unresolved"),
    "CrystalLatticeAlgebra": ("Lattice3", "Exact rational-metric 3D lattices: reciprocal (cycles convention), LLL reduction, exact holohedry, Bravais classification with integral conventional cells, Miller indices/zones and exact Voronoi, Wigner-Seitz and Brillouin cells with face/edge/vertex data"),
    "CrystalSymmetryAlgebra": ("SpaceGroup3", "Affine symmetry operations, generated point groups and the 32 crystal classes, space groups modulo Z^3 with Smith symmorphy test, factor systems, H^1 extension classes, orbits/site symmetry/absences, crystal structures, exact cyclotomic structure factors, diffraction geometry and rational point-group representations; no full 230-group or Wyckoff catalogue"),
    "CrystalPhysicsAlgebra": ("MaterialTensor3", "Symmetry-aware material tensors and exact elasticity, finite-grid Fourier analysis, harmonic lattice dynamics with certified Sturm spectra, finite-order anharmonic coefficients, rational orientations, coincidence-site/DSC lattices and dislocation geometry"),
    "IntegralConeMapSpaceAlgebra": ("ConeMapSpace", "Additive lattices of retained cone maps and their integral homotopy quotient, with boundary intersection, torsion, class projection and representative squares"),
    "IntegralConeEquivalenceAlgebra": ("ConeEquivalence", "Integral equivalences between retained cones with opposite witnessed squares, both inverse homotopies, bounded retained-inverse solving, composition, typed actions and inverse integral maps"),
    "IntegralConeHomotopyAlgebra": ("ConeHomotopy", "Integral homotopies between retained cone maps, bounded integral solving and complete affine generators, exact witness composition, typed actions and explicit or solved contractions"),
    "IntegralConeChainAlgebra": ("ConeChain", "Typed integral chains on retained mapping cones, signed boundaries, constructive cycle classes, typed primitives and structural coordinate maps"),
    "IntegralConeCochainAlgebra": ("ConeCochain", "Typed integral cochains on retained mapping cones, coboundaries, constructive cocycle classes, typed primitives, shifted structural maps and integral pairing"),
    "IntegralChainConeMapAlgebra": ("ChainConeMap", "Maps between integral mapping cones retaining a homotopy-commutative square, chosen witnesses, associative composition and natural integral homology/cohomology maps"),
    "IntegralChainMappingConeAlgebra": ("ChainCone", "Integral mapping cones of full simplicial quotient chain maps, with signed block boundaries, constructive homology and cohomology, and exact integral comparison sequences"),
    "SimplicialChainEquivalenceAlgebra": ("ChainEquivalence", "Integral chain equivalences with retained opposite maps and both inverse homotopies, supplied-data validation, witness composition and typed actions"),
    "SimplicialChainMapClassAlgebra": ("ChainMapClass", "Integral chain-homotopy classes with full labelled endpoints, additive arithmetic, direct composition, deterministic representatives and functorial integral maps"),
    "SimplicialChainMapSpaceAlgebra": ("ChainMapSpace", "Integral chain maps between full labelled simplicial pairs, additive homotopy classes with torsion, representative maps, and functorial precomposition/postcomposition actions"),
    "SimplicialChainHomotopyAlgebra": ("ChainHomotopy", "Integral homotopies between full simplicial chain maps, with checked witnesses, bounded Smith solving, complete affine solution generators, composition and typed fillings"),
    "SimplicialChainMapAlgebra": ("ChainMap", "Arbitrary integral degree-zero chain maps between labelled simplicial pairs, with checked degree matrices, additive composition, typed actions and induced integral maps"),
    "SimplicialCollapseSequenceAlgebra": ("CollapseSequence", "Ordered compatible elementary-collapse sequences, greedy reduction, exhaustive bounded collapse search and composite integral chain/cochain witnesses"),
    "SimplicialCollapseAlgebra": ("SimplicialCollapse", "Compatible elementary free-face collapses of labelled pairs, with integral chain retractions, explicit chain/cochain homotopies and inverse homology/cohomology maps"),
    "SimplicialSubdivisionAlgebra": ("SimplicialSubdivision", "Barycentric subdivisions of labelled pairs with face dictionaries, functorial maps, signed chain operators, chain/cochain inverse witnesses and integral comparison maps"),
    "SimplicialHomotopyEquivalenceAlgebra": ("HomotopyEquivalence", "Simplicial pair homotopy equivalences from supplied paths or strong collapses, with absolute strong-type decisions through core isomorphisms and inverse integral maps"),
    "SimplicialHomotopyPathAlgebra": ("HomotopyPath", "Finite supplied paths of contiguous simplicial pair maps, chronological concatenation and accumulated integral chain/cochain prisms"),
    "SimplicialHomotopyAlgebra": ("SimplicialHomotopy", "Explicit integral prism witnesses for contiguous absolute and relative simplicial maps, with dual cochain operators"),
    "BooleanAlgebra": ("Boolean", "Boolean truth values, lattice operations, and exact 0/1 scalar encodings"),
    "NaturalSemiring": ("N", "Nonnegative arbitrary precision integers with addition, multiplication, and exact 0/1 Boolean decoding"),
    "IntegerRing": ("Z", "Arbitrary precision integers with ring operations, truncated quotient, and exact 0/1 Boolean decoding"),
    "RationalField": ("Q", "Canonical exact rational field with exact 0/1 Boolean decoding"),
    "PrimeField": ("Z/5Z", "Residues in the default prime field F5; configurable exactly checked prime int modulus with exact 0/1 Boolean decoding"),
    "ResidueRing": ("Z/6Z", "Residue ring modulo six by default; configurable arbitrary-precision modulus greater than one with exact 0/1 Boolean decoding"),
    "RationalComplexField": ("Q(i)", "Pairs of rational coordinates; a proper subfield of the complex numbers with exact 0/1 Boolean decoding"),
    "RationalImaginaryAlgebra": ("iQ", "Pure imaginary rational scalars coefficient*i, with exact rational, complex, quaternion, octonion and Boolean relations"),
    "RationalOctonionAlgebra": ("O(Q)", "Rational Cayley division algebra with exact nonassociative product, norm, inverse and canonical subalgebras"),
    "RationalDixonZ2Algebra": ("DixonZ2(Q)", "Exact 64-coordinate crossed product (Q(i) tensor H(Q) tensor O(Q)) semidirect C2 with the canonical octonion grading action"),
    "RationalTwistedHahnMalcevNeumannAlgebra": ("HMN(H(Q);Z,sigma,1)", "Exact H(Q)(t) rational-function division subring embedded in the twisted Hahn-Mal'cev-Neumann completion with sigma=Ad(i), G=Z and tau=1"),
    "RationalTwistedLatticeAlgebraFamily": ("HMN(H(Q);Z^N,sigma,tau)", "Finite-support H(Q)-valued skew group algebra on lexicographically ordered runtime-rank Z^N with an alternating sign 2-cocycle and conditional BSM1 endomorphism"),
    "RationalCyclotomicAlgebra": ("Q(zeta_12)", "Exact cyclotomic field arithmetic modulo Phi_12 with selected Q(i) and decimal-evaluation bridges"),
    "RationalQuaternionAlgebra": ("H(Q)", "Hamilton's noncommutative division algebra with four rational coordinates, exact rational three-dimensional rotations, and exact 0/1 Boolean decoding"),
    "RationalVectorSpace": ("Q^2", "Fixed-dimensional rational vectors; default dimension two"),
    "RationalMatrixAlgebra": ("Mat2(Q)", "Fixed positive-dimensional square rational matrices; default dimension two, with zero/identity Boolean decoding"),
    "RationalVectorFamily": ("Vec(Q)", "Finite rational vectors of varying nonnegative dimensions with checked partial dimension-sensitive operations"),
    "RationalMatrixFamily": ("Mat(Q)", "Positive rectangular rational matrices with shape-checked operations and exact row-reduction bases"),
    "IntegerVectorFamily": ("Vec(Z)", "Finite integer coordinate vectors with retained nonnegative dimension"),
    "IntegerMatrixFamily": ("Mat(Z)", "Exact matrices between finite free integer modules, including zero-sized shapes and constructive Smith witnesses"),
    "RationalAffineSpaceAlgebra": ("Affine(Q)", "Canonical affine solution sets of finite rational linear systems, including empty sets with retained ambient dimension"),
    "RationalTensorAlgebra": ("Tensor(Q)", "Dense finite rational coordinate tensors with explicit nonnegative axis dimensions, standard coordinate contraction, and scalar 0/1 Boolean decoding"),
    "RationalExteriorAlgebra": ("Exterior(Q)", "Sparse graded exterior elements over standard oriented rational coordinate spaces with retained ambient dimension"),
    "RationalPolynomialRing": ("Q[x]", "Finite univariate polynomials with canonical rational coefficients and exact constant 0/1 Boolean decoding"),
    "RationalMultivariatePolynomialAlgebra": ("Poly(Q)", "Sparse exact rational polynomials with an explicit ordered positive input dimension"),
    "RationalPolynomialMapAlgebra": ("PolynomialMap(Q)", "Ordered tuples of exact rational polynomials representing maps between explicit positive coordinate dimensions"),
    "PolynomialDifferentialFormAlgebra": ("PolynomialForm(Q)", "Mixed-degree differential forms with rational polynomial coefficients in standard positive-dimensional coordinate spaces"),
    "PolynomialCellAlgebra": ("PolynomialCell(Q)", "Rational polynomial parametrizations of positively oriented real unit cubes, including explicit point cells"),
    "PolynomialChainAlgebra": ("PolynomialChain(Q)", "Finite rational formal sums of polynomial cells with a retained ambient dimension and integer degree"),
    "RationalFunctionField": ("Q(x)", "Formal univariate rational functions over Q, normalized to coprime polynomials with monic denominator and exact 0/1 Boolean decoding"),
    "IntegerSetAlgebra": ("FiniteSet(Z)", "Finite integer sets under canonical equality, with polynomial optimization over explicit feasible sets"),
    "RationalSampleAlgebra": ("Sample(Q)", "Finite ordered rational samples retaining repeated observations"),
    "FiniteProbabilityAlgebra": ("FiniteDistribution(Z)", "Finite integer distributions with exact nonnegative rational masses summing to one"),
    "FiniteMarkovAlgebra": ("FiniteMarkov(Z)", "Exact rational stochastic kernels between explicit finite integer state sets, including empty source sets"),
    "FiniteSimplicialAlgebra": ("FiniteComplex", "Finite abstract simplicial complexes with integer labels, unreduced integral homology types and coefficient-specific Betti numbers"),
    "AbelianGroupTypeAlgebra": ("AbelianGroupType", "Canonical finitely generated abelian-group isomorphism types, with free rank and cyclic torsion invariant factors"),
    "PresentedAbelianGroupAlgebra": ("PresentedAbelianGroup", "Quotients of finite free integer modules by retained relation matrices, with explicit Smith-coordinate maps"),
    "AbelianGroupElementAlgebra": ("AbelianGroupElement", "Elements of retained finitely presented abelian groups, with canonical finite residues and free integer coordinates"),
    "AbelianGroupHomomorphismAlgebra": ("AbelianGroupHomomorphism", "Relation-respecting homomorphisms between retained abelian presentations with canonical Smith-coordinate matrices"),
    "IntegralHomologyAlgebra": ("IntegralHomology", "Constructive integral homology in one degree, retaining consecutive boundaries, an integral cycle basis and a quotient presentation"),
    "FiniteSimplicialMapAlgebra": ("SimplicialMap", "Total simplex-preserving vertex maps between labelled finite complexes, with oriented integral chain matrices and induced homology maps"),
    "RelativeSimplicialAlgebra": ("RelativeComplex", "Labelled simplicial pairs with integral quotient chains, constructive relative homology and long exact sequence maps"),
    "RelativeSimplicialMapAlgebra": ("RelativeMap", "Simplicial maps of labelled pairs with bounded isomorphism search, functorial integral relative homology and natural long exact sequence maps"),
    "SimplicialCoverAlgebra": ("SimplicialCover", "Ordered two-subcomplex covers with constructive integral homological and cohomological Mayer-Vietoris sequences, direct sums and simplicial excision maps"),
    "SimplicialCoverMapAlgebra": ("CoverMap", "Maps of ordered two-subcomplex covers with covariant homology, contravariant cohomology, natural Mayer-Vietoris sequences and excision diagrams"),
    "SimplicialCochainAlgebra": ("SimplicialCochain", "Homogeneous integral simplicial cochains with coboundary, cup products, constructive cohomology and contravariant pullbacks"),
    "SimplicialChainAlgebra": ("SimplicialChain", "Homogeneous integral simplicial chains with boundary, pushforward, Kronecker pairing and cap products inducing homology maps"),
    "RelativeSimplicialChainAlgebra": ("RelativeChain", "Integral quotient chains on labelled pairs with connecting cycles, pairing, absolute-cochain action and relative-cochain cap products into absolute homology"),
    "RelativeCapProductAlgebra": ("RelativeCap", "Integral relative cap products with independently supplied cochain and target subcomplexes, retaining a chain context and inducing homology and cohomology maps"),
    "RelativeSimplicialTripleAlgebra": ("RelativeTriple", "Nested labelled simplicial triples with constructive integral homology and cohomology exact sequences and typed connecting representatives"),
    "RelativeSimplicialTripleMapAlgebra": ("TripleMap", "Simplicial maps preserving both nested subcomplexes, with covariant homology, contravariant cohomology and natural exact-sequence diagrams"),
    "RelativeSimplicialCochainAlgebra": ("RelativeCochain", "Integral cochains on labelled pairs with relative cup products, constructive cohomology and natural long exact sequences"),
    "FiniteIntegerRelationAlgebra": ("FiniteRelation(Z,Z)", "Finite-support relations on the actual registered integer Algebra"),
    "FiniteIntegerFunctionAlgebra": ("FiniteFunction(Z,Z)", "Total maps between explicit finite integer sets, preserving declared domain and codomain"),
    "FiniteCategoryAlgebra": ("FiniteCategory", "Finite categories with integer object/arrow labels and exhaustively checked composition tables"),
    "FiniteFunctorAlgebra": ("FiniteFunctor", "Covariant functors between validated finite category tables with total object and arrow maps"),
    "FiniteNaturalTransformationAlgebra": ("FiniteNaturalTransformation", "Natural transformations between parallel finite functors with every naturality square checked"),
    "FiniteEquivalenceAlgebra": ("FiniteEquivalence", "Finite adjoint equivalences with explicit quasi-inverse, unit, counit and checked triangle identities"),
    "FiniteAdjunctionAlgebra": ("FiniteAdjunction", "Adjunctions of finite category tables with checked unit/counit and constructive finite adjoint search"),
    "FiniteConeAlgebra": ("FiniteCone", "Validated cones over finite diagrams with bounded exhaustive limit construction and unique-factorization checks"),
    "FiniteCoconeAlgebra": ("FiniteCocone", "Validated cocones over finite diagrams with bounded exhaustive colimit construction through opposite categories"),
    "SymmetricGroup": ("S3", "Symmetric group on the zero-based labels 0,1,2; configurable fixed nonnegative degree"),
}
# Session 31 extension campaign. These are bounded executable scopes, not claims of complete theories.
ADVANCED = {
    "RationalCliffordAlgebra": ("Clifford(Q,diag)", "Exact diagonal rational Clifford family, n<=20, degenerate forms allowed; sparse geometric/exterior/contraction products, involutions, isometries, center and regular matrices (n<=8); not arbitrary rings or minimal spinors", "linear/RationalClifford", "AdvancedCliffordExactTest"),
    "FiniteGroupHopfAlgebra": ("FiniteGroupHopf(Q)", "Validated finite group algebras Q[G] and function duals Q^G, order<=32; exact coproduct/counit/antipode and basis-exhaustive bialgebra and Hopf laws through order 8; no quantum enveloping algebra", "structures/FiniteGroupHopf", "AdvancedHopfCyclicExactTest"),
    "ExteriorDifferentialAlgebra": ("ExteriorDGA(Q)", "Exterior DGAs over Q, at most 8 degree-one generators; supplied degree+1 derivation checked for square zero, CE ghost BRST, cohomology representatives, Grassmann differentiation and Berezin integration; no antighost sector", "linear/ExteriorDifferentialElement", "AdvancedGaugeExactTest"),
    "RationalOperatorAlgebra": ("Operator(Q)", "Rational matrices inside finite real operator algebras, dimension<=8; adjoints, positivity, density states, partial exact norm squared, special Jordan product, commutants, projection K0 coordinate and supplied finite real spectral triples; not norm-complete over Q or infinite-dimensional", "linear/RationalOperator", "AdvancedOperatorDeformationExactTest"),
    "TruncatedMoyalAlgebra": ("Moyal(Q[q,p],h)", "Canonical one/two-pair Poisson brackets and exact real-formal multi-index Moyal product modulo h^(N+1), N<=6, coefficient degree<=32 and terms<=256; Poisson maps, Casimirs, affine canonical pullbacks and inverses; no nonlinear uncorrected covariance, all-orders or general Poisson-manifold quantization", "calculus/TruncatedMoyal", "AdvancedOperatorDeformationExactTest"),
    "RationalQuadraticField": ("QuadraticField(Q)", "Exact squarefree quadratic fields Q(sqrt(d)), d!=0,1, |d|<=10^6; arithmetic, inversion, trace, norm, minimal polynomials, Galois conjugation and faithful regular matrix embeddings; no arbitrary splitting fields", "numbers/RationalQuadratic", "AdvancedOperatorDeformationExactTest"),
    "FiniteHochschildAlgebra": ("HochschildChain(Q[G])", "Normalized Hochschild mixed complexes for rational group algebras |G|<=4, chains through degree 4; b, Connes B and HH/ordinary HC dimensions through degree 3 from exact matrix ranks; no general induced maps or reduced theory", "structures/FiniteHochschildChain", "AdvancedHopfCyclicExactTest"),
    "PolynomialBVAlgebra": ("PolynomialBV(Q)", "Exact polynomial odd cotangent BV algebra with <=8 even/odd pairs and <=4096 terms; odd antibracket, square-zero Laplacian, classical master equation, rational-specialized QME residual and Hamiltonian differential; no QFT anomaly claim", "calculus/PolynomialBV", "AdvancedGaugeExactTest"),
    "PointedBraidedAlgebra": ("PointedBraided(Q,Zn)", "Split rational pointed cyclic categories of order<=8 with supplied scalar associator and braiding; exhaustive pentagon/hexagon, simple Hom/fusion multiplicities, actual scalar evaluation/coevaluation triangles, supplied/canonical ribbon twists and balancing; no nonpointed or general ribbon classification", "structures/PointedBraidedCategory", "AdvancedHopfCyclicExactTest"),
    "BoundedAInfinityAlgebra": ("BoundedAInfinity(Q)", "Suspended rational A-infinity candidates, dimension<=4, arity K<=3; degree+1 tensors, full Stasheff checks through 2K-1 with higher maps zero, MC residuals and actual MC twisting/unary actions, strict endomorphisms; general higher morphisms unsupported", "structures/BoundedAInfinity", "AdvancedHigherVertexExactTest"),
    "TruncatedHeisenbergAlgebra": ("HeisenbergFock(Q,E)", "Rank-one zero-momentum Heisenberg Fock module projected to energy E<=8; all-state normal-ordered vertex modes with explicit one-million-node budget, vacuum, c=1 Virasoro/translation/characters; identities only away from the tested cutoff boundary, not a finite-dimensional VOA", "structures/TruncatedHeisenbergState", "AdvancedHigherVertexExactTest"),
    "RationalSuperMatrixAlgebra": ("SuperMatrix(Q)", "Exact endomorphism Lie superalgebras gl(p|q), p+q<=4; parity projections, graded brackets, supertrace and Koszul tensor actions; no arbitrary superalgebra or irreducible classifier", "linear/RationalSuperMatrix", "AdvancedGaugeExactTest"),
}
# Continuation 31b: actual finite algorithms, independently tested; no unrestricted completion claim.
CONTINUATION = {
    "FiniteAssociativeAlgebra": ("FiniteAssociative(Q)", "Exact checked unital associative Q-algebra presentations, dimension<=8, basis e0=1; regular representations, centers, opposites, checked two-sided ideal quotients and group/quadratic-field bridges", "structures/FiniteAssociativeElement", "ContinuationQuantumNCExactTest"),
    "UniversalDifferentialAlgebra": ("UniversalOmega(Q)", "Normalized universal NC forms A tensor (A/Q1)^n on validated finite presentations, degree<=4 and basis<=4096; genuine NC product, d, Hochschild b, Connes B and exact HH/HC dimensions through degree3 with dense basis<=512", "structures/UniversalDifferentialForm", "ContinuationQuantumNCExactTest"),
    "SweedlerQuantumAlgebra": ("TaftH4(Q)", "Actual Taft/Sweedler H4 at q=-1, noncommutative/noncocommutative Hopf operations, triangular universal R and exact Yang-Baxter checks; finite fundamental actions and Gaussian q-polynomials through index32", "structures/SweedlerHopfElement", "ContinuationQuantumNCExactTest"),
    "BoundedLInfinityAlgebra": ("BoundedLInfinity(Q)", "Suspended degree-one graded-symmetric L-infinity tensors, dimension<=4 and arity<=3, full unshuffle identities through 2K-1, MC residuals, MC twisting, strict endomorphisms and A-infinity symmetrization; no general higher morphisms", "structures/BoundedLInfinity", "ContinuationHigherGaugeExactTest"),
    "CanonicalBRSTAlgebra": ("CanonicalBRST(Q)", "Checked polynomial Hamiltonian BFV/BRST constraints, ghosts and antighost momenta, exact even Poisson bracket and master charge, 1..2 physical pairs and 1..3 quadratic closing constraints; invariant filtered cohomology cutoff<=3, basis<=256, not automatically full physical cohomology", "calculus/CanonicalBRSTState", "ContinuationHigherGaugeExactTest"),
    "FiniteKTheoryAlgebra": ("FiniteBlockK0", "Finite complex semisimple ordered K0, unit and stable classes, projection representatives, block star maps and induced maps, Morita transports, finite KK0 integer correspondences and Kasparov contractions, actual scalar Fredholm cycles and index pairings; not general analytic KK or nonzero K1", "structures/FiniteBlockK0", "ContinuationSpinKExactTest"),
    "RationalPinAlgebra": ("PinWitness(Q)", "Factorization-certified rational Pin versors from <=16 unit-norm-sign vectors, nondegenerate diagonal dimension<=8; products, inverses, twisted orthogonal actions and even norm-one Spin tests; not arbitrary Clifford recognition or all orthogonal rational isometries", "linear/RationalPinVersor", "ContinuationSpinKExactTest"),
    "SplitSpinorAlgebra": ("SplitSpinor(Qi)", "Minimal Cl(n,n) exterior spinors over Q(i), n=1..3; exact gamma/Clifford/Pin actions, computed full endomorphism span, chirality/Weyl projections, actual conjugation/Majorana tests and supplied so(Q) spin-connection coefficients; not general signatures or manifold connections", "linear/SplitSpinorState", "ContinuationSpinKExactTest"),
    "AlbertJordanAlgebra": ("AlbertJordan(Q)", "Exceptional 27-dimensional Albert Jordan algebra Herm3(O_Q) using actual native division-octonion multiplication; Jordan product, cubic norm, quadratic adjoint/inverse, trace form and linear left actions; left actions are not an associative Jordan embedding", "linear/AlbertJordanElement", "ContinuationIntegrationExactTest"),
    "ComplexOperatorAlgebra": ("ComplexOperator(Qi)", "Gaussian-rational matrix operators inside M_n(C), n<=8, conjugate adjoints, exact positivity/states, partial rational-spectrum norms, Q-linear commutants n<=4 and projection K0 bridge; supplied complex spectral triples, actual antiunitary U K with KO signs, even-left products and finite heat Taylor/polynomial spectral action; not norm complete or continuum heat coefficients", "linear/ComplexOperator", "ContinuationComplexSpectralExactTest"),
    "QuantumSl2Algebra": ("UqSl2Module(Q,v)", "Exact type-1 U_q(sl2) modules q=v^2, rational v!=0,+/-1, highest weight<=6; actual generator/coproduct actions, finite universal-R evaluation, computed Clebsch intertwiners, fusion, quantum traces and ribbon balancing, pair/triple total highest weight<=6; not general Lie type or root-of-unity categories", "structures/QuantumSl2Module", "ContinuationGenericQuantumExactTest"),
}
ADVANCED.update(CONTINUATION)
# Campaign 32 (32-category completion): generic constructors with exhaustive validation; bounded, not complete theories.
CAMPAIGN32 = {
    "SuperPolynomialAlgebra": ("SuperPoly(Q)", "Bigraded (degree, weight, parity) polynomial superalgebras with Bernstein total parity, <=24 generators and <=20000 terms; graded derivations, odd antibracket/BV Laplacian on declared conjugate pairs, quantum master defect, nilpotent canonical transformations exp(ad Psi), gauge-fixing phi*=dPsi/dphi and Berezinians; not infinite-dimensional field theory", "structures/SuperPolynomial", "Campaign32BVKoszulTateExactTest"),
    "SemiFreeDGAAlgebra": ("SemiFreeDGA(Q)", "Semi-free graded-commutative DGAs on <=24 generators with checked square-zero derivation; cohomology in (degree, weight) pieces (piece dimension<=600), primitives, tensor products, Koszul-Tate resolutions of regular/reducible polynomial constraints and BV master-action differentials; bridge to ExteriorDGA; Tate cohomology killing and automatic Koszul-Tate resolutions (<=24 generators, weight<=12)", "structures/SemiFreeDGA", "Campaign32BVKoszulTateExactTest"),
    "LieSuperalgebraAlgebra": ("LieSuper(Q)", "Arbitrary finite-dimensional Lie superalgebras over Q (dim<=16) from structure constants with exhaustive super-Jacobi checks; gl(p|q), generated subalgebras of gl(p|q), ideals, quotients, centres, derived/lower central series, Killing form and the generic Chevalley-Eilenberg DGA constructor (sign d c^k = -1/2 sum (-1)^{p_i(p_j+1)} f^k_ij c^i c^j)", "structures/LieSuperElement", "Campaign32SuperLieCEExactTest"),
    "SuperRepresentationAlgebra": ("SuperRep(Q)", "Finite-dimensional super-representations (dim<=16) with exhaustive homomorphism checks; defining/adjoint/trivial modules, tensor, dual, invariants, generated submodules, quotients, weights, supertrace and super-Schur commutants", "structures/SuperRepresentation", "Campaign32SuperRepresentationExactTest"),
    "SemiFreeDGAMorphismAlgebra": ("DGAMap(Q)", "Morphisms of semi-free DGAs given on generators with exact chain-map checks, composition, identity, induced cohomology ranks, bounded quasi-isomorphism tests on pieces, and CE functoriality CE(h)->CE(g) from Lie superalgebra morphisms", "structures/SemiFreeDGAMorphism", "Campaign32SuperLieCEExactTest"),
    "FiniteHopfAlgebra": ("FiniteHopf(Q)", "Generic finite-dimensional coalgebra/bialgebra/Hopf presentations over Q (dim<=16) with exhaustive axiom checks; tensor, dual, quotients by verified Hopf ideals, sub-Hopf closure, primitives, integrals, Larson-Sweedler semisimplicity, antipode order, quasitriangularity and convolution-algebra morphisms", "structures/FiniteHopfElement", "Campaign32FiniteHopfExactTest"),
    "NumberFieldAlgebra": ("NumberField(Q)", "Algebraic number fields Q[x]/(m) with proved-irreducible m (degree<=24); exact arithmetic, norms, traces, minimal polynomials, Zassenhaus factorization over Q (degree<=40), Trager factorization over K (deg*[K:Q]<=24), embeddings, automorphisms, composita, splitting fields with all roots, discriminants and resolvent Galois groups for degree<=4; maximal orders/integral bases and field discriminants (p-maximal enlargement, <=65536 candidates per step), Galois groups as root permutations (degree<=7, splitting degree<=24) with transitivity/solvability/cyclicity", "structures/NumberFieldElement", "Campaign32GaloisExactTest"),
    "FusionCategoryAlgebra": ("Fusion(Qbar)", "Multiplicity-free fusion categories (rank<=8) with exact F/R-symbols in number fields; exhaustive pentagon and hexagon checks, gauge transformations, quantum and global dimensions, twists, S-matrix, modularity and Verlinde; Fibonacci, Ising, pointed Vec_Zn^omega, bicharacter braidings and Tambara-Yamagami families; no pentagon solver", "structures/FusionCategoryElement", "Campaign32FusionCategoryExactTest"),
    "NCQuotientAlgebra": ("NCAlgebra(Q)", "Finitely presented associative algebras Q<x>/(R) (<=6 generators) via Groebner-Shirshov completion with explicit bounds (word<=14, basis<=160); normal forms, Hilbert functions and finite-dimensional bridges to FiniteAssociative(Q); incomplete completions are refused", "structures/NCQuotientElement", "Campaign32NCRewritingExactTest"),
    "PoissonAlgebra": ("Poisson(Q)", "Polynomial Poisson structures on Q^n (n<=8) with symbolic Jacobi check; Hamiltonian fields, bounded Casimir and Poisson-cohomology slices, Lie-Poisson structures, exact Moyal product for constant pi and Kontsevich star product through hbar^2 with associativity checks", "structures/PoissonElement", "Campaign32PoissonDeformationExactTest"),
    "JordanAlgebra": ("Jordan(Q)", "Generic finite-dimensional Jordan algebras over Q (dim<=16) with exhaustive linearised Jordan identity; special A+, spin factors, H_n(Q), U-operators, triple products, minimal polynomials, Peirce data, derivations and trace-form semisimplicity", "structures/JordanElement", "Campaign32JordanExactTest"),
    "RootSystemAlgebra": ("RootSystem(A-G)", "Finite root systems of types A-G (rank<=8): positive roots, Cartan/Gram matrices, Weyl group orders (orbits<=100000), Weyl dimension formula, Freudenthal dominant multiplicities and characters (<=20000 weights), tensor-product decomposition, Chevalley realisations of classical Lie algebras (dim<=16) and quantum Serre presentations of U_v(n+) with PBW/Kostant Hilbert series", "structures/RootSystem", "Campaign32RootSystemExactTest"),
    "MatrixAlgebraAlgebra": ("MatrixAlgebra(Q)", "Unital subalgebras of M_n(Q) (n<=12) generated by given matrices: Jacobson radical, centre, commutant, bicommutant, factor test, central and Wedderburn idempotents with block data [dim, centre degree, m*s]; exact spectral theory of rational matrices (primary projections, Jordan partitions per irreducible factor, Jordan-Chevalley decomposition) and Born-rule measures/expectations/variances of rational density matrices", "structures/MatrixAlgebraStructure", "Campaign32MatrixAlgebraSpectralExactTest"),
    "QuadraticSpaceAlgebra": ("QuadraticSpace(Q)", "Rational quadratic spaces with arbitrary symmetric Gram matrices (n<=12); certified congruence diagonalisation, reflections, signature/discriminant, Hilbert symbols and Hasse invariants at all places, Hasse-Minkowski isometry and isotropy, bridge to Clifford(Q,diag); reflection factorisation (<=2n) and spinor norms of isometries, versors, Clifford/Pin/Spin recognition of arbitrary Clifford elements (n<=8), local Brauer invariants and splitting of Cl/Cl_0", "structures/QuadraticSpaceElement", "Campaign32QuadraticFormExactTest"),
}
ADVANCED.update(CAMPAIGN32)
CAMPAIGN33 = {
    "SpinGeometryAlgebra": ("SpinAtlas(Q)", "Rational atlases of Riemannian spin manifolds (dimension<=4) with exact coordinate/metric/frame cocycles, Clifford spin lifts with twisted-adjoint and sign-cocycle checks, Levi-Civita and spin connections, curvature, chart-local Dirac operators with covariance and Lichnerowicz checks, Seeley-DeWitt heat densities a0,a2,a4 and integrated coefficients for radial conformal charts; round S^2, flat tori with all spin structures, negative controls", "geometry/SpinDirac", "Campaign33SpinGeometryExactTest"),
    "SuperAtlasAlgebra": ("SuperAtlas(Q)", "Atlases of supermanifolds R^{p|q} (q<=6) glued by superfunction coordinate changes with rational body coefficients; inverse and cocycle checks, Berezinians with the left-derivative Jacobian d_{x_i} y_j and Berezinian cocycle/inverse checks, section gluing; P^{1|1}, P^{1|2} and a broken control", "geometry/SuperAtlas", "Campaign33SuperJetExactTest"),
    "JetBicomplexAlgebra": ("JetBicomplex(Q)", "Graded jet algebras of a gauge field with ghosts on R^n (n<=3, jet order<=3, gauge dimension<=8): total derivatives, d_H, d_V, BRST s with exact square-zero/anticommutation checks, Euler-Lagrange operator, Russian formula, Chern-Simons forms and full descent; abelian and su(2)/sl2 structures with a wrong-sign control", "geometry/JetBicomplex", "Campaign33SuperJetExactTest"),
    "AnalyticOperatorAlgebra": ("DiagonalSpectrum(Q)", "Explicit diagonal spectra {m+a with polynomial multiplicity}: exact zeta values at non-positive integers and poles via Hurwitz/Bernoulli, exact heat expansions, certified heat-trace and flat-torus enclosures with two independent routes, two-point Connes distance and certified rational-function optimisation; no general elliptic operators", "analytic/SpectralAnalysis", "Campaign33SpectralExactTest"),
    "OperatorAlgebraCStarAlgebra": ("Toeplitz(Q(i))", "Toeplitz *-algebra words c S^m S^{*n} over Q(i) with exact products, adjoints, compact ideal, symbol map and vacuum state; finite-dimensional GNS constructions, C*-identity norm audits, Bratteli diagrams and AF traces in number fields", "analytic/ToeplitzAlgebra", "Campaign33OperatorKTheoryExactTest"),
    "TopologicalKTheoryAlgebra": ("LaurentLoop(Q(i))", "Matrix Laurent loops over Q(i): exact winding numbers by Sturm/Rouche certificates, Toeplitz indices, odd Fredholm-module index pairings with additivity and degenerate controls, the Toeplitz six-term sequence; loops vanishing on the circle are refused", "analytic/LaurentLoop", "Campaign33OperatorKTheoryExactTest"),
    "OperatorEvolutionAlgebra": ("OperatorExponential(Q)", "exp(-itH) for rational H (n<=8) via Jordan-Chevalley and number-field spectral projections with exact Schrodinger/group-law/unitarity checks, certified rational evaluation, formal series, time-dependent Magnus terms against Dyson with convergence status", "analytic/SymbolicOperatorExponential", "Campaign33EvolutionExactTest"),
    "KontsevichHigherAlgebra": ("KontsevichWeights", "Universal Kontsevich weight system through hbar^3 solved from associativity on training structures (rank/nullity reported) and validated on unseen polynomial Poisson structures and against Moyal; weights are not the Kontsevich integrals", "structures/KontsevichGraphs", "Campaign33KontsevichVertexExactTest"),
    "VertexPresentationAlgebra": ("LambdaBracket(Q)", "Lie conformal algebras by lambda-brackets with exact skew-symmetry and Jacobi checks, mode commutators, Virasoro/Heisenberg/affine presentations; Virasoro Verma Gram matrices, Kac determinants, singular vectors and simple-quotient characters to level<=8; sl2 Verlinde and Kac-Walton fusion", "structures/LambdaBracketAlgebra", "Campaign33KontsevichVertexExactTest"),
    "NCCompletionAlgebra": ("NCCompletion(Q)", "Resumable budgeted Groebner-Shirshov completions with statuses COMPLETE_WITH_CERTIFICATE, INCOMPLETE_BUDGET, UNRESOLVED_CRITICAL_PAIR and INVALID_PRESENTATION; normal forms, Hilbert functions, Anick/Euler checks and candidate-basis verification", "structures/NCCompletion", "Campaign33NCGaloisExactTest"),
    "GaloisResolventAlgebra": ("QuinticGalois(Q)", "Galois groups of irreducible integral quintics by the sextic resolvent, discriminant and Frobenius cycle types, cross-checked by exact splitting fields where the field degree allows (x^5-2: F20 with 20 automorphisms)", "structures/GaloisResolvents", "Campaign33NCGaloisExactTest"),
}
ADVANCED.update(CAMPAIGN33)
CAMPAIGN34 = {
    "NonAssociativeStructureAlgebra": ("NAAlgebra(Q)", "Finite-dimensional rational algebras by sparse structure constants (dim<=160): native octonion, Dixon and Two-Tier tables, symmetric-matrix Jordan algebras; exact identity checks with violating tuples, varieties, associator counts/spans, left/middle/right nuclei, centres, derivations (n<=64), automorphism tests, generated ideals/subalgebras, quotients by verified ideals, tensor/opposite/commutator/Jordan constructions and multiplication-algebra dimensions", "representation/SparseAlgebra", "Campaign34NonAssociativeExactTest"),
    "NonAssociativeBimoduleAlgebra": ("NABimodule(Q)", "Eilenberg bimodules (split null extension in a variety) over NAAlgebra(Q) (dim M<=128): regular and Lie modules, exact module laws with violating tuples, module associators, intertwiners/commutants, isomorphism with explicit certificates, generated submodules, quotients, annihilators, twists, direct sums, multiplication algebras, Norton irreducibility (dim<=40) with Dickson-semisimple division-commutant fallback and endomorphism type", "representation/NonAssociativeBimodule", "Campaign34NonAssociativeExactTest"),
    "MatrixLieRepresentationAlgebra": ("MatrixLie(Q)", "Rational matrix Lie algebras (dim<=80) from generators or derivation algebras: structure constants, Killing/trace forms, exact compactness certificates with a supplied metric, centre, derived algebra, module commutant, Q-simple ideals by centroid, named compact candidates only with certificates, Casimir spectra by exact factorisation, stabilisers", "representation/MatrixLieAlgebra", "Campaign34NativeFlowExactTest"),
    "CliffordSpinorModuleAlgebra": ("CliffordMinimalIdeal(Q)", "Certified minimal left ideals of Cl(p,q), p+q<=7, with diagonal +-1 forms: exact primitive idempotents from commuting blades, gamma matrices on S, division-algebra commutant (R/C/H), centre and split detection, regular multiplicities; reproduces the ABS table and feeds Norton irreducibility", "representation/CliffordMinimalIdeal", "Campaign34SpectralKOExactTest"),
    "FiniteDiracModuliAlgebra": ("FiniteDiracModuli(Q(i))", "Complete exact real solution spaces of finite Dirac operators (N<=48) for a supplied *-algebra action, antiunitary J = U K and optional grading: order zero, first order, JD = eps' DJ, grading anticommutation; computed eps, eps'' and compatible KO dimensions; native Dixon nucleus data (228 + 220 = 7k^2)", "representation/FiniteDiracModuli", "Campaign34SpectralKOExactTest"),
    "LocalBRSTCohomologyAlgebra": ("LocalBRSTComplex(Q)", "Exact local BRST cohomology H^{g,p}_w(s|d) and H(s) of x-independent Yang-Mills jet polynomials (n<=4, no antifields) by weight and direction-multidegree sectors (V<=60000) with refusal beyond the jet bound; Chevalley-Eilenberg, abelian anomaly candidates C(dA)^{n/2}, symmetrised cubic traces", "geometry/LocalBRSTCohomology", "Campaign34BRSTExactTest"),
    "TwistedKahlerDiracAlgebra": ("TwistedKahlerDirac(Q)", "Global Z/2-twisted simplicial Kahler-Dirac operators D = delta_rho + delta_rho^* (<=1200 simplices) with supplied weights: cocycle checks, twisted Betti numbers, kernels, indices, self-adjointness, Laplacian blocks, H^1(Z/2) bases, barycentric refinement with last-vertex pullback chain-map and cohomology-isomorphism checks, Arf counts of quadratic refinements", "topology/TwistedKahlerDirac", "Campaign34GeometryInvariantExactTest"),
    "FiniteTensorInvariantAlgebra": ("FiniteMatrixGroup(Q)", "Finite rational matrix groups (n<=8, order<=5000): exact tensor/symmetric/exterior invariants and elasticity tensors with independent Molien character counts; cubic, tetragonal and orthorhombic point groups; signed-permutation automorphisms of the native octonions with the invariant 3-form", "representation/FiniteMatrixGroup", "Campaign34GeometryInvariantExactTest"),
}
ADVANCED.update(CAMPAIGN34)
# Session 58 (T1391-T1420): exact matrices over number fields.
SESSION58 = {
    "NumberFieldMatrixAlgebra": ("NumberFieldMatrix(K)", "Exact matrices over a proved number field K = Q[x]/(m) (n<=64): field-checked arithmetic, rank, inverse, kernel, solve, determinant, Weil restriction to Q, intertwiner spaces and block assembly; no floating-point or numerical eigen-solvers", "analytic/NumberFieldMatrix", "Session58CapabilityExactTest"),
}
ADVANCED.update(SESSION58)
# Session 69 (T2791-T2960): exact Jordan pairs over Q(i) (matrix control, Albert, bi-Cayley), TKK/inner structure and exceptional certificates.
SESSION69 = {
    "ExceptionalJordanPairAlgebra": ("ExceptionalJordanPair(Q(i))", "Jordan pairs (V+, V-) over Q(i) with distinct carriers and rational structure tensors: matrix control pair, Albert pair h3(O_C) and bi-Cayley pair O_C^2; exhaustive pair identity, inner structure algebras, hermitian involution and positive trace form, tripotents and Peirce projectors, TKK algebras with Jacobi/Killing/rank certificates (e6, e7), f4 = Der(Albert), compact real forms, the bi-Cayley real-form chain with exact hypercharge eigenvalue ratios and Z6 kernel", "jordan/JordanPairElement", "jordan/AlbertJordanPairExactTest"),
}
ADVANCED.update(SESSION69)
OWNERS.update({owner: (entry[0], entry[1]) for owner, entry in ADVANCED.items()})

INTERFACES = {
    "IOperation": "simple/ClosedOperation",
    "IOneOperandOperation": "simple/OneOperandOperation",
    "ITransferOperation": "simple/TransferOperation",
    "ICustomResultOperation": "simple/CustomResultOperation",
    "ICustomMemberOperation": "simple/CustomMemberOperation",
    "ILeftProjectionOperation": "simple/SecondResultOperation",
    "IUnsafeOperation": "simple/MixedOperation",
    "IFlatOperation": "flat/ClosedFlatOperation",
    "IOneOperandFlatOperation": "flat/OneOperandFlatOperation",
    "ITransferFlatOperation": "flat/TransferFlatOperation",
    "ICustomResultFlatOperation": "flat/CustomResultFlatOperation",
    "ICustomMemberFlatOperation": "flat/CustomMemberFlatOperation",
    "ILeftProjectionFlatOperation": "flat/SecondResultFlatOperation",
    "IUnsafeFlatOperation": "flat/MixedFlatOperation",
}
EXTRA_TESTS = {
    "IntegralConeMapSpaceAlgebra": "NativeIntegralConeMapSpaceTest",
    "IntegralConeEquivalenceAlgebra": "NativeIntegralConeEquivalenceTest",
    "IntegralConeHomotopyAlgebra": "NativeIntegralConeHomotopyTest",
    "IntegralConeChainAlgebra": "NativeIntegralConeElementsTest",
    "IntegralConeCochainAlgebra": "NativeIntegralConeElementsTest",
    "IntegralChainConeMapAlgebra": "NativeIntegralChainConeMapTest",
    "IntegralChainMappingConeAlgebra": "NativeIntegralChainConeTest",
    "SimplicialChainEquivalenceAlgebra": "NativeSimplicialChainEquivalenceTest",
    "SimplicialChainMapClassAlgebra": "NativeSimplicialChainMapClassTest",
    "SimplicialChainMapSpaceAlgebra": "NativeSimplicialChainMapSpaceTest",
    "SimplicialChainHomotopyAlgebra": "NativeSimplicialChainHomotopyTest",
    "SimplicialChainMapAlgebra": "NativeSimplicialChainMapTest",
    "SimplicialCollapseSequenceAlgebra": "NativeSimplicialCollapseSequenceTest",
    "SimplicialCollapseAlgebra": "NativeSimplicialCollapseTest",
    "SimplicialSubdivisionAlgebra": "NativeSimplicialSubdivisionTest",
    "SimplicialHomotopyEquivalenceAlgebra": "NativeSimplicialHomotopyEquivalenceTest",
    "SimplicialHomotopyPathAlgebra": "NativeSimplicialHomotopyPathTest",
    "SimplicialHomotopyAlgebra": "NativeSimplicialHomotopyTest",
    "RationalVectorFamily": "NativeRectangularLinearTest",
    "RationalMatrixFamily": "NativeRectangularLinearTest",
    "IntegerVectorFamily": "NativeIntegerLinearTest",
    "IntegerMatrixFamily": "NativeIntegerLinearTest",
    "RationalAffineSpaceAlgebra": "NativeRectangularLinearTest",
    "RationalTensorAlgebra": "NativeTensorTest",
    "RationalExteriorAlgebra": "NativeExteriorTest",
    "RationalQuaternionAlgebra": "NativeQuaternionTest",
    "RationalImaginaryAlgebra": "NativeImaginaryAlgebraTest",
    "RationalOctonionAlgebra": "NativeOctonionAlgebraTest",
    "RationalDixonZ2Algebra": "NativeDixonZ2AlgebraTest",
    "RationalTwistedHahnMalcevNeumannAlgebra": "NativeTwistedHahnMalcevNeumannTest",
    "RationalTwistedLatticeAlgebraFamily": "NativeAdvancedAlgebraExtensionsTest",
    "RationalCyclotomicAlgebra": "NativeAdvancedAlgebraExtensionsTest",
    "IntegerSetAlgebra": "NativeFlatAndSetTest",
    "RationalPolynomialRing": "NativeDynamicsTest",
    "RationalMultivariatePolynomialAlgebra": "NativeMultivariateCalculusTest",
    "RationalPolynomialMapAlgebra": "NativeMultivariateCalculusTest",
    "PolynomialDifferentialFormAlgebra": "NativePolynomialFormsTest",
    "PolynomialCellAlgebra": "NativePolynomialChainsTest",
    "PolynomialChainAlgebra": "NativePolynomialChainsTest",
    "RationalFunctionField": "NativeRationalFunctionTest",
    "RationalSampleAlgebra": "NativeStatisticsProbabilityTest",
    "FiniteProbabilityAlgebra": "NativeStatisticsProbabilityTest",
    "FiniteMarkovAlgebra": "NativeMarkovTest",
    "FiniteSimplicialAlgebra": "NativeTopologyTest",
    "AbelianGroupTypeAlgebra": "NativeAbelianGroupTest",
    "PresentedAbelianGroupAlgebra": "NativePresentedAbelianTest",
    "AbelianGroupElementAlgebra": "NativePresentedAbelianTest",
    "AbelianGroupHomomorphismAlgebra": "NativeAbelianHomomorphismTest",
    "IntegralHomologyAlgebra": "NativeConstructiveHomologyTest",
    "FiniteSimplicialMapAlgebra": "NativeSimplicialMapTest",
    "RelativeSimplicialAlgebra": "NativeRelativeHomologyTest",
    "RelativeSimplicialMapAlgebra": "NativeRelativeSimplicialMapTest",
    "SimplicialCoverAlgebra": "NativeMayerVietorisTest",
    "SimplicialCoverMapAlgebra": "NativeSimplicialCoverMapTest",
    "SimplicialCochainAlgebra": "NativeSimplicialCochainTest",
    "SimplicialChainAlgebra": "NativeSimplicialChainTest",
    "RelativeSimplicialChainAlgebra": "NativeRelativeChainTest",
    "RelativeCapProductAlgebra": "NativeRelativeCapProductTest",
    "RelativeSimplicialTripleAlgebra": "NativeRelativeTripleTest",
    "RelativeSimplicialTripleMapAlgebra": "NativeRelativeTripleMapTest",
    "RelativeSimplicialCochainAlgebra": "NativeRelativeCochainTest",
    "FiniteIntegerRelationAlgebra": "NativeRelationTest",
    "FiniteIntegerFunctionAlgebra": "NativeFiniteFunctionTest",
    "FiniteCategoryAlgebra": "NativeCategoryTest",
    "FiniteFunctorAlgebra": "NativeFunctorTest",
    "FiniteNaturalTransformationAlgebra": "NativeNaturalTransformationTest",
    "FiniteEquivalenceAlgebra": "NativeEquivalenceTest",
    "FiniteAdjunctionAlgebra": "NativeAdjunctionTest",
    "FiniteConeAlgebra": "NativeConeTest",
    "FiniteCoconeAlgebra": "NativeCoconeTest",
    "SymmetricGroup": "NativePermutationTest",
    "ResidueRing": "NativeResidueRingTest",
}
CONDITIONS = {
    "cdt-foliation-compact-real-form-certificate": "CDT slice normal n (G-orthogonal to same-slice edges, future-oriented), induced B_G on Lambda*(E_v), Cartan form P_n=B_G Lambda(R_n), compact parts of Cl_R^0 and Cl_R^0 x span(1,L_u), native j=r(n) x sigma. LINE MODEL ONLY (Lambda x span(1,u)): the j rows certify the colour-singlet line, not the full carrier; on Lambda x W, j is complex linear and swaps T+ and T- (T778, see cdt-quaternionic-structure-full-carrier-audit). W_Q is a taste-factor real form under principle Q_T, not a global j-symmetry (T749/T778).",
    "cdt-quaternionic-structure-full-carrier-audit": "Full real carrier Lambda x O (128 real dims, actual octonion L_u and conjugation, u=e7): j=r(n) x sigma squares to -q, preserves T+-(x)1 but anticommutes with the grading omega_R x L_u on Lambda x W (swaps T+ x W and T- x W); j-commuting compact taste algebra is sp(1)+sp(1) on the line, su(2)+u(1) on W and only the vectorial su(2)_n on the full carrier; no su3_u-equivariant antilinear map is nonzero on W. NO_GO for a global quaternionic W_Q from j (T778).",
    "dixon-module-axiom-commutant-certificate": "Actual RationalDixonZ2 carrier (128 real dims), alpha-odd unit u: the Session 25 module axiom (commute with R_u, R_U, i, kappa, L_H, R_H) is reduced by the double commutant theorem to the commutant C of two 16x16 operators; reports dim C, centre, graded part, the algebra generated by r_u, r_U and where coefficientwise colour sits. This classifies axiom-compatible LINEAR actions; it is not an Eilenberg bimodule or derivation statement (T788).",
    "majorana-first-order-goursat-certificate": "SUPPLIED nonzero real symmetric 16x16 channel: Goursat data (p_A, N_A, p_B, N_B) of K_M for W_U and W_Q, closed-form predictions of N_A and N_B from the kernel/support of M, and the T779 theorem bound (32/24 iff chirality-pure colour-singlet rank one; otherwise <=28/<=23). The bound is proved in the results document for complex-symmetric and Hermitian M; the code checks real symmetric inputs (T779).",
    "two-tier-dixon-real-structure-certificate": "Actual RationalDixonZ2 product (T789, Two-Tier ONLY): nucleus/centre dimensions from the exact basis associator table, the native *-anti-automorphisms and their colour non-equivariance, the colour-equivariant antilinear involutions Y1=kappa o coefficientwise conjugation and Y3=Y1 o theta, KO-6 signs for Gamma=R_U, J=Y3, order zero of R(N), chiral weak R(ImH P+), and the chirality-projector lemma (R(P+) in A and J Gamma=-Gamma J force every odd first-order D to vanish). Lambda-factor KO signs for J=r_s x Y3 with a CHOSEN spacelike edge s. No Standard Model content is derived.",
    "octonion-defect-holonomy-centraliser-certificate": "T836/T839 (DA/O ONLY, conditional on the holonomy-coupling axiom A_hol): SUPPLIED imaginary u' (and optional v') with |u'|^2=3r^2, r rational; builds the order-3 element g=P_line-1/2 P_W+(1/2r)L_u' P_W, checks it is an octonion automorphism with g^3=1, fixed dim 2, centraliser in Der(O) (=su3_u', dim 8), orientation g(-u')=g^-1, pair centraliser (3 when non-commuting), involution centraliser 6 and the derivation-level maximum 8+3 with centre 0. Not a derivation of su(3) from geometry: the coupling geometry->Aut(O) is an input.",
    "dixon-defect-holonomy-alpha-certificate": "T837/T839 (Two-Tier ONLY): SUPPLIED u' as above on the actual RationalDixonZ2 product: alpha-parity of u', whether g commutes with alpha or satisfies alpha g alpha=g^-1, whether the coefficientwise and block-twisted lifts are Dixon automorphisms (exact product table), and alpha-compatible centraliser dimensions. alpha-odd colour holonomy has no block-diagonal coefficientwise lift.",
    "oriented-fold-chiral-index-certificate": "T842 (shared fold kernel): exact Q-rank index of the discrete S^1/Z2 oriented-fold operator with SUPPLIED length L<=48, orientation eps, optional second fold eps2 (graded tensor product) and domain walls; index=eps independent of L and walls, two folds give eps1*eps2. |index|<=1 per fold: stacking folds cannot produce multiplicity 3 in this model.",
    "cst-link-fibre-naturality-certificate": "T826 (shared CST kernel): SUPPLIED finite causal set (n<=8) and point x: link sizes, order-automorphism stabiliser of x, its orbits/orbitals on the link, exact commutant dimension of the permutation representation, and whether an invariant (natural) 4-dim subspace of R^link exists. Full-S6 star: no natural 4-dim fibre (NO_GO for a canonical link fibre without decoration).",
    "g2-patch-holonomy-functor-certificate": "T848/T851 (DA/O ONLY): SUPPLIED orientation s=+-1 of the abelianisation generator. Exact classification of candidate couplings rho: Gamma_x -> Aut(O)=G2 for the CDT patch groups on the actual RationalOctonion product: commutant of Der O on Q^8 (2, so frame-free couplings are trivial), Dixon central automorphisms kappa, gamma; tensorial A4 via SO(4) in G2 (3-cycle in the C_4 class, centraliser 4, image centraliser 0); spinorial 2T (C_2 class, image centraliser 3); abelianisation A4->Z3 (centraliser su3_u, 8); (3,2)-patch S3 with tau u'=-u' (centraliser so(3), 3); no parallel antilinear structure on W (T851). A_hol is NOT derived.",
    "simplicial-canonical-monodromy-certificate": "T848.3-4 (shared simplicial kernel): SUPPLIED finite pure pseudomanifold (d<=4, m<=4000 top simplices, connected dual graph, each facet in <=2 simplices). Exact canonical-transition monodromy group M in S_(d+1), its transpositions, whether it is generated by them, |M^ab| and 3 | |M^ab|, hinge holonomy rule (transposition iff odd coordination), proper (d+1)-colourability (iff M=1), vertices and Euler characteristic. Finite complexes only; the general theorems are in TASK848_PLUS_MATHEMATICAL_RESULTS.md.",
    "soldered-octonion-structure-certificate": "T861/T862/T865-T867/T874 (DA/O ONLY): SUPPLIED orientation eps=+-1 and optional integer orthogonal 3x3 generators (m<=48) of a finite group P acting on span(e0,e1,e2) of V (embedded in SO(V) as R+det R on the fold axis e3). Builds the algebra R+Lambda^2_eps V+V from the metric and orientation of V only (product on R+Lambda^2 = reversed composition, Lambda^2 acting on V, V x V -> -<,> - sum <v,Omega w> w) and certifies exactly: isomorphism to RationalOctonion (verified signed-permutation witness), Der dim 14, so(V) acts by derivations, SO(V)-invariant 3-forms 2, equivariant antisymmetric products 3, normaliser of so(V) in Der 6, sign-flipped control fails composition; fold n=e0+e1+e2: stab 8 (perfect, compact), Z3 centre acts faithfully on W (SU(3) not PSU(3)), u->-u antilinear; Lambda^2_- quaternion algebra commuting with Lambda^2_+, not realised by octonion multiplication; colour commutant on O 6/4/2, no compact su(2); unimodular colour-commuting u(1) charges (-3,1), Majorana singlet charge -6; crystal bridge centraliser = character count. The composition-uniqueness theorem is proved in TASK861_PLUS_MATHEMATICAL_RESULTS.md.",
    "dixon-graded-lift-classification-certificate": "T863 (Two-Tier ONLY): SUPPLIED u' (7 imaginary octonion coordinates, |u'|^2=3r^2). On the actual RationalDixonZ2 product: the order-3 element g of SU(3)_u' lifts by Phi(a)=g a, Phi(bU)=((g b)w)U only if [g,alpha]=0 (then w in C; exact nullspace of mod-p selected rows verified on all 8192 mixed basis pairs; w=1 checked on all 16384 pairs); octonion-index maps admitting a graded derivation lift (any 8x8 M plus right multiplication by z on the odd block) are exactly so(4)_alpha (dim 6, z=0, verified on all 16384 pairs); su(3)_u' realised by graded Dixon derivations has dim 4 (alpha-even), 3 (alpha-odd) or 1 (mixed). The general all-lift theorem is proved in TASK861_PLUS_MATHEMATICAL_RESULTS.md.",
    "fibre-functional-invariance-certificate": "T849 (shared fibre kernel): SUPPLIED integer t in 2..1000. Exact associator and commutator densities of H, O, C(x)H(x)O (Dixon even block) and the realified RationalDixonZ2 in their orthonormal monomial bases; the scaled and degenerated octonion structures (isomorphic to O) change the associator density, so the functional is not GL-invariant; the associator density is equal (21/16) on O, CHO and Dixon, and the commutator-based selection flips with its sign. It does not derive a fibre-selection term.",
    "dixon-hahn-completion-commutant-certificate": "T790 (Two-Tier ONLY; repaired Session 28): the T788 module-axiom commutant on a degree window K=1..64 of D((G;sigma,tau)) for sigma trivial, alpha-parity or quaternion Ad(i). Every degree g<K is computed: sigma is checked to be a Dixon automorphism on the exact product table, every axiom operator is conjugated by sigma^g and factor-checked, the degree commutant is an exact nullspace (memoised only on entrywise-identical operator families). Row 0 [C, equal, degreewise=64K, right, two-sided, ...]; row 2 [K, sigma aut, ord sigma, factor checks, twist type, periodic, K>=2]. At K=1 translation constraints are vacuous (two-sided 64); for K>=2 two-sided is M8(R) or (alpha) M4(R)+M4(R)=32. Window independence for all K>=2 is the lemma in TASK826_PLUS_MATHEMATICAL_RESULTS.md.",
    "simplicial-euler-overlap-index-certificate": "T785.2 (shared CDT kernel): exact Q(i) Hermitian inertia of H=gamma(iD+W-m) for the U(1)-twisted simplicial Kaehler-Dirac operator with Euler grading gamma=(-1)^deg on the octahedron or a triangulated torus, Gaussian-rational links, W=D^2 or the non-D-commuting twisted Hodge Laplacian. Smooth links give index chi(K); rough links can give other values. Not a flux-proportional chiral index.",
    "cdt-simplex-local-symmetry-certificate": "T820 (shared CDT geometry, crystallography-assisted): slice- and Gram-preserving automorphism group of a CDT 4-simplex at a vertex acting on the edge space E_v, invariant vectors, invariant symmetric forms, the slice-normal test for a unique invariant line and Lambda^k invariant dimensions. The group acts trivially on the octonion factor.",
    "higgs-yukawa-fluctuation-rank-certificate": "SUPPLIED complex Yukawa pair (Y_l, Y_q): exact real dimension of the inner-fluctuation space on K*_M of the Segre channel for W_U and W_Q and the closed-form predictions dim F_U=4(rho1+rho2), dim F_Q in {4,8} with 4 iff I Y = Y h0 for some quaternion h0. Yukawa coefficients are inputs, not derived (T783).",
    "majorana-first-order-subalgebra-certificate": "SUPPLIED real symmetric 16x16 Majorana channel on V=T x O_u: KO-6/KO-0 compatibility, associative first-order subalgebra K_M={x: M pi_V(x)=pi_Vbar(x) M} for W_U and W_Q (with star closure) and Lie stabilisers. Maximality of K_M is an input principle; the general bound (32/24 iff Segre singlet, all ranks) is PROVED in T779 (majorana-first-order-goursat-certificate) (T750/T779).",
    "connes-order-zero-representation-classification": "Enumerates the 256 placements of the four simple summands of A+B on V+Vbar by native operators; unital faithful direct-sum representations and Connes order zero with J(v,w)=(conj w,conj v). Classification is within native-operator placements only (T755).",
    "native-hypercharge-unimodularity-certificate": "Centre of u(K*_M) for the Segre channel (t-)x1: six-sector charges, linear anomaly and unimodularity subspaces, unique primitive ray when it exists, cubic check and Higgs fluctuation dimensions for fixed rational Yukawa blocks. Conditional on W, H2, pi_C and the K_M maximality principle; mode 1 (H+H) is the taste-factor real form W_Q under principle Q_T, not a global j-symmetry (T778). Higgs dimensions here are for two fixed blocks; the general rank law is higgs-yukawa-fluctuation-rank-certificate (T756-T757/T783).",
    "octonion-unit-selector-orbit-certificate": "Supplied unit imaginary octonion u: G2 and so(4)_alpha fixed vectors, su3_u and envelope dimensions, orbit tangent dimensions, alpha parity and the actual RationalDixonZ2 relation U u = alpha(u) U. Shows no G2-equivariant selector; does not select u (T751).",
    "cdt-layered-sphere-circle-euler-index": "Layered CDT triangulation of S^3 x S^1 (boundary-of-4-simplex slices, staircase prisms giving (4,1)/(3,2) types): f-vector, Euler characteristic, Kaehler-Dirac index and integral homology. Specific minimal triangulation; general statements are proved in the results document (T752-T753).",
    "cdt-simplex-vertex-gram": "Exact Gram matrix of the four edge vectors at one vertex of a CDT (4,1) or (3,2) simplex, spatial squared length 1 and supplied nonzero timelike squared length; simplex geometry only, no spinor, gauge or matter datum (T733).",
    "cdt-octonion-vertex-fibre-certificate": "Native vertex fibre Lambda*(edges) tensor O from a SUPPLIED nondegenerate Gram: commuting spin/taste Clifford actions, chirality locking on even forms, algebra dimensions, and octonion colour envelope/commutants for the SELECTED unit e7 (H2). Does not select the Gamma_deg sector, mirror-freeness or generations (T733-T734).",
    "pati-salam-majorana-stabilizer-certificate": "Stabiliser of a SUPPLIED rank-one symmetric form inside the native u(T+)+u(T-)+u(O_u) algebra on V=M tensor O_u: dimensions, neutrality, commutant and block-phase rank. Selecting the maximal-stabiliser orbit is hypothesis H6'; anomaly cancellation is still needed for the hypercharge ray (T736-T739).",
    "dixon-colour-conjugate-completion-certificate": "Actual RationalDixonZ2 product: right alpha-odd unit complex structure, coefficientwise colour as a NON-derivation module action, J=kappa R_U and multiplication-generated chirality. Vector-like weak action is a route-specific NO-GO; no boundary fold or Hahn completion is used (T745).",
    "octonion-bimodule-order-zero-certificate": "Supplied six-sector SM module: exact commutant and bilinear equations, diagonal order-zero failure and one commuting split. Transpose is an opposite action, so the old Hom_A(V,V^T) notation was ill-typed; split uniqueness requires extra assumptions (T719-T720).",
    "anomaly-global-form-neutral-singlet-certificate": "Supplied six-sector charges: symbolic anomaly cubic, conditional neutral ray and legacy sixth-root census. The neutral-only count 36 is NOT its continuous group kernel. Use six-sector-continuous-kernel for a fixed lattice (T722).",
    "generation-triality-no-go-certificate": "Albert cyclic automorphism and all-bilinear N^2 amplification. Permutation divisibility is checked for FREE actions, not merely faithful ones; selecting minimal N=3 is extra input. Symmetric Majorana forms have dimension N(N+1)/2 (T731).",
    "complex-octonion-clifford-h1-certificate": "Irreducible nonfaithful Cl(0,7) octonion module: represented image M8, abstract Clifford algebra has two M8 summands. SU3 branching uses standard compact representation theory. Scalar commutant does not supply physical chirality.",
    "two-tier-full-derivation-certificate": "Complete ALL-128-weight derivation calculation for the actual finite nonassociative Dixon-Z2 boundary: rational lifts attain the modular upper bound 26. Independently rechecked by exact rational elimination (T725). No compact su3 by product derivations; non-derivation module symmetries and the full Hahn completion are not ruled out.",
    "semisimple-commuting-right-actions": "Complete unitary-equivalence multiplicity classification of faithful commuting C+M_d(C) right actions for a SUPPLIED left semisimple module. Finite integer input limits; seven cases on the specified 16-dimensional split. Does not select algebras or identify Dixon with an associative algebra.",
    "semisimple-odd-intertwiner-rank": "Maximum rank and complex Hom dimension of an odd right-linear map for SUPPLIED graded C+M_d multiplicities. Full-rank selection is an additional assumption, not inferred from first order or CCDR.",
    "six-sector-anomaly-polynomial": "Exact multivariate polynomial expansion for six SUPPLIED linear charge forms with signed multiplicities +6,+2,-3,-3,-1,-1. Does not derive matter content or select a hypercharge plane.",
    "six-sector-continuous-kernel": "All 64 retained-sector central kernels on a FIXED supplied integral lattice, by determinantal divisors; centre dimension/components and full Lie-kernel dimension. Noncentral inactive factors explicit; not a finite root census or gauge-group selection.",
    "octonion-opposite-clifford-certificate": "Actual octonion conjugation exchanges left and conjugated right multiplication, opposite Clifford volumes and exact rank-64 represented image. Abstract Cl(0,7) has two M8 summands; physical chirality is not selected.",
    "labelled-skew-order": "Partial labelled reconstruction: positive support of a SUPPLIED real skew matrix, required to be transitive. Rejects cycles and nontransitivity. Not an order reconstruction from arbitrary unlabelled CFS data or a full SJ-to-CFS functor.",
    "semisimple-odd-scalar-channels": "Supplied graded complex bimodule and central potentials: factor-changing odd first-order channels with common right spectator, copy labels, block dimensions and all central charges. Not actual Omega rank, same-factor adjoint classification, native selection or physical chirality; empty channel list uses an explicit -1 sentinel.",
    "field-native-anticommutator-potential": "Actual O or Dixon/Z2 product in the declared coordinate metric: ||ab+ba||^2. Diagonal generally nonzero; the imaginary-O isotropic-moment theorem does not extend to the full128-coordinate fibre.",
    "field-native-order-three-automorphism": "Actual norm-preserving native order3 product automorphism cycling i,j,k and il,jl,kl in every coefficient block. Commutes with Dixon twist; no selected physical flavour or weak action.",
    "finite-z2-gft-sextic-frg": "Specified four-real-mode radial GFT sextic projection at mu>-1,g,h>=0: three betas, complete Jacobian and generated octic. Not a closed full flow, AS equivalence or the flow of the larger native-matter model.",
    "compact-action-matrices": "Actual compact derivations restricted to the native left nucleus; matrices are not physical matter representations.",
    "compact-action-generated-algebra-dimension": "Exact positive-word associative closure without adjoining identity; actual result 18 is not the unital dimension 19.",
    "compact-action-bicommutant-certificate": "Row [nonunitalGeneratedDim,commutantDim,bicommutantDim,equality]; row-major vectorisation, exact inclusion. Equality=0 can be correct, not a failed computation.",
    "compact-action-fixed-projector": "Orthogonal projector onto the simultaneous kernel of all compact restricted actions; not dimension minus rank of the operator span.",
    "full-multiplication-envelope-certificate": "Reproduced historical full-envelope result with rational factor closures [256,16,2,8192,16384], reusing TwoTierOperatorAlgebra grounding; not a new physical gauge classification.",
    "envelope-supplied-su3": "Explicit arbitrary eight-generator su3 on octonion axes 0,1,2 in every quaternion/crossed block: eight complex triplets plus forty singlets; not fixed-product derivations or selected colour.",
    "semisimple-chiral-anomaly-coefficients": "Supplied graded canonical bifundamentals: exact gravitational/cubic central polynomial, mixed and pure SU anomalies and SU2 parity. Does not select Weyl chirality, native algebra or a physical hypercharge subspace.",
    "semisimple-chiral-intersection": "Minimal-projection signed multiplicity intersection matrix, not the dimension-weighted central trace. Opposite-J closure makes it antisymmetric; nondegeneracy is tested, not assumed.",
    "semisimple-graded-first-order-certificate": "Exact odd first-order dimension, signed dimensions, opposite-J multiplicity closure and intersection rank for a supplied algebra-compatible grading.",
    "semisimple-graded-first-order-projection": "Complete orthogonal odd first-order projection on supplied semisimple bimodules; neither a selected Dirac operator nor physical chirality.",
    "cfs-hermitian-coercivity-certificate": "Exact finite Pauli moment coercivity B>=4Tr(M^2)>=(Tr M)^2 without fixed depth. Supports a separate fixed-C2 Borel-measure existence proof; does not identify a vacuum or coupled minimiser.",
    "semisimple-bimodule-gauge-certificate": "Canonical bifundamental gauge-image dimension, central-kernel components, reverse-copy closure and left/right faithfulness of a supplied semisimple module. Neither the graph nor a physical gauge group is selected.",
    "semisimple-bimodule-first-order-projection": "Exact orthogonal first-order projection on a supplied complete rectangular semisimple bimodule descriptor, including multiplicity spaces; not a selected SM algebra or spectrum.",
    "semisimple-bimodule-first-order-certificate": "Exact complex dimensions of left/right/joint commutants and the full first-order space, residual and idempotence defects for a supplied semisimple bimodule.",
    "regular-bimodule-first-order-factors": "Canonical traceless-left factors A|B of the Hilbert-Schmidt first-order projection on the regular M_n bimodule in row-major coordinates; supplied complex-linear rational-coefficient slice only.",
    "regular-bimodule-first-order-projection": "Exact orthogonal projection onto D(X)=AX+XB, equivalently [[D,L_a],R_b]=0 on the full regular M_n bimodule. Does not select an internal algebra, grading, or physical matter.",
    "octonion-transported-endpoint-projector": "Exact parallel-zero-mode intersection for supplied orthogonal central-complex-linear endpoint transport. Grade-mixing transport can remove equal-sign modes; grade reversal can restore opposite-sign modes. No foundation transport is derived.",
    "cfs-hermitian-sphere-rotate": "Exact rational Cayley rotation of one Hermitian Pauli support vector, preserving all weights, traces, radii and determinant depths; no minimiser or physical transport inferred.",
    "cfs-hermitian-sphere-rotation-jets": "Exact right angular action and boundedness derivatives including clipping kinks; a negative derivative certifies feasible position descent at fixed moments, not a global vacuum.",
    "cfs-fixed-moment-weight-descent": "Exact Euclidean projected weight descent preserving volume, integrated trace and determinant depth. Nonzero descent is feasible only after checking positivity/tangent-cone conditions.",
    "cfs-fixed-moment-descent-certificate": "Norm, exact action/cap linear and quadratic coefficients, conservative feasible step, new functionals and constraint rank. A positive nonstationary step disproves local minimality, not global optimality.",
    "conditional-majorana-charge-residual": "Supplied rational singlet charges and symmetric bare mass matrix: residual (y_i+y_j) M_ij for continuous U(1). Does not select neutral states or a scalar sector.",
    "conditional-majorana-charge-certificate": "Exact rank bound m0+2 sum min(mq,m_minus_q), forced nullity, residual norm and singlet anomaly sums. Charged opposite pairs can have invertible invariant masses.",
    "octonion-conditional-orbifold-projector": "Two exact signs +/-1, internal grading tentatively mapped to spacetime gamma5; matching endpoint signs retain a sector, opposite signs no constant mode. Actual foundation reconstruction missing.",
    "octonion-conditional-orbifold-certificate": "Columns real dimension, constant-mode rank, idempotence defect, complex commutator, compressed odd Clifford rank, odd leakage rank. Internal conditional model only.",
    "cfs-hermitian-insertion-potentials": "Arbitrary admissible probe rows [a,vx,vy,vz], including zero-weight off-support insertions; output trace, depth, first action/cap potentials and diagonal kernels. No global supporting inequality asserted.",
    "cfs-hermitian-weight-kkt": "Supplied [eta>=0,alpha,beta,cap]; rows weight, residual, weight*residual, cap slack, cap complementarity. Finite weight KKT diagnostics are not global or position stationarity.",
    "conditional-generation-anomalies": "Six supplied charges on explicitly assumed Q,U,D,L,E,N left-handed representation types. Exact SU3 cubed, SU3 squared Y, SU2 squared Y, gravitational, cubic Y and global SU2 residuals; no derived matter.",
    "conditional-linear-anomaly-charges": "Parameters [q,n,s]; all linear constraints solved, cubic 18q[(3q-n)^2-s^2]. Generic and exceptional branches distinguished; anomalies do not select Y or a neutral neutrino.",
    "compact-mixed-action-certificate": "Row [compactDerDim,compactLeftDim,intersection,preservesCompactLeft,sumDim]; [D,L_a]=L_D(a), intersection zero by the unit. No physical gauge selection.",
    "compact-left-spectral-compatibility": "Full coefficient-space centralizers of central complex i, grading, legacy fixed Dirac, real structure and their intersection. Fixed-Dirac symmetry is not full fluctuated gauge covariance.",
    "octonion-graded-double-generators": "Opposite-volume diag(L_i,-L_i) on O+O; algebraic grading extension, not physical Weyl selection.",
    "octonion-graded-complex-double-generators": "Realification of central complexification of the opposite-volume double, dimension 32 over Q; native octonion operations retained.",
    "octonion-graded-complex-double-grading": "Off-diagonal sector exchange anticommutes with all seven lifted Clifford generators; no sector is physically selected.",
    "octonion-graded-double-complex-structure": "Central i on the realified double; square -I, commuting with grading and Clifford generators. Distinct from antilinear real structure.",
    "octonion-graded-complex-double-certificate": "Row [dimension,CliffordFailures,gradingFailures,complexFailures,minusVolumeRank,plusVolumeRank]; exact algebraic module, no Lorentzian interpretation.",
    "cfs-hermitian-weight-jet": "One tangent per support atom; rows S,B,V,T and coefficients 0,1,2 for affine weight perturbations on arbitrary fixed Hermitian support. Positivity and cap feasibility must be tested separately.",
    "conditional-two-point-dirac": "Supplied C+C real even finite spectral model, dimension 8 real, with arbitrary Gaussian rational link h; self-adjoint, not selected by CCDR or identified with SM Higgs.",
    "conditional-two-point-spectral-certificate": "Row [realDim,orderZeroFailures,firstOrderFailures,selfAdjoint,JDcommutes,gradingOdd,TrD2,TrD4]; finite candidate only, no orientability or SM claim.",
    "conditional-two-point-real-structure": "Complex conjugation followed by interchange of left/right labels on the conditional two-point bimodule; not the legacy real structure.",
    "conditional-two-point-grading": "Label-parity grading on the conditional two-point bimodule; not physical chirality selection.",
    "box-anisotropic-completion-certificate": "Positive orientation tensions, same length as extents. Row [volume,weightedArea,rootFreeScore,sharpBound,gap,stationary]; conditional fixed-volume box shape, not fold-axis or spinor selection.",
    "occupation-compact-extension-certificate": "Two native word rounds on the actual occupation basis and full compact colour/J commutant. Full parameter rank excludes nonzero restrictions of ambient binary derivations, not all ambient derivations or enlarged action classes.",
    "occupation-compact-extension-relations": "Rows [round,word column,ambient coordinate,coefficients...]; exact necessary Leibniz constraints, with native pivot-column reconstruction and original nonassociative parentheses.",
    "radical-product-recovery-certificate": "Actual W x W basis products recover every N axis. Certifies injectivity of the binary-defect map on all End(N), not physical gauge selection.",
    "radical-binary-defect-recovery": "Require a 128x128 X supported N to N and zero on W. Sign-normalized native Leibniz-defect columns recover exactly all radical columns of X.",
    "finite-dirac-fluctuation-adjoint-defect": "Rational phi; actual legacy D+phi H adjoint-defect norm. Nonzero value falsifies self-adjoint spectral-Dirac admissibility for that fluctuation, not all spectral-action Higgs constructions.",
    "cfs-cyclic-shell": "Vec [V,T,q], V>0, q>=1/2, signed trace allowed. Twelve finite rational-Hermitian competitors, not a selected CFS vacuum or general optimum.",
    "cfs-cyclic-shell-curve": "Rational q>=1/2; exact normalized piecewise [q,S,B,Sprime,Bprime,branch]. Its irrational cusp is outside rational inputs; restricted-family diagnostics only.",
    "cfs-mixed-rank-one-shell": "Vec [V,T,q,epsilon] with V>0, q>=1/2 and 0<=epsilon<=1. Eighteen finite rational-Hermitian competitors: six rank-one Pauli core atoms of weight (1-epsilon)V/6 and twelve cyclic-shell atoms of weight epsilon V/12, all normalized to volume V and trace T. This is a variational competitor family; it is not a selected CFS vacuum, a global optimum, a gauge choice or a physical spinor identification.",
    "binary-structure-certificate": "Returns one exact row [dim,mixedProjectionRank,coordinateSkewDim] for the solved ordinary binary-derivation space on the 128-dimensional rational Two-Tier boundary. mixedProjectionRank=0 certifies that every binary derivation is block-diagonal for the associator radical N versus image W under the fixed coordinate radical projector. The skew form is the standard coordinate Euclidean form, not a derived physical compact form or gauge group.",
    "ternary-structure-certificate": "Returns one exact row [dim,mixedProjectionRank,coordinateSkewDim] for the solved ternary associator stabilizer on the 128-dimensional rational Two-Tier boundary. mixedProjectionRank=0 certifies that no ternary stabilizer mixes the associator radical N with the image W under the fixed coordinate radical projector. The skew form is the standard coordinate Euclidean form; dimension counts do not identify a physical compact gauge group.",
    "compact-derivation-structure-certificate": "Returns one exact row [dim,closed,derivedDim,centerDim,killingPositive,killingNegative,killingZero] for the coordinate-skew (compact-type) ordinary binary derivations. Structure constants are recomputed from the native shift product rule; the row is certified only when the subspace is Lie closed. The expected [13,1,12,1,0,12,1] means a 13-dimensional closed compact-type subalgebra with 12-dimensional negative-definite derived part. The abstract semisimple type follows from the dimension classification; this is not a derived physical gauge group, complex structure or admissible module action.",
    "complexification-certificate": "Supplied rational symmetric positive definite metric; complexification answer is conditional on checked adjoint stability, -1 denotes inconclusive.",
    "complex-module-certificate": "Stack G then J; G positive definite, J^2=-I, J orthogonal and commuting with every generator; -1 denotes missing adjoint stability, not irreducibility.",
    "complex-eigenprojector": "Same checked stacked G,J; output is realification of (I-iJ)/2 on the complexification, not a physical Weyl projector.",
    "box-fold-geometry": "At least three strictly positive rational spatial extents; finite box coordinate quotient only.",
    "box-fold-from-self-extent": "Vec [ell0,cg,U0,occupancies...], first three strictly positive and at least three nonnegative occupancies.",
    "box-fold-occupancy-comparison": "One nonnegative occupancy per box extent; returns all occupancy and normalized-isoperimetric minimizer indicators including ties.",
    "divide": "The divisor must be nonzero.",
    "divide-rational": "The divisor must be nonzero.",
    "quotient": "The divisor must be nonzero; the quotient truncates toward zero.",
    "remainder": "The divisor must be nonzero; the remainder is a - truncate(a/b)*b.",
    "quotient-remainder": "The divisor must be nonzero; return quotient then signed remainder.",
    "inverse": "The value must be nonzero, or the square matrix must be nonsingular.",
    "solve": "The matrix must be nonsingular; singular systems, even consistent ones, are outside this operation.",
    "mean": "The sample must be nonempty.",
    "center": "The sample must be nonempty.",
    "population-variance": "The sample must be nonempty; denominator n.",
    "sample-variance": "The sample must contain at least two observations; denominator n - 1.",
    "population-covariance": "Samples must have equal positive lengths; denominator n.",
    "sample-covariance": "Samples must have equal lengths of at least two; denominator n - 1.",
    "condition": "The event must have strictly positive probability.",
    "complement-in": "The first set must be a subset of the second, the explicit universe.",
    "derivative-order": "The derivative order is a nonnegative BigInteger; orders above degree yield the zero polynomial.",
    "betti-number": "The degree is a nonnegative BigInteger; degrees above the complex dimension yield zero. Coefficients are F2.",
    "skeleton": "The degree is nonnegative; higher degrees return the same complex.",
    "simplex-count": "The degree is nonnegative; higher degrees yield zero.",
    "argmin": "The finite feasible set must be nonempty; every tied minimizer is retained.",
    "argmax": "The finite feasible set must be nonempty; every tied maximizer is retained.",
    "minimum": "The finite feasible set must be nonempty; the result is its exact minimum objective value.",
    "maximum": "The finite feasible set must be nonempty; the result is its exact maximum objective value.",
    "minimizers": "The finite feasible set must be nonempty; emit every tied minimizer in set iteration order.",
    "maximizers": "The finite feasible set must be nonempty; emit every tied maximizer in set iteration order.",
    "iterate": "The initial value is rational and the iteration count nonnegative; zero steps return the initial value.",
    "orbit": "Return the initial rational value followed by each iterate, preserving order and repeated states.",
    "compose": "Apply the first relation, then the second; middle Algebra instances must be identical.",
    "transitive-closure": "Include positive-length paths; do not add reflexive pairs except when a cycle implies them.",
    "is-function-on": "Exactly one result for each member of the supplied finite carrier and no relation pairs outside it.",
    "identity-on": "Identity pairs are created only on the explicit finite set, not on all integers.",
}


OWNER_CONDITIONS = {
    "DAOModuleDecompositionAlgebra": {
        "analyze": "Input is a nonempty list of equal-size square rational generators. Unsplit blocks can have UNRESOLVED irreducibility; no physical matter interpretation is inferred.",
        "commutant": "Solves every DG-GD equation exactly; outputs are operators, not subspace bases.",
        "invariant-subspaces": "Constructs invariant rational blocks whose concatenation is invertible; not a guaranteed irreducible decomposition.",
        "factor-preserves-metric": "The selected index must identify one of the three constructed factors; tests X^T G+GX=0 on actual matrices.",
        "factor-preserves-complex-structure": "Valid factor index; tests commutation with the distinguished J, not uniqueness under all automorphisms.",
        "factor-preserves-singlet": "Valid factor index; checks (I-P)XP=0 for the actual singlet projector.",
        "anomaly-traces": "Supplied same-size matrices; returns all mixed tensor components. Physical chiral representation matching remains unresolved."
    },
    "TwoTierAssociatorRegistration": {
        "associator-preservers": "Full rational endomorphism space of the implemented boundary. Signed XOR grading is checked against all basis products before tensor reduction.",
        "ordinary-derivations": "Solves the binary Leibniz identity, distinct from the ternary associator identity.",
        "intersection": "Solves the combined binary and ternary system; no hardcoded dimension.",
        "associator-image": "Basis of the image span of all associators in the algebra, not an operator-space basis.",
        "lie-closed": "Every pairwise operator bracket is tested for membership in the solved exact space.",
        "associator-radical-projector": "Exact common all-slot radical of the ternary tensor. XOR support proves completeness; the result is the coordinate projector, not a physical matter projection.",
        "associator-splitting-certificate": "Requires radical/image complement, faithful ordinary restriction to the image and ternaryDim=radDim^2+ordinaryDim. Checked outputs certify gl(radical) plus the restricted ordinary Lie algebra; no gauge selection or global compact group follows."
    },
    "CCDRFinitePathAlgebra": {
        "connection-octonion-parallel-imaginary-projector": "Exact projector onto parallel imaginary O-sections, including scalar leakage constraints. Supplied links, not a derived complex-axis or physical spin selector. Rejects Dixon.",
        "carrier-native-moment-energy-certificate": "Nonzero actual O/Dixon row factor defines a trace-normalized PSD moment. Self-adjoint purity/rank bounds require the emitted flag; scalar trace/rank bound is universal. No arbitrary-rank 4/9 claim.",
        "dixon-extended-clifford-frame": "Size 10 or 11; different native left/right-nucleus operator frame on the same 128-real carrier, replacing the old ninth generator. Does not extend all nine original operators or select physical chirality.",
        "dixon-extended-clifford-certificate": "Exact positive Clifford, adjoint, central complex-phase, volume and internal grading residuals; native grading fails compatibility with the old R_e4 complex structure. No physical Weyl identification.",
        "dixon-extended-spin-profile": "Input [10 or 11,grading flag 0 or 1]. Exact brackets give A1^3 plus u(1), A1^4 plus u(1), and A1^3 plus u(1) in the tested cases. Dimensions 10/13 must not be misread as colour-plus-weak types.",
        "dixon-clifford-nucleus-boost": "Rational parameter s != +/-1. Actual nucleus conjugation of nine native Clifford elements. Proves the penalised optimum only in the rank<=9 moment class; arbitrary-rank optimum remains open.",
        "octonion-left-spin-centraliser-profile": "Alternative left complex structure within the supplied native spin(7); not a physical weak action or a classified arbitrary endomorphism complex structure.",
        "octonion-full-orthogonal-centraliser-profile": "Adds the seven native L_ei to form so(8); u(4) centraliser does not provide a colour-commuting su(2) on one O carrier.",
        "octonion-colour-weak-certificate": "Requires a unit imaginary octonion. Distinguishes real commutant dimension six from J-linear dimension four; compact colour/J commutant is abelian dimension two. Multiplicity extensions are not excluded.",
        "octonion-spin-transport-certificate": "Invertible eight-dimensional transport. Separately checks metric, induced Cl(0,7) vector covariance and native product compatibility. Internal Spin(7) is not Lorentzian CDT spin transport; lift signs remain supplied.",
        "carrier-odd-clifford-volume-certificate": "Exact left operator Clifford and scalar-volume residuals. Flag excludes any anticommuting extension of this odd system on this carrier, not different embeddings or enlarged modules.",
        "carrier-spin-vector-centre-certificate": "Nine Dixon Clifford rows plus supplied J. Exact vector/spin centre spectra and selected-pair normalizer witness. Global quotient theorem requires the separately verified Clifford representation; no physical gauge selection.",
        "carrier-spin-right-complex-compatibility-form": "Quadratic commutator functional over every embedded imaginary-octonion right complex axis for a supplied frame. Tested native functional, not a derived physical action; it disfavors e4 in the Dixon example.",
        "cfs-hermitian-triple-traces": "Ordered complex closed-chain triple traces of actual Hermitian CFS supports. Exposes information lost by the scalar weight Hessian, not spacetime chirality, a vacuum or an internal complex selector.",
        "analyze": "Typed finite CDT/CST/CFS data plus exactly one independent algebra input. Does not derive a coupling or continuum limit.",
        "finite-operator": "CDT uses finite cochain Hodge-Dirac with positive boundary sizes; CST uses skew link operator on a nonempty order; CFS uses a weight Hessian at fixed support. These operators are not identified across paths.",
        "rg-fixed-points": "Requires an explicitly supplied affine map g'=Ag+b and scale-step definition. Fixed points are not a derived CDT RG flow or continuum proof.",
        "rg-jacobian": "Returns A for the supplied affine map only.",
        "rg-step": "Requires the supplied affine map and a vector of matching coupling dimension.",
        "cfs-boundedness-first-variation": "Legacy two-sided smooth chart, or explicit rightHanded affine germ allowing zero weights and spectral/rank boundaries. Correct square of spectral weight.",
        "cfs-boundedness-second-variation": "Same selected two-sided/right-handed domain; includes all weight/operator cross terms. A boundary right second derivative is not a Hessian.",
        "cfs-right-functional-polynomials": "Requires explicit rightHanded factory. Rows S,B,V,Trace are exact right-germ coefficients t^0 through t^6, including zero-weight insertion pairs; not a global polynomial across later strata.",
        "cfs-right-admissible-radius": "Positive rational radius certifying spin, weights and spectral branch signs through the endpoint. Does not certify volume/trace/boundedness feasibility.",
        "cfs-right-constraint-feasible": "Exact local feasibility of this right affine germ: all nonconstant volume/trace coefficients vanish and the complete boundedness-minus-bound polynomial has nonpositive right sign. Not a full critical-cone solver.",
        "cfs-volume-first-variation": "Sum of supplied weight tangents; zero weights require zero weight tangent for a two-sided chart.",
        "cfs-trace-first-variation": "Derivative of sum w_i tr(x_i), including both weight and operator terms.",
        "cfs-trace-second-variation": "Twice sum dw_i tr(v_i); need not vanish in simultaneous variations.",
        "cfs-constraint-gradients": "Rows dS,dVolume,dTrace,dBoundedness in per-atom (weight,x00,x01=x10,x11) coordinates. Positive weights, indefinite operators, nonzero pair discriminants, feasible supplied bound.",
        "cfs-constraint-jacobian": "Volume/trace rows, plus boundedness only when its upper bound is active. Not the full inequality tangent cone.",
        "cfs-tangent-projector": "I-C^+ C in the declared coordinate metric. Linearized two-sided tangent; straight lines need not be feasible curves.",
        "cfs-descent-direction": "Minus the tangent-projected action gradient; feasible curve descent follows only with independent active constraint gradients.",
        "cfs-stationary-multipliers": "Full affine solution set C^T lambda=-grad S. Empty is nonstationarity. Active boundedness multiplier sign must be checked separately.",
        "cfs-constraint-regular": "Full row rank of active constraint Jacobian (LICQ), not Bernard-Finster's different regular-measure definition.",
        "cfs-tangent-basis": "Complete finite rational basis of ker C, preserving ordered vector-list semantics, including empty lists.",
        "cfs-kkt-multiplier": "Checks exact stationarity, multiplier dimension and active upper-bound kappa>=0. Not sufficiency or full measure/support stationarity.",
        "cfs-lagrangian-hessian": "Full Hessian of S+lambdaV V+lambdaT Trace+kappa B by exact polarization, for any correctly sized multiplier. Minimum interpretation needs KKT/qualification and critical-cone checks.",
        "field-action-kernel": "CDT cochain Hodge-Dirac, CST skew link, or CFS fixed-support weight Hessian. Distinct source objects; no physical selection theorem.",
        "field-action-leibniz-residuals": "All site-unit Leibniz residuals of K tensor id_A. Their vanishing is equivalent to K=0, not an approximate test.",
        "field-action-product-residuals": "All site-unit multiplicativity residuals. Vanishing iff each row is zero or selects one input coordinate with coefficient one.",
        "field-action-unit-preserved": "Every kernel row sums to one. Separate from multiplicativity, invertibility and physical gauge interpretation.",
        "field-action-metric-skew-residual": "K+K^T for the declared standard coordinate metric, not a derived physical inner product.",
        "field-action-apply": "N by 8 octonion or N by 128 actual Dixon-Z2 field coordinates. Linear action Kf is NOT octonion/Dixon multiplication.",
        "field-action-linear-descent": "F must have matching source dimension; existing exact solver enforces FX ker F=0 and barX F=FX. Unique only if F is surjective; F need not preserve products.",
        "field-action-with-kernel": "Supplied square replacement kernel of identical dimension and retained path/algebra context. Does not derive a new geometric operator."
    },
    "IntegralConeMapSpaceAlgebra": {
        "from-cones": "Retain the exact full source and target defining cones without eager reduction or Hom-rank checks. Algebraic queries impose their resource bounds separately.",
        "source": "Return the full source cone, including its defining chain map and both labelled relative pairs.",
        "target": "Return the full target cone, including its defining chain map and both labelled relative pairs.",
        "equal": "Compare both full defining cones; equal ranks or abstract homotopy groups do not identify contexts.",
        "zero": "Construct the zero retained square between the two cones, including both zero vertical maps and the zero square homotopy; use ordinary cone-map construction bounds without a Hom quotient reduction.",
        "homology": "Let E include the allowed degree-zero coordinates and P project onto forbidden lower-left coordinates. With full Hom differentials d0 and d1, compute a full integral kernel basis B of P*d1, then retain outgoing d0*E and incoming allowedRows(d1)*B. Intersect homotopy boundaries with the retained carrier before quotienting; projecting arbitrary boundaries would create false class equalities. Degree-zero coordinates follow increasing degree, row and column with forbidden entries omitted.",
        "homotopy-group": "Return the exact presented additive quotient of retained cone-map cycles by all unrestricted homotopy boundaries which land in that carrier. Keep integral torsion and the full presentation.",
        "homotopy-type": "Return the canonical free rank and nontrivial torsion invariant factors of the restricted integral homotopy quotient.",
        "map-generators": "Return a complete integral basis of all retained cone maps, not merely homotopy classes. Decode each allowed cycle into two vertical maps and the negative upper-right square homotopy. One shared budget spans all reductions and every returned map validation.",
        "class-of": "Require the map's exact source and target defining cones. Flatten allowed total matrix coordinates and project to the integral quotient. This is additive and two maps have equal classes exactly when they admit an unrestricted integral cone homotopy, including torsion effects invisible to induced homology and cohomology.",
        "representative": "Require an element with this exact retained group presentation and lift it to a validated retained square in this space. This is a deterministic set-theoretic section, not generally an additive section. Generic AbelianGroupElement retains its presentation rather than geometric provenance.",
        "representatives": "Return retained maps representing the nonzero minimal Smith generators: torsion first, then free. A zero quotient returns an empty list even when the full map lattice is nonzero. One budget covers every reduction, lift and square validation; no truncated list is returned.",
    },
    "IntegralConeEquivalenceAlgebra": {
        "from-map": "Solve simultaneously for a reverse map in the retained-square carrier and both integral cone inverse homotopies. Return the original forward map, the solved backward square, and exact witnesses GF -> identity_source and FG -> identity_target. Smith inconsistency or divisibility obstruction is OPERATION_UNDEFINED. One budget includes all solving, block decoding, endpoint compositions and complete equivalence validation.",
        "from-data": "Require opposite maps between identical full defining cones and exact witnesses GF -> id_source and FG -> id_target. Both square witnesses and both actual degree-raising homotopies are retained. Homotopic but unequal endpoint maps cannot replace these exact composites. Raw Data membership does not assert mutual compatibility.",
        "identity-on": "Construct the full cone identity square in both directions with stationary zero witnesses, retaining every formal zero degree.",
        "from-square-isomorphism": "Both vertical chain maps must be square and unimodular in every degree. Invert the actual witnessed square, preserving its transported chosen homotopy, and attach stationary homotopies to both identity composites. Total cone-matrix invertibility alone is insufficient. The complete conversion shares one budget without inverse search.",
        "compose": "This after before; require the exact defining middle cone. For before=(F,G,H,K), after=(A,B,J,L), retain maps AF, GB and witnesses GJF+H, AKB+L. Transport and concatenate actual supplied witnesses without inverse search, sharing all intermediate and final validations. Composition is associative and unital on retained data.",
        "inverse": "Swap forward/backward maps and source/target homotopies; do not negate witnesses or solve again. Involution holds, but composing with the inverse need not give stationary identity witness data or fix raw chains.",
        "equal": "Compare full defining cones, actual opposite squares and both homotopy matrix families; nonzero witness loops remain distinct.",
        "source": "Return the exact defining source cone, including all labelled relative pairs and the defining chain map.",
        "target": "Return the exact defining target cone, including all labelled relative pairs and the defining chain map.",
        "forward": "Return the supplied forward square with its actual chosen square homotopy.",
        "backward": "Return the supplied opposite square with its actual chosen square homotopy.",
        "source-homotopy": "Return the actual homotopy from backward after forward to the source cone identity.",
        "target-homotopy": "Return the actual homotopy from forward after backward to the target cone identity.",
        "data": "Return immutable references to both opposite cone maps and both validated integral homotopies.",
        "maps": "Return [forward, backward] as two ordered ChainConeMap wrappers, retaining equal entries.",
        "homotopies": "Return [source-homotopy, target-homotopy] as two ordered ConeHomotopy wrappers, retaining equal entries.",
        "homology-map": "Return the forward covariant integral homology map in the supplied nonnegative degree, retaining presentations and torsion.",
        "inverse-homology-map": "Return the backward covariant integral homology map, the inverse of the forward map with full presentations retained.",
        "homology-maps": "Return [forward, backward] induced homology maps under one shared budget across all four endpoint reductions. They are mutual inverses with presentations and torsion retained.",
        "cohomology-map": "Return the forward square's contravariant integral cohomology map from target to source in the supplied nonnegative degree.",
        "inverse-cohomology-map": "Return the backward square's contravariant integral cohomology map from source to target; it is inverse to the forward pullback.",
        "cohomology-maps": "Return [forward pullback, backward pullback] under one shared budget across all four endpoint reductions, with contravariant direction, presentations and torsion retained.",
        "on-chain": "Require the exact source cone and push the chain forward, including negative zero degrees. ILeftProjectionOperation returns the actual second ConeChain carrier wrapper.",
        "inverse-on-chain": "Require the exact target cone and push the chain backward. ILeftProjectionOperation returns the actual second ConeChain carrier wrapper; raw chains need not round-trip identically.",
        "on-cochain": "Require the exact target cone and pull the cochain to the source, including degree zero. ILeftProjectionOperation returns the actual second ConeCochain carrier wrapper.",
        "inverse-on-cochain": "Require the exact source cone and pull the cochain to the target, including degree zero. ILeftProjectionOperation returns the actual second ConeCochain carrier wrapper.",
        "source-homotopy-on-chain": "Act by the retained source H, raising chain degree: DH(c)+H(Dc)=c-GF(c). Require the exact source cone; return the actual second ConeChain wrapper through ILeftProjectionOperation.",
        "target-homotopy-on-chain": "Act by the retained target K, raising chain degree: DK(c)+K(Dc)=c-FG(c). Require the exact target cone; return the actual second ConeChain wrapper through ILeftProjectionOperation.",
        "source-homotopy-on-cochain": "Require the exact source cone and positive degree. Apply the shifted transpose of the retained source H, lowering degree and satisfying the dual inverse identity through the actual ILeftProjectionOperation second carrier wrapper.",
        "target-homotopy-on-cochain": "Require the exact target cone and positive degree. Apply the shifted transpose of the retained target K, lowering degree and satisfying the dual inverse identity through the actual ILeftProjectionOperation second carrier wrapper.",
    },
    "IntegralConeHomotopyAlgebra": {
        "inverse-homotopies": "Return exactly [GF -> identity_source, FG -> identity_target] for the same deterministically solved reverse retained square G. Both witnesses may mix cone blocks; their degree ranges retain their own full cones. Inconsistency raises OPERATION_UNDEFINED rather than an empty list. One shared budget includes solve, square decoding, both composites and both witness validations.",
        "are-homotopic": "Require identical full source and target defining cones and solve all equations D K + K D = to - from simultaneously over Z. A Smith divisibility or consistency obstruction returns false; resource exhaustion raises IMPLEMENTATION_FAILURE. Equality of all induced homology and cohomology maps is not sufficient.",
        "between": "Solve the complete integral cone homotopy system with free Smith coordinates zero. Return one validated witness retaining the exact endpoint squares. Integer inconsistency raises OPERATION_UNDEFINED; solving and reconstruction share one budget.",
        "solution-generators": "Return one particular homotopy followed by a full integral basis of zero-to-zero homogeneous witnesses. Every solution is the particular witness plus arbitrary integer combinations of the remaining entries; this is an affine parametrization, not an enumeration. Inconsistent systems return an empty list. Solve, zero-endpoint construction and every generator validation share one budget; no truncated family is returned.",
        "is-contractible": "Construct the zero and identity cone maps and decide whether an integral zero-to-identity homotopy exists. Endpoint construction and the whole solve share one budget. This does not require the defining chain map to be strictly invertible. Equation, unknown or work limits raise IMPLEMENTATION_FAILURE rather than false.",
        "contract": "Construct a validated integral zero-to-identity cone homotopy by solving all coupled degree equations. The defining map need not be a strict isomorphism. A contraction fills cycles and dual cocycles through the existing typed actions. An obstructed system raises OPERATION_UNDEFINED. Endpoint construction, solving and witness validation share one budget.",
        "from-data": "Require identical full source and target cones and one matrix K_n through the maximum formal cone dimension. Validate shifted shapes and D K + K D = to - from in every degree under one shared budget. Data membership alone does not assert equations or evaluable combined ranks.",
        "stationary": "Retain the exact same endpoint cone map and choose zero witness matrices in every formal degree, with all rectangular and terminal zero shapes. Zero witnesses are not substituted for other supplied loops.",
        "contract-isomorphism": "Require the defining chain map F to be degreewise unimodular. Construct a homotopy from the zero cone map to identity with K(t,s)=(0,F^-1 t). A single budget includes inversion, both endpoint constructions and complete witness validation. Acyclicity alone does not meet this operation's strict isomorphism precondition.",
        "from": "Return the exact starting cone map including both vertical maps and its original square witness.",
        "to": "Return the exact finishing cone map including both vertical maps and its original square witness.",
        "source": "Return the full common source cone, including its exact defining chain map and labelled relative pairs.",
        "target": "Return the full common target cone, including its exact defining chain map and labelled relative pairs.",
        "data": "Return immutable endpoint maps and every actual degree-raising integral witness matrix. No quotient by higher homotopy or witness normalization is applied.",
        "reverse": "Swap the retained endpoint maps and negate every K_n under one shared validation budget; reversing twice gives the original witness.",
        "then": "Chronologically concatenate homotopies only when the exact joining cone map, including its square witness, agrees. Add the actual K matrices; concatenation is associative and has stationary zero witnesses as units.",
        "add": "Require identical full source and target cones, then add both endpoint maps and actual K matrices. Share one budget across both endpoint sums and full witness validation.",
        "scale": "Scale both endpoint cone maps and all K matrices by an arbitrary integer. ICustomMemberOperation returns the first ConeHomotopy carrier wrapper; both endpoint calculations and validation share one budget.",
        "precompose": "Require the before-map target to equal the exact source cone. Compose both endpoints and use K_n B_n with one budget across both compositions, matrix transport and final validation.",
        "postcompose": "Require the after-map source to equal the exact target cone. Compose both endpoints and use A_(n+1) K_n with one budget across both compositions, shifted transport and final validation.",
        "equal": "Compare both exact endpoint cone maps and every actual witness matrix; equal endpoints need not imply equal witnesses.",
        "chain-matrix": "For a nonnegative degree n return K_n from source cone degree n to target degree n+1. Preserve shaped zero matrices outside the retained formal range.",
        "cochain-matrix": "For a nonnegative degree n return the transpose of K_(n-1), from target cone cochains in degree n to source degree n-1. At n=0 retain the 0-by-target-rank zero shape despite the absence of negative typed cochains.",
        "chain-matrices": "Return the immutable complete retained list K_0 through K_D, D the maximum formal cone dimension. Both empty cones give an empty list. Formal zero slots are retained.",
        "cochain-matrices": "Return shifted transposes in degrees 0 through D+1 under one shared list budget, including initial and terminal shaped zeros. When both cones are empty the list contains one 0-by-0 matrix.",
        "on-chain": "Require the exact source cone. Apply K_n and return a ConeChain on the target in degree n+1 through ILeftProjectionOperation using the actual second carrier wrapper. Negative zero chains are allowed. D K(c) + K D(c) = to(c) - from(c); on cycles this gives a typed filling.",
        "on-cochain": "Require the exact target cone and positive degree n. Apply transpose K_(n-1) and return a ConeCochain on the source in degree n-1 through ILeftProjectionOperation using the actual second carrier wrapper. Delta K* + K* Delta = to* - from*. Degree zero uses cochain-matrix instead.",
        "homology-maps": "Return exactly [H_n(from),H_n(to)] on retained integral presentations. The two homomorphisms agree and retain torsion; all four endpoint reductions and both inductions share one budget.",
        "cohomology-maps": "Return exactly [H^n(from),H^n(to)] as equal contravariant homomorphisms with exact target-to-source integral presentations and torsion. All four reductions and both inductions share one budget.",
    },
    "IntegralConeChainAlgebra": {
        "zero-on": "Construct zero coordinates in the requested homogeneous degree of the exact retained cone. Chain degrees are arbitrary integers; every negative group is zero.",
        "basis-on": "Return the ordered coordinate unit basis, with target coordinates before shifted source coordinates. Each output retains the exact cone and degree; a rank-zero group yields an empty list.",
        "add": "Require the exact same defining cone and degree, then add integral coordinates. Equal dimensions or abstract homology types are insufficient.",
        "subtract": "Require the exact same cone and degree and subtract coordinates without changing the retained context.",
        "negate": "Negate all coordinates, retaining the defining cone and homogeneous degree.",
        "scale": "Multiply all coordinates by the supplied integer. No coefficient bit-length cap; retain the exact cone and degree.",
        "equal": "Compare the exact defining cone map, homogeneous degree and all integral coordinates, not classes modulo boundaries.",
        "cone": "Return the exact retained cone and defining chain map.",
        "degree": "Return the homogeneous degree in the registered degree carrier.",
        "coordinates": "Return immutable target-first and shifted-source integral coordinates.",
        "with-coordinates": "Replace coordinates only when their length matches the full cone group in the retained degree. Return the first carrier wrapper through ICustomMemberOperation.",
        "is-zero": "Whether every coordinate is zero; no quotient by boundaries is taken.",
        "class-of": "Require a cycle or cocycle as appropriate and project to its retained integral quotient presentation, including torsion. The reduction and class projection share one computation budget.",
        "representative": "Use the typed value only for its cone and degree. Require equality with its exact integral group presentation and return a representative with that cone and degree. Anonymous abelian elements carry presentation equality, not independent geometric provenance; reduction and lifting share one budget.",
        "boundary": "Apply the signed cone boundary D_n and return a ConeChain in degree n-1, allowing negative zero degrees. D squared is zero.",
        "is-cycle": "Check D_n c=0 on the retained cone; negative zero chains are cycles.",
        "is-boundary": "Decide integral solvability of D_(n+1) b=c. Exact divisibility is required; resource exhaustion is IMPLEMENTATION_FAILURE, never false.",
        "bounding-coordinates": "Solve D_(n+1) b=c over integers and return one deterministic coordinate solution. Non-boundaries raise OPERATION_UNDEFINED; the kernel parametrizes the other solutions.",
        "bounding-chain": "Return one typed primitive b on the same cone in degree n+1 with boundary b=c. All integer degrees, including negative zero groups, are retained; non-boundaries are OPERATION_UNDEFINED.",
        "homologous": "Require the exact same cone and degree and require both operands to be cycles. Decide whether their difference bounds, sharing one budget for both cycle checks and the integer solve.",
        "homology": "Return the constructive integral homology in the retained degree, including adjacent zero presentation shapes at negative degrees.",
        "cycle-generators": "Return typed representative cycles for the full integral homology generating set, including torsion. Reduction and complete generator extraction share one budget; no partial list is returned.",
        "target-part": "Extract the relative target chain t in degree n from (t,s). This coordinate projection generally does not commute with boundary.",
        "source-part": "Extract the relative source chain s in degree n-1, retaining negative zero groups. Projection anticommutes with the unshifted source boundary.",
        "include-target": "Require the exact full target pair of the cone map and insert a relative chain t as (t,0) in the same degree. This commutes with boundary.",
        "lift-source": "Require the exact full source pair and insert a relative degree k chain s as (0,s) in cone degree k+1. This coordinate section is not generally a chain map: D lift(s)=include(Fs)-lift(ds).",
    },
    "IntegralConeCochainAlgebra": {
        "zero-on": "Construct zero coordinates in the requested homogeneous degree of the exact retained cone. Cochain degrees are nonnegative.",
        "basis-on": "Return the ordered coordinate unit basis, with target coordinates before shifted source coordinates. Each output retains the exact cone and degree; a rank-zero group yields an empty list.",
        "add": "Require the exact same defining cone and degree, then add integral coordinates. Equal dimensions or abstract homology types are insufficient.",
        "subtract": "Require the exact same cone and degree and subtract coordinates without changing the retained context.",
        "negate": "Negate all coordinates, retaining the defining cone and homogeneous degree.",
        "scale": "Multiply all coordinates by the supplied integer. No coefficient bit-length cap; retain the exact cone and degree.",
        "equal": "Compare the exact defining cone map, homogeneous degree and all integral coordinates, not classes modulo boundaries.",
        "cone": "Return the exact retained cone and defining chain map.",
        "degree": "Return the homogeneous degree in the registered degree carrier.",
        "coordinates": "Return immutable target-first and shifted-source integral coordinates.",
        "with-coordinates": "Replace coordinates only when their length matches the full cone group in the retained degree. Return the first carrier wrapper through ICustomMemberOperation.",
        "is-zero": "Whether every coordinate is zero; no quotient by boundaries is taken.",
        "class-of": "Require a cycle or cocycle as appropriate and project to its retained integral quotient presentation, including torsion. The reduction and class projection share one computation budget.",
        "representative": "Use the typed value only for its cone and degree. Require equality with its exact integral group presentation and return a representative with that cone and degree. Anonymous abelian elements carry presentation equality, not independent geometric provenance; reduction and lifting share one budget.",
        "coboundary": "Apply transpose(D_(n+1)) and return a ConeCochain in degree n+1. Coboundary squares to zero.",
        "is-cocycle": "Check transpose(D_(n+1)) u=0 in integral coordinates.",
        "is-coboundary": "Decide whether transpose(D_n) v=u has an integer solution. At degree zero this holds exactly for the zero cochain, even though negative typed cochains are absent.",
        "cobounding-coordinates": "Solve transpose(D_n) v=u integrally. At degree zero the zero cochain returns empty primitive coordinates; a non-coboundary is OPERATION_UNDEFINED.",
        "cobounding-cochain": "Require positive degree and integral solvability, then return a typed primitive in degree n-1 on the exact cone. At degree zero use cobounding-coordinates because this carrier excludes negative cochains.",
        "cohomologous": "Require the same exact cone and degree and two cocycles; decide whether their difference is an integral coboundary. Both checks and the solve share one budget.",
        "cohomology": "Return constructive integral cohomology in the retained natural degree, preserving cocycle bases, presentations and torsion.",
        "cocycle-generators": "Return typed integral cocycle representatives for the full cohomology generating set, including torsion. One budget covers reduction and complete extraction.",
        "target-part": "Restrict a cone cochain (u,v) to its relative target component u in degree n. This pullback along inclusion commutes with coboundary.",
        "source-part": "Require positive cone degree and extract the relative source cochain v in degree n-1. This coordinate projection generally does not commute with coboundary; degree zero cannot produce a negative typed relative cochain.",
        "include-source": "Require the exact full source pair and insert a degree k relative cochain v as (0,v) in cone degree k+1. This is the shifted projection pullback and anticommutes with source coboundary.",
        "lift-target": "Require the exact full target pair and insert a relative cochain u as (u,0) in the same cone degree. The coordinate lift is generally not a cochain map: delta lift(u)=lift(delta u)+include(F* u).",
        "evaluate": "Pair with a ConeChain only when the exact defining cone and degrees coincide. Return the integer dot product; pairing satisfies <delta u,c>=<u,Dc> and is preserved by cone-map pushforward and pullback.",
    },
    "IntegralChainConeMapAlgebra": {
        "has-retained-homotopy-inverse": "Decide whether there is an upper-triangular reverse cone map G in the retained-square carrier and unrestricted witnesses GF + DH + HD = identity_source, FG + DK + KD = identity_target. Solve all equations simultaneously over Z with Smith divisibility. This is not a decision for unrestricted total cone chain maps: even a total cone isomorphism may return false. Resource exhaustion raises IMPLEMENTATION_FAILURE.",
        "retained-homotopy-inverse": "Solve for one reverse retained square with zero lower-left total matrix blocks and both unrestricted inverse homotopies. Decode the diagonal blocks into vertical chain maps and minus the upper-right block into the actual square witness. Return the same ChainConeMap carrier through IOneOperandOperation. No solution is OPERATION_UNDEFINED; the deterministic inverse need not be a strict inverse or the inverse of its inverse on actual retained data.",
        "zero-between": "Construct the zero map between any two exact defining cones, with zero vertical maps and stationary zero witness on S->Tprime. All construction and compatibility checks share one budget.",
        "zero-like": "Return zero-between for the retained exact source and target cones, without changing their defining maps.",
        "is-zero": "Test both vertical maps and every actual homotopy matrix for zero; nonzero loop witnesses are not zero maps.",
        "is-identity": "Require equal exact defining cones, identity vertical maps and zero actual homotopy matrices. Zero objects can have identical identity and zero maps.",
        "add": "Require identical full source and target defining maps, then add both vertical maps and actual witnesses. Parallel maps form an abelian group and composition is bilinear. Construction and final validation share one budget.",
        "subtract": "Require identical full source and target defining maps and subtract both vertical maps and actual witnesses. One budget covers the complete intermediate negation, addition and validation.",
        "negate": "Negate both vertical maps and all witness entries under one construction and validation budget; the cone contexts are unchanged.",
        "scale": "Multiply both vertical maps and the actual witness by any integer, with no coefficient bit-length cap. ICustomMemberOperation returns the first ChainConeMap carrier wrapper. Complete construction and validation share one budget.",
        "is-square-isomorphism": "Test that both vertical maps a and b are degreewise square and unimodular over Z, sharing one budget across all their Smith reductions. This is invertibility of the retained square and is distinct from total cone-matrix invertibility.",
        "inverse-square": "Require degreewise unimodular vertical maps; swap the exact cones, invert a and b, and retain the transported reverse witness -b^-1 H a^-1. Both compositions are the exact identities including their chosen witnesses. One budget covers both inverses, all witness transports and final validation. Noninvertible vertical maps raise OPERATION_UNDEFINED even if the total cone matrix is invertible.",
        "is-chain-isomorphism": "Test every total signed cone matrix through the maximum formal degree for square unimodularity, sharing one budget across assembly and Smith reductions. Rectangular vertical blocks can give invertible total matrices even when the square has no inverse-square. Combined-rank or work exhaustion raises IMPLEMENTATION_FAILURE, never a false mathematical decision.",
        "on-chain": "Require the exact source cone, including its defining map. Apply the signed cone-map matrix to a typed chain and return the actual ConeChain second-carrier wrapper via ILeftProjectionOperation. Preserve degree; negative zero chains map to negative zero chains on the target cone.",
        "on-cochain": "Require the exact target cone and pull back using the transposed signed matrix. Return the actual ConeCochain second-carrier wrapper via ILeftProjectionOperation, on the source cone in the same natural degree. Matrix assembly, transpose and application share one budget.",
        "from-data": "Validate all four full labelled endpoints and the exact supplied witness H:bF->Ga. Data membership only asserts individually valid nonnull components. Construction shares the two composite calculations and rejects incompatible maps or reversed witnesses as OPERATION_UNDEFINED; it does not eagerly reduce cone homology.",
        "data": "Return immutable source and target cones, both vertical chain maps a and b, and the exact chosen integral homotopy H. No witness normalization or replacement is performed.",
        "identity-on": "Construct the identity of the supplied exact cone with identity vertical maps and the stationary zero homotopy on its defining map. Construction and validation share one budget.",
        "from-homotopy": "For a supplied H:F->G use identity vertical maps and the retained H to map Cone(F) to Cone(G). The degree n matrix has -H_(n-1) in its upper-right block. Conversion of the reverse homotopy gives a strict inverse cone map; no homotopy search is used.",
        "source": "Return the full source cone, including its exact defining chain map F.",
        "target": "Return the full target cone, including its exact defining chain map G.",
        "source-map": "Return the retained vertical chain map a between the sources of F and G.",
        "target-map": "Return the retained vertical chain map b between the targets of F and G.",
        "homotopy": "Return the actual witness H:bF->Ga. Nonzero loops remain observable even when the square commutes strictly.",
        "equal": "Compare source and target cone contexts, both vertical maps and the full chosen homotopy. Abstract cone homology or equality of square maps alone does not imply equality.",
        "compose": "Apply the right operand first, requiring the exact defining map at the joining cone. Compose vertical maps and retain b_after H_before + H_after a_before by chronological witness transport. The whole operation, including both transports and final validation, shares one budget.",
        "chain-matrix": "For natural degree n return [[b_n,-H_(n-1)],[0,a_(n-1)]], with target coordinates before shifted source coordinates in each cone. Retain rectangular and zero shapes; degree zero omits the shifted blocks.",
        "cochain-matrix": "Return the transpose of the degree n cone map; pullback goes from target cone cochains to source cone cochains. Assembly and transpose share one budget.",
        "chain-matrices": "Return all cone-map matrices in increasing degrees zero through the maximum formal dimension of the two cones, including zero slots. Both empty cones give an empty list. Share one budget over the complete list.",
        "cochain-matrices": "Return the transposes of every chain matrix in increasing degree under one shared list budget. Retain empty rectangular shapes and zero formal degree slots.",
        "homology-map": "Induce H_n(Cone(F))->H_n(Cone(G)) with the actual integral cycle bases and quotient presentations, preserving torsion. Matrix assembly, both cone reductions and induction share one budget.",
        "cohomology-map": "Induce H^n(Cone(G))->H^n(Cone(F)) using the transposed matrix. Both reductions and induction share one budget; composition reverses order.",
        "homology-maps": "Return the covariant integral homology map in every formal degree through the maximum cone dimension, preserving zero groups and exact presentations. One budget covers the entire list.",
        "cohomology-maps": "Return the contravariant integral cohomology map in every formal degree under one shared list budget, including zero groups.",
        "homology-naturality-maps": "Return exactly [H_n(a),H_n(b),H_n(cone map),H_(n-1)(a)], the four vertical maps between the two homological long exact segments. At degree zero retain the negative-degree source presentations, including zero relations. All reductions and four induced maps share one budget.",
        "cohomology-naturality-maps": "Return exactly [H^n(cone map),H^n(b),H^n(a),H^(n+1)(cone map)], the four contravariant vertical maps from the target exact cohomology segment to the source segment. All reductions and four maps share one budget.",
    },
    "IntegralChainMappingConeAlgebra": {
        "from-map": "Retain the supplied validated integral ChainMap F:S->T and both full labelled pairs. Context construction does not evaluate cone matrices or assert that later bounded computations will fit.",
        "map": "Return the exact defining ChainMap, not a representative of its homotopy class.",
        "source": "Return the full labelled source pair S of the defining map; this is the shifted summand of the cone.",
        "target": "Return the full labelled target pair T of the defining map; its chains form the first summand.",
        "equal": "Compare the exact defining chain maps and full labelled endpoint pairs. Homotopic maps or abstractly isomorphic cone homology do not make cone contexts equal.",
        "dimension": "Return the formal top degree max(dim(T),dim(S)+1), omitting the shifted source range when its ambient complex is empty. Both empty endpoints give -1. Diagonal pairs retain their zero ambient degree slots; this is not a geometric realization dimension.",
        "chain-rank": "For a nonnegative degree n return rank(T_n)+rank(S_(n-1)) after relative quotient filtering. Missing and negative summands have rank zero. Uses ILeftProjectionOperation and the actual N wrapper.",
        "boundary-matrix": "For nonnegative n, coordinates are target first and shifted source second. Return [[d_T,n,F_(n-1)],[0,-d_S,n-1]]; the negative source boundary is essential for d squared zero. Retain rectangular zero shapes, including the terminal zero-column boundary.",
        "boundary-matrices": "Return boundaries from degree zero through the formal top degree in increasing order, including zero matrices and repeated shapes. Both empty endpoints yield an empty list. The whole list shares one computation budget.",
        "homology": "For nonnegative n construct ker(d_n)/im(d_(n+1)) over Z with the actual cone boundary matrices, cycle basis and quotient presentation. Retain integral torsion.",
        "homology-type": "Return the finitely generated integral homology isomorphism type in the requested nonnegative degree. This forgets the constructive presentation retained by homology.",
        "homology-types": "Return integral homology types in degrees zero through the formal top degree under one shared budget. Preserve zero entries; both empty endpoints yield an empty list.",
        "cohomology": "For nonnegative n use outgoing transpose(d_(n+1)) and incoming transpose(d_n). Retain the actual integral cocycle presentation, including torsion.",
        "cohomology-type": "Return the integral cohomology type in the requested nonnegative degree; torsion can occur in a degree different from homology.",
        "cohomology-types": "Return integral cohomology types in increasing degree through the formal top degree, including zero entries, under one shared budget.",
        "inclusion-matrix": "For nonnegative n return [identity;0]:T_n->Cone(F)_n in the retained coordinate order. It commutes with boundaries.",
        "projection-matrix": "For nonnegative n return [0,identity]:Cone(F)_n->S_(n-1). Its chain target is shifted with negative boundary: d_S p=-p d_cone. At degree zero retain the zero-row shape.",
        "inclusion-homology-map": "Return H_n(T)->H_n(Cone(F)) induced by inclusion, retaining exact integral presentations and torsion. Cone and endpoint reductions and the induced map share one budget.",
        "projection-homology-map": "Return H_n(Cone(F))->H_(n-1)(S) induced by projection. At n=0 retain the adjacent negative-degree zero presentation rather than replacing it with an unrelated abstract zero group.",
        "inclusion-cohomology-map": "Return H^n(Cone(F))->H^n(T), contravariant pullback along inclusion, using its transposed matrix and exact presentations.",
        "projection-cohomology-map": "Return H^(n-1)(S)->H^n(Cone(F)) from the shifted projection transpose, including the retained zero source at n=0.",
        "long-exact-segment": "Return exactly [H_n(F), inclusion_*, projection_*], the three maps H_n(S)->H_n(T)->H_n(Cone(F))->H_(n-1)(S). Preserve presentation equality at every join, torsion and exactness; all four reductions and all three maps share one budget.",
        "long-exact-cohomology-segment": "Return exactly [inclusion*, H^n(F), projection* at n+1], the three maps H^n(Cone(F))->H^n(T)->H^n(S)->H^(n+1)(Cone(F)). All four reductions and all three maps share one budget.",
        "is-acyclic": "Check the combined cone rank bounds first, then integral homology in increasing degree under one shared budget. Return false on the first nonzero group and true only when every degree vanishes. This detects integral quasi-isomorphism of the defining map. Exhaustion raises IMPLEMENTATION_FAILURE, never false.",
    },
    "SimplicialChainEquivalenceAlgebra": {
        "from-isomorphism": "Require every degree matrix of the supplied ChainMap to be square and unimodular. Retain its strict inverse and zero source/target homotopies, including empty degree shapes. Singular homotopy equivalences remain OPERATION_UNDEFINED here. No simultaneous inverse search; inversion and complete bundle validation share one budget.",
        "from-homotopy-equivalence": "Convert both supplied simplicial maps and negate the actual accumulated prism matrices of both retained paths. Geometric paths run identity -> composite, whereas ChainEquivalence witnesses run composite -> identity. Do not recompute prisms along reversed paths or solve for replacements; nonzero loop choices remain visible. Share one complete conversion budget.",
        "from-collapse": "Use the signed elementary retraction as forward map and the actual inclusion as backward map. Retain the collapse homotopy iR -> identity on the source and a zero target homotopy witnessing Ri=identity. Convert full labelled relative pairs under one budget without inverse search.",
        "from-collapse-sequence": "Retain the chronological composite retraction R, final inclusion i and accumulated source homotopy iR -> identity; the target homotopy is zero because Ri=identity. Preserve the actual supplied sequence choices and all full pairs. Construction, both witnesses and final validation share one budget without inverse search.",
        "from-subdivision": "Use signed subdivision S as forward map and the last-vertex chain map L as backward map. The source witness is zero since LS=identity; retain the constructed target witness SL -> identity. Preserve labelled original/subdivided pairs and quotient projection, under one complete budget without inverse search.",
        "source-homotopy-on-chain": "Apply retained H to a RelativeChain on the exact full source pair and raise degree by one. The full identity is dH(c)+H(dc)=c-GF(c). Negative-degree zero chains are allowed. Use ILeftProjectionOperation and the actual second-carrier wrapper.",
        "target-homotopy-on-chain": "Apply retained K to a RelativeChain on the exact full target pair and raise degree by one. The full identity is dK(c)+K(dc)=c-FG(c), even for noncycles. Use ILeftProjectionOperation and the actual second-carrier wrapper.",
        "source-homotopy-on-cochain": "Apply shifted H transpose to a RelativeCochain of positive degree on the exact full source pair and lower degree by one. Coboundary Q+Q coboundary=identity-F*G*. Use ILeftProjectionOperation and the actual second-carrier wrapper; degree zero is OPERATION_UNDEFINED.",
        "target-homotopy-on-cochain": "Apply shifted K transpose to a RelativeCochain of positive degree on the exact full target pair and lower degree by one. Coboundary Q+Q coboundary=identity-G*F*. Use ILeftProjectionOperation and the actual second-carrier wrapper; degree zero is OPERATION_UNDEFINED.",
        "from-data": "Validate opposite maps F:S->T and G:T->S on full labelled pairs and exact witness endpoints H:GF->id_S, K:FG->id_T. Supplied homotopies already satisfy dH+Hd=to-from. Homotopic but unequal endpoint maps are rejected. Preserve all supplied witness matrices, including nonzero loops.",
        "from-map": "Solve once for a reverse integral map and both inverse homotopies and retain the complete validated bundle. Nonexistence is OPERATION_UNDEFINED; limits are IMPLEMENTATION_FAILURE. The solver and final bundle validation share one budget.",
        "identity-on": "Retain both full identity chain maps and stationary zero homotopies on the supplied pair. No inverse search is performed.",
        "source": "Return the full labelled source pair of the forward map.",
        "target": "Return the full labelled target pair of the forward map.",
        "forward": "Return the retained integral forward ChainMap F:S->T.",
        "backward": "Return the retained integral backward ChainMap G:T->S.",
        "source-homotopy": "Return the retained witness GF -> id_source with its exact degree-raising matrices.",
        "target-homotopy": "Return the retained witness FG -> id_target with its exact degree-raising matrices.",
        "data": "Return immutable supplied data containing exactly the retained forward and backward maps and both homotopies.",
        "inverse": "Swap forward with backward and source with target homotopy; do not negate witnesses or solve again. Applying inverse twice restores the exact data. Composition with the inverse need not be literal identity data.",
        "compose": "Apply the right operand first and require the same full labelled middle pair. For before=(F,G,H,K), after=(A,B,J,L), retain maps AF, GB and source/target witnesses GJF+H, AKB+L. Degree-k transport uses G_(k+1) J_k F_k and A_(k+1) K_k B_k. Compose supplied witnesses without inverse search; all transports and final validation share one budget.",
        "equal": "Compare full labelled endpoint pairs, both maps and both retained witness matrices. Nonzero stationary loops distinguish otherwise identical equivalences.",
        "homotopies": "Return exactly [GF -> id_source, FG -> id_target], preserving the retained witnesses and their different degree ranges. An empty complex still produces two wrapped witnesses.",
        "maps": "Return exactly [forward, backward] as wrapped ChainMap values, including two entries for empty complexes.",
        "homology-map": "For a nonnegative degree return the integral forward induced map H(F):H(S)->H(T), retaining presentations and torsion.",
        "inverse-homology-map": "For a nonnegative degree return the backward induced map H(G):H(T)->H(S), inverse to H(F) on the exact retained presentations.",
        "homology-maps": "For a nonnegative degree return exactly [H(F), H(G)] under one shared two-map budget. These are inverse maps between retained integral presentations.",
        "cohomology-map": "For a nonnegative degree return the contravariant integral map H*(F):H*(T)->H*(S).",
        "inverse-cohomology-map": "For a nonnegative degree return the contravariant integral map H*(G):H*(S)->H*(T), inverse to H*(F).",
        "cohomology-maps": "For a nonnegative degree return exactly [H*(F), H*(G)] under one shared two-map budget; their directions reverse those of the chain maps.",
        "on-chain": "Apply F to a RelativeChain on the full source pair; return a chain of the same degree on the target through ILeftProjectionOperation and the actual second-carrier wrapper. Negative-degree zero chains are allowed.",
        "inverse-on-chain": "Apply G to a RelativeChain on the full target pair through ILeftProjectionOperation and the actual second-carrier wrapper. Inverse composition need not fix raw chains.",
        "on-cochain": "Pull a RelativeCochain on the full target pair back along F, including degree zero, through ILeftProjectionOperation and the actual second-carrier wrapper.",
        "inverse-on-cochain": "Pull a RelativeCochain on the full source pair back along G through ILeftProjectionOperation and the actual second-carrier wrapper. Inverse composition need not fix raw cochains.",
        "forward-class": "Project the retained forward map to its contextual integral ChainMapClass; it is inverse to backward-class. Normalization retains full labelled endpoints and torsion.",
        "backward-class": "Project the retained backward map to its contextual integral ChainMapClass with endpoints reversed; it is inverse to forward-class.",
    },
    "SimplicialChainMapClassAlgebra": {
        "is-isomorphism": "Decide whether the retained representative admits an integral inverse up to chain homotopy, by simultaneously solving for a reverse chain map and both homotopies. This is invertibility in the homotopy category, not strict degreewise invertibility or finite additive order. An integral obstruction returns false; computation limits raise IMPLEMENTATION_FAILURE.",
        "inverse": "Return the unique inverse homotopy class with full labelled endpoints reversed. Solve for an integral inverse of the stored representative and normalize its class under one shared solve-and-normalization budget. Nonexistence is OPERATION_UNDEFINED; resource exhaustion is IMPLEMENTATION_FAILURE.",
        "from-map": "Project a validated integral ChainMap to its homotopy class and retain its full labelled endpoints. Compute and store a deterministic representative using one shared Hom reduction, projection and lift budget; the original map need not equal the chosen representative.",
        "from-element": "Supply a ChainMapSpace and an AbelianGroupElement in its exact retained Hom presentation and Smith coordinate map. Explicitly attach this space's geometric context and compute the deterministic representative. An abstractly isomorphic presentation is insufficient; generic elements do not assert provenance.",
        "zero-in": "Return the zero class on both exact labelled endpoints of the supplied space, with a validated zero representative. This computes the Hom quotient and obeys its limits even for a zero class.",
        "identity-on": "Return the class of the integral identity on the full supplied pair. Its chosen representative need not be the identity matrix; in an acyclic context this class equals zero.",
        "source": "Return the complete labelled source pair of the class, including its subcomplex.",
        "target": "Return the complete labelled target pair of the class, including its subcomplex.",
        "space": "Return the retained ChainMapSpace context without recomputing reductions.",
        "element": "Return the canonical AbelianGroupElement in the retained Hom-homology presentation. This forgets geometric endpoint provenance; the contextual class retains it separately.",
        "representative": "Return the stored validated deterministic ChainMap representative. This is a set-theoretic section, not generally additive or functorial; raw matrix or noncycle actions are not homotopy-class invariants.",
        "equal": "Compare both full labelled endpoint pairs and the exact presented class, including torsion invisible to induced homology maps. Equal abstract groups or equal homology maps are insufficient; distinct contexts remain unequal even when both classes are zero.",
        "is-zero": "Test zero in the retained integral homotopy quotient, not whether the originally supplied map had zero matrices.",
        "is-identity": "Return false for different source/target pairs. Otherwise compare with the class of the full identity map; zero is also the identity class on an acyclic quotient chain complex.",
        "add": "Require identical full labelled source and target pairs before computation, add canonical presented elements, and return a contextual class with its deterministic representative.",
        "subtract": "Require identical full labelled source and target pairs before computation and subtract their integral homotopy classes.",
        "negate": "Take the additive inverse in the same full map-space context and normalize the representative.",
        "scale": "Multiply the class by an arbitrary precision signed integer, retaining torsion and both full endpoints through ICustomMemberOperation.",
        "compose": "Apply the right operand first: [A] compose [B] = [A B]. Require the full source pair of A to equal the full target pair of B before any computation. Composition is well-defined on classes, associative, additive in both arguments and unital; chain multiplication, validation, final Hom reduction, projection and lift share one budget.",
        "has-finite-order": "Test whether the additive class has zero free Smith coordinates, including the zero element. This does not test multiplicative or composition order.",
        "order": "Return the finite additive order; zero has order one. A nonzero free coordinate makes this operation mathematically undefined, independently of composition order.",
        "homology-map": "For nonnegative degree return the covariant homomorphism induced by this class. Homotopic representatives give the same presented homomorphism; equality of all homology maps does not imply class equality.",
        "cohomology-map": "For nonnegative degree return the contravariant homomorphism induced by the transposed representative. It reverses composition order and is independent of the representative.",
        "homology-maps": "Emit covariant presented homology maps in all degrees from zero through the largest endpoint ambient dimension. Keep zero maps and empty groups; the entire flat list shares one budget.",
        "cohomology-maps": "Emit contravariant presented cohomology maps in all degrees from zero through the largest endpoint ambient dimension. Keep zero maps and empty groups; the entire flat list shares one budget.",
        "generators-in": "Emit nonzero minimal Smith generators as contextual classes on the supplied space, torsion first and then free. Skip killed coordinates; a zero quotient emits an empty list. Compute one Hom reduction and shared Smith lift matrix; all returned map validations share the same budget.",
    },
    "SimplicialChainMapSpaceAlgebra": {
        "from-pairs": "Retain the first full labelled pair as source and the second as target. Context construction does not run Smith reduction or assert that later bounded computations will fit their budgets.",
        "source": "Return the complete labelled source pair, including its subcomplex.",
        "target": "Return the complete labelled target pair, including its subcomplex.",
        "equal": "Compare both full labelled endpoint pairs; matching ranks or abstract homotopy-group types do not identify spaces.",
        "zero": "Return the zero ChainMap on the retained endpoints, with all degree shapes. This uses chain-map basis/work limits without computing the Hom quotient.",
        "homology": "Return constructive H_0(Hom) using delta_0(F) = d_target F - F d_source and delta_1(H) = d_target H + H d_source. Flatten entries by ascending source degree, target row, then source column. Cycles are all integral chain maps; boundaries are exactly null-homotopic maps.",
        "homotopy-group": "Return the retained PresentedAbelianGroup ker(delta_0)/im(delta_1), with its full integral cycle lattice, relation matrix and Smith coordinates. This computes actual chain-homotopy classes, including torsion invisible to induced homology maps.",
        "homotopy-type": "Return the free rank and torsion invariant factors of the additive group of integral chain maps modulo chain homotopy, not a classification of geometric maps or homotopy equivalences.",
        "map-generators": "Emit a full integral basis for every chain map on the retained endpoints. Each output is a validated ChainMap. This is the free cycle lattice before quotienting by null-homotopic maps, not a minimal basis of homotopy classes or an enumeration of all maps.",
        "class-of": "The second ChainMap must retain the exact full labelled source and target pairs. Return its class in the retained Hom-homology presentation. Projection is additive and equal classes are precisely integral chain-homotopic maps; equality of induced homology maps is insufficient.",
        "representative": "Require the exact retained abelian presentation and Smith coordinate map, not merely an isomorphic group type. Lift the class to a validated ChainMap on this space's endpoints. This is a set-theoretic section of class-of and is not generally additive; group elements retain a presentation, not geometric endpoint provenance.",
        "representatives": "Emit one validated ChainMap for each nonzero minimal Smith generator of the homotopy quotient, with torsion generators first and free generators after them. Skip killed coordinates; a trivial quotient emits an empty list even when nonzero null-homotopic maps exist. All reductions, lifts and final map validations share one budget.",
        "precompose-space": "For Hom(S,T) and a chain map B:R->S require the exact full labelled joining pair S, then return Hom(R,T). This changes the first ChainMapSpace wrapper through ICustomMemberOperation without running reductions.",
        "postcompose-space": "For Hom(S,T) and a chain map A:T->U require the exact full labelled joining pair T, then return Hom(S,U). This changes the first ChainMapSpace wrapper through ICustomMemberOperation without running reductions.",
        "precompose-map": "Return the presented integral homomorphism [F] -> [F B] from H_0 Hom(S,T) to H_0 Hom(R,T), requiring B:R->S with the full joining pair. The source argument is contravariant: precomposition by B then C acts by B composed with C. Both Hom reductions and construction of the induced map share one budget. Homotopic B induce equal class maps, including torsion.",
        "postcompose-map": "Return the presented integral homomorphism [F] -> [A F] from H_0 Hom(S,T) to H_0 Hom(S,U), requiring A:T->U with the full joining pair. The target argument is covariant. Both Hom reductions and construction of the induced map share one budget. Homotopic A induce equal class maps; these actions commute with precomposition and retain torsion.",
        "precompose-matrices": "Emit exactly three integral action matrices in Hom degrees [-1,0,1], sending T_k to T_k B_k. Rows use the changed Hom-space coordinates and columns the original coordinates, each in degree/row/column order. Check the full joining pair before layout bounds. Build the whole list under one budget without Smith reduction, retaining rectangular empty blocks.",
        "postcompose-matrices": "Emit exactly three integral action matrices in Hom degrees [-1,0,1], sending T_k to A_(k+j) T_k in degree j. Retain the shifted target degree, both differential squares, degree/row/column ordering and rectangular empty blocks. The whole list shares one budget without Smith reduction. These raw matrices may differ for homotopic fixed maps even when their induced class maps agree.",
    },
    "SimplicialChainHomotopyAlgebra": {
        "inverse-homotopies": "Given a ChainMap F:S->T, solve simultaneously for G:T->S and emit exactly [GF -> id_source, FG -> id_target]. Both retained witnesses use the same deterministic G returned by homotopy-inverse, with dH+Hd=id_source-GF and dK+Kd=id_target-FG. Preserve each endpoint's own degree range, empty shapes and full labels. An integral obstruction is OPERATION_UNDEFINED; no partial list is returned.",
        "from-data": "Require parallel full chain maps and one H_k in every degree through the largest ambient dimension. Check target degree k+1 rows and source degree k columns, then every equation dH + Hd = to - from including degree zero and the top degree.",
        "stationary": "Retain the same chain map at both endpoints and zero degree-raising matrices. Equal endpoints may also admit nonzero witnesses.",
        "from-prism": "Convert the actual oriented prism between contiguous maps, including both endpoint chain maps, with one shared construction and validation budget.",
        "from-path": "Convert the accumulated prism of the complete supplied contiguity path; nonzero loop witnesses remain even when endpoints agree.",
        "from-collapse": "Retain the elementary collapse homotopy from inclusion after retraction to the identity on the original pair; dH + Hd = identity - iR.",
        "from-collapse-sequence": "Retain the composite collapse homotopy from inclusion after retraction to identity. All steps, endpoint constructions and final witness validation share one budget.",
        "from-subdivision": "Retain the subdivision homotopy from signed subdivision after last-vertex to identity on the subdivided pair, with full endpoint chain maps.",
        "from": "Return the full initial chain map F.",
        "to": "Return the full terminal chain map G; the witness satisfies dH + Hd = G - F.",
        "source": "Return the common full labelled source pair of both chain maps.",
        "target": "Return the common full labelled target pair of both chain maps.",
        "data": "Return immutable supplied-data form, retaining both complete chain maps and the actual homotopy matrices.",
        "reverse": "Exchange endpoints and negate the actual witness matrices. This is an involution and need not equal a newly recomputed prism with reversed vertex maps.",
        "then": "Chronological concatenation requires the exact full joining chain map, not just matching geometric endpoints. Add the actual witnesses; the result runs from the first initial map to the second terminal map.",
        "add": "Require identical full source and target pairs. Add both initial maps, both terminal maps and the homotopy matrices; this differs from chronological concatenation.",
        "scale": "Scale both endpoints and every witness matrix by the integer second operand. Return the actual first ChainHomotopy wrapper through ICustomMemberOperation.",
        "precompose": "The supplied chain map B must end at the full source pair. Compose both endpoints on the right and use H_k B_k; all products and endpoint/witness validation share one budget.",
        "postcompose": "The supplied chain map A must start at the full target pair. Compose both endpoints on the left and use A_(k+1) H_k, including the degree shift; share one budget.",
        "equal": "Compare both full endpoint maps and all actual witness matrices. Equal endpoints alone do not identify homotopies.",
        "chain-matrix": "Return H_k: source C_k to target C_(k+1) for nonnegative k, retaining rectangular empty shapes.",
        "cochain-matrix": "Return Q^p = H_(p-1) transpose. Q^0 has zero rows and retains target C^0 columns; dQ + Qd = to* - from*.",
        "chain-matrices": "Emit H_0 through H_d, with d the maximum ambient dimension; both empty complexes give an empty list.",
        "cochain-matrices": "Emit Q^0 through Q^(d+1), including the degree-zero zero-row matrix. The entire transpose list shares one work budget; both empty complexes emit a singleton 0 by 0 matrix.",
        "on-chain": "Require the second RelativeChain on the full source pair. Raise degree by one and return the actual second wrapper through ILeftProjectionOperation. A negative-one input gives the zero chain in target degree zero.",
        "on-cochain": "Require the second RelativeCochain on the full target pair and positive degree. Lower degree by one using the shifted transpose and the actual second wrapper through ILeftProjectionOperation.",
        "on-absolute-chain": "Both endpoint subcomplexes must be empty and the input chain must retain the full source complex. Raise degree and return the actual second SimplicialChain wrapper.",
        "on-absolute-cochain": "Both endpoint subcomplexes must be empty and the input cochain must retain the full target complex with positive degree. Lower degree and return the actual second SimplicialCochain wrapper.",
        "homology-maps": "Emit exactly [from_*,to_*] in the supplied nonnegative degree. They are equal presented integral maps, including torsion. Both complete computations share one budget and fail atomically on exhaustion.",
        "cohomology-maps": "Emit exactly [from^*,to^*] in the supplied nonnegative degree, each from target to source. They agree including torsion; both complete computations share one budget.",
        "are-homotopic": "Require identical full labelled source and target pairs. Solve all integral equations dH + Hd = G - F simultaneously with one Smith decomposition; equality of induced homology maps alone is insufficient. Return false exactly for an integral obstruction after a completed solve. Mismatched pairs are OPERATION_UNDEFINED; resource exhaustion is IMPLEMENTATION_FAILURE, never false.",
        "between": "Require parallel full labelled pairs and solve dH + Hd = G - F over Z. Choose the deterministic Smith particular solution with free Smith coordinates zero, then validate the full returned ChainHomotopy under the same budget. An integral obstruction is OPERATION_UNDEFINED. No minimum-norm or geometric witness is asserted.",
        "solution-generators": "Require parallel full labelled pairs. Emit [one particular F-to-G witness, a full integral basis of zero-to-zero homogeneous witnesses] from one Smith decomposition. Every solution is the particular witness plus an integer linear combination of the remaining generators; their zero endpoints preserve F and G under add/scale. An integral obstruction emits an empty list. At most 257 entries are returned atomically under one shared solve-and-validation budget. This parametrizes an affine lattice, not an enumeration of infinitely many homotopies or a mere rational kernel basis.",
    },
    "SimplicialChainMapAlgebra": {
        "is-quasi-isomorphism": "Decide whether the map induces isomorphisms on integral homology in every degree by testing acyclicity of its signed mapping cone. This does not invoke simultaneous inverse solving, return inverse witnesses or require strict degreewise unimodularity. The cone rank bounds and one whole-degree budget apply; failures are IMPLEMENTATION_FAILURE, not false.",
        "is-homotopy-equivalence": "Solve simultaneously for d_source G=G d_target, GF+dH+Hd=id_source and FG+dK+Kd=id_target over integers. Both inverse identities are required, including for rectangular chain maps. Exact Smith divisibility distinguishes integral obstructions from rational solutions. Return false only for nonexistence, never for shape or work exhaustion.",
        "homotopy-inverse": "Return one deterministic validated reverse ChainMap G solving both inverse identities up to integral homotopy. Nonexistence is OPERATION_UNDEFINED. Free Smith coordinates of the simultaneous system are set to zero; this need not be a strict matrix inverse, a geometric map, or an involutive choice on raw maps. Construction and validation share the solve budget.",
        "identity-on": "Return identity matrices on every quotient basis of the supplied full pair; an empty chain complex has its zero identity map.",
        "zero": "First pair is source and second pair is target. Return all zero matrices with retained rectangular dimensions; no geometric vertex map is required.",
        "from-data": "Supplied ChainMap.data retains two full pairs and exactly one matrix per degree from zero through the largest ambient dimension. Check every target-row/source-column shape and every equation d_target F = F d_source, including the top degree, under one budget.",
        "from-simplicial": "Convert a RelativeMap to its full family of oriented quotient chain matrices, then validate all chain equations under the same budget.",
        "from-absolute-simplicial": "Convert a SimplicialMap using empty subcomplexes at both endpoints; orientation and collapsed simplex zero columns are retained.",
        "from-collapse": "Return the elementary collapse retraction from original to reduced quotient chains. It splits inclusion but need not be a vertex map or a chain isomorphism.",
        "from-collapse-sequence": "Return the composite retraction of the full sequence; every step and final chain-map validation share one budget.",
        "from-subdivision": "Return signed subdivision from original to subdivided quotient chains, with the retained face dictionary. Last-vertex after this map is strictly identity.",
        "source": "Return the full source labelled pair, including its subcomplex.",
        "target": "Return the full target labelled pair, including its subcomplex.",
        "data": "Return immutable supplied-data form with the exact endpoints and complete matrix list; reconstructing it checks the chain equations again.",
        "equal": "Equality compares both full labelled pairs and all exact degree matrices, rather than just induced homology maps.",
        "is-zero": "Return whether every coefficient is zero, including the unique map between zero chain complexes.",
        "is-identity": "Require equal full endpoints and identity matrices in every degree; a relabelled chain isomorphism is not an identity.",
        "add": "Both full source and target pairs must match. Add degree matrices; addition preserves chain equations and induced homology/cohomology maps.",
        "negate": "Negate all degree matrices while retaining full endpoints.",
        "subtract": "Both full source and target pairs must match; subtract the second map from the first.",
        "scale": "Multiply each matrix by the integer second operand, using ICustomMemberOperation and the actual first ChainMap wrapper.",
        "compose": "Apply the right operand first and require identical full labelled joining pairs. All degree products and final validation share one budget; source and target dimensions can differ.",
        "is-isomorphism": "Require every degree matrix to be square and unimodular over Z. An isomorphism on homology alone is insufficient; resource exhaustion never returns false.",
        "inverse": "Every degree matrix must be unimodular over Z; return the reversed chain map. All inversions and final chain equations share one budget.",
        "chain-matrix": "Return F_k with target quotient basis rows and source quotient basis columns. Degree is nonnegative; beyond both ambient dimensions the shape is 0 by 0.",
        "cochain-matrix": "Return F_k transpose, acting contravariantly from target to source cochains, in a nonnegative degree.",
        "chain-matrices": "Emit the complete retained immutable matrix list in degrees zero through the largest ambient dimension; both empty complexes give an empty list.",
        "cochain-matrices": "Emit transposes in the same degree order; the entire list shares one work budget.",
        "on-chain": "The second RelativeChain must retain the full source pair. Preserve degree, including negative zero groups; return the actual second carrier wrapper through ILeftProjectionOperation.",
        "on-cochain": "The second RelativeCochain must retain the full target pair. Pull back without changing degree and return the actual second carrier wrapper through ILeftProjectionOperation.",
        "on-absolute-chain": "Both endpoint subcomplexes must be empty and the chain must have the full source complex. Return the actual second SimplicialChain wrapper.",
        "on-absolute-cochain": "Both endpoint subcomplexes must be empty and the cochain must have the full target complex. Return the actual second SimplicialCochain wrapper.",
        "homology-map": "Return the covariant integral map H_k(source) to H_k(target), retaining presentations and torsion. Degree is nonnegative and the full calculation shares one budget.",
        "cohomology-map": "Return the contravariant integral map H^k(target) to H^k(source), retaining presentations and torsion; composition reverses order.",
        "homology-maps": "Emit integral homology maps in degrees zero through the largest ambient dimension. The entire list shares one budget and fails atomically if exhausted.",
        "cohomology-maps": "Emit integral cohomology maps in the same degree order, each from target to source. The entire list shares one budget and fails atomically if exhausted.",
    },
    "SimplicialCollapseSequenceAlgebra": {
        "can-collapse-to": "Decide whether the original RelativeComplex admits a compatible elementary collapse sequence to the exact labelled target pair. Target ambient faces must be retained and its subcomplex must equal the original subcomplex intersected with the target ambient complex. False requires a necessary obstruction or complete exhaustive search; resource exhaustion raises IMPLEMENTATION_FAILURE. Registered as CollapseSequence.can-collapse-to.",
        "collapse-to": "Return the first compatible CollapseSequence to the exact full target pair in depth-first order, with choices ordered by face size then lexicographic labels. Matching pairs return an empty identity sequence. Exhaustive absence is OPERATION_UNDEFINED, independently of resource failure. Registered as CollapseSequence.collapse-to.",
        "collapses-to": "Emit all compatible ordered CollapseSequence witnesses to the exact target pair in depth-first face order. Distinct step orders are retained even with the same intermediate or final pairs. Matching pairs emit exactly the identity sequence; no solution emits an empty list. Failed suffixes may be cached, but successful suffixes are revisited for every prefix. The immutable list is complete or the operation fails, never truncated. Registered as CollapseSequence.collapses-to.",
        "absolute-can-collapse-to": "Embed both FiniteComplex inputs with empty subcomplexes and decide existence of an elementary collapse to that exact labelled target. Resource failures never become false. Registered as CollapseSequence.absolute-can-collapse-to.",
        "absolute-collapse-to": "Embed both FiniteComplex inputs with empty subcomplexes and return the first exhaustive-search witness to the exact target, retaining all composite integral operators. No solution is undefined. Registered as CollapseSequence.absolute-collapse-to.",
        "absolute-collapses-to": "Embed both FiniteComplex inputs with empty subcomplexes and emit every ordered witness to that exact target. The entire search and validation of every returned sequence share one budget, with at most 1024 results. Registered as CollapseSequence.absolute-collapses-to.",
        "is-collapsible": "Decide whether a FiniteComplex has an elementary collapse sequence to any single vertex, within the resource bounds. A point returns true and the empty complex false. This is collapsibility, not contractibility or trivial homology. Exhaustive absence returns false; limits raise IMPLEMENTATION_FAILURE. Registered as CollapseSequence.is-collapsible.",
        "collapse-to-point": "Return the first sequence ending at a single vertex using depth-first free-face order; its retained vertex is not prescribed. A point gives its empty identity sequence. No solution, including empty input, is OPERATION_UNDEFINED. The result uses the existing CollapseSequence carrier with integral witnesses. Registered as CollapseSequence.collapse-to-point.",
        "collapses-to-point": "Emit every ordered sequence ending at any single vertex in depth-first free-face order, including different surviving vertices. A point emits its identity sequence and empty input emits no sequences. Complete immutable enumeration shares one budget and fails on the 1025th result without returning a partial list. Registered as CollapseSequence.collapses-to-point.",
        "identity-on": "Retain the full RelativeComplex with no steps. The chain retraction is identity and its homotopy is zero. Registered as CollapseSequence.identity-on.",
        "from-collapse": "Wrap one checked SimplicialCollapse as a one-step sequence with its full source and target. Registered as CollapseSequence.from-collapse.",
        "reduce": "Repeatedly choose the compatible nonempty free face with smallest size, then lexicographically smallest integer labels. Rebuild the free-face index after every deletion and retain every step until none is eligible. All searches, constructions and final validation share one 5000000-unit budget and at most 256 steps; exhaustion emits no partial sequence. Registered as CollapseSequence.reduce. The terminal pair is not a collapsibility or contractibility decision or a canonical invariant.",
        "reduce-absolute": "Embed the FiniteComplex with empty subcomplex and perform the same greedy reduction. Registered as CollapseSequence.reduce-absolute. Failure to reach a point does not exclude a different collapse sequence.",
        "append": "Require the appended SimplicialCollapse source to equal the full current target pair including its subcomplex. Retain all previous steps and append this step through ICustomMemberOperation, returning the first sequence carrier. Validation and construction share one budget.",
        "then": "Chronological concatenation: execute the first sequence, then the second. Require identical full labelled joining pairs, retain step order and validate the complete result under one budget. Empty sequences are units; concatenation is associative with matching endpoints.",
        "equal": "Compare the full source pair and ordered list of elementary collapses. Equal endpoints alone do not identify sequences or their homotopies.",
        "source": "Return the original full labelled pair at the start of the sequence.",
        "target": "Return the final reduced pair, or the source pair for an empty sequence.",
        "steps": "Emit the immutable ordered list of SimplicialCollapse steps; an identity sequence emits an empty list.",
        "stages": "Emit the immutable list of full RelativeComplex stages, beginning with the source and then every step target. Even an empty sequence emits its one source stage.",
        "step-count": "Return the number of retained elementary collapses, between zero and 256.",
        "is-terminal": "Return whether the final full pair has no compatible free face. An empty sequence need not be terminal. This does not decide general collapsibility or contractibility; resource exhaustion raises IMPLEMENTATION_FAILURE.",
        "inclusion": "Return the actual RelativeMap from final pair to original pair, fixing surviving vertices. The composite chain retraction need not be a simplicial vertex map.",
        "chain-matrix": "For nonnegative n return the composite integral retraction R_n from original to final quotient chains, composing step retractions in chronological order. R commutes with boundary and R i# = identity. An empty sequence returns the correctly shaped identity matrix.",
        "cochain-matrix": "For nonnegative n return transpose(R_n), preserving degree and mapping final cochains to original cochains. This commutes with coboundary.",
        "chain-matrices": "Emit R_0 through R_d in ascending degree, where d is the original ambient dimension, retaining zero shapes. The entire immutable list shares one budget.",
        "cochain-matrices": "Emit transpose(R_0) through transpose(R_d) in ascending degree, where d is the original ambient dimension. The entire immutable list shares one budget.",
        "chain-homotopy-matrix": "For nonnegative n return H_total = H_1 + i_1 H_2 R_1 + i_1 i_2 H_3 R_2 R_1 + ... on original quotient chains, where i denotes chain inclusion. All transported terms and prefix retractions share one budget; boundary H + H boundary = identity - i# R. Empty sequences have zero homotopy.",
        "cochain-homotopy-matrix": "For nonnegative p return Q^p = transpose(H_(p-1)), with coboundary Q + Q coboundary = identity - R^* i^*. Q^0 has zero rows and all original C^0 columns.",
        "chain-homotopy-matrices": "Emit H_0 through H_d in ascending degree, where d is the original ambient dimension. The entire immutable list shares one budget.",
        "cochain-homotopy-matrices": "Emit Q^0 through Q^(d+1) in ascending degree, including endpoint zero shapes. The entire immutable list shares one budget.",
        "on-chain": "Require a RelativeChain on the full original pair. Apply composite R at its degree and return a final-pair chain through ILeftProjectionOperation and the actual second operand wrapper. Negative-degree zero chains and noncycles are allowed.",
        "on-cochain": "Require a RelativeCochain on the full final pair. Apply transpose(R) at its degree and return an original-pair cochain through the actual second operand wrapper. Degree zero and noncocycles are allowed.",
        "on-absolute-chain": "Require an empty source subcomplex and a SimplicialChain on the original ambient complex. Apply R and return a final-complex chain through the actual second operand wrapper.",
        "on-absolute-cochain": "Require an empty source subcomplex and a SimplicialCochain on the final ambient complex. Apply transpose(R) and return an original-complex cochain through the actual second operand wrapper.",
        "homotopy-on-chain": "Require a RelativeChain on the full original pair. Apply composite H, raising degree by one and retaining that pair through the actual second operand wrapper. For a cycle c this bounds c - i# R(c). Negative-degree zero inputs are supported.",
        "homotopy-on-cochain": "Require a RelativeCochain on the full original pair with positive degree. Apply Q, lowering degree by one and retaining that pair through the actual second operand wrapper. For a cocycle a the result cobounds a - R^* i^*(a).",
        "homotopy-on-absolute-chain": "Require an empty source subcomplex and a SimplicialChain on the original ambient complex. Apply H, raising degree by one through the actual second operand wrapper.",
        "homotopy-on-absolute-cochain": "Require an empty source subcomplex and a positive-degree SimplicialCochain on the original ambient complex. Apply Q, lowering degree by one through the actual second operand wrapper.",
        "homology-map": "For nonnegative n return composite R_* from original to final integral homology, retaining presentations and torsion. It is inverse to the inclusion map.",
        "inverse-homology-map": "For nonnegative n return i_* from final to original integral homology, inverse to R_*.",
        "homology-maps": "For nonnegative n emit exactly [R_*,i_*], retraction then inclusion. Both models and both induced maps share one budget; the immutable list is never partially emitted.",
        "cohomology-map": "For nonnegative n return R^* from final to original integral cohomology, reversing chain direction and retaining presentations and torsion.",
        "inverse-cohomology-map": "For nonnegative n return i^* from original to final integral cohomology, inverse to R^*.",
        "cohomology-maps": "For nonnegative n emit exactly [R^*,i^*], retraction pullback then inclusion pullback. Both models and both induced maps share one budget; the immutable list is never partially emitted.",
    },
    "SimplicialCollapseAlgebra": {
        "free-faces": "For a RelativeComplex emit all compatible nonempty codimension-one free faces, ordered by size then lexicographic integer labels. Each has a unique maximal coface; both removed simplices must lie inside the subcomplex or both outside it. Registered as SimplicialCollapse.free-faces; the whole immutable list shares one search budget.",
        "has-free-face": "Return whether the full pair admits a compatible codimension-one free-face collapse. Empty and discrete complexes return false. This is not a contractibility or collapsibility decision. Resource exhaustion raises IMPLEMENTATION_FAILURE, never false.",
        "from-face": "Consume a RelativeComplex and a finite set of signed int labels. Require a nonempty original face tau whose only strict coface sigma has one more vertex. Require tau and sigma to lie both inside or both outside the subcomplex. Remove exactly these two simplices from each component containing them. Registered as SimplicialCollapse.from-face; invalid faces and incompatible relative data are undefined.",
        "from-absolute-face": "Embed the supplied FiniteComplex with empty subcomplex and perform the same single codimension-one collapse at the supplied nonempty free face. Registered as SimplicialCollapse.from-absolute-face.",
        "source": "Return the full retained original pair (X,A).",
        "target": "Return the full reduced pair (Y,B), with both free face and coface removed and all remaining labels fixed.",
        "free-face": "Return the nonempty removed face tau as a finite set of integer labels.",
        "coface": "Return the removed unique maximal coface sigma, containing tau with codimension one.",
        "inclusion": "Return the actual RelativeMap i: (Y,B)->(X,A), fixing every retained vertex. A simplicial map representing the opposite chain retraction is not asserted.",
        "equal": "Compare the full source pair and removed free face. The unique coface, target and signed witnesses are determined by that data; equal reduced targets alone are insufficient.",
        "chain-matrix": "For nonnegative n return R_n: C_n(X,A)->C_n(Y,B). If epsilon is the coefficient of tau in boundary sigma, replace tau by -epsilon times the surviving boundary of sigma, send sigma to zero and fix all other basis simplices. R commutes with boundary and R i# = identity.",
        "cochain-matrix": "For nonnegative n return transpose(R_n): C^n(Y,B)->C^n(X,A). This preserves degree and commutes with coboundary.",
        "chain-matrices": "Emit R_0 through R_d in ascending degree, where d is the source ambient dimension, retaining zero shapes. The entire immutable list shares one work budget.",
        "cochain-matrices": "Emit transpose(R_0) through transpose(R_d) in ascending degree, with d the source ambient dimension. The entire immutable list shares one work budget.",
        "chain-homotopy-matrix": "For nonnegative n return H_n: C_n(X,A)->C_(n+1)(X,A). Set H(tau)=epsilon*sigma and H=0 on every other basis simplex. Then boundary H + H boundary = identity - i# R. If both removed simplices lie in A, the quotient homotopy is zero.",
        "cochain-homotopy-matrix": "For nonnegative p return Q^p = transpose(H_(p-1)), satisfying coboundary Q + Q coboundary = identity - R^* i^*. Q^0 has zero rows and retains all source C^0 columns.",
        "chain-homotopy-matrices": "Emit H_0 through H_d in ascending degree, with d the source ambient dimension. The entire immutable list shares one work budget.",
        "cochain-homotopy-matrices": "Emit Q^0 through Q^(d+1) in ascending degree, including both endpoint zero shapes. The entire immutable list shares one work budget.",
        "on-chain": "Require a RelativeChain on the full source pair. Apply R at its degree and return a chain on the reduced pair through ILeftProjectionOperation and the actual second operand's IAlgebraItem wrapper. Negative-degree zero chains are supported; input need not be a cycle.",
        "on-cochain": "Require a RelativeCochain on the full reduced target pair. Apply transpose(R) at the same degree, returning a cochain on the source pair through the actual second operand wrapper. Degree zero and noncocycles are allowed.",
        "on-absolute-chain": "Require an empty source subcomplex and a SimplicialChain on the full source ambient complex. Apply R to obtain a chain on the reduced complex through the actual second operand wrapper.",
        "on-absolute-cochain": "Require an empty source subcomplex and a SimplicialCochain on the full reduced ambient complex. Apply transpose(R) to obtain a source cochain through the actual second operand wrapper.",
        "homotopy-on-chain": "Require a RelativeChain on the full source pair. Apply H, raise degree by one and retain that pair through the actual second operand wrapper. For a cycle c the output bounds c - i# R(c). Negative-degree zero inputs are supported.",
        "homotopy-on-cochain": "Require a RelativeCochain on the full source pair with positive degree. Apply Q, lower degree by one and retain that pair through the actual second operand wrapper. For a cocycle a its coboundary is a - R^* i^*(a). Use the matrix API for the degree-zero zero-row operator.",
        "homotopy-on-absolute-chain": "Require an empty source subcomplex and a SimplicialChain on the full source ambient complex. Apply H and raise degree by one through the actual second operand wrapper.",
        "homotopy-on-absolute-cochain": "Require an empty source subcomplex and a positive-degree SimplicialCochain on the full source ambient complex. Apply Q and lower degree by one through the actual second operand wrapper.",
        "homology-map": "For nonnegative n return R_*: H_n(X,A)->H_n(Y,B), retaining integral presentations and torsion. It is inverse to the inclusion homology map.",
        "inverse-homology-map": "For nonnegative n return i_*: H_n(Y,B)->H_n(X,A), induced by the retained simplicial inclusion and inverse to R_*.",
        "homology-maps": "For nonnegative n emit exactly [R_*,i_*], retraction then inclusion. Both group models and both induced maps share one computation budget; the immutable list is never partially emitted.",
        "cohomology-map": "For nonnegative n return R^*: H^n(Y,B)->H^n(X,A), retaining integral presentations and torsion and reversing chain direction.",
        "inverse-cohomology-map": "For nonnegative n return i^*: H^n(X,A)->H^n(Y,B), inverse to R^* and induced contravariantly by inclusion.",
        "cohomology-maps": "For nonnegative n emit exactly [R^*,i^*], retraction pullback then inclusion pullback. Both group models and both induced maps share one computation budget; the immutable list is never partially emitted.",
    },
    "SimplicialSubdivisionAlgebra": {
        "from-pair": "Construct sd(X,A) and retain (X,A). Vertices encode nonempty ambient faces ordered by size then lexicographic original labels; the subcomplex uses the same ambient dictionary. Registered as SimplicialSubdivision.from-pair on RelativeComplex.",
        "from-complex": "Embed the supplied FiniteComplex with empty subcomplex, then construct its barycentric subdivision context. Registered as SimplicialSubdivision.from-complex on FiniteComplex.",
        "original": "Return the retained original full labelled pair (X,A).",
        "subdivided": "Return (sd X,sd A) with shared ambient face labels. Its simplices are strict inclusion chains of nonempty original faces; sd A is not independently renumbered.",
        "vertex-count": "Return the number of nonempty original ambient faces, equal to the subdivision vertex count. The empty complex has zero vertices.",
        "vertex-face": "For a dictionary index from zero inclusive to vertex-count exclusive, return its nonempty original simplex as a finite set of integer labels. Out-of-range indices are undefined.",
        "vertex-faces": "Emit all original nonempty ambient faces in dictionary-index order: size first, then lexicographic original labels. The list is immutable and is empty for the empty complex.",
        "face-vertex": "Require a nonempty original ambient simplex with signed int labels. Return its retained dictionary index. Nonfaces, empty sets and out-of-range labels are undefined.",
        "last-vertex-map": "Return l_X: (sd X,sd A)->(X,A), sending each face-index vertex to the maximum original label in that face. This map induces integral homology and cohomology isomorphisms.",
        "map": "Require the full source pair of f to equal the retained original pair. Return sd(f), sending the vertex for sigma to the target dictionary vertex for f(sigma), including collapsed faces. Keep the full subdivided target pair. Use ILeftProjectionOperation and the actual second operand's RelativeMap wrapper.",
        "naturality-homotopy": "Require f's full source pair to equal the original pair. Return a SimplicialHomotopy from l_Y after sd(f) to f after l_X; both composites are contiguous in each target component. Arbitrary nonmonotone vertex maps need not give equal composites. One shared budget covers target subdivision, maps, composition and witness validation.",
        "homology-map": "For nonnegative n return l_*: H_n(sd X,sd A)->H_n(X,A), retaining integral presentations and torsion.",
        "inverse-homology-map": "For nonnegative n return the inverse of l_*: H_n(X,A)->H_n(sd X,sd A). One budget covers constructing the forward map and its inverse.",
        "homology-maps": "For nonnegative n emit exactly [l_*, inverse(l_*)], forward then inverse. The entire immutable two-map list shares one computation budget and is never partially emitted.",
        "cohomology-map": "For nonnegative n return l^*: H^n(X,A)->H^n(sd X,sd A), reversing the geometric direction and retaining integral presentations and torsion.",
        "inverse-cohomology-map": "For nonnegative n return the inverse of l^*: H^n(sd X,sd A)->H^n(X,A). One budget covers constructing the pullback and its inverse.",
        "cohomology-maps": "For nonnegative n emit exactly [l^*, inverse(l^*)], pullback then inverse. The entire immutable two-map list shares one computation budget and is never partially emitted.",
        "equal": "Compare the full original labelled pairs. The retained dictionary and subdivision are deterministic, independent of facet insertion order; simplicial isomorphism alone does not imply equality.",
        "chain-matrix": "For nonnegative n return S_n: C_n(X,A)->C_n(sd X,sd A). Each oriented simplex maps to the signed sum of complete face flags. S commutes with boundary, satisfies l# S = identity, and is natural for arbitrary simplicial pair maps including collapses.",
        "cochain-matrix": "For nonnegative n return transpose(S_n): C^n(sd X,sd A)->C^n(X,A). This preserves degree and commutes with coboundary; it induces the inverse of the last-vertex cohomology map.",
        "chain-matrices": "Emit S_0 through S_d in ascending degree, where d is the original ambient dimension. Empty complexes emit an empty list. The entire immutable list shares one work budget and recursive cache.",
        "cochain-matrices": "Emit transpose(S_0) through transpose(S_d) in ascending degree, where d is the original ambient dimension. Empty complexes emit an empty list. The entire immutable list shares one work budget and recursive cache.",
        "on-chain": "Require a RelativeChain on the full original pair. Apply S at its retained degree, returning a chain on the subdivided pair in the actual second operand's IAlgebraItem through ILeftProjectionOperation. Negative-degree zero chains are retained; input need not be a cycle.",
        "on-cochain": "Require a RelativeCochain on the full subdivided pair. Apply transpose(S) at the same degree, returning a cochain on the original pair through ILeftProjectionOperation and its actual second operand wrapper. Degree zero is allowed; input need not be a cocycle.",
        "on-absolute-chain": "Require an empty original subcomplex and a SimplicialChain on the full original ambient complex. Return S applied to that chain on the subdivided ambient complex, retaining degree and the actual second operand wrapper.",
        "on-absolute-cochain": "Require an empty original subcomplex and a SimplicialCochain on the full subdivided ambient complex. Return transpose(S) applied to that cochain on the original ambient complex, retaining degree and the actual second operand wrapper.",
        "chain-homotopy-matrix": "For nonnegative n return P_n: C_n(sd X,sd A)->C_(n+1)(sd X,sd A), with boundary P + P boundary = identity - S l#. Recursively cone sigma - S l# sigma - P(boundary sigma) to the vertex encoding its largest original face. Retain absolute sparse terms until the final quotient projection.",
        "cochain-homotopy-matrix": "For nonnegative p return Q^p = transpose(P_(p-1)), satisfying coboundary Q + Q coboundary = identity - l^* S^*. Degree zero has zero rows and retains all C^0(sd X,sd A) columns.",
        "chain-homotopy-matrices": "Emit P_0 through P_d in ascending degree, with d the ambient dimension. The entire immutable list shares one work budget and recursive cache. The empty complex emits an empty list.",
        "cochain-homotopy-matrices": "Emit Q^0 through Q^(d+1) in ascending degree, retaining endpoint zero shapes. The empty complex emits one 0-by-0 matrix. The entire immutable list shares one work budget and recursive cache.",
        "homotopy-on-chain": "Require a RelativeChain on the full subdivided pair. Apply P, increase degree by one, and retain the same pair and actual second operand wrapper. For a cycle c its boundary is c - S(l# c). Negative-degree zero inputs are supported.",
        "homotopy-on-cochain": "Require a RelativeCochain on the full subdivided pair with positive degree. Apply Q, lower degree by one, and retain the pair and actual second operand wrapper. For a cocycle a its coboundary is a - l^*(S^* a). Degree-zero typed output is undefined because the cochain carrier excludes degree minus one.",
        "homotopy-on-absolute-chain": "Require an empty original subcomplex and a SimplicialChain on the full subdivided ambient complex. Apply P and raise degree by one through the actual second operand wrapper, including negative-degree zero inputs.",
        "homotopy-on-absolute-cochain": "Require an empty original subcomplex and a positive-degree SimplicialCochain on the full subdivided ambient complex. Apply Q and lower degree by one through the actual second operand wrapper.",
    },
    "SimplicialHomotopyEquivalenceAlgebra": {
        "maps": "Collect the ordered forward/backward RelativeMaps as (f,g), using the actual registered product carrier. This collection does not yet require opposite boundaries. Registered as HomotopyEquivalence.maps on RelativeMap.",
        "from-maps": "Consume map pair (f,g) and witness pair (H_X,H_Y). Require opposite full labelled pairs and paths Id_X -> g after f and Id_Y -> f after g, checking exact endpoint vertex maps. Registered as HomotopyEquivalence.from-maps on RelativeMap.pair; output is the actual HomotopyEquivalence wrapper.",
        "identity-on": "Return identity maps on the supplied full RelativeComplex pair with stationary source and target witnesses. Registered as HomotopyEquivalence.identity-on on RelativeComplex.",
        "from-isomorphism": "Require a simplicial isomorphism of the full pair, including its subcomplex. Construct its strict inverse and stationary identity witnesses; a homotopy equivalence alone does not satisfy this constructor.",
        "compose": "Apply the right operand first and require the same full middle pair. For (f,g,H_X,K_Y) followed by (h,k,H_Y,K_Z), return maps h after f and g after k, source path H_X then g H_Y f, and target path K_Z then h K_Y k. One shared budget covers both map compositions, both transported/concatenated paths and final endpoint validation.",
        "inverse": "Swap forward/backward maps and source/target witnesses. Do not reverse either path. This gives a homotopy inverse, whose composites need not equal the strict identity witness.",
        "forward": "Return the retained full RelativeMap f from source to target.",
        "backward": "Return the retained full RelativeMap g from target to source.",
        "source": "Return the full source pair of f, equal to the target pair of g.",
        "target": "Return the full target pair of f, equal to the source pair of g.",
        "source-homotopy": "Return the supplied HomotopyPath from Id_X to g after f; its prism fills composite-minus-identity differences on source cycles.",
        "target-homotopy": "Return the supplied HomotopyPath from Id_Y to f after g; its prism fills composite-minus-identity differences on target cycles.",
        "equal": "Compare both full maps and both complete witness stage lists, including repetitions. Equal forward maps or endpoint pairs alone are insufficient.",
        "forward-homology-map": "For nonnegative n return f_*: H_n(X,A)->H_n(Y,B), retaining integral presentations and torsion; its inverse is the backward homology map.",
        "backward-homology-map": "For nonnegative n return g_*: H_n(Y,B)->H_n(X,A), retaining integral presentations and torsion; its inverse is the forward homology map.",
        "homology-maps": "For nonnegative n emit exactly [f_*,g_*] in forward-then-backward order. Both integral maps share one work budget; the list is immutable and never partially emitted.",
        "forward-cohomology-map": "For nonnegative n return f^*: H^n(Y,B)->H^n(X,A). Pullback reverses geometric direction and retains integral torsion; its inverse is the backward cohomology map.",
        "backward-cohomology-map": "For nonnegative n return g^*: H^n(X,A)->H^n(Y,B). Pullback reverses geometric direction and retains integral torsion; its inverse is the forward cohomology map.",
        "cohomology-maps": "For nonnegative n emit exactly [f^*,g^*], each reversing its geometric map direction. Both integral maps share one work budget; the list is immutable and never partially emitted.",
        "dominators": "For an existing ambient vertex v, emit all distinct compatible dominator labels w in ascending order. Every ambient simplex containing v must extend by w; if v lies in the subcomplex, impose the same condition there separately. Use ILeftProjectionFlatOperation and the actual second operand's Z wrappers. Unknown or out-of-int-range labels are undefined.",
        "dominated-vertices": "Emit all ambient labels admitting a compatible dominator, in ascending order, under one search budget. The list is immutable; vertices blocked by the subcomplex are omitted.",
        "is-strong-core": "Return true exactly when the pair admits no compatible dominated-vertex deletion. This is pair-relative minimality: its ambient complex alone may still have dominated vertices. Empty pairs return true. Resource exhaustion raises IMPLEMENTATION_FAILURE, never a false predicate.",
        "collapse-vertex": "The ordered integer pair is (removed vertex v, surviving dominator w). Require distinct existing vertices and domination in each component containing v. Delete every simplex containing v, fix all other vertices, and construct forward retraction/backward inclusion with a one-step source path and stationary target path. Construction and witness validation share one budget.",
        "strong-core": "Repeatedly choose the least compatible dominated vertex and its least compatible dominator. Return an equivalence from the original full pair to the terminal induced subpair, not only a simplified complex. Retain one source stage per deletion plus the initial identity; every stage fixes the final target vertices. The target witness is stationary. One budget covers all searches, deletions, maps and final witness validation; no partial core is returned.",
        "strong-core-absolute": "Embed the supplied FiniteComplex with empty subcomplex and perform the same deterministic strong-core reduction, returning its full HomotopyEquivalence. This absolute reduction does not merge disconnected components or identify an empty complex with a point.",
        "strongly-equivalent": "For two absolute FiniteComplex values, return whether their deterministic strong cores are simplicially isomorphic. By the core theorem this decides strong homotopy type within the computation limits, not ordinary homotopy type. Both core reductions, core isomorphism search and complete witness construction share one budget; exhaustion is never false.",
        "strong-equivalence-to": "For absolute complexes X,Y with core retractions r_X,r_Y, inclusions i_X,i_Y and lexicographically first core isomorphism p, return forward i_Y p r_X and backward i_X p^-1 r_Y. Reuse the original source reduction paths, whose endpoints equal these composites because each retraction splits its inclusion strictly. Nonisomorphic cores are undefined; both reductions, search, maps and final validation share one budget.",
    },
    "SimplicialHomotopyPathAlgebra": {
        "from-homotopy": "Retain the two ordered endpoint RelativeMaps of a SimplicialHomotopy as a one-step path. Registered as HomotopyPath.from-homotopy on SimplicialHomotopy.",
        "stationary-on": "Retain one supplied RelativeMap as a zero-step path with correctly shaped zero chain/cochain operators. Registered as HomotopyPath.stationary-on on RelativeMap.",
        "append": "Append the next RelativeMap after the current final stage. Require equal full source/target pairs and contiguity in both target components. Keep repeated stages and return the first carrier wrapper.",
        "then": "Chronological concatenation: run the first path, then the second. Require equal full joining maps, including vertex assignments and both pairs; include the shared joining stage once. Endpoint contiguity is not required.",
        "reverse": "Reverse the complete stage list and recompute consecutive prisms. Reversing twice restores the path; the recomputed matrix need not negate the original prism.",
        "from": "Return the first retained RelativeMap.",
        "to": "Return the last retained RelativeMap; it need not be directly contiguous to the first map.",
        "source": "Return the full source pair common to every stage.",
        "target": "Return the full target pair common to every stage.",
        "step-count": "Return the nonnegative number of steps, equal to the number of stages minus one. A stationary path has zero steps.",
        "stages": "Emit all retained RelativeMaps in chronological order, including repeated stages. A stationary path emits one map.",
        "steps": "Emit the consecutive SimplicialHomotopy witnesses in chronological order. A stationary path emits an empty list.",
        "equal": "Compare the complete ordered stage lists, including repetitions, vertex assignments and full pairs. Equal endpoint maps alone do not make paths equal.",
        "chain-matrix": "For nonnegative n, sum every step prism D_n: C_n(source)->C_(n+1)(target). The telescoping identity is boundary D + D boundary = to# - from#. The whole sum uses one work budget.",
        "cochain-matrix": "For nonnegative p, return transpose(D_(p-1)): C^p(target)->C^(p-1)(source). At degree zero retain zero rows and the target C^0 columns. One work budget covers every step.",
        "chain-matrices": "Emit accumulated D_n in ascending degrees zero through the maximum quotient dimension d. Share one budget across every degree and every step, without partial lists.",
        "cochain-matrices": "Emit transpose(D_(p-1)) in ascending degrees zero through d+1, where d is the maximum quotient dimension. Include the degree-zero zero-row matrix and share one budget across every degree and every step.",
        "on-chain": "Require a RelativeChain on the full source pair. Apply D, raise degree by one and return the full target pair through ILeftProjectionOperation. Negative-degree zero chains are allowed; cycles give explicit fillings of to#c - from#c.",
        "on-cochain": "Require a positive-degree RelativeCochain on the full target pair. Apply the transpose of D, lower degree by one and return the full source pair through ILeftProjectionOperation. Cocycles give primitives of to*phi - from*phi; for degree zero use cochain-matrix.",
        "on-absolute-chain": "Require empty subcomplexes at both boundaries and a SimplicialChain on the full source ambient complex. Apply D and return the target SimplicialChain wrapper with degree raised by one.",
        "on-absolute-cochain": "Require empty subcomplexes at both boundaries and a positive-degree SimplicialCochain on the full target ambient complex. Return the source SimplicialCochain wrapper with degree lowered by one.",
        "precompose": "Compose each stage after the supplied RelativeMap, checking the full middle pair. Revalidate the path with one shared composition/validation budget. Recompute prisms from the resulting vertex maps; these need not equal the old prism multiplied by the supplied chain matrix.",
        "postcompose": "Compose the supplied RelativeMap after every stage, checking the full middle pair. Revalidate the path with one shared composition/validation budget. The recomputed prism agrees with postcomposition by the target chain map.",
    },
    "SimplicialHomotopyAlgebra": {
        "between": "Require two RelativeMaps with the same full source and target pairs, contiguous in both the ambient target and its subcomplex. Retain ordered endpoints from and to. Registered on RelativeMap as SimplicialHomotopy.between.",
        "between-absolute": "Require two SimplicialMaps with the same full source and target complexes and contiguous simplex images. Retain them as maps of pairs with empty subcomplexes. Registered on SimplicialMap as SimplicialHomotopy.between-absolute.",
        "from": "Return the retained initial RelativeMap, including the full source and target pairs.",
        "to": "Return the retained final RelativeMap, including the full source and target pairs.",
        "source": "Return the full source pair shared by both endpoint maps.",
        "target": "Return the full target pair shared by both endpoint maps.",
        "reverse": "Exchange the endpoints and recompute the prism on demand. This is generally not the negative of the original matrix, though both satisfy their respective chain-homotopy identities.",
        "equal": "Compare both ordered endpoint RelativeMaps with their full labelled pairs and vertex assignments.",
        "chain-matrix": "In nonnegative degree n, return P_n: C_n(source)->C_(n+1)(target). Sum oriented front-from/back-to simplices, omit repeated vertices and target-subcomplex simplices. Boundary P + P boundary equals to# - from#.",
        "cochain-matrix": "In nonnegative degree p, return Q^p=transpose(P_(p-1)): C^p(target)->C^(p-1)(source). At p=0 preserve zero rows and the target C^0 column count. Coboundary Q + Q coboundary equals to* - from*.",
        "chain-matrices": "Emit P_n in ascending degrees zero through the maximum quotient dimension of the source and target pairs. Empty quotient complexes give an empty list. One budget covers the entire list.",
        "cochain-matrices": "Emit Q^p in ascending degrees zero through one plus the maximum quotient dimension. Include Q^0 with its zero row count; empty quotient complexes give one 0-by-0 matrix. One budget covers the entire list.",
        "on-chain": "Require the full source pair. Return P applied to the chain on the full target pair, raising degree by one, through ILeftProjectionOperation and the actual second carrier wrapper. Negative-degree zero chains remain valid. For cycles this fills the difference to#c - from#c.",
        "on-cochain": "Require the full target pair and positive degree. Return Q applied to the cochain on the full source pair, lowering degree by one, through ILeftProjectionOperation. For cocycles its coboundary equals to*phi - from*phi. At degree zero use cochain-matrix because typed cochains exclude degree minus one.",
        "on-absolute-chain": "Require empty subcomplexes in both endpoint pairs and a chain on the full source ambient complex. Return the target SimplicialChain with degree raised by one through the actual second carrier wrapper.",
        "on-absolute-cochain": "Require empty subcomplexes in both endpoint pairs and a positive-degree cochain on the full target ambient complex. Return the source SimplicialCochain with degree lowered by one through the actual second carrier wrapper.",
    },
    "RelativeSimplicialTripleMapAlgebra": {
        "from-map": "Require the ambient simplicial map to have exactly the full X and Y of the supplied ordered source/target triples. Validate A maps into C and B maps into D, retaining three compatible pair maps. Registered on SimplicialMap as TripleMap.from-map.",
        "compose": "Apply the right operand first. All three full labelled components of the middle triple must agree; composition and validation share one work budget.",
        "inverse": "Require an ambient simplicial isomorphism whose inverse also preserves both nested subcomplexes. An ambient bijection alone does not suffice.",
        "source": "Return the full retained source triple (X,A,B).",
        "target": "Return the full retained target triple (Y,C,D).",
        "ambient-map": "Return the validated full ambient simplicial map X->Y.",
        "outer-map": "Return the actual RelativeMap (X,A)->(Y,C), suitable for native quotient-chain pushforward and relative-cochain pullback.",
        "total-map": "Return the actual RelativeMap (X,B)->(Y,D), retaining both full labelled pairs.",
        "inner-map": "Return the actual RelativeMap (A,B)->(C,D), using the restricted ambient vertex map.",
        "equal": "Compare full source and target triples and all ambient vertex images, not only their induced maps.",
        "is-isomorphism": "True exactly for an ambient simplicial isomorphism surjective on both middle and base subcomplexes; ambient vertex bijectivity alone is insufficient.",
        "identity-on": "Construct the identity preserving every component of the supplied full triple.",
        "inclusion": "Require labelled inclusions of all three source components into the corresponding target components and return their common inclusion map.",
        "contiguous": "Require the same full source and target triples. Check simplex image unions separately in the target ambient, middle and base complexes with one shared budget. Triple contiguity implies equal induced integral maps but is not a general homotopy decision.",
        "image": "Return the triple (f(X),f(A),f(B)) of simplex-wise images, retaining the nested inclusions rather than replacing either smaller image by an intersection with the target.",
        "corestrict-image": "Return the same vertex assignment with target exactly the image triple; its inclusion into the old target composes to the original map.",
        "restrict": "Require a subtriple included componentwise in the full source triple. Restrict the vertex assignment, retain the original full target and return the first TripleMap wrapper.",
        "outer-homology-map": "Return the covariant H_k(X,A)->H_k(Y,C) induced map in nonnegative degree, retaining integer presentations and torsion.",
        "total-homology-map": "Return the covariant H_k(X,B)->H_k(Y,D) induced map in nonnegative degree, retaining integer presentations and torsion.",
        "inner-homology-map": "Return the covariant H_k(A,B)->H_k(C,D) induced map in nonnegative degree, retaining integer presentations and torsion.",
        "long-exact-maps": "Emit four source-to-target maps on inner degree k, total degree k, outer degree k and inner degree k-1, in that order. They commute with the three homology exact-sequence arrows. At k=0 retain the typed degree-minus-one presentations at both ends. One shared budget covers the entire list.",
        "outer-cohomology-map": "Return the contravariant H^k(Y,C)->H^k(X,A) induced map in nonnegative degree. Preserve the full quotient presentations, which may include killed Smith coordinates.",
        "total-cohomology-map": "Return the contravariant H^k(Y,D)->H^k(X,B) induced map in nonnegative degree, retaining full integral presentations rather than reducing to group rank.",
        "inner-cohomology-map": "Return the contravariant H^k(C,D)->H^k(A,B) induced map in nonnegative degree, retaining full integral presentations and torsion.",
        "long-exact-cohomology-maps": "Emit four target-to-source maps on outer degree k, total degree k, inner degree k and outer degree k+1, in that order. They commute with the three cohomology exact-sequence arrows. One shared budget covers the entire list and every quotient model it constructs.",
    },
    "RelativeSimplicialTripleAlgebra": {
        "from-pair": "Construct a triple from the full outer pair (X,A) and a labelled base subcomplex B. Require B contained in A; retain outer (X,A), total (X,B) and inner (A,B). Registered on RelativeComplex as RelativeTriple.from-pair.",
        "outer-pair": "Return the complete retained outer pair (X,A), including all labelled simplices.",
        "total-pair": "Return the complete retained total pair (X,B).",
        "inner-pair": "Return the complete retained inner pair (A,B).",
        "equal": "Compare all labelled complexes X, A and B; equality of ranks or isomorphism types is insufficient.",
        "inclusion-map": "Return the actual RelativeMap (A,B)->(X,B) induced by labelled inclusion, retaining both full pairs.",
        "quotient-map": "Return the actual RelativeMap (X,B)->(X,A) induced by the identity on X and inclusion B into A.",
        "inclusion-matrix": "In nonnegative degree k, include quotient simplex coordinates C_k(A,B)->C_k(X,B). Both bases are filtered modulo B before dimension limits.",
        "quotient-matrix": "In nonnegative degree k, discard A/B coordinates from C_k(X,B) to obtain C_k(X,A). Both quotient bases are filtered before limits.",
        "lift-matrix": "Insert zeros on A/B into C_k(X,B). This section of the quotient is generally not a chain map; it retains the same labelled triples and nonnegative degree.",
        "connecting-chain-matrix": "Take the (A,B) coordinates of the boundary of a zero-on-A/B lift of a chain on (X,A). This C_k(X,A)->C_(k-1)(A,B) matrix maps cycles to cycles and is zero for k=0; arbitrary noncycles need not map to cycles.",
        "inclusion-homology": "Return H_k(A,B)->H_k(X,B), using the filtered inclusion matrix and one shared budget for both integral quotient models and induction.",
        "quotient-homology": "Return H_k(X,B)->H_k(X,A), using the filtered projection and one shared budget for both integral quotient models and induction.",
        "connecting-homology": "Return H_k(X,A)->H_(k-1)(A,B), taking the boundary of a lift modulo B. For k=0 the target is the zero group with the same retained presentation as a typed degree-minus-one chain on (A,B), which need not equal a canonical zero presentation.",
        "long-exact-segment": "Emit three maps in order: inclusion, quotient, connecting, from H_k(A,B) through H_k(X,B), H_k(X,A), H_(k-1)(A,B). One budget covers all four quotient models and the entire list; no partial list is returned on exhaustion.",
        "connect-cycle": "Require a relative cycle on the full outer pair (X,A). Return its lifted boundary modulo B as a RelativeChain on the full inner pair (A,B), lowering the integer degree. Negative-degree inputs are zero. Return the second operand carrier's IAlgebraItem through ILeftProjectionOperation.",
        "extension-matrix": "Transpose the quotient matrix to extend C^k(X,A)->C^k(X,B) by zero on A/B; this is a cochain map.",
        "restriction-matrix": "Transpose the inclusion matrix to restrict C^k(X,B)->C^k(A,B); this is a cochain map.",
        "connecting-cochain-matrix": "Transpose the connecting chain matrix in degree k+1, giving C^k(A,B)->C^(k+1)(X,A) from zero extension followed by coboundary. It induces the connecting homomorphism on cocycles.",
        "extension-cohomology": "Return H^k(X,A)->H^k(X,B), retaining both integral presentations and one shared budget across models and induction.",
        "restriction-cohomology": "Return H^k(X,B)->H^k(A,B), retaining both integral presentations and one shared budget across models and induction.",
        "connecting-cohomology": "Return H^k(A,B)->H^(k+1)(X,A), with integral torsion and one shared budget across both quotient models and induction.",
        "long-exact-cohomology-segment": "Emit extension, restriction, connecting in order through H^k(X,A), H^k(X,B), H^k(A,B), H^(k+1)(X,A). One budget covers all four quotient models and the entire list; consecutive images equal kernels over Z.",
        "connect-cocycle": "Require a relative cocycle on the full inner pair (A,B). Extend by zero on X outside A, take coboundary modulo the pair data and return a RelativeCochain on the full outer pair (X,A) in degree k+1, using the second operand carrier's IAlgebraItem wrapper.",
    },
    "RelativeCapProductAlgebra": {
        "on": "Bind a RelativeChain on (X,D) to an explicit target pair (X,B). Require identical full labelled ambient complexes and B contained in D. This constructor is registered on the source chain algebra as RelativeCap.on.",
        "chain": "Return the retained RelativeChain, including its full source pair (X,D), integer degree and coordinates.",
        "target-pair": "Return the explicitly retained target (X,B); B is never inferred by subtracting subcomplexes.",
        "with-chain": "Require the same full source pair (X,D); replace the chain's coordinates and possibly its integer degree, retaining the target pair in the first RelativeCap wrapper.",
        "boundary": "Replace the stored chain by its quotient boundary, lowering degree by one and retaining both full pairs. This original unary operation does not require a cycle.",
        "equal": "Compare the complete retained chain and target pair, including labels, degree and coordinates.",
        "cap": "Require the cochain pair (X,A) to have the same full X and D exactly equal to A union B. Evaluate front faces outside A, retain back faces outside B and return a RelativeChain on (X,B) of degree n-p. A and B may overlap or be empty; their simplex-wise union is required.",
        "cap-class": "Require compatible full pairs, D exactly equal to A union B, a relative cycle and a relative cocycle. Return their class in H_(n-p)(X,B), independent of representatives. Validation, cap, quotient model and projection share one work budget.",
        "cap-matrix": "Require compatible full pairs and D exactly equal to A union B. Fix the supplied cochain and return C_n(X,D)->C_(n-p)(X,B); ignore the stored chain coordinates, retaining its source pair and degree. No cycle or cocycle condition is imposed.",
        "cap-homology-map": "Require compatible full pairs, D exactly equal to A union B and a cocycle. Ignore the stored chain coordinates. Return H_n(X,D)->H_(n-p)(X,B), with both quotient models and induction sharing one work budget.",
        "cap-cohomology-matrix": "Require compatible full pairs and D exactly equal to A union B. Fix the stored chain; use only the template cochain pair and nonnegative degree, ignoring its coordinates. Return C^p(X,A)->C_(n-p)(X,B), without cycle or cocycle requirements.",
        "cap-cohomology-map": "Require compatible full pairs, D exactly equal to A union B and a relative cycle. The template supplies only its pair and degree; its coordinates are ignored and it need not be a cocycle. Return H^p(X,A)->H_(n-p)(X,B), sharing one work budget across both quotient models and induction. No manifold or fundamental-class certificate is inferred.",
    },
    "RelativeSimplicialChainAlgebra": {
        "zero-on": "Construct a zero quotient chain on the supplied full pair and integer degree. Negative-degree groups are zero under the unreduced convention.",
        "basis-on": "Emit positive simplex basis chains outside A, in increasing-vertex lexicographic order. Filter out A before checking the basis limit; negative and above-dimension degrees give empty lists.",
        "absolute": "Embed an absolute SimplicialChain as a relative chain on (X,empty), retaining degree and coordinates.",
        "from-absolute": "Require the absolute chain's full complex to equal X, then discard all coefficients on A. This quotient projection commutes with boundary; unlike relative cochain conversion, the input need not vanish on A.",
        "add": "Require the same full labelled pair and integer degree, then add integral coordinates.",
        "subtract": "Require the same full labelled pair and integer degree, then subtract integral coordinates.",
        "negate": "Negate all coefficients and retain the pair and degree.",
        "scale": "Scale integral coordinates by the second integer operand and return the first relative chain wrapper.",
        "equal": "Compare the full pair, integer degree and quotient-chain coordinates; equal ambient complexes alone do not suffice.",
        "pair": "Return the complete retained pair (X,A), including all labelled simplices.",
        "degree": "Return the integer degree, including negative degrees of zero chains.",
        "coordinates": "Return integral coordinates on the oriented simplices of X outside A.",
        "with-coordinates": "Require exactly the quotient-basis dimension, retaining the pair and degree in the first wrapper.",
        "is-zero": "True exactly when every quotient coordinate vanishes; this is distinct from having zero homology class.",
        "boundary": "Take the alternating oriented boundary modulo A and lower degree by one. Zero-chain boundaries lie in the zero group in degree -1.",
        "is-cycle": "True exactly when the quotient boundary is zero. Its zero-on-A lift can have nonzero absolute boundary in A.",
        "is-boundary": "Test integral solvability of the next relative boundary matrix, retaining torsion and integer lattice information.",
        "bounding-coordinates": "Return one relative filling in the next degree when it exists over Z. Undefined if there is no integral filling; torsion multiples can admit fillings.",
        "homologous": "Require two relative cycles with the same full pair and degree, and test whether their difference is an integral relative boundary with one shared work budget.",
        "homology": "Return the retained IntegralHomology quotient model for the pair and integer degree; negative-degree homology is zero. Adjacent quotient bases are filtered before their bounds.",
        "class-of": "Require a relative cycle and return its class in the retained integral presentation, sharing one budget across construction and projection.",
        "representative": "The input class must belong to this exact relative homology presentation. Return one relative cycle retaining this full pair and degree; the representative section need not be additive.",
        "cycle-generators": "Emit representatives of minimal Smith generators, nontrivial torsion first then free generators. One work budget covers the model and entire generator list.",
        "pushforward": "Require the full pair to equal the RelativeMap source. Apply its oriented quotient chain matrix; collapsed simplices and images lying in the target subcomplex vanish. Retain the complete target pair and degree.",
        "evaluate": "Pair with a RelativeCochain on the same full pair in equal degree by dot product. This pairing is adjoint to relative boundary/coboundary and pushforward/pullback.",
        "lift-absolute": "Insert zero coefficients on A to obtain an absolute SimplicialChain. This is a chain-group section, generally not a chain map, and requires the full ambient basis to fit.",
        "connect-cycle": "Require a relative cycle; take the boundary of its zero-on-A lift and return its coordinates as a SimplicialChain on the full subcomplex A in degree n-1. In positive source degree its class realizes the retained connecting homomorphism; in nonpositive source degrees the resulting cycle is zero under the unreduced convention. The chosen lift need not be natural on chains.",
        "cap": "Cap with a SimplicialCochain on the full ambient X by the front/back formula. Return a RelativeChain on the same pair in degree n-p; back faces lying in A vanish in this relative target.",
        "cap-class": "Require a relative cycle and an absolute cocycle on the same ambient X, returning their product in H_(n-p)(X,A). Validation, cap, model and projection share one work budget.",
        "relative-cap": "Require a RelativeCochain on the same full pair. Front faces in A have zero cochain value, so the product is well-defined in absolute SimplicialChain on X; back faces in A must be retained. Degree n-p can be negative with zero result.",
        "relative-cap-class": "Require a relative cycle and relative cocycle on the same pair. Return the class in absolute H_(n-p)(X), independent of both representatives, with one shared budget.",
        "cap-matrix": "Use the first chain's pair and integer source degree but ignore its coordinates. For the supplied absolute cochain return C_n(X,A)->C_(n-p)(X,A), without requiring a cocycle.",
        "cap-homology-map": "Require the supplied absolute cochain to be a cocycle; the first chain supplies only pair and source degree. Return H_n(X,A)->H_(n-p)(X,A), retaining integral presentations and one shared budget for both models and induction.",
        "cap-cohomology-matrix": "Fix the first relative n-chain and use the second nonnegative cochain degree p. Return C^p(X)->C_(n-p)(X,A) without requiring a cycle.",
        "cap-cohomology-map": "Require the first relative n-chain to be a cycle. Return H^p(X)->H_(n-p)(X,A) in the second nonnegative degree, with both models and induction sharing one budget. No fundamental-class or manifold claim is inferred.",
        "relative-cap-matrix": "Use the first chain's pair and integer source degree but ignore its coordinates. For a relative cochain on the same pair return C_n(X,A)->C_(n-p)(X), without requiring a cocycle.",
        "relative-cap-homology-map": "Require a relative cocycle on the same pair; the first chain supplies only pair and source degree. Return H_n(X,A)->H_(n-p)(X), with retained integral presentations and one work budget across both models and induction.",
        "relative-cap-cohomology-matrix": "Fix the first relative n-chain and use nonnegative p. Return C^p(X,A)->C_(n-p)(X) without requiring a cycle, retaining the full absolute target basis.",
        "relative-cap-cohomology-map": "Require the first relative n-chain to be a cycle. Return H^p(X,A)->H_(n-p)(X), retaining presentations. Both models and induction share one budget; the result need not be an isomorphism or certify Lefschetz duality.",
    },
    "SimplicialChainAlgebra": {
        "zero-on": "Construct the zero chain on the full labelled complex in the supplied integer degree. Negative degrees have the zero group under the unreduced convention.",
        "basis-on": "Emit the positively oriented simplex basis in lexicographic increasing-vertex order. Negative degrees and degrees above the complex dimension give empty lists.",
        "add": "Require the same full complex and degree, then add integral coordinates. Equal coordinate dimensions alone do not suffice.",
        "subtract": "Require the same full complex and degree, then subtract integral coordinates.",
        "negate": "Negate all integral coefficients and retain the complex and degree.",
        "scale": "Scale integral coefficients by the second integer operand and retain the first chain carrier.",
        "equal": "Compare the full labelled complex, integer degree and integral coordinates.",
        "complex": "Return the retained full finite complex, including simplices outside the chain's support.",
        "degree": "Return the integer degree, including negative degrees of zero chains.",
        "coordinates": "Return integral coordinates in the lexicographic increasing-vertex simplex basis.",
        "with-coordinates": "The new vector must have exactly the required simplex-basis dimension; retain the same complex and degree and return the first chain wrapper.",
        "is-zero": "True exactly when all retained coefficients vanish. It does not assert that a nonzero chain represents a nonzero homology class.",
        "boundary": "Apply the alternating oriented boundary and lower degree by one. Zero-chain boundaries lie in the zero group in degree -1; this is not the augmented complex.",
        "is-cycle": "True exactly when the oriented boundary is zero. Resource exhaustion raises IMPLEMENTATION_FAILURE instead of returning false.",
        "is-boundary": "Test integral solvability of the next boundary matrix against this chain. Retain integer lattice information, including torsion.",
        "bounding-coordinates": "Return coordinates of one chain in the next degree with this boundary. Undefined when no integral filling exists; a torsion multiple may have a filling even when the original cycle does not.",
        "homologous": "Require the same full complex and degree and two cycles, then test whether their difference is an integral boundary with a shared work budget.",
        "homology": "Return the constructive IntegralHomology model for this complex and degree with both adjacent boundaries and integral quotient presentation. Negative-degree homology is zero.",
        "class-of": "Require a cycle and return its class in the retained integral homology presentation. Model construction and class projection share one work budget.",
        "representative": "The input class must belong to this exact retained homology presentation. Return one cycle representative with this chain's full complex and degree; the section need not be additive.",
        "cycle-generators": "Emit chain representatives of minimal Smith generators, nontrivial torsion first then free generators. One work budget covers the model and entire list; zero homology gives an empty list.",
        "pushforward": "Require the chain's full complex to equal the simplicial map source. Use oriented chain matrices; collapsed simplices map to zero. Retain the full target complex and the same integer degree.",
        "evaluate": "Pair a chain and cochain on the same full complex and in equal degrees by integral dot product. On cycles and cocycles this is the Kronecker pairing; boundary and coboundary are adjoint.",
        "cap": "For each n-simplex evaluate the p-cochain on its first p+1 vertices and retain its last n-p+1 vertices. Require the same full complex. The result is a chain of degree n-p in the first carrier; p>n gives zero in negative degree.",
        "cap-class": "Require a cycle and a cocycle on the same full complex. Return the class of their cap product in H_(n-p), independent of cycle and cocycle representatives. Validation, cap calculation, model and projection share one work budget.",
        "cap-matrix": "The first operand is a cochain and the second an integer chain degree n. Return the matrix C_n->C_(n-p) for cap with the fixed p-cochain, without requiring a cocycle. This operation is registered on the cochain carrier with the SimplicialChain prefix.",
        "cap-homology-map": "Require the first cochain to be a cocycle. In the second integer degree n, return H_n->H_(n-p) with retained integral presentations. Both models and induction share one work budget. The map depends only on the cocycle class.",
        "cap-cohomology-matrix": "Fix the first n-chain and use the second nonnegative degree p. Return the matrix C^p->C_(n-p) without requiring a cycle; rows and columns retain the corresponding simplex bases.",
        "cap-cohomology-map": "Require the first n-chain to be a cycle. Return H^p->H_(n-p) for the second nonnegative degree p, sharing one work budget across both models and induction. No manifold or fundamental-class assumption is inferred, and the map need not be an isomorphism.",
        "augmentation": "Sum the coefficients of a zero-chain. Undefined in every other degree; this is a separate operation and does not change the unreduced boundary.",
    },
    "RelativeSimplicialCochainAlgebra": {
        "zero-on": "Construct the zero cochain on the retained pair (X,A) in a nonnegative degree, using only simplices outside A. Above the ambient dimension retain the requested degree with empty coordinates.",
        "basis-on": "Emit the coordinate cochains dual to the ordered quotient-chain basis of X outside A. Filter out A before applying the basis-size limit.",
        "absolute": "Regard a SimplicialCochain on X as a relative cochain on (X,empty), retaining its degree and coordinates.",
        "from-absolute": "The cochain must retain exactly X and vanish on every A simplex in its degree. Select the coordinates outside A; a nonvanishing restriction is undefined.",
        "add": "Both full labelled pairs and degrees must agree; add integral coordinates.",
        "subtract": "Both full labelled pairs and degrees must agree; subtract the second coordinates from the first.",
        "cup": "Require equal full ambient complexes. The product C^p(X,A) times C^q(X,B) lands in C^(p+q)(X,A union B). Use the increasing-vertex Alexander-Whitney formula with zero on missing input faces; the two subcomplexes may differ.",
        "negate": "Negate all coordinates and retain the pair and degree.",
        "scale": "Multiply by the supplied integer and retain the first relative cochain wrapper.",
        "equal": "Compare the full labelled pair, degree and coordinates, not only ambient complex or cohomology class.",
        "pair": "Return the retained labelled relative pair (X,A).",
        "degree": "Return the retained nonnegative degree, including arbitrarily large degrees with zero coordinates.",
        "coordinates": "Return the vector dual to the lexicographic increasing-vertex simplices of X outside A in the retained degree.",
        "with-coordinates": "The vector must have exactly the relative basis dimension; replace coordinates in the first relative cochain wrapper.",
        "coboundary": "Apply the transpose of the relative degree-(k+1) boundary and raise degree. Consecutive relative coboundaries compose to zero.",
        "is-zero": "Check that all relative coordinates are zero.",
        "is-cocycle": "Check whether the relative coboundary is zero over the integers.",
        "is-coboundary": "Test integral solvability against the transpose of the relative degree-k boundary. In degree zero only the zero cochain is a coboundary.",
        "cohomologous": "Require two cocycles on exactly the same full pair and degree. Their difference must be an integral relative coboundary; noncocycles are undefined.",
        "cohomology": "Return the existing IntegralHomology kernel/quotient model with transposed relative boundaries in reversed order, retaining integral torsion and the actual relative cochain basis.",
        "class-of": "Require a relative cocycle and project to its retained presented group. One budget covers the cohomology construction and projection.",
        "representative": "The element must belong to exactly the retained relative cohomology presentation. Return one representative in the first relative cochain wrapper; the chosen section need not be additive.",
        "cobounding-coordinates": "Return one integral primitive in degree k-1 when the cochain is a coboundary. In degree zero only zero has a primitive, the empty vector for C^(-1)=0.",
        "cocycle-generators": "Emit representatives of minimal Smith generators, nontrivial torsion first then free generators. These generate relative cohomology, not the full cocycle lattice. One work budget covers construction and all representatives.",
        "cup-class": "Require two cocycles with the same full ambient X, possibly vanishing on different A and B. Return their product class on (X,A union B) in degree p+q, independently of representatives. One work budget covers validation, product and projection.",
        "evaluate": "Pair with relative integer chain coordinates of the matching dimension. A raw vector does not carry or validate another pair's labels.",
        "pullback": "The cochain's full pair must equal the RelativeMap target. Transpose its relative chain matrix to obtain a cochain on the source. Collapsed simplices and images in the target subcomplex give zero.",
        "extend-by-zero": "Insert zeros on A to obtain an absolute SimplicialCochain on X. This relative-to-absolute inclusion is a cochain map and requires the full ambient basis to fit.",
        "connect-cocycle": "Require a cocycle on exactly A. Extend by zero outside A, apply coboundary and retain coordinates outside A, producing a relative cocycle in degree k+1 with no extra sign.",
        "cohomology-on": "Construct unreduced integral relative cohomology in the supplied nonnegative degree, using the dual quotient bases.",
        "cohomology-degrees": "Emit relative cohomology models from zero through the ambient dimension. The entire list shares one work budget, including all Smith reductions. The empty ambient complex gives an empty list.",
        "extension-matrix": "Transpose the quotient chain projection: C^k(X,A)->C^k(X), inserting zeros on A. Both required bases must fit the dimension limit.",
        "restriction-matrix": "Transpose the chain inclusion: C^k(X)->C^k(A), selecting the subcomplex coordinates.",
        "connecting-cochain-matrix": "Transpose the degree-(k+1) homology connecting chain matrix to map C^k(A)->C^(k+1)(X,A). It sends cocycles to cocycles; its chosen chain-level formula need not be natural for pair maps.",
        "ambient-cohomology-map": "Return H^k(X,A)->H^k(X) induced by the extension-by-zero cochain inclusion, retaining both integral presentations.",
        "restriction-cohomology-map": "Return H^k(X)->H^k(A) induced by restriction to A, retaining both integral presentations.",
        "connecting-cohomology-map": "Return the degree-raising connecting homomorphism H^k(A)->H^(k+1)(X,A), with one budget across both models and the induced map.",
        "long-exact-segment": "Emit extension, restriction and connecting in that order: H^k(X,A)->H^k(X)->H^k(A)->H^(k+1)(X,A). Consecutive images equal kernels over Z, including torsion. One work budget covers the entire three-map segment.",
        "cohomology-map": "Return the contravariant map H^k(Y,B)->H^k(X,A) induced by (X,A)->(Y,B). Full pair equality is retained; equal ambients alone are insufficient.",
        "cohomology-maps": "Emit contravariant relative cohomology maps from zero through the larger ambient dimension. The entire list shares one work budget and preserves zero presentations.",
        "long-exact-maps": "Emit all four vertical maps from the target pair's cohomology segment to the source pair's segment, on relative k, ambient k, subcomplex k, relative k+1, in that order. All three squares commute on cohomology. One budget covers all four maps.",
    },
    "SimplicialCochainAlgebra": {
        "zero-on": "Construct the zero integral cochain on the supplied full labelled complex in the nonnegative degree. Above the dimension, retain the requested degree with an empty coordinate vector.",
        "unit-on": "Construct the degree-zero cochain equal to one at every vertex. It is a two-sided cup unit; on the empty complex it is also zero.",
        "basis-on": "Emit coordinate cochains dual to the lexicographic increasing-vertex simplex basis in the supplied degree. The list is empty above the dimension.",
        "add": "Both cochains must retain the same labelled complex and degree. Add their integer coordinates.",
        "subtract": "Both cochains must retain the same labelled complex and degree. Subtract the second coordinate vector from the first.",
        "cup": "Require the same labelled complex; degrees p and q may differ. On [v0,...,v(p+q)], multiply the first value on [v0,...,vp] by the second on [vp,...,v(p+q)]. This Alexander-Whitney product is associative but not generally graded commutative on cochains.",
        "negate": "Negate all coordinates, retaining the complex and degree.",
        "scale": "Multiply coordinates by the supplied arbitrary-precision integer, retaining the first cochain wrapper.",
        "equal": "Compare the full labelled complex, degree and coordinate vector. This is cochain equality, not equality modulo coboundaries.",
        "complex": "Return the complete retained labelled complex.",
        "degree": "Return the retained nonnegative degree, including arbitrarily large degrees with zero coordinates.",
        "coordinates": "Return integer coordinates dual to the lexicographic increasing-vertex simplex basis.",
        "with-coordinates": "The vector length must equal the number of simplices in the retained degree. Keep the complex and degree, using the first cochain wrapper.",
        "coboundary": "Apply the transpose of the oriented boundary in degree k+1 and raise the cochain degree by one. Consecutive coboundaries compose to zero.",
        "is-zero": "Check that every coordinate is zero without computing cohomology.",
        "is-cocycle": "Check whether the coboundary is zero using exact integer coordinates.",
        "is-coboundary": "Check integral solvability against the transpose of the degree-k boundary. Rational solvability is insufficient. In degree zero only the zero cochain is a coboundary.",
        "cohomologous": "Require the same complex and degree and two cocycles; noncocycles are undefined. Return whether their difference is an integral coboundary.",
        "cohomology": "Construct ker(delta_k)/im(delta_(k-1)) in the existing IntegralHomology carrier, using transposed boundaries in reversed order. Retain the actual cochain basis and integral quotient presentation.",
        "class-of": "Require a cocycle and project to its retained integral cohomology presentation. Construction and projection share one work budget.",
        "representative": "The supplied AbelianGroupElement must have exactly the cohomology presentation associated with this cochain's complex and degree. Return one cocycle in the first cochain wrapper; the chosen section need not be additive.",
        "cobounding-coordinates": "Require an integral coboundary and return one primitive coordinate vector in degree k-1. At k=0 only zero has a primitive, the empty vector for the zero group C^(-1).",
        "cocycle-generators": "Emit cocycle representatives of minimal Smith generators, nontrivial torsion first then free generators. These generate cohomology, not the full cocycle lattice. One work budget covers construction and all representatives.",
        "cup-class": "Require two cocycles on the same full complex; degrees may differ. Return the class of their cup product in degree p+q with one shared work budget. The result is independent of cocycle representatives and graded commutative on cohomology.",
        "evaluate": "Pair with an integer chain coordinate vector of exactly the retained degree's dimension. The chain need not be a cycle, and no differently labelled complex is inferred from the raw vector.",
        "pullback": "The cochain's full complex must equal the map target. Apply the transpose of the oriented simplicial chain matrix, returning a cochain on the source in the first carrier wrapper. Collapsed simplices give zero in positive degree; composition reverses.",
        "cohomology-on": "Construct unreduced integral cohomology of the supplied complex in a nonnegative degree as an IntegralHomology value with outgoing delta_k and incoming delta_(k-1).",
        "cohomology-degrees": "Emit constructive integral cohomology from degree zero through the complex dimension. The entire list shares one work budget, including all Smith reductions; the empty complex gives an empty list.",
        "cohomology-map": "Return the contravariant homomorphism H^k(target)->H^k(source), induced by the transpose of the simplicial chain matrix. Both cohomology constructions and the induced map share one work budget.",
        "cohomology-maps": "Emit contravariant homomorphisms from degree zero through the larger boundary dimension. The entire list shares one work budget and retains zero presentations; two empty boundaries give an empty list.",
    },
    "SimplicialCoverMapAlgebra": {
        "sum-cochain-matrix": "Transpose the oriented block chain matrix to pull back cochains from target pieces to source pieces. Coordinates are left then right, and combined ranks must fit the matrix bound.",
        "sum-cochain-matrices": "Emit contravariant sum cochain matrices from zero through the larger union dimension, retaining zero-sized shapes. The entire list shares one work budget; two empty unions give an empty list.",
        "sum-cohomology-map": "Return the contravariant map from target sum cohomology to source sum cohomology, retaining actual integral presentations including torsion. Both models and induction share one work budget; composition reverses order.",
        "sum-cohomology-maps": "Emit contravariant sum cohomology maps from zero through the larger union dimension. All model constructions and induced maps share one budget across the entire list; exhaustion produces no partial list.",
        "source-sum-cohomology": "Return the source cover's sum cohomology model in the nonnegative degree. This is the codomain model of the contravariant sum cohomology map.",
        "target-sum-cohomology": "Return the target cover's sum cohomology model in the nonnegative degree. This is the domain model of the contravariant sum cohomology map.",
        "union-cohomology-map": "Return H^k(U')->H^k(U), induced contravariantly by the retained union map, with integral presentations.",
        "intersection-cohomology-map": "Return H^k(I')->H^k(I), induced contravariantly by the map of actual intersections.",
        "left-cohomology-map": "Return H^k(A')->H^k(A), compatible with the sum cohomology inclusion and projection maps.",
        "right-cohomology-map": "Return H^k(B')->H^k(B), compatible with the sum cohomology inclusion and projection maps.",
        "long-exact-cohomology-maps": "Emit four target-to-source vertical maps on H^k(U), sum cohomology, H^k(I), H^(k+1)(U), in order. All three cohomological Mayer-Vietoris squares commute. One work budget covers all four maps; no artificial H^-1 term is used.",
        "from-map": "The ambient SimplicialMap must have exactly the supplied source and target unions. It must carry every simplex of A into A' and every simplex of B into B'; checking vertices alone is insufficient. The boundary pair contains source cover first.",
        "compose": "Apply the right operand first. The complete ordered middle covers must agree, not only their unions.",
        "inverse": "The union map must be a simplicial isomorphism and carry both ordered pieces onto the corresponding target pieces. An ambient isomorphism alone is insufficient.",
        "source": "Return the complete ordered source cover.",
        "target": "Return the complete ordered target cover.",
        "union-map": "Return the retained simplicial map U->U' on the full unions.",
        "left-map": "Return the simplicial restriction A->A', retaining the full target left piece.",
        "right-map": "Return the simplicial restriction B->B', retaining the full target right piece.",
        "intersection-map": "Return the simplicial restriction I->I', where each intersection is that of its actual cover pieces.",
        "equal": "Compare full ordered source and target covers and the total union vertex map.",
        "is-isomorphism": "True exactly when the union map is a simplicial isomorphism and both ordered target pieces are the images of their source pieces.",
        "identity-on": "Construct the identity on the supplied ordered cover, including its full labelled pieces.",
        "inclusion": "Require A contained in A' and B contained in B' simplex by simplex, and use the identity on source vertex labels.",
        "swap": "Swap both source and target pieces simultaneously while retaining the union vertex map. This is an involution preserving composition.",
        "sum-chain-matrix": "Return the block diagonal of the left and right oriented chain matrices in the nonnegative degree, with left coordinates first. Combined source and target ranks must fit the matrix bound.",
        "sum-chain-matrices": "Emit sum chain matrices from degree zero through the larger union dimension, retaining zero-sized shapes. The entire list shares one work budget; two empty unions give an empty list.",
        "sum-homology-map": "Induce the map between the actual source and target block-chain homology presentations. Both homology constructions and the induced map share one work budget.",
        "sum-homology-maps": "Emit sum homology maps from degree zero through the larger union dimension. The entire list shares one work budget, including all homology constructions; exhaustion returns no partial list.",
        "source-sum-homology": "Return the source cover's IntegralHomology of C(A) direct-sum C(B) in the supplied nonnegative degree.",
        "target-sum-homology": "Return the target cover's IntegralHomology of C(A') direct-sum C(B') in the supplied nonnegative degree.",
        "union-homology-map": "Return H_k(U)->H_k(U') induced by the retained union simplicial map.",
        "intersection-homology-map": "Return H_k(I)->H_k(I') induced by the restriction to the cover intersections.",
        "left-homology-map": "Return H_k(A)->H_k(A') induced by the left restriction, compatible with the sum inclusion and projection maps.",
        "right-homology-map": "Return H_k(B)->H_k(B') induced by the right restriction, compatible with the sum inclusion and projection maps.",
        "long-exact-maps": "Emit all four vertical maps on H_k(I), sum homology, H_k(U), H_(k-1)(I), in order, between the two Mayer-Vietoris segments. All three squares commute on homology. At k=0 the fourth map is 0->0. One work budget covers all four maps.",
        "left-relative-map": "Return the actual RelativeMap (A,I)->(A',I') induced by the left restriction.",
        "union-relative-map": "Return the actual RelativeMap (U,B)->(U',B') induced by the union map.",
        "excision-maps": "Emit the left-relative and union-relative maps, in that order, sharing one construction budget. They commute with the excision inclusions as RelativeMap values, hence also on relative chains and homology.",
        "contiguous": "Require equal ordered source and target covers, then check contiguity in each target piece. Ambient contiguity alone is insufficient. Piecewise contiguity implies equal induced homology maps.",
        "image": "Return the ordered cover (f(A),f(B)). Its intersection is f(A) intersection f(B), which can strictly contain f(I).",
        "corestrict-image": "Keep the complete source cover and vertex map, replacing the target by the actual image cover (f(A),f(B)).",
        "restrict": "The supplied cover must be contained componentwise in the source cover. Restrict the union vertex map and retain the full original target, using the first CoverMap wrapper.",
    },
    "SimplicialCoverAlgebra": {
        "sum-coboundary-matrix": "Return the transpose of the sum boundary in degree k+1, the differential on C^k(A) direct-sum C^k(B). Degree k is nonnegative; left coordinates precede right coordinates and combined ranks obey the matrix bound.",
        "sum-coboundary-matrices": "Emit sum coboundary matrices from degree zero through the union dimension, including the top zero differential. One work budget covers the entire list; the empty union gives an empty list.",
        "sum-cohomology": "Return ker(d^k)/im(d^(k-1)) on the left-then-right sum cochains in the existing IntegralHomology carrier. Retain the integral presentation including torsion; both differentials and Smith calculations share one work budget.",
        "sum-cohomology-degrees": "Emit sum integral cohomology models from zero through the union dimension. The entire list shares one work budget across all degree computations and returns no partial list on exhaustion.",
        "left-cohomology": "Return H^k(A;Z) as its constructive IntegralHomology quotient model in nonnegative degree k.",
        "right-cohomology": "Return H^k(B;Z) as its constructive IntegralHomology quotient model in nonnegative degree k.",
        "intersection-cohomology": "Return H^k(I;Z) on the actual intersection, with its integral quotient presentation.",
        "union-cohomology": "Return H^k(U;Z) on the actual simplex-wise union, with its integral quotient presentation.",
        "restriction-matrix": "Restrict a union cochain to each piece, left then right. This is the transpose of the chain addition matrix and commutes with coboundary.",
        "difference-matrix": "Restrict both sum components to the intersection and take left minus right. Together with restriction this gives a short exact cochain sequence over Z.",
        "connecting-cochain-matrix": "For an intersection cocycle in degree k, extend by zero to the left piece, differentiate, and glue with zero on the right to obtain a union cocycle in degree k+1. The chosen formula on arbitrary cochains need not commute with cover maps.",
        "restriction-cohomology-map": "Return H^k(U)->H^k(C(A) direct-sum C(B)) induced by restriction to both pieces, retaining integral presentations and a shared work budget.",
        "difference-cohomology-map": "Return sum cohomology -> H^k(I), induced by left-minus-right restriction and retaining integral presentations including torsion.",
        "connecting-cohomology-map": "Return H^k(I)->H^(k+1)(U) from the left-extension differential, with no extra sign. Swapping pieces negates this homomorphism; it is natural on cohomology. All models and induction share one work budget.",
        "long-exact-cohomology-segment": "Emit restriction, difference and connecting maps in order: H^k(U)->sum cohomology->H^k(I)->H^(k+1)(U). Images equal the next kernels over Z including torsion. One work budget covers the entire three-map segment.",
        "left-cohomology-inclusion-map": "Embed H^k(A) into the retained sum cohomology using the positive left coordinate inclusion.",
        "right-cohomology-inclusion-map": "Embed H^k(B) into the retained sum cohomology using the positive right coordinate inclusion.",
        "left-cohomology-projection-map": "Project sum cohomology onto H^k(A); this is a left inverse of the left inclusion and kills the right inclusion.",
        "right-cohomology-projection-map": "Project sum cohomology onto H^k(B); the two inclusion-projection composites add to the identity on sum cohomology, including torsion.",
        "from-complexes": "Retain ordered left and right complexes A and B. The ambient complex is exactly their simplex-wise union, so every ambient simplex belongs to a piece. This does not infer a cover of an externally supplied larger complex from vertex coverage.",
        "left": "Return the complete labelled left complex A.",
        "right": "Return the complete labelled right complex B.",
        "union": "Return the simplex-wise union U=A union B, the ambient complex covered by these pieces.",
        "intersection": "Return the simplex-wise intersection I=A intersection B, including its actual labels and simplices.",
        "swap": "Exchange the ordered pieces. This exchanges the direct-sum blocks and negates the induced connecting homomorphism on the same union/intersection presentations.",
        "equal": "Compare both ordered labelled pieces. Equal unions alone do not imply equal covers.",
        "euler-characteristic": "Return chi(A)+chi(B)-chi(I), equal to chi(U).",
        "sum-boundary-matrix": "Return the block diagonal of the two oriented boundaries, with all left chain coordinates before all right coordinates in both degrees. Combined rows and columns must each fit the matrix bound.",
        "sum-boundary-matrices": "Emit block-diagonal boundaries for degrees zero through dim(U), including zero-sized shapes. The entire list shares one work budget; the empty union yields an empty list.",
        "sum-homology": "Construct homology of the block-diagonal chain complex C(A) direct-sum C(B). It retains an actual IntegralHomology presentation; it is not implicitly identified with a separately normalized group direct sum.",
        "sum-homology-degrees": "Emit constructive sum homology for degrees zero through dim(U). A single work budget covers the entire list, including boundaries and Smith calculations; exhaustion returns no partial list.",
        "left-homology": "Return the left complex's unreduced integral homology in the supplied nonnegative degree, retaining its chain basis and quotient presentation.",
        "right-homology": "Return the right complex's unreduced integral homology in the supplied nonnegative degree, retaining its chain basis and quotient presentation.",
        "intersection-homology": "Return constructive unreduced integral homology of the actual intersection I in the supplied degree.",
        "union-homology": "Return constructive unreduced integral homology of the actual simplex-wise union U in the supplied degree.",
        "intersection-matrix": "Use the signed inclusion (i,-j): each intersection simplex maps with coefficient +1 into the left block and -1 into the right block.",
        "union-matrix": "Send (a,b) to a+b in union coordinates, including addition of coefficients of shared simplices. Together with (i,-j), this forms a short exact sequence of integral chain groups.",
        "split-matrix": "A chain-group section of the union matrix, assigning shared simplices to the left. It is generally not a chain map and is not a homology splitting.",
        "connecting-chain-matrix": "Take the intersection component of the boundary of the left part of a union chain. On union cycles that whole boundary lies in the intersection; arbitrary chains need not have that property.",
        "intersection-homology-map": "Return the integral homomorphism H_k(I)->H_k(C(A) direct-sum C(B)) induced by (i,-j), retaining both presentations and one shared work budget.",
        "union-homology-map": "Return the integral homomorphism from sum homology to H_k(U) induced by addition, retaining both presentations and one shared work budget.",
        "connecting-homology-map": "Send a union cycle class to the class of the boundary of its left part in H_(k-1)(I), with no extra sign. At degree zero H_-1(I)=0 under the unreduced convention. All homology and map calculations share one work budget.",
        "long-exact-segment": "Emit intersection, union, connecting maps in that order: H_k(I)->H_k(C(A) direct-sum C(B))->H_k(U)->H_(k-1)(I). Images equal the next kernels over Z, including torsion. One work budget covers the entire three-map segment.",
        "left-inclusion-map": "Embed H_k(A) into the retained sum homology via inclusion of the left chain block. This map supplies the actual presentation-aware direct-sum identification.",
        "right-inclusion-map": "Embed H_k(B) into the retained sum homology via inclusion of the right chain block, with positive sign.",
        "left-projection-map": "Project the retained sum homology onto H_k(A) using the left chain coordinates. It is a left inverse to the left inclusion and kills the right inclusion.",
        "right-projection-map": "Project the retained sum homology onto H_k(B) using the right chain coordinates. The two inclusion-projection composites sum to the identity on sum homology.",
        "excision-map": "Return the RelativeMap inclusion (A,I)->(U,B). Its ordered quotient simplex bases agree, so it induces a relative chain isomorphism and integral homology isomorphism. Its ambient simplicial map need not be invertible.",
    },
    "RelativeSimplicialMapAlgebra": {
        "is-isomorphic-to": "Search vertex bijections preserving both the ambient simplex set and the entire subcomplex simplex set. Return false only after excluding all candidates. Equal vertex counts, skeletons, simplex counts or incident-face profiles alone are insufficient. The operation takes two actual RelativeComplex operands.",
        "isomorphism-to": "Return the lexicographically first simplicial pair isomorphism, ordering source labels and their target image tuple increasingly. Require exact preservation of both components, including the inverse. Exhausted search with no map is OPERATION_UNDEFINED; resource exhaustion is IMPLEMENTATION_FAILURE.",
        "isomorphisms-to": "Emit every simplicial pair isomorphism in lexicographic target-image order under one budget. No maps gives an empty list; two empty pairs give the unique empty isomorphism. Lists are immutable and use actual RelativeMap wrappers through ICustomResultFlatOperation. Never return a truncated prefix.",
        "from-map": "The first operand is the ambient SimplicialMap and the second contains source then target RelativeComplex values. Require exact ambient boundaries and f(A) contained in B simplex by simplex, not just on vertex sets.",
        "compose": "Apply the right operand first. Both labelled components of the middle pair must be equal; equality of ambient complexes alone is insufficient.",
        "inverse": "Defined exactly when the ambient map is a simplicial isomorphism and f(A)=B. The inverse must also preserve the chosen subcomplexes.",
        "source": "Return the retained source pair (X,A), including both full labelled complexes.",
        "target": "Return the retained target pair (Y,B), including simplices not reached by the map.",
        "ambient-map": "Return the validated ambient SimplicialMap X->Y with its complete original boundaries.",
        "subcomplex-map": "Return the restricted SimplicialMap A->B with the full declared B as target, not just the image of A.",
        "equal": "Compare both labelled pairs and the ambient vertex map; equality of homology maps or group types is insufficient.",
        "is-isomorphism": "True exactly when the ambient map is a simplicial isomorphism and its restriction maps A onto all of B.",
        "identity-on": "Construct the identity pair map, with identity relative chain matrices and induced homology maps.",
        "inclusion": "Require componentwise inclusions X contained in Y and A contained in B. Use identity vertex labels and retain both full target components.",
        "absolute": "Extend a SimplicialMap X->Y to (X,empty)->(Y,empty). Relative chain and homology maps agree with the original unreduced maps.",
        "diagonal": "Extend a SimplicialMap X->Y to (X,X)->(Y,Y). All relative chain groups vanish, while ambient and subcomplex maps remain available.",
        "chain-matrix": "Use ordered quotient simplex bases and increasing-vertex orientation signs. Collapsed simplices and images in B give zero columns. Rows index the target relative degree and columns the source; no full ambient matrix is required.",
        "chain-matrices": "Emit relative chain matrices from degree zero through the larger ambient dimension, retaining zero-sized shapes. Two empty ambient complexes give an empty list; one work budget covers the entire list.",
        "homology-map": "Construct the integral map H_k(X,A)->H_k(Y,B) with both actual retained presentations. Source and target homology construction and the induced map share one work budget.",
        "homology-maps": "Emit relative integral homology maps from zero through the larger ambient dimension. A single work budget covers the entire list, including homology constructions and matrix calculations.",
        "source-homology": "Return the retained source pair's constructive integral relative homology in the supplied nonnegative degree.",
        "target-homology": "Return the retained target pair's constructive integral relative homology in the supplied nonnegative degree.",
        "ambient-homology-map": "Return the unreduced integral homology map H_k(X)->H_k(Y) induced by the ambient simplicial map.",
        "subcomplex-homology-map": "Return the unreduced integral homology map H_k(A)->H_k(B) induced by the restricted simplicial map.",
        "long-exact-maps": "Emit the four vertical maps on H_k(A), H_k(X), H_k(X,A), H_(k-1)(A) into the corresponding target groups, in that order. They commute with inclusion, quotient and connecting maps. At degree zero the fourth map is 0->0 because H_-1=0. One shared work budget covers all four maps; no partial list is returned.",
        "contiguous": "Require equal source and target pairs. For every X simplex, the union of its images must lie in Y; for every A simplex, that union must also lie in B. Ambient contiguity alone is insufficient. Pair-contiguous maps induce equal relative homology maps.",
        "image": "Return the pair (f(X),f(A)) of actual image subcomplexes, which need not be the induced complexes on their vertex sets.",
        "corestrict-image": "Retain the full source pair and vertex map and replace the target by (f(X),f(A)). This need not be an isomorphism when the map collapses simplices or vertices.",
        "restrict": "The supplied pair (C,D) must satisfy C contained in X and D contained in A. Restrict the ambient vertex map to C and retain the full original target pair, using the first RelativeMap wrapper.",
    },
    "RelativeSimplicialAlgebra": {
        "from-complexes": "The first complex is X and the second is A. Require A to be a labelled subcomplex of X, not just a complex with a subset of its vertices. Return the RelativeComplex wrapper.",
        "ambient": "Return the complete retained ambient complex X, including all simplex labels.",
        "subcomplex": "Return the complete retained subcomplex A, including all simplex labels.",
        "equal": "Compare both labelled complexes, not only relative homology types or quotient chain dimensions.",
        "dimension": "Return the largest dimension of a simplex of X outside A, or -1 if the relative chain complex is zero.",
        "euler-characteristic": "Return chi(X)-chi(A), equivalently the alternating sum of relative integral Betti numbers.",
        "simplex-count": "Count the degree-k simplices of X outside A. The nonnegative degree uses the second N carrier wrapper; the selected basis is capped at 256 simplices.",
        "simplex-basis": "Emit wrapped FiniteSet(Z) simplices of X outside A in lexicographic increasing-vertex order, matching the relative matrix and vector coordinates.",
        "boundary-matrix": "Use the alternating oriented face boundary and discard faces in A. Rows index relative degree k-1, columns degree k. Degree zero has zero rows in the unreduced convention.",
        "boundary-matrices": "Emit quotient boundaries for degrees zero through dim(X), including zero-sized shapes. An empty ambient complex gives an empty list; the entire list shares one work budget.",
        "homology": "Construct H_k(X,A;Z) with its full integral cycle lattice and boundary quotient presentation. Return the actual IntegralHomology wrapper, retaining cycle representatives and bounding-chain operations.",
        "homology-degrees": "Emit constructive relative homology for degrees zero through dim(X). Every boundary construction and Smith calculation for the entire list shares one work budget; exhaustion returns no partial list.",
        "homology-type": "Return the canonical isomorphism type of H_k(X,A;Z), including torsion factors, in the actual AbelianGroupType wrapper.",
        "homology-types": "Emit integral relative homology types for degrees zero through dim(X), including trivial groups. A single work budget covers the entire list.",
        "betti-number": "Return the free rank of integral relative homology, equivalently the relative rational Betti number, using the second N wrapper.",
        "is-acyclic-degree": "True exactly when integral relative homology is trivial in the supplied degree, including absence of torsion; free rank zero alone is insufficient.",
        "projection-matrix": "The chain map C_k(X)->C_k(X,A) kills A simplices and preserves other ordered generators. Rows are relative and columns ambient coordinates.",
        "lift-matrix": "Transpose the projection matrix to give the zero-on-A chain-group section. Projection after lift is identity; this is generally not a chain map.",
        "inclusion-matrix": "The chain map C_k(A)->C_k(X) embeds each ordered A simplex with coefficient one, using ambient rows and subcomplex columns.",
        "connecting-chain-matrix": "Take the A-component of the boundary of a zero-on-A lift. Rows index A in degree k-1 and columns relative chains in degree k. It sends relative cycles to cycles in A; arbitrary relative chains need not give cycles.",
        "inclusion-homology": "Construct the induced map H_k(A)->H_k(X) with both actual retained presentations. All construction and map calculations share one work budget.",
        "quotient-homology": "Construct the induced map H_k(X)->H_k(X,A) from the quotient chain matrix, retaining both presentations and one shared work budget.",
        "connecting-homology": "Send a relative cycle to the class of its lifted boundary in H_(k-1)(A). The unreduced convention sets H_-1(A)=0, so degree zero gives the zero map into the trivial group. A single work budget covers both homologies and the induced map.",
        "long-exact-segment": "Emit inclusion, quotient, connecting in that order: H_k(A)->H_k(X)->H_k(X,A)->H_(k-1)(A). Consecutive compositions vanish and images equal the next kernels. One work budget covers the entire three-map segment, including homology constructions.",
        "absolute": "Construct (X,empty), whose relative chains and homology agree with the original unreduced chains and homology of X.",
        "diagonal": "Construct (X,X), whose relative chain groups vanish in every degree. Its displayed degree list still runs through dim(X).",
        "inclusion": "Return the actual SimplicialMap inclusion A->X, so existing vertex, chain and homology operations can be reused.",
    },
    "FiniteSimplicialMapAlgebra": {
        "compose": "Apply the right operand first. The full labelled middle complexes must be equal, not just their vertex sets or homology types.",
        "inverse": "Defined exactly for simplicial isomorphisms: a vertex bijection whose image contains every target simplex. Vertex bijectivity alone is insufficient.",
        "source": "Return the complete retained source complex, including its labels and simplices.",
        "target": "Return the complete retained target complex, including simplices not reached by the map.",
        "vertex-map": "Return a FiniteFunction using the actual registered integer Algebra, with domain and codomain equal to the declared complex vertex sets.",
        "map-vertex": "The input must be a source vertex. Return its image in the second Z carrier wrapper.",
        "vertex-images": "Emit wrapped vertex images in ascending source-label order, preserving repetitions and an empty list for an empty source.",
        "image": "Return the subcomplex consisting of images of source simplices. This need not be the induced subcomplex on the image vertices.",
        "is-injective": "True exactly when the vertex map is injective, equivalently a simplicial isomorphism onto its image subcomplex.",
        "is-surjective": "True exactly when every target simplex is an image simplex. Surjectivity on vertices alone is insufficient.",
        "is-isomorphism": "Require an injective vertex map and equality of the image subcomplex with the full target complex.",
        "is-vertex-surjective": "Compare the image vertex set with the full target vertex set, without asserting surjectivity on higher simplices.",
        "equal": "Compare both labelled boundary complexes and the complete vertex map, not merely the induced chain or homology maps.",
        "identity-on": "Construct the identity on every vertex of the supplied complex; all chain and homology maps are identities.",
        "inclusion": "The first complex must be a labelled subcomplex of the second; retain the second as the full target.",
        "from-function": "The boundary pair is source then target. Function domain and codomain must equal their vertex sets, and the image of every source simplex must be a target simplex.",
        "chain-matrix": "Use lexicographic simplex bases with increasing-vertex orientations. Each noncollapsed simplex maps with its permutation sign; collapsed simplices map to zero. Rows index target simplices and columns source simplices in the supplied nonnegative degree.",
        "chain-matrices": "Emit degree matrices from zero through the larger complex dimension, including zero-sized rectangular shapes. Two empty complexes give an empty list; all degrees share one work budget.",
        "homology-map": "Return the induced integral homomorphism in the supplied nonnegative degree using the actual retained homology presentations. Source and target homology construction and the induced map share one work budget.",
        "homology-maps": "Emit induced integral homomorphisms from degree zero through the larger complex dimension. A single work budget covers the entire list, including both homology constructions and all products; exhaustion returns no partial list.",
        "source-homology": "Construct the retained source's unreduced integral homology in the supplied degree, with its cycle basis and presented quotient.",
        "target-homology": "Construct the retained target's unreduced integral homology in the supplied degree, with its cycle basis and presented quotient.",
        "contiguous": "Require equal source and target complexes. For every source simplex, the union of both image vertex sets must be a target simplex. Contiguity implies equal induced homology maps but is not a general homotopy decision.",
        "vertex-fiber": "The vertex must belong to the declared target. Emit all source vertices mapping to it in ascending order using second Z wrappers; unreachable target vertices give an empty list.",
        "restrict": "The second operand must be a source subcomplex. Restrict the vertex map and retain the full original target, returning the first SimplicialMap carrier wrapper.",
        "corestrict-image": "Retain the full source and vertex map, replacing the target by the actual image subcomplex.",
        "map-simplex": "The input must be a nonempty source simplex. Return its image vertex set in the second FiniteSet(Z) wrapper; collapsed images have lower dimension.",
        "simplex-basis": "Emit the nonempty simplices in the supplied nonnegative degree in lexicographic increasing-vertex order, matching all boundary and chain matrices. Each degree is capped at 256 simplices.",
        "constant-at": "The supplied integer must label a target vertex, even for an empty source. Retain the boundaries and send every source vertex to that point.",
        "empty-to": "Construct the unique map from the empty complex into the supplied full target complex.",
    },
    "IntegralHomologyAlgebra": {
        "from-boundaries": "The first matrix is outgoing d_k and the second is incoming d_(k+1). Middle dimensions must match and outgoing times incoming must be zero over Z.",
        "at-degree": "Compute unreduced integral homology in the supplied nonnegative degree. Chains use lexicographically ordered simplices, each oriented by increasing vertex labels. Empty and above-top degrees retain the actual adjacent matrix shapes.",
        "outgoing-boundary": "Return the retained matrix d_k from the chosen chain group to the preceding chain group.",
        "incoming-boundary": "Return the retained matrix d_(k+1) into the chosen chain group, including redundant and zero columns.",
        "cycle-matrix": "Columns give a basis K of the full integral cycle lattice, not a rational kernel with independently cleared denominators.",
        "boundary-coordinates": "Return the unique matrix R with K*R=incoming, where K is the retained integral cycle basis. Its columns present the homology quotient.",
        "group": "Return the presented group Z^cycle-rank modulo boundary coordinates. Its original generators refer to the retained cycle basis.",
        "as-type": "Return the canonical integral homology isomorphism type, including torsion and free rank.",
        "chain-rank": "Return the rank of the chosen free chain group, equal to the outgoing column and incoming row count.",
        "cycle-rank": "Return the rank of the full integral kernel of the outgoing boundary.",
        "boundary-rank": "Return the rank of the incoming image, equal to cycle-rank minus the homology free rank.",
        "betti-number": "Return the integral homology free rank, equivalently the rational Betti number in this degree; torsion does not contribute.",
        "is-acyclic": "True exactly when homology in this single degree is trivial, including the absence of torsion. This does not assert that an entire complex is acyclic.",
        "equal": "Compare both retained boundary matrices and their dimensions, not just the resulting homology types.",
        "cycle-basis": "Emit the columns of the full integral cycle basis in order as wrapped vectors in the original chain coordinates.",
        "boundary-basis": "Emit an integral basis of the actual incoming image, retaining its lattice index rather than replacing it with its saturation.",
        "generators": "Emit chain representatives of minimal Smith generators: nontrivial torsion factors followed by free coordinates. Omit killed generators and emit an empty list for trivial homology.",
        "is-cycle": "The vector must have the chosen chain dimension; true exactly when its outgoing boundary is zero.",
        "is-boundary": "The vector must have the chosen chain dimension; test integral solvability against the incoming matrix. Noncycles return false; resource failures propagate rather than returning false.",
        "class-of": "The input must be an integral cycle. Solve in the cycle basis and project to the retained presented homology group, returning an AbelianGroupElement wrapper.",
        "representative": "The class must belong to the retained homology presentation. Return one cycle in original chain coordinates. This section need not be additive and is not a shortest-cycle algorithm.",
        "bounding-chain": "The input must be a boundary. Return one vector in the next chain group whose incoming boundary is the input, using the second Vec(Z) wrapper; undefined for a nonboundary.",
        "cycle-coordinates": "The input must be a cycle. Return its unique coordinates in the retained integral cycle basis using the second Vec(Z) wrapper.",
        "from-cycle-coordinates": "The input dimension must equal the cycle rank. Apply the cycle matrix to obtain a cycle in the original chain coordinates using the second Vec(Z) wrapper.",
        "projection": "Return the surjective AbelianGroupHomomorphism from the free cycle-coordinate group onto the retained presented homology group, not a projection defined on all chains.",
        "induced-map": "The pair supplies target homology and a matrix with target-chain rows and source-chain columns. It must preserve cycles and boundaries. Return the induced map between the retained homology presentations; no adjacent chain-map components are inferred.",
        "zero-class": "Return the zero AbelianGroupElement of the retained homology presentation.",
    },
    "AbelianGroupHomomorphismAlgebra": {
        "compose": "Apply the right operand first. The first source presentation must equal the second target presentation, including its coordinate map.",
        "add": "Source and target presentations must agree for both maps; add their images pointwise in the target group.",
        "subtract": "Source and target presentations must agree; subtract images pointwise in the target group.",
        "negate": "Negate all generator images in the target, retaining both presentations.",
        "scale": "Multiply all generator images by the supplied integer, with canonical target residues.",
        "source": "Return the retained source presentation, not just its isomorphism type.",
        "target": "Return the retained target presentation, not just its isomorphism type.",
        "smith-matrix": "Return target rows by source columns in full Smith coordinates, including killed coordinates. Each target row is reduced modulo its nonzero Smith factor.",
        "matrix-lift": "Return one integer lift in the original generator coordinates: U_target^-1 * M * U_source. Different lifts may define the same quotient map.",
        "apply": "The element must belong to the retained source presentation; the result belongs to the target presentation, wrapped by the second AbelianGroupElement Algebra.",
        "generator-images": "Emit wrapped target elements in original source generator order, retaining zero or redundant images and an empty list for no generators.",
        "is-zero": "All source generator images must be zero in the target quotient.",
        "equal": "Compare both retained boundary presentations and canonical generator-image matrices, not raw integer lifts or only isomorphism types.",
        "identity-on": "Construct the identity on the supplied presentation; killed Smith-coordinate columns normalize to zero.",
        "zero-between": "Construct the zero map from the first presentation to the second, retaining both boundaries.",
        "zero-like": "Construct the zero map with the same source and target presentations.",
        "kernel": "Let K be an integral basis of x such that M*x is a target relation. Present the kernel by coordinates C solving K*C=R_source in full Smith coordinates.",
        "kernel-inclusion": "Return the injective map from the computed kernel presentation into the original source. Its composition with the original map is zero.",
        "image": "Present the image as the source Smith-coordinate free module modulo the lattice K of vectors sent to target relations.",
        "image-inclusion": "Return the injective map from the computed image presentation into the original target.",
        "image-projection": "Return the surjective map from the source to the computed image presentation. Image inclusion composed with this projection equals the original map.",
        "cokernel": "Present the target modulo the image by adjoining the map columns to the target Smith relation columns.",
        "cokernel-projection": "Return the surjective map from the original target to the computed cokernel; its composition with the original map is zero.",
        "is-injective": "True exactly when the kernel is trivial. Resource exhaustion propagates as IMPLEMENTATION_FAILURE, never false.",
        "is-surjective": "True exactly when the cokernel is trivial. Resource exhaustion propagates as IMPLEMENTATION_FAILURE, never false.",
        "is-isomorphism": "The kernel and cokernel must both be trivial; all reductions share one work budget.",
        "inverse": "Defined only for an isomorphism. Solve for generator preimages, check source relations and the inverse identity; return the map with exchanged presentations.",
        "has-preimage": "The element must belong to the target presentation; test integer solvability of M*x - R_target*y = element. Resource failures propagate, never returning false.",
        "preimage": "Return one source element mapping to the supplied target element, in the second AbelianGroupElement carrier wrapper. Undefined when no preimage exists; the full fiber is a coset by the kernel.",
        "from-matrix": "The paired boundaries are source then target. Columns are images of original source generators in original target coordinates; every source relation must map to a target relation.",
        "from-smith-matrix": "The paired boundaries are source then target. Use full Smith coordinates, with target rows and source columns; every source relation must map to a target relation.",
        "scaling-on": "Construct the endomorphism multiplying every element of the supplied presentation by the integer operand.",
    },
    "PresentedAbelianGroupAlgebra": {
        "from-matrix": "An m by n integer matrix presents Z^m modulo the subgroup generated by its columns. Retain the relation matrix and a Smith-coordinate map U, where U*A*V=D.",
        "from-type": "Construct a diagonal presentation with nontrivial torsion generators first and free generators last. The total generator count must fit the implementation dimension cap; oversized ranks are implementation failures.",
        "relation-matrix": "Return the retained column relation matrix, including redundant or zero relations and empty dimensions.",
        "as-type": "Forget the chosen presentation and return its canonical abelian-group isomorphism type.",
        "generator-count": "Return the number of original generators, equal to the relation matrix row count; this need not be the minimal number of generators.",
        "relation-count": "Return the number of supplied relation columns, including zero or redundant relations.",
        "is-finite": "Test whether the classified free rank is zero.",
        "order": "The presented group must be finite; return its cardinality, including one for the trivial group. Infinite order is not encoded by a natural-number sentinel.",
        "equal": "Compare the retained relation matrix and stored Smith-coordinate map, not merely group isomorphism types.",
        "isomorphic": "Compare canonical free ranks and torsion factors. This decides group isomorphism in this scope without constructing an isomorphism between the presentations.",
        "direct-sum": "Build the block-diagonal relation matrix, with the first presentation's generators and relations preceding the second. The combined shape remains subject to the implementation cap.",
        "trivial": "The zero-generator, zero-relation presentation gives the trivial group.",
    },
    "AbelianGroupElementAlgebra": {
        "add": "Both elements must retain the same presentation and Smith-coordinate map. Add and reduce finite coordinates; isomorphic groups are not implicitly identified.",
        "subtract": "Both presentations and coordinate maps must agree; subtract and normalize within that group.",
        "negate": "Return the additive inverse in the same presented group.",
        "scale": "Multiply by any integer, including negative and zero scalars. Return the first element carrier's wrapper with its presentation retained.",
        "equal": "Equality includes the presentation, stored coordinate map and every canonical Smith coordinate; elements of different presentations compare unequal.",
        "group": "Return the element's retained presented group.",
        "smith-coordinates": "Return the full canonical vector in the retained Smith basis: residues in [0,d_i) for nonzero diagonal factors, zero at unit factors, and arbitrary integers in free coordinates.",
        "representative": "Return one original-generator coordinate vector obtained by solving U*x=canonical Smith coordinates. Reprojection recovers the element; the lift is not generally additive and is not a minimum-norm representative.",
        "is-zero": "All canonical Smith coordinates are zero.",
        "is-torsion": "All free coordinates are zero. Torsion elements may belong to an infinite presented group; the zero element is torsion.",
        "order": "The element must be torsion, even if its ambient group is infinite. Return the lcm of d_i/gcd(d_i,a_i), including order one for zero; infinite order is undefined in N.",
        "zero-like": "Return the additive identity of the same presentation.",
        "cyclic-subgroup": "The element has finite order. Emit zero, a, 2*a, ... up to but excluding order(a)*a, with no repeated endpoint. This enumerates its finite cyclic subgroup, subject to the output cap.",
        "multiplication-preimages": "Emit all x with n*x=a for the integer second operand n. Nonzero n has finite fibers, possibly empty. For n=0, a nonzero target gives an empty list; a zero target requires a finite ambient group. Infinite fibers are undefined, while oversized finite fibers raise IMPLEMENTATION_FAILURE. Enumeration uses mixed-radix Smith coordinates with the first coordinate varying fastest; return first-carrier wrappers.",
        "project": "The vector dimension equals the original generator count. Apply the retained map U, reduce finite Smith coordinates and return an element of this quotient. Every relation column projects to zero.",
        "from-smith": "The vector has the full original generator count but is interpreted in the retained Smith basis, then normalized. Original-generator and Smith-coordinate inputs are different conventions.",
        "zero": "Construct the additive identity in the supplied presented group.",
        "generators": "Emit the projected original coordinate basis in generator order, retaining zero or redundant generators and duplicates.",
        "smith-generators": "Emit the unit vectors in nonunit finite and free Smith coordinates, in coordinate order. Killed coordinates are omitted; this is a minimal generating list.",
        "elements": "The supplied group is finite. Emit every canonical element once, beginning with zero, in mixed-radix Smith order with the first coordinate varying fastest. The trivial group emits one element, not an empty list.",
        "reduce": "The vector dimension matches the original generator count. Return its canonical Smith coordinates in the actual second Vec(Z) carrier's IAlgebraItem wrapper; this output is not an original-coordinate representative.",
    },
    "IntegerVectorFamily": {
        "add": "Vector dimensions must agree; add integer coordinates.",
        "subtract": "Vector dimensions must agree; subtract the second vector from the first.",
        "negate": "Negate every coordinate, retaining dimension.",
        "scale": "Multiply coordinates by the integer second operand; return the first vector carrier's wrapper.",
        "dot": "Dimensions must agree. Use the standard integer coordinate pairing; the empty pairing is zero.",
        "dimension": "Return the retained nonnegative coordinate count.",
        "entries": "Emit integer coordinates in order, preserving duplicates and the empty list.",
        "zero-like": "Return the zero vector of the same dimension.",
        "equal": "Compare dimensions and every exact coordinate.",
        "to-rational": "Embed coordinates in the actual Vec(Q) carrier; dimension zero is supported.",
        "from-rational": "Every rational coordinate must have denominator one; rounding is not performed.",
        "empty": "Return the unique vector in dimension zero.",
    },
    "IntegerMatrixFamily": {
        "add": "Both row and column dimensions must agree; add entries over Z.",
        "subtract": "Both row and column dimensions must agree; subtract the second matrix from the first.",
        "multiply": "The first column count equals the second row count. Composition applies the second matrix first; zero inner dimensions retain the outer shape.",
        "negate": "Negate entries while retaining both dimensions.",
        "transpose": "Exchange row and column dimensions, including empty dimensions.",
        "scale": "Scale every entry by the integer second operand and return the first matrix wrapper.",
        "apply": "The vector dimension equals the matrix column count. Return the actual second Vec(Z) carrier's wrapper, with dimension equal to the row count.",
        "equal": "Compare both retained dimensions and all entries; distinct empty shapes remain different.",
        "row-count": "Return the retained number of rows, including zero.",
        "column-count": "Return the retained number of columns, including zero.",
        "rows": "Emit one Vec(Z) row per row index; an m by 0 matrix emits m empty vectors.",
        "columns": "Emit one Vec(Z) column per column index; a 0 by n matrix emits n empty vectors.",
        "zero-like": "Return the zero matrix of the same retained shape.",
        "identity-on-domain": "Return the identity on Z^columns, including the 0 by 0 identity.",
        "identity-on-codomain": "Return the identity on Z^rows, including the 0 by 0 identity.",
        "smith-invariant-factors": "Emit positive nonzero Smith factors, including ones, each dividing the next. Zero diagonal entries are omitted.",
        "smith-form": "Return D with the same rectangular shape and positive nonzero Smith factors followed by zero diagonal entries.",
        "smith-decomposition": "Emit exactly [U,D,V] with U*A*V=D; U and V are square unimodular integer matrices on the codomain and domain. D is canonical, while the witnesses are algorithm-selected and need not be canonical.",
        "kernel-basis": "Emit the trailing columns of the Smith right witness V. They form a basis of the whole integer kernel lattice, not merely a rational nullspace basis; an injective map emits an empty list.",
        "image-basis": "Emit A times the first rank(A) columns of V. This is a basis of the actual image lattice, preserving its index in its rational span; it is not the saturation.",
        "cokernel": "Classify Z^rows/image(A) in the actual AbelianGroupType carrier. The free rank is rows minus rank(A), and nonunit Smith factors give torsion; matrix columns are relations.",
        "rank": "Return the number of nonzero Smith factors, equal to rank over Q.",
        "nullity": "Return columns minus rank, the rank of the integer kernel.",
        "has-integer-solution": "The right-hand side has one coordinate per row. Test divisibility of U*b by the nonzero Smith factors and zero residual coordinates. Resource exhaustion raises IMPLEMENTATION_FAILURE, never false.",
        "solve-particular": "The right-hand side matches the rows and an integer solution must exist. Set free Smith coordinates to zero and return x=V*y in the second Vec(Z) carrier; this is not a minimum-norm solution.",
        "solve-generators": "The right-hand side matches the rows and an integer solution must exist. Emit a particular solution first, then an integral kernel basis; all solutions are x0 plus arbitrary integer combinations of the remaining vectors. This finite list parametrizes solutions rather than enumerating them.",
        "inverse-unimodular": "The matrix is square and all Smith factors are one with full rank, equivalently determinant is plus or minus one. Return V*U; the empty square matrix is invertible. Rational invertibility alone is insufficient.",
        "to-rational": "Both dimensions must be positive because the current Mat(Q) carrier excludes empty shapes. Embed entries exactly in the actual rational matrix carrier.",
        "from-rational": "Every entry must have denominator one; preserve both dimensions. Rounding is not performed.",
    },
    "AbelianGroupTypeAlgebra": {
        "direct-sum": "Return the isomorphism type of the finite direct sum, combining free ranks and canonically normalizing cyclic factors.",
        "tensor-product": "Tensor over Z. Free ranks multiply; free-torsion pairs contribute repeated cyclic factors and torsion pairs contribute gcd factors.",
        "hom-group": "Return the abelian-group isomorphism type Hom_Z(first,second), with source first and target second. Individual homomorphisms and chosen generators are not returned.",
        "tor1": "Return Tor_1^Z(first,second); free summands contribute zero and pairs of cyclic torsion orders contribute their gcd.",
        "ext1": "Return Ext^1_Z(first,second), with source first and target second. A cyclic source of order n contributes target/n*target; free source summands contribute zero. No extension witness is constructed.",
        "equal": "Compare canonical free rank and torsion factors; this is isomorphism-type equality, not equality of chosen presentations.",
        "free-rank": "Return the nonnegative arbitrary-precision rank of the free direct summand.",
        "torsion-factor-count": "Return the number of nontrivial canonical cyclic torsion invariant factors.",
        "minimal-generators": "Return free rank plus the number of nontrivial invariant factors, the minimal number of group generators.",
        "is-finite": "A finitely generated abelian group is finite exactly when its free rank is zero.",
        "is-torsion-free": "The torsion factor list is empty; this includes the trivial group.",
        "is-cyclic": "Accept a finite group with at most one torsion factor, or Z. The trivial group is cyclic.",
        "is-trivial": "Both the free rank and the torsion factor count are zero.",
        "order": "The free rank must be zero. Return the product of torsion factors; the trivial group has order one. Infinite order is undefined in N.",
        "exponent": "The free rank must be zero. Return the largest invariant factor, or one for the trivial group; no finite exponent exists for a nonzero free summand.",
        "torsion-part": "Retain the torsion invariant factors and set free rank to zero.",
        "free-part": "Retain the free rank and discard torsion factors, representing the quotient by torsion up to isomorphism.",
        "invariant-factors": "Emit nontrivial cyclic torsion orders, each greater than one and dividing the next. Free rank is separate; a torsion-free group emits an empty list.",
        "repeat": "Take the direct sum of the supplied natural number of copies; zero copies give the trivial group. Return the first group carrier's wrapper.",
        "free-on": "Construct Z^n for the supplied natural number n; zero gives the trivial group.",
        "cyclic": "Construct Z/nZ for n in N, with n=0 denoting Z and n=1 the trivial group.",
        "zero": "The direct-sum identity is the trivial group, with rank zero and no torsion factors.",
        "one": "The tensor-product identity is Z, with rank one and no torsion factors.",
    },
    "FiniteSimplicialAlgebra": {
        "boundary-matrix": "Return the oriented integer boundary from degree k to k-1 in Mat(Z). Bases are lexicographically ordered increasing-vertex simplices. Degree zero is 0 by vertex-count; dimension+1 retains the top-degree row count and zero columns; higher degrees are 0 by 0. Adjacent boundaries multiply to zero.",
        "integral-homology": "Return unreduced H_k(-;Z) as a canonical abelian-group isomorphism type. The natural degree may be arbitrarily large; degrees above the complex dimension give the trivial group. Boundaries use increasing vertex orientation.",
        "integral-homology-groups": "Emit unreduced integral homology types in degrees zero through the complex dimension, including trivial groups. The empty complex emits an empty list; all degrees share one Smith-reduction budget.",
        "rational-betti-number": "Return the integral free rank, equal to dim_Q H_k(-;Q). This differs from the existing F2 Betti number when torsion contributes; above-dimension degrees give zero.",
        "rational-betti-numbers": "Emit unreduced rational Betti numbers in ascending degree order; these are the integral free ranks. The empty complex emits an empty list.",
        "boundary-invariant-factors": "Emit positive nonzero Smith factors of the oriented integral boundary from degree k to k-1, including unit factors. Degree zero and above-dimension boundaries emit an empty list; these are not just homology torsion factors.",
    },
    "FiniteMarkovAlgebra": {
        "compose": "Apply the second kernel first and then the first kernel. The declared middle finite state sets and actual outcome Algebra must agree exactly; unused codomain labels still participate in typing. Transition matrices multiply P_second * P_first.",
        "domain": "Return the complete declared source set in increasing integer-label order, including states with no incoming transitions.",
        "codomain": "Return the complete declared target set in increasing integer-label order, including zero-probability targets.",
        "domain-size": "Return the number of declared source states, including zero for an empty kernel.",
        "codomain-size": "Return the number of declared target states; an empty source may have a nonempty target.",
        "is-chain": "Test equality of the declared source and target finite sets, including the empty endokernel.",
        "equal": "Compare actual outcome Algebra identity, both declared boundaries and every exact row probability, independently of input insertion order.",
        "row": "The argument belongs to the declared source set. Return its conditional probability distribution on the target states in the existing FiniteDistribution(Z) carrier.",
        "rows": "Emit all conditional row distributions in increasing source-label order; identical distributions in different rows are retained.",
        "apply": "The distribution uses the kernel's outcome Algebra and has support inside its domain. Return pi*P in the second operand's FiniteDistribution(Z) IAlgebraItem wrapper, summing coincident contributions exactly.",
        "transition-probability": "The first state is in the source and the second state in the target. Return the exact transition probability, including zero for an absent supported edge.",
        "to-matrix": "Both boundary sizes are positive. Emit the row-stochastic matrix whose rows and columns follow increasing source and target labels; the current matrix carrier cannot hold zero-sized shapes.",
        "from-matrix": "Matrix shape equals the two boundary sizes, with labels sorted independently. Every entry is nonnegative and every row sums exactly to one; invalid stochastic data make the operation undefined.",
        "from-function": "Embed a total finite integer function as Dirac row measures, retaining its complete domain and codomain.",
        "to-function": "Every row must be a Dirac distribution. Return the total finite function with exactly the same declared boundaries; an empty source is permitted.",
        "is-deterministic": "Every conditional row has support size one; true vacuously for an empty source.",
        "identity-on": "Build a kernel with one Dirac self-transition at each supplied integer state; the empty set gives the empty identity.",
        "identity-on-domain": "Build the identity kernel on the complete declared source set.",
        "identity-on-codomain": "Build the identity kernel on the complete declared target set.",
        "power": "Source equals target and exponent is nonnegative. Return the exact n-step kernel; exponent zero gives the identity on all declared states. Composition shares one work budget across the whole exponentiation.",
        "orbit": "Source equals target, the initial distribution is supported there, and step count is nonnegative. Emit the initial law followed by each successive time marginal, retaining repetitions; these are distributions, not random sample paths. Preflight the whole orbit against one aggregate work budget.",
        "communicating-classes": "Source equals target. Emit strongly connected components of the positive-transition graph, ordered by their least integer label; a zero-length path supplies self-reachability.",
        "recurrent-classes": "Source equals target. Emit closed communicating classes, with no positive transition leaving the class, ordered by their least label.",
        "transient-states": "Source equals target. Return all declared states outside the closed communicating classes.",
        "absorbing-states": "Source equals target. Return precisely states whose self-transition probability is one.",
        "is-irreducible": "Source equals target. Return whether there is exactly one communicating class; false for the empty state space.",
        "stationary-extremes": "Source equals target. Emit one normalized exact stationary distribution per recurrent class, in class order. Every rational stationary law is a rational convex mixture of these extremes; this does not enumerate all stationary laws or assert convergence of powers. Empty state space emits no laws.",
        "stationary": "Source equals target and there is exactly one recurrent class. Return its unique stationary law, which may vanish at transient states. Undefined for the empty chain or multiple stationary extremes.",
        "is-stationary": "Source equals target and the distribution is supported there with matching outcome Algebra. Test the exact equality pi*P=pi.",
        "reverse": "Source equals target. The supplied distribution is stationary and strictly positive at every declared state. Return Q_ij=pi_j*P_ji/pi_i; rows at zero-mass states are deliberately undefined.",
        "is-reversible": "Source equals target and the distribution is supported there. Test detailed balance pi_i*P_ij=pi_j*P_ji for every pair, allowing zero masses; detailed balance implies stationarity.",
        "absorbing-on": "Source equals target and the event is a subset of the state space. Replace event-state rows by Dirac self-transitions, retaining all boundaries and other rows.",
        "hitting-probabilities": "Source equals target and the event is a subset of the state space. Return the eventual first-hit probability from each state in increasing label order. First hitting includes time zero; target entries are one and unreachable entries zero. Output is a vector of probabilities, not a normalized distribution.",
        "mean-hitting-times": "Source equals target and the event is a subset of the state space. Return exact mean first-hit times including time zero, ordered by state label. Undefined if any state has infinite expectation, since Q cannot represent infinity; the empty chain returns an empty vector.",
    },
    "PolynomialCellAlgebra": {
        "product": "Concatenate ambient coordinates and parameter coordinates, putting first-cell parameters first; this fixes product orientation and includes point factors.",
        "dimension": "Return parameter dimension, including zero for a point; this is not the rank or geometric image dimension.",
        "ambient-dimension": "Return the positive target coordinate dimension.",
        "from-map": "Restrict the exact polynomial map to the positively oriented real unit cube in its input coordinates; no injectivity or full-rank condition is required.",
        "to-map": "The cell has positive parameter dimension; return its polynomial parametrization, whose algebraic domain extends beyond the restricted unit cube.",
        "from-point": "The rational vector has positive dimension; construct a zero-dimensional cell at that point.",
        "to-point": "The cell has parameter dimension zero; positive-dimensional constant parametrizations do not qualify.",
        "segment": "Endpoint dimensions are positive and equal; t maps to start+t*(end-start) on [0,1], retaining parameter dimension one for coincident endpoints.",
        "lower-face": "The zero-based axis is in the parameter space; set it to zero and remove it, retaining the other parameter order. A one-cell face is a point.",
        "upper-face": "The zero-based axis is in the parameter space; set it to one and remove it, retaining the other parameter order. A one-cell face is a point.",
        "faces": "Emit lower then upper faces for each increasing parameter axis, without boundary signs; duplicate faces are retained and a point emits an empty list.",
        "vertices": "Emit endpoint evaluations in increasing binary-mask order, with bit i choosing parameter i. Repeated points are retained; a point emits itself once.",
        "evaluate": "Supply exactly one rational parameter per cell dimension, all in [0,1]; a point accepts the empty vector. Return a wrapper of the actual second operand Vec(Q) carrier with ambient output dimension.",
        "pushforward": "The polynomial map input dimension equals cell ambient dimension; compose it after the cell parametrization, or evaluate it at a point cell.",
        "integrate": "The form ambient dimension agrees and every nonzero form component has the cell degree. Integrate its pullback exactly over the oriented unit cube; no absolute Jacobian is taken. A point evaluates a zero-form.",
        "equal": "Compare canonical parametrizations or point coordinates, including parameter and ambient dimensions; geometric images, reversed parametrizations and homology classes are not identified.",
    },
    "PolynomialChainAlgebra": {
        "add": "Ambient dimensions and degrees agree; combine rational coefficients of identical polynomial cells and discard zero coefficients.",
        "subtract": "Ambient dimensions and degrees agree; subtract coefficients of identical cells.",
        "negate": "Negate all chain coefficients and retain ambient dimension and degree.",
        "scale": "Scale rational chain coefficients, retaining ambient dimension and degree even when the result is zero.",
        "product": "Distribute the oriented cell product bilinearly; ambient dimensions and chain degrees add, including zero chains in negative degrees.",
        "boundary": "Lower degree by one and sum (-1)^i*(upper_i-lower_i) with each cell coefficient. Point boundaries are zero in degree -1; zero chains retain all negative integer degrees.",
        "pushforward": "Map input dimension equals chain ambient dimension. Compose every cell with the map using a shared work budget and combine identical resulting cells; degree is retained.",
        "integrate": "Form ambient dimension and homogeneous degree match the chain, even for a zero chain. Sum coefficient-weighted oriented cell integrals with one shared work budget; only the zero form can pair with a negative-degree zero chain.",
        "ambient-dimension": "Return the retained positive ambient coordinate dimension.",
        "degree": "Return the retained integer chain degree in Z; every negative degree contains only the zero chain.",
        "is-zero": "The canonical cell support is empty.",
        "cell-count": "Count nonzero canonical cell coefficients, without counting repeated vertices or monomials inside parametrizations.",
        "cells": "Emit occupied cells in canonical structural order, matching the coefficient list order.",
        "coefficients": "Emit nonzero rational coefficients in canonical cell order, retaining repeated coefficients.",
        "coefficient": "The cell has the declared ambient dimension and degree; return its stored coefficient, or zero if absent.",
        "equal": "Compare ambient dimension, integer degree and canonical rational cell coefficients, including for zero chains.",
        "from-cell": "Give the cell rational coefficient one in its ambient dimension and parameter degree.",
        "boundary-of-cell": "Transfer the oriented cubical boundary to the actual PolynomialChain(Q) carrier, combining coincident faces with signed coefficients.",
        "zero-like": "Return the zero chain in the same ambient dimension and integer degree.",
    },
    "PolynomialDifferentialFormAlgebra": {
        "integrate-unit-cube": "Only top-degree components in the form coordinate dimension may be nonzero. Integrate the top coefficient over the positively oriented real unit cube exactly; the zero form integrates to zero.",
        "add": "Coordinate dimensions agree; add coefficients at matching differential basis masks and remove zeros.",
        "subtract": "Coordinate dimensions agree; subtract coefficients at matching differential basis masks and remove zeros.",
        "wedge": "Coordinate dimensions agree. Repeated differentials vanish; increasing coordinate order fixes signs. Polynomial products and basis-pair visits share one work budget.",
        "negate": "Negate each polynomial coefficient, retaining the coordinate dimension.",
        "scale": "Multiply each polynomial coefficient by the rational scalar.",
        "multiply-polynomial": "The scalar polynomial has the form coordinate dimension; multiply every coefficient with a shared work budget.",
        "exterior-derivative": "For each coefficient f of dx_I, sum partial_j(f)*dx_j wedge dx_I. The degree increases by one and d squared is zero, including mixed-degree forms.",
        "pullback": "For F:Q^m -> Q^n and a form on Q^n, substitute f(F) in coefficients and replace dx_i by dF_i, yielding a form on Q^m. Pullback is contravariant, preserves wedge and commutes with d; all substitutions and wedges share one work budget.",
        "interior": "The polynomial vector field maps the form coordinate space to itself. Use left insertion with the natural covector-vector pairing and one shared coefficient-product budget.",
        "lie-derivative": "The polynomial vector field maps the form coordinate space to itself. Use Cartan's formula L_X=i_X*d+d*i_X; both insertions share a work budget.",
        "hodge-star": "Use the standard oriented Euclidean coframe, preserving polynomial coefficients and taking signed complementary differential basis masks.",
        "grade-involution": "Multiply degree-k components by (-1)^k; this supplies the graded product rule even for mixed-degree forms.",
        "ambient-dimension": "Return the retained positive coordinate dimension, including for zero and scalar forms.",
        "basis-count": "Count occupied differential basis masks, not scalar polynomial monomials.",
        "coefficient-term-count": "Sum the nonzero monomial counts of all polynomial coefficients; the representation cap applies to this total.",
        "degrees": "Emit occupied differential degrees in increasing order; zero has no occupied degrees.",
        "terms": "Emit one wrapped form per occupied differential basis mask in increasing order, retaining its whole polynomial coefficient.",
        "coefficients": "Emit the nonzero polynomial coefficients in increasing differential-mask order, retaining duplicates.",
        "basis-masks": "Emit occupied masks in ascending order; bit i means dx_i and mask zero means the scalar basis.",
        "grade": "Keep the requested nonnegative differential degree; every degree above the coordinate dimension returns zero.",
        "evaluate": "The point dimension agrees; evaluate polynomial coefficients and identify the standard coordinate coframe with the registered Exterior(Q) basis, without claiming a general tangent/cotangent identification.",
        "equal": "Compare coordinate dimensions and all canonical polynomial coefficients, including for constants and zero.",
        "is-zero": "Zero is exactly empty canonical differential support.",
        "scalar-part": "Return the degree-zero polynomial coefficient, or zero in the same coordinate dimension.",
        "to-polynomial": "All positive-degree components vanish; return the scalar polynomial in the same coordinate dimension.",
        "from-polynomial": "Embed the scalar polynomial as a differential zero-form, retaining its input dimension.",
        "from-exterior": "The exterior dimension is positive; use the standard coordinate basis identification to create constant polynomial form coefficients.",
        "to-exterior": "Every coefficient is a constant polynomial; use the standard coordinate coframe identification with the registered exterior basis.",
        "from-vector-field": "Input and output dimensions agree; lower the polynomial vector field to a one-form with the standard Euclidean metric.",
        "to-vector-field": "Only degree-one components are present; raise coefficients to a square polynomial vector field with the standard Euclidean metric. Zero maps to the zero field.",
        "zero-like": "Return the zero form in the same coordinate dimension.",
        "one-like": "Return the constant scalar unit form in the same coordinate dimension.",
        "volume-like": "Return dx_0 wedge ... wedge dx_(n-1) with constant unit coefficient and positive coordinate orientation.",
        "basis": "Emit dx_0 through dx_(n-1) as wrapped one-forms in coordinate order.",
    },
    "RationalMultivariatePolynomialAlgebra": {
        "integrate-unit-cube": "Integrate over the real unit cube in all declared variables by summing coefficient/prod_i(exponent_i+1); return an exact rational.",
        "add": "Both polynomials retain the same input dimension; add coefficients and discard zeros.",
        "subtract": "Both polynomials retain the same input dimension; subtract coefficients and discard zeros.",
        "multiply": "Input dimensions agree. Multiply sparse monomials and combine equal exponent tuples within the expansion budget.",
        "negate": "Negate every coefficient and retain the declared input dimension.",
        "scale": "Multiply every coefficient by the rational scalar; zero retains its input dimension.",
        "variable-count": "Return the declared input dimension, including for constant and zero polynomials.",
        "degree": "Return total degree; the zero polynomial has degree -1, in Z rather than N.",
        "term-count": "Return the number of nonzero canonical monomial coefficients.",
        "is-zero": "Zero is exactly empty canonical support in the retained input dimension.",
        "equal": "Compare input dimensions and all canonical coefficients; constants in different input spaces remain distinct.",
        "evaluate": "The rational point has exactly one coordinate per declared variable; return the exact rational value.",
        "partial": "The zero-based variable index is smaller than the declared input dimension; differentiate in that coordinate.",
        "partials": "Emit one wrapped partial derivative per variable in coordinate order, retaining zero and repeated derivatives.",
        "directional": "The constant direction has the declared input dimension. Return the polynomial sum v_i*partial_i(f); the direction is not normalized.",
        "gradient-at": "The point has the declared input dimension; return ordered partial values in a wrapper of the second operand's Vec(Q) carrier.",
        "hessian-at": "The point has the declared input dimension; return the exact symmetric matrix of second partials, with rows and columns in variable order.",
        "laplacian": "Sum the unmixed second partials in standard Euclidean coordinates; this equals the trace of the Hessian at each point.",
        "primitive": "The variable index is in range. Integrate with respect to that variable, choosing the entire variable-independent polynomial to be zero.",
        "pow": "The exponent belongs to N; the zeroth power, including 0^0 in the polynomial ring, is the unit in the same input dimension.",
        "terms": "Emit the nonzero monomials with coefficients in ascending lexicographic exponent-tuple order; zero emits an empty list.",
        "coefficients": "Emit nonzero coefficients in ascending lexicographic exponent-tuple order, preserving repeated coefficients.",
        "zero-like": "Return the additive zero in the input polynomial's declared space.",
        "one-like": "Return the multiplicative unit in the input polynomial's declared space.",
        "from-univariate": "Transfer Q[x] to a polynomial with exactly one variable, preserving exact coefficients.",
        "to-univariate": "Exactly one variable must be declared, even for constants; preserve coefficients in Q[x].",
        "constant-part": "Return the coefficient of the all-zero exponent tuple, or zero if absent.",
        "to-rational": "All nonconstant coefficients vanish; forget the input dimension and return the rational constant.",
        "variables": "Emit the coordinate polynomials x_0 through x_(n-1) in variable order, in the same input space.",
    },
    "RationalPolynomialMapAlgebra": {
        "add": "Both input and output dimensions agree; add corresponding components.",
        "subtract": "Both input and output dimensions agree; subtract corresponding components.",
        "negate": "Negate every component, retaining input and output dimensions.",
        "scale": "Scale every component by the rational scalar, retaining both dimensions.",
        "compose": "Return F(G(x)), applying the right operand first; inner output dimension equals outer input dimension. All components share one substitution work budget.",
        "evaluate": "The point dimension equals the map input dimension; return all component values in the second operand's Vec(Q) carrier, with the map output dimension.",
        "partial": "The zero-based variable index is in the map's input space; differentiate each component in that variable.",
        "components": "Emit all wrapped component polynomials in output order, preserving zero and repeated components.",
        "component": "The zero-based index is in the map's output space; return that wrapped scalar polynomial.",
        "input-dimension": "Return the retained positive number of input variables.",
        "output-dimension": "Return the retained positive number of scalar components.",
        "jacobian-at": "The point has the input dimension. Matrix rows index output components and columns index input variables; this is the total derivative at the point.",
        "divergence": "Input and output dimensions agree; return the sum of component i differentiated in variable i, the Jacobian trace.",
        "curl": "Both dimensions are three. Return (partial_y F_z-partial_z F_y, partial_z F_x-partial_x F_z, partial_x F_y-partial_y F_x) in the standard right-handed orientation.",
        "from-polynomial": "Make a one-output map, retaining the polynomial input dimension.",
        "to-polynomial": "Exactly one output component is required; return that component with its input dimension.",
        "gradient": "Transfer a scalar polynomial to the ordered map of its partial derivatives; its Jacobian is the polynomial Hessian.",
        "identity-on-input": "Return the identity map on the input space, independent of the original output dimension.",
        "from-matrix": "Interpret the rational matrix as a linear column-vector map; input dimension is column count and output dimension is row count.",
        "linear-part": "Return the homogeneous degree-one coefficient matrix, equivalently the Jacobian at the origin; nonlinear terms are not preserved.",
        "constant-part": "Return the vector of constant coefficients, equivalently evaluation at the origin.",
        "equal": "Compare both declared dimensions and every ordered canonical scalar polynomial.",
        "substitute": "There is one inner map component per scalar polynomial variable; substitute simultaneously and return a wrapped polynomial on the inner input space.",
    },
    "RationalQuaternionAlgebra": {
        "multiply": "Hamilton product in operand order; i*j=k and j*i=-k. Multiplication is associative but noncommutative.",
        "divide-right": "The second quaternion is nonzero; return a*b^-1, the solution x to x*b=a.",
        "divide-left": "The second quaternion is nonzero; return b^-1*a, the solution x to b*x=a.",
        "conjugate": "Negate the three imaginary coefficients; conjugation reverses multiplication order.",
        "inverse": "The quaternion is nonzero; return its conjugate divided by the sum of squared rational components.",
        "norm-squared": "Return w*w+x*x+y*y+z*z as a nonnegative exact rational. Its square root is not generally rational and is not returned.",
        "real-part": "Return the coefficient of the scalar unit.",
        "imaginary-part": "Return the i,j,k coefficients as a three-dimensional Vec(Q) member, without requiring the real part to vanish.",
        "components": "Emit all four rational coefficients in scalar,i,j,k order, preserving zeros and duplicates.",
        "scale": "Multiply all coefficients by the rational scalar.",
        "equal": "Compare all four exact coefficients; scalar multiples generally differ as algebra elements.",
        "same-rotation": "Both quaternions are nonzero. They represent the same active rotation exactly when they differ by a nonzero rational scalar factor.",
        "embed-rational": "Embed q as (q,0,0,0), in the center of the quaternion algebra.",
        "to-rational": "All three imaginary coefficients vanish.",
        "embed-complex": "Embed the selected rational complex subfield Q(i) as (real,imaginary,0,0).",
        "to-complex": "The j and k coefficients vanish; return a member of the selected Q(i) subfield.",
        "from-vector": "The input vector has dimension three; embed it as a pure quaternion with zero real part.",
        "to-vector": "The real coefficient vanishes; return the three imaginary coordinates in Vec(Q).",
        "rotate": "The quaternion is nonzero and the vector has dimension three. Return the active right-handed column-vector rotation q*(0,v)*q^-1, wrapped in the second operand carrier. Unit normalization is unnecessary.",
        "to-rotation-matrix": "The quaternion is nonzero. Return its exact rational orthogonal 3 by 3 active rotation matrix with determinant one.",
        "from-rotation-matrix": "The matrix is exactly 3 by 3, orthogonal and of determinant one; no approximation or orthogonalization is applied. Return a rational projective quaternion with its first nonzero component equal to one, handling trace-minus-one half-turns separately.",
        "zero": "The additive zero quaternion.",
        "one": "The multiplicative unit quaternion.",
        "i": "The first imaginary basis generator, with i*i=-1.",
        "j": "The second imaginary basis generator, with j*j=-1.",
        "k": "The third imaginary basis generator, with k*k=-1 and i*j=k.",
    },
    "RationalExteriorAlgebra": {
        "add": "Both elements have the same ambient dimension; add coefficients and remove zero terms.",
        "subtract": "Both elements have the same ambient dimension; subtract coefficients and remove zero terms.",
        "wedge": "Both elements have the same ambient dimension. Repeated basis factors vanish; distinct factors are sorted with the permutation sign. The operation supports mixed grades and is subject to a sparse product work cap.",
        "scale": "Multiply every coefficient by the rational scalar, retaining ambient dimension even for zero.",
        "grade-involution": "Multiply each homogeneous grade k by (-1)^k.",
        "reverse": "Reverse wedge factor order, multiplying grade k by (-1)^(k*(k-1)/2); this is an algebra antiautomorphism.",
        "hodge-star": "Use the standard positive oriented orthonormal coordinate basis: e_I wedge star(e_I) is the volume element, and star squared on grade k is (-1)^(k*(n-k)).",
        "ambient-dimension": "Return the retained coordinate space dimension, including for zero and scalar elements.",
        "term-count": "Return the number of nonzero canonical basis coefficients.",
        "degrees": "Emit distinct occupied homogeneous degrees in ascending order; the zero element emits an empty list.",
        "terms": "Emit one wrapped nonzero monomial per basis mask in ascending mask order, with retained coefficient and ambient dimension.",
        "coefficients": "Emit nonzero rational coefficients in ascending basis-mask order, retaining repeated coefficients.",
        "basis-masks": "Emit occupied nonnegative basis masks in ascending order; bit i denotes e_i and mask zero denotes the scalar unit.",
        "grade": "The supplied degree is nonnegative. Retain only that degree; every degree above ambient dimension returns zero in the same ambient space.",
        "interior": "The vector dimension equals the exterior ambient dimension. Apply left insertion i_v, a degree-minus-one antiderivation, using the standard coordinate identification with the dual.",
        "dot": "The ambient dimensions agree. Pair identical increasing basis monomials as an orthonormal basis and distinct monomials as orthogonal.",
        "norm-squared": "Return the exact nonnegative sum of squared canonical coefficients, not a square root.",
        "equal": "Equality includes ambient dimension and all canonical nonzero coefficients; zeros in different dimensions are distinct.",
        "is-zero": "True exactly when the canonical coefficient map is empty.",
        "scalar-part": "Return the coefficient of the empty basis mask, or zero if it is absent.",
        "to-scalar": "All nonzero terms have degree zero; zero is accepted and maps to rational zero.",
        "to-vector": "All nonzero terms have degree one; zero maps to the zero vector of its retained ambient dimension.",
        "from-vector": "Embed a rational coordinate vector in grade one with the vector's ambient dimension; the empty vector gives the exterior zero in dimension zero.",
        "apply": "Matrix columns equal the exterior source dimension. The covariant induced map sends each basis generator to its matrix column and respects wedge products and scalars; the second-type wrapper has the matrix row count as its new ambient dimension.",
        "zero-in": "The natural-number input is the ambient dimension; construct its zero exterior element, subject to the representation dimension cap.",
        "one-in": "The natural-number input is the ambient dimension; construct the scalar wedge unit in that dimension, subject to the representation cap.",
        "volume-in": "The natural-number input is the ambient dimension; construct e_0 wedge ... wedge e_(n-1), with the empty wedge equal to one in dimension zero.",
    },
    "RationalTensorAlgebra": {
        "add": "Both tensors have exactly the same ordered shape; add coordinatewise.",
        "subtract": "Both tensors have exactly the same ordered shape; subtract coordinatewise.",
        "hadamard": "Both tensors have exactly the same ordered shape; multiply coordinatewise, retaining shape.",
        "tensor-product": "Concatenate the first shape and second shape, multiplying entries in row-major order. Order-zero scalar tensors are allowed; the result remains subject to materialization caps.",
        "scale": "Multiply every rational entry by the scalar, retaining the full shape including zero axes.",
        "order": "Return the number of axes, not tensor decomposition rank or matrix rank; scalar tensors have order zero.",
        "size": "Return the product of axis dimensions; any zero axis makes size zero, while scalar tensors have one entry.",
        "shape": "Emit axis dimensions in their stored order, retaining repetitions and zeros; scalar tensors emit an empty list.",
        "entries": "Emit exact coordinates in row-major order with the final axis varying fastest; zero-sized tensors emit no entries.",
        "norm-squared": "Return the sum of squared rational coordinates in the standard coordinate inner product, not a square root.",
        "dot": "Both tensors have exactly the same ordered shape; sum coordinatewise products in the standard coordinate inner product.",
        "equal": "Equality includes ordered shape and every coordinate; a scalar and a singleton-axis tensor are distinct.",
        "swap-axes": "Both zero-based axis indices must exist. Exchange their dimensions and coordinates; equal indices leave the tensor unchanged.",
        "contract": "The zero-based axis indices must be distinct, present and equal-sized. Sum over equal coordinates of these axes and retain other axes in order; contracting two zero-sized axes yields zeros in the remaining shape.",
        "from-scalar": "Embed the rational as an order-zero tensor with exactly one entry.",
        "to-scalar": "The tensor must have order zero; a singleton-axis tensor is not a scalar tensor.",
        "from-vector": "Embed a finite rational vector as an order-one tensor, including an empty vector as shape [0].",
        "to-vector": "The tensor must have order one; retain the axis length, including zero.",
        "from-matrix": "Embed the positive rectangular matrix as an order-two tensor with row-major coordinates.",
        "to-matrix": "The tensor must have order two and both dimensions positive, matching the existing matrix representation.",
        "zero-like": "Replace every coordinate with zero, retaining the exact ordered shape.",
        "one": "The order-zero scalar tensor one is the identity for tensor product, not a matrix identity of every shape.",
    },
    "RationalVectorFamily": {
        "add": "Both vectors have the same dimension, including dimension zero.",
        "subtract": "Both vectors have the same dimension.",
        "dot": "Both vectors have the same dimension; the empty dot product is zero.",
        "scale": "Multiply every entry by the rational scalar, retaining dimension.",
        "dimension": "Return the stored nonnegative vector dimension.",
        "entries": "Emit entries in coordinate order, retaining repeated values; an empty vector emits no entries.",
        "zero-like": "Return the zero vector in the input's dimension.",
        "from-fixed": "Embed the existing fixed-dimensional vector carrier into the family without changing coordinates.",
        "to-fixed": "The vector dimension must match the configured fixed-dimensional target carrier.",
        "empty": "The unique zero-dimensional vector, not a zero vector of every dimension.",
    },
    "RationalMatrixFamily": {
        "descend-operator": "First input F is surjective and second input X is square on its source. Requires FX ker(F)=0; constructs the unique induced operator and verifies barX F=FX.",
        "operator-descends": "Checks the exact kernel-invariance criterion for a square source endomorphism; descent construction additionally requires surjectivity onto the stated target.",
        "add": "Both matrices have identical row and column counts.",
        "subtract": "Both matrices have identical row and column counts.",
        "multiply": "The first matrix's column count equals the second matrix's row count; the result retains the outer dimensions.",
        "transpose": "Swap the positive row and column dimensions.",
        "apply": "Vector dimension equals matrix column count; the wrapped result vector has the matrix's row count.",
        "rref": "Exact Gauss-Jordan elimination returns reduced row-echelon form with the original positive shape.",
        "rank": "Return the exact rational matrix rank.",
        "nullity": "Return column count minus rank.",
        "pivot-columns": "Emit zero-based pivot columns in ascending order.",
        "nullspace-basis": "Emit one canonical kernel vector per free column, setting that free coordinate to one and the other free coordinates to zero; full column rank emits no vectors.",
        "row-space-basis": "Emit the nonzero rows of the reduced row-echelon form, in pivot order.",
        "column-space-basis": "Emit the original matrix's pivot columns, not the reduced matrix's columns.",
        "rows": "Emit all row vectors in order, retaining zero and repeated rows.",
        "columns": "Emit all column vectors in order, retaining zero and repeated columns.",
        "from-fixed": "Embed the configured square matrix carrier into the family.",
        "to-fixed": "Both dimensions must match the configured fixed square matrix carrier.",
        "zero-like": "Return the zero matrix of exactly the input shape.",
        "inverse": "The matrix must be square and nonsingular.",
        "determinant": "The matrix must be square; singular matrices have determinant zero.",
        "trace": "The matrix must be square.",
        "equal": "Equality includes both dimensions and every exact rational entry.",
        "pseudoinverse": "Return the unique rational Moore-Penrose inverse with transposed shape, satisfying A*A+*A=A, A+*A*A+=A+ and symmetry of A*A+ and A+*A. Defined for every positive shape and rank, including zero matrices.",
        "column-projector": "Return A*A+, the symmetric idempotent orthogonal projector onto the column space, of shape row-count by row-count.",
        "row-projector": "Return A+*A, the symmetric idempotent orthogonal projector onto the row space, of shape column-count by column-count.",
        "project-column": "Point dimension equals row count. Return its closest point in the column space under the standard Euclidean inner product, retaining the row dimension.",
        "least-squares-minimum-norm": "Right-hand side dimension equals row count. Return A+*b, the unique least-squares minimizer of smallest Euclidean norm; singular and inconsistent systems are accepted.",
        "least-squares-residual": "Right-hand side dimension equals row count. Return b minus its fitted value A*A+*b, perpendicular to every matrix column.",
        "least-squares-error": "Right-hand side dimension equals row count. Return the exact nonnegative sum of squared residual coordinates, not its square root.",
    },
    "RationalAffineSpaceAlgebra": {
        "solve": "Right-hand side dimension equals the positive matrix row count. Inconsistent systems return an empty affine set; consistent singular and rectangular systems return a particular solution plus canonical kernel directions.",
        "particular": "The affine set is nonempty; return its canonical solution with every free coordinate zero.",
        "directions": "The affine set is nonempty; emit a finite nullspace basis in ascending free-column order. A unique solution emits no directions.",
        "dimension": "The affine set is nonempty; return the number of independent free rational parameters.",
        "ambient-dimension": "Return the original positive number of unknowns, including for empty solution sets.",
        "is-empty": "Check whether the original rational linear system is inconsistent.",
        "is-unique": "True exactly for a nonempty zero-dimensional affine set.",
        "contains": "Compare the point against the canonical parametrization; empty sets or vectors of the wrong ambient dimension return false.",
        "at": "The affine set is nonempty and the parameter vector has one entry per free variable. Return particular plus the corresponding linear combination of directions, wrapped in Vec(Q).",
        "equal": "Compare canonical solution sets within the same ambient dimension, independently of the input equation presentation.",
        "least-squares": "Right-hand side dimension equals matrix row count. Return all minimizers of the squared Euclidean residual as the nonempty affine solution set of A^T*A*x=A^T*b, including rank-deficient and inconsistent original systems.",
        "closest-point": "The affine set is nonempty and the point has its ambient dimension. Return the unique closest point in the standard Euclidean inner product; points already in the set are unchanged.",
        "minimum-norm": "The affine set is nonempty. Return its unique point of smallest Euclidean norm, which need not equal the free-zero particular point.",
    },
    "FiniteCoconeAlgebra": {
        "diagram": "Return the retained finite diagram J->C.",
        "vertex": "Return the target vertex of all cocone legs; retain it even for an empty shape.",
        "leg": "The argument is an existing shape object j; return the arrow F(j)->vertex in the integer algebra.",
        "leg-map": "Transfer to a finite function from every shape object to the full target-category arrow set.",
        "legs": "Emit leg labels in ascending shape-object order, retaining duplicates.",
        "natural-transformation": "Return the checked transformation from the retained diagram to the constant diagram at its vertex.",
        "is-colimit": "Exactly one commuting arrow must leave this cocone for every cocone over the same diagram. Resource exhaustion raises IMPLEMENTATION_FAILURE, never false.",
        "equal": "Equality includes the labelled diagram, all legs and the vertex even for an empty shape.",
        "descend": "The first cocone must satisfy the entire colimit property; the second has exactly the same diagram. Return the unique arrow from the first vertex to the second.",
        "mediators": "Both cocones have exactly the same diagram; emit all commuting arrows from the first vertex to the second in ascending label order, possibly none or several.",
        "reindex": "The functor targets the diagram shape; pull back the legs along its object map. The colimit property need not be preserved.",
        "map": "The functor starts at the diagram target category; map the vertex and legs. The colimit property need not be preserved.",
        "colimit": "Search the opposite diagram for a limit and return its dual cocone, choosing least vertex then lexicographically least leg labels. Exhaustion differs from mathematical nonexistence.",
        "cocones-at": "The integer is an existing target-category object; emit all cocones at it in lexicographic leg order. Exhaustion never returns a truncated list.",
        "from-transformation": "The transformation must end at the constant diagram on the explicit vertex; its source becomes the cocone diagram.",
        "opposite": "Return a cone over the opposite diagram, reversing all category arrows while retaining labels.",
        "opposite-cone": "Convert a cone to a cocone over its opposite diagram; this conversion is registered on the cone carrier.",
    },
    "FiniteConeAlgebra": {
        "diagram": "Return the retained finite functor J->C.",
        "vertex": "Return the cone vertex object label in C, retained even for an empty shape J.",
        "leg": "The argument must be an object of J; return its leg arrow label wrapped in the integer algebra.",
        "leg-map": "Transfer to a finite function from all shape objects to the entire target-category arrow set.",
        "legs": "Emit leg arrow labels in ascending shape-object order, retaining duplicate labels.",
        "natural-transformation": "Return the checked natural transformation from the constant diagram at the vertex to the retained diagram.",
        "is-limit": "Every cone over this exact diagram must have exactly one commuting mediator into this cone. Search exhaustion raises IMPLEMENTATION_FAILURE, never false.",
        "equal": "Equality includes the labelled diagram, vertex and every leg, including the vertex for empty shapes.",
        "lift": "The first operand must be a limit cone for the entire diagram; the second has the same exact diagram. Return its unique commuting arrow into the first vertex.",
        "mediators": "Both cones have the same exact diagram; emit all commuting arrows from the second vertex to the first in ascending arrow-label order, possibly none or several.",
        "reindex": "The additional functor targets the diagram shape. Pull the legs back along its object map; the limit property need not be preserved.",
        "map": "The additional functor starts at the target category. Map the vertex and legs; the limit property need not be preserved.",
        "limit": "Find a cone with exactly one mediator from every cone. Select least vertex then lexicographically least legs; nonexistence is OPERATION_UNDEFINED only after complete bounded search.",
        "cones-at": "The argument is an existing target-category object; enumerate every commuting cone there in lexicographic leg order. A valid empty list differs from exhausted search.",
        "from-transformation": "The source functor must be constant at the explicit vertex; the target functor becomes the cone diagram.",
    },
    "FiniteAdjunctionAlgebra": {
        "compose": "Compose the left functors with the right operand first and the right functors in reverse order; labelled middle categories must agree. Retain and combine the supplied witnesses.",
        "opposite": "Swap adjoint roles and reverse categories: L adjoint to R becomes R.op adjoint to L.op. The opposite counit is the new unit.",
        "source": "Return the source category of the left adjoint.",
        "target": "Return the target category of the left adjoint.",
        "left": "Return the retained left adjoint L:C->D.",
        "right": "Return the retained right adjoint R:D->C.",
        "unit": "Return the checked natural transformation Id_C -> R.L; it need not be invertible.",
        "counit": "Return the checked natural transformation L.R -> Id_D; it need not be invertible.",
        "is-equivalence": "Both retained unit and counit must be natural isomorphisms.",
        "to-equivalence": "Both retained unit and counit must be invertible; preserve all chosen functor and witness data.",
        "equal": "Equality includes both labelled functors and the chosen unit and counit.",
        "identity-on": "Construct identity functors and identity witnesses on the supplied finite category.",
        "from-equivalence": "Retain the equivalence's forward/backward functors and its unit and counit as an adjunction.",
        "from-left": "A right adjoint must exist: at every target object d choose the least pair (c,epsilon:L(c)->d) inducing bijections on all relevant hom sets; construct and validate the adjoint and both witnesses.",
        "from-right": "A left adjoint must exist; construct it by the dual universal-arrow search on opposite categories.",
        "transpose": "Input pair (c,h) supplies c in C and h:L(c)->d in D; return eta_c followed by R(h). The explicit c removes ambiguity when L identifies objects.",
        "untranspose": "Input pair (d,k) supplies d in D and k:c->R(d) in C; return L(k) followed by epsilon_d. The explicit d removes ambiguity when R identifies objects.",
        "hom-map": "Input pair (c,d) contains existing objects. Return the finite bijection Hom_D(L(c),d) -> Hom_C(c,R(d)), including an empty bijection when both hom sets are empty.",
    },
    "FiniteEquivalenceAlgebra": {
        "compose": "Apply the right operand first; labelled middle categories must agree. Compose the supplied quasi-inverses and witnesses without choosing new representatives.",
        "inverse": "Every validated equivalence can be reversed by swapping the functors and using the inverse counit and inverse unit as witnesses.",
        "opposite": "Reverse both categories and invert the opposite unit and counit to retain their required directions.",
        "source": "Return the source category of the forward functor.",
        "target": "Return the target category of the forward functor.",
        "forward": "Return the chosen forward functor.",
        "backward": "Return the chosen quasi-inverse functor, which need not be a strict inverse.",
        "unit": "Return the checked natural isomorphism Id_C -> G.F.",
        "counit": "Return the checked natural isomorphism F.G -> Id_D.",
        "equal": "Equality includes both functors and both chosen natural isomorphisms; equivalent categories alone do not determine equal witnesses.",
        "identity-on": "Construct the identity functor with identity unit and counit on the supplied category.",
        "from-functor": "The functor must be full, faithful and essentially surjective. Choose representatives deterministically, preferring exact image objects, then construct and validate both triangle identities.",
    },
    "FiniteNaturalTransformationAlgebra": {
        "compose": "Vertical composition beta.compose(alpha) applies alpha then beta; their middle functors must be equal.",
        "inverse": "Every component must be an isomorphism in the codomain category; return the reversed natural transformation.",
        "opposite": "Reverse both categories and the transformation direction: alpha:F=>G becomes alpha.op:G.op=>F.op.",
        "source": "Return the source functor, including both of its labelled categories and maps.",
        "target": "Return the target functor, including both of its labelled categories and maps.",
        "component": "The argument is an object of the common source category; return the component's codomain arrow label.",
        "is-isomorphism": "Check whether every component arrow is invertible; the empty transformation satisfies this vacuously.",
        "component-map": "Transfer to a finite integer function from source objects to the entire codomain arrow set.",
        "components": "Emit component arrow labels in ascending source-object order, preserving duplicates.",
        "component-fiber": "The codomain arrow label exists; emit source objects having that component in ascending order, possibly none.",
        "equal": "Equality includes both parallel functors and every component.",
        "identity-on": "Each component is the identity at the supplied functor's image object.",
        "precompose": "The additional functor targets the common source category; pull components back along its object map.",
        "postcompose": "The additional functor starts at the common codomain category; map components through its arrow map.",
        "horizontal": "For alpha:F=>G and beta:H=>K on adjacent categories, return H.F=>K.G with component H(alpha_x) followed by beta_(Gx).",
    },
    "FiniteFunctorAlgebra": {
        "constant-at": "The integer is an existing target object, even for an empty shape. Send every shape object to it and every arrow to its identity.",
        "empty-diagram": "Construct the unique functor from the empty category into the supplied category; retain that target category.",
        "compose": "F.compose(G) is F(G(-)); G.target and F.source must be equal labelled category tables.",
        "inverse": "Strict inverse requires bijections on both objects and arrows; an equivalence alone is insufficient.",
        "map-object": "The argument must be an object label in the source category.",
        "map-arrow": "The argument must be an arrow label in the source category.",
        "is-faithful": "Check injectivity separately on each source hom set, not on all arrow labels together.",
        "is-full": "For each source object pair, the induced map onto the corresponding target hom set is surjective.",
        "is-essentially-surjective": "Every target object is isomorphic to an image object; equality with an image is not required.",
        "is-equivalence": "Check fullness, faithfulness and essential surjectivity; no quasi-inverse witness is constructed.",
        "is-isomorphism": "Check bijectivity of the object and arrow maps for a strict category isomorphism.",
        "object-map": "Transfer the stored object map into a finite function with the complete source and target object sets.",
        "arrow-map": "Transfer the stored arrow map into a finite function with the complete source and target arrow sets.",
        "object-images": "Emit mapped objects in ascending source-label order, preserving duplicates.",
        "arrow-images": "Emit mapped arrows in ascending source-label order, preserving duplicates.",
        "object-fiber": "The target object label exists; emit all its source preimages in ascending order, possibly none.",
        "arrow-fiber": "The target arrow label exists; emit all its source preimages in ascending order, possibly none.",
        "identity-on": "Construct the identity functor on the supplied finite category.",
        "from-discrete-map": "Create discrete source and target categories from the finite function's domain and codomain.",
        "opposite": "Reverse both categories while retaining the same object and arrow maps.",
        "equal": "Compare complete labelled source/target categories and both maps; natural isomorphism is not equality.",
    },
    "FiniteCategoryAlgebra": {
        "compose": "The pair (f,g) is in path order: first f, then g; both arrows exist and target(f)=source(g).",
        "source": "The argument is an existing arrow label; return its source object label.",
        "target": "The argument is an existing arrow label; return its target object label.",
        "identity": "The argument is an existing object label; return its designated identity arrow label.",
        "hom": "Both object labels exist; emit all arrows between them in ascending label order, possibly none.",
        "inverse-of": "The arrow label exists; emit its unique two-sided inverse if it is an isomorphism, otherwise an empty list.",
        "is-isomorphism": "The arrow label exists; a two-sided inverse must satisfy both identity equations.",
        "endomorphisms": "The object label exists; emit all arrows from that object to itself.",
        "equal": "Compare labelled objects, arrows, identities and composition exactly; this does not decide categorical equivalence.",
        "from-preorder": "The finite relation is reflexive on its support and transitive; arrows are lexicographically ordered pairs labelled from zero.",
        "underlying-relation": "A pair of objects is related exactly when a morphism exists; parallel arrows collapse to one pair.",
        "initial-objects": "Emit each object with exactly one morphism to every object, including itself.",
        "terminal-objects": "Emit each object with exactly one morphism from every object, including itself.",
        "discrete-on": "Each supplied object label is also its sole identity arrow label; there are no other arrows.",
        "opposite": "Reverse every arrow and composition order, preserving labels and identities.",
    },
    "FiniteIntegerFunctionAlgebra": {
        "compose": "Composition is f(g(x)); declared middle finite sets and actual Algebra instances must match exactly.",
        "inverse": "The function must be a bijection onto its entire declared finite codomain.",
        "apply": "The point must belong to the function's declared finite domain.",
        "image": "The input set must be a subset of the declared finite domain.",
        "preimage": "The input set must be a subset of the declared finite codomain.",
        "restrict": "The input is a subset of the domain; restriction retains the original declared codomain.",
        "values": "Emit one image per domain member in domain iteration order, preserving repeated values.",
        "preimage-of": "The point belongs to the declared codomain; emit its fiber in domain order, possibly empty.",
        "equal": "Equality includes source/target Algebra identity, declared domain and codomain, and every mapped value.",
        "identity-on": "Construct identity on the supplied finite integer set, with that set also as codomain.",
        "from-relation": "The relation assigns exactly one value to each declared domain member and no others; every value belongs to the declared codomain.",
        "graph": "Return the finite relation of mapped pairs; the graph does not retain unused codomain members.",
    },
    "ResidueRing": {
        "divide": "The divisor must be a unit: gcd(divisor,modulus)=1; nonzero alone is insufficient.",
        "inverse": "The residue must be a unit: gcd(value,modulus)=1.",
        "power": "Nonnegative integer powers are total, with 0^0=1; negative powers require a unit base.",
        "solve-multiply": "Emit all x satisfying a*x=b in increasing canonical representative order; no solution gives an empty list.",
        "is-zero-divisor": "A zero divisor is nonzero and not a unit in this finite residue ring; zero itself is excluded.",
        "lift": "Return the unique integer representative between zero inclusive and the modulus exclusive.",
        "reduce": "Reduce any integer modulo this ring's fixed modulus.",
        "elements": "Emit all residue classes in increasing canonical representative order, within the resource cap.",
    },
    "RationalPolynomialRing": {
        "rational-roots": "The polynomial is nonzero. Emit all distinct rational roots in increasing order; irrational and nonreal roots are excluded. Constants emit an empty list; search exhaustion raises IMPLEMENTATION_FAILURE, never a partial list.",
        "root-multiplicity": "The polynomial is nonzero. Return the order of its zero at the rational argument, or zero for a nonroot. The zero polynomial has no finite root multiplicity.",
        "quotient": "The divisor is nonzero; return the Euclidean polynomial quotient over Q.",
        "remainder": "The divisor is nonzero; the Euclidean remainder has smaller degree than the divisor.",
        "quotient-remainder": "The divisor is nonzero; emit quotient then remainder with a = b*q + r and deg(r) < deg(b).",
        "divide-exact": "The divisor is nonzero and the polynomial remainder must be zero.",
        "gcd": "The gcd is monic; gcd(0,0) is defined as zero.",
        "monic": "The polynomial must be nonzero.",
        "compose": "Substitute the second polynomial into the first: f(g(x)).",
    },
    "RationalFunctionField": {
        "compose": "Formal f(g(x)); undefined if substitution makes the reduced denominator identically zero.",
        "evaluate": "The reduced denominator must be nonzero at the rational evaluation point.",
        "inverse": "The rational function must be nonzero.",
    },
    "SymmetricGroup": {
        "compose": "Composition is p(q(i)); the right operand acts first, and degrees must match.",
        "inverse": "Every permutation has an inverse in the same fixed-degree group.",
        "apply": "The natural-number point must be less than the permutation degree.",
        "orbit": "The point is less than the degree; emit its finite cycle beginning at that point, without repeating the endpoint.",
        "power": "The exponent is any BigInteger, including negative values; cycle lengths determine the result.",
        "cycles": "Emit nontrivial disjoint cycle permutations on the same full carrier; identity emits an empty list.",
        "elements": "Enumerate the entire fixed-degree group in lexicographic image order, within the explicit resource cap.",
    },
}

SPECTRAL_CONDITIONS = {
    "characteristic-polynomial": "The matrix is square. Return the monic polynomial det(x*I-A) over Q, including repeated factors; it annihilates A by Cayley-Hamilton.",
    "minimal-polynomial": "The matrix is square. Return the monic annihilating polynomial of least degree. It divides the characteristic polynomial; repeated Jordan factors are retained.",
    "evaluate-polynomial": "The matrix is square. Substitute A in the rational polynomial with constants interpreted as scalar identity matrices; return the first matrix carrier's wrapper.",
    "evaluate-at-matrix": "The second operand is square. Substitute that matrix in the first polynomial, using scalar identity matrices for constants; return the second matrix carrier's IAlgebraItem wrapper.",
    "rational-eigenvalues": "The matrix is square. Emit all distinct rational eigenvalues in increasing order, without multiplicities. This can be empty even when nonrational eigenvalues exist; resource exhaustion never emits an incomplete list.",
    "eigenspace-basis": "The matrix is square. Emit a rational basis of ker(A-lambda*I) in ascending free-column order. A non-eigenvalue emits an empty list; this is a basis, not enumeration of all eigenvectors.",
    "generalized-eigenspace-basis": "The matrix is square of dimension n. Emit a basis of ker((A-lambda*I)^n) in ascending free-column order. This is the full generalized eigenspace, not a Jordan chain; a non-eigenvalue emits an empty list.",
    "eigenvalue-multiplicity": "The matrix is square. Return the algebraic multiplicity of the rational argument in det(x*I-A), including zero for a non-eigenvalue; this need not equal the ordinary eigenspace dimension.",
    "is-diagonalizable-over-q": "The matrix is square. Return whether it has a full eigenbasis over Q. Irrational-only or defective spectra return false; resource exhaustion is IMPLEMENTATION_FAILURE, never false.",
    "diagonalize-over-q": "The matrix is square and has a full rational eigenbasis. Emit exactly [P,D], with P invertible, D diagonal in ascending eigenvalue order and A*P=P*D. P's columns are canonical free-coordinate eigenvectors, without Euclidean normalization.",
    "pow": "The matrix is square and the exponent is nonnegative. Compute the exact matrix power, including A^0=I for singular and zero matrices; exponent and arithmetic limits are implementation failures.",
}
for _matrix_owner in ("RationalMatrixAlgebra", "RationalMatrixFamily"):
    OWNER_CONDITIONS.setdefault(_matrix_owner, {}).update(SPECTRAL_CONDITIONS)
OWNER_CONDITIONS["RationalMatrixFamily"]["companion"] = "The polynomial has positive degree n. Return the n by n column companion matrix with subdiagonal ones and last column minus the lower coefficients divided by the leading coefficient; both characteristic and minimal polynomials equal its monic normalization."

BOOLEAN_TRANSITION_OWNERS = (
    "BooleanAlgebra", "NaturalSemiring", "IntegerRing", "RationalField", "RationalComplexField",
    "RationalImaginaryAlgebra", "RationalOctonionAlgebra", "RationalDixonZ2Algebra", "RationalTwistedHahnMalcevNeumannAlgebra", "RationalTwistedLatticeAlgebraFamily", "RationalCyclotomicAlgebra", "RationalQuaternionAlgebra", "RationalPolynomialRing", "RationalFunctionField", "RationalTensorAlgebra",
    "RationalMatrixAlgebra", "ResidueRing", "PrimeField",
)
BOOLEAN_SCALAR_DOMAINS = ("N", "Z", "Q", "Q(i)", "iQ", "H(Q)", "O(Q)", "DixonZ2(Q)", "HMN(H(Q);Z,sigma,1)", "HMN(H(Q);Z^N,sigma,tau)", "Q(zeta_12)", "Q[x]", "Q(x)", "Tensor(Q)", "Mat2(Q)", "Z/6Z", "Z/5Z")
BOOLEAN_DECODER_CONDITION = "Defined exactly for the distinguished values 0 and 1; every other carrier value raises OPERATION_UNDEFINED rather than using truthiness."
for _owner in BOOLEAN_TRANSITION_OWNERS[1:]:
    OWNER_CONDITIONS.setdefault(_owner, {})["to-boolean"] = BOOLEAN_DECODER_CONDITION
OWNER_CONDITIONS.setdefault("BooleanAlgebra", {}).update({
    "nand": "Boolean Sheffer stroke: return not(a and b).",
    "nor": "Boolean Peirce arrow: return not(a or b).",
    "equivalent": "Return true exactly when both Boolean operands have the same value.",
    "difference": "Return a and not b, the Boolean relative complement of b in a.",
    "less-or-equal": "Return the Boolean lattice order a implies b.",
    "greater-or-equal": "Return the Boolean lattice order b implies a.",
})
for _name in ("to-natural", "to-integer", "to-rational", "to-complex", "to-imaginary", "to-quaternion", "to-octonion", "to-dixon-z2", "to-hmn", "to-polynomial",
              "to-rational-function", "to-tensor", "to-matrix", "to-residue-6", "to-prime-5", "to-cyclotomic", "to-twisted-lattice"):
    OWNER_CONDITIONS.setdefault("BooleanAlgebra", {})[_name] = "Encode false as the carrier's exact zero and true as its exact one; this is a 0/1 encoding, not a claim of ordinary additive-homomorphism preservation."
OWNER_CONDITIONS["BooleanAlgebra"]["to-imaginary"] = "Encode false as 0*i and true as the designated generator i. The pure-imaginary carrier has no multiplicative unit, so this is a distinguished Boolean encoding rather than a 0/1 field embedding."
OWNER_CONDITIONS["BooleanAlgebra"]["to-octonion"] = "Encode false and true as the rational octonion zero and multiplicative identity, respectively; reverse decoding accepts only those two values."
OWNER_CONDITIONS["RationalImaginaryAlgebra"] = {
    "multiply": "Return -(a*b) in Q for (a*i)*(b*i); pure imaginary values are not closed under ordinary multiplication.",
    "divide": "The second imaginary coefficient must be nonzero; return a/b in Q for (a*i)/(b*i).",
    "norm-squared": "Return a^2 in Q for a*i.",
    "square": "Return -a^2 in Q for (a*i)^2.",
    "coefficient": "Return the exact rational coefficient a of a*i.",
    "scale": "Multiply the pure-imaginary coefficient by the rational second operand and return the first iQ wrapper.",
    "scale-left": "Multiply the rational first operand by the pure-imaginary second operand and return the actual second iQ wrapper through ILeftProjectionOperation.",
    "from-rational": "Embed a rational a as a*i in iQ; this is an additive coordinate embedding, not a multiplicative homomorphism.",
    "to-complex": "Embed a*i as the exact complex value 0+a*i.",
    "from-complex": "The complex input must have zero real coordinate; retain its imaginary coordinate.",
    "to-quaternion": "Embed a*i as the selected quaternion i-axis value (0,a,0,0).",
    "from-quaternion": "The quaternion input must have zero real, j and k coordinates; retain its i coordinate.",
}
OWNER_CONDITIONS["RationalOctonionAlgebra"] = {
    "multiply": "Use (a,b)(c,d)=(ac-conj(d)b, da+b conj(c)) in H(Q) pairs; preserve operand order because the product is noncommutative and nonassociative.",
    "divide-right": "The divisor is nonzero; return x*inverse(y), the solution z to z*y=x under the octonion inverse property.",
    "divide-left": "The divisor is nonzero; return inverse(y)*x, the solution z to y*z=x under the octonion inverse property.",
    "inverse": "Zero has no inverse; return conjugate(x)/norm-squared(x) for nonzero x.",
    "norm-squared": "Return the sum of all eight rational coordinate squares; the norm is multiplicative.",
    "to-rational": "All seven imaginary coordinates must vanish; return the real coordinate.",
    "to-boolean": "Defined only on octonion zero and one; all other octonions raise OPERATION_UNDEFINED.",
    "imaginary-part": "Return the seven coordinates after the real coordinate as the actual Vec(Q) wrapper.",
    "to-vector": "The real coordinate must vanish; return the seven imaginary coordinates as Vec(Q).",
    "from-vector": "The vector must have dimension seven; insert its coordinates after a zero real coordinate.",
    "scale": "Scale all eight rational coordinates by the rational second operand and return the first O(Q) wrapper.",
    "embed-rational": "Embed a rational on the real scalar axis.",
    "embed-complex": "Embed Q(i) in the declared first complex coordinate plane.",
    "to-complex": "Coordinates j,k,l,il,jl,kl must vanish; retain the real and i coordinates.",
    "embed-imaginary": "Embed iQ on the selected octonion i axis.",
    "to-imaginary": "Only the selected i axis may be nonzero and the real coordinate must vanish.",
    "embed-quaternion": "Embed H(Q) on the first four coordinates, retaining its chosen i,j,k basis.",
    "to-quaternion": "Coordinates l,il,jl,kl must vanish; return the first four coordinates in the actual H(Q) wrapper.",
    "left-multiplication-matrix": "Return the 8 by 8 rational matrix whose columns are x times each declared basis element.",
    "from-left-multiplication-matrix": "Require an 8 by 8 matrix equal to the full left-regular representation of the octonion decoded from its first column.",
}
OWNER_CONDITIONS["RationalDixonZ2Algebra"] = {
    "multiply": "For a+b*u and c+d*u, return (ac+b*alpha(d))+(ad+b*alpha(c))*u with ordered octonion products and u*a=alpha(a)*u.",
    "grading-involution": "Apply alpha to each octonion tensor coordinate in both group blocks; alpha fixes 1,i,j,k and negates l,il,jl,kl.",
    "even-part": "Project to the identity-group coefficient block a in a+b*u.",
    "odd-part": "Project to the u-group coefficient block b*u in a+b*u.",
    "to-boolean": "Defined only for the additive zero and multiplicative identity; all other crossed-product elements raise OPERATION_UNDEFINED.",
    "embed-rational": "Embed Q as real multiples of 1 tensor 1 tensor 1 in the even group block.",
    "to-rational": "All coordinates except the real scalar slot in the even block must vanish.",
    "embed-complex": "Embed Q(i) in the scalar and complex-i coefficients of the even block.",
    "to-complex": "All tensor and odd-group coordinates must vanish; retain the scalar Q(i) coordinate.",
    "embed-imaginary": "Embed coefficient*i into the complex scalar slot in the even group block.",
    "to-imaginary": "The element must lie in the selected pure-imaginary scalar axis of Q(i).",
    "embed-quaternion": "Embed H(Q) on the quaternion factor with octonion identity and even group degree.",
    "to-quaternion": "Require rational coefficients, octonion identity in the tensor factor, and a zero odd group block.",
    "embed-octonion": "Embed O(Q) on the octonion factor with quaternion identity, real complex coefficients and even group degree.",
    "to-octonion": "Require rational coefficients, quaternion identity in the tensor factor and a zero odd group block.",
    "components": "Return all 64 exact Q(i) coordinates in order: 32 even-group tensor-basis entries followed by 32 odd-group entries.",
    "to-vector": "Return [real(c0),imag(c0),...,real(c63),imag(c63)] as a rational vector of dimension 128.",
    "from-vector": "Require a rational vector of dimension 128 and reconstruct the 64 ordered complex coordinates.",
    "left-multiplication-matrix": "Return the 128 by 128 rational matrix with columns x*b_j for the declared rational-coordinate basis; it is a faithful linear regular representation but need not preserve multiplication because the algebra is nonassociative.",
    "from-left-multiplication-matrix": "Require a 128 by 128 rational matrix equal to left multiplication by the Dixon element decoded from its first column.",
}
OWNER_CONDITIONS["RationalTwistedHahnMalcevNeumannAlgebra"] = {
    "multiply": "Use the associative Hamilton product over central Q(t), equivalent under X=i*t to X*q=Ad(i)(q)*X with tau(m,n)=1.",
    "inverse": "Zero is undefined; for nonzero q(t), use quaternion conjugate divided by a nonzero reduced norm in Q(t).",
    "sigma": "Apply Ad(i) coefficientwise: fix real and i coordinates and negate j and k; central t is fixed.",
    "group-basis": "Return X^n for the supplied integer n, with X=i*t and valuation n; the finite rational-function representation bounds explicit exponent storage.",
    "group-valuation": "Return the least Z exponent in the induced formal Laurent expansion at t=0; zero has no valuation.",
    "leading-coefficient": "Return the coefficient in K=H(Q) at the least group exponent, translating t^m to (-i)^m X^m; zero has no leading coefficient.",
    "to-boolean": "Defined only for the zero and identity series.",
    "embed-rational": "Embed Q as a constant central scalar series.",
    "to-rational": "Require a t-independent real scalar quaternion; all other coordinates and powers must vanish.",
    "embed-polynomial": "Embed Q[t] into the central rational-function subfield, using t=i^-1*X.",
    "to-polynomial": "Require a central scalar polynomial with denominator one and no quaternionic or nonconstant group-generator component.",
    "embed-rational-function": "Embed Q(t) centrally, where t=i^-1*X is the central parameter associated to the twisted group generator.",
    "to-rational-function": "Require zero i,j,k quaternion coordinates; return the exact central Q(t) function.",
    "embed-complex": "Embed Q(i) into the constant quaternion subalgebra generated by Hamilton's i.",
    "to-complex": "Require a constant quaternion on the real/i plane.",
    "embed-imaginary": "Embed a*i as the constant Hamilton i-axis quaternion.",
    "to-imaginary": "Require a constant quaternion on the pure i-axis.",
    "embed-quaternion": "Embed H(Q) as constant coefficients in the twisted series division ring.",
    "to-quaternion": "Require all four Q(t) coordinates to be constant rational functions.",
    "embed-octonion": "Partial transfer: the octonion must lie in the selected associative H(Q) subalgebra.",
    "to-octonion": "Embed a constant H(Q) coefficient into the canonical quaternion subalgebra of O(Q).",
    "embed-dixon-z2": "Partial transfer through DixonZ2.toQuaternion; only its selected associative H(Q) slice maps because the full algebra is nonassociative.",
    "to-dixon-z2": "Require a constant H(Q) coefficient and embed it in the selected quaternion slice of DixonZ2(Q); this is not an inverse on the full Dixon algebra.",
    "norm-squared": "Return the reduced quaternion norm a^2+b^2+c^2+d^2 in central Q(t).",
}
OWNER_CONDITIONS["RationalCyclotomicAlgebra"] = {
    "multiply": "Multiply exactly and reduce modulo the irreducible cyclotomic polynomial Phi_12.",
    "inverse": "The value is nonzero; compute a polynomial Bezout inverse modulo Phi_12.",
    "to-rational": "The unique reduced representative is constant.",
    "to-complex": "The unique reduced representative lies in span_Q(1,zeta_12^3), the selected Q(i) subfield.",
    "embed-complex": "Embed a+b*i as a+b*zeta_12^3.",
    "to-boolean": "The value is exactly zero or one.",
}
OWNER_CONDITIONS["RationalTwistedLatticeAlgebraFamily"] = {
    "multiply": "Use (q X^g)(r X^h)=q sigma_g(r) tau(g,h) X^(g+h), with sigma_g=Ad(i)^(g_1) and tau(g,h)=(-1)^(g_1*h_2).",
    "dark-matter-endomorphism": "Send each support exponent (g_0,g_1,g_2) to (2g_0,g_1,g_2); sigma and tau are invariant under this map, making it an algebra endomorphism with non-surjective image.",
    "has-dark-matter-residue": "Return true exactly when some support exponent has odd first coordinate.",
    "to-quaternion": "The finite support is empty or supported only at the identity exponent.",
    "to-boolean": "Only the identity-supported quaternion zero or one is accepted.",
}
OWNER_CONDITIONS["RationalDixonZ2Algebra"].update({
    "commutator": "Return xy-yx in the declared nonassociative crossed product.",
    "idempotent": "Check x*x=x exactly; this does not assert primitiveness or a minimal left ideal.",
    "witt-element": "Return i_C tensor l, whose square is one in the declared model.",
    "witt-idempotent-plus": "Return (1+i_C*l)/2; verify its idempotence in the native product.",
    "witt-idempotent-minus": "Return (1-i_C*l)/2; verify its idempotence in the native product.",
})
OWNER_CONDITIONS["RationalOctonionAlgebra"]["su3-stabilizer-derivations"] = "Return eight exact, linearly independent inner derivations of O(Q) that annihilate the selected imaginary unit l; this is the rational su(3)-type stabilizer at the octonion-factor level, not a claim that these lift to derivations of the full Dixon crossed product."
OWNER_CONDITIONS["RationalQuaternionAlgebra"]["su2-adjoint-generators"] = "Return the three exact adjoint commutator matrices for i,j,k on H(Q)."


def record(identifier, owner, concept, paths, operation=None):
    carrier, scope = OWNERS[owner]
    if owner in BOOLEAN_TRANSITION_OWNERS and owner != "BooleanAlgebra":
        paths = paths + ["groupimp/src/main/java/algebra/concrete/BooleanAlgebra.java"]
    if owner == "IntegralConeMapSpaceAlgebra":
        paths += ["groupimp/src/main/java/mathematics/topology/" + name + ".java" for name in
                  ("IntegralConeMapSpace", "IntegralChainConeMap", "IntegralChainMappingCone", "SimplicialChainMap", "SimplicialChainHomotopy", "IntegralHomology")]
        paths += ["groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java", "groupimp/src/main/java/mathematics/structures/PresentedAbelianGroup.java", "groupimp/src/main/java/mathematics/structures/AbelianGroupElement.java"]

    if owner == "IntegralConeEquivalenceAlgebra":
        paths += ["groupimp/src/main/java/mathematics/topology/" + name + ".java" for name in
                  ("IntegralConeEquivalence", "IntegralConeHomotopy", "IntegralChainConeMap", "IntegralChainMappingCone", "IntegralConeChain", "IntegralConeCochain", "SimplicialChainMap", "SimplicialChainHomotopy", "IntegralHomology")]
        paths += ["groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java", "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java"]
    if owner == "IntegralConeHomotopyAlgebra":
        paths += ["groupimp/src/main/java/mathematics/topology/" + name + ".java" for name in
                  ("IntegralConeHomotopy", "IntegralChainConeMap", "IntegralChainMappingCone", "IntegralConeChain", "IntegralConeCochain", "SimplicialChainMap", "SimplicialChainHomotopy", "IntegralHomology")]
        paths += ["groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java", "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java"]
    if owner in ("IntegralConeChainAlgebra", "IntegralConeCochainAlgebra"):
        paths = paths + ["groupimp/src/main/java/mathematics/topology/" + name + ".java" for name in
                         ("IntegralConeChain", "IntegralConeCochain", "IntegralChainMappingCone", "IntegralHomology", "RelativeSimplicialChain", "RelativeSimplicialCochain")]
        paths += ["groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java", "groupimp/src/main/java/mathematics/structures/AbelianGroupElement.java"]
    if owner == "IntegralChainConeMapAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/" + name + ".java" for name in
                         ("IntegralChainConeMap", "IntegralChainMappingCone", "SimplicialChainMap", "SimplicialChainHomotopy", "IntegralHomology", "RelativeSimplicialComplex")]
        paths += ["groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java", "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "IntegralChainMappingConeAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/IntegralChainMappingCone.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/PresentedAbelianGroup.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialChainEquivalenceAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialChainEquivalence.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopyEquivalence.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopyPath.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopy.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCollapse.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCollapseSequence.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialSubdivision.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialSubdivisionChains.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMap.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainHomotopy.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainInverseSolver.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMapClass.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMapSpace.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialChainMapClassAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialChainMapClass.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMapSpace.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMap.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupElement.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialChainMapSpaceAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialChainMapSpace.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/PresentedAbelianGroup.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupElement.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialChainHomotopyAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialChainHomotopy.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainHomotopySolver.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChainMap.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopy.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopyPath.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCollapse.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCollapseSequence.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialSubdivision.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialSubdivisionChains.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialChainMapAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialChainMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCollapse.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCollapseSequence.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialSubdivisionChains.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialCollapseSequenceAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialCollapseSequence.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCollapseSearch.java"]
    if owner in ("SimplicialCollapseAlgebra", "SimplicialCollapseSequenceAlgebra"):
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialCollapse.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialSubdivisionAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialSubdivision.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialSubdivisionChains.java",
                         "groupimp/src/main/java/mathematics/topology/FiniteSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopy.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialHomotopyEquivalenceAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialHomotopyEquivalence.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialStrongCollapse.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopyPath.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialHomotopyPathAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialHomotopyPath.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialHomotopy.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialHomotopyAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialHomotopy.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    tests = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java"]
    if owner in ADVANCED:
        advanced = ADVANCED[owner]
        paths += ["groupimp/src/main/java/mathematics/" + advanced[2] + ".java"]
        tests += ["groupimp/src/test/java/mathematics/" + advanced[3] + ".java",
                  "groupimp/src/test/java/mathematics/AdvancedNativeTestSupport.java"]
        if owner in ("RationalOperatorAlgebra", "RationalCliffordAlgebra", "PolynomialBVAlgebra", "FiniteHochschildAlgebra", "BoundedAInfinityAlgebra"):
            tests += ["groupimp/src/test/java/mathematics/AdvancedIntegrityExactTest.java"]
        if owner in CONTINUATION:
            tests += ["groupimp/src/test/java/mathematics/ContinuationNativeTestSupport.java", "groupimp/src/test/java/mathematics/ContinuationIntegrityExactTest.java"]
        if owner in CAMPAIGN32:
            tests += ["groupimp/src/test/java/mathematics/Campaign32NativeTestSupport.java", "groupimp/src/test/java/mathematics/Campaign32NativeFlowExactTest.java"]
        if owner in CAMPAIGN33:
            tests += ["groupimp/src/test/java/mathematics/Campaign33NativeTestSupport.java", "groupimp/src/test/java/mathematics/Campaign33NativeFlowExactTest.java"]
        if owner in CAMPAIGN34:
            tests += ["groupimp/src/test/java/mathematics/Campaign34NativeTestSupport.java", "groupimp/src/test/java/mathematics/Campaign34NativeFlowExactTest.java"]
        if owner in SESSION58:
            tests += ["groupimp/src/test/java/mathematics/Session58NativeTestSupport.java"]
        dependencies = {
            "FiniteKTheoryAlgebra": ["structures/FiniteBlockStarMap", "structures/FiniteKKClass", "linear/FiniteEvenFredholmCycle"],
            "ComplexOperatorAlgebra": ["linear/FiniteComplexSpectralTriple", "linear/FiniteComplexRealStructure", "linear/ComplexRationalMatrix"],
            "TruncatedHeisenbergAlgebra": ["structures/BoundedVertexMode"],
            "PointedBraidedAlgebra": ["structures/PointedRibbonData"],
            "SuperPolynomialAlgebra": ["structures/ExactLinear"],
            "SemiFreeDGAAlgebra": ["structures/ExactLinear", "structures/SuperPolynomial"],
            "LieSuperalgebraAlgebra": ["structures/ExactLinear", "structures/SemiFreeDGA"],
            "SuperRepresentationAlgebra": ["structures/ExactLinear", "structures/LieSuperElement"],
            "SemiFreeDGAMorphismAlgebra": ["structures/SemiFreeDGA", "structures/LieSuperElement"],
            "FiniteHopfAlgebra": ["structures/ExactLinear"],
            "NumberFieldMatrixAlgebra": ["structures/NumberFieldElement", "structures/ExactScalarExtension", "linear/RationalMatrix"],
            "NumberFieldAlgebra": ["numbers/PolynomialFactorization", "numbers/PolynomialIrreducibility", "structures/ExactLinear", "structures/NumberFieldArithmetic"],
            "FusionCategoryAlgebra": ["structures/NumberFieldElement", "numbers/PolynomialFactorization"],
            "NCQuotientAlgebra": ["structures/FiniteAssociativeElement"],
            "PoissonAlgebra": ["structures/ExactLinear"],
            "JordanAlgebra": ["structures/ExactLinear", "structures/FiniteAssociativeElement"],
            "ExceptionalJordanPairAlgebra": ["jordan/JordanPairStructure", "jordan/ExceptionalJordanPairs", "jordan/JordanTripleAnalysis", "jordan/ExactLieAlgebra", "jordan/ExceptionalLieCertificates", "jordan/BiCayleyStandardModelChain", "jordan/Session69Certificates", "jordan/RationalEchelon", "jordan/Qi", "jordan/ModPrimeRank", "numbers/Bioctonion"],
            "QuadraticSpaceAlgebra": ["linear/RationalClifford", "structures/NumberFieldElement", "structures/OrthogonalGroupTools"],
            "RootSystemAlgebra": ["structures/LieSuperElement", "structures/NCQuotientElement"],
            "MatrixAlgebraAlgebra": ["structures/MatrixAlgebraElement", "structures/ExactLinear", "numbers/PolynomialFactorization"],
            "SpinGeometryAlgebra": ["geometry/ChartAtlas", "geometry/RationalFunction", "geometry/CliffordFunction", "geometry/FormalDifferentialOperator", "geometry/GeometryExamples"],
            "SuperAtlasAlgebra": ["geometry/GrassmannFunction", "geometry/RationalFunction"],
            "JetBicomplexAlgebra": ["structures/LieSuperElement", "structures/SemiFreeDGA"],
            "AnalyticOperatorAlgebra": ["analytic/RationalInterval", "analytic/Evidence", "analytic/MathStatus"],
            "OperatorAlgebraCStarAlgebra": ["analytic/OperatorAlgebras", "structures/NumberFieldElement"],
            "TopologicalKTheoryAlgebra": ["analytic/FredholmModules", "analytic/ToeplitzAlgebra", "analytic/Evidence"],
            "OperatorEvolutionAlgebra": ["analytic/TimeDependentEvolution", "analytic/NumberFieldMatrix", "analytic/RationalInterval"],
            "KontsevichHigherAlgebra": ["structures/PoissonElement"],
            "NonAssociativeStructureAlgebra": ["representation/Echelon", "representation/SparseRationalSystem", "numbers/RationalDixonZ2"],
            "NonAssociativeBimoduleAlgebra": ["representation/SparseAlgebra", "representation/DivisionAlgebraType", "representation/Echelon"],
            "MatrixLieRepresentationAlgebra": ["representation/SparseAlgebra", "representation/NonAssociativeBimodule", "representation/Echelon"],
            "CliffordSpinorModuleAlgebra": ["representation/SparseAlgebra", "representation/DivisionAlgebraType", "linear/RationalClifford"],
            "FiniteDiracModuliAlgebra": ["linear/ComplexRationalMatrix", "representation/SparseAlgebra", "numbers/RationalDixonZ2"],
            "LocalBRSTCohomologyAlgebra": ["representation/SparseRationalSystem", "representation/MatrixLieAlgebra"],
            "TwistedKahlerDiracAlgebra": ["linear/RationalMatrix"],
            "FiniteTensorInvariantAlgebra": ["representation/SparseRationalSystem", "representation/SparseAlgebra"],
            "VertexPresentationAlgebra": ["structures/VirasoroVerma", "structures/AffineSl2Fusion"],
            "NCCompletionAlgebra": ["structures/NCQuotientElement"],
            "GaloisResolventAlgebra": ["structures/IntegerLLL", "structures/NumberFieldElement", "numbers/PolynomialFactorization"],
        }
        paths += ["groupimp/src/main/java/mathematics/"+p+".java" for p in dependencies.get(owner, [])]
        if owner in ("TruncatedHeisenbergAlgebra", "PointedBraidedAlgebra", "RationalQuadraticField", "TruncatedMoyalAlgebra", "AlbertJordanAlgebra"):
            tests += ["groupimp/src/test/java/mathematics/ContinuationIntegrationExactTest.java"]
        if owner == "BoundedAInfinityAlgebra":
            tests += ["groupimp/src/test/java/mathematics/ContinuationHigherGaugeExactTest.java"]
        if owner == "RationalOperatorAlgebra":
            paths += ["groupimp/src/main/java/mathematics/linear/FiniteRealSpectralTriple.java",
                      "groupimp/src/main/java/mathematics/numbers/DAOJointModuleDecomposition.java"]
    if owner == "DAOModuleDecompositionAlgebra":
        tests += ["groupimp/src/test/java/mathematics/numbers/DAOJointModuleExactTest.java", "groupimp/src/test/java/mathematics/numbers/DAOActionAuditExactTest.java", "groupimp/src/test/java/mathematics/numbers/DAOOccupationComplexExactTest.java"]
        paths += ["groupimp/src/main/java/mathematics/numbers/DAOJointModuleDecomposition.java", "groupimp/src/main/java/mathematics/numbers/DAOCompactFactorSelection.java", "groupimp/src/main/java/mathematics/numbers/DAOHyperchargeAnomalyAnalysis.java"]
    if owner == "RationalMatrixFamily":
        tests += ["groupimp/src/test/java/mathematics/numbers/ExactRefactoringPrimitivesTest.java"]
        paths += ["groupimp/src/main/java/mathematics/linear/RationalOperatorDescent.java"]
    if owner == "TwoTierAssociatorRegistration":
        tests += ["groupimp/src/test/java/mathematics/numbers/TwoTierAssociatorExactTest.java", "groupimp/src/test/java/mathematics/numbers/TwoTierCompactRadicalExactTest.java"]
        paths += ["groupimp/src/main/java/mathematics/numbers/TwoTierAssociatorOperatorAlgebra.java", "groupimp/src/main/java/mathematics/linear/RationalHomogeneousSystem.java"]
    if owner in ("CrystalLatticeAlgebra", "CrystalSymmetryAlgebra", "CrystalPhysicsAlgebra"):
        tests += ["groupimp/src/test/java/mathematics/crystallography/CrystallographyNativeTest.java",
                  "groupimp/src/test/java/mathematics/crystallography/CrystallographyExactTest.java",
                  "groupimp/src/test/java/mathematics/crystallography/Session27CrystallographyAuditTest.java",
                  "groupimp/src/test/java/mathematics/crystallography/Session28CrystallographyAuditTest.java",
                  "groupimp/src/test/java/mathematics/crystallography/Session29CrystallographyAuditTest.java"]
        paths += ["groupimp/src/main/java/mathematics/crystallography/" + name + ".java" for name in CRYSTALLOGRAPHY_SOURCES[owner]]
    if owner == "CCDRFinitePathAlgebra":
        if operation and operation["id"].split(".")[-1] in (
                "bd-layer-coefficients", "bieberbach-torsion-free", "bv-antifield-jet-cohomology", "cdt-intrinsic-scale",
                "cfs-two-tier-normalised-coupling", "crystal-equivariant-index", "crystal-fibre-casimir", "crystal-trigger-cascade",
                "crystallographic-restriction", "cst-incidence-patch-capacity", "cst-sprinkling-automorphisms", "defect-kahler-dirac-index",
                "defect-yukawa-overlap", "discrete-fold-kk-transition", "flag-compatible-holonomy-census", "integral-point-group-admissibility",
                "one-dimensional-transition-flags", "op11-refit-interface", "order-parameter-fold-coupling", "p1-integration-certificate",
                "pin-lift-classification", "product-dirac-pythagorean", "radion-quantum-classification", "refinement-equivariant-representation",
                "rvm-crystal-covariant-coupling", "rvm-kk-chain-matching", "rvm-transition-variable-map", "session51-audit-dependency-graph",
                "slice-automorphism-census", "slice-order-parameter-invariants", "slice-spectral-geometry", "slice-symmetry-audit",
                "trigger-kk-invariance", "two-tier-relative-grading",
                ):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task1181PlusSession51Test.java", "tools/test_task1181_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession51Operations.java", "groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"]
            paths += ["groupimp/src/main/java/mathematics/crystallography/IntegralLatticeGroups.java", "groupimp/src/main/java/mathematics/representation/CFSTailAndCarrier.java", "groupimp/src/main/java/mathematics/topology/CompactificationAnomaly.java", "groupimp/src/main/java/mathematics/topology/CompactificationHierarchy.java", "groupimp/src/main/java/mathematics/topology/FibreDiracSpectrum.java", "groupimp/src/main/java/mathematics/topology/FoldTransportDynamics.java", "groupimp/src/main/java/mathematics/topology/IndependentPathsSession49.java", "groupimp/src/main/java/mathematics/topology/RunningVacuumDynamics.java", "groupimp/src/main/java/mathematics/topology/SpatialSliceSymmetry.java", "groupimp/src/main/java/mathematics/topology/SpinorCompactification.java"]
        if operation and operation["id"].split(".")[-1] in (
                "cdt-foliation-compact-real-form-certificate", "majorana-first-order-subalgebra-certificate",
                "connes-order-zero-representation-classification", "native-hypercharge-unimodularity-certificate",
                "octonion-unit-selector-orbit-certificate", "cdt-layered-sphere-circle-euler-index"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task749PlusSession25Test.java", "tools/test_task749_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "cdt-quaternionic-structure-full-carrier-audit", "majorana-first-order-goursat-certificate",
                "higgs-yukawa-fluctuation-rank-certificate", "dixon-module-axiom-commutant-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task778PlusSession26Test.java", "tools/test_task778_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "octonion-defect-holonomy-centraliser-certificate", "dixon-defect-holonomy-alpha-certificate",
                "oriented-fold-chiral-index-certificate", "cst-link-fibre-naturality-certificate",
                "dixon-hahn-completion-commutant-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task826PlusSession28Test.java", "tools/test_task826_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "g2-patch-holonomy-functor-certificate", "simplicial-canonical-monodromy-certificate",
                "fibre-functional-invariance-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task848PlusSession29Test.java", "tools/test_task848_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "soldered-octonion-structure-certificate", "dixon-graded-lift-classification-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task861PlusSession30Test.java", "tools/test_task861_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "two-tier-dixon-real-structure-certificate", "dixon-hahn-completion-commutant-certificate",
                "simplicial-euler-overlap-index-certificate", "cdt-simplex-local-symmetry-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task789PlusSession27Test.java", "tools/test_task789_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "cdt-simplex-vertex-gram", "cdt-octonion-vertex-fibre-certificate",
                "pati-salam-majorana-stabilizer-certificate", "dixon-colour-conjugate-completion-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task733PlusSession24Test.java", "tools/test_task733_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "semisimple-commuting-right-actions", "semisimple-odd-intertwiner-rank",
                "six-sector-anomaly-polynomial", "six-sector-continuous-kernel",
                "octonion-opposite-clifford-certificate", "labelled-skew-order",
                "two-tier-full-derivation-certificate", "semisimple-graded-first-order-certificate",
                "semisimple-chiral-anomaly-coefficients", "semisimple-restricted-anomaly-coefficients",
                "semisimple-bimodule-gauge-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task719PlusSession23Test.java", "tools/test_task719_plus_independent.py"]
            paths += ["groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java", "groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java"]
        if operation and operation["id"].split(".")[-1] in (
                "octonion-bimodule-order-zero-certificate", "anomaly-global-form-neutral-singlet-certificate",
                "cdt-overlap-sharp-constant-certificate", "generation-triality-no-go-certificate",
                "complex-octonion-clifford-h1-certificate"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task714PlusSession22Test.java", "tools/test_task714_plus_independent.py"]
        if operation and operation["id"].split(".")[-1] in (
                "connection-octonion-parallel-imaginary-projector", "carrier-native-moment-energy-certificate",
                "dixon-clifford-nucleus-boost", "octonion-left-spin-centraliser-profile",
                "octonion-full-orthogonal-centraliser-profile", "octonion-colour-weak-certificate",
                "octonion-spin-transport-certificate", "carrier-odd-clifford-volume-certificate",
                "carrier-spin-vector-centre-certificate", "carrier-spin-right-complex-compatibility-form",
                "cfs-hermitian-triple-traces", "dixon-extended-clifford-frame",
                "dixon-extended-clifford-certificate", "dixon-extended-spin-profile"):
            tests += ["groupimp/src/test/java/mathematics/numbers/Task108P1OctonionTransportExactTest.java",
                      "groupimp/src/test/java/mathematics/numbers/Task108SixFoundationObstructionsExactTest.java",
                      "groupimp/src/test/java/mathematics/numbers/Task109To112DixonExactTest.java",
                      "groupimp/src/test/java/mathematics/numbers/Task111NativeExtendedCliffordExactTest.java"]
            paths += ["groupimp/src/main/java/mathematics/topology/FiniteAlgebraConnection.java",
                      "groupimp/src/main/java/mathematics/numbers/FiniteCausalFermionSystem.java"]
        if operation and operation["id"].endswith("semisimple-odd-scalar-channels"):
            tests.append("groupimp/src/test/java/mathematics/numbers/Task091SixFactorExactTest.java")
            paths.append("groupimp/src/main/java/mathematics/numbers/FiniteDiracSpectralAction.java")
        if operation and operation["id"].split(".")[-1] in ("field-native-anticommutator-potential", "field-native-order-three-automorphism", "finite-z2-gft-sextic-frg"):
            tests.append("groupimp/src/test/java/mathematics/numbers/Task092NativeMatterExactTest.java")
        if operation and ("semisimple-chiral-" in operation["id"] or "semisimple-graded-" in operation["id"]):
            tests.append("groupimp/src/test/java/mathematics/numbers/SemisimpleChiralAnomalyExactTest.java")
            paths.append("groupimp/src/main/java/mathematics/numbers/FiniteDiracSpectralAction.java")
        if operation and "cfs-hermitian-coercivity-certificate" in operation["id"]:
            tests.append("groupimp/src/test/java/mathematics/numbers/CFSCoercivityExactTest.java")
            paths.append("groupimp/src/main/java/mathematics/numbers/FiniteCausalFermionSystem.java")
        if operation and "semisimple-bimodule-" in operation["id"]:
            tests.append("groupimp/src/test/java/mathematics/numbers/SemisimpleBimoduleFirstOrderExactTest.java")
            paths.append("groupimp/src/main/java/mathematics/numbers/FiniteDiracSpectralAction.java")
        if operation and "cfs-hermitian-sphere-" in operation["id"]:
            tests.append("groupimp/src/test/java/mathematics/numbers/CFSSpherePositionExactTest.java")
            paths.append("groupimp/src/main/java/mathematics/numbers/FiniteCausalFermionSystem.java")
        tests += ["groupimp/src/test/java/mathematics/numbers/CFSHermitianMomentConeExactTest.java", "groupimp/src/test/java/mathematics/numbers/CCDRRelaxationSelectionExactTest.java"]
        tests += ["groupimp/src/test/java/mathematics/numbers/FiniteSpacetimeExactTest.java", "groupimp/src/test/java/mathematics/numbers/TwoTierAssociatorExactTest.java", "groupimp/src/test/java/mathematics/numbers/ExactRefactoringPrimitivesTest.java", "groupimp/src/test/java/mathematics/numbers/MandateFiniteDynamicsExactTest.java", "groupimp/src/test/java/mathematics/numbers/CFSConstrainedExactTest.java", "groupimp/src/test/java/mathematics/numbers/CFSBoundaryExactTest.java", "groupimp/src/test/java/mathematics/numbers/FiniteAlgebraFieldActionExactTest.java"]
        paths += ["groupimp/src/main/java/mathematics/numbers/CCDRFinitePath.java", "groupimp/src/main/java/mathematics/topology/CDTRenormalizationGroup.java", "groupimp/src/main/java/mathematics/topology/CDTStripTransfer.java", "groupimp/src/main/java/mathematics/topology/CSTIncidenceCalculus.java", "groupimp/src/main/java/mathematics/topology/CFSCausalActionVariation.java", "groupimp/src/main/java/mathematics/topology/CFSConstraintAnalysis.java", "groupimp/src/main/java/mathematics/topology/FiniteAlgebraFieldAction.java"]
    if owner in BOOLEAN_TRANSITION_OWNERS:
        tests.append("groupimp/src/test/java/operations/NativeBooleanTransitionTest.java")
    if owner in ("IntegralChainConeMapAlgebra", "IntegralConeHomotopyAlgebra", "IntegralConeEquivalenceAlgebra") and (not operation or operation["id"] in (
            "ChainConeMap.has-retained-homotopy-inverse", "ChainConeMap.retained-homotopy-inverse", "ConeHomotopy.inverse-homotopies", "ConeEquivalence.from-map")):
        paths.append("groupimp/src/main/java/mathematics/topology/IntegralConeInverseSolver.java")
        tests.append("groupimp/src/test/java/operations/NativeIntegralConeInverseTest.java")

    if owner == "IntegralConeHomotopyAlgebra" and (not operation or operation["id"].split(".")[-1] in
            ("are-homotopic", "between", "solution-generators", "is-contractible", "contract")):
        paths.append("groupimp/src/main/java/mathematics/topology/IntegralConeHomotopySolver.java")
        tests.append("groupimp/src/test/java/operations/NativeIntegralConeHomotopySolverTest.java")
    if operation and operation["id"] in ("ChainConeMap.on-chain", "ChainConeMap.on-cochain"):
        paths += ["groupimp/src/main/java/mathematics/topology/IntegralConeChain.java", "groupimp/src/main/java/mathematics/topology/IntegralConeCochain.java"]
        tests.append("groupimp/src/test/java/operations/NativeIntegralConeElementsTest.java")
    if owner == "IntegralChainConeMapAlgebra" and operation and operation["id"].split(".")[-1] in (
            "zero-between", "zero-like", "is-zero", "is-identity", "add", "subtract", "negate", "scale",
            "is-square-isomorphism", "inverse-square", "is-chain-isomorphism"):
        tests.append("groupimp/src/test/java/operations/NativeIntegralConeMapArithmeticTest.java")
    if operation and operation["id"] == "ChainMap.is-quasi-isomorphism":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/IntegralChainMappingCone.java"]
        tests.append("groupimp/src/test/java/operations/NativeIntegralChainConeTest.java")
    if owner in ("SimplicialChainMapAlgebra", "SimplicialChainMapClassAlgebra", "SimplicialChainHomotopyAlgebra"):
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialChainInverseSolver.java"]
        tests.append("groupimp/src/test/java/operations/NativeSimplicialChainInverseTest.java")
    if owner == "SimplicialChainMapSpaceAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeSimplicialChainMapCompositionTest.java")
    if owner == "SimplicialChainHomotopyAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeSimplicialChainHomotopySolverTest.java")
    if owner == "SimplicialCollapseSequenceAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeSimplicialCollapseSearchTest.java")
    if owner == "SimplicialSubdivisionAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeSimplicialSubdivisionChainsTest.java")
    if owner == "SimplicialChainEquivalenceAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeChainEquivalenceConversionsTest.java")
    if owner in EXTRA_TESTS:
        tests.append("groupimp/src/test/java/operations/" + EXTRA_TESTS[owner] + ".java")
    if owner == "SimplicialHomotopyEquivalenceAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeSimplicialStrongCollapseTest.java")
    if owner in ("SimplicialHomotopyEquivalenceAlgebra", "RelativeSimplicialMapAlgebra"):
        tests.append("groupimp/src/test/java/operations/NativeSimplicialIsomorphismSearchTest.java")
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialIsomorphismSearch.java"]
    if owner == "IntegerSetAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeOptimizationTest.java")
        paths = paths + ["groupimp/src/main/java/algebra/concrete/FiniteSetAlgebra.java"]
    if owner == "RationalPolynomialRing":
        tests.append("groupimp/src/test/java/operations/NativeRationalFunctionTest.java")
    if owner in ("RationalMatrixFamily", "RationalAffineSpaceAlgebra"):
        tests.append("groupimp/src/test/java/operations/NativeLeastSquaresTest.java")
    if owner in ("RationalMatrixAlgebra", "RationalMatrixFamily", "RationalPolynomialRing"):
        tests.append("groupimp/src/test/java/operations/NativeSpectralLinearTest.java")
        paths = paths + ["groupimp/src/main/java/mathematics/calculus/RationalPolynomialRoots.java"]
    if owner in ("RationalMatrixAlgebra", "RationalMatrixFamily"):
        paths = paths + ["groupimp/src/main/java/algebra/concrete/MatrixSpectralOperations.java",
                         "groupimp/src/main/java/mathematics/linear/RationalMatrixSpectral.java"]
    if owner in ("RationalMultivariatePolynomialAlgebra", "PolynomialDifferentialFormAlgebra"):
        tests.append("groupimp/src/test/java/operations/NativePolynomialChainsTest.java")
    if owner == "FiniteMarkovAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/probability/FiniteMarkovKernel.java"]
    if owner == "AbelianGroupTypeAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/structures/AbelianGroupType.java"]
    if owner == "AbelianGroupHomomorphismAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/structures/PresentedAbelianGroup.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerMatrix.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "IntegralHomologyAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralSimplicialHomology.java",
                         "groupimp/src/main/java/mathematics/structures/PresentedAbelianGroup.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "FiniteSimplicialMapAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/FiniteSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/FiniteSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralSimplicialHomology.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java"]
    if owner == "RelativeSimplicialAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralSimplicialHomology.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "RelativeSimplicialMapAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/FiniteSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialCoverAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeCohomologicalMayerVietorisTest.java")
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialCover.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialCochainAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/FiniteSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralSimplicialHomology.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialChainAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/FiniteSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "RelativeCapProductAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/RelativeCapProduct.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "RelativeSimplicialTripleAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/RelativeSimplicialTriple.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "RelativeSimplicialTripleMapAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/RelativeSimplicialTripleMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialTriple.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/FiniteSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "RelativeSimplicialChainAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/RelativeSimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialChain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "RelativeSimplicialCochainAlgebra":
        paths = paths + ["groupimp/src/main/java/mathematics/topology/RelativeSimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "SimplicialCoverMapAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeCohomologicalMayerVietorisTest.java")
        paths = paths + ["groupimp/src/main/java/mathematics/topology/SimplicialCoverMap.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCochain.java",
                         "groupimp/src/main/java/mathematics/topology/SimplicialCover.java",
                         "groupimp/src/main/java/mathematics/topology/FiniteSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialMap.java",
                         "groupimp/src/main/java/mathematics/topology/RelativeSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralHomology.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupHomomorphism.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner in ("PresentedAbelianGroupAlgebra", "AbelianGroupElementAlgebra"):
        paths = paths + ["groupimp/src/main/java/mathematics/structures/PresentedAbelianGroup.java",
                         "groupimp/src/main/java/mathematics/structures/AbelianGroupElement.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "IntegerVectorFamily":
        paths = paths + ["groupimp/src/main/java/mathematics/linear/IntegerVector.java"]
    if owner == "IntegerMatrixFamily":
        paths = paths + ["groupimp/src/main/java/mathematics/linear/IntegerMatrix.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    if owner == "FiniteSimplicialAlgebra":
        tests.append("groupimp/src/test/java/operations/NativeIntegralHomologyTest.java")
        tests.append("groupimp/src/test/java/operations/NativeIntegerLinearTest.java")
        paths = paths + ["groupimp/src/main/java/mathematics/topology/FiniteSimplicialComplex.java",
                         "groupimp/src/main/java/mathematics/topology/IntegralSimplicialHomology.java",
                         "groupimp/src/main/java/mathematics/linear/IntegerSmithNormalForm.java"]
    value = {
        "id": identifier, "mathematical_area": "Concrete MathTool algebras",
        "subfield": owner, "concept": concept, "specification_section": 0,
        "record_kind": "DOMAIN_OR_STRUCTURE", "domain_A": None, "domain_B": None,
        "domain_C": carrier, "operation_signature": None, "arity": None,
        "scalar_or_flat": "SCALAR", "representation_scope": scope,
        "required_invariants": [
            "Operands and results satisfy membership in the actual Algebra instances.",
            "Dimension, modulus, normalization and canonical representation are enforced where applicable.",
            "Law descriptions and passing tests are not proofs."
        ],
        "representation_status": "DIRECTLY_SUPPORTED",
        "framework_mapping": "Original Algebra with native operations; ConcreteMathematics installs registrations in the existing MathTool.",
        "implementation_status": "IMPLEMENTED", "implementation_paths": paths,
        "tests": tests, "machine_tested": True, "human_review_status": "UNREVIEWED",
        "reviewer": None, "review_date": None,
        "review_notes": "No specialist review recorded; scoped implementation has empirical tests.",
        "formal_verification_status": "UNVERIFIED",
        "known_limitations": [
            "Only this concrete carrier is implemented, not every structure in its mathematical field.",
            "Arbitrary precision computations and eager finite outputs remain subject to memory/time limits."
        ],
        "required_extension": None,
        "references": ["https://msc2020.org/", "https://leanprover-community.github.io/mathlib4_docs/Mathlib.html"],
        "epistemic_status": "DEFINED",
        "provenance": {
            "definition_source": "docs/CONCRETE_ALGEBRAS.md", "implementation_source": paths[0],
            "implemented_by": "Codex", "generated_by_model": "not recorded", "reviewed_by": None,
            "version": "2", "date": DATE,
            "assumptions": ["Classification is scoped; passing tests do not prove laws."],
            "related_concepts": []
        },
        "assessment_depth": "TESTED_RESTRICTED_IMPLEMENTATION"
    }
    if owner in ADVANCED:
        value["provenance"].update(implemented_by="Academia Co-scientist", generated_by_model="GPT-6.1 Sol", date="2026-12-10", definition_source="docs/ADVANCED_MATHEMATICS.md")
        if owner in CAMPAIGN32:
            value["provenance"].update(generated_by_model="Opus 5.5", definition_source="docs/MASTER_PROMPT_32_CATEGORY_AUDIT.md")
        if owner in CAMPAIGN33:
            value["provenance"].update(generated_by_model="Opus 5.5", definition_source="docs/ANALYTIC_MATHEMATICS_CAMPAIGN_33_REPORT.md")
        if owner in CAMPAIGN34:
            value["provenance"].update(generated_by_model="Opus 5.5", date="2026-12-11", definition_source="docs/MATHEMATICAL_EXTENSION_CAMPAIGN_34_REPORT.md")
        if owner in SESSION58:
            value["provenance"].update(generated_by_model="Opus 5.5", date="2026-12-14", definition_source="SESSION58_REPORT_T1391_PLUS.md")
        value["known_limitations"].append(ADVANCED[owner][1])
        if not operation:
            value["implementation_status"] = "PARTIAL"
    if operation:
        first, second, result = operation["first"], operation["second"], operation["result"]
        second = None if second == "-" else second
        target = "List(" + result + ")" if operation["semantics"] == "LIST" else result
        value.update(
            record_kind="OPERATION", domain_A=first, domain_B=second, domain_C=result,
            operation_signature=first + (" x " + second if second else "") + " -> " + target,
            arity=2 if second else 1, scalar_or_flat=operation["semantics"],
            representation_scope=scope + "; native operation " + operation["id"],
            total_or_partial=operation["partiality"], runtime_operation_id=operation["id"],
            runtime_catalog="ConcreteMathematics", legacy_operation_name=operation["alias"],
            legacy_operation_interface=operation["interface"],
            framework_mapping=operation["interface"] + " installed in the original Algebra registry; invoked by IAlgebraItem and AlgebraFlow."
        )
        operation_name = operation["id"].rsplit(".", 1)[-1]
        condition = OWNER_CONDITIONS.get(owner, {}).get(operation_name, CONDITIONS.get(operation_name))
        if condition:
            value["required_invariants"].append(condition)
        if operation["semantics"] == "LIST":
            value["required_invariants"].append("Finite ordered wrapped results; duplicates and empty lists are retained.")
        if operation_name == "subsets":
            value["known_limitations"].append("Materialization is capped at 20 input elements; exceeding it is IMPLEMENTATION_FAILURE, not mathematical nonexistence.")
        if owner == "RationalPolynomialRing" and operation_name in ("iterate", "orbit"):
            value["known_limitations"].append("Iteration is capped at 10000 steps; exceeding it is IMPLEMENTATION_FAILURE. Exact values can still grow rapidly within this limit.")
        if operation_name in ("argmin", "argmax", "minimum", "maximum", "minimizers", "maximizers"):
            value["known_limitations"].append("Optimality is relative only to the explicit finite feasible set, not all integers or reals.")
    if owner in ("IntegralChainConeMapAlgebra", "IntegralConeHomotopyAlgebra", "IntegralConeEquivalenceAlgebra") and (not operation or operation["id"] in (
            "ChainConeMap.has-retained-homotopy-inverse", "ChainConeMap.retained-homotopy-inverse", "ConeHomotopy.inverse-homotopies", "ConeEquivalence.from-map")):
        value["required_invariants"].append("The simultaneous inverse system includes DG-GD=0 and both identities GF+DH+HD=I, FG+DK+KD=I. The reverse G has zero lower-left blocks in target-first cone coordinates; H and K are unrestricted degree-raising matrices. A solution decodes to two vertical chain maps and a negated upper-right square witness, preserving full defining maps and formal degrees. Choices set free Smith coordinates to zero and are deterministic for these labelled bases, not canonical under change of basis.")
        value["known_limitations"].append("Retained-inverse solving caps 256 total equations sum_n(s_n^2+t_n^2+s_(n-1)*t_n) and 256 total unknown coefficients: all allowed upper-triangular entries of G plus sum_n(s_(n+1)*s_n+t_(n+1)*t_n). Zero equations and identity inputs still count. Each combined cone rank is bounded by 256 after relative filtering. One 5000000-unit budget spans assembly, Smith reduction, block reconstruction, square validation, both inverse homotopies and full equivalence validation where requested. Exhaustion raises IMPLEMENTATION_FAILURE without false decisions or partial output. An inverse may exist as an unrestricted total cone map while no reverse map is representable in this carrier. Strict square inversion and supplied equivalences avoid these aggregate system limits; neither inverse representatives nor inverse homotopies are canonical. Coefficient bit lengths remain unbounded.")
    if owner == "IntegralConeMapSpaceAlgebra":
        value["required_invariants"].append("Full defining source and target cones determine all coordinates. The allowed degree-zero maps have zero lower-left blocks. The full Hom differentials use d0(T)=DT-TD and d1(K)=DK+KD. The quotient uses all unrestricted homotopies whose boundaries have zero forbidden blocks, via an integral kernel basis of the forbidden-row differential. This intersection must precede projection to allowed coordinates. Torsion and actual square witnesses survive class projection and decoding.")
        value["known_limitations"] += ["Each required combined cone rank is at most 256 after relative filtering. Full Hom coefficient counts are separately bounded by 256 in degrees -1, 0 and 1, including forbidden degree-zero entries. One 5000000-unit budget spans all differentials, the forbidden-boundary kernel, the full quotient reduction, projection or lifting, and validation of every map in each complete flat result. Exhaustion is IMPLEMENTATION_FAILURE without a false zero group, empty basis or partial list. Coefficient bit lengths are unbounded. Context/source/target/equality avoid reductions; zero uses ordinary cone-map bounds.",
            "Only additive homotopy classes of retained square maps over Z are represented. The allowed carrier is generally smaller than all cone chain maps; homotopies may mix cone blocks. The incoming homology matrix uses coordinates in a chosen integral kernel basis, not raw homotopy coordinates. Generic class elements retain exact presentations rather than full cone provenance. Representatives are not generally additive or canonical under basis changes. Direct contextual class composition, composition actions, higher Hom homology, geometric realization and other coefficient rings are outside this increment."]
        value["references"].append("https://stacks.math.columbia.edu/tag/014D")
    if owner == "IntegralConeEquivalenceAlgebra":
        value["required_invariants"].append("Retain the exact defining cones, forward and backward witnessed squares, and actual homotopies GF -> identity and FG -> identity. The square witnesses and inverse homotopies are separate data. Composition transports both supplied inverse witnesses; integral maps are mutual inverses, with cohomology contravariant. Equality includes all choices, including nonzero loops.")
        value["known_limitations"] += ["Supplied opposite retained squares and inverse homotopies, identities, strict square-isomorphism conversion and bounded retained-inverse solving. The solver restricts reverse maps to upper-triangular cone matrices while both inverse witnesses are unrestricted. No arbitrary total cone-matrix inverse, geometric equivalence decision, higher coherence or quotient of witnesses is supplied. Supplied non-strict equivalences are supported.",
            "Each required combined cone rank is at most 256 after relative filtering. One 5000000-unit budget covers each complete construction, square conversion, composition and two-map integral list, including all intermediate endpoint operations, witness validation and reductions. Exhaustion raises IMPLEMENTATION_FAILURE without partial results. Supplied construction and strict conversion do not impose the homotopy solver's aggregate equation/unknown limits. Coefficient bit lengths are unbounded.",
            "Integral-map degrees are nonnegative. Typed chains allow negative zero groups; cochains allow degree zero for map actions but homotopy actions require positive degree. Full labelled relative contexts and formal zero slots remain part of the data; raw Data membership alone does not check mutual compatibility."]
        value["references"].append("https://stacks.math.columbia.edu/tag/014D")
    if owner == "IntegralConeHomotopyAlgebra":
        value["required_invariants"].append("Full cone contexts and actual endpoint square maps are retained. K raises total cone degree and satisfies D K + K D = to - from; shifted transposes give the dual identity. K need not preserve the cone block decomposition. Concatenation checks the exact joining square map; arithmetic and transports preserve the actual witnesses. Both endpoints induce equal integral maps with torsion.")
        value["known_limitations"] += ["Supplied witnesses, explicit strict-isomorphism contractions and bounded integral Smith solving for general cone homotopies and contractions, and inverse homotopies for a solved reverse retained square. Homotopy-family solver output gives affine generators, not enumeration of infinitely many solutions. No higher-homotopy quotient is represented. Cone-map endpoint squares retain their own homotopies, separately from K.",
            "Each required combined cone degree rank is at most 256 after relative filtering. Coefficients have no bit-length cap. One 5000000-unit budget covers each complete construction, contraction, arithmetic operation, pre/postcomposition including both endpoint compositions and validation, and each two-map integral list with all reductions. Exhaustion is IMPLEMENTATION_FAILURE without partial output. Data membership retains immutable inputs and degree count, not evaluable shapes or equations.",
            "Public matrix and integral-map degrees are nonnegative. Chain actions allow negative zero degrees and raise degree by one. Typed cochain actions require positive degree. Complete chain lists retain degrees 0 through the maximum formal cone dimension D; dual lists include 0 through D+1, giving one empty matrix for two empty cones."]
        value["references"].append("https://stacks.math.columbia.edu/tag/014D")
        if not operation or operation["id"].split(".")[-1] in ("are-homotopic", "between", "solution-generators", "is-contractible", "contract"):
            value["known_limitations"].append("All required combined cone ranks are bounded by 256. The dense simultaneous system independently allows at most 256 total equations sum_n targetRank(n)*sourceRank(n) and 256 total unknowns sum_n targetRank(n+1)*sourceRank(n). No scalar coefficient bit-length cap is imposed. One 5000000-unit budget includes assembly, Smith solving, endpoint construction where needed, and all returned witness validations. Exhaustion is IMPLEMENTATION_FAILURE even if a supplied witness exists. A complete maximal kernel can contain 256 homogeneous generators plus its particular solution.")
    if owner in ("IntegralConeChainAlgebra", "IntegralConeCochainAlgebra"):
        value["required_invariants"].append("Retain the exact defining cone map, homogeneous degree and integral coordinates ordered target first and shifted source second. Additive operations and pairing require matching full contexts and degrees. Signed boundary and transposed coboundary square to zero. Structural inclusions and coordinate lifts retain their explicit degree shifts and signs. Integral classes and representatives retain torsion and actual presentations.")
        value["known_limitations"] += ["Finite typed integral coordinates on the existing ChainCone carrier only. Each required quotient basis and combined cone rank is bounded by 256 after filtering. Valid typed membership checks the current degree; later adjacent differentials or reductions may exceed resource bounds. Integer bit lengths are unbounded. One 5000000-unit budget covers each compound differential/solve, each complete homology or cohomology calculation with class projection or representative lifting, and each complete generator list. Exhaustion raises IMPLEMENTATION_FAILURE without false decisions or partial lists.",
            "Chain degrees are arbitrary integers with negative groups zero; cochain degrees are nonnegative. Degree-zero cobounding-coordinates can return the empty primitive, but cobounding-cochain and source-part require positive cochain degree because negative typed cochains are absent. Coordinate sections are generally not differential-preserving maps. No canonical cup product, cap product, geometric cone realization, general chain-complex carrier or independent geometric provenance for anonymous abelian classes is asserted."]
        value["references"].append("https://stacks.math.columbia.edu/tag/014D")
    if owner == "IntegralChainConeMapAlgebra":
        value["required_invariants"].append("Retain F:S->T, G:Sprime->Tprime, a:S->Sprime, b:T->Tprime and H:bF->Ga with dH+Hd=Ga-bF. The signed cone matrix is [[b,-H],[0,a]] at the appropriate shifted degrees. Composition transports the chosen H and is associative and unital. Homology is covariant, cohomology is contravariant, and all three squares in both exact sequences commute with the retained presentations.")
        value["known_limitations"] += ["Supplied homotopy-commutative squares between finite integral simplicial mapping cones only. A chosen homotopy can change the induced cone homology map, including torsion effects; there is no canonical cone functor on unadorned homotopy classes. Typed actions use ConeChain and ConeCochain with exact cone checks and second-carrier wrappers. No arbitrary cone-map matrices, geometric realization or general chain-complex carrier are added.",
            "Each required quotient basis and each combined cone degree rank is bounded by 256 after quotient filtering. Public degrees are nonnegative; degree lists use the maximum formal cone dimension, including zero slots. Negative homological endpoints retain zero-generator presentations with the adjacent zero relations. Coefficient bit lengths are unbounded. One 5000000-unit budget covers each constructor, each complete composition including witness transport and validation, each induced map including both reductions, each full degree list and each four-map naturality list. IMPLEMENTATION_FAILURE reports exhaustion without partial output. Retaining valid square data does not assert that later cone evaluation fits these limits."]
        value["references"].append("https://stacks.math.columbia.edu/tag/014D")
    if owner == "IntegralChainConeMapAlgebra" and operation and operation["id"].split(".")[-1] in (
            "zero-between", "zero-like", "is-zero", "is-identity", "add", "subtract", "negate", "scale",
            "is-square-isomorphism", "inverse-square", "is-chain-isomorphism"):
        value["known_limitations"].append("One 5000000-unit budget covers each complete arithmetic operation, each square inverse with all witness transports and validation, and each entire isomorphism decision. Square inversion preserves the retained block decomposition and requires both vertical maps invertible; a total cone-matrix inverse with noninvertible rectangular vertical blocks is not represented by inverse-square. Predicates may short-circuit on an encountered mathematical obstruction; exhaustion is IMPLEMENTATION_FAILURE.")
    if owner == "IntegralChainMappingConeAlgebra" or (operation and operation["id"] == "ChainMap.is-quasi-isomorphism"):
        value["required_invariants"].append("Cone(F)_n=T_n direct-sum S_(n-1), ordered target then source, with signed block differential [[d_T,F],[0,-d_S]]. Consecutive boundaries vanish; inclusion and projection give exact integral homology and contravariant cohomology sequences. Actual contexts, presentations, integral torsion and negative-degree adjacent zero shapes are retained.")
        value["known_limitations"] += ["Finite cones of retained integral simplicial quotient chain maps only. Every required source/target quotient basis and combined cone degree rank is bounded by 256 coordinates, after quotient filtering. The carrier stores the valid defining map without eager cone reduction. One 5000000-unit budget covers each full homology/cohomology calculation, each entire degree list, each structural map, each complete three-map exact segment, and the whole acyclicity decision. Resource exhaustion raises IMPLEMENTATION_FAILURE without false decisions or partial lists. Coefficient bit lengths are unbounded.",
            "Public degrees are nonnegative. Whole degree lists use the formal ambient range, including zero slots of diagonal pairs; both empty endpoints give dimension -1 and empty lists. Degree-zero projection maps retain the adjacent degree -1 zero presentations. No inverse-solving equation/unknown bounds are imposed, but per-degree cone ranks can exceed the original chain-map ranks. Acyclicity is an integral homology-isomorphism decision, not a constructed inverse or geometric equivalence. No simplicial cone realization, general finite-chain-complex carrier or higher triangulated-category structure is asserted. ChainConeMap separately implements supplied homotopy-commutative squares with retained witnesses; no canonical cone morphism from homotopy classes alone is asserted."]
        value["references"] += ["https://stacks.math.columbia.edu/tag/0621", "https://stacks.math.columbia.edu/tag/014D"]
    if owner == "SimplicialChainEquivalenceAlgebra":
        value["required_invariants"].append("Constructive conversions preserve supplied maps and witnesses without inverse search. Geometric identity-to-composite prisms are negated as matrices; collapse/sequence retractions have zero target witnesses, while signed subdivision has a zero source witness. Strict-isomorphism conversion requires degreewise unimodularity. All construction and validation stages share one computation budget.")
        value["required_invariants"].append("Both opposite chain maps and witnesses GF -> id_source and FG -> id_target retain full labelled pairs. Composition transports actual witnesses, is associative and unital, and swaps under inversion; raw witness data and raw chain actions need not be strictly inverse. Forward/backward classes and induced integral maps are inverse. Eight mixed actions use actual second-carrier wrappers; witness actions change degree and use the full differential identity.")
        value["known_limitations"] += ["Each required quotient basis has at most 256 simplices after filtering. A single 5000000-unit budget covers construction, identity, inverse, each complete conversion from strict isomorphisms or geometric witnesses, each complete composition including all transported homotopies and final validation, and each whole two-map integral list. Resource exhaustion is IMPLEMENTATION_FAILURE without partial lists. Coefficient bit lengths are unbounded. Class projections additionally use the existing Hom-rank bounds.",
            "Only from-map invokes the simultaneous inverse solver: it allows 256 total equations sum_k(s_k^2+t_k^2+s_(k-1)*t_k) and 256 total unknown coefficients sum_k(s_k*t_k+s_(k+1)*s_k+t_(k+1)*t_k), including zero equations. Solve, both witnesses and bundle validation share one budget. Supplied data, identities, inverse, composition and all five constructive conversions do not invoke this search and can succeed beyond its aggregate bounds.",
            "Finite integral quotient chains only; no geometric homotopy equivalence, higher coherence, cup-product compatibility or other coefficient rings are asserted. Equality includes supplied homotopy choices. Typed chain degrees may be negative; cochain and integral-map degrees are nonnegative, but typed cochain homotopy actions require positive degree. Data membership checks nonnull individually valid inputs; from-data checks their joins."]
        value["references"].append("https://stacks.math.columbia.edu/tag/010V")
    if owner == "SimplicialChainMapClassAlgebra":
        value["required_invariants"].append("Class equality retains both full labelled endpoint pairs and the exact Hom-homology presentation with canonical Smith coordinates. Composition applies the right operand first and is additive in each argument; representative lifts need not preserve these operations. Native Algebra, IAlgebraItem and scalar/flat AlgebraFlow use the actual registered result carriers.")
        value["known_limitations"] += ["Each geometric component has at most 4096 nonempty simplices. Hom reductions require at most 256 total Hom coefficients separately in degrees -1,0,1 after filtering quotient bases. Every construction, arithmetic/composition operation and complete flat list uses one 5000000-unit budget across all reductions, products, projections, lifts and map validations. Shape or work exhaustion is IMPLEMENTATION_FAILURE, never mathematical nonexistence, a false equality or a partial list. Exact integer bit lengths are unbounded.",
            "Integral degree-zero maps of finite simplicial quotient chain complexes only. These are additive chain-homotopy classes, not geometric homotopy groups or a classification of spaces. Inversion decides equivalence of the supplied chain map, not geometric homotopy equivalence of spaces. Higher Hom homology and general coefficient rings are not supplied. Arbitrary chain maps need not preserve augmentation or cup products. Generic elements can be explicitly attached to a context only when the retained presentation matches; their original geometric provenance is not inferred. No raw chain/cochain action is claimed to descend to classes."]
        value["references"] += ["https://stacks.math.columbia.edu/tag/010V", "https://stacks.math.columbia.edu/tag/0A8H"]
    if owner == "SimplicialChainMapSpaceAlgebra":
        value["required_invariants"].append("The full labelled source and target pairs determine all quotient bases. The degree-zero Hom differential has a minus source term; its degree-one differential has a plus source term and their composite is zero. Constructive integral homology retains the entire cycle lattice and its boundary sublattice, so class equality is exactly chain homotopy, with torsion retained.")
        value["known_limitations"] += ["Geometric pair contexts have at most 4096 nonempty simplices per component. Algebraic queries filter quotient bases before their 256-simplex bound and require at most 256 total Hom coefficients separately in degrees -1, 0 and 1: sum_k targetRank(k+j)*sourceRank(k) for j=-1,0,1. Context/source/target/equality do not reduce matrices; zero uses only chain-map limits. One 5000000-unit budget covers both Hom differentials, all kernel/quotient reductions, class projection or lifting, and validation of every map in a whole flat list. Exhaustion is IMPLEMENTATION_FAILURE, never an empty basis, a trivial quotient or partial output. Coefficient bit lengths are unbounded.",
            "Only additive degree-zero integral chain maps modulo chain homotopy on finite simplicial quotient chains are represented. Composition with fixed chain maps induces homomorphisms of class groups; no direct binary composition on generic class elements, geometric-map classification, homotopy-equivalence decision, higher Hom homology or general coefficient ring is supplied. Generic AbelianGroupElement values retain the exact presentation and Smith coordinates, not geometric provenance; matching retained presentations may be used across contexts. Representative choices depend on the labelled bases and are not generally additive."]
        if operation and operation_name.startswith(("precompose-", "postcompose-")):
            value["known_limitations"].append("Full joining-pair compatibility is checked before any reduction or layout limit. Context operations do not impose Hom-rank bounds. Matrix lists apply the 256-total-rank limits in degrees -1,0,1 to both spaces and share one budget without quotient reductions. Induced homomorphisms share one 5000000-unit budget across both complete Hom reductions, the degree-zero action matrix, cycle-coordinate solving and relation validation; separate successful group computations do not imply the compound operation fits. Exhaustion never returns a zero action or partial list.")
        value["references"] += ["https://stacks.math.columbia.edu/tag/0A8H", "https://math.mit.edu/~larsh/teaching/S2006/l9/"]
    if owner == "SimplicialChainHomotopyAlgebra":
        value["required_invariants"].append("Both endpoint chain maps retain identical full labelled pairs. Every supplied degree-raising matrix satisfies dH + Hd = to - from, and Q^p = transpose(H_(p-1)) satisfies the dual cochain identity. Chronological concatenation adds witnesses, reversal negates them, and composition uses the required degree shift. Actual matrices remain part of equality, including nonzero loops. Both induced homology and cohomology maps agree with presentations and torsion retained.")
        value["known_limitations"] += ["At most 4096 simplices per pair component and 256 per required quotient basis after filtering. One 5000000-unit budget covers every conversion or compound operation, including all endpoint constructions and final homotopy validation, and every complete two-map integral list. Exhaustion raises IMPLEMENTATION_FAILURE without partial results. Integer coefficient bit lengths are unbounded.",
            "Degree-one integral witnesses on finite simplicial quotient chain complexes only. Raw ChainHomotopy.data membership does not assert homotopy equations. No geometric homotopy search, geometric realization, higher homotopy coherence, cup-product compatibility or coefficient-ring generalization is provided. Matrix and integral degrees are nonnegative; typed chains may be negative, while typed cochain actions require positive degree. Absolute actions require both subcomplexes empty. Algebraic reversal need not coincide with recomputing a geometric prism."]
        if operation and operation_name in ("are-homotopic", "between", "solution-generators"):
            value["known_limitations"].append("The flattened system allows at most 256 total equations sum_k targetRank(k)*sourceRank(k) and 256 total unknown coefficients sum_k targetRank(k+1)*sourceRank(k), counting zero equations and equal endpoints. These aggregate bounds are stronger than the carrier's per-basis bounds. One 5000000-unit budget includes system construction, Smith reduction, coordinate decoding and validation of every returned witness. Any bound or work exhaustion raises IMPLEMENTATION_FAILURE, never false, undefinedness or a truncated list. Coefficient bit lengths are unbounded. Solutions depend deterministically on retained labelled bases; they need not be geometric or shortest.")
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf")
    if owner == "SimplicialChainMapAlgebra":
        value["required_invariants"].append("Full labelled pairs and all integral degree matrices are retained. Quotient boundary equations are checked in every degree. Composition applies the right operand first; parallel addition and integer scaling induce additive integral homology and contravariant cohomology maps. Strict inverses require unimodular matrices in every degree, independently of induced homology isomorphisms.")
        value["known_limitations"] += ["At most 4096 nonempty simplices per pair component and at most 256 simplices in each quotient basis, filtered before the bound. One 5000000-unit budget covers each construction, conversion, composite or inverse including final validation, and each complete integral map list. Resource exhaustion raises IMPLEMENTATION_FAILURE without partial results or false predicates. Integer coefficient bit lengths are unbounded.",
            "Degree-zero maps over Z on finite simplicial quotient chains only. Raw ChainMap.data is immutable supplied data, not a validated map. Matrix and integral map degrees are nonnegative; typed chains allow negative zero groups. Absolute actions require both subcomplexes empty. Arbitrary chain maps need not preserve augmentation or cup products, come from continuous or simplicial vertex maps, extend to compatible ambient/subcomplex maps, or give a homotopy equivalence. ChainHomotopy separately represents supplied integral homotopy data and solves bounded integral homotopy systems between parallel maps. Geometric homotopy search, other coefficients and persistent homology remain outside scope."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf")
    if operation and ((owner == "SimplicialChainMapAlgebra" and operation_name in ("is-homotopy-equivalence", "homotopy-inverse"))
                      or (owner == "SimplicialChainHomotopyAlgebra" and operation_name == "inverse-homotopies")
                      or (owner == "SimplicialChainMapClassAlgebra" and operation_name in ("is-isomorphism", "inverse"))):
        value["known_limitations"].append("The simultaneous inverse system allows at most 256 total equations sum_k(s_k^2+t_k^2+s_(k-1)*t_k), with s_-1=0, and 256 total unknown coefficients sum_k(s_k*t_k+s_(k+1)*s_k+t_(k+1)*t_k), including zero rows and obvious identities. One 5000000-unit budget covers system construction, Smith solving, all reverse-map/composite/identity constructions and both witness validations. Class inversion also includes the reverse Hom reduction, projection and canonical lift in the same budget; separately successful stages may fail when combined. Exhaustion raises IMPLEMENTATION_FAILURE, not false, undefinedness or partial output. Coefficient bit lengths are unbounded. Decisions and representative choices concern finite integral quotient chains, not geometric homotopy equivalence.")
        value["references"].append("https://stacks.math.columbia.edu/tag/010V")
    if owner == "SimplicialCollapseSequenceAlgebra":
        value["required_invariants"].append("Exhaustive collapse search preserves every requested target face, checks the full target subcomplex and both component Euler characteristics, and explores free faces in depth-first size/lexicographic order. It caches only unsuccessful suffix states, preserving all distinct successful prefixes during enumeration. Returned witnesses retain the same validated sequence and integral operators as supplied or greedy sequences. Collapse to a point is distinct from contractibility.")
        value["known_limitations"].append("Exhaustive searches allow at most 4096 distinct intermediate pairs and 1024 returned sequences. The required number of steps is half the difference in ambient nonempty face counts; more than 256 steps is an implementation failure after structural obstruction checks. A single 5000000-unit budget covers all branches, free-face discovery, collapse construction and validation of every returned witness. No resource limit is reported as false, undefinedness or a truncated list. Only compatible codimension-one collapses are searched: no expansions, relabellings, subdivisions, general discrete Morse matchings or contractibility decisions.")
        value["references"] += ["https://arxiv.org/abs/1404.4239", "https://doc.sagemath.org/html/en/reference/topology/sage/topology/simplicial_complex_examples.html#sage.topology.simplicial_complex_examples.DunceHat"]
        value["required_invariants"].append("Every step removes a compatible nonempty codimension-one free face and its unique maximal coface, both inside or both outside the subcomplex. Full labelled intermediate pairs match exactly. The chronological composite R splits final inclusion i strictly, with boundary H + H boundary = identity - i# R. H sums step homotopies transported by preceding retractions and inclusions. Transposes give dual identities and contravariant cochain actions; integral comparison maps retain presentations and torsion. Eight typed actions use actual second operand wrappers.")
        value["known_limitations"] += ["Zero through 256 steps, at most 4096 nonempty simplices per component and signed int labels. Geometric reduction does not require small chain groups. Every required quotient basis is filtered before its 256-simplex bound, including intermediate bases. One 5000000-unit budget covers each entire greedy reduction including every search, collapse and final validation, each concatenation or append with validation, each composite matrix or typed action, each complete flat matrix list, and each integral map or complete two-map list. Exhaustion raises IMPLEMENTATION_FAILURE without partial results; integer coefficient bit lengths are unbounded.",
            "Greedy choices depend on labels and need not find a point even when another sequence can; no canonical core or collapsibility decision follows from greedy reduction alone. Separate exhaustive search backtracks to decide collapsibility within its bounds. Neither approach decides contractibility or general homotopy equivalence, or adds expansions. General discrete Morse matchings, arbitrary chain homotopies and other coefficient rings remain outside scope. The retraction need not be a vertex map or supply a contiguity-path HomotopyEquivalence. Matrix/integral degrees are nonnegative, typed chains admit negative zero groups, typed cochain homotopies require positive degree, and absolute actions require an empty subcomplex. Raw cochain-product compatibility is not asserted."]
        value["references"].append("https://e.math.cornell.edu/people/Kimball_Strong/notes/evasiveness.pdf")
    if owner == "SimplicialCollapseAlgebra":
        value["required_invariants"].append("The removed nonempty face tau has exactly one strict coface sigma of dimension one greater. Both lie inside the subcomplex or both outside it, so the full labelled pair is preserved. With epsilon the boundary incidence, the chain retraction replaces tau by -epsilon times the other faces of boundary sigma, kills sigma and fixes all other simplices. The homotopy H(tau)=epsilon*sigma satisfies boundary H + H boundary = identity - i# R; R i# = identity. Transposes give the dual identities, and all four induced integral comparison maps retain full presentations and torsion.")
        value["known_limitations"] += ["At most 4096 nonempty simplices per input component, with signed int vertex labels. Geometric free-face search and construction do not require small chain groups; every matrix and integral computation uses quotient bases filtered before the 256-simplex bound. Each search, constructor, matrix, typed action, complete flat matrix list, integral map and complete two-map list has a shared 5000000-unit computation budget. Exhaustion raises IMPLEMENTATION_FAILURE, never a partial list or false predicate. Integer coefficient bit lengths remain unbounded.",
            "Only one compatible codimension-one elementary collapse is retained here; CollapseSequence separately supplies checked concatenation, greedy reduction and bounded exhaustive collapsibility search. There is no expansion search, general discrete Morse matching or contractibility decision. The empty face is excluded, so an isolated point cannot collapse to the empty complex in this unreduced theory. The chain retraction need not come from a simplicial vertex map and does not supply a HomotopyEquivalence value in the existing contiguity-path carrier. Matrix and integral map degrees are nonnegative; typed chains admit negative zero groups and typed cochain homotopies require positive degree. Absolute actions require an empty subcomplex. General coefficient rings and raw cochain-product compatibility are outside scope."]
        value["references"] += ["https://macaulay2.com/doc/Macaulay2-1.21/share/doc/Macaulay2/SimplicialComplexes/html/_elementary__Collapse_lp__Simplicial__Complex_cm__Ring__Element_rp.html", "https://e.math.cornell.edu/people/Kimball_Strong/notes/evasiveness.pdf"]
    if owner == "SimplicialSubdivisionAlgebra":
        value["required_invariants"].append("Subdivision simplices are strict inclusion chains of nonempty original faces. Original faces are ordered by size then lexicographic integer labels, and the subcomplex shares the ambient vertex dictionary. Face images define functorial subdivision maps even when vertices collapse. Last-vertex maps induce integral isomorphisms; their naturality under arbitrary vertex maps is witnessed by an explicit contiguous pair, not necessarily equality of raw maps.")
        value["required_invariants"].append("The signed subdivision chain map S has strict left inverse l#, with boundary P + P boundary = identity - S l# on subdivided quotient chains. Transposes give the dual cochain identity. Sparse absolute carrier-cone calculations precede quotient projection; filtering intermediate subcomplex terms can change the result. S is natural for arbitrary simplicial maps; the chosen P need not be natural under vertex relabelling.")
        value["known_limitations"] += ["Both input and output complexes have at most 4096 nonempty simplices. Each constructor, induced map including target subdivision, naturality witness including compositions, homology/cohomology map, map-plus-inverse and entire two-map list shares one 5000000-unit budget. Every required integral quotient basis has at most 256 simplices, filtered before the basis bound. Resource exhaustion raises IMPLEMENTATION_FAILURE without partial results; integer coefficient bit lengths are unbounded.",
            "Only canonical barycentric subdivision of finite labelled abstract pairs is represented. Original vertex labels are signed ints; output labels encode faces rather than geometric barycenters. Matrix degrees are nonnegative; typed chains allow negative zero groups, and typed cochain homotopies require positive degree. Each matrix, typed action and entire flat matrix list shares one 5000000-unit work budget, with sparse caches local to that computation. No geometric embedding, arbitrary subdivision, simplicial approximation search, continuous-map carrier or other coefficient ring is supplied. Subdivision need not preserve strong homotopy type, so no HomotopyEquivalence between a complex and its subdivision is asserted. The exposed chain homotopy does not assert a simplicial vertex-map inverse or multiplicativity of raw cochain pullbacks."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf", "https://doc.sagemath.org/html/en/reference/topology/sage/topology/simplicial_complex.html", "https://arxiv.org/abs/0907.2954"]
    if owner == "FiniteMarkovAlgebra":
        value["required_invariants"].append("Rows are normalized nonnegative rational measures using the actual integer Algebra. Complete source/target finite sets are retained and ordered by integer label, separately from positive support.")
        value["known_limitations"].append("Each boundary has at most 64 states; powers and marginal orbits accept at most 10000 steps. Each whole composition, power, orbit, graph analysis or linear-system calculation has a conservative 5000000-unit work budget, with dense shape-based charges even for sparse rows. Exhaustion raises IMPLEMENTATION_FAILURE, never a false stationary result or truncated list. Coefficient bit lengths are unbounded.")
        value["known_limitations"].append("Finite discrete-time kernels on integer states only. Empty sources are allowed; chain operations require equal declared boundaries. There is no continuous-time generator, path sampler, convergence certification, mixing-time calculation or infinite-state process. Mean hitting times are an all-state rational vector and are undefined if any entry is infinite.")
        value["references"].append("https://quanteconpy.readthedocs.io/en/latest/markov/core.html")
        value["references"].append("https://python.quantecon.org/finite_markov.html")
    if owner == "FiniteSimplicialAlgebra":
        value["known_limitations"] += ["Construction materializes faces and caps each input facet at 20 vertices.",
            "Integral homology, rational Betti numbers and boundary Smith factors allow at most 256 simplices in each required degree and share a 5000000-unit Smith-reduction budget per complete calculation. Exhaustion raises IMPLEMENTATION_FAILURE, never a partial invariant list. BigInteger coefficient bit lengths are unbounded.",
            "These homology operations return isomorphism types. IntegralHomology.at-degree separately constructs cycle representatives, bounding chains and degreewise induced maps. SimplicialCochain supplies integral cohomology and cup products. No persistence or homeomorphism decision is implemented. Existing betti-number and betti-numbers retain F2 coefficients."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATchapters.html")
        value["references"].append("https://doc.sagemath.org/html/en/reference/topology/sage/topology/simplicial_complex_examples.html")
    if owner == "AbelianGroupTypeAlgebra":
        value["required_invariants"].append("Free rank is nonnegative; canonical torsion factors are greater than one and each divides the next. Equality classifies group isomorphism types.")
        value["known_limitations"] += ["At most 256 canonical torsion factors and 1024 supplied/intermediate cyclic factors; exhaustion raises IMPLEMENTATION_FAILURE. Free rank and coefficient bit lengths are arbitrary precision. Normalization uses gcd/lcm without prime factorization.",
            "No chosen group elements, presentations, generators, homomorphisms or extension witnesses are represented. Hom, tensor, Tor_1 and Ext^1 classify resulting abelian groups only; arbitrary modules and higher derived functors are outside this scope."]
        value["references"].append("https://doc.sagemath.org/html/en/reference/groups/sage/groups/additive_abelian/additive_abelian_group.html")
    if owner in ("IntegerVectorFamily", "IntegerMatrixFamily"):
        value["known_limitations"].append("Each coordinate dimension is at most 256; integer coefficient bit lengths remain unbounded. Oversized representations raise IMPLEMENTATION_FAILURE. No floating-point approximation or coordinate rounding is used.")
    if owner == "AbelianGroupHomomorphismAlgebra":
        value["required_invariants"].append("The normalized target Smith-coordinate columns respect all source relations. Both actual boundary presentations are retained; isomorphic groups are not implicitly identified.")
        value["known_limitations"] += ["Every auxiliary matrix, including [M,-R_target], is limited to 256 rows and columns. Each compound map computation shares a 5000000-unit integer work budget across reductions, solves and products. Dense costs apply even to identities; exhaustion raises IMPLEMENTATION_FAILURE and never a false decision. Integer bit lengths remain unbounded.",
            "Only finitely presented abelian groups over Z. Preimage returns one representative, not a full fiber or a minimal-norm lift. No automatic isomorphism search, arbitrary module coefficients, subgroup lattice enumeration or nonabelian maps are implemented. IntegralHomology separately constructs induced maps from supplied degree matrices."]
        value["references"].append("https://doc.sagemath.org/html/en/reference/modules/sage/modules/fg_pid/fgp_morphism.html")
    if owner == "IntegralHomologyAlgebra":
        value["required_invariants"].append("Consecutive integer boundaries compose to zero. Cycles use a full integral kernel basis; homology retains the quotient by actual integral boundaries. Induced maps respect these quotients.")
        value["known_limitations"] += ["Every chain and auxiliary matrix dimension is at most 256. Each construction, solve, generator computation or induced-map calculation shares a 5000000-unit work budget across Smith reductions and matrix products. Dense costs apply to sparse and identity matrices; exhaustion raises IMPLEMENTATION_FAILURE, never false or a truncated witness list. Integer bit lengths remain unbounded.",
            "One degree of a finite free integer chain complex only. Chain coordinates require the retained basis convention; quotient elements retain the resulting presented group. A representative is a set-theoretic section, not generally an additive section or shortest cycle. The supplied degree map is checked for cycle and boundary preservation. SimplicialMap constructs vertex-defined chain maps; RelativeComplex constructs relative homology and long exact sequence maps. SimplicialCochain supplies integral cohomology using dual differentials and cup products. Arbitrary complete chain-map builders, reduced homology and persistence remain outside scope."]
        value["references"] += ["https://doc.sagemath.org/html/en/reference/homology/sage/homology/chain_complex.html",
                                "https://doc.sagemath.org/html/en/reference/homology/sage/homology/homology_morphism.html"]
    if owner == "FiniteSimplicialMapAlgebra":
        value["required_invariants"].append("Vertex maps are total on the declared source and preserve every nonempty simplex. Chain matrices commute with the oriented integral boundaries and respect composition, including collapsed simplices.")
        value["known_limitations"] += ["Map construction allows at most 4096 nonempty simplices per complex. Each matrix degree and required homology boundary has at most 256 simplices. Each compound chain/homology calculation has a shared 5000000-unit integer work budget; flat degree lists share it across all outputs. Resource exhaustion raises IMPLEMENTATION_FAILURE, never false or a partial list; coefficient bit lengths remain unbounded.",
            "Finite abstract complexes with Java int vertex labels, exposed through Z-valued native operations. Homology is unreduced over Z. RelativeComplex separately supplies relative homology and long exact sequence maps; SimplicialCochain supplies contravariant integral cohomology maps. SimplicialSubdivision separately supplies barycentric subdivision and integral comparison maps. No arbitrary subdivision, simplicial approximation, arbitrary chain-map builder, contiguity-chain or general homotopy search or persistent homology is provided. Vertex-surjective maps need not hit every simplex."]
        value["references"] += ["https://doc.sagemath.org/html/en/reference/topology/sage/topology/simplicial_complex_morphism.html",
                                "https://doc.sagemath.org/html/en/reference/homology/sage/homology/chain_complex_morphism.html"]
    if owner == "RelativeSimplicialAlgebra":
        value["required_invariants"].append("The retained A is a labelled subcomplex of X. Relative chains are the quotient C(X)/C(A), with increasing-vertex orientations and unreduced integral homology. Inclusion, quotient and connecting maps retain their actual homology presentations.")
        value["known_limitations"] += ["Each complex has at most 4096 nonempty simplices. Each required matrix basis has at most 256 simplices; relative bases are filtered before this bound, while ambient/subcomplex matrices require their own full bases. A compound homology or map calculation, whole degree list or long-exact segment shares a 5000000-unit integer work budget. Exhaustion raises IMPLEMENTATION_FAILURE, never a false predicate or a partial list; integer bit lengths remain unbounded.",
            "Finite labelled simplicial pairs over Z only. The zero-on-A lift is a chain-group section, generally not a chain map. The connecting chain matrix need only preserve cycles and boundaries. RelativeMap supplies simplicial maps between pairs; SimplicialCover supplies excision for a two-subcomplex union. RelativeCochain supplies relative cohomology, cup products and natural long exact cohomology sequences. Reduced homology, persistent homology, general topological excision and homotopy search remain outside scope."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/AT.pdf",
                                "https://doc.sagemath.org/html/en/reference/topology/sage/topology/simplicial_complex.html"]
    if owner == "RelativeSimplicialMapAlgebra":
        value["required_invariants"].append("The full ambient map is simplicial and carries every A simplex into B. Relative chain matrices commute with boundaries; relative homology preserves composition and commutes with all three long exact sequence squares.")
        value["required_invariants"].append("Isomorphism search exhausts vertex bijections in ascending source/target image order. Incident-face profiles and partial simplex images prune candidates; equality of both component face counts plus preservation by a bijection ensures inverse preservation.")
        value["known_limitations"].append("Isomorphism search allows at most 64 ambient vertices on each side. Whole-list enumeration allows at most 1024 maps; first-witness and predicate searches do not enumerate later maps. The entire search and validation of every emitted map share one 5000000-unit budget. Limits raise IMPLEMENTATION_FAILURE without false answers or partial lists. Search is exhaustive and may take factorial work; canonical relabelling and graph-isomorphism heuristics beyond incident-face profiles are not supplied.")
        value["known_limitations"] += ["Each boundary complex has at most 4096 nonempty simplices. Each required matrix basis has at most 256 simplices. Relative matrices filter both bases before this bound; ambient and subcomplex homology operations require their own full bases. Each compound homology computation, entire degree list or four-map naturality list shares a 5000000-unit work budget. Exhaustion raises IMPLEMENTATION_FAILURE, never a false predicate or a partial list; integer bit lengths remain unbounded.",
            "Finite labelled simplicial maps over Z only. Contiguity is a sufficient condition, not a general homotopy decision. SimplicialCover constructs the excision map for a two-subcomplex union separately. RelativeCochain supplies contravariant relative cohomology maps and natural exact sequences. HomotopyPath supplies explicit integral prisms; HomotopyEquivalence can decide absolute strong homotopy type through cores within its limits. No arbitrary relative chain-map builder, reduced homology, persistent homology, arbitrary subdivision or continuous-map representation is supplied."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/AT.pdf",
                                "https://doc.sagemath.org/html/en/reference/topology/sage/topology/simplicial_complex_morphism.html"]
    if owner == "SimplicialCoverAlgebra":
        value["required_invariants"].append("The ordered pieces cover their actual simplex-wise union. Sum chains use left then right coordinates; intersection inclusion is (i,-j), union is addition, and connecting homology uses the boundary of the left part. Homology and cohomology are unreduced over Z with retained presentations. The dual short exact cochain sequence gives restriction, left-minus-right difference and degree-raising connecting cohomology maps.")
        value["known_limitations"] += ["The union has at most 4096 nonempty simplices. Every required matrix dimension is at most 256, including the sum of both chain ranks for block matrices. Each compound homology/cohomology/map calculation, whole degree list or three-map exact segment shares a 5000000-unit integer work budget. Exhaustion raises IMPLEMENTATION_FAILURE, never a false result or truncated list; coefficient bit lengths remain unbounded.",
            "Two finite labelled subcomplexes only. The splitting is a chain-group section, not generally a chain map or homology splitting. Excision is the explicit simplicial inclusion (A,A intersection B)->(A union B,B), not arbitrary topological excision. CoverMap supplies piece-preserving simplicial maps and Mayer-Vietoris/excision naturality. Many-set covers, reduced/relative Mayer-Vietoris, spectral sequences and continuous covers remain outside scope."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/AT.pdf", "https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf"]
    if owner == "RelativeSimplicialCochainAlgebra":
        value["required_invariants"].append("Relative cochains vanish on the subcomplex and use dual quotient bases. Extension into absolute cochains commutes with coboundary. Cup products vanish on the union of both input subcomplexes. The cohomology connecting map raises degree; pair maps reverse direction and commute with all long exact sequence squares.")
        value["known_limitations"] += ["Each pair complex has at most 4096 nonempty simplices. Every required vector/matrix basis has at most 256 simplices; relative bases are filtered before the limit, whereas absolute extension, restriction and exact sequences need the required full ambient/subcomplex bases. Each compound cohomology/class/product/map computation, entire degree list, three-map segment or four-map naturality list shares a 5000000-unit work budget. Exhaustion raises IMPLEMENTATION_FAILURE without false predicates or partial lists; integer bit lengths remain unbounded.",
            "Only homogeneous unreduced integral cochains on labelled simplicial pairs are represented. There is no general unit on a nonempty relative subcomplex; absolute cochains give the two-sided module action. Addition requires the same full pair and degree; cup products may change the pair by taking the union of subcomplexes. Abelian class wrappers retain presentations, while the cochain provides geometric context for representatives. The connecting cochain formula need not commute with pair maps, although its cohomology map does. Mixed-degree ring carriers, other coefficients, explicit cup homotopies, higher cohomology operations, persistence and continuous maps remain outside scope."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf")
    if owner == "SimplicialCochainAlgebra":
        value["required_invariants"].append("Homogeneous integer cochains retain the full complex and degree. The differential is dual to the oriented boundary; the Alexander-Whitney cup product satisfies the signed Leibniz rule. Pullback commutes with coboundary and reverses composition. Cup commutativity and naturality for arbitrary vertex maps hold on cohomology, not generally on cochains.")
        value["known_limitations"] += ["Each complex has at most 4096 nonempty simplices, and every required vector/matrix basis has at most 256 simplices. Each compound cohomology construction, class projection, representative computation, cup-class or induced map shares a 5000000-unit integer work budget; each entire degree list shares that budget across all outputs. Exhaustion raises IMPLEMENTATION_FAILURE, never false or a truncated list. Integer bit lengths remain unbounded.",
            "Only homogeneous unreduced integral cochains on finite labelled abstract complexes are represented. Addition requires equal degree and complex; cup adds degrees, so this carrier is a family rather than one additive group across all inputs. Classes retain an abelian presentation, not geometric labels; the cochain supplies the complex and degree for reconstruction. RelativeCochain supplies integral relative cup products and natural long exact cohomology sequences; SimplicialChain supplies absolute cap products and Kronecker pairing, and RelativeChain supplies the two standard relative cap products, and RelativeCap supplies independently chosen subcomplexes A and B. No mixed-degree ring carrier, other coefficient rings, explicit cup homotopies, Steenrod operations, persistence, arbitrary subdivision or continuous maps are supplied."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf")
    if owner == "SimplicialCoverMapAlgebra":
        value["required_invariants"].append("The union map preserves each ordered piece simplex by simplex. Block-diagonal sum maps commute with boundaries and the signed intersection and union maps. Induced homology maps are covariant and cohomology maps contravariant; both commute with their three Mayer-Vietoris squares. The two relative maps commute with excision.")
        value["known_limitations"] += ["Each union has at most 4096 nonempty simplices. Each required matrix dimension is at most 256, including the combined left and right chain ranks. Every compound homology/cohomology computation, entire degree list or four-map naturality list shares a 5000000-unit work budget. Exhaustion raises IMPLEMENTATION_FAILURE, never a false predicate or a partial list; integer bit lengths remain unbounded.",
            "Only piece-preserving simplicial maps of ordered two-subcomplex covers are represented. The chosen chain-group splittings and connecting chain matrices need not commute with cover maps; connecting cochain matrices also need not commute, while both connecting squares are natural on homology and cohomology. Contiguity is sufficient, not a general homotopy decision. No arbitrary chain-map builder, explicit chain-homotopy witness, many-set covers, reduced/relative Mayer-Vietoris, persistence, arbitrary subdivision or continuous-map representation is supplied."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/AT.pdf", "https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf"]
    if owner == "SimplicialChainAlgebra":
        value["required_invariants"].append("Integral chains retain the full complex and integer degree; negative degrees contain only zero. Cap evaluates on the front face and retains the back face, satisfying boundary(c cap phi)=(-1)^p(boundary(c) cap phi-c cap coboundary(phi)). Cycle-cocycle cap products descend to homology, obey the cup-module law and are natural on homology under arbitrary simplicial vertex maps.")
        value["known_limitations"] += ["Each complex has at most 4096 nonempty simplices; every required matrix/vector basis has at most 256 simplices, including adjacent degrees and cap source/target bases. Each compound homology, class, cap-class, induced-map or generator-list computation shares one 5000000-unit integer work budget. Exhaustion raises IMPLEMENTATION_FAILURE without a false predicate or partial list. Integer coefficient bit lengths are unbounded.",
            "Only homogeneous unreduced integral chains on finite labelled abstract complexes are represented. Chain addition requires equal full complexes and degrees. Homology class wrappers retain presentations, while chains supply geometric context. The chosen sorted cap formula is not generally natural on chains under arbitrary vertex relabelling, although it is natural on homology. RelativeChain supplies quotient chains and the two standard relative cap products. A cap cohomology map does not certify manifold status, orientation or a fundamental class. RelativeCap supplies general cap products with explicit A and B. Automatic fundamental-class construction, other coefficients, mixed-degree chains, Poincare-duality certification and explicit cap homotopies remain outside scope."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf")
    if owner == "SimplicialHomotopyEquivalenceAlgebra":
        value["required_invariants"].append("Forward and backward maps have opposite full labelled pairs. The retained source path runs from Id_X to g after f, and the target path from Id_Y to f after g. Their integral prisms show that forward/backward induced homology maps are mutual inverses, as are the contravariant cohomology maps. Equality includes both complete witnesses.")
        value["required_invariants"].append("Absolute complexes have the same strong homotopy type exactly when their strong cores are isomorphic. The generated maps pass through the two core retractions and the selected core isomorphism, with the original two reduction paths providing exact inverse witnesses.")
        value["known_limitations"].append("Automatic strong-type comparison accepts absolute FiniteComplex operands only. Each reduced core may have at most 64 vertices for isomorphism search; the original complexes may have more if they reduce within the existing stage and work limits. Both reductions, search, generated maps and endpoint checks share one 5000000-unit budget. False excludes strong equivalence, not ordinary homotopy equivalence; differently subdivided circles illustrate the distinction. Relative core classification is not supplied.")
        value["known_limitations"] += ["Each witness has 1 through 256 stages, and each boundary complex at most 4096 nonempty simplices. Required homology/cohomology quotient bases are filtered before the 256-simplex bound; geometric reduction itself has no 256-vertex basis limit. Each equivalence construction, entire composition including transported-path revalidation, entire search/reduction including final witness validation, and entire two-map homology/cohomology list shares one 5000000-unit work budget. Exhaustion raises IMPLEMENTATION_FAILURE without partial results; integer coefficient bit lengths are unbounded.",
            "Supplied finite contiguity paths are checked; dominated-vertex reductions construct a restricted family automatically. SimplicialCollapse separately constructs compatible elementary face cancellations with chain/cochain witnesses. CollapseSequence separately supplies greedy sequences and bounded exhaustive collapse search. There is no general homotopy-equivalence or contractibility decision, arbitrary subdivision, arbitrary chain-homotopy carrier or other coefficient ring. General supplied data need not be a strict simplicial isomorphism or deformation retraction. Generated strong collapses have an inclusion inverse and paths fixing the final target. Label-based choices are deterministic, not invariant under relabelling; no uniqueness claim is made for relative terminal pairs. At most 255 deletions fit the retained witness. Composition with a homotopy inverse need not equal the strict identity witness. Induced map degrees are nonnegative."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/ATch0.pdf", "https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf", "https://arxiv.org/abs/0907.2954"]
    if owner == "SimplicialHomotopyPathAlgebra":
        value["required_invariants"].append("Every stage retains the same full source and target pairs, and every consecutive pair is contiguous in both target components. Accumulated prisms telescope between the first and last maps, with dual cochain identities. Concatenation preserves the full ordered path; stationary paths are its units. Native chain/cochain actions use the actual second operand wrappers.")
        value["known_limitations"] += ["At least one and at most 256 stages, giving at most 255 steps. Each boundary complex has at most 4096 nonempty simplices and every required quotient basis at most 256, filtered before the basis bound. Each constructor, composition including revalidation, matrix sum, typed action and entire flat degree list shares one 5000000-unit work budget. Resource failures raise IMPLEMENTATION_FAILURE without partial results; coefficient bit lengths are unbounded.",
            "Stages must be supplied; there is no homotopy search, arbitrary subdivision, arbitrary chain-homotopy carrier, other coefficient ring or general continuous homotopy-equivalence decision. Endpoint equality does not identify paths; loops can produce nonzero cycles. Reversal recomputes prisms and need not negate them. Precomposition recomputes the sorted prism and need not equal right multiplication by the source chain map. Typed cochain actions require positive degree; matrix APIs retain the degree-zero zero-row shape. Absolute actions require empty subcomplexes."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf")
    if owner == "SimplicialHomotopyAlgebra":
        value["required_invariants"].append("Ordered contiguous maps retain equal full source/target pairs and contiguity in both target components. The oriented integral prism obeys boundary P + P boundary = to# - from#, and its transpose obeys the dual cochain identity. Typed actions retain complete contexts and use actual second operand wrappers.")
        value["known_limitations"] += ["At most 4096 nonempty simplices per boundary complex and 256 simplices per required quotient basis, filtered before the dimension check. Each matrix, typed action and entire flat degree list shares one 5000000-unit work budget. Resource failures are IMPLEMENTATION_FAILURE without partial results. Integer bit lengths are unbounded.",
            "This is a specific prism for a single contiguous pair, not a search for homotopies or an arbitrary chain-homotopy carrier. HomotopyPath concatenates supplied witnesses, and HomotopyEquivalence checks supplied inverse witnesses; no general homotopy-equivalence decision is supplied. Endpoint reversal need not negate the prism. Matrix degrees are nonnegative; typed chain actions allow negative zero groups and typed cochain actions require positive degree. Absolute actions require empty subcomplexes. Other coefficients, arbitrary subdivision and higher cup/cap homotopies remain outside scope."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf")
    if owner == "RelativeSimplicialTripleAlgebra":
        value["required_invariants"].append("The full labelled inclusions B subset A subset X are enforced. Filtered quotient chains give a short exact sequence, and the dual cochains give the reversed short exact sequence. The induced long exact sequences retain integral presentations and torsion; they are natural under maps preserving both subcomplexes. Typed connecting outputs use the actual registered second operand wrappers.")
        value["known_limitations"] += ["At most 4096 nonempty simplices per complex and 256 simplices in each required quotient basis, filtered before dimension checks. Adjacent degrees must fit for homology/cohomology. Every compound map and each entire three-map segment shares one 5000000-unit work budget across all models and induction; failure is IMPLEMENTATION_FAILURE, without false predicates or partial lists. Integer bit lengths are unbounded.",
            "Only finite labelled simplicial triples and unreduced integral (co)homology are represented. Matrix and exact-sequence operations require nonnegative degrees; typed chain operations allow negative zero groups. Zero-on-A/B sections and connecting matrices need not be natural on arbitrary chains/cochains, although their induced maps are natural. TripleMap supplies maps of triples and both naturality diagrams. SimplicialHomotopy supplies prism witnesses for contiguous endpoint pair maps. Arbitrary chain-map builders, other coefficients, arbitrary subdivision and continuous-map representations remain outside scope."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf", "https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf"]
    if owner == "RelativeSimplicialTripleMapAlgebra":
        value["required_invariants"].append("The common ambient vertex map preserves both nested subcomplexes and induces compatible outer, total and inner RelativeMaps. Composition is covariant for homology and contravariant for cohomology. Four-map lists retain source/target presentations and make all six exact-sequence naturality squares commute. All results belong to actual registered Algebra instances.")
        value["known_limitations"] += ["At most 4096 nonempty simplices per complex and 256 simplices per required quotient basis, filtered before dimension checks. Induced maps require adjacent bases to fit. Every scalar induced map and each entire four-map list shares one 5000000-unit work budget across its quotient models and induction. Construction, composition, restriction, image/corestriction and contiguity also share their own work budget. Exhaustion raises IMPLEMENTATION_FAILURE, without partial lists or false predicates; integer bit lengths are unbounded.",
            "Only finite labelled simplicial triples and their simplex-preserving vertex maps are represented. Degrees are nonnegative; the degree-zero homology naturality list retains the typed degree-minus-one zero presentations. Connecting chain/cochain matrices need not themselves be natural, although induced maps are. Contiguity is sufficient for homotopy, not a complete homotopy decision. SimplicialHomotopy supplies prism witnesses for the exposed contiguous pair maps. No arbitrary chain maps, general homotopy search, other coefficient rings, arbitrary subdivision or continuous-map representation is supplied."]
        value["references"] += ["https://pi.math.cornell.edu/~hatcher/AT/ATch2.pdf", "https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf"]
    if owner == "RelativeCapProductAlgebra":
        value["required_invariants"].append("All three labelled pairs are checked: chain on (X,A union B), cochain on (X,A), target (X,B). The signed boundary identity holds on chains. Integral homology products are independent of representatives, natural on classes under maps preserving A and B, and compatible with relative cup products. All wrappers use the original registered algebras.")
        value["known_limitations"] += ["Each ambient complex has at most 4096 nonempty simplices. Each required quotient basis has at most 256 simplices, filtered before bounds; no full absolute basis is required unless selected by an empty subcomplex. Adjacent degrees must also fit for induced maps. Every compound class or induced-map operation shares one 5000000-unit integer work budget across validation, models and induction; exhaustion raises IMPLEMENTATION_FAILURE. Integer coefficient bit lengths are unbounded.",
            "Only homogeneous unreduced integral simplicial chains and cochains are represented. A and B must be explicit subcomplexes with the exact required union. Sorted cap representatives need not be natural on chains under arbitrary vertex maps; naturality is asserted on classes. Contexts fix a chain and target, not a bilinear-map carrier. Automatic orientations, fundamental classes, manifold/duality certification, arbitrary continuous maps, other coefficient rings, arbitrary subdivision and explicit cap homotopies remain outside scope."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf")
    if owner == "RelativeSimplicialChainAlgebra":
        value["required_invariants"].append("Quotient chains retain the full pair and integer degree. Projection commutes with boundary but zero-on-A lifting generally does not. Absolute cochains cap into relative chains; relative cochains on the same pair cap into absolute chains. Both products obey the signed boundary identity, descend to integral homology and are natural on classes under maps of pairs. All output wrappers belong to the actual registered result algebra.")
        value["known_limitations"] += ["Each boundary complex has at most 4096 nonempty simplices; every required matrix/vector basis has at most 256 simplices. Relative bases are filtered first, while absolute outputs/cochain actions and their adjacent homology degrees require the full corresponding bases to fit. Each compound homology, class, cap-class, induced-map or generator-list computation shares one 5000000-unit integer work budget. Exhaustion raises IMPLEMENTATION_FAILURE without false predicates or partial outputs; integer bit lengths are unbounded.",
            "Only homogeneous unreduced integral chains on labelled pairs are represented. Negative degrees contain only zero. Canonical lifts and sorted cap representatives need not be natural on chains, although the induced homology operations are natural. Supplied relative cycles are not certified fundamental classes. RelativeCap supplies general cap products with explicit A and B. Automatic orientation/fundamental-class construction, mixed-degree chains, other coefficients, explicit cap homotopies and manifold/Lefschetz-duality certification remain outside scope."]
        value["references"].append("https://pi.math.cornell.edu/~hatcher/AT/ATch3.pdf")
    if owner in ("PresentedAbelianGroupAlgebra", "AbelianGroupElementAlgebra"):
        value["required_invariants"].append("Relations are integer matrix columns. Each presentation retains the Smith-coordinate map; element equality and arithmetic respect that presentation, not only its abstract isomorphism type.")
        value["known_limitations"] += ["Presentations allow at most 256 generators and 256 relations. Construction and representative lifting use bounded integer Smith calculations with a 5000000-unit budget per calculation; exhaustion is IMPLEMENTATION_FAILURE. Coefficient bit lengths remain unbounded.",
            "Finite element, cyclic-subgroup and scaling-fiber enumeration is capped at 4096 results; oversized finite outputs raise IMPLEMENTATION_FAILURE without a truncated result. Infinite outputs are outside these flat operations.",
            "Only finitely presented abelian groups over Z are represented. Explicit maps and their kernel/image/cokernel presentations live in AbelianGroupHomomorphism; IntegralHomology supplies homology generators. These carriers alone do not enumerate subgroups or search for isomorphisms. Nonabelian group presentations are outside scope."]
        value["references"] += ["https://doc.sagemath.org/html/en/reference/groups/sage/groups/additive_abelian/additive_abelian_group.html",
                                "https://doc.sagemath.org/html/en/reference/modules/sage/modules/fg_pid/fgp_module.html"]
    if owner == "IntegerMatrixFamily":
        value["known_limitations"].append("Each matrix product, Smith reduction, lattice basis, inverse or solve calculation has a 5000000-unit integer work budget shared across reduction, witness updates and subsequent products. Dense costs apply even to sparse or identity inputs; exhaustion may occur below the dimension cap and is IMPLEMENTATION_FAILURE, never nonexistence or an incomplete basis.")
        value["known_limitations"].append("Matrices represent maps between finite free Z-modules. Cokernels return abelian-group isomorphism types, without quotient elements, quotient maps or arbitrary finitely presented module morphisms. No Hermite form, lattice reduction, shortest vector or minimal-norm integer optimization is provided.")
        value["references"].append("https://doc.sagemath.org/html/en/reference/matrices/sage/matrix/matrix_integer_dense.html")
    if owner == "FiniteIntegerRelationAlgebra":
        value["known_limitations"].append("Finite support only; equality includes source/target Algebra identity and pair equality. Function totality is restricted to an explicit finite carrier.")
    if owner == "FiniteIntegerFunctionAlgebra":
        value["known_limitations"].append("Finite stored maps only; this does not implement arbitrary callback or infinite-domain function spaces. Codomain equality is required for typed composition even if the actual range is smaller.")
        value["references"].append("https://doc.sagemath.org/html/en/reference/sets/sage/sets/finite_set_maps.html")
    if owner == "FiniteCategoryAlgebra":
        value["required_invariants"].append("Construction checks every composable pair and associativity triple, both identity laws and source/target typing.")
        value["known_limitations"].append("Table validation is capped at 128 arrows and objects; larger presentations raise IMPLEMENTATION_FAILURE. Functors have separate native registrations; arbitrary infinite categories and a proof-assistant kernel are not implemented.")
        value["references"].append("https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Category/Basic.html")
    if owner == "FiniteFunctorAlgebra":
        value["required_invariants"].append("Construction checks total maps, endpoint typing, identity preservation and every source composition.")
        value["known_limitations"].append("Both categories use the existing 128-arrow/object table cap. Only finite covariant functors are represented; is-equivalence is a decision criterion. Explicit witnesses are constructed separately by FiniteEquivalenceAlgebra.")
        value["references"] += ["https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Functor/Basic.html",
                                "https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Equivalence.html"]
    if owner == "FiniteNaturalTransformationAlgebra":
        value["required_invariants"].append("Functors are parallel, every component has the required endpoints, and all finite naturality squares commute.")
        value["known_limitations"].append("Underlying category tables retain the 128-arrow/object cap. Components are explicit finite maps; arbitrary infinite natural transformations are unimplemented. Finite diagram limits have separate bounded registrations in FiniteConeAlgebra.")
        value["references"] += ["https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/NatTrans.html",
                                "https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/NatIso.html"]
    if owner == "FiniteEquivalenceAlgebra":
        value["required_invariants"].append("Oppositely directed functors have an invertible unit Id_C -> G.F and counit F.G -> Id_D; both triangle identities are checked at every object.")
        value["known_limitations"].append("Finite category tables retain the 128-arrow/object cap. These are chosen adjoint-equivalence witnesses; composition with the reversed witness need not be strictly equal to identity witness data. General adjunctions and infinite categories are not implemented by this carrier.")
        value["references"].append("https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Equivalence.html")
    if owner == "FiniteAdjunctionAlgebra":
        value["required_invariants"].append("Oppositely directed functors, typed natural unit/counit and both triangle identities are checked; invertibility is not required.")
        value["known_limitations"].append("Finite categories retain the 128-arrow/object cap. Search is exhaustive only for these explicit finite tables, chooses one adjoint deterministically and does not enumerate all possible witnesses or handle infinite categories.")
        value["references"] += ["https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Adjunction/Basic.html",
                                "https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Adjunction/Comma.html",
                                "https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Adjunction/Opposites.html"]
    if owner == "FiniteConeAlgebra":
        value["required_invariants"].append("A retained target-category vertex has one typed leg to each diagram object, and all cone equations commute; limits additionally require unique factorization from every cone.")
        value["known_limitations"].append("Categories retain the 128-arrow/object cap. Each search is bounded at 10000 enumerated cones and 1000000 search steps; exhaustion raises IMPLEMENTATION_FAILURE. This is finite table search, not an infinite limit algorithm or formal proof.")
        value["references"] += ["https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Limits/Cones.html",
                                "https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Limits/IsLimit.html"]
    if owner == "FiniteCoconeAlgebra":
        value["required_invariants"].append("Each leg is F(j)->vertex, and F(f);leg_k = leg_j for every shape arrow f:j->k. Colimits require unique outgoing factorization for every cocone.")
        value["known_limitations"].append("The shared opposite-cone search retains the 128-arrow/object category cap, 10000 enumerated cones and 1000000 search steps. Exhaustion raises IMPLEMENTATION_FAILURE. Only explicit finite diagrams and categories are supported.")
        value["references"] += ["https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Limits/Cones.html",
                                "https://leanprover-community.github.io/mathlib4_docs/Mathlib/CategoryTheory/Limits/IsLimit.html"]
    if owner in ("RationalVectorFamily", "RationalMatrixFamily", "RationalAffineSpaceAlgebra"):
        value["references"].append("https://docs.sympy.org/latest/modules/matrices/matrices.html")
    if owner == "RationalTensorAlgebra":
        value["references"].append("https://docs.sympy.org/latest/modules/tensor/array.html")
        value["known_limitations"].append("Dense materialization is capped at order 32 and 1000000 entries per tensor; exceeding a cap raises IMPLEMENTATION_FAILURE, not mathematical nonexistence. Removing zero axes by contraction can exceed the result materialization cap.")
        value["known_limitations"].append("Standard coordinate spaces and coordinate contraction only; no covariant/contravariant axis labels, arbitrary metrics, basis-change witnesses, sparse storage or tensor bundles.")
        value["required_invariants"].append("Every axis dimension is nonnegative, scalar order is zero, coordinates are immutable and row-major, and entry count equals the shape product with the empty product equal to one.")
    if owner == "RationalExteriorAlgebra":
        value["references"].append("https://doc.sagemath.org/html/en/reference/algebras/sage/algebras/clifford_algebra_element.html")
        value["required_invariants"].append("Canonical immutable sparse coefficients use increasing coordinate basis wedges, remove zeros and retain ambient dimension; scalar and zero values do not erase that dimension.")
        value["known_limitations"].append("Dimension is capped at 20 and sparse intermediate/output support at 100000 terms. Wedge and each complete induced matrix action allow at most 1000000 candidate coefficient products; cap exhaustion raises IMPLEMENTATION_FAILURE.")
        value["known_limitations"].append("Coordinate multivectors over Q only, with the standard positive Euclidean metric and orientation for Hodge star and insertion. No arbitrary metrics, basis-change witnesses, differential forms on manifolds or exterior derivative are supplied by this carrier.")
    if owner == "RationalQuaternionAlgebra":
        value["references"].append("https://docs.sympy.org/latest/modules/algebras.html")
        value["required_invariants"].append("All four Hamilton coefficients are exact rationals. Every nonzero member has positive squared norm and an inverse; noncommutative multiplication order is retained.")
        value["known_limitations"].append("This is the rational Hamilton division algebra, not every real quaternion. Rotation recovery returns a projective representative, which need not have unit norm; no irrational normalization, Euler angles or approximate matrix fitting is provided.")
    if owner in ("RationalMultivariatePolynomialAlgebra", "RationalPolynomialMapAlgebra"):
        value["references"] += ["https://docs.sympy.org/latest/modules/polys/reference.html",
                                "https://docs.sympy.org/latest/modules/matrices/matrices.html"]
        value["required_invariants"].append("Each scalar polynomial retains its positive variable count, with immutable nonnegative exponent tuples and canonical nonzero rational coefficients. Map components share an input space and retain output order.")
        value["known_limitations"].append("At most 32 input variables and 32 map components, total monomial degree 10000, and 100000 nonzero terms per scalar intermediate/output. A multiply, power or complete substitution/composition allows 1000000 candidate coefficient products; exponents for pow are capped at 10000. Cap exhaustion raises IMPLEMENTATION_FAILURE, not mathematical undefinedness.")
        value["known_limitations"].append("Exact rational polynomial coordinate calculus only, with positive dimensions and standard Euclidean coordinates. No arbitrary differentiable callbacks, general smooth functions, manifolds, Groebner bases or multivariate rational functions; no formal proof of the stated identities.")
    if owner == "PolynomialDifferentialFormAlgebra":
        value["references"] += ["https://doc.sagemath.org/html/en/reference/manifolds/sage/manifolds/differentiable/diff_form.html",
                                "https://doc.sagemath.org/html/en/reference/manifolds/sage/manifolds/differentiable/diff_map.html"]
        value["required_invariants"].append("Immutable sparse differential masks carry nonzero canonical rational polynomials with the same retained coordinate dimension; mixed degrees are allowed. Pullback uses dF_i, while the older exterior matrix action remains a covariant multivector action.")
        value["known_limitations"].append("Dimensions are positive and at most 20; coefficient polynomial total degree is at most 10000. There are at most 100000 nonzero scalar monomials across all coefficients of an intermediate/output form. Wedge, polynomial multiplication, insertion, Lie derivative and complete pullback each share a budget of 1000000 basis-work visits plus candidate polynomial products. Exhaustion is IMPLEMENTATION_FAILURE.")
        value["known_limitations"].append("Polynomial forms in fixed standard coordinate spaces only. Hodge star and vector-field/exterior identifications use the standard Euclidean metric and orientation. Integration covers top-degree unit cubes and compatible polynomial cells/chains; arbitrary manifold charts, metric fields, smooth coefficients, global topology and general integration domains remain unsupported.")
    if owner in ("PolynomialCellAlgebra", "PolynomialChainAlgebra"):
        value["references"] += ["https://doc.sagemath.org/html/en/reference/topology/sage/topology/cubical_complex.html",
                                "https://doc.sagemath.org/html/en/reference/homology/sage/homology/chains.html"]
        value["required_invariants"].append("Rational coefficient data define polynomial parametrizations of real unit cubes with the standard parameter orientation. Chains are immutable canonical finite formal sums with retained ambient dimension and integer degree; all negative degrees are zero-only.")
        value["known_limitations"].append("Ambient dimension is 1 through 20 and positive cell/chain degree at most 10. A chain has at most 10000 occupied cells, including intermediate support; boundary and product allow at most 100000 candidate face/cell visits. Each whole evaluation, face list, vertex list, boundary, product, pushforward or integral additionally shares 1000000 polynomial work units across cells, coefficient-coordinate scans and candidate coefficient products. Exhaustion raises IMPLEMENTATION_FAILURE.")
        value["known_limitations"].append("Polynomial degrees, coefficient support and pullback forms retain their existing representation caps. Exact coefficient bit lengths are unbounded. Parametrizations need not be injective; integrals retain orientation and multiplicity. Degenerate cells and reparametrizations are not quotiented out, and no geometric image equality, standard cubical homology groups, arbitrary manifolds or general numerical quadrature are provided.")
    if owner == "RationalVectorFamily":
        value["known_limitations"].append("This is a family of different vector spaces, not one vector space across all dimensions. Dimension checks run at operation execution; entries are materialized exactly.")
    if owner == "RationalMatrixFamily":
        value["known_limitations"].append("Dense exact matrices with positive row and column counts only; zero-sized matrices, sparse algorithms, general algebraic/complex eigenvalue representations and numerical error contracts are not supplied by this carrier.")
        value["required_invariants"].append("Shapes are stored explicitly. RREF uses exact rational row operations; bases preserve rank-nullity and declared coordinate dimensions.")
        value["known_limitations"].append("Pseudoinverse and least-squares use exact rational arithmetic in the standard Euclidean inner products; no floating-point rank tolerance, weighted metric or approximation error estimate is provided.")
    if owner in ("RationalMatrixAlgebra", "RationalMatrixFamily"):
        value["known_limitations"].append("Spectral and matrix polynomial operations require square dimension at most 32. Matrix polynomial evaluation and natural powers allow degree/exponent at most 10000. Each calculation shares 5000000 arithmetic work units across matrix products, diagonal shifts, power elimination and eigenspace reductions. Exceeding a cap raises IMPLEMENTATION_FAILURE, not a mathematical nonexistence result. Other matrix operations keep their existing scope.")
        value["required_invariants"].append("Spectral arithmetic is exact over Q. Characteristic/minimal polynomials retain nonrational factors; eigenvalue enumeration and diagonalization remain over Q. Diagonalization emits P then D with A*P=P*D.")
        value["references"].append("https://docs.sympy.org/latest/modules/matrices/matrices.html")
        value["references"].append("https://doc.sagemath.org/html/en/reference/matrices/sage/matrix/matrix2.html")
    if owner in ("RationalMatrixAlgebra", "RationalMatrixFamily", "RationalPolynomialRing"):
        value["known_limitations"].append("Rational root search and root multiplicity accept degree at most 64. Search uses exact trial division of primitive integer coefficients with at most 100000 trial divisions, 100000 signed candidate pairs, 50000 divisors per coefficient, and 1000000 coefficient visits; it may fail for large coefficients even at degree two. Exhaustion raises IMPLEMENTATION_FAILURE and never yields a partial root list. Coefficient bit lengths are unbounded. These caps do not restrict existing polynomial arithmetic.")
    if owner == "RationalAffineSpaceAlgebra":
        value["known_limitations"].append("Finite linear systems over Q with a positive number of equations and unknowns. Infinite solution sets are parametrized by a finite basis, never enumerated. Empty sets retain ambient dimension and have no particular point, direction basis or affine dimension operation result.")
        value["required_invariants"].append("The private representation is constructed by exact row reduction. Free-zero particular points and ordered unit-free-coordinate basis vectors give a canonical affine parametrization.")
        value["required_invariants"].append("Least-squares and closest-point operations use the standard Euclidean inner product and preserve exact rational results.")
    if owner == "RationalFunctionField":
        value["known_limitations"].append("Formal fraction-field equality; cancelled factors do not retain excluded points from an original expression. Only rational-coefficient univariate functions are implemented.")
        value["references"].append("https://docs.sympy.org/latest/modules/polys/domainsref.html")
    if owner == "SymmetricGroup":
        value["known_limitations"].append("Labels are zero-based and the degree is fixed. Full enumeration is capped at degree 8; higher-degree groups and individual operations remain representable.")
        value["references"].append("https://doc.sagemath.org/html/en/reference/combinat/sage/combinat/permutation.html")
    if owner == "ResidueRing":
        value["known_limitations"].append("Only fixed moduli greater than one are supported. Enumeration and congruence solution lists are capped at 10000 outputs; exceeding the cap is IMPLEMENTATION_FAILURE, not mathematical nonexistence.")
        value["references"].append("https://doc.sagemath.org/html/en/reference/finite_rings/sage/rings/finite_rings/integer_mod.html")
    if owner in ("CrystalLatticeAlgebra", "CrystalSymmetryAlgebra", "CrystalPhysicsAlgebra"):
        value["provenance"]["implemented_by"] = "Academia Co-scientist"
        value["known_limitations"].append("Exact rational/cyclotomic computation only; irrational quantities are reported as certified rational intervals or as MathFailure. "
                                          "Not implemented: the full 230 space-group and Wyckoff catalogue, space-group irreps/little-group projective representations, "
                                          "Burnside-Dixon character tables, X-ray Gaussian form factors, Lorentz-polarisation/Debye-Waller factors, exact eigenvectors for "
                                          "phases outside Q(i), symmetry-tracked branch connectivity, many-body anharmonic dynamics and incommensurate interfaces. See docs/CRYSTALLOGRAPHY.md.")
        value["references"].append("https://onlinelibrary.wiley.com/doi/book/10.1107/97809553602060000114")
    if owner in ("DAOModuleDecompositionAlgebra", "TwoTierAssociatorRegistration", "CCDRFinitePathAlgebra"):
        value["provenance"]["implemented_by"] = "Academia Co-scientist"
        value["provenance"]["generated_by_model"] = "GPT-6.1 Sol"
        value["known_limitations"].append("Finite exact calculations and executable identity checks only; no independently established spacetime-to-gauge coupling, continuum limit or physical Standard Model derivation. See docs/audit/MATHEMATICAL_VERIFICATION_LEDGER.md.")
    return value


def synchronize(data, rows):
    data = copy.deepcopy(data)
    owners = {row["class"] for row in rows}
    if owners != OWNERS.keys():
        raise ValueError("Review OWNERS for the current concrete algebra classes.")
    old_native = [r for r in data["concepts"] if r["id"].startswith(("concrete-operation.", "concrete-algebra."))]
    if any(r["human_review_status"] != "UNREVIEWED" or r["formal_verification_status"] != "UNVERIFIED"
           or r["epistemic_status"] in ("PROVED", "FORMALLY_VERIFIED", "MACHINE_CHECKED") for r in old_native):
        raise ValueError("Reviewed/proved native records require manual evidence-preserving updates.")
    data["concepts"] = [r for r in data["concepts"] if r not in old_native]
    for owner in sorted(owners):
        path = "groupimp/src/main/java/algebra/concrete/" + owner + ".java"
        data["concepts"].append(record("concrete-algebra." + owner, owner, owner, [path]))
    for row in rows:
        path = "groupimp/src/main/java/algebra/concrete/" + row["class"] + ".java"
        implementation = "groupimp/src/main/java/operations/" + INTERFACES[row["interface"]] + ".java"
        data["concepts"].append(record("concrete-operation." + row["id"], row["class"], row["id"],
                                       [path, implementation], row))
    # Retain definition dates when a new synchronization day changes no native facts.
    previous = {r["id"]: r for r in old_native}
    for value in data["concepts"]:
        old = previous.get(value["id"])
        if old is not None:
            unchanged = copy.deepcopy(value)
            unchanged["provenance"]["date"] = old["provenance"]["date"]
            if unchanged == old:
                value["provenance"]["date"] = old["provenance"]["date"]
    descriptors = [
        ("ConeMapSpace", "Additive retained cone maps modulo integral homotopy", "mathematics.topology.IntegralConeMapSpace",
         ["Exact full defining source and target cones", "Allowed upper-triangular degree-zero maps satisfy every chain equation", "Homotopy boundaries are intersected with the retained carrier before quotienting", "Integral torsion and full presentations survive projection and lifting"], ["ChainCone", "ChainConeMap", "IntegralHomology", "PresentedAbelianGroup", "AbelianGroupType", "AbelianGroupElement"]),
        ("ConeEquivalence", "Retained integral equivalences between cones", "mathematics.topology.IntegralConeEquivalence",
         ["Exact full defining cones and opposite witnessed cone maps", "Validated retained homotopies GF to source identity and FG to target identity", "Composition transports actual witnesses; equality retains nonzero loops"], ["ChainCone", "ChainConeMap", "ConeHomotopy", "ConeChain", "ConeCochain", "AbelianGroupHomomorphism", "N"]),
        ("ConeEquivalence.data", "Supplied cone maps and inverse homotopies", "mathematics.topology.IntegralConeEquivalence.Data",
         ["Immutable references to two individually valid cone maps and homotopies", "Mutual compatibility and exact composite endpoints are checked by from-data"], ["ConeEquivalence", "ChainConeMap", "ConeHomotopy"]),
        ("ConeHomotopy", "Integral homotopies between retained cone maps", "mathematics.topology.IntegralConeHomotopy",
         ["Exact parallel cone-map endpoints and immutable actual degree-raising matrices", "D K + K D = to - from in every formal degree", "Witnesses can mix the target and shifted-source cone components", "Chronological concatenation checks the exact joining square map; reversal negates matrices", "Typed actions retain shifted degree, exact contexts and second-carrier wrappers", "Whole constructions, endpoint transports and paired integral maps share bounded computation"],
         ["ConeHomotopy.data", "ChainConeMap", "ChainCone", "ConeChain", "ConeCochain", "Mat(Z)", "AbelianGroupHomomorphism", "N", "Z", "Boolean"]),
        ("ConeHomotopy.data", "Supplied cone maps and complete homotopy matrices", "mathematics.topology.IntegralConeHomotopy.Data",
         ["Two nonnull cone maps and an immutable list of integer matrices", "One matrix per degree through the first map's maximum formal cone dimension", "Membership does not assert parallel contexts, shifted shapes, homotopy equations or bounded evaluation; ConeHomotopy.from-data validates these"],
         ["ConeHomotopy", "ChainConeMap", "Mat(Z)"]),
        ("ConeChain", "Typed integral mapping-cone chains", "mathematics.topology.IntegralConeChain",
         ["Exact defining cone map and integer homogeneous degree", "Target-first plus shifted-source coordinates of the required combined rank", "Negative groups contain only zero", "Signed boundary, integral classes and typed primitives", "Membership does not imply every adjacent bounded reduction will fit"],
         ["ChainCone", "ChainConeMap", "ConeCochain", "RelativeChain", "Vec(Z)", "IntegralHomology", "AbelianGroupElement", "Z", "Boolean"]),
        ("ConeCochain", "Typed integral mapping-cone cochains", "mathematics.topology.IntegralConeCochain",
         ["Exact defining cone map and natural homogeneous degree", "Target-first plus shifted-source coordinates with transposed differential", "Typed source extraction and primitive require positive degree", "Integral pairing requires matching cone and degree", "Membership does not imply every adjacent bounded reduction will fit"],
         ["ChainCone", "ChainConeMap", "ConeChain", "RelativeCochain", "Vec(Z)", "IntegralHomology", "AbelianGroupElement", "N", "Z", "Boolean"]),
        ("ChainConeMap", "Integral maps between retained mapping cones", "mathematics.topology.IntegralChainConeMap",
         ["Exact source and target defining maps and four labelled pairs retained", "Vertical maps and chosen homotopy H:bF->Ga checked", "Signed matrices [[b,-H],[0,a]] preserve cone differentials", "Composition retains transported witnesses", "Chosen homotopies can change integral homology maps", "Compound reductions, lists and composition share resource budgets"],
         ["ChainConeMap.data", "ChainCone", "ChainMap", "ChainHomotopy", "Mat(Z)", "AbelianGroupHomomorphism", "N", "Boolean"]),
        ("ChainConeMap.data", "Supplied cone square and integral homotopy", "mathematics.topology.IntegralChainConeMap.Data",
         ["Two nonnull cone contexts, two validated vertical maps and one validated homotopy", "Membership does not imply matching labelled endpoints or witness composites", "ChainConeMap.from-data checks complete square compatibility"],
         ["ChainConeMap", "ChainCone", "ChainMap", "ChainHomotopy"]),
        ("ChainCone", "Integral mapping cones of retained chain maps", "mathematics.topology.IntegralChainMappingCone",
         ["Full validated defining chain map and labelled endpoint pairs retained", "Target-first plus shifted-source coordinates with boundary [[d_T,F],[0,-d_S]]", "Formal ambient degree range, including diagonal zero slots and dimension -1 for two empty endpoints", "Integral homology and cohomology retain presentations and torsion", "Inclusion and shifted projection yield exact integral comparison maps", "Context membership does not assert bounded reductions will fit; whole lists and exact segments share budgets"],
         ["ChainMap", "RelativeComplex", "Mat(Z)", "IntegralHomology", "AbelianGroupType", "AbelianGroupHomomorphism", "Z", "N", "Boolean"]),
        ('ChainEquivalence', 'Retained integral chain-equivalence witnesses', 'mathematics.topology.SimplicialChainEquivalence', ['Opposite maps between full labelled pairs with exact inverse witnesses', 'Both witnesses satisfy dH+Hd=identity-composite', 'Composition transports retained witnesses with shifted degrees and no inverse search', 'Inversion swaps both maps and both homotopies without negation', 'Equality includes nonzero loop choices; only classes and induced maps are strict inverses', 'Compound operations and complete integral-map lists share bounded work', 'Constructive conversions preserve existing geometric witnesses with the explicit orientation change'], ['ChainEquivalence.data', 'HomotopyEquivalence', 'SimplicialCollapse', 'CollapseSequence', 'SimplicialSubdivision', 'ChainMap', 'ChainHomotopy', 'ChainMapClass', 'RelativeComplex', 'RelativeChain', 'RelativeCochain', 'AbelianGroupHomomorphism', 'N', 'Boolean']),
        ('ChainEquivalence.data', 'Supplied chain-equivalence maps and witnesses', 'mathematics.topology.SimplicialChainEquivalence.Data', ['Four nonnull individually validated immutable values', 'Data membership does not assert opposite endpoints or exact composite/identity witness joins', 'ChainEquivalence.from-data performs full mutual compatibility validation'], ['ChainEquivalence', 'ChainMap', 'ChainHomotopy']),
        ("ChainMapClass", "Contextual integral chain-homotopy classes", "mathematics.topology.SimplicialChainMapClass",
         ["Full labelled source and target pairs, canonical presented element and validated deterministic representative", "Equality retains endpoints and integral torsion; homology maps alone do not classify classes", "Parallel addition and right-first composition check complete pairs before computation", "Stored representatives form a set-theoretic section, not generally an additive or functorial choice", "Whole constructions and flat lists share bounded computation budgets"], ["ChainMapSpace", "ChainMap", "RelativeComplex", "AbelianGroupElement", "AbelianGroupHomomorphism", "Z", "N", "Boolean"]),
        ("ChainMapSpace", "Integral chain-map spaces and additive chain-homotopy classes", "mathematics.topology.SimplicialChainMapSpace",
         ["Two full labelled simplicial pairs retained as source and target", "Context membership does not assert that bounded Hom reductions will succeed", "Degree-zero Hom cycles are all chain maps and boundaries are dH + Hd", "Integral homotopy classes retain a presented abelian group, including torsion", "Flat map bases and minimal class representatives have different meanings"], ["RelativeComplex", "ChainMap", "IntegralHomology", "PresentedAbelianGroup", "AbelianGroupType", "AbelianGroupElement", "Boolean", "AbelianGroupHomomorphism", "Mat(Z)"]),
        ("ChainHomotopy", "Integral homotopy witnesses between simplicial chain maps with bounded solving", "mathematics.topology.SimplicialChainHomotopy",
         ["Parallel full integral chain maps and retained degree-raising matrices", "Every degree satisfies dH + Hd = to - from; shifted transposes give the dual identity", "Chronological concatenation checks the exact joining map and adds witnesses; reversal negates matrices", "Precomposition uses H_k B_k and postcomposition A_(k+1) H_k", "Typed fillings and equal induced integral maps retain contexts, presentations and torsion", "Endpoint construction, witness validation and whole two-map lists share bounded computation budgets"], ["ChainHomotopy.data", "ChainMap", "SimplicialHomotopy", "HomotopyPath", "SimplicialCollapse", "CollapseSequence", "SimplicialSubdivision", "RelativeComplex", "Mat(Z)", "Z", "N", "Boolean", "RelativeChain", "RelativeCochain", "SimplicialChain", "SimplicialCochain", "AbelianGroupHomomorphism"]),
        ("ChainHomotopy.data", "Supplied endpoint chain maps and complete homotopy matrices", "mathematics.topology.SimplicialChainHomotopy.Data",
         ["Two nonnull full chain maps and immutable integer matrices", "One matrix per degree from zero through the first map's maximum ambient dimension", "Data membership does not assert parallel endpoints, shifted shapes or homotopy equations; ChainHomotopy.from-data validates them"], ["ChainHomotopy", "ChainMap", "Mat(Z)"]),
        ("ChainMap", "Integral chain maps of labelled simplicial pairs", "mathematics.topology.SimplicialChainMap",
         ["Retained full source and target pairs and exact integral degree matrices", "Every degree commutes with quotient differentials, including the top source boundary", "Parallel addition, integer scaling and composition with strict full-pair checks", "Strict inverse exists exactly for degreewise unimodular matrices", "Covariant homology and contravariant cohomology retain presentations and torsion", "Whole constructions and integral map lists share bounded arithmetic work"], ["ChainMap.data", "RelativeComplex", "RelativeMap", "SimplicialMap", "SimplicialCollapse", "CollapseSequence", "SimplicialSubdivision", "Mat(Z)", "Z", "N", "Boolean", "RelativeChain", "RelativeCochain", "SimplicialChain", "SimplicialCochain", "AbelianGroupHomomorphism"]),
        ("ChainMap.data", "Supplied endpoints and complete degree matrices for a chain map", "mathematics.topology.SimplicialChainMap.Data",
         ["Two nonnull full labelled pairs and immutable integer matrices", "Exactly one entry in each degree from zero through the maximum ambient dimension", "Data membership does not assert matrix shapes or boundary equations; ChainMap.from-data validates them"], ["ChainMap", "RelativeComplex", "Mat(Z)"]),
        ("CollapseSequence", "Elementary collapse sequences, exhaustive search and integral witnesses", "mathematics.topology.SimplicialCollapseSequence",
         ["Full original and final labelled pairs joined by zero through 256 compatible elementary collapses", "Checked chronological concatenation with empty units and retained step order", "Greedy reduction by size and lexicographic free-face order, without claiming a canonical core", "Composite integral retraction and transported chain/cochain homotopies", "Inverse integral homology and cohomology maps retaining presentations and torsion", "Shared reduction and whole-list budgets with filtered intermediate quotient bases", "Exhaustive target and point search with separate decisions, first witnesses and complete ordered enumerations, subject to state, result, step and work limits"], ["SimplicialCollapse", "RelativeComplex", "FiniteComplex", "RelativeMap", "Mat(Z)", "N", "Boolean", "RelativeChain", "RelativeCochain", "SimplicialChain", "SimplicialCochain", "AbelianGroupHomomorphism"]),
        ("SimplicialCollapse", "Elementary simplicial pair collapses and integral chain witnesses", "mathematics.topology.SimplicialCollapse",
         ["Retained full source pair and reduced target pair", "Nonempty free face with a unique maximal codimension-one coface, both inside or both outside the subcomplex", "Signed integral chain retraction splitting inclusion strictly, with explicit chain/cochain homotopies", "Inverse integral homology and contravariant cohomology maps retaining presentations and torsion", "Actual typed second operand wrappers with checked geometric contexts and degree conventions", "Shared whole-list computation budgets and filtered quotient basis limits"], ["RelativeComplex", "FiniteComplex", "RelativeMap", "FiniteSet(Z)", "Mat(Z)", "N", "Boolean", "RelativeChain", "RelativeCochain", "SimplicialChain", "SimplicialCochain", "AbelianGroupHomomorphism"]),
        ("SimplicialSubdivision", "Barycentric subdivision contexts and integral comparison maps", "mathematics.topology.SimplicialSubdivision",
         ["Retained full original pair and deterministic strict face-chain subdivision", "Nonempty ambient faces indexed by size then lexicographic original labels; subcomplex shares those indices", "Subdivision preserves identity and composition including collapsed face images", "Last-vertex map induces inverse integral homology and cohomology maps, retaining torsion", "Naturality for arbitrary vertex maps is witnessed by contiguity, not necessarily equality of raw maps", "Compound maps and inverse lists share a computation budget", "Signed subdivision S has strict last-vertex left inverse and an explicit cone homotopy from S last# to identity on subdivided quotient chains", "Transpose operators give typed cochain comparisons and degree-lowering homotopies"], ["RelativeComplex", "FiniteComplex", "RelativeMap", "SimplicialHomotopy", "FiniteSet(Z)", "Z", "N", "Boolean", "AbelianGroupHomomorphism", "Mat(Z)", "RelativeChain", "RelativeCochain", "SimplicialChain", "SimplicialCochain"]),
        ("StrongCollapse.vertices", "Ordered removed vertex and surviving dominator", "mathematics.foundations.Pair<BigInteger,BigInteger>",
         ["Both entries belong to the actual Z Algebra", "First label is removed and second survives; collapse checks signed int labels, distinct ambient membership and relative domination"], ["RelativeComplex", "HomotopyEquivalence", "Z"]),
        ("HomotopyEquivalence", "Supplied and constructed simplicial homotopy equivalences and inverse integral maps", "mathematics.topology.SimplicialHomotopyEquivalence",
         ["Opposite forward/backward maps of the full labelled pairs", "Supplied contiguity paths from each identity to its backward-forward or forward-backward composite", "Compatible dominated-vertex reductions construct source witnesses fixing the terminal induced pair and stationary target witnesses", "Mutually inverse integral homology and contravariant cohomology maps retaining torsion", "Composition transports and concatenates the supplied paths under one shared budget", "Equality retains both maps and both full witness stage lists"], ["RelativeMap", "RelativeMap.pair", "RelativeComplex", "FiniteComplex", "StrongCollapse.vertices", "HomotopyPath", "HomotopyPath.pair", "AbelianGroupHomomorphism", "Z", "N", "Boolean"]),
        ("RelativeMap.pair", "Ordered forward and backward maps for homotopy equivalence construction", "mathematics.foundations.Pair<RelativeSimplicialMap,RelativeSimplicialMap>",
         ["Both entries belong to the actual RelativeMap Algebra", "First entry is forward f and second backward g; equivalence construction checks opposite boundaries"], ["RelativeMap", "HomotopyEquivalence"]),
        ("HomotopyPath.pair", "Ordered source and target inverse witnesses", "mathematics.foundations.Pair<SimplicialHomotopyPath,SimplicialHomotopyPath>",
         ["Both entries belong to the actual HomotopyPath Algebra", "First entry is the source witness and second the target witness; equivalence construction checks identities and composite endpoints"], ["HomotopyPath", "HomotopyEquivalence"]),
        ("HomotopyPath", "Finite contiguity paths and accumulated integral prisms", "mathematics.topology.SimplicialHomotopyPath",
         ["One to 256 ordered stage maps retaining equal full source/target pairs", "Every consecutive pair is contiguous in both target components", "Accumulated integral prisms and their transposes satisfy telescoping homotopy identities", "Chronological concatenation checks full joining-map equality and retains repetitions", "Matrix sums, flat lists and composed-stage validation each share one computation budget"], ["SimplicialHomotopy", "RelativeMap", "RelativeComplex", "RelativeChain", "RelativeCochain", "SimplicialChain", "SimplicialCochain", "Mat(Z)", "N", "Boolean"]),
        ("SimplicialHomotopy", "Integral prism witnesses for contiguous simplicial maps", "mathematics.topology.SimplicialHomotopy",
         ["Ordered maps of equal full labelled pairs, contiguous in both ambient and subcomplex targets", "Degree-raising integral prism and degree-lowering transpose satisfying the chain and cochain homotopy identities", "Filtered quotient bases, exact orientation signs and actual chain/cochain wrappers"], ["SimplicialMap", "RelativeMap", "RelativeComplex", "SimplicialChain", "SimplicialCochain", "RelativeChain", "RelativeCochain", "Mat(Z)", "N", "Boolean"]),
        ("TripleMap", "Simplicial maps of triples and natural integral exact sequences", "mathematics.topology.RelativeSimplicialTripleMap",
         ["Full ordered source and target triples with one ambient vertex map preserving both nested subcomplexes", "Compatible outer, total and inner pair maps with oriented quotient-chain maps", "Covariant integral homology and contravariant cohomology retaining full presentations", "Four vertical maps commuting with each exact sequence under one shared computation budget"], ["RelativeTriple", "RelativeTriple.pair", "SimplicialMap", "RelativeMap", "N", "Boolean", "AbelianGroupHomomorphism"]),
        ("RelativeTriple.pair", "Ordered source and target triples for a simplicial triple map", "mathematics.foundations.Pair<RelativeSimplicialTriple,RelativeSimplicialTriple>",
         ["Both entries belong to the actual RelativeTriple Algebra", "First entry is the full source triple and second the full target triple"], ["RelativeTriple", "TripleMap", "SimplicialMap"]),
        ("RelativeTriple", "Integral exact homology and cohomology of nested simplicial triples", "mathematics.topology.RelativeSimplicialTriple",
         ["Retained full labelled inclusions B subset A subset X and outer/total/inner quotient pairs", "Short exact quotient chain sequence and its dual cochain sequence", "Typed degree-lowering connecting cycles and degree-raising connecting cocycles", "Integral long exact sequences with retained quotient presentations and shared whole-segment work budgets"], ["RelativeComplex", "FiniteComplex", "RelativeMap", "RelativeChain", "RelativeCochain", "Mat(Z)", "N", "Boolean", "AbelianGroupHomomorphism"]),
        ("RelativeCap", "General integral relative cap products with explicit targets", "mathematics.topology.RelativeCapProduct",
         ["Retained chain on (X,D) and explicit target (X,B), with B contained in D", "Cochain on (X,A) checked against the exact simplex-wise union D=A union B", "Filtered source, cochain and target quotient bases with signed boundary and relative cup compatibility", "Induced integral homology/cohomology maps with retained presentations and shared computation budgets"], ["RelativeChain", "RelativeComplex", "RelativeCochain", "Mat(Z)", "Boolean", "AbelianGroupElement", "AbelianGroupHomomorphism"]),
        ("RelativeChain", "Integral quotient chains and relative cap products", "mathematics.topology.RelativeSimplicialChain",
         ["Full labelled pair, integer degree and integral coordinates outside the subcomplex", "Unreduced quotient boundary and connecting cycles on the full subcomplex", "Pair-map pushforward and pairing with relative cochains", "Absolute cochains act on relative chains; relative cochains cap into absolute chains", "Induced integral cap maps retain quotient presentations and share computation budgets"], ["RelativeComplex", "RelativeMap", "SimplicialChain", "SimplicialCochain", "RelativeCochain", "Vec(Z)", "Mat(Z)", "Z", "N", "Boolean", "IntegralHomology", "AbelianGroupElement", "AbelianGroupHomomorphism"]),
        ("SimplicialChain", "Integral simplicial chains, pairing and cap products", "mathematics.topology.SimplicialChain",
         ["Full labelled complex, integer degree and oriented integral simplex coordinates", "Unreduced boundary with only zero chains in negative degrees", "Covariant simplicial pushforward and pairing adjoint to cochain pullback", "Degree-lowering cap products and induced integral maps retaining quotient presentations"], ["FiniteComplex", "SimplicialMap", "SimplicialCochain", "Vec(Z)", "Mat(Z)", "Z", "N", "Boolean", "IntegralHomology", "AbelianGroupElement", "AbelianGroupHomomorphism"]),
        ("RelativeCochain", "Relative integral cochains, cup products and natural exact cohomology sequences", "mathematics.topology.RelativeSimplicialCochain",
         ["Full labelled simplicial pair, nonnegative degree and integral coordinates dual to the quotient-chain basis", "Relative cup products land on the union of both input subcomplexes", "Degree-raising connecting cohomology and contravariant pair-map naturality", "Actual integral quotient presentations and cocycle representatives"], ["RelativeComplex", "RelativeMap", "SimplicialCochain", "Vec(Z)", "Mat(Z)", "Z", "N", "Boolean", "IntegralHomology", "AbelianGroupElement", "AbelianGroupHomomorphism"]),
        ("SimplicialCochain", "Integral cochains, cup products and contravariant cohomology", "mathematics.topology.SimplicialCochain",
         ["Full labelled finite complex, nonnegative degree and integer coordinates dual to the oriented simplex basis", "Transpose-boundary differential and Alexander-Whitney cup product", "Constructive integral quotient classes, cocycle representatives and contravariant simplicial maps", "Cochain equality distinguished from cohomology equality"], ["FiniteComplex", "SimplicialMap", "Vec(Z)", "Z", "N", "Boolean", "IntegralHomology", "AbelianGroupElement", "AbelianGroupHomomorphism"]),
        ("CoverMap", "Maps of ordered covers with natural Mayer-Vietoris and excision diagrams", "mathematics.topology.SimplicialCoverMap",
         ["Retained full ordered source and target covers", "Union simplicial map preserving each ordered piece", "Covariant sum homology, contravariant sum cohomology and their four vertical Mayer-Vietoris maps with retained integral presentations", "Two actual relative maps commuting with the excision inclusions"], ["SimplicialCover", "SimplicialCover.pair", "SimplicialMap", "Mat(Z)", "IntegralHomology", "AbelianGroupHomomorphism", "RelativeMap", "N", "Boolean"]),
        ("SimplicialCover.pair", "Source and target ordered covers for a cover map", "mathematics.foundations.Pair<SimplicialCover,SimplicialCover>",
         ["Both values belong to the actual SimplicialCover Algebra", "First entry is the source cover and second is the target cover"], ["SimplicialCover", "CoverMap", "SimplicialMap"]),
        ("SimplicialCover", "Two-subcomplex covers with integral Mayer-Vietoris maps", "mathematics.topology.SimplicialCover",
         ["Ordered finite labelled pieces A and B with ambient complex exactly their simplex-wise union", "Left-then-right sum chain coordinates and signed intersection inclusion (i,-j)", "Retained integral homology and cohomology presentations, exact sequence maps and simplicial excision"], ["FiniteComplex", "Z", "N", "Boolean", "Mat(Z)", "IntegralHomology", "AbelianGroupHomomorphism", "RelativeMap"]),
        ("RelativeMap", "Simplicial pair maps, bounded isomorphism search and natural integral maps", "mathematics.topology.RelativeSimplicialMap",
         ["Retained full source and target labelled pairs", "Ambient simplicial map carrying every source subcomplex simplex into the target subcomplex", "Oriented quotient chain matrices and integral homology maps natural with the long exact sequence"], ["RelativeComplex", "RelativeComplex.pair", "SimplicialMap", "Mat(Z)", "IntegralHomology", "AbelianGroupHomomorphism", "N", "Boolean"]),
        ("RelativeComplex.pair", "Source and target pairs for a relative simplicial map", "mathematics.foundations.Pair<RelativeSimplicialComplex,RelativeSimplicialComplex>",
         ["Both values belong to the actual RelativeComplex Algebra", "First entry is the source pair and second is the target pair"], ["RelativeComplex", "RelativeMap", "SimplicialMap"]),
        ("RelativeComplex", "Relative integral simplicial homology and long exact sequence maps", "mathematics.topology.RelativeSimplicialComplex",
         ["Retained labelled ambient complex X and subcomplex A", "Quotient chains on simplices of X outside A with increasing-vertex orientations", "Unreduced integral relative homology and inclusion, quotient, connecting maps"], ["FiniteComplex", "FiniteSet(Z)", "Z", "N", "Boolean", "Mat(Z)", "IntegralHomology", "AbelianGroupType", "AbelianGroupHomomorphism", "SimplicialMap"]),
        ("SimplicialMap", "Finite simplicial maps and induced integral maps", "mathematics.topology.FiniteSimplicialMap",
         ["Complete labelled source and target complexes", "Total vertex map preserving every source simplex", "Increasing-vertex chain orientations; collapsed simplices map to zero"], ["FiniteComplex", "FiniteComplex.pair", "FiniteFunction(Z,Z)", "FiniteSet(Z)", "Z", "N", "Boolean", "Mat(Z)", "IntegralHomology", "AbelianGroupHomomorphism"]),
        ("FiniteComplex.pair", "Source and target complexes for a vertex map", "mathematics.foundations.Pair<FiniteSimplicialComplex,FiniteSimplicialComplex>",
         ["Both values belong to the registered FiniteComplex Algebra", "First entry is the source and second is the target"], ["FiniteComplex", "FiniteFunction(Z,Z)", "SimplicialMap"]),
        ("IntegralHomology", "Constructive integral homology in one degree", "mathematics.topology.IntegralHomology",
         ["Consecutive boundary matrices share the middle dimension and compose to zero", "Retained full integral cycle basis and boundary coordinates", "Presented quotient with chain representatives and degreewise induced maps"], ["FiniteComplex", "Mat(Z)", "Vec(Z)", "PresentedAbelianGroup", "AbelianGroupType", "AbelianGroupElement", "AbelianGroupHomomorphism", "IntegralHomology.map-input", "N", "Boolean"]),
        ("IntegralHomology.map-input", "Target homology and a degree matrix", "mathematics.foundations.Pair<IntegralHomology,IntegerMatrix>",
         ["First entry is the target homology value", "Second entry belongs to the actual Mat(Z) Algebra", "Execution checks chain dimensions and preservation of cycles and boundaries"], ["IntegralHomology", "Mat(Z)", "AbelianGroupHomomorphism"]),
        ("AbelianGroupHomomorphism", "Explicit abelian-group homomorphisms", "mathematics.structures.AbelianGroupHomomorphism",
         ["Retained source and target presentations", "Normalized target Smith-coordinate generator images", "Every source relation maps to zero in the target quotient"], ["PresentedAbelianGroup", "AbelianGroupElement", "PresentedAbelianGroup.pair", "Mat(Z)", "Z", "Boolean"]),
        ("PresentedAbelianGroup.pair", "Source and target abelian presentations", "mathematics.foundations.Pair<PresentedAbelianGroup,PresentedAbelianGroup>",
         ["Both entries belong to the registered PresentedAbelianGroup Algebra", "The first entry is the source and the second is the target"], ["PresentedAbelianGroup", "AbelianGroupHomomorphism", "Mat(Z)"]),
        ("PresentedAbelianGroup", "Retained finite abelian presentations", "mathematics.structures.PresentedAbelianGroup",
         ["An explicit integer matrix presents Z^rows modulo its column image", "A retained unimodular Smith-coordinate map", "Equality includes presentation and coordinate map; isomorphism type is separate"], ["Mat(Z)", "Vec(Z)", "AbelianGroupType", "AbelianGroupElement", "N", "Boolean"]),
        ("AbelianGroupElement", "Elements of finitely presented abelian groups", "mathematics.structures.AbelianGroupElement",
         ["Retained presented group and Smith-coordinate map", "Canonical residues at nonzero Smith factors and arbitrary free integer coordinates", "Additive operations require matching presentations"], ["PresentedAbelianGroup", "Vec(Z)", "Z", "N", "Boolean"]),
        ("Vec(Z)", "Finite free integer coordinate modules", "mathematics.linear.IntegerVector",
         ["Retained nonnegative dimension", "Immutable arbitrary-precision integer entries", "Addition and dot product require equal dimensions"], ["Z", "N", "Boolean", "Vec(Q)", "Mat(Z)"]),
        ("Mat(Z)", "Integer matrices with Smith witnesses", "mathematics.linear.IntegerMatrix",
         ["Explicit nonnegative row and column counts, including empty shapes", "Immutable rectangular arbitrary-precision entries", "Maps Z^columns to Z^rows; composition checks the middle dimension"], ["Z", "N", "Boolean", "Vec(Z)", "Mat(Q)", "AbelianGroupType", "FiniteComplex"]),
        ("AbelianGroupType", "Finitely generated abelian-group isomorphism types", "mathematics.structures.AbelianGroupType",
         ["Nonnegative arbitrary-precision free rank", "Canonical cyclic torsion factors greater than one, each dividing the next", "No chosen elements, generators or maps; equality is group isomorphism-type equality"], ["N", "Boolean", "FiniteComplex"]),
        ("FiniteMarkov(Z)", "Finite exact stochastic kernels", "mathematics.probability.FiniteMarkovKernel",
         ["Actual integer outcome Algebra retained", "Explicit source and target sets in increasing label order", "One normalized rational row measure per source state, supported in the target set"],
         ["Z", "Q", "N", "FiniteSet(Z)", "FiniteDistribution(Z)", "FiniteFunction(Z,Z)", "Mat(Q)", "Vec(Q)"]),
        ("ZxZ.markov", "Source and destination transition states", "mathematics.foundations.Pair<BigInteger,BigInteger>",
         ["Both states belong to the actual integer Algebra; kernel boundary membership is checked at execution"], ["Z", "FiniteMarkov(Z)"]),
        ("FiniteDistribution(Z)xN.markov", "Markov marginal orbit inputs", "mathematics.foundations.Pair<FiniteDistribution<BigInteger>,BigInteger>",
         ["Initial finite measure uses the actual integer outcome Algebra", "Step count is a nonnegative integer; execution additionally enforces state support and resource limits"], ["FiniteDistribution(Z)", "N", "FiniteMarkov(Z)"]),
        ("PolynomialCell(Q)", "Polynomially parametrized cubical cells", "mathematics.calculus.PolynomialCell",
         ["Positive ambient coordinate dimension and nonnegative parameter dimension", "Explicit rational point or ordered polynomial parametrization on the real unit cube", "Parameter orientation retained; equality is parametrization equality"], ["PolynomialMap(Q)", "PolynomialForm(Q)", "Vec(Q)", "Q", "N", "PolynomialChain(Q)"]),
        ("PolynomialChain(Q)", "Finite rational polynomial cubical chains", "mathematics.calculus.PolynomialChain",
         ["Retained positive ambient dimension and integer degree", "Canonical nonzero rational coefficients on cells of the declared degree", "All negative degrees contain only zero; boundary lowers degree"], ["PolynomialCell(Q)", "PolynomialMap(Q)", "PolynomialForm(Q)", "Q", "N", "Z"]),
        ("PolynomialForm(Q)", "Polynomial coordinate differential forms", "mathematics.calculus.PolynomialDifferentialForm",
         ["Retained positive ordered coordinate dimension", "Increasing differential basis masks with canonical polynomial coefficients", "All coefficient variable counts equal the coordinate dimension; mixed differential degrees allowed"], ["Poly(Q)", "PolynomialMap(Q)", "Exterior(Q)", "Vec(Q)", "Q", "N"]),
        ("Poly(Q)", "Exact rational multivariate polynomial family", "mathematics.calculus.MultivariatePolynomial",
         ["Retained positive ordered variable count", "Nonnegative exponent tuples and exact nonzero rational coefficients", "Canonical immutable sparse support; dimension-sensitive arithmetic is partial"], ["Q", "Q[x]", "N", "Z", "Vec(Q)", "Mat(Q)", "PolynomialMap(Q)"]),
        ("PolynomialMap(Q)", "Exact rational polynomial maps", "mathematics.calculus.PolynomialMap",
         ["Positive explicit input and output dimensions", "Ordered scalar polynomial components share an input dimension", "Composition checks the common middle dimension; Jacobian rows are output components"], ["Poly(Q)", "Vec(Q)", "Mat(Q)", "Q", "N"]),
        ("iQ", "Pure imaginary rational scalars", "mathematics.numbers.RationalImaginary",
         ["Exactly one rational coefficient a, representing a*i", "Closed under additive and rational scalar operations", "Ordinary products and quotients of two values belong to Q, not iQ", "Canonical embeddings retain the i axis of Q(i), H(Q) and O(Q); Boolean uses 0i and i"], ["Q", "Q(i)", "H(Q)", "O(Q)", "Boolean"]),
        ("O(Q)", "Rational octonion division algebra", "mathematics.numbers.RationalOctonion",
         ["Eight exact rational coordinates in basis 1,i,j,k,l,il,jl,kl", "Cayley-Dickson multiplication is alternative and nonassociative", "Positive multiplicative norm makes every nonzero rational octonion invertible", "Selected subalgebras Q, Q(i), iQ and H(Q), plus imaginary Vec(Q), Boolean and left-regular Mat(Q) representations"], ["Q", "Q(i)", "iQ", "H(Q)", "Vec(Q)", "Mat(Q)", "Boolean"]),
        ("DixonZ2(Q)", "Z2-graded Dixon crossed product", "mathematics.numbers.RationalDixonZ2",
         ["64 exact Q(i) coordinates: 32 tensor-basis coordinates in each C2 block", "Crossed product a+b*u with u^2=1 and u*a=alpha(a)*u", "Alpha fixes the quaternionic octonion subspace and negates its Cayley-Dickson odd half", "Retains nonassociativity and makes no division-ring embedding claim", "128 rational coordinates connect to Vec(Q)", "128 by 128 left multiplication matrices connect to Mat(Q); this regular linear representation is not multiplicative in a nonassociative algebra"], ["Q", "Q(i)", "iQ", "H(Q)", "O(Q)", "Vec(Q)", "Mat(Q)", "Boolean"]),
        ("HMN(H(Q);Z,sigma,1)", "Twisted Hahn-Mal'cev-Neumann rational division subring", "mathematics.numbers.RationalTwistedHahnSeries",
         ["K=H(Q), G=Z with its usual order, sigma=Ad(i), and normalized tau=1", "Group generator X satisfies Xq=sigma(q)X and central t=i^-1 X", "Exact representation as H(Q(t)) with quaternion conjugate/norm inverse", "Valuation and leading coefficient agree with the induced formal Laurent expansion", "This rational subring embeds in the full completion but does not represent every well-ordered support", "H(Q) and its Q, Q(i), iQ slices embed as constants", "O(Q) and DixonZ2(Q) connect only through their selected H(Q) subalgebra"], ["Q", "Q[x]", "Q(x)", "Q(i)", "iQ", "H(Q)", "O(Q)", "DixonZ2(Q)", "Boolean"]),
        ("HMN(H(Q);Z^N,sigma,tau)", "Finite-support runtime-rank twisted lattice algebra", "mathematics.numbers.RationalTwistedLatticeAlgebra",
         ["Finite supports on lexicographically ordered Z^3", "Quaternion coefficient action sigma_g=Ad(i)^(g_1)", "Normalized nontrivial sign 2-cocycle tau(g,h)=(-1)^(g_1*h_2)", "Non-surjective BSM1 group/algebra endomorphism doubles g_0 and maps odd first-coordinate residues into the even subgroup", "H(Q) embeds at the identity exponent; full Hahn completions are not represented"], ["H(Q)", "DixonZ2(Q)", "Boolean"]),
        ("Q(zeta_12)", "Exact cyclotomic number field", "mathematics.numbers.RationalCyclotomic",
         ["Exact arithmetic modulo Phi_12(x)=x^4-x^2+1", "Extended-Euclid inverses in Q[x]/(Phi_12)", "Selected Q(i) subfield via i=zeta_12^3, with partial projections", "BigDecimal approximation of zeta powers at requested precision", "Koide ratio and CKM Jarlskog evaluators accept decimal inputs and a cyclotomic phase"], ["Q", "Q(i)", "Boolean", "H(Q)", "O(Q)", "DixonZ2(Q)", "HMN(H(Q);Z,sigma,1)"]),
        ("H(Q)", "Rational Hamilton quaternion algebra", "mathematics.numbers.RationalQuaternion",
         ["Four canonical rational coefficients in scalar,i,j,k order", "Hamilton multiplication with i*j=k and j*i=-k", "Rotation actions use standard right-handed coordinates and require a nonzero quaternion"], ["Q", "Q(i)", "Vec(Q)", "Mat(Q)"]),
        ("Exterior(Q)", "Rational coordinate exterior algebras", "mathematics.linear.RationalExterior",
         ["Retained nonnegative ambient dimension", "Nonzero rational coefficients on increasing coordinate basis masks", "Standard Euclidean orientation and pairing; mixed homogeneous grades allowed"], ["Q", "Vec(Q)", "Mat(Q)", "N"]),
        ("Tensor(Q)", "Finite rational coordinate tensors", "mathematics.linear.RationalTensor",
         ["Ordered nonnegative axis dimensions", "Row-major rational coordinates with checked shape product", "Order-zero scalars have one entry; zero-sized axes have no entries"], ["Q", "Vec(Q)", "Mat(Q)", "N", "NxN.tensor-axes"]),
        ("NxN.tensor-axes", "Ordered tensor axis pair", "mathematics.foundations.Pair<BigInteger,BigInteger>",
         ["Two nonnegative integer indices", "Each operation checks existence and compatibility in the actual tensor shape"], ["N"]),
        ("Vec(Q)", "Family of finite rational vectors", "mathematics.linear.RationalVector",
         ["Finite nonnegative dimension", "Exact rational entries", "Dimension-sensitive operations check compatible input lengths"], ["Q", "Q^2", "N"]),
        ("Mat(Q)", "Family of positive rectangular rational matrices", "mathematics.linear.RationalMatrix",
         ["Positive row and column counts", "Rectangular immutable exact entries", "Shape-sensitive operations check dimensions"], ["Q", "Vec(Q)", "Mat2(Q)", "N"]),
        ("Affine(Q)", "Exact rational affine solution sets", "mathematics.linear.RationalAffineSpace",
         ["Retained positive ambient dimension", "Empty set or canonical particular point and ordered independent kernel basis", "Every parameter tuple determines exactly one solution"], ["Mat(Q)", "Vec(Q)", "Q", "N"]),
        ("FiniteCocone", "Validated cocones over finite diagrams", "mathematics.structures.FiniteCocone",
         ["Finite diagram and retained target vertex", "Typed legs from every diagram object to the vertex", "Every cocone equation checked; empty shapes retain the vertex"], ["FiniteCone", "FiniteFunctor", "FiniteCategory", "FiniteNaturalTransformation", "FiniteFunction(Z,Z)", "Z"]),
        ("FiniteCone", "Validated cones over finite diagrams", "mathematics.structures.FiniteCone",
         ["Finite diagram with retained target vertex", "Exactly one typed leg per shape object", "Every cone equation checked; an empty shape still retains its vertex"], ["FiniteFunctor", "FiniteCategory", "FiniteNaturalTransformation", "FiniteFunction(Z,Z)", "Z"]),
        ("FiniteAdjunction", "Validated finite adjunctions", "mathematics.structures.FiniteAdjunction",
         ["Oppositely directed finite functors", "Typed natural unit and counit", "Both triangle identities checked at every object; components need not be invertible"], ["FiniteCategory", "FiniteFunctor", "FiniteNaturalTransformation", "FiniteEquivalence", "ZxZ.category", "FiniteFunction(Z,Z)"]),
        ("FiniteEquivalence", "Validated finite adjoint equivalences", "mathematics.structures.FiniteEquivalence",
         ["Oppositely directed finite functors", "Invertible typed unit and counit", "Both triangle identities checked at every object"], ["FiniteCategory", "FiniteFunctor", "FiniteNaturalTransformation"]),
        ("FiniteNaturalTransformation", "Validated finite natural transformations", "mathematics.structures.FiniteNaturalTransformation",
         ["Parallel finite functors", "Exactly one typed component for every source object", "Naturality checked for every source arrow"], ["FiniteFunctor", "FiniteCategory", "Z", "FiniteFunction(Z,Z)"]),
        ("FiniteFunctor", "Validated finite functors", "mathematics.structures.FiniteFunctor",
         ["Finite labelled source and target categories", "Total object and arrow maps", "Preservation of endpoints, identities and every composition"], ["FiniteCategory", "Z", "FiniteFunction(Z,Z)"]),
        ("FiniteCategory", "Validated finite category tables", "mathematics.structures.FiniteCategory",
         ["Integer object and arrow labels", "Complete typed composition and designated identities", "Both identity laws and associativity checked exhaustively within the resource cap"], ["Z", "FiniteSet(Z)", "FiniteRelation(Z,Z)"]),
        ("ZxZ.category", "Ordered category label pair", "mathematics.foundations.Pair<BigInteger,BigInteger>",
         ["Two integer labels", "Each operation checks object or arrow membership in its category"], ["Z"]),
        ("FiniteFunction(Z,Z)", "Functions between finite integer sets", "mathematics.foundations.FiniteFunction<BigInteger,BigInteger>",
         ["Explicit finite domain and codomain in the registered integer Algebra", "Exactly one value in the codomain for every domain member", "Equality retains the declared codomain"], ["Z", "FiniteSet(Z)", "FiniteRelation(Z,Z)"]),
        ("FiniteSet(Z)xFiniteSet(Z).function", "Declared finite function boundaries", "mathematics.foundations.Pair<FiniteSet<BigInteger>,FiniteSet<BigInteger>>",
         ["Both coordinates are finite integer sets", "First is domain and second is codomain"], ["FiniteSet(Z)"]),
        ("Z/6Z", "Residue ring modulo six", "mathematics.numbers.ModularInteger",
         ["Fixed modulus six", "Canonical representatives from zero through five", "Composite modulus permits nonzero nonunits"], ["Z"]),
        ("S3", "Symmetric group on three labels", "mathematics.structures.Permutation",
         ["Images bijectively cover 0,1,2", "Composition uses the same fixed degree"], ["N", "Z"]),
        ("Q(x)", "Rational function field", "mathematics.calculus.RationalFunction",
         ["Coprime rational-coefficient numerator and denominator", "Denominator is nonzero and monic; zero is 0/1"], ["Q", "Q[x]"]),
        ("FiniteRelation(Z,Z)", "Finite integer relations", "mathematics.foundations.FiniteRelation<BigInteger,BigInteger>",
         ["Finite set of integer pairs", "Source and target are the actual registered integer Algebra"], ["Z", "FiniteSet(Z)"]),
        ("ZxZ.relation", "Integer relation pair", "mathematics.foundations.Pair<BigInteger,BigInteger>",
         ["Both coordinates belong to the registered integer Algebra"], ["Z"]),
        ("QxN.iteration", "Rational polynomial iteration inputs", "mathematics.foundations.Pair<Rational,BigInteger>",
         ["Rational initial value", "Nonnegative integer step count; execution separately enforces its resource limit"], ["Q", "N"]),
        ("FiniteSet(Z)", "Finite integer sets", "mathematics.foundations.FiniteSet<BigInteger>",
         ["Finite membership; every member belongs to the registered integer Algebra"], ["Z"]),
        ("Sample(Q)", "Finite rational samples", "mathematics.statistics.RationalSample",
         ["Ordered finite list of rational observations; duplicates retained"], ["Q"]),
        ('Lattice3', 'Full-rank three-dimensional lattices with exact metric', 'mathematics.crystallography.Lattice',
         ['Symmetric positive-definite rational 3x3 metric (Sylvester leading minors)', 'Optional rational Cartesian basis with B^T B = G', 'Reciprocal metric G^-1 in the cycles convention; the (2 pi)^2 factor is stated, never approximated'], ['Mat(Q)', 'Vec(Q)', 'Q', 'N', 'Z', 'Boolean']),
        ('BravaisType', 'Bravais types from exact holohedry', 'mathematics.crystallography.BravaisType',
         ['One of the 14 symbols aP..cF, ordered as BravaisType.ALL_SYMBOLS', 'Integral conventional basis whose determinant is the centring multiplicity', 'Holohedry order consistent with the crystal family'], ['Lattice3', 'Mat(Q)', 'Q', 'N']),
        ('MillerIndex', 'Primitive Miller indices', 'mathematics.crystallography.MillerIndex',
         ['Nonzero primitive integral reciprocal row vector', 'Attached lattice used for d-spacings, normals and zone geometry'], ['Lattice3', 'Vec(Q)', 'Q', 'Boolean']),
        ('VoronoiCell3', 'Exact Voronoi, Wigner-Seitz and Brillouin cells', 'mathematics.crystallography.VoronoiCell',
         ['Relevant (Voronoi) vectors determined exactly by short-vector enumeration', 'Vertices as exact fractional coordinates; V - E + F = 2 and fractional volume 1'], ['Lattice3', 'Vec(Q)', 'Mat(Q)', 'Q', 'N', 'Boolean']),
        ('SymOp3', 'Affine crystallographic symmetry operations', 'mathematics.crystallography.SymmetryOperation',
         ['Integral linear part with determinant +-1 and finite order', 'Rational translation part in fractional coordinates'], ['Mat(Q)', 'Vec(Q)', 'Lattice3', 'N', 'Z', 'Boolean']),
        ('PointGroup3', 'Finite integral point groups', 'mathematics.crystallography.PointGroup',
         ['Closed finite set of integral 3x3 matrices containing the identity, order at most 48', 'The 32 crystal classes generated from Hermann-Mauguin generators and identified by element-type census'], ['Mat(Q)', 'Vec(Q)', 'Lattice3', 'MillerIndex', 'N', 'Boolean']),
        ('SpaceGroup3', 'Space groups as coset representatives modulo Z^3', 'mathematics.crystallography.SpaceGroup',
         ['Finite set of affine operations closed modulo the translation lattice including centring', 'Quotient by translations is the point group; factor-system cocycle identity holds'], ['SymOp3', 'PointGroup3', 'Lattice3', 'Mat(Q)', 'Vec(Q)', 'N', 'Boolean']),
        ('CrystalStructure', 'Finite crystal structures', 'mathematics.crystallography.CrystalStructure',
         ['Lattice plus nonempty finite motif', 'Sites carry species label, fractional position reduced modulo Z^3 and occupancy in (0,1]'], ['Lattice3', 'SpaceGroup3', 'Mat(Q)', 'Vec(Q)', 'N', 'Boolean']),
        ('ScatteringModel', 'Exact scattering-weight models', 'mathematics.crystallography.Diffraction.ScatteringModel',
         ['Modality X-ray, neutron or electron', 'Per-species weights as rational polynomials in s^2 (constant for neutrons)'], ['Q[x]', 'Q']),
        ('DiffractionExperiment', 'Structure plus scattering model', 'mathematics.crystallography.Diffraction.Experiment',
         ['Every species in the structure has a weight'], ['CrystalStructure', 'ScatteringModel', 'Q(zeta_n)', 'Mat(Q)', 'Vec(Q)', 'Q']),
        ('DiffractionGeometry', 'Exact diffraction geometry', 'mathematics.crystallography.Diffraction.Geometry',
         ['Lattice with positive rational wavelength squared', 'Optional incident wavevector with |k0|^2 = 1/lambda^2 in the cycles convention'], ['Lattice3', 'Vec(Q)', 'Q', 'Boolean']),
        ('Q(zeta_n)', 'Cyclotomic values of variable order', 'mathematics.numbers.RationalCyclotomic',
         ['Exact element of Q(zeta_n) for n in 1..4096', 'Arithmetic requires equal order; phase sums are embedded into a common order'], ['Q', 'N', 'Boolean']),
        ('PointGroupRep(Q)', 'Rational point-group representations', 'mathematics.crystallography.Representation',
         ['One rational matrix per group element, homomorphism property checked', 'Characters, intertwiners and projectors are exact over Q'], ['PointGroup3', 'SpaceGroup3', 'Mat(Q)', 'Vec(Q)', 'Q', 'N', 'Boolean']),
        ('MaterialTensor3', 'Symmetry-aware material property tensors', 'mathematics.crystallography.MaterialTensor',
         ['Declared kind fixes rank, variance (co/contra) and polar/axial parity', 'Intrinsic index symmetries of the kind hold exactly; frame metric retained'], ['Tensor(Q)', 'PointGroup3', 'Mat(Q)', 'Vec(Q)', 'Q', 'N', 'Boolean']),
        ('PeriodicField', 'Fields on finite periodic grids', 'mathematics.crystallography.PeriodicField',
         ['Grid Z^3/diag(n)Z^3 with at most 4096 points', 'Values in Q(zeta_lcm(n)); a finite-supercell model, not a continuum field'], ['Q(zeta_n)', 'Vec(Q)', 'Mat(Q)', 'N']),
        ('ForceConstantModel', 'Finite-range harmonic force constants', 'mathematics.crystallography.Phonons.ForceConstantModel',
         ['Positive site masses and finitely many 3x3 rational blocks', 'Phi(j,i,-R) = Phi(i,j,R)^T; optional fractional site positions'], ['Lattice3', 'SpaceGroup3', 'Vec(Q)', 'Mat(Q)', 'Boolean']),
        ('PhononWavevector', 'Force-constant model at a rational wavevector', 'mathematics.crystallography.Phonons.Wavevector',
         ['Rational reciprocal fractional q with three components'], ['ForceConstantModel']),
        ('DynamicalMatrix', 'Exact dynamical matrices', 'mathematics.crystallography.Phonons.DynamicalMatrix',
         ['Entries in Q(zeta_N) with N the common denominator of q', 'Mass matrix diag(m) tensor G; characteristic polynomial computed exactly'], ['PhononWavevector', 'Q[x]', 'CertifiedRealRoots', 'Q', 'Vec(Q)', 'Boolean']),
        ('CertifiedRealRoots', 'Certified real-root isolation', 'mathematics.crystallography.RealRoots',
         ['Exact multiplicities from square-free factorisation', 'Disjoint rational isolating intervals no wider than the tolerance; rational roots reported exactly'], ['Q[x]', 'Mat(Q)', 'Q', 'N']),
        ('AnharmonicExpansion', 'Finite-order anharmonic Taylor coefficients', 'mathematics.crystallography.Phonons.AnharmonicExpansion',
         ['Fully symmetric rational tensors of orders 2, 3 and 4 on the same 1..12 dimensional space'], ['Tensor(Q)', 'Vec(Q)', 'Mat(Q)', 'Q', 'Boolean']),
        ('Bicrystal', 'Commensurate bicrystals', 'mathematics.crystallography.Rotations.Bicrystal',
         ['Lattice with rational Cartesian basis', 'Rational proper rotation; CSL and DSC computed exactly'], ['Lattice3', 'Mat(Q)', 'Vec(Q)', 'N']),
        ('Dislocation', 'Dislocation line geometry', 'mathematics.crystallography.Rotations.Dislocation',
         ['Rational Burgers vector and nonzero line direction in lattice coordinates'], ['Lattice3', 'Mat(Q)', 'Vec(Q)', 'Q', 'N', 'Boolean']),
        ("FiniteDistribution(Z)", "Finite integer distributions", "mathematics.probability.FiniteDistribution<BigInteger>",
         ["Same outcome Algebra identity", "Finite support with nonnegative rational masses summing exactly to one"],
         ["Z", "Q", "FiniteSet(Z)"]),
    ]
    descriptors.extend((entry[0], entry[1], "mathematics." + entry[2].replace("/", "."),
                        [entry[1], "Exact rational coefficients; bounds and type compatibility checked at execution"], [])
                       for entry in ADVANCED.values())
    descriptors.append(("FiniteRealSpectralTriple", "Supplied finite real spectral triples, real matrices of dimension<=8",
                        "mathematics.linear.FiniteRealSpectralTriple",
                        ["Self-adjoint real D, standard Euclidean H and represented generators", "Optional grading is a self-adjoint involution commuting with A and anticommuting with D", "Not a general antiunitary real structure or continuum spectral geometry"], ["Operator(Q)"]))
    auxiliary = [
        ("FiniteBlockStarMap", "Finite semisimple complex block star maps", "structures.FiniteBlockStarMap", "Nonnegative integral multiplicities and checked target capacities; maps specified up to unitary conjugacy", ["FiniteBlockK0"]),
        ("FiniteKK0", "Finite semisimple complex even KK classes", "structures.FiniteKKClass", "Signed integer correspondences with canonical finite commuting bimodule actions and Morita-contracted product", ["FiniteBlockK0"]),
        ("FiniteEvenFredholm", "Actual finite scalar even Fredholm cycles", "linear.FiniteEvenFredholmCycle", "Rectangular F+ matrix, odd self-adjoint operator, actual kernel/cokernel and scalar index", ["FiniteKK0", "Mat(Q)"]),
        ("GaussianMatrix(Qi)", "Exact Gaussian-rational matrices", "linear.ComplexRationalMatrix", "Real and imaginary rational matrices have the same shape; operator conversion requires square size<=8", ["ComplexOperator(Qi)", "Mat(Q)"]),
        ("FiniteComplexSpectralTriple", "Supplied finite complex spectral triples", "linear.FiniteComplexSpectralTriple", "Hermitian D and optional even grading, dimension<=8; explicit represented generators, no continuum reconstruction", ["ComplexOperator(Qi)"]),
        ("FiniteComplexRealStructure", "Genuine antiunitary finite real structures", "linear.FiniteComplexRealStructure", "J=U K, U unitary, J squared and supplied standard KO signs checked exactly", ["FiniteComplexSpectralTriple"]),
        ("BoundedVertexMode", "Explicit projected all-state Heisenberg vertex modes", "structures.BoundedVertexMode", "Normal ordered state-field correspondence and declared integer mode; cutoff<=8 and one-million-node expansion budget", ["HeisenbergFock(Q,E)"]),
        ("PointedRibbonData", "Rigid pointed rational ribbon data", "structures.PointedRibbonData", "Nonzero scalar twists satisfy unit normalization, balancing, dual compatibility and both duality triangles", ["PointedBraided(Q,Zn)"]),
    ]
    descriptors.extend((i,n,"mathematics."+r,[rule],related) for i,n,r,rule,related in auxiliary)
    existing = {d["id"] for d in data["domains"]}
    for identifier, name, representation, invariants, related in descriptors:
        if identifier in existing:
            continue
        data["domains"].append({
            "id": identifier, "name": name, "description": name, "member_representation": representation,
            "membership_rules": invariants, "parent_domains": [], "subdomains": [],
            "related_domains": related, "supported_operations": [], "invariants": invariants,
            "references": ["https://leanprover-community.github.io/mathlib4_docs/Mathlib.html"],
            "implementation_status": "IMPLEMENTED", "human_review_status": "UNREVIEWED",
            "formal_verification_status": "UNVERIFIED",
            "provenance": {"definition_source": "docs/CONCRETE_ALGEBRAS.md", "reviewer": None,
                           "review_date": None, "review_notes": "No human review performed", "date": DATE}
        })
    advanced_domain_ids = {entry[0] for entry in ADVANCED.values()} | {"FiniteRealSpectralTriple"} | {a[0] for a in auxiliary}
    for domain in data["domains"]:
        if domain["id"] in advanced_domain_ids:
            domain["provenance"].update(date="2026-12-10", definition_source="docs/ADVANCED_MATHEMATICS.md")
        if domain["id"] == "Boolean":
            domain["related_domains"] = list(BOOLEAN_SCALAR_DOMAINS)
            domain["membership_rules"] = [
                "Exactly the two Java Boolean values false and true",
                "Scalar transitions use false=0 and true=1; inverse decoders are partial outside those values",
            ]
            domain["invariants"] = list(domain["membership_rules"])
        elif domain["id"] in BOOLEAN_SCALAR_DOMAINS:
            domain["related_domains"] = sorted(set(domain["related_domains"] + ["Boolean"]))
    runtime = [r for r in data["concepts"] if r.get("runtime_operation_id")]
    for domain in data["domains"]:
        # Participation is exact domain equality, never substring matching (Q != QxQ.bounds).
        domain["supported_operations"] = sorted(r["runtime_operation_id"] for r in runtime
            if domain["id"] in (r["domain_A"], r["domain_B"], r["domain_C"]))
    data["survey_date"] = DATE
    data["classification_basis"] = (
        "Representation status applies only to each record's explicit scope. Catalog-only rows are initial triage, "
        "not established minimality results. Native registrations use Algebra and the existing operations interfaces; "
        "the optional Domain/Structure prototype does not execute those registrations. Implementation, empirical "
        "testing and mathematical proof are independent axes.")
    return data


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    data = coverage_store.load()
    with MANIFEST.open(encoding="utf-8-sig") as source:
        rows = list(csv.DictReader(source, delimiter="\t"))
    updated = synchronize(data, rows)
    if args.check:
        if updated != data:
            print("Native catalog metadata is stale; run python tools/sync_native_catalog.py.")
            return 1
    else:
        coverage_store.save(updated)
    print("Synchronized native facts for %s operations and %s algebra builders." % (len(rows), len(OWNERS)))
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
