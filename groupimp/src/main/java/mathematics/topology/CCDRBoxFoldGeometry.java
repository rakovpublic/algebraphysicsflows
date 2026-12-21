package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.Arrays;

/** Exact coordinate-quotient box model testing a proposed geometric implication.
 * Not an Einstein solution, a CDT ensemble, a physical compactification or a
 * modification of chi->1. Normalized and plain area/volume are not conflated.
 */
public final class CCDRBoxFoldGeometry implements Serializable {
    private static final long serialVersionUID=1L;
    private final RationalVector extents;
    public CCDRBoxFoldGeometry(RationalVector extents) {
        if(extents.dimension()<3) throw MathFailure.invalid("At least three positive spatial extents required");
        Rational[] copy=new Rational[extents.dimension()];
        for(int i=0;i<copy.length;i++) {
            if(extents.get(i).signum()<=0) throw MathFailure.invalid("Every extent must be positive");
            copy[i]=extents.get(i);
        }
        this.extents=new RationalVector(copy);
    }
    /** Vec [ell0,cg,U0,U_0,...,U_(n-1)], ell0,cg,U0>0 and occupancies>=0. */
    public static CCDRBoxFoldGeometry fromSelfExtent(RationalVector data) {
        if(data.dimension()<6) throw MathFailure.invalid("Supply three positive parameters and at least three occupancies");
        for(int i=0;i<3;i++) if(data.get(i).signum()<=0) throw MathFailure.invalid("ell0,cg,U0 must be positive");
        Rational[] ell=new Rational[data.dimension()-3];
        for(int i=0;i<ell.length;i++) {
            if(data.get(i+3).signum()<0) throw MathFailure.invalid("Occupancies must be nonnegative");
            ell[i]=data.get(0).multiply(Rational.ONE.add(data.get(1).multiply(data.get(i+3)).divide(data.get(2))));
        }
        return new CCDRBoxFoldGeometry(new RationalVector(ell));
    }
    public RationalVector extents() { return extents; }
    /** Row a: residual volume V, boundary area A, root-free normalized score I^m.
     * m=n-1 and I=A/V^((m-1)/m), hence I^m=A^m/V^(m-1).
     */
    public RationalMatrix scores() {
        int n=extents.dimension(), m=n-1; Rational[][] out=new Rational[n][3];
        for(int a=0;a<n;a++) {
            Rational volume=Rational.ONE, reciprocal=Rational.ZERO;
            for(int b=0;b<n;b++) if(b!=a) {
                volume=volume.multiply(extents.get(b)); reciprocal=reciprocal.add(Rational.ONE.divide(extents.get(b)));
            }
            Rational area=Rational.of(2).multiply(volume).multiply(reciprocal);
            out[a][0]=volume; out[a][1]=area;
            out[a][2]=area.pow(m).divide(volume.pow(m-1));
        }
        return new RationalMatrix(out);
    }
    /** Limit of volume-preserving isotropisation of each residual box.
     * For log-lengths x_j(s)=mean(x)+s(x_j-mean(x)), s decreasing 1->0,
     * the normalized ratio decreases to 2m independently of the removed axis.
     * Returns I^m=(2m)^m for every axis. Thus unrestricted shape relaxation
     * erases axis selection; it does not restore least-occupancy uniqueness.
     */
    public RationalVector isotropicRelaxationScores() {
        int n=extents.dimension(),m=n-1;Rational[] out=new Rational[n];
        Arrays.fill(out,Rational.of(2*m).pow(m));return new RationalVector(out);
    }
    /** Supplied positive orientation tensions gamma_i, fixed-volume box family.
     * F=2V sum_i gamma_i/ell_i; AM-GM proves F^n/V^(n-1)>=(2n)^n prod gamma.
     * Equality and the log-volume Euler-Lagrange equation hold exactly when
     * gamma_i/ell_i is constant. This selects aspect ratios, not a fold axis,
     * and does not derive the supplied tensions from CCDR.
     * Row [V,F,rootFreeScore,sharpLowerBound,gap,stationary]. */
    public RationalMatrix anisotropicCompletionCertificate(RationalVector tensions) {
        int n=extents.dimension();
        if(tensions.dimension()!=n)throw MathFailure.invalid("One positive tension per extent required");
        Rational volume=Rational.ONE,sum=Rational.ZERO,product=Rational.ONE,ratio=null;boolean stationary=true;
        for(int i=0;i<n;i++) {
            Rational g=tensions.get(i);if(g.signum()<=0)throw MathFailure.invalid("Strictly positive tensions required");
            Rational q=g.divide(extents.get(i));
            if(ratio==null)ratio=q;else if(!ratio.equals(q))stationary=false;
            volume=volume.multiply(extents.get(i));sum=sum.add(q);product=product.multiply(g);
        }
        Rational area=volume.multiply(sum).multiply(Rational.of(2));
        Rational score=area.pow(n).divide(volume.pow(n-1)),lower=Rational.of(2*n).pow(n).multiply(product),gap=score.subtract(lower);
        if(gap.signum()<0 || (gap.signum()==0)!=stationary)throw new IllegalStateException("Anisotropic AM-GM certificate failed");
        return new RationalMatrix(new Rational[][]{{volume,area,score,lower,gap,stationary?Rational.ONE:Rational.ZERO}});
    }
    /** All exact minimizers, including ties, encoded by 0/1 indicators. */
    public RationalVector minimizers() {
        RationalMatrix s=scores(); Rational best=s.get(0,2);
        for(int a=1;a<s.rows();a++) if(s.get(a,2).compareTo(best)<0) best=s.get(a,2);
        Rational[] out=new Rational[s.rows()];
        for(int a=0;a<out.length;a++) out[a]=s.get(a,2).equals(best)?Rational.ONE:Rational.ZERO;
        return new RationalVector(out);
    }
    /** Columns: least-occupancy indicator, normalized-score minimizer indicator.
     * Equal columns are a test result, not an assumed selection theorem.
     */
    public RationalMatrix occupancyComparison(RationalVector occupancy) {
        int n=extents.dimension();
        if(occupancy.dimension()!=n) throw MathFailure.invalid("One nonnegative occupancy per extent required");
        Rational min=occupancy.get(0);
        for(int a=0;a<n;a++) {
            if(occupancy.get(a).signum()<0) throw MathFailure.invalid("Occupancies must be nonnegative");
            if(occupancy.get(a).compareTo(min)<0) min=occupancy.get(a);
        }
        RationalVector geometric=minimizers(); Rational[][] out=new Rational[n][2];
        for(int a=0;a<n;a++) { out[a][0]=occupancy.get(a).equals(min)?Rational.ONE:Rational.ZERO; out[a][1]=geometric.get(a); }
        return new RationalMatrix(out);
    }

