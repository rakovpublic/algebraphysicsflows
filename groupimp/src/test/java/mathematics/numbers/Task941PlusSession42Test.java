package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.AdvancedNativeTestSupport;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.representation.FiniteDiracModuli;
import mathematics.topology.FiniteCausalSet;
import org.junit.Test;

import java.math.BigInteger;
import java.util.*;

import static org.junit.Assert.*;

/** Session 42 (T941+): derived polarisation (order zero + containment + complex-linearity), order-zero enlargement
 * classification, unit reduction of the singlet phase, Dixon envelope order zero, CST spin cocycles and the su(2) anomaly
 * sector, through the registered typed flows. Nothing here is a physical selection. */
public class Task941PlusSession42Test {
    static RationalVector v(long... a){Rational[] r=new Rational[a.length];for(int i=0;i<a.length;i++)r[i]=Rational.of(a[i]);return new RationalVector(r);}
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f){return f.<RationalMatrix>collectAlgebraItems().get(0).getResult();}
    static void row(RationalMatrix c,int r,long... values){
        for(int j=0;j<values.length;j++) if(!c.get(r,j).equals(Rational.of(values[j]))) fail("cell "+r+","+j+" expected "+values[j]+" got "+c.get(r,j)+dump(c));
    }
    static String dump(RationalMatrix c){StringBuilder b=new StringBuilder(); for(int i=0;i<c.rows();i++){b.append('\n'); for(int j=0;j<c.columns();j++) b.append(c.get(i,j)).append(' ');} return b.toString();}
    static RationalMatrix order(int n,int[][] pairs){ FiniteCausalSet c=FiniteCausalSet.fromStrictRelations(n,pairs); Rational[][] a=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=c.precedes(i,j)?Rational.ONE:Rational.ZERO; return new RationalMatrix(a); }

    @Test public void t941OrderZeroAndContainmentDerivePolarisationUpToKappaConjugateBlockChoice(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.polarisationDerivationCertificate(m,v(eps,s)));
            row(c,0,1,1,1,1,1,1,1,1);   // four E_sigma order zero; full block, real line, non-isotropic line fail; P- on B3 passes order zero
            row(c,1,1,1,1,1);           // projections in pi_C(A)', E E' = 0 off the singlet, exactly one complex-linear E (= E_{++})
            Rational cn=c.get(1,4); assertEquals(4,Math.abs(cn.numerator().intValue())); assertEquals(cn,c.get(1,5)); assertEquals(cn.negate(),c.get(1,6)); row(c,1,1,1,1,1,cn.numerator().longValue(),cn.numerator().longValue(),-cn.numerator().longValue(),1);
            row(c,2,1,1,1,1,1,1,1,1);   // kappa: commutant, kappa I kappa = -s R_n, I' = I on K, -I on singlet slot, anti- not automorphism, composition norm
            row(c,3,1,1,1,eps,s,8,1,0); // R_sigma conjugacies, E_{++} = P+ off the singlet
        }
    }

    @Test public void t942PolarisedDoubleIsTheMinimalEnlargementCarryingMultiplicity(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int[] es:new int[][]{{1,1},{-1,-1}}){
            RationalMatrix c=get(DAOModuleFlow.orderZeroEnlargementCertificate(m,v(es[0],es[1],64)));
            assertEquals(6,c.rows());
            row(c,0,3,62,0,1,2,1,1,64);       // three classes <= 64; minimum 62 (m00 = 0); unique 64 with m00 = 2
            row(c,1,1,3,4,3,9,12,3,9);        // derived blocks: three self-conjugate, three complex-type pairs -> 9 irreducibles
            row(c,2,1,544,32,32,480,0,1,0);   // K00 complement is a sub-bimodule; its KO-6 moduli 480, gauge-invariant 0
            row(c,3,62,0,1,5,1,0); row(c,4,63,1,1,6,0,0); row(c,5,64,2,2,6,1,1);
        }
        RationalMatrix c=get(DAOModuleFlow.orderZeroEnlargementCertificate(m,v(-1,1,70)));
        row(c,0,38,62,0,1,2,1,1,70);
        Map<Integer,Integer> perDim=new TreeMap<>(); int firstMulti=-1;
        for(int i=3;i<c.rows();i++){ int d=c.get(i,0).numerator().intValue(); perDim.merge(d,1,Integer::sum); if(firstMulti<0&&c.get(i,5).equals(Rational.ONE)) firstMulti=d; }
        Map<Integer,Integer> expected=new TreeMap<>(); int[][] e={{62,1},{63,1},{64,1},{65,3},{66,3},{67,3},{68,8},{69,8},{70,10}}; for(int[] x:e) expected.put(x[0],x[1]);
        assertEquals(expected,perDim);                    // matches the independent dynamic programme
        assertEquals(64,firstMulti);                      // no enlargement below 64 has a multiplicity >= 2
        for(long[] bad:new long[][]{{1,1},{1,1,61},{1,1,97},{2,1,64}}){
            try { mathematics.topology.FiniteAlgebraFieldAction.orderZeroEnlargementCertificate(v(bad)); fail("accepted "+Arrays.toString(bad)); } catch(MathFailure expected2) { }
        }
    }

    @Test public void t942GenericClassificationAndValidation(){
        ConcreteMathematics m=new ConcreteMathematics();
        Rational[][] in={{Rational.of(1),Rational.of(2),Rational.of(2)},{Rational.of(0),Rational.of(2),Rational.of(1)},{Rational.of(1),Rational.of(1),Rational.of(0)},{Rational.of(9),Rational.ZERO,Rational.ZERO}};
        RationalMatrix r=get(DAOModuleFlow.orderZeroEnlargementClassification(m,new RationalMatrix(in)));
        assertEquals(Rational.of(4),r.get(0,0)); assertEquals(Rational.ZERO,r.get(0,1));     // minimal: the (1,0)+(0,1bar) orbit, real dimension 2*4
        List<int[]> one=FiniteDiracModuli.orderZeroEnlargements(new int[]{1},new int[]{0},new int[]{1},3);
        assertEquals(3,one.size()); assertEquals(0,one.get(0)[4]); assertEquals(1,one.get(1)[4]); // odd self-paired multiplicity is not KO-6 feasible
        for(int[][] bad:new int[][][]{{{1,2},{1,0},{1,1}},{{1,2},{0,0},{1,1}},{{2},{0},{1}}}){
            try { FiniteDiracModuli.orderZeroEnlargements(bad[0],bad[1],bad[2],10); if(bad[0][0]==2) continue; fail("accepted"); } catch(MathFailure expected) { }
        }
        try { FiniteDiracModuli.orderZeroEnlargements(new int[]{1},new int[]{0},new int[]{5},3); } catch(MathFailure e) { fail("empty list expected, not failure"); }
        assertTrue(FiniteDiracModuli.orderZeroEnlargements(new int[]{1},new int[]{0},new int[]{5},3).isEmpty());
    }

    @Test public void t943UnitTrivialisesTheResidualU1AndFramesTheDiracLine(){
        ConcreteMathematics m=new ConcreteMathematics();
        for(int eps:new int[]{-1,1}) for(int s:new int[]{-1,1}){
            RationalMatrix c=get(DAOModuleFlow.singletPhaseReductionCertificate(m,v(eps,s)));
            row(c,0,1,1,1,1,1,1,1,1);
            row(c,1,1,1,1,1); assertEquals(1,Math.abs(c.get(1,4).numerator().intValue())); row(c,1,1,1,1,1,c.get(1,4).numerator().longValue(),1,1,1);
            row(c,2,1,1,1,1,4,4,0,0);      // integral quarter turn flips D_re (Z4 forbids D); spectral data see only |t|
            row(c,3,12,6,6,18,eps,s,0,0);  // invariant symmetric forms 12 (6 with I), skew 6, real commutant 18
        }
        try { mathematics.topology.FiniteAlgebraFieldAction.singletPhaseReductionCertificate(v(1)); fail(); } catch(MathFailure expected) { }
    }

    @Test public void t952DixonEnvelopeIsM16CAndMinimalOrderZeroModuleIsEightRegularCopies(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix c=get(DAOModuleFlow.dixonEnvelopeOrderZeroCertificate(m,v(1,2)));
        row(c,0,64,1,2,4,64,512,2,16);
        row(c,1,8,2,1,8,512,8,1,1);
        row(c,2,16,1,0,32,1,384,2,3);
        row(c,3,7,7,1);
        RationalMatrix d=get(DAOModuleFlow.dixonEnvelopeOrderZeroCertificate(m,v(5,6)));
        row(d,0,64,1,2,4,64,512,2,16); assertEquals(Rational.ZERO,d.get(2,2)); assertEquals(Rational.of(384),d.get(2,5));
        for(long[] bad:new long[][]{{1,1},{0,2},{1,8},{1}}){
            try { get(DAOModuleFlow.dixonEnvelopeOrderZeroCertificate(m,v(bad))); fail("accepted "+Arrays.toString(bad)); } catch(RuntimeException expected) { }
        }
    }

    @Test public void t948HasseParityIsNotRefinementInvariant(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix five=get(DAOModuleFlow.cstSpinCocycleCertificate(m,order(5,new int[][]{{0,1},{1,2},{0,3},{3,4},{4,2}})));
        row(five,0,5,5,1,1,1,8,5,1); row(five,1,0,0,0,1,1,0,6,6);
        RationalMatrix crown=get(DAOModuleFlow.cstSpinCocycleCertificate(m,order(6,new int[][]{{0,3},{0,4},{1,4},{1,5},{2,5},{2,3}})));
        row(crown,0,6,6,1,1,0,6,0,0); row(crown,1,1,1,0,1,1,1,7,7);
        RationalMatrix chain=get(DAOModuleFlow.cstSpinCocycleCertificate(m,order(3,new int[][]{{0,1},{1,2}})));
        row(chain,0,3,2,1,0,0,3,1,1); row(chain,1,0,0,-1,0,1,0,3,2);
        Random rnd=new Random(11);
        for(int k=0;k<20;k++){ int n=8; int[] p=new int[n]; for(int i=0;i<n;i++) p[i]=i; for(int i=n-1;i>0;i--){ int j=rnd.nextInt(i+1); int x=p[i]; p[i]=p[j]; p[j]=x; }
            List<int[]> pr=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(p[i]<p[j]) pr.add(new int[]{i,j});
            RationalMatrix r=get(DAOModuleFlow.cstSpinCocycleCertificate(m,order(n,pr.toArray(new int[0][]))));
            assertEquals(Rational.ONE,r.get(1,4));                                          // GF(2) solve agrees with the bridge test
            assertEquals(r.get(1,2).signum()>=0?Rational.ONE:Rational.ZERO,r.get(1,3));     // class changes iff a non-bridge link exists
            assertEquals(r.get(0,6).signum()>0?Rational.ONE:Rational.ZERO,r.get(0,7));      // constant cocycle on Delta fails iff 3-chains exist
        }
    }

    @Test public void t951Su2AnomalySectorVanishesAbelianControlDoesNot(){
        ConcreteMathematics m=new ConcreteMathematics();
        Object su2=AdvancedNativeTestSupport.run(m,m.localBRST,"su2",BigInteger.valueOf(4),BigInteger.valueOf(4));
        assertEquals(v(3288,1738,1738,0),AdvancedNativeTestSupport.run(m,m.localBRST,"relative-cohomology-torus-invariant",su2,v(1,4,0)));
        Object u1=AdvancedNativeTestSupport.run(m,m.localBRST,"abelian",BigInteger.valueOf(4),v(1,4));
        assertEquals(v(104,79,76,3),AdvancedNativeTestSupport.run(m,m.localBRST,"relative-cohomology-torus-invariant",u1,v(1,4,0)));
        assertEquals(Boolean.TRUE,AdvancedNativeTestSupport.run(m,m.localBRST,"abelian-anomaly-nontrivial",u1,BigInteger.ZERO));
    }
}
