package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Additional actual Clifford-generator covariance ties the independently gauge-allowed channels. */
public final class Session131A1CliffordChannelRelations {
    private Session131A1CliffordChannelRelations() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1CliffordChannelAudit.Result parent;
        public final int gaugeVariables, extraRank, fullSpinDimension, fullTensorChecks;
        public final List<String> rankWitnesses;
        public final String scope="ACTUAL_COMPLEXIFIED_CLIFFORD_GENERATORS_AND_GAUGE_HOM; full Spin covariance is an additional premise, not a native coupling law";
        private Result(Session131A1CliffordChannelAudit.Result p){
            parent=p;
            gaugeVariables=p.gaugeTensorDimension;
            need(gaugeVariables==p.cliffordNonzero&&p.allowedMissingFromClifford==0
                    &&p.channels.stream().allMatch(c->c.allowedDimension()<=1),"one nonzero Clifford direction in every allowed gauge Hom line");
            var bridge=p.parent;var pieces=p.nonzeroPieces();
            var k=Session94Field.fromRadicands(bridge.radicands);
            var t=bridge.parents.pair.parent.intertwiner();var ti=Session95Wedderburn.inv(k,t);
            var m=bridge.scalarToNative();var mi=Session95Wedderburn.inv(k,m);
            var scalars=new RationalComplex[10][];
            var gamma=new RationalComplex[10][][];
            var bs=new ArrayList<RationalComplex[][]>();
            for(int i=0;i<10;i++){
                scalars[i]=Qi.unit(10,i);gamma[i]=Session89Local.gamma32(scalars[i]);
                bs.add(bridge.parents.clifford.tensor(scalars[i]));
            }
            var span=new ArrayList<RationalComplex[]>();var witness=new ArrayList<String>();
            var echelon=new Session94Kato.Ech(k);
            int checks=0;
            for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
                var a=Session89Local.even(Qi.commutator(gamma[i],gamma[j]));
                var v=Qi.zero(10,10);
                for(int r=0;r<10;r++){
                    v[i][r]=Qi.of(2,0).multiply(Session89Local.q(scalars[j],scalars[r]));
                    v[j][r]=Qi.of(-2,0).multiply(Session89Local.q(scalars[i],scalars[r]));
                }
                var vv=Qi.zeros(100);for(int r=0;r<10;r++)System.arraycopy(v[r],0,vv,10*r,10);span.add(vv);
                var at=Qi.transpose(a);
                for(int s=0;s<10;s++){
                    var b=bs.get(s);var defect=Qi.add(Qi.mul(at,b),Qi.mul(b,a));
                    for(int r=0;r<10;r++)if(!Qi.isZero(v[r][s]))defect=Qi.add(defect,Qi.scale(bs.get(r),v[r][s]));
                    need(Qi.isZero(defect),"all actual Clifford generators preserve the full Clifford tensor");
                    checks++;
                }
                if(echelon.dim()==gaugeVariables-1)continue;
                int prior=echelon.dim();
                var ax=k.mulM(ti,k.mulM(k.lift(a),t));
                var axT=Session106Couplings.transpose(ax);
                var vx=k.mulM(mi,k.mulM(k.lift(v),m));
                for(int s=0;s<10&&echelon.dim()<gaugeVariables-1;s++){
                    var residuals=new ArrayList<RationalComplex[][][]>();
                    for(var w:pieces){
                        var b=w.get(s);var d=k.addM(k.mulM(axT,b),k.mulM(b,ax));
                        for(int r=0;r<10;r++)if(!k.isZero(vx[r][s]))d=k.addM(d,k.scaleM(w.get(r),vx[r][s]));
                        residuals.add(d);
                    }
                    for(int u=0;u<16;u++)for(int w=0;w<16;w++){
                        var row=new RationalComplex[gaugeVariables][];var sum=k.zero();
                        for(int h=0;h<gaugeVariables;h++){row[h]=residuals.get(h)[u][w];sum=k.add(sum,row[h]);}
                        need(k.isZero(sum),"the full Clifford coefficients solve the extra constraints in the actual channel coordinates");
                        echelon.add(row);
                    }
                }
                if(echelon.dim()>prior)witness.add(i+":"+j+" +"+(echelon.dim()-prior));
            }
            need(Qi.rank(Qi.columns(span,100))==45,"tested bivectors span the full actual complexified vector action");
            fullTensorChecks=checks;extraRank=echelon.dim();fullSpinDimension=gaugeVariables-extraRank;
            rankWitnesses=List.copyOf(witness);
            need(fullSpinDimension==1,"full Clifford covariance reduces the actual split-channel tensor space to its full Clifford line");
        }
        public boolean valid(){return parent.valid();}
    }
    public static Result construct(Session131A1CliffordChannelAudit.Result p){
        need(p!=null&&p.valid(),"actual same-parent Clifford channel audit");return new Result(p);
    }
}
