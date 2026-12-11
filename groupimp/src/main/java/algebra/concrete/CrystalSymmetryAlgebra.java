package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.crystallography.*;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import java.math.BigInteger;
import java.util.*;

/**
 * Native crystallographic symmetry algebra: affine symmetry operations, point groups (incl. the 32 generated crystal classes),
 * space groups as coset representatives modulo Z^3 (symmorphy, factor systems, H^1 extension classes, orbits, site symmetry,
 * systematic absences), crystal structures, exact structure factors and diffraction geometry, and rational point-group
 * representations (characters, intertwiners, projectors, restriction/induction, little co-groups, selection rules).
 */
public final class CrystalSymmetryAlgebra extends ConcreteAlgebra<SpaceGroup> {
    private static final long serialVersionUID=1L;
    public final Algebra<SymmetryOperation> operations;
    public final Algebra<PointGroup> pointGroups;
    public final Algebra<CrystalStructure> structures;
    public final Algebra<Diffraction.ScatteringModel> scatteringModels;
    public final Algebra<Diffraction.Experiment> experiments;
    public final Algebra<Diffraction.Geometry> geometries;
    public final Algebra<RationalCyclotomic> cyclotomicValues;
    public final Algebra<Representation> representations;
    public CrystalSymmetryAlgebra(ConcreteMathematics math,CrystalLatticeAlgebra lattices) {
        super(carrier("SpaceGroup3",SpaceGroup.class,"Space group as coset representatives modulo Z^3 (closed, with identity, point group crystallographic)",g -> g.representativeCount()>=1),math.unit);
        Algebra<Rational> q=math.rationals.algebra(); Algebra<BigInteger> n=math.naturals.algebra(); Algebra<Boolean> b=math.booleans.algebra();
        Algebra<RationalVector> vec=math.finiteVectors.algebra(); Algebra<RationalMatrix> mat=math.rectangularMatrices.algebra(); Algebra<Lattice> lat=lattices.algebra();
        operations=carrier("SymOp3",SymmetryOperation.class,"Affine operation (W,w): W integral, det +-1, finite order; w rational (fractional coordinates)",o -> o.rotationOrder()>0);
        pointGroups=carrier("PointGroup3",PointGroup.class,"Finite group of integral 3x3 matrices of order <= 48 (crystallographic point group in a lattice basis)",g -> g.order()<=48);
        structures=carrier("CrystalStructure",CrystalStructure.class,"Lattice plus finite motif of sites (species label, exact fractional position, occupancy in (0,1])",s -> s.siteCount()>=1);
        scatteringModels=carrier("ScatteringModel",Diffraction.ScatteringModel.class,"Modality (X-ray/neutron/electron) with exact per-species weights polynomial in s^2 (neutron: constant)",m -> !m.weights().isEmpty());
        experiments=carrier("DiffractionExperiment",Diffraction.Experiment.class,"Crystal structure with a scattering model covering all its species",e -> e.structure()!=null);
        geometries=carrier("DiffractionGeometry",Diffraction.Geometry.class,"Lattice, exact wavelength^2 and optional incident wavevector with |k0|^2 = 1/lambda^2",g -> g.wavelengthSquared().signum()>0);
        cyclotomicValues=carrier("Q(zeta_n)",RationalCyclotomic.class,"Exact element of a cyclotomic field of any order 1..4096 (phase sums)",x -> x.order()>=1);
        representations=carrier("PointGroupRep(Q)",Representation.class,"Rational matrix representation of a crystallographic point group (homomorphism checked)",r -> r.dimension()>=1);
        // symmetry operations
        binary("symmetry-operation",mat,vec,operations,true,SymmetryOperation::new);
        unary("op-inverse",operations,operations,false,SymmetryOperation::inverse);
        unary("op-reduce",operations,operations,false,SymmetryOperation::reduced);
        binary("op-compose",operations,operations,operations,false,SymmetryOperation::compose);
        binary("op-apply",operations,vec,vec,true,(o,x) -> new RationalVector(o.apply(CrystalLatticeAlgebra.arr3(x))));
        binary("op-apply-reciprocal",operations,vec,vec,true,(o,h) -> new RationalVector(o.applyReciprocal(CrystalLatticeAlgebra.arr3(h))));
        unary("op-linear-part",operations,mat,false,SymmetryOperation::linear);
        unary("op-translation-part",operations,vec,false,SymmetryOperation::translation);
        unary("op-rotation-order",operations,n,false,o -> BigInteger.valueOf(o.rotationOrder()));
        unary("op-determinant",operations,math.integers.algebra(),false,o -> BigInteger.valueOf(o.determinant()));
        unary("op-intrinsic-translation",operations,vec,false,SymmetryOperation::intrinsicTranslation);
        unary("op-screw-or-glide",operations,b,false,SymmetryOperation::isScrewOrGlide);
        binary("op-isometry-of",operations,lat,b,false,SymmetryOperation::isIsometryOf);
        // point groups
        unary("point-group-generate",mat,pointGroups,true,CrystalSymmetryAlgebra::pointGroupFromStack);
        unary("crystal-class",n,pointGroups,true,i -> { List<String> s=PointGroup.CrystalClasses.symbols(); if(i.compareTo(BigInteger.valueOf(s.size()))>=0) throw MathFailure.undefined("crystal class index must be < 32"); return PointGroup.CrystalClasses.get(s.get(i.intValue())); });
        unary("crystal-class-index",pointGroups,n,true,g -> BigInteger.valueOf(PointGroup.CrystalClasses.symbols().indexOf(g.geometricClass())));
        unary("point-group-order",pointGroups,n,false,g -> BigInteger.valueOf(g.order()));
        unaryFlat("point-group-elements",pointGroups,mat,false,PointGroup::elements);
        unary("group-axioms",pointGroups,b,false,PointGroup::satisfiesGroupAxioms);
        unary("centrosymmetric",pointGroups,b,false,PointGroup::isCentrosymmetric);
        unary("laue-group",pointGroups,pointGroups,true,PointGroup::laueGroup);
        unary("proper-subgroup",pointGroups,pointGroups,false,PointGroup::properSubgroup);
        unary("conjugacy-class-count",pointGroups,n,false,g -> BigInteger.valueOf(g.conjugacyClasses().size()));
        unaryFlat("invariant-metric-basis",pointGroups,mat,false,PointGroup::invariantMetricBasis);
        unaryFlat("point-group-extension-cohomology",pointGroups,n,false,g -> SpaceGroupCohomology.h1(g));
        binary("preserves-metric",pointGroups,lat,b,false,PointGroup::preservesMetric);
        binary("subgroup-of",pointGroups,pointGroups,b,false,PointGroup::isSubgroupOf);
        binary("point-group-conjugate",pointGroups,mat,pointGroups,true,PointGroup::conjugate);
        flat("point-orbit",pointGroups,vec,vec,true,(g,v) -> CrystalLatticeAlgebra.vectors(g.orbit(CrystalLatticeAlgebra.arr3(v))));
        flat("reciprocal-orbit",pointGroups,vec,vec,true,(g,h) -> CrystalLatticeAlgebra.vectors(g.reciprocalOrbit(CrystalLatticeAlgebra.arr3(h))));
        binary("point-stabilizer",pointGroups,vec,pointGroups,true,(g,v) -> g.stabilizer(CrystalLatticeAlgebra.arr3(v)));
        binary("little-co-group",pointGroups,vec,pointGroups,true,(g,k) -> Representation.littleCoGroup(g,CrystalLatticeAlgebra.arr3(k)));
        flat("miller-family",pointGroups,lattices.millerIndices,lattices.millerIndices,true,(g,m) -> m.family(g));
        // space groups
        unary("space-group-generate",mat,algebra(),true,CrystalSymmetryAlgebra::spaceGroupFromRows);
        unary("representative-count",algebra(),n,false,g -> BigInteger.valueOf(g.representativeCount()));
        unaryFlat("representatives",algebra(),operations,false,SpaceGroup::representatives);
        unary("point-group",algebra(),pointGroups,false,SpaceGroup::pointGroup);
        unary("translation-lattice-basis",algebra(),mat,false,SpaceGroup::translationLatticeBasis);
        unary("quotient-is-point-group",algebra(),b,false,SpaceGroup::quotientIsPointGroup);
        unary("symmorphic",algebra(),b,false,SpaceGroup::isSymmorphic);
        unary("symmorphic-origin",algebra(),vec,true,g -> { RationalVector p=g.symmorphicOrigin(); if(p==null) throw MathFailure.undefined("space group is nonsymmorphic"); return p; });
        unaryFlat("screw-and-glide-operations",algebra(),operations,false,SpaceGroup::screwAndGlideOperations);
        unary("factor-system-cocycle-identity",algebra(),b,false,SpaceGroup::factorSystemSatisfiesCocycleIdentity);
        unaryFlat("extension-cohomology",algebra(),n,false,SpaceGroup::extensionCohomology);
        binary("compatible-with-lattice",algebra(),lat,b,false,SpaceGroup::isCompatibleWith);
        flat("orbit",algebra(),vec,vec,true,(g,x) -> CrystalLatticeAlgebra.vectors(g.orbit(CrystalLatticeAlgebra.arr3(x))));
        binary("multiplicity",algebra(),vec,n,true,(g,x) -> BigInteger.valueOf(g.multiplicity(CrystalLatticeAlgebra.arr3(x))));
        flat("site-symmetry",algebra(),vec,operations,true,(g,x) -> g.siteSymmetry(CrystalLatticeAlgebra.arr3(x)));
        binary("systematically-absent",algebra(),vec,b,true,(g,h) -> g.isSystematicallyAbsent(CrystalLatticeAlgebra.arr3(h)));
        flat("equivalent-reflections",algebra(),vec,vec,true,(g,h) -> CrystalLatticeAlgebra.vectors(g.equivalentReflections(CrystalLatticeAlgebra.arr3(h))));
        // structures and diffraction
        unary("structure-lattice",structures,lat,false,CrystalStructure::lattice);
        unary("site-count",structures,n,false,s -> BigInteger.valueOf(s.siteCount()));
        binary("expand-by-space-group",structures,algebra(),structures,true,CrystalStructure::expand);
        binary("invariant-under-space-group",structures,algebra(),b,false,CrystalStructure::isInvariantUnder);
        binary("translation-equivalence",structures,structures,vec,true,(s,t) -> { RationalVector v=s.translationTo(t); if(v==null) throw MathFailure.undefined("structures are not translation-equivalent"); return v; });
        binary("structure-supercell",structures,mat,structures,true,CrystalStructure::supercell);
        binary("experiment",structures,scatteringModels,experiments,true,Diffraction.Experiment::new);
        binary("structure-factor",experiments,vec,cyclotomicValues,true,(e,h) -> Diffraction.structureFactor(e,CrystalLatticeAlgebra.arr3(h)));
        binary("intensity",experiments,vec,cyclotomicValues,true,(e,h) -> Diffraction.intensity(e,CrystalLatticeAlgebra.arr3(h)));
        binary("powder-pattern",experiments,q,mat,true,Diffraction::powderPattern);
        binary("finite-crystal-amplitude",experiments,mat,cyclotomicValues,true,(e,m) -> { if(m.rows()!=2 || m.columns()!=3) throw MathFailure.invalid("rows: k; block sizes"); int[] blocks=new int[3]; for(int i=0;i<3;i++) { Rational x=m.get(1,i); if(!x.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("block sizes must be integers"); blocks[i]=x.numerator().intValueExact(); } return Diffraction.finiteCrystalAmplitude(e,CrystalLatticeAlgebra.arr3(m.row(0)),blocks); });
        binary("diffraction-geometry",lat,q,geometries,true,(l,w) -> new Diffraction.Geometry(l,w,null));
        binary("diffraction-geometry-with-incident",lat,mat,geometries,true,(l,m) -> { if(m.rows()!=1 || m.columns()!=4) throw MathFailure.invalid("row (k0_1,k0_2,k0_3,lambda^2) required"); return new Diffraction.Geometry(l,m.get(0,3),new RationalVector(m.get(0,0),m.get(0,1),m.get(0,2))); });
        binary("bragg-sin-squared",geometries,vec,q,true,Diffraction.Geometry::braggSinSquared);
        binary("on-ewald-sphere",geometries,vec,b,true,Diffraction.Geometry::onEwaldSphere);
        unaryFlat("limiting-sphere-reflections",geometries,vec,true,Diffraction.Geometry::reflections);
        unary("cyclotomic-to-rational",cyclotomicValues,q,true,RationalCyclotomic::toRational);
        unary("cyclotomic-is-zero",cyclotomicValues,b,false,RationalCyclotomic::isZero);
        unary("cyclotomic-conjugate",cyclotomicValues,cyclotomicValues,false,RationalCyclotomic::conjugate);
        unary("cyclotomic-order",cyclotomicValues,n,false,x -> BigInteger.valueOf(x.order()));
        // representations
        unary("trivial-representation",pointGroups,representations,false,Representation::trivial);
        unary("vector-representation",pointGroups,representations,false,Representation::vector);
        unary("axial-vector-representation",pointGroups,representations,false,Representation::axialVector);
        unary("determinant-representation",pointGroups,representations,false,Representation::determinant);
        binary("mechanical-representation",algebra(),mat,representations,true,(g,sites) -> { List<Rational[]> s=new ArrayList<>(); for(int i=0;i<sites.rows();i++) s.add(CrystalLatticeAlgebra.arr3(sites.row(i))); return Representation.mechanical(g,s); });
        unary("character",representations,vec,false,Representation::character);
        unary("representation-dimension",representations,n,false,r -> BigInteger.valueOf(r.dimension()));
        unary("absolutely-irreducible",representations,b,false,Representation::isAbsolutelyIrreducible);
        binary("direct-sum",representations,representations,representations,true,Representation::directSum);
        binary("tensor-product",representations,representations,representations,true,Representation::tensorProduct);
        flat("intertwiners",representations,representations,mat,true,Representation::intertwiners);
        binary("restrict",representations,pointGroups,representations,true,Representation::restrict);
        binary("induce",representations,pointGroups,representations,true,Representation::induce);
        binary("isotypic-projector",representations,vec,mat,true,(r,chi) -> r.isotypicProjector(arr(chi)));
        binary("character-multiplicity",representations,vec,q,true,(r,chi) -> r.multiplicity(arr(chi)));
        unaryFlat("invariant-subspace",representations,vec,false,Representation::invariantSubspace);
        binary("selection-rule-allowed",pointGroups,mat,b,true,(g,m) -> { if(m.rows()!=3 || m.columns()!=g.order()) throw MathFailure.invalid("rows: chi_final, chi_operator, chi_initial"); return Representation.allowedBySymmetry(g,arr(m.row(0)),arr(m.row(1)),arr(m.row(2))); });
        law("Space-group representatives compose modulo Z^3; symmorphic iff a common fixed point exists modulo T (Smith criterion)");
        law("H^1(P,R^3/Z^3) = (+) Z/d_i from the invariant factors of the cocycle congruences (finite, exact)");
        law("F(h) = F(hW) exp(2 pi i h.w); hence hW = h and h.w notin Z implies F(h) = 0 (systematic absence)");
    }
    static Rational[] arr(RationalVector v) { Rational[] r=new Rational[v.dimension()]; for(int i=0;i<r.length;i++) r[i]=v.get(i); return r; }
    /** Stacked generators: a (3k) x 3 matrix whose consecutive 3x3 blocks are the generators. */
    static PointGroup pointGroupFromStack(RationalMatrix m) {
        if(m.columns()!=3 || m.rows()%3!=0) throw MathFailure.invalid("stack generators as a (3k) x 3 matrix"); List<RationalMatrix> g=new ArrayList<>();
        for(int k=0;k<m.rows()/3;k++) { Rational[][] a=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) a[i][j]=m.get(3*k+i,j); g.add(new RationalMatrix(a)); }
        return PointGroup.generate(g);
    }
    /** Generator rows (W11..W33, w1, w2, w3): a k x 12 matrix. */
    static SpaceGroup spaceGroupFromRows(RationalMatrix m) {
        if(m.columns()!=12 || m.rows()<1) throw MathFailure.invalid("each generator row must be (W row-major, w): 12 entries"); List<SymmetryOperation> ops=new ArrayList<>();
        for(int k=0;k<m.rows();k++) { Rational[][] a=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) a[i][j]=m.get(k,3*i+j); ops.add(new SymmetryOperation(new RationalMatrix(a),new RationalVector(m.get(k,9),m.get(k,10),m.get(k,11)))); }
        return SpaceGroup.generate(ops);
    }
    /** H^1 of a point group acting on R^3/Z^3 in its own basis. */
    static final class SpaceGroupCohomology { private SpaceGroupCohomology() { }
        static List<BigInteger> h1(PointGroup g) { List<SymmetryOperation> ops=new ArrayList<>(); for(RationalMatrix w:g.elements()) ops.add(new SymmetryOperation(w,new RationalVector(Rational.ZERO,Rational.ZERO,Rational.ZERO))); return SpaceGroup.generate(ops).extensionCohomology(); } }
}
