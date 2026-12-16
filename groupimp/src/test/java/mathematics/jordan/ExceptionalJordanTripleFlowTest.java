package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.IAlgebraFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/** Session 69 (T2804, T2805, T2806, T2822, T2835, T2860, T2895): pair elements through the registered MathTool operations and typed flows. */
public class ExceptionalJordanTripleFlowTest {
    static final ConcreteMathematics M = math();
    static final String C = "ExceptionalJordanPair(Q(i)).";

    /** Spec of the bi-Cayley column (u,0), u = (1 + i e1)/2, in V- (sign -1). */
    static RationalVector minimalTripotentSpec() {
        Rational[] s = new Rational[2 + 32]; Arrays.fill(s, Rational.ZERO); s[0] = Rational.of(3); s[1] = Rational.of(-1);
        s[2] = Rational.of(1, 2); s[2 + 16 + 1] = Rational.of(1, 2); return new RationalVector(s);
    }
    static IAlgebraFlow<JordanPairElement> element(RationalVector spec) { return M.flow(M.finiteVectors, Collections.singletonList(spec)).performAlgebraTransfer(C + "from-coordinates"); }
    static <T> T one(IAlgebraFlow<T> f) { return f.<T>collectAlgebraItems().get(0).getResult(); }

    @Test public void operationsAreRegisteredOnTheConcreteCatalog() {
        for (String op : new String[]{"from-coordinates", "coordinates", "add", "kappa", "quadratic", "d-operator-realified", "peirce-dimensions", "equal",
                "ejp-pair-certificate", "ejp-literal-formula-audit", "ejp-peirce-certificate", "ejp-frame-certificate", "ejp-albert-rank-certificate",
                "ejp-bicayley-embedding-certificate", "ejp-nested-peirce-flag", "ejp-inner-structure-certificate", "ejp-tkk-certificate", "ejp-f4-certificate",
                "ejp-standard-model-chain", "ejp-so10-spinor-certificate", "ejp-e6-discriminator"})
            assertTrue(op, M.operations().containsKey(C + op));
        for (String op : new String[]{"cdt-exceptional-jordan-69", "cst-exceptional-jordan-69", "cfs-exceptional-jordan-69"})
            assertTrue(op, M.operations().containsKey("CCDRFinitePath." + op));
    }

    @Test public void tripotentFlowsThroughKappaQuadraticAndPeirce() {
        JordanPairElement e = one(element(minimalTripotentSpec()));
        assertEquals(-1, e.sign());
        RationalVector peirce = one(element(minimalTripotentSpec()).<RationalVector>performAlgebraTransfer("peirce-dimensions"));
        assertEquals(new RationalVector(Rational.ONE, Rational.ONE, Rational.of(10), Rational.of(5)), peirce);
        JordanPairElement k = one(element(minimalTripotentSpec()).performOneOperandOperation("kappa"));
        assertEquals(1, k.sign());
        assertEquals(e, k.kappa());                                                   // kappa^2 = 1
        JordanPairElement q = one(element(minimalTripotentSpec()).performCustomResultOperation("quadratic", k));
        assertEquals(e, q);                                                           // {e, kappa e, e} = e
        RationalMatrix d = one(element(minimalTripotentSpec()).<RationalMatrix>performCustomResultOperation("d-operator-realified", k));
        assertEquals(32, d.rows()); assertEquals(32, d.columns());
        RationalVector back = one(element(minimalTripotentSpec()).<RationalVector>performAlgebraTransfer("coordinates"));
        assertEquals(32, back.dimension()); assertEquals(Rational.of(1, 2), back.get(16 + 1));
    }

    @Test public void invalidFlowsFailWithTypedErrors() {
        Rational[] shortSpec = {Rational.of(3), Rational.ONE, Rational.ONE};
        rejects("[DIMENSION]", () -> one(element(new RationalVector(shortSpec))));
        JordanPairElement e = one(element(minimalTripotentSpec()));
        rejects("[SIGN]", () -> one(element(minimalTripotentSpec()).performOperation("add", e.kappa())));
        rejects("[SIGN]", () -> one(element(minimalTripotentSpec()).performCustomResultOperation("quadratic", e)));
        rejects("[SIGN]", () -> one(element(minimalTripotentSpec()).performOneOperandOperation("kappa").<RationalVector>performAlgebraTransfer("peirce-dimensions")));
        RationalVector notTripotent = minimalTripotentSpec(); Rational[] r = new Rational[notTripotent.dimension()]; for (int i = 0; i < r.length; i++) r[i] = notTripotent.get(i); r[2] = Rational.ONE;
        assertEquals(new RationalVector(Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO), one(element(new RationalVector(r)).<RationalVector>performAlgebraTransfer("peirce-dimensions")));
    }
}
