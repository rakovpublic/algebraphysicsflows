package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.geometry.LocalBRSTCohomology;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Campaign 34 / package C: exact local BRST cohomology H^{g,p}(s|d) of pure Yang-Mills jet variables in n <= 4 dimensions, by weight and direction sectors. */
public final class LocalBRSTCohomologyAlgebra extends ConcreteAlgebra<LocalBRSTCohomology> {
    public LocalBRSTCohomologyAlgebra(ConcreteMathematics m,MatrixLieRepresentationAlgebra lie) {
        super(carrier("LocalBRSTComplex(Q)",LocalBRSTCohomology.class,"Jet polynomials in A^a_mu,J, C^a_J and dx^mu (x-independent, no antifields) with exact s and d, jet order <= declared bound",c->true),m.unit);
        binary("abelian",m.naturals.algebra(),m.finiteVectors.algebra(),algebra(),true,(n,kr)->{ if(kr.dimension()!=2) throw MathFailure.invalid("(rank k, jet bound)"); return new LocalBRSTCohomology(small(n,1,4,"Dimension"),LocalBRSTCohomology.abelian(integer(kr.get(0),"Rank")),integer(kr.get(1),"Jet bound")); });
        binary("su2",m.naturals.algebra(),m.naturals.algebra(),algebra(),true,(n,b)->new LocalBRSTCohomology(small(n,1,4,"Dimension"),LocalBRSTCohomology.su2(),small(b,1,6,"Jet bound")));
        binary("from-lie-algebra",lie.algebra(),m.finiteVectors.algebra(),algebra(),true,(l,nb)->{ if(nb.dimension()!=2) throw MathFailure.invalid("(dimension n, jet bound)"); if(l.dimension()==0) throw MathFailure.undefined("Zero Lie algebra"); return new LocalBRSTCohomology(integer(nb.get(0),"Dimension"),LocalBRSTCohomology.fromStructure(l.structureConstants()),integer(nb.get(1),"Jet bound")); });
        unary("spacetime-dimension",algebra(),m.naturals.algebra(),false,c->nat(c.dimension()));
        LocalBRSTSession58Operations.register(this,m,lie);
        unary("gauge-dimension",algebra(),m.naturals.algebra(),false,c->nat(c.gaugeDimension()));
        unary("generator-count",algebra(),m.naturals.algebra(),false,c->nat(c.generatorCount()));
        unary("jet-bound",algebra(),m.naturals.algebra(),false,c->nat(c.maxOrder()));
        unary("differentials-verified",algebra(),m.booleans.algebra(),false,c->c.differentialChecks().isEmpty());
        binary("relative-cohomology",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(c,gpw)->sector(c,gpw,true,false));
        binary("relative-cohomology-torus-invariant",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(c,gpw)->sector(c,gpw,true,true));
        binary("absolute-cohomology",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(c,gpw)->sector(c,gpw,false,false));
        binary("chevalley-eilenberg",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(c,g)->nat(c.absoluteCohomology(small(g,0,8,"Ghost number"),0,0).cohomology()));
        binary("abelian-anomaly-cocycle",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,(c,a)->c.abelianAnomalyIsCocycle(small(a,0,Math.max(0,c.gaugeDimension()-1),"Gauge index")));
        binary("abelian-anomaly-nontrivial",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,(c,a)->c.abelianAnomalyIsNontrivial(small(a,0,Math.max(0,c.gaugeDimension()-1),"Gauge index")));
        unary("symmetrized-cubic-trace",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,st->{ List<RationalMatrix> rep=blocks(st); Rational[][][] d=LocalBRSTCohomology.symmetrizedCubicTrace(rep); int k=rep.size(); Rational[][] r=new Rational[k*k][k]; for(int a=0;a<k;a++) for(int b=0;b<k;b++) for(int c=0;c<k;c++) r[a*k+b][c]=d[a][b][c]; return new RationalMatrix(r); });
        unary("derived-mixed-anomaly",m.naturals.algebra(),m.ccdrFinitePaths.session98.anomaly,true,k->mathematics.jordan.AlgebraExtensionScopes.brstAnomaly(k.intValueExact()));
        law("Session 98: derived-mixed-anomaly evaluates mixed-gravitational and cubic traces on derived E8 carrier weights only; without a derived chirality assignment the result is ANOMALY_TRACES_VECTOR_LIKE.");
        law("Weight grading: A_{mu,J} has weight 1+|J|, C_J weight |J|, dx^mu weight -1; s and d preserve weight and the direction multidegree N_mu, so every sector (g, p, w, N) is an exact finite direct summand. A sector whose field weight w+p exceeds the declared jet bound is refused (MathFailure.undefined), never truncated.");
        law("relative-cohomology input (g, p, w) returns (dim V, dim Z, dim B, dim H) with Z = {omega : s omega in d V(g+1,p-1)} and B = s V(g-1,p) + d V(g,p-1); the torus-invariant variant restricts to N = 0. Example values: 4D u(1) H^{1,4}_0 = 21 overall and 3 in N = 0; 4D su(2) H^{1,4}_0 = 0 in N = 0; su(2) Chevalley-Eilenberg (1,0,0,1).");
        law("abelian-anomaly-nontrivial tests C^a (dA^a)^{n/2} exactly: a cocycle and not an (s|d)-coboundary in its sector. symmetrized-cubic-trace returns d_abc = STr(T_a T_b T_c) (row a*k+b, column c) of a supplied representation; no fermion content is assumed, and no anomaly-cancellation statement about the Standard Model is made.");
    }
    static RationalVector sector(LocalBRSTCohomology c,RationalVector gpw,boolean relative,boolean torus) {
        if(gpw.dimension()!=3) throw MathFailure.invalid("Sector (g, p, w)"); int g=integer(gpw.get(0),"g"),p=integer(gpw.get(1),"p"),w=integer(gpw.get(2),"w");
        int[] N=torus?new int[c.dimension()]:null; LocalBRSTCohomology.Sector s=relative?c.relativeCohomology(g,p,w,N):c.absoluteCohomology(g,p,w,N);
        return ints(s.dimension,s.cocycles,s.coboundaries,s.cohomology());
    }
}
