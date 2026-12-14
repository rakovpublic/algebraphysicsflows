package algebra.concrete;

import mathematics.calculus.Polynomial;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.numbers.PolynomialFactorization;
import mathematics.core.MathFailure;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** G4: algebraic number fields Q[x]/(m) with exact arithmetic, Zassenhaus/Trager factorization, embeddings, composita, splitting fields and Galois data. */
public final class NumberFieldAlgebra extends ConcreteAlgebra<NumberFieldElement> {
    public NumberFieldAlgebra(ConcreteMathematics m) {
        super(carrier("NumberField(Q)",NumberFieldElement.class,"Element of an algebraic number field Q[x]/(m), m monic and proved irreducible (degree<=24)",a->true),m.unit);
        unary("generator",m.polynomials.algebra(),algebra(),true,p->new NumberFieldElement.Field(p).generator());
        NumberFieldSession58Operations.register(this,m);
        binary("element",m.polynomials.algebra(),m.polynomials.algebra(),algebra(),true,(mod,p)->new NumberFieldElement.Field(mod).fromPolynomial(p));
        binary("with-coordinates",algebra(),m.finiteVectors.algebra(),algebra(),true,(x,v)->new NumberFieldElement(x.field(),v));
        binary("constant",algebra(),m.rationals.algebra(),algebra(),false,(x,q)->x.field().constant(q));
        closed("add",true,NumberFieldElement::add); closed("subtract",true,NumberFieldElement::subtract); closed("multiply",true,NumberFieldElement::multiply); closed("divide",true,NumberFieldElement::divide);
        unary("negate",algebra(),algebra(),false,NumberFieldElement::negate); unary("inverse",algebra(),algebra(),true,NumberFieldElement::inverse);
        binary("power",algebra(),m.integers.algebra(),algebra(),true,(x,k)->x.pow(k.intValueExact()));
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,NumberFieldElement::coordinates);
        unary("modulus",algebra(),m.polynomials.algebra(),false,x->x.field().modulus());
        unary("field-degree",algebra(),m.naturals.algebra(),false,x->nat(x.field().degree()));
        unary("norm",algebra(),m.rationals.algebra(),false,NumberFieldElement::norm);
        unary("trace",algebra(),m.rationals.algebra(),false,NumberFieldElement::trace);
        unary("minimal-polynomial",algebra(),m.polynomials.algebra(),true,NumberFieldElement::minimalPolynomial);
        unary("characteristic-polynomial",algebra(),m.polynomials.algebra(),true,NumberFieldElement::characteristicPolynomial);
        unary("multiplication-matrix",algebra(),m.rectangularMatrices.algebra(),false,NumberFieldElement::multiplicationMatrix);
        binary("evaluate",m.polynomials.algebra(),algebra(),algebra(),false,NumberFieldElement::evaluate);
        binary("image",algebra(),algebra(),algebra(),true,(x,g)->{ if(!NumberFieldElement.evaluate(x.field().modulus(),g).isZero()) throw MathFailure.undefined("Second argument must be a root of the first field's modulus (an embedding)"); return NumberFieldElement.image(x,g);});
        binaryFlatRoots(m);
        unaryFlat("automorphisms",algebra(),algebra(),true,x->NumberFieldElement.automorphisms(x.field()));
        unary("is-normal",algebra(),m.booleans.algebra(),true,x->NumberFieldElement.automorphisms(x.field()).size()==x.field().degree());
        flat("embeddings",algebra(),algebra(),algebra(),true,(k,l)->NumberFieldElement.embeddings(k.field(),l.field()));
        flat("compositum",algebra(),algebra(),algebra(),true,(k,l)->Arrays.asList(NumberFieldElement.compositum(k.field(),l.field())));
        flat("extend",algebra(),m.polynomials.algebra(),algebra(),true,(k,f)->Arrays.asList(NumberFieldElement.extend(k.field(),NumberFieldElement.lift(k.field(),f))));
        unaryFlat("splitting-roots",m.polynomials.algebra(),algebra(),true,NumberFieldElement::splittingRoots);
        unary("splitting-degree",m.polynomials.algebra(),m.naturals.algebra(),true,p->{List<NumberFieldElement> r=NumberFieldElement.splittingRoots(p);return nat(r.isEmpty()?1:r.get(0).field().degree());});
        unary("galois-group-order",m.polynomials.algebra(),m.naturals.algebra(),true,p->nat(NumberFieldElement.galoisOrder(NumberFieldElement.galoisGroup(p))));
        unary("galois-group-is-abelian",m.polynomials.algebra(),m.booleans.algebra(),true,p->{String g=NumberFieldElement.galoisGroup(p);return g.startsWith("C")||g.equals("V4");});
        unary("discriminant",m.polynomials.algebra(),m.rationals.algebra(),true,NumberFieldElement::discriminant);
        unaryFlat("factor-over-Q",m.polynomials.algebra(),m.polynomials.algebra(),true,PolynomialFactorization::factor);
        flat("factor-degrees-over-field",algebra(),m.polynomials.algebra(),m.naturals.algebra(),true,(k,p)->{List<java.math.BigInteger> d=new ArrayList<>();for(List<NumberFieldElement> f:NumberFieldElement.factorOver(k.field(),NumberFieldElement.lift(k.field(),p)))d.add(nat(f.size()-1));Collections.sort(d);return d;});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,NumberFieldElement::equals);
        unary("integral-basis",algebra(),m.rectangularMatrices.algebra(),true,x->NumberFieldArithmetic.integralBasis(x.field()));
        unary("field-discriminant",algebra(),m.integers.algebra(),true,x->NumberFieldArithmetic.fieldDiscriminant(x.field()));
        unary("equation-order-index",algebra(),m.naturals.algebra(),true,x->NumberFieldArithmetic.equationOrderIndex(x.field()));
        unary("is-algebraic-integer",algebra(),m.booleans.algebra(),false,NumberFieldArithmetic::isIntegral);
        unary("galois-permutations",m.polynomials.algebra(),m.rectangularMatrices.algebra(),true,p->{List<int[]> g=NumberFieldArithmetic.galoisPermutations(p);mathematics.numbers.Rational[][] a=new mathematics.numbers.Rational[g.size()][];for(int i=0;i<g.size();i++){a[i]=new mathematics.numbers.Rational[g.get(i).length];for(int j=0;j<a[i].length;j++)a[i][j]=mathematics.numbers.Rational.of(g.get(i)[j]);}return new mathematics.linear.RationalMatrix(a);});
        unary("galois-is-solvable",m.polynomials.algebra(),m.booleans.algebra(),true,p->NumberFieldArithmetic.isSolvable(NumberFieldArithmetic.galoisPermutations(p)));
        unary("galois-is-cyclic",m.polynomials.algebra(),m.booleans.algebra(),true,p->NumberFieldArithmetic.isCyclic(NumberFieldArithmetic.galoisPermutations(p)));
        unaryFlat("galois-orbit-lengths",m.polynomials.algebra(),m.naturals.algebra(),true,p->{List<java.math.BigInteger> o=new ArrayList<>();for(int k:NumberFieldArithmetic.orbitLengths(NumberFieldArithmetic.galoisPermutations(p)))o.add(nat(k));return o;});
        law("integral-basis enlarges the monic equation order Z[d theta] at every p with p^2 | disc by integral elements of (1/p)O found in the trace-dual kernel mod p (p^k<=65536 candidates), with exact integer HNF; the result is p-maximal for all p (no further integral element exists in (1/p)O).");
        law("galois-permutations lists every permutation of the splitting roots induced by an automorphism of the splitting field (degree<=7, splitting degree<=24); the count is certified equal to [L:Q].");
        law("Fields Q[x]/(m) require m monic and proved irreducible (Kronecker for degree<=12, exact Zassenhaus otherwise, degree<=24); reducible moduli are rejected as INVALID_MEMBER, never treated as fields.");
        law("Factorization over Q: square-free decomposition, Cantor-Zassenhaus mod p, Hensel lifting beyond 2^{n+1} sum|a_i| and exhaustive recombination with exact trial division (degree<=40). Over K: Trager norms (char. polynomial of x on K[x]/(p)), bounded by deg(p)[K:Q]<=24.");
        law("compositum/extend return the images of the generators in a primitive-element field (a+s b, s<=12) built from the Kronecker-sum tensor algebra; splitting-roots collapses the root tower and returns all roots in one field; splitting-degree is |Gal|.");
        law("galois-group-order uses resolvents for irreducible degree<=4 (discriminant square class, resolvent cubic, Kappe-Warren C4/D4) and is cross-checked against splitting-degree in tests.");
    }
    private void binaryFlatRoots(ConcreteMathematics m) { flat("roots-in",algebra(),m.polynomials.algebra(),algebra(),true,(k,p)->NumberFieldElement.rootsIn(k.field(),p)); }
}
