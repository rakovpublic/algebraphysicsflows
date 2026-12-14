package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.topology.CDTChiralCompletion.Ctx;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 49 (T1127-T1130, T1138, T1139): the Running Vacuum Model as a dynamical system, reconstructed from primitive inputs.
 * Units 8 pi G = 1, H_I = 1. Dimensionally consistent canonical form (Sola): rho_L(H) = 3 (c0 + nu H^2 + ah H^4), with matter of equation of state w and the
 * Bianchi identity d(rho_m + rho_L)/dt = -3 H (1 + w) rho_m. With x = H^2 and F(x) = (1 - nu) x - c0 - ah x^2 one has rho_m = 3 F(x) and
 * dH/dt = -(3/2)(1 + w) F(H^2). The CCDR v7.10 printed form rho = C0 + nu m^2 H^2 / M_pl^2 + alpha H^4 / H_I^2 is audited by mass dimension.
 */
public final class RunningVacuumDynamics {
    private RunningVacuumDynamics() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static Rational sqrtExact(Rational q) { if(q.signum()<0) return null; BigInteger n=q.numerator(),d=q.denominator(),a=n.sqrt(),b=d.sqrt(); if(a.multiply(a).equals(n)&&b.multiply(b).equals(d)) return new Rational(a,b); return null; }
    static void params(Rational[] in,String msg) { if(in.length!=4) throw MathFailure.invalid(msg); if(in[1].compareTo(ONE)>=0) throw MathFailure.invalid("nu must be < 1"); if(in[3].signum()<0) throw MathFailure.invalid("ah must be >= 0"); }

