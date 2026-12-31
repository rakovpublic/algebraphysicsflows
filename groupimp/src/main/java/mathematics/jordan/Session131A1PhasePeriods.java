package mathematics.jordan;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.List;
import mathematics.linear.IntegerMatrix;
import mathematics.linear.IntegerSmithNormalForm;
import static mathematics.jordan.Session107TensorLaws.need;

/** Integral endpoint characters of the actual adapted A1 pair in the compact Spin cover. */
public final class Session131A1PhasePeriods {
    private Session131A1PhasePeriods() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session89Local.KrasnovPair parent;
        public final IntegerMatrix spinRotationPeriods, endpointCharacters, endpointSection;
        public final IntegerMatrix firstVectorPeriods, secondVectorPeriods, commonPhasePeriods, bothVectorPeriods;
        public final List<BigInteger> endpointInvariantFactors;
        public final BigInteger rayCentreComponents, firstVectorCentreComponents, secondVectorCentreComponents,
                commonPhaseCentreComponents, bothVectorCentreComponents;
        public final boolean commonPhaseNotIsomorphicToEitherSingleVectorCut;
        public final String scope="ACTUAL_ADAPTED_KRASNOV_PAIR_IN_COMPACT_SPIN_COVER; integrated endpoint phases without native phase or gauge adoption";
        private Result(Session89Local.KrasnovPair p){
            parent=p;
            // The parent checks vacuum and weak 2-wedge coordinates on the same actual pair.
            // A 2π turn lifts to −1 in each coordinate plane; their total parity controls closure.
            var periods=new BigInteger[5][5];
            for(int i=0;i<5;i++)for(int j=0;j<5;j++)
                periods[i][j]=i==4?(j==4?BigInteger.TWO:BigInteger.ONE.negate()):(i==j?BigInteger.ONE:BigInteger.ZERO);
            spinRotationPeriods=new IntegerMatrix(periods);
            var a=new BigInteger[2][5];
            var rel=new BigInteger[5];
            for(int j=0;j<5;j++){
                BigInteger total=BigInteger.ZERO;
                for(int i=0;i<5;i++)total=total.add(periods[i][j]);
                need(total.mod(BigInteger.TWO).signum()==0,"closed compact Spin torus period");
                a[0][j]=total.divide(BigInteger.TWO).negate();
                rel[j]=periods[3][j].add(periods[4][j]);
                a[1][j]=a[0][j].add(rel[j]);
            }
            endpointCharacters=new IntegerMatrix(a);
            var smith=new IntegerSmithNormalForm.Computation();
            var ds=smith.decompose(spinRotationPeriods).invariantFactors();
            need(ds.equals(List.of(BigInteger.ONE,BigInteger.ONE,BigInteger.ONE,BigInteger.ONE,BigInteger.TWO)),"rotations exhaust the index two even-sum lattice");
            endpointInvariantFactors=List.copyOf(smith.decompose(endpointCharacters).invariantFactors());
            need(endpointInvariantFactors.equals(List.of(BigInteger.ONE,BigInteger.ONE)),"actual endpoint character map is integrally onto");
            var id=new IntegerMatrix(new BigInteger[][]{{BigInteger.ONE,BigInteger.ZERO},{BigInteger.ZERO,BigInteger.ONE}});
            endpointSection=smith.solve(endpointCharacters,id);
            var sq=smith.multiply(endpointCharacters,endpointSection);
            for(int i=0;i<2;i++)for(int j=0;j<2;j++)need(sq.get(i,j).equals(id.get(i,j)),"exact integral phase section");
            firstVectorPeriods=smith.kernelMatrix(new IntegerMatrix(new BigInteger[][]{a[0]}));
            secondVectorPeriods=smith.kernelMatrix(new IntegerMatrix(new BigInteger[][]{a[1]}));
            commonPhasePeriods=smith.kernelMatrix(new IntegerMatrix(new BigInteger[][]{rel}));
            bothVectorPeriods=smith.kernelMatrix(endpointCharacters);
            // Central block scalars (α I_colour, β I_weak, z) in the pulled-back Spin double cover.
            var zero=BigInteger.ZERO;var one=BigInteger.ONE;var two=BigInteger.TWO;
            var nc=BigInteger.valueOf(p.commonAnnihilatorDimension);
            var nw=BigInteger.valueOf(p.firstAnnihilatorDimension-p.commonAnnihilatorDimension);
            var liftRow=new BigInteger[]{nc,nw,two.negate()};
            var firstPhase=new BigInteger[]{zero,zero,one.negate()};
            var secondPhase=new BigInteger[]{zero,nw,one.negate()};
            var relativePhase=new BigInteger[]{zero,nw,zero};
            rayCentreComponents=components(smith,liftRow);
            firstVectorCentreComponents=components(smith,liftRow,firstPhase);
            secondVectorCentreComponents=components(smith,liftRow,secondPhase);
            commonPhaseCentreComponents=components(smith,liftRow,relativePhase);
            bothVectorCentreComponents=components(smith,liftRow,firstPhase,secondPhase);
            commonPhaseNotIsomorphicToEitherSingleVectorCut=!commonPhaseCentreComponents.equals(firstVectorCentreComponents)
                    &&!commonPhaseCentreComponents.equals(secondVectorCentreComponents);
        }
        public boolean valid(){return parent.valid();}
    }
    private static BigInteger components(IntegerSmithNormalForm.Computation smith,BigInteger[]... equations){
        var out=BigInteger.ONE;
        for(var d:smith.decompose(new IntegerMatrix(equations)).invariantFactors())out=out.multiply(d);
        return out;
    }
    public static Result construct(Session89Local.KrasnovPair p){
        need(p!=null&&p.valid()&&p.firstAnnihilatorDimension==5&&p.secondAnnihilatorDimension==5
                &&p.commonAnnihilatorDimension==3&&p.cutEqualsOrderedStabilizer,"actual adapted vacuum/weak wedge pair");
        return new Result(p);
    }
}
