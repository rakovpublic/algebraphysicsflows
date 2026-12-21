package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/**
 * Campaign 34 / package B: complete real solution spaces of finite Dirac operators for a supplied *-algebra action,
 * antiunitary real structure J = U K and optional grading (order zero, first order, JD = eps' DJ, D gamma = -gamma D).
 * Complex N x N matrices are encoded as N x 2N rational matrices [Re | Im]; lists of them are vertical stacks.
 */
public final class FiniteDiracModuliAlgebra extends ConcreteAlgebra<FiniteDiracModuli> {
    public FiniteDiracModuliAlgebra(ConcreteMathematics m) {
        super(carrier("FiniteDiracModuli(Q(i))",FiniteDiracModuli.class,"Exact real basis of all Hermitian finite Dirac operators D on Q(i)^N satisfying the declared real-spectral-triple axioms for the supplied data",d->true),m.unit);
        binary("solve-odd-plus",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,u)->FiniteDiracModuli.solve(complexBlocks(a),complex(u),null,1));
        binary("solve-odd-minus",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,u)->FiniteDiracModuli.solve(complexBlocks(a),complex(u),null,-1));
        binary("solve-graded-plus",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,ug)->{ List<ComplexRationalMatrix> b=complexBlocks(ug); if(b.size()!=2) throw MathFailure.invalid("Stack [U; gamma]"); return FiniteDiracModuli.solve(complexBlocks(a),b.get(0),b.get(1),1); });
        binary("solve-graded-minus",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,ug)->{ List<ComplexRationalMatrix> b=complexBlocks(ug); if(b.size()!=2) throw MathFailure.invalid("Stack [U; gamma]"); return FiniteDiracModuli.solve(complexBlocks(a),b.get(0),b.get(1),-1); });
        unary("dixon-nucleus-plus",unit(),algebra(),false,x->{ Object[] d=FiniteDiracModuli.dixonNucleusData(); @SuppressWarnings("unchecked") List<ComplexRationalMatrix> a=(List<ComplexRationalMatrix>)d[0]; return FiniteDiracModuli.solve(a,(ComplexRationalMatrix)d[1],null,1); });
        unary("dixon-nucleus-minus",unit(),algebra(),false,x->{ Object[] d=FiniteDiracModuli.dixonNucleusData(); @SuppressWarnings("unchecked") List<ComplexRationalMatrix> a=(List<ComplexRationalMatrix>)d[0]; return FiniteDiracModuli.solve(a,(ComplexRationalMatrix)d[1],null,-1); });
        unary("dimension",algebra(),m.naturals.algebra(),false,d->nat(d.dimension()));
        unary("hilbert-dimension",algebra(),m.naturals.algebra(),false,d->nat(d.n));
        unary("equation-rank",algebra(),m.naturals.algebra(),false,d->nat(d.equationRank));
        unary("order-zero",algebra(),m.booleans.algebra(),false,d->d.orderZero);
        unary("star-closed",algebra(),m.booleans.algebra(),false,d->d.starClosed);
        unary("epsilon",algebra(),m.integers.algebra(),true,d->{ if(d.epsilon==null) throw MathFailure.undefined("J^2 is not +-1"); return BigInteger.valueOf(d.epsilon); });
        unary("epsilon-prime",algebra(),m.integers.algebra(),false,d->BigInteger.valueOf(d.epsilonPrime));
        unary("epsilon-double-prime",algebra(),m.integers.algebra(),true,d->{ if(d.epsilonDoublePrime==null) throw MathFailure.undefined("No grading, or J gamma is not +-gamma J"); return BigInteger.valueOf(d.epsilonDoublePrime); });
        unary("ko-dimensions",algebra(),m.finiteVectors.algebra(),true,d->{ List<Integer> k=d.compatibleKODimensions(); if(k.isEmpty()) throw MathFailure.undefined("No KO dimension matches the computed signs"); int[] r=new int[k.size()]; for(int i=0;i<r.length;i++) r[i]=k.get(i); return ints(r); });
        binary("basis-element",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(d,k)->{ if(d.dimension()==0) throw MathFailure.undefined("The solution space is zero"); return encode(d.solutionBasis.get(small(k,0,d.dimension()-1,"Basis index"))); });
        unary("recheck-basis",algebra(),m.booleans.algebra(),false,FiniteDiracModuli::recheckBasis);
        unary("derived-carrier-constraints",m.finiteVectors.algebra(),m.ccdrFinitePaths.session98.extension,true,v->{ if(v.dimension()!=0) throw mathematics.core.MathFailure.invalid("argument []"); return mathematics.jordan.AlgebraExtensionScopes.diracConstraints(); });
        law("Session 98: derived-carrier-constraints lists constraints on the finite Dirac moduli from derived Q / representation carriers (none: A3 -> finite NOT_DERIVED, E8 chain not chiral).");
        law("D ranges over Hermitian N x N matrices (N^2 real parameters); the constraints are JD = eps' DJ, D gamma = -gamma D when graded, and the first-order condition [[D,a],J b* J^-1] = 0 for all pairs of the supplied *-closed spanning set. Order zero, eps (J^2), eps'' (J gamma) and *-closure are computed and reported, not assumed.");
        law("The solution space is the exact null space of the stacked real linear system; recheck-basis independently re-verifies every basis element against all axioms. ko-dimensions lists the KO dimensions mod 8 compatible with (eps, eps', eps'').");
        law("dixon-nucleus-plus/minus use only native Dixon data: H = the identity block Q(i) x H x O (N = 32), A = left multiplications by the associative nucleus Q(i) x H, J = native Dixon conjugation. The computed dimensions are 228 (eps' = +1) and 220 (eps' = -1), summing to the full first-order space 448 = 7 k^2 (k = 8); no Standard-Model data is used and no SM spectrum is derived.");
    }
}
