package mathematics.calculus;
import mathematics.numbers.Rational;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** Q[q0,p0,...][[h]]/(h^(N+1)), one or two canonical pairs, N<=6; real formal exp(h P/2). */
public final class TruncatedMoyal implements Serializable {
    private static final long serialVersionUID=1L;
    private final List<MultivariatePolynomial> coefficients;
    public TruncatedMoyal(List<MultivariatePolynomial> coefficients) {
        if(coefficients.isEmpty())throw MathFailure.invalid("A formal series needs at least its constant coefficient");
        if(coefficients.size()>7)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Moyal order limited to 6");
        int variables=Objects.requireNonNull(coefficients.get(0)).variableCount();if(variables!=2&&variables!=4)throw MathFailure.invalid("Moyal variables are one or two ordered canonical pairs");
        List<MultivariatePolynomial> copy=new ArrayList<>();for(MultivariatePolynomial p:coefficients){if(p.variableCount()!=variables)throw MathFailure.invalid("Formal coefficients must share their phase space");if(p.degree()>32||p.coefficients().size()>256)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Moyal coefficient degree/term bound exceeded (32/256)");copy.add(p);}this.coefficients=Collections.unmodifiableList(copy);
    }
    public static TruncatedMoyal constant(MultivariatePolynomial p,int order){if(order<0||order>6)throw MathFailure.invalid("Moyal order must be 0..6");List<MultivariatePolynomial> c=new ArrayList<>();c.add(p);for(int i=0;i<order;i++)c.add(zero(p.variableCount()));return new TruncatedMoyal(c);}
    private static MultivariatePolynomial zero(int variables){return MultivariatePolynomial.constant(variables,Rational.ZERO);}
    public int variables(){return coefficient(0).variableCount();}
    public int order(){return coefficients.size()-1;}
    public MultivariatePolynomial coefficient(int k){if(k<0||k>order())throw MathFailure.undefined("Coefficient outside declared truncation");return coefficients.get(k);}
    private void compatible(TruncatedMoyal b){if(order()!=b.order()||variables()!=b.variables())throw MathFailure.undefined("Formal orders and phase spaces must agree; no silent loss or identification");}
    public TruncatedMoyal add(TruncatedMoyal b){compatible(b);List<MultivariatePolynomial> c=new ArrayList<>();for(int i=0;i<=order();i++)c.add(coefficient(i).add(b.coefficient(i)));return new TruncatedMoyal(c);}
    public TruncatedMoyal scale(Rational r){List<MultivariatePolynomial> c=new ArrayList<>();for(MultivariatePolynomial p:coefficients)c.add(p.scale(r));return new TruncatedMoyal(c);}
    public TruncatedMoyal shift(){List<MultivariatePolynomial> c=new ArrayList<>();c.add(zero(variables()));for(int i=1;i<=order();i++)c.add(coefficient(i-1));return new TruncatedMoyal(c);}
    public static MultivariatePolynomial poisson(MultivariatePolynomial a,MultivariatePolynomial b){int n=a.variableCount();if((n!=2&&n!=4)||b.variableCount()!=n)throw MathFailure.undefined("Canonical Poisson bracket needs the same one/two-pair phase space");MultivariatePolynomial out=zero(n);for(int i=0;i<n;i+=2)out=out.add(a.partial(i).multiply(b.partial(i+1)).subtract(a.partial(i+1).multiply(b.partial(i))));return out;}
    private static void compositions(int at,int total,int[] v,List<int[]> out){if(at+1==v.length){v[at]=total;out.add(v.clone());return;}for(int i=0;i<=total;i++){v[at]=i;compositions(at+1,total-i,v,out);}}
    public TruncatedMoyal multiply(TruncatedMoyal b){
        compatible(b);List<MultivariatePolynomial> result=new ArrayList<>();for(int i=0;i<=order();i++)result.add(zero(variables()));long work=0;
        for(int i=0;i<=order();i++)for(int j=0;i+j<=order();j++)if(!coefficient(i).isZero()&&!b.coefficient(j).isZero())for(int k=0;i+j+k<=order();k++){
            List<int[]> derivatives=new ArrayList<>();compositions(0,k,new int[variables()],derivatives);
            for(int[] beta:derivatives){MultivariatePolynomial left=coefficient(i),right=b.coefficient(j);BigInteger denominator=BigInteger.ONE.shiftLeft(k);int sign=1;
                for(int axis=0;axis<variables();axis++){for(int r=0;r<beta[axis];r++){left=left.partial(axis);right=right.partial(axis^1);}for(int r=2;r<=beta[axis];r++)denominator=denominator.multiply(BigInteger.valueOf(r));if((axis&1)==1&&(beta[axis]&1)==1)sign=-sign;}
                work+=(long)left.coefficients().size()*right.coefficients().size();if(work>1000000)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Aggregate Moyal multiplication budget exceeded");Rational scalar=new Rational(BigInteger.valueOf(sign),denominator);int degree=i+j+k;result.set(degree,result.get(degree).add(left.multiply(right).scale(scalar)));
            }
        }return new TruncatedMoyal(result);
    }
    public boolean poissonCasimir(){for(MultivariatePolynomial p:coefficients)for(int axis=0;axis<variables();axis++)if(!p.partial(axis).isZero())return false;return true;}
    public static boolean poissonMap(PolynomialMap map){int input=map.inputDimension(),output=map.outputDimension();if((input!=2&&input!=4)||(output!=2&&output!=4))throw MathFailure.undefined("Poisson maps have one/two-pair source and target");for(int i=0;i<output;i++)for(int j=0;j<output;j++){Rational expected=(i^1)==j?Rational.of((i&1)==0?1:-1):Rational.ZERO;if(!poisson(map.component(i),map.component(j)).equals(MultivariatePolynomial.constant(input,expected)))return false;}return true;}
    public TruncatedMoyal affinePoissonPullback(PolynomialMap map){if(map.outputDimension()!=variables()||!poissonMap(map))throw MathFailure.undefined("Pullback map must preserve the canonical Poisson brackets");for(MultivariatePolynomial p:map.components())if(p.degree()>1)throw MathFailure.undefined("Uncorrected Moyal covariance is restricted to affine Poisson maps");List<MultivariatePolynomial> out=new ArrayList<>();for(MultivariatePolynomial p:coefficients)out.add(p.substitute(map));return new TruncatedMoyal(out);}
    public static PolynomialMap inverseAffinePoisson(PolynomialMap map){if(map.inputDimension()!=map.outputDimension()||!poissonMap(map))throw MathFailure.undefined("Affine equivalence needs a square canonical map");for(MultivariatePolynomial p:map.components())if(p.degree()>1)throw MathFailure.undefined("Only affine canonical inverse is supported");RationalMatrix inverse=map.linearPart().inverse();RationalVector translation=inverse.multiply(map.constantPart()).scale(Rational.of(-1));MultivariatePolynomial[] out=new MultivariatePolynomial[map.inputDimension()];for(int i=0;i<out.length;i++){out[i]=MultivariatePolynomial.constant(out.length,translation.get(i));for(int j=0;j<out.length;j++)out[i]=out[i].add(MultivariatePolynomial.variable(out.length,j).scale(inverse.get(i,j)));}return new PolynomialMap(out);}
    @Override public boolean equals(Object o){return o instanceof TruncatedMoyal&&coefficients.equals(((TruncatedMoyal)o).coefficients);}
    @Override public int hashCode(){return coefficients.hashCode();}
    @Override public String toString(){return "Moyal(mod h^"+(order()+1)+",coefficients="+coefficients+")";}
}
