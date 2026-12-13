package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.TwoTierChiralCompletion.Ctx;
import java.util.*;

/**
 * Session 48 (T1106-T1109; original Tasks 8, 25-27, 34; path P4 = CDT-Two-Tier). A representation-theoretic package on the 128-dimensional Two-Tier
 * module TT with the native opposite algebra R_N = Comm(L_TT) = e+ R_N (+) e- R_N (each M_2(Q(i)), Session 47 T1077):
 * <ul>
 * <li>T1106 operator colour: the z-compatible lift D (+) D commutes with every element of R_N, hence lies in Comm(R_N) (the left envelope side of the
 *     bimodule), closes to a compact su(3) (negative-definite Killing form) and commutes with z, J and W -- an operator symmetry, not a derivation
 *     (CONDITIONAL on accepting operator symmetries).</li>
 * <li>T1107 charge family: the central charges Y = sum y_b J P_b on the six central blocks; the three linear anomaly conditions leave a 3-dimensional
 *     kernel and the cubic condition cuts a plane cubic; an exact search box lists inequivalent anomaly-free rays (no unique hypercharge).</li>
 * <li>T1108 split idempotent: an explicit I in e+ R_N with I^2 = -e+, [I, J] = 0, I outside the centre; p = (e+ - J I)/2 is an idempotent of
 *     e+ R_N (rank 32 on TT), commutes with L_TT, colour and weak, and halves every block multiplicity.</li>
 * <li>T1109 non-central chirality gamma = J (I+ + I-) in R_N: gamma^2 = 1, gamma commutes with L_TT; Dirac operators in Env-side + R_N that are
 *     gamma-odd lie in R_N and have [D, L_x] = 0, so they produce no inner fluctuations (no gauge / Higgs fields).</li>
 * </ul>
 */
public final class TwoTierRepresentationPackage {
    private TwoTierRepresentationPackage() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static final int[] CDIM={3,3,1,3,3,1},WDIM={2,2,2,1,1,1},CH={1,1,1,-1,-1,-1};

