package mathematics.topology;

/**
 * Session 97 (T7556, Rule 155): provenance of a typed derivation result. Only {@link #NATIVE} and {@link #DERIVED} are strict; every other value is a weaker
 * label that a strict consumer must reject (typed-graph admission, {@link TypedDerivationFlow}).
 */
public enum DerivationProvenance {
    /** Computed by a native algebra operation from native data. */ NATIVE,
    /** Proved / computed from native data plus source quotations recorded in the result. */ DERIVED,
    /** Holds under a reading or repair of the source text recorded in the assumptions. */ SOURCE_CONDITIONAL,
    /** Holds under an explicit hypothesis recorded in the assumptions. */ CONDITIONAL,
    /** A declared convention (e.g. a sign convention). */ DECLARED,
    /** A premise supplied by the caller, not by the source. */ PREMISE_SUPPLIED,
    /** True by the construction of the object (not a derivation). */ BY_CONSTRUCTION,
    /** A test fixture (values supplied by the caller). */ FIXTURE,
    /** External comparison only; never enters a verdict. */ EXTERNAL_COMPARATOR,
    /** Session 98: a CCDR hard-core rule quoted from the source (e.g. q_fold = 1 per event, section 3.7.1); not a theorem and not an operation output. */ HARD_CORE,
    /** Session 98 (AD-198): a published theorem applied with every hypothesis checked exactly on the given data; never NATIVE. */ EXTERNAL_THEOREM,
    /** Exact quoted-source derivation with no hidden premise; a consumer still needs the actual source/hypothesis proof. */ SOURCE_DERIVED,
    /** A quotation is present; quoting a statement alone does not derive its mathematical consequences. */ SOURCE_QUOTED,
    /** Only a delimited part of a statement is quoted from the source. */ SOURCE_QUOTED_PARTIAL,
    /** Test witness only; not a physical/native derivation. */ TRIVIAL_WITNESS,
    /** Interpretation of source wording,not author adoption. */ READING,
    /** Numerical control only,not an exact or source-native proof. */ NUMERIC_WITNESS;
    /** Historical context-free classification; SOURCE_DERIVED is deliberately not admitted without its proof context. */
    public boolean strict() { return this == NATIVE || this == DERIVED; }
    /** Vocabulary-level necessary condition,not a proof verifier. Consumers must independently admit the actual source certificate. */
    public boolean strictWhen(boolean allHypothesesVerified) { return allHypothesesVerified && (strict() || this == SOURCE_DERIVED); }
    public boolean needsAssumption() { return this == SOURCE_CONDITIONAL || this == CONDITIONAL || this == PREMISE_SUPPLIED || this == DECLARED || this == FIXTURE || this == EXTERNAL_THEOREM || this == SOURCE_QUOTED_PARTIAL || this == TRIVIAL_WITNESS || this == READING || this == NUMERIC_WITNESS; }
}
