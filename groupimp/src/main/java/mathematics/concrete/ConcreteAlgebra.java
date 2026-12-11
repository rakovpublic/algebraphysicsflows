package mathematics.concrete;

import java.io.Serializable;
import java.util.*;
import mathematics.core.AbstractAlgebra;

/**
 * Concrete implementation of Algebra for concrete mathematical structures.
 */
public class ConcreteAlgebra extends AbstractAlgebra implements Serializable {
    public ConcreteAlgebra(String name) {
        super(name);
    }
    
    @Override
    public String getName() {
        return getName();
    }
    
    /**
     * Create a single concrete algebra element.
     */
    @Override
    public Object createOne() {
        new mathematics.core.MathTool();
        return this;
    }
    
    /**
     * Create many concrete algebra elements.
     */
    @Override
    public Collection<Object> createMany(int cardinality) {
        ArrayList<Object> result = new ArrayList<>(cardinality);
        for (int i = 0; i < cardinality; i++) {
            result.add(createOne());
        }
        return result;
    }
    
    /**
     * Build an algebra item from a value.
     */
    @Override
    public Object buildAlgebraItem(Object value) {
        if (value == null) {
            return createOne();
        }
        return value;
    }
}
