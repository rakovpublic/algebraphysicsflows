package algebra.concrete;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CascadeHistory;
import mathematics.topology.CompactificationCascadeTheory;
import mathematics.topology.OccupancySelectionTheory;

import java.util.List;
import java.util.Map;

import static algebra.concrete.CCDRFinitePathSession99Operations.*;

/**
 * Session 100 (T8121-T8130, mandatory new algebra): CompactificationCascadeAlgebra. Carrier: {@link CascadeHistory} - a finite word of elementary fold events, each naming its region,
 * time ordinal, dimensions, folded axis, rank and rank kind and the reset / capacity operation ids and result hashes that produced it (Rule 192). Composition is concatenation (associative,
 * identity the empty history) and fails closed on a discontinuous region; q_eff is additive under composition; the burst decomposition (maximal same-region, same-ordinal subwords) is
 * unique; the normal form sorts by (region, ordinal, fromD descending) so that histories of distinct regions commute. Vector constructors expose the CD1-CD4 builders of
 * {@link CompactificationCascadeTheory}; no f value, endpoint or event-queue convention is fixed here.
 */
public final class CompactificationCascadeAlgebra extends ConcreteAlgebra<CascadeHistory> {
    public CompactificationCascadeAlgebra(ConcreteMathematics m) {
        super(m.ccdrFinitePaths.session100.history, m.unit);
        CCDRFinitePathSession100Operations.Carriers c = m.ccdrFinitePaths.session100; algebra.imp.Algebra<RationalVector> vec = m.finiteVectors.algebra();
        unary("burst-history", vec, algebra(), true, v -> { Rational[] L = CCDRFinitePathSession100Operations.box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 1, "[n, L, endpoint]"); return CompactificationCascadeTheory.burstHistory(L, whole(at(v, p))); });
        binary("compose-event", algebra(), algebra(), algebra(), true, CascadeHistory::compose);
        unary("history-normal-form", algebra(), algebra(), true, CascadeHistory::normalForm);
        unary("q-eff", algebra(), vec, true, h -> { Map<String, Integer> q = h.qEff(); return new RationalVector(Rational.of(q.getOrDefault("METRIC_ONLY", 0)), Rational.of(q.getOrDefault("COMPARATOR", 0))); });
        unary("burst-decomposition", algebra(), vec, true, h -> { List<List<CascadeHistory.Event>> b = h.bursts(); Rational[] o = new Rational[b.size()]; for (int i = 0; i < o.length; i++) o[i] = Rational.of(b.get(i).size()); return new RationalVector(o); });
        unary("capacity-ratio", vec, c.capacity, true, v -> { Rational[] L = CCDRFinitePathSession100Operations.box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 2, "[n, L, axis, fCode]"); return CompactificationCascadeTheory.capacityRatio("capacity-ratio", L, whole(at(v, p)), whole(at(v, p + 1))); });
        unary("timing-branch", vec, c.timing, true, v -> { Rational[] L = CCDRFinitePathSession100Operations.box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 1, "[n, L, axis]"); return CompactificationCascadeTheory.timing("timing-branch", L, whole(at(v, p))); });
        unary("endpoint-check", vec, c.endpoint, true, v -> { Rational[] L = CCDRFinitePathSession100Operations.box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 1, "[n, L, endpoint]"); return CompactificationCascadeTheory.endpoint("endpoint-check", L, whole(at(v, p))); });
        unary("direct-vs-burst", vec, c.directBurst, true, v -> { int[] x = ints(v, 2, "[D, q]"); return CompactificationCascadeTheory.directVsBurst("direct-vs-burst", x[0], x[1]); });
        unary("compression-order", vec, c.compression, true, v -> { Object[] o = CCDRFinitePathSession100Operations.model(v, 0); int p = (Integer) o[1]; need(v.dimension() == p + 1, "[model, axis]"); return CompactificationCascadeTheory.compression("compression-order", (OccupancySelectionTheory.Model) o[0], whole(at(v, p))); });
        law("Associativity: compose-event(compose-event(a, b), c) = compose-event(a, compose-event(b, c)); the empty history is the identity; an invalid concatenation fails closed.");
        law("q-eff is additive: q_eff(a . b) = q_eff(a) + q_eff(b) per rank kind (METRIC_ONLY / COMPARATOR); no native q_eff is produced.");
        law("Unique burst decomposition: the maximal same-region, same-ordinal subwords partition the events; q_burst counts events and is never stored as an event rank.");
        law("Every event references the reset and capacity operation ids and result hashes that produced it (Rule 192); a history without them is outside the carrier.");
        law("Histories of distinct regions commute: the normal form orders events by (region, ordinal, fromD descending).");
    }
}
