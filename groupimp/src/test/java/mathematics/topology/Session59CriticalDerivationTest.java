package mathematics.topology;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.analytic.NumberFieldMatrix;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.structures.ExactScalarExtension;
import mathematics.structures.NumberFieldElement;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Session 59 (T1421-T1450; P1 CDT-DA/O): the single focused test of the session. Every P1 operation is called through its registered typed flow in
 * {@link DAOModuleFlow}; the semilinear number-field matrix layer is checked directly. Assertions are exact invariants of the native construction (no
 * Standard-Model table, charge or multiplicity is supplied). Face 5 (types 2|2), face 4 (types 2|3) and face 16 (types 1|1) at alpha = 3/4.
 */
public class Session59CriticalDerivationTest {
    static Rational r(long a,long b){return Rational.of(a,b);}
    static Rational i(long a){return Rational.of(a);}
    static RationalVector q(Rational... a){return new RationalVector(a);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void rejects(Runnable x){ try { x.run(); fail("invalid input accepted"); } catch(RuntimeException e) { assertNotNull(e); } }
    static final ConcreteMathematics M=new ConcreteMathematics();
    static RationalVector face(long f){ return q(i(f),r(3,4)); }
    static void row(RationalMatrix c,int row,Object... v){ for(int j=0;j<v.length;j++) { Rational e=v[j] instanceof Rational?(Rational)v[j]:Rational.of(((Number)v[j]).longValue()); assertEquals("row "+row+" col "+j,e,c.get(row,j)); } }

    /** T1424: semilinear maps compose to linear ones, restrict to Q correctly, and Galois descent gives the expected fixed dimension; invalid automorphisms are rejected. */
    @Test public void t1424SemilinearLayer(){
        NumberFieldElement g=ExactScalarExtension.sqrt(i(2)); NumberFieldElement.Field k=g.field(); NumberFieldElement s=g.negate(), one=k.constant(Rational.ONE), zero=k.constant(Rational.ZERO);
        NumberFieldMatrix u=new NumberFieldMatrix(k,new NumberFieldElement[][]{{g,one},{zero,one}});
        RationalMatrix ru=NumberFieldMatrix.semilinearRestriction(u,s);
        assertEquals(NumberFieldMatrix.semilinearSquare(u,s).restrictionOfScalars(),ru.multiply(ru));
        assertEquals(NumberFieldMatrix.identity(k,2),NumberFieldMatrix.semilinearCompose(u,NumberFieldMatrix.semilinearInverse(u,s),s));
        NumberFieldMatrix swap=new NumberFieldMatrix(k,new NumberFieldElement[][]{{zero,one},{one,zero}});
        assertEquals(2,NumberFieldMatrix.semilinearFixedDimension(swap,s));                       // U sigma(U) = 1: descent, Q-dim n
        assertEquals(1,NumberFieldMatrix.semilinearIntertwinerDimension(java.util.Collections.singletonList(NumberFieldMatrix.identity(k,1).scale(g)),java.util.Collections.singletonList(NumberFieldMatrix.identity(k,1).scale(g.negate())),s));
        rejects(() -> NumberFieldMatrix.semilinearSquare(u,g.add(one)));                          // not an automorphism
    }

    /** T1427-T1429: psi is derived over L (Q-isomorphism excluded by the Killing discriminant). */
    @Test public void t1427ColourIdentificationDerivedOverL(){
        RationalMatrix c=get(DAOModuleFlow.colourIdentification59(M,face(5)));
        row(c,0,5,8,8,1,3,1,1,1);                    // Killing determinant classes 1 vs 3: not Q-isometric; one invariant cubic each
        row(c,1,-30,-10,1,6,6,1,1,1);               // <d,d> classes -30 / -10, ratio class 3 = class(-gamma); 6-dim rational irreducibles, unique forms, J-stable
        row(c,2,r(88320,19),1,1,1,0,0,1,3);         // explicit hermitian similitude, psi in span_L, brackets and trace form preserved; L = Q(sqrt 3)
        row(c,3,16,1,1,1);                          // full bridge with derived psi: L-dim 16, invertible witness solving every equation
        rejects(() -> get(DAOModuleFlow.colourIdentification59(M,q(i(5)))));
    }

    /** T1424-T1426: Galois doubling, KO signs, order-zero obstruction for every invertible U on the undoubled carrier, charge conjugation. */
    @Test public void t1425SemilinearRealStructure(){
        RationalMatrix c=get(DAOModuleFlow.semilinearRealStructure59(M,face(5)));
        row(c,0,64,3,1,1,1,1,1,32);
        row(c,1,1,1,1,1,-1,1,54,0);                 // sigma: KO 0 signs but 54 order-zero failures; Gamma sigma has eps' = -1 (no even KO)
        row(c,2,24,6,24,8,1,48,6,1);                // Q-simple ideals of the triplet part have dimension 6 < 8 (even and odd variants)
        row(c,3,0,32,1,1,24);                       // no colour-equivariant J-antilinear map on the triplets
    }

    /** T1430: no weak-compatible native square root of -gamma. */
    @Test public void t1430NativeSquareRoot(){
        RationalMatrix c=get(DAOModuleFlow.nativeSquareRoot59(M,face(5)));
        row(c,0,5,-12,16,4,4,1,1,1);
        row(c,1,1,1,1,0,0,1,20,8);                  // K = I J exists in A but breaks the weak algebra
    }

    /** T1431/T1432: S is an automorphism of the full native datum reversing T3R (equal-type face); not on the mixed face. */
    @Test public void t1431HyperchargeAutomorphism(){
        RationalMatrix c=get(DAOModuleFlow.hyperchargeAutomorphism59(M,face(5)));
        row(c,0,1,1,1,1,1,1,1,1); row(c,1,1,1,1,0,0,0,1);
        RationalMatrix m=get(DAOModuleFlow.hyperchargeAutomorphism59(M,face(4)));
        row(m,0,1,1,1,1,1,0); row(m,1,1,0,0);       // mixed face 4: S reverses T3R but is not an h-isometry: no automorphism, theorem scoped to equal types
    }

    /** T1433, T1434, T1438/T1447, T1435-T1437. */
    @Test public void t1433MajoranaHiggsOrderThreeCompactification(){
        row(get(DAOModuleFlow.majoranaSelection59(M,face(5))),0,6,0,1,1,1,-48,1,1);
        row(get(DAOModuleFlow.higgsFluctuation59(M,face(5))),0,4,3,1,16,1,16,4,1);
        RationalMatrix o=get(DAOModuleFlow.nativeOrderThree59(M,face(5)));
        row(o,0,5,-12,-3,1,1,1,0,1); row(o,1,3,3,3,1,6,1);   // det(1 - C_omega) = 3 = det A2 Cartan
        RationalMatrix o16=get(DAOModuleFlow.nativeOrderThree59(M,face(16)));
        row(o16,0,16,-18,-2,0,0,0,0,0); row(o16,1,2,4,3,0);   // class -2: no native omega
        RationalMatrix cc=get(DAOModuleFlow.compactifiedChirality59(M,q(i(2),i(3),i(2))));
        row(cc,0,2,6,2,1,2,1,r(1,2),1); row(cc,1,0,3,3,1,1,2); row(cc,3,1,2,4,6);
        rejects(() -> get(DAOModuleFlow.compactifiedChirality59(M,q(i(0),i(1),i(1)))));
    }

    /** T1439: CE cohomology of the 13-dimensional P1 gauge algebra matches the Hopf-Koszul prediction in all degrees. */
    @Test public void t1439BvAllDegrees(){
        RationalMatrix c=get(DAOModuleFlow.bvAllDegree59(M,q(i(5),r(3,4),i(0))));
        row(c,0,13,2,2,11,1,32,32,0);
        row(c,1,1,2,1,2,4,3,3,3); row(c,2,3,4,2,1,2,1,0,0);
    }

    /** T1441-T1446 and T1422/T1440: six-path comparison and the Session 59 dependency graph. */
    @Test public void t1440PathsAndGraph(){
        RationalMatrix p=get(DAOModuleFlow.independentPaths59(M,face(5)));
        row(p,0,1,4,3,32,1,1,1,2); row(p,1,2,1,0,16,1,0,4,2); row(p,2,3,2,1,16,1,0,4,1);
        row(p,3,4,4,3,128,1,0,4,2); row(p,4,5,1,0,128,1,0,2,2); row(p,5,6,2,1,128,1,0,4,1);
        RationalMatrix g=get(DAOModuleFlow.p1DerivationGraph59(M,face(5)));
        row(g,0,51,93,1,18,17,15,1,11);
        row(g,1,7,6,31,9,47,32,5,1);                // SM NOT_DERIVED
        row(g,2+38,38,0); row(g,2+2,2,0); row(g,2+37,37,2);   // psi and bridge derived over L; L itself adjoined
        row(g,g.rows()-1,31,28,14,12);
    }
}
