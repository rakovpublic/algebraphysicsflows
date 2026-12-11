package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Session 34 (T879 Clifford chirality exclusion, T880/T894/T895/T897 native gauge algebra and anomalies, T879.P4/T901 Dixon Clifford parity) through
 * the typed flows. Expected values are the theorems / finite results of docs/audit/TASK879_PLUS_MATHEMATICAL_RESULTS.md; the model-independent ones are
 * recomputed by tools/session34_controls.py from an independent Cayley-Dickson model (exact Fraction traces, GF(p) ranks, own CE complex). */
public class Task879PlusSession34Test {
    static RationalVector ints(long... x) { Rational[] r=new Rational[x.length]; for(int i=0;i<x.length;i++) r[i]=Rational.of(x[i]); return new RationalVector(r); }
    static void row(RationalMatrix m,int r,Object... v) { for(int c=0;c<v.length;c++) { Rational e=v[c] instanceof Rational?(Rational)v[c]:Rational.of(((Number)v[c]).longValue()); assertEquals("row "+r+" col "+c,e,m.get(r,c)); } }
    static RationalMatrix get(algebraflow.IAlgebraFlow<RationalMatrix> f) { return f.<RationalMatrix>collectAlgebraItems().get(0).getResult(); }

    /** T879.A/T879.E: omega_4 = -eps alpha; exactly one chiral half sp_d (3-dim) consists of derivations; no compact colour commutes with it; J_0 maps
     * the weak-blind grading Gamma_u to the weak-breaking L_{i_C u}; crystallographic inversion lifts to alpha; proper rotations do not commute with sp_d. */
    @Test public void task879CliffordChiralityExclusion() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(long eps:new long[]{1,-1}) {
            RationalMatrix r=get(DAOModuleFlow.cliffordChiralityExclusionCertificate(m,ints(eps)));
            row(r,0,eps,1,eps==-1?1:0,eps==1?1:0,3,3,4,4);
            row(r,1,1,eps==-1?-1:1,0,3,0,3,20,9);
            row(r,2,1,1,1,1,1,2,0,0);
            row(r,3,1,1,0,0,0,0,1,1);
            row(r,4,1,1,1,1,0,0,0,0);
        }
        for(RationalVector bad:new RationalVector[]{ints(),ints(0),ints(2),ints(1,1)}) {
            try { get(DAOModuleFlow.cliffordChiralityExclusionCertificate(m,bad)); fail("accepted "+bad); } catch(RuntimeException expected) { }
        }
    }

    /** T880/T894/T895/T897: Der(A) = 34 (compact 17), g = u(1)+su(2)+su(3) with H^1,H^2,H^3 = 1,0,2; Casimir ratios 4/9 and 3/8 match RootSystem A2/A1;
     * no weak singlets; B-L anomaly-free, T3R anomalous (16,12,4); a chiral anomaly-free abelian charge exists; kernels Z2 (U(1)_C) and Z6 (U(1)_{B-L}). */
    @Test public void task880NativeGaugeAnomaly() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(long eps:new long[]{1,-1}) {
            RationalMatrix r=get(DAOModuleFlow.nativeGaugeAnomalyCertificate(m,ints(eps)));
            row(r,0,4,8,17,1,17,1,34,17);
            row(r,1,12,11,1,11,1,0,2,1);
            row(r,2,1,Rational.of(4,9),16,3,1,Rational.of(3,8),0,1);
            row(r,3,48,24,0,0,0,16,12,4);
            row(r,4,0,0,0,Rational.of(-1728,2401),2,6,1,12);
        }
        for(RationalVector bad:new RationalVector[]{ints(),ints(3),ints(1,-1)}) {
            try { get(DAOModuleFlow.nativeGaugeAnomalyCertificate(m,bad)); fail("accepted "+bad); } catch(RuntimeException expected) { }
        }
    }

    /** T879.P4/T901: on the actual Dixon product omega_4 = alpha = U-conjugation; the three graded lifts of sp_- are Dixon derivations whose fixed space is
     * the 64-dim alpha-even subspace; sp_- lies in su(3)_{e1} and meets/commutes with su(3)_{e4} trivially; no weak singlets in W. */
    @Test public void task901DixonCliffordParity() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix r=get(TwoTierFlow.dixonCliffordParityCertificate(m,ints()));
        row(r,0,1,1,14,3,1,1,64,1);
        row(r,1,8,3,8,0,0,3,0,1);
        try { get(TwoTierFlow.dixonCliffordParityCertificate(m,ints(1))); fail("accepted [1]"); } catch(RuntimeException expected) { }
    }

    @Test public void session34Registration() {
        ConcreteMathematics m=new ConcreteMathematics();
        for(String op:new String[]{"clifford-chirality-exclusion-certificate","native-gauge-anomaly-certificate","dixon-clifford-parity-certificate"})
            assertTrue(op,m.operations().containsKey("CCDRFinitePath."+op));
    }
}
