package algebra.concrete;

import mathematics.geometry.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** A3/E3: spin manifolds by exact rational atlases (metric, frames, spin lifts), the spin connection, Dirac operator, Lichnerowicz identity and local heat densities. */
public final class SpinGeometryAlgebra extends ConcreteAlgebra<ChartAtlas> {
    public SpinGeometryAlgebra(ConcreteMathematics m) {
        super(carrier("SpinAtlas(Q)",ChartAtlas.class,"Rational atlas of a Riemannian spin manifold: charts with metric and orthonormal frame, rational transitions with Clifford spin lifts (dimension<=4)",a->true),m.unit);
        constant("round-s2",GeometryExamples.sphere(false,false));
        constant("round-s2-flipped-lift",GeometryExamples.sphere(true,false));
        constant("round-s2-wrong-rotor",GeometryExamples.sphere(false,true));
        unary("flat-torus",m.finiteVectors.algebra(),algebra(),true,v->{int[] e=ints(v); if(e.length<1||e.length>3) throw MathFailure.undefined("1..3 spin-structure signs"); for(int x:e) if(x!=1&&x!=-1) throw MathFailure.undefined("Spin-structure signs must be +-1"); return GeometryExamples.flatTorus(e.length,e);});
        unary("dimension",algebra(),m.naturals.algebra(),false,a->nat(a.dimension()));
        unary("chart-count",algebra(),m.naturals.algebra(),false,a->nat(a.charts().size()));
        unary("transitions-invertible",algebra(),m.booleans.algebra(),true,ChartAtlas::inverseTransitions);
        unary("coordinate-cocycle",algebra(),m.booleans.algebra(),true,a->a.coordinateCocycleFailures().isEmpty());
        unary("metric-compatible",algebra(),m.booleans.algebra(),true,a->a.metricFailures().isEmpty());
        unary("frames-orthonormal",algebra(),m.booleans.algebra(),true,a->a.frameFailures().isEmpty());
        unary("spin-lifts-valid",algebra(),m.booleans.algebra(),true,a->a.liftFailures().isEmpty());
        unary("spin-cocycle",algebra(),m.booleans.algebra(),true,a->a.spinCocycleFailures().isEmpty());
        unary("spin-cocycle-failure-count",algebra(),m.naturals.algebra(),true,a->nat(a.spinCocycleFailures().size()));
        unary("lift-norms-certified",algebra(),m.booleans.algebra(),true,a->{for(ChartAtlas.Transition t:a.transitions()) if(!a.liftNormCertified(t)) return false; return true;});
        unary("tangent-bundle-cocycle",algebra(),m.booleans.algebra(),true,a->a.bundleCocycleFailures(a.tangentCocycle()).isEmpty());
        unary("clifford-compatible",algebra(),m.booleans.algebra(),true,a->{SpinDirac s=new SpinDirac(a); for(int c=0;c<a.charts().size();c++) if(!s.cliffordCompatible(c)) return false; return true;});
        unary("connection-is-bivector",algebra(),m.booleans.algebra(),true,a->{SpinDirac s=new SpinDirac(a); for(int c=0;c<a.charts().size();c++) if(!s.connectionIsBivector(c)) return false; return true;});
        unary("dirac-symbol-is-metric",algebra(),m.booleans.algebra(),true,a->{SpinDirac s=new SpinDirac(a); for(int c=0;c<a.charts().size();c++) if(!s.symbolIsMetric(c)) return false; return true;});
        unary("lichnerowicz",algebra(),m.booleans.algebra(),true,a->{SpinDirac s=new SpinDirac(a); for(int c=0;c<a.charts().size();c++) if(!s.lichnerowicz(c)) return false; return true;});
        unary("dirac-covariant",algebra(),m.booleans.algebra(),true,a->{SpinDirac s=new SpinDirac(a); for(ChartAtlas.Transition t:a.transitions()) if(!s.covariant(t)) return false; return true;});
        binary("scalar-curvature-at",algebra(),m.finiteVectors.algebra(),m.rationals.algebra(),true,(a,v)->{int c=chart(a,v); return a.scalarCurvature(c).evaluate(point(a,v));});
        binary("heat-densities-at",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(a,v)->{int c=chart(a,v); RationalVector p=point(a,v); RationalFunction[] h=new SpinDirac(a).heatDensities(c); Rational[] r=new Rational[h.length]; for(int i=0;i<r.length;i++) r[i]=h[i].evaluate(p); return vector(r);});
        binary("chart-area-over-pi",algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(a,c)->{Rational r=new SpinDirac(a).chartAreaOverPi(index(c,a.charts().size()-1)); if(r==null) throw MathFailure.undefined("Chart metric is not a radial conformal factor P(u)/(c(1+u)^k)"); return r;});
        unary("integrated-heat-coefficients",algebra(),m.finiteVectors.algebra(),true,SpinGeometryAlgebra::integrated);
        unary("post-fold-spin-support",m.finiteVectors.algebra(),m.ccdrFinitePaths.session98.extension,true,v->{ int d=v.get(0).numerator().intValueExact(); int s=v.get(d).numerator().intValueExact(); if(d<5||d>11||v.dimension()!=d+1+s) throw mathematics.core.MathFailure.invalid("argument [d, p_1..p_(d-1), s, axes]");
            mathematics.numbers.Rational[] p=new mathematics.numbers.Rational[d-1]; for(int i=0;i<d-1;i++) p[i]=v.get(1+i); int[] ax=new int[s]; for(int i=0;i<s;i++) ax[i]=v.get(d+1+i).numerator().intValueExact(); return mathematics.jordan.AlgebraExtensionScopes.spinSupport(p,ax); });
        law("Session 98: post-fold-spin-support: the compact factor T^m of the post-fold carrier has 2^m spin structures; Dirac atlases stay dimension <= 4.");
        law("Atlases are exact: transition maps, metrics, frames and spin lifts are rational (Clifford-valued) functions; transitions-invertible, coordinate-cocycle, metric-compatible (g_i = J^T g_j J), frames-orthonormal and tangent-bundle-cocycle are symbolic identities, never sampled.");
        law("A spin lift L of the frame change Lambda must satisfy L gamma^a L^{-1} = Lambda^a_b gamma^b (twisted adjoint) with L L~ = +1 certified on the connected overlap; spin-cocycle checks L_jk L_ij = +L_ik on every triple. The flipped-lift and wrong-rotor constants are the negative controls.");
        law("dirac-covariant verifies D_j = L D_i L^{-1} under the coordinate change for every transition; lichnerowicz verifies D^2 = nabla*nabla + R/4 exactly in every chart; heat-densities-at returns a_0, a_2 = R/6 - R/4 (times rank) and a_4 at a point in chart coordinates (chart index first).");
        law("integrated-heat-coefficients integrates constant densities over the chart whose conformal factor is radial P(u)/(c(1+u)^k) (exact area by partial fractions), under the recorded hypothesis that this chart covers the manifold up to a null set; otherwise the operation fails rather than guessing.");
    }
    static int chart(ChartAtlas a,RationalVector v) { if(v.dimension()!=a.dimension()+1) throw MathFailure.undefined("Point must be (chart, x_1..x_d)"); return index(BigInteger.valueOf(integer(v.get(0))),a.charts().size()-1); }
    static RationalVector point(ChartAtlas a,RationalVector v) { Rational[] r=new Rational[a.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i+1); return vector(r); }
    static RationalVector integrated(ChartAtlas a) { SpinDirac s=new SpinDirac(a); RationalFunction[] h=s.heatDensities(0); for(RationalFunction f:h) if(!f.isConstant()) throw MathFailure.undefined("Heat densities are not constant; no closed integration"); for(int c=1;c<a.charts().size();c++) { RationalFunction[] o=s.heatDensities(c); for(int i=0;i<h.length;i++) if(!o[i].sameAs(h[i])) throw MathFailure.undefined("Densities differ between charts"); }
        Rational area=s.chartAreaOverPi(0); if(area==null) throw MathFailure.undefined("Chart 0 is not radial conformal"); Rational[] r=new Rational[h.length]; for(int i=0;i<r.length;i++) r[i]=h[i].constantValue().multiply(area).divide(Rational.of(4)); return vector(r); }
}
