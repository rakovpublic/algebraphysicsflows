package mathematics.derived;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Morphism Representation for Derived Categories (MSC 18G05).
 */
public class MorphismRepresentation implements Serializable {

    private static final long serialVersionUID = 1L;
    
    protected String name = "DerivedCategoryMorphism";
    protected Object sourceObject;
    protected Object targetObject;
    protected Object representativeChainMap;
    protected Object preImageQuasiIso;
    protected Set<String> zigzagFactors = new HashSet<>();
    protected boolean isQuasiIsomorphism = false;
    
    public MorphismRepresentation() {
        this(null, null);
    }
    
    public MorphismRepresentation(String name) {
        if (name != null) {
            this.name = name;
        }
    }
    
    public MorphismRepresentation(Object sourceObject, Object targetObject) {
        this.sourceObject = sourceObject;
        this.targetObject = targetObject;
    }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Object getSourceObject() { return sourceObject; }
    public void setSourceObject(Object sourceObject) { this.sourceObject = sourceObject; }
    public Object getTargetObject() { return targetObject; }
    public void setTargetObject(Object targetObject) { this.targetObject = targetObject; }
    public Object getRepresentativeChainMap() { return representativeChainMap; }
    public void setRepresentativeChainMap(Object cm) { this.representativeChainMap = cm; }
    public Object getPreImageQuasiIso() { return preImageQuasiIso; }
    public void setPreImageQuasiIso(Object qi) { this.preImageQuasiIso = qi; }
    public Set<String> getZigzagFactors() { return zigzagFactors; }
    public void addZigzagFactor(String factorId) { this.zigzagFactors.add(factorId); }
    public boolean isQuasiIsomorphism() { return isQuasiIsomorphism; }
    public void setIsQuasiIsomorphism(boolean flag) { this.isQuasiIsomorphism = flag; }

    @Override
    public String toString() {
        if (targetObject == null) {
            return "MorphismRepresentation{name='" + name + "', source=" + 
                   sourceObject + "}";
        }
        return "MorphismRepresentation{" +
                "name='" + name + '\'' +
                ", source=" + sourceObject +
                " ��' target=" + targetObject +
                ", quasiIso=" + isQuasiIsomorphism +
                '}';
    }

}
