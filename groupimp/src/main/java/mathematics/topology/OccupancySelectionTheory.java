package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.linear.SymmetricTensorSelection.Spectrum;
import mathematics.numbers.Rational;
import mathematics.topology.S100Results.*;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 100 Block B / D (T8076-T8105, T8131-T8142): the section 3.7.2 occupancy tensor, the spectral selection subspace, source-frame selection, multiplicity strata, the selection-rule
 * comparison (OT4, SF1), the product-region / capacity identity used by CD1, the per-instance hard-core test, the compactification-amount table v2, the source-quoted metric projection
 * (NR1) and the first hit of the trigger surface from an initial datum (E29). Exact rational arithmetic only.
 *
 * <p>Content model: a box region [0, L_1] x ... x [0, L_n] (coordinates declared orthonormal for the spatial metric) carrying p positive-extent sub-boxes with constant density rho_i.
 * The local extent kernel is a declared class: 0 UNIFORM_PIECE_MOMENT (ordinary uniform central second moment of each piece: Mhat = diag(l^2)/sum l^2), 1 SOURCE_FAITHFUL (the window of
 * Q99-3.7.2w is unspecified: U is not computable, only the kernel-independent statements are returned), 2 EVEN_ISOTROPIC (an even rotation-invariant window: Mhat = I/n; the C56
 * counterexample). U_ab = sum_i rho_i vol_i Mhat_i,ab. Zero-measure pieces are excluded with a typed record (Mhat = M / tr M is undefined where tr M = 0).
 */
public final class OccupancySelectionTheory {
    private OccupancySelectionTheory() {}
    static final Rational Z = Rational.ZERO, O = Rational.ONE;
    public static final List<String> OCC_QUOTES = Arrays.asList("Q99-3.7.2s", "Q99-3.7.2a", "Q99-3.7.2w");
    public static final String[] KERNELS = {"UNIFORM_PIECE_MOMENT", "SOURCE_FAITHFUL", "EVEN_ISOTROPIC"};

    // -------------------------------------------------------------------------------------------- content model
    public static final class Piece { public final Rational rho; public final Rational[] lo, hi;
        public Piece(Rational rho, Rational[] lo, Rational[] hi) { this.rho = rho; this.lo = lo.clone(); this.hi = hi.clone(); }
        public Rational[] extents() { Rational[] l = new Rational[lo.length]; for (int i = 0; i < l.length; i++) l[i] = hi[i].subtract(lo[i]); return l; }
        public Rational volume() { Rational v = O; for (Rational x : extents()) v = v.multiply(x); return v; }
        public boolean zeroMeasure() { for (Rational x : extents()) if (x.signum() == 0) return true; return false; } }
    public static final class Model { public final int n, kernel; public final Rational[] L; public final List<Piece> pieces;
        public Model(Rational[] L, int kernel, List<Piece> pieces) { n = L.length; if (n < 1) throw MathFailure.invalid("n >= 1"); for (Rational x : L) if (x.signum() <= 0) throw MathFailure.invalid("region extents positive");
            if (kernel < 0 || kernel > 2) throw MathFailure.invalid("kernel code 0..2"); if (pieces.isEmpty()) throw MathFailure.invalid("at least one piece");
            for (Piece p : pieces) { if (p.lo.length != n || p.hi.length != n) throw MathFailure.invalid("piece dimension"); for (int i = 0; i < n; i++) if (p.lo[i].signum() < 0 || p.hi[i].compareTo(L[i]) > 0 || p.hi[i].compareTo(p.lo[i]) < 0) throw MathFailure.invalid("piece inside region with lo <= hi"); }
            this.L = L.clone(); this.kernel = kernel; this.pieces = Collections.unmodifiableList(new ArrayList<>(pieces)); }
        public boolean signed() { for (Piece p : pieces) if (p.rho.signum() < 0) return true; return false; }
        public boolean uniform() { return pieces.size() == 1 && pieces.get(0).volume().equals(volume(L)); } }
    public static Model uniformBox(Rational[] L) { Rational[] lo = new Rational[L.length]; Arrays.fill(lo, Z); return new Model(L, 0, Collections.singletonList(new Piece(O, lo, L))); }
    public static Rational volume(Rational[] L) { Rational v = O; for (Rational x : L) v = v.multiply(x); return v; }
    /** Boundary (n-1)-area of a box: 2 sum_a prod_{b != a} L_b (for n = 1: two points, area 2). */
    public static Rational boxArea(Rational[] L) { if (L.length == 1) return Rational.of(2); Rational s = Z; for (int a = 0; a < L.length; a++) { Rational p = O; for (int b = 0; b < L.length; b++) if (b != a) p = p.multiply(L[b]); s = s.add(p); } return s.multiply(Rational.of(2)); }
    public static Rational[] drop(Rational[] L, int a) { Rational[] o = new Rational[L.length - 1]; for (int i = 0, j = 0; i < L.length; i++) if (i != a) o[j++] = L[i]; return o; }
    static Rational sq(Rational x) { return x.multiply(x); }

    /** Normalised piece moment Mhat under the declared kernel (null for SOURCE_FAITHFUL). */
    static Rational[][] mhat(int kernel, Rational[] l) { int n = l.length; Rational[][] m = SymmetricTensorSelection.zero(n, n);
        if (kernel == 0) { Rational s = Z; for (Rational x : l) s = s.add(sq(x)); for (int i = 0; i < n; i++) m[i][i] = sq(l[i]).divide(s); return m; }
        if (kernel == 2) { for (int i = 0; i < n; i++) m[i][i] = Rational.of(1, n); return m; } return null; }
    /** U = sum rho_i vol_i Mhat_i over positive-measure pieces (null when the kernel is unspecified). */
    public static Rational[][] tensor(Model m) { if (m.kernel == 1) return null; Rational[][] u = SymmetricTensorSelection.zero(m.n, m.n);
        for (Piece p : m.pieces) { if (p.zeroMeasure()) continue; u = SymmetricTensorSelection.add(u, mhat(m.kernel, p.extents()), p.rho.multiply(p.volume())); } return u; }
    public static Rational sTotal(Model m) { Rational s = Z; for (Piece p : m.pieces) s = s.add(p.rho.multiply(p.volume())); return s; }

