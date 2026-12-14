package mathematics.geometry;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Session 55 (T1301+). Exact truncated multivariate Taylor jets with rational coefficients, used to compute induced metrics, second fundamental forms, Christoffel symbols and
 * curvature tensors of rationally parametrised hypersurfaces at rational points with no floating point. A jet lives in a {@link Space} of {@code nu} "coordinate" variables
 * (truncated at total degree {@code ku}) and {@code ne} (0 or 1) "deformation" variable epsilon (truncated at degree {@code ke}). Products are truncated exactly; a coordinate
 * derivative of a jet that is exact to coordinate order k is exact to order k - 1 (callers read only the orders they are entitled to). Division requires a non-zero constant term.
 */
public final class ExactJet implements Serializable {
    private static final long serialVersionUID = 1L;
    /** Monomial index space. */
    public static final class Space implements Serializable {
        private static final long serialVersionUID = 1L;
        public final int nu, ne, ku, ke, size;
        final int[][] exps; final Map<String,Integer> index=new HashMap<>(); final int[][] mul; final int[][] dpos; final int[][] dcoef;
        public Space(int nu,int ne,int ku,int ke) {
            if(nu<0||ne<0||ne>1||ku<0||ke<0||nu>6) throw MathFailure.invalid("Jet space: 0 <= nu <= 6, ne in {0, 1}");
            this.nu=nu; this.ne=ne; this.ku=ku; this.ke=ne==0?0:ke;
            List<int[]> l=new ArrayList<>(); enumerate(new int[nu+ne],0,l); exps=l.toArray(new int[0][]); size=exps.length;
            for(int i=0;i<size;i++) index.put(key(exps[i]),i);
            mul=new int[size][size];
            for(int a=0;a<size;a++) for(int b=0;b<size;b++) { int[] s=new int[nu+ne]; for(int v=0;v<s.length;v++) s[v]=exps[a][v]+exps[b][v]; Integer k=index.get(key(s)); mul[a][b]=k==null?-1:k; }
            dpos=new int[nu][size]; dcoef=new int[nu][size];
            for(int v=0;v<nu;v++) for(int a=0;a<size;a++) { if(exps[a][v]==0) { dpos[v][a]=-1; continue; } int[] s=exps[a].clone(); s[v]--; dpos[v][a]=index.get(key(s)); dcoef[v][a]=exps[a][v]; }
        }
        private void enumerate(int[] e,int pos,List<int[]> out) {
            if(pos==e.length) { int su=0; for(int v=0;v<nu;v++) su+=e[v]; if(su<=ku&&(ne==0||e[nu]<=ke)) out.add(e.clone()); return; }
            int cap=pos<nu?ku:ke; for(int d=0;d<=cap;d++) { e[pos]=d; enumerate(e,pos+1,out); } e[pos]=0;
        }
        static String key(int[] e) { StringBuilder b=new StringBuilder(); for(int x:e) b.append(x).append(','); return b.toString(); }
        public int indexOf(int... e) { Integer k=index.get(key(e)); if(k==null) throw MathFailure.invalid("Monomial outside the jet space"); return k; }
        public ExactJet constant(Rational c) { ExactJet j=new ExactJet(this); j.c[0]=c; return j; }
        /** The coordinate u_v = base + t_v (v < nu) or epsilon (v = nu). */
        public ExactJet variable(int v,Rational base) { ExactJet j=constant(base); int[] e=new int[nu+ne]; e[v]=1; Integer k=index.get(key(e)); if(k!=null) j.c[k]=Rational.ONE; return j; }
        public ExactJet zero() { return constant(Rational.ZERO); }
    }
    public final Space sp; final Rational[] c;
    ExactJet(Space sp) { this.sp=sp; c=new Rational[sp.size]; java.util.Arrays.fill(c,Rational.ZERO); }
    public ExactJet add(ExactJet b) { ExactJet r=new ExactJet(sp); for(int i=0;i<sp.size;i++) r.c[i]=c[i].add(b.c[i]); return r; }
    public ExactJet subtract(ExactJet b) { ExactJet r=new ExactJet(sp); for(int i=0;i<sp.size;i++) r.c[i]=c[i].subtract(b.c[i]); return r; }
    public ExactJet negate() { ExactJet r=new ExactJet(sp); for(int i=0;i<sp.size;i++) r.c[i]=c[i].negate(); return r; }
    public ExactJet scale(Rational f) { ExactJet r=new ExactJet(sp); for(int i=0;i<sp.size;i++) r.c[i]=c[i].multiply(f); return r; }
    public ExactJet addConstant(Rational f) { ExactJet r=copy(); r.c[0]=r.c[0].add(f); return r; }
    public ExactJet copy() { ExactJet r=new ExactJet(sp); System.arraycopy(c,0,r.c,0,sp.size); return r; }
    public ExactJet multiply(ExactJet b) {
        ExactJet r=new ExactJet(sp);
        for(int i=0;i<sp.size;i++) { if(c[i].signum()==0) continue; int[] m=sp.mul[i]; for(int j=0;j<sp.size;j++) { int k=m[j]; if(k<0||b.c[j].signum()==0) continue; r.c[k]=r.c[k].add(c[i].multiply(b.c[j])); } }
        return r;
    }
    /** 1 / f = (1 / f0) sum_n (-(f - f0) / f0)^n, exact (the non-constant part is nilpotent in the truncated space). */
    public ExactJet reciprocal() {
        if(c[0].signum()==0) throw MathFailure.undefined("Jet with zero constant term is not invertible");
        Rational f0=c[0]; ExactJet g=copy(); g.c[0]=Rational.ZERO; g=g.scale(Rational.ONE.divide(f0)).negate();
        ExactJet sum=sp.constant(Rational.ONE), pow=sp.constant(Rational.ONE); int nmax=sp.ku+sp.ke+1;
        for(int n=1;n<=nmax;n++) { pow=pow.multiply(g); sum=sum.add(pow); }
        return sum.scale(Rational.ONE.divide(f0));
    }
    public ExactJet divide(ExactJet b) { return multiply(b.reciprocal()); }
    public ExactJet pow(int n) { ExactJet r=sp.constant(Rational.ONE); for(int i=0;i<n;i++) r=r.multiply(this); return r; }
    /** d / d u_v (v < nu). */
    public ExactJet derivative(int v) {
        if(v<0||v>=sp.nu) throw MathFailure.invalid("Derivative only in coordinate variables");
        ExactJet r=new ExactJet(sp); for(int a=0;a<sp.size;a++) { int p=sp.dpos[v][a]; if(p>=0) r.c[p]=r.c[p].add(c[a].multiply(Rational.of(sp.dcoef[v][a]))); } return r;
    }
    /** Value at the base point and epsilon = 0. */
    public Rational value() { return c[0]; }
    /** Coefficient of epsilon^k at the base point (k = 0 for spaces without epsilon). */
    public Rational epsilonCoefficient(int k) { if(sp.ne==0) return k==0?c[0]:Rational.ZERO; if(k>sp.ke) return Rational.ZERO; int[] e=new int[sp.nu+1]; e[sp.nu]=k; return c[sp.indexOf(e)]; }
    /** Coordinate-degree-zero part (a polynomial in epsilon), as a jet. */
    public ExactJet atBasePoint() { ExactJet r=new ExactJet(sp); for(int a=0;a<sp.size;a++) { boolean z=true; for(int v=0;v<sp.nu;v++) z&=sp.exps[a][v]==0; if(z) r.c[a]=c[a]; } return r; }
    public boolean isZeroAtBasePoint() { for(int k=0;k<=sp.ke;k++) if(epsilonCoefficient(k).signum()!=0) return false; return true; }

