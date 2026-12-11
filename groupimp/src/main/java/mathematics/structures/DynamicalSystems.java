package mathematics.structures;

import java.io.Serializable;
import java.util.*;

/**
 * Dynamical systems (MSC2020: 37-XX).
 */
public class DynamicalSystems implements Serializable {
    public static final long serialVersionUID = 1L;
    
    /** Discrete dynamical system */
    public static class DiscreteDynamicalSystem<X extends Serializable> implements Serializable {
        public static final long serialVersionUID = 1L;
        
        private String name;
        private List<State<X>> initialStates;
        
        @Override
        public String toString() {
            return "DiscreteDynamicalSystem{" + name + "}";
        }
    }
    
    /** Continuous dynamical system */
    public static class ContinuousDynamicalSystem<X extends Serializable> implements Serializable {
        public static final long serialVersionUID = 1L;
        
        private String name;
        private List<State<X>> initialStates;
        
        @Override
        public String toString() {
            return "ContinuousDynamicalSystem{" + name + "}";
        }
    }
    
    /** State representation */
    public static class State<X extends Serializable> implements Serializable {
        public static final long serialVersionUID = 1L;
        
        private X value;
        private double time;
        
        public State(X value, double time) {
            this.value = value;
            this.time = time;
        }
    }
}
