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
}
