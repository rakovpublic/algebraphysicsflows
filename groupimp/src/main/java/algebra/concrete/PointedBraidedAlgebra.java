package algebra.concrete;
import mathematics.structures.PointedBraidedCategory;
import mathematics.structures.PointedRibbonData;
import algebra.imp.Algebra;
import mathematics.linear.RationalVector;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class PointedBraidedAlgebra extends ConcreteAlgebra<PointedBraidedCategory> {
    public final Algebra<PointedRibbonData> ribbons=carrier("PointedRibbonData",PointedRibbonData.class,"Balanced rational twists and rigid duality data",a->true);
    public PointedBraidedAlgebra(ConcreteMathematics m) {
        super(carrier("PointedBraided(Q,Zn)",PointedBraidedCategory.class,"Finite cyclic pointed rational braided categories",a->true),m.unit);
        binary("from-associator-braiding",m.tensors.algebra(),m.rectangularMatrices.algebra(),algebra(),true,PointedBraidedCategory::new);
        unary("verify-coherence",algebra(),m.booleans.algebra(),false,PointedBraidedCategory::verify);
        unary("is-symmetric",algebra(),m.booleans.algebra(),false,PointedBraidedCategory::symmetric);
        unary("order",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.order()));
        unary("braiding-matrix",algebra(),m.rectangularMatrices.algebra(),false,PointedBraidedCategory::braidingMatrix);
        unary("associator",algebra(),m.tensors.algebra(),false,PointedBraidedCategory::associator);
        binary("fusion",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(a,v)->BigInteger.valueOf(a.fusion(index(v,0,2),index(v,1,2))));
        binary("braiding-scalar",algebra(),m.finiteVectors.algebra(),m.rationals.algebra(),true,(a,v)->a.r(index(v,0,2),index(v,1,2)));
        binary("dual",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,k)->BigInteger.valueOf(a.dual(label(k,a.order()))));
        binary("hom-dimension",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(a,v)->{int x=index(v,0,2),y=index(v,1,2);a.dual(x);a.dual(y);return x==y?BigInteger.ONE:BigInteger.ZERO;});
        binary("fusion-multiplicity",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(a,v)->{int x=index(v,0,3),y=index(v,1,3),z=index(v,2,3);a.dual(z);return a.fusion(x,y)==z?BigInteger.ONE:BigInteger.ZERO;});
        unary("verify-rigidity",algebra(),m.booleans.algebra(),false,PointedRibbonData::rigid);
        binary("evaluation",algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(a,k)->PointedRibbonData.evaluation(a,label(k,a.order())));
        binary("coevaluation",algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(a,k)->PointedRibbonData.coevaluation(a,label(k,a.order())));
        binary("with-ribbon-twist",algebra(),m.finiteVectors.algebra(),ribbons,true,PointedRibbonData::new);
        unary("canonical-ribbon",algebra(),ribbons,false,PointedRibbonData::canonical);
        unary("verify-ribbon",ribbons,m.booleans.algebra(),false,PointedRibbonData::verify);
        unary("ribbon-category",ribbons,algebra(),false,PointedRibbonData::category);
        unary("ribbon-twists",ribbons,m.finiteVectors.algebra(),false,PointedRibbonData::twists);
        binary("twist-scalar",ribbons,m.naturals.algebra(),m.rationals.algebra(),true,(a,k)->a.twist(label(k,a.category().order())));
        law("Simple objects Z/n, n<=8, fusion a tensor b=a+b, multiplicity one in that channel and zero otherwise.");
        law("Supplied invertible rational scalar associators satisfy the pentagon; braidings satisfy both hexagons; unit constraints normalized to one.");
        law("Simple Hom spaces are Q for equal labels and zero otherwise. Evaluation=1 and coevaluation=omega(a,-a,a)^(-1) satisfy both triangles. Supplied ribbon twists satisfy balancing and dual compatibility; canonical theta_a=R(a,a).");
        law("Includes ordinary Vec_Zn and super Vec_Z2; only split pointed Q-linear examples, no nonpointed fusion or general F-symbol/ribbon classification.");
    }
    private static int label(BigInteger k,int order) { if(k.signum()<0||k.compareTo(BigInteger.valueOf(order))>=0)throw MathFailure.undefined("Pointed label outside its finite order");return k.intValueExact(); }
    private static int index(RationalVector v,int i,int size) {
        if(v.dimension()!=size||!v.get(i).denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("Integral simple-label tuple required"); return label(v.get(i).numerator(),8);
    }
}
