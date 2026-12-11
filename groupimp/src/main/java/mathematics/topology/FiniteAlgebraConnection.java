package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.*;
import java.io.Serializable;
import java.util.*;

/** Right connection over B=Q^N, NOT an ordinary derivation of A^N.
 * Edge (r,s): K_rs(U_rs psi_s-psi_r). Links are supplied GL(A) data;
 * binary-product admissibility is separately checked, never inferred from GL.
 * No physical gauge group, chirality, continuum or minimizing action is inferred.
 * See GRAPH_CONNECTIONS_AND_SELECTION_055.md for all contracts.
 */
public final class FiniteAlgebraConnection implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteAlgebraFieldAction action;
    private final List<RationalMatrix> links;
    private final int n,d;
    public FiniteAlgebraConnection(FiniteAlgebraFieldAction action) {
        this.action=Objects.requireNonNull(action); n=action.kernel().rows(); d=action.algebraDimension();
        links=Collections.unmodifiableList(new ArrayList<>(Collections.nCopies(n*n,RationalMatrix.identity(d))));
    }
    private FiniteAlgebraConnection(FiniteAlgebraFieldAction action,List<RationalMatrix> links) {
        this.action=action; n=action.kernel().rows(); d=action.algebraDimension();
        this.links=Collections.unmodifiableList(new ArrayList<>(links));
    }
    public FiniteAlgebraFieldAction action() { return action; }
    public boolean active(int r,int s) { site(r); site(s); return r!=s && action.kernel().get(r,s).signum()!=0; }
    private void site(int r) { if(r<0 || r>=n) throw MathFailure.invalid("Site outside this connection"); }
    private void invertible(RationalMatrix u) {
        if(u.rows()!=d || u.columns()!=d) throw MathFailure.invalid("Transport must act on the actual fibre dimension");
        if(!u.equals(RationalMatrix.identity(d)) && u.rank()!=d) throw MathFailure.invalid("Transport must be invertible");
    }
    public RationalMatrix transport(int r,int s) {
        if(!active(r,s)) throw MathFailure.invalid("No transport on a diagonal or absent edge");
        return links.get(r*n+s);
    }
    public FiniteAlgebraConnection withTransport(int r,int s,RationalMatrix u) {
        if(!active(r,s)) throw MathFailure.invalid("Cannot install a link on an absent edge");
        invertible(u); List<RationalMatrix> out=new ArrayList<>(links); out.set(r*n+s,u);
        return new FiniteAlgebraConnection(action,out);
    }
    /** N^2 consecutive d-by-d blocks, row order (r,s). Inactive blocks must be I. */
    public FiniteAlgebraConnection withLinks(RationalMatrix table) {
        if(table.rows()!=n*n*d || table.columns()!=d) throw MathFailure.invalid("Link table must be (N^2 d)-by-d");
        List<RationalMatrix> out=new ArrayList<>(); RationalMatrix id=RationalMatrix.identity(d);
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) {
            RationalMatrix u=block(table,(r*n+s)*d);
            if(active(r,s)) invertible(u); else if(!u.equals(id)) throw MathFailure.invalid("Inactive link blocks must be identity");
            out.add(u);
        }
        return new FiniteAlgebraConnection(action,out);
    }
    public RationalMatrix linkTable() {
        Rational[][] out=new Rational[n*n*d][d];
        for(int e=0;e<n*n;e++) for(int i=0;i<d;i++) for(int j=0;j<d;j++) out[e*d+i][j]=links.get(e).get(i,j);
        return new RationalMatrix(out);
    }
    private RationalMatrix block(RationalMatrix table,int start) {
        Rational[][] out=new Rational[d][d];
        for(int i=0;i<d;i++) for(int j=0;j<d;j++) out[i][j]=table.get(start+i,j);
        return new RationalMatrix(out);
    }
    private static Rational[][] zeros(int r,int c) {
        Rational[][] out=new Rational[r][c]; for(Rational[] row:out) Arrays.fill(row,Rational.ZERO); return out;
    }
    /** Weighted scalar first-order differential, padded with zero inactive rows. */
    public RationalMatrix incidence() {
        Rational[][] out=zeros(n*n,n);
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) if(active(r,s)) {
            out[r*n+s][s]=action.kernel().get(r,s); out[r*n+s][r]=action.kernel().get(r,s).negate();
        }
        return new RationalMatrix(out);
    }
    /** Q-linear matrix, input row-major (site,fibre), output row-major (r,s,fibre). */
    public RationalMatrix matrix() {
        Rational[][] out=zeros(n*n*d,n*d);
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) if(active(r,s)) {
            Rational k=action.kernel().get(r,s); RationalMatrix u=links.get(r*n+s);
            for(int i=0;i<d;i++) {
                out[(r*n+s)*d+i][r*d+i]=k.negate();
                for(int j=0;j<d;j++) out[(r*n+s)*d+i][s*d+j]=k.multiply(u.get(i,j));
            }
        }
        return new RationalMatrix(out);
    }
    public RationalMatrix apply(RationalMatrix psi) {
        if(psi.rows()!=n || psi.columns()!=d) throw MathFailure.invalid("Section must be N-by-d");
        Rational[][] out=zeros(n*n,d);
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) if(active(r,s)) {
            RationalVector value=links.get(r*n+s).multiply(psi.row(s)); Rational k=action.kernel().get(r,s);
            for(int j=0;j<d;j++) out[r*n+s][j]=k.multiply(value.get(j).subtract(psi.get(r,j)));
        }
        return new RationalMatrix(out);
    }
    /** Declared coordinate positive form only; invariant under orthogonal frames. */
    public Rational coordinateEnergy(RationalMatrix psi) {
        RationalMatrix value=apply(psi); Rational out=Rational.ZERO;
        for(int i=0;i<value.rows();i++) for(int j=0;j<d;j++) out=out.add(value.get(i,j).pow(2));
        return out;
    }
    /** Task108/P1: orthogonal projector onto parallel imaginary O-sections.
     * Coordinates are (site, imaginary coordinate 1..7). Every active directed
     * edge imposes all EIGHT equations U_rs u_s=u_r; scalar leakage is not dropped.
     * No product compatibility, orthogonality, spin lift or unit section is assumed.
     * On a connected graph with orthogonal product-compatible links the real unit
     * sections form a sphere in the holonomy-fixed space. A one-dimensional space
     * selects only an unoriented axis, never a preferred sign. DAO only. */
    public RationalMatrix octonionParallelImaginaryProjector() {
        if(d!=8 || action.route()!=CCDRFinitePath.AlgebraicRoute.DAO)
            throw MathFailure.invalid("Parallel imaginary-unit audit is specific to the actual octonion route");
        int edges=0;
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) if(active(r,s)) edges++;
        Rational[][] equations=zeros(Math.max(1,edges*8),n*7); int row=0;
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) if(active(r,s)) {
            RationalMatrix u=links.get(r*n+s);
            for(int i=0;i<8;i++) {
                for(int j=1;j<8;j++) equations[row][s*7+j-1]=u.get(i,j);
                if(i>0) equations[row][r*7+i-1]=equations[row][r*7+i-1].subtract(Rational.ONE);
                row++;
            }
        }
        List<RationalVector> basis=new RationalMatrix(equations).nullspace();
        if(basis.isEmpty()) return new RationalMatrix(zeros(n*7,n*7));
        Rational[][] values=zeros(n*7,basis.size());
        for(int j=0;j<basis.size();j++) for(int i=0;i<n*7;i++) values[i][j]=basis.get(j).get(i);
        RationalMatrix b=new RationalMatrix(values);
        return b.multiply(b.transpose().multiply(b).inverse()).multiply(b.transpose());
    }
    /** N stacked invertible d-by-d site frames. U'=G_r U G_s^-1. */
    public FiniteAlgebraConnection gaugeTransform(RationalMatrix frames) {
        if(frames.rows()!=n*d || frames.columns()!=d) throw MathFailure.invalid("Frames must be (N d)-by-d");
        List<RationalMatrix> gs=new ArrayList<>(),inverses=new ArrayList<>();
        for(int r=0;r<n;r++) { RationalMatrix g=block(frames,r*d); invertible(g); gs.add(g); inverses.add(g.inverse()); }
        List<RationalMatrix> out=new ArrayList<>(links);
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) if(active(r,s))
            out.set(r*n+s,gs.get(r).multiply(links.get(r*n+s)).multiply(inverses.get(s)));
        return new FiniteAlgebraConnection(action,out);
    }
    /** Vec(Q) of exactly three integral site labels, with all three directed edges. */
    public RationalMatrix triangleCurvature(RationalVector indices) {
        if(indices.dimension()!=3) throw MathFailure.invalid("Exactly three integral indices required");
        int[] v=new int[3];
        for(int i=0;i<3;i++) {
            Rational x=indices.get(i);
            if(!x.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("Integral site labels required");
            try { v[i]=x.numerator().intValueExact(); } catch(ArithmeticException e) { throw MathFailure.invalid("Index outside integer range"); }
        }
        return transport(v[0],v[1]).multiply(transport(v[1],v[2])).subtract(transport(v[0],v[2]));
    }
    private RationalVector basis(int i) { Rational[] out=new Rational[d]; Arrays.fill(out,Rational.ZERO); out[i]=Rational.ONE; return new RationalVector(out); }
    private RationalVector product(RationalVector a,RationalVector b) {
        if(action.route()==CCDRFinitePath.AlgebraicRoute.TWO_TIER)
            return RationalDixonZ2.fromVector(a).multiply(RationalDixonZ2.fromVector(b)).toVector();
        Rational[] x=new Rational[8],y=new Rational[8],out=new Rational[8];
        for(int i=0;i<8;i++) { x[i]=a.get(i); y[i]=b.get(i); }
        RationalOctonion value=new RationalOctonion(x).multiply(new RationalOctonion(y));
        for(int i=0;i<8;i++) out[i]=value.coordinate(i); return new RationalVector(out);
    }
    /** Exact native-product automorphism test. GL transport alone does NOT imply this. */
    public boolean productCompatible() {
        RationalMatrix id=RationalMatrix.identity(d); Set<RationalMatrix> seen=new HashSet<>();
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) if(active(r,s)) {
            RationalMatrix u=links.get(r*n+s); if(u.equals(id) || !seen.add(u)) continue;
            if(!u.multiply(basis(0)).equals(basis(0))) return false;
            for(int i=0;i<d;i++) for(int j=0;j<d;j++)
                if(!u.multiply(product(basis(i),basis(j))).equals(product(u.column(i),u.column(j)))) return false;
        }
        return true;
    }
}
