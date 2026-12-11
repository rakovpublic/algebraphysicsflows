package mathematics.structures;

import mathematics.numbers.Rational;
import mathematics.linear.*;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Q[G] and Q^G, for an explicitly validated finite multiplication table with identity 0. */
public final class FiniteGroupHopf implements Serializable {
    private static final long serialVersionUID=1L;
    private final int[][] table;
    private final int[] inverses;
    private final boolean functions;
    private final RationalVector coefficients;
    public FiniteGroupHopf(int[][] multiplication,boolean functions,RationalVector coefficients) {
        Objects.requireNonNull(multiplication); int n=multiplication.length;
        if(n<1) throw MathFailure.invalid("A finite group is nonempty");
        if(n>32) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Finite group table capped at 32");
        table=new int[n][n]; inverses=new int[n]; Arrays.fill(inverses,-1);
        for(int i=0;i<n;i++) {
            if(multiplication[i].length!=n) throw MathFailure.invalid("Group table must be square");
            for(int j=0;j<n;j++) {
                int k=multiplication[i][j]; if(k<0||k>=n) throw MathFailure.invalid("Group table not closed"); table[i][j]=k;
            }
        }
        for(int i=0;i<n;i++) {
            if(table[0][i]!=i||table[i][0]!=i) throw MathFailure.invalid("Group identity must be 0");
            for(int j=0;j<n;j++) {
                if(table[i][j]==0&&table[j][i]==0) inverses[i]=j;
                for(int k=0;k<n;k++) if(table[table[i][j]][k]!=table[i][table[j][k]]) throw MathFailure.invalid("Group table is not associative");
            }
            if(inverses[i]<0) throw MathFailure.invalid("Missing group inverse");
        }
        this.functions=functions; this.coefficients=Objects.requireNonNull(coefficients);
        if(coefficients.dimension()!=n) throw MathFailure.invalid("Hopf coefficient dimension mismatch");
    }
    private FiniteGroupHopf(FiniteGroupHopf a,boolean functions,RationalVector c) { table=a.table; inverses=a.inverses; this.functions=functions; coefficients=c; }
    public int dimension() { return table.length; }
    public RationalVector coefficients() { return coefficients; }
    public boolean isFunctionAlgebra() { return functions; }
    private FiniteGroupHopf with(RationalVector c) { return new FiniteGroupHopf(this,functions,c); }
    private void compatible(FiniteGroupHopf b) { if(functions!=b.functions||!Arrays.deepEquals(table,b.table)) throw MathFailure.undefined("Hopf structures differ"); }
    public FiniteGroupHopf basis(int index) {
        if(index<0||index>=dimension()) throw MathFailure.undefined("Group basis index outside table");
        Rational[] c=zeros(dimension()); c[index]=Rational.ONE; return with(new RationalVector(c));
    }
    private static Rational[] zeros(int n) { Rational[] c=new Rational[n]; Arrays.fill(c,Rational.ZERO); return c; }
    public FiniteGroupHopf add(FiniteGroupHopf b) { compatible(b); return with(coefficients.add(b.coefficients)); }
    public FiniteGroupHopf scale(Rational r) { return with(coefficients.scale(r)); }
    public FiniteGroupHopf multiply(FiniteGroupHopf b) {
        compatible(b); int n=dimension(); Rational[] c=zeros(n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
            if(functions&&i!=j) continue;
            int k=functions?i:table[i][j]; c[k]=c[k].add(coefficients.get(i).multiply(b.coefficients.get(j)));
        }
        return with(new RationalVector(c));
    }
    public FiniteGroupHopf unit() {
        if(!functions) return basis(0);
        Rational[] c=new Rational[dimension()]; Arrays.fill(c,Rational.ONE); return with(new RationalVector(c));
    }
    public FiniteGroupHopf antipode() {
        Rational[] c=zeros(dimension()); for(int i=0;i<c.length;i++) c[inverses[i]]=coefficients.get(i); return with(new RationalVector(c));
    }
    public Rational counit() {
        if(functions) return coefficients.get(0);
        Rational s=Rational.ZERO; for(int i=0;i<dimension();i++) s=s.add(coefficients.get(i)); return s;
    }
    public RationalTensor coproduct() {
        int n=dimension(); Rational[] c=zeros(n*n);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) c[i*n+j]=functions?coefficients.get(table[i][j]):(i==j?coefficients.get(i):Rational.ZERO);
        return new RationalTensor(new int[]{n,n},c);
    }
    /** Linear dual basis identification, not an algebra or Hopf homomorphism. */
    public FiniteGroupHopf dualCoordinates() { return new FiniteGroupHopf(this,!functions,coefficients); }
    public boolean groupLike() {
        if(!counit().equals(Rational.ONE)) return false;
        RationalTensor d=coproduct();
        for(int i=0;i<dimension();i++) for(int j=0;j<dimension();j++) if(!d.get(i,j).equals(coefficients.get(i).multiply(coefficients.get(j)))) return false;
        return true;
    }
    public boolean primitive() {
        RationalTensor d=coproduct(); RationalVector u=unit().coefficients;
        for(int i=0;i<dimension();i++) for(int j=0;j<dimension();j++) if(!d.get(i,j).equals(coefficients.get(i).multiply(u.get(j)).add(u.get(i).multiply(coefficients.get(j))))) return false;
        return true;
    }
    /** Exhaustive basis checks, using the actual multiplication and coproduct; n<=8. */
    public boolean verifyIdentities() {
        int n=dimension(); if(n>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Hopf validator capped at dimension 8");
        for(int k=0;k<n;k++) {
            FiniteGroupHopf x=basis(k); RationalTensor d=x.coproduct();
            FiniteGroupHopf left=scale(Rational.ZERO),right=scale(Rational.ZERO);
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
                left=left.add(basis(i).antipode().multiply(basis(j)).scale(d.get(i,j)));
                right=right.add(basis(i).multiply(basis(j).antipode()).scale(d.get(i,j)));
            }
            if(!left.equals(unit().scale(x.counit()))||!right.equals(left)) return false;
            for(int i=0;i<n;i++) {
                Rational l=Rational.ZERO,r=Rational.ZERO;
                for(int j=0;j<n;j++) { l=l.add(basis(j).counit().multiply(d.get(j,i))); r=r.add(d.get(i,j).multiply(basis(j).counit())); }
                if(!l.equals(x.coefficients.get(i))||!r.equals(l)) return false;
                for(int j=0;j<n;j++) for(int t=0;t<n;t++) {
                    Rational a=Rational.ZERO,b=Rational.ZERO;
                    for(int s=0;s<n;s++) { a=a.add(d.get(s,t).multiply(basis(s).coproduct().get(i,j))); b=b.add(d.get(i,s).multiply(basis(s).coproduct().get(j,t))); }
                    if(!a.equals(b)) return false;
                }
            }
            for(int h=0;h<n;h++) {
                RationalTensor e=basis(h).coproduct(),expected=x.multiply(basis(h)).coproduct();
                Rational[] out=zeros(n*n);
                for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int a=0;a<n;a++) for(int b=0;b<n;b++) {
                    if(functions&&(i!=a||j!=b)) continue;
                    int u=functions?i:table[i][a],v=functions?j:table[j][b];
                    out[u*n+v]=out[u*n+v].add(d.get(i,j).multiply(e.get(a,b)));
                }
                if(!new RationalTensor(new int[]{n,n},out).equals(expected)) return false;
                if(!x.multiply(basis(h)).counit().equals(x.counit().multiply(basis(h).counit()))) return false;
            }
        }
        RationalTensor du=unit().coproduct(); RationalVector u=unit().coefficients;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!du.get(i,j).equals(u.get(i).multiply(u.get(j)))) return false;
        return unit().counit().equals(Rational.ONE);
    }
    @Override public boolean equals(Object o) { return o instanceof FiniteGroupHopf && functions==((FiniteGroupHopf)o).functions && Arrays.deepEquals(table,((FiniteGroupHopf)o).table) && coefficients.equals(((FiniteGroupHopf)o).coefficients); }
    @Override public int hashCode() { return Objects.hash(Arrays.deepHashCode(table),functions,coefficients); }
    @Override public String toString() { return (functions?"Functions":"GroupAlgebra")+Arrays.deepToString(table)+coefficients; }
}
