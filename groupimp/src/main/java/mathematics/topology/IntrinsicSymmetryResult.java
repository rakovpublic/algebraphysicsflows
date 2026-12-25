package mathematics.topology;

import java.util.*;

/** S103 finite path-image mathematics, not a physical gauge certificate. */
public final class IntrinsicSymmetryResult extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final class Request implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final LocalCarrierAtlas atlas;
        public final IntrinsicCarrierResult carrier;
        public Request(LocalCarrierAtlas a,IntrinsicCarrierResult c){atlas=a;carrier=c;}
        public boolean valid(){return atlas!=null&&carrier!=null&&carrier.valid()&&carrier.provenance()==DerivationProvenance.NATIVE&&carrier.executionValid()&&atlas.id.equals(carrier.s("atlas"))&&!carrier.selectedQ();}
    }
    public IntrinsicSymmetryResult(String op,Map<String,Object> c,Map<String,String> h){
        super(op,DerivationProvenance.NATIVE,"FINITE_INTRINSIC_SYMMETRY_NOT_PHYSICAL_GAUGE",Collections.emptyList(),Collections.emptyList(),immutableCertificate(c),h);
    }
    @Override protected boolean check(){
        return !z("physical_gauge_derived")&&!z("Q_selected")&&i("native_arrows_closed")==0&&i("historical_native_arrow_denominator")==10
            &&has("parent_hash")&&!list("components").isEmpty()&&i("ambient_stabilizer_nullity")>=0&&executionValid();
    }
}
