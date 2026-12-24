package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Contract/interface controls;existing concrete carriers and mathematical engines are reused. */
public class Session101SchemaContractTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static RationalVector v(long n){return new RationalVector(new Rational[]{Rational.of(n)});}
    private static RationalMatrix one(){return new RationalMatrix(new Rational[][]{{Rational.ONE}});}
    private static ResetDifferentialCertificate reset(ResetDifferentialInput input){return(ResetDifferentialCertificate)M.flow(M.nativeResetDifferentials.inputs(),Collections.singletonList(input)).performAlgebraTransfer("NativeResetDifferential.differentiate").collectAlgebraItems().get(0).getResult();}
    private static ResetStateCertificate state(ResetStateRequest input){return(ResetStateCertificate)M.flow(M.nativeResetDifferentials.stateInputs(),Collections.singletonList(input)).performAlgebraTransfer("NativeResetDifferential.constraint-transport").collectAlgebraItems().get(0).getResult();}
    private static IntrinsicCarrierResult intrinsic(){return(IntrinsicCarrierResult)M.flow(M.finiteVectors.algebra(),Collections.singletonList(new RationalVector())).performAlgebraTransfer("LocalCarrierAtlas.p7-atlas").performAlgebraTransfer("p7-intrinsic-carrier").collectAlgebraItems().get(0).getResult();}
    @Test public void constraintContractKeepsAbsenceExplicit(){ResetStateCertificate actual=state(new ResetStateRequest(reset(ResetDifferentialInput.absent("r")),null,null));ConstraintTransportResult r=actual;assertTrue(actual.isValid());assertFalse(r.actualPostState().isPresent());assertFalse(r.preConstraintResidual().isPresent());assertFalse(r.postConstraintResidual().isPresent());assertFalse(r.generatorIdentityVerified());assertFalse(r.constraintEventPreserved());assertFalse(r.nativeTransportDerived());assertSame(actual.identity,r.producingIdentity());assertSame(actual.resetProducer,r.differentialParentIdentity());}
    @Test public void globalIdentityDoesNotMeanAnOffConstraintEventWasPreserved(){ResetDifferentialCertificate d=reset(ResetDifferentialInput.linear("r",new Rational[][]{{Rational.ONE}},new Rational[][]{{Rational.ONE}}));ResetStateRequest.ConstraintModule c=new ResetStateRequest.ConstraintModule(one(),v(0),one(),v(0),one());for(long point:new long[]{0,1}){ResetStateCertificate actual=state(new ResetStateRequest(d,v(point),c));ConstraintTransportResult r=actual;assertTrue(actual.isValid());assertTrue(r.actualPostState().isPresent());assertEquals(v(point),r.actualPostState().get());assertTrue(r.generatorIdentityVerified());assertEquals(point==0,r.constraintEventPreserved());assertFalse(r.nativeTransportDerived());}}
    @Test public void frameFreeReadContractDoesNotCreatePhysicalDescentOrGenerations(){IntrinsicCarrierResult actual=intrinsic();assertTrue(actual.valid());FrameFreeCarrierResult r=actual;assertEquals(FrameFreeCarrierResult.Scope.INTRINSIC_FINITE_FREE_PATH_GROUPOID,r.carrierScope());assertEquals(actual.i("rank"),r.fibreRank());assertFalse(r.fibreRecords().isEmpty());assertFalse(r.transportRecords().isEmpty());assertFalse(r.componentRecords().isEmpty());assertFalse(r.sourceFrameAssigned());assertFalse(r.selectedQ());assertFalse(r.pathIndependentTrivialisationClaimed());assertFalse(r.physicalConnectionClaimed());assertFalse(r.physicalFamilyDerived());assertFalse(r.physicalFamilyCount().isPresent());assertFalse(r.basisChangeLaw().isEmpty());assertFalse(r.recordedIsomorphismProof().isEmpty());}
    @Test public void actualIntrinsicCarrierRejectsPromotedConnectionAndTrivialisation(){IntrinsicCarrierResult actual=intrinsic();for(String key:new String[]{"physical_connection_claimed","path_independent_trivialisation_claimed"}){Map<String,Object> c=new LinkedHashMap<>(actual.certificate());c.put(key,true);IntrinsicCarrierResult claimed=new IntrinsicCarrierResult(actual.operation(),actual.provenance(),actual.status(),actual.assumptions(),actual.sourceQuotes(),c,actual.hypotheses());assertFalse(claimed.valid());}}
}
