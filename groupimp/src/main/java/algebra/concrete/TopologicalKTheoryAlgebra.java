package algebra.concrete;

import mathematics.analytic.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** G5: K-theory of the circle and the Toeplitz extension: Laurent loops, exact winding numbers, Toeplitz indices, Fredholm-module pairings and the six-term sequence. */
public final class TopologicalKTheoryAlgebra extends ConcreteAlgebra<LaurentLoop> {
    public TopologicalKTheoryAlgebra(ConcreteMathematics m) {
        super(carrier("LaurentLoop(Q(i))",LaurentLoop.class,"Matrix-valued Laurent polynomial loop u(z) on the unit circle with Gaussian-rational coefficients",a->true),m.unit);
        unary("scalar-loop",m.rectangularMatrices.algebra(),algebra(),true,r->LaurentLoop.scalar(laurent(r)));
        binary("monomial",m.integers.algebra(),m.complexRationals.algebra(),algebra(),true,(k,c)->{if(k.abs().compareTo(BigInteger.valueOf(64))>0) throw MathFailure.undefined("|k|<=64"); return LaurentLoop.monomial(k.intValueExact(),c);});
        closed("multiply",true,LaurentLoop::multiply); closed("add",true,LaurentLoop::add);
        unary("adjoint",algebra(),algebra(),false,LaurentLoop::adjoint);
        unary("size",algebra(),m.naturals.algebra(),false,u->nat(u.size()));
        unary("is-unitary",algebra(),m.booleans.algebra(),false,LaurentLoop::isUnitary);
        unary("determinant",algebra(),m.rectangularMatrices.algebra(),true,u->laurentRows(u.determinant()));
        unary("winding-of-determinant",algebra(),m.integers.algebra(),true,u->BigInteger.valueOf(u.windingOfDeterminant()));
        unary("toeplitz-index",algebra(),m.integers.algebra(),true,u->BigInteger.valueOf((Integer)LaurentLoop.toeplitzIndex(u.determinant())[0]));
        unary("index-has-rouche-certificate",algebra(),m.booleans.algebra(),true,u->((Evidence)LaurentLoop.toeplitzIndex(u.determinant())[1]).certificates().toString().contains("Rouche"));
        binary("rouche-homotopic",algebra(),algebra(),m.booleans.algebra(),true,(f,g)->LaurentLoop.roucheCertificate(f.determinant(),g.determinant()));
        unary("hardy-commutator-rank",algebra(),m.naturals.algebra(),true,u->nat(FredholmModules.OddModule.hardy().commutatorRank(scalar(u))));
        unary("hardy-index-pairing",algebra(),m.integers.algebra(),true,u->BigInteger.valueOf((Integer)FredholmModules.OddModule.hardy().indexPairing(scalar(u))[0]));
        binary("pairing-with-hardy-copies",algebra(),m.naturals.algebra(),m.integers.algebra(),true,(u,k)->{int c=index(k,8); if(c<1) throw MathFailure.undefined("At least one copy"); FredholmModules.OddModule F=FredholmModules.OddModule.hardy(); for(int i=1;i<c;i++) F=F.directSum(FredholmModules.OddModule.hardy()); return BigInteger.valueOf((Integer)F.indexPairing(scalar(u))[0]);});
        unary("pairing-with-degenerate-module",algebra(),m.integers.algebra(),true,u->BigInteger.valueOf((Integer)FredholmModules.OddModule.degenerateModule().indexPairing(scalar(u))[0]));
        unary("toeplitz-six-term-exact",algebra(),m.booleans.algebra(),true,u->{FredholmModules.SixTerm s=FredholmModules.toeplitzSixTerm(); return s.exact()&&((Integer)LaurentLoop.toeplitzIndex(u.determinant())[0])==-u.windingOfDeterminant();});
        law("Winding numbers are exact integers: for f(z) = z^lo p(z) the winding is lo plus the number of roots of p in the open unit disc, computed by an exact Cauchy index of the real and imaginary parts after the Cayley parametrisation (loops vanishing on the circle are rejected).");
        law("toeplitz-index equals -wind(det u): when a Rouche certificate |f - c z^w| < |c z^w| (or < |f|) holds on the circle the index is reduced to the exact Fock index of T_{z^w}; otherwise the Gohberg-Krein theorem is recorded as the hypothesis (CERTIFIED_WITH_HYPOTHESES).");
        law("Fredholm-module pairings: the Hardy module pairs with [u] as index(P u P); direct sums add, degenerate modules pair to 0, finite-rank perturbations do not change the pairing; the six-term sequence of 0 -> K -> T -> C(S^1) -> 0 is exact with the index map d[z] = -1.");
    }
    static SortedMap<Integer,RationalComplex> scalar(LaurentLoop u) { if(u.size()!=1) return u.determinant(); SortedMap<Integer,RationalComplex> c=new TreeMap<>(); for(Map.Entry<Integer,RationalComplex[][]> e:u.coefficients().entrySet()) c.put(e.getKey(),e.getValue()[0][0]); return c; }
}
