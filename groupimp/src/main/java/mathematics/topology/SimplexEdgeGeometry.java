package mathematics.topology;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 43 (T976/T977; prompt Tasks 39, 41). Simplex metrics, barycentric data and Whitney 1-form mass matrices determined by
 * exact squared edge lengths (no supplied metric), and the CDT Wick-rotation realisability thresholds derived from them.
 *
 * <p>Vertex 0 is the origin and v_i (i = 1..d) the edge vectors; the Gram metric is G_ij = (l_0i^2 + l_0j^2 - l_ij^2)/2 (polarisation;
 * valid in any signature). Barycentric gradients satisfy g_ij = <d lambda_i, d lambda_j> = (G^-1)_ij for i,j >= 1 and
 * d lambda_0 = -sum_i d lambda_i. With int lambda_a lambda_b = vol (1 + delta_ab)/((d+1)(d+2)), the Whitney 1-forms
 * w_ij = lambda_i d lambda_j - lambda_j d lambda_i have the exact mass matrix
 * <pre>  M_(ij),(kl) / vol = [(1+d_ik) g_jl - (1+d_il) g_jk - (1+d_jk) g_il + (1+d_jl) g_ik] / ((d+1)(d+2)).</pre>
 * Inertia is read off the characteristic polynomial (real-rooted for symmetric matrices; Descartes' rule is then exact).
 * Dihedral angles between the facets opposite vertices a, b satisfy cos theta_ab = -g_ab / sqrt(g_aa g_bb); the certificate
 * reports the exact signed square sign(-g_ab) g_ab^2/(g_aa g_bb).</p>
 */
public final class SimplexEdgeGeometry {
    private SimplexEdgeGeometry() {}

    static int[][] edges(int d) { List<int[]> e=new ArrayList<>(); for(int i=0;i<=d;i++) for(int j=i+1;j<=d;j++) e.add(new int[]{i,j}); return e.toArray(new int[0][]); }
    static Rational sq(Rational[][] l,int i,int j) { return i==j?Rational.ZERO:l[Math.min(i,j)][Math.max(i,j)]; }
    /** Gram metric of the d-simplex from squared edge lengths l[i][j] (i<j). */
    public static RationalMatrix gram(int d,Rational[][] l,int[] verts) {
        int k=verts.length-1; Rational[][] g=new Rational[k][k]; int v0=verts[0];
        for(int i=0;i<k;i++) for(int j=0;j<k;j++) g[i][j]=sq(l,v0,verts[i+1]).add(sq(l,v0,verts[j+1])).subtract(sq(l,verts[i+1],verts[j+1])).multiply(Rational.of(1,2));
        return new RationalMatrix(g);
    }
    /** [#negative, #positive, #zero] eigenvalues of a symmetric rational matrix (exact, Descartes on the real-rooted characteristic polynomial). */
    public static int[] inertia(RationalMatrix m) {
        if(!m.equals(m.transpose())) throw MathFailure.invalid("Inertia requires a symmetric matrix");
        Polynomial p=m.characteristicPolynomial(); int n=m.rows(); int zero=0; while(zero<=n&&p.coefficient(zero).signum()==0) zero++;
        int pos=signChanges(p,zero,false),neg=signChanges(p,zero,true);
        if(pos+neg+zero!=n) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Inertia count mismatch");
        return new int[]{neg,pos,zero};
    }
    private static int signChanges(Polynomial p,int from,boolean negate) { int last=0,c=0; for(int i=from;i<=p.degree();i++) { int s=p.coefficient(i).signum(); if(negate&&i%2==1) s=-s; if(s==0) continue; if(last!=0&&s!=last) c++; last=s; } return c; }

    /**
     * Input [d, l_01, l_02, ..., l_{d-1,d}] (squared edge lengths in lexicographic pair order, any signs). Rows, width max(8, E):
     * 0: [d, det G, vol^2 = det G/(d!)^2, #neg G, #pos G, flag(every face Gram positive definite: Euclidean simplex), #neg M, #pos M];
     * 1..d+1: barycentric gradient Gram g (rows a = 0..d);
     * d+2..d+1+E: Whitney mass matrix M/vol (E = number of edges);
     * then d+1 rows of signed squared dihedral cosines sign(-g_ab) g_ab^2/(g_aa g_bb) (diagonal 1).
     */
    public static RationalMatrix whitneyCertificate(Rational[] in) {
        if(in.length<1) throw MathFailure.invalid("Supply [d, squared edge lengths]");
        if(!in[0].denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("d must be an integer");
        int d=in[0].numerator().intValueExact(); if(d<1||d>6) throw MathFailure.invalid("Simplex dimension 1..6");
        int[][] E=edges(d); if(in.length!=1+E.length) throw MathFailure.invalid("Expected "+E.length+" squared edge lengths for d = "+d);
        Rational[][] l=new Rational[d+1][d+1]; for(int k=0;k<E.length;k++) l[E[k][0]][E[k][1]]=in[1+k];
        int[] all=new int[d+1]; for(int i=0;i<=d;i++) all[i]=i;
        RationalMatrix G=gram(d,l,all); Rational det=G.determinant(); if(det.signum()==0) throw MathFailure.undefined("Degenerate simplex (det G = 0)");
        int[] inG=inertia(G); boolean euclid=allFacesPositive(d,l);
        RationalMatrix Gi=G.inverse(); Rational[][] g=new Rational[d+1][d+1];
        for(int a=0;a<=d;a++) for(int b=0;b<=d;b++) { Rational s=Rational.ZERO;
            if(a>0&&b>0) s=Gi.get(a-1,b-1); else if(a==0&&b==0) { for(int i=0;i<d;i++) for(int j=0;j<d;j++) s=s.add(Gi.get(i,j)); }
            else { int c=a==0?b:a; for(int i=0;i<d;i++) s=s.subtract(Gi.get(i,c-1)); }
            g[a][b]=s; }
        int ne=E.length; Rational[][] M=new Rational[ne][ne]; Rational norm=Rational.of(1,(long)(d+1)*(d+2));
        for(int p=0;p<ne;p++) for(int q=0;q<ne;q++) { int i=E[p][0],j=E[p][1],k=E[q][0],m=E[q][1];
            Rational v=one(i,k).multiply(g[j][m]).subtract(one(i,m).multiply(g[j][k])).subtract(one(j,k).multiply(g[i][m])).add(one(j,m).multiply(g[i][k]));
            M[p][q]=v.multiply(norm); }
        RationalMatrix Mm=new RationalMatrix(M); int[] inM=inertia(Mm);
        long fact=1; for(int i=2;i<=d;i++) fact*=i;
        int width=Math.max(8,Math.max(ne,d+1)); List<Rational[]> rows=new ArrayList<>();
        rows.add(fit(new Rational[]{Rational.of(d),det,det.divide(Rational.of(fact*fact)),Rational.of(inG[0]),Rational.of(inG[1]),euclid?Rational.ONE:Rational.ZERO,Rational.of(inM[0]),Rational.of(inM[1])},width));
        for(int a=0;a<=d;a++) rows.add(fit(g[a],width));
        for(int p=0;p<ne;p++) rows.add(fit(M[p],width));
        for(int a=0;a<=d;a++) { Rational[] r=new Rational[d+1]; for(int b=0;b<=d;b++) { if(a==b) { r[b]=Rational.ONE; continue; } Rational den=g[a][a].multiply(g[b][b]); if(den.signum()==0) { r[b]=Rational.ZERO; continue; }
            Rational c2=g[a][b].multiply(g[a][b]).divide(den); r[b]=g[a][b].signum()>0?c2.negate():c2; } rows.add(fit(r,width)); }
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    private static Rational one(int a,int b) { return a==b?Rational.of(2):Rational.ONE; }
    private static Rational[] fit(Rational[] v,int w) { Rational[] r=new Rational[w]; Arrays.fill(r,Rational.ZERO); System.arraycopy(v,0,r,0,v.length); return r; }
    static boolean allFacesPositive(int d,Rational[][] l) {
        for(int mask=1;mask<(1<<(d+1));mask++) { int c=Integer.bitCount(mask); if(c<2) continue; int[] v=new int[c]; int t=0; for(int i=0;i<=d;i++) if((mask>>i&1)==1) v[t++]=i;
            RationalMatrix g=gram(d,l,v); if(inertia(g)[1]!=c-1) return false; }
        return true;
    }

    /** Squared edge lengths of a CDT (k, d+1-k) simplex: vertices 0..k-1 on slice t, k..d on slice t+1; spatial = 1, timelike = tl. */
    public static Rational[][] cdtLengths(int d,int k,Rational tl) {
        if(d<1||d>6||k<1||k>d) throw MathFailure.invalid("Need 1 <= k <= d <= 6 (both slices occupied)");
        Rational[][] l=new Rational[d+1][d+1]; for(int i=0;i<=d;i++) for(int j=i+1;j<=d;j++) l[i][j]=((i<k)==(j<k))?Rational.ONE:tl; return l;
    }
    /**
     * Wick-rotation realisability of a CDT (k, d+1-k) simplex with Euclidean timelike squared length alpha (spatial 1). Every face Gram
     * determinant is a polynomial in alpha (degree <= face dimension); it is reconstructed exactly by Lagrange interpolation at integer
     * nodes and factored. The simplex is a non-degenerate Euclidean simplex iff every face determinant is positive; the threshold is the
     * largest rational root among the face polynomials (irrational roots are refused). Input [d, k]. Rows (8 columns):
     * 0: [d, k, threshold numerator, threshold denominator, #faces, max polynomial degree, flag(all faces positive at threshold + 1/1000),
     *     flag(some face determinant vanishes at threshold)];
     * 1: [#neg, #pos of the Lorentzian Gram (timelike = -1), flag(exactly one negative direction), Lorentzian det G, flag(all face dets linear), 0, 0, 0].
     */
    public static RationalMatrix cdtWickThreshold(int d,int k) {
        cdtLengths(d,k,Rational.ONE); int faces=0,maxDeg=0; Rational thr=null; boolean linear=true;
        for(int mask=1;mask<(1<<(d+1));mask++) { int c=Integer.bitCount(mask); if(c<2) continue; faces++; int[] v=new int[c]; int t=0; for(int i=0;i<=d;i++) if((mask>>i&1)==1) v[t++]=i;
            int deg=c-1; Rational[] xs=new Rational[deg+1],ys=new Rational[deg+1];
            for(int q=0;q<=deg;q++) { xs[q]=Rational.of(q+1); ys[q]=gram(d,cdtLengths(d,k,xs[q]),v).determinant(); }
            Polynomial p=lagrange(xs,ys); maxDeg=Math.max(maxDeg,p.degree()); if(p.degree()>1) linear=false;
            if(p.degree()>=1) { List<Rational> roots=p.rationalRoots(); int real=0; for(Rational r:roots) real+=p.rootMultiplicity(r);
                if(real!=p.degree()) throw MathFailure.undefined("Face determinant has irrational roots; threshold not exact");
                for(Rational r:roots) if(thr==null||r.compareTo(thr)>0) thr=r; } }
        if(thr==null) throw MathFailure.undefined("No alpha-dependent face");
        Rational above=thr.add(Rational.of(1,1000)); boolean posAbove=allFacesPositive(d,cdtLengths(d,k,above)); boolean vanish=false;
        for(int mask=1;mask<(1<<(d+1));mask++) { int c=Integer.bitCount(mask); if(c<2) continue; int[] v=new int[c]; int t=0; for(int i=0;i<=d;i++) if((mask>>i&1)==1) v[t++]=i; if(gram(d,cdtLengths(d,k,thr),v).determinant().signum()==0) vanish=true; }
        int[] all=new int[d+1]; for(int i=0;i<=d;i++) all[i]=i; RationalMatrix gl=gram(d,cdtLengths(d,k,Rational.of(-1)),all); int[] in=inertia(gl);
        return new RationalMatrix(new Rational[][]{
            {Rational.of(d),Rational.of(k),Rational.of(thr.numerator()),Rational.of(thr.denominator()),Rational.of(faces),Rational.of(maxDeg),posAbove?Rational.ONE:Rational.ZERO,vanish?Rational.ONE:Rational.ZERO},
            {Rational.of(in[0]),Rational.of(in[1]),in[0]==1?Rational.ONE:Rational.ZERO,gl.determinant(),linear?Rational.ONE:Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    static Polynomial lagrange(Rational[] xs,Rational[] ys) {
        Polynomial out=Polynomial.ZERO; int n=xs.length;
        for(int i=0;i<n;i++) { Polynomial term=new Polynomial(ys[i]); for(int j=0;j<n;j++) { if(j==i) continue; Rational den=xs[i].subtract(xs[j]);
            term=term.multiply(new Polynomial(xs[j].negate().divide(den),Rational.ONE.divide(den))); } out=out.add(term); }
        return out;
    }
    /**
     * Equilateral flat-space Regge data for regular d-simplices: cos theta = 1/d exactly; the number k of simplices around a (d-2)-face
     * with positive deficit 2 pi - k theta is floor(2 pi / theta) (theta = arccos(1/d)), certified with a double-precision margin.
     * Returns [d, cos num, cos den, kmax, flag(margin > 1e-9), flag(2 pi/theta not an integer, so no flat equilateral tiling around a hinge)].
     */
    public static Rational[] equilateralDeficit(int d) {
        if(d<2||d>6) throw MathFailure.invalid("d in 2..6");
        Rational[][] l=new Rational[d+1][d+1]; for(int i=0;i<=d;i++) for(int j=i+1;j<=d;j++) l[i][j]=Rational.ONE;
        Rational[] in=new Rational[1+d*(d+1)/2]; in[0]=Rational.of(d); for(int k=1;k<in.length;k++) in[k]=Rational.ONE;
        RationalMatrix c=whitneyCertificate(in); int base=1+(d+1)+d*(d+1)/2; Rational c2=c.get(base,1); // signed cos^2 between facets 0 and 1
        if(!c2.equals(Rational.of(1,(long)d*d))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Equilateral dihedral cosine mismatch: "+c2);
        double theta=Math.acos(1.0/d),ratio=2*Math.PI/theta; long kmax=(long)Math.floor(ratio); double margin=Math.min(ratio-kmax,kmax+1-ratio);
        return new Rational[]{Rational.of(d),Rational.ONE,Rational.of(d),Rational.of(kmax),margin>1e-9?Rational.ONE:Rational.ZERO,margin>1e-9?Rational.ONE:Rational.ZERO};
    }
}
