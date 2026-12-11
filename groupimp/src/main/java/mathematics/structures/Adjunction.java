package mathematics.structures;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/** Adjunction between two categories. */
public class Adjunction implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Functor leftAdjointFunctor;
    private Functor rightAdjointFunctor;
    private NaturalTransformation unit;
    private NaturalTransformation counit;
    private Category sourceCategoryC;
    private Category targetCategoryD;
    
    public Adjunction() {}
    
    @Override
    public String toString() { return "Adjunction{}"; }
}
