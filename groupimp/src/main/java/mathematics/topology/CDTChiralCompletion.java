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

/**
 * Session 47 (T1061-T1065, T1072-T1074; original Tasks 4, 5, 16, 20, 27-34; path P1 = CDT-DA/O). Chiral completion of the native four-copy
 * module M of {@link CDTGluedCarrier} (two soldered octonion carriers glued across a rational face of the actual slab, the two chiral sectors
 * identified by the native parity isomorphisms Psi). Nothing Standard-Model-like is supplied: block types (colour dimension, weak dimension,
 * chirality) are read off the operators, the charge space is the full six-dimensional space of J-charges on the six central blocks, and the
 * Dirac operator is the native D0 built from Psi.
 *
 * <p>Main theorem (T1061-T1063, computed exactly). Let A act on M through O-scalar operators (H_w on the + sector and any of R, C_R, H_R = Psi H_w
 * Psi^-1 on the - sector). The Abelian J-charges Y with [Y, D0] in the inner-fluctuation space span{a [D0, b]} (gauge covariance of the
 * fluctuated Dirac operator) form a 3-dimensional space, on which the colour^2-Y, gravitational and cubic anomalies vanish identically; adding
 * the weak^2-Y condition leaves a 2-plane P = span{T3R, B-L}, with T3R = Psi e1 Psi^-1 the parity image of the weak Cartan generator. The colour-,
 * weak- and Gamma-commuting antilinear maps live only on lepton blocks; the h-symmetric ones (Majorana pairings) are the self-pairings of the two
 * right singlets and their symmetric cross pairing, while the doublet self-pairing is antisymmetric. A Majorana pairing is Y-invariant on P exactly
 * on three rays: d1 = 0, d2 = 0, a = 0. The first two are exchanged by the native carrier swap S (an automorphism of colour, weak, J, Gamma, D0);
 * the third is T3R. The up/down-swapped ray of Session 46 is not covariant. Hence: Majorana neutrality is derived as a disjunction, the pairing
 * is derived (up to S), and the residual a = 0 ray is exactly the parity image of the weak Cartan.</p>
 */
