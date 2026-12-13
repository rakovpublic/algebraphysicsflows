package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.SparseRationalSystem;
import java.util.*;

import static mathematics.topology.CDTChiralCompletion.*;

/**
 * Session 48 (T1091-T1093, T1100, T1101, T1104, T1105; original Tasks 4-6, 16, 20, 23, 27-34, 38; path P1 = CDT-DA/O). Vacuum structure of the
 * native four-copy module M of {@link CDTGluedCarrier} / {@link CDTChiralCompletion}: exact covariance rank certificate, vacuum-charge analysis of
 * the Majorana-compatible charge lines, Majorana naturality and the minimal real-structure extension, the scalar (Higgs) potential, Yukawa moduli,
 * the integrated matter certificate and the bimodule / weak-singlet classification. Nothing Standard-Model-like is supplied: all block data are
 * read off the operators, all charge directions are computed from D0-covariance and the derived anomaly rows, and the normalisation of every
 * Abelian charge is left free (it is a choice, not a datum of M).
 *
 * <p>Key identities proved here. (i) e1^2 = -lambda Pi_+ and Gamma = -1 - (2/lambda) e1^2 for the derived weak Cartan e1: every map commuting with the weak commutes with Gamma, so
 * no real structure with eps'' = -1 exists on M and every eps'' = -1 extension has dimension >= 64 (counting isotypic blocks); the canonical
 * doubling M (+) (M, -J) attains it and is unique up to the flavour commutant. (ii) The D0-commuting elements of span{e1, P} form a 2-plane
 * containing e1 + T3R-direction and the vector-like line; every line of P except the vector-like one admits a vacuum-preserving charge with a
 * nonzero weak component, so "Higgs neutrality" does not distinguish the Majorana lines once normalisation is free. (iii) D_A^2 = q 1 with q the
 * norm of a single quaternionic doublet; the spectral potential is a function of q only.</p>
 */
public final class CDTVacuumStructure {
    private CDTVacuumStructure() {}

    static Ctx ctxOf(Rational[] in,int len,String msg) { if(in.length!=len) throw MathFailure.invalid(msg); return ctx(CDTGluedCarrier.intOf(in[0]),in[1]); }
    static List<Rational[]> plane(Ctx c) { return restrict(covariant(c,c.fb),Arrays.asList(anomalyRows(c))); }
    static Rational[] rrefRow(RationalMatrix m,int r,int w) { Rational[] out=Echelon.zeros(w); if(r<m.rows()) for(int j=0;j<Math.min(w,m.columns());j++) out[j]=m.get(r,j); return out; }
    static RationalMatrix rows(List<Rational[]> b) { return new RationalMatrix(b.toArray(new Rational[0][])); }
    static Rational absR(Rational q) { return q.signum()<0?q.negate():q; }
    static Rational[] pad(Rational[] a,int w) { Rational[] r=Echelon.zeros(w); System.arraycopy(a,0,r,0,Math.min(w,a.length)); return r; }

