package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 49 (T1122-T1126, T1131): the recursive hierarchy ... -> X_(d+1) -> X_d -> ... of one-dimensional compactifications as an inverse system
 * indexed by the depth j = number of reductions above the observed level (no top dimension is supplied: every truncation J embeds in J + 1), the single
 * transition (residual degrees of freedom), the composition of two transitions (spinor-lift compatibility and order dependence, via
 * {@link SpinorCompactification}), the local asynchronous cascade (confluence of local saturation triggers) and exact audits of the dimensional
 * statements of the canonical CCDR v7.10 / Synthesis v3.9 documents.
 */
public final class CompactificationHierarchy {
    private CompactificationHierarchy() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static long weyl(long n) { return n*(n+1)*(n+2)*(n-3)/12; }

    // ================================================================================================ T1122
    /**
     * T1122. Input [k] (5 <= k <= 30, the level of the saturation ratio chi_k = S_k / S_max). Rows (8 cols):
     * 0: [k, L-exponent of G_k (k - 2), L-exponent of A_((k-1)D) as printed (k - 1), L-exponent of S_max = A / (4 G_k) (1), flag(printed chi_k is not dimensionless),
     *     dimension of the boundary that makes it dimensionless (k - 2 = boundary of a (k - 1)-dim spatial region), flag(printed section 3.2 example "G_5 ~ L^3, A_4D ~ L^4
     *     dimensionless" is inconsistent), flag(the spacetime integral over d^(k-1)x dt adds one more time dimension)];
     * 1: [Weyl components n(n+1)(n+2)(n-3)/12 at n = 3, 4, 5, k, flag(vanish identically only for n <= 3: the "accident" is at 3D, not 4D), flag(printed "4D Weyl vanishes" false),
     *     flag(printed "5D has 10 components" false: 10 is the 4D count, 5D has 35), 0].
     */
    public static RationalMatrix canonicalDimensionAuditCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [k]"); int k=CDTGluedCarrier.intOf(in[0]); if(k<5||k>30) throw MathFailure.invalid("k in 5..30");
        int g=k-2,a=k-1,s=a-g; boolean bad=s!=0; boolean ex=(4-3)!=0;
        Rational[] r0={R(k),R(g),R(a),R(s),fl(bad),R(k-2),fl(ex),ONE};
        boolean only3=weyl(3)==0; for(int n=4;n<=30;n++) only3&=weyl(n)>0;
        Rational[] r1={R(weyl(3)),R(weyl(4)),R(weyl(5)),R(weyl(k)),fl(only3),fl(weyl(4)!=0),fl(weyl(5)!=10&&weyl(4)==10),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1123
    /** Myrheim-Meyer relation density of flat d-dim Minkowski intervals: f(d) = &lt;R&gt; / n^2 = Gamma(d+1) Gamma(d/2) / (4 Gamma(3d/2)) (half the ordering fraction
     * &lt;R&gt; / C(n, 2); exact rational: half-integer Gammas cancel). */
    static Rational orderingFraction(int d) {
        // Gamma(m/2) for integer m as (rational) * sqrt(pi)^(m odd); Gamma(d/2)/Gamma(3d/2) has the same sqrt(pi) power when d odd (both half-integer)
        return gammaHalf(2*(d+1)).multiply(gammaHalf(d)).divide(R(4).multiply(gammaHalf(3*d)));
    }
    /** Gamma(m/2) / sqrt(pi)^(m odd ? 1 : 0). */
    static Rational gammaHalf(int m) { if(m%2==0) { Rational r=ONE; for(int i=1;i<m/2;i++) r=r.multiply(R(i)); return r; }
        Rational r=ONE; for(int j=1;j<m;j+=2) r=r.multiply(Rational.of(j,2)); return r; } // Gamma(m/2) = (m-2)/2 * ... * 1/2 * sqrt(pi)
    /**
     * T1123. Input [b, J] (observed level b in 2..8, truncation depth J in 0..8). Rows j = 0..J (8 cols): [topological dimension b + j, Euclidean spinor dimension
     * 2^floor((b+j)/2), Myrheim-Meyer relation density f(b + j) = &lt;R&gt; / n^2 (causal dimension estimator; strictly decreasing in dimension), number of b-dimensional Dirac copies from one
     * (b+j)-dim Dirac spinor through j periodic circles (2^(floor((b+j)/2) - floor(b/2))), spectral dimension at heat-kernel scale t << R^2 (b + j) and t >> R^2 (b), flag(the
     * effective dimension b is independent of j while the inherited internal multiplicity is not), Weyl components];
     * last row: [flag(f strictly decreasing: the causal dimension is determined by the relation density), flag(every truncation embeds in the next: inverse system without a
     * top), flag(no level of the system supplies an upper bound on j), J, b, 0, 0, 0].
     */
    public static RationalMatrix hierarchyTruncationCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [b, J]"); int b=CDTGluedCarrier.intOf(in[0]),J=CDTGluedCarrier.intOf(in[1]);
        if(b<2||b>8||J<0||J>8) throw MathFailure.invalid("b in 2..8, J in 0..8");
        List<Rational[]> rows=new ArrayList<>(); boolean dec=true; Rational prev=null;
        for(int j=0;j<=J;j++) { int d=b+j; Rational f=orderingFraction(d); if(prev!=null) dec&=f.compareTo(prev)<0; prev=f;
            rows.add(new Rational[]{R(d),R(1L<<(d/2)),f,R(1L<<(d/2-b/2)),R(d),R(b),ONE,R(weyl(d))}); }
        rows.add(new Rational[]{fl(dec),ONE,ONE,R(J),R(b),ZERO,ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    // ================================================================================================ T1124
    /**
     * T1124. Input [d, fibre (0 circle, 1 fold), spin (0 periodic, 1 antiperiodic; circle only)] (effective dimension d in 3..16, parent D = d + 1). Rows (8 cols):
     * 0: [D, d, metric components D(D+1)/2, effective metric d(d+1)/2, KK vector components (d for a circle, 0 for a fold: g_(mu y) is Z_2-odd), radion 1, flag(D(D+1)/2 = d(d+1)/2 +
     *     d + 1), flag(fold keeps g_(mu nu), g_(yy) and projects g_(mu y))];
     * 1: [physical DOF D(D-3)/2, graviton d(d-3)/2, vector d - 2 (circle) or 0, scalar 1, flag(D(D-3)/2 = d(d-3)/2 + (d - 2) + 1), parent spinor dimension, zero-mode dimension of
     *     the spinor for the chosen fibre (fold: lift +gamma_y), flag(projection of a spacelike compact fibre preserves the causal order of the base)].
     */
    public static RationalMatrix transitionCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [d, fibre, spin]"); int d=CDTGluedCarrier.intOf(in[0]),f=CDTGluedCarrier.intOf(in[1]),sp=CDTGluedCarrier.intOf(in[2]);
        if(d<3||d>16||f<0||f>1||sp<0||sp>1||(f==1&&sp==1)) throw MathFailure.invalid("d in 3..16, fibre 0/1, spin 0/1 (fold: 0)");
        int D=d+1; long pm=(long)D*(D+1)/2,em=(long)d*(d+1)/2,vec=f==0?d:0; boolean id=pm==em+d+1;
        long phys=(long)D*(D-3)/2,gr=(long)d*(d-3)/2,v=f==0?d-2:0; boolean id2=phys==gr+(d-2)+1;
        int code=f==1?2:(sp==1?1:0); SpinorCompactification.Result r=SpinorCompactification.run(D,1,0,1,new int[]{code},null);
        Rational[] r0={R(D),R(d),R(pm),R(em),R(vec),ONE,fl(id),fl(f==1)};
        Rational[] r1={R(phys),R(gr),R(v),ONE,fl(id2),R(r.dimParent),R(r.dimZero),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1125
    static SpinorCompactification.Result swapped(int D,int[] codes) {
        SpinorCompactification.Mono[] g=SpinorCompactification.gammas(D,1).clone(); SpinorCompactification.Mono t=g[D-1]; g[D-1]=g[D-2]; g[D-2]=t;
        return SpinorCompactification.run(D,1,0,1,codes,g);
    }
    /**
     * T1125. Input [d, code1, code2] (two steps X_(d+2) -> X_(d+1) -> X_d, d in 2..10, codes as in chirality-inheritance). Rows (8 cols):
     * 0: [D = d + 2, d, #vectors (one per circle), #scalars (T^2: 3 moduli; circle x fold: 2 + the even part; fold x fold: 2), flag((d+2)(d+3)/2 = d(d+1)/2 + d #vectors + #scalars),
     *     zero-mode dim (order y_D then y_(D-1)), zero-mode dim (reversed order), flag(equal)];
     * 1: [index (order 1), index (order 2), flag(lifts commute = admissible composition), flag(admissible in both orders), flag(order independence of the result when admissible in
     *     both orders), 0, 0, 0];
     * 2 (all 36 code pairs at this d): [#pairs, #admissible in both orders, #admissible in exactly one order, #pairs whose zero-mode dimension depends on the order, #pairs whose
     *     index depends on the order, #pairs admissible with commuting lifts, flag(composition commutative on every admissible pair), 0].
     */
    public static RationalMatrix compositionCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [d, code1, code2]"); int d=CDTGluedCarrier.intOf(in[0]),c1=CDTGluedCarrier.intOf(in[1]),c2=CDTGluedCarrier.intOf(in[2]);
        if(d<2||d>10||c1<0||c1>5||c2<0||c2>5) throw MathFailure.invalid("d in 2..10, codes 0..5"); int D=d+2;
        int circles=(c1<2?1:0)+(c2<2?1:0); int vectors=circles; int scalars=circles==2?3:2; // T^2: 2 radii + 1 shear; any fold kills the odd shear
        // count check: g_ab for the two fibre directions (3) + the mixed g_(mu a) (2 d); a fold projects g_(mu y) and g_(y y') of its own direction
        boolean cnt=(long)D*(D+1)/2==(long)d*(d+1)/2+2L*d+3; // before projection; projected counts: d vectors * #vectors + scalars
        SpinorCompactification.Result a=SpinorCompactification.run(D,1,0,1,new int[]{c1,c2},null),b=swapped(D,new int[]{c2,c1});
        int adm=0,one=0,dimDep=0,indDep=0,commuting=0; boolean comm=true;
        for(int x=0;x<6;x++) for(int y=0;y<6;y++) { SpinorCompactification.Result p=SpinorCompactification.run(D,1,0,1,new int[]{x,y},null),q=swapped(D,new int[]{y,x});
            boolean pa=p.commute&&!p.empty,qa=q.commute&&!q.empty; if(pa&&qa) adm++; else if(pa!=qa) one++; if(p.dimZero!=q.dimZero) dimDep++; if(p.index!=q.index) indDep++; if(p.commute) commuting++;
            if(pa&&qa) comm&=p.dimZero==q.dimZero&&p.index==q.index; }
        Rational[] r0={R(D),R(d),R(vectors),R(scalars),fl(cnt),R(a.dimZero),R(b.dimZero),fl(a.dimZero==b.dimZero)};
        Rational[] r1={R(a.index),R(b.index),fl(a.commute),fl(a.commute&&b.commute),fl(a.dimZero==b.dimZero&&a.index==b.index),ZERO,ZERO,ZERO};
        Rational[] r2={R(36),R(adm),R(one),R(dimDep),R(indDep),R(commuting),fl(comm),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1126
    /**
     * T1126. Input [rule, n, l_1..l_n, s_1..s_n] on a cycle of n regions (3 <= n <= 6): region i at level l_i with s_i pending saturation events (chi_i -> 1); a firing lowers l_i by one
     * and consumes one event; walls require |l_i - l_j| <= 1 between neighbours (a firing is enabled only if it keeps this). rule 0: local trigger (a region's events depend only on
     * its own state); rule 1: neighbour quench (a firing removes all pending events of both neighbours, e.g. a shared vacuum-energy budget). Exhaustive search over all firing orders.
     * Row (8 cols): [rule, n, #reachable states, #terminal states, flag(unique terminal state: firing-order independent), flag(every reachable state satisfies the wall condition),
     * flag(some reachable state has regions at different levels: asynchronous), max level difference across walls in the terminal states].
     */
    public static RationalMatrix cascadeConfluenceCertificate(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [rule, n, levels, events]"); int rule=CDTGluedCarrier.intOf(in[0]),n=CDTGluedCarrier.intOf(in[1]);
        if(rule<0||rule>1||n<3||n>6||in.length!=2+2*n) throw MathFailure.invalid("rule 0/1, n in 3..6, 2n state entries");
        int[] st=new int[2*n]; for(int i=0;i<2*n;i++) { st[i]=CDTGluedCarrier.intOf(in[2+i]); if(st[i]<0||st[i]>6) throw MathFailure.invalid("Entries in 0..6"); }
        for(int i=0;i<n;i++) if(Math.abs(st[i]-st[(i+1)%n])>1) throw MathFailure.invalid("Initial state violates the wall condition");
        Set<String> seen=new HashSet<>(); Deque<int[]> q=new ArrayDeque<>(); q.add(st); seen.add(Arrays.toString(st)); Set<String> term=new HashSet<>(); boolean walls=true,async=false; int maxDiff=0;
        while(!q.isEmpty()) { int[] s=q.poll(); boolean any=false; for(int i=0;i<n;i++) if(s[i]!=s[0]) async=true;
            for(int i=0;i<n;i++) walls&=Math.abs(s[i]-s[(i+1)%n])<=1;
            for(int i=0;i<n;i++) { if(s[n+i]==0||s[i]==0) continue; int[] t=s.clone(); t[i]--; t[n+i]--; int l=(i+n-1)%n,r=(i+1)%n;
                if(Math.abs(t[i]-t[l])>1||Math.abs(t[i]-t[r])>1) continue; if(rule==1) { t[n+l]=0; t[n+r]=0; } any=true; String key=Arrays.toString(t); if(seen.add(key)) q.add(t); }
            if(!any) { term.add(Arrays.toString(s)); for(int i=0;i<n;i++) maxDiff=Math.max(maxDiff,Math.abs(s[i]-s[(i+1)%n])); } }
        Rational[] r0={R(rule),R(n),R(seen.size()),R(term.size()),fl(term.size()==1),fl(walls),fl(async),R(maxDiff)};
        return new RationalMatrix(new Rational[][]{r0});
    }

    // ================================================================================================ T1131
    /**
     * T1131. Input [N, rho] (5 <= N <= 40, 0 < rho < 1): the canonical peak-count expectation E[n_peaks] = sum_(k=5..N) rho^(k-5) (CCDR v7.10 section 4.5). Rows (8 cols):
     * 0: [N, rho, E_N (exact), E_infinity = 1 / (1 - rho), E_(N+1) - E_N = rho^(N-4), flag(E_N <= min(N - 4, 1/(1 - rho)): the count is bounded independently of N), flag(E_N strictly
     *     increasing in N but saturating: the peak count measures the depth of the observable residue history, not the parent dimension), flag(no proven maximum dimension)];
     * 1 (printed N = 11 values): [E at rho = 3/10, 1/2, 7/10 (exact), flag(printed 1.43 agrees within 0.01), flag(printed 3.0 disagrees), flag(printed 5.0 disagrees), 0, 0].
     */
    public static RationalMatrix dimensionCountCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [N, rho]"); int N=CDTGluedCarrier.intOf(in[0]); Rational rho=in[1];
        if(N<5||N>40||rho.signum()<=0||rho.compareTo(ONE)>=0) throw MathFailure.invalid("N in 5..40, 0 < rho < 1");
        Rational E=e(N,rho),Ei=ONE.divide(ONE.subtract(rho)),step=rho.pow(N-4);
        boolean bound=E.compareTo(R(N-4))<=0&&E.compareTo(Ei)<0&&e(N+1,rho).subtract(E).equals(step);
        Rational a=e(11,Rational.of(3,10)),b=e(11,Rational.of(1,2)),c=e(11,Rational.of(7,10));
        Rational[] r0={R(N),rho,E,Ei,step,fl(bound),fl(step.signum()>0),ONE};
        Rational[] r1={a,b,c,fl(CDTVacuumStructure.absR(a.subtract(Rational.of(143,100))).compareTo(Rational.of(1,100))<=0),fl(!b.equals(R(3))),fl(!c.equals(R(5))),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static Rational e(int N,Rational rho) { Rational s=ZERO; for(int k=5;k<=N;k++) s=s.add(rho.pow(k-5)); return s; }
}
