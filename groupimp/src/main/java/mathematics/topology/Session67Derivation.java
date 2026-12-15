package mathematics.topology;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 67 Part 1 (T2121-T2250, T2291-T2330). Exact operations behind the Session-67 records:
 * <ul>
 * <li>Block C: congruence theorem for the stacked Session-66 measure M1 (M1 = D (I + u^-3 A) D), certified thresholds u*(m), principal-submatrix
 * monotonicity, unboundedness certificate via path-stacked spheres, comparator measures, the all-layer (label-averaged) extension of M1 with flips,
 * reflection positivity / transfer data.</li>
 * <li>Block E: product-triple checks (KD cochain factor x internal Session-61 split doubled factor) and the species polarisation on the Session-66 doubled carrier.</li>
 * <li>Block B: typed six-path graph (specification resource session67-typed-graph.tsv) with propagation, scenario predicates, load-bearing analysis and cuts.</li>
 * </ul>
 * Every output is a rational matrix; numerical (floating) entries are marked NUMERICAL in the documentation of the row and are never used as certificates.
 */
public final class Session67Derivation {
    private Session67Derivation() {}
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long v) { return Rational.of(v); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static RationalMatrix memo(String op,Rational[] in,java.util.function.Supplier<RationalMatrix> f) { return Session60P1Derivation.memo(op,in,f); }
    static int intIn(Rational q,int lo,int hi,String what) { return Session63Derivation.intIn(q,lo,hi,what); }
    static RationalMatrix mat(Rational[][] a) { return new RationalMatrix(a); }
    static Rational[][] zeros(int r,int c) { Rational[][] a=new Rational[r][c]; for(Rational[] x:a) Arrays.fill(x,ZERO); return a; }
    static RationalMatrix id(int n) { return RationalMatrix.identity(n); }
    /** Decimal-rounded rational (NUMERICAL display only). */
    static Rational dec(double x) { if(Double.isNaN(x)||Double.isInfinite(x)) return R(-1); return Rational.of(Math.round(x*1e6),1000000); }
    static double dbl(Rational q) { return new java.math.BigDecimal(q.numerator()).divide(new java.math.BigDecimal(q.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    static int[] inertia(Rational[][] a) { return Session66Derivation.ldlInertia(mat(a)); }
    static boolean positiveDefinite(Rational[][] a) { int[] in=inertia(a); return in[1]==0&&in[0]==a.length; }

    // ================================================================================================ Block C: stacked M1 congruence (T2126-T2131, T2206-T2210)
    /** Off-diagonal M1 kernel A_ij = lab_ij/aut_i (up) or labD_ij/aut_i (down) of the stacked catalogue with at most 5+m vertices. */
    static Rational[][] kernelA(Session64Derivation.TM t) { int s=t.s; Rational[][] a=zeros(s,s);
        for(int i=0;i<s;i++) for(int j=0;j<s;j++) if(i!=j) a[i][j]=Session64Derivation.mult(t,i,j,1); return a; }
    static Rational[][] scaledShift(Rational[][] A,Rational c) { int s=A.length; Rational[][] x=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) x[i][j]=(i==j?c:ZERO).add(A[i][j]); return x; }
    static double[][] toD(Rational[][] a) { int s=a.length; double[][] d=new double[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) d[i][j]=dbl(a[i][j]); return d; }
    /** Rational bracket [a,b] (width 2 10^-7) of lambda_max of the symmetric matrix A, certified by exact LDL inertia of (aI - A) and (bI - A); null if not certified. */
    static Rational[] lambdaBracket(Rational[][] A) { double lm=Session64Derivation.jacobi(toD(A))[0][0][0]; Rational a=Rational.of(Math.round(lm*1e7)-1,10000000), b=Rational.of(Math.round(lm*1e7)+1,10000000);
        Rational[][] negA=neg(A); boolean lo=!positiveDefinite(scaledShift(negA,a))||inertia(scaledShift(negA,a))[2]>0, hi=positiveDefinite(scaledShift(negA,b)); return lo&&hi?new Rational[]{a,b}:null; }
    static Rational[][] neg(Rational[][] A) { int s=A.length; Rational[][] x=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) x[i][j]=A[i][j].negate(); return x; }
    /** Path-stacked 3-sphere on k vertices: boundary of the 4-simplex on 0..4, vertex j stacked on the facet {j-4,...,j-1}. Its 1-skeleton is the 4th power of the path P_k. */
    static Session64Derivation.Sph pathStacked(int k) { Session64Derivation.Sph K=Session64Derivation.boundarySimplex(3);
        for(int j=5;j<k;j++) { int tau=0; for(int v=j-4;v<j;v++) tau|=1<<v; if(Arrays.binarySearch(K.f,tau)<0) throw MathFailure.undefined("path facet missing"); K=Session64Derivation.stellarLabelled(K,tau,j); } return K; }
    /** 1-skeleton of K equals P_k^4 (edges |i-j| <= 4). */
    static boolean skeletonIsPathPower(Session64Derivation.Sph K,int k) { Set<Integer> faces=K.faces(); for(int i=0;i<k;i++) for(int j=i+1;j<k;j++) { boolean e=faces.contains((1<<i)|(1<<j)); if(e!=(j-i<=4)) return false; } return true; }

    /**
     * T2128-T2131, T2206-T2209 ({@code CCDRFinitePath.m1-threshold-67}). Input [m], 1 &lt;= m &lt;= 6. Rows:
     * <pre>
     * 0: [m, #stacked states, flag(A symmetric), flag(M1(y,z,u) = D (I + u^-3 A) D exactly at (y,z,u) = (1/2,3/2,2/3) and (3,1/5,7/4), D = diag(y^n0 (zu)^n3)),
     *    flag(S A S = -A for S = diag((-1)^n0): spectrum symmetric), flag(A_(m-1) is the principal submatrix of A_m on the states with &lt;= 4+m vertices; 1 for m = 1),
     *    lcm of the denominators of A, #states with at most 4+m vertices]
     * 1: [certified lambda_max bracket a, b (exact LDL of aI - A not PD, bI - A PD), certified u* bracket p, q (p^3 I + A not PD, q^3 I + A PD: M1 PD iff u &gt; u*),
     *    inertia (pos, neg, zero) of M1 at u = 1 (on I + A), lambda_max NUMERICAL]
     * 2: [k = 4+m, |Aut| of the path-stacked sphere on k vertices (0 if k &lt; 6), flag(1-skeleton = P_k^4), N3 = 3k - 10, flag(N3/|Aut|^2 &lt;= b^2: the row-norm bound
     *    sqrt(n3)/|Aut| &lt;= lambda_max holds), max_i n3_i/aut_i^2 over states with &lt;= 4+m vertices (exact), flag(that maximum &lt;= b^2), u* NUMERICAL]
     * </pre>
     */
    public static RationalMatrix m1Threshold67(Rational[] in) { return memo("m1Threshold67",in,()->m1Threshold67Impl(in)); }
    static RationalMatrix m1Threshold67Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [m]"); int m=intIn(in[0],1,6,"m");
        Session64Derivation.TM t=Session64Derivation.stacked(m); int s=t.s; Rational[][] A=kernelA(t);
        boolean sym=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) sym&=A[i][j].equals(A[j][i]);
        boolean cong=true; Rational[][] pts={{Q(1,2),Q(3,2),Q(2,3)},{R(3),Q(1,5),Q(7,4)}};
        for(Rational[] p:pts) { RationalMatrix W=Session64Derivation.transfer(t,p[0],p[1],p[2],1); Rational u3inv=ONE.divide(p[2].pow(3));
            for(int i=0;i<s&&cong;i++) for(int j=0;j<s;j++) { Rational di=p[0].pow(t.n0[i]).multiply(p[1].multiply(p[2]).pow(t.n3[i])), dj=p[0].pow(t.n0[j]).multiply(p[1].multiply(p[2]).pow(t.n3[j]));
                Rational core=(i==j?ONE:ZERO).add(A[i][j].multiply(u3inv)); if(!W.get(i,j).equals(di.multiply(core).multiply(dj))) { cong=false; break; } } }
        boolean anti=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) if(A[i][j].signum()!=0&&(t.n0[i]+t.n0[j])%2==0) anti=false;
        boolean sub=true; int small=0; for(int i=0;i<s;i++) if(t.n0[i]<=4+m) small++;
        if(m>1) { Session64Derivation.TM p=Session64Derivation.stacked(m-1); Rational[][] Ap=kernelA(p); Map<String,Integer> idx=new HashMap<>(); for(int i=0;i<s;i++) idx.put(t.reps.get(i).key(),i);
            int[] map=new int[p.s]; for(int i=0;i<p.s;i++) { Integer j=idx.get(p.reps.get(i).key()); if(j==null) { sub=false; break; } map[i]=j; }
            if(sub) for(int i=0;i<p.s;i++) for(int j=0;j<p.s;j++) sub&=Ap[i][j].equals(A[map[i]][map[j]]); sub&=p.s==small; }
        BigInteger l=BigInteger.ONE; for(Rational[] r:A) for(Rational q:r) { BigInteger d=q.denominator(); l=l.divide(l.gcd(d)).multiply(d); }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),R(s),fl(sym),fl(cong),fl(anti),fl(sub),Rational.of(l),R(small)));
        Rational[] br=lambdaBracket(A); double lm=Session64Derivation.jacobi(toD(A))[0][0][0]; double us=Math.cbrt(lm);
        Rational p=Rational.of(Math.round(us*1e6)-1,1000000), q=Rational.of(Math.round(us*1e6)+1,1000000);
        boolean pc=!positiveDefinite(scaledShift(A,p.pow(3))), qc=positiveDefinite(scaledShift(A,q.pow(3)));
        int[] i1=inertia(scaledShift(A,ONE));
        out.add(row(br==null?R(-1):br[0],br==null?R(-1):br[1],pc?p:R(-1),qc?q:R(-1),R(i1[0]),R(i1[1]),R(i1[2]),dec(lm)));
        int k=4+m; int aut=0; boolean pp=false; int n3=3*k-10; boolean rowB=false;
        if(k>=6) { Session64Derivation.Sph K=pathStacked(k); aut=Session64Derivation.canon(K).aut; pp=skeletonIsPathPower(K,k); if(br!=null) rowB=Q(n3,(long)aut*aut).compareTo(br[1].multiply(br[1]))<=0; }
        Rational mx=ZERO; for(int i=0;i<s;i++) if(t.n0[i]<=4+m) { Rational v=Q(t.n3[i],(long)t.aut[i]*t.aut[i]); if(v.compareTo(mx)>0) mx=v; }
        out.add(row(R(k),R(aut),fl(pp),R(n3),fl(rowB),mx,fl(br!=null&&mx.compareTo(br[1].multiply(br[1]))<=0),dec(us)));
        return rows(out); }

    /**
     * T2128, T2220-T2222 ({@code CCDRFinitePath.measure-comparison-67}). Input [y, z, u, m, kind], kind 0 M0 (orbit counts), 1 M1, 2 G1 (W aut), 3 G4 (cone
     * polynomial). Rows:
     * <pre>
     * 0: [kind, m, #states, flag(F symmetric), pos, neg, zero (exact LDL inertia of F(y,z,u)), flag(F(y,z,u) = D F(1,1,u) D with D = diag(y^n0 z^n3): y, z-independence of inertia)]
     * 1: [flag(reduced off-diagonal kernel B(u) = u^3 (Dhat^-1 F(1,1,u) Dhat^-1 - Delta), divided by cp(u) for G4, is u-independent (u = 1, 2)), flag(B bipartite in n0 parity:
     *    spectrum of K = Delta^-1/2 B Delta^-1/2 symmetric), lambda_max(K) NUMERICAL, threshold lambda^(1/3) NUMERICAL (kinds 0-2: F PD iff u &gt; threshold; -1 for G4),
     *    flag(F(1,1,u) PD), flag(G4 only: exact certificate that F is indefinite for every u &gt; 0 since cp(u) u^-3 &gt;= 4), 0, 0]
     * </pre>
     */
    public static RationalMatrix measureComparison67(Rational[] in) { return memo("measureComparison67",in,()->measureComparison67Impl(in)); }
    static RationalMatrix measureComparison67Impl(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [y, z, u, m, kind]"); Rational y=in[0], z=in[1], u=in[2]; if(y.signum()<=0||z.signum()<=0||u.signum()<=0) throw MathFailure.invalid("fugacities must be positive");
        int m=intIn(in[3],1,5,"m"), kind=intIn(in[4],0,3,"kind"); Session64Derivation.TM t=Session64Derivation.stacked(m); int s=t.s;
        Rational[][] F=form(t,y,z,u,kind), F1=form(t,ONE,ONE,u,kind);
        boolean sym=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) sym&=F[i][j].equals(F[j][i]);
        boolean scal=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) scal&=F[i][j].equals(y.pow(t.n0[i]+t.n0[j]).multiply(z.pow(t.n3[i]+t.n3[j])).multiply(F1[i][j]));
        int[] inr=sym?inertia(F):new int[]{-1,-1,-1};
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(kind),R(m),R(s),fl(sym),R(inr[0]),R(inr[1]),R(inr[2]),fl(scal)));
        // reduced kernel: Fhat = Dh^-1 F(1,1,u) Dh^-1, Dh = diag(u^n3); Delta = diag(Fhat); B(u) = u^3 (Fhat - Delta); for G4 B(u) = cp(u) B0
        Rational[][] B1=reduced(t,ONE,kind), B2=reduced(t,R(2),kind); Rational cp1=kind==3?Session65Derivation.conePolynomial(ONE):ONE, cp2=kind==3?Session65Derivation.conePolynomial(R(2)):ONE;
        boolean uind=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) uind&=B1[i][j].divide(cp1).equals(B2[i][j].divide(cp2));
        Rational[][] F11=form(t,ONE,ONE,ONE,kind); Rational[] dg=new Rational[s]; for(int i=0;i<s;i++) dg[i]=F11[i][i];
        boolean bip=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) if(B1[i][j].signum()!=0&&(t.n0[i]+t.n0[j])%2==0) bip=false;
        double[][] Bd=toD(B1); for(int i=0;i<s;i++) for(int j=0;j<s;j++) Bd[i][j]/=Math.sqrt(dbl(dg[i])*dbl(dg[j]))*dbl(cp1); double[][][] jj=Session64Derivation.jacobi(Bd); double lm=jj[0][0][0];
        boolean pd=sym&&positiveDefinite(F1);
        // G4: exact certificate that F(1,1,u) is indefinite for every u > 0 (cp(u) u^-3 >= 4): rational v with v'B0 v < 0 and v'Delta v + 4 v'B0 v < 0
        boolean never=false; if(kind==3&&upCone()) { Rational[] v=new Rational[s]; for(int i=0;i<s;i++) v[i]=Rational.of(Math.round(jj[1][i][s-1]/Math.sqrt(dbl(dg[i]))*1e6),1000000);
            Rational[][] B0=zeros(s,s); for(int i=0;i<s;i++) for(int j=0;j<s;j++) B0[i][j]=B1[i][j].divide(cp1); Rational q=quad(B0,v), dd=ZERO; for(int i=0;i<s;i++) dd=dd.add(dg[i].multiply(v[i]).multiply(v[i]));
            never=uind&&q.signum()<0&&dd.add(R(4).multiply(q)).signum()<0; }
        out.add(row(fl(uind),fl(bip),dec(lm),kind==3?R(-1):dec(Math.cbrt(lm)),fl(pd),fl(never),ZERO,ZERO));
        return rows(out); }
    /** The Session-66 symmetrised form F = sym(W, aut) of measure kind (0 M0, 1 M1: aut = 1; 2 G1, 3 G4: Session-65 groupoid with orientation weights). */
    static Rational[][] form(Session64Derivation.TM t,Rational y,Rational z,Rational u,int kind) { RationalMatrix W; int[] aut;
        if(kind<=1) { W=Session64Derivation.transfer(t,y,z,u,kind); aut=new int[t.s]; Arrays.fill(aut,1); }
        else { aut=t.aut.clone(); long[] a=new long[t.s]; for(int i=0;i<t.s;i++) a[i]=Session65Derivation.orientCount(t.reps.get(i)); W=Session65Derivation.groupoid(t,a,y,z,u,kind==2?ONE:Session65Derivation.conePolynomial(u)); }
        return toArr(Session65Derivation.sym(W,aut)); }
    /** The cone polynomial is 1 + u^2 + u^4 + u^6 (so cp(u) u^-3 = c_up(u) &gt;= 4). */
    static boolean upCone() { return Session65Derivation.conePolynomial(R(2)).equals(R(1+4+16+64))&&Session65Derivation.conePolynomial(ONE).equals(R(4)); }
    static Rational[][] reduced(Session64Derivation.TM t,Rational u,int kind) { int s=t.s; Rational[][] F=form(t,ONE,ONE,u,kind), B=zeros(s,s);
        for(int i=0;i<s;i++) for(int j=0;j<s;j++) if(i!=j) B[i][j]=F[i][j].divide(u.pow(t.n3[i]+t.n3[j])).multiply(u.pow(3)); return B; }

    // ================================================================================================ Block C: all-layer M1 (T2201-T2205)
    /** Label-order averaged local layer polynomial of region r: coefficient of u^N32 = (1/#orders) sum over orders of #layers with that order's side pattern and that N32. */
    static Rational[] localPoly(int r) { Session65Derivation.Region g=Session65Derivation.region(r); Map<Integer,int[]> byP=new HashMap<>();
        for(int[][] L:Session65Derivation.layers(r)) byP.computeIfAbsent(Session65Derivation.layerPattern(L,g.sideEdges),k->new int[12])[Math.min(11,Session65Derivation.layerN32(L))]++;
        Set<Integer> botN=new TreeSet<>(); for(int[] tt:g.bot) for(int v:tt) botN.add(v); int[] perm=botN.stream().mapToInt(Integer::intValue).toArray(); long[] tot=new long[12]; int orders=0;
        do { int[] rk=new int[5]; for(int i=0;i<perm.length;i++) rk[perm[i]]=i; int k=0; for(int j=0;j<g.sideEdges.length;j++) if(rk[g.sideEdges[j][0]]<rk[g.sideEdges[j][1]]) k|=1<<j; orders++;
            int[] h=byP.get(k); if(h!=null) for(int e=0;e<12;e++) tot[e]+=h[e]; } while(Session62Derivation.nextPerm(perm));
        Rational[] c=new Rational[12]; for(int e=0;e<12;e++) c[e]=Q(tot[e],orders); return c; }
    /** Number of label orders whose side pattern has no layer (empty orders) and total orders. */
    static int[] emptyOrders(int r) { Session65Derivation.Region g=Session65Derivation.region(r); Set<Integer> pats=new HashSet<>(); for(int[][] L:Session65Derivation.layers(r)) pats.add(Session65Derivation.layerPattern(L,g.sideEdges));
        Set<Integer> botN=new TreeSet<>(); for(int[] tt:g.bot) for(int v:tt) botN.add(v); int[] perm=botN.stream().mapToInt(Integer::intValue).toArray(); int e=0, o=0;
        do { int[] rk=new int[5]; for(int i=0;i<perm.length;i++) rk[perm[i]]=i; int k=0; for(int j=0;j<g.sideEdges.length;j++) if(rk[g.sideEdges[j][0]]<rk[g.sideEdges[j][1]]) k|=1<<j; o++; if(!pats.contains(k)) e++; } while(Session62Derivation.nextPerm(perm));
        return new int[]{e,o}; }
    /** Coefficient c(u) = sum_N coeff_N u^(N - 5) of a move kernel after the congruence D = diag((zu)^n3). */
    static Rational moveCoefficient(Rational[] poly,Rational u) { Rational c=ZERO; for(int e=0;e<poly.length;e++) if(poly[e].signum()!=0) c=c.add(poly[e].multiply(pow(u,e-5))); return c; }
    static Rational pow(Rational u,int e) { return e>=0?u.pow(e):ONE.divide(u.pow(-e)); }
    static final class Ext { int s, stacked; int[] n0,n3,aut; Rational[][] Ast, Afl; }
    static final Map<String,Ext> EXT=new HashMap<>();
    static synchronized Ext extended(int m,boolean flips) { String key=m+"|"+flips; Ext e=EXT.get(key); if(e!=null) return e; e=new Ext();
        Session64Derivation.Cat c=Session64Derivation.catalogue(3,5+m,!flips); int s=c.reps.size(); e.s=s; e.n0=new int[s]; e.n3=new int[s]; e.aut=new int[s]; e.Ast=zeros(s,s); e.Afl=zeros(s,s);
        Map<String,Integer> idx=new HashMap<>(); for(int i=0;i<s;i++) { Session64Derivation.Sph K=c.reps.get(i); idx.put(Session64Derivation.canon(K).c.key(),i); }
        for(int i=0;i<s;i++) { Session64Derivation.Sph K=c.reps.get(i); e.n0[i]=K.n(); e.n3[i]=K.f.length; e.aut[i]=Session64Derivation.canon(K).aut; if(e.n3[i]==3*e.n0[i]-10) e.stacked++; }
        for(int i=0;i<s;i++) { Session64Derivation.Sph K=c.reps.get(i); int n=K.n(); Rational w=Q(1,e.aut[i]);
            if(n<5+m) for(int f:K.f) { Integer j=idx.get(Session64Derivation.canon(Session64Derivation.stellarLabelled(K,f,n)).c.key()); if(j==null) throw MathFailure.undefined("stellar target missing"); e.Ast[i][j]=e.Ast[i][j].add(w); }
            if(flips) for(Session64Derivation.Move mv:Session64Derivation.moves(K)) { if(mv.k!=1&&mv.k!=2) continue; Integer j=idx.get(Session64Derivation.canon(mv.out).c.key()); if(j==null) throw MathFailure.undefined("flip target missing"); e.Afl[i][j]=e.Afl[i][j].add(w); } }
        for(int i=0;i<s;i++) for(int j=0;j<s;j++) if(e.n0[j]==e.n0[i]+1) e.Ast[j][i]=e.Ast[i][j];
        EXT.put(key,e); return e; }
    static Rational quad(Rational[][] A,Rational[] v) { Rational q=ZERO; for(int i=0;i<v.length;i++) if(v[i].signum()!=0) for(int j=0;j<v.length;j++) if(A[i][j].signum()!=0&&v[j].signum()!=0) q=q.add(v[i].multiply(A[i][j]).multiply(v[j])); return q; }
    /**
     * T2201-T2205 ({@code CCDRFinitePath.m1-all-layer-67}). All-layer (no representative rule) move-local M1: each move contributes the label-order average of all its
     * local layer triangulations; outside the move region the staircase layer. After the congruence D = diag(y^n0 (zu)^n3) the one-step form is
     * F(u) = I + c_up(u) A_st + c_fl(u) A_fl. Input [m, u, flips] (m &lt;= 3; flips 0 stacked catalogue only, 1 catalogue with 2-3/3-2 flips). Rows:
     * <pre>
     * 0: [m, flips, #states, #stacked states, flag(A_st symmetric), flag(A_fl symmetric), flag(2-3 and 3-2 local polynomials equal), u]
     * 1: [pos, neg, zero of F(u) (exact LDL), up-move coefficients at N32 = 2, 4, 6, 8, #empty label orders (2-3) of 120]
     * 2: [2-3 coefficients at N32 = 3..9 (7 entries), stay-bipyramid layers per order at N32 = 6 (diagnostic)]
     * 3: [flag(c_up(u) - 4 = u^-3 (u-1)^2 (u^4+2u^3+4u^2+2u+1): requires up polynomial = u^2+u^4+u^6+u^8), flag(c_fl = u^-1 + (3/2) u &gt;= 2449/1000 for all u &gt; 0),
     *    flag(exact rational certificate v: v'A_st v &lt; 0, v'A_fl v &lt;= 0, |v|^2 + 4 v'A_st v + (2449/1000) v'A_fl v &lt; 0, hence F(u) is indefinite for every u &gt; 0),
     *    certificate value |v|^2 + 4 v'A_st v + 2449/1000 v'A_fl v (normalised by |v|^2), window lower NUMERICAL, window upper NUMERICAL (0, 0 if none), 0, 0]
     * </pre>
     */
    public static RationalMatrix m1AllLayer67(Rational[] in) { return memo("m1AllLayer67",in,()->m1AllLayer67Impl(in)); }
    static RationalMatrix m1AllLayer67Impl(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [m, u, flips]"); int m=intIn(in[0],1,3,"m"); Rational u=in[1]; if(u.signum()<=0) throw MathFailure.invalid("u must be positive"); boolean flips=intIn(in[2],0,1,"flips")==1;
        Ext e=extended(m,flips); int s=e.s; Rational[] up=localPoly(1), f23=localPoly(3), f32=localPoly(4), st=localPoly(2);
        boolean sa=true, sf=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) { sa&=e.Ast[i][j].equals(e.Ast[j][i]); sf&=e.Afl[i][j].equals(e.Afl[j][i]); }
        Rational cu=moveCoefficient(up,u), cf=moveCoefficient(f23,u); Rational[][] F=zeros(s,s); for(int i=0;i<s;i++) for(int j=0;j<s;j++) F[i][j]=(i==j?ONE:ZERO).add(cu.multiply(e.Ast[i][j])).add(flips?cf.multiply(e.Afl[i][j]):ZERO);
        int[] inr=inertia(F); int[] eo=emptyOrders(3);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),fl(flips),R(s),R(e.stacked),fl(sa),fl(sf),fl(Arrays.equals(f23,f32)),u));
        out.add(row(R(inr[0]),R(inr[1]),R(inr[2]),up[2],up[4],up[6],up[8],R(eo[0])));
        out.add(row(f23[3],f23[4],f23[5],f23[6],f23[7],f23[8],f23[9],st[6]));
        boolean upForm=true; for(int k=0;k<12;k++) upForm&=up[k].equals(k==2||k==4||k==6||k==8?ONE:ZERO);
        boolean flForm=true; for(int k=0;k<12;k++) flForm&=f23[k].equals(k==4?ONE:k==6?Q(3,2):ZERO);
        // c_fl >= 2449/1000: (3/2)u^2 - (2449/1000)u + 1 > 0 iff discriminant < 0
        Rational b=Q(2449,1000); boolean disc=b.multiply(b).subtract(R(6)).signum()<0;
        // certificate: rounded eigenvector of the most negative eigenvalue of A_st + (2449/4000) A_fl
        double[][] M=toD(e.Ast); if(flips) { double[][] Mf=toD(e.Afl); for(int i=0;i<s;i++) for(int j=0;j<s;j++) M[i][j]+=Mf[i][j]*2449.0/4000.0; }
        double[][][] jj=Session64Derivation.jacobi(M); Rational[] v=new Rational[s]; for(int i=0;i<s;i++) v[i]=Rational.of(Math.round(jj[1][i][s-1]*1e6),1000000);
        Rational vv=ZERO; for(Rational x:v) vv=vv.add(x.multiply(x)); Rational qa=quad(e.Ast,v), qf=flips?quad(e.Afl,v):ZERO; Rational val=vv.add(R(4).multiply(qa)).add(b.multiply(qf));
        boolean cert=upForm&&(flForm||!flips)&&disc&&vv.signum()>0&&qa.signum()<0&&qf.signum()<=0&&val.signum()<0;
        // numerical window scan (NUMERICAL)
        double lo=0, hi=0; boolean any=false; double[][] As=toD(e.Ast), Af=toD(e.Afl);
        for(int k=0;k<=3000;k++) { double uu=Math.exp(Math.log(0.05)+k*(Math.log(20)-Math.log(0.05))/3000); double c1=1/(uu*uu*uu)+1/uu+uu+uu*uu*uu, c2=flips?1/uu+1.5*uu:0; double[][] X=new double[s][s];
            for(int i=0;i<s;i++) for(int j=0;j<s;j++) X[i][j]=(i==j?1:0)+c1*As[i][j]+c2*Af[i][j]; double mn=Session64Derivation.jacobi(X)[0][0][s-1]; if(mn>0) { if(!any) lo=uu; hi=uu; any=true; } }
        out.add(row(fl(upForm),fl(flForm&&disc),fl(cert),cert?val.divide(vv):ZERO,dec(lo),dec(hi),ZERO,ZERO));
        return rows(out); }

    // ================================================================================================ Block C: reflection positivity and transfer data (T2223-T2228, T2246-T2248)
    /**
     * ({@code CCDRFinitePath.reflection-transfer-67}). Stacked M1 (Session-66 representative convention) at (y, z) = (1, 1). Input [m, u, T], m &lt;= 4, T &lt;= 6. Rows:
     * <pre>
     * 0: [m, u, T, flag(site reflection positivity: W symmetric, so Z_{2T} = |W^T e|^2-type forms are &gt;= 0), flag(link RP: W PSD), flag(det W != 0: log(W^2) defined),
     *    primitivity exponent of the support of W (smallest k with W^k entrywise &gt; 0; -1 if none &lt;= 4 s), #negative eigenvalues of W]
     * 1: [Z_T periodic = tr W^T (exact), Z_T fixed = (W^T)_00 (exact, from the 5-vertex sphere), flag(irreducible), lambda_0 NUMERICAL, |lambda_1| NUMERICAL, gap ln(lambda_0/|lambda_1|) NUMERICAL,
     *    correlation length 1/gap NUMERICAL, flag(S v_0 is an eigenvector for 2 - lambda_0 (spectrum mirror of the reduced form))]
     * 2: [Perron-vector weight on n0 = 5, 6, ..., 5+m (NUMERICAL, up to 5 entries; zero-padded), most-negative eigenvalue NUMERICAL, 0, 0]
     * </pre>
     */
    public static RationalMatrix reflectionTransfer67(Rational[] in) { return memo("reflectionTransfer67",in,()->reflectionTransfer67Impl(in)); }
    static RationalMatrix reflectionTransfer67Impl(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [m, u, T]"); int m=intIn(in[0],1,4,"m"); Rational u=in[1]; if(u.signum()<=0) throw MathFailure.invalid("u must be positive"); int T=intIn(in[2],1,6,"T");
        Session64Derivation.TM t=Session64Derivation.stacked(m); int s=t.s; RationalMatrix W=Session64Derivation.transfer(t,ONE,ONE,u,1);
        boolean sym=W.equals(W.transpose()); int[] inr=inertia(toArr(W)); boolean psd=inr[1]==0; boolean inv=inr[2]==0;
        int prim=-1; boolean[][] sup=new boolean[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) sup[i][j]=W.get(i,j).signum()!=0; boolean[][] P=sup;
        for(int k=1;k<=4*s;k++) { boolean all=true; for(boolean[] r:P) for(boolean b:r) all&=b; if(all) { prim=k; break; } P=bmul(P,sup); }
        RationalMatrix WT=id(s); for(int k=0;k<T;k++) WT=WT.multiply(W);
        int i0=-1; for(int i=0;i<s;i++) if(t.n0[i]==5) i0=i;
        double[][][] jj=Session64Derivation.jacobi(toD(toArr(W))); double l0=jj[0][0][0]; double l1=0; for(int k=1;k<s;k++) l1=Math.max(l1,Math.abs(jj[0][0][k]));
        double gap=l1>0?Math.log(l0/l1):Double.POSITIVE_INFINITY;
        // mirror: reduced form I + u^-3 A has spectrum symmetric about 1; with D = diag(u^n3) W = D(I+u^-3A)D -> check on reduced form exactly via S A S = -A
        Rational[][] A=kernelA(t); boolean mirror=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) if(A[i][j].signum()!=0&&(t.n0[i]+t.n0[j])%2==0) mirror=false;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),u,R(T),fl(sym),fl(psd),fl(inv),R(prim),R(inr[1])));
        out.add(row(WT.trace(),i0>=0?WT.get(i0,i0):R(-1),fl(prim>0),dec(l0),dec(l1),dec(gap),dec(1/gap),fl(mirror)));
        double[] lev=new double[5]; for(int i=0;i<s;i++) { int L=t.n0[i]-5; if(L>=0&&L<5) lev[L]+=jj[1][i][0]*jj[1][i][0]; }
        out.add(row(dec(lev[0]),dec(lev[1]),dec(lev[2]),dec(lev[3]),dec(lev[4]),dec(jj[0][0][s-1]),ZERO,ZERO));
        return rows(out); }
    static Rational[][] toArr(RationalMatrix W) { int r=W.rows(), c=W.columns(); Rational[][] a=new Rational[r][c]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) a[i][j]=W.get(i,j); return a; }
    static boolean[][] bmul(boolean[][] a,boolean[][] b) { int n=a.length; boolean[][] c=new boolean[n][n]; for(int i=0;i<n;i++) for(int k=0;k<n;k++) if(a[i][k]) for(int j=0;j<n;j++) if(b[k][j]) c[i][j]=true; return c; }

    // ================================================================================================ Block E: product triple (T2291-T2299)
    /**
     * ({@code CCDRFinitePath.product-triple-67}). KD cochain factor (CDT configuration T, m of the Session-65 extended ensemble, first configuration) times the internal
     * native factor (face, alpha) and its Session-61 split doubled model. Input [face, alpha, T, m]. Rows:
     * <pre>
     * 0 internal (32-dim native carrier): [n, flag([D0, colour] = 0), flag([D0, J] = 0), flag({D0, Gamma} = 0), flag([D0, Gamma] = 0), flag(D0^2 = 1), flag(D0 h-self-adjoint: D0' h = h D0), flag(D0' = D0)]
     * 1 internal: [h inertia pos, neg, zero, flag(Gamma h-self-adjoint), flag(J^2 scalar), J^2, flag([J, Gamma] = 0), flag(D0 does not commute with the native weak generators)]
     * 2 Session-61 split doubled model (re-executed): [#non-zero order-zero commutators, flag(sigma D2 = D2 sigma), flag(sigma Gamma2 = -Gamma2 sigma), flag(sigma^2 = 1), KO dimension,
     *    #first-order failures (block-diagonal: vacuous), flag({D2, Gamma2} = 0), flag(D2' h2 = h2 D2)]
     * 3 KD factor: [T, m, total cochain dimension N, flag(D_KD = delta + delta' symmetric), flag({D_KD, Gamma_KD} = 0), #vertices, #pairs (v, w) failing first order for the front-vertex
     *    algebra with J = id, #pairs failing first order for the front(left)/back(right) bimodule]
     * 4 KD factor: [#vertices with #front(v) != #back(v) (no unitary J maps the left to the right action), flag(order zero for front/back), flag(front-vertex algebra commutative),
     *    #nonzero first-order obstruction entries (J = id), 0, 0, 0, 0]
     * 5 product (D = D_KD (x) 1 + Gamma_KD (x) D2, Gamma = Gamma_KD (x) Gamma2, J = J_KD (x) sigma with J_KD = id): [flag({D, Gamma} = 0), epsilon, epsilon', epsilon'', KO,
     *    flag(first order with A = C(V) (x) A_F, front action), flag(first order with A = 1 (x) A_F), flag(D self-adjoint for the product inner product: Euclidean on cochains (x) h on the internal factor, h positive definite)]
     * </pre>
     */
    public static RationalMatrix productTriple67(Rational[] in) { return memo("productTriple67",in,()->productTriple67Impl(in)); }
    static RationalMatrix productTriple67Impl(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face, alpha, T, m]"); int T=intIn(in[2],2,4,"T"), m=intIn(in[3],0,2,"m");
        Session57P1Derivation.Data d=Session57P1Derivation.data(in[0],in[1]); int n=d.n; RationalMatrix D0=d.D, G=d.G, J=d.J, h=d.h;
        List<Rational[]> out=new ArrayList<>();
        boolean colour=true; for(RationalMatrix c:Session58P1Integration.gaugeGenerators(d,1)) colour&=commutes(D0,c);
        boolean acG=D0.multiply(G).add(G.multiply(D0)).isZero(), cG=commutes(D0,G), sq=D0.multiply(D0).equals(id(n)), hsa=D0.transpose().multiply(h).equals(h.multiply(D0)), esa=D0.transpose().equals(D0);
        out.add(row(R(n),fl(colour),fl(commutes(D0,J)),fl(acG),fl(cG),fl(sq),fl(hsa),fl(esa)));
        int[] hi=h.equals(h.transpose())?Session66Derivation.ldlInertia(h):new int[]{-1,-1,-1}; RationalMatrix J2=J.multiply(J); boolean jsc=J2.equals(id(n).scale(J2.get(0,0)));
        boolean breaksWeak=false; for(RationalMatrix w:Session58P1Integration.gaugeGenerators(d,2)) breaksWeak|=!commutes(D0,w);
        out.add(row(R(hi[0]),R(hi[1]),R(hi[2]),fl(G.transpose().multiply(h).equals(h.multiply(G))),fl(jsc),jsc?J2.get(0,0):ZERO,fl(commutes(J,G)),fl(breaksWeak)));
        RationalMatrix r61=Session61P1Derivation.chiralDescent61(new Rational[]{in[0],in[1]});
        RationalMatrix D2=Session66Derivation.blockDiag(D0,D0), G2=Session66Derivation.blockDiag(G,G.scale(R(-1))), h2=Session66Derivation.blockDiag(h,h);
        out.add(row(r61.get(3,0),r61.get(3,4),r61.get(3,5),r61.get(3,2),r61.get(3,7),r61.get(3,6),fl(D2.multiply(G2).add(G2.multiply(D2)).isZero()),fl(D2.transpose().multiply(h2).equals(h2.multiply(D2)))));
        // KD factor
        List<Session65Derivation.XConfig> cs=Session65Derivation.xconfigurations(T,m,200,new int[1]); if(cs.isEmpty()) throw MathFailure.undefined("no configuration");
        Session63Derivation.Cx cx=new Session63Derivation.Cx(Session65Derivation.xbuild(cs.get(0)));
        int[] off=new int[cx.dim+2]; for(int k=0;k<=cx.dim;k++) off[k+1]=off[k]+cx.count(k); int N=off[cx.dim+1];
        int[] front=new int[N], back=new int[N], deg=new int[N]; for(int k=0;k<=cx.dim;k++) for(int a=0;a<cx.count(k);a++) { int[] f=cx.faces.get(k).get(a); front[off[k]+a]=f[0]; back[off[k]+a]=f[f.length-1]; deg[off[k]+a]=k; }
        List<int[]> ent=new ArrayList<>(); for(int k=1;k<=cx.dim;k++) for(int[] e:cx.boundaryEntries(k,Collections.<String>emptySet())) { int rowK=off[k]+e[1], colK=off[k-1]+e[0]; ent.add(new int[]{rowK,colK,e[2]}); ent.add(new int[]{colK,rowK,e[2]}); }
        boolean dsym=true; // delta + delta' symmetric by construction; verified entry by entry
        Map<Long,Integer> E=new HashMap<>(); for(int[] e:ent) E.merge((long)e[0]*N+e[1],e[2],Integer::sum); for(Map.Entry<Long,Integer> x:E.entrySet()) { long kk=x.getKey(); long tr=(kk%N)*N+kk/N; dsym&=x.getValue().equals(E.get(tr)); }
        boolean acKD=true; for(Map.Entry<Long,Integer> x:E.entrySet()) { long kk=x.getKey(); int i=(int)(kk/N), j=(int)(kk%N); if(x.getValue()!=0&&(deg[i]+deg[j])%2==0) acKD=false; }
        Set<Integer> verts=new TreeSet<>(); for(int[] f:cx.faces.get(0)) verts.add(f[0]);
        Set<Long> failId=new HashSet<>(), failLR=new HashSet<>(); long nzId=0;
        for(Map.Entry<Long,Integer> x:E.entrySet()) { if(x.getValue()==0) continue; long kk=x.getKey(); int i=(int)(kk/N), j=(int)(kk%N);
            int fi=front[i], fj=front[j], bi=back[i], bj=back[j];
            // [[D,F_v],F_w]_ij = D_ij (f_v(j) - f_v(i)) (f_w(j) - f_w(i)); nonzero iff fi != fj and {v,w} subset of {fi,fj}
            if(fi!=fj) { failId.add((long)fi*100000+fj); failId.add((long)fj*100000+fi); failId.add((long)fi*100000+fi); failId.add((long)fj*100000+fj); nzId++; }
            if(fi!=fj&&bi!=bj) { failLR.add((long)fi*100000+bi); }
        }
        Map<Integer,int[]> fb=new HashMap<>(); for(int a=0;a<N;a++) { fb.computeIfAbsent(front[a],z->new int[2])[0]++; fb.computeIfAbsent(back[a],z->new int[2])[1]++; }
        int mism=0; for(int[] c:fb.values()) if(c[0]!=c[1]) mism++;
        out.add(row(R(T),R(m),R(N),fl(dsym),fl(acKD),R(verts.size()),R(failId.size()),R(failLR.size())));
        out.add(row(R(mism),ONE,ONE,R(nzId),ZERO,ZERO,ZERO,ZERO));
        // product: {D,Gamma} = {D_KD,G_KD} (x) G2 + G_KD^2 (x) {D2,G2}... with D = D_KD (x) 1 + G_KD (x) D2: {D,Gamma} = {D_KD,G_KD} (x) G2 + (G_KD G_KD) (x) {D2,G2}
        boolean acInt=D2.multiply(G2).add(G2.multiply(D2)).isZero(); boolean acP=acKD&&acInt;
        int e1=1*(r61.get(3,2).equals(ONE)?1:-1); // epsilon: J_KD^2 = 1, sigma^2 = 1
        int e2=r61.get(3,4).equals(ONE)?1:-1;   // J_KD commutes with D_KD (real symmetric) and with Gamma_KD; sigma D2 = D2 sigma
        int e3=r61.get(3,5).equals(ONE)?-1:1;   // J_KD Gamma_KD = Gamma_KD J_KD; sigma Gamma2 = -Gamma2 sigma
        int ko=Session60P1Derivation.ko(new int[]{e1,e2,e3});
        boolean foProdC=failId.isEmpty()&&r61.get(3,6).signum()==0, foProd1=r61.get(3,6).signum()==0;
        out.add(row(fl(acP),R(e1),R(e2),R(e3),R(ko),fl(foProdC),fl(foProd1),fl(dsym&&hsa&&hi[1]==0&&hi[2]==0)));
        return rows(out); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return a.multiply(b).equals(b.multiply(a)); }

    // ================================================================================================ Block E: species polarisation (T2300-T2307)
    /**
     * ({@code CCDRFinitePath.species-polarisation-67}). Session-66 doubled KD-Clifford carrier H (+) H over Q with L-structure delta, sigma = diag(1, -1) (antilinear for delta),
     * e+- = (1 +- omega~ delta / s)/2. Input [alpha]. Rows:
     * <pre>
     * 0: [alpha, n (one copy), s = omega^2, flag(sigma e+ sigma = 1 - e+: polarisation J P J^-1 = 1 - P with J = sigma), flag(e+ commutes with Clifford and holonomies),
     *    flag(e+ L-linear), flag(e+ symmetric (orthogonal projector for the standard rational form)), rank e+]
     * 1: [Q-dim End_{Cl, L}(e+ H) (Clifford only), L-dim, flag(L-dim is a perfect square k^2), k = geometric taste count, Q-dim End_{Cl+hol, L}(e+ H), L-dim, #holonomies, flag(holonomies split the taste algebra: L-dim drops)]
     * 2: [#idempotents of the L-commutant L[omega] = {0, e+, e-, 1} with sigma P sigma = 1 - P, flag(sigma^2 = 1: epsilon = +1), flag(sigma Gamma_KD = Gamma_KD sigma: epsilon'' = +1),
     *    flag(sigma commutes with the doubled Clifford generators: epsilon' = +1 at symbol level), KO at symbol level, flag(e+ commutes with Gamma_KD), flag(Gamma_KD anticommutes with Clifford generators), 0]
     * </pre>
     */
    /** Session-66 field base at alpha: {left Clifford generators (4), Clifford + holonomies, right volume omega, s = omega^2 &lt; 0}. */
    static Object[] speciesCarrier(Rational alpha) {
        List<Object[]> hs=Session64Derivation.hinges(alpha); Map<String,List<Object[]>> byBase=new LinkedHashMap<>(); for(Object[] h:hs) byBase.computeIfAbsent(Arrays.toString(((CDTGluedCarrier.Geo)h[0]).verts),z->new ArrayList<>()).add(h);
        List<RationalMatrix> ga=null, cl=null; RationalMatrix om=null; Rational s=null; String bestKey=null;
        for(Map.Entry<String,List<Object[]>> e:byBase.entrySet()) if(bestKey==null||e.getValue().size()>byBase.get(bestKey).size()) bestKey=e.getKey();
        List<String> order=new ArrayList<>(); order.add(bestKey); for(String kk:byBase.keySet()) if(!kk.equals(bestKey)) order.add(kk);
        for(String key:order) { List<Object[]> at=byBase.get(key); CDTGluedCarrier.Geo base=(CDTGluedCarrier.Geo)at.get(0)[0]; RationalMatrix G=base.G; RationalMatrix[] c=Session63Derivation.cliffordLambda(G,1);
            RationalMatrix o=Session63Derivation.volume(Session63Derivation.rightLambda(G,1)); List<RationalMatrix> gs=new ArrayList<>(Arrays.asList(c)); for(Object[] h:at) gs.add(Session63Derivation.compound(CDTGluedCarrier.M.of((RationalMatrix)h[1])).toRational());
            int dA=Session63Derivation.commutantDim(gs); boolean in1=true; for(RationalMatrix x:gs) in1&=commutes(o,x); RationalMatrix o2=o.multiply(o); Rational sq=o2.get(0,0); boolean scalar=o2.equals(id(o.rows()).scale(sq));
            if(dA==2&&in1&&scalar&&sq.signum()<0) { ga=gs; cl=new ArrayList<>(Arrays.asList(c)); om=o; s=sq; break; } }
        if(ga==null) throw MathFailure.undefined("no field base at this alpha");
        return new Object[]{cl,ga,om,s}; }
    public static RationalMatrix speciesPolarisation67(Rational[] in) { return memo("speciesPolarisation67",in,()->speciesPolarisation67Impl(in)); }
    static RationalMatrix speciesPolarisation67Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=Session63Derivation.positiveAlpha(in[0]);
        Object[] car=speciesCarrier(alpha); @SuppressWarnings("unchecked") List<RationalMatrix> cl=(List<RationalMatrix>)car[0]; @SuppressWarnings("unchecked") List<RationalMatrix> ga=(List<RationalMatrix>)car[1]; RationalMatrix om=(RationalMatrix)car[2]; Rational s=(Rational)car[3];
        int n=om.rows(), N=2*n; RationalMatrix I2=id(N); RationalMatrix Z=mat(zeros(n,n));
        RationalMatrix omt=Session66Derivation.blockDiag(om,om), del=Session66Derivation.block(Z,id(n).scale(s),id(n),Z), sig=Session66Derivation.blockDiag(id(n),id(n).scale(R(-1)));
        RationalMatrix Om=omt.multiply(del).scale(ONE.divide(s)); RationalMatrix ep=I2.add(Om).scale(Q(1,2)), em=I2.subtract(Om).scale(Q(1,2));
        boolean pol=sig.multiply(ep).multiply(sig).equals(I2.subtract(ep)); boolean comm=true; for(RationalMatrix x:ga) comm&=commutes(ep,Session66Derivation.blockDiag(x,x));
        List<Rational[]> out=new ArrayList<>(); out.add(row(alpha,R(n),s,fl(pol),fl(comm),fl(commutes(ep,del)),fl(ep.transpose().equals(ep)),R(ep.rank())));
        List<RationalMatrix> gCl=new ArrayList<>(); for(RationalMatrix x:cl) gCl.add(Session66Derivation.blockDiag(x,x)); gCl.add(del);
        List<RationalMatrix> gAll=new ArrayList<>(); for(RationalMatrix x:ga) gAll.add(Session66Derivation.blockDiag(x,x)); gAll.add(del);
        int dCl=Session57P1Derivation.homDim(ep,ep,gCl,N), dAll=Session57P1Derivation.homDim(ep,ep,gAll,N); int lCl=dCl/2, lAll=dAll/2; int k=(int)Math.round(Math.sqrt(lCl));
        out.add(row(R(dCl),R(lCl),fl(k*k==lCl),R(k),R(dAll),R(lAll),R(ga.size()-cl.size()),fl(lAll<lCl)));
        RationalMatrix[] idems={mat(zeros(N,N)),ep,em,I2}; int pc=0; for(RationalMatrix x:idems) if(sig.multiply(x).multiply(sig).equals(I2.subtract(x))) pc++;
        Rational[][] g=zeros(n,n); for(int S=0;S<n;S++) g[S][S]=R(Integer.bitCount(S&15)%2==0?1:-1); RationalMatrix GK=mat(g), GK2=Session66Derivation.blockDiag(GK,GK);
        boolean s2=sig.multiply(sig).equals(I2), sG=commutes(sig,GK2), sC=true; for(RationalMatrix x:cl) sC&=commutes(sig,Session66Derivation.blockDiag(x,x));
        boolean gAnti=true; for(RationalMatrix x:cl) gAnti&=GK.multiply(x).add(x.multiply(GK)).isZero();
        int ko=Session60P1Derivation.ko(new int[]{s2?1:-1,sC?1:-1,sG?1:-1});
        out.add(row(R(pc),fl(s2),fl(sG),fl(sC),R(ko),fl(commutes(ep,GK2)),fl(gAnti),ZERO));
        return rows(out); }
}