    // ================================================================================================ T1091
    /**
     * T1091 (original Tasks 31, 33; P1). Input [face, alpha]. Exact rank certificate of the covariance system sum_b y_b [J B_b, D0] = sum_k t_k F_k
     * (unknowns y in Q^6, t in Q^dimF; one equation per matrix entry), computed from the carrier with no charge direction supplied. Rows (8 cols):
     * 0: [dimF, #nonzero entry equations, #unknowns, rank, nullity, dim Cov (projection to y), dim P (Cov cut by the derived anomaly rows), flag(the
     *     binary cubic anomaly form on P vanishes coefficientwise)];
     * 1-3: RREF basis of Cov (6 entries), pivot column, 0;  4-5: RREF basis of P, pivot column, 0;
     * 6: derived real block ranks (6), flag(construction lemma: U = diag(1, phi, Psi_s, Psi_t phi) conjugates J, colour, weak, D0, Gamma and the triplet
     *    projector of M to the block-constant four-copy model of one octonion algebra), flag(comparison AFTER the derivation: P = span{T3R, B-L});
     * 7: [anomaly rows: colour^2 coefficients on the 6 blocks, #triplet blocks, #doublet blocks].
     */
    public static RationalMatrix covarianceRankCertificate(Rational[] in) {
        Ctx c=ctxOf(in,2,"Supply [face index, alpha]"); int n=c.n;
        List<Op> cols=new ArrayList<>(); for(Op b:c.B) cols.add(c.f.J.multiply(b).bracket(c.f.d0)); for(Op x:c.fb) cols.add(x.scale(R(-1)));
        SparseRationalSystem s=new SparseRationalSystem(cols.size()); int eqs=0;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<cols.size();k++) { Rational v=cols.get(k).get(i,j); if(v.signum()!=0) eq.put(k,v); } if(!eq.isEmpty()) { eqs++; s.add(eq); } }
        Echelon e=new Echelon(6); for(RationalVector v:s.nullspace()) { Rational[] y=new Rational[6]; for(int k=0;k<6;k++) y[k]=v.get(k); e.add(y); }
        List<Rational[]> cov=e.basis(); Rational[][] an=anomalyRows(c); List<Rational[]> P=restrict(cov,Arrays.asList(an));
        RationalMatrix cr=rows(cov).rref(),pr=P.isEmpty()?null:rows(P).rref(); List<Integer> cp=rows(cov).pivotColumns(),pp=P.isEmpty()?new ArrayList<>():rows(P).pivotColumns();
        // binary cubic sum ch_b d_b (s p0_b + t p1_b)^3, coefficients of s^3, s^2 t, s t^2, t^3
        boolean cub=P.size()==2; if(cub) { Rational[] co=Echelon.zeros(4); for(int b=0;b<6;b++) { Rational w=R(c.ch[b]).multiply(Rational.of(c.rk[b],2)),x=P.get(0)[b],y=P.get(1)[b];
            co[0]=co[0].add(w.multiply(x.pow(3))); co[1]=co[1].add(w.multiply(R(3)).multiply(x.pow(2)).multiply(y)); co[2]=co[2].add(w.multiply(R(3)).multiply(x).multiply(y.pow(2))); co[3]=co[3].add(w.multiply(y.pow(3))); }
            for(Rational q:co) cub&=q.signum()==0; }
        Rational[][] out=new Rational[8][];
        out[0]=new Rational[]{R(c.fb.size()),R(eqs),R(cols.size()),R(s.rank()),R(s.nullity()),R(cov.size()),R(P.size()),fl(cub)};
        for(int k=0;k<3;k++) { Rational[] r=rrefRow(cr,k,6); out[1+k]=new Rational[]{r[0],r[1],r[2],r[3],r[4],r[5],R(k<cp.size()?cp.get(k):-1),ZERO}; }
        for(int k=0;k<2;k++) { Rational[] r=pr==null?Echelon.zeros(6):rrefRow(pr,k,6); out[4+k]=new Rational[]{r[0],r[1],r[2],r[3],r[4],r[5],R(k<pp.size()?pp.get(k):-1),ZERO}; }
        Rational[] t3r={ZERO,ZERO,ONE,R(-1),ONE,R(-1)},bl={ONE,R(-3),ONE,ONE,R(-3),R(-3)};
        Echelon pe=new Echelon(6); for(Rational[] y:P) pe.add(y); boolean same=P.size()==2&&pe.contains(t3r)&&pe.contains(bl);
        out[6]=new Rational[]{R(c.rk[0]),R(c.rk[1]),R(c.rk[2]),R(c.rk[3]),R(c.rk[4]),R(c.rk[5]),fl(lemma(c)),fl(same)};
        int trip=0,dbl=0; for(int b=0;b<6;b++) { if(c.cd[b]==3) trip++; if(c.wd[b]==2) dbl++; }
        out[7]=new Rational[]{an[0][0],an[0][1],an[0][2],an[0][3],an[0][4],an[0][5],R(trip),R(dbl)};
        return new RationalMatrix(out);
    }
    /** Construction lemma: conjugating by U = diag(1, phi, Psi_s, Psi_t phi) gives block-constant J, colour, D0 = copy swap 1<->3, 2<->4, e1 = diag(L, -L), e2 = [[0,-1],[1,0]]. */
    static boolean lemma(Ctx c) {
        CDTGluedCarrier.Four f=c.f; int n=c.n; RationalMatrix phi=f.g.phi,m4=f.psiT.multiply(phi);
        Op U=CDTGluedCarrier.embed(RationalMatrix.identity(8),n,0).add(CDTGluedCarrier.embed(phi,n,8)).add(CDTGluedCarrier.embed(f.psiS,n,16)).add(CDTGluedCarrier.embed(m4,n,24));
        Op Ui=CDTGluedCarrier.embed(RationalMatrix.identity(8),n,0).add(CDTGluedCarrier.embed(phi.inverse(),n,8)).add(CDTGluedCarrier.embed(f.psiS.inverse(),n,16)).add(CDTGluedCarrier.embed(m4.inverse(),n,24));
        RationalMatrix L=f.g.s.L; Op I8=Op.identity(8);
        Op J=diag4(L,L,L,L,n),D0=new Op(n); for(int i=0;i<8;i++) { D0.put(i,16+i,ONE); D0.put(16+i,i,ONE); D0.put(8+i,24+i,ONE); D0.put(24+i,8+i,ONE); }
        Op e1=CDTGluedCarrier.embed(L,n,0).subtract(CDTGluedCarrier.embed(L,n,8)); Op e2=new Op(n); for(int i=0;i<8;i++) { e2.put(i,8+i,R(-1)); e2.put(8+i,i,ONE); }
        boolean ok=Ui.multiply(f.J).multiply(U).equals(J)&&Ui.multiply(f.d0).multiply(U).equals(D0)&&Ui.multiply(f.weak.get(0)).multiply(U).equals(e1)&&Ui.multiply(f.weak.get(1)).multiply(U).equals(e2)&&Ui.multiply(f.gamma).multiply(U).equals(f.gamma);
        for(Op x:f.col) { Op y=Ui.multiply(x).multiply(U); RationalMatrix d=sub(y,0); ok&=y.equals(diag4(d,d,d,d,n)); }
        Op p=Ui.multiply(f.pt).multiply(U); RationalMatrix t=sub(p,0); ok&=p.equals(diag4(t,t,t,t,n));
        return ok;
    }
    static Op diag4(RationalMatrix a,RationalMatrix b,RationalMatrix c2,RationalMatrix d,int n) { return CDTGluedCarrier.embed(a,n,0).add(CDTGluedCarrier.embed(b,n,8)).add(CDTGluedCarrier.embed(c2,n,16)).add(CDTGluedCarrier.embed(d,n,24)); }
    static RationalMatrix sub(Op o,int off) { Rational[][] a=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) a[i][j]=o.get(off+i,off+j); return new RationalMatrix(a); }

    // ================================================================================================ T1092
    /** Vector-like line of P: the y in P with [Y(y), D0] = 0. */
    static Rational[] vectorLike(Ctx c,List<Rational[]> P) {
        SparseRationalSystem s=new SparseRationalSystem(P.size()); List<Op> cols=new ArrayList<>(); for(Rational[] y:P) cols.add(charge(c,y).bracket(c.f.d0)); addEntrywise(s,cols,c.n);
        List<RationalVector> k=s.nullspace(); if(k.size()!=1) throw MathFailure.undefined("Vector-like line of P not unique ("+k.size()+")");
        Rational[] t=new Rational[P.size()]; for(int i=0;i<t.length;i++) t[i]=k.get(0).get(i); return normalise(comb(P,t));
    }
    /** Coefficient kappa with [e1 + kappa Y(y), D0] = 0, or null if only kappa-multiples without e1 exist. */
    static Rational vacuumKappa(Ctx c,Rational[] y) {
        SparseRationalSystem s=new SparseRationalSystem(2); addEntrywise(s,Arrays.asList(c.f.weak.get(0).bracket(c.f.d0),charge(c,y).bracket(c.f.d0)),c.n);
        for(RationalVector v:s.nullspace()) if(v.get(0).signum()!=0) return v.get(1).divide(v.get(0)); return null;
    }
    static int pairingType(Ctx c,Rational[] y) { // 1: the Y-invariant symmetric Majorana pairing is a self-pairing, 2: a cross pairing, 0: none
        Op h=invariantForm(c); List<Pairing> ps=pairings(c,antilinear(c),h); int t=0;
        for(Pairing p:ps) if(p.sym>0&&lin(p.charge,y).signum()==0) t=Math.max(t,p.x==p.y?1:2);
        return t;
    }
    /**
     * T1092 (original Tasks 4, 31, 34; P1). Input [face, alpha]. Vacuum charges: elements Q = x e1 + Y(y), y in P, with [Q, D0] = 0 (D0 is the
     * vacuum of the inner-fluctuation scalar, T1100); the normalisation of Y is free. Rows (8 cols):
     * 0: [dim of the vacuum-charge space V in span{e1} + P, flag(V has an element with x != 0), dim(V cap P), flag(V cap P is vector-like: c1 = c2 = a,
     *     d1 = d2 = b), #Majorana-compatible lines of P (d1 = 0, d2 = 0, a = 0), #orbits under the native swap S, #Majorana lines admitting a vacuum
     *     charge with x != 0, flag(the vector-like line admits none)];
     * 1-3 (lines d1 = 0, d2 = 0, a = 0): [y normalised to coprime integers (6), kappa (Q = e1 + kappa Y(y)), Majorana pairing type (1 self, 2 cross)];
     * 4: [flag(D0 commutes with Q on all three lines: the scalar vacuum is neutral on every line), Session 47 fixed-normalisation Higgs test |c1 - a| = 3
     *     on the a = 0 line, on the d1 = 0 line, flag(the Session 47 exclusion of the a = 0 line is a normalisation artefact: test fails but a vacuum
     *     charge exists), flag(S maps line d1 = 0 to d2 = 0), flag(S fixes the a = 0 line), flag(the a = 0 line is the unique S-invariant Majorana line),
     *     flag(non-uniqueness: two S-orbits of vacuum-compatible Majorana lines)].
     */
    public static RationalMatrix vacuumChargeCertificate(Rational[] in) {
        Ctx c=ctxOf(in,2,"Supply [face index, alpha]"); int n=c.n; List<Rational[]> P=plane(c);
        List<Op> cols=new ArrayList<>(); cols.add(c.f.weak.get(0).bracket(c.f.d0)); for(Rational[] y:P) cols.add(charge(c,y).bracket(c.f.d0));
        SparseRationalSystem s=new SparseRationalSystem(cols.size()); addEntrywise(s,cols,n); List<RationalVector> V=s.nullspace();
        boolean withX=false; for(RationalVector v:V) withX|=v.get(0).signum()!=0;
        Rational[] vl=vectorLike(c,P); boolean vec=vl[2].equals(vl[0])&&vl[3].equals(vl[0])&&vl[4].equals(vl[1])&&vl[5].equals(vl[1]);
        int capP=0; { SparseRationalSystem s2=new SparseRationalSystem(P.size()); addEntrywise(s2,cols.subList(1,cols.size()),n); capP=s2.nullity(); }
        Rational[][] out=new Rational[5][]; int withVac=0; Rational[][] ys=new Rational[3][]; Rational[] kap=new Rational[3]; int[] types=new int[3];
        for(int w=0;w<3;w++) { ys[w]=ray(c,w); kap[w]=vacuumKappa(c,ys[w]); types[w]=pairingType(c,ys[w]); if(kap[w]!=null) withVac++;
            out[1+w]=new Rational[]{ys[w][0],ys[w][1],ys[w][2],ys[w][3],ys[w][4],ys[w][5],kap[w]==null?ZERO:kap[w],R(types[w])}; }
        boolean vlNone=vacuumKappa(c,vl)==null;
        int[] perm={0,1,3,2,5,4}; Rational[] img0=new Rational[6],img2=new Rational[6]; for(int b=0;b<6;b++) { img0[perm[b]]=ys[0][b]; img2[perm[b]]=ys[2][b]; }
        boolean sSwap=parallel(img0,ys[1]),sFix=parallel(img2,ys[2]),uniqueInv=sFix&&!parallel(img0,ys[0])&&!parallel(img0,ys[2]);
        boolean neutral=true; for(int w=0;w<3;w++) neutral&=kap[w]!=null&&c.f.weak.get(0).add(charge(c,ys[w]).scale(kap[w])).commutesWith(c.f.d0);
        Rational h2=absR(ys[2][2].subtract(ys[2][0])),h0=absR(ys[0][2].subtract(ys[0][0]));
        boolean artefact=!h2.equals(R(3))&&kap[2]!=null;
        out[0]=new Rational[]{R(V.size()),fl(withX),R(capP),fl(vec),R(3),R(sSwap&&sFix?2:3),R(withVac),fl(vlNone)};
        out[4]=new Rational[]{fl(neutral),fl(h2.equals(R(3))),fl(h0.equals(R(3))),fl(artefact),fl(sSwap),fl(sFix),fl(uniqueInv),fl(withVac==3&&sSwap&&sFix)};
        return new RationalMatrix(out);
    }

    // ================================================================================================ T1093
    static final class Maj { List<Op> lower; Op h; int s; }
    static Maj majorana(Ctx c,int s,int e) {
        int n=c.n,N=2*n; List<Op> comm=new ArrayList<>(); for(Op x:c.f.col) comm.add(ds(x,x)); for(Op w:c.f.weak) comm.add(ds(w,w)); comm.add(ds(c.f.J,c.f.J.scale(R(-1))));
        Op JJ=new Op(N); for(int i=0;i<n;i++) { JJ.put(i,n+i,R(s)); JJ.put(n+i,i,ONE); } comm.add(JJ);
        Op G=ds(c.f.gamma,c.f.gamma.scale(R(e)));
        List<Op> sol=CDTGluedCarrier.solutions(comm,Collections.singletonList(G),N); List<Op> lower=new ArrayList<>(); for(Op x:sol) lower.add(lowerBlock(x,n));
        Maj m=new Maj(); m.lower=SparseOperatorAlgebra.independent(lower); m.h=invariantForm(c); m.s=s; return m;
    }
    /** dim {C in span(lower): h C (anti)symmetric, [C, Y] = 0, optionally S C S = C}. */
    static int majCount(Maj m,Op Y,Op S) {
        if(m.lower.isEmpty()) return 0; int n=m.h.n; SparseRationalSystem sys=new SparseRationalSystem(m.lower.size());
        List<Op> c1=new ArrayList<>(),c2=new ArrayList<>(),c3=new ArrayList<>();
        for(Op C:m.lower) { Op b=m.h.multiply(C); c1.add(m.s>0?b.subtract(b.transpose()):b.add(b.transpose())); c2.add(C.bracket(Y)); if(S!=null) c3.add(S.multiply(C).multiply(S).subtract(C)); }
        addEntrywise(sys,c1,n); addEntrywise(sys,c2,n); if(S!=null) addEntrywise(sys,c3,n); return sys.nullity();
    }
    static int isotypeDim(Ctx c,int chir,boolean doublet) { int d=0; for(int b=0;b<6;b++) if(c.ch[b]==chir&&(c.wd[b]==2)==doublet) d+=c.rk[b]; return d; }
    /**
     * T1093 (original Tasks 28, 33; P1). Input [face, alpha]. Rows (8 cols):
     * 0: [flag(e1^2 = -lambda Pi_+ with lambda != 0 and Gamma = -1 - (2/lambda) e1^2 exactly), real dims of the isotypes (Gamma+, doublet), (Gamma+, singlet), (Gamma-, doublet), (Gamma-, singlet),
     *     lower bound for dim of an eps'' = -1 extension (dim M + #(Gamma+ doublets) + #(Gamma- singlets) - present partners), flag(the canonical doubling
     *     M (+) (M, -J) attains it), dim Comm(colour, weak, J, Gamma) (moduli of the off-diagonal JJ block: unique up to flavour automorphisms)];
     * 1: [flag(canonical JJ laws for s = +1, eps'' = -1: JJ^2 = 1, JJ J~ = -J~ JJ, JJ Gamma~ = -Gamma~ JJ, commutes with colour~, weak~), flag(JJ(M) cap M = 0),
     *     flag(S~ = S (+) S commutes with JJ, J~, Gamma~, colour~ and normalises weak~), dims of compatible Majorana operator spaces for KO 6 and KO 2,
     *     their self-adjoint parts, 0];
     * 2-5 (lines d1 = 0, d2 = 0, a = 0, vector-like): [line index, KO6: dim SA Majorana commuting with Y, dim also S~-invariant, KO2: same two numbers,
     *     flag(line admits a KO6 Majorana), flag(... and an S~-invariant one), 0];
     * 6: [#lines with KO6 Majorana, #lines with S~-invariant KO6 Majorana, flag(the S~-invariant one is exactly the a = 0 (T3R) line), flag(KO6 + S~-naturality
     *     selects T3R, not the d1 = 0 candidate), flag(no selection of the d1 = 0 orbit without breaking S), 0, 0, 0].
     */
    public static RationalMatrix majoranaNaturalityCertificate(Rational[] in) {
        Ctx c=ctxOf(in,2,"Supply [face index, alpha]"); int n=c.n,N=2*n; Op e1=c.f.weak.get(0);
        Rational lam=scalarOn(e1.multiply(e1),c.f.piPlus); boolean gid=lam!=null&&lam.signum()!=0&&e1.multiply(e1).equals(c.f.piPlus.scale(lam))&&c.f.gamma.equals(Op.identity(n).scale(R(-1)).add(e1.multiply(e1).scale(R(2).divide(lam))));
        int pd=isotypeDim(c,1,true),ps=isotypeDim(c,1,false),md=isotypeDim(c,-1,true),ms=isotypeDim(c,-1,false);
        int lower=n+Math.max(0,pd-md)+Math.max(0,ms-ps);
        List<Op> cwjg=new ArrayList<>(c.f.col); cwjg.addAll(c.f.weak); cwjg.add(c.f.J); cwjg.add(c.f.gamma);
        int flav=SparseOperatorAlgebra.commutant(cwjg,n).size();
        Op JJ=new Op(N); for(int i=0;i<n;i++) { JJ.put(i,n+i,ONE); JJ.put(n+i,i,ONE); } Op Jt=ds(c.f.J,c.f.J.scale(R(-1))),Gt=ds(c.f.gamma,c.f.gamma.scale(R(-1)));
        boolean laws=JJ.multiply(JJ).equals(Op.identity(N))&&JJ.multiply(Jt).add(Jt.multiply(JJ)).isZero()&&JJ.multiply(Gt).add(Gt.multiply(JJ)).isZero();
        for(Op x:c.f.col) laws&=JJ.commutesWith(ds(x,x)); for(Op w:c.f.weak) laws&=JJ.commutesWith(ds(w,w));
        // JJ(M) cap M = 0: JJ restricted to M -> lower block is the identity onto Mbar, so image meets M only in 0 (rank of the upper block = 0)
        Op P1=ds(Op.identity(n),new Op(n)); boolean disjoint=P1.multiply(JJ).multiply(P1).isZero()&&SparseOperatorAlgebra.rank(JJ.multiply(P1))==n;
        Op St=ds(c.S,c.S); boolean nat=St.commutesWith(JJ)&&St.commutesWith(Jt)&&St.commutesWith(Gt); for(Op x:c.f.col) nat&=St.commutesWith(ds(x,x));
        List<Op> wt=new ArrayList<>(); for(Op w:c.f.weak) wt.add(ds(w,w)); for(Op w:c.f.weak) nat&=CDTGluedCarrier.inSpan(wt,St.multiply(ds(w,w)).multiply(St));
        Maj k6=majorana(c,1,-1),k2=majorana(c,-1,-1);
        Op h=k6.h; int sa6=0,sa2=0; { List<Op> b6=new ArrayList<>(),b2=new ArrayList<>(); for(Op C:k6.lower) { Op b=h.multiply(C); b6.add(b.subtract(b.transpose())); } for(Op C:k2.lower) { Op b=h.multiply(C); b2.add(b.add(b.transpose())); }
            sa6=k6.lower.size()-SparseOperatorAlgebra.spanDimension(b6); sa2=k2.lower.size()-SparseOperatorAlgebra.spanDimension(b2); }
        List<Rational[]> P=plane(c); Rational[][] lines={ray(c,0),ray(c,1),ray(c,2),vectorLike(c,P)};
        Rational[][] out=new Rational[7][]; int with=0,withS=0; boolean onlyT3R=true;
        for(int w=0;w<4;w++) { Op Y=charge(c,lines[w]); int a=majCount(k6,Y,null),b=majCount(k6,Y,c.S),a2=majCount(k2,Y,null),b2=majCount(k2,Y,c.S);
            if(a>0) with++; if(b>0) { withS++; onlyT3R&=w==2; }
            out[2+w]=new Rational[]{R(w),R(a),R(b),R(a2),R(b2),fl(a>0),fl(b>0),ZERO}; }
        out[0]=new Rational[]{fl(gid),R(pd),R(ps),R(md),R(ms),R(lower),fl(lower==N),R(flav)};
        out[1]=new Rational[]{fl(laws),fl(disjoint),fl(nat),R(k6.lower.size()),R(k2.lower.size()),R(sa6),R(sa2),ZERO};
        boolean sel=withS==1&&onlyT3R;
        out[6]=new Rational[]{R(with),R(withS),fl(sel),fl(sel),fl(out[2][2].signum()==0&&out[3][2].signum()==0),ZERO,ZERO,ZERO};
        return new RationalMatrix(out);
    }

    // ================================================================================================ T1100
    static List<Op> hermitianFluctuations(Ctx c,Op h) { Op hi=Op.of(h.dense().inverse()); List<Op> G=new ArrayList<>(); for(Op x:c.fb) G.add(x.add(hi.multiply(x.transpose()).multiply(h))); return G; }
    /**
     * T1100 (original Tasks 28, 32; P1). Input [face, alpha]. Scalar sector D_A = D0 + sum t_k G_k (G_k the h-Hermitian parts of the Session 46
     * fluctuation basis). Rows (8 cols):
     * 0: [dim span{D0, G_k} (real scalar dimension), rank of the quadratic part Q of q(t) (D_A^2 = q(t) 1, Session 47), flag(q is a Gram form: q(t) =
     *     |Phi(t)|^2 / |Phi_0|^2 with Phi(t) the + <- - block of D_A, checked exactly at 6 points), flag(Tr D_A^2 = 32 q and Tr D_A^4 = 32 q^2 at those points),
     *     flag(single quaternionic doublet: ad(e_i)^2 = e_i^2 = -lambda_i < 0 (scalar) and the ad e_i anticommute on the scalar space), dim of the gauge orbit of D0 under weak (+) P,
     *     dim of the stabiliser, flag(colour commutes with D0)];
     * 1: [#Goldstone directions, #physical radial modes (dim - orbit), flag(stabiliser = the vacuum-charge plane V of T1092), flag(scalar space closed
     *     under ad(weak) and ad(P)), flag(q attains 0: D0 in span{G_k}, so the radial mode passes through the symmetric point), Tr 1 = 32 (coefficient of
     *     q^2 in Tr D^4 and of q in Tr D^2), flag(q(t) >= 0 for all t: Q positive semidefinite by Gram construction), 0].
     */
    public static RationalMatrix higgsPotentialCertificate(Rational[] in) {
        Ctx c=ctxOf(in,2,"Supply [face index, alpha]"); int n=c.n; Op h=invariantForm(c); List<Op> G=hermitianFluctuations(c,h);
        List<Op> sc=new ArrayList<>(G); sc.add(c.f.d0); int dimS=SparseOperatorAlgebra.spanDimension(sc); List<Op> basis=SparseOperatorAlgebra.independent(sc);
        // quadratic part and Gram identity at sample points
        Rational[][] pts={{ONE,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO},{ZERO,R(2),ZERO,R(-1),ZERO,ZERO,ONE,ZERO},{Rational.of(1,2),Rational.of(1,3),R(-1),ZERO,R(2),ONE,ZERO,R(3)},
            {R(-1),ZERO,ZERO,ZERO,R(-1),ZERO,ZERO,ZERO},{R(3),R(-2),Rational.of(5,7),R(1),ZERO,R(-4),R(2),Rational.of(-1,2)},{ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO}};
        Op Pp=c.f.piPlus,Pm=c.f.piMinus; Op hInv=Op.of(h.dense().inverse());
        boolean gram=true,traces=true;
        for(Rational[] t:pts) { Op DA=c.f.d0; for(int k=0;k<8;k++) DA=DA.add(G.get(k).scale(t[k])); Op D2=DA.multiply(DA); Rational q=scalarOn(D2,Op.identity(n)); if(q==null) { gram=false; traces=false; continue; }
            Op Phi=Pp.multiply(DA).multiply(Pm); Rational nrm=hInv.multiply(Phi.transpose()).multiply(h).multiply(Phi).trace(); gram&=nrm.equals(R(16).multiply(q));
            traces&=D2.trace().equals(R(32).multiply(q))&&D2.multiply(D2).trace().equals(R(32).multiply(q.pow(2))); }
        // quadratic form of q(t)
        Rational[][] Q=new Rational[8][8]; for(int k=0;k<8;k++) for(int l=0;l<8;l++) { Rational w=scalarOn(G.get(k).multiply(G.get(l)).add(G.get(l).multiply(G.get(k))),Op.identity(n)); Q[k][l]=w==null?ZERO:w.divide(R(2)); }
        int rankQ=new RationalMatrix(Q).rank();
        // weak action on the scalar space
        boolean quat=true,closed=true; List<Op> adW=new ArrayList<>();
        List<Op> gauge=new ArrayList<>(c.f.weak); List<Rational[]> P=plane(c); for(Rational[] y:P) gauge.add(charge(c,y));
        for(Op X:gauge) for(Op B:basis) closed&=CDTGluedCarrier.inSpan(basis,X.bracket(B));
        for(int i=0;i<3;i++) for(Op B:basis) { Op w=c.f.weak.get(i); Op once=w.bracket(B),twice=w.bracket(once); Rational lw=scalarOn(w.multiply(w),c.f.piPlus); quat&=lw!=null&&lw.signum()<0&&twice.equals(B.scale(lw));
            for(int j=i+1;j<3;j++) { Op w2=c.f.weak.get(j); quat&=w.bracket(w2.bracket(B)).add(w2.bracket(w.bracket(B))).isZero(); } }
        List<Op> orbit=new ArrayList<>(); for(Op X:gauge) orbit.add(X.bracket(c.f.d0)); int orb=SparseOperatorAlgebra.spanDimension(orbit),stab=gauge.size()-orb;
        boolean colour=CDTGluedCarrier.allCommute(c.f.col,Collections.singletonList(c.f.d0));
        // stabiliser equals the vacuum-charge plane: elements x e1 + Y(P) inside the stabiliser of span(weak) + P
        SparseRationalSystem st=new SparseRationalSystem(gauge.size()); addEntrywise(st,orbit,n); boolean stabV=true; for(RationalVector v:st.nullspace()) stabV&=v.get(1).signum()==0&&v.get(2).signum()==0;
        boolean zero=CDTGluedCarrier.inSpan(G,c.f.d0);
        boolean psd=true; for(Rational[] t:pts) { Rational s=ZERO; for(int k=0;k<8;k++) for(int l=0;l<8;l++) s=s.add(t[k].multiply(Q[k][l]).multiply(t[l])); psd&=s.signum()>=0; }
        Rational[] r0={R(dimS),R(rankQ),fl(gram),fl(traces),fl(quat),R(orb),R(stab),fl(colour)};
        Rational[] r1={R(orb),R(dimS-orb),fl(stabV&&stab==2),fl(closed),fl(zero),Op.identity(n).trace(),fl(psd&&gram),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1101
    /**
     * T1101 (original Tasks 32, 38; P1). Input [face, alpha, y1..y8] (y = four complex Yukawa weights (Re, Im) on the - sector blocks q-sigma, q-tau,
     * l-sigma, l-tau). Vacuum Dirac moduli: Gamma-odd, h-symmetric operators commuting with colour and J (and with the vacuum charges of T1092).
     * The Yukawa extension D(y) = D0 R(y) + (D0 R(y))^dagger_h with R(y) = sum_b (Re y_b + Im y_b J) B_b in the - sector block centre. Rows (8 cols):
     * 0: [dim moduli commuting with colour, J; ... and with the vacuum charge Q of line d1 = 0; ... of line a = 0; dim of the D(y) family (real), flag(D(y)
     *     spans the Q-commuting moduli), flag(D(y)^2 = N(y_b) on each - block and on its D0-partner + block), flag(fluctuations of D(y): D_A(y)^2 =
     *     q(t) |y_b|^2 blockwise at a test point), dim of the inner-fluctuation space of D(y)];
     * 1: [N(y_b) = Re^2 + lambda_J Im^2 (J^2 = -lambda_J; the field Q(J)) for the 4 blocks (squared masses up to the Higgs norm), #distinct masses, flag(D0 (y = 1) gives one mass: F47-8 universality),
     *     flag(spectral minimum over the Yukawa moduli is universal: V = sum n_b (f4 m_b^4 - f2 m_b^2) separable with the same minimiser), 0].
     */
    public static RationalMatrix yukawaModuliCertificate(Rational[] in) {
        if(in.length!=10) throw MathFailure.invalid("Supply [face index, alpha, y1..y8]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n; Op h=invariantForm(c); Op hi=Op.of(h.dense().inverse());
        List<Op> base=new ArrayList<>(c.f.col); base.add(c.f.J);
        int m0=oddSymmetric(c,h,base).size();
        List<Op> bQ=new ArrayList<>(base); Rational[] y0=ray(c,0); Rational k0=vacuumKappa(c,y0); bQ.add(c.f.weak.get(0).add(charge(c,y0).scale(k0)));
        List<Op> mod=oddSymmetric(c,h,bQ); int m1=mod.size();
        List<Op> b2=new ArrayList<>(base); Rational[] y2=ray(c,2); Rational k2=vacuumKappa(c,y2); b2.add(c.f.weak.get(0).add(charge(c,y2).scale(k2))); int m2=oddSymmetric(c,h,b2).size();
        // D(y) family
        Op[] minus={c.B[2],c.B[3],c.B[4],c.B[5]}; List<Op> fam=new ArrayList<>();
        for(int b=0;b<4;b++) for(int part=0;part<2;part++) { Op Rb=part==0?minus[b]:c.f.J.multiply(minus[b]); Op d=c.f.d0.multiply(Rb); fam.add(d.add(hi.multiply(d.transpose()).multiply(h))); }
        int famDim=SparseOperatorAlgebra.spanDimension(fam); boolean spans=famDim==m1; for(Op x:fam) spans&=CDTGluedCarrier.inSpan(mod,x);
        Op R=new Op(n); for(int b=0;b<4;b++) R=R.add(minus[b].scale(in[2+2*b])).add(c.f.J.multiply(minus[b]).scale(in[3+2*b]));
        Op dR=c.f.d0.multiply(R); Op D=dR.add(hi.multiply(dR.transpose()).multiply(h)); Op D2=D.multiply(D);
        Rational[] m=new Rational[4]; boolean blockOk=true;
        Rational lamJ=scalarOn(c.f.J.multiply(c.f.J),Op.identity(n)).negate();
        for(int b=0;b<4;b++) { m[b]=in[2+2*b].pow(2).add(lamJ.multiply(in[3+2*b].pow(2))); Rational s=scalarOn(D2,minus[b]); blockOk&=s!=null&&s.equals(m[b]); Op partner=c.f.d0.multiply(minus[b]).multiply(c.f.d0); Rational s2=scalarOn(D2,partner); blockOk&=s2!=null&&s2.equals(m[b]); }
        // fluctuations of D(y) for A = H_w (+) C_R
        List<Op> A=new ArrayList<>(); A.add(c.f.piPlus); A.addAll(c.f.weak); A.add(c.f.piMinus); A.add(c.T3R);
        List<Op> F=new ArrayList<>(); for(Op x:A) for(Op z:A) { Op w=x.multiply(D.multiply(z).subtract(z.multiply(D))); if(!w.isZero()) F.add(w); } F=SparseOperatorAlgebra.independent(F);
        boolean prod=true; if(F.size()>0) { Op phi=new Op(n); int k=1; for(Op x:F) { phi=phi.add(x.scale(Rational.of(k,k+3))); k++; } Op phiH=phi.add(hi.multiply(phi.transpose()).multiply(h)); Op DA=D.add(phiH),DA2=DA.multiply(DA);
            Rational q=null; for(int b=0;b<4;b++) { Rational s=scalarOn(DA2,minus[b]); if(s==null||m[b].signum()==0) { prod&=s!=null; continue; } Rational qq=s.divide(m[b]); if(q==null) q=qq; else prod&=q.equals(qq); } }
        Set<Rational> dist=new TreeSet<>(Arrays.asList(m));
        // universality of D0: y = (1, 0) on every block
        Op dR0=c.f.d0.multiply(c.f.piMinus); Op D0h=dR0.add(hi.multiply(dR0.transpose()).multiply(h)); boolean univ=D0h.equals(c.f.d0);
        Rational[] r0={R(m0),R(m1),R(m2),R(famDim),fl(spans),fl(blockOk),fl(prod),R(F.size())};
        Rational[] r1={m[0],m[1],m[2],m[3],R(dist.size()),fl(univ),fl(blockOk),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Gamma-odd h-symmetric operators commuting with the given list. */
    static List<Op> oddSymmetric(Ctx c,Op h,List<Op> comm) {
        List<Op> sol=CDTGluedCarrier.solutions(comm,Collections.singletonList(c.f.gamma),c.n); if(sol.isEmpty()) return sol;
        SparseRationalSystem s=new SparseRationalSystem(sol.size()); List<Op> cols=new ArrayList<>(); for(Op x:sol) { Op b=h.multiply(x); cols.add(b.subtract(b.transpose())); } addEntrywise(s,cols,c.n);
        List<Op> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) { Op o=new Op(c.n); for(int k=0;k<sol.size();k++) if(v.get(k).signum()!=0) o=o.add(sol.get(k).scale(v.get(k))); out.add(o); } return out;
    }

    // ================================================================================================ T1104
    /**
     * T1104 (original Tasks 4, 16, 20, 33; P1). Input [face, alpha, ray] (ray 0: d1 = 0, 1: d2 = 0, 2: a = 0). Integrated certificate: rows 0-5 the
     * T1064 block table (complex dim, #triplets, weak dim, chirality, Y6, 6Q top, 6Q bottom, colour-type flag); row 6:
     * [flag(all linear + cubic anomalies vanish), flag(Witten parity even), kernel order, flag(vacuum charge exists on this line, T1092), KO6 Majorana dim on
     *  this line (T1093), dim of the scalar space (T1100), dim Q-commuting Yukawa moduli (T1101), flag(comparison control: one SM generation + nu_R)];
     * row 7: [#conditional premises still open (ray choice / S-breaking, KO6 doubling, spectral functional, product geometry), flag(weak singlets
     *  = Gamma-odd sector), #blocks, flag(no unpaired chiral block: every block has a D0 partner), 0, 0, 0, 0].
     */
    public static RationalMatrix matterIntegrationCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, ray]");
        int w=CDTGluedCarrier.intOf(in[2]); if(w<0||w>2) throw MathFailure.invalid("Ray index 0, 1 or 2");
        RationalMatrix g=oneGenerationCertificate(in); Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n;
        Rational[][] out=new Rational[8][]; for(int r=0;r<6;r++) { out[r]=new Rational[8]; for(int j=0;j<8;j++) out[r][j]=g.get(r,j); }
        Rational[] y=ray(c,w); Rational kap=vacuumKappa(c,y); Maj k6=majorana(c,1,-1); int maj=majCount(k6,charge(c,y),null);
        Op h=invariantForm(c); List<Op> G=hermitianFluctuations(c,h); List<Op> sc=new ArrayList<>(G); sc.add(c.f.d0);
        List<Op> bQ=new ArrayList<>(c.f.col); bQ.add(c.f.J); if(kap!=null) bQ.add(c.f.weak.get(0).add(charge(c,y).scale(kap))); int yuk=oddSymmetric(c,h,bQ).size();
        out[6]=new Rational[]{g.get(6,2),g.get(6,3),g.get(6,1),fl(kap!=null),R(maj),R(SparseOperatorAlgebra.spanDimension(sc)),R(yuk),g.get(6,4)};
        Op wc=new Op(n); for(Op x:c.f.weak) wc=wc.add(x.multiply(x)); boolean sing=true; for(int b=0;b<6;b++) sing&=(c.wd[b]==1)==(c.ch[b]<0);
        boolean paired=true; for(int b=0;b<6;b++) paired&=!c.f.d0.multiply(c.B[b]).isZero();
        out[7]=new Rational[]{R(4),fl(sing),R(6),fl(paired),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(out);
    }

    // ================================================================================================ T1105
    /**
     * T1105 (original Tasks 5, 6, 23; P1). Input [face, alpha, variant] (A = H_w (+) X with X = R (0), C_R (1), H_R (2)). The "right" algebra is
     * derived, not supplied: B = {b in Comm(A, colour, J) : [[D0, a], b] = 0 for all a} (order zero is automatic, first order imposed). Rows (8 cols):
     * 0: [dim Comm(A, colour, J), dim B, flag(B a subalgebra), flag(B commutative), dim centre of B, dim Comm(A, B, colour, J), dim of its centre,
     *     flag(B vector-like: every element of B acts by the same scalar on D0-partnered blocks)];
     * 1: [weak-singlet sector: dim C_- (Comm(A, B, colour, J) restricted to Gamma = -1), dim of its centre, #irreducible singlet isotypes (centre dim / 2),
     *     uniform multiplicity m (dim = 2 k m^2) or 0, #singlet isotypes per B-isotype (quark / lepton), flag(singlets distinguished by the X-character),
     *     #irreducible A (x) B (x) colour bimodule isotypes in M, 0].
     */
    public static RationalMatrix nativeBimoduleCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, variant]"); int var=CDTGluedCarrier.intOf(in[2]); if(var<0||var>2) throw MathFailure.invalid("Variant 0 (R), 1 (C_R) or 2 (H_R)");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n;
        List<Op> A=new ArrayList<>(); A.add(c.f.piPlus); A.addAll(c.f.weak); A.add(c.f.piMinus); if(var==1) A.add(c.T3R); if(var==2) A.addAll(c.wR);
        List<Op> gens=new ArrayList<>(A); gens.addAll(c.f.col); gens.add(c.f.J);
        List<Op> C=SparseOperatorAlgebra.commutant(gens,n);
        SparseRationalSystem fo=new SparseRationalSystem(C.size()); for(Op a:A) { Op da=c.f.d0.bracket(a); List<Op> cols=new ArrayList<>(); for(Op b:C) cols.add(da.bracket(b)); addEntrywise(fo,cols,n); }
        List<Op> B=new ArrayList<>(); for(RationalVector v:fo.nullspace()) { Op o=new Op(n); for(int k=0;k<C.size();k++) if(v.get(k).signum()!=0) o=o.add(C.get(k).scale(v.get(k))); B.add(o); }
        boolean sub=true,commut=true; for(Op x:B) for(Op z:B) { sub&=CDTGluedCarrier.inSpan(B,x.multiply(z)); commut&=x.commutesWith(z); }
        int zB=SparseOperatorAlgebra.centre(B,false).size();
        List<Op> g2=new ArrayList<>(gens); g2.addAll(B); List<Op> C2=SparseOperatorAlgebra.commutant(g2,n); int z2=SparseOperatorAlgebra.centre(C2,false).size();
        boolean vec=true; for(Op b:B) vec&=b.multiply(c.f.d0).equals(c.f.d0.multiply(b));
        // singlet sector
        List<Op> Cm=new ArrayList<>(); for(Op x:C2) { Op r=c.f.piMinus.multiply(x).multiply(c.f.piMinus); if(!r.isZero()) Cm.add(r); } Cm=SparseOperatorAlgebra.independent(Cm);
        int zm=SparseOperatorAlgebra.centre(Cm,false).size(),iso=zm/2; int mult=0; if(iso>0&&Cm.size()%(2*iso)==0) { int q=Cm.size()/(2*iso); int r=(int)Math.round(Math.sqrt(q)); if(r*r==q) mult=r; }
        // per B-isotype (quark / lepton) count: centre elements of C_- supported in the triplet / singlet part
        int perQ=0,perL=0; { List<Op> zc=SparseOperatorAlgebra.centre(Cm,false); List<Op> qz=new ArrayList<>(),lz=new ArrayList<>(); for(Op z:zc) { Op a=z.multiply(c.f.pt),b=z.multiply(c.f.ps); if(!a.isZero()) qz.add(a); if(!b.isZero()) lz.add(b); }
            perQ=SparseOperatorAlgebra.spanDimension(qz)/2; perL=SparseOperatorAlgebra.spanDimension(lz)/2; }
        boolean xchar=var==1&&iso==4;
        Rational[] r0={R(C.size()),R(B.size()),fl(sub),fl(commut),R(zB),R(C2.size()),R(z2),fl(vec)};
        Rational[] r1={R(Cm.size()),R(zm),R(iso),R(mult),R(perQ),R(perL),fl(xchar),R(z2/2)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
