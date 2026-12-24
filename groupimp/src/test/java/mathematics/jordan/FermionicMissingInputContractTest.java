package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalVector;
import mathematics.topology.*;
import mathematics.topology.S100Results.*;
import java.util.*;
import java.nio.file.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Targeted missing-input contracts, not positive native fermion constructions. */
public class FermionicMissingInputContractTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static FermionicRealizationResult nativeCached;
    @SuppressWarnings("unchecked") private static Map<String,Object> map(Object x){return (Map<String,Object>)x;}
    private static Object mutable(Object x){if(x instanceof Map){Map<String,Object> y=new LinkedHashMap<>();for(Map.Entry<String,Object> e:map(x).entrySet())y.put(e.getKey(),mutable(e.getValue()));return y;}if(x instanceof List){List<Object> y=new ArrayList<>();for(Object e:(List<?>)x)y.add(mutable(e));return y;}return x;}
    private static SpinIndexResult jgd(){return (SpinIndexResult)M.flow(M.finiteVectors,Collections.singletonList(new RationalVector())).performAlgebraTransfer("FiniteDiracModuli(Q(i)).jgammad-constructor-input").collectAlgebraItems().get(0).getResult();}
    private static synchronized FermionicRealizationResult nativeResult(){if(nativeCached==null)nativeCached=(FermionicRealizationResult)M.flow(M.localCarrierDescent,Collections.singletonList(LocalCarrierDescentTheory.atlas())).performAlgebraTransfer("p7-native-fermionic-audit").collectAlgebraItems().get(0).getResult();return nativeCached;}
    private static SpinIndexResult rebound(SpinIndexResult r,Map<String,Object> c){Map<String,Object> e=map(r.certificate().get("execution"));c.remove("execution");SpinIndexResult p=new SpinIndexResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses());return new SpinIndexResult(p.operation(),p.provenance(),p.status(),p.assumptions(),p.sourceQuotes(),CertifiedResult.executionCertificate(p,(String)e.get("input_canonical"),(String)e.get("region")),p.hypotheses());}
    private static FermionicRealizationResult rebound(FermionicRealizationResult r,Map<String,Object> c){Map<String,Object> e=map(r.certificate().get("execution"));c.remove("execution");FermionicRealizationResult p=new FermionicRealizationResult(r.operation(),r.provenance(),r.status(),r.assumptions(),r.sourceQuotes(),c,r.hypotheses(),r.nativeA3Parent(),r.referenceParent());return new FermionicRealizationResult(p.operation(),p.provenance(),p.status(),p.assumptions(),p.sourceQuotes(),CertifiedResult.executionCertificate(p,(String)e.get("input_canonical"),(String)e.get("region")),p.hypotheses(),r.nativeA3Parent(),r.referenceParent());}
    @Test public void legacyStatusAndExplicitDiracInputTerminalCoexist()throws Exception{
        SpinIndexResult r=jgd();assertTrue(r.valid());assertTrue(r.status().startsWith("NOT_APPLICABLE[J / gamma / D constructor input absent"));assertEquals("DIRAC_NOT_DERIVED",r.s("dirac_terminal"));Map<String,Object> a=map(r.certificate().get("dirac_input_audit"));assertEquals(Arrays.asList("actual_fermionic_carrier","spacetime_spin_action","compatible_connection","operator_domain"),a.get("required_inputs"));assertEquals(a.get("required_inputs"),a.get("missing_inputs"));for(Object v:map(a.get("supplied_native_inputs")).values())assertNull(v);assertEquals(Boolean.FALSE,a.get("positive_native_verifier_implemented"));assertEquals(Boolean.FALSE,a.get("positive_native_construction"));assertThrows(UnsupportedOperationException.class,()->map(a.get("supplied_native_inputs")).put("operator_domain","invented"));
        Path folder=Paths.get("target/session101-b7-fermionic");Files.createDirectories(folder);Files.write(folder.resolve("jgd-input.json"),r.json().getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }
    @Test public void reboundDiracInputClaimsCannotSupplyMissingPhysics(){
        SpinIndexResult r=jgd();for(String key:Arrays.asList("terminal","missing_inputs","positive_native_construction","positive_native_verifier_implemented","supplied_native_inputs")){Map<String,Object> c=map(mutable(r.certificate()));Map<String,Object> a=map(c.get("dirac_input_audit"));if(key.equals("supplied_native_inputs"))map(a.get(key)).put("actual_fermionic_carrier","dimension 32 is not a physical module");else a.put(key,key.equals("terminal")?"DIRAC_NATIVE":key.equals("missing_inputs")?Collections.emptyList():Boolean.TRUE);SpinIndexResult bad=rebound(r,c);assertTrue(bad.executionValid());assertFalse(key,bad.valid());}Map<String,Object> c=map(mutable(r.certificate()));c.remove("dirac_input_audit");assertFalse(rebound(r,c).valid());
    }
    @Test public void nativeAuditKeepsTwelveSeparateBlockedInputRecords()throws Exception{
        FermionicRealizationResult r=nativeResult();assertTrue(r.valid());assertNotNull(r.nativeA3Parent());assertNotNull(r.referenceParent());assertEquals("DIRAC_NOT_DERIVED",r.s("dirac_terminal"));Map<String,Object> rows=map(r.certificate().get("native_extension_input_audits"));assertEquals(12,rows.size());assertEquals(map(r.certificate().get("independent_extensions")).keySet(),rows.keySet());Set<Object> terminals=new HashSet<>();for(Object row:rows.values()){Map<String,Object> a=map(row);terminals.add(a.get("terminal"));assertEquals(a.get("required_inputs"),a.get("missing_inputs"));assertEquals(Boolean.FALSE,a.get("positive_native_construction"));assertEquals(Boolean.FALSE,a.get("positive_native_verifier_implemented"));for(Object input:map(a.get("supplied_native_inputs")).values())assertNull(input);}assertEquals(12,terminals.size());assertThrows(UnsupportedOperationException.class,()->rows.clear());String h=r.resultHash();assertTrue(r.valid());assertEquals(h,r.resultHash());
        Path folder=Paths.get("target/session101-b7-fermionic");Files.createDirectories(folder);Files.write(folder.resolve("native-route.json"),r.json().getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }
    @Test public void reboundNativeExtensionPromotionOrErasedPrerequisitesReject(){
        FermionicRealizationResult r=nativeResult();for(String name:map(r.certificate().get("native_extension_input_audits")).keySet())for(String field:Arrays.asList("terminal","missing_inputs")){Map<String,Object> c=map(mutable(r.certificate()));map(map(c.get("native_extension_input_audits")).get(name)).put(field,field.equals("terminal")?"NATIVE":Collections.emptyList());FermionicRealizationResult bad=rebound(r,c);assertTrue(bad.executionValid());assertFalse(name+"/"+field,bad.valid());}Map<String,Object> c=map(mutable(r.certificate()));map(c.get("native_extension_input_audits")).remove("grading_gamma");assertFalse(rebound(r,c).valid());
    }
}
