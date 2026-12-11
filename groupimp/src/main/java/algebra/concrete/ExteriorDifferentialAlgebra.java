package algebra.concrete;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;

/** Finite Grassmann/CE-DGA foundations; CE ghost number equals exterior degree. */
public final class ExteriorDifferentialAlgebra extends ConcreteAlgebra<ExteriorDifferentialElement> {
    public ExteriorDifferentialAlgebra(ConcreteMathematics m) {
        super(carrier("ExteriorDGA(Q)",ExteriorDifferentialElement.class,"Finite degree-one Grassmann DGA with checked differential",a->true),m.unit);
        closed("add",true,ExteriorDifferentialElement::add); closed("multiply",true,ExteriorDifferentialElement::multiply);
        unary("differential",algebra(),algebra(),false,ExteriorDifferentialElement::differential);
        unary("value",algebra(),m.exterior.algebra(),false,ExteriorDifferentialElement::value);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,ExteriorDifferentialElement::scale);
        binary("grade",algebra(),m.naturals.algebra(),algebra(),false,(a,k)->a.grade(k.compareTo(BigInteger.valueOf(8))>0?9:k.intValue()));
        unary("is-cocycle",algebra(),m.booleans.algebra(),false,a->a.differential().value().isZero());
        unary("is-boundary",algebra(),m.booleans.algebra(),false,ExteriorDifferentialElement::isBoundary);
        flat("cohomology-representatives",algebra(),m.naturals.algebra(),algebra(),true,(a,k)->a.cohomologyRepresentatives(k.compareTo(BigInteger.valueOf(8))>0?9:k.intValue()));
        binary("cohomology-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,k)->BigInteger.valueOf(a.cohomologyRepresentatives(k.compareTo(BigInteger.valueOf(8))>0?9:k.intValue()).size()));
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,ExteriorDifferentialElement::equals);
        binary("from-differential",m.rectangularMatrices.algebra(),m.exterior.algebra(),algebra(),true,(a,v)->{
            int n=v.dimension(); if(n>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"DGA generator limit 8");
            if(a.rows()!=Math.max(1,n)||a.columns()!=(1<<n)) throw MathFailure.invalid("DGA differential rows n (one zero row if n=0), columns 2^n");
            List<RationalExterior> images=new ArrayList<>();
            if(n==0&&!a.isZero()) throw MathFailure.invalid("Zero-generator DGA differential must be zero");
            for(int i=0;i<n;i++) { Map<Integer,Rational> row=new TreeMap<>(); for(int j=0;j<(1<<n);j++) row.put(j,a.get(i,j)); images.add(new RationalExterior(n,row)); }
            return new ExteriorDifferentialElement(images,v);
        });
        unary("berezin-integral",m.exterior.algebra(),m.rationals.algebra(),false,a->a.coefficients().getOrDefault((1<<a.dimension())-1,Rational.ZERO));
        binary("left-grassmann-derivative",m.exterior.algebra(),m.naturals.algebra(),m.exterior.algebra(),true,(a,k)->{
            if(k.compareTo(BigInteger.valueOf(a.dimension()))>=0) throw MathFailure.undefined("Grassmann generator index out of range");
            Rational[] v=new Rational[a.dimension()]; Arrays.fill(v,Rational.ZERO); v[k.intValue()]=Rational.ONE; return a.interior(new RationalVector(v));
        });
        law("Every exterior generator has integer degree and ghost number +1; d(theta_i) has degree 2; n<=8, exact Q.");
        law("d is the unique odd derivation with the supplied images; d^2 checked on generators. For d c^a=-1/2 f^a_bc c^b c^c this is the Chevalley-Eilenberg/ghost BRST complex.");
        law("Cohomology returns chosen rational representatives modulo boundaries, not a physical state selection. No antighost, BV or general constrained-system claim.");
    }
}
