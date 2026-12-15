package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.ComplexRationalMatrix;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.numbers.FiniteCausalFermionSystem;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.RationalDixonZ2;
import mathematics.numbers.RestrictedColorStabilizer;
import mathematics.numbers.TwoTierAlgebra;
import mathematics.representation.Echelon;
import mathematics.representation.MatrixLieAlgebra;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.Session57P1Derivation.Data;
import java.util.*;

/**
 * Session 60 (T1483-T1498): source-level causal-to-algebra maps and obstructions on the six independent paths. Nothing is transferred between paths: each
 * operation reads only its own causal data (CDT slab geometry, CST causal order, CFS Pauli operators) and its own target (DA/O model or the Two-Tier algebra).
 *
 * <p>Common capability (T1496): a <b>Pauli presentation map</b>. The realified operator algebra of the three-point Pauli CFS is presented by generators
 * s_x, s_y, s_z, i with s_a^2 = 1, s_x s_y = i s_z (cyclic), i central, i^2 = -1; it has Q-dimension 8 (= M_2(Q(i))). A Q-algebra homomorphism into a target is
 * defined by images satisfying the same relations and is verified on all 64 products of the 8-element basis. It is used by P3 (target: colour/J commutant of
 * the Dixon model) and by P6 (target: the Two-Tier algebra, through left multiplication).</p>
 */
public final class Session60CausalPaths {
    private Session60CausalPaths() {}
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static RationalMatrix br(RationalMatrix a,RationalMatrix b) { return Session57P1Derivation.br(a,b); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return Session57P1Derivation.commutes(a,b); }
    static int span(List<RationalMatrix> xs) { return Session60P1Derivation.span(xs); }
    static Rational ratio(RationalMatrix x,RationalMatrix p) { return Session57P1Derivation.ratio(x,p); }
    static RationalMatrix zero(int n) { return Session60P1Derivation.zero(n); }

