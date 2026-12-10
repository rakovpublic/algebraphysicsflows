package mathematics.structures;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Rank-one zero-momentum Heisenberg Fock states up to energy E<=8, projected at the upper boundary. */
public final class TruncatedHeisenbergState implements Serializable {
    private static final long serialVersionUID=1L;
    private final int cutoff;
    private final List<List<Integer>> basis;
    private final RationalVector coefficients;
    public TruncatedHeisenbergState(int cutoff,RationalVector coefficients) {
        if(cutoff<1||cutoff>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Heisenberg energy cutoff 1..8 required");
        this.cutoff=cutoff; List<List<Integer>> states=new ArrayList<>(); enumerate(states,new ArrayList<>(),cutoff,1,cutoff);
        basis=Collections.unmodifiableList(states); this.coefficients=Objects.requireNonNull(coefficients);
        if(coefficients.dimension()!=basis.size()) throw MathFailure.invalid("Fock coefficient dimension mismatch");
    }
    private TruncatedHeisenbergState(TruncatedHeisenbergState context,RationalVector c) { cutoff=context.cutoff; basis=context.basis; coefficients=c; }
    private static void enumerate(List<List<Integer>> out,List<Integer> prefix,int remaining,int mode,int bound) {
        if(mode>bound) { out.add(Collections.unmodifiableList(new ArrayList<>(prefix))); return; }
        for(int count=0;count*mode<=remaining;count++) { prefix.add(count); enumerate(out,prefix,remaining-count*mode,mode+1,bound); prefix.remove(prefix.size()-1); }
    }
    private static Rational[] zero(int n) { Rational[] out=new Rational[n]; Arrays.fill(out,Rational.ZERO); return out; }
    private int energy(List<Integer> monomial) { int e=0; for(int i=0;i<cutoff;i++) e+=(i+1)*monomial.get(i); return e; }
    public int cutoff() { return cutoff; }
    public List<List<Integer>> occupations() { return basis; }
    public RationalVector coefficients() { return coefficients; }
    public TruncatedHeisenbergState vacuum() { Rational[] c=zero(basis.size()); c[0]=Rational.ONE; return new TruncatedHeisenbergState(this,new RationalVector(c)); }
    public static TruncatedHeisenbergState vacuum(int cutoff) {
        List<List<Integer>> states=new ArrayList<>(); if(cutoff<1||cutoff>8) throw MathFailure.invalid("Fock cutoff 1..8 required");
        enumerate(states,new ArrayList<>(),cutoff,1,cutoff); Rational[] c=zero(states.size()); c[0]=Rational.ONE; return new TruncatedHeisenbergState(cutoff,new RationalVector(c));
    }
    public TruncatedHeisenbergState add(TruncatedHeisenbergState other) {
        if(cutoff!=other.cutoff) throw MathFailure.undefined("Fock cutoffs differ"); return new TruncatedHeisenbergState(this,coefficients.add(other.coefficients));
    }
    public TruncatedHeisenbergState scale(Rational r) { return new TruncatedHeisenbergState(this,coefficients.scale(r)); }
    public TruncatedHeisenbergState mode(int mode) {
        Rational[] out=zero(basis.size());
        if(mode==0||mode>cutoff||mode< -cutoff) return new TruncatedHeisenbergState(this,new RationalVector(out));
        int k=Math.abs(mode);
        for(int i=0;i<basis.size();i++) if(coefficients.get(i).signum()!=0) {
            List<Integer> occupation=new ArrayList<>(basis.get(i)); int count=occupation.get(k-1);
            if(mode>0&&count==0) continue;
            occupation.set(k-1,count+(mode<0?1:-1)); if(energy(occupation)>cutoff) continue;
            Rational factor=mode<0?Rational.ONE:Rational.of((long)k*count); int index=basis.indexOf(occupation);
            out[index]=out[index].add(coefficients.get(i).multiply(factor));
        }
        return new TruncatedHeisenbergState(this,new RationalVector(out));
    }
    /** L_m=1/2 sum_k :a_(m-k) a_k:, central charge one; coefficients projected to E<=cutoff. */
    public TruncatedHeisenbergState virasoro(int m) {
        if(m>2*cutoff||m< -2*cutoff) return scale(Rational.ZERO);
        TruncatedHeisenbergState out=scale(Rational.ZERO);
        for(int k=-cutoff;k<=cutoff;k++) {
            int l=m-k; if(k==0||l==0||l>cutoff||l< -cutoff) continue;
            TruncatedHeisenbergState term=(l>0&&k<0)?mode(l).mode(k):mode(k).mode(l);
            out=out.add(term.scale(Rational.of(1,2)));
        }
        return out;
    }
    public int energy() {
        int energy=-1;
        for(int i=0;i<basis.size();i++) if(coefficients.get(i).signum()!=0) {
            int e=energy(basis.get(i)); if(energy>=0&&energy!=e) throw MathFailure.undefined("Fock state is not energy homogeneous"); energy=e;
        }
        if(energy<0) throw MathFailure.undefined("Zero Fock state has no unique energy"); return energy;
    }
    /** Coefficients of character sum_(e=0)^E p(e)t^e; no q^-1/24 prefactor included. */
    public RationalVector character() {
        Rational[] c=zero(cutoff+1); for(List<Integer> b:basis) c[energy(b)]=c[energy(b)].add(Rational.ONE); return new RationalVector(c);
    }
    public Rational normSquared() {
        Rational sum=Rational.ZERO;
        for(int i=0;i<basis.size();i++) {
            Rational weight=Rational.ONE;
            for(int k=0;k<cutoff;k++) for(int j=1;j<=basis.get(i).get(k);j++) weight=weight.multiply(Rational.of((long)(k+1)*j));
            sum=sum.add(coefficients.get(i).multiply(coefficients.get(i)).multiply(weight));
        }
        return sum;
    }
    @Override public boolean equals(Object o) { return o instanceof TruncatedHeisenbergState&&cutoff==((TruncatedHeisenbergState)o).cutoff&&coefficients.equals(((TruncatedHeisenbergState)o).coefficients); }
    @Override public int hashCode() { return Objects.hash(cutoff,coefficients); }
    @Override public String toString() { return "HeisenbergFock(E<="+cutoff+",c="+coefficients+")"; }
}
