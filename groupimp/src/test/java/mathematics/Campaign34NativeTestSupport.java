package mathematics;

import algebra.concrete.*;
import mathematics.geometry.LocalBRSTCohomology;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.representation.*;
import mathematics.topology.TwistedKahlerDirac;
import mathematics.foundations.Unit;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** Fixture selection for the campaign-34 builders; every operation executes through AdvancedNativeTestSupport.run (actual AlgebraFlow). */
public final class Campaign34NativeTestSupport {
    private Campaign34NativeTestSupport(){}
    public static boolean owns(ConcreteAlgebra<?> a){return a instanceof NonAssociativeStructureAlgebra||a instanceof NonAssociativeBimoduleAlgebra||a instanceof MatrixLieRepresentationAlgebra||a instanceof CliffordSpinorModuleAlgebra||a instanceof FiniteDiracModuliAlgebra||a instanceof LocalBRSTCohomologyAlgebra||a instanceof TwistedKahlerDiracAlgebra||a instanceof FiniteTensorInvariantAlgebra;}
    static BigInteger n(long k){return BigInteger.valueOf(k);}
    /** so(3) generators L_x, L_y, L_z (skew for the identity metric). */
    public static List<RationalMatrix> so3(){return Arrays.asList(matrix(new long[][]{{0,0,0},{0,0,-1},{0,1,0}}),matrix(new long[][]{{0,0,1},{0,0,0},{-1,0,0}}),matrix(new long[][]{{0,-1,0},{1,0,0},{0,0,0}}));}
    public static MatrixLieAlgebra so3Lie(){return MatrixLieAlgebra.closure("so3",so3(),RationalMatrix.identity(3));}
    public static RationalMatrix stack(List<RationalMatrix> b){List<Rational[]> r=new ArrayList<>();for(RationalMatrix x:b)for(int i=0;i<x.rows();i++){Rational[] row=new Rational[x.columns()];for(int j=0;j<row.length;j++)row[j]=x.get(i,j);r.add(row);}return new RationalMatrix(r.toArray(new Rational[0][]));}
    public static RationalMatrix unitRows(int n,int... idx){Rational[][] r=new Rational[idx.length][n];for(int i=0;i<idx.length;i++){Arrays.fill(r[i],Rational.ZERO);r[i][idx[i]]=Rational.ONE;}return new RationalMatrix(r);}
    /** Q x Q (two orthogonal idempotents): has the proper ideal spanned by e_1. */
    public static SparseAlgebra productQQ(){Rational[][][] c=new Rational[2][2][2];for(Rational[][] x:c)for(Rational[] y:x)Arrays.fill(y,Rational.ZERO);c[0][0][0]=Rational.ONE;c[1][1][1]=Rational.ONE;return new SparseAlgebra("QxQ",c);}
    public static NonAssociativeBimodule regularH(){return NonAssociativeBimodule.regular(SparseAlgebra.quaternions());}
    /** A = C acting on C^2 by scalars: algebra stack [I | 0]; J = K (U = I). */
    public static RationalMatrix toyAlgebra(){return matrix(new long[][]{{1,0,0,0},{0,1,0,0}});}
    public static RationalMatrix toyU(){return matrix(new long[][]{{1,0,0,0},{0,1,0,0}});}
    public static RationalMatrix toyUGamma(){return matrix(new long[][]{{1,0,0,0},{0,1,0,0},{1,0,0,0},{0,-1,0,0}});}
    public static FiniteDiracModuli toyDirac(){return FiniteDiracModuli.solve(Collections.singletonList(ComplexRationalMatrix.identity(2)),ComplexRationalMatrix.identity(2),null,1);}
    public static FiniteDiracModuli toyGraded(){RationalMatrix g=matrix(new long[][]{{1,0},{0,-1}});return FiniteDiracModuli.solve(Collections.singletonList(ComplexRationalMatrix.identity(2)),ComplexRationalMatrix.identity(2),ComplexRationalMatrix.real(g),1);}
    public static List<RationalMatrix> d2(){return Arrays.asList(matrix(new long[][]{{1,0,0},{0,-1,0},{0,0,-1}}),matrix(new long[][]{{-1,0,0},{0,1,0},{0,0,-1}}));}
    static Object sample(Class<?> k){
        if(k==Unit.class)return Unit.INSTANCE;if(k==Rational.class)return q(2);if(k==BigInteger.class)return BigInteger.ONE;
        if(k==RationalVector.class)return v(1);if(k==RationalMatrix.class)return matrix(new long[][]{{1,1}});
        if(k==SparseAlgebra.class)return SparseAlgebra.octonions();
        if(k==NonAssociativeBimodule.class)return regularH();
        if(k==MatrixLieAlgebra.class)return so3Lie();
        if(k==CliffordMinimalIdeal.class)return CliffordMinimalIdeal.compute(0,2);
        if(k==FiniteDiracModuli.class)return toyDirac();
        if(k==LocalBRSTCohomology.class)return new LocalBRSTCohomology(2,LocalBRSTCohomology.abelian(1),2);
        if(k==TwistedKahlerDirac.class)return new TwistedKahlerDirac(TwistedKahlerDirac.circle(),null,null);
        if(k==FiniteMatrixGroup.class)return FiniteMatrixGroup.orthorhombicD2h();
        throw new AssertionError("No campaign-34 fixture for "+k);
    }
    public static void exerciseBuilder(ConcreteMathematics m,ConcreteAlgebra<?> owner){
        for(Map.Entry<String,OperationRegistration> row:owner.operations().entrySet()){
            String n=row.getKey();OperationRegistration e=row.getValue();Object a=sample(e.first.getParamClass()),b=e.second==null?null:sample(e.second.getParamClass());
            if(owner==m.naAlgebras){
                if(n.equals("symmetric-matrix-jordan"))a=n(3);
                if(n.equals("from-structure-matrix"))a=structureOf(SparseAlgebra.quaternions());
                if(n.equals("product"))b=unitRows(8,1,2);
                if(n.equals("associator"))b=unitRows(8,1,2,4);
                if(n.equals("first-violation"))b=n(0);
                if(n.equals("nucleus-basis"))b=n(3);
                if(n.equals("is-derivation")||n.equals("is-automorphism"))b=RationalMatrix.identity(8);
                if(n.equals("ideal-generated-dimension")||n.equals("subalgebra-generated-dimension"))b=unitRows(8,1);
                if(n.equals("quotient")){a=productQQ();b=unitRows(2,1);}
                if(n.equals("tensor")){a=SparseAlgebra.quaternions();b=SparseAlgebra.gaussian();}
                if(n.equals("multiplication-algebra-dimension"))b=n(100);
            }
            if(owner==m.naBimodules){
                NonAssociativeBimodule h=regularH();
                if(n.equals("from-actions")){a=SparseAlgebra.quaternions();List<RationalMatrix> all=new ArrayList<>(h.leftActions());all.addAll(h.rightActions());b=stack(all);}
                if(n.equals("lie-module")){a=so3Lie().asAlgebra();b=stack(so3Lie().basis());}
                if(n.equals("is-bimodule-for"))b=n(0);
                if(n.equals("module-law-violation")){a=NonAssociativeBimodule.regular(SparseAlgebra.octonions());b=n(0);}
                if(n.equals("submodule-generated-dimension"))b=unitRows(4,0);
                if(n.equals("restrict")||n.equals("quotient")){a=h.directSum(h);b=unitRows(8,0,1,2,3);}
                if(n.equals("twist"))b=matrix(new long[][]{{1,0,0,0},{0,0,0,1},{0,1,0,0},{0,0,1,0}});
                if(n.equals("reducibility-witness"))a=h.directSum(h);
            }
            if(owner==m.matrixLie){
                if(n.equals("graded-constituents"))a=v(0,0,0,0,0,0,0,0,1);
                if(n.equals("closure"))a=stack(so3().subList(0,2));
                if(n.equals("closure-with-metric")){a=stack(so3().subList(0,2));b=RationalMatrix.identity(3);}
                if(n.equals("casimir-spectrum"))b=n(0);
                if(n.equals("stabilizer"))b=matrix(new long[][]{{1,0,0}});
                if(n.equals("is-representation")||n.equals("intertwiner-dimension")||n.equals("intertwiner-basis")||n.equals("equivalence-certificate")||n.equals("polynomial-covariants-dimension"))b=stack(so3());
                if(n.equals("is-invariant-subspace")||n.equals("restrict-to-subspace"))b=RationalMatrix.identity(3);
                if(n.equals("polynomial-invariants"))b=n(2);
                if(n.equals("invariant-hilbert-function"))b=n(4);
                if(n.equals("invariant-product-closure"))b=v(2,2);
                if(n.equals("stabilizer-at-point"))b=v(1,0,0);
                if(n.equals("graded-complex-cohomology")){a=matrix(new long[][]{{0,0},{1,0}});b=v(0,1,1);}
                if(n.equals("anticommutation-defects"))a=matrix(new long[][]{{0},{0}});
            }
            if(owner==m.cliffordIdeals){
                if(n.equals("commuting-blades"))a=CliffordMinimalIdeal.compute(1,1);
                if(n.equals("h-iso-test")||n.equals("ec-splitting"))a=matrix(new long[][]{{1,0,0,0,0,0,0,0,0,0}});
            }
            if(owner==m.diracModuli){
                if(n.equals("solve-odd-plus")||n.equals("solve-odd-minus")){a=toyAlgebra();b=toyU();}
                if(n.equals("solve-graded-plus")||n.equals("solve-graded-minus")){a=toyAlgebra();b=toyUGamma();}
                if(n.equals("epsilon-double-prime"))a=toyGraded();
                if(n.equals("basis-element"))b=n(0);
                if(n.equals("derived-carrier-constraints")||n.equals("jgammad-constructor-input"))a=new RationalVector(new Rational[0]);
            }
            if(owner==m.localBRST){
                if(n.equals("anomaly-descent"))a=v(0,0,0,0,0,0,0,0,1);
                if(n.equals("abelian")){a=n(2);b=v(1,2);}
                if(n.equals("su2")){a=n(2);b=n(2);}
                if(n.equals("from-lie-algebra")){a=so3Lie();b=v(2,2);}
                if(n.startsWith("relative-cohomology"))b=v(1,2,0);
                if(n.equals("absolute-cohomology"))b=v(0,0,0);
                if(n.startsWith("abelian-anomaly"))b=n(0);
                if(n.equals("symmetrized-cubic-trace"))a=stack(so3());
                if(n.equals("bv-from-lie-algebra")){a=so3Lie();b=v(2,4);}
                if(n.equals("bv-su2")){a=n(2);b=n(4);}
                if(n.startsWith("bv-differential")||n.startsWith("bv-classical")||n.startsWith("bv-generates"))a=new LocalBRSTCohomology(2,LocalBRSTCohomology.abelian(1),4,new Rational[][]{{Rational.ONE}});
                if(n.equals("relative-representatives-summary"))b=v(1,2,0);
            }
            if(owner==m.kahlerDirac){
                if(n.equals("from-facets"))a=matrix(new long[][]{{0,1},{1,2},{0,2}});
                if(n.equals("with-edge-signs"))b=matrix(new long[][]{{0,2,-1}});
                if(n.equals("twist-by-h1-basis")||n.equals("coboundary"))b=n(0);
            }
            if(owner==m.tensorInvariants){
                if(n.equals("from-generators"))a=stack(d2());
                if(n.equals("symmetric-invariant-basis"))b=n(2);
                if(n.equals("exterior-invariant-basis")){a=new FiniteMatrixGroup(d2());b=n(3);}
                if(n.equals("stabilizer-order"))b=matrix(new long[][]{{1,0,0}});
                if(n.equals("preserves-octonion-three-form"))a=new FiniteMatrixGroup(Collections.singletonList(RationalMatrix.identity(7)));
            }
            run(m,owner,n,a,b);
        }
    }
    public static RationalMatrix structureOf(SparseAlgebra a){int d=a.dimension();Rational[][] r=new Rational[d*d][d];for(int i=0;i<d;i++)for(int j=0;j<d;j++)for(int k=0;k<d;k++)r[i*d+j][k]=a.coefficient(i,j,k);return new RationalMatrix(r);}
}
