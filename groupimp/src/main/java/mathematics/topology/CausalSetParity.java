package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 46 (T1053, T1054, T1055; original Tasks 44, 45, 47; path P2 = CST). Discrete P, T and PT on 2D orders C(p) (light-cone coordinates
 * (u, v) = (i, p[i]); x before y iff u_x < u_y and v_x < v_y).
 *
 * <ul>
 * <li>P (x -> -x) swaps u and v and maps C(p) onto C(p^-1) by i -> p[i], an order isomorphism (S43 T979); T ((u, v) -> (-u, -v)) maps C(p) onto
 *     the dual order; PT ((u, v) -> (-v, -u)) maps C(p) onto the dual of C(p^-1).</li>
 * <li>The Pauli-Jordan matrix A = C - C^T (C the causal matrix) has |Pf A| = sqrt det A, an order invariant; its sign is a labelling artefact:
 *     Pf(S A S^T) = sign(S) Pf(A). Labelling by the spatial coordinate x = (u - v)/2 (a non-order datum), the mirror is labelled in reversed order,
 *     so Pf_mirror = (-1)^{n(n-1)/2} Pf: the spatially labelled Pfaffian sign is P-odd exactly for n = 2, 3 (mod 4) and P-even for n = 0, 1 (mod 4).</li>
 * <li>The transpose is an anti-isomorphism of incidence algebras I(C) -> I(C^op) (time reversal acts antilinearly on the order algebra); C is
 *     T-blind exactly when it is self-dual (has an order-reversing bijection).</li>
 * </ul>
 */
