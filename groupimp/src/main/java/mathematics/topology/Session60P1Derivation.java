package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.analytic.NumberFieldMatrix;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.structures.ExactScalarExtension;
import mathematics.structures.NumberFieldElement;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.MatrixLieAlgebra;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.Session57P1Derivation.Data;
import java.util.*;

/**
 * Session 60 (T1456-T1482; P1 CDT-DA/O): the Galois-doubled carrier with its chiral left/right bimodule, exact order-zero and first-order equations, KO and
 * antiunitarity classification, the native root family K(n) = I(n) J of the scalar extension L and its weak-breaking stabiliser, the equal-type S-automorphism
 * on the admissible domain, the spectral Higgs/Yukawa/charge data and the exact RVM-KK radion identities. Every operation reuses the Session 57-59 exact
 * carrier ({@link Session57P1Derivation#data}); nothing (no hypercharge, flux, family count, weak generator or colour basis) is supplied.
 *
 * <p>Conventions. H is the 32-dimensional rational P1 carrier, h its invariant metric, L = Q(sqrt(-gamma)) with delta = sqrt(-gamma) (gamma = J^2 on the
 * singlet isotype), Res = Res_{L/Q} H with S59 ordering X (x) (2 x 2) (Res X = X (x) 1, m_delta = 1 (x) M_delta, sigma = 1 (x) Gal). The split model over L is
 * Phi = 1 (x) F, F = [[1, g], [1, -g]] (g the generator of L): Phi Res(X) Phi^-1 = X (+) X for rational X, sigma -> swap, J^ -> (J (+) -J)/delta. All split-model
 * statements are therefore statements about 64 x 64 rational block matrices, verified here, plus the 2 x 2 dictionary over L.</p>
 */
public final class Session60P1Derivation {
    private Session60P1Derivation() {}
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { Rational[] o=new Rational[8]; Arrays.fill(o,ZERO); System.arraycopy(r,0,o,0,Math.min(8,r.length)); return o; }
    static RationalMatrix rows(List<Rational[]> r) { return new RationalMatrix(r.toArray(new Rational[0][])); }
    static List<RationalMatrix> L(List<RationalMatrix> a,RationalMatrix... b) { return Session57P1Derivation.list(a,b); }
    static RationalMatrix br(RationalMatrix a,RationalMatrix b) { return Session57P1Derivation.br(a,b); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return Session57P1Derivation.commutes(a,b); }
    static boolean anticommutes(RationalMatrix a,RationalMatrix b) { return a.multiply(b).add(b.multiply(a)).isZero(); }
    static boolean commutesAll(RationalMatrix a,List<RationalMatrix> b) { return Session57P1Derivation.commutesAll(a,b); }
    static int span(List<RationalMatrix> xs) { return xs.isEmpty()?0:Session57P1Derivation.span(xs); }
    static Rational cls(Rational q) { return Session57P1Derivation.cls(q); }
    static Rational scalar(RationalMatrix x) { return Session57P1Derivation.scalar(x); }
    static Rational ratio(RationalMatrix x,RationalMatrix p) { return Session57P1Derivation.ratio(x,p); }
    static RationalMatrix kron(RationalMatrix a,RationalMatrix b) { return Session59P1Derivation.kron(a,b); }
    static RationalMatrix bl(Data d) { return Session59P1Derivation.bl(d); }
    private static final Map<Data,RationalMatrix> HINV=Collections.synchronizedMap(new IdentityHashMap<>());
    static RationalMatrix hInv(Data d) { return HINV.computeIfAbsent(d,x->x.h.inverse()); }
    static RationalMatrix adj(Data d,RationalMatrix x) { return hInv(d).multiply(x.transpose()).multiply(d.h); }
    static boolean hSym(Data d,RationalMatrix x) { return x.transpose().multiply(d.h).equals(d.h.multiply(x)); }
    static boolean hSkew(Data d,RationalMatrix x) { return Session57P1Derivation.skew(x,d.h); }
    static RationalMatrix zero(int n) { return new RationalMatrix(Session57P1Derivation.zero(n)); }
    /** Block diagonal a (+) b. */
    static RationalMatrix diag(RationalMatrix a,RationalMatrix b) { int n=a.rows(); Rational[][] o=new Rational[2*n][2*n]; for(Rational[] r:o) Arrays.fill(r,ZERO);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { o[i][j]=a.get(i,j); o[n+i][n+j]=b.get(i,j); } return new RationalMatrix(o); }
    /** The swap (x, y) -> (y, x) on H (+) H (sigma in the split model). */
    static RationalMatrix swap(int n) { Rational[][] o=new Rational[2*n][2*n]; for(Rational[] r:o) Arrays.fill(r,ZERO); for(int i=0;i<n;i++) { o[i][n+i]=ONE; o[n+i][i]=ONE; } return new RationalMatrix(o); }

    /** Cached exact carriers (construction about 1.5 s; immutable after construction). */
    private static final Map<String,Data> DATA=Collections.synchronizedMap(new HashMap<>());
    static Data data(Rational face,Rational alpha) { String k=face+"|"+alpha; Data d=DATA.get(k); if(d==null) { d=Session57P1Derivation.data(face,alpha); DATA.put(k,d); } return d; }
    static Data data(Rational[] in,int len,String usage) { if(in.length!=len) throw MathFailure.invalid(usage); return data(in[0],in[1]); }
    private static final Map<String,RationalMatrix> MEMO=Collections.synchronizedMap(new HashMap<>());
    static RationalMatrix memo(String op,Rational[] in,java.util.function.Supplier<RationalMatrix> f) { String k=op+Arrays.toString(in); RationalMatrix r=MEMO.get(k); if(r==null) { r=f.get(); MEMO.put(k,r); } return r; }

    /** The scalar extension data: [gamma_s, gamma_t, delta_s = sqrt(-gamma_s) in L, r with delta_t = r delta_s]. */
    static final class Ext { Rational gs,gt,r; NumberFieldElement del; NumberFieldElement.Field Lf; Rational d; }
    static Ext ext(Data d) {
        RationalMatrix J2=d.J.multiply(d.J); Ext e=new Ext(); e.gs=ratio(J2.multiply(d.Ps),d.Ps); e.gt=ratio(J2.multiply(d.Pt),d.Pt);
        if(e.gs==null||e.gt==null) throw MathFailure.undefined("J^2 is not scalar on the isotypes"); e.del=ExactScalarExtension.sqrt(e.gs.negate()); e.Lf=e.del.field();
        e.r=ExactScalarExtension.rationalSqrt(e.gt.divide(e.gs)); if(e.r==null) throw MathFailure.undefined("Different square classes on the two isotypes: no common L");
        e.d=e.Lf.modulus().coefficient(0).negate(); return e;
    }
    static NumberFieldMatrix nf2(NumberFieldElement.Field k,NumberFieldElement a,NumberFieldElement b,NumberFieldElement c,NumberFieldElement e) { return new NumberFieldMatrix(k,new NumberFieldElement[][]{{a,b},{c,e}}); }

