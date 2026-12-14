package algebra.concrete;
import algebra.imp.Algebra;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;

/** Exact finite complex semisimple K0/KK0 with actual matrix projection and Fredholm-cycle bridges. */
public final class FiniteKTheoryAlgebra extends ConcreteAlgebra<FiniteBlockK0>{
    public final Algebra<FiniteBlockStarMap> maps=carrier("FiniteBlockStarMap",FiniteBlockStarMap.class,"Canonical finite complex block *-maps",a->true);
    public final Algebra<FiniteKKClass> kk=carrier("FiniteKK0",FiniteKKClass.class,"Finite semisimple complex even KK classes",a->true);
    public final Algebra<FiniteEvenFredholmCycle> cycles=carrier("FiniteEvenFredholm",FiniteEvenFredholmCycle.class,"Actual finite even scalar Fredholm cycles",a->true);
    public FiniteKTheoryAlgebra(ConcreteMathematics m){
        super(carrier("FiniteBlockK0",FiniteBlockK0.class,"Grothendieck classes over finite complex matrix-block algebras",a->true),m.unit);
        FiniteKTheorySession58Operations.register(this,m);
        closed("add",true,FiniteBlockK0::add);unary("negate",algebra(),algebra(),false,FiniteBlockK0::negate);
        unary("unit-class",algebra(),algebra(),false,FiniteBlockK0::unitClass);
        unary("coordinates",algebra(),m.finiteVectors.algebra(),false,FiniteBlockK0::rationalCoordinates);
        unary("is-projective-module-class",algebra(),m.booleans.algebra(),false,FiniteBlockK0::positive);
        unary("virtual-complex-dimension",algebra(),m.integers.algebra(),false,FiniteBlockK0::virtualComplexDimension);
        unary("Morita-to-center",algebra(),algebra(),false,FiniteBlockK0::moritaToCenter);
        binary("Morita-to-blocks",algebra(),m.finiteVectors.algebra(),algebra(),true,(a,v)->a.moritaTo(blocks(v)));
        unaryFlat("projection-representatives",algebra(),m.rectangularMatrices.algebra(),true,FiniteBlockK0::projectionRepresentatives);
        unary("from-projection",m.operators.algebra(),algebra(),true,FiniteBlockK0::fromProjection);
        binary("from-blocks-coordinates",m.finiteVectors.algebra(),m.finiteVectors.algebra(),algebra(),true,(n,v)->{BigInteger[] coordinates=new BigInteger[v.dimension()];for(int i=0;i<coordinates.length;i++)coordinates[i]=integral(v.get(i));return new FiniteBlockK0(blocks(n),coordinates);});
        binary("stable-equivalent",algebra(),algebra(),m.booleans.algebra(),false,FiniteBlockK0::equals);
        unary("identity-star-map",algebra(),maps,false,a->new FiniteBlockStarMap(a.blocks(),a.blocks(),identity(a.blocks().length)));
        binary("star-map-from-blocks",algebra(),m.rectangularMatrices.algebra(),maps,true,(a,d)->{Descriptor x=descriptor(a,d);return new FiniteBlockStarMap(a.blocks(),x.target,x.matrix);});
        binary("star-map-then",maps,maps,maps,true,FiniteBlockStarMap::then);
        binary("star-map-apply",maps,algebra(),algebra(),true,FiniteBlockStarMap::apply);
        unary("star-map-is-unital",maps,m.booleans.algebra(),false,FiniteBlockStarMap::unital);
        unary("KK-from-star-map",maps,kk,false,FiniteBlockStarMap::kkClass);
        binary("KK-from-blocks",algebra(),m.rectangularMatrices.algebra(),kk,true,(a,d)->{Descriptor x=descriptor(a,d);return new FiniteKKClass(a.blocks(),x.target,x.matrix);});
        binary("KK-add",kk,kk,kk,true,FiniteKKClass::add);unary("KK-negate",kk,kk,false,FiniteKKClass::negate);
        binary("Kasparov-product",kk,kk,kk,true,FiniteKKClass::then);
        binary("index-pairing",kk,algebra(),algebra(),true,FiniteKKClass::pair);
        unary("KK-index-matrix",kk,m.rectangularMatrices.algebra(),false,FiniteKKClass::rationalIndexMatrix);
        unary("cycle-positive-dimension",kk,m.naturals.algebra(),false,a->a.cycleDimension(true));
        unary("cycle-negative-dimension",kk,m.naturals.algebra(),false,a->a.cycleDimension(false));
        unary("verify-cycle-bimodule",kk,m.booleans.algebra(),true,FiniteKKClass::verifyCanonicalBimodule);
        unary("Fredholm-from-matrix",m.rectangularMatrices.algebra(),cycles,true,FiniteEvenFredholmCycle::new);
        unary("Fredholm-index",cycles,m.integers.algebra(),false,FiniteEvenFredholmCycle::index);
        unary("Fredholm-odd-operator",cycles,m.rectangularMatrices.algebra(),false,FiniteEvenFredholmCycle::oddOperator);
        unary("Fredholm-grading",cycles,m.rectangularMatrices.algebra(),false,FiniteEvenFredholmCycle::grading);
        unary("verify-Fredholm-cycle",cycles,m.booleans.algebra(),false,FiniteEvenFredholmCycle::verify);
        unary("Fredholm-KK-class",cycles,kk,false,FiniteEvenFredholmCycle::kkClass);
        law("A=sum_i M_(n_i)(C), 1..8 blocks, each n_i<=8. K0=Z^r with its actual projective positive cone and unit (n_i); projection ranks, stable equivalence and Grothendieck differences use exact data. Morita matching retains each simple component.");
        law("A canonical *-map is specified up to unitary conjugacy by nonnegative multiplicities with sum_i M_ji n_i<=m_j; equality means unital. Descriptor rows are [target block size,M_j0,...]. Induced K0 maps and compositions are computed.");
        law("For these finite complex semisimple algebras KK0(A,B)=Mat_(rB,rA)(Z). Signed Hom(C^m_j,C^n_i) correspondences give finite graded F=0 cycles; Kasparov product contracts the intermediate matrix block by Morita equivalence. This is not general analytic/continuum KK.");
        law("Actual finite scalar Fredholm F+ matrices give self-adjoint odd cycles and indices from kernel/cokernel ranks. Explicit projection amplification<=16; explicit canonical bimodule checks n_i*m_j<=16. K1 paths and general six-term exact sequences are not implemented.");
    }
    private static BigInteger integral(Rational x){if(!x.denominator().equals(BigInteger.ONE))throw MathFailure.undefined("Integral K-theory data required");return x.numerator();}
    private static int[] blocks(RationalVector v){int[] n=new int[v.dimension()];for(int i=0;i<n.length;i++){BigInteger k=integral(v.get(i));if(k.signum()<=0||k.compareTo(BigInteger.valueOf(8))>0)throw MathFailure.undefined("Block size 1..8 required");n[i]=k.intValueExact();}return n;}
    private static BigInteger[][] identity(int n){BigInteger[][] a=new BigInteger[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++)a[i][j]=i==j?BigInteger.ONE:BigInteger.ZERO;return a;}
    private static final class Descriptor {int[] target;BigInteger[][] matrix;}
    private static Descriptor descriptor(FiniteBlockK0 source,RationalMatrix data){int n=source.blocks().length;if(data.columns()!=n+1)throw MathFailure.undefined("Each descriptor row has target size then source multiplicities");Descriptor d=new Descriptor();d.target=new int[data.rows()];d.matrix=new BigInteger[data.rows()][n];for(int j=0;j<data.rows();j++){BigInteger size=integral(data.get(j,0));if(size.signum()<=0||size.compareTo(BigInteger.valueOf(8))>0)throw MathFailure.undefined("Target block sizes 1..8 required");d.target[j]=size.intValueExact();for(int i=0;i<n;i++)d.matrix[j][i]=integral(data.get(j,i+1));}return d;}
}
