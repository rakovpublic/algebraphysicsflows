package mathematics.core;

/**
 * MathCategory represents mathematical categories for classification.
 */
public class MathCategory {
    public static final String DEFAULT = "DEFAULT";
    
    public static String getCategoryName(String mscPrefix) {
        if (mscPrefix == null || mscPrefix.isEmpty()) {
            return DEFAULT;
        }
        // Return the MSC category prefix
        return mscPrefix.toUpperCase();
    }
}
