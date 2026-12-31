package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Realize the full-Clifford family subspace in the actual generated S106 evaluators. */
public final class Session131A1GeneratedCliffordFamily {
    private Session131A1GeneratedCliffordFamily() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1WeakCliffordRestriction.Result clifford;
        public final Session106Generated.Result generated;
        public final Session106Couplings.Result couplings;
        public Request(Session131A1WeakCliffordRestriction.Result c,Session106Generated.Result g,Session106Couplings.Result y) {
            clifford=c;generated=g;couplings=y;need(valid(),"identical actual A1, scalar family and generated coefficient parents");
        }
        public boolean valid(){return clifford!=null&&generated!=null&&couplings!=null&&clifford.valid()&&generated.valid()&&couplings.valid()
                &&clifford.parent.parent.parent.parents.pair.parent==generated.parents.comparison
                &&clifford.parent.parent.parent.parents.scalar==couplings.parents.scalars
                &&generated.common==couplings.parents.family;}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final List<Rational> radicands;
        public final int familyDimension, splitGaugeDimension, weakGaugeDimension, fullCliffordFamilyDimension, actualEvaluationChecks;
        public final String scope="ACTUAL_GENERATED_COMMON_FAMILY_AND_S106_EVALUATORS; extra full Clifford covariance and a trivial action on the common factor are comparison premises, not physical family selection";
        private final List<RationalComplex[]> multipliers;
        private Result(Request p){
            parents=p;
            var bridge=p.clifford.parent.parent.parent;var audit=p.clifford.parent.parent;
            var coeff=p.couplings;var s=coeff.parents.scalars;var common=p.generated.common;
            familyDimension=common.dimension;
            var rs=new ArrayList<>(bridge.radicands);rs.addAll(common.parents.radicands());
            var k=Session94Field.fromRadicands(rs);var bf=Session94Field.fromRadicands(bridge.radicands);
            var cf=Session106Couplings.field(common);
            need(k.k<=6,"bounded join of actual Clifford and generated family coefficients");
            radicands=java.util.Arrays.stream(k.p).map(Rational::of).toList();
            var bs=bridge.pulledTensors();var masks=Session106Generated.masks();
            int nc=s.parent.parents.colour.action.dimension,n=s.parent.fundamental.dimension;
            int[] offsets={0,n,nc,n+nc};
            multipliers=new ArrayList<>();
            int all=0,weak=0,verified=0;
            need(coeff.tensors.size()==audit.cliffordNonzero,"one existing S106 evaluator for each verified Clifford-populated channel");
            var eval=common.evaluations();
            for(int z=0;z<coeff.tensors.size();z++){
                var t=coeff.tensors.get(z);var y=t.gaugeParent;
                int scalar=s.scalarPieces.indexOf(y.scalar);
                need(scalar>=0&&t.coefficients.symmetry!=Session106Couplings.Symmetry.ALTERNATING,"actual corresponding symmetric spinor channel");
                int first=s.parent.blocks.indexOf(y.first),second=s.parent.blocks.indexOf(y.second);
                var ii=indices(y.first,masks);var jj=indices(y.second,masks);
                var gauge=ExteriorModuleFamily.extendField(cf,k,t.gauge());
                RationalComplex[] multiplier=null;
                int wr=-1,wi=-1,wj=-1;
                for(int r=0;r<gauge.length;r++){
                    var b=bs.get(offsets[scalar]+r);
                    for(int i=0;i<ii.size();i++)for(int j=0;j<jj.size();j++){
                        var a=gauge[r][i*jj.size()+j];
                        if(multiplier==null&&!k.isZero(a)){
                            var entry=ExteriorModuleFamily.extendField(bf,k,new RationalComplex[][][]{{b[ii.get(i)][jj.get(j)]}})[0][0];
                            multiplier=k.div(entry,a);wr=r;wi=i;wj=j;
                        }
                    }
                }
                need(multiplier!=null&&!k.isZero(multiplier),"actual nonzero Clifford multiplier in this existing S106 gauge basis");
                for(int r=0;r<gauge.length;r++){
                    var b=ExteriorModuleFamily.extendField(bf,k,bs.get(offsets[scalar]+r));
                    for(int i=0;i<ii.size();i++)for(int j=0;j<jj.size();j++)need(k.eq(k.mul(gauge[r][i*jj.size()+j],multiplier),b[ii.get(i)][jj.get(j)]),
                            "exact Clifford coordinate in the actual evaluator gauge basis");
                }
                multipliers.add(multiplier.clone());
                all+=t.coefficients.basis().size();if(scalar>=2)weak+=t.coefficients.basis().size();
                var y0=k.zeroM(familyDimension,familyDimension);
                int col=familyDimension-1;y0[0][col]=multiplier.clone();y0[col][0]=multiplier.clone();
                var in1=column(k,ExteriorModuleFamily.extendField(cf,k,eval.get(first)),wi*familyDimension);
                var in2=column(k,ExteriorModuleFamily.extendField(cf,k,eval.get(second)),wj*familyDimension+col);
                var h=column(k,k.idM(gauge.length),wr);
                var got=coeff.evaluateOver(radicands,z,y0,in1,in2,h);
                need(k.eq(got,k.mul(multiplier,gauge[wr][wi*jj.size()+wj])),"actual ambient S106 evaluator agrees on the nonzero common symmetric family probe");
                verified++;
            }
            splitGaugeDimension=all;weakGaugeDimension=weak;actualEvaluationChecks=verified;
            fullCliffordFamilyDimension=Session106Couplings.coefficients(k,familyDimension,Session106Couplings.Symmetry.SYMMETRIC).basis().size();
        }
        public boolean valid(){return parents.valid();}
        public List<RationalComplex[]> coefficientScales(){return multipliers.stream().map(RationalComplex[]::clone).toList();}
        public List<RationalComplex[][][]> embedSymmetric(RationalComplex[][][] y){
            var k=Session94Field.fromRadicands(radicands);
            Session106Couplings.shape(k,y,familyDimension,familyDimension);
            need(k.eqM(y,Session106Couplings.transpose(y)),"the full Clifford channel has a common symmetric bilinear coefficient");
            return multipliers.stream().map(a->k.scaleM(y,a)).toList();
        }
    }
    private static List<Integer> indices(ExteriorModuleFamily.Block block,List<Integer> masks){
        var ids=new ArrayList<Integer>();
        for(int i=0;i<masks.size();i++)if(Integer.bitCount(masks.get(i)&7)==block.colourDegree
                &&Integer.bitCount(masks.get(i)>>3)==block.weakDegree)ids.add(i);
        need(ids.size()==block.dimension,"actual exterior sector index set");
        return ids;
    }
    private static RationalComplex[][][] column(Session94Field k,RationalComplex[][][] a,int j){
        var out=k.zeroM(a.length,1);
        for(int i=0;i<a.length;i++)out[i][0]=a[i][j].clone();
        return out;
    }
    public static Result construct(Request p){need(p!=null&&p.valid(),"actual generated Clifford family request");return new Result(p);}
}
