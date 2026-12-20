package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Campaign 34 / package B: certified minimal left ideals (irreducible spinor modules) of real Clifford algebras Cl(p,q), p+q <= 7. */
public final class CliffordSpinorModuleAlgebra extends ConcreteAlgebra<CliffordMinimalIdeal> {
    public CliffordSpinorModuleAlgebra(ConcreteMathematics m,NonAssociativeStructureAlgebra algebras,NonAssociativeBimoduleAlgebra modules) {
        super(carrier("CliffordMinimalIdeal(Q)",CliffordMinimalIdeal.class,"Minimal left ideal S = Cl(p,q) f of a real Clifford algebra with exact idempotent, gamma matrices on S and certified division-algebra commutant",c->c.idealDimension()>=1),m.unit);
        binary("minimal-ideal",m.naturals.algebra(),m.naturals.algebra(),algebra(),true,(p,q)->CliffordMinimalIdeal.compute(small(p,0,7,"p"),small(q,0,7,"q")));
        binary("clifford-algebra",m.naturals.algebra(),m.naturals.algebra(),algebras.algebra(),true,(p,q)->CliffordMinimalIdeal.cliffordAlgebra(small(p,0,7,"p"),small(q,0,7,"q")));
        unary("ideal-dimension",algebra(),m.naturals.algebra(),false,c->nat(c.idealDimension()));
        unary("signature",algebra(),m.finiteVectors.algebra(),false,c->ints(c.p,c.q));
        unary("endomorphism-type-code",algebra(),m.naturals.algebra(),false,c->typeCode(c.endomorphismType));
        unary("commutant-dimension",algebra(),m.naturals.algebra(),false,c->nat(c.commutant.size()));
        unary("center-dimension",algebra(),m.naturals.algebra(),false,c->nat(c.centerDimension));
        unary("is-simple-algebra",algebra(),m.booleans.algebra(),false,c->!c.splitCenter);
        unary("regular-multiplicity",algebra(),m.naturals.algebra(),false,c->nat(c.regularMultiplicity()));
        unary("idempotent",algebra(),m.finiteVectors.algebra(),false,c->new RationalVector(c.idempotent));
        unary("commuting-blades",algebra(),m.finiteVectors.algebra(),true,c->{ if(c.commutingBlades.isEmpty()) throw MathFailure.undefined("f = 1 (no blades needed)"); int[] b=new int[c.commutingBlades.size()]; for(int i=0;i<b.length;i++) b[i]=c.commutingBlades.get(i); return ints(b); });
        binary("gamma-matrix",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(c,k)->c.gammas.get(small(k,0,c.n-1,"Generator index")));
        unary("verify",algebra(),m.booleans.algebra(),false,CliffordMinimalIdeal::verify);
        unary("as-left-module",algebra(),modules.algebra(),true,c->{ SparseAlgebra cl=CliffordMinimalIdeal.cliffordAlgebra(c.p,c.q); int s=c.idealDimension(); List<RationalMatrix> L=new ArrayList<>(),R=new ArrayList<>(); for(int b=0;b<cl.dimension();b++) { L.add(bladeOnIdeal(cl,c,b)); R.add(RationalMatrix.identity(s).scale(Rational.ZERO)); } return new NonAssociativeBimodule("S(Cl("+c.p+","+c.q+"))",cl,L,R); });
        unary("h-iso-test",m.rectangularMatrices.algebra(),m.booleans.algebra(),true,mathematics.jordan.HIsoFrame::hIsoTest);
        unary("ec-splitting",m.rectangularMatrices.algebra(),m.naturals.algebra(),true,mathematics.jordan.HIsoFrame::ecSplitting);
        law("h-iso-test(F) (Session 95 extension) holds iff the frame F (rows [Re u, Im u] in C^5) is h-orthonormal and totally real; ec-splitting(F) is the dimension of the su(5) stabiliser of E_C = span_C F, undefined when F fails the H-ISO test.");
        law("Cl(p,q) uses the diagonal form with p entries +1 and q entries -1 (e_i^2 = +1 for i < p); f is a product of (1 + e_B)/2 over mutually commuting blades with e_B^2 = 1, chosen greedily and accepted only when End(S) = f Cl f is a certified division algebra (REAL, COMPLEX or QUATERNIONIC by exact a,b quaternion-type invariants).");
        law("The results reproduce the Atiyah-Bott-Shapiro / Radon-Hurwitz table for all p+q <= 7 (for example Cl(1,3): H, dim S = 8; Cl(3,1): R, dim S = 4; Cl(0,7) = M8(R)+M8(R)); this is a computed check, not an input.");
        law("as-left-module views S as a bimodule with zero right action (an associative bimodule), so Norton irreducibility from package A applies to spinor modules.");
    }
    static RationalMatrix bladeOnIdeal(SparseAlgebra cl,CliffordMinimalIdeal c,int blade) {
        int s=c.idealDimension(); Echelon e=new Echelon(cl.dimension()); for(Rational[] b:c.idealBasis) e.add(b);
        Rational[][] r=new Rational[s][s]; for(int j=0;j<s;j++) { Rational[] img=cl.multiply(Echelon.unit(cl.dimension(),blade),c.idealBasis.get(j)); Rational[] co=e.coordinates(img); if(co==null) throw new IllegalStateException("Ideal not left-invariant"); for(int i=0;i<s;i++) r[i][j]=co[i]; }
        return new RationalMatrix(r);
    }
}