public final class CausalSetParity {
    private CausalSetParity() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static int[] check(int[] p,int max) { int n=p.length; if(n<1||n>max) throw MathFailure.invalid("Permutation length must be 1.."+max); boolean[] s=new boolean[n]; for(int x:p) { if(x<0||x>=n||s[x]) throw MathFailure.invalid("Not a permutation of 0..n-1"); s[x]=true; } return p; }
    static boolean[][] order(int[] p) { int n=p.length; boolean[][] c=new boolean[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=i<j&&p[i]<p[j]; return c; }
    static int[] inverse(int[] p) { int[] q=new int[p.length]; for(int i=0;i<p.length;i++) q[p[i]]=i; return q; }
    static int sign(int[] s) { int n=s.length,sg=1; for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(s[i]>s[j]) sg=-sg; return sg; }
    /** Exact Pfaffian of an antisymmetric integer matrix (expansion along the first row, n <= 12). */
    static long pfaffian(long[][] a,int[] idx) { int m=idx.length; if(m==0) return 1; if(m%2==1) return 0; long s=0; int i0=idx[0];
        for(int k=1;k<m;k++) { long v=a[i0][idx[k]]; if(v==0) continue; int[] rest=new int[m-2]; int r=0; for(int t=1;t<m;t++) if(t!=k) rest[r++]=idx[t]; s+=((k%2==1)?1:-1)*v*pfaffian(a,rest); } return s; }
    static long pfLabelled(boolean[][] c,int[] lab) { int n=lab.length; long[][] a=new long[n][n]; for(int x=0;x<n;x++) for(int y=0;y<n;y++) a[lab[x]][lab[y]]=(c[x][y]?1:0)-(c[y][x]?1:0); int[] id=new int[n]; for(int i=0;i<n;i++) id[i]=i; return pfaffian(a,id); }
    /** Labels by ascending spatial coordinate x = u - v (ties by u); lab[element] = position. */
    static int[] spatialLabels(int[] u,int[] v) { int n=u.length; Integer[] e=new Integer[n]; for(int i=0;i<n;i++) e[i]=i; Arrays.sort(e,(a,b)->{ int c=Integer.compare(u[a]-v[a],u[b]-v[b]); return c!=0?c:Integer.compare(u[a],u[b]); }); int[] lab=new int[n]; for(int k=0;k<n;k++) lab[e[k]]=k; return lab; }

    /**
     * T1053 (Task 44): Pfaffian orientation label. Input permutation p (even n <= 12). Row (8 columns): [n, Pf (spatial labelling), Pf of the mirror
     * (its own spatial labelling), flag(Pf_mirror = (-1)^{n(n-1)/2} Pf), flag(the point map i -> p[i] is an order isomorphism C(p) -> C(p^-1)),
     * flag(Pf^2 = det A: |Pf| order-invariant), Pf in the u-labelling, flag(P-odd: Pf_mirror = -Pf != 0)].
     */
    public static RationalMatrix pfaffianLabelCertificate(int[] p) {
        check(p,12); int n=p.length; if(n%2!=0) throw MathFailure.invalid("Pfaffian label needs even n");
        int[] u=new int[n],v=new int[n]; for(int i=0;i<n;i++) { u[i]=i; v[i]=p[i]; }
        boolean[][] c=order(p); long pf=pfLabelled(c,spatialLabels(u,v));
        int[] q=inverse(p); boolean[][] cm=order(q); int[] um=new int[n],vm=new int[n]; for(int i=0;i<n;i++) { um[i]=i; vm[i]=q[i]; }
        long pfm=pfLabelled(cm,spatialLabels(um,vm));
        boolean iso=true; for(int i=0;i<n;i++) for(int j=0;j<n;j++) iso&=c[i][j]==cm[p[i]][p[j]];
        int[] id=new int[n]; for(int i=0;i<n;i++) id[i]=i; long pfu=pfLabelled(c,id);
        Rational[][] am=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) am[i][j]=Rational.of((c[i][j]?1:0)-(c[j][i]?1:0));
        Rational det=new RationalMatrix(am).determinant(); int s=((n*(n-1)/2)%2==0)?1:-1;
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(pf),Rational.of(pfm),fl(pfm==s*pf),fl(iso),fl(det.equals(Rational.of(pf*pf))),Rational.of(pfu),fl(pf!=0&&pfm==-pf)}});
    }

    /**
     * T1054 (Task 45): time reversal on the order algebra. Input permutation p (n <= 8). Row (8 columns): [n, dim I(C) (pairs x <= y), flag(transpose
     * T: I(C) -> I(C^op) is an anti-isomorphism on all basis products), |Aut C|, #order-reversing bijections (anti-automorphisms), flag(self-dual:
     * T-image is the same causal set), flag(Moebius(C^op) = Moebius(C)^T), flag(PT image C(p^-1)^op is isomorphic to C(p))].
     */
    public static RationalMatrix timeReversalCertificate(int[] p) {
        check(p,8); int n=p.length; boolean[][] c=order(p);
        List<int[]> basis=new ArrayList<>(); for(int x=0;x<n;x++) for(int y=0;y<n;y++) if(x==y||c[x][y]) basis.add(new int[]{x,y});
        boolean anti=true; for(int[] e:basis) for(int[] f:basis) { // e_xy e_zw = delta_yz e_xw ; T(e_xy) = e_yx in I(C^op)
            int[] prod=e[1]==f[0]?new int[]{e[0],f[1]}:null; int[] tprod=prod==null?null:new int[]{prod[1],prod[0]};
            int[] te={e[1],e[0]},tf={f[1],f[0]}; int[] rev=tf[1]==te[0]?new int[]{tf[0],te[1]}:null;
            anti&=tprod==null?rev==null:(rev!=null&&rev[0]==tprod[0]&&rev[1]==tprod[1]); }
        int aut=0,antiAut=0; for(int[] s:perms(n)) { boolean a=true,r=true; for(int i=0;i<n&&(a||r);i++) for(int j=0;j<n;j++) { a&=c[i][j]==c[s[i]][s[j]]; r&=c[i][j]==c[s[j]][s[i]]; } if(a) aut++; if(r) antiAut++; }
        RationalMatrix mu=moebius(c),muOp=moebius(transpose(c)); boolean mob=muOp.equals(mu.transpose());
        boolean[][] pt=transpose(order(inverse(p))); boolean ptIso=isomorphic(c,pt);
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(basis.size()),fl(anti),Rational.of(aut),Rational.of(antiAut),fl(antiAut>0),fl(mob),fl(ptIso)}});
    }
    static boolean[][] transpose(boolean[][] c) { int n=c.length; boolean[][] t=new boolean[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) t[i][j]=c[j][i]; return t; }
    static RationalMatrix moebius(boolean[][] c) { int n=c.length; Rational[][] z=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) z[i][j]=(i==j||c[i][j])?Rational.ONE:Rational.ZERO; return new RationalMatrix(z).inverse(); }
    static boolean isomorphic(boolean[][] a,boolean[][] b) { return canonical(a)==canonical(b); }
    static List<int[]> perms(int n) { List<int[]> out=new ArrayList<>(); permute(new int[n],new boolean[n],0,out); return out; }
    static void permute(int[] cur,boolean[] used,int k,List<int[]> out) { if(k==cur.length) { out.add(cur.clone()); return; } for(int i=0;i<cur.length;i++) if(!used[i]) { used[i]=true; cur[k]=i; permute(cur,used,k+1,out); used[i]=false; } }
    static final Map<Integer,List<int[]>> PERMS=new HashMap<>();
    /** Canonical code of a poset (n <= 8): minimum relation bit code over all relabellings. */
    static long canonical(boolean[][] c) { int n=c.length; List<int[]> ps=PERMS.computeIfAbsent(n,CausalSetParity::perms); long best=Long.MAX_VALUE;
        for(int[] s:ps) { long code=0; for(int i=0;i<n;i++) for(int j=0;j<n;j++) code=code*2+(c[s[i]][s[j]]?1:0); if(code<best) best=code; } return best; }

    /**
     * T1055 (Task 47): census of 2D orders. Input nMax (1..6). Rows n = 1..nMax (8 columns): [n, n!, #isomorphism classes of 2D orders,
     * #self-dual classes (T-blind), flag(the dual of every 2D order is 2D: C(p)^op = C(r p r), r the reversal), flag(P maps every class to itself),
     * #classes whose PT image equals the class, #chains/antichain sanity (2: one chain, one antichain)].
     */
    public static RationalMatrix census(int nMax) {
        if(nMax<1||nMax>6) throw MathFailure.invalid("nMax in 1..6"); Rational[][] rows=new Rational[nMax][];
        for(int n=1;n<=nMax;n++) { Map<Long,boolean[][]> classes=new HashMap<>(); boolean dual2D=true,pBlind=true; long fact=1; for(int k=2;k<=n;k++) fact*=k;
            for(int[] p:perms(n)) { boolean[][] c=order(p); long code=canonical(c); classes.putIfAbsent(code,c);
                int[] r=new int[n]; for(int i=0;i<n;i++) r[i]=n-1-p[n-1-i]; // C(p)^op relabelled i -> n-1-i equals C(r)
                boolean[][] op=transpose(c),cr=order(r); boolean eq=true; for(int i=0;i<n;i++) for(int j=0;j<n;j++) eq&=op[n-1-i][n-1-j]==cr[i][j]; dual2D&=eq;
                pBlind&=canonical(order(inverse(p)))==code; }
            int self=0,pt=0,cheq=0; for(Map.Entry<Long,boolean[][]> e:classes.entrySet()) { long d=canonical(transpose(e.getValue())); if(d==e.getKey()) { self++; pt++; } boolean chain=true,anti=true; boolean[][] c=e.getValue(); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { boolean comp=c[i][j]||c[j][i]; chain&=comp; anti&=!comp; } if(chain||anti) cheq++; }
            rows[n-1]=new Rational[]{Rational.of(n),Rational.of(fact),Rational.of(classes.size()),Rational.of(self),fl(dual2D),fl(pBlind),Rational.of(pt),Rational.of(cheq)}; }
        return new RationalMatrix(rows);
    }
}
