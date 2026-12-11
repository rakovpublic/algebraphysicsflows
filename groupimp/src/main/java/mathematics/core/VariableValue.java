package mathematics.core;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * Variable value wrapper for symbolic computation.
 */
public class VariableValue {
    
    private static final long serialVersionUID = 1L;
    private String name;
    private Object value;
    private String valueType;
    private Map<String, Object> metadata = new HashMap<>();
    
    public VariableValue(String name) {
        this.name = name;
        this.value = null;
        this.valueType = "null";
    }
    
    public VariableValue(String name, Object value) {
        this.name = name;
        this.value = value;
        if (value != null) {
            this.valueType = value.getClass().getName();
        } else {
            this.valueType = "null";
        }
    }
    
    public String getName() {
        return name;
    }
    
    public Object getValue() {
        return value;
    }
    
    public String getValueType() {
        return valueType;
    }
    
    /**
     * Check if the value is null.
     */
    public boolean isNull() {
        return value == null;
    }
    
    /**
     * Add metadata to this variable value.
     */
    public void addMetadata(String key, Object obj) {
        if (key != null && obj != null) {
            metadata.put(key, obj);
        }
    }
    
    public <T> T getMetadata(String key) {
        Object result = metadata.get(key);
        return (result != null) ? (T) result : null;
    }
    
}
