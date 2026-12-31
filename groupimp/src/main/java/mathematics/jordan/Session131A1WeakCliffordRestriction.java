package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact test of the weak-only restriction versus the unbroken full Spin covariance premise. */
public final class Session131A1WeakCliffordRestriction {
    private Session131A1WeakCliffordRestriction() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1CliffordChannelRelations.Result parent;
        public final int weakGaugeDimension,colourGaugeDimension,weakOnlyFullSpinDimension,explicitMixedDefects;
        public final boolean twoExchangesAgreeOnWeakTensors;
        public final String scope="ACTUAL_EXISTING_FULL_SCALAR_SPLITTING; weak truncation is a comparison, not native selection or a vacuum";
        private Result(Session131A1CliffordChannelRelations.Result p){
            parent=p;
            var audit=p.parent;var bridge=audit.parent;
            int weak=0,colour=0;
            for(var c:audit.channels)if(c.scalarPiece()>=2)weak+=c.allowedDimension();else colour+=c.allowedDimension();
            weakGaugeDimension=weak;colourGaugeDimension=colour;
            need(p.fullSpinDimension==1&&colour>0&&audit.allowedMissingFromClifford==0,
                    "unique full Spin line has a nonzero actual colour component");
            weakOnlyFullSpinDimension=0;
            var f=bridge.parents.scalar.parent;
            int nc=f.parents.colour.action.dimension,nw=f.parents.weak.action.dimension,n=nc+nw;
            var k=Session94Field.fromRadicands(bridge.radicands);
            var l=bridge.pulledTensors();
            var q=bridge.parents.clifford.parent;
            var relative=Qi.mul(Session107Effective.inverse(q.oldExchange.spin()),q.changedVectorExchange.spin());
            var t=bridge.parents.pair.parent.intertwiner();var m=bridge.scalarToNative();
            var ti=Session95Wedderburn.inv(k,t);var mi=Session95Wedderburn.inv(k,m);
            var rel=k.mulM(ti,k.mulM(k.lift(relative),t));
            var rt=Session106Couplings.transpose(rel);
            var rnorm=k.of(Qi.of(q.changedVectorExchange.normSquared.divide(q.oldExchange.normSquared)));
            boolean agree=true;
            var restricted=new java.util.ArrayList<RationalComplex[][][]>();
            for(int i=0;i<2*n;i++){
                var b=l.get(i);boolean isWeak=i%n>=nc;
                if(isWeak)agree&=k.eqM(k.mulM(rt,k.mulM(b,rel)),k.scaleM(b,rnorm));
                restricted.add(isWeak?b:k.zeroM(16,16));
            }
            twoExchangesAgreeOnWeakTensors=agree;
            need(agree,"actual two exchanges give equal weak-scalar Clifford pullbacks");
            // One actual compact colour/weak mixing bivector witnesses failure after deleting colour components.
            var x=Session89Local.s105Full(q.parent.sourceSpinor());var y=Session89Local.s105Full(q.parent.targetSpinor());
            var c=Session86Base.cap(Session88Clifford.Lof(x),Session88Clifford.Lof(y)).vecs().get(0);
            var w=Session89Local.witt(x,y)[0];
            var u=Qi.sub(c,Session89Local.sigma(c));var v=Qi.sub(w,Session89Local.sigma(w));
            need(Qi.isZero(Session89Local.q(u,v)),"actual orthogonal compact colour and weak axes");
            var sp=Session89Local.even(Qi.commutator(Session89Local.gamma32(u),Session89Local.gamma32(v)));
            var ve=Qi.zero(10,10);
            for(int j=0;j<10;j++){
                var e=Qi.unit(10,j);
                var a=Session89Local.q(v,e).multiply(Qi.of(2,0));var b=Session89Local.q(u,e).multiply(Qi.of(-2,0));
                for(int i=0;i<10;i++)ve[i][j]=u[i].multiply(a).add(v[i].multiply(b));
            }
            var sx=k.mulM(ti,k.mulM(k.lift(sp),t));var vx=k.mulM(mi,k.mulM(k.lift(ve),m));
            var st=Session106Couplings.transpose(sx);
            int defects=0;
            for(int i=0;i<2*n;i++){
                need(k.isZeroM(defect(k,sx,st,vx,l,i)),"same mixed generator preserves the actual full tensor");
                if(!k.isZeroM(defect(k,sx,st,vx,restricted,i)))defects++;
            }
            explicitMixedDefects=defects;
            need(defects>0,"actual compact mixed-generator defect after weak-only truncation");
        }
        public boolean valid(){return parent.valid();}
    }
    private static RationalComplex[][][] defect(Session94Field k,RationalComplex[][][] a,RationalComplex[][][] at,RationalComplex[][][] v,
            java.util.List<RationalComplex[][][]> b,int i){
        var d=k.addM(k.mulM(at,b.get(i)),k.mulM(b.get(i),a));
        for(int j=0;j<b.size();j++)if(!k.isZero(v[j][i]))d=k.addM(d,k.scaleM(b.get(j),v[j][i]));
        return d;
    }
    public static Result construct(Session131A1CliffordChannelRelations.Result p){
        need(p!=null&&p.valid(),"actual full Clifford relation and scalar splitting parent");return new Result(p);
    }
}
