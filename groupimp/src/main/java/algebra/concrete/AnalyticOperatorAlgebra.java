package algebra.concrete;

import mathematics.analytic.*;
import mathematics.calculus.Polynomial;
import mathematics.geometry.ChartAtlas;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** E3/E4: explicit diagonal spectral triples with exact heat/zeta data, certified heat-trace enclosures, torus Poisson duality, Connes distances and certified optimisation. */
public final class AnalyticOperatorAlgebra extends ConcreteAlgebra<SpectralAnalysis.DiagonalSpec> {
    public AnalyticOperatorAlgebra(ConcreteMathematics m,algebra.imp.Algebra<ChartAtlas> atlases) {
        super(carrier("DiagonalSpectrum(Q)",SpectralAnalysis.DiagonalSpec.class,"Spectrum {(m+a, mult(m+a))}_{m>=0} of |D| with a rational shift a>0 and a polynomial multiplicity function",a->true),m.unit);
        constant("sphere-dirac",SpectralAnalysis.sphereDirac());
        binary("diagonal",m.rationals.algebra(),m.polynomials.algebra(),algebra(),true,(a,p)->new SpectralAnalysis.DiagonalSpec("diag(a="+a+")",a,p));
        binary("eigenvalue",algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(s,k)->s.eigenvalue(index(k,1000000)));
        binary("multiplicity",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(s,k)->nat(s.multiplicity(index(k,1000000))));
        binary("heat-expansion",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(s,k)->{List<Rational[]> r=new ArrayList<>(); for(SpectralAnalysis.HeatTerm h:s.heatExpansion(index(k,12))) r.add(new Rational[]{h.exponent,h.rational,h.sqrtPi}); return rows(r,3);});
        binary("zeta-at-nonpositive",algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(s,n)->s.zetaAtNonPositive(index(n,40)));
        unary("zeta-poles",algebra(),m.rectangularMatrices.algebra(),true,s->{List<Rational[]> r=new ArrayList<>(); for(Map.Entry<Integer,Rational> e:s.zetaPoles().entrySet()) r.add(new Rational[]{Rational.of(e.getKey()),e.getValue()}); return rows(r,2);});
        unary("spectral-dimension",algebra(),m.naturals.algebra(),true,s->nat(s.spectralDimension()));
        unary("heat-zeta-consistent",algebra(),m.booleans.algebra(),true,SpectralAnalysis.DiagonalSpec::heatZetaConsistent);
        unary("certificate-status-certified",algebra(),m.booleans.algebra(),false,s->s.certificate().status()!=MathStatus.UNKNOWN&&s.certificate().status()!=MathStatus.INCOMPLETE);
        binary("heat-trace-enclosure",algebra(),m.rationals.algebra(),m.finiteVectors.algebra(),true,(s,t)->interval(s.heatTraceEnclosure(t,terms(t))));
        binary("heat-expansion-enclosure",algebra(),m.rationals.algebra(),m.finiteVectors.algebra(),true,(s,t)->interval(s.heatExpansionValue(t,6)));
        binary("matches-atlas-heat",algebra(),atlases,m.booleans.algebra(),true,(s,a)->{RationalVector c=SpinGeometryAlgebra.integrated(a); List<SpectralAnalysis.HeatTerm> h=s.heatExpansion(4);
            // Tr e^{-tD^2} ~ sum_k a_{2k} t^{k-d/2}; compare the pure-rational coefficients of t^{-1}, t^0, t^1 (d=2)
            Rational[] want=new Rational[3]; for(int i=0;i<3;i++) want[i]=Rational.ZERO; for(SpectralAnalysis.HeatTerm x:h) { if(x.sqrtPi.signum()!=0) return false; int e=integer(x.exponent)+1; if(e>=0&&e<3) want[e]=want[e].add(x.rational); }
            if(c.dimension()<3) return false; for(int i=0;i<3;i++) if(!want[i].equals(c.get(i))) return false; return true;});
        binary("torus-heat-poisson",m.finiteVectors.algebra(),m.rationals.algebra(),m.finiteVectors.algebra(),true,(d,t)->{Rational[] delta=new Rational[d.dimension()]; for(int i=0;i<delta.length;i++) delta[i]=d.get(i); RationalInterval[] r=SpectralAnalysis.torusHeat(delta.length,delta,t,16); return vector(r[0].lo,r[0].hi,r[1].lo,r[1].hi);});
        unary("two-point-distance",m.complexRationals.algebra(),m.finiteVectors.algebra(),true,z->{Object[] r=SpectralAnalysis.twoPointDistance(z.real,z.imaginary); RationalInterval i=(RationalInterval)r[1]; return vector((Rational)r[0],i.lo,i.hi);});
        binary("certified-minimum",m.polynomials.algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(p,v)->optimum(SpectralAnalysis.minimize(p,one(),v.get(0),v.get(1),Rational.of(1,1L<<40)),v));
        binary("certified-maximum-of-reciprocal",m.polynomials.algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(q,v)->optimum(SpectralAnalysis.maximize(one(),q,v.get(0),v.get(1),Rational.of(1,1L<<40)),v));
        law("Spectra are explicit: |D| has eigenvalues m+a (m>=0) with multiplicity P(m+a); zeta(s) = sum P(lambda) lambda^{-s} is a finite combination of Hurwitz zeta functions, so zeta-at-nonpositive (Bernoulli polynomials), zeta-poles (residues) and the heat expansion Tr e^{-tD^2} (Mellin dictionary, terms t^e (rational + sqrtPi*sqrt(pi))) are exact.");
        law("heat-trace-enclosure is rigorous: a finite partial sum with outward-rounded exponentials plus a monotone tail bound; heat-expansion-enclosure evaluates the asymptotic series (a formal object, not a claim about the trace); their comparison is evidence, not proof, of asymptotics.");
        law("matches-atlas-heat compares the spectral heat coefficients with the integrated local Lichnerowicz heat densities of a spin atlas (cross-check between the spectral and geometric routes); torus-heat-poisson returns enclosures of the direct lattice sum and its Poisson-dual sum for a flat torus with spin shift delta.");
        law("two-point-distance returns |z|^2 and an enclosure of the Connes distance 1/|z| for the two-point space; certified-minimum and certified-maximum-of-reciprocal isolate all critical points by exact real-root isolation on [lo,hi] and return value and argument enclosures (exact when rational).");
    }
    /** Number of explicit terms M with t M^2 >= 120 (so the first omitted factor is below e^{-120}); at most 400. */
    static int terms(Rational t) { if(t.signum()<=0) throw MathFailure.undefined("t>0 required"); int M=1; while(M<400&&t.multiply(Rational.of((long)M*M)).compareTo(Rational.of(120))<0) M++; return M; }
    static Polynomial one() { return new Polynomial(new Rational[]{Rational.ONE}); }
    static RationalVector optimum(SpectralAnalysis.Optimum o,RationalVector v) { if(v.dimension()!=2) throw MathFailure.undefined("Interval [lo,hi]"); return vector(o.value.lo,o.value.hi,o.argument.lo,o.argument.hi); }
}
