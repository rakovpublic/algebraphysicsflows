package mathematics.structures;

import java.io.Serializable;

/**
 * CustomResultFlatOperation class.
 */
public class CustomResultFlatOperation implements Serializable {
    private final String message;
    private int count;

    public CustomResultFlatOperation(String message) {
        this.message = message;
        this.count = 0;
    }

    @Override
    public String toString() {
        return "CustomResultFlatOperation{" +
                ", message=\"" + message + "\"" +
                ", count=" + count + "}";
    }
}
