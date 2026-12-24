package mathematics.topology;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Typed law input. The translation is declared mathematical comparison, never a native CCDR law. */
public final class UpdateLaw implements Serializable {
    private static final long serialVersionUID = 1L;
    public enum Evidence { SOURCE_INPUT_MISSING, MONOTONE_ORDER_ONLY, QUEUE_ONLY, DECLARED_TRANSLATION }
    public final Evidence evidence;
    public final String region, sourceSearchHash;
    public final int dimension;
    private final RationalVector generator;
    private final List<String> quoteIds;

    private UpdateLaw(Evidence evidence, String region, int n, RationalVector generator, String searchHash, List<String> quotes) {
        this.evidence = Objects.requireNonNull(evidence);
        this.region = DerivationIdentity.requireText(region);
        if (n < 1 || n > 8) throw new IllegalArgumentException("1 <= dimension <= 8");
        this.dimension = n;
        if (searchHash == null || !searchHash.matches("[0-9a-f]{64}")) throw new IllegalArgumentException("source search/evidence SHA-256 required");
        this.sourceSearchHash = searchHash;
        this.quoteIds = Collections.unmodifiableList(new ArrayList<>(Objects.requireNonNull(quotes)));
        for (String q : quoteIds) DerivationIdentity.requireText(q);
        if ((evidence == Evidence.DECLARED_TRANSLATION) != (generator != null)) throw new IllegalArgumentException("only explicit comparator translations carry a generator");
        if (generator != null && generator.dimension() != n) throw new IllegalArgumentException("generator dimension");
        this.generator = generator;
    }
    public static UpdateLaw missing(Evidence evidence, String region, int n, String searchHash, List<String> quotes) {
        if (evidence == Evidence.DECLARED_TRANSLATION) throw new IllegalArgumentException("translation requires its actual generator");
        return new UpdateLaw(evidence, region, n, null, searchHash, quotes);
    }
    public static UpdateLaw translation(String region, RationalVector generator) {
        Objects.requireNonNull(generator);
        return new UpdateLaw(Evidence.DECLARED_TRANSLATION, region, generator.dimension(), generator,
            DerivationIdentity.digest("EXTERNAL_COMPARATOR: U_t(x)=x+t*b"), Collections.emptyList());
    }
    public boolean hasMap() { return evidence == Evidence.DECLARED_TRANSLATION; }
    public boolean nativeLaw() { return false; }
    public RationalVector generator() { return generator; }
    public List<String> quoteIds() { return quoteIds; }
    public String stateSpace() { return "Q^" + dimension + " in local region " + region; }
    public String canonical() { return evidence + "\n" + region + "\n" + dimension + "\n" + generator + "\n" + sourceSearchHash + "\n" + quoteIds; }
    public String hash() { return DerivationIdentity.digest(canonical()); }
    public boolean isValid() { return dimension >= 1 && dimension <= 8 && (hasMap() ? generator != null && generator.dimension() == dimension : generator == null); }
    public RationalVector apply(RationalVector state, Rational t) {
        if (!hasMap()) throw new IllegalStateException("UPDATE_LAW_ABSENT: " + evidence);
        if (state == null || state.dimension() != dimension || t == null || t.signum() < 0) throw new IllegalArgumentException("state dimension and nonnegative exact parameter required");
        return state.add(generator.scale(t));
    }
}
