package algebra.concrete;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

import static org.junit.Assert.*;

/** Session 97 T7711: the 20 deprecated S96 row adapters keep their ids and reproduce the S96-FINAL rows byte for byte (SHA-256 recorded on the baseline classes). */
public class Session97AdapterHashTest {
    static String sha(RationalMatrix r) throws Exception { StringBuilder sb = new StringBuilder(); for (int i = 0; i < r.rows(); i++) { for (int j = 0; j < r.columns(); j++) { if (j > 0) sb.append('\t'); sb.append(r.get(i, j)); } sb.append('\n'); }
        StringBuilder hx = new StringBuilder(); for (byte b : MessageDigest.getInstance("SHA-256").digest(sb.toString().getBytes(StandardCharsets.UTF_8))) hx.append(String.format("%02x", b)); return hx.toString(); }

    @Test public void deprecatedAdaptersAreByteIdentical() throws Exception {
        ConcreteMathematics m = new ConcreteMathematics(); Map<String, String[]> expected = new LinkedHashMap<>();
        try (BufferedReader r = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("/mathematics/session96-adapter-row-hashes.tsv"), StandardCharsets.UTF_8))) {
            String l; while ((l = r.readLine()) != null) if (!l.startsWith("#")) { String[] c = l.split("\t"); expected.put(c[0], c); } }
        assertEquals(20, expected.size()); assertEquals(expected.keySet(), CCDRFinitePathSession96Operations.DEPRECATED.keySet());
        for (Map.Entry<String, String[]> e : expected.entrySet()) {
            assertNotNull("registered " + e.getKey(), m.operations().get("CCDRFinitePath." + e.getKey()));
            RationalMatrix t = CCDRFinitePathSession96Operations.table(m, e.getKey(), new RationalVector(new Rational[0]));
            assertEquals(e.getKey() + " rows", Integer.parseInt(e.getValue()[1]), t.rows()); assertEquals(e.getKey() + " columns", Integer.parseInt(e.getValue()[2]), t.columns());
            assertEquals(e.getKey() + " sha256", e.getValue()[3], sha(t));
            String succ = CCDRFinitePathSession96Operations.DEPRECATED.get(e.getKey()); assertNotNull("successor registered " + succ, m.operations().get(succ.startsWith("q-") && !succ.contains("census") && !succ.contains("probe") ? "GraphHolonomyStar(K)." + succ : succ.startsWith("a3-") && !succ.contains("audit") ? "ReductiveIncidenceInvariant(Q)." + succ : "CCDRFinitePath." + succ));
        }
    }
}
