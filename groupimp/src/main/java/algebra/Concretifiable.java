package algebra;

import java.io.Serializable;

/** Marker interface for concrete algebra implementations that can be created with carrier/unit. */
public interface Concretifiable extends Serializable {
    String getAlgebraName();
}
