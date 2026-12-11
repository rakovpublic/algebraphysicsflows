package algebra;

import java.io.Serializable;
import java.util.Objects;

/**
 * Decorator for algebra items.
 */
public class AlgebraItemDecorator implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final Object wrapped;
    private final String description;

    public AlgebraItemDecorator(Object wrapped) {
        this.wrapped = wrapped != null ? wrapped : new Object();
        this.description = "Decorated item";
    }

    @Override
    public String toString() {
        return "AlgebraItemDecorator{" +
                "wrapped=" + wrapped +
                ", description=\"" + description + "\"}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AlgebraItemDecorator)) return false;
        return Objects.equals(wrapped, ((AlgebraItemDecorator) o).wrapped);
    }

    @Override
    public int hashCode() {
        return Objects.hash(wrapped);
    }
}
