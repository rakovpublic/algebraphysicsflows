package mathematics.jordan;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import mathematics.linear.IntegerMatrix;
import mathematics.linear.IntegerSmithNormalForm;
import mathematics.numbers.Rational;
import static mathematics.jordan.Session107TensorLaws.need;

/** Character and dual period lattices of the actual represented connected compact quotient. */
public final class Session131CompactWeightLattice {
    private Session131CompactWeightLattice() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session107Characters.LiftCharacters parent;
        public final IntegerMatrix fermionWeights, characterBasis, determinantOneCoverMap, determinantOnePeriodMap;
        public final List<BigInteger> invariantFactors;
        public final BigInteger coverIndex;
        public final String scope="ACTUAL_REPRESENTED_CONNECTED_LIFT; no source-gauge identification or native period selection";
        private final Rational[][] periods;
        private Result(Session107Characters.LiftCharacters p){
            parent=p;
            var f=p.parent.exterior();var slots=p.parent.fieldBlocks();
            List<int[]> weights=new ArrayList<>();
            for(int i=0;i<slots.length;i++){
                var b=f.blocks.get(slots[i]);
                int before=weights.size();
                // Restrict the existing exterior module to the standard diagonal torus.
                for(int c=0;c<8;c++)for(int w=0;w<4;w++)
                    if(Integer.bitCount(c)==b.colourDegree&&Integer.bitCount(w)==b.weakDegree)
                        weights.add(new int[]{(c&1)-((c>>2)&1),((c>>1)&1)-((c>>2)&1),
                                (w&1)-((w>>1)&1),p.primitive.get(i)});
                need(weights.size()-before==b.dimension,"torus restriction of each actual exterior block");
            }
            fermionWeights=columns(weights);
            var smith=new IntegerSmithNormalForm.Computation();
            var dec=smith.decompose(fermionWeights);
            need(dec.rank()==4,"actual fermion character lattice has full torus rank");
            invariantFactors=List.copyOf(dec.invariantFactors());
            BigInteger index=BigInteger.ONE;
            for(var d:invariantFactors)index=index.multiply(d);
            coverIndex=index;
            var u=dec.left();var ui=smith.inverseUnimodular(u);
            var basis=new BigInteger[4][4];periods=new Rational[4][4];
            for(int i=0;i<4;i++)for(int j=0;j<4;j++){
                basis[i][j]=ui.get(i,j).multiply(invariantFactors.get(j));
                periods[i][j]=Rational.of(u.get(j,i)).divide(Rational.of(invariantFactors.get(j)));
            }
            characterBasis=new IntegerMatrix(basis);
            for(int i=0;i<4;i++)for(int j=0;j<4;j++){
                Rational pairing=Rational.ZERO;
                for(int k=0;k<4;k++)pairing=pairing.add(Rational.of(basis[k][i]).multiply(periods[k][j]));
                need(pairing.equals(i==j?Rational.ONE:Rational.ZERO),"exact dual cocharacter period basis");
            }
            var scalarPlus=new int[]{0,0,1,p.primitive.get(slots.length)};
            var scalarMinus=new int[]{0,0,-1,p.primitive.get(slots.length)};
            need(contains(scalarPlus)&&contains(scalarMinus),"the represented scalar does not shrink the fermion kernel");
            var phases=new java.util.HashSet<List<Rational>>();
            for(var z:p.physicalKernel){
                var phase=List.of(z.colourAngle,z.colourAngle,z.weakAngle,z.abelianAngle);
                need(phases.add(phase),"distinct actual central kernel phases");
                for(int i=0;i<4;i++){
                    Rational value=Rational.ZERO;
                    for(int j=0;j<4;j++)value=value.add(Rational.of(basis[j][i]).multiply(phase.get(j)));
                    need(value.denominator().equals(BigInteger.ONE),"actual listed central phase annihilates the exact lattice");
                }
            }
            need(coverIndex.equals(BigInteger.valueOf(phases.size())),"listed kernel equals the whole finite torus annihilator");
            // The central exponents are derived from the determinant-one condition in the actual 3+2 splitting.
            var relativeGcd=BigInteger.valueOf(3).gcd(BigInteger.TWO);
            int c=-BigInteger.TWO.divide(relativeGcd).intValueExact(),w=BigInteger.valueOf(3).divide(relativeGcd).intValueExact();
            for(int i=0;i<slots.length;i++){
                var b=f.blocks.get(slots[i]);
                need(p.primitive.get(i)==c*b.colourDegree+w*b.weakDegree,"actual central weights match the determinant-one restriction");
            }
            // First four diagonal entries determine the fifth by their negative sum.
            determinantOneCoverMap=columns(List.of(new int[]{1,0,-1,0},new int[]{0,1,-1,0},
                    new int[]{0,0,0,1},new int[]{c,c,c,w}));
            var pm=new BigInteger[4][4];
            for(int i=0;i<4;i++)for(int j=0;j<4;j++){
                Rational x=Rational.ZERO;
                for(int k=0;k<4;k++)x=x.add(Rational.of(determinantOneCoverMap.get(i,k)).multiply(periods[k][j]));
                need(x.denominator().equals(BigInteger.ONE),"every quotient period maps to determinant-one diagonal periods");
                pm[i][j]=x.numerator();
            }
            determinantOnePeriodMap=new IntegerMatrix(pm);
            var iso=smith.decompose(determinantOnePeriodMap);
            need(iso.rank()==4&&iso.invariantFactors().stream().allMatch(BigInteger.ONE::equals),
                    "quotient periods map bijectively to determinant-one diagonal periods");
        }
        public boolean valid(){return parent.valid();}
        public Rational period(int coordinate,int generator){return periods[coordinate][generator];}
        public boolean contains(int... weight){
            need(weight.length==4,"four torus weight coordinates");
            for(int j=0;j<4;j++){
                Rational x=Rational.ZERO;
                for(int i=0;i<4;i++)x=x.add(periods[i][j].multiply(Rational.of(weight[i])));
                if(!x.denominator().equals(BigInteger.ONE))return false;
            }
            return true;
        }
    }
    private static IntegerMatrix columns(List<int[]> weights){
        var m=new BigInteger[4][weights.size()];
        for(int j=0;j<weights.size();j++)for(int i=0;i<4;i++)m[i][j]=BigInteger.valueOf(weights.get(j)[i]);
        return new IntegerMatrix(m);
    }
    public static Result construct(Session107Characters.LiftCharacters p){
        need(p!=null&&p.valid(),"actual independently lifted character parent");return new Result(p);
    }
}
