package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.*;
import mathematics.topology.S100Results.PathIndependenceResult;
import java.util.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import org.junit.Test;
import static org.junit.Assert.*;

/** Original native BFS captured as metadata, with actual words rather than sampled-walk closure claims. */
public class P7PathGroupoidTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static PathIndependenceResult cached;
    private static synchronized PathIndependenceResult result() {
        if(cached==null)cached=(PathIndependenceResult)M.flow(M.localCarrierDescent,Collections.singletonList(LocalCarrierDescentTheory.atlas())).performAlgebraTransfer("p7-path-presentation").collectAlgebraItems().get(0).getResult();return cached;
    }
    @Test public void actualRegisteredPathPresentation() throws Exception {
        PathIndependenceResult r=result();assertTrue(r.valid());assertTrue(r.allHypothesesPass());assertFalse(r.z("sampled_walks"));assertEquals(Session95Holonomy.comps().size(),r.list("components").size());
        String dest=System.getProperty("p7.path.observations");if(dest!=null)Files.write(Paths.get(dest),r.json().getBytes(StandardCharsets.UTF_8));
    }
    @Test public void originalCapturedRootTransportReallyFollowsEveryNativeForestEdge() {
        for(int[] id:Session95Holonomy.comps()) {
            Session94Kato.Result r=Session95Holonomy.cx(id[0]);Session94Kato.Comp c=r.comps.get(id[1]);Session94Field K=r.K;
            assertEquals(c.verts.size(),c.forestParent.size());assertEquals(c.verts.size(),c.fromRoot.size());assertEquals(Integer.valueOf(-1),c.forestParent.get(c.root));
            for(int x:c.verts)if(x!=c.root) {
                int p=c.forestParent.get(x);Session94Kato.Edge e=r.byKey.get(Session94Kato.key(p,x));assertNotNull(e);assertFalse(e.singular);
                assertTrue(K.eqM(c.fromRoot.get(x),K.mulM(Session94Kato.U(K,e),c.fromRoot.get(p))));
            }
        }
    }
    @Test public void sourceTargetCoordinatesReconstructActualAmbientEdgeImages() {
        for(int ci=0;ci<Session95Holonomy.ncx();ci++) {
            Session94Kato.Result r=Session95Holonomy.cx(ci);Session94Field K=r.K;
            for(Session94Kato.Edge e:r.edges)if(!e.singular) {
                RationalComplex[][][] a=Session94Kato.restrict(K,Session94Kato.U(K,e),r.g.L.get(e.x),r.g.L.get(e.y));
                RationalComplex[][][] b=Session94Kato.restrict(K,Session94Kato.U(K,r.byKey.get(Session94Kato.key(e.y,e.x))),r.g.L.get(e.y),r.g.L.get(e.x));
                assertTrue(K.eqM(K.mulM(b,a),K.idM(5)));
            }
        }
    }
    @Test public void wrongTargetFibreCannotBeSilentlyProjected() {
        boolean rejected=false;
        for(int ci=0;ci<Session95Holonomy.ncx()&&!rejected;ci++) {
            Session94Kato.Result r=Session95Holonomy.cx(ci);
            for(Session94Kato.Edge e:r.edges)if(!e.singular) {
                try{Session94Kato.restrict(r.K,Session94Kato.U(r.K,e),r.g.L.get(e.x),r.g.L.get(e.x));}
                catch(RuntimeException good){rejected=true;break;}
            }
        }assertTrue(rejected);
    }
    @Test public void scalarHolonomyAndVectorIdentityAreDifferentTheorems() {
        Session94Field K=Session94Field.fromRadicands(Collections.emptyList());RationalComplex[][][] minus=K.scaleM(K.idM(5),K.of(Qi.of(Rational.ONE.negate())));
        assertTrue(LocalCarrierDescentTheory.scalarAction(K,minus));assertFalse(K.eqM(minus,K.idM(5)));
        assertTrue(K.eqM(Session94Connection.wedge(K,minus,2),K.idM(10)));
    }
    @Test public void nonidentityHasAnActualAmbientMovedPlaneNotAnEmptyInv2Shortcut() {
        int moved=0;
        for(Map<String,Object> c:result().<Map<String,Object>>list("components")) {
            assertEquals(Boolean.TRUE,c.get("native_Inv2_pointwise_fixed"));
            for(Object v:(List<?>)c.get("fundamental_cycle_generators")) {
                Map<?,?> loop=(Map<?,?>)v;
                if(Boolean.FALSE.equals(loop.get("scalar_on_root_fibre"))) {assertNotNull(loop.get("ambient_Gr2_moved_witness"));assertTrue(((Map<?,?>)loop.get("ambient_Gr2_moved_witness")).containsKey("plane_basis_vectors"));moved++;}
            }
        }assertTrue(moved>0);
    }
}
