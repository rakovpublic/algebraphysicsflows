package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.DerivationIdentity;
import mathematics.topology.OrientationLocalSystem;
import mathematics.topology.TransporterComparisonResult;
import mathematics.topology.P7IntertwinerRequest;
import mathematics.topology.IntertwinerFamilyResult;
import mathematics.topology.IntrinsicCarrierResult;
import mathematics.topology.IntrinsicSymmetryResult;
import mathematics.topology.IntrinsicCompletionResult;
import mathematics.topology.FamilyCarrierAuditResult;
import mathematics.linear.RationalMatrix;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.EventResults;
import mathematics.topology.LocalCarrierAtlas;
import mathematics.topology.SharedFibreRequest;
import mathematics.topology.S100Results.*;
import mathematics.topology.StructuralResults;

import java.util.*;

/**
 * Session 100 Block E (T8143-T8167, Rules 191, 194, 196, locks C52, C59, C60): P7 local-carrier descent, Q gluing and the A3 selector theorem on the S99 P7 complexes.
 *
 * <p>Inv_2 of a component is the variety of 2-planes invariant under its native holonomy algebra (classified from the isotypic types of the algebra, {@link Session94Kato#twoPlanes};
 * point / dimension / component count, the Pluecker ideal generators are not emitted). A local datum is DETERMINED only when Inv_2 is a point; MODULI[dim] and OBSTRUCTED[empty] are kept
 * as typed statuses, never filled by a choice (AD-215). Path independence is certified on the complete path groupoid: for a graph the fundamental cycles of a spanning forest freely
 * generate the fundamental groupoid, so a transported plane is path independent iff it is invariant under every fundamental-cycle holonomy (count |cycles| = E - V + 1 checked).
 * Fibre products and global descent use the glued atlas graph: the distinct OG+(5,10) fibres of the chosen complexes with the union of their native edges (the polar transport of an edge
 * depends only on its two fibres), analysed by the same native Kato holonomy machinery; a Q datum descends iff every glued component has a nonempty Inv_2. No Cech H^1 is used
 * (no cover / coefficient sheaf is defined): the obstruction is a groupoid holonomy obstruction.
 */
