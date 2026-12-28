package algebra.concrete;

import algebra.IMathToolInitializer;
import algebra.imp.Algebra;
import algebra.imp.MathTool;
import algebraflow.imp.AlgebraFlow;
import algebraflow.imp.ListAlgebraInput;
import mathematics.foundations.Unit;
import java.util.*;

/** Initializes actual Algebra instances with native operations; also usable as an IMathToolInitializer. */
public final class ConcreteMathematics implements IMathToolInitializer {
    private static final long serialVersionUID=1L;
    public final Algebra<Unit> unit=AlgebraFactories.carrier("Unit",Unit.class,"Singleton for algebra constants",u -> true);
    public final BooleanAlgebra booleans=new BooleanAlgebra(unit);
    public final RationalField rationals=new RationalField(booleans);
    public final IntegerRing integers=new IntegerRing(rationals,booleans);
    public final ResidueRing residues=new ResidueRing(java.math.BigInteger.valueOf(6),integers,booleans);
    public final NaturalSemiring naturals=new NaturalSemiring(integers,booleans);
    public final SymmetricGroup permutations=new SymmetricGroup(3,naturals,integers,booleans);
    public final AbelianGroupTypeAlgebra abelianGroups=new AbelianGroupTypeAlgebra(naturals,booleans);
    public final FiniteSimplicialAlgebra complexes;
    public final RationalPolynomialRing polynomials=new RationalPolynomialRing(rationals,naturals,booleans);
    public final RationalFunctionField rationalFunctions=new RationalFunctionField(polynomials,rationals,booleans);
    public final IntegerSetAlgebra integerSets=new IntegerSetAlgebra(integers,booleans,naturals,rationals,polynomials);
    public final FiniteIntegerRelationAlgebra integerRelations=new FiniteIntegerRelationAlgebra(integers,integerSets,booleans,naturals);
    public final FiniteIntegerFunctionAlgebra integerFunctions=new FiniteIntegerFunctionAlgebra(integers,integerSets,integerRelations,booleans,naturals);
    public final FiniteCategoryAlgebra categories=new FiniteCategoryAlgebra(integers,integerSets,integerRelations,booleans,naturals);
    public final FiniteFunctorAlgebra functors=new FiniteFunctorAlgebra(categories,integerFunctions,integers,booleans);
    public final FiniteNaturalTransformationAlgebra naturalTransformations=new FiniteNaturalTransformationAlgebra(functors,integerFunctions,integers,booleans);
    public final FiniteEquivalenceAlgebra equivalences=new FiniteEquivalenceAlgebra(categories,functors,naturalTransformations,booleans);
    public final FiniteAdjunctionAlgebra adjunctions=new FiniteAdjunctionAlgebra(categories,functors,naturalTransformations,equivalences,integerFunctions,integers,booleans);
    public final FiniteConeAlgebra cones=new FiniteConeAlgebra(functors,naturalTransformations,integerFunctions,integers,booleans);
    public final FiniteCoconeAlgebra cocones=new FiniteCoconeAlgebra(cones,functors,naturalTransformations,integerFunctions,integers,booleans);
    public final RationalSampleAlgebra samples=new RationalSampleAlgebra(rationals,naturals);
    public final FiniteProbabilityAlgebra<java.math.BigInteger> integerProbabilities=new FiniteProbabilityAlgebra<>("FiniteDistribution(Z)",integers.algebra(),integerSets,rationals,booleans,naturals,mathematics.numbers.Rational::of);
    public final RationalComplexField complexRationals=new RationalComplexField(rationals,booleans);
    public final RationalImaginaryAlgebra imaginaries;
    public final RationalOctonionAlgebra octonions;
    public final RationalDixonZ2Algebra dixonZ2;
    public final RationalTwistedHahnMalcevNeumannAlgebra twistedHahnMalcevNeumann;
    public final RationalTwistedLatticeAlgebraFamily twistedLattice;
    public final RationalCyclotomicAlgebra cyclotomics;
    public final RationalVectorSpace vectors;
    public final RationalMatrixAlgebra matrices;
    public final RationalVectorFamily finiteVectors;
    public final RationalMatrixFamily rectangularMatrices;
    public final IntegerVectorFamily integerVectors;
    public final IntegerMatrixFamily integerMatrices;
    public final PresentedAbelianGroupAlgebra presentedAbelianGroups;
    public final AbelianGroupElementAlgebra abelianGroupElements;
    public final AbelianGroupHomomorphismAlgebra abelianHomomorphisms;
    public final IntegralHomologyAlgebra integralHomology;
    public final FiniteSimplicialMapAlgebra simplicialMaps;
    public final RelativeSimplicialAlgebra relativeComplexes;
    public final RelativeSimplicialMapAlgebra relativeMaps;
    public final SimplicialCoverAlgebra simplicialCovers;
    public final SimplicialCoverMapAlgebra coverMaps;
    public final SimplicialCochainAlgebra cochains;
    public final RelativeSimplicialCochainAlgebra relativeCochains;
    public final SimplicialChainAlgebra simplicialChains;
    public final RelativeSimplicialChainAlgebra relativeChains;
    public final RelativeCapProductAlgebra relativeCaps;
    public final RelativeSimplicialTripleAlgebra relativeTriples;
    public final RelativeSimplicialTripleMapAlgebra tripleMaps;
    public final SimplicialHomotopyAlgebra simplicialHomotopies;
    public final SimplicialHomotopyPathAlgebra homotopyPaths;
    public final SimplicialHomotopyEquivalenceAlgebra homotopyEquivalences;
    public final SimplicialSubdivisionAlgebra subdivisions;
    public final SimplicialCollapseAlgebra collapses;
    public final SimplicialCollapseSequenceAlgebra collapseSequences;
    public final SimplicialChainMapAlgebra chainMaps;
    public final SimplicialChainHomotopyAlgebra chainHomotopies;
    public final SimplicialChainMapSpaceAlgebra chainMapSpaces;
    public final SimplicialChainMapClassAlgebra chainMapClasses;
    public final SimplicialChainEquivalenceAlgebra chainEquivalences;
    public final IntegralChainMappingConeAlgebra chainCones;
    public final IntegralChainConeMapAlgebra chainConeMaps;
    public final IntegralConeHomotopyAlgebra coneHomotopies;
    public final IntegralConeEquivalenceAlgebra coneEquivalences;
    public final IntegralConeMapSpaceAlgebra coneMapSpaces;
    public final IntegralConeChainAlgebra coneChains;
    public final IntegralConeCochainAlgebra coneCochains;
    public final RationalAffineSpaceAlgebra affineSpaces;
    public final FiniteMarkovAlgebra markovKernels;
    public final RationalTensorAlgebra tensors;
    public final RationalExteriorAlgebra exterior;
    public final RationalQuaternionAlgebra quaternions;
    public final RationalMultivariatePolynomialAlgebra multivariatePolynomials;
    public final RationalPolynomialMapAlgebra polynomialMaps;
    public final PolynomialDifferentialFormAlgebra polynomialForms;
    public final PolynomialCellAlgebra polynomialCells;
    public final PolynomialChainAlgebra polynomialChains;
    public final List<PrimeField> primeFields;
    public final DAOModuleDecompositionAlgebra daoModules;
    public final TwoTierAssociatorRegistration twoTierOperators;
    public final CCDRFinitePathAlgebra ccdrFinitePaths;
    public final CrystalLatticeAlgebra crystalLattices;
    public final CrystalSymmetryAlgebra crystalSymmetry;
    public final CrystalPhysicsAlgebra crystalPhysics;
    public final RationalCliffordAlgebra clifford;
    public final FiniteGroupHopfAlgebra groupHopf;
    public final ExteriorDifferentialAlgebra exteriorDGA;
    public final RationalOperatorAlgebra operators;
    public final TruncatedMoyalAlgebra moyal;
    public final RationalQuadraticField quadraticFields;
    public final FiniteHochschildAlgebra hochschild;
    public final PolynomialBVAlgebra bv;
    public final PointedBraidedAlgebra braided;
    public final BoundedAInfinityAlgebra higher;
    public final TruncatedHeisenbergAlgebra heisenberg;
    public final RationalSuperMatrixAlgebra superMatrices;
    public final FiniteAssociativeAlgebra finiteAssociative;
    public final UniversalDifferentialAlgebra universalForms;
    public final SweedlerQuantumAlgebra sweedler;
    public final BoundedLInfinityAlgebra lieHigher;
    public final CanonicalBRSTAlgebra canonicalBRST;
    public final FiniteKTheoryAlgebra finiteKTheory;
    public final RationalPinAlgebra pin;
    public final SplitSpinorAlgebra splitSpinors;
    public final AlbertJordanAlgebra albert;
    public final ComplexOperatorAlgebra complexOperators;
    public final QuantumSl2Algebra quantumSl2;
    public final SuperPolynomialAlgebra superPolynomials;
    public final SemiFreeDGAAlgebra semiFreeDGAs;
    public final LieSuperalgebraAlgebra lieSuperalgebras;
    public final SuperRepresentationAlgebra superRepresentations;
    public final SemiFreeDGAMorphismAlgebra dgaMorphisms;
    public final FiniteHopfAlgebra finiteHopf;
    public final NumberFieldAlgebra numberFields;
    public final NumberFieldMatrixAlgebra numberFieldMatrices;
    public final FusionCategoryAlgebra fusionCategories;
    public final NCQuotientAlgebra ncAlgebras;
    public final PoissonAlgebra poissonAlgebras;
    public final JordanAlgebra jordanAlgebras;
    public final ExceptionalJordanPairAlgebra exceptionalJordanPairs;
    public final QuadraticSpaceAlgebra quadraticSpaces;
    public final RootSystemAlgebra rootSystems;
    public final MatrixAlgebraAlgebra matrixAlgebras;
    public final SpinGeometryAlgebra spinAtlases;
    public final SuperAtlasAlgebra superAtlases;
    public final JetBicomplexAlgebra jetBicomplexes;
    public final AnalyticOperatorAlgebra analyticSpectra;
    public final OperatorAlgebraCStarAlgebra toeplitz;
    public final TopologicalKTheoryAlgebra laurentLoops;
    public final OperatorEvolutionAlgebra operatorExponentials;
    public final KontsevichHigherAlgebra kontsevichWeights;
    public final VertexPresentationAlgebra lambdaBrackets;
    public final NCCompletionAlgebra ncCompletions;
    public final GaloisResolventAlgebra quinticGalois;
    public final NonAssociativeStructureAlgebra naAlgebras;
    public final NonAssociativeBimoduleAlgebra naBimodules;
    public final MatrixLieRepresentationAlgebra matrixLie;
    public final CliffordSpinorModuleAlgebra cliffordIdeals;
    public final FiniteDiracModuliAlgebra diracModuli;
    public final LocalBRSTCohomologyAlgebra localBRST;
    public final TwistedKahlerDiracAlgebra kahlerDirac;
    public final FiniteTensorInvariantAlgebra tensorInvariants;
    public final GraphHolonomyStarAlgebra graphHolonomyStars;
    public final ReductiveIncidenceInvariantAlgebra incidenceInvariants;
    public final EquivariantBifurcationAlgebra equivariantBifurcation;
    public final SpectralTripleDeformationAlgebra spectralTripleDeformation;
    public final ExceptionalLieRepresentationAlgebra exceptionalLieRepresentation;
    public final EquivariantIndexAlgebra equivariantIndex;
    public final ConstrainedEvolutionEventAlgebra constrainedEvolutionEvents;
    public final TannakianReconstructionAlgebra tannakianReconstruction;
    public final EquivariantLocalCarrierDescentAlgebra localCarrierDescent;
    public final CompactificationCascadeAlgebra compactificationCascades;
    public final NativeLocalDynamicsAlgebra nativeLocalDynamics;
    public final NativeResetDifferentialAlgebra nativeResetDifferentials;
    public final MathTool mathTool=new MathTool("concrete-mathematics");
    private final List<ConcreteAlgebra<?>> algebras;
    private final Map<String,OperationRegistration> operations=new LinkedHashMap<>();

