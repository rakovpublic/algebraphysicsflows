package mathematics.jordan;

import mathematics.numbers.*;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Coefficientwise controls for the existing registered comparison's supporting expansion. */
public class P7IntertwinerFamilyIdealTest {
    private static Session94Field field(){return new Session94Field(Collections.emptyList());}
    private static RationalComplex[][][] diagonal(Session94Field k){RationalComplex[][][] a=k.zeroM(5,5);for(int i=0;i<5;i++)a[i][i]=k.of(Qi.of(Rational.of(i+1)));return a;}
    private static Map<String,String> terms(Object source){Map<String,String> out=new TreeMap<>();for(Object o:(List<?>)source){List<?> term=(List<?>)o;List<?> masks=(List<?>)term.get(1);assertEquals(1,masks.size());List<?> z=(List<?>)masks.get(0);assertEquals("0",z.get(1));assertNull("duplicate monomial",out.put(Arrays.toString((int[])term.get(0)),String.valueOf(z.get(0))));}return out;}
    private static void expected(Map<String,String> p,int i,int j,int t0,int t1,int coefficient){if(coefficient==0)return;int[] e=new int[12];e[i]++;e[j]++;e[10]=t0;e[11]=t1;p.put(Arrays.toString(e),Integer.toString(coefficient));}
    @Test public void scalarFamilyHasNoSpuriousFixedPlaneEquations(){Session94Field k=field();Map<String,Object> r=LocalCarrierDescentTheory.parameterizedInvariantIdeal(k,Collections.singletonList(k.idM(5)),4096);assertEquals(Boolean.TRUE,r.get("closed_equations_complete"));assertTrue(((List<?>)r.get("parameterized_invariance_ideal_generators")).isEmpty());assertEquals(5,((List<?>)r.get("plucker_ideal_generators")).size());assertEquals(0,r.get("active_invariance_terms"));assertEquals(Boolean.FALSE,r.get("saturation_computed"));}
    @Test public void diagonalPencilMatchesEverySymbolicCoefficientNotSampledValues(){
        Session94Field k=field();Map<String,Object> r=LocalCarrierDescentTheory.parameterizedInvariantIdeal(k,Arrays.asList(k.idM(5),diagonal(k)),4096);assertEquals(Boolean.TRUE,r.get("closed_equations_complete"));
        List<int[]> pairs=Session94Connection.subsets(5,2);Map<String,Map<String,String>> actual=new TreeMap<>();
        for(Object item:(List<?>)r.get("parameterized_invariance_ideal_generators")){Map<?,?> row=(Map<?,?>)item;actual.put(Arrays.toString((int[])row.get("row_pair")),terms(row.get("terms")));}
        Map<String,Map<String,String>> wanted=new TreeMap<>();for(int i=0;i<10;i++)for(int j=i+1;j<10;j++){
            int[] a=pairs.get(i),b=pairs.get(j);Map<String,String> p=new TreeMap<>();expected(p,i,j,1,1,a[0]+a[1]-b[0]-b[1]);expected(p,i,j,0,2,(a[0]+1)*(a[1]+1)-(b[0]+1)*(b[1]+1));if(!p.isEmpty())wanted.put(Arrays.toString(new int[]{i,j}),p);
        }assertEquals(wanted,actual);
    }
    @Test public void termCapRetainsOnlyLabelledPartialAccumulators(){Session94Field k=field();Map<String,Object> r=LocalCarrierDescentTheory.parameterizedInvariantIdeal(k,Arrays.asList(k.idM(5),diagonal(k)),1);assertEquals("RESOURCE_LIMIT_NOT_OBSTRUCTION",r.get("status"));assertEquals(Boolean.FALSE,r.get("closed_equations_complete"));assertTrue(((List<?>)r.get("parameterized_invariance_ideal_generators")).isEmpty());assertFalse(((List<?>)r.get("partial_polynomial_accumulators")).isEmpty());assertNotNull(r.get("frontier"));assertEquals(1,r.get("active_invariance_terms"));assertEquals(Boolean.FALSE,r.get("variety_decomposition_computed"));}
    @Test public void inputScalarCapIsNotAnEmptyVarietyVerdict(){Session94Field k=field();RationalComplex[][][] a=k.scaleM(k.idM(5),k.of(Qi.of(Rational.of(BigInteger.ONE.shiftLeft(4096)))));Map<String,Object> r=LocalCarrierDescentTheory.parameterizedInvariantIdeal(k,Collections.singletonList(a),4096);assertEquals("RESOURCE_LIMIT_NOT_OBSTRUCTION",r.get("status"));assertEquals(Boolean.FALSE,r.get("closed_equations_complete"));assertTrue(((List<?>)r.get("parameterized_invariance_ideal_generators")).isEmpty());assertTrue(((Map<?,?>)r.get("frontier")).get("reason").toString().contains("bit cap"));}
    @Test public void wrongCarrierAndUnpreregisteredCapReject(){Session94Field k=field();for(int cap:new int[]{0,4097})try{LocalCarrierDescentTheory.parameterizedInvariantIdeal(k,Collections.singletonList(k.idM(5)),cap);fail("cap");}catch(IllegalArgumentException expected){}try{LocalCarrierDescentTheory.parameterizedInvariantIdeal(k,Collections.singletonList(k.idM(2)),4096);fail("wrong carrier");}catch(IllegalArgumentException expected){}}
}
