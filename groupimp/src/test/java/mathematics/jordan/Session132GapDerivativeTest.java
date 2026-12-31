package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.topology.SpectralFlag;
import mathematics.topology.SpectralFlagRequest;
import org.junit.Test;
import static org.junit.Assert.*;

public class Session132GapDerivativeTest {
    private static RationalMatrix m(long[]... rows) {
        var a = new Rational[rows.length][rows[0].length];
        for (int i=0;i<a.length;i++) for (int j=0;j<a[i].length;j++) a[i][j]=Rational.of(rows[i][j]);
        return new RationalMatrix(a);
    }

    @Test public void suppliedMetricTangentMovesTheProjectorAndATieBlocksSelection() {
        var math=new ConcreteMathematics();
        var alg=math.nativeLocalDynamics;
        var key=Session107TypedGraph.NODES.get("spectral-gap-derivative-s132").algebra;
        var g=RationalMatrix.identity(3);
        var u=m(new long[]{0,0,0},new long[]{0,0,0},new long[]{0,0,3});
        var dotg=m(new long[]{0,0,1},new long[]{0,0,0},new long[]{1,0,0});
        var dotu=g.scale(Rational.ZERO);
        var flag=Session105TypedGraph.transfer(math,alg.spectralInputs(),new SpectralFlagRequest("declared box",g,u,2),
                "NativeLocalDynamics.spectral-flag",SpectralFlag.class);
        var out=Session105TypedGraph.transfer(math,alg.spectralGapDerivativeInputs,new SpectralFlag.GapDerivativeRequest(flag,dotg,dotu),key,SpectralFlag.GapDerivative.class);
        assertSame(flag,out.parents.flag);
        assertEquals(SpectralFlag.GapDerivative.Status.DERIVED_ON_DECLARED_TANGENT,out.status);
        assertEquals(m(new long[]{0,0,1},new long[]{0,0,0},new long[]{0,0,0}),out.projectorDerivative);
        var tie=Session105TypedGraph.transfer(math,alg.spectralInputs(),new SpectralFlagRequest("same declared box",g,u,1),
                "NativeLocalDynamics.spectral-flag",SpectralFlag.class);
        var blocked=Session105TypedGraph.transfer(math,alg.spectralGapDerivativeInputs,new SpectralFlag.GapDerivativeRequest(tie,dotg,dotu),key,SpectralFlag.GapDerivative.class);
        assertEquals(SpectralFlag.GapDerivative.Status.NO_CANONICAL_GAP,blocked.status);
        assertNull(blocked.projectorDerivative);
        var i=RationalMatrix.identity(2);
        var irr=Session105TypedGraph.transfer(math,alg.spectralInputs(),new SpectralFlagRequest("irrational declared gap",i,m(new long[]{1,1},new long[]{1,-1}),1),
                "NativeLocalDynamics.spectral-flag",SpectralFlag.class);
        var ext=Session105TypedGraph.transfer(math,alg.spectralGapDerivativeInputs,new SpectralFlag.GapDerivativeRequest(irr,i,i),key,SpectralFlag.GapDerivative.class);
        assertEquals(SpectralFlag.GapDerivative.Status.RATIONAL_SPLITTING_REQUIRED,ext.status);
        assertNull(ext.projectorDerivative);
    }
}
