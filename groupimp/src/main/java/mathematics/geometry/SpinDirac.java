package mathematics.geometry;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;

/**
 * A3 spin geometry on a {@link ChartAtlas}: spin connection from the orthonormal frame, exact Clifford compatibility
 * (nabla gamma = 0), the Dirac operator D0 = gamma^a E_a^mu (d_mu + omega_mu) (D = i D0) as a formal first-order
 * operator, its principal symbol, the Lichnerowicz identity -D0^2 = nabla^* nabla + R/4, covariance of D under the spin
 * lifts S = L/sqrt(N) of the frame transitions, curvature of the spinor connection and local heat-invariant densities
 * a_0, a_2, a_4 (Gilkey) for the Laplace-type operator D^2 = nabla^*nabla - E with E = -R/4.
 */
public final class SpinDirac implements java.io.Serializable {
    final ChartAtlas atlas; final int d;
    public SpinDirac(ChartAtlas atlas) { this.atlas=atlas; d=atlas.dimension(); }
    public ChartAtlas atlas() { return atlas; }
    RationalFunction zero() { return RationalFunction.constant(d,Rational.ZERO); }
    /** omega_mu = 1/4 sum_{a,b} omega_{mu ab} gamma^a gamma^b with omega_{mu ab} = e^a_nu (d_mu E_b^nu + Gamma^nu_{mu l} E_b^l). */
    public CliffordFunction[] spinConnection(int chart) { ChartAtlas.Chart c=atlas.charts.get(chart); RationalFunction[][][] G=atlas.christoffel(chart); CliffordFunction[] om=new CliffordFunction[d];
        for(int mu=0;mu<d;mu++) { CliffordFunction w=CliffordFunction.zero(d,d); for(int a=0;a<d;a++) for(int b=0;b<d;b++) { if(a==b) continue; RationalFunction s=zero(); for(int nu=0;nu<d;nu++) { RationalFunction nab=c.frame[b][nu].partial(mu); for(int l=0;l<d;l++) nab=nab.add(G[nu][mu][l].multiply(c.frame[b][l])); s=s.add(c.coframe[a][nu].multiply(nab)); }
                w=w.add(CliffordFunction.gamma(d,d,a).multiply(CliffordFunction.gamma(d,d,b)).scale(s.scale(Rational.of(1,4)))); } om[mu]=w; }
        return om; }
    /** Curved gamma matrices A^mu = sum_a gamma^a E_a^mu. */
    public CliffordFunction[] curvedGammas(int chart) { ChartAtlas.Chart c=atlas.charts.get(chart); CliffordFunction[] A=new CliffordFunction[d]; for(int mu=0;mu<d;mu++) { CliffordFunction x=CliffordFunction.zero(d,d); for(int a=0;a<d;a++) x=x.add(CliffordFunction.gamma(d,d,a).scale(c.frame[a][mu])); A[mu]=x; } return A; }
    /** Exact check d_mu A^nu + [omega_mu, A^nu] + Gamma^nu_{mu l} A^l = 0. */
    public boolean cliffordCompatible(int chart) { CliffordFunction[] om=spinConnection(chart),A=curvedGammas(chart); RationalFunction[][][] G=atlas.christoffel(chart);
        for(int mu=0;mu<d;mu++) for(int nu=0;nu<d;nu++) { CliffordFunction x=A[nu].partial(mu).add(om[mu].multiply(A[nu])).subtract(A[nu].multiply(om[mu])); for(int l=0;l<d;l++) x=x.add(A[l].scale(G[nu][mu][l])); if(!x.isZero()) return false; } return true; }
    /** Spin connection is skew (omega_{mu ab} = -omega_{mu ba}): equivalently omega_mu has only grade-2 part. */
    public boolean connectionIsBivector(int chart) { for(CliffordFunction w:spinConnection(chart)) for(int m=0;m<(1<<d);m++) if(Integer.bitCount(m)!=2&&!w.c[m].isZero()) return false; return true; }
    public FormalDifferentialOperator covariantDerivative(int chart,int mu) { return FormalDifferentialOperator.partial(d,d,mu).add(FormalDifferentialOperator.multiplication(spinConnection(chart)[mu])); }
    /** D0 = sum_mu A^mu nabla_mu. */
    public FormalDifferentialOperator dirac(int chart) { CliffordFunction[] A=curvedGammas(chart); FormalDifferentialOperator D=FormalDifferentialOperator.zero(d,d); for(int mu=0;mu<d;mu++) D=D.add(covariantDerivative(chart,mu).leftMultiply(A[mu])); return D; }
    /** Principal symbol: A^mu A^nu + A^nu A^mu = 2 g^{mu nu}. */
    public boolean symbolIsMetric(int chart) { CliffordFunction[] A=curvedGammas(chart); RationalFunction[][] gi=ChartAtlas.inverse(atlas.charts.get(chart).g); for(int m=0;m<d;m++) for(int n=0;n<d;n++) { CliffordFunction s=A[m].multiply(A[n]).add(A[n].multiply(A[m])); if(!s.equals(CliffordFunction.scalar(d,gi[m][n].scale(Rational.of(2))))) return false; } return true; }
    /** Bochner Laplacian nabla^*nabla = -g^{mu nu}(nabla_mu nabla_nu - Gamma^l_{mu nu} nabla_l). */
    public FormalDifferentialOperator bochnerLaplacian(int chart) { RationalFunction[][] gi=ChartAtlas.inverse(atlas.charts.get(chart).g); RationalFunction[][][] G=atlas.christoffel(chart); FormalDifferentialOperator[] nab=new FormalDifferentialOperator[d]; for(int m=0;m<d;m++) nab[m]=covariantDerivative(chart,m);
        FormalDifferentialOperator L=FormalDifferentialOperator.zero(d,d); for(int m=0;m<d;m++) for(int n=0;n<d;n++) { if(gi[m][n].isZero()) continue; FormalDifferentialOperator t=nab[m].compose(nab[n]); for(int l=0;l<d;l++) if(!G[l][m][n].isZero()) t=t.subtract(nab[l].scale(G[l][m][n])); L=L.subtract(t.scale(gi[m][n])); } return L; }
    /** Lichnerowicz: -D0 o D0 - (nabla^*nabla + R/4) = 0 exactly. */
    public boolean lichnerowicz(int chart) { FormalDifferentialOperator D=dirac(chart); FormalDifferentialOperator lhs=D.compose(D).negate(); FormalDifferentialOperator rhs=bochnerLaplacian(chart).add(FormalDifferentialOperator.multiplication(CliffordFunction.scalar(d,atlas.scalarCurvature(chart).scale(Rational.of(1,4))))); return lhs.sameAs(rhs); }
    /**
     * Covariance on an overlap: with S = L/sqrt(N), N = L reverse(L), the operator S D_from S^{-1} equals D_to written in
     * from-coordinates.  S D S^{-1} = L A^mu d_mu(L^{-1} .) + L B L^{-1} + (d_mu N / 2N) L A^mu L^{-1}, all rational.
     */
    public boolean covariant(ChartAtlas.Transition t) {
        if(t.lift==null) return false; FormalDifferentialOperator Df=dirac(t.from),Dt=dirac(t.to); CliffordFunction L=t.lift,Li=L.inverse(); RationalFunction N=L.multiply(L.reverse()).scalarPart();
        FormalDifferentialOperator conj=FormalDifferentialOperator.multiplication(L).compose(Df).compose(FormalDifferentialOperator.multiplication(Li));
        for(int mu=0;mu<d;mu++) { CliffordFunction Amu=firstOrder(Df,mu); conj=conj.add(FormalDifferentialOperator.multiplication(L.multiply(Amu).multiply(Li).scale(N.partial(mu).divide(N.scale(Rational.of(2)))))); }
        // D_to in from-coordinates: d/dy_nu = sum_mu Jinv[mu][nu] d/dx_mu
        RationalFunction[][] Jinv=ChartAtlas.inverse(ChartAtlas.jacobian(t.map,d)); FormalDifferentialOperator pulled=FormalDifferentialOperator.zero(d,d);
        for(Map.Entry<List<Integer>,CliffordFunction> e:Dt.terms.entrySet()) { CliffordFunction coef=e.getValue().substitute(t.map); int nu=-1,ord=0; for(int i=0;i<d;i++) if(e.getKey().get(i)>0) { nu=i; ord+=e.getKey().get(i); }
            if(ord==0) pulled=pulled.add(FormalDifferentialOperator.multiplication(coef)); else if(ord==1) { for(int mu=0;mu<d;mu++) pulled=pulled.add(FormalDifferentialOperator.partial(d,d,mu).leftMultiply(coef.scale(Jinv[mu][nu]))); } else throw MathFailure.undefined("Covariance check is for first-order operators"); }
        return conj.sameAs(pulled);
    }
    static CliffordFunction firstOrder(FormalDifferentialOperator D,int mu) { List<Integer> k=FormalDifferentialOperator.zeroIndex(D.n); k.set(mu,1); return D.coefficient(k); }
    /** Curvature of the spinor connection Omega_{mu nu} = d_mu w_nu - d_nu w_mu + [w_mu, w_nu]. */
    public CliffordFunction[][] spinorCurvature(int chart) { CliffordFunction[] w=spinConnection(chart); CliffordFunction[][] O=new CliffordFunction[d][d]; for(int m=0;m<d;m++) for(int n=0;n<d;n++) O[m][n]=w[n].partial(m).subtract(w[m].partial(n)).add(w[m].multiply(w[n])).subtract(w[n].multiply(w[m])); return O; }
    /** Laplace-Beltrami of a function: g^{mn}(d_m d_n f - Gamma^l_{mn} d_l f). */
    public RationalFunction laplaceBeltrami(int chart,RationalFunction f) { RationalFunction[][] gi=ChartAtlas.inverse(atlas.charts.get(chart).g); RationalFunction[][][] G=atlas.christoffel(chart); RationalFunction s=zero(); for(int m=0;m<d;m++) for(int n=0;n<d;n++) { RationalFunction t=f.partial(n).partial(m); for(int l=0;l<d;l++) t=t.subtract(G[l][m][n].multiply(f.partial(l))); s=s.add(gi[m][n].multiply(t)); } return s; }
    /**
     * Local heat densities (without the (4 pi)^{-d/2} factor) for D^2 = nabla^*nabla - E, E = -R/4, spinor rank 2^{d/2}:
     * a0 = rank, a2 = tr(E + R/6), a4 = (1/360) tr(60 Lap E + 60 R E + 180 E^2 + 12 Lap R + 5 R^2 - 2|Ric|^2 + 2|Riem|^2 + 30 Omega_ij Omega^ij).
     */
    public RationalFunction[] heatDensities(int chart) {
        if(d%2!=0) throw MathFailure.undefined("Heat densities implemented for even dimension");
        Rational rank=Rational.of(1<<(d/2)); RationalFunction R=atlas.scalarCurvature(chart),E=R.scale(Rational.of(-1,4)); RationalFunction[][] g=atlas.charts.get(chart).g,gi=ChartAtlas.inverse(g),Ric=atlas.ricci(chart); RationalFunction[][][][] Rm=atlas.riemann(chart);
        RationalFunction a0=RationalFunction.constant(d,rank); RationalFunction a2=E.add(R.scale(Rational.of(1,6))).scale(rank);
        RationalFunction ric2=zero(); for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) for(int e=0;e<d;e++) ric2=ric2.add(gi[a][c].multiply(gi[b][e]).multiply(Ric[a][b]).multiply(Ric[c][e]));
        // |Riem|^2 = R_{abcd} R^{abcd} with R_{abcd} = g_{ar} R^r_{bcd}
        RationalFunction[][][][] low=new RationalFunction[d][d][d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) for(int e=0;e<d;e++) { RationalFunction v=zero(); for(int r=0;r<d;r++) v=v.add(g[a][r].multiply(Rm[r][b][c][e])); low[a][b][c][e]=v; }
        RationalFunction riem2=zero(); for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) for(int e=0;e<d;e++) { RationalFunction up=zero(); for(int p=0;p<d;p++) for(int q=0;q<d;q++) for(int r=0;r<d;r++) for(int s=0;s<d;s++) { if(gi[a][p].isZero()||gi[b][q].isZero()||gi[c][r].isZero()||gi[e][s].isZero()) continue; up=up.add(gi[a][p].multiply(gi[b][q]).multiply(gi[c][r]).multiply(gi[e][s]).multiply(low[p][q][r][s])); } riem2=riem2.add(low[a][b][c][e].multiply(up)); }
        CliffordFunction[][] O=spinorCurvature(chart); CliffordFunction oo=CliffordFunction.zero(d,d); for(int m=0;m<d;m++) for(int n=0;n<d;n++) for(int p=0;p<d;p++) for(int q=0;q<d;q++) { if(gi[m][p].isZero()||gi[n][q].isZero()) continue; oo=oo.add(O[m][n].multiply(O[p][q]).scale(gi[m][p].multiply(gi[n][q]))); }
        RationalFunction trOO=oo.spinorTrace();
        RationalFunction inner=laplaceBeltrami(chart,E).scale(Rational.of(60)).add(R.multiply(E).scale(Rational.of(60))).add(E.multiply(E).scale(Rational.of(180))).add(laplaceBeltrami(chart,R).scale(Rational.of(12))).add(R.multiply(R).scale(Rational.of(5))).subtract(ric2.scale(Rational.of(2))).add(riem2.scale(Rational.of(2)));
        RationalFunction a4=inner.scale(rank).add(trOO.scale(Rational.of(30))).scale(Rational.of(1,360));
        return new RationalFunction[]{a0,a2,a4};
    }
    /**
     * Exact area integral of a 2-chart conformal radial metric g = rho(u) delta, u = x^2+y^2, rho = P(u)/(1+u)^k with
     * deg P <= k-2: Area = pi * int_0^infty rho(u) du = pi * sum_j p_j/(k-j-1) after the substitution w=1+u.
     * Returns the rational multiple of pi, or null when rho is not of that form.
     */
    public static Rational radialAreaOverPi(mathematics.calculus.Polynomial numeratorInU,int k) {
        int deg=numeratorInU.degree(); if(deg>k-2) return null;
        mathematics.calculus.Polynomial shifted=numeratorInU.compose(new mathematics.calculus.Polynomial(new Rational[]{Rational.of(-1),Rational.ONE}));
        Rational s=Rational.ZERO; for(int j=0;j<=shifted.degree();j++) s=s.add(shifted.coefficient(j).divide(Rational.of(k-j-1))); return s;
    }

    /**
     * Area/pi of a 2-dimensional chart whose metric is conformal and rotation invariant, g = rho(x^2+y^2)(dx^2+dy^2)
     * with rho(u) = P(u)/(c(1+u)^k): checks g_01 = 0, g_00 = g_11, x d_y g_00 - y d_x g_00 = 0 exactly, rewrites
     * g_00(x,0) in u = x^2 and integrates int_0^inf rho(u) du exactly.  Returns null when the chart is not of this form
     * (the caller must then not claim an integrated coefficient).  The chart is assumed to cover the manifold up to a
     * null set (recorded as a hypothesis by callers).
     */
    public Rational chartAreaOverPi(int chart) {
        if(atlas.dimension()!=2) return null; ChartAtlas.Chart c=atlas.charts().get(chart); RationalFunction g=c.metric(0,0);
        if(!c.metric(0,1).isZero()||!c.metric(1,0).isZero()||!c.metric(1,1).sameAs(g)) return null;
        RationalFunction x=RationalFunction.variable(2,0),y=RationalFunction.variable(2,1);
        if(!x.multiply(g.partial(1)).subtract(y.multiply(g.partial(0))).isZero()) return null;
        mathematics.calculus.Polynomial num=evenToU(g.numerator()),den=evenToU(g.denominator()); if(num==null||den==null) return null;
        int k=den.degree(); Rational lead=den.coefficient(k); mathematics.calculus.Polynomial onePlusU=new mathematics.calculus.Polynomial(new Rational[]{Rational.ONE,Rational.ONE});
        mathematics.calculus.Polynomial pk=new mathematics.calculus.Polynomial(new Rational[]{Rational.ONE}); for(int i=0;i<k;i++) pk=pk.multiply(onePlusU);
        if(!pk.scale(lead).equals(den)) return null; return radialAreaOverPi(num.scale(Rational.ONE.divide(lead)),k); }
    static mathematics.calculus.Polynomial evenToU(mathematics.calculus.MultivariatePolynomial p) {
        java.util.Map<Integer,Rational> by=new java.util.TreeMap<>(); for(java.util.Map.Entry<java.util.List<Integer>,Rational> e:p.coefficients().entrySet()) { int ex=e.getKey().get(0),ey=e.getKey().size()>1?e.getKey().get(1):0; if(ey!=0) continue; if(ex%2!=0) return null; by.merge(ex/2,e.getValue(),Rational::add); }
        int d=0; for(int k:by.keySet()) d=Math.max(d,k); Rational[] c=new Rational[d+1]; java.util.Arrays.fill(c,Rational.ZERO); for(java.util.Map.Entry<Integer,Rational> e:by.entrySet()) c[e.getKey()]=e.getValue(); return new mathematics.calculus.Polynomial(c); }
}
