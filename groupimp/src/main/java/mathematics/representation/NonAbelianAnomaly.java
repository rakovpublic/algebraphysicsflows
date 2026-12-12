package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 44 (T1002, T1003, T1006 partial; original Tasks 30, 31, 34). Non-abelian perturbative anomalies of the OPERATOR-DERIVED Dixon
 * gauge algebra g = colour (+) chiral weak (+) derived abelian family, acting on the actual carrier T with chirality Gamma = Gamma_3 and
 * complex structure J (all from {@link DixonWeakColourLattice}; no charges, generators or content are supplied).
 *
 * <p>For anti-Hermitian complex-linear generators the 4D consistent anomaly obtained by the Stora-Zumino descent from the Chern character is
 * proportional to the symmetric invariant cubic D(x,y,z) = Str_C(x {y,z}); on the real carrier with complex structure J this is
 * D(x,y,z) = Tr_R(Gamma J x {y,z}) up to a nonzero constant. Wess-Zumino consistency holds for every symmetric invariant cubic, and the
 * descent map Inv_3(g) -> H^{1,4}(s|d) is the standard source of the non-trivial ghost-number-one classes for reductive g. Scope: the
 * certificate computes Inv_3(g) exactly (solving the invariance equations on the actual structure constants) and the actual anomaly
 * cubic D; it does NOT recompute the full jet-space H^{1,4}(s|d) (the LocalBRSTCohomology sector dimensions are far beyond the enumeration
 * bound for dim g = 17). Global: the SU(2) Witten anomaly is the parity of the number of chiral doublets.</p>
 */
