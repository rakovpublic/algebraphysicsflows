package mathematics.topology;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.topology.Session57P1Derivation.Data;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Map from Causal Dynamical Triangulation (CDT) geometric data into the DA/O construction (path P1).
 *
 * <p>Session 60 (T1484/T1485): {@link #fromSlabFace(Rational, Rational)} builds the map from actual CDT data: the slab face (a pair of glued 4-simplices of the
 * CDT slab of S^3 x [0, 2]) and the CDT parameter alpha determine the two Gram matrices; their slice normals n give g(n, n) = gamma; the Cayley-Dickson octonions
 * O_gamma use e4 with e4^2 = g(n, n) (the doubling unit is the normal norm); J = L_e4 and colour = Stab_Der(O)(e4); the four-copy carrier and its chiral half M+
 * follow (Session 46-57); the scalar field L = Q(sqrt(-g(n, n))) = Q(|n|) is the field of the unit normal; the colour identification psi and the bridge X over L
 * are derived (Session 59). The map returned by {@link #constructMap()} is Res_{L/Q}(X): M+ (x) L -> Dixon (x) L as a 32 x 32 rational matrix.</p>
 *
 * <p>Supplied inputs: alpha (a free CDT coupling) and the Dixon DA/O target model. Derived: types, normals, gamma, e4, J, colour, carrier, L, psi, X.
 * The legacy constructor (arbitrary matrices, no geometry) defines no map: {@link #constructMap()} is empty and every check returns false.</p>
 */
public final class CDTToDAO_Coupling {

    private final List<RationalMatrix> geometryData;
    private final List<RationalMatrix> daoOccupationBasis;
    private final Rational face, alpha;
    private Data data;
    private Session59P1Derivation.ColourBridge bridge;

    public CDTToDAO_Coupling(List<RationalMatrix> geometryData) {
        this.geometryData = geometryData;
        this.daoOccupationBasis = new ArrayList<>();
        this.face = null; this.alpha = null;
    }
    private CDTToDAO_Coupling(Rational face, Rational alpha) {
        this.face = face; this.alpha = alpha; this.data = Session60P1Derivation.data(face, alpha);
        CDTGluedCarrier.Pair pr = data.f.g.r; List<RationalMatrix> g = new ArrayList<>(); g.add(pr.s.G); g.add(pr.t.G); this.geometryData = Collections.unmodifiableList(g);
        this.bridge = Session59P1Derivation.colourBridge(face, alpha);
        List<RationalMatrix> m = new ArrayList<>(); if (bridge.witness) m.add(bridge.X.restrictionOfScalars()); this.daoOccupationBasis = Collections.unmodifiableList(m);
    }
    /** The geometric coupling for one slab face and CDT parameter alpha (admissible carriers only). */
    public static CDTToDAO_Coupling fromSlabFace(Rational face, Rational alpha) { return new CDTToDAO_Coupling(face, alpha); }

    /** [Res_{L/Q}(X)] (32 x 32 rational; L-linear) when the bridge witness exists; empty for the legacy constructor. */
    public List<RationalMatrix> constructMap() { return daoOccupationBasis; }

    /** [#vertex orders of sigma and tau with the same class(-g(n,n)) and causal type, total #orders]. */
    public int[] relabellingCounts() {
        if (data == null) return new int[]{0, 0};
        CDTGluedCarrier.Pair pr = data.f.g.r; CDTGluedCarrier.Slab sl = CDTGluedCarrier.slab(); int same = 0, tot = 0;
        for (CDTGluedCarrier.Geo g : new CDTGluedCarrier.Geo[]{pr.s, pr.t}) { Rational c0 = Session60P1Derivation.cls(g.gamma.negate());
            for (int[] p : Session60P1Derivation.perms5()) { int[] w = new int[5]; for (int i = 0; i < 5; i++) w[i] = g.verts[p[i]]; tot++;
                try { CDTGluedCarrier.Geo h = CDTGluedCarrier.geo(w, sl.time, alpha); if (h.type == g.type && Session60P1Derivation.cls(h.gamma.negate()).equals(c0)) same++; } catch (RuntimeException ex) { /* degenerate order: counted as not invariant */ } } }
        return new int[]{same, tot};
    }

    /** True when the scalar field class and the causal types are invariant under all 120 vertex orders of both simplices. */
    public boolean isRelabellingInvariant() { int[] c = relabellingCounts(); return c[1] > 0 && c[0] == c[1]; }

    /** True when e4^2 = g(n, n) (J = L_e4 squares to the normal norm), colour = Stab_Der(e4) is 8-dimensional and X intertwines J^ and colour (witness equations). */
    public boolean isOctonionCompatible() {
        if (data == null) return false; CDTGluedCarrier.Oct o = data.f.g.s;
        return o.c.gamma.equals(data.f.g.r.s.gamma) && o.L.multiply(o.L).equals(RationalMatrix.identity(8).scale(o.c.gamma)) && o.colour.size() == 8 && bridge.witnessEquations;
    }

    /** Kernel basis (columns) of Res(X): empty when the coupling is injective. */
    public List<RationalMatrix> computeKernelAndImage() {
        List<RationalMatrix> out = new ArrayList<>(); if (daoOccupationBasis.isEmpty()) return out;
        for (mathematics.linear.RationalVector v : daoOccupationBasis.get(0).nullspace()) { Rational[][] a = new Rational[v.dimension()][1]; for (int i = 0; i < v.dimension(); i++) a[i][0] = v.get(i); out.add(new RationalMatrix(a)); }
        return out;
    }

    Data data() { return data; }
    Session59P1Derivation.ColourBridge bridge() { return bridge; }
    public List<RationalMatrix> getGeometryData() { return geometryData; }
    public List<RationalMatrix> getDaoOccupationBasis() { return daoOccupationBasis; }
}
