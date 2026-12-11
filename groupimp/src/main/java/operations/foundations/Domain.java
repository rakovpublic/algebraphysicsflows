package operations.foundations;

import mathematics.core.Field;
import mathematics.core.ObjectHolder;

/**
 * Domain for flat operations.
 */
public class Domain implements ObjectHolder {
    private Field field;
    
    public Domain(Field field) {
        this.field = field;
    }
    
    @Override
    public String getIdentifier() {
        return "Domain";
    }
    
    // Stub methods for now
    protected Field getField() {
        return null;
    }
}
