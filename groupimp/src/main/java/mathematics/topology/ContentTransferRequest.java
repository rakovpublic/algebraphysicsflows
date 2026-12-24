package mathematics.topology;
import java.io.Serializable;
import mathematics.numbers.Rational;

/** Explicit ratio equation, declared equation with exact point values, or scoped absence. */
public final class ContentTransferRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public final String region,equationId;
    public final Rational before,after;
    public ContentTransferRequest(String region,String equationId,Rational before,Rational after){
        this.region=DerivationIdentity.requireText(region);this.equationId=equationId;this.before=before;this.after=after;
        if((before==null)!=(after==null)||equationId==null&&before!=null)throw new IllegalArgumentException("paired point values require an explicit ratio equation");
        if(equationId!=null)DerivationIdentity.requireText(equationId);
        if(before!=null&&(before.signum()<0||after.signum()<0||after.compareTo(before)>0))throw new IllegalArgumentException("declared loss model requires 0<=after<=before");
    }
    public boolean isValid(){try{new ContentTransferRequest(region,equationId,before,after);return true;}catch(RuntimeException e){return false;}}
    public String canonical(){return region+";equation="+equationId+";form="+(equationId==null?"ABSENT":"S_PLUS=(1-F)*S_MINUS")+";quantity=DECLARED_CONTENT_NOT_MATTER_OR_WEYL;before="+before+";after="+after;}
}
