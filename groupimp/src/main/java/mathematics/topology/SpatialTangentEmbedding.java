package mathematics.topology;

import mathematics.numbers.Rational;
import mathematics.linear.SymmetricTensorSelection;
import java.io.Serializable;
import java.util.*;

/** The declared affine leaf t -> x+I t over R. Injectivity is proved,not a coordinate-block convention. */
public final class SpatialTangentEmbedding implements Serializable {
    private static final long serialVersionUID=1L;
    public final String region,leafAddress;
    private final String domainCanonical,fibreAddress;
    private final Rational[] point;
    private final Rational[][] inclusion;
    public SpatialTangentEmbedding(String region,String leafAddress,ResetMapDefinition domain,Rational[] point,Rational[][] inclusion){
        this.region=DerivationIdentity.requireText(region);this.leafAddress=DerivationIdentity.requireText(leafAddress);domainCanonical=Objects.requireNonNull(domain).domainCanonical();fibreAddress=domain.fibreAddress;
        if(point==null||point.length!=domain.domainDimension()||inclusion==null||inclusion.length!=point.length||inclusion[0]==null||inclusion[0].length<1||inclusion[0].length>point.length)throw new IllegalArgumentException("full point and explicit tangent injection required");
        int k=inclusion[0].length;for(Rational x:point)Objects.requireNonNull(x);for(Rational[] row:inclusion){if(row==null||row.length!=k)throw new IllegalArgumentException("rectangular inclusion");for(Rational x:row)Objects.requireNonNull(x);}
        if(SymmetricTensorSelection.rank(inclusion)!=k)throw new IllegalArgumentException("spatial inclusion must be injective");this.point=point.clone();this.inclusion=SymmetricTensorSelection.copy(inclusion);
    }
    public boolean compatible(String region,ResetMapDefinition map){return this.region.equals(region)&&domainCanonical.equals(map.domainCanonical())&&fibreAddress.equals(map.fibreAddress);}
    public Rational[] point(){return point.clone();}public Rational[][] inclusion(){return SymmetricTensorSelection.copy(inclusion);}
    public int dimension(){return inclusion[0].length;}
    public String canonical(){return "DECLARED_AFFINE_LEAF;"+ResetMapDefinition.text(region)+ResetMapDefinition.text(leafAddress)+ResetMapDefinition.text(domainCanonical)+ResetMapDefinition.text(fibreAddress)+Arrays.toString(point)+Arrays.deepToString(inclusion);}
}
