package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session89Local.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Ambient weak-projector covariance with an explicitly supplied, fixed nonzero weak vector. */
public final class Session131A1WeakVectorStabilizer {
    private Session131A1WeakVectorStabilizer() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1WeakSpinComponents.Result parent;
        private final RationalComplex[] h;
        public Request(Session131A1WeakSpinComponents.Result p,RationalComplex[] v){
            need(p!=null&&p.valid()&&v!=null&&v.length==10,"actual weak projector and supplied compact vector");
            parent=p;h=v.clone();
            need(!Qi.isZero(h)&&Qi.equal(h,sigma(h))&&Qi.equal(h,Qi.apply(p.parent.projector(),h)),"nonzero sigma-fixed vector in the actual weak subspace");
        }
        public boolean valid(){return parent.valid();}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final int jointConstraintRank, fixedVectorCovarianceDimension;
        public final Session131A1WeakSpinComponents.Witness disconnectedFixedVectorLift;
        public final String scope="SUPPLIED_WEAK_VECTOR_WITH_AMBIENT_PROJECTOR_COVARIANCE; no physical vacuum or gauge selection";
        private Result(Request r){
            parents=r;var P=r.parent.parent.projector();var v=r.h;
            var basis=new RationalComplex[10][];for(int i=0;i<10;i++)basis[i]=Qi.unit(10,i);
            var hv=Qi.zeros(10);for(int j=0;j<10;j++)hv[j]=q(v,basis[j]).divide(q(v,v));
            var L=Qi.zero(10,10);for(int i=0;i<10;i++)for(int j=0;j<10;j++)L[i][j]=v[i].multiply(hv[j]);
            var rest=Qi.sub(P,L);
            need(Qi.equal(Qi.mul(rest,rest),rest)&&Qi.isZero(Qi.apply(rest,v)),"the actual 3-dimensional weak orthogonal complement projector");
            var constraints=new ArrayList<RationalComplex[]>();
            for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
                var X=Qi.zero(10,10);
                for(int t=0;t<10;t++){X[i][t]=q(basis[j],basis[t]);X[j][t]=q(basis[i],basis[t]).negate();}
                var D=Qi.commutator(X,P);var d=Qi.zeros(110);
                for(int a=0;a<10;a++)System.arraycopy(D[a],0,d,a*10,10);
                System.arraycopy(Qi.apply(X,v),0,d,100,10);constraints.add(d);
            }
            jointConstraintRank=Qi.rank(Qi.columns(constraints,110));
            fixedVectorCovarianceDimension=45-jointConstraintRank;
            need(jointConstraintRank==27,"fixing a nonzero weak vector removes exactly three infinitesimal weak rotations");
            var w=Session131A1WeakSpinComponents.compactAxes(rest,3).get(0);
            var c=Session131A1WeakSpinComponents.compactAxes(Qi.sub(Qi.identity(10),P),6);
            var axes=List.of(w,c.get(0),c.get(1),c.get(2));
            for(var a:axes)need(Qi.isZero(q(a,v)),"each factor of the disconnected witness fixes the supplied vector");
            var tensor=r.parent.parent.parent.parent.parent.parent.parents.clifford;
            disconnectedFixedVectorLift=Session131A1WeakSpinComponents.witness(P,tensor,axes,1,3);
            need(disconnectedFixedVectorLift.normalizedSpinSquare()==1,"order-two disconnected lift still fixes the supplied vector");
        }
        public boolean valid(){return parents.valid();}
    }
    public static Result construct(Request r){need(r!=null&&r.valid(),"actual supplied weak vector request");return new Result(r);}
}
