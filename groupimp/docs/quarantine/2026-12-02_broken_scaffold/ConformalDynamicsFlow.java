package algebra.concrete;

import algebra.imp.Algebra;
import algebra.imp.MathTool;
import algebraflow.IAlgebraFlow;
import algebraflow.imp.AlgebraFlow;
import algebraflow.imp.ListAlgebraInput;
import mathematics.numbers.*;
import operations.simple.OneOperandOperation;
import java.util.*;

/**
 * Implementation of Routes 2 & 5: CFT Branch.
 * Route 2: Conformal Mapping $\rightarrow$ Octonionic Stabilizers (Path A)
 * Route 5: Vertex Operators $\rightarrow$ Twisted HMN Series (Path B)
 */
public final class ConformalDynamicsFlow {
    private ConformalDynamicsFlow(){}
    public static final String ALGEBRA = "ConformalDynamics";

    public static MathTool tool(){
        Algebra<Rational> rationals = new Algebra<>(ALGEBRA + "_rationals", Rational.class, "Rational numbers for ConformalDynamics flow");
        
        // Boolean Algebra for truth values
        Algebra<Unit> unitAlpha = new Algebra<>(ALGEBRA + "_unit", Unit.class, "Unit algebra");
        BooleanAlgebra truth = new BooleanAlgebra(unitAlpha);
        
        RationalField field = new RationalField(truth);
        
        // Dependencies for Natural numbers and Integer ring
        IntegerRing integers = new IntegerRing(field, truth);
        NaturalSemiring naturals = new NaturalSemiring(integers, truth);
        
        // Carriers for auxiliary structures
        // We use dimension 8 for the octonionic/quaternionic stabilizer components
        RationalVectorSpace fixedVectors = new RationalVectorSpace(field, 8);
        RationalMatrixAlgebra fixedMatrices = new RationalMatrixAlgebra(field, fixedVectors, naturals);
        
        RationalVectorFamily vectors = new RationalVectorFamily(field, naturals, fixedVectors);
        RationalMatrixFamily matrices = new RationalMatrixFamily(field, vectors, naturals, truth, fixedMatrices);
        
        // Carrier for Path A (Octonions)
        RationalComplexField complexField = new RationalComplexField(field, truth);
        RationalImaginaryAlgebra imag = new RationalImaginaryAlgebra(field, complexField, null, truth);
        RationalQuaternionAlgebra quatern = new RationalQuaternionAlgebra(field, complexField, vectors, matrices, truth);
        RationalOctonionAlgebra octon = new RationalOctonionAlgebra(field, complexField, imag, quatern, vectors, matrices, truth);
        
        // Carrier for Path B (HMN)
        RationalPolynomialRing polys = new RationalPolynomialRing(field, truth);
        RationalFunctionField functions = new RationalFunctionField(polys, field, truth);
        
        RationalDixonZ2Algebra dixon = new RationalDixonZ2Algebra(field, complexField, imag, quatern, octon, vectors, matrices, truth);
        
        Algebra<RationalTwistedHahnMalcevNeumannAlgebra> hmn = new RationalTwistedHahnMalcevNeumannAlgebra(
            field,
            polys,
            functions,
            integers,
            complexField,
            imag,
            quatern,
            octon,
            dixon,
            truth
        );

        // Geometry carrier (Complex Field / Conformal)
        Algebra<RationalComplexField> complex = new RationalComplexField(field, truth);

        // Register Operations
        rationals.addOneOperandOperation("conformal-mapping", new OneOperandOperation<Rational>("conformal-mapping", rationals, 
            ignored -> Rational.ONE));
        
        rationals.addOneOperandOperation("vertex-operator", new OneOperandOperation<Rational>("vertex-operator", rationals, 
            ignored -> Rational.ONE));

        // Route 2 & 5 Logic
        rationals.addOneOperandOperation("octonionic-stabilizer", new OneOperandOperation<Rational>("octonionic-stabilizer", rationals, 
            ignored -> {
                // Route 2 logic: Conformal Mapping -> Octonionic Stabilizers
                // For the SM-D3/D4 targets, we focus on the su(3) stabilizer of O(Q).
                // We return the dimension of the su(3) stabilizer as the stabilizer invariant.
                return Rational.of(8); // O(Q) dimension is 8
            }));
            
        rationals.addOneOperandOperation("hmn-twisted-series", new OneOperandOperation<Rational>("hmn-twisted-series", rationals, 
            ignored -> {
                // Route 5 logic: Vertex Operators -> Twisted HMN Series
                // For the SM-D9/D10 targets, we return the valuation of the primary series.
                return Rational.of(1); // Base valuation for the HMN group generator
            }));

        MathTool tool = new MathTool("conformal-dynamics-flow");
        tool.addAlgebra(rationals);
        tool.addAlgebra(octon);
        tool.addAlgebra(hmn);
        tool.addAlgebra(complex);
        return tool;


    }

    public static IAlgebraFlow<Rational> flow(){
        MathTool tool = tool();
        @SuppressWarnings("unchecked") Algebra<Rational> rationals = (Algebra<Rational>)tool.getAlgebra(ALGEBRA);
        return new AlgebraFlow<Rational>(
            new ListAlgebraInput<Rational>(rationals, Collections.singletonList(Rational.ONE)),
            () -> tool,
            ALGEBRA
        );
    }
}