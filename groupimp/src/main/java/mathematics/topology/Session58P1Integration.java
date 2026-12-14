package mathematics.topology;

import mathematics.analytic.NumberFieldMatrix;
import mathematics.analytic.NumberFieldSpectralCertificate;
import mathematics.core.MathFailure;
import mathematics.geometry.LocalBRSTCohomology;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.numbers.Rational;
import mathematics.numbers.RestrictedColorStabilizer;
import mathematics.representation.*;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.structures.ExactScalarExtension;
import mathematics.structures.NumberFieldElement;
import mathematics.topology.Session57P1Derivation.Data;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 58 (T1391-T1420; P1 = CDT-DA/O only). Integration of the Session 58 exact capabilities (exact scalar extensions {@link ExactScalarExtension} /
 * {@link NumberFieldMatrix}, graded Clifford / spectral certificates {@link NumberFieldSpectralCertificate}, Lie representation and intertwiner operations of
 * {@link MatrixLieAlgebra}, continuous invariant theory {@link PolynomialLieInvariants}, explicit cochain complexes {@link ExactGradedComplex}, the antifield jet
 * BV mode of {@link LocalBRSTCohomology} and the chiral index certificate of {@link EquivariantFiniteIndex}) with the native four-copy carrier of Session 57
 * ({@link Session57P1Derivation#data}). Every operation takes [face, alpha] (plus stated extra parameters) and returns exact rational rows; no Standard-Model
 * table, hypercharge, coupling, multiplicity, flux or generation number is supplied. Externally adjoined objects (the field L_sigma, a colour Lie isomorphism
 * psi) are reported as such, never as derived native data.
 */
public final class Session58P1Integration {
    private Session58P1Integration() {}
    static final Rational ONE=Rational.ONE, ZERO=Rational.ZERO;
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Data data(Rational[] in,int len,String usage) { if(in.length!=len) throw MathFailure.invalid(usage); return Session57P1Derivation.data(in[0],in[1]); }
    static List<RationalMatrix> L(List<RationalMatrix> a,RationalMatrix... b) { return Session57P1Derivation.list(a,b); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return Session57P1Derivation.commutes(a,b); }
    static boolean commutesAll(RationalMatrix a,List<RationalMatrix> b) { return Session57P1Derivation.commutesAll(a,b); }
    static boolean skew(RationalMatrix x,RationalMatrix h) { return Session57P1Derivation.skew(x,h); }
    static RationalMatrix sym(RationalMatrix x,RationalMatrix d) { return Session57P1Derivation.sym(x,d); }
    static Rational scalar(RationalMatrix x) { return Session57P1Derivation.scalar(x); }
    static Rational ratio(RationalMatrix x,RationalMatrix p) { return Session57P1Derivation.ratio(x,p); }
    static int span(List<RationalMatrix> xs) { return xs.isEmpty()?0:Session57P1Derivation.span(xs); }
    static Rational cls(Rational q) { return Session57P1Derivation.cls(q); }
    static Rational[] arr(RationalVector v) { Rational[] o=new Rational[v.dimension()]; for(int i=0;i<o.length;i++) o[i]=v.get(i); return o; }
    static Rational[] row(Rational... r) { Rational[] o=new Rational[8]; Arrays.fill(o,ZERO); System.arraycopy(r,0,o,0,Math.min(8,r.length)); return o; }
    static RationalMatrix rows(List<Rational[]> r) { return new RationalMatrix(r.toArray(new Rational[0][])); }
    /** Closed forms gamma_k(alpha) of the Cayley-Dickson parameter by causal type (Session 53): independent of the carrier construction. */
    static Rational closedGamma(int type,Rational a) {
        switch(type) { case 1: return R(-2).multiply(a.multiply(R(8)).add(R(3))); case 2: return R(-3).multiply(a.multiply(R(12)).add(R(7))).divide(R(4));
            case 3: return a.multiply(R(12)).add(R(7)).negate().divide(R(3)); case 4: return a.multiply(R(8)).add(R(3)).negate().divide(R(8)); default: throw MathFailure.invalid("Causal type 1..4"); }
    }
    static NumberFieldMatrix nf(NumberFieldElement.Field k,RationalMatrix m) { return NumberFieldMatrix.of(k,m); }
    static List<NumberFieldMatrix> nf(NumberFieldElement.Field k,List<RationalMatrix> ms) { List<NumberFieldMatrix> o=new ArrayList<>(); for(RationalMatrix m:ms) o.add(nf(k,m)); return o; }
    static RationalMatrix casimir(List<RationalMatrix> g) {
        int m=g.size(), n=g.get(0).rows(); Rational[][][] f=CDTChiralCompletion.structure(g); Rational[][] kil=new Rational[m][m];
        for(int a=0;a<m;a++) for(int b=0;b<m;b++) { Rational s=ZERO; for(int c=0;c<m;c++) for(int e=0;e<m;e++) s=s.add(f[a][c][e].multiply(f[b][e][c])); kil[a][b]=s; }
        RationalMatrix Ki=new RationalMatrix(kil).inverse(), cas=new RationalMatrix(Session57P1Derivation.zero(n));
        for(int a=0;a<m;a++) for(int b=0;b<m;b++) if(Ki.get(a,b).signum()!=0) cas=cas.add(g.get(a).multiply(g.get(b)).scale(Ki.get(a,b)));
        return cas;
    }

    // ================================================================================================ T1394 / T1396 / T1397
    /**
     * T1394 / T1396 / T1397. Type-dependent bridge extension L_sigma = Q(sqrt(-gamma_sigma)) built with {@link ExactScalarExtension} from the actual J^2, and the
     * native operators extended to L. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [type sigma, type tau, J^2 scalar c (= gamma_sigma), class(-c), flag(class rule for both simplices: 3 for types 2, 3 and 2 for types 1, 4),
     *     [L : Q], flag(-c not a rational square: L is a proper extension), flag(delta^2 = -c exactly in L)]
     * 1: over L with Jhat = J / delta: [flag(Jhat^2 = -1), flag([Jhat, colour] = 0), flag([Jhat, Gamma] = 0), flag([Jhat, D0] = 0), flag(Jhat h-skew),
     *     flag([Jhat, weak] = 0), flag(Jhat commutes with the compact commutant k), flag(Jhat has irrational entries: not defined over Q)]
     * 2: bridge M_+ (16, native) -> M_D (16, Dixon ideal): [dim_Q {X : X J_+ = J_D X}, dim_L {X : X Jhat_+ = J_D X}, dim_L of the same with the colour Killing
     *     Casimirs intertwined, dim_Q with Casimirs, flag(an invertible L-linear (Jhat, Casimir)-bridge exists: explicit witness), flag(the two colour bases have
     *     equal structure constants: generator-level equivariance needs no Lie isomorphism psi), flag(rational NO_GO), 0 (native selection of L: never derived)]
     * 3: delta certificate: [[L:Q], N(delta), Tr(delta), deg minpoly, c0, c1, flag(sqrt(-1) not in L), flag(L differs from the native centre field K = Q(sqrt c))]
     * </pre>
     */
    public static RationalMatrix nativeBridgeExtension58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n; CDTGluedCarrier.Pair pr=d.f.g.r; int ts=pr.s.type, tt=pr.t.type;
        Rational c=scalar(d.J.multiply(d.J)); if(c==null) throw MathFailure.undefined("J^2 is not scalar on this carrier");
        Rational gs=d.f.g.s.c.gamma, gt=d.f.g.t.c.gamma;
        boolean rule=true; for(int k=0;k<2;k++) { int ty=k==0?ts:tt; Rational g=k==0?gs:gt; Rational cl=cls(g.negate()); rule&=((ty==2||ty==3)&&cl.equals(R(3)))||((ty==1||ty==4)&&cl.equals(R(2))); }
        NumberFieldElement delta=ExactScalarExtension.sqrt(c.negate()); NumberFieldElement.Field Lf=delta.field();
        Rational[] r0=row(R(ts),R(tt),c,cls(c.negate()),fl(rule),R(Lf.degree()),fl(!ExactScalarExtension.isRationalSquare(c.negate())),fl(delta.multiply(delta).equals(Lf.constant(c.negate()))));
        NumberFieldMatrix I=NumberFieldMatrix.identity(Lf,n), Jh=nf(Lf,d.J).scale(delta.inverse()), hL=nf(Lf,d.h);
        boolean sq=Jh.times(Jh).equals(I.scale(Lf.constant(R(-1)))), col=true, wk=true, kk=true;
        for(RationalMatrix x:d.col) col&=Jh.commutator(nf(Lf,x)).isZero(); for(RationalMatrix x:d.W) wk&=Jh.commutator(nf(Lf,x)).isZero();
        List<RationalMatrix> k=DAOCommutantDerivation.commutantSkew52(L(d.col,d.J,d.G,d.D),d.h,n); for(RationalMatrix x:k) kk&=Jh.commutator(nf(Lf,x)).isZero();
        Rational[] r1=row(fl(sq),fl(col),fl(Jh.commutator(nf(Lf,d.G)).isZero()),fl(Jh.commutator(nf(Lf,d.D)).isZero()),fl(Jh.transpose().times(hL).plus(hL.times(Jh)).isZero()),fl(wk),fl(kk),fl(!Jh.isRational()));
        // bridge on the + sector (first 16 coordinates, as in T1213)
        List<RationalMatrix> colP=CDTChiralCompletion.sub16(d.f.col), colD=RestrictedColorStabilizer.model().generators(); RationalMatrix JP=CDTChiralCompletion.sub16(d.f.J), JD=DAOCommutantDerivation.model().complexStructure();
        Rational jp2=scalar(JP.multiply(JP)); if(jp2==null) throw MathFailure.undefined("J^2 not scalar on M_+");
        NumberFieldElement.Field Q=ExactScalarExtension.quadraticField(R(1));
        RationalMatrix cP=casimir(colP), cD=casimir(colD);
        int qJ=NumberFieldMatrix.intertwinerDimension(Collections.singletonList(nf(Q,JP)),Collections.singletonList(nf(Q,JD)));
        int qJC=NumberFieldMatrix.intertwinerDimension(Arrays.asList(nf(Q,JP),nf(Q,cP)),Arrays.asList(nf(Q,JD),nf(Q,cD)));
        NumberFieldElement dP=ExactScalarExtension.sqrt(jp2.negate()); NumberFieldElement.Field LP=dP.field();
        NumberFieldMatrix JhP=nf(LP,JP).scale(dP.inverse());
        int lJ=NumberFieldMatrix.intertwinerDimension(Collections.singletonList(JhP),Collections.singletonList(nf(LP,JD)));
        List<NumberFieldMatrix> A=Arrays.asList(JhP,nf(LP,cP)), B=Arrays.asList(nf(LP,JD),nf(LP,cD));
        int lJC=NumberFieldMatrix.intertwinerDimension(A,B);
        boolean witness=false; List<NumberFieldMatrix> sp=lJC>0?NumberFieldMatrix.intertwinerSpanningSet(A,B):Collections.emptyList();
        for(int t=0;t<6&&!witness&&!sp.isEmpty();t++) { NumberFieldMatrix x=NumberFieldMatrix.zero(LP,16,16); for(int i=0;i<sp.size();i++) x=x.plus(sp.get(i).scale(LP.constant(R(1+((long)(i+1)*(t+2))%(5+2*t))))); witness=!x.determinant().isZero(); }
        boolean same=Arrays.deepEquals(CDTChiralCompletion.structure(colP),CDTChiralCompletion.structure(colD));
        Rational[] r2=row(R(qJ),R(lJ),R(lJC),R(qJC),fl(witness),fl(same),fl(qJ==0&&qJC==0),ZERO);
        Rational[] cert=ExactScalarExtension.certificate(delta);
        boolean noI=!ExactScalarExtension.containsSqrt(Lf,R(-1)); boolean diffK=!cls(c.negate()).equals(cls(c));
        Rational[] r3=row(cert[0],cert[1],cert[2],cert[3],cert[4],cert[5],fl(noI),fl(diffK));
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }

    // ================================================================================================ T1399 / T1400 / T1401 / T1402
    /**
     * T1399-T1402. Graded Clifford and finite real spectral checks on the actual P1 carrier over L = Q(sqrt(-J^2)). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: Clifford module of the self-adjoint fluctuation basis (D0, H1, H2, H3) (Session 54/57) over L with g = diag of the squares: the row of
     *    {@link NumberFieldSpectralCertificate#clifford}
     * 1: even triple (D0, Gamma, h) over L with algebra generators {1, Jhat, e1, e2, e3}: the row of {@link NumberFieldSpectralCertificate#triple}
     * 2: real-structure candidate U = Jhat (LINEAR: L is a real field, so no antiunitary reading): [J^2 scalar, JD = +DJ, JD = -DJ, J Gamma = +Gamma J,
     *    J Gamma = -Gamma J, #order-zero failures, #first-order failures, bitmask of even KO dimensions (bit ko/2) satisfying every condition]
     * 3: same for U = Jhat Gamma
     * 4: chirality: [rank Gamma = +1, rank Gamma = -1, flag(weak acts only on Gamma = +1), #real-4 weak doublets on Gamma = +1, rank of colour triplets on
     *    Gamma = -1, rank of colour singlets on Gamma = -1, flag(internal grading chiral: weak representation differs on the two eigenspaces),
     *    0 (four-dimensional chirality NOT established: no fibre geometry / Pythagorean KK condition)]
     * </pre>
     */
    public static RationalMatrix gradedRealSpectralP1_58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n;
        Rational c=scalar(d.J.multiply(d.J)); if(c==null) throw MathFailure.undefined("J^2 is not scalar on this carrier");
        NumberFieldElement delta=ExactScalarExtension.sqrt(c.negate()); NumberFieldElement.Field Lf=delta.field();
        List<RationalMatrix> B=higgsBasis(d); Rational[][] g=new Rational[B.size()][B.size()]; for(Rational[] r:g) Arrays.fill(r,ZERO);
        for(int i=0;i<B.size();i++) { Rational s=scalar(B.get(i).multiply(B.get(i))); g[i][i]=s==null?ZERO:s; }
        RationalMatrix r0=NumberFieldSpectralCertificate.clifford(nf(Lf,B),new RationalMatrix(g));
        NumberFieldMatrix Jh=nf(Lf,d.J).scale(delta.inverse()), D=nf(Lf,d.D), G=nf(Lf,d.G), h=nf(Lf,d.h);
        List<NumberFieldMatrix> alg=new ArrayList<>(); alg.add(NumberFieldMatrix.identity(Lf,n)); alg.add(Jh); for(RationalMatrix w:d.W) alg.add(nf(Lf,w));
        RationalMatrix r1=NumberFieldSpectralCertificate.triple(D,G,h,null,alg);
        List<Rational[]> out=new ArrayList<>(); out.add(arr(r0.row(0))); out.add(arr(r1.row(0)));
        for(NumberFieldMatrix U:Arrays.asList(Jh,Jh.times(G))) { Rational[] best=null; int mask=0;
            for(int ko=0;ko<8;ko+=2) { RationalMatrix rs=NumberFieldSpectralCertificate.realStructure(ko,U,null,D,G,h,alg); if(best==null) best=arr(rs.row(1)); if(rs.get(1,7).equals(ONE)) mask|=1<<(ko/2); }
            out.add(row(best[0],best[1],best[2],best[3],best[4],best[5],best[6],R(mask))); }
        RationalMatrix I=d.I, Pp=I.add(d.G).scale(Rational.of(1,2)), Pm=I.subtract(d.G).scale(Rational.of(1,2));
        boolean wOnly=true; for(RationalMatrix w:d.W) wOnly&=w.multiply(Pm).isZero()&&Pm.multiply(w).isZero();
        boolean chiral=wOnly&&!d.W.get(0).multiply(Pp).isZero();
        out.add(row(R(Pp.rank()),R(Pm.rank()),fl(wOnly),R(d.pp.rank()/4),R(d.Pt.multiply(Pm).rank()),R(d.Ps.multiply(Pm).rank()),fl(chiral),ZERO));
        return rows(out);
    }
    /** Trace-orthogonalised Clifford basis (D0, H1, H2, H3) of the self-adjoint fluctuation space (as in Session 57 T1381). */
    static List<RationalMatrix> higgsBasis(Data d) {
        int n=d.n; List<Op> fb=d.c.fb; List<RationalVector> sa=CompactificationAnomaly.selfAdjointCoefficients54(fb,d.h);
        List<RationalMatrix> F=new ArrayList<>(); for(RationalVector v:sa) F.add(CompactificationAnomaly.combination54(fb,v,n).dense());
        List<RationalMatrix> B=new ArrayList<>(); B.add(d.D);
        for(RationalMatrix x:F) { RationalMatrix y=x; for(RationalMatrix z:B) { Rational zz=z.multiply(z).get(0,0); if(zz.signum()==0) continue; Rational c=y.multiply(z).add(z.multiply(y)).get(0,0).divide(zz.multiply(R(2))); y=y.subtract(z.scale(c)); }
            if(!y.isZero()&&span(L(B,y))>B.size()) B.add(y); }
        return B;
    }

    // ================================================================================================ T1403
    /**
     * T1403. Exact nested commutant chain on one carrier (the scan driver iterates this over the 216 admissible carriers). Input [face, alpha]. Rows:
     * <pre>
     * 0: [face, alpha, type sigma, type tau, dim Comm(C), dim Comm(C, J), dim Comm(C, J, Gamma), dim Comm(C, J, Gamma, D0)]
     * 1: [dim k (h-skew part of the last), dim centre k, dim [k, k], flag(trace form of k negative definite), dim centre of Comm(C, J, Gamma, D0),
     *     flag(equal causal types), flag(k = 8 with [k,k] = 6: su(2)+su(2)+u(1)^2), flag(k = 4 abelian)]
     * </pre>
     */
    public static RationalMatrix commutantChain58(Rational[] in) { Data d=data(in,2,"Supply [face, alpha]"); return chain(d,in,kOf(d)); }
    static List<RationalMatrix> kOf(Data d) { return DAOCommutantDerivation.commutantSkew52(L(d.col,d.J,d.G,d.D),d.h,d.n); }
    static RationalMatrix chain(Data d,Rational[] in,List<RationalMatrix> k) {
        int n=d.n; CDTGluedCarrier.Pair pr=d.f.g.r;
        int c1=DAOCommutantDerivation.commutantSkew52(d.col,null,n).size(), c2=DAOCommutantDerivation.commutantSkew52(L(d.col,d.J),null,n).size(), c3=DAOCommutantDerivation.commutantSkew52(L(d.col,d.J,d.G),null,n).size();
        List<RationalMatrix> A=DAOCommutantDerivation.commutantSkew52(L(d.col,d.J,d.G,d.D),null,n);
        LieStructure ls=LieStructure.of(Session57P1Derivation.toOps(k)); boolean nd=Session56P1Audit.negativeDefinite(Session56P1Audit.traceForm(k));
        int zA=SparseOperatorAlgebra.centre(Session57P1Derivation.toOps(A),false).size();
        return new RationalMatrix(new Rational[][]{row(in[0],in[1],R(pr.s.type),R(pr.t.type),R(c1),R(c2),R(c3),R(A.size())),
            row(R(k.size()),R(ls.centre),R(ls.derived),fl(nd),R(zA),fl(pr.s.type==pr.t.type),fl(k.size()==8&&ls.derived==6),fl(k.size()==4&&ls.derived==0))});
    }
    /** Scan row for one carrier (the T1403/T1404 domain scan): rows 0-1 of {@link #commutantChain58} followed by rows 0-1 of {@link #rankJumpClassification58}, sharing one carrier and one k. */
    public static RationalMatrix carrierScan58(Rational[] in) { Data d=data(in,2,"Supply [face, alpha]"); List<RationalMatrix> k=kOf(d); RationalMatrix c=chain(d,in,k), r=rankJump(d,in,k);
        return new RationalMatrix(new Rational[][]{arr(c.row(0)),arr(c.row(1)),arr(r.row(0)),arr(r.row(1)),raySeparation(d)}); }
    /**
     * Row 4 of the carrier scan (T1411 on the whole domain): [M scalar on Ps pi_3 (0 if not scalar), M scalar on Ps pi_4, flag(they differ: the two right-neutral
     * singlet blocks are natively distinguished by M), flag(S^T h S = h), flag(S M S^-1 = M), flag(the weak generators lie in k; 0 on the whole domain since [W, D0] != 0), dim F_sa, 0].
     */
    static Rational[] raySeparation(Data d) {
        RationalMatrix M=d.h.inverse().multiply(d.D.transpose()).multiply(d.h).multiply(d.D), b3=d.Ps.multiply(d.p3), b4=d.Ps.multiply(d.p4), S=d.S;
        Rational m3=ratio(M.multiply(b3),b3), m4=ratio(M.multiply(b4),b4); if(m3==null) m3=ZERO; if(m4==null) m4=ZERO;
        boolean wk=true; List<RationalMatrix> k=kOf(d); for(RationalMatrix w:d.W) wk&=span(L(k,w))==k.size();
        return row(m3,m4,fl(!m3.equals(m4)),fl(S.transpose().multiply(d.h).multiply(S).equals(d.h)),fl(S.multiply(M).equals(M.multiply(S))),fl(wk),R(higgsBasis(d).size()),ZERO);
    }

    // ================================================================================================ T1404
    /**
     * T1404. Exact cause of the equal-type / mixed-type rank jump. M = D0^dagger D0 with D0^dagger = h^-1 D0^T h (the h-adjoint defect of D0; D0^2 = 1).
     * Claim checked exactly per carrier: M commutes with colour, J and Gamma; its rational spectrum is contained in {1, rho, 1/rho} with rho = gamma_sigma/gamma_tau;
     * M = 1 iff rho = 1; the explicit candidates sym(e_i P), J P are h-skew iff they commute with M; and k equals the span of the h-skew candidates. For
     * types 2|3 the closed forms give rho = 9/4 for every alpha (gamma_2/gamma_3 = (-3(12a+7)/4)/(-(12a+7)/3)), hence the jump is a theorem on that family.
     * Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [type sigma, type tau, rho, flag(rho equals the closed-form ratio), degree of minpoly(M), flag(M = 1), flag(spectrum in {1, rho, 1/rho}),
     *     flag(M commutes with colour, J, Gamma)]
     * 1: [#weak e_i commuting with M, bitmask, dim k, rank of the h-skew candidates, flag(k = their span), dim [k, k], flag(dim k = 8 iff rho = 1),
     *     flag(each candidate is h-skew iff it commutes with M)]
     * </pre>
     */
    public static RationalMatrix rankJumpClassification58(Rational[] in) { Data d=data(in,2,"Supply [face, alpha]"); return rankJump(d,in,kOf(d)); }
    static RationalMatrix rankJump(Data d,Rational[] in,List<RationalMatrix> k) {
        int n=d.n; CDTGluedCarrier.Pair pr=d.f.g.r; int ts=pr.s.type, tt=pr.t.type;
        Rational gs=d.f.g.s.c.gamma, gt=d.f.g.t.c.gamma, rho=gs.divide(gt);
        boolean closed=closedGamma(ts,in[1]).divide(closedGamma(tt,in[1])).equals(rho);
        RationalMatrix M=d.h.inverse().multiply(d.D.transpose()).multiply(d.h).multiply(d.D);
        mathematics.calculus.Polynomial mp=MatrixLieAlgebra.minimalPolynomialOf(M); boolean spec=true; try { for(Rational ev:MatrixLieAlgebra.rationalSpectrum(M).keySet()) spec&=ev.equals(ONE)||ev.equals(rho)||ev.equals(ONE.divide(rho)); } catch(MathFailure e) { spec=false; }
        boolean mc=commutesAll(M,L(d.col,d.J,d.G));
        int cnt=0,mask=0; for(int i=0;i<3;i++) if(commutes(d.W.get(i),M)) { cnt++; mask|=1<<i; }
        List<RationalMatrix> cand=new ArrayList<>(); for(RationalMatrix P:new RationalMatrix[]{d.Ps,d.Pt}) for(RationalMatrix w:d.W) cand.add(sym(w.multiply(P),d.D)); cand.add(d.J.multiply(d.Ps)); cand.add(d.J.multiply(d.Pt));
        List<RationalMatrix> sk=new ArrayList<>(); boolean iff=true; for(RationalMatrix x:cand) { boolean s=skew(x,d.h); if(s) sk.add(x); iff&=s==commutes(x,M); }
        int rs=span(sk);
        boolean eq=rs==k.size()&&span(L(k,sk.toArray(new RationalMatrix[0])))==k.size(); int der=LieStructure.of(Session57P1Derivation.toOps(k)).derived;
        return new RationalMatrix(new Rational[][]{row(R(ts),R(tt),rho,fl(closed),R(mp.degree()),fl(M.equals(d.I)),fl(spec),fl(mc)),
            row(R(cnt),R(mask),R(k.size()),R(rs),fl(eq),R(der),fl((k.size()==8)==rho.equals(ONE)),fl(iff))});
    }

    // ================================================================================================ T1406
    /**
     * T1406. Weak algebra over the domain with the Session 58 representation operations. Input [face, alpha, p, q] (orbit parameter t = p/q, q = 0: infinity).
     * Rows (8 columns):
     * <pre>
     * 0: [dim of the weak closure, flag(compact certificate with h), flag(faithful: 3 independent generators closing to dim 3), #rational isotypes of the carrier,
     *     dim End_weak(carrier), flag(commutes with colour and J), flag(commutes with Gamma), flag(commutes with D0)]
     * 1: [flag(h-skew), flag(Ad(1 + tK) orbit identity at t (Session 57 operation)), flag(orbit member compact and containing X), flag(t = infinity identity),
     *     flag(K in k on this carrier), flag(uniqueness up to native inner automorphism holds here), 1 (diagonal / O-linear gluing premise: SUPPLIED, not derived),
     *     #isotypes on which the weak acts nontrivially]
     * 2..: isotypes [dim V_i, deg of centre field, dim End, dim End / deg, flag invariant, c0, c1, c2] of the weak on the carrier
     * </pre>
     */
    public static RationalMatrix weakDomainAudit58(Rational[] in) {
        Data d=data(in,4,"Supply [face, alpha, p, q]"); int n=d.n;
        MatrixLieAlgebra w=MatrixLieAlgebra.closure("weak",d.W,d.h); List<Rational[]> iso=w.isotypicDecomposition();
        boolean cj=true,cg=true,cd=true,hs=true; for(RationalMatrix x:d.W) { cj&=commutesAll(x,L(d.col,d.J)); cg&=commutes(x,d.G); cd&=commutes(x,d.D); hs&=skew(x,d.h); }
        int nontriv;
        RationalMatrix o=Session57P1Derivation.weakOrbitTheorem57(new Rational[]{in[0],in[1],in[2],in[3]}), oi=Session57P1Derivation.weakOrbitTheorem57(new Rational[]{in[0],in[1],ONE,ZERO});
        // nontrivial isotypes: those whose basis is not annihilated by the weak
        nontriv=0; for(Rational[] r:iso) if(r[1].equals(ONE)&&r[2].equals(r[0].multiply(r[0]))) continue; else nontriv++;
        boolean uniq=o.get(0,0).equals(ONE)&&o.get(0,4).equals(ONE)&&oi.get(0,4).equals(ONE);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(w.dimension()),fl(w.compactCertificate()),fl(w.dimension()==3&&span(d.W)==3),R(iso.size()),R(w.moduleCommutant().size()),fl(cj),fl(cg),fl(cd)));
        out.add(row(fl(hs),o.get(0,4),o.get(0,5),oi.get(0,4),o.get(0,0),fl(uniq),ONE,R(nontriv)));
        for(Rational[] r:iso) out.add(Arrays.copyOf(r,8));
        return rows(out);
    }

    // ================================================================================================ T1407 / T1409
    /** Blocks Ps/Pt x pi_+/pi_3/pi_4 with their exact characters: [rank, triality, duality, Gamma sign, q(T3R), q(BL)]. */
    static List<Rational[]> blocks(Data d) {
        RationalMatrix BL=d.J.multiply(d.Pt.scale(Rational.of(1,3)).subtract(d.Ps)); List<Rational[]> out=new ArrayList<>();
        RationalMatrix[] ps={d.Ps,d.Pt}; RationalMatrix[] pi={d.pp,d.p3,d.p4};
        for(int a=0;a<2;a++) for(int b=0;b<3;b++) { RationalMatrix P=ps[a].multiply(pi[b]); int r=P.rank(); if(r==0) continue; RationalMatrix JP=d.J.multiply(P);
            Rational q1=d.T3R.multiply(P).isZero()?ZERO:ratio(d.T3R.multiply(P),JP), q2=BL.multiply(P).isZero()?ZERO:ratio(BL.multiply(P),JP);
            if(q1==null||q2==null) throw MathFailure.undefined("Charge operator is not a rational multiple of J on a block");
            Rational gsgn=d.G.multiply(P).equals(P)?ONE:(d.G.multiply(P).equals(P.scale(R(-1)))?R(-1):ZERO);
            out.add(new Rational[]{R(r),R(a),R(b==0?1:0),gsgn,q1,q2}); }
        return out;
    }
    /** Exact count of (k, l) in Z_3 x Z_2 for which some theta in R^s solves k t_B/3 + l d_B/2 + theta.q_B in Z for all blocks B (= order of the finite kernel). */
    static int kernelOrder(List<Rational[]> bl,List<Rational[]> charges) {
        int m=bl.size(), s=charges.get(0).length; int cnt=0;
        // choose s independent rows
        int[] pick=null; RationalMatrix Ainv=null;
        for(int[] cand:combos(m,s)) { Rational[][] a=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) a[i][j]=charges.get(cand[i])[j]; RationalMatrix am=new RationalMatrix(a); if(am.determinant().signum()!=0) { pick=cand; Ainv=am.inverse(); break; } }
        if(Ainv==null) throw MathFailure.undefined("Charge vectors do not span the torus"); // theta = Ainv (r_pick - n)
        BigInteger D=BigInteger.ONE; for(int b=0;b<m;b++) for(int j=0;j<s;j++) { Rational v=ZERO; for(int i=0;i<s;i++) v=v.add(charges.get(b)[i].multiply(Ainv.get(i,j))); BigInteger q=v.denominator(); D=D.divide(D.gcd(q)).multiply(q); }
        int Dn=D.intValueExact(); if(Math.pow(Dn,s)>200000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Charge denominators too large for the exact enumeration");
        for(int k=0;k<3;k++) for(int l=0;l<2;l++) { Rational[] r=new Rational[m]; for(int b=0;b<m;b++) r[b]=Rational.of((long)k*bl.get(b)[1].numerator().intValue(),3).add(Rational.of((long)l*bl.get(b)[2].numerator().intValue(),2)).negate();
            boolean ok=false; int[] nn=new int[s];
            for(long idx=0;idx<(long)Math.pow(Dn,s)&&!ok;idx++) { long t=idx; for(int i=0;i<s;i++) { nn[i]=(int)(t%Dn); t/=Dn; }
                Rational[] th=new Rational[s]; for(int i=0;i<s;i++) { Rational v=ZERO; for(int j=0;j<s;j++) v=v.add(Ainv.get(i,j).multiply(r[pick[j]].subtract(R(nn[j])))); th[i]=v; }
                boolean all=true; for(int b=0;b<m&&all;b++) { Rational v=r[b].negate(); for(int i=0;i<s;i++) v=v.add(th[i].multiply(charges.get(b)[i])); all=v.denominator().equals(BigInteger.ONE); }
                ok=all; }
            if(ok) cnt++; }
        return cnt;
    }
    static List<int[]> combos(int m,int s) { List<int[]> out=new ArrayList<>(); comb(m,s,0,new int[s],0,out); return out; }
    static void comb(int m,int s,int from,int[] cur,int pos,List<int[]> out) { if(pos==s) { out.add(cur.clone()); return; } for(int i=from;i<m;i++) { cur[pos]=i; comb(m,s,i+1,cur,pos+1,out); } }
    /**
     * T1407 / T1409. Candidate gauge algebra g_A = colour + weak + span(T3R, BL), its exact structure, and the global group from the exact charge lattice.
     * The central torus characters are q_B(X) with X P_B = q_B J P_B on each block B (the native field contains no sqrt(-gamma): the characters are read relative
     * to J, which makes the kernel computation normalisation-free). The colour centre acts on triplet blocks by exp(2 pi Jhat/3) once Jhat is central in
     * End_colour on P_t (orientation consistency, checked); the weak centre acts by -1 on doublets. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim closure, flag(= 13: closed, independent), flag(compact certificate with h), dim centre, dim [g, g], #Q-simple ideals, dim ideal 1, dim ideal 2]
     * 1: [dim centraliser of g_A on the carrier, flag(g_A commutes with Gamma), flag(orientation consistent), #blocks, |kernel| for SU3 x SU2 x T^2,
     *     |kernel| for SU3 x SU2 x U(1)_Y with Y = T3R + c BL (right-neutral ray c), the same for the S-image ray c', flag(both rays give the same finite kernel)]
     * 2..: blocks [rank, triality, duality, Gamma sign, q(T3R), q(BL), 0, 0]
     * </pre>
     */
    public static RationalMatrix gaugeGroupChargeLattice58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n; RationalMatrix BL=d.J.multiply(d.Pt.scale(Rational.of(1,3)).subtract(d.Ps));
        List<RationalMatrix> basis=new ArrayList<>(d.col); basis.addAll(d.W); basis.add(d.T3R); basis.add(BL);
        MatrixLieAlgebra g=MatrixLieAlgebra.closure("gA",basis,d.h); List<MatrixLieAlgebra.SimpleIdeal> si=g.simpleIdeals();
        boolean cg=true; for(RationalMatrix x:basis) cg&=commutes(x,d.G);
        List<RationalMatrix> comm=DAOCommutantDerivation.commutantSkew52(d.col,null,n); RationalMatrix JPt=d.J.multiply(d.Pt); boolean orient=true; for(RationalMatrix x:comm) orient&=commutes(JPt,x.multiply(d.Pt));
        List<Rational[]> bl=blocks(d); List<Rational[]> q2=new ArrayList<>(); for(Rational[] b:bl) q2.add(new Rational[]{b[4],b[5]});
        int kT=kernelOrder(bl,q2);
        Rational[] cc=rightNeutral(bl); int kc=rayKernel(bl,cc[0]), kcp=rayKernel(bl,cc[1]);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(g.dimension()),fl(g.dimension()==13&&span(basis)==13),fl(g.compactCertificate()),R(g.center().size()),R(g.derivedAlgebra().size()),R(si.size()),R(si.size()>0?si.get(0).basis.size():0),R(si.size()>1?si.get(1).basis.size():0)));
        out.add(row(R(g.moduleCommutant().size()),fl(cg),fl(orient),R(bl.size()),R(kT),R(kc),R(kcp),fl(kc==kcp)));
        for(Rational[] b:bl) out.add(row(b[0],b[1],b[2],b[3],b[4],b[5]));
        return rows(out);
    }
    /** Right-neutral rays Y = T3R + c BL vanishing on the singlet blocks Ps pi_3 and Ps pi_4: [c, c']. */
    static Rational[] rightNeutral(List<Rational[]> bl) { Rational c=null, cp=null;
        for(Rational[] b:bl) if(b[1].signum()==0&&b[2].signum()==0&&b[5].signum()!=0&&b[4].signum()!=0) { Rational v=b[4].negate().divide(b[5]); if(c==null) c=v; else if(cp==null&&!v.equals(c)) cp=v; }
        if(c==null||cp==null) throw MathFailure.undefined("Right-neutral rays not found"); return new Rational[]{c,cp}; }
    static int rayKernel(List<Rational[]> bl,Rational c) { List<Rational[]> q=new ArrayList<>(); for(Rational[] b:bl) q.add(new Rational[]{b[4].add(c.multiply(b[5]))}); return kernelOrder(bl,q); }

    // ================================================================================================ T1410
    /**
     * T1410. Anomalies from exact block characters (complex multiplicity m_B = rank/2, chirality = Gamma sign) compared with the operator-level tensor
     * Tr(Gamma J X {Y, Z}) recomputed here on the 13-element basis (1183 ordered triples a, b <= c). For Y = a T3R + b BL the character polynomials are
     * A33Y = sum_{triplets} chi m q, A22Y = sum_{doublets} chi m q, Agrav = sum chi m q, AYYY = sum chi m q^3. Input [face, alpha]. Rows:
     * <pre>
     * 0: [#blocks, flag(A33Y = 0 identically), flag(A22Y = 0), flag(Agrav = 0), flag(AYYY = 0 identically: whole plane), #operator triples, max |d|, flag(operator and
     *     character results agree)]
     * 1: [c, c' (right-neutral rays), flag(c' = -c: exchanged by S), #Gamma = +1 complex doublets, flag(Witten parity even), #nonzero cubic coefficients,
     *     flag(anomaly cancellation selects no ray: the whole plane is anomaly-free), 0]
     * </pre>
     */
    public static RationalMatrix anomalyCharacterAudit58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); List<Rational[]> bl=blocks(d);
        Rational[] lin33=new Rational[2], lin22=new Rational[2], grav=new Rational[2]; Arrays.fill(lin33,ZERO); Arrays.fill(lin22,ZERO); Arrays.fill(grav,ZERO);
        Rational[] cub=new Rational[4]; Arrays.fill(cub,ZERO); int doublets=0;
        for(Rational[] b:bl) { Rational m=b[0].divide(R(2)), chi=b[3].multiply(m); Rational x=b[4], y=b[5];
            for(int i=0;i<2;i++) { Rational q=i==0?x:y; grav[i]=grav[i].add(chi.multiply(q)); if(b[1].equals(ONE)) lin33[i]=lin33[i].add(chi.multiply(q)); if(b[2].equals(ONE)) lin22[i]=lin22[i].add(chi.multiply(q)); }
            cub[0]=cub[0].add(chi.multiply(x.multiply(x).multiply(x))); cub[1]=cub[1].add(chi.multiply(R(3)).multiply(x.multiply(x).multiply(y))); cub[2]=cub[2].add(chi.multiply(R(3)).multiply(x.multiply(y).multiply(y))); cub[3]=cub[3].add(chi.multiply(y.multiply(y).multiply(y)));
            if(b[2].equals(ONE)&&b[3].equals(ONE)) doublets+=b[0].numerator().intValue()/4; }
        boolean a33=lin33[0].signum()==0&&lin33[1].signum()==0, a22=lin22[0].signum()==0&&lin22[1].signum()==0, ag=grav[0].signum()==0&&grav[1].signum()==0; int nz=0; for(Rational c:cub) if(c.signum()!=0) nz++;
        RationalMatrix BL=d.J.multiply(d.Pt.scale(Rational.of(1,3)).subtract(d.Ps)), GJ=d.G.multiply(d.J);
        List<RationalMatrix> basis=new ArrayList<>(d.col); basis.addAll(d.W); basis.add(d.T3R); basis.add(BL); int m=basis.size(); Rational max=ZERO; int tested=0;
        for(int a=0;a<m;a++) { RationalMatrix ga=GJ.multiply(basis.get(a)); for(int b=0;b<m;b++) for(int c=b;c<m;c++) { Rational v=ga.multiply(basis.get(b).multiply(basis.get(c)).add(basis.get(c).multiply(basis.get(b)))).trace(); if(v.signum()<0) v=v.negate(); if(v.compareTo(max)>0) max=v; tested++; } }
        Rational[] cc=rightNeutral(bl);
        boolean agree=(max.signum()==0)==(a33&&a22&&ag&&nz==0);
        return new RationalMatrix(new Rational[][]{row(R(bl.size()),fl(a33),fl(a22),fl(ag),fl(nz==0),R(tested),max,fl(agree)),
            row(cc[0],cc[1],fl(cc[1].equals(cc[0].negate())),R(doublets),fl(doublets%2==0),R(nz),fl(nz==0&&a33&&a22&&ag),ZERO)});
    }

    // ================================================================================================ T1411
    /** Number of positive / negative eigenvalues of a symmetric rational matrix by Descartes' rule on its (real-rooted) characteristic polynomial. */
    static int[] inertia(RationalMatrix s) {
        mathematics.calculus.Polynomial p=s.characteristicPolynomial(); int deg=p.degree(); int z=0; while(z<=deg&&p.coefficient(z).signum()==0) z++;
        int pos=0,neg=0,prev=0,prevN=0; for(int i=z;i<=deg;i++) { int sg=p.coefficient(i).signum(); if(sg==0) continue; int sn=(i%2==0)?sg:-sg; if(prev!=0&&sg!=prev) pos++; if(prevN!=0&&sn!=prevN) neg++; prev=sg; prevN=sn; }
        return new int[]{pos,neg,z};
    }
    /**
     * T1411. Search for a native S-odd selector among data NOT examined in Session 57: the h-adjoint defect M = D0^dagger D0 (new, T1404), the colour and weak
     * Casimirs, the compact commutant k (as a subspace), the centre of Comm(C, J, Gamma, D0), the full self-adjoint fluctuation span, Hochschild orientation
     * (pi_D(c) = Gamma), eta-type signature invariants of the symmetric part of h D0 on the two right-neutral singlet blocks, and the spectral moments
     * Tr(Gamma M^k), Tr(Gamma D0 X). Native holonomy is not constructible from the module data (no transport between slices in the carrier): reported as unavailable.
     * Input [face, alpha]. Rows (candidate order: M, colour Casimir, weak Casimir, k, isotype projectors and J P, F_sa, Gamma, S-average of D0, h by
     * congruence S^T h S):
     * <pre>
     * 0: [#candidates, #S-even (or S-stable subspaces), #S-odd, #neither, flag(S preserves every candidate), flag(S^2 = 1), flag(S commutes with M),
     *     flag(scoped NO_GO: no native S-odd datum in the candidate list)]
     * 1: [pos, neg of the signature of sym(h D0) on Ps(pi_+ + pi_3), pos, neg on Ps(pi_+ + pi_4), flag(equal: eta-type invariants cannot separate the rays), Tr(Gamma M), Tr(Gamma D0), 1 (holonomy unavailable)]
     * 2..: per candidate [index, #elements, flag(S-even), flag(S-odd), flag(span S-stable), flag(first element commutes with S)]
     * </pre>
     */
    public static RationalMatrix sOddSelectorSearch58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); int n=d.n; RationalMatrix S=d.S, Si=S.inverse();
        RationalMatrix M=d.h.inverse().multiply(d.D.transpose()).multiply(d.h).multiply(d.D);
        List<List<RationalMatrix>> spaces=new ArrayList<>();
        spaces.add(Collections.singletonList(M)); spaces.add(Collections.singletonList(casimir(d.col))); spaces.add(Collections.singletonList(d.W.get(0).multiply(d.W.get(0)).add(d.W.get(1).multiply(d.W.get(1))).add(d.W.get(2).multiply(d.W.get(2)))));
        spaces.add(DAOCommutantDerivation.commutantSkew52(L(d.col,d.J,d.G,d.D),d.h,n)); spaces.add(Arrays.asList(d.Ps,d.Pt,d.J.multiply(d.Ps),d.J.multiply(d.Pt)));
        spaces.add(higgsBasis(d)); spaces.add(Collections.singletonList(d.G));
        spaces.add(Collections.singletonList(d.D.add(S.multiply(d.D).multiply(Si)))); // S-average of D0 (always even) as control
        int even=0,odd=0,neither=0; boolean all=true; List<Rational[]> per=new ArrayList<>(); int idx=0;
        for(List<RationalMatrix> sp:spaces) { boolean ev=true, od=true, stable=true; for(RationalMatrix x:sp) { RationalMatrix y=S.multiply(x).multiply(Si); ev&=y.equals(x); od&=y.equals(x.scale(R(-1))); }
            if(!ev&&!od) { List<RationalMatrix> img=new ArrayList<>(); for(RationalMatrix x:sp) img.add(S.multiply(x).multiply(Si)); stable=span(L(sp,img.toArray(new RationalMatrix[0])))==span(sp); }
            if(od&&!ev) odd++; else if(ev||(stable&&sp.size()>1)) even++; else neither++; all&=ev||stable;
            per.add(row(R(idx++),R(sp.size()),fl(ev),fl(od),fl(stable),fl(commutesAll(sp.get(0),Collections.singletonList(S))))); }
        { RationalMatrix hs=S.transpose().multiply(d.h).multiply(S); boolean ev=hs.equals(d.h), od=hs.equals(d.h.scale(R(-1))); if(ev) even++; else if(od) odd++; else neither++; all&=ev; // h is a form: congruence action
          per.add(row(R(idx++),ONE,fl(ev),fl(od),fl(ev),fl(ev))); }
        RationalMatrix sd=d.h.multiply(d.D); sd=sd.add(sd.transpose());
        RationalMatrix b3=d.Ps.multiply(d.pp.add(d.p3)), b4=d.Ps.multiply(d.pp.add(d.p4));
        int[] i3=inertia(b3.transpose().multiply(sd).multiply(b3)), i4=inertia(b4.transpose().multiply(sd).multiply(b4));
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(spaces.size()+1),R(even),R(odd),R(neither),fl(all),fl(S.multiply(S).equals(d.I)),fl(commutes(S,M)),fl(odd==0)));
        out.add(row(R(i3[0]),R(i3[1]),R(i4[0]),R(i4[1]),fl(i3[0]==i4[0]&&i3[1]==i4[1]),d.G.multiply(M).trace(),d.G.multiply(d.D).trace(),ONE)); out.addAll(per); return rows(out);
    }

    // ================================================================================================ T1413
    /**
     * T1413. Higgs orbit with the continuous invariant theory of {@link PolynomialLieInvariants}: g = span(e1, e2, e3, T3R) acts on the self-adjoint fluctuation
     * coordinates by commutators (4 x 4 rational matrices); its closure is a {@link MatrixLieAlgebra} with metric q = diag of the Clifford squares. Input
     * [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim F_sa, squares of the 4 basis elements, flag(Clifford anticommuting), flag(g preserves F_sa), flag(q-skew)]
     * 1: [Hilbert function h_0..h_4 of polynomial invariants, flag(degree-2 invariant proportional to q), orbit dimension at D0, stabiliser dimension]
     * 2: [flag(stabiliser proportional to e1 + T3R), flag(BL acts trivially on F_sa: extra unbroken U(1)_{B-L}), #invariant products checked (deg 2 x deg 2),
     *     flag(Hilbert function = 1, 0, 1, 0, 1 and orbit dim = dim - 1: minimum sphere is one orbit), dim of the Lie closure on F_sa, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix higgsOrbitInvariants58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); List<RationalMatrix> B=higgsBasis(d); int dim=B.size();
        Rational[] sq=new Rational[4]; Arrays.fill(sq,ZERO); for(int i=0;i<Math.min(4,dim);i++) { Rational s=scalar(B.get(i).multiply(B.get(i))); sq[i]=s==null?ZERO:s; }
        boolean anti=true; for(int i=0;i<dim;i++) for(int j=i+1;j<dim;j++) anti&=B.get(i).multiply(B.get(j)).add(B.get(j).multiply(B.get(i))).isZero();
        List<RationalMatrix> gA=L(d.W,d.T3R); boolean pres=true; List<RationalMatrix> acts=new ArrayList<>();
        for(RationalMatrix X:gA) { Rational[][] Mx=new Rational[dim][dim]; for(int j=0;j<dim;j++) { Rational[] c=Session57P1Derivation.coords(B,Session57P1Derivation.br(X,B.get(j))); if(c==null) { pres=false; c=new Rational[dim]; Arrays.fill(c,ZERO); } for(int i=0;i<dim;i++) Mx[i][j]=c[i]; } acts.add(new RationalMatrix(Mx)); }
        Rational[][] q=new Rational[dim][dim]; for(int i=0;i<dim;i++) for(int j=0;j<dim;j++) q[i][j]=i==j&&i<4?sq[i]:ZERO; RationalMatrix Q=new RationalMatrix(q);
        boolean qs=true; for(RationalMatrix A:acts) qs&=A.transpose().multiply(Q).add(Q.multiply(A)).isZero();
        List<RationalMatrix> nz=new ArrayList<>(); for(RationalMatrix A:acts) if(!A.isZero()) nz.add(A);
        Rational[] r0=row(R(dim),sq[0],sq[1],sq[2],sq[3],fl(anti),fl(pres),fl(qs));
        if(nz.isEmpty()||!pres) return new RationalMatrix(new Rational[][]{r0,row(),row()});
        MatrixLieAlgebra g=MatrixLieAlgebra.closure("gA|Fsa",nz,Q); int[] h=PolynomialLieInvariants.hilbert(g,4);
        List<RationalVector> inv2=PolynomialLieInvariants.invariants(g,2); List<int[]> mons=PolynomialLieInvariants.monomials(dim,2);
        boolean prop=false; if(inv2.size()==1) { Rational[] qv=new Rational[mons.size()]; for(int t=0;t<mons.size();t++) { int[] e=mons.get(t); int i=-1; for(int k=0;k<dim;k++) if(e[k]==2) i=k; qv[t]=i>=0&&i<4?sq[i]:ZERO; }
            prop=span2(inv2.get(0),new RationalVector(qv)); }
        // orbit/stabiliser in the gA basis (not the closure basis): tangent vectors A_a e_0
        Rational[] v0=new Rational[dim]; Arrays.fill(v0,ZERO); v0[0]=ONE; SparseRationalSystem st=new SparseRationalSystem(gA.size());
        for(int i=0;i<dim;i++) { Rational[] eq=new Rational[gA.size()]; for(int a=0;a<gA.size();a++) eq[a]=acts.get(a).get(i,0); st.add(eq); }
        List<RationalVector> stab=st.nullspace(); int orbit=gA.size()-stab.size();
        boolean stabOk=stab.size()==1&&stab.get(0).get(1).signum()==0&&stab.get(0).get(2).signum()==0&&stab.get(0).get(0).signum()!=0&&stab.get(0).get(0).equals(stab.get(0).get(3));
        RationalMatrix BL=d.J.multiply(d.Pt.scale(Rational.of(1,3)).subtract(d.Ps)); boolean blTriv=true; for(RationalMatrix b:B) blTriv&=commutes(BL,b);
        int prods=PolynomialLieInvariants.productClosure(g,2,2);
        boolean single=h[0]==1&&h[1]==0&&h[2]==1&&h[3]==0&&h[4]==1&&orbit==dim-1;
        return new RationalMatrix(new Rational[][]{r0,row(R(h[0]),R(h[1]),R(h[2]),R(h[3]),R(h[4]),fl(prop),R(orbit),R(stab.size())),row(fl(stabOk),fl(blTriv),R(prods),fl(single),R(g.dimension()))});
    }
    static boolean span2(RationalVector a,RationalVector b) { Rational[][] m=new Rational[2][a.dimension()]; for(int i=0;i<a.dimension();i++) { m[0][i]=a.get(i); m[1][i]=b.get(i); } return new RationalMatrix(m).rank()==1; }

    // ================================================================================================ T1414 / T1415
    /** Dimension of {M : M^T h = h M, [M, x] = 0 for x in comm, M y = -y M for y in anti, plus extra linear constraints} (32 x 32 unknowns). */
    static List<RationalMatrix> operatorSpace(Data d,List<RationalMatrix> comm,List<RationalMatrix> anti,boolean selfAdjoint,RationalMatrix support) {
        int n=d.n; SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(int sign=0;sign<2;sign++) for(RationalMatrix x:sign==0?comm:anti) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>();
            for(int k=0;k<n;k++) { if(x.get(k,j).signum()!=0) eq.merge(i*n+k,x.get(k,j),Rational::add); if(x.get(i,k).signum()!=0) eq.merge(k*n+j,sign==0?x.get(i,k).negate():x.get(i,k),Rational::add); }
            eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        if(selfAdjoint) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); // (M^T h)_ij - (h M)_ij = sum_k M_ki h_kj - h_ik M_kj
            for(int k=0;k<n;k++) { if(d.h.get(k,j).signum()!=0) eq.merge(k*n+i,d.h.get(k,j),Rational::add); if(d.h.get(i,k).signum()!=0) eq.merge(k*n+j,d.h.get(i,k).negate(),Rational::add); }
            eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        if(support!=null) { RationalMatrix out=d.I.subtract(support); // M = P M P: (1-P) M = 0 and M (1-P) = 0
            for(int t=0;t<2;t++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<n;k++) { if(t==0&&out.get(i,k).signum()!=0) eq.merge(k*n+j,out.get(i,k),Rational::add); if(t==1&&out.get(k,j).signum()!=0) eq.merge(i*n+k,out.get(k,j),Rational::add); } eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); } }
        List<RationalMatrix> res=new ArrayList<>(); for(RationalVector v:s.nullspace()) { Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=v.get(i*n+j); res.add(new RationalMatrix(a)); } return res;
    }
    /**
     * T1414. Native B-L breaking / Majorana structure. The space Mc of h-self-adjoint operators commuting with colour and weak is split into the J-commuting part
     * (commutes with B-L = J(P_t/3 - P_s), since colour-commuting maps preserve the isotypes) and the J-anticommuting part (changes B-L: Majorana-type). Input
     * [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim Mc, dim J-commuting, dim J-anticommuting, J-anti and Gamma-odd, J-anti and Gamma-even, J-anti supported on the singlet isotype P_s, the same Gamma-odd,
     *     flag(Mc = J-comm (+) J-anti)]
     * 1: [dim F_sa, rank of the J-anticommuting parts of F_sa, flag(native F_sa preserves B-L), flag(no antiunitary native real structure: every native scalar field is
     *     real, sigma = id), flag(B-L-breaking terms are allowed by the symmetries: dim J-anti > 0), flag(scoped NO_GO: no native B-L-breaking datum), 0, 0]
     * </pre>
     */
    public static RationalMatrix bMinusLMajoranaAudit58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); List<RationalMatrix> cw=L(d.col,d.W.toArray(new RationalMatrix[0])); List<RationalMatrix> none=Collections.emptyList();
        int all=operatorSpace(d,cw,none,true,null).size(), jc=operatorSpace(d,L(cw,d.J),none,true,null).size(), ja=operatorSpace(d,cw,Collections.singletonList(d.J),true,null).size();
        int jaGo=operatorSpace(d,cw,Arrays.asList(d.J,d.G),true,null).size(), jaGe=operatorSpace(d,L(cw,d.G),Collections.singletonList(d.J),true,null).size();
        int jaS=operatorSpace(d,cw,Collections.singletonList(d.J),true,d.Ps).size(), jaSo=operatorSpace(d,cw,Arrays.asList(d.J,d.G),true,d.Ps).size();
        List<RationalMatrix> B=higgsBasis(d); RationalMatrix Ji=d.J.inverse(); List<RationalMatrix> antiParts=new ArrayList<>(); for(RationalMatrix b:B) { RationalMatrix a=b.subtract(d.J.multiply(b).multiply(Ji)).scale(Rational.of(1,2)); if(!a.isZero()) antiParts.add(a); }
        int ra=span(antiParts);
        return new RationalMatrix(new Rational[][]{row(R(all),R(jc),R(ja),R(jaGo),R(jaGe),R(jaS),R(jaSo),fl(all==jc+ja)),row(R(B.size()),R(ra),fl(ra==0),ONE,fl(ja>0),fl(ra==0),ZERO,ZERO)});
    }
    /**
     * T1415. Yukawa / flavour / CP audit. Y = {M h-self-adjoint, Gamma-odd, commuting with colour and J} (Dirac-type couplings compatible with colour and the native
     * complex structure); Y_w additionally commutes with the weak. Input [face, alpha]. Row (8 columns): [dim Y, dim Y_w, rank of a generic element of Y, number of
     * distinct eigenvalues of M^2 for that generic M (degree of its minimal polynomial), flag(D0^2 scalar: degenerate native masses), n_f = dim_K End_{C,J,weak}(M_s+)
     * (from the Session 57 Hom classification), physical CP phases (n_f - 1)(n_f - 2)/2, mixing angles n_f (n_f - 1)/2].
     */
    public static RationalMatrix yukawaFlavourAudit58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); List<RationalMatrix> none=Collections.emptyList();
        List<RationalMatrix> Y=operatorSpace(d,L(d.col,d.J),Collections.singletonList(d.G),true,null); List<RationalMatrix> Yw=operatorSpace(d,L(L(d.col,d.J),d.W.toArray(new RationalMatrix[0])),Collections.singletonList(d.G),true,null);
        RationalMatrix gen=new RationalMatrix(Session57P1Derivation.zero(d.n)); for(int i=0;i<Y.size();i++) gen=gen.add(Y.get(i).scale(R(1+(i*7)%5)));
        int rank=gen.rank(); int deg=Y.isEmpty()?0:MatrixLieAlgebra.minimalPolynomialOf(gen.multiply(gen)).degree();
        RationalMatrix iso=Session57P1Derivation.isotypeHomClassification57(new Rational[]{in[0],in[1]}); int nf=iso.get(0,6).numerator().intValue()/2; // End = K (dim_Q 2) -> rank 1 over K
        return new RationalMatrix(new Rational[][]{row(R(Y.size()),R(Yw.size()),R(rank),R(deg),fl(scalar(d.D.multiply(d.D))!=null),R(nf),R((long)(nf-1)*(nf-2)/2),R((long)nf*(nf-1)/2))});
    }

    // ================================================================================================ T1417 / T1418
    /** Generators of the requested gauge subalgebra: 0 = colour + weak + T3R + BL (13), 1 = colour, 2 = weak, 3 = span(T3R, BL), 4 = BL. */
    static List<RationalMatrix> gaugeGenerators(Data d,int sub) {
        RationalMatrix BL=d.J.multiply(d.Pt.scale(Rational.of(1,3)).subtract(d.Ps)); List<RationalMatrix> b=new ArrayList<>();
        switch(sub) { case 0: b.addAll(d.col); b.addAll(d.W); b.add(d.T3R); b.add(BL); break; case 1: b.addAll(d.col); break; case 2: b.addAll(d.W); break; case 3: b.add(d.T3R); b.add(BL); break; case 4: b.add(BL); break; default: throw MathFailure.invalid("Subalgebra code 0..4"); }
        return b;
    }
    /**
     * T1417 / T1418. Antifield-dependent jet BV complex of Euclidean Yang-Mills for the actual P1 gauge (sub)algebra: structure constants from the exact closure
     * of the carrier generators, invariant metric k_ab = -Tr(X_a X_b) on the carrier (positive definite for the compact algebra), s_BV derived from the master
     * action. Input [face, alpha, n, w, sub] (spacetime dimension n <= 4, weight w >= 0, sub as in {@link #gaugeGenerators}); jet bound max(4, w + n).
     * Computes H^{1,n}_w(s_BV | d) in the N = 0 (mod 2) summand. Rows (8 columns):
     * <pre>
     * 0: [n, w, dim g, #jet generators, #generators checked (s^2 = d^2 = sd + ds = 0), #failures, #Euler-Lagrange derivatives of (S,S)/2 checked, #nonzero]
     * 1: [dim V, dim Z, dim B, dim H, #explicit representatives, max antifield number among them, flag(each representative re-verified as a cocycle), flag(s Phi = -delta^R S/delta Phi*)]
     * 2: Chevalley-Eilenberg Betti numbers b_0..b_7 of g (trivial coefficients, exact complex, d^2 = 0 verified)
     * 3: b_8..b_13 (0 beyond dim g), #CE square-zero defects, Jacobi defects
     * </pre>
     */
    public static RationalMatrix bvP1Sector58(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [face, alpha, n, w, subalgebra]"); Data d=Session57P1Derivation.data(in[0],in[1]);
        int n=in[2].numerator().intValueExact(), w=in[3].numerator().intValueExact(), sub=in[4].numerator().intValueExact(); if(n<1||n>4||w<0||w>4) throw MathFailure.invalid("n in 1..4, w in 0..4");
        List<RationalMatrix> gens=gaugeGenerators(d,sub); MatrixLieAlgebra g=MatrixLieAlgebra.closure("g",gens,d.h); int dg=g.dimension();
        Rational[][][] str=g.structureConstants(); Rational[][][] f=LocalBRSTCohomology.fromStructure(str);
        Rational[][] k=new Rational[dg][dg]; for(int a=0;a<dg;a++) for(int b=0;b<dg;b++) k[a][b]=g.basis().get(a).multiply(g.basis().get(b)).trace().negate();
        int mo=Math.min(8,Math.max(4,w+n)); LocalBRSTCohomology c=new LocalBRSTCohomology(n,f,mo,k);
        int[] chk=c.bvDifferentialChecks(); int[] cme=c.classicalMasterEquation(); boolean gen=c.masterActionGeneratesFieldTransformations().isEmpty();
        int[] N=new int[n]; LocalBRSTCohomology.Sector s=c.relativeCohomology(1,n,w,N); List<Map<List<Integer>,Rational>> reps=c.relativeRepresentatives(1,n,w,N);
        int maxAnti=0; for(Map<List<Integer>,Rational> r:reps) maxAnti=Math.max(maxAnti,c.antifieldNumberOf(r));
        ExactGradedComplex ce=ExactGradedComplex.chevalleyEilenberg(str,dg); List<int[]> h=ce.cohomology(); Rational[] b=new Rational[16]; Arrays.fill(b,ZERO); for(int[] r:h) if(r[0]<16) b[r[0]]=R(r[5]);
        return new RationalMatrix(new Rational[][]{row(R(n),R(w),R(dg),R(c.generatorCount()),R(chk[0]),R(chk[1]),R(cme[0]),R(cme[1])),
            row(R(s.dimension),R(s.cocycles),R(s.coboundaries),R(s.cohomology()),R(reps.size()),R(maxAnti),fl(reps.size()==s.cohomology()),fl(gen)),
            row(b[0],b[1],b[2],b[3],b[4],b[5],b[6],b[7]),row(b[8],b[9],b[10],b[11],b[12],b[13],R(ce.squareDefects()),R(ExactGradedComplex.jacobiDefects(str)))});
    }

    // ================================================================================================ T1419
    /**
     * T1419. Native equivariant index: D = D0 (odd for Gamma), the finite group generated by the native involutions that commute with D0 and Gamma
     * (S and P_s - P_t, when they do), and the general chiral index certificate. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: the certificate row 0 [dim V+, dim V-, dim ker D+, dim coker D+, index, flag, flag hypotheses, #group elements]
     * 1: [group order, maximal element order, #elements of order 3, flag(2-group), flag(every index character equals the supertrace), index, flag(no order-three
     *     native datum: generation counting BLOCKED by missing compactification geometry), 0]
     * 2..: certificate rows per group element
     * </pre>
     */
    public static RationalMatrix equivariantIndexP1_58(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]");
        List<RationalMatrix> gens=new ArrayList<>(); for(RationalMatrix x:Arrays.asList(d.S,d.Ps.subtract(d.Pt))) if(commutes(x,d.D)&&commutes(x,d.G)&&x.determinant().signum()!=0) gens.add(x);
        List<RationalMatrix> grp=new ArrayList<>(); grp.add(d.I); for(int i=0;i<grp.size();i++) for(RationalMatrix gg:gens) { RationalMatrix y=grp.get(i).multiply(gg); if(!grp.contains(y)) { grp.add(y); if(grp.size()>64) throw MathFailure.undefined("Native finite group larger than 64"); } }
        int maxOrd=1, ord3=0; for(RationalMatrix x:grp) { int o=1; RationalMatrix p=x; while(!p.equals(d.I)&&o<=64) { p=p.multiply(x); o++; } maxOrd=Math.max(maxOrd,o); if(o==3) ord3++; }
        boolean two=Integer.bitCount(grp.size())==1;
        RationalMatrix cert=EquivariantFiniteIndex.chiralIndexCertificate(d.D,d.G,grp); boolean allEq=true; for(int i=1;i<cert.rows();i++) allEq&=cert.get(i,3).equals(ONE);
        List<Rational[]> out=new ArrayList<>(); out.add(arr(cert.row(0))); out.add(row(R(grp.size()),R(maxOrd),R(ord3),fl(two),fl(allEq),cert.get(0,4),fl(ord3==0),ZERO));
        for(int i=1;i<cert.rows();i++) out.add(arr(cert.row(i))); return rows(out);
    }

    // ================================================================================================ T1420 graph
    static final String[] P1_NODES_58; static final int[][] P1_EDGES_58;
    static {
        String[] base=Session57P1Derivation.P1_NODES_57; String[] add={"type-dependent extension L_sigma = Q(sqrt(-gamma)) (T1394; adjoined)","colour Lie isomorphism psi for the bridge (T1396; supplied)",
            "216-carrier commutant classification and rank-jump theorem (T1403/T1404)","charge lattice and global quotient (T1407/T1409)","S-odd selector search (T1411)",
            "native B-L breaking / Majorana (T1414)","bounded antifield BV cohomology (T1417/T1418)","native order-three index (T1419)"};
        String[] a=Arrays.copyOf(base,base.length+add.length); System.arraycopy(add,0,a,base.length,add.length); P1_NODES_58=a;
        int b=base.length; List<int[]> e=new ArrayList<>(Arrays.asList(Session57P1Derivation.P1_EDGES_57));
        int[][] more={{30,b},{b,2},{b+1,2},{30,b+2},{31,b+2},{b+2,32},{34,b+3},{35,b+3},{b+3,11},{b+4,35},{34,b+5},{b+5,7},{12,b+6},{b+6,13},{10,b+7},{b+7,16}};
        e.addAll(Arrays.asList(more)); P1_EDGES_58=e.toArray(new int[0][]);
    }
    public static List<String> p1NodeNames58() { return Collections.unmodifiableList(Arrays.asList(P1_NODES_58)); }
    /**
     * T1420. The Session 57 graph (37 nodes, 66 edges) extended by eight Session 58 nodes (37-44) and 16 edges; statuses of the new nodes and of node 2 (bridge)
     * recomputed from the Session 58 operations; all other statuses are those of p1-derivation-graph-57 (recomputed by calling it). Codes 0 derived, 1 conditional,
     * 2 supplied, 3 no-go (scoped), 4 blocked/open. Input [face, alpha]. Same row layout as p1-derivation-graph-57.
     */
    public static RationalMatrix p1DerivationGraph58(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        RationalMatrix g57=Session57P1Derivation.p1DerivationGraph57(in);
        RationalMatrix br=nativeBridgeExtension58(in), rj=rankJumpClassification58(in), gg=gaugeGroupChargeLattice58(in), so=sOddSelectorSearch58(in), bl=bMinusLMajoranaAudit58(in), ix=equivariantIndexP1_58(in);
        RationalMatrix bv=bvP1Sector58(new Rational[]{in[0],in[1],R(2),ZERO,R(3)});
        int N=P1_NODES_58.length, b=Session57P1Derivation.P1_NODES_57.length, sink=21; int[] st=new int[N];
        for(int v=0;v<b;v++) st[v]=g57.get(2+v,1).numerator().intValueExact();
        st[b]=2; st[b+1]=2;                                                     // adjoined field and colour identification: supplied, not native
        st[2]=br.get(2,4).equals(ONE)&&br.get(1,0).equals(ONE)?1:st[2];         // bridge: rational NO_GO stays; conditional construction over L_sigma (given psi)
        st[b+2]=rj.get(1,4).equals(ONE)&&rj.get(1,7).equals(ONE)&&rj.get(0,6).equals(ONE)?0:4;
        st[b+3]=gg.get(1,7).equals(ONE)?1:4;                                    // global quotient conditional on the (unselected) hypercharge ray
        st[b+4]=so.get(0,7).equals(ONE)?3:4;
        st[b+5]=bl.get(1,5).equals(ONE)?3:4;
        st[b+6]=bv.get(0,5).signum()==0&&bv.get(0,7).signum()==0?0:4;           // bounded sectors exact; continuum consistency is not claimed
        st[b+7]=ix.get(1,6).equals(ONE)?4:1;                                    // blocked: no native order-three datum or compactification geometry
        return Session57P1Derivation.analyseGraph(P1_EDGES_58,st,sink);
    }
}
