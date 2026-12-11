package mathematics.linear;
import mathematics.numbers.*;
import mathematics.structures.FiniteAssociativeElement;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** The exceptional Albert Jordan algebra Herm_3(O_Q), using the existing division-octonion product. */
public final class AlbertJordanElement implements Serializable {
    private static final long serialVersionUID=1L;
    private final RationalVector coordinates;
    /** Coordinates (a,b,c,x[8],y[8],z[8]) represent [[a,x,y],[x*,b,z],[y*,z*,c]]. */
    public AlbertJordanElement(RationalVector coordinates){this.coordinates=Objects.requireNonNull(coordinates);if(coordinates.dimension()!=27)throw MathFailure.invalid("Albert algebra requires 27 rational coordinates");}
    public RationalVector coordinates(){return coordinates;}
    private RationalOctonion octonion(int start){Rational[] a=new Rational[8];for(int i=0;i<8;i++)a[i]=coordinates.get(start+i);return new RationalOctonion(a);}
    private RationalOctonion[][] matrix(){RationalOctonion[][] a=new RationalOctonion[3][3];for(int i=0;i<3;i++)a[i][i]=RationalOctonion.scalar(coordinates.get(i));a[0][1]=octonion(3);a[0][2]=octonion(11);a[1][2]=octonion(19);a[1][0]=a[0][1].conjugate();a[2][0]=a[0][2].conjugate();a[2][1]=a[1][2].conjugate();return a;}
    public AlbertJordanElement add(AlbertJordanElement b){return new AlbertJordanElement(coordinates.add(b.coordinates));}
    public AlbertJordanElement scale(Rational q){return new AlbertJordanElement(coordinates.scale(q));}
    public static AlbertJordanElement diagonal(RationalVector v){if(v.dimension()!=3)throw MathFailure.undefined("Albert diagonal has three entries");Rational[] a=FiniteAssociativeElement.zeros(27);for(int i=0;i<3;i++)a[i]=v.get(i);return new AlbertJordanElement(new RationalVector(a));}
    public static AlbertJordanElement unit(){return diagonal(new RationalVector(Rational.ONE,Rational.ONE,Rational.ONE));}
    public AlbertJordanElement jordan(AlbertJordanElement other){
        RationalOctonion[][] a=matrix(),b=other.matrix(),c=new RationalOctonion[3][3];for(int i=0;i<3;i++)for(int j=0;j<3;j++){RationalOctonion sum=RationalOctonion.ZERO;for(int k=0;k<3;k++)sum=sum.add(a[i][k].multiply(b[k][j])).add(b[i][k].multiply(a[k][j]));c[i][j]=sum.scale(Rational.of(1,2));}
        Rational[] out=FiniteAssociativeElement.zeros(27);for(int i=0;i<3;i++)out[i]=c[i][i].toRational();int[] row={0,0,1},col={1,2,2};for(int p=0;p<3;p++){if(!c[row[p]][col[p]].conjugate().equals(c[col[p]][row[p]]))throw new IllegalStateException("Albert Jordan product lost Hermiticity");for(int j=0;j<8;j++)out[3+8*p+j]=c[row[p]][col[p]].coordinate(j);}return new AlbertJordanElement(new RationalVector(out));
    }
    public Rational trace(){return coordinates.get(0).add(coordinates.get(1)).add(coordinates.get(2));}
    public Rational determinant(){Rational a=coordinates.get(0),b=coordinates.get(1),c=coordinates.get(2);RationalOctonion x=octonion(3),y=octonion(11),z=octonion(19);return a.multiply(b).multiply(c).subtract(a.multiply(z.normSquared())).subtract(b.multiply(y.normSquared())).subtract(c.multiply(x.normSquared())).add(x.multiply(z).multiply(y.conjugate()).realPart().multiply(Rational.of(2)));}
    private Rational secondCoefficient(){Rational t=trace();return t.multiply(t).subtract(jordan(this).trace()).divide(Rational.of(2));}
    public AlbertJordanElement adjoint(){return jordan(this).add(scale(trace().negate())).add(unit().scale(secondCoefficient()));}
    public AlbertJordanElement inverse(){Rational n=determinant();if(n.signum()==0)throw MathFailure.undefined("Singular Albert element has no Jordan inverse");return adjoint().scale(Rational.ONE.divide(n));}
    public AlbertJordanElement cubicResidual(){AlbertJordanElement square=jordan(this);return square.jordan(this).add(square.scale(trace().negate())).add(scale(secondCoefficient())).add(unit().scale(determinant().negate()));}
    public RationalMatrix leftMatrix(){Rational[][] out=new Rational[27][27];for(int j=0;j<27;j++){Rational[] e=FiniteAssociativeElement.zeros(27);e[j]=Rational.ONE;RationalVector v=jordan(new AlbertJordanElement(new RationalVector(e))).coordinates;for(int i=0;i<27;i++)out[i][j]=v.get(i);}return new RationalMatrix(out);}
    @Override public boolean equals(Object o){return o instanceof AlbertJordanElement&&coordinates.equals(((AlbertJordanElement)o).coordinates);}
    @Override public int hashCode(){return coordinates.hashCode();}
    @Override public String toString(){return "AlbertHerm3(O_Q,"+coordinates+")";}
}
