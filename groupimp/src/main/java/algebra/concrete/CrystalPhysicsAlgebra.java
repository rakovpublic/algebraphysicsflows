package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.crystallography.*;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalTensor;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import java.math.BigInteger;
import java.util.*;

/**
 * Native solid-state algebra: symmetry-aware material tensors (elasticity, dielectric, piezoelectric, thermal, magnetic, optical),
 * second-rank stress/strain tools, exact periodic fields and finite Fourier analysis, harmonic lattice dynamics with certified spectra,
 * finite-order anharmonic expansions, orientations/misorientations, coincidence-site lattices and dislocations.
 */
public final class CrystalPhysicsAlgebra extends ConcreteAlgebra<MaterialTensor> {
    private static final long serialVersionUID=1L;
    public final Algebra<PeriodicField> periodicFields;
    public final Algebra<Phonons.ForceConstantModel> forceConstants;
    public final Algebra<Phonons.Wavevector> wavevectors;
    public final Algebra<Phonons.DynamicalMatrix> dynamicalMatrices;
    public final Algebra<RealRoots> realRoots;
    public final Algebra<Phonons.AnharmonicExpansion> anharmonic;
    public final Algebra<Rotations.Bicrystal> bicrystals;
    public final Algebra<Rotations.Dislocation> dislocations;
    public CrystalPhysicsAlgebra(ConcreteMathematics math,CrystalLatticeAlgebra lattices,CrystalSymmetryAlgebra symmetry) {
        super(carrier("MaterialTensor3",MaterialTensor.class,"Property tensor of declared kind (rank, variance, parity) satisfying its intrinsic index symmetries",t -> t.kind()!=null),math.unit);
        Algebra<Rational> q=math.rationals.algebra(); Algebra<BigInteger> n=math.naturals.algebra(); Algebra<Boolean> b=math.booleans.algebra();
        Algebra<RationalVector> vec=math.finiteVectors.algebra(); Algebra<RationalMatrix> mat=math.rectangularMatrices.algebra(); Algebra<Lattice> lat=lattices.algebra();
        Algebra<PointGroup> pg=symmetry.pointGroups; Algebra<SpaceGroup> sg=symmetry.algebra(); Algebra<RationalCyclotomic> cyc=symmetry.cyclotomicValues; Algebra<RationalTensor> ten=math.tensors.algebra();
        periodicFields=carrier("PeriodicField",PeriodicField.class,"Field on Z^3/diag(n)Z^3 (<= 4096 points) with values in Q(zeta_lcm(n)); finite-supercell model",f -> f.size()>=1);
        forceConstants=carrier("ForceConstantModel",Phonons.ForceConstantModel.class,"Finite-range harmonic force constants in lattice coordinates with Phi(j,i,-R) = Phi(i,j,R)^T and positive masses",m -> m.sites()>=1);
        wavevectors=carrier("PhononWavevector",Phonons.Wavevector.class,"Force-constant model with rational wavevector q (reciprocal fractional)",w -> w.q().dimension()==3);
        dynamicalMatrices=carrier("DynamicalMatrix",Phonons.DynamicalMatrix.class,"Exact D(q) over Q(zeta_N) with mass matrix diag(m) (x) G",d -> d.dimension()>=3);
        realRoots=carrier("CertifiedRealRoots",RealRoots.class,"Exact multiplicities and disjoint rational isolating intervals of real roots",r -> r.tolerance().signum()>0);
        anharmonic=carrier("AnharmonicExpansion",Phonons.AnharmonicExpansion.class,"Fully symmetric rational Taylor coefficients of orders 2,3,4 on a finite displacement space",a -> a.dimension()>=1);
        bicrystals=carrier("Bicrystal",Rotations.Bicrystal.class,"Lattice with rational Cartesian basis and a rational proper rotation (commensurate bicrystal)",x -> x.lattice().hasCartesianBasis());
        dislocations=carrier("Dislocation",Rotations.Dislocation.class,"Burgers vector and nonzero line direction in lattice coordinates",d -> d.burgers().dimension()==3);
        // material tensors
        unary("components",algebra(),ten,false,MaterialTensor::components);
        unary("kind-index",algebra(),n,false,t -> BigInteger.valueOf(t.kind().ordinal()));
        binary("transform",algebra(),mat,algebra(),true,MaterialTensor::transform);
        binary("invariant-under",algebra(),pg,b,false,MaterialTensor::isInvariantUnder);
        binary("symmetrize",algebra(),pg,algebra(),true,MaterialTensor::symmetrize);
        flat("invariant-basis",algebra(),pg,algebra(),true,(t,g) -> MaterialTensor.invariantBasis(t.kind(),t.frameMetric(),g));
        binary("independent-constant-count",algebra(),pg,n,true,(t,g) -> BigInteger.valueOf(MaterialTensor.invariantBasis(t.kind(),t.frameMetric(),g).size()));
        unary("stiffness-from-voigt",mat,algebra(),true,m -> MaterialTensor.fromVoigt(MaterialTensor.Kind.ELASTIC_STIFFNESS,m));
        unary("compliance-from-voigt",mat,algebra(),true,m -> MaterialTensor.fromVoigt(MaterialTensor.Kind.ELASTIC_COMPLIANCE,m));
        binary("isotropic-stiffness",q,q,algebra(),true,MaterialTensor::isotropicStiffness);
        unary("voigt",algebra(),mat,true,MaterialTensor::voigt);
        unary("invert-elastic",algebra(),algebra(),true,MaterialTensor::invert);
        unary("elastic-positive-definite",algebra(),b,true,MaterialTensor::isPositiveDefinite);
        unary("bulk-shear-moduli",algebra(),vec,true,MaterialTensor::bulkShearModuli);
        binary("youngs-modulus",algebra(),vec,q,true,MaterialTensor::youngsModulus);
        binary("stress-from-strain",algebra(),mat,mat,true,MaterialTensor::stress);
        binary("elastic-energy-density",algebra(),mat,q,true,MaterialTensor::energyDensity);
        unary("tensor-symmetric-part",mat,mat,true,MaterialTensor.SecondRank::symmetricPart);
        unary("tensor-antisymmetric-part",mat,mat,true,MaterialTensor.SecondRank::antisymmetricPart);
        unary("tensor-deviatoric-part",mat,mat,true,MaterialTensor.SecondRank::deviatoric);
        unary("tensor-invariants",mat,vec,true,MaterialTensor.SecondRank::invariants);
        unary("principal-values",mat,realRoots,true,m -> MaterialTensor.SecondRank.principalValues(m,Rational.of(1,1<<20)));
        binary("rotate-tensor",mat,mat,mat,true,MaterialTensor.SecondRank::rotate);
        // certified spectral algebra
        binary("isolate-real-roots",math.polynomials.algebra(),q,realRoots,true,RealRoots::new);
        unary("root-table",realRoots,mat,true,RealRoots::table);
        unary("real-root-count",realRoots,n,false,r -> BigInteger.valueOf(r.realRootCount()));
        unary("negative-root-count",realRoots,n,false,r -> BigInteger.valueOf(r.countWithSign(-1)));
        unary("zero-root-count",realRoots,n,false,r -> BigInteger.valueOf(r.countWithSign(0)));
        // periodic fields and finite Fourier analysis
        unary("fourier",periodicFields,periodicFields,true,PeriodicField::fourier);
        unary("inverse-fourier",periodicFields,periodicFields,true,PeriodicField::inverseFourier);
        unary("field-norm-squared",periodicFields,cyc,false,PeriodicField::normSquared);
        unaryFlat("reciprocal-support",periodicFields,n,false,f -> { List<BigInteger> r=new ArrayList<>(); for(int i:f.support()) r.add(BigInteger.valueOf(i)); return r; });
        binary("field-add",periodicFields,periodicFields,periodicFields,true,PeriodicField::add);
        binary("convolve",periodicFields,periodicFields,periodicFields,true,PeriodicField::convolve);
        binary("correlate",periodicFields,periodicFields,periodicFields,true,PeriodicField::correlate);
        binary("multiply-pointwise",periodicFields,periodicFields,periodicFields,true,PeriodicField::multiplyPointwise);
        binary("field-translate",periodicFields,vec,periodicFields,true,(f,t) -> f.translate(ints(t)));
        binary("field-symmetry-action",periodicFields,mat,periodicFields,true,(f,w) -> f.act(arr(w)));
        // lattice dynamics
        unary("acoustic-sum-rule",forceConstants,b,false,Phonons.ForceConstantModel::satisfiesAcousticSumRule);
        unary("impose-acoustic-sum-rule",forceConstants,forceConstants,true,Phonons.ForceConstantModel::withAcousticSumRule);
        binary("force-constants-symmetric",forceConstants,sg,b,true,Phonons.ForceConstantModel::isInvariantUnder);
        binary("at-wavevector",forceConstants,vec,wavevectors,true,Phonons.Wavevector::new);
        unary("dynamical-matrix",wavevectors,dynamicalMatrices,true,Phonons.DynamicalMatrix::new);
        unary("hermitian",dynamicalMatrices,b,false,Phonons.DynamicalMatrix::isHermitian);
        unary("dynamical-characteristic-polynomial",dynamicalMatrices,math.polynomials.algebra(),true,Phonons.DynamicalMatrix::characteristicPolynomial);
        binary("phonon-spectrum",dynamicalMatrices,q,realRoots,true,Phonons.DynamicalMatrix::spectrum);
        unary("dynamically-stable",dynamicalMatrices,b,true,Phonons.DynamicalMatrix::isStable);
        flat("phonon-eigenvectors",dynamicalMatrices,q,vec,true,Phonons.DynamicalMatrix::eigenvectors);
        binary("phonon-branches",forceConstants,mat,mat,true,(m,path) -> { List<Rational[]> p=new ArrayList<>(); for(int i=0;i<path.rows();i++) p.add(arr3(path.row(i))); return Phonons.branches(m,p,Rational.of(1,1<<16)); });
        binary("anharmonic-energy",anharmonic,vec,q,true,Phonons.AnharmonicExpansion::energy);
        binary("anharmonic-translation-invariant",anharmonic,vec,b,true,Phonons.AnharmonicExpansion::invariantUnderTranslation);
        binary("cubic-mode-coupling",anharmonic,mat,q,true,(a,m) -> { if(m.rows()!=3) throw MathFailure.invalid("three mode rows required"); return a.cubicCoupling(m.row(0),m.row(1),m.row(2)); });
        binary("quartic-diagonal-coupling",anharmonic,mat,q,true,(a,m) -> { if(m.rows()!=2) throw MathFailure.invalid("two mode rows required"); return a.quarticDiagonal(m.row(0),m.row(1)); });
        // orientations, CSL, dislocations
        unary("quaternion-rotation",vec,mat,true,v -> { if(v.dimension()!=4) throw MathFailure.invalid("integral quaternion (a,b,c,d) required"); long[] x=new long[4]; for(int i=0;i<4;i++) { if(!v.get(i).denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("quaternion must be integral"); x[i]=v.get(i).numerator().longValueExact(); } return Rotations.fromQuaternion(x[0],x[1],x[2],x[3]); });
        unary("rotation-cos-angle",mat,q,true,Rotations::cosAngle);
        unary("rotation-axis",mat,vec,true,Rotations::axis);
        binary("misorientation",mat,mat,mat,true,Rotations::misorientation);
        binary("disorientation",mat,pg,mat,true,Rotations::disorientation);
        binary("bicrystal",lat,mat,bicrystals,true,Rotations.Bicrystal::new);
        unary("csl-basis",bicrystals,mat,true,Rotations.Bicrystal::cslBasis);
        unary("sigma",bicrystals,n,true,Rotations.Bicrystal::sigma);
        unary("dsc-basis",bicrystals,mat,true,Rotations.Bicrystal::dscBasis);
        unary("translation-state-count",bicrystals,n,true,Rotations.Bicrystal::translationStateCount);
        binary("boundary-plane-csl",bicrystals,vec,mat,true,(x,h) -> x.boundaryPlaneCsl(arr3(h)));
        binary("planar-sigma",bicrystals,vec,n,true,(x,h) -> x.planarSigma(arr3(h)));
        binary("frank-bilby",bicrystals,vec,vec,true,Rotations.Bicrystal::frankBilby);
        binary("dislocation",lat,mat,dislocations,true,(l,m) -> { if(m.rows()!=2 || m.columns()!=3) throw MathFailure.invalid("rows: Burgers vector; line direction"); return new Rotations.Dislocation(l,m.row(0),m.row(1)); });
        unary("dislocation-perfect",dislocations,b,false,Rotations.Dislocation::isPerfect);
        unary("dislocation-character-index",dislocations,n,false,d -> BigInteger.valueOf(Arrays.asList("edge","screw","mixed").indexOf(d.character())));
        unary("dislocation-energy-measure",dislocations,q,false,Rotations.Dislocation::energyMeasure);
        unary("glide-plane",dislocations,vec,true,Rotations.Dislocation::glidePlane);
        binary("dislocation-reaction-favourable",lat,mat,b,true,(l,m) -> { if(m.rows()!=3 || m.columns()!=3) throw MathFailure.invalid("rows: b1; b2; b3"); boolean[] r=Rotations.reaction(l,arr3(m.row(0)),arr3(m.row(1)),arr3(m.row(2))); if(!r[0]) throw MathFailure.undefined("Burgers vector not conserved: b1 != b2 + b3"); return r[1]; });
        law("Invariant-basis size of a kind under a point group is basis independent (21/13/9/6/5/3 elastic constants for -1/2m/mmm/4mmm/6mmm/m-3m)");
        law("Finite DFT: inverse(fourier(f)) = f, Parseval |grid| sum|f|^2 = sum|F|^2, fourier(f*g) = fourier(f) fourier(g)");
        law("D(q) is Hermitian; eigenvalues of the pencil (D, M) are real; acoustic sum rule gives three zero eigenvalues at q = 0");
        law("For coincidence rotations [L : CSL] = Sigma = [DSC : L] and [DSC : CSL] = Sigma^2");
    }
    static Rational[] arr3(RationalVector v) { return CrystalLatticeAlgebra.arr3(v); }
    static int[] ints(RationalVector v) { Rational[] r=arr3(v); int[] x=new int[3]; for(int i=0;i<3;i++) { if(!r[i].denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("grid translation must be integral"); x[i]=r[i].numerator().intValueExact(); } return x; }
    static Rational[][] arr(RationalMatrix m) { if(m.rows()!=3 || m.columns()!=3) throw MathFailure.invalid("3x3 matrix required"); Rational[][] a=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) a[i][j]=m.get(i,j); return a; }
}
