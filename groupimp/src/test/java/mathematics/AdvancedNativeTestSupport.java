package mathematics;
import algebra.IAlgebraItem;
import algebra.concrete.*;
import algebraflow.IAlgebraFlow;
import algebraflow.imp.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.calculus.*;
import mathematics.structures.*;
import operations.simple.*;
import operations.flat.*;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;

/** Test-only native-flow dispatcher; production execution remains the existing AlgebraFlow. */
public final class AdvancedNativeTestSupport {
    private AdvancedNativeTestSupport() {}
    public static Rational q(long n) { return Rational.of(n); }
    public static RationalVector v(long... a) { Rational[] c=new Rational[a.length]; for(int i=0;i<a.length;i++) c[i]=q(a[i]); return new RationalVector(c); }
    public static RationalMatrix matrix(long[][] a) { Rational[][] c=new Rational[a.length][]; for(int i=0;i<a.length;i++) { c[i]=new Rational[a[i].length]; for(int j=0;j<a[i].length;j++) c[i][j]=q(a[i][j]); } return new RationalMatrix(c); }
    public static RationalTensor ones(int... shape) { int n=1; for(int d:shape) n*=d; Rational[] c=new Rational[n]; Arrays.fill(c,Rational.ONE); return new RationalTensor(shape,c); }
    public static boolean owns(ConcreteAlgebra<?> a) { return Session58NativeTestSupport.owns(a)||ContinuationNativeTestSupport.owns(a)||Campaign32NativeTestSupport.owns(a)||Campaign33NativeTestSupport.owns(a)||Campaign34NativeTestSupport.owns(a)||a instanceof RationalCliffordAlgebra||a instanceof FiniteGroupHopfAlgebra||a instanceof ExteriorDifferentialAlgebra||a instanceof RationalOperatorAlgebra||a instanceof TruncatedMoyalAlgebra||a instanceof RationalQuadraticField||a instanceof FiniteHochschildAlgebra||a instanceof PolynomialBVAlgebra||a instanceof PointedBraidedAlgebra||a instanceof BoundedAInfinityAlgebra||a instanceof TruncatedHeisenbergAlgebra||a instanceof RationalSuperMatrixAlgebra; }
    @SuppressWarnings({"rawtypes","unchecked"})
    public static Object run(ConcreteMathematics m,ConcreteAlgebra<?> owner,String name,Object first,Object second) {
        OperationRegistration e=owner.operations().get(name); assertNotNull(name,e);
        IAlgebraFlow f=new AlgebraFlow(new ListAlgebraInput(e.first,Collections.singletonList(first)),m,e.first.getAlgebraName());
        Object op=e.operation; String alias=e.alias;
        if(op instanceof IOneOperandOperation) f=f.performOneOperandOperation(alias);
        else if(op instanceof ITransferOperation) f=f.performAlgebraTransfer(alias);
        else if(op instanceof IOneOperandFlatOperation) f=f.performOneOperandFlatOperation(alias);
        else if(op instanceof ITransferFlatOperation) f=f.performFlatAlgebraTransfer(alias);
        else if(op instanceof IOperation) f=f.performOperation(alias,second);
        else if(op instanceof ICustomResultOperation) f=f.performCustomResultOperation(alias,second);
        else if(op instanceof ICustomMemberOperation) f=f.performCustomMemberOperation(alias,second);
        else if(op instanceof ILeftProjectionOperation) f=f.performLeftProjectionOperation(alias,second);
        else if(op instanceof IUnsafeOperation) f=f.performAlgebraUnsafe(alias,second);
        else if(op instanceof IFlatOperation) f=f.performFlatOperation(alias,second);
        else if(op instanceof ICustomResultFlatOperation) f=f.performFlatCustomResultOperation(alias,second);
        else if(op instanceof ICustomMemberFlatOperation) f=f.performFlatCustomMemberOperation(alias,second);
        else if(op instanceof ILeftProjectionFlatOperation) f=f.performLeftProjectionFlatOperation(alias,second);
        else f=f.performFlatAlgebraUnsafe(alias,second);
        List<IAlgebraItem> items=f.collectAlgebraItems(); List<Object> values=new ArrayList<>();
        for(IAlgebraItem item:items) { assertSame(e.id,e.result,item.getAlgebra()); Object value=item.getResult(); assertNotNull(value); assertTrue(((algebra.imp.Algebra)e.result).validate(value)); values.add(value); }
        if(e.flat) return values;
        assertEquals(e.id,1,values.size()); return values.get(0);
    }
    public static FiniteGroupHopf cyclic(int n) {
        int[][] table=new int[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) table[i][j]=(i+j)%n;
        Rational[] a=new Rational[n]; Arrays.fill(a,Rational.ZERO); a[0]=Rational.ONE; return new FiniteGroupHopf(table,false,new RationalVector(a));
    }
    public static void exerciseBuilder(ConcreteMathematics m,ConcreteAlgebra<?> owner) {
        if(Session58NativeTestSupport.owns(owner)) { Session58NativeTestSupport.exerciseBuilder(m,owner); return; }
        if(ContinuationNativeTestSupport.owns(owner)) { ContinuationNativeTestSupport.exerciseBuilder(m,owner); return; }
        if(Campaign32NativeTestSupport.owns(owner)) { Campaign32NativeTestSupport.exerciseBuilder(m,owner); return; }
        if(Campaign33NativeTestSupport.owns(owner)) { Campaign33NativeTestSupport.exerciseBuilder(m,owner); return; }
        if(Campaign34NativeTestSupport.owns(owner)) { Campaign34NativeTestSupport.exerciseBuilder(m,owner); return; }
        RationalExterior ext=RationalExterior.fromVector(v(1,0)); RationalClifford cl=new RationalClifford(v(1,-1),ext);
        ExteriorDifferentialElement dga=new ExteriorDifferentialElement(Arrays.asList(RationalExterior.zero(2),RationalExterior.zero(2)),ext);
        RationalOperator op=new RationalOperator(matrix(new long[][]{{1,0},{0,0}}));
        MultivariatePolynomial polynomial=MultivariatePolynomial.variable(2,0);
        BoundedAInfinity higher=new BoundedAInfinity(new int[]{-1},Arrays.asList(new RationalTensor(new int[]{1,1},q(0)),ones(1,1,1)));
        for(Map.Entry<String,OperationRegistration> row:owner.operations().entrySet()) {
            String name=row.getKey(); OperationRegistration e=row.getValue();
            Object a=sample(e.first.getParamClass(),ext,cl,dga,op,polynomial,higher);
            Object b=e.second==null?null:sample(e.second.getParamClass(),ext,cl,dga,op,polynomial,higher);
            if(owner==m.clifford&&name.equals("from-coordinates")) a=v(1,-1);
            if(owner==m.groupHopf&&name.equals("from-group-table")) { a=matrix(new long[][]{{0,1},{1,0}}); b=v(1,0); }
            if(owner==m.exteriorDGA&&name.equals("from-differential")) { a=matrix(new long[][]{{0,0,0,0},{0,0,0,0}}); b=ext; }
            if(owner==m.braided&&name.equals("from-associator-braiding")) { a=ones(2,2,2); b=matrix(new long[][]{{1,1},{1,-1}}); }
            if(owner==m.braided&&name.equals("fusion")) b=v(1,1);
            if(owner==m.braided&&name.equals("fusion-multiplicity")) b=v(1,1,0);
            if(owner==m.braided&&name.equals("with-ribbon-twist")) b=v(1,-1);
            if(owner==m.braided&&name.equals("braiding-scalar")) b=v(1,1);
            if(owner==m.higher&&name.equals("from-binary")) { a=v(-1); b=ones(1,1,1); }
            if(owner==m.higher&&(name.equals("maurer-cartan-residual")||name.equals("twist")||name.equals("unary-action"))) b=v(0);
            if(owner==m.higher&&name.equals("strict-endomorphism")) b=RationalMatrix.identity(1);
            if(owner==m.operators&&name.equals("real-J-first-order")) b=new RationalOperator(RationalMatrix.identity(2));
            if(owner==m.quadraticFields&&name.equals("from-radicand-coordinates")) { a=BigInteger.valueOf(2); b=v(1,1); }
            if(owner==m.quadraticFields&&name.equals("to-rational")) a=new RationalQuadratic(2,q(3),q(0));
            if(owner==m.hochschild&&name.equals("boundary")) a=new FiniteHochschildChain(cyclic(2),1,v(1,1));
            if(owner==m.heisenberg&&name.equals("vacuum-at-cutoff")) a=BigInteger.valueOf(4);
            run(m,owner,name,a,b);
        }
    }
    private static Object sample(Class<?> c,RationalExterior ext,RationalClifford cl,ExteriorDifferentialElement dga,RationalOperator op,MultivariatePolynomial p,BoundedAInfinity higher) {
        if(c==RationalClifford.class) return cl;
        if(c==RationalExterior.class) return ext;
        if(c==RationalVector.class) return v(1,0);
        if(c==RationalMatrix.class) return RationalMatrix.identity(2);
        if(c==RationalTensor.class) return ones(1,1,1);
        if(c==Rational.class) return q(2);
        if(c==BigInteger.class) return BigInteger.ZERO;
        if(c==FiniteGroupHopf.class) return cyclic(2);
        if(c==ExteriorDifferentialElement.class) return dga;
        if(c==RationalOperator.class) return op;
        if(c==FiniteRealSpectralTriple.class) return FiniteRealSpectralTriple.twoPoint(q(2));
        if(c==MultivariatePolynomial.class) return p;
        if(c==PolynomialMap.class) return new PolynomialMap(MultivariatePolynomial.variable(2,0),MultivariatePolynomial.variable(2,1));
        if(c==BoundedVertexMode.class) return new BoundedVertexMode(TruncatedHeisenbergState.vacuum(4),BigInteger.valueOf(-1));
        if(c==PointedRibbonData.class) return PointedRibbonData.canonical(new PointedBraidedCategory(ones(2,2,2),matrix(new long[][]{{1,1},{1,-1}})));
        if(c==Polynomial.class) return new Polynomial(q(0),q(1));
        if(c==TruncatedMoyal.class) return TruncatedMoyal.constant(p,2);
        if(c==RationalQuadratic.class) return new RationalQuadratic(2,q(1),q(1));
        if(c==FiniteHochschildChain.class) return new FiniteHochschildChain(cyclic(2),0,v(1,1));
        if(c==PolynomialDifferentialForm.class) return PolynomialDifferentialForm.scalar(p);
        if(c==PolynomialBV.class) return new PolynomialBV(PolynomialDifferentialForm.scalar(p));
        if(c==PointedBraidedCategory.class) return new PointedBraidedCategory(ones(2,2,2),matrix(new long[][]{{1,1},{1,-1}}));
        if(c==BoundedAInfinity.class) return higher;
        if(c==TruncatedHeisenbergState.class) return TruncatedHeisenbergState.vacuum(4);
        if(c==RationalSuperMatrix.class) return new RationalSuperMatrix(1,RationalMatrix.identity(2));
        throw new AssertionError("No sample for "+c);
    }
}
