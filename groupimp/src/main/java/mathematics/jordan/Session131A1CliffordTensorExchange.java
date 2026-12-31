package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session89Local.*;

/** Actual Clifford vector tensor and its covariance for the two supplied A1 exchanges. */
public final class Session131A1CliffordTensorExchange {
    private Session131A1CliffordTensorExchange() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1ExchangeSquares.Result parent;
        public final int vectorTensorRank, checkedCovarianceSquares, relativeFixedDimension, relativeWeakFixedDimension,
                relativeColourFixedDimension, relativeColourNegatedDimension;
        public final String scope="ACTUAL_S89_CLIFFORD_TENSOR_AND_SUPPLIED_EXCHANGES; weak/colour directions are not a physical scalar selection";
        private final List<RationalComplex[][]> tensorGenerators;
        private final RationalComplex[][] relativeVector;
        private Result(Session131A1ExchangeSquares.Result p){
            parent=p;
            List<RationalComplex[]> spinors=new ArrayList<>();
            for(int i=0;i<NP;i++)spinors.add(s105Full(Qi.unit(NP,i)));
            tensorGenerators=new ArrayList<>();
            var flattened=new ArrayList<RationalComplex[]>();
            for(int i=0;i<10;i++){
                var g=gamma32(Qi.unit(10,i));
                var b=Qi.zero(NP,NP);
                for(int j=0;j<NP;j++){
                    var acted=Qi.apply(g,spinors.get(j));
                    for(int k=0;k<NP;k++)b[k][j]=s105Pair(spinors.get(k),acted);
                }
                need(Qi.equal(b,Qi.transpose(b)),"actual symmetric Clifford vector channel on S+");
                var flat=Qi.zeros(NP*NP);
                for(int a=0;a<NP;a++)System.arraycopy(b[a],0,flat,a*NP,NP);
                tensorGenerators.add(b);flattened.add(flat);
            }
            vectorTensorRank=Qi.rank(Qi.columns(flattened,NP*NP));
            need(vectorTensorRank==10,"Clifford vector channel is injective on the actual ten-space");
            int count=0;
            for(var e:List.of(p.oldExchange,p.changedVectorExchange)){
                var s=e.spin();var inv=Session107Effective.inverse(e.vector());
                for(int j=0;j<10;j++){
                    var left=Qi.mul(Qi.transpose(s),Qi.mul(tensorGenerators.get(j),s));
                    var expected=Qi.scale(tensor(Qi.apply(inv,Qi.unit(10,j))),e.normSquared);
                    need(Qi.equal(left,expected),"actual normalized spin pullback matches the inverse vector action on the Clifford tensor");
                    count++;
                }
            }
            checkedCovarianceSquares=count;
            relativeVector=Qi.mul(Session107Effective.inverse(p.oldExchange.vector()),p.changedVectorExchange.vector());
            var delta=Qi.sub(relativeVector,Qi.identity(10));
            relativeFixedDimension=10-Qi.rank(delta);
            var x=p.parent.sourceSpinor();var y=p.parent.targetSpinor();
            var weak=new ArrayList<RationalComplex[]>();
            for(var f:witt(s105Full(x),s105Full(y))){weak.add(f);weak.add(sigma(f));}
            var colour=new ArrayList<RationalComplex[]>();
            for(var f:Session86Base.cap(Session88Clifford.Lof(s105Full(x)),Session88Clifford.Lof(s105Full(y))).vecs()){
                colour.add(f);colour.add(sigma(f));
            }
            var w=Qi.columns(weak,10);var c=Qi.columns(colour,10);
            need(Qi.rank(w)==4&&Qi.rank(c)==6,"actual adapted weak and colour vector spaces");
            need(Qi.rank(Qi.mul(relativeVector,c))==6&&sameSp(image(relativeVector,Session86Base.span(10,colour)),Session86Base.span(10,colour)),"relative vector map preserves actual colour space");
            relativeWeakFixedDimension=4-Qi.rank(Qi.mul(delta,w));
            relativeColourFixedDimension=6-Qi.rank(Qi.mul(delta,c));
            relativeColourNegatedDimension=6-Qi.rank(Qi.mul(Qi.add(relativeVector,Qi.identity(10)),c));
            need(relativeFixedDimension==relativeWeakFixedDimension+relativeColourFixedDimension
                    &&relativeColourFixedDimension+relativeColourNegatedDimension==6,"exact adapted splitting of the relative fixed and negated directions");
        }
        public boolean valid(){return parent.valid();}
        public RationalComplex[][] tensor(RationalComplex[] v){
            need(v!=null&&v.length==10,"actual vector coordinates in the Clifford channel");
            var b=Qi.zero(NP,NP);
            for(int i=0;i<10;i++)if(!Qi.isZero(v[i]))b=Qi.add(b,Qi.scale(tensorGenerators.get(i),v[i]));
            return b;
        }
        public RationalComplex[][] relativeVector(){return Qi.copy(relativeVector);}
    }
    public static Result construct(Session131A1ExchangeSquares.Result p){
        need(p!=null&&p.valid(),"actual paired A1 exchanges");return new Result(p);
    }
}
