package mathematics.topology;
import java.io.Serializable;
import java.util.*;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

/** One declared local product-box candidate; every supplied transition/reset/transfer is an actual certificate. */
public final class CascadeStepRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Geometry { DECLARED_ORTHOGONAL_CONSTANT_PRODUCT, NONPRODUCT_OR_WARPED }
    public final String region,eventId;
    public final int ordinal,axis;
    public final Geometry geometry;
    public final EventQueuePolicy policy;
    public final TransitionState transition;
    public final ResetStateCertificate reset;
    public final ContentTransferCertificate transfer;
    public final Rational chiBefore;
    private final Rational[] extents;
    private final List<String> tieSet;
    public CascadeStepRequest(String region,String eventId,int ordinal,int axis,Geometry geometry,EventQueuePolicy policy,TransitionState transition,ResetStateCertificate reset,ContentTransferCertificate transfer,Rational chiBefore,Rational[] extents,List<String> tieSet){
        this.region=DerivationIdentity.requireText(region);this.eventId=DerivationIdentity.requireText(eventId);this.ordinal=ordinal;this.axis=axis;this.geometry=Objects.requireNonNull(geometry);this.policy=policy;this.transition=transition;this.reset=reset;this.transfer=transfer;this.chiBefore=Objects.requireNonNull(chiBefore);
        if(ordinal<0||extents==null||extents.length<2||extents.length>12||axis<0||axis>=extents.length||chiBefore.signum()<0)throw new IllegalArgumentException("valid local event address, exact trigger and positive box dimensions required");
        this.extents=extents.clone();for(Rational l:this.extents)if(l==null||l.signum()<=0)throw new IllegalArgumentException("positive extents required");
        if(policy!=null&&(!policy.isValid()||!policy.region.equals(region)))throw new IllegalArgumentException("queue policy region mismatch");
        if(transition!=null&&(!transition.isValid()||!transition.identity.region.equals(region)||transition.request.parameter.signum()<0))throw new IllegalArgumentException("valid forward local transition in this region required");
        if(reset!=null&&(!reset.isValid()||!reset.identity.region.equals(region)))throw new IllegalArgumentException("reset producer region mismatch");
        if(transfer!=null&&(!transfer.isValid()||!transfer.input.region.equals(region)))throw new IllegalArgumentException("transfer producer region mismatch");
        if(transition!=null&&transition.postState!=null&&reset!=null&&reset.input.preState!=null&&!transition.postState.equals(reset.input.preState))throw new IllegalArgumentException("actual transition post/reset pre mismatch");
        if(transition!=null&&reset!=null&&reset.input.constraints!=null){
            ResetStateRequest.ConstraintModule c=reset.input.constraints;Rational[][] a=new Rational[c.preGenerators.rows()][c.preGenerators.columns()];
            for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)a[i][j]=c.preGenerators.get(i,j);
            Rational[] b=new Rational[c.preConstants.dimension()];for(int i=0;i<b.length;i++)b[i]=c.preConstants.get(i);
            if(!Arrays.deepEquals(a,transition.request.constraints())||!Arrays.equals(b,transition.request.constants()))throw new IllegalArgumentException("local transition/reset constraint representation mismatch");
        }
        if(tieSet==null||tieSet.isEmpty()||!tieSet.contains(eventId)||new HashSet<>(tieSet).size()!=tieSet.size())throw new IllegalArgumentException("explicit tie set containing this unique event required");
        for(String id:tieSet)DerivationIdentity.requireText(id);this.tieSet=Collections.unmodifiableList(new ArrayList<>(tieSet));
    }
    public Rational[] extents(){return extents.clone();}
    public List<String> tieSet(){return tieSet;}
    public boolean isValid(){try{new CascadeStepRequest(region,eventId,ordinal,axis,geometry,policy,transition,reset,transfer,chiBefore,extents,tieSet);return true;}catch(RuntimeException e){return false;}}
    public String canonical(){return region+";event="+eventId+";ordinal="+ordinal+";axis="+axis+";geometry="+geometry+";policy="+(policy==null?"ABSENT":policy.definitionHash)+";transition="+(transition==null?"ABSENT":transition.identity.outputHash)+";reset="+(reset==null?"ABSENT":reset.identity.outputHash)+";transfer="+(transfer==null?"ABSENT":transfer.identity.outputHash)+";chi="+chiBefore+";L="+Arrays.toString(extents)+";ties="+tieSet;}
}
