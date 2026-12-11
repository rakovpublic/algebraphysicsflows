package mathematics.structures;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/**
 * Functor specialized for file-based or functional categories.
 */
public class FileFunctor implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final FiniteCategory source;
    private final FiniteCategory target;
    private final BigInteger label = BigInteger.ONE;

    public FileFunctor(FiniteCategory source, FiniteCategory target) {
        if (source == null || target == null) {
            throw new IllegalArgumentException("Source and target categories cannot be null");
        }
        
        this.source = source;
        this.target = target;
    }

    public BigInteger getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return "FileFunctor{" +
                "source=" + source +
                ", target=" + target +
                ", label=" + label +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FileFunctor that = (FileFunctor) o;
        return Objects.equals(source, that.source) &&
                Objects.equals(target, that.target);
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, target);
    }
}