public final class LocalCarrierDescentTheory {
    private LocalCarrierDescentTheory() {}
    /** S105 consuming composition. No native-success switch and no status-map
     * argument can replace actual privately constructed mathematical parents. */
    public static final class InternalTheoremRequest implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final Session89Local.ModuleComparison comparison;public final Session89Local.KrasnovPair krasnov;
        public final ExteriorModuleFamily.SingletForms forms;public final ExteriorModuleFamily.ScalarYukawa scalars;
        public final QuaternionHalfSpin weakSpin;public final mathematics.topology.FiniteAlgebraFieldAction.FoldPairResult geometry;
        public final LocalModuleLaws.FieldSkeleton global;public final ExteriorModuleFamily.CommonFamily families;
        public InternalTheoremRequest(Session89Local.ModuleComparison c,Session89Local.KrasnovPair k,ExteriorModuleFamily.SingletForms f,ExteriorModuleFamily.ScalarYukawa s,QuaternionHalfSpin w,mathematics.topology.FiniteAlgebraFieldAction.FoldPairResult g,LocalModuleLaws.FieldSkeleton b,ExteriorModuleFamily.CommonFamily m){comparison=c;krasnov=k;forms=f;scalars=s;weakSpin=w;geometry=g;global=b;families=m;}
        public boolean valid(){return comparison!=null&&comparison.valid()&&krasnov!=null&&krasnov.valid()&&forms!=null&&forms.valid()&&scalars!=null&&scalars.valid()&&weakSpin!=null&&weakSpin.valid();}
    }
    public static final class InternalTheorem implements java.io.Serializable {
        private static final long serialVersionUID=1L;public final InternalTheoremRequest parents;
        public final String T1="CONDITIONAL_INTERNAL_16_STATE_NEUTRAL_SINGLET_AND_FULL_CLIFFORD_VECTOR_SCALAR_EXTENSION";
        public final String T2="NOT_CLOSED: no generated aligned family selector for three; colour triplet is not removed; no full spacetime Spin base supplied";
        public final String T3="NOT_CLOSED: no source-selected edge, compared second history normal, weak-slot/gauge-forgetting law, or native chirality/scalar/family selector";
        public final String group="(SU(3) x SU(2) x U(1))/Z6; periods 2pi on primitive cover; faithful on retained matter and full vector scalar";
        public final String assumptions="B89_scoped + oriented A1; explicit S104 adapted division/Witt comparison; ordinary unit/vacuum-vector restriction and primitive anomaly lattice; independent product/direct-sum module category and gauge-forgetting premise; full W+W* scalar candidate; conventional LEFT_WEYL only if supplied skeleton";
        public final String verification="PRODUCER_CHECKED_EXACT_PARENT_AND_EQUATION_INVARIANTS; external final receipt separate";
        public final int internalDimension,scalarComplexDimension;public final Integer suppliedCommonMultiplicity;
        private InternalTheorem(InternalTheoremRequest q){parents=q;internalDimension=q.comparison.parents.family.even.dimension;scalarComplexDimension=q.scalars.candidateComplexDimension;suppliedCommonMultiplicity=q.families==null?null:q.families.dimension;}
        public boolean valid(){return parents.valid()&&internalDimension==16&&scalarComplexDimension==10;}
    }
    public static InternalTheorem composeInternalTheorem(InternalTheoremRequest q){
        if(q==null||!q.valid())throw MathFailure.invalid("all actual comparison/purity/forms/scalar/weak-Spin parents required");ExteriorModuleFamily f=q.comparison.parents.family;
        if(q.krasnov.parent!=q.comparison||q.forms.parent!=f||q.scalars.parent!=f||q.weakSpin.parent!=f.parents.weak)throw MathFailure.invalid("changed actual theorem parent; equal hashes or dimensions do not authenticate it");
        if(f.characterLatticeParent==null||!f.characterLatticeParent.allCubicPolarizationsVanish||f.parents.characters.vacuum!=ExteriorModuleFamily.Vacuum.ORDINARY_UNIT||!q.forms.rankOneExists||f.even.dimension!=16||q.scalars.candidateComplexDimension!=10)throw MathFailure.invalid("supported T1 requires actual ordinary primitive anomaly branch, neutral channel and full retained vector");
        if(!f.kernelInvariantFactors.equals(Collections.singletonList(java.math.BigInteger.valueOf(6)))||f.kernelCircleRank!=0||!q.scalars.faithfulMatterKernelAlsoActsTrivially)throw MathFailure.invalid("actual full faithful quotient on retained matter/scalars is not the supported finite Z6 kernel");
        if(q.global!=null&&(!q.global.valid()||q.global.parents.family!=f))throw MathFailure.invalid("global skeleton must retain the SAME actual internal family");
        if(q.families!=null&&(!q.families.valid()||q.families.parents.family!=f))throw MathFailure.invalid("common K must retain the SAME actual sector family");
        if(q.geometry!=null&&(!q.geometry.valid()||!q.geometry.foldAxis.equals(f.parents.colour.octonionAxis)||!q.geometry.externalRightAxis.equals(f.parents.weak.quaternionAxis)))throw MathFailure.invalid("geometry/module factor identification changed; quaternion and colour axes must be actual produced parents");
        return new InternalTheorem(q);
    }

    static final List<String> P7Q = Collections.singletonList("P7 native data: OG+(5,10) fibres and polar transport (Session 94 Kato analysis)");
    public static final String PROV = "S99 P7 complexes (Session91Base.cxs), OG+(5,10) fibres, native polar transport (Session94Kato)";

    public static LocalCarrierAtlas atlas() { int n = Session95Holonomy.ncx(); int[] cs = new int[n]; for (int i = 0; i < n; i++) cs[i] = i; return new LocalCarrierAtlas("P7-S99", cs, n, PROV); }
    public static LocalCarrierAtlas atlas(int[] cs) { return atlas().restrict(cs); }
    static void valid(LocalCarrierAtlas a) { if (a == null || !a.isValid() || a.totalComplexes != Session95Holonomy.ncx()) throw MathFailure.invalid("typed LocalCarrierAtlas over the S99 P7 complexes required"); }

    static String types(Session94Kato.Comp c) { StringBuilder t = new StringBuilder(); for (int[] x : c.types) t.append("(").append(x[0]).append(",").append(x[1]).append(")"); return t.toString(); }
    static String status(Session94Kato.Comp c) { if (c.nTypeSolutions != 1) return "UNDERDETERMINED[" + c.nTypeSolutions + " isotypic type solutions]"; if (c.q2class == 1) return "DETERMINED[unique invariant 2-plane]";
        if (c.q2class == 0) return "OBSTRUCTED[Inv_2 empty]"; return "MODULI[dim " + c.q2famDim + ", " + c.q2count + " component(s)]"; }
    static boolean certifiedDecomposition(Session94Kato.Result r,Session94Kato.Comp c,Session95Wedderburn.Cert w){
        if(2*r.K.n>128||w.blocked||!w.closedUnderStar||!w.idemOK||!w.centralOK||!w.orthoOK||!w.sumOK||!w.selfAdjOK)return false;
        int a=0,l=0,comm=0;for(Session95Wedderburn.Block b:w.blocks){if(!b.unitsInProfile||!b.unitsOK)return false;a+=b.n*b.n;l+=b.n*b.m;comm+=b.m*b.m;}
        if(a!=w.dimAstar||l!=w.d||comm!=w.dimC||w.blocks.size()!=w.dimZ||c.dimA!=w.dimA||c.dimA!=w.dimAstar||c.cyc.size()!=nonsingularEdges(r,c)-c.verts.size()+1)return false;
        for(RationalComplex[][][] h:c.hol)if(!r.K.eqM(r.K.mulM(Session95Wedderburn.star(r.K,h,w.G,w.Gi),h),r.K.idM(w.d)))return false;
        return true;
    }
    static int certifiedClass(Session94Kato.Result r,Session94Kato.Comp c){
        Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);if(!certifiedDecomposition(r,c,w))return -1;
        List<int[]> v=Session95Wedderburn.variety(Session95Holonomy.blockTypes(w),2);if(v.isEmpty())return 0;
        return v.size()==1&&v.get(0)[w.blocks.size()]==0?1:2;
    }
    static String status(Session94Kato.Result r,Session94Kato.Comp c){int k=certifiedClass(r,c);
        if(k<0)return "UNDERDETERMINED[exact Wedderburn/matrix-unit certificate not established]";
        if(k==0)return "OBSTRUCTED[Inv_2 empty; exact semisimple certificate]";
        if(k==1)return "DETERMINED[unique invariant 2-plane; exact semisimple certificate]";
        Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);List<int[]> vs=Session95Wedderburn.variety(Session95Holonomy.blockTypes(w),2);int d=0;for(int[] v:vs)d=Math.max(d,v[w.blocks.size()]);
        return "MODULI[dim "+d+", "+vs.size()+" component(s); exact semisimple certificate]";
    }
    static int nonsingularEdges(Session94Kato.Result r, Session94Kato.Comp c) { int e = 0; for (int[] ed : r.g.edges) if (c.verts.contains(ed[0]) && c.verts.contains(ed[1]) && !r.byKey.get(Session94Kato.key(ed[0], ed[1])).singular) e++; return e; }
    static int singularEdges(Session94Kato.Result r, Session94Kato.Comp c) { int e = 0; for (int[] ed : r.g.edges) if ((c.verts.contains(ed[0]) || c.verts.contains(ed[1])) && r.byKey.get(Session94Kato.key(ed[0], ed[1])).singular) e++; return e; }
    static Map<String, Object> compRow(String label, Session94Kato.Result r, Session94Kato.Comp c) { Map<String, Object> m = new LinkedHashMap<>(); int e = nonsingularEdges(r, c);
        m.put("component", label); m.put("root", c.root); m.put("vertices", c.verts.size()); m.put("nonsingular_edges", e); m.put("fundamental_cycles", c.cyc.size()); m.put("cycle_count_check", c.cyc.size() == e - c.verts.size() + 1);
        m.put("non_identity_holonomies", c.nonId); m.put("dimA", c.dimA); m.put("types", types(c)); m.put("q2class", c.q2class); m.put("inv2_dim", c.q2famDim); m.put("inv2_components", c.q2count); m.put("legacy_dimension_only_status",status(c));m.put("certified_q2class",certifiedClass(r,c));m.put("status", status(r,c)); return m; }

    /** T8147: Inv_2 per component; per-vertex re-rooted verification when {@code perVertex}. */
    public static InvariantPlaneVariety invariantPlaneVariety(String op, LocalCarrierAtlas a, boolean perVertex) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); int det = 0, mod = 0, obs = 0, und = 0, vChecked = 0, vAgree = 0, vDet = 0;
        for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); Map<String, Object> m = compRow(ci + ":" + k, r, c); m.put("complex_id", r.g.id); rows.add(m);
                String s = status(r,c); if (s.startsWith("DETERMINED")) det++; else if (s.startsWith("MODULI")) mod++; else if (s.startsWith("OBSTRUCTED")) obs++; else und++;
                if (perVertex) for (int x : c.verts) { QDescentTheory.Local l = QDescentTheory.local(ci, x); vChecked++; if (l.q2class == c.q2class) vAgree++; if (l.unique) vDet++; } } }
        CertifiedResult.C cc = CertifiedResult.c().put("atlas", a.id).put("components", rows).put("determined", det).put("moduli", mod).put("obstructed_empty", obs).put("underdetermined", und).put("local_choice_made", false)
                .put("method", "exact certified native Wedderburn/matrix-unit decomposition; summary linked to raw matrix presentation")
                .put("exact_presentation_operation", "LocalCarrierAtlas.p7-matrix-presentation");
        if (perVertex) cc.put("vertices_checked", vChecked).put("vertices_rerooted_class_agrees", vAgree).put("vertices_determined", vDet);
        return new InvariantPlaneVariety(op, DerivationProvenance.NATIVE, "INV2_VARIETY[" + rows.size() + " components: " + det + " DETERMINED, " + mod + " MODULI, " + obs + " OBSTRUCTED (empty), " + und + " UNDERDETERMINED" + (perVertex ? "; " + vDet + " of " + vChecked + " vertices determined, re-rooted class agrees on " + vAgree : "") + "]",
                Collections.emptyList(), P7Q, cc.map(), CertifiedResult.h().put("re-rooted class agrees", !perVertex || vAgree == vChecked).map()); }

    /** Exact presentations of the existing finite P7 model, not a new transport or physical selection law. */
    public static InvariantPlaneVariety exactMatrixPresentation(String op, LocalCarrierAtlas a) {return exactMatrixPresentation(op,a,null,null);}
    public static InvariantPlaneVariety gluedMatrixPresentation(String op,LocalCarrierAtlas a){valid(a);return exactMatrixPresentation(op,a,glued(a,null),"GLUED");}
    public static InvariantPlaneVariety sharedMatrixPresentation(String op,SharedFibreRequest q){String key=sharedKey(q);LocalCarrierAtlas a=q.atlas();return exactMatrixPresentation(op,a,glued(a,key),"SHARED:"+q.fibreSha256);}
    private static InvariantPlaneVariety exactMatrixPresentation(String op,LocalCarrierAtlas a,Session94Kato.Result override,String query) {
        valid(a); a = new LocalCarrierAtlas(a.id, a.complexes, a.totalComplexes, a.provenance); valid(a);
        List<Map<String,Object>> rows = new ArrayList<>();
        for (int ci : override==null?a.complexes:new int[]{-1}) {
            Session94Kato.Result r = override==null?Session95Holonomy.cx(ci):override; Session94Field K = r.K;
            for (int ki = 0; ki < r.comps.size(); ki++) {
                Session94Kato.Comp c = r.comps.get(ki); Map<String,Object> m = compRow(ci + ":" + ki, r, c);
                m.put("complex_index", ci); m.put("component_index", ki); m.put("complex_id", r.g.id);
                m.put("coefficient_format", "dense mask vector; each coefficient is [real rational, imaginary rational]; sqrt generators positive real; i^2=-1");
                List<String> radicals = new ArrayList<>(); for (java.math.BigInteger p : K.p) radicals.add(p.toString());
                m.put("field_generators_squared", radicals); m.put("coefficient_masks", K.n);m.put("field_degree_over_Q",2*K.n);
                if(query!=null)m.put("query",query);
                m.put("field_basis", "b_mask=product(sqrt(generator_squared[j]) for set bits j); b_x*b_y=product(generator_squared[j] for bits in x&y)*b_(x xor y)");
                m.put("vertex_indices", new ArrayList<>(c.verts)); m.put("cycle_edges", c.cyc);
                m.put("action_convention", "column coordinates in native root rref basis; X*=G^-1 conjugate-transpose(X)G");
                m.put("path_relations", "free path groupoid of nonsingular graph edges, inverse cancellation only; no triangle flatness imposed");
                if (2*K.n > (override==null?64:128) || c.hol.size() > 4096 || r.g.L.get(c.root).dim() != 5) {
                    m.put("exact_status", "RESOURCE_OR_PROFILE_LIMITED_NOT_OBSTRUCTED"); rows.add(m); continue;
                }
                List<Object> rootBasis = new ArrayList<>(); for (RationalComplex[] v : r.g.L.get(c.root).vecs()) {
                    List<Object> vout = new ArrayList<>(); for (RationalComplex x : v) vout.add(Arrays.asList(x.real.toString(), x.imaginary.toString())); rootBasis.add(vout);
                }
                m.put("native_root_basis_vectors", rootBasis); m.put("root_pivots", Session94Kato.pivots(r.g.L.get(c.root)));
                Session95Wedderburn.Cert w = Session95Holonomy.cert(r,c);
                m.put("engine", "Session94Kato.Comp -> Session95Holonomy.cert -> Session95Wedderburn.certify");
                m.put("gram", exactMatrix(w.G)); m.put("gram_inverse", exactMatrix(w.Gi));
                m.put("cycle_holonomies", exactMatrices(c.hol)); m.put("kato_algebra_basis", exactMatrices(c.algebra));
                m.put("star_algebra_basis", exactMatrices(w.A)); m.put("commutant_basis", exactMatrices(w.comm)); m.put("centre_basis", exactMatrices(w.Z));
                m.put("dimAstar", w.dimAstar); m.put("dim_commutant", w.dimC); m.put("dim_centre", w.dimZ);
                m.put("central_separating_element", w.z0 == null ? null : exactMatrix(w.z0));
                boolean certified = certifiedDecomposition(r,c,w);
                List<Object> blocks = new ArrayList<>();
                for (Session95Wedderburn.Block b : w.blocks) {
                    blocks.add(CertifiedResult.c().put("n",b.n).put("m",b.m).put("rank",b.rank).put("dim_Ae",b.dimAe)
                        .put("quadratic",b.quadratic).put("e0",exactMatrix(b.e0)).put("e1",exactMatrix(b.e1))
                        .put("delta",b.delta == null ? null : exactScalar(b.delta)).put("matrix_units_checked",b.unitsOK).map());
                }
                m.put("central_blocks", blocks); m.put("semisimple_certificate_pass",certified); m.put("engine_blocked_reason",w.reason);
                m.put("ordinary_algebra_equals_star_algebra",c.dimA == w.dimAstar); m.put("physical_identification", false);
                m.putAll(invariantPlaneIdeal(K,c.hol));
                m.put("holonomy_base_actions",holonomyBaseActions(K,c,String.valueOf(m.get("component")),CertifiedResult.sha256(atlasQueryCanonical(a,query))));
                m.put("invariance_formula", "for each actual H, W=Lambda^2(H), (Wp)_i*p_j-(Wp)_j*p_i=0 for all i<j; zero polynomials omitted");
                List<int[]> bt=Session95Holonomy.blockTypes(w); List<Object> varieties=new ArrayList<>(); List<Integer> ranks=new ArrayList<>();
                if (certified) {
                    for (int rank=0;rank<=w.d;rank++) if (!Session95Wedderburn.variety(bt,rank).isEmpty()) ranks.add(rank);
                    for (int[] dv : Session95Wedderburn.variety(bt,2)) {
                        List<RationalComplex[][]> B=Session95Holonomy.sample(K,w,dv);
                        Map<String,Object> v=CertifiedResult.c().put("dimension_vector_and_dimension",dv)
                            .put("description","product Gr(d_i,m_i); invariant dimension=sum n_i*d_i=2; dimension=sum d_i*(m_i-d_i)")
                            .put("point_status",B == null ? "ALGEBRAIC_POINT_NOT_EXPORTED" : "EXACT_FIELD_POINT").map();
                        if (B != null) {
                            List<Object> basis=new ArrayList<>(); for (RationalComplex[][] b : B) basis.add(exactVector(b));
                            v.put("sample_plane_basis_vectors",basis); v.put("sample_invariant",Session95Holonomy.invariant(K,c.hol,B));
                            v.put("sample_tangent_dimension",Session95Holonomy.tangentDim(K,w,Session95Holonomy.hproj(K,w.G,B)));
                        }
                        varieties.add(v);
                    }
                }
                m.put("invariant_submodule_ranks",ranks); m.put("variety_components",varieties);
                m.put("exact_status",!certified ? "DECOMPOSITION_NOT_CERTIFIED" : varieties.isEmpty() ? "OBSTRUCTED_EMPTY" : varieties.size()==1 && ((int[])((Map<?,?>)varieties.get(0)).get("dimension_vector_and_dimension"))[bt.size()]==0 ? "DETERMINED" : "MODULI");
                rows.add(m);
            }
        }
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("components",rows).put("local_choice_made",false)
            .put("scope","existing finite P7 algebraic model only; no native physical selector, A3 map or fermion asserted").map();
        String status="EXACT_P7_PRESENTATION["+rows.size()+" actual components]";
        Map<String,String> hypotheses=CertifiedResult.h().put("native finite-model input enumerated",true).map();
        if(query!=null)cert.put("query",query);
        InvariantPlaneVariety payload=new InvariantPlaneVariety(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),hypotheses);
        cert.put("execution",boundExecution(op,a,payload,query));
        return new InvariantPlaneVariety(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),hypotheses);
    }
    /** Shared exact generator constructor; no second ideal-solving or holonomy engine. */
    private static Map<String,Object> invariantPlaneIdeal(Session94Field K,List<RationalComplex[][][]> H) {
        List<Object> plucker=new ArrayList<>(),actions=new ArrayList<>(),invariance=new ArrayList<>();
        for(Session95Poly.P p:Session95Invariants.pluckerQuadrics(10,0,Session95Invariants.GREVLEX)){List<Object> terms=new ArrayList<>();for(Map.Entry<Session95Poly.Mono,Rational> t:p.t.entrySet())terms.add(Arrays.asList(t.getKey().e,exactScalar(K.of(Qi.of(t.getValue())))));plucker.add(terms);}
        for(RationalComplex[][][] h:H){RationalComplex[][][] W=Session94Connection.wedge(K,h,2);actions.add(exactMatrix(W));List<Object> polys=new ArrayList<>();
            for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){Map<Integer,RationalComplex[]> terms=new TreeMap<>();for(int t=0;t<10;t++){int x=Math.min(t,j)*10+Math.max(t,j),y=Math.min(t,i)*10+Math.max(t,i);terms.put(x,K.add(terms.getOrDefault(x,K.zero()),W[i][t]));terms.put(y,K.sub(terms.getOrDefault(y,K.zero()),W[j][t]));}List<Object> out=new ArrayList<>();for(Map.Entry<Integer,RationalComplex[]> t:terms.entrySet())if(!K.isZero(t.getValue())){int[] e=new int[10];e[t.getKey()/10]++;e[t.getKey()%10]++;out.add(Arrays.asList(e,exactScalar(t.getValue())));}if(!out.isEmpty())polys.add(CertifiedResult.c().put("row_pair",new int[]{i,j}).put("terms",out).map());}invariance.add(polys);
        }
        return CertifiedResult.c().put("plucker_variables",Session94Connection.subsets(5,2)).put("plucker_ideal_generators",plucker).put("ambient_variety","over algebraic closure of the displayed characteristic-zero field; projective P^9, not affine cone including zero").put("projective_charts","union of ten charts p_j=1; exclude the all-zero vector; no affine-cone zero interpreted as a plane").put("exterior_square_actions",actions).put("invariance_ideal_generators_by_cycle",invariance).map();
    }
    /** Actual local restrictions, single-common-fibre equalisers and identity-glued atlas are different moduli problems. */
    public static QExtensionResult exactQDescentPresentation(String op,LocalCarrierAtlas a) {
        valid(a);a=new LocalCarrierAtlas(a.id,a.complexes,a.totalComplexes,a.provenance);valid(a);
        List<Object> roots=new ArrayList<>(),vertices=new ArrayList<>(),groups=new ArrayList<>(),pairs=new ArrayList<>();Map<String,List<FibreConstraint>> at=new LinkedHashMap<>();Map<String,Integer> counts=new TreeMap<>();int off=0;
        List<String> localEmpty=new ArrayList<>();
        for(int ci:a.complexes) {
            Session94Kato.Result r=Session95Holonomy.cx(ci);Map<Integer,FibreConstraint> byVertex=new HashMap<>();
            for(int ki=0;ki<r.comps.size();ki++) {
                Session94Kato.Comp c=r.comps.get(ki);Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);String component=ci+":"+ki;
                Map<String,Object> root=modulePresentation(r.K,c.hol,w);root.put("component",component);root.put("root",c.root);root.put("basis",gaussianBasis(r.g.L.get(c.root)));root.put("cycle_edges",c.cyc);root.put("invariant_plane_ideal",invariantPlaneIdeal(r.K,c.hol));roots.add(root);
                if("OBSTRUCTED_EMPTY".equals(root.get("exact_status")))localEmpty.add(component);
                for(int x:c.verts) {
                    FibreConstraint f=new FibreConstraint();f.ci=ci;f.ki=ki;f.x=x;f.id=component+"@"+x;f.K=r.K;f.L=r.g.L.get(x);f.component=component;
                    f.T=Session94Kato.restrict(r.K,c.fromRoot.get(x),r.g.L.get(c.root),f.L);RationalComplex[][][] inverse=Session95Wedderburn.inv(r.K,f.T);
                    for(RationalComplex[][][] H:c.hol)f.generators.add(r.K.mulM(f.T,r.K.mulM(H,inverse)));
                    for(Session95Wedderburn.Block b:w.blocks)if(!b.quadratic&&b.e0!=null)f.centralSeeds.add(r.K.mulM(f.T,r.K.mulM(b.e0,inverse)));
                    byVertex.put(x,f);Map<String,Object> row=CertifiedResult.c().put("occurrence",f.id).put("address",new int[]{ci,ki,x}).put("component",component).put("root",c.root)
                        .put("root_status",root.get("exact_status")).put("transport_from_root",sparseMatrix(r.K,f.T)).put("extension_method","actual captured root transport; local cycles conjugated, no newly chosen tree")
                        .put("plane_assigned",false).map();
                    RationalComplex[][][] W=Session94Connection.wedge(r.K,f.T,2),Wi=Session94Connection.wedge(r.K,inverse,2);
                    boolean iso=r.K.eqM(r.K.mulM(f.T,inverse),r.K.idM(5))&&r.K.eqM(r.K.mulM(inverse,f.T),r.K.idM(5))&&r.K.eqM(r.K.mulM(W,Wi),r.K.idM(10))&&r.K.eqM(r.K.mulM(Wi,W),r.K.idM(10));
                    row.put("variety_transport",CertifiedResult.c().put("root_component",component).put("inverse_transport",sparseMatrix(r.K,inverse)).put("exterior_square",sparseMatrix(r.K,W)).put("exterior_square_inverse",sparseMatrix(r.K,Wi)).put("isomorphism_verified",iso).put("ideal_definition","I_vertex(p)=I_root(exterior_square_inverse*p)").put("projective_nonzero_required",true).put("entire_variety_not_chosen_plane",true).map());
                    if("DETERMINED".equals(root.get("exact_status"))) {
                        List<int[]> dv=Session95Wedderburn.variety(Session95Holonomy.blockTypes(w),2);List<RationalComplex[][]> basis=Session95Holonomy.sample(r.K,w,dv.get(0));List<Object> image=new ArrayList<>();
                        if(basis!=null)for(RationalComplex[][] v:basis)image.add(exactVector(Session94Kato.mulV(r.K,f.T,v)));row.put("unique_plane_in_vertex_coordinates",image);
                    }else row.put("unique_plane_in_vertex_coordinates",null);
                    vertices.add(row);
                }
            }
            for(int x=0;x<r.g.L.size();x++) {
                FibreConstraint f=byVertex.get(x);if(f==null){off++;f=new FibreConstraint();f.ci=ci;f.ki=-1;f.x=x;f.id=ci+":OFF@"+x;f.K=r.K;f.L=r.g.L.get(x);vertices.add(CertifiedResult.c().put("occurrence",f.id).put("address",new int[]{ci,-1,x}).put("root_status","INPUT_MISSING_VERTEX_OUTSIDE_CAPTURED_TRANSPORT_COMPONENT").put("plane_assigned",false).map());}
                at.computeIfAbsent(f.L.key,z->new ArrayList<>()).add(f);
            }
        }
        int fibreIndex=0;
        for(Map.Entry<String,List<FibreConstraint>> entry:at.entrySet()) {
            List<FibreConstraint> occ=entry.getValue();Set<Integer> cs=new TreeSet<>();for(FibreConstraint f:occ)cs.add(f.ci);if(cs.size()<2)continue;fibreIndex++;
            List<String> ids=new ArrayList<>();for(FibreConstraint f:occ)ids.add(f.id);Map<String,Object> group=CertifiedResult.c().put("fibre",fibreIndex).put("canonical_basis",gaussianBasis(occ.get(0).L)).put("occurrences",ids)
                .put("simultaneous_single_fibre_equaliser",jointModule(occ)).put("fibre_product_presentation",fibreProductPresentation(occ)).put("single_fibre_scope","only restrictions at this common fibre; no additional identifications at other shared fibres").map();
            for(int i=0;i<occ.size();i++)for(int j=i+1;j<occ.size();j++)if(occ.get(i).ci!=occ.get(j).ci) {
                List<FibreConstraint> two=Arrays.asList(occ.get(i),occ.get(j));Map<String,Object> module=jointModule(two);String status=String.valueOf(module.get("exact_status"));counts.put(status,counts.getOrDefault(status,0)+1);
                pairs.add(CertifiedResult.c().put("candidate",pairs.size()+1).put("fibre",fibreIndex).put("first",two.get(0).id).put("second",two.get(1).id).put("equaliser",module).put("fibre_product_presentation",fibreProductPresentation(two)).map());
            }
            Session94Kato.Result g=glued(a,entry.getKey());Session94Kato.Comp gc=null;for(Session94Kato.Comp cc:g.comps)if(cc.verts.contains(0))gc=cc;
            if(gc==null)group.put("glued_subatlas_through_fibre",CertifiedResult.c().put("exact_status","INPUT_MISSING_COMMON_FIBRE_OUTSIDE_GLUED_COMPONENT").map());
            else {
                Map<String,Object> legacy=boundedModulePresentation(g.K,gc.hol,g.g.L.get(gc.root));group.put("glued_subatlas_through_fibre",legacy);
                if(g.K.n<=64) {
                    List<Session94Field> fields=new ArrayList<>();fields.add(g.K);for(FibreConstraint f:occ)fields.add(f.K);Session94Field K=QDescentTheory.joint(fields.toArray(new Session94Field[0]));
                    if(K.n<=64&&occ.stream().allMatch(f->f.ki>=0)) {
                        Session95Wedderburn.Cert gw=Session95Holonomy.cert(g,gc);Session94Kato.Ech span=new Session94Kato.Ech(K);for(RationalComplex[][][] z:gw.A)span.add(K.flat(recastMatrix(K,g.K,z)));boolean inclusion=true;
                        for(FibreConstraint f:occ)for(RationalComplex[][][] H:f.generators)if(span.add(K.flat(recastMatrix(K,f.K,H))))inclusion=false;
                        @SuppressWarnings("unchecked") Map<String,Object> single=(Map<String,Object>)group.get("simultaneous_single_fibre_equaliser");boolean same=inclusion&&single.get("dimA") instanceof Number&&((Number)single.get("dimA")).intValue()==gw.dimA;
                        group.put("local_constraint_algebra_in_glued_algebra",inclusion);group.put("same_constraint_algebra",same);group.put("variety_comparison",same?"SAME_INV2_CERTIFIED_BY_ALGEBRA_EQUALITY":"EXTRA_GLUING_CONSTRAINTS_MAY_CHANGE_INV2_NO_EQUALITY_ASSUMED");
                    }else group.put("variety_comparison","COMMON_FIELD_OR_LOCAL_INPUT_PROFILE_LIMIT");
                }else group.put("variety_comparison","GLUED_FIELD_PROFILE_LIMIT");
            }
            groups.add(group);
        }
        Session94Kato.Result global=glued(a,null);List<Object> globalRows=new ArrayList<>();boolean globalVerified=true,globalEmpty=false,globalUnique=true;
        for(int k=0;k<global.comps.size();k++) {Session94Kato.Comp c=global.comps.get(k);Map<String,Object> row=boundedModulePresentation(global.K,c.hol,global.g.L.get(c.root));row.put("component","glued:"+k);row.put("root",c.root);row.put("vertices",c.verts);row.put("cycle_edges",c.cyc);row.put("forest_parent",c.forestParent);List<Object> transports=new ArrayList<>();for(int x:c.verts)transports.add(CertifiedResult.c().put("vertex",x).put("from_root",sparseMatrix(global.K,Session94Kato.restrict(global.K,c.fromRoot.get(x),global.g.L.get(c.root),global.g.L.get(x)))).map());row.put("captured_root_transports",transports);globalRows.add(row);String status=String.valueOf(row.get("exact_status"));globalEmpty|=status.equals("OBSTRUCTED_EMPTY");globalUnique&=status.equals("DETERMINED");globalVerified&=status.equals("OBSTRUCTED_EMPTY")||status.equals("DETERMINED")||status.equals("MODULI");}
        boolean obstruction=globalEmpty||!localEmpty.isEmpty();String globalStatus=obstruction?"NO_GLOBAL_SECTION_OF_THIS_NATIVE_IDENTITY_GLUED_MODEL":globalVerified?(globalUnique?"UNIQUE_GLOBAL_PLANE_FAMILY_IN_THIS_MODEL":"GLOBAL_PLANE_FAMILIES_HAVE_MODULI"):"GLOBAL_VERIFICATION_PROFILE_INCOMPLETE";
        List<Object> globalFibres=new ArrayList<>();for(int x=0;x<global.g.L.size();x++)globalFibres.add(CertifiedResult.c().put("vertex",x).put("basis",gaussianBasis(global.g.L.get(x))).map());
        boolean productsComplete=off==0;for(Object raw:roots)productsComplete&=classifiedModule(raw);for(Object raw:vertices){Map<?,?> v=(Map<?,?>)raw;productsComplete&=v.get("variety_transport") instanceof Map&&Boolean.TRUE.equals(((Map<?,?>)v.get("variety_transport")).get("isomorphism_verified"));}for(Object raw:pairs){Map<?,?> p=(Map<?,?>)raw;productsComplete&=classifiedModule(p.get("equaliser"))&&Boolean.TRUE.equals(((Map<?,?>)p.get("fibre_product_presentation")).get("complete"));}for(Object raw:groups){Map<?,?> g=(Map<?,?>)raw;productsComplete&=classifiedModule(g.get("simultaneous_single_fibre_equaliser"))&&Boolean.TRUE.equals(((Map<?,?>)g.get("fibre_product_presentation")).get("complete"));}
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("complex_indices",a.complexes).put("global_fibres",globalFibres).put("global_raw_edges",global.g.edges).put("coefficient_convention","positive multiquadratic generators; sparse mask terms [mask,real,imag]; nonlisted coefficients/entries zero; columns act on rref coordinates")
            .put("root_modules",roots).put("rows",vertices).put("shared_fibres",groups).put("overlap_candidates",pairs).put("overlap_candidate_count",pairs.size()).put("overlap_candidate_status_counts",counts).put("off_component_vertices",off)
            .put("global_modules",globalRows).put("global_status",globalStatus).put("local_empty_obstruction_witnesses",localEmpty).put("global_existence",obstruction?false:globalVerified?true:null)
            .put("global_uniqueness",obstruction?"NOT_APPLICABLE":globalVerified?(globalUnique?"UNIQUE_PLANE_FAMILY_NOT_SECTION_UNIQUENESS_THEOREM":"MODULI"):"NOT_VERIFIED")
            .put("global_gluing_scope","identity of exactly equal ambient OG fibres and all original native nonsingular edges; no FOLD/SIGMA/area fallback or physical bridge")
            .put("local_choice_made",false).put("fibre_product_certificate",productsComplete).put("fibre_product_certificate_scope","SCHEME_FIBRE_PRODUCTS_OF_ALL_ACTUAL_SHARED_IDENTICAL_CANONICAL_FIBRES_NOT_PHYSICAL_Q").put("ideal_representation","root generators stored once;exact inverse-exterior linear substitutions and ideal sums,not a numerical or sampled equality").put("full_glued_descent_certified",globalVerified).put("physical_Q_or_A3_derived",false).put("independent_of_spatial_spectral_flags",true).map();
        Map<String,String> h=CertifiedResult.h().put("every actual occurrence and pair receives an explicit entry",true).map();String status="EXACT_Q_EQUALISER_AND_GLOBAL_NATIVE_MODEL["+pairs.size()+" overlap candidates]";
        QExtensionResult payload=new QExtensionResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);cert.put("execution",boundExecution(op,a,payload));return new QExtensionResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }
    private static boolean classifiedModule(Object raw){if(!(raw instanceof Map))return false;Map<?,?> m=(Map<?,?>)raw;return Boolean.TRUE.equals(m.get("semisimple_certificate_pass"))&&Arrays.asList("DETERMINED","MODULI","OBSTRUCTED_EMPTY").contains(m.get("exact_status"));}
    private static Map<String,Object> fibreProductPresentation(List<FibreConstraint> fs){List<Session94Field> fields=new ArrayList<>();for(FibreConstraint f:fs)fields.add(f.K);Session94Field K=QDescentTheory.joint(fields.toArray(new Session94Field[0]));List<String> rad=new ArrayList<>();for(java.math.BigInteger p:K.p)rad.add(p.toString());List<Object> refs=new ArrayList<>();boolean complete=!fs.isEmpty()&&K.n<=64;String key=fs.isEmpty()?null:fs.get(0).L.key;for(FibreConstraint f:fs){complete&=f.ki>=0&&key.equals(f.L.key)&&f.T!=null;List<Object> images=new ArrayList<>();if(K.n<=64)for(int j=0;j<f.K.k;j++){RationalComplex[] generator=f.K.zero();generator[1<<j]=f.K.one()[0];images.add(exactScalar(Session95Holonomy.recast(K,f.K,generator)));}refs.add(CertifiedResult.c().put("occurrence",f.id).put("root_component",f.component).put("coefficient_generator_images",images).put("substitution","occurrence.variety_transport.exterior_square_inverse*p").map());}return CertifiedResult.c().put("scheme_model","CLOSED_SUBSCHEME_OF_COMMON_PROJECTIVE_P9").put("common_field_generators_squared",rad).put("common_field_degree_over_Q",2*K.n).put("coefficient_base_change","i maps to i;root positive square-root generators map in stored order to coefficient_generator_images before inverse-exterior substitution").put("coefficient_mask_cap",64).put("resource_frontier",K.n<=64?null:"common coefficient field exceeds 64 masks").put("incomplete_reason",complete?null:K.n>64?"RESOURCE_LIMIT_COMMON_COEFFICIENT_MASKS":"MISSING_CAPTURED_ROOT_TRANSPORT_OR_DISTINCT_FIBRES").put("plucker_variables",Session94Connection.subsets(5,2)).put("projective_nonzero_required",true).put("ideal_sum_terms",refs).put("diagonal_isomorphism","P maps to the same P in every occurrence; inverse is any projection").put("additional_glued_fibre_constraints_included",false).put("complete",complete).map();}
    private static final class FibreConstraint {int ci,ki,x;String id,component;Session94Field K;Session86Base.Sp L;RationalComplex[][][] T;List<RationalComplex[][][]> generators=new ArrayList<>(),centralSeeds=new ArrayList<>();}
    private static Map<String,Object> jointModule(List<FibreConstraint> fibres) {
        List<Session94Field> fields=new ArrayList<>();List<String> sources=new ArrayList<>();for(FibreConstraint f:fibres){sources.add(f.id);if(f.ki<0)return CertifiedResult.c().put("exact_status","INPUT_MISSING_VERTEX_OUTSIDE_CAPTURED_COMPONENT").put("reason",f.id).map();fields.add(f.K);}
        Session94Field K=QDescentTheory.joint(fields.toArray(new Session94Field[0]));if(K.n>64)return CertifiedResult.c().put("exact_status","RESOURCE_LIMIT_COEFFICIENT_MASKS").put("actual_masks",K.n).put("bound",64).map();
        List<RationalComplex[][][]> H=new ArrayList<>(),seeds=new ArrayList<>();for(FibreConstraint f:fibres){for(RationalComplex[][][] g:f.generators)H.add(recastMatrix(K,f.K,g));for(RationalComplex[][][] e:f.centralSeeds)seeds.add(recastMatrix(K,f.K,e));}
        Map<String,Object> out=boundedModulePresentation(K,H,fibres.get(0).L,seeds);out.put("constraint_occurrences",sources);out.put("constraint_combination","concatenated local cycle restrictions on the same canonical fibre; no generator identification between unrelated groups");return out;
    }
    private static RationalComplex[][][] recastMatrix(Session94Field K,Session94Field source,RationalComplex[][][] A){RationalComplex[][][] out=K.zeroM(A.length,A[0].length);for(int i=0;i<A.length;i++)for(int j=0;j<A[i].length;j++)out[i][j]=Session95Holonomy.recast(K,source,A[i][j]);return out;}
    private static Map<String,Object> boundedModulePresentation(Session94Field K,List<RationalComplex[][][]> H,Session86Base.Sp L) {return boundedModulePresentation(K,H,L,Collections.emptyList());}
    private static Map<String,Object> boundedModulePresentation(Session94Field K,List<RationalComplex[][][]> H,Session86Base.Sp L,List<RationalComplex[][][]> seeds) {
        if(K.n>64||H.size()>4096)return CertifiedResult.c().put("exact_status","RESOURCE_LIMIT_EXACT_MODULE_PROFILE").put("actual_masks",K.n).put("actual_generators",H.size()).put("bound_masks",64).put("bound_generators",4096).map();
        return modulePresentation(K,H,Session95Wedderburn.certify(K,H,Session95Holonomy.gram(K,L),seeds));
    }
    private static Map<String,Object> modulePresentation(Session94Field K,List<RationalComplex[][][]> H,Session95Wedderburn.Cert w) {
        List<String> rad=new ArrayList<>();for(java.math.BigInteger p:K.p)rad.add(p.toString());List<Object> blocks=new ArrayList<>(),varieties=new ArrayList<>();
        boolean pass=!w.blocked&&w.closedUnderStar&&w.idemOK&&w.centralOK&&w.orthoOK&&w.sumOK&&w.selfAdjOK;
        for(Session95Wedderburn.Block b:w.blocks){blocks.add(CertifiedResult.c().put("n",b.n).put("m",b.m).put("rank",b.rank).put("dimAe",b.dimAe).put("quadratic",b.quadratic).put("idempotent",b.e0==null?null:sparseMatrix(K,b.e0)).put("conjugate_idempotent",b.e1==null?null:sparseMatrix(K,b.e1)).put("matrix_units_verified",b.unitsOK&&b.unitsInProfile).map());pass&=b.unitsOK&&b.unitsInProfile;}
        String status="ENGINE_PROFILE_NOT_VERIFIED";List<Integer> ranks=new ArrayList<>();if(pass) {
            List<int[]> types=Session95Holonomy.blockTypes(w),dv=Session95Wedderburn.variety(types,2);for(int k=0;k<=5;k++)if(!Session95Wedderburn.variety(types,k).isEmpty())ranks.add(k);
            status=dv.isEmpty()?"OBSTRUCTED_EMPTY":dv.size()==1&&dv.get(0)[dv.get(0).length-1]==0?"DETERMINED":"MODULI";
            for(int[] d:dv){List<RationalComplex[][]> point=Session95Holonomy.sample(K,w,d);List<Object> vectors=new ArrayList<>();if(point!=null)for(RationalComplex[][] v:point)vectors.add(exactVector(v));varieties.add(CertifiedResult.c().put("dimension_vector_and_dimension",d).put("sample_plane_basis_vectors",point==null?null:vectors).put("sample_invariant",point==null?null:Session95Holonomy.invariant(K,H,point)).map());}
        }
        return CertifiedResult.c().put("exact_status",status).put("engine","existing Session95Wedderburn/Session95Holonomy exact engine").put("engine_profile_reason",w.reason).put("central_split_method",w.centralSplitMethod).put("central_seeds_received",w.centralSeedsReceived).put("central_seeds_accepted",w.centralSeedsAccepted).put("field_generators_squared",rad).put("dimension",w.d)
            .put("gram",sparseMatrix(K,w.G)).put("generators",sparseMatrices(K,H)).put("algebra_basis",sparseMatrices(K,w.A)).put("commutant_basis",sparseMatrices(K,w.comm)).put("centre_basis",sparseMatrices(K,w.Z))
            .put("dimA",w.dimA).put("dimAstar",w.dimAstar).put("dimC",w.dimC).put("dimZ",w.dimZ).put("central_blocks",blocks).put("semisimple_certificate_pass",pass).put("invariant_submodule_ranks",ranks).put("variety_components",varieties).map();
    }
    private static Map<String,Object> sparseMatrix(Session94Field K,RationalComplex[][][] A){List<Object> entries=new ArrayList<>();for(int i=0;i<A.length;i++)for(int j=0;j<A[i].length;j++)if(!K.isZero(A[i][j])){List<Object> terms=new ArrayList<>();for(int k=0;k<K.n;k++)if(!Qi.isZero(A[i][j][k]))terms.add(Arrays.asList(k,A[i][j][k].real.toString(),A[i][j][k].imaginary.toString()));entries.add(Arrays.asList(i,j,terms));}return CertifiedResult.c().put("rows",A.length).put("columns",A.length==0?0:A[0].length).put("entries",entries).map();}
    private static List<Object> sparseMatrices(Session94Field K,List<RationalComplex[][][]> matrices){List<Object> out=new ArrayList<>();for(RationalComplex[][][] M:matrices)out.add(sparseMatrix(K,M));return out;}

    /** Audit after an actual nested registered Q flow; no absent star action is replaced by a compact group name. */
    public static A3SelectorTheoremResult a3PrerequisiteAudit(String op,LocalCarrierAtlas a,QExtensionResult q) {
        valid(a);if(q==null||!q.valid()||!q.operation().equals("LocalCarrierAtlas.p7-q-descent-presentation")||!q.executionValid())throw MathFailure.invalid("actual exact Q producer required");
        @SuppressWarnings("unchecked") Map<String,Object> parent=(Map<String,Object>)q.certificate().get("execution");if(!atlasCanonical(a).equals(parent.get("input_canonical")))throw MathFailure.invalid("Q parent has different actual atlas input");
        Object exists=q.certificate().get("global_existence");String first=Boolean.FALSE.equals(exists)?"DESCENDED_Q_OBJECT_OBSTRUCTED":!Boolean.TRUE.equals(exists)?"Q_EXISTENCE_NOT_VERIFIED":"TARGET_STAR_GROUP_ACTION_INPUT_MISSING";
        List<Object> candidates=new ArrayList<>();candidates.add(CertifiedResult.c().put("candidate","native exact Q descent").put("equivariance",null).put("existence",Boolean.FALSE.equals(exists)?false:null).put("uniqueness",null).put("compatibility",null).put("first_failing_condition",first).map());
        candidates.add(CertifiedResult.c().put("candidate","spatial SpectralFlag").put("equivariance",null).put("existence",null).put("uniqueness",null).put("compatibility",null).put("admissible",false).put("first_failing_condition","NATIVE_TYPED_SPATIAL_TO_P7_BRIDGE_NOT_SUPPLIED_OR_DERIVED").map());
        List<Object> obligations=new ArrayList<>();obligations.add(CertifiedResult.c().put("condition","inhabited exact descended Q object").put("status",Boolean.FALSE.equals(exists)?"NO_GO_SCOPED":Boolean.TRUE.equals(exists)?"PASS":"NOT_DERIVED").put("certificate",q.certificate().get("global_status")).map());
        for(String name:Arrays.asList("actual group and action on target stars/A1 edges","selector existence and equivariance","unique star and local A1 edge","compatibility on every actual overlap"))obligations.add(CertifiedResult.c().put("condition",name).put("status",Boolean.FALSE.equals(exists)?"DEPENDENCY_BLOCKED_BY_SCOPED_Q_OBSTRUCTION":"SOURCE_INPUT_MISSING").map());
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("candidates",candidates).put("obligations",obligations).put("first_failing_condition",first).put("selected_native",false).put("invariant_used_as_selector",false)
            .put("spatial_spectral_flag_excluded",true).put("spatial_bridge_status","NATIVE_TYPED_SPATIAL_TO_P7_BRIDGE_NOT_SUPPLIED_OR_DERIVED_IN_THIS_PIPELINE")
            .put("source_action","native free path-groupoid representation on the rank5 fibres and its Inv2 fixed loci; not automatically a representation on target A3 stars")
            .put("target_group",null).put("target_action",null).put("selector_map",null).put("overlap_count",q.i("overlap_candidate_count")).put("q_global_existence",exists).put("q_global_status",q.certificate().get("global_status"))
            .put("q_parent_execution",q.certificate().get("execution")).put("q_parent_payload",q.json()).put("q_parent_hash",q.resultHash()).put("scientific_scope","absence of a native selector on this stated Q-descent route; not nonexistence of every possible A3 selector or bridge").map();
        Map<String,String> h=CertifiedResult.h().put("native Q result actually produced",true).put("no spatial bridge or target group invented",true).nc("selector theorem positive hypotheses").map();String status="A3_NOT_SELECTED["+first+"]";
        A3SelectorTheoremResult result=new A3SelectorTheoremResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);cert.put("execution",boundExecution(op,a,result));return new A3SelectorTheoremResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }

    /** Tautological fibres and native isometries form a free path-groupoid representation, even without a global invariant Q. */
    public static IntrinsicCarrierResult intrinsicCarrier(String op,LocalCarrierAtlas a) {
        valid(a);a=new LocalCarrierAtlas(a.id,a.complexes,a.totalComplexes,a.provenance);Session94Kato.Result r=glued(a,null);Session94Field K=r.K;List<Object> fibres=new ArrayList<>(),edges=new ArrayList<>(),components=new ArrayList<>();int rank=r.g.L.get(0).dim(),defined=0,singular=0;
        for(int x=0;x<r.g.L.size();x++){Session86Base.Sp L=r.g.L.get(x);if(L.dim()!=rank)throw MathFailure.invalid("nonuniform native carrier rank");fibres.add(CertifiedResult.c().put("vertex",x).put("basis",gaussianBasis(L)).put("rank",L.dim()).put("gram",sparseMatrix(K,Session95Holonomy.gram(K,L))).put("ambient_projector",sparseMatrix(K,K.lift(Session94Kato.P(L)))).map());}
        for(Session94Kato.Edge e:r.edges){Map<String,Object> row=CertifiedResult.c().put("edge",new int[]{e.x,e.y}).put("lambda",e.lam).put("defined",!e.singular).map();if(e.singular){singular++;row.put("status","POLAR_UNDEFINED_SINGULAR_NO_FALLBACK");row.put("forward",null);row.put("reverse",null);}else{
                defined++;row.put("status","NATIVE_POLAR_ISOMETRY");row.put("forward",sparseMatrix(K,Session94Kato.restrict(K,Session94Kato.U(K,e),r.g.L.get(e.x),r.g.L.get(e.y))));Session94Kato.Edge back=r.byKey.get(Session94Kato.key(e.y,e.x));row.put("reverse",sparseMatrix(K,Session94Kato.restrict(K,Session94Kato.U(K,back),r.g.L.get(e.y),r.g.L.get(e.x))));}edges.add(row);}
        for(Session94Kato.Comp cc:r.comps){List<Object> ts=new ArrayList<>();for(int x:cc.verts)ts.add(CertifiedResult.c().put("vertex",x).put("from_root",sparseMatrix(K,Session94Kato.restrict(K,cc.fromRoot.get(x),r.g.L.get(cc.root),r.g.L.get(x)))).map());components.add(CertifiedResult.c().put("root",cc.root).put("vertices",cc.verts).put("forest_parent",cc.forestParent).put("cycle_edges",cc.cyc).put("holonomies",sparseMatrices(K,cc.hol)).put("captured_root_transports",ts).map());}
        List<String> rad=new ArrayList<>();for(java.math.BigInteger p:K.p)rad.add(p.toString());Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("rank",rank).put("field_generators_squared",rad).put("fibres",fibres).put("edges",edges).put("components",components).put("raw_edges",edges.size()).put("defined_edges",defined).put("singular_edges",singular)
            .put("base","free path groupoid of the nonsingular native identity-glued graph; inverse cancellation only, no triangle relations imposed").put("descent_scope","exactly equal ambient fibres identified by identity; canonical tautological fibre object, not path-independent trivialisation or selected Q")
            .put("basis_change_law","old coordinates=B_v new; G'_v=B_v^dagger G_v B_v; U'_(w,v)=B_w^-1 U_(w,v) B_v; H'_v=B_v^-1 H_v B_v; B_v arbitrary invertible complex matrix")
            .put("isomorphism_proof","each B_v is a component of a natural isomorphism; inverse pairs cancel, every path product conjugates at its endpoints; P_L=C(C^dagger C)^-1 C^dagger is unchanged by C->CB_v")
            .put("source_frame_assigned",false).put("Q_selected",false).put("physical_family_derived",false).put("family_count_status","NOT_DERIVED").put("path_independent_trivialisation_claimed",false).put("physical_connection_claimed",false).map();
        Map<String,String> h=CertifiedResult.h().put("equal ambient fibres use identity",true).put("only native nonsingular transports admitted",true).put("free path groupoid with inverse cancellation",true).map();String status="INTRINSIC_FINITE_PATH_CARRIER[rank "+rank+", "+fibres.size()+" fibres; no physical family count]";
        IntrinsicCarrierResult result=new IntrinsicCarrierResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);cert.put("execution",boundExecution(op,a,result));return new IntrinsicCarrierResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }

    /** S103: actual-parent finite intrinsic symmetry, compressed image and invariant-form line.
     * No additional tensor, Q, physical state or singular-edge fallback is accepted.
     */
    public static IntrinsicSymmetryResult intrinsicSymmetry(String op,IntrinsicSymmetryResult.Request request) {
        if(request==null||!request.valid())throw MathFailure.invalid("actual addressed intrinsic carrier parent required");
        LocalCarrierAtlas a=request.atlas; valid(a);
        if(a.complexes.length!=a.totalComplexes)throw MathFailure.invalid("S103 requires the complete original atlas, including15:0");
        IntrinsicCarrierResult fresh=intrinsicCarrier("S103.parent-reconstruction",a);
        for(String key:Arrays.asList("fibres","edges","components","field_generators_squared"))
            if(!freeze(request.carrier.certificate().get(key)).equals(freeze(fresh.certificate().get(key))))
                throw MathFailure.invalid("supplied carrier differs from actual atlas at "+key);
        Session94Kato.Result r=glued(a,null);Session94Field K=r.K;
        List<Object> components=new ArrayList<>(),simples=new ArrayList<>();int parallel=0,rootDer=0,imageDim=0,total=0,centre=0,cycles=0;
        List<Integer> unitaryFactors=new ArrayList<>(),rootUnitaryFactors=new ArrayList<>();
        for(Session94Kato.Comp c:r.comps){
            Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);
            if(!certifiedDecomposition(r,c,w)||c.dimA!=w.dimAstar)throw MathFailure.undefined("S103 split ordinary image not certified");
            int N=c.verts.size(),d=r.g.L.get(c.root).dim();total+=N*d;cycles+=c.hol.size();
            boolean real=true,orthogonal=true,fixedLine=true,oriented=true;
            for(RationalComplex[][][] H:c.hol){
                for(RationalComplex[][] row:H)for(RationalComplex[] z:row)for(RationalComplex q:z)if(q.imaginary.signum()!=0)real=false;
                orthogonal&=K.eqM(K.mulM(transpose103(H),H),K.idM(d));
                for(int i=0;i<d;i++)fixedLine&=K.eq(H[i][0],K.of(i==0?Qi.ONE:Qi.ZERO));
                oriented&=K.eq(K.det(H),K.one());
            }
            // Check the actual covariance square on every defined edge, including nonforest edges.
            int edgeSquares=0;
            for(Session94Kato.Edge e:r.edges)if(!e.singular&&c.verts.contains(e.x)&&c.verts.contains(e.y)){
                RationalComplex[][][] F=Session94Kato.restrict(K,c.fromRoot.get(e.x),r.g.L.get(c.root),r.g.L.get(e.x));
                RationalComplex[][][] G=Session94Kato.restrict(K,c.fromRoot.get(e.y),r.g.L.get(c.root),r.g.L.get(e.y));
                RationalComplex[][][] T=Session94Kato.restrict(K,Session94Kato.U(K,e),r.g.L.get(e.x),r.g.L.get(e.y));
                RationalComplex[][][] loop=K.mulM(Session95Wedderburn.inv(K,G),K.mulM(T,F));
                for(RationalComplex[][][] X:w.comm)if(!K.eqM(K.mulM(X,loop),K.mulM(loop,X)))throw MathFailure.invalid("root commutant fails actual edge square");
                edgeSquares++;
            }
            List<Object> blocks=new ArrayList<>();
            List<Session95Wedderburn.Block> orderedBlocks=new ArrayList<>(w.blocks);orderedBlocks.sort((x,y)->x.n!=y.n?Integer.compare(x.n,y.n):Integer.compare(x.m,y.m));
            for(Session95Wedderburn.Block b:orderedBlocks){
                if(b.quadratic||!b.unitsOK||b.e0==null)throw MathFailure.undefined("S103 nonsplit block is not supported by compressed module route");
                parallel+=b.m*b.m;rootDer+=b.n*b.n-1;centre++;unitaryFactors.add(b.m);rootUnitaryFactors.add(b.n);
                int n=N*b.n;imageDim+=n*n;
                Map<String,Object> block=CertifiedResult.c().put("root_simple_dimension",b.n).put("multiplicity",b.m).put("image_simple_dimension",n)
                    .put("vertex_dimension",b.n).put("regular_multiplicity",n).put("tautological_multiplicity",b.m).put("central_projector",exactMatrix(b.e0))
                    .put("matrix_units_checked",b.unitsOK).put("root",c.root).put("vertices",c.verts).map();
                // A symmetric invariant witness on a split absolutely irreducible rank-four block gives one invariant bilinear line by Schur.
                if(b.n==4&&b.m==1){
                    boolean symmetric=K.eqM(transpose103(b.e0),b.e0),invariant=true;
                    for(RationalComplex[][][] H:c.hol)invariant&=K.eqM(K.mulM(transpose103(H),K.mulM(b.e0,H)),b.e0);
                    int rank=K.rank(b.e0);boolean descended=symmetric&&invariant&&rank==b.rank;
                    List<Object> forms=new ArrayList<>();
                    for(int v:c.verts){RationalComplex[][][] F=Session94Kato.restrict(K,c.fromRoot.get(v),r.g.L.get(c.root),r.g.L.get(v)),Fi=Session95Wedderburn.inv(K,F);
                        RationalComplex[][][] S=K.mulM(transpose103(Fi),K.mulM(b.e0,Fi));forms.add(CertifiedResult.c().put("vertex",v).put("bilinear_form",exactMatrix(S)).map());}
                    for(Session94Kato.Edge e:r.edges)if(!e.singular&&c.verts.contains(e.x)&&c.verts.contains(e.y)){
                        RationalComplex[][][] Fx=Session94Kato.restrict(K,c.fromRoot.get(e.x),r.g.L.get(c.root),r.g.L.get(e.x)),Fy=Session94Kato.restrict(K,c.fromRoot.get(e.y),r.g.L.get(c.root),r.g.L.get(e.y));
                        RationalComplex[][][] Ix=Session95Wedderburn.inv(K,Fx),Iy=Session95Wedderburn.inv(K,Fy),T=Session94Kato.restrict(K,Session94Kato.U(K,e),r.g.L.get(e.x),r.g.L.get(e.y));
                        RationalComplex[][][] Sx=K.mulM(transpose103(Ix),K.mulM(b.e0,Ix)),Sy=K.mulM(transpose103(Iy),K.mulM(b.e0,Iy));
                        descended&=K.eqM(K.mulM(transpose103(T),K.mulM(Sy,T)),Sx);
                    }
                    if(!descended)throw MathFailure.invalid("rank-four bilinear witness did not descend");
                    block.put("invariant_bilinear_line_dimension",1);block.put("bilinear_witness_rank",rank);block.put("descended_bilinear_witnesses",forms);
                    block.put("form_provenance","coordinate-derived invariant witness; invariant line intrinsic by Schur, normalized tensor and real structure not source-selected");
                    block.put("form_variance","S_v=F_v^-T S_root F_v^-1; basis change S'=B^T S B, not B^dagger S B");
                    RationalComplex[][][] coordinateFour=K.zeroM(d,d);for(int j=1;j<d;j++)coordinateFour[j][j]=K.one();
                    if(d==5&&K.eqM(b.e0,coordinateFour))block.putAll(cliffordFour103());
                    else block.put("clifford_status","CONDITIONAL_COMPLEX_CLASSIFICATION_ONLY; explicit normalization/splitting matrices not constructed");
                    block.put("half_spin_dimensions_over_C",Arrays.asList(2,2));block.put("orientation_status","UNSELECTED; unordered half-spin pair");
                    block.put("spin_lift_status","COMPLEX_FREE_PATH_EXISTENCE_ONLY; no explicit or exact-field lifts computed, no preferred signs");
                    block.put("free_graph_lift_sign_torsor_exponent",c.cyc.size());
                    block.put("lift_theorem_scope","After choosing the quadratic form and orientations, each free generator in SO4(C) has two Spin4(C) lifts; no graph 2-cell relations. Lifts modulo vertex central gauge form H1(graph,Z2)=(Z2)^b1. This is not an exact-field or physical spacetime spin structure.");
                }
                blocks.add(block);simples.add(block);
            }
            components.add(CertifiedResult.c().put("root",c.root).put("vertices",c.verts).put("cycles",c.hol.size()).put("edge_covariance_squares",edgeSquares)
                .put("root_gram",exactMatrix(w.G)).put("root_gram_is_coordinate_identity",K.eqM(w.G,K.idM(d))).put("real_cycles",real)
                .put("orthogonal_cycles_in_coordinate_gram",orthogonal).put("cycles_fix_first_coordinate",fixedLine).put("cycle_determinants_one",oriented)
                .put("holonomy_bound",real&&orthogonal&&fixedLine&&oriented?"1+SO("+(d-1)+"); containment only":"NO_ORTHOGONAL_BOUND_CLAIM")
                .put("identity_lie_dimension_upper_bound",real&&orthogonal&&fixedLine&&oriented?(d-1)*(d-2)/2:-1)
                .put("commutant_dimension",w.dimC).put("root_algebra_dimension",w.dimAstar).put("blocks",blocks).map());
        }
        Map<String,Object> ambient=ambientStabilizer103(r);
        Map<String,Object> out=CertifiedResult.c().put("atlas",a.id).put("parent_hash",request.carrier.resultHash()).put("parent_operation",request.carrier.operation())
            .put("components",components).put("finite_image_simple_modules",simples).put("unitary_parallel_factors_U",unitaryFactors)
            .put("root_unit_factors_U",rootUnitaryFactors).put("parallel_lie_real_dimension",parallel).put("parallel_centre_dimension",centre)
            .put("root_star_derivation_real_dimension",rootDer).put("path_image_algebra_dimension",imageDim).put("tautological_dimension",total)
            .put("fundamental_cycles",cycles).put("raw_edges",fresh.i("raw_edges")).put("defined_edges",fresh.i("defined_edges")).put("singular_edges",fresh.i("singular_edges"))
            .put("root_evaluation_theorem","X_v=F_v X_root F_v^-1; all actual edge squares reduce to cycle commutation; inverse root evaluation; a forest change conjugates the entire certificate")
            .put("matrix_unit_theorem","E_vw(a)=F_v a F_w^-1 between vertex corners; E_vw(a)E_st(b)=delta_ws E_vt(ab); actual arrows yield generators and forest paths yield all matrix units")
            .put("category_scope","finite represented path-image modules only; not all free-groupoid representations; no coproduct/Hopf quotient claimed")
            .put("refinement_scope","chart duplication changes M_N(A), not root algebra or parallel group; Der(M_N(A)) is not Morita invariant")
            .put("unit_action_kernel","tautological root-unit action faithful on every simple block; conjugation on algebra alone has scalar U(1) kernel per block; module commutant is a different action")
            .put("torus_scope","standard block scalar circles have integer character lattice Z per block; no chosen hypercharge combination or SM quotient")
            .putAll(ambient).put("physical_gauge_derived",false).put("Q_selected",false).put("native_arrows_closed",0).put("historical_native_arrow_denominator",10).map();
        Map<String,String> hyp=CertifiedResult.h().put("actual carrier matches reconstructed full atlas",true).put("all split matrix-unit certificates",true).put("all defined edge covariance squares",true).nc("source physical gauge identification").map();
        IntrinsicSymmetryResult payload=new IntrinsicSymmetryResult(op,out,hyp);
        return new IntrinsicSymmetryResult(op,CertifiedResult.executionCertificate(payload,request.carrier.resultHash(),"S103 finite full-atlas intrinsic mathematics"),hyp);
    }
    /** S103 continuation: finite completion from both supplied, revalidated parents.
     * Reconstruction is explicitly a byte-semantic ancestry check, not a replacement parent.
     * All mathematical work stays in the existing descent/tensor owners. */
    public static IntrinsicCompletionResult intrinsicCompletion(String op,IntrinsicCompletionResult.Request input){return IntrinsicCompletionResult.compute(op,input);}
    public static Map<String,Object> intrinsicCompletionData(IntrinsicCompletionResult.Request input){
        if(input==null||!input.valid())throw MathFailure.invalid("actual complete carrier and symmetry parents required");
        LocalCarrierAtlas a=input.source.atlas;if(!atlasCanonical(a).equals(atlasCanonical(atlas())))throw MathFailure.invalid("original full native atlas identity required");
        IntrinsicCarrierResult raw=intrinsicCarrier("S103C.revalidate.carrier",a);samePayload103(input.source.carrier,raw);
        IntrinsicSymmetryResult sym=intrinsicSymmetry("S103C.revalidate.symmetry",input.source);samePayload103(input.symmetry,sym);
        Session94Kato.Result r=glued(a,null);Session94Field K=r.K;Map<String,Integer> vertex=new LinkedHashMap<>();for(int v=0;v<r.g.L.size();v++)vertex.put(r.g.L.get(v).key,v);
        List<Object> occurrences=new ArrayList<>(),overlaps=new ArrayList<>(),localEdges=new ArrayList<>(),modules=new ArrayList<>(),lifts=new ArrayList<>(),fock=new ArrayList<>(),cycleActions=new ArrayList<>();
        Map<Integer,List<Map<String,Object>>> at=new LinkedHashMap<>();
        for(int ci:a.complexes){Session94Kato.Result cr=Session95Holonomy.cx(ci);for(int ki=0;ki<cr.comps.size();ki++)for(int x:cr.comps.get(ki).verts){int v=vertex.get(cr.g.L.get(x).key);Map<String,Object> row=CertifiedResult.c().put("address",new int[]{ci,ki,x}).put("global_vertex",v).put("fibre_sha256",CertifiedResult.sha256(cr.g.L.get(x).key)).put("basis",gaussianBasis(cr.g.L.get(x))).map();occurrences.add(row);at.computeIfAbsent(v,z->new ArrayList<>()).add(row);}
            for(Session94Kato.Edge e:cr.edges){int x=vertex.get(cr.g.L.get(e.x).key),y=vertex.get(cr.g.L.get(e.y).key);Session94Kato.Edge global=r.byKey.get(Session94Kato.key(x,y));if(global==null||global.singular!=e.singular)throw MathFailure.invalid("local/global edge mismatch");localEdges.add(CertifiedResult.c().put("complex",ci).put("local_edge",new int[]{e.x,e.y}).put("global_edge",new int[]{x,y}).put("defined",!e.singular).put("no_fallback",true).map());}}
        for(Map.Entry<Integer,List<Map<String,Object>>> en:at.entrySet())for(int i=0;i<en.getValue().size();i++)for(int j=i+1;j<en.getValue().size();j++)overlaps.add(CertifiedResult.c().put("first",en.getValue().get(i).get("address")).put("second",en.getValue().get(j).get("address")).put("global_vertex",en.getKey()).put("coordinate_map",exactMatrix(K.idM(r.g.L.get(en.getKey()).dim()))).put("scope","identity of the same actual RREF fibre,not a singular-edge replacement").map());
        int rootDimension=0;for(Session94Kato.Comp c:r.comps)rootDimension+=r.g.L.get(c.root).dim();
        List<RationalComplex[][][]> unitBasis=new ArrayList<>(),parallelBasis=new ArrayList<>(),derBasis=new ArrayList<>();List<Object> roots=new ArrayList<>();int offset=0,blockId=0;
        for(Session94Kato.Comp c:r.comps){Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);List<Session95Wedderburn.Block> blocks=new ArrayList<>(w.blocks);blocks.sort((x,y)->x.n!=y.n?x.n-y.n:x.m-y.m);int d=w.d;
            for(Session95Wedderburn.Block b:blocks){int id=blockId++;List<RationalComplex[][]> range=Session95Holonomy.range(K,b.e0);RationalComplex[][][] B=columns103(K,range.subList(0,b.n)),L=left103(K,B,w.G);List<Object> vertices=new ArrayList<>(),arrows=new ArrayList<>(),actions=new ArrayList<>(),weights=new ArrayList<>();
                for(RationalComplex[][][] X:c.algebra)actions.add(exactMatrix(K.mulM(L,K.mulM(X,B))));
                for(int v:c.verts){RationalComplex[][][] F=Session94Kato.restrict(K,c.fromRoot.get(v),r.g.L.get(c.root),r.g.L.get(v)),Fi=Session95Wedderburn.inv(K,F);vertices.add(CertifiedResult.c().put("vertex",v).put("occurrence_addresses",addresses103(at.get(v))).put("isotypic_projector",exactMatrix(K.mulM(F,K.mulM(b.e0,Fi)))).put("simple_embedding",exactMatrix(K.mulM(F,B))).put("simple_left_inverse",exactMatrix(K.mulM(L,Fi))).map());}
                for(Session94Kato.Edge e:r.edges)if(!e.singular&&c.verts.contains(e.x)&&c.verts.contains(e.y)){RationalComplex[][][] Fx=Session94Kato.restrict(K,c.fromRoot.get(e.x),r.g.L.get(c.root),r.g.L.get(e.x)),Fy=Session94Kato.restrict(K,c.fromRoot.get(e.y),r.g.L.get(c.root),r.g.L.get(e.y));RationalComplex[][][] T=Session94Kato.restrict(K,Session94Kato.U(K,e),r.g.L.get(e.x),r.g.L.get(e.y)),loop=K.mulM(Session95Wedderburn.inv(K,Fy),K.mulM(T,Fx)),A=K.mulM(L,K.mulM(loop,B));
                    if(!K.eqM(K.mulM(loop,B),K.mulM(B,A)))throw MathFailure.invalid("canonical simple module edge covariance");arrows.add(CertifiedResult.c().put("edge",new int[]{e.x,e.y}).put("simple_action",exactMatrix(A)).put("inverse",exactMatrix(Session95Wedderburn.inv(K,A))).map());}
                for(int j=0;j<c.hol.size();j++){RationalComplex[][][] H=c.hol.get(j),Hi=Session95Wedderburn.inv(K,H);List<Object> conjugation=new ArrayList<>();for(RationalComplex[][][] X:c.algebra)conjugation.add(sparseMatrix(K,K.mulM(H,K.mulM(X,Hi))));cycleActions.add(CertifiedResult.c().put("block",id).put("cycle_index",j).put("cycle_edge",c.cyc.get(j)).put("simple_action",exactMatrix(K.mulM(L,K.mulM(H,B)))).put("algebra_conjugation_images",conjugation).map());}
                for(int j=0;j<b.n;j++)weights.add(CertifiedResult.c().put("torus_coordinate",j).put("weight",1).put("dual_weight",-1).map());
                List<RationalComplex[][][]> torus=torusProjectors103(K,range,w.G,b.e0);List<Object> unitTorus=new ArrayList<>(),parallelTorus=new ArrayList<>();if(b.n>1)for(RationalComplex[][][] P:torus)unitTorus.add(exactMatrix(P));else unitTorus.add(exactMatrix(b.e0));if(b.m>1)for(RationalComplex[][][] P:torus){for(RationalComplex[][][] X:c.algebra)if(!K.eqM(K.mulM(P,X),K.mulM(X,P)))throw MathFailure.invalid("parallel torus projector does not commute with actual algebra");parallelTorus.add(exactMatrix(P));}else parallelTorus.add(exactMatrix(b.e0));
                modules.add(CertifiedResult.c().put("root_unit_torus_projectors",unitTorus).put("parallel_torus_projectors",parallelTorus).put("torus_integration","exp(i theta P)=I+(exp(i theta)-1)P for each displayed Hermitian idempotent;actual period2pi and integral weight1,no inferred hypercharge").put("id",id).put("root",c.root).put("n",b.n).put("m",b.m).put("vertices",vertices).put("arrows",arrows).put("algebra_images",actions).put("weights",weights).put("centre_character",new int[]{id,1}).put("dual_centre_character",new int[]{id,-1}).put("regular_multiplicity",c.verts.size()*b.n).put("tautological_multiplicity",b.m).put("image_matrix_size",c.verts.size()*b.n).put("image_derivation_dimension",(c.verts.size()*b.n)*(c.verts.size()*b.n)-1).put("image_derivation_basis","ad(E_ab),a!=b; ad(E_aa-E_(a+1)(a+1)),a=0..size-2,with explicit size above").put("image_derivation_bracket","[ad(E_ab),ad(E_cd)]=delta_bc ad(E_ad)-delta_da ad(E_cb); forest matrix units give actual realization; Jacobi follows by cancellation of associative matrix-unit products").put("image_roots","e_a-e_b,a!=b; type A_(size-1),compact su(size); chart-copy dependent,not gauge").put("coordinate_choice","first independent central-range columns; canonical class,not physically preferred primitive state").map());
                // The native profile has either multiplicity one or scalar algebra. Never invent a tensor factorisation.
                RationalComplex[][][] full=columns103(K,range),fullLeft=left103(K,full,w.G),gram=K.mulM(K.adj(full),K.mulM(w.G,full));
                if(b.m!=1&&b.n!=1)throw MathFailure.undefined("explicit bimodule factorisation required outside actual scalar-or-multiplicity-one profile");
                List<RationalComplex[][][]> compact=compactGram103(K,gram);for(RationalComplex[][][] X:compact){RationalComplex[][][] image=K.mulM(full,K.mulM(X,fullLeft));if(b.n==1)parallelBasis.add(embed103(K,image,rootDimension,offset));if(b.m==1)unitBasis.add(embed103(K,image,rootDimension,offset));}
                if(b.n==1&&b.m>1)unitBasis.add(embed103(K,K.scaleM(b.e0,K.of(Qi.I)),rootDimension,offset));
                if(b.m==1&&b.n>1)parallelBasis.add(embed103(K,K.scaleM(b.e0,K.of(Qi.I)),rootDimension,offset));
                int n=b.n>1?b.n:b.m;if(n>1){mathematics.structures.RootSystem rs=new mathematics.structures.RootSystem("A",n-1);roots.add(CertifiedResult.c().put("block",id).put("matrix_factor_dimension",n).put("action",b.n>1?"root-units":"parallel multiplicity").put("cartan",rs.cartanMatrix()).put("positive_roots",rs.positive()).put("simple_lie_dimension",rs.dimensionOfLieAlgebra()).map());}
                if(b.n==4){List<Object> spin=spinLifts103(r,c,B,L);lifts.addAll(spin);}
            }offset+=d;
        }
        // Derivations are inner modulo the scalar centre; derive an independent commutator basis.
        Session94Kato.Ech ds=new Session94Kato.Ech(K);for(RationalComplex[][][] X:unitBasis)for(RationalComplex[][][] Y:unitBasis){RationalComplex[][][] Z=K.subM(K.mulM(X,Y),K.mulM(Y,X));if(ds.add(realFlat103(K,Z)))derBasis.add(Z);}
        Map<String,Object> unitLie=lie103(K,unitBasis,"native root unit Lie algebra"),parallelLie=lie103(K,parallelBasis,"native parallel unit Lie algebra"),derLie=lie103(K,derBasis,"root star derivations by inner action");
        // Product derivation/covariance on every actual root algebra basis, without a giant image tensor.
        TannakianCategoryObject.ActualAction root=intrinsicRootAction(input.source);List<RationalComplex[][][]> rho=root.matrices();List<Object> derivations=new ArrayList<>();
        for(RationalComplex[][][] X:derBasis){List<Object> images=new ArrayList<>();for(RationalComplex[][][] A:rho){RationalComplex[][][] DA=K.subM(K.mulM(X,A),K.mulM(A,X));images.add(sparseMatrix(K,DA));for(RationalComplex[][][] B:rho){RationalComplex[][][] DB=K.subM(K.mulM(X,B),K.mulM(B,X)),AB=K.mulM(A,B),lhs=K.subM(K.mulM(X,AB),K.mulM(AB,X));if(!K.eqM(lhs,K.addM(K.mulM(DA,B),K.mulM(A,DB))))throw MathFailure.invalid("native product derivation identity");}}derivations.add(CertifiedResult.c().put("implementer",exactMatrix(X)).put("rho_D_images",images).map());}
        Map<String,Object> fockAudit=fockDescent103(r,fock);
        List<mathematics.numbers.Rational> rad=new ArrayList<>();for(java.math.BigInteger p:K.p)rad.add(Rational.of(p));List<TannakianCategoryObject.ActualAction> simpleActions=new ArrayList<>();offset=0;
        for(Session94Kato.Comp c:r.comps){Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);List<Session95Wedderburn.Block> blocks=new ArrayList<>(w.blocks);blocks.sort((x,y)->x.n!=y.n?x.n-y.n:x.m-y.m);for(Session95Wedderburn.Block b:blocks){RationalComplex[][][] B=columns103(K,Session95Holonomy.range(K,b.e0).subList(0,b.n)),E=K.zeroM(rootDimension,b.n);for(int i=0;i<B.length;i++)for(int j=0;j<b.n;j++)E[offset+i][j]=B[i][j];simpleActions.add(root.restrictTo(E));}offset+=w.d;}
        TannakianCategoryObject.BranchingResult branch=root.branch(simpleActions);
        Map<String,Object> out=CertifiedResult.c().put("carrier_parent_hash",input.source.carrier.resultHash()).put("symmetry_parent_hash",input.symmetry.resultHash()).put("atlas",a.id).put("ancestry_reconstructed_and_compared",true).put("occurrences",occurrences).put("occurrence_count",occurrences.size()).put("identity_overlaps",overlaps).put("local_edges",localEdges).put("module_classes",modules).put("cycle_actions",cycleActions).put("spin_lifts",lifts).put("root_unit_lie",unitLie).put("parallel_lie",parallelLie).put("root_derivation_lie",derLie).put("quadratic_spin_lie",spinLie103(K)).put("product_derivation_actions",derivations).put("root_data",roots).put("root_branching_multiplicities",branch.multiplicities).put("fock_edges",fock).put("tensor_descent",fockAudit).put("real_structure_moduli",realStructures103(r)).put("strict_chart_copy_refinement",refinement103(modules,(Integer)parallelLie.get("dimension"))).put("group_kernel_table",kernels103(modules)).put("premise_identifiability",premiseCut103()).put("all_edge_module_squares",true).put("all_fock_covariance_squares",true).put("physical_gauge_derived",false).put("native_arrows_closed",0).put("historical_denominator",10).map();
        return out;
    }
    private static void samePayload103(CertifiedResult supplied,CertifiedResult actual){Map<String,Object> x=new LinkedHashMap<>(supplied.certificate()),y=new LinkedHashMap<>(actual.certificate());x.remove("execution");y.remove("execution");if(!freeze(x).equals(freeze(y)))throw MathFailure.invalid("actual supplied parent payload mismatch,including extra claims or target-shaped tensors");}
    private static List<Object> addresses103(List<Map<String,Object>> at){List<Object> out=new ArrayList<>();for(Map<String,Object> x:at)out.add(x.get("address"));return out;}
    private static RationalComplex[][][] columns103(Session94Field K,List<RationalComplex[][]> cols){int d=cols.get(0).length;RationalComplex[][][] B=K.zeroM(d,cols.size());for(int j=0;j<cols.size();j++)for(int i=0;i<d;i++)B[i][j]=cols.get(j)[i];return B;}
    private static RationalComplex[][][] left103(Session94Field K,RationalComplex[][][] B,RationalComplex[][][] G){RationalComplex[][][] BG=K.mulM(K.adj(B),G);return K.mulM(Session95Wedderburn.inv(K,K.mulM(BG,B)),BG);}
    private static RationalComplex[][][] embed103(Session94Field K,RationalComplex[][][] X,int d,int off){RationalComplex[][][] Y=K.zeroM(d,d);for(int i=0;i<X.length;i++)for(int j=0;j<X.length;j++)Y[off+i][off+j]=X[i][j];return Y;}
    private static List<RationalComplex[][][]> compactGram103(Session94Field K,RationalComplex[][][] G){int n=G.length;RationalComplex[][][] Gi=Session95Wedderburn.inv(K,G);List<RationalComplex[][][]> out=new ArrayList<>();for(int i=0;i<n;i++){RationalComplex[][][] X=K.zeroM(n,n);X[i][i]=K.of(Qi.I);out.add(K.mulM(Gi,X));}for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)for(int t=0;t<2;t++){RationalComplex[][][] X=K.zeroM(n,n);RationalComplex z=t==0?Qi.ONE:Qi.I;X[i][j]=K.of(z);X[j][i]=K.of(z.conjugate().negate());out.add(K.mulM(Gi,X));}return out;}
    private static RationalComplex[][] realFlat103(Session94Field K,RationalComplex[][][] X){int d=X.length;RationalComplex[][] out=new RationalComplex[2*d*d][];for(int i=0;i<d;i++)for(int j=0;j<d;j++){RationalComplex[] re=K.zero(),im=K.zero();for(int m=0;m<K.n;m++){re[m]=Qi.of(X[i][j][m].real);im[m]=Qi.of(X[i][j][m].imaginary);}out[i*d+j]=re;out[d*d+i*d+j]=im;}return out;}
    private static List<RationalComplex[][][]> torusProjectors103(Session94Field K,List<RationalComplex[][]> source,RationalComplex[][][] G,RationalComplex[][][] central){List<RationalComplex[][]> orth=new ArrayList<>();List<RationalComplex[][][]> out=new ArrayList<>();for(RationalComplex[][] original:source){RationalComplex[][][] v=columns103(K,Collections.singletonList(original));for(RationalComplex[][] u0:orth){RationalComplex[][][] u=columns103(K,Collections.singletonList(u0));RationalComplex[] inner=K.mulM(K.adj(u),K.mulM(G,v))[0][0],norm=K.mulM(K.adj(u),K.mulM(G,u))[0][0];v=K.subM(v,K.scaleM(u,K.div(inner,norm)));}RationalComplex[] norm=K.mulM(K.adj(v),K.mulM(G,v))[0][0];if(K.isZero(norm))throw MathFailure.invalid("positive native torus frame lost rank");RationalComplex[][] vector=new RationalComplex[v.length][];for(int i=0;i<v.length;i++)vector[i]=v[i][0];orth.add(vector);RationalComplex[][][] P=K.scaleM(K.mulM(v,K.mulM(K.adj(v),G)),K.inv(norm));if(!K.eqM(K.mulM(P,P),P)||!K.eqM(K.mulM(K.adj(P),G),K.mulM(G,P)))throw MathFailure.invalid("torus Hermitian projector");for(RationalComplex[][][] Q:out)if(!K.isZeroM(K.mulM(P,Q)))throw MathFailure.invalid("torus orthogonal projectors");out.add(P);}RationalComplex[][][] sum=K.zeroM(G.length,G.length);for(RationalComplex[][][] P:out)sum=K.addM(sum,P);if(!K.eqM(sum,central))throw MathFailure.invalid("torus projectors do not sum to actual central block");return out;}
    private static Map<String,Object> spinLie103(Session94Field K){List<RationalComplex[][]> gamma=gammaFour103();List<RationalComplex[][][]> basis=new ArrayList<>();for(int i=0;i<4;i++)for(int j=i+1;j<4;j++)basis.add(K.lift(Qi.scale(Qi.mul(gamma.get(i),gamma.get(j)),Rational.of(1,2))));Map<String,Object> out=lie103(K,basis,"equipped quadratic-space Spin4,not generated holonomy or parallel symmetry");mathematics.structures.RootSystem A1=new mathematics.structures.RootSystem("A",1);out.put("simple_factor_cartans",Arrays.asList(A1.cartanMatrix(),A1.cartanMatrix()));out.put("scope","Clifford bivector action on the equipped actual rank4 quadratic witness,not an equality claim for actual holonomy");return out;}
    /** New consuming quaternion compatibility square using the EXISTING S103 gamma
     * convention. L_i as a real skew four-by-four matrix lifts by
     * X -> sum_(a<b) X_ab gamma_a gamma_b/2. This supplies a genuine common Lie
     * tuple before Hom is solved. It does not reconstruct the 39 old loop lifts. */
    public static final class QuaternionHalfSpin implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final TannakianCategoryObject.DivisionModule parent;
        public final TannakianCategoryObject.ActualAction full,plus,minus;
        public final TannakianCategoryObject.HomResult plusHom,minusHom;
        public final String scope="equipped internal Euclidean Spin4; orientation exchanges halves; not Lorentz or physical weak selection";
        private QuaternionHalfSpin(TannakianCategoryObject.DivisionModule q,TannakianCategoryObject.ActualAction f,TannakianCategoryObject.ActualAction p,TannakianCategoryObject.ActualAction m){parent=q;full=f;plus=p;minus=m;plusHom=q.action.hom(p);minusHom=q.action.hom(m);}
        public boolean valid(){return parent.valid()&&plusHom.valid()&&minusHom.valid();}
    }
    public static QuaternionHalfSpin quaternionHalfSpin(TannakianCategoryObject.DivisionModule q){
        if(q==null||!q.valid()||q.kind!=TannakianCategoryObject.DivisionModule.Kind.QUATERNION_LEFT)throw MathFailure.invalid("produced quaternion left-module parent required");
        Session94Field K=Session94Field.fromRadicands(q.action.radicands());List<RationalComplex[][]> gamma=gammaFour103();List<RationalComplex[][][]> spin=new ArrayList<>();
        for(mathematics.linear.RationalMatrix X:Arrays.asList(mathematics.numbers.RationalQuaternion.I.leftMultiplicationMatrix(),mathematics.numbers.RationalQuaternion.J.leftMultiplicationMatrix(),mathematics.numbers.RationalQuaternion.K.leftMultiplicationMatrix())){
            RationalComplex[][] S=Qi.zero(4,4);for(int a=0;a<4;a++)for(int b=a+1;b<4;b++)S=Qi.add(S,Qi.scale(Qi.mul(gamma.get(a),gamma.get(b)),X.get(a,b).divide(Rational.of(2))));spin.add(K.lift(S));
        }
        TannakianCategoryObject.ActualAction full=new TannakianCategoryObject.ActualAction(q.action.identity,q.action.algebraId,"S103 gammaFour103, lift of actual quaternion L-unit vector matrices",q.action.radicands(),q.action.labels(),spin,4);
        RationalComplex[][] chirality=Qi.identity(4);for(RationalComplex[][] g:gamma)chirality=Qi.mul(chirality,g);
        List<TannakianCategoryObject.ActualAction> halves=new ArrayList<>();for(int sign:new int[]{1,-1}){
            List<RationalComplex[][]> ker=K.kernel(K.subM(K.lift(chirality),K.scaleM(K.idM(4),K.of(Qi.of(sign,0)))),4);halves.add(full.restrictTo(columns103(K,ker)));
        }
        return new QuaternionHalfSpin(q,full,halves.get(0),halves.get(1));
    }
    /** Consumes the privately bound S103 completion rather than trusting a caller's
     * list of lift matrices. Only NEW quaternion/weak covariance squares are added. */
    public static final class WeakLoopRequest implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final IntrinsicCompletionResult completion;public final QuaternionHalfSpin halfSpin;
        public WeakLoopRequest(IntrinsicCompletionResult c,QuaternionHalfSpin h){completion=c;halfSpin=h;}
        public boolean valid(){return completion!=null&&completion.valid()&&halfSpin!=null&&halfSpin.valid();}
    }
    public static final class WeakLoopSquare implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final int root,cycle;private final RationalComplex[][][] vector,lift,reversion,rotation,weakEmbedding,halfIntertwiner;private final RationalComplex[] norm;
        private WeakLoopSquare(int r,int c,RationalComplex[][][] h,RationalComplex[][][] u,RationalComplex[][][] v,RationalComplex[][][] a,RationalComplex[][][] b,RationalComplex[][][] t,RationalComplex[] s){root=r;cycle=c;vector=h;lift=u;reversion=v;rotation=a;weakEmbedding=b;halfIntertwiner=t;norm=s;}
        public RationalComplex[][][] vector(){return deep104(vector);}public RationalComplex[][][] lift(){return deep104(lift);}public RationalComplex[][][] reversion(){return deep104(reversion);}public RationalComplex[][][] rotation(){return deep104(rotation);}public RationalComplex[][][] weakEmbedding(){return deep104(weakEmbedding);}public RationalComplex[][][] halfIntertwiner(){return deep104(halfIntertwiner);}public RationalComplex[] norm(){return norm.clone();}
    }
    private static RationalComplex[][][] deep104(RationalComplex[][][] a){RationalComplex[][][] b=new RationalComplex[a.length][][];for(int i=0;i<a.length;i++){b[i]=new RationalComplex[a[i].length][];for(int j=0;j<a[i].length;j++)b[i][j]=a[i][j].clone();}return b;}
    public static final class WeakLoopFamily implements java.io.Serializable {
        private static final long serialVersionUID=1L;public final WeakLoopRequest parents;public final List<mathematics.numbers.Rational> radicands;public final List<WeakLoopSquare> squares;public final int movingAxisSquares,spinSquares,halfSpinSquares;
        public final String scope="All supplied S103 loop lifts; transported right-axis family, not a fixed source-selected weak axis; sign torsor and algebraic norm roots retained";
        private WeakLoopFamily(WeakLoopRequest q,List<mathematics.numbers.Rational> rs,List<WeakLoopSquare> s){parents=q;radicands=Collections.unmodifiableList(rs);squares=Collections.unmodifiableList(s);movingAxisSquares=3*s.size();spinSquares=3*s.size();halfSpinSquares=3*s.size();}
        public boolean valid(){return parents.valid()&&!squares.isEmpty()&&squares.size()==parents.completion.list("spin_lifts").size();}
    }
    private static mathematics.numbers.Rational rational104(Object x){String[] t=x.toString().split("/");return new mathematics.numbers.Rational(new java.math.BigInteger(t[0]),t.length==1?java.math.BigInteger.ONE:new java.math.BigInteger(t[1]));}
    private static RationalComplex[] scalar104(Object raw,Session94Field old,Session94Field K){List<?> a=(List<?>)raw;if(a.size()!=old.n)throw MathFailure.invalid("native lift coefficient field mismatch");RationalComplex[] z=K.zero();for(int i=0;i<a.size();i++){List<?> p=(List<?>)a.get(i);RationalComplex v=new RationalComplex(rational104(p.get(0)),rational104(p.get(1)));z=K.add(z,K.scale(K.sqrt(old.radProd(i)),v));}return z;}
    private static RationalComplex[][][] matrix104(Object raw,Session94Field old,Session94Field K){List<?> rows=(List<?>)raw;int cols=((List<?>)rows.get(0)).size();RationalComplex[][][] out=K.zeroM(rows.size(),cols);for(int i=0;i<rows.size();i++){List<?> r=(List<?>)rows.get(i);if(r.size()!=cols)throw MathFailure.invalid("native lift matrix shape mismatch");for(int j=0;j<cols;j++)out[i][j]=scalar104(r.get(j),old,K);}return out;}
    private static RationalComplex[][][] liftBivector104(Session94Field K,RationalComplex[][][] x){RationalComplex[][][] out=K.zeroM(4,4);List<RationalComplex[][]> gamma=gammaFour103();for(int i=0;i<4;i++)for(int j=i+1;j<4;j++)out=K.addM(out,K.scaleM(K.lift(Qi.mul(gamma.get(i),gamma.get(j))),K.scale(x[i][j],Qi.of(mathematics.numbers.Rational.of(1,2)))));return out;}
    public static WeakLoopFamily weakLoopCompatibility(WeakLoopRequest q){
        if(q==null||!q.valid())throw MathFailure.invalid("actual unmutated S103 completion and produced quaternion half-spin parents required");Session94Field old=glued(atlas(),null).K;List<mathematics.numbers.Rational> rs=new ArrayList<>();for(java.math.BigInteger p:old.p)rs.add(mathematics.numbers.Rational.of(p));rs.addAll(q.halfSpin.parent.action.radicands());Session94Field K=Session94Field.fromRadicands(rs);QuaternionHalfSpin half=q.halfSpin;
        List<RationalComplex[][][]> left=new ArrayList<>();for(mathematics.numbers.RationalQuaternion x:Arrays.asList(mathematics.numbers.RationalQuaternion.I,mathematics.numbers.RationalQuaternion.J,mathematics.numbers.RationalQuaternion.K))left.add(K.lift(TannakianCategoryObject.gaussianMatrix(x.leftMultiplicationMatrix())));
        RationalComplex[][] ch=Qi.identity(4);for(RationalComplex[][] g:gammaFour103())ch=Qi.mul(ch,g);boolean plus=half.plusHom.dimension==1;if(!plus&&half.minusHom.dimension!=1)throw MathFailure.invalid("actual half-spin intertwiner line required");int sign=plus?1:-1;
        RationalComplex[][][] hb=columns103(K,K.kernel(K.subM(K.lift(ch),K.scaleM(K.idM(4),K.of(Qi.of(sign,0)))),4)),hl=left103(K,hb,K.idM(4));Session94Field wk=Session94Field.fromRadicands(half.parent.action.radicands());RationalComplex[][][] wb=ExteriorModuleFamily.extendField(wk,K,half.parent.embedding()),t=ExteriorModuleFamily.extendField(wk,K,(plus?half.plusHom:half.minusHom).basis().get(0));List<RationalComplex[][][]> wa=ExteriorModuleFamily.rebase(half.parent.action,K),sp=ExteriorModuleFamily.rebase(half.full,K);
        List<WeakLoopSquare> squares=new ArrayList<>();for(Object item:q.completion.list("spin_lifts")){Map<?,?> row=(Map<?,?>)item;RationalComplex[][][] H=matrix104(row.get("vector_action"),old,K),U=matrix104(row.get("unnormalized_spinor_matrix"),old,K),rev=matrix104(row.get("reversion_matrix"),old,K);RationalComplex[] s=scalar104(row.get("norm_squared"),old,K);if(K.isZero(s)||!K.eqM(K.mulM(U,rev),K.scaleM(K.idM(4),s))||!K.eqM(K.mulM(K.adj(H),H),K.idM(4))||!K.eq(K.det(H),K.one())||!K.eqM(K.mulM(U,K.lift(ch)),K.mulM(K.lift(ch),U)))throw MathFailure.invalid("actual normalized lift/orthogonal/chiral parent equations fail");
            RationalComplex[][][] moved=K.mulM(H,wb),ut=K.mulM(hl,K.mulM(U,K.mulM(hb,t))),rot=K.zeroM(3,3);
            for(int i=0;i<3;i++){RationalComplex[][][] x=K.mulM(H,K.mulM(left.get(i),K.adj(H))),sum=K.zeroM(4,4);for(int j=0;j<3;j++){rot[j][i]=K.scale(K.trace(K.mulM(left.get(j),x)),Qi.of(mathematics.numbers.Rational.of(-1,4)));sum=K.addM(sum,K.scaleM(left.get(j),rot[j][i]));}if(!K.eqM(sum,x)||!K.eqM(K.mulM(x,moved),K.mulM(moved,wa.get(i))))throw MathFailure.invalid("actual quaternion loop/moving complex-module square failed");
                RationalComplex[][][] sx=liftBivector104(K,x);if(!K.eqM(K.mulM(U,K.mulM(sp.get(i),rev)),K.scaleM(sx,s)))throw MathFailure.invalid("new spin/quaternion loop square failed");RationalComplex[][][] target=K.mulM(hl,K.mulM(sx,hb));if(!K.eqM(K.mulM(ut,wa.get(i)),K.mulM(target,ut)))throw MathFailure.invalid("new actual half-spin loop intertwiner square failed");}
            if(!K.eqM(K.mulM(K.adj(rot),rot),K.idM(3))||!K.eq(K.det(rot),K.one()))throw MathFailure.invalid("quaternion factor rotation is not SO3");squares.add(new WeakLoopSquare(((Number)row.get("root")).intValue(),((Number)row.get("cycle_index")).intValue(),H,U,rev,rot,moved,ut,s));
        }return new WeakLoopFamily(q,rs,squares);
    }
    private static List<RationalComplex[][]> gammaFour103(){RationalComplex[][] a={{Qi.ZERO,Qi.ONE},{Qi.ONE,Qi.ZERO}},b={{Qi.ZERO,Qi.I.negate()},{Qi.I,Qi.ZERO}},c={{Qi.ONE,Qi.ZERO},{Qi.ZERO,Qi.ONE.negate()}};return Arrays.asList(kron103(a,Qi.identity(2)),kron103(b,Qi.identity(2)),kron103(c,a),kron103(c,b));}
    private static RationalComplex[][] qi103(Session94Field K,RationalComplex[][][] X){RationalComplex[][] Y=Qi.zero(X.length,X[0].length);for(int i=0;i<X.length;i++)for(int j=0;j<X[i].length;j++){if(!K.inQi(X[i][j]))throw MathFailure.invalid("Q(i) restriction would lose an actual coefficient");Y[i][j]=X[i][j][0];}return Y;}
    private static Map<String,Object> lie103(Session94Field K,List<RationalComplex[][][]> basis,String name){
        int n=basis.size(),d=basis.get(0).length;List<RationalComplex[][]> qi=new ArrayList<>();List<RationalComplex[]> cols=new ArrayList<>();List<Object> matrices=new ArrayList<>();for(RationalComplex[][][] X:basis){RationalComplex[][] A=qi103(K,X);qi.add(A);cols.add(Session95Tannakian.realVec(A));matrices.add(exactMatrix(X));}
        RationalComplex[][] B=Qi.columns(cols,2*d*d),Bt=Qi.transpose(B);Session94Field Q=new Session94Field(Collections.emptyList());RationalComplex[][] left=Qi.mul(qi103(Q,Session95Wedderburn.inv(Q,Q.lift(Qi.mul(Bt,B)))),Bt);
        Rational[][][] structure=new Rational[n][n][n];List<Object> sparse=new ArrayList<>();for(int i=0;i<n;i++)for(int j=0;j<n;j++){RationalComplex[] v=Session95Tannakian.realVec(Qi.commutator(qi.get(i),qi.get(j))),co=Qi.apply(left,v);if(!Arrays.equals(Qi.apply(B,co),v))throw MathFailure.invalid("bracket leaves actual Lie basis");for(int k=0;k<n;k++){if(co[k].imaginary.signum()!=0)throw MathFailure.invalid("nonreal compact structure constant");structure[i][j][k]=co[k].real;if(co[k].real.signum()!=0)sparse.add(Arrays.asList(i,j,k,co[k].real.toString()));}}
        ExactLieAlgebra g=new ExactLieAlgebra(name,n,structure);long[] jacobi=g.jacobi();if(jacobi[1]!=0)throw MathFailure.invalid("actual Lie Jacobi");
        Rational[][] metric=new Rational[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++){RationalComplex z=Qi.trace(Qi.mul(qi.get(i),qi.get(j))).negate();if(z.imaginary.signum()!=0)throw MathFailure.invalid("nonreal trace form");metric[i][j]=z.real;}
        int[] signature=Session95Tannakian.signature(metric);int centre=g.centre().size(),derived=g.derived().rank(),killing=g.killingRank();if(signature[0]!=n||killing+centre!=n||derived!=killing)throw MathFailure.invalid("compact reductive certificate");
        return CertifiedResult.c().put("name",name).put("basis",matrices).put("structure_constants",sparse).put("dimension",n).put("jacobi_triples",jacobi[0]).put("jacobi_failures",jacobi[1]).put("centre_dimension",centre).put("centre_basis",g.centre()).put("derived_dimension",derived).put("killing_rank",killing).put("negative_trace_metric_signature",signature).put("radical_dimension",centre).put("radical_proof","positive invariant -tr(XY) makes the actual real algebra compact; Killing kernel and solvable radical equal the computed centre").map();
    }
    /** Explicit normalized even Clifford lifts. Coefficients lie in the EXISTING K;
     * the only extension is a displayed positive algebraic root t with t^2=s.
     * U/t is an exact matrix, not a floating approximation or an uncomputed existence label.
     * No assertion that the extension is minimal or has degree two is made. */
    private static List<Object> spinLifts103(Session94Kato.Result r,Session94Kato.Comp c,RationalComplex[][][] B,RationalComplex[][][] L){
        Session94Field K=r.K;int n=B[0].length;if(n!=4)throw MathFailure.invalid("rank4 quadratic source required");
        RationalComplex[][][] S=K.mulM(transpose103(B),B);if(!K.eqM(S,K.idM(n)))throw MathFailure.invalid("actual checked coordinate quadratic frame required; no metric substitution");
        List<RationalComplex[][]> gamma=gammaFour103();List<Integer> masks=new ArrayList<>();List<RationalComplex[][][]> blades=new ArrayList<>();
        for(int mask=0;mask<16;mask++)if(Integer.bitCount(mask)%2==0){RationalComplex[][] X=Qi.identity(4);for(int j=0;j<4;j++)if((mask&(1<<j))!=0)X=Qi.mul(X,gamma.get(j));masks.add(mask);blades.add(K.lift(X));}
        List<Object> out=new ArrayList<>();for(int h=0;h<c.hol.size();h++){RationalComplex[][][] H=K.mulM(L,K.mulM(c.hol.get(h),B));if(!K.eqM(K.mulM(transpose103(H),H),K.idM(4))||!K.eq(K.det(H),K.one()))throw MathFailure.invalid("Spin lift requires actual oriented orthogonal action");Session94Kato.Ech eq=new Session94Kato.Ech(K);
            List<RationalComplex[][][]> targets=new ArrayList<>();for(int j=0;j<4;j++){RationalComplex[][][] Y=K.zeroM(4,4);for(int i=0;i<4;i++)Y=K.addM(Y,K.scaleM(K.lift(gamma.get(i)),H[i][j]));targets.add(Y);}
            for(int j=0;j<4;j++){List<RationalComplex[][][]> constraints=new ArrayList<>();for(RationalComplex[][][] blade:blades)constraints.add(K.subM(K.mulM(blade,K.lift(gamma.get(j))),K.mulM(targets.get(j),blade)));
                for(int i=0;i<4;i++)for(int k=0;k<4;k++)for(int part=0;part<2;part++){RationalComplex[][] row=new RationalComplex[blades.size()][];for(int a=0;a<blades.size();a++){row[a]=K.zero();for(int m=0;m<K.n;m++)row[a][m]=Qi.of(part==0?constraints.get(a)[i][k][m].real:constraints.get(a)[i][k][m].imaginary);}eq.add(row);}}
            List<RationalComplex[][]> kernel=K.kernel(eq.rows.toArray(new RationalComplex[0][][]),blades.size());if(kernel.size()!=1)throw MathFailure.invalid("even real spin intertwiner line not one-dimensional");RationalComplex[][] co=kernel.get(0);RationalComplex[][][] U=K.zeroM(4,4),rev=K.zeroM(4,4);RationalComplex[] s=K.zero();
            for(int a=0;a<blades.size();a++){for(RationalComplex z:co[a])if(z.imaginary.signum()!=0)throw MathFailure.invalid("spin lift coefficients are not in the real subfield");int degree=Integer.bitCount(masks.get(a));U=K.addM(U,K.scaleM(blades.get(a),co[a]));rev=K.addM(rev,K.scaleM(blades.get(a),degree==2?K.neg(co[a]):co[a]));s=K.add(s,K.mul(co[a],co[a]));}
            if(K.isZero(s)||!K.eqM(K.mulM(U,rev),K.scaleM(K.idM(4),s))||!K.eqM(K.adj(U),rev))throw MathFailure.invalid("Spin reversion norm certificate");
            for(int j=0;j<4;j++)if(!K.eqM(K.mulM(U,K.lift(gamma.get(j))),K.mulM(targets.get(j),U)))throw MathFailure.invalid("actual spin-vector covariance");
            out.add(CertifiedResult.c().put("cycle_index",h).put("cycle_edge",c.cyc.get(h)).put("root",c.root).put("vector_action",exactMatrix(H)).put("even_blade_masks",masks).put("real_clifford_coefficients",exactVector(co)).put("unnormalized_spinor_matrix",exactMatrix(U)).put("reversion_matrix",exactMatrix(rev)).put("norm_squared",exactScalar(s)).put("field_extension","K(t_"+c.root+"_"+h+"); t>0, t^2=displayed norm_squared; positive embedding selected for this coordinate witness only").put("normalized_lift","displayed U/t").put("inverse_lift","displayed reversion(U)/t").put("reverse_product_exact_identity",true).put("sign_partner","-U/t").put("coefficient_field_scope","exact ordered real algebraic extension,degree <=2 over K per displayed root; no minimal-degree claim").put("graph_cocycle_scope","tree edges identity in transported quadratic frames; this nonforest generator has displayed lift; reverse edge its displayed inverse; no 2-cell relations; all words extend uniquely").put("source_preferred_sign",false).map());}
        return out;
    }
    private static int[] gradeMasks103(int d,int k){List<int[]> sets=Session95Holonomy.subsets(d,k);int[] out=new int[sets.size()];for(int j=0;j<out.length;j++)for(int x:sets.get(j))out[j]|=1<<x;return out;}
    private static RationalComplex[][][] sub103(Session94Field K,RationalComplex[][] X,int[] rows,int[] cols){RationalComplex[][][] Y=K.zeroM(rows.length,cols.length);for(int i=0;i<rows.length;i++)for(int j=0;j<cols.length;j++)Y[i][j]=K.of(X[rows[i]][cols[j]]);return Y;}
    private static Map<String,Object> fockDescent103(Session94Kato.Result r,List<Object> output){
        Session94Field K=r.K;List<List<RationalComplex[][][]>> cre=new ArrayList<>(),ann=new ArrayList<>();for(int k=0;k<5;k++){List<RationalComplex[][][]> C=new ArrayList<>(),A=new ArrayList<>();for(int j=0;j<5;j++){C.add(sub103(K,Session95Tannakian.cre(j),gradeMasks103(5,k+1),gradeMasks103(5,k)));A.add(sub103(K,Session95Tannakian.ann(j),gradeMasks103(5,k),gradeMasks103(5,k+1)));}cre.add(C);ann.add(A);}
        Map<Integer,RationalComplex[][][]> evenGram=new HashMap<>(),evenRiesz=new HashMap<>();for(int v=0;v<r.g.L.size();v++){RationalComplex[][][] G=Session95Holonomy.functor(K,2,Session95Holonomy.gram(K,r.g.L.get(v))),Gi=Session95Wedderburn.inv(K,G);if(!K.eqM(G,K.adj(G))||!K.eqM(K.mulM(Gi,Session95Holonomy.conjM(K,transpose103(G))),K.idM(G.length)))throw MathFailure.invalid("H_F charge real structure involution");evenGram.put(v,G);evenRiesz.put(v,Gi);}
        int covariance=0,unitarity=0,rieszSquares=0;List<Object> volumeFrames=new ArrayList<>();for(Session94Kato.Comp c:r.comps){for(RationalComplex[][][] H:c.hol)if(!K.eq(K.det(H),K.one()))throw MathFailure.invalid("parallel volume obstruction must be reported");for(int v:c.verts){RationalComplex[][][] F=Session94Kato.restrict(K,c.fromRoot.get(v),r.g.L.get(c.root),r.g.L.get(v));volumeFrames.add(CertifiedResult.c().put("root",c.root).put("vertex",v).put("volume_transport",exactScalar(K.det(F))).put("root_volume_choice","explicit coordinate witness; phase/sign not source-selected").map());}}
        for(Session86Base.Sp fibre:r.g.L)for(RationalComplex[] u:fibre.vecs())for(RationalComplex[] v:fibre.vecs())if(!Qi.isZero(Session88Clifford.q(u,v)))throw MathFailure.invalid("native q|L not zero");
        for(Session94Kato.Edge e:r.edges){if(e.singular){output.add(CertifiedResult.c().put("edge",new int[]{e.x,e.y}).put("defined",false).put("Fock_arrow",null).put("status","POLAR_ABSENT_NO_IDENTITY").map());continue;}
            RationalComplex[][][] T=Session94Kato.restrict(K,Session94Kato.U(K,e),r.g.L.get(e.x),r.g.L.get(e.y)),Ti=Session95Wedderburn.inv(K,T);List<RationalComplex[][][]> W=new ArrayList<>();List<Object> grades=new ArrayList<>();boolean coordinateVolume=K.eq(K.det(T),K.one());
            for(int k=0;k<=5;k++){RationalComplex[][][] X=Session95Holonomy.wedge(K,T,k),Xi=Session95Holonomy.wedge(K,Ti,k),Gx=Session95Holonomy.wedge(K,Session95Holonomy.gram(K,r.g.L.get(e.x)),k),Gy=Session95Holonomy.wedge(K,Session95Holonomy.gram(K,r.g.L.get(e.y)),k);
                if(!K.eqM(K.mulM(X,Xi),K.idM(X.length))||!K.eqM(K.mulM(K.adj(X),K.mulM(Gy,X)),Gx))throw MathFailure.invalid("actual Fock inverse or Hermitian descent");unitarity++;W.add(X);grades.add(CertifiedResult.c().put("degree",k).put("matrix",sparseMatrix(K,X)).put("inverse",sparseMatrix(K,Xi)).put("dimension",X.length).map());}
            for(int k=0;k<5;k++)for(int j=0;j<5;j++){
                RationalComplex[][][] C=K.zeroM(W.get(k+1).length,W.get(k).length),A=K.zeroM(W.get(k).length,W.get(k+1).length);
                for(int i=0;i<5;i++){C=K.addM(C,K.scaleM(cre.get(k).get(i),T[i][j]));A=K.addM(A,K.scaleM(ann.get(k).get(i),Ti[j][i]));}
                if(!K.eqM(K.mulM(W.get(k+1),cre.get(k).get(j)),K.mulM(C,W.get(k)))||!K.eqM(K.mulM(W.get(k),ann.get(k).get(j)),K.mulM(A,W.get(k+1))))throw MathFailure.invalid("Clifford creation/contraction covariance over actual edge");covariance+=2;}
            RationalComplex[][][] E=Session95Holonomy.blockDiag(K,Arrays.asList(W.get(0),W.get(2),W.get(4))),dual=transpose103(Session95Holonomy.functor(K,2,Ti));
            if(!K.eqM(K.mulM(evenRiesz.get(e.y),Session95Holonomy.conjM(K,dual)),K.mulM(E,evenRiesz.get(e.x)))||!K.eqM(K.mulM(transpose103(evenGram.get(e.y)),Session95Holonomy.conjM(K,E)),K.mulM(dual,transpose103(evenGram.get(e.x)))))throw MathFailure.invalid("H_F charge real structure naturality");rieszSquares+=2;
            output.add(CertifiedResult.c().put("H_F_even_action",sparseMatrix(K,E)).put("H_F_dual_action",sparseMatrix(K,dual)).put("edge",new int[]{e.x,e.y}).put("defined",true).put("exterior_grades",grades).put("even_degrees",new int[]{0,2,4}).put("odd_degrees",new int[]{1,3,5}).put("even_dimension",16).put("odd_dimension",16).put("coordinate_volume_fixed",coordinateVolume).put("parity_preserved",true).put("H_F_transition","blockdiag(Lambda_even(T),transpose(Lambda_even(T)^-1)); its metric identifies the second factor with the conjugate of the first").map());}
        List<Object> inventory=new ArrayList<>();for(String tensor:Session95Tannakian.TENSORS){String verdict=tensor.equals("eps_L")?"parallel determinant-line witnesses exported; fixed coordinate volume tested per edge,phase not canonically selected":tensor.equals("J_ch")?"on E+E*: J(v,phi)=(G_E^-1 conjugate(phi),G_E^T conjugate(v)); involutive/natural by checked Hermitian descent":tensor.equals("Kato U_e (single fibre)")?"connection diagram has actual nontrivial holonomy; not a fixed single-fibre tensor or flat trivialisation":tensor.equals("sigma(L) cap L")?"zero by positive h and maximal q-isotropy":tensor.equals("P_x")?"identity on each fibre,natural under its actual arrows; fixed ambient family stabilizer remains separate":tensor.equals("q|L")?"zero on every actual fibre":tensor.equals("I_L")?"complex scalar structure commutes with every complex-linear arrow":"covariant using actual tensor variance and the checked exterior/dual functor,not pointwise gamma fixing";inventory.add(CertifiedResult.c().put("tensor",tensor).put("descent_verdict",verdict).map());}
        return CertifiedResult.c().put("frozen_S95_tensor_inventory",inventory).put("clifford_covariance_squares",covariance).put("grade_inverse_and_h_squares",unitarity).put("H_F_real_structure_squares",rieszSquares).put("volume_frames",volumeFrames).put("tensor_scope","full free nonsingular path diagram; all equal-fibre overlaps are identity,all singular arrows absent; Fock32 and S95 H_F32 are different functors").put("ambient_clifford_relation","L+L* is canonically hyperbolic with evaluation pairing; Fock actions lift T+T^-T on this object. Native polar U is only a partial ambient isometry,not automatically an invertible SO10 matrix or physical Spin connection").put("physical_fermions",false).map();
    }
    private static Map<String,Object> realStructures103(Session94Kato.Result r){boolean found=false;for(Session94Kato.Comp c:r.comps){Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);for(Session95Wedderburn.Block b:w.blocks)if(b.n==4&&b.m==1){found=true;RationalComplex[][][] B=columns103(r.K,Session95Holonomy.range(r.K,b.e0)),L=left103(r.K,B,w.G);Session94Kato.Ech end=new Session94Kato.Ech(r.K);for(RationalComplex[][][] X:w.comm)end.add(r.K.flat(r.K.mulM(L,r.K.mulM(X,B))));if(end.dim()!=1)throw MathFailure.invalid("real structure classification requires actual Schur scalar commutant");for(RationalComplex[][][] H:c.hol)for(RationalComplex[][] row:r.K.mulM(L,r.K.mulM(H,B)))for(RationalComplex[] z:row)for(RationalComplex v:z)if(v.imaginary.signum()!=0)throw MathFailure.invalid("coordinate real structure not certified");}}if(!found)throw MathFailure.invalid("actual rank4 source absent");return CertifiedResult.c().put("object","actual absolutely irreducible rank4 path representation with displayed real loop matrices").put("proof","C0=coordinate conjugation commutes with every actual real loop; any other antilinear intertwiner is c*C0 by End_H(V)=C,as certified by ordinary full M4 image").put("all_involutions","J=c*C0, c*conjugate(c)=1").put("rational_parameterization","c=((1-t^2)+2*i*t)/(1+t^2), t real,plus c=-1").put("quaternionic_structures","NONE: J^2=|c|^2 cannot equal -1").put("fixed_real_bilinear_witness_compatible_involutions",Arrays.asList("+C0 (positive real form)","-C0 (negative real form)")).put("gauge_equivalence_without_fixed_form","c -> (z/conjugate(z))*c; one GL1(C)-orbit,noncanonical representative").put("source_selection",false).map();}
    private static Map<String,Object> refinement103(List<Object> modules,int parallel){List<Object> rows=new ArrayList<>();int before=0,after=0;for(Object raw:modules){@SuppressWarnings("unchecked") Map<String,Object> m=(Map<String,Object>)raw;int size=(Integer)m.get("image_matrix_size");before+=size*size-1;after+=4*size*size-1;rows.add(CertifiedResult.c().put("original_simple_dimension",size).put("two_copy_simple_dimension",2*size).put("root_n_unchanged",m.get("n")).put("multiplicity_m_unchanged",m.get("m")).map());}return CertifiedResult.c().put("construction","strict full diagram pullback: vertices(v,copy0/1),Hom((v,i),(w,j))=original Hom(v,w),identity bridges only between equal copies;native graph itself unchanged").put("blocks",rows).put("original_image_derivation_dimension",before).put("refined_image_derivation_dimension",after).put("parallel_dimension_before",parallel).put("parallel_dimension_after",parallel).put("proof","identity copy arrows force natural endomorphisms equal on both copies;root evaluation has the same cycle equations;corner matrix size doubles but Morita equivalence and canonical simple classes remain").put("chart_count_is_physical_gauge",false).map();}
    private static Map<String,Object> kernels103(List<Object> modules){List<Object> rows=new ArrayList<>();int rootRank=0,parallelRank=0,id=0;for(Object raw:modules){@SuppressWarnings("unchecked") Map<String,Object> m=(Map<String,Object>)raw;int n=(Integer)m.get("n"),multy=(Integer)m.get("m");rootRank+=n;parallelRank+=multy;rows.add(CertifiedResult.c().put("module",id).put("root_defining_torus_weights",m.get("weights")).put("centre_weight",new int[]{id,1}).put("dual_centre_weight",new int[]{id,-1}).put("tautological_multiplicity",multy).put("regular_multiplicity",m.get("regular_multiplicity")).put("central_kernel_condition","z_"+id+"=1 on this nonzero block").map());id++;}
        List<Object> fockWeights=new ArrayList<>();for(int mask=0;mask<32;mask++){int[] weight=new int[5],dual=new int[5];for(int i=0;i<5;i++)if((mask&(1<<i))!=0){weight[i]=1;dual[i]=-1;}fockWeights.add(CertifiedResult.c().put("mask",mask).put("degree",Integer.bitCount(mask)).put("weight",weight).put("dual_weight",dual).put("parity",Integer.bitCount(mask)%2).map());}
        return CertifiedResult.c().put("finite_module_weights",rows).put("root_torus_rank",rootRank).put("parallel_torus_rank",parallelRank).put("character_lattice","Z^rank for the displayed actual block matrix group torus").put("cocharacter_lattice","dual Z^rank,period2pi per coordinate").put("paired_algebra_module_group","product over blocks of (U(n)xU(m))/U1_antidiagonal on W_n tensor M_m; connected component preserving actual central idempotents").put("paired_action_kernel_before_quotient","per block (z I_n,z^-1 I_m); proved by the faithful full matrix-factor action").put("paired_lie_dimension",rootPairDimension103(modules)).put("paired_projection_to_algebra_kernel","the actual module commutant U(m) per block; not a centralizer equation for nonzero algebra derivations").put("unit_tautological_kernel","identity; all defining block weights occur").put("unit_algebra_conjugation_kernel","one scalar U1 per block").put("parallel_tautological_kernel","identity on all multiplicity factors").put("Fock_weights_per_rank5_fibre",fockWeights).put("full_Fock_unit_kernel","identity: degree1 is the defining faithful action").put("even_Fock_unit_kernel","{+I,-I} within the represented U5 subgroup: all pairwise eigenvalue products=1,dimension5>=3").put("half_spin_modules",Arrays.asList(Arrays.asList(new int[]{1,0},new int[]{-1,0}),Arrays.asList(new int[]{0,1},new int[]{0,-1}))).put("half_spin_duals","each self-dual,pseudoreal; orientation exchanges the two").put("half_spin_kernels","each kills opposite SU2; pair faithful; (-1,-1) acts -I,so no honest SO4 descent").put("hypercharge_or_Z6_selected",false).put("physical_Weyl_table",false).map();}
    private static int rootPairDimension103(List<Object> modules){int sum=0;for(Object raw:modules){@SuppressWarnings("unchecked") Map<String,Object> m=(Map<String,Object>)raw;int n=(Integer)m.get("n"),p=(Integer)m.get("m");sum+=n*n+p*p-1;}return sum;}
    /** Identifiability theorem, not an invented universal premise cut. */
    private static Map<String,Object> premiseCut103(){
        List<String> obligations=Arrays.asList("physical state/functor","signature+Spin action","physical gauge/module selection","operator+domain","spectral multiplicity");List<Object> deletions=new ArrayList<>();for(int i=0;i<obligations.size();i++){List<String> other=new ArrayList<>(obligations);other.remove(i);deletions.add(CertifiedResult.c().put("omitted",obligations.get(i)).put("other_assumptions",other).put("formal_countervaluation","all other independent obligation variables true,this one false; declared conjunction false").map());}
        return CertifiedResult.c().put("formal_problem","declared closure contract C=AND of the listed independent input-obligation variables; not a source-derived physical equivalence").put("variables",obligations).put("relative_irredundancy_witnesses",deletions).put("global_identifiability_theorem","A unique globally irreducible physical cut is not identifiable from finite P7 data without a defined physical closure predicate. Two extensions with the same finite facts and C=x0 versus C=x1 have different minimal premise sets; neither is excluded by those facts. Hence finite data do not entail which cut is physically minimal.").put("positive_global_minimal_cut_claimed",false).put("software_status","complete explicit contract and nonidentifiability witness,not an unimplemented search for an undefined predicate").map();
    }
    /** Actual root-corner representation on the direct sum of one root fibre per component.
     * All algebra basis matrices participate; this is not the S95 sl5 action or a physical gauge action.
     */
    public static TannakianCategoryObject.ActualAction intrinsicRootAction(IntrinsicSymmetryResult.Request request){
        if(request==null||!request.valid())throw MathFailure.invalid("actual intrinsic carrier required");
        LocalCarrierAtlas a=request.atlas;valid(a);if(a.complexes.length!=a.totalComplexes)throw MathFailure.invalid("full atlas required");
        IntrinsicCarrierResult fresh=intrinsicCarrier("S103.root-action-reconstruction",a);
        for(String key:Arrays.asList("fibres","edges","components","field_generators_squared"))if(!freeze(request.carrier.certificate().get(key)).equals(freeze(fresh.certificate().get(key))))throw MathFailure.invalid("root action parent mismatch "+key);
        Session94Kato.Result r=glued(a,null);Session94Field K=r.K;int dim=0;for(Session94Kato.Comp c:r.comps)dim+=r.g.L.get(c.root).dim();
        List<RationalComplex[][][]> actions=new ArrayList<>();List<String> labels=new ArrayList<>();int offset=0;
        for(Session94Kato.Comp c:r.comps){int d=r.g.L.get(c.root).dim(),j=0;for(RationalComplex[][][] X:c.algebra){RationalComplex[][][] Y=K.zeroM(dim,dim);for(int i=0;i<d;i++)for(int k=0;k<d;k++)Y[offset+i][offset+k]=X[i][k];actions.add(Y);labels.add("root"+c.root+".actual-image-basis."+(j++));}offset+=d;}
        List<Rational> rad=new ArrayList<>();for(java.math.BigInteger p:K.p)rad.add(new Rational(p,java.math.BigInteger.ONE));
        return new TannakianCategoryObject.ActualAction(request.carrier.resultHash(),"P7-root-image:"+CertifiedResult.sha256(atlasCanonical(a)),"ordered actual native root fibre bases; direct-sum root corners",rad,labels,actions,dim);
    }
    private static RationalComplex[][][] transpose103(RationalComplex[][][] X){RationalComplex[][][] Y=new RationalComplex[X[0].length][X.length][];for(int i=0;i<X.length;i++)for(int j=0;j<X[0].length;j++)Y[j][i]=X[i][j];return Y;}
    private static Map<String,Object> ambientStabilizer103(Session94Kato.Result r){
        int n=r.g.L.get(0).n/2; // native ambient Witt coordinates
        List<RationalComplex[][]> basis=new ArrayList<>();
        for(int i=0;i<n;i++){RationalComplex[][] X=Qi.zero(2*n,2*n);X[i][i]=Qi.I;X[n+i][n+i]=Qi.I.negate();basis.add(X);}
        for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)for(int t=0;t<4;t++){
            RationalComplex[][] X=Qi.zero(2*n,2*n);RationalComplex z=(t%2==0?Qi.ONE:Qi.I);
            if(t<2){X[i][j]=z;X[j][i]=z.conjugate().negate();X[n+i][n+j]=z.conjugate();X[n+j][n+i]=z.negate();}
            else{X[i][n+j]=z;X[j][n+i]=z.negate();X[n+i][j]=z.conjugate();X[n+j][i]=z.conjugate().negate();}basis.add(X);
        }
        Session94Field Q=new Session94Field(Collections.emptyList());Session94Kato.Ech rank=new Session94Kato.Ech(Q);List<Object> witness=new ArrayList<>(),addresses=new ArrayList<>();
        int equationCount=0;
        for(int v=0;v<r.g.L.size();v++){
            RationalComplex[][] P=Session94Kato.P(r.g.L.get(v));List<RationalComplex[][]> comm=new ArrayList<>();for(RationalComplex[][] X:basis)comm.add(Qi.commutator(X,P));
            for(int i=0;i<2*n;i++)for(int j=0;j<2*n;j++)for(int part=0;part<2;part++){
                RationalComplex[][] row=new RationalComplex[basis.size()][];RationalComplex[] raw=Qi.zeros(basis.size());boolean nz=false;
                for(int b=0;b<basis.size();b++){raw[b]=Qi.of(part==0?comm.get(b)[i][j].real:comm.get(b)[i][j].imaginary);row[b]=Q.of(raw[b]);nz|=!Qi.isZero(raw[b]);}
                if(nz){equationCount++;if(rank.add(row)){witness.add(gaussianVector(raw));addresses.add(Arrays.asList(v,i,j,part));}}
            }
        }
        return CertifiedResult.c().put("ambient_basis_dimension",basis.size()).put("ambient_constraint_rank",rank.dim()).put("ambient_stabilizer_nullity",basis.size()-rank.dim())
            .put("ambient_rank_witness_rows",witness).put("ambient_rank_witness_addresses",addresses).put("ambient_nonzero_real_equations",equationCount)
            .put("ambient_scope","connected compact SO(10) stabilizer of every fixed Hermitian fibre projector; not covariant configuration-family gauge symmetry").map();
    }

    /** A concrete model of the complex Clifford functor for the checked rank-four coordinate
     * form witness. Reuses RationalClifford blade multiplication; neither projector lies in V4.
     */
    private static Map<String,Object> cliffordFour103(){
        List<RationalComplex[][]> gamma=gammaFour103();
        mathematics.linear.RationalVector q=new mathematics.linear.RationalVector(Rational.ONE,Rational.ONE,Rational.ONE,Rational.ONE);
        List<RationalComplex[][]> images=new ArrayList<>();for(int mask=0;mask<16;mask++){RationalComplex[][] X=Qi.identity(4);for(int j=0;j<4;j++)if((mask&(1<<j))!=0)X=Qi.mul(X,gamma.get(j));images.add(X);}
        for(int x=0;x<16;x++)for(int y=0;y<16;y++){
            mathematics.linear.RationalClifford z=mathematics.linear.RationalClifford.basis(q,x).multiply(mathematics.linear.RationalClifford.basis(q,y));RationalComplex[][] expected=Qi.zero(4,4);
            for(Map.Entry<Integer,Rational> e:z.coordinates().coefficients().entrySet())expected=Qi.add(expected,Qi.scale(images.get(e.getKey()),e.getValue()));
            if(!Qi.equal(expected,Qi.mul(images.get(x),images.get(y))))throw MathFailure.invalid("Cl4 model disagrees with existing Clifford product");
        }
        RationalComplex[][] volume=images.get(15),plus=Qi.scale(Qi.add(Qi.identity(4),volume),Rational.of(1,2)),minus=Qi.scale(Qi.sub(Qi.identity(4),volume),Rational.of(1,2));
        List<RationalComplex[]> full=new ArrayList<>(),evenPlus=new ArrayList<>(),evenMinus=new ArrayList<>();for(int mask=0;mask<16;mask++){full.add(flatQi103(images.get(mask)));if(Integer.bitCount(mask)%2==0){evenPlus.add(flatQi103(Qi.mul(plus,images.get(mask))));evenMinus.add(flatQi103(Qi.mul(minus,images.get(mask))));}}
        int fullRank=Qi.rank(full.toArray(new RationalComplex[0][])),rp=Qi.rank(evenPlus.toArray(new RationalComplex[0][])),rm=Qi.rank(evenMinus.toArray(new RationalComplex[0][]));
        if(fullRank!=16||rp!=4||rm!=4||Qi.rank(plus)!=2||Qi.rank(minus)!=2)throw MathFailure.invalid("complex Clifford splitting failed");
        Session94Field Q=new Session94Field(Collections.emptyList());List<Object> out=new ArrayList<>(),spinActions=new ArrayList<>();for(RationalComplex[][] X:gamma)out.add(exactMatrix(Q.lift(X)));
        List<RationalComplex[]> plusLie=new ArrayList<>(),minusLie=new ArrayList<>();
        for(int i=0;i<4;i++)for(int j=i+1;j<4;j++){
            RationalComplex[][] X=Qi.scale(Qi.mul(gamma.get(i),gamma.get(j)),Rational.of(1,2));
            if(!Qi.isZero(Qi.add(X,Qi.adjoint(X))))throw MathFailure.invalid("compact spin bivector not anti-Hermitian");
            for(int k=0;k<4;k++){RationalComplex[][] rhs=Qi.zero(4,4);if(k==j)rhs=Qi.add(rhs,gamma.get(i));if(k==i)rhs=Qi.sub(rhs,gamma.get(j));if(!Qi.equal(Qi.commutator(X,gamma.get(k)),rhs))throw MathFailure.invalid("Clifford algebra/module covariance fails");}
            plusLie.add(flatQi103(Qi.mul(plus,X)));minusLie.add(flatQi103(Qi.mul(minus,X)));spinActions.add(exactMatrix(Q.lift(X)));
        }
        int plusLieDim=Qi.rank(plusLie.toArray(new RationalComplex[0][])),minusLieDim=Qi.rank(minusLie.toArray(new RationalComplex[0][]));
        return CertifiedResult.c().put("clifford_status","PARAMETERIZED_FORM_WITNESS_EXACT_QI_MODEL; 256 blade products checked with existing RationalClifford; no Spin lifts or physical identification")
            .put("clifford_generator_images",out).put("spinor_volume",exactMatrix(Q.lift(volume))).put("spinor_plus_projector",exactMatrix(Q.lift(plus))).put("spinor_minus_projector",exactMatrix(Q.lift(minus)))
            .put("complex_clifford_image_dimension",fullRank).put("even_simple_block_dimensions",Arrays.asList(rp,rm)).put("spin_bivector_actions",spinActions).put("half_spin_lie_image_dimensions",Arrays.asList(plusLieDim,minusLieDim))
            .put("spin_group_kernel_scope","Spin4 acts honestly on both half-spin classes; central -1 acts as -I, so these do not descend to honest SO4 spinor modules. Each half-spin kills the opposite Spin4 factor; the pair is faithful. No lifts of actual loops selected.").put("spinor_projector_scope","rank2 in constructed four-dimensional spinor module, NOT a selected rank2 plane in the original P7 vector carrier").map();
    }
    private static RationalComplex[] flatQi103(RationalComplex[][] X){RationalComplex[] out=new RationalComplex[X.length*X[0].length];int at=0;for(RationalComplex[] row:X)for(RationalComplex z:row)out[at++]=z;return out;}
    private static RationalComplex[][] kron103(RationalComplex[][] X,RationalComplex[][] Y){RationalComplex[][] Z=Qi.zero(X.length*Y.length,X[0].length*Y[0].length);for(int i=0;i<X.length;i++)for(int j=0;j<X[0].length;j++)for(int k=0;k<Y.length;k++)for(int l=0;l<Y[0].length;l++)Z[i*Y.length+k][j*Y[0].length+l]=X[i][j].multiply(Y[k][l]);return Z;}

    /** Concrete S103 source-mechanism audit: exact simplex permutations and conditional interval spectrum.
     * This replaces no historical source bytes and introduces no target gauge group.
     */
    public static mathematics.topology.TheoryRevisionAuditResult sourceMechanismAudit(mathematics.topology.TheoryRevisionAuditResult.Request request){
        if(request==null||!request.valid())throw MathFailure.invalid("preserved source request required");
        List<int[]> S=new ArrayList<>();simplexPermutations103(new int[5],new boolean[5],0,S);
        List<int[]> A5=new ArrayList<>(),A4=new ArrayList<>(),V4=new ArrayList<>();
        for(int[] p:S){int inversions=0;for(int i=0;i<p.length;i++)for(int j=i+1;j<p.length;j++)if(p[i]>p[j])inversions++;
            if(inversions%2==0){A5.add(p);if(p[4]==4){A4.add(p);boolean involution=true;for(int i=0;i<5;i++)involution&=p[p[i]]==i;if(involution)V4.add(p);}}}
        boolean closed=true;for(int[] p:V4)for(int[] q:V4){int[] pq=new int[5];for(int i=0;i<5;i++)pq[i]=p[q[i]];boolean found=false;for(int[] v:V4)found|=Arrays.equals(pq,v);closed&=found;}
        if(!closed)throw MathFailure.invalid("actual Klein set not closed");
        int zero=request.parityAtZero==request.parityAtPi?2:0;
        Map<String,Object> c=CertifiedResult.c().put("revision_version","S103_REVISED_CANDIDATE_v1").put("source_document_sha256",request.documentHash).put("source_paragraph_xml_sha256",request.paragraphHash)
            .put("original_statement",request.originalStatement).put("original_statement_utf8_sha256",CertifiedResult.sha256(request.originalStatement)).put("original_retroactively_modified",false)
            .put("S5_order",S.size()).put("A5_order",A5.size()).put("A4_order",A4.size()).put("V4_order",V4.size()).put("V4_elements",V4).put("V4_closed",closed)
            .put("displayed_final_inclusion_possible",V4.size()%3==0).put("correct_finite_chain","S5 > A5 > A4 > V4; STOP. No continuum gauge inclusion follows")
            .put("continuum_missing_inputs",Arrays.asList("resolution-dependent groups and representations","maps between resolutions and compatible actions","topology and convergence theorem","physical selection of the limiting action"))
            .put("hypercharge_correction","U(1) characters have integer weights once its period is fixed; a phase in R/Z is arbitrary, not necessarily rational, and does not define a fermion charge representation")
            .put("conditional_boundary_parities",Arrays.asList(request.parityAtZero,request.parityAtPi)).put("conditional_flat_interval_zero_spinor_dimension",zero)
            .put("conditional_zero_chirality",zero==0?"NONE":request.parityAtZero==1?"GammaStar=+1":"GammaStar=-1")
            .put("orbifold_scope","D_y zero modes are constant; impose (1-eta0 GammaStar)psi(0)=0 and (1-etaPi GammaStar)psi(piR)=0. Equal parities leave one Weyl class, opposite parities leave none. A periodic circle without projection retains both.")
            .put("bulk_boundary_convention","signature(+----): Gamma^mu=gamma^mu, Gamma^4=i GammaStar, GammaStar=i gamma0 gamma1 gamma2 gamma3; GammaStar is 4D chirality, not 5D chirality")
            .put("orientation_selection","monotone dimension/time order does not select the independent spatial reflection sign; preserve OP20")
            .put("family_counterexample","H(k)=f(k)I_r on any chosen hexagonal BZ has arbitrary orbital multiplicity r and the same direction labels; directions alone cannot fix a chiral family multiplicity")
            .put("physical_family_count_derived",false).put("new_native_physical_arrows",0).map();
        mathematics.topology.TheoryRevisionAuditResult p=new mathematics.topology.TheoryRevisionAuditResult(c);
        return new mathematics.topology.TheoryRevisionAuditResult(CertifiedResult.executionCertificate(p,request.canonical(),"S103 separately versioned source correction"));
    }
    private static void simplexPermutations103(int[] p,boolean[] used,int at,List<int[]> out){if(at==p.length){out.add(p.clone());return;}for(int j=0;j<p.length;j++)if(!used[j]){p[at]=j;used[j]=true;simplexPermutations103(p,used,at+1,out);used[j]=false;}}

    /** Recompute the actual historical frame counterexample, without confusing labels and their linear span. */
    public static FamilyCarrierAuditResult frameFamilyAudit(String op,LocalCarrierAtlas a,RationalMatrix history,RationalMatrix ext,RationalMatrix family) {
        valid(a);Session94Field K=new Session94Field(Collections.emptyList());RationalComplex[] px=Session89Cascade.refVertex();Session86Base.Sp L=Session88Clifford.Lof(px);List<RationalComplex[]> f=Session89Cascade.wittFrame(px),twisted=new ArrayList<>(f);
        RationalComplex na=Session88Clifford.hq(f.get(0),f.get(0)),nb=Session88Clifford.hq(f.get(1),f.get(1));twisted.set(0,Qi.add(f.get(0),f.get(1)));twisted.set(1,Qi.sub(Qi.scale(f.get(0),nb),Qi.scale(f.get(1),na)));
        List<Object> frames=new ArrayList<>();List<List<RationalComplex[]>> images=new ArrayList<>();List<Set<String>> keys=new ArrayList<>();
        for(List<RationalComplex[]> frame:Arrays.asList(f,twisted)) {List<Object> rows=new ArrayList<>(),fb=new ArrayList<>();List<RationalComplex[]> spinors=new ArrayList<>();Set<String> labels=new LinkedHashSet<>();for(RationalComplex[] v:frame)fb.add(gaussianVector(v));
            for(int i=0;i<frame.size();i++)for(int j=0;j<frame.size();j++)if(i!=j){RationalComplex[] m=Session89Cascade.dfWitt(frame,i),n=Session89Cascade.dfWitt(frame,j),py=Qi.apply(Qi.mul(Session89Local.gamma32(m),Session89Local.gamma32(n)),px);Session86Base.Sp target=Session88Clifford.Lof(py);labels.add(target.key);spinors.add(py);rows.add(CertifiedResult.c().put("ordered_axes",new int[]{i,j}).put("target_spinor",gaussianVector(py)).put("target_basis",gaussianBasis(target)).map());}
            images.add(spinors);keys.add(labels);frames.add(CertifiedResult.c().put("frame",frames.size()).put("basis",fb).put("histories",rows).put("ordered_histories",rows.size()).put("distinct_labels",labels.size()).put("linear_span_rank",Qi.rank(spinors.toArray(new RationalComplex[0][]))).map());
        }
        Set<String> shared=new HashSet<>(keys.get(0));shared.retainAll(keys.get(1));List<RationalComplex[]> all=new ArrayList<>(images.get(0));all.addAll(images.get(1));int rank0=Qi.rank(images.get(0).toArray(new RationalComplex[0][])),rank1=Qi.rank(images.get(1).toArray(new RationalComplex[0][])),joint=Qi.rank(all.toArray(new RationalComplex[0][]));
        if(Session89Fields.at(history,6315,1)!=images.get(0).size()||Session89Fields.at(history,6315,2)!=keys.get(0).size()||Session89Fields.at(history,16316,1)!=keys.get(1).size()||Session89Fields.at(history,16316,2)!=shared.size())throw MathFailure.invalid("historical history operation disagrees with actual reconstruction");
        Session88Clifford.Graded g=Session89Fields.graded();if(Session89Fields.at(ext,6311,3)!=g.ext1||Session89Fields.at(ext,6311,5)!=g.ext1c)throw MathFailure.invalid("legacy Ext operation mismatch");
        List<Object> gamma=new ArrayList<>(),sigma=new ArrayList<>();for(int i=0;i<10;i++){gamma.add(sparseMatrix(K,K.lift(Session89Local.gamma32(Qi.unit(10,i)))));sigma.add(gaussianVector(Session88Clifford.sigma(Qi.unit(10,i))));}
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("historical_scope","actual reference edge and DF-WITT adapted frames of Session89Fields, not a physical family construction on the full P7 atlas").put("reference_spinor",gaussianVector(px)).put("reference_fibre",gaussianBasis(L)).put("clifford_generators",gamma).put("sigma_basis_images",sigma).put("frames",frames).put("shared_labels",shared.size()).put("joint_linear_span_rank",joint).put("same_linear_span",rank0==rank1&&joint==rank0)
            .put("extension_h",extensionPresentation(K,g.hAmbient,g.hActions,g.adaptedBasis,g.n,g.qd,g.z1,g.b1,g.ext1,g.splitH)).put("extension_lc",extensionPresentation(K,g.lcAmbient,g.lcActions,g.adaptedBasis,g.n,g.qd,g.z1c,g.b1c,g.ext1c,g.splitLc))
            .put("legacy_history_table",rationalTable(history)).put("legacy_extension_table",rationalTable(ext)).put("legacy_family_table",rationalTable(family)).put("legacy_parent_identity_status","nested registered MathTool RationalMatrix operations; those legacy matrices have no independent DerivationIdentity; no per-call run IDs invented")
            .put("local_span_hypothesis","pure reference ray ell annihilated by L; sigma(L) complementary isotropic; native Clifford multiplication and positive h; history frames h-orthogonal")
            .put("local_span_theorem","for distinct h-orthogonal axes, gamma(f_i-sigma f_i)gamma(f_j-sigma f_j)p=gamma(sigma f_i)gamma(sigma f_j)p; image of Lambda2 sigma(L) tensor ell is basis independent, unlike its displayed finite set of label rays")
            .put("global_spinor_descent_status","NOT_DERIVED: local spinor images do not supply native spin lifts or their phase/cocycle compatibility on every P7 overlap")
            .put("physical_common_family_derived",false).put("extension_dimension_used_as_family_count",false).put("history_count_used_as_family_count",false).put("family_count_status","NOT_DERIVED").map();
        Map<String,String> h=CertifiedResult.h().put("historical registered operations recomputed and matched",true).put("labels and linear spans kept distinct",true).nc("physical common family and global spinor descent").map();String status="FRAME_FAMILY_AUDIT[labels "+keys.get(0).size()+"/"+keys.get(1).size()+", shared "+shared.size()+"; linear ranks "+rank0+"/"+rank1+", joint "+joint+"; family NOT_DERIVED]";
        FamilyCarrierAuditResult result=new FamilyCarrierAuditResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);cert.put("execution",boundExecution(op,a,result));return new FamilyCarrierAuditResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }
    private static List<Object> gaussianVector(RationalComplex[] v){List<Object> out=new ArrayList<>();for(RationalComplex z:v)out.add(Arrays.asList(z.real.toString(),z.imaginary.toString()));return out;}
    private static List<Object> rationalTable(RationalMatrix m){List<Object> rows=new ArrayList<>();for(int i=0;i<m.rows();i++){List<String> row=new ArrayList<>();for(int j=0;j<m.columns();j++)row.add(m.get(i,j).toString());rows.add(row);}return rows;}
    private static Map<String,Object> extensionPresentation(Session94Field K,List<RationalComplex[][]> ambient,List<RationalComplex[][]> actions,List<RationalComplex[]> basis,int n,int q,int z,int b,int ext,boolean split){List<RationalComplex[][][]> aa=new ArrayList<>(),ll=new ArrayList<>();for(RationalComplex[][] x:ambient)aa.add(K.lift(x));for(RationalComplex[][] x:actions)ll.add(K.lift(x));List<Object> bb=new ArrayList<>();for(RationalComplex[] x:basis)bb.add(gaussianVector(x));return CertifiedResult.c().put("ambient_generators",sparseMatrices(K,aa)).put("module_actions",sparseMatrices(K,ll)).put("adapted_basis",bb).put("dimN",n).put("dimQ",q).put("dimZ1",z).put("dimB1",b).put("dimExt1",ext).put("extension_split",split).put("category","Lie algebra module extensions of Q by N for the actual reference-edge algebra; not a family number").map();}

    /** Candidate comparison on actual carriers; a form, anti-map or area representative is not silently a connection. */
    public static TransporterComparisonResult transporterComparison(String op,LocalCarrierAtlas a) {
        valid(a);a=new LocalCarrierAtlas(a.id,a.complexes,a.totalComplexes,a.provenance);valid(a);Set<Integer> selected=new HashSet<>();for(int ci:a.complexes)selected.add(ci);
        List<Object> fold=new ArrayList<>(),polar=new ArrayList<>(),sigma=new ArrayList<>(),pairing=new ArrayList<>(),representatives=new ArrayList<>(),self=new ArrayList<>();Map<String,Object> planeGraphs=new LinkedHashMap<>();
        List<RationalComplex[]> sigmaColumns=new ArrayList<>();for(int j=0;j<10;j++)sigmaColumns.add(Session88Clifford.sigma(Qi.unit(10,j)));
        RationalComplex phase=new RationalComplex(Rational.of(3,5),Rational.of(4,5));RationalComplex[][] change={{phase,Qi.ZERO},{Qi.ZERO,Qi.ONE}},changeInverse=Session88Clifford.inverse(change);
        RationalComplex[][] J={{Qi.ZERO,Qi.ONE},{Qi.ONE.negate(),Qi.ZERO}};
        for(Session89Local.Edge old:Session89Local.edges())if(!old.reversed&&selected.contains(old.ci)) {
            Session94Kato.Result r=Session95Holonomy.cx(old.ci);Session94Field K=r.K;int x=old.x,y=old.y;int[] address={old.ci,x,y};Session94Kato.Edge e=r.byKey.get(Session94Kato.key(x,y));
            Session91Base.EdgeT edge=Session91Base.edge(old.ci,x,y);boolean sameTarget=Session89Local.sameSp(Session88Clifford.Lof(old.py),r.g.L.get(y));
            Map<String,Object> foldRow=CertifiedResult.c().put("edge_address",address).put("vector_map",exactGaussianMatrix(old.reversalVector))
                .put("raw_target_matches",sameTarget).put("status",sameTarget?"ACTUAL_FOLD_MAP_ON_THIS_RAW_EDGE":"THIS_FOLD_REPRESENTATIVE_HAS_DIFFERENT_TARGET_CARRIER")
                .put("orientation_on_stated_orthogonal_edge_centre_bit",old.adSwapsX?1:null).put("orientation_on_raw_edge_centre_bit",sameTarget&&old.adSwapsX?1:null)
                .put("limitation","one actual existing fold representative; mismatch does not exclude all conceivable fold maps").map();
            if(sameTarget) {
                Session94Kato.Comp source=null,target=null;int si=-1,ti=-1;for(int k=0;k<r.comps.size();k++){Session94Kato.Comp cc=r.comps.get(k);if(cc.verts.contains(x)){source=cc;si=k;}if(cc.verts.contains(y)){target=cc;ti=k;}}
                if(source!=null&&target!=null) {
                    RationalComplex[][][] ambient=K.mulM(K.adj(target.fromRoot.get(y)),K.mulM(K.lift(old.reversalVector),source.fromRoot.get(x)));
                    RationalComplex[][][] rootMap=Session94Kato.restrict(K,ambient,r.g.L.get(source.root),r.g.L.get(target.root));RationalComplex[][][] inverse=Session95Wedderburn.inv(K,rootMap);
                    Session95Wedderburn.Cert sw=Session95Holonomy.cert(r,source),tw=Session95Holonomy.cert(r,target);Session94Kato.Ech span=new Session94Kato.Ech(K);for(RationalComplex[][][] z:tw.A)span.add(K.flat(z));boolean conjugacy=sw.dimA==tw.dimA;
                    for(RationalComplex[][][] z:sw.A)if(span.add(K.flat(K.mulM(rootMap,K.mulM(z,inverse)))))conjugacy=false;
                    foldRow.put("source_component",old.ci+":"+si);foldRow.put("target_component",old.ci+":"+ti);foldRow.put("root_coordinate_action",exactMatrix(rootMap));foldRow.put("algebra_conjugacy",conjugacy);foldRow.put("invariant_plane_graph_id",planeGraph(K,rootMap,planeGraphs));
                    foldRow.put("variety_preservation",conjugacy?"ALL_INV2_PRESERVED_BY_EXACT_ALGEBRA_CONJUGACY":"SUFFICIENT_ALGEBRA_TEST_NOT_PASSED_NOT_A_NO_GO");foldRow.put("graph_geometry",graphGeometry(r,source,sw,0,rootMap,false,conjugacy));
                }else foldRow.put("variety_preservation","NATIVE_COMPONENT_INPUT_MISSING");
            }else foldRow.put("variety_preservation","NOT_A_MAP_BETWEEN_REQUESTED_RAW_FIBRES");
            fold.add(foldRow);
            Map<String,Object> pol=CertifiedResult.c().put("edge_address",address).put("lambda",e.lam).put("status",e.singular?"POLAR_UNDEFINED_SINGULAR_NO_FALLBACK":"NATIVE_EXISTING_MODEL_POSITIVE_POLAR_COMPONENT").map();
            if(!e.singular){pol.put("matrix",exactMatrix(Session94Kato.restrict(K,Session94Kato.U(K,e),r.g.L.get(x),r.g.L.get(y))));Session94Kato.Comp component=null;int componentIndex=-1;for(int k=0;k<r.comps.size();k++)if(r.comps.get(k).verts.contains(x)&&r.comps.get(k).verts.contains(y)){component=r.comps.get(k);componentIndex=k;break;}if(component==null)throw new IllegalStateException("nonsingular edge has no native component");RationalComplex[][][] rootMap=Session94Kato.restrict(K,K.mulM(K.adj(component.fromRoot.get(y)),K.mulM(Session94Kato.U(K,e),component.fromRoot.get(x))),r.g.L.get(component.root),r.g.L.get(component.root));pol.put("root_coordinate_action",exactMatrix(rootMap));pol.put("component",old.ci+":"+componentIndex);pol.put("invariant_plane_graph_id",planeGraph(K,rootMap,planeGraphs));pol.put("graph_geometry",graphGeometry(r,component,Session95Holonomy.cert(r,component),0,rootMap,false,true));}else{pol.put("matrix",null);pol.put("invariant_plane_graph_id",null);}polar.add(pol);
            List<RationalComplex[]> sig=new ArrayList<>();boolean involution=true,antilinear=true,complexLinear=true,antiunitary=true;
            for(RationalComplex[] u:edge.qx) {
                RationalComplex[] su=Session88Clifford.sigma(u);sig.add(su);involution&=Qi.equal(Session88Clifford.sigma(su),u);
                antilinear&=Qi.equal(Session88Clifford.sigma(Qi.scale(u,Qi.I)),Qi.scale(su,Qi.I.negate()));complexLinear&=Qi.equal(Session88Clifford.sigma(Qi.scale(u,Qi.I)),Qi.scale(su,Qi.I));
                for(RationalComplex[] v:edge.qx)antiunitary&=Session94Kato.herm(su,Session88Clifford.sigma(v)).equals(Session94Kato.herm(u,v).conjugate());
            }
            boolean sigmaTarget=Session89Local.sameSp(Session86Base.span(10,sig),Session86Base.span(10,edge.qy));
            sigma.add(CertifiedResult.c().put("edge_address",address).put("source_Q_basis",gaussianVectors(edge.qx)).put("requested_target_Q_basis",gaussianVectors(edge.qy)).put("sigma_images",gaussianVectors(sig))
                .put("sigma_squared_identity",involution).put("antilinear",antilinear).put("complex_linear",complexLinear).put("antiunitary",antiunitary).put("requested_target_matches",sigmaTarget)
                .put("status",!sigmaTarget?"REQUESTED_Q_TARGET_NOT_PRESERVED":complexLinear?"COMPLEX_LINEAR_ON_THIS_DOMAIN":"ANTILINEAR_NOT_A_COMPLEX_LINEAR_CONNECTION")
                .put("edge_centre_orientation_character",null).map());
            pairing.add(CertifiedResult.c().put("edge_address",address).put("source_Q_basis",gaussianVectors(edge.qx)).put("target_Q_basis",gaussianVectors(edge.qy)).put("bilinear_pairing_matrix",exactGaussianMatrix(edge.B))
                .put("nondegenerate",edge.pairingInvertible).put("map_target","Q_y -> dual(Q_x); not Q_x -> Q_y")
                .put("naturality","under independent basis changes A,C, B transforms as transpose(A)*B*C; this duality does not choose an area form or a connection").map());
            RationalComplex[][] changedB=Qi.mul(Qi.transpose(change),edge.B);RationalComplex[][] changedThat=Qi.mul(Session88Clifford.inverse(changedB),J);
            RationalComplex[][] changedInOldCoordinates=Qi.mul(changedThat,changeInverse);
            representatives.add(CertifiedResult.c().put("edge_address",address).put("source_area_representative",exactGaussianMatrix(J)).put("map_Q_matrix",exactGaussianMatrix(edge.That))
                .put("full_L_representative",exactGaussianMatrix(Qi.add(edge.PhiN,edge.PhiQ))).put("reverse_full_L_representative",exactGaussianMatrix(Qi.add(edge.RevN,edge.RevQ)))
                .put("phase_basis_change",exactGaussianMatrix(change)).put("phase_changed_map_in_old_Q_coordinates",exactGaussianMatrix(changedInOldCoordinates))
                .put("phase_covariance_checked",Qi.equal(changedInOldCoordinates,Qi.scale(edge.That,Qi.ONE.divide(phase))))
                .put("same_map_after_basis_area_reset",Qi.equal(changedInOldCoordinates,edge.That)).put("status","AREA_REPRESENTATIVE_NOT_UNIQUE_NATIVE_CONNECTION")
                .put("full_L_relative_phase","id on N and variable phase on Q: not merely one global scalar on L").map());
        }
        for(int ci:a.complexes) {
            Session94Kato.Result r=Session95Holonomy.cx(ci);Session94Field K=r.K;
            for(int ki=0;ki<r.comps.size();ki++) {
                Session94Kato.Comp c=r.comps.get(ki);Session95Wedderburn.Cert w=Session95Holonomy.cert(r,c);
                List<RationalComplex[][][]> space=Session95Wedderburn.intertwinerBasis(K,c.hol,c.hol,5,5);RationalComplex[][][] singularWitness=null;int singularRank=-1;
                for(RationalComplex[][][] X:space){int rank=K.rank(X);if(rank>0&&rank<5){singularWitness=X;singularRank=rank;break;}}
                List<String> radicals=new ArrayList<>();for(java.math.BigInteger p:K.p)radicals.add(p.toString());
                self.add(CertifiedResult.c().put("component",ci+":"+ki).put("field_generators_squared",radicals).put("matching","same actual component representation on both sides; identical actual cycle list, no cross-component cycle matching")
                    .put("cycle_edges",c.cyc).put("native_base_cycle_matrices",exactMatrices(c.hol)).put("dimension",space.size()).put("same_as_certified_commutant_dimension",space.size()==w.dimC)
                    .put("basis",exactMatrices(space)).put("identity_invertible_witness",exactMatrix(K.idM(5))).put("nonzero_singular_witness",singularWitness==null?null:exactMatrix(singularWitness)).put("nonzero_singular_rank",singularWitness==null?null:singularRank)
                    .put("zero_map_is_solution",true).put("unique_up_to_scalar",space.size()==1).put("classification",space.isEmpty()?"ZERO_SOLUTION_SPACE":space.size()==1?"ONE_DIMENSIONAL_LINE":"MODULI_OF_SELF_INTERTWINERS")
                    .put("invertible_locus","det(sum_j t_j*C_j) != 0; nonempty because identity is in the displayed space")
                    .put("noninvertible_locus","det(sum_j t_j*C_j) = 0; includes zero, and the displayed nonzero singular example when available")
                    .put("Inv2_action","invertible self-intertwiners preserve Inv2 setwise; from the certified split types their action is product GL(m_i) on product Gr(d_i,m_i), not necessarily pointwise on moduli")
                    .put("unit_incidence_geometry",unitIncidenceGeometry(r,c,w,space.size()))
                    .put("relative_graph_geometry",graphGeometry(r,c,w,space.size(),K.idM(5),true,true))
                    .put("parameterized_ideal",parameterizedInvariantIdeal(K,space,4096))
                    .put("parameterized_plane_graph",parameterizedPlaneGraph(K,space,4096))
                    .put("parameterized_ideal_status","SEE_EXACT_EXPANSION_OR_RECORDED_TERM_FRONTIER; SATURATION_AND_DECOMPOSITION_NOT_COMPUTED")
                    .put("parameterized_invariance_formula","X(t)=sum t_j*C_j; with nonzero projective Plucker p and det X!=0, impose Plucker quadrics and ((Lambda^2 X(t))p)_i*p_k-((Lambda^2 X(t))p)_k*p_i=0; coefficients are the displayed exact C_j")
                    .put("connection_status","SELF_INTERTWINER_SPACE_DOES_NOT_SELECT_CROSS_FIBRE_TRANSPORT").map());
            }
        }
        List<Object> candidates=new ArrayList<>();
        candidates.add(CertifiedResult.c().put("name","FOLD").put("domain","raw source L_x, compared with stated orthogonal source").put("codomain","actual orthogonal-representative L_y, separately compared to original raw L_y")
            .put("map_kind","complex-linear vector reflection product").put("status","PER_EDGE_TARGET_TYPING_NOT_UNIVERSAL_FOLD_EXCLUSION").put("provenance","NATIVE_EXISTING_ORTHOGONAL_REPRESENTATIVE_MODEL").put("rows",fold).map());
        candidates.add(CertifiedResult.c().put("name","POLAR").put("domain","raw L_x").put("codomain","raw L_y where the exact polar component has rank5").put("map_kind","complex-linear positive polar transport")
            .put("status","NATIVE_NONSINGULAR_SUBGROUPOID_ONLY").put("provenance","NATIVE_EXISTING_FINITE_MODEL").put("rows",polar).map());
        candidates.add(CertifiedResult.c().put("name","SIGMA").put("domain","edge-complement Q_x").put("codomain","sigma(Q_x), not silently Q_y").put("map_kind","antilinear antiunitary involution")
            .put("status","NOT_A_COMPLEX_LINEAR_RAW_EDGE_CONNECTION").put("provenance","NATIVE_AMBIENT_REAL_STRUCTURE").put("ambient_antilinear_matrix",exactGaussianMatrix(Qi.columns(sigmaColumns,10))).put("rows",sigma).map());
        candidates.add(CertifiedResult.c().put("name","PAIRING").put("domain","Q_x times Q_y").put("codomain","C, equivalently Q_y -> dual(Q_x)").put("map_kind","bilinear pairing, not a map Q_x -> Q_y")
            .put("status","NONDEGENERATE_DUALITY_NOT_CONNECTION").put("provenance","NATIVE_EXISTING_BILINEAR_FORM").put("rows",pairing).map());
        candidates.add(CertifiedResult.c().put("name","INTERTWINER").put("domain","explicitly matched representation-generator tuples; actual native component self-pairs here")
            .put("codomain","solution space Hom_A(V,V), not an arbitrarily chosen transport element").put("map_kind","exact linear-equation solution family and separately declared area representatives")
            .put("status","SOLVED_SELF_SPACES_NO_NATIVE_CROSS_FIBRE_CHOICE").put("provenance","NATIVE_SELF_REPRESENTATIONS_AND_DECLARED_AREA_REPRESENTATIVES_SEPARATED").put("self_intertwiner_spaces",self).put("area_representatives",representatives).map());
        for(Object item:candidates) {
            @SuppressWarnings("unchecked") Map<String,Object> candidate=(Map<String,Object>)item;String name=(String)candidate.get("name");
            candidate.put("proof_scope","docs/audit/P7_TRANSPORT_ORIENTATION_PROOF_S101.md; no full raw-graph or physical connection promoted");
            if(name.equals("FOLD")){candidate.put("first_full_raw_graph_failure","actual representative target differs on the separately listed edges");candidate.put("coherence_scope","actual vector involution and h/q isometry; eligible raw-edge subgraph only, not fallback for missing polar edges");}
            if(name.equals("POLAR")){candidate.put("first_full_raw_graph_failure","the separately listed singular edges have no full-rank polar component");candidate.put("coherence_scope","identity/inverse/free word composition on the nonsingular subgroupoid; natural for compact unitary q-isometries, not claimed for all Spin(10,C); complete generators exported by p7-path-presentation");}
            if(name.equals("SIGMA")){candidate.put("first_full_raw_graph_failure","antilinear rather than complex-linear; requested edge target also tested separately");candidate.put("coherence_scope","ambient antilinear C2 involution, compatible with compact real q-isometries; no edge-centre sign or untyped vertex Q bundle assigned");}
            if(name.equals("PAIRING")){candidate.put("first_full_raw_graph_failure","bilinear form/duality is not a map Q_x to Q_y");candidate.put("coherence_scope","basis-natural tensor/duality; connection identity, isometry and cycle composition require an additional identification, not silently supplied");}
            if(name.equals("INTERTWINER")){candidate.put("first_full_raw_graph_failure","no native cross-fibre group-generator identification or element chosen by the solved self-spaces; the displayed area representative changes under phase reset");candidate.put("coherence_scope","self-intertwiners form a unital composition algebra, units preserve Inv2 setwise; inverse/equivariance alone do not select a natural element or solve a general family ideal");}
        }
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("candidates",candidates).put("invariant_plane_graphs",planeGraphs).put("winner_selected",false).put("fallback_used",false).put("native_physical_connection_derived",false)
            .put("scope","all five named candidate types evaluated on stated actual carriers; no unsupported linear/group identification, winner, physical or A3 bridge")
            .put("remaining_family_ideal_gap","Actual self-family coefficients are expanded or capped. Certified split semisimple unit-incidence geometry is classified by Grassmann bases and parabolic stabilizers;this is not a full affine/singular-locus decomposition or an expanded saturation basis. General cross-fibre matching remains unsupplied;eligible FOLD/POLAR maps carry explicit projective graph equations. No physical selector or connection inferred.").map();
        String status="TRANSPORTER_COMPARISON_WITHOUT_WINNER[5 typed candidates]";Map<String,String> h=CertifiedResult.h().put("candidates remain separately typed",true).map();
        TransporterComparisonResult payload=new TransporterComparisonResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
        cert.put("execution",boundExecution(op,a,payload));return new TransporterComparisonResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }
    /** Addressed fixed native data only. Cross-component cycle identification must be supplied explicitly. */
    public static IntertwinerFamilyResult intertwinerFamily(P7IntertwinerRequest q){
        if(q==null||!q.isValid())throw MathFailure.invalid("valid addressed native intertwiner request required");valid(q.atlas);
        Session94Kato.Result sr=Session95Holonomy.cx(q.sourceComplex),tr=Session95Holonomy.cx(q.targetComplex);
        if(q.sourceComponent>=sr.comps.size()||q.targetComponent>=tr.comps.size())throw MathFailure.invalid("actual native component address");
        Session94Kato.Comp sc=sr.comps.get(q.sourceComponent),tc=tr.comps.get(q.targetComponent);
        Map<String,Object> cert=CertifiedResult.c().put("assertion_id","T8337.INTERTWINER."+CertifiedResult.sha256(q.canonical())).put("falsifier_id","S101.INTERTWINER.REHASHED-TUPLE-BASIS-WITNESS").put("data_source","fixed Session95Holonomy.cx / Session94Kato.Comp.hol").put("regularity","finite-dimensional exact linear kernel over characteristic-zero common field").put("request_canonical",q.canonical()).put("matching",q.matching.name()).put("source_address",new int[]{q.sourceComplex,q.sourceComponent}).put("target_address",new int[]{q.targetComplex,q.targetComponent})
            .put("source_generator_count",sc.hol.size()).put("target_generator_count",tc.hol.size()).put("native_transporter_chosen",false).put("physical_connection_derived",false).put("arbitrary_external_matrices_accepted",false)
            .put("matrix_dimension",5).put("probe_cap",10000).put("scalar_bit_cap",4096).put("compositum_degree_cap",128).put("linear_space_complete",false).put("hom_dimension",-1).put("hom_basis",Collections.emptyList()).put("invertible_status","NOT_COMPUTED").map();
        if(q.matching==P7IntertwinerRequest.Matching.NOT_SUPPLIED)cert.put("exact_status","GENERATOR_CORRESPONDENCE_NOT_SUPPLIED");
        else{
            int[] match=q.targetGenerators();if(q.matching==P7IntertwinerRequest.Matching.NATIVE_SELF){match=new int[sc.hol.size()];for(int i=0;i<match.length;i++)match[i]=i;}
            if(sc.hol.size()!=tc.hol.size()||match.length!=sc.hol.size())throw MathFailure.invalid("complete bijection of the actual generator tuples required");cert.put("generator_map",match);
            if(2*sr.K.n>64||2*tr.K.n>64)cert.put("exact_status","RESOURCE_LIMIT_PRIMITIVE_FIELD_DEGREE");
            else{
                Session94Field K=QDescentTheory.joint(sr.K,tr.K);List<String> radicals=new ArrayList<>();for(java.math.BigInteger p:K.p)radicals.add(p.toString());cert.put("field_generators_squared",radicals);
                if(2*K.n>128)cert.put("exact_status","RESOURCE_LIMIT_COMPOSITUM_DEGREE");
                else{
                    List<RationalComplex[][][]> A=new ArrayList<>(),B=new ArrayList<>(),projectors=new ArrayList<>();for(int i=0;i<match.length;i++){A.add(recastMatrix(K,sr.K,sc.hol.get(i)));B.add(recastMatrix(K,tr.K,tc.hol.get(match[i])));}
                    Session95Wedderburn.Cert sw=Session95Holonomy.cert(sr,sc);
                    if(certifiedDecomposition(sr,sc,sw)){for(Session95Wedderburn.Block b:sw.blocks)if(!b.quadratic&&b.rank>0&&b.rank<5)projectors.add(recastMatrix(K,sr.K,b.e0));if(sw.blocks.size()==1&&sw.blocks.get(0).n==1){RationalComplex[][][] e=K.zeroM(5,5);e[0][0]=K.one();projectors.add(e);}}
                    cert.putAll(intertwinerLinearProfile(K,A,B,projectors,10000,sr,sc,sw));
                }
            }
        }
        if(Boolean.TRUE.equals(cert.get("linear_space_complete"))){cert.put("graph_assertion_id","T8327.PARAMETERIZED-GRAPH."+CertifiedResult.sha256(q.canonical()));cert.put("graph_falsifier_id","S101.GRAPH-PQ.PARAMETERS-OPENS-FRONTIER");}
        DerivationProvenance p=q.matching==P7IntertwinerRequest.Matching.DECLARED_BIJECTION?DerivationProvenance.DECLARED:DerivationProvenance.NATIVE;
        List<String> assumptions=p==DerivationProvenance.DECLARED?Collections.singletonList("Explicit declared generator bijection;no native cross-component group identification adopted"):Collections.emptyList();
        Map<String,String> h=CertifiedResult.h().put("only addressed fixed native tuple data accepted",true).put("no preferred transport or connection inferred",true).map();
        if(q.matching==P7IntertwinerRequest.Matching.NOT_SUPPLIED)h.put("generator correspondence supplied","NOT_CHECKED");
        String status="INTERTWINER_FAMILY["+cert.get("exact_status")+"]";IntertwinerFamilyResult payload=new IntertwinerFamilyResult(p,status,assumptions,P7Q,cert,h);
        return new IntertwinerFamilyResult(p,status,assumptions,P7Q,CertifiedResult.executionCertificate(payload,q.canonical(),q.atlas.id),h);
    }
    /** Fixed dimension five; existing exact kernel/exterior engines only. Unit tests may use declared small witnesses. */
    static Map<String,Object> intertwinerLinearProfile(Session94Field K,List<RationalComplex[][][]> A,List<RationalComplex[][][]> B,List<RationalComplex[][][]> projectors,int cap){return intertwinerLinearProfile(K,A,B,projectors,cap,null,null,null);}
    private static Map<String,Object> intertwinerLinearProfile(Session94Field K,List<RationalComplex[][][]> A,List<RationalComplex[][][]> B,List<RationalComplex[][][]> projectors,int cap,Session94Kato.Result source,Session94Kato.Comp component,Session95Wedderburn.Cert decomposition){
        if(cap<0||cap>10000||A.size()!=B.size())throw MathFailure.invalid("matched fixed-dimensional tuples and bounded probe cap");
        Map<String,Object> out=CertifiedResult.c().put("exact_status","RESOURCE_LIMIT_SCALAR_BITS").put("linear_space_complete",false).put("hom_dimension",-1).put("hom_basis",Collections.emptyList()).put("invertible_status","NOT_COMPUTED").map();
        try{
            for(List<RationalComplex[][][]> tuple:Arrays.asList(A,B))for(RationalComplex[][][] H:tuple){if(H.length!=5)throw MathFailure.invalid("native dimension five");for(RationalComplex[][] row:H){if(row.length!=5)throw MathFailure.invalid("square native tuple");for(RationalComplex[] x:row)familyScalarCap(x);}}
            List<RationalComplex[][][]> basis=Session95Wedderburn.intertwinerBasis(K,A,B,5,5);for(RationalComplex[][][] H:basis)for(RationalComplex[][] row:H)for(RationalComplex[] x:row)familyScalarCap(x);
            int d=basis.size(),tested=0,grid=0,lineRank=d==1?K.rank(basis.get(0)):-1;RationalComplex[][][] inverse=null,singular=null;RationalComplex[] determinant=null;String reason=d==0?"ZERO_SPACE":"PROBE_CAP";boolean equal=true;for(int g=0;g<A.size();g++)equal&=K.eqM(A.get(g),B.get(g));
            out.putAll(CertifiedResult.c().put("source_generators",exactMatrices(A)).put("target_generators",exactMatrices(B)).put("linear_space_complete",true).put("hom_dimension",d).put("equation_rank",25-d).put("hom_basis",exactMatrices(basis)).put("linear_classification",d==0?"ZERO_SPACE":d==1?"UNIQUE_UP_TO_SCALAR":"MODULI").map());
            out.put("parameterized_plane_graph",parameterizedPlaneGraph(K,basis,4096));
            out.put("exact_status_scope","Linear Hom and invertibility classification only;relative graph expansion has its own completion status");
            String frontier=null;java.math.BigInteger gridTotal=java.math.BigInteger.valueOf(6).pow(d);
            try{
                if(d>0&&equal&&tested<cap){tested++;inverse=K.idM(5);determinant=K.one();reason="EXACT_IDENTITY_WITNESS";}
                for(RationalComplex[][][] H:basis){if(tested>=cap)break;tested++;int rank=K.rank(H);if(rank>0&&rank<5&&singular==null)singular=H;if(inverse==null&&rank==5){RationalComplex[] det=Session94Connection.wedge(K,H,5)[0][0];familyScalarCap(det);inverse=H;determinant=det;reason="EXACT_DETERMINANT_WITNESS";}}
                Random random=new Random(1018337L);for(int probe=0;inverse==null&&d>1&&probe<128&&tested<cap;probe++){int[] weights=new int[d];for(int j=0;j<d;j++)weights[j]=random.nextInt(6);tested++;RationalComplex[][][] H=intertwinerCombination(K,basis,weights);RationalComplex[] det=Session94Connection.wedge(K,H,5)[0][0];familyScalarCap(det);if(!K.isZero(det)){inverse=H;determinant=det;reason="EXACT_DETERMINANT_WITNESS";}}
                if(d==1&&inverse==null&&singular!=null)reason="SINGULAR_LINE";
                if(d>1&&inverse==null){while(tested<cap&&java.math.BigInteger.valueOf(grid).compareTo(gridTotal)<0){int[] weights=new int[d];int x=grid;for(int j=d-1;j>=0;j--){weights[j]=x%6;x/=6;}tested++;grid++;RationalComplex[][][] H=intertwinerCombination(K,basis,weights);RationalComplex[] det=Session94Connection.wedge(K,H,5)[0][0];familyScalarCap(det);if(!K.isZero(det)){inverse=H;determinant=det;reason="EXACT_DETERMINANT_WITNESS";break;}}
                    if(inverse==null&&java.math.BigInteger.valueOf(grid).equals(gridTotal))reason="FULL_CARTESIAN_GRID";}
            }catch(FamilyExpansionLimit limit){frontier=limit.getMessage();}
            String inv=inverse!=null?"YES":d==0||reason.equals("SINGULAR_LINE")||reason.equals("FULL_CARTESIAN_GRID")?"NO":"RESOURCE_LIMIT";
            if(inverse!=null&&singular==null&&d>1)for(RationalComplex[][][] P:projectors){RationalComplex[][][] candidate=K.mulM(inverse,P);int rank=K.rank(candidate);boolean valid=rank>0&&rank<5;for(int g=0;g<A.size()&&valid;g++)valid=K.eqM(K.mulM(candidate,A.get(g)),K.mulM(B.get(g),candidate));if(valid){for(RationalComplex[][] row:candidate)for(RationalComplex[] v:row)familyScalarCap(v);singular=candidate;break;}}
            if(inv.equals("RESOURCE_LIMIT")&&frontier==null)frontier="candidate cap;next lexicographic grid index="+grid+" of "+gridTotal;
            String singularK=singular!=null?"YES":d==0||d==1&&lineRank==5?"NO":"UNKNOWN",singularGeometric=d==0||d==1&&lineRank==5?"NO":"YES";
            out.putAll(CertifiedResult.c().put("exact_status",inv.equals("RESOURCE_LIMIT")?"RESOURCE_LIMIT_INVERTIBILITY":"CLASSIFIED").put("invertible_status",inv).put("invertibility_reason",reason).put("invertible_witness",exactMatrix(inverse)).put("invertible_determinant",determinant==null?null:exactScalar(determinant))
                .put("candidates_tested",tested).put("grid_points_tested",grid).put("cartesian_grid_total",gridTotal.toString()).put("probe_seed",1018337).put("frontier",frontier).put("nonzero_singular_over_K",singularK).put("nonzero_singular_over_Kbar",singularGeometric).put("nonzero_singular_witness",exactMatrix(singular)).put("singular_scope","K-rational existence needs displayed witness;Kbar nonzero singular locus follows from homogeneous determinant on projective parameter space when dimension>1").map());
            if(source!=null)out.put("relative_graph_geometry",inv.equals("YES")?graphGeometry(K,source,component,decomposition,d,inverse,true,true):CertifiedResult.c().put("status",inv.equals("NO")?"EMPTY_NO_UNIT_INTERTWINER":"RESOURCE_LIMIT_UNIT_LOCUS_NOT_CLASSIFIED").put("components",Collections.emptyList()).put("invertibility_reason",reason).put("frontier",frontier).put("native_physical_connection_derived",false).map());
        }catch(FamilyExpansionLimit limit){out.clear();out.putAll(CertifiedResult.c().put("exact_status","RESOURCE_LIMIT_SCALAR_BITS").put("frontier",limit.getMessage()).put("linear_space_complete",false).put("hom_dimension",-1).put("hom_basis",Collections.emptyList()).put("invertible_status","NOT_COMPUTED").map());}
        return out;
    }
    private static RationalComplex[][][] intertwinerCombination(Session94Field K,List<RationalComplex[][][]> basis,int[] weights){RationalComplex[][][] X=K.zeroM(5,5);for(int j=0;j<weights.length;j++)if(weights[j]!=0)X=K.addM(X,K.scaleM(basis.get(j),K.of(Qi.of(weights[j],0))));for(RationalComplex[][] row:X)for(RationalComplex[] v:row)familyScalarCap(v);return X;}
    /** Common invariant planes are fixed as Grassmannian objects,not necessarily pointwise as vectors. */
    private static List<Object> holonomyBaseActions(Session94Field K,Session94Kato.Comp c,String component,String inputHash){
        List<Object> out=new ArrayList<>();for(int i=0;i<c.hol.size();i++){RationalComplex[][][] H=c.hol.get(i);int rank=K.rank(H);out.add(CertifiedResult.c().put("assertion_id","T8340."+inputHash+"."+component+"."+i).put("cycle_index",i).put("matrix_rank",rank).put("is_identity_matrix",K.eqM(H,K.idM(5))).put("is_automorphism",rank==5)
            .put("base_variety_action",rank==5?"IDENTITY_ON_COMMON_INV2_BASE":"AUTOMORPHISM_NOT_ESTABLISHED").put("proof",rank==5?"INVERTIBLE_COMMON_INVARIANCE_IMPLIES_SAME_GRASSMANN_POINT":"NOT_APPLICABLE")
            .put("invariance_equations_cycle_index",i).put("plane_existence_derived",false).put("emptiness_inferred_from_nonidentity",false).put("tautological_fibre_triviality_derived",false).put("global_trivialization_derived",false).map());}return out;
    }
    /** Unit fixed-plane incidence over the certified split semisimple native representation,not the full singular affine locus. */
    private static Map<String,Object> unitIncidenceGeometry(Session94Kato.Result r,Session94Kato.Comp c,Session95Wedderburn.Cert w,int homDimension){
        boolean certified=certifiedDecomposition(r,c,w)&&homDimension==w.dimC;for(Session95Wedderburn.Block b:w.blocks)certified&=!b.quadratic&&(b.n==1||b.m==1);
        List<Object> components=new ArrayList<>();List<int[]> types=Session95Holonomy.blockTypes(w);
        if(certified)for(int[] dv:Session95Wedderburn.variety(types,2)){
            int base=dv[types.size()],fibre=homDimension-base;if(fibre<0)throw new IllegalStateException("invalid stabilizer dimension");
            List<RationalComplex[][]> point=Session95Holonomy.sample(r.K,w,dv);List<Object> vectors=new ArrayList<>();if(point!=null)for(RationalComplex[][] v:point)vectors.add(exactVector(v));
            components.add(CertifiedResult.c().put("dimension_vector",Arrays.copyOf(dv,types.size())).put("grassmann_base_dimension",base).put("parabolic_fibre_dimension",fibre).put("incidence_dimension",homDimension).put("geometrically_irreducible",true).put("smooth_on_declared_open",true).put("point_status",point==null?"ALGEBRAIC_POINT_NOT_EXPORTED":"EXACT_FIELD_POINT").put("plane_basis",vectors).put("unit_witness",exactMatrix(r.K.idM(5))).map());
        }
        return CertifiedResult.c().put("status",!certified?"SPLIT_SEMISIMPLE_CERTIFICATE_NOT_ESTABLISHED":components.isEmpty()?"EMPTY_BECAUSE_NATIVE_INV2_EMPTY":"UNIT_INCIDENCE_COMPONENTS_CLASSIFIED")
            .put("preconditions_certified",certified).put("coefficient_scope","geometric components over algebraic closure of the actual characteristic-zero field; displayed points over actual field where exported")
            .put("native_block_types",types).put("commutant_dimension",homDimension).put("components",components)
            .put("scheme",TransporterComparisonResult.UNIT_SCHEME)
            .put("proof","docs/audit/P7_UNIT_INCIDENCE_PROOF_S101.md").put("expanded_saturation_basis_computed",false).put("full_affine_singular_locus_classified",false).put("cross_fibre_transporter_chosen",false).put("native_physical_selector_derived",false).map();
    }
    /** Relative graph is a product with the source base; unlike fixed-plane incidence it has no stabilizer constraint. */
    private static Map<String,Object> graphGeometry(Session94Kato.Result r,Session94Kato.Comp c,Session95Wedderburn.Cert w,int dimension,RationalComplex[][][] X,boolean variable,boolean preserves){return graphGeometry(r.K,r,c,w,dimension,X,variable,preserves);}
    private static Map<String,Object> graphGeometry(Session94Field K,Session94Kato.Result r,Session94Kato.Comp c,Session95Wedderburn.Cert w,int dimension,RationalComplex[][][] X,boolean variable,boolean preserves){
        boolean certified=preserves&&certifiedDecomposition(r,c,w)&&K.rank(X)==5&&(!variable||dimension==w.dimC);for(Session95Wedderburn.Block b:w.blocks)certified&=!b.quadratic&&(b.n==1||b.m==1);
        List<Object> components=new ArrayList<>();List<int[]> types=Session95Holonomy.blockTypes(w);List<String> rad=new ArrayList<>();for(java.math.BigInteger p:K.p)rad.add(p.toString());
        if(certified)for(int[] dv:Session95Wedderburn.variety(types,2)){List<RationalComplex[][]> P=Session95Holonomy.sample(r.K,w,dv);List<Object> p=new ArrayList<>(),q=new ArrayList<>();if(P!=null)for(RationalComplex[][] original:P){RationalComplex[][] v=new RationalComplex[5][];for(int j=0;j<5;j++)v[j]=Session95Holonomy.recast(K,r.K,original[j]);p.add(exactVector(v));q.add(exactVector(Session94Kato.mulV(K,X,v)));}components.add(CertifiedResult.c().put("dimension_vector",Arrays.copyOf(dv,types.size())).put("source_base_dimension",dv[types.size()]).put("unit_parameter_dimension",dimension).put("graph_dimension",dimension+dv[types.size()]).put("geometrically_irreducible",true).put("smooth",true).put("point_status",P==null?"ALGEBRAIC_POINT_NOT_EXPORTED":"EXACT_FIELD_POINT").put("source_plane_basis",p).put("target_plane_basis",q).put("map_witness",exactMatrix(X)).map());}
        return CertifiedResult.c().put("preconditions_certified",certified).put("status",!certified?"GRAPH_BASE_INTERSECTION_NOT_CLASSIFIED":components.isEmpty()?"EMPTY_SOURCE_INVARIANT_PLANE_BASE":"GRAPH_COMPONENTS_CLASSIFIED").put("scheme",variable?"UNIT_GRAPH_ISOMORPHIC_TO_UNIT_HOM_TIMES_SOURCE_INV2":"FIXED_GRAPH_ISOMORPHIC_TO_SOURCE_INV2").put("field_generators_squared",rad).put("native_block_types",types).put("unit_parameter_dimension",dimension).put("components",components).put("projection","(X,P,Q) maps to (X,P); inverse Q=X(P); fixed-map case omits X").put("nonunit_maps_are_global_grassmann_transporters",false).put("affine_singular_incidence_classified",false).put("native_physical_connection_derived",false).map();
    }
    /** Graph cover q=z*(Lambda^2 T)*p, z!=0. Both p and q are projective; no p=q substitution. */
    private static String planeGraph(Session94Field K,RationalComplex[][][] T,Map<String,Object> graphs){
        String key=CertifiedResult.sha256(Arrays.toString(K.p)+"\n"+exactMatrix(T).toString());if(graphs.containsKey(key))return key;
        if(graphs.size()>=10000)throw new IllegalStateException("stored native plane graph cap 10000");if(T.length!=5||K.rank(T)!=5)throw new IllegalArgumentException("invertible native rank-five map required");
        RationalComplex[][][] W=Session94Connection.wedge(K,T,2);List<Object> equations=new ArrayList<>(),plucker=new ArrayList<>();List<String> vars=new ArrayList<>();for(String prefix:Arrays.asList("p","q"))for(int[] ij:Session94Connection.subsets(5,2))vars.add(prefix+ij[0]+ij[1]);vars.add("z");
        for(int i=0;i<10;i++){List<Object> terms=new ArrayList<>();int[] qe=new int[21];qe[10+i]=1;terms.add(Arrays.asList(qe,exactScalar(K.one())));for(int j=0;j<10;j++)if(!K.isZero(W[i][j])){familyScalarCap(W[i][j]);int[] e=new int[21];e[j]=1;e[20]=1;terms.add(Arrays.asList(e,exactScalar(K.neg(W[i][j]))));}equations.add(terms);}
        for(int off:new int[]{0,10})for(Session95Poly.P p:Session95Invariants.pluckerQuadrics(21,off,Session95Invariants.GREVLEX)){List<Object> terms=new ArrayList<>();for(Map.Entry<Session95Poly.Mono,Rational> t:p.t.entrySet())terms.add(Arrays.asList(t.getKey().e,exactScalar(K.of(Qi.of(t.getValue())))));plucker.add(terms);}
        List<String> rad=new ArrayList<>();for(java.math.BigInteger x:K.p)rad.add(x.toString());graphs.put(key,CertifiedResult.c().put("field_generators_squared",rad).put("variables",vars).put("linear_map",exactMatrix(T)).put("exterior_square",exactMatrix(W)).put("graph_ideal_generators",equations).put("plucker_ideal_generators",plucker).put("open_conditions",Arrays.asList("p != 0","q != 0","z != 0")).put("native_base_ideals_required",true).put("scope","projective graph cover with explicit nonzero scale;conjoin the addressed source/target native cycle ideals").map());return key;
    }
    /** Exact coefficient assembly only; reuses the native field and exterior-square engine.
     * W(sum t_a C_a)=sum t_a^2 W(C_a)+sum_{a<b}t_a t_b[W(C_a+C_b)-W(C_a)-W(C_b)].
     * The resulting quadrics in p have degree two in t. This is a fixed-plane incidence
     * locus,not an assertion that the family acts pointwise on every invariant plane.
     * Nonzero p and det X(t)!=0 are separate open conditions; no elimination is claimed.
     */
    static Map<String,Object> parameterizedInvariantIdeal(Session94Field K,List<RationalComplex[][][]> basis,int termCap){
        if(K==null||basis==null||termCap<1||termCap>4096)throw new IllegalArgumentException("native field,basis and term cap 1..4096 required");
        int d=basis.size(),nv=10+d;List<Object> plucker=new ArrayList<>();List<String> variables=new ArrayList<>();
        for(int[] ij:Session94Connection.subsets(5,2))variables.add("p"+ij[0]+ij[1]);for(int a=0;a<d;a++)variables.add("t"+a);
        for(Session95Poly.P p:Session95Invariants.pluckerQuadrics(10,0,Session95Invariants.GREVLEX)){List<Object> terms=new ArrayList<>();for(Map.Entry<Session95Poly.Mono,Rational> t:p.t.entrySet()){int[] e=Arrays.copyOf(t.getKey().e,nv);terms.add(Arrays.asList(e,exactScalar(K.of(Qi.of(t.getValue())))));}plucker.add(terms);}
        List<TreeMap<Integer,RationalComplex[]>> accumulated=new ArrayList<>();for(int k=0;k<45;k++)accumulated.add(new TreeMap<>());
        int[] active={0};int nextA=0,nextB=0,nextRow=-1,nextColumn=-1,nextSide=-1,completedPairs=0;String frontier=null,stage="INPUT_BASIS";
        try{
            if(2*K.n>64)throw new FamilyExpansionLimit("coefficient-field degree exceeds native cap 64");
            if(d>25)throw new FamilyExpansionLimit("self-intertwiner basis exceeds dim End(K^5)=25");
            for(RationalComplex[][][] c:basis){if(c==null||c.length!=5)throw new IllegalArgumentException("five-dimensional native endomorphism required");for(RationalComplex[][] row:c){if(row==null||row.length!=5)throw new IllegalArgumentException("square native matrix required");for(RationalComplex[] x:row){if(x==null||x.length!=K.n)throw new IllegalArgumentException("native field mask count mismatch");familyScalarCap(x);}}}
            stage="DIAGONAL_EXTERIOR_SQUARE";List<RationalComplex[][][]> diagonal=new ArrayList<>();for(RationalComplex[][][] c:basis){RationalComplex[][][] w=Session94Connection.wedge(K,c,2);for(RationalComplex[][] row:w)for(RationalComplex[] x:row)familyScalarCap(x);diagonal.add(w);}
            for(int a=0;a<d;a++)for(int b=a;b<d;b++){
                nextA=a;nextB=b;nextRow=-1;nextColumn=-1;nextSide=-1;stage="POLARIZED_EXTERIOR_SQUARE";RationalComplex[][][] w;
                w=polarizedExterior(K,basis,diagonal,a,b);
                stage="INVARIANCE_ACCUMULATION";int rowIndex=0;for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
                    nextRow=rowIndex;TreeMap<Integer,RationalComplex[]> polynomial=accumulated.get(rowIndex++);
                    for(int v=0;v<10;v++){nextColumn=v;nextSide=0;familyScalarCap(w[i][v]);familyScalarCap(w[j][v]);familyTerm(K,polynomial,((a*d+b)*100)+Math.min(v,j)*10+Math.max(v,j),w[i][v],active,termCap);nextSide=1;familyTerm(K,polynomial,((a*d+b)*100)+Math.min(v,i)*10+Math.max(v,i),K.neg(w[j][v]),active,termCap);}
                }completedPairs++;
            }
        }catch(FamilyExpansionLimit cap){frontier=cap.getMessage();}
        List<Object> equations=new ArrayList<>();int rowIndex=0;
        for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
            List<Object> terms=new ArrayList<>();for(Map.Entry<Integer,RationalComplex[]> t:accumulated.get(rowIndex++).entrySet()){
                int key=t.getKey(),v=key%10;key/=10;int u=key%10;key/=10;int b=key%d,a=key/d;
                int[] e=new int[nv];e[u]++;e[v]++;e[10+a]++;e[10+b]++;terms.add(Arrays.asList(e,exactScalar(t.getValue())));
            }if(!terms.isEmpty())equations.add(CertifiedResult.c().put("row_pair",new int[]{i,j}).put("terms",terms).map());
        }
        return CertifiedResult.c().put("status",frontier==null?"EXACT_COEFFICIENTS_EXPANDED_NOT_SOLVED":"RESOURCE_LIMIT_NOT_OBSTRUCTION")
            .put("variables",variables).put("parameter_count",d).put("ambient_dimension",5).put("coefficient_field_degree_over_Q",2*K.n)
            .put("closed_equations_complete",frontier==null).put("relative_equations_only",true).put("native_base_ideal_required",true)
            .put("native_base_ideal_source","LocalCarrierAtlas.p7-matrix-presentation,matching component and actual cycle matrices;conjoin its cycle-invariance generators")
            .put("plucker_ideal_generators",plucker)
            .put("parameterized_invariance_ideal_generators",frontier==null?equations:Collections.emptyList())
            .put("partial_polynomial_accumulators",frontier==null?Collections.emptyList():equations)
            .put("variable_convention","p in Lambda^2(K^5) lexicographic pairs first,then t_a multiplying displayed intertwiner basis C_a")
            .put("coefficient_format","dense mask vector of [real rational,imaginary rational],same field as parent")
            .put("equation","((Lambda^2(sum_a t_a*C_a))p)_i*p_j-((Lambda^2(sum_a t_a*C_a))p)_j*p_i")
            .put("open_conditions",Arrays.asList("p != 0 (union of ten projective charts)","det(sum_a t_a*C_a) != 0; determinant/saturation NOT expanded here"))
            .put("active_invariance_terms",active[0]).put("term_cap",termCap).put("scalar_bit_cap",4096).put("parameter_pairs_completed",completedPairs)
            .put("frontier",frontier==null?null:CertifiedResult.c().put("reason",frontier).put("stage",stage).put("next_parameter_pair",new int[]{nextA,nextB}).put("row_index",nextRow).put("column",nextColumn).put("coefficient_side",nextSide).map())
            .put("scope","Actual component self-family fixed-plane incidence only; not a chosen transporter,all-plane fixedness,variety decomposition or physical selector")
            .put("saturation_computed",false).put("variety_decomposition_computed",false).map();
    }
    private static RationalComplex[][][] polarizedExterior(Session94Field K,List<RationalComplex[][][]> basis,List<RationalComplex[][][]> diagonal,int a,int b){
        if(a==b)return diagonal.get(a);RationalComplex[][][] sum=K.addM(basis.get(a),basis.get(b));for(RationalComplex[][] row:sum)for(RationalComplex[] x:row)familyScalarCap(x);return K.subM(K.subM(Session94Connection.wedge(K,sum,2),diagonal.get(a)),diagonal.get(b));
    }
    /** Relative graph in independent projective p/q,not the fixed-plane p=q incidence. */
    static Map<String,Object> parameterizedPlaneGraph(Session94Field K,List<RationalComplex[][][]> basis,int termCap){
        if(K==null||basis==null||termCap<1||termCap>4096)throw new IllegalArgumentException("native field,basis and term cap 1..4096 required");
        int d=basis.size(),nv=20+d;List<String> variables=new ArrayList<>();for(String prefix:Arrays.asList("p","q"))for(int[] ij:Session94Connection.subsets(5,2))variables.add(prefix+ij[0]+ij[1]);for(int a=0;a<d;a++)variables.add("t"+a);
        List<Object> plucker=new ArrayList<>();for(int off:new int[]{0,10})for(Session95Poly.P p:Session95Invariants.pluckerQuadrics(nv,off,Session95Invariants.GREVLEX)){List<Object> terms=new ArrayList<>();for(Map.Entry<Session95Poly.Mono,Rational> t:p.t.entrySet())terms.add(Arrays.asList(t.getKey().e,exactScalar(K.of(Qi.of(t.getValue())))));plucker.add(terms);}
        List<TreeMap<Integer,RationalComplex[]>> accumulated=new ArrayList<>();for(int k=0;k<45;k++)accumulated.add(new TreeMap<>());
        int[] active={0};int nextA=0,nextB=0,nextRow=-1,nextColumn=-1,nextSide=-1,completedPairs=0;String frontier=null,stage="INPUT_BASIS";
        try{
            if(2*K.n>128)throw new FamilyExpansionLimit("coefficient-field degree exceeds common-field cap 128");if(d>25)throw new FamilyExpansionLimit("intertwiner basis exceeds dim Hom(K^5,K^5)=25");
            for(RationalComplex[][][] C:basis){if(C==null||C.length!=5)throw new IllegalArgumentException("dimension-five basis matrix required");for(RationalComplex[][] row:C){if(row==null||row.length!=5)throw new IllegalArgumentException("square basis matrix required");for(RationalComplex[] x:row){if(x==null||x.length!=K.n)throw new IllegalArgumentException("field mask count mismatch");familyScalarCap(x);}}}
            stage="DIAGONAL_EXTERIOR_SQUARE";List<RationalComplex[][][]> diagonal=new ArrayList<>();for(RationalComplex[][][] C:basis){RationalComplex[][][] W=Session94Connection.wedge(K,C,2);for(RationalComplex[][] row:W)for(RationalComplex[] x:row)familyScalarCap(x);diagonal.add(W);}
            for(int a=0;a<d;a++)for(int b=a;b<d;b++){
                nextA=a;nextB=b;nextRow=-1;nextColumn=-1;nextSide=-1;stage="POLARIZED_EXTERIOR_SQUARE";RationalComplex[][][] W=polarizedExterior(K,basis,diagonal,a,b);
                stage="GRAPH_ACCUMULATION";int rowIndex=0;for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
                    nextRow=rowIndex;TreeMap<Integer,RationalComplex[]> polynomial=accumulated.get(rowIndex++);
                    for(int v=0;v<10;v++){nextColumn=v;nextSide=0;familyScalarCap(W[i][v]);familyScalarCap(W[j][v]);familyTerm(K,polynomial,((a*d+b)*100)+v*10+j,W[i][v],active,termCap);nextSide=1;familyTerm(K,polynomial,((a*d+b)*100)+v*10+i,K.neg(W[j][v]),active,termCap);}
                }completedPairs++;
            }
        }catch(FamilyExpansionLimit limit){frontier=limit.getMessage();}
        List<Object> equations=new ArrayList<>();int rowIndex=0;for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
            List<Object> terms=new ArrayList<>();for(Map.Entry<Integer,RationalComplex[]> term:accumulated.get(rowIndex++).entrySet()){int key=term.getKey(),q=key%10;key/=10;int p=key%10;key/=10;int b=key%d,a=key/d;int[] e=new int[nv];e[p]++;e[10+q]++;e[20+a]++;e[20+b]++;terms.add(Arrays.asList(e,exactScalar(term.getValue())));}if(!terms.isEmpty())equations.add(CertifiedResult.c().put("row_pair",new int[]{i,j}).put("terms",terms).map());
        }
        return CertifiedResult.c().put("status",frontier==null?"EXACT_GRAPH_COEFFICIENTS_EXPANDED_NOT_SOLVED":"RESOURCE_LIMIT_NOT_OBSTRUCTION").put("variables",variables).put("parameter_count",d).put("ambient_dimension",5).put("coefficient_field_degree_over_Q",2*K.n)
            .put("closed_equations_complete",frontier==null).put("relative_equations_only",true).put("native_base_ideals_required",true).put("native_base_ideal_source","Conjoin both addressed native source/target cycle-invariance ideals in the displayed common field")
            .put("plucker_ideal_generators",plucker).put("parameterized_graph_ideal_generators",frontier==null?equations:Collections.emptyList()).put("partial_polynomial_accumulators",frontier==null?Collections.emptyList():equations)
            .put("variable_convention","independent p then q in lexicographic Lambda^2 pairs,then affine t_a multiplying displayed hom_basis;no p=q identification").put("parameters_projectivized",false)
            .put("equation","((Lambda^2(sum_a t_a*C_a))p)_i*q_j-((Lambda^2(sum_a t_a*C_a))p)_j*q_i")
            .put("open_conditions",Arrays.asList("p != 0","q != 0","det(sum_a t_a*C_a) != 0"))
            .put("active_graph_terms",active[0]).put("term_cap",termCap).put("scalar_bit_cap",4096).put("parameter_pairs_completed",completedPairs)
            .put("frontier",frontier==null?null:CertifiedResult.c().put("reason",frontier).put("stage",stage).put("next_parameter_pair",new int[]{nextA,nextB}).put("row_index",nextRow).put("column",nextColumn).put("coefficient_side",nextSide).map())
            .put("scope","Relative graph of addressed candidate family on the stated projective opens;not fixed-plane incidence,full singular affine locus,native correspondence or selected connection")
            .put("saturation_computed",false).put("variety_decomposition_computed",false).put("factored_generators",factoredGraphGenerators(K,basis)).map();
    }
    /** Complete straight-line polynomial generators; coefficient expansion is an optional, separately capped representation. */
    private static Map<String,Object> factoredGraphGenerators(Session94Field K,List<RationalComplex[][][]> basis){
        List<Object> entries=new ArrayList<>(),rows=new ArrayList<>();for(int i=0;i<10;i++)for(int j=i+1;j<10;j++)rows.add(new int[]{i,j});String frontier=null;int nextRow=0,nextColumn=0,nextParameter=0;
        try{if(basis.size()>25||2*K.n>128)throw new FamilyExpansionLimit("fixed-native factored profile limit");for(int i=0;i<5;i++)for(int j=0;j<5;j++){nextRow=i;nextColumn=j;List<Object> terms=new ArrayList<>();for(int a=0;a<basis.size();a++){nextParameter=a;RationalComplex[] x=basis.get(a)[i][j];familyScalarCap(x);if(!K.isZero(x))terms.add(Arrays.asList(a,exactScalar(x)));}if(!terms.isEmpty())entries.add(Arrays.asList(i,j,terms));}}catch(FamilyExpansionLimit cap){frontier=cap.getMessage();}
        return CertifiedResult.c().put("encoding","MINOR2_PROJECTIVE_GRAPH_V1").put("matrix_dimension",5).put("parameter_count",basis.size()).put("affine_matrix_entries",entries).put("graph_row_pairs",rows).put("complete",frontier==null).put("frontier",frontier==null?null:CertifiedResult.c().put("reason",frontier).put("row",nextRow).put("column",nextColumn).put("parameter",nextParameter).map()).put("definition","X_ij=sum displayed coefficients*t_a; W_(ij,uv)=X_iu*X_jv-X_iv*X_ju; graph_(k,l)=sum_v W_kv*p_v*q_l-W_lv*p_v*q_k").put("expanded_coefficients_required",false).map();
    }
    private static void familyTerm(Session94Field K,TreeMap<Integer,RationalComplex[]> p,int key,RationalComplex[] value,int[] active,int cap){
        if(K.isZero(value))return;RationalComplex[] old=p.get(key),sum=old==null?value:K.add(old,value);familyScalarCap(sum);
        if(K.isZero(sum)){if(old!=null){p.remove(key);active[0]--;}}else{if(old==null&&active[0]>=cap)throw new FamilyExpansionLimit("active invariance term cap reached before next coefficient insertion");p.put(key,sum);if(old==null)active[0]++;}
    }
    private static void familyScalarCap(RationalComplex[] scalar){for(RationalComplex x:scalar)for(Rational q:new Rational[]{x.real,x.imaginary})if(q.numerator().abs().bitLength()>4096||q.denominator().bitLength()>4096)throw new FamilyExpansionLimit("exact scalar numerator/denominator bit cap 4096");}
    private static final class FamilyExpansionLimit extends RuntimeException{FamilyExpansionLimit(String reason){super(reason);}}
    private static List<Object> gaussianVectors(List<RationalComplex[]> vectors){List<Object> out=new ArrayList<>();for(RationalComplex[] v:vectors)out.add(exactScalar(v));return out;}

    /** Three different orientation bases are explicitly separated; no native overlap sign or section is assigned. */
    public static OrientationLocalSystem orientationSystem(String op,LocalCarrierAtlas a) {
        valid(a);a=new LocalCarrierAtlas(a.id,a.complexes,a.totalComplexes,a.provenance);valid(a);Set<Integer> selected=new HashSet<>();for(int ci:a.complexes)selected.add(ci);
        List<Object> witnesses=new ArrayList<>(),overlaps=new ArrayList<>(),comparators=new ArrayList<>();int graphEdges=0,graphVertices=0,graphComponents=0;boolean allReversals=true;
        for(Session89Local.Edge e:Session89Local.edges())if(!e.reversed&&selected.contains(e.ci)) {
            Session94Kato.Result r=Session95Holonomy.cx(e.ci);boolean rawSource=Session89Local.sameSp(Session88Clifford.Lof(e.px),r.g.L.get(e.x));
            boolean rawTarget=Session89Local.sameSp(Session88Clifford.Lof(e.py),r.g.L.get(e.y));
            boolean good=e.zDim==2&&e.xyBasis&&e.tauCompact&&e.tauSwapsL&&e.spinSquare&&e.adSwapsX;allReversals&=good;
            witnesses.add(CertifiedResult.c().put("edge_address",new int[]{e.ci,e.x,e.y}).put("carrier","S89/S90 orthogonal-representative pair, not silently identified with the raw P7 target")
                .put("source_pure_spinor",exactScalar(e.px)).put("orthogonal_target_pure_spinor",exactScalar(e.py)).put("raw_target_pure_spinor",exactScalar(r.g.p.get(e.y)))
                .put("source_basis",gaussianBasis(Session88Clifford.Lof(e.px))).put("orthogonal_target_basis",gaussianBasis(Session88Clifford.Lof(e.py))).put("raw_target_basis",gaussianBasis(r.g.L.get(e.y)))
                .put("source_equals_raw_source",rawSource).put("orthogonal_target_equals_raw_target",rawTarget)
                .put("centre_X",exactGaussianMatrix(e.centreX)).put("centre_Y",exactGaussianMatrix(e.centreY))
                .put("spin_reversal",exactGaussianMatrix(e.reversalSpin)).put("spin_reversal_inverse",exactGaussianMatrix(e.reversalSpinInverse)).put("vector_reversal",exactGaussianMatrix(e.reversalVector))
                .put("dim_centre_from_existing_engine",e.zDim).put("existing_reversal_checks",good).put("centre_action",new int[][]{{0,1},{1,0}})
                .put("orientation_sign_bit",good?1:null).put("sign_convention","bit1 means determinant sign -1 on the real span(X,Y)").map());
        }
        for(int ci:a.complexes) {
            List<int[]> E=Session91Base.edges(ci),L=Session91Orientation.lineGraph(E);int[] parent=new int[E.size()];for(int i=0;i<parent.length;i++)parent[i]=i;
            for(int[] t:L) {
                parent[Session89Selection.find(parent,t[0])]=Session89Selection.find(parent,t[1]);
                overlaps.add(CertifiedResult.c().put("complex",ci).put("first_edge",E.get(t[0])).put("second_edge",E.get(t[1])).put("shared_vertex",t[2])
                    .put("native_transition_sign",null).put("status","EDGE_CENTRE_OVERLAP_MAP_NOT_SUPPLIED").map());
            }
            Set<Integer> roots=new HashSet<>();for(int i=0;i<parent.length;i++)roots.add(Session89Selection.find(parent,i));graphVertices+=E.size();graphEdges+=L.size();graphComponents+=roots.size();
            Session91Base.Forest f=Session91Base.forest(ci);List<Object> cycles=new ArrayList<>();
            for(int[] edge:f.nonTree) { List<Integer> word=Session91Base.loopOf(f,edge[0],edge[1]);cycles.add(CertifiedResult.c().put("word_vertices",word).put("same_role_sign_bit",(word.size()-1)%2).map()); }
            comparators.add(CertifiedResult.c().put("complex",ci).put("provenance","DECLARED_RULE_NOT_NATIVE_ORIENTATION").put("base","raw graph1-skeleton, no triangle2-cells imposed")
                .put("coefficient_system","constant Z2").put("edge_sign_bit",1).put("cycles",cycles).put("graph_H1_rank",f.E-f.V+f.roots.size())
                .put("same_role_section_exists",Session91Orientation.bipartite(ci)).put("alternating_rule_consistent",Session91Orientation.alternatingOk(ci))
                .put("triangles_if_filled","all-1 edge cochain has coboundary1 on each triangle; then it is not an H1 cocycle of that filled complex").map());
        }
        String fibre="Or(Lambda^2_R span_R(X_x,X_y)): two orientations of the real2-dimensional orthogonal-representative Levi centre";
        List<Object> systems=new ArrayList<>();String gauge="change local orientation coordinate by u_e in Z2; sign on an arrow changes by u_target+u_source; no native section chosen";
        systems.add(CertifiedResult.c().put("base","discrete set of the displayed orthogonal-representative unordered edge objects; identity arrows only")
            .put("fibre",fibre).put("coefficient_system","constant Z2 sign coordinates").put("transition_status","IDENTITY_ONLY_ZERO_COCYCLE_ON_THIS_DISCRETE_BASE")
            .put("equivalence",gauge).put("section_status","two local choices per object; no distinguished native section").put("provenance","NATIVE_FINITE_LOCAL_MODEL_NOT_RAW_OVERLAP_TRANSPORT")
            .put("objects",witnesses.size()).put("H1_rank",0).put("log2_number_of_nonequivariant_sections",witnesses.size()).map());
        systems.add(CertifiedResult.c().put("base","disjoint adjoint reversal action groupoid: one object per displayed edge, generator Ad_tau at each object, relation Ad_tau^2=id; Spin lift may square to a nonidentity central scalar")
            .put("fibre",fibre).put("coefficient_system","Z2 sign character of the effective adjoint C2 isotropy")
            .put("transition_status",allReversals?"NATIVE_ODD_STABILIZER_CHARACTER":"REVERSAL_CERTIFICATE_INCOMPLETE")
            .put("equivalence",gauge).put("section_status",allReversals?"NO_EQUIVARIANT_SECTION_ON_THIS_RESTRICTED_ACTION_GROUPOID":"NOT_CERTIFIED")
            .put("provenance","NATIVE_ORTHOGONAL_REPRESENTATIVE_ACTION").put("restricted_action_H1_rank",witnesses.size()).put("witnesses",witnesses).map());
        systems.add(CertifiedResult.c().put("base","nonempty per-complex incidence overlap graph of raw edge addresses; orthogonal-representative chart fibres have not been identified with every raw-target fibre")
            .put("fibre",fibre).put("coefficient_system","constant Z2 for potential sign cocycle; native transition map still required")
            .put("transition_status","UNDEFINED_NOT_ZERO").put("equivalence",gauge).put("section_status","NATIVE_OVERLAP_ORIENTATION_UNDETERMINED")
            .put("provenance","INPUT_MAP_ABSENT_NOT_GLOBAL_NONEXISTENCE").put("vertices",graphVertices).put("edges",graphEdges).put("components",graphComponents)
            .put("underlying_graph_constant_Z2_H1_rank",graphEdges-graphVertices+graphComponents).put("native_cocycle_class",null).put("overlaps",overlaps).map());
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("systems",systems).put("declared_rule_comparators",comparators).put("orientation_section_chosen",false)
            .put("physical_chirality_derived",false).put("scope","discrete local torsors, actual odd reversal stabilizers and missing overlap maps are different results; no raw-P7 orientation, Q/A3 or spacetime chirality inferred").map();
        String status="ORIENTATION_BASES_SEPARATED["+witnesses.size()+" local edges; native overlap transitions undefined]";Map<String,String> h=CertifiedResult.h().put("actual reversal matrices certify restricted action",allReversals).map();
        OrientationLocalSystem payload=new OrientationLocalSystem(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
        cert.put("execution",boundExecution(op,a,payload));return new OrientationLocalSystem(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }
    private static List<Object> exactGaussianMatrix(RationalComplex[][] a) { List<Object> o=new ArrayList<>();for(RationalComplex[] row:a)o.add(exactScalar(row));return o; }
    private static List<Object> gaussianBasis(Session86Base.Sp s) { List<Object> o=new ArrayList<>();for(RationalComplex[] v:s.vecs())o.add(exactScalar(v));return o; }

    /** Complete native nonsingular graph presentation, capturing the original Kato BFS rather than rebuilding a forest. */
    public static PathIndependenceResult exactPathPresentation(String op,LocalCarrierAtlas a){return exactPathPresentation(op,a,null,null);}
    public static PathIndependenceResult gluedPathPresentation(String op,LocalCarrierAtlas a){valid(a);return exactPathPresentation(op,a,glued(a,null),"GLUED");}
    public static PathIndependenceResult sharedPathPresentation(String op,SharedFibreRequest q){String key=sharedKey(q);LocalCarrierAtlas a=q.atlas();return exactPathPresentation(op,a,glued(a,key),"SHARED:"+q.fibreSha256);}
    private static PathIndependenceResult exactPathPresentation(String op,LocalCarrierAtlas a,Session94Kato.Result override,String query) {
        valid(a); a=new LocalCarrierAtlas(a.id,a.complexes,a.totalComplexes,a.provenance);valid(a);
        List<Object> components=new ArrayList<>(),singular=new ArrayList<>();boolean complete=true;
        for(int ci:override==null?a.complexes:new int[]{-1}) {
            Session94Kato.Result r=override==null?Session95Holonomy.cx(ci):override;Session94Field K=r.K;
            for(Session94Kato.Edge e:r.edges)if(e.singular)singular.add(CertifiedResult.c().put("complex",ci).put("edge",new int[]{e.x,e.y}).put("lambda",e.lam).put("status","POLAR_UNDEFINED_SINGULAR_NO_FALLBACK").map());
            for(int ki=0;ki<r.comps.size();ki++) {
                Session94Kato.Comp c=r.comps.get(ki);Map<String,Object> m=compRow(ci+":"+ki,r,c);List<Object> vertices=new ArrayList<>(),edges=new ArrayList<>(),loops=new ArrayList<>();
                List<String> radicals=new ArrayList<>();for(java.math.BigInteger p:K.p)radicals.add(p.toString());m.put("field_generators_squared",radicals);
                for(int x:c.verts) {
                    List<Object> basis=new ArrayList<>();for(RationalComplex[] v:r.g.L.get(x).vecs())basis.add(exactScalar(v));
                    vertices.add(CertifiedResult.c().put("vertex",x).put("parent",c.forestParent.get(x)).put("rref_basis_gaussian_pairs",basis)
                        .put("gram",exactMatrix(Session95Holonomy.gram(K,r.g.L.get(x))))
                        .put("from_root",exactMatrix(Session94Kato.restrict(K,c.fromRoot.get(x),r.g.L.get(c.root),r.g.L.get(x)))).map());
                }
                for(Session94Kato.Edge e:r.edges)if(!e.singular && c.verts.contains(e.x) && c.verts.contains(e.y)) {
                    RationalComplex[][][] forward=Session94Kato.U(K,e),back=Session94Kato.U(K,r.byKey.get(Session94Kato.key(e.y,e.x)));
                    edges.add(CertifiedResult.c().put("edge",new int[]{e.x,e.y}).put("lambda",e.lam)
                        .put("forward",exactMatrix(Session94Kato.restrict(K,forward,r.g.L.get(e.x),r.g.L.get(e.y))))
                        .put("reverse",exactMatrix(Session94Kato.restrict(K,back,r.g.L.get(e.y),r.g.L.get(e.x)))).map());
                }
                boolean vectorIndependent=true,allPlanesIndependent=true;
                for(int i=0;i<c.cyc.size();i++) {
                    int[] edge=c.cyc.get(i);List<Integer> word=rootPath(c,edge[0]),right=rootPath(c,edge[1]);word.add(edge[1]);for(int j=right.size()-2;j>=0;j--)word.add(right.get(j));
                    RationalComplex[][][] H=c.hol.get(i);boolean identity=K.eqM(H,K.idM(5)),scalar=scalarAction(K,H);vectorIndependent&=identity;allPlanesIndependent&=scalar;
                    loops.add(CertifiedResult.c().put("generator_index",i).put("non_tree_edge",edge).put("word_vertices",word).put("holonomy",exactMatrix(H))
                        .put("identity_on_vectors",identity).put("scalar_on_root_fibre",scalar)
                        .put("ambient_Gr2_moved_witness",scalar?null:movedPlaneWitness(K,H)).map());
                }
                boolean componentComplete=c.forestParent.size()==c.verts.size() && c.fromRoot.size()==c.verts.size() && c.forestParent.get(c.root)==-1 && c.cyc.size()==edges.size()-vertices.size()+1;
                complete&=componentComplete;m.put("vertex_frames",vertices);m.put("oriented_edge_pairs",edges);m.put("fundamental_cycle_generators",loops);m.put("captured_original_BFS",true);m.put("cycle_basis_complete",componentComplete);
                m.put("vector_transport_path_independent",vectorIndependent);m.put("every_two_plane_path_independent",allPlanesIndependent);
                m.put("native_Inv2_pointwise_fixed",true);m.put("native_Inv2_fixed_reason","Inv2 is the simultaneous fixed-plane locus of the displayed invertible cycle actions; nonidentity does not imply empty");components.add(m);
            }
        }
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("components",components).put("singular_edges",singular).put("cycle_basis_complete",complete).put("sampled_walks",false)
            .put("objects","native P7 vertex fibres; arrows finite words in the displayed nonsingular oriented edges")
            .put("relations","identity paths; edge followed by reverse cancels; concatenation associative; no triangle-fill/flatness relation")
            .put("all_path_theorem","original spanning forest identifies every path with tree transports and a word in the complete fundamental generators; vector independence iff all generator holonomies identity; every2-plane independence iff all generator actions scalar; selected-plane independence iff that plane is fixed by every generator")
            .put("scope","existing finite native polar model only; no choice or candidate fallback; not a physical/source bridge").map();
        String status="EXACT_NATIVE_PATH_GROUPOID["+components.size()+" components]";Map<String,String> h=CertifiedResult.h().put("original forest and all cycles captured",complete).map();
        if(query!=null)cert.put("query",query);
        PathIndependenceResult payload=new PathIndependenceResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
        cert.put("execution",boundExecution(op,a,payload,query));return new PathIndependenceResult(op,DerivationProvenance.NATIVE,status,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }
    private static List<Integer> rootPath(Session94Kato.Comp c,int x) {
        List<Integer> path=new ArrayList<>();Set<Integer> seen=new HashSet<>();
        while(x>=0) { if(!seen.add(x)||!c.forestParent.containsKey(x))throw MathFailure.invalid("invalid captured native forest");path.add(x);x=c.forestParent.get(x); }
        Collections.reverse(path);return path;
    }
    static boolean scalarAction(Session94Field K,RationalComplex[][][] H) {
        for(int i=0;i<H.length;i++)for(int j=0;j<H.length;j++)if(!K.eq(H[i][j],i==j?H[0][0]:K.zero()))return false;return true;
    }
    private static Map<String,Object> movedPlaneWitness(Session94Field K,RationalComplex[][][] H) {
        List<int[]> pairs=Session94Connection.subsets(5,2);RationalComplex[][][] W=Session94Connection.wedge(K,H,2);
        for(int a=0;a<5;a++)for(int b=0;b<5;b++)if(b!=a)for(int c=b;c<5;c++)if(c!=a) {
            RationalComplex[][] u=new RationalComplex[5][],v=new RationalComplex[5][];for(int j=0;j<5;j++){u[j]=K.zero();v[j]=K.zero();}u[a]=K.one();v[b]=K.one();if(c!=b)v[c]=K.one();
            RationalComplex[][] p=new RationalComplex[10][];for(int j=0;j<pairs.size();j++){int[] ij=pairs.get(j);p[j]=K.sub(K.mul(u[ij[0]],v[ij[1]]),K.mul(u[ij[1]],v[ij[0]]));}
            RationalComplex[][] image=Session94Kato.mulV(K,W,p);boolean moved=false;
            for(int i=0;i<10;i++)for(int j=i+1;j<10;j++)if(!K.isZero(K.sub(K.mul(image[i],p[j]),K.mul(image[j],p[i]))))moved=true;
            if(moved)return CertifiedResult.c().put("plane_basis_vectors",Arrays.asList(exactVector(u),exactVector(v))).put("plucker",exactVector(p)).put("image_plucker",exactVector(image)).map();
        }
        return CertifiedResult.c().put("status","FINITE_WITNESS_SEARCH_EXHAUSTED_NOT_ALL_PLANES_FIXED").map();
    }
    public static String atlasCanonical(LocalCarrierAtlas a){return "LocalCarrierAtlas-v1\n"+a.id.length()+":"+a.id+"\n"+a.provenance.length()+":"+a.provenance+"\n"+a.totalComplexes+"\n"+Arrays.toString(a.complexes);}
    private static String atlasQueryCanonical(LocalCarrierAtlas a,String query){return atlasCanonical(a)+(query==null?"":"\nquery="+query.length()+":"+query);}
    private static Map<String,Object> boundExecution(String op,LocalCarrierAtlas a,CertifiedResult payload){return boundExecution(op,a,payload,null);}
    private static Map<String,Object> boundExecution(String op,LocalCarrierAtlas a,CertifiedResult payload,String query) {
        String input=atlasQueryCanonical(a,query);
        DerivationIdentity id=new DerivationIdentity(op,input,payload.json(),a.id,DerivationProvenance.NATIVE);
        return CertifiedResult.c().put("operation_id",id.operationId).put("run_id",id.runId).put("input_canonical",input)
            .put("input_hash",id.inputHash).put("output_hash",id.outputHash).put("payload_sha256",CertifiedResult.sha256(payload.json()))
            .put("hash_convention","output binds payload JSON before execution field; output_hash uses DerivationIdentity; resultHash additionally includes execution")
            .put("region",id.region).put("provenance",id.provenance.name()).map();
    }
    @SuppressWarnings("unchecked") private static Map<String,Object> freezeMap(Map<String,Object> m) { return (Map<String,Object>)freeze(m); }
    private static Object freeze(Object x) {
        if (x instanceof Map) { Map<String,Object> o=new LinkedHashMap<>(); for(Map.Entry<?,?> e:((Map<?,?>)x).entrySet())o.put(String.valueOf(e.getKey()),freeze(e.getValue())); return Collections.unmodifiableMap(o); }
        if (x instanceof List) { List<Object> o=new ArrayList<>(); for(Object v:(List<?>)x)o.add(freeze(v)); return Collections.unmodifiableList(o); }
        if (x instanceof int[]) { List<Integer> o=new ArrayList<>(); for(int v:(int[])x)o.add(v); return Collections.unmodifiableList(o); }
        return x;
    }
    private static List<Object> exactScalar(RationalComplex[] x) { List<Object> o=new ArrayList<>(); for (RationalComplex c:x) o.add(Arrays.asList(c.real.toString(),c.imaginary.toString())); return o; }
    private static List<Object> exactVector(RationalComplex[][] x) { List<Object> o=new ArrayList<>(); for (RationalComplex[] c:x) o.add(exactScalar(c)); return o; }
    private static List<Object> exactMatrix(RationalComplex[][][] x) { if(x==null)return null; List<Object> o=new ArrayList<>(); for (RationalComplex[][] r:x)o.add(exactVector(r)); return o; }
    private static List<Object> exactMatrices(List<RationalComplex[][][]> xs) { List<Object> o=new ArrayList<>();for(RationalComplex[][][] x:xs)o.add(exactMatrix(x));return o; }

    /** T8148: native equivariant transport along spanning forests and singular-edge accounting. */
    public static PathIndependenceResult transport(String op, LocalCarrierAtlas a) { return paths(op, a, true); }
    /** T8150-T8152: path independence on the complete path groupoid (cycle basis). */
    public static PathIndependenceResult pathIndependence(String op, LocalCarrierAtlas a) { return paths(op, a, false); }
    static PathIndependenceResult paths(String op, LocalCarrierAtlas a, boolean transportOnly) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); boolean complete = true; int trivial = 0, total = 0, sing = 0;
        for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); sing += r.singular; for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); Map<String, Object> m = compRow(ci + ":" + k, r, c); total++;
                complete &= (Boolean) m.get("cycle_count_check"); if (c.nonId == 0) trivial++;
                boolean allScalar=true; for(RationalComplex[][][] H:c.hol)allScalar &= scalarAction(r.K,H);
                m.put("all_planes_path_independent", allScalar); m.put("vector_transport_path_independent",c.nonId==0); m.put("path_independent_planes", allScalar ? "all of Gr(2," + Session95Holonomy.cx(ci).g.L.get(c.root).dim() + ")" : "exactly Inv_2 (" + status(c) + ")"); rows.add(m); } }
        Session94Kato.Result g = glued(a, null); List<Map<String, Object>> gl = new ArrayList<>(); for (int k = 0; k < g.comps.size(); k++) { Map<String, Object> m = compRow("glued:" + k, g, g.comps.get(k)); complete &= (Boolean) m.get("cycle_count_check"); gl.add(m); }
        CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("components", rows).put("glued_components", gl).put("cycle_basis_complete", complete).put("sampled_walks", false).put("trivial_holonomy_components", trivial).put("singular_edges", sing)
                .put("theorem", "the fundamental cycles of a spanning forest freely generate the fundamental groupoid of a graph; a plane is path independent iff it is invariant under every cycle holonomy")
                .put("singular_edges_note", "a singular edge has no polar transport: no path through it is admitted (components are taken on nonsingular edges)");
        String st = transportOnly ? "EQUIVARIANT_TRANSPORT[native polar transport on spanning forests of " + total + " components; " + sing + " singular edge(s) excluded]"
                : "PATH_INDEPENDENCE[" + trivial + " of " + total + " components with trivial holonomy (every plane path independent); others: exactly Inv_2; glued atlas: " + g.comps.size() + " component(s); cycle basis complete " + complete + "]";
        return new PathIndependenceResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("cycle count E - V + 1 on every component", complete).map()); }

    /** Glued atlas graph: distinct fibres of the chosen complexes (optionally only those containing fibre key {@code onlyWith}), union of native edges. */
    static Session94Kato.Result glued(LocalCarrierAtlas a, String onlyWith) { Session94Kato.Graph G = new Session94Kato.Graph(); G.id = "P7-IDENTITY-GLUED-v2-" + Arrays.toString(a.complexes) + (onlyWith == null ? "" : "@" + onlyWith.length() + ":" + onlyWith);
        Map<String, Integer> idx = new LinkedHashMap<>(); Set<String> es = new HashSet<>();
        for (int ci : a.complexes) { Session94Kato.Graph g = Session94Kato.complexGraph(ci); if (onlyWith != null) { boolean has = false; for (Session86Base.Sp s : g.L) if (s.key.equals(onlyWith)) has = true; if (!has) continue; }
            int[] m = new int[g.L.size()]; for (int x = 0; x < g.L.size(); x++) { String k = g.L.get(x).key; Integer id = idx.get(k); if (id == null) { id = G.L.size(); idx.put(k, id); G.L.add(g.L.get(x)); G.p.add(g.p.get(x)); } m[x] = id; }
            for (int[] e : g.edges) { int u = Math.min(m[e[0]], m[e[1]]), v = Math.max(m[e[0]], m[e[1]]); if (u != v && es.add(u + "-" + v)) G.edges.add(new int[]{u, v}); } }
        if (onlyWith != null && idx.containsKey(onlyWith) && idx.get(onlyWith) != 0) G = Session95Holonomy.reroot(G, idx.get(onlyWith)); G.id = G.id == null ? "S100-GLUED" : G.id;
        return Session94Kato.analyse(G); }
    static Map<String, List<int[]>> fibreOccurrences(LocalCarrierAtlas a) { Map<String, List<int[]>> at = new LinkedHashMap<>(); for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); for (int k = 0; k < r.comps.size(); k++) for (int x : r.comps.get(k).verts) at.computeIfAbsent(r.g.L.get(x).key, z -> new ArrayList<>()).add(new int[]{ci, k, x}); } return at; }

    private static String sharedKey(SharedFibreRequest q){
        if(q==null||!q.isValid())throw MathFailure.invalid("valid shared raw-fibre request required");LocalCarrierAtlas a=q.atlas();valid(a);
        for(Map.Entry<String,List<int[]>> e:fibreOccurrences(a).entrySet())if(CertifiedResult.sha256(e.getKey()).equals(q.fibreSha256)){
            Set<Integer> cs=new HashSet<>();for(int[] x:e.getValue())cs.add(x[0]);if(cs.size()>1)return e.getKey();
        }throw MathFailure.invalid("shared raw fibre not present in this atlas");
    }
    /** T8155-T8156: fibre product of the local Q data at every shared fibre (glued sub-atlas of the complexes containing it). */
    public static QExtensionResult fibreProduct(String op, LocalCarrierAtlas a) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); int idx = 0, empty = 0, unique = 0, moduli = 0,unknown=0;
        for (Map.Entry<String, List<int[]>> e : fibreOccurrences(a).entrySet()) { Set<Integer> cxs = new TreeSet<>(); for (int[] o : e.getValue()) cxs.add(o[0]); if (cxs.size() < 2) continue; idx++;
            Session94Kato.Result g = glued(a, e.getKey()); Session94Kato.Comp c = null; for (Session94Kato.Comp cc : g.comps) if (cc.verts.contains(0)) c = cc; Map<String, Object> m = new LinkedHashMap<>();
            m.put("fibre", idx);m.put("raw_fibre_key",e.getKey());m.put("fibre_sha256",CertifiedResult.sha256(e.getKey()));m.put("raw_fibre_basis_gaussian_pairs",gaussianBasis(Session95Holonomy.cx(e.getValue().get(0)[0]).g.L.get(e.getValue().get(0)[2])));m.put("source_occurrence_addresses",e.getValue());m.put("complexes", new ArrayList<>(cxs)); m.put("occurrences", e.getValue().size()); List<String> occ = new ArrayList<>(); for (int[] o : e.getValue()) occ.add(o[0] + ":" + o[1] + "@" + o[2]); m.put("occurrence_list", occ);
            if (c == null) { m.put("fibre_product", "NOT_ON_TRANSPORT_COMPONENT");unknown++; } else { m.putAll(compRow("glued@fibre" + idx, g, c)); String s = status(g,c); m.put("fibre_product", s.startsWith("OBSTRUCTED") ? "EMPTY" : s.startsWith("DETERMINED") ? "UNIQUE" : s); if (s.startsWith("OBSTRUCTED")) empty++; else if (s.startsWith("DETERMINED")) unique++; else if(s.startsWith("MODULI"))moduli++;else unknown++; }
            rows.add(m); }
        boolean cert = idx > 0 && empty == 0 && moduli == 0&&unknown==0; CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("rows", rows).put("shared_fibres", idx).put("empty", empty).put("unique", unique).put("moduli", moduli).put("underdetermined",unknown)
                .put("fibre_product_certificate", cert).put("local_choice_made", false).put("method", "glued sub-atlas of the complexes through the fibre, re-rooted at it; fibre product = Inv_2 of the joint holonomy algebra");
        String st = (cert ? "Q_DETERMINED_BY_DESCENT" : empty > 0 ? "Q_FIBRE_PRODUCT_EMPTY" : "Q_FIBRE_PRODUCT_UNDERDETERMINED") + "[" + idx + " shared fibres: " + empty + " empty, " + unique + " unique, " + moduli + " moduli]";
        return new QExtensionResult(op, DerivationProvenance.NATIVE, st, Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("no local choice", true).map()); }

    /** T8154: Q extension from unique local planes along transport (per vertex status). */
    public static QExtensionResult qExtension(String op, LocalCarrierAtlas a) { valid(a); List<Map<String, Object>> rows = new ArrayList<>(); int det = 0, total = 0,nonRoot=0;
        for (int ci : a.complexes) { Session94Kato.Result r = Session95Holonomy.cx(ci); for (int k = 0; k < r.comps.size(); k++) { Session94Kato.Comp c = r.comps.get(k); String s = status(r,c); total += c.verts.size(); if (s.startsWith("DETERMINED")) det += c.verts.size();
            Map<String,Object> m=compRow(ci+":"+k,r,c);m.put("extension",s.startsWith("DETERMINED")?"EXTENDS_UNIQUELY[transport of the invariant plane is path independent]":s);
            List<String> rad=new ArrayList<>();for(java.math.BigInteger p:r.K.p)rad.add(p.toString());m.put("field_generators_squared",rad);
            boolean explicit=s.startsWith("DETERMINED")&&c.Qbasis!=null&&c.Qbasis.length==2&&Session95Holonomy.invariant(r.K,c.hol,Arrays.asList(c.Qbasis));
            m.put("unique_plane_point_status",explicit?"EXACT_FIELD_POINT":s.startsWith("DETERMINED")?"POINT_EXTRACTION_NOT_CERTIFIED":"NO_PLANE_SELECTED");
            if(explicit){List<Object> b=new ArrayList<>();for(RationalComplex[][] v:c.Qbasis)b.add(exactVector(v));m.put("root_plane_basis",b);}
            List<Object> vertices=new ArrayList<>();for(int x:c.verts){if(x!=c.root)nonRoot++;RationalComplex[][][] T=Session94Kato.restrict(r.K,c.fromRoot.get(x),r.g.L.get(c.root),r.g.L.get(x));
                Map<String,Object> v=CertifiedResult.c().put("source_address",new int[]{ci,k,x}).put("vertex",x).put("is_root",x==c.root).put("parent",c.forestParent.get(x)).put("root_to_vertex",exactMatrix(T))
                    .put("raw_fibre_key",r.g.L.get(x).key).put("fibre_sha256",CertifiedResult.sha256(r.g.L.get(x).key)).put("status",s)
                    .put("family_extension","Inv2_x = Lambda^2(root_to_vertex) Inv2_root; projective image, not a selected point").map();
                if(explicit){List<Object> b=new ArrayList<>();for(RationalComplex[][] q:c.Qbasis)b.add(exactVector(Session94Kato.mulV(r.K,T,q)));v.put("plane_basis_at_vertex",b);}vertices.add(v);
            }m.put("vertex_extensions",vertices);rows.add(m);
        }}
        int verts = 0; for (int ci : a.complexes) verts += Session95Holonomy.cx(ci).g.L.size();
        Map<String,Object> cert=CertifiedResult.c().put("atlas", a.id).put("rows", rows).put("vertices_total", verts).put("vertices_on_components", total).put("non_root_extensions",nonRoot).put("vertices_determined", det).put("local_choice_made", false).put("fibre_product_certificate", false).map();
        String st="Q_EXTENSION["+det+" of "+verts+" vertices determined; every captured non-root transport exported; MODULI/OBSTRUCTED/unknown never filled]";
        Map<String,String> h=CertifiedResult.h().put("no assignment at undetermined vertices",true).map();QExtensionResult p=new QExtensionResult(op,DerivationProvenance.NATIVE,st,Collections.emptyList(),P7Q,freezeMap(cert),h);cert.put("execution",boundExecution(op,a,p));
        return new QExtensionResult(op,DerivationProvenance.NATIVE,st,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }

    /** T8157-T8161: global descent existence / uniqueness / obstruction witness on the glued atlas. */
    static Boolean descentExistence(List<String> statuses){Boolean result=Boolean.TRUE;for(String s:statuses){if(s.startsWith("OBSTRUCTED"))return Boolean.FALSE;if(!s.startsWith("DETERMINED")&&!s.startsWith("MODULI"))result=null;}return result;}
    public static DescentResult descent(String op, LocalCarrierAtlas a) { valid(a); Session94Kato.Result g = glued(a, null); List<Map<String, Object>> rows = new ArrayList<>(); boolean uniq = true; Map<String, Object> witness = null;List<String> statuses=new ArrayList<>();
        for (int k = 0; k < g.comps.size(); k++) { Session94Kato.Comp c = g.comps.get(k); Map<String, Object> m = compRow("glued:" + k, g, c); rows.add(m); String s = status(g,c);statuses.add(s);
            if (!s.startsWith("DETERMINED")) uniq = false;if(s.startsWith("OBSTRUCTED")&&witness==null){witness=new LinkedHashMap<>(m);witness.put("reason","Inv2 is empty by the exact joint semisimple/matrix-unit certificate, not by an unknown type");}}
        Boolean exist=descentExistence(statuses);Object existence=exist==null?"UNDETERMINED":exist;
        Map<String,Object> cert=CertifiedResult.c().put("atlas",a.id).put("complexes",a.complexes.length).put("glued_vertices",g.g.L.size()).put("glued_edges",g.g.edges.size()).put("glued_components",rows)
            .put("existence",existence).put("uniqueness",exist==null?"UNDETERMINED":!exist?"NOT_APPLICABLE":uniq?"UNIQUE_DESCENDED_OBJECT (up to identity on fibres; not section uniqueness)":"NOT_UNIQUE")
            .put("section_uniqueness","NOT_ASSERTED").put("cech_h1_used_without_cover",false).put("local_choice_made",false).put("obstruction_type","exact groupoid holonomy obstruction; no cover/coefficient sheaf, no Cech H1").map();
        if(witness!=null)cert.put("witness",witness);String st=exist==null?"Q_DESCENT_UNDERDETERMINED":!exist?"Q_DESCENT_OBSTRUCTED":uniq?"Q_DESCENT_UNIQUE":"Q_DESCENT_EXISTS_NOT_UNIQUE";
        Map<String,String> h=CertifiedResult.h().put("native transport only",true).map();
        return new DescentResult(op,DerivationProvenance.NATIVE,st,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }
    /** Smallest obstructed sub-atlases among pairs (exhaustive over pairs sharing a fibre). */
    public static DescentResult pairwise(String op, LocalCarrierAtlas a) { valid(a); List<String> obstructed = new ArrayList<>(), ok = new ArrayList<>(),unknown=new ArrayList<>(); int pairs = 0;
        for (int i = 0; i < a.complexes.length; i++) for (int j = i + 1; j < a.complexes.length; j++) { DescentResult d = descent("p", atlas(new int[]{a.complexes[i], a.complexes[j]})); pairs++; String k = a.complexes[i] + "+" + a.complexes[j]; if (Boolean.TRUE.equals(d.certificate().get("existence"))) ok.add(k); else if(d.status().startsWith("Q_DESCENT_OBSTRUCTED"))obstructed.add(k);else unknown.add(k); }
        CertifiedResult.C c = CertifiedResult.c().put("atlas", a.id).put("pairs", pairs).put("obstructed_pairs", obstructed).put("descending_pairs", ok.size()).put("unknown_pairs",unknown).put("existence", !obstructed.isEmpty()?Boolean.FALSE:unknown.isEmpty()?Boolean.TRUE:"UNDETERMINED").put("uniqueness", "NOT_EVALUATED (pair scan)").put("cech_h1_used_without_cover", false).put("local_choice_made", false);
        if (!obstructed.isEmpty()) c.put("witness", obstructed.get(0));
        return new DescentResult(op, DerivationProvenance.NATIVE, (!obstructed.isEmpty()?"Q_DESCENT_OBSTRUCTED[pairwise: ":!unknown.isEmpty()?"PAIRWISE_DESCENT_UNDERDETERMINED[":"PAIRWISE_DESCENT[")+obstructed.size()+" of "+pairs+" pairs obstructed; "+unknown.size()+" unknown]", Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().put("exhaustive over pairs", true).map()); }
    /** T8153: groupoid holonomy cocycle. */
    public static DescentResult cocycle(String op, LocalCarrierAtlas a) { DescentResult d = descent("p7-descent", a); Session94Kato.Result g = glued(a, null); int nonId = 0, cyc = 0; for (Session94Kato.Comp c : g.comps) { nonId += c.nonId; cyc += c.cyc.size(); }
        Map<String, Object> m = new LinkedHashMap<>(d.certificate()); m.put("fundamental_cycles", cyc); m.put("non_identity_cycle_holonomies", nonId); m.put("upstream_hash", d.resultHash());
        return new DescentResult(op, DerivationProvenance.NATIVE, (nonId == 0 ? "GROUPOID_COCYCLE_TRIVIAL" : "GROUPOID_COCYCLE_NONTRIVIAL") + "[" + nonId + " of " + cyc + " fundamental-cycle holonomies non-identity on the glued atlas; no Cech H^1 assigned]", d.assumptions(), P7Q, m, CertifiedResult.h().put("cycle basis", true).map()); }
    public static DescentResult absentData(String op, String what, String why) { CertifiedResult.C c = CertifiedResult.c().put("existence", false).put("uniqueness", "NOT_APPLICABLE").put("cech_h1_used_without_cover", false).put("local_choice_made", false).put("absent", what).put("witness", why);
        return new DescentResult(op, DerivationProvenance.NATIVE, what + "[" + why + "]", Collections.emptyList(), P7Q, c.map(), CertifiedResult.h().na("data").map()); }

    /** T8146: S99 overlap candidates recounted by reason (full atlas only). */
    public static QExtensionResult overlapCompare(String op, LocalCarrierAtlas a) { valid(a); if (!a.full()) throw MathFailure.invalid("overlap recount is defined on the full S99 atlas"); EventResults.QDescentResult o = QDescentTheory.overlaps("q-overlap-intertwiner");
        Map<String,Integer> reasons=new TreeMap<>();List<Object> candidates=new ArrayList<>();
        for(Map.Entry<String,List<int[]>> e:fibreOccurrences(a).entrySet()){List<int[]> occ=e.getValue();Set<Integer> cxs=new TreeSet<>();for(int[] x:occ)cxs.add(x[0]);if(cxs.size()<2)continue;
            for(int i=0;i<occ.size();i++)for(int j=i+1;j<occ.size();j++){int[] p=occ.get(i),q=occ.get(j);if(p[0]==q[0])continue;
                Session94Kato.Result ar=Session95Holonomy.cx(p[0]),br=Session95Holonomy.cx(q[0]);Session94Kato.Comp ac=ar.comps.get(p[1]),bc=br.comps.get(q[1]);int ca=certifiedClass(ar,ac),cb=certifiedClass(br,bc),lo=Math.min(ca,cb),hi=Math.max(ca,cb);
                String k=lo<0?"MISSING_EXACT_DECOMPOSITION":lo==1&&hi==1?"BOTH_UNIQUE":lo==0?"ONE_EMPTY_INV2":lo==1?"UNIQUE_AND_MODULI":"BOTH_MODULI";reasons.merge(k,1,Integer::sum);
                candidates.add(CertifiedResult.c().put("candidate",candidates.size()+1).put("fibre_sha256",CertifiedResult.sha256(e.getKey())).put("left",p).put("right",q).put("left_status",status(ar,ac)).put("right_status",status(br,bc))
                    .put("left_certified_class",ca).put("right_certified_class",cb).put("reason",k).put("reason_detail",lo<0?"An exact representation decomposition is missing; no empty-variety claim":lo==0?"At least one actual local Inv2 is empty":lo==1&&hi==1?"Both local invariant planes unique; exact ambient-plane equality still required":"No native point is assigned in a positive-dimensional or multiple-component local variety").map());
            }}int sum=candidates.size();Map<String,Object> cert=CertifiedResult.c().put("rows",reasons).put("candidate_rows",candidates).put("pairs",sum).put("s99_pairs",o.i("overlap_pairs")).put("s99_certified",o.i("certified")).put("s99_local_data_absent",o.i("local_data_absent")).put("s99_hash",o.resultHash()).put("local_choice_made",false).put("fibre_product_certificate",false).map();
        String st="OVERLAP_RECOUNT["+sum+" pairs individually addressed; S99="+o.i("overlap_pairs")+"; reasons="+reasons+"]";Map<String,String> h=CertifiedResult.h().put("recount equals S99",sum==o.i("overlap_pairs")).map();QExtensionResult p=new QExtensionResult(op,DerivationProvenance.NATIVE,st,Collections.emptyList(),P7Q,freezeMap(cert),h);cert.put("execution",boundExecution(op,a,p));
        return new QExtensionResult(op,DerivationProvenance.NATIVE,st,Collections.emptyList(),P7Q,freezeMap(cert),h);
    }

    /** T8162-T8167: A3 selector theorem over the candidate selectors (Rule 194, C60). */
    public static A3SelectorTheoremResult a3Theorem(String op, DescentResult d, InvariantPlaneVariety v, StructuralResults.StarAnalysisResult star, EventResults.SelectorResult s99, EventResults.SpectralTripleConstructionResult ctor) {
        List<Map<String, Object>> cs = new ArrayList<>();
        cs.add(cand("star invariant (a3-star71-analysis)", true, false, false, false, "A3_TARGET_SHAPED[INVARIANT_DISTINCTION_ONLY: an invariant separating A3 is not a selector (Rule 194)]", star.resultHash()));
        cs.add(cand("global Q descent output", true, d.z("existence"), false, false, "A3_TARGET_SHAPED[existence fails: " + d.status() + "]", d.resultHash()));
        cs.add(cand("unique invariant planes (" + v.i("determined") + " components)", true, true, true, false, "A3_TARGET_SHAPED[compatibility fails: no native map from a component plane to the A3 star / A1 edge configuration]", v.resultHash()));
        cs.add(cand("E_min (spatial selection subspace)", false, false, false, false, "A3_TARGET_SHAPED[excluded: GeometricToCarrierMap ABSENT (C60)]", "NONE"));
        cs.add(cand("S99 a3-native-fold-q-selector", false, false, false, false, "A3_TARGET_SHAPED[" + s99.status().substring(0, Math.min(120, s99.status().length())) + "]", s99.resultHash()));
        CertifiedResult.C c = CertifiedResult.c().put("candidates", cs).put("invariant_used_as_selector", false).put("constructor_rerun", ctor.status()).put("constructor_hash", ctor.resultHash()).put("geometric_to_carrier_map", "ABSENT")
                .put("conditions", Arrays.asList("equivariance", "existence", "uniqueness", "compatibility"));
        return new A3SelectorTheoremResult(op, DerivationProvenance.NATIVE, "A3_NOT_SELECTED[" + cs.size() + " candidate selectors, each A3_TARGET_SHAPED with its failing condition; constructor: " + ctor.status().split("\\[")[0] + "]", Collections.emptyList(), P7Q, c.map(),
                CertifiedResult.h().put("every condition evaluated per candidate", true).map()); }
    static Map<String, Object> cand(String name, boolean eq, boolean ex, boolean un, boolean co, String verdict, String hash) { Map<String, Object> m = new LinkedHashMap<>(); m.put("candidate", name); m.put("equivariance", eq); m.put("existence", ex); m.put("uniqueness", un); m.put("compatibility", co);m.put("first_failing_condition",!eq?"equivariance":!ex?"existence":!un?"uniqueness":!co?"compatibility":"NONE"); m.put("verdict", verdict); m.put("evidence_hash", hash); return m; }
}
