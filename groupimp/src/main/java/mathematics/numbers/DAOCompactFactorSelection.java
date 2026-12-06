package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

/** Computed preservation tests, distinct from a global factor-uniqueness theorem.
 * Conjugations are tested on actual matrices; no orbit is inferred from an index.
 */
public final class DAOCompactFactorSelection {
    private final DAOModuleDecomposition module=DAOModuleDecomposition.model();
    public List<RationalMatrix> getSu2A() { return module.su2Ideal(0); }
    public List<RationalMatrix> getSu2B() { return module.su2Ideal(1); }
    public List<RationalMatrix> getSu2C() { return module.su2Ideal(2); }
    public boolean factorPreservesMetric(int index) {
        RationalMatrix metric=module.metric();
        for(RationalMatrix x:module.su2Ideal(index)) if(!x.transpose().multiply(metric).add(metric.multiply(x)).isZero()) return false;
        return true;
    }
    public boolean factorPreservesComplexStructure(int index) {
        for(RationalMatrix x:module.su2Ideal(index)) if(!x.multiply(module.complexStructure()).equals(module.complexStructure().multiply(x))) return false;
        return true;
    }
    public boolean factorPreservesSinglet(int index) {
        RationalMatrix p=module.idempotentSinglet();
        RationalMatrix complement=RationalMatrix.identity(p.rows()).subtract(p);
        for(RationalMatrix x:module.su2Ideal(index)) if(!complement.multiply(x).multiply(p).isZero()) return false;
        return true;
    }
    /** Distinguishable by noncommutation with J, not uniquely selected as physical weak SU(2). */
    public boolean isFactorDistinguishedByJ() {
        int count=0; for(int i=0;i<module.su2Ideals().size();i++) if(!factorPreservesComplexStructure(i)) count++;
        return count==1;
    }
    public boolean doesFactorPreserveSinglet() {
        for(int i=0;i<module.su2Ideals().size();i++) if(factorPreservesSinglet(i)) return true;
        return false;
    }
    public String getAutomorphismOrbitStatus() { return "UNRESOLVED: no exhaustive group of admissible automorphisms has been constructed"; }
    /** Tests an actual module-metric/J-preserving conjugation; not an algebra-automorphism assertion. */
    public boolean mapsFactor(RationalMatrix p,int from,int to) {
        RationalMatrix metric=module.metric(),j=module.complexStructure();
        if(p.rows()!=metric.rows() || p.columns()!=metric.columns() || p.rank()!=p.rows()) return false;
        if(!p.transpose().multiply(metric).multiply(p).equals(metric) || !p.multiply(j).equals(j.multiply(p))) return false;
        RationalMatrix inverse=p.inverse(); List<RationalMatrix> target=module.su2Ideal(to);
        List<RationalVector> span=new ArrayList<>(); for(RationalMatrix x:target) span.add(flatten(x));
        int rank=matrix(span).rank();
        for(RationalMatrix x:module.su2Ideal(from)) {
            List<RationalVector> test=new ArrayList<>(span); test.add(flatten(p.multiply(x).multiply(inverse)));
            if(matrix(test).rank()!=rank) return false;
        }
        return module.su2Ideal(from).size()==rank;
    }
    private static RationalVector flatten(RationalMatrix a) {
        Rational[] v=new Rational[a.rows()*a.columns()];
        for(int r=0;r<a.rows();r++) for(int c=0;c<a.columns();c++) v[r*a.columns()+c]=a.get(r,c);
        return new RationalVector(v);
    }
    private static RationalMatrix matrix(List<RationalVector> rows) {
        Rational[][] a=new Rational[rows.size()][rows.get(0).dimension()];
        for(int r=0;r<a.length;r++) for(int c=0;c<a[r].length;c++) a[r][c]=rows.get(r).get(c);
        return new RationalMatrix(a);
    }
}
