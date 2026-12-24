package mathematics.topology;

import java.util.*;

/** Intrinsic finite native path-groupoid carrier, explicitly not a family multiplicity or physical fermion. */
public final class IntrinsicCarrierResult extends CertifiedResult implements FrameFreeCarrierResult {
    private static final long serialVersionUID=1L;
    public IntrinsicCarrierResult(String op,DerivationProvenance p,String status,List<String> assumptions,List<String> quotes,Map<String,Object> certificate,Map<String,String> hypotheses){super(op,p,status,assumptions,quotes,certificate,hypotheses);}
    @Override public Scope carrierScope(){return Scope.INTRINSIC_FINITE_FREE_PATH_GROUPOID;}
    @Override public int fibreRank(){return i("rank");}
    @Override public List<Map<String,Object>> fibreRecords(){return this.<Map<String,Object>>list("fibres");}
    @Override public List<Map<String,Object>> transportRecords(){return this.<Map<String,Object>>list("edges");}
    @Override public List<Map<String,Object>> componentRecords(){return this.<Map<String,Object>>list("components");}
    @Override public String basisChangeLaw(){return s("basis_change_law");}
    @Override public String recordedIsomorphismProof(){return s("isomorphism_proof");}
    @Override public boolean sourceFrameAssigned(){return z("source_frame_assigned");}
    @Override public boolean selectedQ(){return z("Q_selected");}
    @Override public boolean pathIndependentTrivialisationClaimed(){return z("path_independent_trivialisation_claimed");}
    @Override public boolean physicalConnectionClaimed(){return z("physical_connection_claimed");}
    @Override public boolean physicalFamilyDerived(){return z("physical_family_derived");}
    @Override public OptionalInt physicalFamilyCount(){return OptionalInt.empty();}
    protected boolean check(){
        if(!status().startsWith("INTRINSIC_FINITE_PATH_CARRIER")||i("rank")<=0||list("fibres").isEmpty()||z("source_frame_assigned")||z("Q_selected")||z("physical_family_derived"))return false;
        if(!"NOT_DERIVED".equals(s("family_count_status"))||!has("basis_change_law")||!has("components")||!has("isomorphism_proof")||basisChangeLaw().isEmpty()||recordedIsomorphismProof().isEmpty()||pathIndependentTrivialisationClaimed()||physicalConnectionClaimed())return false;
        int defined=0,absent=0;for(Map<String,Object> e:this.<Map<String,Object>>list("edges")){if(Boolean.TRUE.equals(e.get("defined"))){if(e.get("forward")==null||e.get("reverse")==null)return false;defined++;}else{if(e.get("forward")!=null||e.get("reverse")!=null||!"POLAR_UNDEFINED_SINGULAR_NO_FALLBACK".equals(e.get("status")))return false;absent++;}}
        return defined==i("defined_edges")&&absent==i("singular_edges")&&defined+absent==i("raw_edges");
    }
}
