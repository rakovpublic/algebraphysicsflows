package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Campaign 34 / package A: finite-dimensional non-associative algebras over Q by sparse structure constants (native O, Dixon, Two-Tier tables). */
public final class NonAssociativeStructureAlgebra extends ConcreteAlgebra<SparseAlgebra> {
    public NonAssociativeStructureAlgebra(ConcreteMathematics m) {
        super(carrier("NAAlgebra(Q)",SparseAlgebra.class,"Finite-dimensional rational algebra given by exact sparse structure constants e_i e_j = sum c_ij^k e_k (dimension <= 160)",a->a.dimension()>=1),m.unit);
        constant("octonions",SparseAlgebra.octonions()); constant("quaternions",SparseAlgebra.quaternions()); constant("gaussian",SparseAlgebra.gaussian());
        unary("dixon",unit(),algebra(),false,u->SparseAlgebra.dixon());
        unary("two-tier",unit(),algebra(),false,u->SparseAlgebra.twoTier());
        unary("symmetric-matrix-jordan",m.naturals.algebra(),algebra(),true,k->SparseAlgebra.symmetricMatrixJordan(small(k,1,4,"Matrix size")));
        unary("from-structure-matrix",m.rectangularMatrices.algebra(),algebra(),true,Campaign34Inputs::fromStructure);
        unary("structure-matrix",algebra(),m.rectangularMatrices.algebra(),false,Campaign34Inputs::structure);
        unary("dimension",algebra(),m.naturals.algebra(),false,a->nat(a.dimension()));
        binary("product",algebra(),m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),true,(a,xy)->{ if(xy.rows()!=2||xy.columns()!=a.dimension()) throw MathFailure.invalid("Two rows x,y of the algebra dimension"); List<Rational[]> r=rowList(xy); return new RationalVector(a.multiply(r.get(0),r.get(1))); });
        binary("associator",algebra(),m.rectangularMatrices.algebra(),m.finiteVectors.algebra(),true,(a,xyz)->{ if(xyz.rows()!=3||xyz.columns()!=a.dimension()) throw MathFailure.invalid("Three rows x,y,z of the algebra dimension"); List<Rational[]> r=rowList(xyz); return new RationalVector(a.associator(r.get(0),r.get(1),r.get(2))); });
        binary("satisfies-identity",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,(a,k)->a.satisfies(identity(k)));
        binary("first-violation",algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,(a,k)->{ int[] v=a.firstViolation(identity(k),null); if(v==null) throw MathFailure.undefined("The identity holds on all basis tuples"); return ints(v); });
        binary("in-variety",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,(a,k)->a.belongsTo(variety(k)));
        unary("is-associative",algebra(),m.booleans.algebra(),false,a->a.belongsTo(SparseAlgebra.Variety.ASSOCIATIVE));
        unary("is-alternative",algebra(),m.booleans.algebra(),false,a->a.belongsTo(SparseAlgebra.Variety.ALTERNATIVE));
        unary("is-jordan",algebra(),m.booleans.algebra(),false,a->a.belongsTo(SparseAlgebra.Variety.JORDAN));
        unary("is-lie",algebra(),m.booleans.algebra(),false,a->a.belongsTo(SparseAlgebra.Variety.LIE));
        unary("nonzero-associator-count",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.nonzeroAssociatorCount()));
        unary("associator-span-dimension",algebra(),m.naturals.algebra(),false,a->nat(a.associatorSpanDimension()));
        binary("nucleus-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,k)->nat(a.nucleus(nucleus(k)).size()));
        binary("nucleus-basis",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(a,k)->basisRows(a.nucleus(nucleus(k)),"Nucleus"));
        unary("derivation-dimension",algebra(),m.naturals.algebra(),true,a->nat(a.derivations().size()));
        binary("is-derivation",algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,(a,d)->{ if(d.rows()!=a.dimension()||d.columns()!=a.dimension()) throw MathFailure.invalid("Square matrix of the algebra dimension"); return a.isDerivation(d); });
        binary("is-automorphism",algebra(),m.rectangularMatrices.algebra(),m.booleans.algebra(),true,(a,g)->{ if(g.rows()!=a.dimension()||g.columns()!=a.dimension()) throw MathFailure.invalid("Square matrix of the algebra dimension"); return a.isAutomorphism(g); });
        binary("ideal-generated-dimension",algebra(),m.rectangularMatrices.algebra(),m.naturals.algebra(),true,(a,s)->{ if(s.columns()!=a.dimension()) throw MathFailure.invalid("Seed rows of the algebra dimension"); return nat(a.idealGenerated(rowList(s)).dimension()); });
        binary("subalgebra-generated-dimension",algebra(),m.rectangularMatrices.algebra(),m.naturals.algebra(),true,(a,s)->{ if(s.columns()!=a.dimension()) throw MathFailure.invalid("Seed rows of the algebra dimension"); return nat(a.subalgebraGenerated(rowList(s)).dimension()); });
        binary("quotient",algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,s)->{ if(s.columns()!=a.dimension()) throw MathFailure.invalid("Ideal rows of the algebra dimension"); return a.quotient(rowList(s)); });
        closed("tensor",true,SparseAlgebra::tensor);
        unary("opposite",algebra(),algebra(),false,SparseAlgebra::opposite);
        unary("commutator-algebra",algebra(),algebra(),false,SparseAlgebra::commutatorAlgebra);
        unary("jordan-symmetrization",algebra(),algebra(),false,SparseAlgebra::jordanSymmetrization);
        unary("left-multiplicativity-defect-rank",algebra(),m.naturals.algebra(),true,a->nat(a.leftMultiplicativityDefectRank()));
        binary("multiplication-algebra-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(a,cap)->nat(a.multiplicationAlgebraDimension(small(cap,1,20000,"Dimension cap"))));
        law("Identities are checked exactly on all basis tuples (multilinear identities and their linearisations); a failing tuple is returned by first-violation. Identity indices: 0 associative, 1 left alternative, 2 right alternative, 3 flexible, 4 commutative, 5 anticommutative, 6 Jacobi, 7 Jordan. Variety indices: 0 associative, 1 alternative, 2 flexible, 3 commutative, 4 Lie, 5 Jordan.");
        law("Nucleus indices: 0 left, 1 middle, 2 right, 3 nucleus, 4 commutative centre, 5 centre; each is the exact null space of the corresponding linear associator/commutator conditions over basis elements.");
        law("Derivations are the exact null space of D(e_i e_j) = D(e_i) e_j + e_i D(e_j) (n <= 64); the native octonion table has Der(O) of dimension 14 and the native Dixon table Der of dimension 34; these are computed, not assumed. No gauge group is selected by these computations.");
        law("quotient requires a two-sided ideal (MathFailure.undefined otherwise); tensor products are formed on structure constants with dimension <= 160.");
    }
}
