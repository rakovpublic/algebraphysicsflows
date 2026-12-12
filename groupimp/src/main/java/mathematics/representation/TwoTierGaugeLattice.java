package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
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

    // ===================================================================== Session 45 (T1027: T986, T988, T989, T1006; P6 polarisation data)
    static final class TT { List<Op> lift=new ArrayList<>(),lh=new ArrayList<>(),w=new ArrayList<>(); Op j,gamma,pPlus,pMinus,phi; DixonWeakColourLattice.Data cd; SparseAlgebra tt; }
    static TT tt(int u) { TT t=new TT(); t.cd=DixonWeakColourLattice.data(u); t.tt=SparseAlgebra.twoTier(); Op al=alpha64(); t.phi=blockDiag(Op.identity(64),al);
        for(Op x:t.cd.colour) t.lift.add(blockDiag(x,al.multiply(x).multiply(al)));
        for(int q=1;q<4;q++) t.lh.add(Op.of(t.tt.leftMatrix(Echelon.unit(128,16*q))));
        t.j=Op.of(t.tt.leftMatrix(Echelon.unit(128,1))); Op rq3=Op.of(t.tt.rightMatrix(Echelon.unit(128,48)));
        t.gamma=t.j.multiply(rq3).scale(Rational.of(-1)); Op id=Op.identity(128); t.pPlus=id.add(t.gamma).scale(Rational.of(1,2)); t.pMinus=id.subtract(t.gamma).scale(Rational.of(1,2));
        for(Op l:t.lh) t.w.add(l.multiply(t.pPlus)); return t; }
    /** Left multiplications of TT by the algebra generators i, q1..q3, o1..o7, u (generators of the left envelope used for Comm(L_TT)). */
    static List<Op> leftGenerators(SparseAlgebra tt) { List<Op> g=new ArrayList<>(); int[] b={1,16,32,48,2,4,6,8,10,12,14,64}; for(int x:b) g.add(Op.of(tt.leftMatrix(Echelon.unit(128,x)))); return g; }

    /**
     * T1027 / T988, T989, T1006 (original Tasks 13, 14, 34) on the actual 128-dimensional Two-Tier carrier, colour direction u. Everything is
     * recomputed on TT (the Dixon charge lattice is NOT transferred through Phi = 1 (+) alpha; the transfer is tested). Rows (8 columns):
     * 0 (T988): [dim Comm(C(D), L_H, Gamma, J) (vector weak), dim of its skew centre, dim Comm(C(D), W, Gamma, J) (chiral weak W = L_H P+),
     *     dim of its skew centre m_TT, Dixon m (= 6), flag(Phi-transfer: every Dixon abelian Z gives Z (+) alpha Z alpha in the TT family),
     *     dim of the TT family spanned by Phi-transfers, flag(TT skew centre commutes with the tier involution)];
     * 1 (T989/T1006, re-run classifier on TT): [dim g_TT, dim Inv_3(g_TT), flag(D in Inv_3), flag(colour^3 anomaly vanishes), flag(weak^3 vanishes),
     *     rank of the linear anomaly conditions on the TT abelian family, #chiral doublets on TT, flag(Witten parity even)];
     * 2: [dim K_lin (anomaly-free linear directions), #nonzero polarised cubic coefficients on K_lin, flag(cubic anomaly vanishes on K_lin),
     *     #K_lin basis directions that are chirally asymmetric (Tr P+ (JZ)^2 != Tr P- (JZ)^2), flag(Inv_3 = 1 + 2m + C(m+2,3)), rank of the chiral charge form
     *     Tr(Gamma (JZ)^2) on K_lin, flag(cubic on K_lin = product of three independent linear forms: anomaly-free set = three planes), 0];
     * 3 (P6 / CFS-E polarisation data): [dim Comm(L_TT) (left-envelope commutant, generators verified against all 128 left multiplications),
     *     dim of its symmetric part, dim of the involution tangent space at Gamma {X in Comm(L_TT): X Gamma + Gamma X = 0}, its symmetric part,
     *     dim centre of Comm(L_TT), flag(Gamma in Comm(L_TT)), flag(tier involution in Comm(L_TT)), flag(Comm(L_TT) = Comm(L_T) (+) Comm(L_T) block-diagonally)].
     */
    public static RationalMatrix abelianLatticeCertificate(int u) {
        if(u<1||u>7) throw MathFailure.invalid("Colour direction u in 1..7");
        TT t=tt(u); int n=128;
        List<Op> vec=new ArrayList<>(t.lift); vec.addAll(t.lh); vec.add(t.gamma); vec.add(t.j);
        List<Op> commV=SparseOperatorAlgebra.commutant(vec,n); List<Op> zV=SparseOperatorAlgebra.centre(commV,true);
        List<Op> chi=new ArrayList<>(t.lift); chi.addAll(t.w); chi.add(t.gamma); chi.add(t.j);
        List<Op> commC=SparseOperatorAlgebra.commutant(chi,n); List<Op> zC=SparseOperatorAlgebra.centre(commC,true);
        List<Op> cg=new ArrayList<>(t.cd.colour); cg.addAll(t.cd.w); cg.add(t.cd.gamma); cg.add(t.cd.J);
        List<Op> zD=SparseOperatorAlgebra.centre(SparseOperatorAlgebra.commutant(cg,64),true);
        Op al=alpha64(); List<Op> transfer=new ArrayList<>(); for(Op z:zD) transfer.add(blockDiag(z,al.multiply(z).multiply(al)));
        boolean phiIn=true; for(Op x:transfer) phiIn&=DixonModuleCategory.inSpan(zC,x);
        Op tier=blockDiag(Op.identity(64),Op.identity(64).scale(Rational.of(-1))); boolean tierC=DixonModuleCategory.allCommute(zC,Collections.singletonList(tier));
        RationalMatrix an=NonAbelianAnomaly.certificate(t.lift,t.w,t.gamma,t.j,t.pPlus);
        // Comm(L_TT) from generators, verified on all 128 left multiplications
        List<Op> lg=leftGenerators(t.tt); List<Op> commL=SparseOperatorAlgebra.commutant(lg,n);
        for(int a=0;a<128;a++) { Op la=Op.of(t.tt.leftMatrix(Echelon.unit(128,a))); boolean ok=true; for(Op c:commL) ok&=c.commutesWith(la); if(!ok) { lg.add(la); commL=SparseOperatorAlgebra.commutant(lg,n); } }
        List<Op> symL=NativeFiniteDirac.symmetricPart(commL);
        List<List<Op>> imgs=new ArrayList<>(); List<Op> im=new ArrayList<>(); for(Op x:commL) im.add(x.multiply(t.gamma).add(t.gamma.multiply(x))); imgs.add(im);
        int tan=NativeFiniteDirac.kernelOfImages(commL.size(),imgs).size();
        List<Op> symAnti=new ArrayList<>(); for(Op x:symL) symAnti.add(x.multiply(t.gamma).add(t.gamma.multiply(x))); List<List<Op>> i2=new ArrayList<>(); i2.add(symAnti); int tanSym=symL.isEmpty()?0:NativeFiniteDirac.kernelOfImages(symL.size(),i2).size();
        int cen=SparseOperatorAlgebra.centre(commL,false).size();
        boolean gIn=DixonModuleCategory.inSpan(commL,t.gamma),tierIn=DixonModuleCategory.inSpan(commL,tier);
        List<Op> block=new ArrayList<>(); for(Op c:DixonModuleCategory.data().commL) { block.add(blockDiag(c,new Op(64))); block.add(blockDiag(new Op(64),c)); }
        boolean isBlock=commL.size()==block.size()&&SparseOperatorAlgebra.spanDimension(NativeFiniteDirac.concat(commL,block))==block.size();
        Rational[] r0={Rational.of(commV.size()),Rational.of(zV.size()),Rational.of(commC.size()),Rational.of(zC.size()),Rational.of(zD.size()),fl(phiIn),Rational.of(SparseOperatorAlgebra.spanDimension(transfer)),fl(tierC)};
        Rational[] r1={an.get(0,0),an.get(0,5),an.get(0,6),an.get(1,0),an.get(1,2),an.get(1,4),an.get(1,6),an.get(1,7)};
        NativeFiniteDirac.Anomaly ta=new NativeFiniteDirac.Anomaly(t.lift,t.w,t.gamma,t.j,zC);
        Rational[] r2={an.get(5,0),an.get(5,1),an.get(5,2),an.get(5,3),an.get(0,7),Rational.of(ta.chiralFormRank()),fl(ta.threeLinear),Rational.ZERO};
        Rational[] r3={Rational.of(commL.size()),Rational.of(symL.size()),Rational.of(tan),Rational.of(tanSym),Rational.of(cen),fl(gIn),fl(tierIn),fl(isBlock)};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }

    /**
     * T1027 / T986 (original Task 11): independent re-derivation and structure of the Two-Tier derivation algebra. B = H (x) (O x| C2) (the c = 0
     * part of TT, 64-dimensional) is extracted from the actual TT table and Der(B) is solved from the FULL Leibniz system on all 64^2 basis
     * products (not the 11-generator presentation used by FullTwoTierDerivationAlgebra). Since i is central with i^2 = -1, Der(TT) = Der(B) (x) Q(i)
     * (C-linear extension), so dim Der(TT) = 2 dim Der(B); this is checked by lifting each D to TT and verifying the Leibniz rule there.
     * Rows (8 columns):
     * 0: [dim Der(B) (full Leibniz), 2 dim Der(B), dim Der(TT) of FullTwoTierDerivationAlgebra, flag(equal), flag(every lift D (x) 1 and i D is a
     *     TT derivation (checked on the 12 algebra generators' products with all basis elements)), flag(every D in Der(B) is skew-symmetric: compact
     *     metric-skew real form), dim centre of Der(B), dim [Der(B), Der(B)]];
     * 1: [Killing form on the derived algebra: n+, n-, n0, dim centroid of the derived algebra, #ideals, then the ideal dimensions (up to 3)];
     * 2: [field degrees of those ideals (up to 3), dim of Der(B) commuting with the tier involution, dim anticommuting, #distinct nonzero rational
     *     eigenvalues of the centre generator, dim of derivations annihilating u, flag(centre generator skew-symmetric)].
     */
    public static RationalMatrix derivationStructure() {
        SparseAlgebra tt=SparseAlgebra.twoTier(); int[] bi=new int[64]; int p=0; for(int tier=0;tier<2;tier++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) bi[p++]=64*tier+16*q+2*o;
        Map<Integer,Integer> back=new HashMap<>(); for(int k=0;k<64;k++) back.put(bi[k],k);
        SparseAlgebra b=SparseAlgebra.fromProduct("TT_B",64,(x,y)->{ Rational[] pr=tt.dense(bi[x],bi[y]); Rational[] r=Echelon.zeros(64); for(int k=0;k<128;k++) if(pr[k].signum()!=0) { Integer m=back.get(k); if(m==null) throw MathFailure.undefined("B is not closed"); r[m]=pr[k]; } return r; });
        List<RationalMatrix> der=b.derivations(); int db=der.size();
        int full=mathematics.numbers.FullTwoTierDerivationAlgebra.model().dimension();
        // lift to TT: D acts on the B-coordinate, C-linearly (index c is the fastest coordinate)
        List<Op> lifts=new ArrayList<>(); Op jt=Op.of(tt.leftMatrix(Echelon.unit(128,1)));
        for(RationalMatrix dm:der) { Op l=new Op(128); for(int x=0;x<64;x++) for(int y=0;y<64;y++) if(dm.get(x,y).signum()!=0) { l.put(bi[x],bi[y],dm.get(x,y)); l.put(bi[x]+1,bi[y]+1,dm.get(x,y)); } lifts.add(l); }
        boolean liftOk=true; int[] gens={1,16,32,48,2,4,6,8,10,12,14,64};
        for(Op l:lifts) for(Op x:new Op[]{l,jt.multiply(l)}) for(int g:gens) for(int y=0;y<128;y++) { Rational[] eg=Echelon.unit(128,g),ey=Echelon.unit(128,y);
            Rational[] lhs=DixonModuleCategory.apply(x,tt.multiply(eg,ey)),rhs=SparseAlgebra.add(tt.multiply(DixonModuleCategory.apply(x,eg),ey),tt.multiply(eg,DixonModuleCategory.apply(x,ey))); if(!Arrays.equals(lhs,rhs)) { liftOk=false; break; } }
        boolean skew=true; List<Op> ops=new ArrayList<>(); for(RationalMatrix dm:der) { skew&=dm.transpose().equals(dm.scale(Rational.of(-1))); ops.add(Op.of(dm)); }
        LieStructure ls=LieStructure.of(ops);
        Op tierB=new Op(64); for(int k=0;k<64;k++) tierB.put(k,k,k<32?Rational.ONE:Rational.of(-1));
        int even=centraliserDim(ops,tierB); int odd=0; { Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); for(int k=0;k<ops.size();k++) for(Map.Entry<Integer,Rational> e:ops.get(k).multiply(tierB).add(tierB.multiply(ops.get(k))).flat().entrySet()) eq.computeIfAbsent(e.getKey(),z->new HashMap<>()).put(k,e.getValue()); SparseRationalSystem s=new SparseRationalSystem(ops.size()); for(Map<Integer,Rational> r:eq.values()) s.add(r); odd=s.nullity(); }
        int uIdx=back.get(64); int annU=0; { SparseRationalSystem s=new SparseRationalSystem(ops.size()); for(int row=0;row<64;row++) { Rational[] r=new Rational[ops.size()]; for(int k=0;k<ops.size();k++) r[k]=ops.get(k).get(row,uIdx); s.add(r); } annU=s.nullity(); }
        Rational[] r0={Rational.of(db),Rational.of(2*db),Rational.of(full),fl(2*db==full),fl(liftOk),fl(skew),Rational.of(ls.centre),Rational.of(ls.derived)};
        Rational[] r1=Echelon.zeros(8); r1[0]=Rational.of(ls.killingInertiaDerived[0]); r1[1]=Rational.of(ls.killingInertiaDerived[1]); r1[2]=Rational.of(ls.killingInertiaDerived[2]); r1[3]=Rational.of(ls.centroid); r1[4]=Rational.of(ls.ideals.size()); for(int i=0;i<3&&i<ls.ideals.size();i++) r1[5+i]=Rational.of(ls.ideals.get(i)[0]);
        Rational[] r2=Echelon.zeros(8); for(int i=0;i<3&&i<ls.ideals.size();i++) r2[i]=Rational.of(ls.ideals.get(i)[1]); r2[3]=Rational.of(even); r2[4]=Rational.of(odd); r2[6]=Rational.of(annU);
        // centre generator: rational eigenvalues (nonzero ones signal a split, non-compact torus)
        SparseRationalSystem cz=new SparseRationalSystem(ops.size()); for(int j=0;j<ops.size();j++) for(int k=0;k<ops.size();k++) { Rational[] row=new Rational[ops.size()]; for(int i=0;i<ops.size();i++) row[i]=ls.f[i][j][k]; cz.add(row); }
        int nonzeroEig=0; for(RationalVector z:cz.nullspace()) { Op c=NativeFiniteDirac.combo(ops,z); RationalMatrix cm=c.dense(); for(Rational ev:new HashSet<>(MatrixLieAlgebra.minimalPolynomialOf(cm).rationalRoots())) if(ev.signum()!=0) nonzeroEig++; r2[7]=fl(c.transpose().equals(c.scale(Rational.of(-1)))); }
        r2[5]=Rational.of(nonzeroEig);
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static int tr(Op p) { return p.trace().numerator().intValueExact(); }
    /** dim {sum c_k X_k : [sum c_k X_k, a] = 0}. */
    static int centraliserDim(List<Op> xs,Op a) {
        Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); for(int k=0;k<xs.size();k++) for(Map.Entry<Integer,Rational> e:xs.get(k).bracket(a).flat().entrySet()) eq.computeIfAbsent(e.getKey(),z->new HashMap<>()).put(k,e.getValue());
        SparseRationalSystem s=new SparseRationalSystem(xs.size()); for(Map<Integer,Rational> r:eq.values()) s.add(r); return s.nullity();
    }
}
