package mathematics.derived;

/**
 * Abstract base class for complex objects in derived category.
 */
public abstract class Complex {
    protected Complex() {}
    
    /**
     * Apply shift functor to the complex.
     * @param n shift amount (negative for T[-1], positive for T[+1])
     * @return shifted complex or null if this is not supported
     */
    public abstract Object withShift(int n);
}