    /** Same homogeneous measure and box, different equal-cell presentations of the declared kernel. */
    public static final class UniformRefinement implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        public final Rational content, boundaryArea;
        public final List<Integer> coarseMinAxes, refinedMinAxes;
        public final List<BigInteger> minimumSingleAxisCutsForStrictSelection;
        public final String scope = "DECLARED_UNIFORM_PIECE_MOMENT_ONLY; no source window, native OP19 selector or event";
        private final Rational[][] coarse, refined, withinCellMoment, betweenCellMoment, globalNormalized;
        private final Rational[] extents;
        private final int[] partitions;
        private UniformRefinement(Rational[] lengths, Rational rho, int[] counts) {
            int n = lengths.length;
            if (n < 2 || counts.length != n || rho == null || rho.signum() <= 0) throw MathFailure.invalid("positive homogeneous box with at least two axes and matching refinement counts");
            Rational[] refinedLengths = new Rational[n];
            for (int i = 0; i < n; i++) {
                if (lengths[i] == null || lengths[i].signum() <= 0 || counts[i] <= 0) throw MathFailure.invalid("positive extents and refinement counts");
                refinedLengths[i] = lengths[i].divide(Rational.of(counts[i]));
            }
            extents = lengths.clone();
            partitions = counts.clone();
            content = rho.multiply(volume(extents));
            boundaryArea = boxArea(lengths);
            // Each cell has the same normalized tensor. Its mass is not reused once per cell.
            coarse = SymmetricTensorSelection.add(SymmetricTensorSelection.zero(n,n),mhat(0,lengths),content);
            refined = SymmetricTensorSelection.add(SymmetricTensorSelection.zero(n,n),mhat(0,refinedLengths),content);
            withinCellMoment = SymmetricTensorSelection.zero(n,n);
            betweenCellMoment = SymmetricTensorSelection.zero(n,n);
            var global = SymmetricTensorSelection.zero(n,n);
            for (int i = 0; i < n; i++) {
                var scale = content.multiply(sq(refinedLengths[i])).divide(Rational.of(12));
                withinCellMoment[i][i] = scale;
                // Center variance on m equally spaced points is (m^2-1)/12 in units of a cell width.
                betweenCellMoment[i][i] = scale.multiply(sq(Rational.of(counts[i])).subtract(O));
                global[i][i] = withinCellMoment[i][i].add(betweenCellMoment[i][i]);
            }
            var factor = content.divide(SymmetricTensorSelection.trace(global));
            globalNormalized = SymmetricTensorSelection.add(SymmetricTensorSelection.zero(n,n),global,factor);
            coarseMinAxes = minDiagonal(coarse);
            refinedMinAxes = minDiagonal(refined);
            List<BigInteger> cuts = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                Rational minOther = lengths[(i+1)%n];
                for (int j = 0; j < n; j++) if (i != j && lengths[j].compareTo(minOther) < 0) minOther = lengths[j];
                var ratio = lengths[i].divide(minOther);
                cuts.add(ratio.numerator().divide(ratio.denominator()).add(BigInteger.ONE));
            }
            minimumSingleAxisCutsForStrictSelection = List.copyOf(cuts);
            if (!valid()) throw new IllegalStateException("same homogeneous mass must remain the trace of both presentations");
        }
        private static List<Integer> minDiagonal(Rational[][] m) {
            Rational min = m[0][0];
            for (int i = 1; i < m.length; i++) if (m[i][i].compareTo(min) < 0) min = m[i][i];
            List<Integer> axes = new ArrayList<>();
            for (int i = 0; i < m.length; i++) if (min.equals(m[i][i])) axes.add(i);
            return List.copyOf(axes);
        }
        public int dimension() { return extents.length; }
        public Rational extent(int axis) { return extents[axis]; }
        public int partitions(int axis) { return partitions[axis]; }
        public Rational pooledAxisMoment(int axis) { return withinCellMoment[axis][axis].add(betweenCellMoment[axis][axis]); }
        public Rational[][] coarseTensor() { return SymmetricTensorSelection.copy(coarse); }
        public Rational[][] refinedTensor() { return SymmetricTensorSelection.copy(refined); }
        public Rational[][] withinCellMoment() { return SymmetricTensorSelection.copy(withinCellMoment); }
        public Rational[][] betweenCellMoment() { return SymmetricTensorSelection.copy(betweenCellMoment); }
        /** Separate comparison: keep the original window, pool raw moments, then normalize once. */
        public Rational[][] globallyNormalizedTensor() { return SymmetricTensorSelection.copy(globalNormalized); }
        public boolean valid() {
            return extents != null && partitions != null && extents.length == partitions.length
                    && content.signum() > 0 && boundaryArea.signum() > 0
                    && SymmetricTensorSelection.trace(coarse).equals(content) && SymmetricTensorSelection.trace(refined).equals(content)
                    && Arrays.deepEquals(globalNormalized,coarse);
        }
    }

    public static UniformRefinement uniformRefinement(Rational[] lengths, Rational rho, int[] counts) {
        return new UniformRefinement(lengths, rho, counts);
    }

    static Map<String, Object> kernelClaims() { Map<String, Object> k = new LinkedHashMap<>();
        k.put("symmetric", "KERNEL_INDEPENDENT (second moments are symmetric)"); k.put("frame_identity_U_aa", "KERNEL_INDEPENDENT (definition of U_a as the a-a component)");
        k.put("trace_identity_trU_eq_S_total", "KERNEL_INDEPENDENT given tr Mhat = 1 on the support (normalisation of Q99-3.7.2w)"); k.put("chi_eq_trU_over_capacity", "KERNEL_INDEPENDENT given the trace identity (C40)");
        k.put("psd_positive_measure", "KERNEL_INDEPENDENT (Mhat is a convex combination of PSD moments)");
        k.put("OT4_Mhat_diag_L2_over_sumL2", "KERNEL_DEPENDENT: holds for the ordinary uniform central moment (UNIFORM_PIECE_MOMENT); evenness alone is insufficient (EVEN_ISOTROPIC gives I/n) (C56)");
        k.put("E_min_and_q_sel", "KERNEL_DEPENDENT through U; defined for every kernel once U and g are given"); return k; }

    public static S100Results.OccupancyTensorResult occupancy(String op, Model m) { Rational[][] u = tensor(m); Rational s = sTotal(m); List<Integer> excl = new ArrayList<>(); for (int i = 0; i < m.pieces.size(); i++) if (m.pieces.get(i).zeroMeasure()) excl.add(i);
        String branch = m.signed() ? "SIGNED" : "POSITIVE_MEASURE"; CertifiedResult.C c = CertifiedResult.c().put("n", m.n).put("kernel", KERNELS[m.kernel]).put("measure_branch", branch).put("S_total", s)
                .put("excluded_zero_measure_pieces", excl).put("zero_moment_locus", "Mhat undefined where tr M = 0: zero-measure pieces excluded, no default tensor").put("kernel_claims", kernelClaims());
        if (u == null) return new S100Results.OccupancyTensorResult(op, DerivationProvenance.CONDITIONAL, "OCCUPANCY_TENSOR_NOT_COMPUTABLE[SOURCE_FAITHFUL kernel: the window of Q99-3.7.2w is unspecified; kernel-independent claims only]",
                Arrays.asList("content model supplied as a hypothesis (not source data)", "kernel window unspecified by the source"), OCC_QUOTES, c.map(), CertifiedResult.h().na("trace identity").map());
        Rational tr = SymmetricTensorSelection.trace(u); Rational sPos = Z; for (Piece p : m.pieces) if (!p.zeroMeasure()) sPos = sPos.add(p.rho.multiply(p.volume()));
        Spectrum sp = SymmetricTensorSelection.spectrum(SymmetricTensorSelection.identity(m.n), u);
        c.put("U", u).put("trace", tr).put("trace_identity", tr.equals(sPos)).put("symmetric", SymmetricTensorSelection.symmetric(u)).put("inertia_pos_neg_zero", sp.inertia)
                .put("psd", sp.inertia[1] == 0).put("uniform_box", m.uniform());
        String st = "OCCUPANCY_TENSOR[" + KERNELS[m.kernel] + ", " + branch + ", tr U = S_total = " + tr + (tr.equals(sPos) ? "" : " FAILED") + (m.kernel == 2 ? "; EVEN_ISOTROPIC comparator kernel (C56 counterexample)" : "") + "]";
        return new S100Results.OccupancyTensorResult(op, DerivationProvenance.CONDITIONAL, st, Arrays.asList("content model supplied as a hypothesis (not source data)", "kernel class " + KERNELS[m.kernel] + " declared", "box coordinates declared orthonormal for the spatial metric"),
                OCC_QUOTES, c.map(), CertifiedResult.h().put("trace identity", tr.equals(sPos)).put("positive semidefinite on the positive-measure branch", m.signed() || sp.inertia[1] == 0).map()); }

    // -------------------------------------------------------------------------------------------- selection subspace (OT2 / OT3)
    public static SelectionSubspaceResult selection(String op, Rational[][] g, Rational[][] u, String provenanceNote, boolean signed) { if (u == null) return new SelectionSubspaceResult(op, DerivationProvenance.CONDITIONAL,
                "SELECTION_NOT_COMPUTABLE[U not computable: kernel unspecified]", Collections.singletonList(provenanceNote), OCC_QUOTES, CertifiedResult.c().put("metric_sharp_used", true).map(), CertifiedResult.h().na("spectrum").map());
        Spectrum sp = SymmetricTensorSelection.spectrum(g, u); CertifiedResult.C c = CertifiedResult.c();
        c.put("n", sp.n).put("metric_sharp_used", true).put("char_poly_low_to_high", sp.charPoly).put("square_free_part", sp.squareFree).put("gcd_chain_degrees", sp.gcdChainDegrees)
                .put("lambda_min", sp.lambdaMinForm()).put("lambda_min_rational", sp.exact()).put("isolating_interval", "(" + sp.lo + ", " + sp.hi + "]").put("q_sel", sp.multiplicity).put("multiplicity_exact", true)
                .put("diagonalisable_certificate", sp.diagonalisable).put("real_rooted", sp.realRooted).put("inertia_pos_neg_zero", sp.inertia);
        if (sp.exact()) { c.put("e_min_basis", sp.eMin).put("e_min_dimension", sp.eMin.size()); boolean in = true; for (Rational[] v : sp.eMin) in &= SymmetricTensorSelection.inEigenspace(g, u, sp.lambdaMin, v); c.put("e_min_verified", in); }
        boolean neg = sp.inertia[1] > 0; c.put("signed_branch_negative", neg);
        String meaning = neg ? "SIGNED_BRANCH[U indefinite: lambda_min < 0; 'least matter occupancy' not retained as a physical reading]" : "LEAST_OCCUPANCY_READING";
        String st = "E_MIN[q_sel = " + sp.multiplicity + ", lambda_min = " + sp.lambdaMinForm() + ", U# = g^-1 U; " + meaning + "]";
        return new SelectionSubspaceResult(op, DerivationProvenance.CONDITIONAL, st, Arrays.asList(provenanceNote, "spectral statements on the spatial slice (C54)"), OCC_QUOTES, c.map(),
                CertifiedResult.h().put("multiplicity by exact gcd chain", true).put("diagonalisable (square-free part annihilates U#)", sp.diagonalisable).map()); }

    /** Pure tensor consistency and type-boundary check;no source law or execution identity is allocated. */
    static boolean validOccupancyTensor(S100Results.OccupancyTensorResult r) {
        if (r.i("n") < 1 || !Arrays.asList(KERNELS).contains(r.s("kernel")) || !Arrays.asList("SIGNED","POSITIVE_MEASURE").contains(r.s("measure_branch"))) return false;
        if (r.status().startsWith("OCCUPANCY_TENSOR_NOT_COMPUTABLE")) return !r.has("U") && "SOURCE_FAITHFUL".equals(r.s("kernel"));
        if (!r.status().startsWith("OCCUPANCY_TENSOR[") || !(r.certificate().get("U") instanceof Rational[][])) return false;
        Rational[][] u=(Rational[][])r.certificate().get("U");if (u.length!=r.i("n")) return false;
        for (Rational[] row:u) if (row==null || row.length!=u.length) return false;
        Rational tr=SymmetricTensorSelection.trace(u);
        return SymmetricTensorSelection.symmetric(u) && r.z("symmetric") && r.z("trace_identity") && tr.equals(r.q("trace")) && tr.equals(r.q("S_total"));
    }
    /** Recompute actual frame mathematics rather than trust caller-supplied success booleans. */
    static boolean validSourceFrame(SourceFrameSelectionResult r) {
        Object go=r.certificate().get("g"),uo=r.certificate().get("U"),fo=r.certificate().get("frame");
        if (!(go instanceof Rational[][]) || !(uo instanceof Rational[][]) || !(fo instanceof Rational[][])) return false;
        Rational[][] g=(Rational[][])go,u=(Rational[][])uo,f=(Rational[][])fo;int n=g.length;
        if (n<1 || u.length!=n || f.length!=n) return false;
        for (int i=0;i<n;i++) if(g[i]==null||u[i]==null||f[i]==null||g[i].length!=n||u[i].length!=n||f[i].length!=n)return false;
        if (!SymmetricTensorSelection.positiveDefinite(g) || !SymmetricTensorSelection.symmetric(u) || !SymmetricTensorSelection.gOrthonormal(g,f)) return false;
        Rational[] vals=SymmetricTensorSelection.frameValues(u,f);Rational min=vals[0];for(Rational x:vals)if(x.compareTo(min)<0)min=x;
        List<Integer> axes=new ArrayList<>();for(int i=0;i<n;i++)if(vals[i].equals(min))axes.add(i);
        Spectrum sp=SymmetricTensorSelection.spectrum(g,u);boolean eig=SymmetricTensorSelection.eigenframe(u,f),attains=sp.exact()&&min.equals(sp.lambdaMin),bound=sp.exact()?min.compareTo(sp.lambdaMin)>=0:min.compareTo(sp.lo)>0;
        return r.z("frame_g_orthonormal") && r.z("rayleigh_bound_holds")==bound && bound && r.z("eigenframe")==eig
            && r.z("frame_attains_lambda_min")==attains && r.i("q_frame")==axes.size() && r.i("q_sel")==sp.multiplicity
            && r.q("frame_min").equals(min) && r.s("lambda_min").equals(sp.lambdaMinForm()) && Arrays.equals(r.rats("frame_values"),vals) && r.list("argmin_frame_axes").equals(axes)
            && r.s("reading").equals(eig?"EIGENFRAME":"FIXED_SOURCE_FRAME") && r.z("q_frame_identified_with_q_sel")== (eig&&attains&&axes.size()==sp.multiplicity);
    }

    /** S101 C63/C64: absence states are independent; a non-eigenframe may attain lambda_min. */
    public static SourceFrameSelectionResult sourceFrame(String op, Rational[][] g, Rational[][] u, Rational[][] frame, String frameProvenance) { CertifiedResult.C c = CertifiedResult.c().put("readings", Arrays.asList("FIXED_SOURCE_FRAME", "ALL_UNIT_DIRECTIONS", "EIGENFRAME"))
                .put("frame_supplied", frame != null).put("tensor_supplied", u != null);
        if (frame == null || u == null) {
            String missing = frame == null && u == null ? "FRAME_AND_TENSOR_ABSENT" : frame == null ? "SOURCE_FRAME_DATA_ABSENT" : "OCCUPANCY_TENSOR_ABSENT";
            return new SourceFrameSelectionResult(op, DerivationProvenance.CONDITIONAL, missing + "[q_frame NOT_COMPUTABLE; no default frame or tensor]",
                    Collections.singletonList(missing), Arrays.asList("Q99-3.7.1a", "Q99-3.7.2s"), c.map(), CertifiedResult.h().na("frame/tensor selection").map()); }
        if (g == null || g.length == 0 || frame.length != g.length || u.length != g.length) throw MathFailure.invalid("complete spatial frame, metric and tensor dimensions must agree");
        for (int a = 0; a < g.length; a++) if (g[a] == null || u[a] == null || frame[a] == null || g[a].length != g.length || u[a].length != g.length || frame[a].length != g.length)
            throw MathFailure.invalid("square spatial metric/tensor and complete frame required");
        if (!SymmetricTensorSelection.positiveDefinite(g) || !SymmetricTensorSelection.symmetric(u)) throw MathFailure.invalid("positive-definite spatial metric and symmetric tensor required");
        boolean on = SymmetricTensorSelection.gOrthonormal(g, frame);
        if (!on) throw MathFailure.invalid("source frame is not g-orthonormal; Rayleigh comparison requires unit axes");
        // In a g-orthonormal complete frame,the existing bilinear diagonalization test is exactly U*v=lambda*g*v.
        boolean eig = SymmetricTensorSelection.eigenframe(u, frame); Rational[] vals = SymmetricTensorSelection.frameValues(u, frame);
        c.put("g",SymmetricTensorSelection.copy(g)).put("U",SymmetricTensorSelection.copy(u)).put("frame",SymmetricTensorSelection.copy(frame));
        Rational mn = vals[0]; for (Rational x : vals) if (x.compareTo(mn) < 0) mn = x; List<Integer> arg = new ArrayList<>(); for (int a = 0; a < vals.length; a++) if (vals[a].equals(mn)) arg.add(a);
        Spectrum sp = SymmetricTensorSelection.spectrum(g, u); boolean rayleigh = sp.exact() ? mn.compareTo(sp.lambdaMin) >= 0 : mn.compareTo(sp.lo) > 0; boolean attains = sp.exact() && mn.equals(sp.lambdaMin);
        c.put("frame_provenance", frameProvenance).put("frame_g_orthonormal", on).put("frame_values", vals).put("frame_min", mn).put("argmin_frame_axes", arg).put("q_frame", arg.size()).put("q_sel", sp.multiplicity)
                .put("lambda_min", sp.lambdaMinForm()).put("rayleigh_bound_holds", rayleigh).put("frame_attains_lambda_min", attains).put("eigenframe", eig).put("reading", eig ? "EIGENFRAME" : "FIXED_SOURCE_FRAME")
                .put("q_frame_identified_with_q_sel", eig && attains && arg.size() == sp.multiplicity);
        String st = "SOURCE_FRAME_SELECTION[q_frame = " + arg.size() + ", q_sel = " + sp.multiplicity + "; " + (eig ? "eigenframe: frame axes " + (attains ? "span E_min" : "do not attain lambda_min") : "not an eigenframe: frame minimum " + mn + (attains ? " = lambda_min " : " > lambda_min ") + sp.lambdaMinForm() + " (Rayleigh; equality iff an admissible axis lies in E_min)") + "]";
        return new SourceFrameSelectionResult(op, DerivationProvenance.CONDITIONAL, st, Arrays.asList("frame " + frameProvenance, "admissible-frame hypothesis required to identify q_frame with q_sel (C53)"), Arrays.asList("Q99-3.7.1a", "Q99-3.7.2s"), c.map(),
                CertifiedResult.h().put("g-orthonormal frame", on).put("Rayleigh bound", rayleigh).map()); }

    /** OT3 codimension table for n in [nMin, nMax]. */
    public static SelectionCodimensionResult codimension(String op, int nMin, int nMax) { if (nMin < 1 || nMax < nMin || nMax > 8) throw MathFailure.invalid("1 <= nMin <= nMax <= 8"); List<Map<String, Object>> rows = new ArrayList<>(); boolean gen = true, diag = true;
        for (int n = nMin; n <= nMax; n++) for (int q = 1; q <= n; q++) { int[] s = SymmetricTensorSelection.strataDimension(n, q), d = SymmetricTensorSelection.diagonalStratum(n, q); Map<String, Object> r = new LinkedHashMap<>();
            r.put("n", n); r.put("q", q); r.put("ambient", s[0]); r.put("stratum_dim", s[1]); r.put("codim", s[2]); r.put("formula", q * (q + 1) / 2 - 1); r.put("diag_codim", d[2]); r.put("diag_formula", q - 1);
            gen &= s[2] == q * (q + 1) / 2 - 1; diag &= d[2] == q - 1; rows.add(r); }
        CertifiedResult.C c = CertifiedResult.c().put("rows", rows).put("general_formula_holds", gen).put("diagonal_formula_holds", diag).put("first_hit_transversality_certified", false)
                .put("genericity_transfer", "GENERICITY_NOT_TRANSFERRED[matrix-space codimension does not transfer to initial data without transversality of the first-hit occupancy map (C55); I3 has no native flow]")
                .put("method", "exact tangent rank at diag(0 (q times), 1, ..., n - q) in Sym(n); C42: q(q+1)/2 - 1 in general, q - 1 in the diagonal sector");
        return new SelectionCodimensionResult(op, DerivationProvenance.DERIVED, "SELECTION_CODIMENSION[codim = q(q+1)/2 - 1 general, q - 1 diagonal; n = " + nMin + ".." + nMax + "; genericity not transferred]", Collections.emptyList(), OCC_QUOTES, c.map(),
                CertifiedResult.h().put("general formula", gen).put("diagonal formula", diag).map()); }

    // -------------------------------------------------------------------------------------------- selection-rule comparison (OT4 / SF1)
    /** I_a(fold a) under exponent e = r/s: compare A^s V'^r exactly; returns argmin axes. */
    static List<Integer> isoArgmin(Rational[] L, Rational e) { int n = L.length; List<Integer> best = new ArrayList<>(); Rational[] A = new Rational[n], V = new Rational[n];
        for (int a = 0; a < n; a++) { Rational[] r = drop(L, a); A[a] = boxArea(r); V[a] = volume(r); }
        for (int a = 0; a < n; a++) { if (best.isEmpty()) { best.add(a); continue; } int cmp = isoCompare(A[a], V[a], A[best.get(0)], V[best.get(0)], e); if (cmp < 0) { best.clear(); best.add(a); } else if (cmp == 0) best.add(a); } return best; }
    /** sign(A1/V1^e - A2/V2^e) for e = r/s >= 0 exactly: compare A1^s V2^r with A2^s V1^r. */
    static int isoCompare(Rational A1, Rational V1, Rational A2, Rational V2, Rational e) { int r = e.numerator().intValueExact(), s = e.denominator().intValueExact(); return A1.pow(s).multiply(V2.pow(r)).compareTo(A2.pow(s).multiply(V1.pow(r))); }
    public static Rational[] phi(Rational[] L) { Rational A = boxArea(L), V = volume(L); Rational[] o = new Rational[L.length]; for (int a = 0; a < L.length; a++) o[a] = V.divide(L[a]).multiply(Rational.of(2)).divide(A); return o; }
    static List<Integer> argmax(Rational[] x) { List<Integer> o = new ArrayList<>(); Rational m = null; for (int i = 0; i < x.length; i++) { if (m == null || x[i].compareTo(m) > 0) { m = x[i]; o.clear(); o.add(i); } else if (x[i].equals(m)) o.add(i); } return o; }
    static List<Integer> argmin(Rational[] x) { List<Integer> o = new ArrayList<>(); Rational m = null; for (int i = 0; i < x.length; i++) { if (m == null || x[i].compareTo(m) < 0) { m = x[i]; o.clear(); o.add(i); } else if (x[i].equals(m)) o.add(i); } return o; }
    public static Map<String, Object> compareBox(Model m) { int n = m.n; Rational[][] u = tensor(m); Map<String, Object> r = new LinkedHashMap<>(); Rational[] diag = new Rational[n];
        if (u != null) for (int a = 0; a < n; a++) diag[a] = u[a][a];
        List<Integer> occ = u == null ? null : argmin(diag), cap = argmax(phi(m.L)); Rational eS = Rational.of(Math.max(n - 2, 0), Math.max(n - 1, 1)), eL = Rational.of(n - 1, n);
        List<Integer> isoS = isoArgmin(m.L, eS), isoL = isoArgmin(m.L, eL);
        r.put("L", m.L); r.put("U_diag", u == null ? "NOT_COMPUTABLE" : diag); r.put("argmin_U", occ == null ? "NOT_COMPUTABLE" : occ); r.put("phi", phi(m.L)); r.put("argmax_capacity", cap);
        Map<String, Object> iso = new LinkedHashMap<>(); iso.put("SCALE_INVARIANT", mapOf("exponent", eS.toString(), "argmin", isoS)); iso.put("LITERAL", mapOf("exponent", eL.toString(), "argmin", isoL)); r.put("isoperimetric", iso);
        boolean agree = occ != null && occ.equals(cap) && occ.equals(isoS) && occ.equals(isoL); r.put("all_rules_agree", agree);
        r.put("occupancy_vs_iso_scale_invariant", occ != null && occ.equals(isoS)); r.put("occupancy_vs_iso_literal", occ != null && occ.equals(isoL)); r.put("occupancy_vs_capacity", occ != null && occ.equals(cap)); return r; }
    static Map<String, Object> mapOf(Object... kv) { Map<String, Object> m = new LinkedHashMap<>(); for (int i = 0; i < kv.length; i += 2) m.put((String) kv[i], kv[i + 1]); return m; }
    public static SelectionRuleComparison compare(String op, Model m) { Map<String, Object> r = compareBox(m); CertifiedResult.C c = CertifiedResult.c(); for (Map.Entry<String, Object> e : r.entrySet()) c.put(e.getKey(), e.getValue());
        boolean agree = (Boolean) r.get("all_rules_agree"); c.put("bridge_silently_resolved", false).put("ad219_default", "least occupancy primary; isoperimetric reading comparator (DEFAULT_PENDING_AUTHOR)")
                .put("author_decision", "AD-224").put("primary_axis_criterion", "LEAST_OCCUPANCY").put("selected_axes",r.get("argmin_U")).put("geometric_override_adopted",false);
        String st = agree ? "SELECTION_RULES_AGREE[on this instance]" : "SELECTION_RULES_DISTINCT[least occupancy " + r.get("argmin_U") + ", capacity " + r.get("argmax_capacity") + ", isoperimetric scale-invariant "
                + ((Map<?, ?>) ((Map<?, ?>) r.get("isoperimetric")).get("SCALE_INVARIANT")).get("argmin") + ", literal " + ((Map<?, ?>) ((Map<?, ?>) r.get("isoperimetric")).get("LITERAL")).get("argmin") + " (SF1, Q100-3.7.2b-8)]";
        return new SelectionRuleComparison(op, DerivationProvenance.CONDITIONAL, st, Arrays.asList("content model and kernel declared", "two exponent readings of I_{k-1} (scale-invariant (n'-1)/n', literal (k-2)/(k-1))"), Arrays.asList("Q99-3.7.2s", "Q100-3.7.2b-6", "Q100-3.7.2b-8"), c.map(),
                CertifiedResult.h().put("exact comparison (integer powers)", true).map()); }
    /** Exact enumeration of uniform boxes with non-decreasing integer extents in [1, maxL]^n. */
    public static SelectionRuleComparison grid(String op, int n, int maxL) { if (n < 2 || n > 6 || maxL < 1 || maxL > 8) throw MathFailure.invalid("2 <= n <= 6, 1 <= maxL <= 8"); int[] cur = new int[n]; Arrays.fill(cur, 1); int total = 0, dS = 0, dL = 0, dC = 0; List<Object> wit = new ArrayList<>();
        while (true) { Rational[] L = new Rational[n]; for (int i = 0; i < n; i++) L[i] = Rational.of(cur[i]); Map<String, Object> r = compareBox(uniformBox(L)); total++;
            if (!(Boolean) r.get("occupancy_vs_iso_scale_invariant")) dS++; if (!(Boolean) r.get("occupancy_vs_iso_literal")) dL++; if (!(Boolean) r.get("occupancy_vs_capacity")) dC++; if (!(Boolean) r.get("all_rules_agree") && wit.size() < 5) wit.add(Arrays.toString(cur));
            int k = n - 1; while (k >= 0 && cur[k] == maxL) k--; if (k < 0) break; cur[k]++; for (int j = k + 1; j < n; j++) cur[j] = cur[k]; }
        CertifiedResult.C c = CertifiedResult.c().put("n", n).put("maxL", maxL).put("boxes", total).put("disagree_iso_scale_invariant", dS).put("disagree_iso_literal", dL).put("disagree_capacity", dC).put("first_witnesses", wit)
                .put("author_decision","AD-224").put("primary_axis_criterion","LEAST_OCCUPANCY").put("selected_axes","per box").put("geometric_override_adopted",false).put("argmin_U", "per box").put("isoperimetric", "per box").put("all_rules_agree", dS == 0 && dL == 0 && dC == 0).put("bridge_silently_resolved", false).put("counting", "EXACT_ENUMERATION of a finite grid (not a measure statement)");
        return new SelectionRuleComparison(op, DerivationProvenance.CONDITIONAL, (dS == 0 && dL == 0 && dC == 0 ? "SELECTION_RULES_AGREE" : "SELECTION_RULES_DISTINCT") + "[grid n = " + n + ", L <= " + maxL + ": " + total + " boxes; isoperimetric disagreements " + dS + " / " + dL + "; capacity " + dC + "]",
                Collections.singletonList("uniform content, ordinary uniform central moment"), Arrays.asList("Q99-3.7.2s", "Q100-3.7.2b-8"), c.map(), CertifiedResult.h().put("exhaustive over the grid", true).map()); }

    // -------------------------------------------------------------------------------------------- product region (CD1 premise)
    public static ProductRegionResult productBox(String op, Rational[] L, int axis) { if (axis < 0 || axis >= L.length) throw MathFailure.invalid("axis"); Rational[] r = drop(L, axis); Rational A = boxArea(L), Ar = boxArea(r), Vr = volume(r), l = L[axis];
        boolean id = A.equals(l.multiply(Ar).add(Vr.multiply(Rational.of(2)))); Rational ph = Vr.multiply(Rational.of(2)).divide(A);
        CertifiedResult.C c = CertifiedResult.c().put("L", L).put("axis", axis).put("fibre_length", l).put("A_pre", A).put("A_residual_boundary", Ar).put("V_residual", Vr).put("constant_fibre_length", true).put("area_identity_holds", id).put("phi", ph)
                .put("identity", "A_pre = l A(dV') + 2 Vol(V') for the orthogonal product V' x [0, l]");
        return new ProductRegionResult(op, DerivationProvenance.CONDITIONAL, "PRODUCT_REGION[A_pre = " + A + " = " + l + " * " + Ar + " + 2 * " + Vr + "; phi = " + ph + "]", Collections.singletonList("box region declared (orthogonal product with constant fibre length)"),
                Arrays.asList("Q99-3.7.1b", "Q100-3.7.2b-6"), c.map(), CertifiedResult.h().put("area identity", id).map()); }
    /** Step region: halves along splitAxis with fibre lengths L[axis] and fibre2 along axis. */
    public static ProductRegionResult productStep(String op, Rational[] L, int axis, int split, Rational fibre2) { if (axis == split || axis < 0 || split < 0 || axis >= L.length || split >= L.length || fibre2.signum() <= 0) throw MathFailure.invalid("axis != split, fibre2 > 0");
        if (fibre2.equals(L[axis])) return productBox(op, L, axis);
        CertifiedResult.C c = CertifiedResult.c().put("L", L).put("axis", axis).put("split_axis", split).put("fibre_lengths", new Rational[]{L[axis], fibre2}).put("constant_fibre_length", false).put("area_identity_holds", false)
                .put("correction", "fibre length not constant: the product identity and phi = 2 Vol(V')/A_pre are undefined; a warped / non-product correction is required (not supplied)");
        return new ProductRegionResult(op, DerivationProvenance.CONDITIONAL, "PRODUCT_CERTIFICATE_FAILED[non-product region: fibre lengths " + L[axis] + " and " + fibre2 + "]", Collections.singletonList("step region supplied"), Arrays.asList("Q99-3.7.1b"), c.map(),
                CertifiedResult.h().put("constant fibre length", false).map()); }

    // -------------------------------------------------------------------------------------------- NR1 metric projection
    public static MetricResetResult metricReset(String op, Rational[][] g, Rational[][] u, int completion) { if (completion < 0 || completion > 1) throw MathFailure.invalid("completion 0 SINGLE / 1 PROJECTOR"); Spectrum sp = SymmetricTensorSelection.spectrum(g, u); int m = sp.multiplicity;
        CertifiedResult.C c = CertifiedResult.c().put("author_decision","AD-228").put("completion_adopted",false).put("completion", completion == 0 ? "SINGLE" : "PROJECTOR").put("q_sel", m).put("q_event_native", "NOT_COMPUTABLE[full-state reset absent (AD-214)]").put("q_source", 1);
        if (!sp.exact()) { int qm = completion == 0 ? 1 : m; c.put("q_metric", qm).put("kernel_dimension", qm).put("kernel_method", "rank of a g-orthogonal projector = dim of its image (E_min not rational: computed over Q(lambda_min) symbolically)")
                .put("choice_space", completion == 1 ? "NONE (canonical projector)" : m == 1 ? "S^0 (n up to sign)" : "S^" + (m - 1) + " of unit vectors in E_min; RP^" + (m - 1) + " only under a declared (n, eps) ~ (-n, -eps)");
            return new MetricResetResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "SOURCE_QUOTED_PARTIAL[metric component only; q_metric = " + qm + "; full reset NOT_COMPUTABLE (AD-214)]", Arrays.asList("metric projection quoted (Q99-3.7.1b); completion " + (completion == 0 ? "SINGLE" : "PROJECTOR") + " reported, not adopted (AD-220)"),
                    Arrays.asList("Q99-3.7.1a", "Q99-3.7.1b"), c.map(), CertifiedResult.h().na("exact kernel").map()); }
        Rational[][] h; int n = g.length;
        if (completion == 0) { Rational[] v = sp.eMin.get(0); Rational[] gv = SymmetricTensorSelection.apply(g, v); Rational nn = SymmetricTensorSelection.dot(v, gv); h = SymmetricTensorSelection.copy(g);
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) h[i][j] = g[i][j].subtract(gv[i].multiply(gv[j]).divide(nn)); c.put("n_k", v); }
        else { Rational[][] B = new Rational[n][m]; for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) B[i][j] = sp.eMin.get(j)[i]; Rational[][] gB = SymmetricTensorSelection.mul(g, B);
            Rational[][] mid = SymmetricTensorSelection.inverse(SymmetricTensorSelection.mul(SymmetricTensorSelection.transpose(B), gB)); h = SymmetricTensorSelection.add(g, SymmetricTensorSelection.mul(SymmetricTensorSelection.mul(gB, mid), SymmetricTensorSelection.transpose(gB)), O.negate()); }
        int kd = SymmetricTensorSelection.kernel(h).size(); int qm = completion == 0 ? 1 : m;
        c.put("h", h).put("kernel_dimension", kd).put("q_metric", qm).put("h_symmetric", SymmetricTensorSelection.symmetric(h))
                .put("choice_space", completion == 1 ? "NONE (canonical projector)" : m == 1 ? "S^0 (n up to sign)" : "S^" + (m - 1) + " of unit vectors in E_min; RP^" + (m - 1) + " only under a declared (n, eps) ~ (-n, -eps)")
                .put("non_unique_choice", completion == 0 && m > 1).put("hard_core", completion == 1 && m > 1 ? "HARD_CORE_TENSION[PROJECTOR removes q_sel = " + m + " > q_source = 1]" : "CONSISTENT");
        return new MetricResetResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "SOURCE_QUOTED_PARTIAL[metric component only: h = g - ...; q_metric = " + kd + "; full reset NOT_COMPUTABLE (AD-214)]",
                Arrays.asList("metric projection quoted (Q99-3.7.1b); completion " + (completion == 0 ? "SINGLE" : "PROJECTOR") + " reported, not adopted (AD-220)"), Arrays.asList("Q99-3.7.1a", "Q99-3.7.1b"), c.map(),
                CertifiedResult.h().put("exact kernel dimension equals q_metric", kd == qm).map()); }

    // -------------------------------------------------------------------------------------------- hard-core test and amount table
    public static HardCoreTestResult hardCore(String op, Rational[][] g, Rational[][] u) { Spectrum sp = SymmetricTensorSelection.spectrum(g, u); int m = sp.multiplicity; List<Map<String, Object>> rows = new ArrayList<>();
        rows.add(mapOf("reading", "generic spectral (q_sel = 1)", "verdict", m == 1 ? "CONSISTENT[q_sel = 1 = q_source]" : "NOT_APPLICABLE[q_sel = " + m + "]"));
        rows.add(mapOf("reading", "SINGLE completion", "verdict", m == 1 ? "CONSISTENT" : "NON_UNIQUE_CHOICE[S^" + (m - 1) + "; no source tie-break]"));
        rows.add(mapOf("reading", "PROJECTOR completion", "verdict", m == 1 ? "CONSISTENT" : "HARD_CORE_TENSION[q_metric = " + m + " > q_source = 1]"));
        rows.add(mapOf("reading", "burst (sequential rank-one events)", "verdict", "FIELD_CONTENT_COMPARISON_ONLY[sequential circle and torus zero-mode field counts may agree; no full reset intertwining/equivalence certificate]"));
        rows.add(mapOf("reading", "full native reset", "verdict", "HARD_CORE_UNTESTABLE[full reset absent (AD-214)]"));
        CertifiedResult.C c = CertifiedResult.c().put("q_source", 1).put("q_source_provenance", "HARD_CORE").put("q_sel", m).put("rows", rows).put("hard_core_derived", false);
        return new HardCoreTestResult(op, DerivationProvenance.HARD_CORE, "HARD_CORE_TEST[q_source = 1 (HARD_CORE, Q99-3.7.1a); q_sel = " + m + (m == 1 ? ": consistent" : ": SINGLE non-unique, PROJECTOR tension") + "]",
                Collections.emptyList(), Collections.singletonList("Q99-3.7.1a"), c.map(), CertifiedResult.h().put("q_source never derived", true).map()); }
    public static CompactificationAmountTable amountTable(String op, int dMin, int dMax, int endpoint) { if (endpoint < 2 || dMin <= endpoint || dMax < dMin || dMax > 11) throw MathFailure.invalid("endpoint < Dmin <= Dmax <= 11");
        List<Map<String, Object>> rows = new ArrayList<>(); String[] branches = {"IMMEDIATE (f < phi)", "EQUALITY (f = phi)", "DELAYED (f > phi)"};
        for (int d = dMin; d <= dMax; d++) for (String comp : new String[]{"SINGLE", "PROJECTOR"}) for (int b = 0; b < 3; b++) { int steps = d - endpoint; Map<String, Object> r = new LinkedHashMap<>();
            r.put("D", d); r.put("endpoint", endpoint); r.put("completion", comp); r.put("branch", branches[b]); r.put("q_source", "1 HARD_CORE[Q99-3.7.1a]");
            r.put("q_sel", "SPECTRAL[instance-dependent; generic 1 in matrix space (codim q(q+1)/2 - 1), not transferred to initial data]"); r.put("q_frame", "NOT_COMPUTABLE[source frame data absent]");
            r.put("q_sat", "DIRECTIONAL_SATURATION_DATA_ABSENT[AD-213]"); r.put("q_metric", comp.equals("SINGLE") ? "1 per event (metric component only)" : "q_sel per event (metric component only)");
            r.put("q_event_native", "NOT_COMPUTABLE[AD-214]"); r.put("q_event_cmp", "1 BY_CONSTRUCTION[KK circle comparator]");
            r.put("q_burst", b == 0 ? "<= " + steps + " sequential rank-one events under the CD3 hypotheses (CONDITIONAL)" : b == 1 ? "UNDERDETERMINED[event-queue boundary semantics absent]" : "1 per trigger (no zero-time burst); timing UNDERDETERMINED");
            r.put("N_events", "<= " + steps + " = D - endpoint (history-dependent)");
            r.put("q_eff", comp.equals("SINGLE") ? "metric-only cumulative = N_events; native NOT_COMPUTABLE" : "metric-only cumulative = sum q_sel,i; native NOT_COMPUTABLE"); rows.add(r); }
        CertifiedResult.C c = CertifiedResult.c().put("rows", rows).put("D_range", new int[]{dMin, dMax}).put("endpoint", endpoint).put("endpoint_source", "Q99-311 (N -> ... -> 5 -> 4 (= 3+1))").put("hardcoded_D_minus_4", false);
        return new CompactificationAmountTable(op, DerivationProvenance.SOURCE_CONDITIONAL, "COMPACTIFICATION_AMOUNT_V2[D = " + dMin + ".." + dMax + ", endpoint " + endpoint + "; rank quantities separate; native q_eff NOT_COMPUTABLE]",
                Collections.singletonList("endpoint from the source chain Q99-311 (input), D range from P24 (N <= 11, Q99-729)"), Arrays.asList("Q99-311", "Q99-729", "Q99-3.7.1a"), c.map(), CertifiedResult.h().put("rows complete", true).map()); }

    // -------------------------------------------------------------------------------------------- first hit (E29)
    public static FirstHitResult firstHit(String op, ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason()); CertifiedResult.C c = CertifiedResult.c().put("system", s.name);
        if (s.field == null) return new FirstHitResult(op, DerivationProvenance.CONDITIONAL, "VECTOR_FIELD_ABSENT[" + s.fieldPart.status + " (AD-212)]", Collections.singletonList("I3 dynamics ABSENT by author decision AD-212"), s.fieldPart.quotes, c.put("initial_on_sigma", false).map(), CertifiedResult.h().na("flow").map());
        ConstrainedEvolutionTheory.Trigger t = ConstrainedEvolutionTheory.trigger(s); if (t == null) return new FirstHitResult(op, DerivationProvenance.CONDITIONAL, "VECTOR_FIELD_ABSENT[no exact flow: " + ConstrainedEvolutionTheory.monomialFailure(s) + "]", Collections.singletonList("no monomial flow"), s.fieldPart.quotes, c.put("initial_on_sigma", false).map(), CertifiedResult.h().na("flow").map());
        DerivationProvenance pv = ConstrainedEvolutionTheory.weakest(s.chiPart, s.fieldPart); c.put("chi_at_initial", t.chi0).put("initial_on_sigma", t.atBase).put("trigger_polynomial_low_to_high", t.P);
        if (t.atBase) return new FirstHitResult(op, pv, "BY_CONSTRUCTION[initial datum on Sigma: chi(initial) = 1; E1 vacuous on this instance (E29)]", Arrays.asList("initial datum chosen on the trigger surface"), ConstrainedEvolutionTheory.quotes(s.chiPart, s.fieldPart), c.map(), CertifiedResult.h().put("initial on Sigma", true).map());
        String b = t.backward == null ? "NONE" : t.backward.refine(40).show(), f = t.forward == null ? "NONE" : t.forward.refine(40).show();
        Rational[] dP = SymmetricTensorSelection.der(t.P); c.put("backward_tau", b).put("forward_tau", f).put("exact_isolation", "Sturm sequences and rational bisection on the orbit polynomial; no tolerance");
        if (t.backward != null) c.put("backward_transversal", ConstrainedEvolutionTheory.signAt(dP, t.backward) != 0); if (t.forward != null) c.put("forward_transversal", ConstrainedEvolutionTheory.signAt(dP, t.forward) != 0);
        if (t.backward == null && t.forward == null) return new FirstHitResult(op, pv, "TRIGGER_NOT_REACHED[chi stays on one side of 1 along the whole orbit (exact Sturm count 0)]", Arrays.asList("comparator orbit"), ConstrainedEvolutionTheory.quotes(s.chiPart, s.fieldPart), c.put("first_hit", "NONE").map(), CertifiedResult.h().put("exact", true).map());
        String st = t.forward != null ? "FIRST_HIT[forward tau* in " + f + "; chi(initial) = " + t.chi0 + "]" : "FIRST_HIT_BACKWARD_ONLY[forward TRIGGER_NOT_REACHED; contracting branch hits Sigma at tau* in " + b + "; chi(initial) = " + t.chi0 + "]";
        c.put("first_hit", t.forward != null ? f : b).put("direction", t.forward != null ? "FORWARD" : "BACKWARD (contracting)");
        return new FirstHitResult(op, pv, st, Arrays.asList("comparator flow (GR bulk) with off-surface initial datum"), ConstrainedEvolutionTheory.quotes(s.chiPart, s.fieldPart), c.map(), CertifiedResult.h().put("exact root isolation", true).map()); }

    static BigInteger unused() { return BigInteger.ZERO; }
}