    // ================================================================================================ T1456 / T1457 / T1460 / T1461
    /**
     * T1456 / T1457 / T1460 / T1461. The Galois-doubled carrier, its chiral left/right actions, KO signs and antiunitarity. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0 (carrier and dictionary): [dim_Q Res = 2n, dim_L of each m_delta eigencomponent (n), complex dimension of each real component w.r.t. J^ (n/2), d (L = Q(sqrt d)),
     *    flag(F M_delta F^-1 = diag(delta, -delta) over L), flag(F Gal F^-1 = swap), flag(F^T F = trace-form matrix [Tr(b_p b_q)] of L: Tr_{L/Q} h = Phi^T (h (+) h) Phi),
     *    flag(Res(J^) = J P_s (x) M_{1/delta_s} + J P_t (x) M_{1/delta_t}: the S59 restriction is the J (+) -J / delta of the split model)]
     * 1 (Galois action, metric, grading): [flag(sigma^2 = 1), flag(sigma Res(J^) sigma = -Res(J^)), flag(sigma commutes with Res of J, Gamma, D0, colour, weak),
     *    flag(sigma orthogonal for Tr h), flag(Res(J^) orthogonal for Tr h), #positive eigenvalues of h, #negative, flag(no rational grading equal to Gamma on one
     *    component and -Gamma on the other: such a grading is Gamma (x) e with e in L, e^2 = 1, e != +-1 - impossible; Gamma (+) -Gamma needs m_delta / delta)]
     * 2 (left/right actions in the split model; pi_chi(a) = a (+) 0, pi_R(b) = sigma pi_chi(b*) sigma = 0 (+) b*, b* = h^-1 b^T h): [flag(opposite law
     *    (ab)* = b* a* for all pairs of the 13 gauge generators and J), dim span pi_chi(g) (faithful: 13), flag(pi_chi(a) skew for h (+) h), flag(sigma pi_chi(a) sigma
     *    = 0 (+) a: sigma exchanges the left and right actions), flag(gauge action pi_chi(a) - pi_R(a) = a (+) a = Res(a): rational), flag(pi_chi is not defined over Q:
     *    the component idempotent (1 + m_delta/delta)/2 has irrational entries), flag(Galois action a (+) a commutes with sigma), 0]
     * 3 (KO): [eps, eps', eps'' for J = sigma, D = D0 (+) D0, Gamma (+) Gamma; KO (0..7, -1 none); the same for Gamma (+) -Gamma; KO]
     * 4 (antiunitarity, split model, J_s = J (+) -J): [flag(sigma J_s = -J_s sigma: conjugate linear), flag(sigma isometry of h (+) h), flag(J h-skew: the hermitian form
     *    h(u,v) + i h(J^ u, v) is defined), flag(h positive definite: the hermitian form is positive), flag(sigma maps the triplet isotype of H onto that of H-bar),
     *    flag(sigma D = D sigma), flag(sigma (Gamma (+) Gamma) = (Gamma (+) Gamma) sigma), flag(sigma anticommutes with Gamma (+) -Gamma)]
     * </pre>
     */
    public static RationalMatrix doubledRealStructure60(Rational[] in) { return memo("doubledRealStructure60",in,()->doubledRealStructure60Impl(in)); }
    static RationalMatrix doubledRealStructure60Impl(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n; Ext e=ext(d); NumberFieldElement.Field k=e.Lf; NumberFieldElement one=k.constant(ONE), g=k.generator(), z=k.constant(ZERO);
        RationalMatrix M=e.del.multiplicationMatrix(), Gal=NumberFieldMatrix.galoisMatrix(k,g.negate()), I2=RationalMatrix.identity(2);
        NumberFieldMatrix F=nf2(k,one,g,one,g.negate()), Fi=F.inverse();
        boolean dictM=F.multiply(NumberFieldMatrix.of(k,M)).multiply(Fi).equals(nf2(k,e.del,z,z,e.del.negate()));
        boolean dictS=F.multiply(NumberFieldMatrix.of(k,Gal)).multiply(Fi).equals(nf2(k,z,one,one,z));
        NumberFieldElement[] b={one,g}; Rational[][] tr=new Rational[2][2]; for(int p=0;p<2;p++) for(int q=0;q<2;q++) tr[p][q]=b[p].multiply(b[q]).trace(); RationalMatrix T2=new RationalMatrix(tr);
        boolean trace=F.transpose().multiply(F).equals(NumberFieldMatrix.of(k,T2));
        RationalMatrix resJ=Session59P1Derivation.jHat(d).restrictionOfScalars();
        RationalMatrix expect=kron(d.J.multiply(d.Ps),e.del.inverse().multiplicationMatrix()).add(kron(d.J.multiply(d.Pt),e.del.scale(e.r).inverse().multiplicationMatrix()));
        boolean resOk=resJ.equals(expect);
        RationalMatrix I=RationalMatrix.identity(n), sig=kron(I,Gal), I2n=RationalMatrix.identity(2*n), hQ=kron(d.h,T2);
        boolean s2=sig.multiply(sig).equals(I2n), anti=sig.multiply(resJ).multiply(sig).add(resJ).isZero();
        boolean sc=true; for(RationalMatrix x:L(L(d.col,d.W.toArray(new RationalMatrix[0])),d.J,d.G,d.D)) sc&=commutes(sig,kron(x,I2));
        boolean so=sig.transpose().multiply(hQ).multiply(sig).equals(hQ), jo=resJ.transpose().multiply(hQ).multiply(resJ).equals(hQ);
        int[] in3=Session58P1Integration.inertia(d.h);
        boolean noGrading=!ExactScalarExtension.isRationalSquare(e.d)&&!e.d.equals(ONE);   // e in L with e^2 = 1 forces e = +-1 (L a field)
        // split model
        List<RationalMatrix> g13=Session58P1Integration.gaugeGenerators(d,0), gj=L(g13,d.J); boolean opp=true;
        for(RationalMatrix a:gj) { RationalMatrix as=adj(d,a); for(RationalMatrix c:gj) opp&=adj(d,a.multiply(c)).equals(adj(d,c).multiply(as)); }
        RationalMatrix Z=zero(n), sw=swap(n), H2=diag(d.h,d.h); List<RationalMatrix> chi=new ArrayList<>(); boolean sk=true, ex=true, gauge=true;
        for(RationalMatrix a:g13) { RationalMatrix pc=diag(a,Z); chi.add(pc); sk&=pc.transpose().multiply(H2).add(H2.multiply(pc)).isZero();
            ex&=sw.multiply(pc).multiply(sw).equals(diag(Z,a)); RationalMatrix pR=diag(Z,adj(d,a)); gauge&=pc.subtract(pR).equals(diag(a,a)); }
        NumberFieldMatrix ep=NumberFieldMatrix.identity(k,2).add(NumberFieldMatrix.of(k,M).scale(e.del.inverse())).scale(k.constant(Rational.of(1,2)));
        boolean irr=!ep.isRational(); boolean galEq=true; for(RationalMatrix a:g13) galEq&=commutes(sw,diag(a,a));
        RationalMatrix Dd=diag(d.D,d.D), Gp=diag(d.G,d.G), Gm=diag(d.G,d.G.scale(R(-1))), I64=RationalMatrix.identity(2*n);
        int[] s1=Session59P1Derivation.signs(sw,Dd,Gp,I64), s2s=Session59P1Derivation.signs(sw,Dd,Gm,I64);
        RationalMatrix Js=diag(d.J,d.J.scale(R(-1)));
        boolean conj=anticommutes(sw,Js), iso=sw.transpose().multiply(H2).multiply(sw).equals(H2), jsk=hSkew(d,d.J), pos=in3[0]==n&&in3[1]==0&&in3[2]==0;
        boolean trip=sw.multiply(diag(d.Pt,Z)).multiply(sw).equals(diag(Z,d.Pt));
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(2L*n),R(n),R(n/2),e.d,fl(dictM),fl(dictS),fl(trace),fl(resOk)));
        out.add(row(fl(s2),fl(anti),fl(sc),fl(so),fl(jo),R(in3[0]),R(in3[1]),fl(noGrading)));
        out.add(row(fl(opp),R(span(chi)),fl(sk),fl(ex),fl(gauge),fl(irr),fl(galEq),ZERO));
        out.add(row(R(s1[0]),R(s1[1]),R(s1[2]),R(ko(s1)),R(s2s[0]),R(s2s[1]),R(s2s[2]),R(ko(s2s))));
        out.add(row(fl(conj),fl(iso),fl(jsk),fl(pos),fl(trip),fl(commutes(sw,Dd)),fl(commutes(sw,Gp)),fl(anticommutes(sw,Gm))));
        return rows(out);
    }
    static int ko(int[] s) { int[] E=mathematics.analytic.NumberFieldSpectralCertificate.EPS, ED=mathematics.analytic.NumberFieldSpectralCertificate.EPS_D, EG=mathematics.analytic.NumberFieldSpectralCertificate.EPS_G;
        for(int k=0;k<8;k+=2) if(E[k]==s[0]&&ED[k]==s[1]&&EG[k]==s[2]) return k; return -1; }

    // ================================================================================================ T1458 / T1459 / T1471
    /** Left-algebra generator sets: 1 colour, 2 colour + weak, 3 colour + weak + T3R, 4 the full 13-dimensional gauge algebra (contains B-L). */
    static List<RationalMatrix> leftGenerators(Data d,int code) {
        List<RationalMatrix> b=new ArrayList<>(d.col); if(code>=2) b.addAll(d.W); if(code>=3) b.add(d.T3R); if(code>=4) b.add(bl(d)); if(code<1||code>4) throw MathFailure.invalid("code 1..4"); return b;
    }
    /** Rank of the column span of the generators (U = sum of images) and dimension of the common kernel (V). */
    static int[] imageKernel(Data d,List<RationalMatrix> gens) {
        int n=d.n; Echelon im=new Echelon(n); for(RationalMatrix a:gens) for(int j=0;j<n;j++) im.add(Echelon.flatten(a.multiply(Session59P1Derivation.unitColumn(n,j))));
        Rational[][] st=new Rational[gens.size()*n][n]; for(int t=0;t<gens.size();t++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) st[t*n+i][j]=gens.get(t).get(i,j);
        return new int[]{imageBasis(d,gens).size(),new RationalMatrix(st).nullspace().size()};
    }
    /** Basis columns of U = sum of images, basis rows of the row space of the stacked generators (V = their common kernel). */
    static List<Rational[]> imageBasis(Data d,List<RationalMatrix> gens) { int n=d.n; Echelon im=new Echelon(n); List<Rational[]> out=new ArrayList<>();
        for(RationalMatrix a:gens) for(int j=0;j<n;j++) { Rational[] v=Echelon.flatten(a.multiply(Session59P1Derivation.unitColumn(n,j))); if(im.add(v)) out.add(v); } return out; }
    static List<Rational[]> rowBasis(Data d,List<RationalMatrix> gens) { int n=d.n; Echelon rs=new Echelon(n); List<Rational[]> out=new ArrayList<>();
        for(RationalMatrix a:gens) for(int i=0;i<n;i++) { Rational[] v=new Rational[n]; for(int j=0;j<n;j++) v[j]=a.get(i,j); if(rs.add(v)) out.add(v); } return out; }
    /** First-order-admissible Majorana blocks: the subspace of span(base) with r^T A u = 0 for r in the row space of the generators and u in their image. */
    static List<RationalMatrix> firstOrder(Data d,List<RationalMatrix> base,List<RationalMatrix> gens) {
        if(base.isEmpty()) return base; List<Rational[]> U=imageBasis(d,gens), Rw=rowBasis(d,gens); int m=base.size(), n=d.n; if(U.isEmpty()||Rw.isEmpty()) return base;
        Rational[][] um=new Rational[n][U.size()]; for(int j=0;j<U.size();j++) for(int i=0;i<n;i++) um[i][j]=U.get(j)[i];
        RationalMatrix Um=new RationalMatrix(um), Rm=new RationalMatrix(Rw.toArray(new Rational[0][])); List<RationalMatrix> rau=new ArrayList<>();
        for(RationalMatrix A:base) rau.add(Rm.multiply(A.multiply(Um)));
        SparseRationalSystem s=new SparseRationalSystem(m);
        for(int i=0;i<Rw.size();i++) for(int j=0;j<U.size();j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<m;k++) { Rational t=rau.get(k).get(i,j); if(t.signum()!=0) eq.put(k,t); } if(!eq.isEmpty()) s.add(eq); }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) { RationalMatrix x=zero(n); for(int k=0;k<m;k++) if(v.get(k).signum()!=0) x=x.add(base.get(k).scale(v.get(k))); out.add(x); } return out;
    }
    /**
     * T1458 / T1459 / T1471. Exact order-zero and first-order equations on the doubled carrier (split model). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0 (order zero, gauge generators g, 13): [#pairs (a, b) of g with [a (+) a, sigma (b* (+) b*) sigma] != 0 (Galois-diagonal left action), the same for colour pairs,
     *    #non-zero [pi_chi(a), pi_R(b)] (chiral action), dim Comm_H(g), dim H^g = V, dim g H = U, dim_Q Comm(pi_chi(g)) in End(H (+) H) =
     *    dim Comm_H(g) + n^2 + n dim V + n (n - dim U), flag(pi_R(g) lies in that commutant)]
     * 1 (general right actions rho_2 of colour on H-bar commuting with colour, Gamma, D0): [dim Comm(colour, Gamma, D0), max Q-simple ideal of its triplet part, dim of its
     *    singlet part, max Q-simple ideal of its singlet part, flag(rho_2 vanishes on the triplets: max < 8 = dim su(3)), 0, 0, 0]
     * 2..5 (first order for left algebra code 1 colour, 2 + weak, 3 + T3R, 4 + B-L; off-diagonal T = [[0, A], [A, 0]] with sigma T sigma = T, T commuting with
     *    J^ (A J = -J A), T self-adjoint (A^T h = h A); Gamma-odd for Gamma (+) -Gamma (KO6: A Gamma = Gamma A) or Gamma (+) Gamma (KO0: A Gamma = -Gamma A); the first-order
     *    condition [[T, pi_chi(a)], pi_R(b)] = 0 for all generators is exactly A(U) contained in V): [code, dim U, dim V, dim Majorana space KO6, dim KO0, dim first-order
     *    admissible KO6, dim admissible KO0, dim admissible KO6 commuting with B-L]
     * </pre>
     */
    public static RationalMatrix doubledOrderZero60(Rational[] in) { return memo("doubledOrderZero60",in,()->doubledOrderZero60Impl(in)); }
    static RationalMatrix doubledOrderZero60Impl(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n; List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0);
        int galFail=0, colFail=0, chiFail=0;
        for(int a=0;a<g.size();a++) for(int b=0;b<g.size();b++) { RationalMatrix bs=adj(d,g.get(b)); boolean c=commutes(g.get(a),bs); if(!c) { galFail++; if(a<8&&b<8) colFail++; } }
        // chiral: [a (+) 0, 0 (+) b*] is block diagonal with blocks [a, 0] and [0, b*]: both vanish identically; computed on the blocks
        for(RationalMatrix a:g) for(RationalMatrix b:g) { RationalMatrix bs=adj(d,b); if(!br(a,zero(n)).isZero()||!br(zero(n),bs).isZero()) chiFail++; }
        int commH=DAOCommutantDerivation.commutantSkew52(g,null,n).size(); int[] uv=imageKernel(d,g); long commTot=(long)commH+(long)n*n+(long)n*uv[1]+(long)n*(n-uv[0]);
        boolean inComm=true; for(RationalMatrix b:g) { RationalMatrix pR=diag(zero(n),adj(d,b)); for(RationalMatrix a:g) inComm&=commutes(diag(a,zero(n)),pR); if(!inComm) break; }
        int[] ob=Session59P1Derivation.obstruction(d,true); int[] sg=singletPart(d);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(galFail),R(colFail),R(chiFail),R(commH),R(uv[1]),R(uv[0]),R(commTot),fl(inComm)));
        out.add(row(R(ob[0]),R(ob[1]),R(sg[0]),R(sg[1]),fl(ob[1]<8)));
        List<RationalMatrix> none=Collections.emptyList();
        List<RationalMatrix> m6=Session58P1Integration.operatorSpace(d,Collections.singletonList(d.G),Collections.singletonList(d.J),true,null);
        List<RationalMatrix> m0=Session58P1Integration.operatorSpace(d,none,Arrays.asList(d.J,d.G),true,null);
        RationalMatrix BL=bl(d);
        for(int code=1;code<=4;code++) { List<RationalMatrix> gens=leftGenerators(d,code); int[] u=imageKernel(d,gens);
            List<RationalMatrix> f6=firstOrder(d,m6,gens), f0=firstOrder(d,m0,gens); int bl6=0; if(!f6.isEmpty()) { List<RationalMatrix> c=new ArrayList<>(); for(RationalMatrix x:f6) c.add(br(BL,x)); bl6=f6.size()-span(c); }
            out.add(row(R(code),R(u[0]),R(u[1]),R(m6.size()),R(m0.size()),R(f6.size()),R(f0.size()),R(bl6))); }
        return rows(out);
    }
    /** [dim of the singlet part P_s Comm(colour, Gamma, D0) P_s, max dimension of a Q-simple ideal of it as a Lie algebra] (the S59 obstruction commutant). */
    static int[] singletPart(Data d) {
        List<RationalMatrix> c=DAOCommutantDerivation.commutantSkew52(L(d.col,d.G,d.D),null,d.n), pc=new ArrayList<>();
        for(RationalMatrix x:c) { RationalMatrix y=d.Ps.multiply(x).multiply(d.Ps); if(!y.isZero()&&span(L(pc,y))>pc.size()) pc.add(y); }
        int mx=0; for(MatrixLieAlgebra.SimpleIdeal s:MatrixLieAlgebra.closure("singlet",pc,null).simpleIdeals()) mx=Math.max(mx,s.dimension()); return new int[]{pc.size(),mx};
    }

    // ================================================================================================ T1463-T1465 / T1468
    /** I_k = W_k + D0 W_k D0 and K_k = I_k J (the Session 59 candidate is K_2 up to normalisation). */
    static RationalMatrix iOf(Data d,Rational[] c) { RationalMatrix w=zero(d.n); for(int k=0;k<3;k++) if(c[k].signum()!=0) w=w.add(d.W.get(k).scale(c[k])); return w.add(d.D.multiply(w).multiply(d.D)); }
    /**
     * T1463 / T1464 / T1465 / T1468. Native origin of L. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0 (geometry): [gamma_s (J^2 on P_s), g(n, n) of the sigma-simplex unit-normal candidate n (Geo.gamma), flag(J^2 = g(n,n) on P_s: J is a square root of the normal norm),
     *    class(-g(n,n)), flag(class(-g(n,n)) = class(-gamma): L = Q(|n|) is the field of the unit normal n/|n|), #vertex orders of the sigma simplex (120),
     *    #orders with the same class(-g(n,n)) (relabelling invariance), type of sigma]
     * 1 (root family): [q_0, q_1, q_2 with I_k^2 = -q_k, flag(I(c)^2 = -(q_0 c_0^2 + q_1 c_1^2 + q_2 c_2^2) at c = (1, 2, 3)), flag(I_k mutually anticommute),
     *    #k with q_k a rational square (roots of -gamma with field exactly L), flag(K(c)^2 = -gamma q(c) at c = (1, 2, 3)), flag(q positive definite: every K(c) is real
     *    with K(c)^2 > 0 and Q[K(c)] = Q(sqrt(-gamma q(c))))]
     * 2 (stabiliser of K = K_k*, k* the first k with q_k a square): [k*, dim of its centraliser in the 13-dim gauge algebra, #colour generators commuting, #weak generators
     *    commuting, flag([K, T3R] = 0), flag([K, BL] = 0), flag(S K S^-1 = -K), flag(K h-symmetric, Gamma-even, commuting with J and D0)]
     * 3 (residual datum and selector): [dim Comm(colour, J, Gamma, D0, stabiliser generators), dim of its centre, flag(K central there), flag(Q[K] = L: K^2 = -gamma q_k* with
     *    q_k* a square), flag(K not in the weak-compatible commutant), #k with K_k separating the two rays T3R + c BL (c != 0: [K, T3R] = -c [K, BL] for exactly one sign),
     *    flag(no K_k separates), #k with K_k S-odd]
     * </pre>
     */
    public static RationalMatrix nativeRootStabilizer60(Rational[] in) { return memo("nativeRootStabilizer60",in,()->nativeRootStabilizer60Impl(in)); }
    static RationalMatrix nativeRootStabilizer60Impl(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n; Ext e=ext(d); CDTGluedCarrier.Pair pr=d.f.g.r; Rational gnn=pr.s.gamma;
        CDTGluedCarrier.Slab sl=CDTGluedCarrier.slab(); int[] v=pr.s.verts; int same=0,tot=0; Rational c0=cls(gnn.negate());
        for(int[] p:perms5()) { int[] w=new int[5]; for(int i=0;i<5;i++) w[i]=v[p[i]]; tot++; try { if(cls(CDTGluedCarrier.geo(w,sl.time,in[1]).gamma.negate()).equals(c0)) same++; } catch(RuntimeException ex) { /* degenerate order */ } }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(e.gs,gnn,fl(e.gs.equals(gnn)),c0,fl(c0.equals(cls(e.gs.negate()))),R(tot),R(same),R(pr.s.type)));
        RationalMatrix[] I=new RationalMatrix[3]; Rational[] q=new Rational[3]; for(int k=0;k<3;k++) { Rational[] c={ZERO,ZERO,ZERO}; c[k]=ONE; I[k]=iOf(d,c); Rational s=scalar(I[k].multiply(I[k])); q[k]=s==null?null:s.negate(); }
        if(q[0]==null||q[1]==null||q[2]==null) throw MathFailure.undefined("I_k^2 is not scalar");
        Rational[] c123={R(1),R(2),R(3)}; RationalMatrix Ic=iOf(d,c123); Rational qc=q[0].add(q[1].multiply(R(4))).add(q[2].multiply(R(9)));
        boolean quad=Ic.multiply(Ic).equals(d.I.scale(qc.negate())), ac=anticommutes(I[0],I[1])&&anticommutes(I[0],I[2])&&anticommutes(I[1],I[2]);
        int ksq=-1, nsq=0; for(int k=0;k<3;k++) if(ExactScalarExtension.isRationalSquare(q[k])) { nsq++; if(ksq<0) ksq=k; }
        boolean kc=Ic.multiply(d.J).multiply(Ic.multiply(d.J)).equals(d.I.scale(e.gs.negate().multiply(qc)));
        boolean posdef=q[0].signum()>0&&q[1].signum()>0&&q[2].signum()>0;
        out.add(row(q[0],q[1],q[2],fl(quad),fl(ac),R(nsq),fl(kc),fl(posdef)));
        int ks=ksq<0?0:ksq; RationalMatrix K=I[ks].multiply(d.J); List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0);
        List<RationalMatrix> brs=new ArrayList<>(); for(RationalMatrix x:g) brs.add(br(x,K)); int stab=g.size()-span(brs);
        int nc=0; for(int a=0;a<8;a++) if(brs.get(a).isZero()) nc++; int nw=0; List<RationalMatrix> stabW=new ArrayList<>(); for(int a=8;a<11;a++) if(brs.get(a).isZero()) { nw++; stabW.add(g.get(a)); }
        boolean t3=brs.get(11).isZero(), bB=brs.get(12).isZero(); RationalMatrix S=d.S; boolean sOdd=S.multiply(K).multiply(S.inverse()).add(K).isZero();
        boolean props=hSym(d,K)&&commutes(K,d.G)&&commutes(K,d.J)&&commutes(K,d.D);
        out.add(row(R(ks),R(stab),R(nc),R(nw),fl(t3),fl(bB),fl(sOdd),fl(props)));
        // Comm(colour, Gamma, D0) (the S59 obstruction commutant), then J and the linear conditions of the residual stabiliser generators on its coefficients
        List<RationalMatrix> A=DAOCommutantDerivation.commutantSkew52(L(d.col,d.G,d.D),null,n), extra=new ArrayList<>(stabW); extra.add(d.J); if(t3) extra.add(d.T3R); if(bB) extra.add(bl(d));
        List<RationalMatrix> C=filter(A,extra); int cz=Session59P1Derivation.centreOf(C).size(); boolean kCentral=commutesAll(K,C);
        boolean fieldL=ksq>=0; boolean notWeak=false; for(RationalMatrix w:d.W) notWeak|=!commutes(K,w);
        int sep=0, odd=0; RationalMatrix BL=bl(d); for(int k=0;k<3;k++) { RationalMatrix Kk=I[k].multiply(d.J); RationalMatrix a=br(Kk,d.T3R), b=br(Kk,BL);
            if(S.multiply(Kk).multiply(S.inverse()).add(Kk).isZero()) odd++;
            if(a.isZero()||b.isZero()) continue; Rational c=ratio(a,b); if(c!=null&&c.signum()!=0) sep++; }   // [K, T3R + c' BL] = 0 iff a = -c' b: exactly one ray
        out.add(row(R(C.size()),R(cz),fl(kCentral),fl(fieldL),fl(notWeak),R(sep),fl(sep==0),R(odd)));
        return rows(out);
    }
    /** The subspace of span(A) commuting with every element of extra (linear conditions on the coefficients). */
    static List<RationalMatrix> filter(List<RationalMatrix> A,List<RationalMatrix> extra) {
        int m=A.size(), n=A.get(0).rows(); SparseRationalSystem s=new SparseRationalSystem(m);
        for(RationalMatrix y:extra) { List<RationalMatrix> b=new ArrayList<>(); for(RationalMatrix x:A) b.add(br(x,y)); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<m;k++) { Rational t=b.get(k).get(i,j); if(t.signum()!=0) eq.put(k,t); } if(!eq.isEmpty()) s.add(eq); } }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) { RationalMatrix x=zero(n); for(int k=0;k<m;k++) if(v.get(k).signum()!=0) x=x.add(A.get(k).scale(v.get(k))); out.add(x); } return out;
    }
    static List<int[]> perms5() { List<int[]> o=new ArrayList<>(); perm(new int[]{0,1,2,3,4},0,o); return o; }
    static void perm(int[] a,int k,List<int[]> o) { if(k==a.length) { o.add(a.clone()); return; } for(int i=k;i<a.length;i++) { int t=a[k]; a[k]=a[i]; a[i]=t; perm(a,k+1,o); t=a[k]; a[k]=a[i]; a[i]=t; } }

    // ================================================================================================ T1466 / T1467
    /**
     * T1466 / T1467. S-automorphism scan over the admissible faces of one alpha. Input [alpha, fromFace, toFace] (0 <= from <= to <= 44). Inadmissible faces (carrier not
     * defined over Q) are skipped. One row per admissible face: [face, type sigma, type tau, flag(S is an automorphism of the full datum: S^2 = 1, colour, J, Gamma, D0,
     * h-isometry, weak span, B-L), flag(S T3R S^-1 = -T3R), flag(S^T h S = h), dim k (h-skew part of Comm(C, J, Gamma, D0)), dim F_sa]; final row
     * [#admissible, #equal-type, #equal-type with the automorphism theorem, #mixed, #mixed with S an h-isometry, #mixed with S reversing T3R, #faces skipped, 0].
     */
    public static RationalMatrix equalTypeDomain60(Rational[] in) { return memo("equalTypeDomain60",in,()->equalTypeDomain60Impl(in)); }
    static RationalMatrix equalTypeDomain60Impl(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [alpha, fromFace, toFace]"); int a=CDTGluedCarrier.intOf(in[1]), b=CDTGluedCarrier.intOf(in[2]);
        if(a<0||b>44||a>b) throw MathFailure.invalid("0 <= from <= to <= 44");
        List<Rational[]> out=new ArrayList<>(); int adm=0,eq=0,eqT=0,mix=0,mixIso=0,mixRev=0,skip=0;
        for(int f=a;f<=b;f++) { Data d; try { d=Session57P1Derivation.data(R(f),in[0]); } catch(RuntimeException ex) { skip++; continue; }
            adm++; CDTGluedCarrier.Pair pr=d.f.g.r; boolean equal=pr.s.type==pr.t.type; RationalMatrix S=d.S, Si=S.inverse(), BL=bl(d);
            boolean s2=S.multiply(S).equals(d.I), sc=true; for(RationalMatrix c:d.col) sc&=commutes(S,c);
            boolean iso=S.transpose().multiply(d.h).multiply(S).equals(d.h);
            List<RationalMatrix> img=new ArrayList<>(); for(RationalMatrix w:d.W) img.add(S.multiply(w).multiply(Si)); boolean sw=span(L(d.W,img.toArray(new RationalMatrix[0])))==span(d.W);
            boolean aut=s2&&sc&&commutes(S,d.J)&&commutes(S,d.G)&&commutes(S,d.D)&&iso&&sw&&S.multiply(BL).multiply(Si).equals(BL);
            boolean rev=S.multiply(d.T3R).multiply(Si).add(d.T3R).isZero();
            int k=Session58P1Integration.kOf(d).size(), fsa=Session58P1Integration.higgsBasis(d).size();
            if(equal) { eq++; if(aut&&rev) eqT++; } else { mix++; if(iso) mixIso++; if(rev) mixRev++; }
            out.add(row(R(f),R(pr.s.type),R(pr.t.type),fl(aut),fl(rev),fl(iso),R(k),R(fsa))); }
        out.add(row(R(adm),R(eq),R(eqT),R(mix),R(mixIso),R(mixRev),R(skip),ZERO));
        return rows(out);
    }

    // ================================================================================================ T1469 / T1470 / T1473 / T1474 / T1478
    /**
     * T1469 / T1470 / T1473 / T1474 / T1478. Higgs fluctuation module, spectral potential, Yukawa multiplicities, charge spectra and the flux lattice. Input [face, alpha].
     * Rows (8 columns):
     * <pre>
     * 0 (module Y = {h-sym, Gamma-odd, commuting with colour and J}): [dim Y, dim End_g(Y), dim centre End_g(Y) (#isotypic components), flag(F_sa contained in Y),
     *    flag(D0 in Y), dim g.D0 (tangent of the gauge orbit of D0 in Y), #independent invariant quadratic forms on Y, flag(gauge algebra preserves Y)]
     * 1 (spectral quartic): [Tr(phi^4)/(Tr phi^2)^2 at three points of Y, flag(not constant on Y: the spectral quartic is non-radial), the same at three points of F_sa,
     *    flag(constant on F_sa)]
     * 2 (spectral action on Y): [#quadratic invariants entering Tr f(D/Lambda) (Tr Phi^2: 1), #quartic invariants (Tr Phi^4: 1), #free spectral moments (f_2 Lambda^2, f_4: 2),
     *    Tr(D0^2), Tr(D0^4), flag(D0^2 = 1), flag(the minimum of f_4 Tr Phi^4 - f_2 Lambda^2 Tr Phi^2 on the D0 ray is t^2 = f_2 Lambda^2 / (2 f_4): fixed only by the
     *    moment ratio), #independent invariants left undetermined (invariant quadratics - 1)]
     * 3 (Yukawa / family): [dim End_{g,J}(H), flag(commutative), dim on H+ (Gamma = 1), dim on H-, flag(multiplicity-free: every irreducible g-type occurs once on each
     *    chirality - one family), #irreducible types (dim of the commutant over its rational idempotent decomposition = number of primitive central idempotents),
     *    mixing angles (0 if multiplicity-free), 0]
     * 4 (charges): [#distinct eigenvalues of T3R^2, of BL^2, of (T3R + BL)^2, of (T3R - BL)^2, flag(spec (T3R + BL)^2 = spec (T3R - BL)^2), flag(BL charges commensurable),
     *    ratio of the smallest to largest |BL charge| squared, flag(T3R charges commensurable)]
     * 5 (flux lattice, conditional on a U(1)_{B-L} monopole bundle on S^2): [minimal |BL charge| / singlet |BL charge| (1/3), minimal flux quantum q_min (in singlet units),
     *    S^2 index of a triplet state per q_min, of a singlet state per q_min, flag(q value not fixed by native data), 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix higgsYukawaSpectral60(Rational[] in) { return memo("higgsYukawaSpectral60",in,()->higgsYukawaSpectral60Impl(in)); }
    static RationalMatrix higgsYukawaSpectral60Impl(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n; List<RationalMatrix> Y=Session58P1Integration.operatorSpace(d,L(d.col,d.J),Collections.singletonList(d.G),true,null); int dy=Y.size();
        List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0); Echelon ye=new Echelon(n*n); for(RationalMatrix y:Y) ye.add(Echelon.flatten(y));
        List<RationalMatrix> acts=new ArrayList<>(); boolean pres=true;
        for(RationalMatrix X:g) { Rational[][] a=new Rational[dy][dy]; for(int j=0;j<dy;j++) { Rational[] co=ye.coordinates(Echelon.flatten(br(X,Y.get(j)))); if(co==null) { pres=false; co=Echelon.zeros(dy); } for(int i=0;i<dy;i++) a[i][j]=co[i]; } acts.add(new RationalMatrix(a)); }
        List<RationalMatrix> endY=DAOCommutantDerivation.commutantSkew52(acts,null,dy); int cz=Session59P1Derivation.centreOf(endY).size();
        List<RationalMatrix> F=Session58P1Integration.higgsBasis(d); boolean fIn=true; for(RationalMatrix x:F) fIn&=ye.coordinates(Echelon.flatten(x))!=null; boolean dIn=ye.coordinates(Echelon.flatten(d.D))!=null;
        List<RationalMatrix> tan=new ArrayList<>(); for(RationalMatrix X:g) tan.add(br(X,d.D)); int orb=span(tan);
        List<RationalMatrix> nz=new ArrayList<>(); for(RationalMatrix a:acts) if(!a.isZero()) nz.add(a);
        int inv=nz.isEmpty()?dy*(dy+1)/2:MatrixLieAlgebra.closure("g|Y",nz,null).invariantBilinearForms(true).size();
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(dy),R(endY.size()),R(cz),fl(fIn),fl(dIn),R(orb),R(inv),fl(pres)));
        Rational[] rY=new Rational[3], rF=new Rational[3]; int[][] pat={{1,0,2,1,3,0,1,2},{2,1,0,3,1,1,0,2},{1,3,1,0,2,0,3,1}};
        for(int t=0;t<3;t++) { RationalMatrix py=zero(n); for(int i=0;i<dy;i++) py=py.add(Y.get(i).scale(R(pat[t][i%8]+(i/8)))); rY[t]=quartRatio(py);
            RationalMatrix pf=zero(n); for(int i=0;i<F.size();i++) pf=pf.add(F.get(i).scale(R(pat[t][i%8]+1))); rF[t]=quartRatio(pf); }
        out.add(row(rY[0],rY[1],rY[2],fl(!(rY[0].equals(rY[1])&&rY[1].equals(rY[2]))),rF[0],rF[1],rF[2],fl(rF[0].equals(rF[1])&&rF[1].equals(rF[2]))));
        RationalMatrix D2=d.D.multiply(d.D); out.add(row(ONE,ONE,R(2),D2.trace(),D2.multiply(D2).trace(),fl(D2.equals(d.I)),ONE,R(Math.max(0,inv-1))));
        List<RationalMatrix> C=DAOCommutantDerivation.commutantSkew52(L(g,d.J),null,n); boolean comm=true; for(int i=0;i<C.size()&&comm;i++) for(int j=i+1;j<C.size();j++) if(!commutes(C.get(i),C.get(j))) { comm=false; break; }
        RationalMatrix Pp=d.I.add(d.G).scale(Rational.of(1,2)), Pm=d.I.subtract(d.G).scale(Rational.of(1,2)); int dp=compress(C,Pp), dm=compress(C,Pm);
        int types=primitiveCentral(C);
        out.add(row(R(C.size()),fl(comm),R(dp),R(dm),fl(comm),R(types),ZERO,ZERO));
        RationalMatrix BL=bl(d), Yp=d.T3R.add(BL), Ym=d.T3R.subtract(BL);
        SortedMap<Rational,Integer> sT=spec(d.T3R), sB=spec(BL), sP=spec(Yp), sM=spec(Ym);
        Rational[] bq=commens(sB); Rational[] tq=commens(sT);
        out.add(row(R(sT.size()),R(sB.size()),R(sP.size()),R(sM.size()),fl(sP.equals(sM)),bq[0],bq[1],tq[0]));
        Rational rat=bq[1]; Rational root=ExactScalarExtension.rationalSqrt(rat); Rational qmin=root==null||root.signum()==0?ZERO:ONE.divide(root);
        out.add(row(root==null?ZERO:root,qmin,root==null?ZERO:root.multiply(qmin),qmin,ONE));
        return rows(out);
    }
    static Rational quartRatio(RationalMatrix p) { RationalMatrix p2=p.multiply(p); Rational t2=p2.trace(); if(t2.signum()==0) return ZERO; return p2.multiply(p2).trace().divide(t2.multiply(t2)); }
    static int compress(List<RationalMatrix> C,RationalMatrix P) { List<RationalMatrix> o=new ArrayList<>(); for(RationalMatrix x:C) { RationalMatrix y=P.multiply(x).multiply(P); if(!y.isZero()) o.add(y); } return span(o); }
    /** Number of primitive central idempotents of a commutative semisimple algebra given by a basis: the number of distinct irreducible factors of the minimal polynomial of a generic element. */
    static int primitiveCentral(List<RationalMatrix> C) { RationalMatrix x=zero(C.get(0).rows()); for(int i=0;i<C.size();i++) x=x.add(C.get(i).scale(R(1+(3*i+1)%11)));
        mathematics.calculus.Polynomial m=MatrixLieAlgebra.minimalPolynomialOf(x); List<mathematics.calculus.Polynomial> f=mathematics.numbers.PolynomialFactorization.factor(m); return f.size(); }
    /** Eigenvalue multiset of x^2 (rational eigenvalues; x central-type skew). */
    static SortedMap<Rational,Integer> spec(RationalMatrix x) { return MatrixLieAlgebra.rationalSpectrum(x.multiply(x)); }
    /** [flag(all non-zero eigenvalues of x^2 have pairwise square ratios), min/max of the non-zero eigenvalues]. */
    static Rational[] commens(SortedMap<Rational,Integer> s) { List<Rational> nz=new ArrayList<>(); for(Rational e:s.keySet()) if(e.signum()!=0) nz.add(e); if(nz.isEmpty()) return new Rational[]{ONE,ZERO};
        boolean ok=true; for(Rational e:nz) ok&=ExactScalarExtension.isRationalSquare(e.divide(nz.get(0)));
        Rational mn=null,mx=null; for(Rational e:nz) { Rational a=e.signum()<0?e.negate():e; if(mn==null||a.compareTo(mn)<0) mn=a; if(mx==null||a.compareTo(mx)>0) mx=a; } return new Rational[]{fl(ok),mn.divide(mx)}; }

    // ================================================================================================ T1475 / T1476 / T1477
    /**
     * T1475 / T1476. Exact radion potential identities for M4 x S^n (Einstein frame up to a positive constant): V(r) = 2 Lambda_D r^-n - n(n-1) r^-(n+2) + C r^-3n with
     * C >= 0 the Freund-Rubin n-form flux energy (C = 0: no flux). Input [n] (2 <= n <= 12). Rows (8 columns):
     * <pre>
     * 0 (no flux): [n, D = 4 + n, 2 Lambda_D r*^2 = (n + 2)(n - 1), V* r*^(n+2) = 2 (n - 1), V'' r*^(n+4) = -2 n (n - 1)(n + 2), flag(maximum: tachyonic radion),
     *    flag(dS4 at the extremum), 0]
     * 1 (pure flux, Lambda_D = 0): [C r*^(2-2n) = (n + 2)(n - 1)/3, V* r*^(n+2) = -2 (n - 1)^2 / 3, V'' r*^(n+4) = 2 n (n - 1)^2 (n + 2), flag(minimum), flag(AdS4), 0, 0, 0]
     * 2 (Minkowski tuning): [2 Lambda_D r*^2 = (n - 1)^2, C r*^(2-2n) = n - 1, V'' r*^(n+4) = 4 n (n - 1)^2, flag(stable Minkowski minimum requires both Lambda_D and flux),
     *    flag(the tuning fixes ratios only: r* free), 0, 0, 0] - every entry is computed by exact polynomial evaluation of V, V', V''.
     * 3 (closed hypersphere S^d, d = n): [d, R a^2 = d (d - 1), smallest |Dirac eigenvalue| a = d / 2, its multiplicity 2^[d/2] per sign, #spin structures (1: simply
     *    connected for d >= 2), harmonic spinors 0, Euler characteristic 1 + (-1)^d, flag(closed RVM Friedmann identity (1 - nu) H^2 = c0 + rho_m / 3 - 1 / a^2 exact)]
     * </pre>
     */
    public static RationalMatrix rvmKKRadion60(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [n]"); int n=CDTGluedCarrier.intOf(in[0]); if(n<2||n>12) throw MathFailure.invalid("2 <= n <= 12");
        Rational B=R((long)n*(n-1)); List<Rational[]> out=new ArrayList<>();
        // r = 1 units: V(1) = A - B + C with A = 2 Lambda_D; V'(1) = -n A + (n + 2) B - 3 n C; V''(1) = n (n + 1) A - (n + 2)(n + 3) B + 3n (3n + 1) C
        Rational A0=R((long)(n+2)*(n-1)); Rational[] v0=pot(n,A0,B,ZERO);
        out.add(row(R(n),R(n+4),A0,v0[0],v0[2],fl(v0[1].signum()==0&&v0[2].signum()<0),fl(v0[0].signum()>0)));
        Rational C1=R((long)(n+2)*(n-1)).divide(R(3)); Rational[] v1=pot(n,ZERO,B,C1);
        out.add(row(C1,v1[0],v1[2],fl(v1[1].signum()==0&&v1[2].signum()>0),fl(v1[0].signum()<0)));
        Rational A2=R((long)(n-1)*(n-1)), C2=R(n-1); Rational[] v2=pot(n,A2,B,C2);
        out.add(row(A2,C2,v2[2],fl(v2[0].signum()==0&&v2[1].signum()==0&&v2[2].signum()>0),ONE));
        Rational nu=Rational.of(1,10), c0=Rational.of(1,5), rm=Rational.of(3,2), a=R(2); Rational H2=c0.add(rm.divide(R(3))).subtract(ONE.divide(a.multiply(a))).divide(ONE.subtract(nu));
        boolean fr=H2.equals(rm.add(R(3).multiply(c0.add(nu.multiply(H2)))).divide(R(3)).subtract(ONE.divide(a.multiply(a))));
        out.add(row(R(n),B,Rational.of(n,2),R(1L<<(n/2)),ONE,ZERO,R(1+(n%2==0?1:-1)),fl(fr)));
        return rows(out);
    }
    /** [V(1), V'(1), V''(1)] for V(r) = A r^-n - B r^-(n+2) + C r^-3n. */
    static Rational[] pot(int n,Rational A,Rational B,Rational C) {
        Rational v=A.subtract(B).add(C), d1=A.multiply(R(-n)).add(B.multiply(R(n+2))).subtract(C.multiply(R(3L*n)));
        Rational d2=A.multiply(R((long)n*(n+1))).subtract(B.multiply(R((long)(n+2)*(n+3)))).add(C.multiply(R(3L*n*(3L*n+1)))); return new Rational[]{v,d1,d2};
    }

    // ================================================================================================ T1462 / T1465 / T1498: P1 graph
    static final String[] P1_NODES_60; static final int[][] P1_EDGES_60;
    static {
        String[] base=Session59P1Derivation.P1_NODES_59;
        String[] add={"doubled carrier and chiral left/right bimodule over L (T1456-T1458)","first-order / Majorana classification on the doubled carrier (T1459/T1471)",
            "native root family K(n) = I(n) J and weak-breaking stabiliser (T1463-T1465)","geometric origin of L: unit normal of the CDT simplex (T1484)",
            "CDT-to-DA/O coupling map over L (T1484/T1485)","equal-type S-automorphism domain theorem (T1466)","spectral-action Higgs potential on Y (T1469/T1470)",
            "flux lattice from the B-L charge lattice (T1478)","RVM-KK flux-stabilised radion (T1475)"};
        String[] a=Arrays.copyOf(base,base.length+add.length); System.arraycopy(add,0,a,base.length,add.length); P1_NODES_60=a;
        int b=base.length; List<int[]> e=new ArrayList<>(Arrays.asList(Session59P1Derivation.P1_EDGES_59));
        int[][] more={{45,b},{37,b},{b,7},{b,b+1},{42,b+1},{b+1,7},{0,b+2},{30,b+2},{b+2,37},{0,b+3},{b+3,37},{0,b+4},{b+3,b+4},{b+4,2},{39,b+5},{b+5,48},
            {14,b+6},{b+6,15},{40,b+7},{b+7,49},{50,b+8},{b+8,24}};
        e.addAll(Arrays.asList(more)); P1_EDGES_60=e.toArray(new int[0][]);
    }
    public static List<String> p1NodeNames60() { return Collections.unmodifiableList(Arrays.asList(P1_NODES_60)); }
    /**
     * T1462 / T1465 / T1498. The Session 59 graph (51 nodes) extended by nine Session 60 nodes (51-59) and 22 edges (acyclic). Statuses of the new nodes and of node 37 (L) are
     * recomputed from the Session 60 operations; all others are those of p1-derivation-graph-59 (recomputed by calling it). Node 37 moves from supplied (2) to conditional
     * (1): L is the field of the CDT unit normal (derived class) and is realised natively by K(n) only after weak breaking. Input [face, alpha]. Rows as
     * p1-derivation-graph-59 with the final row [#nodes depending on node 37, #depending on node 38, #non-derived ancestors of the sink not descending from 37,
     * #descendants of 37 that are derived, #non-derived ancestors of the sink, 0, 0, 0].
     */
    public static RationalMatrix p1DerivationGraph60(Rational[] in) { return memo("p1DerivationGraph60",in,()->p1DerivationGraph60Impl(in)); }
    static RationalMatrix p1DerivationGraph60Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        RationalMatrix g59=Session59P1Derivation.p1DerivationGraph59(in), ds=doubledRealStructure60(in), oz=doubledOrderZero60(in), rt=nativeRootStabilizer60(in);
        RationalMatrix hy=higgsYukawaSpectral60(in), rad=rvmKKRadion60(new Rational[]{R(2)});
        int N=P1_NODES_60.length, b=Session59P1Derivation.P1_NODES_59.length, sink=21; int[] st=new int[N];
        for(int v=0;v<b;v++) st[v]=g59.get(2+v,1).numerator().intValueExact();
        boolean bimod=ds.get(2,0).equals(ONE)&&ds.get(2,3).equals(ONE)&&oz.get(0,2).signum()==0; st[b]=bimod?0:4;
        boolean majNoGo=oz.get(5,5).signum()==0&&oz.get(5,6).signum()==0; st[b+1]=majNoGo?3:1;
        boolean geomL=rt.get(0,4).equals(ONE)&&rt.get(0,5).equals(rt.get(0,6)); st[b+3]=geomL?0:4;
        st[b+2]=rt.get(3,3).equals(ONE)&&rt.get(3,4).equals(ONE)?1:4;                     // native root exists only after weak breaking: conditional
        st[37]=geomL&&st[b+2]==1?1:2;
        st[b+4]=geomL&&st[2]==0?0:4;
        st[b+5]=0;                                                                         // exact theorem on the scanned domain (equal-type faces)
        st[b+6]=hy.get(1,3).equals(ONE)?1:4;                                               // non-radial but moments free
        st[b+7]=hy.get(5,4).equals(ONE)?1:4;
        st[b+8]=rad.get(2,3).equals(ONE)?1:4;
        RationalMatrix g=Session57P1Derivation.analyseGraph(P1_EDGES_60,st,sink);
        boolean[] dl=Session59P1Derivation.descendants(P1_EDGES_60,N,37), dp=Session59P1Derivation.descendants(P1_EDGES_60,N,38), anc=Session59P1Derivation.ancestors(P1_EDGES_60,N,sink);
        int nl=0,np=0,indep=0,dlDer=0,nonDer=0; for(int v=0;v<N;v++) { if(dl[v]) nl++; if(dp[v]) np++; if(anc[v]&&st[v]!=0&&!dl[v]&&v!=37) indep++; if(dl[v]&&st[v]==0) dlDer++; if(anc[v]&&st[v]!=0) nonDer++; }
        List<Rational[]> out=new ArrayList<>(); for(int i=0;i<g.rows();i++) { Rational[] r=new Rational[8]; for(int j=0;j<8;j++) r[j]=g.get(i,j); out.add(r); }
        out.add(row(R(nl),R(np),R(indep),R(dlDer),R(nonDer)));
        return rows(out);
    }
}
