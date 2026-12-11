package mathematics.analytic;

/**
 * Campaign 33 common verification vocabulary.  A status describes what kind of mathematical claim a value carries;
 * it is never a substitute for the certificate, hypotheses and obligations recorded in {@link Evidence}.
 */
public enum MathStatus {
    /** A finite exact value was computed. */
    EXACT_EVALUATED,
    /** An exact closed symbolic object (no numerical evaluation) whose defining identities were checked exactly. */
    EXACT_SYMBOLIC,
    /** A formal object (formal power series, formal operator, formal period) with no convergence claim. */
    FORMAL,
    /** A rigorous rational enclosure/error bound of a value that is not computed exactly. */
    CERTIFIED_APPROXIMATION,
    /** A property certified from checked data together with explicitly recorded standard theorems or hypotheses. */
    CERTIFIED_WITH_HYPOTHESES,
    /** True provided the recorded (unverified) hypotheses hold. */
    CONDITIONAL,
    /** A computation stopped before its defining conditions were all verified. */
    INCOMPLETE,
    /** Neither the claim nor its negation was established. */
    UNKNOWN,
    /** A declared resource budget was exhausted. */
    RESOURCE_LIMIT,
    /** The request is outside the implemented mathematical class. */
    NOT_SUPPORTED;
    /** True for statuses that assert a verified mathematical fact (possibly under recorded hypotheses). */
    public boolean isEstablished() { return this==EXACT_EVALUATED||this==EXACT_SYMBOLIC||this==CERTIFIED_APPROXIMATION||this==CERTIFIED_WITH_HYPOTHESES; }
}
