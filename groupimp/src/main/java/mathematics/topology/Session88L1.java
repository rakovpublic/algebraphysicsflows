package mathematics.topology;

import java.util.*;

/**
 * Session 88 (T6040, T6044, T6049, T6050): read-only access to the Session 86 L1 relation (graph entailment of P7.STRUCT86.GATE over the v21 typed graph, Session86StructGate.ok).
 * L1 is graph-relative (erratum E1); it is recorded, never used as entailment in Session 88.
 */
public final class Session88L1 {
    private Session88L1() {}
    public static List<String> pool() { return Collections.unmodifiableList(Arrays.asList(Session86StructGate.POOL)); }
    static int mask(Collection<String> atoms) { int m = 0; for (int i = 0; i < Session86StructGate.POOL.length; i++) if (atoms.contains(Session86StructGate.POOL[i])) m |= 1 << i; return m; }
    /** L1 entailment of a set (X23a added when it is part of the base, Variant A). */
    public static boolean l1(Collection<String> atoms, boolean x23aInBase) { Set<String> s = new HashSet<>(atoms); if (x23aInBase) s.add("X23a"); return Session86StructGate.pmt().ok[mask(s)]; }
    /** L1 minimal antichain: Variant B = the 20 S86 sets; Variant A = minimal sets of the 19 non-X23a atoms with X23a forced into the base. */
    public static List<List<String>> antichain(boolean variantA) { Session86StructGate.Pmt P = Session86StructGate.pmt(); String[] POOL = Session86StructGate.POOL; int x = Arrays.asList(POOL).indexOf("X23a"); List<List<String>> out = new ArrayList<>();
        for (int m = 0; m < P.ok.length; m++) { if (variantA) { if ((m & (1 << x)) == 0 || !P.ok[m]) continue; boolean min = true; for (int i = 0; i < POOL.length; i++) if (i != x && (m & (1 << i)) != 0 && P.ok[m & ~(1 << i)]) { min = false; break; } if (!min) continue;
                List<String> s = new ArrayList<>(); for (int i = 0; i < POOL.length; i++) if (i != x && (m & (1 << i)) != 0) s.add(POOL[i]); out.add(s); }
            else if (P.minimal.contains(m)) { List<String> s = new ArrayList<>(); for (int i = 0; i < POOL.length; i++) if ((m & (1 << i)) != 0) s.add(POOL[i]); out.add(s); } }
        // Variant A: remove non-minimal duplicates (sets that contain another listed set)
        if (variantA) { List<List<String>> min = new ArrayList<>(); for (List<String> a : out) { boolean sup = false; for (List<String> b : out) if (b != a && a.containsAll(b) && b.size() < a.size()) sup = true; if (!sup && !min.contains(a)) min.add(a); } out = min; }
        out.sort(Comparator.comparing((List<String> l) -> l.size()).thenComparing(Object::toString)); return out; }
    /** Node count of the Session 86 v21 typed graph (read-only). */
    public static int v21Nodes() { return Session86TypedGraph.spec().nodes().size(); }
    public static long sixMs() { return Session86StructGate.pmt().millis; }
}
