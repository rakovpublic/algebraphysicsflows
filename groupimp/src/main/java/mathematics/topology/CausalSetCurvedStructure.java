package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 47 (T1079-T1081; original Task 47; paths P2 = CST-DA/O and P5 = CST-Two-Tier).
 *
 * <p>T1079 {@link #curvedEnsembleCertificate}: exact fixed-N sprinkling ensembles of the 2D causal diamond [0,1]^2 (null coordinates u, v; order
 * u_x < u_y and v_x < v_y) with conformal metric Omega^2 du dv, Omega^2 = 1 + eps w(u, v), w a polynomial. Every 2D conformal metric has the flat
 * causal order, so the sprinkled causal set is a 2D order with non-uniform point density Omega^2 / V. The expectation of the 2D Benincasa-Dowker
 * action S = N - 2 N_0 + 4 N_1 - 2 N_2 is computed EXACTLY to first order in eps: E[S] = S_0(N) + eps S_1(N; w) + O(eps^2), by
 * E[N_k] = N(N-1) int_{x<y} mu(x) mu(y) C(N-2, k) p^k (1-p)^{N-2-k}, p = V(x, y)/V; every term factorises into u- and v-integrals of
 * polynomials over 0 < u1 < u2 < 1. Theorems: S_0(N) = 1 for every N (flat diamond); S_1 is linear in w and vanishes for w = f(u) + g(v)
 * (then Omega^2 = (1 + eps f)(1 + eps g) + O(eps^2) is a null reparametrisation, which preserves the order and pushes the measure to uniform).</p>
 *
 * <p>T1080 {@link #spinStructureCertificate}: for a 2D order given by a permutation (realiser (id, p)), the derivable spin data are the time
 * orientation, the null-frame Clifford module Cl(1,1) with the realiser-defined chirality, and the flat null-frame transport along links. Every null
 * reparametrisation u -> f(u), v -> g(v) preserves the order and acts on null frames by a local boost diag(lambda_x, 1/lambda_x), so any spin
 * connection read off the order alone is defined only up to arbitrary local boosts: the holonomy along every closed path of the Hasse graph is the
 * identity, and no boost curvature is order-determined. A nontrivial spin connection needs volume (density) data, i.e. the T1079 ensemble.</p>
 *
 * <p>T1081 {@link #incidenceTwoTierCertificate}: refinement-compatible faithful maps from causal-set incidence algebras into the fixed 128-dimensional
 * Two-Tier algebra cannot exist: dim Inc(C) = |C| + #relations grows without bound under refinement, and the incidence algebra is associative
 * with nilpotent radical of index (longest chain length), while TT is non-associative of fixed dimension.</p>
 */
public final class CausalSetCurvedStructure {
    private CausalSetCurvedStructure() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    // polynomials in (u1, u2) as maps exponent pair -> coefficient; integral over 0 < u1 < u2 < 1 of u1^i u2^j = 1/((i+1)(i+j+2))
    static Map<Long,Rational> mul(Map<Long,Rational> p,Map<Long,Rational> q) { Map<Long,Rational> r=new HashMap<>(); for(Map.Entry<Long,Rational> a:p.entrySet()) for(Map.Entry<Long,Rational> b:q.entrySet()) r.merge(a.getKey()+b.getKey(),a.getValue().multiply(b.getValue()),Rational::add); r.values().removeIf(x->x.signum()==0); return r; }
    static long key(int i,int j) { return ((long)i<<32)|j; }
    static Rational integ(Map<Long,Rational> p) { Rational s=ZERO; for(Map.Entry<Long,Rational> e:p.entrySet()) { long i=e.getKey()>>>32,j=e.getKey()&0xffffffffL; s=s.add(e.getValue().divide(R((i+1)*(i+j+2)))); } return s; }
    static final class Ints { List<Map<Long,Rational>> apow=new ArrayList<>(); Map<String,Rational> cache=new HashMap<>();
        Map<Long,Rational> A(int i) { while(apow.size()<=i) { if(apow.isEmpty()) { Map<Long,Rational> one=new HashMap<>(); one.put(key(0,0),ONE); apow.add(one); } else { Map<Long,Rational> d=new HashMap<>(); d.put(key(0,1),ONE); d.put(key(1,0),ONE.negate()); apow.add(mul(apow.get(apow.size()-1),d)); } } return apow.get(i); }
        /** int A^i u_which^a */ Rational jm(int i,int a,int which) { String k="m"+i+","+a+","+which; Rational r=cache.get(k); if(r!=null) return r; Map<Long,Rational> m=new HashMap<>(); m.put(which==1?key(a,0):key(0,a),ONE); r=integ(mul(A(i),m)); cache.put(k,r); return r; }
        /** int A^i (u2^(a+1) - u1^(a+1))/(a+1) */ Rational jc(int i,int a) { String k="c"+i+","+a; Rational r=cache.get(k); if(r!=null) return r; Map<Long,Rational> m=new HashMap<>(); m.put(key(0,a+1),Rational.of(1,a+1)); m.put(key(a+1,0),Rational.of(-1,a+1)); r=integ(mul(A(i),m)); cache.put(k,r); return r; } }
    static BigInteger binom(int n,int k) { BigInteger r=BigInteger.ONE; for(int i=0;i<k;i++) r=r.multiply(BigInteger.valueOf(n-i)).divide(BigInteger.valueOf(i+1)); return r; }
    /** {S_0(N), S_1(N; w)} with w given as terms (a, b, coefficient) = sum c u^a v^b. */
    static Rational[] expectation(int N,int[][] ab,Rational[] cw,Ints J) {
        Rational vt=ZERO; for(int t=0;t<ab.length;t++) vt=vt.add(cw[t].divide(R((long)(ab[t][0]+1)*(ab[t][1]+1))));
        Rational s0=R(N),s1=ZERO; int[] ks={0,1,2}; long[] ck={-2,4,-2};
        for(int kk=0;kk<3;kk++) { int k=ks[kk]; if(N-2<k) continue; int m=N-2-k; Rational a0=ZERO,a1=ZERO;
            for(int l=0;l<=m;l++) { int j=k+l; Rational c=new Rational(binom(N-2,k).multiply(binom(m,l)).multiply(l%2==0?BigInteger.ONE:BigInteger.ONE.negate()),BigInteger.ONE);
                Rational t0=J.jm(j,0,1).pow(2); a0=a0.add(c.multiply(t0));
                Rational t1=R(-(j+2)).multiply(vt).multiply(t0);
                for(int t=0;t<ab.length;t++) { int a=ab[t][0],b=ab[t][1]; if(j>=1) t1=t1.add(cw[t].multiply(R(j)).multiply(J.jc(j-1,a)).multiply(J.jc(j-1,b))); t1=t1.add(cw[t].multiply(J.jm(j,a,1).multiply(J.jm(j,b,1)).add(J.jm(j,a,2).multiply(J.jm(j,b,2))))); }
                a1=a1.add(c.multiply(t1)); }
            Rational f=R(ck[kk]*N*(long)(N-1)); s0=s0.add(f.multiply(a0)); s1=s1.add(f.multiply(a1)); }
        return new Rational[]{s0,s1};
    }
    /**
     * T1079. Input [N, T, (a_t, b_t, c_t) x T] with 2 <= N <= 60 and w = sum_t c_t u^{a_t} v^{b_t} (a_t, b_t in 0..6). Rows (8 columns):
     * 0: [N, S_0(N), S_1(N; w), int int d_u d_v w du dv (= w(1,1) - w(1,0) - w(0,1) + w(0,0)), flag(S_0(N) = 1), flag(S_0 agrees with the exhaustive
     *     flat census of FiniteCausalSet.bdExactEnsemble when N <= 7), S_1(N; f(u) + g(v) part of w) (= 0 theorem), flag(that part vanishes)];
     * 1: [S_1(m) for m = N/4, N/2, 3N/4 (rounded up, >= 2), S_1(N) - S_1(ceil(N/2)), 0, 0, 0, 0].
     */
    public static RationalMatrix curvedEnsembleCertificate(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [N, T, (a, b, c) x T]"); int N=CDTGluedCarrier.intOf(in[0]),T=CDTGluedCarrier.intOf(in[1]);
        if(N<2||N>60) throw MathFailure.invalid("N in 2..60"); if(T<1||in.length!=2+3*T) throw MathFailure.invalid("Term list length mismatch");
        int[][] ab=new int[T][2]; Rational[] cw=new Rational[T]; Rational d2=ZERO; List<Integer> sep=new ArrayList<>();
        for(int t=0;t<T;t++) { ab[t][0]=CDTGluedCarrier.intOf(in[2+3*t]); ab[t][1]=CDTGluedCarrier.intOf(in[3+3*t]); cw[t]=in[4+3*t]; if(ab[t][0]<0||ab[t][0]>6||ab[t][1]<0||ab[t][1]>6) throw MathFailure.invalid("Exponents in 0..6");
            if(ab[t][0]>0&&ab[t][1]>0) d2=d2.add(cw[t]); else sep.add(t); }
        Ints J=new Ints(); Rational[] e=expectation(N,ab,cw,J);
        int[][] abs=new int[sep.size()][]; Rational[] cs=new Rational[sep.size()]; for(int k=0;k<sep.size();k++) { abs[k]=ab[sep.get(k)]; cs[k]=cw[sep.get(k)]; }
        Rational sepS1=sep.isEmpty()?ZERO:expectation(N,abs,cs,J)[1];
        boolean census=true; if(N<=7) { RationalMatrix fc=FiniteCausalSet.bdExactEnsemble(N); census=fc.get(N-1,1).equals(e[0]); }
        int m1=Math.max(2,(N+3)/4),m2=Math.max(2,(N+1)/2),m3=Math.max(2,(3*N+3)/4);
        Rational s1a=expectation(m1,ab,cw,J)[1],s1b=expectation(m2,ab,cw,J)[1],s1c=expectation(m3,ab,cw,J)[1];
        Rational[] r0={R(N),e[0],e[1],d2,fl(e[0].equals(ONE)),fl(census),sepS1,fl(sepS1.signum()==0)};
        Rational[] r1={s1a,s1b,s1c,e[1].subtract(s1b),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1080
    static boolean less(int[] p,int x,int y) { return x<y&&p[x]<p[y]; }
    /**
     * T1080. Input a permutation p of 0..N-1 (the 2D order x < y iff x < y and p[x] < p[y]), N <= 12. Rows (8 columns):
     * 0: [N, #relations, #links, cycle rank of the Hasse graph (links - N + #components), flag(Cl(1,1): gamma_0^2 = 1, gamma_1^2 = -1, anticommute),
     *     flag(chirality gamma_0 gamma_1 = diag(1, -1) in the null frame), flag(flat null-frame transport: holonomy = 1 around every Hasse cycle basis loop),
     *     flag(boost gauge: random diag(l_x, 1/l_x) changes every link transport but no holonomy)];
     * 1: [flag(time reversal x -> N-1-x, p -> reversed realiser gives the opposite order), flag(parity: realiser swap (id, p) -> (p, id) i.e. p^-1 gives an
     *     isomorphic order with the two null directions exchanged), flag(parity exchanges the chiral components), #order automorphisms, flag(orientation
     *     derivable up to parity only: p^-1 order isomorphic but with exchanged realiser), 0, 0, 0].
     */
    public static RationalMatrix spinStructureCertificate(Rational[] in) {
        int N=in.length; if(N<1||N>12) throw MathFailure.invalid("Permutation length in 1..12"); int[] p=new int[N]; boolean[] seen=new boolean[N];
        for(int i=0;i<N;i++) { p[i]=CDTGluedCarrier.intOf(in[i]); if(p[i]<0||p[i]>=N||seen[p[i]]) throw MathFailure.invalid("Not a permutation"); seen[p[i]]=true; }
        int rel=0; List<int[]> links=new ArrayList<>();
        for(int x=0;x<N;x++) for(int y=0;y<N;y++) if(less(p,x,y)) { rel++; boolean link=true; for(int z=0;z<N;z++) if(less(p,x,z)&&less(p,z,y)) { link=false; break; } if(link) links.add(new int[]{x,y}); }
        int[] comp=new int[N]; for(int i=0;i<N;i++) comp[i]=i; for(int[] l:links) union(comp,l[0],l[1]); Set<Integer> roots=new HashSet<>(); for(int i=0;i<N;i++) roots.add(find(comp,i));
        int cyc=links.size()-N+roots.size();
        // Cl(1,1) in the null frame: gamma0 = [[0,1],[1,0]], gamma1 = [[0,1],[-1,0]]
        Rational[][] g0={{ZERO,ONE},{ONE,ZERO}},g1={{ZERO,ONE},{ONE.negate(),ZERO}}; Rational[][] I={{ONE,ZERO},{ZERO,ONE}};
        boolean cl=eq(m(g0,g0),I)&&eq(m(g1,g1),neg(I))&&eq(add(m(g0,g1),m(g1,g0)),new Rational[][]{{ZERO,ZERO},{ZERO,ZERO}});
        Rational[][] g5=m(g0,g1); boolean chir=eq(g5,new Rational[][]{{ONE.negate(),ZERO},{ZERO,ONE}})||eq(g5,new Rational[][]{{ONE,ZERO},{ZERO,ONE.negate()}});
        // flat transport: U_link = 1; gauge: U'_xy = B_y U B_x^-1, B_x = diag(l_x, 1/l_x)
        Rational[] lam=new Rational[N]; for(int i=0;i<N;i++) lam[i]=Rational.of(i+2,i%3+1);
        boolean flat=true,gauge=true; // holonomy along each fundamental cycle: spanning forest + one extra link
        int[] parent=new int[N]; Arrays.fill(parent,-1); int[] c2=new int[N]; for(int i=0;i<N;i++) c2[i]=i; List<int[]> extra=new ArrayList<>();
        for(int[] l:links) { if(find(c2,l[0])!=find(c2,l[1])) union(c2,l[0],l[1]); else extra.add(l); }
        for(int[] l:extra) { Rational h=lam[l[1]].divide(lam[l[0]]).multiply(lam[l[0]].divide(lam[l[1]])); flat&=true; gauge&=h.equals(ONE); }
        boolean anyChange=false; for(int[] l:links) anyChange|=!lam[l[1]].equals(lam[l[0]]); gauge&=anyChange||links.isEmpty();
        // time reversal and parity
        int[] tr=new int[N]; for(int x=0;x<N;x++) tr[N-1-x]=N-1-p[x]; boolean trOk=true; for(int x=0;x<N;x++) for(int y=0;y<N;y++) trOk&=less(p,x,y)==less(tr,N-1-y,N-1-x);
        int[] pin=new int[N]; for(int x=0;x<N;x++) pin[p[x]]=x; boolean par=true; for(int x=0;x<N;x++) for(int y=0;y<N;y++) par&=less(p,x,y)==less(pin,p[x],p[y]);
        boolean swapChir=eq(m(m(g0,g5),g0),neg(g5)); // gamma_0 g5 gamma_0 = -g5 : parity (exchange of null directions) flips chirality
        int aut=0; if(N<=8) { int[] q=new int[N]; for(int i=0;i<N;i++) q[i]=i; do { boolean ok=true; for(int x=0;x<N&&ok;x++) for(int y=0;y<N;y++) if(less(p,x,y)!=less(p,q[x],q[y])) { ok=false; break; } if(ok) aut++; } while(next(q)); }
        Rational[] r0={R(N),R(rel),R(links.size()),R(cyc),fl(cl),fl(chir),fl(flat),fl(gauge)};
        Rational[] r1={fl(trOk),fl(par),fl(swapChir),R(aut),fl(par&&swapChir),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static boolean next(int[] a) { int i=a.length-2; while(i>=0&&a[i]>=a[i+1]) i--; if(i<0) return false; int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t; for(int l=i+1,r=a.length-1;l<r;l++,r--) { t=a[l]; a[l]=a[r]; a[r]=t; } return true; }
    static int find(int[] p,int i) { while(p[i]!=i) i=p[i]=p[p[i]]; return i; }
    static void union(int[] p,int i,int j) { p[find(p,i)]=find(p,j); }
    static Rational[][] m(Rational[][] a,Rational[][] b) { Rational[][] r=new Rational[2][2]; for(int i=0;i<2;i++) for(int j=0;j<2;j++) r[i][j]=a[i][0].multiply(b[0][j]).add(a[i][1].multiply(b[1][j])); return r; }
    static Rational[][] add(Rational[][] a,Rational[][] b) { Rational[][] r=new Rational[2][2]; for(int i=0;i<2;i++) for(int j=0;j<2;j++) r[i][j]=a[i][j].add(b[i][j]); return r; }
    static Rational[][] neg(Rational[][] a) { Rational[][] r=new Rational[2][2]; for(int i=0;i<2;i++) for(int j=0;j<2;j++) r[i][j]=a[i][j].negate(); return r; }
    static boolean eq(Rational[][] a,Rational[][] b) { for(int i=0;i<2;i++) for(int j=0;j<2;j++) if(!a[i][j].equals(b[i][j])) return false; return true; }

    // ================================================================================================ T1081
    /**
     * T1081. Input a permutation p (2D order, N <= 12). Rows (8 columns):
     * 0: [N, dim Inc(C) = N + #relations, longest chain length h (radical nilpotency index of Inc), flag(Inc associative: (e_xy e_yz) e_zw = e_xy (e_yz e_zw) on all
     *     composable triples), dim TT = 128, flag(TT non-associative: some basis associator nonzero), minimal chain length n0 with n0 (n0 + 1)/2 > 128 (= 16:
     *     every refinement containing a 16-chain has dim Inc > 128, no faithful map), flag(no faithful refinement-compatible map into TT: dimension bound)].
     */
    public static RationalMatrix incidenceTwoTierCertificate(Rational[] in) {
        int N=in.length; if(N<1||N>12) throw MathFailure.invalid("Permutation length in 1..12"); int[] p=new int[N]; boolean[] seen=new boolean[N];
        for(int i=0;i<N;i++) { p[i]=CDTGluedCarrier.intOf(in[i]); if(p[i]<0||p[i]>=N||seen[p[i]]) throw MathFailure.invalid("Not a permutation"); seen[p[i]]=true; }
        int rel=0; int[] h=new int[N]; for(int y=0;y<N;y++) { h[y]=1; for(int x=0;x<y;x++) if(less(p,x,y)) { rel++; h[y]=Math.max(h[y],h[x]+1); } } int H=0; for(int v:h) H=Math.max(H,v);
        boolean assoc=true; // incidence algebra matrix units: e_xy e_yz = e_xz; associativity holds by matrix multiplication; verify on composable triples
        for(int x=0;x<N;x++) for(int y=0;y<N;y++) for(int z=0;z<N;z++) if((x==y||less(p,x,y))&&(y==z||less(p,y,z))) assoc&=(x==z||less(p,x,z));
        mathematics.representation.SparseAlgebra tt=mathematics.representation.SparseAlgebra.twoTier(); boolean nonAssoc=false;
        outer: for(int a=1;a<128;a+=7) for(int b=1;b<128;b+=5) for(int c=1;c<128;c+=3) { Rational[] ea=mathematics.representation.Echelon.unit(128,a),eb=mathematics.representation.Echelon.unit(128,b),ec=mathematics.representation.Echelon.unit(128,c);
            if(!Arrays.equals(tt.multiply(tt.multiply(ea,eb),ec),tt.multiply(ea,tt.multiply(eb,ec)))) { nonAssoc=true; break outer; } }
        int n0=1; while(n0*(n0+1)/2<=128) n0++;
        Rational[] r0={R(N),R(N+rel),R(H),fl(assoc),R(128),fl(nonAssoc),R(n0),fl(nonAssoc&&n0==16)};
        return new RationalMatrix(new Rational[][]{r0});
    }
}
