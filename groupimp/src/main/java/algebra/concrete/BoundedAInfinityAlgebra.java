package algebra.concrete;
import mathematics.structures.BoundedAInfinity;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;

public final class BoundedAInfinityAlgebra extends ConcreteAlgebra<BoundedAInfinity> {
    public BoundedAInfinityAlgebra(ConcreteMathematics m) {
        super(carrier("BoundedAInfinity(Q)",BoundedAInfinity.class,"Suspended bounded A-infinity candidates with executable Stasheff checks",a->true),m.unit);
        unary("verify-identities",algebra(),m.booleans.algebra(),false,BoundedAInfinity::verify);
        unary("maximum-arity",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.maximumArity()));
        unary("dimension",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.dimension()));
        unaryFlat("operation-tensors",algebra(),m.tensors.algebra(),false,BoundedAInfinity::operations);
        binary("maurer-cartan-residual",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,BoundedAInfinity::maurerCartanResidual);
        binary("strict-endomorphism",algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,BoundedAInfinity::strictEndomorphism);
        binary("from-binary",m.finiteVectors.algebra(),m.tensors.algebra(),algebra(),true,(v,t)->{
            int d=v.dimension(); if(d<1||d>4) throw MathFailure.invalid("Higher algebra dimension 1..4 required");
            int[] degrees=new int[d]; for(int i=0;i<d;i++) { if(!v.get(i).denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("Integral suspended degrees required"); if(v.get(i).numerator().abs().compareTo(BigInteger.valueOf(16))>0) throw MathFailure.invalid("Suspended basis degree outside -16..16"); degrees[i]=v.get(i).numerator().intValueExact(); }
            Rational[] zero=new Rational[d*d]; Arrays.fill(zero,Rational.ZERO);
            return new BoundedAInfinity(degrees,Arrays.asList(new RationalTensor(new int[]{d,d},zero),t));
        });
        law("Suspended convention: |b_k|=+1, tensor indices [output,input1,...,inputk]; dim<=4, maximum arity K<=3.");
        law("verify-identities checks every Stasheff identity through n=2K-1 with Koszul prefix signs; b_k=0 for k>K. Invalid candidates return false.");
        binary("twist",algebra(),m.finiteVectors.algebra(),algebra(),true,BoundedAInfinity::twist);
        binary("unary-action",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(a,w)->a.evaluate(1,Collections.singletonList(w)));
        law("Maurer-Cartan residual is sum b_k(w,...,w), |w|=0; strict degree-zero endomorphisms checked exactly. Uncurved MC twisting inserts w in every gap; L-infinity symmetrization is provided by the separate native builder. General higher morphisms remain unsupported.");
    }
}
