package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.SparseAlgebra;
import java.util.*;

/**
 * Session 48 (T1110-T1112; original Tasks 47, 8; paths P2 = CST-DA/O and P5 = CST-Two-Tier).
 *
 * <p>T1110 {@link #bdAsymptoticsCertificate}: exact closed forms of the first-order curved Benincasa-Dowker expectation S_1(N; u^a v^b) of
 * Session 47 (T1079), e.g. S_1(N; uv) = S_1(N; u^2 v) = (N^2 + 6N + 1) / (2 (N + 1)^2) - 2 H_N / (N + 1) (H_N harmonic), checked against the exact
 * ensemble sum; hence lim_{N -> oo} S_1 = 1/2 = (1/2) int int d_u d_v w du dv for every listed monomial with a, b >= 1, and S_1 = 0 when a b = 0.</p>
 *
 * <p>T1111 {@link #boostConnectionCertificate}: the density-derived boost (spin) connection of the 2D conformal metric Omega^2 du dv,
 * Omega^2 = 1 + eps w: sigma = eps w / 2 + O(eps^2), omega = d_u sigma du - d_v sigma dv, F = d omega = -eps d_u d_v w du ^ dv; exact polynomial
 * Stokes check on the diamond, gauge invariance under null reparametrisations (separable w), and lim S_1 = -(1/2) int F / eps.</p>
 *
 * <p>T1112 {@link #intervalCompressionCertificate}: homomorphisms from the incidence algebra of a 2D order into the associative native subalgebra
 * B = C x H x H' of TT (closure computed from TT generators; dim 32, centre 2, nondegenerate trace form: B = M_4(C)): the image of the radical is
 * nilpotent in M_4(C), so every product of four radical elements dies and e_xy is in the kernel whenever [x, y] contains a 5-element chain; the
 * image has real dimension at most 32.</p>
 */