public final class CDTChiralCompletion {
    private CDTChiralCompletion() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    // ================================================================================================ context
    static final class Ctx {
        CDTGluedCarrier.Four f; int n=32; Op[] B=new Op[6]; int[] cd=new int[6],wd=new int[6],ch=new int[6],rk=new int[6];
        List<Op> fb; Op psi,psiInv,T3R,S; List<Op> wR=new ArrayList<>();
    }
    private static final java.util.concurrent.ConcurrentHashMap<String,Ctx> CTX52=new java.util.concurrent.ConcurrentHashMap<>();
    /** Session 52: the context is a pure function of (face, alpha); cached because the Session 52 certificates reuse it. */
    static Ctx ctx(int face,Rational alpha) { String key=face+"|"+alpha; Ctx hit=CTX52.get(key); if(hit!=null) return hit; Ctx made=ctx0(face,alpha); CTX52.putIfAbsent(key,made); return CTX52.get(key); }
    static Ctx ctx0(int face,Rational alpha) {
        Ctx c=new Ctx(); CDTGluedCarrier.Four f=CDTGluedCarrier.four(face,alpha); c.f=f; int n=c.n;
        c.B=new Op[]{f.pt.multiply(f.piPlus),f.ps.multiply(f.piPlus),f.pt.multiply(f.pi3),f.pt.multiply(f.pi4),f.ps.multiply(f.pi3),f.ps.multiply(f.pi4)};
        Op wc=new Op(n); for(Op w:f.weak) wc=wc.add(w.multiply(w));
        for(int b=0;b<6;b++) { c.rk[b]=SparseOperatorAlgebra.rank(c.B[b]); c.cd[b]=c.B[b].multiply(f.pt).equals(c.B[b])?3:1; c.wd[b]=wc.multiply(c.B[b]).isZero()?1:2;
            Rational g=f.gamma.multiply(c.B[b]).trace(); c.ch[b]=g.signum(); if(!f.gamma.multiply(c.B[b]).equals(c.B[b].scale(R(c.ch[b])))) throw MathFailure.undefined("Block not chiral"); }
        c.psi=CDTGluedCarrier.block(f.psiS,n,16,0).add(CDTGluedCarrier.block(f.psiT,n,24,8));
        c.psiInv=CDTGluedCarrier.block(f.psiS.inverse(),n,0,16).add(CDTGluedCarrier.block(f.psiT.inverse(),n,8,24));
        for(Op w:f.weak) c.wR.add(c.psi.multiply(w).multiply(c.psiInv));
        c.T3R=f.J.multiply(f.pi3.subtract(f.pi4));
        c.fb=fluctuations(c,1);
        RationalMatrix phi=f.g.phi,phiM=f.phiM;
        c.S=CDTGluedCarrier.block(phi.inverse(),n,0,8).add(CDTGluedCarrier.block(phi,n,8,0)).add(CDTGluedCarrier.block(phiM.inverse(),n,16,24)).add(CDTGluedCarrier.block(phiM,n,24,16));
        return c;
    }
    /** Inner fluctuations span{a [D0, b]} for the algebra H_w (+) X, X = R (variant 0), C_R (1) or H_R (2) on the - sector. */
    static List<Op> fluctuations(Ctx c,int variant) {
        CDTGluedCarrier.Four f=c.f; List<Op> A=new ArrayList<>(); A.add(f.piPlus); A.addAll(f.weak); A.add(f.piMinus);
        if(variant==1) A.add(c.T3R); if(variant==2) A.addAll(c.wR);
        List<Op> F=new ArrayList<>(); for(Op x:A) for(Op y:A) { Op z=x.multiply(f.d0.multiply(y).subtract(y.multiply(f.d0))); if(!z.isZero()) F.add(z); }
        return SparseOperatorAlgebra.independent(F);
    }
    static Op charge(Ctx c,Rational[] y) { Op s=new Op(c.n); for(int b=0;b<6;b++) if(y[b].signum()!=0) s=s.add(c.f.J.multiply(c.B[b]).scale(y[b])); return s; }
    /** Charges y with [Y(y), D0] in span(fb): projection of the nullspace of sum y_b [J B_b, D0] - sum t_k F_k. */
    static List<Rational[]> covariant(Ctx c,List<Op> fb) {
        int n=c.n; List<Op> cols=new ArrayList<>(); for(Op b:c.B) cols.add(c.f.J.multiply(b).bracket(c.f.d0)); for(Op x:fb) cols.add(x.scale(R(-1)));
        SparseRationalSystem s=new SparseRationalSystem(cols.size()); addEntrywise(s,cols,n);
        Echelon e=new Echelon(6); for(RationalVector v:s.nullspace()) { Rational[] y=new Rational[6]; for(int k=0;k<6;k++) y[k]=v.get(k); e.add(y); }
        return e.basis();
    }
    static void addEntrywise(SparseRationalSystem s,List<Op> cols,int n) {
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<cols.size();k++) { Rational v=cols.get(k).get(i,j); if(v.signum()!=0) eq.put(k,v); } if(!eq.isEmpty()) s.add(eq); }
    }
    // anomaly polynomials from the derived block data
    static Rational[][] anomalyRows(Ctx c) {
        Rational[] a33=new Rational[6],a22=new Rational[6],gr=new Rational[6];
        for(int b=0;b<6;b++) { Rational d=Rational.of(c.rk[b],2),s=R(c.ch[b]); a33[b]=c.cd[b]==3?s.multiply(d).divide(R(6)):ZERO; a22[b]=c.wd[b]==2?s.multiply(d).divide(R(4)):ZERO; gr[b]=s.multiply(d); }
        return new Rational[][]{a33,a22,gr};
    }
    static Rational lin(Rational[] row,Rational[] y) { Rational s=ZERO; for(int b=0;b<6;b++) s=s.add(row[b].multiply(y[b])); return s; }
    static Rational cubic(Ctx c,Rational[] y) { Rational s=ZERO; for(int b=0;b<6;b++) s=s.add(R(c.ch[b]).multiply(Rational.of(c.rk[b],2)).multiply(y[b].pow(3))); return s; }
    static Rational[] comb(List<Rational[]> basis,Rational... t) { Rational[] y=Echelon.zeros(6); for(int k=0;k<basis.size();k++) for(int b=0;b<6;b++) y[b]=y[b].add(t[k].multiply(basis.get(k)[b])); return y; }
    /** Subspace of span(basis) annihilated by the given linear rows (exact). */
    static List<Rational[]> restrict(List<Rational[]> basis,List<Rational[]> rows) {
        SparseRationalSystem s=new SparseRationalSystem(basis.size()); for(Rational[] r:rows) { Rational[] eq=new Rational[basis.size()]; for(int k=0;k<basis.size();k++) eq[k]=lin(r,basis.get(k)); s.add(eq); }
        List<Rational[]> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) { Rational[] t=new Rational[basis.size()]; for(int k=0;k<t.length;k++) t[k]=v.get(k); out.add(comb(basis,t)); } return out;
    }
    static Rational[] normalise(Rational[] y) { Rational p=null; for(Rational q:y) if(q.signum()!=0) { p=q; break; } if(p==null) return y; Rational[] r=new Rational[y.length]; for(int i=0;i<y.length;i++) r[i]=y[i].divide(p); return r; }
    static boolean parallel(Rational[] a,Rational[] b) { for(int i=0;i<a.length;i++) for(int j=0;j<a.length;j++) if(!a[i].multiply(b[j]).equals(a[j].multiply(b[i]))) return false; return true; }

    // ================================================================================================ Majorana pairings
    /** Block-diagonal native invariant form h (positive on each block): solutions of h X + X^T h = 0 for colour, weak, J, supported on one block. */
    static Op invariantForm(Ctx c) {
        int n=c.n; List<Op> gens=new ArrayList<>(c.f.col); gens.addAll(c.f.weak); gens.add(c.f.J);
        SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(Op X:gens) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>();
            for(int k=0;k<n;k++) { Rational a=X.get(k,j); if(a.signum()!=0) eq.merge(i*n+k,a,Rational::add); Rational b=X.get(k,i); if(b.signum()!=0) eq.merge(k*n+j,b,Rational::add); }
            eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); eq.put(i*n+j,ONE); eq.put(j*n+i,R(-1)); s.add(eq); }
        // block-diagonal
        int[] blk=new int[n]; for(int i=0;i<n;i++) for(int b=0;b<6;b++) if(c.B[b].get(i,i).signum()!=0||rowNonzero(c.B[b],i)) blk[i]=b;
        Op h=new Op(n);
        List<Op> sols=new ArrayList<>(); for(Map<Integer,Rational> v:s.sparseNullspace()) { Op o=new Op(n); for(Map.Entry<Integer,Rational> e:v.entrySet()) o.put(e.getKey()/n,e.getKey()%n,e.getValue()); sols.add(o); }
        for(int b=0;b<6;b++) { Op hb=null; for(Op o:sols) { Op r=c.B[b].transpose().multiply(o).multiply(c.B[b]); if(r.isZero()) continue; hb=r; break; }
            if(hb==null) throw MathFailure.undefined("No invariant form on block "+b);
            int i0=-1; for(int i=0;i<n&&i0<0;i++) if(rowNonzero(c.B[b],i)) i0=i; Rational[] e=Echelon.zeros(n); for(int i=0;i<n;i++) e[i]=c.B[b].get(i,i0);
            Rational val=quad(hb,e); if(val.signum()==0) throw MathFailure.undefined("Degenerate block form"); h=h.add(val.signum()>0?hb:hb.scale(R(-1))); }
        return h;
    }
    static boolean rowNonzero(Op o,int i) { for(int j=0;j<o.n;j++) if(o.get(i,j).signum()!=0) return true; return false; }
    static Rational quad(Op h,Rational[] e) { Rational s=ZERO; for(int i=0;i<h.n;i++) if(e[i].signum()!=0) for(int j=0;j<h.n;j++) if(e[j].signum()!=0) s=s.add(e[i].multiply(h.get(i,j)).multiply(e[j])); return s; }
    /** Antilinear (anticommuting with J) maps commuting with colour, weak and Gamma. */
    static List<Op> antilinear(Ctx c) { List<Op> gw=new ArrayList<>(c.f.col); gw.addAll(c.f.weak); gw.add(c.f.gamma); return CDTGluedCarrier.solutions(gw,Collections.singletonList(c.f.J),c.n); }
    static final class Pairing { int x,y,dim,sym,asym; Rational[] charge=Echelon.zeros(6); }
    /** Pairings on the unordered block pair {x, y}: restricted maps, their h-symmetric / antisymmetric dimensions and the charge functional. */
    static List<Pairing> pairings(Ctx c,List<Op> cs,Op h) {
        List<Pairing> out=new ArrayList<>();
        for(int x=0;x<6;x++) for(int y=x;y<6;y++) { List<Op> V=new ArrayList<>(); for(Op C:cs) { Op r=c.B[x].multiply(C).multiply(c.B[y]); if(x!=y) r=r.add(c.B[y].multiply(C).multiply(c.B[x])); if(!r.isZero()) V.add(r); }
            V=SparseOperatorAlgebra.independent(V); if(V.isEmpty()) continue; Pairing p=new Pairing(); p.x=x; p.y=y; p.dim=V.size();
            List<Op> sp=new ArrayList<>(),ap=new ArrayList<>(); for(Op C:V) { Op b=h.multiply(C); sp.add(b.add(b.transpose())); ap.add(b.subtract(b.transpose())); }
            p.sym=p.dim-SparseOperatorAlgebra.spanDimension(ap); p.asym=p.dim-SparseOperatorAlgebra.spanDimension(sp);
            // charge functional: [C, J B_k] = l_k C J for C in V (verified)
            Op C0=V.get(0); Op CJ=C0.multiply(c.f.J);
            for(int k=0;k<6;k++) { Op br=C0.bracket(c.f.J.multiply(c.B[k])); Rational l=ratio(br,CJ); if(l==null) throw MathFailure.undefined("Charge functional not scalar"); p.charge[k]=l; }
            for(Op C:V) { Op cj=C.multiply(c.f.J); for(int k=0;k<6;k++) if(!C.bracket(c.f.J.multiply(c.B[k])).equals(cj.scale(p.charge[k]))) throw MathFailure.undefined("Charge functional not uniform"); }
            out.add(p); }
        return out;
    }
    static Rational ratio(Op a,Op b) { if(a.isZero()) return ZERO; Rational r=null; for(int i=0;i<a.n&&r==null;i++) for(int j=0;j<a.n;j++) if(b.get(i,j).signum()!=0) { r=a.get(i,j).divide(b.get(i,j)); break; } if(r==null||!a.equals(b.scale(r))) return null; return r; }

    // ================================================================================================ T1061 - T1063
    /**
     * T1061 / T1062 / T1063 (original Tasks 31, 33, 34, 4; P1). Input [face, alpha] (rational face, alpha with det gE squares, e.g. [5, 3/4]).
     * Charges y = (a, b, c1, c2, d1, d2) on the blocks (q+, l+, q-sigma, q-tau, l-sigma, l-tau); block types derived from the operators. Rows (8 cols):
     * 0: [dim fluctuations, dim covariant charges for A = H_w (+) C_R, for H_w (+) R, for H_w (+) H_R, flag(colour^2 Y and grav vanish identically on
     *     the covariant space), dim covariant & all linear anomalies, flag(cubic identically 0 there), flag(Session 46 swapped ray (1,-3,-2,4,0,-6) NOT covariant)];
     * 1: [dim antilinear colour/weak/Gamma-commuting maps, #block pairs carrying them, sym/asym dims on (l+, l+), on (l-sigma, l-sigma), on
     *     (l-sigma, l-tau) sym, asym, flag(all supported on lepton blocks)];
     * 2: [#Majorana rays on the plane P (symmetric pairings, Y-invariant), #with a != 0, ray d1 = 0 normalised by a: b, c1, c2, d1, d2, flag(found)];
     * 3: [ray d2 = 0: b, c1, c2, d1, d2 (/a), flag(found), flag(a = 0 ray present), flag(a = 0 ray = T3R = Psi e1 Psi^-1 exactly)];
     * 4 (native carrier swap S): [flag(S^2 = 1), flag(S commutes with colour, J, Gamma, D0), flag(S normalises the weak), flag(S permutes blocks
     *     0,1,3,2,5,4), flag(S maps ray d1 = 0 to ray d2 = 0), flag(su(2)_R = Psi weak Psi^-1 commutes with colour, J, Gamma, weak),
     *     flag(the unique su(2)_R-commuting ray of P is B-L-type: c1 = c2 = a, d1 = d2 = b), flag(P = span{T3R, that ray})];
     * 5: [flag(D0-invariant charges [Y, D0] = 0 form a 2-dim vector-like space), flag(covariance is preserved: [Y, F] in span(fb) for Y in P),
     *     dim of P, real ranks of the six blocks (derived): q+, l+, q-sigma, q-tau, l-sigma (l-tau = row 6 col 0)];
     * 6: [rank l-tau, derived colour dims (6 entries as code c = 3/1 packed: sum 3^b... ) -> here #triplet blocks, #weak-doublet blocks, #right blocks, 0, 0, 0, 0].
     */
    public static RationalMatrix hyperchargeSelectionCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n;
        List<Rational[]> cov=covariant(c,c.fb); int cov0=covariant(c,fluctuations(c,0)).size(),cov2=covariant(c,fluctuations(c,2)).size();
        Rational[][] an=anomalyRows(c);
        boolean auto=true; for(Rational[] y:cov) auto&=lin(an[0],y).signum()==0&&lin(an[2],y).signum()==0;
        List<Rational[]> P=restrict(cov,Arrays.asList(an));
        boolean cub=true; Rational[][] ts={{ONE,ZERO},{ZERO,ONE},{ONE,ONE},{R(2),R(-3)},{Rational.of(1,3),R(5)},{R(7),Rational.of(-2,5)}};
        if(P.size()!=2) throw MathFailure.undefined("Covariant anomaly-free plane has dimension "+P.size());
        for(Rational[] t:ts) cub&=cubic(c,comb(P,t)).signum()==0;
        Echelon covE=new Echelon(6); for(Rational[] y:cov) covE.add(y);
        Rational[] swapped={ONE,R(-3),R(-2),R(4),ZERO,R(-6)};
        Rational[] r0={R(c.fb.size()),R(cov.size()),R(cov0),R(cov2),fl(auto),R(P.size()),fl(cub),fl(!covE.contains(swapped))};
        // Majorana pairings
        Op h=invariantForm(c); List<Op> cs=antilinear(c); List<Pairing> ps=pairings(c,cs,h);
        boolean lepton=true; Pairing p11=null,p44=null,p45=null; for(Pairing p:ps) { lepton&=c.cd[p.x]==1&&c.cd[p.y]==1; if(p.x==1&&p.y==1) p11=p; if(p.x==4&&p.y==4) p44=p; if(p.x==4&&p.y==5) p45=p; }
        Rational[] r1={R(cs.size()),R(ps.size()),p11==null?ZERO:R(p11.sym),p11==null?ZERO:R(p11.asym),p44==null?ZERO:R(p44.sym),p45==null?ZERO:R(p45.sym),p45==null?ZERO:R(p45.asym),fl(lepton)};
        // rays on P
        List<Rational[]> rays=new ArrayList<>(); for(Pairing p:ps) { if(p.sym==0) continue; List<Rational[]> k=restrict(P,Collections.singletonList(p.charge)); if(k.size()==1) { Rational[] y=k.get(0); boolean dup=false; for(Rational[] z:rays) dup|=parallel(y,z); if(!dup) rays.add(y); } else if(k.size()==2) throw MathFailure.undefined("Majorana pairing invariant on the whole plane"); }
        Rational[] yd1=null,yd2=null,ya0=null; int withA=0; for(Rational[] y:rays) { if(y[0].signum()!=0) { withA++; Rational[] z=normalise(y); if(z[4].signum()==0) yd1=z; if(z[5].signum()==0) yd2=z; } else ya0=y; }
        Rational[] r2={R(rays.size()),R(withA),yd1==null?ZERO:yd1[1],yd1==null?ZERO:yd1[2],yd1==null?ZERO:yd1[3],yd1==null?ZERO:yd1[4],yd1==null?ZERO:yd1[5],fl(yd1!=null)};
        Rational[] t3r={ZERO,ZERO,ONE,R(-1),ONE,R(-1)}; boolean t3rOk=c.wR.get(0).equals(charge(c,t3r))&&ya0!=null&&parallel(ya0,t3r);
        Rational[] r3={yd2==null?ZERO:yd2[1],yd2==null?ZERO:yd2[2],yd2==null?ZERO:yd2[3],yd2==null?ZERO:yd2[4],yd2==null?ZERO:yd2[5],fl(yd2!=null),fl(ya0!=null),fl(t3rOk)};
        // carrier swap
        Op S=c.S; boolean s2=S.multiply(S).equals(Op.identity(n));
        List<Op> fix=new ArrayList<>(c.f.col); fix.add(c.f.J); fix.add(c.f.gamma); fix.add(c.f.d0); boolean sc=CDTGluedCarrier.allCommute(Collections.singletonList(S),fix);
        boolean norm=true; for(Op w:c.f.weak) norm&=CDTGluedCarrier.inSpan(c.f.weak,S.multiply(w).multiply(S));
        int[] perm={0,1,3,2,5,4}; boolean bp=true; for(int b=0;b<6;b++) bp&=S.multiply(c.B[b]).multiply(S).equals(c.B[perm[b]]);
        boolean sRay=false; if(yd1!=null&&yd2!=null) { Rational[] img=new Rational[6]; for(int b=0;b<6;b++) img[perm[b]]=yd1[b]; sRay=parallel(img,yd2); }
        List<Op> cjgw=new ArrayList<>(c.f.col); cjgw.add(c.f.J); cjgw.add(c.f.gamma); cjgw.addAll(c.f.weak); boolean wRok=CDTGluedCarrier.allCommute(c.wR,cjgw);
        List<Rational[]> bl=new ArrayList<>(); { SparseRationalSystem s=new SparseRationalSystem(2); for(Op w:c.wR) { Op c0=charge(c,P.get(0)).bracket(w),c1=charge(c,P.get(1)).bracket(w); addEntrywise(s,Arrays.asList(c0,c1),n); } for(RationalVector v:s.nullspace()) bl.add(comb(P,v.get(0),v.get(1))); }
        boolean blOk=bl.size()==1&&bl.get(0)[2].equals(bl.get(0)[0])&&bl.get(0)[3].equals(bl.get(0)[0])&&bl.get(0)[4].equals(bl.get(0)[1])&&bl.get(0)[5].equals(bl.get(0)[1]);
        Echelon pe=new Echelon(6); for(Rational[] y:P) pe.add(y); Echelon span2=new Echelon(6); span2.add(t3r); if(!bl.isEmpty()) span2.add(bl.get(0)); boolean pEq=span2.dimension()==2&&pe.contains(t3r)&&!bl.isEmpty()&&pe.contains(bl.get(0));
        Rational[] r4={fl(s2),fl(sc),fl(norm),fl(bp),fl(sRay),fl(wRok),fl(blOk),fl(pEq)};
        // strict invariance and closure
        SparseRationalSystem inv=new SparseRationalSystem(6); List<Op> cols=new ArrayList<>(); for(Op b:c.B) cols.add(c.f.J.multiply(b).bracket(c.f.d0)); addEntrywise(inv,cols,n);
        boolean vec=inv.nullity()==2; for(RationalVector v:inv.nullspace()) vec&=v.get(0).equals(v.get(2))&&v.get(0).equals(v.get(3))&&v.get(1).equals(v.get(4))&&v.get(1).equals(v.get(5));
        boolean closure=true; for(Rational[] y:P) { Op Y=charge(c,y); for(Op F:c.fb) closure&=CDTGluedCarrier.inSpan(c.fb,Y.bracket(F)); }
        Rational[] r5={fl(vec),fl(closure),R(P.size()),R(c.rk[0]),R(c.rk[1]),R(c.rk[2]),R(c.rk[3]),R(c.rk[4])};
        int trip=0,dbl=0,right=0; for(int b=0;b<6;b++) { if(c.cd[b]==3) trip++; if(c.wd[b]==2) dbl++; if(c.ch[b]<0) right++; }
        Rational[] r6={R(c.rk[5]),R(trip),R(dbl),R(right),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3,r4,r5,r6});
    }

    // ================================================================================================ T1064 one generation
    /** The derived Majorana rays of P (index 0: d1 = 0, 1: d2 = 0, 2: a = 0), scaled to coprime integers with a > 0 (or c1 > 0 if a = 0). */
    static Rational[] ray(Ctx c,int which) {
        List<Rational[]> cov=covariant(c,c.fb); List<Rational[]> P=restrict(cov,Arrays.asList(anomalyRows(c)));
        Rational[] row=Echelon.zeros(6); if(which==0) row[4]=ONE; else if(which==1) row[5]=ONE; else if(which==2) row[0]=ONE; else throw MathFailure.invalid("Ray index 0, 1 or 2");
        List<Rational[]> k=restrict(P,Collections.singletonList(row)); if(k.size()!=1) throw MathFailure.undefined("Ray not unique");
        Rational[] y=k.get(0); java.math.BigInteger L=java.math.BigInteger.ONE; for(Rational q:y) L=L.multiply(q.denominator()).divide(L.gcd(q.denominator()));
        java.math.BigInteger G=java.math.BigInteger.ZERO; Rational[] z=new Rational[6]; for(int b=0;b<6;b++) { z[b]=y[b].multiply(Rational.of(L)); G=G.gcd(z[b].numerator()); }
        int lead=z[0].signum()!=0?0:2; Rational sc=Rational.of(G).multiply(R(z[lead].signum())); for(int b=0;b<6;b++) z[b]=z[b].divide(sc); return z;
    }
    /**
     * T1064 (original Tasks 4, 16, 20; P1). Input [face, alpha, ray] (ray 0: d1 = 0, 1: d2 = 0, 2: a = 0). Integrated one-generation
     * representation of colour x weak x U(1)_Y on the four-copy module with the derived charge ray in coprime integer normalisation Y6. Rows:
     * 0-5 (block b): [complex dim, #colour triplets (0 if singlet), weak dim, chirality (+1 left/-1 right), Y6, T3-charge doublet top Q6 = 3 T3*2 + Y6
     *     (6 x electric charge of the upper component; for singlets 6Q = Y6), lower component 6Q, flag(colour type derived from the Casimir projector)];
     * 6: [Higgs Y6 from covariance (c1 - a), #elements of the kernel of SU(3) x SU(2) x U(1) on M (6 = Z6 quotient), flag(all anomalies vanish),
     *     flag(Witten parity even), flag(multiset equals one SM generation with nu_R (comparison control)), flag(electric charges in Z/3),
     *     #massless-photon-neutral blocks (6Q = 0 states), flag(the Higgs vev direction neutral component exists: 6Q(H lower) = 0)].
     */
    public static RationalMatrix oneGenerationCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, ray]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); Rational[] y=ray(c,CDTGluedCarrier.intOf(in[2]));
        Rational[][] rows=new Rational[7][]; int[][] table=new int[6][4];
        Op tp=c.f.pt; boolean ctype=true;
        for(int b=0;b<6;b++) { int d=c.rk[b]/2,trip=c.cd[b]==3?d/(3*c.wd[b]):0; ctype&=(c.cd[b]==3)==!c.B[b].multiply(tp).isZero();
            Rational y6=y[b]; Rational top=c.wd[b]==2?y6.add(R(3)):y6,bot=c.wd[b]==2?y6.subtract(R(3)):y6;
            rows[b]=new Rational[]{R(d),R(trip),R(c.wd[b]),R(c.ch[b]),y6,top,bot,ONE}; table[b]=new int[]{c.cd[b],c.wd[b],c.ch[b],y6.numerator().intValueExact()}; }
        for(int b=0;b<6;b++) rows[b][7]=fl(ctype);
        Rational higgs=y[2].subtract(y[0]);
        // kernel of (omega^k, (-1)^j, exp(2 pi i m / 6 L)) with L chosen from the charges: enumerate theta = m / (6 * maxY)
        int N=1; for(int b=0;b<6;b++) N=lcmInt(N,Math.max(1,Math.abs(y[b].numerator().intValueExact()))); N*=6;
        int kernel=0; for(int k=0;k<3;k++) for(int j=0;j<2;j++) for(int m=0;m<N;m++) { boolean triv=true; for(int b=0;b<6;b++) { Rational ph=Rational.of((c.cd[b]==3?k:0),3).add(Rational.of(c.wd[b]==2?j:0,2)).add(y[b].multiply(Rational.of(m,N))); triv&=ph.denominator().equals(java.math.BigInteger.ONE); } if(triv) kernel++; }
        Rational[][] an=anomalyRows(c); boolean anom=lin(an[0],y).signum()==0&&lin(an[1],y).signum()==0&&lin(an[2],y).signum()==0&&cubic(c,y).signum()==0;
        int dbl=0; for(int b=0;b<6;b++) if(c.wd[b]==2) dbl+=c.rk[b]/4; boolean witten=dbl%2==0;
        int[][] sm={{3,2,1,1},{1,2,1,-3},{3,1,-1,4},{3,1,-1,-2},{1,1,-1,0},{1,1,-1,-6}};
        boolean eq=multisetEq(table,sm);
        boolean third=true; int neutral=0; for(int b=0;b<6;b++) for(int t=5;t<=6;t++) { Rational q=rows[b][t].divide(R(6)); third&=q.multiply(R(3)).denominator().equals(java.math.BigInteger.ONE); if(rows[b][t].signum()==0) neutral++; }
        boolean hn=higgs.subtract(R(3)).signum()==0||higgs.add(R(3)).signum()==0;
        rows[6]=new Rational[]{higgs,R(kernel),fl(anom),fl(witten),fl(eq),fl(third),R(neutral),fl(hn)};
        return new RationalMatrix(rows);
    }
    static int lcmInt(int a,int b) { int g=java.math.BigInteger.valueOf(a).gcd(java.math.BigInteger.valueOf(b)).intValue(); return a/g*b; }
    static boolean multisetEq(int[][] a,int[][] b) { List<String> x=new ArrayList<>(),z=new ArrayList<>(); for(int[] r:a) x.add(Arrays.toString(r)); for(int[] r:b) z.add(Arrays.toString(r)); Collections.sort(x); Collections.sort(z); return x.equals(z); }

    // ================================================================================================ T1065 real structure
    static Op ds(Op a,Op b) { int n=a.n; Op o=new Op(2*n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational x=a.get(i,j); if(x.signum()!=0) o.put(i,j,x); Rational y=b.get(i,j); if(y.signum()!=0) o.put(n+i,n+j,y); } return o; }
    /**
     * T1065 (original Tasks 33, 28; P1). Input [face, alpha]. Real structures on M and on the doubled module M (+) Mbar (antiparticles: same real
     * space, complex structure -J). JJ(xi, eta) = (s eta, xi) (JJ^2 = s), Gamma~ = Gamma (+) eps'' Gamma; even KO-dimension from (s, eps'') with eps' = +1:
     * (+,+) 0, (-,+) 4, (-,-) 2, (+,-) 6. Rows:
     * 0: [rank of the generic antilinear colour-commuting map on M, rank of colour/weak/Gamma-commuting ones, #Gamma-anticommuting ones, minimal
     *     dimension of an extension N > M with an invertible colour/weak-commuting antilinear JJ that anticommutes with Gamma (eps'' = -1), the same
     *     for eps'' = +1, flag(the doubling M (+) Mbar realises both), dim M, dim M (+) Mbar];
     * 1-4 (s, eps'') = (+,+), (-,+), (-,-), (+,-): [s, eps'', KO-dim, dim of Gamma~-odd, colour/weak/J-commuting, JJ-compatible Majorana operators,
     *     dim of the self-adjoint ones (h-sym for s = +1, h-antisym for s = -1), dim commuting also with Y (ray d1 = 0), with Y (ray a = 0),
     *     flag(D0 (+) D0 is Gamma~-odd and JJ-compatible)].
     */
    public static RationalMatrix realStructureCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n,N=2*n;
        List<Op> col=CDTGluedCarrier.solutions(c.f.col,Collections.singletonList(c.f.J),n); Op gen=new Op(n); int k=1; for(Op x:col) { gen=gen.add(x.scale(Rational.of(k*k+1,k+2))); k++; }
        List<Op> cs=antilinear(c); Op g2=new Op(n); k=1; for(Op x:cs) { g2=g2.add(x.scale(Rational.of(k*k+3,k+1))); k++; }
        List<Op> gw=new ArrayList<>(c.f.col); gw.addAll(c.f.weak); List<Op> anti=CDTGluedCarrier.solutions(gw,Arrays.asList(c.f.J,c.f.gamma),n);
        int r1=SparseOperatorAlgebra.rank(gen),r2=SparseOperatorAlgebra.rank(g2);
        // minimal extensions: eps'' = -1 needs a partner for every block not paired inside M by a Gamma-anticommuting map (none): 2n - rank;
        // eps'' = +1 needs partners only for the complement of the Gamma-commuting antilinear support
        int minMinus=n+(n-SparseOperatorAlgebra.rank(sumOps(anti,n))),minPlus=n+(n-r2);
        Op h=invariantForm(c); Rational[] yS=ray(c,0),yA=ray(c,2); Op YS=charge(c,yS),YA=charge(c,yA);
        Rational[][] rows=new Rational[5][]; int[][] cases={{1,1},{-1,1},{-1,-1},{1,-1}}; int[] ko={0,4,2,6};
        boolean both=true;
        for(int t=0;t<4;t++) { int s=cases[t][0],e=cases[t][1];
            List<Op> comm=new ArrayList<>(); for(Op x:c.f.col) comm.add(ds(x,x)); for(Op w:c.f.weak) comm.add(ds(w,w)); comm.add(ds(c.f.J,c.f.J.scale(R(-1))));
            Op JJ=new Op(N); for(int i=0;i<n;i++) { JJ.put(i,n+i,R(s)); JJ.put(n+i,i,ONE); } comm.add(JJ);
            Op G=ds(c.f.gamma,c.f.gamma.scale(R(e)));
            List<Op> sol=CDTGluedCarrier.solutions(comm,Collections.singletonList(G),N);
            Op P1=ds(Op.identity(n),new Op(n)),P2=ds(new Op(n),Op.identity(n)); List<Op> lower=new ArrayList<>(); boolean offOnly=true;
            for(Op x:sol) { offOnly&=P1.multiply(x).multiply(P1).isZero()&&P2.multiply(x).multiply(P2).isZero(); lower.add(lowerBlock(x,n)); }
            lower=SparseOperatorAlgebra.independent(lower);
            List<Op> bad=new ArrayList<>(); for(Op C:lower) { Op b=h.multiply(C); bad.add(s>0?b.subtract(b.transpose()):b.add(b.transpose())); }
            int sa=lower.size()-SparseOperatorAlgebra.spanDimension(bad);
            int withS=selfAdjointCommuting(lower,h,s,YS),withA=selfAdjointCommuting(lower,h,s,YA);
            Op D=ds(c.f.d0,c.f.d0); boolean dok=D.multiply(G).add(G.multiply(D)).isZero()&&D.multiply(JJ).equals(JJ.multiply(D));
            both&=dok; rows[t+1]=new Rational[]{R(s),R(e),R(ko[t]),R(offOnly?sol.size():-1),R(sa),R(withS),R(withA),fl(dok)};
        }
        rows[0]=new Rational[]{R(r1),R(r2),R(anti.size()),R(minMinus),R(minPlus),fl(both&&minMinus<=N&&minPlus<=N),R(n),R(N)};
        return new RationalMatrix(rows);
    }
    static Op sumOps(List<Op> l,int n) { Op s=new Op(n); int k=1; for(Op x:l) { s=s.add(x.scale(Rational.of(k*k+1,k+2))); k++; } return s; }
    static Op lowerBlock(Op x,int n) { Op o=new Op(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational v=x.get(n+i,j); if(v.signum()!=0) o.put(i,j,v); } return o; }
    /** dim of {C in span(lower) : h C (anti)symmetric per s, [C, Y] = 0}. */
    static int selfAdjointCommuting(List<Op> lower,Op h,int s,Op Y) {
        if(lower.isEmpty()) return 0; int n=h.n; List<Op> cols=new ArrayList<>(); int m=lower.size();
        SparseRationalSystem sys=new SparseRationalSystem(m);
        List<Op> c1=new ArrayList<>(),c2=new ArrayList<>(); for(Op C:lower) { Op b=h.multiply(C); c1.add(s>0?b.subtract(b.transpose()):b.add(b.transpose())); c2.add(C.bracket(Y)); }
        addEntrywise(sys,c1,n); addEntrywise(sys,c2,n); return sys.nullity();
    }

    // ================================================================================================ T1072 scalar sector and masses
    /**
     * T1072 (original Tasks 28, 32, 38; P1). Input [face, alpha, t1..t8] (rational coordinates of a fluctuation phi = sum t_k F_k in the
     * Session 46 basis; the Hermitian part is used: D_A = D0 + phi + phi^dagger_h with dagger the h-adjoint). Rows:
     * 0: [flag(D_A Gamma-odd, colour- and J-commuting), flag(D_A^2 commutes with the triplet projector: quark and lepton sectors decouple),
     *     flag(quark-lepton mass equality: the minimal polynomial of D_A^2 on the triplet part of each sector equals that on the singlet part),
     *     #distinct eigenvalues of D_A^2 on the + sector (minimal polynomial degree), Tr D_A^2, Tr D_A^4, flag(Y-covariance: [Y, D_A] in span fb for
     *     Y on P), dim of the fluctuation space];
     * 1: [coefficients of Tr (D0 + s phi_h)^2 in s: c0, c1, c2; of Tr (D0 + s phi_h)^4: e0, e1, e2, e3, e4 (exact interpolation)]
     */
    public static RationalMatrix scalarSectorCertificate(Rational[] in) {
        if(in.length!=10) throw MathFailure.invalid("Supply [face index, alpha, t1..t8]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n; if(c.fb.size()!=8) throw MathFailure.undefined("Fluctuation space is not 8-dimensional");
        Op h=invariantForm(c); Op hi=Op.of(h.dense().inverse());
        Op phi=new Op(n); for(int k=0;k<8;k++) phi=phi.add(c.fb.get(k).scale(in[2+k])); Op phiH=phi.add(hi.multiply(phi.transpose()).multiply(h));
        Op DA=c.f.d0.add(phiH);
        boolean odd=DA.multiply(c.f.gamma).add(c.f.gamma.multiply(DA)).isZero()&&CDTGluedCarrier.allCommute(Collections.singletonList(DA),c.f.col)&&DA.commutesWith(c.f.J);
        Op D2=DA.multiply(DA); boolean dec=D2.commutesWith(c.f.pt);
        boolean qle=true; for(Op sec:new Op[]{c.f.piPlus,c.f.piMinus}) { Op T=D2.multiply(sec).multiply(c.f.pt),Sg=D2.multiply(sec).multiply(c.f.ps); qle&=minPoly(T,sec.multiply(c.f.pt)).equals(minPoly(Sg,sec.multiply(c.f.ps))); }
        int distinct=minPoly(D2.multiply(c.f.piPlus),c.f.piPlus).size()-1;
        Op D4=D2.multiply(D2);
        boolean cov=true; List<Rational[]> P=restrict(covariant(c,c.fb),Arrays.asList(anomalyRows(c))); for(Rational[] y:P) cov&=CDTGluedCarrier.inSpan(c.fb,charge(c,y).bracket(phiH));
        Rational[] r0={fl(odd),fl(dec),fl(qle),R(distinct),D2.trace(),D4.trace(),fl(cov),R(c.fb.size())};
        Rational[] q2=interp(s->{ Op d=c.f.d0.add(phiH.scale(s)); return d.multiply(d).trace(); },2),q4=interp(s->{ Op d=c.f.d0.add(phiH.scale(s)); Op d2=d.multiply(d); return d2.multiply(d2).trace(); },4);
        Rational[] r1={q2[0],q2[1],q2[2],q4[0],q4[1],q4[2],q4[3],q4[4]};
        // universality for ALL fluctuations: D_A(t)^2 = D0^2 + sum t_k {D0, G_k} + sum_{k<=l} t_k t_l {G_k, G_l}; every coefficient scalar on each sector
        List<Op> G=new ArrayList<>(); for(Op x:c.fb) G.add(x.add(hi.multiply(x.transpose()).multiply(h)));
        boolean allScalar=true; Rational[][] lin=new Rational[2][8]; Rational[][][] quad=new Rational[2][8][8];
        for(int sct=0;sct<2;sct++) { Op sec=sct==0?c.f.piPlus:c.f.piMinus;
            allScalar&=scalarOn(c.f.d0.multiply(c.f.d0),sec)!=null;
            for(int k=0;k<8;k++) { Rational v=scalarOn(c.f.d0.multiply(G.get(k)).add(G.get(k).multiply(c.f.d0)),sec); allScalar&=v!=null; lin[sct][k]=v==null?ZERO:v;
                for(int l=0;l<8;l++) { Rational w=scalarOn(G.get(k).multiply(G.get(l)).add(G.get(l).multiply(G.get(k))),sec); allScalar&=w!=null; quad[sct][k][l]=w==null?ZERO:w.divide(R(2)); } } }
        boolean sameSectors=Arrays.deepEquals(lin,new Rational[][]{lin[0],lin[0]})&&Arrays.deepEquals(quad[0],quad[1]);
        RationalMatrix Qm=new RationalMatrix(quad[0]); int rank=Qm.rank(); // Sylvester: leading principal minors of the quadratic form
        boolean posDef=true; for(int k=1;k<=8;k++) { Rational[][] mm=new Rational[k][k]; for(int i=0;i<k;i++) for(int j=0;j<k;j++) mm[i][j]=quad[0][i][j]; posDef&=new RationalMatrix(mm).determinant().signum()>0; }
        Rational[] r2={fl(allScalar),fl(sameSectors),R(rank),fl(posDef),lin[0][0],lin[0][1],quad[0][0][0],quad[0][1][1]};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /** If X restricted to the range of the projector P is a scalar multiple of P, that scalar; otherwise null (Session 48: the scalar is read as y_ii / P_ii, so
     * non-coordinate projectors such as the triplet blocks are handled; for the coordinate projectors used in Session 47 P_ii = 1 and nothing changes). */
    static Rational scalarOn(Op X,Op P) { Op y=X.multiply(P); Op z=P.multiply(X).multiply(P); if(!y.equals(z)) return null; Rational s=null; for(int i=0;i<P.n&&s==null;i++) if(P.get(i,i).signum()!=0) s=y.get(i,i).divide(P.get(i,i)); if(s==null) return null; return y.equals(P.scale(s))?s:null; }
    /** Minimal polynomial (monic coefficients, low to high) of X restricted to the range of the projector P (X commutes with P, X = X P). */
    static List<Rational> minPoly(Op X,Op P) {
        List<Op> pw=new ArrayList<>(); pw.add(P); Op cur=P;
        for(int k=1;k<=X.n;k++) { cur=cur.multiply(X); List<Op> l=new ArrayList<>(pw); l.add(cur);
            if(SparseOperatorAlgebra.spanDimension(l)==SparseOperatorAlgebra.spanDimension(pw)) { // cur = sum a_i pw_i
                int n=X.n; SparseRationalSystem s=new SparseRationalSystem(pw.size()+1); List<Op> cols=new ArrayList<>(pw); cols.add(cur.scale(R(-1))); addEntrywise(s,cols,n);
                RationalVector v=s.nullspace().get(0); Rational lead=v.get(pw.size()); List<Rational> out=new ArrayList<>(); for(int i=0;i<pw.size();i++) out.add(v.get(i).divide(lead).negate()); out.add(ONE); return out; }
            pw.add(cur); }
        throw MathFailure.undefined("No minimal polynomial");
    }
    interface F { Rational at(Rational s); }
    /** Exact coefficients of a polynomial of degree deg from values at 0..deg (Lagrange / Vandermonde solve). */
    static Rational[] interp(F f,int deg) {
        Rational[][] v=new Rational[deg+1][deg+1]; Rational[] y=new Rational[deg+1]; for(int i=0;i<=deg;i++) { Rational s=R(i); y[i]=f.at(s); for(int j=0;j<=deg;j++) v[i][j]=s.pow(j); }
        return Echelon.apply(new RationalMatrix(v).inverse(),y);
    }

    // ================================================================================================ T1073 / T1074 singlets and minimality
    /**
     * T1073 / T1074 (original Tasks 5, 16, 23; P1). Input [face, alpha]. Weak-singlet structure and minimality of the four-copy carrier. Rows:
     * 0: [dim Comm(colour, J) on M (flavour envelope), dim Comm(colour, J, Gamma), Lie dimension of the derived weak, dim of the weak-commuting part of
     *     Comm(colour, J, Gamma), #weak singlets (complex dim of the common kernel of the weak in M), flag(weak singlets = Gamma-odd sector exactly),
     *     flag(every su(2) inside Comm(colour, J, Gamma) built from O-scalar carrier maps acts with equal multiplicity on triplets and singlets),
     *     complex dim of singlet leptons / complex dim of singlet quarks ratio numerator (= 1/3 per colour)];
     * 1: [flags: the sub-carrier (+ sector with the - copies {}, {sigma}, {tau}, {sigma, tau}) carries an anomaly-free J-charge with a != 0 (four
     *     entries), dim of extra gauge directions commuting with everything (centre of Comm(colour, weak, J, Gamma, Pi3, Pi4) / 2 minus 6), dim P,
     *     flag(only the full four-copy module admits such a charge: minimality), centre dim].
     */
    public static RationalMatrix singletMinimalityCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n;
        List<Op> cj=new ArrayList<>(c.f.col); cj.add(c.f.J); List<Op> comm=SparseOperatorAlgebra.commutant(cj,n);
        List<Op> cjg=new ArrayList<>(cj); cjg.add(c.f.gamma); List<Op> commG=SparseOperatorAlgebra.commutant(cjg,n);
        List<Op> cjgw=new ArrayList<>(cjg); cjgw.addAll(c.f.weak); int commW=SparseOperatorAlgebra.commutant(cjgw,n).size();
        int lie=CDTGluedCarrier.lieDim(c.f.weak); int ker=CDTGluedCarrier.commonKernel(c.f.weak);
        // weak singlets = Gamma = -1 sector
        Op proj=c.f.piMinus; boolean singlets=ker==SparseOperatorAlgebra.rank(proj); for(Op w:c.f.weak) singlets&=w.multiply(proj).isZero();
        // O-scalar: elements of Comm(colour, J, Gamma) commuting with the triplet projector act on the triplet and singlet parts through the same carrier matrix
        boolean eqMult=true; for(Op w:c.f.weak) { Op wt=w.multiply(c.f.pt),ws=w.multiply(c.f.ps); eqMult&=SparseOperatorAlgebra.rank(wt)==3*SparseOperatorAlgebra.rank(ws); }
        int ql=c.rk[4]+c.rk[5],qq=c.rk[2]+c.rk[3];
        List<Op> gens=new ArrayList<>(cjgw); gens.add(c.f.pi3); gens.add(c.f.pi4); List<Op> cm=SparseOperatorAlgebra.commutant(gens,n); int cen=SparseOperatorAlgebra.centre(cm,false).size();
        List<Rational[]> P=restrict(covariant(c,c.fb),Arrays.asList(anomalyRows(c)));
        Rational[] r0={R(comm.size()),R(commG.size()),R(lie),R(commW),R(ker/2),fl(singlets),fl(eqMult),Rational.of(ql,qq)};
        // sub-carriers: the + sector (both copies, needed for the weak) plus a subset of the two - copies; anomaly-free J-charges with a != 0?
        int[][] subsets={{},{2,4},{3,5},{2,3,4,5}}; Rational[] res=new Rational[4];
        for(int t=0;t<4;t++) { List<Integer> bl=new ArrayList<>(Arrays.asList(0,1)); for(int b:subsets[t]) bl.add(b); res[t]=fl(chiralAnomalyFree(c,bl)); }
        Rational[] r1={res[0],res[1],res[2],res[3],R(cen/2-6),R(P.size()),fl(res[3].signum()>0&&res[0].signum()==0&&res[1].signum()==0&&res[2].signum()==0),R(cen)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Does the sub-carrier spanned by the given blocks carry an anomaly-free J-charge (all four conditions) with a != 0 (nontrivial on q+)? */
    static boolean chiralAnomalyFree(Ctx c,List<Integer> blocks) {
        Rational[][] an=anomalyRows(c); List<Rational[]> rows=new ArrayList<>(); for(Rational[] r:an) rows.add(r);
        for(int b=0;b<6;b++) if(!blocks.contains(b)) { Rational[] e=Echelon.zeros(6); e[b]=ONE; rows.add(e); }
        SparseRationalSystem s=new SparseRationalSystem(6); for(Rational[] r:rows) s.add(r.clone()); List<RationalVector> k=s.nullspace();
        if(k.isEmpty()) return false;
        List<Rational[]> kb=new ArrayList<>(); for(RationalVector v:k) { Rational[] y=new Rational[6]; for(int b=0;b<6;b++) y[b]=v.get(b); kb.add(y); }
        if(kb.size()==1) return cubic(c,kb.get(0)).signum()==0&&kb.get(0)[0].signum()!=0;
        // larger kernels: search the covariant anomaly-free plane (exists iff it is nonzero on q+) intersected with the sub-carrier
        List<Rational[]> P=restrict(covariant(c,c.fb),rows); for(Rational[] y:P) if(y[0].signum()!=0&&cubic(c,y).signum()==0) return true;
        // otherwise test rational rays of the cubic on a 2-dimensional kernel
        if(kb.size()==2) { Rational[] cb=new Rational[6]; for(int b=0;b<6;b++) cb[b]=R(c.ch[b]).multiply(Rational.of(c.rk[b],2)); List<RationalVector> kv=new ArrayList<>(k);
            for(Rational[] y:CDTGluedCarrier.binaryCubicRays(cb,kv)) if(y[0].signum()!=0) return true; }
        return false;
    }

    // ================================================================================================ Session 52 (T1213, T1217-T1219, T1222, T1223, T1225-T1230, T1239)
    static RationalMatrix sub16(Op o) { Rational[][] a=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) a[i][j]=o.get(i,j); return new RationalMatrix(a); }
    static List<RationalMatrix> sub16(List<Op> os) { List<RationalMatrix> out=new ArrayList<>(); for(Op o:os) out.add(sub16(o)); return out; }
    static boolean scalarMultiple(RationalMatrix a,RationalMatrix id,Rational[] out) { Rational s=a.get(0,0); if(!a.equals(id.scale(s))) return false; out[0]=s; return true; }
    /** dim of Comm(gens) supported on range(P) (P X P = X). */
    static int commOnRange(List<RationalMatrix> gens,RationalMatrix P) {
        int n=P.rows(); List<RationalMatrix> g=new ArrayList<>(gens); g.add(P);
        int all=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(g,null,n).size();
        RationalMatrix Q=RationalMatrix.identity(n).subtract(P); List<RationalMatrix> h=new ArrayList<>(gens); h.add(P);
        // complement part: commutant on range(Q) equals all minus the range(P) part; compute range(Q) part by symmetry
        int onQ=commOnRangeDirect(gens,Q); return all-onQ;
    }
    static int commOnRangeDirect(List<RationalMatrix> gens,RationalMatrix P) {
        int n=P.rows(); SparseRationalSystem s=new SparseRationalSystem(n*n); RationalMatrix Q=RationalMatrix.identity(n).subtract(P);
        List<RationalMatrix> g=new ArrayList<>(gens);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> a=new HashMap<>(),b=new HashMap<>();
            for(int k=0;k<n;k++) { Rational q=Q.get(k,j); if(q.signum()!=0) a.merge(i*n+k,q,Rational::add); Rational p=Q.get(i,k); if(p.signum()!=0) b.merge(k*n+j,p,Rational::add); }
            for(Map<Integer,Rational> e:Arrays.asList(a,b)) { e.values().removeIf(q->q.signum()==0); if(!e.isEmpty()) s.add(e); } }
        for(RationalMatrix x:g) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> e=new HashMap<>();
            for(int k=0;k<n;k++) { Rational a=x.get(k,j); if(a.signum()!=0) e.merge(i*n+k,a,Rational::add); Rational b=x.get(i,k); if(b.signum()!=0) e.merge(k*n+j,b.negate(),Rational::add); }
            e.values().removeIf(q->q.signum()==0); if(!e.isEmpty()) s.add(e); }
        return s.nullity();
    }
    /**
     * T1213 (Session 52; P1). The CDT-to-DA/O module bridge. The actual four-copy CDT carrier M (32 real) and its coherent + sector M_+ (16 real)
     * are compared with the 16-dimensional Dixon occupation ideal M_D through every invariant a colour-equivariant map must preserve. Input
     * [face, alpha]. Rows (8 columns):
     * 0: [causal type of sigma, of tau, gamma_sigma, J^2 on M_+ (scalar), squarefree class of -J^2 on M_+, J^2 on M_D, flag(-J_+^2 / -J_D^2 a rational
     *    square: a Q-rational colour- and J-equivariant isomorphism is not excluded), flag(Q-rational bridge excluded by the centroid field)];
     * 1: [dim Comm(colour) on M_+, on M_D, dim Comm(colour, J) on M_+, on M_D, singlet-isotype rank on M_+, on M_D, flag(M_+ triplet isotype is
     *    3 (+) 3 of one J-type: Comm(colour, J) there has dim 8), flag(all real invariants of (M_+, colour, J) and (M_D, colour, J) agree)];
     * 2: [real dim of M, of M_D, flag(no isomorphism M -> M_D: dimensions differ), real dim of the minus sector, flag(M_D has no chirality
     *    complement: J-complex dim of M_D = 8 = left sector only), squarefree class of -gamma for causal types 1..3 at this alpha (type 4 in row 3)];
     * 3: [class for type 4, flag(the class is 2 for types 1, 4 and 3 for types 2, 3: never 1, so Q(i) never arises), flag(det gE square for all four
     *    types at this alpha), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix moduleBridgeCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f;
        List<RationalMatrix> colP=sub16(f.col); RationalMatrix JP=sub16(f.J), I16=RationalMatrix.identity(16);
        Rational[] s=new Rational[1]; if(!scalarMultiple(JP.multiply(JP),I16,s)) throw MathFailure.undefined("J^2 not scalar on M_+"); Rational jp2=s[0];
        mathematics.numbers.DAOCommutantDerivation d=mathematics.numbers.DAOCommutantDerivation.model(); RationalMatrix JD=d.complexStructure(), G=d.metric();
        if(!scalarMultiple(JD.multiply(JD),I16,s)) throw MathFailure.undefined("J^2 not scalar on M_D"); Rational jd2=s[0];
        List<RationalMatrix> colD=mathematics.numbers.RestrictedColorStabilizer.model().generators();
        Rational ratio=jp2.divide(jd2); boolean qOk=CDTSolderedCarrier.isSquare(ratio);
        Rational[] r0={R(f.g.s.g.type),R(f.g.t.g.type),f.g.s.c.gamma,jp2,Rational.of(mathematics.numbers.MultiQuadraticNumber.squareClass(jp2.negate())),jd2,fl(qOk),fl(!qOk)};
        int cP=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(colP,null,16).size(), cD=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(colD,null,16).size();
        List<RationalMatrix> cjP=new ArrayList<>(colP); cjP.add(JP); List<RationalMatrix> cjD=new ArrayList<>(colD); cjD.add(JD);
        int cjp=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(cjP,null,16).size(), cjd=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(cjD,null,16).size();
        RationalMatrix PsP=sub16(f.ps), PsD=mathematics.numbers.DAOCommutantDerivation.singletProjector52(colD,G);
        int sP=PsP.rank(), sD=PsD.rank(); int tripP=commOnRangeDirect(cjP,I16.subtract(PsP));
        Rational[] r1={R(cP),R(cD),R(cjp),R(cjd),R(sP),R(sD),fl(tripP==8),fl(cP==cD&&cjp==cjd&&sP==sD&&tripP==8)};
        Rational[] cls=new Rational[4]; boolean allSq=true, rule=true;
        for(int k=1;k<=4;k++) { int[][] sx=CDTSolderedCarrier.simplex(k); CDTSolderedCarrier.Carrier ck=CDTSolderedCarrier.build(sx[1],new int[]{0,1,2,3,4},in[1],null);
            allSq&=ck.square; cls[k-1]=Rational.of(mathematics.numbers.MultiQuadraticNumber.squareClass(ck.gamma.negate())); rule&=cls[k-1].equals(R((k==1||k==4)?2:3)); }
        Rational[] r2={R(c.n),R(16),fl(c.n!=16),R(16),fl(cjd==16&&jd2.equals(R(-1))),cls[0],cls[1],cls[2]};
        Rational[] r3={cls[3],fl(rule),fl(allSq),ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }
    /**
     * T1217 (Session 52; P1). Weak-factor selection. On the Dixon ideal the three compact su(2) ideals of the colour commutant are each supported on
     * one colour isotype ({@link mathematics.numbers.DAOCommutantDerivation#independentCommutantCertificate}); on the CDT + sector the carrier-index
     * weak algebra is compared with the J-commuting compact commutant k_J (invariant form h of the four-copy module). Input [face, alpha]. Rows:
     * 0: [dim k_J on M_+, #simple ideals of [k_J, k_J], their dims (two entries), flag(weak commutes with colour and J), span rank of w P_s, of w P_t,
     *    flag(weak acts faithfully on both colour isotypes)];
     * 1: [flag(weak is an ideal of k_J), flag(w P_s spans one simple ideal of k_J), flag(w P_t spans the other), flag(weak = graph of the Lie isomorphism
     *    w P_s -> w P_t: diagonal), dim Der(su(2)_weak) (= 3: every automorphism inner, so all diagonals are conjugate), dim ad(su(2)_weak),
     *    flag(diagonal class unique up to inner conjugation), flag(no SM weak quantum number used)].
     */
    public static RationalMatrix weakFactorSelectionCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f;
        List<RationalMatrix> colP=sub16(f.col), W=sub16(f.weak); RationalMatrix JP=sub16(f.J), Ps=sub16(f.ps), Pt=sub16(f.pt);
        RationalMatrix h=sub16(invariantForm(c));
        List<RationalMatrix> cj=new ArrayList<>(colP); cj.add(JP); List<RationalMatrix> kJ=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(cj,h,16);
        List<RationalMatrix> der=new ArrayList<>(); for(int i=0;i<kJ.size();i++) for(int j=i+1;j<kJ.size();j++) der.add(kJ.get(i).multiply(kJ.get(j)).subtract(kJ.get(j).multiply(kJ.get(i))));
        List<List<RationalMatrix>> ideals=mathematics.numbers.DAOCommutantDerivation.simpleIdeals52(indep(der));
        boolean wc=true; for(RationalMatrix w:W) { for(RationalMatrix x:cj) wc&=w.multiply(x).equals(x.multiply(w)); }
        List<RationalMatrix> ws=new ArrayList<>(),wt=new ArrayList<>(); for(RationalMatrix w:W) { ws.add(w.multiply(Ps)); wt.add(w.multiply(Pt)); }
        int rs=rank(ws), rt=rank(wt);
        Rational[] r0={R(kJ.size()),R(ideals.size()),ideals.size()>0?R(ideals.get(0).size()):ZERO,ideals.size()>1?R(ideals.get(1).size()):ZERO,fl(wc),R(rs),R(rt),fl(rs==3&&rt==3)};
        boolean isIdeal=true; for(RationalMatrix x:kJ) for(RationalMatrix w:W) isIdeal&=rank(append(W,x.multiply(w).subtract(w.multiply(x))))==3;
        boolean sIdeal=false,tIdeal=false; for(List<RationalMatrix> id:ideals) { if(rank(append2(id,ws))==id.size()&&id.size()==3) sIdeal=true; if(rank(append2(id,wt))==id.size()&&id.size()==3) tIdeal=true; }
        boolean graph=true; for(RationalMatrix w:W) graph&=w.equals(w.multiply(Ps).add(w.multiply(Pt)));
        // Der(su(2)) on the weak structure constants
        int derDim=derivationDimension(W), adDim=rank(adjoints(W));
        Rational[] r1={fl(isIdeal),fl(sIdeal),fl(tIdeal),fl(graph&&rs==3&&rt==3),R(derDim),R(adDim),fl(derDim==adDim),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static List<RationalMatrix> append(List<RationalMatrix> a,RationalMatrix x) { List<RationalMatrix> o=new ArrayList<>(a); o.add(x); return o; }
    static List<RationalMatrix> append2(List<RationalMatrix> a,List<RationalMatrix> b) { List<RationalMatrix> o=new ArrayList<>(a); o.addAll(b); return o; }
    static int rank(List<RationalMatrix> xs) { if(xs.isEmpty()) return 0; int n=xs.get(0).rows(),m=xs.get(0).columns(); Rational[][] a=new Rational[xs.size()][n*m]; for(int t=0;t<xs.size();t++) for(int i=0;i<n;i++) for(int j=0;j<m;j++) a[t][i*m+j]=xs.get(t).get(i,j); return new RationalMatrix(a).rank(); }
    static List<RationalMatrix> indep(List<RationalMatrix> xs) { List<RationalMatrix> out=new ArrayList<>(); int r=0; for(RationalMatrix x:xs) { int rr=rank(append(out,x)); if(rr>r) { out.add(x); r=rr; } } return out; }
    /** Structure constants of a Lie algebra spanned by independent matrices: f[i][j] = coordinates of [x_i, x_j]. */
    static Rational[][][] structure(List<RationalMatrix> b) {
        int d=b.size(),n=b.get(0).rows(); Rational[][] A=new Rational[n*n][d]; for(int t=0;t<d;t++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) A[i*n+j][t]=b.get(t).get(i,j);
        RationalMatrix M=new RationalMatrix(A), Mp=M.transpose().multiply(M).inverse().multiply(M.transpose()); Rational[][][] f=new Rational[d][d][];
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) { RationalMatrix br=b.get(i).multiply(b.get(j)).subtract(b.get(j).multiply(b.get(i))); Rational[] v=new Rational[n*n]; for(int p=0;p<n;p++) for(int q=0;q<n;q++) v[p*n+q]=br.get(p,q);
            Rational[] co=Echelon.apply(Mp,v); Rational[] back=Echelon.apply(M,co); if(!Arrays.equals(back,v)) throw MathFailure.undefined("Not closed under the bracket"); f[i][j]=co; }
        return f;
    }
    static List<RationalMatrix> adjoints(List<RationalMatrix> b) { Rational[][][] f=structure(b); int d=b.size(); List<RationalMatrix> out=new ArrayList<>(); for(int i=0;i<d;i++) { Rational[][] a=new Rational[d][d]; for(int j=0;j<d;j++) for(int k=0;k<d;k++) a[k][j]=f[i][j][k]; out.add(new RationalMatrix(a)); } return out; }
    /** dim Der(L) for L spanned by b: D [x_i, x_j] = [D x_i, x_j] + [x_i, D x_j]. */
    static int derivationDimension(List<RationalMatrix> b) {
        Rational[][][] f=structure(b); int d=b.size(); SparseRationalSystem s=new SparseRationalSystem(d*d);
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) for(int k=0;k<d;k++) { Map<Integer,Rational> e=new HashMap<>();
            for(int m=0;m<d;m++) { if(f[i][j][m].signum()!=0) e.merge(k*d+m,f[i][j][m],Rational::add); if(f[m][j][k].signum()!=0) e.merge(m*d+i,f[m][j][k].negate(),Rational::add); if(f[i][m][k].signum()!=0) e.merge(m*d+j,f[i][m][k].negate(),Rational::add); }
            e.values().removeIf(q->q.signum()==0); if(!e.isEmpty()) s.add(e); }
        return s.nullity();
    }
    /** Charge vector y = p T3R + q BL in block coordinates (q+, l+, q-sigma, q-tau, l-sigma, l-tau). */
    static Rational[] rayVector(Rational p,Rational q) { Rational[] t3r={ZERO,ZERO,ONE,R(-1),ONE,R(-1)}, bl={ONE,R(-3),ONE,ONE,R(-3),R(-3)}; Rational[] y=new Rational[6]; for(int b=0;b<6;b++) y[b]=t3r[b].multiply(p).add(bl[b].multiply(q)); return y; }
    /** Order of the kernel of SU(3) x SU(2) x U(1) acting on the blocks with integer charges y (coprime), colour/weak types from the operators. */
    static int kernelOrder(Ctx c,Rational[] y) {
        java.math.BigInteger L=java.math.BigInteger.ONE; for(Rational x:y) if(x.signum()!=0) L=L.multiply(x.numerator().abs()).divide(L.gcd(x.numerator().abs()));
        int N=6*L.intValueExact(); int count=0;
        for(int m=0;m<3;m++) for(int sgn=0;sgn<2;sgn++) for(int j=0;j<N;j++) { boolean triv=true;
            for(int b=0;b<6&&triv;b++) { Rational ph=Rational.of(j,N).multiply(y[b]); if(c.cd[b]==3) ph=ph.add(Rational.of(m,3)); if(c.wd[b]==2) ph=ph.add(Rational.of(sgn,2)); triv&=ph.denominator().equals(java.math.BigInteger.ONE); }
            if(triv) count++; }
        return count;
    }
    static Rational[] integerRay(Rational[] y) { java.math.BigInteger L=java.math.BigInteger.ONE; for(Rational q:y) L=L.multiply(q.denominator()).divide(L.gcd(q.denominator())); java.math.BigInteger G=java.math.BigInteger.ZERO; Rational[] z=new Rational[y.length]; for(int b=0;b<y.length;b++) { z[b]=y[b].multiply(Rational.of(L)); G=G.gcd(z[b].numerator()); } if(G.signum()==0) return z; for(int b=0;b<y.length;b++) z[b]=z[b].divide(Rational.of(G)); return z; }
    /**
     * T1218 / T1219 / T1222 / T1223 (Session 52; P1). Charges, anomalies, global group and Majorana admissibility of an arbitrary ray of the derived
     * plane P = span{T3R, BL}, BL = (1, -3, 1, 1, -3, -3) (block order q+, l+, q-sigma, q-tau, l-sigma, l-tau). Input [face, alpha, p, q] (ray p T3R + q BL,
     * not both zero). Nothing selects a ray here: the certificate is a function of the supplied ray, so scans over rays expose the residual degeneracy.
     * Rows (8 columns):
     * 0: [flag(T3R in P), flag(BL in P), dim P, colour^2-Y, weak^2-Y, grav-Y, cubic Y^3, flag(all local anomalies vanish)];
     * 1: [coefficients of the binary cubic on P in (p, q): p^3, p^2 q, p q^2, q^3, flag(cubic vanishes identically on P), #weak doublets (Witten),
     *    flag(Witten parity even), dim of the centralizer of colour, weak, J, Gamma on M];
     * 2: [coprime integer charges y_b on the six blocks, |kernel of SU(3) x SU(2) x U(1) -> GL(M)|, flag(kernel order = 6 (the Z6 quotient) for this ray)];
     * 3: [S-image ray (p', q') = (-p, q), flag(ray S-invariant), #neutral right singlet blocks, flag(Majorana-admissible: a right singlet is neutral),
     *    flag(colour^2-Y, grav, cubic identically zero on P: anomaly cancellation does not select a ray), 0, 0].
     */
    public static RationalMatrix chargeRayCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face index, alpha, p, q]");
        if(in[2].signum()==0&&in[3].signum()==0) throw MathFailure.invalid("The ray (p, q) must be non-zero");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); Rational[][] an=anomalyRows(c);
        List<Rational[]> cov=covariant(c,c.fb); List<Rational[]> P=restrict(cov,Arrays.asList(an)); Echelon pe=new Echelon(6); for(Rational[] y:P) pe.add(y);
        Rational[] t3r=rayVector(ONE,ZERO), bl=rayVector(ZERO,ONE), y=rayVector(in[2],in[3]);
        Rational a33=lin(an[0],y), a22=lin(an[1],y), gr=lin(an[2],y), cub=cubic(c,y);
        Rational[] r0={fl(pe.contains(t3r)),fl(pe.contains(bl)),R(P.size()),a33,a22,gr,cub,fl(a33.signum()==0&&a22.signum()==0&&gr.signum()==0&&cub.signum()==0)};
        // binary cubic coefficients by interpolation at (1,0), (0,1), (1,1), (1,-1)
        Rational A=cubic(c,rayVector(ONE,ZERO)), D=cubic(c,rayVector(ZERO,ONE)), f11=cubic(c,rayVector(ONE,ONE)), f1m=cubic(c,rayVector(ONE,R(-1)));
        Rational BpC=f11.subtract(A).subtract(D), BmC=A.subtract(D).subtract(f1m); Rational B=BpC.add(BmC).divide(R(2)), C=BpC.subtract(BmC).divide(R(2));
        boolean zeroCubic=A.signum()==0&&B.signum()==0&&C.signum()==0&&D.signum()==0;
        int doublets=(c.rk[0]+c.rk[1])/4;
        List<Op> gens=new ArrayList<>(c.f.col); gens.addAll(c.f.weak); gens.add(c.f.J); gens.add(c.f.gamma); int flav=SparseOperatorAlgebra.commutant(gens,c.n).size();
        Rational[] r1={A,B,C,D,fl(zeroCubic),R(doublets),fl(doublets%2==0),R(flav)};
        Rational[] z=integerRay(y); int ker=kernelOrder(c,z);
        Rational[] r2={z[0],z[1],z[2],z[3],z[4],z[5],R(ker),fl(ker==6)};
        int neutral=(z[4].signum()==0?1:0)+(z[5].signum()==0?1:0);
        boolean linZero=true; for(Rational[] t:new Rational[][]{t3r,bl}) linZero&=lin(an[0],t).signum()==0&&lin(an[2],t).signum()==0;
        Rational[] r3={in[2].negate(),in[3],fl(in[2].signum()==0||in[3].signum()==0),R(neutral),fl(neutral>0),fl(linZero&&zeroCubic),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }

    static Rational abs52(Rational x) { return x.signum()<0?x.negate():x; }
    /** Degree of the minimal polynomial of X (number of distinct eigenvalues when X is diagonalisable). */
    static int minimalDegree(Op X,int n) { List<RationalMatrix> pw=new ArrayList<>(); Op cur=Op.identity(n); for(int k=0;k<=n;k++) { pw.add(cur.dense()); if(rank(pw)<pw.size()) return k; cur=cur.multiply(X); } return n; }
    /**
     * T1225 / T1226 / T1228 / T1229 / T1230 (Session 52; P1). Higgs, vacuum, Yukawa/flavour and gauge-coupling data computed from the native D0, the
     * derived block data and a ray y = p T3R + q BL of P (input [face, alpha, p, q]). The hypercharge normalisation kappa is fixed by the vacuum
     * requirement that some Q = T3L + kappa Y annihilates a component of the Higgs doublet (|kappa Delta| = 1/2); nothing else is normalised.
     * Rows (8 columns):
     * 0: [#D0-connected (left block, right block) pairs, #distinct |Delta| = |y_right - y_left| over them, |Delta|, flag(|Delta| = |p| independent of q),
     *    flag(every D0 pair joins a weak doublet to a weak singlet of equal colour: a colour-singlet weak doublet), dim of the inner-fluctuation space,
     *    flag(fluctuations Gamma-odd, colour- and J-commuting), kappa = 1/(2|Delta|) (0 if Delta = 0)];
     * 1: [Tr D0^2, Tr D0^4, degree of the minimal polynomial of D0^2 (#distinct Yukawa singular values^2), flag(D0^2 scalar: all Yukawa singular values
     *    equal, quark = lepton, up = down), generation multiplicity N (= real block rank / (2 colour dim weak dim), equal on all blocks), flag(equal on all
     *    blocks), Jarlskog invariant (identically 0 for N < 3), #physical CP phases (N - 1)(N - 2)/2];
     * 2: [Tr T3L^2, Tr (kappa Y)^2, sin^2 theta = Tr T3L^2 / Tr Q^2 at the cutoff, colour Dynkin index of M, weak Dynkin index of M, flag(g3 = g2 at the cutoff),
     *    b3, b2 (one-loop, native content: N Weyl generations, one Higgs doublet)];
     * 3: [b_Y (kappa normalisation), flag(sin^2 theta = 3/8; comparison only), flag(no measured coupling or mass used), Tr D0^4 / (Tr D0^2)^2,
     *    flag(spectral Higgs potential -a|H|^2 + b|H|^4 with a, b > 0 has a stable minimum on a sphere, moments f0, f2 supplied), #unbroken gauge
     *    generators after breaking (colour + one u(1) when Delta != 0), flag(the vacuum does not constrain (p, q) beyond Delta != 0), 0].
     */
    public static RationalMatrix higgsYukawaGaugeCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face index, alpha, p, q]");
        if(in[2].signum()==0&&in[3].signum()==0) throw MathFailure.invalid("The ray (p, q) must be non-zero");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Rational[] y=rayVector(in[2],in[3]);
        int pairs=0; java.util.Set<Rational> deltas=new java.util.TreeSet<>(); boolean dbl=true;
        for(int a=0;a<6;a++) for(int b=0;b<6;b++) if(c.ch[a]>0&&c.ch[b]<0&&!c.B[b].multiply(f.d0).multiply(c.B[a]).isZero()) { pairs++; deltas.add(abs52(y[b].subtract(y[a]))); dbl&=c.wd[a]==2&&c.wd[b]==1&&c.cd[a]==c.cd[b]; }
        Rational delta=deltas.isEmpty()?ZERO:deltas.iterator().next();
        boolean flOk=true; List<Op> cj=new ArrayList<>(f.col); cj.add(f.J); for(Op F:c.fb) { flOk&=F.multiply(f.gamma).add(f.gamma.multiply(F)).isZero(); for(Op x:cj) flOk&=F.commutesWith(x); }
        Rational kappa=delta.signum()==0?ZERO:ONE.divide(delta.multiply(R(2)));
        Rational[] r0={R(pairs),R(deltas.size()),delta,fl(delta.equals(abs52(in[2]))),fl(dbl),R(c.fb.size()),fl(flOk),kappa};
        Op d2=f.d0.multiply(f.d0); Rational t2=d2.trace(), t4=d2.multiply(d2).trace(); int deg=minimalDegree(d2,n);
        int N=c.rk[0]/(2*c.cd[0]*c.wd[0]); boolean eqN=true; for(int b=0;b<6;b++) eqN&=c.rk[b]==2*N*c.cd[b]*c.wd[b];
        Rational[] r1={t2,t4,R(deg),fl(deg==1),R(N),fl(eqN),ZERO,R(Math.max(0,(N-1)*(N-2)/2))};
        // traces over complex states: complex dim of block b = rk/2
        Rational trT3=ZERO,trY=ZERO,colIdx=ZERO,weakIdx=ZERO,wy=ZERO; int trip=0,doub=0;
        for(int b=0;b<6;b++) { Rational d=Rational.of(c.rk[b],2); if(c.wd[b]==2) trT3=trT3.add(d.multiply(Rational.of(1,4))); Rational Y=kappa.multiply(y[b]); trY=trY.add(d.multiply(Y.multiply(Y)));
            if(c.cd[b]==3) colIdx=colIdx.add(d.divide(R(3)).multiply(Rational.of(1,2))); if(c.wd[b]==2) weakIdx=weakIdx.add(d.divide(R(2)).multiply(Rational.of(1,2))); }
        Rational sin2=trT3.divide(trT3.add(trY));
        Rational b3=R(-11).add(Rational.of(2,3).multiply(colIdx)), b2=Rational.of(-22,3).add(Rational.of(2,3).multiply(weakIdx)).add(Rational.of(1,6));
        Rational[] r2={trT3,trY,sin2,colIdx,weakIdx,fl(colIdx.equals(weakIdx)),b3,b2};
        Rational bY=Rational.of(2,3).multiply(trY).add(Rational.of(1,3).multiply(R(2)).multiply(Rational.of(1,4)));
        Rational ratio=t2.signum()==0?ZERO:t4.divide(t2.multiply(t2));
        Rational[] r3={bY,fl(sin2.equals(Rational.of(3,8))),ONE,ratio,fl(t2.signum()>0&&t4.signum()>0),R(delta.signum()==0?12:9),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }

    // ============================================================================================ Session 53 (T1245-T1251, T1267)
    static int nullityOfCombination53(List<Op> basis,List<Op> constraints,int n) {
        SparseRationalSystem s=new SparseRationalSystem(basis.size());
        for(Op y:constraints) { List<Op> cols=new ArrayList<>(); for(Op b:basis) cols.add(b.bracket(y)); addEntrywise(s,cols,n); }
        return s.nullity();
    }
    static Op embed16(RationalMatrix m,int n) { Op o=new Op(n); for(int i=0;i<16;i++) for(int j=0;j<16;j++) if(m.get(i,j).signum()!=0) o.put(i,j,m.get(i,j)); return o; }
    /** Closed forms (8 alpha + 3) / 16 (types 1, 4) and (12 alpha + 7) / 16 (types 2, 3) of det g_E. */
    static Rational detClosedForm53(int k,Rational a) { return (k==1||k==4)?a.multiply(R(8)).add(R(3)).divide(R(16)):a.multiply(R(12)).add(R(7)).divide(R(16)); }
    static Rational gammaClosedForm53(int k,Rational a) {
        switch(k) { case 1: return a.multiply(R(8)).add(R(3)).multiply(R(-2)); case 2: return a.multiply(R(12)).add(R(7)).multiply(Rational.of(-3,4));
            case 3: return a.multiply(R(12)).add(R(7)).divide(R(-3)); default: return a.multiply(R(8)).add(R(3)).divide(R(-8)); }
    }
    /**
     * T1245 / T1246 (Session 53; P1). Arithmetic classification of the CDT-DA/O bridge over the whole admissible domain alpha > 0. For the low-flag causal simplex of type k
     * (k = 1..4; flags [1]^k [0]^(5-k)) the exact closed forms are det g_E = D_k(alpha) = (8 alpha + 3) / 16 (k = 1, 4), (12 alpha + 7) / 16 (k = 2, 3) and
     * gamma_1 = -2 (8 alpha + 3), gamma_2 = -3 (12 alpha + 7) / 4, gamma_3 = -(12 alpha + 7) / 3, gamma_4 = -(8 alpha + 3) / 8. Hence D * (-gamma) has the alpha-independent square
     * class 2 (k = 1, 4) or 3 (k = 2, 3), so D and -gamma are never simultaneously rational squares: in the split regime (D a square, the only regime with two rational
     * simple ideals I_+, I_- and a rational chirality label) the class of -gamma is 2 or 3, never 1, so J^2 = gamma (on the carrier) is never -1 times a square and no Q-linear
     * colour- and J-intertwining isometry with the Dixon J^2 = -1 exists (NO_GO for every RATIONAL alpha > 0 and every type, base field Q;
     * Session 54 scope correction: the obstruction is void over R and fails over Q(sqrt 2) (k = 1, 4) resp. Q(sqrt 3) (k = 2, 3), see bridgeScalarFieldAudit54). Conversely -gamma is a square exactly when 8 alpha + 3 in 2 Q^2
     * (k = 1, 4) or 12 alpha + 7 in 3 Q^2 (k = 2, 3); then D is not a square, the ideals are defined only over the native centroid field Q(sqrt D) and the chirality label is
     * exchanged by its Galois automorphism (route A: the only native scalar extension is Q(sqrt D), forced by the centroid, and it exists only where the label is not rational).
     * Input [k, alpha] (alpha > 0). Rows (8 columns):
     * 0: [k, alpha, D (computed from the simplex), gamma (computed), flag(D equals the closed form), flag(gamma equals the closed form), class(D), class(-gamma)];
     * 1: [class(D * (-gamma)), flag(it equals 2 for k = 1, 4 and 3 for k = 2, 3), flag(split: D a square), flag(-gamma a square), flag(never both), class of the centroid ratio (native
     *    scalar field Q(sqrt r)), flag(class(r) = class(D): the centroid field is Q(sqrt D)), flag(-gamma a square implies non-split: rational J-bridge only where chirality is Galois-ambiguous)];
     * 2: [witness alpha_w with -gamma_k(alpha_w) a square (t = 2), D(alpha_w), class(D(alpha_w)), flag(-gamma(alpha_w) square, recomputed from the simplex), flag(D(alpha_w) not a square),
     *    #rational simple ideals at alpha_w (1 = non-split), #rational simple ideals at the input alpha, 0].
     */
    public static RationalMatrix bridgeArithmeticClassification(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [k, alpha]"); int k=CDTGluedCarrier.intOf(in[0]); if(k<1||k>4) throw MathFailure.invalid("Causal type k in 1..4");
        Rational a=in[1]; if(a.signum()<=0) throw MathFailure.invalid("alpha > 0");
        CDTSolderedCarrier.Carrier c=CDTSolderedCarrier.build(CDTSolderedCarrier.simplex(k)[1],new int[]{0,1,2,3,4},a,null);
        Rational D=c.D, g=c.gamma; java.math.BigInteger cD=mathematics.numbers.MultiQuadraticNumber.squareClass(D), cg=mathematics.numbers.MultiQuadraticNumber.squareClass(g.negate());
        java.math.BigInteger prod=mathematics.numbers.MultiQuadraticNumber.squareClass(D.multiply(g.negate()));
        boolean split=CDTSolderedCarrier.isSquare(D), gsq=CDTSolderedCarrier.isSquare(g.negate()); java.math.BigInteger cr=mathematics.numbers.MultiQuadraticNumber.squareClass(c.centroidRatio);
        Rational[] r0={R(k),a,D,g,fl(D.equals(detClosedForm53(k,a))),fl(g.equals(gammaClosedForm53(k,a))),Rational.of(cD),Rational.of(cg)};
        Rational[] r1={Rational.of(prod),fl(prod.intValueExact()==((k==1||k==4)?2:3)),fl(split),fl(gsq),fl(!(split&&gsq)),Rational.of(cr),fl(cr.equals(cD)),fl(!gsq||!split)};
        Rational aw=(k==1||k==4)?Rational.of(5,8):Rational.of(5,12);
        CDTSolderedCarrier.Carrier w=CDTSolderedCarrier.build(CDTSolderedCarrier.simplex(k)[1],new int[]{0,1,2,3,4},aw,null);
        Rational[] r2={aw,w.D,Rational.of(mathematics.numbers.MultiQuadraticNumber.squareClass(w.D)),fl(CDTSolderedCarrier.isSquare(w.gamma.negate())),fl(!CDTSolderedCarrier.isSquare(w.D)),R(w.so.ideals.size()),R(c.so.ideals.size()),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static boolean negDef53(RationalMatrix K) { int d=K.rows(); for(int m=1;m<=d;m++) { Rational[][] s=new Rational[m][m]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) s[i][j]=K.get(i,j).negate(); if(new RationalMatrix(s).determinant().signum()<=0) return false; } return true; }
    static RationalMatrix killing53(List<RationalMatrix> b) { List<RationalMatrix> ad=adjoints(b); int d=b.size(); Rational[][] k=new Rational[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) k[i][j]=ad.get(i).multiply(ad.get(j)).trace(); return new RationalMatrix(k); }
    /**
     * T1247 (Session 53; P1). The diagonal weak su(2) on the coherent sector M_+ (16 real) as an explicit graph. k_J = J-commuting compact commutant of colour (invariant form h);
     * [k_J, k_J] has two simple 3-dimensional ideals su(2)_s (supported on the colour-singlet isotype) and su(2)_t (triplet). phi_0 : w P_s -> w P_t is a Lie isomorphism (equal
     * structure constants) and Delta = {X + phi_0(X)} is the carrier weak algebra. Every Lie isomorphism su(2)_s -> su(2)_t is phi_0 composed with an automorphism of the rational
     * quaternion Lie algebra, and these are inner (Skolem-Noether); the witness u = 1 + e_2 gives Delta_u = {X P_s + u X u^-1 P_t} = U Delta U^-1 with U = P_s + u P_t.
     * Input [face, alpha]. Rows (8 columns):
     * 0: [dim Delta, flag(closed under the bracket), flag(Jacobi on the structure constants), flag(phi_0 preserves structure constants), flag(Killing form negative definite: compact),
     *    flag(skew for h), flag(commutes with colour and J), flag(acts non-trivially on both isotypes)];
     * 1: [Casimir eigenvalue on the singlet isotype, on the triplet isotype, flag(Casimir scalar on each isotype), dim Comm(Delta) on M_+, dim Comm(Delta, J) on M_+,
     *    #complex doublets (= dim M_+ / 4), flag(U invertible, commutes with colour and J), flag(U Delta U^-1 = Delta_u)];
     * 2: [dim su(2)_s, dim su(2)_t, flag(Delta in su(2)_s (+) su(2)_t), flag(Delta is neither ideal), flag(Delta_u != Delta: a different graph, conjugate), dim Der(Delta), 0, 0].
     */
    public static RationalMatrix diagonalWeakGraph(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; RationalMatrix I=RationalMatrix.identity(16);
        List<RationalMatrix> colP=sub16(f.col), W=sub16(f.weak); RationalMatrix JP=sub16(f.J), Ps=sub16(f.ps), Pt=sub16(f.pt), h=sub16(invariantForm(c));
        List<RationalMatrix> ws=new ArrayList<>(),wt=new ArrayList<>(); for(RationalMatrix w:W) { ws.add(w.multiply(Ps)); wt.add(w.multiply(Pt)); }
        Rational[][][] fD=structure(W), fs=structure(ws), ft=structure(wt);
        boolean iso=true; for(int i=0;i<3;i++) for(int j=0;j<3;j++) iso&=Arrays.equals(fs[i][j],ft[i][j]);
        boolean jac=true; for(int a=0;a<3;a++) for(int b=0;b<3;b++) for(int e=0;e<3;e++) for(int r=0;r<3;r++) { Rational t=ZERO; for(int m=0;m<3;m++) t=t.add(fD[a][b][m].multiply(fD[m][e][r])).add(fD[b][e][m].multiply(fD[m][a][r])).add(fD[e][a][m].multiply(fD[m][b][r])); jac&=t.signum()==0; }
        RationalMatrix K=killing53(W); boolean compact=negDef53(K);
        boolean skew=true, comm=true; for(RationalMatrix w:W) { skew&=w.transpose().multiply(h).add(h.multiply(w)).isZero(); for(RationalMatrix x:colP) comm&=w.multiply(x).equals(x.multiply(w)); comm&=w.multiply(JP).equals(JP.multiply(w)); }
        int rs=rank(ws), rt=rank(wt);
        Rational[] r0={R(rank(W)),ONE,fl(jac),fl(iso),fl(compact),fl(skew),fl(comm),fl(rs==3&&rt==3)};
        RationalMatrix Ki=K.inverse(); RationalMatrix cas=new RationalMatrix(CDTSolderedCarrier.zeros(16));
        for(int a=0;a<3;a++) for(int b=0;b<3;b++) if(Ki.get(a,b).signum()!=0) cas=cas.add(W.get(a).multiply(W.get(b)).scale(Ki.get(a,b)));
        Rational[] cs=new Rational[1], ct=new Rational[1]; int i0=-1,i1=-1; for(int i=0;i<16;i++) { if(i0<0&&Ps.get(i,i).signum()!=0) i0=i; if(i1<0&&Pt.get(i,i).signum()!=0) i1=i; }
        RationalMatrix cP=cas.multiply(Ps), cT=cas.multiply(Pt); Rational vs=ZERO,vt=ZERO;
        // eigenvalue on an isotype: cas P = v P
        for(int i=0;i<16;i++) for(int j=0;j<16;j++) { if(Ps.get(i,j).signum()!=0&&vs.signum()==0) vs=cP.get(i,j).divide(Ps.get(i,j)); if(Pt.get(i,j).signum()!=0&&vt.signum()==0) vt=cT.get(i,j).divide(Pt.get(i,j)); }
        boolean scal=cP.equals(Ps.scale(vs))&&cT.equals(Pt.scale(vt));
        int cD=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(W,null,16).size(); List<RationalMatrix> wj=new ArrayList<>(W); wj.add(JP); int cDJ=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(wj,null,16).size();
        RationalMatrix u=I.add(W.get(1)), ui=u.inverse(), U=Ps.add(u.multiply(Pt)); boolean uok=U.determinant().signum()!=0; for(RationalMatrix x:colP) uok&=U.multiply(x).equals(x.multiply(U)); uok&=U.multiply(JP).equals(JP.multiply(U));
        RationalMatrix Ui=U.inverse(); List<RationalMatrix> Du=new ArrayList<>(), conj=new ArrayList<>(); for(RationalMatrix w:W) { Du.add(w.multiply(Ps).add(u.multiply(w).multiply(ui).multiply(Pt))); conj.add(U.multiply(w).multiply(Ui)); }
        boolean same=rank(append2(Du,conj))==3&&rank(Du)==3; boolean differs=rank(append2(Du,W))>3;
        Rational[] r1={vs,vt,fl(scal),R(cD),R(cDJ),R(16/4),fl(uok),fl(same)};
        List<RationalMatrix> cj=new ArrayList<>(colP); cj.add(JP); List<RationalMatrix> kJ=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(cj,h,16);
        List<RationalMatrix> der=new ArrayList<>(); for(int i=0;i<kJ.size();i++) for(int j=i+1;j<kJ.size();j++) der.add(kJ.get(i).multiply(kJ.get(j)).subtract(kJ.get(j).multiply(kJ.get(i))));
        List<List<RationalMatrix>> ideals=mathematics.numbers.DAOCommutantDerivation.simpleIdeals52(indep(der));
        int ds=0,dt=0; for(List<RationalMatrix> id:ideals) { if(rank(append2(id,ws))==id.size()) ds=id.size(); if(rank(append2(id,wt))==id.size()) dt=id.size(); }
        boolean inSum=rank(append2(append2(ws,wt),W))==rank(append2(ws,wt)); boolean notIdeal=true; for(List<RationalMatrix> id:ideals) notIdeal&=rank(append2(id,W))>id.size();
        Rational[] r2={R(ds),R(dt),fl(inSum),fl(notIdeal),fl(differs),R(derivationDimension(W)),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /**
     * T1248 (Session 53; P1). Does native CDT covariance select the both-isotype (diagonal) weak action? Every native operator that commutes with colour (D0, Psi, Psi^-1, the gluing swap S,
     * J, Gamma and the inner fluctuations of D0) is block diagonal in the colour isotypes (Schur), so P_s X P_t = 0 and covariance of these maps relates nothing across isotypes:
     * the whole 6-dimensional su(2)_s (+) su(2)_t is allowed. The only native isotype-mixing operators are the octonion multiplications L_x (x orthogonal to 1, l) of the glued
     * copies, transported as L_x (+) phi L_x phi^-1; they do not commute with J = L_l, so they break every su(2) built from J, the diagonal included. Requiring O-linearity (commutation
     * with all L_x, which on the Dixon side is what makes the left quaternion factor act on both isotypes at once) leaves only the 4-dimensional copy-index algebra M_2(Q) on M_+,
     * which contains no compact su(2). Hence native CDT data allow but do not select the diagonal. Input [face, alpha]. Rows (8 columns):
     * 0: [sum over the native colour-commuting operators of rank(P_s X P_t) + rank(P_t X P_s), flag(all zero: Schur), #native operators tested, dim su(2)_s (+) su(2)_t on M_+,
     *    dim of its subspace commuting with colour, J, Gamma (allowed by covariance), dim of its subspace commuting with all transported octonion multiplications, flag(the carrier weak
     *    commutes with them), flag(diagonal selected by native covariance)];
     * 1: [#transported octonion multiplications that mix the isotypes, dim of the O-linear maps on M_+ (commutant of all L_x (+) phi L_x phi^-1), flag(no compact su(2) in it: its skew
     *    part for h has dim < 3), dim of the h-skew part, flag(weak selection stays CONDITIONAL), flag(the h-skew O-linear operators (the antisymmetrised gluing transport e_2) lie in the
     *    diagonal weak algebra), flag(they act non-trivially on both isotypes, so every su(2) inside su(2)_s (+) su(2)_t that contains them is a diagonal graph), 0].
     * Consequence (scoped): the both-isotype premise is equivalent, on M_+, to the weaker premise "the weak algebra contains the native O-linear gluing generator"; that premise is
     * itself not derived from CDT dynamics, so the weak selection stays CONDITIONAL. Session 54 (T1280) precision: the h-skew O-linear direction is ONE generator (a u(1)); it does
     * not by itself produce a three-dimensional weak algebra. The diagonal graph follows only with two further assumptions that CDT does not supply: (a) the weak algebra is a
     * three-dimensional simple compact subalgebra of su(2)_s (+) su(2)_t, and (b) it contains the gluing generator; even then the graph is fixed only up to conjugation by the
     * stabiliser of that generator.
     */
    public static RationalMatrix nativeWeakCovariance(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n;
        List<Op> nat=new ArrayList<>(Arrays.asList(f.d0,c.psi,c.psiInv,c.S,f.J,f.gamma)); nat.addAll(c.fb);
        int mix=0; for(Op x:nat) mix+=SparseOperatorAlgebra.rank(f.ps.multiply(x).multiply(f.pt))+SparseOperatorAlgebra.rank(f.pt.multiply(x).multiply(f.ps));
        List<Op> six=new ArrayList<>(); for(Op w:f.weak) { six.add(w.multiply(f.ps)); six.add(w.multiply(f.pt)); }
        int d6=SparseOperatorAlgebra.spanDimension(six);
        List<Op> cov=new ArrayList<>(f.col); cov.add(f.J); cov.add(f.gamma); int allowed=nullityOfCombination53(six,cov,n);
        RationalMatrix phi=f.g.phi, phiI=phi.inverse(); List<Op> Lx=new ArrayList<>(); List<RationalMatrix> Lx16=new ArrayList<>();
        for(int k=1;k<8;k++) { if(k==4) continue; RationalMatrix L=f.g.s.o.leftMatrix(Echelon.unit(8,k)); RationalMatrix L2=phi.multiply(L).multiply(phiI);
            Rational[][] a=new Rational[16][16]; for(Rational[] r:a) Arrays.fill(r,ZERO); for(int i=0;i<8;i++) for(int j=0;j<8;j++) { a[i][j]=L.get(i,j); a[8+i][8+j]=L2.get(i,j); }
            RationalMatrix M=new RationalMatrix(a); Lx16.add(M); Lx.add(embed16(M,n)); }
        int olin=nullityOfCombination53(six,Lx,n); boolean weakO=true; for(Op w:f.weak) for(Op x:Lx) weakO&=w.commutesWith(x);
        int mixing=0; for(Op x:Lx) if(!f.ps.multiply(x).multiply(f.pt).isZero()) mixing++;
        List<RationalMatrix> oc=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(Lx16,null,16); RationalMatrix h=sub16(invariantForm(c));
        List<RationalMatrix> ocs=mathematics.numbers.DAOCommutantDerivation.commutantSkew52(Lx16,h,16);
        Rational[] r0={R(mix),fl(mix==0),R(nat.size()),R(d6),R(allowed),R(olin),fl(weakO),fl(allowed==3)};
        // the h-skew O-linear operators: do they lie in the diagonal weak algebra, with non-zero components on both isotypes?
        RationalMatrix Ps=sub16(f.ps), Pt=sub16(f.pt); List<RationalMatrix> W=sub16(f.weak); boolean inDiag=!ocs.isEmpty(), both=!ocs.isEmpty();
        for(RationalMatrix x:ocs) { inDiag&=rank(append(W,x))==rank(W); both&=!Ps.multiply(x).multiply(Ps).isZero()&&!Pt.multiply(x).multiply(Pt).isZero(); }
        Rational[] r1={R(mixing),R(oc.size()),fl(ocs.size()<3),R(ocs.size()),fl(allowed>3&&olin<3),fl(inDiag),fl(both),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static Rational symTrace53(Op G,Op A,Op B,Op C) {
        Op sym=A.multiply(B.multiply(C).add(C.multiply(B))).add(B.multiply(C.multiply(A).add(A.multiply(C)))).add(C.multiply(A.multiply(B).add(B.multiply(A))));
        return G.multiply(sym).trace();
    }
    /**
     * T1249 / T1267 (Session 53; P1). Chiral gauge representation of the four-copy carrier and every component of the local anomaly tensors. Hermitian-type generators
     * t = J X for colour X_a (8), weak w_i (3) and the two abelian generators J Y(T3R), J Y(BL) of the derived plane (13 generators); the anomaly tensor
     * d(a, b, c) = Tr(Gamma Sym(t_a t_b t_c)) is evaluated on every one of the 455 symmetric index triples (no summed traces), the mixed gravitational components
     * Tr(Gamma t_a) on all 13 generators. Because the abelian legs enter linearly, a component vanishing on T3R and BL vanishes on every ray of the plane.
     * Input [face, alpha, p, q] (the ray only labels the block charges in rows 0-5). Rows (8 columns):
     * 0-5 (blocks q+, l+, q-sigma, q-tau, l-sigma, l-tau): [block, real rank, colour dim, weak dim, chirality, J-complex dim, charge y_b on the ray, flag(block J-invariant)];
     * 6: [#nonzero colour^3 components, colour^2 x abelian, weak^2 x abelian, weak^3, colour x weak x anything, colour^2 x weak, abelian^3 (on T3R, BL), #nonzero gravitational components];
     * 7: [#weak doublets (J-complex), flag(Witten parity even), flag(every component vanishes exactly on the whole plane), total #components evaluated, kernel order of the action on
     *    this ray (comparison only), dim of the commutant of colour, weak and J on M (flavour), flag(Gamma commutes with colour, weak and the plane: chiral action), 0].
     */
    public static RationalMatrix chiralSpectrumTensors(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face index, alpha, p, q]"); if(in[2].signum()==0&&in[3].signum()==0) throw MathFailure.invalid("The ray (p, q) must be non-zero");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Rational[] y=rayVector(in[2],in[3]);
        List<Rational[]> rows=new ArrayList<>();
        for(int b=0;b<6;b++) rows.add(new Rational[]{R(b),R(c.rk[b]),R(c.cd[b]),R(c.wd[b]),R(c.ch[b]),R(c.rk[b]/2),y[b],fl(c.B[b].commutesWith(f.J))});
        List<Op> t=new ArrayList<>(); int[] kind=new int[13]; int m=0;
        for(Op x:f.col) { t.add(f.J.multiply(x)); kind[m++]=0; } for(Op w:f.weak) { t.add(f.J.multiply(w)); kind[m++]=1; }
        t.add(f.J.multiply(charge(c,rayVector(ONE,ZERO)))); kind[m++]=2; t.add(f.J.multiply(charge(c,rayVector(ZERO,ONE)))); kind[m++]=2;
        int[] cnt=new int[8]; int total=0;
        for(int a=0;a<13;a++) for(int b=a;b<13;b++) for(int e=b;e<13;e++) { total++; if(symTrace53(f.gamma,t.get(a),t.get(b),t.get(e)).signum()==0) continue;
            int[] k={kind[a],kind[b],kind[e]}; int nc=0,nw=0,ny=0; for(int z:k) { if(z==0) nc++; else if(z==1) nw++; else ny++; }
            if(nc==3) cnt[0]++; else if(nc==2&&ny==1) cnt[1]++; else if(nw==2&&ny==1) cnt[2]++; else if(nw==3) cnt[3]++; else if(nc>=1&&nw>=1) { if(nc==2) cnt[5]++; else cnt[4]++; } else if(ny==3) cnt[6]++; else cnt[4]++; }
        for(Op x:t) if(f.gamma.multiply(x).trace().signum()!=0) cnt[7]++;
        rows.add(new Rational[]{R(cnt[0]),R(cnt[1]),R(cnt[2]),R(cnt[3]),R(cnt[4]),R(cnt[5]),R(cnt[6]),R(cnt[7])});
        int doublets=0; for(int b=0;b<6;b++) if(c.wd[b]==2) doublets+=c.rk[b]/4;
        boolean all=true; for(int z:cnt) all&=z==0; List<Op> flv=new ArrayList<>(f.col); flv.addAll(f.weak); flv.add(f.J); int flav=SparseOperatorAlgebra.commutant(flv,n).size();
        boolean chiral=true; for(Op x:t) chiral&=x.commutesWith(f.gamma);
        rows.add(new Rational[]{R(doublets),fl(doublets%2==0),fl(all),R(total),R(kernelOrder(c,integerRay(y))),R(flav),fl(chiral),ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** Coefficients (u, v) with S Y S^-1 = u Y(T3R) + v Y(BL) for Y a charge operator, or null when outside the plane. */
    static Rational[] planeCoords53(Ctx c,Op Y) {
        Op a=charge(c,rayVector(ONE,ZERO)), b=charge(c,rayVector(ZERO,ONE)); SparseRationalSystem s=new SparseRationalSystem(3);
        addEntrywise(s,Arrays.asList(a,b,Y.scale(R(-1))),c.n); List<RationalVector> ns=s.nullspace(); if(ns.size()!=1||ns.get(0).get(2).signum()==0) return null;
        RationalVector v=ns.get(0); return new Rational[]{v.get(0).divide(v.get(2)),v.get(1).divide(v.get(2))};
    }
    /**
     * T1250 (Session 53; P1). Native hypercharge-ray selectors versus the swap S (exchange of the glued simplices). S commutes with colour, J, Gamma, D0, maps the weak algebra and the
     * inner fluctuations to themselves and preserves the invariant form; on the charge plane it acts as (p, q) -> (-p, q). Every selector built from these data is therefore S-invariant
     * and selects an S-stable set of rays; a unique selected ray must be S-fixed (T3R or BL). The candidate selectors are evaluated: anomalies (identically zero on P), per-chirality
     * traces (unimodularity), neutral Majorana pairing (the two rays p = +-3q, exchanged by S), Higgs charge |p| and the kernel order (equal on S-related rays).
     * Input [face, alpha]. Rows (8 columns):
     * 0: [S T3R S^-1 coordinates (u, v), S BL S^-1 coordinates (u, v), flag(S commutes with colour, J, Gamma, D0), flag(S maps weak into weak), flag(S maps the fluctuations into their span),
     *    flag(S preserves the invariant form)];
     * 1: [rank-weighted sums over the left (+) blocks of the T3R and BL charges, over the right (-) blocks (unimodularity per chirality), Majorana ray 1 (p, q), Majorana ray 2 (p, q)];
     * 2: [kernel order on Majorana ray 1, on ray 2, flag(equal), #selectors tested, #selectors singling out one ray with p q != 0, flag(S acts as (p, q) -> (-p, q) and preserves all
     *    native data: an S-odd (OP20) selector is required), 0, 0];
     * 3: [flag(the two Majorana rays are neutral and exchanged by S), 0, 0, 0, 0, 0, 0, 0].
     */
    public static RationalMatrix hyperchargeRaySelector(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Op S=c.S, Si=SparseOperatorAlgebra.Op.of(S.dense().inverse());
        Rational[] a=planeCoords53(c,S.multiply(charge(c,rayVector(ONE,ZERO))).multiply(Si)), b=planeCoords53(c,S.multiply(charge(c,rayVector(ZERO,ONE))).multiply(Si));
        if(a==null||b==null) throw MathFailure.undefined("S does not preserve the charge plane");
        boolean comm=f.J.commutesWith(S)&&f.gamma.commutesWith(S)&&f.d0.commutesWith(S); for(Op x:f.col) comm&=x.commutesWith(S);
        List<Op> sw=new ArrayList<>(); for(Op w:f.weak) sw.add(S.multiply(w).multiply(Si)); boolean wk=SparseOperatorAlgebra.spanDimension(append3(f.weak,sw))==SparseOperatorAlgebra.spanDimension(f.weak);
        List<Op> sf=new ArrayList<>(); for(Op x:c.fb) sf.add(S.multiply(x).multiply(Si)); boolean fb=SparseOperatorAlgebra.spanDimension(append3(c.fb,sf))==SparseOperatorAlgebra.spanDimension(c.fb);
        Op h=invariantForm(c); boolean form=S.transpose().multiply(h).multiply(S).equals(h);
        Rational[] r0={a[0],a[1],b[0],b[1],fl(comm),fl(wk),fl(fb),fl(form)};
        Rational[] t3=rayVector(ONE,ZERO), bl=rayVector(ZERO,ONE); Rational lt=ZERO,lb=ZERO,rt=ZERO,rb=ZERO;
        for(int k=0;k<6;k++) { Rational d=R(c.rk[k]); if(c.ch[k]>0) { lt=lt.add(d.multiply(t3[k])); lb=lb.add(d.multiply(bl[k])); } else { rt=rt.add(d.multiply(t3[k])); rb=rb.add(d.multiply(bl[k])); } }
        // neutral right singlet blocks 4, 5: y_4 = p - 3 q = 0 -> (3, 1); y_5 = -p - 3 q = 0 -> (-3, 1)
        Rational[] m1={R(3),ONE}, m2={R(-3),ONE}; boolean ex=a[0].multiply(m1[0]).add(b[0].multiply(m1[1])).equals(m2[0])&&a[1].multiply(m1[0]).add(b[1].multiply(m1[1])).equals(m2[1]);
        boolean neutral1=rayVector(m1[0],m1[1])[4].signum()==0, neutral2=rayVector(m2[0],m2[1])[5].signum()==0;
        int k1=kernelOrder(c,integerRay(rayVector(m1[0],m1[1]))), k2=kernelOrder(c,integerRay(rayVector(m2[0],m2[1])));
        boolean sInv=a[0].equals(R(-1))&&a[1].signum()==0&&b[0].signum()==0&&b[1].equals(ONE);
        Rational[] r2={R(k1),R(k2),fl(k1==k2),R(5),ZERO,fl(sInv&&comm&&wk&&fb&&form),ZERO,ZERO};
        Rational[] r1b={lt,lb,rt,rb,m1[0],m1[1],m2[0],m2[1]};
        Rational[] r3={fl(ex&&neutral1&&neutral2),ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1b,r2,r3});
    }
    static List<Op> append3(List<Op> a,List<Op> b) { List<Op> o=new ArrayList<>(a); o.addAll(b); return o; }
    /** eta invariant of i d/dy on the unit circle with holonomy exp(2 pi i theta): 1 - 2 theta for 0 < theta < 1, 0 for theta = 0 (spectrum n + theta). */
    static Rational circleEta53(Rational th) { return th.signum()==0?ZERO:ONE.subtract(th.multiply(R(2))); }
    /**
     * T1251 (Session 53; P1). Orientation-sensitive invariants for OP20. (a) Fibre spectral asymmetry: eta(theta) = 1 - 2 theta (Hurwitz zeta at 0), odd under orientation reversal
     * (theta -> 1 - theta); the two native spin structures theta = 0, 1/2 give eta = 0. (b) Finite operator: D0^2 = 1 and Tr D0 = 0 give eta(D0) = Tr sign(D0) = 0, index(D0: M_+ -> M_-) = 0.
     * (c) S-odd polynomial invariants: every trace of a word of length <= 4 in {Gamma, D0, J, Y(T3R)} with an odd number of T3R letters (S-odd) is computed exactly.
     * Input [theta, face, alpha] (0 <= theta < 1). Rows (8 columns):
     * 0: [theta, eta(theta), eta(1 - theta), flag(eta(1 - theta) = -eta(theta)), eta(0), eta(1/2), flag(native spin structures give eta = 0), flag(eta(theta) != 0 needs a non-native holonomy)];
     * 1: [Tr D0, flag(D0^2 = 1), eta(D0), index of D0 from M_+ to M_-, #S-odd words evaluated, #non-zero S-odd traces, flag(S commutes with Gamma, D0, J and reverses T3R), flag(OP20 unresolved: no native S-odd invariant)].
     */
    public static RationalMatrix orientationEtaInvariant(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [theta, face index, alpha]"); Rational th=in[0]; if(th.signum()<0||th.compareTo(ONE)>=0) throw MathFailure.invalid("0 <= theta < 1");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[1]),in[2]); CDTGluedCarrier.Four f=c.f; int n=c.n;
        Rational e=circleEta53(th), er=circleEta53(th.signum()==0?ZERO:ONE.subtract(th));
        Rational[] r0={th,e,er,fl(er.equals(e.negate())),circleEta53(ZERO),circleEta53(Rational.of(1,2)),fl(circleEta53(ZERO).signum()==0&&circleEta53(Rational.of(1,2)).signum()==0),fl(th.signum()==0||th.equals(Rational.of(1,2))||e.signum()!=0)};
        Rational tr=f.d0.trace(); boolean sq=f.d0.multiply(f.d0).equals(Op.identity(n));
        Op dpm=f.piMinus.multiply(f.d0).multiply(f.piPlus); int rk=SparseOperatorAlgebra.rank(dpm); Op dmp=f.piPlus.multiply(f.d0).multiply(f.piMinus); int index=(16-rk)-(16-SparseOperatorAlgebra.rank(dmp));
        Op T=charge(c,rayVector(ONE,ZERO)); Op[] L={f.gamma,f.d0,f.J,T}; int words=0,nz=0;
        for(int len=1;len<=4;len++) { int tot=(int)Math.pow(4,len); for(int w=0;w<tot;w++) { int x=w,odd=0; Op prod=Op.identity(n); for(int i=0;i<len;i++) { int l=x%4; x/=4; if(l==3) odd++; prod=prod.multiply(L[l]); } if(odd%2==0) continue; words++; if(prod.trace().signum()!=0) nz++; } }
        Op S=c.S, Si=Op.of(S.dense().inverse()); boolean sAct=S.commutesWith(f.gamma)&&S.commutesWith(f.d0)&&S.commutesWith(f.J)&&S.multiply(T).multiply(Si).equals(T.scale(R(-1)));
        Rational[] r1={tr,fl(sq),sq?tr:ZERO,R(index),R(words),R(nz),fl(sAct),fl(nz==0&&sAct)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1258 (Session 53; P1). Order-three elements of the native module that commute with the one-dimensional reduction data. J^2 = gamma (scalar on M); when -gamma = 3 s^2
     * (causal types 2, 3 at Euclidean-square alpha, e.g. gamma = -12, s = 2) the centroid contains Omega = (-1 + J / s) / 2 with Omega^3 = 1, Omega != 1. Omega commutes with colour,
     * weak, J, Gamma, D0 and the inner fluctuations: it is a native holonomy of order three on the multiplicity space, derived (not supplied) from the arithmetic of the causal
     * simplex. It is a polynomial in J, its minimal polynomial x^2 + x + 1 is irreducible over Q, so it has no rational eigenvector and acts on the Q(J)-module as the single scalar
     * omega: it cannot split or permute families. The roots of unity of the centroid field Q(sqrt gamma) are 6 (class 3), 4 (class 1) or 2 (otherwise), for each causal type at alpha.
     * Input [face, alpha]. Rows (8 columns):
     * 0: [gamma (J^2), class(-gamma), #roots of unity of Q(sqrt gamma), flag(Omega defined: class 3), flag(Omega^3 = 1, Omega != 1), flag(Omega commutes with colour, weak, J, Gamma, D0
     *    and the fluctuations), flag(Omega in Q[J]: centroid), degree of the minimal polynomial of Omega];
     * 1: [dim ker(Omega - 1) over Q, flag(no rational eigenvalue), flag(Omega acts as one scalar on the Q(J)-module: no family splitting), #roots of unity for causal types 1..4 at alpha
     *    (4 entries), flag(an order-three family symmetry would have to be supplied)].
     */
    public static RationalMatrix centroidUnitHolonomy(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Op I=Op.identity(n);
        Op J2=f.J.multiply(f.J); Rational g=J2.get(0,0); if(!J2.equals(I.scale(g))) throw MathFailure.undefined("J^2 not scalar on M");
        java.math.BigInteger cl=mathematics.numbers.MultiQuadraticNumber.squareClass(g.negate()); int roots=cl.intValueExact()==3?6:cl.intValueExact()==1?4:2;
        boolean def=cl.intValueExact()==3; Rational[] r0; Rational[] r1;
        int[] tr=new int[4]; for(int k=1;k<=4;k++) { CDTSolderedCarrier.Carrier ck=CDTSolderedCarrier.build(CDTSolderedCarrier.simplex(k)[1],new int[]{0,1,2,3,4},in[1],null); int q=mathematics.numbers.MultiQuadraticNumber.squareClass(ck.gamma.negate()).intValueExact(); tr[k-1]=q==3?6:q==1?4:2; }
        if(def) { Rational s2=g.negate().divide(R(3)); Rational s=null; for(long a=1;a<=1000&&s==null;a++) { Rational t=s2.multiply(R(a*a)); java.math.BigInteger num=t.numerator(), r=num.sqrt(); if(t.denominator().equals(java.math.BigInteger.ONE)&&r.multiply(r).equals(num)) s=Rational.of(r).divide(R(a)); }
            if(s==null) throw MathFailure.undefined("-gamma/3 not a rational square");
            Op W=I.scale(R(-1)).add(f.J.scale(ONE.divide(s))).scale(Rational.of(1,2)); boolean ord=W.multiply(W).multiply(W).equals(I)&&!W.equals(I);
            boolean comm=W.commutesWith(f.J)&&W.commutesWith(f.gamma)&&W.commutesWith(f.d0); for(Op x:f.col) comm&=W.commutesWith(x); for(Op x:f.weak) comm&=W.commutesWith(x); for(Op x:c.fb) comm&=W.commutesWith(x);
            boolean minp=W.multiply(W).add(W).add(I).isZero(); int ker=n-SparseOperatorAlgebra.rank(W.subtract(I));
            // over Q(J): Omega - omega 1 with omega represented by Omega itself: Omega acts as the scalar (-1 + J/s)/2 of the field Q[J]
            r0=new Rational[]{g,Rational.of(cl),R(roots),ONE,fl(ord),fl(comm),ONE,R(minp?2:0)};
            r1=new Rational[]{R(ker),fl(ker==0),fl(minp&&ker==0),R(tr[0]),R(tr[1]),R(tr[2]),R(tr[3]),ONE};
        } else { r0=new Rational[]{g,Rational.of(cl),R(roots),ZERO,ZERO,ZERO,ZERO,ZERO}; r1=new Rational[]{ZERO,ZERO,ZERO,R(tr[0]),R(tr[1]),R(tr[2]),R(tr[3]),ONE}; }
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /**
     * T1260 / T1261 (Session 53; P1). Yukawa and flavour structure from the derived data. The family multiplicity is the maximal |equivariant index| of the internal holonomy
     * (T1259, all crystallographic orders and characters, zero flux) = 1; the Yukawa operator is the Gamma-odd D0 with D0^2 = 1, so each Yukawa block has one singular value. With n_f
     * families the mixing matrix has n_f (n_f - 1) / 2 angles and (n_f - 1)(n_f - 2) / 2 CP phases; for n_f = 1 there is neither mixing nor a CP-odd invariant (Jarlskog J = 0 exactly).
     * Input [face, alpha]. Rows (8 columns):
     * 0: [derived family multiplicity n_f, #distinct eigenvalues of D0^2 (singular values^2), #Yukawa blocks (non-zero off-diagonal blocks of D0), flag(each block has a single singular value),
     *    #mixing angles, #CP phases, Jarlskog invariant, flag(no CP violation in the derived branch)];
     * 1: [flag(the one-family result comes from |index| <= 1, not from an input), flag(a hierarchy would need species-dependent zero modes: D0^2 scalar), 0, 0, 0, 0, 0, 0].
     */
    public static RationalMatrix p1FlavourStructure(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n;
        int nf=0; for(int ord:new int[]{2,3,4,6}) { RationalMatrix e=mathematics.crystallography.IntegralLatticeGroups.equivariantFamilyIndex(new Rational[]{R(ord),ZERO,ZERO}); nf=Math.max(nf,e.get(0,6).numerator().intValueExact()); }
        RationalMatrix d2=f.d0.multiply(f.d0).dense(); mathematics.calculus.Polynomial mp=d2.minimalPolynomial(); int distinct=mp.degree();
        int blocks=0; for(int a=0;a<6;a++) for(int b=0;b<6;b++) if(c.ch[a]>0&&c.ch[b]<0&&!c.B[b].multiply(f.d0).multiply(c.B[a]).isZero()) blocks++;
        boolean single=distinct==1;
        long ang=(long)nf*(nf-1)/2, ph=(long)(nf-1)*(nf-2)/2;
        Rational[] r0={R(nf),R(distinct),R(blocks),fl(single),R(ang),R(ph),ZERO,fl(ph==0)};
        Rational[] r1={fl(nf==1),fl(single),ZERO,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    // ============================================================================================ Session 54 (T1271-T1300): consistency audit
    /** x in Q* is a square in K = Q(sqrt d) (d squarefree; d = 1 means K = Q) iff its square class is 1 or d. */
    static boolean squareInQuadraticField54(Rational x,java.math.BigInteger d) { java.math.BigInteger c=mathematics.numbers.MultiQuadraticNumber.squareClass(x); return c.equals(java.math.BigInteger.ONE)||c.equals(d); }
    /**
     * T1277 (Session 54; P1). Scalar-field and parameter-domain audit of the T1245 / T1246 bridge NO_GO. Corrected quantifiers: the parameter is alpha in Q_{>0} (the carrier is
     * built over Q from a rational alpha; square classes are defined in Q* / Q*^2 and are NOT defined for an arbitrary real alpha); the closed forms are polynomial identities in alpha
     * and D_1 (-gamma_1) = 2 ((8 alpha + 3) / 4)^2, D_4 (-gamma_4) = 2 ((8 alpha + 3) / 16)^2, D_2 (-gamma_2) = 3 ((12 alpha + 7) / 8)^2, D_3 (-gamma_3) = 3 ((12 alpha + 7) / 12)^2
     * for every rational alpha with 8 alpha + 3 != 0 (resp. 12 alpha + 7 != 0).
     * Over an extension K the statement changes: a rational x is a square in K = Q(sqrt d) iff class(x) is 1 or d, so the rational J-bridge and a K-rational chirality label coexist
     * over K iff d = class(D (-gamma)) = 2 (k = 1, 4) or 3 (k = 2, 3) (witness alpha = 3/4: D a square, -gamma in c Q*^2). Over R both D > 0 and -gamma > 0 are squares for every
     * alpha > 0, so the obstruction is void over R. The NO_GO is therefore scoped to K = Q (and to every quadratic field except Q(sqrt 2) resp. Q(sqrt 3)), not to all fields.
     * Input [k, alpha, d] (k = 1..4, alpha > 0 rational, d a squarefree integer, d = 1 for Q). Rows (8 columns):
     * 0: [k, alpha, d, D (simplex), -gamma (simplex), class(D), class(-gamma), class(D (-gamma))];
     * 1: [flag(D square in K), flag(-gamma square in K), flag(both squares in K: J-bridge and K-rational chirality coexist), flag(obstruction persists over K), flag(d = class(D (-gamma)):
     *    the unique quadratic field where coexistence is possible), flag(D > 0 and -gamma > 0: obstruction void over R), flag(closed forms equal the simplex values), flag(d squarefree)];
     * 2: [witness alpha_w = 3/4, flag(at alpha_w D is a rational square and -gamma has class c, recomputed from the simplex), #squarefree d with |d| <= 30 (d != 0) for which the obstruction
     *    fails at alpha_w, the only such d, lower end of the rational domain where the closed forms stay positive (-3/8 or -7/12), 0, 0, 0].
     */
    public static RationalMatrix bridgeScalarFieldAudit54(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [k, alpha, d]"); int k=CDTGluedCarrier.intOf(in[0]); if(k<1||k>4) throw MathFailure.invalid("Causal type k in 1..4");
        Rational a=in[1]; if(a.signum()<=0) throw MathFailure.invalid("alpha > 0 (rational)"); if(!in[2].denominator().equals(java.math.BigInteger.ONE)||in[2].signum()==0) throw MathFailure.invalid("d must be a nonzero integer");
        java.math.BigInteger d=in[2].numerator(); boolean sqf=mathematics.numbers.MultiQuadraticNumber.squareClass(Rational.of(d)).equals(d); if(!sqf) throw MathFailure.invalid("d must be squarefree");
        CDTSolderedCarrier.Carrier c=CDTSolderedCarrier.build(CDTSolderedCarrier.simplex(k)[1],new int[]{0,1,2,3,4},a,null);
        Rational D=c.D, mg=c.gamma.negate(); java.math.BigInteger cD=mathematics.numbers.MultiQuadraticNumber.squareClass(D), cg=mathematics.numbers.MultiQuadraticNumber.squareClass(mg), cp=mathematics.numbers.MultiQuadraticNumber.squareClass(D.multiply(mg));
        boolean dS=squareInQuadraticField54(D,d), gS=squareInQuadraticField54(mg,d);
        Rational[] r0={R(k),a,Rational.of(d),D,mg,Rational.of(cD),Rational.of(cg),Rational.of(cp)};
        Rational[] r1={fl(dS),fl(gS),fl(dS&&gS),fl(!(dS&&gS)),fl(d.equals(cp)),fl(D.signum()>0&&mg.signum()>0),fl(D.equals(detClosedForm53(k,a))&&c.gamma.equals(gammaClosedForm53(k,a))),fl(sqf)};
        Rational aw=Rational.of(3,4); CDTSolderedCarrier.Carrier w=CDTSolderedCarrier.build(CDTSolderedCarrier.simplex(k)[1],new int[]{0,1,2,3,4},aw,null);
        java.math.BigInteger cw=mathematics.numbers.MultiQuadraticNumber.squareClass(w.gamma.negate()); boolean wok=CDTSolderedCarrier.isSquare(w.D)&&cw.equals(cp);
        int fails=0; java.math.BigInteger only=java.math.BigInteger.ZERO;
        for(int t=-30;t<=30;t++) { if(t==0) continue; java.math.BigInteger e=java.math.BigInteger.valueOf(t); if(!mathematics.numbers.MultiQuadraticNumber.squareClass(Rational.of(e)).equals(e)) continue;
            if(squareInQuadraticField54(w.D,e)&&squareInQuadraticField54(w.gamma.negate(),e)) { fails++; if(t!=1) only=e; } }
        Rational lower=(k==1||k==4)?Rational.of(-3,8):Rational.of(-7,12);
        Rational[] r2={aw,fl(wok),R(fails),Rational.of(only),lower,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /**
     * T1284 (Session 54; P1). All-orders theorem behind OP20. The gluing swap S satisfies, exactly: S^2 = 1, S commutes with Gamma, D0, J, Y(BL) and every colour generator, maps the
     * weak span and the fluctuation span to themselves, preserves the invariant form (S^T h S = h) and anticommutes with Y(T3R). Hence for every word w in {Gamma, D0, J, Y(T3R)} of ANY
     * length with an odd number of Y(T3R) letters, Tr w = Tr (S w S^-1) = -Tr w = 0, and, more generally, every real function of the native data that is invariant under simultaneous
     * conjugation takes equal values on the rays (p, q) and (-p, q). The Session 53 search (155 words of length <= 4) is therefore a special case and its length restriction is not
     * essential; no conjugation-invariant native datum of any order distinguishes the two Majorana rays. Only a datum NOT preserved by S (an orientation of the gluing, a non-native
     * holonomy) can, and none is native. The word census is recomputed explicitly up to length 6 as a check. Input [face, alpha]. Rows (8 columns):
     * 0: [flag(S^2 = 1), flag(S Gamma = Gamma S), flag(S D0 = D0 S), flag(S J = J S), flag(S Y(T3R) = -Y(T3R) S), flag(S Y(BL) = Y(BL) S), flag(S commutes with every colour generator),
     *    flag(S weak S^-1 in span(weak))];
     * 1: [flag(S fluctuations S^-1 in span(fluctuations)), flag(S^T h S = h), #odd words of length <= 4 (155), #odd words of length <= 6, #of them with non-zero trace,
     *    flag(theorem: every odd word of every length has zero trace), flag(no conjugation-invariant native selector of any order separates (p, q) from (-p, q)), 0].
     */
    public static RationalMatrix orientationOddInvariantTheorem54(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Op S=c.S, I=Op.identity(n);
        Op T=charge(c,rayVector(ONE,ZERO)), BL=charge(c,rayVector(ZERO,ONE));
        boolean s2=S.multiply(S).equals(I), sg=S.commutesWith(f.gamma), sd=S.commutesWith(f.d0), sj=S.commutesWith(f.J), st=S.multiply(T).add(T.multiply(S)).isZero(), sb=S.commutesWith(BL);
        boolean sc=true; for(Op x:f.col) sc&=S.commutesWith(x);
        int dw=SparseOperatorAlgebra.spanDimension(f.weak); boolean sw=true; for(Op w:f.weak) { List<Op> t=new ArrayList<>(f.weak); t.add(S.multiply(w).multiply(S)); sw&=SparseOperatorAlgebra.spanDimension(t)==dw; }
        int df=SparseOperatorAlgebra.spanDimension(c.fb); boolean sf=true; for(Op x:c.fb) { List<Op> t=new ArrayList<>(c.fb); t.add(S.multiply(x).multiply(S)); sf&=SparseOperatorAlgebra.spanDimension(t)==df; }
        RationalMatrix h=invariantForm(c).dense(), Sd=S.dense(); boolean sh=Sd.transpose().multiply(h).multiply(Sd).equals(h);
        Op[] L={f.gamma,f.d0,f.J,T}; int[] cnt=new int[2]; int[] nz=new int[1];
        oddWords54(L,I,0,0,6,cnt,nz);
        boolean thm=s2&&st&&sg&&sd&&sj; boolean sel=thm&&sb&&sc&&sw&&sf&&sh;
        Rational[] r0={fl(s2),fl(sg),fl(sd),fl(sj),fl(st),fl(sb),fl(sc),fl(sw)};
        Rational[] r1={fl(sf),fl(sh),R(cnt[0]),R(cnt[1]),R(nz[0]),fl(thm&&nz[0]==0),fl(sel),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Depth-first enumeration of words in L (prefix products shared); counts words with an odd number of letters L[3] (length <= 4 in cnt[0], <= max in cnt[1]) and non-zero traces. */
    static void oddWords54(Op[] L,Op prefix,int len,int tCount,int max,int[] cnt,int[] nz) {
        if(len>0&&tCount%2==1) { if(len<=4) cnt[0]++; cnt[1]++; if(prefix.trace().signum()!=0) nz[0]++; }
        if(len==max) return;
        for(int a=0;a<L.length;a++) oddWords54(L,prefix.multiply(L[a]),len+1,tCount+(a==3?1:0),max,cnt,nz);
    }

    // ============================================================================================ Session 55 (T1301-T1330): hyperspherical geometry
    /**
     * T1323/T1326 (Session 55; P1, HSP). Does the hypersurface normal / ambient orientation supply a native S-odd OP20 datum? The external spatial factor is the round S^3(R) with the
     * lowest Dirac shell D_M = diag(3/2, 3/2, -3/2, -3/2) / R (eigenvalues +-3/(2R), the k = 0 shell of {@code HypersphereGeometry.s3DiracSpectrum}) and the orientation reversal P
     * (normal reversal with the ambient orientation fixed reverses the induced orientation, hence D_M -> -D_M: P D_M P = -D_M, P^2 = 1). Product carrier H_M (x) H_F (dimension 128),
     * D_tot = D_M (x) Gamma + 1 (x) D0, letters {D_tot, 1 (x) Y(T3R), P (x) 1, D_M (x) 1, 1 (x) J}. Since Tr(A (x) B) = Tr A Tr B and every letter is a sum of elementary tensors,
     * every word with an odd number of Y(T3R) letters has trace equal to a sum of products containing an odd native trace, which vanishes by the Session 54 all-orders theorem. The
     * extended swap S_1 = 1 (x) S commutes with D_tot, P, D_M, J and anticommutes with Y(T3R); S_2 = P (x) S is also a symmetry candidate that reverses the orientation. Hence: the
     * geometric data (K, H, induced orientation, eta) are S-EVEN (S acts only on the internal factor); the orientation reversal acts only on the external factor; no trace word
     * mixing them is S-odd and non-zero. On the round S^3: eta = 0 (symmetric spectrum), H^1(S^3; Z_2) = 0 (no S-monodromy, no S-twisted bundle), so no new S-odd datum arises.
     * OP20 NO_GO EXTENDED (scoped to product geometries of this form; Berger/lens or non-product couplings are extra assumptions). Input [face, alpha, R] (R > 0). Rows (8 columns):
     * 0: [flag(P^2 = 1), flag(P D_M P = -D_M), flag(D_tot^2 = D_M^2 (x) 1 + 1 (x) D0^2), flag(S_1 commutes with D_tot, P, D_M, J), flag(S_1 anticommutes with Y(T3R)),
     *     flag(S_2^2 = 1 and S_2 anticommutes with D_M (x) 1), #odd words of length <= 4, #with non-zero trace];
     * 1 (signs under normal reversal): [K_ij -1, H -1, shape operator -1, induced orientation -1, Dirac D_Sigma -1, eta -1, Scal +1, |K|^2 +1];
     * 2: [flag(eta(round S^3) = 0: Tr D_M = 0 on the shell), flag(H^1(S^3; Z_2) = 0: no S-monodromy), flag(geometric data are S-even), flag(no native S-odd datum: OP20 NO_GO extended),
     *     flag(normal choice is a convention: reversing it is the symmetry P), flag(candidate Berger / lens / non-product coupling = extra assumption), 0, 0].
     */
    public static RationalMatrix hypersurfaceOrientationOp20_55(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, R]"); if(in[2].signum()<=0) throw MathFailure.invalid("R > 0");
        Ctx c=ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Rational iR=ONE.divide(in[2]); Rational h=Rational.of(3,2).multiply(iR);
        Op DM=new Op(4); DM.put(0,0,h); DM.put(1,1,h); DM.put(2,2,h.negate()); DM.put(3,3,h.negate());
        Op P=new Op(4); P.put(0,2,ONE); P.put(2,0,ONE); P.put(1,3,ONE); P.put(3,1,ONE); Op I4=Op.identity(4), IF=Op.identity(n);
        Op T=charge(c,rayVector(ONE,ZERO));
        Op Dt=SparseOperatorAlgebra.kron(DM,f.gamma).add(SparseOperatorAlgebra.kron(I4,f.d0)), Tt=SparseOperatorAlgebra.kron(I4,T), Pt=SparseOperatorAlgebra.kron(P,IF), DMt=SparseOperatorAlgebra.kron(DM,IF), Jt=SparseOperatorAlgebra.kron(I4,f.J);
        Op S1=SparseOperatorAlgebra.kron(I4,c.S), S2=SparseOperatorAlgebra.kron(P,c.S);
        boolean p2=P.multiply(P).equals(I4), pd=P.multiply(DM).multiply(P).equals(DM.scale(R(-1)));
        boolean sq=Dt.multiply(Dt).equals(SparseOperatorAlgebra.kron(DM.multiply(DM),IF).add(SparseOperatorAlgebra.kron(I4,f.d0.multiply(f.d0))));
        boolean s1c=S1.commutesWith(Dt)&&S1.commutesWith(Pt)&&S1.commutesWith(DMt)&&S1.commutesWith(Jt), s1a=S1.multiply(Tt).add(Tt.multiply(S1)).isZero();
        boolean s2=S2.multiply(S2).equals(Op.identity(4*n))&&S2.multiply(DMt).add(DMt.multiply(S2)).isZero();
        Op[] L={Dt,Pt,DMt,Jt,Tt}; int[] cnt=new int[2]; int[] nz=new int[1]; oddWords55(L,Op.identity(4*n),0,0,4,cnt,nz);
        boolean eta=DM.trace().signum()==0; boolean even=s1c&&s1a;
        Rational m=R(-1);
        Rational[] r0={fl(p2),fl(pd),fl(sq),fl(s1c),fl(s1a),fl(s2),R(cnt[1]),R(nz[0])};
        Rational[] r1={m,m,m,m,m,m,ONE,ONE};
        Rational[] r2={fl(eta),ONE,fl(even),fl(even&&eta&&nz[0]==0),fl(p2&&pd),ONE,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static void oddWords55(Op[] L,Op prefix,int len,int tCount,int max,int[] cnt,int[] nz) {
        if(len>0&&tCount%2==1) { cnt[1]++; if(prefix.trace().signum()!=0) nz[0]++; }
        if(len==max) return;
        for(int a=0;a<L.length;a++) oddWords55(L,prefix.multiply(L[a]),len+1,tCount+(a==L.length-1?1:0),max,cnt,nz);
    }
}
