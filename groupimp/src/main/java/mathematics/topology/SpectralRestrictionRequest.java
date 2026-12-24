package mathematics.topology;

import java.io.Serializable;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

/** Explicit line and optional freshly recomputed post-tensor; no physical U-RESTRICT premise is adopted. */
public final class SpectralRestrictionRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public final SpectralFlagRequest spatial;
    public final RationalVector line;
    public final RationalMatrix proposedPostTensor;
    public SpectralRestrictionRequest(SpectralFlagRequest spatial,RationalVector line,RationalMatrix proposedPostTensor){
        if(spatial==null||!spatial.isValid()||spatial.metric==null||spatial.tensor==null||spatial.dimension<2||line==null||line.dimension()!=spatial.dimension)throw new IllegalArgumentException("complete spatial data of dimension>=2 and matching line required");
        if(line.dot(spatial.metric.multiply(line)).signum()<=0)throw new IllegalArgumentException("nonzero line required");
        if(proposedPostTensor!=null)SpectralFlagRequest.symmetric(proposedPostTensor,spatial.dimension-1);
        this.spatial=spatial;this.line=line;this.proposedPostTensor=proposedPostTensor;
    }
    public boolean isValid(){try{new SpectralRestrictionRequest(spatial,line,proposedPostTensor);return true;}catch(RuntimeException e){return false;}}
    public String canonical(){return spatial.canonical()+";line="+line+";freshPost="+proposedPostTensor;}
}
