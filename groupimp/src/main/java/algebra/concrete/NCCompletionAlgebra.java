package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign33Inputs.*;

/** E1/NC: budgeted, resumable Buchberger-Bergman completion for presentations that the bounded Campaign-32 completion cannot finish, with honest status. */
public final class NCCompletionAlgebra extends ConcreteAlgebra<NCCompletion> {
    public NCCompletionAlgebra(ConcreteMathematics m,Algebra<NCQuotientElement> nc) {
        super(carrier("NCCompletion(Q)",NCCompletion.class,"State of a Groebner-Shirshov completion of Q<x_0..x_{k-1}>/(R) under a weighted deglex order with explicit rule/word/pair budgets",a->true),m.unit);
        binary("complete",nc,m.finiteVectors.algebra(),algebra(),true,(r,b)->{int[] bud=budgets(b); List<Map<List<Integer>,Rational>> rel=new ArrayList<>(r.presentation().relations()); rel.add(r.normalForm()); return NCCompletion.start(r.presentation().generators(),rel,null,bud[0],bud[1],bud[2]);});
        binary("with-relation",algebra(),nc,algebra(),true,(c,r)->{if(r.presentation().generators()!=c.generators()) throw MathFailure.undefined("Generator count mismatch"); List<Map<List<Integer>,Rational>> rel=new ArrayList<>(c.relations()); rel.add(r.normalForm()); return NCCompletion.start(c.generators(),rel,c.order(),c.maxRules(),c.maxWord(),c.maxPairs());});
        binary("with-weighted-order",algebra(),m.finiteVectors.algebra(),algebra(),true,(c,v)->{int k=c.generators(); int[] x=ints(v); if(x.length!=2*k) throw MathFailure.undefined("weights then precedence (2k integers)"); return NCCompletion.start(k,c.relations(),new NCCompletion.Order(Arrays.copyOfRange(x,0,k),Arrays.copyOfRange(x,k,2*k)),c.maxRules(),c.maxWord(),c.maxPairs());});
        binary("resume",algebra(),m.finiteVectors.algebra(),algebra(),true,(c,b)->{int[] bud=budgets(b); return c.resume(bud[0],bud[1],bud[2]);});
        unary("is-complete",algebra(),m.booleans.algebra(),false,c->c.status()==NCCompletion.Status.COMPLETE_WITH_CERTIFICATE);
        unary("is-budget-exhausted",algebra(),m.booleans.algebra(),false,c->c.status()==NCCompletion.Status.INCOMPLETE_BUDGET);
        unary("is-invalid-presentation",algebra(),m.booleans.algebra(),false,c->c.status()==NCCompletion.Status.INVALID_PRESENTATION);
        unary("rule-count",algebra(),m.naturals.algebra(),false,c->nat(c.leadingWords().size()));
        unary("unresolved-pair-count",algebra(),m.naturals.algebra(),false,c->nat(c.unresolvedPairs().size()));
        unary("finite-normal-words",algebra(),m.booleans.algebra(),true,NCCompletion::finiteNormalWords);
        binary("hilbert-function",algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,(c,d)->{requireComplete(c); return ints(c.hilbertFunction(index(d,14)));});
        binary("anick-euler-check",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,(c,d)->{requireComplete(c); int D=index(d,10); return c.anickEulerCheck(Math.min(D,6),D);});
        binary("agrees-with-quotient-algebra",algebra(),nc,m.booleans.algebra(),true,(c,x)->{requireComplete(c); if(x.presentation().generators()!=c.generators()) return false; return c.hilbertFunction(8).equals(x.presentation().hilbertFunction(8));});
        binary("candidate-basis-certified",algebra(),nc,m.booleans.algebra(),true,(c,r)->{List<Map<List<Integer>,Rational>> b=new ArrayList<>(c.relations()); b.add(r.normalForm()); return NCCompletion.verifyCandidate(c.generators(),b,c.order())[0]==NCCompletion.Status.COMPLETE_WITH_CERTIFICATE;});
        law("Status is never optimistic: COMPLETE_WITH_CERTIFICATE only after an independent re-check that every overlap and inclusion of the final basis reduces to 0; exhausting rules/word/pair budgets gives INCOMPLETE_BUDGET (resumable with resume), and a relation reducing to a nonzero constant gives INVALID_PRESENTATION.");
        law("Budgets are (maxRules, maxWordLength, maxPairs); with-weighted-order takes generator weights followed by a precedence permutation; hilbert-function counts normal words by length; anick-euler-check verifies the Anick chain Euler characteristic identity H(t) (sum (-1)^n C_n(t)) = 1 through the given degree.");
        law("agrees-with-quotient-algebra cross-checks Hilbert functions with the bounded Campaign-32 NC quotient builder when both complete; candidate-basis-certified checks a proposed basis without running completion.");
    }
    static int[] budgets(RationalVector v) { int[] b=ints(v); if(b.length!=3) throw MathFailure.undefined("(maxRules,maxWord,maxPairs)"); if(b[0]<1||b[0]>400||b[1]<1||b[1]>24||b[2]<1||b[2]>200000) throw MathFailure.undefined("Budgets out of range"); return b; }
    static void requireComplete(NCCompletion c) { if(c.status()!=NCCompletion.Status.COMPLETE_WITH_CERTIFICATE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Completion status "+c.status()+": no Hilbert function claimed"); }
}