    // ------------------------------------------------------------------ matrices of jets and curvature
    /** Inverse of a square jet matrix by Gauss-Jordan elimination over the jet ring (pivot: non-zero constant term). */
    public static ExactJet[][] inverse(ExactJet[][] g) {
        int n=g.length; Space sp=g[0][0].sp; ExactJet[][] a=new ExactJet[n][2*n];
        for(int i=0;i<n;i++) for(int j=0;j<2*n;j++) a[i][j]=j<n?g[i][j].copy():sp.constant(j-n==i?Rational.ONE:Rational.ZERO);
        for(int col=0;col<n;col++) {
            int p=-1; for(int r=col;r<n;r++) if(a[r][col].c[0].signum()!=0) { p=r; break; }
            if(p<0) throw MathFailure.undefined("Jet matrix singular at the base point");
            ExactJet[] t=a[p]; a[p]=a[col]; a[col]=t; ExactJet inv=a[col][col].reciprocal();
            for(int j=0;j<2*n;j++) a[col][j]=a[col][j].multiply(inv);
            for(int r=0;r<n;r++) if(r!=col) { ExactJet f=a[r][col]; for(int j=0;j<2*n;j++) a[r][j]=a[r][j].subtract(f.multiply(a[col][j])); }
        }
        ExactJet[][] out=new ExactJet[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) out[i][j]=a[i][j+n]; return out;
    }
    /** Determinant by cofactor expansion (n <= 5). */
    public static ExactJet determinant(ExactJet[][] m) {
        int n=m.length; if(n==1) return m[0][0];
        ExactJet s=m[0][0].sp.zero();
        for(int j=0;j<n;j++) { ExactJet[][] minor=new ExactJet[n-1][n-1]; for(int r=1;r<n;r++) { int cc=0; for(int k=0;k<n;k++) if(k!=j) minor[r-1][cc++]=m[r][k]; }
            ExactJet t=m[0][j].multiply(determinant(minor)); s=j%2==0?s.add(t):s.subtract(t); }
        return s;
    }
    /** Levi-Civita data of a metric given as jets exact to coordinate order 2 (dimension n = nu). Christoffel Gamma[k][i][j] = Gamma^k_{ij}; Riemann R[l][k][i][j] = R^l_{kij}
     *  = d_i Gamma^l_{jk} - d_j Gamma^l_{ik} + Gamma^l_{im} Gamma^m_{jk} - Gamma^l_{jm} Gamma^m_{ik}; Ricci_{kj} = R^i_{kij}; Scal = g^{kj} Ricci_{kj}. */
    public static final class Curvature implements Serializable {
        private static final long serialVersionUID = 1L;
        public final int n; public final ExactJet[][] g, gi; public final ExactJet[][][] gamma; public final ExactJet[][][][] riemannUp, riemannDown; public final ExactJet[][] ricci, einstein; public final ExactJet scal;
        public Curvature(ExactJet[][] g) {
            this.g=g; n=g.length; Space sp=g[0][0].sp; if(sp.nu!=n) throw MathFailure.invalid("Metric dimension must equal the number of coordinate variables");
            gi=inverse(g); ExactJet[][][] dg=new ExactJet[n][n][n]; for(int a=0;a<n;a++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) dg[a][i][j]=g[i][j].derivative(a);
            gamma=new ExactJet[n][n][n]; Rational half=Rational.of(1,2);
            for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { ExactJet s=sp.zero(); for(int l=0;l<n;l++) s=s.add(gi[k][l].multiply(dg[i][j][l].add(dg[j][i][l]).subtract(dg[l][i][j]))); gamma[k][i][j]=s.scale(half); }
            riemannUp=new ExactJet[n][n][n][n];
            for(int l=0;l<n;l++) for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
                ExactJet s=gamma[l][j][k].derivative(i).subtract(gamma[l][i][k].derivative(j));
                for(int m=0;m<n;m++) s=s.add(gamma[l][i][m].multiply(gamma[m][j][k])).subtract(gamma[l][j][m].multiply(gamma[m][i][k]));
                riemannUp[l][k][i][j]=s; }
            riemannDown=new ExactJet[n][n][n][n];
            for(int a=0;a<n;a++) for(int k=0;k<n;k++) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { ExactJet s=sp.zero(); for(int l=0;l<n;l++) s=s.add(g[a][l].multiply(riemannUp[l][k][i][j])); riemannDown[a][k][i][j]=s; }
            ricci=new ExactJet[n][n]; for(int k=0;k<n;k++) for(int j=0;j<n;j++) { ExactJet s=sp.zero(); for(int i=0;i<n;i++) s=s.add(riemannUp[i][k][i][j]); ricci[k][j]=s; }
            ExactJet sc=sp.zero(); for(int k=0;k<n;k++) for(int j=0;j<n;j++) sc=sc.add(gi[k][j].multiply(ricci[k][j])); scal=sc;
            einstein=new ExactJet[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) einstein[i][j]=ricci[i][j].subtract(g[i][j].multiply(scal).scale(half));
        }
    }
}
