package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.S100Results;

import java.util.*;

/**
 * Session 100 (T8207-T8211): SST-100 arrows from typed, same-run, hash-consistent pipeline inputs. Verdict orchestration only: each arrow reads the status/provenance of one typed result.
 * STRICT closes only NATIVE/DERIVED closing statuses; SPLIT_ALL additionally accepts SOURCE_CONDITIONAL closing statuses; FIXTURE admits fixture inputs but a fixture input never closes an
 * arrow. Comparator results never close; fixture, manually assembled, stale-run, hash-mismatched and missing-producer inputs are rejected; the A3 selector theorem's descent evidence hash
 * must equal the run's own p7-descent result hash.
 */
public final class Session100Integration {
    private Session100Integration() {}
    /** arrow label, producing op, closing status prefix. */
    static final String[][] ARROWS = {
        {"event (first hit of the trigger surface on I3)", "fold-trigger-reached", "FIRST_HIT["},
        {"selection (E_min native)", "fold-selection-subspace", "E_MIN_NATIVE"},
        {"mode->fold (native reset)", "fold-metric-reset", "RESET_MAP_NATIVE"},
        {"fold->capacity drop (CD1)", "cascade-capacity-ratio", "CAPACITY_RATIO"},
        {"capacity->cascade (burst)", "cascade-burst", "BURST_DERIVED"},
        {"fold->Q (P7 descent)", "p7-descent", "Q_DESCENT_UNIQUE"},
        {"Q->A3 (selector theorem)", "a3-selector-theorem", "A3_SELECTED"},
        {"A3->finite (fermionic realisation)", "p7-fermionic-realization", "FERMIONIC_REALIZATION_DERIVED"},
        {"finite->SM objects (E8 Kac, native-induced)", "e8-kac-scan", "E8_SM_NATIVE_INDUCED"},
        {"index / chirality (KK action criterion)", "fold-kk-action-criterion", "CRITERION_MET"}};
    /** Exact runtime roles,not simple class-name labels or generic success-bearing payloads. */
    private static final Class<?>[] RESULT_TYPES={S100Results.FirstHitResult.class,S100Results.SelectionSubspaceResult.class,S100Results.MetricResetResult.class,S100Results.CapacityRatioResult.class,S100Results.BurstResult.class,S100Results.DescentResult.class,S100Results.A3SelectorTheoremResult.class,S100Results.FermionicRealizationResult.class,S100Results.KacGradingResult.class,S100Results.QuoteCriterionResult.class};
    public static Map<String,Class<?>> requiredResultTypes(){Map<String,Class<?>> out=new LinkedHashMap<>();for(int i=0;i<ARROWS.length;i++)out.put(ARROWS[i][1],RESULT_TYPES[i]);return Collections.unmodifiableMap(out);}
    static void producerRoles(SST100Inputs in){for(Map.Entry<String,Class<?>> role:requiredResultTypes().entrySet()){SST100Inputs.Entry e=in.need(role.getKey());CertifiedResult r=e.result;if(r==null||!role.getKey().equals(e.op)||r.getClass()!=role.getValue()||!role.getKey().equals(r.operation())||!r.valid())throw MathFailure.invalid("SST-100 requires its actual valid typed producer for "+role.getKey());}}
    /** Actual current-parent necessity audit; does not rename or replace any historical ten-arrow obligation. */
    public static final class CurrentChain implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final String name,reason;
        public final boolean requested,typedLineage,admittedInMode,nativeClosed;
        public final List<String> producerBindings;
        private CurrentChain(String name,boolean requested,boolean lineage,boolean mode,boolean nativeClosed,String reason,List<String> bindings){this.name=name;this.requested=requested;typedLineage=lineage;admittedInMode=mode;this.nativeClosed=nativeClosed;this.reason=reason;producerBindings=Collections.unmodifiableList(new ArrayList<>(bindings));}
        public String json(){return new mathematics.topology.TypedJson().s("chain",name).z("requested",requested).z("typed_lineage_valid",typedLineage).z("admitted_in_mode",admittedInMode).z("native_closed",nativeClosed).s("reason",reason).ss("actual_producer_bindings",producerBindings).close();}
    }
    public static final class CurrentOrigin implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final String traceHash,mode,verdict;
        public final List<CurrentChain> chains;
        private CurrentOrigin(Session101CurrentFlow.Result r,List<CurrentChain> chains){traceHash=r.traceHash();mode=r.mode.name();this.chains=Collections.unmodifiableList(new ArrayList<>(chains));boolean closed=chains.size()==3;for(CurrentChain c:chains)closed&=c.nativeClosed;verdict=closed?"COMMON_ORIGIN_DERIVED_ON_CURRENT_CERTIFIED_CHAINS":"COMMON_ORIGIN_NOT_DERIVED";}
        public boolean validFor(Session101CurrentFlow.Result r){try{return r.traceValid()&&traceHash.equals(r.traceHash())&&json().equals(currentOrigin(r).json());}catch(RuntimeException invalid){return false;}}
        public String json(){List<String> rows=new ArrayList<>();for(CurrentChain c:chains)rows.add(c.json());return new mathematics.topology.TypedJson().s("schema","S101CurrentCommonOrigin-v1").s("trace_hash",traceHash).s("mode",mode).s("verdict",verdict).raw("chains","["+String.join(",",rows)+"]").i("historical_gate_denominator",10).z("historical_gate_recomputed",false).z("expanded_13_obligation_map_claimed",false).s("scope","three actual current chain necessity audits;missing typed bridges,fermionic/E8/index inputs never supplied by registration or conditional reference records;not an SM derivation").close();}
    }
    private static List<String> currentBindings(Session101CurrentFlow.Result r,String...names){List<String> b=new ArrayList<>();for(String name:names){Session101CurrentFlow.Entry e=r.entry(name);if(e!=null)b.add(name+"="+e.operation()+":"+e.outputHash);}return b;}
    public static CurrentOrigin currentOrigin(Session101CurrentFlow.Result r){
        if(r==null||!r.traceValid())throw MathFailure.invalid("actual valid current typed producer trace required");List<CurrentChain> out=new ArrayList<>();boolean fixture=r.request.fixture;SST100Result.Mode mode=SST100Result.Mode.valueOf(r.mode.name());
        Session101CurrentFlow.Entry re=r.entry("RESET"),qe=r.entry("Q"),ae=r.entry("A3"),fe=r.entry("FERMION");
        S100Results.QExtensionResult q=qe==null?null:(S100Results.QExtensionResult)qe.output();S100Results.A3SelectorTheoremResult a3=ae==null?null:(S100Results.A3SelectorTheoremResult)ae.output();S100Results.FermionicRealizationResult f=fe==null?null:(S100Results.FermionicRealizationResult)fe.output();mathematics.topology.ResetStateCertificate reset=re==null?null:(mathematics.topology.ResetStateCertificate)re.output();
        boolean requested=reset!=null&&q!=null,foldLink=requested&&qe.input()==reset;
        boolean foldPhysical=foldLink&&reset.nativeReset()&&reset.eventConstraintTransportVerified()&&q.z("physical_Q_or_A3_derived")&&Boolean.TRUE.equals(q.certificate().get("global_existence"));
        boolean foldMode=foldPhysical&&!fixture&&ok(q,mode),foldNative=foldMode&&ok(q,SST100Result.Mode.STRICT);
        out.add(new CurrentChain("fold->Q",requested,foldLink,foldMode,foldNative,!requested?"BOTH_BRANCHES_NOT_REQUESTED":!foldLink?"CURRENT_Q_PRODUCER_CONSUMES_ATLAS_NOT_CERTIFIED_POST_FOLD_TO_P7_BRIDGE":!foldPhysical?"NATIVE_RESET_OR_PHYSICAL_Q_CERTIFICATE_MISSING":"CHECKED_CURRENT_PARENTS",currentBindings(r,"RESET","ATLAS","Q")));
        boolean qaRequested=q!=null&&a3!=null,qaLink=qaRequested&&ae.input() instanceof mathematics.topology.P7AuditInputs.Descent&&((mathematics.topology.P7AuditInputs.Descent)ae.input()).q==q&&q.resultHash().equals(a3.s("q_parent_hash"));
        boolean qaProof=qaLink&&a3.z("selected_native")&&Boolean.TRUE.equals(q.certificate().get("global_existence"))&&a3.certificate().get("target_group")!=null&&a3.certificate().get("target_action")!=null&&a3.certificate().get("selector_map")!=null;
        boolean qaMode=qaProof&&!fixture&&ok(q,mode)&&ok(a3,mode),qaNative=qaMode&&ok(q,SST100Result.Mode.STRICT)&&ok(a3,SST100Result.Mode.STRICT);
        out.add(new CurrentChain("Q->A3",qaRequested,qaLink,qaMode,qaNative,!qaRequested?"P7_BRANCH_NOT_REQUESTED":!qaLink?"ACTUAL_Q_PARENT_NOT_CONSUMED":!qaProof?"A3_PREREQUISITE_FAILED:"+a3.s("first_failing_condition"):"CHECKED_CURRENT_PARENTS",currentBindings(r,"Q","A3")));
        boolean fRequested=a3!=null&&f!=null,fLink=fRequested&&f.nativeA3Parent()==a3&&a3.resultHash().equals(f.s("native_a3_parent_hash"));Object raw=f==null?null:f.certificate().get("independent_extensions");Map<?,?> extensions=raw instanceof Map?(Map<?,?>)raw:Collections.emptyMap();
        boolean fProof=fLink&&a3.z("selected_native")&&f.certificate().get("actual_native_constructor_module")!=null&&f.certificate().get("actual_native_spacetime_factor")!=null&&f.certificate().get("actual_native_operator_domain")!=null;
        for(String name:Arrays.asList("actual_chiral_module","Dirac_operator_connection_and_domain","first_order_and_KO_relations","elliptic_index_with_analytic_domain","full_anomalies_on_actual_derived_modules","native_induced_E8_objects"))fProof&="CERTIFIED_NATIVE".equals(extensions.get(name));
        boolean fMode=fProof&&!fixture&&ok(a3,mode)&&ok(f,mode),fNative=fMode&&ok(a3,SST100Result.Mode.STRICT)&&ok(f,SST100Result.Mode.STRICT);
        out.add(new CurrentChain("finite/fermion/E8/index",fRequested,fLink,fMode,fNative,!fRequested?"P7_BRANCH_NOT_REQUESTED":!fLink?"ACTUAL_A3_PARENT_NOT_CONSUMED":!fProof?"ACTUAL_NATIVE_MODULE_SPIN_DIRAC_E8_INDEX_OR_ANOMALY_CERTIFICATE_MISSING":"CHECKED_CURRENT_PARENTS",currentBindings(r,"A3","REFERENCE","FERMION")));
        return new CurrentOrigin(r,out);
    }
    /** Producers every SST-100 run must contain (arrow producers plus the selector's upstream). */
    public static List<String> requiredProducers() { List<String> o = new ArrayList<>(); for (String[] a : ARROWS) o.add(a[1]); return o; }
    static boolean comparator(DerivationProvenance p) { return p == DerivationProvenance.EXTERNAL_COMPARATOR || p.name().equals("EXTERNAL_THEOREM"); }
    /** Admission truth table only; the caller must verify the actual domain/source proof,not a supplied success flag. */
    static boolean admissibleProvenance(DerivationProvenance p, SST100Result.Mode m, boolean hypothesesVerified, boolean sourceProofAdmitted) {
        return p != null && m != null && hypothesesVerified && ((p.strictWhen(true) && (p != DerivationProvenance.SOURCE_DERIVED || sourceProofAdmitted)) || (m == SST100Result.Mode.SPLIT_ALL && p == DerivationProvenance.SOURCE_CONDITIONAL)); }
    static boolean ok(CertifiedResult r, SST100Result.Mode m) {
        // No current SST100 producer supplies an independently admitted SOURCE_DERIVED certificate.
        // Merely adding that enum value or a caller-supplied flag must not promote an existing reading/premise.
        return admissibleProvenance(r.provenance(), m, r.valid() && r.allHypothesesPass(), r.provenance() != DerivationProvenance.SOURCE_DERIVED); }
    /** The complete finite/fermionic/index chain is required,not just its endpoints. Counterfactual flags are not physical certificates. */
    static boolean commonOriginClosed(boolean[] closed) {
        if (closed == null || closed.length != ARROWS.length) throw MathFailure.invalid("common-origin requires the historical10-arrow map");
        for (int i = 5; i <= 9; i++) if (!closed[i]) return false;
        return true; }
    public static SST100Result arrows(SST100Inputs in, SST100Result.Mode mode) {
        if (!SST100Inputs.isValid(in)) throw MathFailure.invalid("SST-100 needs pipeline inputs");
        if (!in.pipelineBuilt) throw MathFailure.invalid("SST-100 rejects manually assembled inputs (T8041)");
        if (!in.sameRun()) throw MathFailure.invalid("SST-100 rejects stale-run inputs (run ids differ)");
        if (!in.hashConsistent()) throw MathFailure.invalid("SST-100 rejects hash-mismatched inputs");
        for (String p : requiredProducers()) if (!in.entries().containsKey(p)) throw MathFailure.invalid("SST-100 rejects inputs without a producing operation for " + p);
        if (mode != SST100Result.Mode.FIXTURE && in.containsFixture()) throw MathFailure.invalid("SST-100 " + mode + " rejects FIXTURE inputs (use sst100-fixture-gate)");
        producerRoles(in);
        selectorUpstream(in);
        if(!in.traceConsistent())throw MathFailure.invalid("SST-100 rejects missing,altered or unbound actual producer traces");
        List<String> a = new ArrayList<>(), ops = new ArrayList<>(), s = new ArrayList<>(); boolean[] c = new boolean[ARROWS.length], fx = new boolean[ARROWS.length];
        for (int i = 0; i < ARROWS.length; i++) { CertifiedResult r = in.result(ARROWS[i][1]); a.add(ARROWS[i][0]); ops.add(ARROWS[i][1]); fx[i] = r.provenance() == DerivationProvenance.FIXTURE;
            boolean cmp = comparator(r.provenance()); c[i] = !fx[i] && !cmp && r.valid() && r.status().startsWith(ARROWS[i][2]) && ok(r, mode);
            s.add((cmp && mode == SST100Result.Mode.STRICT ? "COMPARATOR_REJECTED_IN_STRICT " : "") + r.provenance() + " " + r.status()); }
        int closed = 0; for (boolean b : c) if (b) closed++;
        boolean origin = commonOriginClosed(c); String common = origin ? "COMMON_ORIGIN_DERIVED" : "COMMON_ORIGIN_NOT_DERIVED[fold->Q " + c[5] + ", Q->A3 " + c[6] + ", finite/fermion " + c[7] + ", E8 native-induced " + c[8] + ", index/chirality " + c[9] + "]";
        String terminal = closed == c.length ? "SM_DERIVED" : mode == SST100Result.Mode.FIXTURE ? "FIXTURE_ONLY[no verdict]" : "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]";
        String st = "SST100_" + mode + "[" + closed + "/" + c.length + " arrows closed; terminal " + terminal + "; " + common + "; AD-97 NOT YET; AD-85 pending]";
        return new SST100Result(st, mode, a, ops, s, c, fx, terminal, common, in); }
    /** The A3 selector theorem's descent candidate evidence hash must equal this run's p7-descent result hash. */
    static void selectorUpstream(SST100Inputs in) { CertifiedResult a3 = in.result("a3-selector-theorem"); java.util.List<java.util.Map<String, Object>> cs = a3.list("candidates"); String want = in.need("p7-descent").resultHash; boolean found = false;
        for (java.util.Map<String, Object> c : cs) if (String.valueOf(c.get("candidate")).startsWith("global Q descent")) { found = true; if (!want.equals(c.get("evidence_hash"))) throw MathFailure.invalid("SST-100 rejects an A3 theorem computed from a different descent result"); }
        if (!found) throw MathFailure.invalid("A3 theorem without a descent candidate"); }
    /** Gate: the certificate is admissible (valid, non-fixture mode) and a separate recomputation from the same inputs reproduces it. */
    public static boolean gate(SST100Result r) { if (!SST100Result.isValid(r) || r.mode == SST100Result.Mode.FIXTURE || r.inputs == null) return false; SST100Inputs in = r.inputs; if (!r.inputsHash.equals(in.hash())) return false; SST100Result again = arrows(in, r.mode); return again.terminal.equals(r.terminal) && Arrays.equals(again.closed, r.closed); }
}