    /** Session 96 coarea conventions for the axis fold k -&gt; k-1 (Rules 136, 140; prompt section 3.4). */
    public static final int CONTENT_PRESERVED=0, FIXED_DENSITY=1;
    /**
     * Session 96 (T7433-T7438): exact quotient ratio of chi = G_k S / A for the fold along axis a. Input [convention (0 content preserved S' = S, 1 fixed quotient density S' = S / l_a), a].
     * Row [A_pre = 2 V sum_i 1/l_i, A_post = 2 (V / l_a) sum_(b != a) 1/l_b, (chi'/chi) / gamma_k, closed form ((l_a + 1/Sigma') for content, Sigma/Sigma' for density), length exponent of chi'/chi
     * (0 dimensionless for content; -1 for fixed density since [gamma_k] = L^-1), shortened ratio Sigma/Sigma' equals the convention's ratio / gamma_k (1/0)]. gamma_k = G_(k-1)/G_k stays symbolic.
     */
    public RationalMatrix coareaQuotient(RationalVector in) {
        if(in.dimension()!=2) throw MathFailure.invalid("Supply [convention (0 content, 1 fixed density), axis]");
        int conv=in.get(0).numerator().intValue(), a=in.get(1).numerator().intValue(), n=extents.dimension();
        if(!in.get(0).denominator().equals(java.math.BigInteger.ONE)||(conv!=CONTENT_PRESERVED&&conv!=FIXED_DENSITY)) throw MathFailure.invalid("Convention must be 0 (content preserved) or 1 (fixed density)");
        if(!in.get(1).denominator().equals(java.math.BigInteger.ONE)||a<0||a>=n) throw MathFailure.invalid("Axis index out of range");
        Rational V=Rational.ONE,sig=Rational.ZERO,sigp=Rational.ZERO; for(int i=0;i<n;i++) { V=V.multiply(extents.get(i)); Rational r=Rational.ONE.divide(extents.get(i)); sig=sig.add(r); if(i!=a) sigp=sigp.add(r); }
        Rational la=extents.get(a), pre=Rational.of(2).multiply(V).multiply(sig), post=Rational.of(2).multiply(V.divide(la)).multiply(sigp), area=pre.divide(post);
        Rational ratio=conv==CONTENT_PRESERVED?area:area.divide(la), closed=conv==CONTENT_PRESERVED?la.add(Rational.ONE.divide(sigp)):sig.divide(sigp);
        if(!ratio.equals(closed)) throw new IllegalStateException("coarea closed form failed");
        Rational shortened=sig.divide(sigp);
        return new RationalMatrix(new Rational[][]{{pre,post,ratio,closed,Rational.of(conv==CONTENT_PRESERVED?0:-1),shortened.equals(ratio)?Rational.ONE:Rational.ZERO}});
    }
    /** Session 96 (T7404): centred second-moment tensor of the uniform box, diag(V l_a^2 / 12) (exact antiderivative of x^2 on [-l/2, l/2]); row a = [l_a, V, M_aa]. */
    public RationalMatrix secondMoments() { int n=extents.dimension(); Rational V=Rational.ONE; for(int i=0;i<n;i++) V=V.multiply(extents.get(i)); Rational[][] o=new Rational[n][3];
        for(int a=0;a<n;a++) { Rational l=extents.get(a), half=l.divide(Rational.of(2)), cube=half.pow(3).multiply(Rational.of(2)).divide(Rational.of(3)); o[a][0]=l; o[a][1]=V; o[a][2]=V.divide(l).multiply(cube); }
        return new RationalMatrix(o); }

