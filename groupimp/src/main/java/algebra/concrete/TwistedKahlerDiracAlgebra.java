package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.TwistedKahlerDirac;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Campaign 34 / package D: global Z/2-twisted simplicial Kähler-Dirac operators, twisted Betti numbers, indices and barycentric refinement. */
public final class TwistedKahlerDiracAlgebra extends ConcreteAlgebra<TwistedKahlerDirac> {
    public TwistedKahlerDiracAlgebra(ConcreteMathematics m) {
        super(carrier("TwistedKahlerDirac(Q)",TwistedKahlerDirac.class,"Finite ordered simplicial complex with a Z/2 edge cocycle rho and positive cochain weights; D = delta_rho + delta_rho^* on all cochains (<= 1200 simplices)",k->true),m.unit);
        constant("circle",new TwistedKahlerDirac(TwistedKahlerDirac.circle(),null,null));
        constant("torus",new TwistedKahlerDirac(TwistedKahlerDirac.torus(),null,null));
        constant("projective-plane",new TwistedKahlerDirac(TwistedKahlerDirac.projectivePlane(),null,null));
        unary("from-facets",m.rectangularMatrices.algebra(),algebra(),true,f->new TwistedKahlerDirac(facets(f),null,null));
        binary("with-edge-signs",algebra(),m.rectangularMatrices.algebra(),algebra(),true,(k,s)->{ if(s.columns()!=3) throw MathFailure.invalid("Rows (u, v, sign) with u < v"); Map<List<Integer>,Integer> map=new HashMap<>(); for(int i=0;i<s.rows();i++) map.put(Arrays.asList(integer(s.get(i,0),"u"),integer(s.get(i,1),"v")),integer(s.get(i,2),"sign")); return k.withEdgeSigns(map); });
        binary("twist-by-h1-basis",algebra(),m.naturals.algebra(),algebra(),true,(k,i)->k.twistedByH1Basis(small(i,0,64,"Basis index")));
        unary("z2-h1-dimension",algebra(),m.naturals.algebra(),false,k->nat(k.z2CohomologyBasis().size()));
        unary("is-twisted",algebra(),m.booleans.algebra(),false,TwistedKahlerDirac::twisted);
        binary("simplex-count",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(k,d)->nat(k.count(small(d,0,8,"Degree"))));
        unary("betti-numbers",algebra(),m.finiteVectors.algebra(),false,k->ints(k.bettiNumbers()));
        unary("euler-characteristic",algebra(),m.integers.algebra(),false,k->BigInteger.valueOf(k.eulerCharacteristic()));
        unary("dirac-kernel-dimension",algebra(),m.naturals.algebra(),true,k->nat(k.kernelDimension()));
        unary("dirac-index",algebra(),m.integers.algebra(),false,k->BigInteger.valueOf(k.index()));
        unary("dirac-matrix",algebra(),m.rectangularMatrices.algebra(),true,TwistedKahlerDirac::dirac);
        binary("coboundary",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(k,d)->k.coboundary(small(d,0,Math.max(0,k.topDimension()-1),"Degree")));
        unary("coboundary-squares-to-zero",algebra(),m.booleans.algebra(),false,TwistedKahlerDirac::coboundarySquaresToZero);
        unary("self-adjoint",algebra(),m.booleans.algebra(),false,TwistedKahlerDirac::selfAdjoint);
        unary("square-is-laplacian",algebra(),m.booleans.algebra(),false,TwistedKahlerDirac::squareIsLaplacian);
        unary("barycentric",algebra(),algebra(),true,TwistedKahlerDirac::barycentric);
        unary("refinement-pullback-commutes",algebra(),m.booleans.algebra(),true,k->k.pullbackCommutes(k.barycentric()));
        unary("refinement-cohomology-isomorphism",algebra(),m.booleans.algebra(),true,k->k.pullbackIsCohomologyIsomorphism(k.barycentric()));
        unary("arf-refinement-counts",m.naturals.algebra(),m.finiteVectors.algebra(),true,g->ints(TwistedKahlerDirac.quadraticRefinementArfCounts(small(g,1,4,"Genus"))));
        law("Edge signs must form a Z/2 cocycle (checked on every triangle; MathFailure.undefined otherwise); the twisted coboundary transports the value on the face opposite v0 along the edge v0v1, so delta_rho^2 = 0 is exact. Weights are supplied geometric input (default 1).");
        law("ker D equals the harmonic cochains, so dirac-kernel-dimension = sum of twisted Betti numbers and dirac-index = sum (-1)^k b_k^rho; computed values: circle (1,1) vs twisted (0,0); torus (1,2,1) vs both nontrivial twists (0,0,0); RP^2 (1,0,0) vs orientation twist (0,0,1).");
        law("barycentric uses the order-preserving last-vertex map lambda and the pulled-back cocycle; the pullback is checked to be a chain map and a twisted-cohomology isomorphism. This is a finite refinement statement; no continuum limit or spectral convergence is claimed.");
        law("arf-refinement-counts enumerates the quadratic refinements of the symplectic form on F2^{2g} by Arf invariant (2^{g-1}(2^g+1), 2^{g-1}(2^g-1)); identifying them with spin structures is Johnson's theorem (cited, not computed from a triangulation).");
    }
    static int[][] facets(RationalMatrix f) { int[][] r=new int[f.rows()][]; for(int i=0;i<f.rows();i++) { List<Integer> l=new ArrayList<>(); for(int j=0;j<f.columns();j++) { int v=integer(f.get(i,j),"Vertex"); if(v<0) continue; l.add(v); } if(l.isEmpty()) throw MathFailure.invalid("Empty facet"); r[i]=new int[l.size()]; for(int j=0;j<r[i].length;j++) r[i][j]=l.get(j); } return r; }
}
