package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.io.Serializable;
import java.util.*;

/** Grothendieck class of finite projective modules over A=direct_sum_i M_(n_i)(C). Coordinates count simple right modules. */
public final class FiniteBlockK0 implements Serializable {
    private static final long serialVersionUID=1L;
    private final int[] blocks;
    private final BigInteger[] coordinates;
    public FiniteBlockK0(int[] blocks,BigInteger[] coordinates){
        this.blocks=checkBlocks(blocks);this.coordinates=coordinates.clone();if(blocks.length!=coordinates.length)throw MathFailure.invalid("One K0 coordinate per matrix block");for(BigInteger c:this.coordinates)Objects.requireNonNull(c);
    }
    public static int[] checkBlocks(int[] sizes){if(sizes.length<1||sizes.length>8)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Finite semisimple complex algebras support 1..8 blocks");int[] out=sizes.clone();for(int n:out)if(n<1||n>8)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Matrix block sizes support 1..8");return out;}
    public int[] blocks(){return blocks.clone();}
    public BigInteger[] coordinates(){return coordinates.clone();}
    private void same(FiniteBlockK0 b){if(!Arrays.equals(blocks,b.blocks))throw MathFailure.undefined("K0 base algebras differ");}
    public FiniteBlockK0 add(FiniteBlockK0 b){same(b);BigInteger[] c=coordinates();for(int i=0;i<c.length;i++)c[i]=c[i].add(b.coordinates[i]);return new FiniteBlockK0(blocks,c);}
    public FiniteBlockK0 negate(){BigInteger[] c=coordinates();for(int i=0;i<c.length;i++)c[i]=c[i].negate();return new FiniteBlockK0(blocks,c);}
    public FiniteBlockK0 unitClass(){BigInteger[] c=new BigInteger[blocks.length];for(int i=0;i<c.length;i++)c[i]=BigInteger.valueOf(blocks[i]);return new FiniteBlockK0(blocks,c);}
    public boolean positive(){for(BigInteger c:coordinates)if(c.signum()<0)return false;return true;}
    public BigInteger virtualComplexDimension(){BigInteger n=BigInteger.ZERO;for(int i=0;i<blocks.length;i++)n=n.add(coordinates[i].multiply(BigInteger.valueOf(blocks[i])));return n;}
    public FiniteBlockK0 moritaToCenter(){int[] sizes=new int[blocks.length];Arrays.fill(sizes,1);return new FiniteBlockK0(sizes,coordinates);}
    public FiniteBlockK0 moritaTo(int[] target){if(target.length!=blocks.length)throw MathFailure.undefined("Morita block matching must retain each simple component");return new FiniteBlockK0(target,coordinates);}
    public List<RationalMatrix> projectionRepresentatives(){
        if(!positive())throw MathFailure.undefined("A virtual difference need not be a projective module");int amplification=1;
        for(int i=0;i<blocks.length;i++){BigInteger k=coordinates[i].add(BigInteger.valueOf(blocks[i]-1)).divide(BigInteger.valueOf(blocks[i]));if(k.compareTo(BigInteger.valueOf(16))>0)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Explicit K0 projections support amplification<=16");amplification=Math.max(amplification,k.intValueExact());}
        List<RationalMatrix> out=new ArrayList<>();for(int i=0;i<blocks.length;i++){int n=amplification*blocks[i],r=coordinates[i].intValueExact();Rational[][] a=new Rational[n][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);for(int j=0;j<r;j++)a[j][j]=Rational.ONE;out.add(new RationalMatrix(a));}return Collections.unmodifiableList(out);
    }
    public static FiniteBlockK0 fromProjection(RationalOperator p){if(!p.projection())throw MathFailure.undefined("K0 projection must be self-adjoint and idempotent");return new FiniteBlockK0(new int[]{p.matrix().rows()},new BigInteger[]{BigInteger.valueOf(p.matrix().rank())});}
    public RationalVector rationalCoordinates(){Rational[] a=new Rational[coordinates.length];for(int i=0;i<a.length;i++)a[i]=Rational.of(coordinates[i]);return new RationalVector(a);}
    @Override public boolean equals(Object o){return o instanceof FiniteBlockK0&&Arrays.equals(blocks,((FiniteBlockK0)o).blocks)&&Arrays.equals(coordinates,((FiniteBlockK0)o).coordinates);}
    @Override public int hashCode(){return Objects.hash(Arrays.hashCode(blocks),Arrays.hashCode(coordinates));}
    @Override public String toString(){return "K0(sum M"+Arrays.toString(blocks)+"(C),"+Arrays.toString(coordinates)+")";}
}
