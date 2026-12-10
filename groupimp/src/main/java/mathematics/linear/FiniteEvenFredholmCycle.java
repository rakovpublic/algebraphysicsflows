package mathematics.linear;

import mathematics.structures.FiniteKKClass;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** An actual finite even C-C Fredholm cycle, H+=Q^columns, H-=Q^rows, F+ supplied exactly. Complexification is understood. */
public final class FiniteEvenFredholmCycle implements Serializable {
    private static final long serialVersionUID=1L;
    private final RationalMatrix plus;
    public FiniteEvenFredholmCycle(RationalMatrix plus){this.plus=Objects.requireNonNull(plus);if(plus.rows()+plus.columns()>16)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Finite Fredholm cycle total dimension<=16");}
    public RationalMatrix plus(){return plus;}
    public BigInteger index(){int rank=plus.rank();return BigInteger.valueOf((plus.columns()-rank)-(plus.rows()-rank));}
    public RationalMatrix oddOperator(){int p=plus.columns(),m=plus.rows(),n=p+m;Rational[][] a=new Rational[n][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);for(int i=0;i<m;i++)for(int j=0;j<p;j++){a[p+i][j]=plus.get(i,j);a[j][p+i]=plus.get(i,j);}return new RationalMatrix(a);}
    public RationalMatrix grading(){int p=plus.columns(),n=p+plus.rows();Rational[][] a=new Rational[n][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);for(int i=0;i<n;i++)a[i][i]=Rational.of(i<p?1:-1);return new RationalMatrix(a);}
    public boolean verify(){RationalMatrix f=oddOperator(),g=grading(),zero=f.scale(Rational.ZERO);return f.equals(f.transpose())&&g.multiply(g).equals(RationalMatrix.identity(g.rows()))&&g.multiply(f).add(f.multiply(g)).equals(zero);}
    public FiniteKKClass kkClass(){return new FiniteKKClass(new int[]{1},new int[]{1},new BigInteger[][]{{index()}});}
    @Override public String toString(){return "FiniteEvenFredholm(Fplus="+plus+",index="+index()+")";}
}
