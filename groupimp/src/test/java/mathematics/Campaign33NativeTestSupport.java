package mathematics;

import algebra.concrete.*;
import mathematics.analytic.*;
import mathematics.geometry.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.foundations.Unit;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** Fixture selection for the campaign-33 analytic builders; every call executes through AdvancedNativeTestSupport.run (actual AlgebraFlow). */
public final class Campaign33NativeTestSupport {
    private Campaign33NativeTestSupport(){}
    public static boolean owns(ConcreteAlgebra<?> a){return a instanceof SpinGeometryAlgebra||a instanceof SuperAtlasAlgebra||a instanceof JetBicomplexAlgebra||a instanceof AnalyticOperatorAlgebra||a instanceof OperatorAlgebraCStarAlgebra||a instanceof TopologicalKTheoryAlgebra||a instanceof OperatorEvolutionAlgebra||a instanceof KontsevichHigherAlgebra||a instanceof VertexPresentationAlgebra||a instanceof NCCompletionAlgebra||a instanceof GaloisResolventAlgebra;}
    public static Rational r(long a,long b){return Rational.of(a,b);}
    public static RationalVector rv(Rational... q){return new RationalVector(q);}
    public static RationalComplex c(long re,long im){return new RationalComplex(q(re),q(im));}
    public static RationalMatrix rows(Rational[][] a){return new RationalMatrix(a);}
    public static Polynomial poly(long... c){return Campaign32NativeTestSupport.poly(c);}
    /** 3z + 1 + i/z as rows (k, Re, Im). */
    public static RationalMatrix loop3(){return matrix(new long[][]{{1,3,0},{0,1,0},{-1,0,1}});}
    public static LaurentLoop scalarLoop(long[][] rows){SortedMap<Integer,RationalComplex> m=new TreeMap<>();for(long[] x:rows)m.put((int)x[0],new RationalComplex(q(x[1]),q(x[2])));return LaurentLoop.scalar(m);}
    /** sl2 (e,f,h) as a purely even structure-constant Lie algebra. */
    public static LieSuperElement sl2(){Rational[][][] f=(Rational[][][])JetBicomplex.sl2()[0];Rational[] flat=new Rational[27];int t=0;for(int a=0;a<3;a++)for(int b=0;b<3;b++)for(int d=0;d<3;d++)flat[t++]=f[a][b][d];return new LieSuperElement(new LieSuperElement.Structure(new int[3],new RationalTensor(new int[]{3,3,3},flat)),v(1,0,0));}
    public static NCQuotientElement freeX(){return NCQuotientElement.free(2).generator(0);}
    public static NCQuotientElement freeY(){return NCQuotientElement.free(2).generator(1);}
    public static NCQuotientElement commutatorRelation(){return freeY().multiply(freeX()).add(freeX().multiply(freeY()).scale(q(-1)));}
    public static NCCompletion polynomialRing(){Map<List<Integer>,Rational> rel=new HashMap<>();rel.put(Arrays.asList(1,0),q(1));rel.put(Arrays.asList(0,1),q(-1));return NCCompletion.start(2,Collections.singletonList(rel),null,50,12,1000);}
    public static Polynomial cyclicQuintic(){return poly(1,3,-3,-4,1,1);}
    public static JetBicomplex abelian(int n){Object[] g=JetBicomplex.abelian();return new JetBicomplex(n,2,(Rational[][][])g[0],(Rational[][][])g[1],true,1);}
    public static void exerciseBuilder(ConcreteMathematics m,ConcreteAlgebra<?> owner){
        for(Map.Entry<String,OperationRegistration> row:owner.operations().entrySet()){
            String n=row.getKey();OperationRegistration e=row.getValue();Object a=sample(e.first.getParamClass()),b=e.second==null?null:sample(e.second.getParamClass());
            if(owner==m.spinAtlases){
                if(n.equals("fold-fibre-spin-lift"))a=v(1);
                if(n.equals("flat-torus"))a=v(1,-1);
                if(n.equals("scalar-curvature-at")||n.equals("heat-densities-at"))b=v(0,1,2);
                if(n.equals("chart-area-over-pi"))b=BigInteger.ZERO;
                if(n.equals("post-fold-spin-support"))a=rv(q(5),r(-1,2),r(1,2),r(1,2),r(1,2),q(1),q(0)); // Session 98 extension: [d, p_1..p_(d-1), s, axes]
            }
            if(owner==m.superAtlases){
                if(n.equals("berezinian-at"))b=v(0,2);
                if(n.equals("glues-body-sections"))b=v(1,1);
            }
            if(owner==m.jetBicomplexes){
                if(n.equals("abelian")||n.equals("sl2")||n.equals("sl2-wrong-sign")){a=BigInteger.valueOf(2);b=BigInteger.valueOf(2);}
                if(n.equals("from-lie-algebra")){a=sl2();b=v(2,2);}
                if(n.equals("chern-simons-descent")||n.equals("descent-component-sizes"))a=abelian(3);
            }
            if(owner==m.analyticSpectra){
                if(n.equals("diagonal")){a=q(1);b=poly(0,2);}
                if(n.equals("heat-expansion"))b=BigInteger.valueOf(3);
                if(n.equals("zeta-at-nonpositive"))b=BigInteger.ONE;
                if(n.equals("heat-trace-enclosure")||n.equals("heat-expansion-enclosure"))b=r(1,10);
                if(n.equals("torus-heat-poisson")){a=rv(q(0),r(1,2));b=r(1,10);}
                if(n.equals("two-point-distance"))a=c(3,4);
                if(n.equals("certified-minimum")){a=poly(-2,0,0,1);b=v(0,1);}
                if(n.equals("certified-maximum-of-reciprocal")){a=poly(1,-1,1);b=v(0,2);}
            }
            if(owner==m.toeplitz){
                if(n.equals("word")){a=v(1,2);b=c(1,0);}
                if(n.equals("toeplitz-of-symbol"))a=matrix(new long[][]{{1,1,0},{-1,2,0}});
                if(n.equals("monomial-index")){a=BigInteger.valueOf(2);b=BigInteger.ZERO;}
                if(n.equals("compact-part-matrix-units"))a=ToeplitzAlgebra.Element.matrixUnit(0,1);
                if(n.startsWith("gns-"))a=rows(new Rational[][]{{r(1,3),q(0)},{q(0),r(2,3)}});
                if(n.equals("frobenius-violates-cstar-identity")||n.equals("operator-norm-cstar-identity"))a=RationalMatrix.identity(2);
                if(n.equals("stationary-bratteli-dimensions")){a=matrix(new long[][]{{1,1},{1,0}});b=BigInteger.valueOf(3);}
                if(n.equals("stationary-af-trace"))a=matrix(new long[][]{{1,1},{1,0}});
            }
            if(owner==m.laurentLoops){
                if(n.equals("scalar-loop"))a=loop3();
                if(n.equals("monomial")){a=BigInteger.ONE;b=c(1,0);}
                if(n.equals("pairing-with-hardy-copies"))b=BigInteger.valueOf(2);
            }
            if(owner==m.operatorExponentials){
                if(n.equals("of")||n.equals("formal-series-coefficient"))a=matrix(new long[][]{{0,1},{1,0}});
                if(n.equals("formal-series-coefficient"))b=BigInteger.valueOf(3);
                if(n.startsWith("magnus")||n.equals("dyson-error-bound"))a=matrix(new long[][]{{1,0,0,1},{0,-1,1,0}});
                if(n.equals("magnus-term-coefficient"))b=v(2,3);
                if(n.equals("magnus-convergence-certified")||n.equals("dyson-error-bound")||n.startsWith("certified-evaluation"))b=r(1,10);
            }
            if(owner==m.kontsevichWeights){
                if(n.equals("graph-classes"))a=BigInteger.valueOf(3);
                if(n.equals("order2-matches-existing")||n.equals("star-order-3")){a=Campaign32NativeTestSupport.quadratic().element(MultivariatePolynomial.variable(3,0).multiply(MultivariatePolynomial.variable(3,1)));b=Campaign32NativeTestSupport.quadratic().element(MultivariatePolynomial.variable(3,2));}
            }
            if(owner==m.lambdaBrackets){
                if(n.equals("virasoro")||n.equals("affine-sl2"))a=r(1,2);
                if(n.equals("affine-from-lie-algebra")){a=sl2();b=q(3);}
                if(n.equals("locality")||n.equals("mode-commutator-central"))b=v(0,0);
                if(n.equals("mode-commutator-component"))b=v(0,0,0);
                if(n.equals("kac-determinant"))a=BigInteger.valueOf(3);
                if(n.equals("kac-weight"))a=v(1,2,3,4);
                if(n.equals("minimal-model-central-charge"))a=v(3,4);
                if(n.equals("simple-quotient-dimensions"))a=rv(r(1,2),r(1,16),q(4));
                if(n.equals("singular-vector-count"))a=rv(r(1,2),r(1,16),q(2));
                if(n.equals("universal-vacuum-dimensions"))a=BigInteger.valueOf(4);
                if(n.equals("verlinde-coefficient")){a=BigInteger.valueOf(3);b=v(1,1,2);}
                if(n.equals("verlinde-matches-kac-walton"))a=BigInteger.valueOf(3);
            }
            if(owner==m.ncCompletions){
                if(n.equals("complete")){a=commutatorRelation();b=v(50,12,1000);}
                if(n.equals("with-relation"))b=freeX().multiply(freeX());
                if(n.equals("with-weighted-order"))b=v(1,2,1,0);
                if(n.equals("resume"))b=v(10,14,5000);
                if(n.equals("hilbert-function"))b=BigInteger.valueOf(4);
                if(n.equals("anick-euler-check"))b=BigInteger.valueOf(5);
                if(n.equals("agrees-with-quotient-algebra"))b=new NCQuotientElement.Presentation(2,Collections.singletonList(commutatorRelation().normalForm())).generator(0);
            }
            if(owner==m.quinticGalois){
                if(n.equals("automorphism-count")||n.equals("splitting-degree-lower-bound"))a=cyclicQuintic();
                if(n.equals("frobenius-cycle-type")){a=poly(-1,-1,0,0,0,1);b=BigInteger.valueOf(7);}
            }
            run(m,owner,n,a,b);
        }
    }
    static Object sample(Class<?> k){
        if(k==Unit.class)return Unit.INSTANCE;if(k==Rational.class)return q(2);if(k==BigInteger.class)return BigInteger.ONE;
        if(k==RationalVector.class)return v(1);if(k==RationalMatrix.class)return matrix(new long[][]{{1,1}});
        if(k==RationalComplex.class)return c(1,1);
        if(k==Polynomial.class)return poly(-1,-1,0,0,0,1);
        if(k==ChartAtlas.class)return GeometryExamples.sphere(false,false);
        if(k==SuperAtlas.class)return SuperAtlas.projectiveLine11();
        if(k==JetBicomplex.class)return abelian(2);
        if(k==SpectralAnalysis.DiagonalSpec.class)return SpectralAnalysis.sphereDirac();
        if(k==ToeplitzAlgebra.Element.class)return ToeplitzAlgebra.Element.shift();
        if(k==LaurentLoop.class)return scalarLoop(new long[][]{{1,3,0},{0,1,0},{-1,0,1}});
        if(k==SymbolicOperatorExponential.class)return SymbolicOperatorExponential.of(matrix(new long[][]{{0,1},{1,0}}));
        if(k==KontsevichGraphs.WeightSystem.class)return KontsevichGraphs.WeightSystem.UNIVERSAL;
        if(k==PoissonElement.class)return KontsevichGraphs.nambu(MultivariatePolynomial.variable(3,0).multiply(MultivariatePolynomial.variable(3,1)).add(MultivariatePolynomial.variable(3,2).multiply(MultivariatePolynomial.variable(3,2)))).element(MultivariatePolynomial.variable(3,0));
        if(k==LambdaBracketAlgebra.class)return LambdaBracketAlgebra.virasoro(r(1,2));
        if(k==LieSuperElement.class)return sl2();
        if(k==NCCompletion.class)return polynomialRing();
        if(k==NCQuotientElement.class)return commutatorRelation();
        if(k==GaloisResolvents.QuinticGalois.class)return GaloisResolvents.quintic(poly(-1,-1,0,0,0,1));
        throw new AssertionError("No campaign-33 fixture for "+k);
    }
}
