package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Periodic crystal structure: a lattice plus a finite motif of sites with exact rational fractional coordinates in [0,1)^3,
 * a species label (opaque data, no chemistry assumed) and occupancy in (0,1]. Sites at the same position must have distinct
 * species and total occupancy at most 1 (substitutional disorder). Equality is exact set equality of the reduced motif and lattice.
 */
public final class CrystalStructure implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class Site implements Serializable {
        private static final long serialVersionUID=1L;
        private final String species; private final Rational[] x; private final Rational occupancy;
        public Site(String species,RationalVector position,Rational occupancy) { this(species,Cx.arr(position),occupancy); }
        Site(String species,Rational[] pos,Rational occ) {
            if(species==null || species.trim().isEmpty()) throw MathFailure.invalid("Site species label must be nonempty");
            if(pos==null || pos.length!=3) throw MathFailure.invalid("Site position must have 3 fractional coordinates");
            for(Rational r:pos) if(r==null) throw MathFailure.invalid("null coordinate");
            if(occ==null || occ.signum()<=0 || occ.compareTo(Rational.ONE)>0) throw MathFailure.invalid("Occupancy must lie in (0,1]");
            this.species=species; this.x=Cx.frac(pos); this.occupancy=occ;
        }
        public String species() { return species; }
        public RationalVector position() { return Cx.vec(x); }
        Rational[] x() { return x.clone(); }
        public Rational occupancy() { return occupancy; }
        String key() { return Cx.key(x)+"|"+species+"|"+occupancy; }
        @Override public boolean equals(Object o) { return o instanceof Site && key().equals(((Site)o).key()); }
        @Override public int hashCode() { return key().hashCode(); }
        @Override public String toString() { return species+"@"+Cx.str(x)+(occupancy.equals(Rational.ONE)?"":"*"+occupancy); }
    }
    private final Lattice lattice; private final List<Site> sites;
    public CrystalStructure(Lattice lattice,List<Site> sites) {
        if(lattice==null) throw MathFailure.invalid("Crystal structure needs a lattice");
        if(sites==null || sites.isEmpty()) throw MathFailure.invalid("Crystal structure needs at least one site");
        Map<String,Site> m=new TreeMap<>(); Map<String,Rational> occ=new HashMap<>(); Set<String> speciesAt=new HashSet<>();
        for(Site s:sites) { if(s==null) throw MathFailure.invalid("null site"); String p=Cx.key(s.x);
            if(!speciesAt.add(p+"|"+s.species)) throw MathFailure.invalid("Duplicate species "+s.species+" at "+p);
            Rational t=occ.getOrDefault(p,Rational.ZERO).add(s.occupancy); if(t.compareTo(Rational.ONE)>0) throw MathFailure.invalid("Total occupancy exceeds 1 at "+p); occ.put(p,t); m.put(s.key(),s); }
        this.lattice=lattice; this.sites=Collections.unmodifiableList(new ArrayList<>(m.values()));
    }
    public Lattice lattice() { return lattice; }
    public List<Site> sites() { return sites; }
    public int siteCount() { return sites.size(); }
    /** Generate all symmetry-equivalent sites of the motif under a space group (orbit union, modulo Z^3). */
    public CrystalStructure expand(SpaceGroup g) {
        if(!g.isCompatibleWith(lattice)) throw MathFailure.undefined("Space group does not preserve the lattice metric");
        Map<String,Site> m=new LinkedHashMap<>();
        for(Site s:sites) for(Rational[] y:g.orbit(s.x)) { Site t=new Site(s.species,y,s.occupancy); m.put(t.key(),t); }
        return new CrystalStructure(lattice,new ArrayList<>(m.values()));
    }
    /** Exact invariance: every representative maps the motif onto itself (species and occupancy preserved). */
    public boolean isInvariantUnder(SpaceGroup g) {
        Set<String> keys=new HashSet<>(); for(Site s:sites) keys.add(s.key());
        for(SymmetryOperation o:g.representatives()) for(Site s:sites) if(!keys.contains(new Site(s.species,o.apply(s.x),s.occupancy).key())) return false;
        return g.isCompatibleWith(lattice);
    }
    /** Translation equivalence: there is t with motif + t = other motif (mod Z^3) on the same lattice; returns t or null. */
    public RationalVector translationTo(CrystalStructure other) {
        if(!lattice.equals(other.lattice) || sites.size()!=other.sites.size()) return null;
        Set<String> target=new HashSet<>(); for(Site s:other.sites) target.add(s.key()); Site s0=sites.get(0);
        for(Site c:other.sites) { if(!c.species.equals(s0.species) || !c.occupancy.equals(s0.occupancy)) continue; Rational[] t=Cx.frac(Cx.sub(c.x,s0.x)); boolean ok=true;
            for(Site s:sites) if(!target.contains(new Site(s.species,Cx.add(s.x,t),s.occupancy).key())) { ok=false; break; }
            if(ok) return Cx.vec(t); }
        return null;
    }
    /** Periodic supercell with integral basis columns S (det != 0): |det S| copies of the motif. */
    public CrystalStructure supercell(RationalMatrix s) {
        Rational[][] m=Cx.arr(s); Lattice l=lattice.supercell(s); Rational[][] mi=Cx.inv(m); List<Site> out=new ArrayList<>();
        for(Rational[] n:quotientRepresentatives(m)) for(Site site:sites) out.add(new Site(site.species,Cx.mul(mi,Cx.add(site.x,n)),site.occupancy));
        return new CrystalStructure(l,out);
    }
    /** Exact representatives of Z^3 / S Z^3 (the quotient of a lattice by a sublattice/supercell with integral basis S). */
    public static List<RationalVector> latticeQuotient(RationalMatrix s) { Rational[][] m=Cx.arr(s); Cx.requireSquare(m,3,"supercell matrix"); if(!Cx.isInteger(m)) throw MathFailure.invalid("supercell matrix must be integral"); List<RationalVector> r=new ArrayList<>(); for(Rational[] v:quotientRepresentatives(m)) r.add(Cx.vec(v)); return r; }
    /** Representatives of Z^3 / S Z^3 via Smith form L S R = D: n = L^-1 y with 0 <= y_i < d_i (capped at 100000). */
    static List<Rational[]> quotientRepresentatives(Rational[][] s) {
        List<IntegerMatrix> sm=Cx.toInt(s).smithDecomposition(); Rational[][] l=Cx.fromInt(sm.get(0)),d=Cx.fromInt(sm.get(1)); Rational[][] li=Cx.inv(l);
        long[] di=new long[3]; long total=1; for(int i=0;i<3;i++) { if(d[i][i].signum()==0) throw MathFailure.undefined("Supercell matrix is singular"); di[i]=Cx.abs(d[i][i]).numerator().longValueExact(); total*=di[i]; if(total>100000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"quotient larger than 100000"); }
        List<Rational[]> out=new ArrayList<>();
        for(long a=0;a<di[0];a++) for(long b=0;b<di[1];b++) for(long c=0;c<di[2];c++) out.add(Cx.mul(li,Cx.ints(a,b,c)));
        return out;
    }
    /** Total occupancy weight per species (composition per cell), exact. */
    public SortedMap<String,Rational> composition() { SortedMap<String,Rational> c=new TreeMap<>(); for(Site s:sites) c.put(s.species,c.getOrDefault(s.species,Rational.ZERO).add(s.occupancy)); return c; }
    @Override public boolean equals(Object o) { return o instanceof CrystalStructure && lattice.equals(((CrystalStructure)o).lattice) && sites.equals(((CrystalStructure)o).sites); }
    @Override public int hashCode() { return lattice.hashCode()*31+sites.hashCode(); }
    @Override public String toString() { return "CrystalStructure("+sites+")"; }
}
