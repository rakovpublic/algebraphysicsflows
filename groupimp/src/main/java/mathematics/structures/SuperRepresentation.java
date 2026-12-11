package mathematics.structures;

import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Finite-dimensional representation of a LieSuperElement.Structure on a Z/2-graded Q-space V (dim<=16):
 * rho(e_i) is homogeneous of parity p_i and rho([x,y])=rho(x)rho(y)-(-1)^{|x||y|}rho(y)rho(x) on all basis pairs.
 * Grading: module basis vector parities.  Signs of tensor products and duals follow the Koszul rule,
 * (x.(v tensor w)) = x.v tensor w + (-1)^{|x||v|} v tensor x.w, (x.f)(v) = -(-1)^{|x||f|} f(x.v).
 */
public final class SuperRepresentation implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=16;
    private final LieSuperElement.Structure algebra;
    private final int[] grading;
    private final List<RationalMatrix> action;
    public SuperRepresentation(LieSuperElement.Structure algebra,int[] grading,List<RationalMatrix> action) {
        this.algebra=Objects.requireNonNull(algebra); int d=grading.length;
        if(d<1||d>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Super representations support dimension 1..16");
        if(action.size()!=algebra.dimension()) throw MathFailure.invalid("One action matrix per basis element is required");
        for(int g:grading) if(g!=0&&g!=1) throw MathFailure.invalid("Module parities are 0 or 1");
        this.grading=grading.clone(); this.action=Collections.unmodifiableList(new ArrayList<>(action));
        for(int i=0;i<action.size();i++) { RationalMatrix m=action.get(i); if(m.rows()!=d||m.columns()!=d) throw MathFailure.invalid("Action matrices must be "+d+"x"+d);
            for(int r=0;r<d;r++) for(int c=0;c<d;c++) if(m.get(r,c).signum()!=0&&grading[r]!=((grading[c]+algebra.parity(i))&1)) throw MathFailure.invalid("rho(e_"+i+") is not homogeneous of parity "+algebra.parity(i)); }
        for(int i=0;i<algebra.dimension();i++) for(int j=0;j<algebra.dimension();j++) {
            RationalMatrix lhs=of(algebra.bracket(ExactLinear.unit(algebra.dimension(),i),ExactLinear.unit(algebra.dimension(),j)));
            RationalMatrix ab=action.get(i).multiply(action.get(j)),ba=action.get(j).multiply(action.get(i));
            RationalMatrix rhs=algebra.parity(i)*algebra.parity(j)==1?ab.add(ba):ab.subtract(ba);
            if(!lhs.equals(rhs)) throw MathFailure.invalid("Representation relation fails on ("+i+","+j+")");
        }
    }
    /** Tensor layout [n+1,d,d]: slice 0 is the diagonal +/-1 grading operator, slices 1..n are rho(e_i). */
    public static SuperRepresentation fromTensor(LieSuperElement.Structure g,RationalTensor t) {
        List<Integer> s=t.shape(); if(s.size()!=3||s.get(0)!=g.dimension()+1||!s.get(1).equals(s.get(2))) throw MathFailure.invalid("Representation tensor shape is [n+1,d,d] with grading operator first");
        int d=s.get(1); int[] gr=new int[d];
        for(int r=0;r<d;r++) for(int c=0;c<d;c++) { Rational x=t.get(0,r,c); if(r!=c&&x.signum()!=0) throw MathFailure.invalid("Grading operator must be diagonal"); if(r==c) { if(x.equals(Rational.ONE)) gr[r]=0; else if(x.equals(Rational.of(-1))) gr[r]=1; else throw MathFailure.invalid("Grading operator entries are +1 or -1"); } }
        List<RationalMatrix> a=new ArrayList<>(); for(int k=1;k<=g.dimension();k++) { Rational[][] m=new Rational[d][d]; for(int r=0;r<d;r++) for(int c=0;c<d;c++) m[r][c]=t.get(k,r,c); a.add(new RationalMatrix(m)); }
        return new SuperRepresentation(g,gr,a);
    }
    public RationalTensor toTensor() { int d=dimension(),n=algebra.dimension(); Rational[] e=ExactLinear.zeros((n+1)*d*d); for(int r=0;r<d;r++) e[r*d+r]=Rational.of(grading[r]==0?1:-1); for(int k=0;k<n;k++) for(int r=0;r<d;r++) for(int c=0;c<d;c++) e[((k+1)*d+r)*d+c]=action.get(k).get(r,c); return new RationalTensor(new int[]{n+1,d,d},e); }
    public static SuperRepresentation adjoint(LieSuperElement.Structure g) { List<RationalMatrix> a=new ArrayList<>(); for(int i=0;i<g.dimension();i++) a.add(g.adjoint(ExactLinear.unit(g.dimension(),i))); return new SuperRepresentation(g,g.parities(),a); }
    public static SuperRepresentation trivial(LieSuperElement.Structure g,int[] grading) { List<RationalMatrix> a=new ArrayList<>(); for(int i=0;i<g.dimension();i++) a.add(ExactLinear.zeroMatrix(grading.length,grading.length)); return new SuperRepresentation(g,grading,a); }
    /** Defining representation of gl(p|q) in its elementary basis. */
    public static SuperRepresentation definingGl(int p,int q) {
        LieSuperElement.Structure g=LieSuperElement.Structure.gl(p,q); int N=p+q; int[] gr=new int[N]; for(int a=0;a<N;a++) gr[a]=a<p?0:1; List<RationalMatrix> act=new ArrayList<>();
        for(int a=0;a<N;a++) for(int b=0;b<N;b++) { RationalMatrix m=ExactLinear.zeroMatrix(N,N); Rational[][] x=new Rational[N][N]; for(int r=0;r<N;r++) for(int c=0;c<N;c++) x[r][c]=(r==a&&c==b)?Rational.ONE:Rational.ZERO; act.add(new RationalMatrix(x)); }
        return new SuperRepresentation(g,gr,act);
    }
    public LieSuperElement.Structure algebra() { return algebra; }
    public int dimension() { return grading.length; }
    public int[] grading() { return grading.clone(); }
    public List<RationalMatrix> action() { return action; }
    public int superDimension() { int s=0; for(int g:grading) s+=g==0?1:-1; return s; }
    public RationalMatrix of(RationalVector x) { RationalMatrix m=ExactLinear.zeroMatrix(dimension(),dimension()); for(int i=0;i<x.dimension();i++) if(x.get(i).signum()!=0) m=m.add(action.get(i).scale(x.get(i))); return m; }
    private RationalMatrix parityOperator() { int d=dimension(); Rational[][] a=new Rational[d][d]; for(int r=0;r<d;r++) for(int c=0;c<d;c++) a[r][c]=r!=c?Rational.ZERO:Rational.of(grading[r]==0?1:-1); return new RationalMatrix(a); }
    private void sameAlgebra(SuperRepresentation b) { if(!algebra.equals(b.algebra)) throw MathFailure.undefined("Representations of different Lie superalgebras"); }
    public SuperRepresentation tensor(SuperRepresentation b) {
        sameAlgebra(b); int d=dimension()*b.dimension(); if(d>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Tensor product exceeds dimension 16");
        int[] gr=new int[d]; for(int i=0;i<dimension();i++) for(int j=0;j<b.dimension();j++) gr[i*b.dimension()+j]=(grading[i]+b.grading[j])&1;
        List<RationalMatrix> act=new ArrayList<>(); RationalMatrix P=parityOperator();
        for(int k=0;k<algebra.dimension();k++) { RationalMatrix second=ExactLinear.kronecker(algebra.parity(k)==1?P:RationalMatrix.identity(dimension()),b.action.get(k)); act.add(ExactLinear.kronecker(action.get(k),RationalMatrix.identity(b.dimension())).add(second)); }
        return new SuperRepresentation(algebra,gr,act);
    }
    public SuperRepresentation directSum(SuperRepresentation b) {
        sameAlgebra(b); int d1=dimension(),d=d1+b.dimension(); if(d>MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Direct sum exceeds dimension 16");
        int[] gr=new int[d]; for(int i=0;i<d;i++) gr[i]=i<d1?grading[i]:b.grading[i-d1]; List<RationalMatrix> act=new ArrayList<>();
        for(int k=0;k<algebra.dimension();k++) { Rational[][] a=new Rational[d][d]; for(int r=0;r<d;r++) for(int c=0;c<d;c++) a[r][c]=(r<d1&&c<d1)?action.get(k).get(r,c):(r>=d1&&c>=d1)?b.action.get(k).get(r-d1,c-d1):Rational.ZERO; act.add(new RationalMatrix(a)); }
        return new SuperRepresentation(algebra,gr,act);
    }
    /** Dual module in the dual basis: matrix entries M_ij=-(-1)^{p_k * grading_j} rho_k[j][i]. */
    public SuperRepresentation dual() {
        int d=dimension(); List<RationalMatrix> act=new ArrayList<>();
        for(int k=0;k<algebra.dimension();k++) { Rational[][] a=new Rational[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) { Rational x=action.get(k).get(j,i).negate(); a[i][j]=(algebra.parity(k)*grading[j]==1)?x.negate():x; } act.add(new RationalMatrix(a)); }
        return new SuperRepresentation(algebra,grading,act);
    }
    /** Basis (as matrices) of parity-p intertwiners T:V->W with T rho_V(x) = (-1)^{p|x|} rho_W(x) T. */
    public List<RationalMatrix> intertwiners(SuperRepresentation w,int parity) {
        sameAlgebra(w); int m=w.dimension(),n=dimension(); List<int[]> vars=new ArrayList<>();
        for(int r=0;r<m;r++) for(int c=0;c<n;c++) if(w.grading[r]==((grading[c]+parity)&1)) vars.add(new int[]{r,c});
        if(vars.isEmpty()) return Collections.emptyList();
        Rational[][] eq=new Rational[algebra.dimension()*m*n][vars.size()];
        for(int k=0;k<algebra.dimension();k++) { boolean flip=parity*algebra.parity(k)==1;
            for(int r=0;r<m;r++) for(int c=0;c<n;c++) { int row=(k*m+r)*n+c;
                for(int v=0;v<vars.size();v++) { int a=vars.get(v)[0],b=vars.get(v)[1];
                    Rational x=Rational.ZERO; if(a==r) x=x.add(action.get(k).get(b,c)); if(b==c) { Rational y=w.action.get(k).get(r,a); x=flip?x.add(y):x.subtract(y); } eq[row][v]=x; } } }
        List<RationalMatrix> out=new ArrayList<>();
        for(RationalVector s:ExactLinear.nullspace(eq,vars.size())) { Rational[][] t=new Rational[m][n]; for(Rational[] row:t) Arrays.fill(row,Rational.ZERO); for(int v=0;v<vars.size();v++) t[vars.get(v)[0]][vars.get(v)[1]]=s.get(v); out.add(new RationalMatrix(t)); }
        return out;
    }
    /** Smallest graded submodule containing the homogeneous components of v. */
    public List<RationalVector> generatedSubmodule(RationalVector v) {
        int d=dimension(); List<RationalVector> cur=new ArrayList<>();
        for(int q=0;q<2;q++) { Rational[] c=ExactLinear.zeros(d); boolean any=false; for(int i=0;i<d;i++) if(grading[i]==q&&v.get(i).signum()!=0) { c[i]=v.get(i); any=true; } if(any) cur.add(new RationalVector(c)); }
        cur=ExactLinear.basis(cur,d);
        while(true) { List<RationalVector> nx=new ArrayList<>(cur); for(RationalVector x:cur) for(RationalMatrix a:action) nx.add(a.multiply(x)); nx=ExactLinear.basis(nx,d); if(nx.size()==cur.size()) return cur; cur=nx; }
    }
    public boolean isSubmodule(List<RationalVector> basis) {
        int d=dimension(); for(RationalVector v:basis) { int p=-2; for(int i=0;i<d;i++) if(v.get(i).signum()!=0) { if(p==-2) p=grading[i]; else if(p!=grading[i]) return false; } }
        for(RationalVector v:basis) for(RationalMatrix a:action) if(!ExactLinear.inSpan(basis,a.multiply(v),d)) return false; return true;
    }
    /** Quotient module V/U for a graded submodule U (homogeneous basis), complement by standard vectors. */
    public SuperRepresentation quotient(List<RationalVector> sub) {
        int d=dimension(); if(!isSubmodule(sub)) throw MathFailure.undefined("Not a graded submodule with homogeneous basis");
        List<RationalVector> basis=new ArrayList<>(ExactLinear.basis(sub,d)); int k0=basis.size(); List<Integer> comp=new ArrayList<>();
        for(int i=0;i<d;i++) if(!ExactLinear.inSpan(basis,ExactLinear.unit(d,i),d)) { basis.add(ExactLinear.unit(d,i)); comp.add(i); }
        int q=comp.size(); if(q==0) throw MathFailure.undefined("Quotient by the whole module is zero"); int[] gr=new int[q]; for(int a=0;a<q;a++) gr[a]=grading[comp.get(a)];
        List<RationalMatrix> act=new ArrayList<>();
        for(RationalMatrix a:action) { Rational[][] m=new Rational[q][q]; for(int c=0;c<q;c++) { RationalVector x=ExactLinear.coordinates(basis,a.multiply(ExactLinear.unit(d,comp.get(c))),d); for(int r=0;r<q;r++) m[r][c]=x.get(k0+r); } act.add(new RationalMatrix(m)); }
        return new SuperRepresentation(algebra,gr,act);
    }
    /** Dimension of the associative envelope (unital algebra generated by all rho(e_i)). */
    public int envelopeDimension() {
        int d=dimension(); List<RationalVector> span=new ArrayList<>(); span.add(LieSuperElement.Structure.flatten(RationalMatrix.identity(d)));
        List<RationalMatrix> basis=new ArrayList<>(); basis.add(RationalMatrix.identity(d)); int r=1;
        for(int i=0;i<basis.size();i++) for(RationalMatrix a:action) { RationalMatrix p=a.multiply(basis.get(i)); RationalVector f=LieSuperElement.Structure.flatten(p); if(!ExactLinear.inSpan(span,f,d*d)) { span.add(f); basis.add(p); r++; } }
        return r;
    }
    /** Burnside: absolutely irreducible (over an algebraic closure, ignoring grading) iff the envelope is all of End(V). */
    public boolean absolutelyIrreducible() { return envelopeDimension()==dimension()*dimension(); }
    /** A proper nonzero graded submodule generated by a basis vector or an envelope kernel/eigen vector; null if none found. */
    public List<RationalVector> properSubmoduleWitness() {
        int d=dimension(); List<RationalVector> candidates=new ArrayList<>(); for(int i=0;i<d;i++) candidates.add(ExactLinear.unit(d,i));
        for(RationalMatrix a:action) for(RationalVector v:a.nullspace()) candidates.add(v);
        for(RationalMatrix a:action) for(Rational e:a.rationalEigenvalues()) candidates.addAll(a.eigenspace(e));
        for(RationalVector v:candidates) { if(ExactLinear.isZero(v)) continue; List<RationalVector> s=generatedSubmodule(v); if(!s.isEmpty()&&s.size()<d) return s; }
        // Joint kernel of all actions is a submodule (trivial part).
        return null;
    }
    /** Weight table for simultaneously diagonal (in the module basis) even Cartan elements: rows (weights..., parity). */
    public RationalMatrix weights(List<Integer> cartan) {
        int d=dimension(); Rational[][] out=new Rational[d][cartan.size()+1];
        for(int h=0;h<cartan.size();h++) { int i=cartan.get(h); if(i<0||i>=algebra.dimension()||algebra.parity(i)!=0) throw MathFailure.undefined("Cartan indices must be even basis elements");
            RationalMatrix a=action.get(i); for(int r=0;r<d;r++) for(int c=0;c<d;c++) if(r!=c&&a.get(r,c).signum()!=0) throw MathFailure.undefined("Cartan element is not diagonal in the module basis"); for(int r=0;r<d;r++) out[r][h]=a.get(r,r); }
        for(int r=0;r<d;r++) out[r][cartan.size()]=Rational.of(grading[r]);
        return new RationalMatrix(out);
    }
    @Override public boolean equals(Object o) { if(!(o instanceof SuperRepresentation)) return false; SuperRepresentation s=(SuperRepresentation)o; return algebra.equals(s.algebra)&&Arrays.equals(grading,s.grading)&&action.equals(s.action); }
    @Override public int hashCode() { return Objects.hash(algebra,Arrays.hashCode(grading),action); }
    @Override public String toString() { return "SuperRep(dim="+dimension()+",sdim="+superDimension()+","+algebra+")"; }
}
