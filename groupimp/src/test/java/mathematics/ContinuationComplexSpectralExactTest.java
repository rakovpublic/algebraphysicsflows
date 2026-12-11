package mathematics;
import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

public class ContinuationComplexSpectralExactTest {
    private final ConcreteMathematics m=new ConcreteMathematics();
    private static ComplexOperator op(long[][] real,long[][] imaginary){return new ComplexOperator(new ComplexRationalMatrix(matrix(real),matrix(imaginary)));}
    private static ComplexOperator diagonal(long a,long b){return ComplexOperator.real(matrix(new long[][]{{a,0},{0,b}}));}
    private FiniteComplexSpectralTriple scalarTriple(ComplexOperator d,ComplexOperator g){return new FiniteComplexSpectralTriple(Collections.singletonList(ComplexOperator.real(RationalMatrix.identity(d.matrix().rows()))),d,g);}
    @Test public void complexAdjointsRealificationAndPositiveSchurTestsAreNotRealTransposeSubstitutes(){
        ComplexOperator sigmaY=op(new long[][]{{0,0},{0,0}},new long[][]{{0,-1},{1,0}});assertEquals(true,run(m,m.complexOperators,"is-self-adjoint",sigmaY,null));assertEquals(true,run(m,m.complexOperators,"is-unitary",sigmaY,null));assertEquals(false,run(m,m.complexOperators,"is-positive",sigmaY,null));assertEquals(q(1),run(m,m.complexOperators,"norm-squared",sigmaY,null));assertEquals(sigmaY,run(m,m.complexOperators,"from-realification",run(m,m.complexOperators,"realification",sigmaY,null),null));assertEquals(ComplexOperator.real(RationalMatrix.identity(2)),run(m,m.complexOperators,"compose",sigmaY,run(m,m.complexOperators,"inverse",sigmaY,null)));
        ComplexOperator rankOne=op(new long[][]{{1,0},{0,1}},new long[][]{{0,1},{-1,0}});assertEquals(true,run(m,m.complexOperators,"is-positive",rankOne,null));ComplexOperator rho=rankOne.scale(new RationalComplex(Rational.of(1,2),q(0)));assertEquals(true,run(m,m.complexOperators,"is-density",rho,null));assertEquals(q(-1),run(m,m.complexOperators,"expectation",rho,sigmaY));assertEquals(new FiniteBlockK0(new int[]{2},new BigInteger[]{BigInteger.ONE}),run(m,m.complexOperators,"projection-class",rho,null));assertEquals(true,run(m,m.complexOperators,"is-positive",diagonal(0,1),null));assertEquals(false,run(m,m.complexOperators,"is-positive",diagonal(-1,1),null));
        ComplexOperator irrational=ComplexOperator.real(matrix(new long[][]{{1,1},{0,1}}));assertThrows(MathFailure.class,()->run(m,m.complexOperators,"norm-squared",irrational,null));
    }
    @Test public void computedComplexCommutantIsOverQAndCommutesWithTheOriginalComplexMatrix(){ComplexOperator a=op(new long[][]{{0,0},{0,0}},new long[][]{{0,-1},{1,0}});List<ComplexOperator> basis=a.commutantBasisQ();assertEquals(4,basis.size());for(ComplexOperator b:basis)assertTrue(a.commutator(b).matrix().isZero());assertEquals(8,ComplexOperator.real(RationalMatrix.identity(2)).commutantBasisQ().size());run(m,m.complexOperators,"commutant-basis-Q",a,null);}
    @Test public void allEvenKoSignsUseActualAntiunitaryConjugationAndValidateGradings(){
        ComplexOperator identity=diagonal(1,1),zero=diagonal(0,0),gamma=diagonal(1,-1),quaternionic=ComplexOperator.real(matrix(new long[][]{{0,1},{-1,0}})),swap=ComplexOperator.real(matrix(new long[][]{{0,1},{1,0}}));
        for(int ko:new int[]{0,2,4,6}){ComplexOperator u=ko==0?identity:(ko==6?swap:quaternionic),g=ko==4?identity:gamma;FiniteComplexRealStructure j=(FiniteComplexRealStructure)run(m,m.complexOperators,"antiunitary-with-KO",u,BigInteger.valueOf(ko));assertEquals(true,run(m,m.complexOperators,"verify-real-structure",scalarTriple(zero,g),j));assertEquals(BigInteger.valueOf(ko),run(m,m.complexOperators,"KO-dimension",j,null));}
        assertThrows(MathFailure.class,()->run(m,m.complexOperators,"antiunitary-with-KO",identity,BigInteger.valueOf(2)));assertThrows(MathFailure.class,()->run(m,m.complexOperators,"with-grading",FiniteComplexSpectralTriple.fromReal(FiniteRealSpectralTriple.twoPoint(q(1))),identity));
        ComplexOperator imaginaryD=op(new long[][]{{0,0},{0,0}},new long[][]{{0,-1},{1,0}});FiniteComplexSpectralTriple odd=scalarTriple(imaginaryD,null);assertEquals(true,run(m,m.complexOperators,"verify-real-structure",odd,new FiniteComplexRealStructure(identity,1)));assertEquals(false,run(m,m.complexOperators,"verify-real-structure",odd,new FiniteComplexRealStructure(identity,7)));
    }
    @Test public void realStructureOrderZeroUsesTheOppositeStarAlgebraNotJustOriginalGenerators(){
        ComplexOperator e12=ComplexOperator.real(matrix(new long[][]{{0,1},{0,0}})),i2=diagonal(1,1),zero4=ComplexOperator.real(RationalMatrix.identity(4).scale(q(0))),identity4=ComplexOperator.real(RationalMatrix.identity(4));ComplexOperator left=ComplexOperator.tensor(e12,i2),flip=ComplexOperator.real(matrix(new long[][]{{1,0,0,0},{0,0,1,0},{0,1,0,0},{0,0,0,1}}));FiniteComplexSpectralTriple t=new FiniteComplexSpectralTriple(Collections.singletonList(left),zero4,identity4);assertEquals(true,run(m,m.complexOperators,"verify-real-structure",t,new FiniteComplexRealStructure(flip,0)));assertEquals(false,run(m,m.complexOperators,"verify-real-structure",t,new FiniteComplexRealStructure(identity4,0)));
        ComplexOperator swap=ComplexOperator.real(matrix(new long[][]{{0,1},{1,0}}));FiniteComplexSpectralTriple falsePass=new FiniteComplexSpectralTriple(Collections.singletonList(e12),diagonal(0,0),null);assertEquals(false,run(m,m.complexOperators,"verify-real-structure",falsePass,new FiniteComplexRealStructure(swap,7)));
    }
    @Test public void complexProductDiracAndFiniteHeatPolynomialAreDerivedWithoutSpectralGuessing(){
        FiniteComplexSpectralTriple a=(FiniteComplexSpectralTriple)run(m,m.complexOperators,"from-real-triple",FiniteRealSpectralTriple.twoPoint(q(2)),null),b=FiniteComplexSpectralTriple.fromReal(FiniteRealSpectralTriple.twoPoint(q(3))),product=(FiniteComplexSpectralTriple)run(m,m.complexOperators,"even-left-product",a,b);assertEquals(ComplexOperator.real(RationalMatrix.identity(4).scale(q(13))),product.dirac().multiply(product.dirac()));assertEquals(q(676),run(m,m.complexOperators,"polynomial-spectral-action",product,new Polynomial(q(0),q(0),q(1))));assertEquals(new Polynomial(q(4),q(-52),q(338),Rational.of(-4394,3)),run(m,m.complexOperators,"heat-trace-Taylor",product,BigInteger.valueOf(3)));assertEquals(true,run(m,m.complexOperators,"is-even",product,null));assertThrows(MathFailure.class,()->run(m,m.complexOperators,"norm-squared",ComplexOperator.real(matrix(new long[][]{{1,1},{0,1}})),null));assertThrows(MathFailure.class,()->run(m,m.complexOperators,"even-left-product",product,product));
    }
}
