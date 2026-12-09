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
        String name=algebra.algebra().getAlgebraName();
        if(mathTool.getAlgebra(name)!=algebra.algebra()) throw new IllegalArgumentException("The algebra belongs to a different MathTool");
        return new AlgebraFlow<>(new ListAlgebraInput<>(algebra.algebra(),input),this,name);
    }
}
