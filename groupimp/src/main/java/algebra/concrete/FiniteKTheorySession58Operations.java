package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.representation.EquivariantFiniteIndex;
import java.util.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Session 58 (T1419): general finite chiral index certificate with group characters (finite McKean-Singer). */
final class FiniteKTheorySession58Operations {
    private FiniteKTheorySession58Operations() {}
    static void register(FiniteKTheoryAlgebra a,ConcreteMathematics m) {
        a.unary("chiral-index-certificate",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,st->{ List<RationalMatrix> b=blocks(st); if(b.size()<2) throw MathFailure.invalid("Stack [D; Gamma; g_1; ...; g_k]"); return EquivariantFiniteIndex.chiralIndexCertificate(b.get(0),b.get(1),b.subList(2,b.size())); });
        a.law("chiral-index-certificate: row 0 [dim V+, dim V-, dim ker D+, dim coker D+, index, flag(index = dim V+ - dim V-), flag(hypotheses: Gamma^2 = 1, {Gamma, D} = 0, [g, Gamma] = [g, D] = 0), #group elements]; row i [i, character of ker - coker at g_i, Str(g_i), flag(equal), tr(g|V+), tr(g|V-), 0, 0]. Finite-dimensional characters always equal supertraces, so they carry no information beyond the supplied graded module.");
    }
}
