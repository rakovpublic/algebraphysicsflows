package mathematics.jordan;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.lang.reflect.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Exact functional boundary controls, not native physical premises or a shadow engine. */
public class QueueMutationBoundaryTest {
    private static Object invoke(Class<?> owner,String name,Class<?>[] types,Object... values) throws Exception {
        Method m=owner.getDeclaredMethod(name,types);m.setAccessible(true);
        try{return m.invoke(null,values);}catch(InvocationTargetException e){Throwable c=e.getCause();if(c instanceof Exception)throw (Exception)c;if(c instanceof Error)throw (Error)c;throw e;}
    }
    private interface Checked {void run() throws Exception;}
    private static void reject(Checked r) throws Exception {try{r.run();fail("invalid boundary must reject");}catch(IllegalArgumentException expected){}}
    private static Rational q(long x){return Rational.of(x);}
    private static Rational[] lengths(int n){Rational[] x=new Rational[n];Arrays.fill(x,q(2));return x;}
    private static EventQueuePolicy policy(String region,int cap){return new EventQueuePolicy("boundary-policy","1",region,EventQueuePolicy.Boundary.AT_OR_ABOVE,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,EventQueuePolicy.Missing.BLOCK,EventQueuePolicy.Fairness.NOT_ESTABLISHED_FINITE_PREFIX_ONLY,EventQueuePolicy.Termination.STRICT_SPATIAL_DIMENSION_DECREASE,cap);}
    private static CascadeStepRequest fixture(String id,int ordinal,int n,Rational chi,EventQueuePolicy p)throws Exception{return (CascadeStepRequest)invoke(LocalQueueEventTest.class,"request",new Class<?>[]{String.class,int.class,Rational[].class,Rational.class,EventQueuePolicy.class},id,ordinal,lengths(n),chi,p);}
    private static CascadeStepRequest address(int ordinal,int axis,Rational chi,Rational[] extents){return new CascadeStepRequest("r","e",ordinal,axis,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,null,null,null,null,chi,extents,Collections.singletonList("e"));}
    private static CascadeState step(CascadeStepRequest r)throws Exception{return (CascadeState)invoke(LocalQueueEventTest.class,"step",new Class<?>[]{CascadeStepRequest.class},r);}
    private static CascadeHistory history(CascadeState s)throws Exception{return (CascadeHistory)invoke(LocalQueueEventTest.class,"history",new Class<?>[]{CascadeState.class},s);}
    private static void corrupt(Object x,String name,Object value)throws Exception{Field f=x.getClass().getDeclaredField(name);f.setAccessible(true);f.set(x,value);}
    private static CascadeStepRequest rich(EventQueuePolicy p,int axis,int resetAxis,Rational[] l,Rational chi,Rational before,Rational after)throws Exception{
        Rational[][] j=new Rational[l.length-1][l.length];for(Rational[] row:j)Arrays.fill(row,Rational.ZERO);for(int i=0,k=0;i<l.length;i++)if(i!=resetAxis)j[k++][i]=Rational.ONE;
        return (CascadeStepRequest)invoke(LocalQueueEventTest.class,"request",new Class<?>[]{String.class,String.class,int.class,int.class,Rational[].class,Rational.class,Rational.class,Rational.class,EventQueuePolicy.class,CascadeStepRequest.Geometry.class,Rational[][].class,Rational.class,List.class},"r","semantic",0,axis,l,chi,before,after,p,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,j,Rational.ZERO,Collections.singletonList("semantic"));
    }
    private static String observation(String label,CascadeState s)throws Exception{return (String)invoke(LocalQueueEventTest.class,"observation",new Class<?>[]{String.class,CascadeState.class},label,s);}
    @Test public void exportExplicitSemanticRejectionOperands()throws Exception{
        List<String> rows=new ArrayList<>();
        for(EventQueuePolicy.Boundary boundary:new EventQueuePolicy.Boundary[]{EventQueuePolicy.Boundary.STRICT_ABOVE,EventQueuePolicy.Boundary.AT_OR_ABOVE}){
            EventQueuePolicy p=new EventQueuePolicy("explicit-right-policy","1","r",boundary,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.Continuity.RIGHT_LIMIT_INPUT,EventQueuePolicy.ZeroTime.FINITE_DISTINCT_EVENT_WORD,EventQueuePolicy.Missing.BLOCK,EventQueuePolicy.Fairness.NOT_ESTABLISHED_FINITE_PREFIX_ONLY,EventQueuePolicy.Termination.STRICT_SPATIAL_DIMENSION_DECREASE,100);
            CascadeState s=step(rich(p,1,1,new Rational[]{q(2),q(3)},q(1),q(10),q(6)));assertEquals(Rational.ONE,s.chiAfter);rows.add(observation("loss-equals-capacity-"+boundary,s));
        }
        rows.add(observation("loss-below-capacity-no-policy",step(rich(null,1,1,new Rational[]{q(2),q(3)},q(1),q(10),q(8)))));
        rows.add(observation("shortest-axis-substituted",step(rich(policy("r",100),0,2,new Rational[]{q(1),q(2),q(3)},q(1),q(10),q(10)))));
        rows.add(observation("explicit-nonshortest-axis",step(rich(policy("r",100),2,2,new Rational[]{q(1),q(2),q(3)},q(1),q(10),q(10)))));
        java.nio.file.Path folder=java.nio.file.Paths.get("target");java.nio.file.Files.write(folder.resolve("session101-b6-semantic-observations.jsonl"),rows,java.nio.charset.StandardCharsets.UTF_8);
        CascadeState state=step(fixture("corrupt-post",0,2,q(1),policy("r",100)));String original=observation("old-state-as-post",state);String substituted=state.preStateHash;corrupt(state,"postStateHash",substituted);boolean valid=state.isValid();String error=null;try{history(state);}catch(RuntimeException e){error=e.getClass().getName()+":"+e.getMessage();}assertFalse(valid);assertNotNull(error);
        String record=new TypedJson().s("case_id","old-state-as-post").raw("original",original).s("corrupted_field","postStateHash").s("replacement",substituted).z("actual_is_valid",valid).s("actual_consumer_error",error).close();java.nio.file.Files.write(folder.resolve("session101-b6-corrupted-state.json"),Collections.singletonList(record),java.nio.charset.StandardCharsets.UTF_8);assertEquals(5,rows.size());
    }
    @Test public void exactOneIsEqualNotBelowAndNullIsUndetermined()throws Exception{
        Rational[] values={null,q(-1),q(0),q(1),q(2)};CascadeState.Comparison[] expected={CascadeState.Comparison.UNDETERMINED,CascadeState.Comparison.BELOW,CascadeState.Comparison.BELOW,CascadeState.Comparison.EQUAL,CascadeState.Comparison.ABOVE};
        for(int i=0;i<values.length;i++)assertEquals(expected[i],invoke(CascadeState.class,"compare",new Class<?>[]{Rational.class},values[i]));
    }
    @Test public void positiveContentWithZeroTriggerIsNotNormalized()throws Exception{
        CascadeState s=step(fixture("a",0,2,Rational.ZERO,policy("r",100)));assertEquals(CascadeState.Status.TRIGGER_CONTENT_NORMALIZATION_INCONSISTENT,s.status);assertNull(s.chiAfter);assertFalse(s.currentEventEnabled);
    }
    private static boolean inside(RationalVector point,Rational[] extents)throws Exception{return (Boolean)invoke(CascadeState.class,"inside",new Class<?>[]{RationalVector.class,Rational[].class},point,extents);}
    @Test public void boxMembershipChecksShapeBothClosedEndpointsAndExterior()throws Exception{
        Rational[] l={q(2),q(3)};assertFalse(inside(null,l));assertFalse(inside(new RationalVector(q(0)),l));assertTrue(inside(new RationalVector(q(0),q(0)),l));assertTrue(inside(new RationalVector(q(2),q(3)),l));assertFalse(inside(new RationalVector(q(-1),q(0)),l));assertFalse(inside(new RationalVector(q(0),q(4)),l));
    }
    @Test public void addressHasClosedDimensionRangeAndZeroBasedAxis()throws Exception{
        for(int n:new int[]{2,12})for(int a:new int[]{0,n-1})assertTrue(address(0,a,q(0),lengths(n)).isValid());
        for(int n:new int[]{0,1,13})reject(()->address(0,0,q(1),lengths(n)));reject(()->address(-1,0,q(1),lengths(2)));reject(()->address(0,-1,q(1),lengths(2)));reject(()->address(0,2,q(1),lengths(2)));reject(()->address(0,0,q(-1),lengths(2)));
    }
    @Test public void zeroExtentAndNullExtentCannotPassPositiveBoxContract()throws Exception{
        reject(()->address(0,0,q(1),new Rational[]{q(0),q(2)}));reject(()->address(0,0,q(1),new Rational[]{q(2),q(-1)}));reject(()->address(0,0,q(1),new Rational[]{null,q(2)}));assertTrue(address(0,0,q(1),new Rational[]{Rational.of(1,100),q(2)}).isValid());
    }
    @Test public void actualZeroElapsedTransitionIsPermittedButNegativeIsNot()throws Exception{
        CascadeStepRequest r=fixture("a",0,2,q(1),policy("r",100));assertEquals(0,r.transition.request.parameter.signum());assertTrue(r.isValid());
        Class<?>[] types={String.class,String.class,int.class,int.class,Rational[].class,Rational.class,Rational.class,Rational.class,EventQueuePolicy.class,CascadeStepRequest.Geometry.class,Rational[][].class,Rational.class,List.class};
        Rational[][] deletion={{Rational.ONE,Rational.ZERO}};
        reject(()->invoke(LocalQueueEventTest.class,"request",types,"r","a",0,0,lengths(2),q(1),q(10),q(10),policy("r",100),CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT,deletion,q(-1),Collections.singletonList("a")));
    }
    @Test public void policyValidationDoesNotIgnoreForgedDefinitionHash()throws Exception{
        EventQueuePolicy p=policy("r",100);assertTrue(p.isValid());corrupt(p,"definitionHash","forged");assertFalse(p.isValid());
    }
    @Test public void malformedPolicyReconstructionCatchCannotReturnTrue()throws Exception{
        EventQueuePolicy p=policy("r",100);corrupt(p,"maxEvents",0);assertFalse(p.isValid());
    }
    @Test public void compatibilityNeedsExactPolicyHashNotOnlyRegion()throws Exception{
        EventQueuePolicy p=policy("r",100),same=policy("r",100),other=policy("r",99);assertTrue(p.compatible(same));assertTrue(same.compatible(p));assertFalse(p.compatible(null));assertFalse(p.compatible(other));assertFalse(other.compatible(p));assertFalse(p.compatible(policy("other",100)));
    }
    @Test public void canonicalWordRetainsExactEventKeyAndExplicitNullMarker()throws Exception{
        EventQueuePolicy p=policy("r",100);CascadeHistory h=history(step(fixture("a",0,2,q(1),p)));assertEquals(p.definitionHash+h.events.get(0).key()+";",h.canonicalKey());CascadeHistory malformed=new CascadeHistory(p,Collections.singletonList((CascadeHistory.Event)null));assertEquals(p.definitionHash+"NULL;",malformed.canonicalKey());assertFalse(malformed.isValid());assertTrue(malformed.invalidReason().contains("references"));assertEquals("EMPTY_OR_LEGACY",CascadeHistory.empty().canonicalKey());
    }
    @Test public void eventCapIncludesExactlyFullWordAndRejectsOnlyOverflow()throws Exception{
        EventQueuePolicy p=policy("r",2);CascadeState a=step(fixture("a",0,3,q(1),p)),b=step(fixture("b",0,2,a.chiAfter,p));CascadeHistory word=history(a).compose(history(b));assertTrue(word.isValid());assertEquals(2,word.nEvents());assertEquals(1,word.bursts().size());assertEquals(Integer.valueOf(2),word.qEff().get("COMPARATOR"));assertNull(word.nativeQEff());
        CascadeHistory single=history(step(fixture("a",0,2,q(1),policy("r",1))));assertTrue(single.isValid());assertNull(single.invalidReason());
        CascadeState laterZero=step(fixture("later-zero",1,2,a.chiAfter,p));assertTrue(laterZero.isValid());assertEquals(0,laterZero.input.transition.request.parameter.signum());assertEquals(a.postStateHash,laterZero.preStateHash);
        CascadeHistory impossibleElapsed=new CascadeHistory(p,Arrays.asList(word.events.get(0),new CascadeHistory.Event(laterZero)));assertEquals("ordinal/actual local elapsed-time mismatch",impossibleElapsed.invalidReason());assertFalse(impossibleElapsed.isValid());
    }
}
