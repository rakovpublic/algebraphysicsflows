package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.jordan.LocalCarrierDescentTheory;
import java.io.Serializable;
import java.util.Arrays;

/** Addresses existing finite native P7 data only; no arbitrary external matrix problem.
 * A declared generator bijection defines a conditional common free-group presentation,
 * not a native identification of disconnected components or a chosen connection. */
public final class P7IntertwinerRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Matching { NATIVE_SELF, DECLARED_BIJECTION, NOT_SUPPLIED }
    public final LocalCarrierAtlas atlas;
    public final int sourceComplex,sourceComponent,targetComplex,targetComponent;
    public final Matching matching;
    private final int[] targetGenerator;
    public P7IntertwinerRequest(LocalCarrierAtlas atlas,int sourceComplex,int sourceComponent,int targetComplex,int targetComponent,Matching matching,int[] targetGenerator){
        this.atlas=atlas;this.sourceComplex=sourceComplex;this.sourceComponent=sourceComponent;this.targetComplex=targetComplex;this.targetComponent=targetComponent;this.matching=matching;this.targetGenerator=targetGenerator==null?null:targetGenerator.clone();
        if(!isValid())throw MathFailure.invalid("addressed native P7 query and explicit matching mode required");
    }
    public int[] targetGenerators(){return targetGenerator==null?null:targetGenerator.clone();}
    public boolean isValid(){
        if(atlas==null||!atlas.isValid()||atlas.id.trim().isEmpty()||matching==null||sourceComponent<0||targetComponent<0||!contains(sourceComplex)||!contains(targetComplex))return false;
        if(matching==Matching.NATIVE_SELF)return sourceComplex==targetComplex&&sourceComponent==targetComponent&&targetGenerator==null;
        if(matching==Matching.NOT_SUPPLIED)return targetGenerator==null;
        if(targetGenerator==null||targetGenerator.length>10000)return false;
        boolean[] seen=new boolean[targetGenerator.length];for(int j:targetGenerator){if(j<0||j>=seen.length||seen[j])return false;seen[j]=true;}return true;
    }
    private boolean contains(int ci){for(int x:atlas.complexes)if(x==ci)return true;return false;}
    public String canonical(){return "P7IntertwinerRequest-v1\n"+LocalCarrierDescentTheory.atlasCanonical(atlas)+"\n"+sourceComplex+":"+sourceComponent+"->"+targetComplex+":"+targetComponent+"\n"+matching+"\n"+Arrays.toString(targetGenerator);}
}
