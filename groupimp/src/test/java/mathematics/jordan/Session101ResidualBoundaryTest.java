package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.S100Results.*;
import mathematics.topology.S100Results.OccupancyTensorResult;
import java.lang.reflect.Field;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Functional residual controls. Supplied data and malformed carriers never certify native physics. */
public class Session101ResidualBoundaryTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static final List<String> EMPTY=Collections.emptyList();
    private static RationalVector v(long...x){Rational[] a=new Rational[x.length];for(int i=0;i<x.length;i++)a[i]=Rational.of(x[i]);return new RationalVector(a);}
    private static RationalMatrix mat(long[][] x){Rational[][] a=new Rational[x.length][x[0].length];for(int i=0;i<a.length;i++)for(int j=0;j<a[i].length;j++)a[i][j]=Rational.of(x[i][j]);return new RationalMatrix(a);}
    private static RationalMatrix id(){return mat(new long[][]{{1,0},{0,1}});}
    private static Map<String,Object> map(Object...kv){Map<String,Object> m=new LinkedHashMap<>();for(int i=0;i<kv.length;i+=2)m.put((String)kv[i],kv[i+1]);return m;}
    private static void rejects(Runnable body){try{body.run();fail("invalid input accepted");}catch(RuntimeException expected){assertNotNull(expected);}}
    @SuppressWarnings("unchecked") private static <I,O>O run(Algebra<I> a,I x,String op){return(O)M.flow(a,Collections.singletonList(x)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static <T>T old(String op,RationalVector x){return DAOModuleFlow.typed100(M,op,x);}
    private static EventResults.DirectionalSaturationResult directional(String status,Map<String,Object> c){Map<String,Object> complete=map("inferred_from_scalar_chi",false,"tolerance_used",false,"exact_simultaneity_certificate",false);complete.putAll(c);return new EventResults.DirectionalSaturationResult("control",DerivationProvenance.EXTERNAL_COMPARATOR,status,EMPTY,EMPTY,complete,Collections.emptyMap());}
    private static EventResults.SaturationResult scalar(Map<String,Object> c){Map<String,Object> complete=map("numeric_nu",false,"content_law_provenance","ABSENT");complete.putAll(c);return new EventResults.SaturationResult("control",DerivationProvenance.EXTERNAL_COMPARATOR,"SATURATION_FUNCTIONAL_ABSENT",EMPTY,EMPTY,complete,Collections.emptyMap());}
    @Test public void absentDirectionalDataRejectRankAndExactCertificate(){
        assertTrue(directional("DIRECTIONAL_SATURATION_DATA_ABSENT",map()).valid());
        for(Map<String,Object> bad:Arrays.asList(map("q_sat",1),map("exact_simultaneity_certificate",true),map("q_sat",1,"exact_simultaneity_certificate",true)))assertFalse(directional("DIRECTIONAL_SATURATION_DATA_ABSENT",bad).valid());
    }
    @Test public void directionalRankEndpointsAreCheckedAsDeclaredControls(){
        for(int directions:new int[]{0,1,2})for(int rank:new int[]{0,1,2,3}){
            boolean expected=directions>=1&&rank>=1&&rank<=directions;
            assertEquals("directions="+directions+",rank="+rank,expected,directional("DIRECTIONAL_SATURATION[DECLARED_PREDICATE_CONTROL]",map("directions",directions,"q_sat",rank,"exact_simultaneity_certificate",true)).valid());
        }
        assertTrue(directional("DIRECTIONAL_SATURATION[DECLARED_PREDICATE_CONTROL]",map("directions",1,"exact_simultaneity_certificate",false)).valid());
    }
    @Test public void absentScalarFunctionalCannotCarryAnyNumericalComponent(){
        assertTrue(scalar(map()).valid());for(String field:Arrays.asList("numerator","denominator","chi_at_base"))assertFalse(field,scalar(map(field,Rational.ONE)).valid());
    }
    @Test public void eachSourceFrameAbsenceRejectsInventedRanksAndFlags(){
        for(int mode=1;mode<=3;mode++){
            SourceFrameSelectionRequest x=new SourceFrameSelectionRequest("control",id(),mode==1?id():null,mode==2?id():null,"DECLARED");
            SourceFrameSelectionResult r=run(M.nativeLocalDynamics.sourceFrameInputs(),x,"NativeLocalDynamics.source-frame-selection");assertTrue(r.valid());
            for(String field:Arrays.asList("q_frame","q_sel","frame_supplied","tensor_supplied")){
                Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put(field,field.startsWith("q_")?Integer.valueOf(1):Boolean.valueOf(!r.z(field)));
                assertFalse(r.status()+":"+field,new SourceFrameSelectionResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());
            }
        }
    }
    @Test public void metricMustBeSymmetricEvenWithNoTensorOrFrame(){
        rejects(()->new SourceFrameSelectionRequest("control",mat(new long[][]{{1,2},{0,1}}),null,null,"DECLARED"));
        rejects(()->new SourceFrameSelectionRequest("control",mat(new long[][]{{1,0,0},{0,1,0}}),null,null,"DECLARED"));
    }
    @Test public void requestCanonicalAndMalformedStateRemainChecked()throws Exception{
        SourceFrameSelectionRequest a=new SourceFrameSelectionRequest("r",id(),id(),null,"DECLARED");assertTrue(a.isValid());assertFalse(a.canonical().isEmpty());
        assertNotEquals(a.canonical(),new SourceFrameSelectionRequest("s",id(),id(),null,"DECLARED").canonical());assertNotEquals(a.canonical(),new SourceFrameSelectionRequest("r",id(),null,null,"DECLARED").canonical());assertNotEquals(a.canonical(),new SourceFrameSelectionRequest("r",id(),id(),id(),"DECLARED").canonical());
        Field metric=SourceFrameSelectionRequest.class.getDeclaredField("metric");metric.setAccessible(true);metric.set(a,null);assertFalse(a.isValid());rejects(()->a.evaluate("control"));
    }
    @Test public void malformedOccupancyCatchDoesNotBecomeValidity(){
        OccupancyTensorResult r=old("fold-occupancy-tensor-v2",v(2,0,1,2,0));assertTrue(r.valid());Map<String,Object> bad=new LinkedHashMap<>(r.certificate());bad.put("n","not-an-integer");assertFalse(new OccupancyTensorResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),bad,r.hypotheses()).valid());
    }
    @Test public void rationalTiedMetricChoiceRetainsSphereAndProjectiveDimensions(){
        MetricResetResult r=old("fold-metric-reset",v(2,0,1,1,0,0));assertEquals(2,r.i("q_sel"));assertEquals(1,r.i("q_metric"));assertTrue(r.s("choice_space").contains("S^1 of"));assertTrue(r.s("choice_space").contains("RP^1 only under a declared"));assertTrue(r.z("non_unique_choice"));
    }
    @Test public void productStepAcceptsZeroIndexAndRejectsOutOfRange(){
        ProductRegionResult r=old("fold-product-region",v(2,1,2,0,1,3));assertFalse(r.z("constant_fibre_length"));assertFalse(r.has("phi"));r=old("fold-product-region",v(2,1,2,1,0,3));assertFalse(r.z("constant_fibre_length"));assertEquals(1,r.i("axis"));assertEquals(0,r.i("split_axis"));r=old("fold-product-region",v(2,1,2,0,1,1));assertTrue(r.z("constant_fibre_length"));
        rejects(()->old("fold-product-region",v(2,1,2,2,0,3)));rejects(()->old("fold-product-region",v(2,1,2,0,2,3)));rejects(()->old("fold-product-region",v(2,1,2,0,0,3)));rejects(()->old("fold-product-region",v(2,1,2,0,1,0)));rejects(()->old("fold-product-region",v(2,1,2,0,1,-1)));
    }
    @Test public void codimensionCellsAndHardCoreRowsCannotBeStatusOnly(){
        SelectionCodimensionResult c=old("fold-selection-codimension",v(2,4));for(Map<String,Object> row:c.<Map<String,Object>>list("rows")){int q=(Integer)row.get("q");assertEquals(q*(q+1)/2-1,row.get("formula"));assertEquals(row.get("formula"),row.get("codim"));}
        for(boolean tied:new boolean[]{false,true}){HardCoreTestResult h=old("fold-hard-core-test",tied?v(2,0,1,1,0):v(2,0,1,2,0));List<Map<String,Object>> rows=h.list("rows");assertEquals(1,h.i("q_source"));assertFalse(h.z("hard_core_derived"));String[] expected=tied?new String[]{"NOT_APPLICABLE","NON_UNIQUE_CHOICE","HARD_CORE_TENSION"}:new String[]{"CONSISTENT","CONSISTENT","CONSISTENT"};for(int j=0;j<3;j++)assertTrue(rows.get(j).toString(),rows.get(j).get("verdict").toString().startsWith(expected[j]));}
    }
    @Test public void actualFirstHitExportsBackwardTransversalityNotJustStatus(){
        FirstHitResult r=old("fold-first-hit",Session100Pipeline.i1off());assertTrue(r.status().startsWith("FIRST_HIT_BACKWARD_ONLY"));assertTrue(r.has("backward_transversal"));assertTrue(r.z("backward_transversal"));assertFalse(r.has("forward_transversal"));assertEquals("BACKWARD (contracting)",r.s("direction"));assertEquals(r.s("backward_tau"),r.s("first_hit"));
        RationalVector source=Session100Pipeline.i1off();Rational[] forward=new Rational[source.dimension()];for(int j=0;j<forward.length;j++)forward[j]=source.get(j);forward[forward.length-2]=Rational.of(244);
        r=old("fold-first-hit",new RationalVector(forward));assertTrue(r.status().startsWith("FIRST_HIT["));assertTrue(r.has("forward_transversal"));assertTrue(r.z("forward_transversal"));assertFalse(r.has("backward_transversal"));assertEquals("FORWARD",r.s("direction"));assertEquals(r.s("forward_tau"),r.s("first_hit"));
    }
    @Test public void transitionRejectsAnIdentityForDifferentActualInput()throws Exception{
        LocalTransitionRequest request=LocalTransitionRequest.unconstrained(UpdateLaw.translation("r",v(1)),v(0),Rational.ONE);TransitionState r=run(M.nativeLocalDynamics.requests(),request,"NativeLocalDynamics.transition-apply");assertTrue(r.isValid());
        Field identity=TransitionState.class.getDeclaredField("identity");identity.setAccessible(true);identity.set(r,new DerivationIdentity(r.identity.operationId,"a different input",r.certificatePayload(),r.request.region,r.identity.provenance));assertFalse(r.isValid());
    }
}
