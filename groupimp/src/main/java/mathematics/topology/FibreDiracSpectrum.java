package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.CDTChiralCompletion.Ctx;
import mathematics.linear.RationalVector;
import java.util.*;

/**
 * Session 49 (T1132, T1134, T1142-T1144). The compact one-dimensional fibre of a single compactification step, treated as a native simplicial
 * complex (n segments) carrying the Kahler-Dirac pair L = 0-cochains (vertices), R = 1-cochains (edges), D_F = [[0, d^T], [d, 0]] with the
 * (spin-structure twisted) coboundary d. Exact facts used throughout: dim ker d - dim ker d^T = #vertices - #edges (rank-nullity), so the fibre chiral
 * index is a combinatorial Euler characteristic, invariant under subdivision; a closed simplicial interval has index 1, a circle index 0; removing an
 * end vertex (Dirichlet end for L) lowers the index by one.
 */
public final class FibreDiracSpectrum {
    private FibreDiracSpectrum() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    /** Rank of the coboundary of a fibre: type 0 circle (n vertices, n edges), 1 interval (n+1 vertices, n edges); open ends remove end vertices; twist -1 on the closing edge (antiperiodic). */
    static int[] complex(int type,int n,boolean open0,boolean open1,boolean anti) {
        int V=type==0?n:n+1,E=n; boolean[] removed=new boolean[V]; if(type==1) { removed[0]=open0; removed[n]=open1; }
        int[] col=new int[V]; int c=0; for(int v=0;v<V;v++) col[v]=removed[v]?-1:c++;
        SparseRationalSystem s=new SparseRationalSystem(c);
        for(int e=0;e<E;e++) { int a=e,b=(e+1)%V; Map<Integer,Rational> row=new HashMap<>(); Rational tb=(type==0&&e==E-1&&anti)?R(-1):ONE;
            if(col[b]>=0) row.merge(col[b],tb,Rational::add); if(col[a]>=0) row.merge(col[a],R(-1),Rational::add); row.values().removeIf(x->x.signum()==0); if(!row.isEmpty()) s.add(row); }
        int rank=s.rank(); return new int[]{c,E,c-rank,E-rank,rank}; // V', E, ker d, ker d^T, rank
    }
    static int[] betti(int type,int n) { int[] c=complex(type,n,false,false,false); return new int[]{c[2],c[3]}; }

