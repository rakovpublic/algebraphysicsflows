package mathematics.topology;

import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.*;

/**
 * Session 97 (§6.5): common immutable part of every typed result: the producing operation id, provenance, a terminal status token, explicit assumptions and
 * source-quotation ids. Subclasses add typed certificate fields and a validity predicate; {@link #json()} is a deterministic export (no clocks, sorted keys
 * as written) consumed only by the evidence writer, never by verdict logic.
 */
public abstract class TypedDerivationResult implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String operation, status; private final DerivationProvenance provenance; private final List<String> assumptions, sourceQuotes;
    protected TypedDerivationResult(String operation, DerivationProvenance provenance, String status, List<String> assumptions, List<String> sourceQuotes) {
        this.operation = Objects.requireNonNull(operation); this.provenance = Objects.requireNonNull(provenance); this.status = Objects.requireNonNull(status);
        this.assumptions = Collections.unmodifiableList(new ArrayList<>(assumptions)); this.sourceQuotes = Collections.unmodifiableList(new ArrayList<>(sourceQuotes)); }
    public final String operation() { return operation; }
    public final DerivationProvenance provenance() { return provenance; }
    public final String status() { return status; }
    public final List<String> assumptions() { return assumptions; }
    public final List<String> sourceQuotes() { return sourceQuotes; }
    /** Base validity: non-empty ids/status, and every weak provenance carries at least one explicit assumption. */
    protected final boolean baseValid() { return !operation.isEmpty() && !status.isEmpty() && (!provenance.needsAssumption() || !assumptions.isEmpty()); }
    public abstract boolean valid();
    protected abstract void body(TypedJson j);
    public final String json() { TypedJson j = new TypedJson(); j.s("operation", operation).s("provenance", provenance.name()).s("status", status).ss("assumptions", assumptions).ss("source_quotes", sourceQuotes); body(j); return j.close(); }
    @Override public String toString() { return getClass().getSimpleName() + "[" + operation + ": " + status + "]"; }
    static List<String> L(String... s) { return Arrays.asList(s); }
    static String r(Rational x) { return x == null ? "null" : x.toString(); }
}
