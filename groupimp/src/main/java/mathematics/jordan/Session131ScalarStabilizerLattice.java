package mathematics.jordan;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mathematics.linear.IntegerMatrix;
import mathematics.linear.IntegerSmithNormalForm;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Integral stabilizer comparison for a supplied nonzero weak scalar, not a vacuum selection. */
public final class Session131ScalarStabilizerLattice {
    private Session131ScalarStabilizerLattice() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131CompactWeightLattice.Result lattice;
        public final Session107ScalarOrbit.Result orbit;
        public Request(Session131CompactWeightLattice.Result l,Session107ScalarOrbit.Result o){
            lattice=l;orbit=o;need(valid(),"same actual exterior and generated parents for the two scalar stabilizer routes");
        }
        public boolean valid(){return lattice!=null&&lattice.valid()&&orbit!=null&&orbit.valid()
                &&lattice.parent.parent.exterior()==orbit.parents.laws.parents.scalar.parent.parent
                &&lattice.parent.parent.generated()==orbit.parents.laws.parents.generated;}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final IntegerMatrix scalarCharacter, stabilizerPeriods, colourPeriodMap;
        public final List<List<Integer>> electricWeights;
        public final RationalMatrix vectorWeakEquations, rayWeakEquations;
        public final int vectorStabilizerDimension, rayStabilizerDimension;
        public final String scope="SUPPLIED_NONZERO_SCALAR_IN_ACTUAL_REPRESENTED_CONNECTED_GROUP; no selected vacuum";
        private Result(Request q){
            parents=q;var l=q.lattice;var lift=l.parent.parent;var f=lift.exterior();
            var slots=q.orbit.parents.laws.slots.fieldBlocks();var liftSlots=lift.fieldBlocks();
            int h=l.parent.primitive.get(liftSlots.length);
            need(q.orbit.parents.characters.primitiveLine().get(slots.length)==h,"same actual scalar central weight");
            // Choose the torus in a weak eigenframe whose second line is the given scalar line.
            int[] scalar={0,0,-1,h};
            var a=new BigInteger[1][4];
            for(int j=0;j<4;j++){
                Rational r=Rational.ZERO;
                for(int i=0;i<4;i++)r=r.add(l.period(i,j).multiply(Rational.of(scalar[i])));
                need(r.denominator().equals(BigInteger.ONE),"actual scalar character is integral on quotient periods");
                a[0][j]=r.numerator();
            }
            scalarCharacter=new IntegerMatrix(a);
            var smith=new IntegerSmithNormalForm.Computation();
            need(smith.decompose(scalarCharacter).invariantFactors().equals(List.of(BigInteger.ONE)),"primitive scalar character gives connected kernel in the adapted torus");
            stabilizerPeriods=smith.kernelMatrix(scalarCharacter);
            var diagonal=smith.multiply(l.determinantOnePeriodMap,stabilizerPeriods);
            var colour=new BigInteger[3][3];
            for(int j=0;j<3;j++){
                BigInteger sum=diagonal.get(3,j);
                for(int i=0;i<3;i++){colour[i][j]=diagonal.get(i,j);sum=sum.add(colour[i][j]);}
                need(sum.signum()==0,"scalar line is fixed in the actual determinant-one torus");
            }
            colourPeriodMap=new IntegerMatrix(colour);
            need(smith.decompose(colourPeriodMap).invariantFactors().equals(List.of(BigInteger.ONE,BigInteger.ONE,BigInteger.ONE)),"stabilizer periods project bijectively to the U(3) colour block");
            List<List<Integer>> all=new ArrayList<>();
            for(int i=0;i<slots.length;i++){
                var b=f.blocks.get(slots[i]);
                int index=-1;for(int j=0;j<liftSlots.length;j++)if(liftSlots[j]==slots[i])index=j;
                need(index>=0,"actual orbit sector belongs to the frozen lift");
                int charge=l.parent.primitive.get(index);
                need(q.orbit.parents.characters.primitiveLine().get(i)==charge,"actual phase and lift routes have identical sector exponents");
                List<Integer> ws=new ArrayList<>();
                for(int m=0;m<4;m++)if(Integer.bitCount(m)==b.weakDegree){
                    int twice=charge+h*((m&1)-((m>>1)&1));
                    need(twice%2==0,"integral pure electromagnetic period on the actual represented quotient");
                    for(int c=0;c<8;c++)if(Integer.bitCount(c)==b.colourDegree)ws.add(twice/2);
                }
                Collections.sort(ws);
                need(ws.equals(q.orbit.electricWeights.get(i)),"integral restriction agrees with the actual scalar-orbit electric spectrum");
                all.add(List.copyOf(ws));
            }
            electricWeights=List.copyOf(all);
            var k=Session94Field.fromRadicands(f.even.radicands());
            var g=Session107Operator.gaussian(k,Session106Descent.ext(f.parents.weak.action.radicands(),k,f.parents.weak.hermitianGram()));
            var v=q.orbit.parents.scalar();
            var column=Qi.columns(Collections.singletonList(v),2);
            var projector=Qi.scale(Qi.mul(column,Qi.mul(Qi.adjoint(column),g)),Rational.ONE.divide(q.orbit.norm));
            need(Qi.equal(Qi.mul(projector,projector),projector)&&Qi.rank(projector)==1
                    &&Qi.equal(Qi.mul(Qi.adjoint(projector),g),Qi.mul(g,projector)),"actual weighted scalar-line projector");
            var complement=Qi.sub(Qi.identity(2),projector);
            var full=q.orbit.stabilizerEquations;
            int c0=f.parents.colour.action.labels().size(),count=full.columns()-c0;
            var ve=new Rational[4][count];var re=new Rational[4][count];
            for(int j=0;j<count;j++){
                // Use the orbit's checked actual infinitesimal action on h, in its existing realification.
                for(int i=0;i<4;i++)ve[i][j]=full.get(i,c0+j);
                var x=new RationalComplex[]{new RationalComplex(ve[0][j],ve[2][j]),new RationalComplex(ve[1][j],ve[3][j])};
                var y=Qi.realify(Qi.apply(complement,x));
                for(int i=0;i<4;i++)re[i][j]=y[i];
            }
            vectorWeakEquations=new RationalMatrix(ve);rayWeakEquations=new RationalMatrix(re);
            need(vectorWeakEquations.rank()==3&&rayWeakEquations.rank()==2,"actual vector stabilizer is strictly smaller than actual ray stabilizer");
            need(h!=0,"actual scalar has nonzero central weight");
            var phase=Qi.realify(Qi.scale(v,Qi.of(0,h)));
            for(int i=0;i<4;i++)need(ve[i][count-1].equals(phase[i])&&re[i][count-1].signum()==0,
                    "actual nontrivial pure central phase fixes the ray but not the vector");
            vectorStabilizerDimension=full.columns()-vectorWeakEquations.rank();
            rayStabilizerDimension=full.columns()-rayWeakEquations.rank();
        }
        public boolean valid(){return parents.valid();}
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual scalar stabilizer lattice request");return new Result(q);}
}
