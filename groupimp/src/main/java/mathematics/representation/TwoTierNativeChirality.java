package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 46 (T1044-T1046, T1057; original Tasks 11-14, 30, 31, 34; path P4 = CDT-Two-Tier). Native chirality of the actual 128-dimensional
 * Two-Tier algebra TT = T x|_alpha Z2 ({@link SparseAlgebra#twoTier()}).
 *
 * <p>Theorem (computed exactly). The commutant of all left multiplications Comm(L_TT) is 16-dimensional with 4-dimensional centre
 * Z = span{1, z, k1, k2}; the symmetric part of Z is span{1, z} with z^2 = 1, tr z = 0, so z is the unique (up to sign) central symmetric
 * involution, and z = +-R_u (right multiplication by the tier generator u: (a + b u) u = b + a u, the tier swap). Hence TT carries a canonical
 * Z2-grading Gamma_c = R_u commuting with every left multiplication, with no polarisation choice (contrast: Dixon/P3 require a point of S^2,
 * P6's S^2 x S^2 family is the non-central component). e+- = (1 +- z)/2 are central idempotents of rank 64.</p>
 *
 * <p>Gauge compatibility. The non-derivation colour lift C(D) = D (+) alpha D alpha (which commutes with L_u) does NOT commute with Gamma_c;
 * the tier-diagonal lift D (+) D does, and also commutes with J = L_i and L_H. The weak W = L_H e+ lies in the left envelope (e+ is central in
 * Comm(L_TT), hence in Env_L(TT) by the double commutant) and acts only on the e+ sector: a native chiral weak action.</p>
 */
public final class TwoTierNativeChirality {
    private TwoTierNativeChirality() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }

    /**
     * Certificate for colour direction u (1..7). Rows (8 columns):
     * 0 (T1044): [dim Comm(L_TT), dim centre, dim symmetric part of the centre, flag(a central symmetric traceless involution z exists), flag(z = +-R_u),
     *     rank e+, flag(Comm(L_TT) = span of right multiplications by the right nucleus of TT: (Env_L, R_N) is a faithful order-zero pair with mutual
     *     commutants on this side), flag(tier involution anticommutes with z)];
     * 1 (T1045): [flag(C(D) commutes with z), flag(D (+) D commutes with z, J, L_H), dim {colour combinations whose D (+) D lift is a TT derivation},
     *     flag(W = L_H e+ satisfies su(2) relations and commutes with D (+) D, J, z), real ranks e+ x singlet, e+ x triplet, e- x singlet, e- x triplet];
     * 2 (T1046, classifier on (D (+) D, W, z, J, e+)): [dim g, dim abelian (skew centre), dim Inv_3, flag(D in Inv_3), flag(colour^3 vanishes),
     *     rank of linear anomaly conditions, #chiral doublets, flag(Witten parity even)];
     * 3 (T1046 block charges y = (qA, qB, l, uA, uB, e) on the six central blocks e+- x {triplet A, triplet B, singlet}, A/B split by J L_{e_u}):
     *     [real ranks of the six blocks are recorded in row 4; here: rank of linear conditions, dim kernel, flag(cubic vanishes identically on the
     *     Majorana slice e = 0: no ray selected), dim of the Majorana anomaly-free slice, flag(every Majorana solution is lepton-neutral l = 0),
     *     flag(e- triplet blocks have K-multiplicity > 1: u_R and d_R share one central charge), colour^3 anomaly value, flag(vanishes)];
     * 4: [real ranks of the six blocks qA, qB, l, uA, uB, e, flag(blocks lie in the centre of Comm(D (+) D, W, z, J) as J-charges), dim of that centre].
     */
    public static RationalMatrix certificate(int u) {
        if(u<1||u>7) throw MathFailure.invalid("Colour direction u in 1..7");
        TwoTierGaugeLattice.TT t=TwoTierGaugeLattice.tt(u); SparseAlgebra tt=t.tt; int n=128;
        List<Op> lg=TwoTierGaugeLattice.leftGenerators(tt); List<Op> comm=SparseOperatorAlgebra.commutant(lg,n);
        for(int a=0;a<n;a++) { Op la=Op.of(tt.leftMatrix(Echelon.unit(n,a))); for(Op c:comm) if(!c.commutesWith(la)) throw MathFailure.undefined("Generator commutant is larger than Comm(L_TT)"); }
        List<Op> cen=SparseOperatorAlgebra.centre(comm,false);
        List<Op> sym=new ArrayList<>(); for(Op c:cen) sym.add(c.add(c.transpose())); int symDim=SparseOperatorAlgebra.spanDimension(sym);
        Op z=null; for(Op c:cen) if(c.trace().signum()==0&&c.equals(c.transpose())&&c.multiply(c).equals(Op.identity(n))) z=c;
        if(z==null) { // search span{1, s} for a symmetric traceless involution
            for(Op s:sym) { if(s.isZero()) continue; Rational tr=s.trace(); Op s0=s.subtract(Op.identity(n).scale(tr.divide(Rational.of(n)))); Op s2=s0.multiply(s0); Rational q=s2.get(0,0); if(q.signum()>0&&s2.equals(Op.identity(n).scale(q))) { Rational r=sqrt(q); if(r!=null) { z=s0.scale(Rational.ONE.divide(r)); break; } } } }
        if(z==null) throw MathFailure.undefined("No central symmetric involution");
        Op ru=Op.of(tt.rightMatrix(Echelon.unit(n,64))); boolean zr=z.equals(ru)||z.equals(ru.scale(Rational.of(-1)));
        Op id=Op.identity(n),ep=id.add(z).scale(Rational.of(1,2)),em=id.subtract(z).scale(Rational.of(1,2));
        List<Op> rnOps=new ArrayList<>();
        for(Rational[] v:nucleusBasis(tt)) rnOps.add(Op.of(tt.rightMatrix(v)));
        boolean commIsRN=SparseOperatorAlgebra.spanDimension(rnOps)==comm.size(); { List<Op> all=new ArrayList<>(comm); all.addAll(rnOps); commIsRN&=SparseOperatorAlgebra.spanDimension(all)==comm.size(); }
        Op tier=TwoTierGaugeLattice.blockDiag(Op.identity(64),Op.identity(64).scale(Rational.of(-1)));
        Rational[] r0={Rational.of(comm.size()),Rational.of(cen.size()),Rational.of(symDim),Rational.ONE,fl(zr),Rational.of(SparseOperatorAlgebra.rank(ep)),fl(commIsRN),fl(tier.multiply(z).add(z.multiply(tier)).isZero())};
        boolean cdz=true; for(Op c:t.lift) cdz&=c.commutesWith(z);
        List<Op> dd=new ArrayList<>(); for(Op x:t.cd.colour) dd.add(TwoTierGaugeLattice.blockDiag(x,x));
        boolean ddz=true; for(Op c:dd) { ddz&=c.commutesWith(z)&&c.commutesWith(t.j); for(Op l:t.lh) ddz&=c.commutesWith(l); }
        int ddDer=TwoTierGaugeLattice.derivationSubspace(tt,dd);
        List<Op> w=new ArrayList<>(); for(Op l:t.lh) w.add(l.multiply(ep));
        boolean wOk=w.get(0).bracket(w.get(1)).equals(w.get(2).scale(Rational.of(2)))&&w.get(1).bracket(w.get(2)).equals(w.get(0).scale(Rational.of(2)))&&w.get(2).bracket(w.get(0)).equals(w.get(1).scale(Rational.of(2)));
        for(Op x:w) { wOk&=x.commutesWith(z)&&x.commutesWith(t.j); for(Op c:dd) wOk&=x.commutesWith(c); }
        Op pT=TwoTierGaugeLattice.blockDiag(t.cd.pTrip,t.cd.pTrip),pS=id.subtract(pT);
        Rational[] r1={fl(cdz),fl(ddz),Rational.of(ddDer),fl(wOk),Rational.of(SparseOperatorAlgebra.rank(ep.multiply(pS))),Rational.of(SparseOperatorAlgebra.rank(ep.multiply(pT))),Rational.of(SparseOperatorAlgebra.rank(em.multiply(pS))),Rational.of(SparseOperatorAlgebra.rank(em.multiply(pT)))};
        RationalMatrix an=NonAbelianAnomaly.certificate(dd,w,z,t.j,ep);
        Rational[] r2={an.get(0,0),an.get(0,3),an.get(0,5),an.get(0,6),an.get(1,0),an.get(1,4),an.get(1,6),an.get(1,7)};
        // block charges
        Op iCol=Op.of(tt.leftMatrix(Echelon.unit(n,2*u))); Op split=t.j.multiply(iCol); // commutes with colour (D kills e_u) and J; squares to 1 on triplets
        Op pA=pT.multiply(id.add(split).scale(Rational.of(1,2))),pB=pT.multiply(id.subtract(split).scale(Rational.of(1,2)));
        Op[] blocks={ep.multiply(pA),ep.multiply(pB),ep.multiply(pS),em.multiply(pA),em.multiply(pB),em.multiply(pS)};
        int[] rk=new int[6]; for(int b=0;b<6;b++) rk[b]=SparseOperatorAlgebra.rank(blocks[b]);
        int[] cd={3,3,1,3,3,1},wd={2,2,2,1,1,1},ch={1,1,1,-1,-1,-1},sgn={1,-1,0,1,-1,0};
        Rational[] d=new Rational[6]; for(int b=0;b<6;b++) d[b]=Rational.of(rk[b],2);
        Rational[] a33=new Rational[6],a22=new Rational[6],gr=new Rational[6],cub=new Rational[6]; Rational c3=Rational.ZERO;
        for(int b=0;b<6;b++) { Rational s=Rational.of(ch[b]); a33[b]=cd[b]==3?s.multiply(d[b]).divide(Rational.of(6)):Rational.ZERO; a22[b]=wd[b]==2?s.multiply(d[b]).divide(Rational.of(4)):Rational.ZERO; gr[b]=s.multiply(d[b]); cub[b]=s.multiply(d[b]); if(cd[b]==3) c3=c3.add(s.multiply(d[b]).multiply(Rational.of(sgn[b])).divide(Rational.of(3))); }
        SparseRationalSystem lin=new SparseRationalSystem(6); lin.add(a33.clone()); lin.add(a22.clone()); lin.add(gr.clone());
        SparseRationalSystem maj=new SparseRationalSystem(6); maj.add(a33.clone()); maj.add(a22.clone()); maj.add(gr.clone()); Rational[] e=Echelon.zeros(6); e[5]=Rational.ONE; maj.add(e);
        List<RationalVector> mk=maj.nullspace(); boolean cubic0=true,lepton0=true;
        Rational[][] tests={{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.ONE},{Rational.ONE,Rational.ONE},{Rational.of(2),Rational.of(-3)},{Rational.of(1,3),Rational.of(5)}};
        for(Rational[] tc:tests) { Rational[] y=Echelon.zeros(6); for(int k=0;k<mk.size()&&k<2;k++) for(int b=0;b<6;b++) y[b]=y[b].add(tc[k].multiply(mk.get(k).get(b))); Rational c=Rational.ZERO; for(int b=0;b<6;b++) c=c.add(cub[b].multiply(y[b].pow(3))); cubic0&=c.signum()==0; lepton0&=y[2].signum()==0; }
        boolean shared=rk[3]/(2*3)>1; // complex dim / 3 = number of triplet copies sharing the block's single central charge
        Rational[] r3={Rational.of(lin.rank()),Rational.of(lin.nullity()),fl(cubic0),Rational.of(mk.size()),fl(lepton0),fl(shared),c3,fl(c3.signum()==0)};
        List<Op> gens=new ArrayList<>(dd); gens.addAll(w); gens.add(z); gens.add(t.j); List<Op> cc=SparseOperatorAlgebra.commutant(gens,n); List<Op> ccen=SparseOperatorAlgebra.centre(cc,false);
        boolean inC=true; for(Op b:blocks) inC&=DixonModuleCategory.inSpan(ccen,t.j.multiply(b));
        Rational[] r4={Rational.of(rk[0]),Rational.of(rk[1]),Rational.of(rk[2]),Rational.of(rk[3]),Rational.of(rk[4]),Rational.of(rk[5]),fl(inC),Rational.of(ccen.size())};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3,r4});
    }
    static List<Rational[]> nucleusBasis(SparseAlgebra a) { List<Rational[]> out=new ArrayList<>(); for(Object o:a.nucleus(SparseAlgebra.Nucleus.RIGHT)) out.add((Rational[])o); return out; }
    static Rational sqrt(Rational q) { java.math.BigInteger a=q.numerator(),b=q.denominator(),sa=a.sqrt(),sb=b.sqrt(); return sa.multiply(sa).equals(a)&&sb.multiply(sb).equals(b)?new Rational(sa,sb):null; }
}