    /**
     * Session 97 (T7628-T7629): content-preserving rank-q quotient of the box along the coordinate subspace W = span{e_a : a in S}, 1 <= q = |S| <= n - 1.
     * Pre: volume V = prod l, boundary measure A = 2 V sum 1/l. Post: the box on the complementary axes with V' = V / prod_S l_a and A' = 2 V' sum_{b not in S} 1/l_b
     * (for q = n - 1 the post region is a segment with A' = 2, the 0-dimensional counting measure of its endpoints). Returns
     * [A_pre, A_post, A_pre / A_post, closed form prod_S l_a * sum_all(1/l) / sum_{not S}(1/l), V_pre, V_post]; q = n is undefined (no complementary axis).
     */
    public Rational[] rankQQuotient(int[] s) { return rankQQuotient(extentArray(), s); }
    public Rational[] extentArray() { Rational[] l=new Rational[extents.dimension()]; for(int i=0;i<l.length;i++) l[i]=extents.get(i); return l; }
    /** Static form on raw positive extents (n >= 1), used for intermediate stages of sequential quotients. */
    public static Rational[] rankQQuotient(Rational[] ext, int[] s) { int n=ext.length; for(Rational x:ext) if(x.signum()<=0) throw mathematics.core.MathFailure.invalid("positive extents required"); boolean[] in=new boolean[n]; for(int a:s) { if(a<0||a>=n||in[a]) throw mathematics.core.MathFailure.invalid("rank-q quotient: distinct axis indices required"); in[a]=true; }
        if(s.length<1||s.length>n-1) throw mathematics.core.MathFailure.invalid("rank-q quotient: 1 <= q <= n - 1 (q = n leaves no region)");
        Rational V=Rational.ONE, sumAll=Rational.ZERO, sumOut=Rational.ZERO, prodS=Rational.ONE; for(int a=0;a<n;a++) { Rational l=ext[a]; V=V.multiply(l); Rational r=Rational.ONE.divide(l); sumAll=sumAll.add(r); if(in[a]) prodS=prodS.multiply(l); else sumOut=sumOut.add(r); }
        Rational Vp=V.divide(prodS), A=Rational.of(2).multiply(V).multiply(sumAll), Ap=Rational.of(2).multiply(Vp).multiply(sumOut);
        return new Rational[]{A,Ap,A.divide(Ap),prodS.multiply(sumAll).divide(sumOut),V,Vp}; }
    /** Session 97: extents of the post-quotient region (axes outside S, original order). */
    public static Rational[] quotientExtents(Rational[] ext, int[] s) { boolean[] in=new boolean[ext.length]; for(int a:s) in[a]=true; java.util.List<Rational> o=new java.util.ArrayList<>(); for(int a=0;a<ext.length;a++) if(!in[a]) o.add(ext[a]);
        if(o.isEmpty()) throw mathematics.core.MathFailure.invalid("quotient: no complementary axis"); return o.toArray(new Rational[0]); }
}
