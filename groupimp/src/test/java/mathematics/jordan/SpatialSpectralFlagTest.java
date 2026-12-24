package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class SpatialSpectralFlagTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static RationalMatrix mat(long[][] x){Rational[][] a=new Rational[x.length][x[0].length];for(int i=0;i<x.length;i++)for(int j=0;j<x[i].length;j++)a[i][j]=Rational.of(x[i][j]);return new RationalMatrix(a);}
    private static RationalMatrix diag(long...x){long[][] a=new long[x.length][x.length];for(int i=0;i<x.length;i++)a[i][i]=x[i];return mat(a);}
    @SuppressWarnings("unchecked") private static <I,O> O run(Algebra<I> a,I x,String op){return (O)M.flow(a,Collections.singletonList(x)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static SpectralFlag flag(RationalMatrix g,RationalMatrix u,int k){return run(M.nativeLocalDynamics.spectralInputs(),new SpectralFlagRequest("r",g,u,k),"NativeLocalDynamics.spectral-flag");}
    private static void reject(Runnable r){try{r.run();fail("must reject");}catch(RuntimeException expected){}}
    @Test public void actualGapProjectorAndEigenspaces(){
        SpectralFlag f=flag(diag(1,1,1),diag(3,1,5),2);assertTrue(f.isValid());assertEquals(SpectralFlag.Status.CANONICAL_GAP_FLAG,f.status);
        assertEquals(diag(1,1,0),f.projector);assertEquals(Integer.valueOf(2),f.selectedRank);assertEquals(Integer.valueOf(1),f.qSel);
        assertEquals(Arrays.asList(Rational.of(1),Rational.of(3),Rational.of(5)),f.eigenvalues());assertFalse(f.nativeSelection());
        for(int j=0;j<f.eigenvalues().size();j++)for(RationalVector v:f.eigenspaces().get(j))assertEquals(v.scale(f.eigenvalues().get(j)),f.endomorphism.multiply(v));
    }
    @Test public void tiesReturnWholeClusterNotAnAssignedLine(){
        SpectralFlag f=flag(diag(1,1,1),diag(1,1,4),1);assertEquals(SpectralFlag.Status.SPECTRAL_FLAG_NOT_CANONICAL,f.status);
        assertNull(f.projector);assertNull(f.selectedRank);assertEquals(diag(1,1,0),f.clusterProjector);assertEquals(Integer.valueOf(2),f.clusterRank);assertEquals(Integer.valueOf(1),f.ambiguityDimension);
        assertEquals(diag(1,1,0),flag(diag(1,1,1),diag(1,1,4),2).projector);
        reject(()->f.eigenvalues().add(Rational.ZERO));reject(()->f.eigenspaces().get(0).clear());
    }
    @Test public void lowerClusterAndGrassmannDimensionAreExact(){
        SpectralFlag f=flag(diag(1,1,1,1,1),diag(0,2,2,2,5),2);
        assertEquals(Integer.valueOf(1),f.lowerRank);assertEquals(Integer.valueOf(3),f.clusterRank);assertEquals(Integer.valueOf(2),f.ambiguityDimension);
        assertEquals(diag(1,0,0,0,0),f.lowerProjector);assertEquals(diag(0,1,1,1,0),f.clusterProjector);
    }
    @Test public void metricCovarianceUsesRaisedTensorNotRawCoordinates(){
        RationalMatrix s=mat(new long[][]{{1,1},{0,1}}),g=diag(1,1),u=diag(1,3);
        SpectralFlag a=flag(g,u,1),b=flag(s.transpose().multiply(g).multiply(s),s.transpose().multiply(u).multiply(s),1);
        assertEquals(s.inverse().multiply(a.projector).multiply(s),b.projector);assertEquals(a.eigenvalues(),b.eigenvalues());
        assertNotEquals(b.endomorphism,b.input.tensor);assertEquals(mat(new long[][]{{1,1},{0,0}}),b.projector);
    }
    @Test public void signedAndZeroTraceTensorsAreNotNormalized(){
        SpectralFlag f=flag(diag(1,1),diag(-1,1),1);assertEquals(Rational.of(-1),f.minimumEigenvalue);assertEquals(diag(1,0),f.projector);
        SpectralFlag z=flag(diag(1,1),diag(0,0),1);assertEquals(SpectralFlag.Status.SPECTRAL_FLAG_NOT_CANONICAL,z.status);assertEquals(Integer.valueOf(2),z.qSel);
    }
    @Test public void missingDataAreTypedAndNotFilled(){
        for(int i=0;i<3;i++){
            SpectralFlagRequest r=new SpectralFlagRequest("r",2,i==0?diag(1,1):null,i==1?diag(2,3):null,1);
            SpectralFlag f=run(M.nativeLocalDynamics.spectralInputs(),r,"NativeLocalDynamics.spectral-flag");assertTrue(f.isValid());assertNull(f.projector);assertNull(f.qSel);
            assertEquals(i==0?SpectralFlag.Status.OCCUPANCY_TENSOR_ABSENT:i==1?SpectralFlag.Status.SPATIAL_METRIC_ABSENT:SpectralFlag.Status.METRIC_AND_TENSOR_ABSENT,f.status);
        }
    }
    @Test public void irrationalSpectrumHasAnExactAlgebraicProjector(){
        SpectralFlag f=flag(diag(1,1),mat(new long[][]{{0,1},{1,1}}),1);
        assertEquals(SpectralFlag.Status.CANONICAL_GAP_FLAG,f.status);assertNull(f.projector);assertNull(f.minimumEigenvalue);
        assertEquals(Integer.valueOf(1),f.qSel);assertNotNull(f.algebraicProjector);assertEquals(1,f.algebraicProjector.rank);assertTrue(f.unresolvedReason().isEmpty());
    }
    @Test public void invalidSpatialInputsReject(){
        reject(()->new SpectralFlagRequest("r",diag(1,-1),diag(1,2),1));reject(()->new SpectralFlagRequest("r",diag(1,0),diag(1,2),1));
        reject(()->new SpectralFlagRequest("r",diag(1,1),mat(new long[][]{{1,1},{0,2}}),1));reject(()->new SpectralFlagRequest("r",diag(1,1),diag(1,2),3));
        reject(()->new SpectralFlagRequest("r",33,null,null,1));reject(()->new SpectralRestrictionRequest(new SpectralFlagRequest("r",diag(1,1),diag(1,2),1),new RationalVector(Rational.ZERO,Rational.ZERO),null));
    }
    @Test public void extremeCutsAreWholeOrZeroSubspaces(){
        assertEquals(diag(0,0),flag(diag(1,1),diag(1,2),0).projector);assertEquals(diag(1,1),flag(diag(1,1),diag(1,2),2).projector);
    }
    @Test public void restrictionStaysConditionalAndChecksPostTensor(){
        SpectralFlagRequest x=new SpectralFlagRequest("r",diag(1,1),diag(1,3),1);
        SpectralRestrictionCertificate r=run(M.nativeLocalDynamics.restrictionInputs(),new SpectralRestrictionRequest(x,new RationalVector(Rational.of(2),Rational.ZERO),diag(3)),"NativeLocalDynamics.spectral-restriction");assertFalse(r.certificatePayload().isEmpty());
        assertTrue(r.isValid());assertTrue(r.eigenline);assertTrue(r.invariantComplement);assertEquals(SpectralRestrictionCertificate.Status.CONDITIONAL_ON_AD93,r.status);assertFalse(r.nativeRestriction());assertEquals(DerivationProvenance.CONDITIONAL,r.identity.provenance);
        SpectralRestrictionCertificate changed=run(M.nativeLocalDynamics.restrictionInputs(),new SpectralRestrictionRequest(x,new RationalVector(Rational.ONE,Rational.ZERO),diag(9)),"NativeLocalDynamics.spectral-restriction");assertEquals(SpectralRestrictionCertificate.Status.POST_TENSOR_NOT_RESTRICTION,changed.status);assertEquals(Boolean.FALSE,changed.postMatchesRestriction);
    }
    @Test public void nonEigenlineCompressionDoesNotDeleteAnEigenvalue(){
        SpectralFlagRequest x=new SpectralFlagRequest("r",diag(1,1),diag(1,3),1);
        SpectralRestrictionCertificate r=run(M.nativeLocalDynamics.restrictionInputs(),new SpectralRestrictionRequest(x,new RationalVector(Rational.ONE,Rational.ONE),null),"NativeLocalDynamics.spectral-restriction");
        assertFalse(r.eigenline);assertFalse(r.invariantComplement);assertEquals(SpectralRestrictionCertificate.Status.SELECTED_LINE_NOT_EIGENLINE,r.status);
        assertEquals(diag(2),r.restrictedEndomorphism);assertNull(r.postMatchesRestriction);
    }
    private static Rational[][] array(RationalMatrix m){if(m==null)return null;Rational[][] a=new Rational[m.rows()][m.columns()];for(int i=0;i<m.rows();i++)for(int j=0;j<m.columns();j++)a[i][j]=m.get(i,j);return a;}
    private static TypedJson matrix(TypedJson j,String key,RationalMatrix m){return m==null?j.raw(key,"null"):j.rm(key,array(m));}
    private static TypedJson audit(String kind,String label,DerivationIdentity i,String input,String payload){return new TypedJson().s("kind",kind).s("label",label).s("operation",i.operationId).s("run_id",i.runId).s("region",i.region).s("provenance",i.provenance.name()).s("input_canonical",input).s("payload_canonical",payload).s("input_sha256",i.inputHash).s("output_sha256",i.outputHash);}
    private static String observation(String label,SpectralFlag f){
        TypedJson j=audit("flag",label,f.identity,f.input.canonical(),f.certificatePayload()).i("cut",f.input.cut).i("dimension",f.input.dimension).s("status",f.status.name()).raw("q_sel",String.valueOf(f.qSel)).raw("rank",String.valueOf(f.selectedRank)).raw("cluster_rank",String.valueOf(f.clusterRank)).raw("moduli_dimension",String.valueOf(f.ambiguityDimension));
        matrix(j,"g",f.input.metric);matrix(j,"U",f.input.tensor);matrix(j,"M",f.endomorphism);matrix(j,"P",f.projector);matrix(j,"cluster",f.clusterProjector);matrix(j,"lower",f.lowerProjector);
        List<String> eigen=new ArrayList<>();for(Rational q:f.eigenvalues())eigen.add(q.toString());return j.ss("eigenvalues",eigen).close();
    }
    private static String observation(String label,SpectralRestrictionCertificate r){
        TypedJson j=audit("restriction",label,r.identity,r.input.canonical(),r.certificatePayload()).s("status",r.status.name()).z("eigenline",r.eigenline).z("invariant_complement",r.invariantComplement);
        Rational[] line=new Rational[r.input.line.dimension()];for(int i=0;i<line.length;i++)line[i]=r.input.line.get(i);j.rr("line",line);
        matrix(j,"g",r.input.spatial.metric);matrix(j,"U",r.input.spatial.tensor);matrix(j,"C",r.complementBasis);matrix(j,"g_restricted",r.restrictedMetric);matrix(j,"U_restricted",r.restrictedTensor);matrix(j,"M_restricted",r.restrictedEndomorphism);matrix(j,"proposed_post",r.input.proposedPostTensor);return j.close();
    }
    @Test public void exportActualTypedOperationIdentitiesForIndependentAudit() throws Exception {
        List<String> lines=new ArrayList<>();
        lines.add(observation("gap",flag(diag(1,1,1),diag(1,3,5),2)));
        lines.add(observation("tie",flag(diag(1,1,1),diag(1,1,4),1)));
        RationalMatrix s=mat(new long[][]{{1,1},{0,1}});lines.add(observation("metric_change",flag(s.transpose().multiply(s),s.transpose().multiply(diag(1,3)).multiply(s),1)));
        lines.add(observation("algebraic_gap",flag(diag(1,1),mat(new long[][]{{0,1},{1,1}}),1)));
        for(int n=0;n<3;n++){
            SpectralFlag f=run(M.nativeLocalDynamics.spectralInputs(),new SpectralFlagRequest("r",2,n==0?diag(1,1):null,n==1?diag(1,2):null,1),"NativeLocalDynamics.spectral-flag");lines.add(observation("missing_"+n,f));
        }
        SpectralFlagRequest x=new SpectralFlagRequest("r",diag(1,1),diag(1,3),1);
        for(int n=0;n<3;n++){
            SpectralRestrictionRequest request=new SpectralRestrictionRequest(x,new RationalVector(Rational.ONE,n==1?Rational.ONE:Rational.ZERO),n==2?diag(9):null);
            SpectralRestrictionCertificate r=run(M.nativeLocalDynamics.restrictionInputs(),request,"NativeLocalDynamics.spectral-restriction");lines.add(observation("restriction_"+n,r));
        }
        java.nio.file.Path p=java.nio.file.Paths.get("target/session101-spectral-observations.jsonl");java.nio.file.Files.createDirectories(p.getParent());java.nio.file.Files.write(p,lines,java.nio.charset.StandardCharsets.UTF_8);
        assertEquals(10,lines.size());
    }
}
