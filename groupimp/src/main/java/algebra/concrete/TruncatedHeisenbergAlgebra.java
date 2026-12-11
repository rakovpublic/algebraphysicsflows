package algebra.concrete;
import mathematics.structures.TruncatedHeisenbergState;
import mathematics.structures.BoundedVertexMode;
import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import java.math.BigInteger;

public final class TruncatedHeisenbergAlgebra extends ConcreteAlgebra<TruncatedHeisenbergState> {
    public final Algebra<BoundedVertexMode> vertexModes=carrier("BoundedVertexMode",BoundedVertexMode.class,"Explicit all-state projected Heisenberg vertex modes",a->true);
    public TruncatedHeisenbergAlgebra(ConcreteMathematics m) {
        super(carrier("HeisenbergFock(Q,E)",TruncatedHeisenbergState.class,"Bounded rank-one Heisenberg vacuum-module calculations",a->true),m.unit);
        closed("add",true,TruncatedHeisenbergState::add);
        binary("scale",algebra(),m.rationals.algebra(),algebra(),false,TruncatedHeisenbergState::scale);
        binary("heisenberg-mode",algebra(),m.integers.algebra(),algebra(),false,(a,k)->a.mode(mode(k)));
        binary("virasoro-mode",algebra(),m.integers.algebra(),algebra(),false,(a,k)->a.virasoro(mode(k)));
        unary("translation",algebra(),algebra(),false,a->a.virasoro(-1));
        unary("vacuum",algebra(),algebra(),false,TruncatedHeisenbergState::vacuum);
        unary("energy",algebra(),m.naturals.algebra(),true,a->BigInteger.valueOf(a.energy()));
        unary("cutoff",algebra(),m.naturals.algebra(),false,a->BigInteger.valueOf(a.cutoff()));
        unary("character",algebra(),m.finiteVectors.algebra(),false,TruncatedHeisenbergState::character);
        unary("norm-squared",algebra(),m.rationals.algebra(),false,TruncatedHeisenbergState::normSquared);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,TruncatedHeisenbergState::coefficients);
        unary("vacuum-at-cutoff",m.naturals.algebra(),algebra(),true,k->{
            if(k.compareTo(BigInteger.ONE)<0||k.compareTo(BigInteger.valueOf(8))>0) throw MathFailure.invalid("Fock cutoff 1..8 required"); return TruncatedHeisenbergState.vacuum(k.intValue());
        });
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,TruncatedHeisenbergState::equals);
        law("Rank-one zero-momentum Fock module: a_-k=x_k, a_k=k partial_x_k, a_0=0, weight(x_k)=k, 1<=E<=8.");
        law("Heisenberg field a(z)=sum a_m z^(-m-1), vacuum, translation L_-1 and Sugawara Virasoro modes c=1 computed exactly.");
        law("Every output is projected to energy<=E. Commutator, locality and Virasoro identities hold only on states whose intermediate calculations stay below the cutoff; boundary counterexamples are tested.");
        binary("vertex-mode",algebra(),m.integers.algebra(),vertexModes,false,BoundedVertexMode::new);
        binary("vertex-apply",vertexModes,algebra(),algebra(),true,BoundedVertexMode::apply);
        unary("vertex-source",vertexModes,algebra(),false,BoundedVertexMode::field);
        unary("vertex-index",vertexModes,m.integers.algebra(),false,BoundedVertexMode::index);
        law("All-state fields use Y(product a_-k|0>,z)=normal_order product (partial^(k-1) a(z)/(k-1)!). Explicit modes have a one-million-node work cap and exact output projection. This still is not a finite-dimensional VOA or an unrestricted Jacobi proof.");
    }
    private static int mode(BigInteger k) { return k.compareTo(BigInteger.valueOf(17))>0?17:k.compareTo(BigInteger.valueOf(-17))<0?-17:k.intValue(); }
}
