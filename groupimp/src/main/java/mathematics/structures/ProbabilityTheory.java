package mathematics.structures;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

/**
 * Probability theory with exact arithmetic using BigDecimal.
 */
public class ProbabilityTheory implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private final List<BigDecimal> probabilities = Collections.emptyList();
    private final List<String> labels = Collections.emptyList();

    public ProbabilityTheory() {}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProbabilityTheory)) return false;
        return Objects.equals(probabilities, ((ProbabilityTheory) o).probabilities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(probabilities);
    }

    @Override
    public String toString() {
        return "ProbabilityTheory{" + probabilities + "}";
    }
}