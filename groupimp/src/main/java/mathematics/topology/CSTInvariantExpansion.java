package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/** Exact finite ORDER observables; no triangulation assumptions or continuum claims.
 * Legacy matrix input means one Boolean generating-relation matrix; closure is explicit.
 */
public final class CSTInvariantExpansion {
    private final FiniteCausalSet order;
    public CSTInvariantExpansion(FiniteCausalSet order) { this.order=Objects.requireNonNull(order); }
    public CSTInvariantExpansion(List<RationalMatrix> relations) { this(fromMatrices(relations)); }
    static FiniteCausalSet fromMatrices(List<RationalMatrix> relations) {
        if(relations==null || relations.size()!=1) throw new IllegalArgumentException("Supply exactly one Boolean generating-relation matrix or a FiniteCausalSet");
        RationalMatrix a=relations.get(0); if(a.rows()!=a.columns()) throw new IllegalArgumentException("Relation must be square");
        List<int[]> pairs=new ArrayList<>();
        for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) {
            if(!a.get(i,j).equals(Rational.ZERO) && !a.get(i,j).equals(Rational.ONE)) throw new IllegalArgumentException("Relation entries must be 0 or 1");
            if(i!=j && a.get(i,j).equals(Rational.ONE)) pairs.add(new int[]{i,j});
        }
        return FiniteCausalSet.fromStrictRelations(a.rows(),pairs.toArray(new int[0][]));
    }
    /** Histogram[k] counts comparable endpoint pairs with exactly k STRICT interior points. */
    public List<Rational> computeIntervalAbundance() {
        long[] counts=new long[order.size()+1];
        for(int i=0;i<order.size();i++) for(int j=0;j<order.size();j++) if(order.precedes(i,j)) counts[order.intervalSize(i,j)-2]++;
        List<Rational> result=new ArrayList<>(); for(long count:counts) result.add(Rational.of(count));
        return Collections.unmodifiableList(result);
    }
    public int computeLongestChain() {
        int n=order.size(); Integer[] vertices=new Integer[n]; final int[] ancestors=new int[n];
        for(int j=0;j<n;j++) { vertices[j]=j; for(int i=0;i<n;i++) if(order.precedes(i,j)) ancestors[j]++; }
        Arrays.sort(vertices,Comparator.comparingInt(x->ancestors[x]));
        int[] length=new int[n]; int longest=0;
        for(int j:vertices) {
            length[j]=1;
            for(int i=0;i<n;i++) if(order.precedes(i,j)) length[j]=Math.max(length[j],length[i]+1);
            longest=Math.max(longest,length[j]);
        }
        return longest;
    }
    /** One maximum antichain, as independent coordinate columns, obtained via Dilworth matching.
     * This is NOT an enumeration of every maximal or maximum antichain.
     */
    public List<RationalMatrix> computeAntichainStructure() {
        int n=order.size(); if(n==0) return Collections.emptyList();
        int[] right=new int[n]; Arrays.fill(right,-1);
        for(int i=0;i<n;i++) augment(i,new boolean[n],right);
        boolean[] matchedLeft=new boolean[n],zl=new boolean[n],zr=new boolean[n];
        for(int left:right) if(left>=0) matchedLeft[left]=true;
        ArrayDeque<Integer> queue=new ArrayDeque<>();
        for(int i=0;i<n;i++) if(!matchedLeft[i]) { zl[i]=true; queue.add(i); }
        while(!queue.isEmpty()) {
            int i=queue.remove();
            for(int j=0;j<n;j++) if(order.precedes(i,j) && right[j]!=i && !zr[j]) {
                zr[j]=true; if(right[j]>=0 && !zl[right[j]]) { zl[right[j]]=true; queue.add(right[j]); }
            }
        }
        List<Integer> antichain=new ArrayList<>(); for(int i=0;i<n;i++) if(zl[i] && !zr[i]) antichain.add(i);
        int matched=0; for(int i:right) if(i>=0) matched++;
        if(antichain.size()!=n-matched) throw new IllegalStateException("Dilworth certificate dimension mismatch");
        for(int i:antichain) for(int j:antichain) if(order.precedes(i,j)) throw new IllegalStateException("Not an antichain");
        Rational[][] a=new Rational[n][antichain.size()];
        for(int r=0;r<n;r++) for(int c=0;c<antichain.size();c++) a[r][c]=r==antichain.get(c)?Rational.ONE:Rational.ZERO;
        return Collections.singletonList(new RationalMatrix(a));
    }
    private boolean augment(int left,boolean[] visited,int[] match) {
        for(int j=0;j<order.size();j++) if(order.precedes(left,j) && !visited[j]) {
            visited[j]=true;
            if(match[j]<0 || augment(match[j],visited,match)) { match[j]=left; return true; }
        }
        return false;
    }
    public List<Rational> computeCurvatureEstimators() { throw MathFailure.undefined("UNRESOLVED: choose and justify an order-theoretic curvature estimator"); }
    /** Existing finite Myrheim-Meyer estimator; not an embedding/continuum proof. */
    public double computeDimensionEstimator() { return order.dimensionEstimate(); }
    public List<RationalMatrix> getCausalRelations() {
        int n=order.size(); if(n==0) return Collections.emptyList(); Rational[][] a=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=order.precedes(i,j)?Rational.ONE:Rational.ZERO;
        return Collections.singletonList(new RationalMatrix(a));
    }
    public int getCardinality() { return order.size(); }
}
