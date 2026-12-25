package mathematics.topology;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.Rational;

/** Arbitrary-prevalue capacity identity from an ACTUAL declared transfer parent.
 * A conditional capacity ratio is supplied, not derived by using KK as missing physics.
 */
public final class CapacityBoundaryCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;public static final String OP="CascadeHistory.capacity-boundary";
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;public final ContentTransferCertificate transfer;public final Rational chiMinus,phi;
        public Request(ContentTransferCertificate t,Rational chiMinus,Rational phi){ObservableIdentifiabilityCertificate.vector(new Rational[]{chiMinus,phi});if(t==null||!t.isValid()||!"CascadeHistory.content-transfer".equals(t.identity.operationId)||t.fraction==null||chiMinus.signum()<0||phi.signum()<=0||phi.compareTo(Rational.ONE)>=0)throw new IllegalArgumentException("actual numeric transfer,chi>=0,0<phi<1 required");transfer=t;this.chiMinus=chiMinus;this.phi=phi;}
        public boolean isValid(){try{new Request(transfer,chiMinus,phi);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return transfer.identity.runId+";"+transfer.identity.outputHash+";"+transfer.input.canonical()+";chi-="+chiMinus+";phi="+phi;}
    }
    private final Request request;
    private CapacityBoundaryCertificate(Request r,Map<String,Object>d){super(OP,DerivationProvenance.CONDITIONAL,"CAPACITY_STATE_NOT_EVENT",Arrays.asList("Declared content transfer","Capacity ratio C_plus/C_minus=1-phi supplied conditionally;not derived KK or reset"),Collections.singletonList("AD-225 conditional only;AD-226 equality is not firing"),immutableCertificate(d),h().nc("native reset capacity and transfer laws").map());request=r;}
    public static CapacityBoundaryCertificate compute(Request r){if(r==null||!r.isValid())throw new IllegalArgumentException("valid actual transfer parent required");CapacityBoundaryCertificate p=new CapacityBoundaryCertificate(r,data(r));return new CapacityBoundaryCertificate(r,executionCertificate(p,r.canonical(),r.transfer.input.region));}
    protected boolean check(){try{return request.isValid()&&executionValid()&&request.canonical().equals(((Map<?,?>)certificate().get("execution")).get("input_canonical"))&&jsonWithoutCertificateField("execution").equals(new CapacityBoundaryCertificate(request,data(request)).json());}catch(RuntimeException e){return false;}}
    private static Map<String,Object> data(Request r){Rational chiPlus=r.chiMinus.multiply(Rational.ONE.subtract(r.transfer.fraction)).divide(Rational.ONE.subtract(r.phi));return c().put("region",r.transfer.input.region).put("chi_minus",r.chiMinus).put("phi",r.phi).put("f",r.transfer.fraction).put("chi_plus",chiPlus).put("threshold_position",chiPlus.compareTo(Rational.ONE)<0?"BELOW":chiPlus.equals(Rational.ONE)?"BOUNDARY":"ABOVE").put("at_f_equals_phi",r.transfer.fraction.equals(r.phi)).put("f_phi_trichotomy_applicable",r.chiMinus.equals(Rational.ONE)).put("equality_fires_native_event",false).put("ordering_policy_adopted",false).put("simultaneous_collapse_adopted",false).put("serialization_required",true).put("native_event",false).put("native_transfer",false).put("native_kk_derived",false).put("parent_operation",r.transfer.identity.operationId).put("parent_run",r.transfer.identity.runId).put("parent_hash",r.transfer.identity.outputHash).put("parent_input",r.transfer.input.canonical()).map();}
}
