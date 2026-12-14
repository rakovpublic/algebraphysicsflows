package mathematics.structures;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.numbers.MultiQuadraticNumber;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 58 (T1393/T1394): exact scalar-field extensions as a thin, canonical layer over the existing {@link NumberFieldElement} engine (no second
 * number-field engine). A quadratic field is represented canonically as Q[x]/(x^2 - c) with c the squarefree square class of the radicand, so two
 * radicands define the same field object iff they have the same square class; a rational square radicand gives Q itself as Q[x]/(x - s).
 * Coercions are explicit (rationals are constants of a named field; elements of different fields never mix silently).
 */
public final class ExactScalarExtension {
    private ExactScalarExtension() {}

    /** Squarefree integer square class of a nonzero rational (sign kept). */
    public static BigInteger squareClass(Rational q) { return MultiQuadraticNumber.squareClass(q); }
    public static boolean isRationalSquare(Rational q) { return q.signum()>=0&&(q.signum()==0||squareClass(q).equals(BigInteger.ONE)); }
    /** Rational s >= 0 with s^2 = q, or null. */
    public static Rational rationalSqrt(Rational q) {
        if(q.signum()<0) return null; if(q.signum()==0) return Rational.ZERO;
        BigInteger a=q.numerator(), b=q.denominator(), ra=a.sqrt(), rb=b.sqrt(); return ra.multiply(ra).equals(a)&&rb.multiply(rb).equals(b)?new Rational(ra,rb):null;
    }
    /** The canonical field Q(sqrt q): Q[x]/(x^2 - class(q)), or Q = Q[x]/(x - sqrt q) when q is a nonzero rational square. */
    public static NumberFieldElement.Field quadraticField(Rational q) {
        if(q.signum()==0) throw MathFailure.invalid("sqrt(0) generates Q; supply a nonzero radicand");
        Rational s=rationalSqrt(q); if(s!=null) return new NumberFieldElement.Field(new Polynomial(s.negate(),Rational.ONE));
        BigInteger c=squareClass(q); return new NumberFieldElement.Field(new Polynomial(Rational.of(c).negate(),Rational.ZERO,Rational.ONE));
    }
    /** The element sqrt(q) of {@link #quadraticField(Rational)} with the canonical sign (positive multiple of the generator). */
    public static NumberFieldElement sqrt(Rational q) {
        NumberFieldElement.Field k=quadraticField(q); if(k.degree()==1) return k.generator();
        Rational t=rationalSqrt(q.divide(Rational.of(squareClass(q)))); if(t==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Square-class cofactor is not a square");
        return k.generator().scale(t);
    }
    /** All square roots of q lying in K (0, 1 or 2 elements), by exact root finding over K. */
    public static List<NumberFieldElement> sqrtIn(NumberFieldElement.Field k,Rational q) {
        if(q.signum()==0) return Collections.singletonList(k.constant(Rational.ZERO));
        return NumberFieldElement.rootsIn(k,new Polynomial(q.negate(),Rational.ZERO,Rational.ONE));
    }
    public static boolean containsSqrt(NumberFieldElement.Field k,Rational q) { return !sqrtIn(k,q).isEmpty(); }
    /** Exact compatibility: two elements may be combined only if their fields are identical (same canonical modulus). */
    public static boolean compatible(NumberFieldElement a,NumberFieldElement b) { return a.field().equals(b.field()); }
    /** Coerce a rational into K (the only implicit-free coercion: Q embeds uniquely in every field). */
    public static NumberFieldElement coerce(NumberFieldElement.Field k,Rational q) { return k.constant(q); }
    /** Every embedding K -> L, as images of the generator of K (existing exact root finding). */
    public static List<NumberFieldElement> embeddings(NumberFieldElement.Field k,NumberFieldElement.Field l) { return NumberFieldElement.embeddings(k,l); }
    /** Exact check that g (in L) defines a field homomorphism K -> L, i.e. m_K(g) = 0. */
    public static boolean isEmbedding(NumberFieldElement.Field k,NumberFieldElement g) { return NumberFieldElement.evaluate(k.modulus(),g).isZero(); }
    /** Image of x in K under the homomorphism sending the generator of K to g; rejects g that is not a root of the modulus. */
    public static NumberFieldElement embed(NumberFieldElement x,NumberFieldElement g) { if(!isEmbedding(x.field(),g)) throw MathFailure.undefined("Not an embedding: the image of the generator is not a root of "+x.field().modulus()); return NumberFieldElement.image(x,g); }
    /**
     * Certificate of an element: [degree of K, norm N_{K/Q}(x), trace Tr_{K/Q}(x), degree of the minimal polynomial, its coefficients c_0..c_(deg-1) (padded
     * by zero up to 4 entries)]. All exact.
     */
    public static Rational[] certificate(NumberFieldElement x) {
        Polynomial mp=x.minimalPolynomial(); Rational[] out=new Rational[8]; Arrays.fill(out,Rational.ZERO);
        out[0]=Rational.of(x.field().degree()); out[1]=x.norm(); out[2]=x.trace(); out[3]=Rational.of(mp.degree());
        for(int i=0;i<Math.min(4,mp.degree());i++) out[4+i]=mp.coefficient(i); return out;
    }
}
