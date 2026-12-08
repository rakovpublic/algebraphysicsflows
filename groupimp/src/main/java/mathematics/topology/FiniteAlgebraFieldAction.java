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
