package algebra.concrete;

import mathematics.geometry.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** C4: supermanifolds by atlases with nonlinear superfunction transitions, Berezinians and the structure sheaf on the cover. */
public final class SuperAtlasAlgebra extends ConcreteAlgebra<SuperAtlas> {
    public SuperAtlasAlgebra(ConcreteMathematics m) {
        super(carrier("SuperAtlas(Q)",SuperAtlas.class,"Atlas of a supermanifold R^{p|q} glued by superfunction coordinate changes with rational body coefficients (q<=6)",a->true),m.unit);
        constant("projective-line-1-1",SuperAtlas.projectiveLine11());
        constant("projective-line-1-2",SuperAtlas.projectiveLine12(false));
        constant("projective-line-1-2-broken",SuperAtlas.projectiveLine12(true));
        unary("even-dimension",algebra(),m.naturals.algebra(),false,a->nat(a.evenDimension()));
        unary("odd-dimension",algebra(),m.naturals.algebra(),false,a->nat(a.oddDimension()));
        unary("transitions-invertible",algebra(),m.booleans.algebra(),true,SuperAtlas::inverseTransitions);
        unary("cocycle",algebra(),m.booleans.algebra(),true,a->a.cocycleFailures().isEmpty());
        unary("berezinian-cocycle",algebra(),m.booleans.algebra(),true,a->a.berezinianCocycleFailures().isEmpty());
        binary("berezinian-at",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(a,v)->{
            if(v.dimension()!=1+a.evenDimension()) throw MathFailure.undefined("Input (transition index, body point)"); int t=index(java.math.BigInteger.valueOf(integer(v.get(0))),a.transitions().size()-1);
            GrassmannFunction b=a.berezinian(a.transitions().get(t)); Rational[] p=new Rational[a.evenDimension()]; for(int i=0;i<p.length;i++) p[i]=v.get(i+1); mathematics.linear.RationalVector pt=vector(p);
            Rational[] out=new Rational[1<<a.oddDimension()]; for(int mask=0;mask<out.length;mask++) { RationalFunction f=b.component(mask); out[mask]=f.isZero()?Rational.ZERO:f.evaluate(pt); } return vector(out);});
        binary("glues-body-sections",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,(a,v)->{
            // sections given by constants on each chart (lifted to superfunctions); exact gluing test on all overlaps
            if(v.dimension()!=2) throw MathFailure.undefined("Two chart constants"); List<GrassmannFunction> s=new ArrayList<>(); for(int i=0;i<2;i++) s.add(GrassmannFunction.of(a.oddDimension(),RationalFunction.constant(a.evenDimension(),v.get(i)))); return a.gluingFailures(s).isEmpty();});
        law("Transitions are superfunctions: even images may carry nilpotent parts (e.g. w = 1/z + theta1 theta2/z^2) and composition expands the body by a finite Taylor series; transitions-invertible and cocycle are exact identities of superfunctions.");
        law("berezinian-at evaluates Ber J = det(A - B D^{-1} C) det(D)^{-1} of the Jacobian supermatrix at a body point, returning all Grassmann components (index = odd monomial bit mask); berezinian-cocycle checks Ber(J_jk o phi_ij) Ber(J_ij) = Ber(J_ik).");
        law("glues-body-sections tests the sheaf condition for chart-wise constant sections s_i: they glue iff s_i = s_j o phi_ij on every overlap; restriction is pullback along the transition.");
    }
}
