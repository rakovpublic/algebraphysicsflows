package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.linear.RationalVector;
import mathematics.topology.S100Results.*;

import java.util.*;

/**
 * Session 100 Block G (T8186-T8205, Rule 195, KA1, locks C53-C57): the KK-action quote criterion, the five-component fermionic realisation record, the exact real Cl(3,1)
 * product lemma, spin lifts of the fold fibre and the burst index. A gauge representation never certifies fermions and a dimension match never certifies a carrier; chirality is never
 * claimed native; adoption of the KK action reading stays NOT YET (AD-222 default).
 */
public final class FermionicRealizationTheory {
    private FermionicRealizationTheory() {}
    static final Rational O = Rational.ONE, Z = Rational.ZERO;
    public static String vectorInput(RationalVector v){StringBuilder b=new StringBuilder("RationalVector-v1\n"+v.dimension()+"\n");for(int i=0;i<v.dimension();i++){String x=v.get(i).toString();b.append(x.length()).append(':').append(x).append('\n');}return b.toString();}
    private static String emptyInput(){return vectorInput(new RationalVector());}
    private static SpinIndexResult bound(SpinIndexResult r,String input,String region){return new SpinIndexResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),CertifiedResult.executionCertificate(r,input,region),r.hypotheses());}
    private static FermionicRealizationResult bound(FermionicRealizationResult r,String input,String region){return new FermionicRealizationResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),CertifiedResult.executionCertificate(r,input,region),r.hypotheses(),r.nativeA3Parent(),r.referenceParent());}

    /** KA1: the Q99-3.7.1c quote evaluated against the criteria a KK action reading needs. */
    public static QuoteCriterionResult ka1(String op) { List<Map<String, Object>> cr = new ArrayList<>();
        cr.add(row("KK tower m_n ~ n / r(n_k) stated", "SOURCE_QUOTED", "Q99-3.7.1c"));
        cr.add(row("compactification radius r(n_k) of the folded direction named", "SOURCE_QUOTED", "Q99-3.7.1c"));
        cr.add(row("isometry along n_k 'spent'", "SOURCE_ASSERTED", "Q99-3.7.1c (no Killing field given)"));
        cr.add(row("Killing vector field / U(1) isometry on the post-fold carrier", "ABSENT", "no native metric isometry datum"));
        cr.add(row("native action functional on the fold carrier", "ABSENT", "S99 fold-kk-action NATIVE_ACTION_ABSENT"));
        cr.add(row("consistent truncation to the zero-mode sector", "ABSENT", "not stated"));
        int met = 0; for (Map<String, Object> m : cr) if (String.valueOf(m.get("status")).startsWith("SOURCE_QUOTED")) met++;
        CertifiedResult.C c = CertifiedResult.c().put("criteria", cr).put("met", met).put("adoption", "NOT YET").put("adoption_changed", false).put("decision", "AD-222 DEFAULT_PENDING_AUTHOR");
        return new QuoteCriterionResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "CRITERION_PARTIAL[" + met + " of " + cr.size() + " criteria source-quoted; Killing field, action and truncation ABSENT; adoption NOT YET]",
                Collections.singletonList("quote read literally"), Arrays.asList("Q99-3.7.1c"), c.map(), CertifiedResult.h().put("criteria evaluated separately", true).map()); }
    static Map<String, Object> row(String crit, String st, String src) { Map<String, Object> m = new LinkedHashMap<>(); m.put("criterion", crit); m.put("status", st); m.put("source", src); return m; }

    static Rational[][] m(int[][] a) { Rational[][] o = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = Rational.of(a[i][j]); return o; }
    static Rational[][] kron(Rational[][] a, Rational[][] b) { int p = a.length, q = b.length; Rational[][] o = new Rational[p * q][p * q]; for (int i = 0; i < p; i++) for (int j = 0; j < p; j++) for (int k = 0; k < q; k++) for (int l = 0; l < q; l++) o[i * q + k][j * q + l] = a[i][j].multiply(b[k][l]); return o; }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational s = Z; for (int k = 0; k < n; k++) if (a[i][k].signum() != 0 && b[k][j].signum() != 0) s = s.add(a[i][k].multiply(b[k][j])); o[i][j] = s; } return o; }
    static Rational[][] id(int n) { Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = i == j ? O : Z; return o; }
    static boolean isScalar(Rational[][] a, Rational s) { for (int i = 0; i < a.length; i++) for (int j = 0; j < a.length; j++) if (!a[i][j].equals(i == j ? s : Z)) return false; return true; }
    static Rational[][] addM(Rational[][] a, Rational[][] b) { int n = a.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][j].add(b[i][j]); return o; }
    static boolean zero(Rational[][] a) { return isScalar(a, Z); }
    /** Exact real Cl(3,1) generators e1 = s1(x)s1, e2 = s1(x)s3, e3 = s3(x)I, e4 = eps(x)I. */
    public static List<Rational[][]> clifford31() { Rational[][] s1 = m(new int[][]{{0, 1}, {1, 0}}), s3 = m(new int[][]{{1, 0}, {0, -1}}), ep = m(new int[][]{{0, 1}, {-1, 0}}), I = id(2);
        return Arrays.asList(kron(s1, s1), kron(s1, s3), kron(s3, I), kron(ep, I)); }
    /** Product lemma: Cl(3,1) relations hold exactly and e_mu (x) 1 commutes with 1 (x) T for the internal generator T. */
    public static Map<String, Object> productLemma(Rational[][] T) { List<Rational[][]> e = clifford31(); int[] sig = {1, 1, 1, -1}; boolean rel = true;
        for (int a = 0; a < 4; a++) for (int b = 0; b < 4; b++) { Rational[][] ac = addM(mul(e.get(a), e.get(b)), mul(e.get(b), e.get(a))); if (!isScalar(ac, a == b ? Rational.of(2L * sig[a]) : Z)) rel = false; }
        int k = T.length; boolean comm = true; Rational[][] IT = kron(id(4), T); for (Rational[][] g : e) { Rational[][] G = kron(g, id(k)); Rational[][] c1 = mul(G, IT), c2 = mul(IT, G); for (int i = 0; i < c1.length; i++) for (int j = 0; j < c1.length; j++) if (!c1[i][j].equals(c2[i][j])) comm = false; }
        Rational[][] v = mul(mul(e.get(0), e.get(1)), mul(e.get(2), e.get(3))); boolean volSqMinus = isScalar(mul(v, v), O.negate());
        Map<String, Object> m = new LinkedHashMap<>(); m.put("clifford_relations", rel); m.put("signature", "(3,1) real, 4x4"); m.put("commutes_with_internal", comm); m.put("internal_dim", k); m.put("volume_element_square", volSqMinus ? "-1" : "+1");
        m.put("chirality_over_R", volSqMinus ? "NOT_DIAGONALISABLE_OVER_R (needs a complex structure)" : "REAL_SPLIT");List<Object> raw=new ArrayList<>();for(Rational[][] g:e)raw.add(matrixData(g));m.put("clifford_generators",Collections.unmodifiableList(raw));m.put("declared_internal_generator",matrixData(T));m.put("volume_element",matrixData(v)); return m; }

    /** Five-component fermionic realisation record. */
    public static FermionicRealizationResult realization(String op) { List<Map<String, Object>> cs = new ArrayList<>(); Rational[][] T = m(new int[][]{{0, 1}, {-1, 0}}); Map<String, Object> lemma = productLemma(T);
        cs.add(comp("gauge_representation", "CONDITIONAL", "S93 terminal H_F = W + W-bar, dim 32 (conditional on the S93 premises); a gauge representation does not certify fermions"));
        cs.add(comp("fermionic_state_carrier", "BOSONIC_DIMENSION_MATCH_ONLY", "complex dimension 32 = 2 x 16 matches one generation; no Grassmann / spin-statistics structure on the carrier"));
        cs.add(comp("lorentz_compatibility", "LORENTZ_BLOCKED", "no native Lorentz / spin^c datum (Session85Gauge, AD-49); conditional product lemma S (x) H_F: Cl(3,1) relations " + lemma.get("clifford_relations") + ", commutes with internal " + lemma.get("commutes_with_internal")));
        cs.add(comp("chirality", "NOT_DERIVED", "no native grading gamma; volume element squares to " + lemma.get("volume_element_square") + " over R; orbifold chirality steps source-asserted (Q100-3.7.3)"));
        cs.add(comp("real_structure_grading_dirac", "NOT_APPLICABLE", "no finite spectral triple constructed (A3_FINITE_MAP_NOT_DERIVED)"));
        CertifiedResult.C c = CertifiedResult.c().put("components", cs).put("product_lemma", lemma).put("gauge_rep_certifies_fermions", false).put("dimension_match_certifies_carrier", false).put("chirality_claimed_native", false);
        return bound(new FermionicRealizationResult(op, DerivationProvenance.CONDITIONAL, "FERMIONIC_REALIZATION_NOT_DERIVED[gauge rep CONDITIONAL; carrier BOSONIC_DIMENSION_MATCH_ONLY; Lorentz BLOCKED (product lemma exact, conditional); chirality NOT_DERIVED; J/gamma/D NOT_APPLICABLE]",
                Collections.singletonList("five components certified separately (Rule 195)"), Arrays.asList("Q100-3.7.3-3"), c.map(), CertifiedResult.h().put("Cl(3,1) relations exact", (Boolean) lemma.get("clifford_relations")).put("commutation exact", (Boolean) lemma.get("commutes_with_internal")).map()),emptyInput(),"reference-five-way"); }
    static Map<String, Object> comp(String n, String st, String why) { Map<String, Object> m = new LinkedHashMap<>(); m.put("component", n); m.put("status", st); m.put("evidence", why); return m; }

    /** Lorentz compatibility record alone. */
    public static FermionicRealizationResult lorentz(String op) { FermionicRealizationResult r = realization("p7-fermionic-realization"); Map<String, Object> c = new LinkedHashMap<>(r.certificate());c.remove("execution");c.put("upstream_hash", r.resultHash());c.put("upstream_payload",r.json());
        return bound(new FermionicRealizationResult(op, DerivationProvenance.CONDITIONAL, "LORENTZ_BLOCKED[no native Lorentz datum; exact real Cl(3,1) product lemma holds conditionally on an external spinor factor]", r.assumptions(), r.sourceQuotes(), c, CertifiedResult.h().put("same record", true).map()),emptyInput(),"reference-lorentz"); }

    /** Spin structures on the fold fibre T^q: H^1(T^q; Z/2), all retained. */
    public static SpinIndexResult spinLift(String op, int q) { if (q < 1 || q > 8) throw MathFailure.invalid("1 <= q <= 8"); List<String> ss = new ArrayList<>(); for (int b = 0; b < (1 << q); b++) { StringBuilder s = new StringBuilder(); for (int i = 0; i < q; i++) s.append(((b >> i) & 1) == 1 ? "A" : "P"); ss.add(s.toString()); }
        Map<String, Object> rec = new LinkedHashMap<>(); rec.put("q", q); rec.put("spin_structures", ss.size()); rec.put("list", ss); rec.put("selection", "NONE (no native datum selects periodic / antiperiodic)"); rec.put("zero_modes", "periodic structure P^q: constant spinors (KK zero modes); any A factor: no zero mode");
        CertifiedResult.C c = CertifiedResult.c().put("record", rec).put("chirality_claimed_native", false);
        return bound(new SpinIndexResult(op, DerivationProvenance.EXTERNAL_THEOREM, "SPIN_LIFTS[T^" + q + ": " + ss.size() + " spin structures (H^1(T^" + q + "; Z/2)), all retained; no native selection]", Collections.singletonList("flat torus, product metric"), Collections.emptyList(), c.map(), CertifiedResult.h().put("count 2^q", ss.size() == (1 << q)).map()),vectorInput(new RationalVector(Rational.of(q))),"external-flat-torus"); }
    /** Burst index: Dirac index on the fold fibre of a q-event burst. */
    public static SpinIndexResult burstIndex(String op, int q) { if (q < 1 || q > 8) throw MathFailure.invalid("1 <= q <= 8"); Map<String, Object> rec = new LinkedHashMap<>(); rec.put("q", q); rec.put("fibre", "T^" + q);
        rec.put("index", q % 2 == 1 ? "UNDEFINED (odd dimension: no chirality grading)" : "0 (flat torus, no flux: A-hat genus vanishes)"); rec.put("per_event", "each circle event: odd fibre, no chirality"); rec.put("burst_vs_direct", "same fibre T^" + q + " up to the flat metric: same index");
        CertifiedResult.C c = CertifiedResult.c().put("record", rec).put("chirality_claimed_native", false);
        return bound(new SpinIndexResult(op, DerivationProvenance.EXTERNAL_THEOREM, "BURST_INDEX[T^" + q + ": " + rec.get("index") + "; no chirality from the burst]", Collections.singletonList("Atiyah-Singer on a flat torus (external theorem)"), Collections.emptyList(), c.map(), CertifiedResult.h().put("external theorem", true).map()),vectorInput(new RationalVector(Rational.of(q))),"external-flat-torus"); }
    private static List<Object> matrixData(Rational[][] a){List<Object> out=new ArrayList<>();for(Rational[] row:a){List<Object> r=new ArrayList<>();for(Rational x:row)r.add(x.toString());out.add(Collections.unmodifiableList(r));}return Collections.unmodifiableList(out);}
    private static int integer(Rational x,int lo,int hi,String name){if(!x.denominator().equals(java.math.BigInteger.ONE)||x.compareTo(Rational.of(lo))<0||x.compareTo(Rational.of(hi))>0)throw MathFailure.invalid(name+" outside declared integer domain");return x.numerator().intValueExact();}
    private static Rational radius(RationalVector v,int size){if(v==null||v.dimension()!=size||v.get(0).signum()<=0)throw MathFailure.invalid("positive rational radius and complete declared operator input required");return v.get(0);}
    private static SpinIndexResult declaredResult(String op,String status,Map<String,Object> record,Rational r,boolean index,RationalVector input){
        Map<String,Object> c=CertifiedResult.c().put("record",Collections.unmodifiableMap(record)).put("radius",r).put("declared_operator_model",true).put("operator_domain_declared",true).put("chirality_claimed_native",false)
            .put("native_spin_action_derived",false).put("native_projection_adopted",false).put("orientation_supplies_chirality",false).put("index_claimed",index).put("index_domain_verified",index).map();
        return bound(new SpinIndexResult(op,DerivationProvenance.CONDITIONAL,status,Arrays.asList("external compact carrier and operator/domain exactly as declared; no CCDR adoption","display window is not a truncation used to prove zero-mode completeness"),Collections.emptyList(),c,CertifiedResult.h().put("exact Fourier/ODE calculation",true).put("declared self-adjoint domain",true).map()),vectorInput(input),index?"declared-orbifold":"declared-circle");
    }
    /** Exact odd-circle spectrum; the two spectator chiral sectors are declared, not a native fermion module. Input[r,spinBit,window]. */
    public static SpinIndexResult circleModes(String op,RationalVector v){Rational r=radius(v,3);int spin=integer(v.get(1),0,1,"spin bit"),N=integer(v.get(2),0,64,"display window");Rational alpha=Rational.of(spin,2);List<Object> modes=new ArrayList<>();
        for(int n=-N-spin;n<=N;n++){Rational f=Rational.of(n).add(alpha).divide(r);modes.add(Collections.unmodifiableMap(CertifiedResult.c().put("integer",n).put("frequency",f).put("paired_integer",-n-spin).put("spectator_chiral_sectors",Arrays.asList("LEFT","RIGHT")).map()));}
        int zeros=spin==0?1:0;Map<String,Object> rec=CertifiedResult.c().put("operator","D=-i/r*d/dtheta on S1, acting identically on a DECLARED two-sector spectator factor").put("domain","H1([0,2pi],C^2), psi(2pi)=exp(2pi*i*alpha)psi(0)")
            .put("alpha",alpha).put("spin_bit",spin).put("radius",r).put("display_window",N).put("modes",Collections.unmodifiableList(modes)).put("all_integer_spectrum_formula","lambda_n=(n+alpha)/r, n in Z; eigenspace has both declared spectator sectors")
            .put("mode_pairing_involution","n -> -n-2*alpha; alpha in {0,1/2}; lambda_partner=-lambda_n").put("zero_mode_completeness","n+alpha=0 with integer n iff alpha=0, then n=0; proof over all Z, not the display window")
            .put("left_zero_sectors",zeros).put("right_zero_sectors",zeros).put("zero_mode_chiral_asymmetry",0).put("odd_circle_chiral_index","NOT_DEFINED_BY_THIS_ODD_OPERATOR; external spectator grading commutes with D and is not an even spectral-triple grading")
            .put("native_parent_spinor_module",false).put("native_spin_structure_selected",false).put("extra_projection",false).put("orientation_is_chiral_grading",false).map();
        return declaredResult(op,"CONDITIONAL_CIRCLE_SPIN_SPECTRUM["+(spin==0?"periodic: paired zero sectors":"antiperiodic: no zero modes")+"; no native chirality or index]",rec,r,false,v);
    }
    /** Separate interval/orbifold operator, not a consequence of a fold. Input[r,eta0,etaPi,window]. */
    public static SpinIndexResult orbifoldModes(String op,RationalVector v){Rational r=radius(v,4);int e0=integer(v.get(1),-1,1,"eta0"),ep=integer(v.get(2),-1,1,"etaPi"),N=integer(v.get(3),0,64,"display window");if(e0==0||ep==0)throw MathFailure.invalid("endpoint signs must be +1 or -1");
        Rational[][] s1=m(new int[][]{{0,1},{1,0}}),gamma=m(new int[][]{{1,0},{0,-1}});boolean anti=zero(addM(mul(s1,gamma),mul(gamma,s1)));boolean boundary=s1[0][0].signum()==0&&s1[1][1].signum()==0;boolean same=e0==ep;List<Object> modes=new ArrayList<>();
        for(int n=0;n<=N;n++){Rational k=Rational.of(n).add(same?Z:Rational.of(1,2)).divide(r);for(int sign:k.signum()==0?new int[]{0}:new int[]{-1,1})modes.add(Collections.unmodifiableMap(CertifiedResult.c().put("integer",n).put("wave_number",k).put("signed_frequency",k.multiply(Rational.of(sign))).put("chirality_if_zero",sign==0?e0:0).put("basis_profile",e0==1?"(cos(k*y), i*sign*sin(k*y))":"(i*sign*sin(k*y), cos(k*y))").map()));}
        int left=same&&e0==1?1:0,right=same&&e0==-1?1:0;Map<String,Object> rec=CertifiedResult.c().put("operator","D_y=-i*sigma1*d/dy on [0,pi*r], C^2").put("domain","H1 spinors; sigma3*psi(0)=eta0*psi(0), sigma3*psi(pi*r)=etaPi*psi(pi*r)")
            .put("radius",r).put("eta0",e0).put("etaPi",ep).put("display_window",N).put("sigma1",matrixData(s1)).put("grading",matrixData(gamma)).put("grading_square_one",isScalar(mul(gamma,gamma),O)).put("grading_self_adjoint",true).put("grading_anticommutes_D",anti)
            .put("reflection_parity","P=sigma3*R; R*d/dy=-d/dy*R; hence [P,D_y]=0").put("parity_commutes_operator",anti).put("endpoint_boundary_form","-i*psi^dagger*sigma1*phi at each endpoint; each declared sigma3 eigenspace is one-dimensional maximal isotropic")
            .put("boundary_form_zero",boundary).put("self_adjoint_domain","separated maximal isotropic endpoint lines; H1 trace domain; finite interval, compact resolvent")
            .put("all_mode_formula",same?"k=n/r, n>=0; nonzero eigenvalues +/-k, one zero sector":"k=(n+1/2)/r, n>=0; eigenvalues +/-k; no zero mode")
            .put("modes",Collections.unmodifiableList(modes)).put("left_zero_sectors",left).put("right_zero_sectors",right).put("conditional_chiral_index",left-right)
            .put("index_proof","D+ is derivative with one endpoint condition for each eta=-1; kernel dimension=1 iff neither endpoint constrains it; adjoint kernel dimension=1 iff both do; index=(eta0+etaPi)/2")
            .put("additional_premises",Arrays.asList("external interval/circle-orbifold model","specified parity on an external two-chirality factor","the two endpoint projectors and self-adjoint domain"))
            .put("native_orbifold_projection_adopted",false).put("orientation_is_chiral_grading",false).put("spacetime_or_gauge_multiplicity_supplied",false).map();
        return declaredResult(op,"CONDITIONAL_ORBIFOLD_PARITY_SPECTRUM[extra endpoint/domain premises; conditional index "+(left-right)+"; never native]",rec,r,true,v);
    }
    /** Actual constructor-route audit; does not substitute conditional spinors or a gauge table for a missing native module. */
    public static FermionicRealizationResult nativeAudit(String op,A3SelectorTheoremResult a3,FermionicRealizationResult r){
        if(a3==null||!a3.valid()||!a3.executionValid()||!P7AuditInputs.a3Operation(a3.operation())||r==null||!r.valid()||!r.executionValid()||!"p7-fermionic-realization".equals(r.operation()))throw MathFailure.invalid("actual typed A3 audit and five-component result required");
        Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.remove("execution");Map<String,Object> extensions=new LinkedHashMap<>();
        Object ae=a3.certificate().get("execution");if(!(ae instanceof Map)||!(((Map<?,?>)ae).get("region") instanceof String))throw MathFailure.invalid("actual A3 execution region required");
        c.put("conditional_fermion_parent_payload",r.json());c.put("conditional_fermion_parent_hash",r.resultHash());c.put("a3_first_failing_condition",a3.s("first_failing_condition"));
        for(String name:Arrays.asList("native_graded_CAR_Clifford_state_module","native_spacetime_Spin_action","native_spinor_tensor_product","actual_chiral_module","Dirac_operator_connection_and_domain","real_structure_J","grading_gamma","first_order_and_KO_relations","fermionic_local_module_descent","elliptic_index_with_analytic_domain","burst_direct_domain_intertwiner","full_anomalies_on_actual_derived_modules"))extensions.put(name,"BLOCKED_NATIVE_CONSTRUCTOR_INPUT_NOT_PRODUCED");
        c.put("independent_extensions",Collections.unmodifiableMap(extensions));c.put("native_extension_input_audits",nativeExtensionInputAudits());c.put("dirac_terminal","DIRAC_NOT_DERIVED");c.put("native_a3_parent_hash",a3.resultHash());c.put("native_a3_parent_payload",a3.json());c.put("actual_native_constructor_module",null);c.put("actual_native_spacetime_factor",null);c.put("actual_native_operator_domain",null);
        c.put("conditional_circle_producer","CCDRFinitePath.declared-circle-spin-spectrum");c.put("conditional_orbifold_producer","CCDRFinitePath.declared-orbifold-parity-spectrum");c.put("native_fermionic_terminal","BLOCKED");c.put("source_scope","actual native P7-to-A3 constructor route only; no theorem excluding all possible fermion constructions");
        return bound(new FermionicRealizationResult(op,DerivationProvenance.NATIVE,"FERMIONIC_BLOCKED_NATIVE_CONSTRUCTOR_INPUTS[conditional gauge/Clifford records are separate; no state module, spacetime action, J/gamma/D, descent/index/anomaly certificate]",Collections.emptyList(),r.sourceQuotes(),c,CertifiedResult.h().put("actual registered A3 prerequisite consumed",true).put("conditional comparisons not promoted",true).map(),a3,r),"NativeFermionicAudit-v1\n"+a3.resultHash()+"\n"+r.resultHash(),(String)((Map<?,?>)ae).get("region"));
    }

    /** An absence audit reports missing data; it is not a positive native operator verifier. */
    private static Map<String,Object> missingNativeInputs(String terminal,String...required){
        List<String> names=Collections.unmodifiableList(Arrays.asList(required.clone()));Map<String,Object> supplied=new LinkedHashMap<>();for(String name:names)supplied.put(name,null);
        return Collections.unmodifiableMap(CertifiedResult.c().put("schema","NativeFermionicInputAbsence-v1").put("terminal",terminal).put("required_inputs",names).put("missing_inputs",names).put("supplied_native_inputs",Collections.unmodifiableMap(supplied)).put("positive_native_construction",false).put("positive_native_verifier_implemented",false).map());
    }
    private static Map<String,Object> diracInputAbsence(){return missingNativeInputs("DIRAC_NOT_DERIVED","actual_fermionic_carrier","spacetime_spin_action","compatible_connection","operator_domain");}
    private static Map<String,Object> nativeExtensionInputAudits(){
        Map<String,Object> records=new LinkedHashMap<>();
        records.put("native_graded_CAR_Clifford_state_module",missingNativeInputs("FERMIONIC_STATE_MODULE_NOT_DERIVED","actual_graded_state_carrier","CAR_or_Clifford_action"));
        records.put("native_spacetime_Spin_action",missingNativeInputs("SPIN_ACTION_NOT_DERIVED","actual_fermionic_carrier","native_spacetime_Spin_action"));
        records.put("native_spinor_tensor_product",missingNativeInputs("SPINOR_TENSOR_PRODUCT_NOT_DERIVED","actual_fermionic_carrier","native_spacetime_spinor_factor","verified_tensor_intertwiner"));
        records.put("actual_chiral_module",missingNativeInputs("CHIRAL_MODULE_NOT_DERIVED","actual_fermionic_carrier","verified_chiral_grading"));
        records.put("Dirac_operator_connection_and_domain",diracInputAbsence());
        records.put("real_structure_J",missingNativeInputs("REAL_STRUCTURE_NOT_DERIVED","certified_fermionic_carrier","actual_real_structure_action","KO_sign_data"));
        records.put("grading_gamma",missingNativeInputs("GRADING_NOT_DERIVED","certified_fermionic_carrier","actual_grading_action","compatible_D_and_J"));
        records.put("first_order_and_KO_relations",missingNativeInputs("FIRST_ORDER_KO_NOT_DERIVED","certified_fermionic_carrier","actual_D_J_gamma","algebra_and_opposite_actions"));
        records.put("fermionic_local_module_descent",missingNativeInputs("FERMIONIC_DESCENT_NOT_DERIVED","actual_local_fermionic_modules","verified_module_transports","compatible_overlap_cocycle"));
        records.put("elliptic_index_with_analytic_domain",missingNativeInputs("NATIVE_INDEX_NOT_DERIVED","actual_native_elliptic_operator","verified_analytic_domain","Fredholm_or_compactness_hypotheses"));
        records.put("burst_direct_domain_intertwiner",missingNativeInputs("INDEX_TRANSPORT_NOT_DERIVED","certified_action_and_spin_structure","compatible_sequential_and_direct_domains","exact_truncation_intertwiner"));
        records.put("full_anomalies_on_actual_derived_modules",missingNativeInputs("NATIVE_MODULE_ANOMALIES_NOT_EVALUATED","actual_derived_fermionic_modules","actual_gauge_representations","applicable_local_mixed_and_global_anomaly_data"));
        return Collections.unmodifiableMap(records);
    }

    private static final List<String> COMPONENTS=Arrays.asList("gauge_representation","fermionic_state_carrier","lorentz_compatibility","chirality","real_structure_grading_dirac");
    private static final List<String> COMPONENT_STATUS=Arrays.asList("CONDITIONAL","BOSONIC_DIMENSION_MATCH_ONLY","LORENTZ_BLOCKED","NOT_DERIVED","NOT_APPLICABLE");
    private static final List<String> EXTENSIONS=Arrays.asList("native_graded_CAR_Clifford_state_module","native_spacetime_Spin_action","native_spinor_tensor_product","actual_chiral_module","Dirac_operator_connection_and_domain","real_structure_J","grading_gamma","first_order_and_KO_relations","fermionic_local_module_descent","elliptic_index_with_analytic_domain","burst_direct_domain_intertwiner","full_anomalies_on_actual_derived_modules");
    private static boolean flag(Map<?,?> m,String k,boolean v){return Boolean.valueOf(v).equals(m.get(k));}
    private static boolean binding(CertifiedResult r,String input,String region){if(!r.executionValid())return false;Map<?,?> e=(Map<?,?>)r.certificate().get("execution");return input.equals(e.get("input_canonical"))&&region.equals(e.get("region"));}
    private static Rational rational(Object x){if(x instanceof Rational)return (Rational)x;if(x instanceof Integer)return Rational.of((Integer)x);if(x instanceof Long)return Rational.of((Long)x);throw MathFailure.invalid("exact rational required");}
    private static boolean parentHash(Map<String,Object> c,String payload,String hash){return c.get(payload) instanceof String&&CertifiedResult.sha256((String)c.get(payload)).equals(c.get(hash));}
    /** This profile certifies the reference/blocked route, not arbitrary or positive native modules. */
    public static boolean validFermionicContract(FermionicRealizationResult r){
        Map<String,Object> c=r.certificate();if(!r.executionValid()||!flag(c,"gauge_rep_certifies_fermions",false)||!flag(c,"dimension_match_certifies_carrier",false)||!flag(c,"chirality_claimed_native",false))return false;
        for(String k:Arrays.asList("orientation_supplies_chirality","orbifold_silently_adopted","index_without_domain","incomplete_anomalies_claimed_complete"))if(c.containsKey(k)&&!flag(c,k,false))return false;
        List<?> rows=r.list("components");if(rows.size()!=5)return false;Set<String> seen=new HashSet<>();
        for(Object obj:rows){if(!(obj instanceof Map))return false;Map<?,?> row=(Map<?,?>)obj;int i=COMPONENTS.indexOf(row.get("component"));if(i<0||!seen.add(COMPONENTS.get(i))||!COMPONENT_STATUS.get(i).equals(row.get("status"))||!(row.get("evidence") instanceof String)||((String)row.get("evidence")).isEmpty())return false;}
        if(!productLemma(m(new int[][]{{0,1},{-1,0}})).equals(c.get("product_lemma")))return false;
        if(P7AuditInputs.fermionOperation(r.operation())){
            if(r.provenance()!=DerivationProvenance.NATIVE||!r.status().startsWith("FERMIONIC_BLOCKED_NATIVE_CONSTRUCTOR_INPUTS")||!"BLOCKED".equals(c.get("native_fermionic_terminal")))return false;
            if(!"DIRAC_NOT_DERIVED".equals(c.get("dirac_terminal"))||!nativeExtensionInputAudits().equals(c.get("native_extension_input_audits")))return false;
            if(!parentHash(c,"native_a3_parent_payload","native_a3_parent_hash")||!parentHash(c,"conditional_fermion_parent_payload","conditional_fermion_parent_hash"))return false;
            if(!c.containsKey("actual_native_constructor_module")||c.get("actual_native_constructor_module")!=null||!c.containsKey("actual_native_spacetime_factor")||c.get("actual_native_spacetime_factor")!=null||!c.containsKey("actual_native_operator_domain")||c.get("actual_native_operator_domain")!=null)return false;
            Object ext=c.get("independent_extensions");if(!(ext instanceof Map)||!((Map<?,?>)ext).keySet().equals(new HashSet<String>(EXTENSIONS)))return false;for(Object v:((Map<?,?>)ext).values())if(!"BLOCKED_NATIVE_CONSTRUCTOR_INPUT_NOT_PRODUCED".equals(v))return false;
            if(!Arrays.asList("DESCENDED_Q_OBJECT_OBSTRUCTED","TARGET_STAR_GROUP_ACTION_INPUT_MISSING","Q_EXISTENCE_NOT_VERIFIED").contains(c.get("a3_first_failing_condition")))return false;
            A3SelectorTheoremResult a3=r.nativeA3Parent();FermionicRealizationResult ref=r.referenceParent();
            if(a3==null||ref==null||!a3.valid()||!ref.valid()||!P7AuditInputs.a3Operation(a3.operation())||!ref.operation().equals("p7-fermionic-realization")||ref.provenance()!=DerivationProvenance.CONDITIONAL||!a3.json().equals(c.get("native_a3_parent_payload"))||!ref.json().equals(c.get("conditional_fermion_parent_payload"))||!a3.s("first_failing_condition").equals(c.get("a3_first_failing_condition")))return false;
            Object ae=a3.certificate().get("execution");return ae instanceof Map&&((Map<?,?>)ae).get("region") instanceof String&&binding(r,"NativeFermionicAudit-v1\n"+a3.resultHash()+"\n"+ref.resultHash(),(String)((Map<?,?>)ae).get("region"));
        }
        if(r.provenance()!=DerivationProvenance.CONDITIONAL)return false;
        if(r.status().startsWith("FERMIONIC_REALIZATION_NOT_DERIVED"))return binding(r,emptyInput(),"reference-five-way");
        return r.status().startsWith("LORENTZ_BLOCKED")&&parentHash(c,"upstream_payload","upstream_hash")&&binding(r,emptyInput(),"reference-lorentz");
    }
    @SuppressWarnings("unchecked") public static boolean validDeclaredContract(SpinIndexResult r){
        Map<String,Object> c=r.certificate();if(r.provenance()!=DerivationProvenance.CONDITIONAL||!flag(c,"declared_operator_model",true)||!flag(c,"operator_domain_declared",true)||r.q("radius").signum()<=0)return false;
        for(String k:Arrays.asList("chirality_claimed_native","native_spin_action_derived","native_projection_adopted","orientation_supplies_chirality"))if(!flag(c,k,false))return false;
        if(!(c.get("record") instanceof Map))return false;Map<String,Object> rec=(Map<String,Object>)c.get("record");Rational rad=r.q("radius");if(!rad.equals(rational(rec.get("radius"))))return false;
        int n=integer(rational(rec.get("display_window")),0,64,"window");if(!(rec.get("modes") instanceof List))return false;List<?> modes=(List<?>)rec.get("modes");
        if(r.status().startsWith("CONDITIONAL_CIRCLE_SPIN_SPECTRUM")){
            int bit=integer(rational(rec.get("spin_bit")),0,1,"spin");Rational alpha=Rational.of(bit,2);if(!alpha.equals(rec.get("alpha"))||modes.size()!=2*n+bit+1)return false;
            if(!"D=-i/r*d/dtheta on S1, acting identically on a DECLARED two-sector spectator factor".equals(rec.get("operator"))||!"H1([0,2pi],C^2), psi(2pi)=exp(2pi*i*alpha)psi(0)".equals(rec.get("domain")))return false;
            for(int i=0;i<modes.size();i++){if(!(modes.get(i) instanceof Map))return false;Map<?,?> mode=(Map<?,?>)modes.get(i);int k=i-n-bit;if(!Integer.valueOf(k).equals(mode.get("integer"))||!Rational.of(k).add(alpha).divide(rad).equals(mode.get("frequency"))||!Integer.valueOf(-k-bit).equals(mode.get("paired_integer"))||!Arrays.asList("LEFT","RIGHT").equals(mode.get("spectator_chiral_sectors")))return false;}
            for(String k:Arrays.asList("native_parent_spinor_module","native_spin_structure_selected","extra_projection","orientation_is_chiral_grading"))if(!flag(rec,k,false))return false;
            return Integer.valueOf(1-bit).equals(rec.get("left_zero_sectors"))&&Integer.valueOf(1-bit).equals(rec.get("right_zero_sectors"))&&Integer.valueOf(0).equals(rec.get("zero_mode_chiral_asymmetry"))&&flag(c,"index_claimed",false)&&flag(c,"index_domain_verified",false)
                &&binding(r,vectorInput(new RationalVector(rad,Rational.of(bit),Rational.of(n))),"declared-circle");
        }
        int e0=integer(rational(rec.get("eta0")),-1,1,"eta0"),ep=integer(rational(rec.get("etaPi")),-1,1,"etaPi");if(e0==0||ep==0)return false;boolean same=e0==ep;
        if(!"D_y=-i*sigma1*d/dy on [0,pi*r], C^2".equals(rec.get("operator"))||!"H1 spinors; sigma3*psi(0)=eta0*psi(0), sigma3*psi(pi*r)=etaPi*psi(pi*r)".equals(rec.get("domain")))return false;
        if(!matrixData(m(new int[][]{{0,1},{1,0}})).equals(rec.get("sigma1"))||!matrixData(m(new int[][]{{1,0},{0,-1}})).equals(rec.get("grading")))return false;
        for(String k:Arrays.asList("grading_square_one","grading_self_adjoint","grading_anticommutes_D","parity_commutes_operator","boundary_form_zero"))if(!flag(rec,k,true))return false;
        for(String k:Arrays.asList("native_orbifold_projection_adopted","orientation_is_chiral_grading","spacetime_or_gauge_multiplicity_supplied"))if(!flag(rec,k,false))return false;
        if(!Arrays.asList("external interval/circle-orbifold model","specified parity on an external two-chirality factor","the two endpoint projectors and self-adjoint domain").equals(rec.get("additional_premises")))return false;
        int pos=0;for(int k=0;k<=n;k++){Rational wave=Rational.of(k).add(same?Z:Rational.of(1,2)).divide(rad);for(int sign:wave.signum()==0?new int[]{0}:new int[]{-1,1}){if(pos>=modes.size()||!(modes.get(pos) instanceof Map))return false;Map<?,?> mode=(Map<?,?>)modes.get(pos++);if(!Integer.valueOf(k).equals(mode.get("integer"))||!wave.equals(mode.get("wave_number"))||!wave.multiply(Rational.of(sign)).equals(mode.get("signed_frequency"))||!Integer.valueOf(sign==0?e0:0).equals(mode.get("chirality_if_zero"))||!(e0==1?"(cos(k*y), i*sign*sin(k*y))":"(i*sign*sin(k*y), cos(k*y))").equals(mode.get("basis_profile")))return false;}}
        return pos==modes.size()&&Integer.valueOf(same&&e0==1?1:0).equals(rec.get("left_zero_sectors"))&&Integer.valueOf(same&&e0==-1?1:0).equals(rec.get("right_zero_sectors"))&&Integer.valueOf((e0+ep)/2).equals(rec.get("conditional_chiral_index"))&&flag(c,"index_claimed",true)&&flag(c,"index_domain_verified",true)
            &&binding(r,vectorInput(new RationalVector(rad,Rational.of(e0),Rational.of(ep),Rational.of(n))),"declared-orbifold");
    }
    @SuppressWarnings("unchecked") public static boolean validLegacySpinContract(SpinIndexResult r){
        if(!(r.certificate().get("record") instanceof Map))return false;Map<String,Object> rec=(Map<String,Object>)r.certificate().get("record");
        if(r.status().startsWith("NOT_APPLICABLE"))return r.provenance()==DerivationProvenance.NATIVE&&"DIRAC_NOT_DERIVED".equals(r.certificate().get("dirac_terminal"))&&diracInputAbsence().equals(r.certificate().get("dirac_input_audit"))&&flag(rec,"available",false)&&"typed SpectralTripleConstructionResult from a native A3 finite map".equals(rec.get("input"))&&binding(r,emptyInput(),"native-A3-constructor-input-absence");
        if(r.provenance()!=DerivationProvenance.EXTERNAL_THEOREM)return false;int q=integer(rational(rec.get("q")),1,8,"q");if(!binding(r,vectorInput(new RationalVector(Rational.of(q))),"external-flat-torus"))return false;
        if(r.status().startsWith("SPIN_LIFTS")){List<String> expected=new ArrayList<>();for(int b=0;b<(1<<q);b++){StringBuilder s=new StringBuilder();for(int k=0;k<q;k++)s.append(((b>>k)&1)==0?'P':'A');expected.add(s.toString());}return Integer.valueOf(1<<q).equals(rec.get("spin_structures"))&&expected.equals(rec.get("list"))&&"NONE (no native datum selects periodic / antiperiodic)".equals(rec.get("selection"));}
        return r.status().startsWith("BURST_INDEX")&&("T^"+q).equals(rec.get("fibre"))&&(q%2==1?"UNDEFINED (odd dimension: no chirality grading)":"0 (flat torus, no flux: A-hat genus vanishes)").equals(rec.get("index"));
    }

    /** FiniteDiracModuli: constructor input for J / gamma / D. */
    public static SpinIndexResult jgdConstructorInput(String op) { Map<String, Object> rec = new LinkedHashMap<>(); rec.put("input", "typed SpectralTripleConstructionResult from a native A3 finite map"); rec.put("available", false); rec.put("reason", "A3_FINITE_MAP_NOT_DERIVED (S99/S100)");
        CertifiedResult.C c = CertifiedResult.c().put("record", rec).put("chirality_claimed_native", false).put("dirac_terminal","DIRAC_NOT_DERIVED").put("dirac_input_audit",diracInputAbsence());
        return bound(new SpinIndexResult(op, DerivationProvenance.NATIVE, "NOT_APPLICABLE[J / gamma / D constructor input absent: A3_FINITE_MAP_NOT_DERIVED]", Collections.emptyList(), Collections.emptyList(), c.map(), CertifiedResult.h().na("constructor input").map()),emptyInput(),"native-A3-constructor-input-absence"); }
}
