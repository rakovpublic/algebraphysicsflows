package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import org.junit.Test;

import static mathematics.jordan.Session107ConstructionTest.v;
import static mathematics.jordan.Session112SourceFlag.Marking.*;
import static org.junit.Assert.*;

public class Session132PencilReadingTest {
    private final ConcreteMathematics m=new ConcreteMathematics();
    private final String key=Session107TypedGraph.NODES.get("source-pencil-reading-s132").algebra;

    private Session112SourceFlag.Flag flag(Session112SourceFlag.Marking marking){
        var x=Session89Local.nativeEdgeAddresses()[0];
        var edge=Session105TypedGraph.transfer(m,m.finiteVectors.algebra(),v(x[0],x[1],x[2],0),
            "LocalCarrierAtlas.a1-edge-action",Session89Local.LocalAction.class);
        return Session105TypedGraph.transfer(m,m.localCarrierDescent.session112.flagInputs,new Session112SourceFlag.Request(edge,marking),
            "LocalCarrierAtlas.source-a1-flag-s112",Session112SourceFlag.Flag.class);
    }
    private Session112SourceFlag.ReadingComparison compare(Session112SourceFlag.Flag a,Session112SourceFlag.Flag b){
        return Session105TypedGraph.transfer(m,m.localCarrierDescent.session112.readingInputs,new Session112SourceFlag.ReadingRequest(a,b),
            key,Session112SourceFlag.ReadingComparison.class);
    }

    @Test public void exactReadingStrataOnAnActualOrientedPencil(){
        var root=flag(FIRST_VECTOR_SECOND_RAY);
        var shear=compare(root,Session112SourceFlag.representative(root,Qi.of(2,1),Qi.of(1,-1),Qi.of(3,2)));
        assertSame(root,shear.anchor);
        assertEquals(Qi.of(2,1),shear.a);
        assertEquals(Qi.of(1,-1),shear.b);
        assertEquals(Qi.of(3,2),shear.c);
        assertTrue(shear.preserves(ANNIHILATOR_FLAG));
        assertFalse(shear.preserves(PROJECTIVE_RAYS));
        assertFalse(shear.preservesDeclaredReading());
        var bothPhases=compare(root,Session112SourceFlag.representative(root,Qi.I,Qi.of(2,0),Qi.ZERO));
        assertTrue(bothPhases.preserves(PROJECTIVE_RAYS));
        assertFalse(bothPhases.preservesDeclaredReading());
        var secondOnly=compare(root,Session112SourceFlag.representative(root,Qi.ONE,Qi.I,Qi.ZERO));
        assertTrue(secondOnly.preservesDeclaredReading());
        assertFalse(secondOnly.preserves(BOTH_VECTORS));
        assertTrue(compare(root,root).preserves(BOTH_VECTORS));
        var twin=Session112SourceFlag.construct(root.parents);
        assertTrue(Qi.equal(root.first(),twin.first()));
        assertThrows(mathematics.core.MathFailure.class,()->new Session112SourceFlag.ReadingRequest(root,twin));
    }

    @Test public void signedFirstRepresentativeIsInvisibleToProjectiveReading(){
        var root=flag(PROJECTIVE_RAYS);
        var opposite=Session112SourceFlag.representative(root,Qi.ONE.negate(),Qi.ONE,Qi.ZERO);
        var receipt=compare(root,opposite); // actual registered MathTool reading comparison
        assertSame(root,receipt.anchor);
        assertEquals(Qi.ONE.negate(),receipt.a);
        assertEquals(Qi.ONE,receipt.b);
        assertEquals(Qi.ZERO,receipt.c);
        assertTrue(receipt.preservesDeclaredReading());
        assertFalse(receipt.preserves(FIRST_VECTOR_SECOND_RAY));
        assertFalse(receipt.preserves(BOTH_VECTORS));
        assertFalse(Qi.equal(root.first(),opposite.first()));
        assertTrue(Qi.equal(root.grading(),opposite.grading()));
        assertTrue(Qi.equal(root.complexStructure(),opposite.complexStructure()));
        assertSame(root,opposite.previous);
    }

    private Session112SourceFlag.ReadingComposition compose(Session112SourceFlag.ReadingComparison a,Session112SourceFlag.ReadingComparison b){
        var op=Session107TypedGraph.NODES.get("source-pencil-compose-s132").algebra;
        return Session105TypedGraph.transfer(m,m.localCarrierDescent.session112.readingCompositionInputs,
            new Session112SourceFlag.ReadingCompositionRequest(a,b),op,Session112SourceFlag.ReadingComposition.class);
    }
    @Test public void constituentShearsCanCancelButOnlyAnActualIntermediateComposes(){
        var root=flag(PROJECTIVE_RAYS);
        var mid=Session112SourceFlag.representative(root,Qi.of(2,0),Qi.of(3,0),Qi.ONE);
        var end=Session112SourceFlag.representative(mid,Qi.I,Qi.of(2,0),Qi.ONE.negate());
        var first=compare(root,mid);var second=compare(mid,end);
        assertFalse(first.preservesDeclaredReading());
        assertFalse(second.preservesDeclaredReading());
        var composition=compose(first,second);
        assertSame(first,composition.parents.first());
        assertSame(second,composition.parents.second());
        assertSame(root,composition.direct.parents.from());
        assertSame(end,composition.direct.parents.to());
        assertEquals(Qi.of(0,2),composition.direct.a);
        assertEquals(Qi.of(6,0),composition.direct.b);
        assertEquals(Qi.ZERO,composition.direct.c);
        assertTrue(composition.direct.preservesDeclaredReading());
        var backward=compare(end,root);
        assertTrue(compose(composition.direct,backward).direct.preserves(BOTH_VECTORS));
        assertTrue(compose(first,compose(second,backward).direct).direct.preserves(BOTH_VECTORS));
        var midTwin=Session112SourceFlag.representative(root,Qi.of(2,0),Qi.of(3,0),Qi.ONE);
        assertTrue(compare(mid,midTwin).preserves(BOTH_VECTORS));
        assertThrows(mathematics.core.MathFailure.class,()->new Session112SourceFlag.ReadingCompositionRequest(first,compare(midTwin,end)));
    }
}
