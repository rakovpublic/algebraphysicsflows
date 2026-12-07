package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.io.Serializable;
import java.util.*;

/** Exact rational invariant-subspace splitting, NOT a commutant-as-decomposition shortcut.
 * Splits using eigenspaces of commuting endomorphisms when a complete rational
 * eigenbasis exists. Unsplit blocks are not automatically called irreducible.
 * Completeness of a rational irreducible decomposition is deliberately not claimed.
 */
public final class DAOJointModuleDecomposition implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Status { MATHEMATICALLY_VERIFIED, UNRESOLVED }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final List<RationalMatrix> subspaces;
        public final List<Status> irreducibility;
        public final boolean invarianceVerified, directSumVerified;
        public final String field="Q";
        private Result(List<RationalMatrix> spaces,List<Status> statuses,boolean invariant,boolean direct) {
            subspaces=Collections.unmodifiableList(new ArrayList<>(spaces));
            irreducibility=Collections.unmodifiableList(new ArrayList<>(statuses));
            invarianceVerified=invariant; directSumVerified=direct;
        }
        public Status status() {
            return invarianceVerified && directSumVerified && !irreducibility.contains(Status.UNRESOLVED)
                    ? Status.MATHEMATICALLY_VERIFIED : Status.UNRESOLVED;
        }
    }
    private final List<RationalMatrix> generators;
    private final int dimension;
    private transient Result cached;
    public DAOJointModuleDecomposition(List<RationalMatrix> generators) {
        if(generators==null || generators.isEmpty()) throw new IllegalArgumentException("Supply a nonempty list of square representation matrices");
        dimension=generators.get(0).rows();
        List<RationalMatrix> copy=new ArrayList<>();
        for(RationalMatrix g:generators) {
            if(g==null || g.rows()!=dimension || g.columns()!=dimension) throw new IllegalArgumentException("Generator shapes differ");
            copy.add(g);
        }
        this.generators=Collections.unmodifiableList(copy);
    }
    public int getDimension() { return dimension; }
    public List<RationalMatrix> generators() { return generators; }
    /** Solve DG-GD=0, with row-major unknowns; verify every returned operator. */
    public List<RationalMatrix> commutant() { return commutant(generators); }
    public static List<RationalMatrix> commutant(List<RationalMatrix> gs) {
        if(gs==null || gs.isEmpty()) throw new IllegalArgumentException("At least one generator is required");
        int n=gs.get(0).rows();
        Rational[][] equations=new Rational[gs.size()*n*n][n*n]; int row=0;
        for(RationalMatrix g:gs) {
            if(g.rows()!=n || g.columns()!=n) throw new IllegalArgumentException("Square equally sized generators required");
            for(int r=0;r<n;r++) for(int c=0;c<n;c++) {
                Rational[] eq=equations[row++]; Arrays.fill(eq,Rational.ZERO);
                for(int k=0;k<n;k++) {
                    eq[r*n+k]=eq[r*n+k].add(g.get(k,c));
                    eq[k*n+c]=eq[k*n+c].subtract(g.get(r,k));
                }
            }
        }
        List<RationalMatrix> result=new ArrayList<>();
        for(RationalVector v:new RationalMatrix(equations).nullspace()) {
            Rational[][] a=new Rational[n][n];
            for(int r=0;r<n;r++) for(int c=0;c<n;c++) a[r][c]=v.get(r*n+c);
            RationalMatrix d=new RationalMatrix(a);
            for(RationalMatrix g:gs) if(!d.multiply(g).equals(g.multiply(d))) throw new IllegalStateException("Commutant verification failed");
            result.add(d);
        }
        return Collections.unmodifiableList(result);
    }
    public synchronized Result analyze() {
        if(cached!=null) return cached;
        List<RationalMatrix> spaces=new ArrayList<>();
        split(RationalMatrix.identity(dimension),spaces);
        List<Status> statuses=new ArrayList<>();
        for(RationalMatrix w:spaces) {
            if(!isInvariant(w)) throw new IllegalStateException("Computed subspace is not invariant");
            List<RationalMatrix> local=restricted(w);
            // Full matrix algebra generation is a sufficient, field-explicit simplicity certificate.
            boolean simple=w.columns()==1 || (commutant(local).size()==1 && generatesFullMatrixAlgebra(local));
            // A positive adjoint argument can also certify real/rational simplicity
            // when the commutant is C or H rather than scalar. False is inconclusive.
            if(!simple) simple=new DAOJointModuleDecomposition(local)
                    .positiveMetricIrreducibilityCertificate(w.transpose().multiply(w)).get(0,2).equals(Rational.ONE);
            statuses.add(simple?Status.MATHEMATICALLY_VERIFIED:Status.UNRESOLVED);
        }
        RationalMatrix all=concatenate(spaces);
        boolean direct=all.columns()==dimension && all.rank()==dimension;
        if(!direct) throw new IllegalStateException("Subspaces are not a direct sum of the input representation");
        cached=new Result(spaces,statuses,true,true); return cached;
    }
    public List<RationalMatrix> decompose() { return analyze().subspaces; }
    public List<Integer> getConstituentDimensions() {
        List<Integer> result=new ArrayList<>(); for(RationalMatrix w:decompose()) result.add(w.columns());
        return Collections.unmodifiableList(result);
    }
    public boolean isInvariant(RationalMatrix w) {
        if(w.rows()!=dimension || w.rank()!=w.columns()) return false;
        RationalMatrix left=leftInverse(w);
        for(RationalMatrix g:generators) {
            RationalMatrix gw=g.multiply(w);
            if(!w.multiply(left.multiply(gw)).equals(gw)) return false;
        }
        return true;
    }
    private List<RationalMatrix> restricted(RationalMatrix w) {
        RationalMatrix left=leftInverse(w); List<RationalMatrix> result=new ArrayList<>();
        for(RationalMatrix g:generators) result.add(left.multiply(g).multiply(w));
        return result;
    }
    /** Sufficient positive-form certificate, not a scalar-commutant shortcut.
     * G must be rational symmetric positive definite (exact Sylvester test).
     * Columns: adjoint-stable unital generator span, self-adjoint commutant
     * dimension, sufficient irreducibility. A zero last entry is INCONCLUSIVE.
     * A transpose-stable generated algebra would suffice; span stability is the
     * deliberately stronger executable hypothesis, avoiding a complete algebra solve.
     */
    public RationalMatrix positiveMetricIrreducibilityCertificate(RationalMatrix metric) {
        int n=dimension;
        if(metric.rows()!=n || metric.columns()!=n || !metric.equals(metric.transpose()))
            throw mathematics.core.MathFailure.invalid("Symmetric metric of the representation dimension required");
        for(int k=1;k<=n;k++) {
            Rational[][] leading=new Rational[k][k];
            for(int i=0;i<k;i++) for(int j=0;j<k;j++) leading[i][j]=metric.get(i,j);
            if(new RationalMatrix(leading).determinant().signum()<=0)
                throw mathematics.core.MathFailure.invalid("Positive definite rational metric required");
        }
        List<RationalVector> span=new ArrayList<>(); span.add(flatten(RationalMatrix.identity(n)));
        for(RationalMatrix g:generators) span.add(flatten(g));
        int rank=columns(span).rank(); RationalMatrix inverse=metric.inverse(); boolean stable=true;
        for(RationalMatrix g:generators) {
            List<RationalVector> augmented=new ArrayList<>(span);
            augmented.add(flatten(inverse.multiply(g.transpose()).multiply(metric)));
            if(columns(augmented).rank()!=rank) stable=false;
        }
        List<RationalMatrix> cs=commutant(); Rational[][] eq=new Rational[n*n][cs.size()];
        for(int j=0;j<cs.size();j++) {
            RationalMatrix skew=metric.multiply(cs.get(j)).subtract(cs.get(j).transpose().multiply(metric));
            for(int r=0;r<n;r++) for(int c=0;c<n;c++) eq[r*n+c][j]=skew.get(r,c);
        }
        int symmetricDimension=cs.size()-new RationalMatrix(eq).rank();
        boolean sufficient=stable && symmetricDimension==1;
        return new RationalMatrix(new Rational[][]{{stable?Rational.ONE:Rational.ZERO,Rational.of(symmetricDimension),sufficient?Rational.ONE:Rational.ZERO}});
    }
    private static RationalMatrix leftInverse(RationalMatrix w) { return w.transpose().multiply(w).inverse().multiply(w.transpose()); }
    private void split(RationalMatrix w,List<RationalMatrix> result) {
        if(w.columns()==1) { result.add(w); return; }
        for(RationalMatrix c:commutant(restricted(w))) {
            List<RationalMatrix> pieces=new ArrayList<>(); int count=0;
            for(Rational lambda:c.rationalEigenvalues()) {
                List<RationalVector> eig=c.eigenspace(lambda);
                if(!eig.isEmpty()) { RationalMatrix b=columns(eig); pieces.add(b); count+=b.columns(); }
            }
            if(pieces.size()>1 && count==w.columns() && concatenate(pieces).rank()==count) {
                for(RationalMatrix piece:pieces) split(w.multiply(piece),result);
                return;
            }
        }
        result.add(w); // valid invariant block; irreducibility still needs a certificate
    }
    private static boolean generatesFullMatrixAlgebra(List<RationalMatrix> gs) {
        int n=gs.get(0).rows(); List<RationalMatrix> basis=new ArrayList<>(); basis.add(RationalMatrix.identity(n));
        for(int head=0;head<basis.size();head++) for(RationalMatrix g:gs) {
            RationalMatrix candidate=g.multiply(basis.get(head));
            List<RationalVector> vectors=new ArrayList<>(); for(RationalMatrix b:basis) vectors.add(flatten(b));
            vectors.add(flatten(candidate));
            if(columns(vectors).rank()>basis.size()) basis.add(candidate);
            if(basis.size()==n*n) return true;
        }
        return false;
    }
    private static RationalVector flatten(RationalMatrix a) {
        Rational[] v=new Rational[a.rows()*a.columns()];
        for(int r=0;r<a.rows();r++) for(int c=0;c<a.columns();c++) v[r*a.columns()+c]=a.get(r,c);
        return new RationalVector(v);
    }
    private static RationalMatrix columns(List<RationalVector> vs) {
        Rational[][] a=new Rational[vs.get(0).dimension()][vs.size()];
        for(int j=0;j<vs.size();j++) for(int i=0;i<a.length;i++) a[i][j]=vs.get(j).get(i);
        return new RationalMatrix(a);
    }
    private static RationalMatrix concatenate(List<RationalMatrix> blocks) {
        int n=blocks.get(0).rows(), width=0; for(RationalMatrix b:blocks) width+=b.columns();
        Rational[][] a=new Rational[n][width]; int offset=0;
        for(RationalMatrix b:blocks) { for(int r=0;r<n;r++) for(int c=0;c<b.columns();c++) a[r][offset+c]=b.get(r,c); offset+=b.columns(); }
        return new RationalMatrix(a);
    }
}
