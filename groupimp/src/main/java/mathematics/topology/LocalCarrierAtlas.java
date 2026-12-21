package mathematics.topology;

import java.io.Serializable;
import java.util.*;

/**
 * Session 100 (T8143-T8148, Rule 196): carrier of {@code EquivariantLocalCarrierDescentAlgebra}. A P7 local-carrier atlas names a set of the S99 P7 complexes (indices into the
 * Session 91 complex list) whose OG+(5,10) fibres and native polar transports form the charts; every chart carries its provenance. The atlas holds no local Q datum: Q data are
 * computed by the descent theory from native holonomy only, and an absent datum stays absent (the carrier cannot store an assigned plane).
 */
public final class LocalCarrierAtlas implements Serializable {
    private static final long serialVersionUID = 1L;
    public final String id; public final int[] complexes; public final String provenance; public final int totalComplexes;
    public LocalCarrierAtlas(String id, int[] complexes, int totalComplexes, String provenance) { this.id = id; this.complexes = complexes.clone(); this.totalComplexes = totalComplexes; this.provenance = provenance; }
    public boolean isValid() { if (id == null || id.isEmpty() || provenance == null || provenance.isEmpty() || complexes.length == 0) return false; Set<Integer> s = new HashSet<>();
        for (int c : complexes) { if (c < 0 || c >= totalComplexes || !s.add(c)) return false; } for (int i = 1; i < complexes.length; i++) if (complexes[i] <= complexes[i - 1]) return false; return true; }
    public boolean full() { return complexes.length == totalComplexes; }
    public LocalCarrierAtlas without(int c) { int[] o = Arrays.stream(complexes).filter(x -> x != c).toArray(); return new LocalCarrierAtlas(id + "-minus-" + c, o, totalComplexes, provenance + "; diagnostic sub-atlas without complex " + c); }
    public LocalCarrierAtlas restrict(int[] cs) { int[] o = cs.clone(); Arrays.sort(o); return new LocalCarrierAtlas(id + "-sub" + Arrays.toString(o).replace(" ", ""), o, totalComplexes, provenance + "; sub-atlas"); }
    @Override public boolean equals(Object o) { return o instanceof LocalCarrierAtlas && ((LocalCarrierAtlas) o).id.equals(id) && Arrays.equals(((LocalCarrierAtlas) o).complexes, complexes); }
    @Override public int hashCode() { return Objects.hash(id, Arrays.hashCode(complexes)); }
    @Override public String toString() { return "LocalCarrierAtlas[" + id + ", " + complexes.length + " complexes]"; }
}
