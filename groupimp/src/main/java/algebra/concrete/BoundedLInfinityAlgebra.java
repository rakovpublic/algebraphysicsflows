package algebra.concrete;
import mathematics.structures.*;
import java.math.BigInteger;

public final class BoundedLInfinityAlgebra extends ConcreteAlgebra<BoundedLInfinity>{
    public BoundedLInfinityAlgebra(ConcreteMathematics m){
        super(carrier("BoundedLInfinity(Q)",BoundedLInfinity.class,"Suspended symmetric higher brackets with complete bounded shuffle checks",a->true),m.unit);
        unary("from-A-infinity",m.higher.algebra(),algebra(),true,BoundedLInfinity::fromAInfinity);
        unary("verify-identities",algebra(),m.booleans.algebra(),false,BoundedLInfinity::verify);
        unary("dimension",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.dimension()));
        unary("maximum-arity",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.maximumArity()));
        unaryFlat("operation-tensors",algebra(),m.tensors.algebra(),false,BoundedLInfinity::operations);
        binary("maurer-cartan-residual",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,BoundedLInfinity::maurerCartanResidual);
        binary("twist",algebra(),m.finiteVectors.algebra(),algebra(),true,BoundedLInfinity::twist);
        binary("strict-endomorphism",algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,BoundedLInfinity::strictEndomorphism);
        binary("unary-action",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(a,w)->a.evaluate(1,java.util.Collections.singletonList(w)));
        law("l_k:S^k W->W has degree one, dim<=4,K<=3. Graded symmetry checked at construction; all unshuffle Jacobi components through 2K-1 checked by verify-identities.");
        law("MC=sum l_k(w^k)/k! at suspended degree zero. Twisting requires verified identities and MC=0 and computes every surviving l_n^w. A-infinity symmetrization uses actual Koszul permutation signs.");
    }
}
