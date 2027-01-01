package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.S100Results.SourceFrameSelectionResult;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

/** Continuation controls, authored before the new gate. All events here are declared comparators. */
public class Session102AdmissionTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static Rational q(long x){return Rational.of(x);}
    private static Rational[] v(long... xs){Rational[] r=new Rational[xs.length];for(int i=0;i<r.length;i++)r[i]=q(xs[i]);return r;}
    private static Rational[][] zeros(int m,int n){Rational[][] a=new Rational[m][n];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);return a;}
    private static Rational[][] id(int n){Rational[][] a=zeros(n,n);for(int i=0;i<n;i++)a[i][i]=Rational.ONE;return a;}
    private static Rational[][] drop(int n,int axis){Rational[][] a=zeros(n-1,n);for(int i=0,j=0;i<n;i++)if(i!=axis)a[j++][i]=Rational.ONE;return a;}
    private static RationalMatrix diag(long... xs){Rational[][] a=zeros(xs.length,xs.length);for(int i=0;i<xs.length;i++)a[i][i]=q(xs[i]);return new RationalMatrix(a);}
    @SuppressWarnings("unchecked") private static <I,O> O run(Algebra<I> a,I input,String op){return (O)M.flow(a,Collections.singletonList(input)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static void rejects(Runnable r){try{r.run();fail("forbidden parent/route admitted");}catch(RuntimeException expected){assertNotNull(expected);}}
    private static void emit(String name,CertifiedResult r)throws Exception{assertTrue(r.valid());String out=System.getProperty("s102.output");if(out!=null){Files.createDirectories(Paths.get(out));Files.write(Paths.get(out,name+".json"),r.json().getBytes(StandardCharsets.UTF_8));}}
    private static ConstrainedEvolutionSystem state(long content){return run(M.finiteVectors.algebra(),new RationalVector(v(2,4,2,3,4,content)),"CCDRFinitePath.fold-event-system");}
    private static SourceMechanismCertificate cut(ConstrainedEvolutionSystem s,boolean reset){ResetDifferentialCertificate absent=run(M.nativeResetDifferentials.inputs(),ResetDifferentialInput.absent(s.name),"NativeResetDifferential.differentiate");return run(M.nativeLocalDynamics.mechanismInputs(),new SourceMechanismCertificate.Request(s,null,absent),reset?SourceMechanismCertificate.RESET:SourceMechanismCertificate.OP);}
    private static SourceFrameSelectionResult selection(ConstrainedEvolutionSystem s,RationalMatrix tensor,RationalMatrix frame){return run(M.nativeLocalDynamics.sourceFrameInputs(),new SourceFrameSelectionRequest(s.name,RationalMatrix.identity(3),tensor,frame,"DECLARED comparator;not the source occupancy kernel"),"NativeLocalDynamics.source-frame-selection");}
    private static SourceFrameSelectionResult selection(ConstrainedEvolutionSystem s){return selection(s,diag(5,1,3),RationalMatrix.identity(3));}
    private static EventQueuePolicy policy(String region,EventQueuePolicy.Boundary boundary){return new EventQueuePolicy("S102-explicit-comparator","1",region,boundary,EventQueuePolicy.Tie.RETURN_TIE_SET,EventQueuePolicy.Continuity.LEFT_LIMIT_INPUT,EventQueuePolicy.ZeroTime.ONE_EVENT_PER_ORDINAL,EventQueuePolicy.Missing.BLOCK,EventQueuePolicy.Fairness.NOT_ESTABLISHED_FINITE_PREFIX_ONLY,EventQueuePolicy.Termination.STRICT_SPATIAL_DIMENSION_DECREASE,10);}
    private static ResetMapDefinition polynomial(boolean nonlinear){
        List<ResetMapDefinition.Component> domain=new ArrayList<>();for(int i=0;i<3;i++)domain.add(new ResetMapDefinition.Component("x"+i,ResetMapDefinition.Field.GEOMETRY));
        List<ResetMapDefinition.Polynomial> out=new ArrayList<>();out.add(nonlinear?ResetMapDefinition.Polynomial.of(3,new ResetMapDefinition.Term(Rational.ONE,2,0,0),new ResetMapDefinition.Term(Rational.of(1,4),0,0,0)):ResetMapDefinition.Polynomial.affine(v(1,0,0),Rational.ZERO));out.add(ResetMapDefinition.Polynomial.affine(v(0,0,1),Rational.ZERO));
        return new ResetMapDefinition(domain,Arrays.asList(domain.get(0),domain.get(2)),out,"declared-geometry-fibre","local comparator","declared orientation",Collections.singletonList("zero constraint module"));
    }
    private static TriggerCascadeAdmission.Candidate candidate(ConstrainedEvolutionSystem s,int axis,EventQueuePolicy p,Rational before,Rational after,boolean polynomial,boolean nonlinear,CascadeStepRequest.Geometry geometry){
        RationalVector point=new RationalVector(Rational.of(1,2),Rational.of(1,2),Rational.of(1,2));
        ResetDifferentialInput input;
        if(polynomial){ResetMapDefinition map=polynomial(nonlinear);input=ResetDifferentialInput.polynomial(s.name,map,new SpatialTangentEmbedding(s.name,"declared whole affine spatial leaf",map,vPoint(point),id(3)));}
        else input=ResetDifferentialInput.linear(s.name,drop(3,axis),id(3));
        ResetDifferentialCertificate differential=run(M.nativeResetDifferentials.inputs(),input,"NativeResetDifferential.differentiate");
        ResetStateRequest.ConstraintModule module=new ResetStateRequest.ConstraintModule(new RationalMatrix(zeros(1,3)),new RationalVector(Rational.ZERO),new RationalMatrix(zeros(1,2)),new RationalVector(Rational.ZERO),new RationalMatrix(new Rational[][]{{Rational.ONE}}));
        ResetStateCertificate reset=run(M.nativeResetDifferentials.stateInputs(),new ResetStateRequest(differential,point,module),"NativeResetDifferential.constraint-transport");
        TransitionState transition=run(M.nativeLocalDynamics.requests(),new LocalTransitionRequest(UpdateLaw.translation(s.name,new RationalVector(v(0,0,0))),s.name,point,Rational.ZERO,zeros(1,3),v(0)),"NativeLocalDynamics.transition-apply");
        ContentTransferCertificate transfer=run(M.compactificationCascades.transferInputs(),new ContentTransferRequest(s.name,"DECLARED content ratio only",before,after),"CascadeHistory.content-transfer");
        return new TriggerCascadeAdmission.Candidate("declared-event",0,geometry,p,transition,reset,transfer,Collections.singletonList("declared-event"));
    }
    private static Rational[] vPoint(RationalVector v){Rational[] a=new Rational[v.dimension()];for(int i=0;i<a.length;i++)a[i]=v.get(i);return a;}
    private static TriggerCascadeAdmission.Candidate candidate(ConstrainedEvolutionSystem s){return candidate(s,1,policy(s.name,EventQueuePolicy.Boundary.STRICT_ABOVE),q(100),q(100),false,false,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT);}
    private static TriggerCascadeAdmission.Request request(ConstrainedEvolutionSystem s,SourceFrameSelectionResult selection,TriggerCascadeAdmission.Candidate c){return new TriggerCascadeAdmission.Request(s,cut(s,false),cut(s,true),selection,c);}
    private static TriggerCascadeAdmission admit(TriggerCascadeAdmission.Request r,boolean source){return run(M.compactificationCascades.admissionInputs(),r,source?TriggerCascadeAdmission.SOURCE:TriggerCascadeAdmission.DECLARED);}
    private static CascadeState queue(TriggerCascadeAdmission a){return (CascadeState)M.flow(M.compactificationCascades.admissions(),Collections.singletonList(a)).performAlgebraTransfer(TriggerCascadeAdmission.STEP).performAlgebraTransfer("CascadeHistory.queue-step").collectAlgebraItems().get(0).getResult();}
    private static CascadeHistory history(CascadeState s){return run(M.compactificationCascades.states(),s,"CascadeHistory.event-history");}
    private static TriggerCascadeAdmission.Trace trace(TriggerCascadeAdmission a,CascadeState s,CascadeHistory h){return run(M.compactificationCascades.admissionTraceInputs(),new TriggerCascadeAdmission.TraceInput(a,s,h),TriggerCascadeAdmission.TRACE);}

    @Test public void identicalFirstHitOrbitHasDifferentDeclaredClockTimes() {
        ConstrainedEvolutionSystem state=run(M.finiteVectors.algebra(),
                new RationalVector(v(2,4,1,1,2,5)),"CCDRFinitePath.fold-event-system");
        SourceMechanismCertificate trigger=cut(state,false);
        SourceMechanismCertificate.BoxHitIndependence hit=run(M.nativeLocalDynamics.boxHitInputs,
                new SourceMechanismCertificate.BoxHitRequest(trigger,0),
                "NativeLocalDynamics.source-box-hit-independence-s134");
        var req=new SourceMechanismCertificate.BoxClockReparamRequest(hit,Rational.ONE,Rational.of(1,2));
        SourceMechanismCertificate.BoxClockReparamComparison result=run(M.nativeLocalDynamics.boxClockInputs,req,
                "NativeLocalDynamics.source-box-clock-reparam-s134");
        assertSame(hit,result.parents.hit());
        assertEquals(Rational.of(5,6),result.commonGeometricHit);
        assertEquals(Rational.of(5,6),result.firstDeclaredTime);
        assertEquals(Rational.of(5,3),result.secondDeclaredTime);
        assertTrue(result.sameFirstHitPoint);
        assertTrue(result.sameStrictlyMonotoneOrbit);
        assertFalse(result.nativeClockDerived);
        rejects(()->new SourceMechanismCertificate.BoxClockReparamRequest(hit,Rational.ONE,Rational.ONE));
        rejects(()->new SourceMechanismCertificate.BoxClockReparamRequest(hit,Rational.ZERO,Rational.ONE));
        assertNotNull(Session107TypedGraph.NODES.get("source-box-clock-reparam-s134"));
    }
    @Test public void uniqueDeclaredOccupancyAxisStillHasNoEquivariantSignedOrientation() {
        ConstrainedEvolutionSystem state=run(M.finiteVectors.algebra(),
                new RationalVector(v(2,4,1,1,2,5)),"CCDRFinitePath.fold-event-system");
        SourceMechanismCertificate trigger=cut(state,false);
        SourceMechanismCertificate.BoxDensityOccupancyIndependence density=run(M.nativeLocalDynamics.boxDensityInputs,
                new SourceMechanismCertificate.BoxDensityRequest(trigger,0,1,Rational.of(1,4)),
                "NativeLocalDynamics.source-box-density-independence-s134");
        SourceMechanismCertificate.BoxDensityOrientationObstruction orientation=run(M.nativeLocalDynamics.boxDensityIndependences,density,
                "NativeLocalDynamics.source-box-density-orientation-obstruction-s134");
        assertSame(density,orientation.parent);
        assertEquals(density.minusMinimizingAxis,orientation.minimizingAxis);
        assertEquals(-1,orientation.signUnderSymmetry);
        assertEquals(1,orientation.spatialDeterminant);
        assertArrayEquals(new int[]{-1,-1,1},orientation.spatialLinearDiagonal());
        assertArrayEquals(new Rational[]{Rational.ONE,Rational.ONE,Rational.ZERO},orientation.affineTranslation());
        assertTrue(orientation.densityInvariant);
        assertTrue(orientation.boxInvariant);
        assertFalse(orientation.hasEquivariantSignedAxis);
        assertFalse(orientation.nativeOrientation);
        int[] altered=orientation.spatialLinearDiagonal();altered[0]=1;
        assertEquals(-1,orientation.spatialLinearDiagonal()[0]);
        assertNotNull(Session107TypedGraph.NODES.get("source-box-density-orientation-obstruction-s134"));
    }
    @Test public void sameActualParentSupportsFourIndependentDeclaredCompletions() {
        ConstrainedEvolutionSystem state=run(M.finiteVectors.algebra(),
                new RationalVector(v(2,4,1,1,2,5)),"CCDRFinitePath.fold-event-system");
        SourceMechanismCertificate trigger=cut(state,false);
        SourceMechanismCertificate.BoxHitIndependence hit=run(M.nativeLocalDynamics.boxHitInputs,
                new SourceMechanismCertificate.BoxHitRequest(trigger,0),
                "NativeLocalDynamics.source-box-hit-independence-s134");
        SourceMechanismCertificate.BoxDensityOccupancyIndependence density=run(M.nativeLocalDynamics.boxDensityInputs,
                new SourceMechanismCertificate.BoxDensityRequest(trigger,0,1,Rational.of(1,4)),
                "NativeLocalDynamics.source-box-density-independence-s134");
        var input=new SourceMechanismCertificate.JointBoxIndependenceRequest(hit,density);
        SourceMechanismCertificate.JointBoxIndependence result=run(M.nativeLocalDynamics.jointBoxInputs,input,
                "NativeLocalDynamics.source-joint-box-independence-s134");
        assertSame(hit,result.parents.hit());
        assertSame(density,result.parents.occupancy());
        assertEquals(4,result.declaredCompletionCount);
        assertFalse(result.firstHitDeterminesInitialAxis);
        assertFalse(result.initialAxisDeterminesFirstHit);
        assertFalse(result.nativeEventOrSelection);
        assertNotNull(Session107TypedGraph.NODES.get("source-joint-box-independence-s134"));
        SourceMechanismCertificate other=cut(state,false);
        SourceMechanismCertificate.BoxDensityOccupancyIndependence wrongDensity=run(M.nativeLocalDynamics.boxDensityInputs,
                new SourceMechanismCertificate.BoxDensityRequest(other,0,1,Rational.of(1,4)),
                "NativeLocalDynamics.source-box-density-independence-s134");
        rejects(()->new SourceMechanismCertificate.JointBoxIndependenceRequest(hit,wrongDensity));
    }
    @Test public void sameActualScalarTriggerAllowsOppositeDeclaredOccupancyMinima() {
        ConstrainedEvolutionSystem state=run(M.finiteVectors.algebra(),
                new RationalVector(v(2,4,1,1,2,5)),"CCDRFinitePath.fold-event-system");
        SourceMechanismCertificate trigger=cut(state,false);
        var input=new SourceMechanismCertificate.BoxDensityRequest(trigger,0,1,Rational.of(1,4));
        SourceMechanismCertificate.BoxDensityOccupancyIndependence result=run(
                M.nativeLocalDynamics.boxDensityInputs,input,
                "NativeLocalDynamics.source-box-density-independence-s134");
        assertSame(trigger,result.parents.trigger);
        assertEquals(q(5),result.commonContent);
        assertEquals(q(10),result.initialArea);
        assertEquals(Rational.of(1,12),result.commonVarianceB);
        assertEquals(Rational.of(1,10),result.plusVarianceA);
        assertEquals(Rational.of(1,15),result.minusVarianceA);
        assertEquals(1,result.plusMinimizingAxis);
        assertEquals(0,result.minusMinimizingAxis);
        assertTrue(result.totalContentSame && result.scalarTriggerSame);
        assertFalse(result.nativeDensityProduced);
        assertNotNull(Session107TypedGraph.NODES.get("source-box-density-independence-s134"));
        rejects(()->new SourceMechanismCertificate.BoxDensityRequest(trigger,0,2,Rational.of(1,4)));
        rejects(()->new SourceMechanismCertificate.BoxDensityRequest(trigger,0,1,Rational.of(1,2)));
    }
    @Test public void sameActualBoxFixtureHasStationaryAndShrinkingDeclaredHitOutcomes() {
        ConstrainedEvolutionSystem state = run(M.finiteVectors.algebra(),
                new RationalVector(v(2,4,1,1,2,5)),"CCDRFinitePath.fold-event-system");
        SourceMechanismCertificate trigger = cut(state,false);
        var input = new SourceMechanismCertificate.BoxHitRequest(trigger,0);
        SourceMechanismCertificate.BoxHitIndependence result = run(M.nativeLocalDynamics.boxHitInputs,input,
                "NativeLocalDynamics.source-box-hit-independence-s134");
        assertSame(trigger,result.parents.trigger);
        assertEquals(q(10),result.initialArea);
        assertEquals(q(4),result.areaAtPositiveBoundary);
        assertEquals(q(5),result.content);
        assertEquals(Rational.of(5,6),result.declaredShrinkHitParameter);
        assertTrue(result.stationaryHasNoHit);
        assertTrue(result.shrinkHasFirstHit);
        assertFalse(result.nativeLawDerived);
        assertNotNull(Session107TypedGraph.NODES.get("source-box-hit-independence-s134"));
        ConstrainedEvolutionSystem noInteriorHit = run(M.finiteVectors.algebra(),
                new RationalVector(v(2,4,1,1,2,3)),"CCDRFinitePath.fold-event-system");
        rejects(()->run(M.nativeLocalDynamics.boxHitInputs,
                new SourceMechanismCertificate.BoxHitRequest(cut(noInteriorHit,false),0),
                "NativeLocalDynamics.source-box-hit-independence-s134"));
    }
    @Test public void nativeAdmissionStopsEvenWithEveryComparatorParent()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s),candidate(s)),true);assertFalse(a.ready());assertNull(a.certificate().get("selected_axis"));assertFalse(a.z("native_event"));rejects(a::requireDeclaredStep);TriggerCascadeAdmission.Trace t=trace(a,null,null);assertEquals(0,t.i("executed_comparator_event_count"));assertNull(t.certificate().get("q_event_native"));emit("admission-source",a);emit("admission-source-trace",t);}
    @Test public void nativeMissingParentsPropagateAsACompleteNegativeResult()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,null,null),true);assertEquals("SOURCE_EVENT_BLOCKED_MISSING_NATIVE_PRODUCERS",a.status());assertEquals(4,a.list("source_blockers").size());assertTrue(trace(a,null,null).valid());emit("admission-source-minimal",a);}
    @Test public void uniqueOccupancyParentProducesExistingPublicQueueAndHistory()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s),candidate(s)),false);assertTrue(a.ready());assertEquals(1,a.i("selected_axis"));assertEquals(Collections.singletonList(1),a.list("minimizing_axes"));assertNotEquals(0,a.i("selected_axis"));CascadeState q=queue(a);assertTrue(q.currentEventEnabled);CascadeHistory h=history(q);assertEquals(1,h.nEvents());TriggerCascadeAdmission.Trace t=trace(a,q,h);assertEquals(1,t.i("q_eff"));assertEquals(1,t.i("q_net"));assertEquals(1,t.i("executed_comparator_event_count"));assertFalse(t.z("native_event"));emit("admission-declared",a);emit("admission-declared-trace",t);}
    @Test public void missingOccupancyCannotBeFilledByCandidateAxisOrGeometry()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,null,candidate(s)),false);assertEquals("DECLARED_OCCUPANCY_PARENT_ABSENT",a.status());assertFalse(a.ready());rejects(()->queue(a));emit("admission-missing-occupancy",a);}
    @Test public void registeredMissingTensorRemainsBlocked(){ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s,null,RationalMatrix.identity(3)),candidate(s)),false);assertFalse(a.ready());assertNull(a.certificate().get("selected_axis"));}
    @Test public void uniformMomentSplittingConsumesActualSameStateDeclaredTieReceipt() {
        Rational[] L = v(1,1,2);
        ConstrainedEvolutionSystem s = run(M.finiteVectors.algebra(),
                new RationalVector(v(2,4,1,1,2,100)), "CCDRFinitePath.fold-event-system");
        Rational[][] u = OccupancySelectionTheory.tensor(OccupancySelectionTheory.uniformBox(L));
        SourceFrameSelectionResult selection = selection(s, new RationalMatrix(u), RationalMatrix.identity(3));
        TriggerCascadeAdmission admission = admit(request(s, selection, null), false);
        assertEquals("DECLARED_OCCUPANCY_TIE_UNRESOLVED", admission.status());
        DeclaredOccupancyTransverseSplitting.Request input =
                new DeclaredOccupancyTransverseSplitting.Request(admission,0,1,Rational.of(1,10));
        DeclaredOccupancyTransverseSplitting.Result result = run(
                M.nativeLocalDynamics.transverseSplittingInputs,input,
                "NativeLocalDynamics.declared-occupancy-transverse-splitting-s133");
        assertSame(admission,input.admission);
        assertTrue(result.admissionReceiptVerified);
        assertTrue(result.tieTriggersAdmissionBlock);
        assertEquals(Arrays.asList(0,1),result.unperturbedMinimizers);
        assertFalse(admission.ready());
        TriggerCascadeAdmission wrongTensor = admit(request(s,selection(s,diag(1,1,3),RationalMatrix.identity(3)),null),false);
        rejects(()->new DeclaredOccupancyTransverseSplitting.Request(wrongTensor,0,1,Rational.of(1,10)));
    }
    @Test public void everyTiedMinimizerIsRetainedWithoutChoosingAnAxis()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s,diag(1,1,3),RationalMatrix.identity(3)),candidate(s)),false);assertEquals("DECLARED_OCCUPANCY_TIE_UNRESOLVED",a.status());assertEquals(Arrays.asList(0,1),a.list("minimizing_axes"));assertNull(a.certificate().get("selected_axis"));rejects(a::requireDeclaredStep);emit("admission-tie",a);}
    @Test public void aRotatedFrameRequiresAnActualGeometryIntertwiner()throws Exception{ConstrainedEvolutionSystem s=state(100);Rational[][] swap={{q(0),q(1),q(0)},{q(1),q(0),q(0)},{q(0),q(0),q(1)}};TriggerCascadeAdmission a=admit(request(s,selection(s,diag(5,1,3),new RationalMatrix(swap)),candidate(s)),false);assertEquals("DECLARED_SELECTION_GEOMETRY_INTERTWINER_ABSENT",a.status());assertFalse(a.ready());emit("admission-frame",a);}
    @Test public void missingEventDataDoesNotCreateAQueuePolicy(){ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s),null),false);assertEquals("DECLARED_EVENT_DATA_ABSENT",a.status());assertFalse(a.ready());}
    @Test public void candidateWithoutPolicyReturnsActualExistingQueueBlock()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission.Candidate c=candidate(s,1,null,q(100),q(100),false,false,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT);TriggerCascadeAdmission a=admit(request(s,selection(s),c),false);CascadeState q=queue(a);assertEquals(CascadeState.Status.QUEUE_SEMANTICS_ABSENT,q.status);TriggerCascadeAdmission.Trace t=trace(a,q,null);assertEquals("DECLARED_QUEUE_BLOCKED",t.status());emit("admission-policy-absent-trace",t);}
    @Test public void missingActualProducersRemainTypedAtTheAdapterQueueBoundary(){ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission.Candidate base=candidate(s);CascadeState.Status[] expected={CascadeState.Status.LOCAL_TRANSITION_NOT_DERIVED,CascadeState.Status.RESET_TRANSPORT_NOT_DERIVED,CascadeState.Status.TRANSFER_LAW_ABSENT,CascadeState.Status.CONSTRAINT_TRANSPORT_NOT_VERIFIED};for(int k=0;k<4;k++){ResetStateCertificate reset=base.reset;if(k==3)reset=run(M.nativeResetDifferentials.stateInputs(),new ResetStateRequest(base.reset.input.reset,base.reset.input.preState,null),"NativeResetDifferential.constraint-transport");TriggerCascadeAdmission.Candidate c=new TriggerCascadeAdmission.Candidate(base.eventId,base.ordinal,base.geometry,base.policy,k==0?null:base.transition,k==1?null:reset,k==2?null:base.transfer,base.ties());TriggerCascadeAdmission a=admit(request(s,selection(s),c),false);CascadeState q=queue(a);assertEquals(expected[k],q.status);assertTrue(trace(a,q,null).valid());rejects(()->history(q));}}
    @Test public void equalityDoesNotExecuteWithoutAnExplicitComparatorBoundaryRule()throws Exception{ConstrainedEvolutionSystem s=state(52);for(EventQueuePolicy.Boundary b:EventQueuePolicy.Boundary.values()){TriggerCascadeAdmission.Candidate c=candidate(s,1,policy(s.name,b),q(52),q(36),false,false,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT);TriggerCascadeAdmission a=admit(request(s,selection(s),c),false);CascadeState q=queue(a);assertEquals(Rational.ONE,q.input.chiBefore);assertEquals(Rational.ONE,q.chiAfter);assertEquals(b==EventQueuePolicy.Boundary.AT_OR_ABOVE,q.currentEventEnabled);TriggerCascadeAdmission.Trace t=trace(a,q,q.currentEventEnabled?history(q):null);assertFalse(t.z("native_event"));emit("admission-boundary-"+b.name().toLowerCase(Locale.ROOT),t);}}
    @Test public void actualSelectedAxisStillRequiresGlobalResetIntertwining()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission.Candidate c=candidate(s,0,policy(s.name,EventQueuePolicy.Boundary.STRICT_ABOVE),q(100),q(100),false,false,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT);TriggerCascadeAdmission a=admit(request(s,selection(s),c),false);CascadeState q=queue(a);assertEquals(CascadeState.Status.RESET_GEOMETRY_INTERTWINING_NOT_VERIFIED,q.status);assertFalse(q.currentEventEnabled);emit("admission-axis-mismatch-trace",trace(a,q,null));}
    @Test public void polynomialCoordinateResetWithAllContractsExecutesOnlyAsComparator()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission.Candidate c=candidate(s,1,policy(s.name,EventQueuePolicy.Boundary.STRICT_ABOVE),q(100),q(100),true,false,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT);TriggerCascadeAdmission a=admit(request(s,selection(s),c),false);CascadeState q=queue(a);assertTrue(q.input.reset.moduleMapVerified);assertTrue(q.currentEventEnabled);emit("admission-polynomial-trace",trace(a,q,history(q)));}
    @Test public void identicalPointAndJacobianDoNotCertifyAGlobalPolynomialReset()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission.Candidate c=candidate(s,1,policy(s.name,EventQueuePolicy.Boundary.STRICT_ABOVE),q(100),q(100),true,true,CascadeStepRequest.Geometry.DECLARED_ORTHOGONAL_CONSTANT_PRODUCT);assertArrayEquals(vPoint(c.reset.input.preState),new Rational[]{Rational.of(1,2),Rational.of(1,2),Rational.of(1,2)});TriggerCascadeAdmission a=admit(request(s,selection(s),c),false);CascadeState q=queue(a);assertEquals(Integer.valueOf(1),q.spatialRank);assertEquals(CascadeState.Status.RESET_GEOMETRY_INTERTWINING_NOT_VERIFIED,q.status);emit("admission-nonlinear-trace",trace(a,q,null));}
    @Test public void nonproductGeometryDoesNotBorrowTheConditionalBoxCapacity()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission.Candidate c=candidate(s,1,policy(s.name,EventQueuePolicy.Boundary.STRICT_ABOVE),q(100),q(100),false,false,CascadeStepRequest.Geometry.NONPRODUCT_OR_WARPED);TriggerCascadeAdmission a=admit(request(s,selection(s),c),false);CascadeState q=queue(a);assertEquals(CascadeState.Status.NONPRODUCT_CAPACITY_NOT_DERIVED,q.status);assertNull(q.phi);emit("admission-nonproduct-trace",trace(a,q,null));}
    @Test public void fullStateRebindingAndSourceParentRoleSubstitutionReject(){ConstrainedEvolutionSystem s=state(100),other=state(101);SourceMechanismCertificate t=cut(s,false),r=cut(s,true);rejects(()->new TriggerCascadeAdmission.Request(other,t,r,null,null));rejects(()->new TriggerCascadeAdmission.Request(s,r,t,null,null));SourceFrameSelectionResult alien=run(M.nativeLocalDynamics.sourceFrameInputs(),new SourceFrameSelectionRequest("alien",RationalMatrix.identity(3),diag(5,1,3),RationalMatrix.identity(3),"declared different-region comparator"),"NativeLocalDynamics.source-frame-selection");rejects(()->request(s,alien,candidate(s)));}
    @Test public void equalHistoricalStateKeysCannotRebindSourceParents(){
        ConstrainedEvolutionSystem original=state(100),copy=state(100);
        assertNotSame(original,copy);
        SourceMechanismCertificate trigger=cut(original,false),reset=cut(original,true),otherReset=cut(copy,true);
        assertEquals(reset.s("state_sha256"),otherReset.s("state_sha256"));
        assertTrue(trigger.forState(original));assertFalse(trigger.forState(copy));
        rejects(()->new TriggerCascadeAdmission.Request(copy,trigger,reset,null,null));
        rejects(()->new TriggerCascadeAdmission.Request(original,trigger,otherReset,null,null));
        assertTrue(new TriggerCascadeAdmission.Request(original,trigger,reset,null,null).isValid());
    }
    @Test public void equivalentQueueInputsCannotReplaceTheActualAdaptedRequest(){ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s),candidate(s)),false);CascadeStepRequest r=a.requireDeclaredStep();CascadeStepRequest replacement=new CascadeStepRequest(r.region,r.eventId,r.ordinal,r.axis,r.geometry,r.policy,r.transition,r.reset,r.transfer,r.chiBefore,r.extents(),r.tieSet());CascadeState q=run(M.compactificationCascades.stepInputs(),replacement,"CascadeHistory.queue-step");rejects(()->new TriggerCascadeAdmission.TraceInput(a,q,history(q)));CascadeState real=queue(a),second=queue(a);rejects(()->new TriggerCascadeAdmission.TraceInput(a,real,history(second)));rejects(()->new TriggerCascadeAdmission.TraceInput(admit(request(s,null,null),true),q,history(q)));}
    @Test public void traceMarkingBoundaryChecksTheActualEventAndDoesNotCreateAnEdge(){
        var alg=M.compactificationCascades;
        var key=Session107TypedGraph.NODES.get("trace-marking-boundary-s132").algebra;
        var s=state(100);
        var req=request(s,selection(s),candidate(s));
        var blocked=trace(admit(req,true),null,null);
        var a=admit(req,false);
        var q=queue(a);
        var h=history(q);
        var declared=trace(a,q,h);
        Session124EventBridgeAudit.TraceBoundary source=run(alg.admissionTraces(),blocked,key);
        Session124EventBridgeAudit.TraceBoundary comparator=run(alg.admissionTraces(),declared,key);
        assertSame(blocked,source.trace);
        assertEquals(Session124EventBridgeAudit.TraceBoundary.Status.SOURCE_ADMISSION_BLOCKED,source.status);
        assertNull(source.eventAudit);
        assertSame(declared,comparator.trace);
        assertSame(q,comparator.eventAudit.parents.event);
        assertSame(h,comparator.eventAudit.parents.word);
        assertEquals(Session124EventBridgeAudit.TraceBoundary.Status.DECLARED_EVENT_HAS_NO_MARKING_PROJECTION,comparator.status);
        assertTrue(comparator.eventAudit.representedComparatorStep);
        assertFalse(comparator.eventAudit.nativeEventLiftDerived());
        assertTrue(comparator.eventAudit.gaps.contains(Session124EventBridgeAudit.Gap.EVENT_TO_LABEL_ENDPOINT_MARKING_ABSENT));
        assertTrue(comparator.s112Input.contains("LocalAction"));
        assertTrue(comparator.s111Input.contains("SourceInteraction.Result"));
        var twin=queue(a);
        assertNotSame(q,twin);
        assertEquals(q.certificatePayload(),twin.certificatePayload());
        rejects(()->new TriggerCascadeAdmission.TraceInput(a,q,history(twin)));
        rejects(()->new Session124EventBridgeAudit.Request(twin,h,0,null));
        var equal=state(52);
        var disabled=admit(request(equal,selection(equal),candidate(equal)),false);
        Session124EventBridgeAudit.TraceBoundary boundary=run(alg.admissionTraces(),trace(disabled,queue(disabled),null),key);
        assertEquals(Session124EventBridgeAudit.TraceBoundary.Status.NO_EXECUTED_DECLARED_EVENT,boundary.status);
        assertNull(boundary.eventAudit);
    }
    private static TriggerCascadeAdmission forge(TriggerCascadeAdmission a,Map<String,Object> d){Map<?,?> e=(Map<?,?>)a.certificate().get("execution");d.remove("execution");return a.withCertificate(CertifiedResult.executionCertificate(a.withCertificate(d),(String)e.get("input_canonical"),(String)e.get("region")));}
    private static TriggerCascadeAdmission.Trace forge(TriggerCascadeAdmission.Trace a,Map<String,Object> d){Map<?,?> e=(Map<?,?>)a.certificate().get("execution");d.remove("execution");return a.withCertificate(CertifiedResult.executionCertificate(a.withCertificate(d),(String)e.get("input_canonical"),(String)e.get("region")));}
    @Test public void rehashedAdmissionAndTraceForgeriesReject(){ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s),candidate(s)),false);Map<String,Object> d=new LinkedHashMap<>(a.certificate());d.put("selected_axis",0);assertFalse(forge(a,d).valid());d=new LinkedHashMap<>(a.certificate());d.put("native_physical_admission",true);assertFalse(forge(a,d).valid());CascadeState q=queue(a);TriggerCascadeAdmission.Trace t=trace(a,q,history(q));d=new LinkedHashMap<>(t.certificate());d.put("q_event_native",1);assertFalse(forge(t,d).valid());d=new LinkedHashMap<>(t.certificate());d.put("admission_parent_hash",CertifiedResult.sha256("replacement"));assertFalse(forge(t,d).valid());}
    @Test public void serializationRetainsActualParentSharingAndPublicRegistration()throws Exception{ConstrainedEvolutionSystem s=state(100);TriggerCascadeAdmission a=admit(request(s,selection(s),candidate(s)),false);CascadeState q=queue(a);TriggerCascadeAdmission.TraceInput in=new TriggerCascadeAdmission.TraceInput(a,q,history(q));java.io.ByteArrayOutputStream bytes=new java.io.ByteArrayOutputStream();try(java.io.ObjectOutputStream o=new java.io.ObjectOutputStream(bytes)){o.writeObject(in);}TriggerCascadeAdmission.TraceInput copy;try(java.io.ObjectInputStream o=new java.io.ObjectInputStream(new java.io.ByteArrayInputStream(bytes.toByteArray()))){copy=(TriggerCascadeAdmission.TraceInput)o.readObject();}assertTrue(copy.isValid());assertTrue(run(M.compactificationCascades.admissionTraceInputs(),copy,TriggerCascadeAdmission.TRACE) instanceof TriggerCascadeAdmission.Trace);assertNotNull(M.compactificationCascades.admissionInputs().getTransferOperation(TriggerCascadeAdmission.SOURCE));assertNotNull(M.compactificationCascades.admissions().getTransferOperation(TriggerCascadeAdmission.STEP));}
}
