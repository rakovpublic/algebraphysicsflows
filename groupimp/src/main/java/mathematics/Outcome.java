package mathematics;

import java.io.Serializable;

/**
 * Outcome class.
 */
public class Outcome implements Serializable {
    private final Object result;
    private final boolean success;
    private final String errorMessage;

    public Outcome(Object result, boolean success, String errorMessage) {
        this.result = result;
        this.success = success;
        this.errorMessage = errorMessage;
    }

    @Override
    public String toString() {
        return "Outcome{" +
                "result=" + result +
                ", success=" + success +
                ", errorMessage=\"" + errorMessage + "\"}";
    }
}
