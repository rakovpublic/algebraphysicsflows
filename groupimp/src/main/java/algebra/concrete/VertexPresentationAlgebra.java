package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.calculus.MultivariatePolynomial;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** G8: Lie conformal algebras by lambda-brackets with exact skew-symmetry/Jacobi checks, mode algebras, Virasoro Kac determinants, simple quotients and affine sl2 fusion. */
public final class VertexPresentationAlgebra extends ConcreteAlgebra<LambdaBracketAlgebra> {
    public VertexPresentationAlgebra(ConcreteMathematics m,Algebra<LieSuperElement> lie) {
        super(carrier("LambdaBracket(Q)",LambdaBracketAlgebra.class,"Lie conformal algebra on finitely many generators with polynomial lambda-brackets (coefficients in Q[partial] and the vacuum)",a->true),m.unit);
        unary("virasoro",m.rationals.algebra(),algebra(),true,LambdaBracketAlgebra::virasoro);
        unary("heisenberg",m.rationals.algebra(),algebra(),true,LambdaBracketAlgebra::heisenberg);
        unary("affine-sl2",m.rationals.algebra(),algebra(),true,LambdaBracketAlgebra::affineSl2);
        binary("affine-from-lie-algebra",lie,m.rationals.algebra(),algebra(),true,VertexPresentationAlgebra::affine);
        unary("generator-count",algebra(),m.naturals.algebra(),false,a->nat(a.generators()));
        unary("is-lie-conformal",algebra(),m.booleans.algebra(),true,a->a.violations().isEmpty());
        unary("violation-count",algebra(),m.naturals.algebra(),true,a->nat(a.violations().size()));
        unary("is-graded",algebra(),m.booleans.algebra(),true,LambdaBracketAlgebra::graded);
        binary("locality",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(a,v)->{int[] ab=pair(v); check(a,ab); return nat(a.locality(ab[0],ab[1]));});
        binary("mode-commutator-central",algebra(),m.finiteVectors.algebra(),m.multivariatePolynomials.algebra(),true,(a,v)->{int[] ab=pair(v); check(a,ab); MultivariatePolynomial p=a.modeCommutator(ab[0],ab[1]).get(LambdaBracketAlgebra.VACUUM); return p==null?MultivariatePolynomial.constant(2,Rational.ZERO):p;});
        binary("mode-commutator-component",algebra(),m.finiteVectors.algebra(),m.multivariatePolynomials.algebra(),true,(a,v)->{int[] abg=ints(v); if(abg.length!=3) throw MathFailure.undefined("(a,b,generator)"); check(a,new int[]{abg[0],abg[1]}); if(abg[2]<0||abg[2]>=a.generators()) throw MathFailure.undefined("Generator out of range"); MultivariatePolynomial p=a.modeCommutator(abg[0],abg[1]).get(abg[2]); return p==null?MultivariatePolynomial.constant(2,Rational.ZERO):p;});
        unary("kac-determinant",m.naturals.algebra(),m.multivariatePolynomials.algebra(),true,n->{int N=index(n,5); if(N<1) throw MathFailure.undefined("Level >= 1"); return VirasoroVerma.determinant(VirasoroVerma.gram(N));});
        unary("kac-weight",m.finiteVectors.algebra(),m.rationals.algebra(),true,v->{int[] x=ints(v); if(x.length!=4||x[2]<=0||x[3]<=0) throw MathFailure.undefined("(r,s,p,q) with p,q>0"); return VirasoroVerma.kacWeight(x[0],x[1],Rational.of(x[2],x[3]));});
        unary("minimal-model-central-charge",m.finiteVectors.algebra(),m.rationals.algebra(),true,v->{int[] pq=pair(v); if(pq[0]<=0||pq[1]<=0) throw MathFailure.undefined("p,q>0"); return VirasoroVerma.centralCharge(Rational.of(pq[0],pq[1]));});
        unary("simple-quotient-dimensions",m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,v->{if(v.dimension()!=3) throw MathFailure.undefined("(c,h,maxLevel)"); return ints(VirasoroVerma.simpleQuotientDimensions(v.get(0),v.get(1),level(v.get(2))));});
        unary("universal-vacuum-dimensions",m.naturals.algebra(),m.finiteVectors.algebra(),true,n->ints(VirasoroVerma.universalVacuumDimensions(index(n,VirasoroVerma.MAX_LEVEL))));
        unary("singular-vector-count",m.finiteVectors.algebra(),m.naturals.algebra(),true,v->{if(v.dimension()!=3) throw MathFailure.undefined("(c,h,level)"); return nat(VirasoroVerma.singularVectors(v.get(0),v.get(1),level(v.get(2))).size());});
        binary("verlinde-coefficient",m.naturals.algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(k,v)->{int K=index(k,12); int[] abc=ints(v); if(abc.length!=3) throw MathFailure.undefined("(a,b,c)"); for(int x:abc) if(x<0||x>K) throw MathFailure.undefined("Labels 0..k"); return nat(AffineSl2Fusion.verlinde(K)[abc[0]][abc[1]][abc[2]]);});
        unary("verlinde-matches-kac-walton",m.naturals.algebra(),m.booleans.algebra(),true,k->{int K=index(k,12); int[][][] N=AffineSl2Fusion.verlinde(K); for(int a=0;a<=K;a++) for(int b=0;b<=K;b++) for(int c=0;c<=K;c++) if(N[a][b][c]!=AffineSl2Fusion.kacWalton(K,a,b,c)) return false; return true;});
        law("Lambda-brackets [a_lambda b] = sum_j lambda^j c_j with c_j in the span of partial^k(generators) and the vacuum; is-lie-conformal checks sesquilinearity-compatible skew-symmetry [b_lambda a] = -[a_{-lambda-partial} b] and the Jacobi identity exactly for all generator triples.");
        law("mode-commutator returns [a_m, b_n] as polynomials in (m,n) via [a_m,b_n] = sum_j binom(m,j) (a_(j) b)_{m+n-j}; for Virasoro at c this gives (m-n)L_{m+n} + c/12 (m^3-m) delta; locality is the maximal lambda-degree plus one.");
        law("kac-determinant is the Gram determinant of the level-N Verma module as an exact polynomial in (c,h) (N<=5); simple-quotient-dimensions are the ranks of Gram matrices at given (c,h); singular-vector-count is the kernel dimension at the top level restricted to vectors annihilated by L_1 and L_2.");
        law("verlinde-coefficient computes N_ab^c from the S-matrix in the cyclotomic field Q(zeta_{4(k+2)}) exactly; verlinde-matches-kac-walton compares with the independent truncated Clebsch-Gordan rule.");
    }
    static int level(Rational q) { int n=integer(q); if(n<0||n>VirasoroVerma.MAX_LEVEL) throw MathFailure.undefined("Level 0.."+VirasoroVerma.MAX_LEVEL); return n; }
    static void check(LambdaBracketAlgebra a,int[] ab) { for(int x:ab) if(x<0||x>=a.generators()) throw MathFailure.undefined("Generator out of range"); }
    /** Affine algebra of a purely even Lie algebra with level k times the Killing form tr(ad_a ad_b). */
    static LambdaBracketAlgebra affine(LieSuperElement x,Rational level) { LieSuperElement.Structure s=x.structure(); int d=s.dimension(); if(d>8) throw MathFailure.undefined("dim<=8"); for(int i=0;i<d;i++) if(s.parity(i)!=0) throw MathFailure.undefined("Purely even Lie algebra required");
        Rational[][][] f=new Rational[d][d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) f[a][b][c]=s.f(c,a,b); // lambda-bracket convention [x_a,x_b] = f_ab^c x_c
        Rational[][] K=new Rational[d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) { Rational t=Rational.ZERO; for(int c=0;c<d;c++) for(int e=0;e<d;e++) t=t.add(s.f(c,a,e).multiply(s.f(e,b,c))); K[a][b]=t; }
        return LambdaBracketAlgebra.affine("affine(dim "+d+", k="+level+", Killing)",f,K,level); }
}
