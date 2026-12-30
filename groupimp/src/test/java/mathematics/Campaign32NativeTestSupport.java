package mathematics;

import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.calculus.*;
import mathematics.numbers.*;
import mathematics.foundations.Unit;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** Fixture selection for the campaign-32 builders; every call executes through AdvancedNativeTestSupport.run (actual AlgebraFlow). */
public final class Campaign32NativeTestSupport {
    private Campaign32NativeTestSupport(){}
    public static boolean owns(ConcreteAlgebra<?> a){return a instanceof SuperPolynomialAlgebra||a instanceof RootSystemAlgebra||a instanceof MatrixAlgebraAlgebra||a instanceof SemiFreeDGAAlgebra||a instanceof LieSuperalgebraAlgebra||a instanceof SuperRepresentationAlgebra||a instanceof SemiFreeDGAMorphismAlgebra||a instanceof FiniteHopfAlgebra||a instanceof NumberFieldAlgebra||a instanceof FusionCategoryAlgebra||a instanceof NCQuotientAlgebra||a instanceof PoissonAlgebra||a instanceof JordanAlgebra||a instanceof QuadraticSpaceAlgebra;}
    /** BV signature x(0,0) x*(-1,0) c(1,0) c*(-2,0), conjugate pairs (0,1),(2,3). */
    public static SuperPolynomial.Signature bv(){return new SuperPolynomial.Signature(new int[]{0,-1,1,-2},new int[]{0,0,0,0},new int[]{1,1,1,1},new int[]{1,0,3,2});}
    public static SuperPolynomial g(SuperPolynomial.Signature s,int i){return SuperPolynomial.generator(s,i);}
    public static LieSuperElement.Structure gl11(){return LieSuperElement.Structure.gl(1,1);}
    public static LieSuperElement identity11(){return new LieSuperElement(gl11(),v(1,0,0,1));}
    public static SemiFreeDGA ce11(){return gl11().chevalleyEilenberg().generator(0);}
    public static FiniteHopfElement.Presentation h4(){return FiniteHopfElement.fromSweedler();}
    public static RationalSuperMatrix odd(int r,int c){Rational[][] a={{q(0),q(0)},{q(0),q(0)}};a[r][c]=q(1);return new RationalSuperMatrix(1,new RationalMatrix(a));}
    public static RationalMatrix rMatrix(){RationalTensor t=SweedlerHopfElement.universalR();Rational[][] a=new Rational[4][4];for(int i=0;i<4;i++)for(int j=0;j<4;j++)a[i][j]=t.get(i,j);return new RationalMatrix(a);}
    public static void exerciseBuilder(ConcreteMathematics m,ConcreteAlgebra<?> owner){
        SuperPolynomial.Signature s=bv();
        for(Map.Entry<String,OperationRegistration> row:owner.operations().entrySet()){
            String n=row.getKey();OperationRegistration e=row.getValue();Object a=sample(e.first.getParamClass()),b=e.second==null?null:sample(e.second.getParamClass());
            if(owner==m.superPolynomials){
                if(n.equals("from-signature"))a=s.toMatrix();
                if(n.equals("canonical-transform"))b=g(s,1);
                if(n.equals("gauge-fix"))b=g(s,2);
                if(n.equals("linear-superchart-pullback")||n.equals("berezinian"))b=matrix(new long[][]{{2,0,0,0},{0,1,0,0},{0,0,3,0},{0,0,0,1}});
            }
            if(owner==m.semiFreeDGAs){
                if(n.equals("with-value"))b=((SemiFreeDGA)a).value();
                if(n.equals("differential-matrix")||n.equals("cohomology-dimension")||n.equals("cohomology-basis"))b=v(1,1);
                if(n.equals("primitive")){SemiFreeDGA x=ce11();a=x.generator(1).differential();}
                if(n.equals("koszul-tate")){MultivariatePolynomial x=MultivariatePolynomial.variable(2,0);a=new PolynomialMap(x,x);b=matrix(new long[][]{{1,-1}});}
                if(n.equals("from-master-action"))a=g(s,1).multiply(g(s,2));
                if(n.equals("kill-cohomology")){MultivariatePolynomial x=MultivariatePolynomial.variable(2,0);a=SemiFreeDGA.koszulTate(new PolynomialMap(x,x),null);b=v(-1,2);}
                if(n.equals("koszul-tate-automatic")){MultivariatePolynomial x=MultivariatePolynomial.variable(2,0);a=new PolynomialMap(x,x);b=v(1,2);}
                if(n.equals("to-exterior"))a=LieSuperElement.Structure.gl(2,0).chevalleyEilenberg();
            }
            if(owner==m.dgaMorphisms){if(n.equals("induced-rank"))b=v(1,1);if(n.equals("quasi-isomorphism-on-pieces"))b=v(2,2);}
            if(owner==m.lieSuperalgebras){
                if(n.equals("from-structure")){a=v(0,1,1,0);b=gl11().constants();}
                if(n.equals("gl"))a=v(1,1);
                if(n.equals("from-supermatrix-pair")){a=odd(0,1);b=odd(1,0);}
                if(n.equals("with-coordinates"))b=v(0,1,1,0);
                if(n.equals("chevalley-eilenberg-exterior"))a=new LieSuperElement(LieSuperElement.Structure.gl(2,0),v(1,0,0,1));
            }
            if(owner==m.superRepresentations){
                if(n.equals("from-tensor"))b=SuperRepresentation.definingGl(1,1).toTensor();
                if(n.equals("defining-gl"))a=v(1,1);
                if(n.equals("trivial"))b=v(0);
                if(n.equals("generated-submodule"))b=v(1,0);
                if(n.equals("quotient-by-generated-submodule")){a=SuperRepresentation.adjoint(gl11());b=v(1,0,0,1);}
                if(n.equals("weights"))b=v(0,3);
            }
            if(owner==m.finiteHopf){
                FiniteHopfElement.Presentation h=h4();
                if(n.equals("coalgebra")){a=h.comultiplicationTensor();b=h.counitVector();}
                if(n.equals("algebra")){a=h.multiplicationTensor();b=h.unitVector();}
                if(n.equals("bialgebra")){a=h.algebraPart().basis(0);b=h.coalgebraPart().basis(0);}
                if(n.equals("with-antipode")){a=h.withoutAntipode().basis(0);b=h.antipodeMatrix();}
                if(n.equals("truncated-tensor-coalgebra"))a=v(2,2);
                if(n.equals("with-coordinates"))b=v(1,0,0,0);
                if(n.equals("is-hopf-ideal")||n.equals("quotient"))b=matrix(new long[][]{{0,0},{0,0},{1,0},{0,1}});
                if(n.equals("quasitriangular"))b=rMatrix();
                if(n.equals("as-linear-map")||n.equals("is-morphism"))a=FiniteHopfElement.identityMap(h);
                if(n.equals("tensor")){a=FiniteHopfElement.fromGroup(cyclic(2)).basis(1);b=a;}
            }
            if(owner==m.fusionCategories){
                FusionCategoryElement.Structure fib=FusionCategoryElement.fibonacci();
                FusionCategoryElement ring=new FusionCategoryElement.Structure(fib.fusionRules(),null,null,null).simple(1);
                FusionCategoryElement ringK=new FusionCategoryElement.Structure(fib.fusionRules(),fib.field(),null,null).simple(1);
                FusionCategoryElement fOnly=new FusionCategoryElement.Structure(fib.fusionRules(),fib.field(),fib.fSymbols(),null).simple(1);
                if(n.equals("pointed")||n.equals("pointed-braided")){a=BigInteger.valueOf(3);b=BigInteger.ONE;}
                if(n.equals("tambara-yamagami")){a=BigInteger.valueOf(2);b=BigInteger.ONE;}
                if(n.equals("fusion-ring"))a=FusionCategoryElement.fusionToTensor(fib);
                if(n.equals("with-field"))a=ring;
                if(n.equals("with-F")){a=ringK;b=FusionCategoryElement.symbolsToTensor(fib,fib.fSymbols(),6);}
                if(n.equals("with-R")){a=fOnly;b=FusionCategoryElement.symbolsToTensor(fib,fib.rSymbols(),3);}
                if(n.equals("gauge-transform"))b=gaugeTensor(fib);
            }
            if(owner==m.ncAlgebras){
                if(n.equals("free-generator")){a=BigInteger.valueOf(2);b=BigInteger.ONE;}
                if(n.equals("to-finite-associative"))a=s3().generator(1);
            }
            if(owner==m.poissonAlgebras){
                if(n.equals("element")){a=new PolynomialMap(MultivariatePolynomial.constant(2,q(1)));b=MultivariatePolynomial.variable(2,0);}
                if(n.equals("lie-poisson")){a=so3Constants();b=MultivariatePolynomial.variable(3,2);}
                if(n.equals("with-polynomial"))b=MultivariatePolynomial.variable(3,1);
                if(n.equals("moyal")){PoissonElement.Structure c=new PoissonElement.Structure(new PolynomialMap(MultivariatePolynomial.constant(2,q(1))));a=c.element(MultivariatePolynomial.variable(2,0).multiply(MultivariatePolynomial.variable(2,0)));b=c.element(MultivariatePolynomial.variable(2,1).multiply(MultivariatePolynomial.variable(2,1)));}
                if(n.equals("associative-to-order-2-on-degree")||n.equals("casimirs")||n.equals("poisson-h1-slice"))b=BigInteger.ONE;
            }
            if(owner==m.jordanAlgebras){
                JordanElement.Structure h3=JordanElement.symmetricMatrices(3);
                if(n.equals("from-structure")){a=h3.tensor();b=v(1,0,0,0,0,0);}
                if(n.equals("special-from-associative"))a=FiniteAssociativeElement.matrixTwo().basis(1);
                if(n.equals("spin-factor")){a=matrix(new long[][]{{1,0},{0,-1}});b=v(1,2,3);}
                if(n.equals("symmetric-matrices")){a=BigInteger.valueOf(3);b=BigInteger.ZERO;}
                if(n.equals("with-coordinates"))b=v(1,0,0,1,0,1);
            }
            if(owner==m.quadraticSpaces){
                if(n.equals("vector")){a=matrix(new long[][]{{0,1},{1,0}});b=v(1,2);}
                if(n.equals("with-vector"))b=v(3,1);
                if(n.equals("hasse-invariant"))b=BigInteger.valueOf(3);
                if(n.equals("reflection-factorization")||n.equals("spinor-norm")||n.equals("isometry-versor")||n.equals("is-isometry"))b=matrix(new long[][]{{-1,-4},{0,1}});
            }
            if(owner==m.rootSystems){
                if(n.equals("cartan-type")){a=BigInteger.ZERO;b=BigInteger.valueOf(2);}
                if(n.equals("weyl-dimension")||n.equals("weyl-orbit-size")||n.equals("dominant-weights")||n.equals("dominant-multiplicities")||n.equals("character-dimension"))b=v(1,1);
                if(n.equals("tensor-highest-weights")||n.equals("tensor-multiplicities"))b=matrix(new long[][]{{1,0},{0,1}});
                if(n.equals("kostant-height-series"))b=BigInteger.valueOf(4);
            }
            if(owner==m.matrixAlgebras){
                if(n.equals("generated-by"))a=new RationalTensor(new int[]{1,2,2},q(0),q(1),q(0),q(0));
                if(n.equals("with-matrix"))b=matrix(new long[][]{{1,2},{0,1}});
                if(e.first.getParamClass()==RationalMatrix.class)a=matrix(new long[][]{{2,1},{1,2}});
                if(n.equals("jordan-block-sizes"))b=poly(-1,1);
                if(n.equals("spectral-measure")||n.equals("state-expectation")||n.equals("state-variance"))b=matrix(new long[][]{{1,0},{0,0}});
            }
            if(owner==m.numberFields){if(n.equals("with-coordinates"))b=v(1,2);
                if(n.equals("square-root-in")||n.equals("contains-square-root"))b=q(8);
                if(n.equals("is-embedding")||n.equals("embed"))b=sample(NumberFieldElement.class);}
            if(owner==m.rootSystems){
                if(n.equals("kac-coordinates"))a=v(2);
                if(n.equals("grading-by-labels"))a=v(0,1,0,0,0,0,0,0,0);
                if(n.equals("reflect-weight"))b=v(1,0,0);
                if(n.equals("dominant-conjugate"))b=v(1,-2);
                if(n.equals("weight-multiplicity"))b=matrix(new long[][]{{1,1},{0,0}});
                if(n.equals("coroot-pairing"))b=matrix(new long[][]{{1,0},{1,0}});
                if(n.equals("weight-congruence")||n.equals("irreducible-character"))b=v(1,0);
                if(n.equals("character-product"))b=matrix(new long[][]{{1,0,1},{-1,1,1},{0,-1,1},{0,0,0},{1,0,1},{-1,1,1},{0,-1,1}});
                if(n.equals("character-difference"))b=matrix(new long[][]{{1,0,1},{-1,1,1},{0,-1,1},{0,0,0},{1,0,1}});
                if(n.equals("decompose-character"))b=matrix(new long[][]{{1,0,1},{-1,1,1},{0,-1,1}});
            }
            run(m,owner,n,a,b);
        }
    }
    public static Polynomial poly(long... c){Rational[] r=new Rational[c.length];for(int i=0;i<c.length;i++)r[i]=Rational.of(c[i]);return new Polynomial(r);}
    /** Nontrivial gauge u^{tt}_1 = 2, u^{tt}_t = 1+zeta (other admissible entries 1). */
    public static RationalTensor gaugeTensor(FusionCategoryElement.Structure fib){
        Map<Long,NumberFieldElement> u=new HashMap<>(); NumberFieldElement.Field k=fib.field(); int r=fib.rank();
        for(int x=0;x<r;x++)for(int y=0;y<r;y++)for(int z=0;z<r;z++) if(fib.fusion(x,y,z)==1) u.put((long)((x*r+y)*r+z),k.constant(q(1)));
        u.put((long)((1*r+1)*r+0),k.constant(q(2))); u.put((long)((1*r+1)*r+1),k.constant(q(1)).add(k.generator()));
        return FusionCategoryElement.symbolsToTensor(fib,u,3);
    }
    public static Map<List<Integer>,Rational> nc(Object... t){ Map<List<Integer>,Rational> m=new HashMap<>(); for(int i=0;i<t.length;i+=2){ List<Integer> w=new ArrayList<>(); for(char c:((String)t[i+1]).toCharArray()) w.add(c-'0'); m.merge(w,Rational.of((Integer)t[i]),Rational::add);} return m; }
    /** Q[S3] = Q<s,t>/(s^2-1, t^2-1, sts-tst). */
    public static NCQuotientElement.Presentation s3(){ return new NCQuotientElement.Presentation(2,Arrays.asList(nc(1,"00",-1,""),nc(1,"11",-1,""),nc(1,"010",-1,"101"))); }
    public static RationalTensor so3Constants(){ Rational[] e=new Rational[27]; Arrays.fill(e,q(0)); int[][] eps={{0,1,2},{1,2,0},{2,0,1}}; for(int[] p:eps){ e[(p[2]*3+p[0])*3+p[1]]=q(1); e[(p[2]*3+p[1])*3+p[0]]=q(-1);} return new RationalTensor(new int[]{3,3,3},e); }
    /** Quadratic Poisson structure pi^{ij}=c_ij x_i x_j with c=(1,2,-3). */
    public static PoissonElement.Structure quadratic(){ MultivariatePolynomial x=MultivariatePolynomial.variable(3,0),y=MultivariatePolynomial.variable(3,1),z=MultivariatePolynomial.variable(3,2); return new PoissonElement.Structure(new PolynomialMap(x.multiply(y),x.multiply(z).scale(q(2)),y.multiply(z).scale(q(-3)))); }
    static Object sample(Class<?> c){
        if(c==Unit.class)return Unit.INSTANCE;if(c==Rational.class)return q(2);if(c==BigInteger.class)return BigInteger.ZERO;
        if(c==RationalVector.class)return v(1);if(c==RationalMatrix.class)return matrix(new long[][]{{1,1}});
        if(c==RationalTensor.class)return gl11().constants();
        if(c==SuperPolynomial.class)return g(bv(),0);
        if(c==SemiFreeDGA.class)return ce11();
        if(c==SemiFreeDGAMorphism.class)return SemiFreeDGAMorphism.identity(ce11().presentation());
        if(c==LieSuperElement.class)return identity11();
        if(c==SuperRepresentation.class)return SuperRepresentation.definingGl(1,1);
        if(c==FiniteHopfElement.class)return h4().basis(2);
        if(c==PolynomialMap.class)return new PolynomialMap(MultivariatePolynomial.variable(2,1));
        if(c==FiniteGroupHopf.class)return cyclic(2);
        if(c==SweedlerHopfElement.class)return SweedlerHopfElement.basis(2);
        if(c==Polynomial.class)return poly(-3,0,1);
        if(c==QuadraticSpaceElement.class)return new QuadraticSpaceElement(new QuadraticSpaceElement.Space(matrix(new long[][]{{1,2},{2,-3}})),v(1,1));
        if(c==JordanElement.class)return JordanElement.symmetricMatrices(3).basis(0);
        if(c==FiniteAssociativeElement.class)return FiniteAssociativeElement.matrixTwo().basis(1);
        if(c==PoissonElement.class)return quadratic().element(MultivariatePolynomial.variable(3,0).multiply(MultivariatePolynomial.variable(3,1)));
        if(c==MultivariatePolynomial.class)return MultivariatePolynomial.variable(2,0);
        if(c==NCQuotientElement.class)return NCQuotientElement.free(2).generator(0);
        if(c==FusionCategoryElement.class)return FusionCategoryElement.fibonacci().simple(1);
        if(c==NumberFieldElement.class)return new NumberFieldElement.Field(poly(-2,0,1)).generator();
        if(c==RationalSuperMatrix.class)return odd(0,1);
        if(c==RationalClifford.class)return RationalClifford.basis(v(1,-1),1);
        if(c==RootSystem.class)return new RootSystem("A",2);
        if(c==MatrixAlgebraElement.class)return MatrixAlgebraElement.unit(new MatrixAlgebraStructure(Arrays.asList(matrix(new long[][]{{0,1},{0,0}}))));
        if(c==ExteriorDifferentialElement.class)return LieSuperElement.Structure.gl(2,0).chevalleyEilenberg().toExterior();
        throw new AssertionError("No campaign-32 fixture for "+c);
    }
}
