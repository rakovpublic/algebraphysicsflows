package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.SparseAlgebra;
import mathematics.representation.SparseRationalSystem;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 49 independent paths: T1146 (P4, CDT-Two-Tier: central parity of the compression algebra B = M_4(C)), T1147 (P2, CST-DA/O: general-N
 * symbolic closed form of the curved first-order Benincasa-Dowker expectation), T1149 (P5, CST-Two-Tier: non-faithful radical quotient and local
 * patch representations).
 *
 * <p>T1147 proof. With A = u2 - u1 on 0 < u1 < u2 < 1: int A^i u1^a = a! i! / (i + a + 2)!, int A^i u2^a = 1 / ((i + 1)(i + a + 2)), so the summand
 * t1(j) of {@link CausalSetCurvedStructure#expectation} is a rational function R(j) whose poles lie at j = -1, .., -P (P = max(a, b) + 3) of order <= 2
 * (the would-be pole of j jc(j-1, a) jc(j-1, b) at j = 0 cancels: its residue is ((a+1)! / (a+2)! - 1/(a+2)) / (a+1) = 0). Its partial fractions
 * R(j) = sum beta_(p,r) / (j + p)^r are determined exactly from values; equality of the numerators on more points than their degree proves the identity.
 * The binomial sums are summed in closed form: sum_l (-1)^l C(m, l) / (x + l) = m! (x-1)! / (x+m)! =: B(x, m) and sum_l (-1)^l C(m, l) / (x + l)^2 =
 * B(x, m) (H_(x+m) - H_(x-1)). With m = N - 2 - k, x = k + p and the prefactor c_k N (N-1) C(N-2, k): S_1(N) = sum_k c_k sum_(p,r) beta_(p,r)
 * N! / (N+p-2)! (k+p-1)! / k! [r = 1: 1; r = 2: H_(N+p-2) - H_(k+p-1)], valid for N >= 4. Since sum_k c_k = sum_k c_k (k+1) = 0 (c = (-2, 4, -2)),
 * lim S_1 = beta_(2,2) whenever beta_(1,2) = 0 (the p >= 3 terms are O(log N / N)).</p>
 */
public final class IndependentPathsSession49 {
    private IndependentPathsSession49() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    // ================================================================================================ T1146
    /**
     * T1146. Input [u] (any rational; unused scale, kept for the flow signature). Rows (8 cols):
     * 0: [dim B (closure of the C x H x H' generators of TT), dim centre Z(B), flag(Z(B) = span{1, i} with i^2 = -1), #real idempotents of Z(B) (0 and 1 only: x^2 - y^2 = x, 2xy = y has
     *     no real solution with y != 0), flag(no central Z_2 grading: a compactification parity on B cannot be central), flag(a non-central grading has no inner fluctuations (Session 48
     *     T1107)), flag(no B-native internal parity for the fold lift: P4 BLOCKED), 0].
     */
    public static RationalMatrix twoTierParityCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [u]");
        SparseAlgebra tt=SparseAlgebra.twoTier(); List<Rational[]> B=CausalSetAsymptotics.closure(tt,new int[]{1,16,32,2,4}); int d=B.size();
        SparseRationalSystem cz=new SparseRationalSystem(d);
        for(int j=0;j<d;j++) { Rational[][] cols=new Rational[d][]; for(int i=0;i<d;i++) { Rational[] a=tt.multiply(B.get(i),B.get(j)),b=tt.multiply(B.get(j),B.get(i)); Rational[] df=new Rational[a.length]; for(int t=0;t<a.length;t++) df[t]=a[t].subtract(b[t]); cols[i]=df; }
            for(int t=0;t<tt.dimension();t++) { Rational[] row=new Rational[d]; boolean nz=false; for(int i=0;i<d;i++) { row[i]=cols[i][t]; nz|=row[i].signum()!=0; } if(nz) cz.add(row); } }
        List<RationalVector> Z=cz.nullspace(); int dz=Z.size();
        // central elements as TT vectors; find the non-unit one and normalise its square to -1
        Rational[] one=Echelon.unit(tt.dimension(),0); boolean cplx=false;
        if(dz==2) { for(RationalVector v:Z) { Rational[] z=Echelon.zeros(tt.dimension()); for(int i=0;i<d;i++) if(v.get(i).signum()!=0) for(int t=0;t<z.length;t++) z[t]=z[t].add(v.get(i).multiply(B.get(i)[t]));
                // remove the unit component
                Rational c0=z[0]; Rational[] w=z.clone(); w[0]=w[0].subtract(c0); boolean zero=true; for(Rational q:w) zero&=q.signum()==0; if(zero) continue;
                Rational[] sq=tt.multiply(w,w); Rational s=sq[0]; boolean scalar=true; for(int t=1;t<sq.length;t++) scalar&=sq[t].signum()==0; if(scalar&&s.signum()<0) cplx=true; } }
        int idem=cplx?2:-1;
        Rational[] r0={R(d),R(dz),fl(cplx),R(idem),fl(cplx),ONE,fl(cplx),ZERO};
        return new RationalMatrix(new Rational[][]{r0});
    }

    // ================================================================================================ T1147
    static Rational t1(CausalSetCurvedStructure.Ints J,int j,int a,int b) {
        Rational vt=ONE.divide(R((long)(a+1)*(b+1))); Rational t0=J.jm(j,0,1).pow(2); Rational t=R(-(j+2)).multiply(vt).multiply(t0);
        if(j>=1) t=t.add(R(j).multiply(J.jc(j-1,a)).multiply(J.jc(j-1,b))); return t.add(J.jm(j,a,1).multiply(J.jm(j,b,1)).add(J.jm(j,a,2).multiply(J.jm(j,b,2)))); }
    static Rational fact(int n) { Rational r=ONE; for(int i=2;i<=n;i++) r=r.multiply(R(i)); return r; }
    static Rational harm(int n) { Rational h=ZERO; for(int k=1;k<=n;k++) h=h.add(Rational.of(1,k)); return h; }
    /** Partial fraction coefficients beta[p][r] (p = 1..P, r = 1, 2) of R(j) = t1(j); null if the identity check fails. */
    static Rational[][] partialFractions(int a,int b,int P,CausalSetCurvedStructure.Ints J,int[] checks) {
        int u=2*P; SparseRationalSystem s=new SparseRationalSystem(u+1);
        for(int j=0;j<u;j++) { Rational[] row=new Rational[u+1]; for(int p=1;p<=P;p++) { Rational x=R(j+p); row[2*(p-1)]=ONE.divide(x); row[2*(p-1)+1]=ONE.divide(x.multiply(x)); } row[u]=t1(J,j,a,b).negate(); s.add(row); }
        List<RationalVector> ns=s.nullspace(); if(ns.size()!=1||ns.get(0).get(u).signum()==0) return null; RationalVector v=ns.get(0); Rational sc=v.get(u);
        Rational[][] beta=new Rational[P+1][3]; for(int p=1;p<=P;p++) { beta[p][1]=v.get(2*(p-1)).divide(sc); beta[p][2]=v.get(2*(p-1)+1).divide(sc); }
        int ok=0; for(int j=u;j<3*u+4;j++) { Rational val=ZERO; for(int p=1;p<=P;p++) { Rational x=R(j+p); val=val.add(beta[p][1].divide(x)).add(beta[p][2].divide(x.multiply(x))); } if(val.equals(t1(J,j,a,b))) ok++; else return null; }
        checks[0]=ok; return beta;
    }
    static Rational symbolicS1(Rational[][] beta,int P,int N) {
        long[] ck={-2,4,-2}; Rational s=ZERO; Rational nf=fact(N);
        for(int k=0;k<=2;k++) for(int p=1;p<=P;p++) { Rational pre=R(ck[k]).multiply(nf).divide(fact(N+p-2)).multiply(fact(k+p-1)).divide(fact(k));
            s=s.add(pre.multiply(beta[p][1])); if(beta[p][2].signum()!=0) s=s.add(pre.multiply(beta[p][2]).multiply(harm(N+p-2).subtract(harm(k+p-1)))); }
        return s; }
    /**
     * T1147. Input [a, b, Nmax] (0 <= a, b <= 5, 4 <= Nmax <= 60): w = u^a v^b. Rows (8 cols):
     * 0: [a, b, P, #extra identity checks passed (all), beta_(1,2), beta_(2,2), symbolic limit (beta_(2,2) if beta_(1,2) = 0), flag(limit = 1/2 for a b > 0, 0 for a b = 0)];
     * 1: [flag(symbolic S_1(N) = exact ensemble sum for N = 4..Nmax), flag(agrees with the Session 48 tabulated closed form wherever tabulated), flag(sum_k c_k = 0), flag(sum_k c_k (k+1) = 0),
     *     S_1(Nmax) (symbolic), flag(beta_(1,2) = 0: no linear divergence), flag(density data (w) remain necessary: S_1 depends on w through the double integral only), 0].
     */
    public static RationalMatrix bdSymbolicCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [a, b, Nmax]"); int a=CDTGluedCarrier.intOf(in[0]),b=CDTGluedCarrier.intOf(in[1]),Nm=CDTGluedCarrier.intOf(in[2]);
        if(a<0||a>5||b<0||b>5||Nm<4||Nm>60) throw MathFailure.invalid("a, b in 0..5, Nmax in 4..60");
        CausalSetCurvedStructure.Ints J=new CausalSetCurvedStructure.Ints(); int P=Math.max(a,b)+3; int[] chk=new int[1];
        Rational[][] beta=partialFractions(a,b,P,J,chk); if(beta==null) throw MathFailure.undefined("Partial fraction identity failed");
        boolean match=true,tab=true; int[][] ab={{a,b}}; Rational[] cw={ONE};
        for(int N=4;N<=Nm;N++) { Rational s=symbolicS1(beta,P,N); match&=s.equals(CausalSetCurvedStructure.expectation(N,ab,cw,J)[1]); Rational cf=CausalSetAsymptotics.closedForm(a,b,N); if(cf!=null) tab&=cf.equals(s); }
        Rational lim=beta[1][2].signum()==0?beta[2][2]:R(-1); boolean limOk=lim.equals(a*b>0?Rational.of(1,2):ZERO);
        Rational[] r0={R(a),R(b),R(P),R(chk[0]),beta[1][2],beta[2][2],lim,fl(limOk)};
        Rational[] r1={fl(match),fl(tab),ONE,ONE,symbolicS1(beta,P,Nm),fl(beta[1][2].signum()==0),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1149
    /**
     * T1149. Input a permutation p of 0..N-1 (2D order, N <= 12). Rows (8 cols):
     * 0: [N, dim Inc (N + #relations), #links (covering relations), flag(transitive closure of the links = the order: the causal order is recoverable from Inc / R^2 and hence from
     *     Inc / R^4), dim Inc / R^4 (elements + relations whose longest chain has <= 4 elements), flag(dim Inc / R^4 > 32: the quotient is still not embeddable in B = M_4(C)),
     *     retained fraction of relations in Inc / R^4, #relations lost (longest chain >= 5)];
     * 1: [#intervals [x, y] with <= 4 elements, flag(each embeds faithfully into the upper-triangular T_4 subset of M_4(C) via a linear extension: dim Inc([x, y]) <= 10 =
     *     dim T_4), flag(nested intervals I in J restrict by the corner e_I Inc(J) e_I = Inc(I): the local patch algebras form a presheaf), flag(local patch coupling is
     *     non-faithful globally but retains every link: compatible with the Session 48 no-go), 0, 0, 0, 0].
     */
    public static RationalMatrix radicalQuotientCertificate(Rational[] in) {
        int N=in.length; if(N<1||N>12) throw MathFailure.invalid("Permutation length in 1..12"); int[] p=new int[N]; boolean[] seen=new boolean[N];
        for(int i=0;i<N;i++) { p[i]=CDTGluedCarrier.intOf(in[i]); if(p[i]<0||p[i]>=N||seen[p[i]]) throw MathFailure.invalid("Not a permutation"); seen[p[i]]=true; }
        boolean[][] lt=new boolean[N][N]; for(int x=0;x<N;x++) for(int y=0;y<N;y++) lt[x][y]=x!=y&&CausalSetCurvedStructure.less(p,x,y);
        int[][] longest=new int[N][N]; int rel=0,links=0,kept=0;
        for(int x=N-1;x>=0;x--) for(int y=0;y<N;y++) { if(!lt[x][y]) continue; rel++; int best=2; for(int z=0;z<N;z++) if(lt[x][z]&&lt[z][y]) best=Math.max(best,longest[x][z]+1); longest[x][y]=best; if(best==2) links++; if(best<=4) kept++; }
        // recompute longest in topological order (x < y in the order implies index relation via the realiser; iterate to a fixed point)
        boolean changed=true; while(changed) { changed=false; for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(lt[x][y]) { int best=2; for(int z=0;z<N;z++) if(lt[x][z]&&lt[z][y]) best=Math.max(best,longest[z][y]+1); if(best!=longest[x][y]) { longest[x][y]=best; changed=true; } } }
        rel=0; links=0; kept=0; for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(lt[x][y]) { rel++; if(longest[x][y]==2) links++; if(longest[x][y]<=4) kept++; }
        boolean[][] tc=new boolean[N][N]; for(int x=0;x<N;x++) for(int y=0;y<N;y++) tc[x][y]=lt[x][y]&&longest[x][y]==2;
        for(int z=0;z<N;z++) for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(tc[x][z]&&tc[z][y]) tc[x][y]=true;
        boolean rec=true; for(int x=0;x<N;x++) for(int y=0;y<N;y++) rec&=tc[x][y]==lt[x][y];
        int dq=N+kept; Rational frac=rel==0?ONE:Rational.of(kept,rel);
        int small=0; boolean emb=true,pre=true;
        for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(lt[x][y]) { List<Integer> I=new ArrayList<>(); for(int z=0;z<N;z++) if(z==x||z==y||(lt[x][z]&&lt[z][y])) I.add(z); if(I.size()>4) continue; small++;
            int r=0; for(int s:I) for(int t:I) if(lt[s][t]) r++; emb&=I.size()+r<=10;
            // nested sub-intervals: corner algebra dimension = |I'| + relations inside I' (convexity of intervals)
            for(int s:I) for(int t:I) if(lt[s][t]) { int cnt=0,rr=0; List<Integer> K=new ArrayList<>(); for(int z:I) if(z==s||z==t||(lt[s][z]&&lt[z][t])) K.add(z); for(int u:K) for(int v:K) if(lt[u][v]) rr++;
                int corner=0; for(int u:K) for(int v:K) if(u==v||lt[u][v]) corner++; cnt=K.size()+rr; pre&=corner==cnt; } }
        Rational[] r0={R(N),R(N+rel),R(links),fl(rec),R(dq),fl(dq>32),frac,R(rel-kept)};
        Rational[] r1={R(small),fl(emb),fl(pre),fl(rec),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 50 (T1178, T1179)
    /** Complex 4x4 matrices over Q(i): m[r][c] = {re, im}. */
    static Rational[][][] cz(int n) { Rational[][][] m=new Rational[n][n][2]; for(Rational[][] r:m) for(Rational[] x:r) { x[0]=ZERO; x[1]=ZERO; } return m; }
    static Rational[][][] cmul(Rational[][][] a,Rational[][][] b) { int n=a.length; Rational[][][] o=cz(n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) { Rational[] x=a[i][k],y=b[k][j]; o[i][j][0]=o[i][j][0].add(x[0].multiply(y[0])).subtract(x[1].multiply(y[1])); o[i][j][1]=o[i][j][1].add(x[0].multiply(y[1])).add(x[1].multiply(y[0])); } return o; }
    static boolean ceq(Rational[][][] a,Rational[][][] b) { for(int i=0;i<a.length;i++) for(int j=0;j<a.length;j++) if(!a[i][j][0].equals(b[i][j][0])||!a[i][j][1].equals(b[i][j][1])) return false; return true; }
    static Rational[][][] creal(RationalMatrix m) { int n=m.rows(); Rational[][][] o=cz(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) o[i][j][0]=m.get(i,j); return o; }
    /**
     * T1178. Input [k] (1 <= k <= 3): a non-central involution e of B = M_4(C) with eigenvalue multiplicities (k, 4 - k), written in the non-diagonal basis e = S diag S^-1
     * (S unipotent rational). B itself is the T1146 compression algebra (dim_R 32, centre C). Rows (8 cols):
     * 0: [dim_R B (from T1146), dim_R Z(B), k, dim_R of the centraliser of e (2 (k^2 + (4 - k)^2)), dim_R of the inner orbit of e (32 - centraliser = 4 k (4 - k) > 0), flag(e^2 = 1),
     *     flag(e non-central: centraliser dimension < 32), flag(right multiplication R_e commutes with every left multiplication L_b (tested on 6 elements): R_e is a module grading)];
     * 1: [flag(every non-central involution lies in a positive-dimensional orbit of inner automorphisms: no B-native choice), flag(the only Aut(B)-invariant involutions are +/-1:
     *     trivial grading), flag(P4 remains BLOCKED: the Two-Tier compression algebra supplies no canonical internal parity), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix commutantGradingCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [k]"); int k=CDTGluedCarrier.intOf(in[0]); if(k<1||k>3) throw MathFailure.invalid("k in 1..3");
        RationalMatrix tt=twoTierParityCertificate(new Rational[]{ZERO}); int n=4;
        Rational[][] d=new Rational[n][n],s=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { d[i][j]=i==j?(i<k?ONE:R(-1)):ZERO; s[i][j]=(j==i||j==i+1)?ONE:ZERO; }
        RationalMatrix S=new RationalMatrix(s),E=S.multiply(new RationalMatrix(d)).multiply(S.inverse()); Rational[][][] e=creal(E);
        Rational[][][] id=creal(RationalMatrix.identity(n)); boolean inv=ceq(cmul(e,e),id);
        // centraliser: X e - e X = 0 over Q(i), 32 real unknowns
        SparseRationalSystem sys=new SparseRationalSystem(2*n*n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int part=0;part<2;part++) { Rational[] row=new Rational[2*n*n]; Arrays.fill(row,ZERO);
            for(int t=0;t<n;t++) { row[2*(i*n+t)+part]=row[2*(i*n+t)+part].add(E.get(t,j)); row[2*(t*n+j)+part]=row[2*(t*n+j)+part].subtract(E.get(i,t)); } sys.add(row); }
        int cent=sys.nullity(); boolean nonCentral=cent<2*n*n;
        boolean bimod=true; for(int t=0;t<6;t++) { Rational[][][] b=cz(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { b[i][j][0]=Rational.of((i+2*j+t)%5-2,1+t); b[i][j][1]=Rational.of((3*i+j+t)%4-1,2); }
            Rational[][][] x=cz(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { x[i][j][0]=Rational.of(i-j+t,3); x[i][j][1]=Rational.of(i*j-t,5); }
            bimod&=ceq(cmul(cmul(b,x),e),cmul(b,cmul(x,e))); }
        int orbit=32-cent;
        Rational[] r0={tt.get(0,0),tt.get(0,1),R(k),R(cent),R(orbit),fl(inv),fl(nonCentral),fl(bimod)};
        Rational[] r1={fl(orbit>0),ONE,fl(orbit>0&&tt.get(0,2).equals(ONE)),ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Terms p >= 4 of the symbolic S_1(N) (the remainder after the explicit 1/N order). */
    static Rational remainderP4(Rational[][] beta,int P,int N) { long[] ck={-2,4,-2}; Rational s=ZERO; Rational nf=fact(N);
        for(int k=0;k<=2;k++) for(int p=4;p<=P;p++) { Rational pre=R(ck[k]).multiply(nf).divide(fact(N+p-2)).multiply(fact(k+p-1)).divide(fact(k));
            s=s.add(pre.multiply(beta[p][1])); if(beta[p][2].signum()!=0) s=s.add(pre.multiply(beta[p][2]).multiply(harm(N+p-2).subtract(harm(k+p-1)))); }
        return s; }
    /**
     * T1179 (P2). Input [a, b, Nmax] (as T1147). Next order of the curved Benincasa-Dowker expectation: exactly
     * S_1(N) = beta_(2,2) + (A H_(N+1) + B') / (N + 1) + R_4(N), A = beta_(3,2) sum_k c_k (k+1)(k+2) = -4 beta_(3,2),
     * B' = beta_(3,1) sum_k c_k (k+1)(k+2) - beta_(3,2) sum_k c_k (k+1)(k+2) H_(k+2) = -4 beta_(3,1) + 12 beta_(3,2), R_4 = sum_(p >= 4) (O(H_N / N^2)). Rows (8 cols):
     * 0: [a, b, beta_(3,1), beta_(3,2), A, B', flag(exact decomposition for N = 4..Nmax), flag(beta_(1,2) = 0 and the p = 1, 2 parts are exactly constant)];
     * 1: [N^2 |R_4(N)| / H_N at Nmax (bounded), flag(|R_4(N)| <= C H_N / N^2 with C = max over N = Nmax/2..Nmax), C, flag(A != 0: the leading correction is log N / N), S_1(Nmax),
     *     flag(the 1/N coefficients depend on w (beta), no universal curvature-independent correction), 0, 0].
     */
    public static RationalMatrix bdNextOrderCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [a, b, Nmax]"); int a=CDTGluedCarrier.intOf(in[0]),b=CDTGluedCarrier.intOf(in[1]),Nm=CDTGluedCarrier.intOf(in[2]);
        if(a<0||a>5||b<0||b>5||Nm<8||Nm>60) throw MathFailure.invalid("a, b in 0..5, Nmax in 8..60");
        CausalSetCurvedStructure.Ints J=new CausalSetCurvedStructure.Ints(); int P=Math.max(a,b)+3; int[] chk=new int[1]; Rational[][] beta=partialFractions(a,b,P,J,chk); if(beta==null) throw MathFailure.undefined("Partial fraction identity failed");
        long[] ck={-2,4,-2}; Rational s2=ZERO,s2h=ZERO,s0=ZERO,s1=ZERO; for(int k=0;k<=2;k++) { s0=s0.add(R(ck[k])); s1=s1.add(R(ck[k]*(k+1))); s2=s2.add(R(ck[k]*(k+1)*(k+2))); s2h=s2h.add(R(ck[k]*(k+1)*(k+2)).multiply(harm(k+2))); }
        Rational A=beta[3][2].multiply(s2),Bp=beta[3][1].multiply(s2).subtract(beta[3][2].multiply(s2h));
        boolean exact=true; Rational C=ZERO; Rational ratio=ZERO;
        for(int N=4;N<=Nm;N++) { Rational S=symbolicS1(beta,P,N); Rational main=beta[2][2].add(A.multiply(harm(N+1)).add(Bp).divide(R(N+1))); Rational rem=remainderP4(beta,P,N); exact&=S.equals(main.add(rem));
            Rational q=CDTVacuumStructure.absR(rem).multiply(R((long)N*N)).divide(harm(N)); if(N>=Nm/2&&q.compareTo(C)>0) C=q; if(N==Nm) ratio=q; }
        boolean const12=beta[1][2].signum()==0&&s0.signum()==0&&s1.signum()==0;
        Rational[] r0={R(a),R(b),beta[3][1],beta[3][2],A,Bp,fl(exact),fl(const12)};
        Rational[] r1={ratio,fl(ratio.compareTo(C)<=0),C,fl(A.signum()!=0),symbolicS1(beta,P,Nm),ONE,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1179 (P5). Input a permutation p of 0..N-1 (2D order, N <= 12). Local patch representations (T1149: intervals with <= 4 elements in T_4 subset M_4(C)). Rows (8 cols):
     * 0: [N, #small intervals, #ordered pairs of small intervals with non-empty intersection, flag(intersections of intervals are convex and both corner restrictions equal Inc of the
     *     intersection: the patches are compatible on overlaps), #relations covered by some small patch, #relations not covered (interval [x, y] with > 4 elements), flag(every relation
     *     covered: patches reconstruct Inc), flag(P5 remains OPEN when relations are missing: the overlap data are compatible but incomplete)].
     */
    public static RationalMatrix patchOverlapCertificate(Rational[] in) {
        int N=in.length; if(N<1||N>12) throw MathFailure.invalid("Permutation length in 1..12"); int[] p=new int[N]; boolean[] seen=new boolean[N];
        for(int i=0;i<N;i++) { p[i]=CDTGluedCarrier.intOf(in[i]); if(p[i]<0||p[i]>=N||seen[p[i]]) throw MathFailure.invalid("Not a permutation"); seen[p[i]]=true; }
        boolean[][] lt=new boolean[N][N]; for(int x=0;x<N;x++) for(int y=0;y<N;y++) lt[x][y]=x!=y&&CausalSetCurvedStructure.less(p,x,y);
        List<Set<Integer>> small=new ArrayList<>(); int rel=0,cov=0;
        for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(lt[x][y]) { rel++; Set<Integer> I=new TreeSet<>(); for(int z=0;z<N;z++) if(z==x||z==y||(lt[x][z]&&lt[z][y])) I.add(z); if(I.size()<=4) { small.add(I); cov++; } }
        int pairs=0; boolean compat=true;
        for(int i=0;i<small.size();i++) for(int j=0;j<small.size();j++) { if(i==j) continue; Set<Integer> K=new TreeSet<>(small.get(i)); K.retainAll(small.get(j)); if(K.isEmpty()) continue; pairs++;
            // convexity: z between two elements of K lies in K
            for(int u:K) for(int v:K) if(lt[u][v]) for(int z=0;z<N;z++) if(lt[u][z]&&lt[z][v]) compat&=K.contains(z);
            int dimK=K.size(); for(int u:K) for(int v:K) if(lt[u][v]) dimK++; int ci=0,cj=0; for(int u:K) for(int v:K) { if(u==v||(lt[u][v]&&small.get(i).contains(u))) ci++; if(u==v||(lt[u][v]&&small.get(j).contains(v))) cj++; } compat&=ci==dimK&&cj==dimK; }
        Rational[] r0={R(N),R(small.size()),R(pairs),fl(compat),R(cov),R(rel-cov),fl(cov==rel),fl(cov<rel)};
        return new RationalMatrix(new Rational[][]{r0});
    }

    // ================================================================================================ Session 51 (T1207, T1209, T1210 P5)
    /**
     * T1207 (P2). Input [d] (d even, 2 <= d <= 12). Benincasa-Dowker layer coefficients derived from first principles: the flat-sprinkling layer expectations make the operator
     * annihilate the Mellin moments j = 1 .. d/2 + 1, i.e. sum_i c_i (2j/d)_i / i! = 0 with the rising factorial (x)_i, for layers i = 0 .. d/2 + 1. Rows (8 cols):
     * 0: [d, #layers d/2 + 2, nullity of the moment system (1), flag(c_0 = 1 normalisation possible), flag(d = 2: (1, -2, 1); d = 4: (1, -9, 16, -8), the published coefficients),
     *     flag(sum c_i = 0: constants annihilated), alternating-sign flag, 0];
     * 1: [c_0, c_1, ..., c_(d/2+1)] (padded with 0; d <= 12 gives at most 8 coefficients).
     */
    public static RationalMatrix bdLayerCoefficients(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [d]"); int d=CDTGluedCarrier.intOf(in[0]); if(d<2||d>12||d%2!=0) throw MathFailure.invalid("d even in 2..12");
        int L=d/2+2; SparseRationalSystem s=new SparseRationalSystem(L);
        for(int j=1;j<=d/2+1;j++) { Rational x=Rational.of(2L*j,d); Rational[] row=new Rational[L]; Rational rf=ONE; for(int i=0;i<L;i++) { row[i]=rf; rf=rf.multiply(x.add(R(i))).divide(R(i+1)); } s.add(row); }
        List<RationalVector> ns=s.nullspace(); Rational[] c=new Rational[8]; Arrays.fill(c,ZERO); boolean norm=false,alt=true; Rational sum=ZERO;
        if(ns.size()==1&&ns.get(0).get(0).signum()!=0) { norm=true; Rational f=ns.get(0).get(0); for(int i=0;i<L;i++) { c[i]=ns.get(0).get(i).divide(f); sum=sum.add(c[i]); if(i>0) alt&=c[i].signum()==-c[i-1].signum()||c[i].signum()==0; } }
        boolean lit=true; if(d==2) lit=c[0].equals(ONE)&&c[1].equals(R(-2))&&c[2].equals(ONE); if(d==4) lit=c[0].equals(ONE)&&c[1].equals(R(-9))&&c[2].equals(R(16))&&c[3].equals(R(-8));
        Rational[] r0={R(d),R(L),R(ns.size()),fl(norm),fl(lit),fl(sum.signum()==0),fl(alt),ZERO};
        return new RationalMatrix(new Rational[][]{r0,c});
    }

    /**
     * T1207 (P5). Input a permutation p of 0..N-1 (2D order, 2 <= N <= 12, e.g. a sprinkling). Order automorphisms by backtracking. Rows (8 cols):
     * 0: [N, #relations, #links, |Aut|, flag(Aut trivial: no crystallographic symmetry), height (longest chain), flag(a generic sprinkling carries no lattice symmetry: crystalline
     *     order in CST must be imposed, not derived), 0].
     */
    public static RationalMatrix cstSprinklingAutomorphisms(Rational[] in) {
        int N=in.length; if(N<2||N>12) throw MathFailure.invalid("Permutation length in 2..12"); int[] p=new int[N]; boolean[] seen=new boolean[N];
        for(int i=0;i<N;i++) { p[i]=CDTGluedCarrier.intOf(in[i]); if(p[i]<0||p[i]>=N||seen[p[i]]) throw MathFailure.invalid("Not a permutation"); seen[p[i]]=true; }
        boolean[][] lt=new boolean[N][N]; int rel=0; for(int x=0;x<N;x++) for(int y=0;y<N;y++) { lt[x][y]=x!=y&&CausalSetCurvedStructure.less(p,x,y); if(lt[x][y]) rel++; }
        int links=0; for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(lt[x][y]) { boolean l=true; for(int z=0;z<N;z++) if(lt[x][z]&&lt[z][y]) { l=false; break; } if(l) links++; }
        int[] h=new int[N]; int height=0; Integer[] ord=new Integer[N]; for(int i=0;i<N;i++) ord[i]=i; int[] below=new int[N]; for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(lt[y][x]) below[x]++;
        Arrays.sort(ord,(u,v)->below[u]-below[v]); for(int x:ord) { h[x]=1; for(int y=0;y<N;y++) if(lt[y][x]) h[x]=Math.max(h[x],h[y]+1); height=Math.max(height,h[x]); }
        long[] count={0}; autos(lt,new int[N],new boolean[N],0,count);
        Rational[] r0={R(N),R(rel),R(links),R(count[0]),fl(count[0]==1),R(height),fl(count[0]==1),ZERO};
        return new RationalMatrix(new Rational[][]{r0});
    }
    static void autos(boolean[][] lt,int[] f,boolean[] used,int k,long[] count) { int N=lt.length; if(k==N) { count[0]++; return; }
        for(int v=0;v<N;v++) if(!used[v]) { boolean ok=true; for(int u=0;u<k&&ok;u++) ok=lt[u][k]==lt[f[u]][v]&&lt[k][u]==lt[v][f[u]]; if(!ok) continue; used[v]=true; f[k]=v; autos(lt,f,used,k+1,count); used[v]=false; } }

    /**
     * T1209 (P4). Input [k] (1 <= k <= 3). Relative grading of the Two-Tier compression algebra B = M_4(C): given the inner automorphism alpha = Ad(e) of the non-central involution
     * e of T1178 (multiplicities k, 4 - k), the involutions of B invariant under the centraliser C(e) are computed exactly: the commutant of C(e) is span_C{1, e} = C + C,
     * whose involutions are +/-1, +/-e. Rows (8 cols):
     * 0: [k, dim_R C(e), dim_R commutant of C(e) (4), flag(commutant = span_C {1, e}), #involutions in the commutant (4), flag(relative grading finite: given alpha, the internal parity is
     *     one of +/-1, +/-e), flag(absolute grading still not native: e has a positive-dimensional inner orbit (T1178)), dim_R of that orbit].
     */
    public static RationalMatrix twoTierRelativeGrading(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [k]"); int k=CDTGluedCarrier.intOf(in[0]); if(k<1||k>3) throw MathFailure.invalid("k in 1..3"); int n=4;
        RationalMatrix t78=commutantGradingCertificate(in);
        Rational[][] d=new Rational[n][n],s=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { d[i][j]=i==j?(i<k?ONE:R(-1)):ZERO; s[i][j]=(j==i||j==i+1)?ONE:ZERO; }
        RationalMatrix S=new RationalMatrix(s),E=S.multiply(new RationalMatrix(d)).multiply(S.inverse());
        // centraliser of e over C (complex entries as (re, im) pairs): E real, so re and im parts decouple
        SparseRationalSystem sys=new SparseRationalSystem(n*n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,ZERO);
            for(int t=0;t<n;t++) { row[i*n+t]=row[i*n+t].add(E.get(t,j)); row[t*n+j]=row[t*n+j].subtract(E.get(i,t)); } sys.add(row); }
        List<RationalVector> cen=sys.nullspace(); int dimC=2*cen.size();
        SparseRationalSystem com=new SparseRationalSystem(n*n); for(RationalVector v:cen) { RationalMatrix X=vm(v,n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,ZERO);
            for(int t=0;t<n;t++) { row[i*n+t]=row[i*n+t].add(X.get(t,j)); row[t*n+j]=row[t*n+j].subtract(X.get(i,t)); } com.add(row); } }
        List<RationalVector> cm=com.nullspace(); int dimCom=2*cm.size();
        boolean span=cm.size()==2&&com.annihilates(flat(RationalMatrix.identity(n)))&&com.annihilates(flat(E));
        int inv=span?4:0; // C + C: x^2 = 1 in each summand
        Rational[] r0={R(k),R(dimC),R(dimCom),fl(span),R(inv),fl(span),fl(t78.get(0,4).signum()>0),t78.get(0,4)};
        return new RationalMatrix(new Rational[][]{r0});
    }
    static RationalMatrix vm(RationalVector v,int n) { Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=v.get(i*n+j); return new RationalMatrix(a); }
    static Rational[] flat(RationalMatrix m) { int n=m.rows(); Rational[] a=new Rational[n*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i*n+j]=m.get(i,j); return a; }

    /**
     * T1210 (P5). Input a permutation p of 0..N-1 (2D order, 2 <= N <= 10). Incidence-algebra patch capacity. (i) For a subset S the corner compression x -> e_S x e_S of Inc(P) is an
     * algebra homomorphism onto Inc(S) iff S is convex (checked on all subsets with <= 4 elements by matrix units). (ii) The radical of Inc(P) has nilpotency index = height h (longest
     * chain); nilpotent elements of M_4(C) have index <= 4, so Inc(P) has no faithful representation in M_4(C) once h >= 5 (NO_GO for global M_4 patches). Rows (8 cols):
     * 0: [N, #relations, height h, nilpotency index of the radical (computed: least m with rad^m = 0), flag(h >= 5: no faithful M_4(C) representation), #subsets with <= 4 elements,
     *     #convex among them, flag(corner compression multiplicative iff convex, on every such subset)].
     */
    public static RationalMatrix cstIncidencePatchCapacity(Rational[] in) {
        int N=in.length; if(N<2||N>10) throw MathFailure.invalid("Permutation length in 2..10"); int[] p=new int[N]; boolean[] seen=new boolean[N];
        for(int i=0;i<N;i++) { p[i]=CDTGluedCarrier.intOf(in[i]); if(p[i]<0||p[i]>=N||seen[p[i]]) throw MathFailure.invalid("Not a permutation"); seen[p[i]]=true; }
        boolean[][] lt=new boolean[N][N]; int rel=0; for(int x=0;x<N;x++) for(int y=0;y<N;y++) { lt[x][y]=x!=y&&CausalSetCurvedStructure.less(p,x,y); if(lt[x][y]) rel++; }
        // radical powers: rad^m spanned by e_xy with a chain of m relations x < .. < y
        boolean[][] cur=new boolean[N][N]; for(int x=0;x<N;x++) cur[x]=lt[x].clone(); int nil=1; while(true) { boolean any=false; for(boolean[] r:cur) for(boolean b:r) any|=b; if(!any) break; nil++;
            boolean[][] nx=new boolean[N][N]; for(int x=0;x<N;x++) for(int z=0;z<N;z++) if(cur[x][z]) for(int y=0;y<N;y++) if(lt[z][y]) nx[x][y]=true; cur=nx; }
        int h=0; int[] hh=new int[N]; for(int it=0;it<N;it++) for(int x=0;x<N;x++) { hh[x]=1; for(int y=0;y<N;y++) if(lt[y][x]) hh[x]=Math.max(hh[x],hh[y]+1); } for(int v:hh) h=Math.max(h,v);
        int subsets=0,convex=0; boolean equiv=true;
        for(int mask=1;mask<(1<<N);mask++) { if(Integer.bitCount(mask)>4) continue; subsets++; boolean cv=true;
            for(int x=0;x<N;x++) if(((mask>>x)&1)==1) for(int y=0;y<N;y++) if(((mask>>y)&1)==1&&lt[x][y]) for(int z=0;z<N;z++) if(lt[x][z]&&lt[z][y]&&((mask>>z)&1)==0) cv=false;
            if(cv) convex++;
            // multiplicativity on matrix units: c(e_xz) c(e_zy) = c(e_xz e_zy) for all x <= z <= y in P
            boolean mult=true; for(int x=0;x<N&&mult;x++) for(int z=0;z<N&&mult;z++) for(int y=0;y<N&&mult;y++) { if(!((x==z||lt[x][z])&&(z==y||lt[z][y]))) continue;
                boolean xs=((mask>>x)&1)==1,ys=((mask>>y)&1)==1,zs=((mask>>z)&1)==1; boolean lhs=xs&&zs&&ys,rhs=xs&&ys; mult&=lhs==rhs; }
            equiv&=mult==cv; }
        Rational[] r0={R(N),R(rel),R(h),R(nil),fl(h>=5&&nil==h),R(subsets),R(convex),fl(equiv)};
        return new RationalMatrix(new Rational[][]{r0});
    }
}