public final class NonAbelianAnomaly {
    private NonAbelianAnomaly() {}
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }

    /**
     * Rows (8 columns):
     * 0: [dim g, dim colour, dim weak, dim abelian, flag(g = colour + weak + abelian with commuting summands), dim Inv_3(g), flag(D in Inv_3(g)),
     *     flag(dim Inv_3 = 1 + 2m + C(m+2,3), m = abelian dimension: su(3) d-symbol, su(2) none, mixed Killing x u(1), Sym^3 u(1)^m)];
     * 1: [flag(D vanishes on colour^3), #nonzero colour^3 entries, flag(D vanishes on weak^3), flag(D vanishes on colour x weak x anything),
     *     rank of the linear (mixed + gravitational) anomaly conditions on the abelian family, flag(D(X,Y,Z_k) = r_k Tr(XY) on colour),
     *     #chiral doublets (rank P+ / 4), flag(Witten SU(2) anomaly absent: even)];
     * 2: colour^2-Z_k ratios r33_k (k < 6); 3: weak^2-Z_k ratios r22_k; 4: gravitational Tr(Gamma J Z_k);
     * 5: [dim of the abelian directions solving the linear conditions, #nonzero polarised cubic coefficients on that kernel, flag(cubic anomaly
     *     vanishes identically there), #kernel basis directions with Tr(P+ (JZ)^2) != Tr(P- (JZ)^2) (chirally asymmetric), 0, 0, 0, 0].
     */
    public static RationalMatrix certificate(int u) {
        DixonWeakColourLattice.Data d=DixonWeakColourLattice.data(u);
        return certificate(d.colour,d.w,d.gamma,d.J,d.pPlus);
    }
    /**
     * Session 45 (T1003 extension): the same classifier on an arbitrary carrier of real dimension n = gamma.n with its own colour, chiral
     * weak, chirality and complex structure (used for the Two-Tier carrier in {@link TwoTierGaugeLattice#abelianLatticeCertificate}).
     * The abelian family is recomputed on that carrier (skew centre of Comm(colour, weak, Gamma, J)); nothing is transferred from Dixon.
     */
    public static RationalMatrix certificate(List<Op> col,List<Op> weak,Op gamma,Op J,Op pPlus) {
        int n=gamma.n; final Op dGamma=gamma,dJ=J,dP=pPlus;
        List<Op> cg2=new ArrayList<>(col); cg2.addAll(weak); cg2.add(gamma); cg2.add(J);
        List<Op> ab=SparseOperatorAlgebra.centre(SparseOperatorAlgebra.commutant(cg2,n),true);
        List<Op> g=new ArrayList<>(col); g.addAll(weak); g.addAll(ab); int dg=g.size(),m=ab.size(),nc=col.size(),nw=weak.size();
        if(SparseOperatorAlgebra.spanDimension(g)!=dg) throw MathFailure.undefined("Gauge generators are dependent");
        boolean direct=true; for(int i=0;i<dg;i++) for(int j=0;j<i;j++) { boolean ci=i<nc,cj=j<nc,wi=i>=nc&&i<nc+nw,wj=j>=nc&&j<nc+nw; if((ci&&cj)||(wi&&wj)) continue; direct&=g.get(i).commutesWith(g.get(j)); }
        // structure constants in the basis g
        Echelon span=new Echelon(n*n); for(Op x:g) span.add(flatDense(x));
        Rational[][][] f=new Rational[dg][dg][]; for(int i=0;i<dg;i++) for(int j=0;j<dg;j++) { Rational[] c=span.coordinates(flatDense(g.get(i).bracket(g.get(j)))); if(c==null) throw MathFailure.undefined("g is not closed"); f[i][j]=c; }
        // Echelon coordinates refer to the order of insertion: span was filled with g in order and all were independent
        // anomaly cubic D(a,b,c) = Tr(Gamma J a {b, c})
        Op gj=dGamma.multiply(dJ); Map<String,Rational> D=new HashMap<>();
        for(int a=0;a<dg;a++) for(int b=a;b<dg;b++) for(int c=b;c<dg;c++) { Op bc=g.get(b).multiply(g.get(c)).add(g.get(c).multiply(g.get(b))); D.put(a+","+b+","+c,gj.multiply(g.get(a)).multiply(bc).trace()); }
        // symmetric cubic unknowns
        List<int[]> mon=new ArrayList<>(); Map<String,Integer> mi=new HashMap<>(); for(int a=0;a<dg;a++) for(int b=a;b<dg;b++) for(int c=b;c<dg;c++) { mi.put(a+","+b+","+c,mon.size()); mon.add(new int[]{a,b,c}); }
        SparseRationalSystem inv=new SparseRationalSystem(mon.size());
        for(int w=0;w<dg;w++) for(int[] t:mon) { // invariance: d([w,a],b,c) + d(a,[w,b],c) + d(a,b,[w,c]) = 0 for every monomial (a<=b<=c)
            Map<Integer,Rational> eq=new HashMap<>();
            for(int slot=0;slot<3;slot++) { Rational[] br=f[w][t[slot]]; for(int k=0;k<dg;k++) if(br[k].signum()!=0) { int[] s=t.clone(); s[slot]=k; Arrays.sort(s); eq.merge(mi.get(s[0]+","+s[1]+","+s[2]),br[k],Rational::add); } }
            eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) inv.add(eq); }
        int invDim=inv.nullity(); Rational[] dv=new Rational[mon.size()]; for(int k=0;k<mon.size();k++) { int[] t=mon.get(k); dv[k]=D.get(t[0]+","+t[1]+","+t[2]); }
        boolean dInv=inv.annihilates(dv);
        int expected=1+2*m+m*(m+1)*(m+2)/6;
        boolean c3=true; int nz=0; for(int a=0;a<nc;a++) for(int b=a;b<nc;b++) for(int c=b;c<nc;c++) if(D.get(a+","+b+","+c).signum()!=0) { c3=false; nz++; }
        boolean w3=true; for(int a=nc;a<nc+nw;a++) for(int b=a;b<nc+nw;b++) for(int c=b;c<nc+nw;c++) w3&=D.get(a+","+b+","+c).signum()==0;
        boolean cw=true; for(int a=0;a<nc;a++) for(int b=nc;b<nc+nw;b++) for(int c=0;c<dg;c++) { int[] s={a,b,c}; Arrays.sort(s); cw&=D.get(s[0]+","+s[1]+","+s[2]).signum()==0; }
        Rational[] r33=new Rational[m],r22=new Rational[m],grav=new Rational[m]; boolean prop=true;
        for(int k=0;k<m;k++) { int z=nc+nw+k; r33[k]=ratio(D,g,0,nc,z); r22[k]=ratio(D,g,nc,nc+nw,z); if(r33[k]==null||r22[k]==null) { prop=false; r33[k]=r33[k]==null?Rational.ZERO:r33[k]; r22[k]=r22[k]==null?Rational.ZERO:r22[k]; } grav[k]=gj.multiply(g.get(z)).trace(); }
        SparseRationalSystem lin=new SparseRationalSystem(m); lin.add(r33.clone()); lin.add(r22.clone()); lin.add(grav.clone());
        int doublets=dP.trace().numerator().intValueExact()/4;
        Rational[] r0={Rational.of(dg),Rational.of(nc),Rational.of(nw),Rational.of(m),fl(direct),Rational.of(invDim),fl(dInv),fl(invDim==expected)};
        Rational[] r1={fl(c3),Rational.of(nz),fl(w3),fl(cw),Rational.of(lin.rank()),fl(prop),Rational.of(doublets),fl(doublets%2==0)};
        // anomaly-free abelian directions: kernel of the linear conditions, and the cubic sum_{abc} y_a y_b y_c D(Z_a,Z_b,Z_c) on it
        List<mathematics.linear.RationalVector> ker=lin.nullspace(); int kd=ker.size(); int nzCubic=0;
        for(int a=0;a<kd;a++) for(int b=a;b<kd;b++) for(int c=b;c<kd;c++) { Rational coef=Rational.ZERO; // polarised value D(y_a, y_b, y_c)
            for(int i=0;i<m;i++) for(int j=0;j<m;j++) for(int k=0;k<m;k++) { Rational w=ker.get(a).get(i).multiply(ker.get(b).get(j)).multiply(ker.get(c).get(k)); if(w.signum()==0) continue; int[] s={nc+nw+i,nc+nw+j,nc+nw+k}; Arrays.sort(s); coef=coef.add(w.multiply(D.get(s[0]+","+s[1]+","+s[2]))); }
            if(coef.signum()!=0) nzCubic++; }
        // chirality of the kernel directions: Tr(P+ (J Z)^2) versus Tr(P- (J Z)^2) for each kernel basis vector
        int chiral=0; Op pm=Op.identity(n).subtract(dP);
        for(mathematics.linear.RationalVector y:ker) { Op z=new Op(n); for(int i=0;i<m;i++) if(y.get(i).signum()!=0) z=z.add(ab.get(i).scale(y.get(i))); Op jz=dJ.multiply(z); Op sq=jz.multiply(jz);
            if(!dP.multiply(sq).trace().equals(pm.multiply(sq).trace())) chiral++; }
        Rational[] r5={Rational.of(kd),Rational.of(nzCubic),fl(nzCubic==0),Rational.of(chiral),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,pad(r33),pad(r22),pad(grav),r5});
    }

    /**
     * Session 45 T1028 / T1002 (original Task 30): structural Lie-algebra-cohomology input of the local BRST descent for the operator-derived
     * gauge algebra g of {@link #certificate(int)} (colour + chiral weak + skew-central abelian family on the Dixon carrier). Exact: centre,
     * derived algebra, Killing inertia on [g,g], centroid and ideal decomposition, dim (Lambda^k s*)^s = H^k(s) of every simple ideal s,
     * Kuenneth H^3(g), H^5(g) with Lambda(z*), direct invariant-cochain counts for k = 3 and k = 5 on the full 17-dimensional g, and the
     * Chern-Weil count of symmetric invariant cubics from the computed primitive degrees, compared with the computed Inv_3(g).
     * By the Barnich-Brandt-Henneaux classification (Phys. Rep. 338 (2000) 439, Sec. 12-13) the antifield-independent part of H^{1,4}(s|d)
     * for a reductive g is in bijection with these cubic Casimirs (degree-5 primitives of the semisimple part plus the abelian classes
     * C^A F^B F^C with totally symmetric coefficients, the non-symmetric part being trivial by Bardeen counterterms). Rows (10 columns):
     * 0: [dim g, dim centre, dim [g,g], n+, n-, n0 of the Killing form on [g,g], dim centroid of [g,g], #ideals of [g,g], 0, 0];
     * 1: [ideal dimensions and field degrees: d1, deg1, d2, deg2, ... (padded)];
     * 2, 3: [dim (Lambda^k s*)^s, k = 0..min(9, dim s)] for the two largest simple ideals (padded);
     * 4: [H^3(g) Kuenneth, H^3(g) direct, H^5(g) Kuenneth, H^5(g) direct, #quadratic Casimirs (t^3 primitives), #cubic Casimirs (t^5 primitives),
     *     Chern-Weil count of Inv_3 = P5 + P3 m + C(m+2,3), computed Inv_3(g), flag(equal), flag(anomaly cubic D in Inv_3)].
     */
    public static RationalMatrix lieCohomologyCertificate(int u) {
        DixonWeakColourLattice.Data d=DixonWeakColourLattice.data(u);
        List<Op> cg2=new ArrayList<>(d.colour); cg2.addAll(d.w); cg2.add(d.gamma); cg2.add(d.J);
        List<Op> ab=SparseOperatorAlgebra.centre(SparseOperatorAlgebra.commutant(cg2,64),true);
        List<Op> g=new ArrayList<>(d.colour); g.addAll(d.w); g.addAll(ab); int m=ab.size();
        LieStructure ls=LieStructure.of(g);
        Rational[] r0=Echelon.zeros(10); r0[0]=Rational.of(ls.dim); r0[1]=Rational.of(ls.centre); r0[2]=Rational.of(ls.derived); r0[3]=Rational.of(ls.killingInertiaDerived[0]); r0[4]=Rational.of(ls.killingInertiaDerived[1]); r0[5]=Rational.of(ls.killingInertiaDerived[2]); r0[6]=Rational.of(ls.centroid); r0[7]=Rational.of(ls.ideals.size());
        Rational[] r1=Echelon.zeros(10); for(int i=0;i<ls.ideals.size()&&2*i+1<10;i++) { r1[2*i]=Rational.of(ls.ideals.get(i)[0]); r1[2*i+1]=Rational.of(ls.ideals.get(i)[1]); }
        // per-ideal invariant cochains, ordered as in ls.ideals (sorted by dimension); recompute each ideal's own Lie structure
        List<int[]> h=new ArrayList<>(); List<List<Rational[]>> bases=new ArrayList<>(ls.idealBases); bases.sort((x,y)->y.size()-x.size());
        for(List<Rational[]> ib:bases) h.add(LieStructure.of(ls.subalgebra(ib)).invariantCochains());
        Rational[] r2=Echelon.zeros(10),r3=Echelon.zeros(10); if(h.size()>0) for(int k=0;k<h.get(0).length&&k<10;k++) r2[k]=Rational.of(h.get(0)[k]); if(h.size()>1) for(int k=0;k<h.get(1).length&&k<10;k++) r3[k]=Rational.of(h.get(1)[k]);
        // Kuenneth with Lambda(centre*) of dimension ls.centre
        long[] poly={1}; for(int[] hk:h) poly=mul(poly,hk); int[] lam=new int[ls.centre+1]; for(int k=0;k<=ls.centre;k++) lam[k]=(int)binom(ls.centre,k); poly=mul(poly,lam);
        long h3=poly.length>3?poly[3]:0,h5=poly.length>5?poly[5]:0;
        int h3d=ls.invariantCochains(3),h5d=ls.invariantCochains(5);
        int p3=0,p5=0; for(int[] hk:h) { if(hk.length>3&&hk[3]>0) p3++; if(hk.length>5&&hk[5]>0) p5++; }
        long cw=p5+(long)p3*m+binom(m+2,3);
        RationalMatrix base=certificate(u); int inv3=base.get(0,5).numerator().intValueExact(); boolean dIn=base.get(0,6).equals(Rational.ONE);
        Rational[] r4={Rational.of(h3),Rational.of(h3d),Rational.of(h5),Rational.of(h5d),Rational.of(p3),Rational.of(p5),Rational.of(cw),Rational.of(inv3),fl(cw==inv3),fl(dIn)};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3,r4});
    }
    static long[] mul(long[] a,int[] b) { long[] r=new long[a.length+b.length-1]; for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) r[i+j]+=a[i]*b[j]; return r; }
    static long binom(int n,int k) { if(k<0||k>n) return 0; long r=1; for(int i=0;i<k;i++) r=r*(n-i)/(i+1); return r; }
    static Rational[] pad(Rational[] a) { Rational[] r=Echelon.zeros(Math.max(8,a.length)); System.arraycopy(a,0,r,0,a.length); return r; }
    static Rational[] flatDense(Op x) { Rational[] r=Echelon.zeros(x.n*x.n); for(Map.Entry<Integer,Rational> e:x.flat().entrySet()) r[e.getKey()]=e.getValue(); return r; }
    /** r with D(X_a, X_b, Z) = r Tr(X_a X_b) for all a, b in [lo, hi), or null when not proportional. */
    static Rational ratio(Map<String,Rational> D,List<Op> g,int lo,int hi,int z) {
        Rational r=null;
        for(int a=lo;a<hi;a++) for(int b=a;b<hi;b++) { int[] s={a,b,z}; Arrays.sort(s); Rational dv=D.get(s[0]+","+s[1]+","+s[2]); Rational tf=g.get(a).multiply(g.get(b)).trace();
            if(tf.signum()==0) { if(dv.signum()!=0) return null; continue; } Rational q=dv.divide(tf); if(r==null) r=q; else if(!r.equals(q)) return null; }
        return r==null?Rational.ZERO:r;
    }
}
