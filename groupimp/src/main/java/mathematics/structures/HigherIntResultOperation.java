package mathematics.structures;

import java.io.Serializable;

/**
 * HigherIntResultOperation class.
 */
public class HigherIntResultOperation implements Serializable {
    private final String message;
    private int count;

    public HigherIntResultOperation(String message) {
        this.message = message;
        this.count = 0;
    }

    @Override
    public String toString() {
        return "HigherIntResultOperation{" +
                ", message=\"" + message + "\"" +
                ", count=" + count + "}";
    }
}
