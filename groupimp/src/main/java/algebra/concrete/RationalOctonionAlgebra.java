package algebra.concrete;

import mathematics.numbers.*;

/** The rational Cayley division algebra, with its nonassociative product and exact subalgebras. */
public final class RationalOctonionAlgebra extends ConcreteAlgebra<RationalOctonion> {
    private final algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OctonionOverlapRequest> overlapInputs;
    private final algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OctonionOverlap> overlaps;
    private final algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OrbitReductionRequest> reductionInputs;
    private final algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OrbitReduction> reductions;
    public algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OctonionOverlapRequest> overlapInputs(){return overlapInputs;}
    public algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OctonionOverlap> overlaps(){return overlaps;}
    public algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OrbitReductionRequest> reductionInputs(){return reductionInputs;}
    public algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.OrbitReduction> reductions(){return reductions;}
    private final algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.DivisionModule> colourModules;
    public algebra.imp.Algebra<mathematics.jordan.TannakianCategoryObject.DivisionModule> colourModules(){return colourModules;}
    public RationalOctonionAlgebra(RationalField rationals,RationalComplexField complex,
                                   RationalImaginaryAlgebra imaginaries,RationalQuaternionAlgebra quaternions,
                                   RationalVectorFamily vectors,RationalMatrixFamily matrices,BooleanAlgebra truth) {
        super(carrier("O(Q)",RationalOctonion.class,"Rational octonions in the Cayley-Dickson basis 1,i,j,k,l,il,jl,kl",x -> true),rationals.unit());
        closed("add",false,RationalOctonion::add);
        closed("subtract",false,RationalOctonion::subtract);
        closed("multiply",false,RationalOctonion::multiply);
        closed("divide-right",true,RationalOctonion::divideRight);
        closed("divide-left",true,RationalOctonion::divideLeft);
        unary("negate",algebra(),algebra(),false,RationalOctonion::negate);
        unary("conjugate",algebra(),algebra(),false,RationalOctonion::conjugate);
        unary("inverse",algebra(),algebra(),true,RationalOctonion::inverse);
        unary("norm-squared",algebra(),rationals.algebra(),false,RationalOctonion::normSquared);
        unary("real-part",algebra(),rationals.algebra(),false,RationalOctonion::realPart);
        unary("to-rational",algebra(),rationals.algebra(),true,RationalOctonion::toRational);
        unary("to-boolean",algebra(),truth.algebra(),true,value -> BooleanAlgebra.decode(value.isZero(),value.isOne(),"O(Q)"));
        unaryFlat("components",algebra(),rationals.algebra(),false,RationalOctonion::components);
        unary("imaginary-part",algebra(),vectors.algebra(),false,RationalOctonion::imaginaryPart);
        unary("to-vector",algebra(),vectors.algebra(),true,RationalOctonion::toVector);
        unary("from-vector",vectors.algebra(),algebra(),true,RationalOctonion::fromVector);
        binary("scale",algebra(),rationals.algebra(),algebra(),false,RationalOctonion::scale);
        binary("equal",algebra(),algebra(),truth.algebra(),false,RationalOctonion::equals);
        unary("embed-rational",rationals.algebra(),algebra(),false,RationalOctonion::scalar);
        unary("embed-complex",complex.algebra(),algebra(),false,RationalOctonion::fromComplex);
        unary("to-complex",algebra(),complex.algebra(),true,RationalOctonion::toComplex);
        unary("embed-imaginary",imaginaries.algebra(),algebra(),false,RationalOctonion::fromImaginary);
        unary("to-imaginary",algebra(),imaginaries.algebra(),true,RationalOctonion::toImaginary);
        unary("embed-quaternion",quaternions.algebra(),algebra(),false,RationalOctonion::fromQuaternion);
        unary("to-quaternion",algebra(),quaternions.algebra(),true,RationalOctonion::toQuaternion);
        unary("left-multiplication-matrix",algebra(),matrices.algebra(),false,RationalOctonion::leftMultiplicationMatrix);
        colourModules=carrier("OctonionOrbitModule",mathematics.jordan.TannakianCategoryObject.DivisionModule.class,"Actual nonzero imaginary axis, explicit normalization field and stabilizer fundamental; conditional internal module, no fold map",x->x!=null&&x.valid()&&x.kind==mathematics.jordan.TannakianCategoryObject.DivisionModule.Kind.OCTONION_STABILIZER);
        unary("octonion-orbit-module",algebra(),colourModules,true,mathematics.jordan.TannakianCategoryObject::octonionFundamental);
        overlapInputs=carrier("ActualOctonionOverlapInput",mathematics.jordan.TannakianCategoryObject.OctonionOverlapRequest.class,"Actual produced source/target colour modules and proposed multiplication-preserving overlap",x->x!=null&&x.valid());
        overlaps=carrier("ActualOctonionOverlap",mathematics.jordan.TannakianCategoryObject.OctonionOverlap.class,"Verified multiplication, actual-axis, complex-module and Hermitian overlap squares",x->x!=null&&x.valid());
        unary("octonion-orbit-overlap",overlapInputs,overlaps,true,mathematics.jordan.TannakianCategoryObject::octonionOverlap);
        reductionInputs=carrier("SuppliedOctonionReductionInput",mathematics.jordan.TannakianCategoryObject.OrbitReductionRequest.class,"Explicit supplied orbit-section overlap diagram; no identity filling",x->x!=null&&x.valid());
        reductions=carrier("SuppliedOctonionReduction",mathematics.jordan.TannakianCategoryObject.OrbitReduction.class,"Every supplied triangle checked by actual module composition; not a source-selected physical section",x->x!=null&&x.valid());
        unary("octonion-orbit-reduction",reductionInputs,reductions,true,mathematics.jordan.TannakianCategoryObject::orbitReduction);
        unaryFlat("actual-axis-stabilizer-derivations",algebra(),matrices.algebra(),true,RationalOctonionDerivations::stabilizerOf);
        unaryFlat("su3-stabilizer-derivations",algebra(),matrices.algebra(),false,
                ignored -> mathematics.numbers.RationalOctonionDerivations.su3StabilizerCandidates());
        unaryFlat("octonion-clifford-generators",rationals.unit(),matrices.algebra(),false,
                ignored -> mathematics.numbers.OctonionSpinorModule.cliffordGenerators());
        unary("octonion-clifford-residuals",rationals.unit(),matrices.algebra(),true,
                ignored -> mathematics.numbers.OctonionSpinorModule.cliffordResiduals());
        unary("octonion-chirality-element",rationals.unit(),matrices.algebra(),false,
                ignored -> mathematics.numbers.OctonionSpinorModule.chiralityElement());
        unary("octonion-chirality-certificate",rationals.unit(),matrices.algebra(),true,
                ignored -> mathematics.numbers.OctonionSpinorModule.chiralityCertificate());
        unary("octonion-clifford-generated-dimension",rationals.unit(),rationals.algebra(),false,
                ignored -> Rational.of(mathematics.numbers.OctonionSpinorModule.generatedAlgebraDimension()));
        unary("octonion-clifford-commutant-dimension",rationals.unit(),rationals.algebra(),false,
                ignored -> Rational.of(mathematics.numbers.OctonionSpinorModule.cliffordCommutantDimension()));
        unary("octonion-left-nucleus-dimension",rationals.unit(),rationals.algebra(),false,
                ignored -> Rational.of(mathematics.numbers.OctonionSpinorModule.octonionLeftNucleusDimension()));
        unaryFlat("octonion-graded-double-generators",rationals.unit(),matrices.algebra(),false,
                ignored -> OctonionSpinorModule.gradedDoubleGenerators(false));
        unaryFlat("octonion-graded-complex-double-generators",rationals.unit(),matrices.algebra(),false,
                ignored -> OctonionSpinorModule.gradedDoubleGenerators(true));
        unary("octonion-graded-complex-double-grading",rationals.unit(),matrices.algebra(),false,
                ignored -> OctonionSpinorModule.gradedDoubleGrading(true));
        unary("octonion-graded-double-complex-structure",rationals.unit(),matrices.algebra(),false,
                ignored -> OctonionSpinorModule.gradedDoubleComplexStructure());
        unary("octonion-graded-complex-double-certificate",rationals.unit(),matrices.algebra(),true,
                ignored -> OctonionSpinorModule.gradedComplexDoubleCertificate());
        unary("octonion-conditional-orbifold-projector",vectors.algebra(),matrices.algebra(),true,OctonionSpinorModule::orbifoldConstantModeProjector);
        unary("octonion-conditional-orbifold-certificate",vectors.algebra(),matrices.algebra(),true,OctonionSpinorModule::orbifoldConstantModeCertificate);
        binary("octonion-transported-endpoint-projector",vectors.algebra(),matrices.algebra(),matrices.algebra(),true,OctonionSpinorModule::transportedEndpointProjector);
        unary("from-left-multiplication-matrix",matrices.algebra(),algebra(),true,RationalOctonion::fromLeftMultiplicationMatrix);
        constant("zero",RationalOctonion.ZERO); constant("one",RationalOctonion.ONE);
        constant("i",RationalOctonion.I); constant("j",RationalOctonion.J); constant("k",RationalOctonion.K);
        constant("l",RationalOctonion.L); constant("il",RationalOctonion.IL);
        constant("jl",RationalOctonion.JL); constant("kl",RationalOctonion.KL);
        law("Legacy su3-stabilizer-derivations ignores its argument and always fixes the selected e4/l. Only actual-axis-stabilizer-derivations and octonion-orbit-module consume u. Compact real G2 orbits are indexed by norm, not by rational transitivity. Normalization uses the explicitly recorded positive square-root extension. No physical fold map or nonzero vacuum is inferred.");
        law("The Cayley-Dickson basis is 1,i,j,k,l,il,jl,kl with (a,b)(c,d)=(ac-conj(d)b, da+b conj(c)); multiplication is noncommutative and nonassociative but alternative.");
        law("Squared norm is the sum of the eight rational coordinate squares and is multiplicative; every nonzero rational octonion has inverse conjugate(x)/norm-squared(x).");
        law("Left and right quotients use the octonion inverse property. Products of three factors must retain parentheses because multiplication is nonassociative.");
        law("H(Q), Q(i), iQ and Q embed as the declared coordinate subalgebras; projections are partial and require all omitted coordinates to vanish.");
        law("Boolean decoding accepts only octonion zero and one. The regular representation is the 8 by 8 rational matrix of left multiplication in the declared basis.");
    }
}
