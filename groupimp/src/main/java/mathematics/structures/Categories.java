package mathematics.structures;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Container for category collections and type constructors.
 */
public class Categories implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final List<BigInteger> typeParameters;
    private final List<String> names;

    public Categories(List<BigInteger> typeParameters, List<String> names) {
        this.typeParameters = typeParameters != null ? new ArrayList<>(typeParameters) : Collections.emptyList();
        this.names = names != null ? new ArrayList<>(names) : Collections.emptyList();
    }

    public Categories(BigInteger... typeParameters) {
        this.typeParameters = java.util.Arrays.asList(typeParameters);
        this.names = Collections.emptyList();
    }

    public List<BigInteger> getTypeParameters() {
        return Collections.unmodifiableList(new ArrayList<>(typeParameters));
    }

    public List<String> getNames() {
        return Collections.unmodifiableList(names);
    }

    @Override
    public String toString() {
        return "Categories{" +
                "typeParameters=" + typeParameters +
                ", names=" + names +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categories categories = (Categories) o;
        return Objects.equals(typeParameters, categories.typeParameters) &&
                Objects.equals(names, categories.names);
    }

    @Override
    public int hashCode() {
        return Objects.hash(typeParameters, names);
    }
}
