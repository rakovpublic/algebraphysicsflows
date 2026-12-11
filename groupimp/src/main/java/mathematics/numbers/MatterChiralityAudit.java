package mathematics.numbers;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import java.util.*;

/** Exact graded-kernel audit for SUPPLIED finite D,Gamma.
 * A nonzero finite kernel index is not a derivation of physical Weyl matter.
 * The DA/O complex structure J is not silently substituted for Gamma (J^2=-I).
 */
public final class MatterChiralityAudit {
    private final RationalMatrix dirac,grading;
    public MatterChiralityAudit() { dirac=null; grading=null; }
    public MatterChiralityAudit(RationalMatrix dirac,RationalMatrix grading) {
        if(dirac==null || grading==null || dirac.rows()!=dirac.columns() || grading.rows()!=dirac.rows() || grading.columns()!=dirac.columns()) throw new IllegalArgumentException("Square D and Gamma of matching dimension required");
        if(!grading.multiply(grading).equals(RationalMatrix.identity(dirac.rows()))) throw new IllegalArgumentException("Gamma squared must equal I");
        if(!dirac.multiply(grading).add(grading.multiply(dirac)).isZero()) throw new IllegalArgumentException("D must anticommute with Gamma");
        this.dirac=dirac; this.grading=grading;
    }
    private void requireData() { if(dirac==null) throw MathFailure.undefined("UNRESOLVED: no matter Dirac operator and chirality grading were supplied or derived"); }
    public int zeroModeDimension(int chirality) {
        requireData(); if(chirality!=1 && chirality!=-1) throw new IllegalArgumentException("Chirality must be +/-1");
        int n=dirac.rows(); RationalMatrix eig=grading.subtract(RationalMatrix.identity(n).scale(Rational.of(chirality)));
        Rational[][] equations=new Rational[2*n][n];
        for(int r=0;r<n;r++) for(int c=0;c<n;c++) { equations[r][c]=dirac.get(r,c); equations[n+r][c]=eig.get(r,c); }
        return n-new RationalMatrix(equations).rank();
    }
    public int finiteKernelIndex() { return zeroModeDimension(1)-zeroModeDimension(-1); }
    public boolean isChiral() { return finiteKernelIndex()!=0; }
    public boolean verifyZeroModeChirality() {
        requireData(); return zeroModeDimension(1)+zeroModeDimension(-1)==dirac.columns()-dirac.rank();
    }
    public List<String> identifyDoubling() { throw MathFailure.undefined("UNRESOLVED: finite kernel dimensions alone do not diagnose continuum/lattice fermion doubling"); }
    public List<RationalMatrix> getOccupationBasis() { return DAOModuleDecomposition.model().getOccupationBasis(); }
    public RationalMatrix getComplexStructure() { return DAOModuleDecomposition.model().complexStructure(); }
    public RationalMatrix getDiracOperator() { requireData(); return dirac; }
    public RationalMatrix grading() { requireData(); return grading; }
}
