package mathematics;

import algebra.concrete.*;
import mathematics.analytic.NumberFieldMatrix;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.NumberFieldElement;
import mathematics.foundations.Unit;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** Fixture selection for the Session 58 builder NumberFieldMatrix(K); every operation executes through AdvancedNativeTestSupport.run (actual AlgebraFlow). */
public final class Session58NativeTestSupport {
    private Session58NativeTestSupport(){}
    public static boolean owns(ConcreteAlgebra<?> a){return a instanceof NumberFieldMatrixAlgebra;}
    public static NumberFieldElement.Field k(){return new NumberFieldElement.Field(Campaign32NativeTestSupport.poly(-2,0,1));}
    public static NumberFieldElement s2(){return k().generator();}
    public static NumberFieldMatrix nf(long[][] a){return NumberFieldMatrix.of(k(),matrix(a));}
    /** [[1, sqrt2], [0, 1]] over Q(sqrt 2). */
    public static NumberFieldMatrix sample(){NumberFieldElement.Field k=k();NumberFieldElement o=k.constant(Rational.ONE),z=k.constant(Rational.ZERO);return new NumberFieldMatrix(k,new NumberFieldElement[][]{{o,k.generator()},{z,o}});}
    static NumberFieldMatrix stack(long[][]... b){List<NumberFieldMatrix> l=new ArrayList<>();for(long[][] x:b)l.add(nf(x));return NumberFieldMatrix.stack(l);}
    static final long[][] SX={{0,1},{1,0}},SZ={{1,0},{0,-1}},ID={{1,0},{0,1}};
    static Object sample(Class<?> c){
        if(c==Unit.class)return Unit.INSTANCE;if(c==Rational.class)return q(2);if(c==BigInteger.class)return BigInteger.ZERO;
        if(c==RationalVector.class)return v(0,0);if(c==RationalMatrix.class)return matrix(new long[][]{{1,1}});
        if(c==NumberFieldElement.class)return s2();if(c==NumberFieldMatrix.class)return sample();
        throw new AssertionError("No session-58 fixture for "+c);
    }
    public static void exerciseBuilder(ConcreteMathematics m,ConcreteAlgebra<?> owner){
        for(Map.Entry<String,OperationRegistration> row:owner.operations().entrySet()){
            String n=row.getKey();OperationRegistration e=row.getValue();Object a=sample(e.first.getParamClass()),b=e.second==null?null:sample(e.second.getParamClass());
            if(n.equals("power"))b=BigInteger.valueOf(2);
            if(n.equals("to-rational"))a=nf(ID);
            if(n.equals("galois-conjugate"))b=s2().negate();
            if(n.equals("clifford-certificate")){a=nf(SX);b=matrix(new long[][]{{1}});}
            if(n.equals("even-spectral-triple-certificate"))a=stack(SX,SZ,ID,ID);
            if(n.equals("odd-spectral-triple-certificate"))a=stack(SX,ID,ID);
            if(n.equals("twisted-spectral-triple-certificate"))a=stack(SX,SZ,ID,ID);
            if(n.equals("real-structure-certificate")||n.equals("antilinear-real-structure-scan"))a=stack(ID,SX,SZ,ID,ID);
            if(n.startsWith("semilinear")||n.equals("galois-restriction"))b=s2().negate();
            if(n.equals("semilinear-compose"))a=stack(SX,SZ);
            if(n.equals("semilinear-intertwiner-dimension"))a=stack(SX,SX);
            run(m,owner,n,a,b);
        }
    }
}
