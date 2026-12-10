package algebra.concrete;

import algebra.imp.Algebra;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;

/** D1/D2/D3: semi-free graded-commutative DGAs (CE, Koszul-Tate, BV/BRST) with exact piecewise cohomology. */
public final class SemiFreeDGAAlgebra extends ConcreteAlgebra<SemiFreeDGA> {
    public SemiFreeDGAAlgebra(ConcreteMathematics m,Algebra<SuperPolynomial> poly) {
        super(carrier("SemiFreeDGA(Q)",SemiFreeDGA.class,"Element of a semi-free graded-commutative DGA over Q with verified d^2=0",a->true),m.unit);
        closed("add",true,SemiFreeDGA::add); closed("multiply",true,SemiFreeDGA::multiply); closed("tensor",true,SemiFreeDGA::tensor);
        closed("leibniz-defect",true,SemiFreeDGA::leibnizDefect);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,SemiFreeDGA::scale);
        unary("differential",algebra(),algebra(),false,SemiFreeDGA::differential);
        unary("unit",algebra(),algebra(),false,SemiFreeDGA::unit);
        binary("generator",algebra(),m.naturals.algebra(),algebra(),true,(x,n)->x.generator(index(n,SuperPolynomial.MAX_VARIABLES-1)));
        unary("value",algebra(),poly,false,SemiFreeDGA::value);
        binary("with-value",algebra(),poly,algebra(),true,SemiFreeDGA::with);
        unaryFlat("generator-differentials",algebra(),poly,false,x->x.presentation().differential());
        binary("differential-matrix",algebra(),m.finiteVectors.algebra(),m.rectangularMatrices.algebra(),true,(x,v)->{int[] p=pair(v);return new RationalMatrix(nonEmpty(x.differentialMatrix(p[0],p[1])));});
        binary("cohomology-dimension",algebra(),m.finiteVectors.algebra(),m.naturals.algebra(),true,(x,v)->{int[] p=pair(v);return nat(x.cohomologyDimension(p[0],p[1]));});
        flat("cohomology-basis",algebra(),m.finiteVectors.algebra(),algebra(),true,(x,v)->{int[] p=pair(v);return x.cohomologyBasis(p[0],p[1]);});
        unary("primitive",algebra(),algebra(),true,SemiFreeDGA::primitive);
        unary("is-cocycle",algebra(),m.booleans.algebra(),false,SemiFreeDGA::isCocycle);
        unary("is-coboundary",algebra(),m.booleans.algebra(),true,SemiFreeDGA::isCoboundary);
        binary("koszul-tate",m.polynomialMaps.algebra(),m.rectangularMatrices.algebra(),algebra(),true,SemiFreeDGA::koszulTate);
        binary("kill-cohomology",algebra(),m.finiteVectors.algebra(),algebra(),true,(x,v)->{int[] a=pair(v);return x.killCohomology(a[0],a[1]);});
        binary("koszul-tate-automatic",m.polynomialMaps.algebra(),m.finiteVectors.algebra(),algebra(),true,(g,v)->{int[] a=pair(v);return SemiFreeDGA.koszulTateAutomatic(g,a[0],a[1]);});
        unary("koszul-tate-irreducible",m.polynomialMaps.algebra(),algebra(),true,g->SemiFreeDGA.koszulTate(g,null));
        unary("from-master-action",poly,algebra(),true,SemiFreeDGA::fromMasterAction);
        unary("to-exterior",algebra(),m.exteriorDGA.algebra(),true,SemiFreeDGA::toExterior);
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,SemiFreeDGA::equals);
        law("A presentation is accepted only when each d(x_i) is homogeneous of degree deg+1, odd, with one uniform weight shift, and d^2 vanishes on every generator (d^2 is a derivation, so d^2=0 globally).");
        law("Cohomology is computed exactly in a (degree,weight) piece (finite because weights are >=1); it is the algebraic cohomology of the represented complex, not a physical-state space. Piece bound 600 monomials.");
        law("kill-cohomology (degree k, weight bound W): Tate's process adjoining y with dy=z for a basis of H^k in weights 1..W, certified H^k=0 there afterwards (<=24 generators); koszul-tate-automatic (stages s, weight bound W) starts from the irreducible stage and kills H_{-1}..H_{-s}, detecting reducibility automatically.");
        law("koszul-tate: antighosts P_a (degree -1) with dP_a=G_a and reducibility antighosts P_alpha (degree -2) with dP_alpha=sum Z_alpha^a P_a; from-master-action: s=(S,-) after checking (S,S)=0.");
    }
    private static mathematics.numbers.Rational[][] nonEmpty(mathematics.numbers.Rational[][] a) { if(a.length==0||a[0].length==0) throw mathematics.core.MathFailure.undefined("Differential piece is zero-dimensional"); return a; }
}
