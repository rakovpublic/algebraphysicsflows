package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 47 (T1075-T1078; path P4 = CDT-Two-Tier; P4 unresolved items of Session 46). Built on the actual 128-dimensional Two-Tier algebra
 * TT = T x|_alpha Z2 ({@link SparseAlgebra#twoTier()}) and the Session 46 native central chirality z = +-R_u ({@link TwoTierNativeChirality}).
 *
 * <ul>
 * <li>T1075 {@link #colourCertificate}: Der(TT) = Der(B) (+) i Der(B) (26) with Der(B) = u(1) (+) four 3-dimensional simple ideals with negative
 *     definite Killing form (su(2)^4). Every simple Lie subalgebra of Der(TT) projects injectively into one sl(2, C) factor (real dim 6), so NO real
 *     form of sl(3) (compact su(3) included) is a Lie subalgebra of Der(TT) -- with or without commuting with z. The colour lifts that do act are
 *     not derivations (D (+) D: derivation only on a 3-dimensional subspace) or do not commute with z (C(D)).</li>
 * <li>T1076 {@link #nonCentralChargeCertificate}: the full commutant K = Comm(D (+) D, W, z, J) and its block multiplicities m_b
 *     (P_b K P_b = M_{m_b}(Q(i)), real dim 2 m_b^2): (2, 2, 4, 4, 4, 8) on (q_A, q_B, l, u_A, u_B, e). With m_b >= 2, the copy-antisymmetric
 *     charges J s (s a traceless symmetric involution of P_b K P_b) are anomaly-free for every block (all linear and cubic traces factor through
 *     tr s = 0), so non-central charges add anomaly-free directions instead of removing them: no unique hypercharge.</li>
 * <li>T1077 {@link #bimoduleCertificate}: the native order-zero pair (Env_L, R_N): R_N = Comm(L_TT) = e+ R_N (+) e- R_N with each summand central
 *     simple of dimension 8 over Q with centre Q(i) (= M_2(Q(i))), z = e+ - e-, the tier involution is an algebra automorphism swapping e+ and e-.</li>
 * <li>T1078 {@link #diracNoGoCertificate}: z lies in the centre of the opposite algebra R_N; hence for a z-odd D the first-order condition
 *     [[D, L_x], z] = 0 forces [D, L_x] = 0 (it both commutes and anticommutes with z), i.e. D in Comm(L_TT) = R_N, where z is central, so D = 0.
 *     The native P4 spectral triple with central chirality has no nonzero Dirac operator.</li>
 * </ul>
 */
public final class TwoTierChiralCompletion {
    private TwoTierChiralCompletion() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    static final class Ctx { TwoTierGaugeLattice.TT t; SparseAlgebra tt; Op z,ep,em,id; List<Op> comm,cen,dd=new ArrayList<>(),w=new ArrayList<>(); Op[] blocks; int[] rk=new int[6]; }
    private static final Map<Integer,Ctx> CACHE=new HashMap<>();
    static synchronized Ctx ctx(int u) {
        if(u<1||u>7) throw MathFailure.invalid("Colour direction u in 1..7");
        Ctx c=CACHE.get(u); if(c!=null) return c; c=new Ctx(); int n=128;
        c.t=TwoTierGaugeLattice.tt(u); c.tt=c.t.tt; c.id=Op.identity(n);
        c.comm=SparseOperatorAlgebra.commutant(TwoTierGaugeLattice.leftGenerators(c.tt),n); c.cen=SparseOperatorAlgebra.centre(c.comm,false);
        Op ru=Op.of(c.tt.rightMatrix(Echelon.unit(n,64))); c.z=ru; // Session 46: z = +-R_u; the sign is immaterial here
        if(!(c.z.multiply(c.z).equals(c.id))) throw MathFailure.undefined("R_u is not an involution");
        c.ep=c.id.add(c.z).scale(Rational.of(1,2)); c.em=c.id.subtract(c.z).scale(Rational.of(1,2));
        for(Op x:c.t.cd.colour) c.dd.add(TwoTierGaugeLattice.blockDiag(x,x));
        for(Op l:c.t.lh) c.w.add(l.multiply(c.ep));
        Op pT=TwoTierGaugeLattice.blockDiag(c.t.cd.pTrip,c.t.cd.pTrip),pS=c.id.subtract(pT);
        Op split=c.t.j.multiply(Op.of(c.tt.leftMatrix(Echelon.unit(n,2*u))));
        Op pA=pT.multiply(c.id.add(split).scale(Rational.of(1,2))),pB=pT.multiply(c.id.subtract(split).scale(Rational.of(1,2)));
        c.blocks=new Op[]{c.ep.multiply(pA),c.ep.multiply(pB),c.ep.multiply(pS),c.em.multiply(pA),c.em.multiply(pB),c.em.multiply(pS)};
        for(int b=0;b<6;b++) c.rk[b]=SparseOperatorAlgebra.rank(c.blocks[b]);
        CACHE.put(u,c); return c;
    }

    /**
     * T1075. Input [u]. Rows (8 columns):
     * 0: [dim Der(B), dim Der(TT) = 2 dim Der(B), dim centre of Der(B), dim derived algebra, #simple ideals of the derived algebra, max simple ideal dim,
     *     flag(Killing form negative definite on the derived algebra: compact su(2)'s), flag(no real form of sl(3) embeds: max simple ideal dim over C < 8)];
     * 1: [dim colour combinations whose D (+) D lift is a TT derivation, flag(C(D) commutes with z), flag(D (+) D commutes with z, J, W),
     *     dim Lie closure of D (+) D (faithful su(3) as operators), flag(D (+) D not all derivations), flag(no-go: no z-compatible derivation su(3)), 0, 0].
     */
    public static RationalMatrix colourCertificate(Rational[] in) {
        int u=intArg(in); Ctx c=ctx(u);
        RationalMatrix ds=TwoTierGaugeLattice.derivationStructure();
        int db=iv(ds.get(0,0)),full=iv(ds.get(0,2)),centre=iv(ds.get(0,6)),derived=iv(ds.get(0,7));
        int nIdeals=iv(ds.get(1,4)); int maxIdeal=0; for(int i=0;i<3&&i<nIdeals;i++) maxIdeal=Math.max(maxIdeal,iv(ds.get(1,5+i)));
        int idealSum=0; for(int i=0;i<3&&i<nIdeals;i++) idealSum+=iv(ds.get(1,5+i)); if(nIdeals>3) maxIdeal=Math.max(maxIdeal,derived-idealSum); // the unlisted ideal(s) together have dimension derived - listed
        boolean negdef=iv(ds.get(1,1))==derived;
        int ddDer=TwoTierGaugeLattice.derivationSubspace(c.tt,c.dd);
        boolean cdz=true; for(Op x:c.t.lift) cdz&=x.commutesWith(c.z);
        boolean ddz=true; for(Op x:c.dd) { ddz&=x.commutesWith(c.z)&&x.commutesWith(c.t.j); for(Op y:c.w) ddz&=x.commutesWith(y); }
        int lie=TwoTierGaugeLattice.lieClosureDimension(c.dd,40);
        Rational[] r0={R(db),R(full),R(centre),R(derived),R(nIdeals),R(maxIdeal),fl(negdef),fl(maxIdeal<=3)};
        Rational[] r1={R(ddDer),fl(cdz),fl(ddz),R(lie),fl(ddDer<c.dd.size()),fl(maxIdeal<=3&&!cdz&&ddDer<8),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static final Rational ZERO=Rational.ZERO;
    static int iv(Rational q) { return q.numerator().intValueExact(); }
    static int intArg(Rational[] in) { if(in.length!=1||!in[0].denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("Supply [u] with u in 1..7"); int u=in[0].numerator().intValue(); if(u<1||u>7||in[0].numerator().bitLength()>4) throw MathFailure.invalid("Colour direction u in 1..7"); return u; }

    /**
     * T1076. Input [u]. Rows (8 columns):
     * 0: [real ranks of the six central blocks (q_A, q_B, l, u_A, u_B, e), dim K = Comm(D (+) D, W, z, J), dim centre of K];
     * 1: [multiplicities m_b (from dim P_b K P_b = 2 m_b^2, verified), total fine-charge count sum m_b, flag(every P_b K P_b has centre span{P_b, J P_b})];
     * 2: [#blocks carrying an EXPLICIT skew non-central generator A of P_b K P_b (antisymmetric part of a basis element, outside span{P_b, J P_b})
     *     commuting with colour, weak, z, J whose gravitational, colour^2, weak^2 and cubic traces tr(JA), tr(T^2 JA), tr((JA)^3) all vanish exactly
     *     (an anomaly-free Abelian charge that is not central), sum_b floor(m_b/2) (dimension of the identically anomaly-free pair-antisymmetric
     *     fine-charge space), flag(all m_b >= 2), linear anomaly rank on fine charges, dim of its kernel, flag(no unique hypercharge), dim K - dim centre(K), 0].
     */
    public static RationalMatrix nonCentralChargeCertificate(Rational[] in) {
        int u=intArg(in); Ctx c=ctx(u); int n=128;
        List<Op> gens=new ArrayList<>(c.dd); gens.addAll(c.w); gens.add(c.z); gens.add(c.t.j);
        List<Op> K=SparseOperatorAlgebra.commutant(gens,n); List<Op> kc=SparseOperatorAlgebra.centre(K,false);
        int[] m=new int[6]; boolean centreOk=true; int found=0; int total=0;
        int[] cdim={3,3,1,3,3,1},wdim={2,2,2,1,1,1};
        for(int b=0;b<6;b++) { Op P=c.blocks[b]; List<Op> kb=new ArrayList<>(); for(Op x:K) { Op y=P.multiply(x).multiply(P); if(!y.isZero()) kb.add(y); } kb=SparseOperatorAlgebra.independent(kb);
            int d=kb.size(); int mm=(int)Math.round(Math.sqrt(d/2.0)); if(2*mm*mm!=d) throw MathFailure.undefined("Block commutant dimension "+d+" is not 2 m^2"); m[b]=mm; total+=mm;
            int expected=c.rk[b]/(2*cdim[b]*wdim[b]); if(expected!=mm) throw MathFailure.undefined("Multiplicity mismatch in block "+b);
            List<Op> zc=SparseOperatorAlgebra.centre(kb,false); centreOk&=zc.size()==2;
            if(mm>=2) { // explicit non-central skew charges: antisymmetric parts A of P_b K P_b, not in the centre span{P, JP}
                List<Op> cz=Arrays.asList(P,c.t.j.multiply(P)); boolean got=false;
                for(Op x:kb) { Op A=x.subtract(x.transpose()); if(A.isZero()||DixonModuleCategory.inSpan(cz,A)) continue;
                    boolean ok=true; for(Op g:gens) ok&=A.commutesWith(g); Op JA=c.t.j.multiply(A);
                    Rational g1=JA.trace(),cub=JA.multiply(JA).multiply(JA).trace(); boolean col=true; for(Op t:c.dd) col&=t.multiply(t).multiply(JA).trace().signum()==0; boolean wk=true; for(Op t:c.w) wk&=t.multiply(t).multiply(JA).trace().signum()==0;
                    if(ok&&g1.signum()==0&&cub.signum()==0&&col&&wk) { got=true; break; } }
                if(got) found++; } }
        // linear anomaly rank on fine charges (charges constant on each irreducible copy): rows colour^2, weak^2, grav
        int[] ch={1,1,1,-1,-1,-1}; SparseRationalSystem lin=new SparseRationalSystem(total); Rational[][] rows=new Rational[3][total]; for(Rational[] r:rows) Arrays.fill(r,ZERO);
        int k=0; for(int b=0;b<6;b++) for(int cpy=0;cpy<m[b];cpy++,k++) { int dc=cdim[b]*wdim[b]; Rational s=R(ch[b]);
            if(cdim[b]==3) rows[0][k]=s.multiply(R(wdim[b])); if(wdim[b]==2) rows[1][k]=s.multiply(R(cdim[b])); rows[2][k]=s.multiply(R(dc)); }
        for(Rational[] r:rows) lin.add(r.clone());
        Rational[] r0={R(c.rk[0]),R(c.rk[1]),R(c.rk[2]),R(c.rk[3]),R(c.rk[4]),R(c.rk[5]),R(K.size()),R(kc.size())};
        Rational[] r1={R(m[0]),R(m[1]),R(m[2]),R(m[3]),R(m[4]),R(m[5]),R(total),fl(centreOk)};
        int pairs=0; boolean allMulti=true; for(int b=0;b<6;b++) { pairs+=m[b]/2; allMulti&=m[b]>=2; }
        Rational[] r2={R(found),R(pairs),fl(allMulti),R(lin.rank()),R(lin.nullity()),fl(found>0||pairs>0),R(K.size()-kc.size()),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    /**
     * T1077. Input [u]. Rows (8 columns):
     * 0: [dim R_N = Comm(L_TT), dim centre, flag(z in the centre), flag(J = L_i in the centre), dim e+ R_N, dim e- R_N, dim centre of e+ R_N, flag(order zero [L_x, R_n] = 0 for all generators)];
     * 1: [flag(e+ R_N has a nontrivial idempotent: split M_2(Q(i))), rank of that idempotent on TT, flag(tier involution is an automorphism of TT), flag(tier swaps e+ and e-),
     *     flag(L faithful: x -> L_x injective), flag(R_N faithful on TT), #y in the TT basis with R_y commuting with all L_x (basis elements of the nucleus side), flag(e+ TT, e- TT are the irreducible bimodule summands: Env_L-dimension count)].
     */
    public static RationalMatrix bimoduleCertificate(Rational[] in) {
        int u=intArg(in); Ctx c=ctx(u); int n=128; List<Op> lg=TwoTierGaugeLattice.leftGenerators(c.tt);
        boolean zIn=DixonModuleCategory.inSpan(c.cen,c.z),jIn=DixonModuleCategory.inSpan(c.cen,c.t.j);
        List<Op> ep=new ArrayList<>(),em=new ArrayList<>(); for(Op x:c.comm) { ep.add(c.ep.multiply(x)); em.add(c.em.multiply(x)); } ep=SparseOperatorAlgebra.independent(ep); em=SparseOperatorAlgebra.independent(em);
        List<Op> epc=SparseOperatorAlgebra.centre(ep,false);
        boolean oz=true; for(Op x:lg) for(Op y:c.comm) oz&=x.commutesWith(y);
        // idempotent in e+ R_N: search e = (P + s)/2 with s traceless symmetric-or-not involution in e+ R_N
        Op e=null; for(Op x:ep) for(Op y:new Op[]{x,x.add(x.transpose())}) { Op s0=y.subtract(c.ep.scale(y.trace().divide(c.ep.trace()))); if(s0.isZero()) continue; Op q=s0.multiply(s0); int i0=-1; for(int i=0;i<n;i++) if(c.ep.get(i,i).signum()!=0) { i0=i; break; } Rational lam=q.get(i0,i0); if(lam.signum()<=0||!q.equals(c.ep.scale(lam))) continue; Rational r=TwoTierNativeChirality.sqrt(lam); if(r==null) continue; e=c.ep.add(s0.scale(Rational.ONE.divide(r))).scale(Rational.of(1,2)); break; }
        boolean split=e!=null&&e.multiply(e).equals(e)&&!e.isZero()&&!e.equals(c.ep);
        Op tier=TwoTierGaugeLattice.blockDiag(Op.identity(64),Op.identity(64).scale(Rational.of(-1)));
        boolean aut=true; for(int x=0;x<n&&aut;x++) for(int y=0;y<n;y++) { Rational[] ex=Echelon.unit(n,x),ey=Echelon.unit(n,y); Rational[] lhs=DixonModuleCategory.apply(tier,c.tt.multiply(ex,ey)); Rational[] rhs=c.tt.multiply(DixonModuleCategory.apply(tier,ex),DixonModuleCategory.apply(tier,ey)); if(!Arrays.equals(lhs,rhs)) { aut=false; break; } }
        boolean swap=tier.multiply(c.ep).multiply(tier).equals(c.em);
        int ny=0; for(int y=0;y<n;y++) { Op ry=Op.of(c.tt.rightMatrix(Echelon.unit(n,y))); boolean ok=true; for(Op x:lg) if(!x.commutesWith(ry)) { ok=false; break; } if(ok) ny++; }
        // faithfulness: L_x 1 = x, R_n 1 = n (unit at index 0)
        boolean lf=true; for(int x=0;x<n;x++) { Rational[] v=c.tt.multiply(Echelon.unit(n,x),Echelon.unit(n,0)); lf&=Arrays.equals(v,Echelon.unit(n,x)); }
        boolean rf=true; for(Op y:c.comm) { boolean nz=false; for(int i=0;i<n;i++) nz|=y.get(i,0).signum()!=0; rf&=nz; }
        int dimEp=ep.size(),dimEpc=epc.size();
        boolean irr=dimEp==8&&dimEpc==2; // M_2(Q(i)) on a 64-dim real space: Env_L e+ = M_16(Q(i)) by the double commutant
        Rational[] r0={R(c.comm.size()),R(c.cen.size()),fl(zIn),fl(jIn),R(dimEp),R(em.size()),R(dimEpc),fl(oz)};
        Rational[] r1={fl(split),R(split?SparseOperatorAlgebra.rank(e):0),fl(aut),fl(swap),fl(lf),fl(rf),R(ny),fl(irr)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1078. Input [u]. Rows (8 columns):
     * 0: [flag(z in R_N = Comm(L_TT)), flag(z central in R_N), dim of the z-odd part of R_N (= 0), flag(theorem: every z-odd first-order D vanishes), dim of
     *     z-odd operators in R_N + J R_N, flag(J = L_i in R_N), flag(tier involution anticommutes with z), 0];
     * 1: [anomaly recheck on the six central blocks with the actual multiplicities: colour^2, weak^2, grav coefficients of the central charge 1 (vector-like
     *     check), real dim of e+ TT, real dim of e- TT, #SM+nu_R one-generation copies of (colour, weak, chirality) content (comparison after derivation), 0, 0, 0].
     */
    public static RationalMatrix diracNoGoCertificate(Rational[] in) {
        int u=intArg(in); Ctx c=ctx(u); int n=128;
        boolean zIn=DixonModuleCategory.inSpan(c.comm,c.z); boolean zCent=true; for(Op y:c.comm) zCent&=y.commutesWith(c.z);
        // z-odd part of R_N: {x in span comm : x z = - z x}
        int odd=antiDim(c.comm,c.z); List<Op> jr=new ArrayList<>(c.comm); for(Op y:c.comm) jr.add(c.t.j.multiply(y)); jr=SparseOperatorAlgebra.independent(jr); int odd2=antiDim(jr,c.z);
        boolean jIn=DixonModuleCategory.inSpan(c.comm,c.t.j);
        Op tier=TwoTierGaugeLattice.blockDiag(Op.identity(64),Op.identity(64).scale(Rational.of(-1))); boolean ta=tier.multiply(c.z).add(c.z.multiply(tier)).isZero();
        // central-charge 1 anomaly coefficients (vector-likeness of the full module with a single central charge per chirality)
        int[] cdim={3,3,1,3,3,1},wdim={2,2,2,1,1,1},ch={1,1,1,-1,-1,-1}; Rational a33=ZERO,a22=ZERO,gr=ZERO; int copiesQ=0,copiesU=0;
        for(int b=0;b<6;b++) { Rational d=R(c.rk[b]).divide(R(2)); Rational s=R(ch[b]); if(cdim[b]==3) a33=a33.add(s.multiply(d).divide(R(6))); if(wdim[b]==2) a22=a22.add(s.multiply(d).divide(R(4))); gr=gr.add(s.multiply(d)); }
        int gens=(c.rk[0]+c.rk[1])/12; // complex (3,2) copies = real rank / 12
        int gensR=(c.rk[3]+c.rk[4])/12; // complex right triplet copies / 2 (u and d per generation): real rank / 6 / 2
        int gensL=c.rk[2]/4,gensE=c.rk[5]/4; int g=Math.min(Math.min(gens,gensR),Math.min(gensL,gensE)); boolean uniform=gens==gensR&&gens==gensL&&gens==gensE;
        Rational[] r0={fl(zIn),fl(zCent),R(odd),fl(zIn&&zCent&&odd==0),R(odd2),fl(jIn),fl(ta),ZERO};
        Rational[] r1={a33,a22,gr,R(SparseOperatorAlgebra.rank(c.ep)),R(SparseOperatorAlgebra.rank(c.em)),R(uniform?g:-1),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static int antiDim(List<Op> basis,Op z) { Map<Integer,Map<Integer,Rational>> eq=new HashMap<>(); for(int k=0;k<basis.size();k++) for(Map.Entry<Integer,Rational> e:basis.get(k).multiply(z).add(z.multiply(basis.get(k))).flat().entrySet()) eq.computeIfAbsent(e.getKey(),q->new HashMap<>()).put(k,e.getValue()); SparseRationalSystem s=new SparseRationalSystem(basis.size()); for(Map<Integer,Rational> r:eq.values()) s.add(r); return s.nullity(); }
}
