package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.Assert.*;

/** Session 54 (T1271-T1300): mathematical revision and consistency audit of the P1 CDT-DA/O record. Regression tests for the corrected claims: semantics of the
 * historical 16-state span (T1276), scalar-field quantifiers of the bridge NO_GO (T1277), general exact intersection of matrix subspaces (T1278), the all-orders
 * orientation-odd invariant theorem behind OP20 (T1284), the Higgs spectral potential on the complete self-adjoint fluctuation space (T1295), the audited P1 DAG
 * against the canonical machine-readable status record (T1298) and the freshness of the operator fixture used by the independent Python controls (T1283). All
 * operations are reached through the registered typed flows of {@link DAOModuleFlow}. */
public class Task1271PlusSession54Test {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalVector q(long... a){Rational[] x=new Rational[a.length]; for(int k=0;k<a.length;k++) x[k]=Rational.of(a[k]); return new RationalVector(x);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static Rational p(String s){ String[] t=s.split("/"); return t.length==1?new Rational(new java.math.BigInteger(t[0]),java.math.BigInteger.ONE):new Rational(new java.math.BigInteger(t[0]),new java.math.BigInteger(t[1])); }
    static void rowS(RationalMatrix c,int r,String... values){
        for(int j=0;j<values.length;j++) if(!values[j].equals("*")&&!c.get(r,j).equals(p(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int a=0;a<c.rows();a++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(a,j)).append(' ');} return b.toString();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static final Rational A34=r(3,4), F5=i(5);

    @Test public void t1276HistoricalSpanSemantics(){
        RationalMatrix c=get(DAOModuleFlow.historicalSpanSemantics(M,q(0)));
        rowS(c,0,"16","1","56","64","8","1","0","32");      // inside A e, not a left ideal: closure 56 -> 64, 8 of 64 left multiplications preserve it
        rowS(c,1,"0","0","0","1","1","1","1","1");          // meets W_p, W_+, W_- in 0; invariant under colour, L_iC, one quaternion unit, L_l; dictionary charges
        rejects(() -> get(DAOModuleFlow.historicalSpanSemantics(M,q(1))));
    }
    @Test public void t1277BridgeScalarFieldQuantifiers(){
        int[] cls={0,2,3,3,2};
        for(int k=1;k<=4;k++) for(long d:new long[]{1,2,3,5,6,-1,-2,-3}) {
            RationalMatrix c=get(DAOModuleFlow.bridgeScalarFieldAudit(M,q(i(k),A34,i(d))));
            rowS(c,0,""+k,"3/4",""+d,"*","*","1",""+cls[k],""+cls[k]);
            boolean coexist=d==cls[k];
            rowS(c,1,"1",coexist?"1":"0",coexist?"1":"0",coexist?"0":"1",coexist?"1":"0","1","1","1");   // NO_GO persists exactly unless K = Q(sqrt c); void over R
            rowS(c,2,"3/4","1","1",""+cls[k],(k==1||k==4)?"-3/8":"-7/12","0","0","0");
        }
        // the Q statement for many rational alpha: D (-gamma) has class 2 / 3 and never both squares over Q
        for(long nu=1;nu<=12;nu++) for(long de=1;de<=5;de++) for(int k=1;k<=4;k++) {
            RationalMatrix c=get(DAOModuleFlow.bridgeScalarFieldAudit(M,q(i(k),r(nu,de),i(1))));
            assertEquals(i(cls[k]),c.get(0,7)); assertEquals(Rational.ZERO,c.get(1,2)); assertEquals(Rational.ONE,c.get(1,6)); }
        rejects(() -> get(DAOModuleFlow.bridgeScalarFieldAudit(M,q(i(1),A34,i(4)))));     // not squarefree
        rejects(() -> get(DAOModuleFlow.bridgeScalarFieldAudit(M,q(i(1),i(0),i(1)))));    // alpha > 0
        rejects(() -> get(DAOModuleFlow.bridgeScalarFieldAudit(M,q(i(1),A34,r(1,2)))));   // d integer
        rejects(() -> get(DAOModuleFlow.bridgeScalarFieldAudit(M,q(i(5),A34,i(1)))));
    }
    static RationalMatrix rnd(Random g,int n){ Rational[][] a=new Rational[n][n]; for(int x=0;x<n;x++) for(int y=0;y<n;y++) a[x][y]=Rational.of(g.nextInt(7)-3,1+g.nextInt(3)); return new RationalMatrix(a); }
    static RationalMatrix comb(Random g,List<RationalMatrix> b){ RationalMatrix x=b.get(0).scale(Rational.of(g.nextInt(5)-2)); for(int k=1;k<b.size();k++) x=x.add(b.get(k).scale(Rational.of(g.nextInt(5)-2,1+g.nextInt(2)))); return x; }
    /** T1278: general exact intersections, checked against the Grassmann identity dim(U cap V) = dim U + dim V - dim(U + V), membership and independence. */
    @Test public void t1278IntersectionGeneralExact(){
        Random g=new Random(54);
        for(int trial=0;trial<40;trial++) {
            int n=2+g.nextInt(2), c=g.nextInt(3), a=g.nextInt(3), b=g.nextInt(3);
            List<RationalMatrix> common=new ArrayList<>(), U=new ArrayList<>(), V=new ArrayList<>();
            for(int t=0;t<c;t++) common.add(rnd(g,n));
            U.addAll(common); for(int t=0;t<a;t++) U.add(rnd(g,n)); V.addAll(common); for(int t=0;t<b;t++) V.add(rnd(g,n));
            if(U.isEmpty()||V.isEmpty()) { assertTrue(DAOIntrinsicChargeSpace.intersect(U,V).isEmpty()); continue; }
            // re-express V by random combinations (different basis) and append a dependent vector to U
            List<RationalMatrix> V2=new ArrayList<>(); for(int t=0;t<V.size();t++) V2.add(comb(g,V)); V2.addAll(V);
            List<RationalMatrix> U2=new ArrayList<>(U); U2.add(comb(g,U)); Collections.shuffle(U2,g);
            List<RationalMatrix> X=DAOIntrinsicChargeSpace.intersect(U2,V2);
            List<RationalMatrix> sum=new ArrayList<>(U2); sum.addAll(V2);
            int expected=DAOIntrinsicChargeSpace.spanRank(U2)+DAOIntrinsicChargeSpace.spanRank(V2)-DAOIntrinsicChargeSpace.spanRank(sum);
            assertEquals("Grassmann identity, trial "+trial,expected,X.size());
            assertEquals(X.size(),DAOIntrinsicChargeSpace.spanRank(X));                       // independent output
            for(RationalMatrix x:X) { List<RationalMatrix> u=new ArrayList<>(U2); u.add(x); assertEquals(DAOIntrinsicChargeSpace.spanRank(U2),DAOIntrinsicChargeSpace.spanRank(u));
                List<RationalMatrix> v=new ArrayList<>(V2); v.add(x); assertEquals(DAOIntrinsicChargeSpace.spanRank(V2),DAOIntrinsicChargeSpace.spanRank(v)); }
            List<RationalMatrix> Y=DAOIntrinsicChargeSpace.intersect(V2,U2); assertTrue(DAOIntrinsicChargeSpace.sameSpan(X.isEmpty()?Y:X,Y.isEmpty()?X:Y)); assertEquals(X.size(),Y.size());
        }
        // rectangular shapes and shape rejection
        RationalMatrix a=new RationalMatrix(new Rational[][]{{i(1),i(0),i(0)},{i(0),i(0),i(0)}}), b=new RationalMatrix(new Rational[][]{{i(0),i(1),i(0)},{i(0),i(0),i(0)}});
        assertEquals(1,DAOIntrinsicChargeSpace.intersect(Arrays.asList(a,b),Arrays.asList(a.add(b))).size());
        assertEquals(2,DAOIntrinsicChargeSpace.intersect(Arrays.asList(a,b),Arrays.asList(a.add(b),b.scale(i(2)))).size());
        RationalMatrix sq=new RationalMatrix(new Rational[][]{{i(1),i(0)},{i(0),i(1)}});
        rejects(() -> DAOIntrinsicChargeSpace.intersect(Arrays.asList(a),Arrays.asList(sq)));
        assertTrue(DAOIntrinsicChargeSpace.intersect(Arrays.asList(a),Collections.<RationalMatrix>emptyList()).isEmpty());
        assertTrue(DAOIntrinsicChargeSpace.intersect(Arrays.asList(a.scale(i(0))),Arrays.asList(a)).isEmpty());   // zero input vector
    }
    @Test public void t1284OrientationOddInvariantTheorem(){
        RationalMatrix c=get(DAOModuleFlow.orientationOddInvariantTheorem(M,q(F5,A34)));
        rowS(c,0,"1","1","1","1","1","1","1","1");          // S^2 = 1, commutes with Gamma, D0, J, Y(BL), colour; anticommutes with Y(T3R); preserves weak span
        rowS(c,1,"1","1","155","2667","0","1","1","0");      // the 155 Session 53 words are a special case; every odd word of every length has zero trace
        rejects(() -> get(DAOModuleFlow.orientationOddInvariantTheorem(M,q(5))));
    }
    @Test public void t1295HiggsOnCompleteSelfAdjointFluctuationSpace(){
        RationalMatrix c=get(DAOModuleFlow.p1HiggsFullFluctuationForm(M,q(F5,A34,i(2),i(1))));
        rowS(c,0,"8","4","0","1","3","1","1","2");          // Session 53 ray not self-adjoint; F_sa = 4 (D0 + 3 Higgs directions); linear terms in 2 basis directions
        rowS(c,1,"1","1","12","1","12","1","2","-64");      // Clifford certificate: D^2 = rho 1, V = 32(-f2 rho + f0 rho^2/2), V_min = -64
        rowS(c,2,"1","1","3","1","1","-768","1","32");      // bounded below on the whole admissible space; degenerate vacuum ellipsoid contains the unbroken point
        RationalMatrix e=get(DAOModuleFlow.p1HiggsFullFluctuationForm(M,q(F5,A34,i(1),i(1))));
        rowS(e,2,"1","1","3","1","1","0","1","32");          // f2 = f0: Session 53 ray coefficient zero; the conclusion does not depend on the sign of f2 - f0
        rejects(() -> get(DAOModuleFlow.p1HiggsFullFluctuationForm(M,q(F5,A34,i(0),i(1)))));
    }
    static Path repo(String rel){ Path a=Paths.get(rel); if(Files.exists(a)) return a; return Paths.get("..").resolve(rel); }
    @Test public void t1298DerivationGraphAgainstCanonicalRecord() throws Exception {
        RationalMatrix c=get(DAOModuleFlow.p1DerivationGraph54(M,q(F5,A34)));
        rowS(c,0,"30","50","1","10","7","12","0","7");
        rowS(c,1,"4","6","22","7","0","17","13","1");       // cut 6 is a bottleneck; 22 unresolved ancestors must ALL be resolved; 7 NO_GO ancestors need re-scoping
        String json=new String(Files.readAllBytes(repo("docs/audit/TASK1271_PLUS_CROSS_SESSION_DEPENDENCY_GRAPH.json")),StandardCharsets.UTF_8);
        Matcher m=Pattern.compile("\"id\": (\\d+), \"name\": \"[^\"]*\", \"status_code\": (\\d), \"status_source\": \"(computed|declared)\"").matcher(json); int seen=0;
        while(m.find()) { int v=Integer.parseInt(m.group(1)); seen++;
            assertEquals("status of node "+v,Rational.of(Integer.parseInt(m.group(2))),c.get(2+v,1));
            assertEquals("provenance of node "+v,m.group(3).equals("computed")?Rational.ONE:Rational.ZERO,c.get(2+v,6)); }
        assertEquals(30,seen);
    }
    @Test public void t1283OperatorFixtureIsCurrent() throws Exception {
        String now=mathematics.topology.CompactificationAnomaly.p1OperatorFixture54(5,A34);
        Path f=Paths.get("src/test/resources/mathematics/session54_p1_operators.txt"); if(!Files.exists(f)) f=Paths.get("groupimp/src/test/resources/mathematics/session54_p1_operators.txt");
        String saved=new String(Files.readAllBytes(f),StandardCharsets.UTF_8);
        assertEquals("fixture must be regenerated from CompactificationAnomaly.p1OperatorFixture54",now,saved);
    }
}
