package algebra.verification;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.linear.RationalField;
import mathematics.linear.RationalComplexField;
import mathematics.linear.RationalImaginaryAlgebra;
import mathematics.linear.RationalQuaternionAlgebra;
import mathematics.linear.RationalOctonionAlgebra;
import mathematics.linear.RationalVectorFamily;
import mathematics.linear.RationalMatrixFamily;
import mathematics.linear.BooleanAlgebra;
import java.util.List;

public class VerifierTestRunner {
    public static void main(String[] args) {
        // Dependencies would normally be injected by a DI framework or a Factory
        // We use the standard construction for the DixonZ2 Algebra
        RationalDixonZ2Algebra algebra = new RationalDixonZ2Algebra(
            RationalField.instance(),
            RationalComplexField.instance(),
            RationalImaginaryAlgebra.instance(),
            RationalQuaternionAlgebra.instance(),
            RationalOctonionAlgebra.instance(),
            RationalVectorFamily.instance(),
            RationalMatrixFamily.instance(),
            BooleanAlgebra.instance()
        );

        StandardModelVerifier verifier = new StandardModelVerifier(algebra);
        List<StandardModelVerifier.VerificationResult> results = verifier.auditStandardModelDerivation();
        
        for (StandardModelVerifier.VerificationResult result : results) {
            System.out.println(result);
        }
    }
}
