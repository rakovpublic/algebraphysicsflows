package mathematics.geometry;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * A3: finite atlas of a d-dimensional manifold (d<=4) with rational-function transition maps, an exact Riemannian
 * metric and orthonormal (co)frames in every chart, optional spin lifts of the frame transitions, and the exact
 * tensor calculus (Christoffel symbols, Riemann/Ricci/scalar curvature) needed by the spin-geometry layer.
 * Every chart carries a rational sample point; every overlap is declared connected (a structural hypothesis recorded
 * in the evidence, e.g. "S^2 minus finitely many points").  Deck transformations of a quotient presentation R^d/Gamma
 * are allowed as self-transitions (from == to).
 */
public final class ChartAtlas implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class Chart implements Serializable {
        private static final long serialVersionUID=1L;
        public final String name; final RationalFunction[][] g,frame,coframe; final RationalVector sample;
        /** frame[a][mu] = E_a^mu, coframe[a][mu] = e^a_mu. */
        public Chart(String name,RationalFunction[][] metric,RationalFunction[][] frame,RationalFunction[][] coframe,RationalVector sample) { this.name=name; g=metric; this.frame=frame; this.coframe=coframe; this.sample=sample; }
        public RationalFunction metric(int i,int j) { return g[i][j]; }
        public RationalFunction frame(int a,int mu) { return frame[a][mu]; }
        public RationalFunction coframe(int a,int mu) { return coframe[a][mu]; }
        public RationalVector sample() { return sample; }
    }
    public static final class Transition implements Serializable {
        private static final long serialVersionUID=1L;
        public final int from,to; final List<RationalFunction> map; CliffordFunction lift; final RationalVector sample;
        /** map = coordinates of chart 'to' as functions of chart 'from'; sample lies in the overlap. */
        public Transition(int from,int to,List<RationalFunction> map,CliffordFunction lift,RationalVector sample) { this.from=from; this.to=to; this.map=Collections.unmodifiableList(new ArrayList<>(map)); this.lift=lift; this.sample=sample; }
        public List<RationalFunction> map() { return map; }
        public CliffordFunction lift() { return lift; }
        public RationalVector sample() { return sample; }
    }
    final int d; final String name; final List<Chart> charts; final List<Transition> transitions; final List<String> hypotheses;
    public ChartAtlas(String name,int d,List<Chart> charts,List<Transition> transitions,List<String> hypotheses) {
        if(d<1||d>CliffordFunction.MAX_DIMENSION) throw MathFailure.undefined("Dimension 1.."+CliffordFunction.MAX_DIMENSION); this.d=d; this.name=name; this.charts=Collections.unmodifiableList(new ArrayList<>(charts)); this.transitions=Collections.unmodifiableList(new ArrayList<>(transitions)); this.hypotheses=Collections.unmodifiableList(new ArrayList<>(hypotheses));
        for(Transition t:transitions) { if(t.map.size()!=d) throw MathFailure.invalid("Transition must have "+d+" components"); if(t.from<0||t.to<0||t.from>=charts.size()||t.to>=charts.size()) throw MathFailure.invalid("Transition chart index out of range"); for(RationalFunction f:t.map) if(!f.definedAt(t.sample)) throw MathFailure.invalid("Overlap sample point is outside the transition domain"); }
    }
    public String name() { return name; }
    public int dimension() { return d; }
    public List<Chart> charts() { return charts; }
    public List<Transition> transitions() { return transitions; }
    public List<String> hypotheses() { return hypotheses; }
    public Transition transition(int from,int to) { for(Transition t:transitions) if(t.from==from&&t.to==to) return t; return null; }
    RationalFunction zero() { return RationalFunction.constant(d,Rational.ZERO); }
    RationalFunction one() { return RationalFunction.constant(d,Rational.ONE); }
    // ------------------------------------------------------------------ matrices of rational functions
    public static RationalFunction[][] jacobian(List<RationalFunction> map,int n) { RationalFunction[][] J=new RationalFunction[map.size()][n]; for(int i=0;i<map.size();i++) for(int j=0;j<n;j++) J[i][j]=map.get(i).partial(j); return J; }
    static RationalFunction[][] mul(RationalFunction[][] a,RationalFunction[][] b) { int n=a.length,m=b[0].length,k=b.length; RationalFunction[][] r=new RationalFunction[n][m]; for(int i=0;i<n;i++) for(int j=0;j<m;j++) { RationalFunction s=RationalFunction.constant(a[0][0].variables(),Rational.ZERO); for(int t=0;t<k;t++) s=s.add(a[i][t].multiply(b[t][j])); r[i][j]=s; } return r; }
    static RationalFunction[][] transpose(RationalFunction[][] a) { RationalFunction[][] r=new RationalFunction[a[0].length][a.length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) r[j][i]=a[i][j]; return r; }
    static RationalFunction[][] substitute(RationalFunction[][] a,List<RationalFunction> map) { RationalFunction[][] r=new RationalFunction[a.length][a[0].length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) r[i][j]=a[i][j].substitute(map); return r; }
    /** Exact inverse by Gauss-Jordan over Q(x). */
    public static RationalFunction[][] inverse(RationalFunction[][] a) { int n=a.length; RationalFunction[][] m=new RationalFunction[n][2*n]; int v=a[0][0].variables();
        for(int i=0;i<n;i++) for(int j=0;j<2*n;j++) m[i][j]=j<n?a[i][j]:RationalFunction.constant(v,i==j-n?Rational.ONE:Rational.ZERO);
        for(int c=0;c<n;c++) { int p=-1; for(int r=c;r<n;r++) if(!m[r][c].isZero()) { p=r; break; } if(p<0) throw MathFailure.undefined("Singular matrix of functions"); RationalFunction[] t=m[p]; m[p]=m[c]; m[c]=t; RationalFunction iv=m[c][c].inverse(); for(int j=0;j<2*n;j++) m[c][j]=m[c][j].multiply(iv);
            for(int r=0;r<n;r++) if(r!=c&&!m[r][c].isZero()) { RationalFunction f=m[r][c]; for(int j=0;j<2*n;j++) m[r][j]=m[r][j].subtract(f.multiply(m[c][j])); } }
        RationalFunction[][] r=new RationalFunction[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=m[i][j+n]; return r; }
    static boolean equal(RationalFunction[][] a,RationalFunction[][] b) { for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) if(!a[i][j].sameAs(b[i][j])) return false; return true; }
    static RationalFunction[][] identity(int n,int vars) { RationalFunction[][] r=new RationalFunction[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=RationalFunction.constant(vars,i==j?Rational.ONE:Rational.ZERO); return r; }
    // ------------------------------------------------------------------ atlas checks
    /** phi_ij followed by phi_ji is the identity (when both are present). */
    public boolean inverseTransitions() { for(Transition t:transitions) { Transition b=transition(t.to,t.from); if(b==null||t.from==t.to) continue; List<RationalFunction> comp=new ArrayList<>(); for(RationalFunction f:b.map) comp.add(f.substitute(t.map)); for(int i=0;i<d;i++) if(!comp.get(i).sameAs(RationalFunction.variable(d,i))) return false; } return true; }
    /** Coordinate cocycle phi_jk o phi_ij = phi_ik on every triple of distinct charts with all three transitions present. */
    public List<String> coordinateCocycleFailures() { List<String> out=new ArrayList<>(); for(Transition a:transitions) for(Transition b:transitions) { if(a.to!=b.from||a.from==a.to||b.from==b.to||a.from==b.to) continue; Transition c=transition(a.from,b.to); if(c==null) continue; for(int i=0;i<d;i++) if(!b.map.get(i).substitute(a.map).sameAs(c.map.get(i))) { out.add(a.from+"->"+a.to+"->"+b.to); break; } } return out; }
    /** Metric compatibility g_from = J^T (g_to o phi) J on every overlap. */
    public List<String> metricFailures() { List<String> out=new ArrayList<>(); for(Transition t:transitions) { RationalFunction[][] J=jacobian(t.map,d); RationalFunction[][] pulled=mul(transpose(J),mul(substitute(charts.get(t.to).g,t.map),J)); if(!equal(pulled,charts.get(t.from).g)) out.add(t.from+"->"+t.to); } return out; }
    /** Frames orthonormal (E g E^T = I) and coframe dual (e E^T = I) in every chart. */
    public List<String> frameFailures() { List<String> out=new ArrayList<>(); for(Chart c:charts) { if(!equal(mul(c.frame,mul(c.g,transpose(c.frame))),identity(d,d))) out.add(c.name+": frame not orthonormal"); if(!equal(mul(c.coframe,transpose(c.frame)),identity(d,d))) out.add(c.name+": coframe not dual"); } return out; }
    /** Frame-change matrix Lambda[a][b] with E_to,b = sum_a Lambda[a][b] E_from,a (in from-coordinates). */
    public RationalFunction[][] frameChange(Transition t) { RationalFunction[][] Jinv=inverse(jacobian(t.map,d)); RationalFunction[][] Eto=substitute(charts.get(t.to).frame,t.map); Chart f=charts.get(t.from); return mul(f.coframe,mul(Jinv,transpose(Eto))); }
    /** Spin-lift condition L gamma^a L^{-1} = sum_b Lambda[a][b] gamma^b for every transition carrying a lift. */
    public List<String> liftFailures() { List<String> out=new ArrayList<>(); for(Transition t:transitions) { if(t.lift==null) { out.add(t.from+"->"+t.to+": no lift"); continue; } RationalFunction[][] L=frameChange(t); CliffordFunction inv; try { inv=t.lift.inverse(); } catch(MathFailure e) { out.add(t.from+"->"+t.to+": lift not invertible"); continue; }
            for(int a=0;a<d;a++) { CliffordFunction lhs=t.lift.multiply(CliffordFunction.gamma(d,d,a)).multiply(inv); CliffordFunction rhs=CliffordFunction.zero(d,d); for(int b=0;b<d;b++) rhs=rhs.add(CliffordFunction.gamma(d,d,b).scale(L[a][b])); if(!lhs.equals(rhs)) { out.add(t.from+"->"+t.to+": twisted adjoint mismatch at gamma^"+a); break; } }
            CliffordFunction nn=t.lift.multiply(t.lift.reverse()); if(!nn.isScalar()) out.add(t.from+"->"+t.to+": lift norm not scalar"); else if(nn.scalarPart().evaluate(t.sample).signum()<=0) out.add(t.from+"->"+t.to+": lift norm not positive at the sample point"); }
        return out; }
    /**
     * Positivity certificate for N = L reverse(L): its numerator is (+/-) a product of powers of denominator bases of the
     * transition map (nonvanishing on the overlap) or a nonzero constant, and N is positive at the overlap sample; with
     * the declared connected overlap this certifies N>0 on the whole overlap, so S = L/sqrt(N) is a Spin(d) lift.
     */
    public boolean liftNormCertified(Transition t) { CliffordFunction nn=t.lift.multiply(t.lift.reverse()); if(!nn.isScalar()) return false; RationalFunction N=nn.scalarPart(); if(N.evaluate(t.sample).signum()<=0) return false;
        Set<MultivariatePolynomial> allowed=new HashSet<>(); for(RationalFunction f:t.map) allowed.addAll(f.denominatorBases()); for(MultivariatePolynomial b:N.denominatorBases()) if(!allowed.contains(b)&&b.degree()>0) return false;
        MultivariatePolynomial num=N.numerator(); if(num.degree()<=0) return !num.isZero();
        for(MultivariatePolynomial b:allowed) while(num.degree()>0) { MultivariatePolynomial q=RationalFunction.divideExact(num,b); if(q==null) break; num=q; }
        return num.degree()==0&&!num.isZero(); }
    /** Spin cocycle on triples: L_jk(phi_ij) L_ij L_ik^{-1} = lambda scalar with lambda>0 at the sample of the (i,j) overlap. Returns the failures. */
    public List<String> spinCocycleFailures() { List<String> out=new ArrayList<>(); for(Transition a:transitions) for(Transition b:transitions) { if(a.to!=b.from||a.from==a.to||b.from==b.to||a.from==b.to) continue; Transition c=transition(a.from,b.to); if(c==null||a.lift==null||b.lift==null||c.lift==null) continue;
            CliffordFunction p=b.lift.substitute(a.map).multiply(a.lift).multiply(c.lift.inverse()); String key=a.from+"->"+a.to+"->"+b.to; if(!p.isScalar()) { out.add(key+": not scalar"); continue; }
            RationalVector s=tripleSample(a,b,c); if(s==null) { out.add(key+": no rational sample in the triple overlap"); continue; } if(p.scalarPart().evaluate(s).signum()<=0) out.add(key+": lambda<0 (sign of the Spin lift inconsistent)"); }
        return out; }
    RationalVector tripleSample(Transition a,Transition b,Transition c) { for(int k=1;k<60;k++) { Rational[] v=new Rational[d]; for(int i=0;i<d;i++) v[i]=Rational.of(k*(i+2)+1,(long)(i+3)*k+7); RationalVector x=new RationalVector(v); boolean ok=true; for(RationalFunction f:a.map) if(!f.definedAt(x)) ok=false; for(RationalFunction f:c.map) if(!f.definedAt(x)) ok=false; if(!ok) continue; Rational[] y=new Rational[d]; for(int i=0;i<d;i++) y[i]=a.map.get(i).evaluate(x); RationalVector yy=new RationalVector(y); for(RationalFunction f:b.map) if(!f.definedAt(yy)) ok=false; if(ok&&b.lift!=null) { for(int m=0;m<(1<<d);m++) if(!b.lift.c[m].definedAt(yy)) ok=false; } if(ok&&a.lift!=null) for(int m=0;m<(1<<d);m++) if(!a.lift.c[m].definedAt(x)||!c.lift.c[m].definedAt(x)) ok=false; if(ok) return x; } return null; }
    /** Generic vector-bundle cocycle check: g_jk(phi_ij) g_ij = g_ik for transition matrices keyed by "from->to". */
    public List<String> bundleCocycleFailures(Map<String,RationalFunction[][]> g) { List<String> out=new ArrayList<>(); for(Transition a:transitions) for(Transition b:transitions) { if(a.to!=b.from||a.from==a.to||b.from==b.to||a.from==b.to) continue; Transition c=transition(a.from,b.to); RationalFunction[][] ga=g.get(a.from+"->"+a.to),gb=g.get(b.from+"->"+b.to),gc=c==null?null:g.get(c.from+"->"+c.to); if(ga==null||gb==null||gc==null) continue; if(!equal(mul(substitute(gb,a.map),ga),gc)) out.add(a.from+"->"+a.to+"->"+b.to); } return out; }
    /** Tangent-bundle cocycle g_ij = Jacobian of phi_ij (chain rule). */
    public Map<String,RationalFunction[][]> tangentCocycle() { Map<String,RationalFunction[][]> m=new LinkedHashMap<>(); for(Transition t:transitions) m.put(t.from+"->"+t.to,jacobian(t.map,d)); return m; }
    /** Local sections s_i glue iff s_to(phi) = g s_from on every overlap. */
    public List<String> sectionGluingFailures(Map<String,RationalFunction[][]> g,List<RationalFunction[]> sections) { List<String> out=new ArrayList<>(); for(Transition t:transitions) { RationalFunction[][] m=g.get(t.from+"->"+t.to); if(m==null) continue; RationalFunction[] sf=sections.get(t.from),st=sections.get(t.to); for(int i=0;i<m.length;i++) { RationalFunction s=RationalFunction.constant(d,Rational.ZERO); for(int j=0;j<m.length;j++) s=s.add(m[i][j].multiply(sf[j])); if(!s.sameAs(st[i].substitute(t.map))) { out.add(t.from+"->"+t.to); break; } } } return out; }
    // ------------------------------------------------------------------ curvature
    /** Christoffel symbols Gamma[l][m][n] = Gamma^l_{mn}. */
    public RationalFunction[][][] christoffel(int chart) { return christoffelOf(charts.get(chart).g); }
    /** Riemann tensor R[r][s][m][n] = R^r_{smn} = d_m Gamma^r_{ns} - d_n Gamma^r_{ms} + Gamma^r_{ml}Gamma^l_{ns} - Gamma^r_{nl}Gamma^l_{ms}. */
    public RationalFunction[][][][] riemann(int chart) { return riemannOf(charts.get(chart).g); }
    public RationalFunction[][] ricci(int chart) { return ricciOf(charts.get(chart).g); }
    public RationalFunction scalarCurvature(int chart) { return scalarCurvatureOf(charts.get(chart).g); }
    // Session 50 (T1162): the same exact curvature formulas for a metric of any size (the chart dimension bound d <= 4 of the Clifford lifts does not apply to curvature).
    /** Christoffel symbols of an arbitrary symmetric metric matrix g (entries in Q(x_1..x_n), size m <= n). */
    public static RationalFunction[][][] christoffelOf(RationalFunction[][] g) { int d=g.length; int v=g[0][0].variables(); RationalFunction[][] gi=inverse(g); RationalFunction[][][] G=new RationalFunction[d][d][d]; RationalFunction half=RationalFunction.constant(v,Rational.of(1,2));
        for(int l=0;l<d;l++) for(int m=0;m<d;m++) for(int n=0;n<d;n++) { if(n<m) { G[l][m][n]=G[l][n][m]; continue; } RationalFunction s=RationalFunction.constant(v,Rational.ZERO); for(int k=0;k<d;k++) { if(gi[l][k].isZero()) continue; s=s.add(gi[l][k].multiply(g[k][m].partial(n).add(g[k][n].partial(m)).subtract(g[m][n].partial(k)))); } G[l][m][n]=s.multiply(half); } return G; }
    public static RationalFunction[][][][] riemannOf(RationalFunction[][] g) { int d=g.length; RationalFunction[][][] G=christoffelOf(g); RationalFunction[][][][] R=new RationalFunction[d][d][d][d];
        for(int r=0;r<d;r++) for(int s=0;s<d;s++) for(int m=0;m<d;m++) for(int n=0;n<d;n++) { RationalFunction v=G[r][n][s].partial(m).subtract(G[r][m][s].partial(n)); for(int l=0;l<d;l++) v=v.add(G[r][m][l].multiply(G[l][n][s])).subtract(G[r][n][l].multiply(G[l][m][s])); R[r][s][m][n]=v; } return R; }
    public static RationalFunction[][] ricciOf(RationalFunction[][] g) { int d=g.length; RationalFunction[][][][] R=riemannOf(g); RationalFunction[][] Ric=new RationalFunction[d][d]; for(int s=0;s<d;s++) for(int n=0;n<d;n++) { RationalFunction v=RationalFunction.constant(g[0][0].variables(),Rational.ZERO); for(int r=0;r<d;r++) v=v.add(R[r][s][r][n]); Ric[s][n]=v; } return Ric; }
    public static RationalFunction scalarCurvatureOf(RationalFunction[][] g) { int d=g.length; RationalFunction[][] gi=inverse(g),Ric=ricciOf(g); RationalFunction v=RationalFunction.constant(g[0][0].variables(),Rational.ZERO); for(int i=0;i<d;i++) for(int j=0;j<d;j++) if(!gi[i][j].isZero()) v=v.add(gi[i][j].multiply(Ric[i][j])); return v; }
    /** Riemannian volume density sqrt(det g) when det g is the square of a rational function supplied as 'root' (checked). */
    public boolean volumeDensityIs(int chart,RationalFunction root) { RationalFunction[][] g=charts.get(chart).g; RationalFunction det; if(d==1) det=g[0][0]; else if(d==2) det=g[0][0].multiply(g[1][1]).subtract(g[0][1].multiply(g[1][0])); else { RationalFunction[][] m=g; det=determinant(m); } return det.sameAs(root.multiply(root)); }
    static RationalFunction determinant(RationalFunction[][] m) { int n=m.length; if(n==1) return m[0][0]; RationalFunction s=RationalFunction.constant(m[0][0].variables(),Rational.ZERO); for(int j=0;j<n;j++) { RationalFunction[][] minor=new RationalFunction[n-1][n-1]; for(int i=1;i<n;i++) for(int k=0,c=0;k<n;k++) if(k!=j) minor[i-1][c++]=m[i][k]; RationalFunction t=m[0][j].multiply(determinant(minor)); s=j%2==0?s.add(t):s.subtract(t); } return s; }
}
