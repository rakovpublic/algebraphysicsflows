package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** KK_0(A,B) for finite complex semisimple A,B; integral bimodule multiplicities, not an analytic KK engine. */
public final class FiniteKKClass implements Serializable {
    private static final long serialVersionUID=1L;
    private final int[] source,target;
    private final BigInteger[][] index;
    public FiniteKKClass(int[] source,int[] target,BigInteger[][] index){this.source=FiniteBlockK0.checkBlocks(source);this.target=FiniteBlockK0.checkBlocks(target);if(index.length!=target.length)throw MathFailure.invalid("KK matrix rows are B components");this.index=new BigInteger[target.length][source.length];for(int j=0;j<target.length;j++){if(index[j].length!=source.length)throw MathFailure.invalid("KK matrix columns are A components");for(int i=0;i<source.length;i++)this.index[j][i]=Objects.requireNonNull(index[j][i]);}}
    public int[] source(){return source.clone();}
    public int[] target(){return target.clone();}
    public BigInteger[][] indices(){BigInteger[][] out=new BigInteger[index.length][];for(int i=0;i<out.length;i++)out[i]=index[i].clone();return out;}
    private void same(FiniteKKClass b){if(!Arrays.equals(source,b.source)||!Arrays.equals(target,b.target))throw MathFailure.undefined("KK source/target algebras differ");}
    public FiniteKKClass add(FiniteKKClass b){same(b);BigInteger[][] out=indices();for(int j=0;j<target.length;j++)for(int i=0;i<source.length;i++)out[j][i]=out[j][i].add(b.index[j][i]);return new FiniteKKClass(source,target,out);}
    public FiniteKKClass negate(){BigInteger[][] out=indices();for(BigInteger[] row:out)for(int i=0;i<row.length;i++)row[i]=row[i].negate();return new FiniteKKClass(source,target,out);}
    /** Kasparov product via Morita contraction of the intermediate matrix block, not a raw Hilbert-space tensor. */
    public FiniteKKClass then(FiniteKKClass after){if(!Arrays.equals(target,after.source))throw MathFailure.undefined("Kasparov product intermediate algebra mismatch");BigInteger[][] out=new BigInteger[after.target.length][source.length];for(int j=0;j<out.length;j++)for(int i=0;i<source.length;i++){out[j][i]=BigInteger.ZERO;for(int k=0;k<target.length;k++)out[j][i]=out[j][i].add(after.index[j][k].multiply(index[k][i]));}return new FiniteKKClass(source,after.target,out);}
    public FiniteBlockK0 pair(FiniteBlockK0 k){if(!Arrays.equals(source,k.blocks()))throw MathFailure.undefined("Index pairing K0 source mismatch");BigInteger[] out=new BigInteger[target.length],x=k.coordinates();Arrays.fill(out,BigInteger.ZERO);for(int j=0;j<out.length;j++)for(int i=0;i<x.length;i++)out[j]=out[j].add(index[j][i].multiply(x[i]));return new FiniteBlockK0(target,out);}
    /** Canonical F=0 graded correspondence, E_ij=Hom(C^m_j,C^n_i), with signed repetition counts. */
    public BigInteger cycleDimension(boolean positive){BigInteger out=BigInteger.ZERO;for(int j=0;j<target.length;j++)for(int i=0;i<source.length;i++)if((positive&&index[j][i].signum()>0)||(!positive&&index[j][i].signum()<0))out=out.add(index[j][i].abs().multiply(BigInteger.valueOf((long)source[i]*target[j])));return out;}
    private static RationalMatrix leftUnit(int n,int m,int a,int b){Rational[][] v=new Rational[n*m][n*m];for(Rational[] row:v)Arrays.fill(row,Rational.ZERO);for(int k=0;k<m;k++)v[a*m+k][b*m+k]=Rational.ONE;return new RationalMatrix(v);}
    private static RationalMatrix rightUnit(int n,int m,int a,int b){Rational[][] v=new Rational[n*m][n*m];for(Rational[] row:v)Arrays.fill(row,Rational.ZERO);for(int k=0;k<n;k++)v[k*m+b][k*m+a]=Rational.ONE;return new RationalMatrix(v);}
    public boolean verifyCanonicalBimodule(){
        for(int i=0;i<source.length;i++)for(int j=0;j<target.length;j++)if(index[j][i].signum()!=0){int n=source[i],m=target[j];if(n*m>16)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Explicit KK bimodule action checks support n*m<=16");
            for(int a=0;a<n;a++)for(int b=0;b<n;b++)for(int c=0;c<m;c++)for(int d=0;d<m;d++){RationalMatrix l=leftUnit(n,m,a,b),r=rightUnit(n,m,c,d);if(!l.multiply(r).equals(r.multiply(l)))return false;}
        }return true;
    }
    public RationalMatrix rationalIndexMatrix(){Rational[][] a=new Rational[target.length][source.length];for(int j=0;j<target.length;j++)for(int i=0;i<source.length;i++)a[j][i]=Rational.of(index[j][i]);return new RationalMatrix(a);}
    @Override public boolean equals(Object o){return o instanceof FiniteKKClass&&Arrays.equals(source,((FiniteKKClass)o).source)&&Arrays.equals(target,((FiniteKKClass)o).target)&&Arrays.deepEquals(index,((FiniteKKClass)o).index);}
    @Override public int hashCode(){return Objects.hash(Arrays.hashCode(source),Arrays.hashCode(target),Arrays.deepHashCode(index));}
    @Override public String toString(){return "FiniteKK0("+Arrays.toString(source)+"->"+Arrays.toString(target)+","+Arrays.deepToString(index)+")";}
}
