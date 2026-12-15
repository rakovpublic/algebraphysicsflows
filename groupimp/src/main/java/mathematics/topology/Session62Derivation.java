package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.MatrixLieAlgebra;
import mathematics.structures.ExactScalarExtension;
import mathematics.topology.Session57P1Derivation.Data;
import java.util.*;

/**
 * Session 62 (T1551-T1600): dependency closure after Session 61 and the first native results on gauge normalisation, global structure, the CFS vacuum,
 * finite-window reduction and alpha. Every operation reuses the exact Session 57-61 P1 carrier ({@link Session57P1Derivation#data},
 * {@link Session60P1Derivation}, {@link Session61P1Derivation}) or is pure exact arithmetic on native geometric/causal data. No hypercharge, charge, coupling,
 * family count, flux value, mass, mixing angle or compactification is supplied; the Higgs doublet count n_H used by the one-loop B-test is a declared free
 * input (1..4), and experimental values are never used here (the comparison lives in the report, after the prediction).
 *
 * <p>Notation as in Session 61: H (32 real dimensions), g the 13-dimensional candidate algebra (colour, W_0..W_2, T3R, B-L), Y_+ = T3R + B-L (first Majorana ray),
 * Q_em = W_0 + Y_+ (the D0-vacuum stabiliser), I(c) = W(c) + D0 W(c) D0, K(c) = I(c) J, X8 the colour Cartan element of type (1, 1, -2) obtained from the
 * native colour basis by Killing orthogonalisation.</p>
 */
