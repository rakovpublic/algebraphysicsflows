package mathematics.core;

import java.util.List;

/**
 * Holds Smith normal form decomposition results.
 */
public class Decomposition {
    
    private IntegerMatrix snf;
    private List<Integer> invariantFactors;

    public Decomposition(IntegerMatrix snf, List<Integer> invariantFactors) {
        this.snf = (snf != null ? snf : null);
        this.invariantFactors = (invariantFactors != null ? invariantFactors : new java.util.ArrayList<>());
    }

    public Decomposition(IntegerMatrix snf) {
        this.snf = (snf != null ? snf : null);
        this.invariantFactors = new java.util.ArrayList<>();
    }

    public Decomposition() {
        this.snf = null;
        this.invariantFactors = new java.util.ArrayList<>();
    }

    public IntegerMatrix getSnf() {
        return snf;
    }

    public void setSnf(IntegerMatrix snf) {
        this.snf = (snf != null ? snf : null);
    }

    public List<Integer> getInvariantFactors() {
        return (invariantFactors != null ? invariantFactors : new java.util.ArrayList<>());
    }

    public void setInvariantFactors(List<Integer> invariantFactors) {
        this.invariantFactors = (invariantFactors != null ? invariantFactors : new java.util.ArrayList<>());
    }

    @Override
    public String toString() {
        return "Decomposition{snf=" + snf + ", invariantFactors=" + invariantFactors + "}";
    }
}
