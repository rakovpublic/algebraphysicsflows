package mathematics.topology;

import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Explicit mathematical reset model or missing-native-map witness; never accepts a bare metric projection as native. */
public final class ResetDifferentialInput implements Serializable {
    private static final long serialVersionUID = 1L;
    public enum Kind { NATIVE_MAP_ABSENT, DECLARED_LINEAR_MAP, ABSOLUTE_VALUE, SQUARE, DECLARED_POLYNOMIAL_MAP }
    public final Kind kind;
    public final String region;
    public final Rational point;
    private final Rational[][] jacobian, spatialInclusion;
    public final ResetMapDefinition mapDefinition;
    public final SpatialTangentEmbedding spatialLeaf;

    private ResetDifferentialInput(String region,ResetMapDefinition map,SpatialTangentEmbedding leaf){
        this.kind=Kind.DECLARED_POLYNOMIAL_MAP;this.region=DerivationIdentity.requireText(region);this.point=null;
        mapDefinition=Objects.requireNonNull(map);spatialLeaf=Objects.requireNonNull(leaf);
        if(!leaf.compatible(region,map))throw new IllegalArgumentException("spatial leaf must bind this region and addressed domain");
        jacobian=null;spatialInclusion=null;
    }
    public static ResetDifferentialInput polynomial(String region,ResetMapDefinition map,SpatialTangentEmbedding leaf){return new ResetDifferentialInput(region,map,leaf);}

    private ResetDifferentialInput(Kind kind,String region,Rational[][] j,Rational[][] inclusion,Rational point) {
        this.kind=Objects.requireNonNull(kind); this.region=DerivationIdentity.requireText(region); this.point=point;
        mapDefinition=null;spatialLeaf=null;
        if(kind==Kind.DECLARED_LINEAR_MAP) {
            rectangular(j); rectangular(inclusion);
            if(j[0].length!=inclusion.length || inclusion[0].length>inclusion.length || SymmetricTensorSelection.rank(inclusion)!=inclusion[0].length) throw new IllegalArgumentException("explicit spatial inclusion must be injective and dimensionally compatible");
            if(point!=null) throw new IllegalArgumentException("linear reset needs no scalar point");
            jacobian=SymmetricTensorSelection.copy(j);spatialInclusion=SymmetricTensorSelection.copy(inclusion);
        } else {
            if(j!=null || inclusion!=null || ((kind==Kind.NATIVE_MAP_ABSENT)!=(point==null))) throw new IllegalArgumentException("invalid absent/nonlinear reset schema");
            jacobian=null;spatialInclusion=null;
        }
    }
    private static void rectangular(Rational[][] a) {
        if(a==null || a.length<1 || a.length>12 || a[0]==null || a[0].length<1 || a[0].length>12) throw new IllegalArgumentException("matrix dimensions 1..12");
        int n=a[0].length;
        for(Rational[] row:a) { if(row==null || row.length!=n) throw new IllegalArgumentException("rectangular exact matrix required"); for(Rational q:row) Objects.requireNonNull(q); }
    }
    public static ResetDifferentialInput linear(String region,Rational[][] j,Rational[][] inclusion) { return new ResetDifferentialInput(Kind.DECLARED_LINEAR_MAP,region,j,inclusion,null); }
    public static ResetDifferentialInput absent(String region) { return new ResetDifferentialInput(Kind.NATIVE_MAP_ABSENT,region,null,null,null); }
    public static ResetDifferentialInput absoluteValue(String region,Rational x) { return new ResetDifferentialInput(Kind.ABSOLUTE_VALUE,region,null,null,Objects.requireNonNull(x)); }
    public static ResetDifferentialInput square(String region,Rational x) { return new ResetDifferentialInput(Kind.SQUARE,region,null,null,Objects.requireNonNull(x)); }
    public Rational[][] jacobian() { return kind==Kind.DECLARED_POLYNOMIAL_MAP?mapDefinition.jacobian(spatialLeaf.point()):jacobian==null?null:SymmetricTensorSelection.copy(jacobian); }
    public Rational[][] spatialInclusion() { return kind==Kind.DECLARED_POLYNOMIAL_MAP?spatialLeaf.inclusion():spatialInclusion==null?null:SymmetricTensorSelection.copy(spatialInclusion); }
    public boolean isValid() { try {
        if(kind==Kind.DECLARED_POLYNOMIAL_MAP){
            if(mapDefinition==null||spatialLeaf==null||point!=null||jacobian!=null||spatialInclusion!=null||!spatialLeaf.compatible(region,mapDefinition))return false;
            ResetMapDefinition m=new ResetMapDefinition(mapDefinition.domain(),mapDefinition.codomain(),mapDefinition.outputs(),mapDefinition.fibreAddress,mapDefinition.locality,mapDefinition.orientation,mapDefinition.constraintDeclarations());
            new SpatialTangentEmbedding(region,spatialLeaf.leafAddress,m,spatialLeaf.point(),spatialLeaf.inclusion());return true;
        }
        if(mapDefinition!=null||spatialLeaf!=null)return false;
        new ResetDifferentialInput(kind,region,jacobian,spatialInclusion,point);return true;
    }catch(RuntimeException e){return false;} }
    public String canonical() { if(kind==Kind.DECLARED_POLYNOMIAL_MAP)return kind+"\n"+region+"\n"+mapDefinition.canonical()+"\n"+spatialLeaf.canonical();return kind+"\n"+region+"\n"+Arrays.deepToString(jacobian)+"\n"+Arrays.deepToString(spatialInclusion)+"\n"+point; }
}
