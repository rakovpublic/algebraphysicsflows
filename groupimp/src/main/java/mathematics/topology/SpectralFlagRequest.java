package mathematics.topology;

import java.io.Serializable;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

/** Explicit exact spatial metric/tensor data; declarations are not source-provenance certificates. */
public final class SpectralFlagRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public final String region;
    public final int dimension,cut;
    public final RationalMatrix metric,tensor;
    public SpectralFlagRequest(String region,int dimension,RationalMatrix metric,RationalMatrix tensor,int cut) {
        this.region=DerivationIdentity.requireText(region);this.dimension=dimension;this.cut=cut;this.metric=metric;this.tensor=tensor;
        if(dimension<1||dimension>32||cut<0||cut>dimension)throw new IllegalArgumentException("spatial dimension1..32 and cut0..n required");
        if(metric!=null){symmetric(metric,dimension);positive(metric);}
        if(tensor!=null)symmetric(tensor,dimension);
    }
    public SpectralFlagRequest(String region,RationalMatrix metric,RationalMatrix tensor,int cut) {
        this(region,metric!=null?metric.rows():tensor!=null?tensor.rows():0,metric,tensor,cut);
    }
    static void symmetric(RationalMatrix a,int n) {
        if(a.rows()!=n||a.columns()!=n||!a.equals(a.transpose()))throw new IllegalArgumentException("matching symmetric spatial matrix required");
    }
    static void positive(RationalMatrix g) {
        // Sylvester criterion, using the existing exact matrix determinant implementation.
        for(int k=1;k<=g.rows();k++) {
            Rational[][] a=new Rational[k][k];for(int i=0;i<k;i++)for(int j=0;j<k;j++)a[i][j]=g.get(i,j);
            if(new RationalMatrix(a).determinant().signum()<=0)throw new IllegalArgumentException("positive definite spatial metric required");
        }
    }
    public boolean isValid(){try{new SpectralFlagRequest(region,dimension,metric,tensor,cut);return true;}catch(RuntimeException e){return false;}}
    public String canonical(){return region+";n="+dimension+";g="+metric+";U="+tensor+";cut="+cut;}
}
