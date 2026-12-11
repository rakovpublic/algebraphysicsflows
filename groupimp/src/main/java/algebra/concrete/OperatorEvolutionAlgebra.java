package algebra.concrete;

import mathematics.analytic.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.ExactLinear;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** F2/F3: closed-form exp(-itH) for rational matrices via exact primary decomposition over number fields, formal series, certified evaluation, Dyson and Magnus expansions. */
public final class OperatorEvolutionAlgebra extends ConcreteAlgebra<SymbolicOperatorExponential> {
    public OperatorEvolutionAlgebra(ConcreteMathematics m) {
        super(carrier("OperatorExponential(Q)",SymbolicOperatorExponential.class,"exp(-itH) for a rational matrix H (n<=8): Jordan-Chevalley split H = S + N and spectral projections over the splitting fields of the irreducible factors of the minimal polynomial",a->true),m.unit);
        unary("of",m.rectangularMatrices.algebra(),algebra(),true,h->{if(h.rows()!=h.columns()||h.rows()>8) throw MathFailure.undefined("Square matrix of size<=8"); return SymbolicOperatorExponential.of(h);});
        unary("hamiltonian",algebra(),m.rectangularMatrices.algebra(),false,SymbolicOperatorExponential::hamiltonian);
        unary("semisimple-part",algebra(),m.rectangularMatrices.algebra(),false,SymbolicOperatorExponential::semisimplePart);
        unary("nilpotent-part",algebra(),m.rectangularMatrices.algebra(),false,SymbolicOperatorExponential::nilpotentPart);
        unary("nilpotency-index",algebra(),m.naturals.algebra(),false,e->nat(e.nilpotencyIndex()));
        unary("frequency-count",algebra(),m.naturals.algebra(),false,e->nat(e.frequencyCount()));
        unary("schrodinger-equation",algebra(),m.booleans.algebra(),true,e->e.verifySchrodinger()==TruthValue.TRUE);
        unary("group-law",algebra(),m.booleans.algebra(),true,e->e.verifyGroupLaw()==TruthValue.TRUE);
        unary("is-unitary-group",algebra(),m.booleans.algebra(),false,e->e.unitary()==TruthValue.TRUE);
        unary("projections-resolve-identity",algebra(),m.booleans.algebra(),false,e->e.atZero().equals(RationalMatrix.identity(e.hamiltonian().rows())));
        binary("formal-series-coefficient",m.rectangularMatrices.algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(h,k)->{int K=index(k,24); List<ComplexRationalMatrix> c=SymbolicOperatorExponential.formalSeries(h,K); ComplexRationalMatrix x=c.get(K); return stack(x);});
        binary("certified-evaluation",algebra(),m.rationals.algebra(),m.rectangularMatrices.algebra(),true,(e,t)->{Object[] r=SymbolicOperatorExponential.certifiedEvaluation(e.hamiltonian(),t,30); RationalMatrix s=stack((ComplexRationalMatrix)r[0]); return s;});
        binary("certified-evaluation-error",algebra(),m.rationals.algebra(),m.rationals.algebra(),true,(e,t)->((Evidence)SymbolicOperatorExponential.certifiedEvaluation(e.hamiltonian(),t,30)[1]).errorBound());
        unary("magnus-matches-dyson",m.rectangularMatrices.algebra(),m.booleans.algebra(),true,h->evolution(h).verifyMagnusAgainstDyson()==TruthValue.TRUE);
        binary("magnus-term-coefficient",m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),m.rectangularMatrices.algebra(),true,(h,v)->{int[] kj=pair(v); if(kj[0]<1||kj[0]>3) throw MathFailure.undefined("Magnus order 1..3"); List<RationalMatrix> c=evolution(h).magnusTerm(kj[0]); if(kj[1]<0) throw MathFailure.undefined("t-power >= 0"); return kj[1]<c.size()?c.get(kj[1]):ExactLinear.zeroMatrix(h.rows(),h.rows());});
        binary("magnus-convergence-certified",m.rectangularMatrices.algebra(),m.rationals.algebra(),m.booleans.algebra(),true,(h,T)->evolution(h).magnusConvergence(T).status()==MathStatus.CERTIFIED_WITH_HYPOTHESES||evolution(h).magnusConvergence(T).status()==MathStatus.EXACT_EVALUATED);
        binary("dyson-error-bound",m.rectangularMatrices.algebra(),m.rationals.algebra(),m.rationals.algebra(),true,(h,t)->((Evidence)evolution(h).certifiedDyson(t,8)[1]).errorBound());
        law("of(H) computes the exact Jordan-Chevalley decomposition H = S + N over Q and the primary projections of S over the number fields Q[x]/(p_i) of the irreducible factors of the minimal polynomial; exp(-itH) = sum_i sum_{alpha root of p_i} e^{-it alpha} E_alpha sum_k (-itN)^k/k! is a closed form, not a numerical approximation.");
        law("schrodinger-equation and group-law verify i d/dt U = H U and U(s)U(t) = U(s+t) symbolically on the closed form; formal-series-coefficient is the t^k coefficient of the formal exponential (stacked [Re; Im], FORMAL status); certified-evaluation returns the partial sum with an explicit rigorous entrywise error bound (certified-evaluation-error).");
        law("Time-dependent H(t) = sum_k H_k t^k is given as a horizontally concatenated matrix [H_0 | H_1 | ...]; magnus-term-coefficient (k,j) returns the t^j coefficient of the real Magnus matrix M_k with Omega_k = (-i)^k M_k; magnus-matches-dyson checks exp(Omega_1+Omega_2+Omega_3) against the Dyson series through order 3; Magnus convergence is certified only when int_0^T ||H||_2 < pi is proved.");
    }
    static RationalMatrix stack(ComplexRationalMatrix x) { int n=x.rows(),c=x.columns(); Rational[][] r=new Rational[2*n][c]; for(int i=0;i<n;i++) for(int j=0;j<c;j++) { r[i][j]=x.realPart().get(i,j); r[n+i][j]=x.imaginaryPart().get(i,j); } return new RationalMatrix(r); }
    static TimeDependentEvolution evolution(RationalMatrix h) { int n=h.rows(); if(n<1||h.columns()%n!=0||h.columns()/n>4) throw MathFailure.undefined("Concatenated [H_0|...|H_k], k<=3, square blocks"); List<RationalMatrix> l=new ArrayList<>(); for(int b=0;b<h.columns()/n;b++) { Rational[][] r=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=h.get(i,b*n+j); l.add(new RationalMatrix(r)); } return new TimeDependentEvolution(l); }
}