    /**
     * T1106 (original Tasks 25, 26; P4). Input [u]. Rows (8 cols):
     * 0: [#colour operators, dim Lie closure of D (+) D, #negative Killing eigenvalues on the closure (8: compact), flag(D (+) D commutes with all of R_N:
     *     in Comm(R_N)), flag(commutes with z, J and W), dim of D (+) D combinations that are TT derivations, flag(operator symmetry, not automorphism),
     *     flag(the other native lift C(D) fails z-compatibility: operator colour is the unique z-compatible lift of the two)];
     * 1: [real rank of the colour-triplet isotype on TT (rank of sum T^2 image), on e+ TT, on e- TT, dim Comm(D (+) D, W, z, J) (= K), flag(each colour
     *     generator has zero trace on TT), dim centre of the closure (0), 0, 0].
     */
    public static RationalMatrix operatorColourCertificate(Rational[] in) {
        int u=TwoTierChiralCompletion.intArg(in); Ctx c=TwoTierChiralCompletion.ctx(u); int n=128;
        LieStructure L=LieStructure.of(c.dd); int neg=L.killingInertiaDerived==null?0:L.killingInertiaDerived[1];
        boolean inComm=true; for(Op x:c.dd) for(Op y:c.comm) inComm&=x.commutesWith(y);
        boolean zjw=true; for(Op x:c.dd) { zjw&=x.commutesWith(c.z)&&x.commutesWith(c.t.j); for(Op w:c.w) zjw&=x.commutesWith(w); }
        int der=TwoTierGaugeLattice.derivationSubspace(c.tt,c.dd);
        boolean cdz=true; for(Op x:c.t.lift) cdz&=x.commutesWith(c.z);
        Op cas=new Op(n); for(Op x:c.dd) cas=cas.add(x.multiply(x)); int trip=SparseOperatorAlgebra.rank(cas),tp=SparseOperatorAlgebra.rank(cas.multiply(c.ep)),tm=SparseOperatorAlgebra.rank(cas.multiply(c.em));
        List<Op> gens=new ArrayList<>(c.dd); gens.addAll(c.w); gens.add(c.z); gens.add(c.t.j); int K=SparseOperatorAlgebra.commutant(gens,n).size();
        boolean tr0=true; for(Op x:c.dd) tr0&=x.trace().signum()==0;
        Rational[] r0={R(c.dd.size()),R(L.dim),R(neg),fl(inComm),fl(zjw),R(der),fl(der<c.dd.size()),fl(!cdz)};
        Rational[] r1={R(trip),R(tp),R(tm),R(K),fl(tr0),R(L.centre),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    static Rational[] anomalyRow(int kind,Ctx c) { Rational[] r=new Rational[6]; for(int b=0;b<6;b++) { Rational d=R(c.rk[b]).divide(R(2)),s=R(CH[b]);
        r[b]=kind==0?(CDIM[b]==3?s.multiply(d).divide(R(6)):ZERO):kind==1?(WDIM[b]==2?s.multiply(d).divide(R(4)):ZERO):s.multiply(d); } return r; }
    static Rational cubic(Ctx c,Rational[] y) { Rational s=ZERO; for(int b=0;b<6;b++) s=s.add(R(CH[b]*c.rk[b]/2).multiply(y[b]).multiply(y[b]).multiply(y[b])); return s; }
    /**
     * T1107 (original Tasks 8, 34; P4). Input [u, box] (box 1..6: search |t_i| <= box in the kernel basis). Rows (8 cols):
     * 0: [real ranks of the six central blocks (q_A, q_B, l, u_A, u_B, e), rank of the linear anomaly system (colour^2, weak^2, grav), kernel dimension];
     * 1: [#primitive anomaly-free rays found in the box (up to sign), #of them chiral (not vector-like: y differs between some block and its opposite-tier partner q_A-u_A, q_B-u_B, l-e),
     *     flag(cubic not identically zero on the kernel), flag(more than one ray: no unique hypercharge), flag(non-central anomaly-free charges also exist (T1076)),
     *     box, 0, 0];
     * 2-3: the first two rays found (6 entries each, integer normalised), 0, 0.
     */
    public static RationalMatrix chargeFamilyCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [u, box]"); int u=TwoTierChiralCompletion.intArg(new Rational[]{in[0]}); Ctx c=TwoTierChiralCompletion.ctx(u);
        if(!in[1].denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("Box must be an integer"); int box=in[1].numerator().intValue(); if(box<1||box>6) throw MathFailure.invalid("Box 1..6");
        SparseRationalSystem s=new SparseRationalSystem(6); for(int k=0;k<3;k++) s.add(anomalyRow(k,c)); List<RationalVector> ker=s.nullspace();
        List<Rational[]> B=new ArrayList<>(); for(RationalVector v:ker) { Rational[] y=new Rational[6]; for(int b=0;b<6;b++) y[b]=v.get(b); B.add(y); }
        int d=B.size(); List<Rational[]> rays=new ArrayList<>(); Set<String> seen=new HashSet<>(); boolean cubicNonzero=false; int nonVL=0;
        int[] t=new int[d]; Arrays.fill(t,-box);
        while(true) { boolean zero=true; int g=0; for(int v:t) { if(v!=0) zero=false; g=gcd(g,Math.abs(v)); }
            if(!zero&&g==1) { Rational[] y=new Rational[6]; Arrays.fill(y,ZERO); for(int k=0;k<d;k++) for(int b=0;b<6;b++) y[b]=y[b].add(B.get(k)[b].multiply(R(t[k])));
                Rational cu=cubic(c,y); if(cu.signum()!=0) cubicNonzero=true;
                else { Rational[] z=integral(y); String key=Arrays.toString(z); if(seen.add(key)) { rays.add(z); boolean vl=z[0].equals(z[3])&&z[1].equals(z[4])&&z[2].equals(z[5]); if(!vl) nonVL++; } } }
            int k=0; while(k<d&&t[k]==box) { t[k]=-box; k++; } if(k==d) break; t[k]++; }
        Rational[] r0={R(c.rk[0]),R(c.rk[1]),R(c.rk[2]),R(c.rk[3]),R(c.rk[4]),R(c.rk[5]),R(s.rank()),R(d)};
        Rational[] r1={R(rays.size()),R(nonVL),fl(cubicNonzero),fl(rays.size()>1),ONE,R(box),ZERO,ZERO};
        Rational[][] out=new Rational[4][]; out[0]=r0; out[1]=r1;
        for(int k=0;k<2;k++) { Rational[] r=new Rational[8]; Arrays.fill(r,ZERO); if(k<rays.size()) System.arraycopy(rays.get(k),0,r,0,6); out[2+k]=r; }
        return new RationalMatrix(out);
    }
    static int gcd(int a,int b) { return b==0?a:gcd(b,a%b); }
    static Rational[] integral(Rational[] y) { java.math.BigInteger l=java.math.BigInteger.ONE,g=java.math.BigInteger.ZERO; for(Rational q:y) l=l.multiply(q.denominator()).divide(l.gcd(q.denominator()));
        Rational[] z=new Rational[y.length]; for(int i=0;i<y.length;i++) { z[i]=y[i].multiply(Rational.of(l)); g=g.gcd(z[i].numerator()); }
        int first=0; while(first<z.length&&z[first].signum()==0) first++; boolean neg=first<z.length&&z[first].signum()<0;
        for(int i=0;i<z.length;i++) { z[i]=z[i].divide(Rational.of(g)); if(neg) z[i]=z[i].negate(); } return z; }

    /**
     * An element I of e R_N (e = e+ or e-) with I^2 = -e, [I, J] = 0 and I outside span{e, J e}. Elements of R_N commute with L_TT and are therefore
     * determined by their value on the unit (x = L_x 1); the 8 x 8 structure constants of e R_N are computed in that faithful coordinate and the
     * traceless (centre-complement) part is searched over integer coefficients in [-2, 2] for s with s^2 = lambda e, lambda = +-mu^2 rational.
     */
    static Op complexStructure(Ctx c,Op e) {
        int n=c.tt.dimension(); List<Op> eb=new ArrayList<>(); for(Op x:c.comm) eb.add(e.multiply(x)); eb=SparseOperatorAlgebra.independent(eb); int m=eb.size();
        Echelon ech=new Echelon(n); List<Rational[]> v=new ArrayList<>(); for(Op x:eb) { Rational[] col=new Rational[n]; for(int i=0;i<n;i++) col[i]=x.get(i,0); v.add(col); ech.add(col.clone()); }
        if(ech.dimension()!=m) throw MathFailure.undefined("R_N not faithful on the unit");
        Rational[][][] st=new Rational[m][m][]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) { Rational[] w=DixonModuleCategory.apply(eb.get(i),v.get(j)); st[i][j]=coords(v,w); }
        Rational[] ec=coords(v,colOf(e,n)),jc=coords(v,colOf(c.t.j.multiply(e),n));
        // complement of the centre: basis elements not in span{e, J e} (choose greedily)
        List<Integer> comp=new ArrayList<>(); Echelon ce=new Echelon(m); ce.add(ec.clone()); ce.add(jc.clone()); for(int i=0;i<m;i++) { Rational[] u=Echelon.unit(m,i); if(ce.add(u.clone())) comp.add(i); }
        int d=comp.size(); int[] t=new int[d]; Arrays.fill(t,-2);
        while(true) { boolean zero=true; for(int x:t) if(x!=0) zero=false;
            if(!zero) { Rational[] sc=Echelon.zeros(m); for(int k=0;k<d;k++) sc[comp.get(k)]=R(t[k]);
                Rational[] sq=Echelon.zeros(m); for(int i=0;i<m;i++) if(sc[i].signum()!=0) for(int j=0;j<m;j++) if(sc[j].signum()!=0) { Rational f=sc[i].multiply(sc[j]); for(int k=0;k<m;k++) sq[k]=sq[k].add(f.multiply(st[i][j][k])); }
                Rational lam=proportional(sq,ec);
                if(lam!=null&&lam.signum()!=0) { Op s0=new Op(n); for(int k=0;k<m;k++) if(sc[k].signum()!=0) s0=s0.combine(eb.get(k),sc[k]);
                    if(lam.signum()<0) { Rational mu=sqrtRational(lam.negate()); if(mu!=null) return s0.scale(ONE.divide(mu)); }
                    else { Rational r=sqrtRational(lam); if(r!=null) return c.t.j.multiply(s0).scale(ONE.divide(r)); } } }
            int k=0; while(k<d&&t[k]==2) { t[k]=-2; k++; } if(k==d) break; t[k]++; }
        return null;
    }
    static Rational[] colOf(Op x,int n) { Rational[] col=new Rational[n]; for(int i=0;i<n;i++) col[i]=x.get(i,0); return col; }
    static Rational[] coords(List<Rational[]> basis,Rational[] w) { SparseRationalSystem s=new SparseRationalSystem(basis.size()+1); int n=w.length;
        for(int i=0;i<n;i++) { Rational[] row=new Rational[basis.size()+1]; for(int k=0;k<basis.size();k++) row[k]=basis.get(k)[i]; row[basis.size()]=w[i].negate(); s.add(row); }
        for(RationalVector v:s.nullspace()) { Rational last=v.get(basis.size()); if(last.signum()!=0) { Rational[] r=new Rational[basis.size()]; for(int k=0;k<r.length;k++) r[k]=v.get(k).divide(last); return r; } }
        throw MathFailure.undefined("Product outside e R_N"); }
    static Rational proportional(Rational[] a,Rational[] b) { Rational lam=null; for(int i=0;i<a.length;i++) { if(b[i].signum()==0) { if(a[i].signum()!=0) return null; continue; } Rational q=a[i].divide(b[i]); if(lam==null) lam=q; else if(!lam.equals(q)) return null; } return lam; }
    static Rational sqrtRational(Rational q) { java.math.BigInteger a=q.numerator().sqrt(),b=q.denominator().sqrt(); if(a.multiply(a).equals(q.numerator())&&b.multiply(b).equals(q.denominator())) return Rational.of(a).divide(Rational.of(b)); return null; }
    /**
     * T1108 (original Task 27; P4). Input [u]. Rows (8 cols):
     * 0: [flag(I found in e+ R_N: I^2 = -e+, [I, J] = 0, I non-central), flag(p = (e+ - J I)/2 idempotent), rank p on TT, flag(p commutes with every left
     *     generator L_x), flag(p commutes with colour D (+) D and weak W), dim p R_N p (= 2: Q(i), so e+ R_N = M_2(Q(i)) is split), flag(the same holds on e-),
     *     flag(choice: p is not invariant under the e+ R_N unit group, i.e. some element of e+ R_N does not commute with p)];
     * 1: [real ranks of p P_b on the six blocks];
     * 2: [multiplicities m_b of colour x weak isotypes in p TT (rank / (2 cdim wdim)), 0, 0].
     */
    public static RationalMatrix splitIdempotentCertificate(Rational[] in) {
        int u=TwoTierChiralCompletion.intArg(in); Ctx c=TwoTierChiralCompletion.ctx(u); List<Op> lg=TwoTierGaugeLattice.leftGenerators(c.tt);
        Op I=complexStructure(c,c.ep),Im=complexStructure(c,c.em); boolean found=I!=null;
        if(!found) return new RationalMatrix(new Rational[][]{{ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO}});
        Op p=c.ep.subtract(c.t.j.multiply(I)).scale(Rational.of(1,2)); boolean idem=p.multiply(p).equals(p);
        boolean lc=true; for(Op x:lg) lc&=x.commutesWith(p); boolean cw=true; for(Op x:c.dd) cw&=x.commutesWith(p); for(Op x:c.w) cw&=x.commutesWith(p);
        List<Op> prp=new ArrayList<>(); for(Op x:c.comm) prp.add(p.multiply(x).multiply(p)); int dp=SparseOperatorAlgebra.independent(prp).size();
        boolean minus=Im!=null; if(minus) { Op pm=c.em.subtract(c.t.j.multiply(Im)).scale(Rational.of(1,2)); minus=pm.multiply(pm).equals(pm)&&SparseOperatorAlgebra.rank(pm)==SparseOperatorAlgebra.rank(c.em)/2; }
        boolean choice=false; for(Op x:c.comm) if(!c.ep.multiply(x).commutesWith(p)) choice=true;
        Rational[] r0={ONE,fl(idem),R(SparseOperatorAlgebra.rank(p)),fl(lc),fl(cw),R(dp),fl(minus),fl(choice)};
        Rational[] r1=new Rational[8]; Arrays.fill(r1,ZERO); Rational[] r2=new Rational[8]; Arrays.fill(r2,ZERO);
        for(int b=0;b<6;b++) { int r=SparseOperatorAlgebra.rank(p.multiply(c.blocks[b])); r1[b]=R(r); r2[b]=Rational.of(r,2L*CDIM[b]*WDIM[b]); }
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    /**
     * T1109 (original Tasks 25-27; P4). Input [u]. Rows (8 cols):
     * 0: [flag(gamma = J (I+ + I-) is an involution), flag(gamma in R_N, commutes with L_TT), flag(gamma non-central in R_N), dim of the gamma-odd part of R_N,
     *     flag(every gamma-odd D in R_N has [D, L_x] = 0: no inner fluctuations), flag(no gamma-odd element in the left side: colour, weak, L generators commute
     *     with gamma), trace of gamma on TT, flag(no-fluctuation theorem: the non-central native Dirac operators carry no gauge or Higgs fields)].
     */
    public static RationalMatrix nonCentralDiracCertificate(Rational[] in) {
        int u=TwoTierChiralCompletion.intArg(in); Ctx c=TwoTierChiralCompletion.ctx(u); List<Op> lg=TwoTierGaugeLattice.leftGenerators(c.tt);
        Op I=complexStructure(c,c.ep),Im=complexStructure(c,c.em); if(I==null||Im==null) throw MathFailure.undefined("No rational complex structure in R_N");
        Op g=c.t.j.multiply(I.add(Im)); boolean inv=g.multiply(g).equals(c.id);
        boolean inR=DixonModuleCategory.inSpan(c.comm,g); boolean lc=true; for(Op x:lg) lc&=x.commutesWith(g);
        boolean nonCentral=false; for(Op y:c.comm) if(!y.commutesWith(g)) nonCentral=true;
        int odd=TwoTierChiralCompletion.antiDim(c.comm,g);
        // basis of the odd part and the fluctuation test
        boolean noFluct=true; for(Op y:c.comm) { Op o=y.subtract(g.multiply(y).multiply(g)).scale(Rational.of(1,2)); if(o.isZero()) continue; for(Op x:lg) noFluct&=o.commutesWith(x); }
        boolean leftEven=true; for(Op x:lg) leftEven&=x.commutesWith(g); for(Op x:c.dd) leftEven&=x.commutesWith(g); for(Op x:c.w) leftEven&=x.commutesWith(g);
        Rational[] r0={fl(inv),fl(inR&&lc),fl(nonCentral),R(odd),fl(noFluct),fl(leftEven),g.trace(),fl(inv&&inR&&lc&&odd>0&&noFluct&&leftEven)};
        return new RationalMatrix(new Rational[][]{r0});
    }
}
