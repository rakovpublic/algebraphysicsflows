package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 43 (T969; prompt Tasks 1-3). Ordinary versus alternative ("flexible-symmetric") order zero on the actual
 * multiplication tables of the native carriers.
 *
 * <p>For any algebra, [L_a, R_b](x) = a(xb) - (ax)b = -(a,x,b), so the ordinary order-zero defect of the regular bimodule is
 * exactly the associator, and its span D_ord = span{[L_a,R_b]} has dimension equal to the rank of the associator tensor
 * read as a map (a,b) -> (x -> (a,x,b)). The alternative order-zero identity is
 * <pre>  [L_a, R_b] = [R_a, L_b]   for all a, b,</pre>
 * i.e. (a,x,b) + (b,x,a) = 0: the symmetric part (in the outer slots) of the associator vanishes. It holds in every flexible
 * algebra, in particular in every alternative algebra (O, Q(i) (x) O), while ordinary order zero holds only on the left
 * nucleus. It PRESERVES: the left/right exchange symmetry of the defect and the full associator in its antisymmetric outer
 * part (no information is discarded on alternative algebras); it RELAXES: the vanishing of the associator itself. It does not
 * imply ordinary order zero (O: D_ord = 21 while D_alt = 0). The certificate measures D_alt = span{[L_a,R_b]-[R_a,L_b]} on the
 * actual tables and its kernel ("flexible nucleus") {a : (a,x,b)+(b,x,a)=0 for all x,b}.</p>
 */
public final class AlternativeOrderZero {
    private AlternativeOrderZero() {}

    public static final String[] NAMES={"O","Q(i)xO","HxO","Dixon=Q(i)xHxO","TwoTier=Dixon x| Z2","H","Q(i)xH"};
    /** Native algebra by code: 0 O, 1 Q(i)(x)O, 2 H(x)O, 3 Dixon, 4 Two-Tier, 5 H, 6 Q(i)(x)H. */
    public static SparseAlgebra algebra(int code) {
        switch(code) {
            case 0: return SparseAlgebra.octonions();
            case 1: return SparseAlgebra.gaussian().tensor(SparseAlgebra.octonions());
            case 2: return SparseAlgebra.quaternions().tensor(SparseAlgebra.octonions());
            case 3: return SparseAlgebra.dixon();
            case 4: return SparseAlgebra.twoTier();
            case 5: return SparseAlgebra.quaternions();
            case 6: return SparseAlgebra.gaussian().tensor(SparseAlgebra.quaternions());
            default: throw MathFailure.invalid("Algebra code 0..6 (O, CxO, HxO, Dixon, TwoTier, H, CxH)");
        }
    }
    /** Sparse flattened operator x -> sign * (a,x,b) at coordinates k*n+x. */
    private static void addAssociatorOperator(SparseAlgebra t,int a,int b,Rational sign,Map<Integer,Rational> into) {
        int n=t.dimension(); for(int x=0;x<n;x++) for(Map.Entry<Integer,Rational> e:t.basisAssociator(a,x,b).entrySet()) into.merge(e.getKey()*n+x,e.getValue().multiply(sign),Rational::add);
    }
    /**
     * Rows (8 columns):
     * 0: [n, flag(alternative), flag(flexible), dim associator span, dim D_ord, dim D_alt, dim left nucleus, dim flexible nucleus];
     * 1: [#basis pairs with [L_a,R_b] != 0, #basis pairs (a<=b) with [L_a,R_b] != [R_a,L_b], n^2, flag(D_alt = 0 iff flexible),
     *     flag(D_ord = 0 iff associative), flag(left nucleus = {a : [L_a,R_b]=0 for all b}), flag(D_alt subset D_ord), code].
     */
    public static RationalMatrix certificate(int code) {
        SparseAlgebra t=algebra(code); int n=t.dimension();
        boolean alt=t.belongsTo(SparseAlgebra.Variety.ALTERNATIVE),flex=t.satisfies(SparseAlgebra.Identity.FLEXIBLE),assoc=t.satisfies(SparseAlgebra.Identity.ASSOCIATIVE);
        int assSpan=t.associatorSpanDimension();
        SparseRationalSystem ord=new SparseRationalSystem(n*n),sym=new SparseRationalSystem(n*n),both=new SparseRationalSystem(n*n);
        int nonzeroOrd=0,nonzeroSym=0; Map<Long,Map<Integer,Rational>> cache=new HashMap<>();
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Map<Integer,Rational> d=new HashMap<>(); addAssociatorOperator(t,a,b,Rational.of(-1),d); d.values().removeIf(q->q.signum()==0);
            if(!d.isEmpty()) { nonzeroOrd++; ord.add(d); both.add(d); } }
        for(int a=0;a<n;a++) for(int b=a;b<n;b++) { Map<Integer,Rational> d=new HashMap<>(); addAssociatorOperator(t,a,b,Rational.of(-1),d); addAssociatorOperator(t,b,a,Rational.of(-1),d); d.values().removeIf(q->q.signum()==0);
            if(!d.isEmpty()) { nonzeroSym++; sym.add(d); } }
        int dOrd=ord.rank(),dAlt=sym.rank();
        // D_alt subset D_ord: each symmetric defect is a sum of two ordinary defects, so the rank of D_ord is unchanged by adding them
        boolean subset=true; for(int a=0;a<n&&subset;a++) for(int b=a;b<n&&subset;b++) { Map<Integer,Rational> d=new HashMap<>(); addAssociatorOperator(t,a,b,Rational.of(-1),d); addAssociatorOperator(t,b,a,Rational.of(-1),d); d.values().removeIf(q->q.signum()==0); if(!d.isEmpty()&&both.add(d)) subset=false; }
        int leftNuc=t.nucleus(SparseAlgebra.Nucleus.LEFT).size();
        // left nucleus as kernel of a -> [L_a, R_.] (= -(a,.,.)), and the flexible nucleus a -> (a,x,b)+(b,x,a)
        SparseRationalSystem kerOrd=new SparseRationalSystem(n),kerFlex=new SparseRationalSystem(n);
        for(int x=0;x<n;x++) for(int b=0;b<n;b++) { Map<Integer,Map<Integer,Rational>> eo=new HashMap<>(),ef=new HashMap<>();
            for(int a=0;a<n;a++) { for(Map.Entry<Integer,Rational> e:t.basisAssociator(a,x,b).entrySet()) { eo.computeIfAbsent(e.getKey(),k->new HashMap<>()).merge(a,e.getValue(),Rational::add); ef.computeIfAbsent(e.getKey(),k->new HashMap<>()).merge(a,e.getValue(),Rational::add); }
                for(Map.Entry<Integer,Rational> e:t.basisAssociator(b,x,a).entrySet()) ef.computeIfAbsent(e.getKey(),k->new HashMap<>()).merge(a,e.getValue(),Rational::add); }
            for(Map<Integer,Rational> r:eo.values()) kerOrd.add(r); for(Map<Integer,Rational> r:ef.values()) kerFlex.add(r); }
        int flexNuc=kerFlex.nullity(); boolean nucOk=kerOrd.nullity()==leftNuc;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(n),fl(alt),fl(flex),Rational.of(assSpan),Rational.of(dOrd),Rational.of(dAlt),Rational.of(leftNuc),Rational.of(flexNuc)},
            {Rational.of(nonzeroOrd),Rational.of(nonzeroSym),Rational.of((long)n*n),fl((dAlt==0)==flex),fl((dOrd==0)==assoc),fl(nucOk),fl(subset),Rational.of(code)}});
    }
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
}
