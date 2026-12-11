package mathematics.structures;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/** Natural transformation between two functors. */
public class NaturalTransformation implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Functor sourceFunctor;
    private Functor targetFunctor;
    private Category sourceCategory;
    private Category targetCategory;
    private Map<String, Object> components = new HashMap<>();
    
    public NaturalTransformation() {}
    
    @Override
    public String toString() {
        return "NaturalTransformation{source=" + this.sourceFunctor + ", target=" + this.targetFunctor + "}";
    }
}
