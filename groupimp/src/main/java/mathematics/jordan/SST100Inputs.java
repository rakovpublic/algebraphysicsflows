package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.topology.CertifiedResult;
import mathematics.topology.DerivationProvenance;
import mathematics.topology.LocalCarrierAtlas;
import mathematics.topology.TypedJson;
import java.io.Serializable;
import java.util.*;

/** Actual same-orchestration-run outputs. Legacy domain certificates do not acquire a fictitious per-call identity. */
public final class SST100Inputs implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class Entry implements Serializable {
        private static final long serialVersionUID=1L;
        public final String runId,op,inputHash,resultHash,status;
        public final List<String> upstream;
        public final DerivationProvenance provenance;
        public final CertifiedResult result;
        Entry(String runId,String op,String inputHash,CertifiedResult r,List<String> upstream){this(runId,op,inputHash,r,upstream,r.resultHash(),r.status(),r.provenance());}
        private Entry(String runId,String op,String inputHash,CertifiedResult r,List<String> upstream,String hash,String status,DerivationProvenance p){this.runId=runId;this.op=op;this.inputHash=inputHash;this.result=r;this.resultHash=hash;this.status=status;this.provenance=p;this.upstream=Collections.unmodifiableList(new ArrayList<>(upstream));}
        public boolean hashConsistent(){return result!=null&&resultHash.equals(result.resultHash())&&status.equals(result.status())&&provenance==result.provenance();}
    }
    /** Retains the actual typed atlas as well as certificates;no toString-only non-certificate hash. */
    public static final class Trace implements Serializable {
        private static final long serialVersionUID=1L;
        public final String runId,op,inputHash,outputHash;
        public final RationalVector input;
        public final Object output;
        public final List<String> upstream;
        Trace(String runId,String op,RationalVector input,Object output,List<String> upstream){this.runId=runId;this.op=op;this.input=input;this.output=Session100TypedGraph.checkOutput(op,output);this.inputHash=CertifiedResult.sha256(input.toString());this.outputHash=digest(output);this.upstream=Collections.unmodifiableList(new ArrayList<>(upstream));}
        static String digest(Object output){
            if(output instanceof CertifiedResult)return((CertifiedResult)output).resultHash();
            if(output instanceof LocalCarrierAtlas){LocalCarrierAtlas a=(LocalCarrierAtlas)output;return CertifiedResult.sha256(new TypedJson().s("id",a.id).ii("complexes",a.complexes).i("total_complexes",a.totalComplexes).s("provenance",a.provenance).close());}
            throw MathFailure.invalid("pipeline output needs an explicit typed canonicalizer");
        }
        public boolean valid(){try{
            Session100TypedGraph.checkOutput(op,output);
            if(runId==null||input==null||!inputHash.equals(CertifiedResult.sha256(input.toString()))||!outputHash.equals(digest(output)))return false;
            if(output instanceof CertifiedResult){CertifiedResult r=(CertifiedResult)output;return op.equals(r.operation())&&r.valid();}
            return output instanceof LocalCarrierAtlas&&((LocalCarrierAtlas)output).isValid();
        }catch(RuntimeException bad){return false;}}
    }
    public final String runId;
    public final boolean pipelineBuilt;
    private final Map<String,Entry> entries;
    private final Map<String,Trace> trace;
    SST100Inputs(String runId,Map<String,Entry> entries,boolean pipelineBuilt){this(runId,entries,pipelineBuilt,Collections.emptyMap());}
    SST100Inputs(String runId,Map<String,Entry> entries,boolean pipelineBuilt,Map<String,Trace> trace){this.runId=runId;this.entries=Collections.unmodifiableMap(new LinkedHashMap<>(entries));this.pipelineBuilt=pipelineBuilt;this.trace=Collections.unmodifiableMap(new LinkedHashMap<>(trace));}
    public Map<String,Trace> trace(){return trace;}
    /** Every prerequisite must reference the actual preceding output;every certificate must match its trace. */
    public boolean traceConsistent(){try{
        if(!pipelineBuilt||trace==null||trace.isEmpty()||!sameRun()||!hashConsistent())return false;
        Map<String,String> seen=new LinkedHashMap<>();Set<String> certificates=new HashSet<>();
        for(Map.Entry<String,Trace> item:trace.entrySet()){
            Trace t=item.getValue();if(t==null||!item.getKey().equals(t.op)||!runId.equals(t.runId)||!t.valid())return false;
            List<String> expected=new ArrayList<>();for(String p:Session100TypedGraph.node(t.op).prerequisites){String h=seen.get(p);if(h==null)return false;expected.add(p+"="+h);}
            if(!expected.equals(t.upstream))return false;
            if(t.output instanceof CertifiedResult){Entry e=entries.get(t.op);if(e==null||e.result!=t.output||!e.inputHash.equals(t.inputHash)||!e.resultHash.equals(t.outputHash)||!e.upstream.equals(t.upstream)||!e.op.equals(t.op))return false;certificates.add(t.op);}
            seen.put(t.op,t.outputHash);
        }
        return certificates.equals(entries.keySet());
    }catch(RuntimeException bad){return false;}}
    /** Deliberately untrusted test assembly;never accepted by a production gate. */
    public static SST100Inputs manual(String runId,Map<String,CertifiedResult> results){Map<String,Entry> m=new LinkedHashMap<>();for(Map.Entry<String,CertifiedResult> e:results.entrySet())m.put(e.getKey(),new Entry(runId,e.getKey(),"MANUAL",e.getValue(),Collections.emptyList()));return new SST100Inputs(runId,m,false);}
    public SST100Inputs withStaleEntry(String op){Map<String,Entry> m=new LinkedHashMap<>(entries);Entry e=need(op);m.put(op,new Entry("STALE-"+e.runId,e.op,e.inputHash,e.result,e.upstream));return new SST100Inputs(runId,m,pipelineBuilt,trace);}
    public SST100Inputs withSwappedResult(String op,CertifiedResult other){Map<String,Entry> m=new LinkedHashMap<>(entries);Entry e=need(op);m.put(op,new Entry(e.runId,e.op,e.inputHash,other,e.upstream,e.resultHash,e.status,e.provenance));return new SST100Inputs(runId,m,pipelineBuilt,trace);}
    public SST100Inputs without(String op){Map<String,Entry> m=new LinkedHashMap<>(entries);need(op);m.remove(op);return new SST100Inputs(runId,m,pipelineBuilt,trace);}
    public Entry need(String op){Entry e=entries.get(op);if(e==null)throw MathFailure.invalid("SST-100 input missing: "+op);return e;}
    public CertifiedResult result(String op){return need(op).result;}
    public Map<String,Entry> entries(){return entries;}
    public boolean hashConsistent(){for(Entry e:entries.values())if(!e.hashConsistent())return false;return true;}
    public boolean sameRun(){for(Entry e:entries.values())if(!e.runId.equals(runId))return false;return true;}
    public boolean isComparator(String op){DerivationProvenance p=need(op).provenance;return p==DerivationProvenance.EXTERNAL_COMPARATOR||p==DerivationProvenance.EXTERNAL_THEOREM;}
    public boolean containsFixture(){for(Entry e:entries.values())if(e.provenance==DerivationProvenance.FIXTURE)return true;return false;}
    public static boolean isValid(SST100Inputs x){return x!=null&&!x.entries.isEmpty()&&x.runId!=null;}
    public String hash(){StringBuilder b=new StringBuilder(runId);for(Entry e:entries.values())b.append('|').append(e.op).append(':').append(e.inputHash).append(':').append(e.resultHash).append(':').append(e.upstream);if(trace!=null)for(Trace t:trace.values())b.append("|trace:").append(t.op).append(':').append(t.inputHash).append(':').append(t.outputHash).append(':').append(t.upstream);return CertifiedResult.sha256(b.toString());}
}