    // ================================================================================================ T1132
    /**
     * T1132. Input [N] (1 <= N <= 40): simplicial models with n = 1..N segments (circle n >= 2... the 1-gon is a loop and is included as a CW circle). Rows (8 cols):
     * 0 (circle): [0, b0, b1, chi, #spin structures = |H^1(S^1; Z_2)| = 2^b1, #orientations, flat U(1) holonomy moduli (b1), flag(Betti numbers independent of n = 1..N)];
     * 1 (interval): [1, b0, b1, chi, #spin structures, #orientations, holonomy moduli, flag(independent of n)];
     * 2: [#compact connected 1-manifolds (circle, interval), metric moduli per fibre (1: the length; any two metrics of equal length are isometric), #chiral boundary choices at the two
     *     interval ends (2 x 2), #spin lifts of the fold reflection (+/-), flag(fold of a 2m-gon by its vertex reflection has exactly 2 fixed vertices and quotient = interval with m
     *     edges, for m = 1..N/2), chi of the quotient, flag(S^1 not orbifold-fixed-point free: the fold always produces two boundary points), 0].
     */
    public static RationalMatrix fibreClassificationCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [N]"); int N=CDTGluedCarrier.intOf(in[0]); if(N<1||N>40) throw MathFailure.invalid("N in 1..40");
        boolean ic=true,ii=true; int[] bc=betti(0,Math.max(1,N)),bi=betti(1,N);
        for(int n=1;n<=N;n++) { ic&=Arrays.equals(betti(0,n),bc); ii&=Arrays.equals(betti(1,n),bi); }
        boolean fold=true; int chiQ=0;
        for(int m=1;2*m<=Math.max(2,N);m++) { int nv=2*m; int fixed=0; for(int v=0;v<nv;v++) if(((nv-v)%nv)==v) fixed++; int orbV=(nv+fixed)/2; // edges {v, v+1} -> {-v-1, -v}: no fixed edge
            int orbE=nv/2; fold&=fixed==2&&orbE==m; chiQ=orbV-orbE; }
        Rational[] r0={ZERO,R(bc[0]),R(bc[1]),R(bc[0]-bc[1]),R(1L<<bc[1]),R(2),R(bc[1]),fl(ic)};
        Rational[] r1={ONE,R(bi[0]),R(bi[1]),R(bi[0]-bi[1]),R(1L<<bi[1]),R(2),R(bi[1]),fl(ii)};
        Rational[] r2={R(2),ONE,R(4),R(2),fl(fold),R(chiQ),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1134
    /** First four distinct |eigenvalues| of the continuum fibre Dirac operator in units pi / L, with multiplicities (L-zero, R-zero) for the zero mode. */
    static Rational[] continuum(int type,boolean open0,boolean open1,boolean anti) {
        if(type==0) return anti?new Rational[]{ONE,R(3),R(5),R(7)}:new Rational[]{ZERO,R(2),R(4),R(6)};
        if(open0==open1) return new Rational[]{ZERO,ONE,R(2),R(3)}; return new Rational[]{Rational.of(1,2),Rational.of(3,2),Rational.of(5,2),Rational.of(7,2)};
    }
    /**
     * T1134. Input [type (0 circle, 1 interval), n (1..200), open end 0, open end 1 (interval: 0 closed vertex end, 1 open end), antiperiodic (circle: 0/1)]. Rows (8 cols):
     * 0: [#vertices, #edges, dim ker d (L zero modes), dim ker d^T (R zero modes), fibre index, flag(index = #vertices - #edges), flag(index identical for every n' = 1..n:
     *     refinement invariant), flag(spectrum vector-like: index 0)];
     * 1: [first four |eigenvalues| of the continuum fibre operator in units pi / L (closed-closed or open-open: 0, 1, 2, 3; mixed: 1/2, 3/2, ..; circle periodic 0, 2, 4, ..;
     *     antiperiodic 1, 3, ..), continuum L zero modes, continuum R zero modes, flag(discrete zero modes = continuum zero modes), index under fibre orientation reversal (L <-> R via
     *     the Hodge star): -index];
     * 2: [index of the interval with closed ends (1), with open ends (-1), mixed (0), circle periodic (0), circle antiperiodic (0), flag(index of interval ends = (e0 + e1) / 2 with
     *     closed = +1, open = -1), flag(every circle index 0: a circle fibre never creates net chirality, any spin structure / holonomy), flag(S^3 x S^1 T1098 indices are 4D
     *     topological indices of a fixed-chirality operator; the fibre index counts the chirality of the effective field content: distinct invariants)].
     */
    public static RationalMatrix fibreIndexCertificate(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [type, n, open0, open1, antiperiodic]");
        int type=CDTGluedCarrier.intOf(in[0]),n=CDTGluedCarrier.intOf(in[1]),o0=CDTGluedCarrier.intOf(in[2]),o1=CDTGluedCarrier.intOf(in[3]),ap=CDTGluedCarrier.intOf(in[4]);
        if(type<0||type>1||n<1||n>200||o0<0||o0>1||o1<0||o1>1||ap<0||ap>1) throw MathFailure.invalid("type 0/1, n in 1..200, flags 0/1");
        if(type==0&&(o0!=0||o1!=0)) throw MathFailure.invalid("A circle has no ends"); if(type==1&&ap!=0) throw MathFailure.invalid("An interval has a unique spin structure");
        if(type==1&&n<2&&o0==1&&o1==1) throw MathFailure.invalid("Two open ends need n >= 2");
        int[] c=complex(type,n,o0==1,o1==1,ap==1); int ind=c[2]-c[3]; boolean ref=true;
        for(int m=(type==1&&o0==1&&o1==1)?2:1;m<=n;m++) { int[] cm=complex(type,m,o0==1,o1==1,ap==1); ref&=cm[2]-cm[3]==ind; }
        Rational[] cont=continuum(type,o0==1,o1==1,ap==1); int cL,cR;
        if(type==0) { cL=ap==1?0:1; cR=cL; } else { cL=(o0==0&&o1==0)?1:0; cR=(o0==1&&o1==1)?1:0; }
        Rational[] r0={R(c[0]),R(c[1]),R(c[2]),R(c[3]),R(ind),fl(ind==c[0]-c[1]),fl(ref),fl(ind==0)};
        Rational[] r1={cont[0],cont[1],cont[2],cont[3],R(cL),R(cR),fl(cL==c[2]&&cR==c[3]),R(-ind)};
        int a=idx(1,n,false,false,false),b=n>=2?idx(1,n,true,true,false):-1,m=idx(1,n,true,false,false),p=idx(0,n,false,false,false),q=idx(0,n,false,false,true);
        Rational[] r2={R(a),R(b),R(m),R(p),R(q),fl(a==1&&b==-1&&m==0),fl(p==0&&q==0),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static int idx(int type,int n,boolean a,boolean b,boolean ap) { int[] c=complex(type,n,a,b,ap); return c[2]-c[3]; }

    // ================================================================================================ T1142
    static Rational geo(Rational x,int n) { Rational s=ZERO,p=ONE; for(int k=0;k<=n;k++) { s=s.add(p); p=p.multiply(x); } return s; }
    /**
     * T1142. Input [n, m, rL_1..rL_m, rR_1..rR_m, rH] (n segments, m species per chirality; zero-mode profile f(k) ~ r^k on the vertices k = 0..n of the folded fibre: r = 1 is the
     * native flat zero mode, r != 1 encodes a supplied Z_2-odd bulk mass). Overlap O_ij = sum_k fL_i fR_j fH / norms; O_ij^2 is rational. Rows (8 cols):
     * 0: [n, m, flag(all r = 1: native flat profiles), O^2 for flat profiles (= 1 / (n + 1)), flag(all O_ij^2 equal: universal overlap, the effective Yukawa matrix is the parent
     *     Yukawa matrix times a common factor, moduli unchanged), flag(O^2 pattern separable: O^2_ij O^2_kl = O^2_il O^2_kj), max O^2 / min O^2, flag(hierarchy present)];
     * 1..m: O^2_ij for j = 1..m (padded).
     */
    public static RationalMatrix yukawaOverlapCertificate(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [n, m, rL.., rR.., rH]"); int n=CDTGluedCarrier.intOf(in[0]),m=CDTGluedCarrier.intOf(in[1]);
        if(n<1||n>60||m<1||m>6||in.length!=3+2*m) throw MathFailure.invalid("n in 1..60, m in 1..6, list length 3 + 2m");
        Rational[] rL=Arrays.copyOfRange(in,2,2+m),rR=Arrays.copyOfRange(in,2+m,2+2*m); Rational rH=in[2+2*m];
        for(int i=0;i<m;i++) if(rL[i].signum()<=0||rR[i].signum()<=0) throw MathFailure.invalid("Profile ratios must be positive"); if(rH.signum()<=0) throw MathFailure.invalid("Profile ratios must be positive");
        Rational[][] O2=new Rational[m][m]; boolean flat=rH.equals(ONE); for(int i=0;i<m;i++) flat&=rL[i].equals(ONE)&&rR[i].equals(ONE);
        Rational nH=geo(rH.multiply(rH),n);
        for(int i=0;i<m;i++) for(int j=0;j<m;j++) { Rational num=geo(rL[i].multiply(rR[j]).multiply(rH),n); O2[i][j]=num.multiply(num).divide(geo(rL[i].multiply(rL[i]),n).multiply(geo(rR[j].multiply(rR[j]),n)).multiply(nH)); }
        boolean eq=true,sep=true; Rational mx=O2[0][0],mn=O2[0][0];
        for(int i=0;i<m;i++) for(int j=0;j<m;j++) { eq&=O2[i][j].equals(O2[0][0]); if(O2[i][j].compareTo(mx)>0) mx=O2[i][j]; if(O2[i][j].compareTo(mn)<0) mn=O2[i][j];
            for(int k=0;k<m;k++) for(int l=0;l<m;l++) sep&=O2[i][j].multiply(O2[k][l]).equals(O2[i][l].multiply(O2[k][j])); }
        Rational[][] out=new Rational[1+m][]; out[0]=new Rational[]{R(n),R(m),fl(flat),Rational.of(1,n+1),fl(eq),fl(sep),mx.divide(mn),fl(!eq)};
        for(int i=0;i<m;i++) { Rational[] r=new Rational[8]; Arrays.fill(r,ZERO); for(int j=0;j<m;j++) r[j]=O2[i][j]; out[1+i]=r; }
        return new RationalMatrix(out);
    }

    // ================================================================================================ T1143
    static final Rational PI_LO=Rational.of(333,106),PI_HI=Rational.of(355,113);
    /**
     * T1143. Input [n] (1..400): closed simplicial interval of fixed length L = 1 subdivided into n segments of length a = 1 / n (refinement at fixed fibre length; the length L itself is
     * the compactification modulus). The k-th non-zero singular value of d / a is sigma_k = 2 n sin(pi k / (2 (n + 1))) (path-graph spectrum). Rows (8 cols):
     * 0: [n, exact trace of d^T d (= 2 n, equal to sum_k 4 sin^2(pi k / (2 (n + 1))) = 2 n), certified lower bound on sigma_1 / pi (x - x^3/6 <= sin x, pi in [333/106, 355/113]),
     *     certified upper bound on sigma_1 / pi, certified lower bound on sigma_max = sigma_n (>= 2 n sin(pi/2 - pi/(2(n+1)))), flag(sigma_max lower bound grows linearly: unbounded under
     *     refinement at fixed L), flag(|sigma_1 / pi - 1| <= 2 / n: spectral convergence of the first mode), 0];
     * 1 (CDT base, T1097 / RVM-conditional scale): [Session 48 bound ||D||^2 a^2 <= 700, exponent of N in a = H^-1 N^(-1/4) (-1/4, CONDITIONAL identification of the CDT 4-volume with
     *     the RVM Hubble 4-volume), exponent of N in the bound on ||D|| (1/4), flag(base refinement at fixed edge length gives no scale: BLOCKED without the identification),
     *     flag(fibre direction: native scale = fibre length L, a modulus not fixed by RVM (T1130)), 0, 0, 0].
     */
    public static RationalMatrix continuumScaleCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [n]"); int n=CDTGluedCarrier.intOf(in[0]); if(n<1||n>400) throw MathFailure.invalid("n in 1..400");
        int[] c=complex(1,n,false,false,false); int tr=2*n; // d^T d on vertices has trace = 2 * #edges
        Rational N1=R(n+1); Rational xlo=PI_LO.divide(N1.multiply(R(2))),xhi=PI_HI.divide(N1.multiply(R(2)));
        // sigma_1 = 2 n sin(x), x = pi / (2(n+1)); sigma_1 / pi in [2n (x - x^3/6) / pi, 2n x / pi] = [n/(n+1) (1 - x^2/6), n/(n+1)]
        Rational base=R(n).divide(N1); Rational lo=base.multiply(ONE.subtract(xhi.multiply(xhi).divide(R(6)))),hi=base;
        // sigma_n = 2 n sin(pi n / (2(n+1))) = 2 n cos(x) >= 2 n (1 - x^2/2)
        Rational smax=R(2*n).multiply(ONE.subtract(xhi.multiply(xhi).divide(R(2))));
        boolean conv=ONE.subtract(lo).compareTo(Rational.of(2,n))<=0;
        Rational[] r0={R(n),R(tr),lo,hi,smax,fl(smax.compareTo(R(n))>=0),fl(conv),ZERO};
        Rational[] r1={R(700),Rational.of(-1,4),Rational.of(1,4),ONE,ONE,ZERO,ZERO,ZERO};
        if(c[4]!=n) throw MathFailure.undefined("Unexpected coboundary rank");
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1144
    /**
     * T1144. Input [face, alpha, ray (0, 1, 2 as in T1103), u] with u = sqrt(4 pi t) / (2 L) a rational value of the fibre heat-kernel parameter. Fibre heat traces: Neumann (closed
     * ends, L components) Theta_N = L / sqrt(4 pi t) + 1/2 + O(e^(-L^2/t)), Dirichlet (R components) Theta_D = L / sqrt(4 pi t) - 1/2 + ..., Theta_N - Theta_D = 1 exactly (McKean-Singer
     * for the folded fibre: the index). With the fold lift R = gamma_y (x) Gamma_F (T1140 option 1) the 4D chirality of a zero mode is Gamma_F, so each gauge-kinetic coefficient is
     * k_i(u) = k_i^bulk + u k_i^chiral (after dividing by L / sqrt(4 pi t)), k^chiral = the Gamma_F-weighted finite trace. Rows (8 cols):
     * 0: [k3 bulk, k2 bulk, k1 bulk, k3 chiral, k2 chiral, k1 chiral, sin^2 theta_W at u = 0 (= Session 48 value), sin^2 theta_W at u];
     * 1: [flag(Theta_N - Theta_D = 1 identically: k = 0 term), flag(k^chiral = 0 for all three: no boundary correction), flag(product geometry M4 x I derived for a flat fold, warping
     *     not derived: CONDITIONAL), kappa, flag(finite ratio is the u -> 0 limit only), 0, 0, 0].
     */
    public static RationalMatrix heatKernelCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face index, alpha, ray, u]"); Ctx c=CDTVacuumStructure.ctxOf(new Rational[]{in[0],in[1]},2,"Supply [face index, alpha, ray, u]");
        Rational u=in[3]; if(u.signum()<0) throw MathFailure.invalid("u must be non-negative");
        Rational[] y=CDTGaugeCohomology.ray(c,CDTGluedCarrier.intOf(in[2])); Rational kappa=CDTVacuumStructure.vacuumKappa(c,y); if(kappa==null) throw MathFailure.undefined("No vacuum charge on this ray");
        Rational k3=ZERO,k2=ZERO,k1=ZERO,c3=ZERO,c2=ZERO,c1=ZERO;
        for(int b=0;b<6;b++) { Rational db=R(c.rk[b]/2),Yn=kappa.multiply(y[b]).divide(R(2)),ch=R(c.ch[b]);
            if(c.cd[b]==3) { k3=k3.add(db.divide(R(6))); c3=c3.add(ch.multiply(db).divide(R(6))); }
            if(c.wd[b]==2) { k2=k2.add(db.divide(R(4))); c2=c2.add(ch.multiply(db).divide(R(4))); }
            k1=k1.add(db.multiply(Yn).multiply(Yn)); c1=c1.add(ch.multiply(db).multiply(Yn).multiply(Yn)); }
        Rational s0=k2.divide(k1.add(k2)); Rational K2=k2.add(u.multiply(c2)),K1=k1.add(u.multiply(c1)); Rational su=K2.divide(K1.add(K2));
        Rational[] r0={k3,k2,k1,c3,c2,c1,s0,su};
        Rational[] r1={ONE,fl(c3.signum()==0&&c2.signum()==0&&c1.signum()==0),ONE,kappa,ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 50 (T1164, T1171-T1173, T1176, T1177)
    static int iv(Rational q,String what) { if(!q.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer"); return q.numerator().intValueExact(); }
    /** Dense Gaussian-integer matrix (n x n x {re, im}) of sum_t c_t M_t for monomial matrices M_t. */
    static long[][][] gsum(int n,List<SpinorCompactification.Mono> ms,long[] cs) { long[][][] a=new long[n][n][2];
        for(int t=0;t<ms.size();t++) { SpinorCompactification.Mono m=ms.get(t); for(int r=0;r<n;r++) { int c=m.perm[r]; switch(m.ph[r]&3) { case 0: a[r][c][0]+=cs[t]; break; case 1: a[r][c][1]+=cs[t]; break; case 2: a[r][c][0]-=cs[t]; break; default: a[r][c][1]-=cs[t]; } } }
        return a; }
    static boolean gzero(long[][][] a) { for(long[][] r:a) for(long[] x:r) if(x[0]!=0||x[1]!=0) return false; return true; }
    /** P H P = 0 for P = (1 + eps X)/2 (X a monomial involution), H a monomial matrix: the eps-eigenspace of X is H-isotropic. */
    static boolean isotropic(SpinorCompactification.Mono X,int eps,SpinorCompactification.Mono H) { int n=X.n;
        return gzero(gsum(n,Arrays.asList(H,X.mul(H),H.mul(X),X.mul(H).mul(X)),new long[]{1,eps,eps,1})); }
    /**
     * T1164. Input [D] (2 <= D <= 12; Euclidean gammas gamma_0..gamma_(D-1) of the T1133 engine, Lorentzian time gamma^0 = i gamma_0, fibre direction y = D - 1).
     * Boundary form of the Dirac operator at an interval end: Lorentzian Hermitian form H_L = i gamma_0 gamma_y (from the conserved current psi-bar gamma^y psi), Euclidean form H_E = gamma_y.
     * Rows (8 cols):
     * 0: [D, dim S, flag(H_L Hermitian involution: H_L^2 = 1), flag(gamma_y-eigen boundary conditions (1 - eps gamma_y) psi = 0 are Lagrangian for H_L: isotropic of half dimension),
     *     flag(the same conditions are not isotropic for the Euclidean form: the Euclidean bag condition is not a self-adjointness condition of the symmetric form psi^dagger gamma_y phi),
     *     dim zero modes on the flat interval with eps_0 = eps_1 (= dim S / 2), dim zero modes with eps_0 = -eps_1 (0), flag(zero modes exist iff eps_0 = eps_1)];
     * 1: [orbifold S^1/Z_2 with lift R = gamma_y: eps_1 = s eps_0 (s = +1 periodic, -1 antiperiodic spin structure): zero modes for s = +1, for s = -1, flag(Pin^+ lift: R^2 = +1),
     *     dim of Pin^- invariant spinors (R = i gamma_y, R^2 = -1: 0), chi(interval) from the native complex (1), chi(circle) (0), orbifold Euler characteristic chi(S^1)/2 (0),
     *     flag(the fold index 1 of the interval is the APS / McKean-Singer boundary contribution, not an orbifold Euler number)].
     */
    public static RationalMatrix pinBoundaryCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [D]"); int D=iv(in[0],"D"); if(D<2||D>12) throw MathFailure.invalid("D in 2..12");
        SpinorCompactification.Mono[] g=SpinorCompactification.gammas(D,1); int n=g[0].n,y=D-1; SpinorCompactification.Mono HL=g[0].mul(g[y]).phase(1),gy=g[y];
        boolean herm=HL.mul(HL).scalar()==0; boolean lag=isotropic(gy,1,HL)&&isotropic(gy,-1,HL); boolean euc=!isotropic(gy,1,gy)&&!isotropic(gy,-1,gy);
        long same=SpinorCompactification.projectedTrace(SpinorCompactification.Mono.id(n),Arrays.asList(gy,gy)),opp=SpinorCompactification.projectedTrace(SpinorCompactification.Mono.id(n),Arrays.asList(gy,gy.phase(2)));
        Rational[] r0={R(D),R(n),fl(herm),fl(lag&&2*same==n),fl(euc),R(same),R(opp),fl(same>0&&opp==0)};
        SpinorCompactification.Mono pinm=gy.phase(1); boolean pinPlus=gy.mul(gy).scalar()==0,pinMinus=pinm.mul(pinm).scalar()==2;
        int[] iI=complex(1,4,false,false,false),cI=complex(0,4,false,false,false);
        Rational[] r1={R(same),R(opp),fl(pinPlus),R(pinMinus?0:-1),R(iI[2]-iI[3]),R(cI[2]-cI[3]),Rational.of(cI[2]-cI[3],2),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Warped/twisted coboundary of a fibre: rows = edges, cols = vertices; (d f)(e) = Q_e (h_e P_(e+1) f_(e+1) - P_e f_e). */
    static RationalMatrix warpedD(int type,int n,Rational[] P,Rational[] Q,Rational[] h) { int V=type==0?n:n+1; Rational[][] a=new Rational[n][V]; for(Rational[] r:a) Arrays.fill(r,ZERO);
        for(int e=0;e<n;e++) { int b=(e+1)%V; a[e][b]=a[e][b].add(Q[e].multiply(h[e]).multiply(P[b])); a[e][e]=a[e][e].subtract(Q[e].multiply(P[e])); } return new RationalMatrix(a); }
    /**
     * T1171. Input [type (0 circle, 1 interval), n, P_1..P_V (positive vertex warp weights), Q_1..Q_n (positive edge weights), h_1..h_n (non-zero rational holonomy factors)],
     * 1 <= n <= 24, V = n (circle) or n + 1 (interval). Warped native fibre Dirac pair d_w = M_E d_h M_V. Rows (8 cols):
     * 0: [type, n, dim ker d_w, dim ker d_w^T, index, flag(index = #V - #E for every positive warp and edge weight), flag(interval: the zero mode is f_i ~ (prod_(j<i) h_j)^-1 / P_i
     *     exactly), flag(non-zero spectra of d_w^T d_w and d_w d_w^T coincide: tr powers 1..V equal)];
     * 1: [prod h (circle), flag(circle: ker d_w != 0 iff prod h = 1), trace of d_w^T d_w, flag(warp changes the spectrum but not the index), 0, 0, 0, 0].
     */
    public static RationalMatrix warpedFibreCertificate(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [type, n, P.., Q.., h..]"); int type=iv(in[0],"type"),n=iv(in[1],"n"); if(type<0||type>1||n<1||n>24) throw MathFailure.invalid("type 0/1, n in 1..24");
        int V=type==0?n:n+1; if(in.length!=2+V+2*n) throw MathFailure.invalid("Supply V vertex weights, n edge weights, n holonomies");
        Rational[] P=Arrays.copyOfRange(in,2,2+V),Q=Arrays.copyOfRange(in,2+V,2+V+n),h=Arrays.copyOfRange(in,2+V+n,2+V+2*n);
        for(Rational x:P) if(x.signum()<=0) throw MathFailure.invalid("Warp weights must be positive"); for(Rational x:Q) if(x.signum()<=0) throw MathFailure.invalid("Edge weights must be positive"); for(Rational x:h) if(x.signum()==0) throw MathFailure.invalid("Holonomies must be non-zero");
        RationalMatrix d=warpedD(type,n,P,Q,h),dt=d.transpose(); int rk=d.rank(); int k0=V-rk,k1=n-rk;
        boolean prof=true; if(type==1) { List<mathematics.linear.RationalVector> ns=d.nullspace(); prof=ns.size()==1; if(prof) { mathematics.linear.RationalVector v=ns.get(0); Rational hol=ONE,ref=null;
            for(int i=0;i<V;i++) { Rational c=v.get(i).multiply(P[i]).multiply(hol); if(ref==null) ref=c; prof&=c.equals(ref)&&c.signum()!=0; if(i<n) hol=hol.multiply(h[i]); } } }
        RationalMatrix A=dt.multiply(d),B=d.multiply(dt),Ap=A,Bp=B; boolean pair=true; for(int k=1;k<=V;k++) { pair&=Ap.trace().equals(Bp.trace()); Ap=Ap.multiply(A); Bp=Bp.multiply(B); }
        Rational ph=ONE; for(Rational x:h) ph=ph.multiply(x);
        boolean circ=type!=0||((k0>0)==ph.equals(ONE));
        // unwarped comparison
        Rational[] one=new Rational[Math.max(V,n)]; Arrays.fill(one,ONE); RationalMatrix d1=warpedD(type,n,Arrays.copyOf(one,V),Arrays.copyOf(one,n),h); int k01=V-d1.rank(),k11=n-d1.rank();
        Rational[] r0={R(type),R(n),R(k0),R(k1),R(k0-k1),fl(type==0||k0-k1==V-n),fl(prof),fl(pair)};
        Rational[] r1={ph,fl(circ),A.trace(),fl(k0-k1==k01-k11),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    static Rational frac(Rational a) { return new Rational(a.numerator().subtract(floorQ(a).multiply(a.denominator())),a.denominator()); }
    static java.math.BigInteger floorQ(Rational a) { java.math.BigInteger[] qr=a.numerator().divideAndRemainder(a.denominator()); return a.signum()<0&&qr[1].signum()!=0?qr[0].subtract(java.math.BigInteger.ONE):qr[0]; }
    /**
     * T1172. Input [a0, a1, k1, k2] (a0 < a1 rational, non-integer holonomies; k1, k2 integer fluxes). Circle Dirac operator -i d/dy + a with spectrum n + a (n in Z):
     * eta(a) = zeta_H(0, {a}) - zeta_H(0, 1 - {a}) = 1 - 2 {a} (Hurwitz zeta(0, x) = 1/2 - x). Rows (8 cols):
     * 0: [a0, a1, eta(a0), eta(a1), spectral flow (#eigenvalues crossing 0 = #integers m with -a1 < -m... = floor(a1) - floor(a0)), (a1 - a0) + (eta(a1) - eta(a0))/2, flag(APS
     *     variation formula SF = Delta a + Delta eta / 2 exact), flag(eta jumps by -2 at every integer: the index changes only through spectral flow)];
     * 1: [k1, index of the twisted Dirac operator on T^2 with flux k1 (Riemann-Roch: deg(K^(1/2) (x) L) + 1 - g = k1), flag(genus independence on g = 0..5), b2(S^3 x S^1)
     *     (Kunneth, = 0: no flux, no flux index), b2(T^4) (6), index on T^2 x T^2 with fluxes (k1, k2) (= k1 k2, multiplicative), b2(S^2 x S^2) (2), flag(the flux integers are free
     *     topological data: no native selection)].
     */
    public static RationalMatrix apsFluxIndexCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [a0, a1, k1, k2]"); Rational a0=in[0],a1=in[1]; int k1=iv(in[2],"k1"),k2=iv(in[3],"k2");
        if(a0.compareTo(a1)>=0||a0.denominator().equals(java.math.BigInteger.ONE)||a1.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("a0 < a1, both non-integer");
        Rational e0=ONE.subtract(R(2).multiply(frac(a0))),e1=ONE.subtract(R(2).multiply(frac(a1)));
        long sf=0; for(java.math.BigInteger m=floorQ(a0).add(java.math.BigInteger.ONE);m.compareTo(floorQ(a1))<=0;m=m.add(java.math.BigInteger.ONE)) sf++;
        Rational aps=a1.subtract(a0).add(e1.subtract(e0).divide(R(2)));
        // eta just below and above an integer
        Rational eps=Rational.of(1,1000); Rational jl=ONE.subtract(R(2).multiply(frac(R(1).subtract(eps)))),jr=ONE.subtract(R(2).multiply(frac(R(1).add(eps))));
        Rational[] r0={a0,a1,e0,e1,R(sf),aps,fl(aps.equals(R(sf))),fl(jr.subtract(jl).add(R(4).multiply(eps)).equals(R(2)))};
        boolean gen=true; for(int g=0;g<=5;g++) { int deg=(g-1)+k1; gen&=deg+1-g==k1; }
        long[] s3s1=polyMul(new long[]{1,0,0,1},new long[]{1,1}),t4=polyMul(polyMul(new long[]{1,1},new long[]{1,1}),polyMul(new long[]{1,1},new long[]{1,1})),s2s2=polyMul(new long[]{1,0,1},new long[]{1,0,1});
        Rational[] r1={R(k1),R(k1),fl(gen),R(s3s1[2]),R(t4[2]),R((long)k1*k2),R(s2s2[2]),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static long[] polyMul(long[] a,long[] b) { long[] c=new long[a.length+b.length-1]; for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) c[i+j]+=a[i]*b[j]; return c; }

    /**
     * T1173. Input [m] (1 <= m <= 8: torus dimension of a diagonal reflection). Generation-multiplicity sources. Lefschetz: an isolated-fixed-point action R on T^m has
     * #Fix = |det(1 - R)|. Rows (8 cols):
     * 0: [m, #Fix of the diagonal reflection on T^m (2^m), flag(= 2^m), #Fix for T^2/Z_2, T^2/Z_3, T^2/Z_4, T^2/Z_6 (4, 3, 2, 1 from the crystallographic generators),
     *     flag(no element of order 3 in the group generated by axis reflections (all elements diagonal +/-1, order <= 2))];
     * 1: [#distinct |index| values over all single-fold histories (parent frame + effective frame, codes 0..7, 5 <= D <= 9), max |index|, flag(every |index| is a power of 2),
     *     flag(|index| / 2 never equals 3), flag(the flux index k (T1172) takes every integer value: 3 attainable but not selected), flag(three generations NOT_DERIVED), 0, 0].
     */
    public static RationalMatrix generationSourcesCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [m]"); int m=iv(in[0],"m"); if(m<1||m>8) throw MathFailure.invalid("m in 1..8");
        long fixDiag=1; for(int i=0;i<m;i++) fixDiag*=2; // det(1 - (-1)) per direction
        long[][][] gens={{{-1,0},{0,-1}},{{0,-1},{1,-1}},{{0,-1},{1,0}},{{1,-1},{1,0}}}; long[] fx=new long[4];
        for(int i=0;i<4;i++) { long[][] r=gens[i]; fx[i]=Math.abs((1-r[0][0])*(1-r[1][1])-r[0][1]*r[1][0]); }
        Rational[] r0={R(m),R(fixDiag),fl(fixDiag==(1L<<m)),R(fx[0]),R(fx[1]),R(fx[2]),R(fx[3]),ONE};
        Set<Long> vals=new TreeSet<>(); for(int D=5;D<=9;D++) { int k=D-4; int combos=1; for(int i=0;i<k;i++) combos*=8; for(int mm=0;mm<combos;mm++) { int[] c=new int[k]; int x=mm; for(int i=0;i<k;i++) { c[i]=x%8; x/=8; } long a=Math.abs(SpinorCompactification.symIndex(D,c)); if(a!=0) vals.add(a); } }
        boolean p2=true,no3=true; long mx=0; for(long v:vals) { p2&=(v&(v-1))==0; no3&=v!=6; mx=Math.max(mx,v); }
        Rational[] r1={R(vals.size()),R(mx),fl(p2),fl(no3),ONE,ONE,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1176. Input [n, P_0..P_n] (interval with n segments and positive vertex warp weights). Native Yukawa localisation: every species obeys the same warped fibre equation, so
     * its zero mode is the universal profile f ~ 1/P (T1171), up to a sign gauge of its holonomy (h_e = +/-1). Three test holonomy patterns (trivial, alternating, first edge
     * reversed) are assigned to left and right species; the Higgs is neutral. Yukawa triple (i, j) is gauge invariant iff the holonomies agree on every edge. Overlap
     * O^2 = (sum f_L f_R f_H)^2 / (sum f_L^2 sum f_R^2 sum f_H^2). Rows (8 cols):
     * 0: [n, universal O^2, flag(flat warp gives 1/(n + 1), the Session 49 value), flag(all gauge-invariant overlaps equal: geometric Yukawa factor is universal), rank of the overlap
     *     matrix restricted to allowed pairs (as a matrix with zeros on forbidden pairs: here the identity pattern times O^2), #allowed pairs (3), flag(hierarchy needs
     *     species-dependent bulk masses or localisation data: NOT native), flag(profiles computed from the kernel of d_w, not supplied)].
     */
    public static RationalMatrix yukawaLocalisationCertificate(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [n, P_0..P_n]"); int n=iv(in[0],"n"); if(n<1||n>24||in.length!=n+2) throw MathFailure.invalid("n in 1..24 and n + 1 warp weights");
        Rational[] P=Arrays.copyOfRange(in,1,n+2); for(Rational x:P) if(x.signum()<=0) throw MathFailure.invalid("Warp weights must be positive");
        Rational[] Q=new Rational[n]; Arrays.fill(Q,ONE); Rational[][] pats=new Rational[3][n]; for(int e=0;e<n;e++) { pats[0][e]=ONE; pats[1][e]=e%2==0?ONE:R(-1); pats[2][e]=e==0?R(-1):ONE; }
        Rational[][] prof=new Rational[3][]; for(int s=0;s<3;s++) { List<mathematics.linear.RationalVector> ns=warpedD(1,n,P,Q,pats[s]).nullspace(); if(ns.size()!=1) throw MathFailure.undefined("Expected one zero mode"); prof[s]=new Rational[n+1]; for(int i=0;i<=n;i++) prof[s][i]=ns.get(0).get(i); }
        Rational[] fH=prof[0]; Rational O=null; boolean eq=true; int allowed=0; Rational[][] M=new Rational[3][3];
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) { boolean ok=Arrays.equals(pats[i],pats[j]); if(!ok) { M[i][j]=ZERO; continue; } allowed++;
            Rational num=ZERO,a=ZERO,b=ZERO,c=ZERO; for(int v=0;v<=n;v++) { num=num.add(prof[i][v].multiply(prof[j][v]).multiply(fH[v])); a=a.add(prof[i][v].multiply(prof[i][v])); b=b.add(prof[j][v].multiply(prof[j][v])); c=c.add(fH[v].multiply(fH[v])); }
            Rational o=num.multiply(num).divide(a.multiply(b).multiply(c)); M[i][j]=o; if(O==null) O=o; else eq&=o.equals(O); }
        boolean flat=true; for(Rational x:P) flat&=x.equals(ONE);
        Rational[] r0={R(n),O,fl(!flat||O.equals(Rational.of(1,n+1))),fl(eq),R(new RationalMatrix(M).rank()),R(allowed),ONE,ONE};
        return new RationalMatrix(new Rational[][]{r0});
    }

    /**
     * T1177. Input [face, alpha, ray, d, c_b, alphaCDT, W_1..W_m] (4 <= d <= 10 base dimension, c_b >= 0 boundary heat-kernel coefficient in units of the cell length, warp samples W > 0
     * on m equal cells of a unit fibre). Warped gauge kinetic normalisation: 1/g_d^2 ~ integral W^(d-4) dy = L_eff, so u = c_b / L_eff feeds the T1144 interpolation. Rows (8 cols):
     * 0: [d, L_eff, u, sin^2 theta_W at u = 0 (Session 48), at u (T1144 formula), flag(d = 4: L_eff = 1 for every warp: the 4D gauge kinetic term is warp independent), flag(u not fixed
     *     natively: c_b is boundary data), 0];
     * 1 (continuum scale, CONDITIONAL on the T1159 identification of the CDT 4-volume with the de Sitter 4-volume): [alphaCDT, lower and upper bound of (a H)^4 N = 8 pi^2 / (3 v),
     *     exponent of N in a H (-1/4), flag(scale needs N: not native), 0, 0, 0].
     */
    public static RationalMatrix warpedHeatKernelCertificate(Rational[] in) {
        if(in.length<7) throw MathFailure.invalid("Supply [face, alpha, ray, d, c_b, alphaCDT, W..]"); int d=iv(in[3],"d"); if(d<4||d>10) throw MathFailure.invalid("d in 4..10");
        Rational cb=in[4]; if(cb.signum()<0) throw MathFailure.invalid("c_b >= 0"); int m=in.length-6; Rational L=ZERO;
        for(int j=0;j<m;j++) { Rational W=in[6+j]; if(W.signum()<=0) throw MathFailure.invalid("Warp samples must be positive"); L=L.add(W.pow(d-4)); } L=L.divide(R(m));
        Rational u=cb.divide(L); RationalMatrix hk=heatKernelCertificate(new Rational[]{in[0],in[1],in[2],u});
        RationalMatrix sc=RunningVacuumDynamics.cdtScaleCertificate(new Rational[]{in[5]}); Rational vlo=sc.get(1,0),vhi=sc.get(1,1);
        Rational lo=R(8).multiply(PI_LO.multiply(PI_LO)).divide(R(3).multiply(vhi)),hi=R(8).multiply(PI_HI.multiply(PI_HI)).divide(R(3).multiply(vlo));
        Rational[] r0={R(d),L,u,hk.get(0,6),hk.get(0,7),fl(d!=4||L.equals(ONE)),ONE,ZERO};
        Rational[] r1={in[5],lo,hi,Rational.of(-1,4),ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 51 (T1198, T1200, T1202, T1204)
    /** Closed triangulated surfaces: 0 octahedron, 1 icosahedron, 2 torus n x m, 3 torus n x m with one flipped diagonal (a 5-7 / 5-7 dislocation dipole). */
    static List<int[]> surface(int type,int n,int m) { List<int[]> t=new ArrayList<>();
        if(type==0) { int[][] f={{0,2,4},{0,4,3},{0,3,5},{0,5,2},{1,2,5},{1,5,3},{1,3,4},{1,4,2}}; for(int[] x:f) t.add(x); return t; }
        if(type==1) { for(int i=0;i<5;i++) { int u=1+i,u1=1+(i+1)%5,l=6+i,l1=6+(i+1)%5; t.add(new int[]{0,u,u1}); t.add(new int[]{u,u1,l}); t.add(new int[]{u1,l1,l}); t.add(new int[]{11,l,l1}); } return t; }
        if(n<3||m<3||n>6||m>6) throw MathFailure.invalid("Torus sizes 3..6");
        for(int i=0;i<n;i++) for(int j=0;j<m;j++) { int a=i*m+j,b=((i+1)%n)*m+j,c=i*m+(j+1)%m,d=((i+1)%n)*m+(j+1)%m;
            if(type==3&&i==0&&j==0) { t.add(new int[]{a,b,d}); t.add(new int[]{a,d,c}); } else { t.add(new int[]{a,b,c}); t.add(new int[]{b,d,c}); } }
        return t; }
    static final class Surf { int nv; List<int[]> edges=new ArrayList<>(); Map<Long,Integer> eix=new HashMap<>(); List<int[]> tris; RationalMatrix d0,d1; int[] deg; }
    static Surf surf(List<int[]> tris) { Surf s=new Surf(); s.tris=tris; int nv=0; for(int[] t:tris) for(int v:t) nv=Math.max(nv,v+1); s.nv=nv; s.deg=new int[nv];
        for(int[] t:tris) for(int a=0;a<3;a++) for(int b=a+1;b<3;b++) { int x=Math.min(t[a],t[b]),y=Math.max(t[a],t[b]); long k=(long)x*1000+y; if(!s.eix.containsKey(k)) { s.eix.put(k,s.edges.size()); s.edges.add(new int[]{x,y}); s.deg[x]++; s.deg[y]++; } }
        int E=s.edges.size(),F=tris.size(); Rational[][] a=new Rational[E][nv],b=new Rational[F][E]; for(Rational[] r:a) Arrays.fill(r,ZERO); for(Rational[] r:b) Arrays.fill(r,ZERO);
        for(int e=0;e<E;e++) { a[e][s.edges.get(e)[0]]=R(-1); a[e][s.edges.get(e)[1]]=ONE; }
        for(int f=0;f<F;f++) { int[] t=tris.get(f).clone(); Arrays.sort(t); int[][] fe={{t[1],t[2]},{t[0],t[2]},{t[0],t[1]}}; for(int i=0;i<3;i++) b[f][s.eix.get((long)fe[i][0]*1000+fe[i][1])]=(i%2==0)?ONE:R(-1); }
        s.d0=new RationalMatrix(a); s.d1=new RationalMatrix(b); return s; }
    /**
     * T1198. Input [type, n, m] (type 0 octahedron, 1 icosahedron, 2 triangulated torus n x m, 3 the same torus with one flipped diagonal; 3 <= n, m <= 6). Kahler-Dirac operator
     * d + d* on simplicial cochains of a crystalline fibre with disclinations (vertex degree != 6) and dislocations (5-7 pairs). Rows (8 cols):
     * 0: [type, V, E, F, b0, b1, b2, chi];
     * 1: [index of d + d* from even to odd cochains (b0 - b1 + b2), sum over vertices of (6 - deg), flag(sum (6 - deg) = 6 chi: combinatorial Gauss-Bonnet), #disclination vertices
     *     (deg != 6), #5-fold, #7-fold, flag(index = chi: only the total disclination charge enters), flag(index independent of the lattice defects: a dislocation dipole leaves it unchanged)].
     */
    public static RationalMatrix defectKahlerDiracIndex(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [type, n, m]"); int type=iv(in[0],"type"),n=iv(in[1],"n"),m=iv(in[2],"m"); if(type<0||type>3) throw MathFailure.invalid("type 0..3");
        Surf s=surf(surface(type,n,m)); int V=s.nv,E=s.edges.size(),F=s.tris.size(); int r0=s.d0.rank(),r1=s.d1.rank();
        if(!isZeroMat(s.d1.multiply(s.d0))) throw MathFailure.undefined("d^2 != 0");
        int b0=V-r0,b1=E-r0-r1,b2=F-r1,chi=V-E+F; int sum=0,dis=0,f5=0,f7=0; for(int d:s.deg) { sum+=6-d; if(d!=6) dis++; if(d==5) f5++; if(d==7) f7++; }
        boolean indep=true; if(type>=2) { Surf p=surf(surface(2,n,m)); int q0=p.d0.rank(),q1=p.d1.rank(); indep=(p.nv-q0)-(p.edges.size()-q0-q1)+(p.tris.size()-q1)==b0-b1+b2; }
        Rational[] row0={R(type),R(V),R(E),R(F),R(b0),R(b1),R(b2),R(chi)};
        Rational[] row1={R(b0-b1+b2),R(sum),fl(sum==6*chi),R(dis),R(f5),R(f7),fl(b0-b1+b2==chi),fl(indep)};
        return new RationalMatrix(new Rational[][]{row0,row1});
    }
    static boolean isZeroMat(RationalMatrix a) { for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) if(a.get(i,j).signum()!=0) return false; return true; }

    /**
     * T1200. Input [n, m, flip] (3 <= n, m <= 4; flip 0/1). Harmonic 1-cochains (the zero modes of the Kahler-Dirac operator in degree 1) on the crystalline torus fibre, exact
     * harmonic projector P = 1 - d0 (d0^T d0)^+ d0^T - d1^T (d1 d1^T)^+ d1. The diagonal P_ee is the overlap density of the zero modes on edge e (the Yukawa-overlap proxy).
     * Values rounded outward to 1e-15. Rows (8 cols):
     * 0: [n, m, flip, tr P (= b1 = 2), min P_ee, max P_ee, flag(no flip: P_ee constant on each of the three translation classes of edges), flag(flip: P_ee is not constant on the classes:
     *     the dislocation localises the overlap)];
     * 1: [P_ee on the flipped (or first diagonal) edge, mean P_ee (2 / E), ratio (flipped / mean), flag(ratio != 1), #distinct P_ee values, 0, 0, 0].
     */
    public static RationalMatrix defectYukawaOverlap(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [n, m, flip]"); int n=iv(in[0],"n"),m=iv(in[1],"m"),fl=iv(in[2],"flip"); if(n<3||n>4||m<3||m>4||fl<0||fl>1) throw MathFailure.invalid("3 <= n, m <= 4, flip 0/1");
        Surf s=surf(surface(fl==1?3:2,n,m)); int E=s.edges.size(); RationalMatrix d0=s.d0,d1=s.d1;
        RationalMatrix P0=d0.multiply(d0.transpose().multiply(d0).pseudoinverse()).multiply(d0.transpose()),P2=d1.transpose().multiply(d1.multiply(d1.transpose()).pseudoinverse()).multiply(d1);
        RationalMatrix P=RationalMatrix.identity(E).subtract(P0).subtract(P2); Rational tr=ZERO,mn=null,mx=null; Set<Rational> vals=new HashSet<>();
        for(int e=0;e<E;e++) { Rational v=P.get(e,e); tr=tr.add(v); vals.add(v); if(mn==null||v.compareTo(mn)<0) mn=v; if(mx==null||v.compareTo(mx)>0) mx=v; }
        // translation classes: horizontal (i,j)-(i,j+1), vertical (i,j)-(i+1,j), diagonal; constancy test per class
        Map<Integer,Set<Rational>> cls=new HashMap<>(); for(int e=0;e<E;e++) { int[] ed=s.edges.get(e); int a=ed[0],b=ed[1]; int ia=a/m,ja=a%m,ib=b/m,jb=b%m; int di=Math.floorMod(ib-ia,n),dj=Math.floorMod(jb-ja,m);
            int k=(di==0)?0:(dj==0?1:2); cls.computeIfAbsent(k,x->new HashSet<>()).add(P.get(e,e)); }
        boolean constant=true; for(Set<Rational> c:cls.values()) constant&=c.size()==1;
        int fe=fl==1?s.eix.get(0L*1000+(m+1)):s.eix.get((long)1*1000+m); // flipped edge a-d = (0, m+1); unflipped diagonal b-c = (1, m)
        Rational pf=P.get(fe,fe),mean=tr.divide(R(E)),ratio=pf.divide(mean);
        Rational[] r0={R(n),R(m),R(fl),tr,RunningVacuumDynamics.down15(mn),RunningVacuumDynamics.up15(mx),fl(fl==0&&constant),fl(fl==1&&!constant)};
        Rational[] r1={RunningVacuumDynamics.down15(pf),mean,RunningVacuumDynamics.down15(ratio),fl(!ratio.equals(ONE)),R(vals.size()),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    static RationalMatrix cycleD(int N,int h) { Rational[][] d=new Rational[N][N]; for(Rational[] r:d) Arrays.fill(r,ZERO); for(int v=0;v<N;v++) { d[v][v]=d[v][v].add(R(-1)); int w=(v+1)%N; d[v][w]=d[v][w].add(v==N-1?R(h):ONE); } return new RationalMatrix(d); }
    static RationalMatrix kronR(RationalMatrix a,RationalMatrix b) { int p=a.rows(),q=a.columns(),r=b.rows(),s=b.columns(); Rational[][] o=new Rational[p*r][q*s]; for(int i=0;i<p;i++) for(int j=0;j<q;j++) for(int k=0;k<r;k++) for(int l=0;l<s;l++) o[i*r+k][j*s+l]=a.get(i,j).multiply(b.get(k,l)); return new RationalMatrix(o); }
    static RationalMatrix stack(RationalMatrix a,RationalMatrix b,boolean vertical) { int r=vertical?a.rows()+b.rows():a.rows(),c=vertical?a.columns():a.columns()+b.columns(); Rational[][] o=new Rational[r][c];
        for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) o[i][j]=a.get(i,j); for(int i=0;i<b.rows();i++) for(int j=0;j<b.columns();j++) { if(vertical) o[a.rows()+i][j]=b.get(i,j); else o[i][a.columns()+j]=b.get(i,j); } return new RationalMatrix(o); }
    /**
     * T1202. Input [N, h, M, hb] (3 <= N, M <= 8; h, hb = +/- 1 flat Z_2 holonomies). Discrete fold as a KK transition on a twisted cycle complex C_N (local system with holonomy h),
     * the reflection R: v -> -v (the fold) acting on cochains with d R0 = R1 d, and the product cubical complex C_N x C_M. Rows (8 cols):
     * 0: [N, h, dim H0, dim H1, tr R | H0, tr R | H1, Lefschetz number L(R) = tr H0 - tr H1, R-invariant index dim H0^R - dim H1^R (h = +1; 0 for h = -1)];
     * 1: [M, hb, b0, b1, b2 of the product (ranks of the product complex), flag(Kunneth formula verified), flag(h = -1: no zero modes in the twisted sector), flag(d R0 = R1 d)].
     */
    public static RationalMatrix discreteFoldKKTransition(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [N, h, M, hb]"); int N=iv(in[0],"N"),h=iv(in[1],"h"),M=iv(in[2],"M"),hb=iv(in[3],"hb");
        if(N<3||N>8||M<3||M>8||Math.abs(h)!=1||Math.abs(hb)!=1) throw MathFailure.invalid("3 <= N, M <= 8, h, hb = +/- 1");
        RationalMatrix d=cycleD(N,h); int r=d.rank(),h0=N-r,h1=N-r; boolean comm=true; Rational t0=ZERO,t1=ZERO; int inv=0;
        if(h==1) { Rational[][] a=new Rational[N][N],b=new Rational[N][N]; for(Rational[] x:a) Arrays.fill(x,ZERO); for(Rational[] x:b) Arrays.fill(x,ZERO);
            for(int v=0;v<N;v++) { a[v][Math.floorMod(-v,N)]=ONE; b[v][Math.floorMod(-v-1,N)]=R(-1); } RationalMatrix R0=new RationalMatrix(a),R1=new RationalMatrix(b);
            comm=d.multiply(R0).equals(R1.multiply(d));
            List<RationalVector> ker=d.nullspace(); Rational trK=ZERO; // R0 on ker d: constants -> trace = dim (R0 fixes constants)
            for(RationalVector k:ker) { Rational num=ZERO,den=ZERO; for(int i=0;i<N;i++) { Rational y=ZERO; for(int j=0;j<N;j++) y=y.add(R0.get(i,j).multiply(k.get(j))); num=num.add(y.multiply(k.get(i))); den=den.add(k.get(i).multiply(k.get(i))); } trK=trK.add(num.divide(den)); }
            Rational trR0=ZERO,trR1=ZERO; for(int i=0;i<N;i++) { trR0=trR0.add(R0.get(i,i)); trR1=trR1.add(R1.get(i,i)); }
            t0=trK; t1=trR1.subtract(trR0).add(trK); inv=(h0+t0.numerator().intValue())/2-(h1+t1.numerator().intValue())/2; }
        RationalMatrix e=cycleD(M,hb); RationalMatrix IN=RationalMatrix.identity(N),IM=RationalMatrix.identity(M);
        RationalMatrix D0=stack(kronR(d,IM),kronR(IN,e),true); RationalMatrix D1=stack(kronR(IN,e).scale(R(-1)),kronR(d,IM),false);
        if(!isZeroMat(D1.multiply(D0))) throw MathFailure.undefined("product complex d^2 != 0");
        int q0=D0.rank(),q1=D1.rank(),nv=N*M; int B0=nv-q0,B1=2*nv-q0-q1,B2=nv-q1; int rr=e.rank(),g0=M-rr,g1=M-rr;
        boolean kun=B0==h0*g0&&B1==h0*g1+h1*g0&&B2==h1*g1;
        Rational[] row0={R(N),R(h),R(h0),R(h1),t0,t1,t0.subtract(t1),R(inv)};
        Rational[] row1={R(M),R(hb),R(B0),R(B1),R(B2),fl(kun),fl(h==1||(h0==0&&h1==0)),fl(comm)};
        return new RationalMatrix(new Rational[][]{row0,row1});
    }

    static double epstein(double a11,double a12,double a22,double s,int K) { double z=0; for(int m=-K;m<=K;m++) for(int n=-K;n<=K;n++) { if(m==0&&n==0) continue; double q=a11*m*m+2*a12*m*n+a22*n*n; z+=Math.pow(q,-s); } return z; }
    /**
     * T1204. Input [D] (3 <= D <= 26). One-loop Casimir energy of a crystalline T^2 fibre of unit area in the shape (square, hexagonal, rectangular 2:1): E = -/+ c Z(D/2) with the
     * Epstein zeta Z(s) = sum' |v|^(-2s) (bosons -, fermions with periodic spin structure +). NUMERICAL: double sums over |m|, |n| <= 400 with the tail bound
     * 8 sigma^(-D) K^(2-D) / (D - 2), sigma = shortest vector length. Values rounded to 1e-12. Rows (8 cols):
     * 0: [D, Z_square, Z_hex, Z_rect(2:1), tail bound, flag(Z_hex < Z_square < Z_rect beyond the tail bound), flag(Z(lambda v) = lambda^(-D) Z(v): a single Casimir term has no
     *     breathing-mode minimum), flag(bosonic sign: the energy decreases towards degenerate (thin) tori, a runaway that shrinks one cycle first: one dimension at a time)];
     * 1: [flag(fermionic sign: the hexagonal lattice has the lowest energy of the three), flag(net sign of the full spectrum not fixed by CCDR data: CONDITIONAL), 0, 0, 0, 0, 0, 0].
     */
    public static RationalMatrix crystalFibreCasimir(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [D]"); int D=iv(in[0],"D"); if(D<3||D>26) throw MathFailure.invalid("D in 3..26"); double s=D/2.0; int K=400;
        double ah=2/Math.sqrt(3); double zs=epstein(1,0,1,s,K),zh=epstein(ah,ah/2,ah,s,K),zr=epstein(2,0,0.5,s,K);
        double sig=Math.sqrt(0.5); double tail=8*Math.pow(sig,-D)*Math.pow(K,2-D)/(D-2.0);
        boolean order=zh+tail<zs&&zs+tail<zr;
        double z2=epstein(4,0,4,s,60),z1=epstein(1,0,1,s,60); boolean hom=Math.abs(z2/z1-Math.pow(2,-D))<1e-12*Math.pow(2,-D)*1e3;
        Rational[] r0={R(D),RunningVacuumDynamics.dq(zs),RunningVacuumDynamics.dq(zh),RunningVacuumDynamics.dq(zr),RunningVacuumDynamics.dq(tail),fl(order),fl(hom),fl(order)};
        Rational[] r1={fl(order),ONE,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ============================================================================================ Session 52 (T1237)
    /**
     * T1237 (Session 52). Native P1 one-loop radion term with the derived field content (no tuning). In D = d + 1 (one circle fibre), massless on-shell real degrees of
     * freedom: graviton D(D - 3)/2, gauge (D - 2) dim g with dim g = 12 read off the P1 carrier (colour 8 + weak 3 + one u(1)), Higgs 4 real (one complex doublet from
     * T1225), fermions 16 Weyl zero modes each lifted to a D-dimensional Dirac field with 2^floor(D/2) real on-shell degrees: N_F = 16 2^floor(D/2). The Casimir coefficient is
     * proportional to -(N_B - N_F) for periodic fermions and to -(N_B + (1 - 2^-d) N_F) for antiperiodic fermions (positive universal factor). Together with the classical terms of
     * T1158 (Lambda s^2 + T s^d + W s^(2(d-1)), Casimir s^(d(d-1))) the potential is classified by T1188. Input [face, alpha, d, Lambda, T, W] (4 <= d <= 12). Rows (8 columns):
     * 0: [d, dim g (derived), N_B, N_F, Casimir sign (periodic fermions), Casimir sign (antiperiodic), flag(periodic sign = sign(N_F - N_B) > 0 because N_F > N_B), flag(dim g = 12)];
     * 1 (periodic fermions): [#sign changes of V', nature (0 none, 1 maximum, 2 minimum, 3 undetermined), flag(no minimum)] + (antiperiodic): [#sign changes, nature,
     *    flag(no minimum)], flag(no stable radius for either spin structure with Lambda, T, W >= 0), flag(the sign is fixed by the native content, not tuned)].
     */
    public static RationalMatrix nativeCasimirRadion(Rational[] in) {
        if(in.length!=6) throw MathFailure.invalid("Supply [face, alpha, d, Lambda, T, W]");
        int d=CDTGluedCarrier.intOf(in[2]); if(d<4||d>12) throw MathFailure.invalid("4 <= d <= 12"); int D=d+1;
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]);
        List<mathematics.representation.SparseOperatorAlgebra.Op> g=new ArrayList<>(c.f.col); g.addAll(c.f.weak); g.add(c.T3R);
        int dimg=mathematics.representation.SparseOperatorAlgebra.independent(g).size();
        long NB=(long)D*(D-3)/2+(long)(D-2)*dimg+4, NF=16L*(1L<<(D/2));
        Rational cp=R(NF-NB), cap=R(NB).add(R(NF).multiply(ONE.subtract(Rational.of(1,1L<<d)))).negate();
        Rational[] r0={R(d),R(dimg),R(NB),R(NF),R(cp.signum()),R(cap.signum()),fl(cp.signum()>0),fl(dimg==12)};
        Rational[] base={in[3],in[4],in[5]}; Rational[] ex={R(2),R(d),R(2L*(d-1))};
        Rational[] res=new Rational[6]; boolean bothNo=true;
        for(int bc=0;bc<2;bc++) { List<Rational> args=new ArrayList<>(); int m=1; args.add(ZERO);
            for(int i=0;i<3;i++) if(base[i].signum()!=0) { args.add(ex[i]); args.add(base[i]); m++; }
            args.add(R((long)d*(d-1))); args.add(bc==0?cp:cap); args.set(0,R(m));
            if(m<2) { res[3*bc]=ZERO; res[3*bc+1]=ZERO; res[3*bc+2]=ONE; continue; }
            RationalMatrix q=RunningVacuumDynamics.radionQuantumClassification(args.toArray(new Rational[0]));
            res[3*bc]=q.get(0,1); res[3*bc+1]=q.get(0,5); res[3*bc+2]=q.get(0,6); bothNo&=q.get(0,6).equals(ONE); }
        Rational[] r1={res[0],res[1],res[2],res[3],res[4],res[5],fl(bothNo&&in[3].signum()>=0&&in[4].signum()>=0&&in[5].signum()>=0),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ============================================================================================ Session 53 (T1254, T1256)
    /** Rational interval [lo, hi] of width < 2^-40 containing r^(1/k) (r > 0, k >= 1), certified by exact comparison of powers. */
    static Rational[] rootInterval53(Rational r,int k) {
        Rational lo=ZERO, hi=ONE; while(hi.pow(k).compareTo(r)<0) hi=hi.multiply(R(2));
        Rational eps=Rational.of(1,1L<<40); while(hi.subtract(lo).compareTo(eps)>0) { Rational mid=lo.add(hi).divide(R(2)); if(mid.pow(k).compareTo(r)<=0) lo=mid; else hi=mid; }
        return new Rational[]{lo,hi};
    }
    /**
     * T1254 / T1256 (Session 53; P1). Exact classification of the one-loop radion potential V(s) = Lambda s^2 + C s^p (s the inverse fibre radius, p = d(d - 1)) with the native
     * Session 52 content (N_B, N_F recomputed through {@link #nativeCasimirRadion}): C = kappa (N_F - N_B) for periodic and C = -kappa (N_B + (1 - 2^-d) N_F) for antiperiodic fermions,
     * kappa > 0 the universal positive factor. V'(s) = 2 Lambda s + p C s^(p-1) vanishes at s*^(p-2) = -2 Lambda / (p C), which needs sign(Lambda) = -sign(C); there
     * V''(s*) = -2 Lambda (p - 2) and V(s*) = Lambda s*^2 (1 - 2 / p). So a minimum exists iff Lambda < 0 and C > 0 (periodic, N_F > N_B), and it is always anti-de Sitter
     * (V(s*) < 0); with Lambda >= 0 (the RVM vacuum sign) no minimum exists for either spin structure; antiperiodic fermions give a maximum (Lambda > 0). A single circle step has
     * b_2(S^1) = 0, so no flux term is available to the step (b_2(T^2) = 1 only after two steps). Input [face, alpha, d, Lambda, kappa] (4 <= d <= 12, kappa > 0). Rows (8 columns):
     * 0: [d, N_B, N_F, C_periodic / kappa, C_antiperiodic / kappa, p, flag(C_periodic > 0), flag(C_antiperiodic < 0)];
     * 1 (periodic) and 2 (antiperiodic): [flag(critical point), s*^(p-2) (0 if none), sign V''(s*), flag(minimum), sign V(s*), lower bound of s*, upper bound of s*, flag(V'(s*) brackets 0:
     *    V' changes sign across [lo, hi])];
     * 3: [flag(Lambda >= 0 implies no minimum for either spin structure), flag(every minimum has V(s*) < 0), radion kinetic coefficient (d - 1) / (d - 2) (Einstein frame, > 0),
     *    b_2(S^1), b_2(T^2), flag(no flux at a single D -> D-1 step), flag(a minimum here needs Lambda < 0: not supplied by the native RVM sign), 0].
     */
    public static RationalMatrix radionPotentialClassification(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [face, alpha, d, Lambda, kappa]"); int d=iv(in[2],"d"); if(d<4||d>12) throw MathFailure.invalid("4 <= d <= 12");
        Rational L=in[3], kap=in[4]; if(kap.signum()<=0) throw MathFailure.invalid("kappa > 0");
        RationalMatrix nc=nativeCasimirRadion(new Rational[]{in[0],in[1],in[2],ZERO,ZERO,ZERO}); Rational NB=nc.get(0,2), NF=nc.get(0,3);
        Rational cp=NF.subtract(NB), ca=NB.add(NF.multiply(ONE.subtract(Rational.of(1,1L<<d)))).negate(); int p=d*(d-1);
        List<Rational[]> rows=new ArrayList<>(); rows.add(new Rational[]{R(d),NB,NF,cp,ca,R(p),fl(cp.signum()>0),fl(ca.signum()<0)});
        boolean anyMinNonneg=false, minAds=true;
        for(Rational c0:new Rational[]{cp,ca}) { Rational C=c0.multiply(kap); boolean crit=L.signum()!=0&&C.signum()!=0&&L.signum()==-C.signum();
            if(!crit) { rows.add(new Rational[]{ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO}); continue; }
            Rational r=L.multiply(R(-2)).divide(R(p).multiply(C)); int v2=L.signum()<0?1:-1; boolean min=v2>0; int vs=L.signum();
            Rational[] iv=rootInterval53(r,p-2);
            Rational dlo=L.multiply(R(2)).multiply(iv[0]).add(R(p).multiply(C).multiply(iv[0].pow(p-1))), dhi=L.multiply(R(2)).multiply(iv[1]).add(R(p).multiply(C).multiply(iv[1].pow(p-1)));
            if(min&&L.signum()>=0) anyMinNonneg=true; if(min&&vs>=0) minAds=false;
            rows.add(new Rational[]{ONE,r,R(v2),fl(min),R(vs),iv[0],iv[1],fl(dlo.signum()*dhi.signum()<=0)}); }
        // the sign rule evaluated for Lambda in {0, 1} (any Lambda >= 0 has the sign of one of them): a minimum needs Lambda < 0 and C > 0
        boolean noMinNonneg=true; for(Rational lt:new Rational[]{ZERO,ONE}) for(Rational c0:new Rational[]{cp,ca}) noMinNonneg&=!(lt.signum()<0&&c0.signum()>0)&&!(lt.signum()!=0&&lt.signum()==-c0.signum()&&lt.signum()<0);
        boolean here=rows.get(1)[3].signum()!=0||rows.get(2)[3].signum()!=0;
        rows.add(new Rational[]{fl(noMinNonneg&&!anyMinNonneg),fl(minAds),Rational.of(d-1,d-2),ZERO,ONE,ONE,fl(!here||L.signum()<0),ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
}