    public ConcreteMathematics() { this(2,5); }
    public ConcreteMathematics(int dimension,int... primes) {
        vectors=new RationalVectorSpace(rationals,dimension);
        matrices=new RationalMatrixAlgebra(rationals,vectors,naturals,polynomials,booleans);
        finiteVectors=new RationalVectorFamily(rationals,naturals,vectors);
        rectangularMatrices=new RationalMatrixFamily(rationals,finiteVectors,naturals,booleans,matrices,polynomials);
        integerVectors=new IntegerVectorFamily(integers,naturals,booleans,finiteVectors);
        integerMatrices=new IntegerMatrixFamily(integers,integerVectors,naturals,booleans,rectangularMatrices,abelianGroups);
        presentedAbelianGroups=new PresentedAbelianGroupAlgebra(integerMatrices,abelianGroups,naturals,booleans);
        abelianGroupElements=new AbelianGroupElementAlgebra(presentedAbelianGroups,integerVectors,integers,naturals,booleans);
        abelianHomomorphisms=new AbelianGroupHomomorphismAlgebra(presentedAbelianGroups,abelianGroupElements,integerMatrices,integers,booleans);
        complexes=new FiniteSimplicialAlgebra(booleans,naturals,integers,abelianGroups,integerMatrices);
        integralHomology=new IntegralHomologyAlgebra(complexes,integerMatrices,integerVectors,presentedAbelianGroups,abelianGroups,abelianGroupElements,abelianHomomorphisms,naturals,booleans);
        simplicialMaps=new FiniteSimplicialMapAlgebra(complexes,integerFunctions,integerSets,integers,naturals,booleans,integerMatrices,integralHomology,abelianHomomorphisms);
        relativeComplexes=new RelativeSimplicialAlgebra(complexes,integerSets,integers,naturals,booleans,integerMatrices,integralHomology,abelianGroups,abelianHomomorphisms,simplicialMaps);
        relativeMaps=new RelativeSimplicialMapAlgebra(relativeComplexes,simplicialMaps,integers,naturals,booleans,integerMatrices,integralHomology,abelianHomomorphisms);
        simplicialCovers=new SimplicialCoverAlgebra(complexes,integers,naturals,booleans,integerMatrices,integralHomology,abelianHomomorphisms,relativeMaps);
        coverMaps=new SimplicialCoverMapAlgebra(simplicialCovers,simplicialMaps,relativeMaps,integers,naturals,booleans,integerMatrices,integralHomology,abelianHomomorphisms);
        cochains=new SimplicialCochainAlgebra(complexes,simplicialMaps,integerVectors,integers,naturals,booleans,integralHomology,abelianGroupElements,abelianHomomorphisms);
        relativeCochains=new RelativeSimplicialCochainAlgebra(relativeComplexes,relativeMaps,cochains,integerVectors,integerMatrices,integers,naturals,booleans,integralHomology,abelianGroupElements,abelianHomomorphisms);
        simplicialChains=new SimplicialChainAlgebra(complexes,simplicialMaps,cochains,integerVectors,integerMatrices,integers,naturals,booleans,integralHomology,abelianGroupElements,abelianHomomorphisms);
        relativeChains=new RelativeSimplicialChainAlgebra(relativeComplexes,relativeMaps,simplicialChains,cochains,relativeCochains,integerVectors,integerMatrices,integers,naturals,booleans,integralHomology,abelianGroupElements,abelianHomomorphisms);
        relativeCaps=new RelativeCapProductAlgebra(relativeChains,relativeComplexes,relativeCochains,integerMatrices,abelianGroupElements,abelianHomomorphisms,booleans);
        relativeTriples=new RelativeSimplicialTripleAlgebra(relativeComplexes,complexes,relativeMaps,relativeChains,relativeCochains,integerMatrices,abelianHomomorphisms,naturals,booleans);
        tripleMaps=new RelativeSimplicialTripleMapAlgebra(relativeTriples,simplicialMaps,relativeMaps,naturals,booleans,abelianHomomorphisms);
        simplicialHomotopies=new SimplicialHomotopyAlgebra(simplicialMaps,relativeMaps,relativeComplexes,simplicialChains,cochains,relativeChains,relativeCochains,integerMatrices,naturals,booleans);
        homotopyPaths=new SimplicialHomotopyPathAlgebra(simplicialHomotopies,relativeMaps,relativeComplexes,simplicialChains,cochains,relativeChains,relativeCochains,integerMatrices,naturals,booleans);
        homotopyEquivalences=new SimplicialHomotopyEquivalenceAlgebra(relativeMaps,relativeComplexes,homotopyPaths,abelianHomomorphisms,naturals,booleans,complexes,integers);
        subdivisions=new SimplicialSubdivisionAlgebra(relativeComplexes,complexes,relativeMaps,simplicialHomotopies,abelianHomomorphisms,integerSets,integers,naturals,booleans,integerMatrices,relativeChains,relativeCochains,simplicialChains,cochains);
        collapses=new SimplicialCollapseAlgebra(relativeComplexes,complexes,relativeMaps,integerSets,naturals,booleans,integerMatrices,relativeChains,relativeCochains,simplicialChains,cochains,abelianHomomorphisms);
        collapseSequences=new SimplicialCollapseSequenceAlgebra(collapses,relativeComplexes,complexes,relativeMaps,naturals,booleans,integerMatrices,relativeChains,relativeCochains,simplicialChains,cochains,abelianHomomorphisms);
        chainMaps=new SimplicialChainMapAlgebra(relativeComplexes,relativeMaps,simplicialMaps,collapses,collapseSequences,subdivisions,integers,naturals,booleans,integerMatrices,relativeChains,relativeCochains,simplicialChains,cochains,abelianHomomorphisms);
        chainHomotopies=new SimplicialChainHomotopyAlgebra(chainMaps,simplicialHomotopies,homotopyPaths,collapses,collapseSequences,subdivisions,relativeComplexes,integerMatrices,integers,naturals,booleans,relativeChains,relativeCochains,simplicialChains,cochains,abelianHomomorphisms);
        chainMapSpaces=new SimplicialChainMapSpaceAlgebra(relativeComplexes,chainMaps,integralHomology,presentedAbelianGroups,abelianGroups,abelianGroupElements,booleans,abelianHomomorphisms,integerMatrices);
        chainMapClasses=new SimplicialChainMapClassAlgebra(chainMapSpaces,chainMaps,relativeComplexes,abelianGroupElements,integers,naturals,booleans,abelianHomomorphisms);
        chainEquivalences=new SimplicialChainEquivalenceAlgebra(chainMaps,chainHomotopies,chainMapClasses,relativeComplexes,relativeChains,relativeCochains,abelianHomomorphisms,naturals,booleans,homotopyEquivalences,collapses,collapseSequences,subdivisions);
        chainCones=new IntegralChainMappingConeAlgebra(chainMaps,relativeComplexes,integerMatrices,integralHomology,abelianGroups,abelianHomomorphisms,integers,naturals,booleans);
        coneChains=new IntegralConeChainAlgebra(chainCones,relativeChains,integerVectors,integers,naturals,booleans,integralHomology,abelianGroupElements);
        coneCochains=new IntegralConeCochainAlgebra(chainCones,relativeCochains,integerVectors,integers,naturals,booleans,integralHomology,abelianGroupElements,coneChains);
        chainConeMaps=new IntegralChainConeMapAlgebra(chainCones,chainMaps,chainHomotopies,integerMatrices,abelianHomomorphisms,naturals,booleans,coneChains,coneCochains,integers);
        coneHomotopies=new IntegralConeHomotopyAlgebra(chainConeMaps,chainCones,coneChains,coneCochains,integerMatrices,integers,naturals,booleans,abelianHomomorphisms);
        coneEquivalences=new IntegralConeEquivalenceAlgebra(chainConeMaps,coneHomotopies,chainCones,coneChains,coneCochains,abelianHomomorphisms,naturals,booleans);
        coneMapSpaces=new IntegralConeMapSpaceAlgebra(chainCones,chainConeMaps,integralHomology,presentedAbelianGroups,abelianGroups,abelianGroupElements,booleans);
        affineSpaces=new RationalAffineSpaceAlgebra(rectangularMatrices,finiteVectors,naturals,booleans);
        markovKernels=new FiniteMarkovAlgebra(integers,integerSets,integerProbabilities,integerFunctions,rectangularMatrices,finiteVectors,rationals,naturals,booleans);
        tensors=new RationalTensorAlgebra(rationals,finiteVectors,rectangularMatrices,naturals,booleans);
        exterior=new RationalExteriorAlgebra(rationals,finiteVectors,rectangularMatrices,naturals,booleans);
        quaternions=new RationalQuaternionAlgebra(rationals,complexRationals,finiteVectors,rectangularMatrices,booleans);
        cyclotomics=new RationalCyclotomicAlgebra(rationals,complexRationals,booleans);
        imaginaries=new RationalImaginaryAlgebra(rationals,complexRationals,quaternions,booleans);
        octonions=new RationalOctonionAlgebra(rationals,complexRationals,imaginaries,quaternions,finiteVectors,rectangularMatrices,booleans);
        dixonZ2=new RationalDixonZ2Algebra(rationals,complexRationals,imaginaries,quaternions,octonions,finiteVectors,rectangularMatrices,booleans);
        twistedHahnMalcevNeumann=new RationalTwistedHahnMalcevNeumannAlgebra(rationals,polynomials,rationalFunctions,integers,
                complexRationals,imaginaries,quaternions,octonions,dixonZ2,booleans);
        twistedLattice=new RationalTwistedLatticeAlgebraFamily(RationalTwistedLatticeAlgebraFamily.RANK,quaternions,booleans,rationals,
                complexRationals,imaginaries,octonions,dixonZ2,twistedHahnMalcevNeumann,cyclotomics,integerVectors);
        multivariatePolynomials=new RationalMultivariatePolynomialAlgebra(rationals,naturals,integers,booleans,finiteVectors,rectangularMatrices,polynomials);
        polynomialMaps=new RationalPolynomialMapAlgebra(multivariatePolynomials,rationals,naturals,booleans,finiteVectors,rectangularMatrices);
        polynomialForms=new PolynomialDifferentialFormAlgebra(multivariatePolynomials,polynomialMaps,exterior,rationals,finiteVectors,naturals,booleans);
        polynomialCells=new PolynomialCellAlgebra(polynomialMaps,polynomialForms,finiteVectors,rationals,naturals,booleans);
        polynomialChains=new PolynomialChainAlgebra(polynomialCells,polynomialMaps,polynomialForms,rationals,naturals,integers,booleans);
        List<PrimeField> fields=new ArrayList<>();
        Set<Integer> seen=new HashSet<>();
        for(int prime : primes) {
            if(!seen.add(prime)) throw new IllegalArgumentException("Duplicate prime field: "+prime);
            fields.add(new PrimeField(unit,prime,booleans));
        }
        primeFields=Collections.unmodifiableList(fields);
        booleans.connectScalars(naturals,integers,rationals,complexRationals,quaternions,imaginaries,octonions,dixonZ2,twistedHahnMalcevNeumann,cyclotomics,twistedLattice,polynomials,rationalFunctions,
                tensors,matrices,residues,primeFields);
        List<ConcreteAlgebra<?>> values=new ArrayList<>(Arrays.asList(booleans,naturals,integers,rationals,complexRationals,imaginaries,octonions,dixonZ2,twistedHahnMalcevNeumann,vectors,matrices,finiteVectors,rectangularMatrices,affineSpaces,tensors,exterior,quaternions,polynomials,rationalFunctions,integerSets,samples,integerProbabilities,complexes,integerRelations,permutations,residues,integerFunctions,categories,functors,naturalTransformations,equivalences,adjunctions,cones,cocones));
        daoModules=new DAOModuleDecompositionAlgebra(this);
        twoTierOperators=new TwoTierAssociatorRegistration(this);
        ccdrFinitePaths=new CCDRFinitePathAlgebra(this);
        CCDRFinitePathSession100Operations.extendCategory(categories,this);
        values.add(daoModules); values.add(twoTierOperators); values.add(ccdrFinitePaths);
        values.add(cyclotomics); values.add(twistedLattice);
        values.add(multivariatePolynomials); values.add(polynomialMaps);
        values.add(polynomialForms);
        values.add(polynomialCells); values.add(polynomialChains);
        values.add(markovKernels);
        values.add(abelianGroups);
        values.add(integerVectors); values.add(integerMatrices);
        values.add(presentedAbelianGroups); values.add(abelianGroupElements);
        values.add(abelianHomomorphisms);
        values.add(integralHomology);
        values.add(simplicialMaps);
        values.add(relativeComplexes);
        values.add(relativeMaps);
        values.add(simplicialCovers);
        values.add(coverMaps);
        values.add(cochains);
        values.add(relativeCochains);
        values.add(simplicialChains);
        values.add(relativeChains);
        values.add(relativeCaps);
        values.add(relativeTriples);
        values.add(tripleMaps);
        values.add(simplicialHomotopies);
        values.add(homotopyPaths);
        values.add(homotopyEquivalences);
        values.add(subdivisions);
        values.add(collapses);
        values.add(collapseSequences);
        values.add(chainMaps);
        values.add(chainHomotopies);
        values.add(chainMapSpaces);
        values.add(chainMapClasses);
        values.add(chainEquivalences);
        values.add(chainCones);
        values.add(chainConeMaps);
        values.add(coneChains);
        values.add(coneCochains);
        values.add(coneHomotopies);
        values.add(coneEquivalences);
        values.add(coneMapSpaces);
        crystalLattices=new CrystalLatticeAlgebra(this); crystalSymmetry=new CrystalSymmetryAlgebra(this,crystalLattices); crystalPhysics=new CrystalPhysicsAlgebra(this,crystalLattices,crystalSymmetry);
        values.add(crystalLattices); values.add(crystalSymmetry); values.add(crystalPhysics);
        clifford=new RationalCliffordAlgebra(this); groupHopf=new FiniteGroupHopfAlgebra(this);
        exteriorDGA=new ExteriorDifferentialAlgebra(this); operators=new RationalOperatorAlgebra(this);
        moyal=new TruncatedMoyalAlgebra(this); quadraticFields=new RationalQuadraticField(this);
        hochschild=new FiniteHochschildAlgebra(this); bv=new PolynomialBVAlgebra(this);
        braided=new PointedBraidedAlgebra(this); higher=new BoundedAInfinityAlgebra(this);
        heisenberg=new TruncatedHeisenbergAlgebra(this); superMatrices=new RationalSuperMatrixAlgebra(this);
        values.addAll(Arrays.asList(clifford,groupHopf,exteriorDGA,operators,moyal,quadraticFields,hochschild,bv,braided,higher,heisenberg,superMatrices));
        finiteAssociative=new FiniteAssociativeAlgebra(this); values.add(finiteAssociative);
        universalForms=new UniversalDifferentialAlgebra(this); values.add(universalForms);
        sweedler=new SweedlerQuantumAlgebra(this); values.add(sweedler);
        lieHigher=new BoundedLInfinityAlgebra(this); values.add(lieHigher);
        canonicalBRST=new CanonicalBRSTAlgebra(this); values.add(canonicalBRST);
        finiteKTheory=new FiniteKTheoryAlgebra(this); values.add(finiteKTheory);
        pin=new RationalPinAlgebra(this); values.add(pin);
        splitSpinors=new SplitSpinorAlgebra(this); values.add(splitSpinors);
        albert=new AlbertJordanAlgebra(this); values.add(albert);
        complexOperators=new ComplexOperatorAlgebra(this); values.add(complexOperators);
        quantumSl2=new QuantumSl2Algebra(this); values.add(quantumSl2);
        superPolynomials=new SuperPolynomialAlgebra(this); values.add(superPolynomials);
        semiFreeDGAs=new SemiFreeDGAAlgebra(this,superPolynomials.algebra()); values.add(semiFreeDGAs);
        lieSuperalgebras=new LieSuperalgebraAlgebra(this); values.add(lieSuperalgebras);
        superRepresentations=new SuperRepresentationAlgebra(this,lieSuperalgebras.algebra()); values.add(superRepresentations);
        dgaMorphisms=new SemiFreeDGAMorphismAlgebra(this,semiFreeDGAs.algebra(),lieSuperalgebras.algebra()); values.add(dgaMorphisms);
        finiteHopf=new FiniteHopfAlgebra(this); values.add(finiteHopf);
        numberFields=new NumberFieldAlgebra(this); values.add(numberFields);
        numberFieldMatrices=new NumberFieldMatrixAlgebra(this,numberFields); values.add(numberFieldMatrices);
        fusionCategories=new FusionCategoryAlgebra(this,numberFields.algebra()); values.add(fusionCategories);
        ncAlgebras=new NCQuotientAlgebra(this); values.add(ncAlgebras);
        poissonAlgebras=new PoissonAlgebra(this); values.add(poissonAlgebras);
        jordanAlgebras=new JordanAlgebra(this); values.add(jordanAlgebras);
        exceptionalJordanPairs=new ExceptionalJordanPairAlgebra(this); values.add(exceptionalJordanPairs);
        quadraticSpaces=new QuadraticSpaceAlgebra(this); values.add(quadraticSpaces);
        rootSystems=new RootSystemAlgebra(this,lieSuperalgebras.algebra(),ncAlgebras.algebra()); values.add(rootSystems); CCDRFinitePathSession100Operations.extendRootSystem(rootSystems,this);
        matrixAlgebras=new MatrixAlgebraAlgebra(this); values.add(matrixAlgebras);
        spinAtlases=new SpinGeometryAlgebra(this); values.add(spinAtlases); CCDRFinitePathSession100Operations.extendSpin(spinAtlases,this);
        superAtlases=new SuperAtlasAlgebra(this); values.add(superAtlases);
        jetBicomplexes=new JetBicomplexAlgebra(this,lieSuperalgebras.algebra()); values.add(jetBicomplexes);
        analyticSpectra=new AnalyticOperatorAlgebra(this,spinAtlases.algebra()); values.add(analyticSpectra);
        toeplitz=new OperatorAlgebraCStarAlgebra(this); values.add(toeplitz);
        laurentLoops=new TopologicalKTheoryAlgebra(this); values.add(laurentLoops);
        operatorExponentials=new OperatorEvolutionAlgebra(this); values.add(operatorExponentials);
        kontsevichWeights=new KontsevichHigherAlgebra(this,poissonAlgebras.algebra()); values.add(kontsevichWeights);
        lambdaBrackets=new VertexPresentationAlgebra(this,lieSuperalgebras.algebra()); values.add(lambdaBrackets);
        ncCompletions=new NCCompletionAlgebra(this,ncAlgebras.algebra()); values.add(ncCompletions);
        quinticGalois=new GaloisResolventAlgebra(this); values.add(quinticGalois);
        naAlgebras=new NonAssociativeStructureAlgebra(this); values.add(naAlgebras);
        naBimodules=new NonAssociativeBimoduleAlgebra(this,naAlgebras); values.add(naBimodules);
        matrixLie=new MatrixLieRepresentationAlgebra(this,naAlgebras,naBimodules); values.add(matrixLie); CCDRFinitePathSession100Operations.extendMatrixLie(matrixLie,this);
        cliffordIdeals=new CliffordSpinorModuleAlgebra(this,naAlgebras,naBimodules); values.add(cliffordIdeals);
        diracModuli=new FiniteDiracModuliAlgebra(this); values.add(diracModuli); CCDRFinitePathSession100Operations.extendDirac(diracModuli,this);
        localBRST=new LocalBRSTCohomologyAlgebra(this,matrixLie); values.add(localBRST); CCDRFinitePathSession100Operations.extendBRST(localBRST,this);
        kahlerDirac=new TwistedKahlerDiracAlgebra(this); values.add(kahlerDirac);
        tensorInvariants=new FiniteTensorInvariantAlgebra(this); values.add(tensorInvariants);
        graphHolonomyStars=new GraphHolonomyStarAlgebra(this); values.add(graphHolonomyStars);
        incidenceInvariants=new ReductiveIncidenceInvariantAlgebra(this); values.add(incidenceInvariants);
        tannakianReconstruction=new TannakianReconstructionAlgebra(this); values.add(tannakianReconstruction); localCarrierDescent=new EquivariantLocalCarrierDescentAlgebra(this); values.add(localCarrierDescent);
        // Session 98 (AD-194 order): EquivariantBifurcation -> SpectralTripleDeformation -> ExceptionalLieRepresentation -> EquivariantIndex
        equivariantBifurcation=new EquivariantBifurcationAlgebra(this); values.add(equivariantBifurcation);
        spectralTripleDeformation=new SpectralTripleDeformationAlgebra(this); values.add(spectralTripleDeformation);
        exceptionalLieRepresentation=new ExceptionalLieRepresentationAlgebra(this); values.add(exceptionalLieRepresentation);
        CCDRSession106Operations.register(localCarrierDescent, exceptionalLieRepresentation, this); // post-E8: existing owners only
        CCDRSession107Operations.register(localCarrierDescent, exceptionalLieRepresentation, this); // post-S106: actual completed owners
        CCDRSession109Operations.structural(this); // structural only: event owners do not exist yet
        CCDRSession110Operations.structural(this);
         CCDRSession111Operations.structural(this); // target-only, no predecessor takeover
        CCDRSession112Operations.structural(this); // same structural owner; no event extension
         CCDRSession113Operations.structural(this); // same owner, after S112, no event hook
        CCDRSession114Operations.structural(this); // same initialized structural owner, no event hook
        CCDRSession115Operations.structural(this);
         CCDRSession116Operations.structural(this); // actual pair/source maps, same owner, no event hook
        CCDRSession117Operations.structural(this); // SAME owner/prerequisites, before snapshot and single registration
         CCDRSession118Operations.structural(this); // actual source-arrow constraints/interaction, no event hook
         CCDRSession119Operations.structural(this); // SAME actual generated-source parent, before single registration
         CCDRSession120Operations.structural(this); // SAME S119 owner; full finite coefficient transfer, no event hook
        equivariantIndex=new EquivariantIndexAlgebra(this,equivariantBifurcation); values.add(equivariantIndex);
        constrainedEvolutionEvents=new ConstrainedEvolutionEventAlgebra(this); values.add(constrainedEvolutionEvents);
        nativeLocalDynamics=new NativeLocalDynamicsAlgebra(this); values.add(nativeLocalDynamics);
        nativeResetDifferentials=new NativeResetDifferentialAlgebra(this); values.add(nativeResetDifferentials);
        compactificationCascades=new CompactificationCascadeAlgebra(this); values.add(compactificationCascades);
        CCDRSession109Operations.events(this); // all four SAME event owners, before carrier snapshot and normal registration
        CCDRSession110Operations.events(this);
        values.addAll(fields); algebras=Collections.unmodifiableList(values);
        for(ConcreteAlgebra<?> algebra : algebras) {
            algebra.register(mathTool);
            for(OperationRegistration entry : algebra.operations().values()) {
                if(operations.putIfAbsent(entry.id,entry)!=null) throw new IllegalArgumentException("Duplicate operation id: "+entry.id);
            }
        }
    }
    public MathTool initialize() { return mathTool; }
    public List<ConcreteAlgebra<?>> algebras() { return algebras; }
    /** Descriptive registry only. Execution goes through Algebra and AlgebraFlow. */
    public Map<String,OperationRegistration> operations() { return Collections.unmodifiableMap(operations); }
    public <T> AlgebraFlow<T> flow(ConcreteAlgebra<T> algebra,List<T> input) {
        return flow(algebra.algebra(),input);
    }
    /** Public typed entry for a registered auxiliary carrier, with the same MathTool-instance isolation. */
    public <T> AlgebraFlow<T> flow(Algebra<T> algebra,List<T> input) {
        String name=algebra.getAlgebraName();
        if(mathTool.getAlgebra(name)!=algebra) throw new IllegalArgumentException("The algebra belongs to a different MathTool");
        return new AlgebraFlow<>(new ListAlgebraInput<>(algebra,input),this,name);
    }
}
