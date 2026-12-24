package algebra.concrete;
import algebra.imp.Algebra;
import mathematics.linear.*;
import mathematics.structures.FiniteBlockK0;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import mathematics.topology.FiniteSpectralTripleCertificate;
import java.math.BigInteger;

public final class ComplexOperatorAlgebra extends ConcreteAlgebra<ComplexOperator>{
    public final Algebra<ComplexRationalMatrix> matrices=carrier("GaussianMatrix(Qi)",ComplexRationalMatrix.class,"Finite exact Gaussian-rational matrices",a->true);
    public final Algebra<FiniteComplexSpectralTriple> triples=carrier("FiniteComplexSpectralTriple",FiniteComplexSpectralTriple.class,"Finite supplied complex spectral geometry",a->true);
    public final Algebra<FiniteComplexRealStructure> realStructures=carrier("FiniteComplexRealStructure",FiniteComplexRealStructure.class,"Antiunitary U K and standard KO signs",a->true);
    public final Algebra<FiniteSpectralTripleCertificate> spectralCertificates=carrier("SuppliedFiniteSpectralCertificate",FiniteSpectralTripleCertificate.class,"Exact supplied finite-data verification and basis covariance;never a native fermion or analytic index",a->a!=null&&a.valid());
    public ComplexOperatorAlgebra(ConcreteMathematics m){
        super(carrier("ComplexOperator(Qi)",ComplexOperator.class,"Gaussian-rational finite matrix operator foundations",a->true),m.unit);
        closed("add",true,ComplexOperator::add);closed("compose",true,ComplexOperator::multiply);closed("commutator",true,ComplexOperator::commutator);closed("tensor",true,ComplexOperator::tensor);
        unary("adjoint",algebra(),algebra(),false,ComplexOperator::adjoint);unary("conjugate",algebra(),algebra(),false,ComplexOperator::conjugate);unary("inverse",algebra(),algebra(),true,ComplexOperator::inverse);
        binary("scale",algebra(),m.complexRationals.algebra(),algebra(),false,ComplexOperator::scale);
        unary("from-real-matrix",m.rectangularMatrices.algebra(),algebra(),true,ComplexOperator::real);
        unary("from-matrix",matrices,algebra(),true,ComplexOperator::new);unary("matrix",algebra(),matrices,false,ComplexOperator::matrix);
        binary("matrix-from-parts",m.rectangularMatrices.algebra(),m.rectangularMatrices.algebra(),matrices,true,(a,b)->{if(a.rows()!=b.rows()||a.columns()!=b.columns())throw MathFailure.invalid("Gaussian matrix parts have different shapes");return new ComplexRationalMatrix(a,b);});
        unary("matrix-real-part",matrices,m.rectangularMatrices.algebra(),false,ComplexRationalMatrix::realPart);unary("matrix-imaginary-part",matrices,m.rectangularMatrices.algebra(),false,ComplexRationalMatrix::imaginaryPart);
        unary("realification",algebra(),m.rectangularMatrices.algebra(),false,ComplexOperator::realification);unary("from-realification",m.rectangularMatrices.algebra(),algebra(),true,ComplexOperator::fromRealification);
        unary("is-self-adjoint",algebra(),m.booleans.algebra(),false,ComplexOperator::selfAdjoint);unary("is-unitary",algebra(),m.booleans.algebra(),false,ComplexOperator::unitary);unary("is-projection",algebra(),m.booleans.algebra(),false,ComplexOperator::projection);unary("is-positive",algebra(),m.booleans.algebra(),false,ComplexOperator::positive);unary("is-density",algebra(),m.booleans.algebra(),false,ComplexOperator::density);
        unary("norm-squared",algebra(),m.rationals.algebra(),true,ComplexOperator::normSquared);unaryFlat("commutant-basis-Q",algebra(),algebra(),true,ComplexOperator::commutantBasisQ);
        binary("expectation",algebra(),algebra(),m.rationals.algebra(),true,ComplexOperator::expectation);binary("functional-calculus",algebra(),m.polynomials.algebra(),algebra(),true,ComplexOperator::functionalCalculus);
        unary("projection-class",algebra(),m.finiteKTheory.algebra(),true,a->{if(!a.projection())throw MathFailure.undefined("Complex K0 bridge needs a Hermitian projection");return new FiniteBlockK0(new int[]{a.matrix().rows()},new BigInteger[]{BigInteger.valueOf(a.realification().rank()/2)});});
        binary("equal",algebra(),algebra(),m.booleans.algebra(),false,ComplexOperator::equals);
        unary("from-real-triple",m.operators.triples,triples,true,FiniteComplexSpectralTriple::fromReal);
        binary("from-dirac-representation",algebra(),m.tensors.algebra(),triples,true,FiniteComplexSpectralTriple::fromRepresentation);
        binary("with-grading",triples,algebra(),triples,true,FiniteComplexSpectralTriple::withGrading);
        unary("dirac",triples,algebra(),false,FiniteComplexSpectralTriple::dirac);unary("grading",triples,algebra(),true,FiniteComplexSpectralTriple::grading);unary("is-even",triples,m.booleans.algebra(),false,FiniteComplexSpectralTriple::even);
        unaryFlat("represented-generators",triples,algebra(),false,FiniteComplexSpectralTriple::generators);unaryFlat("dirac-commutators",triples,algebra(),false,FiniteComplexSpectralTriple::commutators);
        binary("even-left-product",triples,triples,triples,true,FiniteComplexSpectralTriple::evenLeftProduct);
        binary("polynomial-spectral-action",triples,m.polynomials.algebra(),m.rationals.algebra(),false,FiniteComplexSpectralTriple::polynomialSpectralAction);
        binary("heat-trace-Taylor",triples,m.naturals.algebra(),m.polynomials.algebra(),true,(a,n)->{if(n.compareTo(BigInteger.valueOf(12))>0)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Finite heat Taylor limit 12");return a.heatTraceTaylor(n.intValueExact());});
        binary("antiunitary-with-KO",algebra(),m.naturals.algebra(),realStructures,true,(u,k)->{if(k.compareTo(BigInteger.valueOf(7))>0)throw MathFailure.invalid("KO dimension must be 0..7");return new FiniteComplexRealStructure(u,k.intValueExact());});
        unary("J-unitary-part",realStructures,algebra(),false,FiniteComplexRealStructure::unitaryPart);unary("KO-dimension",realStructures,m.naturals.algebra(),false,j->BigInteger.valueOf(j.koDimension()));
        binary("J-conjugate",realStructures,algebra(),algebra(),true,FiniteComplexRealStructure::conjugateByJ);
        binary("verify-real-structure",triples,realStructures,m.booleans.algebra(),false,(a,j)->j.verify(a));
        binary("certify-real-triple",triples,realStructures,spectralCertificates,true,FiniteSpectralTripleCertificate::certify);
        binary("transport-real-triple-certificate",spectralCertificates,algebra(),spectralCertificates,true,FiniteSpectralTripleCertificate::transport);
        unary("certificate-relations-hold",spectralCertificates,m.booleans.algebra(),false,a->a.z("finite_relations_hold"));
        law("Supplied finite spectral certificates carry actual typed triple/J,exact raw matrices and every KO,grading,order-zero/one residual including adjoints. Valid negative relation reports are not positive triples. Unitary basis covariance uses U'=W U W^T for antiunitary J;neither operation supplies native spacetime/descent/analytic-index inputs or promotes caller premises.");
        law("Matrices over Q(i) inside M_n(C), n<=8, conjugate-transpose adjoint, exact Hermitian Schur positivity. Norm squared requires rational Gram spectrum; no algebraic/numeric fallback. Not norm complete. Commutant basis is over Q, dimension solver n<=4.");
        law("Finite complex supplied *-representations and grading, true antiunitary J=U K with KO signs eps=(++----++), epsD=(+-+++-++), even epsGamma=(+,-,+,-), including adjoints in order-zero/one checks. No automatic spin/manifold reconstruction.");
        law("Even-left product D=D1 tensor 1+gamma1 tensor D2, represented generators and product grading, total H dimension<=8 and <=8 distinct supplied generators. Polynomial spectral action Tr p(D^2); finite heat-trace Taylor through degree12, NOT continuum Seeley-DeWitt coefficients.");
    }
}
