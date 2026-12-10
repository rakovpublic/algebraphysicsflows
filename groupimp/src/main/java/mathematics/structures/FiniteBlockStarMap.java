package mathematics.structures;

import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** Canonical possibly nonunital *-homomorphism between finite complex matrix-block algebras, modulo unitary conjugacy. */
public final class FiniteBlockStarMap implements Serializable {
    private static final long serialVersionUID=1L;
    private final int[] source,target;
    private final BigInteger[][] multiplicities;
    public FiniteBlockStarMap(int[] source,int[] target,BigInteger[][] multiplicities){
        this.source=FiniteBlockK0.checkBlocks(source);this.target=FiniteBlockK0.checkBlocks(target);if(multiplicities.length!=target.length)throw MathFailure.invalid("Star-map matrix rows are target components");this.multiplicities=new BigInteger[target.length][source.length];
        for(int j=0;j<target.length;j++){if(multiplicities[j].length!=source.length)throw MathFailure.invalid("Star-map columns are source components");BigInteger dimension=BigInteger.ZERO;for(int i=0;i<source.length;i++){BigInteger m=Objects.requireNonNull(multiplicities[j][i]);if(m.signum()<0)throw MathFailure.invalid("Star-map multiplicities must be nonnegative");this.multiplicities[j][i]=m;dimension=dimension.add(m.multiply(BigInteger.valueOf(source[i])));}if(dimension.compareTo(BigInteger.valueOf(target[j]))>0)throw MathFailure.invalid("A target block is too small for this representation");}
    }
    public int[] source(){return source.clone();}
    public int[] target(){return target.clone();}
    public BigInteger[][] multiplicities(){BigInteger[][] out=new BigInteger[target.length][];for(int i=0;i<out.length;i++)out[i]=multiplicities[i].clone();return out;}
    public boolean unital(){for(int j=0;j<target.length;j++){BigInteger n=BigInteger.ZERO;for(int i=0;i<source.length;i++)n=n.add(multiplicities[j][i].multiply(BigInteger.valueOf(source[i])));if(!n.equals(BigInteger.valueOf(target[j])))return false;}return true;}
    public FiniteBlockK0 apply(FiniteBlockK0 c){if(!Arrays.equals(source,c.blocks()))throw MathFailure.undefined("K0 source algebra does not match the star map");BigInteger[] x=c.coordinates(),out=new BigInteger[target.length];Arrays.fill(out,BigInteger.ZERO);for(int j=0;j<target.length;j++)for(int i=0;i<source.length;i++)out[j]=out[j].add(multiplicities[j][i].multiply(x[i]));return new FiniteBlockK0(target,out);}
    public FiniteBlockStarMap then(FiniteBlockStarMap after){if(!Arrays.equals(target,after.source))throw MathFailure.undefined("Star-map composition algebra mismatch");BigInteger[][] out=new BigInteger[after.target.length][source.length];for(int j=0;j<out.length;j++)for(int i=0;i<source.length;i++){out[j][i]=BigInteger.ZERO;for(int k=0;k<target.length;k++)out[j][i]=out[j][i].add(after.multiplicities[j][k].multiply(multiplicities[k][i]));}return new FiniteBlockStarMap(source,after.target,out);}
    public FiniteKKClass kkClass(){return new FiniteKKClass(source,target,multiplicities);}
    @Override public String toString(){return "StarMap("+Arrays.toString(source)+"->"+Arrays.toString(target)+","+Arrays.deepToString(multiplicities)+")";}
}
