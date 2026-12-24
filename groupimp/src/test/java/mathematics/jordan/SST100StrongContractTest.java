package mathematics.jordan;

import mathematics.topology.DerivationIdentity;
import mathematics.topology.DerivationProvenance;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** v2 additions to the pinned peer G tests: verify actual parents,not just flags/counts. */
public class SST100StrongContractTest {
    private static SST100Result base(){return CrossStreamIntegrationTest.mode(SST100Result.Mode.SPLIT_ALL);}
    private static SST100Result copy(SST100Result b,List<String> a,List<String> ops,List<String> statuses){return new SST100Result(b.status(),b.mode,a,ops,statuses,b.closed,b.fixtureInput,b.terminal,b.commonOrigin,b.inputs);}
    @Test public void countPreservingClosedArrowMoveCannotForgeAValidCertificate(){SST100Result r=Session100Integration.arrows(base().inputs,SST100Result.Mode.SPLIT_ALL);assertTrue(r.valid());int closed=-1,open=-1;for(int i=0;i<5;i++){if(r.closed[i])closed=i;else open=i;}assertTrue(open>=0);if(closed<0){assertEquals("Current source absence/unchecked KK hypotheses supply no closed arrow to move",0,r.closedCount);List<String> labels=new ArrayList<>(r.arrows);Collections.swap(labels,0,1);SST100Result moved=copy(r,labels,r.arrowOps,r.arrowStatus);assertEquals(r.closedCount,moved.closedCount);assertFalse(moved.valid());assertFalse(Session100Integration.gate(moved));return;}r.closed[closed]=false;r.closed[open]=true;int count=0;for(boolean c:r.closed)if(c)count++;assertEquals(r.closedCount,count);assertFalse(r.valid());assertFalse(Session100Integration.gate(r));}
    @Test public void constructorListsAreDetachedAndReboundWrongLabelsAreInvalid(){SST100Result b=base();List<String>a=new ArrayList<>(b.arrows),ops=new ArrayList<>(b.arrowOps),statuses=new ArrayList<>(b.arrowStatus);SST100Result r=copy(b,a,ops,statuses);assertTrue(r.valid());String first=r.arrows.get(0);a.set(0,"caller mutation");ops.clear();statuses.clear();assertEquals(first,r.arrows.get(0));assertTrue(r.valid());List<String> wrong=new ArrayList<>(b.arrowStatus);wrong.set(0,"invented producer status");assertFalse(copy(b,b.arrows,b.arrowOps,wrong).valid());}
    private static long ordinal(DerivationIdentity r){return Long.parseLong(r.runId.substring(r.runId.lastIndexOf(':')+1));}
    @Test public void validationAndGateAllocateNoExecutionIdentities(){SST100Result r=base();DerivationIdentity before=new DerivationIdentity("v2-sst-purity","input","payload","proof-scope",DerivationProvenance.NATIVE);for(int i=0;i<5;i++){assertTrue(r.valid());assertTrue(Session100Integration.gate(r));}DerivationIdentity after=new DerivationIdentity("v2-sst-purity","input","payload","proof-scope",DerivationProvenance.NATIVE);assertEquals(ordinal(before)+1,ordinal(after));}
}
