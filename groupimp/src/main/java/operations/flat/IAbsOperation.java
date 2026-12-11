package operations.flat;

import java.io.Serializable;

/** Abstract operation base interface */
public interface IAbsOperation extends Serializable {
    public static final long serialVersionUID = 1L;
    
    /** Get the operation name */
    String getOperationName();
}
