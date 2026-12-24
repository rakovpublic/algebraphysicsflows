package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.lang.reflect.Field;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** A fresh hash is not a proof of a canonical cut,particularly inside a tied eigenspace. */
public class SpectralFlagSemanticBoundaryTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static RationalMatrix diag(long a,long b){return new RationalMatrix(new Rational[][]{{Rational.of(a),Rational.ZERO},{Rational.ZERO,Rational.of(b)}});}
    private static SpectralFlag flag(boolean tie){SpectralFlagRequest r=new SpectralFlagRequest("spectral-boundary",diag(1,1),diag(1,tie?1:3),1);return(SpectralFlag)M.flow(M.nativeLocalDynamics.spectralInputs(),Collections.singletonList(r)).performAlgebraTransfer("NativeLocalDynamics.spectral-flag").collectAlgebraItems().get(0).getResult();}
    private static void set(SpectralFlag f,String field,Object value)throws Exception{Field p=SpectralFlag.class.getDeclaredField(field);p.setAccessible(true);p.set(f,value);}
    private static void rebind(SpectralFlag f)throws Exception{set(f,"identity",new DerivationIdentity(f.identity.operationId,f.input.canonical(),f.certificatePayload(),f.input.region,f.identity.provenance));assertTrue(f.identity.validFor(f.identity.operationId,f.input.canonical(),f.certificatePayload(),f.input.region,f.identity.provenance));}
    private static long serial(SpectralFlag f){return Long.parseLong(f.identity.runId.substring(f.identity.runId.lastIndexOf(':')+1));}
    @Test public void freshlyRehashedLineAtATieIsRejected()throws Exception{SpectralFlag f=flag(true);assertTrue(f.isValid());assertEquals(SpectralFlag.Status.SPECTRAL_FLAG_NOT_CANONICAL,f.status);set(f,"projector",diag(1,0));set(f,"selectedRank",Integer.valueOf(1));set(f,"status",SpectralFlag.Status.CANONICAL_GAP_FLAG);rebind(f);assertFalse(f.isValid());}
    @Test public void rehashedMetadataOutsideLegacyPayloadCannotBeChanged()throws Exception{String[] names={"minimumEigenvalue","gapLower","gapUpper","lowerRank","clusterRank","coefficientField"};Object[] values={Rational.of(999),Rational.of(999),Rational.of(999),Integer.valueOf(99),Integer.valueOf(99),"FAKE_FIELD"};for(int i=0;i<names.length;i++){SpectralFlag f=flag(false);assertTrue(f.isValid());set(f,names[i],values[i]);rebind(f);assertFalse(names[i],f.isValid());}}
    @Test public void semanticReplayDoesNotAllocateExecutionIdentities(){SpectralFlag first=flag(true);for(int i=0;i<4;i++)assertTrue(first.isValid());SpectralFlag second=flag(true);assertEquals(serial(first)+1,serial(second));assertEquals(first.identity.outputHash,second.identity.outputHash);}
}