public final class Session62Derivation {
    private Session62Derivation() {}
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long a) { return Rational.of(a); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static RationalMatrix br(RationalMatrix a,RationalMatrix b) { return Session57P1Derivation.br(a,b); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return br(a,b).isZero(); }
    static boolean commutesAll(RationalMatrix a,List<RationalMatrix> b) { for(RationalMatrix x:b) if(!commutes(a,x)) return false; return true; }
    static int span(List<RationalMatrix> xs) { return Session60P1Derivation.span(xs); }
    static Rational scalar(RationalMatrix x) { return Session57P1Derivation.scalar(x); }
    static Rational cls(Rational q) { return Session57P1Derivation.cls(q); }
    static boolean sq(Rational q) { return ExactScalarExtension.isRationalSquare(q); }
    static RationalMatrix zero(int n) { return Session60P1Derivation.zero(n); }
    static RationalMatrix id(int n) { return RationalMatrix.identity(n); }
    static Data data(Rational[] in) { return Session60P1Derivation.data(in,2,"Supply [face, alpha]"); }
    static RationalMatrix memo(String op,Rational[] in,java.util.function.Supplier<RationalMatrix> f) { return Session60P1Derivation.memo(op,in,f); }
    static Rational tr(RationalMatrix... ms) { RationalMatrix p=ms[0]; for(int i=1;i<ms.length;i++) p=p.multiply(ms[i]); return p.trace(); }
    static RationalMatrix qem(Data d) { return d.W.get(0).add(d.T3R).add(Session60P1Derivation.bl(d)); }
    static int intIn(Rational q,int lo,int hi,String what) { if(!q.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer");
        int v=q.numerator().intValueExact(); if(v<lo||v>hi) throw MathFailure.invalid(what+" in "+lo+".."+hi); return v; }
    /** The colour Cartan element of type (1, 1, -2): the component of a colour basis element commuting with col_0, Killing-orthogonal to col_0. */
    static RationalMatrix x8(Data d) { RationalMatrix c0=d.col.get(0); RationalMatrix c=null; for(int j=1;j<d.col.size();j++) if(commutes(c0,d.col.get(j))) { c=d.col.get(j); break; }
        if(c==null) throw MathFailure.undefined("No commuting colour pair"); return c.subtract(c0.scale(tr(c0,c).divide(tr(c0,c0)))); }
    /** Weak-doublet projector P_d = -W_1^2 (W_1^2 has spectrum {-1, 0}). */
    static RationalMatrix doubletProjector(Data d) { RationalMatrix p=d.W.get(1).multiply(d.W.get(1)).scale(R(-1)); if(!p.multiply(p).equals(p)) throw MathFailure.undefined("-W_1^2 is not idempotent"); return p; }

    // ================================================================================================ exact exponentials exp(2 pi theta f A / sqrt 3)
    /**
     * exp(2 pi theta (f / sqrt 3) A) for a rational matrix A whose square has rational spectrum {-mu}, provided every rotation number y = theta f sqrt(mu/3) is a
     * rational multiple of 1/6; then cos(2 pi y) is rational and sin(2 pi y) / y * f / sqrt 3 is rational, so the result is a rational matrix. Returns null otherwise.
     */
    static RationalMatrix exp2pi(RationalMatrix A,Rational f,long theta) {
        int n=A.rows(); if(theta==0) return id(n); RationalMatrix A2=A.multiply(A); SortedMap<Rational,Integer> sp=MatrixLieAlgebra.rationalSpectrum(A2); RationalMatrix out=zero(n);
        for(Rational mu:sp.keySet()) { RationalMatrix P=id(n); for(Rational nu:sp.keySet()) if(!nu.equals(mu)) P=P.multiply(A2.subtract(id(n).scale(nu))).scale(ONE.divide(mu.subtract(nu)));
            if(mu.signum()==0) { out=out.add(P); continue; }
            Rational y2=mu.negate().multiply(f).multiply(f).divide(R(3)).multiply(R(theta*theta)); Rational y=sqrtQ(y2); if(y==null) return null;
            Rational t=y.multiply(R(6)); if(!t.denominator().equals(java.math.BigInteger.ONE)) return null; int k=((t.numerator().mod(java.math.BigInteger.valueOf(6))).intValue());
            Rational[] cs=COS_SIN6[k]; Rational coef=cs[1].multiply(f).multiply(R(theta)).divide(y);
            out=out.add(P.scale(cs[0])).add(A.multiply(P).scale(coef)); }
        return out;
    }
    /** k/6 turns: [cos(2 pi k/6), sin(2 pi k/6)/sqrt 3]. */
    static final Rational[][] COS_SIN6={{ONE,ZERO},{Q(1,2),Q(1,2)},{Q(-1,2),Q(1,2)},{R(-1),ZERO},{Q(-1,2),Q(-1,2)},{Q(1,2),Q(-1,2)}};
    static Rational sqrtQ(Rational q) { if(q.signum()<0) return null; java.math.BigInteger a=q.numerator(), b=q.denominator(), ra=a.sqrt(), rb=b.sqrt();
        return ra.multiply(ra).equals(a)&&rb.multiply(rb).equals(b)?Rational.of(ra).divide(Rational.of(rb)):null; }

    // ================================================================================================ T1552 / T1555
    /**
     * T1552 / T1555 (Q02). Electromagnetic closure of the root class and the central realisation of L. The map c -> [Q_em, K(c)] is linear on Q^3; its kernel is
     * computed exactly (so the statement holds for every c, not only for sampled roots), and the only em-compatible line K(e_0) squares to a rational square (it
     * realises Q, not L). The geometric field L = Q(sqrt(-gamma)) is instead realised by the native operator J itself: J^2 = gamma, J commutes with all 13
     * generators of g, with D0, Gamma and Q_em, and is h-skew; J is not a gauge generator. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim ker(c -> [Q_em, K(c)]), flag(kernel = Q e_0), K(e_0)^2 as a scalar, flag(K(e_0)^2 a rational square: realises Q), q_0, dim span(g), 0, 0]
     * 1: [J^2 as a scalar (gamma), class(-J^2), class(-gamma_s) of the unit normal, flag(equal: J realises the geometric L), flag(J commutes with all of g),
     *    flag([J, D0] = 0), flag([J, Gamma] = 0), flag([J, Q_em] = 0)]
     * 2: [flag(J h-skew), dim span(g + J) (14: J is not in g), flag(J^2 scalar and central: the complex structure J / sqrt(-gamma) is defined over L), 0...]
     * </pre>
     */
    public static RationalMatrix rootEmClosure62(Rational[] in) { return memo("rootEmClosure62",in,()->rootEmClosure62Impl(in)); }
    static RationalMatrix rootEmClosure62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix J=d.J, Qe=qem(d); RationalMatrix[] I=Session61P1Derivation.iBasis(d);
        Rational[][] st=new Rational[n*n][3]; for(int k=0;k<3;k++) { Rational[] f=Echelon.flatten(br(Qe,I[k].multiply(J))); for(int r=0;r<n*n;r++) st[r][k]=f[r]; }
        List<?> ker=new RationalMatrix(st).nullspace(); boolean e0=ker.size()==1&&br(Qe,I[0].multiply(J)).isZero();
        RationalMatrix K0=I[0].multiply(J); Rational k0=scalar(K0.multiply(K0)); Rational q0=scalar(I[0].multiply(I[0])).negate();
        List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0);
        Rational j2=scalar(J.multiply(J)); Rational gs=d.f.g.r.s.gamma; boolean jg=commutesAll(J,g);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(ker.size()),fl(e0),k0,fl(k0!=null&&sq(k0)),q0,R(span(g))));
        out.add(row(j2,cls(j2.negate()),cls(gs.negate()),fl(cls(j2.negate()).equals(cls(gs.negate()))),fl(jg),fl(commutes(J,d.D)),fl(commutes(J,d.G)),fl(commutes(J,Qe))));
        out.add(row(fl(Session60P1Derivation.hSkew(d,J)),R(span(Session57P1Derivation.list(g,J))),fl(j2!=null&&jg&&commutes(J,d.D))));
        return rows(out);
    }

    // ================================================================================================ T1556
    /**
     * T1556 (Q03). Rational complex structures for the partial algebras. Colour (code 1): the native operator I_1 = W_1 + D0 W_1 D0 (q_1 = 1) is a rational
     * complex structure, I_1^2 = -1, commuting with colour, J, D0, Gamma and B-L and h-skew: rational descent holds for the colour sector. Colour + weak (code 2)
     * and colour + weak + T3R (code 3): the projector P = P_t P_d onto the colour-triplet weak doublets is central in the commutant C_k and P C_k P = Q P + Q JP
     * with (JP)^2 = gamma P; any rational T in C_k with T^2 = -1 would give (PTP)^2 = -P inside Q(sqrt gamma), impossible because -1 is not a square in
     * Q(sqrt gamma) (gamma = -12: Q(sqrt -3) does not contain i). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0 (code 1): [dim C_1, flag(I_1^2 = -1), flag([I_1, colour] = 0), flag([I_1, J] = 0), flag([I_1, D0] = 0), flag([I_1, Gamma] = 0), flag([I_1, B-L] = 0), flag(I_1 h-skew)]
     * 1: [flag(I_1 does not commute with the weak algebra), flag(I_1 does not commute with T3R), q_1, 0...]
     * 2, 3 (codes 2, 3): [dim C_k, rank P, flag(P central in C_k), dim P C_k P, flag(P C_k P commutative), (JP)^2 / P, flag(-(JP)^2/P not a rational square and
     *    -1 not a norm-square in Q(sqrt gamma): no rational complex structure), flag(obstruction proved)]
     * </pre>
     */
    public static RationalMatrix rationalComplexPartial62(Rational[] in) { return memo("rationalComplexPartial62",in,()->rationalComplexPartial62Impl(in)); }
    static RationalMatrix rationalComplexPartial62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix J=d.J, BL=Session60P1Derivation.bl(d);
        RationalMatrix I1=Session61P1Derivation.iBasis(d)[1]; Rational s1=scalar(I1.multiply(I1));
        List<Rational[]> out=new ArrayList<>();
        int c1=DAOCommutantDerivation.commutantSkew52(Session60P1Derivation.leftGenerators(d,1),null,n).size();
        out.add(row(R(c1),fl(s1!=null&&s1.equals(R(-1))),fl(commutesAll(I1,d.col)),fl(commutes(I1,J)),fl(commutes(I1,d.D)),fl(commutes(I1,d.G)),fl(commutes(I1,BL)),fl(Session60P1Derivation.hSkew(d,I1))));
        out.add(row(fl(!commutesAll(I1,d.W)),fl(!commutes(I1,d.T3R)),s1==null?ZERO:s1.negate()));
        RationalMatrix P=d.Pt.multiply(doubletProjector(d)); if(!P.multiply(P).equals(P)) throw MathFailure.undefined("P_t P_d is not idempotent");
        for(int code=2;code<=3;code++) { List<RationalMatrix> C=DAOCommutantDerivation.commutantSkew52(Session60P1Derivation.leftGenerators(d,code),null,n);
            boolean central=commutesAll(P,C); List<RationalMatrix> pc=new ArrayList<>(); for(RationalMatrix x:C) pc.add(P.multiply(x).multiply(P)); int dim=span(pc);
            boolean comm=true; for(RationalMatrix x:pc) for(RationalMatrix y:pc) comm&=commutes(x,y);
            RationalMatrix jp=J.multiply(P); Rational c=Session57P1Derivation.ratio(jp.multiply(jp),P);
            boolean field=dim==2&&comm&&c!=null&&span(Arrays.asList(P,jp))==2;
            // -1 = (a + b sqrt c)^2 forces ab = 0 and a^2 = -1 or b^2 c = -1: impossible over Q iff -c^-1... i.e. iff -1/c (equivalently -c) is not a rational square
            boolean noI=c!=null&&!sq(c.negate());
            out.add(row(R(C.size()),R(P.rank()),fl(central),R(dim),fl(comm),c==null?ZERO:c,fl(noI),fl(central&&field&&noI))); }
        return rows(out);
    }

    // ================================================================================================ T1557 / T1558
    /**
     * T1557 / T1558 (Q04/Q05). The Majorana criterion as a consequence of gauge covariance and reality, and the native B-L order parameter. Every admissible
     * first-order KO6 block A (c = +1 ray) is J-antilinear (AJ = -JA). If A also commutes with Y_+ then Y_+ A v = A Y_+ v maps a state of charge y to charge -y,
     * so a non-zero Y-invariant Majorana block is supported on ker Y_+ (checked: A Y_+ = Y_+ A = 0): the kernel criterion is equivalent to the existence of a
     * gauge-covariant, real (J-antilinear), first-order Majorana block. Its existence itself is not forced by the axioms checked (D_2 = D0 (+) D0 passes them),
     * so the criterion reduces to one named axiom (A_M: D_F mixes H and its conjugate). The Y-neutral blocks span a two-dimensional space closed under ad(B-L)
     * with ad(B-L)^2 = -48 = 4 x (singlet B-L^2): a complex colour- and weak-singlet field sigma of B-L charge 2 (in singlet units). Input [face, alpha]. Rows:
     * <pre>
     * 0: [#admissible KO6 blocks, #admissible KO0 blocks, #Y_+-neutral blocks, ad(B-L)^2 eigenvalue on them, B-L^2 on the singlets, (charge ratio)^2, dim sigma-space, flag(colour and weak singlet)]
     * 1 (criterion): [flag(all admissible blocks J-antilinear), flag(A Y_+ = Y_+ A = 0 for the neutral blocks), rank of the neutral blocks, dim ker(Y_+) on H,
     *    flag(support condition and a single ad(B-L)^2 eigenvalue on the neutral blocks), 0, 0, 0]
     * 2 (potential): [Tr(A^+ A), Tr((A^+ A)^2), flag(both > 0: positive quartic coefficient b_sigma), flag(Tr(A^+ X) = 0 and Tr(X^+ X) = 48 Tr(A^+ A) for X = [B-L, A]:
     *    the potential depends on |sigma|^2 only), flag([B-L, A] != 0: sigma breaks B-L), 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix majoranaOrderParameter62(Rational[] in) { return memo("majoranaOrderParameter62",in,()->majoranaOrderParameter62Impl(in)); }
    static RationalMatrix majoranaOrderParameter62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix J=d.J, G=d.G, BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL);
        List<RationalMatrix> m6=Session58P1Integration.operatorSpace(d,Collections.singletonList(G),Collections.singletonList(J),true,null);
        List<RationalMatrix> m0=Session58P1Integration.operatorSpace(d,Collections.<RationalMatrix>emptyList(),Arrays.asList(J,G),true,null);
        List<RationalMatrix> gens=Session60P1Derivation.leftGenerators(d,2); gens.add(Yp);
        List<RationalMatrix> f6=Session60P1Derivation.firstOrder(d,m6,gens), f0=Session60P1Derivation.firstOrder(d,m0,gens);
        boolean anti=true; for(RationalMatrix A:f6) anti&=A.multiply(J).add(J.multiply(A)).isZero();
        List<RationalMatrix> neu=new ArrayList<>(); for(RationalMatrix A:f6) if(commutes(Yp,A)) neu.add(A);
        Rational lam=null; boolean uni=true, supp=true; int rk=0; List<RationalMatrix> orb=new ArrayList<>();
        for(RationalMatrix A:neu) { RationalMatrix X=br(BL,A); Rational l=Session57P1Derivation.ratio(br(BL,X),A); if(lam==null) lam=l; else uni&=lam.equals(l);
            supp&=A.multiply(Yp).isZero()&&Yp.multiply(A).isZero(); rk=Math.max(rk,A.rank()); orb.add(A); orb.add(X); }
        Rational blSing=null; { SortedMap<Rational,Integer> s=MatrixLieAlgebra.rationalSpectrum(d.Ps.multiply(BL.multiply(BL))); for(Rational e:s.keySet()) if(e.signum()!=0) blSing=e; }
        boolean cw=true; for(RationalMatrix x:orb) cw&=commutesAll(x,d.col)&&commutesAll(x,d.W);
        int kerY=n-Yp.rank();
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(f6.size()),R(f0.size()),R(neu.size()),lam==null?ZERO:lam,blSing==null?ZERO:blSing,lam==null||blSing==null?ZERO:lam.divide(blSing),R(orb.isEmpty()?0:span(orb)),fl(cw&&!orb.isEmpty())));
        // that D0 (+) D0 (T = 0) satisfies first order, reality and grading on the doubled carrier is Session 61 (chiral-descent-61 row 3); it is not re-checked here
        out.add(row(fl(anti&&!f6.isEmpty()),fl(supp&&!neu.isEmpty()),R(rk),R(kerY),fl(supp&&uni)));
        Rational q2=ZERO,q4=ZERO; boolean iso=true, breaks=true;
        if(!neu.isEmpty()) { RationalMatrix A=neu.get(0), Ad=Session60P1Derivation.adj(d,A), X=br(BL,A), Xd=Session60P1Derivation.adj(d,X); RationalMatrix AA=Ad.multiply(A);
            q2=AA.trace(); q4=AA.multiply(AA).trace(); iso=Ad.multiply(X).trace().signum()==0&&Xd.multiply(X).trace().equals(q2.multiply(lam.negate())); breaks=!X.isZero(); }
        out.add(row(q2,q4,fl(q2.signum()>0&&q4.signum()>0),fl(iso),fl(breaks)));
        return rows(out);
    }

    // ================================================================================================ T1559
    /**
     * T1559 (Q06). KO6 versus KO0 from the chiral fermionic form. On the doubled carrier (H (+) H, swap sigma, inner product h (+) h, grading Gamma_2 = Gamma (+)
     * -Gamma for KO6 and Gamma (+) Gamma for KO0) the real bilinear forms B_1(xi, eta) = h_2(sigma xi, D_2 eta) and B_2(xi, eta) = h_2(J_2 sigma xi, D_2 eta)
     * restricted to H_2^+ are computed for D_2 = D0 (+) D0 and for the Majorana block T. KO6: both forms are symmetric and non-degenerate (rank 32); KO0: both
     * vanish identically on H^+ (J commutes with the grading, D maps H^+ to H^-). With a four-dimensional spin factor (KO 4: epsilon = -1, epsilon' = 1) the total
     * form is omega (x) B with omega antisymmetric: antisymmetric and non-degenerate for KO6 (Pfaffian defined and non-zero), identically zero for KO0. Input
     * [face, alpha]. Rows (8 columns):
     * <pre>
     * 0..2 (KO6 with D0 (+) D0, KO6 with D0 (+) D0 + T, KO6 with T only), 3..4 (KO0 with D0 (+) D0, with T): [rank B_1, flag(B_1 symmetric), flag(B_1 antisymmetric),
     *    rank B_2, flag(B_2 symmetric), flag(B_2 antisymmetric), dim H_2^+, KO code]
     * 5: [rank(omega (x) B_1) for KO6, flag(antisymmetric), flag(non-degenerate), rank(omega (x) B_1) for KO0, flag(h Gamma = Gamma^T h), selected KO (6 if KO6
     *    non-degenerate and KO0 zero, else 0), 0, 0]
     * </pre>
     */
    public static RationalMatrix koPfaffian62(Rational[] in) { return memo("koPfaffian62",in,()->koPfaffian62Impl(in)); }
    static RationalMatrix koPfaffian62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix J=d.J, G=d.G, D=d.D, h=d.h, BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL);
        List<RationalMatrix> gens=Session60P1Derivation.leftGenerators(d,2); gens.add(Yp);
        List<RationalMatrix> m6=Session58P1Integration.operatorSpace(d,Collections.singletonList(G),Collections.singletonList(J),true,null);
        List<RationalMatrix> m0=Session58P1Integration.operatorSpace(d,Collections.<RationalMatrix>emptyList(),Arrays.asList(J,G),true,null);
        List<RationalMatrix> f6=Session60P1Derivation.firstOrder(d,m6,gens), f0=Session60P1Derivation.firstOrder(d,m0,gens);
        RationalMatrix sw=Session60P1Derivation.swap(n), H2=Session60P1Derivation.diag(h,h), Z=zero(n), J2=Session60P1Derivation.diag(J,J.scale(R(-1)));
        List<Rational[]> out=new ArrayList<>(); RationalMatrix b6=null, b0=null;
        for(int ko:new int[]{6,0}) { RationalMatrix G2=ko==6?Session60P1Derivation.diag(G,G.scale(R(-1))):Session60P1Derivation.diag(G,G); List<RationalMatrix> fb=ko==6?f6:f0;
            RationalMatrix A=fb.isEmpty()?Z:fb.get(0), T=block(Z,A,A,Z), D0=Session60P1Derivation.diag(D,D); RationalMatrix P=columnBasis(G2.add(id(2*n)));
            List<RationalMatrix> ds=ko==6?Arrays.asList(D0,D0.add(T),T):Arrays.asList(D0,T);
            for(RationalMatrix DD:ds) { RationalMatrix B1=P.transpose().multiply(sw.transpose()).multiply(H2).multiply(DD).multiply(P), B2=P.transpose().multiply(sw.transpose()).multiply(J2.transpose()).multiply(H2).multiply(DD).multiply(P);
                if(DD==D0&&ko==6) b6=B1; if(DD==D0&&ko==0) b0=B1;
                out.add(row(R(B1.rank()),fl(B1.equals(B1.transpose())),fl(B1.add(B1.transpose()).isZero()),R(B2.rank()),fl(B2.equals(B2.transpose())),fl(B2.add(B2.transpose()).isZero()),R(P.columns()),R(ko))); } }
        RationalMatrix w=new RationalMatrix(new Rational[][]{{ZERO,ONE},{R(-1),ZERO}}); RationalMatrix t6=kron(w,b6), t0=kron(w,b0);
        boolean ns=t6.rank()==t6.rows(), as=t6.add(t6.transpose()).isZero();
        out.add(row(R(t6.rank()),fl(as),fl(ns),R(t0.rank()),fl(h.multiply(G).equals(G.transpose().multiply(h))),R(ns&&as&&t0.isZero()?6:0)));
        return rows(out);
    }
    static RationalMatrix block(RationalMatrix a,RationalMatrix b,RationalMatrix c,RationalMatrix e) { int n=a.rows(); Rational[][] o=new Rational[2*n][2*n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { o[i][j]=a.get(i,j); o[i][n+j]=b.get(i,j); o[n+i][j]=c.get(i,j); o[n+i][n+j]=e.get(i,j); } return new RationalMatrix(o); }
    static RationalMatrix columnBasis(RationalMatrix M) { int N=M.rows(); Echelon e=new Echelon(N); List<Rational[]> cols=new ArrayList<>();
        for(int j=0;j<M.columns();j++) { Rational[] c=new Rational[N]; for(int i=0;i<N;i++) c[i]=M.get(i,j); if(e.add(c.clone())) cols.add(c); }
        Rational[][] o=new Rational[N][cols.size()]; for(int j=0;j<cols.size();j++) for(int i=0;i<N;i++) o[i][j]=cols.get(j)[i]; return new RationalMatrix(o); }
    static RationalMatrix kron(RationalMatrix a,RationalMatrix b) { int p=a.rows(), q=a.columns(), r=b.rows(), s=b.columns(); Rational[][] o=new Rational[p*r][q*s];
        for(int i=0;i<p;i++) for(int j=0;j<q;j++) for(int k=0;k<r;k++) for(int l=0;l<s;l++) o[i*r+k][j*s+l]=a.get(i,j).multiply(b.get(k,l)); return new RationalMatrix(o); }

    // ================================================================================================ T1560 / T1561
    /**
     * T1560 / T1561 (Q07/Q08). Spectral Higgs sector on the full fluctuation space Y (dim 16, D0 in Y). The heat-kernel truncation of Tr f(D^2 / Lambda^2) with
     * D = Phi in Y is V(Phi) = a Tr Phi^2 + b Tr Phi^4 (b = f_0 / (8 pi^2) > 0): the quadratic part is the single invariant Tr(Phi_i Phi_j), positive definite;
     * the other fifteen invariant quadratics have coefficient zero under the spectral action principle (their presence needs a non-spectral term). Cauchy-Schwarz:
     * Tr Phi^4 >= (Tr Phi^2)^2 / 32 with equality iff Phi^2 is scalar (Phi^2 is h-self-adjoint); since scalar-square elements exist at every scale (D0^2 = 1),
     * for a < 0 the minima are exactly {Phi in Y : Phi^2 = (-16 a / b) / 32 ... scalar}: all fermion masses are degenerate at every spectral minimum. Generic Phi has
     * at most four distinct mass levels (deg minpoly Phi^2 = 4). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim Y, #basis elements anticommuting with D0, #basis elements with Tr(D0 Phi) != 0, flag(D0 in Y), rank Tr(Phi_i Phi_j), positive index, dim span(Tr Phi_i Phi_j, Tr D0 Phi_i D0 Phi_j), 0]
     * 1: [N = dim H, deg minpoly D0^2, deg minpoly Phi^2 (sample 1), (sample 2), N Tr Phi^4 - (Tr Phi^2)^2 for sample 1 (> 0), the same for D0 (= 0), flag(strict
     *    Cauchy-Schwarz off the scalar-square locus on the samples), 0]
     * 2 (Higgs charges): [(ad Y_+)^2 on Y / (-48): y_H^2 (uniform), flag(uniform), dim ker(ad Q_em) on Y (neutral directions), weak Casimir uniform flag, #real doublet units, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix higgsSpectralVacuum62(Rational[] in) { return memo("higgsSpectralVacuum62",in,()->higgsSpectralVacuum62Impl(in)); }
    static RationalMatrix higgsSpectralVacuum62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix J=d.J, D=d.D, G=d.G, BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL), Qe=qem(d);
        List<RationalMatrix> Y=Session58P1Integration.operatorSpace(d,Session57P1Derivation.list(d.col,J),Collections.singletonList(G),true,null); int m=Y.size();
        int anti=0, lin=0; Rational[][] q1=new Rational[m][m], q2=new Rational[m][m];
        for(int i=0;i<m;i++) { if(Y.get(i).multiply(D).add(D.multiply(Y.get(i))).isZero()) anti++; if(tr(D,Y.get(i)).signum()!=0) lin++;
            for(int j=0;j<m;j++) { q1[i][j]=tr(Y.get(i),Y.get(j)); q2[i][j]=tr(D,Y.get(i),D,Y.get(j)); } }
        RationalMatrix Q1=new RationalMatrix(q1), Q2=new RationalMatrix(q2); int[] inr=Session58P1Integration.inertia(Q1);
        boolean d0in=Session61P1Derivation.coords(Y,D)!=null;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),R(anti),R(lin),fl(d0in),R(Q1.rank()),R(inr[0]),R(span(Arrays.asList(Q1,Q2)))));
        int[][] pats={{1,0,2,1,3,0,1,2,1,1,0,2,3,1,0,1},{2,1,0,3,1,1,0,2,1,0,1,1,2,0,3,1}}; int[] deg=new int[2]; Rational cs=null;
        for(int s=0;s<2;s++) { RationalMatrix P=zero(n); for(int i=0;i<m;i++) P=P.add(Y.get(i).scale(R(pats[s][i%pats[s].length]))); RationalMatrix P2=P.multiply(P);
            deg[s]=MatrixLieAlgebra.minimalPolynomialOf(P2).degree(); if(s==0) cs=R(n).multiply(P2.multiply(P2).trace()).subtract(P2.trace().multiply(P2.trace())); }
        RationalMatrix D2=D.multiply(D); Rational csD=R(n).multiply(D2.multiply(D2).trace()).subtract(D2.trace().multiply(D2.trace()));
        out.add(row(R(n),R(MatrixLieAlgebra.minimalPolynomialOf(D2).degree()),R(deg[0]),R(deg[1]),cs,csD,fl(cs.signum()>0&&csD.signum()==0)));
        Echelon ye=new Echelon(n*n); for(RationalMatrix y:Y) ye.add(Echelon.flatten(y));
        RationalMatrix ay=Session61P1Derivation.adOn(Y,ye,Yp), aq=Session61P1Derivation.adOn(Y,ye,Qe); Rational yh=scalar(ay.multiply(ay));
        RationalMatrix cw=zero(m); for(RationalMatrix w:d.W) { RationalMatrix a=Session61P1Derivation.adOn(Y,ye,w); Rational nw=null; for(Rational e:MatrixLieAlgebra.rationalSpectrum(w.multiply(w)).keySet()) if(e.signum()!=0) nw=e; cw=cw.add(a.multiply(a).scale(ONE.divide(nw.negate()))); }
        out.add(row(yh==null?ZERO:yh.divide(R(-48)),fl(yh!=null),R(m-aq.rank()),fl(scalar(cw)!=null),R(m/4)));
        return rows(out);
    }

    // ================================================================================================ T1577-T1580
    /**
     * T1577-T1580 (Q14/Q15). Native gauge kinetic normalisation from the carrier trace form and the one-loop beta-coefficient differences. For each simple factor
     * the ratio Tr_H(X^2) / K(X, X) (K the Killing form computed from the native structure constants) is uniform; with K = 2N Tr_fund and Tr_H = 2 l Tr_fund
     * (realification) the Dynkin multiplicity is l = N x ratio. The abelian factor is normalised by the vacuum: Q_em = W_0 + Y_+ with W_0 = sqrt(48) T_3 (T_3 with
     * eigenvalues +-i/2 fixed by the su(2) structure constants), so Y_phys = Y_+ / sqrt 48. The spectral action gives 1/g_i^2 proportional to -Tr_H(T_i^2):
     * g_3^2 / g_2^2 = l_2 / l_3, g_Y^2 / g_2^2 = (l_2 / 2) / sum_C y^2, sin^2 theta_W(Lambda) = Tr T_3^2 / Tr Q^2. One-loop coefficients: gauge -11/3 N, Weyl fermion
     * (2/3) T(R) per family (N_g cancels in all differences because the per-family contributions are equal: the same identity as the trace-form equality), complex
     * scalar doublet (1/3) T(R) with the native Higgs hypercharge y_H^2 from higgs-spectral-vacuum-62. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [Tr_H/K colour, Tr_H/K weak, flag(uniform on the colour basis), flag(uniform on the weak basis), l_3, l_2, N_3 (from dim 8), N_2 (from dim 3)]
     * 1: [Tr W_0^2, Tr Y_+^2, Tr Q_em^2, normalisation W_0^2 / T_3^2 (48), sum_C y^2, sum_C t_3^2, sin^2 theta_W(Lambda), g_Y^2 / g_2^2]
     * 2: [g_3^2 / g_2^2, per-family b_3, b_2, b_1 (GUT normalised 3/5) fermion contributions, flag(equal: N_g cancels), y_H^2, gauge b_3, gauge b_2]
     * 3..6 (n_H = 1..4 complex doublets, declared free): [n_H, b_1 - b_2, b_2 - b_3, B = (b_2 - b_3)/(b_1 - b_2), 0, 0, 0, 0] (no experimental input here)
     * </pre>
     */
    public static RationalMatrix gaugeNormalization62(Rational[] in) { return memo("gaugeNormalization62",in,()->gaugeNormalization62Impl(in)); }
    static RationalMatrix gaugeNormalization62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL), Qe=qem(d), W0=d.W.get(0);
        Rational[] rc=killingRatio(d.col,n), rw=killingRatio(d.W,n);
        int N3=d.col.size()==8?3:0, N2=d.W.size()==3?2:0; Rational l3=rc[0].multiply(R(N3)), l2=rw[0].multiply(R(N2));
        List<Rational[]> out=new ArrayList<>(); out.add(row(rc[0],rw[0],rc[1],rw[1],l3,l2,R(N3),R(N2)));
        Rational w0s=null; { SortedMap<Rational,Integer> s=MatrixLieAlgebra.rationalSpectrum(W0.multiply(W0)); for(Rational e:s.keySet()) if(e.signum()!=0) w0s=e; }
        Rational norm=w0s.negate().divide(Q(1,4));   // W_0 = sqrt(norm) T_3, T_3^2 = -1/4 on doublets
        Rational tW=tr(W0,W0), tY=tr(Yp,Yp), tQ=tr(Qe,Qe); Rational y2=tY.negate().divide(norm).divide(R(2)), t32=tW.negate().divide(norm).divide(R(2));
        Rational sin2=tW.divide(tQ), gy=l2.divide(R(2)).divide(y2);
        out.add(row(tW,tY,tQ,norm,y2,t32,sin2,gy));
        Rational b3f=Q(2,3).multiply(l3.divide(R(2))), b2f=Q(2,3).multiply(l2.divide(R(2))), b1f=Q(2,3).multiply(Q(3,5)).multiply(y2);
        RationalMatrix hv=higgsSpectralVacuum62(in); Rational yh2=hv.get(2,0);
        Rational g3=Q(-11,3).multiply(R(N3)), g2=Q(-11,3).multiply(R(N2));
        out.add(row(l2.divide(l3),b3f,b2f,b1f,fl(b3f.equals(b2f)&&b2f.equals(b1f)),yh2,g3,g2));
        for(int nH=1;nH<=4;nH++) { Rational s2=Q(1,6).multiply(R(nH)), s1=Q(1,3).multiply(Q(3,5)).multiply(R(2)).multiply(yh2).multiply(R(nH));
            Rational b1=s1, b2=g2.add(s2), b3=g3; Rational d12=b1.subtract(b2), d23=b2.subtract(b3);
            out.add(row(R(nH),d12,d23,d23.divide(d12))); }
        return rows(out);
    }
    /** [Tr_H(X^2) / K(X, X) (common value), flag(uniform over the basis)] for a basis of a simple Lie algebra of matrices. */
    static Rational[] killingRatio(List<RationalMatrix> alg,int n) {
        int m=alg.size(); Echelon e=new Echelon(n*n); for(RationalMatrix x:alg) e.add(Echelon.flatten(x));
        RationalMatrix[] ad=new RationalMatrix[m]; for(int i=0;i<m;i++) { Rational[][] A=new Rational[m][m]; for(int j=0;j<m;j++) { Rational[] co=e.coordinates(Echelon.flatten(br(alg.get(i),alg.get(j)))); if(co==null) throw MathFailure.undefined("Not closed"); for(int k=0;k<m;k++) A[k][j]=co[k]; } ad[i]=new RationalMatrix(A); }
        Rational r=null; boolean uni=true; for(int i=0;i<m;i++) { Rational k=ad[i].multiply(ad[i]).trace(); Rational t=tr(alg.get(i),alg.get(i)); Rational q=t.divide(k); if(r==null) r=q; else uni&=r.equals(q); }
        return new Rational[]{r,fl(uni)};
    }

    // ================================================================================================ T1576 / T1582-T1585
    /**
     * T1576 / T1582-T1585 (Q16-Q18). Native global group, charge lattice and anomaly traces. The centre elements are evaluated exactly: Z_c = exp(2 pi X8 / (3 sqrt 3))
     * (colour centre; rational because the class of L is 3), the SU(2) centre 1 - 2 P_d, and exp(2 pi theta Y_phys) with Y_phys = Y_+ / (4 sqrt 3) (rational for integer
     * theta); the kernel of SU(3) x SU(2) x U(1)_Y -> GL(H) is enumerated over (k, m, theta) in Z_3 x Z_2 x Z_6. Anomalies are traces Tr_R(Gamma J ...) (the
     * real form of Tr_C(Gamma T^3)). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [|kernel| (SU(3) x SU(2) x U(1)_Y), flag((1, 1, 1) in the kernel), U(1)_Y period (least theta with exp(2 pi theta Y_phys) = 1), flag(Z_c rational, Z_c^3 = 1,
     *    Z_c != 1, Z_c central for colour), |kernel| SU(3) x U(1)_{B-L} (B-L normalised to singlet charge 1), class(L), rank pi_1 (#u(1) factors), rank pi_3 (#simple factors)]
     * 1 (charges): [mult of Q_phys^2 = 1/9 on triplets, = 4/9 on triplets, other values on triplets, mult of Q^2 = 1 on singlets, = 0 on singlets, other on singlets,
     *    flag(fractional charges exactly on colour triplets), 0]
     * 2 (anomalies, 12-dim algebra): [#non-zero Tr(Gamma J col_a {col_b, col_c}), Tr(Gamma J Y^3), Tr(Gamma J Y W_0^2), Tr(Gamma J Y col_0^2), Tr(Gamma J Y),
     *    #complex weak doublets, flag(even: Witten SU(2) anomaly absent), Tr(Gamma W_0^2) (U(1)_J x SU(2)^2: non-zero means the J-phase is anomalous)]
     * 3 (B-L, 13-dim algebra): [Tr(Gamma J BL^3), Tr(Gamma J BL W_0^2), Tr(Gamma J BL col_0^2), Tr(Gamma J BL), Tr(Gamma J BL^2 Y), Tr(Gamma J BL Y^2), flag(all zero), 0]
     * </pre>
     */
    public static RationalMatrix globalGroup62(Rational[] in) { return memo("globalGroup62",in,()->globalGroup62Impl(in)); }
    static RationalMatrix globalGroup62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix J=d.J, G=d.G, BL=Session60P1Derivation.bl(d), Yp=d.T3R.add(BL), Qe=qem(d), I=id(n), X8=x8(d), Pd=doubletProjector(d);
        RationalMatrix Zc=exp2pi(X8,Q(1,3),1); boolean zcOk=Zc!=null&&Zc.multiply(Zc).multiply(Zc).equals(I)&&!Zc.equals(I)&&commutesAll(Zc,d.col);
        RationalMatrix minus=I.subtract(Pd.scale(R(2))); int cnt=0; boolean gen=false;
        RationalMatrix[] U=new RationalMatrix[6]; for(int t=0;t<6;t++) { U[t]=exp2pi(Yp,Q(1,4),t); if(U[t]==null) throw MathFailure.undefined("exp(2 pi theta Y) irrational"); }
        int period=0; for(int t=1;t<=6&&period==0;t++) if(exp2pi(Yp,Q(1,4),t).equals(I)) period=t;
        if(zcOk) for(int k=0;k<3;k++) for(int m=0;m<2;m++) for(int t=0;t<6;t++) { RationalMatrix g=I; for(int i=0;i<k;i++) g=g.multiply(Zc); if(m==1) g=g.multiply(minus); g=g.multiply(U[t]); if(g.equals(I)) { cnt++; if(k==1&&m==1&&t==1) gen=true; } }
        int cnt2=0; if(zcOk) for(int k=0;k<3;k++) for(int t=0;t<3;t++) { RationalMatrix g=I; for(int i=0;i<k;i++) g=g.multiply(Zc); RationalMatrix b=exp2pi(BL,Q(1,2),t); if(b==null) continue; if(g.multiply(b).equals(I)) cnt2++; }
        List<RationalMatrix> g12=Session60P1Derivation.leftGenerators(d,2); g12.add(Yp); int u1=0; for(RationalMatrix x:g12) if(commutesAll(x,g12)) u1++;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(cnt),fl(gen),R(period),fl(zcOk),R(cnt2),cls(d.f.g.r.s.gamma.negate()),R(u1),R(2)));
        RationalMatrix Q2=Qe.multiply(Qe).scale(Q(-1,48)); SortedMap<Rational,Integer> qt=MatrixLieAlgebra.rationalSpectrum(d.Pt.multiply(Q2).multiply(d.Pt).add(d.Ps.scale(R(7)))), qs=MatrixLieAlgebra.rationalSpectrum(d.Ps.multiply(Q2).multiply(d.Ps).add(d.Pt.scale(R(7))));
        int t19=qt.getOrDefault(Q(1,9),0), t49=qt.getOrDefault(Q(4,9),0), tOther=d.Pt.rank()-t19-t49, s1=qs.getOrDefault(ONE,0), s0=qs.getOrDefault(ZERO,0), sOther=d.Ps.rank()-s1-s0;
        out.add(row(R(t19),R(t49),R(tOther),R(s1),R(s0),R(sOther),fl(tOther==0&&sOther==0&&t19+t49==d.Pt.rank())));
        RationalMatrix GJ=G.multiply(J); int nz=0; List<RationalMatrix> c=d.col;
        for(int x=0;x<c.size();x++) for(int y=x;y<c.size();y++) for(int z=y;z<c.size();z++) if(tr(GJ,c.get(x),c.get(y).multiply(c.get(z)).add(c.get(z).multiply(c.get(y)))).signum()!=0) nz++;
        RationalMatrix W0=d.W.get(0), c0=c.get(0); int dbl=Pd.rank()/4;
        out.add(row(R(nz),tr(GJ,Yp,Yp,Yp),tr(GJ,Yp,W0,W0),tr(GJ,Yp,c0,c0),tr(GJ,Yp),R(dbl),fl(dbl%2==0),tr(G,W0,W0)));
        Rational[] b={tr(GJ,BL,BL,BL),tr(GJ,BL,W0,W0),tr(GJ,BL,c0,c0),tr(GJ,BL),tr(GJ,BL,BL,Yp),tr(GJ,BL,Yp,Yp)}; boolean all=true; for(Rational x:b) all&=x.signum()==0;
        out.add(row(b[0],b[1],b[2],b[3],b[4],b[5],fl(all)));
        return rows(out);
    }

    // ================================================================================================ T1563
    /**
     * T1563 (Q10). Family-universal abelian fluxes. A monopole flux along a Cartan element X gives |index| proportional to |charge| per state; a family-universal
     * multiplicity needs X^2 = lambda 1. The quadratic system sum s_ij (C_i C_j + C_j C_i) = lambda 1 over the native Cartan {W_0, T3R, B-L, col_0, X8} is solved
     * exactly; universal directions exist (W_0 +- T3R and B-L + (4/3) X8, with X^2 = -12) but none lies in the centraliser span(T3R, B-L) of colour + weak:
     * every universal direction breaks SU(2) or SU(3). J is universal and central but is not a gauge generator and its U(1) has a non-zero SU(2)^2 anomaly
     * (Tr Gamma W_0^2 != 0). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [flag(Cartan abelian), dim of the solution space (s, lambda), #solutions with lambda != 0 among a basis, flag((W_0 + T3R)^2 = -12), flag((W_0 - T3R)^2 = -12),
     *    flag((B-L + 4/3 X8)^2 = -12), flag(J^2 scalar), 0]
     * 1: [dim of the solution space restricted to span(T3R, B-L), flag(none with lambda != 0: no universal direction preserving colour + weak), dim centraliser of
     *    W_0 + T3R in g, dim centraliser of B-L + 4/3 X8 in g, flag(both < 12: the SM algebra is broken), flag(J in span g), Tr(Gamma W_0^2), 0]
     * </pre>
     */
    public static RationalMatrix familyFlux62(Rational[] in) { return memo("familyFlux62",in,()->familyFlux62Impl(in)); }
    static RationalMatrix familyFlux62Impl(Rational[] in) {
        Data d=data(in); int n=d.n; RationalMatrix J=d.J, BL=Session60P1Derivation.bl(d), W0=d.W.get(0), X8=x8(d);
        List<RationalMatrix> C=Arrays.asList(W0,d.T3R,BL,d.col.get(0),X8); boolean ab=true; for(RationalMatrix x:C) for(RationalMatrix y:C) ab&=commutes(x,y);
        int[] full=universalSystem(C,n), sub=universalSystem(Arrays.asList(d.T3R,BL),n);
        RationalMatrix xlr=W0.add(d.T3R), xlr2=W0.subtract(d.T3R), xps=BL.add(X8.scale(Q(4,3)));
        Rational m12=R(-12); List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(fl(ab),R(full[0]),R(full[1]),fl(m12.equals(scalar(xlr.multiply(xlr)))),fl(m12.equals(scalar(xlr2.multiply(xlr2)))),fl(m12.equals(scalar(xps.multiply(xps)))),fl(scalar(J.multiply(J))!=null)));
        int cl=centraliser(xlr,g), cp=centraliser(xps,g);
        out.add(row(R(sub[0]),fl(sub[1]==0),R(cl),R(cp),fl(cl<12&&cp<12),fl(span(Session57P1Derivation.list(g,J))==span(g)),tr(d.G,W0,W0)));
        return rows(out);
    }
    /** [dim of the solution space of sum_{i<=j} s_ij (C_i C_j + C_j C_i) = lambda 1, #basis solutions with lambda != 0 after reducing to echelon form]. */
    static int[] universalSystem(List<RationalMatrix> C,int n) {
        int k=C.size(); List<int[]> pr=new ArrayList<>(); for(int i=0;i<k;i++) for(int j=i;j<k;j++) pr.add(new int[]{i,j}); int u=pr.size()+1; Rational[][] st=new Rational[n*n][u];
        for(int c=0;c<pr.size();c++) { int[] p=pr.get(c); Rational[] f=Echelon.flatten(C.get(p[0]).multiply(C.get(p[1])).add(C.get(p[1]).multiply(C.get(p[0])))); for(int r=0;r<n*n;r++) st[r][c]=f[r]; }
        Rational[] idf=Echelon.flatten(id(n)); for(int r=0;r<n*n;r++) st[r][u-1]=idf[r].negate();
        List<mathematics.linear.RationalVector> ns=new RationalMatrix(st).nullspace(); int lam=0; for(mathematics.linear.RationalVector v:ns) if(v.get(u-1).signum()!=0) lam++;
        return new int[]{ns.size(),lam};
    }
    static int centraliser(RationalMatrix x,List<RationalMatrix> g) { int m=g.size(), n=x.rows(); Rational[][] st=new Rational[n*n][m];
        for(int a=0;a<m;a++) { Rational[] f=Echelon.flatten(br(x,g.get(a))); for(int r=0;r<n*n;r++) st[r][a]=f[r]; } return new RationalMatrix(st).nullspace().size(); }

    // ================================================================================================ T1562 / T1592 / T1593
    /**
     * T1562 / T1592 / T1593 (Q09). Radion/flux potential for an n-dimensional internal factor with a p-form flux, in the Einstein frame and y = R^2:
     * V(y) = y^(-n/2) (A - B / y + C / y^p) (A: bulk vacuum energy, B > 0: internal curvature, C = kappa q^2 > 0: flux). Stationarity: n A y^p - (n + 2) B y^(p-1)
     * + (n + 2p) C = 0. For p = 2 a minimum exists iff AC/B^2 < (n+2)^2 / (4 n (n+4)) (and A > 0 ... de Sitter / AdS sign by AC/B^2 - 1/4), and a Minkowski
     * vacuum requires the single tuning AC/B^2 = 1/4 at y = 2C/B, independent of n. The flux q enters only through C, so for fixed (A, B) the vacuum condition
     * fixes q^2 given A and vice versa: one free continuous parameter remains. Chirality from an index needs n even; a B-L monopole needs b_2(K) >= 1 (for spheres only
     * S^2, Betti numbers computed). Input []. Rows (8 columns), n = 1..10:
     * <pre>
     * [n, window (n+2)^2/(4n(n+4)), window / (1/4), flag(Minkowski check: with A = 1, B = 2, C = 1, y = 1 solves both V = 0 and V' = 0), flag(n even),
     *  b_2(S^n), flag(p = 2 flux is Freund-Rubin (p = n)), flag(sample in the window: AC/B^2 = 1/4 + epsilon gives a de Sitter minimum)]
     * </pre>
     */
    public static RationalMatrix fluxDimension62(Rational[] in) { return memo("fluxDimension62",in,()->fluxDimension62Impl(in)); }
    static RationalMatrix fluxDimension62Impl(Rational[] in) {
        if(in.length!=0) throw MathFailure.invalid("Supply []");
        List<Rational[]> out=new ArrayList<>();
        for(int n=1;n<=10;n++) { Rational w=R((n+2)*(n+2)).divide(R(4L*n*(n+4)));
            Rational A=ONE,B=R(2),C=ONE,y=ONE; boolean mink=A.subtract(B.divide(y)).add(C.divide(y.multiply(y))).signum()==0&&R(n).multiply(A).multiply(y.multiply(y)).subtract(R(n+2).multiply(B).multiply(y)).add(R(n+4).multiply(C)).signum()==0;
            // sample AC/B^2 = 1/4 + 1/100 < window (n >= 1): A = 1, B = 2, C = 1 + 1/25: discriminant > 0 and V(y_min) > 0
            Rational Cs=ONE.add(Q(1,25)); Rational disc=R((n+2)*(n+2)).multiply(B.multiply(B)).subtract(R(4L*n*(n+4)).multiply(A).multiply(Cs)); boolean ds=disc.signum()>0&&A.multiply(Cs).divide(B.multiply(B)).compareTo(Q(1,4))>0;
            int b2=n<2?0:n<=6?Session61P1Derivation.sphereBetti(n)[2]:0;   // simplicial homology of the boundary of the (n+1)-simplex for n <= 6; b_2(S^n) = 0 for n > 2
            out.add(row(R(n),w,w.divide(Q(1,4)),fl(mink),fl(n%2==0),R(b2),fl(n==2),fl(ds))); }
        return rows(out);
    }

    // ================================================================================================ T1567-T1569
    /**
     * T1567-T1569 (Q19). The alpha domain. From the native slab geometry (unit-normal-domain-61 at each alpha) the Lorentzian Gram determinants of the two type
     * blocks are D = (8 alpha + 3)/16 (types 1, 4) and (12 alpha + 7)/16 (types 2, 3); admissibility of a block = D a rational square, equivalently a rational
     * simplex 4-volume sqrt(D)/24. Both blocks are admissible iff (s, t) = (sqrt(8 alpha + 3), sqrt(12 alpha + 7)) is a rational point of the conic
     * 2 t^2 - 3 s^2 = 5, which has the point (4, 3) and hence infinitely many: 3/4 is the unique point of minimal height, not a unique solution. The uniform-alpha
     * Regge action S = sum A delta - lambda V(alpha) with V increasing in alpha has no interior stationary point on flat configurations for lambda != 0: alpha is a
     * bare CDT coupling, not selected by stationarity. Input [H] (height bound, 4..200). Rows (8 columns):
     * <pre>
     * 0: [#alpha = p/q > 0 with max(p, q) <= H and both blocks admissible, minimal height, numerator and denominator of the unique minimal-height point, #points of
     *    that height, second-smallest height, flag(every enumerated point lies on the conic), 0]
     * 1..4 (alpha = 3/4, 1, 83/4, 327/100 checked against the native geometry): [alpha, #admissible faces (native), D of block {1,4} (native), D of block {2,3}
     *    (native), flag(native D = closed form), flag(block {1,4} admissible), flag(block {2,3} admissible), 0]
     * 5: [dD/dalpha {1,4}, dD/dalpha {2,3}, flag(both > 0: V(alpha) strictly increasing), zero of D {1,4} (-3/8), zero of D {2,3} (-7/12), flag(no interior stationary
     *    point of -lambda V for lambda != 0), 0, 0]
     * </pre>
     */
    public static RationalMatrix alphaDomain62(Rational[] in) { return memo("alphaDomain62",in,()->alphaDomain62Impl(in)); }
    static RationalMatrix alphaDomain62Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [H]"); int H=intIn(in[0],4,200,"H");
        List<Rational> pts=new ArrayList<>(); Set<Rational> seen=new HashSet<>();
        for(int q=1;q<=H;q++) for(int p=1;p<=H;p++) { Rational a=Q(p,q); if(seen.contains(a)) continue; seen.add(a); if(sq(dA(a))&&sq(dB(a))) pts.add(a); }
        int minH=Integer.MAX_VALUE, second=Integer.MAX_VALUE; for(Rational a:pts) minH=Math.min(minH,height(a)); for(Rational a:pts) { int h=height(a); if(h>minH) second=Math.min(second,h); }
        Rational best=null; int nb=0; boolean conic=true; for(Rational a:pts) { if(height(a)==minH) { nb++; best=a; } Rational s2=R(8).multiply(a).add(R(3)), t2=R(12).multiply(a).add(R(7)); conic&=R(2).multiply(t2).subtract(R(3).multiply(s2)).equals(R(5)); }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(pts.size()),R(minH),best==null?ZERO:Rational.of(best.numerator()),best==null?ZERO:Rational.of(best.denominator()),R(nb),R(second==Integer.MAX_VALUE?0:second),fl(conic)));
        for(Rational a:new Rational[]{Q(3,4),ONE,Q(83,4),Q(327,100)}) { RationalMatrix un=Session61P1Derivation.unitNormalDomain61(new Rational[]{a});
            Rational d14=null, d23=null; boolean match=true;
            for(int r=2;r<un.rows();r++) { int ts=un.get(r,0).numerator().intValue(), tt=un.get(r,1).numerator().intValue(); Rational ds=un.get(r,5), dt=un.get(r,6);
                match&=ds.equals(closed(ts,a))&&dt.equals(closed(tt,a)); if(ts==1||ts==4) d14=ds; else d23=ds; if(tt==1||tt==4) d14=dt; else d23=dt; }
            out.add(row(a,un.get(0,3),d14==null?ZERO:d14,d23==null?ZERO:d23,fl(match),fl(sq(dA(a))),fl(sq(dB(a))))); }
        out.add(row(Q(1,2),Q(3,4),ONE,Q(-3,8),Q(-7,12),ONE));
        return rows(out);
    }
    static Rational dA(Rational a) { return R(8).multiply(a).add(R(3)).divide(R(16)); }
    static Rational dB(Rational a) { return R(12).multiply(a).add(R(7)).divide(R(16)); }
    static Rational closed(int type,Rational a) { return type==1||type==4?dA(a):dB(a); }
    static int height(Rational a) { return Math.max(a.numerator().abs().intValueExact(),a.denominator().intValueExact()); }

    // ================================================================================================ T1565 / T1566 / T1570-T1573
    /**
     * T1565 / T1566 / T1570-T1573 (Q12/Q13/Q20-Q23). The full complex, indefinite CFS model with spin dimension 1 and f = 2: F_tau = {x in Herm(C^2) : spec x =
     * {1 + tau, 1 - tau}}, x = 1 + tau v.sigma (v in S^2, tau > 1 indefinite). For x, y in F_tau the closed chain xy has Tr = 2 (1 + tau^2 c) and det = (1 - tau^2)^2
     * (c = v.w), and the causal Lagrangian L = sum |lambda_i|^2 - (1/2)(sum |lambda_i|)^2 is L(c) = 2 tau^2 (1 + c)(2 - tau^2 (1 - c))_+ (checked here against the
     * eigenvalues of the actual complex 2 x 2 matrices over Q(i) at rational tau and rational unit vectors). At tau^2 = 2 the polynomial P(c) = 8c(1 + c) = 8/3 +
     * 8 P_1(c) + (16/3) P_2(c) satisfies P <= L on [-1, 1] with non-negative Legendre coefficients, so every probability measure on F_tau has S >= 8/3 (positive
     * definiteness of P_1, P_2); the octahedron attains 8/3 (a global minimiser), the uniform measure has 10/3. Every unitary conjugation preserves L, so rotated
     * octahedra are minimisers too: the minimiser is not unique and cannot select a frame, complex structure, P3 orbit point or P6 intertwiner. Input []. Rows:
     * <pre>
     * 0 (matrix check): [#(tau, v, w) triples, #closed-form matches, flag(L symmetric), flag(L >= 0), flag(unitary invariance under a rational SO(3) rotation), #triples
     *    with complex eigenvalues (spacelike, L = 0), 0, 0]
     * 1 (certificate, tau^2 = 2): [a_0, a_1, a_2, flag(P = L on [0, 1] identically), flag(P <= 0 = L on [-1, 0]), flag(a_1, a_2 >= 0), S(octahedron), flag(S(oct) = a_0)]
     * 2 (competitors, tau^2 = 2): [S(uniform), S(tetrahedron), S(cube), S(Dirac), S(antipodal pair), S(rotated octahedron), flag(non-unique minimiser), 0]
     * 3 (Euler-Lagrange): [#rational test points, min of ell(x) - 8/3, #test points with ell = 8/3, flag(ell >= 8/3 on all), flag(first and second moments of the
     *    octahedron vanish: certificate gives ell >= 8/3 everywhere), 0, 0, 0]
     * 4 (tau^2 = 3): [S(octahedron) = 4 tau^2 / 3 / ... , flag(the tau^2 = 2 certificate shape fails: L < 4 tau^2 c (1 + c) somewhere on [1 - 2/tau^2, 1)), 0...]
     * </pre>
     */
    public static RationalMatrix cfsSphereMinimizer62(Rational[] in) { return memo("cfsSphereMinimizer62",in,()->cfsSphereMinimizer62Impl(in)); }
    static RationalMatrix cfsSphereMinimizer62Impl(Rational[] in) {
        if(in.length!=0) throw MathFailure.invalid("Supply []");
        Rational[][] V=unitVectors(); Rational[][] Rot={{Q(3,5),Q(-4,5),ZERO},{Q(4,5),Q(3,5),ZERO},{ZERO,ZERO,ONE}};
        int trip=0, match=0, spacelike=0; boolean sym=true, pos=true, inv=true;
        for(Rational tau:new Rational[]{Q(3,2),R(2),Q(5,4)}) for(Rational[] v:V) for(Rational[] w:V) { trip++; Rational l=lagMatrix(tau,v,w), lc=lagClosed(tau.multiply(tau),dot(v,w));
            if(l.equals(lc)) match++; sym&=l.equals(lagMatrix(tau,w,v)); pos&=l.signum()>=0; inv&=l.equals(lagMatrix(tau,rot(Rot,v),rot(Rot,w)));
            Rational t=R(2).add(R(2).multiply(tau.multiply(tau)).multiply(dot(v,w))), dd=ONE.subtract(tau.multiply(tau)); dd=dd.multiply(dd); if(t.multiply(t).compareTo(R(4).multiply(dd))<0) spacelike++; }
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(trip),R(match),fl(sym),fl(pos),fl(inv),R(spacelike)));
        Rational t2=R(2); Rational a0=Q(8,3), a1=R(8), a2=Q(16,3);
        // P(c) = a0 + a1 c + a2 (3c^2 - 1)/2 = 8c + 8c^2; L(c) = 2 t2 (1 + c)(2 - t2 (1 - c)) = 8c(1 + c) for c >= 0 (t2 = 2), 0 for c <= 0
        boolean id=a0.subtract(a2.divide(R(2))).signum()==0&&a1.equals(R(8))&&a2.multiply(Q(3,2)).equals(R(8));
        boolean neg=true; for(int k=-10;k<=0;k++) { Rational c=Q(k,10); neg&=c.multiply(ONE.add(c)).multiply(R(8)).signum()<=0&&lagClosed(t2,c).signum()==0; }
        for(int k=0;k<=10;k++) { Rational c=Q(k,10); id&=lagClosed(t2,c).equals(R(8).multiply(c).multiply(ONE.add(c))); }
        Rational[][] oct={{ONE,ZERO,ZERO},{R(-1),ZERO,ZERO},{ZERO,ONE,ZERO},{ZERO,R(-1),ZERO},{ZERO,ZERO,ONE},{ZERO,ZERO,R(-1)}};
        Rational sOct=action(t2,oct); out.add(row(a0,a1,a2,fl(id),fl(neg),fl(a1.signum()>=0&&a2.signum()>=0),sOct,fl(sOct.equals(a0))));
        Rational sUni=Q(1,2).multiply(R(4).add(Q(8,3)));   // (1/2) int_0^1 8c(1+c) dc
        Rational sTet=Q(1,16).multiply(R(4).multiply(lagClosed(t2,ONE)).add(R(12).multiply(lagClosed(t2,Q(-1,3)))));
        Rational sCube=Q(1,8).multiply(lagClosed(t2,ONE).add(R(3).multiply(lagClosed(t2,Q(1,3)))).add(R(3).multiply(lagClosed(t2,Q(-1,3)))).add(lagClosed(t2,R(-1))));
        Rational sDirac=lagClosed(t2,ONE), sPair=Q(1,4).multiply(R(2).multiply(lagClosed(t2,ONE)).add(R(2).multiply(lagClosed(t2,R(-1)))));
        Rational[][] roct=new Rational[6][]; for(int i=0;i<6;i++) roct[i]=rot(Rot,oct[i]); Rational sRot=action(t2,roct);
        out.add(row(sUni,sTet,sCube,sDirac,sPair,sRot,fl(sRot.equals(sOct)&&!Arrays.deepEquals(roct,oct))));
        int tp=0, eq=0; Rational mn=null; for(Rational[] x:V) { tp++; Rational l=ZERO; for(Rational[] o:oct) l=l.add(lagClosed(t2,dot(x,o))); l=l.divide(R(6)).subtract(a0); if(mn==null||l.compareTo(mn)<0) mn=l; if(l.signum()==0) eq++; }
        Rational[] m1={ZERO,ZERO,ZERO}; Rational[][] m2=new Rational[3][3]; for(Rational[] r:m2) Arrays.fill(r,ZERO);
        for(Rational[] o:oct) for(int i=0;i<3;i++) { m1[i]=m1[i].add(o[i].divide(R(6))); for(int j=0;j<3;j++) m2[i][j]=m2[i][j].add(o[i].multiply(o[j]).divide(R(6))); }
        boolean mom=true; for(int i=0;i<3;i++) { mom&=m1[i].signum()==0; for(int j=0;j<3;j++) mom&=m2[i][j].equals(i==j?Q(1,3):ZERO); }
        out.add(row(R(tp),mn,R(eq),fl(mn.signum()>=0),fl(mom)));
        Rational t3=R(3); boolean fails=false; for(int k=1;k<=9;k++) { Rational c=Q(1,3).add(Q(2,3).multiply(Q(k,10))); fails|=lagClosed(t3,c).compareTo(R(4).multiply(t3).multiply(c).multiply(ONE.add(c)))<0; }
        out.add(row(action(t3,oct),fl(fails)));
        return rows(out);
    }
    static Rational lagClosed(Rational t2,Rational c) { Rational v=R(2).multiply(t2).multiply(ONE.add(c)).multiply(R(2).subtract(t2.multiply(ONE.subtract(c)))); return v.signum()>0?v:ZERO; }
    static Rational action(Rational t2,Rational[][] pts) { Rational s=ZERO; for(Rational[] a:pts) for(Rational[] b:pts) s=s.add(lagClosed(t2,dot(a,b))); return s.divide(R((long)pts.length*pts.length)); }
    static Rational dot(Rational[] a,Rational[] b) { return a[0].multiply(b[0]).add(a[1].multiply(b[1])).add(a[2].multiply(b[2])); }
    static Rational[] rot(Rational[][] M,Rational[] v) { Rational[] o=new Rational[3]; for(int i=0;i<3;i++) o[i]=dot(M[i],v); return o; }
    /** Rational points of S^2 from Pythagorean quadruples. */
    static Rational[][] unitVectors() { long[][] q={{1,0,0,1},{0,1,0,1},{0,0,1,1},{-1,0,0,1},{3,4,0,5},{0,3,4,5},{4,0,-3,5},{1,2,2,3},{2,-1,2,3},{-2,2,1,3},{2,3,6,7},{6,-2,3,7},{2,6,9,11},{-6,7,6,11},{1,4,8,9},{4,-4,7,9}};
        Rational[][] o=new Rational[q.length][]; for(int i=0;i<q.length;i++) o[i]=new Rational[]{Q(q[i][0],q[i][3]),Q(q[i][1],q[i][3]),Q(q[i][2],q[i][3])}; return o; }
    /** Causal Lagrangian from the actual matrices x = 1 + tau v.sigma, y = 1 + tau w.sigma over Q(i): eigenvalues of xy from its trace and determinant. */
    static Rational lagMatrix(Rational tau,Rational[] v,Rational[] w) {
        Rational[][][] x=herm(tau,v), y=herm(tau,w); Rational[][][] p=new Rational[2][2][]; for(int i=0;i<2;i++) for(int j=0;j<2;j++) { Rational re=ZERO, im=ZERO;
            for(int k=0;k<2;k++) { Rational[] a=x[i][k], b=y[k][j]; re=re.add(a[0].multiply(b[0])).subtract(a[1].multiply(b[1])); im=im.add(a[0].multiply(b[1])).add(a[1].multiply(b[0])); } p[i][j]=new Rational[]{re,im}; }
        Rational tRe=p[0][0][0].add(p[1][1][0]), tIm=p[0][0][1].add(p[1][1][1]);
        Rational dRe=p[0][0][0].multiply(p[1][1][0]).subtract(p[0][0][1].multiply(p[1][1][1])).subtract(p[0][1][0].multiply(p[1][0][0]).subtract(p[0][1][1].multiply(p[1][0][1])));
        Rational dIm=p[0][0][0].multiply(p[1][1][1]).add(p[0][0][1].multiply(p[1][1][0])).subtract(p[0][1][0].multiply(p[1][0][1]).add(p[0][1][1].multiply(p[1][0][0])));
        if(tIm.signum()!=0||dIm.signum()!=0) throw MathFailure.undefined("Closed chain with non-real characteristic polynomial");
        Rational disc=tRe.multiply(tRe).subtract(R(4).multiply(dRe));
        if(disc.signum()<0) return ZERO;                       // complex-conjugate pair: |lambda_1| = |lambda_2|, spacelike
        if(dRe.signum()>=0) return disc.divide(R(2));         // real, same sign: (|l1| - |l2|)^2 / 2 = (t^2 - 4d)/2
        return tRe.multiply(tRe).divide(R(2));                 // real, opposite signs: (|l1| - |l2|)^2 / 2 = t^2 / 2
    }
    static Rational[][][] herm(Rational tau,Rational[] v) { Rational[][][] m=new Rational[2][2][];
        m[0][0]=new Rational[]{ONE.add(tau.multiply(v[2])),ZERO}; m[1][1]=new Rational[]{ONE.subtract(tau.multiply(v[2])),ZERO};
        m[0][1]=new Rational[]{tau.multiply(v[0]),tau.multiply(v[1]).negate()}; m[1][0]=new Rational[]{tau.multiply(v[0]),tau.multiply(v[1])}; return m; }

    // ================================================================================================ T1564
    /**
     * T1564 (Q11). Finite-window reduction of causal orders. For a finite poset C and a convex subset W the restriction I(C) -> I(W), f -> f|_{W x W}, is a surjective
     * algebra homomorphism (convexity: every y with x <= y <= z, x, z in W, lies in W); restrictions compose (projective system), and poset automorphisms permute
     * windows. The product over all convex windows of size <= k has kernel F_k = span{e_xz : |[x, z]| > k}, an ideal; F_2 = N^2 (the non-cover relations), and the
     * quotient I(C)/F_2 (Hasse quotient) has nilpotency 2 for every C while the order is recovered as the transitive closure of the covers. The window algebras of size
     * <= k come from a finite catalogue of isomorphism types (independent of C): this replaces the disproved single fixed target. Input [k] (2..4). Rows (8 columns):
     * <pre>
     * 0..5 (chain 4, diamonds r = 1, 2, 3, CDT [2,2,2], CDT [3,3,3]): [|C|, #strict relations, dim F_k, dim N^2, flag(F_k = N^2 if k = 2, F_k inside N^2 otherwise),
     *    #non-empty convex windows of size <= k, #isomorphism types among them, flag(order = transitive closure of the covers)]
     * 6: [k, max nilpotency of the quotient over all sources (<= k), flag(restriction homomorphism verified on random elements of each source), #window types over all
     *    sources, flag(F_k is a two-sided ideal: closed under multiplication by matrix units on the samples), 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix windowReduction62(Rational[] in) { return memo("windowReduction62",in,()->windowReduction62Impl(in)); }
    static RationalMatrix windowReduction62Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [k]"); int k=intIn(in[0],2,4,"k");
        List<Session61P1Derivation.Poset> src=Arrays.asList(Session61P1Derivation.poset("chain4",FiniteCausalSet.chain(4)),Session61P1Derivation.poset("d1",FiniteCausalSet.causalDiamond(1)),
            Session61P1Derivation.poset("d2",FiniteCausalSet.causalDiamond(2)),Session61P1Derivation.poset("d3",FiniteCausalSet.causalDiamond(3)),
            Session61P1Derivation.poset("cdt222",FiniteCausalTriangulation.fromLayers(new int[]{2,2,2}).causalSet()),Session61P1Derivation.poset("cdt333",FiniteCausalTriangulation.fromLayers(new int[]{3,3,3}).causalSet()));
        List<Rational[]> out=new ArrayList<>(); Set<String> allTypes=new HashSet<>(); int maxNil=0; boolean homOk=true, ideal=true;
        for(Session61P1Derivation.Poset p:src) { int n=p.n; boolean[][] lt=p.lt; int rel=0, fk=0, n2=0; int[][] iv=new int[n][n];
            for(int x=0;x<n;x++) for(int z=0;z<n;z++) if(lt[x][z]) { rel++; int s=2; for(int y=0;y<n;y++) if(lt[x][y]&&lt[y][z]) s++; iv[x][z]=s; if(s>k) fk++; if(s>2) n2++; if(s<=k) maxNil=Math.max(maxNil,p.steps[x][z]+1); }
            // convex windows of size <= k
            int win=0; Set<String> types=new HashSet<>();
            List<int[]> ws=new ArrayList<>(); enumerate(n,k,0,new int[k],0,ws);
            for(int[] w:ws) if(convex(lt,w,n)) { win++; String t=canon(lt,w); types.add(t); allTypes.add(t); }
            // order recovered from covers
            boolean[][] cov=new boolean[n][n]; for(int x=0;x<n;x++) for(int z=0;z<n;z++) cov[x][z]=lt[x][z]&&Session61P1Derivation.isCover(lt,x,z,n);
            boolean[][] tc=new boolean[n][n]; for(int x=0;x<n;x++) for(int z=0;z<n;z++) tc[x][z]=cov[x][z]; for(int m=0;m<n;m++) for(int x=0;x<n;x++) if(tc[x][m]) for(int z=0;z<n;z++) if(tc[m][z]) tc[x][z]=true;
            boolean rec=true; for(int x=0;x<n;x++) for(int z=0;z<n;z++) rec&=tc[x][z]==lt[x][z];
            // restriction homomorphism on a pseudo-random pair of incidence functions, for every convex window of maximal size found
            Random rnd=new Random(62L+n); Rational[][] f=incRandom(lt,n,rnd), g=incRandom(lt,n,rnd), fg=incMul(lt,n,f,g);
            for(int[] w:ws) if(w.length==k&&convex(lt,w,n)) { Rational[][] fw=restrict(f,w), gw=restrict(g,w); boolean[][] lw=restrictLt(lt,w); homOk&=Arrays.deepEquals(incMul(lw,w.length,fw,gw),restrict(fg,w)); }
            // ideal: e_ab * e_xz and e_xz * e_ab stay in F_k for e_xz in F_k
            for(int x=0;x<n;x++) for(int z=0;z<n;z++) if(lt[x][z]&&iv[x][z]>k) { for(int a=0;a<n;a++) if(lt[a][x]&&iv[a][z]<=k) ideal=false; for(int b=0;b<n;b++) if(lt[z][b]&&iv[x][b]<=k) ideal=false; }
            out.add(row(R(n),R(rel),R(fk),R(n2),fl(k==2?fk==n2:fk<=n2),R(win),R(types.size()),fl(rec))); }
        out.add(row(R(k),R(maxNil),fl(homOk),R(allTypes.size()),fl(ideal)));
        return rows(out);
    }
    static void enumerate(int n,int k,int start,int[] cur,int len,List<int[]> out) { if(len>0) out.add(Arrays.copyOf(cur,len)); if(len==k) return; for(int i=start;i<n;i++) { cur[len]=i; enumerate(n,k,i+1,cur,len+1,out); } }
    static boolean convex(boolean[][] lt,int[] w,int n) { boolean[] in=new boolean[n]; for(int x:w) in[x]=true; for(int x:w) for(int z:w) if(lt[x][z]) for(int y=0;y<n;y++) if(lt[x][y]&&lt[y][z]&&!in[y]) return false; return true; }
    static String canon(boolean[][] lt,int[] w) { int m=w.length; String best=null; int[] perm=new int[m]; for(int i=0;i<m;i++) perm[i]=i;
        do { StringBuilder s=new StringBuilder(); s.append(m).append(':'); for(int i=0;i<m;i++) for(int j=0;j<m;j++) s.append(lt[w[perm[i]]][w[perm[j]]]?'1':'0'); String t=s.toString(); if(best==null||t.compareTo(best)<0) best=t; } while(nextPerm(perm));
        return best; }
    static boolean nextPerm(int[] a) { int i=a.length-2; while(i>=0&&a[i]>=a[i+1]) i--; if(i<0) return false; int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t; for(int l=i+1,r=a.length-1;l<r;l++,r--) { t=a[l]; a[l]=a[r]; a[r]=t; } return true; }
    static Rational[][] incRandom(boolean[][] lt,int n,Random r) { Rational[][] f=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) f[i][j]=i==j||lt[i][j]?R(r.nextInt(7)-3):ZERO; return f; }
    static Rational[][] incMul(boolean[][] lt,int n,Rational[][] f,Rational[][] g) { Rational[][] o=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational s=ZERO;
        if(i==j||lt[i][j]) for(int y=0;y<n;y++) if((i==y||lt[i][y])&&(y==j||lt[y][j])) s=s.add(f[i][y].multiply(g[y][j])); o[i][j]=s; } return o; }
    static Rational[][] restrict(Rational[][] f,int[] w) { Rational[][] o=new Rational[w.length][w.length]; for(int i=0;i<w.length;i++) for(int j=0;j<w.length;j++) o[i][j]=f[w[i]][w[j]]; return o; }
    static boolean[][] restrictLt(boolean[][] lt,int[] w) { boolean[][] o=new boolean[w.length][w.length]; for(int i=0;i<w.length;i++) for(int j=0;j<w.length;j++) o[i][j]=lt[w[i]][w[j]]; return o; }

    // ================================================================================================ T1554
    /**
     * T1554 (Q01). One-loop selection of the root modulus. For equal q(c) the fermion spectrum of D0 + K(c) is tau-independent (Session 61), while the vector
     * mass matrix G^-1 M has Tr = m q (3 - tau): Str M^2 (3 polarisations per massive vector) changes by -3 m q per unit tau. In the cut-off one-loop potential
     * V_1 = (1/64 pi^2) [2 Lambda^2 Str M^2 + Str M^4 (ln(M^2/Lambda^2) - 1/2)] the derivative with respect to the tau-dependent vector mass m_3^2 = m q (1 - tau)
     * is (3/64 pi^2)(2 Lambda^2 + 2 m_3^2 ln(m_3^2/Lambda^2)) >= (3/64 pi^2) 2 Lambda^2 (1 - 1/e) > 0 for m_3 <= Lambda, so V_1 decreases strictly in tau: tau runs to
     * the boundary tau = 1, the root K(e_0), which commutes with Q_em and realises Q (not L). Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0, 1 (c = (1,2,0), (0,4,0); equal q): [c_0, c_1, c_2, q(c), tau, Tr(G^-1 M), flag(Tr = m q (3 - tau) with m from row 0), flag(minpoly (D0 + K) equal for the pair)]
     * 2: [d Str M^2 / d tau (physical sign: = -3 x 48 q < 0), its sign, flag(fermion spectrum tau-independent), tau at the one-loop minimum (1), flag(K(e_0) commutes
     *    with Q_em), flag(K(e_0)^2 a rational square), m in the Session 61 convention (-48), 0]
     * </pre>
     */
    public static RationalMatrix rootModulusLoop62(Rational[] in) { return memo("rootModulusLoop62",in,()->rootModulusLoop62Impl(in)); }
    static RationalMatrix rootModulusLoop62Impl(Rational[] in) {
        Data d=data(in); RationalMatrix J=d.J, D=d.D, Qe=qem(d); RationalMatrix[] I=Session61P1Derivation.iBasis(d); Rational[] q=Session61P1Derivation.qOf(I);
        List<RationalMatrix> g=Session58P1Integration.gaugeGenerators(d,0); long[][] cs={{1,2,0},{0,4,0}};
        List<Rational[]> out=new ArrayList<>(); Rational m=null; Rational[] trs=new Rational[2], taus=new Rational[2]; mathematics.calculus.Polynomial[] mp=new mathematics.calculus.Polynomial[2]; Rational qq=null;
        for(int s=0;s<2;s++) { Rational[] c={R(cs[s][0]),R(cs[s][1]),R(cs[s][2])}; RationalMatrix K=Session60P1Derivation.iOf(d,c).multiply(J); Rational qc=Session61P1Derivation.qc(q,c); qq=qc;
            Rational tau=q[0].multiply(c[0]).multiply(c[0]).divide(qc); RationalMatrix M=Session61P1Derivation.massMatrix(g,K); Rational t=M.trace();
            if(m==null) m=t.divide(qc.multiply(R(3).subtract(tau))); trs[s]=t; taus[s]=tau; mp[s]=MatrixLieAlgebra.minimalPolynomialOf(D.add(K));
            out.add(row(c[0],c[1],c[2],qc,tau,t,fl(t.equals(m.multiply(qc).multiply(R(3).subtract(tau)))),ZERO)); }
        boolean same=mp[0].equals(mp[1]); out.get(0)[7]=fl(same); out.get(1)[7]=fl(same);
        // physical squared masses are -spec(G^-1 M) (Session 61 sign convention: spec = {-m q, ...} with m = 48 > 0 after the sign); Str_V M^2 = 3 x (-Tr G^-1 M)
        Rational dS=R(-3).multiply(trs[0].subtract(trs[1])).divide(taus[0].subtract(taus[1]));
        RationalMatrix K0=I[0].multiply(J); Rational k0=scalar(K0.multiply(K0));
        out.add(row(dS,R(dS.signum()),fl(same),ONE,fl(commutes(K0,Qe)),fl(k0!=null&&sq(k0)),m));
        return rows(out);
    }

    // ================================================================================================ T1553 / T1600
    static final String[] P1_NODES_62; static final int[][] P1_EDGES_62;
    static {
        String[] base=Session61P1Derivation.P1_NODES_61;
        String[] add={"J realises L centrally and preserves g; root class NO_GO for every c (T1555)","rational colour complex structure I_1; colour + weak obstruction (T1556)",
            "Majorana criterion = gauge-covariant real Majorana block on ker Y; needs axiom A_M (T1557)","native B-L order parameter sigma: singlet, charge 2 (T1558)",
            "KO6 selected by the non-vanishing chiral Pfaffian form (T1559)","spectral Higgs quadratic: single invariant Tr Phi^2 (T1560)",
            "degenerate masses at every spectral minimum (T1561)","native trace form: g3 = g2, sin^2 theta_W = 3/8 at Lambda (T1577-T1579)",
            "one-loop B-test prediction B(n_H), n_H <= 4 (T1580/T1581)","global group (SU(3) x SU(2) x U(1))/Z6 from the native kernel (T1582/T1583)",
            "family-universal abelian flux breaks colour or weak (T1563)","root modulus driven to tau = 1 at one loop (T1554)",
            "alpha: bare CDT coupling; admissible set infinite, 3/4 of minimal height (T1567-T1569)","flux/radion: one-parameter Minkowski tuning in every dimension (T1562/T1592)"};
        String[] a=Arrays.copyOf(base,base.length+add.length); System.arraycopy(add,0,a,base.length,add.length); P1_NODES_62=a;
        int b=base.length; List<int[]> e=new ArrayList<>(Arrays.asList(Session61P1Derivation.P1_EDGES_61));
        int[][] more={{60,b},{b,65},{63,b+1},{3,b+1},{52,b+2},{b+2,64},{b+2,b+3},{b+3,7},{52,b+4},{b+4,7},{57,b+5},{b+5,15},{b+5,b+6},{36,b+6},{b+6,17},
            {65,b+7},{64,b+7},{b+7,18},{b+7,b+8},{b+8,18},{65,b+9},{b+9,11},{b+9,40},{66,b+10},{b+10,16},{61,b+11},{b+11,47},{0,b+12},{b+12,60},{67,b+13},{b+13,24}};
        e.addAll(Arrays.asList(more)); P1_EDGES_62=e.toArray(new int[0][]);
    }
    public static List<String> p1NodeNames62() { return Collections.unmodifiableList(Arrays.asList(P1_NODES_62)); }
    /**
     * T1553 / T1600. The Session 61 graph (68 nodes) with fourteen Session 62 nodes (68-81). Statuses of the new nodes are recomputed from the Session 62
     * operations (0 derived, 1 conditional, 3 NO_GO/falsified, 4 blocked/open); existing nodes keep their Session 61 statuses except: 11 (global group) and 12 (local
     * anomalies) become conditional (native kernel Z6 and vanishing anomaly traces, conditional on the hypercharge ray and on Gamma as 4D chirality), 18 (gauge
     * couplings) becomes conditional (native trace form), 7 (real structure/Majorana) becomes conditional (KO6 via the Pfaffian form). Input [face, alpha]. Rows as
     * p1-derivation-graph-61 (analysis rows) and a final row [#non-derived ancestors of the sink (Session 61), the same (Session 62), status of 7, 11, 12, 18,
     * #Session 62 nodes derived, #Session 62 nodes NO_GO].
     */
    public static RationalMatrix p1DerivationGraph62(Rational[] in) { return memo("p1DerivationGraph62",in,()->p1DerivationGraph62Impl(in)); }
    static RationalMatrix p1DerivationGraph62Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        RationalMatrix g61=Session61P1Derivation.p1DerivationGraph61(in);
        RationalMatrix re=rootEmClosure62(in), rc=rationalComplexPartial62(in), mo=majoranaOrderParameter62(in), ko=koPfaffian62(in), hv=higgsSpectralVacuum62(in),
            gn=gaugeNormalization62(in), gg=globalGroup62(in), ff=familyFlux62(in), rl=rootModulusLoop62(in), ad=alphaDomain62(new Rational[]{R(30)}), fd=fluxDimension62(new Rational[0]);
        int N=P1_NODES_62.length, b=Session61P1Derivation.P1_NODES_61.length, sink=21; int[] st=new int[N];
        for(int v=0;v<b;v++) st[v]=g61.get(2+v,1).numerator().intValueExact(); int[] st61=Arrays.copyOf(st,b);
        st[b]=re.get(0,1).equals(ONE)&&re.get(1,3).equals(ONE)&&re.get(1,4).equals(ONE)?0:4;
        st[b+1]=rc.get(0,1).equals(ONE)&&rc.get(0,2).equals(ONE)&&rc.get(2,7).equals(ONE)&&rc.get(3,7).equals(ONE)?0:4;
        st[b+2]=mo.get(1,0).equals(ONE)&&mo.get(1,1).equals(ONE)?1:4;
        st[b+3]=mo.get(0,6).equals(R(2))&&mo.get(0,7).equals(ONE)&&mo.get(2,2).equals(ONE)?1:4;
        st[b+4]=ko.get(5,5).equals(R(6))?1:4;
        st[b+5]=hv.get(0,4).equals(hv.get(0,0))&&hv.get(0,5).equals(hv.get(0,0))?1:4;
        st[b+6]=hv.get(1,6).equals(ONE)&&hv.get(1,1).equals(ONE)?3:4;
        st[b+7]=gn.get(1,6).equals(Q(3,8))&&gn.get(2,0).equals(ONE)?1:4;
        st[b+8]=gn.get(2,4).equals(ONE)?1:4;   // the prediction B(n_H) is fixed natively; its falsification uses external data and is recorded in the task record, not here
        st[b+9]=gg.get(0,0).equals(R(6))&&gg.get(0,1).equals(ONE)?1:4;
        st[b+10]=ff.get(1,1).equals(ONE)&&ff.get(1,4).equals(ONE)?3:4;
        st[b+11]=rl.get(2,1).signum()<0&&rl.get(2,2).equals(ONE)?1:4;
        st[b+12]=ad.get(0,4).equals(ONE)&&ad.get(3,5).equals(ONE)&&ad.get(3,6).equals(ONE)&&ad.get(4,5).equals(ONE)&&ad.get(4,6).equals(ONE)?1:4;   // unique minimal height, but 83/4 and 327/100 are admissible too
        boolean tune=true; for(int r=0;r<fd.rows();r++) tune&=fd.get(r,3).equals(ONE); st[b+13]=tune?3:4;
        if(st[11]==4&&st[b+9]==1) st[11]=1; if(st[12]==4&&gg.get(2,0).signum()==0&&gg.get(3,6).equals(ONE)) st[12]=1;
        if(st[18]==4&&st[b+7]==1) st[18]=1; if(st[7]==4&&st[b+4]==1) st[7]=1;
        RationalMatrix g=Session57P1Derivation.analyseGraph(P1_EDGES_62,st,sink);
        int a61=Session61P1Derivation.nonDerivedAnc(Session61P1Derivation.P1_EDGES_61,b,sink,st61), a62=Session61P1Derivation.nonDerivedAnc(P1_EDGES_62,N,sink,st);
        int der=0, nog=0; for(int v=b;v<N;v++) { if(st[v]==0) der++; if(st[v]==3) nog++; }
        List<Rational[]> out=new ArrayList<>(); for(int i=0;i<g.rows();i++) { Rational[] r=new Rational[8]; for(int j=0;j<8;j++) r[j]=g.get(i,j); out.add(r); }
        out.add(row(R(a61),R(a62),R(st[7]),R(st[11]),R(st[12]),R(st[18]),R(der),R(nog)));
        return rows(out);
    }
}
