package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.*;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Campaign 34 / package A: Eilenberg bimodules over finite non-associative algebras (split null extensions in a variety), intertwiners and irreducibility. */
public final class NonAssociativeBimoduleAlgebra extends ConcreteAlgebra<NonAssociativeBimodule> {
    public NonAssociativeBimoduleAlgebra(ConcreteMathematics m,NonAssociativeStructureAlgebra algebras) {
        super(carrier("NABimodule(Q)",NonAssociativeBimodule.class,"Finite rational bimodule M over a NAAlgebra(Q) A: left and right action matrices L_i, R_i for the basis of A (dim M <= 128)",b->b.dimension()>=1),m.unit);
        unary("regular",algebras.algebra(),algebra(),true,NonAssociativeBimodule::regular);
        binary("from-actions",algebras.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,st)->{ List<RationalMatrix> b=blocks(st); if(b.size()!=2*a.dimension()) throw MathFailure.invalid("Stack L_1..L_n then R_1..R_n"); return new NonAssociativeBimodule("actions",a,b.subList(0,a.dimension()),b.subList(a.dimension(),b.size())); });
        binary("lie-module",algebras.algebra(),m.rectangularMatrices.algebra(),algebra(),true,(a,st)->{ List<RationalMatrix> b=blocks(st); if(b.size()!=a.dimension()) throw MathFailure.invalid("Stack rho(e_1)..rho(e_n)"); return NonAssociativeBimodule.lieModule(a,b); });
        unary("dimension",algebra(),m.naturals.algebra(),false,b->nat(b.dimension()));
        unary("acting-algebra",algebra(),algebras.algebra(),false,NonAssociativeBimodule::algebra);
        unary("split-null-extension",algebra(),algebras.algebra(),true,NonAssociativeBimodule::splitNullExtension);
        binary("is-bimodule-for",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,(b,k)->b.isBimoduleFor(variety(k)));
        binary("module-law-violation",algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,(b,k)->{ int[] v=b.moduleLawViolation(identity(k)); if(v==null) throw MathFailure.undefined("The module law holds on all tuples"); return ints(v); });
        unary("left-multiplicativity-defect-rank",algebra(),m.naturals.algebra(),true,b->nat(b.leftMultiplicativityDefectRank()));
        unary("commutant-dimension",algebra(),m.naturals.algebra(),true,b->nat(b.commutant().size()));
        unaryFlat("commutant",algebra(),m.rectangularMatrices.algebra(),true,NonAssociativeBimodule::commutant);
        binary("intertwiner-dimension",algebra(),algebra(),m.naturals.algebra(),true,(x,y)->nat(x.intertwiners(y).size()));
        binary("isomorphic",algebra(),algebra(),m.booleans.algebra(),true,(x,y)->{ Object[] r=x.isomorphism(y); if(r[0]==NonAssociativeBimodule.Equivalence.UNDECIDED) throw MathFailure.undefined("Isomorphism undecided by the bounded search"); return r[0]==NonAssociativeBimodule.Equivalence.ISOMORPHIC; });
        binary("submodule-generated-dimension",algebra(),m.rectangularMatrices.algebra(),m.naturals.algebra(),true,(b,s)->{ if(s.columns()!=b.dimension()) throw MathFailure.invalid("Seed rows of the module dimension"); return nat(b.submoduleGenerated(rowList(s)).dimension()); });
        binary("restrict",algebra(),m.rectangularMatrices.algebra(),algebra(),true,(b,s)->{ if(s.columns()!=b.dimension()) throw MathFailure.invalid("Rows of the module dimension"); return b.restrict(rowList(s)); });
        binary("quotient",algebra(),m.rectangularMatrices.algebra(),algebra(),true,(b,s)->{ if(s.columns()!=b.dimension()) throw MathFailure.invalid("Rows of the module dimension"); return b.quotient(rowList(s)); });
        unary("annihilator-dimension",algebra(),m.naturals.algebra(),true,b->nat(b.annihilator().size()));
        closed("direct-sum",true,NonAssociativeBimodule::directSum);
        binary("twist",algebra(),m.rectangularMatrices.algebra(),algebra(),true,NonAssociativeBimodule::twist);
        unary("multiplication-algebra-dimension",algebra(),m.naturals.algebra(),true,b->nat(b.multiplicationAlgebraDimension()));
        unary("is-irreducible",algebra(),m.booleans.algebra(),true,b->{ Object[] r=b.irreducibility(); if(r[0]==NonAssociativeBimodule.Irreducibility.UNDECIDED) throw MathFailure.undefined("Irreducibility undecided (no split Norton factor and no semisimple division-commutant certificate)"); return r[0]==NonAssociativeBimodule.Irreducibility.IRREDUCIBLE; });
        unary("reducibility-witness",algebra(),m.rectangularMatrices.algebra(),true,b->{ Object[] r=b.irreducibility(); if(r[0]!=NonAssociativeBimodule.Irreducibility.REDUCIBLE) throw MathFailure.undefined("No proper submodule: "+r[0]); @SuppressWarnings("unchecked") List<Rational[]> w=(List<Rational[]>)r[1]; return basisRows(w,"Witness"); });
        unary("endomorphism-type-code",algebra(),m.naturals.algebra(),true,b->typeCode(b.endomorphismType()));
        // Session 41 (T938): independent signed-orbit commutants and the order-zero dimension obstruction.
        unary("monomial-commutant-dimensions",algebra(),m.finiteVectors.algebra(),true,b->ints(b.monomialCommutantDimensions()));
        unary("left-action-span-dimension",algebra(),m.naturals.algebra(),true,b->nat(b.leftActionSpanDimension()));
        unary("left-commutant-dimension",algebra(),m.naturals.algebra(),true,b->nat(b.leftCommutantDimension()));
        unary("left-order-zero-obstructed",algebra(),m.booleans.algebra(),true,NonAssociativeBimodule::leftOrderZeroObstructed);
        law("monomial-commutant-dimensions counts signed orbits of matrix units (independent of elimination) for +-1 monomial actions: [both actions, left only, right only]. For the regular Dixon bimodule it is [2,8,8] (End = Q(i), left commutant = right nucleus multiplications Q(i) x H^op); the Session 40/Campaign 34 value 16 was the commutant of the derivation Lie algebra Der n so(64), not of the bimodule.");
        law("left-order-zero-obstructed is true when dim span{L_a} exceeds dim of the left commutant: then for every invertible real-linear or antilinear J some [L_a, J L_b J^-1] is nonzero (b -> J L_b J^-1 is injective and order zero would force it into the commutant).");
        law("Bimodule laws follow Eilenberg: M is an A-bimodule in a variety iff the split null extension A + M (with M.M = 0) lies in that variety; only the identities with exactly one module argument are tested, exactly on basis tuples.");
        law("Intertwiners/commutant are exact null spaces of T L_i = L'_i T, T R_i = R'_i T; isomorphic returns true only with an explicit invertible intertwiner and false only from a Hom-dimension or dimension invariant (undefined otherwise).");
        law("is-irreducible uses Norton's criterion (MeatAxe) over Q with exact factorisation of minimal polynomials, module dimension <= 40, falling back to Dickson semisimplicity of the multiplication algebra plus a certified division commutant (needed when End is C or H); a reducible answer carries a proper submodule witness. Endomorphism type codes: 1 real, 2 complex, 4 quaternionic, 5 split, 6 not a division algebra, 0 undetermined.");
        law("The multiplication algebra is the associative span of all L_i, R_i in End(M); for the regular octonion bimodule it is all of End(O) (dimension 64) although O is not associative.");
    }
}
