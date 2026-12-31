package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Match a computed existing gauge-singlet form line, not an adopted form, to the exchange test. */
public final class Session131A1SingletExchange {
    private Session131A1SingletExchange() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1ExchangeTensorComparison.Result exchange;
        public final ExteriorModuleFamily.SingletForms forms;
        public Request(Session131A1ExchangeTensorComparison.Result e,ExteriorModuleFamily.SingletForms f){
            exchange=e;forms=f;need(valid(),"identical actual exterior family for the A1 adapted pair and singlet forms");
        }
        public boolean valid(){return exchange!=null&&forms!=null&&exchange.valid()&&forms.valid()
                &&forms.parent==exchange.parents.tensors.parents.periods.parent.parent.parents.family;}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final int singletBasisSize,nativeRank;
        public final boolean normalizedRelativeFixesLine, normalizedRelativeFixesEveryVector;
        public final String scope="ACTUAL_EXISTING_GAUGE_SINGLET_TENSOR_LINE_ON_SAME_ADAPTED_A1_PARENT; no chosen nonzero coefficient or native exchange";
        private Result(Request p){
            parents=p;
            var cmp=p.exchange.parents.tensors.parents.periods.parent.parent;
            var k=Session94Field.fromRadicands(cmp.source.radicands());
            var f=Session94Field.fromRadicands(p.forms.singlets.radicands());
            var masks=Session106Generated.masks();
            var basis=p.forms.basis();singletBasisSize=basis.size();
            need(singletBasisSize==1&&p.forms.rankOneExists,"actual ordinary-vacuum rank-one singlet line");
            var inclusion=k.zeroM(masks.size(),p.forms.blocks.size());
            for(int j=0;j<p.forms.blocks.size();j++){
                var block=p.forms.blocks.get(j);int found=0;
                for(int i=0;i<masks.size();i++){
                    int mask=masks.get(i);
                    if(Integer.bitCount(mask&7)==block.colourDegree&&Integer.bitCount(mask>>3)==block.weakDegree){
                        inclusion[i][j]=k.one();found++;
                    }
                }
                need(found==1&&block.dimension==1,"actual singlet inclusion in the ordered exterior mask basis");
            }
            var nativeRestriction=k.mulM(Session106Couplings.transpose(inclusion),Session95Wedderburn.inv(k,cmp.intertwiner()));
            var source=ExteriorModuleFamily.extendField(f,k,basis.get(0));
            var form=k.mulM(Session106Couplings.transpose(nativeRestriction),k.mulM(source,nativeRestriction));
            nativeRank=k.rank(form);
            need(nativeRank==1&&sameLine(k,form,k.lift(p.exchange.parents.tensors.firstSquare())),"actual transported singlet tensor spans the tested endpoint-square line");
            var ex=p.exchange.parents.sectors.parents.exchanges;
            var raw=Qi.mul(Session107Effective.inverse(ex.oldExchange.spin()),ex.changedVectorExchange.spin());
            var r=k.lift(raw);
            var normalized=k.scaleM(k.mulM(Session106Couplings.transpose(r),k.mulM(form,r)),
                    k.of(Qi.of(mathematics.numbers.Rational.ONE.divide(p.exchange.relativeNormSquared))));
            normalizedRelativeFixesLine=sameLine(k,normalized,form);
            normalizedRelativeFixesEveryVector=k.eqM(normalized,form);
            need(normalizedRelativeFixesLine&&!normalizedRelativeFixesEveryVector&&k.eqM(normalized,k.scaleM(form,k.of(Qi.ONE.negate()))),
                    "actual existing singlet line is fixed but every nonzero coefficient changes sign");
        }
        public boolean valid(){return parents.valid();}
    }
    private static boolean sameLine(Session94Field k,RationalComplex[][][] a,RationalComplex[][][] b){
        for(int i=0;i<b.length;i++)for(int j=0;j<b[i].length;j++)if(!k.isZero(b[i][j])){
            var c=k.div(a[i][j],b[i][j]);return !k.isZero(c)&&k.eqM(a,k.scaleM(b,c));
        }
        return false;
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual same-family singlet exchange request");return new Result(q);}
}