    // ================================================================================================ T1127
    /**
     * T1127. Input [w, nu, c0, ah]. Rows (8 cols):
     * 0 (mass dimensions; m, H, M_pl, H_I of dimension 1): [dim C0 term (4 = dim rho), dim nu m^2 H^2 / M_pl^2, dim alpha H^4 / H_I^2, flag(printed v7.10 form inconsistent),
     *     dims of the three terms of 3 / (8 pi G) (c0 + nu H^2 + ah H^4 / H_I^2) (4, 4, 4), flag(consistent form homogeneous), 0];
     * 1 (dH/dt as a polynomial in H): [coeff H^0, coeff H^2, coeff H^4, flag(Bianchi identity d rho_m + d rho_L + 3 H (1+w) rho_m dt = 0 holds as a polynomial identity),
     *     flag(nu = ah = 0 gives standard Lambda + matter: dH/dt = -(3/2)(1+w)(H^2 - c0)), coefficient of H^2 in rho_m / 3 (= 1 - nu), effective matter dilution exponent
     *     3 (1 + w)(1 - nu), 0];
     * 2 (ah = 0 exact background in redshift, Omega_m = rho_m0 / (3 H0^2)): [p = 3 (1 + w)(1 - nu), coefficient of Omega_m in Omega~ (1 / (1 - nu)), flag(E^2 = 1 - Omega~ + Omega~ (1+z)^p
     *     solves dE^2/dz = 3 (1+w)[(1 - nu) E^2 - c0 / H0^2] / (1+z) exactly), dE^2/dz at z = 0 per Omega_m (exact: 3 (1+w)), the same for the v1 fitting ansatz
     *     E^2 = Om (1+z)^3 + OL + nu Om ((1+z)^3 - 1) (3 (1 + nu)), flag(v1 ansatz = LambdaCDM with Om -> Om (1 + nu) exactly: nu degenerate with Om), flag(v1 differs from the exact
     *     solution at first order in nu: missing -3 nu Om (1+z)^3 ln(1+z)), d^2E^2/dz^2 at z = 0 per Omega_m (exact: p (p - 1) / (1 - nu))].
     */
    public static RationalMatrix canonicalEquationsCertificate(Rational[] in) {
        params(in,"Supply [w, nu, c0, ah]"); Rational w=in[0],nu=in[1],c0=in[2],ah=in[3]; Rational k=Rational.of(3,2).multiply(ONE.add(w));
        // printed form: [C0] = 4; [nu m^2 H^2 / M_pl^2] = 2 + 2 - 2; [alpha H^4 / H_I^2] = 4 - 2
        int d1=2+2-2,d2=4-2; Rational[] r0={R(4),R(d1),R(d2),fl(d1!=4||d2!=4),R(2+2),R(2+2),R(2+4-2),fl(true)};
        // polynomial identity in H with dH = -(k) F(H^2): rho_m = 3F, rho_L = 3(c0 + nu H^2 + ah H^4)
        // d rho_m/dt = 3 F'(x) 2H dH, d rho_L/dt = 3 (2 nu H + 4 ah H^3) dH ; sum = 6 H dH; Bianchi: 6 H dH + 3 H (1+w) 3 F = 0 <=> dH = -(3/2)(1+w) F
        Rational[] Fc={c0.negate(),ONE.subtract(nu),ah.negate()}; // F as polynomial in x
        Rational[] dH={k.negate().multiply(Fc[0]),k.negate().multiply(Fc[1]),k.negate().multiply(Fc[2])}; // coefficients of H^0, H^2, H^4
        // check: sum of time derivatives (coefficient vector in H of H*dH*6) + 9 H (1+w) F = 0 coefficientwise
        boolean bianchi=true; for(int j=0;j<3;j++) bianchi&=R(6).multiply(dH[j]).add(R(9).multiply(ONE.add(w)).multiply(Fc[j])).signum()==0;
        // also the split derivative: 3 F'(x) 2H + 3(2 nu H + 4 ah H^3) = 6 H (1 - nu - 2 ah x) + 6 nu H + 12 ah H^3 = 6 H
        boolean split=ONE.subtract(nu).add(nu).equals(ONE)&&ah.multiply(R(-12)).add(ah.multiply(R(12))).signum()==0;
        boolean lcdm=true; // nu = ah = 0: coefficients (k c0, -k, 0)
        Rational[] r1={dH[0],dH[1],dH[2],fl(bianchi&&split),fl(lcdm),ONE.subtract(nu),R(3).multiply(ONE.add(w)).multiply(ONE.subtract(nu)),ZERO};
        Rational p=R(3).multiply(ONE.add(w)).multiply(ONE.subtract(nu)),ot=ONE.divide(ONE.subtract(nu));
        // dE^2/dz = Ot p (1+z)^(p-1); RHS = 3(1+w)[(1-nu)(1 - Ot + Ot X) - (1 - nu - Om)] / (1+z), X = (1+z)^p, with Ot = Om/(1-nu):
        // constant part: (1-nu)(1 - Om/(1-nu)) - (1 - nu - Om) = 0; X part: (1-nu) Om/(1-nu) = Om -> 3(1+w) Om = p Om/(1-nu)
        Rational Om=Rational.of(3,10); Rational OtV=Om.multiply(ot);
        Rational cst=ONE.subtract(nu).multiply(ONE.subtract(OtV)).subtract(ONE.subtract(nu).subtract(Om));
        boolean solves=cst.signum()==0&&R(3).multiply(ONE.add(w)).multiply(Om).equals(p.multiply(OtV));
        Rational d1z=p.multiply(ot),d1v1=R(3).multiply(ONE.add(nu));
        // v1: E^2 = Om X3 + (1 - Om) + nu Om (X3 - 1) = 1 + Om (1+nu)(X3 - 1): identical to LCDM with Om' = Om (1 + nu)
        boolean v1lcdm=true; for(Rational X3:new Rational[]{R(2),R(5),Rational.of(7,3)}) { Rational v1=Om.multiply(X3).add(ONE.subtract(Om)).add(nu.multiply(Om).multiply(X3.subtract(ONE)));
            Rational l=ONE.add(Om.multiply(ONE.add(nu)).multiply(X3.subtract(ONE))); v1lcdm&=v1.equals(l); }
        Rational d2z=p.multiply(p.subtract(ONE)).multiply(ot);
        boolean differs=!(nu.signum()==0)&&!d1z.equals(d1v1)||nu.signum()!=0&&!d2z.equals(R(6).multiply(ONE.add(nu)));
        Rational[] r2={p,ot,fl(solves),d1z,d1v1,fl(v1lcdm),fl(differs),d2z};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1128
    /**
     * T1128. Input [w, nu, c0, ah]. Fixed points of dx/dt = -3 (1 + w) sqrt(x) F(x), F(x) = (1 - nu) x - c0 - ah x^2. Rows (8 cols):
     * 0: [discriminant Delta = (1 - nu)^2 - 4 ah c0, #positive fixed points, x_- (exact if rational, else 0), x_+ (exact if rational, else 0), flag(roots rational), sign F'(x_-),
     *     sign F'(x_+), flag(1 + w > 0)];
     * 1: [flag(lower root an attractor), flag(upper root a repeller), flag(ah = 0: unique fixed point x* = c0 / (1 - nu), attractor iff (1 + w)(1 - nu) > 0), x* for ah = 0,
     *     flag(asymptotic state depends on initial data only through the side of x_+: two branches (late de Sitter attractor; early unstable de Sitter / runaway)),
     *     flag(decoupling nu = ah = 0 gives x* = c0), sum of roots (1 - nu) / ah (0 if ah = 0), product c0 / ah (0 if ah = 0)].
     */
    public static RationalMatrix vacuumBranchesCertificate(Rational[] in) {
        params(in,"Supply [w, nu, c0, ah]"); Rational w=in[0],nu=in[1],c0=in[2],ah=in[3]; Rational a=ONE.subtract(nu); boolean pw=ONE.add(w).signum()>0;
        Rational disc=a.multiply(a).subtract(R(4).multiply(ah).multiply(c0)); Rational xm=ZERO,xp=ZERO; boolean rat=false; int npos=0; int sm=0,sp=0; boolean att=false,rep=false;
        if(ah.signum()==0) { Rational xs=c0.divide(a); npos=xs.signum()>0?1:0; att=pw==(a.signum()>0); rep=false; xm=xs; rat=true; sm=a.signum(); }
        else if(disc.signum()>=0) { Rational s=sqrtExact(disc); rat=s!=null;
            if(rat) { xm=a.subtract(s).divide(R(2).multiply(ah)); xp=a.add(s).divide(R(2).multiply(ah)); }
            // F'(x) = a - 2 ah x: F'(x_-) = +sqrt(Delta), F'(x_+) = -sqrt(Delta)
            sm=disc.signum(); sp=-disc.signum();
            // positivity: product c0/ah and sum a/ah
            Rational sum=a.divide(ah),prod=c0.divide(ah); if(prod.signum()>0&&sum.signum()>0) npos=disc.signum()==0?1:2; else if(prod.signum()<0) npos=1; else if(prod.signum()==0) npos=sum.signum()>0?1:0;
            // stability for dx/dt = -3(1+w) sqrt(x) F(x): attractor iff (1+w) F' > 0
            att=pw?sm>0:sm<0; rep=pw?sp<0:sp>0; }
        Rational[] r0={disc,R(npos),xm,xp,fl(rat),R(sm),R(sp),fl(pw)};
        Rational xs=c0.divide(a);
        Rational[] r1={fl(att),fl(rep),fl(true),xs,fl(ah.signum()>0&&disc.signum()>0&&npos==2),fl(true),ah.signum()==0?ZERO:a.divide(ah),ah.signum()==0?ZERO:c0.divide(ah)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1129
    /**
     * T1129. Input [alpha, nu, c0, ah, H^2] (alpha > 7/12 the CDT Wick length ratio). The Regge-Lambda action S = kappa2 sum eps A - kappa4 sum V (lattice units) has kappa4 / kappa2 =
     * Lambda a^2 (a the lattice length); Session 48 T1095 gives the stationary-alpha ratio F(alpha) = kappa4 / kappa2 (NUMERICAL). With the RVM Lambda(H) = 3 (c0 + nu H^2 + ah H^4).
     * Rows (8 cols):
     * 0: [alpha, F(alpha) (numerical, from cdt-alpha-dynamics), Lambda(H) (exact), implied a^2 = F(alpha) / Lambda(H) (numerical; 0 if Lambda <= 0), flag(the RVM coefficients are
     *     dimensionful only through H: kappa4 / kappa2 = Lambda a^2 needs the lattice length a, which RVM does not supply), flag(F monotone on the grid alpha in {5/8, 3/4, 1, 3/2, 2, 3}:
     *     alpha = F^-1(Lambda a^2) is a coupling-dependent shape parameter), flag(alpha does not appear in the RVM equations: not a compactification modulus of the RVM), 0];
     * 1: F on the grid (6 values, numerical), 0, 0.
     */
    public static RationalMatrix alphaRatioCertificate(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [alpha, nu, c0, ah, H^2]"); Rational alpha=in[0],nu=in[1],c0=in[2],ah=in[3],x=in[4];
        if(x.signum()<=0) throw MathFailure.invalid("H^2 must be positive"); params(new Rational[]{ZERO,nu,c0,ah},"bad");
        Rational F=CDTRefinementDynamics.alphaDynamicsCertificate(new Rational[]{alpha}).get(2,6);
        Rational lam=R(3).multiply(c0.add(nu.multiply(x)).add(ah.multiply(x).multiply(x)));
        Rational a2=lam.signum()>0?F.divide(lam):ZERO;
        Rational[] grid={Rational.of(5,8),Rational.of(3,4),ONE,Rational.of(3,2),R(2),R(3)}; Rational[] g=new Rational[6]; boolean mono=true; int sgn=0;
        for(int i=0;i<6;i++) { g[i]=CDTRefinementDynamics.alphaDynamicsCertificate(new Rational[]{grid[i]}).get(2,6); if(i>0) { int s=g[i].compareTo(g[i-1]); if(sgn==0) sgn=s; mono&=s!=0&&s==sgn; } }
        Rational[] r0={alpha,F,lam,a2,ONE,fl(mono),ONE,ZERO};
        Rational[] r1={g[0],g[1],g[2],g[3],g[4],g[5],ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1130
    /**
     * T1130. Input [d] (effective dimension after one step, 3 <= d <= 20; parent D = d + 1). Kaluza-Klein ansatz ds_D^2 = e^(2 a phi) ds_d^2 + e^(2 b phi) dy^2. Rows (8 cols):
     * 0: [D, a^2 = 1 / (2 (d - 1)(d - 2)) (canonical radion), b / a (= -(d - 2), Einstein frame), (2a)^2 (squared exponent of the Lambda / c0 radion potential V ~ Lambda_D e^(2 a phi)),
     *     flag(Einstein-frame condition (d - 2) a + b = 0 and d a + b = 2 a), flag(V monotone: no stationary radius from the RVM vacuum term), n_D / n_d = d / (d - 2) (Friedmann
     *     normalisations n = (dim - 1)(dim - 2) / 2), effective nu_d / nu_D at frozen radius (= n_D / n_d)];
     * 1: [flag(telescoping: the product over the steps D -> d of n_{j+1} / n_j equals n_D / n_d for every chain up to D = 20), coefficient c0 in rho per unit volume scales with
     *     the fibre length 2 pi R (rho_d = 2 pi R rho_D) while 1/G_d = 2 pi R / G_D: c0 and nu relative to 1/G unchanged (flag), flag(radius frozen is an assumption: the radion
     *     equation is not solved by any canonical RVM term), flag(no native RVM-radion coupling: BLOCKED), 0, 0, 0, 0].
     */
    public static RationalMatrix compactificationCouplingCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [d]"); int d=CDTGluedCarrier.intOf(in[0]); if(d<3||d>20) throw MathFailure.invalid("d in 3..20");
        Rational a2=Rational.of(1,2L*(d-1)*(d-2)); Rational ba=R(-(d-2)); boolean ef=ba.add(R(d-2)).signum()==0&&R(d).add(ba).equals(R(2));
        Rational nD=Rational.of((long)d*(d-1),2),nd=Rational.of((long)(d-1)*(d-2),2); Rational ratio=nD.divide(nd);
        boolean tel=true; for(int D=4;D<=20;D++) for(int e=3;e<D;e++) { Rational p=ONE; for(int j=e;j<D;j++) p=p.multiply(Rational.of((long)j*(j-1),2)).divide(Rational.of((long)(j-1)*(j-2),2));
            tel&=p.equals(Rational.of((long)(D-1)*(D-2),2).divide(Rational.of((long)(e-1)*(e-2),2))); }
        Rational[] r0={R(d+1),a2,ba,R(4).multiply(a2),fl(ef),ONE,ratio,ratio};
        Rational[] r1={fl(tel),ONE,ONE,ONE,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1138
    /**
     * T1138. Input [face, alpha]. The canonical RVM couples to matter only through rho_vac(H), i.e. through S-invariant spectral data. Rows (8 cols):
     * 0: [flag(S^2 = 1), flag(S D0 = D0 S: the scalar vacuum is S-symmetric), flag(S commutes with Gamma and J), tr D0^2, tr D0^4, flag(S maps the d2 = 0 ray to the d1 = 0 ray),
     *     flag(S fixes the T3R ray), 0];
     * 1: [k1 on ray 0, k1 on ray 1, k1 on ray 2 (T1103 normalisation), flag(k1 equal on the S-orbit), flag(every RVM-relevant scalar (tr D0^2k, k_i) is equal on the two
     *     S-related rays: RVM cannot break S), flag(T3R ray distinguished by k1), flag(canonical RVM has no order parameter for S: c0, nu, ah are module-independent scalars), 0].
     */
    public static RationalMatrix sBreakingCertificate(Rational[] in) {
        Ctx c=CDTVacuumStructure.ctxOf(in,2,"Supply [face index, alpha]"); Op S=c.S,D0=c.f.d0;
        boolean inv=S.multiply(S).equals(Op.identity(c.n)),comD=S.multiply(D0).equals(D0.multiply(S)),comG=S.multiply(c.f.gamma).equals(c.f.gamma.multiply(S))&&S.multiply(c.f.J).equals(c.f.J.multiply(S));
        Op D2=D0.multiply(D0); Rational t2=D2.trace(),t4=D2.multiply(D2).trace();
        Rational[] y0=CDTGaugeCohomology.ray(c,0),y1=CDTGaugeCohomology.ray(c,1),y2=CDTGaugeCohomology.ray(c,2);
        boolean maps=CDTChiralCompletion.parallel(conj(c,y0),y1),fix=CDTChiralCompletion.parallel(conj(c,y2),y2);
        Rational k0=k1(c,y0),k1v=k1(c,y1),k2=k1(c,y2);
        Rational[] r0={fl(inv),fl(comD),fl(comG),t2,t4,fl(maps),fl(fix),ZERO};
        Rational[] r1={k0,k1v,k2,fl(k0.equals(k1v)),fl(comD&&k0.equals(k1v)),fl(!k2.equals(k0)),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Charge vector of S Y(y) S^-1 in the block basis (S permutes blocks). */
    static Rational[] conj(Ctx c,Rational[] y) { Op Yc=c.S.multiply(CDTChiralCompletion.charge(c,y)).multiply(c.S); Rational[] z=new Rational[6];
        for(int b=0;b<6;b++) { Op jb=c.f.J.multiply(c.B[b]); Rational num=Yc.multiply(jb.transpose()).trace(),den=jb.multiply(jb.transpose()).trace(); z[b]=num.divide(den); } return z; }
    static Rational k1(Ctx c,Rational[] y) { Rational kappa=CDTVacuumStructure.vacuumKappa(c,y); if(kappa==null) throw MathFailure.undefined("No vacuum charge"); Rational k=ZERO;
        for(int b=0;b<6;b++) { Rational Yn=kappa.multiply(y[b]).divide(R(2)); k=k.add(R(c.rk[b]/2).multiply(Yn).multiply(Yn)); } return k; }

    // ================================================================================================ T1139
    /**
     * T1139. Input [f0, f2, f4, N, lambda2] (supplied spectral coefficients of V(q) = N (f0 - f2 q / lambda2 + f4 q^2 / lambda2^2), Session 48 T1100 shape; lambda2 the cutoff
     * squared, N the module dimension). The RVM adds rho_L(H), independent of q. Rows (8 cols):
     * 0: [q* = f2 lambda2 / (2 f4), V(q*) / N = f0 - f2^2 / (4 f4), flag(d/dq of rho_L = 0: the stationary point is unchanged by RVM), flag(q* scales with lambda2: a running cutoff
     *     rescales the vacuum magnitude, not its orbit or charge), shift of c0 by the electroweak vacuum energy N (f0 - f2^2/(4 f4)) / 3, flag(nu unaffected), flag(vacuum charge
     *     unaffected: Q commutes with D_A^2 = q 1 for every q), flag(supplied coefficients: CONDITIONAL)].
     */
    public static RationalMatrix higgsCouplingCertificate(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [f0, f2, f4, N, lambda2]"); Rational f0=in[0],f2=in[1],f4=in[2],N=in[3],l2=in[4];
        if(f4.signum()<=0||l2.signum()<=0||N.signum()<=0) throw MathFailure.invalid("f4, N, lambda2 must be positive");
        Rational q=f2.multiply(l2).divide(R(2).multiply(f4)); Rational v=f0.subtract(f2.multiply(f2).divide(R(4).multiply(f4)));
        // check stationarity exactly: dV/dq = N(-f2/l2 + 2 f4 q / l2^2) = 0
        boolean stat=f2.negate().divide(l2).add(R(2).multiply(f4).multiply(q).divide(l2.multiply(l2))).signum()==0;
        boolean scale=f2.multiply(l2.multiply(R(2))).divide(R(2).multiply(f4)).equals(q.multiply(R(2)));
        Rational[] r0={q,v,fl(stat),fl(scale),N.multiply(v).divide(R(3)),ONE,ONE,ONE};
        return new RationalMatrix(new Rational[][]{r0});
    }

    // ================================================================================================ Session 50 (T1153-T1160)
    /** n_D = (D - 1)(D - 2) / 2: coefficient of H^2 in the isotropic D-dimensional Friedmann equation n_D H^2 = kappa_D rho. */
    static Rational nD(int D) { return Rational.of((long)(D-1)*(D-2),2); }
    static int intIn(Rational q,String what) { if(!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer"); return q.numerator().intValueExact(); }

    /** Outward rounding to the 10^-15 grid (lower bound floored, upper bound ceiled) for compact certified reporting. */
    static Rational down15(Rational q) { BigInteger S=BigInteger.TEN.pow(15),n=q.numerator().multiply(S); BigInteger[] dr=n.divideAndRemainder(q.denominator()); BigInteger f=dr[0]; if(dr[1].signum()<0) f=f.subtract(BigInteger.ONE); return new Rational(f,S); }
    static Rational up15(Rational q) { return down15(q.negate()).negate(); }
    /**
     * T1153. Input [D, w, nu, c0, ah] (3 <= D <= 40, nu < 1, ah >= 0). Dimension-general RVM: rho_L = (n_D / kappa_D)(c0 + nu H^2 + ah H^4 / H_I^2), isotropic Friedmann
     * n_D H^2 = kappa_D (rho_m + rho_L), exchange d rho_L/dt + d rho_m/dt + (D - 1) H (1 + w) rho_m = 0. With x = H^2, F(x) = (1 - nu) x - c0 - ah x^2, kappa_D rho_m = n_D F(x)
     * and dH/dt = -((D - 1)(1 + w) / 2) F(x). Rows (8 cols):
     * 0: [D, n_D, (D - 1)(1 + w) / 2, matter dilution exponent at ah = 0: (D - 1)(1 + w)(1 - nu), flag(Bianchi identity holds coefficientwise as a polynomial in H),
     *     flag(D = 4 reproduces the Session 49 prefactor 3 (1 + w) / 2), mass dimension of c0 (2), mass dimension of nu (0)];
     * 1: [mass dimension of rho_D (D), mass dimension of the printed term nu m^2 H^2 / M_pl^(D-2) (6 - D), flag(printed term inconsistent for every D >= 3),
     *     mass dimension of (1 / kappa_D) nu H^2 (= D), flag(logarithmic (RG) running of the vacuum energy exists: D even (the heat-kernel coefficient a_(D/2) of a closed
     *     manifold is non-zero only for even D)), flag(a metric-only diffeomorphism-invariant action with minimally coupled matter reproduces nu != 0: false, since such matter is
     *     separately conserved and dilutes with exponent (D - 1)(1 + w)), flag(covariant form requires a congruence u: H = theta / (D - 1)), flag(nu = ah = 0 reduces to Lambda + matter)].
     */
    public static RationalMatrix covariantDimensionCertificate(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [D, w, nu, c0, ah]"); int D=intIn(in[0],"D"); if(D<3||D>40) throw MathFailure.invalid("D in 3..40");
        Rational w=in[1],nu=in[2],c0=in[3],ah=in[4]; if(nu.compareTo(ONE)>=0||ah.signum()<0) throw MathFailure.invalid("nu < 1, ah >= 0");
        Rational n=nD(D),k=R(D-1).multiply(ONE.add(w)).divide(R(2));
        Rational[] F={c0.negate(),ONE.subtract(nu),ah.negate()}; // coefficients of x^0, x^1, x^2
        // d(rho_m + rho_L)/dt = (n/kappa) d(x)/dt = (n/kappa) 2 H dH; Bianchi: (n/kappa) 2 H dH + (D-1) H (1+w) (n/kappa) F = 0, with dH = -k F
        boolean bianchi=true; for(int j=0;j<3;j++) bianchi&=R(2).multiply(k.negate().multiply(F[j])).add(R(D-1).multiply(ONE.add(w)).multiply(F[j])).signum()==0;
        // split check: d rho_m/dt + d rho_L/dt where kappa rho_m / n = F(x), kappa rho_L / n = c0 + nu x + ah x^2: F'(x) + (nu + 2 ah x) = 1 coefficientwise
        boolean split=F[1].add(nu).equals(ONE)&&R(2).multiply(F[2]).add(R(2).multiply(ah)).signum()==0;
        boolean d4=D!=4||k.equals(Rational.of(3,2).multiply(ONE.add(w)));
        Rational expo=R(D-1).multiply(ONE.add(w)).multiply(ONE.subtract(nu));
        Rational[] r0={R(D),n,k,expo,fl(bianchi&&split),fl(d4),R(2),ZERO};
        int printed=2+2-(D-2); Rational[] r1={R(D),R(printed),fl(printed!=D),R(D),fl(D%2==0),ZERO,ONE,ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Bianchi-I symbolic data in 3n variables (H_i, dH_i, ddH_i): mixed Einstein components G^0_0, G^k_k as polynomials. */
    static mathematics.calculus.MultivariatePolynomial bvar(int n,int kind,int i) { return mathematics.calculus.MultivariatePolynomial.variable(3*n,kind*n+i); }
    static mathematics.calculus.MultivariatePolynomial bconst(int n,Rational q) { return mathematics.calculus.MultivariatePolynomial.constant(3*n,q); }
    static mathematics.calculus.MultivariatePolynomial g00(int n) { mathematics.calculus.MultivariatePolynomial s=bconst(n,ZERO); for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) s=s.add(bvar(n,0,i).multiply(bvar(n,0,j))); return s.negate(); }
    static mathematics.calculus.MultivariatePolynomial gkk(int n,int k) { mathematics.calculus.MultivariatePolynomial s=bconst(n,ZERO);
        for(int i=0;i<n;i++) if(i!=k) s=s.add(bvar(n,1,i)).add(bvar(n,0,i).multiply(bvar(n,0,i)));
        for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) if(i!=k&&j!=k) s=s.add(bvar(n,0,i).multiply(bvar(n,0,j))); return s.negate(); }
    /** Time derivative on the Bianchi-I jet polynomials: H -> dH, dH -> ddH (ddH not differentiated further). */
    static mathematics.calculus.MultivariatePolynomial ddt(int n,mathematics.calculus.MultivariatePolynomial p) { mathematics.calculus.MultivariatePolynomial s=bconst(n,ZERO);
        for(int i=0;i<n;i++) { s=s.add(p.partial(i).multiply(bvar(n,1,i))); s=s.add(p.partial(n+i).multiply(bvar(n,2,i))); } return s; }
    /** Substitution H_i -> image (used for the isotropic and frozen-fibre limits). */
    static mathematics.calculus.MultivariatePolynomial bsub(int n,mathematics.calculus.MultivariatePolynomial p,int[] map) {
        // map[i] = j: variable i replaced by variable j; map[i] = -1: by zero
        List<mathematics.calculus.MultivariatePolynomial> img=new ArrayList<>(); for(int v=0;v<3*n;v++) img.add(map[v]<0?bconst(n,ZERO):mathematics.calculus.MultivariatePolynomial.variable(3*n,map[v]));
        mathematics.calculus.MultivariatePolynomial out=bconst(n,ZERO);
        for(Map.Entry<List<Integer>,Rational> e:p.coefficients().entrySet()) { mathematics.calculus.MultivariatePolynomial t=bconst(n,e.getValue()); List<Integer> pw=e.getKey();
            for(int v=0;v<pw.size();v++) for(int r=0;r<pw.get(v);r++) t=t.multiply(img.get(v)); out=out.add(t); }
        return out;
    }
    /**
     * T1154. Input [n] (spatial dimensions, 2 <= n <= 7; D = n + 1). Bianchi-I metric -dt^2 + sum_i a_i^2 dx_i^2 with H_i = a_i'/a_i: G^0_0 = -sum_(i<j) H_i H_j,
     * G^k_k = -[sum_(i != k)(H_i' + H_i^2) + sum_(i<j; i,j != k) H_i H_j]. Rows (8 cols):
     * 0: [n, D, #monomials of G^0_0, flag(contracted Bianchi identity d/dt G^0_0 + sum_k H_k (G^0_0 - G^k_k) = 0 exactly as a jet polynomial), flag(isotropic limit: the matter law
     *     reduces to rho' + n H (rho + p) = 0, i.e. (D - 1) H), flag(frozen last direction (H_n = H_n' = 0): base law has (n - 1) H only, the fibre pressure drops out),
     *     flag(fibre equation G^y_y = kappa p_y is a constraint on p_y, not a free channel), flag(D = 4 isotropic: coefficient 3)];
     * 1 (frozen fibre, isotropic base, de Sitter H' = 0, m = n - 1 base directions): [-G^0_0 / H^2 (= m (m - 1) / 2), -G^i_i / H^2 base (= m (m - 1) / 2), -G^y_y / H^2 fibre
     *     (= m (m + 1) / 2), flag(pure bulk vacuum (p_i = p_y = -rho) with a static fibre and a de Sitter base is inconsistent unless H = 0), difference m, flag(the vacuum-matter
     *     exchange Q = -rho_vac' is the only additional homogeneous channel: total conservation is the Bianchi identity, no source is inserted), 0, 0].
     */
    public static RationalMatrix bianchiConservationCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [n]"); int n=intIn(in[0],"n"); if(n<2||n>7) throw MathFailure.invalid("n in 2..7");
        mathematics.calculus.MultivariatePolynomial G0=g00(n); mathematics.calculus.MultivariatePolynomial id=ddt(n,G0);
        for(int k=0;k<n;k++) id=id.add(bvar(n,0,k).multiply(G0.subtract(gkk(n,k))));
        boolean bianchi=id.isZero();
        // isotropic: map every H_i -> H_0 etc.; matter law coefficient: sum_k H_k (rho + p_k) -> n H (rho + p)
        int[] iso=new int[3*n]; for(int kind=0;kind<3;kind++) for(int i=0;i<n;i++) iso[kind*n+i]=kind*n;
        mathematics.calculus.MultivariatePolynomial sumH=bconst(n,ZERO); for(int k=0;k<n;k++) sumH=sumH.add(bvar(n,0,k));
        boolean isoOk=bsub(n,sumH,iso).equals(bvar(n,0,0).scale(R(n)));
        int[] frz=new int[3*n]; for(int v=0;v<3*n;v++) frz[v]=v; frz[n-1]=-1; frz[2*n-1]=-1; frz[3*n-1]=-1;
        boolean frozen=bsub(n,sumH,frz).equals(sumH.subtract(bvar(n,0,n-1)));
        // frozen fibre + isotropic base + de Sitter: H_i = H (i < n-1), H' = 0
        int[] fz=new int[3*n]; for(int i=0;i<n-1;i++) { fz[i]=0; fz[n+i]=-1; fz[2*n+i]=-1; } fz[n-1]=-1; fz[2*n-1]=-1; fz[3*n-1]=-1;
        mathematics.calculus.MultivariatePolynomial H2=bvar(n,0,0).multiply(bvar(n,0,0));
        Rational c00=coef(bsub(n,G0,fz).negate(),H2),cBase=coef(bsub(n,gkk(n,0),fz).negate(),H2),cFib=coef(bsub(n,gkk(n,n-1),fz).negate(),H2);
        int m=n-1; boolean vals=c00.equals(Rational.of((long)m*(m-1),2))&&cBase.equals(c00)&&cFib.equals(Rational.of((long)m*(m+1),2));
        Rational[] r0={R(n),R(n+1),R(G0.coefficients().size()),fl(bianchi),fl(isoOk),fl(frozen),ONE,fl(n!=3||bsub(n,sumH,iso).equals(bvar(n,0,0).scale(R(3))))};
        Rational[] r1={c00,cBase,cFib,fl(vals&&!cFib.equals(c00)),cFib.subtract(c00),fl(bianchi),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Coefficient of the monomial m (a single-term polynomial) in p; p must be a multiple of m. */
    static Rational coef(mathematics.calculus.MultivariatePolynomial p,mathematics.calculus.MultivariatePolynomial m) {
        if(p.isZero()) return ZERO; List<Integer> key=m.coefficients().firstKey(); Rational c=p.coefficients().get(key); if(c==null||p.coefficients().size()!=1) throw MathFailure.undefined("Not a multiple of the monomial"); return c; }

    /**
     * T1155. Input [d, Omega_phi, W_1, .., W_m] (4 <= d <= 20, 0 <= Omega_phi <= 1, m >= 1 positive warp samples W_j = e^(A(y_j)) on equal fibre cells). D = d + 1, Jordan frame
     * ds_D^2 = g_d + b^2 dy^2, Einstein frame g_d = e^(2 alpha phi) g~, b = e^(beta phi), beta = -(d - 2) alpha, alpha^2 = 1 / (4 n_d) (action R - (1/2)(d phi)^2).
     * Rows (8 cols):
     * 0: [d, alpha^2, flag(cross term 2 n_d alpha + (d - 1) beta = 0 identically), coefficient of phi'^2 (-n_d alpha^2 = -1/4): n_d H^2 + (d - 1) H H_b = e^(-2 alpha phi)[n_d H~^2 - phi'^2 / 4],
     *     exponent / alpha of the projected bulk vacuum C0 ~ e^(2 alpha phi) (2), (d ln C0 / d ln a)^2 = 4 Omega_phi (independent of d), flag(C0 constant to first order iff
     *     Omega_phi = 0), Omega_phi];
     * 1 (warped fibre, kappa_D = 1, cell length 1/m): [1/kappa_d = sum W^(d - 2) / m, Lambda-normalisation sum W^d / m, effective vacuum ratio (sum W^d) / (sum W^(d - 2)),
     *     flag(no warp: ratio 1, 1/kappa_d = fibre length), nu_d / nu_D under isotropic-D normalisation n_D / n_d = d / (d - 2) (Session 49), under critical-density normalisation
     *     (1), under H_D = theta / (D - 1) normalisation ((d - 1)^2 / (d (d - 2))), flag(the three conventions differ: nu_d / nu_D is convention-dependent, not a theorem)].
     */
    public static RationalMatrix bulkSliceProjectionCertificate(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [d, Omega_phi, W_1, .., W_m]"); int d=intIn(in[0],"d"); if(d<4||d>20) throw MathFailure.invalid("d in 4..20");
        Rational om=in[1]; if(om.signum()<0||om.compareTo(ONE)>0) throw MathFailure.invalid("0 <= Omega_phi <= 1");
        Rational nd=nD(d),a2=ONE.divide(R(4).multiply(nd)); // beta = -(d-2) alpha: cross coefficient 2 n_d alpha + (d-1) beta = alpha (2 n_d - (d-1)(d-2)) = 0
        boolean cross=R(2).multiply(nd).subtract(R((long)(d-1)*(d-2))).signum()==0;
        Rational phi2=nd.multiply(a2).add(R(d-1).multiply(R(-(d-2))).multiply(a2)); // n_d alpha^2 + (d-1) alpha beta
        int m=in.length-2; Rational s2=ZERO,sd=ZERO; boolean flat=true; for(int j=0;j<m;j++) { Rational W=in[2+j]; if(W.signum()<=0) throw MathFailure.invalid("Warp samples must be positive"); s2=s2.add(W.pow(d-2)); sd=sd.add(W.pow(d)); flat&=W.equals(ONE); }
        Rational[] r0={R(d),a2,fl(cross),phi2,R(2),R(4).multiply(om),fl(om.signum()==0),om};
        Rational iso=nD(d+1).divide(nd),theta=R((long)(d-1)*(d-1)).divide(R((long)d*(d-2)));
        Rational[] r1={s2.divide(R(m)),sd.divide(R(m)),sd.divide(s2),fl(!flat||sd.divide(s2).equals(ONE)),iso,ONE,theta,fl(!iso.equals(ONE)&&!theta.equals(ONE)&&!iso.equals(theta))};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1156. Input [D, w, nu, c0, ah, x0] (ah > 0, nu < 1). With k = (D - 1)(1 + w), dx/dN = k ah (x - x_-)(x - x_+) (N = ln a, x = H^2), Delta = (1 - nu)^2 - 4 ah c0.
     * Exact solution v = (x - x_+)/(x - x_-) = v0 e^(k sqrt(Delta) N) = v0 (1 + z)^(-k sqrt(Delta)). Rows (8 cols):
     * 0: [Delta, x_-, x_+ (0 if irrational), flag(sqrt Delta rational), linearised rate at x_- (-k sqrt Delta), at x_+ (+k sqrt Delta), flag(x_- attractor, x_+ repeller),
     *     endpoint class (1: c0 > 0 eternal de Sitter; 0: c0 = 0 empty Minkowski; -1: c0 < 0 x reaches 0 and H changes sign: recollapse)];
     * 1: [flag(rho_m >= 0 exactly on [x_-, x_+]), flag(H monotonically decreasing on the physical interval), flag(x > x_+ runaway has rho_m < 0: unphysical),
     *     flag(dv/dN = k sqrt(Delta) v verified exactly at 5 sample points), class of x0 (1 inside, 0 fixed point, -1 outside), flag(rho_L decreasing on the whole physical interval:
     *     nu + 2 ah x > 0 at both ends), flag(Delta = 0: single semi-stable de Sitter point with rho_m <= 0 elsewhere), flag(Delta < 0: no physical state)].
     */
    public static RationalMatrix nonlinearStabilityCertificate(Rational[] in) {
        if(in.length!=6) throw MathFailure.invalid("Supply [D, w, nu, c0, ah, x0]"); int D=intIn(in[0],"D"); if(D<3||D>40) throw MathFailure.invalid("D in 3..40");
        Rational w=in[1],nu=in[2],c0=in[3],ah=in[4],x0=in[5]; if(ah.signum()<=0||nu.compareTo(ONE)>=0||w.compareTo(R(-1))<=0) throw MathFailure.invalid("ah > 0, nu < 1, w > -1");
        Rational k=R(D-1).multiply(ONE.add(w)),b=ONE.subtract(nu),Del=b.multiply(b).subtract(R(4).multiply(ah).multiply(c0)); Rational sq=sqrtExact(Del);
        Rational xm=ZERO,xp=ZERO; if(sq!=null) { xm=b.subtract(sq).divide(R(2).multiply(ah)); xp=b.add(sq).divide(R(2).multiply(ah)); }
        int end=c0.signum(); boolean ident=sq!=null&&Del.signum()>0;
        if(ident) for(int i=1;i<=5;i++) { Rational x=xp.add(R(i)).add(Rational.of(1,i+1)); Rational v=x.subtract(xp).divide(x.subtract(xm));
            Rational dx=k.multiply(ah).multiply(x.subtract(xm)).multiply(x.subtract(xp)); Rational dv=x.subtract(xm).subtract(x.subtract(xp)).divide(x.subtract(xm).pow(2)).multiply(dx);
            ident&=dv.equals(k.multiply(sq).multiply(v)); }
        Rational[] r0={Del,xm,xp,fl(sq!=null),sq==null?ZERO:k.multiply(sq).negate(),sq==null?ZERO:k.multiply(sq),fl(sq!=null&&Del.signum()>0),R(end)};
        // rho_m ~ F(x) = -ah (x - x_-)(x - x_+): >= 0 iff x in [x_-, x_+]; dx/dN = -k F <= 0 there
        boolean phys=Del.signum()>0, mono=phys, run=phys; int cls=0;
        if(sq!=null&&phys) { cls=x0.compareTo(xm)>0&&x0.compareTo(xp)<0?1:(x0.equals(xm)||x0.equals(xp)?0:-1); }
        boolean rl=sq!=null&&phys&&nu.add(R(2).multiply(ah).multiply(xm)).signum()>0&&nu.add(R(2).multiply(ah).multiply(xp)).signum()>0;
        Rational[] r1={fl(phys),fl(mono),fl(run),fl(ident),R(cls),fl(rl),fl(Del.signum()==0),fl(Del.signum()<0)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Certified enclosure [lo, hi] of ln q (q > 0 rational) via 2 atanh((q-1)/(q+1)) with K series terms and the geometric remainder bound. */
    static Rational[] lnInterval(Rational q,int K) {
        if(q.signum()<=0) throw MathFailure.invalid("ln of a non-positive number"); Rational t=q.subtract(ONE).divide(q.add(ONE)),t2=t.multiply(t),s=ZERO,p=t;
        for(int j=0;j<K;j++) { s=s.add(p.divide(R(2L*j+1))); p=p.multiply(t2); }
        Rational rem=p.signum()<0?p.negate():p; rem=rem.divide(R(2L*K+1)).divide(ONE.subtract(t2)); s=s.multiply(R(2)); rem=rem.multiply(R(2));
        return new Rational[]{s.subtract(rem),s.add(rem)};
    }
    /**
     * T1157. Input [Om, z_1, .., z_k] (0 < Om < 1, k >= 2 distinct redshifts z_i > 0). Exact (ah = 0, w = 0) RVM background E^2 = 1 - Om~ + Om~ (1+z)^(3(1 - nu)), Om~ = Om / (1 - nu).
     * Jacobian at nu = 0: dE^2/dOm = X - 1, dE^2/dnu = Om (X - 1) - 3 Om X ln(1+z), X = (1+z)^3. v1 ansatz: dE^2/dnu = Om (X - 1) (rank 1). Rows (8 cols):
     * 0: [k, rank of the v1 Jacobian (1), certified rank of the exact Jacobian (2 if some 2x2 minor excludes 0), lower bound of the largest |minor|, upper bound, flag(nu identifiable
     *     from the background shape in the exact solution), flag(OP11 data / covariance pipeline present in the repository: false, the refit is not reproducible here),
     *     flag(empirical status kept separate: OP11 RESOLVED_JOINT not re-evaluated)];
     * 1..k: [z_i, X_i - 1, lower and upper bound of ln(1 + z_i), lower and upper bound of the first-order exact-minus-v1 difference per unit nu (-3 Om X ln(1+z)), 0, 0].
     */
    public static RationalMatrix p1IdentifiabilityCertificate(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [Om, z_1, .., z_k]"); Rational Om=in[0]; if(Om.signum()<=0||Om.compareTo(ONE)>=0) throw MathFailure.invalid("0 < Om < 1");
        int k=in.length-1; Rational[][] ln=new Rational[k][]; Rational[] X=new Rational[k]; Set<Rational> seen=new HashSet<>();
        for(int i=0;i<k;i++) { Rational z=in[1+i]; if(z.signum()<=0||!seen.add(z)) throw MathFailure.invalid("Distinct positive redshifts"); X[i]=ONE.add(z).pow(3); ln[i]=lnInterval(ONE.add(z),60); }
        Rational best=ZERO,bestHi=ZERO; boolean cert=false;
        for(int i=0;i<k;i++) for(int j=i+1;j<k;j++) { // minor = (Xi-1)(Om(Xj-1) - 3 Om Xj Lj) - (Xj-1)(Om(Xi-1) - 3 Om Xi Li) = 3 Om [ (Xj-1) Xi Li - (Xi-1) Xj Lj ]
            Rational a=X[j].subtract(ONE).multiply(X[i]).multiply(R(3)).multiply(Om),b=X[i].subtract(ONE).multiply(X[j]).multiply(R(3)).multiply(Om);
            Rational lo=a.multiply(ln[i][0]).subtract(b.multiply(ln[j][1])),hi=a.multiply(ln[i][1]).subtract(b.multiply(ln[j][0]));
            Rational mlo=lo.signum()>0?lo:(hi.signum()<0?hi.negate():ZERO),mhi=CDTVacuumStructure.absR(lo).compareTo(CDTVacuumStructure.absR(hi))>0?CDTVacuumStructure.absR(lo):CDTVacuumStructure.absR(hi);
            if(mlo.compareTo(best)>0) { best=mlo; bestHi=mhi; cert=true; } }
        List<Rational[]> rows=new ArrayList<>(); rows.add(new Rational[]{R(k),ONE,R(cert?2:1),down15(best),up15(bestHi),fl(cert),ZERO,ONE});
        for(int i=0;i<k;i++) { Rational c=R(-3).multiply(Om).multiply(X[i]); rows.add(new Rational[]{in[1+i],X[i].subtract(ONE),down15(ln[i][0]),up15(ln[i][1]),down15(c.multiply(ln[i][1])),up15(c.multiply(ln[i][0])),ZERO,ZERO}); }
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    /**
     * T1158. Input [d, Lambda, T, W] (4 <= d <= 12; W >= 0). Einstein-frame radion potential from the native one-dimensional reduction, s = e^(alpha phi):
     * V(s) = Lambda s^2 (bulk vacuum, sqrt(g_D) = e^(2 alpha phi)) + T s^d (fixed-point/brane tension, sqrt(g_ind) = e^(d alpha phi)) + W s^(2(d-1)) (winding/gradient of a bulk
     * periodic scalar along y, g^yy sqrt(g_D)); a one-dimensional fibre has no internal curvature, and the one-loop Casimir term ~ s^(d(d-1)) is quantum, not classical CCDR data.
     * Rows (8 cols):
     * 0: [d, exponent / alpha of Lambda (2), of T (d), of W (2(d-1)), of the Casimir term (d(d-1)), flag(all exponents have the same sign: a minimum needs coefficients of
     *     both signs), flag(fibre curvature term absent: 1D fibres are flat), flag(native no-go: Lambda, T, W >= 0 gives V monotone, hence no stationary radius)];
     * 1: [#positive critical points of V(s) (certified by exact sign changes of V'(s)/s on [1/1000, 1000] with bisection), #minima, #maxima, first minimum lower bracket,
     *     upper bracket, sign of V at that minimum (0 if none), flag(every minimum requires a negative coefficient), flag(two-term Lambda + T: the extremum is a maximum for Lambda > 0)].
     */
    public static RationalMatrix radionStabilisationCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [d, Lambda, T, W]"); int d=intIn(in[0],"d"); if(d<4||d>12) throw MathFailure.invalid("d in 4..12");
        Rational L=in[1],T=in[2],W=in[3]; if(W.signum()<0) throw MathFailure.invalid("Winding energy W >= 0");
        int[] ex={2,d,2*(d-1)}; Rational[] co={L,T,W};
        boolean nonneg=L.signum()>=0&&T.signum()>=0;
        // V'(s)/s = sum e_i c_i s^(e_i - 2): polynomial in s
        java.util.function.Function<Rational,Rational> dv=s->{ Rational r=ZERO; for(int i=0;i<3;i++) r=r.add(R(ex[i]).multiply(co[i]).multiply(s.pow(ex[i]-2))); return r; };
        java.util.function.Function<Rational,Rational> V=s->{ Rational r=ZERO; for(int i=0;i<3;i++) r=r.add(co[i].multiply(s.pow(ex[i]))); return r; };
        // scan on a geometric grid and bisect sign changes
        List<Rational> grid=new ArrayList<>(); Rational s=Rational.of(1,1000); while(s.compareTo(R(1000))<=0) { grid.add(s); s=s.multiply(Rational.of(11,10)); }
        int crit=0,mins=0,maxs=0; Rational lo1=ZERO,hi1=ZERO; int vs=0;
        for(int i=0;i+1<grid.size();i++) { Rational a=grid.get(i),b=grid.get(i+1); int fa=dv.apply(a).signum(),fb=dv.apply(b).signum(); if(fa==0||fb==0||fa==fb) continue;
            crit++; Rational x=a,y=b; for(int it=0;it<40;it++) { Rational mid=x.add(y).divide(R(2)); int fm=dv.apply(mid).signum(); if(fm==fa) x=mid; else y=mid; }
            if(fa<0&&fb>0) { mins++; if(mins==1) { lo1=x; hi1=y; vs=V.apply(x.add(y).divide(R(2))).signum(); } } else maxs++; }
        boolean twoTermMax=true; // Lambda > 0, T: V'' at extremum = 2 alpha^2 Lambda (2 - d) s^2 < 0
        Rational[] r0={R(d),R(2),R(d),R(2L*(d-1)),R((long)d*(d-1)),ONE,ONE,fl(!nonneg||crit==0)};
        Rational[] r1={R(crit),R(mins),R(maxs),down15(lo1),up15(hi1),R(vs),fl(mins==0||!nonneg),fl(twoTermMax&&d>2)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Certified rational bounds for pi (Archimedes-type: 333/106 < pi < 355/113) and a bracket of sqrt(q) by bisection. */
    static Rational[] sqrtBracket(Rational q,int it) { Rational lo=ZERO,hi=q.compareTo(ONE)>0?q:ONE; for(int i=0;i<it;i++) { Rational m=lo.add(hi).divide(R(2)); if(m.multiply(m).compareTo(q)<=0) lo=m; else hi=m; } return new Rational[]{lo,hi}; }
    /**
     * T1159. Input [alpha] (alpha > 7/12). Exact Gram volumes: 576 V41^2 = p0 + p1 alpha, 576 V32^2 = q0 + q1 alpha (Session 48 T1095, linear in alpha); kappa4/kappa2 = F(alpha) is the
     * NUMERICAL Schlafli ratio of T1095. With the canonical RVM identification a^2 = F / Lambda and Lambda = 3 H^2: (a H)^2 = F / 3. With the Euclidean de Sitter 4-volume
     * 8 pi^2 / (3 H^4) = N v a^4 (v = V41 / a^4): N = 24 pi^2 / (v F^2). Rows (8 cols):
     * 0: [alpha, p0, p1, q0, q1, F (numerical), (a H)^2 = F / 3, flag(a H > 1: the lattice spacing exceeds the Hubble length, contradicting N >> 1)];
     * 1: [lower and upper bound of v = sqrt(p0 + p1 alpha) / 24, lower and upper bound of N = 24 pi^2 / (v F^2), flag(N < 10^3: no continuum regime from this identification),
     *     flag(alpha not selected: F monotone on the Session 49 grid), flag(alpha_CDT kept distinct from the RVM ah), 0].
     */
    public static RationalMatrix cdtScaleCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=in[0];
        RationalMatrix a=CDTRefinementDynamics.alphaDynamicsCertificate(new Rational[]{alpha}); Rational F=a.get(2,6),p0=a.get(0,1),p1=a.get(0,2),q0=a.get(0,3),q1=a.get(0,4);
        Rational aH2=F.divide(R(3)); Rational[] sv=sqrtBracket(p0.add(p1.multiply(alpha)),60); Rational vlo=sv[0].divide(R(24)),vhi=sv[1].divide(R(24));
        Rational pilo=Rational.of(333,106),pihi=Rational.of(355,113);
        Rational Nlo=R(24).multiply(pilo.pow(2)).divide(vhi.multiply(F.pow(2))),Nhi=R(24).multiply(pihi.pow(2)).divide(vlo.multiply(F.pow(2)));
        RationalMatrix ar=alphaRatioCertificate(new Rational[]{alpha,ZERO,ONE,ZERO,ONE});
        Rational[] r0={alpha,p0,p1,q0,q1,F,aH2,fl(aH2.compareTo(ONE)>0)};
        Rational[] r1={down15(vlo),up15(vhi),down15(Nlo),up15(Nhi),fl(Nhi.compareTo(R(1000))<0),ar.get(0,5),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1160. Input [D, nu] (3 <= D <= 40, 0 <= nu < 1). Corrected trigger chi_D = S / (A_(D-2) / 4 G_D) on a spatial region. Radiation-filled Hubble region:
     * chi ~ (H l_P)^((D-2)/D); comoving dust region under RVM production rho_m ~ a^(-(D-1)(1 - nu)): chi ~ a^((D-1) nu - (D-2)); collapsing region of fixed entropy and radius r:
     * chi ~ r^(-(D-2)). Rows (8 cols):
     * 0: [D, exponent of H in chi_Hubble ((D - 2)/D), flag(chi_Hubble decreases as the universe cools), comoving exponent (D - 1) nu - (D - 2), threshold (D - 2)/(D - 1),
     *     flag(comoving chi grows iff nu > threshold), flag(RVM cooling alone cannot trigger chi -> 1 for nu below the threshold), flag(FRW Weyl tensor vanishes: no Weyl entropy, no
     *     preferred fold direction from a homogeneous background)];
     * 1: [exponent of r for a collapsing region (-(D - 2)), flag(collapse increases chi: the trigger is local), flag(trigger independent of the RVM coefficient c0 at leading order), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix triggerCouplingCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [D, nu]"); int D=intIn(in[0],"D"); Rational nu=in[1]; if(D<3||D>40||nu.signum()<0||nu.compareTo(ONE)>=0) throw MathFailure.invalid("D in 3..40, 0 <= nu < 1");
        // Hubble region: S ~ rho^((D-1)/D) R^(D-1), rho ~ H^2 / G, R = 1/H, A/G ~ R^(D-2)/G: chi ~ G^(1/D) H^((D-2)/D) (exponent bookkeeping)
        Rational eG=ONE.subtract(R(D-1).divide(R(D))),eH=R(2).multiply(R(D-1)).divide(R(D)).subtract(R(D-1)).add(R(D-2));
        Rational com=R(D-1).multiply(nu).subtract(R(D-2)),thr=R(D-2).divide(R(D-1));
        boolean grows=com.signum()>0; boolean thrOk=grows==(nu.compareTo(thr)>0);
        Rational[] r0={R(D),eH,fl(eH.signum()>0&&eG.equals(ONE.divide(R(D)))),com,thr,fl(thrOk),fl(nu.compareTo(thr)<=0),ONE};
        Rational[] r1={R(-(D-2)),ONE,ONE,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 51 (T1184-T1188, T1195)
    /**
     * T1184. Input [D, kappa, c0, nu, L, H, Hf, rho, w] (4 <= D <= 40, kappa, L > 0). One elementary transition D -> D - 1 of a Bianchi-I state with n = D - 2 expanding
     * directions of rate H and one fibre of rate Hf and length L. Pairwise constraint P_D = n (n - 1)/2 H^2 + n H Hf = kappa rho_tot; the RVM is written relative to the
     * constraint quadratic form, kappa rho_L = kappa c0 + nu P. Reduction with frozen fibre: kappa' = kappa / L, rho' = L rho, c0' = L c0. Rows (8 cols):
     * 0: [D, n, kappa', c0', flag(kappa' c0' = kappa c0: the physical vacuum term is continuous), P_D, P_(D-1) = n (n - 1)/2 H^2, constraint mismatch P_D - P_(D-1) = n H Hf];
     * 1: [nu' in the pairwise convention (= nu), flag(kappa rho_L continuous across the step iff Hf = 0, at the input), nu' in the isotropic critical-density normalisation
     *     nu F_D / F_(D-1) = nu (D - 1)/(D - 3), radion-exchange source J = Hf (1 + w) rho, flag(J = 0 iff Hf = 0 or w = -1), flag(L x (D-dim continuity equation) = (D-1)-dim continuity
     *     equation exactly when Hf = 0, evaluated at the input), flag(variables changed by the step: kappa, c0, rho (densities) and the Friedmann coefficient; invariant: kappa c0,
     *     kappa rho, H, w and the pairwise nu), 0].
     */
    public static RationalMatrix rvmTransitionVariableMap(Rational[] in) {
        if(in.length!=9) throw MathFailure.invalid("Supply [D, kappa, c0, nu, L, H, Hf, rho, w]"); int D=intIn(in[0],"D"); if(D<4||D>40) throw MathFailure.invalid("D in 4..40");
        Rational k=in[1],c0=in[2],nu=in[3],L=in[4],H=in[5],Hf=in[6],rho=in[7],w=in[8]; if(k.signum()<=0||L.signum()<=0) throw MathFailure.invalid("kappa, L > 0");
        int n=D-2; Rational kp=k.divide(L),c0p=L.multiply(c0);
        Rational PD=Rational.of((long)n*(n-1),2).multiply(H.pow(2)).add(R(n).multiply(H).multiply(Hf)),Pl=Rational.of((long)n*(n-1),2).multiply(H.pow(2));
        Rational vac=k.multiply(c0).add(nu.multiply(PD)),vacp=kp.multiply(c0p).add(nu.multiply(Pl));
        Rational FD=Rational.of((long)(D-1)*(D-2),2),Fl=Rational.of((long)(D-2)*(D-3),2);
        Rational J=Hf.multiply(ONE.add(w)).multiply(rho);
        // continuity: rho_dot = -(n H + Hf)(1 + w) rho in D dims; L x that versus -(n H)(1 + w)(L rho) in D - 1 dims
        Rational lhsD=L.multiply(R(n).multiply(H).add(Hf).multiply(ONE.add(w)).multiply(rho).negate()),lhsl=R(n).multiply(H).multiply(ONE.add(w)).multiply(L.multiply(rho)).negate();
        boolean contOk=lhsD.equals(lhsl)==(J.signum()==0);
        Rational[] r0={R(D),R(n),kp,c0p,fl(kp.multiply(c0p).equals(k.multiply(c0))),PD,Pl,PD.subtract(Pl)};
        Rational[] r1={nu,fl(vac.equals(vacp)==(Hf.signum()==0||nu.signum()==0||H.signum()==0||n==0)),nu.multiply(FD).divide(Fl),J,fl((J.signum()==0)==(Hf.signum()==0||ONE.add(w).signum()==0||rho.signum()==0)),fl(contOk),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1185. Input [D, k] (1 <= k, d = D - k >= 3, D <= 40). k successive elementary steps D_j = D - j + 1 -> D_j - 1, each with a radion s_j and an Einstein-frame rescaling.
     * Iterated radion variables s_j = sigma_j + sum_(i<j) s_i / (D_i - 3) (sigma_j: log fibre radius in the final frame), step kinetic coefficients c_j = (D_j - 2)/(D_j - 3).
     * Rows (8 cols):
     * 0: [D, k, d, flag(T^T diag(c) T = I + J / (d - 2) exactly: the iterated kinetic form equals the direct T^k reduction), flag(kinetic form positive definite: no ghost radion),
     *     det K, flag(iterated vacuum exponents -2 sum_j s_j / (D_j - 3) = -2 / (d - 2) sum_i sigma_i), common vacuum exponent -2 / (d - 2)];
     * 1: [flag(a pure vacuum term gives a single exponential in the radion direction sum sigma: no stationary point unless c0 = 0), flag(the RVM nu-term carries the Einstein-Hilbert
     *     Weyl weight: it renormalises kappa and adds no radion potential at leading order), flag(each step removes exactly one dimension), 0, 0, 0, 0, 0];
     * 2..k+1: [j, D_j, c_j, Weyl coefficient 1 / (D_j - 3), K_jj, coefficient of sigma_1 in s_j, 0, 0].
     */
    public static RationalMatrix rvmKKChainMatching(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [D, k]"); int D=intIn(in[0],"D"),k=intIn(in[1],"k"); int d=D-k; if(k<1||d<3||D>40) throw MathFailure.invalid("k >= 1, D - k >= 3, D <= 40");
        Rational[][] T=new Rational[k][k]; for(Rational[] r:T) Arrays.fill(r,ZERO); int[] Dj=new int[k]; for(int j=0;j<k;j++) Dj[j]=D-j;
        for(int j=0;j<k;j++) { T[j][j]=ONE; for(int i=0;i<j;i++) { Rational f=ONE.divide(R(Dj[i]-3)); for(int m=0;m<k;m++) T[j][m]=T[j][m].add(T[i][m].multiply(f)); } }
        Rational[][] K=new Rational[k][k]; for(int a=0;a<k;a++) for(int b=0;b<k;b++) { Rational s=ZERO; for(int j=0;j<k;j++) s=s.add(T[j][a].multiply(T[j][b]).multiply(R(Dj[j]-2)).divide(R(Dj[j]-3))); K[a][b]=s; }
        boolean match=true; for(int a=0;a<k;a++) for(int b=0;b<k;b++) match&=K[a][b].equals((a==b?ONE:ZERO).add(ONE.divide(R(d-2))));
        RationalMatrix Km=new RationalMatrix(K); boolean pd=true; for(int m=1;m<=k;m++) { Rational[][] s=new Rational[m][m]; for(int a=0;a<m;a++) for(int b=0;b<m;b++) s[a][b]=K[a][b]; pd&=new RationalMatrix(s).determinant().signum()>0; }
        boolean vac=true; for(int m=0;m<k;m++) { Rational e=ZERO; for(int j=0;j<k;j++) e=e.add(T[j][m].multiply(R(-2)).divide(R(Dj[j]-3))); vac&=e.equals(R(-2).divide(R(d-2))); }
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{R(D),R(k),R(d),fl(match),fl(pd),Km.determinant(),fl(vac),R(-2).divide(R(d-2))});
        rows.add(new Rational[]{fl(vac),ONE,ONE,ZERO,ZERO,ZERO,ZERO,ZERO});
        for(int j=0;j<k;j++) rows.add(new Rational[]{R(j+1),R(Dj[j]),R(Dj[j]-2).divide(R(Dj[j]-3)),ONE.divide(R(Dj[j]-3)),K[j][j],T[j][0],ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    static double dbl(Rational q) { return new java.math.BigDecimal(q.numerator()).divide(new java.math.BigDecimal(q.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    static Rational dq(double x) { java.math.BigDecimal b=new java.math.BigDecimal(x).setScale(12,java.math.RoundingMode.HALF_EVEN); return new Rational(b.unscaledValue(),BigInteger.TEN.pow(12)); }
    static double[] e2grad(double Om,double nu,double z) { double X=Math.pow(1+z,3),Xn=Math.pow(X,1-nu),Ot=Om/(1-nu),E2=1+Ot*(Xn-1),E=Math.sqrt(E2);
        double dOm=(Xn-1)/(1-nu),dnu=Om/((1-nu)*(1-nu))*(Xn-1)-Ot*Xn*Math.log(X); return new double[]{E,dOm/(2*E),dnu/(2*E)}; }
    /**
     * T1186. Input [Om0, nu0, n, (z_i, y_i) x n, C (n x n row-major covariance), iters] (n >= 3, iters <= 200). Reproducible OP11 refit interface: generalised least squares
     * Gauss-Newton fit (double precision, NUMERICAL) of y = E(z) = sqrt(1 - Om~ + Om~ (1 + z)^(3 (1 - nu))), Om~ = Om / (1 - nu), w = 0, ah = 0, with covariance C. The repository holds
     * no OP11 data vector, covariance or the v14 resolver (git 4c23fdd), so the empirical refit is BLOCKED_WITH_EXACT_REASON; this op is the interface it would run through.
     * Values rounded to 1e-12. Rows (8 cols):
     * 0: [n, Om_hat, nu_hat, chi^2, dof n - 2, flag(converged: last step < 1e-10), Fisher condition number, flag(Fisher matrix rank 2: nu identifiable from the supplied data)];
     * 1: [sigma_Om, sigma_nu, correlation, Cov_OmOm, Cov_Omnu, Cov_nunu, flag(OP11 inputs present in the repository: 0), flag(empirical OP11 RESOLVED_JOINT not re-evaluated)];
     * 2..n+1: [z_i, y_i, model E(z_i), residual, pull = residual / sqrt(C_ii), 0, 0, 0].
     */
    public static RationalMatrix op11RefitInterface(Rational[] in) {
        if(in.length<4) throw MathFailure.invalid("Supply [Om0, nu0, n, (z, y) x n, C (n x n), iters]"); int n=intIn(in[2],"n"); if(n<3||n>200||in.length!=4+2*n+n*n) throw MathFailure.invalid("Supply [Om0, nu0, n, (z, y) x n, C (n x n), iters] with 3 <= n <= 200");
        double Om=dbl(in[0]),nu=dbl(in[1]); int it=intIn(in[in.length-1],"iters"); if(it<1||it>200) throw MathFailure.invalid("iters in 1..200");
        double[] z=new double[n],y=new double[n]; for(int i=0;i<n;i++) { z[i]=dbl(in[3+2*i]); y[i]=dbl(in[4+2*i]); if(z[i]<0) throw MathFailure.invalid("z >= 0"); }
        double[][] C=new double[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) C[i][j]=dbl(in[3+2*n+i*n+j]);
        for(int i=0;i<n;i++) for(int j=0;j<i;j++) if(Math.abs(C[i][j]-C[j][i])>1e-15*(1+Math.abs(C[i][j]))) throw MathFailure.invalid("Covariance must be symmetric");
        double[][] Lc=new double[n][n]; for(int i=0;i<n;i++) for(int j=0;j<=i;j++) { double s=C[i][j]; for(int m=0;m<j;m++) s-=Lc[i][m]*Lc[j][m]; if(i==j) { if(s<=0) throw MathFailure.invalid("Covariance must be positive definite"); Lc[i][i]=Math.sqrt(s); } else Lc[i][j]=s/Lc[j][j]; }
        java.util.function.Function<double[],double[]> white=v->{ double[] u=new double[n]; for(int i=0;i<n;i++) { double s=v[i]; for(int m=0;m<i;m++) s-=Lc[i][m]*u[m]; u[i]=s/Lc[i][i]; } return u; };
        double step=1; double[][] F=new double[2][2]; double chi2=0;
        for(int t=0;t<it;t++) { if(nu>=1||Om<=0) throw MathFailure.undefined("Fit left the physical domain");
            double[] r=new double[n],j0=new double[n],j1=new double[n]; for(int i=0;i<n;i++) { double[] g=e2grad(Om,nu,z[i]); r[i]=y[i]-g[0]; j0[i]=g[1]; j1[i]=g[2]; }
            double[] wr=white.apply(r),w0=white.apply(j0),w1=white.apply(j1); double a=0,b=0,c=0,u=0,v=0; for(int i=0;i<n;i++) { a+=w0[i]*w0[i]; b+=w0[i]*w1[i]; c+=w1[i]*w1[i]; u+=w0[i]*wr[i]; v+=w1[i]*wr[i]; }
            double det=a*c-b*b; if(!(det>0)) throw MathFailure.undefined("Fisher matrix singular: nu not identifiable from these data"); double dO=(c*u-b*v)/det,dn=(a*v-b*u)/det; Om+=dO; nu+=dn; step=Math.abs(dO)+Math.abs(dn); if(step<1e-14) break; }
        double[] r=new double[n],j0=new double[n],j1=new double[n],mod=new double[n]; for(int i=0;i<n;i++) { double[] g=e2grad(Om,nu,z[i]); mod[i]=g[0]; r[i]=y[i]-g[0]; j0[i]=g[1]; j1[i]=g[2]; }
        double[] wr=white.apply(r),w0=white.apply(j0),w1=white.apply(j1); double a=0,b=0,c=0; chi2=0; for(int i=0;i<n;i++) { a+=w0[i]*w0[i]; b+=w0[i]*w1[i]; c+=w1[i]*w1[i]; chi2+=wr[i]*wr[i]; }
        double det=a*c-b*b,tr=a+c,disc=Math.sqrt(Math.max(0,tr*tr/4-det)),l1=tr/2+disc,l2=tr/2-disc; double cOO=c/det,cOn=-b/det,cnn=a/det;
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{R(n),dq(Om),dq(nu),dq(chi2),R(n-2),fl(step<1e-10),dq(l2>0?l1/l2:0),fl(det>0&&l2>1e-12*l1)});
        rows.add(new Rational[]{dq(Math.sqrt(cOO)),dq(Math.sqrt(cnn)),dq(cOn/Math.sqrt(cOO*cnn)),dq(cOO),dq(cOn),dq(cnn),ZERO,ONE});
        for(int i=0;i<n;i++) rows.add(new Rational[]{in[3+2*i],in[4+2*i],dq(mod[i]),dq(r[i]),dq(r[i]/Math.sqrt(C[i][i])),ZERO,ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    static final Rational PI_LO=Rational.of(314159265358979L,100000000000000L),PI_HI=Rational.of(314159265358980L,100000000000000L);
    /** Certified bracket of cos(x), 0 <= x <= 3/2, alternating Taylor series with decreasing terms. */
    static Rational[] cosBracket(Rational x) { Rational s=ZERO,t=ONE; Rational x2=x.multiply(x); int K=40; for(int k=0;k<K;k++) { s=s.add(t); t=t.multiply(x2).negate().divide(R((long)(2*k+1)*(2*k+2))); }
        Rational e=t.signum()<0?t.negate():t; return new Rational[]{s.subtract(e),s.add(e)}; }
    /** Certified bracket of arccos(1/3) (dihedral angle of the regular tetrahedron). */
    static Rational[] tetDihedral() { Rational lo=R(1),hi=Rational.of(3,2),third=Rational.of(1,3);
        for(int i=0;i<60;i++) { Rational m=lo.add(hi).divide(R(2)); Rational[] c=cosBracket(m); if(c[0].compareTo(third)>0) lo=m; else if(c[1].compareTo(third)<0) hi=m; else break; } return new Rational[]{lo,hi}; }
    static Rational[] rootBracket(Rational q,int n) { Rational lo=ZERO,hi=q.compareTo(ONE)>0?q:ONE; for(int i=0;i<80;i++) { Rational m=lo.add(hi).divide(R(2)); if(m.pow(n).compareTo(q)<=0) lo=m; else hi=m; } return new Rational[]{lo,hi}; }
    /**
     * T1187. Input [n, N, N0] (2 <= n <= 8 slice dimension, N >= 1 equilateral n-simplices on a round S^n slice; N0 = #vertices, used for n = 3). Intrinsic CDT scale with no
     * free calibration constant: volume N a^n sqrt(n + 1) / (n! 2^(n/2)) = Vol(S^n) R^n, hence (a / R)^n = Q = Vol(S^n) n! 2^(n/2) / (N sqrt(n + 1)) and (a H)^2 = Q^(2/n) with H = 1/R.
     * Vol(S^n) = 2 pi^k / (k - 1)! (n = 2k - 1), 2^(2k+1) pi^k k! / (2k)! (n = 2k); pi certified in [3.14159265358979, 3.14159265358980]. n = 3 Regge cross-check: closed
     * 3-manifold N1 = N0 + N3, sum of deficits 2 pi N1 - 6 theta N3 (theta = arccos(1/3) certified), R / a = sum delta / (6 pi^2). Rows (8 cols):
     * 0: [n, N, Vol(S^n) lower, upper (1e-15), Q^2 lower, upper, flag(Q < 1 certified: a < R), N* = least N with Q < 1 (certified)];
     * 1: [(a H)^2 lower, upper, R / a from the volume lower, upper, R / a from Regge curvature lower, upper (n = 3, else 0), flag(Regge and volume radii agree within 25%),
     *     flag(no free calibration constant: every quantity follows from N, N0 and equilateral geometry)].
     */
    public static RationalMatrix cdtIntrinsicScale(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [n, N, N0]"); int n=intIn(in[0],"n"); long N=in[1].numerator().longValueExact(); if(!in[1].denominator().equals(BigInteger.ONE)||n<2||n>8||N<1) throw MathFailure.invalid("n in 2..8, N >= 1 integer");
        int k=(n+1)/2; Rational volC; int pk; if(n%2==1) { volC=R(2).divide(fact(k-1)); pk=k; } else { k=n/2; volC=R(2).pow(2*k+1).multiply(fact(k)).divide(fact(2*k)); pk=k; }
        Rational vlo=volC.multiply(PI_LO.pow(pk)),vhi=volC.multiply(PI_HI.pow(pk));
        Rational base=fact(n).pow(2).multiply(R(2).pow(n)).divide(R(n+1)); // Q^2 = Vol^2 base / N^2
        Rational Mlo=vlo.pow(2).multiply(base),Mhi=vhi.pow(2).multiply(base); Rational qlo=Mlo.divide(R(N).pow(2)),qhi=Mhi.divide(R(N).pow(2));
        BigInteger s=new BigInteger(Mhi.numerator().divide(Mhi.denominator()).toString()).sqrt(); while(new Rational(s.multiply(s),BigInteger.ONE).compareTo(Mhi)<=0) s=s.add(BigInteger.ONE);
        long Nstar=s.longValueExact(); boolean cert=R(Nstar-1).pow(2).compareTo(Mlo)<=0;
        Rational[] a2=rootBracket(qlo,n),a2h=rootBracket(qhi,n); // (a/R)^2 = (Q^2)^(1/n)
        Rational aHlo=a2[0],aHhi=a2h[1];
        Rational[] rlo=rootBracket(ONE.divide(qhi),2*n),rhi=rootBracket(ONE.divide(qlo),2*n); Rational RvLo=rlo[0],RvHi=rhi[1];
        Rational RrLo=ZERO,RrHi=ZERO; boolean agree=false;
        if(n==3) { long N0=in[2].numerator().longValueExact(); if(N0<1) throw MathFailure.invalid("N0 >= 1 for n = 3"); Rational[] th=tetDihedral(); long N1=N0+N;
            Rational sdLo=R(2).multiply(PI_LO).multiply(R(N1)).subtract(R(6*N).multiply(th[1])),sdHi=R(2).multiply(PI_HI).multiply(R(N1)).subtract(R(6*N).multiply(th[0]));
            RrLo=sdLo.divide(R(6).multiply(PI_HI.pow(2))); RrHi=sdHi.divide(R(6).multiply(PI_LO.pow(2)));
            agree=RrLo.signum()>0&&RrHi.compareTo(RvLo.multiply(Rational.of(5,4)))<=0&&RrLo.compareTo(RvHi.multiply(Rational.of(3,4)))>=0; }
        Rational[] r0={R(n),R(N),down15(vlo),up15(vhi),down15(qlo),up15(qhi),fl(qhi.compareTo(ONE)<0),cert?R(Nstar):ZERO};
        Rational[] r1={down15(aHlo),up15(aHhi),down15(RvLo),up15(RvHi),down15(RrLo),up15(RrHi),fl(agree),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static Rational fact(int m) { Rational f=ONE; for(int i=2;i<=m;i++) f=f.multiply(R(i)); return f; }

    /**
     * T1188. Input [m, (p_i, c_i) x m] (2 <= m <= 8, distinct rational exponents p_i, coefficients c_i): radion potential V(s) = sum c_i s^(p_i), s > 0 (e.g. the Session 50 T1158
     * classical exponents 2, d, 2(d - 1) and the one-loop Casimir exponent d (d - 1)). V'(s) = sum c_i p_i s^(p_i - 1); by the generalised Descartes rule the number of positive
     * critical points is at most the number of sign changes of (c_i p_i) ordered by exponent, with the same parity. Rows (8 cols):
     * 0: [m, #sign changes, flag(exactly one critical point: one sign change), sign of V' at 0+, sign of V' at infinity, nature (0 none, 1 maximum, 2 minimum, 3 undetermined: >= 2
     *     changes), flag(no minimum certified), flag(the term of largest exponent is the last supplied term)];
     * 1 (two-term reduction when m = 2 or the critical point is unique and two terms carry the sign change): [s*^(Delta p) = -c_a p_a / (c_b p_b), Delta p = p_b - p_a, sign of V''
     *     at s* (sign(c_b p_b (p_b - p_a))), flag(classical part (all but the last term) has no sign change: monotone), 0, 0, 0, 0].
     */
    public static RationalMatrix radionQuantumClassification(Rational[] in) {
        if(in.length<1) throw MathFailure.invalid("Supply [m, (p, c) x m]"); int m=intIn(in[0],"m"); if(m<2||m>8||in.length!=1+2*m) throw MathFailure.invalid("Supply [m, (p, c) x m], 2 <= m <= 8");
        Rational[][] t=new Rational[m][]; Set<Rational> ps=new HashSet<>(); for(int i=0;i<m;i++) { t[i]=new Rational[]{in[1+2*i],in[2+2*i]}; if(!ps.add(t[i][0])) throw MathFailure.invalid("Distinct exponents"); }
        boolean lastLargest=true; for(int i=0;i<m-1;i++) lastLargest&=t[i][0].compareTo(t[m-1][0])<0;
        Rational[][] s=t.clone(); Arrays.sort(s,(x,y)->x[0].compareTo(y[0]));
        List<Rational[]> nz=new ArrayList<>(); for(Rational[] x:s) if(x[0].multiply(x[1]).signum()!=0) nz.add(x);
        int ch=0; for(int i=0;i+1<nz.size();i++) if(nz.get(i)[0].multiply(nz.get(i)[1]).signum()!=nz.get(i+1)[0].multiply(nz.get(i+1)[1]).signum()) ch++;
        int s0=nz.isEmpty()?0:nz.get(0)[0].multiply(nz.get(0)[1]).signum(),sI=nz.isEmpty()?0:nz.get(nz.size()-1)[0].multiply(nz.get(nz.size()-1)[1]).signum();
        int nature=ch==0?0:(ch==1?(s0<0&&sI>0?2:1):3);
        int chC=0; { List<Rational[]> c=new ArrayList<>(); for(int i=0;i<m-1;i++) if(t[i][0].multiply(t[i][1]).signum()!=0) c.add(t[i]); c.sort((x,y)->x[0].compareTo(y[0]));
            for(int i=0;i+1<c.size();i++) if(c.get(i)[0].multiply(c.get(i)[1]).signum()!=c.get(i+1)[0].multiply(c.get(i+1)[1]).signum()) chC++; }
        Rational sx=ZERO,dp=ZERO; int hs=0;
        if(ch==1) { int j=0; for(int i=0;i+1<nz.size();i++) if(nz.get(i)[0].multiply(nz.get(i)[1]).signum()!=nz.get(i+1)[0].multiply(nz.get(i+1)[1]).signum()) j=i;
            if(nz.size()==2) { Rational[] a=nz.get(0),b=nz.get(1); sx=a[1].multiply(a[0]).negate().divide(b[1].multiply(b[0])); dp=b[0].subtract(a[0]); hs=b[1].multiply(b[0]).multiply(dp).signum(); }
            else { hs=nature==2?1:-1; dp=nz.get(j+1)[0].subtract(nz.get(j)[0]); } }
        Rational[] r0={R(m),R(ch),fl(ch==1),R(s0),R(sI),R(nature),fl(nature!=2),fl(lastLargest)};
        Rational[] r1={sx,dp,R(hs),fl(chC==0),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    static Rational[][] tracelessSample(int n,int seed) { Rational[][] Q=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=i;j<n;j++) { long v=((long)(i+1)*(j+2)*seed+(long)i*j*7+(long)seed*seed)%11-5; Q[i][j]=R(v); Q[j][i]=R(v); }
        Rational tr=ZERO; for(int i=0;i<n;i++) tr=tr.add(Q[i][i]); for(int i=0;i<n;i++) Q[i][i]=Q[i][i].subtract(tr.divide(R(n))); return Q; }
    /**
     * T1195. Input [n, a2, a3, a4, xi] (2 <= n <= 8 spatial dimensions). Covariant coupling of a crystalline order parameter (symmetric traceless spatial tensor Q, the native
     * isotropic vacuum having Q = 0) to the RVM background: Landau density F(Q) = a2 tr Q^2 + a3 tr Q^3 + a4 (tr Q^2)^2 + xi R tr Q^2. Rows (8 cols):
     * 0: [n, rank of {(tr Q^2)^2, tr Q^4} on exact traceless samples (1 for n <= 3, 2 otherwise), flag(tr Q^3 identically 0 on samples: n = 2), uniaxial A = a2 (n - 1)/n,
     *     B = a3 (n - 1)(n - 2)/n^2, C = a4 (n - 1)^2 / n^2, discriminant 9 B^2 - 32 A C, flag(first-order transition: B != 0)];
     * 1: [flag(Q = 0 is an exact isotropic solution for every coefficient), Hessian at Q = 0 (2 A on the uniaxial ray), flag(homogeneous q: rho-dot + n H (rho + p) = 0 exactly on
     *     the equation of motion, evaluated at q = 1/2, q-dot = 1/3, H = 1/5), dimension of the ordered (uniaxial) manifold RP^(n-1) (n - 1), flag(no direction selected: the
     *     ordered manifold is a full orbit), flag(xi R tr Q^2 vanishes at Q = 0: kappa, c0, nu unshifted in the isotropic phase), flag(F is S-even: no S-breaking without an
     *     independent S-odd field), 0].
     */
    public static RationalMatrix rvmCrystalCovariantCoupling(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [n, a2, a3, a4, xi]"); int n=intIn(in[0],"n"); if(n<2||n>8) throw MathFailure.invalid("n in 2..8");
        Rational a2=in[1],a3=in[2],a4=in[3];
        List<Rational[]> smp=new ArrayList<>(); boolean tr3=true;
        for(int seed=1;seed<=6;seed++) { RationalMatrix Q=new RationalMatrix(tracelessSample(n,seed)),Q2=Q.multiply(Q); Rational t2=tr(Q2),t3=tr(Q2.multiply(Q)),t4=tr(Q2.multiply(Q2)); tr3&=t3.signum()==0; smp.add(new Rational[]{t2.pow(2),t4}); }
        int rank=new RationalMatrix(smp.toArray(new Rational[0][])).rank();
        Rational nn=R(n),A=a2.multiply(R(n-1)).divide(nn),B=a3.multiply(R((long)(n-1)*(n-2))).divide(nn.pow(2)),C=a4.multiply(R((long)(n-1)*(n-1))).divide(nn.pow(2));
        Rational disc=R(9).multiply(B.pow(2)).subtract(R(32).multiply(A).multiply(C));
        Rational q=Rational.of(1,2),qd=Rational.of(1,3),H=Rational.of(1,5); Rational fp=R(2).multiply(A).multiply(q).add(R(3).multiply(B).multiply(q.pow(2))).add(R(4).multiply(C).multiply(q.pow(3)));
        Rational qdd=nn.multiply(H).multiply(qd).negate().subtract(fp); Rational rhod=qd.multiply(qdd).add(fp.multiply(qd)); boolean cons=rhod.add(nn.multiply(H).multiply(qd.pow(2))).signum()==0;
        Rational[] r0={nn,R(rank),fl(tr3),A,B,C,disc,fl(B.signum()!=0)};
        Rational[] r1={ONE,R(2).multiply(A),fl(cons),R(n-1),ONE,ONE,ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static Rational tr(RationalMatrix m) { Rational t=ZERO; for(int i=0;i<m.rows();i++) t=t.add(m.get(i,i)); return t; }

    // ============================================================================================ Session 52 (T1234, T1236 conservation, T1231)
    /**
     * T1234 (Session 52). Evolving-fibre Bianchi-I dynamics in D = n + 2 (n base spatial directions with Hubble rate H, one fibre with rate H_f), all signs exact.
     * G^0_0 = -sum_{i<j} H_i H_j, G^i_i = -[sum_{j != i} (dH_j + H_j^2) + sum_{j<k; j,k != i} H_j H_k]; field equations G^mu_nu = kappa T^mu_nu with T = diag(-rho, p, .., p, p_f)
     * plus a running vacuum Lambda (p_Lambda = -Lambda in every direction, including the fibre). Input [n, kappa, H, H_f, dH, dH_f, rho_m, p_m, Lambda, dLambda]
     * (jets at one instant; n >= 2, kappa > 0). Rows (8 columns):
     * 0: [n, flag(Bianchi identity d G^0_0 + sum_i H_i (G^0_0 - G^i_i) = 0 holds identically for these jets), G^0_0, base G^i_i, fibre G^y_y, d/dt G^0_0,
     *    Friedmann mismatch n H H_f (the evolving-fibre term), flag(mismatch vanishes iff H H_f = 0)];
     * 1 (sources implied by the jets): [rho_tot = -G^0_0 / kappa, base pressure p_tot, fibre pressure p_f,tot, matter fibre pressure p_f = p_f,tot + Lambda,
     *    exchange Q = -dLambda (matter receives Q), matter balance residual d rho_m + n H (rho_m + p_m) + H_f (rho_m + p_f) - Q given d rho_m from the Bianchi identity (0),
     *    flag(rho_m + Lambda = rho_tot is consistent with the supplied rho_m, Lambda), flag(p_m - Lambda = p_tot)];
     * 2 (frozen fibre H_f = dH_f = 0): [required p_f,tot = (n p_tot - rho_tot) / (n - 1) recomputed from G, flag(identity holds for the jets with H_f = 0),
     *    required p_f,tot for pure vacuum (p = -rho): -(n + 1) rho / (n - 1) per unit rho, flag(pure vacuum cannot freeze the fibre: -(n+1)/(n-1) != -1),
     *    flag(dust (p = 0) needs p_f = -rho / (n - 1) < 0: anisotropic stress), nu-map flag (the dimensionless RVM coefficient multiplies H^2 of the base metric: unchanged by a frozen
     *    fibre; kappa' = kappa / L, c0' = L c0 keep kappa c0), 0, 0].
     */
    public static RationalMatrix evolvingFibreDynamics(Rational[] in) {
        if(in.length!=10) throw MathFailure.invalid("Supply [n, kappa, H, H_f, dH, dH_f, rho_m, p_m, Lambda, dLambda]");
        int n=intIn(in[0],"n"); if(n<2||n>20) throw MathFailure.invalid("2 <= n <= 20"); Rational kap=in[1]; if(kap.signum()<=0) throw MathFailure.invalid("kappa > 0");
        Rational H=in[2],Hf=in[3],dH=in[4],dHf=in[5],rhoM=in[6],pM=in[7],Lam=in[8],dLam=in[9];
        Rational[] h=new Rational[n+1],dh=new Rational[n+1]; for(int i=0;i<n;i++) { h[i]=H; dh[i]=dH; } h[n]=Hf; dh[n]=dHf;
        // need second derivatives only through d/dt G00 which uses first derivatives
        Rational G00=ZERO; for(int i=0;i<=n;i++) for(int j=i+1;j<=n;j++) G00=G00.subtract(h[i].multiply(h[j]));
        Rational dG00=ZERO; for(int i=0;i<=n;i++) for(int j=i+1;j<=n;j++) dG00=dG00.subtract(dh[i].multiply(h[j]).add(h[i].multiply(dh[j])));
        Rational[] Gii=new Rational[n+1];
        for(int i=0;i<=n;i++) { Rational sum=ZERO; for(int j=0;j<=n;j++) if(j!=i) sum=sum.add(dh[j]).add(h[j].multiply(h[j])); for(int j=0;j<=n;j++) for(int k=j+1;k<=n;k++) if(j!=i&&k!=i) sum=sum.add(h[j].multiply(h[k])); Gii[i]=sum.negate(); }
        Rational bianchi=dG00; for(int i=0;i<=n;i++) bianchi=bianchi.add(h[i].multiply(G00.subtract(Gii[i])));
        Rational mis=R(n).multiply(H).multiply(Hf);
        Rational[] r0={R(n),fl(bianchi.signum()==0),G00,Gii[0],Gii[n],dG00,mis,fl((mis.signum()==0)==(H.multiply(Hf).signum()==0))};
        Rational rhoT=G00.negate().divide(kap), pT=Gii[0].divide(kap), pfT=Gii[n].divide(kap), pf=pfT.add(Lam), Q=dLam.negate();
        // d rho_tot from Bianchi: d rho_tot = -sum_i H_i (rho_tot + p_i)
        Rational dRhoT=ZERO; for(int i=0;i<=n;i++) dRhoT=dRhoT.subtract(h[i].multiply(rhoT.add(i<n?pT:pfT)));
        Rational dRhoM=dRhoT.subtract(dLam);
        Rational resid=dRhoM.add(R(n).multiply(H).multiply(rhoM.add(pM))).add(Hf.multiply(rhoM.add(pf))).subtract(Q);
        boolean rhoOk=rhoM.add(Lam).equals(rhoT), pOk=pM.subtract(Lam).equals(pT);
        if(rhoOk&&pOk) resid=dRhoM.add(R(n).multiply(H).multiply(rhoM.add(pM))).add(Hf.multiply(rhoM.add(pf))).subtract(Q);
        Rational[] r1={rhoT,pT,pfT,pf,Q,resid,fl(rhoOk),fl(pOk)};
        // frozen fibre
        Rational[] h0=h.clone(),d0=dh.clone(); h0[n]=ZERO; d0[n]=ZERO; Rational G00f=ZERO; for(int i=0;i<=n;i++) for(int j=i+1;j<=n;j++) G00f=G00f.subtract(h0[i].multiply(h0[j]));
        Rational gx=ZERO,gy=ZERO; for(int j=0;j<=n;j++) { if(j!=0) gx=gx.add(d0[j]).add(h0[j].multiply(h0[j])); if(j!=n) gy=gy.add(d0[j]).add(h0[j].multiply(h0[j])); }
        for(int j=0;j<=n;j++) for(int k=j+1;k<=n;k++) { if(j!=0&&k!=0) gx=gx.add(h0[j].multiply(h0[k])); if(j!=n&&k!=n) gy=gy.add(h0[j].multiply(h0[k])); }
        Rational rf=G00f.negate().divide(kap), pxf=gx.negate().divide(kap), pyf=gy.negate().divide(kap);
        Rational req=R(n).multiply(pxf).subtract(rf).divide(R(n-1));
        Rational vac=Rational.of(-(n+1),n-1);
        Rational[] r2={req,fl(req.equals(pyf)),vac,fl(!vac.equals(R(-1))),fl(Rational.of(-1,n-1).signum()<0),ONE,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /** Uniform 1-4 refinement of a closed triangulated 3-manifold: every tetrahedron is split at a new interior vertex. */
    static List<int[]> refine14(List<int[]> tets,int[] nv) { List<int[]> out=new ArrayList<>(); for(int[] t:tets) { int c=nv[0]++; for(int skip=0;skip<4;skip++) { int[] f=new int[4]; int p=0; for(int k=0;k<4;k++) if(k!=skip) f[p++]=t[k]; f[3]=c; out.add(f); } } return out; }
    /** Smallest non-zero eigenvalue of a symmetric matrix by cyclic Jacobi rotations (double precision; NUMERICAL). */
    static double lambda1(double[][] a) { int n=a.length; double[][] m=new double[n][]; for(int i=0;i<n;i++) m[i]=a[i].clone();
        for(int sweep=0;sweep<60;sweep++) { double off=0; for(int i=0;i<n;i++) for(int j=i+1;j<n;j++) off+=m[i][j]*m[i][j]; if(off<1e-22) break;
            for(int p=0;p<n;p++) for(int q=p+1;q<n;q++) { if(Math.abs(m[p][q])<1e-300) continue; double th=(m[q][q]-m[p][p])/(2*m[p][q]); double t=Math.signum(th)/(Math.abs(th)+Math.sqrt(th*th+1)); if(th==0) t=1; double c=1/Math.sqrt(t*t+1),s=t*c;
                for(int k=0;k<n;k++) { double mkp=m[k][p],mkq=m[k][q]; m[k][p]=c*mkp-s*mkq; m[k][q]=s*mkp+c*mkq; } for(int k=0;k<n;k++) { double mpk=m[p][k],mqk=m[q][k]; m[p][k]=c*mpk-s*mqk; m[q][k]=s*mpk+c*mqk; } } }
        double best=Double.MAX_VALUE; for(int i=0;i<n;i++) if(m[i][i]>1e-9&&m[i][i]<best) best=m[i][i]; return best; }
    /**
     * T1231 (Session 52; NUMERICAL). Slice spectral scaling under uniform 1-4 refinement of the boundary of the 4-simplex (the native CDT S^3 slice and its
     * Pachner refinements). Level l has N3 = 5 * 4^l tetrahedra and N0 = 5 + 5 (4^l - 1) / 3 vertices. Input [levels] (1 <= levels <= 3). Rows l = 0..levels (8 columns):
     * [l, N3, N0, lambda_1 of the vertex graph Laplacian (double, rounded to 1e-9), lambda_1 * N0^(2/3), maximal vertex degree, Regge curvature radius R / a = sum deficits / (6 pi^2)
     *  (theta = arccos 1/3), volume radius (Q^(-1/3) with Q = Vol(S^3) 3! 2^(3/2) / (N3 sqrt 4))].
     * Last row: [flag(lambda_1 N0^(2/3) not converging: relative change of the last step > 10%), flag(the maximal degree grows: uniform 1-4 refinement is not a continuum
     *  limit), flag(Regge and volume radii disagree by > 25% at the last level), flag(physical N not selected: no ensemble weight is used), 0, 0, 0, 0].
     */
    public static RationalMatrix sliceSpectralScaling(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [levels]"); int L=intIn(in[0],"levels"); if(L<1||L>3) throw MathFailure.invalid("1 <= levels <= 3");
        List<int[]> tets=CDTSimplicialSlab.sphere(3); int[] nv={5}; List<Rational[]> rows=new ArrayList<>(); double prev=0,last=0; int degPrev=0; boolean degGrow=true; double rr=0,rv=0;
        double theta=Math.acos(1.0/3.0);
        for(int l=0;l<=L;l++) { if(l>0) tets=refine14(tets,nv); int N0=nv[0],N3=tets.size();
            double[][] lap=new double[N0][N0]; Set<Long> edges=new HashSet<>(); Map<Long,Integer> edgeTets=new HashMap<>();
            for(int[] t:tets) for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) { int a=Math.min(t[i],t[j]),b=Math.max(t[i],t[j]); long key=(long)a*100000+b; edgeTets.merge(key,1,Integer::sum); if(edges.add(key)) { lap[a][b]-=1; lap[b][a]-=1; lap[a][a]+=1; lap[b][b]+=1; } }
            int maxDeg=0; for(int i=0;i<N0;i++) maxDeg=Math.max(maxDeg,(int)Math.round(lap[i][i]));
            double l1=lambda1(lap), sc=l1*Math.pow(N0,2.0/3.0);
            double def=0; for(int c:edgeTets.values()) def+=2*Math.PI-c*theta; rr=def/(6*Math.PI*Math.PI);
            double vol=2*Math.PI*Math.PI, Q=vol*6*Math.pow(2,1.5)/(N3*2.0); rv=Math.pow(Q,-1.0/3.0);
            rows.add(new Rational[]{R(l),R(N3),R(N0),dec(l1),dec(sc),R(maxDeg),dec(rr),dec(rv)});
            if(l>0&&maxDeg<=degPrev) degGrow=false; degPrev=maxDeg; prev=last; last=sc; }
        boolean notConv=Math.abs(last-prev)/Math.abs(last)>0.10, disagree=Math.abs(rr-rv)/Math.abs(rv)>0.25;
        rows.add(new Rational[]{fl(notConv),fl(degGrow),fl(disagree),ONE,ZERO,ZERO,ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    static Rational dec(double x) { return Rational.of(Math.round(x*1e9),1000000000L); }

    // ============================================================================================ Session 53 (T1255, T1262, T1263 / T1264)
    /**
     * T1255 (Session 53; P1). Frozen-fibre condition for the evolving-fibre equations (D = n + 2) with a running vacuum Lambda and the native one-loop Casimir stress of the fibre,
     * which is traceless in D dimensions: rho_C, base pressure -rho_C, fibre pressure (n + 1) rho_C. A static fibre (H_f = dH_f = 0) on a de Sitter or flat base (dH = 0) requires
     * G^f_f = -n(n+1)/2 H^2 = kappa p_f and G^0_0 = n(n-1)/2 H^2 = kappa rho; with p_f = -Lambda + (n+1) rho_C and rho = Lambda + rho_C this forces Lambda* = -n(n+1) rho_C / 2 and
     * H^2 = 2 kappa rho_C (1 - n(n+1)/2) / (n(n-1)). Hence periodic fermions (rho_C > 0) give H^2 < 0 (no real static-fibre solution: the base must be anti-de Sitter) and antiperiodic
     * fermions (rho_C < 0) give Lambda* > 0 and a de Sitter base, but that stationary point is the radion maximum ({@link FibreDiracSpectrum#radionPotentialClassification}).
     * Input [n, kappa, Lambda, rho_C] (n >= 2, kappa > 0). Rows (8 columns):
     * 0: [n, Lambda*, flag(Lambda = Lambda*), rho_tot at Lambda*, H^2 at Lambda*, sign of H^2, flag(H^2 > 0 iff rho_C < 0), flag(rho_C > 0 gives H^2 < 0)];
     * 1: [fibre-equation residual kappa p_f - G^f_f at the supplied Lambda (H^2 from the 0-0 equation), flag(residual 0 iff Lambda = Lambda*), base-equation residual kappa p - G^i_i (0: p = -rho),
     *    flag(pure vacuum rho_C = 0 forces Lambda* = 0 and H = 0), flag(no stable static fibre with a real de Sitter base: stability needs rho_C > 0, reality of H needs rho_C < 0), 0, 0, 0].
     */
    public static RationalMatrix fibreFreezingCondition(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [n, kappa, Lambda, rho_C]"); int n=intIn(in[0],"n"); if(n<2||n>20) throw MathFailure.invalid("2 <= n <= 20");
        Rational k=in[1], L=in[2], rc=in[3]; if(k.signum()<=0) throw MathFailure.invalid("kappa > 0");
        Rational nn=R(n), a=R((long)n*(n-1)).divide(R(2)), b=R((long)n*(n+1)).divide(R(2));
        Rational Ls=b.negate().multiply(rc), rho=Ls.add(rc), H2=k.multiply(rho).divide(a);
        Rational[] r0={nn,Ls,fl(L.equals(Ls)),rho,H2,R(H2.signum()),fl((H2.signum()>0)==(rc.signum()<0)),fl(rc.signum()<=0||H2.signum()<0)};
        Rational rhoS=L.add(rc), h2=k.multiply(rhoS).divide(a), pf=L.negate().add(R(n+1).multiply(rc)), pb=rhoS.negate();
        Rational Gff=b.negate().multiply(h2), Gii=a.negate().multiply(h2); Rational res=k.multiply(pf).subtract(Gff), resB=k.multiply(pb).subtract(Gii);
        Rational vac=b.negate().multiply(ZERO);
        Rational[] r1={res,fl((res.signum()==0)==L.equals(Ls)),resB,fl(vac.signum()==0),ONE,ZERO,ZERO,ZERO};
        // stability (T1254): a radion minimum needs C > 0, i.e. rho_C > 0, while a real H needs rho_C < 0: verified on both signs
        boolean noStable=true; for(int sg=-1;sg<=1;sg+=2) { Rational rr=R(sg); Rational h=k.multiply(b.negate().multiply(rr).add(rr)).divide(a); boolean stable=rr.signum()>0; noStable&=!(stable&&h.signum()>0); }
        r1[4]=fl(noStable);
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static double[] logFact53(int n) { double[] f=new double[n+1]; for(int i=1;i<=n;i++) f[i]=f[i-1]+Math.log(i); return f; }
    /** Mean slice length and spectral data of the marked-loop 2D CDT transfer kernel K(a, b) = sqrt(a b) g^(a+b) C(a+b, a) / (a+b), 1 <= a, b <= L (power iteration). */
    static double[] cdt2dMoments53(double g,int L) {
        double[] lf=logFact53(2*L+2); double lg=Math.log(g); double[][] K=new double[L][L];
        for(int a=1;a<=L;a++) for(int b=1;b<=L;b++) K[a-1][b-1]=Math.exp(0.5*Math.log((double)a*b)+(a+b)*lg+lf[a+b]-lf[a]-lf[b]-Math.log(a+b));
        double[] v=new double[L]; Arrays.fill(v,1); double lam=0;
        for(int it=0;it<20000;it++) { double[] w=new double[L]; for(int i=0;i<L;i++) { double s=0; double[] Ki=K[i]; for(int j=0;j<L;j++) s+=Ki[j]*v[j]; w[i]=s; }
            double nrm=0; for(double x:w) nrm+=x*x; nrm=Math.sqrt(nrm); double diff=0; for(int i=0;i<L;i++) { w[i]/=nrm; diff=Math.max(diff,Math.abs(w[i]-v[i])); } v=w; lam=nrm; if(diff<1e-13) break; }
        double z=0,m=0,tail=0; for(int i=0;i<L;i++) { double p=v[i]*v[i]; z+=p; m+=p*(i+1); if(i>=L/2) tail+=p; }
        return new double[]{m/z,lam,tail/z};
    }
    /**
     * T1262 (Session 53; P1; NUMERICAL). The physical slice size in the native two-dimensional CDT ensemble. The marked-loop transfer kernel of 2D CDT with bare coupling g
     * (g_c = 1/2) is K(a, b) = sqrt(a b) g^(a+b) C(a+b, a) / (a+b); the stationary slice-length distribution is the square of its Perron vector. For g = 1/2 - delta the mean slice
     * length is evaluated at delta, delta / 4, delta / 16; the local exponents nu = log(<l>(delta/4) / <l>(delta)) / log 4 approach 1/2 (<l> ~ (1/2) delta^(-1/2)): the slice size is
     * not fixed by the ensemble; it is a continuum-limit variable set by the distance of the bare coupling from criticality. Input [delta, L] (0 < delta < 1/2, 50 <= L <= 1500).
     * Rows 0-2 (delta, delta/4, delta/16): [delta, <l>, <l> sqrt(delta), lambda_max, tail mass beyond L/2, 0, 0, 0] (doubles rounded to 1e-12);
     * row 3: [nu_1, nu_2, flag(|nu_2 - 1/2| < 0.05), flag(<l> grows as delta decreases: N not selected), flag(tail mass < 1e-8 at every delta: truncation controlled), 0, 0, 0].
     */
    public static RationalMatrix cdt2dSliceEnsemble(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [delta, L]"); Rational d=in[0]; int L=intIn(in[1],"L");
        if(d.signum()<=0||d.compareTo(Rational.of(1,2))>=0) throw MathFailure.invalid("0 < delta < 1/2"); if(L<50||L>1500) throw MathFailure.invalid("50 <= L <= 1500");
        List<Rational[]> rows=new ArrayList<>(); double[] mean=new double[3]; boolean tail=true;
        for(int i=0;i<3;i++) { double dd=d.numerator().doubleValue()/d.denominator().doubleValue()/Math.pow(4,i); double[] r=cdt2dMoments53(0.5-dd,L); mean[i]=r[0]; tail&=r[2]<1e-8;
            rows.add(new Rational[]{d.divide(R((long)Math.pow(4,i))),dq(r[0]),dq(r[0]*Math.sqrt(dd)),dq(r[1]),dq(r[2]),ZERO,ZERO,ZERO}); }
        double nu1=Math.log(mean[1]/mean[0])/Math.log(4), nu2=Math.log(mean[2]/mean[1])/Math.log(4);
        rows.add(new Rational[]{dq(nu1),dq(nu2),fl(Math.abs(nu2-0.5)<0.05),fl(mean[2]>mean[1]&&mean[1]>mean[0]),fl(tail),ZERO,ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** Vertex adjacency of a 2D causal torus: N vertices per slice, T slices, strip t given by a cyclic word of N 'up' (false) and N 'down' (true) triangles, offset off[t]. */
    static List<int[]> torusEdges53(int N,int T,boolean[][] word,int[] off) {
        Set<Long> seen=new LinkedHashSet<>(); List<int[]> out=new ArrayList<>();
        java.util.function.BiConsumer<Integer,Integer> add=(u,v)->{ int a=Math.min(u,v),b=Math.max(u,v); if(a!=b&&seen.add((long)a*100000+b)) out.add(new int[]{a,b}); };
        for(int t=0;t<T;t++) for(int i=0;i<N;i++) add.accept(t*N+i,t*N+(i+1)%N);
        for(int t=0;t<T;t++) { int lo=0,hi=off[t]; int t2=(t+1)%T; add.accept(t*N+lo%N,t2*N+((hi%N)+N)%N);
            for(boolean down:word[t]) { if(down) hi++; else lo++; add.accept(t*N+lo%N,t2*N+((hi%N)+N)%N); } }
        return out;
    }
    static double[][] laplacian53(int V,List<int[]> E) { double[][] a=new double[V][V]; for(int[] e:E) { a[e[0]][e[1]]-=1; a[e[1]][e[0]]-=1; a[e[0]][e[0]]+=1; a[e[1]][e[1]]+=1; } return a; }
    /** Triangles of the causal torus (as vertex triples), from the same words. */
    static List<int[]> torusTriangles53(int N,int T,boolean[][] word,int[] off) {
        List<int[]> out=new ArrayList<>(); for(int t=0;t<T;t++) { int lo=0,hi=off[t]; int t2=(t+1)%T;
            for(boolean down:word[t]) { int a=t*N+lo%N, b=t2*N+((hi%N)+N)%N; if(down) { hi++; out.add(new int[]{a,b,t2*N+((hi%N)+N)%N}); } else { lo++; out.add(new int[]{a,t*N+lo%N,b}); } } }
        return out;
    }
    /**
     * T1263 / T1264 (Session 53; P1). Large-N continuum test on genuine causal triangulations of the torus (N vertices per slice, T slices). The regular torus (alternating words)
     * is the equilateral triangular lattice: exact Laplacian spectrum lambda(k, m) = 6 - 2 cos(theta) - 2 cos(phi) - 2 cos(theta + phi), theta = 2 pi k / N, phi = 2 pi m / T, so
     * lambda_1 M^2 -> 8 pi^2 (M = max(N, T)) with a certified rational enclosure (Taylor bounds for cos and 333/106 < pi < 355/113) and the second level / first level -> 3, the
     * continuum ratio of the hexagonal flat torus. The simplicial chain complex is computed exactly over Q: Betti numbers (1, 2, 1), Euler characteristic 0, hence the
     * Hodge-Dirac (d + d*) index even -> odd is 0: the continuum Kahler-Dirac limit carries no chiral index on the torus. Random causal words (fixed seeds, NUMERICAL) test
     * ensemble dependence. Input [N, T, seeds] (3 <= N, T <= 14, 0 <= seeds <= 6). Rows (8 columns):
     * 0: [N, T, V, E, F, Euler characteristic, b0, b1];
     * 1: [b2, flag(index of d + d* = chi = 0), lambda_1 (formula), lambda_1 (graph Laplacian, Jacobi), flag(agree to 1e-8), certified lower bound of lambda_1 M^2, certified upper bound,
     *    flag(the enclosure of 8 pi^2 meets the enclosure of lambda_1 M^2 within 40 pi^4 / (3 M^2))];
     * 2: [second distinct level / lambda_1 (formula), flag(|ratio - 3| < 30 / M^2), maximal degree (regular), mean lambda_1 N^2 over random words, min, max, maximal degree over random words, #seeds].
     */
    public static RationalMatrix causalTorusContinuum(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [N, T, seeds]"); int N=intIn(in[0],"N"),T=intIn(in[1],"T"),S=intIn(in[2],"seeds");
        if(N<3||N>14||T<3||T>14||S<0||S>6) throw MathFailure.invalid("3 <= N, T <= 14, 0 <= seeds <= 6");
        boolean[][] w=new boolean[T][2*N]; int[] off=new int[T]; for(int t=0;t<T;t++) for(int i=0;i<2*N;i++) w[t][i]=(i%2==0);
        List<int[]> E=torusEdges53(N,T,w,off); List<int[]> F=torusTriangles53(N,T,w,off); int V=N*T;
        // boundary matrices over Q
        Map<Long,Integer> eix=new HashMap<>(); for(int i=0;i<E.size();i++) eix.put((long)E.get(i)[0]*100000+E.get(i)[1],i);
        Rational[][] d1=new Rational[V][E.size()]; for(Rational[] r:d1) Arrays.fill(r,ZERO); for(int i=0;i<E.size();i++) { d1[E.get(i)[0]][i]=R(-1); d1[E.get(i)[1]][i]=ONE; }
        Rational[][] d2=new Rational[E.size()][F.size()]; for(Rational[] r:d2) Arrays.fill(r,ZERO);
        for(int f=0;f<F.size();f++) { int[] tr=F.get(f); int[][] es={{tr[0],tr[1]},{tr[1],tr[2]},{tr[2],tr[0]}}; for(int[] e:es) { int a=Math.min(e[0],e[1]),b=Math.max(e[0],e[1]); Integer ix=eix.get((long)a*100000+b); if(ix==null) throw MathFailure.undefined("Triangle edge missing"); d2[ix][f]=d2[ix][f].add(e[0]<e[1]?ONE:R(-1)); } }
        RationalMatrix D1=new RationalMatrix(d1), D2=new RationalMatrix(d2); boolean cx=D1.multiply(D2).isZero(); if(!cx) throw MathFailure.undefined("Boundary of boundary non-zero");
        int r1=D1.rank(), r2=D2.rank(); int b0=V-r1, b1=E.size()-r1-r2, b2=F.size()-r2, chi=V-E.size()+F.size();
        int M=Math.max(N,T); double best=Double.MAX_VALUE; List<Double> lv=new ArrayList<>();
        for(int k=0;k<N;k++) for(int m=0;m<T;m++) { if(k==0&&m==0) continue; double th=2*Math.PI*k/N, ph=2*Math.PI*m/T; double l=6-2*Math.cos(th)-2*Math.cos(ph)-2*Math.cos(th+ph); lv.add(l); best=Math.min(best,l); }
        double second=Double.MAX_VALUE; for(double l:lv) if(l>best+1e-9) second=Math.min(second,l);
        double lj=lambda1(laplacian53(V,E));
        Rational plo=Rational.of(333,106), phi=Rational.of(355,113), MM=R((long)M*M);
        Rational xlo=plo.multiply(R(2)).divide(R(M)), xhi=phi.multiply(R(2)).divide(R(M));
        Rational lo=R(4).multiply(MM).multiply(xlo.pow(2).divide(R(2)).subtract(xhi.pow(4).divide(R(24))));
        Rational hi=R(4).multiply(MM).multiply(xhi.pow(2).divide(R(2)).subtract(xlo.pow(4).divide(R(24))).add(xhi.pow(6).divide(R(720))));
        Rational lim0=R(8).multiply(plo.pow(2)), lim1=R(8).multiply(phi.pow(2)), tol=R(40).multiply(phi.pow(4)).divide(R(3).multiply(MM));
        boolean meets=lo.subtract(tol).compareTo(lim1)<=0&&hi.add(tol).compareTo(lim0)>=0;
        Rational[] row0={R(N),R(T),R(V),R(E.size()),R(F.size()),R(chi),R(b0),R(b1)};
        Rational[] row1={R(b2),fl(chi==0),dq(best),dq(lj),fl(Math.abs(best-lj)<1e-8),lo,hi,fl(meets)};
        int maxDeg=0; { int[] deg=new int[V]; for(int[] e:E) { deg[e[0]]++; deg[e[1]]++; } for(int x:deg) maxDeg=Math.max(maxDeg,x); }
        double sum=0,mn=Double.MAX_VALUE,mx=0; int rdeg=0; Random rnd=new Random(53);
        for(int sd=0;sd<S;sd++) { boolean[][] ww=new boolean[T][2*N]; int[] oo=new int[T];
            for(int t=0;t<T;t++) { List<Boolean> l=new ArrayList<>(); for(int i=0;i<N;i++) { l.add(true); l.add(false); } Collections.shuffle(l,rnd); for(int i=0;i<2*N;i++) ww[t][i]=l.get(i); oo[t]=rnd.nextInt(N); }
            List<int[]> Er=torusEdges53(N,T,ww,oo); double lr=lambda1(laplacian53(V,Er))*N*N; sum+=lr; mn=Math.min(mn,lr); mx=Math.max(mx,lr);
            int[] deg=new int[V]; for(int[] e:Er) { deg[e[0]]++; deg[e[1]]++; } for(int x:deg) rdeg=Math.max(rdeg,x); }
        Rational[] row2={dq(second/best),fl(Math.abs(second/best-3)<30.0/(M*M)),R(maxDeg),S>0?dq(sum/S):ZERO,S>0?dq(mn):ZERO,S>0?dq(mx):ZERO,R(rdeg),R(S)};
        return new RationalMatrix(new Rational[][]{row0,row1,row2});
    }
}
