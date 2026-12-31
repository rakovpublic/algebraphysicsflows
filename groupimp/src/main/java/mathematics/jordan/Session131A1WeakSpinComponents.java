package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session89Local.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Disconnected ambient compact Spin covariance of the actual projected Clifford tensor. */
public final class Session131A1WeakSpinComponents {
    private Session131A1WeakSpinComponents() {}
    public record Witness(int weakReversed,int colourReversed,int normalizedSpinSquare) implements Serializable {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1WeakSpinStabilizer.Result parent;
        public final Witness orderFour,orderTwo;
        public final int componentCount=2;
        public final String scope="AMBIENT_CLIFFORD_COVARIANCE_OF_ACTUAL_WEAK_PROJECTION; not a physical gauge group or native vacuum";
        private Result(Session131A1WeakSpinStabilizer.Result p){
            parent=p;
            var P=p.projector();var Q=Qi.sub(Qi.identity(10),P);
            var w=compactAxes(P,4);var c=compactAxes(Q,6);
            var tensor=p.parent.parent.parent.parent.parents.clifford;
            orderFour=witness(P,tensor,List.of(w.get(0),c.get(0)),1,1);
            orderTwo=witness(P,tensor,List.of(w.get(0),c.get(0),c.get(1),c.get(2)),1,3);
            need(orderFour.normalizedSpinSquare()==-1&&orderTwo.normalizedSpinSquare()==1,"both lift orders in the off-identity component");
        }
        public boolean valid(){return parent.valid();}
    }
    static List<RationalComplex[]> compactAxes(RationalComplex[][] projector,int dim){
        var out=new ArrayList<RationalComplex[]>();
        for(int j=0;j<5;j++){
            var e=Qi.unit(10,j);var f=sigma(e);
            for(var v:List.of(Qi.scale(Qi.add(e,f),Qi.I),Qi.sub(e,f))){
                var u=Qi.apply(projector,v);
                for(var a:out)u=Qi.sub(u,Qi.scale(a,q(a,u).divide(q(a,a))));
                if(!Qi.isZero(u)){
                    need(Qi.equal(sigma(u),Qi.scale(u,Qi.ONE.negate()))&&re(q(u,u)).signum()<0,
                            "actual negative definite compact axis (i times the sigma-fixed real form)");
                    out.add(u);
                }
            }
        }
        need(out.size()==dim,"actual complementary compact-real dimensions");
        return out;
    }
    static Witness witness(RationalComplex[][] P,Session131A1CliffordTensorExchange.Result tensor,List<RationalComplex[]> axes,int w,int c){
        var R=Qi.identity(10);var full=Qi.identity(32);var norm=Rational.ONE;
        for(var a:axes){R=Qi.mul(R,refl(a));full=Qi.mul(full,gamma32(a));norm=norm.multiply(re(q(a,a)).divide(Rational.of(-2)));}
        var D=Qi.sub(R,Qi.identity(10));
        need(compact(R)&&Qi.equal(Qi.mul(R,R),Qi.identity(10))&&Qi.isZero(Qi.commutator(R,P)),"actual compact involution in the tensor stabilizer");
        need(Qi.rank(Qi.mul(D,P))==w&&Qi.rank(Qi.mul(D,Qi.sub(Qi.identity(10),P)))==c&&w%2==1&&c%2==1,
                "negative determinant on each actual projector summand");
        var S=even(full);var id=Qi.identity(NP);var square=Qi.mul(S,S);
        need(Qi.equal(Qi.mul(Qi.adjoint(S),S),Qi.scale(id,norm)),"positive rescaling for the Clifford Spin lift");
        int sign=Qi.equal(square,Qi.scale(id,norm))?1:-1;
        need(Qi.equal(square,Qi.scale(id,sign==1?norm:norm.negate())),"exact normalized central square");
        for(int j=0;j<10;j++){
            var e=Qi.unit(10,j);var b=tensor.tensor(Qi.apply(P,e));
            var expected=tensor.tensor(Qi.apply(P,Qi.apply(R,e)));
            need(Qi.equal(Qi.mul(Qi.transpose(S),Qi.mul(b,S)),Qi.scale(expected,norm)),"actual projected Clifford-tensor pullback");
        }
        return new Witness(w,c,sign);
    }
    public static Result construct(Session131A1WeakSpinStabilizer.Result p){need(p!=null&&p.valid(),"actual weak-projector covariance parent");return new Result(p);}
}
