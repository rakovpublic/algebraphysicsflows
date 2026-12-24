package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.*;
import mathematics.calculus.Polynomial;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class AlgebraicSpectralFlagTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static RationalMatrix matrix(long[][] a){Rational[][] r=new Rational[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)r[i][j]=Rational.of(a[i][j]);return new RationalMatrix(r);}
    private static RationalMatrix b(){return matrix(new long[][]{{0,1},{1,1}});}
    private static RationalMatrix repeated(){return matrix(new long[][]{{0,1,0,0},{1,1,0,0},{0,0,0,1},{0,0,1,1}});}
    private static RationalMatrix mixed(){return matrix(new long[][]{{0,1,0,0},{1,1,0,0},{0,0,0,0},{0,0,0,0}});}
    private static RationalMatrix cubic(){return matrix(new long[][]{{0,1,0},{1,1,1},{0,1,3}});}
    private static RationalMatrix signed(){return matrix(new long[][]{{1,1},{1,-1}});}
    private static RationalMatrix shear(){return matrix(new long[][]{{1,1},{0,1}});}
    private static SpectralFlag flag(RationalMatrix g,RationalMatrix u,int cut){return (SpectralFlag)M.flow(M.nativeLocalDynamics.spectralInputs(),Collections.singletonList(new SpectralFlagRequest("algebraic-region",g,u,cut))).performAlgebraTransfer("NativeLocalDynamics.spectral-flag").collectAlgebraItems().get(0).getResult();}
    private static SpectralFlag flag(RationalMatrix u,int cut){return flag(RationalMatrix.identity(u.rows()),u,cut);}
    @Test public void tripleIrrationalTieHasNontrivialGrassmannModuli(){
        Rational[][] u=new Rational[6][6];for(Rational[] row:u)Arrays.fill(row,Rational.ZERO);for(int i=0;i<6;i+=2){u[i][i+1]=u[i+1][i]=Rational.ONE;u[i+1][i+1]=Rational.ONE;}SpectralFlag f=flag(new RationalMatrix(u),1);assertEquals(SpectralFlag.Status.SPECTRAL_FLAG_NOT_CANONICAL,f.status);assertEquals(Integer.valueOf(3),f.clusterRank);assertEquals(Integer.valueOf(2),f.ambiguityDimension);assertEquals("",f.unresolvedReason());
    }
    @Test public void coefficientBudgetReportsAnActualResourceReason(){
        Rational huge=Rational.of(java.math.BigInteger.ONE.shiftLeft(5000));SpectralFlag f=flag(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE},{Rational.ONE,huge}}),1);assertEquals(SpectralFlag.Status.RESOURCE_LIMIT,f.status);assertFalse(f.unresolvedReason().isEmpty());assertFalse(f.nativeSelection());
    }
    @Test public void quadraticUsesExplicitPolynomialProjectorNotADecimal(){
        SpectralFlag f=flag(b(),1);assertTrue(f.isValid());assertEquals(SpectralFlag.Status.CANONICAL_GAP_FLAG,f.status);assertEquals(Integer.valueOf(1),f.qSel);
        assertEquals(new Polynomial(Rational.of(-1),Rational.of(-1),Rational.ONE),f.algebraicResolution.squareFree);
        assertEquals(matrix(new long[][]{{3,-1},{-1,2}}).scale(Rational.of(1,5)),f.algebraicResolution.projectorCoefficients().get(0));
        assertEquals(matrix(new long[][]{{-1,2},{2,1}}).scale(Rational.of(1,5)),f.algebraicResolution.projectorCoefficients().get(1));
        assertEquals(Collections.singletonList(0),f.algebraicProjector.rootIndices());assertNull(f.minimumEigenvalue);assertFalse(f.nativeSelection());
    }
    @Test public void irreducibleCubicHasEveryOrderedEigenspace(){
        SpectralFlag f=flag(cubic(),2);assertTrue(f.isValid());assertEquals(3,f.algebraicResolution.roots().size());assertEquals(Arrays.asList(0,1),f.algebraicProjector.rootIndices());assertEquals(2,f.algebraicProjector.rank);
        for(int i=1;i<3;i++)assertTrue(f.algebraicResolution.roots().get(i-1).upper.compareTo(f.algebraicResolution.roots().get(i).lower)<=0);
    }
    @Test public void irrationalMultiplicityReturnsClusterAndModuli(){
        SpectralFlag f=flag(repeated(),1);assertEquals(SpectralFlag.Status.SPECTRAL_FLAG_NOT_CANONICAL,f.status);assertNull(f.algebraicProjector);assertNull(f.selectedRank);
        assertEquals(Integer.valueOf(2),f.qSel);assertEquals(Integer.valueOf(2),f.clusterRank);assertEquals(Integer.valueOf(1),f.ambiguityDimension);assertEquals(2,f.algebraicCluster.rank);
        assertEquals(Integer.valueOf(2),flag(repeated(),2).selectedRank);
        SpectralFlag upper=flag(repeated(),3);assertEquals(Integer.valueOf(2),upper.lowerRank);assertEquals(Collections.singletonList(1),upper.algebraicCluster.rootIndices());
    }
    @Test public void repeatedRationalEndpointInAMixedSpectrumCountsCorrectly(){
        SpectralFlag f=flag(mixed(),2);assertEquals(SpectralFlag.Status.SPECTRAL_FLAG_NOT_CANONICAL,f.status);
        assertEquals(3,f.algebraicResolution.roots().size());assertEquals(2,f.algebraicResolution.roots().get(1).multiplicity);assertEquals(Integer.valueOf(1),f.lowerRank);assertEquals(Integer.valueOf(2),f.clusterRank);
    }
    @Test public void everyAlgebraicCoefficientIsMetricCovariant(){
        RationalMatrix s=shear();SpectralFlag a=flag(b(),1),c=flag(s.transpose().multiply(s),s.transpose().multiply(b()).multiply(s),1);
        assertEquals(a.algebraicResolution.squareFree,c.algebraicResolution.squareFree);
        for(int k=0;k<a.algebraicResolution.projectorCoefficients().size();k++)assertEquals(s.inverse().multiply(a.algebraicResolution.projectorCoefficients().get(k)).multiply(s),c.algebraicResolution.projectorCoefficients().get(k));
    }
    @Test public void signedZeroTraceDoesNotGetNormalized(){
        SpectralFlag f=flag(signed(),1);assertEquals(Rational.ZERO,f.endomorphism.trace());assertEquals(RationalMatrix.identity(2).scale(Rational.of(1,2)),f.algebraicResolution.projectorCoefficients().get(0));assertEquals(signed().scale(Rational.of(1,4)),f.algebraicResolution.projectorCoefficients().get(1));
    }
    @Test public void algebraicExtremeCutsAreZeroAndIdentity(){
        SpectralFlag z=flag(b(),0),i=flag(b(),2);assertEquals(RationalMatrix.identity(2).scale(Rational.ZERO),z.projector);assertTrue(z.algebraicProjector.rootIndices().isEmpty());assertEquals(RationalMatrix.identity(2),i.projector);assertEquals(Arrays.asList(0,1),i.algebraicProjector.rootIndices());
    }
    @Test public void immutableCertificateAndAnActuallyExhaustedBudget(){
        SpectralFlag f=flag(b(),1);
        try{f.algebraicResolution.roots().clear();fail("mutable roots");}catch(UnsupportedOperationException expected){}
        try{f.algebraicProjector.rootIndices().add(1);fail("mutable root selection");}catch(UnsupportedOperationException expected){}
        Rational[][] g={{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.ONE}},u={{Rational.ZERO,Rational.ONE},{Rational.ONE,Rational.ONE}};
        try{SymmetricTensorSelection.algebraicResolution(g,u,1);fail("must exhaust interval budget1");}catch(SymmetricTensorSelection.SpectralLimit limit){assertTrue(limit.getMessage().contains("after 1 processed"));}
    }
    @Test public void scalarPrimitiveAndInvalidMetricBoundary(){
        Rational[][] one={{Rational.ONE}},seven={{Rational.of(7)}};
        SymmetricTensorSelection.AlgebraicResolution r=SymmetricTensorSelection.algebraicResolution(one,seven,1);
        assertEquals(1,r.roots().size());assertEquals(1,r.roots().get(0).multiplicity);assertEquals(RationalMatrix.identity(1),r.projectorCoefficients().get(0));
        assertEquals(0,r.sum(Collections.emptyList()).rank);assertEquals(1,r.sum(Collections.singletonList(0)).rank);
        try{SymmetricTensorSelection.algebraicResolution(new Rational[][]{{Rational.of(-1)}},seven);fail("negative metric");}catch(IllegalArgumentException expected){}
    }
    @Test public void exactCertificateSurvivesSerialization() throws Exception {
        SpectralFlag f=flag(repeated(),1);java.io.ByteArrayOutputStream bytes=new java.io.ByteArrayOutputStream();
        try(java.io.ObjectOutputStream out=new java.io.ObjectOutputStream(bytes)){out.writeObject(f);}
        SpectralFlag copy;try(java.io.ObjectInputStream in=new java.io.ObjectInputStream(new java.io.ByteArrayInputStream(bytes.toByteArray()))){copy=(SpectralFlag)in.readObject();}
        assertTrue(copy.isValid());assertEquals(f.certificatePayload(),copy.certificatePayload());assertEquals(f.identity.outputHash,copy.identity.outputHash);assertEquals(2,copy.algebraicCluster.rank);
    }
    private static Rational[][] array(RationalMatrix m){Rational[][] a=new Rational[m.rows()][m.columns()];for(int i=0;i<m.rows();i++)for(int j=0;j<m.columns();j++)a[i][j]=m.get(i,j);return a;}
    private static Rational[] coefficients(Polynomial p){Rational[] a=new Rational[p.degree()+1];for(int i=0;i<a.length;i++)a[i]=p.coefficient(i);return a;}
    private static String observation(String name,SpectralFlag f){
        SymmetricTensorSelection.AlgebraicResolution a=f.algebraicResolution;
        TypedJson j=new TypedJson().s("label",name).s("operation",f.identity.operationId).s("run_id",f.identity.runId).s("region",f.identity.region).s("provenance",f.identity.provenance.name()).s("input_canonical",f.input.canonical()).s("payload_canonical",f.certificatePayload()).s("input_sha256",f.identity.inputHash).s("output_sha256",f.identity.outputHash).s("status",f.status.name()).i("cut",f.input.cut).raw("selected_rank",String.valueOf(f.selectedRank)).raw("q_sel",String.valueOf(f.qSel)).raw("lower_rank",String.valueOf(f.lowerRank)).raw("cluster_rank",String.valueOf(f.clusterRank)).raw("moduli_dimension",String.valueOf(f.ambiguityDimension)).rm("g",array(f.input.metric)).rm("U",array(f.input.tensor)).rm("M",array(f.endomorphism)).rr("characteristic",coefficients(a.characteristic)).rr("square_free",coefficients(a.squareFree));
        List<String> roots=new ArrayList<>();for(SymmetricTensorSelection.RootInterval r:a.roots())roots.add(new TypedJson().s("lower",r.lower.toString()).s("upper",r.upper.toString()).i("multiplicity",r.multiplicity).close());
        List<String> matrices=new ArrayList<>();for(RationalMatrix c:a.projectorCoefficients())matrices.add(new TypedJson().rm("c",array(c)).close());
        return j.raw("roots","["+String.join(",",roots)+"]").raw("coefficients","["+String.join(",",matrices)+"]").raw("selected",f.algebraicProjector==null?"null":f.algebraicProjector.rootIndices().toString()).raw("cluster",f.algebraicCluster.rootIndices().toString()).raw("lower",f.algebraicLower.rootIndices().toString()).i("isolation_intervals",a.isolationIntervals).close();
    }
    @Test public void exportActualAlgebraicOperationRecords() throws Exception {
        List<String> lines=new ArrayList<>();lines.add(observation("quadratic",flag(b(),1)));lines.add(observation("cubic",flag(cubic(),2)));
        for(int k=1;k<4;k++)lines.add(observation("repeated_"+k,flag(repeated(),k)));
        lines.add(observation("mixed_zero",flag(mixed(),2)));RationalMatrix s=shear();lines.add(observation("metric_change",flag(s.transpose().multiply(s),s.transpose().multiply(b()).multiply(s),1)));
        lines.add(observation("signed_zero_trace",flag(signed(),1)));lines.add(observation("zero_cut",flag(b(),0)));lines.add(observation("full_cut",flag(b(),2)));
        java.nio.file.Path p=java.nio.file.Paths.get("target/session101-algebraic-observations.jsonl");java.nio.file.Files.createDirectories(p.getParent());java.nio.file.Files.write(p,lines,java.nio.charset.StandardCharsets.UTF_8);assertEquals(10,lines.size());
    }
}
