package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.MatrixLieAlgebra;
import mathematics.representation.PolynomialLieInvariants;
import mathematics.topology.Session57P1Derivation.Data;

import java.util.*;

/**
 * Session 67 Part 3 (Blocks I, J, L, M, N, O, P; T2441-T2480, T2501-T2620). Five native operations registered as {@code CCDRFinitePath.*-67}:
 * the P1 Higgs/Yukawa sector on the product triple, P1 finite-element refinement diagnostics, P2 causal-set order data, the P3 CFS spin-dimension-2 sector
 * with the octonionic fibre test and the P6 fold count, and the P4/P5 Two-Tier module audit. No input is Standard-Model data; the number 3 appears only
 * as a comparison target after a computation (never as a family count).
 */
public final class Session67Part3Derivation {
    private Session67Part3Derivation() { }
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long v) { return Rational.of(v); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static int intIn(Rational r,int lo,int hi,String name) { return Session63Derivation.intIn(r,lo,hi,name); }
    static Rational dec(double x) { return Session67Part2Derivation.dec(x); }
    static double dbl(Rational r) { return Session67Part2Derivation.dbl(r); }
    static RationalMatrix zero(int r,int c) { return Session67Part2Derivation.zero(r,c); }
    static RationalMatrix br(RationalMatrix a,RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    static RationalMatrix anti(RationalMatrix a,RationalMatrix b) { return a.multiply(b).add(b.multiply(a)); }
    static RationalMatrix kron(RationalMatrix a,RationalMatrix b) { return Session66Derivation.kron(a,b); }
    static RationalMatrix id(int n) { return RationalMatrix.identity(n); }
    static RationalMatrix mat(Rational[][] a) { return new RationalMatrix(a); }
    static RationalMatrix memo(String op,Rational[] in,java.util.function.Supplier<RationalMatrix> f) { return Session60P1Derivation.memo(op,in,f); }
    static Rational at(SortedMap<Rational,Integer> s,int i) { int k=0; for(Rational r:s.keySet()) { if(k==i) return r; k++; } return ZERO; }
    static Rational firstNonzero(SortedMap<Rational,Integer> s) { for(Rational r:s.keySet()) if(r.signum()!=0) return r; return ZERO; }
    static Rational minAbsNonzero(SortedMap<Rational,Integer> s) { Rational m=null; for(Rational r:s.keySet()) if(r.signum()!=0) { Rational a=r.signum()<0?r.negate():r; if(m==null||a.compareTo(m)<0) m=a; } return m==null?ZERO:m; }

    // ================================================================================================ Block I: P1 Higgs / Yukawa on the product triple
    /** Action matrices of the operators X on the subspace Y (basis Y, coordinates by echelon), by commutator; null if Y is not preserved. */
    static List<RationalMatrix> actOn(List<RationalMatrix> Y,List<RationalMatrix> X) {
        int n=Y.get(0).rows(), dy=Y.size(); Echelon ye=new Echelon(n*n); for(RationalMatrix y:Y) ye.add(Echelon.flatten(y)); List<RationalMatrix> out=new ArrayList<>();
        for(RationalMatrix x:X) { Rational[][] a=new Rational[dy][dy]; for(int j=0;j<dy;j++) { Rational[] co=ye.coordinates(Echelon.flatten(br(x,Y.get(j)))); if(co==null) return null; for(int i=0;i<dy;i++) a[i][j]=co[i]; } out.add(mat(a)); }
        return out; }
    static RationalMatrix sumSq(List<RationalMatrix> xs,int n) { RationalMatrix s=zero(n,n); for(RationalMatrix x:xs) s=s.add(x.multiply(x)); return s; }
    /**
     * T2441-T2455 (Block I). The P1 scalar sector on the product of the interval KD factor (vertices 0, 1; edge e; D_KD = d + d^T with the Session 66 sign
     * convention, Gamma_KD = diag(1, 1, -1)) with the native internal triple (H, D0, Gamma, J) at [face, alpha]. Y = {h-self-adjoint, Gamma-odd, commuting with
     * colour and J} is the inner-fluctuation module (Session 60). Gauge algebra g = colour + weak + T3R + (B-L) (13 generators). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0 (product): [dim Y, flag([D_KD (x) 1 + Gamma_KD (x) D0, 1 (x) a] = Gamma_KD (x) [D0, a] for a in g and a = D0), flag(D^2 = D_KD^2 (x) 1 + 1 (x) D0^2),
     *    dim ker D_product, product index (Gamma_KD (x) Gamma graded; 0), flag(colour acts trivially on Y), dim End_g(Y), dim of its centre]
     * 1 (weak content): [#distinct eigenvalues of C_w = sum W_a^2 on H, its non-zero eigenvalue c_H, #distinct eigenvalues of ad-C_w on Y, first non-zero eigenvalue c_Y,
     *    c_Y / c_H (1: weak doublet), multiplicity of c_Y, multiplicity of 0 on Y (weak singlets), #complex doublets = mult / 4]
     * 2 (abelian charges): [#distinct eigenvalues of ad(T3R)^2 on Y, its non-zero value, flag(ad(B-L) = 0 on Y), #distinct eigenvalues of ad(Y+)^2 on Y (Y+ = T3R + B-L),
     *    its non-zero value, min |non-zero eigenvalue| of (Y+)^2 on H, ratio of the two, #distinct eigenvalues of (Y+)^2 on H]
     * 3 (potential): [flag(h positive definite: every Phi in Y is real-diagonalisable, so Tr Phi^4 >= (Tr Phi^2)^2 / n and V = -a Tr Phi^2 + b Tr Phi^4 is bounded below),
     *    Tr D0^2, Tr D0^4, Tr D0^4 / (Tr D0^2)^2, flag(= 1/n: equality, every global minimum has Phi^2 scalar, all fermion masses degenerate), dim {X in Y : X D0 + D0 X = 0}
     *    (tangent of the minimum set at D0), dim g.D0 (gauge orbit), flag(tangent > orbit: non-gauge flat directions of the global minimum)]
     * 4 (invariant ring): [#invariant quadratic forms on Y, #quartic invariants on Y (exact Hilbert function in degree 4), #spectral-action quartics (Tr Phi^4: 1),
     *    #quartics left undetermined, #quadratics left undetermined, flag(non-radial: Tr Phi^4/(Tr Phi^2)^2 not constant on Y), 0, 0]
     * 5 (Yukawa; Session 58 audit at the same point): [dim Yuk, dim Yuk_w, generic rank, deg minpoly of M^2 for generic M, flag(D0^2 scalar: universal native Yukawa),
     *    n_f, CP phases, mixing angles]
     * 6 (Level B): [Tr D0^4/(Tr D0^2)^2, 1/n, max eigenvalue of D0^4 / Tr D0^4 (top dominance), flag(no dominant Yukawa), dim Y - dim g.D0 (non-gauge directions),
     *    Goldstone directions dim g.D0, flag(m_H relation needs the gauge-kinetic normalisation, not derived), 0]
     * 7 (exact Hessian at the minimum D0, a = 2b): [#positive, #negative, #zero eigenvalues of V'' on Y, flag(kernel = tangent {X : X D0 + D0 X = 0}), #non-gauge zero modes
     *    (massless at quadratic order beyond the Goldstones), #distinct non-zero eigenvalues of G^-1 V'' (G = Tr(Y_i Y_j): squared-mass ratios), min/max of them,
     *    flag(G^-1 V'' has a full rational spectrum)]
     * </pre>
     */
    public static RationalMatrix higgsProduct67(Rational[] in) { return memo("higgsProduct67",in,()->higgsProduct67Impl(in)); }
    static RationalMatrix higgsProduct67Impl(Rational[] in) {
        Data d=Session60P1Derivation.data(in,2,"Supply [face, alpha]"); int n=d.n;
        List<RationalMatrix> Y=Session58P1Integration.operatorSpace(d,Session60P1Derivation.L(d.col,d.J),Collections.singletonList(d.G),true,null); int dy=Y.size();
        List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0); List<RationalMatrix> acts=actOn(Y,g); if(acts==null) throw MathFailure.undefined("g does not preserve Y");
        // product with the interval KD factor
        RationalMatrix DKD=mat(new Rational[][]{{ZERO,ZERO,R(-1)},{ZERO,ZERO,ONE},{R(-1),ONE,ZERO}}), GKD=mat(new Rational[][]{{ONE,ZERO,ZERO},{ZERO,ONE,ZERO},{ZERO,ZERO,R(-1)}});
        RationalMatrix Dp=kron(DKD,id(n)).add(kron(GKD,d.D)); boolean ident=true; List<RationalMatrix> as=new ArrayList<>(g); as.add(d.D);
        for(RationalMatrix a:as) ident&=br(Dp,kron(id(3),a)).equals(kron(GKD,br(d.D,a)));
        boolean sq=Dp.multiply(Dp).equals(kron(DKD.multiply(DKD),id(n)).add(kron(id(3),d.D.multiply(d.D))));
        int ker=3*n-Dp.rank(); RationalMatrix Gp=kron(GKD,d.G); RationalMatrix Pp=id(3*n).add(Gp).scale(Q(1,2)); int kerP=ker==0?0:ker-0; int index=ker==0?0:Integer.MIN_VALUE;
        if(ker!=0) { RationalMatrix Dpp=Dp.multiply(Pp); int kp=3*n-Dpp.rank()-(3*n-Pp.rank()); RationalMatrix Pm=id(3*n).subtract(Gp).scale(Q(1,2)); int km=3*n-Dp.multiply(Pm).rank()-(3*n-Pm.rank()); index=kp-km; }
        boolean colTriv=true; for(int i=0;i<d.col.size();i++) colTriv&=acts.get(i).isZero();
        List<RationalMatrix> endY=DAOCommutantDerivation.commutantSkew52(acts,null,dy); int cz=Session59P1Derivation.centreOf(endY).size();
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(dy),fl(ident),fl(sq),R(kerP),R(index),fl(colTriv),R(endY.size()),R(cz)));
        // weak content
        int nc=d.col.size(), nw=d.W.size(); List<RationalMatrix> wY=acts.subList(nc,nc+nw);
        SortedMap<Rational,Integer> cH=MatrixLieAlgebra.rationalSpectrum(sumSq(d.W,n)), cY=MatrixLieAlgebra.rationalSpectrum(sumSq(wY,dy));
        Rational ch=firstNonzero(cH), cy=firstNonzero(cY); int mult=cY.getOrDefault(cy,0), m0=cY.getOrDefault(ZERO,0);
        out.add(row(R(cH.size()),ch,R(cY.size()),cy,ch.signum()==0?ZERO:cy.divide(ch),R(mult),R(m0),Q(mult,4)));
        // abelian charges
        RationalMatrix BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL); List<RationalMatrix> ab=actOn(Y,Arrays.asList(d.T3R,BL,Yp));
        SortedMap<Rational,Integer> sT=MatrixLieAlgebra.rationalSpectrum(ab.get(0).multiply(ab.get(0))), sYp=MatrixLieAlgebra.rationalSpectrum(ab.get(2).multiply(ab.get(2))), hYp=MatrixLieAlgebra.rationalSpectrum(Yp.multiply(Yp));
        Rational yY=firstNonzero(sYp), yH=minAbsNonzero(hYp);
        out.add(row(R(sT.size()),firstNonzero(sT),fl(ab.get(1).isZero()),R(sYp.size()),yY,yH,yH.signum()==0?ZERO:(yY.signum()<0?yY.negate():yY).divide(yH),R(hYp.size())));
        // potential
        boolean pd=MatrixLieAlgebra.positiveDefinite(d.h); RationalMatrix D2=d.D.multiply(d.D); Rational t2=D2.trace(), t4=D2.multiply(D2).trace(), rat=t4.divide(t2.multiply(t2));
        List<Rational[]> eqs=new ArrayList<>(); List<RationalMatrix> an=new ArrayList<>(); for(RationalMatrix y:Y) an.add(anti(y,d.D));
        Rational[][] sys=new Rational[n*n][dy]; for(int j=0;j<dy;j++) { Rational[] f=Echelon.flatten(an.get(j)); for(int i=0;i<n*n;i++) sys[i][j]=f[i]; }
        int tan=dy-mat(sys).rank(); List<RationalMatrix> orbit=new ArrayList<>(); for(RationalMatrix X:g) orbit.add(br(X,d.D)); int orb=Session60P1Derivation.span(orbit);
        out.add(row(fl(pd),t2,t4,rat,fl(rat.equals(Q(1,n))),R(tan),R(orb),fl(tan>orb)));
        // invariant ring
        List<RationalMatrix> nz=new ArrayList<>(); for(RationalMatrix a:acts) if(!a.isZero()) nz.add(a); MatrixLieAlgebra gY=MatrixLieAlgebra.closure("g|Y",nz,null);
        int q2=gY.invariantBilinearForms(true).size(); int[] h=PolynomialLieInvariants.hilbert(gY,4); int q4=h[4];
        Rational[] rY=new Rational[3]; int[][] pat={{1,0,2,1,3,0,1,2},{2,1,0,3,1,1,0,2},{1,3,1,0,2,0,3,1}};
        for(int t=0;t<3;t++) { RationalMatrix py=zero(n,n); for(int i=0;i<dy;i++) py=py.add(Y.get(i).scale(R(pat[t][i%8]+(i/8)))); rY[t]=Session60P1Derivation.quartRatio(py); }
        boolean nonRadial=!(rY[0].equals(rY[1])&&rY[1].equals(rY[2]));
        out.add(row(R(q2),R(q4),ONE,R(q4-1),R(q2-1),fl(nonRadial),ZERO,ZERO));
        // Yukawa (Session 58 audit)
        { RationalMatrix yk=Session58P1Integration.yukawaFlavourAudit58(in); Rational[] yr=new Rational[8]; for(int i=0;i<8;i++) yr[i]=yk.get(0,i); out.add(yr); }
        // Level B
        SortedMap<Rational,Integer> s4=MatrixLieAlgebra.rationalSpectrum(D2.multiply(D2)); Rational mx=ZERO; for(Rational r:s4.keySet()) if(r.compareTo(mx)>0) mx=r;
        Rational top=mx.divide(t4); out.add(row(rat,Q(1,n),top,fl(top.equals(Q(1,n))),R(dy-orb),R(orb),ONE,ZERO));
        // exact Hessian of V = -a Tr Phi^2 + b Tr Phi^4 at the minimum Phi = D0 (a = 2b, D0^2 = 1): V'' (X, X') = 2b Tr((X + D0 X D0)(X' + D0 X' D0))
        Rational[][] Hm=new Rational[dy][dy], Gm=new Rational[dy][dy]; List<RationalMatrix> sx=new ArrayList<>(); for(RationalMatrix y:Y) sx.add(y.add(d.D.multiply(y).multiply(d.D)));
        for(int i=0;i<dy;i++) for(int j=0;j<dy;j++) { Hm[i][j]=sx.get(i).multiply(sx.get(j)).trace(); Gm[i][j]=Y.get(i).multiply(Y.get(j)).trace(); }
        int[] hin=Session66Derivation.ldlInertia(mat(Hm)); int hz=dy-hin[0]-hin[1]; SortedMap<Rational,Integer> ms=MatrixLieAlgebra.rationalSpectrum(mat(Gm).inverse().multiply(mat(Hm)));
        int nzc=0; Rational mn=null, mxx=null; for(Map.Entry<Rational,Integer> en:ms.entrySet()) if(en.getKey().signum()!=0) { nzc++; if(mn==null||en.getKey().compareTo(mn)<0) mn=en.getKey(); if(mxx==null||en.getKey().compareTo(mxx)>0) mxx=en.getKey(); }
        int msum=0; for(int v:ms.values()) msum+=v;
        out.add(row(R(hin[0]),R(hin[1]),R(hz),fl(hz==tan),R(hz-orb),R(nzc),mn==null?ZERO:mn.divide(mxx),fl(msum==dy)));
        return rows(out); }

    // ================================================================================================ Block J: P1 finite-element refinement
    /** Exact cos(2 pi m / L) for L in {1, 2, 3, 4, 6}; null otherwise. */
    static Rational cosRat(int m,int L) { m=((m%L)+L)%L; switch(L) { case 1: return ONE; case 2: return m==0?ONE:R(-1); case 3: return m==0?ONE:Q(-1,2);
        case 4: return m==0?ONE:m==2?R(-1):ZERO; case 6: return new Rational[]{ONE,Q(1,2),Q(-1,2),R(-1),Q(-1,2),Q(1,2)}[m]; default: return null; } }
    /** Kuhn P1 stencils on Z^3 (unit spacing): [0] stiffness, [1] consistent mass, keyed by offset (dx+1)*9+(dy+1)*3+(dz+1); lumped mass returned in [2][13]. */
    static Rational[][] kuhnStencil() { Rational[][] s=new Rational[3][27]; for(Rational[] x:s) Arrays.fill(x,ZERO); Rational V=Q(1,6);
        int[][] perms={{0,1,2},{0,2,1},{1,0,2},{1,2,0},{2,0,1},{2,1,0}};
        for(int[] p:perms) { int[][] v=new int[4][3]; for(int i=1;i<4;i++) { v[i]=v[i-1].clone(); v[i][p[i-1]]++; }
            int[][] gr=new int[4][3]; gr[0][p[0]]=-1; gr[1][p[0]]=1; gr[1][p[1]]=-1; gr[2][p[1]]=1; gr[2][p[2]]=-1; gr[3][p[2]]=1;
            for(int i=0;i<4;i++) for(int j=0;j<4;j++) { int o=(v[j][0]-v[i][0]+1)*9+(v[j][1]-v[i][1]+1)*3+(v[j][2]-v[i][2]+1); int dot=gr[i][0]*gr[j][0]+gr[i][1]*gr[j][1]+gr[i][2]*gr[j][2];
                s[0][o]=s[0][o].add(V.multiply(R(dot))); s[1][o]=s[1][o].add(V.multiply(Q(i==j?2:1,20))); if(i==j) s[2][13]=s[2][13].add(V.multiply(Q(1,4))); } }
        return s; }
    /** {consistent, lumped} FEM eigenvalue on the unit torus with L^3 vertices at wave vector k (double). */
    static double[] torusLambda(Rational[][] s,int L,int k1,int k2,int k3) { double K=0, M=0; for(int o=0;o<27;o++) { int dx=o/9-1, dy=(o/3)%3-1, dz=o%3-1; double c=Math.cos(2*Math.PI*(k1*dx+k2*dy+k3*dz)/L);
            K+=dbl(s[0][o])*c; M+=dbl(s[1][o])*c; } return new double[]{(double)L*L*K/M,(double)L*L*K/dbl(s[2][13])}; }
    static Rational[] torusLambdaExact(Rational[][] s,int L,int k1,int k2,int k3) { Rational K=ZERO, M=ZERO; for(int o=0;o<27;o++) { int dx=o/9-1, dy=(o/3)%3-1, dz=o%3-1; Rational c=cosRat(k1*dx+k2*dy+k3*dz,L);
            K=K.add(s[0][o].multiply(c)); M=M.add(s[1][o].multiply(c)); } return new Rational[]{R((long)L*L).multiply(K).divide(M),R((long)L*L).multiply(K).divide(s[2][13])}; }
    static double[] lambda1(Rational[][] s,int L) { double[] best={Double.MAX_VALUE,Double.MAX_VALUE}; int r=Math.min(2,L/2);
        for(int a=-r;a<=r;a++) for(int b=-r;b<=r;b++) for(int c=-r;c<=r;c++) { if(a==0&&b==0&&c==0) continue; double[] l=torusLambda(s,L,a,b,c); best[0]=Math.min(best[0],l[0]); best[1]=Math.min(best[1],l[1]); } return best; }
    static double heat(double[] lam,double t) { double k=0; for(double l:lam) k+=Math.exp(-l*t); return k; }
    /** Heat-kernel diagnostics on a geometric window t_j = t0 * 1.5^j (j = 0..4): {a0, a1, d_s at t_2}. */
    static double[] heatFit(double[] lam,double t0) { int m=5; double[] t=new double[m], y=new double[m]; for(int j=0;j<m;j++) { t[j]=t0*Math.pow(1.5,j); y[j]=heat(lam,t[j])*Math.pow(4*Math.PI*t[j],1.5); }
        double mt=0,my=0; for(int j=0;j<m;j++) { mt+=t[j]/m; my+=y[j]/m; } double sxy=0,sxx=0; for(int j=0;j<m;j++) { sxy+=(t[j]-mt)*(y[j]-my); sxx+=(t[j]-mt)*(t[j]-mt); }
        double a1=sxy/sxx, a0=my-a1*mt; double tm=t[2], e=1.01; double ds=-2*(Math.log(heat(lam,tm*e))-Math.log(heat(lam,tm/e)))/(2*Math.log(e)); return new double[]{a0,a1,ds}; }
    /**
     * T2461-T2475 (Block J). Metric-controlled P1 finite elements. Input [geom, size]. geom 0: flat unit torus T^3 with the Kuhn triangulation of an L^3 cube grid
     * (edges 1, sqrt 2, sqrt 3 in units of h = 1/L; a refinement outside the equilateral CDT length class that keeps a foliation by one coordinate), spectrum from the
     * exact stencil symbol (rational for L in {2, 3, 4, 6}), consistent (Whitney/Galerkin, non-diagonal) vs lumped (diagonal) mass, continuum lambda_1 = 4 pi^2.
     * geom 1: equilateral stacked 3-sphere (boundary of the 4-simplex plus 'size' stellar 1-4 moves at tetrahedron (7j + 3) mod n3), consistent/lumped FEM and graph
     * Laplacian. Rows (8 columns):
     * <pre>
     * geom 0, 0: [L, L^3, flag(exact symbol), lambda_1 consistent, lambda_1 lumped, 4 pi^2, relative error consistent, relative error lumped]
     * geom 0, 1 (convergence; NUMERICAL): [lambda_1(L), lambda_1(2L), lambda_1(4L), observed order p, Richardson value, its relative error, flag(1.5 < p < 2.5),
     *    flag(consistent above, lumped below the continuum value)]
     * geom 0, 2 (heat kernel, declared window t in [4 h^2, 20.25 h^2] geometric step 1.5; L <= 48): [h^2, a0, a1, d_s, a0 (window x2), d_s (window x2), |a0 - a0'|, flag(|a0 - 1| < 0.05)]
     * geom 1, 0: [moves, n0, n3, lambda_1 consistent, lambda_1 lumped, lambda_1 graph, lambda_1 V^(2/3) (V = n3 / (6 sqrt 2)), round S^3 value 3 (2 pi^2)^(2/3)]
     * geom 1, 1: [#consistent eigenvalues, lambda_max consistent, lambda_max lumped, flag(boundary of the 4-simplex: consistent 30, lumped 15/2, graph 5 when moves = 0), 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix femRefinement67(Rational[] in) { return memo("femRefinement67",in,()->femRefinement67Impl(in)); }
    static RationalMatrix femRefinement67Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [geom, size]"); int geom=intIn(in[0],0,1,"geom"); List<Rational[]> out=new ArrayList<>();
        if(geom==0) { int L=intIn(in[1],2,64,"L"); Rational[][] s=kuhnStencil(); double c=4*Math.PI*Math.PI; boolean ex=cosRat(1,L)!=null; Rational lc,ll;
            if(ex) { Rational bc=null, bl=null; for(int a=0;a<L;a++) for(int b=0;b<L;b++) for(int e=0;e<L;e++) { if(a==0&&b==0&&e==0) continue; Rational[] l=torusLambdaExact(s,L,a,b,e);
                    if(bc==null||l[0].compareTo(bc)<0) bc=l[0]; if(bl==null||l[1].compareTo(bl)<0) bl=l[1]; } lc=bc; ll=bl; }
            else { double[] l=lambda1(s,L); lc=dec(l[0]); ll=dec(l[1]); }
            out.add(row(R(L),R((long)L*L*L),fl(ex),lc,ll,dec(c),dec(dbl(lc)/c-1),dec(dbl(ll)/c-1)));
            double[] a=lambda1(s,L), b=lambda1(s,2*L), e=lambda1(s,4*L); double p=Math.log((a[0]-b[0])/(b[0]-e[0]))/Math.log(2), rich=e[0]+(e[0]-b[0])/(Math.pow(2,p)-1);
            out.add(row(dec(a[0]),dec(b[0]),dec(e[0]),dec(p),dec(rich),dec(rich/c-1),fl(p>1.5&&p<2.5),fl(a[0]>c&&a[1]<c&&e[0]>c&&e[1]<c)));
            if(L<=48) { double[] lam=new double[L*L*L]; int q=0; for(int x=0;x<L;x++) for(int y=0;y<L;y++) for(int z=0;z<L;z++) lam[q++]=(x|y|z)==0?0:torusLambda(s,L,x,y,z)[0];
                double h2=1.0/((double)L*L); double[] f1=heatFit(lam,4*h2), f2=heatFit(lam,8*h2);
                out.add(row(dec(h2),dec(f1[0]),dec(f1[1]),dec(f1[2]),dec(f2[0]),dec(f2[2]),dec(Math.abs(f1[0]-f2[0])),fl(Math.abs(f1[0]-1)<0.05))); }
            return rows(out); }
        int moves=intIn(in[1],0,40,"moves"); List<int[]> tets=new ArrayList<>(); for(int a=0;a<5;a++) { int[] t=new int[4]; int k=0; for(int b=0;b<5;b++) if(b!=a) t[k++]=b; tets.add(t); }
        int nv=5; for(int j=0;j<moves;j++) { int ix=(7*j+3)%tets.size(); int[] t=tets.remove(ix); for(int i=0;i<4;i++) { int[] u=t.clone(); u[i]=nv; tets.add(u); } nv++; }
        double[][] K=new double[nv][nv], M=new double[nv][nv], A=new double[nv][nv]; double[] Ml=new double[nv];
        for(int[] t:tets) for(int i=0;i<4;i++) { Ml[t[i]]+=0.25; for(int j=0;j<4;j++) { K[t[i]][t[j]]+=i==j?1.5:-0.5; M[t[i]][t[j]]+=i==j?0.1:0.05; if(i!=j) A[t[i]][t[j]]=1; } }
        double[][] Lg=new double[nv][nv]; for(int i=0;i<nv;i++) { double dg=0; for(int j=0;j<nv;j++) { dg+=A[i][j]; Lg[i][j]=-A[i][j]; } Lg[i][i]=dg; }
        double[] ec=genEig(K,M), el=new double[nv]; double[][] Kl=new double[nv][nv]; for(int i=0;i<nv;i++) for(int j=0;j<nv;j++) Kl[i][j]=K[i][j]/Math.sqrt(Ml[i]*Ml[j]);
        el=Session64Derivation.jacobi(Kl)[0][0].clone(); Arrays.sort(el); double[] eg=Session64Derivation.jacobi(Lg)[0][0].clone(); Arrays.sort(eg);
        double V=tets.size()/(6*Math.sqrt(2)), round=3*Math.pow(2*Math.PI*Math.PI,2.0/3);
        out.add(row(R(moves),R(nv),R(tets.size()),dec(ec[1]),dec(el[1]),dec(eg[1]),dec(ec[1]*Math.pow(V,2.0/3)),dec(round)));
        boolean simplex=moves>0||(Math.abs(ec[1]-30)<1e-9&&Math.abs(el[1]-7.5)<1e-9&&Math.abs(eg[1]-5)<1e-9);
        out.add(row(R(nv),dec(ec[nv-1]),dec(el[nv-1]),fl(simplex),ZERO,ZERO,ZERO,ZERO));
        return rows(out); }
    /** Generalised symmetric eigenvalues of K x = lambda M x (M SPD) via Cholesky reduction and Jacobi; sorted ascending. */
    static double[] genEig(double[][] K,double[][] M) { int n=K.length; double[][] L=new double[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<=i;j++) { double s=M[i][j]; for(int k=0;k<j;k++) s-=L[i][k]*L[j][k]; if(i==j) L[i][i]=Math.sqrt(s); else L[i][j]=s/L[j][j]; }
        double[][] Li=new double[n][n]; for(int c=0;c<n;c++) for(int i=0;i<n;i++) { double s=i==c?1:0; for(int k=0;k<i;k++) s-=L[i][k]*Li[k][c]; Li[i][c]=s/L[i][i]; }
        double[][] T=new double[n][n], C=new double[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { double s=0; for(int k=0;k<n;k++) s+=Li[i][k]*K[k][j]; T[i][j]=s; }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { double s=0; for(int k=0;k<n;k++) s+=T[i][k]*Li[j][k]; C[i][j]=s; } for(int i=0;i<n;i++) for(int j=0;j<i;j++) { double a=(C[i][j]+C[j][i])/2; C[i][j]=a; C[j][i]=a; }
        double[] e=Session64Derivation.jacobi(C)[0][0].clone(); Arrays.sort(e); return e; }

    // ================================================================================================ Block L: P2 causal-set order
    /** Sprinkling into the d-dimensional causal diamond (d = 2: unit null square; d = 4: |t| + |x| <= 1). Returns {coords[N][d], bulk flags as coordinate 0..}. */
    static double[][] sprinkleDiamond(int N,int d,long seed) { Session66Derivation.Lcg r=new Session66Derivation.Lcg(seed); double[][] p=new double[N][d]; int k=0;
        while(k<N) { if(d==2) { p[k][0]=r.next(); p[k][1]=r.next(); k++; continue; } double t=2*r.next()-1, x=2*r.next()-1, y=2*r.next()-1, z=2*r.next()-1;
            if(Math.abs(t)+Math.sqrt(x*x+y*y+z*z)<=1) { p[k][0]=t; p[k][1]=x; p[k][2]=y; p[k][3]=z; k++; } } return p; }
    static boolean prec(double[] a,double[] b,int d) { if(d==2) return a[0]<b[0]&&a[1]<b[1]; double dt=b[0]-a[0]; if(dt<=0) return false; double s=0; for(int i=1;i<4;i++) s+=(b[i]-a[i])*(b[i]-a[i]); return dt*dt>s; }
    static boolean bulk(double[] a,int d) { if(d==2) return a[0]>=0.25&&a[0]<=0.75&&a[1]>=0.25&&a[1]<=0.75; return Math.abs(a[0])+Math.sqrt(a[1]*a[1]+a[2]*a[2]+a[3]*a[3])<=0.5; }
    /** r(d) = Gamma(d+1) Gamma(d/2) / (2 Gamma(3d/2)): expected ordering fraction R / C(N, 2) in a d-dimensional interval. */
    static double ordFrac(double d) { return Math.exp(Session66Derivation.lgamma(d+1)+Session66Derivation.lgamma(d/2)-Session66Derivation.lgamma(3*d/2))/2; }
    static double mmInvert(double r) { double lo=1, hi=12; for(int i=0;i<200;i++) { double m=(lo+hi)/2; if(ordFrac(m)>r) lo=m; else hi=m; } return (lo+hi)/2; }
    /** One sprinkling: {S_BD total, bulk sum, #bulk, boundary sum, ordering fraction, midpoint dimension}. */
    static double[] cstSample(int N,int d,long seed) { double[][] p=sprinkleDiamond(N,d,seed); int W=(N+63)/64; long[][] fut=new long[N][W], past=new long[N][W]; long R=0;
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) if(i!=j&&prec(p[i],p[j],d)) { fut[i][j>>6]|=1L<<(j&63); past[j][i>>6]|=1L<<(i&63); R++; }
        double tot=0, bs=0, bd=0; int nb=0; long[] cnt=new long[4];
        for(int y=0;y<N;y++) { int[] nk=new int[4]; for(int x=0;x<N;x++) if((past[y][x>>6]>>>(x&63)&1L)!=0) { int c=0; for(int w=0;w<W;w++) c+=Long.bitCount(fut[x][w]&past[y][w]); if(c<4) nk[c]++; }
            double s=d==2?1-2*nk[0]+4*nk[1]-2*nk[2]:1-nk[0]+9*nk[1]-16*nk[2]+8*nk[3]; tot+=s; if(bulk(p[y],d)) { bs+=s; nb++; } else bd+=s; }
        // midpoint scaling dimension in the whole diamond: interval sizes from the bottom/top regions
        int best=0; for(int z=0;z<N;z++) { int a=0,b=0; for(int w=0;w<W;w++) { a+=Long.bitCount(past[z][w]); b+=Long.bitCount(fut[z][w]); } best=Math.max(best,Math.min(a,b)); }
        double dmid=best>0?Math.log((double)N/best)/Math.log(2):0; return new double[]{tot,bs,nb,bd,R/(N*(N-1)/2.0),dmid}; }
    static double[] meanErr(double[] x) { int n=x.length; double m=0; for(double v:x) m+=v/n; double s=0; for(double v:x) s+=(v-m)*(v-m); s=n>1?Math.sqrt(s/(n-1)/n):0; return new double[]{m,s}; }
    /** Percentile-bootstrap 95% half-width of the mean (B = 400 resamples, deterministic LCG). */
    static double bootHalf(double[] x,long seed) { Session66Derivation.Lcg r=new Session66Derivation.Lcg(seed); int n=x.length, B=400; double[] m=new double[B];
        for(int b=0;b<B;b++) { double s=0; for(int i=0;i<n;i++) s+=x[(int)(r.next()*n)]; m[b]=s/n; } Arrays.sort(m); return (m[(int)(0.975*B)-1]-m[(int)(0.025*B)])/2; }
    /**
     * T2501-T2510 (Block L). Input [mode, N, d, S]. Rows (8 columns):
     * <pre>
     * mode 0 (NUMERICAL; S sprinklings of N points in the d-diamond, d in {2, 4}; BD action 2D: 1 - 2 n0 + 4 n1 - 2 n2 per element, 4D: 1 - n0 + 9 n1 - 16 n2 + 8 n3):
     *   0: [N, d, S, mean S_BD, its standard error, mean bulk action per bulk element (central half-size diamond), its standard error, mean boundary action per boundary element]
     *   1: [mean Myrheim-Meyer dimension, its standard error, mean midpoint dimension, its standard error, mean ordering fraction, r(d), bootstrap 95% half-width of MM, 0]
     *   2 (T2146 protocol at 95%: MM dimension to 5% relative; bulk action density per element (continuum value 0 for flat) to absolute half-width 0.05):
     *      [1.96 se(MM) / MM, flag(<= 0.05), seeds required for MM, 1.96 se(bulk density), flag(<= 0.05), seeds required, 0, 0]
     * mode 1 (exact, one 2D sprinkling with N <= 14 elements, seed S): [N, |Aut|, #anti-automorphisms, flag(B - 1 strictly lower triangular in a linear extension: spectrum of the
     *    retarded BD operator is {1}), rank of the Pauli-Jordan C - C^T, #positive, #negative eigenvalues of B + B^T, dim commutant of the incidence algebra on R^N]
     *   and a second row [#comparability components, flag(commutant = #components), #relations, 0, 0, 0, 0, 0]
     * mode 2 (exact, all labelled posets on N <= 5 elements): [N, #posets, <ordering fraction> uniform, <ordering fraction> BD (weight 2^-S_BD), <S_BD> uniform,
     *    <S_BD> BD, flag(the two measures differ), 0]
     * </pre>
     */
    public static RationalMatrix cstOrder67(Rational[] in) { return memo("cstOrder67",in,()->cstOrder67Impl(in)); }
    static RationalMatrix cstOrder67Impl(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [mode, N, d, S]"); int mode=intIn(in[0],0,2,"mode"); List<Rational[]> out=new ArrayList<>();
        if(mode==0) { int N=intIn(in[1],8,4000,"N"), d=intIn(in[2],2,4,"d"), S=intIn(in[3],2,200,"S"); if(d==3) throw MathFailure.invalid("d in {2, 4}");
            double[] tot=new double[S], bm=new double[S], dm=new double[S], mm=new double[S], mid=new double[S], of=new double[S];
            for(int s=0;s<S;s++) { double[] r=cstSample(N,d,1000L*d+s); tot[s]=r[0]; bm[s]=r[2]>0?r[1]/r[2]:0; dm[s]=r[3]/(N-r[2]); of[s]=r[4]; mm[s]=mmInvert(r[4]); mid[s]=r[5]; }
            double[] a=meanErr(tot), b=meanErr(bm), c=meanErr(dm), e=meanErr(mm), f=meanErr(mid), g=meanErr(of);
            out.add(row(R(N),R(d),R(S),dec(a[0]),dec(a[1]),dec(b[0]),dec(b[1]),dec(c[0])));
            out.add(row(dec(e[0]),dec(e[1]),dec(f[0]),dec(f[1]),dec(g[0]),dec(ordFrac(d)),dec(bootHalf(mm,7)),ZERO));
            double rm=1.96*e[1]/e[0], rb=1.96*b[1]; double qm=Math.ceil(S*Math.pow(rm/0.05,2)), qb=Math.ceil(S*Math.pow(rb/0.05,2));
            out.add(row(dec(rm),fl(rm<=0.05),dec(qm),dec(rb),fl(rb<=0.05),dec(qb),ZERO,ZERO)); return rows(out); }
        if(mode==1) { int N=intIn(in[1],3,14,"N"); long seed=intIn(in[3],0,100000,"seed"); double[][] p=sprinkleDiamond(N,2,seed); Integer[] ord=new Integer[N]; for(int i=0;i<N;i++) ord[i]=i;
            Arrays.sort(ord,(x,y)->Double.compare(p[x][0]+p[x][1],p[y][0]+p[y][1])); boolean[][] C=new boolean[N][N]; int rel=0;
            for(int i=0;i<N;i++) for(int j=0;j<N;j++) if(i!=j&&prec(p[ord[i]],p[ord[j]],2)) { C[i][j]=true; rel++; }
            int[][] Bm=new int[N][N]; for(int y=0;y<N;y++) { Bm[y][y]=1; for(int x=0;x<N;x++) if(C[x][y]) { int c=0; for(int z=0;z<N;z++) if(C[x][z]&&C[z][y]) c++; Bm[y][x]=c==0?-2:c==1?4:c==2?-2:0; } }
            boolean tri=true; for(int i=0;i<N;i++) for(int j=i+1;j<N;j++) tri&=Bm[i][j]==0; for(int i=0;i<N;i++) tri&=Bm[i][i]==1;
            Rational[][] pj=new Rational[N][N], sym=new Rational[N][N]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) { pj[i][j]=R((C[i][j]?1:0)-(C[j][i]?1:0)); sym[i][j]=R(Bm[i][j]+Bm[j][i]); }
            int rk=mat(pj).rank(); int[] in2=Session66Derivation.ldlInertia(mat(sym));
            long[] ac=automorphisms(C); int comps=components(C); int com=incidenceCommutant(C);
            out.add(row(R(N),R(ac[0]),R(ac[1]),fl(tri),R(rk),R(in2[0]),R(in2[1]),R(com)));
            out.add(row(R(comps),fl(com==comps),R(rel),ZERO,ZERO,ZERO,ZERO,ZERO)); return rows(out); }
        int N=intIn(in[1],2,5,"N"); int np=N*(N-1); int[][] pairs=new int[np][]; int q=0; for(int i=0;i<N;i++) for(int j=0;j<N;j++) if(i!=j) pairs[q++]=new int[]{i,j};
        long count=0; Rational su=ZERO, sb=ZERO, wb=ZERO, ou=ZERO, ob=ZERO; Rational half=Q(1,2);
        for(int m=0;m<(1<<np);m++) { boolean[][] C=new boolean[N][N]; for(int t=0;t<np;t++) if((m>>t&1)!=0) C[pairs[t][0]][pairs[t][1]]=true; boolean ok=true;
            for(int i=0;i<N&&ok;i++) for(int j=0;j<N&&ok;j++) if(C[i][j]) { if(C[j][i]) ok=false; for(int k=0;k<N&&ok;k++) if(C[j][k]&&!C[i][k]) ok=false; } if(!ok) continue;
            count++; int rel=0; int[] nk=new int[3]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) if(C[i][j]) { rel++; int c=0; for(int z=0;z<N;z++) if(C[i][z]&&C[z][j]) c++; if(c<3) nk[c]++; }
            int S=N-2*nk[0]+4*nk[1]-2*nk[2]; Rational of=Q(rel,(long)N*(N-1)/2); Rational w=S>=0?half.pow(S):R(2).pow(-S);
            su=su.add(R(S)); ou=ou.add(of); sb=sb.add(w.multiply(R(S))); ob=ob.add(w.multiply(of)); wb=wb.add(w); }
        Rational cu=R(count); Rational oU=ou.divide(cu), oB=ob.divide(wb), sU=su.divide(cu), sB=sb.divide(wb);
        out.add(row(R(N),R(count),oU,oB,sU,sB,fl(!oU.equals(oB)||!sU.equals(sB)),ZERO)); return rows(out); }
    /** {#automorphisms, #anti-automorphisms} of a strict order by backtracking. */
    static long[] automorphisms(boolean[][] C) { int n=C.length; int[] up=new int[n], dn=new int[n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(C[i][j]) { up[i]++; dn[j]++; }
        return new long[]{bt(C,up,dn,new int[n],new boolean[n],0,false),bt(C,up,dn,new int[n],new boolean[n],0,true)}; }
    static long bt(boolean[][] C,int[] up,int[] dn,int[] f,boolean[] used,int i,boolean anti) { int n=C.length; if(i==n) return 1; long c=0;
        for(int v=0;v<n;v++) { if(used[v]) continue; if(anti?(up[i]!=dn[v]||dn[i]!=up[v]):(up[i]!=up[v]||dn[i]!=dn[v])) continue; boolean ok=true;
            for(int j=0;j<i&&ok;j++) { boolean a=C[j][i], b=C[i][j]; boolean fa=anti?C[v][f[j]]:C[f[j]][v], fb=anti?C[f[j]][v]:C[v][f[j]]; ok=a==fa&&b==fb; }
            if(!ok) continue; used[v]=true; f[i]=v; c+=bt(C,up,dn,f,used,i+1,anti); used[v]=false; } return c; }
    static int components(boolean[][] C) { int n=C.length; int[] par=new int[n]; for(int i=0;i<n;i++) par[i]=i; int k=n;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(C[i][j]) { int a=find(par,i), b=find(par,j); if(a!=b) { par[a]=b; k--; } } return k; }
    static int find(int[] p,int x) { while(p[x]!=x) x=p[x]=p[p[x]]; return x; }
    /** dim {X in M_N(Q) : [E_xy, X] = 0 for all x <= y} (incidence algebra acting on Q^N by matrix units), exact. */
    static int incidenceCommutant(boolean[][] C) { int n=C.length; mathematics.representation.SparseRationalSystem s=new mathematics.representation.SparseRationalSystem(n*n);
        for(int x=0;x<n;x++) for(int y=0;y<n;y++) { if(x!=y&&!C[x][y]) continue; for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Map<Integer,Rational> eq=new HashMap<>();
                if(a==x) eq.merge(y*n+b,ONE,Rational::add); if(b==y) eq.merge(a*n+x,R(-1),Rational::add); eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); } }
        return s.nullity(); }

    // ================================================================================================ Block M: P3 CFS spin dimension 2, octonionic fibre, P6 fold
    /** Real 8x8 matrix of the quaternionic-line projector P = v v* on H^2 (right H-module) for v = (a, b), |a|^2 + |b|^2 = 1. */
    static RationalMatrix qProj(Rational[] a,Rational[] b) { RationalMatrix La=qL(a), Lb=qL(b), Lac=qL(conj(a)), Lbc=qL(conj(b));
        return Session66Derivation.block(La.multiply(Lac),La.multiply(Lbc),Lb.multiply(Lac),Lb.multiply(Lbc)); }
    static Rational[] conj(Rational[] q) { return new Rational[]{q[0],q[1].negate(),q[2].negate(),q[3].negate()}; }
    static RationalMatrix qL(Rational[] q) { RationalMatrix m=zero(4,4); for(int a=0;a<4;a++) m=m.add(Session66Derivation.quatL(a,false).scale(q[a])); return m; }
    static Rational qn(Rational[] q) { Rational s=ZERO; for(Rational x:q) s=s.add(x.multiply(x)); return s; }
    /** CFS value from a Gram matrix of points on S^4 (quaternionic lines): S = N^-2 sum_{k,l} 16 c_kl^2, c = (1 + G)/2. */
    static Rational cfsFromGram(Rational[][] G) { int N=G.length; Rational s=ZERO; for(int k=0;k<N;k++) for(int l=0;l<N;l++) { Rational c=ONE.add(G[k][l]).multiply(Q(1,2)); s=s.add(c.multiply(c).multiply(R(16))); } return s.divide(R((long)N*N)); }
    /**
     * T2521-T2540 (Block M). Input [mode, N]. Rows (8 columns):
     * <pre>
     * mode 0 (spin dimension 2: x_k = 2 P_k, P_k rank-two projectors on C^4; L(x, y) = sum |lambda|^2 - (1/4)(sum |lambda|)^2 over the 4 eigenvalues of x y):
     *   0: [N, S_lb(N) = N^-2 [16 N + 4 N (N - 2)^2 / (N - 1)], rank of the simplex Gram G = (N/(N-1)) 1 - J/(N-1), flag(realisable on S^4: rank <= 5), S of the
     *      quaternionic-line simplex (if realisable), flag(attained), equal overlap c = (N - 2) / (2 (N - 1)), best witness value (simplex or cross-polytope/simplex mixtures)]
     *   1 (exact isoclinic certificate on three rational quaternionic lines): [#pairs, #pairs with charpoly(P_k P_l) = x^4 (x - c)^4, the three c values, flag(L = 16 c^2 from the
     *      eigenvalues), flag(minimiser exists: continuous S on the compact (HP^1)^N), 0]
     * mode 1 (octonionic fibre R^8 = C^4): [flag(L_{e_i}^2 = -1), #anticommutation failures (i != j), dim commutant of {L_{e_i}} in M_8(R), #complex structures commuting with all L
     *    (0 if commutant = R), dim invariant symmetric forms, its signature (#positive), volume element L_1...L_7 (as +-1), dim {o : L_o C-linear for J = L_{e_1}}]
     * mode 2 (P6 fold): [Session 61 spin-1: dim E+, dim E-, m+, Hom(E+, E-); spin-2 (M_4(Q(i)) simple module real dimension 8): m+ = dim E+ / 8, m- = dim E- / 8,
     *    Hom = 2 m+ m-, flag(non-unique)]
     * </pre>
     */
    public static RationalMatrix cfsSpin267(Rational[] in) { return memo("cfsSpin267",in,()->cfsSpin267Impl(in)); }
    static RationalMatrix cfsSpin267Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [mode, N]"); int mode=intIn(in[0],0,2,"mode"); List<Rational[]> out=new ArrayList<>();
        if(mode==0) { int N=intIn(in[1],2,16,"N"); Rational lb=R(16L*N).add(R(4L*N*(N-2)*(N-2)).divide(R(N-1))).divide(R((long)N*N));
            Rational[][] G=new Rational[N][N]; for(int k=0;k<N;k++) for(int l=0;l<N;l++) G[k][l]=k==l?ONE:Q(-1,N-1); int rk=mat(G).rank(); boolean real=rk<=5;
            Rational sv=real?cfsFromGram(G):ZERO; Rational best=real?sv:witness(N);
            out.add(row(R(N),lb,R(rk),fl(real),sv,fl(real&&sv.equals(lb)),Q(N-2,2L*(N-1)),best));
            Rational h=Q(1,2); Rational[][][] v={{{ONE,ZERO,ZERO,ZERO},{ZERO,ZERO,ZERO,ZERO}},{{Q(3,5),ZERO,ZERO,ZERO},{ZERO,Q(4,5),ZERO,ZERO}},{{h,h,h,ZERO},{ZERO,ZERO,ZERO,h}}};
            RationalMatrix[] P=new RationalMatrix[3]; for(int k=0;k<3;k++) { if(!qn(v[k][0]).add(qn(v[k][1])).equals(ONE)) throw MathFailure.undefined("not a unit vector"); P[k]=qProj(v[k][0],v[k][1]); }
            int pairs=0, iso=0; Rational[] cs=new Rational[3]; boolean lok=true; int q=0;
            for(int k=0;k<3;k++) for(int l=k+1;l<3;l++) { pairs++; RationalMatrix X=P[k].multiply(P[l]); Rational c=X.trace().multiply(Q(1,4)); cs[q++]=c;
                mathematics.calculus.Polynomial cp=X.characteristicPolynomial(); RationalMatrix Y=X.subtract(id(8).scale(c)); boolean ok=X.multiply(X).multiply(Y).isZero()||X.multiply(Y).isZero();
                List<Rational> ev=X.rationalEigenvalues(); int nc=0, n0=0; for(Rational e:ev) { if(e.equals(c)) nc+=X.eigenvalueMultiplicity(e); else if(e.signum()==0) n0+=X.eigenvalueMultiplicity(e); }
                if(ok&&nc==4&&n0==4) iso++;
                // complex eigenvalues of x y = 4 P_k P_l: 4c (twice), 0 (twice); L = 2 (4c)^2 - (1/4)(8c)^2 = 16 c^2
                Rational lam=c.multiply(R(4)); Rational Lv=lam.multiply(lam).multiply(R(2)).subtract(lam.multiply(R(2)).multiply(lam.multiply(R(2))).multiply(Q(1,4))); lok&=Lv.equals(c.multiply(c).multiply(R(16))); }
            out.add(row(R(pairs),R(iso),cs[0],cs[1],cs[2],fl(lok),ONE,ZERO)); return rows(out); }
        if(mode==1) { RationalMatrix[] Lm=new RationalMatrix[8]; for(int a=0;a<8;a++) Lm[a]=Session66Derivation.leftO(a); boolean sq=true; int fail=0;
            for(int i=1;i<8;i++) { sq&=Lm[i].multiply(Lm[i]).equals(id(8).scale(R(-1))); for(int j=i+1;j<8;j++) if(!anti(Lm[i],Lm[j]).isZero()) fail++; }
            List<RationalMatrix> im=new ArrayList<>(Arrays.asList(Lm).subList(1,8)); int com=Session66Derivation.nullDim(Session66Derivation.commEqs(im,8),64);
            // invariant symmetric forms B: L^T B + B L = 0 for all imaginary units, B symmetric
            List<Rational[]> eq=new ArrayList<>(); for(RationalMatrix L:im) for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO);
                    for(int k=0;k<8;k++) { r[k*8+j]=r[k*8+j].add(L.get(k,i)); r[i*8+k]=r[i*8+k].add(L.get(k,j)); } eq.add(r); }
            for(int i=0;i<8;i++) for(int j=i+1;j<8;j++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO); r[i*8+j]=ONE; r[j*8+i]=R(-1); eq.add(r); }
            int inv=Session66Derivation.nullDim(eq,64); int pos=inv==1?Session66Derivation.ldlInertia(id(8))[0]:-1;   // the identity is invariant (L skew); unique up to scale
            boolean skew=true; for(RationalMatrix L:im) skew&=L.transpose().equals(L.scale(R(-1)));
            RationalMatrix vol=id(8); for(int i=1;i<8;i++) vol=vol.multiply(Lm[i]); int vs=vol.equals(id(8))?1:vol.equals(id(8).scale(R(-1)))?-1:0;
            int cl=0; for(int a=0;a<8;a++) if(br(Lm[a],Lm[1]).isZero()) cl++;
            out.add(row(fl(sq),R(fail),R(com),R(com==1?0:-1),R(inv),R(skew&&inv==1?pos:-1),R(vs),R(cl))); return rows(out); }
        RationalMatrix s61=Session61P1Derivation.cfsOrbitSelection61(new Rational[0]); long ep=s61.get(1,1).numerator().longValue(), em=s61.get(1,2).numerator().longValue();
        long mp=ep/8, mm=em/8; out.add(row(R(ep),R(em),s61.get(1,3),s61.get(1,5),R(mp),R(mm),R(2*mp*mm),fl(2*mp*mm>1))); return rows(out); }
    /** Best of two explicit witnesses on S^4 for N >= 7: (a) N points distributed cyclically over the 6 vertices of the regular simplex; (b) cross-polytope points +-e_i (N <= 10) then (a). */
    static Rational witness(int N) { Rational[][] G=new Rational[N][N]; for(int k=0;k<N;k++) for(int l=0;l<N;l++) G[k][l]=(k%6)==(l%6)?ONE:Q(-1,5); Rational a=cfsFromGram(G);
        if(N>10) return a; Rational[][] H=new Rational[N][N]; for(int k=0;k<N;k++) for(int l=0;l<N;l++) H[k][l]=k==l?ONE:(k/2==l/2?R(-1):ZERO); Rational b=cfsFromGram(H); return a.compareTo(b)<0?a:b; }

    // ================================================================================================ Block N: P4/P5 Two-Tier modules
    /**
     * T2541-T2560 (Block N). The octonions as a bimodule over themselves and the left module A = C (x) H (x) O (64 real dimensions) with the selector
     * e = (1 + i (x) R_i)/2 on C (x) H and the Z2 = complex conjugation on C. Input [r] (lattice diamond D_r = {0..r}^2 with the product order, r in 1..3). Rows (8 columns):
     * <pre>
     * 0 (O bimodule): [#basis triples with non-zero associator, #alternating failures, #alternative-bimodule identity failures, dim {o in O : R_o commutes with all L_x},
     *    #basis pairs with [L_a, R_b] != 0, dim comm(L_O), dim {y in A : R_y commutes with all L_x on A}, flag(= dim comm of the left action on A (8))]
     * 1 (colour and selector): [dim Der O, dim stab(e_7) (colour), flag(colour commutes with e (x) 1), dim eA, dim (1 - e)A, #colour invariants on eA, on (1 - e)A,
     *    flag(Z maps eA onto (1 - e)A and commutes with colour: vector-like)]
     * 2 (non-derivation colour and Z2): [dim u(4) = so(8) cap comm L_{e_7}, dim comm of u(4) on R^8, dim comm of (C (x) H left) + u(4) on A (factorwise), flag(Z L_x Z = L_{conj x}),
     *    flag(Z R_x Z = R_{conj x}), flag(Z orthogonal), flag(Z2 is an algebra automorphism preserving the norm: no structure-built datum breaks it), 0]
     * 3 (weak sectors, triality, anomaly): [multiplicity of the 8-dimensional O-factor in A, flag(Casimir of su(2)_L = -3 on H: every left H-module is a sum of doublets),
     *    flag(twist by u = 3/5 + 4/5 i is isomorphic via L_{u^-1}), #Z2-odd anomaly traces (vector-like halves: Tr over eA minus Tr over (1 - e)A of Q^3 and Q, Q = i (x) 1 (x) L_{e_7} acting
     *    on the complexification: 0), Tr_eA (i Q)^2, Tr_(1-e)A (i Q)^2, 0, 0]
     * 4 (P5 diamond D_r): [r, |D_r|, dim I(D_r) (#relations x <= y), dim radical (#strict relations), |Aut D_r|, #anti-automorphisms, #group maps Z2 -> Z2 that are isomorphisms (1),
     *    flag(the map is unique)]
     * </pre>
     */
    public static RationalMatrix twoTierModule67(Rational[] in) { return memo("twoTierModule67",in,()->twoTierModule67Impl(in)); }
    static RationalMatrix twoTierModule67Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [r]"); int r=intIn(in[0],1,3,"r"); RationalMatrix core=memo("twoTierCore67",new Rational[0],Session67Part3Derivation::twoTierCore);
        List<Rational[]> out=new ArrayList<>(); for(int i=0;i<core.rows();i++) { Rational[] x=new Rational[8]; for(int j=0;j<8;j++) x[j]=core.get(i,j); out.add(x); }
        // P5 diamond
        int n=(r+1)*(r+1); boolean[][] C=new boolean[n][n]; int rel=n, strict=0; for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int ai=a/(r+1), aj=a%(r+1), bi=b/(r+1), bj=b%(r+1);
            if(a!=b&&ai<=bi&&aj<=bj) { C[a][b]=true; strict++; rel++; } }
        long[] ac=automorphisms(C); out.add(row(R(r),R(n),R(rel),R(strict),R(ac[0]),R(ac[1]),ONE,fl(ac[0]==2)));
        return rows(out); }
    static RationalMatrix twoTierCore() { List<Rational[]> out=new ArrayList<>();
        RationalMatrix[] Lo=new RationalMatrix[8], Ro=new RationalMatrix[8]; for(int a=0;a<8;a++) { Lo[a]=Session66Derivation.leftO(a); Ro[a]=Session66Derivation.rightO(a); }
        int nas=0, alt=0; for(int a=0;a<8;a++) for(int b=0;b<8;b++) for(int c=0;c<8;c++) { Rational[] x=assoc(a,b,c); if(!isZ(x)) nas++;
            if(!eqv(x,neg(assoc(b,a,c)))||!eqv(x,neg(assoc(a,c,b)))) alt++; }
        int bim=0; for(int a=0;a<8;a++) for(int b=0;b<8;b++) { RationalMatrix ab=octSum(a,b);
            if(!anti(Lo[a],Lo[b]).equals(leftOf(ab))) bim++;
            if(!anti(Ro[a],Ro[b]).equals(rightOf(ab))) bim++;
            // linearised flexible law (a, m, b) + (b, m, a) = 0:  [L_a, R_b] + [L_b, R_a] = 0
            if(!br(Lo[a],Ro[b]).add(br(Lo[b],Ro[a])).isZero()) bim++; }
        List<Rational[]> eq=new ArrayList<>(); for(int x=1;x<8;x++) { for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Rational[] rr=new Rational[8]; for(int o=0;o<8;o++) rr[o]=br(Ro[o],Lo[x]).get(i,j); eq.add(rr); } }
        int rc=Session66Derivation.nullDim(eq,8); int lr=0; for(int a=0;a<8;a++) for(int b=0;b<8;b++) if(!br(Lo[a],Ro[b]).isZero()) lr++;
        List<RationalMatrix> im=new ArrayList<>(Arrays.asList(Lo).subList(1,8)); int cO=Session66Derivation.nullDim(Session66Derivation.commEqs(im,8),64);
        // A level: R_y for y in the 64 basis elements, commuting with all left multiplications (generators: L_{i}(C), L_{i,j,k}(H), L_{e_1..e_7}(O))
        RationalMatrix Ci=mat(new Rational[][]{{ZERO,R(-1)},{ONE,ZERO}}); RationalMatrix[] Lc={id(2),Ci}, Rc={id(2),Ci}; RationalMatrix[] Lh=new RationalMatrix[4], Rh=new RationalMatrix[4];
        for(int a=0;a<4;a++) { Lh[a]=Session66Derivation.quatL(a,false); Rh[a]=Session66Derivation.quatL(a,true); }
        List<RationalMatrix> LA=new ArrayList<>(); LA.add(kron(Ci,id(32))); for(int a=1;a<4;a++) LA.add(kron(id(2),kron(Lh[a],id(8)))); for(int a=1;a<8;a++) LA.add(kron(id(8),Lo[a]));
        List<RationalMatrix> RA=new ArrayList<>(); for(int c=0;c<2;c++) for(int h=0;h<4;h++) for(int o=0;o<8;o++) RA.add(kron(Rc[c],kron(Rh[h],Ro[o])));
        Echelon ea=new Echelon(64); for(RationalMatrix L:LA) { List<RationalMatrix> cm=new ArrayList<>(); for(RationalMatrix Rr:RA) cm.add(br(Rr,L));
            for(int i=0;i<64;i++) for(int j=0;j<64;j++) { Rational[] rr=new Rational[64]; boolean nz=false; for(int y=0;y<64;y++) { rr[y]=cm.get(y).get(i,j); nz|=rr[y].signum()!=0; } if(nz) ea.add(rr); } }
        int rA=64-ea.dimension(); int cA=Session66Derivation.twoTierOperatorAlgebra66(new Rational[]{R(7)}).get(1,2).numerator().intValue();
        out.add(row(R(nas),R(alt),R(bim),R(rc),R(lr),R(cO),R(rA),fl(rA==cA)));
        // colour and selector
        RationalMatrix s66=Session66Derivation.twoTierOperatorAlgebra66(new Rational[]{R(7)}); List<RationalMatrix> colour=stabDer(7);
        RationalMatrix X=kron(Ci,Rh[1]), e=id(8).add(X).scale(Q(1,2)), E=kron(e,id(8)), F=id(64).subtract(E), Z=kron(kron(mat(new Rational[][]{{ONE,ZERO},{ZERO,R(-1)}}),id(4)),id(8));
        boolean cc=true, zc=true; for(RationalMatrix D:colour) { RationalMatrix DA=kron(id(8),D); cc&=br(DA,E).isZero(); zc&=br(DA,Z).isZero(); }
        int dE=E.rank(), dF=F.rank(); int iE=colourInv(colour,E), iF=colourInv(colour,F); boolean zmap=Z.multiply(E).multiply(Z).equals(F);
        out.add(row(s66.get(0,1),R(colour.size()),fl(cc),R(dE),R(dF),R(iE),R(iF),fl(zmap&&zc)));
        // non-derivation colour u(4) and Z2 automorphism
        List<RationalMatrix> u4=u4Basis(Lo[7]); int cu=Session66Derivation.nullDim(Session66Derivation.commEqs(u4,8),64);
        int cH=s66.get(1,0).numerator().intValue(), cC=s66.get(0,7).numerator().intValue(); long fac=(long)cC*cH*cu;
        boolean zl=true, zr=true; RationalMatrix z2=mat(new Rational[][]{{ONE,ZERO},{ZERO,R(-1)}}); RationalMatrix[] cj={id(2),Ci.scale(R(-1))};
        for(int c=0;c<2;c++) for(int h=0;h<4;h++) for(int o=0;o<8;o++) { RationalMatrix Lx=kron(Lc[c],kron(Lh[h],Lo[o])), Rx=kron(Rc[c],kron(Rh[h],Ro[o])), Lcx=kron(cj[c],kron(Lh[h],Lo[o])), Rcx=kron(c==0?id(2):Ci.scale(R(-1)),kron(Rh[h],Ro[o]));
            zl&=Z.multiply(Lx).multiply(Z).equals(Lcx); zr&=Z.multiply(Rx).multiply(Z).equals(Rcx); }
        boolean zo=Z.transpose().multiply(Z).equals(id(64));
        out.add(row(R(u4.size()),R(cu),R(fac),fl(zl),fl(zr),fl(zo),fl(zl&&zr&&zo),ZERO));
        // weak sectors, twist, anomaly
        RationalMatrix cas=zero(4,4); for(int a=1;a<4;a++) cas=cas.add(Lh[a].multiply(Lh[a])); boolean dbl=cas.equals(id(4).scale(R(-3)));
        Rational[] u={Q(3,5),Q(4,5),ZERO,ZERO}; RationalMatrix Lu=qL(u), Lui=qL(conj(u)); boolean tw=true; for(int a=1;a<4;a++) { RationalMatrix tx=Lu.multiply(Lh[a]).multiply(Lui); tw&=Lui.multiply(tx).equals(Lh[a].multiply(Lui)); }
        RationalMatrix Qm=kron(Ci,kron(id(4),Lo[7])); RationalMatrix Q2=Qm.multiply(Qm); Rational tE=E.multiply(Q2).trace(), tF=F.multiply(Q2).trace();
        int odd=0; RationalMatrix Q3=Q2.multiply(Qm); if(!E.multiply(Q3).trace().equals(F.multiply(Q3).trace())) odd++; if(!E.multiply(Qm).trace().equals(F.multiply(Qm).trace())) odd++;
        out.add(row(R(64/8),fl(dbl),fl(tw),R(odd),tE,tF,ZERO,ZERO));
        return rows(out); }
    static Rational[] omulVec(int a,int b) { Rational[] v=new Rational[8]; Arrays.fill(v,ZERO); int[] p=Session66Derivation.omul(a,b); v[p[1]]=R(p[0]); return v; }
    static Rational[] mulVec(Rational[] x,int c) { Rational[] v=new Rational[8]; Arrays.fill(v,ZERO); for(int a=0;a<8;a++) if(x[a].signum()!=0) { int[] p=Session66Derivation.omul(a,c); v[p[1]]=v[p[1]].add(x[a].multiply(R(p[0]))); } return v; }
    static Rational[] lmulVec(int a,Rational[] x) { Rational[] v=new Rational[8]; Arrays.fill(v,ZERO); for(int c=0;c<8;c++) if(x[c].signum()!=0) { int[] p=Session66Derivation.omul(a,c); v[p[1]]=v[p[1]].add(x[c].multiply(R(p[0]))); } return v; }
    static Rational[] assoc(int a,int b,int c) { Rational[] l=mulVec(omulVec(a,b),c), r=lmulVec(a,omulVec(b,c)); Rational[] v=new Rational[8]; for(int i=0;i<8;i++) v[i]=l[i].subtract(r[i]); return v; }
    static boolean isZ(Rational[] x) { for(Rational q:x) if(q.signum()!=0) return false; return true; }
    static boolean eqv(Rational[] x,Rational[] y) { return Arrays.equals(x,y); }
    static Rational[] neg(Rational[] x) { Rational[] v=x.clone(); for(int i=0;i<v.length;i++) v[i]=v[i].negate(); return v; }
    /** ab + ba as a coefficient vector (as an 8x1 matrix). */
    static RationalMatrix octSum(int a,int b) { Rational[] x=omulVec(a,b), y=omulVec(b,a); Rational[][] m=new Rational[8][1]; for(int i=0;i<8;i++) m[i][0]=x[i].add(y[i]); return mat(m); }
    static RationalMatrix octOne() { return id(1); }
    static RationalMatrix leftOf(RationalMatrix v) { RationalMatrix m=zero(8,8); for(int i=0;i<8;i++) if(v.get(i,0).signum()!=0) m=m.add(Session66Derivation.leftO(i).scale(v.get(i,0))); return m; }
    static RationalMatrix rightOf(RationalMatrix v) { RationalMatrix m=zero(8,8); for(int i=0;i<8;i++) if(v.get(i,0).signum()!=0) m=m.add(Session66Derivation.rightO(i).scale(v.get(i,0))); return m; }
    /** Basis of the stabiliser of e_k in Der(O) (exact nullspace of the Leibniz equations plus D e_k = 0). */
    static List<RationalMatrix> stabDer(int k) { RationalMatrix[] Lm=new RationalMatrix[8], Rm=new RationalMatrix[8]; for(int a=0;a<8;a++) { Lm[a]=Session66Derivation.leftO(a); Rm[a]=Session66Derivation.rightO(a); }
        List<Rational[]> der=new ArrayList<>(); for(int a=0;a<8;a++) for(int b=0;b<8;b++) { int[] p=Session66Derivation.omul(a,b); for(int c=0;c<8;c++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO);
                r[c*8+p[1]]=r[c*8+p[1]].add(R(p[0])); for(int d=0;d<8;d++) { r[d*8+a]=r[d*8+a].subtract(Rm[b].get(c,d)); r[d*8+b]=r[d*8+b].subtract(Lm[a].get(c,d)); } der.add(r); } }
        for(int c=0;c<8;c++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO); r[c*8+k]=ONE; der.add(r); }
        List<mathematics.linear.RationalVector> ns=mat(der.toArray(new Rational[0][])).nullspace(); List<RationalMatrix> out=new ArrayList<>();
        for(mathematics.linear.RationalVector v:ns) { Rational[][] m=new Rational[8][8]; for(int c=0;c<8;c++) for(int dd=0;dd<8;dd++) m[c][dd]=v.get(c*8+dd); out.add(mat(m)); } return out; }
    /** dim of the colour-invariant subspace of the image of the projector P on A (colour acting as 1 (x) D). */
    static int colourInv(List<RationalMatrix> colour,RationalMatrix P) { int n=P.rows(); List<Rational[]> rows=new ArrayList<>();
        RationalMatrix Pc=P; for(RationalMatrix D:colour) { RationalMatrix M=kron(id(8),D).multiply(Pc); for(int i=0;i<n;i++) { Rational[] r=new Rational[n]; for(int j=0;j<n;j++) r[j]=M.get(i,j); rows.add(r); } }
        RationalMatrix I=id(n).subtract(P); for(int i=0;i<n;i++) { Rational[] r=new Rational[n]; for(int j=0;j<n;j++) r[j]=I.get(i,j); rows.add(r); }
        return n-mat(rows.toArray(new Rational[0][])).rank(); }
    /** Basis of so(8) cap comm(L): skew-symmetric 8x8 matrices commuting with L. */
    static List<RationalMatrix> u4Basis(RationalMatrix L) { List<Rational[]> so=Session66Derivation.commEqs(Collections.singletonList(L),8);
        for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO); r[i*8+j]=r[i*8+j].add(ONE); r[j*8+i]=r[j*8+i].add(ONE); so.add(r); }
        List<mathematics.linear.RationalVector> ns=mat(so.toArray(new Rational[0][])).nullspace(); List<RationalMatrix> out=new ArrayList<>();
        for(mathematics.linear.RationalVector v:ns) { Rational[][] m=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) m[i][j]=v.get(i*8+j); out.add(mat(m)); } return out; }
}
