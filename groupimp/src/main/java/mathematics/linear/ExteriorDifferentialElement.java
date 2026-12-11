package mathematics.linear;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Element of a finite exterior DGA with configured degree+1 derivation; all generators have degree one. */
public final class ExteriorDifferentialElement implements Serializable {
    private static final long serialVersionUID=1L;
    private final List<RationalExterior> images;
    private final RationalExterior value;
    public ExteriorDifferentialElement(List<RationalExterior> images,RationalExterior value) {
        Objects.requireNonNull(images); this.value=Objects.requireNonNull(value); int n=value.dimension();
        if(n>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Exterior DGA limited to 8 generators");
        if(images.size()!=n) throw MathFailure.invalid("One differential image per exterior generator required");
        List<RationalExterior> copy=new ArrayList<>();
        for(RationalExterior a:images) {
            if(a.dimension()!=n||!a.equals(a.grade(2))) throw MathFailure.invalid("Differential generator images must have degree two in the same space"); copy.add(a);
        }
        this.images=Collections.unmodifiableList(copy);
        for(RationalExterior a:copy) if(!differentiate(a).isZero()) throw MathFailure.invalid("Differential square is nonzero on a generator (CE Jacobi obstruction)");
    }
    private ExteriorDifferentialElement(ExteriorDifferentialElement context,RationalExterior a) { images=context.images; value=a; }
    public RationalExterior value() { return value; }
    public List<RationalExterior> generatorImages() { return images; }
    private ExteriorDifferentialElement with(RationalExterior a) { return new ExteriorDifferentialElement(this,a); }
    private void compatible(ExteriorDifferentialElement b) {
        if(!images.equals(b.images)) throw MathFailure.undefined("Exterior DGA differentials differ");
    }
    public ExteriorDifferentialElement add(ExteriorDifferentialElement b) { compatible(b); return with(value.add(b.value)); }
    public ExteriorDifferentialElement multiply(ExteriorDifferentialElement b) { compatible(b); return with(value.wedge(b.value)); }
    public ExteriorDifferentialElement scale(Rational r) { return with(value.scale(r)); }
    public ExteriorDifferentialElement grade(int k) { return with(value.grade(k)); }
    public ExteriorDifferentialElement differential() { return with(differentiate(value)); }
    private RationalExterior differentiate(RationalExterior a) {
        RationalExterior out=RationalExterior.zero(a.dimension());
        for(Map.Entry<Integer,Rational> t:a.coefficients().entrySet()) {
            int mask=t.getKey(),position=0;
            for(int rem=mask;rem!=0;rem&=rem-1) {
                int bit=Integer.lowestOneBit(rem),lower=mask&(bit-1),upper=mask&~(bit|(bit-1));
                RationalExterior l=new RationalExterior(a.dimension(),Collections.singletonMap(lower,t.getValue().multiply(Rational.of(position%2==0?1:-1))));
                RationalExterior r=new RationalExterior(a.dimension(),Collections.singletonMap(upper,Rational.ONE));
                out=out.add(l.wedge(images.get(Integer.numberOfTrailingZeros(bit))).wedge(r)); position++;
            }
        }
        return out;
    }
    public List<ExteriorDifferentialElement> basis(int degree) {
        if(degree<0) return Collections.emptyList();
        List<ExteriorDifferentialElement> out=new ArrayList<>();
        for(int mask=0;mask<(1<<value.dimension());mask++) if(Integer.bitCount(mask)==degree)
            out.add(with(new RationalExterior(value.dimension(),Collections.singletonMap(mask,Rational.ONE))));
        return out;
    }
    private RationalMatrix columnMatrix(List<RationalExterior> columns) {
        int size=1<<value.dimension(); Rational[][] a=new Rational[size][Math.max(1,columns.size())];
        for(int i=0;i<size;i++) for(int j=0;j<a[i].length;j++) a[i][j]=j<columns.size()?columns.get(j).coefficients().getOrDefault(i,Rational.ZERO):Rational.ZERO;
        return new RationalMatrix(a);
    }
    /** Independent cocycle representatives supplementing im d inside ker d in the requested degree. */
    public List<ExteriorDifferentialElement> cohomologyRepresentatives(int degree) {
        List<ExteriorDifferentialElement> domain=basis(degree); if(domain.isEmpty()) return Collections.emptyList();
        List<RationalExterior> diffs=new ArrayList<>(); for(ExteriorDifferentialElement e:domain) diffs.add(e.differential().value);
        List<RationalVector> kernel=columnMatrix(diffs).nullspace();
        List<RationalExterior> span=new ArrayList<>(); for(ExteriorDifferentialElement e:basis(degree-1)) span.add(e.differential().value);
        int rank=columnMatrix(span).rank(); List<ExteriorDifferentialElement> out=new ArrayList<>();
        for(RationalVector v:kernel) {
            RationalExterior cocycle=RationalExterior.zero(value.dimension());
            for(int i=0;i<domain.size();i++) cocycle=cocycle.add(domain.get(i).value.scale(v.get(i)));
            span.add(cocycle); int next=columnMatrix(span).rank();
            if(next>rank) { out.add(with(cocycle)); rank=next; } else span.remove(span.size()-1);
        }
        return out;
    }
    public boolean isBoundary() {
        List<RationalExterior> span=new ArrayList<>();
        for(int k=0;k<value.dimension();k++) for(ExteriorDifferentialElement e:basis(k)) span.add(e.differential().value);
        int rank=columnMatrix(span).rank(); span.add(value); return rank==columnMatrix(span).rank();
    }
    @Override public boolean equals(Object o) { return o instanceof ExteriorDifferentialElement&&images.equals(((ExteriorDifferentialElement)o).images)&&value.equals(((ExteriorDifferentialElement)o).value); }
    @Override public int hashCode() { return Objects.hash(images,value); }
    @Override public String toString() { return "ExteriorDGA(d="+images+",value="+value+")"; }
}
