package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.io.Serializable;
import java.util.*;

/** Explicit weak tensor action on finite algebra-valued fields, NOT an internal
 * gauge or multiplicative spacetime map. Field coordinates reuse Mat(Q).
 * Source: M_N(Q), target: End_Q(A^N), rho(K)f = K f. A is the ACTUAL
 * O(Q) or Dixon-Z2 algebra, never an associative replacement for its product.
 * CDT indices are cochains, CST indices order elements, CFS indices atoms.
 */
public final class FiniteAlgebraFieldAction implements Serializable {
    private static final long serialVersionUID=1L;
    private final CCDRFinitePath.Spacetime spacetime;
    private final CCDRFinitePath.AlgebraicRoute route;
    private final RationalMatrix kernel;
    private FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime s,CCDRFinitePath.AlgebraicRoute a,RationalMatrix k) {
        spacetime=Objects.requireNonNull(s); route=Objects.requireNonNull(a); kernel=Objects.requireNonNull(k);
        if(k.rows()!=k.columns()) throw MathFailure.invalid("Square geometric operator required");
    }
    public static FiniteAlgebraFieldAction cdt(FiniteCausalTriangulation t,CCDRFinitePath.AlgebraicRoute a) {
        return new FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime.CDT,a,new CDTSpectralOperator(t).getDiracOperator());
    }
    public static FiniteAlgebraFieldAction cst(FiniteCausalSet t,CCDRFinitePath.AlgebraicRoute a) {
        return new FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime.CST,a,new CSTDiscreteOperator(t).getDiscreteOperator());
    }
    public static FiniteAlgebraFieldAction cfs(FiniteCausalFermionSystem t,CCDRFinitePath.AlgebraicRoute a) {
        return new FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime.CFS,a,new CFSOperatorExpansion(t,0).computeHessian().get(0));
    }
    /** Supplied scalar operator in the SAME finite field space. No geometry is inferred. */
    public FiniteAlgebraFieldAction withKernel(RationalMatrix k) {
        if(k.rows()!=kernel.rows() || k.columns()!=kernel.columns()) throw MathFailure.invalid("Kernel context dimensions differ");
        return new FiniteAlgebraFieldAction(spacetime,route,k);
    }
    public CCDRFinitePath.Spacetime spacetime() { return spacetime; }
    public CCDRFinitePath.AlgebraicRoute route() { return route; }
    public int algebraDimension() { return route==CCDRFinitePath.AlgebraicRoute.DAO?8:128; }
    public RationalMatrix kernel() { return kernel; }
    private void field(RationalMatrix f) {
        if(f.rows()!=kernel.rows() || f.columns()!=algebraDimension()) throw MathFailure.invalid("Field must have N rows and the actual algebra coordinate dimension");
    }
    public RationalMatrix apply(RationalMatrix f) { field(f); return kernel.multiply(f); }
    /** Reuses native nonassociative multiplication point by point. */
    public RationalMatrix pointwiseProduct(RationalMatrix f,RationalMatrix g) {
        field(f); field(g); Rational[][] result=new Rational[f.rows()][algebraDimension()];
        for(int i=0;i<f.rows();i++) {
            if(route==CCDRFinitePath.AlgebraicRoute.DAO) {
                // Native toVector/fromVector mean PURE IMAGINARY seven-vectors;
                // full fields use the existing eight-coordinate constructor/accessor.
                Rational[] x=new Rational[8],y=new Rational[8];
                for(int j=0;j<8;j++) { x[j]=f.get(i,j); y[j]=g.get(i,j); }
                RationalOctonion value=new RationalOctonion(x).multiply(new RationalOctonion(y));
                for(int j=0;j<8;j++) result[i][j]=value.coordinate(j);
            } else {
                RationalVector value=RationalDixonZ2.fromVector(f.row(i)).multiply(RationalDixonZ2.fromVector(g.row(i))).toVector();
                for(int j=0;j<algebraDimension();j++) result[i][j]=value.get(j);
            }
        }
        return new RationalMatrix(result);
    }
    /** Pair potential W_ij=||f_i f_j-f_j f_i||^2 in the declared coordinate
     * metric, using the ACTUAL native product. Nonnegative, symmetric, zero
     * diagonal; constant fields have zero energy and do not select a vacuum. */
    public RationalMatrix nativeCommutatorPotential(RationalMatrix f) {
        return nativePairPotential(f,false);
    }
    /** W_ij=||f_i f_j+f_j f_i||^2, actual native product, declared coordinate
     * metric. Unlike commutators the diagonal generally is nonzero. The
     * imaginary-octonion moment theorem does NOT extend to all Dixon fibres. */
    public RationalMatrix nativeAnticommutatorPotential(RationalMatrix f) {
        return nativePairPotential(f,true);
    }
    /** Native *-involution of one row: octonion conjugation on the DA/O carrier, the
     * crossed-product conjugate (u*=u, odd block alpha(b*)) on Dixon-Z2. */
    private RationalVector involution(RationalVector row) {
        int d=algebraDimension();
        if(route==CCDRFinitePath.AlgebraicRoute.DAO) {
            Rational[] x=new Rational[d];
            for(int k=0;k<d;k++) x[k]=row.get(k);
            RationalOctonion c=new RationalOctonion(x).conjugate();
            Rational[] v=new Rational[d];
            for(int k=0;k<d;k++) v[k]=c.coordinate(k);
            return new RationalVector(v);
        }
        return RationalDixonZ2.fromVector(row).conjugate().toVector();
    }
    /** Native product of two algebra-valued rows in the declared carrier. */
    private RationalVector algebraProduct(RationalVector x,RationalVector y) {
        if(route==CCDRFinitePath.AlgebraicRoute.DAO) {
            Rational[] a=new Rational[8],b=new Rational[8];
            for(int k=0;k<8;k++) { a[k]=x.get(k); b[k]=y.get(k); }
            RationalOctonion value=new RationalOctonion(a).multiply(new RationalOctonion(b));
            Rational[] v=new Rational[8];
            for(int k=0;k<8;k++) v[k]=value.coordinate(k);
            return new RationalVector(v);
        }
        return RationalDixonZ2.fromVector(x).multiply(RationalDixonZ2.fromVector(y)).toVector();
    }
    /** Row [||x-x*||^2, ||x+x*||^2] per field component. The first entry is the
     * Hermitian defect; it vanishes exactly on the self-adjoint locus, the second
     * exactly on the anti-self-adjoint locus. Native involution, no matrix model. */
    public RationalMatrix nativeInvolutionDefects(RationalMatrix f) {
        field(f); int n=f.rows(); Rational[][] out=new Rational[n][2];
        for(int i=0;i<n;i++) {
            RationalVector x=f.row(i),xs=involution(x);
            RationalVector d=x.add(xs.scale(Rational.of(-1))),s=x.add(xs);
            out[i][0]=d.dot(d); out[i][1]=s.dot(s);
        }
        return new RationalMatrix(out);
    }
    /** (x+x*)/2 in the actual carrier. Projects the field to the self-adjoint locus;
     * this is a domain restriction, not a gauge choice. */
    public RationalMatrix nativeHermitianProjection(RationalMatrix f) {
        field(f); int n=f.rows(),d=algebraDimension(); Rational[][] out=new Rational[n][d];
        for(int i=0;i<n;i++) {
            RationalVector h=f.row(i).add(involution(f.row(i))).scale(Rational.of(1,2));
            for(int k=0;k<d;k++) out[i][k]=h.get(k);
        }
        return new RationalMatrix(out);
    }
    /** Row [||x^2||^2, ||x-x*||^2, ||x+x*||^2]. A zero first entry (a null-product
     * or nilpotent field) forces a STRICTLY positive involution defect in the native
     * Dixon-Z2 algebra: no nonzero self-adjoint or anti-self-adjoint square-zero
     * element exists. This is the explicit Task100 test against the Task099 plane. */
    public RationalMatrix nativeNullProductCertificate(RationalMatrix f) {
        field(f); int n=f.rows(); Rational[][] out=new Rational[n][3];
        for(int i=0;i<n;i++) {
            RationalVector x=f.row(i),xs=involution(x);
            RationalVector sq=algebraProduct(x,x);
            RationalVector d=x.add(xs.scale(Rational.of(-1))),s=x.add(xs);
            out[i][0]=sq.dot(sq); out[i][1]=d.dot(d); out[i][2]=s.dot(s);
        }
        return new RationalMatrix(out);
    }
    /** Pair anticommutator potential of the SELF-ADJOINT projections of the supplied
     * field rows. On the self-adjoint locus the Task099 null-product measures are
     * absent, and the centred energy is strictly bounded below (Task100). */
    public RationalMatrix nativeHermitianAnticommutatorPotential(RationalMatrix f) {
        return nativePairPotential(nativeHermitianProjection(f),true);
    }
    /** One row of exact residuals over the supplied rows: [max ||(xy)*-y*x*||^2,
     * max (|<x*,y*> - <x,y>|)^2, max ||x**-x||^2]. Verifies that the native
     * involution is an anti-automorphism and an isometry on the actual carrier. */
    public RationalMatrix nativeInvolutionCertificate(RationalMatrix f) {        field(f); int n=f.rows(),d=algebraDimension();
        Rational worstAnti=Rational.ZERO,worstIso=Rational.ZERO,worstStar=Rational.ZERO;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
            RationalVector x=f.row(i),y=f.row(j);
            RationalVector xs=involution(x),ys=involution(y);
            RationalVector r=involution(algebraProduct(x,y)).add(algebraProduct(ys,xs).scale(Rational.of(-1)));
            Rational anti=r.dot(r);
            if(anti.compareTo(worstAnti)>0) worstAnti=anti;
            Rational diff=xs.dot(ys).subtract(x.dot(y)),iso=diff.multiply(diff);
            if(iso.compareTo(worstIso)>0) worstIso=iso;
            RationalVector s=involution(xs).add(x.scale(Rational.of(-1)));
            Rational star=s.dot(s);
            if(star.compareTo(worstStar)>0) worstStar=star;
        }
        return new RationalMatrix(new Rational[][]{{worstAnti,worstIso,worstStar}});
    }
    /** One row [max ||L_x^T - L_{x*}||_F^2] over the supplied rows. This is the
     * exact adjoint identity <xy,z>=<y,x*z> used in the nilpotent exclusion:
     * L_x^T = L_{x*} for the declared coordinate inner product. */
    public RationalMatrix nativeAdjointCertificate(RationalMatrix f) {
        field(f); int n=f.rows(); Rational worst=Rational.ZERO;
        for(int i=0;i<n;i++) {
            RationalVector x=f.row(i);
            RationalMatrix residual=leftMultiplicationMatrix(x).transpose()
                    .subtract(leftMultiplicationMatrix(involution(x)));
            Rational value=squaredFrobenius(residual);
            if(value.compareTo(worst)>0) worst=value;
        }
        return new RationalMatrix(new Rational[][]{{worst}});
    }
    private RationalMatrix leftMultiplicationMatrix(RationalVector x) {
        if(route==CCDRFinitePath.AlgebraicRoute.DAO) {
            Rational[] v=new Rational[8]; for(int k=0;k<8;k++) v[k]=x.get(k);
            return new RationalOctonion(v).leftMultiplicationMatrix();
        }
        return RationalDixonZ2.fromVector(x).leftMultiplicationMatrix();
    }
    private static Rational squaredFrobenius(RationalMatrix m) {
        Rational total=Rational.ZERO;
        for(int r=0;r<m.rows();r++) for(int c=0;c<m.columns();c++) {
            Rational value=m.get(r,c); total=total.add(value.multiply(value));
        }
        return total;
    }
    // ------------------------------------------------------------------
    // Task103: native trace form tau(y)=<1,y> and the Hermitian defect identity.
    // ------------------------------------------------------------------
    /** Row [||x||^2, tau(x^2), ||x-x*||^2, ||x+x*||^2, r_-, r_+] per field component,
     * where tau(y)=<1,y> is the coefficient of the native unit and
     * r_-=||x-x*||^2-2(||x||^2-tau(x^2)), r_+=||x+x*||^2-2(||x||^2+tau(x^2)).
     * Both residuals vanish identically on both carriers (Task103): the involution
     * penalty is the native trace potential -2 tau(x^2) on the unit sphere. */
    public RationalMatrix nativeTraceFormCertificate(RationalMatrix f) {
        field(f); int n=f.rows(); Rational[][] out=new Rational[n][6]; Rational two=Rational.of(2);
        for(int i=0;i<n;i++) {
            RationalVector x=f.row(i),xs=involution(x);
            RationalVector d=x.add(xs.scale(Rational.of(-1))),s=x.add(xs);
            Rational norm=x.dot(x),tau=algebraProduct(x,x).get(0),dm=d.dot(d),dp=s.dot(s);
            out[i][0]=norm; out[i][1]=tau; out[i][2]=dm; out[i][3]=dp;
            out[i][4]=dm.subtract(two.multiply(norm.subtract(tau)));
            out[i][5]=dp.subtract(two.multiply(norm.add(tau)));
        }
        return new RationalMatrix(out);
    }
    /** One row [E, mean ||x-x*||^2, mean tau(x^2), mean ||x||^2] for the UNIFORM
     * probability measure on the supplied rows, with E=(1/N^2) sum ||x_i x_j+x_j x_i||^2.
     * The penalised Task103 functional is E+lambda*(mean defect); lambda is left to
     * the caller so that no coupling is inserted here. */
    public RationalMatrix nativeUniformMeasureEnergies(RationalMatrix f) {
        RationalMatrix w=nativePairPotential(f,true); int n=f.rows();
        Rational e=Rational.ZERO,d=Rational.ZERO,t=Rational.ZERO,q=Rational.ZERO;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) e=e.add(w.get(i,j));
        RationalMatrix c=nativeTraceFormCertificate(f);
        for(int i=0;i<n;i++) { q=q.add(c.get(i,0)); t=t.add(c.get(i,1)); d=d.add(c.get(i,2)); }
        Rational inv=Rational.of(1,n);
        return new RationalMatrix(new Rational[][]{{e.multiply(inv).multiply(inv),d.multiply(inv),t.multiply(inv),q.multiply(inv)}});
    }
    // ------------------------------------------------------------------
    // Task104-106: carrier-level operations on lists of algebra elements.
    // Rows are elements; 8 columns = O(Q), 128 columns = Dixon-Z2 real form.
    // ------------------------------------------------------------------
    private static CCDRFinitePath.AlgebraicRoute carrierRoute(RationalMatrix rows) {
        if(rows.columns()==8) return CCDRFinitePath.AlgebraicRoute.DAO;
        if(rows.columns()==128) return CCDRFinitePath.AlgebraicRoute.TWO_TIER;
        throw MathFailure.invalid("Element rows must have 8 (O(Q)) or 128 (Dixon-Z2) coordinates");
    }
    private static RationalVector carrierProduct(CCDRFinitePath.AlgebraicRoute r,RationalVector x,RationalVector y) {
        if(r==CCDRFinitePath.AlgebraicRoute.DAO) {
            Rational[] a=new Rational[8],b=new Rational[8];
            for(int k=0;k<8;k++) { a[k]=x.get(k); b[k]=y.get(k); }
            RationalOctonion value=new RationalOctonion(a).multiply(new RationalOctonion(b));
            Rational[] v=new Rational[8]; for(int k=0;k<8;k++) v[k]=value.coordinate(k);
            return new RationalVector(v);
        }
        return RationalDixonZ2.fromVector(x).multiply(RationalDixonZ2.fromVector(y)).toVector();
    }
    private static RationalVector unitVector(int d,int k) {
        Rational[] v=new Rational[d]; Arrays.fill(v,Rational.ZERO); v[k]=Rational.ONE; return new RationalVector(v);
    }
    /** Matrix of z -> x z (left) or z -> z x (right) in the declared basis, from the native product. */
    private static RationalMatrix carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute r,RationalVector x,boolean left) {
        int d=x.dimension(); Rational[][] m=new Rational[d][d];
        for(int c=0;c<d;c++) {
            RationalVector z=unitVector(d,c),p=left?carrierProduct(r,x,z):carrierProduct(r,z,x);
            for(int k=0;k<d;k++) m[k][c]=p.get(k);
        }
        return new RationalMatrix(m);
    }
    /** Zero-skipping exact product; the regular-representation matrices are signed-permutation sparse. */
    private static RationalMatrix sparseMultiply(RationalMatrix a,RationalMatrix b) {
        int n=a.rows(),k=a.columns(),m=b.columns(); Rational[][] out=new Rational[n][m];
        for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<n;i++) for(int l=0;l<k;l++) {
            Rational av=a.get(i,l); if(av.signum()==0) continue;
            for(int j=0;j<m;j++) { Rational bv=b.get(l,j); if(bv.signum()!=0) out[i][j]=out[i][j].add(av.multiply(bv)); }
        }
        return new RationalMatrix(out);
    }
    private static RationalVector anticommutator(CCDRFinitePath.AlgebraicRoute r,RationalVector x,RationalVector y) {
        return carrierProduct(r,x,y).add(carrierProduct(r,y,x));
    }
    /** N x N 0/1 matrix: entry 1 iff i != j and x_i x_j + x_j x_i = 0 in the actual product. */
    public static RationalMatrix anticommutationGraph(RationalMatrix rows) {
        CCDRFinitePath.AlgebraicRoute r=carrierRoute(rows); int n=rows.rows(); Rational[][] out=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++)
            out[i][j]=(i!=j && isZeroVector(anticommutator(r,rows.row(i),rows.row(j))))?Rational.ONE:Rational.ZERO;
        return new RationalMatrix(out);
    }
    /** One row [max_ij ||L_xi L_xj + L_xj L_xi - 2<xi,xj> I||_F^2,
     *           max_ij ||R_xi R_xj + R_xj R_xi - 2<xi,xj> I||_F^2,
     *           max_ij ||xi xj + xj xi - 2<xi,xj> 1||^2].
     * All three vanish iff the rows span a spin factor whose left and right regular
     * actions are genuine (associative) Clifford representations. */
    public static RationalMatrix cliffordSystemCertificate(RationalMatrix rows) {
        CCDRFinitePath.AlgebraicRoute r=carrierRoute(rows); int n=rows.rows(),d=rows.columns();
        List<RationalMatrix> l=new ArrayList<>(),rr=new ArrayList<>();
        for(int i=0;i<n;i++) { l.add(carrierMultiplicationMatrix(r,rows.row(i),true)); rr.add(carrierMultiplicationMatrix(r,rows.row(i),false)); }
        Rational wl=Rational.ZERO,wr=Rational.ZERO,ws=Rational.ZERO; RationalMatrix id=RationalMatrix.identity(d);
        for(int i=0;i<n;i++) for(int j=i;j<n;j++) {
            Rational two=Rational.of(2).multiply(rows.row(i).dot(rows.row(j)));
            RationalMatrix a=sparseMultiply(l.get(i),l.get(j)).add(sparseMultiply(l.get(j),l.get(i))).subtract(id.scale(two));
            RationalMatrix b=sparseMultiply(rr.get(i),rr.get(j)).add(sparseMultiply(rr.get(j),rr.get(i))).subtract(id.scale(two));
            RationalVector s=anticommutator(r,rows.row(i),rows.row(j)).add(unitVector(d,0).scale(two.negate()));
            wl=max(wl,squaredFrobenius(a)); wr=max(wr,squaredFrobenius(b)); ws=max(ws,s.dot(s));
        }
        return new RationalMatrix(new Rational[][]{{wl,wr,ws}});
    }
    private static boolean isZeroVector(RationalVector v) { for(int k=0;k<v.dimension();k++) if(v.get(k).signum()!=0) return false; return true; }
    private static Rational max(Rational a,Rational b) { return a.compareTo(b)>=0?a:b; }
    /** The 64 real basis vectors of the Dixon-Z2 real form fixed by the native involution. */
    public static RationalMatrix dixonHermitianBasis() {
        List<Rational[]> out=new ArrayList<>();
        for(int k=0;k<128;k++) {
            RationalVector e=unitVector(128,k);
            if(RationalDixonZ2.fromVector(e).conjugate().toVector().equals(e)) {
                Rational[] row=new Rational[128]; for(int c=0;c<128;c++) row[c]=e.get(c); out.add(row);
            }
        }
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }
    /** Rows [size, number of maximal cliques] of the exact anticommutation graph on
     * the 64 self-adjoint Dixon basis units (Bron-Kerbosch with pivoting). The
     * clique number is the Motzkin-Straus denominator of Task104. */
    public static RationalMatrix dixonHermitianCliqueProfile() {
        RationalMatrix g=anticommutationGraph(dixonHermitianBasis()); int n=g.rows();
        List<BitSet> adj=new ArrayList<>();
        for(int i=0;i<n;i++) { BitSet b=new BitSet(n); for(int j=0;j<n;j++) if(g.get(i,j).signum()!=0) b.set(j); adj.add(b); }
        TreeMap<Integer,Integer> counts=new TreeMap<>();
        BitSet all=new BitSet(n); all.set(0,n);
        bronKerbosch(0,all,new BitSet(n),adj,counts);
        Rational[][] out=new Rational[counts.size()][2]; int i=0;
        for(Map.Entry<Integer,Integer> e:counts.entrySet()) { out[i][0]=Rational.of(e.getKey()); out[i][1]=Rational.of(e.getValue()); i++; }
        return new RationalMatrix(out);
    }
    private static void bronKerbosch(int size,BitSet p,BitSet x,List<BitSet> adj,Map<Integer,Integer> counts) {
        if(p.isEmpty() && x.isEmpty()) { counts.merge(size,1,Integer::sum); return; }
        BitSet px=(BitSet)p.clone(); px.or(x); int pivot=-1,best=-1;
        for(int u=px.nextSetBit(0);u>=0;u=px.nextSetBit(u+1)) { BitSet t=(BitSet)p.clone(); t.and(adj.get(u)); if(t.cardinality()>best) { best=t.cardinality(); pivot=u; } }
        BitSet cand=(BitSet)p.clone(); cand.andNot(adj.get(pivot));
        for(int v=cand.nextSetBit(0);v>=0;v=cand.nextSetBit(v+1)) {
            BitSet np=(BitSet)p.clone(); np.and(adj.get(v)); BitSet nx=(BitSet)x.clone(); nx.and(adj.get(v));
            bronKerbosch(size+1,np,nx,adj,counts); p.clear(v); x.set(v);
        }
    }
    /** Task106. Rows 0..k-2 are a Clifford system (certified separately); the last row b
     * defines the native complex structure J=R_b (right multiplication). Returns:
     *  row 0: [k-1, dim span{L_a L_c/2}, dim z(J), dim centre, dim derived algebra, ||J^2+I||_F^2]
     *  rows 1..: [phi, multiplicity, dim common kernel on the carrier, 0,0,0] for each rational
     *            eigenvalue phi of G^{-1}K (K Killing form, G trace form) on z(J);
     *  then rows [mu, multiplicity of mu as eigenvalue of Y^2, dim(E_mu cap colour kernel), -1,0,0]
     *            where Y spans the centre (when it is one-dimensional) and the colour kernel
     *            is the common kernel of the largest Killing eigen-ideal.
     * Everything is exact rational linear algebra on the native regular representation;
     * nothing about the Standard Model is inserted. */
    public static RationalMatrix spinCentraliserProfile(RationalMatrix rows) {
        CCDRFinitePath.AlgebraicRoute r=carrierRoute(rows); int k=rows.rows()-1,d=rows.columns();
        if(k<2) throw MathFailure.invalid("At least two Clifford rows and one complex-structure row are required");
        List<RationalMatrix> l=new ArrayList<>();
        for(int i=0;i<k;i++) l.add(carrierMultiplicationMatrix(r,rows.row(i),true));
        RationalMatrix j=carrierMultiplicationMatrix(r,rows.row(k),false);
        List<RationalMatrix> gens=new ArrayList<>();
        for(int a=0;a<k;a++) for(int c=a+1;c<k;c++) gens.add(sparseMultiply(l.get(a),l.get(c)).scale(Rational.of(1,2)));
        int g=gens.size();
        int soDim=flattenColumns(gens).rank();
        List<RationalMatrix> comm=new ArrayList<>();
        for(RationalMatrix x:gens) comm.add(sparseMultiply(x,j).subtract(sparseMultiply(j,x)));
        List<RationalVector> null_=flattenColumns(comm).nullspace();
        List<RationalMatrix> z=new ArrayList<>();
        for(RationalVector v:null_) { RationalMatrix m=zero(d); for(int t=0;t<g;t++) if(v.get(t).signum()!=0) m=m.add(gens.get(t).scale(v.get(t))); z.add(m); }
        int n=z.size();
        Rational[][] gram=new Rational[n][n];
        for(int a=0;a<n;a++) for(int c=0;c<n;c++) gram[a][c]=frobenius(z.get(a),z.get(c));
        RationalMatrix gm=new RationalMatrix(gram),gi=gm.inverse();
        // structure constants [z_a,z_c]=sum_e s[a][c][e] z_e
        Rational[][][] s=new Rational[n][n][];
        for(int a=0;a<n;a++) for(int c=0;c<n;c++) {
            if(c<a) { s[a][c]=new Rational[n]; for(int e=0;e<n;e++) s[a][c][e]=s[c][a][e].negate(); continue; }
            RationalMatrix br=sparseMultiply(z.get(a),z.get(c)).subtract(sparseMultiply(z.get(c),z.get(a)));
            Rational[] rhs=new Rational[n]; for(int e=0;e<n;e++) rhs[e]=frobenius(z.get(e),br);
            RationalVector co=gi.multiply(new RationalVector(rhs)); s[a][c]=new Rational[n]; for(int e=0;e<n;e++) s[a][c][e]=co.get(e);
        }
        // centre and derived algebra
        Rational[][] cen=new Rational[n*n][n];
        for(int c=0;c<n;c++) for(int e=0;e<n;e++) for(int a=0;a<n;a++) cen[c*n+e][a]=s[a][c][e];
        List<RationalVector> centre=n==0?new ArrayList<>():new RationalMatrix(cen).nullspace();
        Rational[][] der=new Rational[Math.max(1,n*n)][Math.max(1,n)];
        for(Rational[] row:der) Arrays.fill(row,Rational.ZERO);
        for(int a=0;a<n;a++) for(int c=0;c<n;c++) for(int e=0;e<n;e++) der[a*n+c][e]=s[a][c][e];
        int derived=n==0?0:new RationalMatrix(der).rank();
        // Killing form and phi=G^{-1}K
        List<RationalMatrix> ad=new ArrayList<>();
        for(int a=0;a<n;a++) { Rational[][] m=new Rational[n][n]; for(int c=0;c<n;c++) for(int e=0;e<n;e++) m[e][c]=s[a][c][e]; ad.add(new RationalMatrix(m)); }
        Rational[][] kill=new Rational[n][n];
        for(int a=0;a<n;a++) for(int c=0;c<n;c++) kill[a][c]=ad.get(a).multiply(ad.get(c)).trace();
        List<Rational[]> out=new ArrayList<>();
        out.add(new Rational[]{Rational.of(k),Rational.of(soDim),Rational.of(n),Rational.of(centre.size()),Rational.of(derived),squaredFrobenius(sparseMultiply(j,j).add(RationalMatrix.identity(d)))});
        if(n==0) return new RationalMatrix(out.toArray(new Rational[0][]));
        RationalMatrix phi=gi.multiply(new RationalMatrix(kill));
        List<Rational> eig=new ArrayList<>(new TreeSet<>(phi.rationalEigenvalues()));
        List<RationalMatrix> colour=null; int colourMult=-1;
        for(Rational mu:eig) {
            List<RationalVector> space=phi.eigenspace(mu); List<RationalMatrix> ideal=new ArrayList<>();
            for(RationalVector v:space) { RationalMatrix m=zero(d); for(int a=0;a<n;a++) if(v.get(a).signum()!=0) m=m.add(z.get(a).scale(v.get(a))); ideal.add(m); }
            int ker=d-stackRows(ideal).rank();
            out.add(new Rational[]{mu,Rational.of(space.size()),Rational.of(ker),Rational.ZERO,Rational.ZERO,Rational.ZERO});
            if(mu.signum()!=0 && space.size()>colourMult) { colourMult=space.size(); colour=ideal; }
        }
        if(centre.size()==1 && colour!=null) {
            RationalMatrix y=zero(d); RationalVector v=centre.get(0);
            for(int a=0;a<n;a++) if(v.get(a).signum()!=0) y=y.add(z.get(a).scale(v.get(a)));
            RationalMatrix y2=sparseMultiply(y,y);
            for(Rational mu:quadraticRoots(y2)) {
                RationalMatrix shifted=y2.subtract(RationalMatrix.identity(d).scale(mu));
                int mult=d-shifted.rank();
                List<RationalMatrix> withColour=new ArrayList<>(colour); withColour.add(shifted);
                int inter=d-stackRows(withColour).rank();
                out.add(new Rational[]{mu,Rational.of(mult),Rational.of(inter),Rational.of(-1),Rational.ZERO,Rational.ZERO});
            }
        }
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }
    /** Rational roots of the minimal polynomial of m when it has degree <= 2 (Krylov on e_0..); empty otherwise. */
    private static List<Rational> quadraticRoots(RationalMatrix m) {
        int d=m.rows(); List<Rational> roots=new ArrayList<>();
        // minimal polynomial of a diagonalisable symmetric-square operator: test degree 1, then 2, on the whole matrix
        RationalMatrix id=RationalMatrix.identity(d),m2=sparseMultiply(m,m);
        Rational tr=m.trace().multiply(Rational.of(1,d));
        if(m.subtract(id.scale(tr)).isZero()) { roots.add(tr); return roots; }
        // solve m^2 = p m + q I using two independent entries
        Rational[][] a=new Rational[d*d][2]; Rational[] rhs=new Rational[d*d];
        for(int i=0;i<d;i++) for(int c=0;c<d;c++) { a[i*d+c][0]=m.get(i,c); a[i*d+c][1]=i==c?Rational.ONE:Rational.ZERO; rhs[i*d+c]=m2.get(i,c); }
        RationalVector pq=new RationalMatrix(a).minimumNormLeastSquares(new RationalVector(rhs));
        Rational p=pq.get(0),q=pq.get(1);
        if(!m2.subtract(m.scale(p)).subtract(id.scale(q)).isZero()) return roots;
        // x^2 - p x - q = 0 ; rational roots only
        Rational disc=p.multiply(p).add(Rational.of(4).multiply(q));
        Rational sq=rationalSqrt(disc); if(sq==null) return roots;
        roots.add(p.add(sq).multiply(Rational.of(1,2))); roots.add(p.subtract(sq).multiply(Rational.of(1,2)));
        Collections.sort(roots); return roots;
    }
    private static Rational rationalSqrt(Rational x) {
        if(x.signum()<0) return null; if(x.signum()==0) return Rational.ZERO;
        java.math.BigInteger n=x.numerator(),dd=x.denominator(),rn=isqrt(n),rd=isqrt(dd);
        if(rn.multiply(rn).equals(n) && rd.multiply(rd).equals(dd)) return Rational.of(rn).divide(Rational.of(rd));
        return null;
    }
    private static java.math.BigInteger isqrt(java.math.BigInteger n) {
        java.math.BigInteger x=java.math.BigInteger.ONE.shiftLeft(n.bitLength()/2+1);
        while(true) { java.math.BigInteger y=x.add(n.divide(x)).shiftRight(1); if(y.compareTo(x)>=0) return x; x=y; }
    }
    private static RationalMatrix zero(int d) { Rational[][] m=new Rational[d][d]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO); return new RationalMatrix(m); }
    private static Rational frobenius(RationalMatrix a,RationalMatrix b) {
        Rational t=Rational.ZERO;
        for(int i=0;i<a.rows();i++) for(int c=0;c<a.columns();c++) { Rational x=a.get(i,c); if(x.signum()!=0) { Rational y=b.get(i,c); if(y.signum()!=0) t=t.add(x.multiply(y)); } }
        return t;
    }
    /** Columns = flattened matrices. */
    private static RationalMatrix flattenColumns(List<RationalMatrix> ms) {
        int d=ms.get(0).rows(),e=ms.get(0).columns(); Rational[][] out=new Rational[d*e][ms.size()];
        for(int t=0;t<ms.size();t++) for(int i=0;i<d;i++) for(int c=0;c<e;c++) out[i*e+c][t]=ms.get(t).get(i,c);
        return new RationalMatrix(out);
    }
    private static RationalMatrix stackRows(List<RationalMatrix> ms) {
        int d=ms.get(0).columns(); List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix m:ms) for(int i=0;i<m.rows();i++) { Rational[] row=new Rational[d]; for(int c=0;c<d;c++) row[c]=m.get(i,c); rows.add(row); }
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    private RationalMatrix nativePairPotential(RationalMatrix f,boolean plus) {
        field(f);int n=f.rows(),d=algebraDimension();Rational[][] out=new Rational[n][n];
        for(int i=0;i<n;i++)for(int j=0;j<n;j++) {
            RationalVector comm;
            if(route==CCDRFinitePath.AlgebraicRoute.DAO) {
                Rational[] x=new Rational[d],y=new Rational[d];for(int k=0;k<d;k++){x[k]=f.get(i,k);y[k]=f.get(j,k);}
                RationalOctonion a=new RationalOctonion(x),b=new RationalOctonion(y);
                RationalOctonion ab=a.multiply(b),ba=b.multiply(a);Rational[] v=new Rational[d];
                for(int k=0;k<d;k++)v[k]=plus?ab.coordinate(k).add(ba.coordinate(k)):ab.coordinate(k).subtract(ba.coordinate(k));comm=new RationalVector(v);
            } else {
                RationalDixonZ2 a=RationalDixonZ2.fromVector(f.row(i)),b=RationalDixonZ2.fromVector(f.row(j));
                RationalVector ab=a.multiply(b).toVector(),ba=b.multiply(a).toVector();
                comm=ab.add(ba.scale(plus?Rational.ONE:Rational.of(-1)));
            }
            out[i][j]=comm.dot(comm);
        }
        return new RationalMatrix(out);
    }
    /** Native order3 product automorphism i->j->k, il->jl->kl, fixing1,l.
     * On Dixon this acts in each quaternion/complex/crossed block; it commutes
     * with the actual twist alpha. It selects no physical weak/flavour action. */
    public RationalMatrix nativeOrderThreeAutomorphism(RationalMatrix f) {
        field(f);int[] p={0,2,3,1,4,6,7,5};Rational[][] out=new Rational[f.rows()][algebraDimension()];
        for(int r=0;r<f.rows();r++)for(int k=0;k<algebraDimension();k++) {
            int target;
            if(route==CCDRFinitePath.AlgebraicRoute.DAO)target=p[k];
            else {int complex=k/2;target=2*((complex/8)*8+p[complex%8])+k%2;}
            out[r][target]=f.get(r,k);
        }
        return new RationalMatrix(out);
    }

    /** Concrete finite GFT: real field on Z2^3, normalized Haar closure under
     * simultaneous diagonal translation. Four orbit modes, no native matter
     * or quantum-gravity continuum map is claimed. */
    public static RationalMatrix z2RankThreeClosureProjector() {
        Rational[][] p=new Rational[8][8];
        for(int i=0;i<8;i++)for(int j=0;j<8;j++)p[i][j]=(i==j||(i^7)==j)?Rational.of(1,2):Rational.ZERO;
        return new RationalMatrix(p);
    }
    /** Specified four-real-mode GFT quartic local-potential FRG projection.
     * Input [mu=m^2/k^2,g=lambda/k^4], R_k=k^2 I, t=log k.
     * Output row0 beta(mu,g), rows1-2 Jacobian. A nonzero sextic is generated,
     * so these are projected betas, NOT an exact full-flow or AS fixed point. */
    public static RationalMatrix z2QuarticFrgJet(RationalVector parameters) {
        if(parameters.dimension()!=2)throw MathFailure.invalid("Supply [mu,g]");
        Rational mu=parameters.get(0),g=parameters.get(1),a=Rational.ONE.add(mu);
        if(a.signum()<=0||g.signum()<0)throw MathFailure.invalid("Regular stable truncation requires mu>-1,g>=0");
        Rational bmu=mu.multiply(Rational.of(-2)).subtract(g.multiply(Rational.of(12)).divide(a.pow(2)));
        Rational bg=g.multiply(Rational.of(-4)).add(g.pow(2).multiply(Rational.of(48)).divide(a.pow(3)));
        return new RationalMatrix(new Rational[][]{{bmu,bg},
            {Rational.of(-2).add(g.multiply(Rational.of(24)).divide(a.pow(3))),Rational.of(-12).divide(a.pow(2))},
            {g.pow(2).multiply(Rational.of(-144)).divide(a.pow(4)),Rational.of(-4).add(g.multiply(Rational.of(96)).divide(a.pow(3)))}});
    }

    /** Enlarged N=4 radial finite-GFT projection with U=m^2 s/2+lambda s^2/4+kappa s^3/6.
     * Input [mu,g,h], mu>-1,g,h>=0. Row0 three betas, rows1..3 Jacobian,
     * row4 [generated dimensionless s^4 coefficient,0,0]. This is NOT a closed
     * full flow, nor the beta system of the larger native-matter field model. */
    public static RationalMatrix z2SexticFrgJet(RationalVector parameters) {
        if(parameters.dimension()!=3)throw MathFailure.invalid("Supply [mu,g,h]");
        Rational mu=parameters.get(0),g=parameters.get(1),h=parameters.get(2),a=Rational.ONE.add(mu);
        if(a.signum()<=0||g.signum()<0||h.signum()<0)throw MathFailure.invalid("Require mu>-1,g,h>=0");
        Rational bmu=mu.multiply(Rational.of(-2)).subtract(g.multiply(Rational.of(12)).divide(a.pow(2)));
        Rational bg=g.multiply(Rational.of(-4)).add(g.pow(2).multiply(Rational.of(48)).divide(a.pow(3))).subtract(h.multiply(Rational.of(32)).divide(a.pow(2)));
        Rational bh=h.multiply(Rational.of(-6)).add(g.multiply(h).multiply(Rational.of(216)).divide(a.pow(3))).subtract(g.pow(3).multiply(Rational.of(180)).divide(a.pow(4)));
        Rational octic=g.pow(4).multiply(Rational.of(84)).divide(a.pow(5)).subtract(g.pow(2).multiply(h).multiply(Rational.of(144)).divide(a.pow(4))).add(h.pow(2).multiply(Rational.of(28)).divide(a.pow(3)));
        return new RationalMatrix(new Rational[][]{{bmu,bg,bh},
            {Rational.of(-2).add(g.multiply(Rational.of(24)).divide(a.pow(3))),Rational.of(-12).divide(a.pow(2)),Rational.ZERO},
            {g.pow(2).multiply(Rational.of(-144)).divide(a.pow(4)).add(h.multiply(Rational.of(64)).divide(a.pow(3))),Rational.of(-4).add(g.multiply(Rational.of(96)).divide(a.pow(3))),Rational.of(-32).divide(a.pow(2))},
            {g.multiply(h).multiply(Rational.of(-648)).divide(a.pow(4)).add(g.pow(3).multiply(Rational.of(720)).divide(a.pow(5))),h.multiply(Rational.of(216)).divide(a.pow(3)).subtract(g.pow(2).multiply(Rational.of(540)).divide(a.pow(4))),Rational.of(-6).add(g.multiply(Rational.of(216)).divide(a.pow(3)))},
            {octic,Rational.ZERO,Rational.ZERO}});
    }

    /** All coefficients of rho(K)(e_s e_t)-rho(K)e_s e_t-e_s rho(K)e_t.
     * e_s is the site's algebra unit. Columns are ordered (s,t).
     * Vanishes iff K=0; the unit witnesses are complete for this scalar lift.
     */
    public RationalMatrix leibnizUnitResiduals() {
        int n=kernel.rows(); Rational[][] result=new Rational[n][n*n];
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) for(int t=0;t<n;t++) {
            Rational x=s==t?kernel.get(r,s):Rational.ZERO;
            if(r==t) x=x.subtract(kernel.get(r,s)); if(r==s) x=x.subtract(kernel.get(r,t));
            result[r][s*n+t]=x;
        }
        return new RationalMatrix(result);
    }
    /** Coefficients of rho(K)(e_s e_t)-rho(K)e_s rho(K)e_t.
     * Vanishing is equivalent to at most one nonzero entry per row, equal to 1.
     * That condition suffices for ALL products, including nonassociative A.
     */
    public RationalMatrix multiplicativeUnitResiduals() {
        int n=kernel.rows(); Rational[][] result=new Rational[n][n*n];
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) for(int t=0;t<n;t++)
            result[r][s*n+t]=(s==t?kernel.get(r,s):Rational.ZERO).subtract(kernel.get(r,s).multiply(kernel.get(r,t)));
        return new RationalMatrix(result);
    }
    public boolean preservesUnit() {
        for(int r=0;r<kernel.rows();r++) { Rational sum=Rational.ZERO; for(int s=0;s<kernel.columns();s++) sum=sum.add(kernel.get(r,s)); if(!sum.equals(Rational.ONE)) return false; }
        return true;
    }
    /** Necessary and sufficient skew-adjointness in the declared coordinate metric. */
    public RationalMatrix metricSkewResidual() { return kernel.add(kernel.transpose()); }
    /** Descent through (F tensor id_A), using the existing exact kernel/intertwiner solver.
     * The result is unique only for surjective F. This is LINEAR descent, not a
     * statement that F preserves the field algebra product.
     */
    public RationalMatrix inducedKernel(RationalMatrix f) { return RationalOperatorDescent.induced(f,kernel); }
}
