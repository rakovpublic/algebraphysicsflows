package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.lang.reflect.Field;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Rehashing an AD-93-conditional report cannot supply an eigenline or the missing compression equality. */
public class SpectralRestrictionSemanticBoundaryTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static RationalMatrix diag(long a,long b){return new RationalMatrix(new Rational[][]{{Rational.of(a),Rational.ZERO},{Rational.ZERO,Rational.of(b)}});}
    private static SpectralRestrictionCertificate actual(boolean eigenline,boolean wrongPost){SpectralFlagRequest spatial=new SpectralFlagRequest("restriction-boundary",diag(1,1),diag(1,3),1);SpectralRestrictionRequest r=new SpectralRestrictionRequest(spatial,new RationalVector(Rational.ONE,eigenline?Rational.ZERO:Rational.ONE),wrongPost?new RationalMatrix(new Rational[][]{{Rational.of(9)}}):null);return(SpectralRestrictionCertificate)M.flow(M.nativeLocalDynamics.restrictionInputs(),Collections.singletonList(r)).performAlgebraTransfer("NativeLocalDynamics.spectral-restriction").collectAlgebraItems().get(0).getResult();}
    private static void set(SpectralRestrictionCertificate r,String key,Object value)throws Exception{Field f=SpectralRestrictionCertificate.class.getDeclaredField(key);f.setAccessible(true);f.set(r,value);}
    private static void rebind(SpectralRestrictionCertificate r)throws Exception{set(r,"identity",new DerivationIdentity(r.identity.operationId,r.input.canonical(),r.certificatePayload(),r.input.spatial.region,r.identity.provenance));assertTrue(r.identity.validFor(r.identity.operationId,r.input.canonical(),r.certificatePayload(),r.input.spatial.region,r.identity.provenance));}
    private static long serial(SpectralRestrictionCertificate r){return Long.parseLong(r.identity.runId.substring(r.identity.runId.lastIndexOf(':')+1));}
    @Test public void nonEigenlineCannotBePromotedWithFreshIdentity()throws Exception{SpectralRestrictionCertificate r=actual(false,false);assertTrue(r.isValid());assertFalse(r.eigenline);set(r,"eigenline",true);set(r,"invariantComplement",true);set(r,"status",SpectralRestrictionCertificate.Status.CONDITIONAL_ON_AD93);rebind(r);assertFalse(r.isValid());}
    @Test public void wrongPostTensorCannotBeRelabelledAsVerifiedCompression()throws Exception{SpectralRestrictionCertificate r=actual(true,true);assertTrue(r.isValid());assertEquals(Boolean.FALSE,r.postMatchesRestriction);set(r,"postMatchesRestriction",Boolean.TRUE);set(r,"status",SpectralRestrictionCertificate.Status.CONDITIONAL_ON_AD93);rebind(r);assertFalse(r.isValid());}
    @Test public void omittedCandidateAndBooleanMetadataAreRecomputed()throws Exception{for(String key:new String[]{"eigenvalueCandidate","eigenline","invariantComplement"}){SpectralRestrictionCertificate r=actual(true,false);set(r,key,key.equals("eigenvalueCandidate")?Rational.of(999):Boolean.FALSE);rebind(r);assertFalse(key,r.isValid());}}
    @Test public void replayIsPureAndNeverAdoptsThePhysicalPremise(){SpectralRestrictionCertificate first=actual(true,false);for(int i=0;i<4;i++)assertTrue(first.isValid());SpectralRestrictionCertificate next=actual(true,false);assertEquals(serial(first)+1,serial(next));assertFalse(first.nativeRestriction());assertEquals(DerivationProvenance.CONDITIONAL,first.identity.provenance);assertEquals(SpectralRestrictionCertificate.Status.CONDITIONAL_ON_AD93,first.status);}
}
