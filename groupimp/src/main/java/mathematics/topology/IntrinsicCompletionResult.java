package mathematics.topology;
import java.util.*;
/** Finite S103 completion. Construction recomputes the owner payload from actual parents;
 * the immutable expected payload is private,not a caller supplied attestation. Not physical closure. */
public final class IntrinsicCompletionResult extends CertifiedResult {
 private static final long serialVersionUID=1L;
 private final String expectedPayload;
 public static final class Request implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final IntrinsicSymmetryResult.Request source;public final IntrinsicSymmetryResult symmetry;
  public Request(IntrinsicSymmetryResult.Request s,IntrinsicSymmetryResult p){source=s;symmetry=p;}
  public boolean valid(){return source!=null&&source.valid()&&source.atlas.full()&&symmetry!=null&&symmetry.valid()&&source.carrier.resultHash().equals(symmetry.s("parent_hash"));}
 }
 private IntrinsicCompletionResult(String op,Map<String,Object> c,String expected){super(op,DerivationProvenance.NATIVE,"FINITE_INTRINSIC_COMPLETION_PHYSICAL_SOURCE_BOUNDARY",Collections.emptyList(),Collections.emptyList(),immutableCertificate(c),CertifiedResult.h().nc("physical source functor").map());expectedPayload=expected;}
 public static IntrinsicCompletionResult compute(String op,Request q){
  Map<String,Object> data=mathematics.jordan.LocalCarrierDescentTheory.intrinsicCompletionData(q);
  IntrinsicCompletionResult p=new IntrinsicCompletionResult(op,data,null);String expected=p.json();
  return new IntrinsicCompletionResult(op,CertifiedResult.executionCertificate(p,q.source.carrier.resultHash()+":"+q.symmetry.resultHash(),"S103 continuation finite completion;explicit exact algebraic Spin lifts;no physical functor"),expected);
 }
 /** A rehashed semantic mutation remains invalid: its privately bound native payload is unchanged. */
 public IntrinsicCompletionResult withCertificate(Map<String,Object> c){Map<String,Object> data=new LinkedHashMap<>(c);data.remove("execution");IntrinsicCompletionResult p=new IntrinsicCompletionResult(operation(),data,expectedPayload);return new IntrinsicCompletionResult(operation(),CertifiedResult.executionCertificate(p,s("carrier_parent_hash")+":"+s("symmetry_parent_hash"),"S103 continuation mutation control"),expectedPayload);}
 @SuppressWarnings("unchecked") public Map<String,Object> obj(String key){Object x=certificate().get(key);if(!(x instanceof Map))throw mathematics.core.MathFailure.invalid("expected object: "+key);return(Map<String,Object>)x;}
 protected boolean check(){return expectedPayload!=null&&expectedPayload.equals(jsonWithoutCertificateField("execution"))&&executionValid()&&has("carrier_parent_hash")&&has("symmetry_parent_hash")&&i("occurrence_count")==list("occurrences").size()&&!list("module_classes").isEmpty()&&!list("spin_lifts").isEmpty()&&!z("physical_gauge_derived")&&i("native_arrows_closed")==0&&i("historical_denominator")==10&&z("all_edge_module_squares")&&z("all_fock_covariance_squares");}
}
