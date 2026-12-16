package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import org.junit.Test;

import static mathematics.jordan.Session69Rows.*;

/**
 * Session 69 Blocks F-H: the three causal paths are tested separately (no conclusion is transferred between P7, P8, P9). Each runs end to
 * end through CCDRFinitePath operations and DAOModuleFlow: causal input -> Jordan fibre/sections -> causal operator -> selector/Peirce data.
 */
public class Session69CausalPathsTest {
    static final ConcreteMathematics M = math();

    @Test public void p7CdtFibreTransferSelectorAndAction() {                       // T2916-T2930
        RationalMatrix c = get(DAOModuleFlow.cdtExceptionalJordan69(M, v(3, 2)));
        row(c, 2916, 1, 6, 162);
        row(c, 2917, 0, 0, 1024);
        row(c, 2918, 24, 32, 32, 32);                                                // incidence: neither homomorphism nor derivation; averaging NO_GO
        row(c, 2919, 0, 0, 18);                                                      // reversal/translation are automorphisms, reversal not a derivation
        row(c, 2923, 1, 5, 80, 77);                                                  // asynchronous local tripotents: Peirce dims of the section triple
        rowAt(c, 2926, 0, 1, 2, 3, 6); rowAt(c, 2926, 1, 2, 4, 3, 12); rowAt(c, 2926, 2, 3, 8, 3, 24);   // Jordan rank 3 for every slice dimension
        row(c, 2928, 0, 16);
        row(c, 2929, 52, 0, 0);
        rejects("", () -> get(DAOModuleFlow.cdtExceptionalJordan69(M, v(5, 4))));
    }

    @Test public void p8CstOrderAutomorphismsLinksAndSelectors() {                   // T2931-T2945
        RationalMatrix chain = get(DAOModuleFlow.cstExceptionalJordan69(M, v(1)));
        row(chain, 2935, 4, 1, 0, 1); row(chain, 2933, 0, 12, 30, 24); row(chain, 2941, 6, 6, 1, 3); row(chain, 2939, 1, 1, 1); row(chain, 2936, 0);
        RationalMatrix diamond = get(DAOModuleFlow.cstExceptionalJordan69(M, v(2)));
        row(diamond, 2935, 4, 2, 0, 2); row(diamond, 2933, 6, 16, 24, 20); row(diamond, 2941, 5, 6, "5/6", 3); row(diamond, 2939, 1, 1, 1); row(diamond, 2936, 0);
        RationalMatrix anti = get(DAOModuleFlow.cstExceptionalJordan69(M, v(3)));
        row(anti, 2935, 3, 6, 0, 6); row(anti, 2941, 0, 3, 0, 3); row(anti, 2939, 1, 1, 1);
        rejects("", () -> get(DAOModuleFlow.cstExceptionalJordan69(M, v(9))));
    }

    @Test public void p9CfsEmbeddingsInvariantsAndDegenerateMinimizers() {           // T2946-T2960
        RationalMatrix c = get(DAOModuleFlow.cfsExceptionalJordan69(M, v(1)));
        row(c, 2949, 0, 0, 3);                                                       // two Jordan embeddings H3(C) -> H3(O), different images
        rowAt(c, 2950, 0, 45, 0, 165, 0);
        rowAt(c, 2950, 1, -11, -11);
        row(c, 2951, 3, 1);                                                          // sum |lambda| is not a polynomial Jordan invariant
        row(c, 2953, 0, 0, 1, "1/4", 1);
        row(c, 2955, 313, 0);
        row(c, 2957, 3, 2);
    }
}
