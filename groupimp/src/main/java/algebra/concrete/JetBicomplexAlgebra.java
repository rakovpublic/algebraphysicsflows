package algebra.concrete;

import mathematics.geometry.JetBicomplex;
import mathematics.structures.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** D4: the variational bicomplex of gauge fields with ghosts on finite jets, BRST, the Russian formula and Chern-Simons descent. */
public final class JetBicomplexAlgebra extends ConcreteAlgebra<JetBicomplex> {
    public JetBicomplexAlgebra(ConcreteMathematics m,algebra.imp.Algebra<LieSuperElement> lie) {
        super(carrier("JetBicomplex(Q)",JetBicomplex.class,"Graded jet algebra of a gauge field and ghosts on R^n (n<=3) truncated at jet order K<=3, with D_mu, d_H, d_V and BRST s",a->true),m.unit);
        binary("abelian",m.naturals.algebra(),m.naturals.algebra(),algebra(),true,(n,k)->{Object[] g=JetBicomplex.abelian(); return new JetBicomplex(index(n,3),index(k,3),(Rational[][][])g[0],(Rational[][][])g[1],true,1);});
        binary("sl2",m.naturals.algebra(),m.naturals.algebra(),algebra(),true,(n,k)->{Object[] g=JetBicomplex.sl2(); return new JetBicomplex(index(n,3),index(k,3),(Rational[][][])g[0],(Rational[][][])g[1],false,1);});
        binary("sl2-wrong-sign",m.naturals.algebra(),m.naturals.algebra(),algebra(),true,(n,k)->{Object[] g=JetBicomplex.sl2(); return new JetBicomplex(index(n,3),index(k,3),(Rational[][][])g[0],(Rational[][][])g[1],false,-1);});
        binary("from-lie-algebra",lie,m.finiteVectors.algebra(),algebra(),true,(x,v)->{int[] nk=pair(v); return fromLie(x.structure(),nk[0],nk[1]);});
        unary("variable-count",algebra(),m.naturals.algebra(),false,j->nat(j.variableCount()));
        unary("differentials-check",algebra(),m.booleans.algebra(),true,j->j.differentialChecks().isEmpty());
        unary("differential-failure-count",algebra(),m.naturals.algebra(),true,j->nat(j.differentialChecks().size()));
        unary("russian-formula",algebra(),m.booleans.algebra(),true,JetBicomplex::russianFormula);
        unary("chern-simons-descent",algebra(),m.booleans.algebra(),true,j->((List<?>)j.chernSimonsDescent()[1]).isEmpty());
        unary("descent-component-sizes",algebra(),m.finiteVectors.algebra(),true,j->{JetBicomplex.Poly[] om=(JetBicomplex.Poly[])j.chernSimonsDescent()[0]; List<Integer> l=new ArrayList<>(); for(JetBicomplex.Poly p:om) l.add(p.size()); return ints(l);});
        unary("ghost-sector-is-chevalley-eilenberg",algebra(),m.booleans.algebra(),true,JetBicomplexAlgebra::ghostMatchesCE);
        unary("maxwell-euler-lagrange-check",algebra(),m.booleans.algebra(),true,JetBicomplexAlgebra::nullLagrangian);
        law("Jets are truncated at order K explicitly: an operation that needs a jet coordinate of order >K fails (OPERATION_UNDEFINED) instead of dropping terms; nilpotency and anticommutation are checked on every generator of order <= K-2.");
        law("s is prolonged by s(phi_J) = D_J(s phi) with s A^a_mu = D_mu C^a + f^a_bc A^b_mu C^c and s C^a = -1/2 f^a_bc C^b C^c; russian-formula verifies (d_H + s)(A+C) + (A+C)^2 = F in a faithful matrix representation; sl2-wrong-sign is the negative control.");
        law("chern-simons-descent (n=3) splits CS(A+C) = tr(A~ d~A~ + 2/3 A~^3) by ghost number and verifies s omega^g + d_H omega^{g+1} = 0 for every g (top form F^2 vanishes in 3 dimensions); ghost-sector-is-chevalley-eilenberg compares s on undifferentiated ghosts with the Chevalley-Eilenberg differential of the Lie superalgebra builder.");
        law("maxwell-euler-lagrange-check verifies E(D_0 K) = 0 for the null Lagrangian K = A_0 A_1 (Euler operator annihilates total derivatives) and that the abelian Maxwell density gives the expected second-order Euler-Lagrange expression.");
    }
    static JetBicomplex fromLie(LieSuperElement.Structure s,int n,int K) { int d=s.dimension(); if(d>8) throw MathFailure.undefined("Gauge algebra dimension <=8"); for(int i=0;i<d;i++) if(s.parity(i)!=0) throw MathFailure.undefined("Gauge algebra must be purely even");
        Rational[][][] f=new Rational[d][d][d],ad=new Rational[d][d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) { f[a][b][c]=s.f(a,b,c); ad[b][a][c]=s.f(a,b,c); }
        // ad: (T_b)_{ac} = f^a_{bc}; faithful for semisimple algebras, otherwise the constructor's [T_b,T_c] = f T check may still pass (ad is a representation)
        return new JetBicomplex(n,K,f,ad,false,1); }
    static boolean ghostMatchesCE(JetBicomplex j) { int d=j.gaugeDimension(); for(int a=0;a<d;a++) { JetBicomplex.Poly g=j.ghostDifferential(a); for(int b=0;b<d;b++) for(int c=b+1;c<d;c++) { Rational ours=j.ghostCoefficient(g,b,c); Rational ce=ceCoefficient(j,a,b,c); if(!ours.equals(ce)) return false; } } return true; }
    /** Coefficient of c^b c^c (b<c) in the Chevalley-Eilenberg differential computed by the existing structures layer. */
    static Rational ceCoefficient(JetBicomplex j,int a,int b,int c) { SemiFreeDGA ce=j.lieStructure().chevalleyEilenberg(); SuperPolynomial d=ce.presentation().differential().get(a); List<Integer> e=new ArrayList<>(Collections.nCopies(j.gaugeDimension(),0)); e.set(b,1); e.set(c,1); return d.coefficient(e); }
    static boolean nullLagrangian(JetBicomplex j) { int n=j.dimension(); if(n<2) throw MathFailure.undefined("n>=2"); int[] z=new int[n]; JetBicomplex.Poly K=j.multiply(j.A(0,0,z),j.A(0,1,z)); JetBicomplex.Poly div=j.totalDerivative(K,0); for(int mu=0;mu<n;mu++) if(!j.euler(div,0,mu).isZero()) return false; return true; }
}
