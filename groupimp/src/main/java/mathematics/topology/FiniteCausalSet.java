package mathematics.topology;

import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Random;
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
    // ===================== Session 18 (Tasks213-216): certified census, twin lemma, exact U(1)-gauged Pfaffian identity =====================
    private static final long PF_PRIME=2147483629L;
    /** Largest N for which the Hadamard bound (N-1)^{N/4} < PF_PRIME/2 certifies the symmetric lift (Session 19 correction of the stale 'N <= 40'). */
    public static final int PF_MAX_N=25;
    private static long modInverse(long a) { long r=1,b=Math.floorMod(a,PF_PRIME),e=PF_PRIME-2; while(e>0) { if((e&1)==1) r=r*b%PF_PRIME; b=b*b%PF_PRIME; e>>=1; } return r; }
    /** Pf(C - C^T) of the 2D order of the permutation, modulo PF_PRIME, lifted to (-p/2,p/2).
     * Exact lift (Session 19, Task242 correction): Hadamard gives |Pf A| = |det A|^{1/2} <= (N-1)^{N/4} (rows have N-1 entries of modulus 1),
     * and (N-1)^{N/4} < p/2 = 1073741814.5 holds for every even N <= 24 (23^6 = 148035889) but FAILS at N = 26 (25^{6.5} = 1220703125).
     * Odd N give Pf = 0 trivially, so the certified range is N <= 25; larger inputs are rejected (PF_MAX_N). The census itself uses N <= 11. */
    public static long modularTwoOrderPfaffian(int[] perm) {
        int n=perm.length; if(n>PF_MAX_N) throw new IllegalArgumentException("modular Pfaffian lift certified only for N <= "+PF_MAX_N+" ((N-1)^{N/4} < p/2)");
        if(n%2==1) return 0; long[][] a=new long[n][n];
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(perm[i]<perm[j]) { a[i][j]=1; a[j][i]=PF_PRIME-1; }
        long pf=1;
        for(int k=0;k<n;k+=2) {
            int j=-1; for(int c=k+1;c<n;c++) if(a[k][c]!=0) { j=c; break; }
            if(j<0) return 0;
            if(j!=k+1) { long[] t=a[j]; a[j]=a[k+1]; a[k+1]=t; for(long[] r:a) { long x=r[j]; r[j]=r[k+1]; r[k+1]=x; } pf=(PF_PRIME-pf)%PF_PRIME; }
            long piv=a[k][k+1]; pf=pf*piv%PF_PRIME; long pinv=modInverse(piv);
            for(int i=k+2;i<n;i++) { long x1=a[k+1][i],x0=a[k][i]; if(x1==0 && x0==0) continue;
                for(int c=k+2;c<n;c++) { long v=Math.floorMod(x1*a[k][c]-x0*a[k+1][c],PF_PRIME); if(v!=0) a[i][c]=(a[i][c]+v*pinv)%PF_PRIME; } }
        }
        return pf>PF_PRIME/2?pf-PF_PRIME:pf;
    }
    /** Task213/214 (P2 certified exact census + P4 twin lemma). For all N! permutations (uniform 2D orders, natural labelling):
     * exact Pf(A), A = C - C^T, by modular skew elimination with the Hadamard lift (no floating point).
     * Twin lemma (P4): if positions i,i+1 carry consecutive values p_{i+1}=p_i-1 (incomparable twins) the two rows of A coincide and Pf=0;
     * if p_{i+1}=p_i+1 (comparable twins) then row_i - row_{i+1} is the unit vector e_{i+1}, so Pf(A)=Pf(A with i,i+1 deleted) exactly.
     * Rows: [N, #Pf=+1, #Pf=-1, #Pf=0, flag #invertible = C_k (k!)^2 (N=2k; 0 for odd N), flag sum Pf = N!/2^k,
     *        flag Pf in {-1,0,1}, flag descent-twin => Pf=0, flag ascent-twin reduction exact, #permutations with no twin pair]. */
    public static mathematics.linear.RationalMatrix pauliJordanModularCensus(int n) {
        if(n<1 || n>11) throw new IllegalArgumentException("1<=N<=11");
        long plus=0,minus=0,zero=0; boolean unit=true,desc=true,asc=true; long noTwin=0;
        int[] p=new int[n]; for(int i=0;i<n;i++) p[i]=i;
        do { long pf=modularTwoOrderPfaffian(p);
            if(pf==1) plus++; else if(pf==-1) minus++; else if(pf==0) zero++; else unit=false;
            boolean twin=false;
            for(int i=0;i+1<n;i++) {
                if(p[i+1]==p[i]-1) { twin=true; desc&=pf==0; }
                if(p[i+1]==p[i]+1) { twin=true; int[] r=new int[n-2]; for(int j=0,q=0;j<n;j++) if(j!=i && j!=i+1) r[q++]=p[j]>p[i+1]?p[j]-2:p[j]; asc&=modularTwoOrderPfaffian(r)==pf; }
            }
            if(!twin) noTwin++;
        } while(nextPermutation(p));
        long fact=1; for(int i=2;i<=n;i++) fact*=i;
        boolean count,mean;
        if(n%2==0) { int k=n/2; long kf=1; for(int i=2;i<=k;i++) kf*=i; long cat=binomial(2*k,k)/(k+1); count=plus+minus==cat*kf*kf; mean=(plus-minus)*(1L<<k)==fact; }
        else { count=plus+minus==0; mean=plus==minus; }
        Rational one=Rational.ONE,z=Rational.ZERO;
        return new mathematics.linear.RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(plus),Rational.of(minus),Rational.of(zero),count?one:z,mean?one:z,unit?one:z,desc?one:z,asc?one:z,Rational.of(noTwin)}});
    }
    private static long binomial(int n,int k) { long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }
    /** Exact determinant of a Gaussian-rational square matrix given as [Re, Im] (fraction Gaussian elimination). Returns {Re, Im}. */
    static Rational[] gaussianDeterminant(Rational[][] re,Rational[][] im) {
        int n=re.length; Rational[][] a=new Rational[n][],b=new Rational[n][]; for(int i=0;i<n;i++) { a[i]=re[i].clone(); b[i]=im[i].clone(); }
        Rational dr=Rational.ONE,di=Rational.ZERO;
        for(int c=0;c<n;c++) {
            int p=-1; for(int r=c;r<n;r++) if(a[r][c].signum()!=0 || b[r][c].signum()!=0) { p=r; break; }
            if(p<0) return new Rational[]{Rational.ZERO,Rational.ZERO};
            if(p!=c) { Rational[] t=a[p]; a[p]=a[c]; a[c]=t; t=b[p]; b[p]=b[c]; b[c]=t; dr=dr.negate(); di=di.negate(); }
            Rational pr=a[c][c],pi=b[c][c]; Rational ndr=dr.multiply(pr).subtract(di.multiply(pi)),ndi=dr.multiply(pi).add(di.multiply(pr)); dr=ndr; di=ndi;
            Rational nrm=pr.multiply(pr).add(pi.multiply(pi)),ir=pr.divide(nrm),ii=pi.negate().divide(nrm);
            for(int r=c+1;r<n;r++) { if(a[r][c].signum()==0 && b[r][c].signum()==0) continue;
                Rational fr=a[r][c].multiply(ir).subtract(b[r][c].multiply(ii)),fi=a[r][c].multiply(ii).add(b[r][c].multiply(ir));
                for(int k=c;k<n;k++) { Rational xr=fr.multiply(a[c][k]).subtract(fi.multiply(b[c][k])),xi=fr.multiply(b[c][k]).add(fi.multiply(a[c][k]));
                    a[r][k]=a[r][k].subtract(xr); b[r][k]=b[r][k].subtract(xi); } } }
        return new Rational[]{dr,di};
    }
    /** Task215/216 (P2 exact, P5): U(1)-gauged Pauli-Jordan operator with EXACT Gaussian-rational links on the relations of a 2D order.
     * K_U[i][j] = u_ij, K_U[j][i] = -conj(u_ij) for i precedes j (u_ij = (1-t^2+2it)/(1+t^2), t rational from the seed);
     * realification in the interleaved (i,a) basis: A_U block (2i,2j) = [[Re u, -Im u],[Im u, Re u]], A_U skew.
     * Identity checked exactly: Pf(A_U) = det(i K_U) (iK_U Hermitian, det real). Gauge transformation K -> G K G^*, G diagonal unitary
     * rational, leaves det invariant exactly. Wall scan: links u_ij(s) built from s*t_ij/S (s=0..S) — the sign of det(iK_U(s)) changes
     * when an eigenvalue of iK_U crosses zero (spectral flow); sign det = (-1)^{n_-(iK_U)} (exact inertia).
     * Rows: 0 [N, #relations, Pf(A_U), Re det(iK_U), Im det(iK_U), flag Pf = det];
     * 1 [det(iK_U^G), flag gauge invariant, Pf at trivial links, n_-(iK_U), flag sign det = (-1)^{n_-}, sign changes along the path s=0..S];
     * 2 [first s with det(iK(s))=0 or -1, number of independent cycles of the comparability graph (relations - N + components),
     * flag (forest => det(iK_U) = det at trivial links and no sign change: the links gauge away), S, 0, 0].
     * Session 19 correction (Task242/2.4): the flag in row 2 only certifies the implication "forest => gauge-trivial". The Session 18 converse
     * ("every cyclic comparability graph gives a nonconstant determinant whose sign changes") is FALSE: p = (3,0,1,2) has an isolated vertex
     * and det(iK_U) = 0 identically although the graph contains a triangle. The correct support/sign theorem is
     * {@link #gaugedPauliJordanSupportTheorem(int[],int)}. */
    public static mathematics.linear.RationalMatrix u1GaugedPauliJordanCertificate(int[] perm,int seed,int steps) {
        int n=perm.length; if(n<1 || n>10 || steps<1 || steps>16) throw new IllegalArgumentException("1<=N<=10, 1<=steps<=16");
        Random rng=new Random(seed); Rational[][] t=new Rational[n][n]; int rel=0;
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(perm[i]<perm[j]) { t[i][j]=Rational.of(rng.nextInt(13)-6,1+rng.nextInt(3)); rel++; }
        Rational[][] gt=new Rational[n][]; Rational[] gs=new Rational[n]; for(int i=0;i<n;i++) gs[i]=Rational.of(rng.nextInt(9)-4,1+rng.nextInt(2));
        Rational[] path=new Rational[steps+1]; int changes=0,firstWall=-1; Rational prev=null;
        Rational pfU=null,detRe=null,detIm=null,detG=null,pf0=null; int nminus=0;
        for(int s=0;s<=steps;s++) {
            Rational lam=Rational.of(s,steps); Rational[][] kr=new Rational[n][n],ki=new Rational[n][n],ar=new Rational[2*n][2*n];
            for(Rational[] r:kr) Arrays.fill(r,Rational.ZERO); for(Rational[] r:ki) Arrays.fill(r,Rational.ZERO); for(Rational[] r:ar) Arrays.fill(r,Rational.ZERO);
            for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(t[i][j]!=null) { Rational tt=t[i][j].multiply(lam),den=Rational.ONE.add(tt.multiply(tt));
                Rational ur=Rational.ONE.subtract(tt.multiply(tt)).divide(den),ui=tt.multiply(Rational.of(2)).divide(den);
                kr[i][j]=ur; ki[i][j]=ui; kr[j][i]=ur.negate(); ki[j][i]=ui;
                ar[2*i][2*j]=ur; ar[2*i][2*j+1]=ui.negate(); ar[2*i+1][2*j]=ui; ar[2*i+1][2*j+1]=ur;
                ar[2*j][2*i]=ur.negate(); ar[2*j][2*i+1]=ui.negate(); ar[2*j+1][2*i]=ui; ar[2*j+1][2*i+1]=ur.negate(); }
            // iK: Re(iK) = -Im K, Im(iK) = Re K
            Rational[][] hr=new Rational[n][n],hi=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { hr[i][j]=ki[i][j].negate(); hi[i][j]=kr[i][j]; }
            Rational[] det=gaussianDeterminant(hr,hi);
            if(s==0) pf0=skewPfaffian(new mathematics.linear.RationalMatrix(ar));
            if(s==steps) { pfU=skewPfaffian(new mathematics.linear.RationalMatrix(ar)); detRe=det[0]; detIm=det[1];
                // gauge transform G=diag(g_i): (iK)_ij -> g_i (iK)_ij conj(g_j)
                Rational[][] gr=new Rational[n][n],gi=new Rational[n][n]; Rational[][] g=new Rational[n][];
                for(int i=0;i<n;i++) { Rational den=Rational.ONE.add(gs[i].multiply(gs[i])); g[i]=new Rational[]{Rational.ONE.subtract(gs[i].multiply(gs[i])).divide(den),gs[i].multiply(Rational.of(2)).divide(den)}; }
                for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational xr=g[i][0].multiply(hr[i][j]).subtract(g[i][1].multiply(hi[i][j])),xi=g[i][0].multiply(hi[i][j]).add(g[i][1].multiply(hr[i][j]));
                    gr[i][j]=xr.multiply(g[j][0]).add(xi.multiply(g[j][1])); gi[i][j]=xi.multiply(g[j][0]).subtract(xr.multiply(g[j][1])); }
                detG=gaussianDeterminant(gr,gi)[0];
                Rational[][] real=new Rational[2*n][2*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { real[i][j]=hr[i][j]; real[i][n+j]=hi[i][j].negate(); real[n+i][j]=hi[i][j]; real[n+i][n+j]=hr[i][j]; }
                nminus=mathematics.topology.FiniteAlgebraFieldAction.exactInertia(new mathematics.linear.RationalMatrix(real))[1]/2; }
            if(prev!=null && det[0].signum()*prev.signum()<0) changes++;
            if(firstWall<0 && det[0].signum()==0) firstWall=s;
            if(det[0].signum()!=0) prev=det[0];
        }
        // cycle rank of the comparability graph
        int[] parent=new int[n]; for(int i=0;i<n;i++) parent[i]=i; int comps=n;
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(t[i][j]!=null) { int a=find(parent,i),b=find(parent,j); if(a!=b) { parent[a]=b; comps--; } }
        int cyc=rel-n+comps;
        Rational one=Rational.ONE,z=Rational.ZERO;
        int sgn=detRe.signum(); boolean parity=sgn!=0 && sgn==(nminus%2==0?1:-1);
        return new mathematics.linear.RationalMatrix(new Rational[][]{
            {Rational.of(n),Rational.of(rel),pfU,detRe,detIm,pfU.equals(detRe) && detIm.signum()==0?one:z},
            {detG,detG.equals(detRe)?one:z,pf0,Rational.of(nminus),parity?one:z,Rational.of(changes)},
            {Rational.of(firstWall),Rational.of(cyc),flag18(cyc>0 || (detRe.equals(pf0) && changes==0)),Rational.of(steps),z,z}});
    }
    private static Rational flag18(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    private static int find(int[] p,int x) { while(p[x]!=x) x=p[x]=p[p[x]]; return x; }

    // ===================== Session 19 (Task242 / prompt 2.4): exact support and sign theorem for the U(1)-gauged Pauli-Jordan determinant =====================
    /** Task242/T216.1' (P4 theorem, P2 exact certificate, P5 with the independent Python control). For the comparability graph G of a 2D order
     * and K_U (K_ij = u_e for i<j related, K_ji = -conj u_e), expand det(iK_U) = i^N sum_sigma sgn(sigma) prod K_{i sigma(i)} over cycle covers
     * of G (permutations without fixed points supported on edges). A 2-cycle contributes K_ij K_ji = -1 (no link dependence), a directed cycle
     * of length >= 3 contributes a nontrivial character of U(1)^E; distinct vertex-disjoint oriented long-cycle families give distinct characters
     * (the exponent vector determines the union of cycles and the orientation). Within one family every completion by a perfect matching of
     * G - V(cycles) has the same sign. Hence
     * (a) det(iK_U) is not identically 0  <=>  G has a perfect 2-matching (cycle cover by edges and cycles) <=> |N(A)| >= |A| for every
     *     independent set A (Tutte); an isolated vertex kills it (counterexample (3,0,1,2) to the Session 18 cycle-rank claim);
     * (b) the coefficient of the character of a long-cycle family C has modulus #PM(G - V(C)) (exact, no cancellation);
     * (c) det(iK_U) is nonconstant <=> some perfect 2-matching has a cycle of length >= 3;
     * (d) if det is nonconstant and #PM(G) = 0 (always for odd N) the torus mean (= constant term) vanishes, so det takes both signs: a sign
     *     change (spectral wall) is forced;
     * (e) if G is bipartite (height <= 2), iK_U = [[0, iX],[-iX^*, 0]] up to permutation and det(iK_U) = (-1)^{N/2} |det X|^2 never changes sign.
     * Even N, non-bipartite, #PM(G) > 0 is NOT decided by (a)-(e) (open; the Session 19 census found no sign change there).
     * Rows: 0 [N, #edges, cycle rank, flag perfect 2-matching exists (bipartite double cover matching), #PM(G), flag bipartite];
     * 1 [#nonzero characters, flag expansion = exact Gaussian elimination determinant at all sample links, flag |coefficient| = #PM(G - V(C)) for all C,
     *    constant term (real part), flag (det not identically 0 <=> perfect 2-matching), flag (nonconstant <=> a cover with a long cycle exists)];
     * 2 [#samples with det > 0, #samples with det < 0, flag (forced sign change => both signs found), flag (bipartite => (-1)^{N/2} det >= 0 on all samples),
     *    #samples, flag (isolated vertex => det identically 0)]. */
    public static mathematics.linear.RationalMatrix gaugedPauliJordanSupportTheorem(int[] perm,int seed) {
        int n=perm.length; if(n<1 || n>8) throw new IllegalArgumentException("1<=N<=8");
        boolean[][] adj=new boolean[n][n]; int[][] eid=new int[n][n]; int m=0;
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(perm[i]<perm[j]) { adj[i][j]=adj[j][i]=true; eid[i][j]=eid[j][i]=m++; }
        int[] parent=new int[n]; for(int i=0;i<n;i++) parent[i]=i; int comps=n;
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(adj[i][j]) { int a=find(parent,i),b=find(parent,j); if(a!=b) { parent[a]=b; comps--; } }
        // perfect 2-matching <=> perfect matching of the bipartite double cover (Kuhn augmenting paths)
        int[] matchR=new int[n]; Arrays.fill(matchR,-1); int matched=0;
        for(int i=0;i<n;i++) if(augment(i,adj,matchR,new boolean[n])) matched++;
        boolean p2m=matched==n;
        int[] color=new int[n]; Arrays.fill(color,-1); boolean bip=true;
        for(int s=0;s<n;s++) if(color[s]<0) { color[s]=0; java.util.ArrayDeque<Integer> q=new java.util.ArrayDeque<>(); q.add(s);
            while(!q.isEmpty()) { int v=q.poll(); for(int w=0;w<n;w++) if(adj[v][w]) { if(color[w]<0) { color[w]=1-color[v]; q.add(w); } else if(color[w]==color[v]) bip=false; } } }
        // cycle-cover expansion: character (exponent vector) -> Gaussian integer coefficient, and long-cycle vertex set per character
        java.util.Map<String,long[]> coeff=new java.util.HashMap<>(); java.util.Map<String,int[]> expOf=new java.util.HashMap<>(); java.util.Map<String,Integer> longSet=new java.util.HashMap<>();
        boolean[] anyLong={false};
        enumerateCovers(0,new int[n],new boolean[n],adj,eid,m,n,coeff,expOf,longSet,anyLong);
        int nchar=0; for(long[] c:coeff.values()) if(c[0]!=0 || c[1]!=0) nchar++;
        boolean mag=true; long constant=0;
        for(java.util.Map.Entry<String,long[]> e:coeff.entrySet()) { long[] c=e.getValue(); if(c[0]==0 && c[1]==0) continue;
            int mask=longSet.get(e.getKey()); long pm=perfectMatchings(adj,n,mask); mag&=c[0]*c[0]+c[1]*c[1]==pm*pm;
            boolean triv=true; for(int x:expOf.get(e.getKey())) triv&=x==0; if(triv) constant=c[0]; }
        long pmG=perfectMatchings(adj,n,0);
        Random rng=new Random(seed); int pos=0,neg=0,samples=40; boolean expOk=true,bipOk=true;
        for(int s=0;s<samples;s++) {
            Rational[][] u=new Rational[m][]; for(int e=0;e<m;e++) { Rational t=Rational.of(rng.nextInt(17)-8,1+rng.nextInt(4)),den=Rational.ONE.add(t.multiply(t)); u[e]=new Rational[]{Rational.ONE.subtract(t.multiply(t)).divide(den),t.multiply(Rational.of(2)).divide(den)}; }
            Rational[][] hr=new Rational[n][n],hi=new Rational[n][n]; for(Rational[] r:hr) Arrays.fill(r,Rational.ZERO); for(Rational[] r:hi) Arrays.fill(r,Rational.ZERO);
            for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(adj[i][j]) { Rational[] x=u[eid[i][j]]; // iK: (iK)_ij = i u, (iK)_ji = -i conj u
                hr[i][j]=x[1].negate(); hi[i][j]=x[0]; hr[j][i]=x[1].negate(); hi[j][i]=x[0].negate(); }
            Rational[] det=gaussianDeterminant(hr,hi);
            Rational er=Rational.ZERO,ei=Rational.ZERO;
            for(java.util.Map.Entry<String,long[]> e:coeff.entrySet()) { long[] c=e.getValue(); if(c[0]==0 && c[1]==0) continue; int[] ex=expOf.get(e.getKey());
                Rational mr=Rational.ONE,mi=Rational.ZERO;
                for(int k=0;k<m;k++) for(int r=0;r<Math.abs(ex[k]);r++) { Rational ar=u[k][0],ai=ex[k]>0?u[k][1]:u[k][1].negate(); Rational nr=mr.multiply(ar).subtract(mi.multiply(ai)),ni=mr.multiply(ai).add(mi.multiply(ar)); mr=nr; mi=ni; }
                er=er.add(mr.multiply(Rational.of(c[0]))).subtract(mi.multiply(Rational.of(c[1]))); ei=ei.add(mr.multiply(Rational.of(c[1]))).add(mi.multiply(Rational.of(c[0]))); }
            expOk&=er.equals(det[0]) && ei.equals(det[1]) && det[1].signum()==0;
            if(det[0].signum()>0) pos++; else if(det[0].signum()<0) neg++;
            if(bip && n%2==0) bipOk&=det[0].multiply(Rational.of((n/2)%2==0?1:-1)).signum()>=0; }
        boolean isolated=false; for(int i=0;i<n;i++) { boolean any=false; for(int j=0;j<n;j++) any|=adj[i][j]; isolated|=!any; }
        boolean forced=nchar>1 && pmG==0;
        Rational one=Rational.ONE,z=Rational.ZERO;
        return new mathematics.linear.RationalMatrix(new Rational[][]{
            {Rational.of(n),Rational.of(m),Rational.of(m-n+comps),p2m?one:z,Rational.of(pmG),bip?one:z},
            {Rational.of(nchar),expOk?one:z,mag?one:z,Rational.of(constant),((nchar>0)==p2m)?one:z,((nchar>1)==anyLong[0])?one:z},
            {Rational.of(pos),Rational.of(neg),(!forced || (pos>0 && neg>0))?one:z,bipOk?one:z,Rational.of(samples),(!isolated || nchar==0)?one:z}});
    }
    private static boolean augment(int v,boolean[][] adj,int[] matchR,boolean[] seen) {
        for(int w=0;w<adj.length;w++) if(adj[v][w] && !seen[w]) { seen[w]=true; if(matchR[w]<0 || augment(matchR[w],adj,matchR,seen)) { matchR[w]=v; return true; } }
        return false;
    }
    /** Number of perfect matchings of G minus the vertex set in mask (exact recursion on the lowest free vertex). */
    static long perfectMatchings(boolean[][] adj,int n,int mask) {
        int v=-1; for(int i=0;i<n;i++) if((mask>>i&1)==0) { v=i; break; } if(v<0) return 1;
        long c=0; for(int w=v+1;w<n;w++) if((mask>>w&1)==0 && adj[v][w]) c+=perfectMatchings(adj,n,mask|1<<v|1<<w); return c;
    }
    private static void enumerateCovers(int i,int[] sigma,boolean[] used,boolean[][] adj,int[][] eid,int m,int n,java.util.Map<String,long[]> coeff,java.util.Map<String,int[]> expOf,java.util.Map<String,Integer> longSet,boolean[] anyLong) {
        if(i==n) {
            int[] ex=new int[m]; int rev=0; boolean[] seen=new boolean[n]; int cycles=0,longMask=0;
            for(int a=0;a<n;a++) { int b=sigma[a]; if(a<b) ex[eid[a][b]]++; else { ex[eid[a][b]]--; rev++; } }
            for(int a=0;a<n;a++) if(!seen[a]) { int len=0,mask=0,x=a; while(!seen[x]) { seen[x]=true; mask|=1<<x; x=sigma[x]; len++; } cycles++; if(len>=3) longMask|=mask; }
            if(longMask!=0) anyLong[0]=true;
            int sgn=((n-cycles)%2==0?1:-1)*(rev%2==0?1:-1); long[] ipow={1,0}; for(int k=0;k<n;k++) ipow=new long[]{-ipow[1],ipow[0]};
            String key=Arrays.toString(ex); long[] c=coeff.computeIfAbsent(key,kk->new long[2]); c[0]+=sgn*ipow[0]; c[1]+=sgn*ipow[1]; expOf.put(key,ex); longSet.put(key,longMask);
            return; }
        for(int j=0;j<n;j++) if(!used[j] && adj[i][j]) { used[j]=true; sigma[i]=j; enumerateCovers(i+1,sigma,used,adj,eid,m,n,coeff,expOf,longSet,anyLong); used[j]=false; }
    }

    // ---------------------------------------------------------------- Session 42 (T948): native Z2 spin-lift cocycles on causal sets
    /**
     * T948 (Session 42). Z2 lift cocycles derivable from the causal order alone. The only order-natural (automorphism-invariant,
     * label-free) Z2 one-cochains are the constants. (i) On the order complex Delta(C) (1-simplices = relations), the constant cochain 1
     * is a cocycle iff C has no 3-chain x &lt; y &lt; z (the coboundary on a 2-simplex is 1+1+1 = 1). (ii) On the Hasse graph (1-cells = links)
     * every cochain is a cocycle and the constant "link parity" class is nonzero iff the Hasse graph has an odd cycle. (iii) Under the
     * elementary refinement inserting m with a &lt; m &lt; b on a link a -&lt; b (no other link changes, since x &lt; m &lt; y forces x &lt;= a and
     * b &lt;= y) the Hasse graph is subdivided at e = ab and the pulled-back parity class is [omega + 1_e]; it differs from [omega] iff 1_e is not
     * a coboundary iff e is not a bridge. Hence the parity class is not refinement-invariant whenever the Hasse graph has a cycle, and the
     * only refinement-stable natural class is the trivial one: a nontrivial spin structure is supplied data, not derived from the order.
     * Rows (8 columns): 0: [V, links, Hasse components, b1(Hasse) = E - V + c, flag(parity class nonzero), relations, 3-chains,
     * flag(constant cochain fails the cocycle condition on Delta)]; 1: [dim H^1(Delta;Z2) (GF(2) ranks), b_1(Delta;Q), index of the
     * subdivided non-bridge link (-1 if none), flag(class changed under refinement), flag(GF(2) solve agrees with the bridge test),
     * flag(parity class nonzero after refinement), refined V, refined links].
     */
    public mathematics.linear.RationalMatrix spinCocycleCertificate() {
        if (size > 64) throw new IllegalArgumentException("spin cocycle certificate supports at most 64 elements");
        List<int[]> links = new ArrayList<int[]>(), rel = new ArrayList<int[]>();
        for (int a = 0; a < size; a++) for (int b = 0; b < size; b++) { if (isLink(a, b)) links.add(new int[]{a, b}); if (precedes(a, b)) rel.add(new int[]{a, b}); }
        int comps = s42Components(size, links, -1); boolean odd = !s42Bipartite(size, links);
        int chains3 = 0; java.util.Map<Long, Integer> relIndex = new java.util.HashMap<Long, Integer>(); for (int i = 0; i < rel.size(); i++) relIndex.put(rel.get(i)[0] * 1000L + rel.get(i)[1], i);
        List<java.util.BitSet> d1rows = new ArrayList<java.util.BitSet>();
        for (int[] r : rel) for (int z = 0; z < size; z++) if (precedes(r[1], z)) { chains3++; java.util.BitSet row = new java.util.BitSet();
            row.set(relIndex.get(r[0] * 1000L + r[1])); row.set(relIndex.get(r[1] * 1000L + z)); row.set(relIndex.get(r[0] * 1000L + z)); d1rows.add(row); }
        List<java.util.BitSet> d0rows = new ArrayList<java.util.BitSet>();
        for (int[] r : rel) { java.util.BitSet row = new java.util.BitSet(); row.set(r[0]); row.set(r[1]); d0rows.add(row); }
        int rank1 = s42Gf2Rank(d1rows), rank0 = s42Gf2Rank(d0rows), h1 = rel.size() - rank1 - rank0;
        int[] betti = orderComplexBettiNumbers(); int b1q = betti.length > 1 ? betti[1] : 0;
        int sub = -1; for (int i = 0; i < links.size() && sub < 0; i++) if (s42Components(size, links, i) == comps) sub = i;
        boolean changed = false, agree = true, oddAfter = odd; int refinedV = size, refinedL = links.size();
        if (sub >= 0) {
            int a = links.get(sub)[0], b = links.get(sub)[1], m = size; List<int[]> pairs = new ArrayList<int[]>();
            for (int[] r : rel) pairs.add(r); for (int x = 0; x < size; x++) { if (x == a || precedes(x, a)) pairs.add(new int[]{x, m}); if (x == b || precedes(b, x)) pairs.add(new int[]{m, x}); }
            FiniteCausalSet refined = fromStrictRelations(size + 1, pairs.toArray(new int[0][]));
            List<int[]> l2 = new ArrayList<int[]>(); for (int x = 0; x <= size; x++) for (int y = 0; y <= size; y++) if (refined.isLink(x, y)) l2.add(new int[]{x, y});
            refinedV = size + 1; refinedL = l2.size(); oddAfter = !s42Bipartite(size + 1, l2);
            // [omega + 1_e] = [omega] iff 1_e = delta0 f is solvable over GF(2) on the original Hasse graph
            List<java.util.BitSet> d0h = new ArrayList<java.util.BitSet>(); for (int[] e : links) { java.util.BitSet row = new java.util.BitSet(); row.set(e[0]); row.set(e[1]); d0h.add(row); }
            java.util.BitSet target = new java.util.BitSet(); target.set(sub);
            boolean solvable = s42Gf2Solvable(d0h, target, size); changed = !solvable;
            agree = changed == (s42Components(size, links, sub) == comps);
        }
        Rational[][] t = {
            {Rational.of(size), Rational.of(links.size()), Rational.of(comps), Rational.of(links.size() - size + comps), Rational.of(odd ? 1 : 0), Rational.of(rel.size()), Rational.of(chains3), Rational.of(chains3 > 0 ? 1 : 0)},
            {Rational.of(h1), Rational.of(b1q), Rational.of(sub), Rational.of(changed ? 1 : 0), Rational.of(agree ? 1 : 0), Rational.of(oddAfter ? 1 : 0), Rational.of(refinedV), Rational.of(refinedL)}};
        return new mathematics.linear.RationalMatrix(t);
    }
    private static int s42Components(int n, List<int[]> edges, int skip) {
        int[] parent = new int[n]; for (int i = 0; i < n; i++) parent[i] = i; int c = n;
        for (int i = 0; i < edges.size(); i++) { if (i == skip) continue; int x = s42Find(parent, edges.get(i)[0]), y = s42Find(parent, edges.get(i)[1]); if (x != y) { parent[x] = y; c--; } }
        return c;
    }
    private static int s42Find(int[] p, int x) { while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; } return x; }
    private static boolean s42Bipartite(int n, List<int[]> edges) {
        int[] col = new int[n]; Arrays.fill(col, -1); List<List<Integer>> adj = new ArrayList<List<Integer>>(); for (int i = 0; i < n; i++) adj.add(new ArrayList<Integer>());
        for (int[] e : edges) { adj.get(e[0]).add(e[1]); adj.get(e[1]).add(e[0]); }
        for (int s = 0; s < n; s++) { if (col[s] >= 0) continue; col[s] = 0; java.util.ArrayDeque<Integer> q = new java.util.ArrayDeque<Integer>(); q.add(s);
            while (!q.isEmpty()) { int x = q.poll(); for (int y : adj.get(x)) { if (col[y] < 0) { col[y] = 1 - col[x]; q.add(y); } else if (col[y] == col[x]) return false; } } }
        return true;
    }
    private static int s42Gf2Rank(List<java.util.BitSet> rows) {
        List<java.util.BitSet> m = new ArrayList<java.util.BitSet>(); for (java.util.BitSet r : rows) m.add((java.util.BitSet) r.clone());
        int rank = 0; java.util.Map<Integer, java.util.BitSet> pivots = new java.util.HashMap<Integer, java.util.BitSet>();
        for (java.util.BitSet r : m) { while (!r.isEmpty()) { int p = r.nextSetBit(0); java.util.BitSet q = pivots.get(p); if (q == null) { pivots.put(p, r); rank++; break; } r.xor(q); } }
        return rank;
    }
    /** Solvability of sum_e x_v (rows = edges as vertex incidence) i.e. delta0 f = target over GF(2), by rank comparison of the transpose system. */
    private static boolean s42Gf2Solvable(List<java.util.BitSet> edgeRows, java.util.BitSet target, int n) {
        // columns are vertices; system: for each edge i, f(a_i) + f(b_i) = target_i. Augment each row with bit n for the right-hand side.
        List<java.util.BitSet> plain = new ArrayList<java.util.BitSet>(), aug = new ArrayList<java.util.BitSet>();
        for (int i = 0; i < edgeRows.size(); i++) { java.util.BitSet r = (java.util.BitSet) edgeRows.get(i).clone(); plain.add(r); java.util.BitSet a = (java.util.BitSet) r.clone(); if (target.get(i)) a.set(n); aug.add(a); }
        return s42Gf2Rank(plain) == s42Gf2Rank(aug);
    }

    // ===================== Session 43 (T978, T979; prompt Tasks 44-47): Benincasa-Dowker action/operator and orientation realizers =====================
    /** N_k = number of related pairs a < b with exactly k elements strictly between them, k = 0..maxK. */
    public long[] intervalAbundances(int maxK) {
        long[] n=new long[maxK+1];
        for(int a=0;a<size;a++) for(int b=0;b<size;b++) if(precedes(a,b)) { int k=intervalSize(a,b)-2; if(k<=maxK) n[k]++; }
        return n;
    }
    /** Retarded 2D Benincasa-Dowker operator (l = 1): B = -2 I + 4 L_0 - 8 L_1 + 4 L_2, L_k(x,y) = 1 iff y < x with k elements strictly between. */
    public mathematics.linear.RationalMatrix benincasaDowker2D() {
        Rational[][] b=new Rational[size][size];
        for(int x=0;x<size;x++) for(int y=0;y<size;y++) { Rational v=Rational.ZERO; if(x==y) v=Rational.of(-2);
            else if(precedes(y,x)) { int k=intervalSize(y,x)-2; v=k==0?Rational.of(4):k==1?Rational.of(-8):k==2?Rational.of(4):Rational.ZERO; }
            b[x][y]=v; }
        return new mathematics.linear.RationalMatrix(b);
    }
    /** A linear extension (topological order) of the causal set: past elements first. */
    public int[] linearExtension() {
        int[] indeg=new int[size]; for(int a=0;a<size;a++) for(int b=0;b<size;b++) if(precedes(a,b)) indeg[b]++;
        int[] out=new int[size]; boolean[] done=new boolean[size];
        for(int t=0;t<size;t++) { int pick=-1; for(int c=0;c<size;c++) if(!done[c]&&indeg[c]==0) { pick=c; break; } if(pick<0) throw new IllegalStateException("cycle");
            done[pick]=true; out[t]=pick; for(int b=0;b<size;b++) if(precedes(pick,b)) indeg[b]--; }
        return out;
    }
    /**
     * T978 (Session 43). Benincasa-Dowker action and wave operator from the incidence/interval machinery. Rows (8 columns):
     * 0: [N, N_0, N_1, N_2, N_3, S_2D = N - 2N_0 + 4N_1 - 2N_2, S_4D = N - N_0 + 9N_1 - 16N_2 + 8N_3, #relations];
     * 1: [flag(B is lower triangular in a linear extension), multiplicity of eigenvalue -2 (exact characteristic polynomial (x+2)^N),
     *     rank B, dim ker B, dim ker B^T, finite index dim ker B - dim ker B^T, flag(B - (-2) I nilpotent and nonzero), N];
     * 2: [#neg, #pos, #zero eigenvalues of the symmetrised operator B + B^T, det(B + B^T) sign, 0, 0, 0, 0].
     */
    public mathematics.linear.RationalMatrix benincasaDowkerCertificate() {
        if(size<1||size>40) throw mathematics.core.MathFailure.invalid("Causal set size 1..40");
        long[] n=intervalAbundances(3); long N=size;
        long s2=N-2*n[0]+4*n[1]-2*n[2],s4=N-n[0]+9*n[1]-16*n[2]+8*n[3];
        mathematics.linear.RationalMatrix B=benincasaDowker2D(); int[] ext=linearExtension(); int[] pos=new int[size]; for(int i=0;i<size;i++) pos[ext[i]]=i;
        boolean tri=true; for(int x=0;x<size;x++) for(int y=0;y<size;y++) if(B.get(x,y).signum()!=0&&pos[y]>pos[x]) tri=false;
        mathematics.calculus.Polynomial cp=B.characteristicPolynomial(); int mult=cp.rootMultiplicity(Rational.of(-2));
        int rank=B.rank(),kerB=size-rank,kerBt=size-B.transpose().rank();
        mathematics.linear.RationalMatrix nil=B.add(mathematics.linear.RationalMatrix.identity(size).scale(Rational.of(2)));
        boolean nilOk=!nil.isZero()&&nil.pow(java.math.BigInteger.valueOf(size)).isZero();
        mathematics.linear.RationalMatrix sym=B.add(B.transpose()); int[] in=SimplexEdgeGeometry.inertia(sym);
        return new mathematics.linear.RationalMatrix(new Rational[][]{
            {Rational.of(N),Rational.of(n[0]),Rational.of(n[1]),Rational.of(n[2]),Rational.of(n[3]),Rational.of(s2),Rational.of(s4),Rational.of(relationCount())},
            {tri?Rational.ONE:Rational.ZERO,Rational.of(mult),Rational.of(rank),Rational.of(kerB),Rational.of(kerBt),Rational.of(kerB-kerBt),nilOk||size==1?Rational.ONE:Rational.ZERO,Rational.of(N)},
            {Rational.of(in[0]),Rational.of(in[1]),Rational.of(in[2]),Rational.of(sym.determinant().signum()),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /**
     * T979 (Session 43; prompt Tasks 44/45). Spatial orientation of a 2D order C(p) (light-cone coordinates (i, p[i])). The spatial
     * reflection swaps the light-cone coordinates; it maps C(p) onto C(p^-1) through i -> p[i], an order isomorphism, so every
     * order-invariant observable takes equal values on a sprinkling and its mirror image. Orientation is the ORDERED realizer
     * (L_u, L_v); the certificate enumerates all linear extensions and all realizers {L1, L2} (L1 n L2 = order) and all automorphisms,
     * and counts the automorphisms that exchange the two coordinate extensions (then the mirror image is the same labelled causal set
     * up to relabelling and orientation is not even definable from the order). Input permutation (n <= 8). Row (8 columns):
     * [n, #linear extensions, #unordered realizers, flag(i -> p[i] is an isomorphism C(p) -> C(p^-1)), #automorphisms,
     *  #orientation-reversing automorphisms, flag(order alone does not fix the orientation), flag(identity p: chain)].
     */
    public static mathematics.linear.RationalMatrix orientationRealizerCertificate(int[] p) {
        int n=p.length; if(n<1||n>8) throw mathematics.core.MathFailure.invalid("Permutation length 1..8");
        FiniteCausalSet c=twoDimensionalOrder(p); int[] inv=new int[n]; for(int i=0;i<n;i++) inv[p[i]]=i; FiniteCausalSet m=twoDimensionalOrder(inv);
        boolean iso=true; for(int a=0;a<n;a++) for(int b=0;b<n;b++) if(c.precedes(a,b)!=m.precedes(p[a],p[b])) iso=false;
        List<int[]> ext=new ArrayList<>(); int[] perm=new int[n]; for(int i=0;i<n;i++) perm[i]=i;
        do { boolean ok=true; int[] pos=new int[n]; for(int i=0;i<n;i++) pos[perm[i]]=i; for(int a=0;a<n&&ok;a++) for(int b=0;b<n&&ok;b++) if(c.precedes(a,b)&&pos[a]>pos[b]) ok=false; if(ok) ext.add(pos.clone()); } while(nextPermutation(perm));
        int realizers=0; for(int x=0;x<ext.size();x++) for(int y=x;y<ext.size();y++) { int[] u=ext.get(x),v=ext.get(y); boolean ok=true;
            for(int a=0;a<n&&ok;a++) for(int b=0;b<n&&ok;b++) if(a!=b) { boolean both=u[a]<u[b]&&v[a]<v[b]; if(both!=c.precedes(a,b)) ok=false; } if(ok) realizers++; }
        int autos=0,reversing=0; for(int i=0;i<n;i++) perm[i]=i;
        do { boolean ok=true; for(int a=0;a<n&&ok;a++) for(int b=0;b<n&&ok;b++) if(c.precedes(a,b)!=c.precedes(perm[a],perm[b])) ok=false;
            if(ok) { autos++; boolean rev=true; for(int a=0;a<n&&rev;a++) for(int b=0;b<n&&rev;b++) if(a!=b) { boolean uab=a<b, vab=p[a]<p[b]; boolean u2=p[perm[a]]<p[perm[b]], v2=perm[a]<perm[b]; if(uab!=u2||vab!=v2) rev=false; } if(rev) reversing++; } } while(nextPermutation(perm));
        boolean chain=true; for(int i=0;i<n;i++) chain&=p[i]==i;
        return new mathematics.linear.RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(ext.size()),Rational.of(realizers),iso?Rational.ONE:Rational.ZERO,Rational.of(autos),Rational.of(reversing),iso?Rational.ONE:Rational.ZERO,chain?Rational.ONE:Rational.ZERO}});
    }

    // ===================== Session 44 (T1013, T1014; prompt Tasks 44, 47): oriented CST fibres and the exact BD ensemble of 2D orders =====================
    /** Linear extensions of a strict order rel (n elements) as position arrays pos[element]. */
    static List<int[]> s44Extensions(boolean[][] rel) {
        int n=rel.length; List<int[]> out=new ArrayList<>(); int[] perm=new int[n]; for(int i=0;i<n;i++) perm[i]=i;
        do { int[] pos=new int[n]; for(int i=0;i<n;i++) pos[perm[i]]=i; boolean ok=true; for(int a=0;a<n&&ok;a++) for(int b=0;b<n&&ok;b++) if(rel[a][b]&&pos[a]>pos[b]) ok=false; if(ok) out.add(pos); } while(nextPermutation(perm));
        return out;
    }
    /** Ordered realizers (L1, L2): pairs of linear extensions whose intersection is exactly rel. */
    static List<int[][]> s44OrderedRealizers(boolean[][] rel) {
        int n=rel.length; List<int[]> ext=s44Extensions(rel); List<int[][]> out=new ArrayList<>();
        for(int[] u:ext) for(int[] v:ext) { boolean ok=true; for(int a=0;a<n&&ok;a++) for(int b=0;b<n&&ok;b++) if(a!=b) { boolean both=u[a]<u[b]&&v[a]<v[b]; if(both!=rel[a][b]) ok=false; } if(ok) out.add(new int[][]{u,v}); }
        return out;
    }
    static boolean[][] s44Relation(FiniteCausalSet c) { int n=c.size(); boolean[][] r=new boolean[n][n]; for(int a=0;a<n;a++) for(int b=0;b<n;b++) r[a][b]=c.precedes(a,b); return r; }
    /** Induced order on the elements kept (in increasing label order). */
    static boolean[][] s44Induced(boolean[][] rel,int[] keep) { boolean[][] r=new boolean[keep.length][keep.length]; for(int i=0;i<keep.length;i++) for(int j=0;j<keep.length;j++) r[i][j]=rel[keep[i]][keep[j]]; return r; }
    /** Restriction of a position array to kept elements, renormalised to 0..k-1. */
    static int[] s44Restrict(int[] pos,int[] keep) { int k=keep.length; Integer[] idx=new Integer[k]; for(int i=0;i<k;i++) idx[i]=i; java.util.Arrays.sort(idx,(x,y)->pos[keep[x]]-pos[keep[y]]); int[] r=new int[k]; for(int i=0;i<k;i++) r[idx[i]]=i; return r; }
    static String s44Key(int[][] uv) { return java.util.Arrays.toString(uv[0])+"|"+java.util.Arrays.toString(uv[1]); }
    static int[] s44Without(int n,int... drop) { java.util.Set<Integer> d=new java.util.HashSet<>(); for(int x:drop) d.add(x); int[] k=new int[n-d.size()]; int p=0; for(int i=0;i<n;i++) if(!d.contains(i)) k[p++]=i; return k; }
    /**
     * T1013 (Task 44 remainder). The oriented CST fibre over a 2D order C = C(p): F(C) = ordered realizers (L_u, L_v) with L_u cap L_v = C (the
     * minimal extra datum found in T979); the swap (L_u, L_v) -> (L_v, L_u) is the orientation reversal; restriction to an induced suborder
     * C - x is the forgetful/refinement map. Input permutation p (n <= 6). Rows (8 columns):
     * 0: [n, |F(C)|, |F(C)/Z2|, flag(Z2 acts freely), |Aut(C)|, #Aut-orbits on F(C), #(Aut x Z2)-orbits on F(C), flag(coordinate realizer (index order, p order) in F(C))];
     * 1: [#x with F(C) -> F(C - x) surjective, n, flag(all restriction maps Z2-equivariant), flag(functoriality: (C - x) - y = (C - y) - x on fibres, all pairs),
     *     |F(C - x)| for x = n-1, |image| for x = n-1, flag(every orientation of C - (n-1) extends to C), #Aut-orbits with a stabiliser exchanging orientation].
     */
    public static mathematics.linear.RationalMatrix orientedFibreCertificate(int[] p) {
        int n=p.length; if(n<2||n>6) throw mathematics.core.MathFailure.invalid("Permutation length 2..6");
        boolean[][] rel=s44Relation(twoDimensionalOrder(p)); List<int[][]> F=s44OrderedRealizers(rel); java.util.Set<String> keys=new java.util.HashSet<>(); for(int[][] r:F) keys.add(s44Key(r));
        boolean free=true; for(int[][] r:F) free&=!java.util.Arrays.equals(r[0],r[1]);
        int[] u0=new int[n],v0=new int[n]; for(int i=0;i<n;i++) u0[i]=i; Integer[] byP=new Integer[n]; for(int i=0;i<n;i++) byP[i]=i; java.util.Arrays.sort(byP,(x,y)->p[x]-p[y]); for(int i=0;i<n;i++) v0[byP[i]]=i;
        boolean coord=keys.contains(s44Key(new int[][]{u0,v0}));
        List<int[]> autos=new ArrayList<>(); int[] perm=new int[n]; for(int i=0;i<n;i++) perm[i]=i;
        do { boolean ok=true; for(int a=0;a<n&&ok;a++) for(int b=0;b<n&&ok;b++) if(rel[a][b]!=rel[perm[a]][perm[b]]) ok=false; if(ok) autos.add(perm.clone()); } while(nextPermutation(perm));
        // automorphism g acts on position arrays: (g.L)(g(a)) = L(a)
        java.util.Map<String,Integer> orbit=new java.util.HashMap<>(),orbit2=new java.util.HashMap<>(); int no=0,no2=0,exch=0;
        for(int[][] r:F) { String k=s44Key(r); if(!orbit.containsKey(k)) { boolean ex=false; for(int[] g:autos) { int[][] gr=s44Act(g,r); orbit.put(s44Key(gr),no); if(s44Key(new int[][]{gr[1],gr[0]}).equals(k)) ex=true; } no++; if(ex) exch++; }
            if(!orbit2.containsKey(k)) { for(int[] g:autos) { int[][] gr=s44Act(g,r); orbit2.put(s44Key(gr),no2); orbit2.put(s44Key(new int[][]{gr[1],gr[0]}),no2); } no2++; } }
        int surj=0; boolean equiv=true; int fLast=0,imLast=0;
        for(int x=0;x<n;x++) { int[] keep=s44Without(n,x); boolean[][] sub=s44Induced(rel,keep); List<int[][]> Fs=s44OrderedRealizers(sub); java.util.Set<String> fk=new java.util.HashSet<>(); for(int[][] r:Fs) fk.add(s44Key(r));
            java.util.Set<String> img=new java.util.HashSet<>(); for(int[][] r:F) { int[][] rr={s44Restrict(r[0],keep),s44Restrict(r[1],keep)}; String k=s44Key(rr); if(!fk.contains(k)) throw new IllegalStateException("restriction left the fibre"); img.add(k);
                equiv&=s44Key(new int[][]{rr[1],rr[0]}).equals(s44Key(new int[][]{s44Restrict(r[1],keep),s44Restrict(r[0],keep)})); }
            if(img.size()==fk.size()) surj++; if(x==n-1) { fLast=fk.size(); imLast=img.size(); } }
        boolean functorial=true;
        for(int x=0;x<n;x++) for(int y=x+1;y<n;y++) { int[] kxy=s44Without(n,x,y),kx=s44Without(n,x),ky=s44Without(n,y);
            int[] inX=new int[kxy.length],inY=new int[kxy.length]; for(int i=0;i<kxy.length;i++) { inX[i]=java.util.Arrays.binarySearch(kx,kxy[i]); inY[i]=java.util.Arrays.binarySearch(ky,kxy[i]); }
            for(int[][] r:F) { String a=s44Key(new int[][]{s44Restrict(s44Restrict(r[0],kx),inX),s44Restrict(s44Restrict(r[1],kx),inX)}),b=s44Key(new int[][]{s44Restrict(s44Restrict(r[0],ky),inY),s44Restrict(s44Restrict(r[1],ky),inY)}),c=s44Key(new int[][]{s44Restrict(r[0],kxy),s44Restrict(r[1],kxy)}); functorial&=a.equals(c)&&b.equals(c); } }
        return new mathematics.linear.RationalMatrix(new Rational[][]{
            {Rational.of(n),Rational.of(F.size()),Rational.of(free?F.size()/2:-1),Rational.of(free?1:0),Rational.of(autos.size()),Rational.of(no),Rational.of(no2),Rational.of(coord?1:0)},
            {Rational.of(surj),Rational.of(n),Rational.of(equiv?1:0),Rational.of(functorial?1:0),Rational.of(fLast),Rational.of(imLast),Rational.of(fLast==imLast?1:0),Rational.of(exch)}});
    }
    static int[][] s44Act(int[] g,int[][] r) { int n=g.length; int[] a=new int[n],b=new int[n]; for(int x=0;x<n;x++) { a[g[x]]=r[0][x]; b[g[x]]=r[1][x]; } return new int[][]{a,b}; }
    /**
     * T1014 (Task 47 remainder). Exact ensemble of uniformly random 2D orders (a Poisson-free fixed-N sprinkling of a flat causal diamond is a
     * uniformly random permutation). For N = 1..nMax (<= 8) every permutation is enumerated. Rows N (8 columns):
     * [N, E[S_2D], Var[S_2D], E[N_0], E[N_1], E[N_2], min S_2D, max S_2D], S_2D = N - 2N_0 + 4N_1 - 2N_2 (T978 normalisation). The flat diamond has
     * vanishing Regge bulk action (no hinge carries a deficit), so E[S_2D] is the finite-N value to compare with the boundary/Gauss-Bonnet term.
     */
    public static mathematics.linear.RationalMatrix bdExactEnsemble(int nMax) {
        if(nMax<1||nMax>8) throw mathematics.core.MathFailure.invalid("nMax in 1..8");
        Rational[][] rows=new Rational[nMax][];
        for(int n=1;n<=nMax;n++) { int[] perm=new int[n]; for(int i=0;i<n;i++) perm[i]=i; long count=0,sS=0,sS2=0,s0=0,s1=0,s2=0; long mn=Long.MAX_VALUE,mx=Long.MIN_VALUE;
            do { long[] a=twoDimensionalOrder(perm).intervalAbundances(2); long S=n-2*a[0]+4*a[1]-2*a[2]; count++; sS+=S; sS2+=S*S; s0+=a[0]; s1+=a[1]; s2+=a[2]; mn=Math.min(mn,S); mx=Math.max(mx,S); } while(nextPermutation(perm));
            Rational c=Rational.of(count),e=Rational.of(sS).divide(c),var=Rational.of(sS2).divide(c).subtract(e.multiply(e));
            rows[n-1]=new Rational[]{Rational.of(n),e,var,Rational.of(s0).divide(c),Rational.of(s1).divide(c),Rational.of(s2).divide(c),Rational.of(mn),Rational.of(mx)}; }
        return new mathematics.linear.RationalMatrix(rows);
    }
}
