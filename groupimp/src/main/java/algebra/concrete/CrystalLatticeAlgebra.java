package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.crystallography.*;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/**
 * Native crystallographic lattice algebra: exact metric lattices (Lattice3), Bravais classification, Miller indices and exact
 * Voronoi/Wigner-Seitz/Brillouin cells. Reuses Q, N, Bool, Vec(Q) and Mat(Q) as coordinate, scalar and matrix carriers.
 */
public final class CrystalLatticeAlgebra extends ConcreteAlgebra<Lattice> {
    private static final long serialVersionUID=1L;
    public final Algebra<BravaisType> bravaisTypes;
    public final Algebra<MillerIndex> millerIndices;
    public final Algebra<VoronoiCell> voronoiCells;
    public CrystalLatticeAlgebra(ConcreteMathematics math) {
        super(carrier("Lattice3",Lattice.class,"Full-rank 3D lattice given by an exact positive-definite rational metric (optional rational Cartesian basis)",l -> l.volumeSquared().signum()>0),math.unit);
        Algebra<Rational> q=math.rationals.algebra(); Algebra<BigInteger> n=math.naturals.algebra(); Algebra<Boolean> b=math.booleans.algebra();
        Algebra<RationalVector> vec=math.finiteVectors.algebra(); Algebra<RationalMatrix> mat=math.rectangularMatrices.algebra();
        bravaisTypes=carrier("BravaisType",BravaisType.class,"Bravais type computed from the exact holohedry, with integral conventional cell",t -> BravaisType.ALL_SYMBOLS.contains(t.symbol()));
        millerIndices=carrier("MillerIndex",MillerIndex.class,"Primitive nonzero integral reciprocal row vector attached to its lattice",m -> m.lattice()!=null);
        voronoiCells=carrier("VoronoiCell3",VoronoiCell.class,"Exact Voronoi (Wigner-Seitz; Brillouin zone for reciprocal lattices) cell in fractional coordinates",c -> c.faceCount()>=6);
        // lattice constructors and invariants
        unary("from-metric",mat,algebra(),true,Lattice::new);
        unary("from-cartesian-basis",mat,algebra(),true,Lattice::fromCartesianBasis);
        unary("metric",algebra(),mat,false,Lattice::metric);
        unary("cartesian-basis",algebra(),mat,true,Lattice::cartesianBasis);
        unary("volume-squared",algebra(),q,false,Lattice::volumeSquared);
        unary("volume",algebra(),q,true,Lattice::volume);
        unary("handedness",algebra(),math.integers.algebra(),true,l -> BigInteger.valueOf(l.handedness()));
        unary("reciprocal",algebra(),algebra(),false,Lattice::reciprocal);
        unary("reciprocal-metric-cycles",algebra(),mat,false,Lattice::reciprocalMetricCycles);
        unary("lll-reduced",algebra(),algebra(),false,Lattice::lllReduced);
        unary("lll-reduction-matrix",algebra(),mat,false,Lattice::lllReductionMatrix);
        unaryFlat("holohedry",algebra(),mat,true,Lattice::holohedry);
        unary("holohedry-order",algebra(),n,true,l -> BigInteger.valueOf(l.holohedry().size()));
        binary("transform",algebra(),mat,algebra(),true,Lattice::transform);
        binary("change-basis",algebra(),mat,algebra(),true,Lattice::changeBasis);
        binary("supercell",algebra(),mat,algebra(),true,Lattice::supercell);
        binary("isometric",algebra(),algebra(),b,true,Lattice::isometricTo);
        binary("isometry-matrix",algebra(),algebra(),mat,true,Lattice::isometryMatrix);
        binary("contains",algebra(),vec,b,true,(l,v) -> l.contains(arr3(v)));
        binary("length-squared",algebra(),vec,q,true,(l,v) -> l.lengthSquared(arr3(v)));
        binary("cosine-squared-and-sign",algebra(),mat,vec,true,(l,m) -> { if(m.rows()!=2 || m.columns()!=3) throw MathFailure.invalid("supply two rows (x; y)"); Rational[] r=l.cosineSquaredAndSign(arr3(m.row(0)),arr3(m.row(1))); return new RationalVector(r); });
        binary("d-spacing-squared",algebra(),vec,q,true,(l,h) -> Diffraction.dSpacingSquared(l,arr3(h)));
        binary("sublattice-index",algebra(),mat,q,true,(l,s) -> { if(!Lattice.isSublatticeMatrix(s)) throw MathFailure.invalid("sublattice matrix must be integral and nonsingular"); Rational d=s.determinant(); return d.signum()<0?d.negate():d; });
        flat("quotient-representatives",algebra(),mat,vec,true,(l,s) -> CrystalStructure.latticeQuotient(s));
        // Bravais classification
        unary("bravais",algebra(),bravaisTypes,true,BravaisType::classify);
        unary("bravais-index",bravaisTypes,n,false,t -> BigInteger.valueOf(BravaisType.ALL_SYMBOLS.indexOf(t.symbol())));
        unary("bravais-system-index",bravaisTypes,n,false,t -> BigInteger.valueOf(t.system().ordinal()));
        unary("conventional-basis",bravaisTypes,mat,false,BravaisType::conventionalBasis);
        unary("conventional-multiplicity",bravaisTypes,q,false,BravaisType::multiplicity);
        unary("bravais-holohedry-order",bravaisTypes,n,false,t -> BigInteger.valueOf(t.holohedryOrder()));
        // Miller indices
        binary("miller",algebra(),vec,millerIndices,true,(l,v) -> MillerIndex.normalize(l,arr3(v)));
        unary("miller-indices",millerIndices,vec,false,MillerIndex::indices);
        unary("miller-d-spacing-squared",millerIndices,q,false,MillerIndex::dSpacingSquared);
        unary("miller-normal-direction",millerIndices,vec,false,MillerIndex::normalDirection);
        binary("zone-axis",millerIndices,millerIndices,vec,true,MillerIndex::zoneAxis);
        binary("plane-normal-cosine-squared-and-sign",millerIndices,millerIndices,vec,true,(a,c) -> new RationalVector(a.normalCosineSquaredAndSign(c)));
        binary("weiss-zone-law",millerIndices,vec,b,true,(m,u) -> m.containsDirection(arr3(u)));
        binary("plane-of-directions",algebra(),mat,millerIndices,true,(l,m) -> { if(m.rows()!=2 || m.columns()!=3) throw MathFailure.invalid("supply two direction rows"); return MillerIndex.planeOfDirections(l,arr3(m.row(0)),arr3(m.row(1))); });
        // Voronoi / Brillouin
        unary("wigner-seitz-cell",algebra(),voronoiCells,true,VoronoiCell::new);
        unary("brillouin-zone",algebra(),voronoiCells,true,l -> new VoronoiCell(l.reciprocal()));
        unary("face-count",voronoiCells,n,false,c -> BigInteger.valueOf(c.faceCount()));
        unary("vertex-count",voronoiCells,n,false,c -> BigInteger.valueOf(c.vertexCount()));
        unary("edge-count",voronoiCells,n,false,c -> BigInteger.valueOf(c.edgeCount()));
        unary("euler-characteristic-holds",voronoiCells,b,false,VoronoiCell::satisfiesEuler);
        unary("fractional-volume",voronoiCells,q,false,VoronoiCell::fractionalVolume);
        unary("cell-volume-squared",voronoiCells,q,false,VoronoiCell::volumeSquared);
        unaryFlat("vertices",voronoiCells,vec,false,c -> vectors(c.vertices()));
        unaryFlat("relevant-vectors",voronoiCells,vec,false,c -> vectors(c.relevantVectors()));
        unary("special-points",voronoiCells,mat,true,VoronoiCell::specialPoints);
        binary("cell-contains",voronoiCells,vec,b,true,(c,k) -> c.contains(arr3(k)));
        binary("little-group-order",voronoiCells,vec,n,true,(c,k) -> BigInteger.valueOf(c.littleGroupOrder(arr3(k))));
        law("reciprocal(reciprocal(L)) = L and det G * det G* = 1 (exact metric identities)");
        law("For a lattice basis change P, metric(transform(L,P)) = P^T G P; integral unimodular P preserve isometry class");
        law("Voronoi cells are fundamental domains: fractional volume 1 and V - E + F = 2");
    }
    static Rational[] arr3(RationalVector v) { if(v==null || v.dimension()!=3) throw MathFailure.invalid("3-component vector required"); Rational[] r=new Rational[3]; for(int i=0;i<3;i++) r[i]=v.get(i); return r; }
    static List<RationalVector> vectors(List<Rational[]> l) { List<RationalVector> r=new ArrayList<>(); for(Rational[] v:l) r.add(new RationalVector(v.clone())); return r; }
}
