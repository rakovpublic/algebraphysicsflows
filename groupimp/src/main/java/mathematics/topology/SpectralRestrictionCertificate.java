package mathematics.topology;

import java.io.Serializable;
import java.util.Objects;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

/** Exact AD-93-conditional compression/eigenline certificate in a rational complement basis. */
public final class SpectralRestrictionCertificate implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Status { CONDITIONAL_ON_AD93, SELECTED_LINE_NOT_EIGENLINE, POST_TENSOR_NOT_RESTRICTION }
    public final SpectralRestrictionRequest input;
    public final DerivationIdentity identity;
    public final Status status;
    public final RationalMatrix complementBasis,restrictedMetric,restrictedTensor,restrictedEndomorphism;
    public final Rational eigenvalueCandidate;
    public final RationalVector eigenResidual;
    public final boolean eigenline,invariantComplement;
    public final Boolean postMatchesRestriction;
    public final String hypotheses="Positive spatial metric; self-adjoint M=g^-1U; explicit nonzero line; next space is its g-orthogonal complement; next tensor equals compression. Physical adoption remains CONDITIONAL_ON[AD-93].";
    private SpectralRestrictionCertificate(String operation,SpectralRestrictionRequest r){this(operation,r,true);}
    private SpectralRestrictionCertificate(String operation,SpectralRestrictionRequest r,boolean bindExecution){
        input=r;RationalMatrix g=r.spatial.metric,u=r.spatial.tensor,m=g.inverse().multiply(u);
        RationalVector gv=g.multiply(r.line);Rational[][] row=new Rational[1][gv.dimension()];for(int i=0;i<gv.dimension();i++)row[0][i]=gv.get(i);
        complementBasis=SpectralFlag.columns(new RationalMatrix(row).nullspace(),gv.dimension());
        restrictedMetric=complementBasis.transpose().multiply(g).multiply(complementBasis);
        restrictedTensor=complementBasis.transpose().multiply(u).multiply(complementBasis);
        restrictedEndomorphism=restrictedMetric.inverse().multiply(restrictedTensor);
        eigenvalueCandidate=r.line.dot(u.multiply(r.line)).divide(r.line.dot(gv));
        eigenResidual=m.multiply(r.line).add(r.line.scale(eigenvalueCandidate.negate()));
        boolean zero=true;for(int i=0;i<eigenResidual.dimension();i++)zero&=eigenResidual.get(i).signum()==0;eigenline=zero;
        invariantComplement=m.multiply(complementBasis).equals(complementBasis.multiply(restrictedEndomorphism));
        if(eigenline!=invariantComplement)throw new IllegalStateException("self-adjoint complement theorem verification failed");
        postMatchesRestriction=r.proposedPostTensor==null?null:r.proposedPostTensor.equals(restrictedTensor);
        status=!eigenline?Status.SELECTED_LINE_NOT_EIGENLINE:Boolean.FALSE.equals(postMatchesRestriction)?Status.POST_TENSOR_NOT_RESTRICTION:Status.CONDITIONAL_ON_AD93;
        identity=bindExecution?new DerivationIdentity(operation,r.canonical(),payload(),r.spatial.region,DerivationProvenance.CONDITIONAL):null;
    }
    public static SpectralRestrictionCertificate compute(String op,SpectralRestrictionRequest r){if(r==null||!r.isValid())throw new IllegalArgumentException("valid restriction request required");return new SpectralRestrictionCertificate(op,r);}
    public boolean nativeRestriction(){return false;}
    public String certificatePayload(){return payload();}
    private String payload(){return status+";C="+complementBasis+";g'="+restrictedMetric+";U'="+restrictedTensor+";M'="+restrictedEndomorphism+";residual="+eigenResidual+";post="+postMatchesRestriction;}
    public boolean isValid(){try{if(input==null||!input.isValid()||identity==null||!identity.validFor(identity.operationId,input.canonical(),payload(),input.spatial.region,DerivationProvenance.CONDITIONAL))return false;SpectralRestrictionCertificate expected=new SpectralRestrictionCertificate(identity.operationId,input,false);return payload().equals(expected.payload())&&eigenline==expected.eigenline&&invariantComplement==expected.invariantComplement&&Objects.equals(eigenvalueCandidate,expected.eigenvalueCandidate);}catch(RuntimeException malformed){return false;}}
}
