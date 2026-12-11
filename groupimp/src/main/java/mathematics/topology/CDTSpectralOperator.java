package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.util.*;

/** Finite simplicial Hodge-Dirac d+d^T, NOT a derived spinor/SM Dirac operator. */
public final class CDTSpectralOperator {
    private final List<RationalMatrix> geometryData;
    private final RationalMatrix diracOperator;
    private final int vertices,edges;
    public CDTSpectralOperator(FiniteCausalTriangulation triangulation) { this(new CDTGeometryInvariants(triangulation).getIncidenceMatrices()); }
    /** Exactly [d1:C1->C0,d2:C2->C1], with d1*d2=0. */
    public CDTSpectralOperator(List<RationalMatrix> boundaries) {
        if(boundaries==null || boundaries.size()!=2) throw new IllegalArgumentException("Supply the two boundary matrices d1,d2");
        RationalMatrix b1=boundaries.get(0),b2=boundaries.get(1);
        if(b1.columns()!=b2.rows() || !b1.multiply(b2).isZero()) throw new IllegalArgumentException("Boundary dimensions differ or d1*d2 is nonzero");
        geometryData=Collections.unmodifiableList(new ArrayList<>(boundaries)); vertices=b1.rows(); edges=b1.columns();
        int n=vertices+edges+b2.columns(); Rational[][] d=new Rational[n][n];
        for(Rational[] row:d) Arrays.fill(row,Rational.ZERO);
        for(int v=0;v<vertices;v++) for(int e=0;e<edges;e++) d[v][vertices+e]=d[vertices+e][v]=b1.get(v,e);
        for(int e=0;e<edges;e++) for(int f=0;f<b2.columns();f++) d[vertices+e][vertices+edges+f]=d[vertices+edges+f][vertices+e]=b2.get(e,f);
        diracOperator=new RationalMatrix(d);
    }
    /** Complete rational spectrum of D^2; reject rather than silently dropping irrational roots. */
    public List<Rational> computeSpectrum() {
        RationalMatrix square=diracOperator.multiply(diracOperator); List<Rational> result=new ArrayList<>();
        for(Rational eigen:square.rationalEigenvalues()) for(int i=0;i<square.eigenvalueMultiplicity(eigen);i++) result.add(eigen);
        if(result.size()!=square.rows()) throw MathFailure.undefined("D^2 has nonrational eigenvalues; full algebraic spectrum is not implemented");
        return Collections.unmodifiableList(result);
    }
    public List<RationalVector> computeEigenvectors() {
        RationalMatrix square=diracOperator.multiply(diracOperator); List<RationalVector> result=new ArrayList<>();
        computeSpectrum(); // require the complete rational spectrum first
        for(Rational eigen:square.rationalEigenvalues()) result.addAll(square.eigenspace(eigen));
        if(result.size()!=square.rows()) throw MathFailure.undefined("A full rational eigenbasis is not available");
        return Collections.unmodifiableList(result);
    }
    /** Checks self-adjointness and anticommutation with cochain-degree parity. */
    public boolean verifySymmetries() {
        if(!diracOperator.equals(diracOperator.transpose())) return false;
        for(int r=0;r<diracOperator.rows();r++) for(int c=0;c<diracOperator.columns();c++) {
            int gr=(r>=vertices && r<vertices+edges)?-1:1,gc=(c>=vertices && c<vertices+edges)?-1:1;
            if(gr==gc && diracOperator.get(r,c).signum()!=0) return false;
        }
        return true;
    }
    public String determineRelationToFiniteDirac() { return "UNRESOLVED: cochain Hodge-Dirac is not identified with a chiral matter Dirac operator"; }
    public RationalMatrix getDiracOperator() { return diracOperator; }
    public List<RationalMatrix> getGeometryData() { return geometryData; }
}
