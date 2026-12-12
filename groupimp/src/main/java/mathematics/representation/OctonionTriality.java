package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 43 (T971-T974; prompt Tasks 35-38). The triality algebra of the actual rational octonion table and its slot symmetries.
 *
 * <p>tri(O) = {(A,B,C) in so(8)^3 : A(xy) = B(x) y + x C(y)} is solved exactly from SparseAlgebra.octonions(). The 48 slot maps
 * (A,B,C) -> (k^f0 X_p(0) k^f0, k^f1 X_p(1) k^f1, k^f2 X_p(2) k^f2) (p in S3, k = octonion conjugation, f in {0,1}^3) are tested
 * for preserving tri(O); for every p exactly one flag pattern survives, giving an S3 action. For a 3-cycle theta the certificate
 * reports theta^3 = 1, the fixed subalgebra (= Der(O), dim 14), dim ker(theta^2 + theta + 1) (the omega, omega-bar part, real dim 14),
 * the intertwiner sigma on O^3 (sigma theta = theta sigma, sigma^3 = 1, fixed dim 8, non-trivial part 16), and the pairwise
 * inequivalence of the three slot representations (rank of A versus B, C on a rank-2 element), which shows theta is outer.</p>
 *
 * <p>Generation scope: Z_n cyclic shifts of n copies of the diagonal module commute with so(8) for every n, so a cyclic symmetry by
 * itself selects nothing; triality is distinguished because it permutes three pairwise inequivalent 8-dimensional representations by
 * an outer automorphism. Under g2 = tri(O)^theta the module O^3 is O (x) (1 + omega + omega-bar), and with the real structure the two
 * non-trivial eigenspaces form ONE real 16-dimensional summand: triality gives "1 + (complex pair)", not three equivalent
 * generations. The physical generation count is not derived.</p>
 */
