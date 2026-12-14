package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.ExactGradedComplex;
import mathematics.representation.MatrixLieAlgebra;
import mathematics.representation.PolynomialLieInvariants;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/**
 * Session 58 (T1393, T1395, T1398, T1416): representation theory of MatrixLie(Q) — representation checks, intertwiners, invariant bilinear forms,
 * invariant subspaces, rational isotypic decomposition, equivalence certificates, polynomial invariants/covariants/Hilbert functions, stabilisers and
 * exact Chevalley-Eilenberg cohomology; plus explicit cochain complexes from a total differential.
 */
final class MatrixLieRepresentationSession58Operations {
    private MatrixLieRepresentationSession58Operations() {}
    static RationalMatrix rows(List<Rational[]> r) { if(r.isEmpty()) throw MathFailure.undefined("Empty result"); return new RationalMatrix(r.toArray(new Rational[0][])); }
    static RationalMatrix vecRows(List<RationalVector> r) { if(r.isEmpty()) throw MathFailure.undefined("Empty result"); Rational[][] a=new Rational[r.size()][]; for(int i=0;i<a.length;i++) { a[i]=new Rational[r.get(i).dimension()]; for(int j=0;j<a[i].length;j++) a[i][j]=r.get(i).get(j); } return new RationalMatrix(a); }
    static void register(MatrixLieRepresentationAlgebra a,ConcreteMathematics m) {
        a.binary("is-representation",a.algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,(l,st)->l.isRepresentation(blocks(st)));
        a.binary("intertwiner-dimension",a.algebra(),m.rectangularMatrices.algebra(),m.naturals.algebra(),true,(l,st)->nat(l.intertwiners(blocks(st)).size()));
        a.binary("intertwiner-basis",a.algebra(),m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,(l,st)->stack(l.intertwiners(blocks(st)),"Intertwiner space"));
        a.unary("invariant-bilinear-forms",a.algebra(),m.rectangularMatrices.algebra(),true,l->stack(l.invariantBilinearForms(false),"Invariant bilinear forms"));
        a.unary("invariant-symmetric-forms-dimension",a.algebra(),m.naturals.algebra(),true,l->nat(l.invariantBilinearForms(true).size()));
        a.binary("is-invariant-subspace",a.algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,MatrixLieAlgebra::isInvariantSubspace);
        a.binary("restrict-to-subspace",a.algebra(),m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),true,(l,c)->stack(l.restrictTo(c),"Restricted representation"));
        a.unary("commutant-centre-dimension",a.algebra(),m.naturals.algebra(),true,l->nat(l.commutantCentre().size()));
        a.unary("isotypic-decomposition",a.algebra(),m.rectangularMatrices.algebra(),true,l->rows(l.isotypicDecomposition()));
        a.binary("equivalence-certificate",a.algebra(),m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),true,(l,st)->new RationalVector(l.equivalenceCertificate(blocks(st))));
        a.binary("polynomial-invariants",a.algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(l,d)->vecRows(PolynomialLieInvariants.invariants(l,small(d,0,12,"Degree"))));
        a.binary("invariant-hilbert-function",a.algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,(l,d)->ints(PolynomialLieInvariants.hilbert(l,small(d,0,12,"Maximal degree"))));
        a.binary("polynomial-covariants-dimension",a.algebra(),m.rectangularMatrices.algebra(),m.naturals.algebra(),true,(l,st)->{ List<RationalMatrix> b=blocks(st); if(b.size()<1) throw MathFailure.invalid("Stack [degree as 1x1? no: target representation blocks]"); return nat(PolynomialLieInvariants.covariants(l,b,1).size()); });
        a.binary("invariant-product-closure",a.algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(l,dd)->{ int[] p=pair(dd); return nat(PolynomialLieInvariants.productClosure(l,p[0],p[1])); });
        a.binary("stabilizer-at-point",a.algebra(),m.finiteVectors.algebra(),m.rectangularMatrices.algebra(),true,(l,v)->{ Rational[] x=new Rational[v.dimension()]; for(int i=0;i<x.length;i++) x[i]=v.get(i); List<Rational[]> r=PolynomialLieInvariants.stabilizerAt(l,x); if(r.isEmpty()) throw MathFailure.undefined("Trivial stabiliser"); return rows(r); });
        a.unary("chevalley-eilenberg-betti",a.algebra(),m.finiteVectors.algebra(),true,l->{ if(l.dimension()==0||l.dimension()>14) throw MathFailure.undefined("Chevalley-Eilenberg complex needs 1 <= dim <= 14"); ExactGradedComplex c=ExactGradedComplex.chevalleyEilenberg(ExactGradedComplex.structure(l),l.dimension()); if(c.squareDefects()!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"d^2 != 0"); int[] b=new int[l.dimension()+1]; for(int[] r:c.cohomology()) b[r[0]]=r[5]; return ints(b); });
        a.binary("graded-complex-cohomology",m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),m.rectangularMatrices.algebra(),true,(tot,ld)->{ int[] x=Campaign32Inputs.ints(ld); if(x.length<2) throw MathFailure.invalid("(lowest degree, dim_lo, dim_lo+1, ...)"); ExactGradedComplex c=ExactGradedComplex.fromTotal(tot,x[0],Arrays.copyOfRange(x,1,x.length)); if(c.squareDefects()!=0) throw MathFailure.undefined("Total differential does not square to zero ("+c.squareDefects()+" defects)"); List<Rational[]> r=new ArrayList<>(); for(int[] y:c.cohomology()) { Rational[] q=new Rational[y.length]; for(int i=0;i<y.length;i++) q[i]=Rational.of(y[i]); r.add(q); } return rows(r); });
        a.unary("anticommutation-defects",m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),true,st->{ List<RationalMatrix> b=blocks(st); if(b.size()!=2) throw MathFailure.invalid("Stack [d1; d2]"); return ints(ExactGradedComplex.anticommutation(b.get(0),b.get(1))); });
        a.law("Lists of square matrices are vertically stacked blocks. is-representation checks rho([X_a, X_b]) = [rho(X_a), rho(X_b)] on the basis; intertwiners solve X rho_L(x) = rho(x) X exactly; isotypic-decomposition rows = [dim V_i, degree of the centre field, dim End, dim End / degree, flag invariant, minimal polynomial coefficients of a generic central element].");
        a.law("polynomial-invariants returns coefficient rows over the degree-d monomials (lexicographic exponent order, <= 6000 monomials) annihilated by every induced derivation; invariant-hilbert-function = dimensions for degrees 0..D; chevalley-eilenberg-betti uses the exact complex Lambda^k g* with d^2 = 0 verified, e.g. su(2): (1,0,0,1).");
        a.law("graded-complex-cohomology splits a total differential into its degree blocks (dims supplied), verifies d^2 = 0 and returns rows [k, dim, rank d_k, dim Z, dim B, dim H].");
    }
}
