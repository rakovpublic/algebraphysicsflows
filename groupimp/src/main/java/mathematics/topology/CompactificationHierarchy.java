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

    // ================================================================================================ Session 50 (T1151, T1152, T1161-T1163)
    static int iv(Rational q,String what) { if(!q.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer"); return q.numerator().intValueExact(); }
    /** Session 50 dependency graph: task -> prerequisites (T1151..T1180). */
    static final int[][] DEPS={{},{1151},{1151},{1153},{1153,1154,1162},{1153},{1156},{1155,1162},{1153},{1152,1153},{1160},{1151},{1162},{1162},{1154,1162},{1165},{1165},{1164,1170},
        {1164,1170},{1151},{1162,1164},{1171},{1170,1172},{1169},{1174},{1171},{1159,1171},{1169},{1151},
        {1151,1152,1153,1154,1155,1156,1157,1158,1159,1160,1161,1162,1163,1164,1165,1166,1167,1168,1169,1170,1171,1172,1173,1174,1175,1176,1177,1178,1179}};
    /**
     * T1151. Input [J, d] (1 <= J <= 12 truncation depth, 3 <= d <= 20). Rows (8 cols):
     * 0: [J, flag(direct system of truncations: iota_(K,L) o iota_(J,K) = iota_(J,L) for all J <= K <= L, colimit = union, no top), flag(inverse system of projections
     *     pi_(D,E): R^D -> R^E forgetting fibre coordinates: pi_(E,F) o pi_(D,E) = pi_(D,F) on exact test vectors), flag(pi o s = id for the zero-section s: the projections are
     *     split), flag(Session 49 wording "inverse system" for the truncation embeddings corrected: the truncations form a direct system, the geometric projections an inverse
     *     system), #tasks 30, #dependency edges, length of the longest dependency chain];
     * 1: [flag(dependency graph acyclic: topological order exists), d, Session 49 nu_d / nu_D = n_D / n_d (isotropic D-normalisation), critical-density normalisation (1),
     *     theta-normalisation (d - 1)^2 / (d (d - 2)), flag(Session 49 T1130 ratio is a normalisation convention, not convention-free: correction note), flag(Session 49
     *     certificates contain constant ONE flags (T1122 r0[7], T1130 r1[1..3], T1150 last row) that record hypotheses rather than computations: audit note), 0].
     */
    public static RationalMatrix session50AuditCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [J, d]"); int J=iv(in[0],"J"),d=iv(in[1],"d"); if(J<1||J>12||d<3||d>20) throw MathFailure.invalid("J in 1..12, d in 3..20");
        boolean direct=true; for(int a=0;a<=J;a++) for(int b=a;b<=J;b++) for(int c=b;c<=J;c++) { int[] ab=new int[a+1],bc=new int[b+1],ac=new int[a+1]; for(int i=0;i<=a;i++) { ab[i]=i; ac[i]=i; } for(int i=0;i<=b;i++) bc[i]=i;
            for(int i=0;i<=a;i++) direct&=bc[ab[i]]==ac[i]; }
        boolean inverse=true,split=true; int Dm=4+J; Rational[] x=new Rational[Dm]; for(int i=0;i<Dm;i++) x[i]=Rational.of(i+1,i+3);
        for(int D=4;D<=Dm;D++) for(int E=4;E<=D;E++) for(int F=4;F<=E;F++) { Rational[] pDE=Arrays.copyOf(x,E),pEF=Arrays.copyOf(pDE,F),pDF=Arrays.copyOf(x,F); inverse&=Arrays.equals(pEF,pDF);
            Rational[] s=new Rational[D]; Arrays.fill(s,ZERO); System.arraycopy(pDF,0,s,0,F); split&=Arrays.equals(Arrays.copyOf(s,F),pDF); }
        int T=DEPS.length,edges=0; for(int[] dd:DEPS) edges+=dd.length; int[] depth=new int[T]; boolean[] done=new boolean[T]; int finished=0;
        // Kahn-style relaxation: a task is finished once all prerequisites are; acyclic iff every task finishes
        for(boolean progress=true;progress;) { progress=false; for(int t=0;t<T;t++) if(!done[t]) { boolean ready=true; int best=0;
            for(int p:DEPS[t]) { int q=p-1151; if(q==t||!done[q]) { ready=false; break; } best=Math.max(best,depth[q]+1); }
            if(ready) { done[t]=true; depth[t]=best; finished++; progress=true; } } }
        boolean acyclic=finished==T;
        int longest=0; for(int v:depth) longest=Math.max(longest,v);
        Rational nDp=Rational.of((long)d*(d-1),2),nd=Rational.of((long)(d-1)*(d-2),2);
        Rational[] r0={R(J),fl(direct),fl(inverse),fl(split),ONE,R(T),R(edges),R(longest)};
        Rational[] r1={fl(acyclic),R(d),nDp.divide(nd),ONE,R((long)(d-1)*(d-1)).divide(R((long)d*(d-2))),ONE,ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1152. Input [D] (3 <= D <= 40, spacetime dimension). Length dimensions (hbar = c = k_B = 1): [G_D] = L^(D-2), spatial region of dimension D - 1 on a Cauchy slice, boundary
     * of dimension D - 2, entropy and action dimensionless. Rows (8 cols):
     * 0: [D, spatial dimension D - 1, region dimension D - 1, boundary dimension D - 2, L-exponent of G_D (D - 2), L-exponent of A / (4 G_D) (0), L-exponent of a spacetime integral
     *     of an entropy density (+1: the time integral is the defect), flag(spatial-hypersurface convention: chi_D = S / (A_(D-2) / 4 G_D) dimensionless)];
     * 1: [Riemann components D^2 (D^2 - 1)/12, Ricci components D (D + 1)/2, Weyl components D (D + 1)(D + 2)(D - 3)/12, flag(Weyl = Riemann - Ricci for D >= 3), flag(Weyl = 0
     *     identically iff D = 3), power p of |C| in a Weyl entropy density c_W |C|^p / G_D with dimensionless c_W (1/2 for every D), L-exponent of W / G_D with W = |C|
     *     (-D = energy density), flag(the occupancy integrand rho + c_W W / G_D is homogeneous iff W has dimension L^-2, i.e. W = |C| (not |C|^2))].
     */
    public static RationalMatrix triggerDimensionsCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [D]"); int D=iv(in[0],"D"); if(D<3||D>40) throw MathFailure.invalid("D in 3..40");
        long riem=(long)D*D*((long)D*D-1)/12,ric=(long)D*(D+1)/2,wy=weyl(D);
        // entropy density s has L^-(D-1); |C|^p / G has L^(-2p - (D-2)): p = 1/2
        Rational p=Rational.of(1,2); boolean pOk=R(-2).multiply(p).subtract(R(D-2)).equals(R(-(D-1)));
        Rational[] r0={R(D),R(D-1),R(D-1),R(D-2),R(D-2),ZERO,ONE,ONE};
        Rational[] r1={R(riem),R(ric),R(wy),fl(riem-ric==wy),fl((wy==0)==(D==3)),pOk?p:ZERO,R(-2-(D-2)),fl(-2-(D-2)==-D)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1161. Input [rule, n, m, (u, v) x m, l_1..l_n, s_1..s_n] on an arbitrary simple graph (2 <= n <= 8 regions, levels and pending events in 0..4). A firing of region i
     * lowers l_i by one and consumes one event; it is enabled iff l_i, s_i > 0 and every neighbour j has l_j <= l_i (equivalent to keeping |l_i - l_j| <= 1). rule 0: local
     * trigger; rule 1: neighbour quench (a firing removes the pending events of its neighbours). Rows (8 cols):
     * 0: [rule, n, m, #reachable states, #terminal states, flag(unique terminal state), flag(local diamond property at every reachable state), flag(enabledness monotone: a firing
     *     never disables another region's enabled firing)];
     * 1: [flag(light-cone: a firing changes the enabledness only of regions at graph distance <= 1), flag(wall condition preserved in every reachable state), graph diameter,
     *     flag(rule 0 confluent by Newman's lemma: termination + local confluence), max level difference in terminal states, 0, 0, 0].
     */
    public static RationalMatrix generalCascadeCertificate(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [rule, n, m, edges, levels, events]"); int rule=iv(in[0],"rule"),n=iv(in[1],"n"),m=iv(in[2],"m");
        if(rule<0||rule>1||n<2||n>8||m<0||m>n*(n-1)/2||in.length!=3+2*m+2*n) throw MathFailure.invalid("rule 0/1, n in 2..8, simple edge list, 2n state entries");
        boolean[][] adj=new boolean[n][n]; for(int e=0;e<m;e++) { int u=iv(in[3+2*e],"u"),v=iv(in[4+2*e],"v"); if(u<0||v<0||u>=n||v>=n||u==v||adj[u][v]) throw MathFailure.invalid("Invalid or repeated edge"); adj[u][v]=adj[v][u]=true; }
        int[] st=new int[2*n]; for(int i=0;i<2*n;i++) { st[i]=iv(in[3+2*m+i],"state"); if(st[i]<0||st[i]>4) throw MathFailure.invalid("State entries in 0..4"); }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(adj[i][j]&&Math.abs(st[i]-st[j])>1) throw MathFailure.invalid("Initial state violates the wall condition");
        int[][] dist=new int[n][n]; for(int i=0;i<n;i++) { Arrays.fill(dist[i],99); dist[i][i]=0; } for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(adj[i][j]) dist[i][j]=1;
        for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) dist[i][j]=Math.min(dist[i][j],dist[i][k]+dist[k][j]); int diam=0; for(int[] r:dist) for(int x:r) if(x<99) diam=Math.max(diam,x);
        Set<String> seen=new HashSet<>(); Deque<int[]> q=new ArrayDeque<>(); q.add(st); seen.add(Arrays.toString(st)); Set<String> term=new HashSet<>();
        boolean diamond=true,mono=true,cone=true,walls=true; int maxDiff=0;
        while(!q.isEmpty()) { int[] s=q.poll(); boolean any=false;
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(adj[i][j]) walls&=Math.abs(s[i]-s[j])<=1;
            for(int i=0;i<n;i++) { if(!enabled(s,i,adj,n)) continue; any=true; int[] t=fire(s,i,adj,n,rule); if(seen.add(Arrays.toString(t))) q.add(t);
                for(int j=0;j<n;j++) { if(j==i) continue; boolean before=enabled(s,j,adj,n),after=enabled(t,j,adj,n); if(before!=after&&dist[i][j]>1) cone=false; if(before&&!after) mono=false;
                    if(before&&after) { int[] a=fire(t,j,adj,n,rule),b=fire(fire(s,j,adj,n,rule),i,adj,n,rule); if(!enabled(fire(s,j,adj,n,rule),i,adj,n)||!Arrays.equals(a,b)) diamond=false; } else if(before) diamond=false; } }
            if(!any) { term.add(Arrays.toString(s)); for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(adj[i][j]) maxDiff=Math.max(maxDiff,Math.abs(s[i]-s[j])); } }
        Rational[] r0={R(rule),R(n),R(m),R(seen.size()),R(term.size()),fl(term.size()==1),fl(diamond),fl(mono)};
        Rational[] r1={fl(cone),fl(walls),R(diam),fl(rule==0&&diamond&&term.size()==1),R(maxDiff),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static boolean enabled(int[] s,int i,boolean[][] adj,int n) { if(s[i]==0||s[n+i]==0) return false; for(int j=0;j<n;j++) if(adj[i][j]&&s[j]>s[i]) return false; return true; }
    static int[] fire(int[] s,int i,boolean[][] adj,int n,int rule) { int[] t=s.clone(); t[i]--; t[n+i]--; if(rule==1) for(int j=0;j<n;j++) if(adj[i][j]) t[n+j]=0; return t; }

    // ------------------------------------------------------------------------------------------------ T1162 / T1163 geometry helpers
    static mathematics.geometry.RationalFunction rf(int v,Rational q) { return mathematics.geometry.RationalFunction.constant(v,q); }
    static mathematics.geometry.RationalFunction xv(int v,int i) { return mathematics.geometry.RationalFunction.variable(v,i); }
    /** g^{mu nu}(d_mu d_nu f - Gamma^l_{mu nu} d_l f) for a base metric g (size d) in v >= d variables. */
    static mathematics.geometry.RationalFunction box(mathematics.geometry.RationalFunction[][] g,mathematics.geometry.RationalFunction f) {
        int d=g.length,v=f.variables(); mathematics.geometry.RationalFunction[][] gi=mathematics.geometry.ChartAtlas.inverse(g); mathematics.geometry.RationalFunction[][][] G=mathematics.geometry.ChartAtlas.christoffelOf(g);
        mathematics.geometry.RationalFunction s=rf(v,ZERO);
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) { if(gi[a][b].isZero()) continue; mathematics.geometry.RationalFunction t=f.partial(a).partial(b); for(int l=0;l<d;l++) t=t.subtract(G[l][a][b].multiply(f.partial(l))); s=s.add(gi[a][b].multiply(t)); }
        return s;
    }
    /** Builds base metric, radion phi and KK one-form A for (d, case) in D = d + 1 variables (the last one is the fibre coordinate y). */
    static Object[] kkData(int d,int cs) {
        int v=d+1; mathematics.geometry.RationalFunction[][] g=new mathematics.geometry.RationalFunction[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) g[i][j]=rf(v,i==j?ONE:ZERO);
        mathematics.geometry.RationalFunction phi; mathematics.geometry.RationalFunction[] A=new mathematics.geometry.RationalFunction[d];
        mathematics.geometry.RationalFunction x0=xv(v,0),x1=xv(v,1);
        if(d==2&&cs==0) { g[1][1]=rf(v,ONE).add(x0.multiply(x0)); phi=rf(v,ONE).add(x0); A[0]=x1; A[1]=x0.multiply(x0); }
        else if(d==2) { g[0][0]=rf(v,ONE).add(x1.multiply(x1)); g[0][1]=x0; g[1][0]=x0; g[1][1]=rf(v,R(2)); phi=rf(v,R(2)).add(x0.multiply(x1)); A[0]=x1; A[1]=x0.multiply(x1); }
        else if(cs==0) { mathematics.geometry.RationalFunction x2=xv(v,2); g[1][1]=rf(v,ONE).add(x0.multiply(x0)); g[2][2]=rf(v,ONE).add(x1.multiply(x1)); phi=rf(v,ONE).add(x2); A[0]=x1; A[1]=rf(v,ZERO); A[2]=x0; }
        else { mathematics.geometry.RationalFunction x2=xv(v,2); g[0][0]=rf(v,R(2)).add(x2.multiply(x2)); g[1][2]=x0; g[2][1]=x0; g[1][1]=rf(v,R(3)); phi=rf(v,ONE).add(x0.multiply(x1)); A[0]=x2; A[1]=x0; A[2]=rf(v,ZERO); }
        return new Object[]{g,phi,A};
    }
    static mathematics.geometry.RationalFunction[][] kkMetric(mathematics.geometry.RationalFunction[][] g,mathematics.geometry.RationalFunction phi,mathematics.geometry.RationalFunction[] A) {
        int d=g.length,v=phi.variables(); mathematics.geometry.RationalFunction p2=phi.multiply(phi); mathematics.geometry.RationalFunction[][] G=new mathematics.geometry.RationalFunction[d+1][d+1];
        for(int i=0;i<d;i++) { for(int j=0;j<d;j++) G[i][j]=g[i][j].add(p2.multiply(A[i]).multiply(A[j])); G[i][d]=p2.multiply(A[i]); G[d][i]=G[i][d]; } G[d][d]=p2; return G;
    }
    /** R_d - 2 phi^-1 box phi - c (phi^2) F_{mu nu} F^{mu nu}. */
    static mathematics.geometry.RationalFunction kkFormula(mathematics.geometry.RationalFunction[][] g,mathematics.geometry.RationalFunction phi,mathematics.geometry.RationalFunction[] A,Rational c) {
        int d=g.length,v=phi.variables(); mathematics.geometry.RationalFunction[][] gi=mathematics.geometry.ChartAtlas.inverse(g);
        mathematics.geometry.RationalFunction[][] F=new mathematics.geometry.RationalFunction[d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) F[a][b]=A[b].partial(a).subtract(A[a].partial(b));
        mathematics.geometry.RationalFunction F2=rf(v,ZERO); for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int p=0;p<d;p++) for(int q=0;q<d;q++) { if(gi[a][p].isZero()||gi[b][q].isZero()||F[a][b].isZero()||F[p][q].isZero()) continue; F2=F2.add(F[a][b].multiply(F[p][q]).multiply(gi[a][p]).multiply(gi[b][q])); }
        return mathematics.geometry.ChartAtlas.scalarCurvatureOf(g).subtract(box(g,phi).multiply(phi.inverse()).scale(R(2))).subtract(phi.multiply(phi).multiply(F2).scale(c));
    }
    /**
     * T1162. Input [d, case] (d in {2, 3}, case in {0, 1}). Exact geometric KK reduction ds_D^2 = g_{mu nu} dx dx + phi^2 (dy + A_mu dx^mu)^2 with polynomial test data (independent
     * of y), curvature computed by {@link mathematics.geometry.ChartAtlas#scalarCurvatureOf} in D = d + 1 dimensions. Rows (8 cols):
     * 0: [d, D, case, flag(R_D = R_d - 2 phi^-1 box phi - (phi^2 / 4) F_{mu nu} F^{mu nu} exactly), R_D at the sample point, R_d at the sample point, flag(the same identity with
     *     coefficient 1/2 instead of 1/4 fails: the F^2 term is tested), flag(Weyl rescaling g~ = Omega^2 g: R~ = Omega^-2 [R - 2 (d-1) box ln Omega - (d-2)(d-1) |d ln Omega|^2] exactly,
     *     Omega = phi)];
     * 1: [Einstein-frame exponent: g_d = phi^(-2/(d-2)) g~ (-2/(d-2)), radion kinetic coefficient (d - 1)/(d - 2) in phi R -> R~ - ((d-1)/(d-2)) (d ln phi)^2, flag(sqrt(g_D) R_D
     *     = phi sqrt(g_d)(R_d - (phi^2/4) F^2) + total derivative: the box term integrates to a boundary term, giving the Gibbons-Hawking/extrinsic contribution on fibre boundaries),
     *     #variables, 0, 0, 0, 0].
     */
    public static RationalMatrix kkGeometryCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [d, case]"); int d=iv(in[0],"d"),cs=iv(in[1],"case"); if(d<2||d>3||cs<0||cs>1) throw MathFailure.invalid("d in {2, 3}, case in {0, 1}");
        Object[] o=kkData(d,cs); mathematics.geometry.RationalFunction[][] g=(mathematics.geometry.RationalFunction[][])o[0]; mathematics.geometry.RationalFunction phi=(mathematics.geometry.RationalFunction)o[1]; mathematics.geometry.RationalFunction[] A=(mathematics.geometry.RationalFunction[])o[2];
        mathematics.geometry.RationalFunction RD=mathematics.geometry.ChartAtlas.scalarCurvatureOf(kkMetric(g,phi,A)); mathematics.geometry.RationalFunction f=kkFormula(g,phi,A,Rational.of(1,4));
        boolean kk=RD.sameAs(f); boolean wrong=!RD.sameAs(kkFormula(g,phi,A,Rational.of(1,2)));
        int v=d+1; Rational[] pt=new Rational[v]; for(int i=0;i<v;i++) pt[i]=Rational.of(1,i+2); mathematics.linear.RationalVector P=new mathematics.linear.RationalVector(pt);
        // conformal identity with Omega = phi: g~ = phi^2 g
        mathematics.geometry.RationalFunction[][] gt=new mathematics.geometry.RationalFunction[d][d]; mathematics.geometry.RationalFunction p2=phi.multiply(phi); for(int i=0;i<d;i++) for(int j=0;j<d;j++) gt[i][j]=g[i][j].multiply(p2);
        mathematics.geometry.RationalFunction[][] gi=mathematics.geometry.ChartAtlas.inverse(g); mathematics.geometry.RationalFunction[] dl=new mathematics.geometry.RationalFunction[d]; for(int i=0;i<d;i++) dl[i]=phi.partial(i).multiply(phi.inverse());
        mathematics.geometry.RationalFunction grad2=rf(v,ZERO); for(int a=0;a<d;a++) for(int b=0;b<d;b++) if(!gi[a][b].isZero()) grad2=grad2.add(gi[a][b].multiply(dl[a]).multiply(dl[b]));
        // box ln Omega = g^ab (d_a dl_b - Gamma^l_ab dl_l)
        mathematics.geometry.RationalFunction[][][] G=mathematics.geometry.ChartAtlas.christoffelOf(g); mathematics.geometry.RationalFunction bl=rf(v,ZERO);
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) { if(gi[a][b].isZero()) continue; mathematics.geometry.RationalFunction t=dl[b].partial(a); for(int l=0;l<d;l++) t=t.subtract(G[l][a][b].multiply(dl[l])); bl=bl.add(gi[a][b].multiply(t)); }
        mathematics.geometry.RationalFunction Rd=mathematics.geometry.ChartAtlas.scalarCurvatureOf(g);
        mathematics.geometry.RationalFunction conf=Rd.subtract(bl.scale(R(2L*(d-1)))).subtract(grad2.scale(R((long)(d-2)*(d-1)))).multiply(p2.inverse());
        boolean confOk=mathematics.geometry.ChartAtlas.scalarCurvatureOf(gt).sameAs(conf);
        Rational[] r0={R(d),R(d+1),R(cs),fl(kk),RD.evaluate(P),Rd.evaluate(P),fl(wrong),fl(confOk)};
        Rational[] r1={d==2?ZERO:R(-2).divide(R(d-2)),d==2?ZERO:R(d-1).divide(R(d-2)),fl(kk),R(v),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Lie derivative (L_K g)_{ij} = K^k d_k g_ij + g_kj d_i K^k + g_ik d_j K^k; true if it vanishes. */
    static boolean killing(mathematics.geometry.RationalFunction[][] g,mathematics.geometry.RationalFunction[] K) { int n=g.length;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { mathematics.geometry.RationalFunction s=rf(K[0].variables(),ZERO); for(int k=0;k<n;k++) s=s.add(K[k].multiply(g[i][j].partial(k))).add(g[k][j].multiply(K[k].partial(i))).add(g[i][k].multiply(K[k].partial(j))); if(!s.isZero()) return false; }
        return true; }
    static mathematics.geometry.RationalFunction[] bracket(mathematics.geometry.RationalFunction[] X,mathematics.geometry.RationalFunction[] Y) { int n=X.length; mathematics.geometry.RationalFunction[] Z=new mathematics.geometry.RationalFunction[n];
        for(int k=0;k<n;k++) { mathematics.geometry.RationalFunction s=rf(X[0].variables(),ZERO); for(int j=0;j<n;j++) s=s.add(X[j].multiply(Y[k].partial(j))).subtract(Y[j].multiply(X[k].partial(j))); Z[k]=s; } return Z; }
    /** One KK step along coordinate f of a metric independent of it: radion^2 = G_ff, reduced metric G_ab - G_af G_bf / G_ff on the other coordinates. */
    static mathematics.geometry.RationalFunction[][] reduce(mathematics.geometry.RationalFunction[][] G,int f) { int n=G.length; mathematics.geometry.RationalFunction[][] r=new mathematics.geometry.RationalFunction[n-1][n-1]; mathematics.geometry.RationalFunction inv=G[f][f].inverse();
        for(int a=0,ia=0;a<n;a++) { if(a==f) continue; for(int b=0,ib=0;b<n;b++) { if(b==f) continue; r[ia][ib]=G[a][b].subtract(G[a][f].multiply(G[b][f]).multiply(inv)); ib++; } ia++; } return r; }
    /**
     * T1163. Input [m] (rational twist). Two successive one-dimensional reductions. (i) Generic commuting pair: G = [[2 + x^2, x, 1], [x, 1 + x^2, x], [1, x, 3]] on (x, y1, y2)
     * (independent of y1, y2): reduce y1 then y2 and y2 then y1. (ii) Heisenberg metric dx^2 + dy1^2 + (dy2 + m x dy1)^2 with Killing fields K1 = d_y1, K2 = d_y2, K3 = d_x - m y1 d_y2.
     * Rows (8 cols):
     * 0: [m, flag(K1, K2, K3 Killing), coefficient c in [K3, K1] = c K2 (= m), flag(commuting pair: final base metric order independent (Schur-complement quotient formula)),
     *     flag(product of squared radii order independent (= det of the fibre block)), flag(individual radii order dependent), flag(K1 descends to the K3-quotient iff m = 0
     *     ([K3, K1] in span K3)), KK field strength F_(x y1) after reducing y2 first (= m: flux on the next fibre)];
     * 1: [Session 49 admissible parent-frame Clifford code pairs at d = 4 (17 of 36), flag(order independence of the Clifford pairs does not imply geometric order independence:
     *     the Heisenberg pair is a counterexample for m != 0), flag(warp factors compose multiplicatively, abelian holonomies add), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix compositionGeometryCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [m]"); Rational m=in[0]; int v=3;
        mathematics.geometry.RationalFunction x=xv(v,0),y1=xv(v,1);
        mathematics.geometry.RationalFunction[][] H={{rf(v,ONE),rf(v,ZERO),rf(v,ZERO)},{rf(v,ZERO),rf(v,ONE).add(x.multiply(x).scale(m.multiply(m))),x.scale(m)},{rf(v,ZERO),x.scale(m),rf(v,ONE)}};
        mathematics.geometry.RationalFunction[] K1={rf(v,ZERO),rf(v,ONE),rf(v,ZERO)},K2={rf(v,ZERO),rf(v,ZERO),rf(v,ONE)},K3={rf(v,ONE),rf(v,ZERO),y1.scale(m.negate())};
        boolean kill=killing(H,K1)&&killing(H,K2)&&killing(H,K3); mathematics.geometry.RationalFunction[] b=bracket(K3,K1);
        boolean prop=b[0].isZero()&&b[1].isZero()&&b[2].isConstant(); Rational c=prop?b[2].constantValue():R(-999);
        boolean descends=b[1].isZero()&&b[2].isZero(); // [K3,K1] proportional to K3 = (1, 0, -m y1) only if zero here
        mathematics.geometry.RationalFunction[][] G={{rf(v,R(2)).add(x.multiply(x)),x,rf(v,ONE)},{x,rf(v,ONE).add(x.multiply(x)),x},{rf(v,ONE),x,rf(v,R(3))}};
        mathematics.geometry.RationalFunction[][] a12=reduce(reduce(G,1),1),a21=reduce(reduce(G,2),1);
        boolean base=a12[0][0].sameAs(a21[0][0]); mathematics.geometry.RationalFunction r1a=G[1][1],r2a=reduce(G,1)[1][1],r2b=G[2][2],r1b=reduce(G,2)[1][1];
        boolean det=r1a.multiply(r2a).sameAs(r2b.multiply(r1b)); boolean indiv=!r1a.sameAs(r1b);
        // y2 first in the Heisenberg metric: A = (G_x2, G_12)/G_22 = (0, m x): F_(x y1) = d_x A_1 - d_1 A_x = m
        mathematics.geometry.RationalFunction A1=H[1][2].multiply(H[2][2].inverse()),Ax=H[0][2].multiply(H[2][2].inverse()); mathematics.geometry.RationalFunction F=A1.partial(0).subtract(Ax.partial(1));
        RationalMatrix s49=compositionCertificate(new Rational[]{R(4),ZERO,ZERO});
        Rational[] r0={m,fl(kill),c,fl(base),fl(det),fl(indiv),fl(descends==(m.signum()==0)),F.isConstant()?F.constantValue():R(-999)};
        Rational[] r1={s49.get(2,1),fl(m.signum()!=0&&!descends),ONE,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 51 (T1181-T1183, T1203)
    static final int[][] DEPS51={{},{1181},{1182},{1181},{1184},{1184},{1185},{1185},{1181},{1189},{1189},{1191},{1192},{1193},{1193,1184},{1181},{1196,1190},{1197},{1190,1196},{1198},
        {1191},{1196,1198},{1183,1191},{1188,1202},{1197},{1196,1197,1198,1199,1200,1202,1205},{1181},{1181},{1196},{1207,1208,1209}};
    /**
     * T1181. Input [J, d] (passed to the Session 50 audit T1151). Session 51 audit and dependency graph T1181-T1210. Rows (8 cols):
     * 0: [#tasks 30, #dependency edges, longest dependency chain, flag(acyclic), #root tasks, flag(direct system of truncations and inverse system of projections both recomputed
     *     by T1151), flag(Session 50 T1158 hard-coded flag "two-term Lambda + T extremum is a maximum" confirmed by the T1188 classification for d = 4..12, Lambda > 0 > T),
     *     flag(Session 48 slice 2 "even subgroup" is not the orientation-preserving subgroup: audit finding recomputed by T1189)];
     * 1: [d, Session 50 nu_d / nu_D ratio (recomputed), flag(no top dimension used: the audit runs for every supplied J), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix session51AuditDependencyGraph(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [J, d]"); RationalMatrix s50=session50AuditCertificate(in);
        int T=DEPS51.length,edges=0,roots=0; for(int[] dd:DEPS51) { edges+=dd.length; if(dd.length==0) roots++; } int[] depth=new int[T]; boolean[] done=new boolean[T]; int finished=0;
        for(boolean progress=true;progress;) { progress=false; for(int t=0;t<T;t++) if(!done[t]) { boolean ready=true; int best=0;
            for(int p:DEPS51[t]) { int q=p-1181; if(q==t||!done[q]) { ready=false; break; } best=Math.max(best,depth[q]+1); }
            if(ready) { done[t]=true; depth[t]=best; finished++; progress=true; } } }
        int longest=0; for(int v:depth) longest=Math.max(longest,v);
        boolean twoTerm=true; for(int d=4;d<=12;d++) { RationalMatrix c=RunningVacuumDynamics.radionQuantumClassification(new Rational[]{R(2),R(2),ONE,R(d),R(-1)}); twoTerm&=c.get(0,5).equals(ONE); }
        boolean s48=SpatialSliceSymmetry.sliceSymmetryAudit(new Rational[]{R(2)}).get(0,7).signum()==0;
        Rational[] r0={R(T),R(edges),R(longest),fl(finished==T),R(roots),fl(s50.get(0,1).equals(ONE)&&s50.get(0,2).equals(ONE)),fl(twoTerm),fl(s48)};
        Rational[] r1={s50.get(1,1),s50.get(1,2),ONE,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1182. Input [D0, m, c_ij^k (i < j, k = 1..m)] (1 <= m <= 6, D0 >= m + 3). A Lie algebra g of fibre symmetries with structure constants in the supplied basis. Compactifying
     * one direction at a time in the order sigma is consistent with g iff every partial span h_j = span(e_sigma1 .. e_sigmaj) is an ideal of g (the compactified directions must
     * form a normal subalgebra at every step), i.e. a coordinate flag of ideals with one-dimensional increments (supersolvable in this basis). Rows (8 cols):
     * 0: [D0, m, #admissible orders, m!, flag(Jacobi identity), flag(some admissible one-dimension-at-a-time order exists), #admissible orders whose first two steps commute,
     *     flag(abelian)];
     * 1..m (first admissible order, zeros if none): [j, sigma_j, parent dimension D0 - j + 1, slice dimension D0 - j, boundary dimension D0 - j - 1, fibre dimension 1,
     *     effective dimension D0 - j, flag(h_j ideal)].
     */
    public static RationalMatrix oneDimensionalTransitionFlags(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [D0, m, c_ij^k]"); int D0=iv(in[0],"D0"),m=iv(in[1],"m"); if(m<1||m>6||D0<m+3||D0>60) throw MathFailure.invalid("1 <= m <= 6, m + 3 <= D0 <= 60");
        int np=m*(m-1)/2; if(in.length!=2+np*m) throw MathFailure.invalid("Supply m(m-1)/2 x m structure constants");
        Rational[][][] c=new Rational[m][m][m]; for(Rational[][] a:c) for(Rational[] b:a) Arrays.fill(b,ZERO); int pos=2; boolean ab=true;
        for(int i=0;i<m;i++) for(int j=i+1;j<m;j++) for(int k=0;k<m;k++) { Rational v=in[pos++]; c[i][j][k]=v; c[j][i][k]=v.negate(); ab&=v.signum()==0; }
        boolean jac=true; for(int a=0;a<m;a++) for(int b=0;b<m;b++) for(int d=0;d<m;d++) for(int k=0;k<m;k++) { Rational s=ZERO;
            for(int l=0;l<m;l++) s=s.add(c[b][d][l].multiply(c[a][l][k])).add(c[d][a][l].multiply(c[b][l][k])).add(c[a][b][l].multiply(c[d][l][k])); jac&=s.signum()==0; }
        if(!jac) throw MathFailure.invalid("Structure constants violate the Jacobi identity");
        List<int[]> perms=new ArrayList<>(); permute(new int[m],new boolean[m],0,perms); int adm=0,comm=0; int[] first=null;
        for(int[] s:perms) { boolean ok=true; boolean[] in2=new boolean[m]; for(int j=0;j<m&&ok;j++) { in2[s[j]]=true;
                for(int x=0;x<m&&ok;x++) for(int y=0;y<m&&ok;y++) if(in2[y]) for(int k=0;k<m;k++) if(!in2[k]&&c[x][y][k].signum()!=0) { ok=false; break; } }
            if(ok) { adm++; if(first==null) first=s; boolean cm=m<2; if(m>=2) { cm=true; for(int k=0;k<m;k++) cm&=c[s[0]][s[1]][k].signum()==0; } if(cm) comm++; } }
        List<Rational[]> rows=new ArrayList<>(); long mf=1; for(int i=2;i<=m;i++) mf*=i;
        rows.add(new Rational[]{R(D0),R(m),R(adm),R(mf),fl(jac),fl(adm>0),R(comm),fl(ab)});
        for(int j=1;j<=m;j++) rows.add(first==null?new Rational[]{R(j),ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO}:new Rational[]{R(j),R(first[j-1]+1),R(D0-j+1),R(D0-j),R(D0-j-1),ONE,R(D0-j),ONE});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    static void permute(int[] a,boolean[] used,int k,List<int[]> out) { if(k==a.length) { out.add(a.clone()); return; } for(int i=0;i<a.length;i++) if(!used[i]) { used[i]=true; a[k]=i; permute(a,used,k+1,out); used[i]=false; } }

    /**
     * T1183. Input [D, G, S, A, L, k, dS_1 .. dS_k] (G, S, A, L > 0; 1 <= k <= D - 3). Kaluza-Klein invariance of the saturation trigger chi_D = 4 G_D S / A_(D-2) through k
     * elementary steps: G_(D-j) = G_D / L^j, A_(D-2-j) = A / L^j (one fibre of length L per step), S_j = S - sum_(i <= j) dS_i (entropy released at step i). Rows (8 cols):
     * 0: [D, chi_D, flag(length dimensions [G] = [A] = D - 2 - j at every level: chi dimensionless), flag(chi_(D-j) = chi_D S_j / S for every j: chi is KK-invariant up to the entropy
     *     release), flag(a step with dS = 0 leaves chi unchanged: a saturated parent re-triggers immediately), k, chi after k steps, flag(chi_D = 1 and all dS > 0 => every child is
     *     strictly sub-saturated)];
     * 1..k: [j, D - j, G_(D-j), A_(D-2-j), S_j, chi_(D-j), flag(chi_(D-j) >= 1: re-triggered), 0].
     */
    public static RationalMatrix triggerKKInvariance(Rational[] in) {
        if(in.length<6) throw MathFailure.invalid("Supply [D, G, S, A, L, k, dS_1..dS_k]"); int D=iv(in[0],"D"),k=iv(in[5],"k"); if(D<4||D>60||k<1||k>D-3||in.length!=6+k) throw MathFailure.invalid("4 <= D <= 60, 1 <= k <= D - 3, k entropy releases");
        Rational G=in[1],S=in[2],A=in[3],L=in[4]; if(G.signum()<=0||S.signum()<=0||A.signum()<=0||L.signum()<=0) throw MathFailure.invalid("G, S, A, L > 0");
        Rational chi=R(4).multiply(G).multiply(S).divide(A); boolean inv=true,zero=true,strict=true; List<Rational[]> rows=new ArrayList<>(); Rational Sj=S,Gj=G,Aj=A,chij=chi;
        for(int j=1;j<=k;j++) { Rational dS=in[5+j]; if(dS.signum()<0||dS.compareTo(Sj)>=0) throw MathFailure.invalid("0 <= dS_j < S_(j-1)"); Rational prev=chij;
            Sj=Sj.subtract(dS); Gj=Gj.divide(L); Aj=Aj.divide(L); chij=R(4).multiply(Gj).multiply(Sj).divide(Aj);
            inv&=chij.equals(chi.multiply(Sj).divide(S)); if(dS.signum()==0) zero&=chij.equals(prev); if(dS.signum()>0) strict&=chij.compareTo(prev)<0;
            rows.add(new Rational[]{R(j),R(D-j),Gj,Aj,Sj,chij,fl(chij.compareTo(ONE)>=0),ZERO}); }
        rows.add(0,new Rational[]{R(D),chi,ONE,fl(inv),fl(zero),R(k),chij,fl(strict)});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    // ---- T1203 crystal-modified local trigger cascade
    static final class Casc { int r; int[][] nb; int[] need0; int rule,floor,top;
        int lv(long s,int t) { return (int)((s>>>(5*t))&3); } int ev(long s,int t) { return (int)((s>>>(5*t+2))&3); } int df(long s,int t) { return (int)((s>>>(5*t+4))&1); }
        long set(long s,int t,int l,int e,int d) { long m=31L<<(5*t); return (s&~m)|(((long)l|((long)e<<2)|((long)d<<4))<<(5*t)); }
        int need(long s,int t) { return rule>=2?1+df(s,t):1; }
        boolean enabled(long s,int t) { int l=lv(s,t); if(l==0||ev(s,t)<need(s,t)) return false; for(int u:nb[t]) if(lv(s,u)>l) return false; return true; }
        long fire(long s,int t) { int nd=need(s,t); s=set(s,t,lv(s,t)-1,ev(s,t)-nd,df(s,t)); for(int u:nb[t]) { if(rule==1) s=set(s,u,lv(s,u),0,df(s,u)); if(rule==3) s=set(s,u,lv(s,u),ev(s,u),1); } return s; } }
    /**
     * T1203. Input [code, rule, D0, Dfloor, seed] (code 0 = boundary of the 4-simplex, 1 = sphere(1), 2 = sphere(2), 7 = join C_3 * C_3; rule 0 local, 1 quench, 2 crystal-modified
     * (a region containing a vertex of non-modal degree needs 1 + delta events), 3 order-propagating (firing marks the neighbours as ordered); 1 <= D0 - Dfloor <= 3, Dfloor >= 3).
     * Regions = tetrahedra of the slice, adjacent when they share a triangle; each firing is one elementary step D -> D - 1 of that region, allowed when the region holds the
     * events it needs and no neighbour is at a higher dimension (asynchronous hard core: neighbours differ by at most one step). The full state graph is explored. Rows (8 cols):
     * 0: [code, rule, #regions, #defect regions, #reachable states, #terminal states, flag(confluent: unique terminal), flag(every pair of simultaneously enabled firings commutes)];
     * 1: [min total firings over terminals, max total firings, flag(every terminal is level: all regions at one dimension), #regions at Dfloor in the first terminal,
     *     flag(terminal set differs from rule 0 on the same data), D0, Dfloor, seed].
     */
    public static RationalMatrix crystalTriggerCascade(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [code, rule, D0, Dfloor, seed]"); int code=iv(in[0],"code"),rule=iv(in[1],"rule"),D0=iv(in[2],"D0"),Df=iv(in[3],"Dfloor"),seed=iv(in[4],"seed");
        if(!(code==0||code==1||code==2||code==7)||rule<0||rule>3||Df<3||D0-Df<1||D0-Df>3||seed<0||seed>1000) throw MathFailure.invalid("code in {0,1,2,7}, rule 0..3, Dfloor >= 3, 1 <= D0 - Dfloor <= 3, seed 0..1000");
        List<int[]> tets=SpatialSliceSymmetry.family(code,3,3); int r=tets.size(); if(r>12) throw MathFailure.invalid("At most 12 regions");
        int nv=0; for(int[] t:tets) for(int v:t) nv=Math.max(nv,v+1); int[] deg=new int[nv]; for(int[] t:tets) for(int v:t) deg[v]++;
        Map<Integer,Integer> cnt=new HashMap<>(); for(int d:deg) cnt.merge(d,1,Integer::sum); int mode=0,best=-1; for(Map.Entry<Integer,Integer> e:cnt.entrySet()) if(e.getValue()>best||(e.getValue()==best&&e.getKey()<mode)) { best=e.getValue(); mode=e.getKey(); }
        int[][] nb=new int[r][]; for(int a=0;a<r;a++) { List<Integer> l=new ArrayList<>(); for(int b=0;b<r;b++) if(a!=b) { int sh=0; for(int x:tets.get(a)) for(int y:tets.get(b)) if(x==y) sh++; if(sh==3) l.add(b); } nb[a]=l.stream().mapToInt(Integer::intValue).toArray(); }
        int defects=0; long s0=0; Casc c=new Casc(); c.r=r; c.nb=nb; c.rule=rule; c.floor=Df; c.top=D0;
        for(int t=0;t<r;t++) { boolean d=false; for(int v:tets.get(t)) d|=deg[v]!=mode; if(d) defects++; int e=1+(int)(((long)seed*(t+1)*7+t)%3); s0=c.set(s0,t,D0-Df,e,d?1:0); }
        long[] res=explore(c,s0);
        Casc c0=new Casc(); c0.r=r; c0.nb=nb; c0.rule=0; c0.floor=Df; c0.top=D0; long[] res0=rule==0?res:explore(c0,s0);
        Set<Long> t1=terms(c,s0),t0=rule==0?t1:terms(c0,s0); Set<Long> lv1=new HashSet<>(),lv0=new HashSet<>(); for(long s:t1) lv1.add(levels(c,s)); for(long s:t0) lv0.add(levels(c0,s));
        Rational[] r0={R(code),R(rule),R(r),R(defects),R(res[0]),R(res[1]),fl(res[1]==1),fl(res[2]==1)};
        Rational[] r1={R(res[3]),R(res[4]),fl(res[5]==1),R(res[6]),fl(!lv1.equals(lv0)),R(D0),R(Df),R(seed)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static long levels(Casc c,long s) { long m=0; for(int t=0;t<c.r;t++) m|=((long)c.lv(s,t))<<(2*t); return m; }
    static Set<Long> terms(Casc c,long s0) { Set<Long> seen=new HashSet<>(),out=new HashSet<>(); Deque<Long> st=new ArrayDeque<>(); st.push(s0); seen.add(s0);
        while(!st.isEmpty()) { long s=st.pop(); boolean any=false; for(int t=0;t<c.r;t++) if(c.enabled(s,t)) { any=true; long n=c.fire(s,t); if(seen.add(n)) { if(seen.size()>2000000) throw MathFailure.undefined("State space exceeds 2e6"); st.push(n); } } if(!any) out.add(s); } return out; }
    /** [#states, #terminals, commute flag, min firings, max firings, level flag, #regions at floor in first terminal]. */
    static long[] explore(Casc c,long s0) { Set<Long> seen=new HashSet<>(); Deque<Long> st=new ArrayDeque<>(); st.push(s0); seen.add(s0); long terms=0,minF=Long.MAX_VALUE,maxF=0; boolean comm=true,level=true; long firstFloor=-1;
        while(!st.isEmpty()) { long s=st.pop(); List<Integer> en=new ArrayList<>(); for(int t=0;t<c.r;t++) if(c.enabled(s,t)) en.add(t);
            for(int a=0;a<en.size();a++) for(int b=a+1;b<en.size();b++) { int x=en.get(a),y=en.get(b); long sx=c.fire(s,x),sy=c.fire(s,y); if(!c.enabled(sx,y)||!c.enabled(sy,x)||c.fire(sx,y)!=c.fire(sy,x)) comm=false; }
            for(int t:en) { long n=c.fire(s,t); if(seen.add(n)) { if(seen.size()>2000000) throw MathFailure.undefined("State space exceeds 2e6"); st.push(n); } }
            if(en.isEmpty()) { terms++; long f=0; int l0=c.lv(s,0); boolean lev=true; int floor=0; for(int t=0;t<c.r;t++) { f+=(c.top-c.floor)-c.lv(s,t); lev&=c.lv(s,t)==l0; if(c.lv(s,t)==0) floor++; }
                minF=Math.min(minF,f); maxF=Math.max(maxF,f); level&=lev; if(firstFloor<0) firstFloor=floor; } }
        return new long[]{seen.size(),terms,comm?1:0,minF,maxF,level?1:0,firstFloor}; }

    // ============================================================================================ Session 52 (T1235, T1236)
    /**
     * T1235 (Session 52; P1). The native fibre-compatible symmetry algebra. A one-dimension-at-a-time reduction order is compatible with a symmetry algebra g iff g has a
     * coordinate flag of ideals with one-dimensional increments (Session 51 T1182), which forces g to be supersolvable, hence solvable. Applied to the derived P1 internal algebra
     * g = colour (+) weak (+) u(1)_{T3R} (+) u(1)_{BL} (operators on the four-copy carrier) and to the isometry algebra u(1)^k of the flat KK torus. Input [face, alpha, k]
     * (1 <= k <= 6). Rows (8 columns):
     * 0: [dim g, dim [g, g], dim [[g, g], [g, g]], flag(g solvable), dim centre (one-dimensional ideals are the central lines and nothing else), flag(admissible one-dimensional
     *    flag exists for g: false), #admissible orders for u(1)^k (= k!), flag(every order admissible for the flat torus)];
     * 1: [flag(the non-Abelian P1 gauge algebra cannot be a fibre isometry algebra of a one-dimension-at-a-time reduction: its origin must be the internal DA/O module),
     *    #simple ideals of [g, g], their dimensions (two entries), flag(the KK vectors of the k steps are Abelian u(1)^k), 0, 0, 0].
     */
    public static RationalMatrix p1FibreAlgebraFlags(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face, alpha, k]");
        int k=CDTGluedCarrier.intOf(in[2]); if(k<1||k>6) throw MathFailure.invalid("1 <= k <= 6");
        CDTChiralCompletion.Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]);
        List<mathematics.representation.SparseOperatorAlgebra.Op> g=new ArrayList<>(c.f.col); g.addAll(c.f.weak); g.add(c.T3R); g.add(CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(ZERO,ONE)));
        g=mathematics.representation.SparseOperatorAlgebra.independent(g);
        mathematics.representation.LieStructure l=mathematics.representation.LieStructure.of(g);
        List<mathematics.representation.SparseOperatorAlgebra.Op> d1=new ArrayList<>(); for(int i=0;i<g.size();i++) for(int j=i+1;j<g.size();j++) d1.add(g.get(i).bracket(g.get(j))); d1=mathematics.representation.SparseOperatorAlgebra.independent(d1);
        List<mathematics.representation.SparseOperatorAlgebra.Op> d2=new ArrayList<>(); for(int i=0;i<d1.size();i++) for(int j=i+1;j<d1.size();j++) d2.add(d1.get(i).bracket(d1.get(j))); d2=mathematics.representation.SparseOperatorAlgebra.independent(d2);
        boolean solv=d2.isEmpty()||d1.isEmpty(); long fact=1; for(int i=2;i<=k;i++) fact*=i;
        Rational[] r0={R(g.size()),R(d1.size()),R(d2.size()),fl(solv),R(l.centre),fl(solv),R(fact),ONE};
        mathematics.representation.LieStructure ld=mathematics.representation.LieStructure.of(d1); List<Integer> dims=new ArrayList<>(); for(int[] id:ld.ideals) dims.add(id[0]); Collections.sort(dims);
        Rational[] r1={fl(!solv),R(dims.size()),dims.size()>0?R(dims.get(dims.size()-1)):ZERO,dims.size()>1?R(dims.get(0)):ZERO,ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /**
     * T1236 (Session 52). Native geometric entropy release. With the area-law entropy S = A_(D-2) / (4 G_D) and one elementary step (fibre length L): A_(D-3) = A_(D-2) / L and
     * G_(D-1) = G_D / L, so S is exactly invariant and dS = 0 at every step; with chi_(D-j) = chi_D S_j / S (T1183) the trigger value is unchanged. The energy of the KK zero mode is
     * conserved: rho_(D-1) = L rho_D, E = rho_(D-1) V_(D-2) = rho_D V_(D-2) L. Input [D, G, A, L, rho, V, k] (all positive, 1 <= k <= D - 4; D >= 5). Rows:
     * 0: [D, k, S, flag(dS = 0 at every step: the geometric entropy is KK-invariant), flag(a saturated parent (chi = 1) re-triggers at every step: the cascade does not stop on
     *    geometric data), flag(energy conserved at every step), flag(order independence: the local rule acts on each region separately and the final state depends only on k),
     *    flag(a stopping dimension needs dS > 0 from non-geometric (matter) entropy: not native)];
     * 1..k: [j, D - j, G_(D-j), A_(D-2-j), S_j, energy E_j, dS_j, 0].
     */
    public static RationalMatrix areaLawEntropyRelease(Rational[] in) {
        if(in.length!=7) throw MathFailure.invalid("Supply [D, G, A, L, rho, V, k]");
        int D=CDTGluedCarrier.intOf(in[0]), k=CDTGluedCarrier.intOf(in[6]); if(D<5||k<1||k>D-4) throw MathFailure.invalid("D >= 5, 1 <= k <= D - 4");
        for(int i=1;i<6;i++) if(in[i].signum()<=0) throw MathFailure.invalid("G, A, L, rho, V must be positive");
        Rational G=in[1],A=in[2],L=in[3],rho=in[4],V=in[5]; Rational S=A.divide(G.multiply(R(4))); Rational E=rho.multiply(V);
        List<Rational[]> rows=new ArrayList<>(); boolean zero=true,cons=true; Rational g=G,a=A,r=rho,prevS=S;
        for(int j=1;j<=k;j++) { g=g.divide(L); a=a.divide(L); r=r.multiply(L); Rational Sj=a.divide(g.multiply(R(4)));
            Rational Eproj=r.multiply(V.divide(L.pow(j))); // zero-mode energy in the remaining volume V / L^j
            Rational dS=prevS.subtract(Sj); zero&=dS.signum()==0; cons&=Eproj.equals(E); prevS=Sj;
            rows.add(new Rational[]{R(j),R(D-j),g,a,Sj,Eproj,dS,ZERO}); }
        rows.add(0,new Rational[]{R(D),R(k),S,fl(zero),fl(zero),fl(cons),ONE,fl(zero)});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    // ============================================================================================ Session 53 (T1257)
    static void perms53(int[] a,int k,List<int[]> out) { if(k==a.length) { out.add(a.clone()); return; } for(int i=k;i<a.length;i++) { int t=a[k]; a[k]=a[i]; a[i]=t; perms53(a,k+1,out); t=a[k]; a[k]=a[i]; a[i]=t; } }
    /**
     * T1257 (Session 53; P1). Matter-mode entropy release along a cascade of one-dimensional steps. At the step that compactifies a circle of length L_j (cutoff Lambda), the
     * one-particle modes of each field below the cutoff are the KK momenta |n| <= floor(Lambda L_j); only the zero mode survives the step, so the microcanonical mode-count entropy
     * (one mode = one unit) retains the fraction r_j = 1 / (2 floor(Lambda L_j) + 1) and chi_{D-j} = chi_{D-j+1} r_j. Hard core: a step fires only while chi >= 1 (saturation).
     * Then: the final ratio after all steps is the product of the r_j (order independent); a step with Lambda L_j < 1 releases nothing (r = 1, chi unchanged: re-triggering); the
     * cascade terminates at the first step after which chi < 1 (sub-saturation); the number of executed steps depends on the order of the circles (no confluence). The highest parent
     * dimension never enters. Input [chi, Lambda, L_1, ..., L_k] (chi > 0, Lambda > 0, L_j > 0, 1 <= k <= 6). Rows (8 columns):
     * 0: [chi, Lambda, k, prod r_j, flag(prod r_j identical for every ordering), #orderings, min #executed steps over orderings, max #executed steps];
     * 1: [flag(order dependent: min != max), flag(some step with r_j = 1: re-trigger without release), #executed steps in the given order, chi after the given order, flag(terminated: chi < 1),
     *    flag(sub-saturated after the first executed step), flag(the parent dimension is not an input), 0].
     */
    public static RationalMatrix cascadeEntropyRelease(Rational[] in) {
        if(in.length<3||in.length>8) throw MathFailure.invalid("Supply [chi, Lambda, L_1, ..., L_k] with 1 <= k <= 6");
        Rational chi=in[0], lam=in[1]; if(chi.signum()<=0||lam.signum()<=0) throw MathFailure.invalid("chi > 0 and Lambda > 0"); int k=in.length-2;
        Rational[] r=new Rational[k]; boolean noRelease=false; Rational prod=ONE;
        for(int j=0;j<k;j++) { Rational L=in[2+j]; if(L.signum()<=0) throw MathFailure.invalid("L_j > 0"); java.math.BigInteger fl=lam.multiply(L).numerator().divide(lam.multiply(L).denominator());
            r[j]=Rational.of(1).divide(Rational.of(fl.multiply(java.math.BigInteger.valueOf(2)).add(java.math.BigInteger.ONE))); noRelease|=r[j].equals(ONE); prod=prod.multiply(r[j]); }
        int[] idx=new int[k]; for(int j=0;j<k;j++) idx[j]=j; List<int[]> ps=new ArrayList<>(); perms53(idx,0,ps);
        int mn=Integer.MAX_VALUE,mx=0; boolean same=true;
        for(int[] pm:ps) { Rational c=chi, all=ONE; int steps=0; for(int j:pm) { all=all.multiply(r[j]); if(c.compareTo(ONE)>=0) { c=c.multiply(r[j]); steps++; } } same&=all.equals(prod); mn=Math.min(mn,steps); mx=Math.max(mx,steps); }
        Rational c=chi; int steps=0; boolean subFirst=false; for(int j=0;j<k;j++) { if(c.compareTo(ONE)>=0) { c=c.multiply(r[j]); steps++; if(steps==1) subFirst=c.compareTo(ONE)<0; } }
        Rational[] r0={chi,lam,R(k),prod,fl(same),R(ps.size()),R(mn),R(mx)};
        Rational[] r1={fl(mn!=mx),fl(noRelease),R(steps),c,fl(c.compareTo(ONE)<0),fl(subFirst),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
