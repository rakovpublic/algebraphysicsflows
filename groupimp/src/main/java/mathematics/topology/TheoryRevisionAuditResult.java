package mathematics.topology;
import java.util.*;

/** Source-preserving S103 revised candidate. Source identities are provenance, not proof authentication. */
public final class TheoryRevisionAuditResult extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final class Request implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final String documentHash,paragraphHash,originalStatement;
        public final int parityAtZero,parityAtPi;
        public Request(String doc,String paragraph,String original,int p0,int pPi){
            if(doc==null||!doc.matches("[a-f0-9]{64}")||paragraph==null||!paragraph.matches("[a-f0-9]{64}")||original==null||original.isEmpty()||Math.abs(p0)!=1||Math.abs(pPi)!=1)throw mathematics.core.MathFailure.invalid("source identities and both orbifold parity signs required");
            documentHash=doc;paragraphHash=paragraph;originalStatement=original;parityAtZero=p0;parityAtPi=pPi;
        }
        public boolean valid(){return documentHash!=null&&originalStatement!=null;}
        public String canonical(){return documentHash+":"+paragraphHash+":"+originalStatement+":"+parityAtZero+":"+parityAtPi;}
    }
    public TheoryRevisionAuditResult(Map<String,Object> c){super("LocalCarrierAtlas.s103-source-mechanism-audit",DerivationProvenance.CONDITIONAL,"S103_REVISED_CANDIDATE_NOT_PHYSICAL_ADOPTION",Arrays.asList("orbifold zero-mode result: flat massless bulk, trivial compatible bundle, periodic cover and explicitly supplied boundary parities; not source-derived"),Collections.emptyList(),immutableCertificate(c),CertifiedResult.h().put("finite group enumerated",true).nc("physical continuum and parity selection").map());}
    @Override protected boolean check(){return executionValid()&&i("V4_order")==4&&!z("displayed_final_inclusion_possible")&&!z("physical_family_count_derived")&&!z("original_retroactively_modified")&&has("original_statement")&&has("source_document_sha256");}
}
