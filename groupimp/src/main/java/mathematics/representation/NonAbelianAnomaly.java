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
        List<Op> col=d.colour,weak=d.w; List<Op> cg2=new ArrayList<>(col); cg2.addAll(weak); cg2.add(d.gamma); cg2.add(d.J);
        List<Op> ab=SparseOperatorAlgebra.centre(SparseOperatorAlgebra.commutant(cg2,64),true);
        List<Op> g=new ArrayList<>(col); g.addAll(weak); g.addAll(ab); int dg=g.size(),m=ab.size(),nc=col.size(),nw=weak.size();
        if(SparseOperatorAlgebra.spanDimension(g)!=dg) throw MathFailure.undefined("Gauge generators are dependent");
        boolean direct=true; for(int i=0;i<dg;i++) for(int j=0;j<i;j++) { boolean ci=i<nc,cj=j<nc,wi=i>=nc&&i<nc+nw,wj=j>=nc&&j<nc+nw; if((ci&&cj)||(wi&&wj)) continue; direct&=g.get(i).commutesWith(g.get(j)); }
        // structure constants in the basis g
        Echelon span=new Echelon(64*64); for(Op x:g) span.add(flatDense(x));
        Rational[][][] f=new Rational[dg][dg][]; for(int i=0;i<dg;i++) for(int j=0;j<dg;j++) { Rational[] c=span.coordinates(flatDense(g.get(i).bracket(g.get(j)))); if(c==null) throw MathFailure.undefined("g is not closed"); f[i][j]=c; }
        // Echelon coordinates refer to the order of insertion: span was filled with g in order and all were independent
        // anomaly cubic D(a,b,c) = Tr(Gamma J a {b, c})
        Op gj=d.gamma.multiply(d.J); Map<String,Rational> D=new HashMap<>();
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
        int doublets=d.pPlus.trace().numerator().intValueExact()/4;
        Rational[] r0={Rational.of(dg),Rational.of(nc),Rational.of(nw),Rational.of(m),fl(direct),Rational.of(invDim),fl(dInv),fl(invDim==expected)};
        Rational[] r1={fl(c3),Rational.of(nz),fl(w3),fl(cw),Rational.of(lin.rank()),fl(prop),Rational.of(doublets),fl(doublets%2==0)};
        // anomaly-free abelian directions: kernel of the linear conditions, and the cubic sum_{abc} y_a y_b y_c D(Z_a,Z_b,Z_c) on it
        List<mathematics.linear.RationalVector> ker=lin.nullspace(); int kd=ker.size(); int nzCubic=0;
        for(int a=0;a<kd;a++) for(int b=a;b<kd;b++) for(int c=b;c<kd;c++) { Rational coef=Rational.ZERO; // polarised value D(y_a, y_b, y_c)
            for(int i=0;i<m;i++) for(int j=0;j<m;j++) for(int k=0;k<m;k++) { Rational w=ker.get(a).get(i).multiply(ker.get(b).get(j)).multiply(ker.get(c).get(k)); if(w.signum()==0) continue; int[] s={nc+nw+i,nc+nw+j,nc+nw+k}; Arrays.sort(s); coef=coef.add(w.multiply(D.get(s[0]+","+s[1]+","+s[2]))); }
            if(coef.signum()!=0) nzCubic++; }
        // chirality of the kernel directions: Tr(P+ (J Z)^2) versus Tr(P- (J Z)^2) for each kernel basis vector
        int chiral=0; Op pm=Op.identity(64).subtract(d.pPlus);
        for(mathematics.linear.RationalVector y:ker) { Op z=new Op(64); for(int i=0;i<m;i++) if(y.get(i).signum()!=0) z=z.add(ab.get(i).scale(y.get(i))); Op jz=d.J.multiply(z); Op sq=jz.multiply(jz);
            if(!d.pPlus.multiply(sq).trace().equals(pm.multiply(sq).trace())) chiral++; }
        Rational[] r5={Rational.of(kd),Rational.of(nzCubic),fl(nzCubic==0),Rational.of(chiral),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,pad(r33),pad(r22),pad(grav),r5});
    }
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
