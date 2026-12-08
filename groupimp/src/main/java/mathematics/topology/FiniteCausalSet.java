package mathematics.topology;

import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.function.BiFunction;

/**
 * A finite causal set: a finite set with a reflexive, antisymmetric, transitive order.
 *
 * <p>Local finiteness is automatic for a finite carrier. The implementation derives the
 * order-theoretic observables used by causal-set theory directly from the relation:
 * intervals, relations, links, k-chains, the ordering fraction, and the Myrheim–Meyer
 * dimension estimate. It deliberately does not invent a dynamics: no discrete action is
* fixed by the repository's CCDR sources, so none is asserted here.</p>
 */
public final class FiniteCausalSet implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int size;
    private final boolean[][] order;

    private FiniteCausalSet(int size, boolean[][] order) {
        this.size = size;
        this.order = order;
    }

    /**
     * Builds a causal set from strict relations by taking the reflexive-transitive
     * closure. Rejects cycles, which would violate antisymmetry.
     */
    public static FiniteCausalSet fromStrictRelations(int size, int[][] strictPairs) {
        if (size < 0) throw new IllegalArgumentException("size must be non-negative");
        boolean[][] reachable = new boolean[size][size];
        for (int i = 0; i < size; i++) reachable[i][i] = true;
        for (int[] pair : strictPairs) {
            if (pair.length != 2) throw new IllegalArgumentException("pairs must have length 2");
            int from = pair[0], to = pair[1];
            if (from < 0 || from >= size || to < 0 || to >= size) {
                throw new IllegalArgumentException("relation index out of range");
            }
            if (from == to) throw new IllegalArgumentException("a strict relation cannot be reflexive");
            reachable[from][to] = true;
        }
        // Floyd-Warshall transitive closure.
        for (int k = 0; k < size; k++) {
            for (int i = 0; i < size; i++) {
                if (!reachable[i][k]) continue;
                for (int j = 0; j < size; j++) {
                    if (reachable[k][j]) reachable[i][j] = true;
                }
            }
        }
        for (int i = 0; i < size; i++) {
            if (!reachable[i][i]) throw new IllegalStateException("reflexivity failed");
        }
        // Antisymmetry: the only mutual relation is equality.
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (reachable[i][j] && reachable[j][i]) {
                    throw new IllegalArgumentException("cycle between " + i + " and " + j
                            + " violates antisymmetry");
                }
            }
        }
        return new FiniteCausalSet(size, reachable);
    }

    public static FiniteCausalSet chain(int size) {
        List<int[]> pairs = new ArrayList<int[]>();
        for (int i = 0; i + 1 < size; i++) pairs.add(new int[]{i, i + 1});
        return fromStrictRelations(size, pairs.toArray(new int[0][]));
    }

    public static FiniteCausalSet antichain(int size) {
        return fromStrictRelations(size, new int[0][]);
    }

    /** Product order on a width x height grid, with index (row * width + column). */
    public static FiniteCausalSet productGrid(int width, int height) {
        List<int[]> pairs = new ArrayList<int[]>();
        for (int r1 = 0; r1 < height; r1++) {
            for (int c1 = 0; c1 < width; c1++) {
                for (int r2 = 0; r2 < height; r2++) {
                    for (int c2 = 0; c2 < width; c2++) {
                        if ((r1 < r2 && c1 <= c2) || (r1 <= r2 && c1 < c2)) {
                            pairs.add(new int[]{r1 * width + c1, r2 * width + c2});
                        }
                    }
                }
            }
        }
        return fromStrictRelations(width * height, pairs.toArray(new int[0][]));
    }

    /**
     * The discrete 1+1 Minkowski causal diamond of radius r: points (t,x) with
     * t = 0..2r and x = -t, -t+2, ..., t, ordered by t' &gt;= t and |x'-x| &lt;= t'-t.
     */
    public static FiniteCausalSet causalDiamond(int radius) {
        List<int[]> points = new ArrayList<int[]>();
        for (int t = 0; t <= 2 * radius; t++) {
            for (int x = -t; x <= t; x += 2) points.add(new int[]{t, x});
        }
        List<int[]> pairs = new ArrayList<int[]>();
        for (int i = 0; i < points.size(); i++) {
            for (int j = 0; j < points.size(); j++) {
                if (i == j) continue;
                int t1 = points.get(i)[0], x1 = points.get(i)[1];
                int t2 = points.get(j)[0], x2 = points.get(j)[1];
                if (t2 >= t1 && Math.abs(x2 - x1) <= t2 - t1) pairs.add(new int[]{i, j});
            }
        }
        return fromStrictRelations(points.size(), pairs.toArray(new int[0][]));
    }

    /**
     * Task113/P2,P5: rational Betti numbers of the ORDER COMPLEX (nerve of the
     * strict order: k-simplices are (k+1)-element chains). This is a native
     * order-theoretic object; no CDT foliation or cell structure is imported.
     * Entry k is dim H_k(Delta(C);Q), for k up to the longest chain length minus one.
     */
    public int[] orderComplexBettiNumbers() {
        List<List<int[]>> simplices = new ArrayList<List<int[]>>();
        List<int[]> current = new ArrayList<int[]>();
        for (int a = 0; a < size; a++) current.add(new int[]{a});
        while (!current.isEmpty()) {
            simplices.add(current);
            List<int[]> next = new ArrayList<int[]>();
            for (int[] chain : current) for (int b = 0; b < size; b++) if (precedes(chain[chain.length - 1], b)) {
                int[] longer = Arrays.copyOf(chain, chain.length + 1); longer[chain.length] = b; next.add(longer);
            }
            current = next;
        }
        int top = simplices.size();
        int[] ranks = new int[top + 1];
        for (int k = 1; k < top; k++) {
            List<int[]> rows = simplices.get(k - 1), cols = simplices.get(k);
            java.util.Map<String, Integer> index = new java.util.HashMap<String, Integer>();
            for (int i = 0; i < rows.size(); i++) index.put(Arrays.toString(rows.get(i)), i);
            Rational[][] m = new Rational[rows.size()][cols.size()];
            for (Rational[] row : m) Arrays.fill(row, Rational.ZERO);
            for (int c = 0; c < cols.size(); c++) {
                int[] chain = cols.get(c);
                for (int omit = 0; omit < chain.length; omit++) {
                    int[] face = new int[chain.length - 1]; int cursor = 0;
                    for (int v = 0; v < chain.length; v++) if (v != omit) face[cursor++] = chain[v];
                    m[index.get(Arrays.toString(face))][c] = Rational.of(omit % 2 == 0 ? 1 : -1);
                }
            }
            ranks[k] = new mathematics.linear.RationalMatrix(m).rank();
        }
        int[] betti = new int[top];
        for (int k = 0; k < top; k++) betti[k] = simplices.get(k).size() - ranks[k] - ranks[k + 1];
        return betti;
    }

    /**
     * Task117/P2,P5: the 2-dimensional order of a permutation (a sprinkling into a 1+1
     * causal diamond written in light-cone coordinates (i, p[i])): i precedes j iff
     * i &lt; j and p[i] &lt; p[j]. Strict, transitive by construction.
     */
    public static FiniteCausalSet twoDimensionalOrder(int[] permutation) {
        int n=permutation.length; boolean[] seen=new boolean[n];
        for(int x:permutation) { if(x<0 || x>=n || seen[x]) throw new IllegalArgumentException("permutation of 0..n-1 required"); seen[x]=true; }
        List<int[]> pairs=new ArrayList<int[]>();
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(permutation[i]<permutation[j]) pairs.add(new int[]{i,j});
        return fromStrictRelations(n,pairs.toArray(new int[0][]));
    }

    /**
     * Task117: f-vector of the order complex; entry k is the number of (k+1)-element
     * chains. With a uniform on-site fibre of multiplicity m the chain-parity index of any
     * odd operator is m * sum_k (-1)^k c_k = m * chi(Delta(C)) (rank-nullity).
     */
    public long[] orderComplexChainCounts() {
        long[] current=new long[size]; Arrays.fill(current,1L);
        List<Long> counts=new ArrayList<Long>();
        while(true) {
            long total=0; for(long x:current) total+=x;
            if(total==0) break;
            counts.add(total);
            long[] next=new long[size];
            for(int a=0;a<size;a++) if(current[a]!=0) for(int b=0;b<size;b++) if(precedes(a,b)) next[b]=Math.addExact(next[b],current[a]);
            current=next;
        }
        long[] out=new long[counts.size()]; for(int k=0;k<out.length;k++) out[k]=counts.get(k);
        return out;
    }

    /**
     * Task121/P2,P5: EXACT first and second moments of chi(Delta(P)) for the uniformly random
     * permutation (2-dimensional) order on N elements, N=1..nMax. Rows [N, E chi, E chi^2, Var chi, a_N].
     * Derivation: E chi^2 = sum_{S,T chains} (-1)^{|S|+|T|} P(S,T both chains). For U=S cup T with
     * |U|=u, label each element S-only, T-only or both; the union of the two chains is two chains
     * glued at the common elements, so its linear extensions number prod_i C(a_i+b_i,a_i) over the
     * segments between common elements. Hence E chi^2 = sum_u C(N,u) a_u/u! with
     * sum_u a_u x^u = s/(1-x s) - 2/(1+x) + 1, s=(1+4x)^{-1/2} = sum_k (-1)^k C(2k,k) x^k.
     * Coefficients are computed by the exact recurrence A_u = s_u + sum_k s_k A_{u-1-k}.
     * Asymptotics (proved in TASK119_PLUS_MATHEMATICAL_RESULTS.md, not used here):
     * E chi^2 = L_N(2-sqrt5)/sqrt5 + O(1), so Var chi grows like N^{-1/4} exp(2 sqrt((sqrt5-2)N)).
     */
    public static mathematics.linear.RationalMatrix randomOrderEulerMoments(int nMax) {
        if(nMax<1) throw new IllegalArgumentException("nMax >= 1 required");
        java.math.BigInteger[] sk=new java.math.BigInteger[nMax+1],big=new java.math.BigInteger[nMax+1],a=new java.math.BigInteger[nMax+1];
        java.math.BigInteger c=java.math.BigInteger.ONE;
        for(int k=0;k<=nMax;k++) { sk[k]=(k%2==0)?c:c.negate(); c=c.multiply(java.math.BigInteger.valueOf(2L*(2*k+1))).divide(java.math.BigInteger.valueOf(k+1)); }
        for(int u=0;u<=nMax;u++) { java.math.BigInteger t=sk[u]; for(int k=0;k<u;k++) t=t.add(sk[k].multiply(big[u-1-k])); big[u]=t;
            a[u]=t.subtract(java.math.BigInteger.valueOf(u%2==0?2:-2)); if(u==0) a[u]=a[u].add(java.math.BigInteger.ONE); }
        Rational[][] out=new Rational[nMax][5];
        for(int n=1;n<=nMax;n++) {
            Rational e1=Rational.ZERO,e2=Rational.ZERO; java.math.BigInteger binom=java.math.BigInteger.ONE,fact=java.math.BigInteger.ONE;
            for(int u=1;u<=n;u++) {
                binom=binom.multiply(java.math.BigInteger.valueOf(n-u+1)).divide(java.math.BigInteger.valueOf(u)); fact=fact.multiply(java.math.BigInteger.valueOf(u));
                Rational term=new Rational(binom,fact);
                e1=(u%2==1)?e1.add(term):e1.subtract(term);
                e2=e2.add(term.multiply(Rational.of(a[u])));
            }
            out[n-1]=new Rational[]{Rational.of(n),e1,e2,e2.subtract(e1.multiply(e1)),Rational.of(a[n])};
        }
        return new mathematics.linear.RationalMatrix(out);
    }
    /** Task121 control: chi(Delta) of this order from its own chain counts. */
    public long orderComplexEuler() { long[] c=orderComplexChainCounts(); long chi=0; for(int k=0;k<c.length;k++) chi+=(k%2==0?1:-1)*c[k]; return chi; }

    public int size() { return size; }

    /** Non-strict order, including equality. */
    public boolean related(int a, int b) {
        check(a); check(b);
        return order[a][b];
    }

    /** Strict order. */
    public boolean precedes(int a, int b) {
        return a != b && related(a, b);
    }

    public int relationCount() {
        int count = 0;
        for (int a = 0; a < size; a++) {
            for (int b = 0; b < size; b++) {
                if (precedes(a, b)) count++;
            }
        }
        return count;
    }

    /** Ordering fraction r = 2R / (n(n-1)); 0 for fewer than two elements. */
    public Rational orderingFraction() {
        if (size < 2) return Rational.ZERO;
        return Rational.of(2L * relationCount(), (long) size * (size - 1));
    }

    public double dimensionEstimate() {
        Rational fraction = orderingFraction();
        double value = fraction.numerator().doubleValue() / fraction.denominator().doubleValue();
        return MyrheimMeyerDimension.dimensionFromOrderingFraction(value);
    }

    public BitSet interval(int a, int b) {
        check(a); check(b);
        BitSet result = new BitSet(size);
        for (int z = 0; z < size; z++) {
            if (order[a][z] && order[z][b]) result.set(z);
        }
        return result;
    }

    public int intervalSize(int a, int b) {
        return interval(a, b).cardinality();
    }

    /** A link is a strict relation with no element strictly between its endpoints. */
    public boolean isLink(int a, int b) {
        return precedes(a, b) && intervalSize(a, b) == 2;
    }

    public int linkCount() {
        int count = 0;
        for (int a = 0; a < size; a++) {
            for (int b = 0; b < size; b++) {
                if (isLink(a, b)) count++;
            }
        }
        return count;
    }

    /**
     * Number of strictly ordered k-chains (ordered sequences x1 &lt; ... &lt; xk).
     * For k = 2 this equals the relation count.
     */
    public long chainCount(int length) {
        if (length <= 0) return 0;
        long[] ending = new long[size];
        Arrays.fill(ending, 1L); // one chain of length 1 ending at each element
        if (length == 1) return size;
        for (int step = 2; step <= length; step++) {
            long[] next = new long[size];
            for (int to = 0; to < size; to++) {
                long total = 0;
                for (int from = 0; from < size; from++) {
                    if (precedes(from, to)) total += ending[from];
                }
                next[to] = total;
            }
            ending = next;
        }
        long total = 0;
        for (long value : ending) total += value;
        return total;
    }

    /** All maximal chains, as index lists; used for exact structural checks. */
    public List<List<Integer>> maximalChains() {
        List<List<Integer>> chains = new ArrayList<List<Integer>>();
        for (int start = 0; start < size; start++) {
            extend(start, new ArrayList<Integer>(), chains);
        }
        return Collections.unmodifiableList(chains);
    }

    private void extend(int current, List<Integer> prefix, List<List<Integer>> chains) {
        List<Integer> path = new ArrayList<Integer>(prefix);
        path.add(current);
        boolean maximal = true;
        for (int next = 0; next < size; next++) {
            if (precedes(current, next)) {
                maximal = false;
                extend(next, path, chains);
            }
        }
        if (maximal) chains.add(Collections.unmodifiableList(path));
    }

    /** True when the order is a total order. */
    public boolean isChain() {
        for (int a = 0; a < size; a++) {
            for (int b = 0; b < size; b++) {
                if (a != b && !related(a, b) && !related(b, a)) return false;
            }
        }
        return true;
    }

    /** True when no two distinct elements are related. */
    public boolean isAntichain() {
        return relationCount() == 0;
    }

    private void check(int index) {
        if (index < 0 || index >= size) throw new IllegalArgumentException("index out of range");
    }

    /** Placeholder for future dynamics rules. */
    public Rational applyDynamics(int a, int b) {
        if (order[a][b]) return Rational.ONE;
        return Rational.ZERO;
    }

    public void setDynamicsRule(BiFunction<Integer, Integer, Integer> rule) {
        // Placeholder for future dynamics rules
    }
    // ===================== Session 16 (Tasks140/141): Pauli-Jordan / Johnston Z2 index on 2D orders =====================
    /** Skew Pauli-Jordan matrix A=C-C^T, C the causal matrix (C_xy=1 iff x precedes y). In 1+1 dimensions
     * Johnston's retarded propagator is K_R=C/2, so i Delta = i(K_R-K_A) = (i/2) A. */
    public mathematics.linear.RationalMatrix pauliJordanSkewMatrix() {
        Rational[][] a=new Rational[size][size];
        for(int i=0;i<size;i++) for(int j=0;j<size;j++) a[i][j]=precedes(i,j)?Rational.ONE:(precedes(j,i)?Rational.of(-1):Rational.ZERO);
        return new mathematics.linear.RationalMatrix(a);
    }
    /** Exact Pfaffian of A (0 for odd size): the Z2 class-D index candidate sign Pf(i Delta). Recursive skew Schur
     * complement Pf(A)=a_{01} Pf(A_22 - A_21 A_11^{-1} A_12) with a pivot swap (sign change). */
    public Rational pauliJordanPfaffian() { return skewPfaffian(pauliJordanSkewMatrix()); }
    public static Rational skewPfaffian(mathematics.linear.RationalMatrix m) {
        int n=m.rows(); if(n%2==1) return Rational.ZERO;
        Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=m.get(i,j);
        Rational pf=Rational.ONE;
        for(int k=0;k<n;k+=2) {
            int p=-1; for(int j=k+1;j<n;j++) if(a[k][j].signum()!=0) { p=j; break; }
            if(p<0) return Rational.ZERO;
            if(p!=k+1) { Rational[] t=a[p]; a[p]=a[k+1]; a[k+1]=t; for(Rational[] r:a) { Rational x=r[p]; r[p]=r[k+1]; r[k+1]=x; } pf=pf.negate(); }
            Rational piv=a[k][k+1]; pf=pf.multiply(piv);
            for(int i=k+2;i<n;i++) for(int j=k+2;j<n;j++) {
                Rational corr=a[i][k+1].multiply(a[k][j]).subtract(a[i][k].multiply(a[k+1][j]));
                if(corr.signum()!=0) a[i][j]=a[i][j].subtract(corr.divide(piv)); }
        }
        return pf;
    }
    /** Task140/141 (P2 exact enumeration, N<=8): distribution of Pf(A) and dim ker A over ALL N! uniformly random 2D orders.
     * Rows [N, #Pf=+1, #Pf=-1, #Pf=0, E Pf, E dim ker A, flag E Pf = 2^{-N/2} (even N; E Pf = 0 for odd N),
     *       flag P(Pf != 0) = 2/(N+2) (even N; = 0 for odd N), flag Pf in {-1,0,1} for every order].
     * Theorem T140.1 (P4): E Pf = 2^{-N/2} for even N (each perfect matching survives iff its N/2 disjoint pairs are all
     * increasing, probability 2^{-N/2} independently, and the all-ones Pfaffian is 1). P(invertible)=2/(N+2) is a P2 conjecture. */
    public static mathematics.linear.RationalMatrix pauliJordanPfaffianDistribution(int nMax) {
        if(nMax<1 || nMax>8) throw new IllegalArgumentException("1<=N<=8");
        Rational[][] out=new Rational[nMax][9];
        for(int n=1;n<=nMax;n++) {
            long[] c=new long[3]; long kerSum=0,total=0; boolean unit=true;
            int[] p=new int[n]; for(int i=0;i<n;i++) p[i]=i;
            do { FiniteCausalSet s=twoDimensionalOrder(p); mathematics.linear.RationalMatrix a=s.pauliJordanSkewMatrix(); Rational pf=skewPfaffian(a);
                 if(pf.equals(Rational.ONE)) c[0]++; else if(pf.equals(Rational.of(-1))) c[1]++; else if(pf.signum()==0) c[2]++; else unit=false;
                 kerSum+=(pf.signum()!=0)?0:(n-a.rank()); total++;
            } while(nextPermutation(p));
            Rational ePf=Rational.of(c[0]-c[1],total),eKer=Rational.of(kerSum,total);
            boolean mean=n%2==0?ePf.equals(new Rational(java.math.BigInteger.ONE,java.math.BigInteger.valueOf(2).pow(n/2))):ePf.signum()==0;
            boolean inv=n%2==0?Rational.of(c[0]+c[1],total).equals(Rational.of(2,n+2)):(c[0]+c[1]==0);
            out[n-1]=new Rational[]{Rational.of(n),Rational.of(c[0]),Rational.of(c[1]),Rational.of(c[2]),ePf,eKer,mean?Rational.ONE:Rational.ZERO,inv?Rational.ONE:Rational.ZERO,unit?Rational.ONE:Rational.ZERO};
        }
        return new mathematics.linear.RationalMatrix(out);
    }
    private static boolean nextPermutation(int[] p) {
        int i=p.length-2; while(i>=0 && p[i]>=p[i+1]) i--; if(i<0) return false;
        int j=p.length-1; while(p[j]<=p[i]) j--; int t=p[i]; p[i]=p[j]; p[j]=t;
        for(int a=i+1,b=p.length-1;a<b;a++,b--) { t=p[a]; p[a]=p[b]; p[b]=t; } return true;
    }
}
