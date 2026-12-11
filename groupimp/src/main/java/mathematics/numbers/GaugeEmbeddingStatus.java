package mathematics.numbers;

/**
 * Explicit status vocabulary for a mathematical claim in the CCDR programme.
 *
 * <p>These statuses are deliberately finer than a boolean.  In particular, a
 * failed inherited construction is not the same statement as a proved
 * non-existence result, and a finite computed witness is not the same thing as
 * a general theorem.</p>
 */
public enum GaugeEmbeddingStatus {
    /** Established by an explicit exact derivation or proof. */
    PROVED_EXACT,
    /** The implementation independently verifies an exact mathematical identity. */
    VERIFIED_EXACT,
    /** Verified only in a finite model or a restricted finite construction. */
    VERIFIED_FINITE,
    /** A meaningful derivation exists, but required components remain unresolved. */
    PARTIAL_DERIVATION,
    /** A clearly stated claim is contradicted by a valid counterexample or exact obstruction. */
    FALSIFIED,
    /** Evidence is insufficient to establish the claim. */
    NOT_ESTABLISHED,
    /** The relevant mathematical search or classification is incomplete. */
    NOT_CLASSIFIED,
    /** A bounded search found no candidate but does not prove non-existence. */
    NOT_FOUND_IN_SEARCH,
    /** A concrete technical or mathematical obstacle prevents progress. */
    BLOCKED,
    /** Plausible but unproved. */
    CONJECTURED;

    public boolean isEstablished() {
        return this == PROVED_EXACT || this == VERIFIED_EXACT || this == VERIFIED_FINITE;
    }

    public boolean isFalsified() {
        return this == FALSIFIED;
    }
}
