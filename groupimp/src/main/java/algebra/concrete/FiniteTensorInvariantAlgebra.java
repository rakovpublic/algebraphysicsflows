package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.representation.FiniteMatrixGroup;
import java.math.BigInteger;
import java.util.*;
import static algebra.concrete.Campaign32Inputs.*;
import static algebra.concrete.Campaign34Inputs.*;

/** Campaign 34 / crystallographic share: invariant tensors of finite rational matrix groups (point groups, signed-permutation automorphisms of O). */
public final class FiniteTensorInvariantAlgebra extends ConcreteAlgebra<FiniteMatrixGroup> {
    public FiniteTensorInvariantAlgebra(ConcreteMathematics m) {
        super(carrier("FiniteMatrixGroup(Q)",FiniteMatrixGroup.class,"Finite group of invertible rational n x n matrices (n <= 8, order <= 5000) closed exactly from generators",g->g.order()>=1),m.unit);
        constant("cubic-oh",FiniteMatrixGroup.cubicOh()); constant("tetragonal-d4h",FiniteMatrixGroup.tetragonalD4h()); constant("orthorhombic-d2h",FiniteMatrixGroup.orthorhombicD2h());
        unary("octonion-signed-automorphisms",unit(),algebra(),false,u->FiniteMatrixGroup.octonionSignedPermutationAutomorphisms());
        unary("from-generators",m.rectangularMatrices.algebra(),algebra(),true,st->new FiniteMatrixGroup(blocks(st)));
        unary("order",algebra(),m.naturals.algebra(),false,g->nat(g.order()));
        unary("degree",algebra(),m.naturals.algebra(),false,g->nat(g.degree()));
        binary("tensor-invariant-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(g,k)->nat(g.invariants(small(k,1,4,"Rank"),FiniteMatrixGroup.Power.TENSOR).size()));
        binary("symmetric-invariant-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(g,k)->nat(g.invariants(small(k,1,4,"Rank"),FiniteMatrixGroup.Power.SYMMETRIC).size()));
        binary("exterior-invariant-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,(g,k)->nat(g.invariants(small(k,1,Math.min(4,g.degree()),"Rank"),FiniteMatrixGroup.Power.EXTERIOR).size()));
        binary("symmetric-character-count",algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(g,k)->g.characterCount(small(k,1,4,"Rank"),FiniteMatrixGroup.Power.SYMMETRIC));
        binary("exterior-character-count",algebra(),m.naturals.algebra(),m.rationals.algebra(),true,(g,k)->g.characterCount(small(k,1,Math.min(4,g.degree()),"Rank"),FiniteMatrixGroup.Power.EXTERIOR));
        unary("elasticity-invariant-dimension",algebra(),m.naturals.algebra(),true,g->nat(g.symmetricSquareOfSymmetricPowerInvariants(2).size()));
        binary("symmetric-invariant-basis",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(g,k)->{ List<Rational[]> b=new ArrayList<>(); for(RationalVector v:g.invariants(small(k,1,4,"Rank"),FiniteMatrixGroup.Power.SYMMETRIC)) b.add(array(v)); return basisRows(b,"Invariant space"); });
        binary("exterior-invariant-basis",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,(g,k)->{ List<Rational[]> b=new ArrayList<>(); for(RationalVector v:g.invariants(small(k,1,Math.min(4,g.degree()),"Rank"),FiniteMatrixGroup.Power.EXTERIOR)) b.add(array(v)); return basisRows(b,"Invariant space"); });
        binary("stabilizer-order",algebra(),m.rectangularMatrices.algebra(),m.naturals.algebra(),true,(g,v)->{ if(v.columns()!=g.degree()) throw MathFailure.invalid("Vectors of the group degree"); return nat(g.stabilizer(rowList(v)).size()); });
        unary("preserves-octonion-three-form",algebra(),m.booleans.algebra(),true,g->{ if(g.degree()!=7) throw MathFailure.undefined("The octonion 3-form lives on Q^7"); Rational[] phi=FiniteMatrixGroup.octonionThreeForm(); for(RationalMatrix x:g.generators()) if(!Arrays.equals(mathematics.representation.Echelon.apply(FiniteMatrixGroup.induced(x,3,FiniteMatrixGroup.Power.EXTERIOR),phi),phi)) return false; return true; });
        law("Invariant spaces are exact null spaces of rho(g) - 1 over the generators on the induced tensor, symmetric (monomial basis) or exterior (increasing-index basis) power; the character counts (1/|G|) sum chi(g) from Newton's identities are an independent check and agree exactly (O_h: S^2 1, S^4 2, elasticity 3; D_4h elasticity 6; D_2h elasticity 9).");
        law("octonion-signed-automorphisms is found by exhaustive exact search over signed permutations of Im O against the native O(Q) table (order 1344 computed); its Lambda^3 invariants are 1-dimensional and spanned by the octonion 3-form, but its S^4 invariants are 2-dimensional, so a finite subgroup does not reproduce all G2 invariants.");
    }
}
