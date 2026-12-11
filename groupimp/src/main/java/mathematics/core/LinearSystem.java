package mathematics.core;

import java.io.Serializable;
import java.util.List;
import mathematics.linear.IntegerMatrix;
import mathematics.linear.IntegerVector;

/**
 * Linear system representation with coefficient matrices, variables, and constants.
 */
public class LinearSystem implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String identifier;
    private List<IntegerMatrix> coefficientMatrices;
    private List<IntegerVector> variables;
    private IntegerVector constants;
    
    public LinearSystem() {
        this.identifier = "";
        this.coefficientMatrices = null;
        this.variables = null;
        this.constants = null;
    }
    
    public LinearSystem(String id, List<IntegerMatrix> matrices, List<IntegerVector> vars, IntegerVector constVec) {
        this();
        this.identifier = (id != null && !id.isEmpty()) ? id : "";
        this.coefficientMatrices = (matrices != null) ? matrices : new java.util.ArrayList<>();
        this.variables = (vars != null) ? vars : new java.util.ArrayList<>();
        this.constants = constVec;
    }
    
    public LinearSystem(String id, IntegerMatrix matrix, IntegerVector vars, IntegerVector consts) {
        this(id, java.util.List.of(matrix), java.util.List.of(vars), consts);
    }
    
    public String getIdentifier() {
        return identifier;
    }
    
    public void setIdentifier(String identifier) {
        this.identifier = (identifier != null) ? identifier : "";
    }
    
    public List<IntegerMatrix> getCoefficientMatrices() {
        return coefficientMatrices;
    }
    
    public void setCoefficientMatrices(List<IntegerMatrix> coefficientMatrices) {
        this.coefficientMatrices = (coefficientMatrices != null) ? coefficientMatrices : new java.util.ArrayList<>();
    }
    
    public List<IntegerVector> getVariables() {
        return variables;
    }
    
    public void setVariables(List<IntegerVector> variables) {
        this.variables = (variables != null) ? variables : new java.util.ArrayList<>();
    }
    
    public IntegerVector getConstants() {
        return constants;
    }
    
    public void setConstants(IntegerVector constants) {
        this.constants = constants;
    }
    
    public int getNumMatrices() {
        return coefficientMatrices != null ? coefficientMatrices.size() : 0;
    }
    
    public int getNumVariables() {
        return variables != null ? variables.size() : 0;
    }
    
    @Override
    public String toString() {
        return "LinearSystem{" +
                "identifier='" + identifier + '\'' +
                ", coefficientMatrices=" + coefficientMatrices +
                ", variables=" + variables +
                ", constants=" + constants +
                '}';
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LinearSystem that = (LinearSystem) o;
        return identifier != null ? identifier.equals(that.identifier) : that.identifier == null && 
               java.util.Objects.equals(coefficientMatrices, that.coefficientMatrices) &&
               java.util.Objects.equals(variables, that.variables) &&
               java.util.Objects.equals(constants, that.constants);
    }
    
    @Override
    public int hashCode() {
        int result = identifier != null ? identifier.hashCode() : 0;
        result = 31 * result + (coefficientMatrices != null ? coefficientMatrices.hashCode() : 0);
        result = 31 * result + (variables != null ? variables.hashCode() : 0);
        result = 31 * result + (constants != null ? constants.hashCode() : 0);
        return result;
    }
}
