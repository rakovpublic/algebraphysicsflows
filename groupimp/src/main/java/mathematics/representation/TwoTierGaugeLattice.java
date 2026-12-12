package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 44 (T986-T989, T995; original Tasks 11-14, 20). Colour / weak / abelian actions on the actual 128-dimensional Two-Tier carrier
 * TT = T x|_alpha Z2 ({@link SparseAlgebra#twoTier()}: (a + b u)(c + d u) = (ac + b alpha(d)) + (ad + b alpha(c)) u, alpha = the grading
 * automorphism of O negating e4..e7; coordinates 16q + 2o + c on the even tier, +64 on the odd tier).
 *
 * <p>Derivation obstruction: a derivation D of O extends to TT with D(u) = 0 exactly when D alpha = alpha D (from D(u x) = D(alpha(x) u)).
 * The certificate solves, on the actual tables, (i) the centraliser g2^alpha of alpha in Der(O), (ii) stab(e_u) and stab(e_u) cap g2^alpha,
 * (iii) the subspace of the colour algebra whose tier lift D (+) alpha D alpha (or D (+) D) is a derivation of TT. Non-derivation colour: the
 * lift C(D) = D (+) alpha D alpha commutes with L_u by construction; the certificate verifies, on TT, its commutation with L_H, J, R_H, L_u,
 * R_u and its intertwining with the Dixon lattice through Phi = 1 (+) alpha.</p>
 */
public final class TwoTierGaugeLattice {
    private TwoTierGaugeLattice() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }

    static Op alpha64() { Op a=new Op(64); for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int c=0;c<2;c++) { int i=16*q+2*o+c; a.put(i,i,o>=4?Rational.of(-1):Rational.ONE); } return a; }
    static Op blockDiag(Op x,Op y) { Op r=new Op(x.n+y.n); for(int i=0;i<x.n;i++) for(Map.Entry<Integer,Rational> e:x.rows.get(i).entrySet()) r.put(i,e.getKey(),e.getValue()); for(int i=0;i<y.n;i++) for(Map.Entry<Integer,Rational> e:y.rows.get(i).entrySet()) r.put(x.n+i,x.n+e.getKey(),e.getValue()); return r; }
    /** Residual of the derivation identity D(xy) - D(x)y - xD(y) over all basis pairs, as a sparse vector. */
    static Map<Integer,Rational> derivationResidual(SparseAlgebra t,Op d) {
        int n=t.dimension(); Map<Integer,Rational> r=new HashMap<>(); Rational[][] dcol=new Rational[n][]; for(int j=0;j<n;j++) { Rational[] c=Echelon.zeros(n); for(int i=0;i<n;i++) c[i]=d.get(i,j); dcol[j]=c; }
        for(int x=0;x<n;x++) for(int y=0;y<n;y++) { Rational[] xy=t.dense(x,y); Rational[] v=DixonModuleCategory.apply(d,xy); v=SparseAlgebra.sub(v,t.multiply(dcol[x],Echelon.unit(n,y))); v=SparseAlgebra.sub(v,t.multiply(Echelon.unit(n,x),dcol[y]));
            for(int k=0;k<n;k++) if(v[k].signum()!=0) r.put((x*n+y)*n+k,v[k]); }
        return r;
    }
    /** Dimension of {c : sum c_k D_k is a derivation of t}. */
    static int derivationSubspace(SparseAlgebra t,List<Op> ds) {
        Map<Integer,Map<Integer,Rational>> eq=new HashMap<>();
        for(int k=0;k<ds.size();k++) for(Map.Entry<Integer,Rational> e:derivationResidual(t,ds.get(k)).entrySet()) eq.computeIfAbsent(e.getKey(),z->new HashMap<>()).put(k,e.getValue());
        SparseRationalSystem s=new SparseRationalSystem(ds.size()); for(Map<Integer,Rational> r:eq.values()) { s.add(r); if(s.rank()==ds.size()) break; } return s.nullity();
    }
    /** Dimension of the Lie closure of a list of operators (exact span closure under brackets). */
    static int lieClosureDimension(List<Op> gens,int cap) {
        List<Op> b=SparseOperatorAlgebra.independent(gens); int n=gens.get(0).n; SparseRationalSystem s=new SparseRationalSystem(n*n); for(Op o:b) s.add(o.flat());
        for(int i=0;i<b.size();i++) for(int j=0;j<i;j++) { Op c=b.get(i).bracket(b.get(j)); Map<Integer,Rational> f=c.flat(); if(!f.isEmpty()&&s.add(f)) { b.add(c); if(b.size()>cap) throw MathFailure.undefined("Lie closure exceeds cap"); } }
        return b.size();
    }

    /**
     * Certificate for colour direction u (1..7). Rows (8 columns):
     * 0: [dim Der(O), dim g2^alpha, dim stab(e_u), dim stab(e_u) cap g2^alpha, flag(stab(e_u) inside g2^alpha), dim {colour combos whose lift
     *     D (+) alpha D alpha is a TT-derivation}, dim {colour combos whose lift D (+) D is a TT-derivation}, u];
     * 1: [dim Lie closure of the lifted colour C(D), flag C commutes with L_H, flag with J = L_i, flag with R_H, flag with L_u, flag with R_u,
     *     flag(Phi = 1 (+) alpha is invertible, commutes with L_H and J and conjugates D (+) D to C(D)), flag(D (+) D commutes with L_u)];
     * 2: [dim Lie closure of L_H on TT, flag(sum_q L_q^2 = -3: pure doublets), dim right nucleus of TT, flag(Gamma = -R_{i q3} commutes with every
     *     left multiplication of TT: polarisation lifts), rank P+ on TT, flag(Gamma commutes with C(D)), flag(L_u anticommutes with nothing:
     *     [L_u, Gamma] = 0), flag(colour lift commutes with the TT grading involution (tier parity))];
     * 3: [content on TT: real ranks of P+ x singlet, P+ x non-singlet, P- x singlet, P- x non-singlet, then the Dixon values doubled check flag,
     *     0, 0, 0].
     */
    public static RationalMatrix certificate(int u) {
        if(u<1||u>7) throw MathFailure.invalid("Colour direction u in 1..7");
        SparseAlgebra o=SparseAlgebra.octonions(); List<RationalMatrix> der=o.derivations();
        Op a8=new Op(8); for(int k=0;k<8;k++) a8.put(k,k,k>=4?Rational.of(-1):Rational.ONE);
        List<Op> derOps=new ArrayList<>(); for(RationalMatrix m:der) derOps.add(Op.of(m));
        int g2a=centraliserDim(derOps,a8);
        DixonWeakColourLattice.Data cd=DixonWeakColourLattice.data(u);
        List<Op> col8=new ArrayList<>(); for(Op x:cd.colour) col8.add(DixonModuleCategory.octonionBlock(x));
        int stabA=centraliserDim(col8,a8); boolean inside=stabA==col8.size();
        SparseAlgebra tt=SparseAlgebra.twoTier(); Op al=alpha64(); Op phi=blockDiag(Op.identity(64),al);
        List<Op> lift=new ArrayList<>(),liftDD=new ArrayList<>(); for(Op x:cd.colour) { lift.add(blockDiag(x,al.multiply(x).multiply(al))); liftDD.add(blockDiag(x,x)); }
        int derLift=derivationSubspace(tt,lift),derDD=derivationSubspace(tt,liftDD);
        List<Op> lh=new ArrayList<>(),rh=new ArrayList<>(); for(int q=1;q<4;q++) { lh.add(Op.of(tt.leftMatrix(Echelon.unit(128,16*q)))); rh.add(Op.of(tt.rightMatrix(Echelon.unit(128,16*q)))); }
        Op j=Op.of(tt.leftMatrix(Echelon.unit(128,1))),lu=Op.of(tt.leftMatrix(Echelon.unit(128,64))),ru=Op.of(tt.rightMatrix(Echelon.unit(128,64)));
        int colDim=lieClosureDimension(lift,80);
        boolean cL=DixonModuleCategory.allCommute(lift,lh),cJ=DixonModuleCategory.allCommute(lift,Collections.singletonList(j)),cR=DixonModuleCategory.allCommute(lift,rh),
                cLu=DixonModuleCategory.allCommute(lift,Collections.singletonList(lu)),cRu=DixonModuleCategory.allCommute(lift,Collections.singletonList(ru)),ddLu=DixonModuleCategory.allCommute(liftDD,Collections.singletonList(lu));
        boolean phiOk=phi.multiply(phi).equals(Op.identity(128))&&DixonModuleCategory.allCommute(Collections.singletonList(phi),lh)&&phi.commutesWith(j);
        for(int k=0;k<lift.size();k++) phiOk&=phi.multiply(liftDD.get(k)).multiply(phi).equals(lift.get(k));
        int lhDim=lieClosureDimension(lh,10); Op cas=new Op(128); for(Op l:lh) cas=cas.add(l.multiply(l)); boolean pure=cas.equals(Op.identity(128).scale(Rational.of(-3)));
        int rn=tt.nucleus(SparseAlgebra.Nucleus.RIGHT).size();
        Op gamma=j.multiply(rh.get(2)).scale(Rational.of(-1)); boolean gl=true; for(int a=0;a<128;a++) gl&=gamma.commutesWith(Op.of(tt.leftMatrix(Echelon.unit(128,a))));
        Op id=Op.identity(128); Op pPlus=id.add(gamma).scale(Rational.of(1,2)),pMinus=id.subtract(gamma).scale(Rational.of(1,2));
        boolean gc=DixonModuleCategory.allCommute(lift,Collections.singletonList(gamma)); boolean guc=gamma.commutesWith(lu);
        Op tier=blockDiag(Op.identity(64),Op.identity(64).scale(Rational.of(-1))); boolean tierOk=DixonModuleCategory.allCommute(lift,Collections.singletonList(tier));
        Op pTrip=blockDiag(cd.pTrip,al.multiply(cd.pTrip).multiply(al)),pSing=id.subtract(pTrip);
        int[] content={tr(pPlus.multiply(pSing)),tr(pPlus.multiply(pTrip)),tr(pMinus.multiply(pSing)),tr(pMinus.multiply(pTrip))};
        boolean doubled=content[0]==16&&content[1]==48&&content[2]==16&&content[3]==48;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(der.size()),Rational.of(g2a),Rational.of(col8.size()),Rational.of(stabA),fl(inside),Rational.of(derLift),Rational.of(derDD),Rational.of(u)},
            {Rational.of(colDim),fl(cL),fl(cJ),fl(cR),fl(cLu),fl(cRu),fl(phiOk),fl(ddLu)},
            {Rational.of(lhDim),fl(pure),Rational.of(rn),fl(gl),Rational.of(tr(pPlus)),fl(gc),fl(guc),fl(tierOk)},
            {Rational.of(content[0]),Rational.of(content[1]),Rational.of(content[2]),Rational.of(content[3]),fl(doubled),Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    static int tr(Op p) { return p.trace().numerator().intValueExact(); }
    /** dim {sum c_k X_k : [sum c_k X_k, a] = 0}. */
    static int centraliserDim(List<Op> xs,Op a) {
        Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); for(int k=0;k<xs.size();k++) for(Map.Entry<Integer,Rational> e:xs.get(k).bracket(a).flat().entrySet()) eq.computeIfAbsent(e.getKey(),z->new HashMap<>()).put(k,e.getValue());
        SparseRationalSystem s=new SparseRationalSystem(xs.size()); for(Map<Integer,Rational> r:eq.values()) s.add(r); return s.nullity();
    }
}
