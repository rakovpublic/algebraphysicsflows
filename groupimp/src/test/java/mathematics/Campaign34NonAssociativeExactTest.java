package mathematics;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.representation.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign34NativeTestSupport.*;

/** Package A: native O, Dixon and Two-Tier structure, bimodules over non-associative algebras, derivation Lie algebras. */
public class Campaign34NonAssociativeExactTest {
    static void kind(MathFailure.Kind k,Runnable r){ try { r.run(); fail("expected "+k); } catch(MathFailure f) { assertEquals(f.getMessage(),k,f.kind()); } }

    @Test public void octonionNucleiAndDerivations(){
        SparseAlgebra o=SparseAlgebra.octonions();
        for(SparseAlgebra.Nucleus n:SparseAlgebra.Nucleus.values()) assertEquals(n.name(),1,o.nucleus(n).size());
        assertEquals(14,o.derivations().size());
        assertTrue(o.belongsTo(SparseAlgebra.Variety.FLEXIBLE));
        assertFalse(o.belongsTo(SparseAlgebra.Variety.COMMUTATIVE));
        assertEquals(64,o.multiplicationAlgebraDimension(200));
    }
    @Test public void dixonAlgebraIsNeitherAlternativeNorFlexibleWithNucleusQiH(){
        SparseAlgebra d=SparseAlgebra.dixon();
        assertEquals(64,d.dimension());
        assertFalse(d.belongsTo(SparseAlgebra.Variety.ALTERNATIVE)); assertFalse(d.belongsTo(SparseAlgebra.Variety.FLEXIBLE));
        assertNotNull(d.firstViolation(SparseAlgebra.Identity.FLEXIBLE,null));
        assertEquals(56,d.associatorSpanDimension());
        assertEquals(8,d.nucleus(SparseAlgebra.Nucleus.LEFT).size()); assertEquals(8,d.nucleus(SparseAlgebra.Nucleus.NUCLEUS).size());
        assertEquals(2,d.nucleus(SparseAlgebra.Nucleus.CENTER).size()); assertEquals(2,d.nucleus(SparseAlgebra.Nucleus.COMMUTATIVE_CENTER).size());
        assertEquals(34,d.derivations().size());
    }
    @Test public void dixonCompactDerivationsSplitAsSu2PlusG2(){
        SparseAlgebra d=SparseAlgebra.dixon(); RationalMatrix id=RationalMatrix.identity(64);
        MatrixLieAlgebra k=MatrixLieAlgebra.closure("Der∩so(64)",MatrixLieAlgebra.metricSkewSubspace(d.derivations(),id),id);
        assertEquals(17,k.dimension()); assertTrue(k.compactCertificate()); assertEquals(0,k.center().size());
        List<MatrixLieAlgebra.SimpleIdeal> s=k.simpleIdeals(); assertEquals(2,s.size());
        Set<Integer> dims=new HashSet<>(); for(MatrixLieAlgebra.SimpleIdeal x:s) { dims.add(x.dimension()); assertEquals(1,x.centroidDegree); assertNotNull(x.compactType); }
        assertEquals(new HashSet<>(Arrays.asList(3,14)),dims);
        for(MatrixLieAlgebra.SimpleIdeal x:s) { SortedMap<Rational,Integer> e=new TreeMap<>(); if(x.dimension()==3) { e.put(q(0),16); e.put(q(1),48); } else { e.put(q(0),8); e.put(Rational.of(1,2),56); } assertEquals(e,x.casimirSpectrum); }
    }
    @Test public void twoTierCrossedProductHasSixteenDimensionalNucleus(){
        SparseAlgebra t=SparseAlgebra.twoTier();
        assertEquals(128,t.dimension()); assertEquals(112,t.associatorSpanDimension());
        assertFalse(t.satisfies(SparseAlgebra.Identity.ALTERNATIVE_LEFT));
        assertEquals(16,t.nucleus(SparseAlgebra.Nucleus.NUCLEUS).size());
    }
    @Test public void jordanAndLieConstructions(){
        SparseAlgebra j=SparseAlgebra.symmetricMatrixJordan(3);
        assertTrue(j.belongsTo(SparseAlgebra.Variety.JORDAN)); assertFalse(j.belongsTo(SparseAlgebra.Variety.ASSOCIATIVE));
        assertTrue(SparseAlgebra.octonions().jordanSymmetrization().belongsTo(SparseAlgebra.Variety.JORDAN));
        assertTrue(SparseAlgebra.quaternions().commutatorAlgebra().belongsTo(SparseAlgebra.Variety.LIE));
        // counterexample: the commutator algebra of a non-associative alternative algebra is not Lie (Jacobi fails; Malcev instead)
        assertFalse(SparseAlgebra.octonions().commutatorAlgebra().belongsTo(SparseAlgebra.Variety.LIE));
        assertNotNull(SparseAlgebra.octonions().commutatorAlgebra().firstViolation(SparseAlgebra.Identity.JACOBI,null));
    }
    @Test public void bimoduleLawsIntertwinersAndWitnesses(){
        NonAssociativeBimodule h=regularH(), hh=h.directSum(h);
        assertTrue(h.isBimoduleFor(SparseAlgebra.Variety.ASSOCIATIVE));
        assertEquals(NonAssociativeBimodule.Irreducibility.IRREDUCIBLE,h.irreducibility()[0]);
        Object[] r=hh.irreducibility(); assertEquals(NonAssociativeBimodule.Irreducibility.REDUCIBLE,r[0]);
        @SuppressWarnings("unchecked") List<Rational[]> w=(List<Rational[]>)r[1]; assertTrue(hh.isSubmodule(w)); assertTrue(w.size()>0&&w.size()<8);
        assertEquals(4,hh.commutant().size()); assertEquals(2,h.intertwiners(hh).size());
        assertEquals(NonAssociativeBimodule.Equivalence.ISOMORPHIC,h.isomorphism(regularH())[0]);
        assertEquals(NonAssociativeBimodule.Equivalence.NOT_ISOMORPHIC,h.isomorphism(hh)[0]);
        assertEquals(4,hh.quotient(rowsOf(unitRows(8,0,1,2,3))).dimension());
        // the quaternion regular bimodule twisted by the cyclic automorphism i->j->k->i is isomorphic to the original (inner automorphism)
        RationalMatrix cyc=matrix(new long[][]{{1,0,0,0},{0,0,0,1},{0,1,0,0},{0,0,1,0}});
        assertEquals(NonAssociativeBimodule.Equivalence.ISOMORPHIC,h.isomorphism(h.twist(cyc))[0]);
        kind(MathFailure.Kind.OPERATION_UNDEFINED,()->h.twist(matrix(new long[][]{{1,0,0,0},{0,2,0,0},{0,0,1,0},{0,0,0,1}})));
        kind(MathFailure.Kind.OPERATION_UNDEFINED,()->productQQ().quotient(Collections.singletonList(new Rational[]{q(1),q(1)})));
        kind(MathFailure.Kind.IMPLEMENTATION_FAILURE,()->NonAssociativeBimodule.regular(SparseAlgebra.dixon()).irreducibility());
    }
    @Test public void lieModulesOfSo3AndCompactness(){
        MatrixLieAlgebra so3=so3Lie();
        assertEquals(3,so3.dimension()); assertTrue(so3.compactCertificate());
        NonAssociativeBimodule v=NonAssociativeBimodule.lieModule(so3.asAlgebra(),so3.basis());
        assertTrue(v.isBimoduleFor(SparseAlgebra.Variety.LIE));
        assertEquals(NonAssociativeBimodule.Irreducibility.IRREDUCIBLE,v.irreducibility()[0]);
        assertEquals(1,v.commutant().size());
        // without a metric no compactness is asserted
        assertFalse(MatrixLieAlgebra.closure("so3",so3(),null).compactCertificate());
        // an indefinite metric is refused as a certificate even though the algebra closes
        assertFalse(MatrixLieAlgebra.closure("so3",so3(),matrix(new long[][]{{1,0,0},{0,1,0},{0,0,-1}})).compactCertificate());
    }
    static List<Rational[]> rowsOf(RationalMatrix m){List<Rational[]> r=new ArrayList<>();for(int i=0;i<m.rows();i++){Rational[] x=new Rational[m.columns()];for(int j=0;j<x.length;j++)x[j]=m.get(i,j);r.add(x);}return r;}
}
