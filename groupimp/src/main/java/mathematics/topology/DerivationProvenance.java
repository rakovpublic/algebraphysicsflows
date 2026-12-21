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
    /** External comparison only; never enters a verdict. */ EXTERNAL_COMPARATOR;
    public boolean strict() { return this == NATIVE || this == DERIVED; }
    public boolean needsAssumption() { return this == SOURCE_CONDITIONAL || this == CONDITIONAL || this == PREMISE_SUPPLIED || this == DECLARED || this == FIXTURE; }
}
