package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.geometry.LocalBRSTCohomology;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Session 58 (T1417, T1418): antifield-dependent jet BV complex of Yang-Mills in LocalBRSTComplex(Q): s = (S, .) from the master action. */
final class LocalBRSTSession58Operations {
    private LocalBRSTSession58Operations() {}
    static void register(LocalBRSTCohomologyAlgebra a,ConcreteMathematics m,MatrixLieRepresentationAlgebra lie) {
        a.binary("bv-from-lie-algebra",lie.algebra(),m.finiteVectors.algebra(),a.algebra(),true,(l,nb)->{ if(nb.dimension()!=2) throw MathFailure.invalid("(dimension n, jet bound)"); if(l.dimension()==0) throw MathFailure.undefined("Zero Lie algebra");
            RationalMatrix t=l.traceForm(); Rational[][] k=new Rational[l.dimension()][l.dimension()]; for(int i=0;i<k.length;i++) for(int j=0;j<k.length;j++) k[i][j]=t.get(i,j).negate();
            return new LocalBRSTCohomology(integer(nb.get(0),"Dimension"),LocalBRSTCohomology.fromStructure(l.structureConstants()),integer(nb.get(1),"Jet bound"),k); });
        a.binary("bv-su2",m.naturals.algebra(),m.naturals.algebra(),a.algebra(),true,(n,b)->{ Rational[][] k=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) k[i][j]=Rational.of(i==j?1:0); return new LocalBRSTCohomology(small(n,1,4,"Dimension"),LocalBRSTCohomology.su2(),small(b,1,6,"Jet bound"),k); });
        a.unary("has-antifields",a.algebra(),m.booleans.algebra(),false,LocalBRSTCohomology::antifields);
        a.unary("bv-differential-checks",a.algebra(),m.finiteVectors.algebra(),true,c->{ if(!c.antifields()) throw MathFailure.undefined("Not an antifield complex"); return ints(c.bvDifferentialChecks()); });
        a.unary("bv-classical-master-equation",a.algebra(),m.finiteVectors.algebra(),true,c->{ if(!c.antifields()) throw MathFailure.undefined("Not an antifield complex"); return ints(c.classicalMasterEquation()); });
        a.unary("bv-generates-field-transformations",a.algebra(),m.booleans.algebra(),true,c->{ if(!c.antifields()) throw MathFailure.undefined("Not an antifield complex"); return c.masterActionGeneratesFieldTransformations().isEmpty(); });
        a.binary("relative-representatives-summary",a.algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(c,gpw)->{ if(gpw.dimension()!=3) throw MathFailure.invalid("Sector (g, p, w)"); int g=integer(gpw.get(0),"g"),p=integer(gpw.get(1),"p"),w=integer(gpw.get(2),"w"); int[] N=new int[c.dimension()];
            List<Map<List<Integer>,Rational>> r=c.relativeRepresentatives(g,p,w,N); int mx=0; for(Map<List<Integer>,Rational> x:r) mx=Math.max(mx,c.antifieldNumberOf(x)); return ints(r.size(),mx); });
        a.law("BV mode: antifields A*^{mu}_a (odd, ghost -1) and C*_a (even, ghost -2) with all jets, weights 3+|J| and 4+|J|; S = int (L_YM + A*^mu_a D_mu C^a - 1/2 C*_a f^a_bc C^b C^c); s Phi = -delta^R S/delta Phi*, s Phi* = delta^R S/delta Phi (left derivation, s X = (S, X)); metric k must be ad-invariant (checked). bv-differential-checks = [generators checked, failures of s^2 = d^2 = sd + ds = 0]; bv-classical-master-equation = [Euler-Lagrange derivatives of (S,S)/2 checked, nonzero, terms].");
        a.law("relative-representatives-summary returns [#explicit H^{g,p}_w(s|d) representatives in the N = 0 summand, maximal antifield number among them]; results are exact for the bounded jet sector only and make no claim about the continuum theory.");
    }
}
