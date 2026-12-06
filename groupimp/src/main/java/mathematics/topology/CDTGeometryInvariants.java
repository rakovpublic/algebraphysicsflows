package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/** Exact finite 1+1-dimensional simplicial data. Vertex counts are not metric volumes. */
public final class CDTGeometryInvariants {
    private final FiniteCausalTriangulation triangulation;
    private final int numSimplices;
    /** Legacy count-only input cannot determine topology, incidence, or curvature. */
    public CDTGeometryInvariants(int numSimplices) {
        if(numSimplices<0) throw new IllegalArgumentException("Negative simplex count");
        this.numSimplices=numSimplices; triangulation=null;
    }
    public CDTGeometryInvariants(FiniteCausalTriangulation triangulation) {
        this.triangulation=Objects.requireNonNull(triangulation); numSimplices=triangulation.triangleCount();
    }
    private FiniteCausalTriangulation requireGeometry() {
        if(triangulation==null) throw MathFailure.undefined("UNRESOLVED: a simplex count does not specify a causal triangulation");
        return triangulation;
    }
    public Rational getEulerCharacteristic() {
        FiniteCausalTriangulation t=requireGeometry();
        return Rational.of((long)t.vertexCount()-t.edgeCount()+t.triangleCount());
    }
    public List<Rational> getVolumeProfile() {
        List<Rational> result=new ArrayList<>(); for(int v:requireGeometry().volumeProfile()) result.add(Rational.of(v));
        return Collections.unmodifiableList(result);
    }
    public List<RationalMatrix> getTimelikeEdgeStructure() {
        FiniteCausalTriangulation t=requireGeometry(); Rational[][] a=zeros(t.vertexCount(),t.vertexCount());
        for(int[] edge:t.edges()) {
            int i=edge[0],j=edge[1];
            if(t.vertexTime(i)<t.vertexTime(j)) a[i][j]=Rational.ONE;
            else if(t.vertexTime(j)<t.vertexTime(i)) a[j][i]=Rational.ONE;
        }
        return Collections.singletonList(new RationalMatrix(a));
    }
    public List<Rational> getCurvatureCandidates() { throw MathFailure.undefined("UNRESOLVED: metric/angle data and a curvature prescription are required"); }
    /** Boundary maps d1:C1->C0 and d2:C2->C1, with sorted vertex orientation. */
    public List<RationalMatrix> getIncidenceMatrices() {
        FiniteCausalTriangulation t=requireGeometry(); List<int[]> edges=t.edges(); int[][] faces=t.triangles();
        if(edges.isEmpty() || faces.length==0) throw MathFailure.undefined("Zero-sized rational boundary matrices are not represented; use the existing integral chain carrier");
        Rational[][] d1=zeros(t.vertexCount(),edges.size()),d2=zeros(edges.size(),faces.length);
        for(int e=0;e<edges.size();e++) { d1[edges.get(e)[0]][e]=Rational.of(-1); d1[edges.get(e)[1]][e]=Rational.ONE; }
        for(int f=0;f<faces.length;f++) {
            int[] vertices=faces[f].clone(); Arrays.sort(vertices);
            for(int omitted=0;omitted<3;omitted++) {
                int[] edge=new int[2]; int cursor=0;
                for(int v=0;v<3;v++) if(v!=omitted) edge[cursor++]=vertices[v];
                boolean found=false;
                for(int e=0;e<edges.size();e++) if(Arrays.equals(edges.get(e),edge)) { d2[e][f]=Rational.of(omitted%2==0?1:-1); found=true; break; }
                if(!found) throw new IllegalStateException("Face boundary edge missing");
            }
        }
        RationalMatrix b1=new RationalMatrix(d1),b2=new RationalMatrix(d2);
        if(!b1.multiply(b2).isZero()) throw new IllegalStateException("Boundary squared is nonzero");
        return Collections.unmodifiableList(Arrays.asList(b1,b2));
    }
    private static Rational[][] zeros(int rows,int columns) {
        Rational[][] a=new Rational[rows][columns]; for(Rational[] row:a) Arrays.fill(row,Rational.ZERO); return a;
    }
    public int getNumSimplices() { return numSimplices; }
}
