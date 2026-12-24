package mathematics;

import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.foundations.Unit;
import java.util.*;
import java.math.BigInteger;
import static mathematics.AdvancedNativeTestSupport.*;

/** Witness selection only; all execution delegates to the existing test helper's actual AlgebraFlow calls. */
public final class ContinuationNativeTestSupport {
    private ContinuationNativeTestSupport(){}
    public static boolean owns(ConcreteAlgebra<?> a){return a instanceof QuantumSl2Algebra||a instanceof ComplexOperatorAlgebra||a instanceof AlbertJordanAlgebra||a instanceof FiniteAssociativeAlgebra||a instanceof UniversalDifferentialAlgebra||a instanceof SweedlerQuantumAlgebra||a instanceof BoundedLInfinityAlgebra||a instanceof CanonicalBRSTAlgebra||a instanceof FiniteKTheoryAlgebra||a instanceof RationalPinAlgebra||a instanceof SplitSpinorAlgebra;}
    public static FiniteAssociativeElement dual(){return FiniteAssociativeElement.truncatedPolynomial(2).basis(1);}
    public static FiniteBlockK0 k0(){return new FiniteBlockK0(new int[]{1},new BigInteger[]{BigInteger.ONE});}
    public static FiniteBlockStarMap map(){return new FiniteBlockStarMap(new int[]{1},new int[]{1},new BigInteger[][]{{BigInteger.ONE}});}
    public static BoundedAInfinity associative(){return new BoundedAInfinity(new int[]{-1},Arrays.asList(new RationalTensor(new int[]{1,1},q(0)),ones(1,1,1)));}
    public static BoundedLInfinity abelian(){return BoundedLInfinity.fromAInfinity(associative());}
    public static RationalPinVersor pin(){return RationalPinVersor.fromUnitVector(RationalClifford.basis(v(1,-1),1));}
    public static void exerciseBuilder(ConcreteMathematics m,ConcreteAlgebra<?> owner){
        for(Map.Entry<String,OperationRegistration> row:owner.operations().entrySet()){
            String n=row.getKey();OperationRegistration e=row.getValue();Object a=sample(e.first.getParamClass()),b=e.second==null?null:sample(e.second.getParamClass());
            if(owner==m.finiteAssociative){if(n.equals("from-structure")){a=dual().presentation().tensor();b=v(1,0);}if(n.equals("quotient"))b=matrix(new long[][]{{0},{1}});if(n.equals("truncated-polynomial-unit"))a=BigInteger.valueOf(2);}
            if(owner==m.universalForms&&n.equals("hochschild-boundary"))a=UniversalDifferentialForm.fromElement(dual()).differential();
            if(owner==m.sweedler){if(n.equals("from-coordinates"))a=v(1,0,0,0);if(n.equals("q-binomial"))b=v(2,1);}
            if(owner==m.lieHigher){if(n.equals("strict-endomorphism"))b=RationalMatrix.identity(1);if(n.equals("maurer-cartan-residual")||n.equals("twist")||n.equals("unary-action"))b=v(0);}
            if(owner==m.canonicalBRST){if(n.equals("from-constraints")){a=new PolynomialMap(MultivariatePolynomial.variable(2,1));b=new RationalTensor(new int[]{1,1,1},q(0));}if(n.startsWith("cohomology-"))b=v(0,1);if(n.equals("with-coordinates"))b=CanonicalBRSTState.translation().coordinates();}
            if(owner==m.finiteKTheory){if(n.equals("chiral-index-certificate"))a=matrix(new long[][]{{0,1},{1,0},{1,0},{0,-1},{1,0},{0,1}});if(n.equals("from-blocks-coordinates")){a=v(1);b=v(1);}if(n.equals("Morita-to-blocks"))b=v(1);if(n.equals("star-map-from-blocks")||n.equals("KK-from-blocks"))b=matrix(new long[][]{{1,1}});}
            if(owner==m.splitSpinors){if(n.equals("vacuum"))a=BigInteger.ONE;if(n.equals("spin-connection-coefficient"))b=matrix(new long[][]{{0,1},{1,0}});}
            if(owner==m.quantumSl2){if(n.equals("from-parameter-coordinates"))b=v(1,1,0);if(n.equals("with-coordinates"))b=v(1,0);if(n.equals("quantum-trace"))b=RationalMatrix.identity(2);if(n.equals("verify-Yang-Baxter"))b=v(1,1);}
            if(owner==m.complexOperators){
                if(n.equals("from-real-matrix"))a=RationalMatrix.identity(2);
                if(n.equals("from-realification"))a=RationalMatrix.identity(4);
                if(n.equals("expectation")){a=ComplexOperator.real(RationalMatrix.identity(2)).scale(new RationalComplex(Rational.of(1,2),q(0)));b=ComplexOperator.real(RationalMatrix.identity(2));}
                if(n.equals("from-dirac-representation"))b=new RationalTensor(new int[]{2,1,2,2},q(1),q(0),q(0),q(1),q(0),q(0),q(0),q(0));
                if(n.equals("with-grading"))b=ComplexOperator.real(matrix(new long[][]{{1,0},{0,-1}}));
            }
            if(owner==m.albert){if(n.equals("from-coordinates"))a=AlbertJordanElement.unit().coordinates();if(n.equals("from-diagonal"))a=v(1,2,3);}
            run(m,owner,n,a,b);
        }
    }
    private static Object sample(Class<?> c){
        if(c==Unit.class)return Unit.INSTANCE;if(c==Rational.class)return q(2);if(c==BigInteger.class)return BigInteger.ZERO;
        if(c==RationalComplex.class)return new RationalComplex(q(2),q(1));
        if(c==RationalVector.class)return v(1);if(c==RationalMatrix.class)return matrix(new long[][]{{1,1}});
        if(c==RationalTensor.class)return dual().presentation().tensor();
        if(c==RationalQuadratic.class)return new RationalQuadratic(2,q(1),q(1));
        if(c==QuantumSl2Module.class)return new QuantumSl2Module(q(2),1,v(1,0));
        if(c==Polynomial.class)return new Polynomial(q(1),q(1));
        if(c==FiniteRealSpectralTriple.class)return FiniteRealSpectralTriple.twoPoint(q(1));
        if(c==ComplexRationalMatrix.class)return ComplexRationalMatrix.identity(2);
        if(c==ComplexOperator.class)return ComplexOperator.real(RationalMatrix.identity(2));
        if(c==FiniteComplexSpectralTriple.class)return FiniteComplexSpectralTriple.fromReal(FiniteRealSpectralTriple.twoPoint(q(1)));
        if(c==FiniteComplexRealStructure.class)return new FiniteComplexRealStructure(ComplexOperator.real(RationalMatrix.identity(2)),0);
        if(c==mathematics.topology.FiniteSpectralTripleCertificate.class)return mathematics.topology.FiniteSpectralTripleCertificate.certify(FiniteComplexSpectralTriple.fromReal(FiniteRealSpectralTriple.twoPoint(q(1))),new FiniteComplexRealStructure(ComplexOperator.real(RationalMatrix.identity(2)),0));
        if(c==AlbertJordanElement.class)return AlbertJordanElement.unit();
        if(c==FiniteAssociativeElement.class)return dual();
        if(c==FiniteGroupHopf.class)return cyclic(2);
        if(c==UniversalDifferentialForm.class)return UniversalDifferentialForm.fromElement(dual());
        if(c==SweedlerHopfElement.class)return SweedlerHopfElement.basis(2);
        if(c==BoundedAInfinity.class)return associative();if(c==BoundedLInfinity.class)return abelian();
        if(c==CanonicalBRSTState.class)return CanonicalBRSTState.translation();
        if(c==PolynomialMap.class)return new PolynomialMap(MultivariatePolynomial.variable(2,1));
        if(c==PolynomialDifferentialForm.class)return CanonicalBRSTState.translation().coordinates();
        if(c==FiniteBlockK0.class)return k0();if(c==FiniteBlockStarMap.class)return map();if(c==FiniteKKClass.class)return map().kkClass();
        if(c==FiniteEvenFredholmCycle.class)return new FiniteEvenFredholmCycle(matrix(new long[][]{{1,0}}));
        if(c==RationalOperator.class)return new RationalOperator(matrix(new long[][]{{1,0},{0,0}}));
        if(c==RationalPinVersor.class)return pin();if(c==RationalClifford.class)return RationalClifford.basis(v(1,-1),1);
        if(c==SplitSpinorState.class)return SplitSpinorState.vacuum(1);
        throw new AssertionError("No continuation fixture for "+c);
    }
}
