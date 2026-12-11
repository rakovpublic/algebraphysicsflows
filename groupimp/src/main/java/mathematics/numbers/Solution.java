package mathematics.numbers;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Represents a solution to an equation or system.
 * MSC2020: 12-08 (General mathematical concepts)
 */
public class Solution implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private List<VariableValue<?>> values = new ArrayList<>();
    private Map<String, Object> metadata;

    public Solution() {}
    
    public Solution(List<VariableValue<?>> values) {
        this.values = values;
    }
    
    public void add(VariableValue<?> value) {
        this.values.add(value);
    }
    
    public List<VariableValue<?>> getValues() {
        return values;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Solution{");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(values.get(i).toString());
        }
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Solution solution = (Solution) o;
        return values.equals(solution.values);
    }
    
    @Override
    public int hashCode() {
        return values.hashCode();
    }
}
