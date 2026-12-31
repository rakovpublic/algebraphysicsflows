package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Largest infinitesimal ambient Spin covariance that preserves the actual weak-only tensor as a projected tensor. */
public final class Session131A1WeakSpinStabilizer {
    private Session131A1WeakSpinStabilizer() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1WeakCliffordRestriction.Result parent;
        public final int bivectorDimension,commutatorRank,covariantDimension,weakDimension;
        public final String scope="ACTUAL_WEAK_SUBSPACE_PROJECTOR_AND_CLIFFORD_TENSOR; ambient infinitesimal covariance, not a physical gauge group";
        private final RationalComplex[][] projector;
        private Result(Session131A1WeakCliffordRestriction.Result p){
            parent=p;
            var c=p.parent.parent.parent.parents.clifford;
            var a=c.parent.parent;
            var w=new ArrayList<RationalComplex[]>();
            for(var f:Session89Local.witt(Session89Local.s105Full(a.sourceSpinor()),Session89Local.s105Full(a.targetSpinor()))){
                w.add(f);w.add(Session89Local.sigma(f));
            }
            var W=Qi.columns(w,10);
            weakDimension=Qi.rank(W);
            var q=Qi.zero(10,10);var e=new RationalComplex[10][];
            for(int i=0;i<10;i++)e[i]=Qi.unit(10,i);
            for(int i=0;i<10;i++)for(int j=0;j<10;j++)q[i][j]=Session89Local.q(e[i],e[j]);
            var wq=Qi.mul(Qi.transpose(W),q);
            projector=Qi.mul(W,Qi.mul(Session107Effective.inverse(Qi.mul(wq,W)),wq));
            need(Qi.equal(Qi.mul(projector,projector),projector)&&Qi.equal(Qi.mul(Qi.transpose(projector),q),Qi.mul(q,projector))
                    &&Session89Local.compact(projector),"actual compact-real orthogonal projector onto the weak four-space");
            var vs=new ArrayList<RationalComplex[]>();var ds=new ArrayList<RationalComplex[]>();
            for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
                var v=Qi.zero(10,10);
                for(int h=0;h<10;h++){
                    v[i][h]=Qi.of(2,0).multiply(q[j][h]);
                    v[j][h]=Qi.of(-2,0).multiply(q[i][h]);
                }
                vs.add(flat(v));ds.add(flat(Qi.commutator(v,projector)));
            }
            bivectorDimension=Qi.rank(Qi.columns(vs,100));
            commutatorRank=Qi.rank(Qi.columns(ds,100));
            covariantDimension=bivectorDimension-commutatorRank;
            need(c.vectorTensorRank==10&&bivectorDimension==45&&commutatorRank==weakDimension*(10-weakDimension),
                    "injective Clifford tensor makes preservation of the weak projector an exact covariance condition");
        }
        public boolean valid(){return parent.valid();}
        public RationalComplex[][] projector(){return Qi.copy(projector);}
    }
    private static RationalComplex[] flat(RationalComplex[][] x){
        var y=Qi.zeros(100);
        for(int i=0;i<10;i++)System.arraycopy(x[i],0,y,10*i,10);
        return y;
    }
    public static Result construct(Session131A1WeakCliffordRestriction.Result p){
        need(p!=null&&p.valid(),"actual weak Clifford restriction parent");return new Result(p);
    }
}
