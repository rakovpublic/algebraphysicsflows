package algebra;

import java.io.Serializable;
import mathematics.AbstractAlgebra;

public class ConcreteAlgebra extends AbstractAlgebra implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String name;
    
    public ConcreteAlgebra() {
        this.name = null;
    }
    
    public ConcreteAlgebra(String name) {
        super(name);
        this.name = name;
    }
    
    @Override
    public String getName() {
        return (name != null ? name : getClass().getSimpleName());
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public AlgebraItem buildAlgebraItem(Object item) {
        return new AlgebraItem(item);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ConcreteAlgebra)) return false;
        ConcreteAlgebra other = (ConcreteAlgebra) obj;
        return name != null ? name.equals(other.name) : other.name == null;
    }
    
    @Override
    public int hashCode() {
        return name != null ? name.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "ConcreteAlgebra{" +
                "name='" + name + '\'' +
                '}';
    }
}
