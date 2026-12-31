package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.numbers.Rational;
import mathematics.calculus.MultivariatePolynomial;
import mathematics.linear.RationalVector;
import mathematics.topology.*;
import mathematics.topology.ObservableIdentifiabilityCertificate.*;
import mathematics.topology.S100Results.*;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.linear.SymmetricTensorSelection.*;
import static mathematics.topology.ObservableIdentifiabilityCertificate.*;

/** Focused S102 exact controls and actual registered public MathTool vertical slices.
 * Authored before the final gate; fixtures never assert positive native physics.
 */
public class Session102MechanismTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static P7CoverRefinement.Result refinement;
    private static ConstrainedEvolutionSystem state;
    private static Rational q(long x){return Rational.of(x);}
    private static Rational[] v(long... x){Rational[] r=new Rational[x.length];for(int i=0;i<x.length;i++)r[i]=q(x[i]);return r;}
    private static Rational[][] a(long[]... x){Rational[][] r=new Rational[x.length][];for(int i=0;i<x.length;i++)r[i]=v(x[i]);return r;}
    @SuppressWarnings("unchecked")private static <I,O> O run(Algebra<I> carrier,I input,String op){return (O)M.flow(carrier,Collections.singletonList(input)).performAlgebraTransfer(op).collectAlgebraItems().get(0).getResult();}
    private static void rejects(Runnable r){try{r.run();fail("invalid input admitted");}catch(RuntimeException expected){assertNotNull(expected);}}
    private static void emit(String name,CertifiedResult r)throws Exception{assertTrue(name,r.valid());String out=System.getProperty("s102.output");if(out!=null){Path p=Paths.get(out);Files.createDirectories(p);Files.write(p.resolve(name+".json"),r.json().getBytes(StandardCharsets.UTF_8));}}
    private static Balance balance(Rational[][] a,Rational[] b,Domain d){List<String>s=new ArrayList<>();for(int i=0;i<a.length;i++)s.add("DECLARED finite comparator row "+i);return run(M.nativeLocalDynamics.balanceInputs(),new BalanceInput("R",a,b,s,"declared tangent coordinates","Finite affine comparator only",d),BALANCE);}
    private static ObservableIdentifiabilityCertificate observable(Balance b,Rational[] c){return run(M.nativeLocalDynamics.observableInputs(),new Request(b,c,"Declared observable differential;not native closure"),OP);}
    private static synchronized ConstrainedEvolutionSystem state(){if(state==null)state=run(M.finiteVectors.algebra(),new RationalVector(v(2,5,1,1,1,3,1)),"CCDRFinitePath.fold-event-system");return state;}
    private static ObservableIdentifiabilityCertificate chi(){Balance b=run(M.nativeLocalDynamics.balanceInputs(),BalanceInput.sourceEnergyProjection(state().name),BALANCE);return observable(b,chiCovector(q(1),q(1),q(1)));}
    private static SourceMechanismCertificate mechanism(boolean reset){SourceMechanismCertificate.Request r=new SourceMechanismCertificate.Request(state(),chi(),reset(ResetDifferentialInput.absent(state().name)));return run(M.nativeLocalDynamics.mechanismInputs(),r,reset?SourceMechanismCertificate.RESET:SourceMechanismCertificate.OP);}
    private static ResetDifferentialCertificate reset(ResetDifferentialInput r){return run(M.nativeResetDifferentials.inputs(),r,"NativeResetDifferential.differentiate");}
    private static synchronized P7CoverRefinement.Result refinement(){if(refinement==null){int[] l=new int[16],r=new int[16];Arrays.fill(l,2);Arrays.fill(r,3);refinement=run(M.localCarrierDescent.refinementRequests(),new P7CoverRefinement.Request(LocalCarrierDescentTheory.atlas(),l,r),P7CoverRefinement.OP);}return refinement;}
    @Test public void consistentRankDeficientObservableHasExactMultiplier()throws Exception{Balance b=balance(a(new long[]{1,1},new long[]{2,2}),v(3,6),Domain.AFFINE);ObservableIdentifiabilityCertificate r=observable(b,v(2,2));assertEquals("AFFINE_NONEMPTY",b.status());assertEquals(1,b.i("rank_A"));assertEquals("POINTWISE_IDENTIFIABLE",r.status());assertEquals(q(6),r.q("derivative"));assertFalse(r.z("autonomous_observable_equation"));emit("identified",r);}
    @Test public void kernelWitnessHasOppositeAdmissiblePointwiseDerivatives()throws Exception{ObservableIdentifiabilityCertificate r=observable(balance(a(new long[]{1,0}),v(2),Domain.AFFINE),v(0,1));assertEquals("POINTWISE_NON_IDENTIFIABLE",r.status());assertTrue(r.q("derivative_plus").multiply(r.q("derivative_minus")).signum()<0);assertFalse(r.z("trajectory_nonidentifiability_proved"));emit("nonidentified",r);}
    @Test public void inconsistentSystemNeverEntersIdentifiabilityTheorem()throws Exception{ObservableIdentifiabilityCertificate r=observable(balance(a(new long[]{1,0},new long[]{1,0}),v(0,1),Domain.AFFINE),v(1,0));assertEquals("AFFINE_INCONSISTENT",r.status());assertFalse(r.z("identifiability_applied"));assertFalse(r.has("lambda"));emit("inconsistent",r);}
    @Test public void noBalancesCanIdentifyOnlyZeroCovector(){ObservableIdentifiabilityCertificate r=observable(balance(a(new long[]{0,0}),v(0),Domain.AFFINE),v(0,0));assertEquals("POINTWISE_IDENTIFIABLE",r.status());assertEquals(q(0),r.q("derivative"));assertEquals("POINTWISE_NON_IDENTIFIABLE",observable(balance(a(new long[]{0,0}),v(0),Domain.AFFINE),v(1,0)).status());}
    @Test public void inequalityAndNonlinearDirectionsDoNotUseAffineIff()throws Exception{ObservableIdentifiabilityCertificate r=observable(balance(a(new long[]{1,0}),v(0),Domain.INEQUALITY_OR_NONLINEAR_UNCHARACTERIZED),v(1,0));assertEquals("ADMISSIBLE_DIRECTIONS_NOT_CHARACTERIZED",r.status());assertFalse(r.z("identifiability_applied"));emit("nonlinear-frontier",r);}
    @Test public void rehashedMultiplierWitnessAndBalanceForgeriesFail(){ObservableIdentifiabilityCertificate r=observable(balance(a(new long[]{1,0}),v(2),Domain.AFFINE),v(1,0));Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put("derivative",q(7));assertFalse(r.withCertificate(c).valid());c=new LinkedHashMap<>(r.certificate());c.put("parent_hash",CertifiedResult.sha256("other parent"));assertFalse(r.withCertificate(c).valid());Balance b=balance(a(new long[]{1}),v(2),Domain.AFFINE);c=new LinkedHashMap<>(b.certificate());c.put("rank_A",0);assertFalse(b.withCertificate(c).valid());}
    @Test public void malformedDomainsAndOversizedExactInputsReject(){rejects(()->balance(a(new long[]{1,0},new long[]{1}),v(0,0),Domain.AFFINE));rejects(()->balance(a(new long[]{1}),v(0,1),Domain.AFFINE));rejects(()->new Request(balance(a(new long[]{1}),v(0),Domain.AFFINE),v(1,2),"c"));rejects(()->chiCovector(q(1),q(1),q(0)));}
    @Test public void energySourceRowDoesNotDetermineChi()throws Exception{ObservableIdentifiabilityCertificate r=chi();assertEquals("POINTWISE_NON_IDENTIFIABLE",r.status());emit("chi-energy",r);SourceMechanismCertificate cut=mechanism(false);assertFalse(cut.z("source_energy_is_entropy"));assertTrue(cut.s("moving_domain_content").contains("v_boundary"));assertFalse(cut.z("static_functional_is_kinetic_law"));emit("source-trigger-selection",cut);}
    @Test public void variableGAndMovingAreaTermsAreNotDropped(){Rational[] c=chiCovector(q(2),q(3),q(4));assertArrayEquals(new Rational[]{q(3),q(2),Rational.of(-3,2),q(0),q(0)},c);assertEquals(Rational.of(7,2),dot(c,v(1,1,1,0,0)));}
    @Test public void firstHitBoundRequiresEveryTrajectoryHypothesis()throws Exception{ObservableIdentifiabilityCertificate p=chi();SourceMechanismCertificate.FirstHit good=run(M.nativeLocalDynamics.hitInputs(),new SourceMechanismCertificate.HitRequest(Rational.of(1,2),Rational.of(1,4),EnumSet.allOf(SourceMechanismCertificate.HitHypothesis.class),p),SourceMechanismCertificate.FirstHit.OP);assertEquals(q(2),good.q("time_bound"));assertFalse(good.z("native_first_hit"));emit("first-hit-conditional",good);
        for(SourceMechanismCertificate.HitHypothesis h:SourceMechanismCertificate.HitHypothesis.values()){EnumSet<SourceMechanismCertificate.HitHypothesis> set=EnumSet.allOf(SourceMechanismCertificate.HitHypothesis.class);set.remove(h);SourceMechanismCertificate.FirstHit bad=run(M.nativeLocalDynamics.hitInputs(),new SourceMechanismCertificate.HitRequest(q(0),q(1),set,p),SourceMechanismCertificate.FirstHit.OP);assertEquals("FIRST_HIT_PREMISES_MISSING",bad.status());assertNull(bad.certificate().get("time_bound"));}rejects(()->new SourceMechanismCertificate.HitRequest(q(1),q(1),EnumSet.allOf(SourceMechanismCertificate.HitHypothesis.class),p));}
    @Test public void sourceOccupancyAbsenceReachesOlderSelectorWithoutGeometryFallback()throws Exception{SourceMechanismCertificate r=mechanism(false);assertEquals("OCCUPANCY_FUNCTIONAL_NOT_COMPUTABLE",r.status());assertNull(FoldEventTheory.sourceLeastOccupancy(state(),r));assertFalse(r.z("geometric_substitution_permitted"));assertNull(r.certificate().get("minimizing_axes"));assertEquals(-1,FoldEventTheory.select(CascadeRecurrence.Selection.LEAST_OCCUPANCY,state(),null,0)[0]);}
    @Test public void carrierInventoryDistinguishesFixtureFieldsFromNativeProducers() {
        ConstrainedEvolutionSystem s = state();
        SourceMechanismCertificate.Request input = new SourceMechanismCertificate.Request(s, null, null);
        for (String op : new String[]{SourceMechanismCertificate.OP, SourceMechanismCertificate.RESET}) {
            SourceMechanismCertificate cut = run(M.nativeLocalDynamics.mechanismInputs(), input, op);
            java.util.Map<String, Object> facts = cut.sourceCarrierInventory();
            assertTrue(cut.valid());
            assertTrue(cut.forState(s));
            assertFalse(cut.forState(FoldEventTheory.ccdrI3(s.d, s.basePoint, Rational.ONE)));
            assertEquals(s.variables, facts.get("state_variables"));
            assertTrue(facts.get("scalar_saturation_part").toString().startsWith("FIXTURE:"));
            assertTrue(facts.get("state_evolution_part").toString().startsWith("ABSENT["));
            assertEquals("NONE", facts.get("state_time_form"));
            assertEquals(false, facts.get("state_vector_field_present"));
            assertEquals(false, facts.get("balance_clock_conversion_admitted"));
            assertEquals(s.d - 1, facts.get("reset_candidate_count"));
            assertEquals(false, facts.get("native_reset_spatial_jacobian_present"));
            assertNull(facts.get("content_transport_slot"));
            assertEquals(0, facts.get("stage_content_transport_pair_count"));
            assertEquals(false, facts.get("local_entropy_balance_admitted"));
            assertEquals(false, facts.get("state_to_balance_projection_admitted"));
            assertEquals(false, facts.get("physical_leaf_admitted"));
            assertEquals("Q99-3.7.2a", facts.get("occupancy_source_quote"));
            assertEquals("rho_matter", facts.get("occupancy_quoted_density"));
            assertEquals("rho_entropy", facts.get("legacy_occupancy_rendering_density"));
            assertEquals(false, facts.get("matter_to_entropy_identification_admitted"));
        }
    }
    @Test public void declaredClockAndStageTransportDoNotSupplyLocalBalance() {
        ConstrainedEvolutionSystem s = state();
        ConstrainedEvolutionSystem.Part declared = new ConstrainedEvolutionSystem.Part(DerivationProvenance.DECLARED, "comparator");
        MultivariatePolynomial zero = MultivariatePolynomial.constant(s.nvars() + 1, Rational.ZERO);
        MultivariatePolynomial[] field = new MultivariatePolynomial[s.nvars()];
        Arrays.fill(field, zero);
        ConstrainedEvolutionSystem comparison = ConstrainedEvolutionSystem.builder(s.name, s.d, s.m, s.variables)
            .family(s.family).spatial(s.extents, null, s.scalarRates, s.spatial)
            .field(field, MultivariatePolynomial.constant(s.nvars() + 1, Rational.ONE),
                ConstrainedEvolutionSystem.TimeForm.PROPER_TIME_NONAUTONOMOUS, declared)
            .metric(null, s.metricPart, null).chi(s.chiNum, s.chiDen, s.chiPart)
            .directional(null, s.directionalPart).qSource(s.qSource, s.qSourcePart)
            .relaxation(s.relaxationPart).base(s.basePoint).contentTransport(v(0, 1), declared).build();
        SourceMechanismCertificate cut = run(M.nativeLocalDynamics.mechanismInputs(),
            new SourceMechanismCertificate.Request(comparison, null, null), SourceMechanismCertificate.OP);
        Map<String, Object> facts = cut.sourceCarrierInventory();
        assertTrue(cut.valid());
        assertTrue(cut.forState(comparison));
        assertFalse(cut.forState(s));
        assertEquals(true, facts.get("state_vector_field_present"));
        assertEquals("PROPER_TIME_NONAUTONOMOUS", facts.get("state_time_form"));
        assertEquals(1, facts.get("stage_content_transport_pair_count"));
        assertEquals(false, facts.get("balance_clock_conversion_admitted"));
        assertEquals(false, facts.get("local_entropy_balance_admitted"));
        assertFalse(cut.nativeEvent());
    }
    @Test public void totalEntropyRateDoesNotIdentifySubwindowRate() {
        // Declared two-window rates, scaled by 8: (1,3) and (3,1) share total 4.
        Balance b = balance(a(new long[]{1,1}), v(4), Domain.AFFINE);
        assertEquals(q(4), observable(b,v(1,1)).q("derivative"));
        assertEquals("POINTWISE_NON_IDENTIFIABLE", observable(b,v(1,0)).status());
        assertEquals("POINTWISE_NON_IDENTIFIABLE", observable(b,v(0,1)).status());
    }
    @Test public void sourceParentRegionRebindingRejects(){ObservableIdentifiabilityCertificate alien=observable(balance(a(new long[]{1}),v(0),Domain.AFFINE),v(1));rejects(()->new SourceMechanismCertificate.Request(state(),alien,null));rejects(()->new SourceMechanismCertificate.Request(state(),chi(),reset(ResetDifferentialInput.absent("alien"))));}
    @Test public void leastOccupancyTiesAndIsoperimetricDisagreementRemainSeparate()throws Exception{SelectionRuleComparison r=OccupancySelectionTheory.compare("S102.declared-ordinary-moment",OccupancySelectionTheory.uniformBox(v(1,1,1,3)));assertTrue(r.valid());assertEquals(Arrays.asList(0,1,2),r.certificate().get("selected_axes"));assertFalse(r.z("all_rules_agree"));assertFalse(r.z("geometric_override_adopted"));emit("ordinary-moment-comparator",r);}
    @Test public void generalBlockSpatialKernelIgnoresAuxiliaryTopRight()throws Exception{List<Object> raw=new ArrayList<>();for(int aux:new int[]{-2,0,3})for(int coupling:new int[]{0,1}){Rational[][] j=a(new long[]{0,0,aux},new long[]{0,1,2},new long[]{coupling,0,4}),i=a(new long[]{1,0},new long[]{0,1},new long[]{0,0});ResetDifferentialCertificate r=reset(ResetDifferentialInput.linear("R",j,i));assertEquals(Integer.valueOf(coupling==0?1:0),r.spatialNullity);Map<String,Object> row=new LinkedHashMap<>();row.put("J",j);row.put("I",i);row.put("q_diff",r.spatialNullity);row.put("q_fullJac",r.fullNullity);raw.add(row);}String out=System.getProperty("s102.output");if(out!=null){Files.createDirectories(Paths.get(out));StringBuilder b=new StringBuilder("[");for(Object x:raw){Map<?,?> row=(Map<?,?>)x;if(b.length()>1)b.append(',');b.append("{\"J\":").append(matrixJson((Rational[][])row.get("J"))).append(",\"I\":").append(matrixJson((Rational[][])row.get("I"))).append(",\"q_diff\":").append(row.get("q_diff")).append(",\"q_fullJac\":").append(row.get("q_fullJac")).append('}');}Files.write(Paths.get(out,"block-raw.json"),b.append(']').toString().getBytes(StandardCharsets.UTF_8));}}
    private static String matrixJson(Rational[][] m){StringBuilder b=new StringBuilder("[");for(int i=0;i<m.length;i++){if(i>0)b.append(',');b.append('[');for(int j=0;j<m[i].length;j++){if(j>0)b.append(',');b.append('"').append(m[i][j]).append('"');}b.append(']');}return b.append(']').toString();}
    private static CompositeSpatialRankCertificate composite(boolean additive){Rational[][] l=a(new long[]{0,0},new long[]{0,1}),k=additive?a(new long[]{1,0},new long[]{0,0}):l;ResetDifferentialCertificate p=reset(ResetDifferentialInput.linear("R",l,identity(2))),r=reset(ResetDifferentialInput.linear("R",k,identity(2)));return run(M.nativeResetDifferentials.compositeInputs(),new CompositeSpatialRankCertificate.Request(p,r,l),CompositeSpatialRankCertificate.OP);}
    @Test public void twoRankOneStepsNeedNotHaveNetRankTwo()throws Exception{CompositeSpatialRankCertificate r=composite(false);assertEquals(2,r.i("q_eff"));assertEquals(1,r.i("q_net"));assertEquals(0,r.i("intersection_dimension"));assertFalse(r.z("additive"));assertNull(r.certificate().get("elementary_event_count"));emit("nonadditive",r);}
    @Test public void actualImageIntersectionCanProveAdditivity()throws Exception{CompositeSpatialRankCertificate r=composite(true);assertEquals(2,r.i("q_net"));assertEquals(1,r.i("intersection_dimension"));assertTrue(r.z("additive"));emit("additive",r);}
    @Test public void mismatchedLeafAndRehashedCompositeClaimReject(){Rational[][] j=a(new long[]{0,0},new long[]{0,1});ResetDifferentialCertificate p=reset(ResetDifferentialInput.linear("R",j,identity(2)));rejects(()->new CompositeSpatialRankCertificate.Request(p,p,identity(2)));Map<String,Object> c=new LinkedHashMap<>(composite(false).certificate());c.put("q_net",2);assertFalse(composite(false).withCertificate(c).valid());}
    @Test public void qGreaterThanOneComparatorDoesNotBecomeSourceCountermodel()throws Exception{ResetDifferentialCertificate p=reset(ResetDifferentialInput.linear(state().name,a(new long[]{0,0,0},new long[]{0,0,0},new long[]{0,0,1}),identity(3)));assertEquals(Integer.valueOf(2),p.spatialNullity);SourceMechanismCertificate r=run(M.nativeLocalDynamics.mechanismInputs(),new SourceMechanismCertificate.Request(state(),chi(),p),SourceMechanismCertificate.RESET);assertEquals("UNDERDETERMINED",r.s("H1_result"));assertFalse(r.z("source_admissible_q_not_one_witness"));assertNull(r.certificate().get("q_event_native"));emit("h1-reset",r);}
    @Test public void missingCompleteResetDoesNotAcquireNativeRanks()throws Exception{SourceMechanismCertificate r=mechanism(true);assertEquals("NATIVE_COMPLETE_RESET_NOT_DERIVED",r.status());assertNull(r.certificate().get("q_diff"));assertFalse(r.z("FORCED_ONE"));emit("source-reset-absent",r);}
    @Test public void nonlinearFibreRemainsDistinctFromDifferentialKernel(){ResetDifferentialCertificate r=reset(ResetDifferentialInput.square("R",q(0)));assertEquals(Integer.valueOf(1),r.spatialNullity);assertEquals(Integer.valueOf(0),r.spatialFibreDimension);assertFalse(r.constantSpatialRankNearPoint);assertFalse(reset(ResetDifferentialInput.absoluteValue("R",q(0))).differentialDefined);}
    @Test public void bothMetricCompletionsRemainNonEquivalentComparators()throws Exception{Rational[][] u=a(new long[]{1,0,0},new long[]{0,1,0},new long[]{0,0,3}),leaf=a(new long[]{1,0},new long[]{0,1},new long[]{0,0});MetricCompletionComparison.Result r=run(M.nativeResetDifferentials.metricComparisonInputs(),new MetricCompletionComparison.Request(identity(3),u,leaf,null),MetricCompletionComparison.OP);assertTrue(r.z("neither_adopted"));assertEquals(Boolean.FALSE,r.certificate().get("metrics_equal_on_this_supplied_input"));assertNull(r.certificate().get("native_event_rank"));emit("metric-comparison",r);}
    private static CapacityBoundaryCertificate capacity(Rational chi,Rational before,Rational after){ContentTransferCertificate t=run(M.compactificationCascades.transferInputs(),new ContentTransferRequest("R","declared Splus=(1-f)Sminus",before,after),"CascadeHistory.content-transfer");return run(M.compactificationCascades.boundaryInputs(),new CapacityBoundaryCertificate.Request(t,chi,Rational.of(1,3)),CapacityBoundaryCertificate.OP);}
    @Test public void equalityAtArbitraryPrevalueDoesNotForceThresholdOrFire()throws Exception{CapacityBoundaryCertificate r=capacity(Rational.of(1,2),q(3),q(2));assertEquals(Rational.of(1,2),r.q("chi_plus"));assertEquals("BELOW",r.s("threshold_position"));assertFalse(r.z("f_phi_trichotomy_applicable"));assertFalse(r.z("equality_fires_native_event"));emit("capacity-arbitrary",r);r=capacity(q(1),q(3),q(2));assertEquals("BOUNDARY",r.s("threshold_position"));assertFalse(r.z("native_event"));emit("capacity-equality",r);}
    @Test public void fLessThanPhiIsNotUniversalSupersaturation()throws Exception{CapacityBoundaryCertificate r=capacity(Rational.of(1,2),q(3),q(3));assertEquals(Rational.of(3,4),r.q("chi_plus"));assertEquals("BELOW",r.s("threshold_position"));emit("capacity-below",r);}
    @Test public void completeAtlasChartCopyRefinementCannotRepairEmptyLocalLocus()throws Exception{P7CoverRefinement.Result r=refinement();assertEquals(16,r.i("original_complexes"));assertEquals(17,r.i("original_components"));assertEquals(81,r.i("original_occurrences"));assertEquals(486,r.i("refined_occurrences"));assertEquals("15:0",r.s("local_empty_witness"));assertFalse(r.z("positive_Q_A3_admitted"));emit("p7-refinement",r);}
    @Test public void componentDeletionAndRehashedPositiveRefinementReject(){int[] l=new int[16];Arrays.fill(l,1);l[15]=0;rejects(()->new P7CoverRefinement.Request(LocalCarrierDescentTheory.atlas(),l,l));rejects(()->new P7CoverRefinement.Request(LocalCarrierDescentTheory.atlas().without(15),new int[16],new int[16]));Map<String,Object> c=new LinkedHashMap<>(refinement().certificate());c.put("obstruction_removed",true);assertFalse(refinement().withCertificate(c).valid());}
    @Test public void missingPhysicalBridgeConsumesActualParentsAndClosesNoSMArrow()throws Exception{SourceMechanismCertificate p=mechanism(true);PhysicalCarrierBridgeCertificate r=run(M.localCarrierDescent.bridgeInputs(),new PhysicalCarrierBridgeCertificate.Request(refinement(),p),PhysicalCarrierBridgeCertificate.OP);assertEquals("OBSTRUCTION_PERSISTS_UNDER_ADMISSIBLE_REFINEMENT",r.s("refinement_outcome"));assertEquals("DESCENDED_Q_OBJECT_OBSTRUCTED",r.s("Q_branch"));assertFalse(r.z("native_sm_derived"));assertEquals(refinement().resultHash(),r.s("refinement_parent_hash"));emit("physical-bridge",r);Map<String,Object> c=new LinkedHashMap<>(r.certificate());c.put("native_sm_derived",true);assertFalse(r.withCertificate(c).valid());c=new LinkedHashMap<>(r.certificate());c.put("reset_parent_hash",CertifiedResult.sha256("substitute"));assertFalse(r.withCertificate(c).valid());}
    @Test public void canonicalA3AndFermionConsumersRetainSeparatelyTracedParents()throws Exception{LocalCarrierAtlas atlas=LocalCarrierDescentTheory.atlas();QExtensionResult q=(QExtensionResult)M.flow(M.localCarrierDescent,Collections.singletonList(atlas)).performAlgebraTransfer("p7-q-descent-presentation").collectAlgebraItems().get(0).getResult();A3SelectorTheoremResult a3=run(M.localCarrierDescent.descentAuditInputs(),new P7AuditInputs.Descent(atlas,q),P7AuditInputs.A3);assertEquals(q.resultHash(),a3.s("q_parent_hash"));assertEquals("DESCENDED_Q_OBJECT_OBSTRUCTED",a3.s("first_failing_condition"));rejects(()->new P7AuditInputs.Descent(atlas.without(15),q));FermionicRealizationResult ref=run(M.finiteVectors.algebra(),new RationalVector(),"CCDRFinitePath.p7-fermionic-realization");FermionicRealizationResult f=run(M.localCarrierDescent.fermionAuditInputs(),new P7AuditInputs.Fermion(a3,ref),P7AuditInputs.FERMION);assertEquals(a3.resultHash(),f.s("native_a3_parent_hash"));assertEquals("DIRAC_NOT_DERIVED",f.s("dirac_terminal"));emit("canonical-a3",a3);emit("canonical-fermion",f);}
    @Test public void undefinedCoverHasNoDescentRepairProof()throws Exception{P7CoverRefinement.Request r=new P7CoverRefinement.Request(LocalCarrierDescentTheory.atlas(),null,null);assertFalse(r.specified());P7CoverRefinement.Result p=run(M.localCarrierDescent.refinementRequests(),r,P7CoverRefinement.OP);assertEquals("COVER_UNDERDETERMINED",p.status());assertFalse(p.z("refinement_established"));emit("p7-unspecified",p);}
    @Test public void unprovedScanCompletenessAndInductionRejectWithoutExecutingAScan(){Map<String,Object> c=E8KacGradings.base().put("cap_hit",false).map();KacGradingResult r=new KacGradingResult("S102.scan-boundary",DerivationProvenance.CONDITIONAL,"UNEXECUTED_ALGEBRAIC_COMPARATOR",Collections.singletonList("Supplied unexecuted algebraic comparator;no native induction or completeness"),Collections.emptyList(),c,Collections.emptyMap());assertTrue(r.valid());c=new LinkedHashMap<>(c);c.put("scan_exhaustive",true);assertFalse(new KacGradingResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());c.put("scan_exhaustive",false);c.put("native_induction_proved",true);assertFalse(new KacGradingResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses()).valid());}
    @Test public void kkE8ScanAndTypeCompatibilityNeverSupplyPhysicalInputs(){PhysicalCarrierBridgeCertificate r=run(M.localCarrierDescent.bridgeInputs(),new PhysicalCarrierBridgeCertificate.Request(refinement(),mechanism(true)),PhysicalCarrierBridgeCertificate.OP);assertFalse(r.z("native_E8_induction"));assertFalse(r.z("SCAN_is_general_proof"));assertFalse(r.z("type_compatibility_is_physical_bridge"));assertFalse(r.z("finite_real_triple_is_spacetime_constructor"));CapacityRatioResult kk=CompactificationCascadeTheory.capacityRatio("S102.conditionalKK",v(1,2,3),0,0);assertTrue(kk.valid());assertEquals(DerivationProvenance.SOURCE_CONDITIONAL,kk.provenance());assertFalse(kk.z("kk_closes_missing_compactification"));}
}
