package mathematics.numbers;

import java.io.Serializable;
import java.util.*;

/**
 * Number theory operations (MSC2020: 11-XX).
 */
public class NumberTheoryOperations implements Serializable {
    public static final long serialVersionUID = 1L;
    
    /** Diophantine equations solver */
    @SuppressWarnings("unchecked")
    public static class DiophantineEquations<T extends Serializable> implements Serializable {
        public static final long serialVersionUID = 1L;
        
        private Map<String, Object> parameters = new HashMap<>();
        private Set<Solution<T>> solutions = new HashSet<>();
        
        public static class Solution<T extends Serializable> implements Serializable {
            public static final long serialVersionUID = 1L;
            
            private List<VariableValue<T>> values = new ArrayList<>();
            
            public void add(VariableValue<T> v) {
                values.add(v);
            }
            
            public List<VariableValue<T>> getValues() {
                return Collections.unmodifiableList(values);
            }
            
            public boolean isEmpty() {
                return values.isEmpty();
            }
            
            public int size() {
                return values.size();
            }
            
            @Override
            public String toString() {
                return "Solution[" + size() + "] " + values;
            }
        }
        
        private static class VariableValue<T extends Serializable> implements Serializable {
            public static final long serialVersionUID = 1L;
            
            private final T value;
            
            public VariableValue(T value) {
                this.value = value;
            }
            
            @Override
            public String toString() {
                return "VariableValue{" + value + "}";
            }
        }
        
        public void setParameters(Map<String, Object> params) {
            this.parameters = params;
        }
        
        public Map<String, Object> getParameters() {
            return parameters;
        }
        
        public Set<Solution<T>> getSolutions() {
            return Collections.unmodifiableSet(solutions);
        }
        
        @Override
        public String toString() {
            return "DiophantineEquations{" + parameters + "}";
        }
    }
    
    /** Prime number operations */
    public static class PrimeOperations implements Serializable {
        public static final long serialVersionUID = 1L;
        
        public static boolean isPrime(int n) {
            if (n < 2) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
            }
            return true;
        }
    }
}
