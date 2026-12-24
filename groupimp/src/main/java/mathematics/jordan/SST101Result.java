package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.LocalCarrierAtlas;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;
import java.io.Serializable;
import java.util.*;

/** Current registered-flow trace,not a replacement physical theorem or a relabelled S100 verdict.
 * Coverage is the actually executed supported S100 prerequisite subgraph. Native S101 extensions
 * not supplied as parents are NOT certified by this result. Historical denominator remains ten.
 */
public final class SST101Result extends TypedDerivationResult {
    private static final long serialVersionUID=1L;
    public static final class Arrow implements Serializable {
        private static final long serialVersionUID=1L;
        public final SST100Inputs.Trace producer;
        public final String consumerOperation,rule;
        public final List<String> declaredConsumers,sourceQuotes,assumptions;
        public final DerivationProvenance provenance;
        public final boolean hypothesesSatisfied;
        private Arrow(SST100Inputs.Trace producer,String consumer,List<String> consumers){
            this.producer=producer;this.consumerOperation=consumer;this.rule=Session100TypedGraph.node(producer.op).rule;
            this.declaredConsumers=Collections.unmodifiableList(new ArrayList<>(consumers));
            if(producer.output instanceof CertifiedResult){CertifiedResult r=(CertifiedResult)producer.output;provenance=r.provenance();hypothesesSatisfied=r.allHypothesesPass();sourceQuotes=r.sourceQuotes();assumptions=r.assumptions();}
            else{provenance=DerivationProvenance.DECLARED;hypothesesSatisfied=false;sourceQuotes=Collections.emptyList();assumptions=Collections.singletonList("Atlas data origin: "+((LocalCarrierAtlas)producer.output).provenance+";not a source-proof admission");}
        }
        String json(){TypedJson j=new TypedJson().s("producer_operation","CCDRFinitePath."+producer.op).s("consumer_operation",consumerOperation).s("runtime_type",producer.output.getClass().getName()).s("orchestration_run_id",producer.runId).s("input_sha256",producer.inputHash).s("output_sha256",producer.outputHash).ss("prerequisite_output_hashes",producer.upstream).ss("declared_consumers",declaredConsumers).s("rule",rule).s("provenance",provenance.name()).z("hypotheses_satisfied",hypothesesSatisfied).ss("assumptions",assumptions).ss("source_quotes",sourceQuotes);
            if(producer.output instanceof CertifiedResult){CertifiedResult r=(CertifiedResult)producer.output;j.s("producer_status",r.status()).raw("producer_certificate",r.json());}
            else{LocalCarrierAtlas a=(LocalCarrierAtlas)producer.output;j.s("atlas_id",a.id).ii("atlas_complexes",a.complexes).i("atlas_total_complexes",a.totalComplexes).s("atlas_reported_origin",a.provenance);}
            return j.close();}
    }
    public final SST100Inputs inputs;
    public final SST100Result.Mode mode;
    public final String runId,inputsHash;
    public final List<Arrow> arrows;
    public final List<String> missingHistoricalProducers;
    /** Separate,additive historical computation;never a new S101 physical acceptance flag. */
    public final SST100Result historical;
    private SST101Result(String operation,SST100Inputs inputs,SST100Result.Mode mode,List<Arrow> arrows,List<String> missing,SST100Result historical){
        super(operation,DerivationProvenance.DECLARED,"SST101_FLOW_TRACE_"+mode,Collections.singletonList("Supported registered prerequisite trace only;validity is not native physical closure;legacy domain results have no per-call execution identity"),Collections.emptyList());
        this.inputs=inputs;this.mode=mode;this.runId=inputs.runId;this.inputsHash=inputs.hash();this.arrows=Collections.unmodifiableList(new ArrayList<>(arrows));this.missingHistoricalProducers=Collections.unmodifiableList(new ArrayList<>(missing));this.historical=historical;
    }
    public static String operation(SST100Result.Mode mode){if(mode==null)throw MathFailure.invalid("SST101 mode absent");switch(mode){case STRICT:return "sst101-trace-strict";case SPLIT_ALL:return "sst101-trace-split-all";case FIXTURE:return "sst101-trace-fixture";default:throw MathFailure.invalid("unknown SST101 mode");}}
    public static SST101Result compute(SST100Inputs inputs,SST100Result.Mode mode){
        String op=operation(mode);if(!SST100Inputs.isValid(inputs)||!inputs.traceConsistent())throw MathFailure.invalid("SST101 requires actual typed same-run producer traces");
        if(mode!=SST100Result.Mode.FIXTURE&&inputs.containsFixture())throw MathFailure.invalid("fixture inputs require the separate fixture trace");
        List<Arrow> arrows=new ArrayList<>();for(SST100Inputs.Trace t:inputs.trace().values()){
            List<String> consumers=new ArrayList<>();for(String candidate:inputs.trace().keySet())if(Session100TypedGraph.node(candidate).prerequisites.contains(t.op))consumers.add("CCDRFinitePath."+candidate);
            // The trace operation actually consumes every retained result;other edges are declared prerequisites,not a claim about hidden recomputations in legacy builders.
            consumers.add("CCDRFinitePath."+op);arrows.add(new Arrow(t,"CCDRFinitePath."+op,consumers));
        }
        List<String> missing=new ArrayList<>();for(String p:Session100Integration.requiredProducers())if(!inputs.entries().containsKey(p))missing.add(p);
        SST100Result historical=missing.isEmpty()?Session100Integration.arrows(inputs,mode):null;
        return new SST101Result(op,inputs,mode,arrows,missing,historical);
    }
    public static boolean isValid(SST101Result r){return r!=null&&r.valid();}
    @Override public boolean valid(){try{return baseValid()&&inputs!=null&&mode!=null&&operation().equals(operation(mode))&&runId.equals(inputs.runId)&&inputsHash.equals(inputs.hash())&&json().equals(compute(inputs,mode).json());}catch(RuntimeException bad){return false;}}
    @Override protected void body(TypedJson j){List<String> rows=new ArrayList<>();for(Arrow a:arrows)rows.add(a.json());j.s("scope","EXECUTED_SUPPORTED_S100_PREREQUISITE_SUBGRAPH").s("run_id_scope","orchestration run;not a legacy per-call identity").s("run_id",runId).s("inputs_hash",inputsHash).s("mode",mode.name()).i("historical_denominator",10).ss("missing_historical_producers",missingHistoricalProducers).raw("arrows","["+String.join(",",rows)+"]").raw("historical_result",historical==null?"null":historical.json()).s("native_s101_physics","NOT_CERTIFIED_BY_FLOW_TRACE").z("expanded_13_obligation_map_claimed",false);}
}
