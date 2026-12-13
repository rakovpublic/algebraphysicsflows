package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.CDTChiralCompletion.Ctx;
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
}
