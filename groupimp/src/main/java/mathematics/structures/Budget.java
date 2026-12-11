package mathematics.structures;

import java.io.Serializable;

/**
 * Budget class for limiting computational resources (simulated).
 */
public class Budget implements Serializable {
    static final long serialVersionUID = 1L;
    
    private int stepsRemaining;
    public static final int STEPS_DEFAULT = 1000;

    public Budget() {
        this(STEPS_DEFAULT);
    }

    public Budget(int steps) {
        this.stepsRemaining = steps;
    }

    public int step() {
        if (stepsRemaining <= 0) {
            throw new RuntimeException("Budget exhausted");
        }
        return stepsRemaining--;
    }

    public boolean isExceeded() {
        return stepsRemaining <= 0;
    }

    public void add(int n) {
        stepsRemaining += n;
    }
}
