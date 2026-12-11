package algebra.concrete;
import mathematics.structures.QuantumSl2Module;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class QuantumSl2Algebra extends ConcreteAlgebra<QuantumSl2Module>{
    public QuantumSl2Algebra(ConcreteMathematics m){
        super(carrier("UqSl2Module(Q,v)",QuantumSl2Module.class,"Exact generic-parameter highest-weight quantum sl2 modules",a->true),m.unit);
        closed("add",true,QuantumSl2Module::add);binary("scale",algebra(),m.rationals.algebra(),algebra(),false,QuantumSl2Module::scale);
        binary("from-parameter-coordinates",m.rationals.algebra(),m.finiteVectors.algebra(),algebra(),true,(v,c)->{if(c.dimension()<2)throw MathFailure.invalid("Expected [highest-weight,coordinates...]");int n=index(c.get(0));if(c.dimension()!=n+2)throw MathFailure.invalid("Highest-weight coordinate payload has wrong length");Rational[] out=new Rational[n+1];for(int i=0;i<=n;i++)out[i]=c.get(i+1);return new QuantumSl2Module(v,n,new RationalVector(out));});
        binary("with-coordinates",algebra(),m.finiteVectors.algebra(),algebra(),true,QuantumSl2Module::withCoordinates);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,QuantumSl2Module::coordinates);unary("deformation-v",algebra(),m.rationals.algebra(),false,QuantumSl2Module::parameter);unary("q",algebra(),m.rationals.algebra(),false,QuantumSl2Module::q);unary("highest-weight",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.highestWeight()));
        for(char generator:new char[]{'E','F','K'}){final char g=generator;unary("generator-"+g,algebra(),m.rectangularMatrices.algebra(),false,a->a.generator(g));unary(g+"-action",algebra(),algebra(),false,a->a.act(g));binary("tensor-"+g,algebra(),algebra(),m.rectangularMatrices.algebra(),true,(a,b)->a.tensorGenerator(b,g));}
        unary("verify-relations",algebra(),m.booleans.algebra(),false,QuantumSl2Module::verifyRelations);
        binary("symmetric-q-integer",algebra(),m.integers.algebra(),m.rationals.algebra(),true,(a,k)->{if(k.abs().compareTo(BigInteger.valueOf(32))>0)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Symmetric q-integer index limit 32");return a.qInteger(k.intValueExact());});
        binary("R-matrix",algebra(),algebra(),m.rectangularMatrices.algebra(),true,QuantumSl2Module::rMatrix);binary("braiding-matrix",algebra(),algebra(),m.rectangularMatrices.algebra(),true,QuantumSl2Module::braiding);binary("verify-R",algebra(),algebra(),m.booleans.algebra(),true,QuantumSl2Module::verifyR);
        binary("Clebsch-matrix",algebra(),algebra(),m.rectangularMatrices.algebra(),true,QuantumSl2Module::clebsch);binary("verify-Clebsch",algebra(),algebra(),m.booleans.algebra(),true,QuantumSl2Module::verifyClebsch);binary("fusion-highest-weights",algebra(),algebra(),m.finiteVectors.algebra(),true,QuantumSl2Module::fusionWeights);
        unary("quantum-dimension",algebra(),m.rationals.algebra(),false,QuantumSl2Module::quantumDimension);unary("ribbon-twist",algebra(),m.rationals.algebra(),false,QuantumSl2Module::twist);binary("quantum-trace",algebra(),m.rectangularMatrices.algebra(),m.rationals.algebra(),true,QuantumSl2Module::quantumTrace);binary("verify-ribbon-balancing",algebra(),algebra(),m.booleans.algebra(),true,QuantumSl2Module::verifyRibbonBalancing);
        binary("verify-Yang-Baxter",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,(a,c)->{if(c.dimension()!=2)throw MathFailure.invalid("Two auxiliary highest weights required");return a.verifyYangBaxter(index(c.get(0)),index(c.get(1)));});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,QuantumSl2Module::equals);
        law("Type-1 U_q(sl2) highest-weight modules, q=v^2 with rational v!=0,+/-1; highest weight n<=6. K v_i=q^(n-2i)v_i, E v_i=[n-i+1]v_(i-1), F v_i=[i+1]v_(i+1). No general quantum-group/PBW presentation or root-of-unity category.");
        law("Coproduct E->E tensor K+1 tensor E, F->F tensor1+K^-1 tensor F. Finite universal R evaluation q^(H tensor H/2) sum q^(r(r-1)/2)(q-q^-1)^r/[r]! E^r tensor F^r. Pair total highest weight<=6 (tensor dimension<=16), triple total<=6 (dimension<=27).");
        law("Actual highest-weight nullspaces and divided F descendants supply Clebsch intertwiners and generic-q fusion. Quantum dimension Tr(K)=[n+1]_q, twist=v^(n(n+2)); balancing checked against actual monodromy and Clebsch bases. Not general Lie type, all arities, arbitrary parameter fields or tensor-category classification.");
    }
    private static int index(Rational r){if(!r.denominator().equals(BigInteger.ONE)||r.numerator().signum()<0||r.numerator().compareTo(BigInteger.valueOf(6))>0)throw MathFailure.invalid("Integral highest weight 0..6 required");return r.numerator().intValueExact();}
}