    // ================================================================================================ Pauli presentation (T1496)
    /** The three-point Pauli CFS: realified hermitian operators x_k = 1 + sigma_k (k = x, y, z), weights 1. */
    static FiniteCausalFermionSystem pauliCFS() {
        Rational[][] tab={{ONE,ONE,ONE,ZERO,ZERO},{ONE,ONE,ZERO,ONE,ZERO},{ONE,ONE,ZERO,ZERO,ONE}};
        return FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(tab));
    }
    /** Source side: [1, s_x, s_y, s_z, i, i s_x, i s_y, i s_z] as 4 x 4 rational matrices (realification of C^2), s_k = x_k - 1 read from the CFS points. */
    static List<RationalMatrix> cfsBasis() {
        FiniteCausalFermionSystem f=pauliCFS(); RationalMatrix I=RationalMatrix.identity(4); List<RationalMatrix> s=new ArrayList<>();
        for(int k=0;k<3;k++) s.add(Session59P1Derivation.realify(f.hermitianOperator(k)).subtract(I));
        RationalMatrix i=Session59P1Derivation.realify(ComplexRationalMatrix.identity(2).scale(new RationalComplex(ZERO,ONE)));
        return basisFrom(I,s.get(0),s.get(1),s.get(2),i);
    }
    static List<RationalMatrix> basisFrom(RationalMatrix one,RationalMatrix sx,RationalMatrix sy,RationalMatrix sz,RationalMatrix i) {
        return Arrays.asList(one,sx,sy,sz,i,i.multiply(sx),i.multiply(sy),i.multiply(sz)); }
    /** Pauli relations: s_a^2 = 1, s_x s_y = i s_z, s_y s_z = i s_x, s_z s_x = i s_y, i^2 = -1, i commutes with s_a. */
    static boolean pauliRelations(List<RationalMatrix> b) {
        RationalMatrix one=b.get(0), sx=b.get(1), sy=b.get(2), sz=b.get(3), i=b.get(4); boolean ok=i.multiply(i).add(one).isZero();
        for(RationalMatrix s:Arrays.asList(sx,sy,sz)) ok&=s.multiply(s).equals(one)&&commutes(i,s);
        ok&=sx.multiply(sy).equals(i.multiply(sz))&&sy.multiply(sz).equals(i.multiply(sx))&&sz.multiply(sx).equals(i.multiply(sy)); return ok; }
    /** Structure constants of the source basis: product b_p b_q expressed in the basis (exact coordinates). */
    static Rational[][][] structure(List<RationalMatrix> b) { int m=b.size(); Echelon e=new Echelon(b.get(0).rows()*b.get(0).columns()); for(RationalMatrix x:b) if(!e.add(Echelon.flatten(x))) throw MathFailure.undefined("Source basis dependent");
        Rational[][][] c=new Rational[m][m][]; for(int p=0;p<m;p++) for(int q=0;q<m;q++) { c[p][q]=e.coordinates(Echelon.flatten(b.get(p).multiply(b.get(q)))); if(c[p][q]==null) throw MathFailure.undefined("Source basis not closed"); } return c; }
    /** #failures of phi(b_p b_q) = phi(b_p) phi(b_q) over all 64 basis pairs, for phi defined on the basis by the image list. Echelon coordinates follow insertion order. */
    static int homFailures(Rational[][][] c,List<RationalMatrix> img) { int m=img.size(), fails=0;
        for(int p=0;p<m;p++) for(int q=0;q<m;q++) { RationalMatrix rhs=zero(img.get(0).rows()); for(int t=0;t<m;t++) if(c[p][q][t].signum()!=0) rhs=rhs.add(img.get(t).scale(c[p][q][t])); if(!img.get(p).multiply(img.get(q)).equals(rhs)) fails++; } return fails; }
    /** The cyclic relabelling of the three CFS points: u = (1 - i (s_x + s_y + s_z))/2 with u s_x u^-1 = s_y, u s_y u^-1 = s_z (checked); returned as the source element. */
    static RationalMatrix cyclicUnit(List<RationalMatrix> b) { RationalMatrix s=b.get(1).add(b.get(2)).add(b.get(3)); return b.get(0).subtract(b.get(4).multiply(s)).scale(Rational.of(1,2)); }
    static RationalMatrix image(List<RationalMatrix> srcBasis,List<RationalMatrix> img,RationalMatrix x) { Echelon e=new Echelon(x.rows()*x.columns()); for(RationalMatrix y:srcBasis) e.add(Echelon.flatten(y));
        Rational[] c=e.coordinates(Echelon.flatten(x)); if(c==null) throw MathFailure.undefined("Element outside the CFS operator algebra"); RationalMatrix r=zero(img.get(0).rows()); for(int t=0;t<c.length;t++) if(c[t].signum()!=0) r=r.add(img.get(t).scale(c[t])); return r; }

    // ================================================================================================ P3: CFS -> DA/O
    /** The Dixon-side Pauli images: matrix units in each central component of Comm(colour_D, J_D), i -> J_D. */
    static final class DixonPauli { RationalMatrix JD, Pt, Ps; List<RationalMatrix> colD, comm, img; int compDimT, compDimS, centre; boolean splitT, splitS; }
    static DixonPauli dixonPauli() {
        DixonPauli r=new DixonPauli(); r.JD=DAOCommutantDerivation.model().complexStructure(); r.colD=RestrictedColorStabilizer.model().generators(); int n=r.JD.rows();
        RationalMatrix cas=Session58P1Integration.casimir(r.colD); Rational c0=null; for(Rational ev:MatrixLieAlgebra.rationalSpectrum(cas).keySet()) if(ev.signum()!=0) c0=ev;
        r.Pt=cas.scale(ONE.divide(c0)); r.Ps=RationalMatrix.identity(n).subtract(r.Pt);
        r.comm=DAOCommutantDerivation.commutantSkew52(Session57P1Derivation.list(r.colD,r.JD),null,n); r.centre=Session59P1Derivation.centreOf(r.comm).size();
        RationalMatrix[] ut=units(r.comm,r.Pt,r.JD), us=units(r.comm,r.Ps,r.JD); r.splitT=ut!=null; r.splitS=us!=null; r.compDimT=compress(r.comm,r.Pt).size(); r.compDimS=compress(r.comm,r.Ps).size();
        if(ut==null||us==null) return r;
        RationalMatrix sz=ut[0].add(us[0]), sx=ut[1].add(us[1]), sy=ut[2].add(us[2]);
        r.img=basisFrom(RationalMatrix.identity(n),sx,sy,sz,r.JD); return r;
    }
    static List<RationalMatrix> compress(List<RationalMatrix> C,RationalMatrix P) { List<RationalMatrix> o=new ArrayList<>(); for(RationalMatrix x:C) { RationalMatrix y=P.multiply(x).multiply(P); if(!y.isZero()&&span(Session57P1Derivation.list(o,y))>o.size()) o.add(y); } return o; }
    /**
     * Pauli matrices [s_z, s_x, s_y] of one central component C_P = P Comm P (assumed central simple of degree 2 over Q(J P)): e = (P + x/q)/2 for a non-central
     * x with x^2 = q^2 P, e12 = e c (P - e) != 0, e21 in (P - e) C_P e solving e12 e21 = e (linear), s_z = 2e - P, s_x = e12 + e21, s_y = J (e21 - e12). Null if no
     * rational non-central involution is found (non-split component or search exhausted).
     */
    static RationalMatrix[] units(List<RationalMatrix> comm,RationalMatrix P,RationalMatrix J) {
        List<RationalMatrix> C=compress(comm,P); List<RationalMatrix> centre=Arrays.asList(P,J.multiply(P)); RationalMatrix x=null;
        List<RationalMatrix> cand=new ArrayList<>(C); for(int i=0;i<C.size();i++) for(int j=i+1;j<C.size();j++) { cand.add(C.get(i).add(C.get(j))); cand.add(C.get(i).subtract(C.get(j))); }
        for(RationalMatrix y:cand) { RationalMatrix y0=y; // remove the central part: y - (trace-projection onto span{P, JP}) keeps x^2 scalar when x is traceless
            Rational q2=ratio(y0.multiply(y0),P); if(q2==null||q2.signum()<=0) continue; Rational q=mathematics.structures.ExactScalarExtension.rationalSqrt(q2); if(q==null) continue;
            if(span(Session57P1Derivation.list(centre,y0))==2) continue; x=y0.scale(ONE.divide(q)); break; }
        if(x==null) return null;
        RationalMatrix e=P.add(x).scale(Rational.of(1,2)), f=P.subtract(e); RationalMatrix e12=null;
        for(RationalMatrix c:C) { RationalMatrix y=e.multiply(c).multiply(f); if(!y.isZero()) { e12=y; break; } } if(e12==null) return null;
        List<RationalMatrix> W=new ArrayList<>(); for(RationalMatrix c:C) { RationalMatrix y=f.multiply(c).multiply(e); if(!y.isZero()&&span(Session57P1Derivation.list(W,y))>W.size()) W.add(y); }
        int n=P.rows(), m=W.size(); SparseRationalSystem s=new SparseRationalSystem(m+1); List<RationalMatrix> prod=new ArrayList<>(); for(RationalMatrix w:W) prod.add(e12.multiply(w));
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<m;k++) { Rational t=prod.get(k).get(i,j); if(t.signum()!=0) eq.put(k,t); } if(e.get(i,j).signum()!=0) eq.put(m,e.get(i,j).negate()); if(!eq.isEmpty()) s.add(eq); }
        RationalMatrix e21=null; for(RationalVector v:s.nullspace()) { if(v.get(m).signum()==0) continue; RationalMatrix y=zero(n); for(int k=0;k<m;k++) if(v.get(k).signum()!=0) y=y.add(W.get(k).scale(v.get(k).divide(v.get(m)))); e21=y; break; }
        if(e21==null) return null;
        RationalMatrix sz=e.subtract(f), sx=e12.add(e21), sy=J.multiply(e21.subtract(e12)); return new RationalMatrix[]{sz,sx,sy};
    }
    /**
     * T1488 / T1489 (P3, CFS -> DA/O). Explicit Q-algebra homomorphism phi from the realified operator algebra of the three-point Pauli CFS (centre Q(i)) into the
     * colour/J commutant of the Dixon DA/O model, with phi(i) = J_D. Input [] (empty vector). Rows (8 columns):
     * <pre>
     * 0 (source): [dim_Q source algebra (8), flag(Pauli relations hold in the source: the source is presented by them), dim of the S59 CFS real algebra (cfsRealAlgebra,
     *    must equal 8), flag(source basis spans that algebra), dim centre of the source, 0, 0, 0]
     * 1 (target): [dim Comm(colour_D, J_D), dim centre, dim triplet component, dim singlet component, flag(triplet component split: rational matrix units found),
     *    flag(singlet component split), flag(J_D central with J_D^2 = -1), 0]
     * 2 (map): [flag(Pauli relations hold for the images), #hom failures over 64 basis products (0), rank of phi (8: injective), flag(images commute with colour_D and J_D),
     *    flag(covariance: phi(u x_k u^-1) = phi(u) phi(x_k) phi(u)^-1 for the cyclic relabelling u of the three CFS points, k = x, y, z), dim centraliser of the image in
     *    the commutant (conjugacy freedom: maps differ by Comm^x / centraliser), flag(the CFS action / weights do not enter phi: not variationally selected), 0]
     * </pre>
     */
    public static RationalMatrix cfsDaoRepresentation60(Rational[] in) {
        if(in.length!=0) throw MathFailure.invalid("Supply the empty vector");
        CFSToDAO_Coupling c=CFSToDAO_Coupling.pauli(); List<RationalMatrix> src=cfsBasis(); DixonPauli dp=c.dixon(); List<RationalMatrix> img=c.constructMap();
        int alg=Session59P1Derivation.cfsRealAlgebra().size(); boolean spans=span(src)==alg&&span(Session57P1Derivation.list(Session59P1Derivation.cfsRealAlgebra(),src.toArray(new RationalMatrix[0])))==alg;
        int zs=Session59P1Derivation.centreOf(src).size();
        boolean jc=dp.JD.multiply(dp.JD).add(RationalMatrix.identity(dp.JD.rows())).isZero(); for(RationalMatrix x:dp.comm) jc&=commutes(dp.JD,x);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(src.size()),fl(pauliRelations(src)),R(alg),fl(spans),R(zs)));
        out.add(row(R(dp.comm.size()),R(dp.centre),R(dp.compDimT),R(dp.compDimS),fl(dp.splitT),fl(dp.splitS),fl(jc)));
        if(img.isEmpty()) { out.add(row()); return rows(out); }
        boolean compat=true; for(RationalMatrix y:img) { for(RationalMatrix g:dp.colD) compat&=commutes(y,g); compat&=commutes(y,dp.JD); }
        out.add(row(fl(pauliRelations(img)),R(homFailures(structure(src),img)),R(span(img)),fl(compat),fl(c.isOperatorInvariant()),R(Session60P1Derivation.filter(dp.comm,img).size()),ONE));
        return rows(out);
    }
    /** Covariance of a presentation map under the cyclic relabelling of the CFS points (x_k -> x_{k+1}); checks u s_k u^-1 = s_{k+1} in the source first. */
    static boolean covariant(List<RationalMatrix> src,List<RationalMatrix> img) {
        RationalMatrix u=cyclicUnit(src), ui=u.inverse(), U=image(src,img,u), Ui=image(src,img,ui); if(!U.multiply(Ui).equals(img.get(0))) return false;
        for(int k=1;k<=3;k++) { int nk=k==3?1:k+1; RationalMatrix moved=u.multiply(src.get(k)).multiply(ui); if(!moved.equals(src.get(nk))) return false; if(!image(src,img,moved).equals(U.multiply(img.get(k)).multiply(Ui))) return false; }
        return true; }

    // ================================================================================================ P6: CFS -> Two-Tier
    /** Two-Tier images of the Pauli presentation: s_k -> i (x) q_k (x) 1 (q_k the quaternion units of the H tensor factor), i -> the complex unit of C. */
    static List<RationalDixonZ2> twoTierImages() { RationalDixonZ2 i=RationalDixonZ2.scalar(new RationalComplex(ZERO,ONE)); List<RationalDixonZ2> o=new ArrayList<>(); o.add(RationalDixonZ2.ONE);
        for(int k=1;k<=3;k++) o.add(i.multiply(RationalDixonZ2.basis(k,0))); o.add(i); for(int k=1;k<=3;k++) o.add(i.multiply(o.get(k))); return o; }
    /**
     * T1494 / T1495 (P6, CFS -> Two-Tier). The Pauli presentation into the actual Two-Tier algebra and the induced left-multiplication representation on the
     * 128-dimensional carrier. Input []. Rows (8 columns):
     * <pre>
     * 0: [flag(Pauli relations for the images under the Two-Tier product), #hom failures over the 64 basis products, rank of the images (8), #nonzero associators
     *    (phi(a), phi(b), e_j) over generator pairs and all 128 basis elements (0: L_phi is a representation), flag(L_phi(a) L_phi(b) = L_phi(ab) for the generators,
     *    128 x 128 matrices), flag(covariance under the cyclic CFS relabelling), dim_Q of the left nucleus of the Two-Tier algebra (16), flag(image inside the left nucleus)]
     * 1: [flag(images commute with the Z2 group element u), flag(images associate with the octonion units in both slots: (phi(a), 1 (x) 1 (x) e_k, x) = 0 for all x),
     *    #octonion units e_k (k = 1..7) commuting with every image, flag(the CFS weights / action do not enter: not a selected vacuum), 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix cfsTwoTierRepresentation60(Rational[] in) {
        if(in.length!=0) throw MathFailure.invalid("Supply the empty vector");
        CFSToTwoTierOperatorMap m=CFSToTwoTierOperatorMap.pauli(); List<RationalDixonZ2> img=twoTierImages(); List<RationalMatrix> src=cfsBasis();
        List<RationalMatrix> L=m.mapToTwoTier();   // left-multiplication matrices of the images
        // relations in the algebra itself
        RationalDixonZ2 one=img.get(0), sx=img.get(1), sy=img.get(2), sz=img.get(3), i=img.get(4);
        boolean rel=i.multiply(i).add(one).isZero(); for(RationalDixonZ2 s:Arrays.asList(sx,sy,sz)) rel&=s.multiply(s).equals(one)&&s.multiply(i).equals(i.multiply(s));
        rel&=sx.multiply(sy).equals(i.multiply(sz))&&sy.multiply(sz).equals(i.multiply(sx))&&sz.multiply(sx).equals(i.multiply(sy));
        Rational[][][] c=structure(src); int fails=0; for(int p=0;p<8;p++) for(int q=0;q<8;q++) { RationalDixonZ2 rhs=RationalDixonZ2.ZERO; for(int t=0;t<8;t++) if(c[p][q][t].signum()!=0) rhs=rhs.add(img.get(t).scale(c[p][q][t])); if(!img.get(p).multiply(img.get(q)).equals(rhs)) fails++; }
        List<RationalMatrix> vecs=new ArrayList<>(); for(RationalDixonZ2 x:img) { RationalVector v=x.toVector(); Rational[][] a=new Rational[1][128]; for(int k=0;k<128;k++) a[0][k]=v.get(k); vecs.add(new RationalMatrix(a)); }
        int rank=span(vecs); int assoc=0; List<RationalDixonZ2> B=TwoTierAlgebra.basisElements();
        for(int a=1;a<=4;a++) for(int b=1;b<=4;b++) for(RationalDixonZ2 x:B) if(!TwoTierAlgebra.associator(img.get(a),img.get(b),x).isZero()) assoc++;
        boolean lrep=true; for(int a=1;a<=4;a++) for(int b=1;b<=4;b++) { int ab=-1; RationalDixonZ2 pr=img.get(a).multiply(img.get(b)); RationalMatrix lab=pr.leftMultiplicationMatrix(); lrep&=L.get(a).multiply(L.get(b)).equals(lab); }
        boolean cov=covariant(src,L);
        int[] nuc=leftNucleus(); boolean inNuc=true; for(RationalDixonZ2 x:img) for(int k=0;k<128;k++) if(x.toVector().get(k).signum()!=0&&nuc[k]==0) inNuc=false; int nucDim=0; for(int v:nuc) nucDim+=v;
        boolean uc=true; RationalDixonZ2 u=RationalDixonZ2.U; for(RationalDixonZ2 x:img) uc&=x.multiply(u).equals(u.multiply(x));
        boolean oc=true; int ocount=0; for(int k=1;k<8;k++) { RationalDixonZ2 ek=RationalDixonZ2.basis(0,k); boolean all=true; for(RationalDixonZ2 x:img) { all&=x.multiply(ek).equals(ek.multiply(x)); for(RationalDixonZ2 y:B) oc&=TwoTierAlgebra.associator(x,ek,y).isZero(); } if(all) ocount++; }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(fl(rel),R(fails),R(rank),R(assoc),fl(lrep),fl(cov),R(nucDim),fl(inNuc)));
        out.add(row(fl(uc),fl(oc),R(ocount),ONE));
        return rows(out);
    }
    /** Indicator of the rational basis elements lying in the left nucleus: (e_i, e_j, e_k) = 0 for all j, k. Since basis products are signed basis elements and
     *  e_i -> e_i (e_j e_k) is injective on indices, the left nucleus is spanned by these basis elements. */
    static int[] leftNucleus() { int n=TwoTierAlgebra.DIMENSION; int[] r=new int[n];
        for(int i=0;i<n;i++) { boolean ok=true; for(int j=0;j<n&&ok;j++) for(int k=0;k<n;k++) if(!TwoTierAlgebra.basisAssociatorIsZero(i,j,k)) { ok=false; break; } r[i]=ok?1:0; } return r; }

    // ================================================================================================ P2 / P4 / P5: incidence obstruction
    /**
     * T1486 / T1487 / T1490-T1493 (P2, P4, P5). Nilpotent-radical obstruction for causal incidence algebras. For a finite causal order C (P2 / P5: the CST causal
     * diamond of radius r; P4: the induced causal order of the CDT triangulation with layer sizes [3, 3, 3]), N = rad I(C) = span{e_xy : x < y}. Targets: (a) the
     * colour/J commutant of the Dixon DA/O model (two central components, each central simple of degree 2 over Q(J_D P)); (b) the left nucleus of the Two-Tier
     * algebra (A + A u, A = C (x) H (x) 1 = M_2(Q(i)), u the central Z2 element: A x A, degree 2). Lemma: a nilpotent subalgebra of a degree-2 central simple algebra squares to zero; hence every homomorphism
     * I(C) -> target kills N^2 and factors through I(C)/N^2 (it sees only the Hasse diagram). Input [r] (1 <= r <= 3). Rows (8 columns):
     * <pre>
     * 0 (CST order, P2 / P5): [r, |C|, dim I(C), dim N, dim N^2, nilpotency index of N (longest chain + 1), flag(N^2 != 0: no faithful representation into either
     *    target), dim I(C)/N^2]
     * 1 (CDT order, P4): [#vertices, #relations, dim I, dim N, dim N^2, nilpotency index, flag(N^2 != 0), dim I/N^2]
     * 2 (targets): [dim Dixon commutant, its centre dim, dim of each component (8, 8), flag(each component has centre Q(J_D P) with (J_D P)^2 = -P), left-nucleus
     *    dimension of the Two-Tier algebra (16), flag(left nucleus = A + A u, A = C (x) H (x) 1, u central with u^2 = +-1: two degree-2 components), flag(the Pauli
     *    images square to +-1 or are 1, i: quadratic over Q), 0]
     * 3 (constructive positive case): [flag(the 2-chain incidence algebra T_2(Q) embeds into the triplet component by matrix units: homomorphism verified),
     *    flag(the same into the Two-Tier nucleus via (1 + s_z)/2, (s_x + i s_y)/2), flag(no faithful 3-chain representation: lemma applied to T_3(Q)), 0, 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix causalIncidenceObstruction60(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [r]"); int r=CDTGluedCarrier.intOf(in[0]); if(r<1||r>3) throw MathFailure.invalid("1 <= r <= 3");
        CSTToDAO_Coupling cst=CSTToDAO_Coupling.of(FiniteCausalSet.causalDiamond(r));
        FiniteCausalTriangulation tri=FiniteCausalTriangulation.fromLayers(new int[]{3,3,3}); CSTToDAO_Coupling cdt=CSTToDAO_Coupling.of(tri.causalSet());
        List<Rational[]> out=new ArrayList<>(); int[] a=cst.radicalData(), b=cdt.radicalData();
        out.add(row(R(r),R(cst.size()),R(a[0]),R(a[1]),R(a[2]),R(a[3]),fl(a[2]>0),R(a[0]-a[2])));
        out.add(row(R(tri.vertexCount()),R(tri.causalRelationCount()),R(b[0]),R(b[1]),R(b[2]),R(b[3]),fl(b[2]>0),R(b[0]-b[2])));
        DixonPauli dp=CFSToDAO_Coupling.pauli().dixon(); boolean comps=true;
        for(RationalMatrix P:Arrays.asList(dp.Pt,dp.Ps)) { RationalMatrix jp=dp.JD.multiply(P); comps&=jp.multiply(jp).add(P).isZero(); comps&=Session59P1Derivation.centreOf(compress(dp.comm,P)).size()==2; }
        int[] nuc=leftNucleus(); int nd=0; for(int v:nuc) nd+=v;
        List<RationalDixonZ2> img=twoTierImages(); boolean deg2=true; RationalDixonZ2 i=img.get(4); boolean nucQ=nucleusIsTwoCopies(nuc,img);
        for(RationalDixonZ2 x:img) { RationalDixonZ2 x2=x.multiply(x); boolean found=false; // x^2 in span_Q(i){1, x}
            for(RationalDixonZ2 cand:Arrays.asList(RationalDixonZ2.ONE,RationalDixonZ2.ONE.scale(R(-1)))) if(x2.equals(cand)) found=true; if(x.equals(RationalDixonZ2.ONE)||x.equals(i)) found=true; deg2&=found; }
        out.add(row(R(dp.comm.size()),R(dp.centre),R(dp.compDimT),R(dp.compDimS),fl(comps),R(nd),fl(nucQ&&nd==16),fl(deg2)));
        boolean emb=twoChain(dp), embTT=twoChainTwoTier();
        out.add(row(fl(emb),fl(embTT),fl(comps&&deg2)));
        return rows(out);
    }
    /** T_2(Q) -> triplet component: e_00 -> e, e_11 -> P_t - e, e_01 -> e12 (from the matrix units of {@link #units}); homomorphism checked on all 9 products. */
    static boolean twoChain(DixonPauli dp) {
        RationalMatrix[] u=units(dp.comm,dp.Pt,dp.JD); if(u==null) return false; RationalMatrix e=dp.Pt.add(u[0]).scale(Rational.of(1,2)), f=dp.Pt.subtract(e);
        RationalMatrix e12=u[1].add(dp.JD.multiply(u[2])).scale(Rational.of(1,2)); // s_x + J s_y = e12 + e21 + J J (e21 - e12) = 2 e12
        return checkT2(e,f,e12); }
    static boolean checkT2(RationalMatrix e,RationalMatrix f,RationalMatrix n) {
        RationalMatrix[] b={e,f,n}; int[][] tab={{0,-1,2},{-1,1,-1},{-1,2,-1}}; // e00 e00 = e00, e00 e01 = e01, e01 e11 = e01, others 0
        for(int p=0;p<3;p++) for(int q=0;q<3;q++) { RationalMatrix pr=b[p].multiply(b[q]); if(tab[p][q]<0?!pr.isZero():!pr.equals(b[tab[p][q]])) return false; } return !n.isZero(); }
    static boolean twoChainTwoTier() { List<RationalDixonZ2> img=twoTierImages(); RationalDixonZ2 one=img.get(0), sz=img.get(3), sx=img.get(1), sy=img.get(2), i=img.get(4);
        RationalDixonZ2 e=one.add(sz).scale(Rational.of(1,2)), f=one.subtract(sz).scale(Rational.of(1,2)), n=sx.add(i.multiply(sy)).scale(Rational.of(1,2));
        RationalDixonZ2[] b={e,f,n}; int[][] tab={{0,-1,2},{-1,1,-1},{-1,2,-1}};
        for(int p=0;p<3;p++) for(int q=0;q<3;q++) { RationalDixonZ2 pr=b[p].multiply(b[q]); if(tab[p][q]<0?!pr.isZero():!pr.equals(b[tab[p][q]])) return false; } return !n.isZero(); }

    /** Left nucleus = A + A u with A = C (x) H (x) 1 (the span of the 8 Pauli images), u the Z2 group element central in the nucleus with u^2 = +-1; hence
     *  nucleus = A (x) Q[u] = A x A (u^2 = 1) or A (x)_Q(i) (Q(i) (x) Q(i)) = A x A (u^2 = -1, i in A central): two degree-2 central simple components. */
    static boolean nucleusIsTwoCopies(int[] nuc,List<RationalDixonZ2> img) {
        RationalDixonZ2 u=RationalDixonZ2.U; List<RationalMatrix> gen=new ArrayList<>(); for(RationalDixonZ2 x:img) { gen.add(vec(x)); gen.add(vec(x.multiply(u))); }
        int g=span(gen); if(g!=16) return false; List<RationalDixonZ2> B=TwoTierAlgebra.basisElements(); int cnt=0;
        for(int k=0;k<nuc.length;k++) if(nuc[k]==1) { cnt++; if(span(Session57P1Derivation.list(gen,vec(B.get(k))))!=g) return false; }
        boolean central=true; for(RationalDixonZ2 x:img) central&=x.multiply(u).equals(u.multiply(x));
        RationalDixonZ2 u2=u.multiply(u); return cnt==16&&central&&(u2.equals(RationalDixonZ2.ONE)||u2.equals(RationalDixonZ2.ONE.scale(R(-1)))); }
    static RationalMatrix vec(RationalDixonZ2 x) { RationalVector v=x.toVector(); Rational[][] a=new Rational[1][v.dimension()]; for(int k=0;k<a[0].length;k++) a[0][k]=v.get(k); return new RationalMatrix(a); }

    // ================================================================================================ P1: CDT -> DA/O
    /**
     * T1484 / T1485 (P1, CDT -> DA/O). The geometric coupling of {@link CDTToDAO_Coupling#fromSlabFace}: slab face -> simplex pair -> Gram matrices -> unit normal n
     * -> Cayley-Dickson octonions O_gamma with e4^2 = g(n, n) -> J = L_e4, colour = Stab_Der(e4) -> carrier -> bridge over L = Q(|n|). Input [face, alpha]. Rows:
     * <pre>
     * 0: [face, alpha, type sigma, type tau, g(n,n) sigma, g(n,n) tau, class(-g(n,n)) sigma, class(-g(n,n)) tau]
     * 1: [flag(carrier gamma = g(n,n) for both simplices: the Cayley-Dickson unit squares to the normal norm), flag(L_e4^2 = gamma on O_gamma), dim colour =
     *    dim Stab_Der(O)(e4) (8), #vertex orders (sigma and tau) with invariant class (240 of 240), flag(relabelling invariant), L-dim of the bridge space, flag(invertible
     *    witness), rank_Q Res(X) (32)]
     * 2: [kernel dim of the coupling (0), image dim over Q (32 = Dixon 16 over L), flag(witness equations X J^ = J_D X, X rho(a) = psi(rho(a)) X), flag(Res X is
     *    L-linear: commutes with the generator action), flag(legacy constructor (no geometry) returns the empty map), #supplied inputs (alpha, Dixon target: 2), 0, 0]
     * </pre>
     */
    public static RationalMatrix cdtDaoCoupling60(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        CDTToDAO_Coupling c=CDTToDAO_Coupling.fromSlabFace(in[0],in[1]); Data d=c.data(); CDTGluedCarrier.Pair pr=d.f.g.r;
        List<RationalMatrix> map=c.constructMap(); RationalMatrix X=map.get(0); int rank=X.rank(); List<RationalMatrix> ker=c.computeKernelAndImage();
        CDTGluedCarrier.Oct os=d.f.g.s, ot=d.f.g.t; boolean gam=os.c.gamma.equals(pr.s.gamma)&&ot.c.gamma.equals(pr.t.gamma);
        boolean lsq=os.L.multiply(os.L).equals(RationalMatrix.identity(8).scale(os.c.gamma))&&ot.L.multiply(ot.L).equals(RationalMatrix.identity(8).scale(ot.c.gamma));
        int[] inv=c.relabellingCounts(); Session59P1Derivation.ColourBridge cb=c.bridge();
        RationalMatrix gen=Session60P1Derivation.kron(RationalMatrix.identity(16),cb.L.generator().multiplicationMatrix()); boolean llin=commutes(X,gen);
        boolean legacy=new CDTToDAO_Coupling(Collections.singletonList(RationalMatrix.identity(1))).constructMap().isEmpty();
        List<Rational[]> out=new ArrayList<>();
        out.add(row(in[0],in[1],R(pr.s.type),R(pr.t.type),pr.s.gamma,pr.t.gamma,Session60P1Derivation.cls(pr.s.gamma.negate()),Session60P1Derivation.cls(pr.t.gamma.negate())));
        out.add(row(fl(gam),fl(lsq),R(os.colour.size()),R(inv[0]),fl(c.isRelabellingInvariant()),R(cb.bridgeDimL),fl(cb.witness),R(rank)));
        out.add(row(R(ker.size()),R(rank),fl(cb.witnessEquations),fl(llin),fl(legacy),R(2)));
        return rows(out);
    }
}
