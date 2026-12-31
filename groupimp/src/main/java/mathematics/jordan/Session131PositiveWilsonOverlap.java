package mathematics.jordan;

import java.io.Serializable;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** An exact sign certificate for the supplied even, positive S122 Wilson stratum. */
public final class Session131PositiveWilsonOverlap {
    private Session131PositiveWilsonOverlap() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session122ConnectionWilson.Result parent;
        /** Null requests the derived interior comparison mass, which needs nonzero range. */
        public final Rational mass,spacing;
        public Request(Session122ConnectionWilson.Result p,Rational mass,Rational spacing){
            parent=p;this.mass=mass;this.spacing=spacing;
            need(valid(),"actual S122 parent, positive spacing and positive supplied mass if present");
        }
        public boolean valid(){return parent!=null&&parent.valid()&&spacing!=null&&spacing.signum()>0&&(mass==null||mass.signum()>0);}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final Rational comparisonMass,sufficientUpperMass;
        public final Session122OverlapSource.Result overlap;
        public final String scope="ACTUAL_EVEN_POSITIVE_S122_FINITE_WILSON_STRATUM; comparison mass, not physical spectral or family selection";
        private final RationalComplex[][] projector;
        private Result(Request q){
            parents=q;
            var p=q.parent;
            need(Qi.isZero(p.kinetic()),"actual even-only Wilson stratum; no deletion of an odd operator");
            var w=p.operator();var g=p.metric();var gamma=p.grading();
            int n=p.dimension;var id=Qi.identity(n);
            var kernel=Qi.kernel(w);
            if(kernel.isEmpty())projector=Qi.zero(n,n);
            else{
                var z=Qi.columns(kernel,n);var zg=Qi.mul(Qi.adjoint(z),g);
                projector=Qi.mul(z,Qi.mul(Session107Effective.inverse(Qi.mul(zg,z)),zg));
            }
            var c=Qi.sub(id,projector);
            need(Qi.equal(Qi.mul(projector,projector),projector)&&Qi.isZero(Qi.mul(w,projector))&&Qi.isZero(Qi.mul(projector,w))
                    &&Qi.isZero(Qi.commutator(gamma,projector)),"actual metric cutoff kernel splitting and grading");
            if(kernel.size()==n)sufficientUpperMass=null;
            else{
                var inv=Qi.sub(Session107Effective.inverse(Qi.add(w,projector)),projector);
                need(Qi.equal(Qi.mul(w,inv),c)&&Qi.equal(Qi.mul(inv,w),c),"exact inverse on positive complement");
                // W+P is positive on both complete summands; the inverse trace then bounds the lowest positive eigenvalue.
                Session122OverlapSource.requirePositive(Qi.mul(g,Qi.add(w,projector)),"actual positive even Wilson complement");
                var trace=Qi.trace(inv);
                need(trace.imaginary.signum()==0&&trace.real.signum()>0,"positive complementary inverse trace");
                sufficientUpperMass=Rational.ONE.divide(trace.real);
            }
            need(q.mass!=null||sufficientUpperMass!=null,"zero Wilson range needs an explicit positive comparison mass");
            comparisonMass=q.mass==null?sufficientUpperMass.multiply(Rational.of(1,2)):q.mass;
            var h=Qi.mul(gamma,Qi.sub(w,Qi.scale(id,comparisonMass)));
            var sign=Qi.mul(gamma,Qi.sub(id,Qi.scale(projector,Qi.of(2,0))));
            Session122OverlapSource.requirePositive(Qi.mul(g,Qi.mul(h,sign)),"actual mass separates the kernel from the positive Wilson complement");
            var poly=polynomial(h,sign);
            overlap=Session122OverlapSource.construct(new Session122OverlapSource.Request(p.wilson,gamma,comparisonMass,q.spacing,poly));
            need(Qi.equal(overlap.sign(),sign)&&Qi.equal(overlap.operator(),Qi.scale(c,Rational.of(2).divide(q.spacing)))
                    &&overlap.zeroModes==kernel.size(),"actual certified overlap and cutoff derived from positive complement");
        }
        public boolean valid(){return parents.valid()&&overlap.valid();}
        public RationalComplex[][] kernelProjector(){return Qi.copy(projector);}
    }
    private static Rational[] polynomial(RationalComplex[][] h,RationalComplex[][] sign){
        int n=h.length;var rhs=Qi.flattenRealified(sign);var a=ExactMatrices.zero(rhs.length,n);
        var p=Qi.identity(n);
        for(int j=0;j<n;j++){
            var flat=Qi.flattenRealified(p);
            for(int i=0;i<rhs.length;i++)a[i][j]=flat[i];
            if(j+1<n)p=Qi.mul(h,p);
        }
        Rational[] coeff=ExactMatrices.solve(a,rhs);
        need(coeff!=null,"actual certified sign must admit a rational polynomial on this finite equipped stratum");
        return coeff;
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual even S122 overlap request");return new Result(q);}
}
