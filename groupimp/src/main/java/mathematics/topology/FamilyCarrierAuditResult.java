package mathematics.topology;

import java.util.*;

/** Distinguishes ordered histories, label sets, linear spans, extension groups and an actual family carrier. */
public final class FamilyCarrierAuditResult extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public FamilyCarrierAuditResult(String op,DerivationProvenance p,String status,List<String> assumptions,List<String> quotes,Map<String,Object> certificate,Map<String,String> hypotheses){super(op,p,status,assumptions,quotes,certificate,hypotheses);}
    protected boolean check(){return status().startsWith("FRAME_FAMILY_AUDIT")&&list("frames").size()==2&&has("extension_h")&&has("extension_lc")&&has("clifford_generators")&&!z("extension_dimension_used_as_family_count")&&!z("history_count_used_as_family_count")&&!z("physical_common_family_derived")&&s("family_count_status").equals("NOT_DERIVED")&&has("shared_labels")&&has("same_linear_span");}
}
