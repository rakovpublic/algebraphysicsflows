package mathematics.structures;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Scalar ribbon twists on the existing rational split pointed braided category, with explicit duality triangles. */
public final class PointedRibbonData implements Serializable {
    private static final long serialVersionUID=1L;
    private final PointedBraidedCategory category;
    private final RationalVector twists;
    public PointedRibbonData(PointedBraidedCategory category,RationalVector twists){this.category=Objects.requireNonNull(category);this.twists=Objects.requireNonNull(twists);if(twists.dimension()!=category.order()||!verify())throw MathFailure.invalid("Pointed ribbon twist fails normalization, balancing, duality or rigidity");}
    public PointedBraidedCategory category(){return category;}
    public RationalVector twists(){return twists;}
    public Rational twist(int label){category.dual(label);return twists.get(label);}
    public static PointedRibbonData canonical(PointedBraidedCategory category){Rational[] t=new Rational[category.order()];for(int i=0;i<t.length;i++)t[i]=category.r(i,i);return new PointedRibbonData(category,new RationalVector(t));}
    public static Rational evaluation(PointedBraidedCategory c,int a){c.dual(a);return Rational.ONE;}
    public static Rational coevaluation(PointedBraidedCategory c,int a){return Rational.ONE.divide(c.omega(a,c.dual(a),a));}
    public static boolean rigid(PointedBraidedCategory c){for(int a=0;a<c.order();a++){int dual=c.dual(a);Rational e=evaluation(c,a),b=coevaluation(c,a);if(!b.multiply(c.omega(a,dual,a)).multiply(e).equals(Rational.ONE)||!e.multiply(Rational.ONE.divide(c.omega(dual,a,dual))).multiply(b).equals(Rational.ONE))return false;}return true;}
    public boolean verify(){if(!category.verify()||!rigid(category)||twists.dimension()!=category.order()||!twists.get(0).equals(Rational.ONE))return false;for(int a=0;a<category.order();a++){if(twists.get(a).signum()==0||!twists.get(a).equals(twists.get(category.dual(a))))return false;for(int b=0;b<category.order();b++)if(!twists.get(category.fusion(a,b)).equals(category.r(a,b).multiply(category.r(b,a)).multiply(twists.get(a)).multiply(twists.get(b))))return false;}return true;}
    @Override public String toString(){return "PointedRibbon("+category+",theta="+twists+")";}
}
