package mathematics.topology;

import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

/** Snapshot of a declared one-dimensional moving window with the fixed measure dx. */
public final class DeclaredWindowMomentBalance implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final ConstrainedEvolutionSystem state;
        public final SourceMechanismCertificate audit;
        public final Rational left,right,leftVelocity,rightVelocity;
        private final Rational[] density,partialTime,flux,production;

        /** Polynomials are in x, in ascending degree, at one declared clock reading. */
        public Request(ConstrainedEvolutionSystem state,SourceMechanismCertificate audit,
                Rational left,Rational right,Rational leftVelocity,Rational rightVelocity,
                Rational[] density,Rational[] partialTime,Rational[] flux,Rational[] production){
            this.state=state;this.audit=audit;this.left=left;this.right=right;
            this.leftVelocity=leftVelocity;this.rightVelocity=rightVelocity;
            this.density=copy(density);this.partialTime=copy(partialTime);
            this.flux=copy(flux);this.production=copy(production);
            if(!valid())throw new IllegalArgumentException("same-state trigger audit, ordered window and exact declared snapshot required");
        }
        private static Rational[] copy(Rational[] a){return a==null?null:a.clone();}
        private static boolean polynomial(Rational[] a){return a!=null&&a.length>0&&Arrays.stream(a).allMatch(Objects::nonNull);}
        public boolean valid(){return audit!=null&&SourceMechanismCertificate.OP.equals(audit.operation())&&audit.forState(state)&&audit.valid()
            &&left!=null&&right!=null&&left.compareTo(right)<0&&leftVelocity!=null&&rightVelocity!=null
            &&polynomial(density)&&polynomial(partialTime)&&polynomial(flux)&&polynomial(production);}
    }

    public enum Status { DECLARED_LOCAL_IDENTITY, DECLARED_LOCAL_IDENTITY_FAILS }
    public record Moment(Rational value,Rational directRate,Rational budgetRate) implements Serializable {}
    public enum CenteredStatus { DECLARED_CENTERED_TANGENT, LOCAL_IDENTITY_REQUIRED, POSITIVE_TOTAL_REQUIRED }
    /** Algebraic centered moment and tangent; not a positivity certificate for the density. */
    public record Centered(CenteredStatus status,Rational mean,Rational meanRate,
                           Rational centeredSecond,Rational centeredSecondRate) implements Serializable {}
    public final Request parents;
    public final Centered centered;
    public final Status status;
    /** First nonzero coefficient of rho_t + partial_x j - sigma, or -1 for zero. */
    public final int residualDegree;
    public final Rational residualCoefficient;
    private final Moment[] moments;
    public final String scope="DECLARED ONE-DIMENSIONAL SNAPSHOT WITH dx; no source projection, clock, or event";

    private DeclaredWindowMomentBalance(Request p){
        parents=p;
        int n=Math.max(Math.max(p.partialTime.length,p.production.length),p.flux.length-1);
        int degree=-1;
        Rational coefficient=Rational.ZERO;
        for(int i=0;i<n;i++){
            var c=coeff(p.partialTime,i).add(coeff(p.flux,i+1).multiply(Rational.of(i+1))).subtract(coeff(p.production,i));
            if(c.signum()!=0){degree=i;coefficient=c;break;}
        }
        residualDegree=degree;residualCoefficient=coefficient;
        status=degree<0?Status.DECLARED_LOCAL_IDENTITY:Status.DECLARED_LOCAL_IDENTITY_FAILS;
        moments=new Moment[3];
        var a=p.left;var b=p.right;
        for(int k=0;k<moments.length;k++){
            Rational boundary=ipow(b,k).multiply(at(p.density,b)).multiply(p.rightVelocity)
                .subtract(ipow(a,k).multiply(at(p.density,a)).multiply(p.leftVelocity));
            Rational direct=integral(p.partialTime,k,a,b).add(boundary);
            Rational budget=integral(p.production,k,a,b).add(boundary)
                .subtract(ipow(b,k).multiply(at(p.flux,b))).add(ipow(a,k).multiply(at(p.flux,a)));
            if(k>0)budget=budget.add(integral(p.flux,k-1,a,b).multiply(Rational.of(k)));
            if(degree<0&&!direct.equals(budget))throw new IllegalStateException("declared moment identity did not commute");
            moments[k]=new Moment(integral(p.density,k,a,b),direct,budget);
        }
        centered=centered(moments,status);
    }
    private static Centered centered(Moment[] m,Status status){
        if(status!=Status.DECLARED_LOCAL_IDENTITY)
            return new Centered(CenteredStatus.LOCAL_IDENTITY_REQUIRED,null,null,null,null);
        var total=m[0].value();
        if(total.signum()<=0)return new Centered(CenteredStatus.POSITIVE_TOTAL_REQUIRED,null,null,null,null);
        var mean=m[1].value().divide(total);
        var second=m[2].value().divide(total);
        var totalRate=m[0].budgetRate();
        var meanRate=m[1].budgetRate().subtract(mean.multiply(totalRate)).divide(total);
        var secondRate=m[2].budgetRate().subtract(second.multiply(totalRate)).divide(total);
        return new Centered(CenteredStatus.DECLARED_CENTERED_TANGENT,mean,meanRate,second.subtract(mean.multiply(mean)),
            secondRate.subtract(mean.multiply(meanRate).multiply(Rational.of(2))));
    }
    /** Supplied positive d(old clock)/d(new clock) at the same snapshot. */
    public record ClockRequest(DeclaredWindowMomentBalance baseline,Rational rate) implements Serializable {
        public ClockRequest {
            if(baseline==null||!baseline.valid()||rate==null||rate.signum()<=0)
                throw new IllegalArgumentException("actual moment snapshot and declared positive clock rate required");
        }
        public boolean valid(){return baseline!=null&&baseline.valid()&&rate!=null&&rate.signum()>0;}
    }
    public static final class ClockComparison implements Serializable {
        private static final long serialVersionUID=1L;
        public final ClockRequest parents;
        public final DeclaredWindowMomentBalance transformed;
        public final String scope="DECLARED POINTWISE CLOCK CONVERSION; no source clock, time interval, or native hit";
        private ClockComparison(ClockRequest input){
            parents=input;
            var prev=input.baseline();var p=prev.parents;var f=input.rate();
            transformed=compute(rescale(p,f));
            if(prev.status!=transformed.status||prev.residualDegree!=transformed.residualDegree
                ||!prev.residualCoefficient.multiply(f).equals(transformed.residualCoefficient)
                ||prev.centered.status()!=transformed.centered.status())throw new IllegalStateException("clock changed local admission");
            for(int k=0;k<3;k++){
                var m=prev.moment(k);
                if(!new Moment(m.value(),m.directRate().multiply(f),m.budgetRate().multiply(f)).equals(transformed.moment(k)))
                    throw new IllegalStateException("declared clock scaling failed");
            }
            var c=prev.centered;
            if(c.status()==CenteredStatus.DECLARED_CENTERED_TANGENT
                && !new Centered(c.status(),c.mean(),c.meanRate().multiply(f),c.centeredSecond(),c.centeredSecondRate().multiply(f)).equals(transformed.centered))
                throw new IllegalStateException("declared clock scaling failed for normalized moments");
        }
        public boolean valid(){return parents.valid()&&transformed.valid();}
    }
    private static Request rescale(Request p,Rational f){
        return new Request(p.state,p.audit,p.left,p.right,p.leftVelocity.multiply(f),p.rightVelocity.multiply(f),
            p.density,scale(p.partialTime,f),scale(p.flux,f),scale(p.production,f));
    }
    private static Rational[] scale(Rational[] a,Rational factor){return Arrays.stream(a).map(x->x.multiply(factor)).toArray(Rational[]::new);}
    public static ClockComparison compareClock(ClockRequest p){
        if(p==null||!p.valid())throw new IllegalArgumentException("valid declared clock comparison required");
        return new ClockComparison(p);
    }
    /** The two transitions are on endpoint pairs, never on the full I3 state. */
    public record WindowStepRequest(ClockComparison clock,TransitionState oldClock,TransitionState newClock,
                                    boolean constantRateOnStep) implements Serializable {
        public WindowStepRequest {
            if(!admissible(clock,oldClock,newClock))throw new IllegalArgumentException("actual clock snapshot and registered endpoint transition pair required");
        }
        private static boolean admissible(ClockComparison c,TransitionState a,TransitionState b){
            if(c==null||!c.valid()||a==null||b==null||!a.isValid()||!b.isValid())return false;
            var region=c.parents.baseline().parents.state.name;
            return a.request.region.equals(region)&&b.request.region.equals(region)&&a.request.preState.dimension()==2
                &&b.request.preState.dimension()==2&&"NativeLocalDynamics.transition-apply".equals(a.identity.operationId)
                &&"NativeLocalDynamics.transition-apply".equals(b.identity.operationId);
        }
        public boolean valid(){return admissible(clock,oldClock,newClock);}
    }
    public static final class WindowStep implements Serializable {
        private static final long serialVersionUID=1L;
        public enum Status { ENDPOINT_UPDATE_ABSENT, INITIAL_WINDOW_MISMATCH, ENDPOINT_VELOCITIES_MISMATCH,
            POINTWISE_RATE_ONLY, STEP_PARAMETER_MISMATCH, WINDOW_COLLAPSES, DECLARED_ENDPOINT_STEPS_AGREE }
        public final WindowStepRequest parents;
        public final Status status;
        public final String scope="DECLARED AFFINE ENDPOINT PAIR; no I3 state projection, native clock or density evolution";
        private WindowStep(WindowStepRequest p){parents=p;status=evaluate(p);}
        private static Status evaluate(WindowStepRequest p){
            var a=p.oldClock();var b=p.newClock();
            if(a.postState==null||b.postState==null)return Status.ENDPOINT_UPDATE_ABSENT;
            var x=p.clock().parents.baseline().parents;var y=p.clock().transformed.parents;
            if(!pair(a.request.preState,x.left,x.right)||!pair(b.request.preState,y.left,y.right))return Status.INITIAL_WINDOW_MISMATCH;
            if(!pair(a.request.law.generator(),x.leftVelocity,x.rightVelocity)||!pair(b.request.law.generator(),y.leftVelocity,y.rightVelocity))
                return Status.ENDPOINT_VELOCITIES_MISMATCH;
            if(!p.constantRateOnStep())return Status.POINTWISE_RATE_ONLY;
            if(!a.request.parameter.equals(b.request.parameter.multiply(p.clock().parents.rate())))return Status.STEP_PARAMETER_MISMATCH;
            if(!a.postState.equals(b.postState))throw new IllegalStateException("declared endpoint translations failed the common-step identity");
            return a.postState.get(0).compareTo(a.postState.get(1))<0?Status.DECLARED_ENDPOINT_STEPS_AGREE:Status.WINDOW_COLLAPSES;
        }
        private static boolean pair(mathematics.linear.RationalVector v,Rational left,Rational right){
            return v!=null&&v.get(0).equals(left)&&v.get(1).equals(right);
        }
        public boolean valid(){return parents.valid()&&status==evaluate(parents);}
    }
    public static WindowStep compareWindowStep(WindowStepRequest p){
        if(p==null||!p.valid())throw new IllegalArgumentException("valid declared endpoint step comparison required");
        return new WindowStep(p);
    }
    /** Explicit affine clock-rate profile f(theta)=f(0)+slope*theta on a declared interval. */
    public record AffineClockStepRequest(ClockComparison clock,Rational slope,Rational duration) implements Serializable {
        public AffineClockStepRequest {
            if(!admissible(clock,slope,duration))throw new IllegalArgumentException("actual clock snapshot, exact slope and nonnegative duration required");
        }
        private static boolean admissible(ClockComparison c,Rational s,Rational d){return c!=null&&c.valid()&&s!=null&&d!=null&&d.signum()>=0;}
        public boolean valid(){return admissible(clock,slope,duration);}
    }
    public static final class AffineClockStep implements Serializable {
        private static final long serialVersionUID=1L;
        public enum Status { NONPOSITIVE_RATE, WINDOW_COLLAPSES, DECLARED_AFFINE_CLOCK_STEP }
        public final AffineClockStepRequest parents;
        public final Status status;
        public final Rational finalClockRate,integratedOldDuration,frozenOldDuration;
        public final Rational newLeft,newRight,defectLeft,defectRight;
        public final String scope="SUPPLIED AFFINE CLOCK-RATE PROFILE ON DECLARED ENDPOINT TRANSLATION; no source clock or evolving density";
        private AffineClockStep(AffineClockStepRequest p){
            parents=p;
            var f=p.clock().parents.rate();var d=p.duration();
            finalClockRate=f.add(p.slope().multiply(d));
            if(finalClockRate.signum()<=0){
                status=Status.NONPOSITIVE_RATE;
                integratedOldDuration=frozenOldDuration=newLeft=newRight=defectLeft=defectRight=null;
                return;
            }
            integratedOldDuration=f.add(finalClockRate).multiply(d).divide(Rational.of(2));
            frozenOldDuration=f.multiply(d);
            var baseline=p.clock().parents.baseline().parents;
            newLeft=baseline.left.add(baseline.leftVelocity.multiply(integratedOldDuration));
            newRight=baseline.right.add(baseline.rightVelocity.multiply(integratedOldDuration));
            var omitted=integratedOldDuration.subtract(frozenOldDuration);
            defectLeft=baseline.leftVelocity.multiply(omitted);defectRight=baseline.rightVelocity.multiply(omitted);
            status=newLeft.compareTo(newRight)<0?Status.DECLARED_AFFINE_CLOCK_STEP:Status.WINDOW_COLLAPSES;
        }
        public boolean valid(){return parents.valid();}
    }
    public static AffineClockStep affineClockStep(AffineClockStepRequest p){
        if(p==null||!p.valid())throw new IllegalArgumentException("valid declared affine clock-rate step required");
        return new AffineClockStep(p);
    }
    /** Scalar fields in a separately supplied density of measure m(t,x) dx. */
    public static final class WeightedRequest implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request scalar;
        private final Rational[] weight,weightTime;
        public WeightedRequest(Request scalar,Rational[] weight,Rational[] weightTime){
            this.scalar=scalar;this.weight=Request.copy(weight);this.weightTime=Request.copy(weightTime);
            if(!valid())throw new IllegalArgumentException("actual scalar snapshot and supplied spatial weight and tangent required");
        }
        public boolean valid(){return scalar!=null&&scalar.valid()&&Request.polynomial(weight)&&Request.polynomial(weightTime);}
    }
    public static final class Weighted implements Serializable {
        private static final long serialVersionUID=1L;
        public enum Status { NONPOSITIVE_MEASURE_WEIGHT, DECLARED_WEIGHTED_SNAPSHOT }
        public final WeightedRequest parents;
        public final Status status;
        public final DeclaredWindowMomentBalance weighted,frozenWeightTangent;
        public final String scope="DECLARED MEASURE WEIGHT AND TANGENT; no I3 measure, time conversion, or density trajectory";
        private Weighted(WeightedRequest p){
            parents=p;
            var s=p.scalar;var w=p.weight;
            if(at(w,s.left).signum()<=0||!ConstrainedEvolutionTheory.roots(w,s.left,s.right).isEmpty()){
                status=Status.NONPOSITIVE_MEASURE_WEIGHT;weighted=frozenWeightTangent=null;return;
            }
            status=Status.DECLARED_WEIGHTED_SNAPSHOT;
            var rho=product(w,s.density);var rhoDot=product(w,s.partialTime);
            var measureTangent=product(p.weightTime,s.density);
            var j=product(w,s.flux);var sigma=product(w,s.production);
            weighted=compute(new Request(s.state,s.audit,s.left,s.right,s.leftVelocity,s.rightVelocity,rho,add(rhoDot,measureTangent),j,sigma));
            frozenWeightTangent=compute(new Request(s.state,s.audit,s.left,s.right,s.leftVelocity,s.rightVelocity,rho,rhoDot,j,sigma));
            for(int k=0;k<3;k++){
                var a=weighted.moment(k);var b=frozenWeightTangent.moment(k);
                if(!a.value().equals(b.value())||!a.budgetRate().equals(b.budgetRate())
                    ||!a.directRate().subtract(b.directRate()).equals(integral(measureTangent,k,s.left,s.right)))
                    throw new IllegalStateException("exact product rule for the supplied measure weight failed");
            }
        }
        public boolean valid(){return parents.valid();}
    }
    private static Rational[] product(Rational[] a,Rational[] b){
        Rational[] p=new Rational[a.length+b.length-1];Arrays.fill(p,Rational.ZERO);
        for(int i=0;i<a.length;i++)for(int j=0;j<b.length;j++)p[i+j]=p[i+j].add(a[i].multiply(b[j]));
        return p;
    }
    private static Rational[] add(Rational[] a,Rational[] b){
        var p=new Rational[Math.max(a.length,b.length)];
        for(int i=0;i<p.length;i++)p[i]=coeff(a,i).add(coeff(b,i));
        return p;
    }
    public static Weighted computeWeighted(WeightedRequest p){
        if(p==null||!p.valid())throw new IllegalArgumentException("valid weighted snapshot required");
        return new Weighted(p);
    }
    public record WeightedClockRequest(Weighted baseline,Rational rate) implements Serializable {
        public WeightedClockRequest {
            if(!admissible(baseline,rate))throw new IllegalArgumentException("actual positive weighted snapshot and separately declared positive clock rate required");
        }
        private static boolean admissible(Weighted b,Rational f){return b!=null&&b.valid()&&b.weighted!=null&&f!=null&&f.signum()>0;}
        public boolean valid(){return admissible(baseline,rate);}
    }
    public static final class WeightedClockSquare implements Serializable {
        private static final long serialVersionUID=1L;
        public final WeightedClockRequest parents;
        public final Weighted clockThenWeight,clockWithUnscaledMeasureRate;
        public final ClockComparison weightThenClock;
        public final String scope="DECLARED MEASURE AND CLOCK COMPATIBILITY ONLY";
        private WeightedClockSquare(WeightedClockRequest r){
            parents=r;
            var p=r.baseline().parents;var f=r.rate();var scaled=rescale(p.scalar,f);
            clockThenWeight=computeWeighted(new WeightedRequest(scaled,p.weight,scale(p.weightTime,f)));
            clockWithUnscaledMeasureRate=computeWeighted(new WeightedRequest(scaled,p.weight,p.weightTime));
            weightThenClock=compareClock(new ClockRequest(r.baseline().weighted,f));
            var a=clockThenWeight.weighted;var b=weightThenClock.transformed;
            if(a.status!=b.status||a.residualDegree!=b.residualDegree||!a.residualCoefficient.equals(b.residualCoefficient)||!a.centered.equals(b.centered))
                throw new IllegalStateException("declared weight/clock residual square failed");
            for(int k=0;k<3;k++)if(!a.moment(k).equals(b.moment(k)))throw new IllegalStateException("declared weight/clock moment square failed");
        }
        public boolean valid(){return parents.valid()&&clockThenWeight.valid()&&weightThenClock.valid()&&clockWithUnscaledMeasureRate.valid();}
    }
    public static WeightedClockSquare compareWeightedClock(WeightedClockRequest r){
        if(r==null||!r.valid())throw new IllegalArgumentException("valid declared weighted-clock square required");
        return new WeightedClockSquare(r);
    }
    /** Fixed orientation-preserving coordinate change x' = a*x+b on the supplied window. */
    public record SpatialAffineRequest(Weighted baseline,Rational a,Rational b) implements Serializable {
        public SpatialAffineRequest {
            if(!admissible(baseline,a,b))throw new IllegalArgumentException("actual positive weighted snapshot and declared affine spatial chart required");
        }
        private static boolean admissible(Weighted w,Rational a,Rational b){return w!=null&&w.valid()&&w.weighted!=null&&a!=null&&a.signum()>0&&b!=null;}
        public boolean valid(){return admissible(baseline,a,b);}
    }
    public static final class SpatialAffineSquare implements Serializable {
        private static final long serialVersionUID=1L;
        public final SpatialAffineRequest parents;
        public final Weighted transformed;
        public final String scope="DECLARED FIXED AFFINE SPATIAL CHART CHANGE; no native frame or volume producer";
        private SpatialAffineSquare(SpatialAffineRequest r){
            parents=r;
            var w=r.baseline().parents;var p=w.scalar;var a=r.a();var b=r.b();var inv=Rational.ONE.divide(a);
            var l=b.negate().multiply(inv);
            var q=new Request(p.state,p.audit,a.multiply(p.left).add(b),a.multiply(p.right).add(b),
                a.multiply(p.leftVelocity),a.multiply(p.rightVelocity),substitute(p.density,l,inv),substitute(p.partialTime,l,inv),
                scale(substitute(p.flux,l,inv),a),substitute(p.production,l,inv));
            transformed=computeWeighted(new WeightedRequest(q,scale(substitute(w.weight,l,inv),inv),scale(substitute(w.weightTime,l,inv),inv)));
            var old=r.baseline().weighted;var next=transformed.weighted;
            if(next==null||old.status!=next.status||old.centered.status()!=next.centered.status())
                throw new IllegalStateException("declared affine spatial change altered balance admission");
            var factor=new Rational[][]{{Rational.ONE},{b,a},{b.multiply(b),Rational.of(2).multiply(a).multiply(b),a.multiply(a)}};
            for(int k=0;k<3;k++){
                var value=Rational.ZERO;var direct=Rational.ZERO;var budget=Rational.ZERO;
                for(int j=0;j<=k;j++){
                    var c=factor[k][j];var m=old.moment(j);
                    value=value.add(c.multiply(m.value()));direct=direct.add(c.multiply(m.directRate()));budget=budget.add(c.multiply(m.budgetRate()));
                }
                if(!new Moment(value,direct,budget).equals(next.moment(k)))throw new IllegalStateException("declared affine raw moment square failed");
            }
            var c=old.centered;var aa=a.multiply(a);
            if(c.status()==CenteredStatus.DECLARED_CENTERED_TANGENT&&!new Centered(c.status(),a.multiply(c.mean()).add(b),
                a.multiply(c.meanRate()),aa.multiply(c.centeredSecond()),aa.multiply(c.centeredSecondRate())).equals(next.centered))
                throw new IllegalStateException("declared affine normalized moment square failed");
        }
        public boolean valid(){return parents.valid()&&transformed.valid();}
    }
    private static Rational[] substitute(Rational[] p,Rational intercept,Rational slope){
        Rational[] out={p[p.length-1]};
        for(int i=p.length-2;i>=0;i--)out=add(product(out,new Rational[]{intercept,slope}),new Rational[]{p[i]});
        return out;
    }
    public static SpatialAffineSquare compareSpatialAffine(SpatialAffineRequest r){
        if(r==null||!r.valid())throw new IllegalArgumentException("valid declared spatial affine square required");
        return new SpatialAffineSquare(r);
    }
    /** Compares two independently declared objects in an explicitly supplied axis chart. */
    public record UniformMarginalRequest(Weighted window,OccupancySelectionTheory.UniformRefinement refinement,
                                         int axis,Rational origin) implements Serializable {
        public UniformMarginalRequest {
            if(!admissible(window,refinement,axis,origin))throw new IllegalArgumentException("positive weighted window, actual box refinement and declared axis origin required");
        }
        private static boolean admissible(Weighted w,OccupancySelectionTheory.UniformRefinement u,int i,Rational x){
            return w!=null&&w.valid()&&w.weighted!=null&&u!=null&&u.valid()&&i>=0&&i<u.dimension()&&x!=null;
        }
        public boolean valid(){return admissible(window,refinement,axis,origin);}
    }
    public static final class UniformMarginalComparison implements Serializable {
        private static final long serialVersionUID=1L;
        public enum Status { WINDOW_MISMATCH, RAW_MOMENT_MISMATCH, MOMENTS_MATCH_DENSITY_DIFFERS, STATIC_MARGINAL_MATCH }
        public final UniformMarginalRequest parents;
        public final Status status;
        public final Rational marginalDensity;
        public final String scope="DECLARED STATIC MARGINAL COMPARISON; no source ancestry, rate, or selector";
        private final Rational[] boxMoments;
        private UniformMarginalComparison(UniformMarginalRequest r){
            parents=r;
            var u=r.refinement();var w=r.window().weighted;var length=u.extent(r.axis());
            var l=r.origin();var h=l.add(length);var m=u.content;
            marginalDensity=m.divide(length);
            var center=l.add(h).divide(Rational.of(2));
            boxMoments=new Rational[]{m,m.multiply(center),u.pooledAxisMoment(r.axis()).add(m.multiply(center).multiply(center))};
            if(!l.equals(w.parents.left)||!h.equals(w.parents.right)){status=Status.WINDOW_MISMATCH;return;}
            for(int k=0;k<3;k++)if(!boxMoments[k].equals(w.moment(k).value())){status=Status.RAW_MOMENT_MISMATCH;return;}
            var p=w.parents.density;
            status=p[0].equals(marginalDensity)&&Arrays.stream(p).skip(1).allMatch(x->x.signum()==0)
                ?Status.STATIC_MARGINAL_MATCH:Status.MOMENTS_MATCH_DENSITY_DIFFERS;
        }
        public Rational boxMoment(int k){return boxMoments[k];}
        public boolean valid(){return parents.valid();}
    }
    public static UniformMarginalComparison compareUniformMarginal(UniformMarginalRequest r){
        if(r==null||!r.valid())throw new IllegalArgumentException("valid declared marginal comparison required");
        return new UniformMarginalComparison(r);
    }
    public Moment moment(int k){return moments[k];}
    public boolean valid(){return parents.valid();}
    public static DeclaredWindowMomentBalance compute(Request p){
        if(p==null||!p.valid())throw new IllegalArgumentException("valid declared window moment input required");
        return new DeclaredWindowMomentBalance(p);
    }
    private static Rational coeff(Rational[] p,int i){return i<p.length?p[i]:Rational.ZERO;}
    private static Rational at(Rational[] p,Rational x){
        Rational y=Rational.ZERO;
        for(int i=p.length-1;i>=0;i--)y=y.multiply(x).add(p[i]);
        return y;
    }
    private static Rational ipow(Rational x,int n){
        Rational y=Rational.ONE;
        for(int i=0;i<n;i++)y=y.multiply(x);
        return y;
    }
    private static Rational integral(Rational[] p,int k,Rational a,Rational b){
        Rational sum=Rational.ZERO;
        for(int i=0;i<p.length;i++){
            int exponent=i+k+1;
            sum=sum.add(p[i].multiply(ipow(b,exponent).subtract(ipow(a,exponent))).divide(Rational.of(exponent)));
        }
        return sum;
    }
}
