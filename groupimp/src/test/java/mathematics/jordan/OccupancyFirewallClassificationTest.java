package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.S100Results.*;
import java.util.*;
import java.io.*;
import java.nio.file.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Actual registered B operations;all supplied matrices are declared/comparator data,not native source fields. */
public class OccupancyFirewallClassificationTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static Rational q(long x){return Rational.of(x);}
    private static RationalVector v(long...x){Rational[] a=new Rational[x.length];for(int i=0;i<x.length;i++)a[i]=q(x[i]);return new RationalVector(a);}
    private static RationalMatrix mat(long[][] x){Rational[][] a=new Rational[x.length][x[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)a[i][j]=q(x[i][j]);return new RationalMatrix(a);}
    private static RationalMatrix diag(long...x){Rational[][] a=new Rational[x.length][x.length];for(int i=0;i<x.length;i++)for(int j=0;j<x.length;j++)a[i][j]=i==j?q(x[i]):Rational.ZERO;return new RationalMatrix(a);}
    private static RationalMatrix rotation(){return new RationalMatrix(new Rational[][]{{Rational.of(3,5),Rational.of(4,5)},{Rational.of(-4,5),Rational.of(3,5)}});}
    @SuppressWarnings("unchecked") private static <I,O> O run(Algebra<I> a,I x,String op){return (O)M.flow(a,Collections.singletonList(x)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static <T>T old(String op,RationalVector x){return DAOModuleFlow.typed100(M,op,x);}
    private static SourceFrameSelectionResult frame(RationalMatrix g,RationalMatrix u,RationalMatrix f){return run(M.nativeLocalDynamics.sourceFrameInputs(),new SourceFrameSelectionRequest("B3-declared",g,u,f,"EXPLICIT_COMPARATOR"),"NativeLocalDynamics.source-frame-selection");}
    private static void rejects(Runnable r){try{r.run();fail("must reject");}catch(RuntimeException expected){}}
    private static S100Results.OccupancyTensorResult occupancy(RationalVector x){return old("fold-occupancy-tensor-v2",x);}
    private static SelectionSubspaceResult selection(RationalVector x){return old("fold-selection-subspace",x);}
    @Test public void registeredGeneralizedFramePathIsDiscoverable(){
        assertTrue(M.nativeLocalDynamics.operations().keySet().containsAll(Arrays.asList("source-frame-selection","spectral-flag","spectral-restriction","update-law-inspect","transition-apply","transition-compose","locality-check","well-posedness-check","constraint-action")));
        assertTrue(M.operations().containsKey("NativeLocalDynamics.source-frame-selection"));
        assertTrue(frame(diag(1,1),diag(1,4),diag(1,1)).valid());
    }
    @Test public void allFourPhysicalObjectTypesAreDistinct(){Set<Class<?>> types=new HashSet<>(Arrays.asList(S100Results.OccupancyTensorResult.class,SpectralFlag.class,EventResults.SaturationResult.class,EventResults.DirectionalSaturationResult.class));assertEquals(4,types.size());}
    @Test public void allFiveClassificationLabelsComeFromActualRegisteredOperations(){
        assertEquals(SelectionClassification.FRAME_DATA_ABSENT,frame(diag(1,1),diag(1,4),null).classification());
        assertEquals(SelectionClassification.UNDERDETERMINED,frame(diag(1,1),null,diag(1,1)).classification());
        assertEquals(SelectionClassification.UNDERDETERMINED,selection(v(2,1,1,2,0)).classification());
        assertEquals(SelectionClassification.CONTINUOUS_SPECTRAL_SELECTION,selection(v(2,0,1,2,0)).classification());
        assertEquals(SelectionClassification.EIGENFRAME_CASE,frame(diag(1,1),diag(1,4),diag(1,1)).classification());
        assertEquals(SelectionClassification.FRAME_AXIS_SELECTION,frame(diag(1,1),diag(1,4),rotation()).classification());
    }
    @Test public void generalizedEigenframeUsesMetricRaisedTensor(){
        RationalMatrix s=mat(new long[][]{{1,1},{0,1}}),g=s.transpose().multiply(s),u=s.transpose().multiply(diag(1,3)).multiply(s),f=s.inverse().transpose();
        SourceFrameSelectionResult r=frame(g,u,f);assertTrue(r.valid());assertEquals(SelectionClassification.EIGENFRAME_CASE,r.classification());assertTrue(r.z("q_frame_identified_with_q_sel"));assertArrayEquals(new Rational[]{q(1),q(3)},r.rats("frame_values"));
        assertTrue(SymmetricTensorSelection.eigenframe((Rational[][])r.certificate().get("U"),(Rational[][])r.certificate().get("frame")));assertNotEquals(Rational.ZERO,((Rational[][])r.certificate().get("U"))[1][0]);
    }
    @Test public void equalCountsDoNotPromoteANonEigenframe(){SourceFrameSelectionResult r=frame(diag(1,1),diag(1,4),rotation());assertEquals(r.i("q_frame"),r.i("q_sel"));assertFalse(r.z("eigenframe"));assertFalse(r.z("q_frame_identified_with_q_sel"));assertFalse(r.z("frame_attains_lambda_min"));}
    @Test public void oneAttainingAxisDoesNotMakeTheWholeFrameAnEigenframe(){
        RationalMatrix f=new RationalMatrix(new Rational[][]{{q(1),q(0),q(0)},{q(0),Rational.of(3,5),Rational.of(4,5)},{q(0),Rational.of(-4,5),Rational.of(3,5)}});SourceFrameSelectionResult r=frame(diag(1,1,1),diag(0,1,2),f);
        assertTrue(r.z("frame_attains_lambda_min"));assertFalse(r.z("eigenframe"));assertFalse(r.z("q_frame_identified_with_q_sel"));assertEquals(SelectionClassification.FRAME_AXIS_SELECTION,r.classification());
    }
    @Test public void tiedMinimumPreservesAllAxesAndNoChosenLine(){SourceFrameSelectionResult r=frame(diag(1,1,1),diag(1,1,4),diag(1,1,1));assertEquals(2,r.i("q_frame"));assertEquals(2,r.i("q_sel"));assertEquals(Arrays.asList(0,1),r.list("argmin_frame_axes"));assertFalse(r.has("q_sat"));}
    @Test public void occupancyAndSelectionRejectSaturationInEveryDataBranch(){
        for(int kernel=0;kernel<=2;kernel++){
            S100Results.OccupancyTensorResult o=occupancy(v(2,kernel,1,2,0));SelectionSubspaceResult s=selection(v(2,kernel,1,2,0));assertTrue(o.valid());assertTrue(s.valid());
            for(String field:Arrays.asList("q_sat","chi_D","chi_a","directional_saturation")){
                Map<String,Object> c=new LinkedHashMap<>(o.certificate());c.put(field,1);assertFalse(new S100Results.OccupancyTensorResult(o.operation(),o.provenance(),o.status(),o.assumptions(),o.sourceQuotes(),c,o.hypotheses()).valid());
                c=new LinkedHashMap<>(s.certificate());c.put(field,1);SelectionSubspaceResult bad=new SelectionSubspaceResult(s.operation(),s.provenance(),s.status(),s.assumptions(),s.sourceQuotes(),c,s.hypotheses());assertFalse(bad.valid());rejects(()->bad.classification());
            }
        }
    }
    @Test public void frameAbsenceAndPresenceBothRejectSaturation(){for(int mode=0;mode<4;mode++){SourceFrameSelectionResult r=frame(diag(1,1),mode<2?diag(1,4):null,mode%2==0?diag(1,1):null);assertTrue(r.valid());Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put("q_sat",1);assertFalse(new SourceFrameSelectionResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());}}
    @Test public void rehashedFlagsCannotReplaceActualFrameMathematics(){
        SourceFrameSelectionResult r=frame(diag(1,1),diag(1,4),rotation());
        for(String field:Arrays.asList("eigenframe","q_frame_identified_with_q_sel","frame_attains_lambda_min","frame_g_orthonormal","rayleigh_bound_holds")){
            Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put(field,!r.z(field));assertFalse(field,new SourceFrameSelectionResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());
        }
        for(String field:Arrays.asList("q_frame","q_sel")){Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put(field,2);assertFalse(new SourceFrameSelectionResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());}
    }
    @Test public void contradictoryMissingDataFlagsAndBogusTensorsReject(){
        SourceFrameSelectionResult r=frame(diag(1,1),diag(1,4),null);Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put("frame_supplied",true);assertFalse(new SourceFrameSelectionResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());
        S100Results.OccupancyTensorResult o=occupancy(v(2,0,1,2,0));c=new LinkedHashMap<>(o.certificate());c.put("U","not a tensor");assertFalse(new S100Results.OccupancyTensorResult(o.operation(),o.provenance(),o.status(),o.assumptions(),o.sourceQuotes(),c,o.hypotheses()).valid());
        o=occupancy(v(2,1,1,2,0));c=new LinkedHashMap<>(o.certificate());c.put("U",new Rational[][]{{q(1)}});assertFalse(new S100Results.OccupancyTensorResult(o.operation(),o.provenance(),o.status(),o.assumptions(),o.sourceQuotes(),c,o.hypotheses()).valid());
    }
    @Test public void malformedFrameRejectsEvenWhenTensorIsAbsent(){rejects(()->frame(diag(1,1),null,diag(2,1)));rejects(()->frame(diag(1,0),diag(1,4),diag(1,1)));rejects(()->frame(diag(1,1),mat(new long[][]{{1,2},{0,1}}),null));}
    @Test public void scalarAndDirectionalSaturationStaySeparateOnActualSystems(){
        ConstrainedEvolutionSystem system=DAOModuleFlow.typed99(M,"fold-event-system",v(2,4,1,2,3,1));
        EventResults.SaturationResult scalar=run(M.constrainedEvolutionEvents.algebra(),system,"saturation");EventResults.DirectionalSaturationResult directional=run(M.constrainedEvolutionEvents.algebra(),system,"directional-saturation");
        assertTrue(scalar.valid());assertTrue(directional.valid());assertFalse(scalar.has("q_sat"));assertFalse(directional.has("q_sat"));
        Map<String,Object> c=new LinkedHashMap<>(scalar.certificate());c.put("q_sat",1);assertFalse(new EventResults.SaturationResult(scalar.operation(),scalar.provenance(),scalar.status(),scalar.assumptions(),scalar.sourceQuotes(),c,scalar.hypotheses()).valid());
        c=new LinkedHashMap<>(directional.certificate());c.put("q_sel",1);assertFalse(new EventResults.DirectionalSaturationResult(directional.operation(),directional.provenance(),directional.status(),directional.assumptions(),directional.sourceQuotes(),c,directional.hypotheses()).valid());
    }
    private static RationalVector nonuniform(){return new RationalVector(q(3),q(0),q(1),q(2),q(3),q(1),q(10),q(0),q(0),q(0),q(1),Rational.of(1,10),q(3));}
    @Test public void exactNonuniformWitnessAndCapacityMismatchRemainInProduction(){S100Results.OccupancyTensorResult o=occupancy(nonuniform());Rational[][] u=(Rational[][])o.certificate().get("U");assertEquals(Rational.of(300,1001),u[0][0]);assertEquals(Rational.of(3,1001),u[1][1]);assertEquals(Rational.of(2700,1001),u[2][2]);assertEquals(q(3),o.q("trace"));ProductRegionResult a=old("fold-product-region",v(3,1,2,3,0)),b=old("fold-product-region",v(3,1,2,3,1));assertEquals(Rational.of(6,11),a.q("phi"));assertEquals(Rational.of(3,11),b.q("phi"));}
    @Test public void sameCentreAndVolumeDoNotSelectAWindowOrAnAxis(){
        // Equal-volume centrally symmetric windows inside the same declared cube.
        RationalVector a=v(3,0,8,8,8,1,1,3,2,1,5,6,7);
        RationalVector b=v(3,0,8,8,8,1,1,2,3,1,6,5,7);
        S100Results.OccupancyTensorResult ua=occupancy(a),ub=occupancy(b);
        assertTrue(ua.valid());assertTrue(ub.valid());
        assertEquals(q(48),ua.q("trace"));assertEquals(ua.q("trace"),ub.q("trace"));
        RationalMatrix ma=new RationalMatrix((Rational[][])ua.certificate().get("U"));
        RationalMatrix mb=new RationalMatrix((Rational[][])ub.certificate().get("U"));
        assertArrayEquals(new Rational[]{Rational.of(24,7),Rational.of(96,7),Rational.of(216,7)},frame(diag(1,1,1),ma,diag(1,1,1)).rats("frame_values"));
        assertEquals(Collections.singletonList(0),frame(diag(1,1,1),ma,diag(1,1,1)).list("argmin_frame_axes"));
        assertEquals(Collections.singletonList(1),frame(diag(1,1,1),mb,diag(1,1,1)).list("argmin_frame_axes"));
        for(RationalVector input:Arrays.asList(v(3,1,8,8,8,1,1,3,2,1,5,6,7),v(3,1,8,8,8,1,1,2,3,1,6,5,7))){
            S100Results.OccupancyTensorResult unresolved=occupancy(input);
            assertTrue(unresolved.valid());assertFalse(unresolved.has("U"));
            assertEquals(SelectionClassification.UNDERDETERMINED,selection(input).classification());
        }
        S100Results.OccupancyTensorResult isotropic=occupancy(v(3,2,8,8,8,1,1,3,2,1,5,6,7));
        assertEquals(Arrays.asList(0,1,2),frame(diag(1,1,1),new RationalMatrix((Rational[][])isotropic.certificate().get("U")),diag(1,1,1)).list("argmin_frame_axes"));
    }
    @Test public void signedAndZeroTraceAreNotRenormalized(){for(int kernel=0;kernel<3;kernel++)for(int rho:new int[]{-1,0}){S100Results.OccupancyTensorResult o=occupancy(v(2,kernel,1,2,1,rho,0,0,1,2));assertTrue(o.valid());assertEquals(q(2*rho),o.q("S_total"));if(kernel!=1)assertEquals(q(2*rho),o.q("trace"));else assertFalse(o.has("U"));}S100Results.OccupancyTensorResult zero=occupancy(v(2,0,1,2,1,1,0,0,0,2));assertTrue(zero.valid());assertEquals(Arrays.asList(0),zero.list("excluded_zero_measure_pieces"));assertEquals(Rational.ZERO,zero.q("trace"));SourceFrameSelectionResult r=frame(diag(1,1),diag(-1,1),diag(1,1));assertEquals(q(-1),r.q("frame_min"));assertTrue(r.valid());}
    @SuppressWarnings("unchecked") private static <T>T copy(T x)throws Exception{ByteArrayOutputStream b=new ByteArrayOutputStream();try(ObjectOutputStream out=new ObjectOutputStream(b)){out.writeObject(x);}try(ObjectInputStream in=new ObjectInputStream(new ByteArrayInputStream(b.toByteArray()))){return (T)in.readObject();}}
    @Test public void serializableRequestAndMathToolKeepNewOperationUsable()throws Exception{SourceFrameSelectionRequest r=copy(new SourceFrameSelectionRequest("r",diag(1,1),diag(1,4),diag(1,1),"DECLARED"));assertTrue(r.isValid());ConcreteMathematics other=copy(M);SourceFrameSelectionResult f=(SourceFrameSelectionResult)other.flow(other.nativeLocalDynamics.sourceFrameInputs(),Collections.singletonList(r)).performAlgebraTransfer("NativeLocalDynamics.source-frame-selection").collectAlgebraItems().get(0).getResult();assertTrue(f.valid());assertEquals(SelectionClassification.EIGENFRAME_CASE,f.classification());}
    private static Rational[] vector(RationalVector v){Rational[] a=new Rational[v.dimension()];for(int i=0;i<a.length;i++)a[i]=v.get(i);return a;}
    private static Rational[][] array(RationalMatrix m){if(m==null)return null;Rational[][] a=new Rational[m.rows()][m.columns()];for(int i=0;i<m.rows();i++)for(int j=0;j<m.columns();j++)a[i][j]=m.get(i,j);return a;}
    @Test public void exportActualFrameAndOccupancyInputsForIndependentCheck()throws Exception{
        List<String> rows=new ArrayList<>();RationalMatrix s=mat(new long[][]{{1,1},{0,1}});List<SourceFrameSelectionRequest> inputs=Arrays.asList(new SourceFrameSelectionRequest("eigen",diag(1,1),diag(1,4),diag(1,1),"DECLARED"),new SourceFrameSelectionRequest("rotated",diag(1,1),diag(1,4),rotation(),"DECLARED"),new SourceFrameSelectionRequest("metric",s.transpose().multiply(s),s.transpose().multiply(diag(1,3)).multiply(s),s.inverse().transpose(),"DECLARED"),new SourceFrameSelectionRequest("signed",diag(1,1),diag(-1,1),diag(1,1),"DECLARED"),new SourceFrameSelectionRequest("tie",diag(1,1,1),diag(1,1,4),diag(1,1,1),"DECLARED"),new SourceFrameSelectionRequest("no_frame",diag(1,1),diag(1,4),null,"ABSENT"),new SourceFrameSelectionRequest("no_tensor",diag(1,1),null,diag(1,1),"DECLARED"),new SourceFrameSelectionRequest("both_absent",diag(1,1),null,null,"ABSENT"));
        for(SourceFrameSelectionRequest input:inputs){SourceFrameSelectionResult f=run(M.nativeLocalDynamics.sourceFrameInputs(),input,"NativeLocalDynamics.source-frame-selection");assertTrue(f.valid());TypedJson j=new TypedJson().s("kind","frame").s("case",input.region).s("input_canonical",input.canonical()).rm("g",array(input.metric));if(input.tensor==null)j.raw("U","null");else j.rm("U",array(input.tensor));if(input.frame==null)j.raw("frame","null");else j.rm("frame",array(input.frame));rows.add(j.s("classification",f.classification().name()).raw("result",f.json()).close());}
        for(int kernel=0;kernel<3;kernel++)for(int rho:new int[]{-1,0,1}){RationalVector input=v(2,kernel,1,2,1,rho,0,0,1,2);S100Results.OccupancyTensorResult o=occupancy(input);SelectionSubspaceResult f=selection(input);rows.add(new TypedJson().s("kind","kernel").rr("input_vector",vector(input)).i("kernel",kernel).s("classification",f.classification().name()).raw("occupancy",o.json()).raw("selection",f.json()).close());}
        RationalVector zero=v(2,0,1,2,1,1,0,0,0,2);rows.add(new TypedJson().s("kind","kernel").rr("input_vector",vector(zero)).i("kernel",0).s("classification",selection(zero).classification().name()).raw("occupancy",occupancy(zero).json()).raw("selection",selection(zero).json()).close());
        rows.add(new TypedJson().s("kind","nonuniform").rr("input_vector",vector(nonuniform())).raw("occupancy",occupancy(nonuniform()).json()).close());String output=System.getProperty("s101.b3.observations","target/session101-b3-observations.json");Files.write(Paths.get(output),new TypedJson().s("scope","ACTUAL_REGISTERED_B3_DECLARED_CASES_NOT_NATIVE_PHYSICS").raw("rows","["+String.join(",",rows)+"]").close().getBytes(java.nio.charset.StandardCharsets.UTF_8));assertEquals(19,rows.size());
    }
}
