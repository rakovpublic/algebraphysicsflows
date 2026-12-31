package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session120SingularFermionDescent.*;

/** Exact operator information retained and lost by the actual finite Grassmann Hessian. */
public final class Session131WilsonActionVisibility {
    private Session131WilsonActionVisibility() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session122ConnectionWilson.Result parent;
        public final Session120SourceFermionAction.Result action;
        public final boolean oddInvisible, evenInvisible, gradingCompatibleRealStructure;
        public final String scope="ACTUAL_SUPPLIED_S122_ASSEMBLED_WILSON_AND_GRASSMANN_HESSIAN; no physical action or irrelevance of invisible operators";
        private final RationalComplex[][] oddHessian,evenHessian,visibleOperator,invisibleOperator;
        private Result(Session122ConnectionWilson.Result p){
            parent=p;
            action=Session120SourceFermionAction.construct(p.wilson);
            var g=p.metric();var gi=Session107Effective.inverse(g);
            var j=real(action);var ji=Session107Effective.inverse(j);
            var gamma=p.grading();
            var d=p.operator();var k=p.kinetic();
            var l=Qi.scale(p.laplacian(),p.parents.wilsonWeight);
            int s=p.wilson.realSquare;
            var left=Qi.mul(Qi.adjoint(j),g);
            var td=tau(d,g,gi,j,ji,s);
            var tk=tau(k,g,gi,j,ji,s);
            var tl=tau(l,g,gi,j,ji,s);
            need(Qi.equal(tau(td,g,gi,j,ji,s),d),"actual weighted transpose involution on the assembled operator");
            need(Qi.equal(Qi.mul(left,d),full(action,0))&&Qi.equal(Qi.mul(left,td),Qi.transpose(full(action,0))),"actual raw form and transpose factorization");
            need(Qi.equal(tk,Qi.scale(Qi.mul(j,Qi.mul(Qi.conj(k),ji)),Qi.of(-s,0)))
                    &&Qi.equal(tl,Qi.scale(Qi.mul(j,Qi.mul(Qi.conj(l),ji)),Qi.of(s,0))),"actual odd skew/even self-adjoint identities in the supplied metric");
            var jGamma=Qi.mul(j,Qi.conj(gamma));var gammaJ=Qi.mul(gamma,j);
            gradingCompatibleRealStructure=Qi.equal(jGamma,gammaJ)||Qi.isZero(Qi.add(jGamma,gammaJ));
            if(gradingCompatibleRealStructure) need(Qi.isZero(Qi.add(Qi.mul(gamma,tk),Qi.mul(tk,gamma)))&&Qi.isZero(Qi.commutator(gamma,tl)),"transpose involution preserves the actual grading of operators");
            var alpha=p.wilson.normalization;
            oddHessian=Qi.scale(Qi.mul(left,Qi.sub(k,tk)),alpha);
            evenHessian=Qi.scale(Qi.mul(left,Qi.sub(l,tl)),alpha);
            oddInvisible=Qi.isZero(oddHessian);evenInvisible=Qi.isZero(evenHessian);
            need(Qi.equal(Qi.add(oddHessian,evenHessian),full(action,1)),"actual finite Grassmann Hessian is the sum of checked links' contributions");
            var half=mathematics.numbers.Rational.of(1,2);
            visibleOperator=Qi.scale(Qi.sub(d,td),half);
            invisibleOperator=Qi.scale(Qi.add(d,td),half);
            need(Qi.equal(tau(visibleOperator,g,gi,j,ji,s),Qi.scale(visibleOperator,Qi.ONE.negate()))
                    &&Qi.equal(tau(invisibleOperator,g,gi,j,ji,s),invisibleOperator),"exact plus/minus transpose decomposition independent of normalization");
        }
        public boolean valid(){return parent.valid()&&action.valid();}
        public RationalComplex[][] oddHessian(){return Qi.copy(oddHessian);}
        public RationalComplex[][] evenHessian(){return Qi.copy(evenHessian);}
        public RationalComplex[][] visibleOperator(){return Qi.copy(visibleOperator);}
        public RationalComplex[][] invisibleOperator(){return Qi.copy(invisibleOperator);}
    }
    private static RationalComplex[][] tau(RationalComplex[][] d,RationalComplex[][] g,RationalComplex[][] gi,
            RationalComplex[][] j,RationalComplex[][] ji,int square){
        var sharp=Qi.mul(gi,Qi.mul(Qi.adjoint(d),g));
        return Qi.scale(Qi.mul(j,Qi.mul(Qi.conj(sharp),ji)),Qi.of(square,0));
    }
    public static Result construct(Session122ConnectionWilson.Result q){need(q!=null&&q.valid(),"actual supplied assembled S122 parent");return new Result(q);}
}
