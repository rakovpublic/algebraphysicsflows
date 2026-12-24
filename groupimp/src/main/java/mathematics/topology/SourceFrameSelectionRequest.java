package mathematics.topology;

import java.io.Serializable;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

/** Explicit comparator metric/tensor/source axes;no eigenframe or directional saturation is inferred. */
public final class SourceFrameSelectionRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public final String region,frameProvenance;
    public final RationalMatrix metric,tensor,frame;
    public SourceFrameSelectionRequest(String region,RationalMatrix metric,RationalMatrix tensor,RationalMatrix frame,String frameProvenance) {
        this.region=DerivationIdentity.requireText(region);this.frameProvenance=DerivationIdentity.requireText(frameProvenance);
        if(metric==null || metric.rows()<1 || metric.rows()>32)throw new IllegalArgumentException("explicit metric of dimension1..32 required");
        int n=metric.rows();SpectralFlagRequest.symmetric(metric,n);SpectralFlagRequest.positive(metric);
        if(tensor!=null)SpectralFlagRequest.symmetric(tensor,n);
        if(frame!=null){
            if(frame.rows()!=n||frame.columns()!=n)throw new IllegalArgumentException("complete n by n frame required");
            if(!mathematics.linear.SymmetricTensorSelection.gOrthonormal(array(metric),array(frame)))throw new IllegalArgumentException("g-orthonormal axes required,including when tensor is absent");
        }
        this.metric=metric;this.tensor=tensor;this.frame=frame;
    }
    public boolean isValid(){try{new SourceFrameSelectionRequest(region,metric,tensor,frame,frameProvenance);return true;}catch(RuntimeException malformed){return false;}}
    public String canonical(){return region+";g="+metric+";U="+tensor+";frame="+frame+";frame_provenance="+frameProvenance;}
    public S100Results.SourceFrameSelectionResult evaluate(String op){
        if(!isValid())throw new IllegalArgumentException("valid explicit source-frame input required");
        S100Results.SourceFrameSelectionResult result=OccupancySelectionTheory.sourceFrame(op,array(metric),array(tensor),array(frame),frameProvenance+";region="+region);
        return new S100Results.SourceFrameSelectionResult(op,result.provenance(),result.status(),result.assumptions(),result.sourceQuotes(),CertifiedResult.executionCertificate(result,canonical(),region),result.hypotheses());
    }
    private static Rational[][] array(RationalMatrix m){if(m==null)return null;Rational[][] a=new Rational[m.rows()][m.columns()];for(int i=0;i<m.rows();i++)for(int j=0;j<m.columns();j++)a[i][j]=m.get(i,j);return a;}
}
