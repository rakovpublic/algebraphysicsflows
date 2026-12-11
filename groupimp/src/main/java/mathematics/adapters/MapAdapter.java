package mathematics.adapters;

import java.io.Serializable;
import java.util.Map;

/**
 * Map adapter for wrapping/delegating to map operations.
 */
public class MapAdapter implements Serializable {
    
    public static final long serialVersionUID = 1L;
    
    private Map<?, ?> delegate;

    public MapAdapter(Map<?, ?> delegate) {
        this.delegate = delegate;
    }

    public <K, V> V get(K key) {
        if (delegate instanceof java.util.Map) {
            return ((java.util.Map<K, V>) delegate).get(key);
        }
        return null;
    }
}
