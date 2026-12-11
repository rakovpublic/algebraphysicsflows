package operations.flat;

import java.io.Serializable;

/**
 * Interface for transfer operations.
 */
public interface ITransferOperation<K extends Serializable> extends Serializable {
    public static final long serialVersionUID = 1L;
    
    K getTransferKey();
}
