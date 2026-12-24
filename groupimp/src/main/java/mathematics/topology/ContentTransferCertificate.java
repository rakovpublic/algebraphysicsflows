package mathematics.topology;
import java.io.Serializable;
import java.util.Objects;
import mathematics.numbers.Rational;

/** A transfer symbol/value is never supplied by a fitted endpoint or unrelated conservation law. */
public final class ContentTransferCertificate implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Status { TRANSFER_LAW_ABSENT, SYMBOLIC_RATIO_EQUATION, TRANSFER_RATIO_UNDEFINED, DECLARED_LOSS_RATIO }
    public final ContentTransferRequest input;
    public final DerivationIdentity identity;
    public final Status status;
    public final String fractionSymbol;
    public final Rational fraction;
    private static Status status(ContentTransferRequest x){return x.equationId==null?Status.TRANSFER_LAW_ABSENT:x.before==null?Status.SYMBOLIC_RATIO_EQUATION:x.before.signum()==0?Status.TRANSFER_RATIO_UNDEFINED:Status.DECLARED_LOSS_RATIO;}
    private ContentTransferCertificate(String operation,ContentTransferRequest input){
        if(input==null||!input.isValid())throw new IllegalArgumentException("valid explicit content equation or scoped absence required");this.input=input;
        status=status(input);fractionSymbol=input.equationId==null?null:"f{"+input.equationId+"}";
        fraction=status==Status.DECLARED_LOSS_RATIO?Rational.ONE.subtract(input.after.divide(input.before)):null;
        identity=new DerivationIdentity(operation,input.canonical(),certificatePayload(),input.region,DerivationProvenance.EXTERNAL_COMPARATOR);
    }
    public static ContentTransferCertificate compute(String op,ContentTransferRequest r){return new ContentTransferCertificate(op,r);}
    public boolean nativeTransfer(){return false;}
    public String certificatePayload(){return status+";symbol="+fractionSymbol+";f="+fraction;}
    public boolean isValid(){return input!=null&&input.isValid()&&status==status(input)&&Objects.equals(fractionSymbol,input.equationId==null?null:"f{"+input.equationId+"}")&&identity.validFor(identity.operationId,input.canonical(),certificatePayload(),input.region,DerivationProvenance.EXTERNAL_COMPARATOR)&&(status==Status.DECLARED_LOSS_RATIO?fraction!=null&&fraction.equals(Rational.ONE.subtract(input.after.divide(input.before))):fraction==null);}
}
