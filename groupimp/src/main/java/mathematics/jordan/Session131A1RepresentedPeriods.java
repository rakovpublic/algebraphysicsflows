package mathematics.jordan;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mathematics.linear.IntegerMatrix;
import mathematics.linear.IntegerSmithNormalForm;
import mathematics.numbers.Rational;
import static mathematics.jordan.Session107TensorLaws.need;

/** Same-parent A1 Spin and generated represented quotient: exact period/weight comparison. */
public final class Session131A1RepresentedPeriods {
    private Session131A1RepresentedPeriods() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1PhasePeriods.Result a1;
        public final Session131CompactWeightLattice.Result represented;
        public Request(Session131A1PhasePeriods.Result a,Session131CompactWeightLattice.Result r){
            a1=a;represented=r;need(valid(),"actual identical A1 module comparison of Spin pair and generated lift");
        }
        public boolean valid(){return a1!=null&&represented!=null&&a1.valid()&&represented.valid()
                &&a1.parent.parent==represented.parent.parent.generated().parents.comparison;}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final IntegerMatrix representedToA1Periods;
        public final int comparedWeights,comparedExteriorSectors;
        public final String scope="ACTUAL_SAME_PARENT_VECTOR_CUT_AND_GENERATED_REPRESENTED_LIFT; no native gauge or phase adoption";
        private Result(Request p){
            parents=p;
            var smith=new IntegerSmithNormalForm.Computation();
            var rotations=smith.multiply(p.a1.spinRotationPeriods,p.a1.firstVectorPeriods);
            var fixedFirst=new BigInteger[4][4];
            for(int j=0;j<4;j++){
                BigInteger sum=rotations.get(4,j);
                for(int i=0;i<4;i++){fixedFirst[i][j]=rotations.get(i,j);sum=sum.add(fixedFirst[i][j]);}
                need(sum.signum()==0,"actual first-vector Spin periods lie in the determinant-one torus");
            }
            var a1Four=new IntegerMatrix(fixedFirst);
            var representedFour=p.represented.determinantOnePeriodMap;
            representedToA1Periods=smith.solve(a1Four,representedFour);
            need(smith.decompose(representedToA1Periods).invariantFactors().equals(List.of(BigInteger.ONE,BigInteger.ONE,BigInteger.ONE,BigInteger.ONE)),
                    "exact change of basis of represented and A1 period lattices is unimodular");
            var transported=smith.multiply(rotations,representedToA1Periods);
            var fockWeights=new HashMap<List<Integer>,Map<List<BigInteger>,Integer>>();
            for(int mask=0;mask<32;mask++)if(Integer.bitCount(mask)%2==0){
                var weight=new ArrayList<BigInteger>();
                for(int j=0;j<4;j++){
                    var q=BigInteger.ZERO;
                    for(int i=0;i<5;i++)if((mask&(1<<i))!=0)q=q.add(transported.get(i,j));
                    weight.add(q); // The vacuum shift is zero on the fixed-first period lattice.
                }
                var tag=List.of(Integer.bitCount(mask&7),Integer.bitCount(mask>>3));
                count(fockWeights.computeIfAbsent(tag,key->new HashMap<>()),weight);
            }
            var actualWeights=new HashMap<List<Integer>,Map<List<BigInteger>,Integer>>();
            var cols=p.represented.fermionWeights;
            var lift=p.represented.parent.parent;
            int c=0;
            for(int sector:lift.fieldBlocks()){
                var block=lift.exterior().blocks.get(sector);
                var tag=List.of(block.colourDegree,block.weakDegree);
                var table=actualWeights.computeIfAbsent(tag,key->new HashMap<>());
                for(int b=0;b<block.dimension;b++,c++){
                    need(c<cols.columns(),"actual represented sector dimensions fit the original weight columns");
                    var weight=new ArrayList<BigInteger>();
                    for(int j=0;j<4;j++){
                        var q=Rational.ZERO;
                        for(int i=0;i<4;i++)q=q.add(Rational.of(cols.get(i,c)).multiply(p.represented.period(i,j)));
                        need(q.denominator().equals(BigInteger.ONE),"actual represented weights pair integrally with quotient periods");
                        weight.add(q.numerator());
                    }
                    count(table,weight);
                }
            }
            need(c==cols.columns()&&fockWeights.equals(actualWeights),"actual adapted spinor and generated lift have identical weight multisets in each exterior sector after the period map");
            comparedWeights=c;
            comparedExteriorSectors=actualWeights.size();
        }
        public boolean valid(){return parents.valid();}
    }
    private static void count(Map<List<BigInteger>,Integer> table,List<BigInteger> values){table.merge(List.copyOf(values),1,Integer::sum);}
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual same-parent period comparison");return new Result(q);}
}