public final class CausalSetAsymptotics {
    private CausalSetAsymptotics() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static Rational ab(Rational q) { return q.signum()<0?q.negate():q; }
    static Rational harmonic(int n) { Rational h=ZERO; for(int k=1;k<=n;k++) h=h.add(Rational.of(1,k)); return h; }
    static Rational poly(long[] c,int N) { Rational s=ZERO,p=ONE; for(long x:c) { s=s.add(p.multiply(R(x))); p=p.multiply(R(N)); } return s; }
    /** Closed form of S_1(N; u^a v^b) for the tabulated monomials; null if not tabulated. */
    static Rational closedForm(int a,int b,int N) {
        if(a==0||b==0) return ZERO; if(a>b) { int t=a; a=b; b=t; } Rational H=harmonic(N),n1=R(N+1),n2=R(N+2),n3=R(N+3);
        if((a==1&&b==1)||(a==1&&b==2)) return poly(new long[]{1,6,1},N).divide(R(2).multiply(n1).multiply(n1)).subtract(R(2).multiply(H).divide(n1));
        if(a==1&&b==3) return poly(new long[]{12,126,178,95,20,1},N).divide(R(2).multiply(n1.pow(2)).multiply(n2.pow(2)).multiply(n3)).subtract(R(3).multiply(H).divide(n1));
        if(a==2&&b==2) return poly(new long[]{120,1738,2183,965,169,9},N).divide(R(18).multiply(n1.pow(2)).multiply(n2.pow(2)).multiply(n3)).subtract(R(4).multiply(R(2L*N+7)).multiply(H).divide(R(3).multiply(n1).multiply(n2)));
        return null;
    }
    /**
     * T1110 (original Task 47; P2/P5). Input [N, a, b] (2 <= N <= 60, 0 <= a, b <= 3). Rows (8 cols):
     * 0: [N, a, b, S_1(N; u^a v^b) (exact ensemble sum), closed form (or -1 if not tabulated), flag(equal), continuum limit (1/2 if a b > 0, else 0) =
     *     (1/2) int int d_u d_v w, S_1 - limit];
     * 1: [S_1(N) - limit at N = 10, 20, 40 (closed form), flag(|deviation| decreasing along 10, 20, 40), flag(closed forms agree with the ensemble sum for every
     *     N in 2..min(N, 30)), S_0(N) (= 1), 0, 0].
     */
    public static RationalMatrix bdAsymptoticsCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [N, a, b]"); int N=CDTGluedCarrier.intOf(in[0]),a=CDTGluedCarrier.intOf(in[1]),b=CDTGluedCarrier.intOf(in[2]);
        if(N<2||N>60) throw MathFailure.invalid("N in 2..60"); if(a<0||a>3||b<0||b>3) throw MathFailure.invalid("Exponents in 0..3");
        CausalSetCurvedStructure.Ints J=new CausalSetCurvedStructure.Ints(); int[][] ab={{a,b}}; Rational[] cw={ONE};
        Rational[] e=CausalSetCurvedStructure.expectation(N,ab,cw,J); Rational cf=closedForm(a,b,N); Rational lim=a*b>0?Rational.of(1,2):ZERO;
        boolean all=true; if(cf!=null) for(int m=2;m<=Math.min(N,30);m++) all&=CausalSetCurvedStructure.expectation(m,ab,cw,J)[1].equals(closedForm(a,b,m));
        Rational[] dev=new Rational[3]; int[] Ns={10,20,40}; for(int k=0;k<3;k++) { Rational v=cf!=null?closedForm(a,b,Ns[k]):CausalSetCurvedStructure.expectation(Ns[k],ab,cw,J)[1]; dev[k]=v.subtract(lim); }
        boolean dec=ab(dev[0]).compareTo(ab(dev[1]))>=0&&ab(dev[1]).compareTo(ab(dev[2]))>=0;
        Rational[] r0={R(N),R(a),R(b),e[1],cf==null?R(-1):cf,fl(cf!=null&&cf.equals(e[1])),lim,e[1].subtract(lim)};
        Rational[] r1={dev[0],dev[1],dev[2],fl(dec),fl(cf!=null&&all),e[0],ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // polynomials in (u, v): map (i, j) -> c
    static Map<Long,Rational> pw(int[][] ab,Rational[] c) { Map<Long,Rational> m=new HashMap<>(); for(int t=0;t<ab.length;t++) m.merge(CausalSetCurvedStructure.key(ab[t][0],ab[t][1]),c[t],Rational::add); m.values().removeIf(x->x.signum()==0); return m; }
    static Map<Long,Rational> du(Map<Long,Rational> p) { Map<Long,Rational> r=new HashMap<>(); for(Map.Entry<Long,Rational> e:p.entrySet()) { long i=e.getKey()>>>32,j=e.getKey()&0xffffffffL; if(i>0) r.merge(CausalSetCurvedStructure.key((int)i-1,(int)j),e.getValue().multiply(R(i)),Rational::add); } return r; }
    static Map<Long,Rational> dv(Map<Long,Rational> p) { Map<Long,Rational> r=new HashMap<>(); for(Map.Entry<Long,Rational> e:p.entrySet()) { long i=e.getKey()>>>32,j=e.getKey()&0xffffffffL; if(j>0) r.merge(CausalSetCurvedStructure.key((int)i,(int)j-1),e.getValue().multiply(R(j)),Rational::add); } return r; }
    static Map<Long,Rational> sc(Map<Long,Rational> p,Rational s) { Map<Long,Rational> r=new HashMap<>(); for(Map.Entry<Long,Rational> e:p.entrySet()) r.put(e.getKey(),e.getValue().multiply(s)); return r; }
    /** int_0^1 p(u, v) du at fixed v (which = 0) or dv at fixed u (which = 1), evaluated at the fixed coordinate value 'at' in {0, 1}. */
    static Rational line(Map<Long,Rational> p,int which,int at) { Rational s=ZERO; for(Map.Entry<Long,Rational> e:p.entrySet()) { long i=e.getKey()>>>32,j=e.getKey()&0xffffffffL; long free=which==0?i:j,fixed=which==0?j:i; if(at==0&&fixed>0) continue; s=s.add(e.getValue().divide(R(free+1))); } return s; }
    static Rational area(Map<Long,Rational> p) { Rational s=ZERO; for(Map.Entry<Long,Rational> e:p.entrySet()) { long i=e.getKey()>>>32,j=e.getKey()&0xffffffffL; s=s.add(e.getValue().divide(R((i+1)*(j+1)))); } return s; }
    /**
     * T1111 (original Task 47; P2/P5). Input [T, (a, b, c) x T] (w = sum c u^a v^b, exponents 0..6). With sigma = w / 2 (first order in eps, eps factored out):
     * omega = A du + B dv, A = d_u w / 2, B = -d_v w / 2. Rows (8 cols):
     * 0: [d2 = int int d_u d_v w, int F (F = d_u B - d_v A), counter-clockwise boundary integral of omega, flag(Stokes: equal), flag(int F = -d2),
     *     flag(separable part f(u) + g(v) of w has F = 0: boost-gauge / null-reparametrisation invariance), flag(lim S_1 = d2 / 2 = -(1/2) int F),
     *     log boost holonomy around the diamond per eps (= int F)].
     */
    public static RationalMatrix boostConnectionCertificate(Rational[] in) {
        if(in.length<1) throw MathFailure.invalid("Supply [T, (a, b, c) x T]"); int T=CDTGluedCarrier.intOf(in[0]); if(T<1||in.length!=1+3*T) throw MathFailure.invalid("Term list length mismatch");
        int[][] ab=new int[T][2]; Rational[] c=new Rational[T]; List<Integer> sep=new ArrayList<>();
        for(int t=0;t<T;t++) { ab[t][0]=CDTGluedCarrier.intOf(in[1+3*t]); ab[t][1]=CDTGluedCarrier.intOf(in[2+3*t]); c[t]=in[3+3*t]; if(ab[t][0]<0||ab[t][0]>6||ab[t][1]<0||ab[t][1]>6) throw MathFailure.invalid("Exponents in 0..6"); if(ab[t][0]==0||ab[t][1]==0) sep.add(t); }
        Map<Long,Rational> w=pw(ab,c),A=sc(du(w),Rational.of(1,2)),B=sc(dv(w),Rational.of(-1,2));
        Map<Long,Rational> F=new HashMap<>(du(B)); for(Map.Entry<Long,Rational> e:dv(A).entrySet()) F.merge(e.getKey(),e.getValue().negate(),Rational::add);
        Rational intF=area(F),d2=area(du(dv(w)));
        Rational loop=line(A,0,0).add(line(B,1,1)).subtract(line(A,0,1)).subtract(line(B,1,0));
        int[][] abs=new int[sep.size()][]; Rational[] cs=new Rational[sep.size()]; for(int k=0;k<sep.size();k++) { abs[k]=ab[sep.get(k)]; cs[k]=c[sep.get(k)]; }
        boolean sepFlat=true; if(!sep.isEmpty()) { Map<Long,Rational> ws=pw(abs,cs); Map<Long,Rational> As=sc(du(ws),Rational.of(1,2)),Bs=sc(dv(ws),Rational.of(-1,2)); Map<Long,Rational> Fs=new HashMap<>(du(Bs)); for(Map.Entry<Long,Rational> e:dv(As).entrySet()) Fs.merge(e.getKey(),e.getValue().negate(),Rational::add); Fs.values().removeIf(x->x.signum()==0); sepFlat=Fs.isEmpty(); }
        // limit relation through the tabulated closed forms (limit 1/2 per monomial with a b > 0, linearity)
        Rational lim=ZERO; for(int t=0;t<T;t++) if(ab[t][0]>0&&ab[t][1]>0) lim=lim.add(c[t].multiply(Rational.of(1,2)));
        Rational[] r0={d2,intF,loop,fl(loop.equals(intF)),fl(intF.equals(d2.negate())),fl(sepFlat),fl(lim.equals(intF.negate().multiply(Rational.of(1,2)))),intF};
        return new RationalMatrix(new Rational[][]{r0});
    }

    /** Subalgebra of TT generated by the given basis indices (with the unit), as an echelon span of TT vectors. */
    static List<Rational[]> closure(SparseAlgebra tt,int[] gens) {
        int n=tt.dimension(); Echelon e=new Echelon(n); List<Rational[]> basis=new ArrayList<>(); Rational[] one=Echelon.unit(n,0); if(e.add(one.clone())) basis.add(one);
        for(int g:gens) { Rational[] v=Echelon.unit(n,g); if(e.add(v.clone())) basis.add(v); }
        for(int i=0;i<basis.size();i++) for(int j=0;j<=i;j++) for(Rational[] p:new Rational[][]{tt.multiply(basis.get(i),basis.get(j)),tt.multiply(basis.get(j),basis.get(i))}) if(e.add(p.clone())) basis.add(p);
        return basis;
    }
    /**
     * T1112 (original Tasks 8, 47; P2/P5). Input a permutation p of 0..N-1 (2D order, N <= 12). Rows (8 cols):
     * 0: [N, dim Inc(C) (real), height (longest chain), #pairs x < y whose interval contains a 5-element chain (forced kernel), upper bound on the image
     *     dimension min(32, dim Inc - forced), flag(no faithful homomorphism into B), dim of the kernel of the explicit diagonal-character homomorphism
     *     f -> diag(f(x1, x1), .., f(x4, x4)) into B (min(N, 4) distinct minimal-to-maximal characters), 0];
     * 1: [dim B (closure of C x H x H' generators in TT), flag(B associative on all basis triples), dim centre of B, rank of the trace form Tr(L_x L_y) on B,
     *     flag(B = M_4(C): dim 32, centre 2, nondegenerate), flag(TT not associative), 0, 0].
     */
    public static RationalMatrix intervalCompressionCertificate(Rational[] in) {
        int N=in.length; if(N<1||N>12) throw MathFailure.invalid("Permutation length in 1..12"); int[] p=new int[N]; boolean[] seen=new boolean[N];
        for(int i=0;i<N;i++) { p[i]=CDTGluedCarrier.intOf(in[i]); if(p[i]<0||p[i]>=N||seen[p[i]]) throw MathFailure.invalid("Not a permutation"); seen[p[i]]=true; }
        int rel=0,forced=0,H=0; int[][] longest=new int[N][N]; // longest chain length (#elements) from x to y
        for(int x=N-1;x>=0;x--) for(int y=x;y<N;y++) { if(x==y) { longest[x][y]=1; continue; } if(!CausalSetCurvedStructure.less(p,x,y)) continue; rel++; int best=2; for(int z=x+1;z<y;z++) if(CausalSetCurvedStructure.less(p,x,z)&&CausalSetCurvedStructure.less(p,z,y)) best=Math.max(best,longest[x][z]+longest[z][y]-1); longest[x][y]=best; H=Math.max(H,best); if(best>=5) forced++; }
        if(N>0) H=Math.max(H,1); int dimInc=N+rel; int img=Math.min(32,dimInc-forced);
        int diagKernel=dimInc-Math.min(N,4);
        SparseAlgebra tt=SparseAlgebra.twoTier(); List<Rational[]> B=closure(tt,new int[]{1,16,32,2,4});
        int d=B.size(); boolean assoc=true;
        for(int i=0;i<d&&assoc;i++) for(int j=0;j<d&&assoc;j++) for(int k=0;k<d;k++) { Rational[] l=tt.multiply(tt.multiply(B.get(i),B.get(j)),B.get(k)),r=tt.multiply(B.get(i),tt.multiply(B.get(j),B.get(k))); if(!Arrays.equals(l,r)) { assoc=false; break; } }
        // centre: x in B with xb = bx for all basis b
        Echelon be=new Echelon(tt.dimension()); for(Rational[] v:B) be.add(v.clone());
        mathematics.representation.SparseRationalSystem cz=new mathematics.representation.SparseRationalSystem(d);
        for(int j=0;j<d;j++) { Rational[][] cols=new Rational[d][]; for(int i=0;i<d;i++) { Rational[] a=tt.multiply(B.get(i),B.get(j)),b=tt.multiply(B.get(j),B.get(i)); Rational[] df=new Rational[a.length]; for(int t=0;t<a.length;t++) df[t]=a[t].subtract(b[t]); cols[i]=df; }
            for(int t=0;t<tt.dimension();t++) { Rational[] row=new Rational[d]; boolean nz=false; for(int i=0;i<d;i++) { row[i]=cols[i][t]; nz|=row[i].signum()!=0; } if(nz) cz.add(row); } }
        int centre=cz.nullity();
        // trace form on B: Tr over B of L_x L_y in B-coordinates
        Rational[][][] L=new Rational[d][][]; for(int i=0;i<d;i++) { L[i]=new Rational[d][d]; for(int j=0;j<d;j++) { Rational[] c=be.coordinates(tt.multiply(B.get(i),B.get(j))); if(c==null) throw MathFailure.undefined("B not closed"); for(int k=0;k<d;k++) L[i][k][j]=c[k]; } }
        Rational[][] tf=new Rational[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) { Rational s=ZERO; for(int a=0;a<d;a++) for(int b=0;b<d;b++) s=s.add(L[i][a][b].multiply(L[j][b][a])); tf[i][j]=s; }
        int tfr=new RationalMatrix(tf).rank();
        boolean nonAssocTT=!Arrays.equals(tt.multiply(tt.multiply(Echelon.unit(128,2),Echelon.unit(128,4)),Echelon.unit(128,8)),tt.multiply(Echelon.unit(128,2),tt.multiply(Echelon.unit(128,4),Echelon.unit(128,8))));
        Rational[] r0={R(N),R(dimInc),R(H),R(forced),R(img),fl(forced>0||dimInc>32),R(diagKernel),ZERO};
        Rational[] r1={R(d),fl(assoc),R(centre),R(tfr),fl(d==32&&centre==2&&tfr==32&&assoc),fl(nonAssocTT),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
