package mathematics.structures;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** An explicit all-state Heisenberg vertex mode: Y(v,z)=sum v_(m) z^(-m-1), projected at the declared Fock cutoff. */
public final class BoundedVertexMode implements Serializable {
    private static final long serialVersionUID=1L;
    private final TruncatedHeisenbergState field;
    private final BigInteger index;
    public BoundedVertexMode(TruncatedHeisenbergState field,BigInteger index){this.field=Objects.requireNonNull(field);this.index=Objects.requireNonNull(index);}
    public TruncatedHeisenbergState field(){return field;}
    public BigInteger index(){return index;}
    private static final class Work{int nodes;void spend(){if(++nodes>1000000)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"All-state vertex normal-order expansion exceeds one million nodes");}}
    private Rational derivativeCoefficient(int creationWeight,int mode){Rational c=Rational.ONE;for(int j=1;j<creationWeight;j++)c=c.multiply(Rational.of(-mode-j)).divide(Rational.of(j));return c;}
    private TruncatedHeisenbergState term(TruncatedHeisenbergState input,int[] modes,Rational coefficient){TruncatedHeisenbergState v=input;for(int n:modes)if(n>0)v=v.mode(n);for(int n:modes)if(n<0)v=v.mode(n);return v.scale(coefficient);}
    private TruncatedHeisenbergState expand(TruncatedHeisenbergState input,List<Integer> weights,int at,int sum,int target,int[] modes,Rational coefficient,Work work){
        work.spend();if(at==weights.size())return sum==target?term(input,modes,coefficient):input.scale(Rational.ZERO);
        TruncatedHeisenbergState out=input.scale(Rational.ZERO);int bound=input.cutoff();int lo=-bound,hi=bound;if(at+1==weights.size()){lo=target-sum;hi=lo;}
        for(int n=lo;n<=hi;n++)if(n!=0&&n>=-bound&&n<=bound){int remaining=weights.size()-at-1;if(Math.abs(target-sum-n)>remaining*bound)continue;Rational c=coefficient.multiply(derivativeCoefficient(weights.get(at),n));if(c.signum()==0)continue;modes[at]=n;out=out.add(expand(input,weights,at+1,sum+n,target,modes,c,work));}return out;
    }
    public TruncatedHeisenbergState apply(TruncatedHeisenbergState input){
        if(input.cutoff()!=field.cutoff())throw MathFailure.undefined("Vertex field and target Fock cutoffs differ");int cutoff=input.cutoff();if(index.abs().compareTo(BigInteger.valueOf(2L*cutoff+1))>0)return input.scale(Rational.ZERO);int m=index.intValueExact();TruncatedHeisenbergState out=input.scale(Rational.ZERO);Work work=new Work();
        List<List<Integer>> occupations=field.occupations();for(int i=0;i<occupations.size();i++)if(field.coefficients().get(i).signum()!=0){List<Integer> weights=new ArrayList<>();int weight=0;for(int k=0;k<cutoff;k++)for(int r=0;r<occupations.get(i).get(k);r++){weights.add(k+1);weight+=k+1;}
            if(weights.isEmpty()){if(m==-1)out=out.add(input.scale(field.coefficients().get(i)));}else out=out.add(expand(input,weights,0,0,m+1-weight,new int[weights.size()],field.coefficients().get(i),work));
        }return out;
    }
    @Override public String toString(){return "ProjectedVertexMode(v="+field+",m="+index+")";}
}
