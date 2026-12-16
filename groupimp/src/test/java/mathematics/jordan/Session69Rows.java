package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.IAlgebraFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/** Session 69 test support: certificate rows begin with the task number; values are compared exactly. */
final class Session69Rows {
    private Session69Rows() { }
    static ConcreteMathematics math;
    static synchronized ConcreteMathematics math() { if (math == null) math = new ConcreteMathematics(); return math; }
    static RationalVector v(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return new RationalVector(r); }
    static RationalMatrix get(IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }
    static List<Integer> rows(RationalMatrix m, int task) { List<Integer> o = new ArrayList<>(); for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(Rational.of(task))) o.add(i); return o; }
    /** Asserts the occurrence-th row with this task code starts with the given values (Integer, Long or "p/q" strings). */
    static void rowAt(RationalMatrix m, int task, int occurrence, Object... values) {
        List<Integer> r = rows(m, task); assertTrue("missing row T" + task + "#" + occurrence, r.size() > occurrence); int i = r.get(occurrence);
        for (int j = 0; j < values.length; j++) {
            if (values[j] == null) continue;
            Rational e = values[j] instanceof String ? parse((String) values[j]) : Rational.of(((Number) values[j]).longValue());
            assertEquals("T" + task + "#" + occurrence + " column " + (j + 1), e, m.get(i, j + 1));
        }
    }
    static void row(RationalMatrix m, int task, Object... values) { rowAt(m, task, 0, values); }
    static Rational parse(String s) { String[] p = s.split("/"); return p.length == 1 ? Rational.of(Long.parseLong(p[0])) : Rational.of(Long.parseLong(p[0]), Long.parseLong(p[1])); }
    /** Runs x, expecting a typed failure whose message (anywhere in the cause chain) contains tag. */
    static void rejects(String tag, Runnable x) {
        try { x.run(); } catch (RuntimeException e) { for (Throwable t = e; t != null; t = t.getCause()) if (t.getMessage() != null && t.getMessage().contains(tag)) return; fail("expected " + tag + " but got " + e); }
        fail("expected failure " + tag);
    }
}
