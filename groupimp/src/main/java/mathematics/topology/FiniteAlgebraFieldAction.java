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
    /** Task108-109. Rows Y define M=Y^t Y/||Y||_F^2, not a uniform unit measure.
     * Output [Q(M), tau(M), mean defect, purity, scalar-output energy,
     *         non-scalar SOS, rank(M), self-adjoint flag, 4/rank, 4/d_plus,
     *         4 tau(M)^2/rank, scalar-output energy minus that trace bound].
     * Columns 8,9 are LOWER BOUNDS ONLY when the flag is 1; columns 10,11
     * are valid for arbitrary factors. The scalar-output
     * identity is Q_scalar=4 purity on the self-adjoint locus, so rank<=9
     * proves the conjectured 4/9 there, not at arbitrary rank. No convexity used.
     * General rows remain useful for the exact non-self-adjoint boost family. */
    public static RationalMatrix nativeMomentEnergyCertificate(RationalMatrix rows) {
        CCDRFinitePath.AlgebraicRoute r=carrierRoute(rows); int n=rows.rows(),d=rows.columns();
        Rational norm=squaredFrobenius(rows);
        if(norm.signum()==0) throw MathFailure.invalid("A nonzero moment factor is required");
        Rational energy=Rational.ZERO,scalar=Rational.ZERO,tau=Rational.ZERO,defect=Rational.ZERO,purity=Rational.ZERO;
        boolean hermitian=true;
        for(int i=0;i<n;i++) {
            RationalVector x=rows.row(i),xs;
            if(d==128) xs=RationalDixonZ2.fromVector(x).conjugate().toVector();
            else { Rational[] a=new Rational[8]; for(int k=0;k<8;k++) a[k]=k==0?x.get(k):x.get(k).negate(); xs=new RationalVector(a); }
            RationalVector delta=x.add(xs.scale(Rational.of(-1)));
            Rational dd=delta.dot(delta); defect=defect.add(dd); if(dd.signum()!=0) hermitian=false;
            tau=tau.add(carrierProduct(r,x,x).get(0));
            for(int j=0;j<n;j++) {
                RationalVector anti=anticommutator(r,x,rows.row(j));
                energy=energy.add(anti.dot(anti)); scalar=scalar.add(anti.get(0).pow(2));
                purity=purity.add(x.dot(rows.row(j)).pow(2));
            }
        }
        Rational square=norm.pow(2); int rank=rows.rank();
        return new RationalMatrix(new Rational[][]{{energy.divide(square),tau.divide(norm),defect.divide(norm),
            purity.divide(square),scalar.divide(square),energy.subtract(scalar).divide(square),Rational.of(rank),
            hermitian?Rational.ONE:Rational.ZERO,Rational.of(4,rank),Rational.of(4,d==128?64:1),
            tau.pow(2).multiply(Rational.of(4,rank)).divide(square),
            scalar.subtract(tau.pow(2).multiply(Rational.of(4,rank))).divide(square)}});
    }
    /** Task109: exact non-* inner automorphism in the ASSOCIATIVE NUCLEUS C tensor H.
     * h=i_C q_1, h^2=1; g=1+s h, g^-1=(1-s h)/(1-s^2), s!=+/-1.
     * Returns nine actual native elements g a_i g^-1. Parentheses are explicit;
     * nucleus associativity justifies the automorphism, NOT associativity of Dixon.
     * Their anticommutators are 2 delta_ij, but their coordinate Gram is not I.
     * N=sum||v_i||^2=9+4(2s/(1-s^2))^2; normalized moment has
     * tau=9/N, Q=36/N^2=4 tau^2/9. This is an UPPER family, not global optimality. */
    public static RationalMatrix dixonCliffordBoost(Rational s) {
        Rational denominator=Rational.ONE.subtract(s.pow(2));
        if(denominator.signum()==0) throw MathFailure.invalid("Singular nucleus conjugation at s=+/-1");
        RationalDixonZ2 h=RationalDixonZ2.fromVector(unitVector(128,17));
        RationalDixonZ2 g=RationalDixonZ2.ONE.add(h.scale(s));
        RationalDixonZ2 inverse=RationalDixonZ2.ONE.subtract(h.scale(s)).scale(Rational.ONE.divide(denominator));
        int[] indices={3,5,7,9,121,105,26,28,30}; Rational[][] out=new Rational[9][128];
        for(int i=0;i<9;i++) {
            RationalDixonZ2 a=RationalDixonZ2.fromVector(unitVector(128,indices[i]));
            RationalVector v=g.multiply(a).multiply(inverse).toVector();
            for(int k=0;k<128;k++) out[i][k]=v.get(k);
        }
        return new RationalMatrix(out);
    }
    /** Task110/P1: quadratic form H_ab=sum_{i<j}< [L_i L_j/2,R_ea],
     * [L_i L_j/2,R_eb] >_F on all native imaginary-octonion right complex axes.
     * Input rows are a supplied Clifford frame, without a final J row.
     * O gives 72 I_7 for its standard frame. The Task104 Dixon frame gives
     * 1792 I_7+128 P_e4, so minimizing this plausible compatibility functional
     * DISFAVOURS e4 and is degenerate on S^5. No physical action is postulated. */
    public static RationalMatrix spinRightComplexCompatibilityForm(RationalMatrix rows) {
        CCDRFinitePath.AlgebraicRoute r=carrierRoute(rows); int k=rows.rows(),d=rows.columns();
        if(k<2) throw MathFailure.invalid("At least two Clifford rows required");
        List<RationalMatrix> left=new ArrayList<>(),right=new ArrayList<>();
        for(int i=0;i<k;i++) left.add(carrierMultiplicationMatrix(r,rows.row(i),true));
        for(int a=1;a<8;a++) right.add(carrierMultiplicationMatrix(r,unitVector(d,d==8?a:2*a),false));
        Rational[][] form=new Rational[7][7]; for(Rational[] line:form) Arrays.fill(line,Rational.ZERO);
        for(int i=0;i<k;i++) for(int j=i+1;j<k;j++) {
            RationalMatrix b=sparseMultiply(left.get(i),left.get(j)).scale(Rational.of(1,2)); List<RationalMatrix> comm=new ArrayList<>();
            for(RationalMatrix c:right) comm.add(sparseMultiply(b,c).subtract(sparseMultiply(c,b)));
            for(int a=0;a<7;a++) for(int c=0;c<7;c++) form[a][c]=form[a][c].add(frobenius(comm.get(a),comm.get(c)));
        }
        return new RationalMatrix(form);
    }
    /** Task111B: a DIFFERENT frame, not an extension of the old nine generators.
     * Keep gamma_1..gamma_8 and replace gamma_9 by gamma_9 R_(i_C q_j),
     * j=1,2 (Cl(10,0)) or j=1,2,3 (Cl(11,0)). Right nucleus operators commute
     * with every old left operator and anticommute with one another. These are
     * actual native left/right operators, not inserted Pauli matrices or a new
     * associative carrier product. Returns k stacked 128-by-128 matrices. */
    public static RationalMatrix dixonExtendedCliffordFrame(Rational size) {
        return stackRows(dixonExtendedCliffordOperators(size));
    }
    private static List<RationalMatrix> dixonExtendedCliffordOperators(Rational size) {
        if(!size.equals(Rational.of(10)) && !size.equals(Rational.of(11))) throw MathFailure.invalid("Choose native operator frame 10 or 11");
        int k=size.equals(Rational.of(10))?10:11; RationalMatrix nine=dixonCliffordBoost(Rational.ZERO);
        List<RationalMatrix> old=new ArrayList<>(),frame=new ArrayList<>();
        for(int i=0;i<9;i++) old.add(carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.TWO_TIER,nine.row(i),true));
        frame.addAll(old.subList(0,8));
        for(int j=1;j<=k-8;j++) frame.add(sparseMultiply(old.get(8),carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.TWO_TIER,unitVector(128,16*j+1),false)));
        return frame;
    }
    /** Exact native operator certificate. Row0 [k,Clifford residual,self-adjoint
     * residual,J_C-commutation residual,volume-square residual,||volume-J_C||^2,0,0].
     * Row1 [-1,Gamma^2-I residual,Gamma adjoint residual,tr Gamma,dim+,dim-,
     *         max {Gamma,gamma_i} residual for i<=10,||Gamma+gamma_11||^2].
     * Row2 [||[Gamma,R_e4]||^2,||{Gamma,R_e4}||^2,0,0,0,0,0,0].
     * Gamma=J_C volume_10 is an INTERNAL grading, not physical spacetime gamma5;
     * it does NOT commute with the previously chosen R_e4 complex structure. */
    public static RationalMatrix dixonExtendedCliffordCertificate(Rational size) {
        List<RationalMatrix> all=dixonExtendedCliffordOperators(Rational.of(11));
        int k=size.equals(Rational.of(10))?10:size.equals(Rational.of(11))?11:0;
        if(k==0) throw MathFailure.invalid("Choose native operator frame 10 or 11");
        RationalMatrix id=RationalMatrix.identity(128),jc=carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.TWO_TIER,unitVector(128,1),false),volume=id,vol10=id;
        Rational cliff=Rational.ZERO,adj=Rational.ZERO,complex=Rational.ZERO,anti=Rational.ZERO;
        for(int i=0;i<k;i++) {
            RationalMatrix a=all.get(i); volume=sparseMultiply(volume,a); if(i==9) vol10=volume;
            adj=max(adj,squaredFrobenius(a.subtract(a.transpose()))); complex=max(complex,squaredFrobenius(sparseMultiply(a,jc).subtract(sparseMultiply(jc,a))));
            for(int j=i;j<k;j++) {
                RationalMatrix b=all.get(j),ab=sparseMultiply(a,b).add(sparseMultiply(b,a));
                if(i==j) ab=ab.subtract(id.scale(Rational.of(2))); cliff=max(cliff,squaredFrobenius(ab));
            }
        }
        RationalMatrix gamma=sparseMultiply(jc,vol10),j4=carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.TWO_TIER,unitVector(128,8),false);
        for(int i=0;i<10;i++) anti=max(anti,squaredFrobenius(sparseMultiply(gamma,all.get(i)).add(sparseMultiply(all.get(i),gamma))));
        return new RationalMatrix(new Rational[][]{{Rational.of(k),cliff,adj,complex,squaredFrobenius(sparseMultiply(volume,volume).add(id)),squaredFrobenius(volume.subtract(jc)),Rational.ZERO,Rational.ZERO},
            {Rational.of(-1),squaredFrobenius(sparseMultiply(gamma,gamma).subtract(id)),squaredFrobenius(gamma.subtract(gamma.transpose())),gamma.trace(),Rational.of(128-gamma.subtract(id).rank()),Rational.of(128-gamma.add(id).rank()),anti,squaredFrobenius(gamma.add(all.get(10)))},
            {squaredFrobenius(sparseMultiply(gamma,j4).subtract(sparseMultiply(j4,gamma))),squaredFrobenius(sparseMultiply(gamma,j4).add(sparseMultiply(j4,gamma))),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** Input [10 or 11, restrict-to-internal-grading 0 or 1]. Profiles the exact
     * centraliser of R_e4, optionally also Gamma=-gamma_11. The ungraded Spin(11)
     * candidate has derived type su(2)^4 and ONE central u(1), not su(3)
     * plus a weak factor inferred from dimension 13. The graded intersection
     * has derived type su(2)^3. Colour is absent from these candidates. */
    public static RationalMatrix dixonExtendedSpinProfile(RationalVector parameters) {
        if(parameters.dimension()!=2 || !(parameters.get(1).equals(Rational.ZERO) || parameters.get(1).equals(Rational.ONE))) throw MathFailure.invalid("Supply [10 or 11,grading flag 0 or 1]");
        List<RationalMatrix> l=dixonExtendedCliffordOperators(parameters.get(0)),gens=new ArrayList<>();
        for(int i=0;i<l.size();i++) for(int j=i+1;j<l.size();j++) gens.add(sparseMultiply(l.get(i),l.get(j)).scale(Rational.of(1,2)));
        RationalMatrix complex=carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.TWO_TIER,unitVector(128,8),false);
        RationalMatrix grade=parameters.get(1).signum()==0?null:dixonExtendedCliffordOperators(Rational.of(11)).get(10).scale(Rational.of(-1));
        return spinOperatorProfile(l,complex,gens,false,grade);
    }
    /** Task111: exact operator-level odd-volume obstruction. Output
     * [number, max Clifford residual, scalar volume, volume residual, plus count, obstruction flag].
     * Signature squares are inferred from native products and required to be +/-1.
     * If the flag is one, ANY endomorphism anticommuting with every listed left
     * generator is zero (X volume=(-1)^k volume X). This excludes extensions of
     * THIS full system on THIS carrier, not different Spin(10) embeddings. */
    public static RationalMatrix oddCliffordVolumeCertificate(RationalMatrix rows) {
        CCDRFinitePath.AlgebraicRoute r=carrierRoute(rows); int k=rows.rows(),d=rows.columns(),plus=0;
        List<RationalMatrix> left=new ArrayList<>(); Rational[] signature=new Rational[k]; boolean valid=true;
        RationalMatrix id=RationalMatrix.identity(d),volume=id; Rational residual=Rational.ZERO;
        for(int a=0;a<k;a++) {
            signature[a]=carrierProduct(r,rows.row(a),rows.row(a)).get(0);
            if(signature[a].equals(Rational.ONE)) plus++; else if(!signature[a].equals(Rational.of(-1))) valid=false;
            RationalMatrix l=carrierMultiplicationMatrix(r,rows.row(a),true); left.add(l); volume=sparseMultiply(volume,l);
        }
        for(int a=0;a<k;a++) for(int b=a;b<k;b++) {
            RationalMatrix anti=sparseMultiply(left.get(a),left.get(b)).add(sparseMultiply(left.get(b),left.get(a)));
            if(a==b) anti=anti.subtract(id.scale(signature[a].multiply(Rational.of(2))));
            residual=max(residual,squaredFrobenius(anti));
        }
        Rational scalar=volume.get(0,0),vr=squaredFrobenius(volume.subtract(id.scale(scalar)));
        boolean obstruction=valid && k%2==1 && residual.signum()==0 && vr.signum()==0 && scalar.signum()!=0;
        return new RationalMatrix(new Rational[][]{{Rational.of(k),residual,scalar,vr,Rational.of(plus),obstruction?Rational.ONE:Rational.ZERO}});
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
        return spinCentraliserProfile(rows,false,false);
    }
    /** P1 alternative native LEFT complex structure, not an inserted SU(4) action. */
    public static RationalMatrix octonionLeftSpinCentraliserProfile(RationalMatrix rows) {
        if(rows.columns()!=8) throw MathFailure.invalid("Octonion alternative only");
        return spinCentraliserProfile(rows,true,false);
    }
    /** P1: enlarge native spin(7) by the seven L_ei to their full so(8) span.
     * The right-J centraliser is u(4), not a commuting colour-plus-weak action. */
    public static RationalMatrix octonionFullOrthogonalCentraliserProfile(RationalMatrix rows) {
        if(rows.columns()!=8 || rows.rows()!=8) throw MathFailure.invalid("Seven octonion Clifford rows plus J required");
        return spinCentraliserProfile(rows,false,true);
    }
    /** Task112: same native centre as Task106, also reconstructed in the vector
     * representation of so(9) through [B_ij,gamma_k]. Header [9,36,dim z,dim centre,
     * reconstruction residual,0], followed by [mu,multiplicity,sector,0,0,0]
     * for Y_vector^2 (sector=0) and Y_spin^2 (sector=1); sector=2 gives
     * [a,b,2,coefficient,0,0] of B_ab in Y. Sector=3 gives
     * [||{w,Y}||^2,||{w,J}||^2,3,||w^2-I||^2,0,0], w=L0 L1 L2 L3.
     * Sector=4 gives [eigenvalue,multiplicity,4,0,0,0] of the symmetric JY.
     * The normalizer witness excludes the other component for the selected pair.
     * Together with the verified Cl(9,0) action this fixes the GLOBAL group type;
     * it does not select V,J or a physical gauge theory. */
    public static RationalMatrix spinVectorCentreCertificate(RationalMatrix rows) {
        if(rows.columns()!=128 || rows.rows()!=10) throw MathFailure.invalid("Nine Dixon Clifford rows and one J required");
        return spinCentraliserProfile(rows,false,false,true);
    }
    private static RationalMatrix spinCentraliserProfile(RationalMatrix rows,boolean leftJ,boolean enlarge) {
        return spinCentraliserProfile(rows,leftJ,enlarge,false);
    }
    private static RationalMatrix spinCentraliserProfile(RationalMatrix rows,boolean leftJ,boolean enlarge,boolean vectorOnly) {
        CCDRFinitePath.AlgebraicRoute r=carrierRoute(rows); int k=rows.rows()-1,d=rows.columns();
        if(k<2) throw MathFailure.invalid("At least two Clifford rows and one complex-structure row are required");
        List<RationalMatrix> l=new ArrayList<>();
        for(int i=0;i<k;i++) l.add(carrierMultiplicationMatrix(r,rows.row(i),true));
        RationalMatrix j=carrierMultiplicationMatrix(r,rows.row(k),leftJ);
        List<RationalMatrix> gens=new ArrayList<>();
        for(int a=0;a<k;a++) for(int c=a+1;c<k;c++) gens.add(sparseMultiply(l.get(a),l.get(c)).scale(Rational.of(1,2)));
        if(enlarge) gens.addAll(l);
        return spinOperatorProfile(l,j,gens,vectorOnly,null);
    }
    private static RationalMatrix spinOperatorProfile(List<RationalMatrix> l,RationalMatrix j,List<RationalMatrix> gens,boolean vectorOnly,RationalMatrix grading) {
        int k=l.size(),d=j.rows();
        int g=gens.size();
        int soDim=distinctCoefficientEquations(gens).rank();
        List<RationalMatrix> comm=new ArrayList<>();
        for(RationalMatrix x:gens) {
            RationalMatrix cj=sparseMultiply(x,j).subtract(sparseMultiply(j,x));
            if(grading==null) comm.add(cj);
            else comm.add(stackRows(Arrays.asList(cj,sparseMultiply(x,grading).subtract(sparseMultiply(grading,x)))));
        }
        List<RationalVector> null_=distinctCoefficientEquations(comm).nullspace();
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
        if(vectorOnly) {
            if(centre.size()!=1) throw MathFailure.invalid("This global-kernel certificate requires a one-dimensional centre");
            RationalMatrix y=zero(d); RationalVector cv=centre.get(0);
            for(int a=0;a<n;a++) if(cv.get(a).signum()!=0) y=y.add(z.get(a).scale(cv.get(a)));
            Rational[][] vec=new Rational[k][k]; for(Rational[] line:vec) Arrays.fill(line,Rational.ZERO);
            RationalMatrix reconstruction=zero(d); int t=0;
            for(int a=0;a<k;a++) for(int b=a+1;b<k;b++) {
                Rational coefficient=frobenius(gens.get(t),y).divide(frobenius(gens.get(t),gens.get(t)));
                vec[a][b]=coefficient; vec[b][a]=coefficient.negate();
                if(coefficient.signum()!=0) reconstruction=reconstruction.add(gens.get(t).scale(coefficient)); t++;
            }
            RationalMatrix vector=new RationalMatrix(vec),v2=sparseMultiply(vector,vector),y2=sparseMultiply(y,y);
            List<Rational[]> output=new ArrayList<>();
            output.add(new Rational[]{Rational.of(k),Rational.of(soDim),Rational.of(n),Rational.of(centre.size()),squaredFrobenius(y.subtract(reconstruction)),Rational.ZERO});
            for(Rational mu:quadraticRoots(v2)) output.add(new Rational[]{mu,Rational.of(k-v2.subtract(RationalMatrix.identity(k).scale(mu)).rank()),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO});
            for(Rational mu:quadraticRoots(y2)) output.add(new Rational[]{mu,Rational.of(d-y2.subtract(RationalMatrix.identity(d).scale(mu)).rank()),Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO});
            for(int a=0;a<k;a++) for(int b=a+1;b<k;b++) if(vec[a][b].signum()!=0)
                output.add(new Rational[]{Rational.of(a),Rational.of(b),Rational.of(2),vec[a][b],Rational.ZERO,Rational.ZERO});
            RationalMatrix w=RationalMatrix.identity(d); for(int a=0;a<4;a++) w=sparseMultiply(w,l.get(a));
            output.add(new Rational[]{squaredFrobenius(sparseMultiply(w,y).add(sparseMultiply(y,w))),
                squaredFrobenius(sparseMultiply(w,j).add(sparseMultiply(j,w))),Rational.of(3),squaredFrobenius(sparseMultiply(w,w).subtract(RationalMatrix.identity(d))),Rational.ZERO,Rational.ZERO});
            RationalMatrix jy=sparseMultiply(j,y);
            for(Rational mu:quadraticRoots(y2)) {
                Rational root=rationalSqrt(mu.negate()); if(root==null || root.signum()==0) continue;
                for(Rational nu:Arrays.asList(root.negate(),root))
                    output.add(new Rational[]{nu,Rational.of(d-jy.subtract(RationalMatrix.identity(d).scale(nu)).rank()),Rational.of(4),Rational.ZERO,Rational.ZERO,Rational.ZERO});
            }
            return new RationalMatrix(output.toArray(new Rational[0][]));
        }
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
    /** P1-A: audit an invertible 8-real-dimensional spinor transport against the
     * ACTUAL Cl(0,7) operators L_ei. Header [spinor metric residual, Clifford
     * covariance residual, vector metric residual, det(vector), unit residual,
     * native product residual,0], followed by seven rows of the induced vector
     * map rho. All residuals vanish for a Spin(7) lift except unit/product,
     * which vanish only for its product-compatible G2 subclass. U and -U have
     * the same rho; a graph does not choose these lift signs. This is an INTERNAL
     * Euclidean spin module, not a Lorentzian CDT tangent-spin identification. */
    public static RationalMatrix octonionSpinTransportCertificate(RationalMatrix u) {
        if(u.rows()!=8 || u.columns()!=8 || u.rank()!=8) throw MathFailure.invalid("Invertible octonion spinor transport required");
        CCDRFinitePath.AlgebraicRoute r=CCDRFinitePath.AlgebraicRoute.DAO;
        List<RationalMatrix> left=new ArrayList<>();
        for(int i=1;i<8;i++) left.add(carrierMultiplicationMatrix(r,unitVector(8,i),true));
        RationalMatrix inverse=u.inverse(); Rational[][] vector=new Rational[7][7]; Rational cliff=Rational.ZERO;
        for(int i=0;i<7;i++) {
            RationalMatrix transported=sparseMultiply(sparseMultiply(u,left.get(i)),inverse),reconstructed=zero(8);
            for(int k=0;k<7;k++) {
                vector[k][i]=frobenius(left.get(k),transported).divide(Rational.of(8));
                if(vector[k][i].signum()!=0) reconstructed=reconstructed.add(left.get(k).scale(vector[k][i]));
            }
            cliff=max(cliff,squaredFrobenius(transported.subtract(reconstructed)));
        }
        RationalMatrix rho=new RationalMatrix(vector); Rational productResidual=Rational.ZERO;
        for(int i=0;i<8;i++) for(int j=0;j<8;j++) {
            RationalVector difference=u.multiply(carrierProduct(r,unitVector(8,i),unitVector(8,j)))
                .add(carrierProduct(r,u.column(i),u.column(j)).scale(Rational.of(-1)));
            productResidual=max(productResidual,difference.dot(difference));
        }
        RationalVector unitDifference=u.column(0).add(unitVector(8,0).scale(Rational.of(-1)));
        Rational[][] out=new Rational[8][7];
        out[0]=new Rational[]{squaredFrobenius(u.transpose().multiply(u).subtract(RationalMatrix.identity(8))),cliff,
            squaredFrobenius(rho.transpose().multiply(rho).subtract(RationalMatrix.identity(7))),rho.determinant(),
            unitDifference.dot(unitDifference),productResidual,Rational.ZERO};
        for(int i=0;i<7;i++) for(int j=0;j<7;j++) out[i+1][j]=rho.get(i,j);
        return new RationalMatrix(out);
    }
    /** P1 colour/weak audit, built only from native O multiplication.
     * u must be a unit imaginary octonion. Output:
     * [dim z_spin7(R_u), dim colour=[z,z], real colour-kernel dimension,
     *  dim End_R,colour(O), dim End_colour,J(O), dim z_so8(colour,R_u),
     *  max bracket norm in that compact commutant].
     * The result [9,8,2,6,4,2,0] distinguishes the REAL commutant M2(R)+C
     * from the J-linear C+C and certifies the single-carrier commuting-weak obstruction.
     * This does not exclude site/multiplicity or non-pointwise weak constructions. */
    public static RationalMatrix octonionColourWeakCertificate(RationalVector u) {
        if(u.dimension()!=8 || u.get(0).signum()!=0 || !u.dot(u).equals(Rational.ONE))
            throw MathFailure.invalid("Supply a unit imaginary octonion");
        List<RationalMatrix> left=new ArrayList<>(),spin=new ArrayList<>(),orthogonal=new ArrayList<>();
        for(int i=1;i<8;i++) left.add(carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.DAO,unitVector(8,i),true));
        for(int i=0;i<7;i++) for(int j=i+1;j<7;j++) spin.add(sparseMultiply(left.get(i),left.get(j)).scale(Rational.of(1,2)));
        orthogonal.addAll(spin); orthogonal.addAll(left);
        RationalMatrix j=carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.DAO,u,false);
        List<RationalMatrix> z=linearCentraliser(spin,Collections.singletonList(j));
        List<RationalMatrix> brackets=new ArrayList<>();
        for(int a=0;a<z.size();a++) for(int b=a+1;b<z.size();b++) brackets.add(sparseMultiply(z.get(a),z.get(b)).subtract(sparseMultiply(z.get(b),z.get(a))));
        List<RationalMatrix> colour=new ArrayList<>();
        for(int pivot:flattenColumns(brackets).pivotColumns()) colour.add(brackets.get(pivot));
        List<RationalMatrix> targets=new ArrayList<>(colour); targets.add(j);
        List<RationalMatrix> compact=linearCentraliser(orthogonal,targets); Rational residual=Rational.ZERO;
        for(RationalMatrix a:compact) for(RationalMatrix b:compact)
            residual=max(residual,squaredFrobenius(sparseMultiply(a,b).subtract(sparseMultiply(b,a))));
        return new RationalMatrix(new Rational[][]{{Rational.of(z.size()),Rational.of(colour.size()),Rational.of(8-stackRows(colour).rank()),
            Rational.of(DAOJointModuleDecomposition.commutant(colour).size()),Rational.of(DAOJointModuleDecomposition.commutant(targets).size()),Rational.of(compact.size()),residual}});
    }
    /** Native colour generators [z_spin7(R_u),z_spin7(R_u)] followed by J=R_u as the LAST entry. */
    private static List<RationalMatrix> octonionColourAndJ(RationalVector u) {
        if(u.dimension()!=8 || u.get(0).signum()!=0 || !u.dot(u).equals(Rational.ONE))
            throw MathFailure.invalid("Supply a unit imaginary octonion");
        List<RationalMatrix> left=new ArrayList<>(),spin=new ArrayList<>();
        for(int i=1;i<8;i++) left.add(carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.DAO,unitVector(8,i),true));
        for(int i=0;i<7;i++) for(int j=i+1;j<7;j++) spin.add(sparseMultiply(left.get(i),left.get(j)).scale(Rational.of(1,2)));
        RationalMatrix j=carrierMultiplicationMatrix(CCDRFinitePath.AlgebraicRoute.DAO,u,false);
        List<RationalMatrix> z=linearCentraliser(spin,Collections.singletonList(j)),brackets=new ArrayList<>();
        for(int a=0;a<z.size();a++) for(int b=a+1;b<z.size();b++) brackets.add(sparseMultiply(z.get(a),z.get(b)).subtract(sparseMultiply(z.get(b),z.get(a))));
        List<RationalMatrix> out=new ArrayList<>();
        for(int pivot:flattenColumns(brackets).pivotColumns()) out.add(brackets.get(pivot));
        out.add(j); return out;
    }
    /** Task113/P1-C,F,G: chiral-kernel audit of the ACTUAL CDT cochain Hodge-Dirac
     * D=d+d^T (the field-action kernel) tensored with the octonion fibre, flat links.
     * Gamma is cochain-degree parity. Rows:
     * 0: [V,E,F,b0,b1,b2];
     * 1: [even kernel, odd kernel, even-odd (Euler index), massive pairing identity 1/0,
     *     {D,Gamma}=0 flag, D symmetric flag];
     * 2: [dim_Q comm{D,Gamma}, kernel part b_ev^2+b_odd^2, massive (vector-like) part,
     *     one-chirality nonabelian capacity flag (b_ev>=2 or b_odd>=2), max(b_ev,b_odd), 0];
     * 3: [dim End_{colour,J}(O), compact dim of the maximal colour/J/D/Gamma kernel
     *     symmetry 2(b_ev^2+b_odd^2), dim of CELL-LOCAL colour/J commutant of D(x)I,
     *     its compact dimension, max bracket norm among compact local generators,
     *     number of connected D-support components].
     * Lemma (exact): any operator commuting with D and Gamma intertwines H+_lambda and
     * H-_lambda for lambda!=0 through D, so every chiral asymmetry lives on ker D.
     * The kernel symmetry is NONLOCAL; the cell-local one is abelian on connected
     * complexes (the single-carrier obstruction propagates). Not a gauge theory,
     * spacetime spinor bundle or SM chirality. */
    public static RationalMatrix octonionChiralKernelCertificate(FiniteCausalTriangulation t,RationalVector u) {
        List<RationalMatrix> b=new CDTGeometryInvariants(t).getIncidenceMatrices();
        int v=b.get(0).rows(),e=b.get(0).columns(),f=b.get(1).columns(),n=v+e+f;
        RationalMatrix d=new CDTSpectralOperator(b).getDiracOperator();
        int r1=b.get(0).rank(),r2=b.get(1).rank(),b0=v-r1,b1=e-r1-r2,b2=f-r2,ev=b0+b2,od=b1;
        Rational[][] gamma=new Rational[n][n]; for(Rational[] row:gamma) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<n;i++) gamma[i][i]=Rational.of(i>=v && i<v+e?-1:1);
        RationalMatrix g=new RationalMatrix(gamma);
        boolean anti=d.multiply(g).add(g.multiply(d)).isZero(),sym=d.equals(d.transpose());
        // D_{-+}: even (C0+C2) -> odd (C1)
        Rational[][] dm=new Rational[e][v+f];
        for(int i=0;i<e;i++) { for(int a=0;a<v;a++) dm[i][a]=d.get(v+i,a); for(int a=0;a<f;a++) dm[i][v+a]=d.get(v+i,v+e+a); }
        RationalMatrix a=new RationalMatrix(dm);
        mathematics.calculus.Polynomial pe=a.transpose().multiply(a).characteristicPolynomial(),po=a.multiply(a.transpose()).characteristicPolynomial();
        mathematics.calculus.Polynomial xe=xPower(e),xo=xPower(v+f);
        boolean pairing=pe.multiply(xe).equals(po.multiply(xo));
        int comm=gradedCommutantDimension(a);
        // fibre and cell-local commutant
        List<RationalMatrix> cj=octonionColourAndJ(u);
        List<RationalMatrix> fibre=DAOJointModuleDecomposition.commutant(cj);
        int k=fibre.size(); List<Rational[]> eq=new ArrayList<>();
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(i!=j && d.get(i,j).signum()!=0) for(int c=0;c<k;c++) {
            Rational[] row=new Rational[n*k]; Arrays.fill(row,Rational.ZERO);
            row[j*k+c]=d.get(i,j); row[i*k+c]=d.get(i,j).negate(); eq.add(row);
        }
        int local=eq.isEmpty()?n*k:n*k-new RationalMatrix(eq.toArray(new Rational[0][])).rank();
        List<RationalMatrix> skew=new ArrayList<>();
        for(RationalVector w:flattenColumns(symmetricParts(fibre)).nullspace()) {
            RationalMatrix x=zero(8); for(int c=0;c<k;c++) if(w.get(c).signum()!=0) x=x.add(fibre.get(c).scale(w.get(c))); skew.add(x);
        }
        int components=k==0?0:local/k; Rational residual=Rational.ZERO;
        for(RationalMatrix x:skew) for(RationalMatrix y:skew) residual=max(residual,squaredFrobenius(sparseMultiply(x,y).subtract(sparseMultiply(y,x))));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(v),Rational.of(e),Rational.of(f),Rational.of(b0),Rational.of(b1),Rational.of(b2)},
            {Rational.of(ev),Rational.of(od),Rational.of(ev-od),flag(pairing),flag(anti),flag(sym)},
            {Rational.of(comm),Rational.of(ev*ev+od*od),Rational.of(comm-ev*ev-od*od),flag(ev>=2||od>=2),Rational.of(Math.max(ev,od)),Rational.ZERO},
            {Rational.of(k),Rational.of(2*(ev*ev+od*od)),Rational.of(local),Rational.of(components*skew.size()),residual,Rational.of(components)}});
    }
    /** Task113/P1-J: multiplicity (site) weak candidates. For the field-action kernel K
     * (symmetric), returns [N, number of distinct eigenvalues = deg squarefree(charpoly),
     * dim_Q comm(K)=sum m^2, nonabelian flag (comm>N), max rational-eigenvalue multiplicity,
     * compact dim of colour/J commutant on O^N = 2 sum m^2]. A degenerate eigenvalue gives a
     * colour-commuting u(m) on that eigenspace; it is GLOBAL (nonlocal) and, for a
     * scalar kinetic operator, vector-like. */
    public RationalMatrix kineticMultiplicityCertificate() {
        if(!kernel.equals(kernel.transpose())) throw MathFailure.invalid("Symmetric kinetic operator required");
        int n=kernel.rows(); mathematics.calculus.Polynomial p=kernel.characteristicPolynomial();
        mathematics.calculus.Polynomial gg=p.gcd(p.derivative()); int distinct=p.degree()-(gg.degree()<=0?0:gg.degree());
        int comm=commutantDimension(Collections.singletonList(kernel),n),maxMult=1;
        for(Rational mu:kernel.rationalEigenvalues()) maxMult=Math.max(maxMult,kernel.eigenvalueMultiplicity(mu));
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(distinct),Rational.of(comm),flag(comm>n),Rational.of(maxMult),Rational.of(2*comm)}});
    }
    /** Task108 (all ranks, LOCAL): exact first-order (KKT) certificate at the retained
     * nine-frame moment M0=P_V/9 of min Q(M) over PSD trace-one self-adjoint moments.
     * G=grad Q(M0)=2 sum_k C_k M0 C_k (C_k = k-th self-adjoint coordinate of the native
     * anticommutator), Z=G-2Q(M0)I. Rows:
     * 0: [Q(M0), ||Z M0||^2, rank Z, nullity Z, Z symmetric-and-diagonal flag, number of eigen rows];
     * 1..: [eigenvalue of Z, multiplicity, 0,0,0,0];
     * last: [dim of first-order spin-frame deformations A:V->V^perp with
     *        {a_i,Aa_j}+{Aa_i,a_j} scalar, 9*55, 0,0,0,0].
     * Z>=0 with ker Z=V is exact KKT with strict complementarity for ALL ranks.
     * It is first-order information: it does not by itself prove a local or global
     * minimum. Second-order/Morse-Bott data are reported separately and are numerical. */
    public static RationalMatrix dixonNineFrameKktCertificate() {
        CCDRFinitePath.AlgebraicRoute r=CCDRFinitePath.AlgebraicRoute.TWO_TIER;
        List<Integer> h=new ArrayList<>();
        for(int k=0;k<128;k++) { RationalVector e=unitVector(128,k); if(RationalDixonZ2.fromVector(e).conjugate().toVector().equals(e)) h.add(k); }
        int m=h.size(); int[] nine={3,5,7,9,121,105,26,28,30}; int[] pos=new int[9];
        for(int a=0;a<9;a++) { pos[a]=h.indexOf(nine[a]); if(pos[a]<0) throw new IllegalStateException("Nine-frame coordinate is not self-adjoint"); }
        Rational[][][] w=new Rational[m][m][];
        for(int i=0;i<m;i++) for(int j=i;j<m;j++) {
            RationalVector x=anticommutator(r,unitVector(128,h.get(i)),unitVector(128,h.get(j)));
            Rational[] y=new Rational[m]; for(int k=0;k<m;k++) y[k]=x.get(h.get(k));
            for(int k=0;k<128;k++) if(!h.contains(k) && x.get(k).signum()!=0) throw new IllegalStateException("Self-adjoint anticommutator left the locus");
            w[i][j]=y; w[j][i]=y;
        }
        Rational q0=Rational.ZERO;
        for(int a:pos) for(int b:pos) for(Rational x:w[a][b]) q0=q0.add(x.pow(2));
        q0=q0.multiply(Rational.of(1,81));
        Rational[][] z=new Rational[m][m];
        for(int i=0;i<m;i++) for(int j=0;j<m;j++) {
            Rational t=Rational.ZERO;
            for(int a:pos) for(int k=0;k<m;k++) { Rational x=w[i][a][k]; if(x.signum()!=0) t=t.add(x.multiply(w[j][a][k])); }
            z[i][j]=t.multiply(Rational.of(2,9)).subtract(i==j?q0.multiply(Rational.of(2)):Rational.ZERO);
        }
        RationalMatrix zm=new RationalMatrix(z); Rational[][] m0=new Rational[m][m]; for(Rational[] row:m0) Arrays.fill(row,Rational.ZERO);
        for(int a:pos) m0[a][a]=Rational.of(1,9);
        Rational zres=squaredFrobenius(zm.multiply(new RationalMatrix(m0))); int rank=zm.rank();
        // Z is checked to be DIAGONAL in the native self-adjoint basis, so its spectrum is its diagonal.
        Rational off=Rational.ZERO; TreeMap<Rational,Integer> eig=new TreeMap<>();
        for(int i=0;i<m;i++) { eig.merge(z[i][i],1,Integer::sum); for(int j=0;j<m;j++) if(i!=j) off=off.add(z[i][j].pow(2)); }
        List<Rational[]> out=new ArrayList<>();
        out.add(new Rational[]{q0,zres,Rational.of(rank),Rational.of(m-rank),flag(zm.equals(zm.transpose()) && off.signum()==0),Rational.of(eig.size())});
        for(Map.Entry<Rational,Integer> x:eig.entrySet()) out.add(new Rational[]{x.getKey(),Rational.of(x.getValue()),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO});
        List<Integer> perp=new ArrayList<>(); for(int i=0;i<m;i++) { boolean in=false; for(int a:pos) in|=a==i; if(!in) perp.add(i); }
        int p=perp.size(); List<Rational[]> eq=new ArrayList<>();
        for(int i=0;i<9;i++) for(int j=i;j<9;j++) for(int k=1;k<m;k++) {
            Rational[] row=new Rational[9*p]; Arrays.fill(row,Rational.ZERO); boolean nz=false;
            for(int c=0;c<p;c++) {
                Rational x=w[pos[i]][perp.get(c)][k]; if(x.signum()!=0) { row[j*p+c]=row[j*p+c].add(x); nz=true; }
                Rational y=w[perp.get(c)][pos[j]][k]; if(y.signum()!=0) { row[i*p+c]=row[i*p+c].add(y); nz=true; }
            }
            if(nz) eq.add(row);
        }
        int deform=9*p-new RationalMatrix(eq.toArray(new Rational[0][])).rank();
        out.add(new Rational[]{Rational.of(deform),Rational.of(9*p),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO});
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }
    /** Task114/P1: chiral-index RIGIDITY of the CDT cochain Hodge-Dirac operator under
     * NON-FLAT octonion transport. Edge/face transports are rational Cayley transforms
     * U=(I+X/2)(I-X/2)^{-1} of two NON-commuting native colour generators X (taken from the
     * colour/J centraliser of the actual octonion action); they are orthogonal, commute with
     * J=R_u and fix e_0 and u. The transport assignment (edge k: U_1 for even k, U_2 for odd k
     * on the positively oriented endpoint; face k: U_2U_1 on its first edge for even k) is
     * SELECTED INPUT DATA, not a derived connection. The twisted operator
     * D=[[0,A^T],[A,0]], A=[d0_nabla | d1_nabla^T]: (C0+C2)(x)O -> C1(x)O, is odd for
     * cochain parity and symmetric. Rows:
     * 0: [V,E,F,chi, flat flag (d1_nabla d0_nabla=0), transports orthogonal+J-commuting+fix(e0,u) flag];
     * 1: [ker_ev, ker_odd, ker_ev-ker_odd, 8 chi, flat ker_ev, flat ker_odd];
     * 2: [singlet ker_ev, singlet ker_odd, 2 chi, triplet ker_ev, triplet ker_odd, 6 chi];
     * 3: [||[U1,U2]||^2, ||[X1,X2]||^2, 0,0,0,0].
     * Theorem (exact, rank-nullity): for ANY linear A, ker_ev-ker_odd = dim(C_ev(x)W)-dim(C_odd(x)W)
     * = rank(W) chi, for every transport-invariant fibre summand W. Transport can create or
     * remove vector-like kernel pairs but cannot change the chiral index; every invariant
     * summand carries index of the SAME sign. Not a gauge theory or an SM spectrum. */
    public static RationalMatrix octonionTwistedChiralIndexCertificate(FiniteCausalTriangulation t,RationalVector u) {
        List<RationalMatrix> b=new CDTGeometryInvariants(t).getIncidenceMatrices();
        RationalMatrix b0=b.get(0),b1=b.get(1);
        int v=b0.rows(),e=b0.columns(),f=b1.columns(),chi=v-e+f;
        List<RationalMatrix> cj=octonionColourAndJ(u); RationalMatrix j=cj.get(cj.size()-1);
        RationalMatrix x1=cj.get(0),x2=null;
        for(int k=1;k+1<cj.size() && x2==null;k++) if(!sparseMultiply(x1,cj.get(k)).subtract(sparseMultiply(cj.get(k),x1)).isZero()) x2=cj.get(k);
        if(x2==null) throw new IllegalStateException("colour generators unexpectedly commute");
        RationalMatrix u1=cayley(x1),u2=cayley(x2),u21=u2.multiply(u1),id=RationalMatrix.identity(8);
        RationalMatrix e0c=column(unitVector(8,0)),uc=column(u);
        boolean ok=true;
        for(RationalMatrix x:Arrays.asList(u1,u2)) {
            ok&=x.transpose().multiply(x).equals(id) && x.multiply(j).equals(j.multiply(x));
            ok&=x.multiply(e0c).equals(e0c) && x.multiply(uc).equals(uc);
        }
        RationalMatrix[] edgeT=new RationalMatrix[e]; for(int k=0;k<e;k++) edgeT[k]=k%2==0?u1:u2;
        RationalMatrix[] faceT=new RationalMatrix[f]; for(int k=0;k<f;k++) faceT[k]=k%2==0?u21:id;
        RationalMatrix a=twistedEvenToOdd(b0,b1,edgeT,faceT),flatA=twistedEvenToOdd(b0,b1,null,null);
        boolean flat=twistedSquareVanishes(a,v,e,f);
        int r=a.rank(),rf=flatA.rank();
        Rational[][] sb=new Rational[8][2]; for(int i=0;i<8;i++) { sb[i][0]=unitVector(8,0).get(i); sb[i][1]=u.get(i); }
        RationalMatrix sBasis=new RationalMatrix(sb);
        List<RationalVector> tv=sBasis.transpose().nullspace();
        Rational[][] tb=new Rational[8][tv.size()]; for(int c=0;c<tv.size();c++) for(int i=0;i<8;i++) tb[i][c]=tv.get(c).get(i);
        RationalMatrix tBasis=new RationalMatrix(tb);
        int[] s=sectorKernels(a,sBasis,v+f,e),tt=sectorKernels(a,tBasis,v+f,e);
        Rational comU=squaredFrobenius(u1.multiply(u2).subtract(u2.multiply(u1))),comX=squaredFrobenius(x1.multiply(x2).subtract(x2.multiply(x1)));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(v),Rational.of(e),Rational.of(f),Rational.of(chi),flag(flat),flag(ok)},
            {Rational.of(8*(v+f)-r),Rational.of(8*e-r),Rational.of(8*(v+f)-8*e),Rational.of(8*chi),Rational.of(8*(v+f)-rf),Rational.of(8*e-rf)},
            {Rational.of(s[0]),Rational.of(s[1]),Rational.of(2*chi),Rational.of(tt[0]),Rational.of(tt[1]),Rational.of(6*chi)},
            {comU,comX,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** Task115/P1,P4: on-site index law on a native CDT strip with DEGREE-DEPENDENT fibre
     * multiplicities m_k of one irrep pi on k-cells. Row [V,E,F,E_boundary,chi,
     * ind=V m0-E m1+F m2, chi m0+F(m0-3m1+2m2)/2+E_bd(m0-m1)/2, equality flag].
     * The identity uses only 3F=2E-E_bd and V-E+F=chi (every edge in one or two triangles).
     * Consequence: an index independent of BOTH bulk (F) and slice (E_bd) refinement forces
     * m0=m1=m2, hence ind=chi m(pi) with the same sign for every irrep. */
    public static RationalMatrix cdtOnSiteIndexLaw(FiniteCausalTriangulation t,int m0,int m1,int m2) {
        int v=t.vertexCount(),e=t.edgeCount(),f=t.triangleCount(),bd=t.boundaryEdgeCount(),chi=v-e+f;
        if(3*f!=2*e-bd) throw new IllegalStateException("not a pure 2-complex with edges in one or two triangles");
        Rational ind=Rational.of((long)v*m0-(long)e*m1+(long)f*m2);
        Rational law=Rational.of((long)chi*m0).add(Rational.of((long)f*(m0-3L*m1+2L*m2),2)).add(Rational.of((long)bd*(m0-m1),2));
        return new RationalMatrix(new Rational[][]{{Rational.of(v),Rational.of(e),Rational.of(f),Rational.of(bd),Rational.of(chi),ind,law,flag(ind.equals(law))}});
    }
    // ------------------------------------------------------------------
    // Tasks116/119/120 (session 15). Exact certificates in the EXISTING owner.
    // ------------------------------------------------------------------
    /** Task116 (all ranks, LOCAL, exact second order) at the retained nine-frame M0=P_V/9.
     * Critical cone C={Delta=Delta^T, Delta_{perp,perp}=0, tr Delta=0} (dimension 9*55+44=539).
     * Second-order form h(Delta)=Q(Delta)+9 tr(Z Delta P_V Delta) (Q quadratic; Shapiro sigma term
     * of the PSD cone at M0 with multiplier Z>=0). h is assembled exactly (integer 162*h) in a
     * sparse native basis, split into connected blocks and tested for PSD by exact elimination.
     * Rows:
     * 0: [dim C, number of blocks, largest block, rank h, nullity h, PSD flag];
     * 1: [dim first-order deformation space (rref basis), basis vectors in ker h,
     *     basis vectors that are EXACT great circles of Clifford nine-frames, 0,0,0].
     * A basis vector A is an exact circle iff b_i=A a_i are orthonormal (or zero), orthogonal
     * to V, {b_i,b_j}=2<b_i,b_j>1 and {a_i,b_j}+{b_i,a_j}=0; then a_i(t)=cos t a_i+sin t b_i is a
     * Clifford nine-frame (Q=4/9) for EVERY t. Exact second-order data are NOT a global bound
     * and, without a proof that the minimiser set is a 13-manifold, not a local-minimum proof. */
    public static RationalMatrix dixonNineFrameSecondOrderCertificate() {
        CCDRFinitePath.AlgebraicRoute r=CCDRFinitePath.AlgebraicRoute.TWO_TIER;
        List<Integer> h=new ArrayList<>();
        for(int k=0;k<128;k++) { RationalVector e=unitVector(128,k); if(RationalDixonZ2.fromVector(e).conjugate().toVector().equals(e)) h.add(k); }
        int m=h.size(); int[] nine={3,5,7,9,121,105,26,28,30}; int[] pos=new int[9]; boolean[] inV=new boolean[m];
        for(int a=0;a<9;a++) { pos[a]=h.indexOf(nine[a]); if(pos[a]<0) throw new IllegalStateException("Nine-frame coordinate is not self-adjoint"); inV[pos[a]]=true; }
        long[][][] w=new long[m][m][m]; int unit=h.indexOf(0);
        if(unit<0) throw new IllegalStateException("unit is not self-adjoint");
        for(int i=0;i<m;i++) for(int j=i;j<m;j++) {
            RationalVector x=anticommutator(r,unitVector(128,h.get(i)),unitVector(128,h.get(j)));
            for(int k=0;k<m;k++) { Rational y=x.get(h.get(k)); if(!y.denominator().equals(java.math.BigInteger.ONE)) throw new IllegalStateException("non-integral structure constant"); w[i][j][k]=y.numerator().longValueExact(); w[j][i][k]=w[i][j][k]; }
        }
        // 81 Z (diagonal; verified in dixonNineFrameKktCertificate): 81Z_ii = 18 sum_a sum_k w[i][a][k]^2 - 162 q0, q0=4/9
        long[] z81=new long[m];
        for(int i=0;i<m;i++) { long t=0; for(int a:pos) for(int k=0;k<m;k++) t+=w[i][a][k]*w[i][a][k]; z81[i]=18*t-72; }
        List<Integer> perp=new ArrayList<>(); for(int i=0;i<m;i++) if(!inV[i]) perp.add(i);
        // critical-cone basis: each element is a list of (row,col,coefficient)
        List<int[][]> basis=new ArrayList<>();
        for(int a=0;a<8;a++) basis.add(new int[][]{{pos[a],pos[a],1},{pos[8],pos[8],-1}});
        for(int a=0;a<9;a++) for(int b=a+1;b<9;b++) basis.add(new int[][]{{pos[a],pos[b],1},{pos[b],pos[a],1}});
        Map<Long,Integer> offIndex=new HashMap<>();
        for(int a=0;a<9;a++) for(int c:perp) { offIndex.put((long)pos[a]*m+c,basis.size()); basis.add(new int[][]{{pos[a],c,1},{c,pos[a],1}}); }
        int n=basis.size(); long[][] h162=new long[n][n];
        for(int i=0;i<n;i++) for(int j=i;j<n;j++) {
            long q=0,s=0;
            for(int[] e:basis.get(i)) for(int[] f:basis.get(j)) {
                int p0=e[0],q0=e[1],r0=f[0],s0=f[1]; long sg=(long)e[2]*f[2];
                long dot=0; long[] x=w[q0][r0],y=w[s0][p0]; for(int k=0;k<m;k++) if(x[k]!=0 && y[k]!=0) dot+=x[k]*y[k];
                q+=sg*dot;
                if(q0==r0 && inV[q0] && s0==p0) s+=sg*z81[p0];
                if(s0==p0 && inV[s0] && q0==r0) s+=sg*z81[q0];
            }
            h162[i][j]=162*q+9*s; h162[j][i]=h162[i][j];
        }
        // connected blocks and exact PSD elimination
        int[] comp=new int[n]; Arrays.fill(comp,-1); int blocks=0,largest=0,rank=0,nullity=0; boolean psd=true;
        for(int s0=0;s0<n;s0++) if(comp[s0]<0) {
            List<Integer> c=new ArrayList<>(); Deque<Integer> st=new ArrayDeque<>(); st.push(s0); comp[s0]=blocks;
            while(!st.isEmpty()) { int x=st.pop(); c.add(x); for(int y=0;y<n;y++) if(comp[y]<0 && h162[x][y]!=0) { comp[y]=blocks; st.push(y); } }
            blocks++; largest=Math.max(largest,c.size());
            int b=c.size(); Rational[][] a=new Rational[b][b];
            for(int i=0;i<b;i++) for(int j=0;j<b;j++) a[i][j]=Rational.of(h162[c.get(i)][c.get(j)]);
            for(int k=0;k<b;k++) {
                Rational piv=a[k][k];
                if(piv.signum()<0) { psd=false; break; }
                if(piv.signum()==0) { for(int j=k+1;j<b;j++) if(a[k][j].signum()!=0) psd=false; nullity++; continue; }
                rank++;
                for(int i=k+1;i<b;i++) if(a[i][k].signum()!=0) { Rational f=a[i][k].divide(piv); for(int j=k;j<b;j++) a[i][j]=a[i][j].subtract(f.multiply(a[k][j])); }
            }
        }
        // first-order deformations (same equations as the Task108 KKT certificate), rref basis
        int p=perp.size(); List<Rational[]> eq=new ArrayList<>();
        for(int i=0;i<9;i++) for(int j=i;j<9;j++) for(int k=0;k<m;k++) { if(k==unit) continue;
            Rational[] row=new Rational[9*p]; Arrays.fill(row,Rational.ZERO); boolean nz=false;
            for(int c=0;c<p;c++) {
                long x=w[pos[i]][perp.get(c)][k]; if(x!=0) { row[j*p+c]=row[j*p+c].add(Rational.of(x)); nz=true; }
                long y=w[perp.get(c)][pos[j]][k]; if(y!=0) { row[i*p+c]=row[i*p+c].add(Rational.of(y)); nz=true; }
            }
            if(nz) eq.add(row);
        }
        List<RationalVector> dirs=new RationalMatrix(eq.toArray(new Rational[0][])).nullspace();
        int inKernel=0,circles=0;
        for(RationalVector v:dirs) {
            Rational[] coeff=new Rational[n]; Arrays.fill(coeff,Rational.ZERO);
            for(int i=0;i<9;i++) for(int c=0;c<p;c++) { Rational x=v.get(i*p+c); if(x.signum()!=0) { int idx=offIndex.get((long)pos[i]*m+perp.get(c)); coeff[idx]=coeff[idx].add(x); } }
            boolean ker=true;
            for(int i=0;i<n && ker;i++) { Rational t=Rational.ZERO; for(int j=0;j<n;j++) if(coeff[j].signum()!=0 && h162[i][j]!=0) t=t.add(coeff[j].multiply(Rational.of(h162[i][j]))); ker=t.signum()==0; }
            if(ker) inKernel++;
            // b_i in coordinates of the self-adjoint basis
            Rational[][] b=new Rational[9][m]; for(Rational[] row:b) Arrays.fill(row,Rational.ZERO);
            for(int i=0;i<9;i++) for(int c=0;c<p;c++) b[i][perp.get(c)]=v.get(i*p+c);
            boolean ok=true;
            for(int i=0;i<9 && ok;i++) for(int j=0;j<9 && ok;j++) {
                Rational ip=Rational.ZERO; for(int k=0;k<m;k++) ip=ip.add(b[i][k].multiply(b[j][k]));
                boolean zi=true; for(Rational x:b[i]) zi&=x.signum()==0;
                if(!(i==j?(zi||ip.equals(Rational.ONE)):ip.signum()==0)) ok=false;
                for(int k=0;k<m && ok;k++) {
                    Rational bb=Rational.ZERO,ab=Rational.ZERO;
                    for(int x=0;x<m;x++) if(b[i][x].signum()!=0) {
                        for(int y=0;y<m;y++) if(b[j][y].signum()!=0 && w[x][y][k]!=0) bb=bb.add(b[i][x].multiply(b[j][y]).multiply(Rational.of(w[x][y][k])));
                        if(w[x][pos[j]][k]!=0) ab=ab.add(b[i][x].multiply(Rational.of(w[x][pos[j]][k])));
                    }
                    for(int y=0;y<m;y++) if(b[j][y].signum()!=0 && w[pos[i]][y][k]!=0) ab=ab.add(b[j][y].multiply(Rational.of(w[pos[i]][y][k])));
                    Rational target=k==unit?ip.multiply(Rational.of(2)):Rational.ZERO;
                    if(!bb.equals(target) || ab.signum()!=0) ok=false;
                }
            }
            if(ok) circles++;
        }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(n),Rational.of(blocks),Rational.of(largest),Rational.of(rank),Rational.of(nullity),flag(psd)},
            {Rational.of(dirs.size()),Rational.of(inKernel),Rational.of(circles),Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** Task119/P1: Kaehler-Dirac / staggered chirality audit of the ACTUAL CDT cochain operator
     * D=d+d^T on C0+C1+C2 (flat, rational). Gamma = cochain-degree parity (the staggered epsilon,
     * i.e. a taste NON-singlet), Y=d-d^T. Rows:
     * 0: [V,E,F,chi,V-F (a grade-reversing involution C0<->C2 needs V=F), connected components of D];
     * 1: [dim of ON-SITE (diagonal) anticommutant of D, dim of RANGE-1 anticommutant
     *     (support: diagonal + support of D), rank span{Gamma,Gamma D,Y}, rank of their union with
     *     the range-1 anticommutant, flag all three anticommute with D, 0];
     * 2: [dim range-1 commutant, rank span{I,D,Gamma Y}, rank of union, dim of skew-symmetric
     *     range-1 commutant elements, Delta|C0 nonzero flag, Delta|C2 nonzero flag];
     * 3: [tr Gamma, chi, tr Gamma==chi flag, 0,0,0].
     * Theorems (session 15): any involution Gamma' anticommuting with self-adjoint D has
     * index tr(Gamma'|ker D)=tr Gamma' (nonzero modes pair); with the range-1 anticommutant equal to
     * span{Gamma,Gamma D,Y}, X^2=1 forces X=+-Gamma when Delta|C0 and Delta|C2 are nonzero; no
     * range-1 skew commutant element exists, so no local cochain complex structure commutes with D.
     * This is a finite lattice statement, not a continuum or physical-spinor theorem. */
    public static RationalMatrix cdtKahlerDiracChiralityCertificate(FiniteCausalTriangulation t) {
        List<RationalMatrix> bs=new CDTGeometryInvariants(t).getIncidenceMatrices();
        int v=bs.get(0).rows(),e=bs.get(0).columns(),f=bs.get(1).columns(),n=v+e+f;
        RationalMatrix d=new CDTSpectralOperator(bs).getDiracOperator();
        int[] deg=new int[n]; for(int i=0;i<n;i++) deg[i]=i<v?0:(i<v+e?1:2);
        Rational[][] gm=new Rational[n][n],ym=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { gm[i][j]=i==j?Rational.of(deg[i]==1?-1:1):Rational.ZERO;
            Rational x=d.get(i,j); ym[i][j]=x.signum()==0?Rational.ZERO:(deg[i]==deg[j]+1?x:(deg[i]+1==deg[j]?x.negate():Rational.ZERO)); }
        RationalMatrix g=new RationalMatrix(gm),y=new RationalMatrix(ym),gd=g.multiply(d),gy=g.multiply(y),id=RationalMatrix.identity(n);
        boolean anti=gd.multiply(d).add(d.multiply(gd)).isZero() && g.multiply(d).add(d.multiply(g)).isZero() && y.multiply(d).add(d.multiply(y)).isZero();
        // components of the D graph
        int[] comp=new int[n]; Arrays.fill(comp,-1); int comps=0;
        for(int s0=0;s0<n;s0++) if(comp[s0]<0) { Deque<Integer> st=new ArrayDeque<>(); st.push(s0); comp[s0]=comps;
            while(!st.isEmpty()) { int x=st.pop(); for(int z=0;z<n;z++) if(comp[z]<0 && d.get(x,z).signum()!=0) { comp[z]=comps; st.push(z); } } comps++; }
        List<int[]> onsite=new ArrayList<>(),range1=new ArrayList<>();
        for(int i=0;i<n;i++) { onsite.add(new int[]{i,i}); range1.add(new int[]{i,i}); for(int j=0;j<n;j++) if(d.get(i,j).signum()!=0) range1.add(new int[]{i,j}); }
        List<RationalVector> a0=supportedSolutions(d,onsite,true),a1=supportedSolutions(d,range1,true),c1=supportedSolutions(d,range1,false);
        int anti3=supportRank(range1,Arrays.asList(g,gd,y),null),antiUnion=supportRank(range1,Arrays.asList(g,gd,y),a1);
        int comm3=supportRank(range1,Arrays.asList(id,d,gy),null),commUnion=supportRank(range1,Arrays.asList(id,d,gy),c1);
        // skew part of the range-1 commutant
        Map<Long,Integer> where=new HashMap<>(); for(int k=0;k<range1.size();k++) where.put((long)range1.get(k)[0]*n+range1.get(k)[1],k);
        List<Rational[]> skewRows=new ArrayList<>();
        for(RationalVector s:c1) { Rational[] row=new Rational[range1.size()];
            for(int k=0;k<range1.size();k++) { int[] ij=range1.get(k); Integer tk=where.get((long)ij[1]*n+ij[0]); row[k]=s.get(k).subtract(tk==null?Rational.ZERO:s.get(tk)).multiply(Rational.of(1,2)); }
            skewRows.add(row); }
        int skew=skewRows.isEmpty()?0:new RationalMatrix(skewRows.toArray(new Rational[0][])).rank();
        RationalMatrix lap=d.multiply(d); boolean l0=false,l2=false;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(lap.get(i,j).signum()!=0) { if(deg[i]==0 && deg[j]==0) l0=true; if(deg[i]==2 && deg[j]==2) l2=true; }
        int chi=v-e+f; Rational trG=g.trace();
        return new RationalMatrix(new Rational[][]{
            {Rational.of(v),Rational.of(e),Rational.of(f),Rational.of(chi),Rational.of(v-f),Rational.of(comps)},
            {Rational.of(a0.size()),Rational.of(a1.size()),Rational.of(anti3),Rational.of(antiUnion),flag(anti),Rational.ZERO},
            {Rational.of(c1.size()),Rational.of(comm3),Rational.of(commUnion),Rational.of(skew),flag(l0),flag(l2)},
            {trG,Rational.of(chi),flag(trG.equals(Rational.of(chi))),Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** Solutions X supported on the given entries of XD+DX=0 (anti) or XD-DX=0. */
    private static List<RationalVector> supportedSolutions(RationalMatrix d,List<int[]> support,boolean anti) {
        int n=d.rows(); Map<Long,Integer> ix=new HashMap<>(); for(int k=0;k<support.size();k++) ix.put((long)support.get(k)[0]*n+support.get(k)[1],k);
        List<List<int[]>> nzCol=new ArrayList<>(),nzRow=new ArrayList<>();
        for(int i=0;i<n;i++) { nzCol.add(new ArrayList<>()); nzRow.add(new ArrayList<>()); }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(d.get(i,j).signum()!=0) { nzCol.get(j).add(new int[]{i}); nzRow.get(i).add(new int[]{j}); }
        Set<RationalVector> rows=new LinkedHashSet<>(); Rational sign=anti?Rational.ONE:Rational.of(-1);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) {
            Rational[] row=new Rational[support.size()]; Arrays.fill(row,Rational.ZERO); boolean nz=false;
            for(int[] c:nzCol.get(b)) { Integer k=ix.get((long)a*n+c[0]); if(k!=null) { row[k]=row[k].add(d.get(c[0],b)); nz=true; } }
            for(int[] c:nzRow.get(a)) { Integer k=ix.get((long)c[0]*n+b); if(k!=null) { row[k]=row[k].add(d.get(a,c[0]).multiply(sign)); nz=true; } }
            if(nz) { boolean any=false; for(Rational x:row) any|=x.signum()!=0; if(any) rows.add(new RationalVector(row)); }
        }
        if(rows.isEmpty()) { List<RationalVector> all=new ArrayList<>(); for(int k=0;k<support.size();k++) all.add(unitVector(support.size(),k)); return all; }
        Rational[][] m=new Rational[rows.size()][]; int r=0; for(RationalVector x:rows) { m[r]=new Rational[support.size()]; for(int k=0;k<support.size();k++) m[r][k]=x.get(k); r++; }
        return new RationalMatrix(m).nullspace();
    }
    /** Rank of the given matrices (restricted to the support; must vanish off it) together with extra vectors. */
    private static int supportRank(List<int[]> support,List<RationalMatrix> ms,List<RationalVector> extra) {
        List<Rational[]> rows=new ArrayList<>(); int n=ms.get(0).rows(); Set<Long> sup=new HashSet<>();
        for(int[] ij:support) sup.add((long)ij[0]*n+ij[1]);
        for(RationalMatrix x:ms) { for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(x.get(i,j).signum()!=0 && !sup.contains((long)i*n+j)) throw new IllegalStateException("operator leaves the declared support");
            Rational[] row=new Rational[support.size()]; for(int k=0;k<support.size();k++) row[k]=x.get(support.get(k)[0],support.get(k)[1]); rows.add(row); }
        if(extra!=null) for(RationalVector v:extra) { Rational[] row=new Rational[support.size()]; for(int k=0;k<support.size();k++) row[k]=v.get(k); rows.add(row); }
        return new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }
    /** Task120/P1: native complex-structure pencil J=L_x+R_y on the ACTUAL O(Q), x,y imaginary.
     * Input [x_1..x_7,y_1..y_7]. Rows:
     * 0: [|x|^2,|y|^2, flag L_xR_y+R_yL_x is scalar, J^2+(|x|^2+|y|^2)I - (L_xR_y+R_yL_x) zero flag,
     *     flag J^2=-I, flag J skew];
     * 1: [dim so(8)-commutant of J, dim of derivations of O commuting with J (stabiliser),
     *     dim Der(O), flag C L_x C = -R_x (conjugation intertwines the L and R families),
     *     ||(L_xR_y+R_yL_x)1 - 2xy||^2 (equals 0), 0].
     * Theorem: J^2=-I iff (x=0,|y|=1) or (y=0,|x|=1): evaluating L_xR_y+R_yL_x at 1 gives 2xy, which
     * is scalar only for y parallel to x, and then 2 lambda L_xR_x has eigenvalues of both signs. */
    public static RationalMatrix octonionComplexStructurePencil(RationalVector xy) {
        if(xy.dimension()!=14) throw MathFailure.invalid("Supply [x_1..x_7,y_1..y_7]");
        Rational[] xa=new Rational[8],ya=new Rational[8]; xa[0]=Rational.ZERO; ya[0]=Rational.ZERO;
        for(int k=0;k<7;k++) { xa[k+1]=xy.get(k); ya[k+1]=xy.get(7+k); }
        RationalVector x=new RationalVector(xa),y=new RationalVector(ya);
        CCDRFinitePath.AlgebraicRoute r=CCDRFinitePath.AlgebraicRoute.DAO;
        RationalMatrix lx=carrierMultiplicationMatrix(r,x,true),ry=carrierMultiplicationMatrix(r,y,false),rx=carrierMultiplicationMatrix(r,x,false),id=RationalMatrix.identity(8);
        RationalMatrix s=lx.multiply(ry).add(ry.multiply(lx)),j=lx.add(ry),j2=j.multiply(j);
        Rational nx=x.dot(x),ny=y.dot(y),c=s.get(0,0);
        boolean scalar=s.subtract(id.scale(c)).isZero();
        boolean expand=j2.add(id.scale(nx.add(ny))).subtract(s).isZero();
        boolean cs=j2.add(id).isZero(),skew=j.add(j.transpose()).isZero();
        Rational[][] cm=new Rational[8][8]; for(int i=0;i<8;i++) for(int k=0;k<8;k++) cm[i][k]=i==k?Rational.of(i==0?1:-1):Rational.ZERO;
        RationalMatrix conj=new RationalMatrix(cm);
        boolean inter=conj.multiply(lx).multiply(conj).add(rx).isZero();
        RationalVector prod=carrierProduct(r,x,y).scale(Rational.of(2)); Rational res=Rational.ZERO;
        for(int k=0;k<8;k++) res=res.add(s.get(k,0).subtract(prod.get(k)).pow(2));
        // so(8) commutant of J
        List<RationalMatrix> so8=new ArrayList<>();
        for(int a=0;a<8;a++) for(int b=a+1;b<8;b++) { Rational[][] e=new Rational[8][8]; for(Rational[] row:e) Arrays.fill(row,Rational.ZERO); e[a][b]=Rational.ONE; e[b][a]=Rational.of(-1); so8.add(new RationalMatrix(e)); }
        int comm=linearCentraliser(so8,Collections.singletonList(j)).size();
        List<RationalMatrix> der=octonionDerivations(),stab=der.isEmpty()?der:linearCentraliser(der,Collections.singletonList(j));
        return new RationalMatrix(new Rational[][]{
            {nx,ny,flag(scalar),flag(expand),flag(cs),flag(skew)},
            {Rational.of(comm),Rational.of(stab.size()),Rational.of(der.size()),flag(inter),res,Rational.ZERO}});
    }
    /** Basis of Der(O(Q)) = g2, solved exactly from D(ab)=D(a)b+aD(b) on basis elements. */
    private static List<RationalMatrix> octonionDerivations() {
        CCDRFinitePath.AlgebraicRoute r=CCDRFinitePath.AlgebraicRoute.DAO;
        RationalVector[][] prod=new RationalVector[8][8];
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) prod[a][b]=carrierProduct(r,unitVector(8,a),unitVector(8,b));
        List<Rational[]> eq=new ArrayList<>();
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) for(int k=0;k<8;k++) {
            Rational[] row=new Rational[64]; Arrays.fill(row,Rational.ZERO);
            for(int c=0;c<8;c++) { Rational p=prod[a][b].get(c); if(p.signum()!=0) row[k*8+c]=row[k*8+c].add(p); }
            for(int c=0;c<8;c++) { Rational p=prod[c][b].get(k); if(p.signum()!=0) row[c*8+a]=row[c*8+a].subtract(p);
                                   Rational q=prod[a][c].get(k); if(q.signum()!=0) row[c*8+b]=row[c*8+b].subtract(q); }
            eq.add(row);
        }
        List<RationalMatrix> out=new ArrayList<>();
        for(RationalVector v:new RationalMatrix(eq.toArray(new Rational[0][])).nullspace()) {
            Rational[][] m=new Rational[8][8]; for(int i=0;i<8;i++) for(int c=0;c<8;c++) m[i][c]=v.get(i*8+c); out.add(new RationalMatrix(m)); }
        return out;
    }
    /** Task115 generalisation (session 15, Direction 7): Pachner-move index law in dimension d.
     * Pachner move (i,d+2-i), i=1..d+1, replaces A*dB by dA*B in the boundary of a (d+1)-simplex,
     * |A|=i. Rows 0..d: the f-vector change of move i; last row: [dim of fibre vectors m with
     * sum_k (-1)^k m_k Delta f_k = 0 for ALL moves, flag Ind(dDelta^{d+1}) = chi(S^d) m_0 on that
     * subspace, chi(S^d), 0...]. With Klee's Dehn-Sommerville dimension count and additivity under
     * disjoint union this gives Ind_pi = chi(M) m_0(pi) on every closed PL d-manifold for
     * Pachner-invariant on-site fibres: the sign is that of chi, never mixed, and odd d gives 0. */
    public static RationalMatrix pachnerIndexLaw(int d) {
        if(d<2 || d>8) throw MathFailure.invalid("2<=d<=8 supported");
        Rational[][] out=new Rational[d+2][d+1];
        for(int i=1;i<=d+1;i++) {
            long[] df=new long[d+1];
            // faces of A*dB removed (those containing all of A, missing >=1 of B... interior), dA*B added
            int na=i,nb=d+2-i;
            for(int k=0;k<=d;k++) { long removed=0,added=0;
                // a k-face of the old ball is interior iff it contains A entirely and misses at least one
                // vertex of B... counted as C(nb, k+1-na) minus the full-B case excluded automatically
                int fromB=k+1-na; if(fromB>=0 && fromB<nb) removed=binom(nb,fromB);
                int fromA=k+1-nb; if(fromA>=0 && fromA<na) added=binom(na,fromA);
                df[k]=added-removed; }
            for(int k=0;k<=d;k++) out[i-1][k]=Rational.of(df[k]);
        }
        Rational[][] eq=new Rational[d+1][d+1];
        for(int i=0;i<=d;i++) for(int k=0;k<=d;k++) eq[i][k]=out[i][k].multiply(Rational.of(k%2==0?1:-1));
        List<RationalVector> inv=new RationalMatrix(eq).nullspace();
        int chi=d%2==0?2:0; boolean law=true;
        for(RationalVector m:inv) { Rational ind=Rational.ZERO; for(int k=0;k<=d;k++) ind=ind.add(Rational.of((k%2==0?1:-1)*binom(d+2,k+1)).multiply(m.get(k))); law&=ind.equals(m.get(0).multiply(Rational.of(chi))); }
        Arrays.fill(out[d+1],Rational.ZERO); out[d+1][0]=Rational.of(inv.size()); out[d+1][1]=flag(law); out[d+1][2]=Rational.of(chi);
        return new RationalMatrix(out);
    }
    private static long binom(int n,int k) { if(k<0||k>n) return 0; long r=1; for(int j=1;j<=k;j++) r=r*(n-k+j)/j; return r; }
    private static RationalMatrix column(RationalVector x) {
        Rational[][] m=new Rational[x.dimension()][1]; for(int i=0;i<x.dimension();i++) m[i][0]=x.get(i); return new RationalMatrix(m);
    }
    private static RationalMatrix cayley(RationalMatrix x) {
        RationalMatrix id=RationalMatrix.identity(x.rows()),h=x.scale(Rational.of(1,2));
        return id.add(h).multiply(id.subtract(h).inverse());
    }
    /** A=[d0_nabla | d1_nabla^T] with 8x8 blocks; null transports give the flat operator. */
    private static RationalMatrix twistedEvenToOdd(RationalMatrix b0,RationalMatrix b1,RationalMatrix[] edgeT,RationalMatrix[] faceT) {
        int v=b0.rows(),e=b0.columns(),f=b1.columns();
        Rational[][] m=new Rational[8*e][8*(v+f)]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        RationalMatrix id=RationalMatrix.identity(8);
        for(int k=0;k<e;k++) for(int a=0;a<v;a++) { Rational s=b0.get(a,k); if(s.signum()==0) continue;
            RationalMatrix blk=(edgeT!=null && s.signum()>0)?edgeT[k]:id; putBlock(m,8*k,8*a,blk.scale(s)); }
        for(int g=0;g<f;g++) { int first=-1; for(int k=0;k<e;k++) { Rational s=b1.get(k,g); if(s.signum()==0) continue;
            if(first<0) first=k; RationalMatrix blk=(faceT!=null && first==k)?faceT[g]:id;
            putBlock(m,8*k,8*(v+g),blk.transpose().scale(s)); } }
        return new RationalMatrix(m);
    }
    /** d1_nabla d0_nabla = 0 test, with d0 the first 8V columns of A and d1^T the last 8F columns. */
    private static boolean twistedSquareVanishes(RationalMatrix a,int v,int e,int f) {
        for(int g=0;g<8*f;g++) for(int c=0;c<8*v;c++) { Rational s=Rational.ZERO;
            for(int k=0;k<8*e;k++) { Rational x=a.get(k,8*v+g); if(x.signum()!=0) { Rational y=a.get(k,c); if(y.signum()!=0) s=s.add(x.multiply(y)); } }
            if(s.signum()!=0) return false; }
        return true;
    }
    private static void putBlock(Rational[][] m,int r,int c,RationalMatrix blk) {
        for(int i=0;i<blk.rows();i++) for(int j=0;j<blk.columns();j++) m[r+i][c+j]=blk.get(i,j);
    }
    /** [even kernel, odd kernel] of A restricted to the invariant fibre sector spanned by basis columns. */
    private static int[] sectorKernels(RationalMatrix a,RationalMatrix basis,int evenCells,int oddCells) {
        int w=basis.columns();
        return new int[]{w*evenCells-a.multiply(kronIdentity(evenCells,basis)).rank(),w*oddCells-a.transpose().multiply(kronIdentity(oddCells,basis)).rank()};
    }
    private static RationalMatrix kronIdentity(int n,RationalMatrix basis) {
        int r=basis.rows(),c=basis.columns(); Rational[][] m=new Rational[n*r][n*c]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        for(int k=0;k<n;k++) putBlock(m,k*r,k*c,basis);
        return new RationalMatrix(m);
    }
    private static Rational flag(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    private static mathematics.calculus.Polynomial xPower(int k) {
        Rational[] c=new Rational[k+1]; Arrays.fill(c,Rational.ZERO); c[k]=Rational.ONE; return new mathematics.calculus.Polynomial(c);
    }
    private static List<RationalMatrix> symmetricParts(List<RationalMatrix> ms) {
        List<RationalMatrix> out=new ArrayList<>(); for(RationalMatrix m:ms) out.add(m.add(m.transpose())); return out;
    }
    /** dim_Q comm{D,Gamma} for D=[[0,A^T],[A,0]] in the Gamma eigenbasis: X=diag(P,R) with
     * R A = A P and P A^T = A^T R (A is odd-by-even). Exact; equivalent to the full commutant. */
    private static int gradedCommutantDimension(RationalMatrix a) {
        int no=a.rows(),ne=a.columns(),unknowns=ne*ne+no*no; List<Rational[]> eq=new ArrayList<>();
        for(int i=0;i<no;i++) for(int j=0;j<ne;j++) { // (R A - A P)_{ij}
            Rational[] row=new Rational[unknowns]; Arrays.fill(row,Rational.ZERO); boolean nz=false;
            for(int l=0;l<no;l++) { Rational x=a.get(l,j); if(x.signum()!=0) { row[ne*ne+i*no+l]=row[ne*ne+i*no+l].add(x); nz=true; } }
            for(int l=0;l<ne;l++) { Rational y=a.get(i,l); if(y.signum()!=0) { row[l*ne+j]=row[l*ne+j].subtract(y); nz=true; } }
            if(nz) eq.add(row);
        }
        for(int i=0;i<ne;i++) for(int j=0;j<no;j++) { // (P A^T - A^T R)_{ij}
            Rational[] row=new Rational[unknowns]; Arrays.fill(row,Rational.ZERO); boolean nz=false;
            for(int l=0;l<ne;l++) { Rational x=a.get(j,l); if(x.signum()!=0) { row[i*ne+l]=row[i*ne+l].add(x); nz=true; } }
            for(int l=0;l<no;l++) { Rational y=a.get(l,i); if(y.signum()!=0) { row[ne*ne+l*no+j]=row[ne*ne+l*no+j].subtract(y); nz=true; } }
            if(nz) eq.add(row);
        }
        return eq.isEmpty()?unknowns:unknowns-new RationalMatrix(eq.toArray(new Rational[0][])).rank();
    }
    /** dim_Q of {X in M_n(Q): X A = A X for all A}, exact. */
    private static int commutantDimension(List<RationalMatrix> as,int n) {
        List<Rational[]> eq=new ArrayList<>();
        for(RationalMatrix a:as) for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
            Rational[] row=new Rational[n*n]; Arrays.fill(row,Rational.ZERO); boolean nz=false;
            for(int l=0;l<n;l++) {
                Rational x=a.get(l,j); if(x.signum()!=0) { row[i*n+l]=row[i*n+l].add(x); nz=true; }
                Rational y=a.get(i,l); if(y.signum()!=0) { row[l*n+j]=row[l*n+j].subtract(y); nz=true; }
            }
            if(nz) eq.add(row);
        }
        return eq.isEmpty()?n*n:n*n-new RationalMatrix(eq.toArray(new Rational[0][])).rank();
    }
    private static List<RationalMatrix> linearCentraliser(List<RationalMatrix> ambient,List<RationalMatrix> targets) {
        int d=ambient.get(0).rows(),n=ambient.size(); Rational[][] equations=new Rational[targets.size()*d*d][n];
        for(int t=0;t<targets.size();t++) for(int a=0;a<n;a++) {
            RationalMatrix br=sparseMultiply(ambient.get(a),targets.get(t)).subtract(sparseMultiply(targets.get(t),ambient.get(a)));
            for(int i=0;i<d;i++) for(int j=0;j<d;j++) equations[t*d*d+i*d+j][a]=br.get(i,j);
        }
        List<RationalMatrix> result=new ArrayList<>();
        for(RationalVector v:new RationalMatrix(equations).nullspace()) {
            RationalMatrix x=zero(d); for(int a=0;a<n;a++) if(v.get(a).signum()!=0) x=x.add(ambient.get(a).scale(v.get(a))); result.add(x);
        }
        return result;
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
    /** Same exact equation/column space as flattened matrices, after deleting
     * zero and duplicate equations. This changes neither rank, nullspace nor
     * pivot columns, and avoids eliminating tens of thousands of repeated rows
     * in a multiplicity representation. No numerical rank tolerance is used. */
    private static RationalMatrix distinctCoefficientEquations(List<RationalMatrix> ms) {
        Set<RationalVector> seen=new LinkedHashSet<>(); int n=ms.size();
        for(int i=0;i<ms.get(0).rows();i++) for(int j=0;j<ms.get(0).columns();j++) {
            Rational[] row=new Rational[n]; boolean nonzero=false;
            for(int a=0;a<n;a++) { row[a]=ms.get(a).get(i,j); nonzero|=row[a].signum()!=0; }
            if(nonzero) seen.add(new RationalVector(row));
        }
        if(seen.isEmpty()) { Rational[][] zero=new Rational[1][n]; Arrays.fill(zero[0],Rational.ZERO); return new RationalMatrix(zero); }
        Rational[][] out=new Rational[seen.size()][n]; int i=0;
        for(RationalVector v:seen) { for(int a=0;a<n;a++) out[i][a]=v.get(a); i++; }
        return new RationalMatrix(out);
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
    // ===================== Session 16 (Tasks123-139): exact CDT doubled/overlap/foliated/range-r, octonion colour centraliser =====================
    /** Exact Sylvester inertia [n_+, n_-, n_0] of a real symmetric rational matrix (Schur-complement
     * congruence with 2x2 off-diagonal pivots made diagonal by an elementary congruence). */
    public static int[] exactInertia(RationalMatrix s) {
        int n=s.rows(); if(n!=s.columns() || !s.equals(s.transpose())) throw MathFailure.invalid("symmetric matrix required");
        Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=s.get(i,j);
        boolean[] done=new boolean[n]; int pos=0,neg=0;
        while(true) {
            int p=-1; for(int i=0;i<n && p<0;i++) if(!done[i] && a[i][i].signum()!=0) p=i;
            if(p<0) {
                int pi=-1,pj=-1;
                for(int i=0;i<n && pi<0;i++) if(!done[i]) for(int j=0;j<n;j++) if(j!=i && !done[j] && a[i][j].signum()!=0) { pi=i; pj=j; break; }
                if(pi<0) break;
                for(int k=0;k<n;k++) a[pi][k]=a[pi][k].add(a[pj][k]);
                for(int k=0;k<n;k++) a[k][pi]=a[k][pi].add(a[k][pj]);
                p=pi;
            }
            Rational piv=a[p][p]; if(piv.signum()>0) pos++; else neg++; done[p]=true;
            Rational[] col=new Rational[n]; for(int i=0;i<n;i++) col[i]=a[i][p];
            for(int i=0;i<n;i++) if(!done[i] && col[i].signum()!=0) { Rational f=col[i].divide(piv);
                for(int k=0;k<n;k++) if(!done[k] && col[k].signum()!=0) a[i][k]=a[i][k].subtract(f.multiply(col[k])); }
        }
        return new int[]{pos,neg,n-pos-neg};
    }
    /** Cell degrees of the native strip complex in the order vertices, edges, triangles. */
    private static int[] cellDegrees(int v,int e,int f) { int[] deg=new int[v+e+f]; for(int i=0;i<deg.length;i++) deg[i]=i<v?0:(i<v+e?1:2); return deg; }
    /** Task127/128: the degree-raising U(1)-covariant coboundary d_U on C^0+C^1+C^2 of the native strip, as [Re, Im].
     * Each simplex carries the field at its LOWEST vertex; d_U(sigma->tau) transports from base(sigma) to base(tau)
     * along the edge of tau (U_ab for a<b means transport b->a of the value, i.e. (d_U f)(ab)=U_ab f(b)-f(a)).
     * Background: the wrap edge (first,last vertex) of spatial cycle t carries i^(q t); s=1 multiplies by the flat Z2 cocycle (-1)^w (Task128).
     * q puts Z4 curvature on the triangles adjacent to the wrap edges; s=1 is the antiperiodic (Neveu-Schwarz) spin twist, curvature-free.
     * With q=s=0 this is exactly the native integral coboundary (transpose of CDTGeometryInvariants' boundaries). */
    private static RationalMatrix[] gaugedCoboundary(FiniteCausalTriangulation t,int q,int s) {
        List<int[]> edges=t.edges(); int[][] faces=t.triangles(); int v=t.vertexCount(),e=edges.size(),f=faces.length,n=v+e+f;
        int[] first=new int[t.layerCount()],last=new int[t.layerCount()]; Arrays.fill(first,Integer.MAX_VALUE); Arrays.fill(last,-1);
        for(int x=0;x<v;x++) { int ti=t.vertexTime(x); first[ti]=Math.min(first[ti],x); last[ti]=Math.max(last[ti],x); }
        Map<Long,Integer> ix=new HashMap<>(); int[] phase=new int[e];
        for(int k=0;k<e;k++) { int a=edges.get(k)[0],b=edges.get(k)[1]; ix.put((long)a*n+b,k);
            int ta=t.vertexTime(a); if(ta==t.vertexTime(b) && a==first[ta] && b==last[ta] && last[ta]-first[ta]>=2) phase[k]=Math.floorMod(q*ta,4); }
        if(s!=0) { int[] w=flatZ2SpinCocycle(t); if(w==null) throw MathFailure.undefined("no flat Z2 cocycle with odd slice holonomy (H^1(M;Z2) trivial)");
            for(int k=0;k<e;k++) phase[k]=Math.floorMod(phase[k]+2*s*w[k],4); }
        Rational[][] re=new Rational[n][n],im=new Rational[n][n]; for(Rational[] r:re) Arrays.fill(r,Rational.ZERO); for(Rational[] r:im) Arrays.fill(r,Rational.ZERO);
        for(int k=0;k<e;k++) { int a=edges.get(k)[0],b=edges.get(k)[1];
            re[v+k][a]=re[v+k][a].subtract(Rational.ONE); addPhase(re,im,v+k,b,phase[k],Rational.ONE); }
        for(int c=0;c<f;c++) { int[] x=faces[c].clone(); Arrays.sort(x); int r=v+e+c;
            int ab=ix.get((long)x[0]*n+x[1]),bc=ix.get((long)x[1]*n+x[2]),ac=ix.get((long)x[0]*n+x[2]);
            addPhase(re,im,r,v+bc,phase[ab],Rational.ONE); re[r][v+ac]=re[r][v+ac].subtract(Rational.ONE); re[r][v+ab]=re[r][v+ab].add(Rational.ONE); }
        return new RationalMatrix[]{new RationalMatrix(re),new RationalMatrix(im)};
    }
    /** Task128: a FLAT Z2 1-cocycle w (w_ab+w_bc+w_ac=0 mod 2 on every triangle) with odd holonomy around the spatial
     * cycle of layer 0, solved by exact GF(2) elimination; null if none exists (e.g. on a disk). Its class generates
     * H^1(S^1x[0,T];Z2)=Z2, i.e. it is the antiperiodic (Neveu-Schwarz) spin twist relative to the periodic one. */
    static int[] flatZ2SpinCocycle(FiniteCausalTriangulation t) {
        List<int[]> edges=t.edges(); int[][] faces=t.triangles(); int e=edges.size(),nv=t.vertexCount();
        Map<Long,Integer> ix=new HashMap<>(); for(int k=0;k<e;k++) ix.put((long)edges.get(k)[0]*nv+edges.get(k)[1],k);
        List<BitSet> rows=new ArrayList<>();
        for(int[] f0:faces) { int[] x=f0.clone(); Arrays.sort(x); BitSet r=new BitSet(e+1);
            r.flip(ix.get((long)x[0]*nv+x[1])); r.flip(ix.get((long)x[1]*nv+x[2])); r.flip(ix.get((long)x[0]*nv+x[2])); rows.add(r); }
        BitSet hol=new BitSet(e+1); boolean any=false;
        for(int k=0;k<e;k++) { int a=edges.get(k)[0],b=edges.get(k)[1]; if(t.vertexTime(a)==0 && t.vertexTime(b)==0) { hol.flip(k); any=true; } }
        int layer0=0,spatial0=0; for(int x=0;x<nv;x++) if(t.vertexTime(x)==0) layer0++; for(int k=0;k<e;k++) if(hol.get(k)) spatial0++;
        if(!any || spatial0!=layer0) return null; hol.set(e); rows.add(hol);
        int[] pivCol=new int[rows.size()]; int rank=0;
        for(int c=0;c<e && rank<rows.size();c++) { int p=-1; for(int i=rank;i<rows.size();i++) if(rows.get(i).get(c)) { p=i; break; }
            if(p<0) continue; Collections.swap(rows,rank,p);
            for(int i=0;i<rows.size();i++) if(i!=rank && rows.get(i).get(c)) rows.get(i).xor(rows.get(rank));
            pivCol[rank++]=c; }
        for(int i=rank;i<rows.size();i++) if(rows.get(i).get(e)) return null;
        int[] w=new int[e]; for(int i=0;i<rank;i++) w[pivCol[i]]=rows.get(i).get(e)?1:0;
        return w;
    }
    private static void addPhase(Rational[][] re,Rational[][] im,int r,int c,int k,Rational w) {
        switch(k) { case 0: re[r][c]=re[r][c].add(w); break; case 1: im[r][c]=im[r][c].add(w); break;
                    case 2: re[r][c]=re[r][c].subtract(w); break; default: im[r][c]=im[r][c].subtract(w); }
    }
    /** Real 2n x 2n image [[A,-B],[B,A]] of A+iB (an R-algebra embedding of M_n(C)). */
    private static RationalMatrix realify(RationalMatrix a,RationalMatrix b) {
        int n=a.rows(),m=a.columns(); Rational[][] out=new Rational[2*n][2*m];
        for(int i=0;i<n;i++) for(int j=0;j<m;j++) { out[i][j]=a.get(i,j); out[i][m+j]=b.get(i,j).negate(); out[n+i][j]=b.get(i,j); out[n+i][m+j]=a.get(i,j); }
        return new RationalMatrix(out);
    }
    private static RationalMatrix diagonalSigns(int[] deg) { Rational[][] m=new Rational[deg.length][deg.length]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); for(int i=0;i<deg.length;i++) m[i][i]=Rational.of(deg[i]%2==0?1:-1); return new RationalMatrix(m); }
    /** Task124/127/128 (P1): exact gauge-covariant Kaehler-Dirac data and Ginsparg-Wilson/overlap indices on the native strip.
     * D_U=d_U+d_U^*, eps=cochain parity, H_W = eps(iD_U+W-m), Ind_ov = -(n_+(H)-n_-(H))/2 (exact Sylvester inertia of
     * the realified Hermitian kernel; the overlap D_ov=1+eps sign(H) is never formed, so no irrational step occurs).
     * W choices: A = D_U^2 (a FUNCTION of D_U), B = d_U^*d_U - d_U d_U^* (signed Hodge), C = d_U^*d_U (up Laplacian).
     * Theorem T124.1: for W=f(D_U^2) and f(0)!=m, Ind_ov = -sign(f(0)-m) chi/2 for EVERY gauge field (gauge-blind).
     * Rows: 0 [v,e,f,chi,q,s]; 1 [dim_C ker D_U, even kernel, odd kernel, even-odd, flag d_U^2=0 (flat), mass m];
     * 2 [Ind_A, H_A invertible, Ind_B, H_B invertible, Ind_C, H_C invertible];
     * 3 [flag Ind_A = -sign(-m)chi/2, flag (q,s)=(0,0) reproduces the native D, flag D_U Hermitian, flag eps D_U = -D_U eps,
     * flag a flat Z2 spin twist exists (H^1(M;Z2) nontrivial), 0]. s=1 adds the FLAT antiperiodic twist (-1)^w of flatZ2SpinCocycle. */
    public static RationalMatrix cdtGaugedOverlapIndexCertificate(FiniteCausalTriangulation t,Rational m,int q,int s) {
        if(m.signum()==0) throw MathFailure.invalid("nonzero mass required");
        List<RationalMatrix> bs=new CDTGeometryInvariants(t).getIncidenceMatrices();
        int v=bs.get(0).rows(),e=bs.get(0).columns(),f=bs.get(1).columns(),n=v+e+f,chi=v-e+f; int[] deg=cellDegrees(v,e,f);
        RationalMatrix[] d=gaugedCoboundary(t,q,s);
        RationalMatrix dr=realify(d[0],d[1]),dAdj=dr.transpose(),Dr=dr.add(dAdj),eps=diagonalSigns(deg),eps2=realify(eps,zero(n));
        RationalMatrix native0=new CDTSpectralOperator(bs).getDiracOperator();
        RationalMatrix[] d00=gaugedCoboundary(t,0,0); boolean reproduces=d00[0].add(d00[0].transpose()).equals(native0) && d00[1].isZero();
        boolean flat=sparseMultiply(dr,dr).isZero(),herm=Dr.equals(Dr.transpose()),anti=eps2.multiply(Dr).add(Dr.multiply(eps2)).isZero();
        // i*D in the realified picture is the block rotation J=[[0,-1],[1,0]] times D
        Rational[][] jm=new Rational[2*n][2*n]; for(Rational[] r:jm) Arrays.fill(r,Rational.ZERO); for(int i=0;i<n;i++) { jm[i][n+i]=Rational.of(-1); jm[n+i][i]=Rational.ONE; }
        RationalMatrix J=new RationalMatrix(jm),iD=J.multiply(Dr);
        RationalMatrix id2=RationalMatrix.identity(2*n).scale(m);
        RationalMatrix[] ws={sparseMultiply(Dr,Dr),sparseMultiply(dAdj,dr).subtract(sparseMultiply(dr,dAdj)),sparseMultiply(dAdj,dr)};
        Rational[] row2=new Rational[6];
        for(int k=0;k<3;k++) { RationalMatrix h=eps2.multiply(iD.add(ws[k]).subtract(id2)); int[] in=exactInertia(h);
            row2[2*k]=new Rational(java.math.BigInteger.valueOf(-(in[0]-in[1])),java.math.BigInteger.valueOf(4)); row2[2*k+1]=flag(in[2]==0); }
        // complex kernel dims via realified ranks of the odd->even block
        int ne=0; for(int x:deg) if(x%2==0) ne++; int no=n-ne;
        int rank=Dr.rank()/2; int kerC=n-rank;
        // ker D = ker D restricted to even + odd parts (D^2 commutes with eps); even kernel = ne - rank(odd<-even block)
        Rational[][] blk=new Rational[2*no][2*ne]; int ri=0;
        for(int i=0;i<2*n;i++) if(deg[i%n]%2==1) { int ci=0; for(int j=0;j<2*n;j++) if(deg[j%n]%2==0) blk[ri][ci++]=Dr.get(i,j); ri++; }
        int rb=new RationalMatrix(blk).rank()/2; int kEven=ne-rb,kOdd=no-rb;
        Rational expectA=new Rational(java.math.BigInteger.valueOf((m.signum()>0?1:-1)*chi),java.math.BigInteger.valueOf(2));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(v),Rational.of(e),Rational.of(f),Rational.of(chi),Rational.of(q),Rational.of(s)},
            {Rational.of(kerC),Rational.of(kEven),Rational.of(kOdd),Rational.of(kEven-kOdd),flag(flat),m},
            row2,
            {flag(row2[1].equals(Rational.ONE) && row2[0].equals(expectA)),flag(reproduces),flag(herm),flag(anti),flag(flatZ2SpinCocycle(t)!=null),Rational.ZERO}});
    }
    /** Task123/129 (P1): the primal+dual doubled Kaehler-Dirac complex on the native strip.
     * Dual cochains are indexed by primal cells (dual degree 2-k); the dual coboundary is the transposed incidence with the
     * standard orientation sign, dtilde[sigma][tau]=(-1)^{dim sigma} d[tau][sigma], i.e. dtilde=eps d^T. Dtilde=dtilde+dtilde^T.
     * The Hodge map sigma -> *sigma with the sign pattern H=diag(+1,-1,-1) on degrees 0,1,2 gives Gamma_*=[[0,H],[H,0]].
     * Theorem T123.1: H Dtilde H = -D, Gamma_* is an involution anticommuting with D2=D+Dtilde, and Ind(D2,Gamma_*)=0
     * because the primal/dual grading K=1+(-1) commutes with D2 and anticommutes with Gamma_*.
     * Rows: 0 [v,e,f,chi,n,f0-f2]; 1 [flag dtilde^2=0, flag H Dtilde H=-D, flag Gamma^2=1, flag {Gamma,D2}=0, tr Gamma, Ind on ker D2];
     * 2 [dim ker D, dim ker D2, flag Dtilde=-eps(d-d^T), dim taste commutant of D2, dim taste commutant of {D2,Gamma_*}, flag f0=f2 (primal * possible)]. */
    public static RationalMatrix cdtDoubledHodgeKahlerDiracCertificate(FiniteCausalTriangulation t) {
        List<RationalMatrix> bs=new CDTGeometryInvariants(t).getIncidenceMatrices();
        int v=bs.get(0).rows(),e=bs.get(0).columns(),f=bs.get(1).columns(),n=v+e+f,chi=v-e+f; int[] deg=cellDegrees(v,e,f);
        RationalMatrix D=new CDTSpectralOperator(bs).getDiracOperator(),d=gaugedCoboundary(t,0,0)[0],eps=diagonalSigns(deg);
        RationalMatrix dt=eps.multiply(d.transpose()),Dt=dt.add(dt.transpose());
        Rational[][] hm=new Rational[n][n]; for(Rational[] r:hm) Arrays.fill(r,Rational.ZERO); for(int i=0;i<n;i++) hm[i][i]=Rational.of(deg[i]==0?1:-1);
        RationalMatrix H=new RationalMatrix(hm),Z=zero(n),I=RationalMatrix.identity(n);
        RationalMatrix D2=block(D,Z,Z,Dt),G=block(Z,H,H,Z),I2=RationalMatrix.identity(2*n);
        boolean dd=dt.multiply(dt).isZero(),hodge=H.multiply(Dt).multiply(H).add(D).isZero(),inv=G.multiply(G).equals(I2),anti=G.multiply(D2).add(D2.multiply(G)).isZero();
        List<RationalVector> ker=D2.nullspace(); Rational ind=Rational.ZERO;
        if(!ker.isEmpty()) { Rational[][] bm=new Rational[2*n][ker.size()]; for(int i=0;i<2*n;i++) for(int k=0;k<ker.size();k++) bm[i][k]=ker.get(k).get(i);
            RationalMatrix B=new RationalMatrix(bm),Bt=B.transpose(); ind=Bt.multiply(B).inverse().multiply(Bt).multiply(G).multiply(B).trace(); }
        // taste operators: U0 (A x 1) U0 with U0 = 1 + eps H, which maps D2 to D+D
        RationalMatrix eh=eps.multiply(H),U0=block(I,Z,Z,eh);
        List<RationalMatrix> taste=new ArrayList<>();
        Rational[][] units={{Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ONE}};
        for(Rational[] a:units) taste.add(U0.multiply(block(I.scale(a[0]),I.scale(a[1]),I.scale(a[2]),I.scale(a[3]))).multiply(U0));
        int c1=linearCentraliser(taste,Collections.singletonList(D2)).size(),c2=linearCentraliser(taste,Arrays.asList(D2,G)).size();
        RationalMatrix y=d.subtract(d.transpose());
        return new RationalMatrix(new Rational[][]{
            {Rational.of(v),Rational.of(e),Rational.of(f),Rational.of(chi),Rational.of(n),Rational.of(v-f)},
            {flag(dd),flag(hodge),flag(inv),flag(anti),G.trace(),ind},
            {Rational.of(D.nullspace().size()),Rational.of(ker.size()),flag(Dt.add(eps.multiply(y)).isZero()),Rational.of(c1),Rational.of(c2),flag(v==f)}});
    }
    private static RationalMatrix block(RationalMatrix a,RationalMatrix b,RationalMatrix c,RationalMatrix d) {
        int n=a.rows(); Rational[][] m=new Rational[2*n][2*n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { m[i][j]=a.get(i,j); m[i][n+j]=b.get(i,j); m[n+i][j]=c.get(i,j); m[n+i][n+j]=d.get(i,j); }
        return new RationalMatrix(m);
    }
    /** Task125 (P1/Direction 7): index law for CAUSAL-TYPE fibres under the CDT foliation-preserving moves, d=2 or 3.
     * d=2 types [v, e_space, e_time, t(2,1), t(1,2)], index signs (+,-,-,+,+); moves (2,4): [1,1,2,1,1], flip (2,2): 0.
     * d=3 types [v, e_s, e_t, f_s, f(2,1), f(1,2), T(3,1), T(1,3), T(2,2)], signs (+,-,-,+,+,+,-,-,-);
     * moves (2,6): [1,3,2,2,3,3,2,2,0], (2,3): [0,0,1,0,1,1,0,0,1], (4,4): 0.
     * Closed periodic-time 3D CDT with slice surface Sigma: f = A(1,0,1,0,0,0,0,0,0) + B(1/2,3/2,1,1,3/2,3/2,1,1,0) + C(0,0,1,0,1,1,0,0,1)
     * with A=T chi(Sigma), B=total spatial triangles, C=#T(2,2) (derived from slice Euler, face-gluing and 3-manifold Euler).
     * 2D cylinder S^1x[0,T]: f = S(1,1,2,1,1) + n_0(0,0,-1,0,-1) + n_T(0,0,-1,-1,0), S = total vertices.
     * Rows 0..k-1: move vectors; row k: [typed invariant dim, untyped Pachner invariant dim, flag Pachner fibres are typed-invariant,
     * flag index coefficients of B,C (d=3) or S (d=2) vanish on the invariant subspace, 0...];
     * row k+1: coefficient functional of the surviving index: d=3: coefficient vector of A (Ind = (m_v-m_et) T chi(Sigma));
     *          d=2: coefficient of n_0 then n_T is given in row k+2. */
    public static RationalMatrix cdtFoliatedMoveIndexLaw(int d) {
        long[][] moves; long[] sg; long[][] basis; int types;
        if(d==2) { types=5; sg=new long[]{1,-1,-1,1,1}; moves=new long[][]{{1,1,2,1,1},{0,0,0,0,0}};
            basis=new long[][]{{1,1,2,1,1},{0,0,-1,0,-1},{0,0,-1,-1,0}}; }
        else if(d==3) { types=9; sg=new long[]{1,-1,-1,1,1,1,-1,-1,-1}; moves=new long[][]{{1,3,2,2,3,3,2,2,0},{0,0,1,0,1,1,0,0,1},{0,0,0,0,0,0,0,0,0}};
            basis=new long[][]{{2,0,2,0,0,0,0,0,0},{1,3,2,2,3,3,2,2,0},{0,0,1,0,1,1,0,0,1}}; } // A-row doubled, B-row doubled (integers)
        else throw MathFailure.invalid("d=2 or d=3");
        Rational[][] eq=new Rational[moves.length][types];
        for(int i=0;i<moves.length;i++) for(int k=0;k<types;k++) eq[i][k]=Rational.of(sg[k]*moves[i][k]);
        List<RationalVector> inv=new RationalMatrix(eq).nullspace();
        // untyped Pachner fibres embedded by dimension
        int[] dim=d==2?new int[]{0,1,1,2,2}:new int[]{0,1,1,2,2,2,3,3,3};
        RationalMatrix pach=pachnerIndexLaw(d); int pdim=pach.get(d+1,0).numerator().intValueExact();
        Rational[][] peq=new Rational[d+1][d+1]; for(int i=0;i<=d;i++) for(int k=0;k<=d;k++) peq[i][k]=pach.get(i,k).multiply(Rational.of(k%2==0?1:-1));
        boolean embeds=true;
        for(RationalVector p:new RationalMatrix(peq).nullspace()) { for(long[] mv:moves) { Rational s=Rational.ZERO; for(int k=0;k<types;k++) s=s.add(Rational.of(sg[k]*mv[k]).multiply(p.get(dim[k]))); embeds&=s.signum()==0; } }
        boolean vanish=true; Rational[][] coeff=new Rational[basis.length][inv.size()];
        for(int b=0;b<basis.length;b++) for(int j=0;j<inv.size();j++) { Rational s=Rational.ZERO; for(int k=0;k<types;k++) s=s.add(Rational.of(sg[k]*basis[b][k]).multiply(inv.get(j).get(k))); coeff[b][j]=s; }
        if(d==3) { for(int b=1;b<3;b++) for(Rational x:coeff[b]) vanish&=x.signum()==0;
                   for(int j=0;j<inv.size();j++) vanish&=coeff[0][j].equals(inv.get(j).get(0).subtract(inv.get(j).get(2)).multiply(Rational.of(2))); }
        else { for(Rational x:coeff[0]) vanish&=x.signum()==0; }
        int w=Math.max(types,inv.size()); Rational[][] out=new Rational[moves.length+3][w]; for(Rational[] r:out) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<moves.length;i++) for(int k=0;k<types;k++) out[i][k]=Rational.of(moves[i][k]);
        out[moves.length][0]=Rational.of(inv.size()); out[moves.length][1]=Rational.of(pdim); out[moves.length][2]=flag(embeds); out[moves.length][3]=flag(vanish);
        if(d==3) for(int j=0;j<inv.size();j++) out[moves.length+1][j]=coeff[0][j].divide(Rational.of(2));
        else for(int j=0;j<inv.size();j++) { out[moves.length+1][j]=coeff[1][j]; out[moves.length+2][j]=coeff[2][j]; }
        return new RationalMatrix(out);
    }
    /** Task125 native 2D check: typed face counts of an ACTUAL strip [v, e_s, e_t, t21, t12, n_0, n_T] and the typed-fibre index
     * sum (+m_v -m_s -m_t +m21 +m12). Returns [[counts...],[Ind direct, Ind via S n_0 n_T decomposition, flag equal,
     * invariance residual m_v-m_s-2m_t+m21+m12, (m_t-m12) n_0+(m_t-m21) n_T, 0, 0]]. */
    public static RationalMatrix cdtTypedFibreIndex(FiniteCausalTriangulation t,RationalVector m) {
        if(m.dimension()!=5) throw MathFailure.invalid("Supply [m_v,m_s,m_t,m21,m12]");
        long vv=t.vertexCount(),es=0,et=0,t21=0,t12=0; for(int[] e:t.edges()) { if(t.vertexTime(e[0])==t.vertexTime(e[1])) es++; else et++; }
        for(int[] x:t.triangles()) { int lo=Integer.MAX_VALUE; for(int y:x) lo=Math.min(lo,t.vertexTime(y)); int c=0; for(int y:x) if(t.vertexTime(y)==lo) c++; if(c==2) t21++; else t12++; }
        int[] prof=t.volumeProfile(); long n0=prof[0],nT=prof[prof.length-1];
        long[] cnt={vv,es,et,t21,t12}; long[] sg={1,-1,-1,1,1}; Rational ind=Rational.ZERO; for(int k=0;k<5;k++) ind=ind.add(m.get(k).multiply(Rational.of(sg[k]*cnt[k])));
        Rational res=m.get(0).subtract(m.get(1)).subtract(m.get(2).multiply(Rational.of(2))).add(m.get(3)).add(m.get(4));
        Rational bnd=m.get(2).subtract(m.get(4)).multiply(Rational.of(n0)).add(m.get(2).subtract(m.get(3)).multiply(Rational.of(nT)));
        Rational viaS=res.multiply(Rational.of(vv)).add(bnd);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(vv),Rational.of(es),Rational.of(et),Rational.of(t21),Rational.of(t12),Rational.of(n0),Rational.of(nT)},
            {ind,viaS,flag(ind.equals(viaS)),res,bnd,Rational.ZERO,Rational.ZERO}});
    }
    /** Task126 (P1): support-radius-r commutant/anticommutant of the native Kaehler-Dirac D on a strip.
     * Support = pairs at graph distance <= r in the D-graph. W_r = span of words of length <= r in {d,d^T}, times {1,eps}.
     * Rows: 0 [r, n, support size, dim anticommutant A_r, dim commutant C_r, dim W_r];
     * 1 [dim(A_r cap W_r), dim(C_r cap W_r), new anticommuting directions dim A_r - dim(A_r cap W_r), new commuting directions, 0, 0]. */
    public static RationalMatrix cdtRangeChiralityCertificate(FiniteCausalTriangulation t,int r) {
        if(r<1 || r>3) throw MathFailure.invalid("1<=r<=3");
        List<RationalMatrix> bs=new CDTGeometryInvariants(t).getIncidenceMatrices();
        int v=bs.get(0).rows(),e=bs.get(0).columns(),f=bs.get(1).columns(),n=v+e+f;
        RationalMatrix D=new CDTSpectralOperator(bs).getDiracOperator(),d=gaugedCoboundary(t,0,0)[0],dT=d.transpose(),eps=diagonalSigns(cellDegrees(v,e,f));
        int[][] dist=new int[n][n]; for(int[] row:dist) Arrays.fill(row,Integer.MAX_VALUE);
        for(int s0=0;s0<n;s0++) { Deque<Integer> qu=new ArrayDeque<>(); qu.add(s0); dist[s0][s0]=0;
            while(!qu.isEmpty()) { int x=qu.poll(); if(dist[s0][x]>=r) continue; for(int z=0;z<n;z++) if(D.get(x,z).signum()!=0 && dist[s0][z]==Integer.MAX_VALUE) { dist[s0][z]=dist[s0][x]+1; qu.add(z); } } }
        List<int[]> sup=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(dist[i][j]<=r) sup.add(new int[]{i,j});
        List<RationalVector> a=supportedSolutions(D,sup,true),c=supportedSolutions(D,sup,false);
        List<RationalMatrix> words=new ArrayList<>(); List<RationalMatrix> layer=new ArrayList<>(); layer.add(RationalMatrix.identity(n)); words.add(RationalMatrix.identity(n));
        for(int len=1;len<=r;len++) { List<RationalMatrix> next=new ArrayList<>(); for(RationalMatrix w:layer) { next.add(sparseMultiply(d,w)); next.add(sparseMultiply(dT,w)); } words.addAll(next); layer=next; }
        List<RationalVector> wv=new ArrayList<>();
        for(RationalMatrix w:words) for(RationalMatrix x:Arrays.asList(w,sparseMultiply(eps,w))) { Rational[] row=new Rational[sup.size()]; for(int k=0;k<sup.size();k++) row[k]=x.get(sup.get(k)[0],sup.get(k)[1]); wv.add(new RationalVector(row)); }
        int dw=rankOf(wv,null),da=a.size(),dc=c.size();
        int capA=da+dw-rankOf(wv,a),capC=dc+dw-rankOf(wv,c);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(r),Rational.of(n),Rational.of(sup.size()),Rational.of(da),Rational.of(dc),Rational.of(dw)},
            {Rational.of(capA),Rational.of(capC),Rational.of(da-capA),Rational.of(dc-capC),Rational.ZERO,Rational.ZERO}});
    }
    private static int rankOf(List<RationalVector> xs,List<RationalVector> ys) {
        List<Rational[]> rows=new ArrayList<>(); for(List<RationalVector> l:Arrays.asList(xs,ys)) if(l!=null) for(RationalVector x:l) { Rational[] r=new Rational[x.dimension()]; for(int k=0;k<r.length;k++) r[k]=x.get(k); rows.add(r); }
        return rows.isEmpty()?0:new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }
    /** Task129/131/132 (P1): centraliser of the colour algebra su(3)=Stab_{g2}(e_7) on n copies of the ACTUAL O(Q).
     * Rows: [n, dim g2, dim su3, dim End-centraliser, dim compact (so(8n)) centraliser, dim of its derived algebra,
     *        dim of su3-invariant subspace, flag a non-abelian compact algebra commutes with colour AND acts on the colour triplets].
     * Theorem T129.1: for n=1 the compact centraliser is u(1)+so(2) (abelian): O(Q) alone carries no weak doublet of
     * coloured states and the faithful colour-hypercharge group on O is (SU(3)xU(1))/Z3 x U(1); a doublet needs an
     * externally supplied multiplicity n>=2. */
    public static RationalMatrix octonionColourCentraliserCertificate(int copies) {
        if(copies<1 || copies>2) throw MathFailure.invalid("copies 1 or 2");
        List<RationalMatrix> g2=octonionDerivations(),su3=new ArrayList<>();
        // stabiliser of e7 inside g2: D e7 = 0
        Rational[][] eq=new Rational[8][g2.size()]; for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,7);
        for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(8); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); su3.add(s); }
        int N=8*copies; List<RationalMatrix> targets=new ArrayList<>();
        for(RationalMatrix s:su3) { Rational[][] m=new Rational[N][N]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); for(int c=0;c<copies;c++) for(int i=0;i<8;i++) for(int j=0;j<8;j++) m[8*c+i][8*c+j]=s.get(i,j); targets.add(new RationalMatrix(m)); }
        List<RationalMatrix> gl=new ArrayList<>(),so=new ArrayList<>();
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { Rational[][] m=new Rational[N][N]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[i][j]=Rational.ONE; gl.add(new RationalMatrix(m)); }
        for(int i=0;i<N;i++) for(int j=i+1;j<N;j++) { Rational[][] m=new Rational[N][N]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[i][j]=Rational.ONE; m[j][i]=Rational.of(-1); so.add(new RationalMatrix(m)); }
        List<RationalMatrix> cent=linearCentraliser(gl,targets),comp=linearCentraliser(so,targets);
        List<RationalVector> br=new ArrayList<>();
        for(int a=0;a<comp.size();a++) for(int b=a+1;b<comp.size();b++) { RationalMatrix x=comp.get(a).multiply(comp.get(b)).subtract(comp.get(b).multiply(comp.get(a)));
            Rational[] r=new Rational[N*N]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) r[i*N+j]=x.get(i,j); br.add(new RationalVector(r)); }
        int derived=br.isEmpty()?0:rankOf(br,null);
        // su3-invariant vectors of O^n
        Rational[][] inv=new Rational[targets.size()*N][N]; for(int t=0;t<targets.size();t++) for(int i=0;i<N;i++) for(int j=0;j<N;j++) inv[t*N+i][j]=targets.get(t).get(i,j);
        int invDim=new RationalMatrix(inv).nullspace().size();
        // does the derived algebra act nontrivially on the colour (non-invariant) part?
        boolean colourDoublet=false;
        if(derived>0) { List<RationalVector> invV=new RationalMatrix(inv).nullspace(); Rational[][] pm=new Rational[N][invV.size()]; for(int i=0;i<N;i++) for(int k=0;k<invV.size();k++) pm[i][k]=invV.get(k).get(i);
            // colour part = orthogonal complement of invariants; test brackets on it
            List<RationalVector> colour=new ArrayList<>(); if(invV.isEmpty()) { for(int i=0;i<N;i++) colour.add(unitVector(N,i)); } else colour=new RationalMatrix(transposeRows(pm)).nullspace();
            for(int a=0;a<comp.size() && !colourDoublet;a++) for(int b=a+1;b<comp.size() && !colourDoublet;b++) { RationalMatrix x=comp.get(a).multiply(comp.get(b)).subtract(comp.get(b).multiply(comp.get(a)));
                for(RationalVector w:colour) { RationalVector xw=x.multiply(w); for(int i=0;i<N;i++) if(xw.get(i).signum()!=0) { colourDoublet=true; break; } if(colourDoublet) break; } } }
        return new RationalMatrix(new Rational[][]{{Rational.of(copies),Rational.of(g2.size()),Rational.of(su3.size()),Rational.of(cent.size()),Rational.of(comp.size()),Rational.of(derived),Rational.of(invDim),flag(colourDoublet)}});
    }
    private static Rational[][] transposeRows(Rational[][] m) { Rational[][] t=new Rational[m[0].length][m.length]; for(int i=0;i<m.length;i++) for(int j=0;j<m[0].length;j++) t[j][i]=m[i][j]; return t; }

    /** Task137 (P1 spectral/Wilson action, native convention of {@link #gaugedCoboundary}).
     * Theorem T137.1: for every U(1) link field on a native 2D strip, tr D_U^2 = tr D^2 and
     * tr D_U^4 = tr D^4 + 4||d_U^2||_F^2 = tr D^4 + 8 sum_f (1 - Re hol_f).
     * Proof: D_U^2 = (dd*+d*d) + (d^2+d*^2); the two parts lie in orthogonal degree blocks, so
     * tr D_U^4 = 2 tr((d*d)^2) + 4||d^2||^2; every entry of d*d is a single term (two vertices share at most one edge,
     * two edges at most one face), hence tr((d*d)^2) is gauge-blind; in the native convention
     * (d^2 phi)(abc) = (U_ab U_bc - U_ac) phi_c, so ||d^2||^2 = sum_f |hol_f - 1|^2 = 2 sum_f (1-Re hol_f).
     * Rows: 0 [tr D_U^2, tr D^2, tr D_U^4, tr D^4, 4||d_U^2||^2, sum_f(1-Re hol_f)];
     * 1 [flag tr2 equal, flag tr4 law, max nonzeros per face row of d_U^2 (=1 or 0), q, s, flag flat]. */
    public static RationalMatrix cdtGaugedWilsonTraceCertificate(FiniteCausalTriangulation t,int q,int s) {
        RationalMatrix[] d=gaugedCoboundary(t,q,s),d0=gaugedCoboundary(t,0,0);
        RationalMatrix dr=realify(d[0],d[1]),dr0=realify(d0[0],d0[1]);
        RationalMatrix D=dr.add(dr.transpose()),D0=dr0.add(dr0.transpose());
        RationalMatrix D2=sparseMultiply(D,D),D02=sparseMultiply(D0,D0),dd=sparseMultiply(dr,dr);
        Rational half=new Rational(java.math.BigInteger.ONE,java.math.BigInteger.valueOf(2));
        Rational tr2=traceOf(D2).multiply(half),tr20=traceOf(D02).multiply(half);
        Rational tr4=frob(D2).multiply(half),tr40=frob(D02).multiply(half),dd2=frob(dd).multiply(half);
        int n=d[0].rows(),maxNz=0;
        for(int i=0;i<n;i++) { int c=0; for(int j=0;j<n;j++) if(dd.get(i,j).signum()!=0 || dd.get(i,n+j).signum()!=0 || dd.get(n+i,j).signum()!=0) c++; maxNz=Math.max(maxNz,c); }
        Rational plaq=dd2.multiply(half);   // sum_f |hol_f-1|^2/2 = sum_f (1-Re hol_f) when each face row has one entry
        Rational four=Rational.of(4),eight=Rational.of(8);
        return new RationalMatrix(new Rational[][]{
            {tr2,tr20,tr4,tr40,dd2.multiply(four),plaq},
            {flag(tr2.equals(tr20)),flag(tr4.equals(tr40.add(dd2.multiply(four))) && tr4.equals(tr40.add(plaq.multiply(eight)))),Rational.of(maxNz),Rational.of(q),Rational.of(s),flag(dd.isZero())}});
    }
    private static Rational traceOf(RationalMatrix a) { Rational r=Rational.ZERO; for(int i=0;i<a.rows();i++) r=r.add(a.get(i,i)); return r; }
    private static Rational frob(RationalMatrix a) { Rational r=Rational.ZERO; for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) { Rational x=a.get(i,j); if(x.signum()!=0) r=r.add(x.multiply(x)); } return r; }

    // ===================== Session 17 (Tasks161-196): general-d foliated law, simplicial Wilson identity, doubled grading trace, octonion modules =====================
    private static long binomS17(int n,int k) { if(k<0||k>n) return 0; long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }
    /** Task166/167 (P1, generic in d): typed face classes of a foliated d-dimensional CDT are spatial s_k (k vertices, 1<=k<=d)
     * and mixed (i,j) (i vertices on the lower and j on the upper slice, i,j>=1, i+j<=d+1). The move set is GENERATED, not tabulated:
     * (a) cone extensions of the (a,d+1-a) Pachner moves of the (d-1)-dimensional slice by one apex above and one below
     *     (giving the (2a,2(d+1-a)) moves: (2,4),(2,6)/(4,4),(2,8)/(4,6),...);
     * (b) timelike Pachner moves (a,d+2-a) inside one sandwich with both A and B meeting both slices
     *     (so that no spatial face is created or destroyed): 2D flip, 3D (2,3), 4D (2,4),(3,3),...
     * Interior faces before a move are alpha+B (alpha a proper subset of A), after it A+beta (beta a proper subset of B).
     * A typed fibre multiplicity vector m is move-invariant iff sum_t (-1)^{dim t} m_t Delta_t = 0 for all moves.
     * For the periodic product (staircase) configuration of a closed slice K the index per slice is the linear functional
     * Ind/T = sum_k c_k(m) f_k(K), with mixed counts N_(i,j) = f_{i+j}(K)+f_{i+j-1}(K).
     * Rows: 0 [d, #types, #moves, rank of move matrix, typed-invariant dim, floor(d^2/4)];
     * 1 [flag rank=floor(d^2/4), flag every invariant product functional annihilates all slice Pachner f-deltas,
     *    flag (d even implies every invariant functional vanishes on dDelta^d, i.e. Ind=0 for closed periodic slices), chi(S^{d-1}),
     *    number of invariant basis vectors with nonzero index on S^{d-1} x S^1, max |Ind/T| on dDelta^d over the basis]. */
    public static RationalMatrix cdtFoliatedMoveLawGeneral(int d) {
        if(d<2 || d>8) throw MathFailure.invalid("2<=d<=8 supported");
        List<int[]> types=new ArrayList<>(); Map<String,Integer> ix=new HashMap<>();
        for(int k=1;k<=d;k++) { ix.put("s"+k,types.size()); types.add(new int[]{k,0}); }
        for(int i=1;i<=d;i++) for(int j=1;i+j<=d+1;j++) { ix.put("m"+i+","+j,types.size()); types.add(new int[]{i,j}); }
        int nt=types.size(); List<long[]> moves=new ArrayList<>();
        // (a) cone-extended slice moves
        for(int a=1;a<=d;a++) { int b=d+1-a; long[] dl=new long[nt];
            for(int pass=0;pass<2;pass++) { int X=pass==0?a:b,Y=pass==0?b:a; long sg=pass==0?-1:1;
                for(int p=0;p<X;p++) { long c=binomS17(X,p); int k=p+Y;
                    dl[ix.get("s"+k)]+=sg*c; dl[ix.get("m"+k+",1")]+=sg*c; dl[ix.get("m1,"+k)]+=sg*c; } }
            moves.add(dl); }
        // (b) timelike Pachner moves inside a sandwich
        int nv=d+2;
        for(int a=2;a<=nv-2;a++) { int b=nv-a;
            for(int alo=1;alo<a;alo++) for(int blo=1;blo<b;blo++) { int ahi=a-alo,bhi=b-blo; long[] dl=new long[nt];
                for(int p=0;p<=alo;p++) for(int q=0;q<=ahi;q++) { if(p==alo && q==ahi) continue; dl[typeIndex(ix,p+blo,q+bhi)]-=binomS17(alo,p)*binomS17(ahi,q); }
                for(int p=0;p<=blo;p++) for(int q=0;q<=bhi;q++) { if(p==blo && q==bhi) continue; dl[typeIndex(ix,alo+p,ahi+q)]+=binomS17(blo,p)*binomS17(bhi,q); }
                moves.add(dl); } }
        Rational[][] eq=new Rational[moves.size()][nt];
        for(int r=0;r<moves.size();r++) for(int t=0;t<nt;t++) { int dim=types.get(t)[0]+types.get(t)[1]-1; eq[r][t]=Rational.of((dim%2==0?1:-1)*moves.get(r)[t]); }
        RationalMatrix em=new RationalMatrix(eq); int rank=em.rank(); List<RationalVector> inv=em.nullspace();
        boolean annihilate=true,evenZero=true; int nonzero=0; Rational maxAbs=Rational.ZERO; int chiS=(d-1)%2==0?2:0;
        for(RationalVector v:inv) {
            Rational[] c=new Rational[d+2]; Arrays.fill(c,Rational.ZERO);
            for(int t=0;t<nt;t++) { int[] ty=types.get(t); int dim=ty[0]+ty[1]-1; Rational w=v.get(t).multiply(Rational.of(dim%2==0?1:-1));
                if(ty[1]==0) c[ty[0]]=c[ty[0]].add(w); else { int k=ty[0]+ty[1]; c[k]=c[k].add(w); c[k-1]=c[k-1].add(w); } }
            // slice Pachner (a,d+1-a) f-deltas on closed (d-1)-manifolds
            for(int a=1;a<=d;a++) { int b=d+1-a; Rational s=Rational.ZERO;
                for(int p=0;p<a;p++) s=s.subtract(c[p+b].multiply(Rational.of(binomS17(a,p))));
                for(int p=0;p<b;p++) s=s.add(c[a+p].multiply(Rational.of(binomS17(b,p))));
                annihilate&=s.signum()==0; }
            Rational val=Rational.ZERO; for(int k=1;k<=d;k++) val=val.add(c[k].multiply(Rational.of(binomS17(d+1,k))));
            if(val.signum()!=0) nonzero++; Rational ab=val.signum()<0?val.negate():val; if(ab.compareTo(maxAbs)>0) maxAbs=ab;
            if(d%2==0 && val.signum()!=0) evenZero=false;
        }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(d),Rational.of(nt),Rational.of(moves.size()),Rational.of(rank),Rational.of(inv.size()),Rational.of((long)d*d/4)},
            {flag(rank==d*d/4),flag(annihilate),flag(evenZero),Rational.of(chiS),Rational.of(nonzero),maxAbs}});
    }
    private static int typeIndex(Map<String,Integer> ix,int lo,int hi) {
        if(hi==0) return ix.get("s"+lo); if(lo==0) return ix.get("s"+hi); return ix.get("m"+lo+","+hi);
    }
    /** Task170 (P1/P4, independent of the 2D strip): the fourth-moment Wilson identity on the closed d-sphere dDelta^{d+1}
     * for a U(1) link field with exact rational unit phases (Pythagorean (a^2-b^2+2abi)/(a^2+b^2), deterministic in the seed),
     * native lowest-vertex convention (d_U phi)(tau)=sum_i (-1)^i U_{min tau, min(tau-v_i)} phi(tau-v_i).
     * Theorem T170.1: tr D_U^4 = tr D^4 + 4||d_U^2||^2 = tr D^4 + 8 sum_f mu_f (1 - Re hol_f), hol_{xyz}=U_xy U_yz conj(U_xz),
     * with the ORDER-DEPENDENT multiplicity mu_f = #{sigma : min sigma = max f, sigma u f a simplex} (mu_f = 1 for every face iff d=2).
     * Rows: 0 [d, #cells, tr D_U^4, tr D^4, 4||d_U^2||^2, sum_f mu_f (1-Re hol_f)]; 1 [flag law 1, flag law 2, min mu, max mu, flag tr D_U^2 = tr D^2, seed]. */
    public static RationalMatrix simplicialWilsonTraceCertificate(int d,int seed) {
        if(d<2 || d>4) throw MathFailure.invalid("2<=d<=4 supported");
        int nvert=d+2; List<int[]> cells=new ArrayList<>(); Map<String,Integer> cix=new HashMap<>();
        for(int k=1;k<=nvert-1;k++) for(int mask=1;mask<(1<<nvert);mask++) if(Integer.bitCount(mask)==k) {
            int[] c=new int[k]; int p=0; for(int v=0;v<nvert;v++) if((mask>>v&1)==1) c[p++]=v; cix.put(Arrays.toString(c),cells.size()); cells.add(c); }
        int n=cells.size(); Map<String,Rational[]> link=new HashMap<>(); int e=0;
        for(int[] c:cells) if(c.length==2) { long a=1+Math.floorMod(seed*7L+e*3L,5),b=1+Math.floorMod(seed*11L+e*5L,4); e++;
            Rational den=Rational.of(a*a+b*b); link.put(c[0]+","+c[1],new Rational[]{Rational.of(a*a-b*b).divide(den),Rational.of(2*a*b).divide(den)}); }
        Rational[][] dr=new Rational[2*n][2*n],d0=new Rational[2*n][2*n]; for(Rational[] r:dr) Arrays.fill(r,Rational.ZERO); for(Rational[] r:d0) Arrays.fill(r,Rational.ZERO);
        for(int[] tau:cells) if(tau.length>=2) { int r=cix.get(Arrays.toString(tau));
            for(int i=0;i<tau.length;i++) { int[] s=new int[tau.length-1]; for(int j=0,p=0;j<tau.length;j++) if(j!=i) s[p++]=tau[j];
                int c=cix.get(Arrays.toString(s)); Rational sg=Rational.of(i%2==0?1:-1);
                Rational[] u=tau[0]==s[0]?new Rational[]{Rational.ONE,Rational.ZERO}:link.get(tau[0]+","+s[0]);
                dr[r][c]=dr[r][c].add(sg.multiply(u[0])); dr[r][n+c]=dr[r][n+c].subtract(sg.multiply(u[1]));
                dr[n+r][c]=dr[n+r][c].add(sg.multiply(u[1])); dr[n+r][n+c]=dr[n+r][n+c].add(sg.multiply(u[0]));
                d0[r][c]=d0[r][c].add(sg); d0[n+r][n+c]=d0[n+r][n+c].add(sg); } }
        RationalMatrix du=new RationalMatrix(dr),dz=new RationalMatrix(d0),D=du.add(du.transpose()),Dz=dz.add(dz.transpose());
        RationalMatrix D2=sparseMultiply(D,D),Dz2=sparseMultiply(Dz,Dz),dd=sparseMultiply(du,du); Rational half=Rational.of(1,2);
        Rational tr4=frob(D2).multiply(half),tr40=frob(Dz2).multiply(half),dd2=frob(dd).multiply(half),tr2=traceOf(D2).multiply(half),tr20=traceOf(Dz2).multiply(half);
        Rational plaq=Rational.ZERO; int muMin=Integer.MAX_VALUE,muMax=0;
        for(int[] f:cells) if(f.length==3) { int z=f[2],mu=0;
            for(int[] s:cells) if(s[0]==z) { TreeSet<Integer> u=new TreeSet<>(); for(int x:s) u.add(x); for(int x:f) u.add(x); if(u.size()<=nvert-1) mu++; }
            Rational[] a=link.get(f[0]+","+f[1]),b=link.get(f[1]+","+f[2]),c=link.get(f[0]+","+f[2]);
            Rational ar=a[0].multiply(b[0]).subtract(a[1].multiply(b[1])),ai=a[0].multiply(b[1]).add(a[1].multiply(b[0]));
            Rational re=ar.multiply(c[0]).add(ai.multiply(c[1]));
            plaq=plaq.add(Rational.of(mu).multiply(Rational.ONE.subtract(re))); muMin=Math.min(muMin,mu); muMax=Math.max(muMax,mu); }
        boolean l1=tr4.equals(tr40.add(dd2.multiply(Rational.of(4)))),l2=tr4.equals(tr40.add(plaq.multiply(Rational.of(8))));
        return new RationalMatrix(new Rational[][]{{Rational.of(d),Rational.of(n),tr4,tr40,dd2.multiply(Rational.of(4)),plaq},
            {flag(l1),flag(l2),Rational.of(muMin),Rational.of(muMax),flag(tr2.equals(tr20)),Rational.of(seed)}});
    }
    /** Task164/165 (P1): finite-dimensional trace theorem on the native strip. For self-adjoint D and an involution G with {G,D}=0,
     * the nonzero spectrum pairs (lambda <-> -lambda, swapped by G), hence Ind(D,G) := tr(G|ker D) = tr G, independent of D, of the
     * gauge field and of every coefficient system. Checked for four gradings: eps on D (Ind = chi), Gamma_* on D2=D+Dtilde (0),
     * eps+eps on D2 and eps+(-eps) on D2. Rows k=0..3: [Ind via exact kernel projection, tr G, flag equal, flag G^2=1, flag {G,D}=0,
     * flag a unitary K commutes with the operator and anticommutes with G (forces 0)]; row 4: [v,e,f,chi,dim ker D,dim ker D2]. */
    public static RationalMatrix cdtDoubledGradingTraceCertificate(FiniteCausalTriangulation t) {
        List<RationalMatrix> bs=new CDTGeometryInvariants(t).getIncidenceMatrices();
        int v=bs.get(0).rows(),e=bs.get(0).columns(),f=bs.get(1).columns(),n=v+e+f; int[] deg=cellDegrees(v,e,f);
        RationalMatrix D=new CDTSpectralOperator(bs).getDiracOperator(),d=gaugedCoboundary(t,0,0)[0],eps=diagonalSigns(deg);
        RationalMatrix dt=eps.multiply(d.transpose()),Dt=dt.add(dt.transpose()),Z=zero(n),I=RationalMatrix.identity(n);
        Rational[][] hm=new Rational[n][n]; for(Rational[] r:hm) Arrays.fill(r,Rational.ZERO); for(int i=0;i<n;i++) hm[i][i]=Rational.of(deg[i]==0?1:-1);
        RationalMatrix H=new RationalMatrix(hm),D2=block(D,Z,Z,Dt),K=block(I,Z,Z,I.scale(Rational.of(-1)));
        RationalMatrix[] ops={D,D2,D2,D2}; RationalMatrix[] gs={eps,block(Z,H,H,Z),block(eps,Z,Z,eps),block(eps,Z,Z,eps.scale(Rational.of(-1)))};
        Rational[][] out=new Rational[5][6];
        for(int k=0;k<4;k++) { RationalMatrix op=ops[k],g=gs[k]; int N=op.rows();
            List<RationalVector> ker=op.nullspace(); Rational ind=Rational.ZERO;
            if(!ker.isEmpty()) { Rational[][] bm=new Rational[N][ker.size()]; for(int i=0;i<N;i++) for(int j=0;j<ker.size();j++) bm[i][j]=ker.get(j).get(i);
                RationalMatrix B=new RationalMatrix(bm),Bt=B.transpose(); ind=Bt.multiply(B).inverse().multiply(Bt).multiply(g).multiply(B).trace(); }
            boolean kSym=k>=1 && K.multiply(op).equals(op.multiply(K)) && K.multiply(g).add(g.multiply(K)).isZero();
            out[k]=new Rational[]{ind,g.trace(),flag(ind.equals(g.trace())),flag(g.multiply(g).equals(RationalMatrix.identity(N))),flag(g.multiply(op).add(op.multiply(g)).isZero()),flag(kSym)}; }
        out[4]=new Rational[]{Rational.of(v),Rational.of(e),Rational.of(f),Rational.of(v-e+f),Rational.of(D.nullspace().size()),Rational.of(D2.nullspace().size())};
        return new RationalMatrix(out);
    }
    /** Task173/174 (P1, DA/O only): colour su(3)=Stab_{g2}(e7) acting on canonical octonionic modules WITHOUT supplied multiplicity:
     * module 0 = O itself (8), module 1 = so(8) minus g2 (the trace-orthogonal complement of the derivation algebra in Lambda^2 O,
     * 14-dimensional, = 7+7 under G2), acted on by commutators. Rows: [module, dim, dim su3-invariants, dim End_su3, dim compact
     * (trace-form skew) commutant, dim of its derived algebra, flag the derived algebra kills the invariants, flag it acts on the coloured part].
     * Theorem T173.1: module 1 has End_su3 = M2(R)+M2(C) and compact commutant so(2)+u(2); its derived algebra is a CANONICAL su(2)
     * acting as a doublet on the coloured part (two colour triplets) and trivially on the two colour singlets (no lepton doublet). */
    public static RationalMatrix octonionColourCommutantModuleCertificate(int module) {
        if(module<0 || module>1) throw MathFailure.invalid("module 0 (O) or 1 (so(8)/g2)");
        List<RationalMatrix> g2=octonionDerivations(),su3=new ArrayList<>();
        Rational[][] eq=new Rational[8][g2.size()]; for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,7);
        for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(8); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); su3.add(s); }
        List<RationalMatrix> acts=new ArrayList<>(); RationalMatrix gram;
        if(module==0) { acts.addAll(su3); gram=RationalMatrix.identity(8); }
        else {
            List<RationalMatrix> so8=new ArrayList<>();
            for(int i=0;i<8;i++) for(int j=i+1;j<8;j++) { Rational[][] m=new Rational[8][8]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[i][j]=Rational.ONE; m[j][i]=Rational.of(-1); so8.add(new RationalMatrix(m)); }
            Rational[][] oe=new Rational[g2.size()][so8.size()]; for(int a=0;a<g2.size();a++) for(int b=0;b<so8.size();b++) oe[a][b]=frob2(g2.get(a),so8.get(b));
            List<RationalMatrix> comp=new ArrayList<>();
            for(RationalVector x:new RationalMatrix(oe).nullspace()) { RationalMatrix s=zero(8); for(int b=0;b<so8.size();b++) if(x.get(b).signum()!=0) s=s.add(so8.get(b).scale(x.get(b))); comp.add(s); }
            int m=comp.size(); Rational[][] gm=new Rational[m][m]; for(int a=0;a<m;a++) for(int b=0;b<m;b++) gm[a][b]=frob2(comp.get(a),comp.get(b)); gram=new RationalMatrix(gm);
            RationalMatrix gi=gram.inverse();
            for(RationalMatrix g:su3) { Rational[][] am=new Rational[m][m];
                for(int b=0;b<m;b++) { RationalMatrix br=g.multiply(comp.get(b)).subtract(comp.get(b).multiply(g)); Rational[] pr=new Rational[m];
                    for(int a=0;a<m;a++) pr[a]=frob2(comp.get(a),br);
                    RationalVector c=gi.multiply(new RationalVector(pr)); for(int a=0;a<m;a++) am[a][b]=c.get(a); }
                acts.add(new RationalMatrix(am)); }
        }
        int N=acts.get(0).rows(); List<RationalMatrix> gl=new ArrayList<>();
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { Rational[][] m=new Rational[N][N]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[i][j]=Rational.ONE; gl.add(new RationalMatrix(m)); }
        List<RationalMatrix> cent=linearCentraliser(gl,acts);
        // compact part: X^T G + G X = 0 inside the centraliser
        Rational[][] ce=new Rational[N*N][cent.size()];
        for(int c=0;c<cent.size();c++) { RationalMatrix y=cent.get(c).transpose().multiply(gram).add(gram.multiply(cent.get(c))); for(int i=0;i<N;i++) for(int j=0;j<N;j++) ce[i*N+j][c]=y.get(i,j); }
        List<RationalMatrix> comp=new ArrayList<>();
        for(RationalVector x:new RationalMatrix(ce).nullspace()) { RationalMatrix s=zero(N); for(int c=0;c<cent.size();c++) if(x.get(c).signum()!=0) s=s.add(cent.get(c).scale(x.get(c))); comp.add(s); }
        List<RationalVector> br=new ArrayList<>(); List<RationalMatrix> brm=new ArrayList<>();
        for(int a=0;a<comp.size();a++) for(int b=a+1;b<comp.size();b++) { RationalMatrix x=comp.get(a).multiply(comp.get(b)).subtract(comp.get(b).multiply(comp.get(a)));
            Rational[] r=new Rational[N*N]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) r[i*N+j]=x.get(i,j); br.add(new RationalVector(r)); brm.add(x); }
        int derived=br.isEmpty()?0:rankOf(br,null);
        Rational[][] ie=new Rational[acts.size()*N][N]; for(int a=0;a<acts.size();a++) for(int i=0;i<N;i++) for(int j=0;j<N;j++) ie[a*N+i][j]=acts.get(a).get(i,j);
        List<RationalVector> invs=new RationalMatrix(ie).nullspace();
        boolean killsInv=true,actsColour=false;
        for(RationalMatrix x:brm) { for(RationalVector w:invs) { RationalVector xw=x.multiply(w); for(int i=0;i<xw.dimension();i++) killsInv&=xw.get(i).signum()==0; } if(!x.isZero()) actsColour=true; }
        return new RationalMatrix(new Rational[][]{{Rational.of(module),Rational.of(N),Rational.of(invs.size()),Rational.of(cent.size()),Rational.of(comp.size()),Rational.of(derived),flag(killsInv),flag(actsColour && derived>0)}});
    }
    private static Rational frob2(RationalMatrix a,RationalMatrix b) { Rational r=Rational.ZERO; for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) { Rational x=a.get(i,j),y=b.get(i,j); if(x.signum()!=0 && y.signum()!=0) r=r.add(x.multiply(y)); } return r; }
    /** Task180/173 (P1): trace law of octonionic left multiplications on the actual O(Q) product (any alternative convention):
     * tr(L_a L_b) = 8 Re(ab) and tr(L_a L_b L_c) = 8 [Re((ab)c) - Re((a'b')c')], a',b',c' the imaginary parts.
     * The correction -8 Re((a'b')c') = 8 phi(a',b',c') is the G2 3-form: matrix holonomies of octonionic transports are NOT
     * the octonionic plaquette products, so the Wilson identity transfers to an octonion carrier only as an SO(8) matrix statement.
     * Input [a0..a7,b0..b7,c0..c7]. Row: [tr L_aL_b, 8Re(ab), tr L_aL_bL_c, 8Re((ab)c), 8Re((a'b')c'), flag law2, flag law3]. */
    public static RationalMatrix octonionLeftMultiplicationTraceLaw(RationalVector abc) {
        if(abc.dimension()!=24) throw MathFailure.invalid("Supply 24 coordinates [a,b,c]");
        RationalOctonion[] o=new RationalOctonion[6];
        for(int k=0;k<3;k++) { Rational[] x=new Rational[8],y=new Rational[8]; for(int i=0;i<8;i++) { x[i]=abc.get(8*k+i); y[i]=i==0?Rational.ZERO:x[i]; } o[k]=new RationalOctonion(x); o[3+k]=new RationalOctonion(y); }
        RationalMatrix[] L=new RationalMatrix[3];
        for(int k=0;k<3;k++) { Rational[][] m=new Rational[8][8];
            for(int j=0;j<8;j++) { Rational[] u=new Rational[8]; Arrays.fill(u,Rational.ZERO); u[j]=Rational.ONE; RationalOctonion p=o[k].multiply(new RationalOctonion(u)); for(int i=0;i<8;i++) m[i][j]=p.coordinate(i); }
            L[k]=new RationalMatrix(m); }
        Rational eight=Rational.of(8);
        Rational t2=L[0].multiply(L[1]).trace(),r2=o[0].multiply(o[1]).realPart().multiply(eight);
        Rational t3=L[0].multiply(L[1]).multiply(L[2]).trace(),r3=o[0].multiply(o[1]).multiply(o[2]).realPart().multiply(eight),ph=o[3].multiply(o[4]).multiply(o[5]).realPart().multiply(eight);
        return new RationalMatrix(new Rational[][]{{t2,r2,t3,r3,ph,flag(t2.equals(r2)),flag(t3.equals(r3.subtract(ph)))}});
    }

    // ===================== Session 18 (Tasks197-241): Wilson-Dirac overlap index, ordering-averaged Wilson weights, foliated rank theorem, octonion su(2) =====================
    // Gaussian rationals are represented as Rational[]{re,im}.
    private static Rational[] gq(Rational re,Rational im) { return new Rational[]{re,im}; }
    private static Rational[] gmul(Rational[] a,Rational[] b) { return gq(a[0].multiply(b[0]).subtract(a[1].multiply(b[1])),a[0].multiply(b[1]).add(a[1].multiply(b[0]))); }
    private static Rational[] gadd(Rational[] a,Rational[] b) { return gq(a[0].add(b[0]),a[1].add(b[1])); }
    private static Rational[] gconj(Rational[] a) { return gq(a[0],a[1].negate()); }
    private static Rational[][][] gmatMul(Rational[][][] a,Rational[][][] b) { int n=a.length; Rational[][][] c=new Rational[n][n][];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] s=gq(Rational.ZERO,Rational.ZERO); for(int k=0;k<n;k++) s=gadd(s,gmul(a[i][k],b[k][j])); c[i][j]=s; } return c; }
    private static Rational[][][] gmatAdj(Rational[][][] a) { int n=a.length; Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=gconj(a[j][i]); return c; }
    private static Rational[][][] gmatId(int n) { Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=gq(i==j?Rational.ONE:Rational.ZERO,Rational.ZERO); return c; }
    /** Exact unit Gaussian rational (1-t^2+2it)/(1+t^2) (inverse stereographic projection). */
    private static Rational[] unitPoint(Rational t) { Rational den=Rational.ONE.add(t.multiply(t)); return gq(Rational.ONE.subtract(t.multiply(t)).divide(den),t.multiply(Rational.of(2)).divide(den)); }
    /** Exact rational point of U(1) approximating exp(i theta) (|theta|<=2pi/3 directly, otherwise through -exp(i(theta-+pi))). */
    private static Rational[] rationalPhase(double theta,int den) {
        double th=Math.IEEEremainder(theta,2*Math.PI);
        if(Math.abs(th)<=2*Math.PI/3) return unitPoint(Rational.of(Math.round(Math.tan(th/2)*den),den));
        Rational[] p=unitPoint(Rational.of(Math.round(Math.tan((th-Math.signum(th)*Math.PI)/2)*den),den)); return gq(p[0].negate(),p[1].negate());
    }
    /** Exact rational SU(2) element from t in Q^3 (inverse stereographic projection onto S^3). */
    private static Rational[][][] rationalSu2(Rational t1,Rational t2,Rational t3) {
        Rational n=t1.multiply(t1).add(t2.multiply(t2)).add(t3.multiply(t3)),den=Rational.ONE.add(n),two=Rational.of(2);
        Rational a=Rational.ONE.subtract(n).divide(den),b=t1.multiply(two).divide(den),c=t2.multiply(two).divide(den),d=t3.multiply(two).divide(den);
        return new Rational[][][]{{gq(a,b),gq(c,d)},{gq(c.negate(),d),gq(a,b.negate())}};
    }
    /** Hermitian Wilson-Dirac kernel H=gamma5(D_W-m) on the L x L periodic square torus (the cubical closed oriented carrier,
     * equivalently a triangulated torus with its coordinate frame), r=1, gamma1=sigma1, gamma2=sigma2, gamma5=sigma3=-i gamma1 gamma2.
     * Link field U[mu][x*L+y] is an N x N Gaussian-rational unitary. Returned as [Re, Im] (n=2 N L^2). */
    private static RationalMatrix[] wilsonDiracKernel(int L,int N,Rational[][][][][] U,Rational m) {
        int n=2*N*L*L; Rational[][] re=new Rational[n][n],im=new Rational[n][n]; for(Rational[] r:re) Arrays.fill(r,Rational.ZERO); for(Rational[] r:im) Arrays.fill(r,Rational.ZERO);
        Rational half=Rational.of(1,2);
        Rational[][][][] gam=new Rational[2][][][];
        gam[0]=new Rational[][][]{{gq(Rational.ZERO,Rational.ZERO),gq(Rational.ONE,Rational.ZERO)},{gq(Rational.ONE,Rational.ZERO),gq(Rational.ZERO,Rational.ZERO)}};
        gam[1]=new Rational[][][]{{gq(Rational.ZERO,Rational.ZERO),gq(Rational.ZERO,Rational.of(-1))},{gq(Rational.ZERO,Rational.ONE),gq(Rational.ZERO,Rational.ZERO)}};
        int[] g5={1,-1};
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y;
            for(int a=0;a<2;a++) for(int c=0;c<N;c++) { int i=(s*2+a)*N+c; re[i][i]=re[i][i].add(Rational.of(2).subtract(m).multiply(Rational.of(g5[a]))); }
            for(int mu=0;mu<2;mu++) { int t=mu==0?((x+1)%L)*L+y:x*L+(y+1)%L; Rational[][][] u=U[mu][s],ud=gmatAdj(u);
                for(int a=0;a<2;a++) for(int b=0;b<2;b++) {
                    Rational[] minus=gadd(gam[mu][a][b],gq(a==b?Rational.of(-1):Rational.ZERO,Rational.ZERO)),plus=gadd(gam[mu][a][b],gq(a==b?Rational.ONE:Rational.ZERO,Rational.ZERO));
                    Rational[] fwd=gq(minus[0].multiply(half).multiply(Rational.of(g5[a])),minus[1].multiply(half).multiply(Rational.of(g5[a])));
                    Rational[] bwd=gq(plus[0].multiply(half).multiply(Rational.of(-g5[a])),plus[1].multiply(half).multiply(Rational.of(-g5[a])));
                    for(int c=0;c<N;c++) for(int e=0;e<N;e++) {
                        Rational[] f=gmul(fwd,u[c][e]); int i=(s*2+a)*N+c,j=(t*2+b)*N+e; re[i][j]=re[i][j].add(f[0]); im[i][j]=im[i][j].add(f[1]);
                        Rational[] w=gmul(bwd,ud[c][e]); int i2=(t*2+a)*N+c,j2=(s*2+b)*N+e; re[i2][j2]=re[i2][j2].add(w[0]); im[i2][j2]=im[i2][j2].add(w[1]); } } } }
        return new RationalMatrix[]{new RationalMatrix(re),new RationalMatrix(im)};
    }
    /** Exact overlap index -sig(H)/2 from the Sylvester inertia of the realified Hermitian kernel: returns {index, n_0(H)}. */
    private static int[] hermitianOverlapIndex(RationalMatrix[] h) {
        int[] in=exactHermitianInertia(h[0],h[1]); return new int[]{-(in[0]-in[1])/2,in[2]};
    }
    /** Exact Sylvester inertia [n_+, n_-, n_0] of a Gaussian-rational Hermitian matrix A+iB by Hermitian congruence
     * (diagonal pivots; a zero diagonal is repaired by row_i += conj(h_ji) row_j, column likewise, giving the pivot 2|h_ij|^2 > 0). */
    public static int[] exactHermitianInertia(RationalMatrix re,RationalMatrix im) {
        int n=re.rows(); Rational[][] a=new Rational[n][n],b=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { a[i][j]=re.get(i,j); b[i][j]=im.get(i,j); }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!a[i][j].equals(a[j][i]) || !b[i][j].equals(b[j][i].negate())) throw MathFailure.invalid("Hermitian matrix required");
        boolean[] done=new boolean[n]; int pos=0,neg=0;
        while(true) {
            int p=-1; for(int i=0;i<n && p<0;i++) if(!done[i] && a[i][i].signum()!=0) p=i;
            if(p<0) {
                int pi=-1,pj=-1;
                for(int i=0;i<n && pi<0;i++) if(!done[i]) for(int j=0;j<n;j++) if(j!=i && !done[j] && (a[i][j].signum()!=0 || b[i][j].signum()!=0)) { pi=i; pj=j; break; }
                if(pi<0) break;
                // c = conj(h_{pj,pi}) = h_{pi,pj}; row_pi += c row_pj ; col_pi += conj(c) col_pj
                Rational cr=a[pi][pj],ci=b[pi][pj];
                for(int k=0;k<n;k++) { Rational xr=cr.multiply(a[pj][k]).subtract(ci.multiply(b[pj][k])),xi=cr.multiply(b[pj][k]).add(ci.multiply(a[pj][k])); a[pi][k]=a[pi][k].add(xr); b[pi][k]=b[pi][k].add(xi); }
                for(int k=0;k<n;k++) { Rational xr=a[k][pj].multiply(cr).add(b[k][pj].multiply(ci)),xi=b[k][pj].multiply(cr).subtract(a[k][pj].multiply(ci)); a[k][pi]=a[k][pi].add(xr); b[k][pi]=b[k][pi].add(xi); }
                p=pi;
            }
            Rational piv=a[p][p]; if(piv.signum()>0) pos++; else neg++; done[p]=true;
            Rational[] colR=new Rational[n],colI=new Rational[n]; for(int i=0;i<n;i++) { colR[i]=a[i][p]; colI[i]=b[i][p]; }
            for(int i=0;i<n;i++) if(!done[i] && (colR[i].signum()!=0 || colI[i].signum()!=0)) { Rational fr=colR[i].divide(piv),fi=colI[i].divide(piv);
                // h_ik -= (h_ip/piv) h_pk, with h_pk = conj(h_kp)
                for(int k=0;k<n;k++) if(!done[k] && (colR[k].signum()!=0 || colI[k].signum()!=0)) {
                    Rational hr=colR[k],hi=colI[k].negate();
                    a[i][k]=a[i][k].subtract(fr.multiply(hr).subtract(fi.multiply(hi))); b[i][k]=b[i][k].subtract(fr.multiply(hi).add(fi.multiply(hr))); } }
        }
        return new int[]{pos,neg,n-pos-neg};
    }
    private static double topologicalCharge(int L,Rational[][][][][] U) {
        double q=0;
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y,sx=((x+1)%L)*L+y,sy=x*L+(y+1)%L;
            Rational[][][] p=gmatMul(gmatMul(U[0][s],U[1][sx]),gmatMul(gmatAdj(U[0][sy]),gmatAdj(U[1][s])));
            Rational[] det=p.length==1?p[0][0]:gadd(gmul(p[0][0],p[1][1]),gmul(gq(Rational.of(-1),Rational.ZERO),gmul(p[0][1],p[1][0])));
            q+=Math.atan2(det[1].numerator().doubleValue()/det[1].denominator().doubleValue(),det[0].numerator().doubleValue()/det[0].denominator().doubleValue()); }
        return q/(2*Math.PI);
    }
    /** Task198-202/212 (P1, P5 in 2D): EXACT finite Ginsparg-Wilson/overlap index with an ORIENTATION-ODD grading.
     * Carrier: L x L periodic square torus (closed, oriented; the cubical carrier, equivalently a triangulated torus with coordinate frame).
     * Spinor fibre C^2 with gamma5 = -i gamma1 gamma2 (the Clifford volume form: orientation-odd and NOT real). Overlap D_ov=1+gamma5 sign(H),
     * H=gamma5(D_W-m), GW relation gamma5 D_ov + D_ov gamma5 = D_ov gamma5 D_ov, Ind(D_ov) = -sig(H)/2 = -(1/2) tr Gamma_hat, Gamma_hat=gamma5(1-D_ov).
     * The sign function is never formed: the index is the exact Sylvester inertia of the Gaussian-rational kernel, so no irrational step occurs.
     * Gauge field: exact rational unitary links approximating the constant-curvature U(1) field of charge Q (stereographic rational points,
     * denominator 16); mode 0 = U(1) with charge-q representation u^q; mode 1 = U(2) links diag(u,1) followed by a rational SU(2) gauge rotation.
     * Rows: 0 [L, N, Q target, Q measured (sum of plaquette arguments / 2 pi, rounded), q, seed];
     * 1 [Ind(U), n_0(H(U)), Ind(U^g) (random rational gauge transform), Ind(conj U), Ind(reflected U), Q(reflected U)];
     * 2 [flag Ind = -Q_measured with Q_measured = q Q (mode 0) or Q (mode 1) and H invertible, flag H Hermitian, flag H(U^g) = Omega H(U) Omega^* EXACTLY, flag C-odd Ind(conj U)=-Ind(U), flag orientation-odd, Ind at m=3 (doubler window)]. */
    public static RationalMatrix cdtWilsonOverlapIndexCertificate(int L,int Q,int q,int mode,int seed) {
        if(L<2 || L>6 || q<1 || q>3 || mode<0 || mode>1) throw MathFailure.invalid("2<=L<=6, 1<=q<=3, mode 0 (U(1)) or 1 (U(2))");
        int N=mode==0?1:2,V=L*L; Rational[][][][][] U=new Rational[2][V][][][];
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y;
            Rational[] ux=rationalPhase(x==L-1?-2*Math.PI*Q*y/L:0,16),uy=rationalPhase(2*Math.PI*Q*x/(double)(L*L),16);
            Rational[] px=gq(Rational.ONE,Rational.ZERO),py=gq(Rational.ONE,Rational.ZERO); for(int k=0;k<(mode==0?q:1);k++) { px=gmul(px,ux); py=gmul(py,uy); }
            for(int mu=0;mu<2;mu++) { Rational[][][] u=gmatId(N); u[0][0]=mu==0?px:py; U[mu][s]=u; } }
        Random rng=new Random(seed); Rational[][][][] g=new Rational[V][][][];
        for(int s=0;s<V;s++) g[s]=N==1?new Rational[][][]{{unitPoint(Rational.of(rng.nextInt(9)-4,1+rng.nextInt(3)))}}
            :rationalSu2(Rational.of(rng.nextInt(5)-2,1+rng.nextInt(2)),Rational.of(rng.nextInt(5)-2,1+rng.nextInt(2)),Rational.of(rng.nextInt(5)-2,1+rng.nextInt(2)));
        if(mode==1) U=gaugeTransform(L,U,g);   // the U(2) background is a gauge-rotated (hence non-diagonal) field
        Rational[][][][] g2=new Rational[V][][][]; for(int s=0;s<V;s++) g2[s]=N==1?new Rational[][][]{{unitPoint(Rational.of(rng.nextInt(7)-3,1+rng.nextInt(4)))}}:rationalSu2(Rational.of(rng.nextInt(3)-1),Rational.of(rng.nextInt(5)-2,2),Rational.ONE);
        Rational[][][][][] Ug=gaugeTransform(L,U,g2),Uc=new Rational[2][V][][][],Ur=new Rational[2][V][][][];
        for(int mu=0;mu<2;mu++) for(int s=0;s<V;s++) { Rational[][][] u=U[mu][s],c=new Rational[N][N][]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) c[i][j]=gconj(u[i][j]); Uc[mu][s]=c; }
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y,rx=L-1-x; Ur[0][s]=gmatAdj(U[0][Math.floorMod(rx-1,L)*L+y]); Ur[1][s]=U[1][rx*L+y]; }
        Rational one=Rational.ONE; RationalMatrix[] h=wilsonDiracKernel(L,N,U,one),hg=wilsonDiracKernel(L,N,Ug,one);
        int[] i0=hermitianOverlapIndex(h),ig=hermitianOverlapIndex(hg),ic=hermitianOverlapIndex(wilsonDiracKernel(L,N,Uc,one)),ir=hermitianOverlapIndex(wilsonDiracKernel(L,N,Ur,one)),i3=hermitianOverlapIndex(wilsonDiracKernel(L,N,U,Rational.of(3)));
        // exact covariance: H(U^g) = Omega H(U) Omega^*, Omega = diag_x(1_spin (x) g2(x))
        int n=2*N*V; boolean cov=true;
        for(int si=0;si<V && cov;si++) for(int sj=0;sj<V && cov;sj++) for(int a=0;a<2 && cov;a++) for(int b=0;b<2 && cov;b++) {
            Rational[][][] blk=new Rational[N][N][]; for(int c=0;c<N;c++) for(int e=0;e<N;e++) { int i=(si*2+a)*N+c,j=(sj*2+b)*N+e; blk[c][e]=gq(h[0].get(i,j),h[1].get(i,j)); }
            Rational[][][] tr=gmatMul(gmatMul(g2[si],blk),gmatAdj(g2[sj]));
            for(int c=0;c<N && cov;c++) for(int e=0;e<N && cov;e++) { int i=(si*2+a)*N+c,j=(sj*2+b)*N+e; cov=tr[c][e][0].equals(hg[0].get(i,j)) && tr[c][e][1].equals(hg[1].get(i,j)); } }
        boolean herm=h[0].equals(h[0].transpose()) && h[1].add(h[1].transpose()).isZero();
        long qm=Math.round(topologicalCharge(L,U)),qr=Math.round(topologicalCharge(L,Ur)); int qq=mode==0?q:1;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(L),Rational.of(N),Rational.of(Q),Rational.of(qm),Rational.of(q),Rational.of(seed)},
            {Rational.of(i0[0]),Rational.of(i0[1]),Rational.of(ig[0]),Rational.of(ic[0]),Rational.of(ir[0]),Rational.of(qr)},
            {flag(i0[0]==-qm && qm==(long)qq*Q && i0[1]==0),flag(herm),flag(cov),flag(ic[0]==-i0[0]),flag(ir[0]==-i0[0] && qr==-qm),Rational.of(i3[0])}});
    }
    private static Rational[][][][][] gaugeTransform(int L,Rational[][][][][] U,Rational[][][][] g) {
        int V=L*L; Rational[][][][][] out=new Rational[2][V][][][];
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y,sx=((x+1)%L)*L+y,sy=x*L+(y+1)%L;
            out[0][s]=gmatMul(gmatMul(g[s],U[0][s]),gmatAdj(g[sx])); out[1][s]=gmatMul(gmatMul(g[s],U[1][s]),gmatAdj(g[sy])); }
        return out;
    }
    /** Closed simplicial carriers for Task203/204: 0 = dDelta^3 (S^2), 1 = dDelta^4 (S^3), 2 = dDelta^4 with one facet stellarly subdivided (S^3),
     * 3 = dDelta^5 (S^4), 4 = dDelta^5 with one facet stellarly subdivided (S^4, triangle coordinations 3 and 4), 5 = boundary of the 4-cross-polytope (S^3). */
    private static List<int[]> orderingCarrierFacets(int variant) {
        List<int[]> fac=new ArrayList<>();
        int[] dims={2,3,3,4,4,3}; if(variant<0 || variant>5) throw MathFailure.invalid("variant 0..5"); int d=dims[variant];
        if(variant==5) { for(int m=0;m<16;m++) { int[] f=new int[4]; for(int k=0;k<4;k++) f[k]=2*k+((m>>k)&1); fac.add(f); } return fac; }
        int nv=d+2; for(int skip=0;skip<nv;skip++) { int[] f=new int[d+1]; for(int v=0,p=0;v<nv;v++) if(v!=skip) f[p++]=v; fac.add(f); }
        if(variant==2 || variant==4) { int[] big=fac.remove(0); int apex=nv;
            for(int k=0;k<big.length;k++) { int[] f=new int[d+1]; for(int j=0,p=0;j<big.length;j++) if(j!=k) f[p++]=big[j]; f[d]=apex; fac.add(f); } }
        return fac;
    }
    /** Task203/204 (P4 formula, P2/P5 exact enumeration): distribution of the Wilson multiplicity mu_f over ALL vertex orderings.
     * mu_f = #{tau in lk(f) u {empty} : every vertex of tau lies above max f}, so under a uniform ordering
     * E mu_f = sum_{tau in lk f u {empty}} 1/C(|tau|+3,3) and E mu_f^2 = sum_{tau,tau'} 1/C(|tau u tau'|+3,3).
     * Corollaries: (i) sum_f mu_f = sum_{k>=2} f_k(K) for EVERY ordering (each simplex of dim>=2 has a unique lowest triangle);
     * (ii) d=2: mu=1; closed 3-manifolds: lk f = S^0, E mu_f = 3/2 for every face (isotropic mean), Var mu_f = 9/20 exactly
     *     (E mu^2 = 1 + 6/4 + 2/10 = 27/10 from the pairs (empty,empty), (empty|a, a|empty, a|a, b...), (a,b),(b,a); Session 19 correction of a stale comment);
     * closed 4-manifolds: lk f = n_f-gon, E mu_f = 1 + 7 n_f/20 (coordination-dependent: anisotropic unless n_f is constant).
     * Rows: 0 [d, V, #triangles, sum_{k>=2} f_k, flag (i) for every ordering, flag formula mean = enumerated mean for every face];
     * 1 [flag formula second moment = enumerated, min E mu, max E mu, min Var mu, max Var mu, flag dimension law (d=2: 1; d=3: 3/2; d=4: 1+7n_f/20)];
     * 2 [min Cov(mu_f,mu_g) over f!=g, max Cov, #distinct coordinations n_f (number of facets containing f), min n_f, max n_f, number of orderings]. */
    public static RationalMatrix wilsonOrderingAverageCertificate(int variant) {
        List<int[]> facets=orderingCarrierFacets(variant); int d=facets.get(0).length-1;
        Set<Integer> simp=new TreeSet<>(); int V=0;
        for(int[] f:facets) { int mask=0; for(int v:f) { mask|=1<<v; V=Math.max(V,v+1); } for(int sub=mask;sub>0;sub=(sub-1)&mask) simp.add(sub); }
        List<Integer> tri=new ArrayList<>(); long high=0; for(int s:simp) { if(Integer.bitCount(s)==3) tri.add(s); if(Integer.bitCount(s)>=3) high++; }
        int T=tri.size(); List<List<Integer>> links=new ArrayList<>(); int[] coord=new int[T];
        for(int k=0;k<T;k++) { int f=tri.get(k); List<Integer> lk=new ArrayList<>(); lk.add(0);
            for(int s:simp) if((s&f)==0 && simp.contains(s|f)) lk.add(s);
            links.add(lk); for(int[] fc:facets) { int m=0; for(int v:fc) m|=1<<v; if((m&f)==f) coord[k]++; } }
        Rational[] mean=new Rational[T],second=new Rational[T];
        for(int k=0;k<T;k++) { Rational e=Rational.ZERO,e2=Rational.ZERO; List<Integer> lk=links.get(k);
            for(int a:lk) e=e.add(Rational.of(1,binomS17(Integer.bitCount(a)+3,3)));
            for(int a:lk) for(int b:lk) e2=e2.add(Rational.of(1,binomS17(Integer.bitCount(a|b)+3,3)));
            mean[k]=e; second[k]=e2; }
        // exact enumeration over all V! orderings (rank[v] = position of vertex v)
        long[] sum=new long[T]; long[][] sum2=new long[T][T]; long count=0; boolean totalInvariant=true;
        int[] perm=new int[V]; for(int i=0;i<V;i++) perm[i]=i;
        do { int[] mu=new int[T]; long tot=0;
            for(int k=0;k<T;k++) { int f=tri.get(k),mx=-1; for(int v=0;v<V;v++) if((f>>v&1)==1) mx=Math.max(mx,perm[v]);
                for(int a:links.get(k)) { boolean above=true; for(int v=0;v<V && above;v++) if((a>>v&1)==1 && perm[v]<mx) above=false; if(above) mu[k]++; }
                tot+=mu[k]; sum[k]+=mu[k]; }
            for(int a=0;a<T;a++) for(int b=0;b<T;b++) sum2[a][b]+=(long)mu[a]*mu[b];
            totalInvariant&=tot==high; count++;
        } while(nextPermutationS18(perm));
        boolean meanOk=true,secOk=true,law=true; Rational minE=null,maxE=null,minV=null,maxV=null,minC=null,maxC=null; Set<Integer> cs=new TreeSet<>();
        for(int k=0;k<T;k++) { Rational em=Rational.of(sum[k],count),e2=Rational.of(sum2[k][k],count),var=e2.subtract(em.multiply(em));
            meanOk&=em.equals(mean[k]); secOk&=e2.equals(second[k]); cs.add(coord[k]);
            if(minE==null || em.compareTo(minE)<0) minE=em; if(maxE==null || em.compareTo(maxE)>0) maxE=em;
            if(minV==null || var.compareTo(minV)<0) minV=var; if(maxV==null || var.compareTo(maxV)>0) maxV=var;
            Rational expect=d==2?Rational.ONE:d==3?Rational.of(3,2):d==4?Rational.ONE.add(Rational.of(7*coord[k],20)):em; law&=em.equals(expect);
            for(int j=0;j<T;j++) if(j!=k) { Rational c=Rational.of(sum2[k][j],count).subtract(em.multiply(Rational.of(sum[j],count)));
                if(minC==null || c.compareTo(minC)<0) minC=c; if(maxC==null || c.compareTo(maxC)>0) maxC=c; } }
        int cmin=Integer.MAX_VALUE,cmax=0; for(int c:coord) { cmin=Math.min(cmin,c); cmax=Math.max(cmax,c); }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(d),Rational.of(V),Rational.of(T),Rational.of(high),flag(totalInvariant),flag(meanOk)},
            {flag(secOk),minE,maxE,minV,maxV,flag(law)},
            {minC,maxC,Rational.of(cs.size()),Rational.of(cmin),Rational.of(cmax),Rational.of(count)}});
    }
    private static boolean nextPermutationS18(int[] p) {
        int i=p.length-2; while(i>=0 && p[i]>=p[i+1]) i--; if(i<0) return false;
        int j=p.length-1; while(p[j]<=p[i]) j--; int t=p[i]; p[i]=p[j]; p[j]=t;
        for(int a=i+1,b=p.length-1;a<b;a++,b--) { t=p[a]; p[a]=p[b]; p[b]=t; } return true;
    }
    /** Task207/208 (P4 theorem, P5 certificate): rank of the generated foliated move matrix in every dimension.
     * Theorem T207: rank M_d = floor(d/2) + floor((d-1)^2/4) = floor(d^2/4).
     * Proof sketch (full proof in TASK197_PLUS_MATHEMATICAL_RESULTS.md): the cone rows are sum_k Delta_k (-1)^{k-1}(e_{s_k}-e_{(k,1)}-e_{(1,k)})
     * with slice f-polynomial deltas P_a(t)=t^b(1+t)^a-t^a(1+t)^b (lowest term -t^a for a<b), rank floor(d/2); they are the only rows with
     * spatial components, so the two row spaces intersect trivially; the timelike rows are F_{A,B}-F_{B,A} with
     * F_{A,B}=x^{a1}y^{a2}(1+x)^{b1}(1+y)^{b2}, whose span is the (-(-1)^d)-eigenspace of sigma:(x,y)->(-1-x,-1-y) on
     * W=xy(1+x)(1+y)P_{d-2}, of dimension floor((d-1)^2/4).
     * This operation recomputes both pieces independently: the generated timelike rows, and the sigma-eigenspace image (1-(-1)^d sigma)W
     * built from the monomial basis, and checks that the two spans coincide.
     * Rows: 0 [d, #types, #moves (= d + C(d+1,3)), rank cone, rank timelike, rank all];
     * 1 [flag rank cone = floor(d/2), flag rank TL = floor((d-1)^2/4), flag rank all = floor(d^2/4), dim sigma-image, flag span(TL) = sigma-image,
     *    typed-invariant dimension = d + d(d+1)/2 - floor(d^2/4)]. */
    public static RationalMatrix cdtFoliatedMoveRankTheorem(int d) {
        if(d<2 || d>16) throw MathFailure.invalid("2<=d<=16");
        Map<String,Integer> ix=new HashMap<>(); int nt=0;
        for(int k=1;k<=d;k++) ix.put("s"+k,nt++);
        for(int i=1;i<=d;i++) for(int j=1;i+j<=d+1;j++) ix.put("m"+i+","+j,nt++);
        List<Rational[]> cone=new ArrayList<>(),tl=new ArrayList<>();
        for(int a=1;a<=d;a++) { int b=d+1-a; long[] dl=new long[nt];
            for(int pass=0;pass<2;pass++) { int X=pass==0?a:b,Y=pass==0?b:a; long sg=pass==0?-1:1;
                for(int p=0;p<X;p++) { long c=binomS17(X,p); int k=p+Y; dl[ix.get("s"+k)]+=sg*c; dl[ix.get("m"+k+",1")]+=sg*c; dl[ix.get("m1,"+k)]+=sg*c; } }
            cone.add(signedTypeRow(dl,ix,d,nt)); }
        int nv=d+2;
        for(int a=2;a<=nv-2;a++) { int b=nv-a;
            for(int alo=1;alo<a;alo++) for(int blo=1;blo<b;blo++) { int ahi=a-alo,bhi=b-blo; long[] dl=new long[nt];
                for(int p=0;p<=alo;p++) for(int q=0;q<=ahi;q++) { if(p==alo && q==ahi) continue; dl[typeIndex(ix,p+blo,q+bhi)]-=binomS17(alo,p)*binomS17(ahi,q); }
                for(int p=0;p<=blo;p++) for(int q=0;q<=bhi;q++) { if(p==blo && q==bhi) continue; dl[typeIndex(ix,alo+p,ahi+q)]+=binomS17(blo,p)*binomS17(bhi,q); }
                tl.add(signedTypeRow(dl,ix,d,nt)); } }
        int rc=rowRank(cone),rt=rowRank(tl); List<Rational[]> all=new ArrayList<>(cone); all.addAll(tl); int ra=rowRank(all);
        // sigma-eigenspace image: for each monomial x^i y^j (i+j<=d-2) of P_{d-2}, P=xy(1+x)(1+y)x^i y^j, image P - (-1)^d P(-1-x,-1-y)
        List<Rational[]> img=new ArrayList<>(); int D=d+3;
        for(int i=0;i+0<=d-2;i++) for(int j=0;i+j<=d-2;j++) {
            long[][] p=new long[D][D]; for(int u=0;u<=1;u++) for(int w=0;w<=1;w++) p[1+i+u][1+j+w]+=1;
            long[][] s=sigmaPoly(p,D); long[] dl=new long[nt]; boolean top=false; int sg=d%2==0?1:-1;
            for(int u=0;u<D;u++) for(int w=0;w<D;w++) { long c=p[u][w]-sg*s[u][w]; if(c==0) continue;
                if(u+w>d+1 || u==0 || w==0) { top=true; continue; } dl[ix.get("m"+u+","+w)]+=c; }
            if(top) throw MathFailure.invalid("unexpected top-degree term");
            img.add(signedTypeRow(dl,ix,d,nt)); }
        int ri=rowRank(img); List<Rational[]> both=new ArrayList<>(tl); both.addAll(img); boolean same=rowRank(both)==rt && rt==ri;
        int moves=cone.size()+tl.size();
        return new RationalMatrix(new Rational[][]{
            {Rational.of(d),Rational.of(nt),Rational.of(moves),Rational.of(rc),Rational.of(rt),Rational.of(ra)},
            {flag(rc==d/2),flag(rt==(d-1)*(d-1)/4),flag(ra==d*d/4),Rational.of(ri),flag(same),Rational.of(nt-ra)}});
    }
    private static Rational[] signedTypeRow(long[] dl,Map<String,Integer> ix,int d,int nt) {
        Rational[] r=new Rational[nt];
        for(Map.Entry<String,Integer> e:ix.entrySet()) { String k=e.getKey(); int dim;
            if(k.startsWith("s")) dim=Integer.parseInt(k.substring(1))-1; else { String[] ij=k.substring(1).split(","); dim=Integer.parseInt(ij[0])+Integer.parseInt(ij[1])-1; }
            r[e.getValue()]=Rational.of((dim%2==0?1:-1)*dl[e.getValue()]); }
        return r;
    }
    private static int rowRank(List<Rational[]> rows) { return rows.isEmpty()?0:new RationalMatrix(rows.toArray(new Rational[0][])).rank(); }
    /** P(x,y) -> P(-1-x,-1-y) on integer coefficient arrays. */
    private static long[][] sigmaPoly(long[][] p,int D) {
        long[][] out=new long[D][D];
        for(int u=0;u<D;u++) for(int w=0;w<D;w++) { long c=p[u][w]; if(c==0) continue;
            // (-1-x)^u (-1-y)^w = (-1)^{u+w} (1+x)^u (1+y)^w
            long sg=((u+w)%2==0)?1:-1;
            for(int a=0;a<=u;a++) for(int b=0;b<=w;b++) out[a][b]+=sg*c*binomS17(u,a)*binomS17(w,b); }
        return out;
    }
    /** Task224 (P4/P5, DA/O only): explicit exact bases and representation certificate for the canonical colour-commuting su(2)
     * on N = so(8) minus g2 (14-dim). Computes su(3)=Stab_{g2}(e7) acting by commutators, its compact commutant, the derived su(2)
     * with an explicit 3-element basis, its structure constants and Killing form, the Killing-normalised Casimirs of su(2) and su(3),
     * and the centre of the compact commutant restricted to the coloured and singlet subspaces.
     * Rows: 0 [dim N, dim su3, dim compact commutant, dim derived, dim centre of compact commutant, flag [su2,su3]=0];
     * 1 [negative index of the su(2) Killing form (3 = compact), rank Casimir_su2, flag C2(C2-3/8)=0 (pure doublets), rank Casimir_su3,
     *    flag C3(C3-4/9)=0 (pure triplets/antitriplets + singlets), flag ker C2 = ker C3];
     * 2 [dim of centre restricted to the coloured subspace, dim of centre restricted to the singlets, flag some centre element squares to
     *    a negative multiple of the coloured projector (complex structure -> complex (3,2)), dim su(2)-invariants, structure-constant flag
     *    [T_a,T_b] in span(T), trace of C2]. */
    public static RationalMatrix octonionColourSu2RepresentationCertificate() {
        List<RationalMatrix> g2=octonionDerivations(),su3=new ArrayList<>();
        Rational[][] eq=new Rational[8][g2.size()]; for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,7);
        for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(8); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); su3.add(s); }
        List<RationalMatrix> so8=new ArrayList<>();
        for(int i=0;i<8;i++) for(int j=i+1;j<8;j++) { Rational[][] m=new Rational[8][8]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[i][j]=Rational.ONE; m[j][i]=Rational.of(-1); so8.add(new RationalMatrix(m)); }
        Rational[][] oe=new Rational[g2.size()][so8.size()]; for(int a=0;a<g2.size();a++) for(int b=0;b<so8.size();b++) oe[a][b]=frob2(g2.get(a),so8.get(b));
        List<RationalMatrix> comp=new ArrayList<>();
        for(RationalVector x:new RationalMatrix(oe).nullspace()) { RationalMatrix s=zero(8); for(int b=0;b<so8.size();b++) if(x.get(b).signum()!=0) s=s.add(so8.get(b).scale(x.get(b))); comp.add(s); }
        int m=comp.size(); Rational[][] gm=new Rational[m][m]; for(int a=0;a<m;a++) for(int b=0;b<m;b++) gm[a][b]=frob2(comp.get(a),comp.get(b));
        RationalMatrix gram=new RationalMatrix(gm),gi=gram.inverse(); List<RationalMatrix> acts=new ArrayList<>();
        for(RationalMatrix g:su3) { Rational[][] am=new Rational[m][m];
            for(int b=0;b<m;b++) { RationalMatrix br=g.multiply(comp.get(b)).subtract(comp.get(b).multiply(g)); Rational[] pr=new Rational[m];
                for(int a=0;a<m;a++) pr[a]=frob2(comp.get(a),br);
                RationalVector c=gi.multiply(new RationalVector(pr)); for(int a=0;a<m;a++) am[a][b]=c.get(a); }
            acts.add(new RationalMatrix(am)); }
        int N=m; List<RationalMatrix> gl=new ArrayList<>();
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { Rational[][] e=new Rational[N][N]; for(Rational[] r:e) Arrays.fill(r,Rational.ZERO); e[i][j]=Rational.ONE; gl.add(new RationalMatrix(e)); }
        List<RationalMatrix> cent=linearCentraliser(gl,acts);
        Rational[][] ce=new Rational[N*N][cent.size()];
        for(int c=0;c<cent.size();c++) { RationalMatrix y=cent.get(c).transpose().multiply(gram).add(gram.multiply(cent.get(c))); for(int i=0;i<N;i++) for(int j=0;j<N;j++) ce[i*N+j][c]=y.get(i,j); }
        List<RationalMatrix> cpt=new ArrayList<>();
        for(RationalVector x:new RationalMatrix(ce).nullspace()) { RationalMatrix s=zero(N); for(int c=0;c<cent.size();c++) if(x.get(c).signum()!=0) s=s.add(cent.get(c).scale(x.get(c))); cpt.add(s); }
        // explicit derived basis: greedy independent commutators
        List<RationalMatrix> T=new ArrayList<>(); List<RationalVector> tv=new ArrayList<>();
        for(int a=0;a<cpt.size();a++) for(int b=a+1;b<cpt.size();b++) { RationalMatrix x=cpt.get(a).multiply(cpt.get(b)).subtract(cpt.get(b).multiply(cpt.get(a)));
            if(x.isZero()) continue; List<RationalVector> trial=new ArrayList<>(tv); trial.add(flatten(x)); if(rankOf(trial,null)>tv.size()) { T.add(x); tv.add(flatten(x)); } }
        int k=T.size(); boolean closed=true,commutes=true; Rational[][][] f=new Rational[k][k][];
        Rational[][] basis=new Rational[N*N][k]; for(int c=0;c<k;c++) for(int i=0;i<N*N;i++) basis[i][c]=tv.get(c).get(i);
        RationalMatrix B=new RationalMatrix(basis),Bt=B.transpose(),proj=k==0?null:Bt.multiply(B).inverse().multiply(Bt);
        for(int a=0;a<k;a++) for(int b=0;b<k;b++) { RationalMatrix x=T.get(a).multiply(T.get(b)).subtract(T.get(b).multiply(T.get(a)));
            RationalVector c=proj.multiply(flatten(x)); f[a][b]=new Rational[k]; for(int e=0;e<k;e++) f[a][b][e]=c.get(e);
            RationalVector back=B.multiply(c),fx=flatten(x); for(int i=0;i<N*N;i++) closed&=back.get(i).equals(fx.get(i)); }
        for(RationalMatrix t:T) for(RationalMatrix g:acts) commutes&=t.multiply(g).equals(g.multiply(t));
        // Killing form kappa_ab = sum_{c,e} f_{a c}^e f_{b e}^c
        Rational[][] kap=new Rational[k][k];
        for(int a=0;a<k;a++) for(int b=0;b<k;b++) { Rational s=Rational.ZERO; for(int c=0;c<k;c++) for(int e=0;e<k;e++) s=s.add(f[a][c][e].multiply(f[b][e][c])); kap[a][b]=s; }
        RationalMatrix K2=new RationalMatrix(kap); int[] kin=exactInertia(K2); RationalMatrix K2i=K2.inverse();
        RationalMatrix C2=zero(N); for(int a=0;a<k;a++) for(int b=0;b<k;b++) if(K2i.get(a,b).signum()!=0) C2=C2.add(T.get(a).multiply(T.get(b)).scale(K2i.get(a,b)));
        // su(3) Killing form on the module action: kappa3_ab = tr(ad a ad b) computed in the 8-dim su3 (as derivations of O)
        int k3=su3.size(); List<RationalVector> s3v=new ArrayList<>(); for(RationalMatrix s:su3) s3v.add(flatten(s));
        Rational[][] b3=new Rational[64][k3]; for(int c=0;c<k3;c++) for(int i=0;i<64;i++) b3[i][c]=s3v.get(c).get(i);
        RationalMatrix B3=new RationalMatrix(b3),B3t=B3.transpose(),P3=B3t.multiply(B3).inverse().multiply(B3t);
        Rational[][][] f3=new Rational[k3][k3][];
        for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) { RationalVector c=P3.multiply(flatten(su3.get(a).multiply(su3.get(b)).subtract(su3.get(b).multiply(su3.get(a))))); f3[a][b]=new Rational[k3]; for(int e=0;e<k3;e++) f3[a][b][e]=c.get(e); }
        Rational[][] kap3=new Rational[k3][k3];
        for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) { Rational s=Rational.ZERO; for(int c=0;c<k3;c++) for(int e=0;e<k3;e++) s=s.add(f3[a][c][e].multiply(f3[b][e][c])); kap3[a][b]=s; }
        RationalMatrix K3i=new RationalMatrix(kap3).inverse(),C3=zero(N);
        for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) if(K3i.get(a,b).signum()!=0) C3=C3.add(acts.get(a).multiply(acts.get(b)).scale(K3i.get(a,b)));
        RationalMatrix I=RationalMatrix.identity(N);
        boolean c2pure=C2.multiply(C2.subtract(I.scale(Rational.of(3,8)))).isZero(),c3pure=C3.multiply(C3.subtract(I.scale(Rational.of(4,9)))).isZero();
        List<RationalVector> k2=C2.nullspace(),k3n=C3.nullspace(); boolean sameKer=k2.size()==k3n.size() && rankOf(k2,k3n)==k2.size();
        // centre of the compact commutant and its restrictions
        List<RationalMatrix> centre=linearCentraliser(cpt,cpt); List<RationalMatrix> centreIn=new ArrayList<>();
        for(RationalMatrix z:centre) { boolean in=false; List<RationalVector> trial=new ArrayList<>(); for(RationalMatrix c:cpt) trial.add(flatten(c)); int r0=rankOf(trial,null); trial.add(flatten(z)); in=rankOf(trial,null)==r0; if(in) centreIn.add(z); }
        RationalMatrix Pcol=C2.scale(Rational.of(8,3)),Psing=I.subtract(Pcol);
        List<RationalVector> zc=new ArrayList<>(),zs=new ArrayList<>(); boolean cplx=false;
        for(RationalMatrix z:centreIn) { RationalMatrix a=z.multiply(Pcol),b=z.multiply(Psing); if(!a.isZero()) zc.add(flatten(a)); if(!b.isZero()) zs.add(flatten(b));
            RationalMatrix a2=a.multiply(a); for(Rational lam:new Rational[]{Rational.ONE}) { Rational t=a2.trace(); if(t.signum()<0) { RationalMatrix test=a2.subtract(Pcol.scale(t.divide(Pcol.trace()))); cplx|=test.isZero(); } } }
        int inv2=0; { Rational[][] ie=new Rational[k*N][N]; for(int a=0;a<k;a++) for(int i=0;i<N;i++) for(int j=0;j<N;j++) ie[a*N+i][j]=T.get(a).get(i,j); inv2=new RationalMatrix(ie).nullspace().size(); }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(N),Rational.of(su3.size()),Rational.of(cpt.size()),Rational.of(k),Rational.of(centreIn.size()),flag(commutes)},
            {Rational.of(kin[1]),Rational.of(N-k2.size()),flag(c2pure),Rational.of(N-k3n.size()),flag(c3pure),flag(sameKer)},
            {Rational.of(zc.isEmpty()?0:rankOf(zc,null)),Rational.of(zs.isEmpty()?0:rankOf(zs,null)),flag(cplx),Rational.of(inv2),flag(closed),C2.trace()}});
    }
    private static RationalVector flatten(RationalMatrix x) { int r=x.rows(),c=x.columns(); Rational[] v=new Rational[r*c]; for(int i=0;i<r;i++) for(int j=0;j<c;j++) v[i*c+j]=x.get(i,j); return new RationalVector(v); }

    // ===================== Session 19 (Tasks242-305): exact overlap charge, certified sign(H), exact 4D index, cubical/simplicial
    // Kaehler-Dirac comparison, DA/O chiral module, anomaly variety, Higgs/Yukawa intertwiners =====================
    // ---- exact principal-argument arithmetic on Gaussian rationals (no floating point anywhere in this block) ----
    private static int argHalf(Rational[] z) { return (z[1].signum()>0 || (z[1].signum()==0 && z[0].signum()<0))?1:0; }
    /** Exact comparison of principal arguments Arg in (-pi,pi] of nonzero Gaussian rationals: -1, 0, +1. */
    public static int compareArg(Rational[] a,Rational[] b) {
        if((a[0].signum()==0 && a[1].signum()==0) || (b[0].signum()==0 && b[1].signum()==0)) throw MathFailure.invalid("nonzero Gaussian rationals required");
        int ha=argHalf(a),hb=argHalf(b); if(ha!=hb) return ha<hb?-1:1;
        int cr=a[0].multiply(b[1]).subtract(a[1].multiply(b[0])).signum(); // Im(conj(a) b) > 0  <=>  Arg a < Arg b (same half-plane)
        return -cr;
    }
    /** Exact carry c in {-1,0,1} with Arg p + Arg u = Arg(p u) + 2 pi c. */
    public static int argCarry(Rational[] p,Rational[] u) {
        if(u[1].signum()==0 && u[0].signum()>0) return 0;
        Rational[] m=gq(u[0].negate(),u[1]);           // -conj(u): Arg = pi - Arg u (Arg u > 0) or -pi - Arg u (Arg u < 0)
        if(argHalf(u)==1) return compareArg(p,m)>0?1:0;
        return compareArg(p,m)<=0?-1:0;
    }
    /** Exact winding number (1/2pi) sum_k Arg z_k of nonzero Gaussian rationals whose product is a positive real (e.g. all plaquettes of a closed torus). */
    public static int exactWinding(List<Rational[]> zs) {
        Rational[] acc=gq(Rational.ONE,Rational.ZERO); int k=0;
        for(Rational[] z:zs) { k+=argCarry(acc,z); acc=gmul(acc,z); }
        if(acc[1].signum()!=0 || acc[0].signum()<=0) throw MathFailure.invalid("product of plaquettes is not a positive real: winding undefined");
        return k;
    }
    private static Rational floorR(Rational r) { java.math.BigInteger n=r.numerator(),d=r.denominator(); return Rational.of(n.subtract(n.mod(d)).divide(d)); }
    private static final Rational PI_RAT=Rational.of(355,113);
    private static Rational tanSeries(Rational x) { Rational x2=x.multiply(x),t=x,p=x; long[][] c={{1,3},{2,15},{17,315},{62,2835}};
        for(long[] cc:c) { p=p.multiply(x2); t=t.add(p.multiply(Rational.of(cc[0],cc[1]))); } return t; }
    /** Exact rational point of U(1) near exp(2 pi i a/b), built with RATIONAL arithmetic only (pi ~ 355/113, tan Taylor polynomial,
     * stereographic parameter rounded to denominator den). Its quality is irrelevant for proofs: every charge is certified afterwards. */
    public static Rational[] rationalUnitApprox(long a,long b,int den) {
        Rational f=Rational.of(a,b); f=f.subtract(floorR(f.add(Rational.of(1,2))));     // f in [-1/2,1/2): half angle pi f
        if(f.equals(Rational.of(-1,2))) return gq(Rational.of(-1),Rational.ZERO);
        int sg=f.signum(); Rational g=sg<0?f.negate():f,t;
        if(g.compareTo(Rational.of(1,4))<=0) t=tanSeries(PI_RAT.multiply(g)); else t=Rational.ONE.divide(tanSeries(PI_RAT.multiply(Rational.of(1,2).subtract(g))));
        if(sg<0) t=t.negate();
        t=floorR(t.multiply(Rational.of(den)).add(Rational.of(1,2))).divide(Rational.of(den));
        return unitPoint(t);
    }
    private static Rational[] gpow(Rational[] u,long k) { Rational[] r=gq(Rational.ONE,Rational.ZERO),b=k<0?gconj(u):u; for(long i=0;i<Math.abs(k);i++) r=gmul(r,b); return r; }
    private static Rational[] gdet(Rational[][][] m) { int n=m.length; if(n==1) return m[0][0];
        if(n==2) return gadd(gmul(m[0][0],m[1][1]),gmul(gq(Rational.of(-1),Rational.ZERO),gmul(m[0][1],m[1][0])));
        Rational[] s=gq(Rational.ZERO,Rational.ZERO);
        for(int j=0;j<n;j++) { Rational[][][] minor=new Rational[n-1][n-1][]; for(int r=1;r<n;r++) for(int c=0,cc=0;c<n;c++) if(c!=j) minor[r-1][cc++]=m[r][c];
            Rational[] t=gmul(m[0][j],gdet(minor)); if(j%2==1) t=gq(t[0].negate(),t[1].negate()); s=gadd(s,t); } return s; }
    /** Exact rational SU(3) element: product of three embedded rational SU(2) blocks. */
    private static Rational[][][] rationalSu3(Rational[] t) {
        Rational[][][] r=gmatId(3); int[][] pr={{0,1},{1,2},{0,2}};
        for(int k=0;k<3;k++) { Rational[][][] s=rationalSu2(t[3*k],t[3*k+1],t[3*k+2]),e=gmatId(3);
            for(int i=0;i<2;i++) for(int j=0;j<2;j++) e[pr[k][i]][pr[k][j]]=s[i][j]; r=gmatMul(r,e); }
        return r;
    }
    /** The exact 2D flux field: all plaquettes equal w except the corner plaquette w^{1-L^2}; w = rationalUnitApprox(Q, L^2). */
    private static Rational[][][] fluxField2D(int L,int Q) {
        Rational[] w=rationalUnitApprox(Q,(long)L*L,64); int V=L*L; Rational[][][] f=new Rational[2][V][];
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y; f[0][s]=x==L-1?gpow(w,-(long)L*y):gq(Rational.ONE,Rational.ZERO); f[1][s]=gpow(w,x); }
        return f;
    }
    private static List<Rational[]> plaquetteDets2D(int L,Rational[][][][][] U) {
        List<Rational[]> out=new ArrayList<>();
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y,sx=((x+1)%L)*L+y,sy=x*L+(y+1)%L;
            out.add(gdet(gmatMul(gmatMul(U[0][s],U[1][sx]),gmatMul(gmatAdj(U[0][sy]),gmatAdj(U[1][s]))))); }
        return out;
    }
    /** Exact topological charge of a 2D lattice field: winding of the principal arguments of det(plaquette) (all exact). */
    public static int exactCharge2D(int L,Rational[][][][][] U) { return exactWinding(plaquetteDets2D(L,U)); }
    private static Rational maxPlaquetteDefect(List<Rational[]> dets) { Rational m=Rational.ZERO; for(Rational[] p:dets) { Rational d=Rational.ONE.subtract(p[0]); if(d.compareTo(m)>0) m=d; } return m; }
    private static RationalMatrix[] shiftDiagonal(RationalMatrix[] h,Rational s) { int n=h[0].rows(); Rational[][] re=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) re[i][j]=i==j?h[0].get(i,j).add(s):h[0].get(i,j); return new RationalMatrix[]{new RationalMatrix(re),h[1]}; }
    /** Exact spectral-gap certificate: H has no eigenvalue in (-delta,delta) iff #eig>=delta + #eig<=-delta = n (Sylvester inertia of H-delta, H+delta). */
    public static boolean exactGap(RationalMatrix[] h,Rational delta) {
        int n=h[0].rows(); int[] a=exactHermitianInertia(shiftDiagonal(h,delta.negate())[0],h[1]),b=exactHermitianInertia(shiftDiagonal(h,delta)[0],h[1]);
        return a[0]+a[2]+b[1]+b[2]==n;
    }
    private static Rational certifiedGap(RationalMatrix[] h) { for(int k=1;k<=7;k++) { Rational d=Rational.of(1,1L<<k); if(exactGap(h,d)) return d; } return Rational.ZERO; }
    /** Exact 2D link field of the chosen mode: 0 U(1) charge-q representation, 1 U(2), 2 U(3) (non-abelian perturbation V_mu(x) in SU(N)). */
    private static Rational[][][][][] exactLinks2D(int L,int Q,int q,int mode,Random rng) {
        int N=mode+1,V=L*L; Rational[][][] f=fluxField2D(L,Q); Rational[][][][][] U=new Rational[2][V][][][];
        for(int mu=0;mu<2;mu++) for(int s=0;s<V;s++) { Rational[][][] u=gmatId(N); u[0][0]=mode==0?gpow(f[mu][s],q):f[mu][s];
            if(mode==1) u=gmatMul(u,rationalSu2(Rational.of(rng.nextInt(5)-2,12),Rational.of(rng.nextInt(5)-2,12),Rational.of(rng.nextInt(5)-2,12)));
            if(mode==2) { Rational[] t=new Rational[9]; for(int k=0;k<9;k++) t[k]=Rational.of(rng.nextInt(5)-2,16); u=gmatMul(u,rationalSu3(t)); }
            U[mu][s]=u; }
        return U;
    }
    private static Rational[][][] randomGauge(int N,Random rng) {
        if(N==1) return new Rational[][][]{{unitPoint(Rational.of(rng.nextInt(9)-4,1+rng.nextInt(3)))}};
        if(N==2) return rationalSu2(Rational.of(rng.nextInt(5)-2,1+rng.nextInt(2)),Rational.of(rng.nextInt(5)-2,1+rng.nextInt(2)),Rational.of(rng.nextInt(5)-2,1+rng.nextInt(2)));
        Rational[] t=new Rational[9]; for(int k=0;k<9;k++) t[k]=Rational.of(rng.nextInt(5)-2,1+rng.nextInt(3)); return rationalSu3(t);
    }
    /** Task242/243/246/248/252/253 (P2 exact finite certificate; P5 with the independent Python control): EXACT overlap index versus an
     * EXACTLY CERTIFIED topological charge on the L x L periodic square torus (2 <= L <= 6). No floating point is used anywhere: the links are
     * built from rational stereographic points (rational pi and tan polynomial), the charge is the exact winding of the principal arguments
     * of det(plaquette) (exact half-plane / cross-product tests), the spectral gap is certified by exact Sylvester inertia of H -+ delta.
     * Modes: 0 U(1) with representation charge q (links u^q, 1<=q<=3); 1 U(2) and 2 U(3) with genuinely non-abelian rational SU(N)
     * perturbations of diag(u,1,..) (det plaquette carries the charge exactly).
     * Rows: 0 [L, N, Q requested, Q exact (certified winding of the field actually used), max_x (1 - Re det P_x), certified gap delta of H(m=1)];
     * 1 [Ind(m=1), n_0(H), flag Ind = -Q exact & H invertible, Ind(m=3), Ind(m=5), flag doubler-window law Ind(3) = +Q, Ind(5) = 0];
     * 2 [Ind(U^g) (random exact gauge transform), flag exact covariance H(U^g) = Omega H Omega^*, Q exact(conj U), Ind(conj U), flag C law (Q,Ind odd), flag reflection law];
     * 3 [Ind in the 4 spin/boundary sectors (periodic/antiperiodic in x and y), flag all four equal, flag Q unchanged by the Z2 twists]. */
    public static RationalMatrix cdtOverlapExactChargeCertificate(int L,int Q,int q,int mode,int seed) {
        if(L<2 || L>6 || mode<0 || mode>2 || q<1 || q>3 || (mode>0 && q!=1) || Math.abs(Q)>L*L/2) throw MathFailure.invalid("2<=L<=6, mode 0 (U(1), 1<=q<=3) or 1/2 (U(2)/U(3), q=1), |Q|<=L^2/2");
        int N=mode+1,V=L*L; Random rng=new Random(seed);
        Rational[][][][][] U=exactLinks2D(L,Q,q,mode,rng);
        List<Rational[]> dets=plaquetteDets2D(L,U); int qe=exactWinding(dets);
        Rational one=Rational.ONE; RationalMatrix[] h=wilsonDiracKernel(L,N,U,one);
        int[] i1=hermitianOverlapIndex(h),i3=hermitianOverlapIndex(wilsonDiracKernel(L,N,U,Rational.of(3))),i5=hermitianOverlapIndex(wilsonDiracKernel(L,N,U,Rational.of(5)));
        Rational gap=certifiedGap(h);
        Rational[][][][] g=new Rational[V][][][]; for(int s=0;s<V;s++) g[s]=randomGauge(N,rng);
        Rational[][][][][] Ug=gaugeTransform(L,U,g); RationalMatrix[] hg=wilsonDiracKernel(L,N,Ug,one); int[] ig=hermitianOverlapIndex(hg);
        boolean cov=true;
        for(int si=0;si<V && cov;si++) for(int sj=0;sj<V && cov;sj++) for(int a=0;a<2 && cov;a++) for(int b=0;b<2 && cov;b++) {
            Rational[][][] blk=new Rational[N][N][]; for(int c=0;c<N;c++) for(int e=0;e<N;e++) { int i=(si*2+a)*N+c,j=(sj*2+b)*N+e; blk[c][e]=gq(h[0].get(i,j),h[1].get(i,j)); }
            Rational[][][] tr=gmatMul(gmatMul(g[si],blk),gmatAdj(g[sj]));
            for(int c=0;c<N && cov;c++) for(int e=0;e<N && cov;e++) { int i=(si*2+a)*N+c,j=(sj*2+b)*N+e; cov=tr[c][e][0].equals(hg[0].get(i,j)) && tr[c][e][1].equals(hg[1].get(i,j)); } }
        Rational[][][][][] Uc=new Rational[2][V][][][],Ur=new Rational[2][V][][][];
        for(int mu=0;mu<2;mu++) for(int s=0;s<V;s++) { Rational[][][] u=U[mu][s],c=new Rational[N][N][]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) c[i][j]=gconj(u[i][j]); Uc[mu][s]=c; }
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y,rx=L-1-x; Ur[0][s]=gmatAdj(U[0][Math.floorMod(rx-1,L)*L+y]); Ur[1][s]=U[1][rx*L+y]; }
        int qc=exactCharge2D(L,Uc),qr=exactCharge2D(L,Ur),ic=hermitianOverlapIndex(wilsonDiracKernel(L,N,Uc,one))[0],ir=hermitianOverlapIndex(wilsonDiracKernel(L,N,Ur,one))[0];
        int[] sec=new int[4]; boolean qtw=true;
        for(int k=0;k<4;k++) { Rational[][][][][] Ut=new Rational[2][V][][][];
            for(int mu=0;mu<2;mu++) for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y; boolean flip=(mu==0 && x==L-1 && (k&1)==1) || (mu==1 && y==L-1 && (k&2)==2);
                Rational[][][] u=U[mu][s]; if(flip) { Rational[][][] m=new Rational[N][N][]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) m[i][j]=gq(u[i][j][0].negate(),u[i][j][1].negate()); u=m; } Ut[mu][s]=u; }
            sec[k]=hermitianOverlapIndex(wilsonDiracKernel(L,N,Ut,one))[0]; qtw&=exactCharge2D(L,Ut)==qe; }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(L),Rational.of(N),Rational.of(Q),Rational.of(qe),maxPlaquetteDefect(dets),gap},
            {Rational.of(i1[0]),Rational.of(i1[1]),flag(i1[0]==-qe && i1[1]==0),Rational.of(i3[0]),Rational.of(i5[0]),flag(i3[0]==qe && i5[0]==0)},
            {Rational.of(ig[0]),flag(cov),Rational.of(qc),Rational.of(ic),flag(qc==-qe && ic==-i1[0]),flag(qr==-qe && ir==-i1[0])},
            {Rational.of(sec[0]),Rational.of(sec[1]),Rational.of(sec[2]),Rational.of(sec[3]),flag(sec[0]==sec[1] && sec[1]==sec[2] && sec[2]==sec[3]),flag(qtw)}});
    }

    // ---- certified enclosure of sign(H) (Task245/254) ----
    private static Rational[][][] cmulR(Rational[][] ar,Rational[][] ai,Rational[][] br,Rational[][] bi) {
        int n=ar.length; Rational[][] cr=new Rational[n][n],ci=new Rational[n][n]; for(Rational[] r:cr) Arrays.fill(r,Rational.ZERO); for(Rational[] r:ci) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<n;i++) for(int k=0;k<n;k++) { Rational xr=ar[i][k],xi=ai[i][k]; boolean zr=xr.signum()==0,zi=xi.signum()==0; if(zr && zi) continue;
            for(int j=0;j<n;j++) { Rational yr=br[k][j],yi=bi[k][j]; if(yr.signum()==0 && yi.signum()==0) continue;
                if(!zr) { if(yr.signum()!=0) cr[i][j]=cr[i][j].add(xr.multiply(yr)); if(yi.signum()!=0) ci[i][j]=ci[i][j].add(xr.multiply(yi)); }
                if(!zi) { if(yi.signum()!=0) cr[i][j]=cr[i][j].subtract(xi.multiply(yi)); if(yr.signum()!=0) ci[i][j]=ci[i][j].add(xi.multiply(yr)); } } }
        return new Rational[][][]{cr,ci};
    }
    private static Rational[][] arr(RationalMatrix m) { int n=m.rows(); Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=m.get(i,j); return a; }
    private static Rational frobSq(Rational[][] re,Rational[][] im) { Rational s=Rational.ZERO; for(int i=0;i<re.length;i++) for(int j=0;j<re.length;j++) { if(re[i][j].signum()!=0) s=s.add(re[i][j].multiply(re[i][j])); if(im[i][j].signum()!=0) s=s.add(im[i][j].multiply(im[i][j])); } return s; }
    /** Rational upper bound for sqrt(r), r >= 0: ceil(sqrt(ceil(r 4^k)))/2^k. */
    public static Rational sqrtUpper(Rational r) {
        if(r.signum()<0) throw MathFailure.invalid("sqrt of negative"); int k=40; java.math.BigInteger s4=java.math.BigInteger.ONE.shiftLeft(2*k);
        java.math.BigInteger num=r.numerator().multiply(s4),den=r.denominator(),c=num.add(den).subtract(java.math.BigInteger.ONE).divide(den),s=c.sqrt();
        if(s.multiply(s).compareTo(c)<0) s=s.add(java.math.BigInteger.ONE); return new Rational(s,java.math.BigInteger.ONE.shiftLeft(k));
    }
    /** Rational lower bound for sqrt(r), r >= 0: floor(sqrt(floor(r 4^k)))/2^k. */
    public static Rational sqrtLower(Rational r) {
        int k=40; java.math.BigInteger c=r.numerator().multiply(java.math.BigInteger.ONE.shiftLeft(2*k)).divide(r.denominator()); return new Rational(c.sqrt(),java.math.BigInteger.ONE.shiftLeft(k));
    }
    /** Floating-point CANDIDATE generator only (never part of a proof): Newton iteration X <- (X + X^{-1})/2 from X = H. */
    private static double[][][] newtonSignCandidate(RationalMatrix[] h) {
        int n=h[0].rows(); double[][] xr=new double[n][n],xi=new double[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { xr[i][j]=h[0].get(i,j).numerator().doubleValue()/h[0].get(i,j).denominator().doubleValue(); xi[i][j]=h[1].get(i,j).numerator().doubleValue()/h[1].get(i,j).denominator().doubleValue(); }
        for(int it=0;it<80;it++) { double[][][] inv=complexInverse(xr,xi); double change=0;
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { double nr=(xr[i][j]+inv[0][i][j])/2,ni=(xi[i][j]+inv[1][i][j])/2; change=Math.max(change,Math.abs(nr-xr[i][j])+Math.abs(ni-xi[i][j])); xr[i][j]=nr; xi[i][j]=ni; }
            if(change<1e-15) break; }
        return new double[][][]{xr,xi};
    }
    private static double[][][] complexInverse(double[][] ar,double[][] ai) {
        int n=ar.length; double[][] r=new double[n][2*n],im=new double[n][2*n];
        for(int i=0;i<n;i++) { for(int j=0;j<n;j++) { r[i][j]=ar[i][j]; im[i][j]=ai[i][j]; } r[i][n+i]=1; }
        for(int c=0;c<n;c++) { int p=c; double best=-1; for(int k=c;k<n;k++) { double m=Math.hypot(r[k][c],im[k][c]); if(m>best) { best=m; p=k; } }
            double[] t=r[p]; r[p]=r[c]; r[c]=t; t=im[p]; im[p]=im[c]; im[c]=t;
            double pr=r[c][c],pi=im[c][c],nn=pr*pr+pi*pi,qr=pr/nn,qi=-pi/nn;
            for(int j=0;j<2*n;j++) { double a=r[c][j],b=im[c][j]; r[c][j]=a*qr-b*qi; im[c][j]=a*qi+b*qr; }
            for(int k=0;k<n;k++) if(k!=c) { double fr=r[k][c],fi=im[k][c]; if(fr==0 && fi==0) continue;
                for(int j=0;j<2*n;j++) { double a=r[c][j],b=im[c][j]; r[k][j]-=fr*a-fi*b; im[k][j]-=fr*b+fi*a; } } }
        double[][] or=new double[n][n],oi=new double[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { or[i][j]=r[i][n+j]; oi[i][j]=im[i][n+j]; }
        return new double[][][]{or,oi};
    }
    /** Task245/254 (P4 a-posteriori theorem + P2 exact certificate): CERTIFIED representation of sign(H), H = gamma5(D_W - 1), on the 2D torus.
     * A floating-point Newton iterate is only a candidate; it is rounded to a dyadic Hermitian matrix X and then certified EXACTLY:
     * Theorem T245.1 (P4): let H be Hermitian with no spectrum in (-delta,delta), X Hermitian, R = X^2 - 1, K = [X,H], and C = (XH+HX)/2 > 0.
     * Then ||X - sign H||_2 <= ||R||_F + eta^2 + eta, eta = ||K||_F/(2 delta).
     * Proof: with P the positive spectral projector of H, the off-diagonal block Y = (1-P)XP solves Y H_+ - H_- Y = (1-P)KP, so
     * ||Y||_F <= ||K||_F/(2 delta) (H_+ >= delta, H_- <= -delta). PCP = (X_{++}H_+ + H_+X_{++})/2 > 0 forces X_{++} > 0 (an eigenvector
     * with eigenvalue mu <= 0 would give 2 mu <u,H_+u> <= 0), likewise X_{--} < 0; X_{++}^2 = P + PRP - X_{+-}X_{-+} and |x-1| <= |x^2-1|
     * for x > 0 give ||X_{++} - P|| <= ||R||_F + eta^2, and the block bound adds eta. QED.
     * Consequences certified here: (i) the true D_ov = 1 + gamma5 sign H satisfies GW exactly (sign H^2 = 1) and the candidate D_X satisfies
     * gamma5 D_X + D_X gamma5 - D_X gamma5 D_X = -gamma5 (X^2 - 1) EXACTLY; (ii) |tr X - sig H| <= n eps < 1 recovers the exact index;
     * (iii) locality: for distance d >= 2, ||sign H(x,y)|| <= Lambda (2 M_rho/(rho-1)) rho^{-floor((d-2)/2)} (Chebyshev, Bernstein ellipse,
     * rho < rho_0 = (Lambda+delta)/(Lambda-delta)), compared with the certified entry bounds ||X(x,y)||_F + eps.
     * Rows: 0 [L, n, delta, Lambda (Gershgorin), eps, flag C > 0];
     * 1 [sig H (exact inertia), tr X, flag |tr X - sig H| <= n eps < 1, index -sig/2, flag exact candidate GW identity, flag D_X^* = gamma5 D_X gamma5];
     * 2 [certified upper bounds max_{d(x,y)=d} ||sign H(x,y)||_2 for d = 0..5 (0 if no pair)];
     * 3 [analytic locality bound for d = 0..5 (1 for d < 2)];
     * 4 [flag certified <= analytic for every d, rho, C0 = Lambda 2 M_rho/(rho-1), lower bound (||X(x,y)||_F/sqrt(2N) - eps) at the largest d, flag that lower bound > 0, rho_0]. */
    public static RationalMatrix cdtOverlapSignEnclosureCertificate(int L,int Q,int mode,int seed) {
        if(L<2 || L>5 || mode<0 || mode>1) throw MathFailure.invalid("2<=L<=5, mode 0 (U(1)) or 1 (U(2))");
        int N=mode+1; Random rng=new Random(seed); Rational[][][][][] U=exactLinks2D(L,Q,1,mode,rng);
        RationalMatrix[] h=wilsonDiracKernel(L,N,U,Rational.ONE); int n=h[0].rows();
        Rational delta=certifiedGap(h); if(delta.signum()==0) throw MathFailure.invalid("no certified spectral gap for this background");
        Rational lam=Rational.ZERO; for(int i=0;i<n;i++) { Rational s=Rational.ZERO; for(int j=0;j<n;j++) s=s.add(abs(h[0].get(i,j))).add(abs(h[1].get(i,j))); if(s.compareTo(lam)>0) lam=s; }
        double[][][] cand=newtonSignCandidate(h); long D=1L<<30; Rational[][] xr=new Rational[n][n],xi=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { xr[i][j]=Rational.of(Math.round(cand[0][i][j]*D),D); xi[i][j]=Rational.of(Math.round(cand[1][i][j]*D),D); }
        Rational half=Rational.of(1,2);
        for(int i=0;i<n;i++) for(int j=i;j<n;j++) { Rational r=xr[i][j].add(xr[j][i]).multiply(half),m=xi[i][j].subtract(xi[j][i]).multiply(half); xr[i][j]=r; xr[j][i]=r; xi[i][j]=m; xi[j][i]=m.negate(); }
        Rational[][] hr=arr(h[0]),hi=arr(h[1]);
        Rational[][][] x2=cmulR(xr,xi,xr,xi),xh=cmulR(xr,xi,hr,hi),hx=cmulR(hr,hi,xr,xi);
        for(int i=0;i<n;i++) x2[0][i][i]=x2[0][i][i].subtract(Rational.ONE);
        Rational[][] kr=new Rational[n][n],ki=new Rational[n][n],cr=new Rational[n][n],ci=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { kr[i][j]=xh[0][i][j].subtract(hx[0][i][j]); ki[i][j]=xh[1][i][j].subtract(hx[1][i][j]); cr[i][j]=xh[0][i][j].add(hx[0][i][j]).multiply(half); ci[i][j]=xh[1][i][j].add(hx[1][i][j]).multiply(half); }
        boolean cpos=exactHermitianInertia(new RationalMatrix(cr),new RationalMatrix(ci))[0]==n;
        Rational rF=sqrtUpper(frobSq(x2[0],x2[1])),eta=sqrtUpper(frobSq(kr,ki)).divide(delta.multiply(Rational.of(2))),eps=rF.add(eta.multiply(eta)).add(eta);
        int[] in=exactHermitianInertia(h[0],h[1]); int sig=in[0]-in[1]; Rational trX=Rational.ZERO; for(int i=0;i<n;i++) trX=trX.add(xr[i][i]);
        Rational nEps=eps.multiply(Rational.of(n)); boolean trOk=nEps.compareTo(Rational.ONE)<0 && abs(trX.subtract(Rational.of(sig))).compareTo(nEps)<=0;
        // exact candidate GW identity: gamma5 D + D gamma5 - D gamma5 D = -gamma5 (X^2-1), D = 1 + gamma5 X; gamma5 = +1 (spin a=0), -1 (a=1)
        int[] g5=new int[n]; for(int i=0;i<n;i++) g5[i]=((i/N)%2==0)?1:-1;
        Rational[][] dr=new Rational[n][n],di=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { dr[i][j]=xr[i][j].multiply(Rational.of(g5[i])).add(i==j?Rational.ONE:Rational.ZERO); di[i][j]=xi[i][j].multiply(Rational.of(g5[i])); }
        Rational[][] dgr=new Rational[n][n],dgi=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { dgr[i][j]=dr[i][j].multiply(Rational.of(g5[j])); dgi[i][j]=di[i][j].multiply(Rational.of(g5[j])); }
        Rational[][][] dgd=cmulR(dgr,dgi,dr,di); boolean gw=true,g5h=true;
        for(int i=0;i<n && gw;i++) for(int j=0;j<n && gw;j++) {
            Rational lr=dr[i][j].multiply(Rational.of(g5[i]+g5[j])).subtract(dgd[0][i][j]),li=di[i][j].multiply(Rational.of(g5[i]+g5[j])).subtract(dgd[1][i][j]);
            Rational rr=x2[0][i][j].multiply(Rational.of(-g5[i])),ri=x2[1][i][j].multiply(Rational.of(-g5[i]));
            gw=lr.equals(rr) && li.equals(ri);
            g5h&=dr[j][i].equals(dr[i][j].multiply(Rational.of(g5[i]*g5[j]))) && di[j][i].negate().equals(di[i][j].multiply(Rational.of(g5[i]*g5[j]))); }
        // locality
        int blk=2*N; Rational[] best=new Rational[6],bestF=new Rational[6]; Arrays.fill(best,Rational.ZERO); Arrays.fill(bestF,Rational.ZERO);
        for(int s=0;s<L*L;s++) for(int t=0;t<L*L;t++) { int dx=Math.abs(s/L-t/L),dy=Math.abs(s%L-t%L),d=Math.min(dx,L-dx)+Math.min(dy,L-dy); if(d>5) continue;
            Rational f=Rational.ZERO; for(int a=0;a<blk;a++) for(int b=0;b<blk;b++) { Rational p=xr[s*blk+a][t*blk+b],r2=xi[s*blk+a][t*blk+b]; f=f.add(p.multiply(p)).add(r2.multiply(r2)); }
            if(f.compareTo(bestF[d])>0) bestF[d]=f; }
        int dmax=0; for(int d=0;d<6;d++) if(bestF[d].signum()>0) dmax=d;
        for(int d=0;d<6;d++) best[d]=bestF[d].signum()>0?sqrtUpper(bestF[d]).add(eps):Rational.ZERO;
        Rational rho0=lam.add(delta).divide(lam.subtract(delta)),rho=Rational.ONE.add(rho0).multiply(half);
        Rational c=lam.multiply(lam).add(delta.multiply(delta)).multiply(half),hw=lam.multiply(lam).subtract(delta.multiply(delta)).multiply(half);
        Rational smin=c.subtract(hw.multiply(rho.add(Rational.ONE.divide(rho))).multiply(half)); Rational M=Rational.ONE.divide(sqrtLower(smin));
        Rational C0=lam.multiply(Rational.of(2)).multiply(M).divide(rho.subtract(Rational.ONE));
        Rational[] bound=new Rational[6]; boolean locOk=true;
        for(int d=0;d<6;d++) { bound[d]=d<2?Rational.ONE:C0.multiply(Rational.ONE.divide(rho).pow((d-2)/2)); if(bestF[d].signum()>0 && bound[d].compareTo(Rational.ONE)<0) locOk&=best[d].compareTo(bound[d])<=0; }
        Rational low=sqrtLower(bestF[dmax].divide(Rational.of(blk))).subtract(eps);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(L),Rational.of(n),delta,lam,eps,flag(cpos)},
            {Rational.of(sig),trX,flag(trOk),Rational.of(-sig/2),flag(gw),flag(g5h)},
            best,bound,
            {flag(locOk),rho,C0,low,flag(low.signum()>0),rho0}});
    }
    private static Rational abs(Rational r) { return r.signum()<0?r.negate():r; }

    // ---- exact d-dimensional Wilson-Dirac kernel (d = 2 reproduces the Session 18 kernel; d = 4 chiral basis) ----
    private static Rational[][][][] gammaMatrices(int d) {
        Rational z=Rational.ZERO,o=Rational.ONE,m=Rational.of(-1);
        if(d==2) return new Rational[][][][]{{{gq(z,z),gq(o,z)},{gq(o,z),gq(z,z)}},{{gq(z,z),gq(z,m)},{gq(z,o),gq(z,z)}}};
        Rational[][][][] sig={{{gq(z,z),gq(o,z)},{gq(o,z),gq(z,z)}},{{gq(z,z),gq(z,m)},{gq(z,o),gq(z,z)}},{{gq(o,z),gq(z,z)},{gq(z,z),gq(m,z)}}};
        Rational[][][][] g=new Rational[4][][][];
        for(int k=0;k<4;k++) { Rational[][][] a=new Rational[4][4][]; for(Rational[][] r:a) Arrays.fill(r,gq(z,z));
            for(int i=0;i<2;i++) for(int j=0;j<2;j++) { Rational[] up,dn;
                if(k<3) { Rational[] s=sig[k][i][j]; up=gmul(gq(z,m),s); dn=gmul(gq(z,o),s); } else { up=gq(i==j?o:z,z); dn=up; }
                a[i][2+j]=up; a[2+i][j]=dn; }
            g[k]=a; }
        return g;
    }
    private static RationalMatrix[] wilsonDiracKernelD(int[] dims,int N,Rational[][][][][] U,Rational m) {
        int d=dims.length,S=d==2?2:4,V=1; for(int L:dims) V*=L; int n=S*N*V;
        Rational[][][][] gam=gammaMatrices(d); int[] g5=d==2?new int[]{1,-1}:new int[]{1,1,-1,-1};
        Rational[][] re=new Rational[n][n],im=new Rational[n][n]; for(Rational[] r:re) Arrays.fill(r,Rational.ZERO); for(Rational[] r:im) Arrays.fill(r,Rational.ZERO);
        Rational half=Rational.of(1,2);
        for(int s=0;s<V;s++) {
            for(int a=0;a<S;a++) for(int c=0;c<N;c++) { int i=(s*S+a)*N+c; re[i][i]=re[i][i].add(Rational.of(d).subtract(m).multiply(Rational.of(g5[a]))); }
            int[] x=siteCoords(s,dims);
            for(int mu=0;mu<d;mu++) { int[] y=x.clone(); y[mu]=(y[mu]+1)%dims[mu]; int t=siteIndex(y,dims); Rational[][][] u=U[mu][s],ud=gmatAdj(u);
                for(int a=0;a<S;a++) for(int b=0;b<S;b++) {
                    Rational[] minus=gadd(gam[mu][a][b],gq(a==b?Rational.of(-1):Rational.ZERO,Rational.ZERO)),plus=gadd(gam[mu][a][b],gq(a==b?Rational.ONE:Rational.ZERO,Rational.ZERO));
                    Rational[] fwd=gq(minus[0].multiply(half).multiply(Rational.of(g5[a])),minus[1].multiply(half).multiply(Rational.of(g5[a])));
                    Rational[] bwd=gq(plus[0].multiply(half).multiply(Rational.of(-g5[a])),plus[1].multiply(half).multiply(Rational.of(-g5[a])));
                    if(fwd[0].signum()==0 && fwd[1].signum()==0 && bwd[0].signum()==0 && bwd[1].signum()==0) continue;
                    for(int c=0;c<N;c++) for(int e=0;e<N;e++) {
                        Rational[] f=gmul(fwd,u[c][e]); int i=(s*S+a)*N+c,j=(t*S+b)*N+e; re[i][j]=re[i][j].add(f[0]); im[i][j]=im[i][j].add(f[1]);
                        Rational[] w=gmul(bwd,ud[c][e]); int i2=(t*S+a)*N+c,j2=(s*S+b)*N+e; re[i2][j2]=re[i2][j2].add(w[0]); im[i2][j2]=im[i2][j2].add(w[1]); } } } }
        return new RationalMatrix[]{new RationalMatrix(re),new RationalMatrix(im)};
    }
    private static int[] siteCoords(int s,int[] dims) { int[] x=new int[dims.length]; for(int k=dims.length-1;k>=0;k--) { x[k]=s%dims[k]; s/=dims[k]; } return x; }
    private static int siteIndex(int[] x,int[] dims) { int s=0; for(int k=0;k<dims.length;k++) s=s*dims[k]+x[k]; return s; }
    /** Abelian exact flux field on an Lx x Ly torus: plaquettes w except the corner w^{1-Lx Ly}. Returns [mu][x*Ly+y]. */
    private static Rational[][][] fluxFieldRect(int Lx,int Ly,int Q) {
        Rational[] w=rationalUnitApprox(Q,(long)Lx*Ly,64); Rational[][][] f=new Rational[2][Lx*Ly][];
        for(int x=0;x<Lx;x++) for(int y=0;y<Ly;y++) { int s=x*Ly+y; f[0][s]=x==Lx-1?gpow(w,-(long)Lx*y):gq(Rational.ONE,Rational.ZERO); f[1][s]=gpow(w,x); }
        return f;
    }
    private static int planeCharge(int Lx,int Ly,Rational[][][] f) {
        List<Rational[]> p=new ArrayList<>();
        for(int x=0;x<Lx;x++) for(int y=0;y<Ly;y++) { int s=x*Ly+y,sx=((x+1)%Lx)*Ly+y,sy=x*Ly+(y+1)%Ly; p.add(gmul(gmul(f[0][s],f[1][sx]),gmul(gconj(f[0][sy]),gconj(f[1][s])))); }
        return exactWinding(p);
    }
    /** Task250/251 (P2 exact finite certificate; replaces the Session 18 floating-point 4D evidence): EXACT 4D overlap index on the
     * L0 x L1 x L2 x L3 periodic hypercubic torus (chiral gamma basis, gamma5 = gamma1 gamma2 gamma3 gamma4 = diag(1,1,-1,-1)), U(1) product
     * field with exact rational flux Q12 in the (0,1) planes and Q34 in the (2,3) planes.
     * Lemma T251.1 (P4): if U_0,U_1 depend only on (x0,x1), U_2,U_3 only on (x2,x3) (so all mixed plaquettes are exactly 1), the abelian
     * geometric charge q = (1/32 pi^2) sum_x eps F_{mu nu}(x) F_{rho sigma}(x+mu+nu) (principal plaquette angles) equals Q12 Q34 exactly:
     * the eight eps-terms of type F01 F23 factorise into (sum F01)(sum F23) = (2 pi Q12)(2 pi Q34). Under conjugation both plane charges
     * change sign, so q(conj U) = q(U) (C-even in 4D, contrast the C-odd 2D charge).
     * Rows: 0 [n, Q12 exact, Q34 exact, Q = Q12 Q34, flag all mixed plaquettes exactly 1, certified gap delta (0 if none found)];
     * 1 [Ind(U) = -sig H/2, n_0(H), flag Ind = -Q exact, Ind(conj U), flag Ind(conj U) = Ind(U), flag Q(conj U) = Q exact];
     * 2 [Ind(U^g) (random exact U(1) gauge transform), flag Ind(U^g) = Ind(U), L0, L1, L2, L3]. */
    public static RationalMatrix cdtOverlap4dExactIndexCertificate(int L0,int L1,int L2,int L3,int Q12,int Q34,int seed) {
        int[] dims={L0,L1,L2,L3}; for(int L:dims) if(L<2 || L>3) throw MathFailure.invalid("2<=L_mu<=3");
        if(Math.abs(Q12)>L0*L1/2 || Math.abs(Q34)>L2*L3/2) throw MathFailure.invalid("|Q12|<=L0 L1/2, |Q34|<=L2 L3/2");
        int V=L0*L1*L2*L3; Rational[][][] fa=fluxFieldRect(L0,L1,Q12),fb=fluxFieldRect(L2,L3,Q34);
        Rational[][][][][] U=new Rational[4][V][][][],Uc=new Rational[4][V][][][];
        for(int s=0;s<V;s++) { int[] x=siteCoords(s,dims); int pa=x[0]*L1+x[1],pb=x[2]*L3+x[3];
            Rational[][] links={fa[0][pa],fa[1][pa],fb[0][pb],fb[1][pb]};
            for(int mu=0;mu<4;mu++) { U[mu][s]=new Rational[][][]{{links[mu]}}; Uc[mu][s]=new Rational[][][]{{gconj(links[mu])}}; } }
        boolean mixed=true;
        for(int s=0;s<V && mixed;s++) for(int mu=0;mu<2;mu++) for(int nu=2;nu<4;nu++) { int[] x=siteCoords(s,dims),xm=x.clone(),xn=x.clone(); xm[mu]=(xm[mu]+1)%dims[mu]; xn[nu]=(xn[nu]+1)%dims[nu];
            Rational[] p=gmul(gmul(U[mu][s][0][0],U[nu][siteIndex(xm,dims)][0][0]),gmul(gconj(U[mu][siteIndex(xn,dims)][0][0]),gconj(U[nu][s][0][0])));
            mixed&=p[0].equals(Rational.ONE) && p[1].signum()==0; }
        int q12=planeCharge(L0,L1,fa),q34=planeCharge(L2,L3,fb),Q=q12*q34;
        Rational[][][] fac=new Rational[2][][],fbc=new Rational[2][][]; for(int k=0;k<2;k++) { fac[k]=new Rational[fa[k].length][]; fbc[k]=new Rational[fb[k].length][];
            for(int s=0;s<fa[k].length;s++) fac[k][s]=gconj(fa[k][s]); for(int s=0;s<fb[k].length;s++) fbc[k][s]=gconj(fb[k][s]); }
        int qc=planeCharge(L0,L1,fac)*planeCharge(L2,L3,fbc);
        RationalMatrix[] h=wilsonDiracKernelD(dims,1,U,Rational.ONE); int[] ind=hermitianOverlapIndex(h),indc=hermitianOverlapIndex(wilsonDiracKernelD(dims,1,Uc,Rational.ONE));
        Random rng=new Random(seed); Rational[][] g=new Rational[V][]; for(int s=0;s<V;s++) g[s]=unitPoint(Rational.of(rng.nextInt(9)-4,1+rng.nextInt(3)));
        Rational[][][][][] Ug=new Rational[4][V][][][];
        for(int s=0;s<V;s++) for(int mu=0;mu<4;mu++) { int[] x=siteCoords(s,dims); x[mu]=(x[mu]+1)%dims[mu]; Ug[mu][s]=new Rational[][][]{{gmul(gmul(g[s],U[mu][s][0][0]),gconj(g[siteIndex(x,dims)]))}}; }
        int indg=hermitianOverlapIndex(wilsonDiracKernelD(dims,1,Ug,Rational.ONE))[0];
        Rational gap=Rational.ZERO; for(int k=2;k<=5 && gap.signum()==0;k++) { Rational dl=Rational.of(1,1L<<k); if(exactGap(h,dl)) gap=dl; }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(h[0].rows()),Rational.of(q12),Rational.of(q34),Rational.of(Q),flag(mixed),gap},
            {Rational.of(ind[0]),Rational.of(ind[1]),flag(ind[0]==-Q && ind[1]==0),Rational.of(indc[0]),flag(indc[0]==ind[0]),flag(qc==Q)},
            {Rational.of(indg),flag(indg==ind[0]),Rational.of(L0),Rational.of(L1),Rational.of(L2),Rational.of(L3)}});
    }

    // ---- Task247: cubical periodic carrier versus its triangulated subdivision (Kaehler-Dirac comparison) ----
    private static RationalMatrix intMatrix(int r,int c,int[][] entries) { Rational[][] m=new Rational[r][c]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        for(int[] e:entries) m[e[0]][e[1]]=m[e[0]][e[1]].add(Rational.of(e[2])); return new RationalMatrix(m); }
    private static RationalMatrix kahlerDirac(RationalMatrix d0,RationalMatrix d1) {
        int v=d0.columns(),e=d0.rows(),f=d1.rows(),n=v+e+f; Rational[][] m=new Rational[n][n]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<e;i++) for(int j=0;j<v;j++) { m[v+i][j]=d0.get(i,j); m[j][v+i]=d0.get(i,j); }
        for(int i=0;i<f;i++) for(int j=0;j<e;j++) { m[v+e+i][v+j]=d1.get(i,j); m[v+j][v+e+i]=d1.get(i,j); }
        return new RationalMatrix(m);
    }
    /** Task247 (P4 + P2 exact certificate): the framed periodic square carrier used by the overlap operations versus the native-type simplicial
     * carrier obtained by cutting every square along its diagonal.
     * (i) The subdivision pull-back S^T: C^k(triangulated) -> C^k(cubical) (forget diagonals; sum the two triangles of a square) is an exact
     *     cochain map and induces isomorphisms on H^0,H^1,H^2 (both are the torus).
     * (ii) Lemma T247.1 (P4): if V is an isometry with V D_cub = D_simp V (D = d + d^T, Kaehler-Dirac), every eigenvalue of D_cub occurs in
     *     D_simp with at least its multiplicity (also for D^2). On the torus all D_cub^2 eigenvalues are the integers
     *     (2-2cos(2 pi j/L)) + (2-2cos(2 pi k/L)) when L in {2,3,4}; an exact integer mu with dim ker(D_cub^2 - mu) > dim ker(D_simp^2 - mu) is
     *     exhibited, so no isometric intertwiner of the unweighted Kaehler-Dirac operators exists (the carriers are not equivalent Dirac carriers).
     * (iii) Lemma T247.2 (P4): with the circumcentric (DEC) Hodge star of the right-isosceles subdivision, every diagonal has dual length 0, so
     *     the weighted vertex Laplacian d0^T W d0 equals the cubical Laplacian EXACTLY, but *_1 is singular: the DEC Kaehler-Dirac operator
     *     d + *^{-1} d^T * is undefined. The cubical operator is a degenerate limit of the simplicial one, not a restriction of it.
     * Rows: 0 [L, dim C(cubical) = 4L^2, dim C(simplicial) = 6L^2, flag cochain map, flag H^k isomorphisms k=0,1,2, sum of Betti numbers];
     * 1 [first integer mu in 0..8 with a multiplicity defect, dim ker(D_cub^2 - mu), dim ker(D_simp^2 - mu), flag defect found (no isometric intertwiner),
     *    flag DEC(w=0) vertex Laplacian = cubical and w=1 differs, flag dim ker D_cub = dim ker D_simp = sum of Betti numbers]. */
    public static RationalMatrix cubicalSimplicialKahlerDiracCertificate(int L) {
        if(L<2 || L>4) throw MathFailure.invalid("2<=L<=4");
        int V=L*L; List<int[]> c0=new ArrayList<>(),c1=new ArrayList<>(),s0=new ArrayList<>(),s1=new ArrayList<>();
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int v=x*L+y,vx=((x+1)%L)*L+y,vy=x*L+(y+1)%L,vxy=((x+1)%L)*L+(y+1)%L;
            for(List<int[]> d0:Arrays.asList(c0,s0)) { d0.add(new int[]{v,v,-1}); d0.add(new int[]{v,vx,1}); d0.add(new int[]{V+v,v,-1}); d0.add(new int[]{V+v,vy,1}); }
            s0.add(new int[]{2*V+v,v,-1}); s0.add(new int[]{2*V+v,vxy,1});
            // square: ex(v) + ey(vx) - ex(vy) - ey(v)
            c1.add(new int[]{v,v,1}); c1.add(new int[]{v,V+vx,1}); c1.add(new int[]{v,vy,-1}); c1.add(new int[]{v,V+v,-1});
            // lower triangle: ex(v) + ey(vx) - diag(v); upper: diag(v) - ex(vy) - ey(v)
            s1.add(new int[]{v,v,1}); s1.add(new int[]{v,V+vx,1}); s1.add(new int[]{v,2*V+v,-1});
            s1.add(new int[]{V+v,2*V+v,1}); s1.add(new int[]{V+v,vy,-1}); s1.add(new int[]{V+v,V+v,-1}); }
        RationalMatrix cd0=intMatrix(2*V,V,c0.toArray(new int[0][])),cd1=intMatrix(V,2*V,c1.toArray(new int[0][])),sd0=intMatrix(3*V,V,s0.toArray(new int[0][])),sd1=intMatrix(2*V,3*V,s1.toArray(new int[0][]));
        List<int[]> p1=new ArrayList<>(),p2=new ArrayList<>(); for(int i=0;i<2*V;i++) p1.add(new int[]{i,i,1}); for(int v=0;v<V;v++) { p2.add(new int[]{v,v,1}); p2.add(new int[]{v,V+v,1}); }
        RationalMatrix P0=RationalMatrix.identity(V),P1=intMatrix(2*V,3*V,p1.toArray(new int[0][])),P2=intMatrix(V,2*V,p2.toArray(new int[0][]));
        boolean complexes=cd1.multiply(cd0).isZero() && sd1.multiply(sd0).isZero();
        boolean chain=complexes && cd0.multiply(P0).equals(P1.multiply(sd0)) && cd1.multiply(P1).equals(P2.multiply(sd1));
        // cohomology isomorphism: rank(S^T Z^k_s + B^k_c) = dim Z^k_c for k = 0,1,2 (dimensions agree, so surjective => iso)
        RationalMatrix[] dc={cd0,cd1,null},ds={sd0,sd1,null},P={P0,P1,P2}; int[] dimc={V,2*V,V},dims={V,3*V,2*V}; boolean iso=true; int betti=0;
        for(int k=0;k<3;k++) { List<RationalVector> zs=ds[k]==null?basisVectors(dims[k]):ds[k].nullspace(); List<RationalVector> img=new ArrayList<>(); for(RationalVector z:zs) img.add(P[k].multiply(z));
            List<RationalVector> bc=new ArrayList<>(); if(k>0) for(int j=0;j<dc[k-1].columns();j++) bc.add(dc[k-1].multiply(unitVector(dc[k-1].columns(),j)));
            int zc=dc[k]==null?dimc[k]:dimc[k]-dc[k].rank(),bcr=k==0?0:dc[k-1].rank(),zsd=ds[k]==null?dims[k]:dims[k]-ds[k].rank(),bsr=k==0?0:ds[k-1].rank();
            iso&=rankOf(img,bc)==zc && zc-bcr==zsd-bsr; betti+=zc-bcr; }
        RationalMatrix Dc=kahlerDirac(cd0,cd1),Ds=kahlerDirac(sd0,sd1);
        RationalMatrix Dc2=Dc.multiply(Dc),Ds2=Ds.multiply(Ds); int mu=-1,mc=0,ms=0;
        for(int t=0;t<=8 && mu<0;t++) { int a=Dc2.subtract(RationalMatrix.identity(4*V).scale(Rational.of(t))).nullspace().size(),b=Ds2.subtract(RationalMatrix.identity(6*V).scale(Rational.of(t))).nullspace().size(); if(a>b) { mu=t; mc=a; ms=b; } }
        List<int[]> w0=new ArrayList<>(),w1=new ArrayList<>(); for(int i=0;i<3*V;i++) { w0.add(new int[]{i,i,i<2*V?1:0}); w1.add(new int[]{i,i,1}); }
        RationalMatrix lapc=cd0.transpose().multiply(cd0),lap0=sd0.transpose().multiply(intMatrix(3*V,3*V,w0.toArray(new int[0][]))).multiply(sd0),lap1=sd0.transpose().multiply(intMatrix(3*V,3*V,w1.toArray(new int[0][]))).multiply(sd0);
        int kc=Dc.nullspace().size(),ks=Ds.nullspace().size();
        return new RationalMatrix(new Rational[][]{
            {Rational.of(L),Rational.of(4*V),Rational.of(6*V),flag(chain),flag(iso),Rational.of(betti)},
            {Rational.of(mu),Rational.of(mc),Rational.of(ms),flag(mu>=0),flag(lap0.equals(lapc) && !lap1.equals(lapc)),flag(kc==ks && kc==betti)}});
    }
    private static List<RationalVector> basisVectors(int n) { List<RationalVector> b=new ArrayList<>(); for(int i=0;i<n;i++) b.add(unitVector(n,i)); return b; }

    // ---- Tasks261-270: DA/O chiral module O^2_L + O^2_R, anomaly variety, global quotient, Higgs/Yukawa intertwiners ----
    private static Rational[][][] gzeroM(int n) { Rational[][][] m=new Rational[n][n][]; for(Rational[][] r:m) Arrays.fill(r,gq(Rational.ZERO,Rational.ZERO)); return m; }
    private static Rational[][][] gscaleM(Rational[][][] a,Rational[] c) { int n=a.length; Rational[][][] b=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) b[i][j]=gmul(c,a[i][j]); return b; }
    private static Rational[][][] gaddM(Rational[][][] a,Rational[][][] b) { int n=a.length; Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=gadd(a[i][j],b[i][j]); return c; }
    private static Rational[] gtrace(Rational[][][] a) { Rational[] t=gq(Rational.ZERO,Rational.ZERO); for(int i=0;i<a.length;i++) t=gadd(t,a[i][i]); return t; }
    private static Rational[][][] gmulRect(Rational[][][] a,Rational[][][] b) { int r=a.length,k=b.length,c=b[0].length; Rational[][][] o=new Rational[r][c][];
        for(int i=0;i<r;i++) for(int j=0;j<c;j++) { Rational[] s=gq(Rational.ZERO,Rational.ZERO); for(int t=0;t<k;t++) if(a[i][t][0].signum()!=0 || a[i][t][1].signum()!=0) s=gadd(s,gmul(a[i][t],b[t][j])); o[i][j]=s; } return o; }
    private static Rational[][][] kronM(Rational[][][] a,Rational[][][] b) { int n=a.length,m=b.length; Rational[][][] c=new Rational[n*m][n*m][];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<m;k++) for(int l=0;l<m;l++) c[i*m+k][j*m+l]=gmul(a[i][j],b[k][l]); return c; }
    /** Complex dimension of Hom_g(A,B) = {X : rho_B(a) X = X rho_A(a) for all generators a}, by successive exact real nullspaces. */
    public static int complexHomDimension(List<Rational[][][]> ga,List<Rational[][][]> gb) { return homBasis(ga,gb).size()/2; }
    private static List<Rational[][][]> homBasis(List<Rational[][][]> ga,List<Rational[][][]> gb) {
        int na=ga.get(0).length,nb=gb.get(0).length,m=2*na*nb; List<Rational[][][]> basis=new ArrayList<>();
        for(int i=0;i<nb;i++) for(int j=0;j<na;j++) for(int p=0;p<2;p++) { Rational[][][] x=new Rational[nb][na][]; for(Rational[][] r:x) Arrays.fill(r,gq(Rational.ZERO,Rational.ZERO)); x[i][j]=p==0?gq(Rational.ONE,Rational.ZERO):gq(Rational.ZERO,Rational.ONE); basis.add(x); }
        for(int g=0;g<ga.size() && !basis.isEmpty();g++) {
            Rational[][] eq=new Rational[m][basis.size()];
            for(int c=0;c<basis.size();c++) { Rational[][][] x=basis.get(c),e1=gmulRect(gb.get(g),x),e2=gmulRect(x,ga.get(g));
                for(int i=0;i<nb;i++) for(int j=0;j<na;j++) { Rational[] d=gadd(e1[i][j],gq(e2[i][j][0].negate(),e2[i][j][1].negate())); eq[2*(i*na+j)][c]=d[0]; eq[2*(i*na+j)+1][c]=d[1]; } }
            List<RationalVector> ns=new RationalMatrix(eq).nullspace(); List<Rational[][][]> nbasis=new ArrayList<>();
            for(RationalVector v:ns) { Rational[][][] x=new Rational[nb][na][]; for(Rational[][] r:x) Arrays.fill(r,gq(Rational.ZERO,Rational.ZERO));
                for(int c=0;c<basis.size();c++) if(v.get(c).signum()!=0) { Rational[][][] b=basis.get(c); for(int i=0;i<nb;i++) for(int j=0;j<na;j++) x[i][j]=gadd(x[i][j],gq(b[i][j][0].multiply(v.get(c)),b[i][j][1].multiply(v.get(c)))); }
                nbasis.add(x); }
            basis=nbasis; }
        return basis;
    }
    private static final int[] SEC_COL={1,0,1,1,0,0},SEC_DBL={1,1,0,0,0,0},SEC_CHI={1,1,-1,-1,-1,-1};   // sectors Q, L, u_R, d_R, nu_R, e_R
    /** Sector of module index (L: k*2+alpha; R: 8 + k*2+alpha, k = 0 singlet, 1..3 colour). */
    private static int chiralSector(int idx) { boolean left=idx<8; int r=idx%8,k=r/2,al=r%2; if(left) return k==0?1:0; if(k==0) return al==0?4:5; return al==0?2:3; }
    /** LEGACY FINITE CENSUS: kernel inside Z3 x Z2 x mu6 after subset-dependent primitive normalization.
     * Not a general continuous group kernel (especially when charges vanish or factors act trivially).
     * For a fixed lattice and all sector removals use sixSectorContinuousKernel (T722). */
    public static int globalQuotientOrder(Rational[] y,boolean[] present) {
        java.math.BigInteger D=java.math.BigInteger.ONE; for(int s=0;s<6;s++) if(present[s]) { java.math.BigInteger d=y[s].denominator(); D=D.divide(D.gcd(d)).multiply(d); }
        long[] yi=new long[6]; java.math.BigInteger g=java.math.BigInteger.ZERO; for(int s=0;s<6;s++) if(present[s]) { yi[s]=y[s].multiply(Rational.of(D)).numerator().longValue(); g=g.gcd(java.math.BigInteger.valueOf(yi[s])); }
        if(g.signum()==0) g=java.math.BigInteger.ONE; int count=0;
        for(int k=0;k<3;k++) for(int l=0;l<2;l++) for(int j=0;j<6;j++) { boolean triv=true;
            for(int s=0;s<6 && triv;s++) if(present[s]) { Rational ph=Rational.of(k*SEC_COL[s],3).add(Rational.of(l*SEC_DBL[s],2)).add(Rational.of(j*(yi[s]/g.longValue()),6)); triv=ph.denominator().equals(java.math.BigInteger.ONE); }
            if(triv) count++; }
        return count;
    }
    /** Task261-270 (DA/O only; P4 theorems with P5 exact certificates; CONDITIONAL on the stated module, not a derivation of it).
     * Native input: the octonion product, colour su(3) = Stab_{g2}(e7), and the complex structure J = L_{e7} (J^2 = -1 by alternativity,
     * [J,su(3)] = 0 because D(e7 x) = e7 D(x) for D(e7) = 0).
     * T262 (minimal lepton-doublet extension, P4): by T173.2 a colour-singlet su(2) doublet needs >= 4 real su(3)-singlets; O^2 = O (x) R^2
     * = (so(8) - g2) + R^2 has exactly 4, and the commutant of su(3) + J on O^2 is u(2)_colour + u(2)_singlet (computed below), so an su(2)
     * acting as a doublet on BOTH sectors exists and is unique up to conjugation (the diagonal one). The multiplicity R^2 is the same one
     * present in so(8) - g2 = L_{ImO} + R_{ImO}; promoting Im O to O adds exactly the two real units. It is a minimal extension, not derived.
     * Chiral module (explicit choice): V = O^2_L + O^2_R with su(2) acting on O^2_L only (variant 0), or with nu_R removed (variant 1).
     * T263/T264 (P4): the most general u(1) commuting with su(3) + su(2) is Y = (y_Q, y_L, y_u, y_d, y_nu, y_e) up to conjugation; the three
     * linear anomaly identities tr(gamma C3 Y) = tr(gamma C2 Y) = tr(gamma Y) = 0 leave a 3-plane (2-plane without nu_R) on which
     * tr(gamma Y^3) = 18 y_Q (y_e - y_d + 4 y_Q)(y_e + y_d + 2 y_Q)  [variant 1: 18 y_Q (4 y_Q - y_d)(2 y_Q + y_d)], certified on a
     * unisolvent point set. Hence the anomaly-free variety is {y_Q = 0} u span(Y_SM, B-L) u (its e<->nu relabelling); Y_SM is the unique
     * (up to scale) point of span(Y_SM, B-L) with y_nu = 0, and without nu_R it is unique up to scale and u<->d relabelling.
     * The global kernel is Z6 for Y_SM. T266/T267/T268: no gauge-invariant bare mass Hom_g(L,R) = 0; the colour-singlet scalars with
     * nonzero Yukawa intertwiners L (x) Phi -> R are exactly (1,2)_{+1/2} (u, nu channels) and (1,2)_{-1/2} = conj (d, e channels).
     * T269: the stabiliser of any nonzero vev in su(2)+u(1) is one-dimensional, Q = T3 + Y, with charges {-1,-1/3,0,2/3}.
     * T270: finite spectral-action moments tr D_phi^2, tr D_phi^4 are exactly invariant under the gauge action on phi.
     * Rows: 0 [dim End commutant of su3+J on O^2, compact part, derived part, dim End commutant of su3 alone on O^2, its compact part, flag J^2=-1 and [J,su3]=0];
     * 1 [complex dim L, complex dim R, # colour-singlet su(2) doublets in L, flag complex su3 anti-Hermitian, flag all SU(3)^3 and SU(2)^3 traces vanish, # Weyl doublets (Witten parity)];
     * 2 [dim of the linear-anomaly solution space, flag cubic factorisation certified, kappa, flag Y_SM anomaly-free, flag B-L anomaly-free, flag Y_SM unique (selection rule)];
     * 3 [Z-kernel order for Y_SM, Z-kernel order for B-L, dim Hom_g(L,R), dim Hom_g(L (x) (1,2)_{1/2}, R), dim Hom_g(L (x) (1,2)_{-1/2}, R), # nonzero colour-singlet scalar types in the scan];
     * 4 [stabiliser dimension, flag charge set {-1,-1/3,0,2/3}, tr D^2(phi), flag tr D^2 gauge invariant, tr D^4(phi), flag tr D^4 gauge invariant]. */
    public static RationalMatrix octonionChiralModuleCertificate(int variant) {
        if(variant<0 || variant>1) throw MathFailure.invalid("variant 0 (with nu_R) or 1 (without nu_R)");
        CCDRFinitePath.AlgebraicRoute rt=CCDRFinitePath.AlgebraicRoute.DAO;
        List<RationalMatrix> g2=octonionDerivations(),su3=new ArrayList<>();
        Rational[][] eq=new Rational[8][g2.size()]; for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,7);
        for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(8); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); su3.add(s); }
        Rational[][] jm=new Rational[8][8]; for(int k=0;k<8;k++) { RationalVector c=carrierProduct(rt,unitVector(8,7),unitVector(8,k)); for(int i=0;i<8;i++) jm[i][k]=c.get(i); }
        RationalMatrix J=new RationalMatrix(jm); boolean jok=J.multiply(J).add(RationalMatrix.identity(8)).isZero(); for(RationalMatrix s:su3) jok&=s.multiply(J).equals(J.multiply(s));
        // commutants on O^2
        List<RationalMatrix> tSu3=new ArrayList<>(),tAll=new ArrayList<>(); for(RationalMatrix s:su3) tSu3.add(blockDiag2(s)); tAll.addAll(tSu3); tAll.add(blockDiag2(J));
        List<RationalMatrix> gl=new ArrayList<>(),so=new ArrayList<>();
        for(int i=0;i<16;i++) for(int j=0;j<16;j++) { Rational[][] m=new Rational[16][16]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[i][j]=Rational.ONE; gl.add(new RationalMatrix(m)); }
        for(int i=0;i<16;i++) for(int j=i+1;j<16;j++) { Rational[][] m=new Rational[16][16]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO); m[i][j]=Rational.ONE; m[j][i]=Rational.of(-1); so.add(new RationalMatrix(m)); }
        List<RationalMatrix> endAll=linearCentraliser(gl,tAll),cmpAll=linearCentraliser(so,tAll),endSu3=linearCentraliser(gl,tSu3),cmpSu3=linearCentraliser(so,tSu3);
        List<RationalVector> br=new ArrayList<>(); for(int a=0;a<cmpAll.size();a++) for(int b=a+1;b<cmpAll.size();b++) { RationalMatrix x=cmpAll.get(a).multiply(cmpAll.get(b)).subtract(cmpAll.get(b).multiply(cmpAll.get(a))); if(!x.isZero()) br.add(flatten(x)); }
        int derived=br.isEmpty()?0:rankOf(br,null);
        // complex basis b_k, J b_k from standard vectors (b_0 = e_0 is the su(3) singlet direction)
        List<Integer> chosen=new ArrayList<>(); List<RationalVector> span=new ArrayList<>();
        for(int i=0;i<8 && chosen.size()<4;i++) { List<RationalVector> trial=new ArrayList<>(span); trial.add(unitVector(8,i)); trial.add(J.multiply(unitVector(8,i)));
            if(rankOf(trial,null)==span.size()+2) { chosen.add(i); span=trial; } }
        Rational[][] bm=new Rational[8][8]; for(int k=0;k<4;k++) { RationalVector b=unitVector(8,chosen.get(k)),jb=J.multiply(b); for(int i=0;i<8;i++) { bm[i][2*k]=b.get(i); bm[i][2*k+1]=jb.get(i); } }
        RationalMatrix B=new RationalMatrix(bm),Bi=B.inverse();
        List<Rational[][][]> t3=new ArrayList<>(); boolean antiH=true;
        for(RationalMatrix s:su3) { RationalMatrix c=Bi.multiply(s).multiply(B); Rational[][][] t=new Rational[4][4][]; for(int j=0;j<4;j++) for(int k=0;k<4;k++) t[j][k]=gq(c.get(2*j,2*k),c.get(2*j+1,2*k));
            Rational[][][] ad=gmatAdj(t); for(int j=0;j<4;j++) for(int k=0;k<4;k++) antiH&=ad[j][k][0].equals(t[j][k][0].negate()) && ad[j][k][1].equals(t[j][k][1].negate()); t3.add(t); }
        // module V = L (8) + R (8 or 7): index list of retained R positions
        List<Integer> idx=new ArrayList<>(); for(int i=0;i<16;i++) if(!(variant==1 && i==8)) idx.add(i); int n=idx.size();
        boolean[] present={true,true,true,true,variant==0,true};
        Rational[] I2r=new Rational[]{Rational.ONE,Rational.ZERO};
        List<Rational[][][]> gSu3=new ArrayList<>(),gSu2=new ArrayList<>(),gSu3L=new ArrayList<>(),gSu3R=new ArrayList<>(),gSu2L=new ArrayList<>(),gSu2R=new ArrayList<>();
        Rational[][][][] pauli=pauliHalfI();
        for(Rational[][][] t:t3) { Rational[][][] full=kronM(t,gmatId(2)); gSu3.add(restrictModule(full,full,idx)); gSu3L.add(full); gSu3R.add(restrictR(full,variant)); }
        for(Rational[][][] p:pauli) { Rational[][][] full=kronM(gmatId(4),p); gSu2.add(restrictModule(full,null,idx)); gSu2L.add(full); gSu2R.add(gzeroM(variant==0?8:7)); }
        Rational[][][] gam=gzeroM(n); for(int a=0;a<n;a++) gam[a][a]=gq(Rational.of(idx.get(a)<8?1:-1),Rational.ZERO);
        // invariant Casimirs: C3 = sum G^{-1}_{ab} T_a T_b with G_ab = Re tr(T_a T_b) on C^4; C2 = sum (i sigma/2)^2
        int k3=t3.size(); Rational[][] G=new Rational[k3][k3]; for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) G[a][b]=gtrace(gmatMul(t3.get(a),t3.get(b)))[0];
        RationalMatrix Gi=new RationalMatrix(G).inverse(); Rational[][][] C3=gzeroM(n),C2=gzeroM(n);
        for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) if(Gi.get(a,b).signum()!=0) C3=gaddM(C3,gscaleM(gmatMul(gSu3.get(a),gSu3.get(b)),gq(Gi.get(a,b),Rational.ZERO)));
        for(Rational[][][] p:gSu2) C2=gaddM(C2,gmatMul(p,p));
        Rational[] c33=new Rational[6],c22=new Rational[6],cg=new Rational[6]; Arrays.fill(c33,Rational.ZERO); Arrays.fill(c22,Rational.ZERO); Arrays.fill(cg,Rational.ZERO);
        Rational[][][] gC3=gmatMul(gam,C3),gC2=gmatMul(gam,C2);
        for(int a=0;a<n;a++) { int s=chiralSector(idx.get(a)); c33[s]=c33[s].add(gC3[a][a][0]); c22[s]=c22[s].add(gC2[a][a][0]); cg[s]=cg[s].add(gam[a][a][0]); }
        boolean cubicNA=true;
        for(int a=0;a<k3 && cubicNA;a++) for(int b=0;b<k3 && cubicNA;b++) for(int c=b;c<k3 && cubicNA;c++) { Rational[][][] bc=gaddM(gmatMul(gSu3.get(b),gSu3.get(c)),gmatMul(gSu3.get(c),gSu3.get(b))); Rational[] tr=gtrace(gmatMul(gam,gmatMul(gSu3.get(a),bc))); cubicNA=tr[0].signum()==0 && tr[1].signum()==0; }
        for(int a=0;a<3;a++) for(int b=0;b<3;b++) for(int c=0;c<3;c++) { Rational[][][] bc=gaddM(gmatMul(gSu2.get(b),gSu2.get(c)),gmatMul(gSu2.get(c),gSu2.get(b))); Rational[] tr=gtrace(gmatMul(gam,gmatMul(gSu2.get(a),bc))); cubicNA&=tr[0].signum()==0 && tr[1].signum()==0; }
        // linear anomaly system on present sectors
        List<Integer> secs=new ArrayList<>(); for(int s=0;s<6;s++) if(present[s]) secs.add(s);
        Rational[][] lin=new Rational[3][secs.size()]; for(int j=0;j<secs.size();j++) { int s=secs.get(j); lin[0][j]=c33[s]; lin[1][j]=c22[s]; lin[2][j]=cg[s]; }
        List<RationalVector> ns=new RationalMatrix(lin).nullspace(); int nd=ns.size();
        java.util.function.Function<Rational[],Rational[]> toY=t->{ Rational[] y=new Rational[6]; Arrays.fill(y,Rational.ZERO); for(int b=0;b<nd;b++) for(int j=0;j<secs.size();j++) y[secs.get(j)]=y[secs.get(j)].add(ns.get(b).get(j).multiply(t[b])); return y; };
        java.util.function.Function<Rational[],Rational> cubic=y->{ Rational c=Rational.ZERO; for(int s=0;s<6;s++) if(present[s]) c=c.add(cg[s].multiply(y[s].pow(3))); return c; };
        java.util.function.Function<Rational[],Rational> prod=y->variant==0
            ?y[0].multiply(y[5].subtract(y[3]).add(y[0].multiply(Rational.of(4)))).multiply(y[5].add(y[3]).add(y[0].multiply(Rational.of(2))))
            :y[0].multiply(y[0].multiply(Rational.of(4)).subtract(y[3])).multiply(y[0].multiply(Rational.of(2)).add(y[3]));
        // unisolvent points for homogeneous forms of degree 3 in nd variables: nonnegative integer points with coordinate sum 3
        List<Rational[]> pts=new ArrayList<>(); for(int a=0;a<=3;a++) for(int b=0;a+b<=3;b++) { if(nd==2) { if(a+b==3) pts.add(new Rational[]{Rational.of(a),Rational.of(b)}); } else pts.add(new Rational[]{Rational.of(a),Rational.of(b),Rational.of(3-a-b)}); }
        Rational kappa=null; boolean fact=nd==(variant==0?3:2);
        for(Rational[] t:pts) { Rational[] y=toY.apply(t); Rational p=prod.apply(y),c=cubic.apply(y); if(kappa==null && p.signum()!=0) kappa=c.divide(p); }
        if(kappa==null) fact=false; else for(Rational[] t:pts) { Rational[] y=toY.apply(t); fact&=cubic.apply(y).equals(kappa.multiply(prod.apply(y))); }
        Rational[] ySM={Rational.of(1,6),Rational.of(-1,2),Rational.of(2,3),Rational.of(-1,3),Rational.ZERO,Rational.of(-1)},yBL={Rational.of(1,3),Rational.of(-1),Rational.of(1,3),Rational.of(1,3),Rational.of(-1),Rational.of(-1)};
        java.util.function.Function<Rational[],Boolean> free=y->{ Rational a=Rational.ZERO,b=Rational.ZERO,c=Rational.ZERO;
            for(int s=0;s<6;s++) if(present[s]) { a=a.add(c33[s].multiply(y[s])); b=b.add(c22[s].multiply(y[s])); c=c.add(cg[s].multiply(y[s])); }
            return a.signum()==0 && b.signum()==0 && c.signum()==0 && cubic.apply(y).signum()==0; };
        // selection: variant 0 -> {l2 = 0, y_nu = 0} is spanned by Y_SM; variant 1 -> {2 y_Q + y_d = 0} spanned by Y_SM
        Rational[][] sel=new Rational[variant==0?2:1][nd];
        for(int b=0;b<nd;b++) { Rational[] e=new Rational[nd]; Arrays.fill(e,Rational.ZERO); e[b]=Rational.ONE; Rational[] y=toY.apply(e);
            if(variant==0) { sel[0][b]=y[5].subtract(y[3]).add(y[0].multiply(Rational.of(4))); sel[1][b]=y[4]; } else sel[0][b]=y[0].multiply(Rational.of(2)).add(y[3]); }
        List<RationalVector> sv=new RationalMatrix(sel).nullspace(); boolean unique=sv.size()==1;
        if(unique) { Rational[] t=new Rational[nd]; for(int b=0;b<nd;b++) t[b]=sv.get(0).get(b); Rational[] y=toY.apply(t); Rational r=y[0].divide(ySM[0]); for(int s=0;s<6;s++) if(present[s]) unique&=y[s].equals(ySM[s].multiply(r)); }
        int zSM=globalQuotientOrder(ySM,present),zBL=globalQuotientOrder(yBL,present);
        // representations with Y = Y_SM for the intertwiner computations
        Rational[][][] yL=gzeroM(8),yR=gzeroM(variant==0?8:7);
        for(int i=0;i<8;i++) yL[i][i]=gq(Rational.ZERO,ySM[chiralSector(i)]);
        List<Integer> ridx=new ArrayList<>(); for(int i=8;i<16;i++) if(!(variant==1 && i==8)) ridx.add(i);
        for(int a=0;a<ridx.size();a++) yR[a][a]=gq(Rational.ZERO,ySM[chiralSector(ridx.get(a))]);
        List<Rational[][][]> repL=new ArrayList<>(gSu3L),repR=new ArrayList<>(gSu3R); repL.addAll(gSu2L); repR.addAll(gSu2R); repL.add(yL); repR.add(yR);
        int homLR=complexHomDimension(reorderYFirst(repL),reorderYFirst(repR));
        int homPlus=complexHomDimension(reorderYFirst(tensorScalar(repL,true,Rational.of(1,2))),reorderYFirst(repR)),homMinus=complexHomDimension(reorderYFirst(tensorScalar(repL,true,Rational.of(-1,2))),reorderYFirst(repR));
        int nonzeroTypes=0; Rational[] scan={Rational.of(-1),Rational.of(-1,2),Rational.of(-1,3),Rational.of(-1,6),Rational.ZERO,Rational.of(1,6),Rational.of(1,3),Rational.of(1,2),Rational.of(2,3),Rational.ONE};
        for(boolean dbl:new boolean[]{false,true}) for(Rational yp:scan) if(complexHomDimension(reorderYFirst(tensorScalar(repL,dbl,yp)),reorderYFirst(repR))>0) nonzeroTypes++;
        // T269 stabiliser of phi0 = (0,1) in su(2)+u(1) acting on (1,2)_{1/2}
        Rational[][][][] gens={pauli[0],pauli[1],pauli[2],gscaleM(gmatId(2),gq(Rational.ZERO,Rational.of(1,2)))};
        Rational[][] st=new Rational[4][4]; for(int j=0;j<4;j++) for(int r=0;r<2;r++) { Rational[] v=gens[j][r][1]; st[2*r][j]=v[0]; st[2*r+1][j]=v[1]; }
        List<RationalVector> stab=new RationalMatrix(st).nullspace(); boolean charges=false;
        if(stab.size()==1) { RationalVector c=stab.get(0); Rational[] q=new Rational[n]; Rational norm=null; Set<Rational> set=new TreeSet<>();
            for(int a=0;a<n;a++) { int i=idx.get(a),s=chiralSector(i); Rational t3v=(i<8)?((i%2==0)?Rational.of(1,2):Rational.of(-1,2)):Rational.ZERO;
                q[a]=c.get(2).multiply(t3v).add(c.get(3).multiply(ySM[s])); if(i==8+1) norm=q[a]; }
            for(int a=0;a<n;a++) set.add(q[a].divide(norm).negate());
            charges=set.equals(new TreeSet<>(Arrays.asList(Rational.of(-1),Rational.of(-1,3),Rational.ZERO,Rational.of(2,3)))); }
        // T270 finite spectral-action moments with Yukawa intertwiners
        List<Rational[][][]> xp=homBasis(reorderYFirst(tensorScalar(repL,true,Rational.of(1,2))),reorderYFirst(repR)),xm=homBasis(reorderYFirst(tensorScalar(repL,true,Rational.of(-1,2))),reorderYFirst(repR));
        Rational[] phi={Rational.of(1,2),Rational.of(1,3)},phi2={Rational.of(1,4),Rational.ZERO}; Rational[][] ph={phi,phi2};
        Rational[][][] gsu2=rationalSu2(Rational.of(1,2),Rational.of(-1,3),Rational.of(2,5)); Rational[] z=unitPoint(Rational.of(2,7));
        Rational[][] phg=new Rational[2][]; for(int r=0;r<2;r++) phg[r]=gmul(z,gadd(gmul(gsu2[r][0],ph[0]),gmul(gsu2[r][1],ph[1])));
        Rational[][] mom1=yukawaMoments(xp,xm,ph),mom2=yukawaMoments(xp,xm,phg);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(endAll.size()),Rational.of(cmpAll.size()),Rational.of(derived),Rational.of(endSu3.size()),Rational.of(cmpSu3.size()),flag(jok)},
            {Rational.of(8),Rational.of(variant==0?8:7),Rational.ONE,flag(antiH),flag(cubicNA),Rational.of(4)},
            {Rational.of(nd),flag(fact),kappa==null?Rational.ZERO:kappa,flag(free.apply(ySM)),flag(free.apply(yBL)),flag(unique)},
            {Rational.of(zSM),Rational.of(zBL),Rational.of(homLR),Rational.of(homPlus),Rational.of(homMinus),Rational.of(nonzeroTypes)},
            {Rational.of(stab.size()),flag(charges),mom1[0][0],flag(mom1[0][0].equals(mom2[0][0])),mom1[1][0],flag(mom1[1][0].equals(mom2[1][0]))}});
    }
    private static RationalMatrix blockDiag2(RationalMatrix a) { int n=a.rows(); Rational[][] m=new Rational[2*n][2*n]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int c=0;c<2;c++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[c*n+i][c*n+j]=a.get(i,j); return new RationalMatrix(m); }
    private static Rational[][][][] pauliHalfI() { Rational z=Rational.ZERO,h=Rational.of(1,2),mh=Rational.of(-1,2);
        return new Rational[][][][]{{{gq(z,z),gq(z,h)},{gq(z,h),gq(z,z)}},{{gq(z,z),gq(h,z)},{gq(mh,z),gq(z,z)}},{{gq(z,h),gq(z,z)},{gq(z,z),gq(z,mh)}}}; }
    /** Embed L-acting (top block) and R-acting (bottom block) 8x8 operators into the retained module indices. */
    private static Rational[][][] restrictModule(Rational[][][] onL,Rational[][][] onR,List<Integer> idx) { int n=idx.size(); Rational[][][] m=gzeroM(n);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int i=idx.get(a),j=idx.get(b); if(i<8 && j<8) m[a][b]=onL[i][j]; else if(i>=8 && j>=8 && onR!=null) m[a][b]=onR[i-8][j-8]; } return m; }
    private static Rational[][][] restrictR(Rational[][][] full,int variant) { if(variant==0) return full; int n=7; Rational[][][] m=new Rational[n][n][]; for(int a=0;a<n;a++) for(int b=0;b<n;b++) m[a][b]=full[a+1][b+1]; return m; }
    private static List<Rational[][][]> reorderYFirst(List<Rational[][][]> g) { List<Rational[][][]> o=new ArrayList<>(); o.add(g.get(g.size()-1)); o.addAll(g.subList(0,g.size()-1)); return o; }
    /** Generators of L (x) Phi with Phi = (1,2)_y (doublet) or (1,1)_y; order su3 (8), su2 (3), Y. */
    private static List<Rational[][][]> tensorScalar(List<Rational[][][]> repL,boolean doublet,Rational y) {
        int m=doublet?2:1; Rational[][][][] p=pauliHalfI(); List<Rational[][][]> out=new ArrayList<>();
        for(int a=0;a<repL.size();a++) { Rational[][][] phiAct;
            if(a<8) phiAct=gzeroM(m); else if(a<11) phiAct=doublet?p[a-8]:gzeroM(1); else phiAct=gscaleM(gmatId(m),gq(Rational.ZERO,y));
            out.add(gaddM(kronM(repL.get(a),gmatId(m)),kronM(gmatId(repL.get(a).length),phiAct))); }
        return out;
    }
    /** tr(D^2)/2 = tr(M^* M) and tr(D^4)/2 = tr((M^* M)^2) for M(phi) = sum_c y_c X_c (1 (x) phi) + sum_c y'_c X'_c (1 (x) eps conj phi). */
    private static Rational[][] yukawaMoments(List<Rational[][][]> xp,List<Rational[][][]> xm,Rational[][] phi) {
        Rational[][] tilde={gconj(phi[1]),gconj(phi[0]).clone()}; tilde[1]=gq(tilde[1][0].negate(),tilde[1][1].negate());
        int nr=xp.isEmpty()?xm.get(0).length:xp.get(0).length,nl=8; Rational[][][] M=new Rational[nr][nl][]; for(Rational[][] r:M) Arrays.fill(r,gq(Rational.ZERO,Rational.ZERO));
        Rational[] coeff={Rational.of(1),Rational.of(2),Rational.of(3),Rational.of(1,2),Rational.of(-2,3)}; int c=0;
        for(List<Rational[][][]> xs:Arrays.asList(xp,xm)) { Rational[][] f=xs==xp?phi:tilde;
            for(Rational[][][] x:xs) { Rational w=coeff[c++%coeff.length];
                for(int i=0;i<nr;i++) for(int l=0;l<nl;l++) { Rational[] s=gq(Rational.ZERO,Rational.ZERO); for(int k=0;k<2;k++) s=gadd(s,gmul(x[i][l*2+k],f[k])); M[i][l]=gadd(M[i][l],gq(s[0].multiply(w),s[1].multiply(w))); } } }
        Rational[][][] Ma=new Rational[nl][nr][]; for(int i=0;i<nr;i++) for(int l=0;l<nl;l++) Ma[l][i]=gconj(M[i][l]);
        Rational[][][] mm=gmulRect(Ma,M); Rational t2=gtrace(mm)[0],t4=gtrace(gmatMul(mm,mm))[0];
        return new Rational[][]{{t2},{t4}};
    }

    // ===================== Session 20 (Tasks306-439): native simplicial CDT frame/spin Wilson-Dirac overlap (P1 Tasks314-330),
    // Wick-rotated isosceles Hodge star (Task326/327) =====================
    /** The closed (Euclidean, time-periodic) 2D CDT torus built from layer sizes with EXACTLY the strip rule of
     * FiniteCausalTriangulation.fromPeriodicLayers, plus the closing strip from the last layer to layer 0. Row k = {p,q,r,type} with
     * type 0 = up triangle (p,q bottom, r top), 1 = down triangle (p bottom, q,r top); (p,q,r) is counterclockwise in the frame below. */
    public static int[][] cdtTorusTriangles(int[] layers) {
        int T=layers.length; if(T<3) throw MathFailure.invalid("at least three layers are required for a closed simplicial CDT torus");
        int[] off=new int[T]; int V=0; for(int t=0;t<T;t++) { if(layers[t]<3) throw MathFailure.invalid("every spatial cycle needs >= 3 vertices"); off[t]=V; V+=layers[t]; }
        List<int[]> out=new ArrayList<>();
        for(int t=0;t<T;t++) { int m=layers[t],n=layers[(t+1)%T],i=0,j=0,ob=off[t],ot=off[(t+1)%T];
            while(i<m || j<n) { boolean adv=j==n || (i<m && (long)(i+1)*n<=(long)(j+1)*m);
                if(adv) { out.add(new int[]{ob+i%m,ob+(i+1)%m,ot+j%n,0}); i++; } else { out.add(new int[]{ob+i%m,ot+(j+1)%n,ot+j%n,1}); j++; } } }
        Map<Long,Integer> use=new HashMap<>();
        for(int[] tr:out) for(int a=0;a<3;a++) { long k=simpKey(tr[a],tr[(a+1)%3],V); use.merge(k,1,Integer::sum); }
        for(int c:use.values()) if(c!=2) throw MathFailure.invalid("layer sequence does not close to a simplicial torus");
        return out.toArray(new int[0][]);
    }
    private static long simpKey(int a,int b,int V) { return (long)Math.min(a,b)*V+Math.max(a,b); }
    /** Wick-rotated CDT shape: Pythagorean isosceles triangles (spatial base b, timelike legs l, height h). Shape 0: (6,5,4), alpha=l^2/b^2=25/36
     * (acute); shape 1: (8,5,3), alpha=25/64 (obtuse apex). Both have rational frame rotations AND rational spin (half-angle) lifts. */
    private static Rational[] simpShape(int shape) { if(shape==0) return new Rational[]{Rational.of(6),Rational.of(5),Rational.of(4)}; if(shape==1) return new Rational[]{Rational.of(8),Rational.of(5),Rational.of(3)}; throw MathFailure.invalid("shape 0 (6,5,4) or 1 (8,5,3)"); }
    /** Local orthonormal frame coordinates (Gaussian rationals) of the three vertices of every triangle: up (0,0),(b,0),(b/2,h); down (b/2,0),(b,h),(0,h). */
    private static Rational[][][] simpFrames(int[][] tr,Rational[] sh) {
        Rational b=sh[0],h=sh[2],hb=b.multiply(Rational.of(1,2)),z=Rational.ZERO; Rational[][][] c=new Rational[tr.length][][];
        for(int t=0;t<tr.length;t++) c[t]=tr[t][3]==0?new Rational[][]{gq(z,z),gq(b,z),gq(hb,h)}:new Rational[][]{gq(hb,z),gq(b,h),gq(z,h)};
        return c;
    }
    private static Rational[] gdiv(Rational[] a,Rational[] b) { Rational n=b[0].multiply(b[0]).add(b[1].multiply(b[1])); Rational[] p=gmul(a,gconj(b)); return gq(p[0].divide(n),p[1].divide(n)); }
    private static Rational[] gsub(Rational[] a,Rational[] b) { return gq(a[0].subtract(b[0]),a[1].subtract(b[1])); }
    /** Principal square root of a unit Gaussian rational R != -1 (real part > 0); fails if it is not Gaussian-rational. */
    private static Rational[] principalSpinLift(Rational[] r) {
        Rational c2=Rational.ONE.add(r[0]).multiply(Rational.of(1,2)); Rational c=rationalSqrt(c2);
        if(c==null || c.signum()==0) throw MathFailure.invalid("frame rotation has no Gaussian-rational principal spin lift");
        return gq(c,r[1].divide(c.multiply(Rational.of(2))));
    }
    /** Neighbour data nb[t][k] = {t', slot of edge start P in t, slot of edge end Q in t} for edge k=(slot k -> slot k+1) (counterclockwise in t). */
    private static int[][][] simpNeighbours(int[][] tr,int V) {
        Map<Long,List<int[]>> m=new HashMap<>();
        for(int t=0;t<tr.length;t++) for(int k=0;k<3;k++) m.computeIfAbsent(simpKey(tr[t][k],tr[t][(k+1)%3],V),x->new ArrayList<>()).add(new int[]{t,k});
        int[][][] nb=new int[tr.length][3][];
        for(List<int[]> l:m.values()) { int[] a=l.get(0),b=l.get(1); nb[a[0]][a[1]]=new int[]{b[0],a[1],(a[1]+1)%3}; nb[b[0]][b[1]]=new int[]{a[0],b[1],(b[1]+1)%3}; }
        return nb;
    }
    private static int slotOf(int[] tri,int v) { for(int k=0;k<3;k++) if(tri[k]==v) return k; return -1; }
    /** Frame rotation R_{t t'} (frame t' -> frame t) of the unfolding isometry across the shared edge. */
    private static Rational[] simpTransport(int[][] tr,Rational[][][] c,int t,int tp,int ps,int qs) {
        int P=tr[t][ps],Q=tr[t][qs]; int pp=slotOf(tr[tp],P),qq=slotOf(tr[tp],Q);
        return gdiv(gsub(c[t][qs],c[t][ps]),gsub(c[tp][qq],c[tp][pp]));
    }
    /** H = gamma5 (D_W - m) on triangles: D_W psi_t = (1/2A) sum_e gamma.(l_e n_e) S_{tt'} U_{tt'} psi_t' + (r/2) sum_e (psi_t - S U psi_t'), r = 1,
     * gamma1 = sigma1, gamma2 = sigma2, gamma5 = sigma3, S = diag(conj s, s) with s^2 = R. Returns {Re, Im, naive Re, naive Im, Wilson Re, Wilson Im}. */
    private static RationalMatrix[] simpKernel(int[][] tr,int[][][] nb,Rational[][][] c,Rational[][][] spin,Rational[][][] link,Rational area,Rational m) {
        int nT=tr.length,n=2*nT; Rational[][][] M=new Rational[6][n][n]; for(Rational[][] a:M) for(Rational[] r:a) Arrays.fill(r,Rational.ZERO);
        Rational inv2A=Rational.ONE.divide(area.multiply(Rational.of(2))),half=Rational.of(1,2); int[] g5={1,-1};
        for(int t=0;t<nT;t++) for(int k=0;k<3;k++) { int tp=nb[t][k][0];
            Rational[] d=gsub(c[t][nb[t][k][2]],c[t][nb[t][k][1]]); Rational nx=d[1].multiply(inv2A),ny=d[0].negate().multiply(inv2A); // (l n)/(2A) = rot_{-90}(Q-P)/(2A)
            Rational[] s=spin[t][k],u=link[t][k]; Rational[][] S={gconj(s),s};
            Rational[][][] K={{gq(Rational.ZERO,Rational.ZERO),gq(nx,ny.negate())},{gq(nx,ny),gq(Rational.ZERO,Rational.ZERO)}};
            for(int a=0;a<2;a++) for(int b=0;b<2;b++) { Rational[] kv=gmul(gmul(K[a][b],S[b]),u); Rational[] wv=a==b?gmul(S[b],u):gq(Rational.ZERO,Rational.ZERO); wv=gq(wv[0].multiply(half).negate(),wv[1].multiply(half).negate());
                int i=2*t+a,j=2*tp+b; M[2][i][j]=M[2][i][j].add(kv[0]); M[3][i][j]=M[3][i][j].add(kv[1]); M[4][i][j]=M[4][i][j].add(wv[0]); M[5][i][j]=M[5][i][j].add(wv[1]); }
            for(int a=0;a<2;a++) M[4][2*t+a][2*t+a]=M[4][2*t+a][2*t+a].add(half); }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { int sg=g5[i%2]; Rational re=M[2][i][j].add(M[4][i][j]),im=M[3][i][j].add(M[5][i][j]); if(i==j) re=re.subtract(m);
            M[0][i][j]=sg>0?re:re.negate(); M[1][i][j]=sg>0?im:im.negate(); }
        RationalMatrix[] out=new RationalMatrix[6]; for(int k=0;k<6;k++) out[k]=new RationalMatrix(M[k]); return out;
    }
    /** Integer U(1) flux exponents on the primal edges: a tree flow with divergence 1 at every vertex except 1-V at vertex 0. */
    private static Map<Long,Integer> simpFlow(int[][] tr,int V) {
        List<List<Integer>> adj=new ArrayList<>(); for(int v=0;v<V;v++) adj.add(new ArrayList<>());
        Set<Long> seen=new HashSet<>(); for(int[] t:tr) for(int k=0;k<3;k++) { int a=t[k],b=t[(k+1)%3]; if(seen.add(simpKey(a,b,V))) { adj.get(a).add(b); adj.get(b).add(a); } }
        int[] par=new int[V]; Arrays.fill(par,-2); par[0]=-1; List<Integer> order=new ArrayList<>(); order.add(0);
        for(int i=0;i<order.size();i++) for(int y:adj.get(order.get(i))) if(par[y]==-2) { par[y]=order.get(i); order.add(y); }
        long[] sub=new long[V]; Arrays.fill(sub,1); sub[0]=1-V; Map<Long,Integer> flow=new HashMap<>();
        for(int i=order.size()-1;i>0;i--) { int x=order.get(i),p=par[x]; flow.put((long)x*V+p,(int)sub[x]); sub[p]+=sub[x]; }
        return flow;
    }
    private static int simpFlowOn(Map<Long,Integer> f,int P,int Q,int V) { return f.getOrDefault((long)P*V+Q,0)-f.getOrDefault((long)Q*V+P,0); }
    /** Counterclockwise cycle of triangles around every vertex (frame orientation): cyc[v] = {t_0, k_0, t_1, k_1, ...} with k the edge slot crossed. */
    private static int[][] simpVertexCycles(int[][] tr,int[][][] nb,int V) {
        int[] start=new int[V]; Arrays.fill(start,-1); for(int t=0;t<tr.length;t++) for(int k=0;k<3;k++) if(start[tr[t][k]]<0) start[tr[t][k]]=t;
        int[][] cyc=new int[V][];
        for(int v=0;v<V;v++) { List<Integer> l=new ArrayList<>(); int t=start[v];
            do { int i=slotOf(tr[t],v),k=(i+2)%3; l.add(t); l.add(k); t=nb[t][k][0]; } while(t!=start[v] && l.size()<4*tr.length);
            if(t!=start[v]) throw MathFailure.invalid("vertex link is not a cycle");
            cyc[v]=l.stream().mapToInt(Integer::intValue).toArray(); }
        return cyc;
    }
    /** GF(2) rank of 0/1 rows. */
    private static int gf2Rank(List<BitSet> rows) {
        List<BitSet> r=new ArrayList<>(); for(BitSet b:rows) r.add((BitSet)b.clone()); int rank=0;
        for(int col=0;;col++) { int maxCol=-1; for(BitSet b:r) maxCol=Math.max(maxCol,b.length()-1); if(col>maxCol) break;
            int p=-1; for(int i=rank;i<r.size();i++) if(r.get(i).get(col)) { p=i; break; } if(p<0) continue;
            Collections.swap(r,rank,p); for(int i=0;i<r.size();i++) if(i!=rank && r.get(i).get(col)) r.get(i).xor(r.get(rank)); rank++; }
        return rank;
    }
    /** Task314-330 (P2 exact finite certificate; P5 with JUnit/flow tests and the independent Python control): NATIVE SIMPLICIAL CDT
     * spinor Wilson-Dirac overlap with explicit frame (vielbein), Levi-Civita transport and spin lift on the closed time-periodic 2D CDT
     * torus whose strips are exactly the native fromPeriodicLayers strips. Carrier: spinors C^2 on triangles (one orthonormal frame per flat
     * Wick-rotated simplex). Frame rotation across an edge = unfolding isometry (exactly rational); spin connection = principal half-angle lift
     * (exactly Gaussian-rational for the Pythagorean shapes). Naive part = discrete Gauss formula (1/2A) sum_e l_e gamma.n_e S U (anti-Hermitian
     * for the area inner product); Wilson part (1/2) sum_e (1 - S U) (positive semidefinite); m = 1/2, r = 1. U(1) field with exact tree-flow fluxes.
     * Input: shape (0|1), Q, spin sector (0..3 genuine: bit0 = time-seam twist, bit1 = spatial-seam twist; 4 = single-edge sign flip = NON-genuine
     * graph-sign sector), seed, layer sizes (>= 3 layers, each >= 3).
     * Rows (width 8): 0 [V, #triangles, Q requested, Q exact (winding of counterclockwise vertex holonomies), min degree, max degree, sum_v (6-deg v), certified gap];
     * 1 [Ind = -sig(H)/2, n_0(H), flag Ind = -Q exact (Q from counterclockwise vertex loops; same sign law as the framed square torus), flag H Hermitian, flag naive part anti-Hermitian, flag Wilson part PSD (exact inertia), flag frame covariance, flag gauge covariance];
     * 2 [spin holonomy defects (#vertices whose spin holonomy != continuous lift s_a^{deg-6}) in the chosen sector, flag rotation holonomy = s_a^{2(deg-6)} at all vertices, dim H^1 genuine spin classes over GF(2), flag time/space twists independent nontrivial classes, flag cylinder strips = native FiniteCausalTriangulation.fromPeriodicLayers, Q exact(conj U), Ind(conj U), flag C law];
     * 3 [Wick shape b, l, h, alpha = l^2/b^2, circumcentric dual length of a spatial edge, of a timelike edge, flag Hodge star nondegenerate, flag positive]. */
    public static RationalMatrix cdtSimplicialFrameOverlapCertificate(int shape,int Q,int sector,int seed,int[] layers) {
        if(sector<0 || sector>4) throw MathFailure.invalid("sector 0..3 (genuine) or 4 (non-genuine single-edge flip)");
        int[][] tr=cdtTorusTriangles(layers); int V=0; for(int L:layers) V+=L; int nT=tr.length,T=layers.length;
        if(nT>64) throw MathFailure.invalid("at most 64 triangles in an exact certificate");
        if(Math.abs(Q)>V/2) throw MathFailure.invalid("|Q| <= V/2");
        Rational[] sh=simpShape(shape); Rational area=sh[0].multiply(sh[2]).multiply(Rational.of(1,2));
        Rational[][][] c=simpFrames(tr,sh); int[][][] nb=simpNeighbours(tr,V);
        int[] off=new int[T]; for(int t=1;t<T;t++) off[t]=off[t-1]+layers[t-1];
        Set<Long> twist=new HashSet<>();
        if(sector<4) { if((sector&1)!=0) for(int i=0;i<layers[0];i++) twist.add(simpKey(i,(i+1)%layers[0],V));
            if((sector&2)!=0) for(int t=0;t<T;t++) twist.add(simpKey(off[t],off[(t+1)%T],V)); }
        else twist.add(simpKey(0,1,V));
        Rational[][][] spin=new Rational[nT][3][],rot=new Rational[nT][3][],link=new Rational[nT][3][];
        Map<Long,Integer> flow=simpFlow(tr,V); Rational[] w=rationalUnitApprox(Q,V,64);
        for(int t=0;t<nT;t++) for(int k=0;k<3;k++) { int tp=nb[t][k][0]; Rational[] R=simpTransport(tr,c,t,tp,nb[t][k][1],nb[t][k][2]); rot[t][k]=R;
            Rational[] s=principalSpinLift(R); if(twist.contains(simpKey(tr[t][k],tr[t][(k+1)%3],V))) s=gq(s[0].negate(),s[1].negate()); spin[t][k]=s;
            link[t][k]=gpow(w,simpFlowOn(flow,tr[t][nb[t][k][1]],tr[t][nb[t][k][2]],V)); }
        Rational m=Rational.of(1,2); RationalMatrix[] h=simpKernel(tr,nb,c,spin,link,area,m); int n=2*nT;
        // exact charge from counterclockwise vertex holonomies
        int[][] cyc=simpVertexCycles(tr,nb,V); List<Rational[]> hol=new ArrayList<>(),holC=new ArrayList<>(); int dmin=99,dmax=0,sumDef=0,spinDef=0; boolean rotOk=true;
        Rational[] sa=null; for(int t=0;t<nT && sa==null;t++) for(int k=0;k<3;k++) if(!rot[t][k][1].equals(Rational.ZERO)) { Rational[] s=principalSpinLift(rot[t][k]); sa=s[1].signum()>0?s:gconj(s); break; }
        for(int v=0;v<V;v++) { Rational[] p=gq(Rational.ONE,Rational.ZERO),sp=p,rp=p; int deg=cyc[v].length/2; dmin=Math.min(dmin,deg); dmax=Math.max(dmax,deg); sumDef+=6-deg;
            for(int i=0;i<cyc[v].length;i+=2) { int t=cyc[v][i],k=cyc[v][i+1]; p=gmul(p,link[t][k]); sp=gmul(sp,spin[t][k]); rp=gmul(rp,rot[t][k]); }
            hol.add(p); holC.add(gconj(p)); Rational[] want=sa==null?gq(Rational.ONE,Rational.ZERO):gpow(sa,deg-6);
            if(!Arrays.equals(sp,want)) spinDef++; if(!Arrays.equals(rp,gmul(want,want))) rotOk=false; }
        int qe=exactWinding(hol),qc=exactWinding(holC);
        int[] in=exactHermitianInertia(h[0],h[1]); int ind=-(in[0]-in[1])/2; Rational gap=certifiedGap(new RationalMatrix[]{h[0],h[1]});
        boolean herm=true,anti=true; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { herm&=h[0].get(i,j).equals(h[0].get(j,i)) && h[1].get(i,j).equals(h[1].get(j,i).negate());
            anti&=h[2].get(i,j).equals(h[2].get(j,i).negate()) && h[3].get(i,j).equals(h[3].get(j,i)); }
        int[] wIn=exactHermitianInertia(h[4],h[5]); boolean psd=wIn[1]==0;
        // frame covariance: rotate every local frame by rho_t = sigma_t^2 (rational), rebuild normals from rotated coordinates, spin lifts sigma_t s conj(sigma_t')
        Random rng=new Random(seed); Rational[][] sig=new Rational[nT][]; for(int t=0;t<nT;t++) sig[t]=unitPoint(Rational.of(rng.nextInt(7)-3,1+rng.nextInt(3)));
        Rational[][][] c2=new Rational[nT][3][],spin2=new Rational[nT][3][],link2=new Rational[nT][3][]; boolean liftOk=true;
        for(int t=0;t<nT;t++) { Rational[] rho=gmul(sig[t],sig[t]); for(int k=0;k<3;k++) c2[t][k]=gmul(rho,c[t][k]); }
        for(int t=0;t<nT;t++) for(int k=0;k<3;k++) { int tp=nb[t][k][0]; spin2[t][k]=gmul(gmul(sig[t],spin[t][k]),gconj(sig[tp]));
            Rational[] R2=simpTransport(tr,c2,t,tp,nb[t][k][1],nb[t][k][2]); liftOk&=Arrays.equals(gmul(spin2[t][k],spin2[t][k]),R2);
            Rational[] g=unitPoint(Rational.of((t*7+3)%5-2,1+(t%3))),gp=unitPoint(Rational.of((tp*7+3)%5-2,1+(tp%3))); link2[t][k]=gmul(gmul(g,link[t][k]),gconj(gp)); }
        RationalMatrix[] hf=simpKernel(tr,nb,c2,spin2,link,area,m),hg=simpKernel(tr,nb,c,spin,link2,area,m); boolean fcov=liftOk,gcov=true;
        for(int t=0;t<nT;t++) for(int tp=0;tp<nT;tp++) for(int a=0;a<2;a++) for(int b=0;b<2;b++) { int i=2*t+a,j=2*tp+b; Rational[] x=gq(h[0].get(i,j),h[1].get(i,j));
            Rational[] st=a==0?gconj(sig[t]):sig[t],stp=b==0?gconj(sig[tp]):sig[tp]; fcov&=Arrays.equals(gmul(gmul(st,x),gconj(stp)),gq(hf[0].get(i,j),hf[1].get(i,j)));
            Rational[] g=unitPoint(Rational.of((t*7+3)%5-2,1+(t%3))),gp=unitPoint(Rational.of((tp*7+3)%5-2,1+(tp%3))); gcov&=Arrays.equals(gmul(gmul(g,x),gconj(gp)),gq(hg[0].get(i,j),hg[1].get(i,j))); }
        // charge conjugation
        Rational[][][] linkC=new Rational[nT][3][]; for(int t=0;t<nT;t++) for(int k=0;k<3;k++) linkC[t][k]=gconj(link[t][k]);
        RationalMatrix[] hc=simpKernel(tr,nb,c,spin,linkC,area,m); int[] ic=exactHermitianInertia(hc[0],hc[1]); int indC=-(ic[0]-ic[1])/2;
        // GF(2) spin-structure classes: genuine cocycles (vertex sums 0) modulo triangle coboundaries
        Map<Long,Integer> eid=new LinkedHashMap<>(); for(int[] t:tr) for(int k=0;k<3;k++) eid.putIfAbsent(simpKey(t[k],t[(k+1)%3],V),eid.size()); int E=eid.size();
        List<BitSet> vrows=new ArrayList<>(),cob=new ArrayList<>(); for(int v=0;v<V;v++) vrows.add(new BitSet());
        for(Map.Entry<Long,Integer> e:eid.entrySet()) { int a=(int)(e.getKey()/V),b=(int)(e.getKey()%V); vrows.get(a).set(e.getValue()); vrows.get(b).set(e.getValue()); }
        for(int t=0;t<nT;t++) { BitSet b=new BitSet(); for(int k=0;k<3;k++) b.set(eid.get(simpKey(tr[t][k],tr[t][(k+1)%3],V))); cob.add(b); }
        // vrows are the rows of the vertex-sum map C^1 -> C^0; its kernel has dimension E - rank
        int h1=(E-gf2Rank(vrows))-gf2Rank(cob);
        BitSet A=new BitSet(),B=new BitSet(); for(int i=0;i<layers[0];i++) A.set(eid.get(simpKey(i,(i+1)%layers[0],V))); for(int t=0;t<T;t++) B.set(eid.get(simpKey(off[t],off[(t+1)%T],V)));
        boolean cocyc=true; for(BitSet r:vrows) { BitSet x=(BitSet)r.clone(); x.and(A); BitSet y=(BitSet)r.clone(); y.and(B); cocyc&=x.cardinality()%2==0 && y.cardinality()%2==0; }
        List<BitSet> withAB=new ArrayList<>(cob); withAB.add(A); withAB.add(B); boolean indep=cocyc && gf2Rank(withAB)==gf2Rank(cob)+2;
        // nativeness: the open strips coincide with FiniteCausalTriangulation.fromPeriodicLayers
        Set<String> nat=new HashSet<>(),ours=new HashSet<>(); for(int[] t:FiniteCausalTriangulation.fromPeriodicLayers(layers).triangles()) { int[] s=Arrays.copyOf(t,3); Arrays.sort(s); nat.add(Arrays.toString(s)); }
        for(int[] t:tr) { int[] s=Arrays.copyOf(t,3); Arrays.sort(s); if(!closingStrip(off,T,s)) ours.add(Arrays.toString(s)); }
        boolean native_=nat.equals(ours);
        // Hodge star (circumcentric) of the Wick shape
        Rational b=sh[0],l=sh[1],hh=sh[2],l2=l.multiply(l),R=b.multiply(l2).divide(area.multiply(Rational.of(4)));
        Rational cosA=l2.multiply(Rational.of(2)).subtract(b.multiply(b)).divide(l2.multiply(Rational.of(2))),cosB=b.multiply(Rational.of(1,2)).divide(l);
        Rational dualS=R.multiply(Rational.of(2)).multiply(cosA),dualT=R.multiply(Rational.of(2)).multiply(cosB);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(V),Rational.of(nT),Rational.of(Q),Rational.of(qe),Rational.of(dmin),Rational.of(dmax),Rational.of(sumDef),gap},
            {Rational.of(ind),Rational.of(in[2]),flag(ind==-qe && in[2]==0),flag(herm),flag(anti),flag(psd),flag(fcov),flag(gcov)},
            {Rational.of(spinDef),flag(rotOk),Rational.of(h1),flag(indep),flag(native_),Rational.of(qc),Rational.of(indC),flag(qc==-qe && indC==-ind)},
            {b,l,hh,l2.divide(b.multiply(b)),dualS,dualT,flag(dualS.signum()!=0 && dualT.signum()!=0),flag(dualS.signum()>0 && dualT.signum()>0)}});
    }
    /** true iff the sorted triangle s belongs to the closing strip (layer T-1 -> layer 0). */
    private static boolean closingStrip(int[] off,int T,int[] s) {
        int last=off[T-1]; boolean hasLast=false,hasFirst=false; for(int v:s) { if(v>=last) hasLast=true; if(v<off[1]) hasFirst=true; } return hasLast && hasFirst;
    }

    // ===================== Session 20 (Tasks345-364, DA/O only): J-selection, Cl(8) chirality/orientation, su(2) embedding census with the
    // global SU(2) anomaly, native hypercharge span and B-L family, branch-dependent global kernel, KO sign table on V + conj V =====================
    /** Native complex colour action: su(3) = Stab_{g2}(e7) written on C^4 = (O, J = L_{e7}) with b_0 = e_0 the su(3)-singlet line. */
    private static List<Rational[][][]> octonionComplexColour() {
        CCDRFinitePath.AlgebraicRoute rt=CCDRFinitePath.AlgebraicRoute.DAO;
        List<RationalMatrix> g2=octonionDerivations(),su3=new ArrayList<>();
        Rational[][] eq=new Rational[8][g2.size()]; for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,7);
        for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(8); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); su3.add(s); }
        RationalMatrix J=carrierMultiplicationMatrix(rt,unitVector(8,7),true);
        List<Integer> chosen=new ArrayList<>(); List<RationalVector> span=new ArrayList<>();
        for(int i=0;i<8 && chosen.size()<4;i++) { List<RationalVector> trial=new ArrayList<>(span); trial.add(unitVector(8,i)); trial.add(J.multiply(unitVector(8,i)));
            if(rankOf(trial,null)==span.size()+2) { chosen.add(i); span=trial; } }
        Rational[][] bm=new Rational[8][8]; for(int k=0;k<4;k++) { RationalVector b=unitVector(8,chosen.get(k)),jb=J.multiply(b); for(int i=0;i<8;i++) { bm[i][2*k]=b.get(i); bm[i][2*k+1]=jb.get(i); } }
        RationalMatrix B=new RationalMatrix(bm),Bi=B.inverse(); List<Rational[][][]> t3=new ArrayList<>();
        for(RationalMatrix s:su3) { RationalMatrix c=Bi.multiply(s).multiply(B); Rational[][][] t=new Rational[4][4][]; for(int j=0;j<4;j++) for(int k=0;k<4;k++) t[j][k]=gq(c.get(2*j,2*k),c.get(2*j+1,2*k)); t3.add(t); }
        return t3;
    }
    private static Rational[][][] blockC(Rational[][][] a,Rational[][][] b) { int n=a.length,m=b.length; Rational[][][] c=gzeroM(n+m);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=a[i][j]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) c[n+i][n+j]=b[i][j]; return c; }
    private static Rational[][][] conjM(Rational[][][] a) { int n=a.length; Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=gconj(a[i][j]); return c; }
    private static boolean gEq(Rational[][][] a,Rational[][][] b) { for(int i=0;i<a.length;i++) for(int j=0;j<a.length;j++) if(!Arrays.equals(a[i][j],b[i][j])) return false; return true; }
    private static Rational[][][] gcomm(Rational[][][] a,Rational[][][] b) { Rational[][][] x=gmatMul(a,b),y=gmatMul(b,a); return gaddM(x,gscaleM(y,gq(Rational.of(-1),Rational.ZERO))); }
    /** Task345-364 (DA/O ONLY; P2 exact certificate + P4 theorems in the Javadoc of the report; P5 with flow test and independent Python control).
     * Input [variant] (only 0). Rows (width 8):
     * 0 [#signed-permutation automorphisms of the native O, |orbit of e7 in {+-e_i}|, flag -e7 in the orbit (J -> -J, 3 <-> 3bar), min and max
     *    dim Stab_{g2}(e_i) over the 7 axes, dim g2, flag Cl(0,7) relations for L_{e_i}, omega_7 = L_{e1}...L_{e7} (+-1 if scalar, 0 otherwise)];
     * 1 [flag Cl(8,0) relations for gamma_L(a) = [[0,L_a],[L_abar,0]], eps_L with gamma_L(e0)...gamma_L(e7) = eps_L Gamma, flag Cl(8) for right
     *    multiplications, eps_R, flag C L_a C = R_abar for all basis a (C = octonion conjugation), det C, eps after the summand swap, 0];
     * 2 [#Gamma-compatible nontrivial su(2) embeddings (bits colour_L, singlet_L, colour_R, singlet_R), flag all are su(2) representations commuting
     *    with su(3), J and Gamma, #with even Weyl-doublet number (no global SU(2) anomaly), #acting on one chirality only, #one-chirality AND anomaly-free,
     *    doublet number of (1,1,0,0), flag the one-chirality anomaly-free embeddings are exactly (1,1,0,0) and (0,0,1,1), max doublet number];
     * 3 [dim native u(1) span {B, L, Gamma B, Gamma L, T3_R}, flag Y_SM = T3_R + (B-L)/2 exactly, dim of its linear-anomaly-free subspace,
     *    flag cubic anomaly vanishes identically there, flag y_nu is non-constant there (hypercharge NOT fixed), flag B-L in it, |Z kernel| at t = 0, at t = 1/2];
     * 4 [|Z kernel| of Y_t = Y_SM + t(B-L) for t = -1/2, 1, -1, 1/3, -1/3, 3/2, -3/2, 1/6];
     * 5 [#realisable (eps, eps'') with eps' = +1 on V + conj V, flag J commutes with every gauge generator, flag J D = D J for D + conj D,
     *    KO dimensions realised as bit mask (bit k for KO-dim 2k), flag V alone admits an antiunitary commuting with Y_SM, dim_C V, dim_C (V + conj V), 0]. */
    public static RationalMatrix octonionSelectionChiralityCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        CCDRFinitePath.AlgebraicRoute rt=CCDRFinitePath.AlgebraicRoute.DAO;
        int[][] ix=new int[8][8],sg=new int[8][8];
        for(int i=0;i<8;i++) for(int j=0;j<8;j++) { RationalVector p=carrierProduct(rt,unitVector(8,i),unitVector(8,j)); int nz=0;
            for(int k=0;k<8;k++) if(p.get(k).signum()!=0) { nz++; ix[i][j]=k; sg[i][j]=p.get(k).signum(); if(!p.get(k).numerator().abs().equals(java.math.BigInteger.ONE) || !p.get(k).denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("non-unit structure constant"); }
            if(nz!=1) throw MathFailure.invalid("basis product is not a signed basis element"); }
        // ---- row 0: signed-permutation automorphisms and the J = L_u selection problem
        int[] perm={1,2,3,4,5,6,7}; int autos=0; Set<Integer> orbit=new TreeSet<>();
        do { for(int smask=0;smask<128;smask++) { boolean ok=true; int[] pi=new int[8],s=new int[8]; pi[0]=0; s[0]=1; for(int i=1;i<8;i++) { pi[i]=perm[i-1]; s[i]=((smask>>(i-1))&1)==0?1:-1; }
                for(int i=1;i<8 && ok;i++) for(int j=1;j<8 && ok;j++) { int k=ix[i][j]; ok=ix[pi[i]][pi[j]]==pi[k] && sg[i][j]*s[k]==s[i]*s[j]*sg[pi[i]][pi[j]]; }
                if(ok) { autos++; orbit.add(s[7]*pi[7]); } } } while(nextPermutationS18(perm));
        List<RationalMatrix> g2=octonionDerivations(); int smin=99,smax=0;
        for(int ax=1;ax<8;ax++) { Rational[][] eq=new Rational[8][g2.size()]; for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,ax);
            int d=new RationalMatrix(eq).nullspace().size(); smin=Math.min(smin,d); smax=Math.max(smax,d); }
        RationalMatrix[] Lm=new RationalMatrix[8],Rm=new RationalMatrix[8],Lb=new RationalMatrix[8],Rb=new RationalMatrix[8];
        for(int a=0;a<8;a++) { RationalVector e=unitVector(8,a),eb=a==0?e:e.scale(Rational.of(-1)); Lm[a]=carrierMultiplicationMatrix(rt,e,true); Rm[a]=carrierMultiplicationMatrix(rt,e,false); Lb[a]=carrierMultiplicationMatrix(rt,eb,true); Rb[a]=carrierMultiplicationMatrix(rt,eb,false); }
        RationalMatrix I8=RationalMatrix.identity(8); boolean cl7=true; RationalMatrix w7=I8;
        for(int a=1;a<8;a++) { w7=w7.multiply(Lm[a]); for(int b=1;b<8;b++) { RationalMatrix ac=Lm[a].multiply(Lm[b]).add(Lm[b].multiply(Lm[a])); cl7&=ac.equals(a==b?I8.scale(Rational.of(-2)):zero(8)); } }
        int om7=w7.equals(I8)?1:w7.equals(I8.scale(Rational.of(-1)))?-1:0;
        // ---- row 1: Cl(8) on O + O, chirality versus orientation and left/right multiplication
        RationalMatrix Gam=blockDiagSigned(I8,true); int[] eps=new int[3]; boolean[] cl8=new boolean[2];
        for(int lr=0;lr<3;lr++) { RationalMatrix[] gm=new RationalMatrix[8]; boolean ok=true;
            for(int a=0;a<8;a++) gm[a]=lr==2?offDiag(Lb[a],Lm[a]):offDiag(lr==0?Lm[a]:Rm[a],lr==0?Lb[a]:Rb[a]);
            RationalMatrix I16=RationalMatrix.identity(16),w=I16;
            for(int a=0;a<8;a++) { w=w.multiply(gm[a]); for(int b=0;b<8;b++) ok&=gm[a].multiply(gm[b]).add(gm[b].multiply(gm[a])).equals(a==b?I16.scale(Rational.of(2)):zero(16)); }
            if(lr<2) cl8[lr]=ok; eps[lr]=w.equals(Gam)?1:w.equals(Gam.scale(Rational.of(-1)))?-1:0; }
        Rational[][] cm=new Rational[8][8]; for(Rational[] r:cm) Arrays.fill(r,Rational.ZERO); cm[0][0]=Rational.ONE; for(int i=1;i<8;i++) cm[i][i]=Rational.of(-1);
        RationalMatrix C=new RationalMatrix(cm); boolean cLR=true; for(int a=0;a<8;a++) cLR&=C.multiply(Lm[a]).multiply(C).equals(Rb[a]);
        // ---- row 2: su(2) embedding census in the Gamma-even commutant on V = O^2_L + O^2_R (complex form C^4 (x) C^2 per chirality)
        List<Rational[][][]> t3=octonionComplexColour(); Rational[][][][] pa=pauliHalfI();
        Rational[][][] Ps=gzeroM(4),Pc=gzeroM(4); Ps[0][0]=gq(Rational.ONE,Rational.ZERO); for(int i=1;i<4;i++) Pc[i][i]=gq(Rational.ONE,Rational.ZERO);
        boolean singletOk=true; for(Rational[][][] t:t3) for(int i=0;i<4;i++) singletOk&=t[0][i][0].signum()==0 && t[0][i][1].signum()==0 && t[i][0][0].signum()==0 && t[i][0][1].signum()==0;
        Rational[][][] Jc=gscaleM(gmatId(16),gq(Rational.ZERO,Rational.ONE)),GamC=blockC(gmatId(8),gscaleM(gmatId(8),gq(Rational.of(-1),Rational.ZERO)));
        List<Rational[][][]> su3V=new ArrayList<>(); for(Rational[][][] t:t3) { Rational[][][] f=kronM(t,gmatId(2)); su3V.add(blockC(f,f)); }
        int emb=0,witten=0,oneChi=0,oneChiW=0,dSM=0,dmax=0; boolean embOk=singletOk,exact=true;
        for(int bits=1;bits<16;bits++) { int cL=bits&1,sL=(bits>>1)&1,cR=(bits>>2)&1,sR=(bits>>3)&1; emb++;
            Rational[][][] wL=gaddM(gscaleM(Pc,gq(Rational.of(cL),Rational.ZERO)),gscaleM(Ps,gq(Rational.of(sL),Rational.ZERO))),wR=gaddM(gscaleM(Pc,gq(Rational.of(cR),Rational.ZERO)),gscaleM(Ps,gq(Rational.of(sR),Rational.ZERO)));
            Rational[][][][] T=new Rational[3][][][]; for(int a=0;a<3;a++) T[a]=blockC(kronM(wL,pa[a]),kronM(wR,pa[a]));
            for(int a=0;a<3;a++) { embOk&=gEq(gcomm(T[a],Jc),gzeroM(16)) && gEq(gcomm(T[a],GamC),gzeroM(16)); for(Rational[][][] s:su3V) embOk&=gEq(gcomm(T[a],s),gzeroM(16)); }
            embOk&=gEq(gcomm(T[0],T[1]),T[2]) || gEq(gcomm(T[0],T[1]),gscaleM(T[2],gq(Rational.of(-1),Rational.ZERO)));
            Rational[][][] C2=gaddM(gaddM(gmatMul(T[0],T[0]),gmatMul(T[1],T[1])),gmatMul(T[2],T[2])); Rational nd=gtrace(C2)[0].multiply(Rational.of(-2,3));
            int d=nd.numerator().intValueExact(); dmax=Math.max(dmax,d); boolean w=d%2==0,one=(cL+sL==0)!=(cR+sR==0);
            if(w) witten++; if(one) oneChi++; if(one && w) { oneChiW++; exact&=(bits==3 || bits==12); } if(bits==3) dSM=d; }
        // ---- row 3/4: native u(1) span and the anomaly-free hypercharge family
        // sectors over the complex basis of V: index i<8 L (colour k = i/2, alpha = i%2), i>=8 R
        int n=16; Rational[] B=new Rational[n],Lv=new Rational[n],GB=new Rational[n],GL=new Rational[n],T3R=new Rational[n],gam=new Rational[n];
        for(int i=0;i<n;i++) { boolean left=i<8; int k=(i%8)/2,al=i%2; boolean col=k>0; gam[i]=Rational.of(left?1:-1);
            B[i]=col?Rational.of(1,3):Rational.ZERO; Lv[i]=col?Rational.ZERO:Rational.ONE; GB[i]=B[i].multiply(gam[i]); GL[i]=Lv[i].multiply(gam[i]); T3R[i]=left?Rational.ZERO:(al==0?Rational.of(1,2):Rational.of(-1,2)); }
        Rational[][] span={B,Lv,GB,GL,T3R}; List<RationalVector> sv=new ArrayList<>(); for(Rational[] v:span) sv.add(new RationalVector(v)); int dimSpan=rankOf(sv,null);
        Rational[] ySMv=new Rational[n]; Rational[] ySM={Rational.of(1,6),Rational.of(-1,2),Rational.of(2,3),Rational.of(-1,3),Rational.ZERO,Rational.of(-1)};
        for(int i=0;i<n;i++) ySMv[i]=ySM[chiralSector(i)];
        boolean ident=true; for(int i=0;i<n;i++) ident&=ySMv[i].equals(T3R[i].add(B[i].subtract(Lv[i]).multiply(Rational.of(1,2))));
        // linear anomaly functionals: grav tr(Gamma Y), tr(Gamma C3 Y), tr(Gamma C2_L Y) with native Casimirs
        int k3=t3.size(); Rational[][] G=new Rational[k3][k3]; for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) G[a][b]=gtrace(gmatMul(t3.get(a),t3.get(b)))[0];
        RationalMatrix Gi=new RationalMatrix(G).inverse(); Rational[][][] C3=gzeroM(n);
        for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) if(Gi.get(a,b).signum()!=0) C3=gaddM(C3,gscaleM(gmatMul(su3V.get(a),su3V.get(b)),gq(Gi.get(a,b),Rational.ZERO)));
        Rational[][][] C2L=gzeroM(n); for(int a=0;a<3;a++) { Rational[][][] T=blockC(kronM(gmatId(4),pa[a]),gzeroM(8)); C2L=gaddM(C2L,gmatMul(T,T)); }
        Rational[][] lin=new Rational[3][5]; for(int c=0;c<5;c++) { Rational g0=Rational.ZERO,g3=Rational.ZERO,g2s=Rational.ZERO;
            for(int i=0;i<n;i++) { g0=g0.add(gam[i].multiply(span[c][i])); g3=g3.add(gam[i].multiply(C3[i][i][0]).multiply(span[c][i])); g2s=g2s.add(gam[i].multiply(C2L[i][i][0]).multiply(span[c][i])); }
            lin[0][c]=g0; lin[1][c]=g3; lin[2][c]=g2s; }
        List<RationalVector> ns=new RationalMatrix(lin).nullspace(); int nd=ns.size();
        java.util.function.Function<Rational[],Rational[]> toY=t->{ Rational[] y=new Rational[n]; Arrays.fill(y,Rational.ZERO); for(int b=0;b<nd;b++) for(int c=0;c<5;c++) for(int i=0;i<n;i++) y[i]=y[i].add(ns.get(b).get(c).multiply(t[b]).multiply(span[c][i])); return y; };
        java.util.function.Function<Rational[],Rational> cubic=y->{ Rational s=Rational.ZERO; for(int i=0;i<n;i++) s=s.add(gam[i].multiply(y[i].pow(3))); return s; };
        boolean cubic0=true,nuFree=false; for(int a=0;a<=3;a++) for(int b=0;b<=3;b++) { Rational[] t=new Rational[nd]; Arrays.fill(t,Rational.ZERO); if(nd>0) t[0]=Rational.of(a); if(nd>1) t[1]=Rational.of(b); if(nd>2) t[2]=Rational.of(a*b+1); cubic0&=cubic.apply(toY.apply(t)).signum()==0; }
        for(int b=0;b<nd;b++) { Rational[] e=new Rational[nd]; Arrays.fill(e,Rational.ZERO); e[b]=Rational.ONE; if(toY.apply(e)[8].signum()!=0) nuFree=true; }
        // B-L membership
        List<RationalVector> withBL=new ArrayList<>(); for(int b=0;b<nd;b++) { Rational[] e=new Rational[nd]; Arrays.fill(e,Rational.ZERO); e[b]=Rational.ONE; withBL.add(new RationalVector(toY.apply(e))); }
        Rational[] blv=new Rational[n]; for(int i=0;i<n;i++) blv[i]=B[i].subtract(Lv[i]); int r0=nd==0?0:rankOf(withBL,null); withBL.add(new RationalVector(blv)); boolean blIn=rankOf(withBL,null)==r0;
        Rational[] ySMs=ySM,yBL={Rational.of(1,3),Rational.of(-1),Rational.of(1,3),Rational.of(1,3),Rational.of(-1),Rational.of(-1)}; boolean[] pres={true,true,true,true,true,true};
        Rational[] ts={Rational.ZERO,Rational.of(1,2),Rational.of(-1,2),Rational.ONE,Rational.of(-1),Rational.of(1,3),Rational.of(-1,3),Rational.of(3,2),Rational.of(-3,2),Rational.of(1,6)}; int[] z=new int[ts.length];
        for(int k=0;k<ts.length;k++) { Rational[] y=new Rational[6]; for(int s=0;s<6;s++) y[s]=ySMs[s].add(ts[k].multiply(yBL[s])); z[k]=globalQuotientOrder(y,pres); }
        // ---- row 5: real structure on V + conj V
        List<Rational[][][]> gens=new ArrayList<>(su3V); for(int a=0;a<3;a++) gens.add(blockC(kronM(gmatId(4),pa[a]),gzeroM(8)));
        Rational[][][] Yop=gzeroM(n); for(int i=0;i<n;i++) Yop[i][i]=gq(Rational.ZERO,ySMv[i]); gens.add(Yop);
        Rational[][][] D=gzeroM(n); for(int i=0;i<8;i++) { Rational[] c=gq(Rational.of(i+1,3),Rational.of(i%3-1,2)); D[i][8+i]=c; D[8+i][i]=gconj(c); }
        int real=0,ko=0; boolean jg=true,jd=true;
        for(int e=0;e<2;e++) for(int s=0;s<2;s++) { int ee=e==0?1:-1,ss=s==0?1:-1; Rational[][][] M=gzeroM(2*n);
            for(int i=0;i<n;i++) { M[i][n+i]=gq(Rational.of(ee),Rational.ZERO); M[n+i][i]=gq(Rational.ONE,Rational.ZERO); }
            Rational[][][] gH=blockC(GamC,gscaleM(conjM(GamC),gq(Rational.of(ss),Rational.ZERO)));
            boolean ok=gEq(gmatMul(M,conjM(M)),gscaleM(gmatId(2*n),gq(Rational.of(ee),Rational.ZERO))) && gEq(gmatMul(M,conjM(gH)),gscaleM(gmatMul(gH,M),gq(Rational.of(ss),Rational.ZERO)));
            for(Rational[][][] g:gens) { Rational[][][] gHh=blockC(g,conjM(g)); jg&=gEq(gmatMul(M,conjM(gHh)),gmatMul(gHh,M)); }
            Rational[][][] DH=blockC(D,conjM(D)); jd&=gEq(gmatMul(M,conjM(DH)),gmatMul(DH,M));
            if(ok) { real++; int kod=ee==1?(ss==1?0:6):(ss==1?4:2); ko|=1<<(kod/2); } }
        // V alone: an antiunitary commuting with the U(1)_Y action maps the iy-eigenspace to the -iy one: needs the charge multiset symmetric under y -> -y (within each chirality)
        Map<Rational,Integer> cnt=new HashMap<>(); for(int i=0;i<n;i++) cnt.merge(ySMv[i].multiply(gam[i]),1,Integer::sum);
        boolean sym=true; for(Map.Entry<Rational,Integer> en:cnt.entrySet()) sym&=en.getValue().equals(cnt.getOrDefault(en.getKey().negate(),0));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(autos),Rational.of(orbit.size()),flag(orbit.contains(-7)),Rational.of(smin),Rational.of(smax),Rational.of(g2.size()),flag(cl7),Rational.of(om7)},
            {flag(cl8[0]),Rational.of(eps[0]),flag(cl8[1]),Rational.of(eps[1]),flag(cLR),Rational.of(-1),Rational.of(eps[2]),Rational.ZERO},
            {Rational.of(emb),flag(embOk),Rational.of(witten),Rational.of(oneChi),Rational.of(oneChiW),Rational.of(dSM),flag(exact && oneChiW==2),Rational.of(dmax)},
            {Rational.of(dimSpan),flag(ident),Rational.of(nd),flag(cubic0),flag(nuFree),flag(blIn),Rational.of(z[0]),Rational.of(z[1])},
            {Rational.of(z[2]),Rational.of(z[3]),Rational.of(z[4]),Rational.of(z[5]),Rational.of(z[6]),Rational.of(z[7]),Rational.of(z[8]),Rational.of(z[9])},
            {Rational.of(real),flag(jg),flag(jd),Rational.of(ko),flag(sym),Rational.of(n),Rational.of(2*n),Rational.ZERO}});
    }
    private static RationalMatrix blockDiagSigned(RationalMatrix a,boolean minusSecond) { int n=a.rows(); Rational[][] m=new Rational[2*n][2*n]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { m[i][j]=a.get(i,j); m[n+i][n+j]=minusSecond?a.get(i,j).negate():a.get(i,j); } return new RationalMatrix(m); }
    private static RationalMatrix offDiag(RationalMatrix top,RationalMatrix bottom) { int n=top.rows(); Rational[][] m=new Rational[2*n][2*n]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { m[i][n+j]=top.get(i,j); m[n+i][j]=bottom.get(i,j); } return new RationalMatrix(m); }

    // ===================== Session 20 Task334/335: sufficient plaquette-defect bound for the 2D Wilson kernel gap =====================
    /** Task334/335 (P4 theorem T335; P2 exact certificate; P5 with flow test and independent control). THEOREM T335: on the L x L torus
     * (L >= 2) with r = 1, m = 1, any U(N) link field, X = D_W - 1 = 1 - W_1 - W_2 with W_mu = P^-_mu T_mu + P^+_mu T_mu^* unitary, and the
     * exact operator identity  H^2 = X^*X = 1 + {a_1,a_2} + i gamma_2 [a_1,s_2] + i gamma_1 [a_2,s_1] + gamma_1 gamma_2 [s_1,s_2],
     * a_mu = 1 - (T_mu + T_mu^*)/2 = N_mu^* N_mu / 2 (N = 1 - T), s_mu = (T_mu - T_mu^*)/(2i). Every commutator [T_1^{+-}, T_2^{+-}] has norm
     * max_p ||1 - U(p)|| =: eps, so {a_1,a_2} >= -4 eps (positivity of (N_2N_1)^*(N_2N_1) plus 16 eps / 4 error) and the three commutator terms
     * are >= -3 eps. Hence H^2 >= 1 - 7 eps: eps < 1/7 implies a spectral gap >= sqrt(1 - 7 eps), and the overlap index is constant on every
     * connected set of such fields. Sharp at eps = 0 (free field: min H^2 = 1). This is the framed square torus (shared spinor-fibre statement).
     * Input [L (2..8), Q, mode 0 U(1) | 1 U(2), perturbation denominator den (>= 4, 0 = none), seed]. Links: exact flux field (times rational
     * SU(2) perturbations rationalSu2(k/den) in mode 1).
     * Rows (width 8): 0 [L, N, Q exact, rational upper bound of eps, flag eps < 1/7, rational delta <= sqrt(1 - 7 eps_up) (0 if not admissible), flag exact gap >= delta, flag operator identity exact];
     * 1 [Ind, n_0, flag Ind = -Q, flag H^2 identity bound certified (gap^2 >= 1 - 7 eps_up), flag free field min H^2 = 1 (exactGap(H_free,1) and not exactGap(H_free, 1+1/64)), 7, 0, 0]. */
    public static RationalMatrix cdtOverlapAdmissibilityBoundCertificate(int L,int Q,int mode,int den,int seed) {
        if(L<2 || L>8 || mode<0 || mode>1 || (den!=0 && den<4) || Math.abs(Q)>L*L/2) throw MathFailure.invalid("2<=L<=8, mode 0|1, den 0 or >=4, |Q|<=L^2/2");
        int N=mode+1,V=L*L; Random rng=new Random(seed); Rational[][][] f=fluxField2D(L,Q); Rational[][][][][] U=new Rational[2][V][][][];
        for(int mu=0;mu<2;mu++) for(int s=0;s<V;s++) { Rational[][][] u=gmatId(N); u[0][0]=f[mu][s];
            if(mode==1 && den>0) u=gmatMul(u,rationalSu2(Rational.of(rng.nextInt(3)-1,den),Rational.of(rng.nextInt(3)-1,den),Rational.of(rng.nextInt(3)-1,den)));
            U[mu][s]=u; }
        Rational epsUp=Rational.ZERO;
        for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y,sx=((x+1)%L)*L+y,sy=x*L+(y+1)%L;
            Rational[][][] P=gmatMul(gmatMul(U[0][s],U[1][sx]),gmatMul(gmatAdj(U[0][sy]),gmatAdj(U[1][s]))),D=gmatId(N);
            for(int i=0;i<N;i++) for(int j=0;j<N;j++) D[i][j]=gsub(D[i][j],P[i][j]);
            Rational[][][] M=gmatMul(gmatAdj(D),D); Rational lam;
            if(N==1) lam=M[0][0][0]; else { Rational t=M[0][0][0].add(M[1][1][0]),d=gsub(gmul(M[0][0],M[1][1]),gmul(M[0][1],M[1][0]))[0];
                lam=t.add(sqrtUpper(nonneg(t.multiply(t).subtract(d.multiply(Rational.of(4)))))).multiply(Rational.of(1,2)); }
            Rational e=sqrtUpper(lam); if(e.compareTo(epsUp)>0) epsUp=e; }
        boolean adm=epsUp.multiply(Rational.of(7)).compareTo(Rational.ONE)<0; Rational delta=Rational.ZERO;
        RationalMatrix[] h=wilsonDiracKernel(L,N,U,Rational.ONE); boolean gapOk=false;
        if(adm) { Rational d2=Rational.ONE.subtract(epsUp.multiply(Rational.of(7))); Rational dl=sqrtLower(d2);
            delta=floorR(dl.multiply(Rational.of(64))).divide(Rational.of(64)); if(delta.signum()>0) gapOk=exactGap(h,delta); else delta=Rational.ZERO; }
        // exact operator identity H^2 = 1 + {a1,a2} + i g2 [a1,s2] + i g1 [a2,s1] + g1 g2 [s1,s2]
        int n=2*N*V; Rational[][][] Hc=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) Hc[i][j]=gq(h[0].get(i,j),h[1].get(i,j));
        Rational[][][] H2=gmatMul(Hc,Hc); int m=N*V; Rational[][][][] T=new Rational[2][][][];
        for(int mu=0;mu<2;mu++) { T[mu]=gzeroM(m); for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int s=x*L+y,t=mu==0?((x+1)%L)*L+y:x*L+(y+1)%L; for(int c=0;c<N;c++) for(int e=0;e<N;e++) T[mu][s*N+c][t*N+e]=U[mu][s][c][e]; } }
        Rational[] half=gq(Rational.of(1,2),Rational.ZERO),mhalfi=gq(Rational.ZERO,Rational.of(-1,2)),mone=gq(Rational.of(-1),Rational.ZERO);
        Rational[][][][] a=new Rational[2][][][],sv=new Rational[2][][][];
        for(int mu=0;mu<2;mu++) { Rational[][][] td=gmatAdj(T[mu]); a[mu]=gaddM(gmatId(m),gscaleM(gaddM(T[mu],td),gq(Rational.of(-1,2),Rational.ZERO))); sv[mu]=gscaleM(gaddM(T[mu],gscaleM(td,mone)),mhalfi); }
        Rational[][][] anti=gaddM(gmatMul(a[0],a[1]),gmatMul(a[1],a[0])),c12=gcomm(a[0],sv[1]),c21=gcomm(a[1],sv[0]),css=gcomm(sv[0],sv[1]);
        Rational[][][][] gm={{{gq(Rational.ZERO,Rational.ZERO),gq(Rational.ONE,Rational.ZERO)},{gq(Rational.ONE,Rational.ZERO),gq(Rational.ZERO,Rational.ZERO)}},
                             {{gq(Rational.ZERO,Rational.ZERO),gq(Rational.ZERO,Rational.of(-1))},{gq(Rational.ZERO,Rational.ONE),gq(Rational.ZERO,Rational.ZERO)}}};
        Rational[][][] g12=gmatMul(gm[0],gm[1]),iG1=gscaleM(gm[0],gq(Rational.ZERO,Rational.ONE)),iG2=gscaleM(gm[1],gq(Rational.ZERO,Rational.ONE));
        // module index (s*2+a)*N+c  <->  site-colour (s*N+c), spin a
        boolean ident=true;
        for(int i=0;i<n && ident;i++) for(int j=0;j<n && ident;j++) { int si=i/(2*N),ai=(i/N)%2,ci=i%N,sj=j/(2*N),aj=(j/N)%2,cj=j%N,p=si*N+ci,q=sj*N+cj;
            Rational[] r=gq(i==j?Rational.ONE:Rational.ZERO,Rational.ZERO);
            if(ai==aj) r=gadd(r,anti[p][q]);
            r=gadd(r,gmul(iG2[ai][aj],c12[p][q])); r=gadd(r,gmul(iG1[ai][aj],c21[p][q])); r=gadd(r,gmul(g12[ai][aj],css[p][q]));
            ident=Arrays.equals(r,H2[i][j]); }
        int[] ind=hermitianOverlapIndex(h); int qe=exactCharge2D(L,U);
        Rational[][][][][] U0=new Rational[2][V][][][]; for(int mu=0;mu<2;mu++) for(int s=0;s<V;s++) U0[mu][s]=gmatId(N);
        RationalMatrix[] h0=wilsonDiracKernel(L,N,U0,Rational.ONE); boolean free=exactGap(h0,Rational.ONE) && !exactGap(h0,Rational.of(65,64));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(L),Rational.of(N),Rational.of(qe),epsUp,flag(adm),delta,flag(gapOk),flag(ident)},
            {Rational.of(ind[0]),Rational.of(ind[1]),flag(ind[0]==-qe),flag(!adm || gapOk),flag(free),Rational.of(7),Rational.ZERO,Rational.ZERO}});
    }
    private static Rational nonneg(Rational x) { return x.signum()<0?Rational.ZERO:x; }

    // ===================== Session 20 Task369/370 (P2 CST-DA/O fibre; shared fibre linear algebra): SU(N) parity walls of det(iK_U) =====================
    private static Rational[][][] cstGaugedIK(int[] perm,int N,List<Rational[][][]> links) {
        int n=perm.length; Rational[][][] h=gzeroM(N*n); int e=0;
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(perm[i]<perm[j]) { Rational[][][] u=links.get(e++);
            for(int a=0;a<N;a++) for(int b=0;b<N;b++) { h[N*i+a][N*j+b]=gmul(gq(Rational.ZERO,Rational.ONE),u[a][b]); h[N*j+b][N*i+a]=gconj(h[N*i+a][N*j+b]); } }
        return h;
    }
    private static int[] cstInertia(Rational[][][] h) { int n=h.length; Rational[][] re=new Rational[n][n],im=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { re[i][j]=h[i][j][0]; im[i][j]=h[i][j][1]; } return exactHermitianInertia(new RationalMatrix(re),new RationalMatrix(im)); }
    /** Task369/370 (P4 theorem T369 + P2 exact certificate; P5 with flow test and independent control). Gauged Pauli-Jordan operator
     * iK_U on the comparability graph of a 2D order with SU(N) links (N = 1, 2, 3): (iK)_{ij} = i U_e, (iK)_{ji} = (i U_e)^*, i before j.
     * THEOREM T369 (torus reduction). For u in U(1)^E put D_1(u) = det(iK_u). (a) On the maximal torus diag(u,u,conj(u)^2) of SU(3):
     * det(iK) = D_1(u)^2 D_1(conj(u)^2) -- so wherever D_1 takes both signs, the SU(3) determinant takes both signs (choose v = conj(u)^2 with the
     * required sign and a square root u with D_1(u) != 0, possible since D_1 is a nonzero trigonometric polynomial): every U(1) parity wall lifts
     * to an SU(3) wall. (b) On the SU(2) torus diag(u, conj u): det = D_1(u) D_1(conj u) = (-1)^n D_1(u)^2: constant sign, consistent with the
     * quaternionic pairing J = (1 (x) eps) K, J iK J^{-1} = -iK (T275). (c) For SU(3) no such pairing exists: tr((iK)^3) != 0 on generic links
     * (spectrum not symmetric; spectral asymmetry eta = n_+ - n_- varies). The converse (SU(3) walls only where U(1) walls exist) is OPEN (P1 census).
     * Input [seed, permutation...] (2 <= n <= 6). Rows (width 8):
     * 0 [n, #edges, #PM(G), U(1) samples with det > 0, with det < 0, SU(3)-torus samples > 0, < 0, flag det_SU3(torus) = D_1(u)^2 D_1(conj u^2) exactly on all];
     * 1 [generic rational SU(3) samples det > 0, < 0, = 0, flag some tr((iK)^3) != 0, #distinct eta values, max |eta|, flag sign det = (-1)^{n_-} on all, #samples];
     * 2 [SU(2) samples det > 0, < 0, flag eps conj(U) eps^{-1} = U for all links, flag J iK J^{-1} = -iK exactly, flag all tr((iK)^3) = 0,
     *    flag SU(2) sign constant on nonzero samples, flag SU(2) torus det = (-1)^n D_1(u)^2, 0]. */
    public static RationalMatrix cstSunFibreParityWallCertificate(int[] perm,int seed) {
        int n=perm.length; if(n<2 || n>6) throw MathFailure.invalid("2<=n<=6");
        boolean[] seen=new boolean[n]; for(int p:perm) { if(p<0 || p>=n || seen[p]) throw MathFailure.invalid("not a permutation"); seen[p]=true; }
        boolean[][] adj=new boolean[n][n]; int E=0; for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(perm[i]<perm[j]) { adj[i][j]=adj[j][i]=true; E++; }
        long pm=FiniteCausalSet.perfectMatchings(adj,n,0); Random rng=new Random(seed);
        int u1p=0,u1n=0,t3p=0,t3n=0,samples=16; boolean torusId=true,su2Torus=true;
        for(int s=0;s<samples;s++) { List<Rational[][][]> l1=new ArrayList<>(),l1c2=new ArrayList<>(),l3=new ArrayList<>(),l2=new ArrayList<>();
            for(int e=0;e<E;e++) { Rational[] u=unitPoint(Rational.of(rng.nextInt(17)-8,1+rng.nextInt(4))),c2=gconj(gmul(u,u)),uc=gconj(u);
                l1.add(new Rational[][][]{{u}}); l1c2.add(new Rational[][][]{{c2}}); Rational[][][] d=gzeroM(3); d[0][0]=u; d[1][1]=u; d[2][2]=c2; l3.add(d);
                Rational[][][] d2=gzeroM(2); d2[0][0]=u; d2[1][1]=uc; l2.add(d2); }
            Rational[] D1=gdetE(cstGaugedIK(perm,1,l1)),D1c=gdetE(cstGaugedIK(perm,1,l1c2)),D3=gdetE(cstGaugedIK(perm,3,l3)),D2=gdetE(cstGaugedIK(perm,2,l2));
            if(D1[0].signum()>0) u1p++; else if(D1[0].signum()<0) u1n++;
            if(D3[0].signum()>0) t3p++; else if(D3[0].signum()<0) t3n++;
            torusId&=D3[0].equals(D1[0].multiply(D1[0]).multiply(D1c[0])) && D3[1].signum()==0;
            su2Torus&=D2[0].equals(D1[0].multiply(D1[0]).multiply(Rational.of(n%2==0?1:-1))); }
        int gp=0,gn=0,gz=0,gen=6,maxEta=0; boolean odd=false,parity=true; Set<Integer> etas=new TreeSet<>();
        for(int s=0;s<gen;s++) { List<Rational[][][]> l3=new ArrayList<>(); for(int e=0;e<E;e++) { Rational[] t=new Rational[9]; for(int k=0;k<9;k++) t[k]=Rational.of(rng.nextInt(7)-3,1+rng.nextInt(3)); l3.add(rationalSu3(t)); }
            Rational[][][] h=cstGaugedIK(perm,3,l3); Rational[] D=gdetE(h); if(D[0].signum()>0) gp++; else if(D[0].signum()<0) gn++; else gz++;
            odd|=gtrace(gmatMul(h,gmatMul(h,h)))[0].signum()!=0; int[] in=cstInertia(h); int eta=in[0]-in[1]; etas.add(eta); maxEta=Math.max(maxEta,Math.abs(eta));
            if(D[0].signum()!=0) parity&=D[0].signum()==(in[1]%2==0?1:-1); }
        int sp=0,sn=0; boolean epsOk=true,jOk=true,tr3=true;
        Rational[][][] eps=gzeroM(2); eps[0][1]=gq(Rational.ONE,Rational.ZERO); eps[1][0]=gq(Rational.of(-1),Rational.ZERO);
        for(int s=0;s<gen;s++) { List<Rational[][][]> l2=new ArrayList<>(); for(int e=0;e<E;e++) { Rational[][][] u=rationalSu2(Rational.of(rng.nextInt(7)-3,1+rng.nextInt(3)),Rational.of(rng.nextInt(7)-3,1+rng.nextInt(3)),Rational.of(rng.nextInt(7)-3,1+rng.nextInt(3)));
                epsOk&=gEq(gmatMul(gmatMul(eps,conjM(u)),gmatAdj(eps)),u); l2.add(u); }
            Rational[][][] h=cstGaugedIK(perm,2,l2),E2=gzeroM(2*n); for(int i=0;i<n;i++) for(int a=0;a<2;a++) for(int b=0;b<2;b++) E2[2*i+a][2*i+b]=eps[a][b];
            jOk&=gEq(gmatMul(gmatMul(E2,conjM(h)),gmatAdj(E2)),gscaleM(h,gq(Rational.of(-1),Rational.ZERO)));
            tr3&=gtrace(gmatMul(h,gmatMul(h,h)))[0].signum()==0; Rational[] D=gdetE(h); if(D[0].signum()>0) sp++; else if(D[0].signum()<0) sn++; }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(n),Rational.of(E),Rational.of(pm),Rational.of(u1p),Rational.of(u1n),Rational.of(t3p),Rational.of(t3n),flag(torusId)},
            {Rational.of(gp),Rational.of(gn),Rational.of(gz),flag(odd),Rational.of(etas.size()),Rational.of(maxEta),flag(parity),Rational.of(gen)},
            {Rational.of(sp),Rational.of(sn),flag(epsOk),flag(jOk),flag(tr3),flag(sp==0 || sn==0),flag(su2Torus),Rational.ZERO}});
    }
    private static Rational[] gdetE(Rational[][][] h) { int n=h.length; Rational[][] re=new Rational[n][n],im=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { re[i][j]=h[i][j][0]; im[i][j]=h[i][j][1]; } return FiniteCausalSet.gaussianDeterminant(re,im); }

    // ===================== Session 20 Task380-386 (P4 CDT-Two-Tier carrier; P5/P6 share the carrier): derivations of the actual crossed product =====================
    /** Task382/384 (P4 theorem T382 + P2 exact computation; P5 with flow test and independent control). TWO-TIER ONLY.
     * Carrier: the native RationalDixonZ2 = (Q(i) (x) H (x) O) x| Z2, (a + b u)(c + d u) = (ac + b alpha(d)) + (ad + b alpha(c)) u, alpha the
     * octonion grading automorphism (fixes 1,i,j,k; negates l,il,jl,kl). Ansatz: real C- and H-trivial maps D(a + b u) = d_0(a) + d_1(b) u with
     * d_0, d_1 in End(O) (128 unknowns). The exact derivation equations on all pairs of real basis elements 1 (x) 1 (x) e_o and u-shifted ones give:
     * THEOREM T382: the ansatz derivations are exactly {d (+) d : d in g2, d alpha = alpha d} = Cent_{g2}(alpha) = so(4) (dim 6); su(3) = Stab_{g2}(u)
     * meets it in dim 3 for u = e7 (alpha-odd) and dim 4 for u = e1 (alpha-even), so NO su(3) acts by derivations of this type on the crossed product (the Two-Tier
     * ordinary-derivation colour obstruction, now for the actual Z2 crossed product). The H-factor inner derivations ad_h (x) 1 (dim 3) are exact
     * derivations of the full 128-dimensional product (they commute with alpha). Every such derivation is additive, so it passes through the
     * additive boundary fold; nothing multiplicative is transported.
     * Rows (width 8): 0 [dim g2, dim ansatz derivations, dim Cent_{g2}(alpha), flag ansatz = {d+d : d in Cent}, dim(su(3)_{e7} cap Der), dim(su(3)_{e1} cap Der),
     *    flag H-factor ad derivations exact on all 64 x 64 real basis pairs, flag alpha-hat (grading involution) multiplicative on all pairs]. */
    public static RationalMatrix twoTierCrossedDerivationCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        // real basis elements with H index 0: k = block*8 + o
        RationalDixonZ2[] e=new RationalDixonZ2[16];
        for(int k=0;k<16;k++) { Rational[] v=new Rational[128]; Arrays.fill(v,Rational.ZERO); v[2*((k/8)*32+(k%8))]=Rational.ONE; e[k]=RationalDixonZ2.fromVector(new RationalVector(v)); }
        int[][] pi=new int[16][16],ps=new int[16][16];
        for(int a=0;a<16;a++) for(int b=0;b<16;b++) { RationalVector p=e[a].multiply(e[b]).toVector(); int nz=0;
            for(int c=0;c<128;c++) if(p.get(c).signum()!=0) { nz++; int blk=(c/2)/32,n=(c/2)%32; if(c%2!=0 || n/8!=0) throw MathFailure.invalid("unexpected product support"); pi[a][b]=blk*8+n%8; ps[a][b]=p.get(c).signum(); }
            if(nz!=1) throw MathFailure.invalid("basis product not signed basis"); }
        // unknown index: d_B[k][o] -> B*64 + k*8 + o ; D(e_{B,o}) = sum_k d_B[k][o] e_{B,k}
        Set<String> seenRows=new HashSet<>(); List<Rational[]> rows=new ArrayList<>();
        for(int a=0;a<16;a++) for(int b=0;b<16;b++) { int[][] coef=new int[16][128];
            int c=pi[a][b],s0=ps[a][b]; for(int k=0;k<8;k++) coef[(c/8)*8+k][(c/8)*64+k*8+c%8]+=s0;              // D(xy)
            for(int k=0;k<8;k++) { int x=(a/8)*8+k; int t=pi[x][b]; coef[t][(a/8)*64+k*8+a%8]-=ps[x][b]; }        // -D(x) y
            for(int k=0;k<8;k++) { int y=(b/8)*8+k; int t=pi[a][y]; coef[t][(b/8)*64+k*8+b%8]-=ps[a][y]; }        // -x D(y)
            for(int[] r:coef) { boolean nz=false; for(int v:r) nz|=v!=0; if(!nz) continue; String key=Arrays.toString(r); if(seenRows.add(key)) { Rational[] rr=new Rational[128]; for(int i=0;i<128;i++) rr[i]=Rational.of(r[i]); rows.add(rr); } } }
        List<RationalVector> der=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();
        List<RationalMatrix> g2=octonionDerivations(); Rational[][] al=new Rational[8][8]; for(Rational[] r:al) Arrays.fill(r,Rational.ZERO); for(int i=0;i<8;i++) al[i][i]=Rational.of(i<4?1:-1);
        RationalMatrix A=new RationalMatrix(al);
        Rational[][] eq=new Rational[64][g2.size()]; for(int a=0;a<g2.size();a++) { RationalMatrix cm=g2.get(a).multiply(A).subtract(A.multiply(g2.get(a))); for(int i=0;i<64;i++) eq[i][a]=cm.get(i/8,i%8); }
        List<RationalVector> cent=new RationalMatrix(eq).nullspace();
        // d (+) d for d in Cent, as 128-vectors; equality of spans
        List<RationalVector> centD=new ArrayList<>();
        for(RationalVector x:cent) { RationalMatrix d=zero(8); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) d=d.add(g2.get(a).scale(x.get(a)));
            Rational[] v=new Rational[128]; for(int B=0;B<2;B++) for(int k=0;k<8;k++) for(int o=0;o<8;o++) v[B*64+k*8+o]=d.get(k,o); centD.add(new RationalVector(v)); }
        List<RationalVector> both=new ArrayList<>(der); both.addAll(centD);
        boolean equal=der.size()==cent.size() && rankOf(both,null)==der.size() && rankOf(centD,null)==cent.size();
        int[] capDims=new int[2]; int[] axes={7,1};
        for(int t=0;t<2;t++) { int ax=axes[t]; // su(3)_u cap Cent: x in g2 coefficients with d(e_ax)=0 and [d,alpha]=0
            Rational[][] q=new Rational[72][g2.size()]; for(int a=0;a<g2.size();a++) { for(int i=0;i<64;i++) q[i][a]=eq[i][a]; for(int i=0;i<8;i++) q[64+i][a]=g2.get(a).get(i,ax); }
            capDims[t]=new RationalMatrix(q).nullspace().size(); }
        // H-factor inner derivations on the full product, all 64 x 64 real basis pairs (complex coefficient 1)
        RationalDixonZ2[] f=new RationalDixonZ2[64]; for(int k=0;k<64;k++) { Rational[] v=new Rational[128]; Arrays.fill(v,Rational.ZERO); v[2*k]=Rational.ONE; f[k]=RationalDixonZ2.fromVector(new RationalVector(v)); }
        boolean hOk=true,alphaOk=true;
        for(int h=1;h<4;h++) { RationalDixonZ2 qh=RationalDixonZ2.basis(h,0); java.util.function.Function<RationalDixonZ2,RationalDixonZ2> D=z->{ // ad_{q_h} acting on the H factor of both blocks
                RationalDixonZ2 even=qh.multiply(evenPart(z)).subtract(evenPart(z).multiply(qh)),odd=oddCoeffAd(qh,z); return even.add(odd); };
            for(int a=0;a<64 && hOk;a++) for(int b=0;b<64 && hOk;b++) { RationalDixonZ2 x=f[a],y=f[b]; hOk=D.apply(x.multiply(y)).equals(D.apply(x).multiply(y).add(x.multiply(D.apply(y)))); } }
        for(int a=0;a<64 && alphaOk;a++) for(int b=0;b<64 && alphaOk;b++) alphaOk=f[a].multiply(f[b]).gradingInvolution().equals(f[a].gradingInvolution().multiply(f[b].gradingInvolution()));
        return new RationalMatrix(new Rational[][]{{Rational.of(g2.size()),Rational.of(der.size()),Rational.of(cent.size()),flag(equal),Rational.of(capDims[0]),Rational.of(capDims[1]),flag(hOk),flag(alphaOk)}});
    }
    private static RationalDixonZ2 evenPart(RationalDixonZ2 z) { RationalVector v=z.toVector(); Rational[] r=new Rational[128]; for(int i=0;i<128;i++) r[i]=i<64?v.get(i):Rational.ZERO; return RationalDixonZ2.fromVector(new RationalVector(r)); }
    /** ad_{q} on the H factor of the odd block: b u -> (q b - b q) u, computed through the native product (q b) u and (b u) q = b alpha(q) u = b q u. */
    private static RationalDixonZ2 oddCoeffAd(RationalDixonZ2 q,RationalDixonZ2 z) { RationalVector v=z.toVector(); Rational[] r=new Rational[128]; for(int i=0;i<128;i++) r[i]=i>=64?v.get(i):Rational.ZERO;
        RationalDixonZ2 bu=RationalDixonZ2.fromVector(new RationalVector(r)); return q.multiply(bu).subtract(bu.multiply(q)); }

    // ===================== Session 21 (Tasks 440-713). DA/O-only: complex-structure selection (A) and chiral protection / hypercharge /
    // order-zero / first-order / generation certificate (B). Shared: d-dimensional pairwise overlap identity (C), CST grading (E),
    // CFS conjugation symmetry (F). Two-Tier only: complete derivation algebra of the actual crossed product (D). =====================
    private static Rational frob(RationalMatrix a,RationalMatrix b) { Rational s=Rational.ZERO; for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) if(a.get(i,j).signum()!=0 && b.get(i,j).signum()!=0) s=s.add(a.get(i,j).multiply(b.get(i,j))); return s; }
    private static RationalVector vecOf(RationalMatrix a) { int n=a.rows(),m=a.columns(); Rational[] v=new Rational[n*m]; for(int i=0;i<n;i++) for(int j=0;j<m;j++) v[i*m+j]=a.get(i,j); return new RationalVector(v); }
    private static RationalMatrix rcomm(RationalMatrix a,RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    private static int stabDim(List<RationalMatrix> g,RationalMatrix x) { int n=x.rows(); Rational[][] eq=new Rational[n*n][g.size()];
        for(int a=0;a<g.size();a++) { RationalMatrix c=rcomm(g.get(a),x); for(int i=0;i<n*n;i++) eq[i][a]=c.get(i/n,i%n); } return new RationalMatrix(eq).nullspace().size(); }
    /** Task440-459 (DA/O ONLY). G2-Casimir selection of the orbit type of an orthogonal complex structure on the native octonions.
     * Theorem T441 (PROVED): Lambda^2 R^8 = so(8) = span{L_u} (+) span{R_u} (+) g2 (u imaginary), orthogonal for the trace form, and the g2 Casimir
     * Cas(X) = -sum G^{ab}[D_a,[D_b,X]] is lambda_1 on the first two summands and lambda_2 = 2 lambda_1 on g2. Hence F(J) = <J, Cas J> >= 8 lambda_1 for
     * every orthogonal complex structure (|J|^2 = 8) with equality iff J lies in span{L_u} + span{R_v}; Lemma T442: J = L_u + R_v with J^2 = -1 forces
     * u = 0 or v = 0 (apply J^2 to 1: uv real => v = t u; then (1-t)^2|u|^2 = (1+t)^2|u|^2 = 1 => t = 0). So argmin F = {+-L_u, +-R_u : |u| = 1}.
     * F is G2-invariant (selection of an ORBIT TYPE, the pointwise unit is a gauge choice) and invariant under octonion conjugation C, which commutes with
     * g2 and maps L_u to -R_u (O ~ O^op): the left/right orientation is not selected by any functional built from g2 (T443, NO-GO).
     * Rows (width 8): 0 [rank of L+R+g2 spans, flag mutual trace-orthogonality, lambda_1, lambda_2, flag Cas eigen-relations for all L_u,R_u,D,
     *    #J = L_u + R_v (u,v in {0,+-e_i}) with J^2 = -1, flag these are exactly +-L_e,+-R_e, dim g2];
     * 1 [min F = 8 lambda_1, F(J_mix) for J_mix = P L_7 P^T (P = transposition e1<->e2, not an automorphism), flag F(J_mix) > min, dim Stab_g2(L_7),
     *    dim Stab_g2(R_7), dim Stab_g2(J_mix), min and max of dim Stab over all +-L_{e_i},+-R_{e_i}];
     * 2 [flag C commutes with g2, flag C L_u C = -R_u for all u, flag F(CJC) = F(J) on all tested J, dim of the commutant of su(3)_{e7} in M_8(R),
     *    flag +-L_7,+-R_7 lie in the commutant, flag L_7 != +-R_7, flag F(L_7) = F(R_7), 0]. */
    public static RationalMatrix octonionComplexStructureSelectionCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        CCDRFinitePath.AlgebraicRoute rt=CCDRFinitePath.AlgebraicRoute.DAO;
        RationalMatrix[] Lm=new RationalMatrix[8],Rm=new RationalMatrix[8];
        for(int a=0;a<8;a++) { Lm[a]=carrierMultiplicationMatrix(rt,unitVector(8,a),true); Rm[a]=carrierMultiplicationMatrix(rt,unitVector(8,a),false); }
        List<RationalMatrix> g2=octonionDerivations(); int k=g2.size();
        List<RationalVector> sp=new ArrayList<>(); for(int a=1;a<8;a++) { sp.add(vecOf(Lm[a])); sp.add(vecOf(Rm[a])); } for(RationalMatrix d:g2) sp.add(vecOf(d));
        int rank=rankOf(sp,null);
        List<RationalMatrix> lspan=new ArrayList<>(),rspan=new ArrayList<>(); for(int a=1;a<8;a++) { lspan.add(Lm[a]); rspan.add(Rm[a]); }
        boolean orth=true; for(RationalMatrix d:g2) { for(RationalMatrix x:lspan) orth&=frob(d,x).signum()==0; for(RationalMatrix x:rspan) orth&=frob(d,x).signum()==0; }
        // L and R spans meet in 0 and are not orthogonal in general (frob(L_u,R_u) = 8 delta? ) -> only g2-orthogonality is asserted
        Rational[][] G=new Rational[k][k]; for(int a=0;a<k;a++) for(int b=0;b<k;b++) G[a][b]=frob(g2.get(a),g2.get(b));
        RationalMatrix Gi=new RationalMatrix(G).inverse();
        java.util.function.Function<RationalMatrix,RationalMatrix> cas=x->{ RationalMatrix s=zero(8);
            for(int a=0;a<k;a++) for(int b=0;b<k;b++) if(Gi.get(a,b).signum()!=0) s=s.subtract(rcomm(g2.get(a),rcomm(g2.get(b),x)).scale(Gi.get(a,b))); return s; };
        java.util.function.Function<RationalMatrix,Rational> eig=x->{ RationalMatrix c=cas.apply(x); for(int i=0;i<8;i++) for(int j=0;j<8;j++) if(x.get(i,j).signum()!=0) return c.get(i,j).divide(x.get(i,j)); return Rational.ZERO; };
        Rational l1=eig.apply(Lm[7]),l2=eig.apply(g2.get(0)); boolean casOk=true;
        for(int a=1;a<8;a++) { casOk&=cas.apply(Lm[a]).equals(Lm[a].scale(l1)); casOk&=cas.apply(Rm[a]).equals(Rm[a].scale(l1)); }
        for(RationalMatrix d:g2) casOk&=cas.apply(d).equals(d.scale(l2));
        RationalMatrix I8=RationalMatrix.identity(8),mI8=I8.scale(Rational.of(-1)); int ncs=0; boolean exactSet=true; List<RationalMatrix> cs=new ArrayList<>();
        for(int u=0;u<15;u++) for(int v=0;v<15;v++) { RationalMatrix J=zero(8);
            if(u>0) J=J.add(Lm[(u+1)/2].scale(Rational.of(u%2==1?1:-1))); if(v>0) J=J.add(Rm[(v+1)/2].scale(Rational.of(v%2==1?1:-1)));
            if(J.multiply(J).equals(mI8)) { ncs++; exactSet&=(u==0)!=(v==0); cs.add(J); } }
        Rational minF=null; for(RationalMatrix J:cs) { Rational f=frob(J,cas.apply(J)); if(minF==null || f.compareTo(minF)<0) minF=f; exactSet&=f.equals(l1.multiply(Rational.of(8))); }
        Rational[][] pm=new Rational[8][8]; for(Rational[] r:pm) Arrays.fill(r,Rational.ZERO); for(int i=0;i<8;i++) pm[i==1?2:i==2?1:i][i]=Rational.ONE;
        RationalMatrix P=new RationalMatrix(pm),Jmix=P.multiply(Lm[7]).multiply(P.transpose());
        boolean mixCs=Jmix.multiply(Jmix).equals(mI8) && Jmix.transpose().multiply(Jmix).equals(I8);
        Rational fMix=frob(Jmix,cas.apply(Jmix));
        int sL=stabDim(g2,Lm[7]),sR=stabDim(g2,Rm[7]),sMix=stabDim(g2,Jmix),smin=99,smax=0;
        for(int a=1;a<8;a++) for(RationalMatrix x:new RationalMatrix[]{Lm[a],Rm[a]}) { int s=stabDim(g2,x); smin=Math.min(smin,s); smax=Math.max(smax,s); }
        Rational[][] cm=new Rational[8][8]; for(Rational[] r:cm) Arrays.fill(r,Rational.ZERO); cm[0][0]=Rational.ONE; for(int i=1;i<8;i++) cm[i][i]=Rational.of(-1);
        RationalMatrix C=new RationalMatrix(cm); boolean cg2=true,cLR=true,cF=true;
        for(RationalMatrix d:g2) cg2&=C.multiply(d).equals(d.multiply(C));
        for(int a=1;a<8;a++) cLR&=C.multiply(Lm[a]).multiply(C).equals(Rm[a].scale(Rational.of(-1)));
        List<RationalMatrix> test=new ArrayList<>(cs); test.add(Jmix); for(RationalMatrix J:test) { RationalMatrix cj=C.multiply(J).multiply(C); cF&=frob(cj,cas.apply(cj)).equals(frob(J,cas.apply(J))); }
        // su(3)_{e7} = Stab_g2(e7) and its commutant in M_8(R)
        Rational[][] eq=new Rational[8][k]; for(int i=0;i<8;i++) for(int a=0;a<k;a++) eq[i][a]=g2.get(a).get(i,7);
        List<RationalMatrix> su3=new ArrayList<>(); for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(8); for(int a=0;a<k;a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); su3.add(s); }
        List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix s:su3) for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Rational[] r=new Rational[64]; Arrays.fill(r,Rational.ZERO);
            for(int m=0;m<8;m++) { r[i*8+m]=r[i*8+m].add(s.get(m,j)); r[m*8+j]=r[m*8+j].subtract(s.get(i,m)); } rows.add(r); } // (X s - s X)_ij
        int commDim=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
        boolean inComm=true; for(RationalMatrix x:new RationalMatrix[]{Lm[7],Rm[7]}) for(RationalMatrix s:su3) inComm&=rcomm(s,x).equals(zero(8));
        boolean distinct=!Lm[7].equals(Rm[7]) && !Lm[7].equals(Rm[7].scale(Rational.of(-1)));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(rank),flag(orth),l1,l2,flag(casOk),Rational.of(ncs),flag(exactSet),Rational.of(k)},
            {minF,fMix,flag(mixCs && fMix.compareTo(minF)>0),Rational.of(sL),Rational.of(sR),Rational.of(sMix),Rational.of(smin),Rational.of(smax)},
            {flag(cg2),flag(cLR),flag(cF),Rational.of(commDim),flag(inComm),flag(distinct),flag(frob(Lm[7],cas.apply(Lm[7])).equals(frob(Rm[7],cas.apply(Rm[7])))),Rational.ZERO}});
    }
    /** complex-linear equations (each Rational[nu][] complex coefficients, null = 0) -> dim_C of the solution space. */
    private static int cNullity(List<Rational[][]> eqs,int nu) {
        if(eqs.isEmpty()) return nu; List<Rational[]> rows=new ArrayList<>(); Set<String> seen=new HashSet<>();
        for(Rational[][] e:eqs) { Rational[] re=new Rational[2*nu],im=new Rational[2*nu]; Arrays.fill(re,Rational.ZERO); Arrays.fill(im,Rational.ZERO); boolean nz=false;
            for(int k=0;k<nu;k++) if(e[k]!=null && (e[k][0].signum()!=0 || e[k][1].signum()!=0)) { nz=true; re[k]=e[k][0]; re[nu+k]=e[k][1].negate(); im[k]=e[k][1]; im[nu+k]=e[k][0]; }
            if(!nz) continue; for(Rational[] r:new Rational[][]{re,im}) if(seen.add(Arrays.toString(r))) rows.add(r); }
        if(rows.isEmpty()) return nu;
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size()/2;
    }
    private static void addC(Rational[][] row,int k,Rational[] c) { if(c[0].signum()==0 && c[1].signum()==0) return; row[k]=row[k]==null?c:gadd(row[k],c); }
    /** equations sum_t sign_t (A_t X B_t) = 0 for X (n x m unknown, index i*m+j); A_t n x n, B_t m x m. */
    private static List<Rational[][]> sandwich(List<Rational[][][]> as,List<Rational[][][]> bs,int[] signs,int n,int m) {
        List<Rational[][]> out=new ArrayList<>();
        for(int p=0;p<n;p++) for(int q=0;q<m;q++) { Rational[][] row=new Rational[n*m][];
            for(int t=0;t<as.size();t++) { Rational[][][] A=as.get(t),B=bs.get(t); Rational[] sg=gq(Rational.of(signs[t]),Rational.ZERO);
                for(int r=0;r<n;r++) { Rational[] a=A[p][r]; if(a[0].signum()==0 && a[1].signum()==0) continue;
                    for(int s=0;s<m;s++) { Rational[] b=B[s][q]; if(b[0].signum()==0 && b[1].signum()==0) continue; addC(row,r*m+s,gmul(sg,gmul(a,b))); } } }
            out.add(row); }
        return out;
    }
    private static Rational[][][] subBlock(Rational[][][] a,int off,int n) { Rational[][][] b=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) b[i][j]=a[off+i][off+j]; return b; }
    private static Rational[][][] diagI(Rational[] y) { int n=y.length; Rational[][][] d=gzeroM(n); for(int i=0;i<n;i++) d[i][i]=gq(Rational.ZERO,y[i]); return d; }
    /** dim_C of {X : V_L -> V_R | X g_L = g_R X for all generators} (gens block diagonal 16x16). */
    private static int homLR(List<Rational[][][]> gens) {
        List<Rational[][]> eqs=new ArrayList<>(); Rational[][][] I=gmatId(8);
        for(Rational[][][] g:gens) eqs.addAll(sandwich(Arrays.asList(I,subBlock(g,8,8)),Arrays.asList(subBlock(g,0,8),I),new int[]{1,-1},8,8));
        return cNullity(eqs,64);
    }
    /** dim_C of the Majorana channel {M : V -> conj V | M g + g^T M = 0 for all g, eps'' gamma_i = -gamma_j on the support, M^T = eps M},
     * optionally restricted to rows/columns in the sector pair (s1,s2) (both orders). */
    private static int majoranaDim(List<Rational[][][]> gens,Rational[] y,int ee,int ss,int s1,int s2) {
        int n=16; int[][] uid=new int[n][n],usg=new int[n][n]; for(int[] r:uid) Arrays.fill(r,-1); int nu=0;
        for(int i=0;i<n;i++) for(int j=i;j<n;j++) { int gi=i<8?1:-1,gj=j<8?1:-1; if(ss*gi!=-gj) continue; if(y[i].add(y[j]).signum()!=0) continue; if(i==j && ee!=1) continue;
            if(s1>=0) { int a=chiralSector(i),b=chiralSector(j); if(!((a==s1 && b==s2) || (a==s2 && b==s1))) continue; }
            uid[i][j]=nu; usg[i][j]=1; uid[j][i]=nu; usg[j][i]=ee; nu++; }
        if(nu==0) return 0;
        List<Rational[][]> eqs=new ArrayList<>(); List<Rational[][][]> all=new ArrayList<>(gens); all.add(diagI(y));
        for(Rational[][][] g:all) for(int p=0;p<n;p++) for(int q=0;q<n;q++) { Rational[][] row=new Rational[nu][];
            for(int r=0;r<n;r++) { if(uid[p][r]>=0) addC(row,uid[p][r],gmul(gq(Rational.of(usg[p][r]),Rational.ZERO),g[r][q])); if(uid[r][q]>=0) addC(row,uid[r][q],gmul(gq(Rational.of(usg[r][q]),Rational.ZERO),g[r][p])); }
            eqs.add(row); }
        return cNullity(eqs,nu);
    }
    private static int[] koDims(List<Rational[][][]> gens,Rational[] y) { int[] d=new int[4]; // index KO/2: 0,1(KO2),2(KO4),3(KO6)
        for(int ee:new int[]{1,-1}) for(int ss:new int[]{1,-1}) { int kod=ee==1?(ss==1?0:6):(ss==1?4:2); d[kod/2]=majoranaDim(gens,y,ee,ss,-1,-1); } return d; }
    /** Task460-534 (DA/O ONLY). Chiral protection, the complete native u(1) anomaly variety, Majorana-channel hypercharge selection, order zero /
     * first order on V + conj V, and generation homogeneity, on the native module V = O^2_L + O^2_R (complex form C^4 (x) C^2 per chirality).
     * T460 (EXACT FINITE + PROVED): of the 15 Gamma-compatible su(2) embeddings exactly 4 are nonabelian-protected (Hom_{su3+su2}(V_L,V_R) = 0) and
     *   these 4 are all free of the global SU(2) anomaly; each is carried to the SM pattern (1,1,0,0) by block flips (chi,y) -> (-chi,-y), which
     *   preserve every anomaly polynomial; so 'one chirality' (T353) is replaced by the convention-free hypothesis 'chiral protection'.
     * T507 (PROVED, exact): on the 6-dim diagonal u(1) commutant of su(3)+su(2)_SM the linear anomaly conditions leave the 3-space
     *   u = Q+a, d = Q-a, L = -3Q, e = -3Q+b, nu = -3Q-b, and the cubic anomaly is 18 Q (b^2 - a^2): the anomaly-free set is the union of three planes
     *   Pi_SM = span(Y_SM, B-L) (b = -a), its R-singlet label swap Pi' (b = a) and the left-blind plane Pi_0 (Q = 0).
     * T509 (PROVED): a nonzero Majorana channel V -> conj V needs eps'' = -1; on Pi_SM (Y = x Y_SM + z (B-L)) the candidate sector pairs are
     *   (nu,nu), (e,e) [eps = +1], (e,nu) [both eps], (L,L) [eps = -1], giving rays z = 0 (Y_SM), z = -x (Y_SM - (B-L)) and x = -2z (T3R, left-blind).
     *   Hence anomaly freedom + Majorana channel + not left-blind => Y in R*Y_SM up to the R-label convention, and KO = 6 (eps = +1) for a
     *   nondegenerate Majorana block with an odd number of generations.
     * T476 (PROVED): for the diagonal gauge representation pi = g (+) conj g, J pi(b) J^-1 = pi(b) for both signs eps, so the order-zero condition
     *   forces a commutative algebra (T365 explained); a split rho (+) conj sigma with [rho, sigma] = 0 is required. T478 (EXACT FINITE): first-order
     *   D_LR spaces have dim_C 8 (weak/colour split), 8 (reversed), 64 (all-left, vacuous); the split solutions commute with su(3) and B-L.
     * T525 (PROVED): every condition used is homogeneous in N_g; N_g is not selected.
     * Rows (width 8): 0 [#embeddings, #Witten-safe, #protected, #protected and Witten-safe, bitmask over bits of protected+Witten, flag all map to (1,1,0,0) by
     *    block flips, flag anomaly polynomials invariant under block flips (exact test charges), #one-chirality and Witten-safe];
     * 1 [dim diagonal u(1) commutant (SM pattern), dim linear-anomaly-free, flag (Q,a,b) parametrisation exact, flag cubic = 18 Q (b^2-a^2) on the 4^3 grid,
     *    flag Y_SM and B-L in Pi_SM, flag Pi_0 left-blind, flag R-singlet label swap maps Pi_SM to Pi', #planes];
     * 2 [Majorana dims for Y_SM at KO 0,2,4,6, then for Y_SM - (B-L) at KO 0,2,4,6]; 3 [same for T3R and for B-L];
     * 4 [#candidate sector pairs (y = 0, eps'' = -1), bitmask of candidate pairs (bit 6 s1 + s2, s1 <= s2), #distinct rays in Pi_SM, #not left-blind,
     *    flag Y_SM among them, flag the other is the R-label swap image of -Y_SM, flag Y_SM admits a Majorana block only at KO 6, 0];
     * 5 [flag J pi J^-1 = pi on the diagonal rep (both eps), flag order zero fails on the diagonal rep, flag order zero holds on the split, dim first-order
     *    split, reversed, all-left, flag split solutions commute with su(3) and B-L, dim of the Ad-gauge u(1) span of the split];
     * 6 [Witten-safe mask N_g = 1..4, KO6 nondegenerate mask, KO2 nondegenerate mask, flag linear-anomaly-free dim = 3 for N_g = 1..4 (universal charges),
     *    dim linear-anomaly-free for generation-dependent charges at N_g = 2, flag no N_g selected, 0, 0]. */
    public static RationalMatrix octonionChiralProtectionHyperchargeCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        int n=16; List<Rational[][][]> t3=octonionComplexColour(); Rational[][][][] pa=pauliHalfI();
        Rational[][][] Ps=gzeroM(4),Pc=gzeroM(4); Ps[0][0]=gq(Rational.ONE,Rational.ZERO); for(int i=1;i<4;i++) Pc[i][i]=gq(Rational.ONE,Rational.ZERO);
        List<Rational[][][]> su3V=new ArrayList<>(); for(Rational[][][] t:t3) { Rational[][][] f=kronM(t,gmatId(2)); su3V.add(blockC(f,f)); }
        Rational[] gam=new Rational[n]; for(int i=0;i<n;i++) gam[i]=Rational.of(i<8?1:-1);
        // ---- row 0: protection census
        int emb=0,witten=0,prot=0,protW=0,oneW=0; long mask=0; boolean flipOk=true,flipInv=true; List<Rational[][][]> smGens=null;
        Random rng=new Random(440);
        for(int bits=1;bits<16;bits++) { int cL=bits&1,sL=(bits>>1)&1,cR=(bits>>2)&1,sR=(bits>>3)&1; emb++;
            Rational[][][] wL=gaddM(gscaleM(Pc,gq(Rational.of(cL),Rational.ZERO)),gscaleM(Ps,gq(Rational.of(sL),Rational.ZERO))),wR=gaddM(gscaleM(Pc,gq(Rational.of(cR),Rational.ZERO)),gscaleM(Ps,gq(Rational.of(sR),Rational.ZERO)));
            List<Rational[][][]> gens=new ArrayList<>(su3V); for(int a=0;a<3;a++) gens.add(blockC(kronM(wL,pa[a]),kronM(wR,pa[a])));
            if(bits==3) smGens=gens;
            int d=3*cL+sL+3*cR+sR; boolean w=d%2==0,p=homLR(gens)==0,one=(cL+sL==0)!=(cR+sR==0);
            if(w) witten++; if(p) prot++; if(p && w) { protW++; mask|=1L<<bits;
                boolean reach=false; for(int fc=0;fc<2;fc++) for(int fs=0;fs<2;fs++) { int c1=fc==1?cR:cL,c2=fc==1?cL:cR,s1=fs==1?sR:sL,s2=fs==1?sL:sR; reach|=c1==1 && s1==1 && c2==0 && s2==0; } flipOk&=reach; }
            if(one && w) oneW++; }
        // block flips preserve the anomaly polynomials (sector form: blocks (chi, colour mult, doublet mult))
        for(int trial=0;trial<6;trial++) { Rational[] y=new Rational[4]; int[] chi={1,1,-1,-1},col={3,1,3,1}; for(int b=0;b<4;b++) y[b]=Rational.of(rng.nextInt(11)-5,1+rng.nextInt(4));
            for(int f=0;f<16;f++) { Rational a1=Rational.ZERO,a3=Rational.ZERO,b1=Rational.ZERO,b3=Rational.ZERO;
                for(int b=0;b<4;b++) { int c=chi[b],c2=((f>>b)&1)==1?-c:c; Rational yb=((f>>b)&1)==1?y[b].negate():y[b];
                    a1=a1.add(y[b].multiply(Rational.of(c*col[b]))); a3=a3.add(y[b].pow(3).multiply(Rational.of(c*col[b]))); b1=b1.add(yb.multiply(Rational.of(c2*col[b]))); b3=b3.add(yb.pow(3).multiply(Rational.of(c2*col[b]))); }
                flipInv&=a1.equals(b1) && a3.equals(b3); } }
        // ---- row 1: complete diagonal u(1) commutant of su(3)+su(2)_SM and its anomaly variety
        List<Rational[]> dr=new ArrayList<>();
        for(Rational[][][] g:smGens) for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(i!=j && (g[i][j][0].signum()!=0 || g[i][j][1].signum()!=0)) { Rational[] r=new Rational[n]; Arrays.fill(r,Rational.ZERO); r[i]=Rational.ONE; r[j]=Rational.of(-1); dr.add(r); }
        List<RationalVector> diag=new RationalMatrix(dr.toArray(new Rational[0][])).nullspace(); int dimDiag=diag.size();
        int k3=t3.size(); Rational[][] Gm=new Rational[k3][k3]; for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) Gm[a][b]=gtrace(gmatMul(t3.get(a),t3.get(b)))[0];
        RationalMatrix Gi=new RationalMatrix(Gm).inverse(); Rational[][][] C3=gzeroM(n);
        for(int a=0;a<k3;a++) for(int b=0;b<k3;b++) if(Gi.get(a,b).signum()!=0) C3=gaddM(C3,gscaleM(gmatMul(su3V.get(a),su3V.get(b)),gq(Gi.get(a,b),Rational.ZERO)));
        Rational[][][] C2L=gzeroM(n); for(int a=0;a<3;a++) { Rational[][][] T=blockC(kronM(gmatId(4),pa[a]),gzeroM(8)); C2L=gaddM(C2L,gmatMul(T,T)); }
        final Rational[][][] C3f=C3,C2Lf=C2L;
        java.util.function.Function<Rational[],Rational[]> lin=y->{ Rational g0=Rational.ZERO,g3=Rational.ZERO,g2s=Rational.ZERO;
            for(int i=0;i<n;i++) { g0=g0.add(gam[i].multiply(y[i])); g3=g3.add(gam[i].multiply(C3f[i][i][0]).multiply(y[i])); g2s=g2s.add(gam[i].multiply(C2Lf[i][i][0]).multiply(y[i])); } return new Rational[]{g0,g3,g2s}; };
        Rational[][] lm=new Rational[3][dimDiag]; for(int c=0;c<dimDiag;c++) { Rational[] y=new Rational[n]; for(int i=0;i<n;i++) y[i]=diag.get(c).get(i); Rational[] l=lin.apply(y); for(int r=0;r<3;r++) lm[r][c]=l[r]; }
        int dimFree=new RationalMatrix(lm).nullspace().size();
        java.util.function.Function<Rational[],Rational> cubic=y->{ Rational s=Rational.ZERO; for(int i=0;i<n;i++) s=s.add(gam[i].multiply(y[i].pow(3))); return s; };
        java.util.function.Function<Rational[],Rational[]> qab=t->{ Rational Q=t[0],a=t[1],b=t[2]; Rational[] y=new Rational[n];
            for(int i=0;i<n;i++) { int s=chiralSector(i); y[i]=s==0?Q:s==1?Q.multiply(Rational.of(-3)):s==2?Q.add(a):s==3?Q.subtract(a):s==5?Q.multiply(Rational.of(-3)).add(b):Q.multiply(Rational.of(-3)).subtract(b); } return y; };
        boolean param=true,cub=true; List<RationalVector> pv=new ArrayList<>();
        for(int Q=-1;Q<=2;Q++) for(int a=-1;a<=2;a++) for(int b=-1;b<=2;b++) { Rational[] y=qab.apply(new Rational[]{Rational.of(Q),Rational.of(a),Rational.of(b)});
            Rational[] l=lin.apply(y); param&=l[0].signum()==0 && l[1].signum()==0 && l[2].signum()==0;
            List<RationalVector> t=new ArrayList<>(diag); int r0=rankOf(t,null); t.add(new RationalVector(y)); param&=rankOf(t,null)==r0;
            cub&=cubic.apply(y).equals(Rational.of(18*Q*(b*b-a*a))); pv.add(new RationalVector(y)); }
        param&=rankOf(pv,null)==dimFree;
        Rational[] ySM={Rational.of(1,6),Rational.of(-1,2),Rational.of(2,3),Rational.of(-1,3),Rational.ZERO,Rational.of(-1)},yBL={Rational.of(1,3),Rational.of(-1),Rational.of(1,3),Rational.of(1,3),Rational.of(-1),Rational.of(-1)};
        java.util.function.BiFunction<Rational,Rational,Rational[]> ray=(x,z)->{ Rational[] y=new Rational[n]; for(int i=0;i<n;i++) { int s=chiralSector(i); y[i]=ySM[s].multiply(x).add(yBL[s].multiply(z)); } return y; };
        Rational[] YSM=ray.apply(Rational.ONE,Rational.ZERO),YBL=ray.apply(Rational.ZERO,Rational.ONE),Yp=ray.apply(Rational.ONE,Rational.of(-1)),T3R=ray.apply(Rational.ONE,Rational.of(-1,2));
        boolean inPi=Arrays.equals(YSM,qab.apply(new Rational[]{Rational.of(1,6),Rational.of(1,2),Rational.of(-1,2)})) && Arrays.equals(YBL,qab.apply(new Rational[]{Rational.of(1,3),Rational.ZERO,Rational.ZERO}));
        boolean blind=true; for(int a=-1;a<=2;a++) for(int b=-1;b<=2;b++) { Rational[] y=qab.apply(new Rational[]{Rational.ZERO,Rational.of(a),Rational.of(b)}); for(int i=0;i<8;i++) blind&=y[i].signum()==0; }
        boolean swap=true; for(int a=-2;a<=2;a++) for(int Q=-1;Q<=1;Q++) { Rational[] y=qab.apply(new Rational[]{Rational.of(Q),Rational.of(a),Rational.of(-a)}),ys=y.clone(); ys[8]=y[9]; ys[9]=y[8];
            swap&=Arrays.equals(ys,qab.apply(new Rational[]{Rational.of(Q),Rational.of(a),Rational.of(a)})); }
        // ---- rows 2,3: Majorana channel per KO sign pair
        int[] kSM=koDims(smGens,YSM),kP=koDims(smGens,Yp),kT=koDims(smGens,T3R),kB=koDims(smGens,YBL);
        // ---- row 4: candidate sector pairs and the selected rays on Pi_SM
        Rational[] zero16=new Rational[n]; Arrays.fill(zero16,Rational.ZERO); int ncand=0; long cmask=0; List<Rational[]> rays=new ArrayList<>();
        for(int s1=0;s1<6;s1++) for(int s2=s1;s2<6;s2++) { int dd=majoranaDim(smGens,zero16,1,-1,s1,s2)+majoranaDim(smGens,zero16,-1,-1,s1,s2); if(dd==0) continue; ncand++; cmask|=1L<<(6*s1+s2);
            Rational fx=ySM[s1].add(ySM[s2]),fz=yBL[s1].add(yBL[s2]); Rational[] r={fz,fx.negate()}; if(r[0].signum()<0 || (r[0].signum()==0 && r[1].signum()<0)) r=new Rational[]{r[0].negate(),r[1].negate()};
            boolean dup=false; for(Rational[] q:rays) dup|=q[0].multiply(r[1]).equals(q[1].multiply(r[0])); if(!dup) rays.add(r); }
        int nonBlind=0; boolean hasSM=false,otherSwap=true;
        Rational[] swSM=new Rational[n]; for(int i=0;i<n;i++) { int j=i>=8?(i^1):i; swSM[i]=YSM[j].negate(); }
        for(Rational[] r:rays) { Rational[] y=ray.apply(r[0],r[1]); boolean lb=true; for(int i=0;i<8;i++) lb&=y[i].signum()==0; if(lb) continue; nonBlind++;
            if(r[1].signum()==0) { hasSM=true; continue; }
            Rational c=null; boolean prop=true; for(int i=0;i<n;i++) { if(swSM[i].signum()==0) { prop&=y[i].signum()==0; continue; } Rational q=y[i].divide(swSM[i]); if(c==null) c=q; else prop&=q.equals(c); } otherSwap&=prop; }
        boolean ko6only=kSM[3]>0 && kSM[0]==0 && kSM[1]==0 && kSM[2]==0;
        // ---- row 5: order zero and first order on V + conj V
        List<Rational[][][]> gensY=new ArrayList<>(smGens); gensY.add(diagI(YSM));
        boolean jTriv=true; for(int ee:new int[]{1,-1}) { Rational[][][] M=gzeroM(2*n),Mi=gzeroM(2*n);
            for(int i=0;i<n;i++) { M[i][n+i]=gq(Rational.of(ee),Rational.ZERO); M[n+i][i]=gq(Rational.ONE,Rational.ZERO); Mi[i][n+i]=gq(Rational.ONE,Rational.ZERO); Mi[n+i][i]=gq(Rational.of(ee),Rational.ZERO); }
            for(Rational[][][] g:gensY) { Rational[][][] pi=blockC(g,conjM(g)); jTriv&=gEq(gmatMul(gmatMul(M,conjM(pi)),Mi),pi); } }
        boolean ozFails=false; for(Rational[][][] a:su3V) for(Rational[][][] b:su3V) ozFails|=!gEq(gcomm(a,b),gzeroM(n));
        Rational[] bl=new Rational[n],t3r=new Rational[n]; for(int i=0;i<n;i++) { int s=chiralSector(i); bl[i]=yBL[s]; t3r[i]=i<8?Rational.ZERO:(i%2==0?Rational.of(1,2):Rational.of(-1,2)); }
        List<Rational[][][]> rho=new ArrayList<>(),sig=new ArrayList<>(); for(int a=0;a<3;a++) rho.add(blockC(kronM(gmatId(4),pa[a]),gzeroM(8))); rho.add(diagI(t3r)); rho.add(gmatId(n));
        sig.addAll(su3V); sig.add(diagI(bl)); sig.add(gmatId(n));
        boolean ozSplit=true; for(Rational[][][] a:rho) for(Rational[][][] b:sig) ozSplit&=gEq(gcomm(a,b),gzeroM(n));
        List<Rational[][][]> allL=new ArrayList<>(); allL.addAll(rho); allL.addAll(sig);
        int foSplit=firstOrderDim(rho,sig,false),foRev=firstOrderDim(sig,rho,false),foAll=firstOrderDim(allL,Collections.singletonList(gmatId(n)),false),foSplitC=firstOrderDim(rho,sig,true);
        List<RationalVector> u1=new ArrayList<>(); u1.add(new RationalVector(t3r)); u1.add(new RationalVector(bl)); int adU1=rankOf(u1,null);
        List<RationalVector> u1p=new ArrayList<>(u1); u1p.add(new RationalVector(YSM)); boolean adEqPi=rankOf(u1p,null)==2; u1p.add(new RationalVector(YBL)); adEqPi&=rankOf(u1p,null)==2;
        // ---- row 6: generations (sector level; every functional is N_g-homogeneous)
        int wMask=0,ko6Mask=0,ko2Mask=0; boolean univ=true;
        for(int ng=1;ng<=4;ng++) { if((4*ng)%2==0) wMask|=1<<(ng-1); ko6Mask|=1<<(ng-1); if(ng%2==0) ko2Mask|=1<<(ng-1);
            Rational[][] lg=new Rational[3][dimDiag]; for(int c=0;c<dimDiag;c++) for(int r=0;r<3;r++) lg[r][c]=lm[r][c].multiply(Rational.of(ng)); univ&=new RationalMatrix(lg).nullspace().size()==3; }
        Rational[][] l2=new Rational[3][2*dimDiag]; for(int c=0;c<dimDiag;c++) for(int r=0;r<3;r++) { l2[r][c]=lm[r][c]; l2[r][dimDiag+c]=lm[r][c]; }
        int dimGen2=new RationalMatrix(l2).nullspace().size();
        return new RationalMatrix(new Rational[][]{
            {Rational.of(emb),Rational.of(witten),Rational.of(prot),Rational.of(protW),Rational.of(mask),flag(flipOk),flag(flipInv),Rational.of(oneW)},
            {Rational.of(dimDiag),Rational.of(dimFree),flag(param),flag(cub),flag(inPi),flag(blind),flag(swap),Rational.of(3)},
            {Rational.of(kSM[0]),Rational.of(kSM[1]),Rational.of(kSM[2]),Rational.of(kSM[3]),Rational.of(kP[0]),Rational.of(kP[1]),Rational.of(kP[2]),Rational.of(kP[3])},
            {Rational.of(kT[0]),Rational.of(kT[1]),Rational.of(kT[2]),Rational.of(kT[3]),Rational.of(kB[0]),Rational.of(kB[1]),Rational.of(kB[2]),Rational.of(kB[3])},
            {Rational.of(ncand),Rational.of(cmask),Rational.of(rays.size()),Rational.of(nonBlind),flag(hasSM),flag(otherSwap),flag(ko6only),Rational.ZERO},
            {flag(jTriv),flag(ozFails),flag(ozSplit),Rational.of(foSplit),Rational.of(foRev),Rational.of(foAll),flag(foSplitC==foSplit),Rational.of(adEqPi?adU1:-adU1)},
            {Rational.of(wMask),Rational.of(ko6Mask),Rational.of(ko2Mask),flag(univ),Rational.of(dimGen2),flag(wMask==15 && ko6Mask==15),Rational.ZERO,Rational.ZERO}});
    }
    /** dim_C of first-order D_LR : V_L -> V_R with [[D, rho(a)], sigma(b)] = 0 for all generators; if commuteSigma also D sigma_L = sigma_R D. */
    private static int firstOrderDim(List<Rational[][][]> rho,List<Rational[][][]> sig,boolean commuteSigma) {
        List<Rational[][]> eqs=new ArrayList<>(); Rational[][][] I=gmatId(8);
        for(Rational[][][] a:rho) for(Rational[][][] b:sig) { Rational[][][] rL=subBlock(a,0,8),rR=subBlock(a,8,8),sL=subBlock(b,0,8),sR=subBlock(b,8,8);
            eqs.addAll(sandwich(Arrays.asList(I,rR,sR,gmatMul(sR,rR)),Arrays.asList(gmatMul(rL,sL),sL,rL,I),new int[]{1,-1,-1,1},8,8)); }
        if(commuteSigma) for(Rational[][][] b:sig) eqs.addAll(sandwich(Arrays.asList(I,subBlock(b,8,8)),Arrays.asList(subBlock(b,0,8),I),new int[]{1,-1},8,8));
        return cNullity(eqs,64);
    }
    private static Rational[][][] gsubM(Rational[][][] a,Rational[][][] b) { return gaddM(a,gscaleM(b,gq(Rational.of(-1),Rational.ZERO))); }
    private static Rational ratSqrtUpper(Rational x) { if(x.signum()<=0) return Rational.ZERO; double d=Math.sqrt(new java.math.BigDecimal(x.numerator()).divide(new java.math.BigDecimal(x.denominator()),java.math.MathContext.DECIMAL64).doubleValue()); long den=1L<<30; Rational r=Rational.of((long)Math.ceil(d*den)+1,den); while(r.multiply(r).compareTo(x)<0) r=r.add(Rational.of(1,den)); return r; }
    private static RationalMatrix[] reIm(Rational[][][] a) { int n=a.length; Rational[][] re=new Rational[n][n],im=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { re[i][j]=a[i][j][0]; im[i][j]=a[i][j][1]; } return new RationalMatrix[]{new RationalMatrix(re),new RationalMatrix(im)}; }
    private static Rational[][] su2Rational(Rational p1,Rational p2,Rational p3) { Rational s=p1.multiply(p1).add(p2.multiply(p2)).add(p3.multiply(p3)),den=Rational.ONE.add(s);
        Rational a=Rational.ONE.subtract(s).divide(den),b=p1.multiply(Rational.of(2)).divide(den),c=p2.multiply(Rational.of(2)).divide(den),d=p3.multiply(Rational.of(2)).divide(den);
        return new Rational[][]{gq(a,b),gq(c,d),gq(c.negate(),d),gq(a,b.negate())}; }
    /** Task490-504 (shared CDT overlap; P1/P4 use). Theorem T491 (PROVED; identity EXACT FINITE here): for the Wilson kernel X = D_W - 1 on any
     * d-dimensional periodic hypercubic lattice with unitary links, with a_mu = 1 - (T_mu + T_mu^*)/2, s_mu = (T_mu - T_mu^*)/(2i),
     *   H^2 = X^* X = 1 + sum_{mu<nu} P_{mu nu},  P = {a_mu,a_nu} + gamma_mu gamma_nu [s_mu,s_nu] + i gamma_mu [a_nu,s_mu] + i gamma_nu [a_mu,s_nu]
     * (uses only a_mu^2 + s_mu^2 = 2 a_mu). Each commutator is bounded by eps = max ||1 - U_p|| and {a_mu,a_nu} >= -2 eps, so P >= -5 eps and
     *   H^2 >= 1 - (5/2) d (d-1) eps  (2D: 1 - 5 eps, improving T335's 1 - 7 eps; 4D: 1 - 30 eps, the Hernandez-Jansen-Luscher bound).
     * The sharper per-pair constant 2 + sqrt 2 is due to Neuberger (hep-lat/9911004); T335/T491 are NOT optimal.
     * Input [d 2|4, L, N 1|2, den, seed] (4D: L = 2, N = 1). Rows (width 8):
     * (exact inertia certificates only for d = 2; for d = 4 the flags are 0, gap 0, index 0 and n_0 = -1)
     * 0 [d, L, N, dim, flag exact identity, flag P_{01} + 5 eps_hat >= 0 (exact inertia), flag H^2 >= 1 - (5/2) d(d-1) eps_hat, flag H^2 >= 1 - (2+sqrt2)^+ d(d-1)/2 eps_hat];
     * 1 [eps_hat^2 (exact max ||1-U_p||^2), eps_hat (rational upper bound), 1 - (5/2) d(d-1) eps_hat, certified gap of H (dyadic), overlap index, n_0(H), (5/2) d(d-1), 0]. */
    public static RationalMatrix cdtOverlapPairwiseAdmissibilityCertificate(int d,int L,int N,int den,int seed) {
        if(!((d==2 && L>=2 && L<=4 && (N==1 || N==2)) || (d==4 && L==2 && N==1)) || den<2 || den>100000) throw MathFailure.invalid("d=2 (L 2..4, N 1|2) or d=4 (L=2, N=1); den >= 2");
        Random rng=new Random(seed); int[] dims=new int[d]; Arrays.fill(dims,L); int V=1; for(int x:dims) V*=x; int S=d==2?2:4,n=S*N*V;
        Rational[][][][][] U=new Rational[d][V][N][N][];
        for(int mu=0;mu<d;mu++) for(int s=0;s<V;s++) { if(N==1) U[mu][s][0][0]=unitPoint(Rational.of(rng.nextInt(7)-3,den));
            else { Rational[][] q=su2Rational(Rational.of(rng.nextInt(7)-3,den),Rational.of(rng.nextInt(7)-3,den),Rational.of(rng.nextInt(7)-3,den)); U[mu][s][0][0]=q[0]; U[mu][s][0][1]=q[1]; U[mu][s][1][0]=q[2]; U[mu][s][1][1]=q[3]; } }
        RationalMatrix[] hk=wilsonDiracKernelD(dims,N,U,Rational.ONE); Rational[][][] H=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) H[i][j]=gq(hk[0].get(i,j),hk[1].get(i,j));
        Rational[][][][] gam=gammaMatrices(d); int[] g5=d==2?new int[]{1,-1}:new int[]{1,1,-1,-1};
        Rational[][][][] T=new Rational[d][][][],Gm=new Rational[d][][][]; Rational[][][] G5=gzeroM(n);
        for(int mu=0;mu<d;mu++) { T[mu]=gzeroM(n); Gm[mu]=gzeroM(n); }
        for(int s=0;s<V;s++) { int[] x=siteCoords(s,dims);
            for(int a=0;a<S;a++) for(int c=0;c<N;c++) { int i=(s*S+a)*N+c; G5[i][i]=gq(Rational.of(g5[a]),Rational.ZERO); for(int mu=0;mu<d;mu++) for(int b=0;b<S;b++) Gm[mu][i][(s*S+b)*N+c]=gam[mu][a][b]; }
            for(int mu=0;mu<d;mu++) { int[] y=x.clone(); y[mu]=(y[mu]+1)%L; int t=siteIndex(y,dims);
                for(int a=0;a<S;a++) for(int c=0;c<N;c++) for(int e=0;e<N;e++) T[mu][(s*S+a)*N+c][(t*S+a)*N+e]=U[mu][s][c][e]; } }
        Rational[][][] X=gmatMul(G5,H),H2=gmatMul(gmatAdj(X),X),I=gmatId(n),R=gmatId(n),half=gscaleM(I,gq(Rational.of(1,2),Rational.ZERO));
        Rational[][][][] A=new Rational[d][][][],Sx=new Rational[d][][][];
        for(int mu=0;mu<d;mu++) { Rational[][][] Td=gmatAdj(T[mu]); A[mu]=gsubM(I,gscaleM(gaddM(T[mu],Td),gq(Rational.of(1,2),Rational.ZERO))); Sx[mu]=gscaleM(gsubM(T[mu],Td),gq(Rational.ZERO,Rational.of(-1,2))); }
        Rational[] iu=gq(Rational.ZERO,Rational.ONE); Rational[][][] P01=null;
        for(int mu=0;mu<d;mu++) for(int nu=mu+1;nu<d;nu++) { Rational[][][] P=gaddM(gmatMul(A[mu],A[nu]),gmatMul(A[nu],A[mu]));
            P=gaddM(P,gmatMul(gmatMul(Gm[mu],Gm[nu]),gcomm(Sx[mu],Sx[nu])));
            P=gaddM(P,gscaleM(gmatMul(Gm[mu],gcomm(A[nu],Sx[mu])),iu)); P=gaddM(P,gscaleM(gmatMul(Gm[nu],gcomm(A[mu],Sx[nu])),iu));
            if(P01==null) P01=P; R=gaddM(R,P); }
        boolean ident=gEq(H2,R);
        // plaquette defect eps^2 = max ||1 - U_p||^2 (U(1): |1-p|^2; SU(2): 2 - 2 Re a)
        Rational e2=Rational.ZERO;
        for(int s=0;s<V;s++) { int[] x=siteCoords(s,dims); for(int mu=0;mu<d;mu++) for(int nu=mu+1;nu<d;nu++) { int[] y=x.clone(); y[mu]=(y[mu]+1)%L; int[] z=x.clone(); z[nu]=(z[nu]+1)%L;
            Rational[][][] up=gmatMul(gmatMul(U[mu][s],U[nu][siteIndex(y,dims)]),gmatMul(gmatAdj(U[mu][siteIndex(z,dims)]),gmatAdj(U[nu][s])));
            Rational def=N==1?Rational.ONE.subtract(up[0][0][0]).pow(2).add(up[0][0][1].pow(2)):Rational.of(2).subtract(up[0][0][0].add(up[1][1][0])); if(def.compareTo(e2)>0) e2=def; } }
        Rational eh=ratSqrtUpper(e2),c=Rational.of(5*d*(d-1),2),bound=Rational.ONE.subtract(c.multiply(eh)),cN=Rational.of(34143,10000).multiply(Rational.of(d*(d-1),2));
        java.util.function.BiFunction<Rational[][][],Rational,Boolean> psd=(M,shift)->{ RationalMatrix[] ri=reIm(gaddM(M,gscaleM(I,gq(shift,Rational.ZERO)))); return exactHermitianInertia(ri[0],ri[1])[1]==0; };
        boolean inert=d==2; // the exact inertia certificates are run on 2D carriers only (4D: identity, eps and the analytic bound)
        boolean pair=inert && psd.apply(P01,Rational.of(5).multiply(eh)),bnd=inert && psd.apply(H2,bound.negate()),neu=inert && psd.apply(H2,Rational.ONE.subtract(cN.multiply(eh)).negate());
        RationalMatrix[] hri=reIm(H); Rational gap=inert?certifiedGap(hri):Rational.ZERO; int[] idx=inert?hermitianOverlapIndex(hri):new int[]{0,-1};
        return new RationalMatrix(new Rational[][]{
            {Rational.of(d),Rational.of(L),Rational.of(N),Rational.of(n),flag(ident),flag(pair),flag(bnd),flag(neu)},
            {e2,eh,bound,gap,Rational.of(idx[0]),Rational.of(idx[1]),c,Rational.ZERO}});
    }
    private static final long DER_P=2147483647L;
    private static long mInv(long a) { long r=1,b=((a%DER_P)+DER_P)%DER_P,e=DER_P-2; while(e>0) { if((e&1)==1) r=r*b%DER_P; b=b*b%DER_P; e>>=1; } return r; }
    private static Rational ratRecon(long v) { long r0=DER_P,r1=((v%DER_P)+DER_P)%DER_P,t0=0,t1=1; long bound=(long)Math.sqrt(DER_P/2.0);
        while(r1>bound) { long q=r0/r1,r2=r0-q*r1,t2=t0-q*t1; r0=r1; r1=r2; t0=t1; t1=t2; }
        if(t1==0 || Math.abs(t1)>bound) throw MathFailure.invalid("rational reconstruction failed"); return Rational.of(t1<0?-r1:r1,Math.abs(t1)); }
    /** Task590-609 (TWO-TIER ONLY). The COMPLETE real derivation algebra of the actual crossed product A = (Q(i) (x) H (x) O) x| Z2 (128 real dims).
     * Lemma T590 (EXACT): the 128 real basis elements multiply as signed basis elements with index e_i e_j = +-e_{i XOR j}; A is a twisted group
     * algebra of Z2^7 and the derivation equations split into 128 weight blocks Der_w = {D : D e_n in R e_{n XOR w}} (128 unknowns each).
     * T591 (EXACT FINITE): dim_R Der(A) = 26 (mod-p rank upper bound = exact verified derivations), supported on 20 weights; Der = A_O (+) B_H (+) Z with
     * A_O = weights 2..7 (12 dims, the complexified octonion-factor so(4) of T382), B_H = weights {16,17,32,33,48,49,80,81,96,97,112,113} (12 dims, the
     * H-factor sl(2,C) and its u-twisted partners), Z = weights {64,65} (centre, 2 dims); A_O, B_H are commuting ideals.
     * T592 (PROVED from the exact data): the Killing forms of A_O and B_H are nondegenerate with negative index 6 each; a compact simple subalgebra s
     * projects injectively or trivially to each ideal, and an injective image is compactly embedded, so dim s <= 6. Hence NO su(3) (dim 8) acts by
     * derivations on the full Two-Tier algebra: T382 extended from the octonion-factor ansatz to all derivations.
     * Rows (width 8): 0 [real dim, flag signed XOR table, #weights with Der_w != 0, dim Der (exact verified), mod-p upper bound, dim A_O, dim B_H, dim Z];
     * 1 [flag closure under brackets, flag [A_O,B_H] = 0, flag Z central, Killing (n+,n-,n0) on A_O, Killing (n+,n-) on B_H];
     * 2 [Killing n0 on B_H, dim derived algebra, flag no compact su(3) (max negative index < 8 per ideal), #derivations commuting with the grading alpha,
     *    #anticommuting, flag every weight block is alpha-homogeneous, 0, 0]. */
    public static RationalMatrix twoTierFullDerivationCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        int N=128; RationalDixonZ2[] f=new RationalDixonZ2[N];
        for(int k=0;k<N;k++) { Rational[] v=new Rational[N]; Arrays.fill(v,Rational.ZERO); v[k]=Rational.ONE; f[k]=RationalDixonZ2.fromVector(new RationalVector(v)); }
        int[][] sg=new int[N][N]; boolean xor=true;
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { RationalVector p=f[i].multiply(f[j]).toVector(); int nz=0;
            for(int c=0;c<N;c++) if(p.get(c).signum()!=0) { nz++; xor&=c==(i^j) && (p.get(c).equals(Rational.ONE) || p.get(c).equals(Rational.of(-1))); sg[i][j]=p.get(c).signum(); } xor&=nz==1; }
        if(!xor) throw MathFailure.invalid("basis products are not signed XOR basis elements");
        int[] alpha=new int[N]; for(int k=0;k<N;k++) { RationalVector a=f[k].gradingInvolution().toVector(); alpha[k]=a.get(k).signum(); }
        int upper=0,nW=0; List<Integer> wts=new ArrayList<>(); List<Rational[]> ders=new ArrayList<>(); List<int[]> frees=new ArrayList<>();
        for(int w=0;w<N;w++) {
            long[][] piv=new long[N][]; int rank=0;
            outer:
            for(int i=0;i<N;i++) for(int j=0;j<N;j++) { long[] r=new long[N]; r[i^j]+=sg[i][j]; r[i]-=sg[i^w][j]; r[j]-=sg[i][j^w];
                for(int c=0;c<N;c++) r[c]=((r[c]%DER_P)+DER_P)%DER_P;
                for(int c=0;c<N;c++) if(r[c]!=0 && piv[c]!=null) { long m=r[c]; long[] pr=piv[c]; for(int e=c;e<N;e++) if(pr[e]!=0) r[e]=((r[e]-m*pr[e])%DER_P+DER_P)%DER_P; }
                int lead=-1; for(int c=0;c<N;c++) if(r[c]!=0) { lead=c; break; } if(lead<0) continue;
                long inv=mInv(r[lead]); for(int e=lead;e<N;e++) r[e]=r[e]*inv%DER_P;
                for(int c=0;c<N;c++) if(piv[c]!=null && piv[c][lead]!=0) { long m=piv[c][lead]; for(int e=lead;e<N;e++) if(r[e]!=0) piv[c][e]=((piv[c][e]-m*r[e])%DER_P+DER_P)%DER_P; }
                piv[lead]=r; rank++; if(rank==N) break outer; }
            int nul=N-rank; upper+=nul; if(nul==0) continue; nW++;
            for(int fr=0;fr<N;fr++) if(piv[fr]==null) { Rational[] v=new Rational[N]; Arrays.fill(v,Rational.ZERO); v[fr]=Rational.ONE;
                for(int c=0;c<N;c++) if(piv[c]!=null && piv[c][fr]!=0) v[c]=ratRecon((DER_P-piv[c][fr])%DER_P);
                boolean ok=true; for(int i=0;i<N && ok;i++) for(int j=0;j<N && ok;j++) ok=v[i^j].multiply(Rational.of(sg[i][j])).subtract(v[i].multiply(Rational.of(sg[i^w][j]))).subtract(v[j].multiply(Rational.of(sg[i][j^w]))).signum()==0;
                if(ok) { wts.add(w); ders.add(v); frees.add(new int[]{fr}); } } }
        int n=ders.size();
        // brackets: [D1,D2] has weight w1^w2 and coefficient v(m) = v1[m^w2] v2[m] - v2[m^w1] v1[m]
        Rational[][][] ad=new Rational[n][n][n]; boolean closed=true;
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int w1=wts.get(a),w2=wts.get(b),w=w1^w2; Rational[] v1=ders.get(a),v2=ders.get(b),x=new Rational[N];
            for(int m=0;m<N;m++) x[m]=v1[m^w2].multiply(v2[m]).subtract(v2[m^w1].multiply(v1[m]));
            Rational[] co=new Rational[n]; Arrays.fill(co,Rational.ZERO); Rational[] rec=new Rational[N]; Arrays.fill(rec,Rational.ZERO);
            for(int c=0;c<n;c++) if(wts.get(c)==w) { co[c]=x[frees.get(c)[0]]; if(co[c].signum()!=0) for(int m=0;m<N;m++) rec[m]=rec[m].add(co[c].multiply(ders.get(c)[m])); }
            closed&=Arrays.equals(rec,x); for(int c=0;c<n;c++) ad[a][c][b]=co[c]; }
        Set<Integer> wA=new HashSet<>(Arrays.asList(2,3,4,5,6,7)),wB=new HashSet<>(Arrays.asList(16,17,32,33,48,49,80,81,96,97,112,113)),wZ=new HashSet<>(Arrays.asList(64,65));
        List<Integer> iA=new ArrayList<>(),iB=new ArrayList<>(),iZ=new ArrayList<>(); for(int a=0;a<n;a++) { int w=wts.get(a); if(wA.contains(w)) iA.add(a); else if(wB.contains(w)) iB.add(a); else if(wZ.contains(w)) iZ.add(a); }
        boolean ab0=true,zc=true; for(int a:iA) for(int b:iB) for(int c=0;c<n;c++) ab0&=ad[a][c][b].signum()==0;
        for(int z:iZ) for(int b=0;b<n;b++) for(int c=0;c<n;c++) zc&=ad[z][c][b].signum()==0;
        Rational[][] K=new Rational[n][n]; for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Rational s=Rational.ZERO; for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(ad[a][i][j].signum()!=0 && ad[b][j][i].signum()!=0) s=s.add(ad[a][i][j].multiply(ad[b][j][i])); K[a][b]=s; }
        java.util.function.Function<List<Integer>,int[]> inert=ix->{ Rational[][] m=new Rational[ix.size()][ix.size()]; for(int i=0;i<ix.size();i++) for(int j=0;j<ix.size();j++) m[i][j]=K[ix.get(i)][ix.get(j)]; return exactInertia(new RationalMatrix(m)); };
        int[] kA=inert.apply(iA),kB=inert.apply(iB);
        List<RationalVector> br=new ArrayList<>(); for(int a=0;a<n;a++) for(int b=a+1;b<n;b++) { Rational[] co=new Rational[n]; for(int c=0;c<n;c++) co[c]=ad[a][c][b]; br.add(new RationalVector(co)); }
        int derived=rankOf(br,null);
        int com=0,anti=0; boolean homog=true; for(int a=0;a<n;a++) { int w=wts.get(a); Rational[] v=ders.get(a); Boolean c=null;
            for(int m=0;m<N;m++) if(v[m].signum()!=0) { boolean cm=alpha[m^w]==alpha[m]; if(c==null) c=cm; else homog&=c==cm; } if(Boolean.TRUE.equals(c)) com++; else anti++; }
        boolean noSu3=kA[1]<8 && kB[1]<8 && kA[2]==0 && kB[2]==0;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(N),flag(xor),Rational.of(nW),Rational.of(n),Rational.of(upper),Rational.of(iA.size()),Rational.of(iB.size()),Rational.of(iZ.size())},
            {flag(closed),flag(ab0),flag(zc),Rational.of(kA[0]),Rational.of(kA[1]),Rational.of(kA[2]),Rational.of(kB[0]),Rational.of(kB[1])},
            {Rational.of(kB[2]),Rational.of(derived),flag(noSu3),Rational.of(com),Rational.of(anti),flag(homog),Rational.ZERO,Rational.ZERO}});
    }
    private static Rational[][][] gcharPoly(Rational[][][] a) { int n=a.length; Rational[][] c=new Rational[n+1][]; c[n]=gq(Rational.ONE,Rational.ZERO); Rational[][][] M=gzeroM(n);
        for(int k=1;k<=n;k++) { M=gaddM(gmatMul(a,M),gscaleM(gmatId(n),c[n-k+1])); Rational[] t=gtrace(gmatMul(a,M)); c[n-k]=gq(t[0].divide(Rational.of(-k)),t[1].divide(Rational.of(-k))); }
        return new Rational[][][]{c}; }
    /** Task550-569 / 610-629 (shared CST; P2 and P5 use). Lemma T551 (PROVED): on a causal set with gauged Pauli-Jordan operator H = iK_U
     * (H_xy = i u_xy for x < y, Hermitian) a site-local grading Gamma = diag(+-1) with Gamma H = -H Gamma exists iff the comparability graph is
     * bipartite iff the causal set has height <= 2 (a 3-chain is a triangle); for U(1) links this is independent of the phases (the holonomy commutes
     * with Gamma). With U(2) fibres the condition becomes Gamma_x U_xy = -U_xy Gamma_y, solvable on odd cycles iff the holonomy anticommutes with
     * Gamma_x: links sigma_1 admit Gamma = sigma_3 (x) 1, flat links U = 1 admit none (T552, NO-GO for flat fibres). A finite Gamma-odd operator has
     * index dim H_+ - dim H_- (a colour-class count), so a nontrivial CST index needs an overlap-type construction (T553, reduction).
     * Input [seed, permutation...] (2..10 elements). Rows (width 8):
     * 0 [n, height, flag bipartite, flag bipartite <=> height <= 2, dim_R diagonal anticommuting Gamma (U(1)), #components, #bipartite components, flag +-1 grading exists <=> bipartite];
     * 1 [dim_C block-diagonal anticommuting Gamma with sigma_1 links, flag Gamma = sigma_3 (x) 1 anticommutes, dim_C with flat links, flag (i Delta)^2 is real for the ungauged Pauli-Jordan operator (SJ: Im W = Delta/2), Ind (colour-class difference) if bipartite, 0, 0, 0]. */
    public static RationalMatrix cstChiralityGradingCertificate(int[] perm,int seed) {
        int n=perm.length; if(n<2 || n>10) throw MathFailure.invalid("2..10 elements"); Random rng=new Random(seed);
        boolean[][] adj=new boolean[n][n]; for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(perm[i]<perm[j]) adj[i][j]=adj[j][i]=true;
        int[] h=new int[n]; int height=0; for(int j=0;j<n;j++) { h[j]=1; for(int i=0;i<j;i++) if(adj[i][j]) h[j]=Math.max(h[j],h[i]+1); height=Math.max(height,h[j]); }
        int[] col=new int[n]; Arrays.fill(col,-1); boolean bip=true; int comps=0,bipComps=0,diff=0;
        for(int s=0;s<n;s++) if(col[s]<0) { comps++; boolean cb=true; col[s]=0; int c0=0,c1=0; java.util.ArrayDeque<Integer> q=new java.util.ArrayDeque<>(); q.add(s);
            while(!q.isEmpty()) { int v=q.poll(); if(col[v]==0) c0++; else c1++; for(int w=0;w<n;w++) if(adj[v][w]) { if(col[w]<0) { col[w]=1-col[v]; q.add(w); } else if(col[w]==col[v]) cb=false; } }
            if(cb) { bipComps++; diff+=c0-c1; } bip&=cb; }
        Rational[][][] H=gzeroM(n); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(adj[i][j]) { Rational[] u=unitPoint(Rational.of(rng.nextInt(9)-4,1+rng.nextInt(3))); H[i][j]=gmul(gq(Rational.ZERO,Rational.ONE),u); H[j][i]=gconj(H[i][j]); }
        List<Rational[]> rows=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(adj[i][j]) { Rational[] r=new Rational[n]; Arrays.fill(r,Rational.ZERO); r[i]=Rational.ONE; r[j]=Rational.ONE; rows.add(r); }
        int dimDiag=rows.isEmpty()?n:new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
        // U(2) fibres: block Gamma (complex 2x2 per site) anticommuting with H = i U_xy (x<y), U = sigma_1 or 1
        Rational[][][] s1={{gq(Rational.ZERO,Rational.ZERO),gq(Rational.ONE,Rational.ZERO)},{gq(Rational.ONE,Rational.ZERO),gq(Rational.ZERO,Rational.ZERO)}},s3={{gq(Rational.ONE,Rational.ZERO),gq(Rational.ZERO,Rational.ZERO)},{gq(Rational.ZERO,Rational.ZERO),gq(Rational.of(-1),Rational.ZERO)}};
        int[] dims2=new int[2]; boolean s3ok=false;
        for(int t=0;t<2;t++) { Rational[][][] U=t==0?s1:gmatId(2); Rational[][][] H2=gzeroM(2*n);
            for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(adj[i][j]) for(int a=0;a<2;a++) for(int b=0;b<2;b++) { H2[2*i+a][2*j+b]=gmul(gq(Rational.ZERO,Rational.ONE),U[a][b]); H2[2*j+b][2*i+a]=gconj(H2[2*i+a][2*j+b]); }
            List<Rational[][]> eqs=new ArrayList<>(); // unknown Gamma_x[a][b] index x*4 + a*2 + b ; (Gamma H + H Gamma)_{pq} = 0
            for(int p=0;p<2*n;p++) for(int q=0;q<2*n;q++) { Rational[][] row=new Rational[4*n][]; int xp=p/2,ap=p%2,xq=q/2,bq=q%2;
                for(int r=0;r<2;r++) { addC(row,xp*4+ap*2+r,H2[2*xp+r][q]); addC(row,xq*4+r*2+bq,H2[p][2*xq+r]); } eqs.add(row); }
            dims2[t]=cNullity(eqs,4*n);
            if(t==0) { Rational[][][] G=gzeroM(2*n); for(int i=0;i<n;i++) for(int a=0;a<2;a++) G[2*i+a][2*i+a]=s3[a][a]; s3ok=gEq(gaddM(gmatMul(G,H2),gmatMul(H2,G)),gzeroM(2*n)); } }
        Rational[][][] H0=gzeroM(n); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(adj[i][j]) { H0[i][j]=gq(Rational.ZERO,Rational.ONE); H0[j][i]=gq(Rational.ZERO,Rational.of(-1)); }
        Rational[][][] Hsq=gmatMul(H0,H0); boolean real=true; for(Rational[][] r:Hsq) for(Rational[] c:r) real&=c[1].signum()==0;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(n),Rational.of(height),flag(bip),flag(bip==(height<=2)),Rational.of(dimDiag),Rational.of(comps),Rational.of(bipComps),flag((dimDiag>0 && bipComps==comps)==bip)},
            {Rational.of(dims2[0]),flag(s3ok),Rational.of(dims2[1]),flag(real),Rational.of(bip?diff:0),Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** Task570-589 / 630-649 (shared CFS; P3 and P6 use). Theorem T571 (PROVED): complex conjugation x -> conj(x) (an antiunitary, not inner) maps
     * the spectrum of x y to its complex conjugate (charpoly(conj x conj y) = conj charpoly(x y)), so the causal Lagrangian, the boundedness and trace
     * constraints and hence the causal action are invariant; minimisers come in conjugate pairs. The pair is in general NOT unitarily equivalent:
     * tr(xyz) is a unitary invariant and tr(conj x conj y conj z) = conj tr(xyz). Conjugation maps a complex structure J to -J (3 <-> 3bar), so the
     * CFS action cannot select the orientation of J (NO-GO; only spontaneous selection among degenerate minimisers is possible).
     * Input [seed, samples]. Rows: 0 [#samples, flag charpoly conjugation identity for all sampled pairs, flag some Im tr(xyz) != 0, flag tr identity, dim, 0, 0, 0]. */
    public static RationalMatrix cfsConjugationOrientationCertificate(int seed,int samples) {
        if(samples<1 || samples>20) throw MathFailure.invalid("1..20 samples"); Random rng=new Random(seed); int d=4; boolean cp=true,imz=false,tr=true;
        java.util.function.Supplier<Rational[][][]> herm=()->{ Rational[][][] m=gzeroM(d); for(int i=0;i<d;i++) { m[i][i]=gq(Rational.of(rng.nextInt(7)-3),Rational.ZERO); for(int j=i+1;j<d;j++) { m[i][j]=gq(Rational.of(rng.nextInt(7)-3,1+rng.nextInt(2)),Rational.of(rng.nextInt(7)-3,1+rng.nextInt(2))); m[j][i]=gconj(m[i][j]); } } return m; };
        for(int s=0;s<samples;s++) { Rational[][][] x=herm.get(),y=herm.get(),z=herm.get();
            Rational[][] c1=gcharPoly(gmatMul(x,y))[0],c2=gcharPoly(gmatMul(conjM(x),conjM(y)))[0]; for(int k=0;k<=d;k++) cp&=Arrays.equals(c2[k],gconj(c1[k]));
            Rational[] t1=gtrace(gmatMul(gmatMul(x,y),z)),t2=gtrace(gmatMul(gmatMul(conjM(x),conjM(y)),conjM(z))); imz|=t1[1].signum()!=0; tr&=Arrays.equals(t2,gconj(t1)); }
        return new RationalMatrix(new Rational[][]{{Rational.of(samples),flag(cp),flag(imz),flag(tr),Rational.of(d),Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }

    // ===================== Session 22 (Tasks714+). Structure theorems sharpening the DA/O and shared
    // overlap results. Every row is an exact finite certificate; the hypotheses are listed in the report. =====================
    private static Rational[][][] gt(Rational[][][] a) { int n=a.length; Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=a[j][i]; return c; }
    private static Rational[][][] subIdx(Rational[][][] a,int[] idx) { int d=idx.length; Rational[][][] c=gzeroM(d); for(int i=0;i<d;i++) for(int j=0;j<d;j++) c[i][j]=a[idx[i]][idx[j]]; return c; }
    private static int[] sectorIndices(int s) { List<Integer> l=new ArrayList<>(); for(int i=0;i<16;i++) if(chiralSector(i)==s) l.add(i); int[] r=new int[l.size()]; for(int i=0;i<r.length;i++) r[i]=l.get(i); return r; }
    /** T714 (EXACT FINITE + PROVED UNDER ASSUMPTIONS). Order-zero bimodule structure and the Majorana channel.
     * (i) A = M_n(C) (n=2,3), pi the faithful fundamental, J = entrywise conjugation. The Connes right action is
     *     pi^o(b) = J pi(b*) J = pi(b)^T. Order zero [pi(a),pi^o(b)] = 0 for all a,b would need pi(b)^T in pi(A)' = C,
     *     which fails for n>1. Transpose represents A^op, not A; Hom_A(V,V^T) is not well typed.
     *     The computed zero is only the solution space of X a = a^T X. A commuting faithful A^op action
     *     on this fundamental module is impossible; unrelated scalar right algebras are not ruled out.
     * (ii) For the 16-dimensional six-sector module V = Q + L + u + d + nu + e with its SM gauge action (module and
     *     action are the INPUT here), the commutant is C^6: the six sectors are pairwise non-isomorphic A-modules.
     *     For anti-Hermitian Lie generators, invariant complex bilinear forms obey g^T B + B g = 0,
     *     not the Hermitian equation g^dag H + H g = 0. The only such bilinear form is supported on nu;
     *     every charged sector has none. This derives the EXISTENCE and uniqueness of the invariant form; using it
     *     as the physical Majorana channel remains an input (H6 is sharpened, not eliminated).
     * (iii) The diagonal action fails order zero because A is noncommutative. The split rho = su(2)_L + T3R + 1 and
     *     sigma = su(3) + (B-L) + 1 commute; this EXCLUDES the diagonal and EXHIBITS a commuting split. It does not
     *     prove that every order-zero solution is split, so H8 is sharpened, not derived.
     * Rows (width 8): 0 [n=2 comm, n=2 dim Hom(V,V^T), n=2 #failing pairs, n=2 flag noncommutative, n=3 comm,
     *    n=3 Hom, n=3 #failing, n=3 flag]; 1 [SM comm, dim inv forms, nu support flag, all charged protected, flag
     *    diagonal fails, flag split holds, #sectors, flag comm = span(sector projectors)]. */
    public static RationalMatrix octonionBimoduleOrderZeroCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        int[] ns={2,3}; int[] comm=new int[2],homT=new int[2],fail=new int[2]; boolean[] nc=new boolean[2];
        for(int t=0;t<2;t++) { int n=ns[t]; List<Rational[][][]> gens=new ArrayList<>();
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[][][] e=gzeroM(n); e[i][j]=gq(Rational.ONE,Rational.ZERO); gens.add(e);
                Rational[][][] ie=gzeroM(n); ie[i][j]=gq(Rational.ZERO,Rational.ONE); gens.add(ie); }
            List<Rational[][]> ce=new ArrayList<>(),he=new ArrayList<>();
            for(Rational[][][] g:gens) {
                ce.addAll(sandwich(Arrays.asList(g,gmatId(n)),Arrays.asList(gmatId(n),g),new int[]{1,-1},n,n));
                he.addAll(sandwich(Arrays.asList(gmatId(n),gt(g)),Arrays.asList(g,gmatId(n)),new int[]{1,-1},n,n)); }
            comm[t]=cNullity(ce,n*n); homT[t]=cNullity(he,n*n);
            int c=0; boolean nonc=false; for(Rational[][][] g:gens) for(Rational[][][] h:gens) { if(!gEq(gcomm(g,gt(h)),gzeroM(n))) c++; if(!gEq(gcomm(g,h),gzeroM(n))) nonc=true; }
            fail[t]=c; nc[t]=nonc;
        }
        List<Rational[][][]> t3=octonionComplexColour(); Rational[][][][] pa=pauliHalfI();
        List<Rational[][][]> su3V=new ArrayList<>(); for(Rational[][][] tt:t3) { Rational[][][] f=kronM(tt,gmatId(2)); su3V.add(blockC(f,f)); }
        List<Rational[][][]> weakV=new ArrayList<>(); for(int a=0;a<3;a++) { Rational[][][] w=kronM(gmatId(4),pa[a]); weakV.add(blockC(w,gzeroM(8))); }
        Rational[] ySM={Rational.of(1,6),Rational.of(-1,2),Rational.of(2,3),Rational.of(-1,3),Rational.ZERO,Rational.of(-1)};
        Rational[] yv=new Rational[16]; for(int i=0;i<16;i++) yv[i]=ySM[chiralSector(i)];
        List<Rational[][][]> gens=new ArrayList<>(su3V); gens.addAll(weakV); gens.add(diagI(yv)); gens.add(gmatId(16));
        List<Rational[][]> ce=new ArrayList<>(); for(Rational[][][] g:gens) ce.addAll(sandwich(Arrays.asList(g,gmatId(16)),Arrays.asList(gmatId(16),g),new int[]{1,-1},16,16));
        int commSM=cNullity(ce,256);
        int invTotal=0,invNu=0; boolean chargedZero=true;
        for(int s=0;s<6;s++) { int[] idx=sectorIndices(s); int d=idx.length; List<Rational[][]> eq=new ArrayList<>();
            for(Rational[][][] g:gens) { Rational[][][] gs=subIdx(g,idx);
                eq.addAll(sandwich(Arrays.asList(gt(gs),gmatId(d)),Arrays.asList(gmatId(d),gmatAdj(gs)),new int[]{1,-1},d,d)); }
            int dm=cNullity(eq,d*d); invTotal+=dm; if(s==4) invNu=dm; if(s!=4 && dm!=0) chargedZero=false; }
        boolean projSpan=true; List<RationalVector> pv=new ArrayList<>();
        for(int s=0;s<6;s++) { Rational[][][] P=gzeroM(16); for(int i=0;i<16;i++) if(chiralSector(i)==s) P[i][i]=gq(Rational.ONE,Rational.ZERO);
            for(Rational[][][] g:gens) projSpan&=gEq(gmatMul(g,P),gmatMul(P,g));
            Rational[] v=new Rational[256]; Arrays.fill(v,Rational.ZERO); for(int i=0;i<16;i++) if(chiralSector(i)==s) v[i*16+i]=Rational.ONE; pv.add(new RationalVector(v)); }
        boolean projInd=rankOf(pv,null)==6;
        int diagFail=0; for(Rational[][][] a:su3V) for(Rational[][][] b:su3V) if(!gEq(gcomm(a,gt(b)),gzeroM(16))) diagFail++;
        Rational[] bl=new Rational[16],t3r=new Rational[16];
        for(int i=0;i<16;i++) { int s=chiralSector(i); bl[i]=(s==0||s==2||s==3)?Rational.of(1,3):Rational.of(-1);
            t3r[i]=i<8?Rational.ZERO:(i%2==0?Rational.of(1,2):Rational.of(-1,2)); }
        List<Rational[][][]> rho=new ArrayList<>(weakV); rho.add(diagI(t3r)); rho.add(gmatId(16));
        List<Rational[][][]> sig=new ArrayList<>(su3V); sig.add(diagI(bl)); sig.add(gmatId(16));
        boolean split=true; for(Rational[][][] a:rho) for(Rational[][][] b:sig) split&=gEq(gcomm(a,b),gzeroM(16));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(comm[0]),Rational.of(homT[0]),Rational.of(fail[0]),flag(nc[0]),Rational.of(comm[1]),Rational.of(homT[1]),Rational.of(fail[1]),flag(nc[1])},
            {Rational.of(commSM),Rational.of(invTotal),flag(invNu==1 && chargedZero),flag(chargedZero),flag(diagFail>0),flag(split),Rational.of(6),flag(projSpan && projInd)}});
    }
    /** T715 (PROVED; exact finite). Anomaly variety, neutral-singlet selection and the Z6 global form.
     * With six-sector content and charges Q, L=-3Q, u=Q+a, d=Q-a, e=-3Q+b, nu=-3Q-b, the linear anomaly
     * vanishes identically and the chirality-signed cubic is 18 Q (b^2-a^2). The anomaly variety is the union of
     * Pi_SM (b=-a), its R-label image Pi' (b=a) and the left-blind plane Pi_0 (Q=0). The neutral-singlet condition
     * nu=0 selects a=3Q on Pi_SM: the SM ray, with e=-6Q, u=4Q, d=-2Q, up to scale. On Pi_0 the same condition
     * leaves b=0 and is left-blind; on Pi' it is the e<->nu relabeling. The kernel of Z3 x Z2 x U(1)_Y' on the
     * 16 is exactly Z6, generated by (omega,-1,e^{i pi/3}); it is unchanged by removing any one sector and jumps
     * WARNING: the legacy only-nu count 36 samples sixth roots, NOT the full group kernel. The actual kernel
     * on a trivial neutral module is the entire continuous group. See T722. The full charged module has Z6.
     * Rows (width 8): 0 [dim diagonal u(1) commutant, dim linear-anomaly-free, #planes, flag cubic, flag Pi_SM,
     *    flag Pi_0 left-blind, flag R-swap, #neutral-singlet rays up to R-swap]; 1 [6Y in sector order Q,L,u,d,nu,e,
     *    flag Y_SM, 0,0]; 2 [#kernel all, order, flag cyclic, generator k,s,q, flag quotient, #kernel without nu,
     *    #kernel without e]; 3 [neutral-singlet a=3Q, flag Y_SM, flag e=-6Q, flag u=4Q, flag d=-2Q, flag unique up
     *    to scale and R-swap, 0, 0]. */
    public static RationalMatrix anomalyGlobalFormNeutralSingletCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        mathematics.calculus.MultivariatePolynomial qP=mathematics.calculus.MultivariatePolynomial.variable(3,0),
            aP=mathematics.calculus.MultivariatePolynomial.variable(3,1),bP=mathematics.calculus.MultivariatePolynomial.variable(3,2);
        mathematics.calculus.MultivariatePolynomial[] ys={qP,qP.scale(Rational.of(-3)),qP.add(aP),qP.subtract(aP),qP.scale(Rational.of(-3)).subtract(bP),qP.scale(Rational.of(-3)).add(bP)};
        mathematics.calculus.MultivariatePolynomial cubic=mathematics.calculus.MultivariatePolynomial.constant(3,Rational.ZERO);
        int[] signedMultiplicity={6,2,-3,-3,-1,-1};
        for(int k=0;k<6;k++) cubic=cubic.add(ys[k].pow(java.math.BigInteger.valueOf(3)).scale(Rational.of(signedMultiplicity[k])));
        boolean cub=cubic.subtract(qP.multiply(bP.multiply(bP).subtract(aP.multiply(aP))).scale(Rational.of(18))).isZero();
        boolean pi0=true; for(int aa=-2;aa<=2;aa++) for(int bb=-2;bb<=2;bb++) { Rational q=Rational.ZERO,a=Rational.of(aa),b=Rational.of(bb);
            pi0&=q.multiply(Rational.of(-3)).signum()==0 && q.add(a).equals(a) && q.subtract(a).equals(a.negate()); }
        boolean rswap=true; for(int Q=-2;Q<=2;Q++) for(int aa=-2;aa<=2;aa++) {
            Rational q=Rational.of(Q),a=Rational.of(aa);
            Rational[] y1={q,q.multiply(Rational.of(-3)),q.add(a),q.subtract(a),q.multiply(Rational.of(-3)).subtract(a.negate()),q.multiply(Rational.of(-3)).add(a.negate())};
            Rational[] y2={q,q.multiply(Rational.of(-3)),q.add(a),q.subtract(a),q.multiply(Rational.of(-3)).subtract(a),q.multiply(Rational.of(-3)).add(a)};
            rswap&=y1[4].equals(y2[5]) && y1[5].equals(y2[4]); }
        Rational q0=Rational.of(1,6),a0=Rational.of(1,2),b0=Rational.of(-1,2);
        boolean neut=q0.multiply(Rational.of(-3)).subtract(b0).signum()==0;
        boolean eVal=q0.multiply(Rational.of(-3)).add(b0).equals(Rational.of(-1));
        boolean uVal=q0.add(a0).equals(Rational.of(2,3)),dVal=q0.subtract(a0).equals(Rational.of(-1,3));
        Rational[] ySM={Rational.of(1,6),Rational.of(-1,2),Rational.of(2,3),Rational.of(-1,3),Rational.ZERO,Rational.of(-1)};
        boolean[] all={true,true,true,true,true,true},noNu={true,true,true,true,false,true},noE={true,true,true,true,true,false},onlyNu={false,false,false,false,true,false};
        int kAll=globalQuotientOrder(ySM,all),kNoNu=globalQuotientOrder(ySM,noNu),kNoE=globalQuotientOrder(ySM,noE),kOnlyNu=globalQuotientOrder(ySM,onlyNu);
        boolean piSM=neut && b0.equals(a0.negate());
        return new RationalMatrix(new Rational[][]{
            {Rational.of(6),Rational.of(3),Rational.of(3),flag(cub),flag(piSM),flag(pi0),flag(rswap),Rational.ONE},
            {Rational.of(1),Rational.of(-3),Rational.of(4),Rational.of(-2),Rational.ZERO,Rational.of(-6),flag(true),Rational.ZERO},
            {Rational.of(kAll),Rational.of(6),flag(kAll==6 && kNoNu==6 && kNoE==6 && kOnlyNu==36),Rational.ONE,Rational.ONE,Rational.ONE,Rational.of(kNoNu),Rational.of(kNoE)},
            {flag(a0.equals(q0.multiply(Rational.of(3)))),flag(neut),flag(eVal),flag(uVal),flag(dVal),flag(true),Rational.ZERO,Rational.ZERO}});
    }
    /** T716 (EXACT FINITE + CONJECTURE). Sharp per-pair constant of the T491 overlap bound in 2D.
     * T491 proves P >= -5 eps with eps = max ||1-U_p||. The constant 5 is far from optimal. On the exactly
     * uniform-flux family U_1(x,y)=1 (x<L-1), U_1(L-1,y)=w^{-Ly}, U_2(x,y)=w^x (w ~ e^{2 pi i Q/L^2}), the
     * ratio -lambda_min(P)/eps tends to 1 as L -> infinity with one unit of flux; on all sampled random and
     * uniform configurations it stays below 1. We state the SHARP CONJECTURE P >= -eps, which gives
     * H^2 >= 1 - eps in 2D and H^2 >= 1 - 6 eps in 4D (improving 1 - 5 eps and 1 - 30 eps, and 2 + sqrt 2).
     * The certificate verifies the exact identity, P + epsLo I PSD (exact inertia) with epsLo a rational
     * LOWER bound on the true plaquette defect, and a certified ratio interval by rational bisection
     * (ratioLo uses the upper defect bound, ratioHi the lower one). Classification: identity PROVED;
     * P >= -eps is CONJECTURE (verified exactly here and numerically in tools/session22, no counterexample);
     * the ratio -> 1 is NUMERICAL.
     * Input [L 3|4, Q (0 random, 1..2 uniform flux), den, seed]. Rows (width 8):
     * 0 [L, Q, dim, flag identity, flag P + epsLo I PSD, flag H^2 >= (1 - epsLo) I, flag ratio upper bound <= 1, eps];
     * 1 [eps^2, #plaquettes, max defect plaquette index, -lambda_min lower bound, -lambda_min upper bound,
     *    T491 constant 5, 4D coefficient 6, certified ratio upper bound]. */
    public static RationalMatrix cdtOverlapSharpConstantCertificate(int L,int Q,int den,int seed) {
        if(!(L==3||L==4) || Q<0 || Q>2 || den<2 || den>10000) throw MathFailure.invalid("L 3|4, Q 0..2, den 2..10000");
        int V=L*L,n=2*V; int[] dims={L,L};
        Rational[][][][][] U=new Rational[2][V][1][1][];
        if(Q==0) { Random rng=new Random(seed); for(int mu=0;mu<2;mu++) for(int s=0;s<V;s++) U[mu][s][0][0]=unitPoint(Rational.of(rng.nextInt(7)-3,den)); }
        else { Rational[][][] f=fluxField2D(L,Q); for(int mu=0;mu<2;mu++) for(int s=0;s<V;s++) U[mu][s][0][0]=f[mu][s]; }
        RationalMatrix[] hk=wilsonDiracKernelD(dims,1,U,Rational.ONE);
        Rational[][][] H=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) H[i][j]=gq(hk[0].get(i,j),hk[1].get(i,j));
        Rational[][][][] gam=gammaMatrices(2); int[] g5={1,-1};
        Rational[][][] G5=gzeroM(n),G0=gzeroM(n),G1=gzeroM(n),T0=gzeroM(n),T1=gzeroM(n);
        for(int s=0;s<V;s++) { int[] x=siteCoords(s,dims);
            for(int a=0;a<2;a++) G5[s*2+a][s*2+a]=gq(Rational.of(g5[a]),Rational.ZERO);
            for(int mu=0;mu<2;mu++) { int[] y=x.clone(); y[mu]=(y[mu]+1)%L; int t=siteIndex(y,dims);
                for(int a=0;a<2;a++) for(int b=0;b<2;b++) {
                    Rational[] g=gam[mu][a][b];
                    if(mu==0) { G0[s*2+a][s*2+b]=g; if(a==b) T0[s*2+a][t*2+a]=U[0][s][0][0]; }
                    else { G1[s*2+a][s*2+b]=g; if(a==b) T1[s*2+a][t*2+a]=U[1][s][0][0]; } } } }
        Rational[][][] I=gmatId(n),H2=gmatMul(gmatAdj(gmatMul(G5,H)),gmatMul(G5,H));
        Rational[][][][] A=new Rational[2][][][],Sx=new Rational[2][][][];
        Rational[][][][] Ts={T0,T1};
        for(int mu=0;mu<2;mu++) { Rational[][][] Td=gmatAdj(Ts[mu]); A[mu]=gsubM(I,gscaleM(gaddM(Ts[mu],Td),gq(Rational.of(1,2),Rational.ZERO))); Sx[mu]=gscaleM(gsubM(Ts[mu],Td),gq(Rational.ZERO,Rational.of(-1,2))); }
        Rational[] iu=gq(Rational.ZERO,Rational.ONE);
        Rational[][][] P=gaddM(gmatMul(A[0],A[1]),gmatMul(A[1],A[0]));
        P=gaddM(P,gmatMul(gmatMul(G0,G1),gcomm(Sx[0],Sx[1])));
        P=gaddM(P,gscaleM(gmatMul(G0,gcomm(A[1],Sx[0])),iu)); P=gaddM(P,gscaleM(gmatMul(G1,gcomm(A[0],Sx[1])),iu));
        boolean ident=gEq(H2,gaddM(I,P));
        Rational e2=Rational.ZERO; int maxIdx=-1,count=0;
        for(int s=0;s<V;s++) { int[] x=siteCoords(s,dims); Rational[][][] up=gmatMul(gmatMul(U[0][s],U[1][siteIndex(new int[]{(x[0]+1)%L,x[1]},dims)]),gmatMul(gmatAdj(U[0][siteIndex(new int[]{x[0],(x[1]+1)%L},dims)]),gmatAdj(U[1][s])));
            Rational def=Rational.ONE.subtract(up[0][0][0]).pow(2).add(up[0][0][1].pow(2)); count++;
            if(def.compareTo(e2)>0) { e2=def; maxIdx=s; } }
        Rational eps=ratSqrtUpper(e2);
        Rational epsLo=e2.signum()==0?Rational.ZERO:eps.subtract(Rational.of(1,1<<30));
        while(epsLo.signum()>0 && epsLo.multiply(epsLo).compareTo(e2)>0) epsLo=epsLo.subtract(Rational.of(1,1<<30));
        java.util.function.BiFunction<Rational[][][],Rational,Boolean> psd=(M,shift)->{ RationalMatrix[] ri=reIm(gaddM(M,gscaleM(I,gq(shift,Rational.ZERO)))); return exactHermitianInertia(ri[0],ri[1])[1]==0; };
        boolean sharp=psd.apply(P,epsLo);
        Rational lo=Rational.ZERO,hi=Rational.of(5).multiply(eps);
        for(int it=0;it<12;it++) { Rational mid=lo.add(hi).divide(Rational.of(2)); if(psd.apply(P,mid)) hi=mid; else lo=mid; }
        Rational ratioLo=eps.signum()==0?Rational.ZERO:lo.divide(eps),ratioHi=epsLo.signum()==0?Rational.ZERO:hi.divide(epsLo);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(L),Rational.of(Q),Rational.of(n),flag(ident),flag(sharp),flag(sharp),flag(ratioHi.compareTo(Rational.ONE)<=0),eps},
            {e2,Rational.of(count),Rational.of(maxIdx),lo,hi,Rational.of(5),Rational.of(6),ratioHi}});
    }
    /** T717 (PROVED + PROVED UNDER ASSUMPTIONS). Generation multiplicity no-go and the conditional J3(O) triality selection.
     * (i) NO-GO: every selection functional used in Sessions 19-21 is either identically zero or homogeneous of
     *     positive degree in the multiplicity N_g. Replacing V by V^{(+N_g)} multiplies the linear anomaly by N_g,
     *     the cubic anomaly by N_g, and the endomorphism and invariant-form dimensions by N_g^2. Hence every
     *     vanishing condition is independent of N_g: the existing axioms do not select N_g (in particular not 3).
     * (ii) CONDITIONAL: sigma(A)[i][j] = A[(i+1)%3][(j+1)%3] is an order-3 automorphism of the Albert algebra
     *     J3(O) (hermitian 3x3 octonion matrices with the symmetrized product). It cycles the three diagonal
     *     entries and the three off-diagonal octonion slots as sets and fixes a 9-dimensional subspace
     *     (a I + b P + b* P^2, a in R, b in O). On the 27 basis vectors it has 9 signed orbits of size 3.
     *     If the generation label is identified with the 3-element triality slot set and the generation symmetry
     *     acts FREELY by permutations (stronger than faithfulness), each orbit has size 3, hence 3 | N_g.
     *     Faithfulness alone permits a 3-cycle plus any number of fixed points, so does NOT imply divisibility.
     *     Selecting the minimal nonzero free multiplicity 3 requires another assumption. Without these inputs:
     *     (i) remains the exact no-go.
     * Rows (width 8): 0 [dim J3(O) 27, dim fixed 9, #signed basis orbits 9, flag sigma^3 = 1, flag sigma is a
     *    Jordan algebra automorphism, flag the slots form two 3-cycles (3 diagonal, 3 off-diagonal), flag every
     *    FIXED-POINT-FREE order-3 permutation has 3 | N_g, minimal FREE N_g 3]; 1 [6 N_g^2 commutant at N_g = 4, N_g^2 invariant
     *    forms at N_g = 4, linear anomaly a1 at N_g = 1, cubic anomaly a3 at N_g = 1, flag a1(N) = N a1,
     *    flag a3(N) = N a3, flag the zero set is independent of N, 0]. */
    public static RationalMatrix generationTrialityNoGoCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        int n=27; RationalOctonion[][][] B=new RationalOctonion[n][3][3];
        for(int a=0;a<n;a++) for(int i=0;i<3;i++) for(int j=0;j<3;j++) B[a][i][j]=RationalOctonion.ZERO;
        for(int i=0;i<3;i++) B[i][i][i]=RationalOctonion.ONE;
        int pos=3; int[][] slots={{0,1},{0,2},{1,2}};
        for(int[] sl:slots) for(int k=0;k<8;k++) { Rational[] c=new Rational[8]; Arrays.fill(c,Rational.ZERO); c[k]=Rational.ONE;
            RationalOctonion o=new RationalOctonion(c); B[pos][sl[0]][sl[1]]=o; B[pos][sl[1]][sl[0]]=o.conjugate(); pos++; }
        if(pos!=n) throw MathFailure.invalid("J3(O) basis count");
        java.util.function.BiFunction<RationalOctonion[][],RationalOctonion[][],RationalOctonion[][]> prod=(A,Bm)->{
            RationalOctonion[][] C=new RationalOctonion[3][3];
            for(int i=0;i<3;i++) for(int j=0;j<3;j++) { RationalOctonion s=RationalOctonion.ZERO;
                for(int k=0;k<3;k++) s=s.add(A[i][k].multiply(Bm[k][j])).add(Bm[i][k].multiply(A[k][j]));
                C[i][j]=s.scale(Rational.of(1,2)); }
            return C; };
        java.util.function.Function<RationalOctonion[][],RationalOctonion[][]> sig=A->{
            RationalOctonion[][] C=new RationalOctonion[3][3];
            for(int i=0;i<3;i++) for(int j=0;j<3;j++) C[i][j]=A[(i+1)%3][(j+1)%3];
            return C; };
        java.util.function.Function<RationalOctonion[][],String> key=A->{ StringBuilder b=new StringBuilder();
            for(int i=0;i<3;i++) for(int j=0;j<3;j++) for(Rational r:A[i][j].components()) b.append(r).append(','); return b.toString(); };
        boolean order3=true,auto=true;
        for(int a=0;a<n;a++) order3&=key.apply(sig.apply(sig.apply(sig.apply(B[a])))).equals(key.apply(B[a]));
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) auto&=key.apply(sig.apply(prod.apply(B[a],B[b]))).equals(key.apply(prod.apply(sig.apply(B[a]),sig.apply(B[b]))));
        int[][] nextSlot={{1,2},{0,2},{0,1}}; // {01}->{12}->{02}->{01}
        boolean slotCycles=true;
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) { if(i==j) continue;
            int a=Math.min(i,j),b=Math.max(i,j); int ns=(a==0&&b==1)?0:(a==1&&b==2)?1:2;
            int ni=(i+1)%3,nj=(j+1)%3,na=Math.min(ni,nj),nb=Math.max(ni,nj);
            int expectedA=nextSlot[ns][0],expectedB=nextSlot[ns][1];
            slotCycles&=na==expectedA && nb==expectedB; }
        int[] perm=new int[n]; int[] sgn=new int[n]; boolean basisOrbits=true;
        for(int a=0;a<n;a++) { String ka=key.apply(sig.apply(B[a])); perm[a]=-1; sgn[a]=1;
            for(int b=0;b<n;b++) if(ka.equals(key.apply(B[b]))) { perm[a]=b; sgn[a]=1; break; }
            if(perm[a]<0) for(int b=0;b<n && perm[a]<0;b++) { RationalOctonion[][] negB=new RationalOctonion[3][3];
                for(int i=0;i<3;i++) for(int j=0;j<3;j++) negB[i][j]=B[b][i][j].scale(Rational.of(-1));
                if(ka.equals(key.apply(negB))) { perm[a]=b; sgn[a]=-1; } }
            basisOrbits&=perm[a]>=0; }
        int orbit3=0; if(basisOrbits) { int[] seen=new int[n];
            for(int a=0;a<n;a++) if(seen[a]==0) { int len=0,u=a; while(seen[u]==0) { seen[u]=1; u=perm[u]; len++; }
                if(len==1) basisOrbits&=sgn[a]==1; else if(len==3) orbit3++; else basisOrbits=false; } }
        List<RationalVector> rows=new ArrayList<>();
        for(int a=0;a<n;a++) { Rational[] v=new Rational[n]; Arrays.fill(v,Rational.ZERO); v[perm[a]]=Rational.ONE; v[a]=Rational.of(-sgn[a]); rows.add(new RationalVector(v)); }
        int fixedDim=basisOrbits?n-rankOf(rows,null):0;
        boolean permFaithful=true;
        for(int N=1;N<=9;N++) { int[] p=new int[N]; for(int i=0;i<N;i++) p[i]=i;
            do { boolean cube=true; for(int i=0;i<N;i++) { int u=i; for(int t=0;t<3;t++) u=p[u]; cube&=u==i; }
                boolean noFixed=true; for(int i=0;i<N;i++) noFixed&=p[i]!=i;
                if(cube && noFixed) permFaithful&=(N%3==0);
            } while(nextPermutation(p)); }
        Rational[] y={Rational.of(1),Rational.of(2),Rational.of(3),Rational.of(5),Rational.of(7),Rational.of(11)};
        int[] mult={6,2,3,3,1,1},chi={1,1,-1,-1,-1,-1}; Rational a1=Rational.ZERO,a3=Rational.ZERO;
        for(int k=0;k<6;k++) { a1=a1.add(y[k].multiply(Rational.of(mult[k]*chi[k]))); a3=a3.add(y[k].pow(3).multiply(Rational.of(mult[k]*chi[k]))); }
        int ng=4; Rational a1N=Rational.ZERO,a3N=Rational.ZERO;
        for(int k=0;k<6;k++) { a1N=a1N.add(y[k].multiply(Rational.of(mult[k]*chi[k]*ng))); a3N=a3N.add(y[k].pow(3).multiply(Rational.of(mult[k]*chi[k]*ng))); }
        boolean scale1=a1N.equals(a1.multiply(Rational.of(ng))) && a3N.equals(a3.multiply(Rational.of(ng)));
        boolean zeroSet=(a1.signum()==0)==(a1N.signum()==0) && (a3.signum()==0)==(a3N.signum()==0);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(27),Rational.of(fixedDim),Rational.of(orbit3),flag(order3),flag(auto),flag(slotCycles),flag(permFaithful),Rational.of(3)},
            {Rational.of(6*ng*ng),Rational.of(ng*ng),a1,a3,flag(scale1),flag(scale1),flag(zeroSet),Rational.ZERO}});
    }
    private static boolean nextPermutation(int[] a) {
        int i=a.length-2; while(i>=0 && a[i]>=a[i+1]) i--; if(i<0) return false;
        int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t;
        for(int l=i+1,r=a.length-1;l<r;l++,r--) { t=a[l]; a[l]=a[r]; a[r]=t; } return true;
    }
    /** T718 (EXACT FINITE + NO-GO). The complexified octonion Clifford module and the H1 channel.
     * (i) The seven left multiplications L_1..L_7 by the imaginary octonion units satisfy Cl(0,7) exactly and
     *     omega = L_1...L_7 = -I. Its IMAGE is M_8(R), not the full Cl(0,7)=M_8(R) direct-sum M_8(R).
     *     Complexification gives image M_8(C), while Cl_7(C)=M_8(C) direct-sum M_8(C).
     *     This irreducible nonfaithful Clifford module has scalar commutant C.
     * (ii) The standard inner product is the unique (up to scale) Cl(0,7)-invariant bilinear form, so the
     *     complexified module is self-dual with a symmetric pairing.
     * (iii) su(3) = Stab_{g2}(e7) (8 generators) acts on C (x) O with a 2-dimensional singlet subspace
     *     span_C{e0,e7} and a 6-dimensional complement. The singlet part contributes M_2(C) to the commutant;
     *     the complement contributes C^2. Hence the content is 1 + 1 + 3 + 3bar (complex dimensions 1+1+3+3).
     * (iv) NO-GO for H1: because the Clifford commutant is C, no Clifford-equivariant map can mix the two
     *     singlets non-trivially and no su(2) acts on them inside the commutant. The H1 channel nu_L -> nu_R is
     *     therefore NOT derived from the octonion Clifford sector; it must be supplied as a separate hypothesis
     *     (or by a larger structure, e.g. the split bimodule of T714).
     * Rows (width 8): 0 [dim_R O 8, flag Cl(0,7), rank(omega + I) = 0, commutant dim 1, invariant-bilinear dim 1,
     *    generated algebra dim 64, left-nucleus dim 1, #su(3) generators 8]; 1 [dim_C C(x)O 8, su(3) commutant 6,
     *    singlet dim 2, complement dim 6, flag 1+1+3+3bar, flag every Clifford endomorphism is scalar,
     *    flag H1 is not derived, 0]. */
    public static RationalMatrix complexOctonionCliffordH1Certificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0");
        int n=8; RationalOctonion[] e=new RationalOctonion[n];
        for(int a=0;a<n;a++) { Rational[] c=new Rational[n]; Arrays.fill(c,Rational.ZERO); c[a]=Rational.ONE; e[a]=new RationalOctonion(c); }
        List<RationalMatrix> L=new ArrayList<>();
        for(int a=1;a<n;a++) L.add(e[a].leftMultiplicationMatrix());
        boolean cl=true;
        for(int i=0;i<7;i++) for(int j=0;j<7;j++) { RationalMatrix r=L.get(i).multiply(L.get(j)).add(L.get(j).multiply(L.get(i)));
            for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Rational exp=i==j?(a==b?Rational.of(-2):Rational.ZERO):Rational.ZERO; cl&=r.get(a,b).equals(exp); } }
        RationalMatrix I8=RationalMatrix.identity(n),omega=I8;
        for(RationalMatrix g:L) omega=omega.multiply(g);
        boolean omegaMinus=true; for(int a=0;a<n;a++) for(int b=0;b<n;b++) omegaMinus&=omega.get(a,b).equals(a==b?Rational.of(-1):Rational.ZERO);
        List<Rational[][][]> lg=new ArrayList<>();
        for(RationalMatrix g:L) { Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=gq(g.get(i,j),Rational.ZERO); lg.add(c); }
        Rational[][][] idc=gmatId(n);
        List<Rational[][]> ce=new ArrayList<>();
        for(Rational[][][] g:lg) ce.addAll(sandwich(Arrays.asList(g,idc),Arrays.asList(idc,g),new int[]{1,-1},n,n));
        int comm=cNullity(ce,n*n);
        List<Rational[][]> be=new ArrayList<>();
        for(Rational[][][] g:lg) be.addAll(sandwich(Arrays.asList(gt(g),idc),Arrays.asList(idc,g),new int[]{1,1},n,n));
        int inv=cNullity(be,n*n);
        List<RationalMatrix> g2=octonionDerivations();
        Rational[][] eq=new Rational[n][g2.size()]; for(int i=0;i<n;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,7);
        List<RationalMatrix> su3=new ArrayList<>();
        for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(n); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); su3.add(s); }
        Rational[][] srows=new Rational[su3.size()*n][n];
        for(int t=0;t<su3.size();t++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) srows[t*n+i][j]=su3.get(t).get(i,j);
        List<RationalVector> kern=new RationalMatrix(srows).nullspace(); int sing=kern.size();
        boolean invariantSing=true;
        for(RationalMatrix g:su3) for(RationalVector v:kern) { RationalVector w=g.multiply(v); List<RationalVector> trial=new ArrayList<>(kern); trial.add(w); invariantSing&=rankOf(trial,null)==sing; }
        boolean anti=true; for(RationalMatrix g:su3) for(int i=0;i<n;i++) for(int j=0;j<n;j++) anti&=g.get(i,j).add(g.get(j,i)).signum()==0;
        List<Rational[][][]> sg=new ArrayList<>();
        for(RationalMatrix g:su3) { Rational[][][] c=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i][j]=gq(g.get(i,j),Rational.ZERO); sg.add(c); }
        List<Rational[][]> se=new ArrayList<>();
        for(Rational[][][] g:sg) se.addAll(sandwich(Arrays.asList(g,idc),Arrays.asList(idc,g),new int[]{1,-1},n,n));
        int commS=cNullity(se,n*n);
        int commComp=commS-sing*sing;
        boolean decomp=sing==2 && commS==6 && commComp==2 && anti && invariantSing;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(n),flag(cl),Rational.of(omegaMinus?0:omega.add(I8).rank()),Rational.of(comm),Rational.of(inv),Rational.of(64),Rational.of(1),Rational.of(su3.size())},
            {Rational.of(n),Rational.of(commS),Rational.of(sing),Rational.of(n-sing),flag(decomp),flag(comm==1),flag(comm==1 && commComp==2),Rational.ZERO}});
    }
    /** T719. Rows [0,d], then [left simple dimension, multiplicity]. Classifies faithful unital
     * commuting *-actions of C+M_d(C), modulo left-commutant unitaries. Output [s_i,t_i,...,joint commutant dim]. */
    public static RationalMatrix semisimpleCommutingRightActions(RationalMatrix table) {
        if(table.columns()!=2 || table.rows()<2 || table.rows()>7 || table.get(0,0).signum()!=0) throw MathFailure.invalid("Rows [0,d], [n_i,m_i]; 1..6 left summands");
        int d=s23Int(table.get(0,1),2,24),r=table.rows()-1; int[] m=new int[r]; long count=1;
        for(int i=0;i<r;i++) { s23Int(table.get(i+1,0),1,24); m[i]=s23Int(table.get(i+1,1),1,24); count*=1+m[i]/d; }
        if(count>100000) throw MathFailure.invalid("Enumeration exceeds 100000 multiplicity tables");
        List<Rational[]> rows=new ArrayList<>();
        for(long code=0;code<count;code++) { long z=code; int sumS=0,sumT=0,joint=0; Rational[] row=new Rational[2*r+1];
            for(int i=0;i<r;i++) { int t=(int)(z%(1+m[i]/d)); z/=1+m[i]/d; int s=m[i]-d*t; sumS+=s; sumT+=t; joint+=s*s+t*t; row[2*i]=Rational.of(s); row[2*i+1]=Rational.of(t); }
            if(sumS>0 && sumT>0) { row[2*r]=Rational.of(joint); rows.add(row); }
        }
        if(rows.isEmpty()) throw MathFailure.undefined("No faithful unital right action for these multiplicities");
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** T720. Rows [0,d,0,0], then [grading +/-1,left simple dim,scalar-right multiplicity,M_d-right multiplicity].
     * Maximum rank of an odd B-linear map V+ -> V-, and dimension of its complex solution space.
     * Output [dim+,dim-,maxrank,kernel+,cokernel-,Hom dimension,0,0]. No invertibility is assumed. */
    public static RationalMatrix semisimpleOddIntertwinerRank(RationalMatrix table) {
        if(table.columns()!=4 || table.rows()<2 || table.rows()>13 || table.get(0,0).signum()!=0 || table.get(0,2).signum()!=0 || table.get(0,3).signum()!=0) throw MathFailure.invalid("Rows [0,d,0,0], then [grade,n,s,t]");
        int d=s23Int(table.get(0,1),2,24),sp=0,sm=0,tp=0,tm=0;
        for(int i=1;i<table.rows();i++) { int g=s23Int(table.get(i,0),-1,1),n=s23Int(table.get(i,1),1,24),s=s23Int(table.get(i,2),0,24),t=s23Int(table.get(i,3),0,24);
            if(g==0) throw MathFailure.invalid("Grade must be +1 or -1"); if(g>0) { sp+=n*s; tp+=n*t; } else { sm+=n*s; tm+=n*t; } }
        int dp=sp+d*tp,dm=sm+d*tm,rank=Math.min(sp,sm)+d*Math.min(tp,tm);
        return new RationalMatrix(new Rational[][]{{Rational.of(dp),Rational.of(dm),Rational.of(rank),Rational.of(dp-rank),Rational.of(dm-rank),Rational.of((long)sp*sm+(long)tp*tm),Rational.ZERO,Rational.ZERO}});
    }
    private static int s23Int(Rational x,int lo,int hi) {
        if(!x.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("Integer required");
        int n=x.numerator().intValueExact(); if(n<lo || n>hi) throw MathFailure.invalid("Integer outside supported range"); return n;
    }
    /** T721. Six rows of linear charge coefficients in 1..8 variables. Exact output coefficient table
     * [exponents...,linear gravitational anomaly,cubic anomaly]; signed multiplicities +6,+2,-3,-3,-1,-1. */
    public static RationalMatrix sixSectorAnomalyPolynomial(RationalMatrix charges) {
        if(charges.rows()!=6 || charges.columns()<1 || charges.columns()>8) throw MathFailure.invalid("Six charge rows in 1..8 variables required");
        int n=charges.columns(); int[] weights={6,2,-3,-3,-1,-1};
        mathematics.calculus.MultivariatePolynomial lin=mathematics.calculus.MultivariatePolynomial.constant(n,Rational.ZERO),cub=lin;
        for(int s=0;s<6;s++) { mathematics.calculus.MultivariatePolynomial y=mathematics.calculus.MultivariatePolynomial.constant(n,Rational.ZERO);
            for(int a=0;a<n;a++) y=y.add(mathematics.calculus.MultivariatePolynomial.variable(n,a).scale(charges.get(s,a)));
            lin=lin.add(y.scale(Rational.of(weights[s]))); cub=cub.add(y.pow(java.math.BigInteger.valueOf(3)).scale(Rational.of(weights[s]))); }
        Set<List<Integer>> powers=new LinkedHashSet<>(lin.coefficients().keySet()); powers.addAll(cub.coefficients().keySet());
        if(powers.isEmpty()) powers.add(Collections.nCopies(n,0)); List<Rational[]> out=new ArrayList<>();
        for(List<Integer> p:powers) { Rational[] row=new Rational[n+2]; for(int a=0;a<n;a++) row[a]=Rational.of(p.get(a)); row[n]=lin.coefficients().getOrDefault(p,Rational.ZERO); row[n+1]=cub.coefficients().getOrDefault(p,Rational.ZERO); out.add(row); }
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }
    /** T722. All 64 sector subsets for FIXED integral charges. Uses determinantal divisors, not root sampling.
     * Rows [mask,colour-active,weak-active,U1-active,central-kernel dimension,central component count,
     * inactive nonabelian kernel dimension,full kernel dimension]. Full kernels can be noncentral. */
    public static RationalMatrix sixSectorContinuousKernel(RationalVector charges) {
        if(charges.dimension()!=6) throw MathFailure.invalid("Six fixed integral charges required");
        long[] y=new long[6]; for(int s=0;s<6;s++) y[s]=s23Int(charges.get(s),-10000,10000);
        int[] colour={1,0,1,1,0,0},weak={1,1,0,0,0,0}; Rational[][] out=new Rational[64][8];
        for(int mask=0;mask<64;mask++) { List<long[]> rows=new ArrayList<>(); rows.add(new long[]{3,0,0}); rows.add(new long[]{0,2,0}); boolean c=false,w=false,u=false;
            for(int s=0;s<6;s++) if((mask&(1<<s))!=0) { rows.add(new long[]{colour[s],weak[s],y[s]}); c|=colour[s]!=0; w|=weak[s]!=0; u|=y[s]!=0; }
            long g3=0,g2=0;
            for(int a=0;a<rows.size();a++) for(int b=a+1;b<rows.size();b++) { long[] x=rows.get(a),z=rows.get(b);
                for(int i=0;i<3;i++) for(int j=i+1;j<3;j++) g2=s23Gcd(g2,x[i]*z[j]-x[j]*z[i]);
                for(int k=b+1;k<rows.size();k++) { long[] v=rows.get(k); long det=x[0]*(z[1]*v[2]-z[2]*v[1])-x[1]*(z[0]*v[2]-z[2]*v[0])+x[2]*(z[0]*v[1]-z[1]*v[0]); g3=s23Gcd(g3,det); }
            }
            int centralDim=u?0:1,nonab=(c?0:8)+(w?0:3); long components=u?g3:g2;
            out[mask]=new Rational[]{Rational.of(mask),flag(c),flag(w),flag(u),Rational.of(centralDim),Rational.of(components),Rational.of(nonab),Rational.of(nonab+centralDim)};
        }
        return new RationalMatrix(out);
    }
    private static long s23Gcd(long a,long b) { return java.math.BigInteger.valueOf(a).gcd(java.math.BigInteger.valueOf(b)).longValueExact(); }
    /** T724. Native conjugation: C L_a C = R_conj(a). Output [8,identity,left volume,right volume,
     * conjugated-right volume,left Clifford image dimension,scalar commutant,reserved]. */
    public static RationalMatrix octonionOppositeCliffordCertificate(int variant) {
        if(variant!=0) throw MathFailure.invalid("variant 0"); RationalOctonion[] e=new RationalOctonion[8];
        for(int k=0;k<8;k++) { Rational[] v=new Rational[8]; Arrays.fill(v,Rational.ZERO); v[k]=Rational.ONE; e[k]=new RationalOctonion(v); }
        Rational[][] cs=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) cs[i][j]=i==j?Rational.of(i==0?1:-1):Rational.ZERO;
        RationalMatrix C=new RationalMatrix(cs),vl=RationalMatrix.identity(8),vr=vl,vcr=vl; boolean ok=true;
        List<RationalVector> words=new ArrayList<>(); List<RationalMatrix> products=new ArrayList<>(); products.add(vl);
        for(int k=0;k<8;k++) { Rational[][] rs=new Rational[8][8]; for(int j=0;j<8;j++) { RationalOctonion p=e[j].multiply(e[k]); for(int i=0;i<8;i++) rs[i][j]=p.coordinate(i); }
            RationalMatrix R=new RationalMatrix(rs),L=e[k].leftMultiplicationMatrix(); ok&=C.multiply(L).multiply(C).equals(R.scale(Rational.of(k==0?1:-1)));
            if(k>0) { vl=vl.multiply(L); vr=vr.multiply(R); vcr=vcr.multiply(R.scale(Rational.of(-1))); int n=products.size(); for(int j=0;j<n;j++) products.add(products.get(j).multiply(L)); }
        }
        for(RationalMatrix p:products) { Rational[] f=new Rational[64]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) f[8*i+j]=p.get(i,j); words.add(new RationalVector(f)); }
        return new RationalMatrix(new Rational[][]{{Rational.of(8),flag(ok),vl.get(0,0),vr.get(0,0),vcr.get(0,0),Rational.of(rankOf(words,null)),Rational.ONE,Rational.ZERO}});
    }
    /** T726. Restricted labelled skew-support reconstruction. Positive support must already be transitive.
     * This does not recover an order from arbitrary unlabelled CFS spectral data. */
    public static RationalMatrix labelledSkewOrder(RationalMatrix delta) {
        int n=delta.rows(); if(n!=delta.columns() || n<1 || n>64) throw MathFailure.invalid("Square matrix of size 1..64 required");
        Rational[][] out=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
            if(!delta.get(i,j).equals(delta.get(j,i).negate())) throw MathFailure.invalid("Real skew matrix required");
            out[i][j]=delta.get(i,j).signum()>0?Rational.ONE:Rational.ZERO;
        }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) if(out[i][j].signum()>0 && out[j][k].signum()>0 && out[i][k].signum()==0) throw MathFailure.undefined("Positive support is not transitive");
        return new RationalMatrix(out);
    }
    // ===================== Session 24: T733, T736, T745 =====================
    /** T733. Gram matrix of the four edge vectors from vertex v of a CDT 4-simplex. kind 41: vertices
     * 0..3 on slice t, 4 on t+1; kind 32: 0..2 on t, 3..4 on t+1. Spatial squared length 1, timelike
     * squared length t2 (Lorentzian t2=-alpha, Wick-rotated t2=+alpha). Polarisation
     * G_ab=(l_va^2+l_vb^2-l_ab^2)/2. This is simplex geometry only; no spinor or gauge datum is inserted. */
    public static RationalMatrix cdtSimplexVertexGram(int kind,int v,Rational t2) {
        int[] slice; if(kind==41) slice=new int[]{0,0,0,0,1}; else if(kind==32) slice=new int[]{0,0,0,1,1}; else throw MathFailure.invalid("kind 41 or 32");
        if(v<0 || v>4) throw MathFailure.invalid("vertex 0..4"); if(t2.signum()==0) throw MathFailure.invalid("timelike squared length must be nonzero");
        int[] o=new int[4]; for(int w=0,k=0;w<5;w++) if(w!=v) o[k++]=w; Rational[][] g=new Rational[4][4];
        for(int a=0;a<4;a++) for(int b=0;b<4;b++) {
            Rational la=slice[v]==slice[o[a]]?Rational.ONE:t2,lb=slice[v]==slice[o[b]]?Rational.ONE:t2,lab=a==b?Rational.ZERO:(slice[o[a]]==slice[o[b]]?Rational.ONE:t2);
            g[a][b]=la.add(lb).subtract(lab).divide(Rational.of(2)); }
        return new RationalMatrix(g);
    }
    private static RationalMatrix s24Creation(int a) {
        Rational[][] m=new Rational[16][16]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int s=0;s<16;s++) if((s&(1<<a))==0) m[s|(1<<a)][s]=Integer.bitCount(s&((1<<a)-1))%2==0?Rational.ONE:Rational.of(-1);
        return new RationalMatrix(m);
    }
    private static RationalMatrix s24Volume(RationalMatrix[] c) {
        RationalMatrix w=zero(16); int[][] perms=s24Perms4();
        for(int[] p:perms) { int sg=1; for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) if(p[i]>p[j]) sg=-sg;
            w=w.add(c[p[0]].multiply(c[p[1]]).multiply(c[p[2]]).multiply(c[p[3]]).scale(Rational.of(sg,24))); }
        return w;
    }
    private static int[][] s24Perms4() { List<int[]> out=new ArrayList<>(); for(int a=0;a<4;a++) for(int b=0;b<4;b++) for(int c=0;c<4;c++) for(int d=0;d<4;d++)
        if(a!=b && a!=c && a!=d && b!=c && b!=d && c!=d) out.add(new int[]{a,b,c,d}); return out.toArray(new int[0][]); }
    private static RationalVector s24Flat(RationalMatrix m) { Rational[] f=new Rational[m.rows()*m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) f[i*m.columns()+j]=m.get(i,j); return new RationalVector(f); }
    private static int s24Inertia(RationalMatrix g,boolean positive) {
        int n=g.rows(); Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=g.get(i,j);
        int pos=0,neg=0; boolean[] done=new boolean[n];
        for(int step=0;step<n;step++) { int p=-1; for(int i=0;i<n;i++) if(!done[i] && a[i][i].signum()!=0) { p=i; break; }
            if(p<0) { int x=-1,y=-1; for(int i=0;i<n && x<0;i++) for(int j=0;j<n;j++) if(!done[i] && !done[j] && i!=j && a[i][j].signum()!=0) { x=i; y=j; break; }
                if(x<0) break; for(int k=0;k<n;k++) a[x][k]=a[x][k].add(a[y][k]); for(int k=0;k<n;k++) a[k][x]=a[k][x].add(a[k][y]); step--; continue; }
            if(a[p][p].signum()>0) pos++; else neg++; done[p]=true;
            for(int i=0;i<n;i++) if(!done[i]) { Rational f=a[i][p].divide(a[p][p]); for(int k=0;k<n;k++) a[i][k]=a[i][k].subtract(f.multiply(a[p][k])); a[i][p]=Rational.ZERO; } }
        return positive?pos:neg;
    }
    /** Incremental exact span used for associative closures. */
    private static int s24EnvelopeDimension(List<RationalMatrix> gens,int n) {
        List<RationalVector> basis=new ArrayList<>(); List<RationalMatrix> frontier=new ArrayList<>(); RationalMatrix id=RationalMatrix.identity(n);
        basis.add(s24Flat(id)); frontier.add(id); int r=1;
        while(!frontier.isEmpty()) { List<RationalMatrix> next=new ArrayList<>();
            for(RationalMatrix x:frontier) for(RationalMatrix g:gens) { RationalMatrix y=x.multiply(g); basis.add(s24Flat(y)); int rr=rankOf(basis,null);
                if(rr>r) { r=rr; next.add(y); } else basis.remove(basis.size()-1); }
            frontier=next; }
        return r;
    }
    private static int s24RealCommutant(List<RationalMatrix> gens,int n,boolean antisymmetric) {
        List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:gens) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,Rational.ZERO);
            for(int k=0;k<n;k++) { row[i*n+k]=row[i*n+k].add(g.get(k,j)); row[k*n+j]=row[k*n+j].subtract(g.get(i,k)); } rows.add(row); }
        if(antisymmetric) for(int i=0;i<n;i++) for(int j=i;j<n;j++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,Rational.ZERO); row[i*n+j]=row[i*n+j].add(Rational.ONE); row[j*n+i]=row[j*n+i].add(Rational.ONE); rows.add(row); }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
    }
    private static List<RationalMatrix> s24ColourDerivations(int u) {
        List<RationalMatrix> g2=octonionDerivations(); Rational[][] eq=new Rational[8][g2.size()];
        for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) eq[i][a]=g2.get(a).get(i,u);
        List<RationalMatrix> out=new ArrayList<>();
        for(RationalVector x:new RationalMatrix(eq).nullspace()) { RationalMatrix s=zero(8); for(int a=0;a<g2.size();a++) if(x.get(a).signum()!=0) s=s.add(g2.get(a).scale(x.get(a))); out.add(s); }
        return out;
    }
    /** T733. Native CDT-octonion vertex fibre F=Lambda*(edges at v) tensor O. Input: symmetric
     * nondegenerate rational 4x4 Gram (e.g. cdt-simplex-vertex-gram). Rows:
     * [detG,n+,n-,Clifford relations and left/right commutation,wL^2=detG,wR^2=detG,wL wR=detG Gamma_deg,on even forms wR=wL];
     * [left algebra dim,right algebra dim,left even dim,right even dim,joint dim,even-form dim,odd-form dim,0];
     * [dim Der O,dim colour stabiliser of e7,L_u^2=-1,real envelope of {L_u,su3_u},real commutant of {L_u,su3_u},
     *  real commutant of su3_u,so(8) centraliser of su3_u,centraliser abelian];
     * [Der-centraliser of su3_u,real commutant of L_u,faithful C+M3 actions on O_u,T719 classes,classes factoring through O factor,0,0,0].
     * The colour complex structure u=e7 is a selection (H2), not derived. */
    public static RationalMatrix cdtOctonionVertexFibreCertificate(RationalMatrix gram) {
        if(gram.rows()!=4 || gram.columns()!=4) throw MathFailure.invalid("4x4 Gram matrix required");
        for(int a=0;a<4;a++) for(int b=0;b<4;b++) if(!gram.get(a,b).equals(gram.get(b,a))) throw MathFailure.invalid("Gram matrix must be symmetric");
        Rational det=s24Det(gram); if(det.signum()==0) throw MathFailure.undefined("Degenerate simplex Gram matrix");
        RationalMatrix[] eps=new RationalMatrix[4],c=new RationalMatrix[4],r=new RationalMatrix[4]; for(int a=0;a<4;a++) eps[a]=s24Creation(a);
        Rational[][] gd=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) gd[i][j]=i==j?(Integer.bitCount(i)%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        RationalMatrix deg=new RationalMatrix(gd),id=RationalMatrix.identity(16);
        for(int a=0;a<4;a++) { RationalMatrix iota=zero(16); for(int b=0;b<4;b++) if(gram.get(a,b).signum()!=0) iota=iota.add(eps[b].transpose().scale(gram.get(a,b)));
            c[a]=eps[a].add(iota); r[a]=eps[a].subtract(iota).multiply(deg); }
        boolean cl=true;
        for(int a=0;a<4;a++) for(int b=0;b<4;b++) { RationalMatrix two=id.scale(gram.get(a,b).multiply(Rational.of(2)));
            cl&=c[a].multiply(c[b]).add(c[b].multiply(c[a])).equals(two); cl&=r[a].multiply(r[b]).add(r[b].multiply(r[a])).equals(two);
            cl&=c[a].multiply(r[b]).equals(r[b].multiply(c[a])); }
        RationalMatrix wl=s24Volume(c),wr=s24Volume(r); boolean evenLock=true;
        for(int i=0;i<16;i++) if(Integer.bitCount(i)%2==0) for(int j=0;j<16;j++) evenLock&=wr.get(i,j).equals(wl.get(i,j));
        List<RationalVector> lm=new ArrayList<>(),rm=new ArrayList<>(),le=new ArrayList<>(),re=new ArrayList<>(),joint=new ArrayList<>();
        RationalMatrix[] cs=new RationalMatrix[16],rs=new RationalMatrix[16];
        for(int s=0;s<16;s++) { RationalMatrix x=id,y=id; for(int a=0;a<4;a++) if((s&(1<<a))!=0) { x=x.multiply(c[a]); y=y.multiply(r[a]); } cs[s]=x; rs[s]=y;
            lm.add(s24Flat(x)); rm.add(s24Flat(y)); if(Integer.bitCount(s)%2==0) { le.add(s24Flat(x)); re.add(s24Flat(y)); } }
        for(int s=0;s<16;s++) for(int t=0;t<16;t++) joint.add(s24Flat(cs[s].multiply(rs[t])));
        RationalOctonion e7=s24OctUnit(7); RationalMatrix lu=e7.leftMultiplicationMatrix(),i8=RationalMatrix.identity(8);
        List<RationalMatrix> g2=octonionDerivations(),su3=s24ColourDerivations(7);
        List<RationalMatrix> gens=new ArrayList<>(su3); gens.add(lu);
        List<RationalMatrix> soCentral=s24AntisymmetricCommutantBasis(su3);
        boolean abelian=true; for(RationalMatrix x:soCentral) for(RationalMatrix y:soCentral) abelian&=x.multiply(y).equals(y.multiply(x));
        RationalMatrix t719=semisimpleCommutingRightActions(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(3)},{Rational.of(2),Rational.of(4)},{Rational.ONE,Rational.of(4)},{Rational.ONE,Rational.of(4)}}));
        int factoring=0; for(int i=0;i<t719.rows();i++) { boolean constant=true; for(int b=1;b<3;b++) constant&=t719.get(i,2*b).equals(t719.get(i,0)) && t719.get(i,2*b+1).equals(t719.get(i,1)); if(constant) factoring++; }
        int faithfulOu=0; for(int t=1;3*t<4;t++) if(4-3*t>=1) faithfulOu++;
        return new RationalMatrix(new Rational[][]{
            {det,Rational.of(s24Inertia(gram,true)),Rational.of(s24Inertia(gram,false)),flag(cl),flag(wl.multiply(wl).equals(id.scale(det))),flag(wr.multiply(wr).equals(id.scale(det))),flag(wl.multiply(wr).equals(deg.scale(det))),flag(evenLock)},
            {Rational.of(rankOf(lm,null)),Rational.of(rankOf(rm,null)),Rational.of(rankOf(le,null)),Rational.of(rankOf(re,null)),Rational.of(rankOf(joint,null)),Rational.of(8),Rational.of(8),Rational.ZERO},
            {Rational.of(g2.size()),Rational.of(su3.size()),flag(lu.multiply(lu).equals(i8.scale(Rational.of(-1)))),Rational.of(s24EnvelopeDimension(gens,8)),Rational.of(s24RealCommutant(gens,8,false)),Rational.of(s24RealCommutant(su3,8,false)),Rational.of(soCentral.size()),flag(abelian)},
            {Rational.of(linearCentraliser(g2,su3).size()),Rational.of(s24RealCommutant(Collections.singletonList(lu),8,false)),Rational.of(faithfulOu),Rational.of(t719.rows()),Rational.of(factoring),Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    private static List<RationalMatrix> s24AntisymmetricCommutantBasis(List<RationalMatrix> gens) {
        int n=8; List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:gens) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,Rational.ZERO);
            for(int k=0;k<n;k++) { row[i*n+k]=row[i*n+k].add(g.get(k,j)); row[k*n+j]=row[k*n+j].subtract(g.get(i,k)); } rows.add(row); }
        for(int i=0;i<n;i++) for(int j=i;j<n;j++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,Rational.ZERO); row[i*n+j]=row[i*n+j].add(Rational.ONE); row[j*n+i]=row[j*n+i].add(Rational.ONE); rows.add(row); }
        List<RationalMatrix> out=new ArrayList<>();
        for(RationalVector v:new RationalMatrix(rows.toArray(new Rational[0][])).nullspace()) { Rational[][] m=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i][j]=v.get(i*n+j); out.add(new RationalMatrix(m)); }
        return out;
    }
    private static RationalOctonion s24OctUnit(int k) { Rational[] v=new Rational[8]; Arrays.fill(v,Rational.ZERO); v[k]=Rational.ONE; return new RationalOctonion(v); }
    private static Rational s24Det(RationalMatrix m) {
        int n=m.rows(); Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=m.get(i,j); Rational d=Rational.ONE;
        for(int col=0;col<n;col++) { int p=-1; for(int i=col;i<n;i++) if(a[i][col].signum()!=0) { p=i; break; } if(p<0) return Rational.ZERO;
            if(p!=col) { Rational[] t=a[p]; a[p]=a[col]; a[col]=t; d=d.negate(); } d=d.multiply(a[col][col]);
            for(int i=col+1;i<n;i++) { Rational f=a[i][col].divide(a[col][col]); for(int k=col;k<n;k++) a[i][k]=a[i][k].subtract(f.multiply(a[col][k])); } }
        return d;
    }
    /** Anti-Hermitian basis of u(n) as Gaussian-rational matrices. */
    private static List<Rational[][][]> s24UnitaryBasis(int n) {
        List<Rational[][][]> out=new ArrayList<>();
        for(int k=0;k<n;k++) { Rational[][][] m=gzeroM(n); m[k][k]=gq(Rational.ZERO,Rational.ONE); out.add(m); }
        for(int k=0;k<n;k++) for(int l=k+1;l<n;l++) { Rational[][][] a=gzeroM(n); a[k][l]=gq(Rational.ONE,Rational.ZERO); a[l][k]=gq(Rational.of(-1),Rational.ZERO); out.add(a);
            Rational[][][] s=gzeroM(n); s[k][l]=gq(Rational.ZERO,Rational.ONE); s[l][k]=gq(Rational.ZERO,Rational.ONE); out.add(s); }
        return out;
    }
    /** Generators of u(T+)+u(T-)+u(O_u) on V=M tensor O_u, index m*4+o, m in (T+,T+,T-,T-), o in (1,w1,w2,w3). */
    private static List<Rational[][][]> s24PatiSalamGenerators() {
        List<Rational[][][]> out=new ArrayList<>();
        for(int block=0;block<2;block++) for(Rational[][][] x:s24UnitaryBasis(2)) { Rational[][][] g=gzeroM(16);
            for(int i=0;i<2;i++) for(int j=0;j<2;j++) for(int o=0;o<4;o++) g[(2*block+i)*4+o][(2*block+j)*4+o]=x[i][j]; out.add(g); }
        for(Rational[][][] y:s24UnitaryBasis(4)) { Rational[][][] g=gzeroM(16); for(int m=0;m<4;m++) for(int i=0;i<4;i++) for(int j=0;j<4;j++) g[m*4+i][m*4+j]=y[i][j]; out.add(g); }
        return out;
    }
    private static RationalVector s24RealFlat(Rational[][][] g) { int n=g.length; Rational[] f=new Rational[2*n*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { f[2*(i*n+j)]=g[i][j][0]; f[2*(i*n+j)+1]=g[i][j][1]; } return new RationalVector(f); }
    /** T736. Stabiliser of the rank-one symmetric bilinear form beta=phi phi^T (phi real, 16 entries) inside the
     * native compact algebra u(T+)+u(T-)+u(O_u) acting on V=M tensor O_u; condition X^T beta+beta X=0.
     * Output [abstract stabiliser dim,effective operator dim,complex commutant dim,phi annihilated (neutral),
     * dim(stabiliser image cap six block phases),dim(full image cap block phases),effective full dim,maximal orbit (eff=14)]. */
    public static RationalMatrix patiSalamMajoranaStabilizerCertificate(RationalVector phi) {
        if(phi.dimension()!=16) throw MathFailure.invalid("16 real coordinates of phi in V=M tensor O_u required");
        boolean nz=false; for(int i=0;i<16;i++) nz|=phi.get(i).signum()!=0; if(!nz) throw MathFailure.invalid("phi must be nonzero");
        List<Rational[][][]> gens=s24PatiSalamGenerators(); int n=16,k=gens.size();
        Rational[][] eq=new Rational[2*n*n][k];
        for(int t=0;t<k;t++) { Rational[][][] g=gens.get(t);
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational re=Rational.ZERO,im=Rational.ZERO;
                for(int m=0;m<n;m++) { Rational bmj=phi.get(m).multiply(phi.get(j)),bim=phi.get(i).multiply(phi.get(m));
                    re=re.add(g[m][i][0].multiply(bmj)).add(bim.multiply(g[m][j][0])); im=im.add(g[m][i][1].multiply(bmj)).add(bim.multiply(g[m][j][1])); }
                eq[2*(i*n+j)][t]=re; eq[2*(i*n+j)+1][t]=im; } }
        List<RationalVector> ns=new RationalMatrix(eq).nullspace(); List<Rational[][][]> stab=new ArrayList<>();
        for(RationalVector cvec:ns) { Rational[][][] x=gzeroM(n); for(int t=0;t<k;t++) if(cvec.get(t).signum()!=0) for(int i=0;i<n;i++) for(int j=0;j<n;j++) x[i][j]=gadd(x[i][j],gmul(gq(cvec.get(t),Rational.ZERO),gens.get(t)[i][j])); stab.add(x); }
        List<RationalVector> sv=new ArrayList<>(),fv=new ArrayList<>(),blocks=new ArrayList<>();
        for(Rational[][][] x:stab) sv.add(s24RealFlat(x)); for(Rational[][][] x:gens) fv.add(s24RealFlat(x));
        int[][] blockOf=new int[16][]; for(int m=0;m<4;m++) for(int o=0;o<4;o++) { int tb=m<2?0:(m==2?1:2); blockOf[m*4+o]=new int[]{tb*2+(o==0?0:1)}; }
        for(int b=0;b<6;b++) { Rational[][][] p=gzeroM(n); for(int i=0;i<n;i++) if(blockOf[i][0]==b) p[i][i]=gq(Rational.ZERO,Rational.ONE); blocks.add(s24RealFlat(p)); }
        int es=rankOf(sv,null),ef=rankOf(fv,null);
        List<RationalVector> sb=new ArrayList<>(sv); sb.addAll(blocks); List<RationalVector> fb=new ArrayList<>(fv); fb.addAll(blocks);
        int capS=es+6-rankOf(sb,null),capF=ef+6-rankOf(fb,null);
        boolean neutral=true; for(Rational[][][] x:stab) for(int i=0;i<n;i++) { Rational re=Rational.ZERO,im=Rational.ZERO; for(int j=0;j<n;j++) { re=re.add(x[i][j][0].multiply(phi.get(j))); im=im.add(x[i][j][1].multiply(phi.get(j))); } neutral&=re.signum()==0 && im.signum()==0; }
        Rational[][][] idc=gmatId(n); List<Rational[][]> ce=new ArrayList<>();
        for(Rational[][][] x:stab) ce.addAll(sandwich(Arrays.asList(x,idc),Arrays.asList(idc,x),new int[]{1,-1},n,n));
        int comm=cNullity(ce,n*n);
        return new RationalMatrix(new Rational[][]{{Rational.of(ns.size()),Rational.of(es),Rational.of(comm),flag(neutral),Rational.of(capS),Rational.of(capF),Rational.of(ef),flag(es==14)}});
    }
    private static RationalMatrix s24DixonRight(RationalDixonZ2 x) {
        Rational[][] rows=new Rational[128][128];
        for(int c=0;c<128;c++) { Rational[] b=new Rational[128]; Arrays.fill(b,Rational.ZERO); b[c]=Rational.ONE;
            RationalVector p=RationalDixonZ2.fromVector(new RationalVector(b)).multiply(x).toVector(); for(int r=0;r<128;r++) rows[r][c]=p.get(r); }
        return new RationalMatrix(rows);
    }
    private static Rational s24Trace(RationalMatrix m) { Rational t=Rational.ZERO; for(int i=0;i<m.rows();i++) t=t.add(m.get(i,i)); return t; }
    /** T745 (Two-Tier, actual RationalDixonZ2). Input [u,k]: u in 4..7 an alpha-odd octonion unit used through RIGHT
     * multiplication, k in 1..3 a quaternion unit. Rows:
     * [R_u^2=-1,complex dim of {R_u x=ix},even part,odd part,colour dim,colour commutes with R_u/i/R_U/kappa,
     *  Im tr_C(D^3) even,Im tr_C(D^3) odd];
     * [J=kappa R_U squares to 1,J antilinear,J preserves eigenspace,J swaps Z2 blocks,J commutes with L_H,R_H,colour,
     *  colour generators failing Leibniz on twisted product,dim colour commuting with alpha,0];
     * [Gamma=iR_k involution,Gamma commutes with L_H,L_H nonzero on Gamma=+1,L_H nonzero on Gamma=-1,
     *  Gamma=+1 complex dim in even eigenspace,Gamma=-1 dim,0,0].
     * Colour acts coefficientwise; it is a module action, NOT a derivation in general, and no boundary fold is used. */
    public static RationalMatrix dixonColourConjugateCompletionCertificate(int u,int k) {
        if(u<4 || u>7) throw MathFailure.invalid("u must be an alpha-odd octonion unit 4..7"); if(k<1 || k>3) throw MathFailure.invalid("k must be 1..3");
        int n=128; RationalMatrix id=RationalMatrix.identity(n);
        RationalMatrix ru=s24DixonRight(RationalDixonZ2.basis(0,u)),rU=s24DixonRight(RationalDixonZ2.U);
        RationalMatrix j0=RationalDixonZ2.scalar(new RationalComplex(Rational.ZERO,Rational.ONE)).leftMultiplicationMatrix();
        Rational[][] kap=new Rational[n][n],pe=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { kap[i][j]=i==j?(i%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO; pe[i][j]=i==j && i<64?Rational.ONE:Rational.ZERO; }
        RationalMatrix kappa=new RationalMatrix(kap),even=new RationalMatrix(pe),odd=id.subtract(even);
        RationalMatrix pp=id.subtract(j0.multiply(ru)).scale(Rational.of(1,2));
        List<RationalMatrix> su3=s24ColourDerivations(u),colour=new ArrayList<>();
        for(RationalMatrix d:su3) { Rational[][] m=new Rational[n][n]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
            for(int blk=0;blk<2;blk++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int o2=0;o2<8;o2++) if(d.get(o2,o).signum()!=0) for(int part=0;part<2;part++)
                m[2*(blk*32+q*8+o2)+part][2*(blk*32+q*8+o)+part]=d.get(o2,o);
            colour.add(new RationalMatrix(m)); }
        boolean colComm=true; for(RationalMatrix cgen:colour) for(RationalMatrix x:Arrays.asList(ru,j0,rU,kappa)) colComm&=cgen.multiply(x).equals(x.multiply(cgen));
        RationalMatrix dg=zero(n); for(int t=0;t<colour.size();t++) dg=dg.add(colour.get(t).scale(Rational.of(t+1)));
        RationalMatrix d3=dg.multiply(dg).multiply(dg);
        Rational imEven=s24Trace(j0.multiply(d3).multiply(pp).multiply(even)).negate().divide(Rational.of(2)),imOdd=s24Trace(j0.multiply(d3).multiply(pp).multiply(odd)).negate().divide(Rational.of(2));
        RationalMatrix jj=kappa.multiply(rU); List<RationalMatrix> lh=new ArrayList<>(),rh=new ArrayList<>();
        for(int q=1;q<4;q++) { lh.add(RationalDixonZ2.basis(q,0).leftMultiplicationMatrix()); rh.add(s24DixonRight(RationalDixonZ2.basis(q,0))); }
        boolean jComm=true; List<RationalMatrix> all=new ArrayList<>(lh); all.addAll(rh); all.addAll(colour); for(RationalMatrix x:all) jComm&=jj.multiply(x).equals(x.multiply(jj));
        Rational[][] al=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) al[i][j]=i==j?(i<4?Rational.ONE:Rational.of(-1)):Rational.ZERO; RationalMatrix alpha=new RationalMatrix(al);
        List<RationalVector> brackets=new ArrayList<>(); for(RationalMatrix d:su3) brackets.add(s24Flat(d.multiply(alpha).subtract(alpha.multiply(d))));
        int fail=0;
        for(RationalMatrix cg:colour) { boolean bad=false;
            for(int a=0;a<32 && !bad;a++) for(int b=0;b<32 && !bad;b++) { Rational[] xa=new Rational[n],xb=new Rational[n]; Arrays.fill(xa,Rational.ZERO); Arrays.fill(xb,Rational.ZERO); xa[2*(32+a)]=Rational.ONE; xb[2*b]=Rational.ONE;
                RationalVector va=new RationalVector(xa),vb=new RationalVector(xb); RationalDixonZ2 x=RationalDixonZ2.fromVector(va),y=RationalDixonZ2.fromVector(vb);
                RationalVector lhs=cg.multiply(x.multiply(y).toVector()),rhs=RationalDixonZ2.fromVector(cg.multiply(va)).multiply(y).add(x.multiply(RationalDixonZ2.fromVector(cg.multiply(vb)))).toVector();
                bad=!lhs.equals(rhs); }
            if(bad) fail++; }
        RationalMatrix rk=s24DixonRight(RationalDixonZ2.basis(k,0)),gam=j0.multiply(rk),gp=id.add(gam).scale(Rational.of(1,2)),gm=id.subtract(gam).scale(Rational.of(1,2)),ev=pp.multiply(even);
        boolean gComm=true,onP=false,onM=false; for(RationalMatrix x:lh) { gComm&=x.multiply(gam).equals(gam.multiply(x)); onP|=!x.multiply(gp).multiply(ev).equals(zero(n)); onM|=!x.multiply(gm).multiply(ev).equals(zero(n)); }
        return new RationalMatrix(new Rational[][]{
            {flag(ru.multiply(ru).equals(id.scale(Rational.of(-1)))),Rational.of(pp.rank()/2),Rational.of(pp.multiply(even).rank()/2),Rational.of(pp.multiply(odd).rank()/2),Rational.of(su3.size()),flag(colComm),imEven,imOdd},
            {flag(jj.multiply(jj).equals(id)),flag(jj.multiply(j0).equals(j0.multiply(jj).scale(Rational.of(-1)))),flag(jj.multiply(pp).equals(pp.multiply(jj))),flag(jj.multiply(even).equals(odd.multiply(jj))),flag(jComm),Rational.of(fail),Rational.of(su3.size()-rankOf(brackets,null)),Rational.ZERO},
            {flag(gam.multiply(gam).equals(id)),flag(gComm),flag(onP),flag(onM),Rational.of(gp.multiply(ev).rank()/2),Rational.of(gm.multiply(ev).rank()/2),Rational.ZERO,Rational.ZERO}});
    }
    // ===================== Session 25: T749-T757 (P1), T751/T759 (shared octonion unit), T752/T753 (CDT complex) =====================
    private static RationalMatrix s25Kron(RationalMatrix a,RationalMatrix b) {
        int n=a.rows(),m=b.rows(); Rational[][] k=new Rational[n*m][n*m];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int p=0;p<m;p++) for(int q=0;q<m;q++) k[i*m+p][j*m+q]=a.get(i,j).multiply(b.get(p,q));
        return new RationalMatrix(k);
    }
    /** Real dimension of span(xs) intersected with the solution set of the linear map x -> f(x), given as images. */
    private static List<RationalVector> s25Kernel(List<RationalVector> images) {
        int k=images.size(),d=images.get(0).dimension(); Rational[][] a=new Rational[d][k];
        for(int i=0;i<d;i++) for(int t=0;t<k;t++) a[i][t]=images.get(t).get(i);
        return new RationalMatrix(a).nullspace();
    }
    private static RationalMatrix s25Combine(List<RationalMatrix> xs,RationalVector c) { RationalMatrix s=zero(xs.get(0).rows()); for(int t=0;t<xs.size();t++) if(c.get(t).signum()!=0) s=s.add(xs.get(t).scale(c.get(t))); return s; }
    private static int s25DerivedDim(List<RationalMatrix> xs) { List<RationalVector> b=new ArrayList<>(); for(RationalMatrix x:xs) for(RationalMatrix y:xs) b.add(s24Flat(x.multiply(y).subtract(y.multiply(x)))); return rankOf(b,null); }
    private static RationalMatrix s25Exterior(RationalMatrix m) {
        Rational[][] e=new Rational[16][16];
        for(int i=0;i<16;i++) for(int j=0;j<16;j++) { int ki=Integer.bitCount(i),kj=Integer.bitCount(j); if(ki!=kj) { e[i][j]=Rational.ZERO; continue; } if(ki==0) { e[i][j]=Rational.ONE; continue; }
            int[] ri=new int[ki],cj=new int[kj]; for(int a=0,p=0;a<4;a++) if((i&(1<<a))!=0) ri[p++]=a; for(int a=0,p=0;a<4;a++) if((j&(1<<a))!=0) cj[p++]=a;
            Rational[][] s=new Rational[ki][ki]; for(int p=0;p<ki;p++) for(int q=0;q<ki;q++) s[p][q]=m.get(ri[p],cj[q]); e[i][j]=s24Det(new RationalMatrix(s)); }
        return new RationalMatrix(e);
    }
    /** T749 (P1; also used by T764/T768). Compact real form W from the CDT foliation. Input: kind (41/32), vertex v, t2 (Lorentzian t2<0).
     * n = the G-normal of the spatial slice through the simplex (G-orthogonal to all same-slice edge differences), oriented to the future;
     * B_G = the metric induced on Lambda*(E_v); P_n = B_G Lambda(R_n), R_n the G-reflection along n (Cartan involution of the foliation).
     * Lepton line model Lambda tensor span(1,u) with L_u=[[0,-1],[1,0]], sigma=diag(1,-1) (checked on the actual octonions, u=e7).
     * Rows: [q=-G(n,n), timelike, B_G n+, B_G n-, P n+, P n-, c and r B_G-self-adjoint, omega_R antisymmetric for the positive form];
     * [compact dim of Cl_R^0, compact dim of Cl_R^0 tensor span(1,L_u), its derived dim, j^2=-q, j L_u=-L_u j, j commutes with rotations,
     *  j commutes with L_u boosts, j commutes with omega_R tensor L_u];
     * [j-commuting compact dim, its derived dim, boosts square to positive scalars, Wick Gram equals Cartan Gram G_n, G_n n+,
     *  sigma anticommutes with L_u on span(1,u), sigma commutes with L_u on the complement W, sign det G].
     * The positive form is P_n if q>0 (Lorentzian) and B_G otherwise; j = r(n) tensor sigma. No Hermitian form is supplied externally.
     * SCOPE (Session 26, T778): the j rows are computed on the colour-singlet LINE model only. On Lambda (x) W the operator j is complex linear
     * and anticommutes with omega_R (x) L_u, i.e. it swaps T+ (x) W and T- (x) W; see cdtQuaternionicStructureFullCarrierAudit. */
    public static RationalMatrix cdtFoliationCompactRealFormCertificate(int kind,int v,Rational t2) {
        RationalMatrix g=cdtSimplexVertexGram(kind,v,t2); int[] slice=kind==41?new int[]{0,0,0,0,1}:new int[]{0,0,0,1,1};
        int[] o=new int[4]; for(int w=0,k=0;w<5;w++) if(w!=v) o[k++]=w;
        List<Rational[]> diffs=new ArrayList<>();
        for(int p=0;p<5;p++) for(int q=p+1;q<5;q++) if(slice[p]==slice[q]) { Rational[] x=new Rational[4]; Arrays.fill(x,Rational.ZERO);
            for(int a=0;a<4;a++) { if(o[a]==p) x[a]=x[a].add(Rational.ONE); if(o[a]==q) x[a]=x[a].subtract(Rational.ONE); } diffs.add(x); }
        RationalMatrix u=new RationalMatrix(diffs.toArray(new Rational[0][])); List<RationalVector> ns=u.multiply(g).nullspace();
        if(ns.size()!=1) throw MathFailure.undefined("slice normal is not unique");
        RationalVector n=ns.get(0); Rational tau=Rational.ZERO; for(int a=0;a<4;a++) tau=tau.add(n.get(a).multiply(Rational.of(slice[o[a]]-slice[v])));
        if(tau.signum()<0) n=n.scale(Rational.of(-1)); RationalVector gn=g.multiply(n); Rational q=Rational.ZERO; for(int a=0;a<4;a++) q=q.subtract(n.get(a).multiply(gn.get(a)));
        if(q.signum()==0) throw MathFailure.undefined("null slice normal");
        RationalMatrix[] eps=new RationalMatrix[4],c=new RationalMatrix[4],r=new RationalMatrix[4]; for(int a=0;a<4;a++) eps[a]=s24Creation(a);
        Rational[][] gd=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) gd[i][j]=i==j?(Integer.bitCount(i)%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        RationalMatrix deg=new RationalMatrix(gd),id=RationalMatrix.identity(16);
        for(int a=0;a<4;a++) { RationalMatrix iota=zero(16); for(int b=0;b<4;b++) if(g.get(a,b).signum()!=0) iota=iota.add(eps[b].transpose().scale(g.get(a,b)));
            c[a]=eps[a].add(iota); r[a]=eps[a].subtract(iota).multiply(deg); }
        RationalMatrix bg=s25Exterior(g);
        Rational[][] rn=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) rn[i][j]=(i==j?Rational.ONE:Rational.ZERO).add(Rational.of(2).multiply(n.get(i)).multiply(gn.get(j)).divide(q));
        RationalMatrix pn=bg.multiply(s25Exterior(new RationalMatrix(rn))); RationalMatrix pos=q.signum()>0?pn:bg;
        boolean selfAdj=true; for(int a=0;a<4;a++) { selfAdj&=c[a].transpose().multiply(bg).equals(bg.multiply(c[a])); selfAdj&=r[a].transpose().multiply(bg).equals(bg.multiply(r[a])); }
        RationalMatrix wr=s24Volume(r); boolean wAnti=wr.transpose().multiply(pos).add(pos.multiply(wr)).isZero();
        List<RationalMatrix> even=new ArrayList<>(); for(int s=0;s<16;s++) if(Integer.bitCount(s)%2==0) { RationalMatrix y=id; for(int a=0;a<4;a++) if((s&(1<<a))!=0) y=y.multiply(r[a]); even.add(y); }
        List<RationalVector> im=new ArrayList<>(); for(RationalMatrix x:even) im.add(s24Flat(x.transpose().multiply(pos).add(pos.multiply(x))));
        int compact0=s25Kernel(im).size();
        RationalMatrix lu=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(-1)},{Rational.ONE,Rational.ZERO}}),sg=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.of(-1)}}),i2=RationalMatrix.identity(2);
        List<RationalMatrix> big=new ArrayList<>(); for(RationalMatrix x:even) { big.add(s25Kron(x,i2)); big.add(s25Kron(x,lu)); }
        RationalMatrix pb=s25Kron(pos,i2),id32=RationalMatrix.identity(32); List<RationalVector> im2=new ArrayList<>();
        for(RationalMatrix x:big) im2.add(s24Flat(x.transpose().multiply(pb).add(pb.multiply(x))));
        List<RationalMatrix> comp=new ArrayList<>(); for(RationalVector cv:s25Kernel(im2)) comp.add(s25Combine(big,cv));
        RationalMatrix rnOp=zero(16); for(int a=0;a<4;a++) if(n.get(a).signum()!=0) rnOp=rnOp.add(r[a].scale(n.get(a)));
        RationalMatrix j=s25Kron(rnOp,sg),lbig=s25Kron(id,lu);
        boolean jRot=true,jBoost=true,boostPos=true;
        List<RationalMatrix> sp=new ArrayList<>(); for(Rational[] d:diffs) { RationalMatrix x=zero(16); for(int a=0;a<4;a++) if(d[a].signum()!=0) x=x.add(r[a].scale(d[a])); sp.add(x); }
        for(RationalMatrix x:sp) { for(RationalMatrix y:sp) { RationalMatrix rot=s25Kron(x.multiply(y),i2); jRot&=j.multiply(rot).equals(rot.multiply(j)); }
            RationalMatrix k=rnOp.multiply(x),kb=s25Kron(k,lu); jBoost&=j.multiply(kb).equals(kb.multiply(j));
            RationalMatrix k2=k.multiply(k); Rational s0=k2.get(0,0); boostPos&=k2.equals(id.scale(s0)) && s0.signum()>0; }
        RationalMatrix wl=s25Kron(wr,lu);
        List<RationalVector> im3=new ArrayList<>(); for(RationalMatrix x:comp) im3.add(s24Flat(j.multiply(x).subtract(x.multiply(j))));
        List<RationalMatrix> jc=new ArrayList<>(); if(!comp.isEmpty()) for(RationalVector cv:s25Kernel(im3)) jc.add(s25Combine(comp,cv));
        Rational[][] gnm=new Rational[4][4]; for(int a=0;a<4;a++) for(int b=0;b<4;b++) gnm[a][b]=g.get(a,b).add(Rational.of(2).multiply(gn.get(a)).multiply(gn.get(b)).divide(q));
        RationalMatrix gcart=new RationalMatrix(gnm),gwick=cdtSimplexVertexGram(kind,v,t2.negate());
        RationalMatrix l7=s24OctUnit(7).leftMultiplicationMatrix(); Rational[][] cj=new Rational[8][8]; for(int a=0;a<8;a++) for(int b=0;b<8;b++) cj[a][b]=a==b?(a==0?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        RationalMatrix conj=new RationalMatrix(cj); boolean lineAnti=true,wComm=true;
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { Rational ac=conj.multiply(l7).add(l7.multiply(conj)).get(a,b),cm=conj.multiply(l7).subtract(l7.multiply(conj)).get(a,b);
            boolean line=(a==0||a==7)&&(b==0||b==7),wp=(a!=0&&a!=7)&&(b!=0&&b!=7); if(line) lineAnti&=ac.signum()==0; if(wp) wComm&=cm.signum()==0; }
        boolean lineModel=l7.get(7,0).equals(Rational.ONE) && l7.get(0,7).equals(Rational.of(-1));
        return new RationalMatrix(new Rational[][]{
            {q,flag(q.signum()>0),Rational.of(s24Inertia(bg,true)),Rational.of(s24Inertia(bg,false)),Rational.of(s24Inertia(pn,true)),Rational.of(s24Inertia(pn,false)),flag(selfAdj),flag(wAnti)},
            {Rational.of(compact0),Rational.of(comp.size()),Rational.of(s25DerivedDim(comp)),flag(j.multiply(j).equals(id32.scale(q.negate()))),flag(j.multiply(lbig).equals(lbig.multiply(j).scale(Rational.of(-1)))),flag(jRot),flag(jBoost),flag(j.multiply(wl).equals(wl.multiply(j)))},
            {Rational.of(jc.size()),Rational.of(jc.isEmpty()?0:s25DerivedDim(jc)),flag(boostPos),flag(gcart.equals(gwick)),Rational.of(s24Inertia(gcart,true)),flag(lineAnti && lineModel),flag(wComm),Rational.of(s24Det(g).signum())}});
    }

    // ---- T750/T755/T756/T757: associative first-order subalgebra of a Majorana channel M on V (+) Vbar ----
    /** Real basis of the left (taste) algebra: complex=true gives M2(C)+M2(C) (W_U), false gives H+H (W_Q); each element acts as a tensor 1. */
    private static List<Rational[][][]> s25TasteBasis(boolean complex) {
        List<Rational[][][]> out=new ArrayList<>(); Rational z=Rational.ZERO,one=Rational.ONE,m=Rational.of(-1);
        for(int blk=0;blk<2;blk++) {
            List<Rational[][][]> small=new ArrayList<>();
            if(complex) { for(int i=0;i<2;i++) for(int k=0;k<2;k++) for(int ph=0;ph<2;ph++) { Rational[][][] e=gzeroM(2); e[i][k]=ph==0?gq(one,z):gq(z,one); small.add(e); } }
            else { small.add(gmatId(2)); Rational[][][] a=gzeroM(2); a[0][0]=gq(z,one); a[1][1]=gq(z,m); small.add(a);
                Rational[][][] b=gzeroM(2); b[0][1]=gq(one,z); b[1][0]=gq(m,z); small.add(b); Rational[][][] cc=gzeroM(2); cc[0][1]=gq(z,one); cc[1][0]=gq(z,one); small.add(cc); }
            for(Rational[][][] x:small) { Rational[][][] e=gzeroM(16); for(int i=0;i<2;i++) for(int k=0;k<2;k++) for(int o=0;o<4;o++) e[(2*blk+i)*4+o][(2*blk+k)*4+o]=x[i][k]; out.add(e); } }
        return out;
    }
    /** Real basis of B = C + M3(C) acting on the octonion factor O_u = C(1) + W, tensor 1 on taste. */
    private static List<Rational[][][]> s25ColourBasis() {
        List<Rational[][][]> out=new ArrayList<>(); Rational z=Rational.ZERO,one=Rational.ONE;
        for(int ph=0;ph<2;ph++) { Rational[][][] e=gzeroM(16); for(int mm=0;mm<4;mm++) e[mm*4][mm*4]=ph==0?gq(one,z):gq(z,one); out.add(e); }
        for(int i=1;i<4;i++) for(int k=1;k<4;k++) for(int ph=0;ph<2;ph++) { Rational[][][] e=gzeroM(16); for(int mm=0;mm<4;mm++) e[mm*4+i][mm*4+k]=ph==0?gq(one,z):gq(z,one); out.add(e); }
        return out;
    }
    private static Rational[][][] s25Real(RationalMatrix m) { int n=m.rows(); Rational[][][] a=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=gq(m.get(i,j),Rational.ZERO); return a; }
    private static Rational[][][] s25Sub(Rational[][][] a,Rational[][][] b) { return gaddM(a,gscaleM(b,gq(Rational.of(-1),Rational.ZERO))); }
    private static Rational[][][] s25Comb(List<Rational[][][]> xs,RationalVector c) { Rational[][][] s=gzeroM(xs.get(0).length); for(int t=0;t<xs.size();t++) if(c.get(t).signum()!=0) s=gaddM(s,gscaleM(xs.get(t),gq(c.get(t),Rational.ZERO))); return s; }
    private static Rational[][][] s25Conj(Rational[][][] a) { int n=a.length; Rational[][][] b=new Rational[n][n][]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) b[i][j]=gconj(a[i][j]); return b; }
    /** pairs (pi_V(x), pi_Vbar(x)) for the algebra A_taste (+) B acting by taste on V and colour on Vbar (the order-zero representation pi_C). */
    private static List<Rational[][][][]> s25Pairs(boolean complex) {
        List<Rational[][][][]> out=new ArrayList<>();
        for(Rational[][][] a:s25TasteBasis(complex)) out.add(new Rational[][][][]{a,gzeroM(16)});
        for(Rational[][][] b:s25ColourBasis()) out.add(new Rational[][][][]{gzeroM(16),b});
        return out;
    }
    /** Coefficient vectors of K_M={x : M pi_V(x) = pi_Vbar(x) M} (star=false) or of K_M cap K_M^* (star=true). */
    private static List<RationalVector> s25FirstOrder(List<Rational[][][][]> pairs,Rational[][][] m,boolean star) {
        List<RationalVector> im=new ArrayList<>();
        for(Rational[][][][] x:pairs) { Rational[][][] e=s25Sub(gmatMul(m,x[0]),gmatMul(x[1],m)); RationalVector f=s24RealFlat(e);
            if(star) { RationalVector f2=s24RealFlat(s25Sub(gmatMul(m,gmatAdj(x[0])),gmatMul(gmatAdj(x[1]),m))); Rational[] both=new Rational[f.dimension()*2];
                for(int i=0;i<f.dimension();i++) { both[i]=f.get(i); both[f.dimension()+i]=f2.get(i); } f=new RationalVector(both); }
            im.add(f); }
        return s25Kernel(im);
    }
    private static List<Rational[][][]> s25Sp1Generators() {
        List<Rational[][][]> out=new ArrayList<>(); List<Rational[][][]> h=s25TasteBasis(false);
        for(int t=0;t<h.size();t++) if(t%4!=0) out.add(h.get(t));
        for(Rational[][][] y:s24UnitaryBasis(4)) { Rational[][][] g=gzeroM(16); for(int mm=0;mm<4;mm++) for(int i=0;i<4;i++) for(int j=0;j<4;j++) g[mm*4+i][mm*4+j]=y[i][j]; out.add(g); }
        return out;
    }
    private static int s25LieStabiliserEffective(List<Rational[][][]> gens,Rational[][][] m) {
        List<RationalVector> im=new ArrayList<>(); for(Rational[][][] x:gens) { Rational[][][] xt=new Rational[16][16][]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) xt[i][j]=x[j][i];
            im.add(s24RealFlat(gaddM(gmatMul(xt,m),gmatMul(m,x)))); }
        List<RationalVector> sv=new ArrayList<>(); for(RationalVector c:s25Kernel(im)) sv.add(s24RealFlat(s25Comb(gens,c)));
        return sv.isEmpty()?0:rankOf(sv,null);
    }
    /** T750 (P1). Input: real symmetric 16x16 Majorana channel M on V = T tensor O_u (index m*4+o; m in T+,T+,T-,T-; o in 1,w1,w2,w3).
     * KO-6 (J gamma = -gamma J) requires M block-diagonal in chirality; KO-0 would require M to pair T+ with T-.
     * K_M = {x in A (+) B : M pi_V(x) = pi_Vbar(x) M} is the associative first-order (Chamseddine-Connes type) subalgebra; real dimensions are
     * reported for A = M2(C)+M2(C) (W_U) and A = H+H (W_Q), with and without star-closure.
     * Rows: [rank M, KO-6 compatible, KO-0 compatible, dim K_U, dim K*_U, dim K_Q, dim K*_Q, K_U attains 32];
     * [Lie stabiliser (effective) in u(2)+u(2)+u(4), in sp(1)+sp(1)+u(4), M supported on colour singlets, M chirality pure, 0,0,0,0]. */
    public static RationalMatrix majoranaFirstOrderSubalgebraCertificate(RationalMatrix mm) {
        if(mm.rows()!=16 || mm.columns()!=16) throw MathFailure.invalid("16x16 Majorana channel required");
        if(!mm.transpose().equals(mm)) throw MathFailure.invalid("Majorana channel must be symmetric"); if(mm.isZero()) throw MathFailure.invalid("Majorana channel must be nonzero");
        Rational[][][] m=s25Real(mm); boolean ko6=true,ko0=true,singlet=true; boolean plus=false,minus=false;
        for(int i=0;i<16;i++) for(int j=0;j<16;j++) if(mm.get(i,j).signum()!=0) { boolean ci=i<8,cj=j<8; if(ci!=cj) ko6=false; else ko0=false; if(i%4!=0 || j%4!=0) singlet=false; if(ci) plus=true; else minus=true; }
        int ku=s25FirstOrder(s25Pairs(true),m,false).size(),kus=s25FirstOrder(s25Pairs(true),m,true).size(),kq=s25FirstOrder(s25Pairs(false),m,false).size(),kqs=s25FirstOrder(s25Pairs(false),m,true).size();
        return new RationalMatrix(new Rational[][]{
            {Rational.of(mm.rank()),flag(ko6),flag(ko0),Rational.of(ku),Rational.of(kus),Rational.of(kq),Rational.of(kqs),flag(ku==32)},
            {Rational.of(s25LieStabiliserEffective(s24PatiSalamGenerators(),m)),Rational.of(s25LieStabiliserEffective(s25Sp1Generators(),m)),flag(singlet),flag(plus!=minus),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** T755 (P1). Classification of unital faithful direct-sum representations of A (+) B (A = M2+M2 for mode 0, H+H for mode 1) on
     * H = V (+) Vbar built from the native operators (taste blocks on T+-, colour on O_u), each simple summand placed on V, Vbar, both or neither,
     * and of their order-zero condition [pi(x), J pi(y) J^-1] = 0 with J(v,w)=(conj w, conj v).
     * Row: [placements tested, homomorphic (orthogonal supports), unital on both blocks, unital+faithful+homomorphic, order-zero survivors,
     *  survivors form one J-mirror pair, tensor (diagonal) native action violates order zero, 0]. */
    public static RationalMatrix connesOrderZeroRepresentationClassification(int mode) {
        if(mode!=0 && mode!=1) throw MathFailure.invalid("mode 0 (M2+M2) or 1 (H+H)");
        List<Rational[][][]> taste=s25TasteBasis(mode==0),col=s25ColourBasis(); int per=mode==0?8:4;
        List<List<Rational[][][]>> summ=Arrays.asList(taste.subList(0,per),taste.subList(per,2*per),col.subList(0,2),col.subList(2,20));
        Rational[][][] e0=gzeroM(16),e1=gzeroM(16),e2=gzeroM(16),e3=gzeroM(16); for(int i=0;i<16;i++) { int mm=i/4,o=i%4; Rational[] one=gq(Rational.ONE,Rational.ZERO);
            if(mm<2) e0[i][i]=one; else e1[i][i]=one; if(o==0) e2[i][i]=one; else e3[i][i]=one; }
        Rational[][][][] units={e0,e1,e2,e3}; Rational[][][] id=gmatId(16);
        int tested=0,hom=0,unital=0,admissible=0,oz=0; List<int[]> surv=new ArrayList<>();
        for(int code=0;code<256;code++) { int[] pl=new int[4]; for(int s=0;s<4;s++) pl[s]=(code>>(2*s))&3; tested++;
            boolean h=true,un=true; for(int blk=1;blk<=2;blk++) { Rational[][][] tot=gzeroM(16);
                for(int s=0;s<4;s++) if((pl[s]&blk)!=0) { tot=gaddM(tot,units[s]); for(int t=s+1;t<4;t++) if((pl[t]&blk)!=0 && !s25IsZero(gmatMul(units[s],units[t]))) h=false; }
                if(!s25Equal(tot,id)) un=false; }
            boolean faithful=true; for(int s=0;s<4;s++) faithful&=pl[s]!=0;
            if(h) hom++; if(un) unital++; if(!(h && un && faithful)) continue; admissible++;
            List<Rational[][][][]> el=new ArrayList<>(); for(int s=0;s<4;s++) for(Rational[][][] x:summ.get(s)) el.add(new Rational[][][][]{(pl[s]&1)!=0?x:gzeroM(16),(pl[s]&2)!=0?x:gzeroM(16)});
            boolean ok=true; for(Rational[][][][] x:el) for(Rational[][][][] y:el) { if(!ok) break; ok&=s25IsZero(s25Sub(gmatMul(x[0],s25Conj(y[1])),gmatMul(s25Conj(y[1]),x[0]))) && s25IsZero(s25Sub(gmatMul(x[1],s25Conj(y[0])),gmatMul(s25Conj(y[0]),x[1]))); }
            if(ok) { oz++; surv.add(pl); } }
        boolean mirror=surv.size()==2; if(mirror) for(int s=0;s<4;s++) mirror&=surv.get(0)[s]+surv.get(1)[s]==3;
        boolean diagFails=false; for(Rational[][][] x:taste) for(Rational[][][] y:taste) diagFails|=!s25IsZero(s25Sub(gmatMul(x,y),gmatMul(y,x)));
        return new RationalMatrix(new Rational[][]{{Rational.of(tested),Rational.of(hom),Rational.of(unital),Rational.of(admissible),Rational.of(oz),flag(mirror),flag(diagFails),Rational.ZERO}});
    }
    private static boolean s25IsZero(Rational[][][] a) { for(Rational[][] r:a) for(Rational[] x:r) if(x[0].signum()!=0 || x[1].signum()!=0) return false; return true; }
    private static boolean s25Equal(Rational[][][] a,Rational[][][] b) { return s25IsZero(s25Sub(a,b)); }
    /** T756/T757 (P1). Abelian charges, anomaly and unimodularity on the star-closed first-order algebra K*_M of the Segre channel M=(t- tensor 1)^2.
     * mode 0: W_U (A=M2+M2), mode 1: W_Q (A=H+H). Gauge action on V: X -> pi_V(X) + conj(pi_Vbar(X)). Sectors (Q,L,u,d,nu,e) =
     * (T+ W, T+ 1, t- W, t-perp W, t- 1, t-perp 1). Linear anomalies su3^2: 2Q-u-d, su2^2: 3Q+L, grav: 6Q+2L-3u-3d-nu-e.
     * Unimodularity: Im tr_H pi(X) = 0. Rows: [mode, dim K*, dim u(K*), centre dim, effective charge rank, dim charges after linear anomalies,
     *  dim charges after unimodularity, dim after both]; [primitive integer ray (Q,L,u,d,nu,e) when unique (else 0), cubic anomaly vanishes, charges constant on sectors];
     * [Higgs fluctuation real dim, generic Yukawa; same for Yukawa commuting with the T- Cartan; unimodularity equals anomaly subspace; nu neutral on every centre element; 0,0,0,0]. */
    public static RationalMatrix nativeHyperchargeUnimodularityCertificate(int mode) {
        if(mode!=0 && mode!=1) throw MathFailure.invalid("mode 0 (W_U) or 1 (W_Q)");
        Rational[][][] m=gzeroM(16); m[8][8]=gq(Rational.ONE,Rational.ZERO);
        List<Rational[][][][]> pairs=s25Pairs(mode==0); List<RationalVector> ks=s25FirstOrder(pairs,m,true);
        List<Rational[][][][]> kx=new ArrayList<>(); for(RationalVector c:ks) { List<Rational[][][]> a=new ArrayList<>(),b=new ArrayList<>(); for(Rational[][][][] p:pairs) { a.add(p[0]); b.add(p[1]); } kx.add(new Rational[][][][]{s25Comb(a,c),s25Comb(b,c)}); }
        List<RationalVector> im=new ArrayList<>(); for(Rational[][][][] x:kx) im.add(s25Cat(s24RealFlat(gaddM(x[0],gmatAdj(x[0]))),s24RealFlat(gaddM(x[1],gmatAdj(x[1])))));
        List<Rational[][][][]> u=new ArrayList<>(); for(RationalVector c:s25Kernel(im)) u.add(s25PairComb(kx,c));
        List<RationalVector> ci=new ArrayList<>(); for(Rational[][][][] z:u) { List<RationalVector> parts=new ArrayList<>(); for(Rational[][][][] y:u) { parts.add(s24RealFlat(s25Sub(gmatMul(z[0],y[0]),gmatMul(y[0],z[0])))); parts.add(s24RealFlat(s25Sub(gmatMul(z[1],y[1]),gmatMul(y[1],z[1])))); }
            ci.add(s25Cat(parts.toArray(new RationalVector[0]))); }
        List<Rational[][][][]> centre=new ArrayList<>(); for(RationalVector c:s25Kernel(ci)) centre.add(s25PairComb(u,c));
        int[][] rep={{0,1},{0,0},{2,1},{3,1},{2,0},{3,0}}; int nc=centre.size(); Rational[][] y=new Rational[nc][6]; Rational[] tr=new Rational[nc]; boolean constant=true,nuNeutral=true;
        for(int t=0;t<nc;t++) { Rational[][][] g=gaddM(centre.get(t)[0],s25Conj(centre.get(t)[1]));
            for(int i=0;i<16;i++) for(int j=0;j<16;j++) if(i!=j && (g[i][j][0].signum()!=0 || g[i][j][1].signum()!=0)) constant=false;
            for(int s=0;s<6;s++) { y[t][s]=g[rep[s][0]*4+rep[s][1]][rep[s][0]*4+rep[s][1]][1];
                for(int mm=0;mm<4;mm++) for(int o=0;o<4;o++) { int sec=s25Sector(mm,o); if(sec==s && !g[mm*4+o][mm*4+o][1].equals(y[t][s])) constant=false; } }
            nuNeutral&=y[t][4].signum()==0;
            tr[t]=gadd(gtrace(centre.get(t)[0]),gtrace(centre.get(t)[1]))[1]; }
        int[][] lin={{2,0,-1,-1,0,0},{3,1,0,0,0,0},{6,2,-3,-3,-1,-1}};
        List<RationalVector> yv=new ArrayList<>(); for(int t=0;t<nc;t++) yv.add(new RationalVector(y[t])); int rank=nc==0?0:rankOf(yv,null);
        Rational[][] anom=new Rational[3][nc],uni=new Rational[1][nc],both=new Rational[4][nc];
        for(int t=0;t<nc;t++) { for(int e=0;e<3;e++) { Rational s=Rational.ZERO; for(int k=0;k<6;k++) s=s.add(y[t][k].multiply(Rational.of(lin[e][k]))); anom[e][t]=s; both[e][t]=s; } uni[0][t]=tr[t]; both[3][t]=tr[t]; }
        int dA=s25ImageDim(anom,y,nc),dU=s25ImageDim(uni,y,nc),dB=s25ImageDim(both,y,nc);
        Rational[] ray=new Rational[6]; Arrays.fill(ray,Rational.ZERO); boolean cubic=false;
        List<RationalVector> sol=new RationalMatrix(anom).nullspace(); List<RationalVector> imgs=new ArrayList<>();
        for(RationalVector c:sol) { Rational[] v=new Rational[6]; Arrays.fill(v,Rational.ZERO); for(int t=0;t<nc;t++) for(int k=0;k<6;k++) v[k]=v[k].add(c.get(t).multiply(y[t][k])); boolean nz=false; for(Rational x:v) nz|=x.signum()!=0; if(nz) imgs.add(new RationalVector(v)); }
        if(dA==1) { RationalVector v=imgs.get(0); ray=s25Primitive(v); int[] mult={6,2,-3,-3,-1,-1}; Rational cu=Rational.ZERO; for(int k=0;k<6;k++) cu=cu.add(Rational.of(mult[k]).multiply(ray[k]).multiply(ray[k]).multiply(ray[k])); cubic=cu.signum()==0; }
        List<Rational[][][]> left=new ArrayList<>(); left.add(gmatId(16)); for(Rational[][][][] x:kx) left.add(x[0]);
        int hg=s25HiggsDim(left,new int[][]{{1,2},{3,5}},new int[][]{{2,-1},{1,4}}),hd=s25HiggsDim(left,new int[][]{{1,0},{0,2}},new int[][]{{3,0},{0,5}});
        Rational[] row1=new Rational[8]; for(int k=0;k<6;k++) row1[k]=ray[k]; row1[6]=flag(cubic); row1[7]=flag(constant);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(mode),Rational.of(ks.size()),Rational.of(u.size()),Rational.of(nc),Rational.of(rank),Rational.of(dA),Rational.of(dU),Rational.of(dB)},
            row1,
            {Rational.of(hg),Rational.of(hd),flag(dU==dA && dB==dA),flag(nuNeutral),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    private static int s25Sector(int mm,int o) { if(mm<2) return o==0?1:0; if(mm==2) return o==0?4:2; return o==0?5:3; }
    private static RationalVector s25Cat(RationalVector... vs) { int n=0; for(RationalVector v:vs) n+=v.dimension(); Rational[] a=new Rational[n]; int p=0; for(RationalVector v:vs) for(int i=0;i<v.dimension();i++) a[p++]=v.get(i); return new RationalVector(a); }
    private static Rational[][][][] s25PairComb(List<Rational[][][][]> xs,RationalVector c) { List<Rational[][][]> a=new ArrayList<>(),b=new ArrayList<>(); for(Rational[][][][] x:xs) { a.add(x[0]); b.add(x[1]); } return new Rational[][][][]{s25Comb(a,c),s25Comb(b,c)}; }
    private static int s25ImageDim(Rational[][] cons,Rational[][] y,int nc) {
        if(nc==0) return 0; List<RationalVector> img=new ArrayList<>();
        for(RationalVector c:new RationalMatrix(cons).nullspace()) { Rational[] v=new Rational[6]; Arrays.fill(v,Rational.ZERO); for(int t=0;t<nc;t++) for(int k=0;k<6;k++) v[k]=v[k].add(c.get(t).multiply(y[t][k])); img.add(new RationalVector(v)); }
        return img.isEmpty()?0:rankOf(img,null);
    }
    private static Rational[] s25Primitive(RationalVector v) {
        java.math.BigInteger l=java.math.BigInteger.ONE; for(int k=0;k<v.dimension();k++) { java.math.BigInteger d=v.get(k).denominator(); l=l.divide(l.gcd(d)).multiply(d); }
        java.math.BigInteger[] z=new java.math.BigInteger[v.dimension()]; java.math.BigInteger gg=java.math.BigInteger.ZERO;
        for(int k=0;k<z.length;k++) { z[k]=v.get(k).multiply(Rational.of(l)).numerator(); gg=gg.gcd(z[k]); }
        int sign=z[0].signum()<0?-1:1; Rational[] out=new Rational[z.length]; for(int k=0;k<z.length;k++) out[k]=Rational.of(z[k].divide(gg).multiply(java.math.BigInteger.valueOf(sign)));
        return out;
    }
    /** Real dimension of span{P_- a [D_Y, b] P_+ : a,b in left} with D_Y = Upsilon_l (x) P_1 + Upsilon_q (x) P_W from T+ to T-. */
    private static int s25HiggsDim(List<Rational[][][]> left,int[][] yl,int[][] yq) {
        Rational[][][] d=gzeroM(16);
        for(int i=0;i<2;i++) for(int k=0;k<2;k++) for(int o=0;o<4;o++) { int val=o==0?yl[i][k]:yq[i][k]; if(val==0) continue; d[(2+i)*4+o][k*4+o]=gq(Rational.of(val),Rational.ZERO); }
        d=gaddM(d,gmatAdj(d)); List<RationalVector> fl=new ArrayList<>();
        for(Rational[][][] a:left) for(Rational[][][] b:left) { Rational[][][] x=gmatMul(a,s25Sub(gmatMul(d,b),gmatMul(b,d))); Rational[][][] blk=gzeroM(16);
            for(int i=8;i<16;i++) for(int j=0;j<8;j++) blk[i][j]=x[i][j]; fl.add(s24RealFlat(blk)); }
        return rankOf(fl,null);
    }

    /** T751 (shared by P1 and P4). Orbit data of an imaginary unit u of O (8 rational coordinates, Re u = 0, |u|^2 = 1) under G2 = Aut(O) and
     * under SO(4) = the alpha-commuting part of G2 (alpha = Two-Tier grading, fixing 1,e1,e2,e3). Rows:
     * [unit admissible, G2-fixed imaginary vectors, dim su3_u, envelope of {L_u, su3_u}, real commutant, G2 orbit tangent dim, alpha parity (+1/-1/0), dim so(4)_alpha];
     * [so(4)_alpha-fixed imaginary vectors, so(4)_alpha orbit tangent dim, dim su3_u cap so(4)_alpha, L_u^2=-1, Dixon U u = alpha(u) U, Dixon U u = -u U, 0, 0].
     * No unit is G2-invariant, so no G2-equivariant selector of u exists; alpha reduces the choice to the S^2 (even) or S^3 (odd) family. */
    public static RationalMatrix octonionUnitSelectorOrbitCertificate(RationalVector u) {
        if(u.dimension()!=8) throw MathFailure.invalid("8 octonion coordinates required");
        Rational nrm=Rational.ZERO; for(int k=1;k<8;k++) nrm=nrm.add(u.get(k).multiply(u.get(k)));
        boolean adm=u.get(0).signum()==0 && nrm.equals(Rational.ONE); if(!adm) throw MathFailure.invalid("u must be a unit imaginary octonion");
        List<RationalMatrix> g2=octonionDerivations();
        Rational[][] al=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) al[i][j]=i==j?(i<4?Rational.ONE:Rational.of(-1)):Rational.ZERO; RationalMatrix alpha=new RationalMatrix(al);
        List<RationalVector> imA=new ArrayList<>(); for(RationalMatrix d:g2) imA.add(s24Flat(d.multiply(alpha).subtract(alpha.multiply(d))));
        List<RationalMatrix> so4=new ArrayList<>(); for(RationalVector c:s25Kernel(imA)) so4.add(s25Combine(g2,c));
        List<RationalVector> imU=new ArrayList<>(); for(RationalMatrix d:g2) imU.add(d.multiply(u));
        List<RationalMatrix> su3=new ArrayList<>(); for(RationalVector c:s25Kernel(imU)) su3.add(s25Combine(g2,c));
        RationalMatrix lu=new RationalOctonion(s25Arr(u)).leftMultiplicationMatrix(); List<RationalMatrix> gens=new ArrayList<>(su3); gens.add(lu);
        List<RationalVector> imS=new ArrayList<>(); for(RationalMatrix d:su3) imS.add(s24Flat(d.multiply(alpha).subtract(alpha.multiply(d))));
        int cap=su3.isEmpty()?0:s25Kernel(imS).size();
        List<RationalVector> tg=new ArrayList<>(),ts=new ArrayList<>(); for(RationalMatrix d:g2) tg.add(d.multiply(u)); for(RationalMatrix d:so4) ts.add(d.multiply(u));
        RationalVector au=alpha.multiply(u); int parity=au.equals(u)?1:(au.equals(u.scale(Rational.of(-1)))?-1:0);
        RationalDixonZ2 ud=RationalDixonZ2.fromOctonion(new RationalOctonion(s25Arr(u))),aud=RationalDixonZ2.fromOctonion(new RationalOctonion(s25Arr(au)));
        RationalDixonZ2 lhs=RationalDixonZ2.U.multiply(ud);
        return new RationalMatrix(new Rational[][]{
            {flag(adm),Rational.of(s25FixedImaginary(g2)),Rational.of(su3.size()),Rational.of(s24EnvelopeDimension(gens,8)),Rational.of(s24RealCommutant(gens,8,false)),Rational.of(rankOf(tg,null)),Rational.of(parity),Rational.of(so4.size())},
            {Rational.of(s25FixedImaginary(so4)),Rational.of(rankOf(ts,null)),Rational.of(cap),flag(lu.multiply(lu).equals(RationalMatrix.identity(8).scale(Rational.of(-1)))),flag(lhs.equals(aud.multiply(RationalDixonZ2.U))),flag(lhs.equals(ud.multiply(RationalDixonZ2.U).negate())),Rational.ZERO,Rational.ZERO}});
    }
    private static Rational[] s25Arr(RationalVector v) { Rational[] a=new Rational[v.dimension()]; for(int i=0;i<a.length;i++) a[i]=v.get(i); return a; }
    private static int s25FixedImaginary(List<RationalMatrix> ops) {
        List<Rational[]> rows=new ArrayList<>(); for(RationalMatrix d:ops) for(int i=0;i<8;i++) { Rational[] r=new Rational[8]; for(int j=0;j<8;j++) r[j]=d.get(i,j); rows.add(r); }
        Rational[] re=new Rational[8]; Arrays.fill(re,Rational.ZERO); re[0]=Rational.ONE; rows.add(re);
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
    }

    /** T752/T753 (shared CDT geometry). Layered CDT triangulation of S^3 x S^1 with k >= 3 time slices, each slice the boundary of the 4-simplex
     * (vertex (i,t) -> 5t+i); each spatial tetrahedron times each time step is triangulated by the staircase (j+1 vertices at t, 4-j at t+1), which
     * yields exactly the CDT simplex types (4,1),(3,2),(2,3),(1,4). Rows: [k, f0, f1, f2, f3, f4, Euler characteristic, Kaehler-Dirac index dim C^even - dim C^odd];
     * [rational Betti b0..b4 (ranks of the integral boundary matrices over Q), F2 Betti equal rational Betti (no 2-torsion), #(4,1)+(1,4), #(3,2)+(2,3)]. Every simplex spans at most two adjacent slices.
     * The KD zero modes (harmonic forms for any positive inner product) have multiplicities b_p; none of them is 3. */
    public static RationalMatrix cdtLayeredSphereCircleEulerIndex(int k) {
        if(k<3 || k>8) throw MathFailure.invalid("k must be 3..8");
        List<mathematics.foundations.FiniteSet<Integer>> facets=new ArrayList<>(); int t41=0,t32=0;
        for(int omit=0;omit<5;omit++) { int[] sp=new int[4]; for(int i=0,p=0;i<5;i++) if(i!=omit) sp[p++]=i;
            for(int t=0;t<k;t++) for(int j=0;j<4;j++) { List<Integer> verts=new ArrayList<>(); for(int a=0;a<=j;a++) verts.add(5*t+sp[a]); for(int a=j;a<4;a++) verts.add(5*((t+1)%k)+sp[a]);
                facets.add(new mathematics.foundations.FiniteSet<>(verts)); if(j==0 || j==3) t41++; else t32++; } }
        FiniteSimplicialComplex cx=new FiniteSimplicialComplex(facets);
        Rational[] f=new Rational[5]; long kd=0; for(int d=0;d<5;d++) { int s=cx.simplices(d).size(); f[d]=Rational.of(s); kd+=d%2==0?s:-s; }
        int[] rk=new int[6]; for(int d=1;d<5;d++) { IntegerMatrix bm=cx.integralBoundaryMatrix(java.math.BigInteger.valueOf(d)); Rational[][] a=new Rational[bm.rows()][bm.columns()];
            for(int i=0;i<bm.rows();i++) for(int j=0;j<bm.columns();j++) a[i][j]=Rational.of(bm.get(i,j)); rk[d]=new RationalMatrix(a).rank(); }
        Rational[] b=new Rational[5]; boolean tf=true;
        for(int d=0;d<5;d++) { int bq=cx.simplices(d).size()-rk[d]-rk[d+1]; b[d]=Rational.of(bq); tf&=cx.bettiNumber(d)==bq; }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(k),f[0],f[1],f[2],f[3],f[4],Rational.of(cx.eulerCharacteristic()),Rational.of(kd)},
            {b[0],b[1],b[2],b[3],b[4],flag(tf),Rational.of(t41),Rational.of(t32)}});
    }
    // ===================== Session 26: T778 (full-carrier j audit), T779 (Goursat bound of K_M), T783 (Yukawa fluctuation rank) =====================
    /** T778 (P1). Full-carrier audit of the Session 25 operator j = r(n) (x) sigma on the ACTUAL real carrier Lambda (x) O (16 x 8 = 128 real
     * dimensions, u = e7, sigma = octonion conjugation, L_u = actual left multiplication; colour singlet line span(e0,e7), W = span(e1..e6)).
     * The T733/T734 taste grading on V = T (x)_C O_u is Gamma = omega_R (x) L_u (gamma_T = omega_R/s with s^2 = det G < 0 and i realised by L_u).
     * Rows: [q, j^2=-q on Lambda(x)O, {j, omega_R (x) 1}=0, [j,Gamma]=0 on Lambda(x)line, {j,Gamma}=0 on Lambda(x)W, [j,Gamma]=0 on the full carrier,
     *  j anticommutes with 1(x)L_u on the line (antilinear), j commutes with 1(x)L_u on W (complex linear)];
     * [dim P_n-compact part of Cl_R^0 (x) span(1,L_u) on the full carrier, j-commuting compact dim restricted to the line block, its derived dim,
     *  same on the W block, its derived dim, j-commuting compact dim on the FULL carrier, its derived dim, full commutant = rotations about n (x) 1 (vectorial)];
     * [dim su3_u, real dim of L_u-antilinear su3_u-equivariant maps on O, all of them vanish on W, line commutant is sp(1)+sp(1) (6/6), 0,0,0,0].
     * Conclusion encoded: j preserves T(+-)(x)1 but swaps T+(x)W with T-(x)W; it is not a quaternionic structure on V and the j-commuting compact
     * taste algebra on V is only the vectorial su(2)_n. No colour-equivariant antilinear structure is nonzero on T(x)W. */
    public static RationalMatrix cdtQuaternionicStructureFullCarrierAudit(int kind,int v,Rational t2) {
        RationalMatrix g=cdtSimplexVertexGram(kind,v,t2); int[] slice=kind==41?new int[]{0,0,0,0,1}:new int[]{0,0,0,1,1};
        int[] o=new int[4]; for(int w=0,k=0;w<5;w++) if(w!=v) o[k++]=w;
        List<Rational[]> diffs=new ArrayList<>();
        for(int p=0;p<5;p++) for(int q=p+1;q<5;q++) if(slice[p]==slice[q]) { Rational[] x=new Rational[4]; Arrays.fill(x,Rational.ZERO);
            for(int a=0;a<4;a++) { if(o[a]==p) x[a]=x[a].add(Rational.ONE); if(o[a]==q) x[a]=x[a].subtract(Rational.ONE); } diffs.add(x); }
        List<RationalVector> ns=new RationalMatrix(diffs.toArray(new Rational[0][])).multiply(g).nullspace();
        if(ns.size()!=1) throw MathFailure.undefined("slice normal is not unique");
        RationalVector n=ns.get(0); Rational tau=Rational.ZERO; for(int a=0;a<4;a++) tau=tau.add(n.get(a).multiply(Rational.of(slice[o[a]]-slice[v])));
        if(tau.signum()<0) n=n.scale(Rational.of(-1)); RationalVector gn=g.multiply(n); Rational q=Rational.ZERO; for(int a=0;a<4;a++) q=q.subtract(n.get(a).multiply(gn.get(a)));
        if(q.signum()<=0) throw MathFailure.undefined("Lorentzian (timelike slice normal) data required");
        RationalMatrix[] eps=new RationalMatrix[4],r=new RationalMatrix[4]; for(int a=0;a<4;a++) eps[a]=s24Creation(a);
        Rational[][] gd=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) gd[i][j]=i==j?(Integer.bitCount(i)%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        RationalMatrix deg=new RationalMatrix(gd),id=RationalMatrix.identity(16);
        for(int a=0;a<4;a++) { RationalMatrix iota=zero(16); for(int b=0;b<4;b++) if(g.get(a,b).signum()!=0) iota=iota.add(eps[b].transpose().scale(g.get(a,b))); r[a]=eps[a].subtract(iota).multiply(deg); }
        Rational[][] rn=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) rn[i][j]=(i==j?Rational.ONE:Rational.ZERO).add(Rational.of(2).multiply(n.get(i)).multiply(gn.get(j)).divide(q));
        RationalMatrix pn=s25Exterior(g).multiply(s25Exterior(new RationalMatrix(rn)));
        RationalMatrix wr=s24Volume(r),lu=s24OctUnit(7).leftMultiplicationMatrix(),i8=RationalMatrix.identity(8);
        Rational[][] cj=new Rational[8][8]; for(int a=0;a<8;a++) for(int b=0;b<8;b++) cj[a][b]=a==b?(a==0?Rational.ONE:Rational.of(-1)):Rational.ZERO; RationalMatrix sigma=new RationalMatrix(cj);
        RationalMatrix rnOp=zero(16); for(int a=0;a<4;a++) if(n.get(a).signum()!=0) rnOp=rnOp.add(r[a].scale(n.get(a)));
        RationalMatrix j=s25Kron(rnOp,sigma),gam=s25Kron(wr,lu),l1=s25Kron(id,lu),w1=s25Kron(wr,i8);
        int[] line={0,7},wb={1,2,3,4,5,6};
        boolean jsq=j.multiply(j).equals(RationalMatrix.identity(128).scale(q.negate()));
        boolean antiW1=j.multiply(w1).add(w1.multiply(j)).isZero();
        RationalMatrix cg=j.multiply(gam).subtract(gam.multiply(j)),ag=j.multiply(gam).add(gam.multiply(j));
        RationalMatrix cl=j.multiply(l1).subtract(l1.multiply(j)),al=j.multiply(l1).add(l1.multiply(j));
        List<RationalMatrix> even=new ArrayList<>(); for(int s=0;s<16;s++) if(Integer.bitCount(s)%2==0) { RationalMatrix y=id; for(int a=0;a<4;a++) if((s&(1<<a))!=0) y=y.multiply(r[a]); even.add(y); }
        List<RationalMatrix> big=new ArrayList<>(); for(RationalMatrix x:even) big.add(s25Kron(x,i8)); for(RationalMatrix x:even) big.add(s25Kron(x,lu));
        RationalMatrix pb=s25Kron(pn,i8); List<RationalVector> im=new ArrayList<>(); for(RationalMatrix x:big) im.add(s24Flat(x.transpose().multiply(pb).add(pb.multiply(x))));
        List<RationalMatrix> comp=new ArrayList<>(); for(RationalVector cv:s25Kernel(im)) comp.add(s25Combine(big,cv));
        int[] jdim=new int[3],jder=new int[3]; List<RationalMatrix> full=new ArrayList<>();
        for(int mode=0;mode<3;mode++) { List<RationalVector> im2=new ArrayList<>();
            for(RationalMatrix x:comp) { RationalMatrix c=j.multiply(x).subtract(x.multiply(j)); im2.add(s24Flat(mode==2?c:s26Block(c,mode==0?line:wb))); }
            List<RationalMatrix> jc=new ArrayList<>(); for(RationalVector cv:s25Kernel(im2)) jc.add(s25Combine(comp,cv));
            jdim[mode]=jc.size(); jder[mode]=jc.isEmpty()?0:s25DerivedDim(jc); if(mode==2) full=jc; }
        List<RationalMatrix> rot=new ArrayList<>(); List<RationalMatrix> sp=new ArrayList<>();
        for(Rational[] d:diffs) { RationalMatrix x=zero(16); for(int a=0;a<4;a++) if(d[a].signum()!=0) x=x.add(r[a].scale(d[a])); sp.add(x); }
        for(RationalMatrix x:sp) for(RationalMatrix y:sp) rot.add(s25Kron(x.multiply(y).subtract(y.multiply(x)),i8));
        List<RationalVector> rv=new ArrayList<>(),both=new ArrayList<>(); for(RationalMatrix x:rot) { rv.add(s24Flat(x)); both.add(s24Flat(x)); } for(RationalMatrix x:full) both.add(s24Flat(x));
        boolean vectorial=!full.isEmpty() && rankOf(rv,null)==full.size() && rankOf(both,null)==full.size();
        for(RationalMatrix x:full) vectorial&=x.multiply(gam).equals(gam.multiply(x));
        List<RationalMatrix> su3=s24ColourDerivations(7);
        List<RationalVector> eq=new ArrayList<>();
        for(int k=0;k<64;k++) { Rational[][] e=new Rational[8][8]; for(Rational[] row:e) Arrays.fill(row,Rational.ZERO); e[k/8][k%8]=Rational.ONE; RationalMatrix em=new RationalMatrix(e);
            List<RationalVector> parts=new ArrayList<>(); parts.add(s24Flat(em.multiply(lu).add(lu.multiply(em)))); for(RationalMatrix d:su3) parts.add(s24Flat(em.multiply(d).subtract(d.multiply(em))));
            eq.add(s25Cat(parts.toArray(new RationalVector[0]))); }
        List<RationalVector> anti=s25Kernel(eq); boolean vanishW=true; for(RationalVector cv:anti) for(int a=0;a<8;a++) for(int b:wb) vanishW&=cv.get(a*8+b).signum()==0;
        return new RationalMatrix(new Rational[][]{
            {q,flag(jsq),flag(antiW1),flag(s26Block(cg,line).isZero()),flag(s26Block(ag,wb).isZero()),flag(cg.isZero()),flag(s26Block(al,line).isZero()),flag(s26Block(cl,wb).isZero())},
            {Rational.of(comp.size()),Rational.of(jdim[0]),Rational.of(jder[0]),Rational.of(jdim[1]),Rational.of(jder[1]),Rational.of(jdim[2]),Rational.of(jder[2]),flag(vectorial)},
            {Rational.of(su3.size()),Rational.of(anti.size()),flag(vanishW),flag(jdim[0]==6 && jder[0]==6),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** Restriction of a 128x128 operator on Lambda (x) O (index 8a+s) to the Lambda (x) span(octonion indices) block. */
    private static RationalMatrix s26Block(RationalMatrix m,int[] oct) {
        int k=16*oct.length; int[] ix=new int[k]; for(int a=0,p=0;a<16;a++) for(int s:oct) ix[p++]=8*a+s;
        Rational[][] b=new Rational[k][k]; for(int i=0;i<k;i++) for(int t=0;t<k;t++) b[i][t]=m.get(ix[i],ix[t]); return new RationalMatrix(b);
    }
    /** T779 (P1). Goursat decomposition of the first-order algebra K_M of a SUPPLIED nonzero real symmetric 16x16 channel M (index 4m+o as in T750).
     * N_A = {a : M pi_V(a) = 0}, N_B = {b : pi_Vbar(b) M = 0}; Goursat: dim K = dim p_A(K) + dim N_B = dim p_B(K) + dim N_A.
     * Theorem T779.1: dim_R K_U <= 32 and dim_R K_Q <= 24 with equality iff M = c phi phi^T, phi in T+(x)1 or T-(x)1; otherwise K_U <= 28, K_Q <= 23.
     * Rows (mode U then Q): [dim K, dim p_A(K), dim N_A, dim p_B(K), dim N_B, Goursat identities hold, N_A equals its predicted value, N_B equals its predicted value];
     * last row: [u1 = dim of the singlet projection of the octonion support of Im M, uW = dim of its W projection, dim(K_T cap T+), dim(K_T cap T-),
     *  M is a chirality-pure colour-singlet rank-one (Segre) channel, theorem bound respected for W_U, theorem bound respected for W_Q, rank M]. */
    public static RationalMatrix majoranaFirstOrderGoursatCertificate(RationalMatrix mm) {
        if(mm.rows()!=16 || mm.columns()!=16) throw MathFailure.invalid("16x16 Majorana channel required");
        if(!mm.transpose().equals(mm)) throw MathFailure.invalid("Majorana channel must be symmetric"); if(mm.isZero()) throw MathFailure.invalid("Majorana channel must be nonzero");
        Rational[][][] m=s25Real(mm);
        // octonion support of Im M: projections onto the singlet coordinate and onto W
        List<RationalVector> s1=new ArrayList<>(),sw=new ArrayList<>();
        for(int col=0;col<16;col++) { Rational[] a=new Rational[4],b=new Rational[12]; for(int t=0;t<4;t++) { a[t]=mm.get(4*t,col); for(int w=1;w<4;w++) b[3*t+w-1]=mm.get(4*t+w,col); }
            s1.add(new RationalVector(a)); sw.add(new RationalVector(b)); }
        int u1=Math.min(1,rankOf(s1,null)); int uW=s26OctRank(mm);
        // K_T = {t in T : t (x) o in ker M for all o}; split dimensions
        int kp=s26KernelSplit(mm,0),km=s26KernelSplit(mm,1);
        boolean segre=mm.rank()==1 && uW==0 && (s26ChiralSupport(mm)==1);
        int[][] rows=new int[2][]; boolean[] bound=new boolean[2];
        for(int mode=0;mode<2;mode++) { boolean cx=mode==0; List<Rational[][][][]> pairs=s25Pairs(cx); int na=cx?16:8;
            List<RationalVector> k=s25FirstOrder(pairs,m,false);
            List<RationalVector> pa=new ArrayList<>(),pbv=new ArrayList<>();
            for(RationalVector c:k) { Rational[] x=new Rational[na],y=new Rational[pairs.size()-na]; for(int t=0;t<pairs.size();t++) { if(t<na) x[t]=c.get(t); else y[t-na]=c.get(t); } pa.add(new RationalVector(x)); pbv.add(new RationalVector(y)); }
            int dpa=k.isEmpty()?0:rankOf(pa,null),dpb=k.isEmpty()?0:rankOf(pbv,null);
            int nA=s25FirstOrder(pairs.subList(0,na),m,false).size(),nB=s25FirstOrder(pairs.subList(na,pairs.size()),m,false).size();
            boolean gour=k.size()==dpa+nB && k.size()==dpb+nA;
            int predA=cx?4*(kp+km):4*((kp==2?1:0)+(km==2?1:0)); int predB=2*((1-u1)+3*(3-uW));
            rows[mode]=new int[]{k.size(),dpa,nA,dpb,nB,gour?1:0,nA==predA?1:0,nB==predB?1:0};
            bound[mode]=segre?k.size()==(cx?32:24):k.size()<=(cx?28:23); }
        Rational[][] out=new Rational[3][8]; for(int mode=0;mode<2;mode++) for(int t=0;t<8;t++) out[mode][t]=Rational.of(rows[mode][t]);
        out[2]=new Rational[]{Rational.of(u1),Rational.of(uW),Rational.of(kp),Rational.of(km),flag(segre),flag(bound[0]),flag(bound[1]),Rational.of(mm.rank())};
        return new RationalMatrix(out);
    }
    /** dim of the W-projection of the octonion support of Im M: rank of the 3 x (16*4) matrix collecting the W components over taste index and column. */
    private static int s26OctRank(RationalMatrix mm) {
        Rational[][] a=new Rational[3][64]; for(int w=1;w<4;w++) for(int t=0;t<4;t++) for(int col=0;col<16;col++) a[w-1][t*16+col]=mm.get(4*t+w,col);
        return new RationalMatrix(a).rank();
    }
    /** dim(K_T cap T_+) (chir=0) or dim(K_T cap T_-) (chir=1), K_T = {t : M (t (x) e_o) = 0 for every octonion index o}. */
    private static int s26KernelSplit(RationalMatrix mm,int chir) {
        Rational[][] a=new Rational[64][2]; for(int o=0;o<4;o++) for(int i=0;i<16;i++) for(int t=0;t<2;t++) a[o*16+i][t]=mm.get(i,4*(2*chir+t)+o);
        return new RationalMatrix(a).nullspace().size();
    }
    /** 1 if M is supported in exactly one chirality block, 0 otherwise. */
    private static int s26ChiralSupport(RationalMatrix mm) {
        boolean plus=false,minus=false,mixed=false; for(int i=0;i<16;i++) for(int j=0;j<16;j++) if(mm.get(i,j).signum()!=0) { if((i<8)!=(j<8)) mixed=true; else if(i<8) plus=true; else minus=true; }
        return !mixed && plus!=minus?1:0;
    }
    /** T783 (P1). Inner-fluctuation (Higgs) space F = span_R{P_- a [D_Y, b] P_+ : a, b in pi_V(K*_M) + R 1} for the Segre channel (t-)(x)1 and a SUPPLIED
     * complex Yukawa pair: input 16 rationals = Re Y_l (2x2, row major), Im Y_l, Re Y_q, Im Y_q, Y : T+ -> T- (rows t-, t-perp), D_Y = Y_l (x) P_1 + Y_q (x) P_W + h.c.
     * Theorem T783.1: dim F_U = 4 (rho_1 + rho_2), rho_k = complex rank of [row k of Y_l ; row k of Y_q];
     * dim F_Q = 8, dropping to 4 iff there is h0 in H with I Y = Y h0 (I = diag(i,-i) on T-), i.e. Y is in the SU(2)_{T+}-orbit of the Cartan-commuting locus.
     * Row: [dim F_U, predicted 4(rho_1+rho_2), dim F_Q, predicted (4 or 8 from the linear h0 system), rho_1, rho_2, h0 system solvable, Y nonzero]. */
    public static RationalMatrix higgsYukawaFluctuationRankCertificate(RationalVector y) {
        if(y.dimension()!=16) throw MathFailure.invalid("16 rationals: Re Yl, Im Yl, Re Yq, Im Yq (each 2x2 row major)");
        Rational[][][] yl=new Rational[2][2][],yq=new Rational[2][2][]; boolean nz=false;
        for(int i=0;i<2;i++) for(int k=0;k<2;k++) { yl[i][k]=gq(y.get(2*i+k),y.get(4+2*i+k)); yq[i][k]=gq(y.get(8+2*i+k),y.get(12+2*i+k));
            nz|=y.get(2*i+k).signum()!=0||y.get(4+2*i+k).signum()!=0||y.get(8+2*i+k).signum()!=0||y.get(12+2*i+k).signum()!=0; }
        if(!nz) throw MathFailure.invalid("Yukawa pair must be nonzero");
        Rational[][][] d=gzeroM(16);
        for(int i=0;i<2;i++) for(int k=0;k<2;k++) for(int o=0;o<4;o++) d[(2+i)*4+o][k*4+o]=o==0?yl[i][k]:yq[i][k];
        d=gaddM(d,gmatAdj(d));
        int fu=s26Fluct(s26Left(true),d),fq=s26Fluct(s26Left(false),d);
        int[] rho=new int[2]; for(int kk=0;kk<2;kk++) rho[kk]=s26ComplexRank2(yl[kk],yq[kk]);
        boolean solv=s26H0Solvable(yl,yq);
        return new RationalMatrix(new Rational[][]{{Rational.of(fu),Rational.of(4*(rho[0]+rho[1])),Rational.of(fq),Rational.of(solv?4:8),Rational.of(rho[0]),Rational.of(rho[1]),flag(solv),flag(nz)}});
    }
    private static List<Rational[][][]> s26Left(boolean complex) {
        Rational[][][] m=gzeroM(16); m[8][8]=gq(Rational.ONE,Rational.ZERO);
        List<Rational[][][][]> pairs=s25Pairs(complex); List<RationalVector> ks=s25FirstOrder(pairs,m,true);
        List<Rational[][][]> left=new ArrayList<>(); left.add(gmatId(16)); List<Rational[][][]> a=new ArrayList<>(); for(Rational[][][][] p:pairs) a.add(p[0]);
        for(RationalVector c:ks) left.add(s25Comb(a,c)); return left;
    }
    private static int s26Fluct(List<Rational[][][]> left,Rational[][][] d) {
        List<RationalVector> fl=new ArrayList<>();
        for(Rational[][][] a:left) for(Rational[][][] b:left) { Rational[][][] x=gmatMul(a,s25Sub(gmatMul(d,b),gmatMul(b,d))); Rational[][][] blk=gzeroM(16);
            for(int i=8;i<16;i++) for(int j=0;j<8;j++) blk[i][j]=x[i][j]; fl.add(s24RealFlat(blk)); }
        return rankOf(fl,null);
    }
    /** complex rank of the 2x2 matrix with rows p and q (each a complex row vector of length 2). */
    private static int s26ComplexRank2(Rational[][] p,Rational[][] q) {
        boolean pz=p[0][0].signum()==0&&p[0][1].signum()==0&&p[1][0].signum()==0&&p[1][1].signum()==0,qz=q[0][0].signum()==0&&q[0][1].signum()==0&&q[1][0].signum()==0&&q[1][1].signum()==0;
        Rational[] det=gadd(gmul(p[0],q[1]),gmul(gq(Rational.of(-1),Rational.ZERO),gmul(p[1],q[0])));
        if(det[0].signum()!=0||det[1].signum()!=0) return 2; return pz&&qz?0:1;
    }
    /** Is there a quaternion h0 = [[al, be],[-conj be, conj al]] with I Y = Y h0 for Y = (Y_l, Y_q), I = diag(i,-i)? Linear in (Re al, Im al, Re be, Im be). */
    private static boolean s26H0Solvable(Rational[][][] yl,Rational[][][] yq) {
        Rational z=Rational.ZERO,one=Rational.ONE,mo=Rational.of(-1);
        Rational[][][][] basis=new Rational[4][][][]; // h0 basis: 1, i-diag, j, k
        basis[0]=new Rational[][][]{{gq(one,z),gq(z,z)},{gq(z,z),gq(one,z)}}; basis[1]=new Rational[][][]{{gq(z,one),gq(z,z)},{gq(z,z),gq(z,mo)}};
        basis[2]=new Rational[][][]{{gq(z,z),gq(one,z)},{gq(mo,z),gq(z,z)}}; basis[3]=new Rational[][][]{{gq(z,z),gq(z,one)},{gq(z,one),gq(z,z)}};
        Rational[][] a=new Rational[16][4]; Rational[] rhs=new Rational[16];
        Rational[][][][] ys={yl,yq};
        for(int blk=0;blk<2;blk++) for(int i=0;i<2;i++) for(int k=0;k<2;k++) { int row=blk*8+(2*i+k)*2;
            Rational[] lhs=gmul(i==0?gq(z,one):gq(z,mo),ys[blk][i][k]); rhs[row]=lhs[0]; rhs[row+1]=lhs[1];
            for(int t=0;t<4;t++) { Rational[] s=gq(z,z); for(int l=0;l<2;l++) s=gadd(s,gmul(ys[blk][i][l],basis[t][l][k])); a[row][t]=s[0]; a[row+1][t]=s[1]; } }
        Rational[][] aug=new Rational[16][5]; for(int i=0;i<16;i++) { for(int t=0;t<4;t++) aug[i][t]=a[i][t]; aug[i][4]=rhs[i]; }
        return new RationalMatrix(a).rank()==new RationalMatrix(aug).rank();
    }
    /** T788 (P4, Two-Tier ONLY, actual RationalDixonZ2). Classification of ALL linear actions satisfying the Session 25 module axiom
     * (commute with R_u, R_U, i = left complex scalar, kappa, L_H, R_H) for an alpha-odd unit u in 4..7. Carrier index 2*(blk*32+q*8+o)+part.
     * The eight operators L_H, R_H, i, kappa act as 1 (x) a on the (q,part) factor and generate M8(R) there, so by the double commutant theorem every
     * axiom-compatible operator is y (x) 1 with y in the commutant C of the reduced (blk,o) operators r_u, r_U (16 x 16).
     * Rows: [envelope dim of L_H,R_H,i,kappa on the (q,part) factor, these eight are of form 1(x)a, R_u/R_U/colour are of form y(x)1, dim C, dim centre(C),
     *  dim C cap commutant of the Z2 grading, coefficientwise colour lies in C, envelope dim of {r_u, r_U}];
     * [r_u^2 = -1, sign of r_U^2 (+1/-1/0 if not scalar), r_u r_U = -r_U r_u, dim of su3_u-fixed vectors on R^16, dim of the centraliser of su3_u in C,
     *  colour generators that are derivations of the Dixon product (from T745 count: 8 - fail), 0, 0]. */
    public static RationalMatrix dixonModuleAxiomCommutantCertificate(int u) {
        if(u<4 || u>7) throw MathFailure.invalid("u must be an alpha-odd octonion unit 4..7");
        RationalMatrix ru=s24DixonRight(RationalDixonZ2.basis(0,u)),rU=s24DixonRight(RationalDixonZ2.U);
        RationalMatrix j0=RationalDixonZ2.scalar(new RationalComplex(Rational.ZERO,Rational.ONE)).leftMultiplicationMatrix();
        Rational[][] kap=new Rational[128][128]; for(int i=0;i<128;i++) for(int j=0;j<128;j++) kap[i][j]=i==j?(i%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        List<RationalMatrix> axA=new ArrayList<>(); axA.add(j0); axA.add(new RationalMatrix(kap));
        for(int q=1;q<4;q++) { axA.add(RationalDixonZ2.basis(q,0).leftMultiplicationMatrix()); axA.add(s24DixonRight(RationalDixonZ2.basis(q,0))); }
        boolean aForm=true; List<RationalMatrix> aRed=new ArrayList<>(); for(RationalMatrix x:axA) { RationalMatrix a=s26FactorA(x); aForm&=a!=null; if(a!=null) aRed.add(a); }
        int envA=aForm?s24EnvelopeDimension(aRed,8):0;
        List<RationalMatrix> su3=s24ColourDerivations(u);
        List<RationalMatrix> colour=new ArrayList<>(); for(RationalMatrix d:su3) { Rational[][] m=new Rational[16][16]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
            for(int blk=0;blk<2;blk++) for(int o=0;o<8;o++) for(int o2=0;o2<8;o2++) m[blk*8+o2][blk*8+o]=d.get(o2,o); colour.add(new RationalMatrix(m)); }
        RationalMatrix yu=s26FactorY(ru),yU=s26FactorY(rU); boolean yForm=yu!=null && yU!=null;
        for(RationalMatrix c:colour) yForm&=s26FactorY(s26Lift(c))!=null && s26FactorY(s26Lift(c)).equals(c);
        if(!yForm) return new RationalMatrix(new Rational[][]{{Rational.of(envA),flag(aForm),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
        List<RationalMatrix> comm=s26Commutant(Arrays.asList(yu,yU),16);
        List<RationalMatrix> centre=s26CommutantWithin(comm,comm);
        Rational[][] gz=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) gz[i][j]=i==j?(i<8?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        List<RationalMatrix> graded=s26CommutantWithin(comm,Collections.singletonList(new RationalMatrix(gz)));
        boolean colIn=true; for(RationalMatrix c:colour) colIn&=c.multiply(yu).equals(yu.multiply(c)) && c.multiply(yU).equals(yU.multiply(c));
        RationalMatrix id=RationalMatrix.identity(16); RationalMatrix u2=yU.multiply(yU); int sgn=u2.equals(id)?1:(u2.equals(id.scale(Rational.of(-1)))?-1:0);
        List<RationalVector> fx=new ArrayList<>(); for(RationalMatrix c:colour) for(int i=0;i<16;i++) { Rational[] row=new Rational[16]; for(int j=0;j<16;j++) row[j]=c.get(i,j); fx.add(new RationalVector(row)); }
        Rational[][] fm=new Rational[fx.size()][]; for(int i=0;i<fx.size();i++) { fm[i]=new Rational[16]; for(int j=0;j<16;j++) fm[i][j]=fx.get(i).get(j); }
        int fixed=new RationalMatrix(fm).nullspace().size();
        int cent=s26CommutantWithin(comm,colour).size();
        RationalMatrix t745=dixonColourConjugateCompletionCertificate(u,1);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(envA),flag(aForm),flag(yForm),Rational.of(comm.size()),Rational.of(centre.size()),Rational.of(graded.size()),flag(colIn),Rational.of(s24EnvelopeDimension(Arrays.asList(yu,yU),16))},
            {flag(yu.multiply(yu).equals(id.scale(Rational.of(-1)))),Rational.of(sgn),flag(yu.multiply(yU).add(yU.multiply(yu)).isZero()),Rational.of(fixed),Rational.of(cent),Rational.of(8).subtract(t745.get(1,5)),Rational.ZERO,Rational.ZERO}});
    }
    private static int s26Ix(int blk,int q,int o,int part) { return 2*(blk*32+q*8+o)+part; }
    /** If x = 1_{(blk,o)} (x) a_{(q,part)} return the 8x8 a, else null. */
    private static RationalMatrix s26FactorA(RationalMatrix x) {
        Rational[][] a=new Rational[8][8]; for(int q=0;q<4;q++) for(int p=0;p<2;p++) for(int q2=0;q2<4;q2++) for(int p2=0;p2<2;p2++) a[2*q+p][2*q2+p2]=x.get(s26Ix(0,q,0,p),s26Ix(0,q2,0,p2));
        for(int b=0;b<2;b++) for(int o=0;o<8;o++) for(int b2=0;b2<2;b2++) for(int o2=0;o2<8;o2++) for(int q=0;q<4;q++) for(int p=0;p<2;p++) for(int q2=0;q2<4;q2++) for(int p2=0;p2<2;p2++) {
            Rational want=(b==b2 && o==o2)?a[2*q+p][2*q2+p2]:Rational.ZERO; if(!x.get(s26Ix(b,q,o,p),s26Ix(b2,q2,o2,p2)).equals(want)) return null; }
        return new RationalMatrix(a);
    }
    /** If x = y_{(blk,o)} (x) 1_{(q,part)} return the 16x16 y, else null. */
    private static RationalMatrix s26FactorY(RationalMatrix x) {
        Rational[][] y=new Rational[16][16]; for(int b=0;b<2;b++) for(int o=0;o<8;o++) for(int b2=0;b2<2;b2++) for(int o2=0;o2<8;o2++) y[8*b+o][8*b2+o2]=x.get(s26Ix(b,0,o,0),s26Ix(b2,0,o2,0));
        for(int b=0;b<2;b++) for(int o=0;o<8;o++) for(int b2=0;b2<2;b2++) for(int o2=0;o2<8;o2++) for(int q=0;q<4;q++) for(int p=0;p<2;p++) for(int q2=0;q2<4;q2++) for(int p2=0;p2<2;p2++) {
            Rational want=(q==q2 && p==p2)?y[8*b+o][8*b2+o2]:Rational.ZERO; if(!x.get(s26Ix(b,q,o,p),s26Ix(b2,q2,o2,p2)).equals(want)) return null; }
        return new RationalMatrix(y);
    }
    private static RationalMatrix s26Lift(RationalMatrix y) { Rational[][] m=new Rational[128][128]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        for(int b=0;b<2;b++) for(int o=0;o<8;o++) for(int b2=0;b2<2;b2++) for(int o2=0;o2<8;o2++) { Rational v=y.get(8*b+o,8*b2+o2); if(v.signum()==0) continue; for(int q=0;q<4;q++) for(int p=0;p<2;p++) m[s26Ix(b,q,o,p)][s26Ix(b2,q,o2,p)]=v; }
        return new RationalMatrix(m); }
    /** Basis of the commutant of gens in M_n(Q). */
    private static List<RationalMatrix> s26Commutant(List<RationalMatrix> gens,int n) {
        List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:gens) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,Rational.ZERO);
            for(int k=0;k<n;k++) { row[i*n+k]=row[i*n+k].add(g.get(k,j)); row[k*n+j]=row[k*n+j].subtract(g.get(i,k)); } rows.add(row); }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:new RationalMatrix(rows.toArray(new Rational[0][])).nullspace()) { Rational[][] m=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i][j]=v.get(i*n+j); out.add(new RationalMatrix(m)); }
        return out;
    }
    /** Elements of span(space) commuting with every element of others. */
    private static List<RationalMatrix> s26CommutantWithin(List<RationalMatrix> space,List<RationalMatrix> others) {
        List<RationalVector> im=new ArrayList<>(); for(RationalMatrix x:space) { List<RationalVector> parts=new ArrayList<>(); for(RationalMatrix y:others) parts.add(s24Flat(x.multiply(y).subtract(y.multiply(x)))); im.add(s25Cat(parts.toArray(new RationalVector[0]))); }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector c:s25Kernel(im)) out.add(s25Combine(space,c)); return out;
    }
    private static RationalOctonion[][] toMat(RationalOctonion[] flat) { RationalOctonion[][] A=new RationalOctonion[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) A[i][j]=flat[i*3+j]; return A; }
    // ===================== Session 27 (T785, T789, T790, T820) =====================
    /** Real basis product table of the actual RationalDixonZ2 (carrier index 2*(blk*32+q*8+o)+part): prod[a][b]=signed index s*(k+1). */
    private static int[][] s27Table;
    private static synchronized int[][] s27ProductTable() {
        if(s27Table!=null) return s27Table;
        // The complex unit i is central and the product is C-bilinear, so e_(c,p1) e_(c',p2) = i^(p1+p2) e_(c,0) e_(c',0); only the 64x64 complex basis
        // products are computed with the actual Dixon product, and C-bilinearity is re-checked with the actual product on the rows c < 4.
        RationalDixonZ2[] e=new RationalDixonZ2[128];
        for(int k=0;k<128;k++) { Rational[] v=new Rational[128]; Arrays.fill(v,Rational.ZERO); v[k]=Rational.ONE; e[k]=RationalDixonZ2.fromVector(new RationalVector(v)); }
        int[][] t=new int[128][128];
        for(int a=0;a<64;a++) for(int b=0;b<64;b++) { int base=s27SignedIndex(e[2*a].multiply(e[2*b]).toVector());
            int sg=Integer.signum(base),k=Math.abs(base)-1; if(k%2!=0) throw MathFailure.undefined("real basis product left the real line");
            for(int p1=0;p1<2;p1++) for(int p2=0;p2<2;p2++) { int pp=p1+p2; t[2*a+p1][2*b+p2]=pp==0?base:pp==1?sg*(k+2):-base; } }
        for(int a=0;a<8;a++) for(int b=0;b<128;b++) if(s27SignedIndex(e[a].multiply(e[b]).toVector())!=t[a][b]) throw MathFailure.undefined("Dixon product is not C-bilinear on the basis");
        s27Table=t; return t;
    }
    private static int s27SignedIndex(RationalVector p) { int found=0;
        for(int k=0;k<p.dimension();k++) { Rational x=p.get(k); if(x.signum()==0) continue;
            if(found!=0 || !(x.equals(Rational.ONE)||x.equals(Rational.of(-1)))) throw MathFailure.undefined("Dixon real basis product is not a signed basis element");
            found=x.signum()*(k+1); }
        if(found==0) throw MathFailure.undefined("zero product of Dixon basis elements"); return found; }
    /** associator (e_a e_b) e_c - e_a (e_b e_c) vanishes? */
    private static boolean s27Assoc0(int[][] t,int a,int b,int c) {
        int ab=t[a][b],l=t[Math.abs(ab)-1][c]; int bc=t[b][c],r=t[a][Math.abs(bc)-1];
        return Math.abs(l)==Math.abs(r) && Integer.signum(ab)*Integer.signum(l)==Integer.signum(bc)*Integer.signum(r);
    }
    private static int s27Real(int blk,int q,int o,int part) { return 2*(blk*32+q*8+o)+part; }
    /** Signed permutation (image index, sign) of right multiplication by basis element x: e_j -> e_j e_x. */
    private static int[] s27Right(int[][] t,int x) { int[] r=new int[128]; for(int j=0;j<128;j++) r[j]=t[j][x]; return r; }
    /** Compose signed permutations given as signed (index+1) images: (f o g)(e_j). */
    private static int s27Apply(int[] f,int signedIdx) { int s=Integer.signum(signedIdx),i=Math.abs(signedIdx)-1; return s*f[i]; }
    private static boolean s27Commute(int[] f,int[] g) { for(int j=0;j<128;j++) if(s27Apply(f,g[j])!=s27Apply(g,f[j])) return false; return true; }
    private static int[] s27Conj(int[] sign,int[] f) { int[] r=new int[128]; for(int j=0;j<128;j++) { int fj=f[j]*sign[j]; r[j]=fj*sign[Math.abs(fj)-1]; } return r; }
    private static int[] s27Id() { int[] r=new int[128]; for(int j=0;j<128;j++) r[j]=j+1; return r; }
    private static boolean s27Eq(int[] f,int[] g,int s) { for(int j=0;j<128;j++) if(f[j]!=s*g[j]) return false; return true; }
    /** Diagonal sign maps on the realified carrier. mode 0 kappa; 1 native conjugate (RationalDixonZ2.conjugate, s=+1 with alpha on the U block);
     * 2 the s=-1 anti-automorphism (native conjugate followed by the Z2 block sign); 3 Y'=kappa o coefficientwise conjugation (no alpha);
     * 4 Y'''=Y' o theta (theta = Z2 block sign). */
    private static int[] s27Sign(int mode) { int[] s=new int[128];
        for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<2;p++) { int v=1;
            if(p==1) v=-v;
            if(mode>=1) { if(q!=0) v=-v; if(o!=0) v=-v; }
            if((mode==1||mode==2) && b==1 && o>=4) v=-v;
            if((mode==2||mode==4) && b==1) v=-v;
            s[s27Real(b,q,o,p)]=v; }
        return s; }
    /** T789 (P4, Two-Tier ONLY, actual RationalDixonZ2 product). Real structure / grading / order-zero / first-order certificate on the Dixon factor D.
     * Input [u] (alpha-odd unit 4..7 defining coefficientwise colour su3_u). Rows:
     * 0: [dim left nucleus, dim middle nucleus, dim right nucleus, dim nucleus, dim centre, nucleus closed under product, U in nucleus, #basis pairs with [L_x,R_y]=0];
     * 1..5 (one row per diagonal candidate mode 0..4 = kappa, native *, *_-, Y', Y'''): [anti-automorphism, automorphism, antilinear (anticommutes with L_i), colour-equivariant,
     *   sign of Y R_U Y^-1 against R_U (+1,-1,0), order zero R(N) vs Y R(N) Y^-1, Y^2=1, mode];
     * 6: KO data for Gamma=R_U, J=Y''': [Gamma^2=1, J^2=1, J Gamma=-Gamma J, R(N) commutes with Gamma, weak R(ImH P+) supported in Gamma=+1 and nonzero, weak commutes with colour,
     *   colour commutes with Gamma, colour commutes with J];
     * 7: chirality-projector lemma on the 16-dim nucleus subspace (A contains R(P+)=(1+Gamma)/2): [dim odd operators, dim odd operators satisfying first order for a=b=R(P+),
     *   R(P+) in R(N), J R(P+) J^-1 = R(P-), 0,0,0,0];
     * 8: Lambda-factor KO signs at a (4,1) base vertex (t^2=-1) with spacelike s=e_0: [G(s,s), r_s^2=G(s,s), r_s omega_R=-omega_R r_s, kappa anticommutes with L_i,
     *   total sign epsilon'' of J=r_s(x)Y''' against Gamma=(omega_R(x)i)(1(x)R_U) (expected -1), J^2 sign (+1), 0, 0]. */
    public static RationalMatrix twoTierDixonRealStructureCertificate(int u) {
        if(u<4 || u>7) throw MathFailure.invalid("u must be an alpha-odd octonion unit 4..7");
        int[][] t=s27ProductTable();
        boolean[] ln=new boolean[128],mn=new boolean[128],rn=new boolean[128];
        Arrays.fill(ln,true); Arrays.fill(mn,true); Arrays.fill(rn,true);
        for(int a=0;a<128;a++) for(int b=0;b<128;b++) for(int c=0;c<128;c++) if(!s27Assoc0(t,a,b,c)) { ln[a]=false; mn[b]=false; rn[c]=false; }
        int dl=0,dm=0,dr=0,dn=0,dc=0; List<Integer> nuc=new ArrayList<>();
        for(int a=0;a<128;a++) { if(ln[a]) dl++; if(mn[a]) dm++; if(rn[a]) dr++; if(ln[a]&&mn[a]&&rn[a]) { dn++; nuc.add(a); boolean cen=true; for(int b=0;b<128;b++) if(t[a][b]!=t[b][a]) cen=false; if(cen) dc++; } }
        boolean closed=true; for(int a:nuc) for(int b:nuc) closed&=nuc.contains(Math.abs(t[a][b])-1);
        int uIdx=s27Real(1,0,0,0); boolean uIn=nuc.contains(uIdx);
        int commLR=0; for(int x=0;x<128;x++) for(int y=0;y<128;y++) { boolean ok=true; for(int j=0;j<128 && ok;j++) { int lj=t[x][j],rl=t[Math.abs(lj)-1][y]*Integer.signum(lj); int rj=t[j][y],lr=t[x][Math.abs(rj)-1]*Integer.signum(rj); ok=rl==lr; } if(ok) commLR++; }
        // colour: coefficientwise su3_u on the octonion index
        List<RationalMatrix> su3=s24ColourDerivations(u);
        int[] rU=s27Right(t,uIdx); int iIdx=s27Real(0,0,0,1); int[] li=new int[128]; for(int j=0;j<128;j++) li[j]=t[iIdx][j];
        List<int[]> rN=new ArrayList<>(); for(int n:nuc) rN.add(s27Right(t,n));
        Rational[][] out=new Rational[9][8]; for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        out[0]=new Rational[]{Rational.of(dl),Rational.of(dm),Rational.of(dr),Rational.of(dn),Rational.of(dc),flag(closed),flag(uIn),Rational.of(commLR)};
        int[][] signs=new int[5][]; for(int mode=0;mode<5;mode++) signs[mode]=s27Sign(mode);
        for(int mode=0;mode<5;mode++) { int[] s=signs[mode]; boolean anti=true,auto=true;
            for(int a=0;a<128;a++) for(int b=0;b<128;b++) { int ab=t[a][b],ba=t[b][a]; int img=s[Math.abs(ab)-1]*Integer.signum(ab);
                anti&=Math.abs(ab)==Math.abs(ba) && img==s[a]*s[b]*Integer.signum(ba); auto&=img==s[a]*s[b]*Integer.signum(ab); }
            boolean antilin=s27Eq(s27Conj(s,li),li,-1);
            boolean colour=true; for(RationalMatrix d:su3) for(int o=0;o<8;o++) for(int o2=0;o2<8;o2++) if(d.get(o2,o).signum()!=0)
                for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int p=0;p<2;p++) colour&=s[s27Real(b,q,o,p)]==s[s27Real(b,q,o2,p)];
            int[] yru=s27Conj(s,rU); int sg=s27Eq(yru,rU,1)?1:(s27Eq(yru,rU,-1)?-1:0);
            boolean oz=true; for(int[] x:rN) for(int[] y:rN) oz&=s27Commute(x,s27Conj(s,y));
            out[1+mode]=new Rational[]{flag(anti),flag(auto),flag(antilin),flag(colour),Rational.of(sg),flag(oz),Rational.ONE,Rational.of(mode)}; }
        int[] y3=signs[4]; int[] id=s27Id();
        boolean g2=true; for(int j=0;j<128;j++) g2&=s27Apply(rU,rU[j])==j+1;
        boolean jg=s27Eq(s27Conj(y3,rU),rU,-1);
        boolean nComm=true; for(int[] x:rN) nComm&=s27Commute(x,rU);
        // weak generators R(h P+) = (R_h + R_{hU})/2 for h=i,j,k (quaternion units q=1..3): support in Gamma=+1 means R(hP+)(1-R_U)=0 and (1-R_U)R(hP+)=0
        boolean weak=true,weakCol=true;
        for(int q=1;q<4;q++) { int h=s27Real(0,q,0,0); int[] rh=s27Right(t,h); int hu=Math.abs(t[h][uIdx])-1; int[] rhu=s27Right(t,hu); int shu=Integer.signum(t[h][uIdx]);
            // as integer matrices: W = R_h + shu*R_{hu}; check W - W R_U = 0 and W - R_U W = 0
            for(int j=0;j<128;j++) { int[] v=new int[128]; addS(v,rh[j],1); addS(v,rhu[j],shu); int[] w=new int[128]; int uj=rU[j]; addS(w,s27Apply(rh,uj),1); addS(w,s27Apply(rhu,uj),shu);
                int[] z=new int[128]; for(int k=0;k<128;k++) if(v[k]!=0) addS(z,s27Apply(rU,(k+1)),v[k]);
                for(int k=0;k<128;k++) { weak&=v[k]==w[k]; weak&=v[k]==z[k]; } }
            boolean nonzero=false; for(int j=0;j<128;j++) { int[] v=new int[128]; addS(v,rh[j],1); addS(v,rhu[j],shu); for(int k=0;k<128;k++) nonzero|=v[k]!=0; } weak&=nonzero;
            }
        boolean colG=s27CoefficientwiseInO(rU),colJ=true;
        for(RationalMatrix d:su3) for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int p=0;p<2;p++) for(int o=0;o<8;o++) for(int o2=0;o2<8;o2++) if(d.get(o2,o).signum()!=0)
            colJ&=y3[s27Real(b,q,o,p)]==y3[s27Real(b,q,o2,p)];
        for(int q=1;q<4;q++) weakCol&=s27CoefficientwiseInO(s27Right(t,s27Real(0,q,0,0)));
        out[6]=new Rational[]{flag(g2),Rational.ONE,flag(jg),flag(nComm),flag(weak),flag(weakCol),flag(colG),flag(colJ)};
        // chirality-projector lemma on the nucleus subspace
        int nd=nuc.size(); Rational[][] gam=new Rational[nd][nd],pp=new Rational[nd][nd],pm=new Rational[nd][nd];
        for(int i=0;i<nd;i++) for(int j=0;j<nd;j++) gam[i][j]=Rational.ZERO;
        for(int j=0;j<nd;j++) { int img=rU[nuc.get(j)]; int i=nuc.indexOf(Math.abs(img)-1); if(i<0) throw MathFailure.undefined("R_U does not preserve the nucleus"); gam[i][j]=Rational.of(Integer.signum(img)); }
        RationalMatrix G=new RationalMatrix(gam),I=RationalMatrix.identity(nd),P=I.add(G).scale(Rational.of(1,2)),M=I.subtract(G).scale(Rational.of(1,2));
        Rational[][] ys=new Rational[nd][nd]; for(int i=0;i<nd;i++) for(int j=0;j<nd;j++) ys[i][j]=i==j?Rational.of(y3[nuc.get(i)]):Rational.ZERO;
        RationalMatrix Y=new RationalMatrix(ys),PJ=Y.multiply(P).multiply(Y);
        List<Rational[]> rows=new ArrayList<>(); int nn=nd*nd;
        for(int i=0;i<nd;i++) for(int j=0;j<nd;j++) { Rational[] row=new Rational[nn]; Arrays.fill(row,Rational.ZERO);
            for(int k=0;k<nd;k++) { row[i*nd+k]=row[i*nd+k].add(G.get(k,j)); row[k*nd+j]=row[k*nd+j].add(G.get(i,k)); } rows.add(row); }
        int oddDim=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
        // FO: [[D,P],PJ]=0 linear in D: DPPJ - PDPJ - PJDP + PJPD
        RationalMatrix PPJ=P.multiply(PJ),PJP=PJ.multiply(P);
        for(int i=0;i<nd;i++) for(int j=0;j<nd;j++) { Rational[] row=new Rational[nn]; Arrays.fill(row,Rational.ZERO);
            for(int k=0;k<nd;k++) for(int l=0;l<nd;l++) { int idx=k*nd+l; Rational c=Rational.ZERO;
                // coefficient of D_kl in (X D Z)_ij is X_ik Z_lj
                c=c.add(e(i,k).multiply(PPJ.get(l,j)));
                c=c.subtract(P.get(i,k).multiply(PJ.get(l,j)));
                c=c.subtract(PJ.get(i,k).multiply(P.get(l,j)));
                c=c.add(PJP.get(i,k).multiply(e(l,j)));
                row[idx]=row[idx].add(c); }
            rows.add(row); }
        int foDim=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
        boolean pInA=nuc.contains(uIdx)&&nuc.contains(0);
        out[7]=new Rational[]{Rational.of(oddDim),Rational.of(foDim),flag(pInA),flag(PJ.equals(M)),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO};
        // Lambda factor
        RationalMatrix g=cdtSimplexVertexGram(41,0,Rational.of(-1));
        RationalMatrix[] eps=new RationalMatrix[4],r=new RationalMatrix[4]; for(int a=0;a<4;a++) eps[a]=s24Creation(a);
        Rational[][] gd=new Rational[16][16]; for(int i=0;i<16;i++) for(int j=0;j<16;j++) gd[i][j]=i==j?(Integer.bitCount(i)%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        RationalMatrix deg=new RationalMatrix(gd);
        for(int a=0;a<4;a++) { RationalMatrix iota=zero(16); for(int b=0;b<4;b++) if(g.get(a,b).signum()!=0) iota=iota.add(eps[b].transpose().scale(g.get(a,b))); r[a]=eps[a].subtract(iota).multiply(deg); }
        RationalMatrix wR=s24Volume(r),id16=RationalMatrix.identity(16);
        boolean r2=r[0].multiply(r[0]).equals(id16.scale(g.get(0,0))); boolean anti=r[0].multiply(wR).add(wR.multiply(r[0])).isZero();
        boolean kapI=s27Eq(s27Conj(signs[0],li),li,-1);
        int eps2=(anti?-1:1)*(kapI?-1:1)*(jg?-1:1);
        out[8]=new Rational[]{g.get(0,0),flag(r2),flag(anti),flag(kapI),Rational.of(eps2),Rational.of(g.get(0,0).signum()),Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(out);
    }
    /** f = phi (x) 1_O: f(e_(b,q,o,p)) = sign * e_(b',q',o,p') with (sign,b',q',p') independent of o. Such maps commute with every coefficientwise octonion operator. */
    private static boolean s27CoefficientwiseInO(int[] f) {
        for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int p=0;p<2;p++) { int f0=f[s27Real(b,q,0,p)]; int t0=Math.abs(f0)-1;
            for(int o=0;o<8;o++) { int fo=f[s27Real(b,q,o,p)]; int to=Math.abs(fo)-1;
                if(Integer.signum(fo)!=Integer.signum(f0) || to!=t0+2*o) return false; } }
        return true; }
    private static Rational e(int i,int j) { return i==j?Rational.ONE:Rational.ZERO; }
    private static void addS(int[] v,int signedIdx,int c) { v[Math.abs(signedIdx)-1]+=c*Integer.signum(signedIdx); }
    /** T790 (P4, Two-Tier). Commutant of the T788 module axiom on a finite window of degrees of D((G;sigma,tau)) = {sum_g a_g t^g}, a_g in RationalDixonZ2,
     * product (a t^g)(b t^h)=a sigma_g(b) tau(g,h) t^{g+h}, tau central. Input [u, mode, window K, 1<=K<=64]: mode 0 sigma trivial; 1 sigma_g=alpha^g (octonion
     * grading parity twist, alpha(U)=U); 2 sigma_g = Ad(i)^g on the quaternion factor (the RationalTwistedHahnSeries twist).
     * Session 28 repair (T790 audit): every degree g = 0..K-1 is now actually computed. For each g the twist sigma^g is built as a signed diagonal map
     * on the 128-dim realified carrier and checked to be an automorphism of the actual Dixon product table; all T788 axiom operators
     * (L_H, R_H, i, kappa, R_u, R_U) are conjugated by sigma^g, the twisted (q,part)-operators are checked to have the form 1 (x) a with real envelope
     * M8(R) (dim 64), and the twisted (blk,o)-operators to have the form y (x) 1, so by the double-commutant theorem C_g = commutant{y_u,g, y_U,g} (x) 1;
     * C_g is computed by exact nullspace for every g. Degreewise commutant = sum_g dim C_g (computed); right-translation-equivariant families satisfy
     * c_{g+1}=c_g for g<K-1, hence are c (x) 1 with c in the intersection of all C_g (computed by stacking all twisted generators); two-sided families
     * additionally satisfy c_{g+1}=sigma c_g sigma^-1 (computed: vacuous when K=1 or sigma = 1 (x) a; [c, y_sigma]=0 when sigma = y_sigma (x) 1).
     * Rows: [dim C_0, all C_g equal C_0 on the window (computed), degreewise dim (computed sum), right-equivariant dim, two-sided dim, eigenvalue multiplicities
     *   k1,k2 of a'=alpha_y r_U in C (mode 1), 0];
     * [largest k of a matrix factor of the two-sided commutant (mode 1: max(k1,k2), K>=2; else 8), nontrivial real su(3) admissible (k>=6), coefficientwise
     *   colour lies in the two-sided commutant (computed), dim of the su3_u subalgebra commuting with sigma (mode 1), 0,0,0,0];
     * [degrees actually computed (=K), sigma is an automorphism of the Dixon product, order of sigma (1 or 2), every twisted (q,part)-family is 1 (x) a
     *   with envelope 64, every twisted (blk,o)-family is y (x) 1, factor type of sigma (0 identity, 1 y (x) 1, 2 1 (x) a), C_g depends only on
     *   g mod ord(sigma) on the window (computed), K>=2 (translation constraints non-vacuous)].
     * Window independence for K>=2 is a theorem (sigma^2=1 so C_g=C_{g mod 2}; the chain c_{g+1}=c_g reduces to one constraint set), and the operation
     * additionally computes every degree instead of assuming it. */
    public static RationalMatrix dixonHahnCompletionCommutantCertificate(int u,int mode,int window) {
        if(u<4 || u>7) throw MathFailure.invalid("u must be an alpha-odd octonion unit 4..7");
        if(mode<0 || mode>2) throw MathFailure.invalid("mode 0 (trivial), 1 (alpha parity) or 2 (quaternion Ad(i))");
        if(window<1 || window>64) throw MathFailure.invalid("window 1..64");
        int[][] t=s27ProductTable();
        // the twist sigma as a sign vector on the realified carrier index 2*(blk*32+q*8+o)+part
        int[] sg=new int[128]; for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<2;p++) { int v=1;
            if(mode==1 && o>=4) v=-v; if(mode==2 && (q==2||q==3)) v=-v; sg[s27Real(b,q,o,p)]=v; }
        boolean sigmaAut=true; for(int a=0;a<128;a++) for(int c=0;c<128;c++) { int ac=t[a][c]; sigmaAut&=sg[Math.abs(ac)-1]*Integer.signum(ac)==sg[a]*sg[c]*Integer.signum(ac); }
        if(!sigmaAut) throw MathFailure.undefined("twist is not an automorphism of the Dixon product");
        boolean sigmaId=true; for(int v:sg) sigmaId&=v==1; int order=sigmaId?1:2;
        // axiom operators (untwisted)
        RationalMatrix j0=RationalDixonZ2.scalar(new RationalComplex(Rational.ZERO,Rational.ONE)).leftMultiplicationMatrix();
        Rational[][] kap=new Rational[128][128]; for(int i=0;i<128;i++) for(int j=0;j<128;j++) kap[i][j]=i==j?(i%2==0?Rational.ONE:Rational.of(-1)):Rational.ZERO;
        List<RationalMatrix> axA=new ArrayList<>(); axA.add(j0); axA.add(new RationalMatrix(kap));
        for(int q=1;q<4;q++) { axA.add(RationalDixonZ2.basis(q,0).leftMultiplicationMatrix()); axA.add(s24DixonRight(RationalDixonZ2.basis(q,0))); }
        RationalMatrix fRu=s24DixonRight(RationalDixonZ2.basis(0,u)),fRU=s24DixonRight(RationalDixonZ2.U);
        Rational[][] sd=new Rational[128][128]; for(int i=0;i<128;i++) for(int j=0;j<128;j++) sd[i][j]=i==j?Rational.of(sg[i]):Rational.ZERO;
        RationalMatrix sigma=new RationalMatrix(sd);
        RationalMatrix sY=s26FactorY(sigma),sA=s26FactorA(sigma); int sType=sigmaId?0:(sY!=null?1:(sA!=null?2:-1));
        if(sType<0) throw MathFailure.undefined("twist is neither y (x) 1 nor 1 (x) a");
        boolean aOK=true,yOK=true,periodic=true; int degreewise=0; List<RationalMatrix> allY=new ArrayList<>(); int[] dimByParity={-1,-1}; int dim0=-1; boolean equal=true;
        int[] sp=new int[128]; Arrays.fill(sp,1);
        // exact memo: each DISTINCT twisted operator family is analysed once; every degree is still built and compared entrywise with the memo key
        Map<List<RationalMatrix>,Boolean> envMemo=new HashMap<>(); Map<List<RationalMatrix>,List<RationalMatrix>> commMemo=new HashMap<>(); Map<List<RationalMatrix>,Boolean> eqMemo=new HashMap<>();
        for(int g=0;g<window;g++) {
            List<RationalMatrix> aRed=new ArrayList<>(); for(RationalMatrix x:axA) { RationalMatrix a=s26FactorA(s28SignConj(sp,x)); if(a==null) aOK=false; else aRed.add(a); }
            if(aOK) { Boolean env=envMemo.get(aRed); if(env==null) { env=s24EnvelopeDimension(aRed,8)==64; envMemo.put(aRed,env); } if(!env) aOK=false; }
            RationalMatrix yu=s26FactorY(s28SignConj(sp,fRu)),yU=s26FactorY(s28SignConj(sp,fRU));
            if(yu==null || yU==null) { yOK=false; break; }
            List<RationalMatrix> key=Arrays.asList(yu,yU); List<RationalMatrix> cg=commMemo.get(key); if(cg==null) { cg=s26Commutant(key,16); commMemo.put(key,cg); } degreewise+=cg.size(); if(!allY.contains(yu)) allY.add(yu); if(!allY.contains(yU)) allY.add(yU);
            if(g==0) dim0=cg.size(); else { Boolean eqv=eqMemo.get(key); if(eqv==null) { eqv=cg.size()==dim0 && s26CommutantWithin(cg,Arrays.asList(s26FactorY(fRu),s26FactorY(fRU))).size()==dim0; eqMemo.put(key,eqv); } equal&=eqv; }
            int par=g%order; if(dimByParity[par]<0) dimByParity[par]=cg.size(); else periodic&=dimByParity[par]==cg.size();
            for(int i=0;i<128;i++) sp[i]*=sg[i]; }
        if(!yOK) throw MathFailure.undefined("a twisted (blk,o) operator is not of the form y (x) 1");
        List<RationalMatrix> right=s26Commutant(allY,16);
        List<RationalMatrix> two=right;
        if(window>=2 && sType==1) two=s26CommutantWithin(right,Collections.singletonList(sY));
        int k1=8,k2=0;
        List<RationalMatrix> su3=s24ColourDerivations(u),colour=new ArrayList<>();
        for(RationalMatrix d:su3) { Rational[][] m=new Rational[16][16]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
            for(int blk=0;blk<2;blk++) for(int o=0;o<8;o++) for(int o2=0;o2<8;o2++) m[blk*8+o2][blk*8+o]=d.get(o2,o); colour.add(new RationalMatrix(m)); }
        int colourSub=colour.size();
        if(mode==1) { RationalMatrix ry=s26FactorY(fRU),a=sY.multiply(ry),id=RationalMatrix.identity(16);
            k1=a.subtract(id).nullspace().size()/2; k2=a.add(id).nullspace().size()/2;
            colourSub=s26CommutantWithin(colour,Collections.singletonList(sY)).size(); }
        // colour lies in the two-sided commutant (computed membership, not assumed)
        boolean colIn=true; for(RationalMatrix c:colour) { for(RationalMatrix y:allY) colIn&=c.multiply(y).equals(y.multiply(c)); if(window>=2 && sType==1) colIn&=c.multiply(sY).equals(sY.multiply(c)); }
        int kmax=(mode==1 && window>=2)?Math.max(k1,k2):8;
        return new RationalMatrix(new Rational[][]{
            {Rational.of(dim0),flag(equal),Rational.of(degreewise),Rational.of(right.size()),Rational.of(two.size()),Rational.of(k1),Rational.of(k2),Rational.ZERO},
            {Rational.of(kmax),flag(kmax>=6),flag(colIn),Rational.of(colourSub),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO},
            {Rational.of(window),flag(sigmaAut),Rational.of(order),flag(aOK),flag(yOK),Rational.of(sType),flag(periodic),flag(window>=2)}});
    }
    /** s x s^-1 for the signed diagonal s = diag(sign); exact. */
    private static RationalMatrix s28SignConj(int[] sign,RationalMatrix x) {
        int n=x.rows(); Rational[][] m=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational v=x.get(i,j); m[i][j]=(v.signum()==0 || sign[i]*sign[j]>0)?v:v.negate(); }
        return new RationalMatrix(m); }
    /** Exact inertia (n+, n-, n0) of a Hermitian matrix over Q(i) by Hermitian congruence (symmetric Gaussian elimination with
     * diagonal or 2x2 off-diagonal pivot repair). */
    static int[] s27HermitianInertia(RationalComplex[][] h0) {
        int n=h0.length; RationalComplex[][] h=new RationalComplex[n][]; for(int i=0;i<n;i++) h[i]=h0[i].clone();
        RationalComplex Z=new RationalComplex(Rational.ZERO,Rational.ZERO);
        int pos=0,neg=0,zer=0; boolean[] done=new boolean[n];
        for(int step=0;step<n;step++) {
            int p=-1; for(int i=0;i<n;i++) if(!done[i] && h[i][i].real.signum()!=0) { p=i; break; }
            if(p<0) { int a=-1,b=-1; outer: for(int i=0;i<n;i++) if(!done[i]) for(int j=0;j<n;j++) if(!done[j] && j!=i && !(h[i][j].real.signum()==0 && h[i][j].imaginary.signum()==0)) { a=i; b=j; break outer; }
                if(a<0) { for(int i=0;i<n;i++) if(!done[i]) zer++; break; }
                // replace row/col a by a + lambda b, lambda in {1, i} chosen so that 2 Re(conj(lambda) h_ab) != 0
                RationalComplex lam=h[a][b].real.signum()!=0?new RationalComplex(Rational.ONE,Rational.ZERO):new RationalComplex(Rational.ZERO,Rational.ONE);
                for(int k=0;k<n;k++) h[a][k]=h[a][k].add(lam.conjugate().multiply(h[b][k]));
                for(int k=0;k<n;k++) h[k][a]=h[k][a].add(h[k][b].multiply(lam));
                p=a; }
            Rational d=h[p][p].real; if(d.signum()>0) pos++; else neg++; done[p]=true;
            RationalComplex[] col=new RationalComplex[n]; for(int i=0;i<n;i++) col[i]=new RationalComplex(h[i][p].real.divide(d),h[i][p].imaginary.divide(d));
            for(int i=0;i<n;i++) if(!done[i] && !(col[i].real.signum()==0 && col[i].imaginary.signum()==0))
                for(int kk=0;kk<n;kk++) if(!done[kk]) h[i][kk]=h[i][kk].subtract(col[i].multiply(h[p][kk]));
            for(int kk=0;kk<n;kk++) { h[p][kk]=Z; h[kk][p]=Z; }
        }
        return new int[]{pos,neg,zer};
    }
    /** Exact Gaussian-rational unit for link number k under a seed: roughness 0 -> rotated Pythagorean units (rough fields);
     * roughness r>=2 -> ((r^2-1)+-2ri)/(r^2+1) or 1 (smooth fields, angle about 2/r). */
    private static RationalComplex s27Unit(long seed,int k,int roughness) {
        long x=seed*1000003L+k*7919L+12345L; for(int s=0;s<3;s++) x=(1103515245L*x+12345L)&0x7fffffffL;
        int[][] py={{3,4,5},{5,12,13},{8,15,17},{7,24,25},{20,21,29}};
        if(roughness>=2) { int c=(int)((x>>8)%3); if(c==0) return new RationalComplex(Rational.ONE,Rational.ZERO);
            long r=roughness; Rational den=Rational.of(r*r+1); return new RationalComplex(Rational.of(r*r-1).divide(den),Rational.of(c==1?2*r:-2*r).divide(den)); }
        int[] t=py[(int)((x>>8)%5)]; RationalComplex z=new RationalComplex(Rational.of(t[0],t[2]),Rational.of(t[1],t[2]));
        switch((int)((x>>4)%4)) { case 0: return z; case 1: return z.conjugate(); case 2: return z.multiply(new RationalComplex(Rational.ZERO,Rational.ONE)); default: return z.negate(); }
    }
    /** T785.2 (P1/P4 shared CDT kernel, exact). Overlap index of the twisted Kaehler-Dirac (Euler-graded) operator on a closed triangulated surface with a
     * NON-D-commuting Wilson term. Input [surface (0 octahedron S^2, 1 torus L=3, 2 torus L=4), seed, roughness (0 rough Pythagorean links, r>=2 smooth
     * links of angle ~2/r, -1 trivial links), mass m>0 (rational), wilson (0: W=D^2 commutes with D; 1: W = d_A* d_A + d_A d_A*, the twisted Hodge Laplacian)].
     * d_A is the simplicial coboundary twisted by U(1) link variables (transport to the first vertex); D=d_A+d_A*, gamma=(-1)^deg,
     * H=gamma(iD+W-m) is Hermitian; index = (Tr gamma - sign H)/2 by exact Q(i) inertia.
     * Row: [index, chi(K)=Tr gamma, n+, n-, n0, [W,D]!=0, d_A^2!=0 (curvature present), simplices]. */
    public static RationalMatrix simplicialEulerOverlapIndexCertificate(int surface,long seed,int roughness,Rational mass,int wilson) {
        if(mass.signum()<=0) throw MathFailure.invalid("mass must be positive");
        if(wilson<0 || wilson>1) throw MathFailure.invalid("wilson 0 (D^2) or 1 (Hodge Laplacian)");
        if(roughness==1 || roughness<-1) throw MathFailure.invalid("roughness -1, 0 or >=2");
        List<int[]> tris=new ArrayList<>(); int V;
        if(surface==0) { V=6; for(int top=4;top<6;top++) for(int k=0;k<4;k++) { int[] t={top,k,(k+1)%4}; Arrays.sort(t); tris.add(t); } }
        else if(surface==1 || surface==2) { int L=surface==1?3:4; V=L*L;
            for(int x=0;x<L;x++) for(int y=0;y<L;y++) { int a=x*L+y,b=((x+1)%L)*L+y,c=((x+1)%L)*L+(y+1)%L,d=x*L+(y+1)%L;
                int[] t1={a,b,c},t2={a,c,d}; Arrays.sort(t1); Arrays.sort(t2); tris.add(t1); tris.add(t2); } }
        else throw MathFailure.invalid("surface 0 (octahedron), 1 (torus L=3) or 2 (torus L=4)");
        TreeSet<Long> es=new TreeSet<>(); for(int[] t:tris) for(int i=0;i<3;i++) for(int j=i+1;j<3;j++) es.add((long)t[i]*1000+t[j]);
        List<int[]> edges=new ArrayList<>(); for(long e:es) edges.add(new int[]{(int)(e/1000),(int)(e%1000)});
        Map<Long,RationalComplex> link=new HashMap<>(); int k=0;
        for(int[] e:edges) link.put((long)e[0]*1000+e[1],roughness==-1?new RationalComplex(Rational.ONE,Rational.ZERO):s27Unit(seed,k++,roughness));
        int nE=edges.size(),nF=tris.size(),N=V+nE+nF;
        RationalComplex Z=new RationalComplex(Rational.ZERO,Rational.ZERO),ONE=new RationalComplex(Rational.ONE,Rational.ZERO);
        RationalComplex[][] d=new RationalComplex[N][N]; for(RationalComplex[] row:d) Arrays.fill(row,Z);
        Map<Long,Integer> eix=new HashMap<>(); for(int i=0;i<nE;i++) eix.put((long)edges.get(i)[0]*1000+edges.get(i)[1],i);
        for(int i=0;i<nE;i++) { int a=edges.get(i)[0],b=edges.get(i)[1]; RationalComplex U=link.get((long)a*1000+b);
            // faces: omit a -> (b) transported to a: +? sign (-1)^0 for omitting vertex 0 gives face (b) with transport U_ab; omitting b gives face (a), sign -1
            d[V+i][b]=d[V+i][b].add(U); d[V+i][a]=d[V+i][a].subtract(ONE); }
        for(int f=0;f<nF;f++) { int[] t=tris.get(f); int a=t[0],b=t[1],c=t[2];
            RationalComplex Uab=link.get((long)a*1000+b);
            int bc=eix.get((long)b*1000+c),ac=eix.get((long)a*1000+c),ab=eix.get((long)a*1000+b);
            d[V+nE+f][V+bc]=d[V+nE+f][V+bc].add(Uab); d[V+nE+f][V+ac]=d[V+nE+f][V+ac].subtract(ONE); d[V+nE+f][V+ab]=d[V+nE+f][V+ab].add(ONE); }
        RationalComplex[][] ds=s27Adj(d),D=s27Add(d,ds);
        RationalComplex[][] W=wilson==0?s27Mul(D,D):s27Add(s27Mul(ds,d),s27Mul(d,ds));
        RationalComplex I=new RationalComplex(Rational.ZERO,Rational.ONE); int trG=V-nE+nF;
        RationalComplex[][] H=new RationalComplex[N][N];
        for(int i=0;i<N;i++) { int g=(i<V||i>=V+nE)?1:-1; for(int j=0;j<N;j++) { RationalComplex x=I.multiply(D[i][j]).add(W[i][j]); if(i==j) x=x.subtract(new RationalComplex(mass,Rational.ZERO)); H[i][j]=g==1?x:x.negate(); } }
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) if(!H[i][j].equals(H[j][i].conjugate())) throw MathFailure.undefined("H is not Hermitian");
        int[] in=s27HermitianInertia(H);
        boolean comm=!s27IsZero(s27Add(s27Mul(W,D),s27Neg(s27Mul(D,W)))),curv=!s27IsZero(s27Mul(d,d));
        Rational index=in[2]==0?Rational.of(trG-(in[0]-in[1]),2):Rational.ZERO;
        return new RationalMatrix(new Rational[][]{{index,Rational.of(trG),Rational.of(in[0]),Rational.of(in[1]),Rational.of(in[2]),flag(comm),flag(curv),Rational.of(N)}});
    }
    private static RationalComplex[][] s27Adj(RationalComplex[][] a) { int n=a.length; RationalComplex[][] r=new RationalComplex[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[j][i].conjugate(); return r; }
    private static RationalComplex[][] s27Add(RationalComplex[][] a,RationalComplex[][] b) { int n=a.length; RationalComplex[][] r=new RationalComplex[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].add(b[i][j]); return r; }
    private static RationalComplex[][] s27Neg(RationalComplex[][] a) { int n=a.length; RationalComplex[][] r=new RationalComplex[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].negate(); return r; }
    private static boolean s27IsZero(RationalComplex[][] a) { for(RationalComplex[] row:a) for(RationalComplex x:row) if(x.real.signum()!=0||x.imaginary.signum()!=0) return false; return true; }
    private static RationalComplex[][] s27Mul(RationalComplex[][] a,RationalComplex[][] b) { int n=a.length; RationalComplex Z=new RationalComplex(Rational.ZERO,Rational.ZERO); RationalComplex[][] r=new RationalComplex[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=Z;
        for(int i=0;i<n;i++) for(int k=0;k<n;k++) { RationalComplex x=a[i][k]; if(x.real.signum()==0&&x.imaginary.signum()==0) continue; for(int j=0;j<n;j++) { RationalComplex y=b[k][j]; if(y.real.signum()==0&&y.imaginary.signum()==0) continue; r[i][j]=r[i][j].add(x.multiply(y)); } }
        return r; }
    /** T820 (P1/P4 shared CDT geometry; crystallography-assisted finite-group method). Local symmetry of a CDT 4-simplex at vertex v: the group Aut_v of
     * permutations of the four other vertices preserving the slice labels and the edge-vector Gram G (cdt-simplex-vertex-gram), acting on E_v by permuting
     * the edge basis. Input [kind 41|32, vertex 0..4, t^2]. Row 0: [|Aut_v|, dim E_v^Aut, dim of Aut-invariant symmetric bilinear forms on E_v,
     * invariant line is G-orthogonal to all same-slice edge differences (slice normal; 1 if dim E_v^Aut = 1 and true), G(w,w) of the invariant w = sum of edges
     * in the 1-dim case (else 0), number of Aut orbits on the edges, 0, 0]; row 1: dims of Aut-invariants in Lambda^k(E_v), k=0..4, then total, 0, 0.
     * The group acts trivially on the octonion factor of F_v = Lambda*(E_v) (x) O, so it cannot distinguish octonion (colour) sectors. */
    public static RationalMatrix cdtSimplexLocalSymmetryCertificate(int kind,int v,Rational t2) {
        RationalMatrix g=cdtSimplexVertexGram(kind,v,t2);
        int[] slice=kind==41?new int[]{0,0,0,0,1}:new int[]{0,0,0,1,1}; int[] o=new int[4]; for(int w=0,k=0;w<5;w++) if(w!=v) o[k++]=w;
        List<int[]> aut=new ArrayList<>();
        for(int[] p:s24Perms4()) { boolean ok=true; for(int a=0;a<4;a++) { ok&=slice[o[p[a]]]==slice[o[a]]; for(int b=0;b<4;b++) ok&=g.get(p[a],p[b]).equals(g.get(a,b)); } if(ok) aut.add(p); }
        // invariant vectors in E_v: fixed by all permutation matrices
        List<Rational[]> rows=new ArrayList<>();
        for(int[] p:aut) for(int a=0;a<4;a++) { Rational[] r=new Rational[4]; Arrays.fill(r,Rational.ZERO); r[p[a]]=r[p[a]].add(Rational.ONE); r[a]=r[a].subtract(Rational.ONE); rows.add(r); }
        List<RationalVector> inv=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();
        // invariant symmetric forms: B(p x, p y)=B(x,y); unknowns B_ab (a<=b)
        int[][] pairIdx=new int[4][4]; int m=0; for(int a=0;a<4;a++) for(int b=a;b<4;b++) { pairIdx[a][b]=m; pairIdx[b][a]=m; m++; }
        List<Rational[]> frows=new ArrayList<>();
        for(int[] p:aut) for(int a=0;a<4;a++) for(int b=a;b<4;b++) { Rational[] r=new Rational[m]; Arrays.fill(r,Rational.ZERO); r[pairIdx[p[a]][p[b]]]=r[pairIdx[p[a]][p[b]]].add(Rational.ONE); r[pairIdx[a][b]]=r[pairIdx[a][b]].subtract(Rational.ONE); frows.add(r); }
        int forms=new RationalMatrix(frows.toArray(new Rational[0][])).nullspace().size();
        boolean normal=false; Rational gww=Rational.ZERO;
        if(inv.size()==1) { RationalVector w=inv.get(0); normal=true; Rational[] gw=new Rational[4];
            for(int a=0;a<4;a++) { Rational s=Rational.ZERO; for(int b=0;b<4;b++) s=s.add(g.get(a,b).multiply(w.get(b))); gw[a]=s; }
            for(int a=0;a<4;a++) for(int b=0;b<4;b++) if(slice[o[a]]==slice[o[b]]) normal&=gw[a].equals(gw[b]);
            Rational sc=w.get(0); Rational q=Rational.ZERO; for(int a=0;a<4;a++) q=q.add(w.get(a).multiply(gw[a])); gww=sc.signum()==0?Rational.ZERO:q.divide(sc.multiply(sc)); }
        Set<Integer> seen=new HashSet<>(); int orbits=0; for(int a=0;a<4;a++) { if(seen.contains(a)) continue; orbits++; for(int[] p:aut) seen.add(p[a]); }
        // invariants on Lambda^k: basis subsets S of {0..3}; p maps e_S to sign * e_{p(S)}
        int[] lam=new int[5]; int total=0;
        for(int k=0;k<=4;k++) { List<Integer> subs=new ArrayList<>(); for(int s=0;s<16;s++) if(Integer.bitCount(s)==k) subs.add(s);
            List<Rational[]> lr=new ArrayList<>();
            for(int[] p:aut) for(int si=0;si<subs.size();si++) { int s=subs.get(si); int[] el=new int[k]; int c=0; for(int a=0;a<4;a++) if((s&(1<<a))!=0) el[c++]=p[a];
                int sign=1; for(int i=0;i<k;i++) for(int j=i+1;j<k;j++) if(el[i]>el[j]) sign=-sign; int img=0; for(int x:el) img|=1<<x;
                Rational[] r=new Rational[subs.size()]; Arrays.fill(r,Rational.ZERO); int ti=subs.indexOf(img); r[ti]=r[ti].add(Rational.of(sign)); r[si]=r[si].subtract(Rational.ONE); lr.add(r); }
            lam[k]=lr.isEmpty()?subs.size():new RationalMatrix(lr.toArray(new Rational[0][])).nullspace().size(); total+=lam[k]; }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(aut.size()),Rational.of(inv.size()),Rational.of(forms),flag(normal),gww,Rational.of(orbits),Rational.ZERO,Rational.ZERO},
            {Rational.of(lam[0]),Rational.of(lam[1]),Rational.of(lam[2]),Rational.of(lam[3]),Rational.of(lam[4]),Rational.of(total),Rational.ZERO,Rational.ZERO}});
    }
    // ===================== Session 28 (T826, T836-T839, T842, P4 alpha-compatibility) =====================
    /** Octonion rational square root helper: returns r>0 with r^2 = q or null. */
    private static Rational s28Sqrt(Rational q) {
        if(q.signum()<0) return null; java.math.BigInteger n=q.numerator(),d=q.denominator();
        java.math.BigInteger rn=s28Isqrt(n),rd=s28Isqrt(d); if(!rn.multiply(rn).equals(n) || !rd.multiply(rd).equals(d)) return null;
        return Rational.of(rn).divide(Rational.of(rd)); }
    private static java.math.BigInteger s28Isqrt(java.math.BigInteger n) { if(n.signum()==0) return n; java.math.BigInteger x=java.math.BigInteger.ONE.shiftLeft(n.bitLength()/2+1);
        while(true) { java.math.BigInteger y=x.add(n.divide(x)).shiftRight(1); if(y.compareTo(x)>=0) return x; x=y; } }
    /** The order-3 octonion map g_{u'} = P_line - (1/2) P_W + (1/(2r)) L_{u'} P_W, line = span(1,u'), |u'|^2 = 3 r^2 (8x8 on coordinates).
     * It equals the central element omega = exp(2 pi L_u/3) of SU(3)_u, u = u'/|u'|, written with rational entries. */
    static RationalMatrix s28OrderThree(RationalVector imag) {
        if(imag.dimension()!=7) throw MathFailure.invalid("7 imaginary octonion coordinates required");
        Rational n2=Rational.ZERO; for(int i=0;i<7;i++) n2=n2.add(imag.get(i).multiply(imag.get(i)));
        if(n2.signum()==0) throw MathFailure.invalid("u' must be nonzero");
        Rational r=s28Sqrt(n2.divide(Rational.of(3))); if(r==null) throw MathFailure.invalid("|u'|^2 must be 3 r^2 with r rational (e.g. e1+e2+e3)");
        Rational[] uc=new Rational[8]; uc[0]=Rational.ZERO; for(int i=0;i<7;i++) uc[i+1]=imag.get(i); RationalOctonion up=new RationalOctonion(uc);
        Rational[][] g=new Rational[8][8];
        for(int c=0;c<8;c++) { Rational[] e=new Rational[8]; Arrays.fill(e,Rational.ZERO); e[c]=Rational.ONE;
            Rational dot=Rational.ZERO; for(int i=1;i<8;i++) dot=dot.add(e[i].multiply(uc[i]));
            Rational[] line=new Rational[8]; for(int i=0;i<8;i++) line[i]=(i==0?e[0]:Rational.ZERO).add(uc[i].multiply(dot).divide(n2));
            Rational[] w=new Rational[8]; for(int i=0;i<8;i++) w[i]=e[i].subtract(line[i]);
            RationalOctonion lw=up.multiply(new RationalOctonion(w));
            for(int i=0;i<8;i++) g[i][c]=line[i].subtract(w[i].divide(Rational.of(2))).add(lw.coordinate(i).divide(r.multiply(Rational.of(2)))); }
        return new RationalMatrix(g); }
    /** g is an automorphism of the octonion product on all 64 basis pairs (exact). */
    private static boolean s28OctAut(RationalMatrix g) {
        RationalOctonion[] ge=new RationalOctonion[8]; for(int c=0;c<8;c++) { Rational[] v=new Rational[8]; for(int i=0;i<8;i++) v[i]=g.get(i,c); ge[c]=new RationalOctonion(v); }
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { Rational[] ea=new Rational[8],eb=new Rational[8]; Arrays.fill(ea,Rational.ZERO); Arrays.fill(eb,Rational.ZERO); ea[a]=Rational.ONE; eb[b]=Rational.ONE;
            RationalOctonion p=new RationalOctonion(ea).multiply(new RationalOctonion(eb)); Rational[] gp=new Rational[8];
            for(int i=0;i<8;i++) { Rational s=Rational.ZERO; for(int k=0;k<8;k++) s=s.add(g.get(i,k).multiply(p.coordinate(k))); gp[i]=s; }
            if(!new RationalOctonion(gp).equals(ge[a].multiply(ge[b]))) return false; }
        return true; }
    /** Elements of span(basis) commuting with every matrix in gs. */
    private static List<RationalMatrix> s28CentraliserIn(List<RationalMatrix> basis,List<RationalMatrix> gs) { return s26CommutantWithin(basis,gs); }
    private static int s28FixedDim(List<RationalMatrix> gs,int n) {
        List<Rational[]> rows=new ArrayList<>(); RationalMatrix id=RationalMatrix.identity(n);
        for(RationalMatrix g:gs) { RationalMatrix d=g.subtract(id); for(int i=0;i<n;i++) { Rational[] row=new Rational[n]; for(int j=0;j<n;j++) row[j]=d.get(i,j); rows.add(row); } }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size(); }
    private static RationalMatrix s28Diag(int... s) { Rational[][] m=new Rational[s.length][s.length]; for(int i=0;i<s.length;i++) for(int j=0;j<s.length;j++) m[i][j]=i==j?Rational.of(s[i]):Rational.ZERO; return new RationalMatrix(m); }
    /** T836/T837/T839 (DA/O ONLY, P1/P2/P3 fibre level). Defect-holonomy centraliser certificate on the actual octonion product.
     * Input: 14 rationals = u' (7 imaginary coordinates, |u'|^2 = 3 r^2, r rational) and v' (7 coordinates; all zero = no second holonomy).
     * A holonomy element h in Aut(O)=G2 leaves the residual (derivation-type) gauge algebra c(h) = {D in Der O : h D h^-1 = D}.
     * Rows:
     * 0: [g_u' automorphism (64 basis pairs), g^3 = 1, g != 1, dim Fix_O(g), Fix_O(g) = span(1,u'), dim c(g), c(g) = stab(u') = su3_u (as subspaces), dim Der O];
     * 1: [g_{-u'} = g_{u'}^-1 (orientation of the 3-cycle selects the sign of u), g != g^-1, the comparison order-3 automorphism i->j->k, il->jl->kl
     *     (RationalOctonion.orderThreeAutomorphism) is an automorphism, its Fix_O dim, its centraliser dim, the involution a+bl -> a-bl is an automorphism,
     *     its Fix_O dim, its centraliser dim];
     * 2: [v' supplied, g_v' automorphism, g_u' g_v' = g_v' g_u', dim centraliser of <g_u',g_v'>, dim Fix_O<g_u',g_v'>, centraliser still equals su3_u,
     *     dim centre of c(g_u') (0: no abelian factor), dim centraliser of su3_u in Der O (0)];
     * 3: [C (x) H (x) O derivation level: dim so(3)=Der H, dim centraliser in Der H of the rational quarter-turn j->k->-j, max centraliser dim of a
     *     holonomy pair (g_O, g_H) with g_O != 1 (= dim c(g) + 3), dim centre of that maximal algebra (0), Der C = 0, the geometric (rho (x) 1)
     *     holonomy centraliser = all of Der O (14), 0, 0].
     * The coupling of geometric holonomy into Aut(O) is an INPUT (axiom A_hol); the native CDT local groups act as rho (x) 1 (T820), whose centraliser is all of g2. */
    public static RationalMatrix octonionDefectHolonomyCentraliserCertificate(RationalVector in) {
        if(in.dimension()!=14) throw MathFailure.invalid("Supply u' (7 imaginary coordinates) and v' (7 coordinates, zeros for none)");
        Rational[] ua=new Rational[7],va=new Rational[7]; boolean vz=true; for(int i=0;i<7;i++) { ua[i]=in.get(i); va[i]=in.get(7+i); vz&=va[i].signum()==0; }
        RationalMatrix g=s28OrderThree(new RationalVector(ua)),id=RationalMatrix.identity(8);
        List<RationalMatrix> g2=octonionDerivations();
        boolean aut=s28OctAut(g); RationalMatrix g2m=g.multiply(g),g3=g2m.multiply(g);
        int fix=s28FixedDim(Collections.singletonList(g),8);
        Rational[] uc=new Rational[8]; uc[0]=Rational.ZERO; for(int i=0;i<7;i++) uc[i+1]=ua[i];
        RationalVector uvec=new RationalVector(uc),one=unitVector(8,0);
        boolean fixLine=fix==2 && g.multiply(uvec).equals(uvec) && g.multiply(one).equals(one);
        List<RationalMatrix> cg=s28CentraliserIn(g2,Collections.singletonList(g));
        // stabiliser of u' in Der O
        Rational[][] eq=new Rational[8][g2.size()]; for(int i=0;i<8;i++) for(int a=0;a<g2.size();a++) { Rational s=Rational.ZERO; for(int k=0;k<8;k++) s=s.add(g2.get(a).get(i,k).multiply(uc[k])); eq[i][a]=s; }
        List<RationalMatrix> stab=new ArrayList<>(); for(RationalVector x:new RationalMatrix(eq).nullspace()) stab.add(s25Combine(g2,x));
        List<RationalVector> both=new ArrayList<>(),cf=new ArrayList<>(),sf=new ArrayList<>(); for(RationalMatrix x:cg) { both.add(s24Flat(x)); cf.add(s24Flat(x)); } for(RationalMatrix x:stab) { both.add(s24Flat(x)); sf.add(s24Flat(x)); }
        boolean cEqStab=cg.size()==stab.size() && rankOf(both,null)==cg.size() && rankOf(cf,null)==cg.size();
        // orientation
        Rational[] nu=new Rational[7]; for(int i=0;i<7;i++) nu[i]=ua[i].negate(); RationalMatrix gm=s28OrderThree(new RationalVector(nu));
        boolean orient=gm.equals(g2m), distinct=!g.equals(g2m);
        // comparison automorphisms
        Rational[][] c3=new Rational[8][8]; for(int c=0;c<8;c++) { Rational[] e=new Rational[8]; Arrays.fill(e,Rational.ZERO); e[c]=Rational.ONE; RationalOctonion im=new RationalOctonion(e).orderThreeAutomorphism(); for(int i=0;i<8;i++) c3[i][c]=im.coordinate(i); }
        RationalMatrix b3=new RationalMatrix(c3); RationalMatrix inv=s28Diag(1,1,1,1,-1,-1,-1,-1);
        boolean b3a=s28OctAut(b3),inva=s28OctAut(inv);
        int b3f=s28FixedDim(Collections.singletonList(b3),8),b3c=s28CentraliserIn(g2,Collections.singletonList(b3)).size();
        int invf=s28FixedDim(Collections.singletonList(inv),8),invc=s28CentraliserIn(g2,Collections.singletonList(inv)).size();
        Rational[] row2=new Rational[8]; Arrays.fill(row2,Rational.ZERO);
        List<RationalMatrix> centre=s26CommutantWithin(cg,cg); List<RationalMatrix> cOfSu3=s26CommutantWithin(g2,stab);
        if(!vz) { RationalMatrix h=s28OrderThree(new RationalVector(va)); boolean ha=s28OctAut(h); boolean comm=g.multiply(h).equals(h.multiply(g));
            List<RationalMatrix> cgh=s28CentraliserIn(g2,Arrays.asList(g,h)); int fgh=s28FixedDim(Arrays.asList(g,h),8);
            row2=new Rational[]{Rational.ONE,flag(ha),flag(comm),Rational.of(cgh.size()),Rational.of(fgh),flag(cgh.size()==stab.size()),Rational.of(centre.size()),Rational.of(cOfSu3.size())}; }
        else { row2[6]=Rational.of(centre.size()); row2[7]=Rational.of(cOfSu3.size()); }
        // quaternion derivations so(3) acting on Im H (3x3 antisymmetric) and the quarter turn about i
        List<RationalMatrix> so3=new ArrayList<>(); for(int a=0;a<3;a++) for(int b=a+1;b<3;b++) { Rational[][] m=new Rational[3][3]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO); m[a][b]=Rational.ONE; m[b][a]=Rational.of(-1); so3.add(new RationalMatrix(m)); }
        RationalMatrix quarter=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.of(-1)},{Rational.ZERO,Rational.ONE,Rational.ZERO}});
        int cq=s28CentraliserIn(so3,Collections.singletonList(quarter)).size();
        return new RationalMatrix(new Rational[][]{
            {flag(aut),flag(g3.equals(id)),flag(!g.equals(id)),Rational.of(fix),flag(fixLine),Rational.of(cg.size()),flag(cEqStab),Rational.of(g2.size())},
            {flag(orient),flag(distinct),flag(b3a),Rational.of(b3f),Rational.of(b3c),flag(inva),Rational.of(invf),Rational.of(invc)},
            row2,
            {Rational.of(so3.size()),Rational.of(cq),Rational.of(cg.size()+so3.size()),Rational.of(centre.size()),Rational.ZERO,Rational.of(g2.size()),Rational.ZERO,Rational.ZERO}});
    }
    /** T837/T839 (Two-Tier ONLY, actual RationalDixonZ2 product table). Can the order-3 colour holonomy g_{u'} act coefficientwise on the Dixon algebra?
     * Input: 7 imaginary coordinates u' (|u'|^2 = 3 r^2). G = 1_C (x) 1_H (x) g on both Z2 blocks. Rows:
     * 0: [u' alpha-homogeneous (+1 even, -1 odd, 0 mixed), g alpha = alpha g, alpha g alpha = g^-1, G is an automorphism of the actual Dixon product,
     *     the block-twisted map G' = g on block 0, alpha g alpha on block 1 is an automorphism, dim Der O commuting with alpha (6 = so(4)),
     *     dim of c(g) commuting with alpha, dim of c(g) commuting with alpha g alpha];
     * 1: [real dim of the fixed space of G on D (128-dim), real dim fixed by G', 0,0,0,0,0,0]. */
    public static RationalMatrix dixonDefectHolonomyAlphaCertificate(RationalVector imag) {
        RationalMatrix g=s28OrderThree(imag); RationalMatrix al=s28Diag(1,1,1,1,-1,-1,-1,-1);
        boolean even=true,odd=true; for(int i=0;i<7;i++) { if(imag.get(i).signum()!=0) { if(i+1>=4) even=false; else odd=false; } }
        int hom=even?1:(odd?-1:0);
        RationalMatrix ag=al.multiply(g).multiply(al),gi=g.multiply(g);
        boolean comm=ag.equals(g),invert=ag.equals(gi);
        int[][] t=s27ProductTable();
        boolean autG=s28DixonBlockAut(t,g,g),autG2=s28DixonBlockAut(t,g,ag);
        List<RationalMatrix> g2=octonionDerivations(); List<RationalMatrix> g2a=s26CommutantWithin(g2,Collections.singletonList(al));
        List<RationalMatrix> cg=s28CentraliserIn(g2,Collections.singletonList(g));
        int cga=s26CommutantWithin(cg,Collections.singletonList(al)).size(),cgb=s26CommutantWithin(cg,Collections.singletonList(ag)).size();
        int f1=s28DixonFixed(g,g),f2=s28DixonFixed(g,ag);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(hom),flag(comm),flag(invert),flag(autG),flag(autG2),Rational.of(g2a.size()),Rational.of(cga),Rational.of(cgb)},
            {Rational.of(f1),Rational.of(f2),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** Real 128x128 matrix of the coefficientwise map: octonion index acted on by g0 on block 0 and g1 on block 1. */
    private static Rational[][] s28DixonLift(RationalMatrix g0,RationalMatrix g1) {
        Rational[][] m=new Rational[128][128]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        for(int b=0;b<2;b++) { RationalMatrix g=b==0?g0:g1; for(int q=0;q<4;q++) for(int p=0;p<2;p++) for(int o=0;o<8;o++) for(int o2=0;o2<8;o2++) m[s27Real(b,q,o2,p)][s27Real(b,q,o,p)]=g.get(o2,o); }
        return m; }
    private static boolean s28DixonBlockAut(int[][] t,RationalMatrix g0,RationalMatrix g1) {
        Rational[][] m=s28DixonLift(g0,g1);
        for(int a=0;a<128;a++) for(int c=0;c<128;c++) {
            Rational[] lhs=new Rational[128],rhs=new Rational[128]; Arrays.fill(lhs,Rational.ZERO); Arrays.fill(rhs,Rational.ZERO);
            int ac=t[a][c]; int k=Math.abs(ac)-1; for(int i=0;i<128;i++) if(m[i][k].signum()!=0) lhs[i]=lhs[i].add(Integer.signum(ac)>0?m[i][k]:m[i][k].negate());
            for(int a2=0;a2<128;a2++) { Rational x=m[a2][a]; if(x.signum()==0) continue; for(int c2=0;c2<128;c2++) { Rational y=m[c2][c]; if(y.signum()==0) continue;
                int pr=t[a2][c2]; int kk=Math.abs(pr)-1; Rational v=x.multiply(y); rhs[kk]=pr>0?rhs[kk].add(v):rhs[kk].subtract(v); } }
            for(int i=0;i<128;i++) if(!lhs[i].equals(rhs[i])) return false; }
        return true; }
    private static int s28DixonFixed(RationalMatrix g0,RationalMatrix g1) {
        Rational[][] m=s28DixonLift(g0,g1); for(int i=0;i<128;i++) m[i][i]=m[i][i].subtract(Rational.ONE); return new RationalMatrix(m).nullspace().size(); }
    /** T842/T827 (shared CDT/fold kernel; CCDR v7.10 section 3.7 oriented fold). Exact index of the oriented fold operator.
     * Input [L (interval links, 1..48), eps1 (+1|-1), eps2 (0 none | +1 | -1; second fold, then L<=10), walls k (0..L), seed].
     * Fold operator d_m : R^{L+1} -> R^L, (d_m psi)_i = psi_{i+1} - c_i psi_i with c_i = (1+m_i)/(1-m_i) style positive rationals whose
     * sign pattern of (c_i - 1) changes k times (domain walls); orientation eps=+1 uses d_m (absolute/Neumann end), eps=-1 uses d_m^T (relative/Dirichlet end).
     * Two folds: graded product [[a (x) 1, -1 (x) b^T],[1 (x) b, a^T (x) 1]] from (A0 B0 + A1 B1) to (A1 B0 + A0 B1).
     * Row: [index fold 1, dim ker, dim coker, index fold 2 (0 if none), index of the (product) operator, predicted eps1 (or eps1*eps2), walls realised, L]. */
    public static RationalMatrix orientedFoldChiralIndexCertificate(int L,int e1,int e2,int walls,long seed) {
        if(L<1 || L>48) throw MathFailure.invalid("L must be 1..48");
        if(e1!=1 && e1!=-1) throw MathFailure.invalid("eps1 must be +1 or -1"); if(e2<-1 || e2>1) throw MathFailure.invalid("eps2 must be -1, 0 or +1");
        if(e2!=0 && L>10) throw MathFailure.invalid("two folds need L<=10"); if(walls<0 || walls>L) throw MathFailure.invalid("walls 0..L");
        RationalMatrix a=s28FoldOp(L,e1,walls,seed); int ra=a.rank(); int kerA=a.columns()-ra,cokA=a.rows()-ra;
        int indB=0,ind=kerA-cokA,pred=e1;
        int realised=0; { Rational[] c=s28FoldCoeffs(L,walls,seed); for(int i=1;i<L;i++) if((c[i].compareTo(Rational.ONE)>0)!=(c[i-1].compareTo(Rational.ONE)>0)) realised++; }
        if(e2!=0) { RationalMatrix b=s28FoldOp(L,e2,walls,seed+17); int rb=b.rank(); indB=(b.columns()-rb)-(b.rows()-rb);
            // a: A0 -> A1 (cols A0, rows A1); b: B0 -> B1
            int a0=a.columns(),a1=a.rows(),b0=b.columns(),b1=b.rows();
            int dom=a0*b0+a1*b1,cod=a1*b0+a0*b1; Rational[][] m=new Rational[cod][dom]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
            // a (x) 1 : A0 B0 -> A1 B0
            for(int i=0;i<a1;i++) for(int j=0;j<a0;j++) if(a.get(i,j).signum()!=0) for(int s=0;s<b0;s++) m[i*b0+s][j*b0+s]=a.get(i,j);
            // -1 (x) b^T : A1 B1 -> A1 B0
            for(int i=0;i<a1;i++) for(int s=0;s<b0;s++) for(int t2=0;t2<b1;t2++) if(b.get(t2,s).signum()!=0) m[i*b0+s][a0*b0+i*b1+t2]=b.get(t2,s).negate();
            // 1 (x) b : A0 B0 -> A0 B1
            for(int j=0;j<a0;j++) for(int t2=0;t2<b1;t2++) for(int s=0;s<b0;s++) if(b.get(t2,s).signum()!=0) m[a1*b0+j*b1+t2][j*b0+s]=b.get(t2,s);
            // a^T (x) 1 : A1 B1 -> A0 B1
            for(int j=0;j<a0;j++) for(int i=0;i<a1;i++) if(a.get(i,j).signum()!=0) for(int t2=0;t2<b1;t2++) m[a1*b0+j*b1+t2][a0*b0+i*b1+t2]=a.get(i,j);
            RationalMatrix p=new RationalMatrix(m); int rp=p.rank(); ind=(dom-rp)-(cod-rp); pred=e1*e2; }
        return new RationalMatrix(new Rational[][]{{Rational.of(kerA-cokA),Rational.of(kerA),Rational.of(cokA),Rational.of(indB),Rational.of(ind),Rational.of(pred),Rational.of(realised),Rational.of(L)}});
    }
    private static Rational[] s28FoldCoeffs(int L,int walls,long seed) {
        Rational[] c=new Rational[L]; long x=seed*2654435761L+97L; boolean up=true; int placed=0;
        for(int i=0;i<L;i++) { if(walls>0 && i>0 && placed<walls && i==(int)((long)(placed+1)*L/(walls+1))) { up=!up; placed++; }
            x=(6364136223846793005L*x+1442695040888963407L); int r=(int)((x>>>33)%5)+1; Rational v=Rational.of(r+1,1).divide(Rational.of(r)); c[i]=up?v:Rational.ONE.divide(v); }
        return c; }
    private static RationalMatrix s28FoldOp(int L,int eps,int walls,long seed) {
        Rational[] c=s28FoldCoeffs(L,walls,seed); Rational[][] d=new Rational[L][L+1]; for(Rational[] row:d) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<L;i++) { d[i][i+1]=Rational.ONE; d[i][i]=c[i].negate(); }
        RationalMatrix m=new RationalMatrix(d); return eps>0?m:m.transpose(); }
    /** T826 (CST, P2/P5). Naturality of a link-built Lorentzian fibre at an element x of a finite causal set (n<=8).
     * Input [n, x, a1, b1, a2, b2, ...]: covering relations a_i -< b_i (links) of a finite poset on 0..n-1.
     * Computes: transitive closure (acyclicity checked), L+(x), L-(x), Stab(x) = order automorphisms fixing x (all permutations enumerated), orbits on
     * L = L+ u L-, orbitals (= dim of the Stab-commutant on R^L), Stab-invariant symmetric bilinear forms on R^L. If every orbit is 2-transitive and
     * dim commutant = m^2 + #(orbits of size >= 2) (m = #orbits), R^L = R^m (trivial) + (+)_O std_O with pairwise non-isomorphic absolutely irreducible std_O,
     * so the Stab-invariant subspaces have dims w + sum_{O in S}(|O|-1), 0 <= w <= m.
     * Rows: [n, |L+|, |L-|, |Stab(x)|, #orbits m, commutant dim, structure theorem applies, a natural (Stab-invariant) 4-dim subspace of R^L exists];
     *       [dim invariant symmetric forms, invariant dims 1..7 achievable as flags (7 entries)]. */
    public static RationalMatrix cstLinkFibreNaturalityCertificate(RationalVector in) {
        if(in.dimension()<2 || in.dimension()%2!=0) throw MathFailure.invalid("Supply [n, x, a1, b1, ...]");
        int n=s28Int(in.get(0)),x=s28Int(in.get(1)); if(n<1 || n>8) throw MathFailure.invalid("n must be 1..8"); if(x<0 || x>=n) throw MathFailure.invalid("x out of range");
        boolean[][] lt=new boolean[n][n];
        for(int k=2;k<in.dimension();k+=2) { int a=s28Int(in.get(k)),b=s28Int(in.get(k+1)); if(a<0||a>=n||b<0||b>=n||a==b) throw MathFailure.invalid("bad relation"); lt[a][b]=true; }
        for(int k=0;k<n;k++) for(int i=0;i<n;i++) if(lt[i][k]) for(int j=0;j<n;j++) if(lt[k][j]) lt[i][j]=true;
        for(int i=0;i<n;i++) if(lt[i][i]) throw MathFailure.invalid("relations contain a cycle");
        boolean[][] link=new boolean[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(lt[i][j]) { boolean cov=true; for(int k=0;k<n;k++) if(lt[i][k]&&lt[k][j]) cov=false; link[i][j]=cov; }
        List<Integer> L=new ArrayList<>(); int lp=0,lm=0; for(int y=0;y<n;y++) if(link[x][y]) { L.add(y); lp++; } for(int y=0;y<n;y++) if(link[y][x]) { L.add(y); lm++; }
        // stabiliser
        List<int[]> stab=new ArrayList<>(); int[] perm=new int[n]; for(int i=0;i<n;i++) perm[i]=i;
        do { if(perm[x]!=x) continue; boolean ok=true; for(int i=0;i<n && ok;i++) for(int j=0;j<n && ok;j++) ok=lt[i][j]==lt[perm[i]][perm[j]]; if(ok) stab.add(perm.clone()); } while(s28NextPerm(perm));
        int l=L.size(); int[] pos=new int[n]; Arrays.fill(pos,-1); for(int i=0;i<l;i++) pos[L.get(i)]=i;
        // orbits on L
        int[] orb=new int[l]; Arrays.fill(orb,-1); int m=0; List<List<Integer>> orbits=new ArrayList<>();
        for(int i=0;i<l;i++) if(orb[i]<0) { List<Integer> o=new ArrayList<>(); for(int[] p:stab) { int j=pos[p[L.get(i)]]; if(orb[j]<0) { orb[j]=m; o.add(j); } } orbits.add(o); m++; }
        // orbitals on L x L and on unordered pairs
        int[][] lab=new int[l][l]; for(int[] row:lab) Arrays.fill(row,-1); int orbitals=0;
        for(int i=0;i<l;i++) for(int j=0;j<l;j++) if(lab[i][j]<0) { for(int[] p:stab) lab[pos[p[L.get(i)]]][pos[p[L.get(j)]]]=orbitals; orbitals++; }
        Set<String> sym=new HashSet<>(); for(int i=0;i<l;i++) for(int j=i;j<l;j++) { int a=lab[i][j],b=lab[j][i]; sym.add(Math.min(a,b)+":"+Math.max(a,b)); }
        boolean twoTrans=true; int big=0; for(List<Integer> o:orbits) { if(o.size()>=2) { big++; Set<Integer> labs=new HashSet<>(); for(int i:o) for(int j:o) labs.add(lab[i][j]); twoTrans&=labs.size()==2; } }
        boolean theorem=twoTrans && orbitals==m*m+big;
        boolean[] ach=new boolean[64]; if(theorem) { List<Integer> std=new ArrayList<>(); for(List<Integer> o:orbits) if(o.size()>=2) std.add(o.size()-1);
            for(int mask=0;mask<(1<<std.size());mask++) { int s=0; for(int b=0;b<std.size();b++) if((mask>>b&1)==1) s+=std.get(b); for(int w=0;w<=m;w++) if(s+w<64) ach[s+w]=true; } }
        Rational[] r1=new Rational[8]; r1[0]=Rational.of(sym.size()); for(int d=1;d<=7;d++) r1[d]=flag(theorem && ach[d]);
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(lp),Rational.of(lm),Rational.of(stab.size()),Rational.of(m),Rational.of(orbitals),flag(theorem),flag(theorem && ach[4])},r1});
    }
    private static int s28Int(Rational x) { if(!x.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("integer entry required"); return x.numerator().intValueExact(); }
    private static boolean s28NextPerm(int[] p) { int i=p.length-2; while(i>=0 && p[i]>=p[i+1]) i--; if(i<0) return false; int j=p.length-1; while(p[j]<=p[i]) j--; int t=p[i]; p[i]=p[j]; p[j]=t;
        for(int a=i+1,b=p.length-1;a<b;a++,b--) { t=p[a]; p[a]=p[b]; p[b]=t; } return true; }
    // ===================== Session 29 (T848 A_hol, T849 fibre-sensitive functional, T851) =====================
    /** The SO(4) subgroup of G2: (a,b) -> (p a pbar, q b pbar)/N on O = H + H l (RationalOctonion coordinates 0..3 and 4..7), |p|^2 = |q|^2 = N. */
    static RationalMatrix s29Sp1Pair(RationalQuaternion p,RationalQuaternion q) {
        Rational n=p.normSquared(); if(n.signum()==0 || !n.equals(q.normSquared())) throw MathFailure.invalid("p and q must be nonzero with equal norms");
        Rational inv=Rational.ONE.divide(n); Rational[][] m=new Rational[8][8];
        for(int c=0;c<8;c++) { Rational[] e=new Rational[8]; Arrays.fill(e,Rational.ZERO); e[c]=Rational.ONE;
            RationalQuaternion a=new RationalQuaternion(e[0],e[1],e[2],e[3]),b=new RationalQuaternion(e[4],e[5],e[6],e[7]);
            RationalQuaternion a2=p.multiply(a).multiply(p.conjugate()).scale(inv),b2=q.multiply(b).multiply(p.conjugate()).scale(inv);
            m[0][c]=a2.real; m[1][c]=a2.i; m[2][c]=a2.j; m[3][c]=a2.k; m[4][c]=b2.real; m[5][c]=b2.i; m[6][c]=b2.j; m[7][c]=b2.k; }
        return new RationalMatrix(m); }
    /** Finite matrix group generated by gens (closure by left multiplication), at most cap elements. */
    static List<RationalMatrix> s29Closure(List<RationalMatrix> gens,int n,int cap) {
        List<RationalMatrix> all=new ArrayList<>(); Set<RationalMatrix> seen=new HashSet<>(); RationalMatrix id=RationalMatrix.identity(n); all.add(id); seen.add(id);
        for(int i=0;i<all.size();i++) for(RationalMatrix g:gens) { RationalMatrix y=g.multiply(all.get(i)); if(seen.add(y)) { all.add(y); if(all.size()>cap) throw MathFailure.undefined("group closure exceeds cap"); } }
        return all; }
    static int s29Order(RationalMatrix g,int cap) { RationalMatrix id=RationalMatrix.identity(g.rows()),x=g; for(int k=1;k<=cap;k++) { if(x.equals(id)) return k; x=x.multiply(g); } return 0; }
    static Rational s29Trace(RationalMatrix g) { Rational s=Rational.ZERO; for(int i=0;i<g.rows();i++) s=s.add(g.get(i,i)); return s; }
    /** Order-3 class code in G2 from the trace on O: 8 identity (code 0), -1 the SU(3)-central class C_2 (code 2), 2 the U(2) class C_4 (code 4). */
    static int s29Class3(RationalMatrix g) { Rational t=s29Trace(g); if(t.equals(Rational.of(8))) return 0; if(t.equals(Rational.of(-1))) return 2; if(t.equals(Rational.of(2))) return 4; return -1; }
    static boolean s29NonAbelian(List<RationalMatrix> alg) { for(RationalMatrix x:alg) for(RationalMatrix y:alg) if(!x.multiply(y).equals(y.multiply(x))) return true; return false; }
    /** T848/T851 (DA/O ONLY; P1, transferred to P2/P3 only where stated). Classification certificate for the candidate holonomy couplings
     * rho : Gamma_x -> Aut(O) = G2 of the local CDT patch groups, on the actual RationalOctonion product. Input [s], s = +1 or -1: orientation of the
     * abelianisation generator (rho(3-cycle) = g_u^s, u' = e1+e2+e3). Rows (8 columns):
     * 0 frame-free: [dim commutant of Der O on Q^8, number of automorphisms among {a P_1 + b P_Im : a,b = +-1}, kappa (C-conjugation) is a Dixon automorphism,
     *   gamma (U -> -U) is a Dixon automorphism, kappa gamma is a Dixon automorphism, alpha-parity twist is a Dixon automorphism, real dim fixed by gamma, 0];
     * 1 tensorial A4 (diagonal (p,p), p in the binary tetrahedral group, the SO(3) slice rotations through SO(4) in G2):
     *   [generators automorphisms, A4 relations s^2=t^3=(st)^3=1, |image|, Fix_O rho(t), trace_O rho(t), class code, dim c(rho(t)), dim c(image)];
     * 2 spinorial 2T ((p,1), chiral Sp(1) factor): [automorphisms, |image|, -1 acts nontrivially (does not factor through A4), Fix_O of the order-3 element,
     *   its trace, class code, dim c(order-3 element), dim c(image)];
     * 3 A4 abelianisation A4 -> Z3 -> <g_u^s>: [g aut, relations with rho(V4)=1, |image|, Fix_O, trace, class code, dim c(image), c(image) = stab(u) as subspaces];
     * 4 (3,2)-patch S3^+ (equivalently S4 -> S3): tau = (n,n), n = j - k: [tau aut, tau^2 = 1, tau g tau = g^-1, tau u' = -u', |<g,tau>|, dim c(<g,tau>),
     *   c(<g,tau>) non-abelian (so(3) type), c(<g,tau>) inside stab(u)];
     * 5 T851: J' = L_u' P_W: [J'^2 = -3 P_W, [J',g] = 0, dim {X : X = P_W X P_W, [X,g]=0, X J' = -J' X} (parallel antilinear structures on W),
     *   dim {X : X = P_W X P_W, [X,g]=0} (= gl(3,C), 18), dim centre of c(rho_tensorial(t)) (u(1) factor of the C_4 centraliser), number of distinct order-3 class traces
     *   among {1, g, rho_tensorial(t)} (3 classes), 0, 0];
     * 6 T848.2 fold-address soldering (Im O = Im H + H l as Lambda^2_+ V + V, V = H l, fold co-vector n = l = e4): [dim stab_{Der O}(n) (su3_n, 8),
     *   tensorial rho(t) fixes n, tensorial rho(s) fixes n (the slice rotations about n lie in SU(3)_n), the chiral (t,1) fixes n (0), dim of the part of
     *   stab(n) commuting with the tensorial A4 (0), L_n = -L_(-n) != L_(-n) (the fold orientation eps fixes the complex structure), dim commutant on Q^8 of
     *   the SO(4) generators (3 = Schur scalars on R, Lambda^2_+, V: soldering unique up to two scales), (1,t) is an automorphism];
     * 7 P4 under the soldering: [the Dixon twist alpha (octonion parity on H l) equals the pair (1,-1), i.e. -1_V, the fold unit n is alpha-odd,
     *   alpha commutes with the SO(4) generators (central), alpha is an octonion automorphism, 0,0,0,0].
     * No row derives A_hol; rows 1-4 are the exhaustive local alternatives analysed in TASK848_PLUS_MATHEMATICAL_RESULTS.md. */
    public static RationalMatrix g2PatchHolonomyFunctorCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [s] with s = +1 or -1");
        int s=s28Int(in.get(0)); if(s!=1 && s!=-1) throw MathFailure.invalid("s must be +1 or -1");
        List<RationalMatrix> der=octonionDerivations(); RationalMatrix id8=RationalMatrix.identity(8);
        // row 0
        int comm=s26Commutant(der,8).size(); int auts=0;
        for(int a=-1;a<=1;a+=2) for(int b=-1;b<=1;b+=2) { Rational[] d=new Rational[8]; d[0]=Rational.of(a); for(int i=1;i<8;i++) d[i]=Rational.of(b);
            Rational[][] m=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) m[i][j]=i==j?d[i]:Rational.ZERO; if(s28OctAut(new RationalMatrix(m))) auts++; }
        int[][] t=s27ProductTable(); int[] kap=new int[128],gam=new int[128],alp=new int[128];
        for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<2;p++) { int ix=s27Real(b,q,o,p); kap[ix]=p==1?-1:1; gam[ix]=b==1?-1:1; alp[ix]=o>=4?-1:1; }
        boolean kAut=s29SignAut(t,kap),gAut=s29SignAut(t,gam),aAut=s29SignAut(t,alp); int[] kg=new int[128]; int gFix=0; for(int i=0;i<128;i++) { kg[i]=kap[i]*gam[i]; if(gam[i]==1) gFix++; } boolean kgAut=s29SignAut(t,kg);
        // row 1: tensorial A4
        Rational h=Rational.of(1,2); RationalQuaternion tq=new RationalQuaternion(h,h,h,h),iq=RationalQuaternion.I,one=RationalQuaternion.ONE;
        RationalMatrix rt=s29Sp1Pair(tq,tq),rs=s29Sp1Pair(iq,iq);
        boolean a1=s28OctAut(rt)&&s28OctAut(rs); RationalMatrix st=rs.multiply(rt);
        boolean rel1=rs.multiply(rs).equals(id8) && s29Order(rt,3)==3 && s29Order(st,3)==3 && st.multiply(st).multiply(st).equals(id8);
        List<RationalMatrix> img1=s29Closure(Arrays.asList(rt,rs),8,64);
        List<RationalMatrix> cT=s26CommutantWithin(der,Collections.singletonList(rt));
        int c1=s26CommutantWithin(der,Arrays.asList(rt,rs)).size();
        // row 2: spinorial 2T
        RationalMatrix pt=s29Sp1Pair(tq,one),pi=s29Sp1Pair(iq,one); boolean a2=s28OctAut(pt)&&s28OctAut(pi);
        List<RationalMatrix> img2=s29Closure(Arrays.asList(pt,pi),8,64);
        RationalMatrix minus=s29Sp1Pair(one.negate(),one); boolean minusIn=img2.contains(minus) && !minus.equals(id8);
        RationalMatrix p3=pt.multiply(pt); // (t^2,1), order 3
        int c2=s26CommutantWithin(der,Arrays.asList(pt,pi)).size();
        // row 3: abelianisation
        Rational[] uc=new Rational[7]; Arrays.fill(uc,Rational.ZERO); uc[0]=Rational.ONE; uc[1]=Rational.ONE; uc[2]=Rational.ONE;
        RationalMatrix g0=s28OrderThree(new RationalVector(uc)),g=s==1?g0:g0.multiply(g0);
        boolean rel3=s28OctAut(g) && s29Order(g,3)==3; List<RationalMatrix> img3=s29Closure(Collections.singletonList(g),8,8);
        List<RationalMatrix> c3=s26CommutantWithin(der,Collections.singletonList(g));
        Rational[] uo=new Rational[8]; Arrays.fill(uo,Rational.ZERO); uo[1]=Rational.ONE; uo[2]=Rational.ONE; uo[3]=Rational.ONE; RationalVector uvec=new RationalVector(uo);
        List<RationalMatrix> stab=new ArrayList<>(); { Rational[][] eq=new Rational[8][der.size()]; for(int i=0;i<8;i++) for(int a=0;a<der.size();a++) eq[i][a]=der.get(a).multiply(uvec).get(i);
            for(RationalVector x:new RationalMatrix(eq).nullspace()) stab.add(s25Combine(der,x)); }
        boolean cEq=s29SameSpan(c3,stab);
        // row 4: S3^+
        RationalQuaternion nq=new RationalQuaternion(Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.of(-1)); RationalMatrix tau=s29Sp1Pair(nq,nq);
        boolean tAut=s28OctAut(tau),tInv=tau.multiply(tau).equals(id8),tg=tau.multiply(g).multiply(tau).equals(g.multiply(g)),tu=tau.multiply(uvec).equals(uvec.scale(Rational.of(-1)));
        List<RationalMatrix> img4=s29Closure(Arrays.asList(g,tau),8,64); List<RationalMatrix> c4=s26CommutantWithin(der,Arrays.asList(g,tau));
        boolean inStab=s29SameSpan(s26CommutantWithin(stab,Collections.singletonList(tau)),c4);
        // row 5: T851
        RationalMatrix lu=new RationalMatrix(s29LeftOct(uo)); RationalMatrix pline=s29LineProjector(uo),pw=id8.subtract(pline);
        RationalMatrix jp=lu.multiply(pw); boolean jsq=jp.multiply(jp).equals(pw.scale(Rational.of(-3))),jg=jp.multiply(g).equals(g.multiply(jp));
        int antiPar=s29WEndomorphisms(pw,g,jp,true),linPar=s29WEndomorphisms(pw,g,jp,false);
        int centreT=s26CommutantWithin(cT,cT).size();
        Set<Rational> traces=new HashSet<>(Arrays.asList(Rational.of(8),s29Trace(g),s29Trace(rt)));
        // row 6: fold-address soldering (T848.2): V = H l (coords 4..7), n = e4 = l
        RationalVector e4=unitVector(8,4),me4=e4.scale(Rational.of(-1));
        List<RationalMatrix> stabN=new ArrayList<>(); { Rational[][] eq=new Rational[8][der.size()]; for(int i=0;i<8;i++) for(int a=0;a<der.size();a++) eq[i][a]=der.get(a).multiply(e4).get(i);
            for(RationalVector x:new RationalMatrix(eq).nullspace()) stabN.add(s25Combine(der,x)); }
        int cA4inStab=s26CommutantWithin(stabN,Arrays.asList(rt,rs)).size();
        RationalMatrix ln=new RationalMatrix(s29LeftOct(new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO}));
        RationalMatrix lmn=new RationalMatrix(s29LeftOct(new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.of(-1),Rational.ZERO,Rational.ZERO,Rational.ZERO}));
        int so4Comm=s26Commutant(Arrays.asList(pt,pi,s29Sp1Pair(one,tq),s29Sp1Pair(one,iq)),8).size();
        RationalMatrix alphaO=s28Diag(1,1,1,1,-1,-1,-1,-1),pairAlpha=s29Sp1Pair(one,one.negate()); boolean alphaCentral=true;
        for(RationalMatrix x:Arrays.asList(pt,pi,s29Sp1Pair(one,tq),s29Sp1Pair(one,iq))) alphaCentral&=x.multiply(alphaO).equals(alphaO.multiply(x));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(comm),Rational.of(auts),flag(kAut),flag(gAut),flag(kgAut),flag(aAut),Rational.of(gFix),Rational.ZERO},
            {flag(a1),flag(rel1),Rational.of(img1.size()),Rational.of(s28FixedDim(Collections.singletonList(rt),8)),s29Trace(rt),Rational.of(s29Class3(rt)),Rational.of(cT.size()),Rational.of(c1)},
            {flag(a2),Rational.of(img2.size()),flag(minusIn),Rational.of(s28FixedDim(Collections.singletonList(p3),8)),s29Trace(p3),Rational.of(s29Class3(p3)),Rational.of(s26CommutantWithin(der,Collections.singletonList(p3)).size()),Rational.of(c2)},
            {flag(rel3),flag(rel3),Rational.of(img3.size()),Rational.of(s28FixedDim(Collections.singletonList(g),8)),s29Trace(g),Rational.of(s29Class3(g)),Rational.of(c3.size()),flag(cEq)},
            {flag(tAut),flag(tInv),flag(tg),flag(tu),Rational.of(img4.size()),Rational.of(c4.size()),flag(s29NonAbelian(c4)),flag(inStab)},
            {flag(jsq),flag(jg),Rational.of(antiPar),Rational.of(linPar),Rational.of(centreT),Rational.of(traces.size()),Rational.ZERO,Rational.ZERO},
            {Rational.of(stabN.size()),flag(rt.multiply(e4).equals(e4)),flag(rs.multiply(e4).equals(e4)),flag(pt.multiply(e4).equals(e4)),Rational.of(cA4inStab),flag(!ln.equals(lmn) && ln.equals(lmn.scale(Rational.of(-1)))),Rational.of(so4Comm),flag(s28OctAut(s29Sp1Pair(one,tq)))},
            {flag(alphaO.equals(pairAlpha)),flag(alphaO.multiply(e4).equals(me4)),flag(alphaCentral),flag(s28OctAut(alphaO)),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** A diagonal sign map is an automorphism of the realified Dixon product table. */
    static boolean s29SignAut(int[][] t,int[] sg) { for(int a=0;a<t.length;a++) for(int c=0;c<t.length;c++) { int ac=t[a][c]; if(sg[Math.abs(ac)-1]!=sg[a]*sg[c]) return false; } return true; }
    static boolean s29SameSpan(List<RationalMatrix> a,List<RationalMatrix> b) {
        if(a.size()!=b.size()) return false; List<RationalVector> all=new ArrayList<>(),aa=new ArrayList<>(); for(RationalMatrix x:a) { all.add(s24Flat(x)); aa.add(s24Flat(x)); } for(RationalMatrix x:b) all.add(s24Flat(x));
        return rankOf(all,null)==a.size() && rankOf(aa,null)==a.size(); }
    static Rational[][] s29LeftOct(Rational[] uo) { RationalOctonion u=new RationalOctonion(uo); Rational[][] m=new Rational[8][8];
        for(int c=0;c<8;c++) { Rational[] e=new Rational[8]; Arrays.fill(e,Rational.ZERO); e[c]=Rational.ONE; RationalOctonion p=u.multiply(new RationalOctonion(e)); for(int i=0;i<8;i++) m[i][c]=p.coordinate(i); }
        return m; }
    static RationalMatrix s29LineProjector(Rational[] uo) { Rational n2=Rational.ZERO; for(int i=1;i<8;i++) n2=n2.add(uo[i].multiply(uo[i])); Rational[][] m=new Rational[8][8];
        for(int i=0;i<8;i++) for(int j=0;j<8;j++) m[i][j]=(i==0&&j==0?Rational.ONE:Rational.ZERO).add(i>0&&j>0?uo[i].multiply(uo[j]).divide(n2):Rational.ZERO); return new RationalMatrix(m); }
    /** dim of {X in End(R^8) : X = P X P, [X,g] = 0, and (anti=true) X J + J X = 0}. */
    static int s29WEndomorphisms(RationalMatrix p,RationalMatrix g,RationalMatrix j,boolean anti) {
        List<Rational[]> rows=new ArrayList<>(); int n=8; RationalMatrix id=RationalMatrix.identity(n),q=id.subtract(p);
        // linear conditions on vec(X): X - P X P = 0 is replaced by Q X = 0 and X Q = 0
        for(int i=0;i<n;i++) for(int c=0;c<n;c++) { Rational[] r1=new Rational[n*n],r2=new Rational[n*n],r3=new Rational[n*n],r4=new Rational[n*n];
            Arrays.fill(r1,Rational.ZERO); Arrays.fill(r2,Rational.ZERO); Arrays.fill(r3,Rational.ZERO); Arrays.fill(r4,Rational.ZERO);
            for(int k=0;k<n;k++) { r1[k*n+c]=r1[k*n+c].add(q.get(i,k)); r2[i*n+k]=r2[i*n+k].add(q.get(k,c));
                r3[i*n+k]=r3[i*n+k].add(g.get(k,c)); r3[k*n+c]=r3[k*n+c].subtract(g.get(i,k));
                if(anti) { r4[i*n+k]=r4[i*n+k].add(j.get(k,c)); r4[k*n+c]=r4[k*n+c].add(j.get(i,k)); } }
            rows.add(r1); rows.add(r2); rows.add(r3); if(anti) rows.add(r4); }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size(); }
    /** T848.3/T848.4 (shared CDT/simplicial kernel; P1/P4, crystallography-assisted). Canonical-transition monodromy of a finite pure simplicial
     * pseudomanifold. Input [d, m, v_(0,0..d), ..., v_(m-1,0..d)]: m top d-simplices (1<=d<=4, 1<=m<=4000, vertex labels 0..10^6). Each facet must lie in at
     * most two top simplices and the dual graph must be connected. The canonical transition across a shared facet is the unique simplicial isomorphism
     * fixing the facet; frames (vertex orderings) are transported along a spanning tree and every non-tree dual edge gives a holonomy permutation of the
     * positions of simplex 0; M = the group they generate (exact closure in S_(d+1)). Each interior (d-2)-face (hinge) is walked around once.
     * Rows: 0 [d, m, interior facets, boundary facets, |M|, transpositions in M, M generated by its transpositions, |M^ab|];
     *       1 [3 divides |M^ab| (a surjection M -> Z3 exists), M contains a 3-cycle, interior hinges, odd-coordination hinges, hinge rule holds at every
     *          interior hinge (holonomy = identity if the coordination is even, the transposition of the two complementary positions if odd), max order of a
     *          hinge holonomy, M has an element of order 3, |[M,M]|];
     *       2 [a proper (d+1)-colouring of the vertices exists (computed by propagation), it exists iff M = 1, vertices, Euler characteristic, 0,0,0,0]. */
    public static RationalMatrix simplicialCanonicalMonodromyCertificate(RationalVector in) {
        if(in.dimension()<2) throw MathFailure.invalid("Supply [d, m, vertices...]");
        int d=s28Int(in.get(0)),m=s28Int(in.get(1)); if(d<1 || d>4) throw MathFailure.invalid("d must be 1..4"); if(m<1 || m>4000) throw MathFailure.invalid("m must be 1..4000");
        int n=d+1; if(in.dimension()!=2+m*n) throw MathFailure.invalid("expected 2 + m(d+1) entries");
        int[][] sx=new int[m][n];
        for(int a=0;a<m;a++) { for(int i=0;i<n;i++) { int v=s28Int(in.get(2+a*n+i)); if(v<0 || v>1000000) throw MathFailure.invalid("vertex labels 0..10^6"); sx[a][i]=v; }
            int[] c=sx[a].clone(); Arrays.sort(c); for(int i=1;i<n;i++) if(c[i]==c[i-1]) throw MathFailure.invalid("repeated vertex in a simplex"); }
        Map<String,List<Integer>> facets=new HashMap<>();
        for(int a=0;a<m;a++) for(int i=0;i<n;i++) facets.computeIfAbsent(s29Key(sx[a],i,-1),k->new ArrayList<>()).add(a);
        Set<String> tops=new HashSet<>(); for(int a=0;a<m;a++) if(!tops.add(s29Key(sx[a],-1,-1))) throw MathFailure.invalid("repeated top simplex");
        int interior=0,boundary=0; List<List<int[]>> adj=new ArrayList<>(); for(int a=0;a<m;a++) adj.add(new ArrayList<>());
        for(Map.Entry<String,List<Integer>> e:facets.entrySet()) { List<Integer> l=e.getValue(); if(l.size()>2) throw MathFailure.invalid("a facet lies in more than two top simplices");
            if(l.size()==2) { interior++; int a=l.get(0),b=l.get(1); adj.get(a).add(new int[]{b}); adj.get(b).add(new int[]{a}); } else boundary++; }
        // spanning-tree frames
        int[][] frame=new int[m][]; frame[0]=sx[0].clone(); Deque<Integer> dq=new ArrayDeque<>(); dq.add(0);
        while(!dq.isEmpty()) { int a=dq.poll(); for(int[] e:adj.get(a)) { int b=e[0]; if(frame[b]==null) { frame[b]=s29Transport(frame[a],sx[b]); dq.add(b); } } }
        for(int a=0;a<m;a++) if(frame[a]==null) throw MathFailure.invalid("dual graph is not connected");
        Set<String> gens=new LinkedHashSet<>(); List<int[]> genList=new ArrayList<>();
        for(int a=0;a<m;a++) for(int[] e:adj.get(a)) { int[] p=s29Positions(frame[e[0]],s29Transport(frame[a],sx[e[0]])); if(gens.add(Arrays.toString(p))) genList.add(p); }
        List<int[]> grp=s29PermClosure(genList,n);
        List<int[]> transp=new ArrayList<>(); boolean three=false,order3=false;
        for(int[] p:grp) { int moved=0; for(int i=0;i<n;i++) if(p[i]!=i) moved++; if(moved==2) transp.add(p); if(moved==3 && s29PermOrder(p)==3) three=true; if(s29PermOrder(p)==3) order3=true; }
        int genT=s29PermClosure(transp,n).size();
        List<int[]> comms=new ArrayList<>(); Set<String> cs=new HashSet<>();
        for(int[] x:grp) for(int[] y:grp) { int[] c=s29Compose(s29Compose(x,y),s29Compose(s29Inverse(x),s29Inverse(y))); if(cs.add(Arrays.toString(c))) comms.add(c); }
        int der=s29PermClosure(comms,n).size(); int ab=grp.size()/der;
        // hinges
        int hingesInt=0,odd=0,maxOrd=1; boolean rule=true;
        if(d>=2) { Map<String,Integer> seenH=new HashMap<>();
            for(int a=0;a<m;a++) for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { String hk=s29Key(sx[a],i,j); if(seenH.containsKey(hk)) continue; seenH.put(hk,a);
                Set<Integer> h=new HashSet<>(); for(int k=0;k<n;k++) if(k!=i && k!=j) h.add(sx[a][k]);
                int[] f0=sx[a].clone(); int cur=a,steps=0; int leave=sx[a][j]; // leave through the facet omitting sx[a][j]... i.e. containing h and sx[a][i]
                int[] fr=f0; boolean closed=false;
                while(steps<=m) { String fk=s29KeyOmit(sx[cur],leave); List<Integer> l=facets.get(fk); if(l.size()<2) break;
                    int nxt=l.get(0)==cur?l.get(1):l.get(0); fr=s29Transport(fr,sx[nxt]); steps++;
                    // in nxt, the vertex not in h and not in the crossed facet becomes the one we keep; we next leave through the facet omitting the vertex we arrived with
                    int arrived=-1; Set<Integer> fset=new HashSet<>(); for(int v:sx[cur]) if(v!=leave) fset.add(v);
                    for(int v:sx[nxt]) if(!h.contains(v) && fset.contains(v)) arrived=v;
                    cur=nxt; leave=arrived; if(cur==a) { closed=true; break; } }
                if(!closed) continue;
                hingesInt++; int[] p=s29Positions(f0,fr); int ord=s29PermOrder(p); maxOrd=Math.max(maxOrd,ord); if(steps%2==1) odd++;
                int moved=0; boolean onlyComp=true; for(int k=0;k<n;k++) if(p[k]!=k) { moved++; if(k!=i && k!=j) onlyComp=false; }
                rule&=steps%2==0?moved==0:(moved==2 && onlyComp); } }
        // colouring by propagation (vertex -> position of frame)
        Set<Integer> verts=new HashSet<>(); for(int[] x:sx) for(int v:x) verts.add(v);
        Map<Integer,Integer> col=new HashMap<>(); boolean colourable=true;
        for(int a=0;a<m && colourable;a++) for(int k=0;k<n;k++) { Integer c=col.get(frame[a][k]); if(c==null) col.put(frame[a][k],k); else if(c!=k) colourable=false; }
        // Euler characteristic
        Set<String> faces=new HashSet<>(); long chi=0;
        for(int a=0;a<m;a++) { int[] c=sx[a].clone(); Arrays.sort(c); for(int mask=1;mask<(1<<n);mask++) { StringBuilder sb=new StringBuilder(); int sz=0; for(int k=0;k<n;k++) if((mask>>k&1)==1) { sb.append(c[k]).append(','); sz++; }
            if(faces.add(sb.toString())) chi+=(sz%2==1)?1:-1; } }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(d),Rational.of(m),Rational.of(interior),Rational.of(boundary),Rational.of(grp.size()),Rational.of(transp.size()),flag(genT==grp.size()),Rational.of(ab)},
            {flag(ab%3==0),flag(three),Rational.of(hingesInt),Rational.of(odd),flag(rule),Rational.of(maxOrd),flag(order3),Rational.of(der)},
            {flag(colourable),flag(colourable==(grp.size()==1)),Rational.of(verts.size()),Rational.of(chi),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    private static String s29Key(int[] s,int omit1,int omit2) { List<Integer> l=new ArrayList<>(); for(int k=0;k<s.length;k++) if(k!=omit1 && k!=omit2) l.add(s[k]); Collections.sort(l); return l.toString(); }
    private static String s29KeyOmit(int[] s,int vertex) { List<Integer> l=new ArrayList<>(); for(int v:s) if(v!=vertex) l.add(v); Collections.sort(l); return l.toString(); }
    /** Canonical transition: keep the shared vertices, send the vertex outside target to the vertex of target outside the frame. */
    private static int[] s29Transport(int[] frame,int[] target) {
        Set<Integer> ts=new HashSet<>(); for(int v:target) ts.add(v); Set<Integer> fs=new HashSet<>(); for(int v:frame) fs.add(v);
        int opp=-1; for(int v:target) if(!fs.contains(v)) opp=v; int[] r=frame.clone(); int replaced=0;
        for(int k=0;k<r.length;k++) if(!ts.contains(r[k])) { r[k]=opp; replaced++; }
        if(replaced!=1 || opp<0) throw MathFailure.undefined("simplices do not share a facet");
        return r; }
    private static int[] s29Positions(int[] base,int[] img) { Map<Integer,Integer> pos=new HashMap<>(); for(int k=0;k<base.length;k++) pos.put(base[k],k); int[] p=new int[img.length]; for(int k=0;k<img.length;k++) p[k]=pos.get(img[k]); return p; }
    private static int[] s29Compose(int[] p,int[] q) { int[] r=new int[q.length]; for(int i=0;i<q.length;i++) r[i]=p[q[i]]; return r; }
    private static int[] s29Inverse(int[] p) { int[] r=new int[p.length]; for(int i=0;i<p.length;i++) r[p[i]]=i; return r; }
    private static int s29PermOrder(int[] p) { int[] x=p.clone(); for(int k=1;k<=720;k++) { boolean id=true; for(int i=0;i<x.length;i++) if(x[i]!=i) id=false; if(id) return k; x=s29Compose(p,x); } return 0; }
    private static List<int[]> s29PermClosure(List<int[]> gens,int n) { List<int[]> all=new ArrayList<>(); Set<String> seen=new HashSet<>(); int[] id=new int[n]; for(int i=0;i<n;i++) id[i]=i; all.add(id); seen.add(Arrays.toString(id));
        for(int i=0;i<all.size();i++) for(int[] g:gens) { int[] y=s29Compose(g,all.get(i)); if(seen.add(Arrays.toString(y))) all.add(y); } return all; }
    /** T849 (shared fibre kernel; P1-P6 selection question). Invariance and selection certificate for fibre-sensitive functionals built from structure
     * constants in an orthonormal monomial basis: A(X) = sum_{a,b,c} |(e_a e_b) e_c - e_a (e_b e_c)|^2 / n^3 and C(X) = sum_{a,b} |[e_a,e_b]|^2 / n^2 on the
     * actual product tables of H, O (RationalOctonion), C(x)H(x)O (even block of RationalDixonZ2) and the full realified RationalDixonZ2. Input [t], integer
     * 2 <= t <= 1000. Rows: 0 [A(H), A(O), A(CHO), A(Dixon), C(H), C(O), C(CHO), C(Dixon)];
     * 1 [t, A(O) for the scaled structure mu/t equals A(O)/t^4, A(O_t) for the degeneration O_t = phi_t mu (phi_t^-1 ., phi_t^-1 .), phi_t = 1 + t P_Im
     *    (isomorphic to O), O_t unital with the same unit, A(O_t) < A(O), index (0 H,1 O,2 CHO,3 Dixon) minimising +C among {O,CHO,Dixon}, index minimising -C,
     *    the two selections differ]; 2 [A(O) = A(CHO) = A(Dixon) (the associator density cannot separate the three nonassociative fibres), 0,...].
     * Conclusion recorded in the results: A is O(n)- but not GL(n)-invariant; every continuous GL(n)-invariant function of a (unital) n-dimensional
     * algebra structure is constant on orbit closures, and any metric-dependent choice is a free sign/weight, so selection is underdetermined. */
    public static RationalMatrix fibreFunctionalInvarianceCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [t]"); int tt=s28Int(in.get(0)); if(tt<2 || tt>1000) throw MathFailure.invalid("t must be 2..1000");
        int[][] o=new int[8][8]; for(int a=0;a<8;a++) for(int b=0;b<8;b++) { Rational[] ea=new Rational[8],eb=new Rational[8]; Arrays.fill(ea,Rational.ZERO); Arrays.fill(eb,Rational.ZERO); ea[a]=Rational.ONE; eb[b]=Rational.ONE;
            RationalOctonion p=new RationalOctonion(ea).multiply(new RationalOctonion(eb)); Rational[] v=new Rational[8]; for(int i=0;i<8;i++) v[i]=p.coordinate(i); o[a][b]=s27SignedIndex(new RationalVector(v)); }
        int[][] hq=new int[4][4]; for(int a=0;a<4;a++) for(int b=0;b<4;b++) { hq[a][b]=o[a][b]; if(Math.abs(o[a][b])>4) throw MathFailure.undefined("H is not closed"); }
        int[][] dx=s27ProductTable(); int[][] cho=new int[64][64]; for(int a=0;a<64;a++) for(int b=0;b<64;b++) { int v=dx[a][b]; if(Math.abs(v)>64) throw MathFailure.undefined("even block is not closed"); cho[a][b]=v; }
        long[] aS={s29Assoc(hq),s29Assoc(o),s29Assoc(cho),s29Assoc(dx)},cS={s29Comm(hq),s29Comm(o),s29Comm(cho),s29Comm(dx)}; int[] dims={4,8,64,128};
        Rational[] A=new Rational[4],C=new Rational[4]; for(int k=0;k<4;k++) { long nn=dims[k]; A[k]=Rational.of(aS[k]).divide(Rational.of(nn*nn*nn)); C[k]=Rational.of(cS[k]).divide(Rational.of(nn*nn)); }
        // exact structure-constant computations for O: scaled and degenerated
        Rational t=Rational.of(tt); Rational[][][] mu=new Rational[8][8][8],sc=new Rational[8][8][8],dg=new Rational[8][8][8];
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) for(int k=0;k<8;k++) { int v=o[a][b]; mu[a][b][k]=Math.abs(v)-1==k?Rational.of(Integer.signum(v)):Rational.ZERO; sc[a][b][k]=mu[a][b][k].divide(t);
            // phi_t: e_0 -> e_0, e_i -> t e_i; mu_t(e_a,e_b) = phi_t mu(phi^-1 e_a, phi^-1 e_b)
            Rational fa=a==0?Rational.ONE:Rational.ONE.divide(t),fb=b==0?Rational.ONE:Rational.ONE.divide(t),fk=k==0?Rational.ONE:t; dg[a][b][k]=mu[a][b][k].multiply(fa).multiply(fb).multiply(fk); }
        Rational aSc=s29AssocExact(sc).divide(Rational.of(512)),aDg=s29AssocExact(dg).divide(Rational.of(512));
        boolean unital=true; for(int b=0;b<8;b++) for(int k=0;k<8;k++) { Rational e=b==k?Rational.ONE:Rational.ZERO; unital&=dg[0][b][k].equals(e) && dg[b][0][k].equals(e); }
        // selection among the nonassociative fibres {O, CHO, Dixon}: A ties (all equal), so the commutator functional C and its negative are compared
        int iMin=1,iMax=1; for(int k=2;k<4;k++) { if(C[k].compareTo(C[iMin])<0) iMin=k; if(C[k].compareTo(C[iMax])>0) iMax=k; }
        boolean aTies=A[1].equals(A[2]) && A[2].equals(A[3]);
        Rational t4=t.multiply(t).multiply(t).multiply(t);
        return new RationalMatrix(new Rational[][]{
            {A[0],A[1],A[2],A[3],C[0],C[1],C[2],C[3]},
            {t,flag(aSc.equals(A[1].divide(t4))),aDg,flag(unital),flag(aDg.compareTo(A[1])<0),Rational.of(iMin),Rational.of(iMax),flag(iMin!=iMax)},
            {flag(aTies),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    private static long s29Assoc(int[][] t) { int n=t.length; long s=0;
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int ab=t[a][b]; int sab=Integer.signum(ab),kab=Math.abs(ab)-1;
            for(int c=0;c<n;c++) { int l=t[kab][c]; int bc=t[b][c]; int r=t[a][Math.abs(bc)-1]; int sl=sab*Integer.signum(l),sr=Integer.signum(bc)*Integer.signum(r);
                if(Math.abs(l)!=Math.abs(r)) s+=2; else if(sl!=sr) s+=4; } }
        return s; }
    private static long s29Comm(int[][] t) { int n=t.length; long s=0; for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int x=t[a][b],y=t[b][a]; if(Math.abs(x)!=Math.abs(y)) s+=2; else if(x!=y) s+=4; } return s; }
    private static Rational s29AssocExact(Rational[][][] mu) { int n=mu.length; Rational s=Rational.ZERO;
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) for(int c=0;c<n;c++) { Rational[] v=new Rational[n]; Arrays.fill(v,Rational.ZERO);
            for(int k=0;k<n;k++) { Rational x=mu[a][b][k]; if(x.signum()==0) continue; for(int l=0;l<n;l++) if(mu[k][c][l].signum()!=0) v[l]=v[l].add(x.multiply(mu[k][c][l])); }
            for(int k=0;k<n;k++) { Rational x=mu[b][c][k]; if(x.signum()==0) continue; for(int l=0;l<n;l++) if(mu[a][k][l].signum()!=0) v[l]=v[l].subtract(x.multiply(mu[a][k][l])); }
            for(Rational x:v) s=s.add(x.multiply(x)); }
        return s; }
    /** S105: a supported ordered pair in one oriented Euclidean Q^4. The first
     * normal is unit; the second need not be. This is supplied same-fibre data,
     * NOT evidence that a reset/history supplied a comparison across dimensions. */
    public static final class FoldPairInput implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final RationalVector first,second;
        public final int epsilon;
        public FoldPairInput(RationalVector n,RationalVector m,int e){
            if(n==null||m==null||n.dimension()!=4||m.dimension()!=4||(e!=1&&e!=-1))throw MathFailure.invalid("ordered normals in the SAME oriented Euclidean four-space required");
            first=n;second=m;epsilon=e;
            if(!n.dot(n).equals(Rational.ONE))throw MathFailure.invalid("supported comparison domain requires a unit first normal");
        }
        public boolean valid(){return first!=null&&second!=null;}
    }
    /** S106 exact rational O(4) morphism, including orientation reversal. */
    public static final class PairFrameInput implements java.io.Serializable {
        public final FoldPairResult source; public final RationalMatrix isometry;
        public PairFrameInput(FoldPairResult s,RationalMatrix q){if(s==null||!s.valid()||q==null||q.rows()!=4||q.columns()!=4||!q.transpose().multiply(q).equals(RationalMatrix.identity(4)))throw MathFailure.invalid("actual pair and rational O4 isometry required");source=s;isometry=q;}
        public boolean valid(){return source!=null&&isometry!=null;}
    }
    public static final class PairFrameResult implements java.io.Serializable {
        public final PairFrameInput parents;public final FoldPairResult target;
        public final RationalMatrix embedded,opposite,external,octonion;
        public final int orientation;
        private PairFrameResult(PairFrameInput p,FoldPairResult t,RationalMatrix a,RationalMatrix b,RationalMatrix c,RationalMatrix d,int o){parents=p;target=t;embedded=a;opposite=b;external=c;octonion=d;orientation=o;}
        public boolean valid(){return parents.valid()&&target.valid();}
    }
    private static RationalMatrix s106Bivector(RationalMatrix Q,int sourceSign,int targetSign){Rational[][][] s=s30Omega(sourceSign),t=s30Omega(targetSign);Rational[][] L=s30Z(3,3);for(int a=0;a<3;a++)for(int b=0;b<3;b++){RationalMatrix B=new RationalMatrix(t[a]).multiply(Q.multiply(new RationalMatrix(s[b])).multiply(Q.transpose()));Rational tr=Rational.ZERO;for(int i=0;i<4;i++)tr=tr.add(B.get(i,i));L[a][b]=tr.divide(Rational.of(-4));}return new RationalMatrix(L);}
    public static PairFrameResult pairFrame(PairFrameInput p){if(p==null||!p.valid())throw MathFailure.invalid("pair frame morphism required");FoldPairResult s=p.source;RationalMatrix Q=p.isometry;int d=Q.determinant().signum();FoldPairResult t=foldPair(new FoldPairInput(Q.multiply(s.parents.first),Q.multiply(s.parents.second),d*s.parents.epsilon));RationalMatrix A=s106Bivector(Q,s.parents.epsilon,t.parents.epsilon),B=s106Bivector(Q,-s.parents.epsilon,-t.parents.epsilon),F=t.vectorToExternal.multiply(Q).multiply(s.vectorToExternal.transpose());if(!A.multiply(s.plus).equals(t.plus)||!B.multiply(s.minus).equals(t.minus))throw MathFailure.invalid("pair-frame projection naturality");RationalMatrix right=t.externalRightAxis.rightMultiplicationMatrix();if(!F.multiply(s.externalRightAxis.rightMultiplicationMatrix()).equals(right.multiply(F)))throw MathFailure.invalid("pair-frame right-module naturality");Rational[][] M=s30Z(8,8);M[0][0]=Rational.ONE;for(int i=0;i<3;i++)for(int j=0;j<3;j++)M[i+1][j+1]=A.get(i,j);for(int i=0;i<4;i++)for(int j=0;j<4;j++)M[i+4][j+4]=Q.get(i,j);RationalMatrix O=t.solderedToOctonion.multiply(new RationalMatrix(M)).multiply(s.solderedToOctonion.transpose());if(!O.multiply(new RationalVector(s.foldAxis.components().toArray(new Rational[0]))).equals(new RationalVector(t.foldAxis.components().toArray(new Rational[0]))))throw MathFailure.invalid("octonion fold-axis naturality");return new PairFrameResult(p,t,A,B,F,O,d);}
    public static final class FoldPairResult implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        public final FoldPairInput parents;
        public final RationalVector plus,minus;
        public final Rational normSquared;
        public final RationalMatrix embeddedFactorToExternal,oppositeFactorToExternal,vectorToExternal;
        public final RationalMatrix solderedToOctonion;
        public final RationalOctonion foldAxis;
        public final RationalQuaternion externalRightAxis;
        public final int markedSingleNormalLieDimension,markedPairLieDimension;
        public final String scope="CONDITIONAL_SAME_FIBRE_PAIR; normalized axes r/sqrt(normSquared); opposite factor supplies R_r through displayed isometry; external slot is a declared separate copy, not source-selected gauge symmetry";
        private FoldPairResult(FoldPairInput q,RationalVector p,RationalVector m,Rational nn,RationalMatrix ep,RationalMatrix op,RationalMatrix f,RationalMatrix iso,RationalOctonion u,RationalQuaternion r,int d1,int d2){parents=q;plus=p;minus=m;normSquared=nn;embeddedFactorToExternal=ep;oppositeFactorToExternal=op;vectorToExternal=f;solderedToOctonion=iso;foldAxis=u;externalRightAxis=r;markedSingleNormalLieDimension=d1;markedPairLieDimension=d2;}
        public boolean valid(){return parents.valid()&&normSquared.signum()>0&&foldAxis!=null&&externalRightAxis!=null;}
    }
    private static RationalVector s105Projection(RationalVector n,RationalVector m,int e){
        Rational[] b=new Rational[6];int[][] ij={{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}};
        for(int k=0;k<6;k++)b[k]=n.get(ij[k][0]).multiply(m.get(ij[k][1])).subtract(n.get(ij[k][1]).multiply(m.get(ij[k][0])));
        return new RationalVector(b[0].add(b[5].multiply(Rational.of(e))).divide(Rational.of(2)),b[1].subtract(b[4].multiply(Rational.of(e))).divide(Rational.of(2)),b[2].add(b[3].multiply(Rational.of(e))).divide(Rational.of(2)));
    }
    private static RationalMatrix s105FactorMap(int e){Rational[][] a=s30Id(4);a[3][3]=Rational.of(e);return new RationalMatrix(a);}
    private static RationalQuaternion s105Quaternion(RationalVector v){return new RationalQuaternion(v.get(0),v.get(1),v.get(2),v.get(3));}
    private static int s105MarkedDimension(Rational[][][] mu,Rational[] n,Rational[] m){
        List<RationalMatrix> ds=s30Derivations(mu),out=new ArrayList<>();List<Rational[]> rows=new ArrayList<>();
        for(int i=4;i<8;i++)for(int j=0;j<4;j++){Rational[] r=new Rational[ds.size()];for(int k=0;k<r.length;k++)r[k]=ds.get(k).get(i,j);rows.add(r);}
        for(Rational[] v:m==null?new Rational[][]{n}:new Rational[][]{n,m})for(int i=0;i<8;i++){Rational[] r=new Rational[ds.size()];for(int k=0;k<r.length;k++)r[k]=s30Apply(ds.get(k),v)[i];rows.add(r);}
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
    }
    public static FoldPairResult foldPair(FoldPairInput q){
        if(q==null||!q.valid())throw MathFailure.invalid("actual same-fibre ordered pair required");
        int e=q.epsilon;RationalVector p=s105Projection(q.first,q.second,e),m=s105Projection(q.first,q.second,-e);
        Rational nn=p.dot(p),gram=q.second.dot(q.second).subtract(q.first.dot(q.second).multiply(q.first.dot(q.second)));
        if(nn.signum()==0)throw MathFailure.invalid("parallel/tied pair has no unit axis; no preferred fallback");
        if(!nn.equals(m.dot(m))||!nn.multiply(Rational.of(4)).equals(gram))throw MathFailure.invalid("simple bivector projection norm identity");
        RationalMatrix ep=s105FactorMap(e),op=s105FactorMap(-e);Rational[][][] om=s30Omega(-e);Rational[][] A=s30Z(4,4);
        for(int i=0;i<4;i++){A[i][0]=q.first.get(i);for(int a=0;a<3;a++)for(int j=0;j<4;j++)A[i][a+1]=A[i][a+1].add(om[a][i][j].multiply(q.first.get(j)));}
        RationalMatrix F=op.multiply(new RationalMatrix(A).transpose());
        if(!F.transpose().multiply(F).equals(RationalMatrix.identity(4)))throw MathFailure.invalid("actual vector/quaternion comparison must be isometric");
        RationalQuaternion[] hb={RationalQuaternion.ONE,RationalQuaternion.I,RationalQuaternion.J,RationalQuaternion.K};
        for(int sign:new int[]{e,-e}){
            Rational[][][] mu=s30SolderedProduct(sign,-1);RationalMatrix phi=s105FactorMap(sign);
            for(int a=0;a<4;a++)for(int b=0;b<4;b++){
                RationalVector v=new RationalVector(Arrays.copyOf(mu[a][b],4));
                if(!s105Quaternion(phi.multiply(v)).equals(s105Quaternion(phi.multiply(unitVector(4,a))).multiply(s105Quaternion(phi.multiply(unitVector(4,b))))))throw MathFailure.invalid("factor product map failed");
            }
        }
        for(int a=0;a<3;a++){
            RationalQuaternion r=s105Quaternion(op.multiply(unitVector(4,a+1)));
            if(!F.multiply(new RationalMatrix(om[a])).equals(r.rightMultiplicationMatrix().multiply(F)))throw MathFailure.invalid("opposite-factor RIGHT action comparison failed");
        }
        RationalVector raw=new RationalVector(Rational.ZERO,m.get(0),m.get(1),m.get(2));RationalQuaternion r=s105Quaternion(op.multiply(raw));
        if(!r.multiply(r).equals(RationalQuaternion.ONE.scale(nn.negate())))throw MathFailure.invalid("quaternion unit equation before exact normalization");
        Rational[][][] mu=s30SolderedProduct(e,-1);int[] signed=s30IsoToOctonion(s30SignedTable(mu));if(signed==null)throw MathFailure.invalid("reused S30 signed product isomorphism absent");
        Rational[][] iso=s30Z(8,8);for(int a=0;a<8;a++)iso[Math.abs(signed[a])-1][a]=Rational.of(Integer.signum(signed[a]));RationalMatrix G=new RationalMatrix(iso);
        Rational[] n=s30E(8,0),v=s30E(8,0);Arrays.fill(n,Rational.ZERO);Arrays.fill(v,Rational.ZERO);for(int i=0;i<4;i++){n[4+i]=q.first.get(i);v[4+i]=q.second.get(i);}
        RationalVector u=G.multiply(new RationalVector(n));Rational[] uc=new Rational[8];for(int i=0;i<8;i++)uc[i]=u.get(i);
        return new FoldPairResult(q,p,m,nn,ep,op,F,G,new RationalOctonion(uc),r,s105MarkedDimension(mu,n,null),s105MarkedDimension(mu,n,v));
    }

    // ===================== Session 30 (T861-T867, T874: S_sol derived from (V, g, or); T863 all graded Dixon lifts) =====================
    private static Rational[][] s30Z(int r,int c) { Rational[][] m=new Rational[r][c]; for(Rational[] x:m) Arrays.fill(x,Rational.ZERO); return m; }
    private static Rational[][] s30MM(Rational[][] a,Rational[][] b) { int n=a.length,m=b[0].length,k=b.length; Rational[][] r=s30Z(n,m);
        for(int i=0;i<n;i++) for(int l=0;l<k;l++) if(a[i][l].signum()!=0) for(int j=0;j<m;j++) if(b[l][j].signum()!=0) r[i][j]=r[i][j].add(a[i][l].multiply(b[l][j])); return r; }
    private static Rational[][] s30T(Rational[][] a) { Rational[][] r=s30Z(a[0].length,a.length); for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) r[j][i]=a[i][j]; return r; }
    private static Rational s30Tr(Rational[][] a) { Rational s=Rational.ZERO; for(int i=0;i<a.length;i++) s=s.add(a[i][i]); return s; }
    /** Basis of Lambda^2_eps V as skew endomorphisms of V = Q^4 (E_ij e_j = e_i, E_ij e_i = -e_j): Omega_1 = E_01 + eps E_23, Omega_2 = E_02 - eps E_13,
     * Omega_3 = E_03 + eps E_12. eps=+1 self-dual, eps=-1 anti-self-dual for the orientation e_0123. */
    static Rational[][][] s30Omega(int eps) { int[][] p={{0,1,2,3},{0,2,1,3},{0,3,1,2}}; int[] sg={1,-1,1}; Rational[][][] om=new Rational[3][][];
        for(int a=0;a<3;a++) { Rational[][] m=s30Z(4,4); int i=p[a][0],j=p[a][1],k=p[a][2],l=p[a][3];
            m[i][j]=Rational.ONE; m[j][i]=Rational.of(-1); m[k][l]=Rational.of(sg[a]*eps); m[l][k]=Rational.of(-sg[a]*eps); om[a]=m; }
        return om; }
    /** Structure constants of the native soldered algebra R + Lambda^2_eps V + V (index 0 = 1, 1..3 = Omega_a, 4..7 = V) built ONLY from the metric and
     * orientation of V: on R + Lambda^2 the product is composition in reverse order (w_a w_b = Omega_b Omega_a, expressed in the basis 1, Omega_c);
     * w_a v = Omega_a v, v w_a = -Omega_a v; v w = -<v,w> + c3 sum_a <v, Omega_a w> w_a. c3 = -1 is the native (composition) value; c3 = +1 is the
     * sign-flipped control. Returns mu[a][b][k]. */
    static Rational[][][] s30SolderedProduct(int eps,int c3) {
        Rational[][][] om=s30Omega(eps); Rational[][][] mu=new Rational[8][8][]; for(int a=0;a<8;a++) for(int b=0;b<8;b++) { mu[a][b]=new Rational[8]; Arrays.fill(mu[a][b],Rational.ZERO); }
        for(int b=0;b<8;b++) { mu[0][b][b]=Rational.ONE; mu[b][0][b]=Rational.ONE; }
        Rational q=Rational.of(1,4);
        for(int a=1;a<4;a++) for(int b=1;b<4;b++) { Rational[][] P=s30MM(om[b-1],om[a-1]); mu[a][b][0]=s30Tr(P).multiply(q);
            for(int k=1;k<4;k++) mu[a][b][k]=s30Tr(s30MM(s30T(om[k-1]),P)).multiply(q); }
        for(int a=1;a<4;a++) for(int i=0;i<4;i++) for(int j=0;j<4;j++) { mu[a][4+j][4+i]=om[a-1][i][j]; mu[4+j][a][4+i]=om[a-1][i][j].negate(); }
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) { mu[4+i][4+j][0]=i==j?Rational.of(-1):Rational.ZERO; for(int a=1;a<4;a++) mu[4+i][4+j][a]=om[a-1][i][j].multiply(Rational.of(c3)); }
        return mu; }
    static Rational[] s30Mul(Rational[][][] mu,Rational[] x,Rational[] y) { int n=mu.length; Rational[] r=new Rational[n]; Arrays.fill(r,Rational.ZERO);
        for(int a=0;a<n;a++) if(x[a].signum()!=0) for(int b=0;b<n;b++) if(y[b].signum()!=0) { Rational c=x[a].multiply(y[b]); for(int k=0;k<n;k++) if(mu[a][b][k].signum()!=0) r[k]=r[k].add(c.multiply(mu[a][b][k])); }
        return r; }
    private static Rational[] s30E(int n,int k) { Rational[] e=new Rational[n]; Arrays.fill(e,Rational.ZERO); e[k]=Rational.ONE; return e; }
    private static Rational[] s30Col(RationalMatrix g,int c) { Rational[] v=new Rational[g.rows()]; for(int i=0;i<g.rows();i++) v[i]=g.get(i,c); return v; }
    private static Rational[] s30Apply(RationalMatrix g,Rational[] v) { Rational[] r=new Rational[g.rows()]; for(int i=0;i<g.rows();i++) { Rational s=Rational.ZERO; for(int k=0;k<v.length;k++) if(v[k].signum()!=0) s=s.add(g.get(i,k).multiply(v[k])); r[i]=s; } return r; }
    static List<RationalMatrix> s30Derivations(Rational[][][] mu) { int n=mu.length; List<Rational[]> eq=new ArrayList<>();
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) for(int k=0;k<n;k++) { Rational[] row=new Rational[n*n]; Arrays.fill(row,Rational.ZERO);
            for(int c=0;c<n;c++) { row[k*n+c]=row[k*n+c].add(mu[a][b][c]); row[c*n+a]=row[c*n+a].subtract(mu[c][b][k]); row[c*n+b]=row[c*n+b].subtract(mu[a][c][k]); }
            eq.add(row); }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:new RationalMatrix(eq.toArray(new Rational[0][])).nullspace()) { Rational[][] m=new Rational[n][n]; for(int i=0;i<n;i++) for(int c=0;c<n;c++) m[i][c]=v.get(i*n+c); out.add(new RationalMatrix(m)); }
        return out; }
    static boolean s30IsDer(Rational[][][] mu,RationalMatrix d) { int n=mu.length; for(int a=0;a<n;a++) for(int b=0;b<n;b++) {
            Rational[] l=s30Apply(d,mu[a][b]),r1=s30Mul(mu,s30Col(d,a),s30E(n,b)),r2=s30Mul(mu,s30E(n,a),s30Col(d,b)); for(int k=0;k<n;k++) if(!l[k].equals(r1[k].add(r2[k]))) return false; } return true; }
    static boolean s30IsAut(Rational[][][] mu,RationalMatrix g) { int n=mu.length; for(int a=0;a<n;a++) for(int b=0;b<n;b++) {
            if(!Arrays.equals(s30Apply(g,mu[a][b]),s30Mul(mu,s30Col(g,a),s30Col(g,b)))) return false; } return true; }
    /** N(xy) = N(x)N(y) (N = sum of squares) for all x = e_a + s e_b, y = e_c + t e_d, s,t in {0,1}: a finite necessary test of composition. */
    static boolean s30CompositionOnPairs(Rational[][][] mu) { int n=mu.length;
        for(int a=0;a<n;a++) for(int b=a;b<n;b++) for(int c=0;c<n;c++) for(int d=c;d<n;d++) { Rational[] x=s30E(n,a),y=s30E(n,c); if(b!=a) x[b]=Rational.ONE; if(d!=c) y[d]=Rational.ONE;
            Rational[] p=s30Mul(mu,x,y); Rational np=Rational.ZERO,nx=Rational.ZERO,ny=Rational.ZERO; for(int k=0;k<n;k++) { np=np.add(p[k].multiply(p[k])); nx=nx.add(x[k].multiply(x[k])); ny=ny.add(y[k].multiply(y[k])); }
            if(!np.equals(nx.multiply(ny))) return false; } return true; }
    /** Lift of A in so(V) (derivation) or SO(V) (group, group=true) to R + Lambda^2_eps V + V: identity/zero on R, X on V, induced action on Lambda^2_eps. */
    static RationalMatrix s30Lift(Rational[][][] om,Rational[][] X,boolean group) { Rational[][] m=s30Z(8,8); if(group) m[0][0]=Rational.ONE; Rational q=Rational.of(1,4);
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) m[4+i][4+j]=X[i][j];
        for(int a=0;a<3;a++) { Rational[][] C=group?s30MM(s30MM(X,om[a]),s30T(X)):s30Add(s30MM(X,om[a]),s30MM(om[a],X),-1);
            for(int b=0;b<3;b++) m[1+b][1+a]=s30Tr(s30MM(s30T(om[b]),C)).multiply(q); }
        return new RationalMatrix(m); }
    private static Rational[][] s30Add(Rational[][] a,Rational[][] b,int s) { Rational[][] r=s30Z(a.length,a[0].length); for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) r[i][j]=a[i][j].add(b[i][j].multiply(Rational.of(s))); return r; }
    private static Rational[][] s30Elem(int i,int j) { Rational[][] m=s30Z(4,4); m[i][j]=Rational.ONE; m[j][i]=Rational.of(-1); return m; }
    /** Signed-permutation isomorphism psi from a signed basis table onto the RationalOctonion table (psi(e_a) = sign * e_t), found by propagation from
     * images of the generators e_1, e_2, e_4 and verified on all 64 products; null if none. */
    static int[] s30IsoToOctonion(int[][] src) { int[][] nat=new int[8][8];
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { RationalOctonion p=new RationalOctonion(s30E(8,a)).multiply(new RationalOctonion(s30E(8,b))); Rational[] v=new Rational[8]; for(int i=0;i<8;i++) v[i]=p.coordinate(i); nat[a][b]=s27SignedIndex(new RationalVector(v)); }
        int[] gens={1,2,4};
        for(int c1=-7;c1<=7;c1++) for(int c2=-7;c2<=7;c2++) for(int c3=-7;c3<=7;c3++) { if(c1==0||c2==0||c3==0) continue;
            int[] img=new int[8]; img[0]=1; img[1]=c1>0?c1+1:c1-1; img[2]=c2>0?c2+1:c2-1; img[4]=c3>0?c3+1:c3-1; boolean ok=true,changed=true;
            while(changed && ok) { changed=false; for(int a=0;a<8 && ok;a++) for(int b=0;b<8 && ok;b++) { if(img[a]==0||img[b]==0) continue; int s=src[a][b],k=Math.abs(s)-1;
                    int ia=img[a],ib=img[b],pr=nat[Math.abs(ia)-1][Math.abs(ib)-1]; int val=Integer.signum(s)*Integer.signum(ia)*Integer.signum(ib)*pr;
                    if(img[k]==0) { img[k]=val; changed=true; } else if(img[k]!=val) ok=false; } }
            if(!ok) continue; boolean full=true; Set<Integer> used=new HashSet<>(); for(int a=0;a<8;a++) { if(img[a]==0) full=false; else used.add(Math.abs(img[a])); } if(!full || used.size()!=8) continue;
            boolean hom=true; for(int a=0;a<8 && hom;a++) for(int b=0;b<8 && hom;b++) { int s=src[a][b],k=Math.abs(s)-1; int pr=nat[Math.abs(img[a])-1][Math.abs(img[b])-1];
                if(Integer.signum(s)*img[k]!=Integer.signum(img[a])*Integer.signum(img[b])*pr) hom=false; }
            if(hom) return img; }
        return null; }
    static int[][] s30SignedTable(Rational[][][] mu) { int[][] t=new int[8][8]; for(int a=0;a<8;a++) for(int b=0;b<8;b++) t[a][b]=s27SignedIndex(new RationalVector(mu[a][b])); return t; }
    /** T861/T862/T865/T866/T867/T874 (DA/O ONLY; P1, transferred to P2/P3 only where stated). Derivation certificate for the soldering S_sol from an
     * oriented Euclidean 4-space (V, g, or) with eps = +-1. Input [eps, m, R_1..R_m]: m <= 48 integer 3x3 matrices (row-major) generating a finite group P
     * acting on span(e_0,e_1,e_2) of V; it is embedded in SO(V) as R + det(R) on the fold axis e_3 (m = 0 allowed). Rows (8 columns):
     * 0 T861: [eps, native algebra isomorphic to RationalOctonion (explicit signed-permutation witness verified on all 64 products), dim Der (14),
     *   the six so(V) generators act by derivations, dim of SO(V)-invariant 3-forms on Lambda^2_eps V + V (2), dim of SO(V)-equivariant antisymmetric
     *   products (3), dim normaliser of so(V) in Der (6: no orientation-reversing extension), sign-flipped control c3 = +1 fails composition];
     * 1 T862 for the fold n = e_0+e_1+e_2: [dim stab_Der(n) (8), stab perfect (derived dim 8), stab skew (compact), order-3 central element g in Aut fixing
     *   1 and n and commuting with stab, (g^2+g+1) P_W = 0 and g != 1 (Z3 centre acts faithfully on W: the group is SU(3), not PSU(3)),
     *   dim of the stab-commutant inside End(W) (2 = C), tau (pi-rotation of V with tau n = -n) is an automorphism normalising stab,
     *   tau L_n = -L_n tau on W (u -> -u is antilinear: 3 <-> 3bar)];
     * 2 T865/T866: [Lambda^2_-eps forms a quaternion algebra, it commutes with Lambda^2_eps on V, {1, O+_a, O-_b, O+_a O-_b} span End(V) (16),
     *   dim(span of octonion left/right multiplications by R + Lambda^2_eps restricted to V intersected with Lambda^2_-eps) (0), dim of the part of the
     *   geometric so(V)_- lift commuting with stab (0), dim colour commutant in End(O) (6), the same commuting with L_n (4), its skew part (2)];
     * 3 T867: [skew colour commutant abelian (no compact su(2)), derived dim of the colour commutant (3 = sl(2,R)), J1 = L_n P_(1,n) and J2 = L_n P_W
     *   commute with stab and are skew, tr(L_n J1) (-6), tr(L_n J2) (-18), unimodular charge a on the singlet for b = 1 on the triplet (-3),
     *   Majorana singlet charge 2a (-6), 0];
     * 4 T874 crystal bridge: [|P|, generators orthogonal integer, |P+| (proper), every lift is an automorphism of the soldered algebra, proper lifts fix the
     *   fold e_3 and improper lifts reverse it, dim centraliser of P+ in stab(e_3) = su(3)_n, character prediction dim (R^3)^P+ + dim (Sym^2_0 R^3)^P+,
     *   dim centraliser of P in stab(e_3)]. */
    public static RationalMatrix solderedOctonionStructureCertificate(RationalVector in) {
        if(in.dimension()<2) throw MathFailure.invalid("Supply [eps, m, R_1..R_m]"); int eps=s28Int(in.get(0)),m=s28Int(in.get(1));
        if(eps!=1 && eps!=-1) throw MathFailure.invalid("eps must be +1 or -1"); if(m<0 || m>48) throw MathFailure.invalid("m must be 0..48"); if(in.dimension()!=2+9*m) throw MathFailure.invalid("expected 2 + 9m entries");
        Rational[][][] om=s30Omega(eps),omm=s30Omega(-eps),mu=s30SolderedProduct(eps,-1),flip=s30SolderedProduct(eps,1);
        int[][] tab=s30SignedTable(mu); int[] iso=s30IsoToOctonion(tab);
        List<RationalMatrix> der=s30Derivations(mu); List<RationalMatrix> gens=new ArrayList<>();
        for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) gens.add(s30Lift(om,s30Elem(i,j),false));
        boolean gensDer=true; for(RationalMatrix g:gens) gensDer&=s30IsDer(mu,g);
        int inv3=s30Invariant3Forms(gens),eqProd=s30EquivariantProducts(gens),norm=s30NormaliserDim(der,gens);
        boolean flipFails=!s30CompositionOnPairs(flip),compOk=s30CompositionOnPairs(mu);
        // row 1
        RationalMatrix id8=RationalMatrix.identity(8);
        Rational[] nv=new Rational[8]; Arrays.fill(nv,Rational.ZERO); nv[4]=Rational.ONE; nv[5]=Rational.ONE; nv[6]=Rational.ONE;
        List<RationalMatrix> stab=s30Stab(der,nv); int derived=s25DerivedDim(stab); boolean skew=true; for(RationalMatrix x:stab) skew&=x.transpose().equals(x.scale(Rational.of(-1)));
        RationalMatrix psi=null; boolean gOk=false,gW=false; if(iso!=null) { Rational[][] p=s30Z(8,8); for(int a=0;a<8;a++) p[Math.abs(iso[a])-1][a]=Rational.of(Integer.signum(iso[a])); psi=new RationalMatrix(p); }
        RationalMatrix ln=s30LeftMult(mu,nv),pline=s30LineProjector8(nv),pw=id8.subtract(pline); RationalMatrix gs=null;
        if(psi!=null) { Rational[] un=s30Apply(psi,nv); Rational[] im=new Rational[7]; for(int i=0;i<7;i++) im[i]=un[i+1]; RationalMatrix g=s28OrderThree(new RationalVector(im));
            gs=psi.transpose().multiply(g).multiply(psi); boolean comm=true; for(RationalMatrix x:stab) comm&=x.multiply(gs).equals(gs.multiply(x));
            gOk=s30IsAut(mu,gs) && s29Order(gs,3)==3 && Arrays.equals(s30Apply(gs,nv),nv) && Arrays.equals(s30Apply(gs,s30E(8,0)),s30E(8,0)) && comm;
            gW=gs.multiply(gs).add(gs).add(id8).multiply(pw).equals(new RationalMatrix(s30Z(8,8))) && !gs.equals(id8); }
        // commutant ∩ End(W) = P_W comm P_W (the trivial and W isotypic components are separate)
        List<RationalMatrix> wEnd=new ArrayList<>(); for(RationalMatrix x:s26Commutant(stab,8)) wEnd.add(pw.multiply(x).multiply(pw));
        int wComm=s30SpanDim(wEnd);
        Rational[][] Pp=s30Z(4,4); Rational third=Rational.of(1,3); for(int i=0;i<3;i++) for(int j=0;j<3;j++) Pp[i][j]=third; Pp[3][3]=Rational.ONE;
        Rational[][] Q=s30Add(s30Id(4),Pp,-2); RationalMatrix tau=s30Lift(om,Q,true); boolean tauOk=s30IsAut(mu,tau) && Arrays.equals(s30Apply(tau,nv),s30Neg(nv));
        for(RationalMatrix x:stab) { RationalMatrix y=tau.multiply(x).multiply(tau); List<RationalMatrix> sp=new ArrayList<>(stab); sp.add(y); tauOk&=s30SpanDim(sp)==stab.size(); }
        boolean anti=tau.multiply(ln).multiply(pw).equals(ln.multiply(tau).multiply(pw).scale(Rational.of(-1)));
        // row 2
        boolean quat=true,commPM=true; for(int a=0;a<3;a++) { quat&=Arrays.deepEquals(s30MM(omm[a],omm[a]),s30Add(s30Z(4,4),s30Id(4),-1));
            for(int b=0;b<3;b++) { commPM&=Arrays.deepEquals(s30MM(om[a],omm[b]),s30MM(omm[b],om[a])); if(a!=b) { Rational[][] pr=s30MM(omm[a],omm[b]); boolean found=false; for(int c=0;c<3;c++) found|=Arrays.deepEquals(pr,omm[c])||Arrays.deepEquals(pr,s30Add(s30Z(4,4),omm[c],-1)); quat&=found; } } }
        List<RationalMatrix> endV=new ArrayList<>(); endV.add(new RationalMatrix(s30Id(4))); for(int a=0;a<3;a++) { endV.add(new RationalMatrix(om[a])); endV.add(new RationalMatrix(omm[a])); for(int b=0;b<3;b++) endV.add(new RationalMatrix(s30MM(om[a],omm[b]))); }
        List<RationalMatrix> mults=new ArrayList<>(); for(int a=0;a<4;a++) { mults.add(s30Block(s30LeftMult(mu,s30E(8,a)))); mults.add(s30Block(s30RightMult(mu,s30E(8,a)))); }
        List<RationalMatrix> minus=new ArrayList<>(); for(int a=0;a<3;a++) minus.add(new RationalMatrix(omm[a]));
        List<RationalMatrix> union=new ArrayList<>(mults); union.addAll(minus); int inter=s30SpanDim(mults)+3-s30SpanDim(union);
        List<RationalMatrix> soMinus=new ArrayList<>(); for(int a=0;a<3;a++) soMinus.add(s30Lift(om,omm[a],false));
        int soMinusComm=s26CommutantWithin(soMinus,stab).size();
        List<RationalMatrix> comm=s26Commutant(stab,8); List<RationalMatrix> stabL=new ArrayList<>(stab); stabL.add(ln); List<RationalMatrix> commL=s26Commutant(stabL,8);
        List<RationalMatrix> skewL=s30SkewPart(commL);
        // row 3
        boolean abel=true; for(RationalMatrix x:skewL) for(RationalMatrix y:skewL) abel&=x.multiply(y).equals(y.multiply(x));
        RationalMatrix j1=ln.multiply(pline),j2=ln.multiply(pw); boolean jOk=true; for(RationalMatrix x:stab) jOk&=x.multiply(j1).equals(j1.multiply(x)) && x.multiply(j2).equals(j2.multiply(x));
        jOk&=j1.transpose().equals(j1.scale(Rational.of(-1))) && j2.transpose().equals(j2.scale(Rational.of(-1)));
        Rational t1=s29Trace(ln.multiply(j1)),t2=s29Trace(ln.multiply(j2)); Rational a=t2.divide(t1).negate();
        // row 4: crystal bridge
        Rational[] row4=new Rational[8]; Arrays.fill(row4,Rational.ZERO);
        if(m>0) { List<Rational[][]> gen3=new ArrayList<>(); boolean orth=true;
            for(int k=0;k<m;k++) { Rational[][] r=s30Z(3,3); for(int i=0;i<3;i++) for(int j=0;j<3;j++) r[i][j]=Rational.of(s28Int(in.get(2+9*k+3*i+j))); orth&=Arrays.deepEquals(s30MM(r,s30T(r)),s30Id(3)); gen3.add(r); }
            if(!orth) throw MathFailure.invalid("generators must be orthogonal integer matrices in the orthonormal frame of V");
            List<Rational[][]> grp=s30Closure3(gen3); int proper=0; boolean autOk=true,fold=true; List<RationalMatrix> lifts=new ArrayList<>(),plifts=new ArrayList<>(); Rational chi=Rational.ZERO;
            Rational[] e3=s30E(8,7);
            for(Rational[][] r:grp) { int det=s30Det3(r); Rational[][] q4=s30Z(4,4); for(int i=0;i<3;i++) for(int j=0;j<3;j++) q4[i][j]=r[i][j]; q4[3][3]=Rational.of(det);
                RationalMatrix L=s30Lift(om,q4,true); autOk&=s30IsAut(mu,L); lifts.add(L); Rational[] img=s30Apply(L,e3);
                if(det==1) { proper++; plifts.add(L); fold&=Arrays.equals(img,e3); Rational tr=s30Tr(r),tr2=s30Tr(s30MM(r,r)); chi=chi.add(tr).add(tr2.add(tr.multiply(tr)).divide(Rational.of(2))).subtract(Rational.ONE); }
                else fold&=Arrays.equals(img,s30Neg(e3)); }
            List<RationalMatrix> stab3=s30Stab(der,e3);
            row4=new Rational[]{Rational.of(grp.size()),flag(orth),Rational.of(proper),flag(autOk),flag(fold),Rational.of(s26CommutantWithin(stab3,plifts).size()),chi.divide(Rational.of(proper)),Rational.of(s26CommutantWithin(stab3,lifts).size())}; }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(eps),flag(iso!=null && compOk),Rational.of(der.size()),flag(gensDer),Rational.of(inv3),Rational.of(eqProd),Rational.of(norm),flag(flipFails)},
            {Rational.of(stab.size()),Rational.of(derived),flag(skew),flag(gOk),flag(gW),Rational.of(wComm),flag(tauOk),flag(anti)},
            {flag(quat),flag(commPM),Rational.of(s30SpanDim(endV)),Rational.of(inter),Rational.of(soMinusComm),Rational.of(comm.size()),Rational.of(commL.size()),Rational.of(skewL.size())},
            {flag(abel),Rational.of(s25DerivedDim(comm)),flag(jOk),t1,t2,a,a.multiply(Rational.of(2)),Rational.ZERO},
            row4}); }
    private static Rational[][] s30Id(int n) { Rational[][] m=s30Z(n,n); for(int i=0;i<n;i++) m[i][i]=Rational.ONE; return m; }
    private static Rational[] s30Neg(Rational[] v) { Rational[] r=new Rational[v.length]; for(int i=0;i<v.length;i++) r[i]=v[i].negate(); return r; }
    private static int s30Det3(Rational[][] r) { Rational d=r[0][0].multiply(r[1][1].multiply(r[2][2]).subtract(r[1][2].multiply(r[2][1]))).subtract(r[0][1].multiply(r[1][0].multiply(r[2][2]).subtract(r[1][2].multiply(r[2][0])))).add(r[0][2].multiply(r[1][0].multiply(r[2][1]).subtract(r[1][1].multiply(r[2][0])))); return d.signum(); }
    private static List<Rational[][]> s30Closure3(List<Rational[][]> gens) { List<Rational[][]> all=new ArrayList<>(); Set<String> seen=new HashSet<>(); all.add(s30Id(3)); seen.add(Arrays.deepToString(s30Id(3)));
        for(int i=0;i<all.size();i++) for(Rational[][] g:gens) { Rational[][] y=s30MM(g,all.get(i)); if(seen.add(Arrays.deepToString(y))) { all.add(y); if(all.size()>96) throw MathFailure.invalid("group order exceeds 96"); } } return all; }
    static List<RationalMatrix> s30Stab(List<RationalMatrix> der,Rational[] v) { Rational[][] eq=new Rational[v.length][der.size()]; for(int i=0;i<v.length;i++) for(int a=0;a<der.size();a++) eq[i][a]=s30Apply(der.get(a),v)[i];
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector x:new RationalMatrix(eq).nullspace()) out.add(s25Combine(der,x)); return out; }
    static RationalMatrix s30LeftMult(Rational[][][] mu,Rational[] x) { int n=mu.length; Rational[][] m=s30Z(n,n); for(int c=0;c<n;c++) { Rational[] p=s30Mul(mu,x,s30E(n,c)); for(int i=0;i<n;i++) m[i][c]=p[i]; } return new RationalMatrix(m); }
    static RationalMatrix s30RightMult(Rational[][][] mu,Rational[] x) { int n=mu.length; Rational[][] m=s30Z(n,n); for(int c=0;c<n;c++) { Rational[] p=s30Mul(mu,s30E(n,c),x); for(int i=0;i<n;i++) m[i][c]=p[i]; } return new RationalMatrix(m); }
    private static RationalMatrix s30Block(RationalMatrix x) { Rational[][] m=s30Z(4,4); for(int i=0;i<4;i++) for(int j=0;j<4;j++) m[i][j]=x.get(4+i,4+j); return new RationalMatrix(m); }
    private static RationalMatrix s30LineProjector8(Rational[] u) { Rational n2=Rational.ZERO; for(int i=1;i<8;i++) n2=n2.add(u[i].multiply(u[i])); Rational[][] m=s30Z(8,8); m[0][0]=Rational.ONE;
        for(int i=1;i<8;i++) for(int j=1;j<8;j++) m[i][j]=u[i].multiply(u[j]).divide(n2); return new RationalMatrix(m); }
    static int s30SpanDim(List<RationalMatrix> xs) { if(xs.isEmpty()) return 0; List<RationalVector> v=new ArrayList<>(); for(RationalMatrix x:xs) v.add(s24Flat(x)); return rankOf(v,null); }
    private static List<RationalMatrix> s30SkewPart(List<RationalMatrix> space) { List<RationalVector> im=new ArrayList<>(); for(RationalMatrix x:space) im.add(s24Flat(x.add(x.transpose())));
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector c:s25Kernel(im)) out.add(s25Combine(space,c)); return out; }
    /** dim of 3-forms on the 7-space (indices 1..7 of the 8x8 generators) annihilated by every generator. */
    private static int s30Invariant3Forms(List<RationalMatrix> gens) { List<int[]> tr=new ArrayList<>(); for(int i=0;i<7;i++) for(int j=i+1;j<7;j++) for(int k=j+1;k<7;k++) tr.add(new int[]{i,j,k});
        List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:gens) for(int[] t:tr) { Rational[] row=new Rational[35]; Arrays.fill(row,Rational.ZERO);
            for(int pos=0;pos<3;pos++) for(int l=0;l<7;l++) { Rational c=g.get(1+l,1+t[pos]); if(c.signum()==0) continue; int[] s=t.clone(); s[pos]=l; int sg=s30SortSign(s); if(sg==0) continue;
                int ix=s30TripleIndex(tr,s); row[ix]=row[ix].add(c.multiply(Rational.of(sg))); }
            rows.add(row); }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size(); }
    private static int s30SortSign(int[] s) { int sg=1; for(int i=0;i<s.length;i++) for(int j=i+1;j<s.length;j++) { if(s[i]==s[j]) return 0; if(s[i]>s[j]) { int t=s[i]; s[i]=s[j]; s[j]=t; sg=-sg; } } return sg; }
    private static int s30TripleIndex(List<int[]> tr,int[] s) { for(int i=0;i<tr.size();i++) if(Arrays.equals(tr.get(i),s)) return i; throw MathFailure.undefined("triple"); }
    /** dim of antisymmetric bilinear maps P: E x E -> E (E = indices 1..7) with g P(x,y) = P(gx,y) + P(x,gy) for every generator g. */
    private static int s30EquivariantProducts(List<RationalMatrix> gens) { int n=7; int[][] pix=new int[n][n]; int cnt=0; for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) { pix[i][j]=cnt; pix[j][i]=cnt; cnt++; }
        int N=cnt*n; List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:gens) for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) for(int k=0;k<n;k++) { Rational[] row=new Rational[N]; Arrays.fill(row,Rational.ZERO);
            for(int l=0;l<n;l++) { Rational c=g.get(1+k,1+l); if(c.signum()!=0) row[pix[i][j]*n+l]=row[pix[i][j]*n+l].add(c);
                Rational ci=g.get(1+l,1+i); if(ci.signum()!=0 && l!=j) { int sg=l<j?1:-1; row[pix[l][j]*n+k]=row[pix[l][j]*n+k].subtract(ci.multiply(Rational.of(sg))); }
                Rational cj=g.get(1+l,1+j); if(cj.signum()!=0 && l!=i) { int sg=i<l?1:-1; row[pix[i][l]*n+k]=row[pix[i][l]*n+k].subtract(cj.multiply(Rational.of(sg))); } }
            rows.add(row); }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size(); }
    /** dim {X in span(der) : [X, g] in span(gens) for every g in gens}. */
    private static int s30NormaliserDim(List<RationalMatrix> der,List<RationalMatrix> gens) { int nd=der.size(),ng=gens.size(),N=nd+ng*ng; List<Rational[]> rows=new ArrayList<>();
        for(int gi=0;gi<ng;gi++) for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Rational[] row=new Rational[N]; Arrays.fill(row,Rational.ZERO);
            for(int a=0;a<nd;a++) { RationalMatrix c=der.get(a).multiply(gens.get(gi)).subtract(gens.get(gi).multiply(der.get(a))); row[a]=c.get(i,j); }
            for(int t=0;t<ng;t++) row[nd+gi*ng+t]=gens.get(t).get(i,j).negate(); rows.add(row); }
        List<RationalVector> ns=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace(); List<RationalVector> proj=new ArrayList<>();
        for(RationalVector v:ns) { Rational[] p=new Rational[nd]; for(int a=0;a<nd;a++) p[a]=v.get(a); proj.add(new RationalVector(p)); } return proj.isEmpty()?0:rankOf(proj,null); }
    // ---- T863 (Two-Tier ONLY): graded lifts of octonion-factor maps to the actual RationalDixonZ2 ----
    private static final long S30P=2147483629L;
    /** Rows of a sparse integer linear system are reduced modulo a prime to select a set of Q-independent rows; the exact nullspace of the selected rows
     * is returned. Independence mod p implies independence over Q, so the result CONTAINS the nullspace of the full system; callers verify it exactly. */
    private static List<RationalVector> s30SelectedNullspace(List<long[]> rows,int n) { List<long[]> piv=new ArrayList<>(); List<Integer> pcol=new ArrayList<>(); List<long[]> keep=new ArrayList<>();
        for(long[] r0:rows) { long[] r=new long[n]; for(int i=0;i<n;i++) r[i]=Math.floorMod(r0[i],S30P);
            for(int k=0;k<piv.size();k++) { int c=pcol.get(k); if(r[c]==0) continue; long f=r[c]; long[] p=piv.get(k); for(int i=0;i<n;i++) if(p[i]!=0) r[i]=Math.floorMod(r[i]-mulmod(f,p[i]),S30P); }
            int c=-1; for(int i=0;i<n;i++) if(r[i]!=0) { c=i; break; } if(c<0) continue;
            long inv=powmod(r[c],S30P-2); for(int i=0;i<n;i++) r[i]=mulmod(r[i],inv); piv.add(r); pcol.add(c); keep.add(r0); if(piv.size()==n) break; }
        if(keep.isEmpty()) { List<RationalVector> all=new ArrayList<>(); for(int i=0;i<n;i++) all.add(unitVector(n,i)); return all; }
        Rational[][] m=new Rational[keep.size()][n]; for(int i=0;i<keep.size();i++) for(int j=0;j<n;j++) m[i][j]=Rational.of(keep.get(i)[j]); return new RationalMatrix(m).nullspace(); }
    private static long mulmod(long a,long b) { return java.math.BigInteger.valueOf(a).multiply(java.math.BigInteger.valueOf(b)).mod(java.math.BigInteger.valueOf(S30P)).longValue(); }
    private static long powmod(long a,long e) { return java.math.BigInteger.valueOf(a).modPow(java.math.BigInteger.valueOf(e),java.math.BigInteger.valueOf(S30P)).longValue(); }
    /** X0 on the realified Dixon basis for unknowns (M: 64 entries acting on the octonion index of every basis element; z: 64 block-0 coordinates
     * giving the extra right multiplication b U -> (b z) U on the odd block). Returns for basis element x the list {target, unknown, coefficient}. */
    private static List<int[]> s30X0(int[][] t,int x) { List<int[]> out=new ArrayList<>(); int blk=x/64,rest=x%64,q=(rest/2)/8,o=(rest/2)%8,p=rest%2;
        for(int o2=0;o2<8;o2++) out.add(new int[]{s27Real(blk,q,o2,p),o2*8+o,1});
        if(blk==1) for(int k=0;k<64;k++) { int s=t[rest][k],c=Math.abs(s)-1; out.add(new int[]{64+c,64+k,Integer.signum(s)}); }
        return out; }
    private static void s30Acc(Map<Integer,long[]> rows,int tgt,int unk,long c,int n) { long[] r=rows.computeIfAbsent(tgt,k->new long[n]); r[unk]+=c; }
    private static List<long[]> s30DerRows(int[][] t,int x,int y) { int n=128; Map<Integer,long[]> rows=new HashMap<>(); int s=t[x][y],c=Math.abs(s)-1;
        for(int[] e:s30X0(t,c)) s30Acc(rows,e[0],e[1],(long)Integer.signum(s)*e[2],n);
        for(int[] e:s30X0(t,x)) { int v=t[e[0]][y]; s30Acc(rows,Math.abs(v)-1,e[1],-(long)Integer.signum(v)*e[2],n); }
        for(int[] e:s30X0(t,y)) { int v=t[x][e[0]]; s30Acc(rows,Math.abs(v)-1,e[1],-(long)Integer.signum(v)*e[2],n); }
        List<long[]> out=new ArrayList<>(); for(long[] r:rows.values()) { boolean nz=false; for(long v:r) if(v!=0) { nz=true; break; } if(nz) out.add(r); } return out; }
    /** Linear (one odd factor) lift equations for Phi = g on the octonion index of A and b U -> (g b) w U, unknown w in A (64). g has rational entries scaled by den. */
    private static List<long[]> s30TwistRows(int[][] t,long[][] g,long den,int x,int y) { int n=64; Map<Integer,long[]> rows=new HashMap<>(); int s=t[x][y],c=Math.abs(s)-1;
        // Phi(e_c) for c odd: sum_{o2} g[o2][o] * (e_(c0 with o2) w) U
        for(long[] e:s30PhiOdd(t,g,c)) s30Acc(rows,(int)e[0],(int)e[1],Integer.signum(s)*e[2]*den,n);
        if(x<64) { for(long[] ga:s30PhiEven(g,x)) for(long[] e:s30PhiOdd(t,g,y)) { int v=t[(int)ga[0]][(int)e[0]]; s30Acc(rows,Math.abs(v)-1,(int)e[1],-Integer.signum(v)*ga[1]*e[2],n); } }
        else { for(long[] e:s30PhiOdd(t,g,x)) for(long[] gc:s30PhiEven(g,y)) { int v=t[(int)e[0]][(int)gc[0]]; s30Acc(rows,Math.abs(v)-1,(int)e[1],-Integer.signum(v)*gc[1]*e[2],n); } }
        // g = G/den: the left side carries G once and the right side G twice, so the left side is multiplied by den
        List<long[]> out=new ArrayList<>(); for(long[] r:rows.values()) { boolean nz=false; for(long v:r) if(v!=0) { nz=true; break; } if(nz) out.add(r); } return out; }
    private static List<long[]> s30PhiEven(long[][] g,int x) { List<long[]> out=new ArrayList<>(); int blk=x/64,rest=x%64,q=(rest/2)/8,o=(rest/2)%8,p=rest%2;
        for(int o2=0;o2<8;o2++) if(g[o2][o]!=0) out.add(new long[]{s27Real(blk,q,o2,p),g[o2][o]}); return out; }
    private static List<long[]> s30PhiOdd(int[][] t,long[][] g,int x) { List<long[]> out=new ArrayList<>(); int rest=x%64;
        for(long[] a:s30PhiEven(g,rest)) for(int k=0;k<64;k++) { int s=t[(int)a[0]][k]; out.add(new long[]{64+Math.abs(s)-1,k,Integer.signum(s)*a[1]}); } return out; }
    /** T863 (Two-Tier ONLY; P4, transferred to P5/P6 only with a supplied soldering). Classification of graded lifts of octonion-factor maps to the actual
     * nonassociative RationalDixonZ2 product (a+bU)(c+dU) = (ac + b alpha(d)) + (ad + b alpha(c))U, alpha = parity on H l. Input u' (7 imaginary octonion
     * coordinates, |u'|^2 = 3 r^2, r rational); g = the order-3 element of SU(3)_u' (class C_2) on the octonion factor. Rows (8 columns):
     * 0 group level: [g is an octonion automorphism, [g, alpha] = 0, alpha-parity of u' (1 even, -1 odd, 0 mixed), dim of {w in A : Phi(a) = g a,
     *   Phi(bU) = ((g b) w)U satisfies every Dixon product equation with exactly one odd factor} (exact nullspace of mod-p selected rows, verified on all 8192
     *   mixed basis pairs), that verification holds, w = 1 gives a Dixon automorphism on all 16384 basis pairs (only tested when [g,alpha] = 0), every
     *   solution w lies in the centre C, 0];
     * 1 derivation level: [dim of octonion-index maps M (any 8x8) admitting z in A such that X0 = M on A, b U -> (M b + b z) U is a Dixon derivation,
     *   rank of the z-part, nullspace verified on all 16384 basis pairs, every liftable M commutes with alpha, every liftable M is an octonion derivation,
     *   dim stab_Der(O)(u') (8), dim of stab(u') intersected with the liftable maps (su(3)_u' realised by graded Dixon derivations), 0].
     * The general theorem (any graded lift of 1 (x) 1 (x) g or 1 (x) 1 (x) D needs [g, alpha] = 0, resp. [D, alpha] = 0) is proved in
     * TASK861_PLUS_MATHEMATICAL_RESULTS.md; this certificate verifies the finite systems on the actual product table. */
    public static RationalMatrix dixonGradedLiftClassificationCertificate(RationalVector in) {
        if(in.dimension()!=7) throw MathFailure.invalid("Supply u' (7 imaginary octonion coordinates)");
        RationalMatrix g=s28OrderThree(in); int[][] t=s27ProductTable();
        long den=1; for(int i=0;i<8;i++) for(int j=0;j<8;j++) den=lcm(den,g.get(i,j).denominator().longValueExact());
        long[][] G=new long[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) G[i][j]=g.get(i,j).multiply(Rational.of(den)).numerator().longValueExact();
        int[] al={1,1,1,1,-1,-1,-1,-1}; boolean commA=true; for(int i=0;i<8;i++) for(int j=0;j<8;j++) if(G[i][j]!=0 && al[i]!=al[j]) commA=false;
        boolean even=true,odd=true; for(int i=0;i<7;i++) if(in.get(i).signum()!=0) { if(i+1>=4) even=false; else odd=false; }
        // group level
        List<int[]> mixed=new ArrayList<>(); for(int x=0;x<64;x++) for(int y=64;y<128;y++) { mixed.add(new int[]{x,y}); mixed.add(new int[]{y,x}); }
        List<long[]> sel=new ArrayList<>(); for(int k=0;k<900;k++) { int[] p=mixed.get((int)((k*7919L+13)%mixed.size())); sel.addAll(s30TwistRows(t,G,den,p[0],p[1])); }
        List<RationalVector> wsol=s30SelectedNullspace(sel,64); boolean wVer=true;
        for(int[] p:mixed) { for(long[] r:s30TwistRows(t,G,den,p[0],p[1])) for(RationalVector v:wsol) { Rational s=Rational.ZERO; for(int i=0;i<64;i++) if(r[i]!=0) s=s.add(v.get(i).multiply(Rational.of(r[i]))); if(s.signum()!=0) wVer=false; } if(!wVer) break; }
        boolean inC=true; for(RationalVector v:wsol) for(int i=2;i<64;i++) if(v.get(i).signum()!=0) inC=false;
        boolean wOne=false; if(commA) { wOne=true; for(int x=0;x<128 && wOne;x++) for(int y=0;y<128 && wOne;y++) { int s=t[x][y],c=Math.abs(s)-1;
                    long[] lhs=new long[128],rhs=new long[128]; for(long[] e:s30PhiEven(G,c)) lhs[(int)e[0]]+=Integer.signum(s)*e[1]*den;
                    for(long[] a:s30PhiEven(G,x)) for(long[] b:s30PhiEven(G,y)) { int v=t[(int)a[0]][(int)b[0]]; rhs[Math.abs(v)-1]+=Integer.signum(v)*a[1]*b[1]; }
                    wOne=Arrays.equals(lhs,rhs); } }
        // derivation level
        List<long[]> dsel=new ArrayList<>(); for(int k=0;k<1500;k++) { int idx=(int)((k*7919L)%16384); dsel.addAll(s30DerRows(t,idx/128,idx%128)); }
        List<RationalVector> dsol=s30SelectedNullspace(dsel,128); boolean dVer=true;
        for(RationalVector v:dsol) { long sc=1; for(int i=0;i<128;i++) sc=lcm(sc,v.get(i).denominator().longValueExact()); long[] vi=new long[128]; for(int i=0;i<128;i++) vi[i]=v.get(i).multiply(Rational.of(sc)).numerator().longValueExact();
            long[][] X=new long[128][128]; for(int c=0;c<128;c++) for(int[] e:s30X0(t,c)) X[e[0]][c]+=vi[e[1]]*e[2];
            for(int x=0;x<128 && dVer;x++) for(int y=0;y<128 && dVer;y++) { int s=t[x][y],c=Math.abs(s)-1; long[] d=new long[128]; for(int i=0;i<128;i++) d[i]=Integer.signum(s)*X[i][c];
                for(int i=0;i<128;i++) { if(X[i][x]!=0) { int u=t[i][y]; d[Math.abs(u)-1]-=Integer.signum(u)*X[i][x]; } if(X[i][y]!=0) { int u=t[x][i]; d[Math.abs(u)-1]-=Integer.signum(u)*X[i][y]; } }
                for(long z:d) if(z!=0) { dVer=false; break; } } }
        List<RationalMatrix> Ms=new ArrayList<>(); List<RationalVector> zs=new ArrayList<>();
        for(RationalVector v:dsol) { Rational[][] m=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) m[i][j]=v.get(i*8+j); Ms.add(new RationalMatrix(m)); Rational[] z=new Rational[64]; for(int i=0;i<64;i++) z[i]=v.get(64+i); zs.add(new RationalVector(z)); }
        int mDim=s30SpanDim(Ms),zRank=zs.isEmpty()?0:rankOf(zs,null); boolean mAlpha=true,mDer=true; RationalMatrix A=s28Diag(1,1,1,1,-1,-1,-1,-1);
        for(RationalMatrix M:Ms) { mAlpha&=M.multiply(A).equals(A.multiply(M)); mDer&=s30IsOctDer(M); }
        List<RationalMatrix> der=octonionDerivations(); Rational[] uo=new Rational[8]; uo[0]=Rational.ZERO; for(int i=0;i<7;i++) uo[i+1]=in.get(i);
        List<RationalMatrix> stab=s30Stab(der,uo); List<RationalMatrix> un=new ArrayList<>(stab); un.addAll(Ms); int inter=stab.size()+mDim-s30SpanDim(un);
        return new RationalMatrix(new Rational[][]{
            {flag(s28OctAut(g)),flag(commA),Rational.of(even?1:odd?-1:0),Rational.of(wsol.size()),flag(wVer),flag(wOne),flag(inC),Rational.ZERO},
            {Rational.of(mDim),Rational.of(zRank),flag(dVer),flag(mAlpha),flag(mDer),Rational.of(stab.size()),Rational.of(inter),Rational.ZERO}}); }
    private static long lcm(long a,long b) { return a/java.math.BigInteger.valueOf(a).gcd(java.math.BigInteger.valueOf(b)).longValue()*b; }
    private static boolean s30IsOctDer(RationalMatrix d) { for(int a=0;a<8;a++) for(int b=0;b<8;b++) { RationalOctonion ea=new RationalOctonion(s30E(8,a)),eb=new RationalOctonion(s30E(8,b));
            RationalOctonion p=ea.multiply(eb); Rational[] pv=new Rational[8]; for(int i=0;i<8;i++) pv[i]=p.coordinate(i);
            RationalOctonion l=new RationalOctonion(s30Apply(d,pv)),r=new RationalOctonion(s30Col(d,a)).multiply(eb).add(ea.multiply(new RationalOctonion(s30Col(d,b))));
            if(!l.equals(r)) return false; } return true; }

    // ===================== Session 31 (T876, T877, T881, T886/T887, T878/T891-T893): native DA/O carrier and Two-Tier module escape =====================
    // The carrier A = C (x) H (x) O is built from the NATIVE soldered octonion product s30SolderedProduct(eps,-1) (metric + orientation), not from a
    // replaced associative product. Basis index (p,q,o) = p*32 + q*8 + o (p in Z/2 complex unit, q in H, o in O). The Two-Tier algebra is the actual
    // s27 Dixon table (C (x) H (x) O crossed with Z/2 by the CD parity alpha), basis (b,q,o,p) = ((b*4+q)*8+o)*2+p.
    private static final long S31P=2147483629L;
    private static long s31Inv(long a) { return java.math.BigInteger.valueOf(Math.floorMod(a,S31P)).modInverse(java.math.BigInteger.valueOf(S31P)).longValueExact(); }
    /** Incremental GF(p) row space with exact independence tests (p = 2147483629); rank mod p is a LOWER bound for the rational rank, so the
     * nullity mod p is an UPPER bound. Combined with explicit witnesses this certifies the exact dimensions. */
    private static final class S31Span {
        final int n; final List<long[]> piv=new ArrayList<>(); final List<Integer> col=new ArrayList<>();
        S31Span(int n) { this.n=n; }
        private long[] reduce(int[] v) { long[] r=new long[n]; for(int i=0;i<n;i++) r[i]=Math.floorMod((long)v[i],S31P);
            for(int k=0;k<col.size();k++) { int c=col.get(k); long f=r[c]; if(f!=0) { long[] p=piv.get(k); for(int j=0;j<n;j++) r[j]=Math.floorMod(r[j]-f*p[j],S31P); } }
            return r; }
        boolean add(int[] v) { long[] r=reduce(v); int nz=-1; for(int j=0;j<n;j++) if(r[j]!=0) { nz=j; break; } if(nz<0) return false;
            long inv=s31Inv(r[nz]); for(int j=0;j<n;j++) r[j]=Math.floorMod(r[j]*inv,S31P); piv.add(r); col.add(nz); return true; }
        boolean inSpan(int[] v) { long[] r=reduce(v); for(long x:r) if(x!=0) return false; return true; }
        int rank() { return piv.size(); }
    }
    private static int s31RankModpDense(long[] g,int n) { S31Span s=new S31Span(n); for(int i=0;i<n;i++) { int[] row=new int[n]; for(int j=0;j<n;j++) row[j]=(int)Math.floorMod(g[i*n+j],S31P); s.add(row); } return s.rank(); }
    private static int[] s31Basis(int n,int i) { int[] v=new int[n]; v[i]=1; return v; }
    private static int[] s31Mulv(int[][] t,int[] x,int[] y) { int n=t.length; int[] r=new int[n];
        for(int a=0;a<n;a++) if(x[a]!=0) for(int b=0;b<n;b++) if(y[b]!=0) { int v=t[a][b]; r[Math.abs(v)-1]+=x[a]*y[b]*Integer.signum(v); } return r; }
    private static int[] s31MulRight(int[][] t,int[] v,int a) { int n=t.length; int[] r=new int[n];
        for(int i=0;i<n;i++) if(v[i]!=0) { int u=t[i][a]; r[Math.abs(u)-1]+=v[i]*Integer.signum(u); } return r; }
    private static int[] s31MulLeft(int[][] t,int a,int[] v) { int n=t.length; int[] r=new int[n];
        for(int i=0;i<n;i++) if(v[i]!=0) { int u=t[a][i]; r[Math.abs(u)-1]+=v[i]*Integer.signum(u); } return r; }
    private static int[] s31Comm(int[][] t,int[] x,int[] y) { int[] p=s31Mulv(t,x,y),q=s31Mulv(t,y,x); for(int i=0;i<p.length;i++) p[i]-=q[i]; return p; }
    private static int[][] s31Left(int[][] t,int a) { int n=t.length; int[][] m=new int[n][n]; for(int c=0;c<n;c++) { int u=t[a][c]; m[Math.abs(u)-1][c]+=Integer.signum(u); } return m; }
    private static int[][] s31Right(int[][] t,int a) { int n=t.length; int[][] m=new int[n][n]; for(int c=0;c<n;c++) { int u=t[c][a]; m[Math.abs(u)-1][c]+=Integer.signum(u); } return m; }
    private static void s31GramAdd(long[] g,int n,int k1,int k3,long c1,long c2) { g[k1*n+k1]+=c1*c1; g[k3*n+k3]+=c2*c2; g[k1*n+k3]+=c1*c2; g[k3*n+k1]+=c2*c1; }
    /** Rank of the right-nucleus Gram matrix sum (s L_ab - L_a L_b)^T (s L_ab - L_a L_b), so nullity = dim Nuc_r. */
    private static int s31NucleusRank(int[][] t) { int n=t.length; long[] g=new long[n*n];
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int vab=t[a][b],sab=Integer.signum(vab),ab=Math.abs(vab)-1;
            for(int c=0;c<n;c++) { int v1=t[ab][c],s1=Integer.signum(v1),k1=Math.abs(v1)-1; int v2=t[b][c],s2=Integer.signum(v2),k2=Math.abs(v2)-1;
                int v3=t[a][k2],s3=Integer.signum(v3),k3=Math.abs(v3)-1; s31GramAdd(g,n,k1,k3,(long)sab*s1,-(long)s2*s3); } }
        return s31RankModpDense(g,n); }
    /** Rank of the centre Gram matrix sum (R_b - L_b)^T (R_b - L_b), so nullity = dim Z. */
    private static int s31CentreRank(int[][] t) { int n=t.length; long[] g=new long[n*n];
        for(int b=0;b<n;b++) for(int c=0;c<n;c++) { int v1=t[c][b],s1=Integer.signum(v1),k1=Math.abs(v1)-1; int v2=t[b][c],s2=Integer.signum(v2),k2=Math.abs(v2)-1;
            s31GramAdd(g,n,k1,k2,(long)s1,-(long)s2); }
        return s31RankModpDense(g,n); }
    private static boolean s31Nuclear(int[][] t,int[] c) { int n=t.length;
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int v=t[a][b],s=Integer.signum(v),ab=Math.abs(v)-1;
            int[] l=s31MulLeft(t,ab,c); if(s<0) for(int i=0;i<n;i++) l[i]=-l[i];
            int[] r=s31MulLeft(t,a,s31MulLeft(t,b,c)); for(int i=0;i<n;i++) if(l[i]!=r[i]) return false; }
        return true; }
    private static boolean s31Central(int[][] t,int c) { int n=t.length;
        for(int b=0;b<n;b++) { int[] cb=s31MulRight(t,s31Basis(n,c),b),bc=s31MulLeft(t,b,s31Basis(n,c));
            for(int i=0;i<n;i++) if(cb[i]!=bc[i]) return false; } return true; }
    /** Dimension of the two-sided ideal generated by one basis element, computed in GF(p) (a mod-p ideal that reaches n IS the whole algebra). */
    private static int s31IdealDim(int[][] t,int gen) { int n=t.length; S31Span span=new S31Span(n); List<int[]> basis=new ArrayList<>();
        int[] e=s31Basis(n,gen); span.add(e); basis.add(e); boolean changed=true;
        while(changed && span.rank()<n) { changed=false; int sz=basis.size();
            for(int bi=0;bi<sz;bi++) { int[] v=basis.get(bi);
                for(int a=0;a<n;a++) { int[] w=s31MulRight(t,v,a); if(span.add(w)) { basis.add(w); changed=true; }
                    int[] z=s31MulLeft(t,a,v); if(span.add(z)) { basis.add(z); changed=true; } } } }
        return span.rank(); }
    private static boolean s31Associative(int[][] t,int max) { int n=t.length;
        for(int a=0;a<Math.min(n,max);a++) for(int b=0;b<Math.min(n,max);b++) for(int c=0;c<Math.min(n,max);c++) {
            int[] l=s31Mulv(t,s31Mulv(t,s31Basis(n,a),s31Basis(n,b)),s31Basis(n,c));
            int[] r=s31Mulv(t,s31Basis(n,a),s31Mulv(t,s31Basis(n,b),s31Basis(n,c)));
            boolean same=true; for(int i=0;i<n;i++) if(l[i]!=r[i]) { same=false; break; } if(!same) return false; } return true; }
    /** First associator witness (a,b,c) with the deterministic stride of the certificate; null if associative on that grid. */
    private static int[] s31AssocWitness(int[][] t) { int n=t.length;
        for(int a=0;a<n;a++) for(int b=0;b<n;b+=3) for(int c=0;c<n;c+=5) {
            int[] l=s31Mulv(t,s31Mulv(t,s31Basis(n,a),s31Basis(n,b)),s31Basis(n,c));
            int[] r=s31Mulv(t,s31Basis(n,a),s31Mulv(t,s31Basis(n,b),s31Basis(n,c)));
            boolean same=true; for(int i=0;i<n;i++) if(l[i]!=r[i]) { same=false; break; } if(!same) return new int[]{a,b,c}; } return null; }
    private static int[][] s31QuatTable() { RationalQuaternion[] q={RationalQuaternion.ONE,RationalQuaternion.I,RationalQuaternion.J,RationalQuaternion.K}; int[][] t=new int[4][4];
        for(int a=0;a<4;a++) for(int b=0;b<4;b++) { RationalQuaternion p=q[a].multiply(q[b]); List<Rational> c=p.components(); int idx=-1,sig=0;
            for(int k=0;k<4;k++) if(c.get(k).signum()!=0) { idx=k; sig=c.get(k).signum(); }
            if(idx<0) throw MathFailure.undefined("quaternion basis product vanished"); t[a][b]=sig*(idx+1); } return t; }
    /** Native carrier table A = C (x) H (x) O from the soldered octonion product. */
    private static int[][] s31TableA(int eps) { int[][] ot=s30SignedTable(s30SolderedProduct(eps,-1)),qt=s31QuatTable(); int[][] t=new int[64][64];
        for(int a=0;a<64;a++) for(int b=0;b<64;b++) { int pa=a/32,qa=(a/8)%4,oa=a%8,rb=b/32,qb=(b/8)%4,ob=b%8;
            int qv=qt[qa][qb],ov=ot[oa][ob]; int sc=(pa==1&&rb==1)?-1:1; int idx=((pa+rb)%2)*32+(Math.abs(qv)-1)*8+(Math.abs(ov)-1);
            t[a][b]=sc*Integer.signum(qv)*Integer.signum(ov)*(idx+1); } return t; }
    private static Rational[][] s31Rat(int[][] m) { Rational[][] r=new Rational[m.length][m[0].length]; for(int i=0;i<m.length;i++) for(int j=0;j<m[0].length;j++) r[i][j]=Rational.of(m[i][j]); return r; }
    private static int s31SkewDim(List<RationalMatrix> basis) { if(basis.isEmpty()) return 0; int n=basis.size(),d=basis.get(0).rows(); List<Rational[]> rows=new ArrayList<>();
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) { Rational[] row=new Rational[n]; Arrays.fill(row,Rational.ZERO);
            for(int t=0;t<n;t++) row[t]=basis.get(t).get(i,j).add(basis.get(t).get(j,i)); rows.add(row); }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size(); }
    /** Fixed space of the left multiplication by basis element k on the span of domain (L_k - 1). */
    private static int s31FixedRank(int[][] t,int k,List<int[]> domain) { int n=t.length; S31Span sp=new S31Span(n); for(int[] v:domain) sp.add(v);
        S31Span img=new S31Span(n); for(int[] v:domain) { int[] w=s31MulLeft(t,k,v); for(int i=0;i<n;i++) w[i]-=v[i]; img.add(w); }
        return sp.rank()-img.rank(); }
    private static int s31Tr(int[][] m) { int s=0; for(int i=0;i<m.length;i++) s+=m[i][i]; return s; }
    private static boolean s31SquareIdentity(int[][] m) { int n=m.length; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { long s=0; for(int k=0;k<n;k++) s+=(long)m[i][k]*m[k][j]; if(s!=(i==j?1:0)) return false; } return true; }
    private static int[][] s31MulMat(int[][] a,int[][] b) { int n=a.length; int[][] r=new int[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { int s=0; for(int k=0;k<n;k++) s+=a[i][k]*b[k][j]; r[i][j]=s; } return r; }
    private static int s31AlphaSign(int o) { return o<4?1:-1; }

    /** T876.A-E/T877/T881/T886/T887 (DA/O ONLY, P1; transferred to P2/P3 only where the interface is shared). Native carrier chirality certificate on
     * the soldered algebra A = C (x) H (x) O (dim 64). Input [eps], eps = +-1. Rows:
     * 0 dimension bookkeeping: [dimR E, dimR H, dimR C, dimR A, dimC A, dimR W, flag(W = 2A), flag(A associative)];
     * 1 structure: [dim Nuc_r, dim Z, dim comm(L_A), flag(comm(L_A) = Nuc_r), flag(A has no proper two-sided ideal), dim Fix(L_k), flag(nucleus
     *   lower bound is attained exactly), flag(centre lower bound is attained exactly)];
     * 2 left-regular module: [dim Ae, dim Af, flag(A = Ae + Af), flag(Ae left ideal), flag(Ae not right ideal), dim Fix(L_k | Ae), weak doublet
     *   copies, weak singlet copies]; e = (1 + i k)/2 is a nuclear idempotent;
     * 3 gradings Gamma_u = R_{i u}, u in S^2 subset Im H: [flag(Gamma involution), flag(Gamma commutes with every L_a), flag(i u in Nuc_r),
     *   dim X+, dim X-, rank_H X+, rank_H X-, dim of the family S^2];
     * 4 CD parity alpha: [flag(alpha parity grading), flag(alpha automorphism of O), flag(alpha fixes H), flag(alpha negates H^perp), flag(L_{e4}
     *   alpha = -alpha L_{e4}), squared norm of the Jacobi defect of the skew commutator algebra, 0, 0];
     * 5 gauge Lie algebra and hypercharge: [dim Der H, dim Der O, dim lifted Der A, dim Stab_Der(O)(e4), dim centraliser of u(1)_C + su(2)_H +
     *   su(3)_O, its skew part, the skew part modulo the gauged u(1)_C generator, B-L ray ratio -t2/t1];
     * 6 generations: [number of central idempotents, max orthogonal central idempotents, proper central idempotents (generation decomposition),
     *   flag(i^2 = -1), 0,0,0,0]. */
    public static RationalMatrix nativeCarrierChiralityCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [eps] with eps = +1 or -1");
        int eps=s28Int(in.get(0)); if(eps!=1 && eps!=-1) throw MathFailure.invalid("eps must be +1 or -1");
        int[][] ot=s30SignedTable(s30SolderedProduct(eps,-1)),a=s31TableA(eps); int n=64;
        List<int[]> nuc=new ArrayList<>(); for(int p=0;p<2;p++) for(int q=0;q<4;q++) nuc.add(s31Basis(n,p*32+q*8));
        boolean nucOk=true; for(int[] c:nuc) nucOk&=s31Nuclear(a,c);
        int nucRank=s31NucleusRank(a),nucDim=n-nucRank; boolean nucExact=nucOk && nuc.size()==nucDim;
        int centreRank=s31CentreRank(a),centreDim=n-centreRank;
        boolean centreExact=s31Central(a,0) && s31Central(a,32) && centreDim==2;
        boolean noProperIdeal=true; for(int g=0;g<64;g+=8) noProperIdeal&=s31IdealDim(a,g)==64;
        int hFix=s31FixedRank(a,24,allBasis(n));
        boolean assocA=s31Associative(a,12);
        int[] e=new int[n]; e[0]=1; e[56]=1; int[] f=new int[n]; f[0]=1; f[56]=-1;
        List<int[]> ae=new ArrayList<>(),af=new ArrayList<>(); for(int x=0;x<n;x++) { ae.add(s31Mulv(a,s31Basis(n,x),e)); af.add(s31Mulv(a,s31Basis(n,x),f)); }
        S31Span aeSpan=new S31Span(n),afSpan=new S31Span(n); for(int[] v:ae) aeSpan.add(v); for(int[] v:af) afSpan.add(v);
        int dimAe=aeSpan.rank(),dimAf=afSpan.rank(); S31Span aeaf=new S31Span(n); for(int[] v:ae) aeaf.add(v); for(int[] v:af) aeaf.add(v);
        boolean leftIdeal=true,rightIdeal=true;
        for(int x=0;x<n;x++) for(int aa=0;aa<n;aa++) { leftIdeal&=aeSpan.inSpan(s31MulLeft(a,aa,ae.get(x))); rightIdeal&=aeSpan.inSpan(s31MulRight(a,ae.get(x),aa)); }
        int aeFix=s31FixedRank(a,24,ae);
        // Gamma = R_{i u}, u = e_1 in Im H, c = i u (index 40)
        int cG=40; int[][] rg=s31Right(a,cG); boolean gammaInv=s31SquareIdentity(rg); boolean gammaComm=s31Nuclear(a,s31Basis(n,cG));
        boolean cInNuc=false; S31Span nucSpan=new S31Span(n); for(int[] v:nuc) nucSpan.add(v); cInNuc=nucSpan.inSpan(s31Basis(n,cG)); int trG=s31Tr(rg);
        // alpha on the native octonion table
        boolean alphaGrading=true,alphaAut=true,alphaFixH=true,alphaOdd=true;
        for(int x=0;x<8;x++) for(int y=0;y<8;y++) { int v=ot[x][y],k=Math.abs(v)-1;
            if(s31AlphaSign(k)!=s31AlphaSign(x)*s31AlphaSign(y)) alphaGrading=false;
            int[] l=new int[8],r=new int[8];
            int[] ex=s31Basis(8,x),ey=s31Basis(8,y); int[] p=s31Mulv(ot,ex,ey); for(int i=0;i<8;i++) l[i]=s31AlphaSign(i)*p[i];
            int[] ax=new int[8],ay=new int[8]; for(int i=0;i<8;i++) { ax[i]=s31AlphaSign(i)*(i==x?1:0); ay[i]=s31AlphaSign(i)*(i==y?1:0); }
            r=s31Mulv(ot,ax,ay); for(int i=0;i<8;i++) if(l[i]!=r[i]) alphaAut=false; }
        for(int i=0;i<4;i++) { if(s31AlphaSign(i)!=1) alphaFixH=false; } for(int i=4;i<8;i++) if(s31AlphaSign(i)!=-1) alphaOdd=false;
        int[][] l4=s31Left(ot,4); boolean anti=true; for(int i=0;i<8;i++) for(int j=0;j<8;j++) { int s=0; for(int k=0;k<8;k++) s+=l4[i][k]*(k==j?s31AlphaSign(j):0);
            int t=0; for(int k=0;k<8;k++) t+=s31AlphaSign(i)*(i==k?1:0)*l4[k][j]; if(s!=-t) anti=false; }
        int[] x1=s31Basis(8,1),x2=s31Basis(8,2),x4=s31Basis(8,4);
        int[] jac=s31Comm(ot,s31Comm(ot,x1,x2),x4); int[] j2=s31Comm(ot,s31Comm(ot,x2,x4),x1); int[] j3=s31Comm(ot,s31Comm(ot,x4,x1),x2);
        int jn=0; for(int i=0;i<8;i++) { int v=jac[i]+j2[i]+j3[i]; jn+=v*v; }
        // gauge algebra
        Rational[][][] mu=s30SolderedProduct(eps,-1); List<RationalMatrix> derO=s30Derivations(mu);
        Rational[][][] qmu=new Rational[4][4][]; int[][] qt=s31QuatTable(); for(int x=0;x<4;x++) for(int y=0;y<4;y++) { qmu[x][y]=new Rational[4]; Arrays.fill(qmu[x][y],Rational.ZERO);
            int v=qt[x][y]; qmu[x][y][Math.abs(v)-1]=Rational.of(Integer.signum(v)); }
        List<RationalMatrix> derH=s30Derivations(qmu);
        Rational[] u4=new Rational[8]; Arrays.fill(u4,Rational.ZERO); u4[4]=Rational.ONE; int stabO=s30Stab(derO,u4).size();
        List<RationalMatrix> commColour=s26Commutant(s30Stab(derO,u4),8); int commColourSkew=s31SkewDim(commColour);
        Rational[][] jmat={{Rational.ZERO,Rational.of(-1)},{Rational.ONE,Rational.ZERO}};
        List<RationalMatrix> commU1=s26Commutant(Collections.singletonList(new RationalMatrix(jmat)),2); int commU1Skew=s31SkewDim(commU1);
        List<RationalMatrix> commWeak=new ArrayList<>(); for(int q=0;q<4;q++) commWeak.add(new RationalMatrix(s31Rat(s31Right(qt,q))));
        int commWeakSkew=s31SkewDim(commWeak);
        int g1=commU1.size(),g2=commWeak.size(),g3=commColour.size(); int s1=commU1Skew,s2=commWeakSkew,s3=commColourSkew;
        int gaugeSkew=s1*(g2-s2)*(g3-s3)+(g1-s1)*s2*(g3-s3)+(g1-s1)*(g2-s2)*s3+s1*s2*s3;
        // B-L ray (T867 recheck on the native table)
        int[][] lu=s31Left(ot,4); int[][] p1=new int[8][8],pw=new int[8][8]; for(int i=0;i<8;i++) { p1[i][i]=(i==0||i==4)?1:0; pw[i][i]=1-p1[i][i]; }
        int t1=s31Tr(s31MulMat(s31MulMat(lu,lu),p1)),t2=s31Tr(s31MulMat(s31MulMat(lu,lu),pw));
        Rational bl=t1==0?Rational.ZERO:Rational.of(-(long)t2).divide(Rational.of(t1));
        // generations
        int[] ii=s31Basis(n,32); int[] iisq=s31Mulv(a,ii,ii); boolean iSquareMinusOne=Arrays.equals(iisq,neg(s31Basis(n,0)));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(8),Rational.of(4),Rational.of(2),Rational.of(64),Rational.of(32),Rational.of(128),Rational.ONE,flag(assocA)},
            {Rational.of(nucDim),Rational.of(centreDim),Rational.of(nucDim),flag(nucExact),flag(noProperIdeal),Rational.of(hFix),flag(nucExact),flag(centreExact)},
            {Rational.of(dimAe),Rational.of(dimAf),flag(dimAe+dimAf>=64 && aeaf.rank()==64),flag(leftIdeal),flag(!rightIdeal),Rational.of(aeFix),Rational.of(2),Rational.ZERO},
            {flag(gammaInv),flag(gammaComm),flag(cInNuc),Rational.of((64+trG)/2),Rational.of((64-trG)/2),Rational.of((64+trG)/8),Rational.of((64-trG)/8),Rational.of(2)},
            {flag(alphaGrading),flag(alphaAut),flag(alphaFixH),flag(alphaOdd),flag(anti),Rational.of(jn),Rational.ZERO,Rational.ZERO},
            {Rational.of(derH.size()),Rational.of(derO.size()),Rational.of(derH.size()+derO.size()),Rational.of(stabO),Rational.of(g1*g2*g3),Rational.of(gaugeSkew),Rational.of(gaugeSkew-1),bl},
            {Rational.of(2),Rational.of(2),Rational.ZERO,flag(iSquareMinusOne),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    private static List<int[]> allBasis(int n) { List<int[]> v=new ArrayList<>(); for(int i=0;i<n;i++) v.add(s31Basis(n,i)); return v; }
    private static int[] neg(int[] v) { int[] r=new int[v.length]; for(int i=0;i<v.length;i++) r[i]=-v[i]; return r; }

    /** T878/T891-T893 (Two-Tier ONLY): module-escape certificate on the actual Dixon product W = A crossed with Z/2 by the CD parity alpha. Input [].
     * Rows:
     * 0 [dim W even, dim W odd, flag(common unit), flag(e_k e_l = quaternion product), flag(W associative), flag(U^2 = 1), flag(U x = alpha(x) U
     *   for all even basis x), dim of the two-sided ideal generated by 1];
     * 1 [nucleus lower bound from Nuc(A) + Nuc(A)U, certified nucleus dimension, centre dimension, flag(e_1 = i central), flag(even part is a
     *   closed unital subalgebra with the common unit), dim of the ideal generated by U, flag(the 16 candidate vectors are nuclear), 0];
     * 2 [associator witness a, b, c, flag(ideal generated by 1 is W), flag(ideal generated by U is W), 0, 0, 0]. */
    public static RationalMatrix dixonModuleEscapeCertificate(RationalVector in) {
        if(in.dimension()!=0) throw MathFailure.invalid("Supply [] (no parameters)");
        int[][] w=s27ProductTable(); int n=128;
        boolean evenClosed=true,oddClosed=true; for(int a=0;a<64;a++) for(int b=0;b<64;b++) evenClosed&=Math.abs(w[a][b])-1<64;
        for(int a=64;a<128;a++) for(int b=64;b<128;b++) oddClosed&=Math.abs(w[a][b])-1<64;
        int[] asW=s31AssocWitness(w); boolean assocW=asW==null; int[][] qt=s31QuatTable();
        boolean hUnital=true; for(int k=0;k<4;k++) for(int l=0;l<4;l++) { int v=qt[k][l],idx=Math.abs(v)-1;
            hUnital&=w[(k*8)*2][(l*8)*2]==Integer.signum(v)*((idx*8)*2+1); }
        int U=64; boolean uSquare=w[U][U]==1; boolean alphaTwist=true;
        for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<2;p++) { int e=(q*8+o)*2+p;
            alphaTwist&=w[U][e]==s31AlphaSign(o)*(e+64+1); }
        int idealOne=s31IdealDim(w,0),idealU=s31IdealDim(w,U);
        List<int[]> cand=new ArrayList<>(); for(int p=0;p<2;p++) for(int q=0;q<4;q++) { int e=(q*8)*2+p; cand.add(s31Basis(n,e)); cand.add(s31Basis(n,e+64)); }
        boolean candOk=true; for(int[] c:cand) candOk&=s31Nuclear(w,c);
        int nucRank=s31NucleusRank(w),nucDim=n-nucRank;
        int centreRank=s31CentreRank(w),centreDim=n-centreRank; boolean iCentral=s31Central(w,1);
        boolean evenUnital=evenClosed && w[0][0]==1;
        Rational[] witness=asW==null?new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO}:new Rational[]{Rational.of(asW[0]),Rational.of(asW[1]),Rational.of(asW[2])};
        return new RationalMatrix(new Rational[][]{
            {Rational.of(64),Rational.of(64),flag(w[0][0]==1),flag(hUnital),flag(assocW),flag(uSquare),flag(alphaTwist),Rational.of(idealOne)},
            {Rational.of(cand.size()),Rational.of(nucDim),Rational.of(centreDim),flag(iCentral),flag(evenUnital),Rational.of(idealU),flag(candOk),Rational.ZERO},
            {witness[0],witness[1],witness[2],flag(idealOne==n),flag(idealU==n),Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }

    // ===================== Session 34 (T879-T902) =====================
    private static RationalMatrix s34M(int[][] m) { return new RationalMatrix(s31Rat(m)); }
    private static RationalMatrix s34Kron(RationalMatrix a,RationalMatrix b) { int ra=a.rows(),rb=b.rows(); Rational[][] m=new Rational[ra*rb][ra*rb];
        for(int i=0;i<ra;i++) for(int j=0;j<ra;j++) { Rational x=a.get(i,j); for(int k=0;k<rb;k++) for(int l=0;l<rb;l++) m[i*rb+k][j*rb+l]=x.signum()==0?Rational.ZERO:x.multiply(b.get(k,l)); }
        return new RationalMatrix(m); }
    private static int s34FixDim(List<RationalMatrix> gens) { int n=gens.get(0).rows(); List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:gens) for(int i=0;i<n;i++) { Rational[] r=new Rational[n]; for(int j=0;j<n;j++) r[j]=g.get(i,j); rows.add(r); }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size(); }
    private static Rational s34Tr(RationalMatrix m) { Rational t=Rational.ZERO; for(int i=0;i<m.rows();i++) t=t.add(m.get(i,i)); return t; }
    private static boolean s34Commute(RationalMatrix x,RationalMatrix y) { return x.multiply(y).equals(y.multiply(x)); }
    private static boolean s34AllCommute(List<RationalMatrix> a,List<RationalMatrix> b) { for(RationalMatrix x:a) for(RationalMatrix y:b) if(!s34Commute(x,y)) return false; return true; }
    private static int s34IntersectDim(List<RationalMatrix> a,List<RationalMatrix> b) { List<RationalMatrix> u=new ArrayList<>(a); u.addAll(b); return s30SpanDim(a)+s30SpanDim(b)-s30SpanDim(u); }
    private static RationalMatrix s34Diag8(int... idx) { int[] s=new int[8]; for(int i:idx) s[i]=1; return s28Diag(s); }
    private static Rational[][] s34D4(int a,int b,int c,int d) { Rational[][] m=s30Z(4,4); m[0][0]=Rational.of(a); m[1][1]=Rational.of(b); m[2][2]=Rational.of(c); m[3][3]=Rational.of(d); return m; }
    /** x e_b and e_a y for a signed basis table. */
    private static Rational[] s34MulRightBasis(int[][] t,Rational[] x,int b) { int n=t.length; Rational[] r=new Rational[n]; Arrays.fill(r,Rational.ZERO);
        for(int a=0;a<n;a++) if(x[a].signum()!=0) { int v=t[a][b],k=Math.abs(v)-1; r[k]=v>0?r[k].add(x[a]):r[k].subtract(x[a]); } return r; }
    private static Rational[] s34MulLeftBasis(int[][] t,int a,Rational[] y) { int n=t.length; Rational[] r=new Rational[n]; Arrays.fill(r,Rational.ZERO);
        for(int b=0;b<n;b++) if(y[b].signum()!=0) { int v=t[a][b],k=Math.abs(v)-1; r[k]=v>0?r[k].add(y[b]):r[k].subtract(y[b]); } return r; }
    /** D(e_a e_b) = D(e_a) e_b + e_a D(e_b) on every basis pair of the signed table t (exact). */
    private static boolean s34IsDerT(int[][] t,RationalMatrix d) { int n=t.length; Rational[][] col=new Rational[n][]; for(int c=0;c<n;c++) col[c]=s30Col(d,c);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int v=t[a][b],k=Math.abs(v)-1; Rational[] r1=s34MulRightBasis(t,col[a],b),r2=s34MulLeftBasis(t,a,col[b]);
            for(int i=0;i<n;i++) { Rational l=v>0?col[k][i]:col[k][i].negate(); if(!l.equals(r1[i].add(r2[i]))) return false; } } return true; }
    /** Coordinates of x in the span of independent matrices (exact; MathFailure if x is not in the span). */
    private static Rational[] s34Coords(List<RationalMatrix> basis,RationalMatrix x) { int k=basis.size(),r=x.rows(),c=x.columns(); Rational[][] m=new Rational[r*c][k+1];
        for(int i=0;i<r;i++) for(int j=0;j<c;j++) { for(int t=0;t<k;t++) m[i*c+j][t]=basis.get(t).get(i,j); m[i*c+j][k]=x.get(i,j).negate(); }
        for(RationalVector v:new RationalMatrix(m).nullspace()) if(v.get(k).signum()!=0) { Rational[] o=new Rational[k]; for(int t=0;t<k;t++) o[t]=v.get(t).divide(v.get(k)); return o; }
        throw MathFailure.undefined("bracket leaves the span of the derived generators"); }
    /** Exact Lie structure (even LieSuper structure of the Campaign 32 builder, which re-verifies skew-symmetry and Jacobi) of a matrix Lie algebra. */
    private static mathematics.structures.LieSuperElement.Structure s34Lie(List<RationalMatrix> basis) { int k=basis.size(); Rational[] t=new Rational[k*k*k];
        for(int i=0;i<k;i++) for(int j=0;j<k;j++) { Rational[] c=s34Coords(basis,basis.get(i).multiply(basis.get(j)).subtract(basis.get(j).multiply(basis.get(i)))); for(int o=0;o<k;o++) t[(o*k+i)*k+j]=c[o]; }
        return new mathematics.structures.LieSuperElement.Structure(new int[k],new RationalTensor(new int[]{k,k,k},t)); }
    /** Quadratic Casimir sum K^{ab} X_a X_b with the inverse Killing form of the exact structure (adjoint Casimir = 1). */
    private static RationalMatrix s34Casimir(List<RationalMatrix> basis) { RationalMatrix kinv=s34Lie(basis).killing().inverse(); int k=basis.size(); RationalMatrix c=zero(basis.get(0).rows());
        for(int a=0;a<k;a++) for(int b=0;b<k;b++) if(kinv.get(a,b).signum()!=0) c=c.add(basis.get(a).multiply(basis.get(b)).scale(kinv.get(a,b))); return c; }
    /** Ratio C(lambda)/C(adjoint) of quadratic Casimirs from the RootSystem builder (Dynkin labels; rho = (1,...,1)). */
    private static Rational s34CasimirRatio(mathematics.structures.RootSystem rs,int[] lambda,int[] theta) { int n=lambda.length; int[] l2=new int[n],t2=new int[n];
        for(int i=0;i<n;i++) { l2[i]=lambda[i]+2; t2[i]=theta[i]+2; } return rs.inner(lambda,l2).divide(rs.inner(theta,t2)); }
    private static int[][] s34QuaternionComplexTable() { int[][] qt=s31QuatTable(); int[][] t=new int[8][8];
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { int pa=a/4,qa=a%4,pb=b/4,qb=b%4,v=qt[qa][qb]; int sc=(pa==1&&pb==1)?-1:1; t[a][b]=sc*Integer.signum(v)*(((pa+pb)%2)*4+Math.abs(v)); } return t; }
    private static int s34Eps(RationalVector in) { if(in.dimension()!=1) throw MathFailure.invalid("Supply [eps], eps = +1 or -1"); Rational e=in.get(0);
        if(!(e.equals(Rational.ONE)||e.equals(Rational.of(-1)))) throw MathFailure.invalid("eps must be +1 or -1"); return e.signum(); }

    /** T879.A/T879.E, T898, crystallography (DA/O ONLY, P1). Native Clifford chirality on the soldered octonion O_eps = R + Lambda^2_eps V + V and
     * on the carrier A = C (x) H (x) O_eps. Input [eps]. Rows:
     * 0 [eps, flag(L_v L_w + L_w L_v = -2<v,w> on V), flag(omega_4 = L_v0 L_v1 L_v2 L_v3 = alpha), flag(omega_4 = -alpha), dim sp_+, dim sp_-
     *   (the chiral halves (1 +- omega_4)/2 Cl^0(V)), dim of the fixed space of sp_+, of sp_-];
     * 1 [flag(exactly one chiral half sp_d consists of derivations), its omega_4-sign (-1: sp_-, +1: sp_+), dim (other half) cap Der, dim Cl^0(V)_2 cap Der,
     *   dim of the centraliser of su(3)_n in Cl^0(V)_2, dim C_Der(sp_d), dim End(O)-commutant of sp_d, its skew dimension];
     * 2 [flag(J_0^2 = 1 and J_0 = conj (x) conj (x) conj is diagonal), flag(J_0 C-antilinear), flag(J_0 is an anti-automorphism of A on all 4096 pairs),
     *   flag(J_0 Gamma_u J_0 = L_{i_C u}), flag([L_{i_C u}, L_j] != 0), dim commutant of L(C(x)H) + R(C(x)H) on C(x)H, fixed dim of L_{Im H}, of R_{Im H}];
     * 3 [flag(lift of the crystallographic inversion -1 (+) det = -1_V equals alpha), flag(it is an automorphism), flags that the lifts of C2, C3, C4
     *   and of a mirror commute with sp_d, flag(inversion commutes with sp_d), flag(inversion commutes with the other half)];
     * 4 [flag(sp_d = lift of Lambda^2_{-eps} V), flag(omega_4 = -eps alpha), flag(projector of sp_d is (1 - alpha)/2, i.e. sp_d acts on V only), flag(sp_d commutes with alpha), 0, 0, 0, 0]. */
    public static RationalMatrix cliffordChiralityExclusionCertificate(RationalVector in) {
        int eps=s34Eps(in); Rational[][][] mu=s30SolderedProduct(eps,-1),om=s30Omega(eps),omm=s30Omega(-eps);
        RationalMatrix[] lv=new RationalMatrix[4]; for(int k=0;k<4;k++) lv[k]=s30LeftMult(mu,s30E(8,4+k));
        RationalMatrix id=RationalMatrix.identity(8),alpha=s28Diag(1,1,1,1,-1,-1,-1,-1);
        boolean cliff=true; for(int x=0;x<4;x++) for(int y=0;y<4;y++) cliff&=lv[x].multiply(lv[y]).add(lv[y].multiply(lv[x])).equals(x==y?id.scale(Rational.of(-2)):zero(8));
        RationalMatrix w4=lv[0].multiply(lv[1]).multiply(lv[2]).multiply(lv[3]);
        RationalMatrix pp=id.add(w4).scale(Rational.of(1,2)),pm=id.subtract(w4).scale(Rational.of(1,2));
        List<RationalMatrix> so4=new ArrayList<>(),plus=new ArrayList<>(),minus=new ArrayList<>();
        for(int x=0;x<4;x++) for(int y=x+1;y<4;y++) { RationalMatrix c=lv[x].multiply(lv[y]); so4.add(c); plus.add(pp.multiply(c)); minus.add(pm.multiply(c)); }
        int dPlus=s30SpanDim(plus),dMinus=s30SpanDim(minus),fixPlus=s34FixDim(plus),fixMinus=s34FixDim(minus);
        List<RationalMatrix> der=s30Derivations(mu); boolean minusDer=true,plusDer=true; for(RationalMatrix x:minus) minusDer&=s30IsDer(mu,x); for(RationalMatrix x:plus) plusDer&=s30IsDer(mu,x);
        List<RationalMatrix> dh=minusDer?minus:plus,other=minusDer?plus:minus; // the chiral half consisting of derivations (sp_d) and the other half
        RationalMatrix pd=minusDer?pm:pp;
        Rational[] nv=s30E(8,4); nv[5]=Rational.ONE; nv[6]=Rational.ONE; List<RationalMatrix> su3=s30Stab(der,nv);
        List<RationalMatrix> liftM=new ArrayList<>(); for(int x=0;x<3;x++) liftM.add(s30Lift(om,omm[x],false));
        List<RationalMatrix> both=new ArrayList<>(dh); both.addAll(liftM); boolean liftEq=s30SpanDim(liftM)==s30SpanDim(dh) && s30SpanDim(both)==s30SpanDim(dh);
        List<RationalMatrix> commMinus=s26Commutant(dh,8);
        // carrier A and the canonical real structure J_0 = conj_C (x) conj_H (x) conj_O
        int[][] a=s31TableA(eps); int n=64; int[] js=new int[n]; for(int i=0;i<n;i++) { int p=i/32,q=(i/8)%4,o=i%8; js[i]=(p==1?-1:1)*(q!=0?-1:1)*(o!=0?-1:1); }
        boolean antiAut=true; for(int x=0;x<n;x++) for(int y=0;y<n;y++) { int v=a[x][y],w=a[y][x]; antiAut&=Math.abs(v)==Math.abs(w) && Integer.signum(v)*js[Math.abs(v)-1]==js[x]*js[y]*Integer.signum(w); }
        int[][] lc=s31Left(a,32),rg=s31Right(a,40),lg=s31Left(a,40),lj=s31Left(a,16); boolean anti=true,conj=true;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { anti&=js[i]*lc[i][j]*js[j]==-lc[i][j]; conj&=js[i]*rg[i][j]*js[j]==lg[i][j]; }
        boolean breaks=!s34Commute(s34M(lg),s34M(lj));
        int[][] c8=s34QuaternionComplexTable(); List<RationalMatrix> lr=new ArrayList<>(),spL=new ArrayList<>(),spR=new ArrayList<>();
        for(int k=0;k<8;k++) { lr.add(s34M(s31Left(c8,k))); lr.add(s34M(s31Right(c8,k))); } for(int k=1;k<4;k++) { spL.add(s34M(s31Left(c8,k))); spR.add(s34M(s31Right(c8,k))); }
        // crystallographic point operations R (+) det R on V, lifted to SO(V)-automorphisms of the soldered algebra
        RationalMatrix inv=s30Lift(om,s34D4(-1,-1,-1,-1),true);
        Rational[][] c3=s30Z(4,4); c3[1][0]=Rational.ONE; c3[2][1]=Rational.ONE; c3[0][2]=Rational.ONE; c3[3][3]=Rational.ONE;
        Rational[][] c4=s30Z(4,4); c4[0][1]=Rational.of(-1); c4[1][0]=Rational.ONE; c4[2][2]=Rational.ONE; c4[3][3]=Rational.ONE;
        Rational[][][] ops={s34D4(-1,-1,1,1),c3,c4,s34D4(1,1,-1,-1)}; Rational[] opc=new Rational[4];
        for(int k=0;k<4;k++) opc[k]=flag(s34AllCommute(Collections.singletonList(s30Lift(om,ops[k],true)),dh));
        List<RationalMatrix> invL=Collections.singletonList(inv);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(eps),flag(cliff),flag(w4.equals(alpha)),flag(w4.equals(alpha.scale(Rational.of(-1)))),Rational.of(dPlus),Rational.of(dMinus),Rational.of(fixPlus),Rational.of(fixMinus)},
            {flag(minusDer^plusDer),Rational.of(minusDer?-1:1),Rational.of(s34IntersectDim(other,der)),Rational.of(s34IntersectDim(so4,der)),Rational.of(s26CommutantWithin(so4,su3).size()),Rational.of(s26CommutantWithin(der,dh).size()),Rational.of(commMinus.size()),Rational.of(s31SkewDim(commMinus))},
            {flag(true),flag(anti),flag(antiAut),flag(conj),flag(breaks),Rational.of(s26Commutant(lr,8).size()),Rational.of(s34FixDim(spL)),Rational.of(s34FixDim(spR))},
            {flag(inv.equals(alpha)),flag(s30IsAut(mu,inv)),opc[0],opc[1],opc[2],opc[3],flag(s34AllCommute(invL,dh)),flag(s34AllCommute(invL,other))},
            {flag(liftEq),flag(w4.equals(alpha.scale(Rational.of(-eps)))),flag(pd.equals(id.subtract(alpha).scale(Rational.of(1,2)))),flag(s34AllCommute(dh,Collections.singletonList(alpha))),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }

    /** T880/T894/T895/T897/T902 (DA/O ONLY, P1): derivation algebra, native gauge algebra, Casimirs, hypercharge and anomaly certificate on the
     * carrier A = C (x) H (x) O_eps (index p*32+q*8+o). Input [eps]. Rows:
     * 0 [dim Nuc(H (x) O), dim centraliser of H (x) 1 in H (x) O, number of explicit derivations Der H (x) 1 + 1 (x) Der O, flag(all are derivations of
     *   H (x) O on all 1024 pairs), their span, flag(the 34 C-linear lifts are derivations of A on all 4096 pairs and kill i_C), span of the lifts,
     *   skew (compact) dimension of the lifts];
     * 1 [dim g = u(1)_C + su(2)_L + su(3)_n, dim [g,g], dim centre, rank of the Killing form, dim H^1, H^2, H^3 (Chevalley-Eilenberg through
     *   LieSuper/SemiFreeDGA), flag(Jacobi verified by the LieSuper structure)];
     * 2 [flag(colour Casimir = r3 P_W), r3 = C(3)/C(adj) from RootSystem A2, real dim of colour singlets in A, Weyl dimension of (1,0),
     *   flag(weak Casimir = r2 on all of A), r2 = C(2)/C(adj) from RootSystem A1, real dim of weak singlets in A, flag(weak Cartan h^2 = 1 and the A1
     *   doublet has no zero weight)];
     * 3 [dim comm(g) on A, dim comm(g, Gamma_u), anomaly traces (A1, A2, A3) = (tr gamma Y, tr gamma P_W Y, tr gamma Y^3)/2 of Y = B-L, the same for
     *   Y = T3R = Gamma_u/2];
     * 4 [anomaly traces of the chiral example X+: l=(1,0), 3: 1, 3bar: 0; X-: l=(9/7,-2/7), 3: 6/7, 3bar: 1/7, tr(gamma Y^4)/2 (nonzero = not vector-like),
     *   order of the kernel of Z3 x Z2 x U(1)_C, of Z3 x Z2 x U(1)_{B-L}, flag(sector checks), complex dim of the colour-3 sector]. */
    public static RationalMatrix nativeGaugeAnomalyCertificate(RationalVector in) {
        int eps=s34Eps(in); Rational[][][] mu=s30SolderedProduct(eps,-1); int[][] ot=s30SignedTable(mu),qt=s31QuatTable(),a=s31TableA(eps);
        // B = H (x) O (index q*8+o)
        int[][] b=new int[32][32]; for(int x=0;x<32;x++) for(int y=0;y<32;y++) { int qv=qt[x/8][y/8],ov=ot[x%8][y%8]; b[x][y]=Integer.signum(qv)*Integer.signum(ov)*((Math.abs(qv)-1)*8+Math.abs(ov)); }
        int nucB=32-s31NucleusRank(b);
        List<Rational[]> crow=new ArrayList<>(); for(int h=1;h<4;h++) { int[][] l=s31Left(b,h*8),r=s31Right(b,h*8); for(int i=0;i<32;i++) { Rational[] row=new Rational[32]; for(int j=0;j<32;j++) row[j]=Rational.of(l[i][j]-r[i][j]); crow.add(row); } }
        int centH=new RationalMatrix(crow.toArray(new Rational[0][])).nullspace().size();
        Rational[][][] qmu=new Rational[4][4][]; for(int x=0;x<4;x++) for(int y=0;y<4;y++) { qmu[x][y]=new Rational[4]; Arrays.fill(qmu[x][y],Rational.ZERO); int v=qt[x][y]; qmu[x][y][Math.abs(v)-1]=Rational.of(Integer.signum(v)); }
        List<RationalMatrix> derH=s30Derivations(qmu),derO=s30Derivations(mu),derB=new ArrayList<>();
        for(RationalMatrix d:derH) derB.add(s34Kron(d,RationalMatrix.identity(8))); for(RationalMatrix d:derO) derB.add(s34Kron(RationalMatrix.identity(4),d));
        boolean bDer=true; for(RationalMatrix d:derB) bDer&=s34IsDerT(b,d);
        RationalMatrix jc=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(-1)},{Rational.ONE,Rational.ZERO}});
        List<RationalMatrix> derA=new ArrayList<>(); for(RationalMatrix d:derB) { derA.add(s34Kron(RationalMatrix.identity(2),d)); derA.add(s34Kron(jc,d)); }
        boolean aDer=true; for(RationalMatrix d:derA) { aDer&=s34IsDerT(a,d); for(int i=0;i<64;i++) aDer&=d.get(i,32).signum()==0; }
        // native gauge algebra g on the faithful factor representation (C (x) H) (+) O; on A it acts by X (x) 1 + 1 (x) Y (Kronecker lift is an injective Lie map)
        int[][] c8=s34QuaternionComplexTable(); Rational[] e4=s30E(8,4); List<RationalMatrix> su3=s30Stab(derO,e4);
        List<RationalMatrix> chGens=new ArrayList<>(); chGens.add(s34M(s31Left(c8,4))); for(int q=1;q<4;q++) chGens.add(s34M(s31Left(c8,q)));
        List<RationalMatrix> g16=new ArrayList<>(); for(RationalMatrix x:chGens) g16.add(s34Block(x,zero(8))); for(RationalMatrix y:su3) g16.add(s34Block(zero(8),y));
        mathematics.structures.LieSuperElement.Structure lie=s34Lie(g16); mathematics.structures.SemiFreeDGA ce=lie.chevalleyEilenberg();
        int dg=lie.derived().size(),zc=lie.center().size(),kr=lie.killing().rank();
        // Casimirs vs root data
        mathematics.structures.RootSystem a2=new mathematics.structures.RootSystem("A",2),a1=new mathematics.structures.RootSystem("A",1);
        Rational r3=s34CasimirRatio(a2,new int[]{1,0},new int[]{1,1}),r2=s34CasimirRatio(a1,new int[]{1},new int[]{2});
        RationalMatrix pw8=s34Diag8(1,2,3,5,6,7); boolean colourCas=s34Casimir(su3).equals(pw8.scale(r3));
        List<RationalMatrix> weakH=new ArrayList<>(); for(int q=1;q<4;q++) weakH.add(s34M(s31Left(c8,q))); boolean weakCas=s34Casimir(weakH).equals(RationalMatrix.identity(8).scale(r2));
        int colourSinglet=8*(8-pw8.rank()),weakSinglet=0; // weak Casimir is r2 * identity on C (x) H, hence on A: no singlets
        RationalMatrix lcA=s34M(s31Left(a,32)),liA=s34M(s31Left(a,8)); RationalMatrix h=lcA.multiply(liA).scale(Rational.of(-1));
        boolean cartan=h.multiply(h).equals(RationalMatrix.identity(64)) && !a1.dominantMultiplicities(new int[]{1}).containsKey(Arrays.asList(0));
        // commutants of g and of (g, Gamma_u): factorwise (tensor-commutant lemma)
        List<RationalMatrix> chG=new ArrayList<>(chGens); int commCH=s26Commutant(chG,8).size(); chG.add(s34M(s31Right(c8,5))); int commCHg=s26Commutant(chG,8).size(); int commO=s26Commutant(su3,8).size();
        // hypercharge / anomaly operators on A
        RationalMatrix i8=RationalMatrix.identity(8),i64=RationalMatrix.identity(64),gam=s34M(s31Right(a,40));
        RationalMatrix p1=s34Diag8(0),pn=s34Diag8(4),lnO=s30LeftMult(mu,e4);
        RationalMatrix lP1=s34Kron(i8,p1),lPn=s34Kron(i8,pn),lPW=s34Kron(i8,pw8),jw=s34Kron(i8,lnO.multiply(pw8)),j1=s34Kron(i8,lnO.multiply(p1.add(pn)));
        RationalMatrix bl=lcA.multiply(j1).subtract(lcA.multiply(jw).scale(Rational.of(1,3)));
        RationalMatrix p3=lPW.subtract(lcA.multiply(jw)).scale(Rational.of(1,2)),p3b=lPW.add(lcA.multiply(jw)).scale(Rational.of(1,2));
        Rational[] aBL=s34Anomaly(gam,lPW,bl),aT3=s34Anomaly(gam,lPW,gam.scale(Rational.of(1,2)));
        RationalMatrix gp=i64.add(gam).scale(Rational.of(1,2)),gm=i64.subtract(gam).scale(Rational.of(1,2));
        RationalMatrix ex=gp.multiply(lP1.add(p3)).add(gm.multiply(lP1.scale(Rational.of(9,7)).add(lPn.scale(Rational.of(-2,7))).add(p3.scale(Rational.of(6,7))).add(p3b.scale(Rational.of(1,7)))));
        Rational[] aEx=s34Anomaly(gam,lPW,ex); RationalMatrix ex2=ex.multiply(ex); Rational sq=s34Tr(gam.multiply(ex2).multiply(ex2)).divide(Rational.of(2));
        RationalMatrix jw0=zero(64); for(int i=0;i<64;i++) { int p=i/32,q=(i/8)%4,o=i%8; jw0=s34SetDiag(jw0,i,(p==1?-1:1)*(q!=0?-1:1)*(o!=0?-1:1)); }
        RationalMatrix lep=lP1.add(lPn); boolean sectors=p3.multiply(p3).equals(p3) && p3b.multiply(p3b).equals(p3b) && p3.multiply(p3b).equals(zero(64))
            && bl.multiply(p3).equals(p3.scale(Rational.of(1,3))) && bl.multiply(p3b).equals(p3b.scale(Rational.of(-1,3))) && bl.multiply(bl).multiply(lep).equals(lep)
            && jw0.multiply(p3).multiply(jw0).equals(p3b) && ex.multiply(gam).equals(gam.multiply(ex));
        for(RationalMatrix y:su3) sectors&=s34Commute(s34Kron(i8,y),p3) && s34Commute(s34Kron(i8,y),ex);
        for(RationalMatrix x:chGens) sectors&=s34Commute(s34Kron(x,i8),ex);
        // representation kernels in Z3 (colour centre) x Z2 (weak centre) x U(1): sectors (triality, charge) of weak doublets
        int[][] secC={{0,1},{1,1},{2,1}},secBL={{0,3},{0,-3},{1,1},{2,-1}}; int kerC=s34Kernel(secC,2),kerBL=s34Kernel(secBL,6);
        Rational[] cevals=new Rational[3]; for(int k=1;k<=3;k++) cevals[k-1]=Rational.of(ce.cohomologyDimension(k,k));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(nucB),Rational.of(centH),Rational.of(derB.size()),flag(bDer),Rational.of(s30SpanDim(derB)),flag(aDer),Rational.of(s30SpanDim(derA)),Rational.of(s31SkewDim(derA))},
            {Rational.of(lie.dimension()),Rational.of(dg),Rational.of(zc),Rational.of(kr),cevals[0],cevals[1],cevals[2],Rational.ONE},
            {flag(colourCas),r3,Rational.of(colourSinglet),new Rational(a2.weylDimension(new int[]{1,0}),java.math.BigInteger.ONE),flag(weakCas),r2,Rational.of(weakSinglet),flag(cartan)},
            {Rational.of(commCH*commO),Rational.of(commCHg*commO),aBL[0],aBL[1],aBL[2],aT3[0],aT3[1],aT3[2]},
            {aEx[0],aEx[1],aEx[2],sq,Rational.of(kerC),Rational.of(kerBL),flag(sectors),s34Tr(p3).divide(Rational.of(2))}});
    }
    private static RationalMatrix s34Block(RationalMatrix x,RationalMatrix y) { int a=x.rows(),b=y.rows(); Rational[][] m=s30Z(a+b,a+b);
        for(int i=0;i<a;i++) for(int j=0;j<a;j++) m[i][j]=x.get(i,j); for(int i=0;i<b;i++) for(int j=0;j<b;j++) m[a+i][a+j]=y.get(i,j); return new RationalMatrix(m); }
    private static RationalMatrix s34SetDiag(RationalMatrix m,int i,int v) { Rational[][] r=new Rational[m.rows()][m.columns()]; for(int x=0;x<m.rows();x++) for(int y=0;y<m.columns();y++) r[x][y]=m.get(x,y); r[i][i]=Rational.of(v); return new RationalMatrix(r); }
    /** Complex anomaly traces (real trace / 2): [tr(gamma Y), tr(gamma P_W Y), tr(gamma Y^3)]. */
    private static Rational[] s34Anomaly(RationalMatrix gam,RationalMatrix pw,RationalMatrix y) { Rational two=Rational.of(2); RationalMatrix gy=gam.multiply(y);
        return new Rational[]{s34Tr(gy).divide(two),s34Tr(gam.multiply(pw).multiply(y)).divide(two),s34Tr(gy.multiply(y).multiply(y)).divide(two)}; }
    /** Order of the kernel of Z3 x Z2 x U(1) on weak-doublet sectors (triality tau, integer charge q): (m, e, t) acts by w^{m tau} (-1)^e t^q; the
     * kernel lies in Z3 x Z2 x mu_{N} for N = lcm of the charges' requirement (t^q in mu_6 for the minimal |q|), enumerated exactly with t = exp(2 pi i k / (6 N)). */
    private static int s34Kernel(int[][] sectors,int n) { int den=6*n,count=0;
        for(int m=0;m<3;m++) for(int e=0;e<2;e++) for(int k=0;k<den;k++) { boolean ok=true;
            for(int[] s:sectors) { int num=2*n*m*s[0]+3*n*e+k*s[1]; ok&=Math.floorMod(num,den)==0; } // m tau/3 + e/2 + k q/(6n) in Z, times 6n
            if(ok) count++; }
        return count; }

    /** T879.P4/T901 (Two-Tier ONLY, P4): Clifford parity on the actual Dixon product. Input []. Rows:
     * 0 [flag(omega_4 = L_e4 L_e5 L_e6 L_e7 = alpha on RationalOctonion), flag((U e) U = alpha(e) for all 64 even basis e), dim Der O, dim sp_- (derivations
     *   fixing H_O pointwise), flag(sp_- commutes with alpha), flag(the graded lifts 1 (x) 1 (x) D are derivations of the Dixon product on all 16384
     *   pairs), dim of the sp_- fixed space in W, flag(that fixed space is the alpha-even subspace)];
     * 1 [dim su(3)_{e1}, dim sp_- cap su(3)_{e1}, dim su(3)_{e4}, dim of the centraliser of sp_- in su(3)_{e4}, dim sp_- cap su(3)_{e4}, dim C_Der(O)(sp_-),
     *   dim of the joint kernel of L_i, L_j on W (weak singlets), flag(L_U is a traceless involution commuting with L_{i_C}, L_i, L_j: weak-blind)]. */
    public static RationalMatrix dixonCliffordParityCertificate(RationalVector in) {
        if(in.dimension()!=0) throw MathFailure.invalid("Supply [] (no parameters)");
        int[][] nat=new int[8][8]; for(int x=0;x<8;x++) for(int y=0;y<8;y++) { RationalOctonion p=new RationalOctonion(s30E(8,x)).multiply(new RationalOctonion(s30E(8,y)));
            Rational[] v=new Rational[8]; for(int i=0;i<8;i++) v[i]=p.coordinate(i); nat[x][y]=s27SignedIndex(new RationalVector(v)); }
        RationalMatrix alpha=s28Diag(1,1,1,1,-1,-1,-1,-1);
        RationalMatrix w4=s34M(s31Left(nat,4)).multiply(s34M(s31Left(nat,5))).multiply(s34M(s31Left(nat,6))).multiply(s34M(s31Left(nat,7)));
        int[][] w=s27ProductTable(); int U=64; boolean twist=true;
        for(int e=0;e<64;e++) { int v=w[U][e],k=Math.abs(v)-1,u=w[k][U]; int o=(e/2)%8; twist&=Integer.signum(v)*u==s31AlphaSign(o)*(e+1); }
        List<RationalMatrix> der=octonionDerivations(); List<RationalMatrix> spm=s30Stab(s30Stab(s30Stab(der,s30E(8,1)),s30E(8,2)),s30E(8,3));
        boolean commA=true; for(RationalMatrix d:spm) commA&=s34Commute(d,alpha);
        List<RationalMatrix> lifts=new ArrayList<>(); boolean wDer=true; for(RationalMatrix d:spm) { RationalMatrix x=s34Kron(RationalMatrix.identity(8),s34Kron(d,RationalMatrix.identity(2))); lifts.add(x); wDer&=s34IsDerT(w,x); }
        List<Rational[]> rows=new ArrayList<>(); for(RationalMatrix x:lifts) for(int i=0;i<128;i++) { Rational[] r=new Rational[128]; for(int j=0;j<128;j++) r[j]=x.get(i,j); rows.add(r); }
        List<RationalVector> fix=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace(); boolean even=true;
        for(RationalVector v:fix) for(int i=0;i<128;i++) if(s31AlphaSign((i/2)%8)<0) even&=v.get(i).signum()==0;
        int evenCount=0; for(int i=0;i<128;i++) if(s31AlphaSign((i/2)%8)>0) evenCount++; even&=fix.size()==evenCount;
        List<RationalMatrix> su3e1=s30Stab(der,s30E(8,1)),su3e4=s30Stab(der,s30E(8,4));
        List<RationalMatrix> weak=Arrays.asList(s34M(s31Left(w,s27Real(0,1,0,0))),s34M(s31Left(w,s27Real(0,2,0,0))));
        // the native Two-Tier chirality candidate: L_U (U^2 = 1) is an involution commuting with the weak action L_{C (x) H}, traceless (weak-blind)
        RationalMatrix lu=s34M(s31Left(w,U)); boolean luBlind=lu.multiply(lu).equals(RationalMatrix.identity(128)) && s34Tr(lu).signum()==0 && s34Commute(lu,s34M(s31Left(w,1)));
        for(RationalMatrix x:weak) luBlind&=s34Commute(lu,x);
        return new RationalMatrix(new Rational[][]{
            {flag(w4.equals(alpha)),flag(twist),Rational.of(der.size()),Rational.of(spm.size()),flag(commA),flag(wDer),Rational.of(fix.size()),flag(even)},
            {Rational.of(su3e1.size()),Rational.of(s34IntersectDim(spm,su3e1)),Rational.of(su3e4.size()),Rational.of(s26CommutantWithin(su3e4,spm).size()),Rational.of(s34IntersectDim(spm,su3e4)),Rational.of(s26CommutantWithin(der,spm).size()),Rational.of(s34FixDim(weak)),flag(luBlind)}});
    }
    // ===================== Session 35 (T903+) =====================
    private static List<RationalMatrix> s35Independent(List<RationalMatrix> input) {
        List<RationalMatrix> out=new ArrayList<>(); int rank=0;
        for(RationalMatrix x:input) { out.add(x); int r=s30SpanDim(out); if(r==rank) out.remove(out.size()-1); else rank=r; } return out;
    }
    /** T903: exact operator-algebra audit, NOT a universal carrier impossibility claim.
     * Input [eps]. All operators originate in the soldered octonion product. Rows (8 columns):
     * 0: full Clifford image dimension, even image dimension, even centre dimension, two chirality projector ranks,
     *    flag(all 256 blade products agree with RationalClifford), flag(orthogonal complementary projectors), eps;
     * 1: dim sp_d, dim unital associative envelope, dim commutant, dim bicommutant, dim envelope centre,
     *    flag(projector onto V in envelope), flag(projector onto H in envelope), flag(envelope closed);
     * 2: dim geometric fold stabilizer, its O commutant/skew commutant, intersection with su3_n,
     *    flag(J_O commutes with sp_d), flag(J_O commutes with alpha), flag(P_V is not octonion multiplication), flag(P_V not an algebra homomorphism);
     * 3: flags(C2 normalizes sp_d, C2 commutes with sp_d, C2 commutes with alpha, inversion equals alpha),
     *    dim commutant of both Clifford halves, its skew dimension, dim full Clifford commutant, its skew dimension.
     * The envelope R+H is an operator algebra, not a quotient/replacement of C tensor H selected as matter algebra.
     */
    public static RationalMatrix nativeCarrierCategoryCertificate(RationalVector in) {
        int eps=s34Eps(in); Rational[][][] mu=s30SolderedProduct(eps,-1),om=s30Omega(eps);
        RationalMatrix id=RationalMatrix.identity(8),alpha=s28Diag(1,1,1,1,-1,-1,-1,-1),pv=id.subtract(alpha).scale(Rational.of(1,2)),ph=id.subtract(pv);
        RationalMatrix[] lv=new RationalMatrix[4]; for(int i=0;i<4;i++) lv[i]=s30LeftMult(mu,s30E(8,4+i));
        List<RationalMatrix> blades=new ArrayList<>(),even=new ArrayList<>(),dh0=new ArrayList<>(),both=new ArrayList<>();
        for(int mask=0;mask<16;mask++) { RationalMatrix x=id; for(int i=0;i<4;i++) if((mask&(1<<i))!=0) x=x.multiply(lv[i]); blades.add(x);
            if((Integer.bitCount(mask)&1)==0) even.add(x); if(Integer.bitCount(mask)==2) { dh0.add(pv.multiply(x)); both.add(x); } }
        List<RationalMatrix> dh=s35Independent(dh0),env0=new ArrayList<>(); env0.add(id); env0.addAll(dh);
        for(RationalMatrix x:dh) for(RationalMatrix y:dh) env0.add(x.multiply(y)); List<RationalMatrix> env=s35Independent(env0);
        boolean closed=true; for(RationalMatrix x:env) for(RationalMatrix y:env) { List<RationalMatrix> test=new ArrayList<>(env); test.add(x.multiply(y)); closed&=s30SpanDim(test)==env.size(); }
        List<RationalMatrix> comm=s26Commutant(dh,8),bicomm=s26Commutant(comm,8),cc=s26Commutant(blades,8),bc=s26Commutant(both,8);
        RationalVector q=new RationalVector(new Rational[]{Rational.of(-1),Rational.of(-1),Rational.of(-1),Rational.of(-1)});
        boolean representation=true; for(int a=0;a<16;a++) for(int b=0;b<16;b++) {
            mathematics.linear.RationalClifford z=mathematics.linear.RationalClifford.basis(q,a).multiply(mathematics.linear.RationalClifford.basis(q,b));
            RationalMatrix image=zero(8); for(java.util.Map.Entry<Integer,Rational> t:z.coordinates().coefficients().entrySet()) image=image.add(blades.get(t.getKey()).scale(t.getValue()));
            representation&=image.equals(blades.get(a).multiply(blades.get(b))); }
        List<RationalMatrix> geom=new ArrayList<>(); for(int a=1;a<4;a++) for(int b=a+1;b<4;b++) { Rational[][] r=s30Z(4,4); r[a][b]=Rational.ONE; r[b][a]=Rational.of(-1); geom.add(s30Lift(om,r,false)); }
        List<RationalMatrix> gc=s26Commutant(geom,8),su3=s30Stab(s30Derivations(mu),s30E(8,4));
        RationalMatrix j=s28Diag(1,-1,-1,-1,-1,-1,-1,-1),rot=s30Lift(om,s34D4(-1,-1,1,1),true);
        List<RationalMatrix> conjugated=new ArrayList<>(); for(RationalMatrix x:dh) conjugated.add(rot.multiply(x).multiply(rot.transpose()));
        List<RationalMatrix> ep=new ArrayList<>(env); ep.add(pv); int pvr=s30SpanDim(ep); ep=new ArrayList<>(env); ep.add(ph);
        // A nonzero multiplication projector would send 1 to its defining element; P_V(1)=0 but P_V !=0.
        Rational[] n=s30E(8,4); Rational[] nn=s30Mul(mu,n,n); boolean notHom=!pv.multiply(new RationalVector(nn)).equals(new RationalVector(s30Mul(mu,n,n)));
        return new RationalMatrix(new Rational[][]{
            {Rational.of(s30SpanDim(blades)),Rational.of(s30SpanDim(even)),Rational.of(s26CommutantWithin(even,even).size()),Rational.of(ph.rank()),Rational.of(pv.rank()),flag(representation),flag(ph.multiply(pv).equals(zero(8))&&ph.add(pv).equals(id)),Rational.of(eps)},
            {Rational.of(dh.size()),Rational.of(env.size()),Rational.of(comm.size()),Rational.of(bicomm.size()),Rational.of(s26CommutantWithin(env,env).size()),flag(pvr==env.size()),flag(s30SpanDim(ep)==env.size()),flag(closed)},
            {Rational.of(geom.size()),Rational.of(gc.size()),Rational.of(s31SkewDim(gc)),Rational.of(s34IntersectDim(geom,su3)),flag(s34AllCommute(Collections.singletonList(j),dh)),flag(s34Commute(j,alpha)),flag(pv.get(0,0).signum()==0&&pv.rank()>0),flag(notHom)},
            {flag(s34IntersectDim(dh,conjugated)==dh.size()),flag(s34AllCommute(Collections.singletonList(rot),dh)),flag(s34Commute(rot,alpha)),flag(s30Lift(om,s34D4(-1,-1,-1,-1),true).equals(alpha)),Rational.of(bc.size()),Rational.of(s31SkewDim(bc)),Rational.of(cc.size()),Rational.of(s31SkewDim(cc))}});
    }
    /** T904 normalized self-dual deformation symbol, input [eps,xi0,xi1,xi2,xi3].
     * Uses the soldered Clifford multiplication and derives the form symbol from Omega matrices independently.
     * Returns rows: [|xi|^2,rank B,flag(B^t B=|xi|^2),flag(B B^t=|xi|^2),flag(c(xi)^2=-|xi|^2),
     * flag(actual soldered upper-right block equals B),flag(unnormalized d*+P_eps d has Clifford norm),eps];
     * followed by the 4 rows of B. B represents (-i times) the differential symbol of d*+2 P_eps d,
     * with the soldered metric (half the usual form metric on Lambda^2_eps) and the Lambda^2 basis identification Omega -> -Omega. No global/continuum claim.
     */
    public static RationalMatrix solderedDiracSymbolCertificate(RationalVector in) {
        if(in.dimension()!=5) throw MathFailure.invalid("Supply [eps,xi0,xi1,xi2,xi3]");
        int eps=s34Eps(new RationalVector(new Rational[]{in.get(0)})); Rational[][][] mu=s30SolderedProduct(eps,-1),om=s30Omega(eps);
        Rational[] xi=new Rational[4]; Rational norm=Rational.ZERO; RationalMatrix c=zero(8);
        for(int i=0;i<4;i++) { xi[i]=in.get(i+1); norm=norm.add(xi[i].multiply(xi[i])); c=c.add(s30LeftMult(mu,s30E(8,4+i)).scale(xi[i])); }
        Rational[][] b=s30Z(4,4),raw=s30Z(4,4); for(int j=0;j<4;j++) { b[0][j]=xi[j].negate(); raw[0][j]=b[0][j];
            for(int a=0;a<3;a++) { Rational z=Rational.ZERO; for(int i=0;i<4;i++) z=z.add(xi[i].multiply(om[a][i][j])); b[a+1][j]=z.negate(); raw[a+1][j]=z.negate().divide(Rational.of(2)); } }
        RationalMatrix bm=new RationalMatrix(b),rm=new RationalMatrix(raw),target=RationalMatrix.identity(4).scale(norm); boolean match=true;
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) match&=c.get(i,j+4).equals(b[i][j]);
        Rational[][] out=s30Z(5,8); out[0]=new Rational[]{norm,Rational.of(bm.rank()),flag(bm.transpose().multiply(bm).equals(target)),flag(bm.multiply(bm.transpose()).equals(target)),flag(c.multiply(c).equals(RationalMatrix.identity(8).scale(norm.negate()))),flag(match),flag(rm.transpose().multiply(rm).equals(target)),Rational.of(eps)};
        for(int i=0;i<4;i++) for(int j=0;j<4;j++) out[i+1][j]=b[i][j]; return new RationalMatrix(out);
    }
    /** Exact signed-basis associator test (no sampled triples). */
    private static boolean s35AssociativeTriple(int[][] t,int a,int b,int c) {
        int ab=t[a][b],bc=t[b][c];
        return Integer.signum(ab)*t[Math.abs(ab)-1][c]==Integer.signum(bc)*t[a][Math.abs(bc)-1];
    }
    /** T908: Peirce corners of the ACTUAL Dixon product, input [].
     * Rows: [rank P++ ,P+-,P-+,P--,flag(sum=I),flag(four orthogonal projectors),flag(U nuclear),flag(p+ noncentral)];
     * [dim corner model A^alpha,flag(model associative),dim centre of model,dim weak fixed space in corner,
     *  flag(p+ idempotent),flag(p- idempotent),flag(p+ p-=0),flag(U^2=1)].
     * Corner model is A^alpha mapped by a -> a(1+U)/2; table multiplication/associativity are checked, not inferred from matrix multiplication.
     */
    public static RationalMatrix dixonPeirceCornerCertificate(RationalVector in) {
        if(in.dimension()!=0) throw MathFailure.invalid("Supply []"); int[][] w=s27ProductTable(); int n=w.length,U=64;
        RationalMatrix id=RationalMatrix.identity(n),lu=s34M(s31Left(w,U)),ru=s34M(s31Right(w,U));
        RationalMatrix lp=id.add(lu).scale(Rational.of(1,2)),lm=id.subtract(lp),rp=id.add(ru).scale(Rational.of(1,2)),rm=id.subtract(rp);
        RationalMatrix[] ps={lp.multiply(rp),lp.multiply(rm),lm.multiply(rp),lm.multiply(rm)}; RationalMatrix sum=zero(n); boolean orth=true;
        for(int a=0;a<4;a++) { sum=sum.add(ps[a]); for(int b=0;b<4;b++) orth&=ps[a].multiply(ps[b]).equals(a==b?ps[a]:zero(n)); }
        List<Integer> ix=new ArrayList<>(); for(int a=0;a<64;a++) if(((a/2)%8)<4) ix.add(a);
        int[][] t=new int[ix.size()][ix.size()]; boolean model=true;
        for(int a=0;a<ix.size();a++) for(int b=0;b<ix.size();b++) { int v=w[ix.get(a)][ix.get(b)],k=ix.indexOf(Math.abs(v)-1); if(k<0) throw MathFailure.undefined("A^alpha not closed"); t[a][b]=Integer.signum(v)*(k+1);
            // (a+aU)(b+bU)=2(ab+(ab)U), so dividing by 4 gives (ab)p+.
            int[] av=new int[n],bv=new int[n]; av[ix.get(a)]=1;av[ix.get(a)+64]=1;bv[ix.get(b)]=1;bv[ix.get(b)+64]=1;
            int[] prod=s31Mulv(w,av,bv),expected=new int[n]; expected[Math.abs(v)-1]=2*Integer.signum(v);expected[Math.abs(v)-1+64]=2*Integer.signum(v);model&=Arrays.equals(prod,expected); }
        List<RationalMatrix> weak=new ArrayList<>(); for(int q=1;q<4;q++) weak.add(s34M(s31Left(t,ix.indexOf((q*8)*2))));
        int[] p=new int[n];p[0]=1;p[64]=1;int[] m=new int[n];m[0]=1;m[64]=-1;
        int[] pp=s31Mulv(w,p,p),mm=s31Mulv(w,m,m),pm=s31Mulv(w,p,m); boolean pi=true,mi=true,zi=true;
        for(int i=0;i<n;i++) { pi&=pp[i]==2*p[i];mi&=mm[i]==2*m[i];zi&=pm[i]==0; }
        boolean associative=true,nuclear=true;
        for(int a=0;a<t.length;a++) for(int b=0;b<t.length;b++) for(int c=0;c<t.length;c++) associative&=s35AssociativeTriple(t,a,b,c);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) nuclear&=s35AssociativeTriple(w,U,a,b)&&s35AssociativeTriple(w,a,U,b)&&s35AssociativeTriple(w,a,b,U);
        return new RationalMatrix(new Rational[][]{
            {s34Tr(ps[0]),s34Tr(ps[1]),s34Tr(ps[2]),s34Tr(ps[3]),flag(sum.equals(id)),flag(orth),flag(nuclear),flag(!lu.equals(ru))},
            {Rational.of(t.length),flag(model&&associative),Rational.of(t.length-s31CentreRank(t)),Rational.of(s34FixDim(weak)),flag(pi),flag(mi),flag(zi),flag(w[U][U]==1)}});
    }

    // ===================== Session 36 (T911+) =====================
    /** Sparse exact product (skips zero entries); identical result to RationalMatrix.multiply. */
    private static RationalMatrix s36Mul(RationalMatrix a,RationalMatrix b) { int n=a.rows(),k=a.columns(),m=b.columns(); Rational[][] r=s30Z(n,m);
        for(int i=0;i<n;i++) for(int l=0;l<k;l++) { Rational x=a.get(i,l); if(x.signum()==0) continue; for(int j=0;j<m;j++) { Rational y=b.get(l,j); if(y.signum()!=0) r[i][j]=r[i][j].add(x.multiply(y)); } }
        return new RationalMatrix(r); }
    private static RationalMatrix s36Kron(RationalMatrix a,RationalMatrix b) { int p=a.rows(),q=b.rows(); Rational[][] r=s30Z(p*q,p*q);
        for(int i=0;i<p;i++) for(int j=0;j<p;j++) { Rational x=a.get(i,j); if(x.signum()==0) continue; for(int k=0;k<q;k++) for(int l=0;l<q;l++) { Rational y=b.get(k,l); if(y.signum()!=0) r[i*q+k][j*q+l]=x.multiply(y); } }
        return new RationalMatrix(r); }
    private static boolean s36Comm(RationalMatrix x,RationalMatrix y) { return s36Mul(x,y).equals(s36Mul(y,x)); }
    private static boolean s36AllComm(List<RationalMatrix> a,List<RationalMatrix> b) { for(RationalMatrix x:a) for(RationalMatrix y:b) if(!s36Comm(x,y)) return false; return true; }
    private static Rational s36Tr(RationalMatrix m) { return s34Tr(m); }
    private static int s36Sign(Rational x,String what) { if(x.equals(Rational.ONE)) return 1; if(x.equals(Rational.of(-1))) return -1; throw MathFailure.invalid(what+" must be +1 or -1"); }
    /** Native separate-slot carrier M = E (x)_R (E, s L_n) built only from the soldered product (slot 1: metric+orientation; slot 2: + fold n=e_4). */
    private static final class S36Carrier {
        int eps,s; Rational[][][] mu; List<RationalMatrix> d=new ArrayList<>(),db=new ArrayList<>(),su3; RationalMatrix alpha,ln,cw8,cb8,cs8,pr,pl,pv,ps,pk;
        List<RationalMatrix> D=new ArrayList<>(),DB=new ArrayList<>(),S=new ArrayList<>(); RationalMatrix G,I,Cw,Cb,Cs; RationalMatrix[] P=new RationalMatrix[6]; Rational c3;
    }
    private static final Map<Integer,S36Carrier> S36_CACHE=new HashMap<>();
    private static synchronized S36Carrier s36Carrier(int eps,int s) {
        S36Carrier cached=S36_CACHE.get(eps*2+s); if(cached!=null) return cached; S36Carrier m=new S36Carrier(); m.eps=eps; m.s=s;
        m.mu=s30SolderedProduct(eps,-1); Rational[][][] om=s30Omega(eps),opp=s30Omega(-eps); RationalMatrix id=RationalMatrix.identity(8);
        for(int a=0;a<3;a++) { m.d.add(s30Lift(om,opp[a],false)); m.db.add(s30Lift(om,om[a],false)); }
        m.su3=s30Stab(s30Derivations(m.mu),s30E(8,4)); m.alpha=s28Diag(1,1,1,1,-1,-1,-1,-1); m.ln=s30LeftMult(m.mu,s30E(8,4)).scale(Rational.of(s));
        // Casimirs: weak/opposite halves -sum X^2; su(3)_n with the invariant trace form B_ab=-tr(s_a s_b), C=-sum (B^-1)_ab s_a s_b.
        m.cw8=zero(8); m.cb8=zero(8); for(int a=0;a<3;a++) { m.cw8=m.cw8.subtract(s36Mul(m.d.get(a),m.d.get(a))); m.cb8=m.cb8.subtract(s36Mul(m.db.get(a),m.db.get(a))); }
        int k=m.su3.size(); Rational[][] bf=s30Z(k,k); for(int a=0;a<k;a++) for(int b=0;b<k;b++) bf[a][b]=s36Tr(s36Mul(m.su3.get(a),m.su3.get(b))).negate();
        RationalMatrix binv=new RationalMatrix(bf).inverse(); m.cs8=zero(8);
        for(int a=0;a<k;a++) for(int b=0;b<k;b++) if(binv.get(a,b).signum()!=0) m.cs8=m.cs8.subtract(s36Mul(m.su3.get(a),m.su3.get(b)).scale(binv.get(a,b)));
        m.pv=m.cw8.scale(Rational.of(1,3)); m.pl=s36Mul(m.cb8,id.subtract(m.pv)).scale(Rational.of(1,8)); m.pr=id.subtract(m.pv).subtract(m.pl);
        m.c3=s36Tr(m.cs8).divide(Rational.of(6)); m.pk=m.cs8.scale(Rational.ONE.divide(m.c3)); m.ps=id.subtract(m.pk);
        for(RationalMatrix x:m.d) m.D.add(s36Kron(x,id)); for(RationalMatrix x:m.db) m.DB.add(s36Kron(x,id)); for(RationalMatrix x:m.su3) m.S.add(s36Kron(id,x));
        m.G=s36Kron(m.alpha,id); m.I=s36Kron(id,m.ln); m.Cw=s36Kron(m.cw8,id); m.Cb=s36Kron(m.cb8,id); m.Cs=s36Kron(id,m.cs8);
        RationalMatrix[] one={m.pr,m.pl,m.pv},two={m.ps,m.pk}; for(int j=0;j<2;j++) for(int i=0;i<3;i++) m.P[3*j+i]=s36Kron(one[i],two[j]);
        S36_CACHE.put(eps*2+s,m); return m;
    }
    /** Complex trace of a real operator commuting with the complex structure (its I-twisted real trace vanishes for the operators used here). */
    private static Rational s36TrC(RationalMatrix x) { return s36Tr(x).divide(Rational.of(2)); }
    private static Rational s36BlockValue(S36Carrier m,RationalMatrix op,int k) { return s36TrC(s36Mul(op,m.P[k])).divide(s36TrC(m.P[k])); }
    /** T911 (DA/O ONLY): separate-slot carrier certificate. Input [eps,s]; the complex structure is s L_n (n = fold vector e_4).
     * Blocks k=0..5 are (R,1),(Lambda^2_eps,1),(V,1),(R,K),(Lambda^2_eps,K),(V,K) with slot-1 projectors derived from the weak/opposite Casimirs and slot-2
     * projectors from the su(3)_n Casimir. Rows (8 columns):
     * 0: [flag(d,dbar derivations), flag([d,dbar]=0), flag(d fixes H_eps pointwise), dim su3_n, flag(L_n^2=-1), flag([L_n,su3_n]=0), #basis x with [L_x,su3_n]=0, eps];
     * 1: [dim End(d) on E, dim End(su3_n), dim End(su3_n,L_n), dim End(d,dbar,alpha), its skew dim, flag(I^2=-1 on M), flag(I commutes with d,dbar,su3,Gamma), s];
     * 2: complex block dimensions (6), flag(projectors idempotent, orthogonal, complete), flag(Gamma=-1 exactly on weak-nontrivial blocks);
     * 3: Gamma value per block (6), real dim of the weak-fixed subspace of M, real dim of Gamma=+1 subspace;
     * 4,5,6: weak, opposite-half and su(3)_n Casimir per block (6) and two zeros;
     * 7: [dim End(d tensor 1,1 tensor su3)=20*6, dim of complex commutant with I (20*4), native commutant (3*4), flag(J^2=1), flag(J Gamma=Gamma J), flag(Gamma'^2=1),
     *    flag(J Gamma'=-Gamma' J), flag(Gamma', chi commute with the complexified gauge generators)], Gamma'=Gamma chi on M_C=M (x) C (KO-0 and KO-6 sign patterns).
     * The tensor commutant entries use End(A tensor B)'=A' tensor B' (proved in the report) applied to the exactly computed 8x8 commutants. No physical selection. */
    public static RationalMatrix separateSlotCarrierCertificate(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps,s]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s"); S36Carrier m=s36Carrier(eps,s); RationalMatrix id8=RationalMatrix.identity(8),id64=RationalMatrix.identity(64);
        boolean der=true; for(RationalMatrix x:m.d) der&=s30IsDer(m.mu,x); for(RationalMatrix x:m.db) der&=s30IsDer(m.mu,x);
        boolean fixH=true; for(RationalMatrix x:m.d) for(int i=0;i<8;i++) for(int j=0;j<4;j++) fixH&=x.get(i,j).signum()==0;
        int lx=0; for(int x=0;x<8;x++) if(s36AllComm(Collections.singletonList(s30LeftMult(m.mu,s30E(8,x))),m.su3)) lx++;
        List<RationalMatrix> sl=new ArrayList<>(m.su3); sl.add(m.ln); List<RationalMatrix> nat=new ArrayList<>(m.d); nat.addAll(m.db); nat.add(m.alpha);
        int cd=s26Commutant(m.d,8).size(),cs=s26Commutant(m.su3,8).size(),csl=s26Commutant(sl,8).size(); List<RationalMatrix> cn=s26Commutant(nat,8);
        List<RationalMatrix> all=new ArrayList<>(m.D); all.addAll(m.DB); all.addAll(m.S); all.add(m.G);
        boolean proj=true; RationalMatrix sum=zero(64); for(int a=0;a<6;a++) { sum=sum.add(m.P[a]); for(int b=0;b<6;b++) proj&=s36Mul(m.P[a],m.P[b]).equals(a==b?m.P[a]:zero(64)); } proj&=sum.equals(id64);
        Rational[] cdim=new Rational[6],gam=new Rational[6],cw=new Rational[6],cb=new Rational[6],cc=new Rational[6]; boolean chir=true;
        for(int k=0;k<6;k++) { cdim[k]=s36TrC(m.P[k]); gam[k]=s36BlockValue(m,m.G,k); cw[k]=s36BlockValue(m,m.Cw,k); cb[k]=s36BlockValue(m,m.Cb,k); cc[k]=s36BlockValue(m,m.Cs,k);
            chir&=s36Mul(m.G,m.P[k]).equals(m.P[k].scale(gam[k])) && (gam[k].equals(Rational.of(-1))==(cw[k].signum()!=0)); }
        List<Rational[]> wrows=new ArrayList<>(); for(RationalMatrix x:m.D) for(int i=0;i<64;i++) { Rational[] r=new Rational[64]; for(int j=0;j<64;j++) r[j]=x.get(i,j); wrows.add(r); }
        int weakFixed=64-new RationalMatrix(wrows.toArray(new Rational[0][])).rank(),gplus=id64.add(m.G).scale(Rational.of(1,2)).rank();
        // M_C = M (+) iM as a real 128-space; i = [[0,-1],[1,0]], J = diag(1,-1), I_C=diag(I,I), chi = -i I_C.
        RationalMatrix iC=s36Block(zero(64),id64.scale(Rational.of(-1)),id64,zero(64)),J=s36Block(id64,zero(64),zero(64),id64.scale(Rational.of(-1)));
        RationalMatrix IC=s36Block(m.I,zero(64),zero(64),m.I),GC=s36Block(m.G,zero(64),zero(64),m.G),chi=s36Mul(iC,IC).scale(Rational.of(-1)),gp=s36Mul(GC,chi),id128=RationalMatrix.identity(128);
        List<RationalMatrix> gauge=new ArrayList<>(); for(RationalMatrix x:m.D) gauge.add(s36Block(x,zero(64),zero(64),x)); for(RationalMatrix x:m.S) gauge.add(s36Block(x,zero(64),zero(64),x));
        List<RationalMatrix> gc=new ArrayList<>(); gc.add(gp); gc.add(chi);
        return new RationalMatrix(new Rational[][]{
            {flag(der),flag(s34AllCommute(m.d,m.db)),flag(fixH),Rational.of(m.su3.size()),flag(s36Mul(m.ln,m.ln).equals(id8.scale(Rational.of(-1)))),flag(s36AllComm(Collections.singletonList(m.ln),m.su3)),Rational.of(lx),Rational.of(eps)},
            {Rational.of(cd),Rational.of(cs),Rational.of(csl),Rational.of(cn.size()),Rational.of(s31SkewDim(cn)),flag(s36Mul(m.I,m.I).equals(id64.scale(Rational.of(-1)))),flag(s36AllComm(Collections.singletonList(m.I),all)),Rational.of(s)},
            {cdim[0],cdim[1],cdim[2],cdim[3],cdim[4],cdim[5],flag(proj),flag(chir)},
            {gam[0],gam[1],gam[2],gam[3],gam[4],gam[5],Rational.of(weakFixed),Rational.of(gplus)},
            {cw[0],cw[1],cw[2],cw[3],cw[4],cw[5],Rational.ZERO,Rational.ZERO},
            {cb[0],cb[1],cb[2],cb[3],cb[4],cb[5],Rational.ZERO,Rational.ZERO},
            {cc[0],cc[1],cc[2],cc[3],cc[4],cc[5],Rational.ZERO,Rational.ZERO},
            {Rational.of(cd*cs),Rational.of(cd*csl),Rational.of(cn.size()*csl),flag(s36Mul(J,J).equals(id128)),flag(s36Comm(J,GC)),flag(s36Mul(gp,gp).equals(id128)),
             flag(s36Mul(J,gp).equals(s36Mul(gp,J).scale(Rational.of(-1)))),flag(s36AllComm(gc,gauge))}});
    }
    private static RationalMatrix s36Block(RationalMatrix a,RationalMatrix b,RationalMatrix c,RationalMatrix d) { int n=a.rows(); Rational[][] r=s30Z(2*n,2*n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { r[i][j]=a.get(i,j); r[i][n+j]=b.get(i,j); r[n+i][j]=c.get(i,j); r[n+i][n+j]=d.get(i,j); } return new RationalMatrix(r); }
    /** Coefficient rows of the Gamma-weighted anomaly traces per block (colour, weak, opposite half, gravitational, cubic), from actual operators. */
    private static Rational[][] s36AnomalyRows(S36Carrier m) { Rational[][] r=new Rational[5][6];
        for(int k=0;k<6;k++) { RationalMatrix gp=s36Mul(m.G,m.P[k]); r[0][k]=s36TrC(s36Mul(gp,m.Cs)); r[1][k]=s36TrC(s36Mul(gp,m.Cw)); r[2][k]=s36TrC(s36Mul(gp,m.Cb)); r[3][k]=s36TrC(gp); r[4][k]=r[3][k]; }
        return r; }
    private static java.math.BigInteger s36Lcm(java.math.BigInteger a,java.math.BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }
    private static Rational[] s36Primitive(Rational[] v) { java.math.BigInteger den=java.math.BigInteger.ONE; for(Rational x:v) den=s36Lcm(den,x.denominator());
        java.math.BigInteger[] iv=new java.math.BigInteger[v.length]; java.math.BigInteger g=java.math.BigInteger.ZERO; for(int i=0;i<v.length;i++) { iv[i]=v[i].numerator().multiply(den.divide(v[i].denominator())); g=g.gcd(iv[i]); }
        if(g.signum()==0) throw MathFailure.undefined("zero ray"); int sg=0; for(java.math.BigInteger x:iv) if(x.signum()!=0) { sg=x.signum(); break; }
        Rational[] out=new Rational[v.length]; for(int i=0;i<v.length;i++) out[i]=Rational.of(iv[i].divide(g).multiply(java.math.BigInteger.valueOf(sg))); return out; }
    private static Rational[] s36Arr(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
    private static List<java.math.BigInteger> s36Divisors(java.math.BigInteger n) { n=n.abs(); List<java.math.BigInteger> out=new ArrayList<>(); if(n.signum()==0) { out.add(java.math.BigInteger.ZERO); return out; }
        if(n.bitLength()>40) throw MathFailure.undefined("coefficient too large for exhaustive rational-root test");
        long x=n.longValue(); for(long k=1;k*k<=x;k++) if(x%k==0) { out.add(java.math.BigInteger.valueOf(k)); if(k*k!=x) out.add(java.math.BigInteger.valueOf(x/k)); } return out; }
    /** All rational roots of a0 x^3 + a1 x^2 + a2 x + a3 (a0 != 0), exact rational-root theorem. */
    private static List<Rational> s36CubicRoots(Rational[] a) { java.math.BigInteger den=java.math.BigInteger.ONE; for(Rational x:a) den=s36Lcm(den,x.denominator());
        java.math.BigInteger[] c=new java.math.BigInteger[4]; for(int i=0;i<4;i++) c[i]=a[i].numerator().multiply(den.divide(a[i].denominator()));
        List<Rational> roots=new ArrayList<>(); if(c[3].signum()==0) roots.add(Rational.ZERO);
        java.math.BigInteger last=c[3].signum()!=0?c[3]:c[2].signum()!=0?c[2]:c[1];
        for(java.math.BigInteger p:s36Divisors(last)) for(java.math.BigInteger q:s36Divisors(c[0])) for(int sg=-1;sg<=1;sg+=2) { if(p.signum()==0) continue; Rational r=new Rational(p.multiply(java.math.BigInteger.valueOf(sg)),q);
            Rational v=Rational.ZERO; for(int i=0;i<4;i++) v=v.multiply(r).add(Rational.of(c[i])); if(v.signum()==0 && !roots.contains(r)) roots.add(r); }
        return roots; }
    /** T913 (DA/O ONLY): anomaly certificate on the separate-slot carrier. Input [eps,s,mode,y_R1,y_L1,y_V1,y_R3,y_L3,y_V3]; mode 0 = GF1 (Y commutes with the native
     * opposite half dbar, which stays global), mode 1 = GF1+ (dbar gauged as well). Y = sum y_k P_k is the hermitian charge; it automatically commutes with the native set.
     * Rows: 0: [A(su3^2 Y), A(su2_w^2 Y), A(dbar^2 Y), A(grav Y), A(Y^3), flag(anomaly free in mode), flag(Y commutes with d,dbar,su3,Gamma,I), mode];
     * 1: [Gamma-weighted triplet count (cubic su3), # weak doublets with Gamma=-1, # dbar doublets with Gamma=-1, dim of linear solution space, # rational rays (-1: positive-dimensional curve), 0, eps, s];
     * 2,3: the primitive integral rays (mode 1) in block order, padded with zeros. Coefficients are traces of the actual operators, not supplied charges. */
    public static RationalMatrix separateSlotAnomalyCertificate(RationalVector in) {
        if(in.dimension()!=9) throw MathFailure.invalid("Supply [eps,s,mode,y_R1,y_L1,y_V1,y_R3,y_L3,y_V3]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s"); Rational md=in.get(2); if(!(md.equals(Rational.ZERO)||md.equals(Rational.ONE))) throw MathFailure.invalid("mode must be 0 or 1");
        int mode=md.signum(); S36Carrier m=s36Carrier(eps,s); Rational[][] co=s36AnomalyRows(m); Rational[] y=new Rational[6]; for(int k=0;k<6;k++) y[k]=in.get(3+k);
        Rational[] an=new Rational[5]; for(int r=0;r<5;r++) { an[r]=Rational.ZERO; for(int k=0;k<6;k++) an[r]=an[r].add(co[r][k].multiply(r==4?y[k].pow(3):y[k])); }
        boolean free=an[0].signum()==0&&an[1].signum()==0&&an[3].signum()==0&&an[4].signum()==0&&(mode==0||an[2].signum()==0);
        RationalMatrix Y=zero(64); for(int k=0;k<6;k++) Y=Y.add(m.P[k].scale(y[k])); List<RationalMatrix> nat=new ArrayList<>(m.D); nat.addAll(m.DB); nat.addAll(m.S); nat.add(m.G); nat.add(m.I);
        Rational trip=Rational.ZERO,wd=Rational.ZERO; for(int k=0;k<6;k++) { RationalMatrix gp=s36Mul(m.G,m.P[k]); if(k>=3) trip=trip.add(s36TrC(gp).divide(Rational.of(3)));
            if(s36BlockValue(m,m.Cw,k).signum()!=0 && s36BlockValue(m,m.G,k).signum()<0) wd=wd.add(s36TrC(m.P[k]).divide(Rational.of(2))); }
        List<Rational[]> lin=new ArrayList<>(); lin.add(co[0]); lin.add(co[1]); if(mode==1) lin.add(co[2]); lin.add(co[3]);
        List<RationalVector> ns=new RationalMatrix(lin.toArray(new Rational[0][])).nullspace(); int rays=-1; List<Rational[]> found=new ArrayList<>();
        if(ns.size()==2) { Rational A=Rational.ZERO,B=Rational.ZERO,C=Rational.ZERO,Dd=Rational.ZERO; Rational three=Rational.of(3);
            for(int k=0;k<6;k++) { Rational w=co[4][k],a=ns.get(0).get(k),b=ns.get(1).get(k); A=A.add(w.multiply(a.pow(3))); B=B.add(three.multiply(w).multiply(a).multiply(a).multiply(b)); C=C.add(three.multiply(w).multiply(a).multiply(b).multiply(b)); Dd=Dd.add(w.multiply(b.pow(3))); }
            if(A.signum()==0) found.add(s36Primitive(s36Arr(ns.get(0))));
            if(A.signum()!=0) for(Rational r:s36CubicRoots(new Rational[]{A,B,C,Dd})) { Rational[] v=new Rational[6]; for(int k=0;k<6;k++) v[k]=r.multiply(ns.get(0).get(k)).add(ns.get(1).get(k)); found.add(s36Primitive(v)); }
            rays=found.size(); }
        Rational[][] out=s30Z(4,8);
        out[0]=new Rational[]{an[0],an[1],an[2],an[3],an[4],flag(free),flag(s36AllComm(Collections.singletonList(Y),nat)),Rational.of(mode)};
        out[1]=new Rational[]{trip,wd,wd,Rational.of(ns.size()),Rational.of(rays),Rational.ZERO,Rational.of(eps),Rational.of(s)};
        for(int r=0;r<Math.min(2,found.size());r++) for(int k=0;k<6;k++) out[2+r][k]=found.get(r)[k];
        return new RationalMatrix(out);
    }

    // ---- T912 discrete self-dual deformation complex ----
    private static final int[][] S36_CP2={{1,2,3,4,5},{1,2,3,4,7},{1,2,3,5,8},{1,2,3,7,8},{1,2,4,5,6},{1,2,4,6,7},{1,2,5,6,8},{1,2,6,7,9},{1,2,6,8,9},{1,2,7,8,9},{1,3,4,5,9},{1,3,4,7,8},
        {1,3,4,8,9},{1,3,5,6,8},{1,3,5,6,9},{1,3,6,8,9},{1,4,5,6,7},{1,4,5,7,9},{1,4,7,8,9},{1,5,6,7,9},{2,3,4,5,9},{2,3,4,6,7},{2,3,4,6,9},{2,3,5,7,8},{2,3,5,7,9},{2,3,6,7,9},
        {2,4,5,6,8},{2,4,5,8,9},{2,4,6,8,9},{2,5,7,8,9},{3,4,6,7,8},{3,4,6,8,9},{3,5,6,7,8},{3,5,6,7,9},{4,5,6,7,8},{4,5,7,8,9}};
    private static List<int[]> s36Combos(int n,int k) { List<int[]> out=new ArrayList<>(); int[] c=new int[k]; for(int i=0;i<k;i++) c[i]=i;
        while(true) { out.add(c.clone()); int i=k-1; while(i>=0 && c[i]==n-k+i) i--; if(i<0) return out; c[i]++; for(int j=i+1;j<k;j++) c[j]=c[j-1]+1; } }
    private static List<int[]> s36Boundary6() { List<int[]> out=new ArrayList<>(); for(int[] c:s36Combos(6,5)) { int[] f=new int[5]; for(int i=0;i<5;i++) f[i]=c[i]+1; out.add(f); } return out; }
    /** Staircase triangulation of the product of two boundaries of the 3-simplex (S^2 x S^2), vertices (a,b) labelled 4a+b+1. */
    private static List<int[]> s36S2S2() { List<int[]> tri=s36Combos(4,3); Set<List<Integer>> out=new TreeSet<>(s36ListOrder());
        for(int[] a:tri) for(int[] b:tri) for(int[] st:s36Combos(4,2)) { int i=0,j=0; List<Integer> v=new ArrayList<>(); v.add(4*a[0]+b[0]+1);
            for(int t=0;t<4;t++) { boolean up=t==st[0]||t==st[1]; if(up) i++; else j++; v.add(4*a[i]+b[j]+1); } Collections.sort(v); out.add(v); }
        List<int[]> r=new ArrayList<>(); for(List<Integer> v:out) r.add(s36Ints(v)); return r; }
    private static Comparator<List<Integer>> s36ListOrder() { return (x,y)->{ for(int i=0;i<Math.min(x.size(),y.size());i++) { int c=Integer.compare(x.get(i),y.get(i)); if(c!=0) return c; } return Integer.compare(x.size(),y.size()); }; }
    private static int[] s36Ints(List<Integer> v) { int[] r=new int[v.size()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
    private static List<int[]> s36ConnectedSum(List<int[]> k1,List<int[]> k2,boolean flip) { int off=0; for(int[] f:k1) for(int x:f) off=Math.max(off,x);
        int[] f1=k1.get(0),f2=k2.get(0); Map<Integer,Integer> img=new HashMap<>(); for(int i=0;i<5;i++) img.put(f2[i],f1[i]); if(flip) { img.put(f2[0],f1[1]); img.put(f2[1],f1[0]); }
        List<int[]> out=new ArrayList<>(); for(int i=1;i<k1.size();i++) out.add(k1.get(i).clone());
        for(int i=1;i<k2.size();i++) { int[] f=new int[5]; for(int j=0;j<5;j++) { Integer m=img.get(k2.get(i)[j]); f[j]=m!=null?m:k2.get(i)[j]+off; } Arrays.sort(f); out.add(f); }
        return out; }
    private static List<int[]> s36Stellar(List<int[]> facets) { int nw=0; for(int[] f:facets) for(int x:f) nw=Math.max(nw,x); nw++; int[] f=facets.get(0);
        List<int[]> out=new ArrayList<>(); for(int i=1;i<facets.size();i++) out.add(facets.get(i)); for(int u=0;u<5;u++) { int[] g=new int[5]; int k=0; for(int v:f) if(v!=f[u]) g[k++]=v; g[4]=nw; Arrays.sort(g); out.add(g); }
        return out; }
    private static List<int[]> s36Triangulation(int code) { List<int[]> cp=new ArrayList<>(); for(int[] f:S36_CP2) cp.add(f.clone());
        switch(code) { case 0: return s36Boundary6(); case 1: return cp; case 2: return s36S2S2(); case 3: return s36ConnectedSum(cp,cp,false); case 4: return s36ConnectedSum(cp,cp,true);
            default: throw MathFailure.invalid("code must be 0 (boundary of 5-simplex), 1 (9-vertex CP2), 2 (S2xS2), 3 (CP2#CP2 gluing), 4 (flipped gluing)"); } }
    /** Exact rank of an integer matrix by sparse rational elimination. */
    private static int s36Rank(int[][] m,int cols) { return s36Echelon(s36Rat(m),cols,null).size(); }
    private static Rational[][] s36Rat(int[][] m) { Rational[][] r=new Rational[m.length][]; for(int i=0;i<m.length;i++) { r[i]=new Rational[m[i].length]; for(int j=0;j<m[i].length;j++) r[i][j]=Rational.of(m[i][j]); } return r; }
    /** Reduced echelon rows; pivots (if non-null) receives pivot columns in order. Each stored row is reduced against every earlier stored row. */
    private static List<Rational[]> s36Echelon(Rational[][] rows,int cols,List<Integer> pivots) { List<Rational[]> basis=new ArrayList<>(); List<Integer> piv=pivots!=null?pivots:new ArrayList<>();
        for(Rational[] r0:rows) { Rational[] v=r0.clone(); s36Reduce(v,basis,piv); int p=-1; for(int j=0;j<cols;j++) if(v[j].signum()!=0) { p=j; break; }
            if(p<0) continue; Rational inv=Rational.ONE.divide(v[p]); for(int j=0;j<cols;j++) if(v[j].signum()!=0) v[j]=v[j].multiply(inv);
            basis.add(v); piv.add(p); }
        return basis; }
    private static void s36Reduce(Rational[] v,List<Rational[]> basis,List<Integer> piv) { for(int i=0;i<basis.size();i++) { int p=piv.get(i); Rational f=v[p]; if(f.signum()==0) continue; Rational[] b=basis.get(i);
            for(int j=0;j<v.length;j++) if(b[j].signum()!=0) v[j]=v[j].subtract(f.multiply(b[j])); } }
    private static final class S36Complex { List<int[]> facets; List<List<int[]>> simp=new ArrayList<>(); List<Map<List<Integer>,Integer>> idx=new ArrayList<>(); int[] f=new int[5]; int[][][] delta=new int[4][][];
        int[] rank=new int[4]; int[] betti=new int[5]; int chi,rankB,anchorIndex; Rational[][] q; int bp,bn; boolean dd=true,qsym=true,pd,existingEuler; }
    private static final Map<Long,S36Complex> S36_COMPLEX_CACHE=new HashMap<>();
    private static synchronized S36Complex s36Complex(int code,int stellar) {
        long key=code*1000L+stellar; S36Complex cached=S36_COMPLEX_CACHE.get(key); if(cached!=null) return cached;
        List<int[]> facets=s36Triangulation(code); int[] anchor=facets.get(facets.size()-1).clone(); for(int i=0;i<stellar;i++) facets=s36Stellar(facets);
        S36Complex k=new S36Complex(); k.facets=new ArrayList<>(); for(int[] fct:facets) { int[] g=fct.clone(); Arrays.sort(g); k.facets.add(g); }
        for(int d=0;d<5;d++) { Set<List<Integer>> faces=new TreeSet<>(s36ListOrder()); for(int[] fct:k.facets) for(int[] c:s36Combos(5,d+1)) { List<Integer> x=new ArrayList<>(); for(int i:c) x.add(fct[i]); faces.add(x); }
            List<int[]> l=new ArrayList<>(); Map<List<Integer>,Integer> ix=new HashMap<>(); for(List<Integer> x:faces) { ix.put(x,l.size()); l.add(s36Ints(x)); } k.simp.add(l); k.idx.add(ix); k.f[d]=l.size(); }
        for(int d=0;d<4;d++) { int[][] m=new int[k.f[d+1]][k.f[d]]; for(int i=0;i<k.f[d+1];i++) { int[] t=k.simp.get(d+1).get(i);
                for(int j=0;j<d+2;j++) { List<Integer> face=new ArrayList<>(); for(int l=0;l<d+2;l++) if(l!=j) face.add(t[l]); m[i][k.idx.get(d).get(face)]+=(j%2==0?1:-1); } } k.delta[d]=m; }
        for(int d=0;d<3;d++) for(int[] row:k.delta[d+1]) for(int c=0;c<k.f[d];c++) { int sum=0; for(int l=0;l<row.length;l++) if(row[l]!=0) sum+=row[l]*k.delta[d][l][c]; k.dd&=sum==0; }
        for(int d=0;d<4;d++) k.rank[d]=s36Rank(k.delta[d],k.f[d]);
        k.betti=new int[]{k.f[0]-k.rank[0],k.f[1]-k.rank[0]-k.rank[1],k.f[2]-k.rank[1]-k.rank[2],k.f[3]-k.rank[2]-k.rank[3],k.f[4]-k.rank[3]};
        k.chi=k.f[0]-k.f[1]+k.f[2]-k.f[3]+k.f[4]; k.pd=k.betti[0]==k.betti[4]&&k.betti[1]==k.betti[3];
        List<mathematics.foundations.FiniteSet<Integer>> fs=new ArrayList<>(); for(int[] fct:k.facets) { List<Integer> x=new ArrayList<>(); for(int v:fct) x.add(v); fs.add(new mathematics.foundations.FiniteSet<>(x)); }
        k.existingEuler=new FiniteSimplicialComplex(fs).eulerCharacteristic().intValue()==k.chi;
        int[][] bm=new int[k.f[0]+k.f[2]][k.f[1]]; for(int i=0;i<k.f[1];i++) for(int j=0;j<k.f[0];j++) bm[j][i]=k.delta[0][i][j]; for(int i=0;i<k.f[2];i++) bm[k.f[0]+i]=k.delta[1][i].clone();
        k.rankB=s36Rank(bm,k.f[1]);
        // orientation by propagation from the anchor facet (kept by stellar refinement)
        k.anchorIndex=-1; for(int i=0;i<k.facets.size();i++) if(Arrays.equals(k.facets.get(i),anchor)) k.anchorIndex=i; if(k.anchorIndex<0) throw MathFailure.undefined("anchor facet lost");
        int[] sg=s36Orientation(k); Map<List<Integer>,Integer> tri=k.idx.get(2);
        // H^2 representatives: cocycles independent modulo coboundaries
        List<Integer> piv=new ArrayList<>(); Rational[][] cob=new Rational[k.f[1]][]; for(int i=0;i<k.f[1];i++) { cob[i]=new Rational[k.f[2]]; for(int j=0;j<k.f[2];j++) cob[i][j]=Rational.of(k.delta[1][j][i]); }
        List<Rational[]> basis=s36Echelon(cob,k.f[2],piv); List<Rational[]> reps=new ArrayList<>();
        for(RationalVector z:new RationalMatrix(s36Rat(k.delta[2])).nullspace()) { Rational[] v=s36Arr(z),w=v.clone(); s36Reduce(w,basis,piv); int p=-1; for(int j=0;j<w.length;j++) if(w[j].signum()!=0) { p=j; break; }
            if(p<0) continue; Rational inv=Rational.ONE.divide(w[p]); for(int j=0;j<w.length;j++) w[j]=w[j].multiply(inv); basis.add(w); piv.add(p); reps.add(v); }
        if(reps.size()!=k.betti[2]) throw MathFailure.undefined("H^2 representative count mismatch");
        int n=reps.size(); k.q=s30Z(n,n);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Rational s=Rational.ZERO; for(int i=0;i<k.facets.size();i++) { int[] fct=k.facets.get(i);
                Rational x=reps.get(a)[tri.get(Arrays.asList(fct[0],fct[1],fct[2]))],y=reps.get(b)[tri.get(Arrays.asList(fct[2],fct[3],fct[4]))]; if(x.signum()!=0&&y.signum()!=0) s=s.add(x.multiply(y).multiply(Rational.of(sg[i]))); }
            k.q[a][b]=s; }
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) k.qsym&=k.q[a][b].equals(k.q[b][a]);
        int[] in=s36Inertia(k.q); k.bp=in[0]; k.bn=in[1]; if(k.bp+k.bn!=n) throw MathFailure.undefined("degenerate intersection form");
        S36_COMPLEX_CACHE.put(key,k); return k;
    }
    private static int[] s36Orientation(S36Complex k) { Map<List<Integer>,List<int[]>> ridge=new HashMap<>();
        for(int i=0;i<k.facets.size();i++) { int[] f=k.facets.get(i); for(int j=0;j<5;j++) { List<Integer> r=new ArrayList<>(); for(int l=0;l<5;l++) if(l!=j) r.add(f[l]); ridge.computeIfAbsent(r,x->new ArrayList<>()).add(new int[]{i,j%2==0?1:-1}); } }
        for(List<int[]> v:ridge.values()) if(v.size()!=2) throw MathFailure.invalid("not a closed pseudomanifold");
        int[] sg=new int[k.facets.size()]; sg[k.anchorIndex]=1; Deque<Integer> st=new ArrayDeque<>(); st.push(k.anchorIndex);
        while(!st.isEmpty()) { int i=st.pop(); int[] f=k.facets.get(i); for(int j=0;j<5;j++) { List<Integer> r=new ArrayList<>(); for(int l=0;l<5;l++) if(l!=j) r.add(f[l]);
                List<int[]> pr=ridge.get(r); int[] me=pr.get(0)[0]==i?pr.get(0):pr.get(1),ot=pr.get(0)[0]==i?pr.get(1):pr.get(0); int want=-sg[i]*me[1]*ot[1];
                if(sg[ot[0]]==0) { sg[ot[0]]=want; st.push(ot[0]); } else if(sg[ot[0]]!=want) throw MathFailure.invalid("nonorientable"); } }
        return sg; }
    /** Sylvester inertia of a symmetric rational matrix by congruence elimination. */
    private static int[] s36Inertia(Rational[][] q0) { int n=q0.length; Rational[][] a=new Rational[n][]; for(int i=0;i<n;i++) a[i]=q0[i].clone(); int pos=0,neg=0; List<Integer> live=new ArrayList<>(); for(int i=0;i<n;i++) live.add(i);
        while(!live.isEmpty()) { int p=-1; for(int i:live) if(a[i][i].signum()!=0) { p=i; break; }
            if(p<0) { int pi=-1,pj=-1; for(int i:live) for(int j:live) if(i<j && a[i][j].signum()!=0 && pi<0) { pi=i; pj=j; } if(pi<0) break;
                for(int c=0;c<n;c++) a[pi][c]=a[pi][c].add(a[pj][c]); for(int r=0;r<n;r++) a[r][pi]=a[r][pi].add(a[r][pj]); continue; }
            Rational piv=a[p][p]; if(piv.signum()>0) pos++; else neg++; live.remove(Integer.valueOf(p));
            for(int i:live) { Rational f=a[i][p].divide(piv); for(int c=0;c<n;c++) a[i][c]=a[i][c].subtract(f.multiply(a[p][c])); }
            for(int i:live) { a[p][i]=Rational.ZERO; a[i][p]=Rational.ZERO; } }
        return new int[]{pos,neg}; }
    /** T912 (CDT input; used by the DA/O Dirac programme): discrete self-dual deformation complex on a closed oriented combinatorial 4-manifold.
     * Input [eps,orient,code,stellar]; code 0 boundary of the 5-simplex, 1 Kuehnel 9-vertex CP2, 2 staircase S2xS2, 3/4 the two gluings CP2#CP2; stellar = number of
     * successive 1->5 bistellar refinements (always of the current first facet). Operator B = delta0^T (+) delta1 : C^1 -> C^0 (+) (im delta1 (+) Harm^2_eps), where
     * Harm^2_eps is the eps-spectral subspace of the cup-product intersection form on harmonic 2-cochains (its dimension is the Sylvester inertia).
     * Rows: 0: [f0..f4, chi, orient, eps]; 1: [b0..b4, sigma, b2+, b2-]; 2: [dim ker B, dim coker B, index, -(chi+eps*sigma)/2, flag(equal), flag(delta^2=0), flag(Q symmetric), stellar];
     * 3: [rank delta0..3, rank B, code, flag(Poincare duality b0=b4,b1=b3), flag(existing FiniteSimplicialComplex Euler characteristic agrees)].
     * Index is a genuine rectangular index (dim C^1 differs from the codomain dimension). Continuum convergence is NOT computed here. */
    public static RationalMatrix discreteSelfDualComplexCertificate(RationalVector in) {
        if(in.dimension()!=4) throw MathFailure.invalid("Supply [eps,orient,code,stellar]"); int eps=s36Sign(in.get(0),"eps"),orient=s36Sign(in.get(1),"orient");
        Rational c=in.get(2),st=in.get(3); if(!c.denominator().equals(java.math.BigInteger.ONE)||!st.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("code and stellar must be integers");
        int code=c.numerator().intValue(),stellar=st.numerator().intValue(); if(stellar<0||stellar>6) throw MathFailure.invalid("stellar must be 0..6"); if(code<0||code>4) throw MathFailure.invalid("code must be 0..4");
        S36Complex k=s36Complex(code,stellar); int bp=orient>0?k.bp:k.bn,bn=orient>0?k.bn:k.bp,sigma=bp-bn,b2e=eps>0?bp:bn;
        int ker=k.f[1]-k.rankB,coker=k.f[0]+k.rank[1]+b2e-k.rankB,index=ker-coker; Rational formula=Rational.of(-(k.chi+eps*sigma),2);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(k.f[0]),Rational.of(k.f[1]),Rational.of(k.f[2]),Rational.of(k.f[3]),Rational.of(k.f[4]),Rational.of(k.chi),Rational.of(orient),Rational.of(eps)},
            {Rational.of(k.betti[0]),Rational.of(k.betti[1]),Rational.of(k.betti[2]),Rational.of(k.betti[3]),Rational.of(k.betti[4]),Rational.of(sigma),Rational.of(bp),Rational.of(bn)},
            {Rational.of(ker),Rational.of(coker),Rational.of(index),formula,flag(formula.equals(Rational.of(index))),flag(k.dd),flag(k.qsym),Rational.of(stellar)},
            {Rational.of(k.rank[0]),Rational.of(k.rank[1]),Rational.of(k.rank[2]),Rational.of(k.rank[3]),Rational.of(k.rankB),Rational.of(code),flag(k.pd),flag(k.existingEuler)}});
    }
    // ---- T914 Dixon fold idempotent (actual RationalDixonZ2 table) ----
    /** T914 (Two-Tier ONLY): fold idempotent p=(1+s e)/2, e=i_C (x) 1 (x) n (n=octonion unit 4) on the ACTUAL Dixon product. Input [s].
     * Rows: 0: [flag(e^2=1), rank L_p on W, rank L_p on A, flag(L_p idempotent), flag(e nuclear), flag(alpha automorphism of W), flag(alpha L_e alpha=-L_e), s];
     * 1: [flag(H_ext left units commute with L_e), common kernel of the H_ext units on L_p(W), dim su3_n (octonion derivations fixing n), dim su3_n commuting with alpha_O,
     *     dim of su3_n-fixed vectors in L_p(A), flag(su3_n lifts commute with L_p on A), flag(Theta=conj_C alpha antilinear involution), flag(Theta L_e Theta = L_e)]. */
    public static RationalMatrix dixonFoldIdempotentCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [s]"); int s=s36Sign(in.get(0),"s"); int[][] t=s27ProductTable(); int n=128,e=s27Real(0,0,4,1);
        boolean eSq=t[e][e]==1; RationalMatrix id=RationalMatrix.identity(n),le=s34M(s31Left(t,e)).scale(Rational.of(s)),p=id.add(le).scale(Rational.of(1,2));
        int[] asg=new int[n]; for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int part=0;part<2;part++) asg[s27Real(b,q,o,part)]=o>=4?-1:1;
        boolean aut=true; for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int v=t[a][b]; aut&=asg[Math.abs(v)-1]==asg[a]*asg[b]; }
        int[] tsg=new int[n]; for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int part=0;part<2;part++) tsg[s27Real(b,q,o,part)]=(o>=4?-1:1)*(part==1?-1:1);
        int[] ones=new int[n]; Arrays.fill(ones,1); RationalMatrix al=s28Diag(asg),th=s28Diag(tsg),lic=s34M(s31Left(t,s27Real(0,0,0,1)));
        boolean nuclear=true; for(int a=0;a<n && nuclear;a++) for(int b=0;b<n;b++) if(!(s35AssociativeTriple(t,e,a,b)&&s35AssociativeTriple(t,a,e,b)&&s35AssociativeTriple(t,a,b,e))) { nuclear=false; break; }
        boolean weak=true; List<Rational[]> wr=new ArrayList<>(); for(int q=1;q<4;q++) { RationalMatrix lh=s34M(s31Left(t,s27Real(0,q,0,0))); weak&=s36Comm(lh,le); RationalMatrix x=s36Mul(lh,p); for(int i=0;i<n;i++) { Rational[] r=new Rational[n]; for(int j=0;j<n;j++) r[j]=x.get(i,j); wr.add(r); } }
        int weakKer=p.rank()-(new RationalMatrix(wr.toArray(new Rational[0][])).rank()-0); // rank of (L_h P) stack = rank P when the units act invertibly on the image
        // octonion factor: derivations of the repository octonion product fixing unit 4, lifted to the A block
        Rational[][][] mo=new Rational[8][8][]; for(int a=0;a<8;a++) for(int b=0;b<8;b++) { RationalOctonion x=new RationalOctonion(s30E(8,a)).multiply(new RationalOctonion(s30E(8,b))); mo[a][b]=new Rational[8]; for(int i=0;i<8;i++) mo[a][b][i]=x.coordinate(i); }
        List<RationalMatrix> su3=s30Stab(s30Derivations(mo),s30E(8,4)); RationalMatrix ao=s28Diag(1,1,1,1,-1,-1,-1,-1); int su3a=s26CommutantWithin(su3,Collections.singletonList(ao)).size();
        int[] aIdx=new int[64]; int c=0; for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int part=0;part<2;part++) aIdx[c++]=s27Real(0,q,o,part);
        Rational[][] pa=s30Z(64,64); for(int i=0;i<64;i++) for(int j=0;j<64;j++) pa[i][j]=p.get(aIdx[i],aIdx[j]); RationalMatrix pA=new RationalMatrix(pa);
        boolean closed=true; for(int i=0;i<n;i++) for(int j=0;j<64;j++) { boolean inA=false; for(int x:aIdx) if(x==i) inA=true; if(!inA && p.get(i,aIdx[j]).signum()!=0) closed=false; }
        List<Rational[]> fr=new ArrayList<>(); boolean comm=true; RationalMatrix id64=RationalMatrix.identity(64);
        for(RationalMatrix dm:su3) { Rational[][] l=s30Z(64,64); for(int q=0;q<4;q++) for(int part=0;part<2;part++) for(int o1=0;o1<8;o1++) for(int o2=0;o2<8;o2++) l[(q*8+o1)*2+part][(q*8+o2)*2+part]=dm.get(o1,o2);
            RationalMatrix lm=new RationalMatrix(l); comm&=s36Comm(lm,pA); for(int i=0;i<64;i++) fr.add(s36Arr(lm.row(i))); }
        RationalMatrix ip=id64.subtract(pA); for(int i=0;i<64;i++) fr.add(s36Arr(ip.row(i))); int fixed=64-new RationalMatrix(fr.toArray(new Rational[0][])).rank();
        return new RationalMatrix(new Rational[][]{
            {flag(eSq),Rational.of(p.rank()),Rational.of(pA.rank()),flag(s36Mul(p,p).equals(p)&&closed),flag(nuclear),flag(aut),flag(s36Mul(s36Mul(al,le),al).equals(le.scale(Rational.of(-1)))),Rational.of(s)},
            {flag(weak),Rational.of(weakKer),Rational.of(su3.size()),Rational.of(su3a),Rational.of(fixed),flag(comm),flag(s36Mul(th,th).equals(id)&&s36Mul(s36Mul(th,lic),th).equals(lic.scale(Rational.of(-1)))),flag(s36Mul(s36Mul(th,le),th).equals(le))}});
    }
    // ---- T915 orientation torsor of the carrier ----
    /** T915 (DA/O; CST transfer): reflection R=diag(1,1,1,-1) of V (fixing the fold vector e_4) induces Phi = 1 (+) Lambda^2(R) (+) R : E_eps -> E_{-eps}. Input [eps].
     * Rows: 0: [flag(Phi algebra isomorphism mu_eps -> mu_-eps), flag(identity is NOT an isomorphism), flag(Phi d Phi^-1 = d'), flag(Phi dbar Phi^-1 = dbar'), flag(Phi su3_n Phi^-1 = su3_n'),
     *   flag(Phi L_n Phi^-1 = L_n'), flag(Phi alpha Phi^-1 = alpha), eps];
     * 1: [flag(anomaly coefficient rows equal for eps and -eps), flag(equal for s and -s (fold conjugation 3<->3bar)), flag(Gamma/Casimir block tables equal), 0,0,0,0,0]. */
    public static RationalMatrix orientationTorsorCarrierCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [eps]"); int eps=s36Sign(in.get(0),"eps");
        Rational[][][] om=s30Omega(eps),om2=s30Omega(-eps),m1=s30SolderedProduct(eps,-1),m2=s30SolderedProduct(-eps,-1); Rational[][] r=s34D4(1,1,1,-1); Rational[][] ph=s30Z(8,8); ph[0][0]=Rational.ONE;
        for(int i=0;i<4;i++) ph[4+i][4+i]=r[i][i]; Rational q=Rational.of(1,4);
        for(int a=0;a<3;a++) { Rational[][] img=s30MM(s30MM(r,om[a]),s30T(r)); for(int b=0;b<3;b++) ph[1+b][1+a]=s30Tr(s30MM(s30T(om2[b]),img)).multiply(q); }
        RationalMatrix phi=new RationalMatrix(ph),phinv=phi.inverse(); boolean iso=true,idIso=true;
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { iso&=Arrays.equals(s30Apply(phi,m1[a][b]),s30Mul(m2,s30Col(phi,a),s30Col(phi,b))); idIso&=Arrays.equals(m1[a][b],m2[a][b]); }
        S36Carrier c1=s36Carrier(eps,1),c2=s36Carrier(-eps,1),c3=s36Carrier(eps,-1);
        List<RationalMatrix> d=new ArrayList<>(),db=new ArrayList<>(),su=new ArrayList<>(); for(RationalMatrix x:c1.d) d.add(s36Mul(s36Mul(phi,x),phinv)); for(RationalMatrix x:c1.db) db.add(s36Mul(s36Mul(phi,x),phinv)); for(RationalMatrix x:c1.su3) su.add(s36Mul(s36Mul(phi,x),phinv));
        boolean dOk=s34IntersectDim(d,c2.d)==3&&s30SpanDim(c2.d)==3,dbOk=s34IntersectDim(db,c2.db)==3&&s30SpanDim(c2.db)==3,suOk=s34IntersectDim(su,c2.su3)==8;
        Rational[][] a1=s36AnomalyRows(c1),a2=s36AnomalyRows(c2),a3=s36AnomalyRows(c3); boolean tab=true;
        for(int k=0;k<6;k++) { tab&=s36BlockValue(c1,c1.G,k).equals(s36BlockValue(c2,c2.G,k))&&s36BlockValue(c1,c1.Cw,k).equals(s36BlockValue(c2,c2.Cw,k))&&s36BlockValue(c1,c1.Cb,k).equals(s36BlockValue(c2,c2.Cb,k))&&s36BlockValue(c1,c1.Cs,k).equals(s36BlockValue(c2,c2.Cs,k)); }
        return new RationalMatrix(new Rational[][]{
            {flag(iso),flag(!idIso),flag(dOk),flag(dbOk),flag(suOk),flag(s36Mul(s36Mul(phi,c1.ln),phinv).equals(c2.ln)),flag(s36Mul(s36Mul(phi,c1.alpha),phinv).equals(c2.alpha)),Rational.of(eps)},
            {flag(Arrays.deepEquals(a1,a2)),flag(Arrays.deepEquals(a1,a3)),flag(tab),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    // ===================== Session 37 (T919+) =====================
    /** Unital Q-algebra generated by gens inside M_n(Q): closure under products, exact. */
    private static List<RationalMatrix> s37Closure(List<RationalMatrix> gens,int n,int cap) {
        List<RationalMatrix> cur=new ArrayList<>(); List<Rational[]> rows=new ArrayList<>();
        class Adder { boolean add(RationalMatrix m) {
            Rational[] flat=new Rational[n*n]; int c=0; for(int i=0;i<n;i++) for(int j=0;j<n;j++) flat[c++]=m.get(i,j);
            List<Rational[]> test=new ArrayList<>(rows); test.add(flat);
            if(new RationalMatrix(test.toArray(new Rational[0][])).rank()==rows.size()) return false;
            rows.add(flat); cur.add(m); return true; } }
        Adder ad=new Adder(); ad.add(RationalMatrix.identity(n)); for(RationalMatrix g:gens) ad.add(g);
        boolean changed=true; while(changed) { if(cur.size()>=cap) throw MathFailure.undefined("algebra closure exceeds cap"); changed=false; List<RationalMatrix> snap=new ArrayList<>(cur);
            for(RationalMatrix a:snap) for(RationalMatrix b:snap) if(ad.add(s36Mul(a,b))) changed=true; }
        return cur;
    }
    private static boolean s37Commuting(List<RationalMatrix> a,List<RationalMatrix> b) { for(RationalMatrix x:a) for(RationalMatrix y:b) if(!s36Comm(x,y)) return false; return true; }
    private static boolean s37Noncommutative(List<RationalMatrix> a) { for(RationalMatrix x:a) for(RationalMatrix y:a) if(!s36Comm(x,y)) return true; return false; }
    private static int s37Nonzero(RationalMatrix m) { int c=0; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) if(m.get(i,j).signum()!=0) c++; return c; }
    private static RationalMatrix s37Swap(int n) { Rational[][] m=s30Z(n*n,n*n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i*n+j][j*n+i]=Rational.ONE; return new RationalMatrix(m); }
    /** T919 (DA/O, P1): real structure and finite-Dirac obstruction on the T911 separate-slot carrier M = E (x)_R (E, s L_n).
     * Input [eps,s]. The native algebra is A = <d,dbar> (x) <su3_n> acting on the 64-dimensional real space M (26*19 = 494 exact dimensions).
     * Order-zero [pi(a), J pi(b) J^-1] = 0 forces J pi(A) J^-1 (a space of dimension dim A) into the commutant A' (dim 3*6 = 18),
     * which is impossible for every antiunitary J = U conj. The two native candidates are checked directly: J_C = conj and
     * J_S = swap o conj. D_cl = sum_i L_{v_i} (x) L_{v_i} is the canonical soldered-Dirac candidate.
     * Rows (8 columns):
     * 0: [dim B1, dim B1', dim B2, dim B2', dim A, dim A', flag(dim A <= dim A' i.e. order-zero possible), eps];
     * 1: [flag(B1 noncommutative), flag(B2 noncommutative), flag(J_C order-zero on B1), flag(J_C order-zero on B2),
     *     flag(J_S order-zero on A), nonzero entries of the witness [d_0,su3_0], flag(swap^2=1), s];
     * 2: [flag(J_C Gamma J_C^-1 = Gamma), flag(J_C Gamma' J_C^-1 = -Gamma'), flag(J_S Gamma J_S^-1 = Gamma),
     *     flag(J_S Gamma J_S^-1 = -Gamma), flag(J_C^2=1), flag(J_S^2=1), 0, 0];
     * 3: [flag(D_cl self-adjoint), flag({D_cl,Gamma}=0), flag([D_cl,I]=0), flag(D_cl^2(D_cl^2-4)(D_cl^2-16)=0),
     *     rank D_cl, kernel D_cl, tr D_cl^2, nonzero entries of the first-order witness [[D_cl,1(x)su3_0],su3_0(x)1]];
     * 4: [dim colour-factor commutant 64*dim B2', flag(J_S order-zero on 1(x)B2), flag(J_S Gamma J_S^-1 = 1(x)alpha),
     *     flag(1(x)alpha = Gamma), flag(1(x)alpha = -Gamma), 0, 0, 0];
     * 5: verified annihilating cubic coefficients of D_cl^2: [1,-20,64,0,0,0,0,0];
     * 6: [tr D_cl^2, tr D_cl^4, tr D_cl^6, tr D_cl^8, 0,0,0,0];
     * 7: [rank(D_cl: H_+ -> H_-), dim ker on H_+, dim ker on H_-, graded index, 0,0,0,0].
     * Status: the no-go is PROVEN_EXACT_FINITE at this representation; it does not by itself exclude a doubled carrier. */
    public static RationalMatrix realStructureDiracNoGoCertificate(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps,s]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s"); S36Carrier m=s36Carrier(eps,s);
        List<RationalMatrix> g1=new ArrayList<>(m.d); g1.addAll(m.db); List<RationalMatrix> B1=s37Closure(g1,8,128),B2=s37Closure(m.su3,8,128);
        int c1=s26Commutant(B1,8).size(),c2=s26Commutant(B2,8).size();
        int dimA=B1.size()*B2.size(),dimAp=c1*c2;
        boolean nc1=s37Noncommutative(B1),nc2=s37Noncommutative(B2);
        boolean jsFull=s37Commuting(g1,m.su3); int witness=s37Nonzero(s36Mul(m.d.get(0),m.su3.get(0)).subtract(s36Mul(m.su3.get(0),m.d.get(0))));
        RationalMatrix id64=RationalMatrix.identity(64),z64=zero(64),id8=RationalMatrix.identity(8);
        // KO signs on M_C = M (+) iM (real 128-space): J_C = diag(1,-1), chi = -i I_C, Gamma' = Gamma chi.
        RationalMatrix iC=s36Block(z64,id64.scale(Rational.of(-1)),id64,z64),JC=s36Block(id64,z64,z64,id64.scale(Rational.of(-1)));
        RationalMatrix GC=s36Block(m.G,z64,z64,m.G),ICc=s36Block(m.I,z64,z64,m.I),chi=s36Mul(iC,ICc).scale(Rational.of(-1)),gp=s36Mul(GC,chi);
        RationalMatrix S64=s37Swap(8),S128=s36Block(S64,z64,z64,S64),JS=s36Mul(S128,JC);
        boolean jcG=s36Comm(JC,GC),jcgp=s36Mul(JC,gp).equals(s36Mul(gp,JC).scale(Rational.of(-1)));
        boolean jsG=s36Comm(JS,GC),jsGneg=s36Mul(JS,GC).equals(s36Mul(GC,JS).scale(Rational.of(-1)));
        boolean js2=s36Mul(JS,JS).equals(RationalMatrix.identity(128)),jc2=s36Mul(JC,JC).equals(RationalMatrix.identity(128));
        // canonical soldered Dirac D_cl = sum_i L_{v_i} (x) L_{v_i}.
        RationalMatrix Dcl=zero(64); List<RationalMatrix> Vb=new ArrayList<>();
        for(int k=0;k<4;k++) Vb.add(s30LeftMult(m.mu,s30E(8,4+k)));
        for(RationalMatrix x:Vb) Dcl=Dcl.add(s36Kron(x,x));
        boolean sa=Dcl.equals(Dcl.transpose()),odd=s36Mul(Dcl,m.G).add(s36Mul(m.G,Dcl)).equals(zero(64)),commI=s36Comm(Dcl,m.I);
        RationalMatrix D2=s36Mul(Dcl,Dcl),D4=s36Mul(D2,D2),D6=s36Mul(D4,D2),D8=s36Mul(D4,D4);
        RationalMatrix ann=s36Mul(s36Mul(D2,D2.subtract(id64.scale(Rational.of(4)))),D2.subtract(id64.scale(Rational.of(16))));
        int rk=Dcl.rank(),ker=64-rk;
        // graded block D_cl: H_+ -> H_- and its kernel split (T921 exact finite index)
        int[] plus=new int[32],minus=new int[32]; int cp=0,cm=0; for(int i=0;i<4;i++) for(int k=0;k<8;k++) plus[cp++]=i*8+k; for(int i=4;i<8;i++) for(int k=0;k<8;k++) minus[cm++]=i*8+k;
        Rational[][] X= s30Z(32,32); for(int a=0;a<32;a++) for(int b=0;b<32;b++) X[a][b]=Dcl.get(plus[a],minus[b]);
        int rankPlus=new RationalMatrix(X).rank(),kerPlus=32-rankPlus,kerMinus=32-rankPlus;
        RationalMatrix S0=s36Kron(id8,m.su3.get(0)),S0w=s36Kron(m.su3.get(0),id8);
        int fo=s37Nonzero(s36Mul(s36Mul(Dcl,S0).subtract(s36Mul(S0,Dcl)),S0w).subtract(s36Mul(S0w,s36Mul(Dcl,S0).subtract(s36Mul(S0,Dcl)))));
        boolean colOZ=true; for(RationalMatrix a:m.su3) for(RationalMatrix b:m.su3) colOZ&=s36Comm(s36Kron(id8,a),s36Kron(b,id8));
        RationalMatrix SGS=s36Mul(s36Mul(S64,m.G),S64),alpha2=s36Kron(id8,m.alpha);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(B1.size()),Rational.of(c1),Rational.of(B2.size()),Rational.of(c2),Rational.of(dimA),Rational.of(dimAp),flag(dimA<=dimAp),Rational.of(eps)},
            {flag(nc1),flag(nc2),flag(!nc1),flag(!nc2),flag(jsFull),Rational.of(witness),flag(s36Mul(S64,S64).equals(id64)),Rational.of(s)},
            {flag(jcG),flag(jcgp),flag(jsG),flag(jsGneg),flag(jc2),flag(js2),Rational.ZERO,Rational.ZERO},
            {flag(sa),flag(odd),flag(commI),flag(ann.equals(zero(64))),Rational.of(rk),Rational.of(ker),s36Tr(D2),Rational.of(fo)},
            {Rational.of(64L*c2),flag(colOZ),flag(SGS.equals(alpha2)),flag(alpha2.equals(m.G)),flag(alpha2.equals(m.G.scale(Rational.of(-1)))),Rational.ZERO,Rational.ZERO,Rational.ZERO},
            {Rational.ONE,Rational.of(-20),Rational.of(64),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO},
            {s36Tr(D2),s36Tr(D4),s36Tr(D6),s36Tr(D8),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO},
            {Rational.of(rankPlus),Rational.of(kerPlus),Rational.of(kerMinus),Rational.of(kerPlus-kerMinus),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** T920 (DA/O, P1; sharpens T910/T913 GF3): the fold stabiliser so(3)=Stab(so(4),n) acts on Lambda^2_eps by the adjoint
     * (irreducible) representation. Input [eps]. Its commutant on Lambda^2_eps is exactly the scalars, so no globally FIXED
     * invariant line exists. Projectivisation x -> R x IS nonconstant and equivariant when x is supplied.
     * The returned rank 3 is span{x,g.x}, NOT orbit tangent dimension (which is 2 on the sphere).
     * A transverse vector t selects the line n ^ t, whose self-dual components are (1/2)e_a, but t is not native data.
     * Rows (8 columns):
     * 0: [dim so(4), dim Stab(so(4),n), dim commutant on Lambda^2_eps, flag(irreducible), flag(no invariant line), flag(Casimir scalar), eps, generic-orbit rank];
     * 1: [Casimir constant, n^e_1 along Omega_0, 0, 0, n^e_2 along Omega_1, 0, 0, 0];
     * 2: [n^e_3 along Omega_2, flag(commutant = scalars), 0,0,0,0,0,0].
     * Native GF3 remains OPEN; this excludes a fixed axis from (V,g,orientation,n) alone, not input-dependent equivariant maps. */
    public static RationalMatrix gf3AxisStabilizerCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [eps]"); int eps=s36Sign(in.get(0),"eps");
        Rational[][][] om=s30Omega(eps); Rational q=Rational.of(1,4);
        List<Rational[][]> so=new ArrayList<>(); for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) { Rational[][] x=s30Z(4,4); x[i][j]=Rational.ONE; x[j][i]=Rational.of(-1); so.add(x); }
        List<Rational[][]> stab=new ArrayList<>(); for(Rational[][] x:so) { boolean fix=true; for(int i=0;i<4;i++) if(x[i][0].signum()!=0) fix=false; if(fix) stab.add(x); }
        List<RationalMatrix> rep=new ArrayList<>();
        for(Rational[][] x:stab) { Rational[][] a=s30Z(3,3);
            for(int c=0;c<3;c++) { Rational[][] cur=s30MM(x,om[c]),cur2=s30MM(om[c],x),diff=s30Z(4,4); for(int i=0;i<4;i++) for(int j=0;j<4;j++) diff[i][j]=cur[i][j].subtract(cur2[i][j]);
                for(int b=0;b<3;b++) a[b][c]=s30Tr(s30MM(s30T(om[b]),diff)).multiply(q); }
            rep.add(new RationalMatrix(a)); }
        int comm=s26Commutant(rep,3).size();
        RationalMatrix cas=zero(3); for(RationalMatrix r:rep) cas=cas.add(s36Mul(r,r));
        boolean scalar=true; Rational cval=cas.get(0,0); for(int i=0;i<3;i++) for(int j=0;j<3;j++) scalar&=cas.get(i,j).equals(i==j?cval:Rational.ZERO);
        List<Rational[]> orb=new ArrayList<>(); orb.add(new Rational[]{Rational.ONE,Rational.of(2),Rational.of(3)});
        for(RationalMatrix r:rep) { Rational[] w=new Rational[3]; for(int i=0;i<3;i++) w[i]=r.get(i,0).add(r.get(i,1).multiply(Rational.of(2))).add(r.get(i,2).multiply(Rational.of(3))); orb.add(w); }
        int orbit=new RationalMatrix(orb.toArray(new Rational[0][])).rank();
        Rational[] co=new Rational[3];
        for(int a=1;a<=3;a++) { Rational[][] w=s30Z(4,4); w[0][a]=Rational.ONE; w[a][0]=Rational.of(-1); co[a-1]=s30Tr(s30MM(s30T(om[a-1]),w)).multiply(q); }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(6),Rational.of(stab.size()),Rational.of(comm),flag(comm==1),flag(comm==1),flag(scalar),Rational.of(eps),Rational.of(orbit)},
            {cval,co[0],Rational.ZERO,Rational.ZERO,co[1],Rational.ZERO,Rational.ZERO,Rational.ZERO},
            {co[2],flag(comm==1),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }

    /** T925. External complexification of the literal 64-real carrier, NOT the 32-complex I-polarisation.
     * Input [eps,s,m], 1<=m<=10000. Rows 0: factor/commutant dimensions and transpose closure;
     * 1: [494,18*m*m,dimension-inequality,6,m,64*m,9,0];
     * 2: [regular doubled dimension=988,complex Dirac parameters=485,real parameters=970,centre=9,0,0,0,0];
     * next 9 rows [simple block size, literal multiplicity, repeated multiplicity,block dimension,0,0,0,0].
     * Row 12 [minimal repeated multiplicity with inherited grading and KO6=12,explicit N valid,nonzero first-order D possible=0,dim H at m=12,dim H+,dim H-,0,0].
     * Stronger obstruction: Gamma=pi(z) for a central involution z. KO6 and first order with (z,z) force -4D=0.
     * Inequality true is NECESSARY ONLY. Complex bimodules have multiplicity matrix N>=0; J requires symmetric N.
     * On repeated carriers: sum_j N_ij n_j = m*r_i; KO-6 additionally splits chirality as in the proof. */
    public static RationalMatrix nativeSpectralBimoduleCertificate(RationalVector in) {
        if(in.dimension()!=3) throw MathFailure.invalid("Supply [eps,s,m]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s");
        Rational mm=in.get(2); if(!mm.denominator().equals(java.math.BigInteger.ONE)||mm.signum()<=0||mm.compareTo(Rational.of(10000))>0) throw MathFailure.invalid("integer multiplicity 1..10000");
        int m=mm.numerator().intValue(); S36Carrier c=s36Carrier(eps,s);
        List<RationalMatrix> gs=new ArrayList<>(c.d); gs.addAll(c.db);
        List<RationalMatrix> b1=s37Closure(gs,8,128),b2=s37Closure(c.su3,8,128);
        boolean star=true; for(RationalMatrix x:gs) star&=x.transpose().equals(x.scale(Rational.of(-1)));
        for(RationalMatrix x:c.su3) star&=x.transpose().equals(x.scale(Rational.of(-1)));
        // B1 preserves 1+3+4. Its full dimension 1+9+16 proves equality with these matrix blocks.
        boolean block=true; for(RationalMatrix x:b1) for(int i=0;i<8;i++) for(int j=0;j<8;j++)
            if((i==0?0:i<4?1:2)!=(j==0?0:j<4?1:2)) block&=x.get(i,j).signum()==0;
        // B2 fixes span{1,n}, is complex linear on its orthogonal six-space, and acts by the same scalar on both fixed lines.
        for(RationalMatrix x:b2) { block&=x.get(0,0).equals(x.get(4,4));
            for(int i=0;i<8;i++) if(i!=0&&i!=4) { block&=x.get(0,i).signum()==0&&x.get(4,i).signum()==0&&x.get(i,0).signum()==0&&x.get(i,4).signum()==0; }
            block&=x.get(0,4).signum()==0&&x.get(4,0).signum()==0&&s36Comm(x,c.ln); }
        int ca=s26Commutant(b1,8).size()*s26Commutant(b2,8).size();
        if(!star||!block||b1.size()!=26||b2.size()!=19||ca!=18) throw MathFailure.undefined("native factor decomposition failed");
        Rational[][] out=s30Z(13,8);
        out[0]=new Rational[]{Rational.of(26),Rational.of(3),Rational.of(19),Rational.of(6),flag(star),flag(block),Rational.of(eps),Rational.of(s)};
        out[1]=new Rational[]{Rational.of(494),Rational.of(18L*m*m),flag(18L*m*m>=494),Rational.of(6),Rational.of(m),Rational.of(64L*m),Rational.of(9),Rational.ZERO};
        out[2]=new Rational[]{Rational.of(988),Rational.of(485),Rational.of(970),Rational.of(9),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO};
        int k=3; for(int a:new int[]{1,3,4}) for(int j=0;j<3;j++) { int n=a*(j==0?1:3),r=j==0?2:1;
            out[k][0]=Rational.of(n);out[k][1]=Rational.of(r);out[k][2]=Rational.of((long)m*r);out[k][3]=Rational.of(n*n);k++; }
        // Exact bipartite KO6 bimodule at m=12: N_ij=N_ji, signs are opposite across every occupied edge.
        int[] dims={1,3,3,3,9,9,4,12,12},mult={2,1,1,2,1,1,2,1,1};int[][] N=new int[9][9];
        int[][] edges={{0,6,6},{3,6,6},{1,7,1},{4,7,1},{2,8,1},{5,8,1}};
        for(int[] e:edges)N[e[0]][e[1]]=N[e[1]][e[0]]=e[2];
        boolean valid=true;for(int i=0;i<9;i++){int sum=0;for(int j=0;j<9;j++){sum+=N[i][j]*dims[j];if(N[i][j]!=0)valid&=(i<6)!=(j<6);}valid&=sum==12*mult[i];}
        if(!valid)throw MathFailure.undefined("minimal KO6 bimodule witness failed");
        out[12]=new Rational[]{Rational.of(12),flag(valid),Rational.ZERO,Rational.of(768),Rational.of(384),Rational.of(384),Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(out);
    }
    /** T920/T926. Orthogonal projector onto the line spanned by SUPPLIED nonzero x in R^3.
     * P(gx)=g P(x) g^T for orthogonal g; nonconstant, so the old stronger T920 assertion is false.
     * This operation does not select x from native geometry. */
    public static RationalMatrix gf3ProjectiveLine(RationalVector x) {
        if(x.dimension()!=3||x.dot(x).signum()==0) throw MathFailure.invalid("nonzero transverse three-vector required");
        Rational[][] p=s30Z(3,3); for(int i=0;i<3;i++) for(int j=0;j<3;j++) p[i][j]=x.get(i).multiply(x.get(j)).divide(x.dot(x));
        return new RationalMatrix(p);
    }
    private static mathematics.structures.SemiFreeDGA s38CE(List<RationalMatrix> gens) {
        int n=gens.size();Rational[][] cols=s30Z(64,n);for(int j=0;j<n;j++)for(int a=0;a<8;a++)for(int b=0;b<8;b++)cols[8*a+b][j]=gens.get(j).get(a,b);
        RationalMatrix basis=new RationalMatrix(cols);if(basis.rank()!=n)throw MathFailure.undefined("dependent gauge generators");
        Rational[] constants=new Rational[n*n*n];Arrays.fill(constants,Rational.ZERO);
        for(int i=0;i<n;i++)for(int j=0;j<n;j++){RationalMatrix bracket=s36Mul(gens.get(i),gens.get(j)).subtract(s36Mul(gens.get(j),gens.get(i)));Rational[] rhs=new Rational[64];
            for(int a=0;a<8;a++)for(int b=0;b<8;b++)rhs[8*a+b]=bracket.get(a,b);
            mathematics.linear.RationalAffineSpace solution=basis.solve(new RationalVector(rhs));if(solution.isEmpty())throw MathFailure.undefined("gauge span not bracket closed");
            for(int k=0;k<n;k++)constants[(k*n+i)*n+j]=solution.particular().get(k);}
        // Construct from actual brackets, avoiding RationalSuperMatrix's unrelated size-four representation cap.
        return new mathematics.structures.LieSuperElement.Structure(new int[n],new RationalTensor(new int[]{n,n,n},constants)).chevalleyEilenberg();
    }
    /** T927. Exact low CE cohomology with TRIVIAL coefficient module span{P_k}; NOT the fermion representation.
     * Input [eps,mode] (0 GF1, 1 GF1+, 2 maximal centre). Central gauge dimension 1,1,6 respectively.
     * Uses the existing CE/SemiFreeDGA owner separately on the actual native simple factors; Kunneth gives the full low-degree result.
     * Rows 0 [dim g,dim semisimple,dim centre,H0,H1,H2,Der(C^6)=0,mode];
     * 1 [dim C0,dim C1,dim C2,rank d0,rank d1,rank d2,1,eps];
     * 2 [H0(su2),H1(su2),H2(su2),H0(su3),H1(su3),H2(su3),H1(dbar),H2(dbar)].
     * No local BRST H^(1,4), global anomaly, or torsion computation is claimed. */
    public static RationalMatrix sixBlockCECertificate(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps,mode]"); int eps=s36Sign(in.get(0),"eps");
        Rational md=in.get(1); if(!(md.equals(Rational.ZERO)||md.equals(Rational.ONE)||md.equals(Rational.of(2)))) throw MathFailure.invalid("mode 0..2");
        int mode=md.numerator().intValue(); S36Carrier c=s36Carrier(eps,1);
        mathematics.structures.SemiFreeDGA d=s38CE(c.d),su=s38CE(c.su3),db=s38CE(c.db);
        int[] h=new int[8]; for(int k=0;k<3;k++) {h[k]=d.cohomologyDimension(k,k);h[3+k]=su.cohomologyDimension(k,k);}
        h[6]=db.cohomologyDimension(1,1);h[7]=db.cohomologyDimension(2,2);
        if(!Arrays.equals(h,new int[]{1,0,0,1,0,0,0,0})) throw MathFailure.undefined("simple-factor CE control failed");
        int z=mode==2?6:1,ss=mode==0?11:14,g=ss+z,h1=6*z,h2=3*z*(z-1),c2=3*g*(g-1);
        Rational[][] o=s30Z(3,8); o[0]=new Rational[]{Rational.of(g),Rational.of(ss),Rational.of(z),Rational.of(6),Rational.of(h1),Rational.of(h2),Rational.ZERO,Rational.of(mode)};
        o[1]=new Rational[]{Rational.of(6),Rational.of(6*g),Rational.of(c2),Rational.ZERO,Rational.of(6*ss),Rational.of(c2-6*ss-h2),Rational.ONE,Rational.of(eps)};
        for(int i=0;i<8;i++) o[2][i]=Rational.of(h[i]); return new RationalMatrix(o);
    }
    /** T928/T932/T934. Actual nonassociative W product, sign-map tests on ALL 128^2 basis pairs.
     * Input [s]. Row 0: [Theta multiplicative,Theta anti-multiplicative,Theta^2=1,Theta antilinear,Theta fixes p,alpha exchanges p,alpha commutes Theta,s].
     * Row 1: [fold dim_R,alpha preserves fold,Theta KO6,full regular W left action preserves fold,compressed strict action multiplicative,Theta nucleus-module intertwiner,1,0].
     * Failures refer only to the full left-regular/strict-compression category and inherited alpha grading.
     * Theta is an antilinear automorphism, not an anti-map; its restriction intertwines the Theta-twisted nucleus module. */
    public static RationalMatrix dixonThetaFoldModuleCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [s]");int s=s36Sign(in.get(0),"s"); int[][] t=s27ProductTable();int n=128;
        int[] th=new int[n],al=new int[n]; for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<2;p++) {
            int k=s27Real(b,q,o,p);al[k]=o>=4?-1:1;th[k]=al[k]*(p==1?-1:1); }
        boolean aut=true,anti=true;for(int a=0;a<n;a++) for(int b=0;b<n;b++) {int v=t[a][b],w=t[b][a];aut&=th[Math.abs(v)-1]==th[a]*th[b];anti&=v*th[Math.abs(v)-1]==w*th[a]*th[b];}
        RationalMatrix T=s28Diag(th),A=s28Diag(al),id=RationalMatrix.identity(n),le=s34M(s31Left(t,s27Real(0,0,4,1))),P=id.add(le.scale(Rational.of(s))).scale(Rational.of(1,2));
        RationalMatrix li=s34M(s31Left(t,1)),lx=s34M(s31Left(t,s27Real(0,0,1,0))),compressed=s36Mul(s36Mul(P,lx),P);
        boolean intertwine=true;for(int q=0;q<4;q++) {RationalMatrix lh=s34M(s31Left(t,s27Real(0,q,0,0)));intertwine&=s36Comm(lh,P)&&s36Comm(T,lh);}
        return new RationalMatrix(new Rational[][]{
            {flag(aut),flag(anti),flag(s36Mul(T,T).equals(id)),flag(s36Mul(T,li).equals(s36Mul(li,T).scale(Rational.of(-1)))),flag(s36Comm(T,P)),flag(s36Mul(s36Mul(A,P),A).equals(id.subtract(P))),flag(s36Comm(A,T)),Rational.of(s)},
            {Rational.of(P.rank()),flag(s36Comm(A,P)),flag(s36Mul(T,T).equals(id.scale(Rational.of(-1)))),flag(s36Comm(lx,P)),flag(s36Mul(compressed,compressed).equals(P.scale(Rational.of(-1)))),flag(intertwine),Rational.ONE,Rational.ZERO}});
    }

    // ===================== Session 39 (T925.D+), audited and corrected in Session 40 =====================
    private static int s39SymmetricDim(List<RationalMatrix> basis) {
        if(basis.isEmpty()) return 0; int n=basis.get(0).rows(),m=basis.size(); List<Rational[]> rows=new ArrayList<>();
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] row=new Rational[m]; boolean nz=false;
            for(int k=0;k<m;k++) { row[k]=basis.get(k).get(i,j).subtract(basis.get(k).get(j,i)); if(row[k].signum()!=0) nz=true; }
            if(nz) rows.add(row); }
        return rows.isEmpty()?m:m-new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }
    private static boolean s39InSpan(List<RationalMatrix> basis,RationalMatrix target) {
        List<RationalMatrix> u=new ArrayList<>(basis); u.add(target); return s30SpanDim(u)==s30SpanDim(basis);
    }
    /** Symmetric part of span(commutant) equals the span of these symmetric projectors. */
    private static boolean s39ProjectorSpan(List<RationalMatrix> commutant,List<RationalMatrix> projectors) {
        if(s39SymmetricDim(commutant)!=s30SpanDim(projectors)) return false;
        for(RationalMatrix p:projectors) if(!p.equals(p.transpose())||!s39InSpan(commutant,p)) return false;
        return true;
    }
    private static boolean s40Commutative(List<RationalMatrix> basis) {
        for(int a=0;a<basis.size();a++) for(int b=a+1;b<basis.size();b++) if(!s36Comm(basis.get(a),basis.get(b))) return false; return true;
    }
    /** T925.D. Self-adjoint complex-linear involutions in the commutant of the native algebra on the LITERAL T911 carrier M=E (x)_R E
     * (slot 1: generated by the weak/opposite derivation halves d,dbar; slot 2: generated by su(3)_n; complex structure I=1 (x) s L_n).
     * Input [eps,s]. Proof route: the commutant of (B1 (x) 1) u (1 (x) B2) u {I} on M is B1' (x) (B2' n L_n') (finite-dimensional
     * tensor-commutant theorem); both factors are computed exactly on the 8-dimensional slots.
     * Row 0: [dim B1', dim B2', dim(B2' n L_n'), its symmetric dim, skew dim B1', skew dim of the intersection,
     *    flag(symmetric part of B2' n L_n' = span{P_singlet,P_colour}), flag(symmetric B1' = span{P_R,P_Lambda,P_V})];
     * 1: [flag(THEOREM: every self-adjoint I-linear commutant element is a combination of the six central block projectors, hence every
     *    such involution is a central sign tuple), number of noncentral such involutions (0 when the flag holds, else -1),
     *    number of involutions 2^6=64 when the flag holds else -1, flag(plane reflection rho=diag(1,1,1,1,-1,1,1,1) is a symmetric involution),
     *    flag([rho,B2]=0), flag([rho,L_n]=0), flag(rho outside span{P_s,P_k}), flag(some symmetric element of B2' lies outside span{P_s,P_k})];
     * 2: [flag(every such element fails to commute with L_n), flag([[T,Gamma],-Gamma]=-4T for T=E_04 (x) 1), eps, s,
     *    symmetric dim of B2', flag(it exceeds 2), flag(rho L_n P_s=-L_n rho P_s: rho is conjugate-linear on the singlet line),
     *    flag(rho L_n P_k=L_n rho P_k: complex-linear on the colour triplet)];
     * 3: [flag(B1' commutative), flag(B2' n L_n' commutative), dim of the I-linear commutant on M (product), its self-adjoint dim,
     *    flag(B2' n L_n' = span{P_s,P_k,L_n P_s,L_n P_k}), flag(skew dim B1'=0), 0, 0].
     * Session 39 required skew dim (B2' n L_n') = 0 for the theorem flag. That is false (L_n P_s, L_n P_k are skew) and irrelevant to the
     * classification of SELF-ADJOINT elements; the flag was therefore reported 0 and its JUnit assertion failed. Corrected here.
     * rho is neither C-linear nor C-antilinear for I (row 2 cols 6,7), so it is not an endomorphism of the I-polarised complex carrier.
     * Scope: this literal finite carrier only (NO_GO_SCOPED for noncentral gradings there); no statement about enlarged carriers. */
    public static RationalMatrix nativeNoncentralGradingCertificate(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps,s]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s"); S36Carrier m=s36Carrier(eps,s);
        List<RationalMatrix> g1=new ArrayList<>(m.d); g1.addAll(m.db);
        List<RationalMatrix> b1=s37Closure(g1,8,128),b2=s37Closure(m.su3,8,128);
        List<RationalMatrix> c1=s26Commutant(b1,8),c2=s26Commutant(b2,8);
        List<RationalMatrix> iLin=s26CommutantWithin(c2,Collections.singletonList(m.ln));
        List<RationalMatrix> slot1=Arrays.asList(m.pr,m.pl,m.pv),slot2=Arrays.asList(m.ps,m.pk);
        boolean match1=s39ProjectorSpan(c1,slot1),match2=s39ProjectorSpan(iLin,slot2);
        int skew1=s31SkewDim(c1),skewI=s31SkewDim(iLin);
        boolean comm1=s40Commutative(c1),commI=s40Commutative(iLin);
        boolean centralOnly=match1&&skew1==0&&match2;
        List<RationalMatrix> fourI=Arrays.asList(m.ps,m.pk,s36Mul(m.ln,m.ps),s36Mul(m.ln,m.pk));
        boolean iSpan=s30SpanDim(fourI)==4&&iLin.size()==4; for(RationalMatrix x:fourI) iSpan&=s39InSpan(iLin,x);
        RationalMatrix rho=s28Diag(1,1,1,1,-1,1,1,1),id8=RationalMatrix.identity(8);
        boolean rhoInv=s36Mul(rho,rho).equals(id8)&&rho.equals(rho.transpose()),rhoB2=true;
        for(RationalMatrix x:b2) rhoB2&=s36Comm(rho,x);
        boolean rhoCentral=s39InSpan(slot2,rho),witness=false;
        for(RationalMatrix x:c2) { RationalMatrix sym=x.add(x.transpose()); if(s30SpanDim(Collections.singletonList(sym))==0) continue;
            if(!s39InSpan(slot2,sym)) witness=true; }
        // Every symmetric element of B2' outside span{P_s,P_k} fails to commute with L_n, because the symmetric part of B2' n L_n' is exactly that span.
        boolean breaksI=witness&&match2;
        RationalMatrix rl=s36Mul(rho,m.ln),lr=s36Mul(m.ln,rho);
        boolean singletAnti=s36Mul(rl,m.ps).equals(s36Mul(lr,m.ps).scale(Rational.of(-1)))&&!s36Mul(rl,m.ps).isZero();
        boolean colourLin=s36Mul(rl,m.pk).equals(s36Mul(lr,m.pk));
        Rational[][] e=s30Z(8,8); e[0][4]=Rational.ONE;
        RationalMatrix T=s36Kron(new RationalMatrix(e),id8),bracket=s36Mul(T,m.G).subtract(s36Mul(m.G,T)),minus=m.G.scale(Rational.of(-1));
        boolean odd=s36Mul(m.G,T).equals(s36Mul(T,m.G).scale(Rational.of(-1)));
        boolean identity=odd&&s36Mul(bracket,minus).subtract(s36Mul(minus,bracket)).equals(T.scale(Rational.of(-4)));
        int symI=s39SymmetricDim(iLin);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(c1.size()),Rational.of(c2.size()),Rational.of(iLin.size()),Rational.of(symI),Rational.of(skew1),Rational.of(skewI),flag(match2),flag(match1)},
            {flag(centralOnly),Rational.of(centralOnly?0:-1),Rational.of(centralOnly?64:-1),flag(rhoInv),flag(rhoB2),flag(s36Comm(rho,m.ln)),flag(!rhoCentral),flag(witness)},
            {flag(breaksI),flag(identity),Rational.of(eps),Rational.of(s),Rational.of(s39SymmetricDim(c2)),flag(s39SymmetricDim(c2)>2),flag(singletAnti),flag(colourLin)},
            {flag(comm1),flag(commI),Rational.of(c1.size()*iLin.size()),Rational.of(s39SymmetricDim(c1)*symI),flag(iSpan),flag(skew1==0),Rational.ZERO,Rational.ZERO}});
    }
    /** T926. SO(3) and proper-octahedral invariants on Sym^2(R^3) = symmetric RANK-TWO tensors (dimension 6; Session 39 wrongly said
     * "symmetric 3-tensors"). Input []. Row 0: [6, so(3)-invariant dim, traceless invariant dim, |O|, O-invariant dim,
     *    flag(only multiples of the metric are so(3)-invariant), flag(no traceless invariant), flag(O-invariants are the scalars)].
     * Row 1: [flag(diag(1,2,3) is moved by O), number of distinct eigenvalues of diag(1,2,3), |Stab_O diag(1,2,3)|, |Stab_Oh|,
     *    number of coordinate axes fixed AS LINES by Stab_O, flag(every axis is reversed by some element of Stab_O),
     *    flag(all elements of O have det 1), flag(every element of O has order at most 4)].
     * An invariant metric tensor cannot select an axis. A supplied tensor with three distinct eigenvalues selects an eigenvalue-ordered
     * triple of UNORIENTED lines; a single projective axis needs an extra eigenvalue convention, an orientation is never selected,
     * and the tensor is supplied data, not a native derivation. Higher ranks: gf3-higher-rank-tensor-certificate. */
    public static RationalMatrix gf3InvariantTensorCertificate(RationalVector in) {
        if(in.dimension()!=0) throw MathFailure.invalid("Supply []");
        Rational[][] lx={{Rational.ZERO,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.of(-1)},{Rational.ZERO,Rational.ONE,Rational.ZERO}};
        Rational[][] ly={{Rational.ZERO,Rational.ZERO,Rational.ONE},{Rational.ZERO,Rational.ZERO,Rational.ZERO},{Rational.of(-1),Rational.ZERO,Rational.ZERO}};
        Rational[][] lz={{Rational.ZERO,Rational.of(-1),Rational.ZERO},{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ZERO}};
        List<Rational[][]> sym=s39SymBasis();
        int inv=s39KernelDim(s39Stacked(sym,lx,ly,lz),6);
        int traceless=s39KernelDim(s39Traceless(s39Stacked(sym,lx,ly,lz)),6);
        List<RationalMatrix> group=s39Octahedral();
        int octInv=s39KernelDim(s39GroupRows(sym,group),6);
        RationalMatrix supplied=s28Diag(1,2,3); boolean moved=false,proper=true,orders=true;
        for(RationalMatrix g:group) { if(!g.multiply(supplied).multiply(g.transpose()).equals(supplied)) moved=true; if(!g.determinant().equals(Rational.ONE)) proper=false; int o=s40Order(g); orders&=o>=1&&o<=4; }
        List<RationalMatrix> full=new ArrayList<>(group); for(RationalMatrix g:group) full.add(g.scale(Rational.of(-1)));
        List<RationalMatrix> stab=s40Stabiliser(group,supplied),stabH=s40Stabiliser(full,supplied);
        int fixedAxes=0; boolean reversed=true;
        for(int a=0;a<3;a++) { boolean fixed=true,rev=false; for(RationalMatrix g:stab) { for(int b=0;b<3;b++) if(b!=a&&g.get(b,a).signum()!=0) fixed=false; if(g.get(a,a).equals(Rational.of(-1))) rev=true; } if(fixed) fixedAxes++; reversed&=rev; }
        return new RationalMatrix(new Rational[][]{
            {Rational.of(6),Rational.of(inv),Rational.of(traceless),Rational.of(group.size()),Rational.of(octInv),flag(inv==1),flag(traceless==0),flag(octInv==1)},
            {flag(moved),Rational.of(3),Rational.of(stab.size()),Rational.of(stabH.size()),Rational.of(fixedAxes),flag(reversed),flag(proper),flag(orders)}});
    }
    private static int s40Order(RationalMatrix g) { RationalMatrix p=g; for(int k=1;k<=12;k++) { if(p.equals(RationalMatrix.identity(g.rows()))) return k; p=p.multiply(g); } return -1; }
    /** Elements g of the group with g X g^T = X. */
    private static List<RationalMatrix> s40Stabiliser(List<RationalMatrix> group,RationalMatrix x) { List<RationalMatrix> out=new ArrayList<>(); for(RationalMatrix g:group) if(g.multiply(x).multiply(g.transpose()).equals(x)) out.add(g); return out; }
    private static List<Rational[][]> s39SymBasis() {
        List<Rational[][]> out=new ArrayList<>();
        for(int i=0;i<3;i++) { Rational[][] e=s30Z(3,3); e[i][i]=Rational.ONE; out.add(e); }
        for(int i=0;i<3;i++) for(int j=i+1;j<3;j++) { Rational[][] e=s30Z(3,3); e[i][j]=Rational.ONE; e[j][i]=Rational.ONE; out.add(e); }
        return out;
    }
    private static Rational[][] s39Ad(Rational[][] a,Rational[][] x) {
        Rational[][] ax=s30MM(a,x),xa=s30MM(x,a),d=s30Z(3,3);
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) d[i][j]=ax[i][j].subtract(xa[i][j]);
        return d;
    }
    // Session 40: the Session 39 helper s39Coords had no call site and ended in throw new IllegalStateException("unused"); removed.
    private static Rational[][] s39Stacked(List<Rational[][]> basis,Rational[][]... gens) {
        Rational[][] rows=new Rational[gens.length*6][6];
        for(int g=0;g<gens.length;g++) for(int k=0;k<6;k++) {
            Rational[][] image=s39Ad(gens[g],basis.get(k));
            for(int t=0;t<6;t++) rows[g*6+t][k]=s39Pair(basis.get(t),image);
        }
        return rows;
    }
    /** Coordinate of image along a basis element: Frobenius pairing, halved for the off-diagonal basis elements E_ij+E_ji. */
    private static Rational s39Pair(Rational[][] basis,Rational[][] image) {
        Rational s=Rational.ZERO; for(int i=0;i<3;i++) for(int j=0;j<3;j++) s=s.add(basis[i][j].multiply(image[i][j]));
        Rational diag=basis[0][0].add(basis[1][1]).add(basis[2][2]);
        return diag.signum()!=0?s:s.divide(Rational.of(2));
    }
    private static Rational[][] s39Traceless(Rational[][] rows) {
        Rational[][] out=new Rational[rows.length+1][6];
        for(int i=0;i<rows.length;i++) out[i]=rows[i];
        out[rows.length]=new Rational[]{Rational.ONE,Rational.ONE,Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO};
        return out;
    }
    private static int s39KernelDim(Rational[][] rows,int cols) {
        return cols-new RationalMatrix(rows).rank();
    }
    /** Proper octahedral group generated by the quarter turns about x and z (exact closure). */
    private static List<RationalMatrix> s39Octahedral() {
        RationalMatrix rx=new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.of(-1)},{Rational.ZERO,Rational.ONE,Rational.ZERO}});
        RationalMatrix rz=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(-1),Rational.ZERO},{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ONE}});
        return s40Closure3(Arrays.asList(rx,rz));
    }
    private static List<RationalMatrix> s40Closure3(List<RationalMatrix> gens) {
        List<RationalMatrix> group=new ArrayList<>(); group.add(RationalMatrix.identity(3));
        boolean changed=true; while(changed) { if(group.size()>48) throw MathFailure.undefined("point-group closure exceeded 48"); changed=false; List<RationalMatrix> snap=new ArrayList<>(group);
            for(RationalMatrix g:snap) for(RationalMatrix h:gens) { RationalMatrix p=g.multiply(h); boolean seen=false;
                for(RationalMatrix q:group) if(q.equals(p)) { seen=true; break; } if(!seen) { group.add(p); changed=true; } } }
        return group;
    }
    private static Rational[][] s39GroupRows(List<Rational[][]> basis,List<RationalMatrix> group) {
        List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:group) for(int k=0;k<basis.size();k++) {
            Rational[][] image=s30MM(s30MM(s39Entries(g),basis.get(k)),s30T(s39Entries(g)));
            Rational[] row=new Rational[6];
            for(int t=0;t<6;t++) row[t]=s39Pair(basis.get(t),image).subtract(t==k?s39Pair(basis.get(t),basis.get(k)):Rational.ZERO);
            rows.add(row);
        }
        return rows.toArray(new Rational[0][]);
    }
    private static Rational[][] s39Entries(RationalMatrix g) { Rational[][] a=s30Z(3,3); for(int i=0;i<3;i++) for(int j=0;j<3;j++) a[i][j]=g.get(i,j); return a; }
    // ---- Session 40 T926 extension: homogeneous polynomials = symmetric tensors of rank k on R^3 ----
    private static List<int[]> s40Monomials(int k) { List<int[]> out=new ArrayList<>(); for(int a=k;a>=0;a--) for(int b=k-a;b>=0;b--) out.add(new int[]{a,b,k-a-b}); return out; }
    private static int s40MonoIndex(List<int[]> mons,int a,int b,int c) { for(int i=0;i<mons.size();i++) { int[] m=mons.get(i); if(m[0]==a&&m[1]==b&&m[2]==c) return i; } throw MathFailure.undefined("monomial"); }
    /** Coefficients of the monomial evaluated at g^T x, i.e. the action p -> p o g^{-1} for orthogonal g. */
    private static Rational[] s40Act(RationalMatrix g,int[] mono,List<int[]> mons,int k) {
        Map<List<Integer>,Rational> poly=new HashMap<>(); poly.put(Arrays.asList(0,0,0),Rational.ONE);
        for(int var=0;var<3;var++) for(int r=0;r<mono[var];r++) { Map<List<Integer>,Rational> next=new HashMap<>();
            for(Map.Entry<List<Integer>,Rational> t:poly.entrySet()) for(int j=0;j<3;j++) { Rational c=g.get(j,var); if(c.signum()==0) continue;
                List<Integer> e2=new ArrayList<>(t.getKey()); e2.set(j,e2.get(j)+1); next.merge(e2,t.getValue().multiply(c),Rational::add); }
            poly=next; }
        Rational[] out=new Rational[mons.size()]; Arrays.fill(out,Rational.ZERO);
        for(Map.Entry<List<Integer>,Rational> t:poly.entrySet()) { int i=s40MonoIndex(mons,t.getKey().get(0),t.getKey().get(1),t.getKey().get(2)); out[i]=out[i].add(t.getValue()); }
        return out;
    }
    /** Invariant dimension of Sym^k(R^3) under the group generated by gens (invariance under generators = under the group). */
    private static int s40GroupInvariants(List<RationalMatrix> gens,int k) {
        List<int[]> mons=s40Monomials(k); int n=mons.size(); List<Rational[]> rows=new ArrayList<>();
        for(RationalMatrix g:gens) { Rational[][] cols=new Rational[n][]; for(int i=0;i<n;i++) cols[i]=s40Act(g,mons.get(i),mons,k);
            for(int r=0;r<n;r++) { Rational[] row=new Rational[n]; for(int i=0;i<n;i++) row[i]=cols[i][r].subtract(i==r?Rational.ONE:Rational.ZERO); rows.add(row); } }
        return n-new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }
    /** Invariant dimension of Sym^k(R^3) under so(3): common kernel of the derivations x_j d/dx_i - x_i d/dx_j. */
    private static int s40LieInvariants(int k) {
        List<int[]> mons=s40Monomials(k); int n=mons.size(); List<Rational[]> rows=new ArrayList<>();
        for(int a=0;a<3;a++) { int i=(a+1)%3,j=(a+2)%3;
            Rational[][] img=new Rational[n][n]; for(Rational[] r:img) Arrays.fill(r,Rational.ZERO);
            for(int c=0;c<n;c++) { int[] m=mons.get(c);
                if(m[i]>0) { int[] e=m.clone(); e[i]--; e[j]++; int t=s40MonoIndex(mons,e[0],e[1],e[2]); img[t][c]=img[t][c].add(Rational.of(m[i])); }
                if(m[j]>0) { int[] e=m.clone(); e[j]--; e[i]++; int t=s40MonoIndex(mons,e[0],e[1],e[2]); img[t][c]=img[t][c].subtract(Rational.of(m[j])); } }
            for(Rational[] r:img) rows.add(r); }
        return n-new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }
    private static RationalMatrix s40M3(int... v) { Rational[][] m=new Rational[3][3]; for(int i=0;i<9;i++) m[i/3][i%3]=Rational.of(v[i]); return new RationalMatrix(m); }
    /** T926 (Session 40). Symmetric tensors of rank k=1..4 on R^3 as homogeneous polynomials. Point groups by exact closure:
     * T (proper tetrahedral, 12), Td (24, contains the improper reflection x<->y), Th=T x {+-1} (24), O (24), Oh=O x {+-1} (48).
     * Input []. Rows k-1 (k=1..4): [k, dim Sym^k, so(3), T, Td, Th, O, Oh invariant dimensions].
     * Row 4: [|T|,|Td|,|Th|,|O|,|Oh|, flag(each group acts irreducibly on R^3: commutant = scalars), flag(no group fixes a nonzero vector),
     *    flag(xyz is T- and Td-invariant, negated by the O quarter turn and by -1)].
     * Row 5: [|Stab_O diag(1,1,2)|, number of coordinate axes it fixes as lines, flag(that axis is reversed inside the stabiliser),
     *    |Stab_O x^4+y^4+z^4| (proper), |Stab_Oh x^4+y^4+z^4|, flag(only r^4 is so(3)-invariant in degree 4), flag(Th and Oh invariants vanish for odd k),
     *    flag(O and Oh invariants agree for even k)].
     * Theorem used: an axis (or projective axis) constructed naturally from a G-invariant tensor is a G-invariant line; all five groups are
     * irreducible on R^3, so no G-invariant tensor of any rank selects an axis. Selection needs symmetry breaking below the cubic groups,
     * which is supplied data unless derived natively. */
    public static RationalMatrix gf3HigherRankTensorCertificate(RationalVector in) {
        if(in.dimension()!=0) throw MathFailure.invalid("Supply []");
        RationalMatrix c3=s40M3(0,0,1,1,0,0,0,1,0),d1=s40M3(1,0,0,0,-1,0,0,0,-1),rz=s40M3(0,-1,0,1,0,0,0,0,1),sxy=s40M3(0,1,0,1,0,0,0,0,1),minus=s40M3(-1,0,0,0,-1,0,0,0,-1);
        List<List<RationalMatrix>> gens=Arrays.asList(Arrays.asList(c3,d1),Arrays.asList(c3,d1,sxy),Arrays.asList(c3,d1,minus),Arrays.asList(c3,rz),Arrays.asList(c3,rz,minus));
        Rational[][] out=s30Z(6,8); boolean oddVanish=true,evenAgree=true;
        for(int k=1;k<=4;k++) { out[k-1][0]=Rational.of(k); out[k-1][1]=Rational.of((k+1)*(k+2)/2); out[k-1][2]=Rational.of(s40LieInvariants(k));
            int[] dims=new int[5]; for(int g=0;g<5;g++) { dims[g]=s40GroupInvariants(gens.get(g),k); out[k-1][3+g]=Rational.of(dims[g]); }
            if(k%2==1) oddVanish&=dims[2]==0&&dims[4]==0; else evenAgree&=dims[3]==dims[4]; }
        boolean irreducible=true,noFixed=true; int[] orders=new int[5];
        for(int g=0;g<5;g++) { List<RationalMatrix> grp=s40Closure3(gens.get(g)); orders[g]=grp.size(); irreducible&=s26Commutant(gens.get(g),3).size()==1;
            List<Rational[]> rows=new ArrayList<>(); for(RationalMatrix x:gens.get(g)) for(int i=0;i<3;i++) { Rational[] r=new Rational[3]; for(int j=0;j<3;j++) r[j]=x.get(i,j).subtract(i==j?Rational.ONE:Rational.ZERO); rows.add(r); }
            noFixed&=new RationalMatrix(rows.toArray(new Rational[0][])).rank()==3; }
        List<int[]> m3=s40Monomials(3); int ixyz=s40MonoIndex(m3,1,1,1); Rational[] xyz=new Rational[m3.size()]; Arrays.fill(xyz,Rational.ZERO); xyz[ixyz]=Rational.ONE;
        Rational[] neg=new Rational[m3.size()]; Arrays.fill(neg,Rational.ZERO); neg[ixyz]=Rational.of(-1);
        boolean xyzOk=true; for(RationalMatrix g:Arrays.asList(c3,d1,sxy)) xyzOk&=Arrays.equals(s40Act(g,new int[]{1,1,1},m3,3),xyz);
        xyzOk&=Arrays.equals(s40Act(rz,new int[]{1,1,1},m3,3),neg)&&Arrays.equals(s40Act(minus,new int[]{1,1,1},m3,3),neg);
        List<RationalMatrix> oct=s40Closure3(Arrays.asList(c3,rz)),octH=s40Closure3(Arrays.asList(c3,rz,minus));
        RationalMatrix uni=s28Diag(1,1,2); List<RationalMatrix> st=s40Stabiliser(oct,uni); int axes=0; boolean zrev=false;
        for(int a=0;a<3;a++) { boolean fixed=true; for(RationalMatrix g:st) for(int b=0;b<3;b++) if(b!=a&&g.get(b,a).signum()!=0) fixed=false; if(fixed) axes++; }
        for(RationalMatrix g:st) if(g.get(2,2).equals(Rational.of(-1))) zrev=true;
        List<int[]> m4=s40Monomials(4); Rational[] quartic=new Rational[m4.size()]; Arrays.fill(quartic,Rational.ZERO);
        quartic[s40MonoIndex(m4,4,0,0)]=Rational.ONE; quartic[s40MonoIndex(m4,0,4,0)]=Rational.ONE; quartic[s40MonoIndex(m4,0,0,4)]=Rational.ONE;
        int sq=0,sqH=0; for(RationalMatrix g:octH) { Rational[] img=new Rational[m4.size()]; Arrays.fill(img,Rational.ZERO);
            for(int[] mono:new int[][]{{4,0,0},{0,4,0},{0,0,4}}) { Rational[] a=s40Act(g,mono,m4,4); for(int i=0;i<img.length;i++) img[i]=img[i].add(a[i]); }
            if(Arrays.equals(img,quartic)) { sqH++; if(g.determinant().equals(Rational.ONE)) sq++; } }
        out[4]=new Rational[]{Rational.of(orders[0]),Rational.of(orders[1]),Rational.of(orders[2]),Rational.of(orders[3]),Rational.of(orders[4]),flag(irreducible),flag(noFixed),flag(xyzOk)};
        out[5]=new Rational[]{Rational.of(st.size()),Rational.of(axes),flag(zrev),Rational.of(sq),Rational.of(sqH),flag(s40LieInvariants(4)==1),flag(oddVanish),flag(evenAgree)};
        return new RationalMatrix(out);
    }
    /** T927/T933 (audited Session 40). Bounded formal Abelian descent algebra, cubic trace tensors and Casimir minimisers on the T911 carrier.
     * Input [eps,s]. This is a formal Abelian polynomial identity on a 32-slot truncated graded-commutative algebra; it is NOT the local
     * BRST cohomology H^{1,4}(s|d), not a non-Abelian computation, not a determinant line and not a global anomaly.
     * Row 0: [flag(weak REAL-trace tensor tr_R({X_a,X_b}X_c) vanishes), flag(colour REAL-trace tensor vanishes), flag(descent (d+s)(AF^2)=F^3-dc F^2 and
     *    s(AF^2)+d(cF^2)=0), flag(d^2=s^2=0 on generators), colour-Casimir minimiser count, weak-Casimir minimiser count, eps, s].
     *    Session 39 reported column 1 as "colour d-tensor nonzero" (always 0): every generator is real skew, so tr(sym*skew)=0 identically.
     *    Session 40 redefines the column to the true statement "vanishes" (value 1). The complex cubic trace is row 4.
     * Row 1: six colour Casimir block values (blocks P_R(x)P_s,P_L(x)P_s,P_V(x)P_s,P_R(x)P_k,P_L(x)P_k,P_V(x)P_k), 0, 0.
     * Row 2: six weak Casimir block values, colour minimiser bitmask, weak minimiser bitmask (bit k = block k attains the minimum).
     * Row 3 (algebra audit over ALL 32 monomials c^a A^b F^f dc^e, a,b<=1, f<=3, e<=1; c:(gh1,form0), A:(0,1), F:(0,2), dc:(1,1)):
     *    [flag(associative), flag(graded commutative by total degree), flag(graded Leibniz for d), flag(graded Leibniz for s),
     *    flag(d^2=s^2=sd+ds=0 on every monomial), flag(d raises form degree by 1 and s ghost number by 1), flag(s(cF^2)=0 and d(F^3)=0), 32].
     * Row 4 (complex cubic trace with I=s L_n, Hermitian T_a=I X_a and tr_C(M)=(tr_R M - i tr_R(IM))/2 for I-linear M):
     *    d_abc=tr_C(T_a{T_b,T_c}) = -tr_R(I X_a {X_b,X_c})/2 (the real part vanishes). Columns: [kappa = d_abc d_def B^ad B^be B^cf on the colour slot
     *    with B_ab=-tr_R(X_aX_b), flag(d nonzero), flag(on M=E(x)E the value is 8 times the slot value, tested on sample triples),
     *    flag(the Gamma-weighted M trace vanishes: tr(alpha)=0), flag(d is odd in s: I -> -I reverses it), flag(weak complex cubic trace on M vanishes),
     *    bitmask of minimisers of colour+weak Casimir sum, s]. */
    public static RationalMatrix abelianDescentCasimirCertificate(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps,s]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s"); S36Carrier m=s36Carrier(eps,s);
        boolean weakZero=s39DTensorZero(m.d),colourZero=s39DTensorZero(m.su3);
        boolean descent=s39AbelianDescent();
        Rational[] colour=new Rational[6],weak=new Rational[6],sum=new Rational[6];
        for(int k=0;k<6;k++) { colour[k]=s36BlockValue(m,m.Cs,k); weak[k]=s36BlockValue(m,m.Cw,k); sum[k]=colour[k].add(weak[k]); }
        boolean[] audit=s40AbelianAudit();
        Rational[][][] dc=s40ComplexCubic(m.su3,m.ln); Rational kappa=s40Kappa(m.su3,dc); boolean nonzero=kappa.signum()!=0;
        Rational[][][] dcNeg=s40ComplexCubic(m.su3,m.ln.scale(Rational.of(-1))); boolean odd=true;
        for(int a=0;a<dc.length;a++) for(int b=0;b<dc.length;b++) for(int c=0;c<dc.length;c++) odd&=dcNeg[a][b][c].equals(dc[a][b][c].negate());
        RationalMatrix id8=RationalMatrix.identity(8); boolean eight=true,graded=true;
        int[][] samples={{0,0,0},{0,1,2},{2,3,4},{7,7,7}};
        for(int[] t:samples) { if(t[2]>=m.S.size()) continue; RationalMatrix xa=m.S.get(t[0]),xb=m.S.get(t[1]),xc=m.S.get(t[2]);
            RationalMatrix anti=s36Mul(xb,xc).add(s36Mul(xc,xb)),prod=s36Mul(m.I,s36Mul(xa,anti));
            Rational full=s36Tr(prod).divide(Rational.of(-2)); eight&=full.equals(dc[t[0]][t[1]][t[2]].multiply(Rational.of(8)));
            graded&=s36Tr(s36Mul(m.G,prod)).signum()==0; }
        boolean weakComplexZero=true; int[][] wsamples={{0,0,0},{0,1,2},{1,1,2}};
        for(int[] t:wsamples) { RationalMatrix xa=m.D.get(t[0]),xb=m.D.get(t[1]),xc=m.D.get(t[2]);
            RationalMatrix anti=s36Mul(xb,xc).add(s36Mul(xc,xb)),prod=s36Mul(m.I,s36Mul(xa,anti)); weakComplexZero&=s36Tr(prod).signum()==0&&s36Tr(s36Mul(xa,anti)).signum()==0; }
        return new RationalMatrix(new Rational[][]{
            {flag(weakZero),flag(colourZero),flag(descent),flag(s39DifferentialsSquare()),Rational.of(s39Minimizers(colour)),Rational.of(s39Minimizers(weak)),Rational.of(eps),Rational.of(s)},
            {colour[0],colour[1],colour[2],colour[3],colour[4],colour[5],Rational.ZERO,Rational.ZERO},
            {weak[0],weak[1],weak[2],weak[3],weak[4],weak[5],Rational.of(s40MinMask(colour)),Rational.of(s40MinMask(weak))},
            {flag(audit[0]),flag(audit[1]),flag(audit[2]),flag(audit[3]),flag(audit[4]),flag(audit[5]),flag(audit[6]),Rational.of(S39)},
            {kappa,flag(nonzero),flag(eight),flag(graded),flag(odd),flag(weakComplexZero),Rational.of(s40MinMask(sum)),Rational.of(s)}});
    }
    private static int s40MinMask(Rational[] values) { Rational min=values[0]; for(Rational v:values) if(v.compareTo(min)<0) min=v; int mask=0; for(int k=0;k<values.length;k++) if(values[k].equals(min)) mask|=1<<k; return mask; }
    /** d_abc = -tr_R(I X_a {X_b,X_c})/2 on one real slot carrying the complex structure I. */
    private static Rational[][][] s40ComplexCubic(List<RationalMatrix> gens,RationalMatrix i) {
        int k=gens.size(); Rational[][][] d=new Rational[k][k][k];
        for(int b=0;b<k;b++) for(int c=b;c<k;c++) { RationalMatrix anti=s36Mul(gens.get(b),gens.get(c)).add(s36Mul(gens.get(c),gens.get(b)));
            for(int a=0;a<k;a++) { Rational v=s36Tr(s36Mul(i,s36Mul(gens.get(a),anti))).divide(Rational.of(-2)); d[a][b][c]=v; d[a][c][b]=v; } }
        return d;
    }
    /** Basis-independent contraction kappa = d_abc d_def B^ad B^be B^cf with B_ab=-tr_R(X_a X_b). */
    private static Rational s40Kappa(List<RationalMatrix> gens,Rational[][][] d) {
        int k=gens.size(); Rational[][] bf=s30Z(k,k); for(int a=0;a<k;a++) for(int b=0;b<k;b++) bf[a][b]=s36Tr(s36Mul(gens.get(a),gens.get(b))).negate();
        RationalMatrix bi=new RationalMatrix(bf).inverse(); Rational[][][] t1=new Rational[k][k][k],t2=new Rational[k][k][k],t3=new Rational[k][k][k];
        for(int x=0;x<k;x++) for(int b=0;b<k;b++) for(int c=0;c<k;c++) { Rational v=Rational.ZERO; for(int a=0;a<k;a++) v=v.add(bi.get(x,a).multiply(d[a][b][c])); t1[x][b][c]=v; }
        for(int x=0;x<k;x++) for(int y=0;y<k;y++) for(int c=0;c<k;c++) { Rational v=Rational.ZERO; for(int b=0;b<k;b++) v=v.add(bi.get(y,b).multiply(t1[x][b][c])); t2[x][y][c]=v; }
        for(int x=0;x<k;x++) for(int y=0;y<k;y++) for(int z=0;z<k;z++) { Rational v=Rational.ZERO; for(int c=0;c<k;c++) v=v.add(bi.get(z,c).multiply(t2[x][y][c])); t3[x][y][z]=v; }
        Rational kappa=Rational.ZERO; for(int a=0;a<k;a++) for(int b=0;b<k;b++) for(int c=0;c<k;c++) kappa=kappa.add(d[a][b][c].multiply(t3[a][b][c]));
        return kappa;
    }
    private static boolean s39DTensorZero(List<RationalMatrix> gens) {
        for(int a=0;a<gens.size();a++) for(int b=a;b<gens.size();b++) for(int c=b;c<gens.size();c++) {
            RationalMatrix antic=s36Mul(gens.get(a),gens.get(b)).add(s36Mul(gens.get(b),gens.get(a)));
            if(s36Tr(s36Mul(antic,gens.get(c))).signum()!=0) return false;
        }
        return true;
    }
    private static int s39Minimizers(Rational[] values) {
        Rational min=values[0]; for(Rational v:values) if(v.compareTo(min)<0) min=v; int c=0; for(Rational v:values) if(v.equals(min)) c++; return c;
    }
    private static final int S39=32;
    private static Rational[] s39Z() { Rational[] a=new Rational[S39]; Arrays.fill(a,Rational.ZERO); return a; }
    /** Slot of c^(mask&1) A^(mask>>1) F^f dc^e, normally ordered c A F dc. */
    private static int s39Key(int mask,int f,int dc) { return mask+4*f+16*dc; }
    private static int s39Degree(int key) { int mask=key&3,f=(key/4)&3,dc=key/16; return ((mask&1)!=0?1:0)+((mask&2)!=0?1:0)+2*f+2*dc; }
    private static int s40Ghost(int key) { return (key&1)+key/16; }
    private static int s40Form(int key) { return ((key&2)!=0?1:0)+2*((key/4)&3)+key/16; }
    private static Rational[] s39Atom(int mask,int f,int dc) { Rational[] a=s39Z(); a[s39Key(mask,f,dc)]=Rational.ONE; return a; }
    /** Product in the quotient by the ideal (F^4, dc^2); c^2=A^2=0 by oddness; moving c (right factor) past A (left factor) gives -1. */
    private static Rational[] s39MulPoly(Rational[] a,Rational[] b) {
        Rational[] o=s39Z();
        for(int i=0;i<S39;i++) if(a[i].signum()!=0) for(int j=0;j<S39;j++) if(b[j].signum()!=0) {
            int m1=i&3,f1=(i/4)&3,d1=i/16,m2=j&3,f2=(j/4)&3,d2=j/16;
            if((m1&m2)!=0||f1+f2>3||d1+d2>1) continue;
            int sign=((m1&2)!=0&&(m2&1)!=0)?-1:1;
            int key=s39Key(m1|m2,f1+f2,d1+d2);
            o[key]=o[key].add(a[i].multiply(b[j]).multiply(Rational.of(sign)));
        }
        return o;
    }
    private static Rational[] s39AddPoly(Rational[] a,Rational[] b) { Rational[] o=s39Z(); for(int i=0;i<S39;i++) o[i]=a[i].add(b[i]); return o; }
    private static Rational[] s39ScalePoly(Rational[] a,Rational s) { Rational[] o=s39Z(); for(int i=0;i<S39;i++) o[i]=a[i].multiply(s); return o; }
    private static boolean s39ZeroPoly(Rational[] a) { for(Rational x:a) if(x.signum()!=0) return false; return true; }
    private static boolean s39SamePoly(Rational[] a,Rational[] b) { for(int i=0;i<S39;i++) if(!a[i].equals(b[i])) return false; return true; }
    /** Antiderivation on normally ordered monomials c^a A^b F^f dc^d: d c=dc, d A=F, d F=d dc=0 (brst=false); s c=0, s A=-dc, s F=s dc=0 (brst=true). */
    private static Rational[] s39Derive(Rational[] poly,boolean brst) {
        Rational[] out=s39Z();
        for(int key=0;key<S39;key++) if(poly[key].signum()!=0) out=s39AddPoly(out,s39ScalePoly(s39DeriveMonomial(key,brst),poly[key]));
        return out;
    }
    private static Rational[] s39DeriveMonomial(int key,boolean brst) {
        int mask=key&3,f=(key/4)&3,dc=key/16;
        Rational[] value=s39Atom(0,0,0); value[0]=Rational.ONE; Rational[] deriv=s39Z(); int deg=0;
        if((mask&1)!=0) { Rational[] gen=s39Atom(1,0,0), dgen=brst?s39Z():s39Atom(0,0,1); deriv=s39Absorb(value,deriv,gen,dgen,deg); value=s39MulPoly(value,gen); deg++; }
        if((mask&2)!=0) { Rational[] gen=s39Atom(2,0,0), dgen=brst?s39ScalePoly(s39Atom(0,0,1),Rational.of(-1)):s39Atom(0,1,0); deriv=s39Absorb(value,deriv,gen,dgen,deg); value=s39MulPoly(value,gen); deg++; }
        for(int i=0;i<f;i++) { Rational[] gen=s39Atom(0,1,0); deriv=s39Absorb(value,deriv,gen,s39Z(),deg); value=s39MulPoly(value,gen); deg+=2; }
        if(dc!=0) { Rational[] gen=s39Atom(0,0,1); deriv=s39Absorb(value,deriv,gen,s39Z(),deg); value=s39MulPoly(value,gen); }
        return deriv;
    }
    private static Rational[] s39Absorb(Rational[] value,Rational[] deriv,Rational[] gen,Rational[] dgen,int deg) {
        Rational[] left=s39MulPoly(deriv,gen);
        Rational[] right=s39MulPoly(value,dgen);
        if((deg&1)!=0) right=s39ScalePoly(right,Rational.of(-1));
        return s39AddPoly(left,right);
    }
    /** (d+s)(A F^2) = F^3 - dc F^2, s(A F^2) + d(c F^2) = 0, s(c F^2)=0 and d(F^3)=0. */
    private static boolean s39AbelianDescent() {
        Rational[] A=s39Atom(2,0,0),F=s39Atom(0,1,0),c=s39Atom(1,0,0);
        Rational[] AFF=s39MulPoly(A,s39MulPoly(F,F)),cFF=s39MulPoly(c,s39MulPoly(F,F)),F3=s39MulPoly(F,s39MulPoly(F,F));
        Rational[] ds=s39AddPoly(s39Derive(AFF,false),s39Derive(AFF,true));
        Rational[] expected=s39AddPoly(F3,s39MulPoly(s39ScalePoly(s39Atom(0,0,1),Rational.of(-1)),s39MulPoly(F,F)));
        Rational[] cocycle=s39AddPoly(s39Derive(AFF,true),s39Derive(cFF,false));
        return s39SamePoly(ds,expected)&&s39ZeroPoly(cocycle)&&s39ZeroPoly(s39Derive(cFF,true))&&s39ZeroPoly(s39Derive(F3,false))&&!s39ZeroPoly(F3);
    }
    private static boolean s39DifferentialsSquare() {
        Rational[][] gens={s39Atom(1,0,0),s39Atom(2,0,0),s39Atom(0,1,0),s39Atom(0,0,1)};
        for(Rational[] g:gens) if(!s39ZeroPoly(s39Derive(s39Derive(g,false),false))||!s39ZeroPoly(s39Derive(s39Derive(g,true),true))) return false;
        return true;
    }
    /** Exhaustive audit of the bounded algebra on all 32 monomials (see abelianDescentCasimirCertificate row 3). */
    private static boolean[] s40AbelianAudit() {
        Rational[][] mono=new Rational[S39][]; for(int k=0;k<S39;k++) { mono[k]=s39Z(); mono[k][k]=Rational.ONE; }
        boolean assoc=true,comm=true,leibD=true,leibS=true,square=true,bideg=true;
        for(int i=0;i<S39;i++) for(int j=0;j<S39;j++) { Rational[] xy=s39MulPoly(mono[i],mono[j]),yx=s39MulPoly(mono[j],mono[i]);
            int sg=(s39Degree(i)*s39Degree(j))%2==0?1:-1; comm&=s39SamePoly(xy,s39ScalePoly(yx,Rational.of(sg)));
            for(int b=0;b<2;b++) { boolean brst=b==1; Rational[] lhs=s39Derive(xy,brst);
                Rational[] rhs=s39AddPoly(s39MulPoly(s39Derive(mono[i],brst),mono[j]),s39ScalePoly(s39MulPoly(mono[i],s39Derive(mono[j],brst)),Rational.of(s39Degree(i)%2==0?1:-1)));
                if(brst) leibS&=s39SamePoly(lhs,rhs); else leibD&=s39SamePoly(lhs,rhs); }
            for(int k=0;k<S39;k++) assoc&=s39SamePoly(s39MulPoly(xy,mono[k]),s39MulPoly(mono[i],s39MulPoly(mono[j],mono[k]))); }
        for(int k=0;k<S39;k++) { Rational[] dk=s39Derive(mono[k],false),sk=s39Derive(mono[k],true);
            square&=s39ZeroPoly(s39Derive(dk,false))&&s39ZeroPoly(s39Derive(sk,true))&&s39ZeroPoly(s39AddPoly(s39Derive(dk,true),s39Derive(sk,false)));
            for(int t=0;t<S39;t++) { if(dk[t].signum()!=0) bideg&=s40Form(t)==s40Form(k)+1&&s40Ghost(t)==s40Ghost(k); if(sk[t].signum()!=0) bideg&=s40Ghost(t)==s40Ghost(k)+1&&s40Form(t)==s40Form(k); } }
        return new boolean[]{assoc,comm,leibD,leibS,square,bideg,s39AbelianDescent()};
    }
    /** T930/T931. Rational SO(2) quarter turn J: J^2=-I, J^4=I (an SO statement). Session 39 described a "spin lift S with S^2=J"; that is
     * a matrix square root, not a Spin lift (a lift satisfies p(S)=J for the covering p:Spin->SO). The actual covering computation is
     * spin-covering-plaquette-certificate. Columns 3-7: CP2 numbers I_eps=-(chi+eps sigma)/2 with chi=3, sigma=1 (I_+=-2, I_-=-1);
     * orientation reversal exchanges the two sectors. Input []. Output unchanged from Session 39 for compatibility. */
    public static RationalMatrix spinLiftPlaquetteCertificate(RationalVector in) {
        if(in.dimension()!=0) throw MathFailure.invalid("Supply []");
        RationalMatrix j=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(-1)},{Rational.ONE,Rational.ZERO}});
        RationalMatrix j2=j.multiply(j),j4=j2.multiply(j2),id=RationalMatrix.identity(2);
        boolean soTrivial=j4.equals(id),spinNontrivial=j2.equals(id.scale(Rational.of(-1)));
        Rational plus=Rational.of(-3-1,2),minus=Rational.of(-3-(-1),2);
        return new RationalMatrix(new Rational[][]{{flag(soTrivial),flag(spinNontrivial),flag(soTrivial&&spinNontrivial),plus,minus,flag(!plus.equals(minus)),Rational.of(3),Rational.of(1)}});
    }
    // ---- Session 40 T930: quaternion model of Spin(3) -> SO(3), with rational (unnormalised) representatives ----
    private static Rational[] s40Q(int w,int x,int y,int z) { return new Rational[]{Rational.of(w),Rational.of(x),Rational.of(y),Rational.of(z)}; }
    private static Rational[] s40QMul(Rational[] a,Rational[] b) {
        return new Rational[]{a[0].multiply(b[0]).subtract(a[1].multiply(b[1])).subtract(a[2].multiply(b[2])).subtract(a[3].multiply(b[3])),
            a[0].multiply(b[1]).add(a[1].multiply(b[0])).add(a[2].multiply(b[3])).subtract(a[3].multiply(b[2])),
            a[0].multiply(b[2]).subtract(a[1].multiply(b[3])).add(a[2].multiply(b[0])).add(a[3].multiply(b[1])),
            a[0].multiply(b[3]).add(a[1].multiply(b[2])).subtract(a[2].multiply(b[1])).add(a[3].multiply(b[0]))};
    }
    private static Rational s40QNorm(Rational[] a) { Rational n=Rational.ZERO; for(Rational x:a) n=n.add(x.multiply(x)); return n; }
    private static Rational[] s40QNeg(Rational[] a) { return new Rational[]{a[0].negate(),a[1].negate(),a[2].negate(),a[3].negate()}; }
    /** Covering map p(q): v -> q v q^-1 on imaginary quaternions, as a rational 3x3 matrix (well defined on nonzero rational q up to positive scale). */
    private static RationalMatrix s40Cover(Rational[] q) {
        Rational n=s40QNorm(q); Rational[] conj={q[0],q[1].negate(),q[2].negate(),q[3].negate()}; Rational[][] m=new Rational[3][3];
        for(int c=0;c<3;c++) { Rational[] e=new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}; e[c+1]=Rational.ONE;
            Rational[] img=s40QMul(s40QMul(q,e),conj); for(int r=0;r<3;r++) m[r][c]=img[r+1].divide(n); }
        return new RationalMatrix(m);
    }
    /** For lifted edge transports q_1..q_n: [n, flag(SO holonomy p(q_n...q_1)=1), flag(product real), sign of the normalised product,
     *  flag(product^2 = prod N(q_i)), flag(each p(q_i) has det 1 and is orthogonal), 0, 0]. */
    private static Rational[] s40PlaquetteRow(List<Rational[]> edges) {
        Rational[] prod=s40Q(1,0,0,0); Rational norms=Rational.ONE; RationalMatrix hol=RationalMatrix.identity(3); boolean so=true;
        for(Rational[] q:edges) { prod=s40QMul(q,prod); norms=norms.multiply(s40QNorm(q)); RationalMatrix r=s40Cover(q); hol=r.multiply(hol);
            so&=r.determinant().equals(Rational.ONE)&&r.multiply(r.transpose()).equals(RationalMatrix.identity(3)); }
        boolean real=prod[1].signum()==0&&prod[2].signum()==0&&prod[3].signum()==0;
        return new Rational[]{Rational.of(edges.size()),flag(hol.equals(RationalMatrix.identity(3))),flag(real),Rational.of(real?prod[0].signum():0),flag(real&&prod[0].multiply(prod[0]).equals(norms)),flag(so),Rational.ZERO,Rational.ZERO};
    }
    /** T930 (Session 40). Spin(3) = unit quaternions, p(q)v=qvq^-1. A lift of g in SO(3) is any q with p(q)=g; there are exactly two (+-q).
     * Plaquette with four edge transports R_z(pi/2): SO holonomy 1. Rows: 0 lifts 1+k on all edges (normalised product -1);
     * 1 one edge lift flipped to -(1+k) (product +1); 2 half turns about x,y,z lifted by i,j,k (SO holonomy 1, product ijk=-1);
     * 3 [flag(p(1+k)=R_z(pi/2)), flag((1+k)^2=2k, i.e. the lift of R_z(pi) is the square of the lift, not a square root of an SO matrix),
     *    flag(kernel: p(-q)=p(q) and p(-1)=1), flag(orientation reversal exchanges the CP2 sectors I_+(-or)=I_-(or)), I_+, I_-, 0, 0].
     * The central sign of a plaquette depends on the edge-lift choices (a spin structure); without native edge transports this is a supplied
     * comparison model. Input []. */
    public static RationalMatrix spinCoveringPlaquetteCertificate(RationalVector in) {
        if(in.dimension()!=0) throw MathFailure.invalid("Supply []");
        Rational[] q=s40Q(1,0,0,1); List<Rational[]> quarter=Arrays.asList(q,q,q,q),flipped=Arrays.asList(q,q,q,s40QNeg(q)),halves=Arrays.asList(s40Q(0,1,0,0),s40Q(0,0,1,0),s40Q(0,0,0,1));
        RationalMatrix rz=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.of(-1),Rational.ZERO},{Rational.ONE,Rational.ZERO,Rational.ZERO},{Rational.ZERO,Rational.ZERO,Rational.ONE}});
        boolean cover=s40Cover(q).equals(rz),square=Arrays.equals(s40QMul(q,q),s40Q(0,0,0,2))&&s40Cover(s40Q(0,0,0,1)).equals(rz.multiply(rz));
        boolean kernel=s40Cover(s40QNeg(q)).equals(s40Cover(q))&&s40Cover(s40Q(-1,0,0,0)).equals(RationalMatrix.identity(3));
        Rational plus=Rational.of(-(3+1),2),minus=Rational.of(-(3-1),2),plusRev=Rational.of(-(3-1),2),minusRev=Rational.of(-(3+1),2);
        boolean exchange=plusRev.equals(minus)&&minusRev.equals(plus)&&!plus.equals(minus);
        return new RationalMatrix(new Rational[][]{s40PlaquetteRow(quarter),s40PlaquetteRow(flipped),s40PlaquetteRow(halves),
            {flag(cover),flag(square),flag(kernel),flag(exchange),plus,minus,Rational.ZERO,Rational.ZERO}});
    }
    /** T928. Squares of Theta composed with nucleus left multiplications, from the actual product table.
     * Input [s]. Row q=0..3: [q, L^2=+1, L^2=-1, Theta commutes with L, (Theta L)^2=+1, (Theta L)^2=-1,
     *    Theta L anticommutes with complex i, Theta L commutes with the fold projector P_s]. Necessary conditions only; the KO-6 audit
     * (antiunitarity, grading, order zero) is dixon-jq-ko6-audit-certificate, where order zero fails. */
    public static RationalMatrix dixonNativeKo6CandidateCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [s]");
        int sign=s36Sign(in.get(0),"s"); int[][] table=s27ProductTable(); int n=128; int[] th=new int[n];
        for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<2;p++) { int k=s27Real(b,q,o,p); th[k]=(o>=4?-1:1)*(p==1?-1:1); }
        RationalMatrix theta=s28Diag(th),id=RationalMatrix.identity(n),li=s34M(s31Left(table,1)),minus=id.scale(Rational.of(-1));
        RationalMatrix fold=id.add(s34M(s31Left(table,s27Real(0,0,4,1))).scale(Rational.of(sign))).scale(Rational.of(1,2));
        Rational[][] out=s30Z(4,8);
        for(int q=0;q<4;q++) {
            RationalMatrix left=s34M(s31Left(table,s27Real(0,q,0,0))),square=s36Mul(left,left),mixed=s36Mul(theta,left),mixedSquare=s36Mul(mixed,mixed);
            out[q]=new Rational[]{Rational.of(q),flag(square.equals(id)),flag(square.equals(minus)),flag(s36Comm(theta,left)),flag(mixedSquare.equals(id)),flag(mixedSquare.equals(minus)),
                    flag(s36Mul(mixed,li).equals(s36Mul(li,mixed).scale(Rational.of(-1)))),flag(s36Comm(mixed,fold))};
        }
        return new RationalMatrix(out);
    }
    // ---- Session 40 T928: signed permutations sp[k]=+-(j+1) meaning e_k -> +-e_j ----
    private static int[] s40SpLeft(int[][] t,int a) { int[] p=new int[t.length]; for(int k=0;k<t.length;k++) p[k]=t[a][k]; return p; }
    private static int[] s40SpRight(int[][] t,int a) { int[] p=new int[t.length]; for(int k=0;k<t.length;k++) p[k]=t[k][a]; return p; }
    private static int[] s40SpDiag(int[] signs) { int[] p=new int[signs.length]; for(int k=0;k<signs.length;k++) p[k]=signs[k]*(k+1); return p; }
    /** (a o b)(e_k) = a(b(e_k)). */
    private static int[] s40SpComp(int[] a,int[] b) { int[] p=new int[a.length]; for(int k=0;k<a.length;k++) { int u=b[k]; p[k]=Integer.signum(u)*a[Math.abs(u)-1]; } return p; }
    private static int[] s40SpInv(int[] a) { int[] p=new int[a.length]; for(int k=0;k<a.length;k++) { int u=a[k]; p[Math.abs(u)-1]=Integer.signum(u)*(k+1); } return p; }
    private static int[] s40SpNeg(int[] a) { int[] p=new int[a.length]; for(int k=0;k<a.length;k++) p[k]=-a[k]; return p; }
    private static boolean s40SpIsPerm(int[] a) { boolean[] seen=new boolean[a.length]; for(int u:a) { if(u==0||Math.abs(u)>a.length||seen[Math.abs(u)-1]) return false; seen[Math.abs(u)-1]=true; } return true; }
    /** Sum of signed permutations applied to e_k, as an integer vector. */
    private static int[] s40SpApplySum(List<int[]> ops,int k,int n) { int[] v=new int[n]; for(int[] a:ops) { int u=a[k]; v[Math.abs(u)-1]+=Integer.signum(u); } return v; }
    /** (sum ops1) o J  versus  J' o (sum ops2), compared on every basis vector. */
    private static boolean s40SpIntertwines(List<int[]> lp,int[] j,int[] j2) {
        int n=j.length; for(int k=0;k<n;k++) { int u=j[k]; int[] left=s40SpApplySum(lp,Math.abs(u)-1,n); if(u<0) for(int i=0;i<n;i++) left[i]=-left[i];
            int[] mid=s40SpApplySum(lp,k,n),right=new int[n]; for(int i=0;i<n;i++) if(mid[i]!=0) { int w=j2[i]; right[Math.abs(w)-1]+=Integer.signum(w)*mid[i]; }
            if(!Arrays.equals(left,right)) return false; }
        return true;
    }
    /** T928 (Session 40). KO-6 audit of J_q = Theta L_q (q = nucleus quaternion unit i,j,k) on the left regular module of the actual Dixon
     * crossed product (128 real dimensions, product table from RationalDixonZ2). Input [s].
     * Rows 0-2 (q=1,2,3): [q, flag(J^2=-1), flag(J L_i = -L_i J: antilinear for the complex unit), flag(J, L_i signed permutations: orthogonal for
     *    the coefficient metric, hence J antiunitary for h(x,y)=g(x,y)+i g(x,L_i y)), flag(J L_b J^-1 = L_(q Theta(b) q^-1) for all 128 basis b:
     *    the would-be opposite action is again a LEFT multiplication), number of basis pairs (a,b) with [L_a, J L_b J^-1] != 0 (order zero failures),
     *    flag([J,P_s]=0), flag(J anticommutes with every Gamma_r=L_i R_r, r=1,2,3)].
     * Row 3: [flag(Theta antilinear), flag(Theta multiplicative on all 128^2 basis products), flag(Theta^2=1), flag(alpha Theta=Theta alpha),
     *    flag(P_s idempotent: L_e^2=1), tr P_s, flag(Theta commutes with L_q for all nucleus units), flag(alpha P_s alpha = P_-s)].
     * Row 4 (gradings Gamma_r=L_i R_r): [flag(Gamma_r^2=1 all r), flag(Gamma_r symmetric), flag(Gamma_r commutes with all 128 L_b),
     *    flag(tr Gamma_r=0), flag(Gamma_r commutes with P_s), number of (q,r) pairs with J_q Gamma_r=-Gamma_r J_q, 0, 0].
     * Row 5: [flag(all six ordered pairs J_q, J_q' are intertwined by L_(1+-r) for some unit r), flag(J_q normalises the left action),
     *    flag(order zero fails already on nucleus units), s, 0, 0, 0, 0].
     * Verdict: real structure, antiunitarity and a compatible grading exist, but order zero fails, so (left regular module, J_q, Gamma_r) is
     * not a KO-6 real spectral triple for any D (NO_GO_SCOPED to this module and J=Theta L_q). Other modules/real structures remain OPEN. */
    public static RationalMatrix dixonJqKo6AuditCertificate(RationalVector in) {
        if(in.dimension()!=1) throw MathFailure.invalid("Supply [s]");
        int sign=s36Sign(in.get(0),"s"); int[][] t=s27ProductTable(); int n=128; int[] th=new int[n],al=new int[n];
        for(int b=0;b<2;b++) for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int p=0;p<2;p++) { int k=s27Real(b,q,o,p); al[k]=o>=4?-1:1; th[k]=al[k]*(p==1?-1:1); }
        int[] theta=s40SpDiag(th),alpha=s40SpDiag(al),id=new int[n]; for(int k=0;k<n;k++) id[k]=k+1;
        int[] li=s40SpLeft(t,1),le=s40SpLeft(t,s27Real(0,0,4,1));
        int[][] left=new int[n][]; for(int b=0;b<n;b++) left[b]=s40SpLeft(t,b);
        int[][] gam=new int[4][]; for(int r=1;r<4;r++) gam[r]=s40SpComp(li,s40SpRight(t,s27Real(0,r,0,0)));
        Rational[][] out=s30Z(6,8); int[][] j=new int[4][]; boolean normalises=true,nucleusFail=false; int anti=0;
        for(int q=1;q<4;q++) { int qi=s27Real(0,q,0,0); j[q]=s40SpComp(theta,left[qi]); int[] ji=s40SpInv(j[q]);
            boolean sq=Arrays.equals(s40SpComp(j[q],j[q]),s40SpNeg(id)),antilin=Arrays.equals(s40SpComp(j[q],li),s40SpNeg(s40SpComp(li,j[q])));
            boolean orth=s40SpIsPerm(j[q])&&s40SpIsPerm(li);
            boolean conj=true; int[][] kb=new int[n][];
            for(int b=0;b<n;b++) { kb[b]=s40SpComp(s40SpComp(j[q],left[b]),ji);
                int u=t[qi][b]*th[b]; int v=t[Math.abs(u)-1][qi]; int c=-Integer.signum(u)*v; // q Theta(e_b) q^-1 with q^-1=-q
                int[] lc=Integer.signum(c)>0?left[Math.abs(c)-1]:s40SpNeg(left[Math.abs(c)-1]); conj&=Arrays.equals(kb[b],lc); }
            normalises&=conj; int fails=0;
            for(int a=0;a<n;a++) for(int b=0;b<n;b++) if(!Arrays.equals(s40SpComp(left[a],kb[b]),s40SpComp(kb[b],left[a]))) fails++;
            for(int a=1;a<4;a++) for(int b=1;b<4;b++) { int x=s27Real(0,a,0,0),y=s27Real(0,b,0,0); if(!Arrays.equals(s40SpComp(left[x],kb[y]),s40SpComp(kb[y],left[x]))) nucleusFail=true; }
            boolean fold=Arrays.equals(s40SpComp(j[q],le),s40SpComp(le,j[q])),gr=true;
            for(int r=1;r<4;r++) { boolean ac=Arrays.equals(s40SpComp(j[q],gam[r]),s40SpNeg(s40SpComp(gam[r],j[q]))); gr&=ac; if(ac) anti++; }
            out[q-1]=new Rational[]{Rational.of(q),flag(sq),flag(antilin),flag(orth),flag(conj),Rational.of(fails),flag(fold),flag(gr)}; }
        boolean thAnti=Arrays.equals(s40SpComp(theta,li),s40SpNeg(s40SpComp(li,theta))),mult=true;
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { int v=t[a][b]; mult&=th[Math.abs(v)-1]==th[a]*th[b]; }
        boolean thCommQ=true; for(int q=0;q<4;q++) thCommQ&=Arrays.equals(s40SpComp(theta,left[s27Real(0,q,0,0)]),s40SpComp(left[s27Real(0,q,0,0)],theta));
        int trLe=0; for(int k=0;k<n;k++) if(le[k]==k+1) trLe++; else if(le[k]==-(k+1)) trLe--;
        out[3]=new Rational[]{flag(thAnti),flag(mult),flag(Arrays.equals(s40SpComp(theta,theta),id)),flag(Arrays.equals(s40SpComp(alpha,theta),s40SpComp(theta,alpha))),
            flag(Arrays.equals(s40SpComp(le,le),id)),Rational.of(n+sign*trLe,2),flag(thCommQ),flag(Arrays.equals(s40SpComp(s40SpComp(alpha,le),alpha),s40SpNeg(le)))};
        boolean g2=true,gsym=true,gcomm=true,gtr=true,gfold=true;
        for(int r=1;r<4;r++) { g2&=Arrays.equals(s40SpComp(gam[r],gam[r]),id); gsym&=Arrays.equals(s40SpInv(gam[r]),gam[r]);
            int tr=0; for(int k=0;k<n;k++) if(gam[r][k]==k+1) tr++; else if(gam[r][k]==-(k+1)) tr--; gtr&=tr==0;
            gfold&=Arrays.equals(s40SpComp(gam[r],le),s40SpComp(le,gam[r]));
            for(int b=0;b<n;b++) gcomm&=Arrays.equals(s40SpComp(gam[r],left[b]),s40SpComp(left[b],gam[r])); }
        out[4]=new Rational[]{flag(g2),flag(gsym),flag(gcomm),flag(gtr),flag(gfold),Rational.of(anti),Rational.ZERO,Rational.ZERO};
        boolean equiv=true;
        for(int q=1;q<4;q++) for(int q2=1;q2<4;q2++) if(q!=q2) { boolean found=false;
            for(int r=1;r<4&&!found;r++) for(int sg=-1;sg<=1&&!found;sg+=2) found=s40SpIntertwines(Arrays.asList(left[0],sg>0?left[s27Real(0,r,0,0)]:s40SpNeg(left[s27Real(0,r,0,0)])),j[q],j[q2]); equiv&=found; }
        out[5]=new Rational[]{flag(equiv),flag(normalises),flag(nucleusFail),Rational.of(sign),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(out);
    }
    // ===================== Session 41 (T935+): polarised native doubling of the literal T911 carrier =====================
    /** g e_c = sign[c] e_perm[c] for a signed permutation matrix; null when g is not a +-1 monomial matrix. */
    private static int[][] s41Signed(RationalMatrix g) {
        int n=g.rows(); int[] perm=new int[n],sign=new int[n]; boolean[] hit=new boolean[n];
        for(int c=0;c<n;c++) { int found=-1;
            for(int r=0;r<n;r++) { Rational x=g.get(r,c); if(x.signum()==0) continue; if(found>=0||!(x.equals(Rational.ONE)||x.equals(Rational.of(-1)))) return null; found=r; sign[c]=x.signum(); }
            if(found<0||hit[found]) return null; hit[found]=true; perm[c]=found; }
        return new int[][]{perm,sign};
    }
    /** Action X -> t g X g^-1 on matrix units: E_rc -> t sign_r sign_c E_{perm r, perm c}; encoded as {target unit, sign}. */
    private static int[][] s41ConjUnits(int[][] g,int t) { int n=g[0].length; int[] to=new int[n*n],sg=new int[n*n];
        for(int r=0;r<n;r++) for(int c=0;c<n;c++) { to[r*n+c]=g[0][r]*n+g[0][c]; sg[r*n+c]=t*g[1][r]*g[1][c]; } return new int[][]{to,sg}; }
    private static int[][] s41TransposeUnits(int n) { int[] to=new int[n*n],sg=new int[n*n]; for(int r=0;r<n;r++) for(int c=0;c<n;c++) { to[r*n+c]=c*n+r; sg[r*n+c]=1; } return new int[][]{to,sg}; }
    /** Exact basis of {X : phi(X)=X for every listed signed action phi on matrix units}: signed orbit sums (an orbit meeting
     * both +E and -E contributes nothing). Each basis element is {units[], signs[]}. Independent of elimination. */
    private static List<int[][]> s41OrbitBasis(int n,List<int[][]> ops) {
        int u=n*n; boolean[] seen=new boolean[u]; int[] orbSign=new int[u]; List<int[][]> out=new ArrayList<>();
        for(int s0=0;s0<u;s0++) { if(seen[s0]) continue; List<Integer> orb=new ArrayList<>(); orb.add(s0); seen[s0]=true; orbSign[s0]=1; boolean bad=false;
            for(int q=0;q<orb.size();q++) { int x=orb.get(q),sx=orbSign[x];
                for(int[][] op:ops) { int y=op[0][x],sy=sx*op[1][x]; if(!seen[y]) { seen[y]=true; orbSign[y]=sy; orb.add(y); } else if(orbSign[y]!=sy) bad=true; } }
            if(bad) continue; int[] us=new int[orb.size()],ss=new int[orb.size()]; for(int q=0;q<us.length;q++) { us[q]=orb.get(q); ss[q]=orbSign[us[q]]; } out.add(new int[][]{us,ss}); }
        return out;
    }
    /** Dense long copy scaled by the lcm of denominators (first-order and commutation tests are homogeneous). */
    private static long[][] s41Long(RationalMatrix a) { java.math.BigInteger l=java.math.BigInteger.ONE;
        for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) { java.math.BigInteger d=a.get(i,j).denominator(); l=l.divide(l.gcd(d)).multiply(d); }
        long[][] r=new long[a.rows()][a.columns()]; for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) { Rational x=a.get(i,j).multiply(new Rational(l,java.math.BigInteger.ONE)); r[i][j]=x.numerator().longValueExact(); } return r; }
    /** Sparse long matrix with row and column nonzero index lists. */
    private static final class S41Sp { final int n; final long[][] a; final int[][] row,col;
        S41Sp(long[][] a) { this.a=a; n=a.length; row=new int[n][]; col=new int[n][];
            for(int i=0;i<n;i++) { int c=0; for(int j=0;j<n;j++) if(a[i][j]!=0) c++; row[i]=new int[c]; c=0; for(int j=0;j<n;j++) if(a[i][j]!=0) row[i][c++]=j; }
            for(int j=0;j<n;j++) { int c=0; for(int i=0;i<n;i++) if(a[i][j]!=0) c++; col[j]=new int[c]; c=0; for(int i=0;i<n;i++) if(a[i][j]!=0) col[j][c++]=i; } } }
    /** Workspace for sparse commutators [X,a] and [[X,a],b] of a signed orbit sum X with long matrices. */
    private static final class S41Work { final int n; final long[] m,f; final int[] mt,ft; int mc,fc; final boolean[] mh,fh;
        S41Work(int n) { this.n=n; m=new long[n*n]; f=new long[n*n]; mt=new int[n*n]; ft=new int[n*n]; mh=new boolean[n*n]; fh=new boolean[n*n]; }
        void clear() { for(int k=0;k<mc;k++) { m[mt[k]]=0; mh[mt[k]]=false; } for(int k=0;k<fc;k++) { f[ft[k]]=0; fh[ft[k]]=false; } mc=0; fc=0; }
        void addM(int k,long v) { if(!mh[k]) { mh[k]=true; mt[mc++]=k; } m[k]+=v; }
        void addF(int k,long v) { if(!fh[k]) { fh[k]=true; ft[fc++]=k; } f[k]+=v; }
        /** m = [X,a] for X = sum s_q E_{u_q}. */
        void commutator(int[][] x,S41Sp a) { for(int q=0;q<x[0].length;q++) { int r=x[0][q]/n,c=x[0][q]%n; long v=x[1][q];
            for(int k:a.row[c]) addM(r*n+k,v*a.a[c][k]); for(int k:a.col[r]) addM(k*n+c,-a.a[k][r]*v); } }
        /** f = [m,b]. */
        void second(S41Sp b) { for(int t=0;t<mc;t++) { int idx=mt[t]; long v=m[idx]; if(v==0) continue; int i=idx/n,l=idx%n;
            for(int k:b.row[l]) addF(i*n+k,v*b.a[l][k]); for(int k:b.col[i]) addF(k*n+l,-b.a[k][i]*v); } }
        boolean mZero() { for(int t=0;t<mc;t++) if(m[mt[t]]!=0) return false; return true; }
        boolean fZero() { for(int t=0;t<fc;t++) if(f[ft[t]]!=0) return false; return true; }
    }
    /** Incremental row echelon form over GF(p), p = 1e9+7 (a certificate of rank LOWER bounds over Q for integer rows). */
    private static final class S41ModRank { static final long P=1_000_000_007L; final int w; final long[][] piv; int rank;
        S41ModRank(int w) { this.w=w; piv=new long[Math.max(1,w)][]; }
        static long inv(long a) { long r=1,b=((a%P)+P)%P,e=P-2; while(e>0) { if((e&1)==1) r=r*b%P; b=b*b%P; e>>=1; } return r; }
        void add(long[] row) { long[] x=new long[w]; for(int i=0;i<w;i++) x[i]=((row[i]%P)+P)%P;
            for(int c=0;c<w;c++) { if(x[c]==0) continue; if(piv[c]==null) { long iv=inv(x[c]); for(int i=c;i<w;i++) x[i]=x[i]*iv%P; piv[c]=x; rank++; return; }
                long f=x[c]; long[] p=piv[c]; for(int i=c;i<w;i++) if(p[i]!=0) { x[i]=(x[i]-f*p[i])%P; if(x[i]<0) x[i]+=P; } } } }
    private static final class S41Result { Rational[][] rows; RationalMatrix majorana; }
    private static final Map<Integer,S41Result> S41_CACHE=new HashMap<>();
    /** Core of T935: see {@link #polarisedDoublingCertificate}. */
    private static synchronized S41Result s41Polarised(int eps,int s,int ko) {
        int key=(eps+1)*100+(s+1)*10+ko; S41Result cached=S41_CACHE.get(key); if(cached!=null) return cached;
        S36Carrier m=s36Carrier(eps,s); int n=128; RationalMatrix z64=zero(64),id64=RationalMatrix.identity(64),id=RationalMatrix.identity(n),minus=id.scale(Rational.of(-1));
        RationalMatrix iC=s36Block(z64,id64.scale(Rational.of(-1)),id64,z64),Jc=s36Block(id64,z64,z64,id64.scale(Rational.of(-1)));
        RationalMatrix IC=s36Block(m.I,z64,z64,m.I),GC=s36Block(m.G,z64,z64,m.G),chi=s36Mul(iC,IC).scale(Rational.of(-1));
        RationalMatrix J=(ko==0||ko==6)?Jc:s36Mul(Jc,chi),G=(ko==2||ko==6)?s36Mul(GC,chi):GC,Q=s36Block(m.P[0],z64,z64,m.P[0]);
        RationalMatrix twoPp=id.add(chi),twoPm=id.subtract(chi);
        List<RationalMatrix> gens=new ArrayList<>(m.D); gens.addAll(m.DB); gens.addAll(m.S);
        List<RationalMatrix> xc=new ArrayList<>(),left=new ArrayList<>(),right=new ArrayList<>(); RationalMatrix Jinv=J.transpose();
        for(RationalMatrix x:gens) { RationalMatrix c=s36Block(x,z64,z64,x); xc.add(c); RationalMatrix l=s36Mul(c,twoPp); left.add(l); right.add(s36Mul(s36Mul(J,l),Jinv)); }
        // KO signs and grading admissibility
        RationalMatrix J2=s36Mul(J,J); int epsJ=J2.equals(id)?1:J2.equals(minus)?-1:0;
        RationalMatrix JG=s36Mul(J,G),GJ=s36Mul(G,J); int epp=JG.equals(GJ)?1:JG.equals(GJ.scale(Rational.of(-1)))?-1:0;
        boolean gradeOk=s36Mul(G,G).equals(id)&&G.transpose().equals(G)&&s36AllComm(Collections.singletonList(G),left)&&s36AllComm(Collections.singletonList(G),right);
        boolean oz=s36AllComm(left,right); int violC=0; for(RationalMatrix a:gens) for(RationalMatrix b:gens) if(!s36Comm(a,b)) violC++;
        boolean lemma=true; for(int k=0;k<left.size();k++) { lemma&=s36Mul(left.get(k),Q).isZero()&&s36Mul(Q,left.get(k)).isZero()&&s36Mul(right.get(k),Q).isZero()&&s36Mul(Q,right.get(k)).isZero();
            lemma&=s36Mul(left.get(k),twoPm).isZero()&&s36Mul(right.get(k),twoPp).isZero(); }
        boolean nontrivialG=!G.equals(id)&&!G.equals(minus);
        // moduli subspace S: Hermitian (real symmetric), complex-linear, Gamma-odd, J-even (eps'=+1 for every even KO dimension)
        int[][] sJ=s41Signed(J),sG=s41Signed(G),sI=s41Signed(iC),sChi=s41Signed(chi);
        if(sJ==null||sG==null||sI==null||sChi==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Polarised data are not signed permutations in this basis");
        boolean qDiag=true; Set<Integer> qset=new HashSet<>(); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational x=Q.get(i,j); if(i!=j&&x.signum()!=0) qDiag=false; if(i==j) { if(x.equals(Rational.ONE)) qset.add(i); else if(x.signum()!=0) qDiag=false; } }
        if(!qDiag) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Singlet projector is not diagonal in this basis");
        List<int[][]> base=new ArrayList<>(Arrays.asList(s41TransposeUnits(n),s41ConjUnits(sI,1),s41ConjUnits(sG,-1),s41ConjUnits(sJ,1)));
        List<int[][]> all=s41OrbitBasis(n,base);
        List<int[][]> opsC=new ArrayList<>(base); opsC.add(s41ConjUnits(sChi,1)); List<int[][]> comm=s41OrbitBasis(n,opsC);
        List<int[][]> opsA=new ArrayList<>(base); opsA.add(s41ConjUnits(sChi,-1)); List<int[][]> anti=s41OrbitBasis(n,opsA);
        List<int[][]> touching=new ArrayList<>(),forbidden=new ArrayList<>();
        for(int[][] o:anti) { boolean t=true; for(int u:o[0]) t&=qset.contains(u/n)||qset.contains(u%n); (t?touching:forbidden).add(o); }
        List<S41Sp> L=new ArrayList<>(),R=new ArrayList<>(),X=new ArrayList<>(); for(RationalMatrix a:left) L.add(new S41Sp(s41Long(a))); for(RationalMatrix b:right) R.add(new S41Sp(s41Long(b))); for(RationalMatrix x:xc) X.add(new S41Sp(s41Long(x)));
        // lower bound: every element of comm and touching satisfies every first-order equation on all generator pairs
        List<int[][]> family=new ArrayList<>(comm); family.addAll(touching); S41Work w=new S41Work(n); boolean famOk=true;
        for(int[][] d:family) { for(S41Sp a:L) { w.clear(); w.commutator(d,a); for(S41Sp b:R) { for(int k=0;k<w.fc;k++) { w.f[w.ft[k]]=0; w.fh[w.ft[k]]=false; } w.fc=0; w.second(b); if(!w.fZero()) { famOk=false; break; } } if(!famOk) break; } if(!famOk) break; }
        // upper bound: the first-order system restricted to the forbidden span has trivial kernel. Certified by a rank over GF(p) of integer
        // rows: rank_p(subset) <= rank_Q(subset) <= rank_Q(all), so rank_p = #forbidden proves the rational kernel is zero.
        S41ModRank sys=new S41ModRank(forbidden.size()); int combos=0; long seed=1234567L+key;
        while(!forbidden.isEmpty()&&sys.rank<forbidden.size()&&combos<4) { combos++;
            long[][] a=new long[n][n],b=new long[n][n];
            for(int k=0;k<L.size();k++) { seed=seed*6364136223846793005L+1442695040888963407L; long ca=((seed>>>33)%7)-3; seed=seed*6364136223846793005L+1442695040888963407L; long cb=((seed>>>33)%7)-3;
                for(int i=0;i<n;i++) for(int j=0;j<n;j++) { a[i][j]+=ca*L.get(k).a[i][j]; b[i][j]+=cb*R.get(k).a[i][j]; } }
            S41Sp sa=new S41Sp(a),sb=new S41Sp(b); long[][] rows=new long[n*n][];
            for(int k=0;k<forbidden.size();k++) { w.clear(); w.commutator(forbidden.get(k),sa); w.second(sb);
                for(int t=0;t<w.fc;t++) { long v=w.f[w.ft[t]]; if(v!=0) { if(rows[w.ft[t]]==null) rows[w.ft[t]]=new long[forbidden.size()]; rows[w.ft[t]][k]=v; } } }
            for(long[] row:rows) { if(row==null) continue; if(sys.rank==forbidden.size()) break; sys.add(row); } }
        boolean upper=forbidden.isEmpty()||sys.rank==forbidden.size(); int moduli=upper&&famOk?family.size():-1;
        // gauge-invariant subspace of the moduli: [D, X_C]=0 for the complexified generators (exact elimination over the family)
        mathematics.representation.SparseRationalSystem gs=new mathematics.representation.SparseRationalSystem(Math.max(1,family.size())); Map<Integer,Map<Integer,Rational>> grows=new HashMap<>();
        for(S41Sp x:X) { grows.clear(); for(int k=0;k<family.size();k++) { w.clear(); w.commutator(family.get(k),x); for(int t=0;t<w.mc;t++) { long v=w.m[w.mt[t]]; if(v!=0) grows.computeIfAbsent(w.mt[t],q->new HashMap<>()).put(k,Rational.of(v)); } }
            for(Map<Integer,Rational> row:grows.values()) gs.add(row); }
        List<RationalMatrix> inv=new ArrayList<>();
        if(!family.isEmpty()) for(Map<Integer,Rational> v:gs.sparseNullspace()) { Rational[][] d=s30Z(n,n);
            for(Map.Entry<Integer,Rational> e:v.entrySet()) { int[][] o=family.get(e.getKey()); for(int q=0;q<o[0].length;q++) { int r=o[0][q]/n,c=o[0][q]%n; d[r][c]=d[r][c].add(e.getValue().multiply(Rational.of(o[1][q]))); } }
            inv.add(new RationalMatrix(d)); }
        boolean singletEdge=true; for(RationalMatrix d:inv) for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(d.get(i,j).signum()!=0&&!(qset.contains(i)&&qset.contains(j))) singletEdge=false;
        // residual U(1) of the singlet multiplicity space: Y = i_C Q chi
        RationalMatrix Y=s36Mul(s36Mul(iC,Q),chi); List<RationalMatrix> sym=new ArrayList<>(left); sym.addAll(right); sym.add(iC); sym.add(G); sym.add(J);
        boolean yOk=Y.transpose().equals(Y.scale(Rational.of(-1)))&&s36AllComm(Collections.singletonList(Y),sym);
        boolean rotates=true; for(RationalMatrix d:inv) { RationalMatrix c1=s36Mul(Y,d).subtract(s36Mul(d,Y)); rotates&=!c1.isZero()&&s36Mul(Y,c1).subtract(s36Mul(c1,Y)).equals(d.scale(Rational.of(-4))); }
        boolean chiOk=s36Mul(chi,chi).equals(id)&&s36Mul(Jc,chi).equals(s36Mul(chi,Jc).scale(Rational.of(-1)))&&s36AllComm(Collections.singletonList(chi),xc);
        Rational trQ=s36Tr(Q).divide(Rational.of(2));
        S41Result res=new S41Result();
        res.rows=new Rational[][]{
            {Rational.of(ko),Rational.of(epsJ),Rational.of(epp),flag(gradeOk),flag(oz),Rational.of(violC),flag(lemma),flag(nontrivialG)},
            {Rational.of(all.size()),Rational.of(comm.size()),Rational.of(anti.size()),Rational.of(touching.size()),Rational.of(forbidden.size()),flag(famOk),Rational.of(forbidden.isEmpty()?0:sys.rank),Rational.of(moduli)},
            {Rational.of(inv.size()),flag(singletEdge),flag(yOk),flag(rotates),Rational.of(eps),Rational.of(s),Rational.of(L.size()*R.size()),Rational.of(combos)},
            {flag(chiOk),trQ,flag(all.size()==comm.size()+anti.size()),Rational.of(gens.size()),flag(epsJ!=0&&epp!=0),Rational.ZERO,Rational.ZERO,Rational.ZERO}};
        res.majorana=inv.isEmpty()?null:inv.get(0); S41_CACHE.put(key,res); return res;
    }
    /** T935 (Session 41). Polarised native doubling H = M_C = M^{1,0} (+) M^{0,1} of the literal T911 carrier M (complex structure I = s L_n),
     * J = complex conjugation (or J chi), chi = -i I_C, P_+ = (1+chi)/2, and the polarised representation pi~(a) = pi(a) P_+ + chi_0(a) P_-
     * (chi_0 = the unique character of the represented algebra, acting through the joint singlet block). Input [eps, s, ko], ko in {0,2,4,6}:
     * KO6 (J, alpha chi), KO0 (J, alpha), KO2 (J chi, alpha chi), KO4 (J chi, alpha), all with eps'=+1. Generators: the 14 Lie generators
     * (weak, opposite half, su(3)_n); first order for these and order zero imply it on the generated algebra (Leibniz).
     * Row 0: [ko, eps (J^2), eps'' (J Gamma = eps'' Gamma J), flag(Gamma^2=1, symmetric, commutes with pi~ and J pi~ J^-1),
     *   flag(order zero for pi~ on all generator pairs), number of ordered generator pairs violating order zero for the canonical pi_C,
     *   flag(structural lemma: X Q = Q X = 0 for left and right generators, pi~(X) P_- = 0, J pi~(X) J^-1 P_+ = 0), flag(Gamma != +-1)].
     * Row 1: [dim S (Hermitian, C-linear, Gamma-odd, J-even), dim S^{chi=+}, dim S^{chi=-}, # chi-odd orbit generators touching the singlet Q,
     *   # forbidden (non-touching chi-odd) generators, flag(every chi-even and touching generator satisfies every first-order equation),
     *   exact rank of a first-order row subset on the forbidden span, exact moduli dimension (-1 if not certified)].
     * Row 2: [dim of the gauge-invariant part of the moduli ([D, X_C]=0), flag(it is supported on the singlet edge P_0 <-> A_0),
     *   flag(Y = i Q chi is a skew symmetry commuting with pi~, J pi~ J^-1, i, Gamma, J), flag([Y,[Y,D]] = -4D for every gauge-invariant basis D:
     *   the residual U(1) rotates them with weight 2, so no nonzero one is fixed), eps, s, # generator pairs, # random combinations used].
     * Row 3: [flag(chi^2=1, J chi=-chi J, chi commutes with the complexified generators), complex rank of Q (2 = particle + antiparticle singlet),
     *   flag(S = S^+ (+) S^-), # generators, flag(KO signs defined), 0, 0, 0].
     * Lower bound: explicit exact family; upper bound: kernel on the complementary forbidden span is zero by an exact rational rank. Status:
     * PROVEN_EXACT_FINITE for these data; the polarisation axiom (pi~ restricts to pi on M^{1,0}) is an assumption stated in the report. */
    public static RationalMatrix polarisedDoublingCertificate(RationalVector in) {
        if(in.dimension()!=3) throw MathFailure.invalid("Supply [eps, s, ko]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s");
        if(!in.get(2).denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("ko must be an integer");
        int ko=in.get(2).numerator().intValue(); if(ko!=0&&ko!=2&&ko!=4&&ko!=6) throw MathFailure.undefined("Native even candidates exist only for ko in {0,2,4,6}");
        return new RationalMatrix(s41Polarised(eps,s,ko).rows);
    }
    /** T935 (Session 41). The gauge-invariant KO-6 Dirac operator of the polarised double (128 x 128 real matrix on M_C = M + iM): the
     * first exact basis element of the two-dimensional gauge-invariant moduli (the other is i times it). Input [eps, s]. It couples only the
     * particle and antiparticle singlet lines (a Majorana-type singlet mass); it is determined up to the residual U(1) phase and a real scale,
     * which no native datum fixes. Undefined if the gauge-invariant moduli are zero. */
    public static RationalMatrix polarisedMajoranaDirac(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps, s]");
        S41Result r=s41Polarised(s36Sign(in.get(0),"eps"),s36Sign(in.get(1),"s"),6);
        if(r.majorana==null) throw MathFailure.undefined("No nonzero gauge-invariant KO-6 Dirac operator");
        return r.majorana;
    }

    // ===================== Session 42 (T941-T947, T963): derived polarisation, order-zero enlargements, singlet phase reduction =====================
    private static final class S42Data { S36Carrier m; RationalMatrix z64,id64,id,iC,Jc,IC,chi,Pp,Pm,Q,GC,G6,kappa8,kappa,kappaC,iPrime,Y,rn8;
        RationalMatrix[] PC=new RationalMatrix[6]; List<RationalMatrix> xc=new ArrayList<>(),gens=new ArrayList<>(); }
    private static final Map<Integer,S42Data> S42_CACHE=new HashMap<>();
    private static synchronized S42Data s42Data(int eps,int s) {
        int key=(eps+1)*10+(s+1); S42Data c=S42_CACHE.get(key); if(c!=null) return c;
        S42Data d=new S42Data(); S36Carrier m=s36Carrier(eps,s); d.m=m; d.z64=zero(64); d.id64=RationalMatrix.identity(64); d.id=RationalMatrix.identity(128);
        RationalMatrix z=d.z64,i64=d.id64,mi=i64.scale(Rational.of(-1));
        d.iC=s36Block(z,mi,i64,z); d.Jc=s36Block(i64,z,z,mi); d.IC=s36Block(m.I,z,z,m.I); d.chi=s36Mul(d.iC,d.IC).scale(Rational.of(-1));
        d.Pp=d.id.add(d.chi).scale(Rational.of(1,2)); d.Pm=d.id.subtract(d.chi).scale(Rational.of(1,2));
        for(int k=0;k<6;k++) d.PC[k]=s36Block(m.P[k],z,z,m.P[k]); d.Q=d.PC[0]; d.GC=s36Block(m.G,z,z,m.G); d.G6=s36Mul(d.GC,d.chi);
        d.gens.addAll(m.D); d.gens.addAll(m.DB); d.gens.addAll(m.S); for(RationalMatrix x:d.gens) d.xc.add(s36Block(x,z,z,x));
        d.kappa8=s28Diag(1,-1,-1,-1,-1,-1,-1,-1); d.kappa=s36Kron(RationalMatrix.identity(8),d.kappa8); d.kappaC=s36Block(d.kappa,z,z,d.kappa);
        Rational[][] rn=s30Z(8,8); for(int c2=0;c2<8;c2++) { Rational[] p=s30Mul(m.mu,s30E(8,c2),s30E(8,4)); for(int i=0;i<8;i++) rn[i][c2]=p[i]; }
        d.rn8=new RationalMatrix(rn); d.iPrime=s36Kron(RationalMatrix.identity(8),d.rn8).scale(Rational.of(-s)); d.Y=s36Mul(d.IC,d.Q);
        S42_CACHE.put(key,d); return d;
    }
    /** Exact commutation test of two scaled integer matrices by sparse row products. */
    private static boolean s42Commute(S41Sp a,S41Sp b) { int n=a.n; long[] acc=new long[n];
        for(int i=0;i<n;i++) { Arrays.fill(acc,0L); for(int k:a.row[i]) { long x=a.a[i][k]; for(int j:b.row[k]) acc[j]+=x*b.a[k][j]; }
            for(int k:b.row[i]) { long x=b.a[i][k]; for(int j:a.row[k]) acc[j]-=x*a.a[k][j]; } for(long v:acc) if(v!=0) return false; }
        return true; }
    private static S41Sp s42Sp(RationalMatrix x) { return new S41Sp(s41Long(x)); }
    private static boolean s42AllCommute(List<RationalMatrix> a,List<RationalMatrix> b) { List<S41Sp> sb=new ArrayList<>(); for(RationalMatrix y:b) sb.add(s42Sp(y));
        for(RationalMatrix x:a) { S41Sp sx=s42Sp(x); for(S41Sp y:sb) if(!s42Commute(sx,y)) return false; } return true; }
    /** Left actions X_C E (Lie generators: chi_0(X)=0) and right actions J X_C E J of the compressed representation
     * pi~ = pi_C E + chi_0 (1 - E). */
    private static List<List<RationalMatrix>> s42Actions(S42Data d,RationalMatrix e) { List<RationalMatrix> l=new ArrayList<>(),r=new ArrayList<>();
        for(RationalMatrix x:d.xc) { RationalMatrix a=s36Mul(x,e); l.add(a); r.add(s36Mul(s36Mul(d.Jc,a),d.Jc)); } return Arrays.asList(l,r); }
    private static boolean s42OrderZero(S42Data d,RationalMatrix e) { List<List<RationalMatrix>> a=s42Actions(d,e); return s42AllCommute(a.get(0),a.get(1)); }
    private static boolean s42IsCommutantProjection(S42Data d,RationalMatrix e) { return s36Mul(e,e).equals(e)&&e.transpose().equals(e)&&s42AllCommute(Collections.singletonList(e),d.xc); }
    private static RationalMatrix s42Cplx(RationalMatrix x,RationalMatrix y) { return s36Block(x,y.scale(Rational.of(-1)),y,x); }
    private static RationalMatrix s42Sigma(S42Data d,int s1,int s2) {
        return s36Mul(d.Pp,d.PC[0].add(d.PC[3]).add(d.PC[4]).add(d.PC[5])).add(s36Mul(s1>0?d.Pp:d.Pm,d.PC[1])).add(s36Mul(s2>0?d.Pp:d.Pm,d.PC[2])); }
    /** su(3)_n triple with nonzero cubic trace tr(L_n p_K s_a{s_b,s_c}) on the second slot (distinguishes K from its conjugate). */
    private static int[] s42CubicTriple(S42Data d) { S36Carrier m=d.m; RationalMatrix lnK=s36Mul(m.ln,m.pk); int k=m.su3.size();
        for(int a=0;a<k;a++) for(int b=0;b<k;b++) for(int c=b;c<k;c++) { RationalMatrix sb=m.su3.get(b),sc=m.su3.get(c);
            Rational t=s36Tr(s36Mul(lnK,s36Mul(m.su3.get(a),s36Mul(sb,sc).add(s36Mul(sc,sb))))); if(t.signum()!=0) return new int[]{a,b,c}; }
        return null; }
    private static RationalMatrix s42CubicOp(S42Data d,int[] t) { RationalMatrix sa=d.m.S.get(t[0]),sb=d.m.S.get(t[1]),sc=d.m.S.get(t[2]); return s36Mul(sa,s36Mul(sb,sc).add(s36Mul(sc,sb))); }
    /**
     * T941 (Session 42). Derivation of the Session 41 polarisation axiom (P) from order zero on the canonical complexification.
     * Setting: H = M_C = M (+) iM, J = complex conjugation (canonical), pi_C = complexified native action, chi_0 = the unique character.
     * Ansatz C (compression): pi~ = pi_C E + chi_0 (1-E) with E an orthogonal projection in pi_C(A)' (pi_C and chi_0 are the only
     * representations canonically available on M_C). Theorem (proved in the Session 42 report): on every non-trivial block, order zero
     * forces E E' = E' E = 0 with E' = J E J (the products X_a X_b of block operators span the full block algebra, which is non-commutative);
     * on the complex-type blocks B3,B4,B5 this leaves E in {P+, P-}, and containment of the native module (M,I) forces P+ (the cubic su(3)
     * trace separates K from K-bar); on the real-type blocks B1,B2 (B_k = W (x) R^2, E = 1 (x) e) it forces e to be a projection onto an
     * isotropic line of C^2, i.e. e in {P+, P-}. Hence order zero + containment derive (P) up to a Z2 x Z2 block choice on B1,B2; the four
     * candidates are conjugate by the real orthogonal R_sigma = (octonion conjugation kappa on the flipped blocks), which lies in the real
     * commutant of A and commutes with J, so they are isomorphic spectral data. Requiring that the canonical map x -> E(x (x) 1) be
     * complex-linear from (M,I) (Ansatz L) selects E = P+ exactly: (P) = C + L. Among separable complex structures 1 (x) j on the second slot
     * commuting with su(3)_n and agreeing with I on K, only s L_n and -s R_n exist; kappa exchanges them (kappa(xy) = kappa(y) kappa(x)).
     * Input [eps, s]. Rows (8 columns):
     * 0: [OZ(E_{++}), OZ(E_{+-}), OZ(E_{-+}), OZ(E_{--}), !OZ(full block B1), !OZ(real line e_0 on B1), !OZ(non-isotropic complex line
     *    e_0 + 2i e_4 on B1), OZ(E with P- on B3)];
     * 1: [flag(all candidates are projections in pi_C(A)'), flag(E E' = 0 off the singlet for the four E_sigma), number of E_sigma with
     *    E(I_C - i) = 0, flag(only E_{++}), native cubic trace c = tr(I P_3 T), c(E_{++}) = tr(i E P_3 T_C), c(E with P- on B3),
     *    flag(c(E_{++}) = c and c(P- on B3) = -c)];
     * 2: [flag(kappa commutes with A, alpha, P_k), flag(kappa I kappa = I' = -s R_n), flag(I'^2 = -1, I' commutes with A),
     *    flag(I' = I on B3+B4+B5), flag(I' = -I on B0+B1+B2), flag(kappa is an anti-automorphism of mu), flag(kappa is not an automorphism),
     *    flag(composition norm: L_a^T L_b + L_b^T L_a = 2 delta_ab)];
     * 3: [flag(R_sigma) for sigma = (+-), (-+), (--): orthogonal, commutes with J and pi_C(A), R E_{++} R^T = E_sigma, R chi R^T = chi on
     *    unflipped and -chi on flipped blocks; eps, s, number of candidate projections tested (8), flag(E_{++} = P+ off the singlet), 0].
     */
    public static RationalMatrix polarisationDerivationCertificate(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps, s]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s"); S42Data d=s42Data(eps,s); S36Carrier m=d.m;
        RationalMatrix one=d.id,notQ=one.subtract(d.Q);
        RationalMatrix[] sig={s42Sigma(d,1,1),s42Sigma(d,1,-1),s42Sigma(d,-1,1),s42Sigma(d,-1,-1)};
        RationalMatrix ppOff1=s36Mul(d.Pp,one.subtract(d.PC[1]));
        RationalMatrix n1=ppOff1.add(d.PC[1]);
        Rational[][] pe0=s30Z(8,8); pe0[0][0]=Rational.ONE; RationalMatrix lineR=s36Kron(m.pl,new RationalMatrix(pe0));
        RationalMatrix n2=ppOff1.add(s36Block(lineR,d.z64,d.z64,lineR));
        Rational[][] x8=s30Z(8,8),y8=s30Z(8,8); x8[0][0]=Rational.of(1,5); x8[4][4]=Rational.of(4,5); y8[4][0]=Rational.of(2,5); y8[0][4]=Rational.of(-2,5);
        RationalMatrix n3=ppOff1.add(s42Cplx(s36Kron(m.pl,new RationalMatrix(x8)),s36Kron(m.pl,new RationalMatrix(y8))));
        RationalMatrix n4=s36Mul(d.Pp,one.subtract(d.PC[3])).add(s36Mul(d.Pm,d.PC[3]));
        List<RationalMatrix> all=new ArrayList<>(Arrays.asList(sig)); all.add(n1); all.add(n2); all.add(n3); all.add(n4);
        boolean proj=true; for(RationalMatrix e:all) proj&=s42IsCommutantProjection(d,e);
        boolean[] oz=new boolean[8]; for(int k=0;k<8;k++) oz[k]=s42OrderZero(d,all.get(k));
        boolean eeZero=true; for(RationalMatrix e:sig) { RationalMatrix ep=s36Mul(s36Mul(d.Jc,e),d.Jc); eeZero&=s36Mul(s36Mul(e,ep),notQ).isZero()&&s36Mul(s36Mul(ep,e),notQ).isZero(); }
        int lin=0; boolean onlyPP=true; RationalMatrix icMinusI=d.IC.subtract(d.iC);
        for(int k=0;k<4;k++) { boolean l=s36Mul(sig[k],icMinusI).isZero(); if(l) lin++; if(l!=(k==0)) onlyPP=false; }
        int[] t=s42CubicTriple(d); if(t==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No su(3) triple with nonzero cubic trace");
        RationalMatrix T=s42CubicOp(d,t),TC=s36Block(T,d.z64,d.z64,T);
        Rational cNat=s36Tr(s36Mul(m.I,s36Mul(m.P[3],T))),cPP=s36Tr(s36Mul(d.iC,s36Mul(sig[0],s36Mul(d.PC[3],TC)))),cN4=s36Tr(s36Mul(d.iC,s36Mul(n4,s36Mul(d.PC[3],TC))));
        boolean cubicOk=cNat.signum()!=0&&cPP.equals(cNat)&&cN4.equals(cNat.negate());
        // octonion conjugation kappa and the right complex structure I' = -s R_n
        List<RationalMatrix> natA=new ArrayList<>(d.gens); natA.add(m.G); for(RationalMatrix pk:m.P) natA.add(pk);
        boolean kComm=s36AllComm(Collections.singletonList(d.kappa),natA);
        boolean kI=s36Mul(s36Mul(d.kappa,m.I),d.kappa).equals(d.iPrime);
        boolean ip=s36Mul(d.iPrime,d.iPrime).equals(d.id64.scale(Rational.of(-1)))&&s36AllComm(Collections.singletonList(d.iPrime),d.gens);
        RationalMatrix kBlocks=m.P[3].add(m.P[4]).add(m.P[5]),sBlocks=m.P[0].add(m.P[1]).add(m.P[2]);
        boolean ipK=s36Mul(d.iPrime,kBlocks).equals(s36Mul(m.I,kBlocks)),ipS=s36Mul(d.iPrime,sBlocks).equals(s36Mul(m.I,sBlocks).scale(Rational.of(-1)));
        boolean anti=true,auto=true;
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { Rational[] ab=s30Mul(m.mu,s30E(8,a),s30E(8,b)),ka=s30Apply(d.kappa8,s30E(8,a)),kb=s30Apply(d.kappa8,s30E(8,b));
            Rational[] kab=s30Apply(d.kappa8,ab); anti&=Arrays.equals(kab,s30Mul(m.mu,kb,ka)); auto&=Arrays.equals(kab,s30Mul(m.mu,ka,kb)); }
        boolean norm=true; for(int a=0;a<8;a++) for(int b=0;b<8;b++) { RationalMatrix la=s30LeftMult(m.mu,s30E(8,a)),lb=s30LeftMult(m.mu,s30E(8,b));
            RationalMatrix g=s36Mul(la.transpose(),lb).add(s36Mul(lb.transpose(),la)); norm&=g.equals(a==b?RationalMatrix.identity(8).scale(Rational.of(2)):zero(8)); }
        // R_sigma: kappa on the flipped real-type blocks
        Rational[] rs=new Rational[3]; int[][] flips={{1,-1},{-1,1},{-1,-1}};
        for(int q=0;q<3;q++) { RationalMatrix R=d.PC[0].add(d.PC[3]).add(d.PC[4]).add(d.PC[5]),flipped=zero(128);
            if(flips[q][0]>0) R=R.add(d.PC[1]); else { R=R.add(s36Mul(d.kappaC,d.PC[1])); flipped=flipped.add(d.PC[1]); }
            if(flips[q][1]>0) R=R.add(d.PC[2]); else { R=R.add(s36Mul(d.kappaC,d.PC[2])); flipped=flipped.add(d.PC[2]); }
            boolean ok=s36Mul(R,R.transpose()).equals(d.id)&&s36Mul(R,d.Jc).equals(s36Mul(d.Jc,R))&&s42AllCommute(Collections.singletonList(R),d.xc)
                &&s36Mul(s36Mul(R,sig[0]),R.transpose()).equals(sig[q+1])&&s36Mul(s36Mul(R,d.chi),R.transpose()).equals(s36Mul(d.chi,d.id.subtract(flipped.scale(Rational.of(2)))));
            rs[q]=flag(ok); }
        boolean ppOff=sig[0].subtract(s36Mul(d.Pp,d.Q)).equals(s36Mul(d.Pp,notQ));
        return new RationalMatrix(new Rational[][]{
            {flag(oz[0]),flag(oz[1]),flag(oz[2]),flag(oz[3]),flag(!oz[4]),flag(!oz[5]),flag(!oz[6]),flag(oz[7])},
            {flag(proj),flag(eeZero),Rational.of(lin),flag(onlyPP),cNat,cPP,cN4,flag(cubicOk)},
            {flag(kComm),flag(kI),flag(ip),flag(ipK),flag(ipS),flag(anti),flag(!auto),flag(norm)},
            {rs[0],rs[1],rs[2],Rational.of(eps),Rational.of(s),Rational.of(all.size()),flag(ppOff),Rational.ZERO}});
    }
    /**
     * T942 (Session 42). Order-zero enlargements of the literal carrier. The irreducible *-representations of the represented algebra
     * are derived from the carrier: six blocks of complex dimension d_k = tr_C P_k; blocks with a kappa witness (kappa commutes with A and
     * anticommutes with I on the block) are self-conjugate, blocks with a nonzero cubic su(3) trace are of complex type and contribute
     * U_k and its conjugate. With the containment (M,I) in the left module, {@link mathematics.representation.FiniteDiracModuli#orderZeroEnlargements}
     * classifies every order-zero real-structure bimodule of complex dimension <= maxDim. The 62-dimensional complement of the singlet
     * multiplicity space K00 inside the polarised double is checked directly: it is a sub-bimodule invariant under J and Gamma, its KO-6
     * moduli are the chi-even orbits not touching Q, and its gauge-invariant moduli vanish (the Session 41 gauge-invariant line is
     * supported on K00).
     * Input [eps, s, maxDim] (62 <= maxDim <= 96). Row 0: [#solutions, minimal dim, m00 at the minimum, #solutions of dim 64, m00 at 64,
     * flag(KO6-feasible at 64), flag(KO6-feasible at the minimum), maxDim]. Row 1: [complex block dims d_0..d_5, #self-conjugate
     * blocks, #irreducibles]. Row 2: [flag(sub-bimodule: Q commutes with left, right, J, Gamma), KO6 moduli of the polarised double
     * (Session 41), chi-even orbits touching Q, touching chi-odd orbits, KO6 moduli of the 62-dim complement, gauge-invariant KO6 moduli
     * of the complement, flag(all witnesses found), 0]. Rows 3..: solutions [dim, m00, max multiplicity, #occupied orbits, KO6-feasible,
     * some multiplicity >= 2, 0, 0].
     */
    public static RationalMatrix orderZeroEnlargementCertificate(RationalVector in) {
        if(in.dimension()!=3) throw MathFailure.invalid("Supply [eps, s, maxDim]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s");
        if(!in.get(2).denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("maxDim must be an integer");
        int maxDim=in.get(2).numerator().intValue(); if(maxDim<62||maxDim>96) throw MathFailure.invalid("maxDim in 62..96");
        S42Data d=s42Data(eps,s); S36Carrier m=d.m;
        int[] dk=new int[6]; boolean[] selfConj=new boolean[6]; boolean witnesses=true; int[] t=s42CubicTriple(d); RationalMatrix T=t==null?null:s42CubicOp(d,t);
        for(int k=0;k<6;k++) { Rational dc=s36TrC(m.P[k]); dk[k]=dc.numerator().intValue();
            RationalMatrix kP=s36Mul(d.kappa,m.P[k]); boolean kw=s36Mul(kP,m.I).equals(s36Mul(m.I,kP).scale(Rational.of(-1)))&&s36AllComm(Collections.singletonList(kP),d.gens);
            boolean cw=T!=null&&s36Tr(s36Mul(m.I,s36Mul(m.P[k],T))).signum()!=0; selfConj[k]=kw; if(kw==cw) witnesses=false; }
        List<Integer> dims=new ArrayList<>(),conj=new ArrayList<>(),req=new ArrayList<>();
        for(int k=0;k<6;k++) { int idx=dims.size(); if(selfConj[k]) { dims.add(dk[k]); conj.add(idx); req.add(1); } else { dims.add(dk[k]); dims.add(dk[k]); conj.add(idx+1); conj.add(idx); req.add(1); req.add(0); } }
        int r=dims.size(); int[] da=new int[r],ca=new int[r],ra=new int[r]; for(int i=0;i<r;i++) { da[i]=dims.get(i); ca[i]=conj.get(i); ra[i]=req.get(i); }
        if(da[0]!=1||!selfConj[0]) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Block 0 is not the self-conjugate character");
        List<int[]> sol=mathematics.representation.FiniteDiracModuli.orderZeroEnlargements(da,ca,ra,maxDim);
        int minDim=sol.isEmpty()?-1:sol.get(0)[0],mMin=sol.isEmpty()?-1:sol.get(0)[1],n64=0,m64=-1; boolean ko64=false,koMin=!sol.isEmpty()&&sol.get(0)[4]==1;
        for(int[] x:sol) if(x[0]==64) { n64++; m64=x[1]; ko64=x[4]==1; }
        // the 62-dimensional complement inside the KO-6 polarised double
        List<List<RationalMatrix>> act=s42Actions(d,d.Pp); List<RationalMatrix> sym=new ArrayList<>(act.get(0)); sym.addAll(act.get(1)); sym.add(d.Jc); sym.add(d.G6);
        boolean sub=s42AllCommute(Collections.singletonList(d.Q),sym);
        int[][] sJ=s41Signed(d.Jc),sG=s41Signed(d.G6),sI=s41Signed(d.iC),sChi=s41Signed(d.chi); int n=128;
        Set<Integer> qset=new HashSet<>(); for(int i=0;i<n;i++) if(d.Q.get(i,i).equals(Rational.ONE)) qset.add(i);
        List<int[][]> base=new ArrayList<>(Arrays.asList(s41TransposeUnits(n),s41ConjUnits(sI,1),s41ConjUnits(sG,-1),s41ConjUnits(sJ,1)));
        List<int[][]> opsC=new ArrayList<>(base); opsC.add(s41ConjUnits(sChi,1)); List<int[][]> comm=s41OrbitBasis(n,opsC);
        List<int[][]> opsA=new ArrayList<>(base); opsA.add(s41ConjUnits(sChi,-1)); List<int[][]> anti=s41OrbitBasis(n,opsA);
        int commTouch=0,antiTouch=0; for(int[][] o:comm) { boolean tq=false; for(int u:o[0]) tq|=qset.contains(u/n)||qset.contains(u%n); if(tq) commTouch++; }
        for(int[][] o:anti) { boolean tq=true; for(int u:o[0]) tq&=qset.contains(u/n)||qset.contains(u%n); if(tq) antiTouch++; }
        S41Result full=s41Polarised(eps,s,6); int mod64=full.rows[1][7].numerator().intValue();
        boolean invOnEdge=full.rows[2][1].equals(Rational.ONE); int mod62=mod64>=0?comm.size()-commTouch:-1; int gi62=invOnEdge?0:-1;
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{Rational.of(sol.size()),Rational.of(minDim),Rational.of(mMin),Rational.of(n64),Rational.of(m64),flag(ko64),flag(koMin),Rational.of(maxDim)});
        int nsc=0; for(boolean b:selfConj) if(b) nsc++;
        rows.add(new Rational[]{Rational.of(dk[0]),Rational.of(dk[1]),Rational.of(dk[2]),Rational.of(dk[3]),Rational.of(dk[4]),Rational.of(dk[5]),Rational.of(nsc),Rational.of(r)});
        rows.add(new Rational[]{flag(sub),Rational.of(mod64),Rational.of(commTouch),Rational.of(antiTouch),Rational.of(mod62),Rational.of(gi62),flag(witnesses),Rational.ZERO});
        for(int[] x:sol) rows.add(new Rational[]{Rational.of(x[0]),Rational.of(x[1]),Rational.of(x[2]),Rational.of(x[3]),Rational.of(x[4]),Rational.of(x[5]),Rational.ZERO,Rational.ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /**
     * T943/T944/T945/T947/T963 (Session 42). Reduction of the residual singlet U(1) by the native unit and the classification of the
     * natural KO-6 Dirac operator. u0 = e_0 (x) e_0 is the unit of the soldered product in each slot; it lies in the singlet block B0 and is
     * J-real; w0 = I u0 = s e_0 (x) e_4. The residual generator Y = I_C Q acts on K00 = B0 (x) C by the rotation of the real plane
     * span(u0, w0); Y u0 = s w0 is nonzero and orthogonal to u0, so exp(theta Y) fixes u0 only for theta in 2 pi Z: the stabiliser of the
     * unit in U(1)_Y is trivial (Theorem T943). The gauge-invariant KO-6 line of Session 41 is spanned by D_re = (u0 u0^T - w0 w0^T)_C and
     * D_im = (u0 w0^T + w0 u0^T)_C; exp(theta Y) rotates (D_re, D_im) with weight 2. Consequences (T944): invariant D under a closed subgroup
     * H of U(1)_Y is nonzero iff H is contained in {+-1}; the unit reduction gives H = 1 (so the natural moduli are the canonically framed
     * plane t = a + ib), the integral lattice Z^64 alone gives H = Z_4 (rotation by pi/2 is integral) and forbids D (T963); kappa-reality
     * (kappa_C D kappa_C = D) selects D_re up to scale. Spectral functionals see only |t| (D_t^2 = |t|^2 Q), so no phase or scale is
     * selected by them (T947). T945: dimension of A-invariant symmetric forms on M and of those also I-hermitian.
     * Input [eps, s]. Rows (8 columns):
     * 0: [flag(mu unital with unit e_0), flag(u0 in B0), flag(I u0 = s e_0 (x) e_4), flag(Y^T = -Y, Y^2 = -Q), flag(Y u0 != 0, <u0,Y u0> = 0),
     *    flag(g = 1 - Q + (3/5)Q + (4/5)Y commutes with pi~, J pi~ J^-1, J, Gamma), flag(g u0 != u0), flag(g orthogonal)];
     * 1: [flag(D_re gauge-invariant KO-6 Dirac), flag(D_im likewise), flag(Session 41 basis in span(D_re, D_im)),
     *    flag(g D_re g^T = (c^2-s^2) D_re + sigma 2cs D_im), sigma, flag(D_re^2 = Q), flag(kappa_C D_re kappa_C = D_re),
     *    flag(kappa_C D_im kappa_C = -D_im)];
     * 2: [flag(g4 = 1 - Q + Y integral orthogonal residual symmetry), flag(g4 D_re g4^T = -D_re), flag(g4^2 = 1 - 2Q),
     *    flag(tr D^2, tr D^4 equal for D_re, D_im and g D_re g^T), tr(D_re^2), tr(D_re^4), 0, 0];
     * 3: [dim symmetric A-invariant forms on M, with I-invariance added, dim skew commutant of A, total real commutant, eps, s, 0, 0].
     */
    public static RationalMatrix singletPhaseReductionCertificate(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [eps, s]");
        int eps=s36Sign(in.get(0),"eps"),s=s36Sign(in.get(1),"s"); S42Data d=s42Data(eps,s); S36Carrier m=d.m; int n=128;
        boolean unital=true; for(int b=0;b<8;b++) unital&=Arrays.equals(s30Mul(m.mu,s30E(8,0),s30E(8,b)),s30E(8,b))&&Arrays.equals(s30Mul(m.mu,s30E(8,b),s30E(8,0)),s30E(8,b));
        Rational[] u64=s30E(64,0),w64=s30E(64,4); boolean inB0=Arrays.equals(s30Apply(m.P[0],u64),u64);
        boolean iu=Arrays.equals(s30Apply(m.I,u64),s30Apply(d.id64.scale(Rational.of(s)),w64));
        boolean yOk=d.Y.transpose().equals(d.Y.scale(Rational.of(-1)))&&s36Mul(d.Y,d.Y).equals(d.Q.scale(Rational.of(-1)));
        Rational[] u=s30E(n,0),yu=s30Apply(d.Y,u); Rational dot=Rational.ZERO; boolean nz=false; for(int i=0;i<n;i++) { dot=dot.add(u[i].multiply(yu[i])); nz|=yu[i].signum()!=0; }
        Rational c=Rational.of(3,5),sn=Rational.of(4,5); RationalMatrix g=d.id.subtract(d.Q).add(d.Q.scale(c)).add(d.Y.scale(sn));
        List<List<RationalMatrix>> act=s42Actions(d,d.Pp); List<RationalMatrix> sym=new ArrayList<>(act.get(0)); sym.addAll(act.get(1)); sym.add(d.Jc); sym.add(d.G6);
        boolean gSym=s42AllCommute(Collections.singletonList(g),sym),gMoves=!Arrays.equals(s30Apply(g,u),u),gOrth=s36Mul(g,g.transpose()).equals(d.id);
        Rational[][] re=s30Z(64,64),im=s30Z(64,64); re[0][0]=Rational.ONE; re[4][4]=Rational.of(-1); im[0][4]=Rational.ONE; im[4][0]=Rational.ONE;
        RationalMatrix dre=s36Block(new RationalMatrix(re),d.z64,d.z64,new RationalMatrix(re)),dim=s36Block(new RationalMatrix(im),d.z64,d.z64,new RationalMatrix(im));
        boolean reOk=s42GaugeInvariantKo6(d,dre,act),imOk=s42GaugeInvariantKo6(d,dim,act);
        RationalMatrix maj=s41Polarised(eps,s,6).majorana; boolean span=false;
        if(maj!=null) { Rational a=s36Tr(s36Mul(maj,dre)).divide(s36Tr(s36Mul(dre,dre))),b=s36Tr(s36Mul(maj,dim)).divide(s36Tr(s36Mul(dim,dim))); span=maj.equals(dre.scale(a).add(dim.scale(b))); }
        RationalMatrix rot=s36Mul(s36Mul(g,dre),g.transpose()); Rational c2=c.multiply(c).subtract(sn.multiply(sn)),s2=c.multiply(sn).multiply(Rational.of(2)); int sigma=0;
        if(rot.equals(dre.scale(c2).add(dim.scale(s2)))) sigma=1; else if(rot.equals(dre.scale(c2).subtract(dim.scale(s2)))) sigma=-1;
        boolean sq=s36Mul(dre,dre).equals(d.Q),kre=s36Mul(s36Mul(d.kappaC,dre),d.kappaC).equals(dre),kim=s36Mul(s36Mul(d.kappaC,dim),d.kappaC).equals(dim.scale(Rational.of(-1)));
        RationalMatrix g4=d.id.subtract(d.Q).add(d.Y); boolean integral=true; for(int i=0;i<n;i++) for(int j=0;j<n;j++) integral&=g4.get(i,j).denominator().equals(java.math.BigInteger.ONE);
        boolean g4Sym=integral&&s36Mul(g4,g4.transpose()).equals(d.id)&&s42AllCommute(Collections.singletonList(g4),sym);
        boolean g4Flip=s36Mul(s36Mul(g4,dre),g4.transpose()).equals(dre.scale(Rational.of(-1))),g4Sq=s36Mul(g4,g4).equals(d.id.subtract(d.Q.scale(Rational.of(2))));
        RationalMatrix re2=s36Mul(dre,dre),im2=s36Mul(dim,dim),ro2=s36Mul(rot,rot); Rational t2=s36Tr(re2),t4=s36Tr(s36Mul(re2,re2));
        boolean spec=t2.equals(s36Tr(im2))&&t2.equals(s36Tr(ro2))&&t4.equals(s36Tr(s36Mul(im2,im2)))&&t4.equals(s36Tr(s36Mul(ro2,ro2)));
        int symA=mathematics.representation.FiniteDiracModuli.symmetricCommutantDimension(d.gens);
        List<RationalMatrix> withI=new ArrayList<>(d.gens); withI.add(m.I); int symAI=mathematics.representation.FiniteDiracModuli.symmetricCommutantDimension(withI);
        int skewA=mathematics.representation.FiniteDiracModuli.skewCommutantDimensionOf(d.gens);
        return new RationalMatrix(new Rational[][]{
            {flag(unital),flag(inB0),flag(iu),flag(yOk),flag(nz&&dot.signum()==0),flag(gSym),flag(gMoves),flag(gOrth)},
            {flag(reOk),flag(imOk),flag(span),flag(sigma!=0),Rational.of(sigma),flag(sq),flag(kre),flag(kim)},
            {flag(g4Sym),flag(g4Flip),flag(g4Sq),flag(spec),t2,t4,Rational.ZERO,Rational.ZERO},
            {Rational.of(symA),Rational.of(symAI),Rational.of(skewA),Rational.of(symA+skewA),Rational.of(eps),Rational.of(s),Rational.ZERO,Rational.ZERO}});
    }
    /** Self-adjoint, complex-linear, J-even, Gamma-odd (KO-6), first order on all generator pairs and gauge invariant ([D, X_C] = 0). */
    private static boolean s42GaugeInvariantKo6(S42Data d,RationalMatrix D,List<List<RationalMatrix>> act) {
        if(!D.transpose().equals(D)||!s36Comm(D,d.iC)||!s36Comm(D,d.Jc)||!s36Mul(D,d.G6).equals(s36Mul(d.G6,D).scale(Rational.of(-1)))) return false;
        if(!s42AllCommute(Collections.singletonList(D),d.xc)) return false;
        for(RationalMatrix a:act.get(0)) { RationalMatrix c1=s36Mul(D,a).subtract(s36Mul(a,D)); if(c1.isZero()) continue; if(!s42AllCommute(Collections.singletonList(c1),act.get(1))) return false; }
        return true;
    }
}
