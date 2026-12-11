package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** B4/C2: root systems against classical tables (Weyl group orders, root counts, fundamental dimensions, Clebsch-Gordan, PBW/Kostant). */
public class Campaign32RootSystemExactTest {
    static BigInteger fact(int n){ BigInteger f=BigInteger.ONE; for(int i=2;i<=n;i++) f=f.multiply(BigInteger.valueOf(i)); return f; }
    static long binom(int n,int k){ long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }
    @Test public void weylGroupOrdersAndRootCountsMatchClassicalFormulas(){
        for(int n=1;n<=8;n++){ RootSystem a=new RootSystem("A",n); assertEquals(fact(n+1),a.weylGroupOrder()); assertEquals(n*(n+1)/2,a.positive().size()); }
        for(int n=2;n<=6;n++){ BigInteger two=BigInteger.ONE.shiftLeft(n);
            assertEquals(two.multiply(fact(n)),new RootSystem("B",n).weylGroupOrder()); assertEquals(two.multiply(fact(n)),new RootSystem("C",n).weylGroupOrder());
            assertEquals(n*n,new RootSystem("B",n).positive().size()); assertEquals(n*n,new RootSystem("C",n).positive().size()); }
        for(int n=3;n<=7;n++){ RootSystem d=new RootSystem("D",n); assertEquals(BigInteger.ONE.shiftLeft(n-1).multiply(fact(n)),d.weylGroupOrder()); assertEquals(n*(n-1),d.positive().size()); }
        Object[][] ex={{"E",6,51840L,36},{"E",7,2903040L,63},{"E",8,696729600L,120},{"F",4,1152L,24},{"G",2,12L,6}};
        for(Object[] e:ex){ RootSystem r=new RootSystem((String)e[0],(Integer)e[1]); assertEquals(BigInteger.valueOf((Long)e[2]),r.weylGroupOrder()); assertEquals(e[3],r.positive().size()); }
    }
    @Test public void weylDimensionsMatchKnownRepresentations(){
        for(int n=1;n<=7;n++) for(int k=1;k<=n;k++){ int[] w=new int[n]; w[k-1]=1; assertEquals(BigInteger.valueOf(binom(n+1,k)),new RootSystem("A",n).weylDimension(w)); }
        assertEquals(BigInteger.valueOf(27),new RootSystem("E",6).weylDimension(new int[]{1,0,0,0,0,0}));
        assertEquals(BigInteger.valueOf(56),new RootSystem("E",7).weylDimension(new int[]{0,0,0,0,0,0,1}));
        assertEquals(BigInteger.valueOf(248),new RootSystem("E",8).weylDimension(new int[]{0,0,0,0,0,0,0,1}));
        assertEquals(BigInteger.valueOf(26),new RootSystem("F",4).weylDimension(new int[]{0,0,0,1}));
        assertEquals(BigInteger.valueOf(7),new RootSystem("G",2).weylDimension(new int[]{1,0}));
        assertEquals(BigInteger.valueOf(8),new RootSystem("B",3).weylDimension(new int[]{0,0,1}));   // spin representation of so(7)
        assertEquals(BigInteger.valueOf(8),new RootSystem("D",4).weylDimension(new int[]{0,0,0,1})); // half-spin of so(8)
        assertEquals(BigInteger.valueOf(6),new RootSystem("C",3).weylDimension(new int[]{1,0,0}));   // defining rep of sp(6)
        // adjoint representation (highest root) has dimension dim g = rank + #roots
        for(String[] t:new String[][]{{"A","5"},{"B","4"},{"C","4"},{"D","5"},{"E","6"},{"E","7"},{"E","8"},{"F","4"},{"G","2"}}){ RootSystem r=new RootSystem(t[0],Integer.parseInt(t[1]));
            assertEquals(BigInteger.valueOf(r.dimensionOfLieAlgebra()),r.weylDimension(r.labelsOfRoot(r.highestRoot()))); }
    }
    @Test public void freudenthalCharactersAgreeWithWeylDimension(){
        Object[][] cases={{"A",2,new int[]{2,1}},{"B",3,new int[]{1,0,1}},{"C",3,new int[]{1,0,1}},{"D",4,new int[]{1,0,0,1}},{"G",2,new int[]{1,1}},{"F",4,new int[]{1,0,0,1}}};
        for(Object[] c:cases){ RootSystem r=new RootSystem((String)c[0],(Integer)c[1]); int[] l=(int[])c[2]; int total=0; for(int v:r.character(l).values()) total+=v; assertEquals(r.weylDimension(l),BigInteger.valueOf(total)); }
        Map<List<Integer>,Integer> g2=new RootSystem("G",2).dominantMultiplicities(new int[]{0,1}); assertEquals(Integer.valueOf(2),g2.get(Arrays.asList(0,0))); // zero weight of the adjoint = rank
        Map<List<Integer>,Integer> e8=new RootSystem("E",8).dominantMultiplicities(new int[]{0,0,0,0,0,0,0,1}); assertEquals(Integer.valueOf(8),e8.get(Arrays.asList(0,0,0,0,0,0,0,0)));
    }
    @Test public void tensorProductsFollowClebschGordanAndSu3Tables(){
        RootSystem a1=new RootSystem("A",1);
        for(int a=0;a<=5;a++) for(int b=0;b<=4;b++){ Map<List<Integer>,Integer> d=a1.tensorDecomposition(new int[]{a},new int[]{b}); Map<List<Integer>,Integer> cg=new HashMap<>(); for(int k=0;k<=Math.min(a,b);k++) cg.put(Collections.singletonList(a+b-2*k),1); assertEquals(cg,new HashMap<>(d)); }
        Map<List<Integer>,Integer> e=new HashMap<>(); e.put(Arrays.asList(0,0),1); e.put(Arrays.asList(1,1),2); e.put(Arrays.asList(3,0),1); e.put(Arrays.asList(0,3),1); e.put(Arrays.asList(2,2),1);
        assertEquals(e,new HashMap<>(new RootSystem("A",2).tensorDecomposition(new int[]{1,1},new int[]{1,1}))); // 8x8 = 1+8+8+10+10b+27
        Map<List<Integer>,Integer> g=new RootSystem("G",2).tensorDecomposition(new int[]{1,0},new int[]{1,0}); // 7x7 = 1+7+14+27
        Map<List<Integer>,Integer> ge=new HashMap<>(); ge.put(Arrays.asList(0,0),1); ge.put(Arrays.asList(1,0),1); ge.put(Arrays.asList(0,1),1); ge.put(Arrays.asList(2,0),1); assertEquals(ge,new HashMap<>(g));
    }
    @Test public void quantumSerrePresentationsHavePbwHilbertSeries(){
        for(String[] t:new String[][]{{"A","2"},{"B","2"},{"A","3"},{"G","2"}}) for(Rational v:new Rational[]{q(1),q(2),Rational.of(1,3)}){ RootSystem r=new RootSystem(t[0],Integer.parseInt(t[1]));
            NCQuotientElement.Presentation p=r.quantumBorel(v); assertTrue(p.isComplete()); assertEquals(r+" v="+v,r.kostantHeightSeries(8),p.hilbertFunction(8)); }
    }
    @Test public void chevalleyRealisationsAreSimpleOfTheRightDimension(){
        for(String[] t:new String[][]{{"A","1"},{"A","2"},{"A","3"},{"C","2"}}){ RootSystem r=new RootSystem(t[0],Integer.parseInt(t[1])); LieSuperElement.Structure g=r.lieAlgebra();
            assertEquals(r.dimensionOfLieAlgebra(),g.dimension()); assertEquals(g.dimension(),g.killing().rank()); assertTrue(g.center().isEmpty()); assertEquals(g.dimension(),g.derived().size()); }
        try { new RootSystem("E",8).lieAlgebra(); fail(); } catch(MathFailure expected) {}
        try { new RootSystem("B",9); fail(); } catch(MathFailure expected) {}
    }
    @Test public void operationsRunThroughAlgebraFlow(){
        ConcreteMathematics m=new ConcreteMathematics();
        RootSystem e8=(RootSystem)run(m,m.rootSystems,"cartan-type",BigInteger.valueOf(4),BigInteger.valueOf(8));
        assertEquals(BigInteger.valueOf(696729600),run(m,m.rootSystems,"weyl-group-order",e8,null));
        assertEquals(BigInteger.valueOf(240),run(m,m.rootSystems,"weyl-orbit-size",e8,v(0,0,0,0,0,0,0,1)));
        RootSystem a2=new RootSystem("A",2); assertEquals(Arrays.asList(BigInteger.valueOf(1),BigInteger.valueOf(1),BigInteger.valueOf(2),BigInteger.valueOf(1),BigInteger.valueOf(1)),run(m,m.rootSystems,"tensor-multiplicities",a2,matrix(new long[][]{{1,1},{1,1}})));
        assertEquals(8,((LieSuperElement)run(m,m.rootSystems,"chevalley-lie-algebra",a2,null)).structure().dimension());
    }
}
