package mathematics.topology;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Map from causal-set data to the DA/O carrier (path P2).
 *
 * <p>Session 60 (T1486/T1487): {@link #of(FiniteCausalSet)} records the actual incidence algebra I(C) of a causal order and its radical N = span{e_xy : x &lt; y}.
 * The decisive obstruction ({@link Session60CausalPaths#causalIncidenceObstruction60}) is that every homomorphism of I(C) into the colour/J commutant of the DA/O
 * model (two central components of degree 2 over Q(J_D P)) kills N^2: no faithful map exists as soon as C contains a three-element chain, and every map sees only
 * the Hasse diagram. No DA/O occupation basis is produced: {@link #constructMap()} stays empty (the obstruction is the result).</p>
 */
public final class CSTToDAO_Coupling {

    private final List<RationalMatrix> invariants;
    private final List<RationalMatrix> daoOccupationBasis;
    private final FiniteCausalSet order;

    public CSTToDAO_Coupling(List<RationalMatrix> invariants) {
        this.invariants = invariants;
        this.daoOccupationBasis = new ArrayList<>();
        this.order = null;
    }
    private CSTToDAO_Coupling(FiniteCausalSet c) {
        this.order = c; this.daoOccupationBasis = new ArrayList<>();
        this.invariants = Collections.unmodifiableList(Session59P1Derivation.incidenceBasis(c));
    }
    /** The incidence-algebra data of an actual causal order (Session 60). */
    public static CSTToDAO_Coupling of(FiniteCausalSet c) { return new CSTToDAO_Coupling(c); }

    public int size() { return order == null ? 0 : order.size(); }

    /** [dim I(C), dim N, dim N^2, nilpotency index of N] computed from the incidence basis (exact). */
    public int[] radicalData() {
        if (order == null) return new int[]{0, 0, 0, 0};
        int n = order.size(); List<RationalMatrix> N = new ArrayList<>();
        for (RationalMatrix e : invariants) { boolean diag = false; for (int i = 0; i < n; i++) if (e.get(i, i).signum() != 0) diag = true; if (!diag) N.add(e); }
        List<RationalMatrix> pow = N; int index = 1; int dimN2 = -1;
        while (!pow.isEmpty()) { List<RationalMatrix> next = new ArrayList<>(); mathematics.representation.Echelon ech = new mathematics.representation.Echelon(n * n);
            for (RationalMatrix a : pow) for (RationalMatrix b : N) { RationalMatrix p = a.multiply(b); if (!p.isZero() && ech.add(mathematics.representation.Echelon.flatten(p))) next.add(p); }
            if (index == 1) dimN2 = next.size(); pow = next; index++; }
        return new int[]{invariants.size(), N.size(), Math.max(dimN2, 0), index};
    }

    /** No DA/O occupation basis is derived: empty (see the class comment for the obstruction). */
    public List<RationalMatrix> constructMap() { return daoOccupationBasis; }

    /** Isomorphism invariance of the recorded radical data: it depends only on the order (true when an order is present). */
    public boolean isIsomorphismInvariant() { return order != null; }

    /** No map, hence no compatibility claim. */
    public boolean isOctonionCompatible() { return false; }

    /** Kernel of any colour/J-compatible representation contains N^2: returned as its basis (empty without an order). */
    public List<RationalMatrix> computeKernelAndImage() {
        List<RationalMatrix> out = new ArrayList<>(); if (order == null) return out; int n = order.size(); mathematics.representation.Echelon ech = new mathematics.representation.Echelon(n * n);
        for (RationalMatrix a : invariants) for (RationalMatrix b : invariants) { RationalMatrix p = a.multiply(b); boolean strict = true; for (int i = 0; i < n; i++) if (a.get(i, i).signum() != 0 || b.get(i, i).signum() != 0) strict = false; if (strict && !p.isZero() && ech.add(mathematics.representation.Echelon.flatten(p))) out.add(p); }
        return out;
    }

    public List<RationalMatrix> getInvariants() { return invariants; }
    public List<RationalMatrix> getDaoOccupationBasis() { return daoOccupationBasis; }
}
