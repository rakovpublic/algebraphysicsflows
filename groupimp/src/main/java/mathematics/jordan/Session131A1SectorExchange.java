package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Compare two exact exchanges on the actual oriented sector modules, not simply the rays. */
public final class Session131A1SectorExchange {
    private Session131A1SectorExchange() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1ExchangeSquares.Result exchanges;
        public final Session89Local.LocalAction reverse;
        public Request(Session131A1ExchangeSquares.Result e,Session89Local.LocalAction r){
            exchanges=e;reverse=r;need(valid(),"same actual S89 address in opposite order");
        }
        public boolean valid(){
            if(exchanges==null||!exchanges.valid()||reverse==null||!reverse.valid())return false;
            var p=exchanges.parent;
            return p.complex==reverse.complex&&p.x==reverse.x&&p.y==reverse.y&&p.orientation!=reverse.orientation
                    &&Qi.equal(p.sourceSpinor(),reverse.targetSpinor())&&Qi.equal(p.targetSpinor(),reverse.sourceSpinor());
        }
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final int checkedSectors, nonscalarRelativeSectors;
        public final List<Integer> nonscalarSectorDimensions;
        public final String scope="ACTUAL_S89_SECTOR_COMPARISON_FOR_TWO_SPECIFIED_VECTOR_MAPS; no native marked orientation equivalence";
        private Result(Request q){
            parents=q;
            var p=q.exchanges.parent;var r=q.reverse;
            var a=Session89Local.edge(p.complex,p.x,p.y,p.orientation==1);
            var b=Session89Local.edge(r.complex,r.x,r.y,r.orientation==1);
            var ax=Session89Local.proj(a.a);var ay=Session89Local.proj(a.b);
            var bx=Session89Local.proj(b.a);var by=Session89Local.proj(b.b);
            var t=q.exchanges.oldExchange.spin();var u=q.exchanges.changedVectorExchange.spin();
            var it=Session107Effective.inverse(t);var iu=Session107Effective.inverse(u);
            var relative=Qi.mul(it,u);
            need(Qi.equal(Qi.mul(t,Qi.mul(p.chargeOperator(),it)),r.chargeOperator())
                    &&Qi.equal(Qi.mul(u,Qi.mul(p.chargeOperator(),iu)),r.chargeOperator()),"both exact exchanges preserve the oriented primitive charge operator");
            var before=actualBasis(p);var after=actualBasis(r);
            int rank=Session89Local.realRank(after);
            for(int k=0;k<2;k++){
                var s=k==0?t:u;var si=k==0?it:iu;
                var span=new ArrayList<>(after);
                for(var x:before)span.add(Qi.mul(s,Qi.mul(x,si)));
                need(Session89Local.realRank(span)==rank&&Session89Local.realRank(before)==rank,"actual cut action is conjugated by each exchange");
            }
            var ns=new ArrayList<Integer>();
            int checked=0;
            for(int i=0;i<3;i++)for(int j=0;j<3;j++){
                var src=Qi.mul(ax[i],ay[j]);var dst=Qi.mul(bx[i],by[j]);
                need(Qi.equal(Qi.mul(t,Qi.mul(src,it)),dst)&&Qi.equal(Qi.mul(u,Qi.mul(src,iu)),dst),"both exchanges match each actual joint Peirce cell");
                int d=Qi.rank(src);
                if(d==0)continue;
                checked++;
                var rp=Qi.mul(relative,src);
                var scalar=Qi.trace(rp).divide(Qi.of(Rational.of(d)));
                if(!Qi.equal(rp,Qi.scale(src,scalar)))ns.add(d);
            }
            checkedSectors=checked;nonscalarSectorDimensions=List.copyOf(ns);nonscalarRelativeSectors=ns.size();
        }
        public boolean valid(){return parents.valid();}
    }
    private static List<RationalComplex[][]> actualBasis(Session89Local.LocalAction p){
        var k=Session94Field.fromRadicands(p.action.radicands());
        var rs=new ArrayList<RationalComplex[][]>();
        for(var a:p.action.matrices())rs.add(Session107Operator.gaussian(k,a));
        return rs;
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual opposite-order exchange sector comparison");return new Result(q);}
}
