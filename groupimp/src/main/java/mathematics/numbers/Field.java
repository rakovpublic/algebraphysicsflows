package mathematics.numbers;

import java.io.Serializable;

/** Field algebraic structure. */
public interface Field extends Serializable {
    Object add(Object a, Object b);
    Object sub(Object a, Object b);
    Object mul(Object a, Object b);
    Object div(Object a, Object b);
    Object one();
    Object zero();
}
