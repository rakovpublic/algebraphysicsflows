package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.structures.ExactScalarExtension;
import mathematics.structures.NumberFieldElement;
import static algebra.concrete.Campaign32Inputs.*;

/** Session 58 (T1391): exact scalar extensions of NumberField(Q): canonical quadratic fields, square classes, square roots in a given field, certified embeddings. */
final class NumberFieldSession58Operations {
    private NumberFieldSession58Operations() {}
    static void register(NumberFieldAlgebra a,ConcreteMathematics m) {
        a.unary("square-class",m.rationals.algebra(),m.integers.algebra(),true,ExactScalarExtension::squareClass);
        a.unary("is-rational-square",m.rationals.algebra(),m.booleans.algebra(),false,ExactScalarExtension::isRationalSquare);
        a.unary("quadratic-field-of",m.rationals.algebra(),a.algebra(),true,q->ExactScalarExtension.quadraticField(q).generator());
        a.unary("square-root",m.rationals.algebra(),a.algebra(),true,ExactScalarExtension::sqrt);
        a.binary("square-root-in",a.algebra(),m.rationals.algebra(),a.algebra(),true,(x,q)->{ java.util.List<NumberFieldElement> r=ExactScalarExtension.sqrtIn(x.field(),q); if(r.isEmpty()) throw MathFailure.undefined("No square root of "+q+" in "+x.field()); return r.get(0); });
        a.binary("contains-square-root",a.algebra(),m.rationals.algebra(),m.booleans.algebra(),true,(x,q)->ExactScalarExtension.containsSqrt(x.field(),q));
        a.binary("same-field",a.algebra(),a.algebra(),m.booleans.algebra(),false,ExactScalarExtension::compatible);
        a.binary("coerce-rational",a.algebra(),m.rationals.algebra(),a.algebra(),false,(x,q)->ExactScalarExtension.coerce(x.field(),q));
        a.binary("is-embedding",a.algebra(),a.algebra(),m.booleans.algebra(),true,(x,g)->ExactScalarExtension.isEmbedding(x.field(),g));
        a.binary("embed",a.algebra(),a.algebra(),a.algebra(),true,ExactScalarExtension::embed);
        a.binary("embedding-count",a.algebra(),a.algebra(),m.naturals.algebra(),true,(x,y)->nat(ExactScalarExtension.embeddings(x.field(),y.field()).size()));
        a.unary("extension-certificate",a.algebra(),m.finiteVectors.algebra(),true,x->new RationalVector(ExactScalarExtension.certificate(x)));
        a.law("quadratic-field-of q returns the generator of the canonical field Q[x]/(x^2 - s) with s the square-free class of q (Q itself, x - 1, when q is a rational square); square-root returns sqrt(q) in that field; square-root-in never adjoins: it is UNDEFINED when the given field has no square root of q.");
        a.law("Fields are never identified implicitly: same-field compares moduli exactly; embed requires a certified embedding (the image of the generator is a root of the source modulus, else UNDEFINED). extension-certificate = [degree, norm, trace, minpoly degree, minpoly coefficients c0..c3].");
    }
}