public final class OctonionTriality {
    private OctonionTriality() {}
    private static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }

    public static final class Data { public List<RationalMatrix[]> basis=new ArrayList<>(); public Echelon span; public RationalMatrix kappa; public SparseAlgebra o; public int[][] slotMaps; }
    private static Data cached;
    private static Rational[] pack(RationalMatrix[] t) { Rational[] v=new Rational[192]; for(int s=0;s<3;s++) for(int i=0;i<8;i++) for(int j=0;j<8;j++) v[64*s+8*i+j]=t[s].get(i,j); return v; }
    private static RationalMatrix[] unpack(Rational[] v) { RationalMatrix[] t=new RationalMatrix[3]; for(int s=0;s<3;s++) { Rational[][] a=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) a[i][j]=v[64*s+8*i+j]; t[s]=new RationalMatrix(a); } return t; }

    public static synchronized Data data() {
        if(cached!=null) return cached; Data d=new Data(); SparseAlgebra o=SparseAlgebra.octonions(); d.o=o;
        SparseRationalSystem s=new SparseRationalSystem(192);
        for(int sl=0;sl<3;sl++) for(int i=0;i<8;i++) for(int j=i;j<8;j++) { Map<Integer,Rational> e=new HashMap<>(); e.merge(64*sl+8*i+j,Rational.ONE,Rational::add); e.merge(64*sl+8*j+i,Rational.ONE,Rational::add); s.add(e); }
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { Map<Integer,Map<Integer,Rational>> eq=new HashMap<>();
            Rational[] ab=o.dense(a,b); for(int p=0;p<8;p++) if(ab[p].signum()!=0) for(int k=0;k<8;k++) eq.computeIfAbsent(k,z->new HashMap<>()).merge(8*k+p,ab[p],Rational::add);          // A(e_a e_b)_k = sum_p c_ab^p A_kp
            for(int i=0;i<8;i++) { Rational[] ib=o.dense(i,b); for(int k=0;k<8;k++) if(ib[k].signum()!=0) eq.computeIfAbsent(k,z->new HashMap<>()).merge(64+8*i+a,ib[k].negate(),Rational::add); } // - B_ia (e_i e_b)
            for(int i=0;i<8;i++) { Rational[] ai=o.dense(a,i); for(int k=0;k<8;k++) if(ai[k].signum()!=0) eq.computeIfAbsent(k,z->new HashMap<>()).merge(128+8*i+b,ai[k].negate(),Rational::add); } // - C_ib (e_a e_i)
            for(Map<Integer,Rational> r:eq.values()) { r.values().removeIf(q->q.signum()==0); if(!r.isEmpty()) s.add(r); } }
        d.span=new Echelon(192); for(Map<Integer,Rational> z:s.sparseNullspace()) { Rational[] v=SparseAlgebra.toArray(SparseRationalSystem.dense(z,192)); if(d.span.add(v)) d.basis.add(unpack(v)); }
        Rational[][] k=new Rational[8][8]; for(int i=0;i<8;i++) { Arrays.fill(k[i],Rational.ZERO); k[i][i]=i==0?Rational.ONE:Rational.of(-1); } d.kappa=new RationalMatrix(k);
        List<int[]> maps=new ArrayList<>(); int[][] perms={{0,1,2},{0,2,1},{1,0,2},{1,2,0},{2,0,1},{2,1,0}};
        for(int[] p:perms) for(int f=0;f<8;f++) { boolean ok=true; for(RationalMatrix[] t:d.basis) { if(!d.span.contains(pack(apply(d,p,f,t)))) { ok=false; break; } } if(ok) maps.add(new int[]{p[0],p[1],p[2],f}); }
        d.slotMaps=maps.toArray(new int[0][]); cached=d; return d;
    }
    static RationalMatrix[] apply(Data d,int[] p,int f,RationalMatrix[] t) { RationalMatrix[] r=new RationalMatrix[3]; for(int s=0;s<3;s++) { RationalMatrix x=t[p[s]]; r[s]=((f>>s)&1)==1?d.kappa.multiply(x).multiply(d.kappa):x; } return r; }

    /** Matrix of a slot map on tri(O) in the retained basis (columns = images of basis vectors). */
    static RationalMatrix slotMatrix(Data d,int[] m) { int n=d.basis.size(); Rational[][] a=new Rational[n][n];
        for(int j=0;j<n;j++) { Rational[] c=d.span.coordinates(pack(apply(d,new int[]{m[0],m[1],m[2]},m[3],d.basis.get(j)))); if(c==null) throw MathFailure.undefined("Slot map leaves tri(O)"); for(int i=0;i<n;i++) a[i][j]=c[i]; }
        return new RationalMatrix(a); }

    /**
     * Rows (8 columns):
     * 0: [dim tri(O), #surviving slot maps, flag(exactly one flag pattern per permutation), flag(identity map has flags 0), dim Der(O), flag(every derivation D gives (D,D,D) in tri), 0, 0];
     * 1: [theta permutation p0,p1,p2, flags, flag theta^3 = 1, flag theta != 1, dim fixed(theta), dim ker(theta^2+theta+1)];
     * 2: [flag fixed(theta) = {(D,D,D)} = Der(O), dim O^3 = 24, flag sigma theta-intertwiner on O^3, flag sigma^3 = 1, dim fixed(sigma), dim ker(sigma^2+sigma+1), flag(sigma commutes with the g2 action), 0];
     * 3: [rank A, rank B, rank C for the element with A = E_12 - E_21; rank A, rank B, rank C for the element with B = E_12 - E_21; flag(three slot representations pairwise inequivalent), 0];
     * 4: [#3-cycles among surviving maps, #transpositions, n for the Z_n test (n=1..4): for each n the cyclic shift of n diagonal copies commutes with so(8): flags n=1..4, 0, 0].
     */
    public static RationalMatrix certificate() {
        Data d=data(); int n=d.basis.size();
        boolean onePer=true; Map<String,Integer> perPerm=new HashMap<>(); boolean idOk=false;
        for(int[] m:d.slotMaps) { perPerm.merge(m[0]+","+m[1]+","+m[2],1,Integer::sum); if(m[0]==0&&m[1]==1&&m[2]==2&&m[3]==0) idOk=true; }
        for(int v:perPerm.values()) onePer&=v==1; onePer&=perPerm.size()==6;
        List<RationalMatrix> der=d.o.derivations(); boolean derIn=true; for(RationalMatrix x:der) derIn&=d.span.contains(pack(new RationalMatrix[]{x,x,x}));
        int[] th=null; int cycles=0,transp=0; for(int[] m:d.slotMaps) { boolean cyc=(m[0]==1&&m[1]==2&&m[2]==0)||(m[0]==2&&m[1]==0&&m[2]==1); int fixedPts=(m[0]==0?1:0)+(m[1]==1?1:0)+(m[2]==2?1:0); if(cyc) { cycles++; if(th==null||m[0]==1) th=m; } if(fixedPts==1) transp++; }
        if(th==null) throw MathFailure.undefined("No 3-cycle slot map preserves tri(O)");
        RationalMatrix T=slotMatrix(d,th),I=RationalMatrix.identity(n),T2=T.multiply(T),T3=T2.multiply(T);
        int fixed=T.subtract(I).nullspace().size(),omega=T2.add(T).add(I).nullspace().size();
        // fixed subalgebra equals Der(O) lifted diagonally
        Echelon fx=new Echelon(192); for(mathematics.linear.RationalVector v:T.subtract(I).nullspace()) { Rational[] c=SparseAlgebra.toArray(v); Rational[] w=Echelon.zeros(192); for(int j=0;j<n;j++) if(c[j].signum()!=0) w=SparseAlgebra.add(w,SparseAlgebra.scale(pack(d.basis.get(j)),c[j])); fx.add(w); }
        Echelon dd=new Echelon(192); for(RationalMatrix x:der) dd.add(pack(new RationalMatrix[]{x,x,x}));
        boolean fixEqDer=fx.dimension()==dd.dimension(); for(Rational[] v:dd.basis()) fixEqDer&=fx.contains(v);
        // sigma on O^3: (x0,x1,x2) -> slot s receives k^{f_s} x_{p(s)}
        Rational[][] sg=new Rational[24][24]; for(Rational[] r:sg) Arrays.fill(r,Rational.ZERO);
        for(int s=0;s<3;s++) for(int i=0;i<8;i++) sg[8*s+i][8*th[s]+i]=((th[3]>>s)&1)==1?d.kappa.get(i,i):Rational.ONE;
        RationalMatrix S=new RationalMatrix(sg),I24=RationalMatrix.identity(24);
        boolean inter=true; for(RationalMatrix[] t:d.basis) { RationalMatrix[] tt=apply(d,new int[]{th[0],th[1],th[2]},th[3],t); inter&=blockDiag(tt).multiply(S).equals(S.multiply(blockDiag(t))); }
        boolean s3=S.multiply(S).multiply(S).equals(I24); int sFix=S.subtract(I24).nullspace().size(),sOm=S.multiply(S).add(S).add(I24).nullspace().size();
        boolean g2comm=true; for(RationalMatrix x:der) g2comm&=blockDiag(new RationalMatrix[]{x,x,x}).multiply(S).equals(S.multiply(blockDiag(new RationalMatrix[]{x,x,x})));
        int[] r1=ranksForSlot(d,0),r2=ranksForSlot(d,1);
        boolean ineq=r1[0]!=r1[1]&&r1[0]!=r1[2]&&r2[1]!=r2[2];
        Rational[] zn=new Rational[4]; for(int c=1;c<=4;c++) zn[c-1]=fl(cyclicShiftCommutes(d,c));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(n),Rational.of(d.slotMaps.length),fl(onePer),fl(idOk),Rational.of(der.size()),fl(derIn),Rational.ZERO,Rational.ZERO},
            {Rational.of(th[0]),Rational.of(th[1]),Rational.of(th[2]),Rational.of(th[3]),fl(T3.equals(I)),fl(!T.equals(I)),Rational.of(fixed),Rational.of(omega)},
            {fl(fixEqDer),Rational.of(24),fl(inter),fl(s3),Rational.of(sFix),Rational.of(sOm),fl(g2comm),Rational.ZERO},
            {Rational.of(r1[0]),Rational.of(r1[1]),Rational.of(r1[2]),Rational.of(r2[0]),Rational.of(r2[1]),Rational.of(r2[2]),fl(ineq),Rational.ZERO},
            {Rational.of(cycles),Rational.of(transp),zn[0],zn[1],zn[2],zn[3],Rational.ZERO,Rational.ZERO}});
    }
    private static RationalMatrix blockDiag(RationalMatrix[] t) { Rational[][] a=new Rational[24][24]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO); for(int s=0;s<3;s++) for(int i=0;i<8;i++) for(int j=0;j<8;j++) a[8*s+i][8*s+j]=t[s].get(i,j); return new RationalMatrix(a); }
    /** The unique element of tri(O) whose given slot equals E_12 - E_21; returns the ranks of its three slots. */
    private static int[] ranksForSlot(Data d,int slot) {
        int n=d.basis.size(); SparseRationalSystem s=new SparseRationalSystem(n+1);
        for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Map<Integer,Rational> e=new HashMap<>(); for(int b=0;b<n;b++) { Rational x=d.basis.get(b)[slot].get(i,j); if(x.signum()!=0) e.put(b,x); }
            Rational target=(i==1&&j==2)?Rational.ONE:(i==2&&j==1)?Rational.of(-1):Rational.ZERO; if(target.signum()!=0) e.put(n,target.negate()); if(!e.isEmpty()) s.add(e); }
        Rational[] c=null; for(Map<Integer,Rational> z:s.sparseNullspace()) { Rational t=z.getOrDefault(n,Rational.ZERO); if(t.signum()!=0) { c=new Rational[n]; for(int b=0;b<n;b++) c[b]=z.getOrDefault(b,Rational.ZERO).divide(t); break; } }
        if(c==null) throw MathFailure.undefined("Slot projection not surjective");
        int[] r=new int[3]; for(int sl=0;sl<3;sl++) { Rational[][] z=new Rational[8][8]; for(Rational[] q:z) Arrays.fill(q,Rational.ZERO); RationalMatrix x=new RationalMatrix(z); for(int b=0;b<n;b++) if(c[b].signum()!=0) x=x.add(d.basis.get(b)[sl].scale(c[b])); r[sl]=x.rank(); }
        return r;
    }
    /** The cyclic shift of c copies of the diagonal (A,...,A) action commutes with every A in so(8) (slot A of tri(O)). */
    private static boolean cyclicShiftCommutes(Data d,int c) {
        int N=8*c; Rational[][] sh=new Rational[N][N]; for(Rational[] r:sh) Arrays.fill(r,Rational.ZERO); for(int s=0;s<c;s++) for(int i=0;i<8;i++) sh[8*((s+1)%c)+i][8*s+i]=Rational.ONE; RationalMatrix S=new RationalMatrix(sh);
        for(RationalMatrix[] t:d.basis) { Rational[][] a=new Rational[N][N]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO); for(int s=0;s<c;s++) for(int i=0;i<8;i++) for(int j=0;j<8;j++) a[8*s+i][8*s+j]=t[0].get(i,j); RationalMatrix A=new RationalMatrix(a); if(!A.multiply(S).equals(S.multiply(A))) return false; }
        return true;
    }
}
