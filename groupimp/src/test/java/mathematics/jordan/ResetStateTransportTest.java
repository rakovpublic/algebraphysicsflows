package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

public class ResetStateTransportTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static RationalVector v(long... x){Rational[] r=new Rational[x.length];for(int i=0;i<x.length;i++)r[i]=Rational.of(x[i]);return new RationalVector(r);}
    private static RationalMatrix m(long[][] a){Rational[][] r=new Rational[a.length][a[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)r[i][j]=Rational.of(a[i][j]);return new RationalMatrix(r);}
    private static Rational[][] array(RationalMatrix x){if(x==null)return null;Rational[][] a=new Rational[x.rows()][x.columns()];for(int i=0;i<x.rows();i++)for(int j=0;j<x.columns();j++)a[i][j]=x.get(i,j);return a;}
    private static ResetDifferentialCertificate differential(ResetDifferentialInput in){return (ResetDifferentialCertificate)M.flow(M.nativeResetDifferentials.inputs(),Collections.singletonList(in)).performAlgebraTransfer("NativeResetDifferential.differentiate").collectAlgebraItems().get(0).getResult();}
    private static ResetDifferentialCertificate linear(RationalMatrix j){return differential(ResetDifferentialInput.linear("reset-region",array(j),array(RationalMatrix.identity(j.columns()))));}
    private static ResetStateRequest.ConstraintModule module(long[][] a,long[] b,long[][] c,long[] d,long[][] t){return new ResetStateRequest.ConstraintModule(m(a),v(b),m(c),v(d),m(t));}
    private static ResetStateRequest.ConstraintModule good(){return module(new long[][]{{1,0}},new long[]{1},new long[][]{{1,0}},new long[]{2},new long[][]{{2}});}
    private static RationalMatrix j(){return m(new long[][]{{2,0},{0,3}});}
    private static ResetStateCertificate run(ResetStateRequest in,String op){return (ResetStateCertificate)M.flow(M.nativeResetDifferentials.stateInputs(),Collections.singletonList(in)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static ResetStateCertificate apply(ResetDifferentialCertificate d,RationalVector x,ResetStateRequest.ConstraintModule c){return run(new ResetStateRequest(d,x,c),"NativeResetDifferential.apply-reset");}
    private static ResetStateCertificate transport(ResetDifferentialCertificate d,RationalVector x,ResetStateRequest.ConstraintModule c){return run(new ResetStateRequest(d,x,c),"NativeResetDifferential.constraint-transport");}
    private static void reject(Runnable r){try{r.run();fail("must reject");}catch(RuntimeException expected){}}
    @Test public void actualPostStateAndProducerAreRetained(){
        ResetDifferentialCertificate d=linear(j());ResetStateCertificate r=apply(d,v(1,7),null);assertTrue(r.isValid());assertEquals(v(2,21),r.postState);assertEquals(d.identity.runId,r.resetProducer.runId);assertEquals(d.identity.outputHash,r.resetProducer.outputHash);assertFalse(r.nativeReset());assertEquals(ResetStateCertificate.Status.CONSTRAINT_MAP_ABSENT,r.status);assertFalse(r.moduleMapVerified);
    }
    @Test public void witnessedModuleIdentityHoldsBeyondOnePoint(){
        for(int k=-3;k<=3;k++){ResetStateCertificate r=transport(linear(j()),v(1,k),good());assertTrue(r.isValid());assertTrue(r.moduleMapVerified);assertTrue(r.preSatisfiesConstraints());assertTrue(r.postSatisfiesConstraints());assertTrue(r.generatorCommutationResidual.isZero());assertEquals(v(0),r.constantTransportResidual);}
    }
    @Test public void offConstraintPointDoesNotInvalidateTheModuleIdentity(){
        ResetStateCertificate r=transport(linear(j()),v(0,7),good());assertTrue(r.moduleMapVerified);assertFalse(r.preSatisfiesConstraints());assertFalse(r.postSatisfiesConstraints());assertEquals(v(-1),r.preResidual);assertEquals(v(-2),r.postResidual);
    }
    @Test public void agreeingFixtureDoesNotProveTransport(){
        ResetStateRequest.ConstraintModule c=module(new long[][]{{1,0}},new long[]{0},new long[][]{{0,1}},new long[]{0},new long[][]{{0}});
        ResetStateCertificate r=transport(linear(RationalMatrix.identity(2)),v(0,0),c);assertTrue(r.preSatisfiesConstraints());assertTrue(r.postSatisfiesConstraints());assertFalse(r.moduleMapVerified);assertEquals(ResetStateCertificate.Status.CONSTRAINT_TRANSPORT_FAILED,r.status);
    }
    @Test public void constantResidualIsIndependentOfGeneratorCommutation(){
        ResetStateRequest.ConstraintModule c=module(new long[][]{{1,0}},new long[]{1},new long[][]{{1,0}},new long[]{3},new long[][]{{2}});
        ResetStateCertificate r=transport(linear(j()),v(1,7),c);assertTrue(r.generatorCommutationResidual.isZero());assertEquals(v(-1),r.constantTransportResidual);assertFalse(r.moduleMapVerified);assertFalse(r.postSatisfiesConstraints());
    }
    @Test public void prefoldSatisfactionCannotReplacePostfoldSatisfaction(){
        ResetStateRequest.ConstraintModule c=module(new long[][]{{1,0}},new long[]{1},new long[][]{{1,0}},new long[]{1},new long[][]{{1}});
        ResetStateCertificate r=transport(linear(m(new long[][]{{0,0},{0,1}})),v(1,7),c);assertTrue(r.preSatisfiesConstraints());assertFalse(r.postSatisfiesConstraints());assertEquals(v(0,7),r.postState);assertFalse(r.moduleMapVerified);
    }
    @Test public void absentMapOrPointNeverUsesThePreStateAsPostState(){
        ResetStateCertificate a=apply(differential(ResetDifferentialInput.absent("reset-region")),v(1),null),b=apply(linear(j()),null,null);
        for(ResetStateCertificate r:Arrays.asList(a,b)){assertTrue(r.isValid());assertNull(r.postState);assertFalse(r.moduleMapVerified);assertEquals(ResetStateCertificate.Status.RESET_TRANSPORT_NOT_DERIVED,r.status);}
        assertNull(a.input.reset.fullNullity);assertNull(a.input.reset.spatialNullity);
    }
    @Test public void nonlinearMapValueIsNotDerivativeTimesState(){
        ResetStateCertificate square=apply(differential(ResetDifferentialInput.square("reset-region",Rational.of(2))),v(2),null);assertEquals(v(4),square.postState);assertNotEquals(v(8),square.postState);
        ResetStateCertificate abs=apply(differential(ResetDifferentialInput.absoluteValue("reset-region",Rational.of(-2))),v(-2),null);assertEquals(v(2),abs.postState);
        ResetStateCertificate zero=apply(differential(ResetDifferentialInput.absoluteValue("reset-region",Rational.ZERO)),v(0),null);assertEquals(v(0),zero.postState);assertFalse(zero.input.reset.differentialDefined);assertNull(zero.input.reset.fullNullity);
    }
    @Test public void nonlinearPointAgreementDoesNotProveAnUnimplementedModuleMap(){
        ResetStateRequest.ConstraintModule c=module(new long[][]{{1}},new long[]{2},new long[][]{{1}},new long[]{4},new long[][]{{1}});
        ResetStateCertificate r=transport(differential(ResetDifferentialInput.square("reset-region",Rational.of(2))),v(2),c);assertTrue(r.preSatisfiesConstraints());assertTrue(r.postSatisfiesConstraints());assertFalse(r.moduleMapVerified);assertEquals(ResetStateCertificate.Status.NONLINEAR_CONSTRAINT_TRANSPORT_NOT_DERIVED,r.status);
    }
    @Test public void dimensionsAreValidatedEvenWhenPointIsAbsent(){
        ResetStateRequest.ConstraintModule c=module(new long[][]{{1,0,0}},new long[]{0},new long[][]{{1,0}},new long[]{0},new long[][]{{1}});
        reject(()->new ResetStateRequest(linear(j()),null,c));reject(()->new ResetStateRequest(differential(ResetDifferentialInput.square("reset-region",Rational.of(2))),v(3),null));
        ConcreteMathematics other=new ConcreteMathematics();reject(()->M.flow(other.nativeResetDifferentials.stateInputs(),Collections.singletonList(new ResetStateRequest(linear(j()),v(1,7),null))));
    }
    @Test public void certificatesSurviveSerialization() throws Exception {
        ResetStateCertificate r=transport(linear(j()),v(1,7),good());java.io.ByteArrayOutputStream bytes=new java.io.ByteArrayOutputStream();try(java.io.ObjectOutputStream out=new java.io.ObjectOutputStream(bytes)){out.writeObject(r);}
        ResetStateCertificate copy;try(java.io.ObjectInputStream in=new java.io.ObjectInputStream(new java.io.ByteArrayInputStream(bytes.toByteArray()))){copy=(ResetStateCertificate)in.readObject();}assertTrue(copy.isValid());assertEquals(r.identity.outputHash,copy.identity.outputHash);assertTrue(copy.moduleMapVerified);
    }
    private static TypedJson matrix(TypedJson j,String key,RationalMatrix m){return m==null?j.raw(key,"null"):j.rm(key,array(m));}
    private static TypedJson vector(TypedJson j,String key,RationalVector v){if(v==null)return j.raw(key,"null");Rational[] a=new Rational[v.dimension()];for(int i=0;i<a.length;i++)a[i]=v.get(i);return j.rr(key,a);}
    private static String observation(String label,ResetStateCertificate r){
        ResetDifferentialCertificate d=r.input.reset;DerivationIdentity a=r.identity,p=d.identity;
        TypedJson o=new TypedJson().s("label",label).s("operation",a.operationId).s("run_id",a.runId).s("region",a.region).s("provenance",a.provenance.name()).s("input_canonical",r.input.canonical()).s("payload_canonical",r.certificatePayload()).s("input_sha256",a.inputHash).s("output_sha256",a.outputHash).s("parent_operation",p.operationId).s("parent_run_id",p.runId).s("parent_region",p.region).s("parent_provenance",p.provenance.name()).s("parent_input_canonical",d.input.canonical()).s("parent_payload_canonical",d.certificatePayload()).s("parent_input_sha256",p.inputHash).s("parent_output_sha256",p.outputHash).s("kind",d.input.kind.name()).s("status",r.status.name()).z("module_verified",r.moduleMapVerified).z("native_reset",r.nativeReset()).z("differential_defined",d.differentialDefined).raw("full_nullity",String.valueOf(d.fullNullity)).raw("spatial_nullity",String.valueOf(d.spatialNullity));
        if(d.input.point==null)o.raw("point","null");else o.s("point",d.input.point.toString());
        matrix(o,"J",d.input.jacobian()==null?null:new RationalMatrix(d.input.jacobian()));matrix(o,"inclusion",d.input.spatialInclusion()==null?null:new RationalMatrix(d.input.spatialInclusion()));vector(o,"pre",r.input.preState);vector(o,"post",r.postState);
        ResetStateRequest.ConstraintModule c=r.input.constraints;matrix(o,"A",c==null?null:c.preGenerators);vector(o,"b",c==null?null:c.preConstants);matrix(o,"C",c==null?null:c.postGenerators);vector(o,"d",c==null?null:c.postConstants);matrix(o,"T",c==null?null:c.coefficients);matrix(o,"generator_residual",r.generatorCommutationResidual);vector(o,"constant_residual",r.constantTransportResidual);vector(o,"pre_residual",r.preResidual);vector(o,"post_residual",r.postResidual);return o.close();
    }
    @Test public void exportActualResetAndConstraintOperations() throws Exception {
        List<String> l=new ArrayList<>();l.add(observation("linear_map",apply(linear(j()),v(1,7),null)));l.add(observation("module_verified",transport(linear(j()),v(1,7),good())));l.add(observation("outside_constraints",transport(linear(j()),v(0,7),good())));
        l.add(observation("deceptive_point",transport(linear(RationalMatrix.identity(2)),v(0,0),module(new long[][]{{1,0}},new long[]{0},new long[][]{{0,1}},new long[]{0},new long[][]{{0}}))));
        l.add(observation("constant_failure",transport(linear(j()),v(1,7),module(new long[][]{{1,0}},new long[]{1},new long[][]{{1,0}},new long[]{3},new long[][]{{2}}))));
        l.add(observation("prefold_not_postfold",transport(linear(m(new long[][]{{0,0},{0,1}})),v(1,7),module(new long[][]{{1,0}},new long[]{1},new long[][]{{1,0}},new long[]{1},new long[][]{{1}}))));
        l.add(observation("absent_map",apply(differential(ResetDifferentialInput.absent("reset-region")),v(1),null)));l.add(observation("absent_state",apply(linear(j()),null,null)));
        l.add(observation("square_actual",apply(differential(ResetDifferentialInput.square("reset-region",Rational.of(2))),v(2),null)));l.add(observation("absolute_zero",apply(differential(ResetDifferentialInput.absoluteValue("reset-region",Rational.ZERO)),v(0),null)));l.add(observation("absolute_negative",apply(differential(ResetDifferentialInput.absoluteValue("reset-region",Rational.of(-2))),v(-2),null)));
        l.add(observation("nonlinear_module",transport(differential(ResetDifferentialInput.square("reset-region",Rational.of(2))),v(2),module(new long[][]{{1}},new long[]{2},new long[][]{{1}},new long[]{4},new long[][]{{1}}))));
        java.nio.file.Path p=java.nio.file.Paths.get("target/session101-reset-state-observations.jsonl");java.nio.file.Files.createDirectories(p.getParent());java.nio.file.Files.write(p,l,java.nio.charset.StandardCharsets.UTF_8);assertEquals(12,l.size());
    }
}
