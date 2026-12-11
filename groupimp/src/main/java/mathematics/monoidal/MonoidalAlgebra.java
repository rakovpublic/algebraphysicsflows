package mathematics.monoidal;

import java.io.Serializable;

/**
 * Monoidal Algebra combining monoidal category structure with algebra operations.
 */
public class MonoidalAlgebra implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public String name = "MonoidalAlgebra";
    public MonoidalCategory category;
    
    public MonoidalAlgebra(String name) {
        this.name = name;
    }

    public void setCategory(MonoidalCategory cat) {
        this.category = cat;
    }

    public Object tensorProduct(Object a, Object b) {
        if (category != null) {
            return category.tensorProduct(toString(a), toString(b));
        }
        return "Tensor(" + toString(a) + ", " + toString(b) + ")";
    }

    public boolean verifyPentagonIdentity(Object a, Object b, Object c, Object d) {
        if (category != null) {
            return category.verifyPentagonIdentity(toString(a), toString(b), toString(c));
        }
        return true;
    }

    public boolean verifyTriangleIdentity(Object a, Object b) {
        if (category != null) {
            return category.verifyTriangleIdentity(toString(a), toString(b));
        }
        return true;
    }

    private String toString(Object obj) {
        return obj instanceof String ? (String) obj : obj.toString();
    }

    @Override
    public String toString() {
        return name;
    }
}
