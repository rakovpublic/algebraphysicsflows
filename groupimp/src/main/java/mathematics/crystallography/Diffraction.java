package mathematics.crystallography;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import java.io.Serializable;
import java.util.*;

/**
 * Kinematic diffraction with exact phases. Conventions: reciprocal vectors h are integral rows in the reciprocal basis of the
 * structure lattice, the phase of site x is exp(2 pi i h.x) (an exact root of unity in Q(zeta_N), N = lcm of denominators of h.x),
 * s^2 = (sin theta / lambda)^2 = h G^-1 h^T / 4 and Bragg's law reads sin^2 theta = lambda^2 h G^-1 h^T / 4. No Lorentz, polarisation,
 * absorption, Debye-Waller or profile factors are applied: these are not part of the implemented exact kinematic model.
 */
public final class Diffraction {
    private Diffraction() { }
    public enum Modality { XRAY, NEUTRON, ELECTRON }
    /**
     * Typed scattering model: per-species scattering weight as an exact polynomial in s^2. Neutron weights (nuclear scattering
     * lengths) must be s-independent (constant polynomials); X-ray and electron form factors may depend on s^2 (user-supplied exact
     * truncations/tabulations; tabulated Gaussian form factors are not exact and are not built in).
     */
    public static final class ScatteringModel implements Serializable {
        private static final long serialVersionUID=1L;
        private final Modality modality; private final SortedMap<String,Polynomial> weights;
        public ScatteringModel(Modality modality,Map<String,Polynomial> weights) {
            if(modality==null || weights==null || weights.isEmpty()) throw MathFailure.invalid("Scattering model needs a modality and species weights");
            for(Map.Entry<String,Polynomial> e:weights.entrySet()) { if(e.getKey()==null || e.getValue()==null) throw MathFailure.invalid("null species or weight");
                if(modality==Modality.NEUTRON && e.getValue().degree()>0) throw MathFailure.invalid("Neutron nuclear scattering lengths are independent of s"); }
            this.modality=modality; this.weights=Collections.unmodifiableSortedMap(new TreeMap<>(weights));
        }
        public static ScatteringModel constant(Modality m,Map<String,Rational> w) { Map<String,Polynomial> p=new TreeMap<>(); for(Map.Entry<String,Rational> e:w.entrySet()) p.put(e.getKey(),new Polynomial(e.getValue())); return new ScatteringModel(m,p); }
        public Modality modality() { return modality; }
        public SortedMap<String,Polynomial> weights() { return weights; }
        public Rational weight(String species,Rational s2) { Polynomial p=weights.get(species); if(p==null) throw MathFailure.undefined("No scattering weight for species "+species); return p.evaluate(s2); }
        @Override public boolean equals(Object o) { return o instanceof ScatteringModel && modality==((ScatteringModel)o).modality && weights.equals(((ScatteringModel)o).weights); }
        @Override public int hashCode() { return modality.hashCode()*31+weights.hashCode(); }
        @Override public String toString() { return modality+weights.toString(); }
    }
    /** A structure together with a scattering model (the input of structure-factor operations). */
    public static final class Experiment implements Serializable {
        private static final long serialVersionUID=1L;
        private final CrystalStructure structure; private final ScatteringModel model;
        public Experiment(CrystalStructure structure,ScatteringModel model) { if(structure==null || model==null) throw MathFailure.invalid("Experiment needs a structure and a model");
            for(CrystalStructure.Site s:structure.sites()) if(!model.weights().containsKey(s.species())) throw MathFailure.invalid("Model lacks species "+s.species());
            this.structure=structure; this.model=model; }
        public CrystalStructure structure() { return structure; }
        public ScatteringModel model() { return model; }
        @Override public boolean equals(Object o) { return o instanceof Experiment && structure.equals(((Experiment)o).structure) && model.equals(((Experiment)o).model); }
        @Override public int hashCode() { return structure.hashCode()*31+model.hashCode(); }
        @Override public String toString() { return "Experiment("+model.modality()+", "+structure.siteCount()+" sites)"; }
    }
    /** Diffraction geometry: lattice, exact wavelength^2 and optional incident wavevector k0 (reciprocal fractional, cycles). */
    public static final class Geometry implements Serializable {
        private static final long serialVersionUID=1L; final Lattice lattice; final Rational lambda2; final Rational[] k0;
        public Geometry(Lattice lattice,Rational lambdaSquared,RationalVector incident) {
            if(lattice==null || lambdaSquared==null || lambdaSquared.signum()<=0) throw MathFailure.invalid("lattice and positive lambda^2 required"); this.lattice=lattice; this.lambda2=lambdaSquared;
            if(incident!=null) { if(incident.dimension()!=3) throw MathFailure.invalid("k0 needs 3 components"); Rational[] k=Cx.arr(incident);
                if(!Cx.form(k,lattice.gStar(),k).multiply(lambdaSquared).equals(Rational.ONE)) throw MathFailure.invalid("|k0|^2 must equal 1/lambda^2 (cycles convention)"); this.k0=k; } else this.k0=null; }
        public Lattice lattice() { return lattice; }
        public Rational wavelengthSquared() { return lambda2; }
        public Rational braggSinSquared(RationalVector h) { return Diffraction.braggSinSquared(lattice,Cx.arr(h),lambda2); }
        public boolean onEwaldSphere(RationalVector g) { if(k0==null) throw MathFailure.undefined("no incident wavevector"); Rational[] x=Cx.arr(g); if(!Cx.isInteger(x)) throw MathFailure.invalid("g must be a reciprocal-lattice vector"); return Diffraction.onEwaldSphere(lattice,k0,x); }
        public List<RationalVector> reflections() { List<RationalVector> r=new ArrayList<>(); for(Rational[] h:Diffraction.reflections(lattice,Rational.of(4).divide(lambda2))) r.add(Cx.vec(h)); return r; }
        @Override public boolean equals(Object o) { return o instanceof Geometry && lattice.equals(((Geometry)o).lattice) && lambda2.equals(((Geometry)o).lambda2) && Arrays.equals(k0,((Geometry)o).k0); }
        @Override public int hashCode() { return lattice.hashCode()*31+lambda2.hashCode(); }
        @Override public String toString() { return "Geometry(lambda^2="+lambda2+(k0==null?"":", k0="+Cx.str(k0))+")"; }
    }
    static RationalCyclotomic rootOfUnity(int n,Rational exponentCycles) {
        Rational f=Cx.frac(exponentCycles).multiply(Rational.of(n)); if(!Cx.isInteger(f)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"phase order mismatch");
        return RationalCyclotomic.zeta(n).pow(f.numerator().longValueExact());
    }
    static int order(Rational... phases) { long n=Cx.denominatorLcm(phases); if(n>4096) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"phase order "+n+" exceeds the supported cyclotomic order 4096"); return (int)n; }
    public static Rational sSquared(Lattice l,Rational[] h) { return Cx.form(h,l.gStar(),h).divide(Rational.of(4)); }
    /** F(h) = sum_j occ_j f_j(s^2) exp(2 pi i h.x_j), exactly in Q(zeta_N). */
    public static RationalCyclotomic structureFactor(Experiment e,Rational[] h) {
        if(h==null || h.length!=3 || !Cx.isInteger(h)) throw MathFailure.invalid("Reflection must be an integral triple");
        List<CrystalStructure.Site> s=e.structure().sites(); Rational[] ph=new Rational[s.size()]; for(int i=0;i<ph.length;i++) ph[i]=Cx.dot(h,s.get(i).x());
        int n=order(ph); Rational s2=sSquared(e.structure().lattice(),h); RationalCyclotomic f=RationalCyclotomic.zero(n);
        for(int i=0;i<ph.length;i++) f=f.add(rootOfUnity(n,ph[i]).scale(s.get(i).occupancy().multiply(e.model().weight(s.get(i).species(),s2))));
        return f;
    }
    /** |F(h)|^2 = F conj(F); rational whenever the phase order N divides 4 or 6 (and in general when the value happens to be rational). */
    public static RationalCyclotomic intensity(Experiment e,Rational[] h) { RationalCyclotomic f=structureFactor(e,h); return f.multiply(f.conjugate()); }
    /** d^2 = 1 / (h G^-1 h^T); undefined for h = 0. */
    public static Rational dSpacingSquared(Lattice l,Rational[] h) { Rational q=Cx.form(h,l.gStar(),h); if(q.signum()==0) throw MathFailure.undefined("d-spacing undefined for h = 0"); return Rational.ONE.divide(q); }
    /** sin^2 theta from Bragg's law with wavelength^2 given exactly; undefined when no Bragg angle exists (sin^2 theta > 1). */
    public static Rational braggSinSquared(Lattice l,Rational[] h,Rational lambdaSquared) {
        if(lambdaSquared.signum()<=0) throw MathFailure.invalid("lambda^2 must be positive");
        Rational v=lambdaSquared.multiply(Cx.form(h,l.gStar(),h)).divide(Rational.of(4)); if(v.signum()==0) throw MathFailure.undefined("h = 0 has no Bragg angle"); if(v.compareTo(Rational.ONE)>0) throw MathFailure.undefined("Reflection is outside the limiting sphere (sin^2 theta > 1)"); return v;
    }
    /** Ewald condition |k0 + g|^2 = |k0|^2 (reciprocal fractional coordinates, cycles convention), i.e. 2 k0.g + g.g = 0. */
    public static boolean onEwaldSphere(Lattice l,Rational[] k0,Rational[] g) { Rational[][] gs=l.gStar(); Rational[] k=Cx.add(k0,g); return Cx.form(k,gs,k).equals(Cx.form(k0,gs,k0)); }
    /** Scattering vector q = k - k0 must be a reciprocal-lattice vector: returns k - k0 when integral. */
    public static Rational[] scatteringVector(Rational[] k0,Rational[] k) { Rational[] q=Cx.sub(k,k0); if(!Cx.isInteger(q)) throw MathFailure.undefined("k - k0 is not a reciprocal-lattice vector"); return q; }
    /** All nonzero integral h with h G^-1 h^T <= bound (sorted by length, then lexicographically). */
    public static List<Rational[]> reflections(Lattice l,Rational bound) { List<Rational[]> r=Cx.shortVectors(l.gStar(),bound,false); final Rational[][] gs=l.gStar();
        r.sort((a,b)->{ int c=Cx.form(a,gs,a).compareTo(Cx.form(b,gs,b)); return c!=0?c:Cx.key(a).compareTo(Cx.key(b)); }); return r; }
    /**
     * Powder line list within the limiting sphere: rows [h G^-1 h^T, sin^2 theta, multiplicity, sum of |F|^2 over the shell] for every
     * distinct d-spacing, with lambda^2 exact. Requires rational intensities. Finite, exact; no profile or Lorentz-polarisation factors.
     */
    public static RationalMatrix powderPattern(Experiment e,Rational lambdaSquared) {
        Lattice l=e.structure().lattice(); Rational bound=Rational.of(4).divide(lambdaSquared); Rational[][] gs=l.gStar();
        TreeMap<Rational,Rational[]> shells=new TreeMap<>();
        for(Rational[] h:reflections(l,bound)) { Rational q=Cx.form(h,gs,h); Rational i=intensity(e,h).toRational();
            Rational[] acc=shells.get(q); if(acc==null) { acc=new Rational[]{q,lambdaSquared.multiply(q).divide(Rational.of(4)),Rational.ZERO,Rational.ZERO}; shells.put(q,acc); }
            acc[2]=acc[2].add(Rational.ONE); acc[3]=acc[3].add(i); }
        if(shells.isEmpty()) throw MathFailure.undefined("No reflections inside the limiting sphere");
        return Cx.mat(shells.values().toArray(new Rational[0][]));
    }
    /** Finite-crystal (N1 x N2 x N3 block) amplitude A(k) = F(k) * prod_i sum_{n<N_i} exp(2 pi i k_i n) for rational k; exact in Q(zeta_M). */
    public static RationalCyclotomic finiteCrystalAmplitude(Experiment e,Rational[] k,int[] blocks) {
        if(blocks==null || blocks.length!=3) throw MathFailure.invalid("three block sizes required"); long cells=1; for(int b:blocks) { if(b<1) throw MathFailure.invalid("block sizes must be positive"); cells*=b; } if(cells>4096) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"finite crystal larger than 4096 cells");
        List<CrystalStructure.Site> s=e.structure().sites(); List<Rational> ph=new ArrayList<>(); for(CrystalStructure.Site x:s) ph.add(Cx.dot(k,x.x())); ph.addAll(Arrays.asList(k));
        int n=order(ph.toArray(new Rational[0])); Rational s2=Cx.form(k,e.structure().lattice().gStar(),k).divide(Rational.of(4));
        RationalCyclotomic f=RationalCyclotomic.zero(n); for(int i=0;i<s.size();i++) f=f.add(rootOfUnity(n,ph.get(i)).scale(s.get(i).occupancy().multiply(e.model().weight(s.get(i).species(),s2))));
        for(int a=0;a<3;a++) { RationalCyclotomic g=RationalCyclotomic.zero(n); for(int m=0;m<blocks[a];m++) g=g.add(rootOfUnity(n,k[a].multiply(Rational.of(m)))); f=f.multiply(g); }
        return f;
    }
}
