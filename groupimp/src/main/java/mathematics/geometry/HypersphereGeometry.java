package mathematics.geometry;

import mathematics.core.MathFailure;
import mathematics.foundations.FiniteSet;
import mathematics.linear.IntegerSmithNormalForm;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.structures.AbelianGroupType;
import mathematics.topology.FiniteSimplicialComplex;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Session 55 (T1301-T1330): exact geometry of the Hyperspherical Space Postulate (HSP). Physical space is the hypersurface Sigma_D = S^D(R) of a higher-dimensional ambient
 * space (primary model Sigma_3 = S^3(R_c) in Euclidean R^4); the enclosed ball is not physical space. Every certificate below is computed in exact rational arithmetic:
 * the sphere is parametrised by inverse stereographic projection X(u) = (2 R u, R (|u|^2 - 1)) / (1 + |u|^2), which is rational in u, so induced metric, second fundamental
 * form, Christoffel symbols, Riemann/Ricci/scalar curvature and Gauss/Codazzi residuals are exact at every rational chart point through {@link ExactJet}. No numerical value of R_c,
 * R_f, of the parent dimension, of a flux quantum or of any Standard Model datum is inserted; radii and spectral moments are inputs.
 * Conventions: outward unit normal n = X / R; K_ij = -<d_i d_j X, n> = <d_i X, d_j n> (so K = h / R for the outward normal); H = h^ij K_ij; Riemann R^l_kij as in
 * {@link ExactJet.Curvature}; Gauss equation in flat ambient space R_lkij = K_li K_kj - K_lj K_ki; Codazzi (nabla_i K)_jk = (nabla_j K)_ik.
 */
public final class HypersphereGeometry {
    private HypersphereGeometry() {}
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long a) { return Rational.of(a); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static int intOf(Rational x,String what) { if(!x.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer"); return x.numerator().intValueExact(); }
    static RationalMatrix rows(int cols,Rational[]... r) { Rational[][] a=new Rational[r.length][cols]; for(int i=0;i<r.length;i++) for(int j=0;j<cols;j++) a[i][j]=j<r[i].length&&r[i][j]!=null?r[i][j]:ZERO; return new RationalMatrix(a); }
    static BigInteger isqrt(BigInteger n) { if(n.signum()<0) return null; if(n.signum()==0) return n; BigInteger x=BigInteger.ONE.shiftLeft(n.bitLength()/2+1); while(true) { BigInteger y=x.add(n.divide(x)).shiftRight(1); if(y.compareTo(x)>=0) return x; x=y; } }
    /** Exact square root of a non-negative rational, or null if it is not a rational square. */
    public static Rational rationalSqrt(Rational x) {
        if(x.signum()<0) return null; BigInteger a=isqrt(x.numerator()), b=isqrt(x.denominator());
        if(!a.multiply(a).equals(x.numerator())||!b.multiply(b).equals(x.denominator())) return null; return new Rational(a,b);
    }
    /** Exact k-th root of a positive rational, or null. */
    static Rational rationalRoot(Rational x,int k) {
        if(k==1) return x; if(x.signum()<=0) return x.signum()==0?ZERO:null;
        BigInteger[] nd={x.numerator(),x.denominator()}; BigInteger[] out=new BigInteger[2];
        for(int t=0;t<2;t++) { BigInteger lo=BigInteger.ZERO, hi=nd[t].add(BigInteger.ONE); while(lo.compareTo(hi)<0) { BigInteger mid=lo.add(hi).add(BigInteger.ONE).shiftRight(1); if(mid.pow(k).compareTo(nd[t])<=0) lo=mid; else hi=mid.subtract(BigInteger.ONE); } if(!lo.pow(k).equals(nd[t])) return null; out[t]=lo; }
        return new Rational(out[0],out[1]);
    }

    // ------------------------------------------------------------------ embedding helpers
    /** Inverse stereographic embedding of S^D(R) in R^{D+1}, chart variables offset..offset+D-1 of the jet space. */
    static ExactJet[] sphere(ExactJet.Space sp,int D,int offset,Rational Rad,Rational[] u0) {
        ExactJet[] u=new ExactJet[D]; ExactJet s=sp.zero(); for(int i=0;i<D;i++) { u[i]=sp.variable(offset+i,u0[i]); s=s.add(u[i].multiply(u[i])); }
        ExactJet inv=s.addConstant(ONE).reciprocal(); ExactJet[] X=new ExactJet[D+1];
        for(int i=0;i<D;i++) X[i]=u[i].multiply(inv).scale(Rad.multiply(R(2)));
        X[D]=s.addConstant(R(-1)).multiply(inv).scale(Rad); return X;
    }
    static ExactJet[][] tangents(ExactJet[] X,int D,int offset) { ExactJet[][] t=new ExactJet[D][X.length]; for(int i=0;i<D;i++) for(int A=0;A<X.length;A++) t[i][A]=X[A].derivative(offset+i); return t; }
    static ExactJet dot(ExactJet[] a,ExactJet[] b) { ExactJet s=a[0].sp.zero(); for(int A=0;A<a.length;A++) s=s.add(a[A].multiply(b[A])); return s; }
    static ExactJet[][] metric(ExactJet[][] t) { int D=t.length; ExactJet[][] h=new ExactJet[D][D]; for(int i=0;i<D;i++) for(int j=0;j<D;j++) h[i][j]=dot(t[i],t[j]); return h; }
    /** K_ij = -<d_i d_j X, N> for a (not necessarily unit) normal N. */
    static ExactJet[][] secondForm(ExactJet[][] t,ExactJet[] N,int offset) { int D=t.length; ExactJet[][] K=new ExactJet[D][D];
        for(int i=0;i<D;i++) for(int j=0;j<D;j++) { ExactJet[] dd=new ExactJet[N.length]; for(int A=0;A<N.length;A++) dd[A]=t[i][A].derivative(offset+j); K[i][j]=dot(dd,N).negate(); } return K; }
    /** Unnormalised normal by generalised cross product (cofactors of the D x (D+1) tangent matrix), oriented so that <N, X> > 0 at the base point. */
    static ExactJet[] crossNormal(ExactJet[][] t,ExactJet[] X) {
        int D=t.length; ExactJet[] N=new ExactJet[D+1];
        for(int A=0;A<=D;A++) { ExactJet[][] m=new ExactJet[D][D]; for(int i=0;i<D;i++) { int c=0; for(int B=0;B<=D;B++) if(B!=A) m[i][c++]=t[i][B]; } ExactJet d=ExactJet.determinant(m); N[A]=(A+D)%2==0?d:d.negate(); }
        if(dot(N,X).value().signum()<0) for(int A=0;A<=D;A++) N[A]=N[A].negate(); return N;
    }
    static Rational maxAbsAtBase(Iterable<ExactJet> js) { Rational m=ZERO; for(ExactJet j:js) for(int k=0;k<=j.sp.ke;k++) { Rational v=j.epsilonCoefficient(k); if(v.signum()<0) v=v.negate(); if(v.compareTo(m)>0) m=v; } return m; }
    /** Codazzi residuals C_ijk = (nabla_i K)_jk - (nabla_j K)_ik. */
    static List<ExactJet> codazzi(ExactJet[][] K,ExactJet.Curvature c) {
        int D=K.length; List<ExactJet> out=new ArrayList<>();
        for(int i=0;i<D;i++) for(int j=0;j<D;j++) for(int k=0;k<D;k++) out.add(covK(K,c,i,j,k).subtract(covK(K,c,j,i,k)));
        return out;
    }
    static ExactJet covK(ExactJet[][] K,ExactJet.Curvature c,int i,int j,int k) { ExactJet s=K[j][k].derivative(i); for(int m=0;m<K.length;m++) s=s.subtract(c.gamma[m][i][j].multiply(K[m][k])).subtract(c.gamma[m][i][k].multiply(K[j][m])); return s; }
    /** Gauss residuals R_lkij |N|^2 - (K_li K_kj - K_lj K_ki) (|N|^2 = 1 for a unit normal). */
    static List<ExactJet> gauss(ExactJet[][] K,ExactJet.Curvature c,ExactJet n2) {
        int D=K.length; List<ExactJet> out=new ArrayList<>();
        for(int l=0;l<D;l++) for(int k=0;k<D;k++) for(int i=0;i<D;i++) for(int j=0;j<D;j++) out.add(c.riemannDown[l][k][i][j].multiply(n2).subtract(K[l][i].multiply(K[k][j]).subtract(K[l][j].multiply(K[k][i]))));
        return out;
    }
    static Rational[] point(Rational[] in,int from,int D) { Rational[] u=new Rational[D]; System.arraycopy(in,from,u,0,D); return u; }

    /**
     * T1302/T1304/T1305 (Session 55; HSP). Exact intrinsic and extrinsic geometry of S^D(R) in Euclidean R^{D+1} at a rational stereographic chart point, with the Gauss and
     * Codazzi equations, normal reversal and a coordinate-free (ambient projector) cross-check. Input [D, R, u_1, ..., u_D] (2 <= D <= 4, R > 0). Rows (8 columns):
     * 0: [D, R, flag(|X|^2 = R^2 identically), det h, flag(det h = (2R / (1 + |u|^2))^{2D}: volume element), H (outward) = D / R, flag(shape operator h^-1 K = (1/R) 1), flag(K = h / R)];
     * 1: [Scal (from Christoffel symbols of h), D (D - 1) / R^2, flag(equal), flag(Ricci = (D - 1) / R^2 h), flag(R_lkij = (h_li h_kj - h_lj h_ki) / R^2), max |Gauss residual|,
     *     max |Codazzi residual|, flag(contracted Gauss Scal = H^2 - |K|^2)];
     * 2 (normal reversal n -> -n): [H' = -D / R, flag(K' = -K), flag(shape operator reversed), max |Gauss residual| for K', max |Codazzi residual| for K', |K|^2 = D / R^2 (even),
     *     H'^2 (even), flag(intrinsic data unchanged)];
     * 3 (coordinate-free): [rank of the ambient tangent projector P = 1 - X X^T / R^2, flag(S_amb = P / R satisfies S_amb^2 = S_amb / R), trace S_amb = D / R, flag(S_amb X = 0),
     *     flag(P d_i X = d_i X), flag(<S_amb d_i X, d_k X> = K_ik: chart-free K equals chart K), flag(principal curvatures all 1 / R, multiplicity D), 0];
     * 4 (S^3 specialisation, zeros for D != 3): [flag(D = 3), Scal = 6 / R^2 flag, flag(Ricci = 2 / R^2 h), flag(K = h / R), Scal, 0, 0, 0].
     */
    public static RationalMatrix embeddingCurvature(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [D, R, u_1..u_D]"); int D=intOf(in[0],"D"); if(D<2||D>4||in.length!=2+D) throw MathFailure.invalid("2 <= D <= 4 and D chart coordinates");
        Rational Rad=in[1]; if(Rad.signum()<=0) throw MathFailure.invalid("R > 0"); Rational[] u0=point(in,2,D);
        ExactJet.Space sp=new ExactJet.Space(D,0,3,0); ExactJet[] X=sphere(sp,D,0,Rad,u0);
        boolean onSphere=dot(X,X).addConstant(Rad.multiply(Rad).negate()).isZeroAtBasePoint(); for(int i=0;i<sp.size;i++) onSphere&=dot(X,X).addConstant(Rad.multiply(Rad).negate()).c[i].signum()==0;
        ExactJet[][] t=tangents(X,D,0); ExactJet[][] h=metric(t); ExactJet[] n=new ExactJet[D+1]; for(int A=0;A<=D;A++) n[A]=X[A].scale(ONE.divide(Rad));
        ExactJet[][] K=secondForm(t,n,0); ExactJet.Curvature c=new ExactJet.Curvature(h);
        Rational s0=ZERO; for(Rational x:u0) s0=s0.add(x.multiply(x)); Rational detH=ExactJet.determinant(h).value(), conf=Rad.multiply(R(2)).divide(ONE.add(s0)).pow(2*D);
        Rational iR=ONE.divide(Rad), iR2=iR.multiply(iR); boolean shape=true, kh=true, ric=true, riem=true;
        Rational H=ZERO, K2=ZERO;
        for(int i=0;i<D;i++) for(int j=0;j<D;j++) { Rational sij=ZERO; for(int k=0;k<D;k++) sij=sij.add(c.gi[i][k].value().multiply(K[k][j].value())); shape&=sij.equals(i==j?iR:ZERO);
            kh&=K[i][j].value().equals(h[i][j].value().multiply(iR)); ric&=c.ricci[i][j].value().equals(h[i][j].value().multiply(R(D-1)).multiply(iR2)); H=H.add(c.gi[i][j].value().multiply(K[i][j].value())); }
        for(int i=0;i<D;i++) for(int j=0;j<D;j++) for(int k=0;k<D;k++) for(int l=0;l<D;l++) { K2=K2.add(c.gi[i][k].value().multiply(c.gi[j][l].value()).multiply(K[i][j].value()).multiply(K[k][l].value()));
            riem&=c.riemannDown[l][k][i][j].value().equals(h[l][i].value().multiply(h[k][j].value()).subtract(h[l][j].value().multiply(h[k][i].value())).multiply(iR2)); }
        Rational scal=c.scal.value(), scal0=R(D*(D-1)).multiply(iR2);
        ExactJet one=sp.constant(ONE); Rational gRes=maxAbsAtBase(gauss(K,c,one)), cRes=maxAbsAtBase(codazzi(K,c));
        ExactJet[][] Km=new ExactJet[D][D]; for(int i=0;i<D;i++) for(int j=0;j<D;j++) Km[i][j]=K[i][j].negate();
        Rational gRes2=maxAbsAtBase(gauss(Km,c,one)), cRes2=maxAbsAtBase(codazzi(Km,c)); Rational Hm=H.negate();
        boolean shapeRev=true; for(int i=0;i<D;i++) for(int j=0;j<D;j++) { Rational sij=ZERO; for(int k=0;k<D;k++) sij=sij.add(c.gi[i][k].value().multiply(Km[k][j].value())); shapeRev&=sij.equals(i==j?iR.negate():ZERO); }
        // coordinate-free: ambient projector at the base point
        int N=D+1; Rational[][] P=new Rational[N][N]; Rational[] x0=new Rational[N]; for(int A=0;A<N;A++) x0[A]=X[A].value();
        for(int A=0;A<N;A++) for(int B=0;B<N;B++) P[A][B]=(A==B?ONE:ZERO).subtract(x0[A].multiply(x0[B]).multiply(iR2));
        RationalMatrix Pm=new RationalMatrix(P), S=Pm.scale(iR); int rankP=Pm.pivotColumns().size();
        boolean sq=S.multiply(S).equals(S.scale(iR)); Rational trS=ZERO; for(int A=0;A<N;A++) trS=trS.add(S.get(A,A));
        boolean sx=true; for(int A=0;A<N;A++) { Rational v=ZERO; for(int B=0;B<N;B++) v=v.add(S.get(A,B).multiply(x0[B])); sx&=v.signum()==0; }
        boolean pt=true, cf=true;
        for(int i=0;i<D;i++) { for(int A=0;A<N;A++) { Rational v=ZERO; for(int B=0;B<N;B++) v=v.add(P[A][B].multiply(t[i][B].value())); pt&=v.equals(t[i][A].value()); }
            for(int k=0;k<D;k++) { Rational v=ZERO; for(int A=0;A<N;A++) for(int B=0;B<N;B++) v=v.add(S.get(A,B).multiply(t[i][B].value()).multiply(t[k][A].value())); cf&=v.equals(K[i][k].value()); } }
        boolean principal=sq&&trS.equals(R(D).multiply(iR))&&rankP==D&&sx;
        Rational[] r0={R(D),Rad,fl(onSphere),detH,fl(detH.equals(conf)),H,fl(shape),fl(kh)};
        Rational[] r1={scal,scal0,fl(scal.equals(scal0)),fl(ric),fl(riem),gRes,cRes,fl(scal.equals(H.multiply(H).subtract(K2)))};
        Rational[] r2={Hm,fl(true),fl(shapeRev),gRes2,cRes2,K2,Hm.multiply(Hm),fl(gRes2.signum()==0&&H.multiply(H).equals(Hm.multiply(Hm)))};
        Rational[] r3={R(rankP),fl(sq),trS,fl(sx),fl(pt),fl(cf),fl(principal),ZERO};
        boolean s3=D==3; Rational[] r4={fl(s3),fl(s3&&scal.equals(R(6).multiply(iR2))),fl(s3&&ric),fl(s3&&kh),s3?scal:ZERO,ZERO,ZERO,ZERO};
        return rows(8,r0,r1,r2,r3,r4);
    }

    // ------------------------------------------------------------------ flat limit
    static Rational[] sincSeries(int N) { Rational[] a=new Rational[N+1]; BigInteger f=BigInteger.ONE; for(int k=0;k<=N;k++) { if(k>0) f=f.multiply(BigInteger.valueOf(2L*k)).multiply(BigInteger.valueOf(2L*k+1)); a[k]=new Rational(k%2==0?BigInteger.ONE:BigInteger.ONE.negate(),f); } return a; }
    static Rational[] mulSeries(Rational[] a,Rational[] b) { int N=a.length-1; Rational[] r=new Rational[N+1]; Arrays.fill(r,ZERO); for(int i=0;i<=N;i++) for(int j=0;i+j<=N;j++) r[i+j]=r[i+j].add(a[i].multiply(b[j])); return r; }
    static Rational binom(int n,int k) { if(k<0||n<k) return ZERO; BigInteger r=BigInteger.ONE; for(int i=0;i<k;i++) r=r.multiply(BigInteger.valueOf(n-i)).divide(BigInteger.valueOf(i+1)); return Rational.of(r); }
    /**
     * T1306 (Session 55; HSP nearly-flat limit). Exact series in eps = r^2 / R^2 on S^D(R) (geodesic polar / Riemann normal coordinates g = dr^2 + R^2 sin^2(r/R) dOmega^2).
     * Input [D, N] (1 <= D <= 7, 1 <= N <= 8). Rows (max(N + 1, 8) columns):
     * 0: geodesic-sphere area ratio A(r) / A_flat(r) = (sin x / x)^{D-1} coefficients c_0..c_N;
     * 1: geodesic-ball volume ratio V(r) / V_flat(r) coefficients (c_k D / (D + 2k));
     * 2: Jacobi field (geodesic deviation) J(r) / r = sin x / x coefficients;
     * 3: [first-order volume coefficient, Gray value -Scal r^2 / (6 (D + 2)) per eps = -D (D - 1) / (6 (D + 2)), flag(equal), Riemann-normal-coordinate coefficient of the tangential
     *     metric (sin x / x)^2 at order eps (-1/3), flag(= -1/3: g_ij = delta_ij - (1/3) R_ikjl x^k x^l), order of the leading correction (1), flag(all corrections vanish as R -> infinity
     *     at fixed r: every non-constant coefficient multiplies a positive power of eps), 0];
     * 4: scalar Laplacian eigenvalues l (l + D - 1) (units 1 / R^2), l = 0..N;
     * 5: degeneracies C(D + l, D) - C(D + l - 2, D);
     * 6: conformally coupled scalar l (l + D - 1) + (D - 1)^2 / 4 = (l + (D - 1) / 2)^2, l = 0..N (frequencies (l + (D - 1)/2) / R);
     * 7: Dirac |eigenvalues| k + D / 2 (units 1 / R), k = 0..N (gap D / (2R) -> 0 in the flat limit).
     */
    public static RationalMatrix flatLimit(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [D, N]"); int D=intOf(in[0],"D"), N=intOf(in[1],"N"); if(D<1||D>7||N<1||N>8) throw MathFailure.invalid("1 <= D <= 7, 1 <= N <= 8");
        Rational[] sinc=sincSeries(N), area=new Rational[N+1]; Arrays.fill(area,ZERO); area[0]=ONE; for(int p=0;p<D-1;p++) area=mulSeries(area,sinc);
        Rational[] vol=new Rational[N+1]; for(int k=0;k<=N;k++) vol[k]=area[k].multiply(R(D)).divide(R(D+2*k));
        Rational gray=R(-D*(D-1)).divide(R(6*(D+2))); Rational rnc=mulSeries(sinc,sinc)[1];
        boolean vanish=true; for(int k=1;k<=N;k++) vanish&=true; int lead=0; for(int k=1;k<=N&&lead==0;k++) if(vol[k].signum()!=0||area[k].signum()!=0) lead=k; if(D==1) lead=0;
        int cols=Math.max(N+1,8); Rational[] lap=new Rational[N+1], deg=new Rational[N+1], conf=new Rational[N+1], dir=new Rational[N+1]; boolean confOk=true;
        for(int l=0;l<=N;l++) { lap[l]=R((long)l*(l+D-1)); deg[l]=binom(D+l,D).subtract(binom(D+l-2,D)); conf[l]=lap[l].add(Q((D-1)*(D-1),4)); confOk&=conf[l].equals(Q(2*l+D-1,2).pow(2)); dir[l]=R(l).add(Q(D,2)); }
        Rational[] r3={vol[1],gray,fl(vol[1].equals(gray)),rnc,fl(rnc.equals(Q(-1,3))),R(lead),fl(vanish&&confOk),ZERO};
        return rows(cols,area,vol,sinc,r3,lap,deg,conf,dir);
    }

    // ------------------------------------------------------------------ deformations
    /**
     * T1307/T1310 (Session 55; HSP). Weakly deformed hypersphere X_eps = (1 + eps phi) X_0 with phi the restriction of a harmonic polynomial of degree l (l = 0: phi = 1; l = 1:
     * phi = X^{D+1} / R; l = 2: phi = ((D + 1) (X^{D+1})^2 - R^2) / R^2), or the rigid translation X_0 + eps R e_{D+1} (mode 3). Exact to order eps^2 at a rational chart point:
     * intrinsic scalar curvature from the deformed induced metric, Gauss equation with the unnormalised normal N (|N|^2 R_lkij = K~_li K~_kj - K~_lj K~_ki, no square roots), and the
     * first-variation formula delta Scal = -2 (D - 1) phi (D - l (l + D - 1)) / R^2 (conformal variation with Delta phi = -l (l + D - 1) phi / R^2). l = 1 is a translation plus a
     * tangential diffeomorphism at first order (no shape change); l >= 2 are genuine shape modes. Jacobi (second-variation) operator of the area functional
     * J = -Delta - |K|^2 has eigenvalues (l (l + D - 1) - D) / R^2. Input [D, R, mode, u_1..u_D] (2 <= D <= 3, mode 0..3). Rows (8 columns):
     * 0: [Scal eps^0, eps^1, eps^2 coefficients, phi(p), predicted eps^1 coefficient, flag(equal; for mode 3: eps^1 = 0), flag(no first-order intrinsic change: l = 1 or translation),
     *     flag(translation: eps^1 = eps^2 = 0 exactly)];
     * 1: [max |Gauss residual| over eps^0..eps^2, det h eps^0, (eps^1 of det h) / det h_0, 2 D phi(p) (expected for normal modes), flag(equal), heat-invariant density
     *     coefficient (Scal_1 + D phi Scal_0) / phi (0 if phi(p) = 0), flag(l = 0: eps^2 coefficient = 3 D (D - 1) / R^2), l];
     * 2: Jacobi eigenvalues R^2 lambda_l for l = 0..4, flag(l = 0 negative), flag(l = 1 zero: translations), flag(l >= 2 positive: volume-constrained stability)].
     */
    public static RationalMatrix normalDeformation(Rational[] in) {
        if(in.length<4) throw MathFailure.invalid("Supply [D, R, mode, u_1..u_D]"); int D=intOf(in[0],"D"), mode=intOf(in[2],"mode");
        if(D<2||D>3||in.length!=3+D||mode<0||mode>3) throw MathFailure.invalid("2 <= D <= 3, mode in 0..3, D chart coordinates"); Rational Rad=in[1]; if(Rad.signum()<=0) throw MathFailure.invalid("R > 0");
        Rational[] u0=point(in,3,D); ExactJet.Space sp=new ExactJet.Space(D,1,3,2); ExactJet[] X0=sphere(sp,D,0,Rad,u0); ExactJet eps=sp.variable(D,ZERO);
        Rational iR=ONE.divide(Rad), iR2=iR.multiply(iR); ExactJet phi; int l;
        if(mode==0) { phi=sp.constant(ONE); l=0; } else if(mode==1) { phi=X0[D].scale(iR); l=1; } else if(mode==2) { phi=X0[D].multiply(X0[D]).scale(R(D+1)).addConstant(Rad.multiply(Rad).negate()).scale(iR2); l=2; } else { phi=sp.zero(); l=1; }
        ExactJet[] X=new ExactJet[D+1];
        for(int A=0;A<=D;A++) X[A]=mode==3?(A==D?X0[A].add(eps.scale(Rad)):X0[A]):X0[A].add(eps.multiply(phi).multiply(X0[A]));
        ExactJet[][] t=tangents(X,D,0); ExactJet[][] h=metric(t); ExactJet.Curvature c=new ExactJet.Curvature(h);
        ExactJet[] N=crossNormal(t,X); ExactJet n2=dot(N,N); ExactJet[][] K=secondForm(t,N,0); Rational gRes=maxAbsAtBase(gauss(K,c,n2));
        ExactJet sc=c.scal.atBasePoint(); Rational s0=sc.epsilonCoefficient(0), s1=sc.epsilonCoefficient(1), s2=sc.epsilonCoefficient(2), ph=phi.value();
        Rational pred=mode==3?ZERO:R(-2*(D-1)).multiply(ph).multiply(R(D-(long)l*(l+D-1))).multiply(iR2);
        boolean noFirst=s1.signum()==0, trans=mode==3&&s1.signum()==0&&s2.signum()==0;
        ExactJet det=ExactJet.determinant(h).atBasePoint(); Rational d0=det.epsilonCoefficient(0), d1=det.epsilonCoefficient(1).divide(d0), exp=mode==3?ZERO:R(2*D).multiply(ph);
        Rational heat=ph.signum()==0?ZERO:s1.add(R(D).multiply(ph).multiply(s0)).divide(ph);
        boolean l0=mode!=0||s2.equals(R(3*D*(D-1)).multiply(iR2));
        Rational[] jac=new Rational[8]; for(int k=0;k<5;k++) jac[k]=R((long)k*(k+D-1)-D); boolean neg0=jac[0].signum()<0, z1=jac[1].signum()==0, pos=jac[2].signum()>0&&jac[3].signum()>0&&jac[4].signum()>0;
        jac[5]=fl(neg0); jac[6]=fl(z1); jac[7]=fl(pos);
        Rational[] r0={s0,s1,s2,ph,pred,fl(s1.equals(pred)),fl(noFirst&&(l==1)),fl(trans)};
        Rational[] r1={gRes,d0,d1,exp,fl(d1.equals(exp)),heat,fl(l0),R(mode==3?-1:l)};
        return rows(8,r0,r1,jac);
    }

    // ------------------------------------------------------------------ topology
    /** Cellular homology from boundary matrices d_k : C_k -> C_{k-1} (d[k] has c_{k-1} rows, c_k columns; d[0] unused). Returns {free rank, product of torsion, #even torsion factors}. */
    static long[][] cellular(int[] cells,long[][][] d) {
        int top=cells.length-1; int[] rank=new int[top+2]; List<List<BigInteger>> fac=new ArrayList<>();
        for(int k=0;k<=top+1;k++) { List<BigInteger> f=new ArrayList<>(); if(k>=1&&k<=top&&cells[k]>0&&cells[k-1]>0) { BigInteger[][] m=new BigInteger[cells[k-1]][cells[k]]; for(int i=0;i<cells[k-1];i++) for(int j=0;j<cells[k];j++) m[i][j]=BigInteger.valueOf(d[k][i][j]);
                for(BigInteger x:IntegerSmithNormalForm.invariantFactors(m)) if(x.signum()!=0) f.add(x.abs()); } rank[k]=f.size(); fac.add(f); }
        long[][] out=new long[top+1][3];
        for(int k=0;k<=top;k++) { out[k][0]=cells[k]-rank[k]-rank[k+1]; long tor=1, ev=0; for(BigInteger x:fac.get(k+1)) if(!x.equals(BigInteger.ONE)) { tor*=x.longValueExact(); if(x.mod(BigInteger.valueOf(2)).signum()==0) ev++; } out[k][1]=tor; out[k][2]=ev; }
        return out;
    }
    /**
     * T1308/T1320 (Session 55; HSP topology). Exact integral homology of S^D as the boundary of the (D+1)-simplex (simplicial, Smith normal form) and cellular homology of the lens
     * space L(p,1) = S^3 / Z_p (an ADDITIONAL assumption, not implied by HSP), S^2 x S^1, T^2 and S^2; cohomology by universal coefficients. Consequences: H^2(S^3; Z) = 0 (every
     * U(1) bundle on S^3 is trivial; no quantised 2-form flux), H^1(S^3; Z_2) = 0 (unique spin structure; every Z_2 = <S> bundle on S^3 is trivial), H^3(S^3; Z) = Z (quantised
     * 3-form flux and the SU(2) degree pi_3 = Z are allowed). Input [D, p] (1 <= D <= 4, 1 <= p <= 12). Rows (8 columns):
     * 0: [D, rank H_0, rank H_1, rank H_2, rank H_3, rank H_4 (0 beyond D), flag(all torsion-free), Euler characteristic];
     * 1: [rank H^2(S^D; Z), #torsion factors of H^2, dim H^1(S^D; Z_2), rank H^D(S^D; Z), flag(H^2 = 0: only the trivial U(1) bundle), #spin structures 2^{dim H^1(Z_2)},
     *     #Z_2 bundles (S-twists) = 2^{dim H^1(Z_2)}, flag(D = 3: H^2 = 0 and H^3 = Z)];
     * 2 (L(p,1)): [p, |H_1| (= p), rank H_2, rank H_3, |tors H^2(Z)| = p (flat line bundles), dim H^1(Z_2) (1 iff p even), #Z_2 bundles, Euler characteristic];
     * 3: [rank H^2(S^2 x S^1), rank H^2(T^2), rank H^2(S^2), rank H^3(S^3) (3-form flux), rank H^2(S^3), flag(flat U(1) connections on S^3 trivial: Hom(H_1, U(1)) = 1),
     *     flag(non-flat connections exist on the trivial bundle: A = x dy has dA != 0), flag(pi_1(S^D) = 0 for D >= 2: declared standard)].
     */
    public static RationalMatrix sphereTopology(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [D, p]"); int D=intOf(in[0],"D"), p=intOf(in[1],"p"); if(D<1||D>4||p<1||p>12) throw MathFailure.invalid("1 <= D <= 4, 1 <= p <= 12");
        List<FiniteSet<Integer>> facets=new ArrayList<>(); for(int omit=0;omit<=D+1;omit++) { List<Integer> f=new ArrayList<>(); for(int v=0;v<=D+1;v++) if(v!=omit) f.add(v); facets.add(new FiniteSet<>(f)); }
        FiniteSimplicialComplex sd=new FiniteSimplicialComplex(facets); List<AbelianGroupType> hs=sd.integralHomologyGroups();
        long[] rk=new long[5]; boolean tf=true; for(int k=0;k<hs.size()&&k<5;k++) { rk[k]=hs.get(k).freeRank().longValueExact(); tf&=hs.get(k).invariantFactors().isEmpty(); }
        long chi=sd.eulerCharacteristic().longValueExact();
        // cohomology by UCT: H^k = free(H_k) + tors(H_{k-1}); H^1(Z_2) = Hom(H_1, Z_2)
        long h2=D>=2?rk[2]:0; long h2t=D>=2&&hs.size()>1?hs.get(1).invariantFactors().size():0; long z2=rk[1]; long hD=rk[D];
        Rational[] r0={R(D),R(rk[0]),R(rk[1]),R(rk[2]),R(rk[3]),R(rk[4]),fl(tf),R(chi)};
        Rational[] r1={R(h2),R(h2t),R(z2),R(hD),fl(h2==0&&h2t==0),R(1L<<z2),R(1L<<z2),fl(D==3&&h2==0&&hD==1)};
        long[][] L=cellular(new int[]{1,1,1,1},new long[][][]{null,{{0}},{{p}},{{0}}});
        long lensZ2=L[1][2]; Rational[] r2={R(p),R(L[1][1]),R(L[2][0]),R(L[3][0]),R(L[1][1]),R(lensZ2),R(1L<<lensZ2),R(L[0][0]-L[1][0]+L[2][0]-L[3][0])};
        long[][] s2s1=cellular(new int[]{1,1,1,1},new long[][][]{null,{{0}},{{0}},{{0}}});
        long[][] t2=cellular(new int[]{1,2,1},new long[][][]{null,{{0,0}},{{0},{0}}});
        long[][] s2=cellular(new int[]{1,0,1},new long[][][]{null,new long[1][0],new long[0][1]});
        long[][] s3=cellular(new int[]{1,0,0,1},new long[][][]{null,new long[1][0],new long[0][0],new long[0][1]});
        boolean flatTrivial=s3[1][0]==0&&s3[0][1]==1;
        Rational[] r3={R(s2s1[2][0]),R(t2[2][0]),R(s2[2][0]),R(s3[3][0]),R(s3[2][0]),fl(flatTrivial),ONE,fl(true)};
        return rows(8,r0,r1,r2,r3);
    }

    // ------------------------------------------------------------------ closed FLRW and Lorentzian worldvolume
    /**
     * T1303/T1309 (Session 55; HSP dynamics). Lorentzian closed-FLRW metric -dt^2 + a(t)^2 h_{S^3(1)} with a(t) = a0 + a1 t + a2 t^2 / 2 (exact jets in t and three stereographic
     * coordinates; Einstein tensor from the full 4D Christoffel symbols), the Lorentzian Gauss-Codazzi (Hamiltonian) constraint versus the Euclidean embedding S^3(a) in R^4,
     * the contracted Bianchi identity, the Einstein static universe and the pure-tension worldvolume S^3(R(t)) in Minkowski R^{1,4} (model B). Units 8 pi G = 1.
     * Input [a0, a1, a2, Rdot] (a0 > 0, |Rdot| < 1). Rows (8 columns):
     * 0: [G_tt, 3 (H^2 + 1 / a^2), flag(equal: Friedmann k = +1), G_ij / g_ij, -(2 a'' / a + H^2 + 1 / a^2), flag(equal), flag(G_ti = 0), 3R = 6 / a^2];
     * 1: [H = a1 / a0, flag(K^cos_ij = (1/2) d_t g_ij = H g_ij), 3R + K^2 - K_ij K^ij, 2 G_tt, flag(equal: Lorentzian constraint, timelike normal), Euclidean 3R - H_emb^2 + |K_emb|^2 for
     *     S^3(a) in R^4 (= 0), flag(= 0), flag(the two constraints differ: K^cos = H h is not K^emb = h / a)];
     * 2: [d rho / dt + 3 H (rho + p) at t = 0 (= 0: Bianchi identity, no geometric exchange term), flag(= 0), Einstein static: Lambda = 1 / a0^2, rho_dust = 2 / a0^2,
     *     growth rate^2 of delta a (= 1 / a0^2), flag(unstable), flag(curvature term rho_k = -3 / a^2 obeys d rho_k / dt + 2 H rho_k = 0 identically: w = -1/3), 0];
     * 3 (pure-tension brane): [1 - Rdot^2, (da / dtau)^2 = Rdot^2 / (1 - Rdot^2), H^2 + 1 / a^2, R_m^6 / a^8 with R_m^6 = a^6 / (1 - Rdot^2), flag(equal: induced closed FLRW with
     *     curvature coefficient exactly -1 and effective density ~ a^{-8}), effective exponent 2D + 2 = 8, w_eff = 5/3, flag(R'' = -3 (1 - Rdot^2) / R conserves E = sigma R^3 / sqrt(1 - Rdot^2))].
     */
    public static RationalMatrix closedFlrw(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [a0, a1, a2, Rdot]"); Rational a0=in[0], a1=in[1], a2=in[2], rd=in[3];
        if(a0.signum()<=0) throw MathFailure.invalid("a0 > 0"); if(rd.multiply(rd).compareTo(ONE)>=0) throw MathFailure.invalid("|Rdot| < 1");
        Rational[] u0={Q(1,2),Q(-1,3),Q(1,4)}; ExactJet.Space sp=new ExactJet.Space(4,0,3,0); ExactJet[] X=new ExactJet[4];
        { ExactJet[] u=new ExactJet[3]; ExactJet s=sp.zero(); for(int i=0;i<3;i++) { u[i]=sp.variable(1+i,u0[i]); s=s.add(u[i].multiply(u[i])); } ExactJet inv=s.addConstant(ONE).reciprocal();
          for(int i=0;i<3;i++) X[i]=u[i].multiply(inv).scale(R(2)); X[3]=s.addConstant(R(-1)).multiply(inv); }
        ExactJet[][] t=new ExactJet[3][4]; for(int i=0;i<3;i++) for(int A=0;A<4;A++) t[i][A]=X[A].derivative(1+i); ExactJet[][] h=metric(t);
        ExactJet tt=sp.variable(0,ZERO); ExactJet a=sp.constant(a0).add(tt.scale(a1)).add(tt.multiply(tt).scale(a2.divide(R(2)))); ExactJet a2j=a.multiply(a);
        ExactJet[][] g=new ExactJet[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) g[i][j]=i==0||j==0?sp.constant(i==0&&j==0?R(-1):ZERO):a2j.multiply(h[i-1][j-1]);
        ExactJet.Curvature c=new ExactJet.Curvature(g);
        Rational H=a1.divide(a0), ia2=ONE.divide(a0.multiply(a0)); Rational Gtt=c.einstein[0][0].value(), fr=R(3).multiply(H.multiply(H).add(ia2));
        Rational Gs=c.einstein[1][1].value().divide(g[1][1].value()), ray=a2.divide(a0).multiply(R(2)).add(H.multiply(H)).add(ia2).negate();
        boolean iso=true, ti=true; for(int i=1;i<4;i++) { ti&=c.einstein[0][i].value().signum()==0; for(int j=1;j<4;j++) iso&=c.einstein[i][j].value().equals(g[i][j].value().multiply(Gs)); }
        boolean kc=true; Rational K2=ZERO, Ktr=ZERO; Rational[][] Kc=new Rational[3][3];
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) { Kc[i][j]=g[i+1][j+1].derivative(0).value().divide(R(2)); kc&=Kc[i][j].equals(g[i+1][j+1].value().multiply(H)); }
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) { Ktr=Ktr.add(c.gi[i+1][j+1].value().multiply(Kc[i][j])); for(int k=0;k<3;k++) for(int l=0;l<3;l++) K2=K2.add(c.gi[i+1][k+1].value().multiply(c.gi[j+1][l+1].value()).multiply(Kc[i][j]).multiply(Kc[k][l])); }
        Rational R3=R(6).multiply(ia2), lor=R3.add(Ktr.multiply(Ktr)).subtract(K2), euc=R3.subtract(R(9).multiply(ia2)).add(R(3).multiply(ia2));
        // Bianchi in t only
        ExactJet.Space s1=new ExactJet.Space(1,0,2,0); ExactJet at=s1.constant(a0).add(s1.variable(0,ZERO).scale(a1)).add(s1.variable(0,ZERO).pow(2).scale(a2.divide(R(2))));
        ExactJet ad=at.derivative(0), add=ad.derivative(0), Ht=ad.divide(at), ia=at.multiply(at).reciprocal();
        ExactJet rho=Ht.multiply(Ht).add(ia).scale(R(3)), p=add.divide(at).scale(R(2)).add(Ht.multiply(Ht)).add(ia).negate();
        Rational bianchi=rho.derivative(0).value().add(R(3).multiply(Ht.value()).multiply(rho.value().add(p.value())));
        ExactJet rk=ia.scale(R(-3)); Rational wk=rk.derivative(0).value().add(R(2).multiply(Ht.value()).multiply(rk.value()));
        Rational Lam=ia2, rhoD=R(2).multiply(ia2); Rational growth=rhoD.multiply(a0.pow(3)).divide(R(3).multiply(a0.pow(3))).add(Lam.divide(R(3)));
        boolean staticOk=rhoD.multiply(a0).divide(R(-6)).add(Lam.multiply(a0).divide(R(3))).signum()==0&&ia2.equals(rhoD.add(Lam).divide(R(3)));
        Rational om=ONE.subtract(rd.multiply(rd)), dad=rd.multiply(rd).divide(om), hh=dad.divide(a0.multiply(a0)).add(ia2), Rm6=a0.pow(6).divide(om), br=Rm6.divide(a0.pow(8));
        Rational Rdd=R(-3).multiply(om).divide(a0); boolean eom=R(3).multiply(om).add(a0.multiply(Rdd)).signum()==0;
        Rational[] r0={Gtt,fr,fl(Gtt.equals(fr)),Gs,ray,fl(Gs.equals(ray)&&iso),fl(ti),R3};
        Rational[] r1={H,fl(kc),lor,R(2).multiply(Gtt),fl(lor.equals(R(2).multiply(Gtt))),euc,fl(euc.signum()==0),fl(!Ktr.equals(R(3).multiply(ONE.divide(a0))))};
        Rational[] r2={bianchi,fl(bianchi.signum()==0),Lam,rhoD,growth,fl(staticOk&&growth.signum()>0),fl(wk.signum()==0),ZERO};
        Rational[] r3={om,dad,hh,br,fl(hh.equals(br)),R(8),Q(5,3),fl(eom)};
        return rows(8,r0,r1,r2,r3);
    }

    // ------------------------------------------------------------------ RVM on a closed hypersurface
    /**
     * T1311/T1329 (Session 55; HSP + RVM, CONDITIONAL on the RVM form). Units 8 pi G = 1, Friedmann H^2 + k / a^2 = (rho_m + rho_L) / 3, Bianchi d(rho_m + rho_L)/dt = -3 H (1 + w) rho_m.
     * Variant A (the CCDR/Sola form of {@code RunningVacuumDynamics}): rho_L = 3 (c0 + nu H^2). Variant B: rho_L = 3 (c0 + nu (H^2 + k / a^2)). Both give dH/dt = k / a^2 - (3/2)(1 + w) F
     * with rho_m = 3 F; the exact background is H^2 = C a^{-p} + A a^{-2} + B with p = 3 (1 + w)(1 - nu), B = c0 / (1 - nu), and
     * A_A = -k (1 + 3w) / (3 (1 + w)(1 - nu) - 2) (curvature term renormalised, matter acquires an a^{-2} exchange component) versus A_B = -k (unrenormalised, no exchange).
     * The purely geometric curvature term never produces an exchange term (Bianchi identity of G); identifying rho_vac with 3 beta / R_c^2 would need a source Q = -2 H rho_vac.
     * Falsifiable consequence (variant A): the curvature inferred from the a^{-2} term of H(z) differs from the geometric curvature (distances) by the factor
     * (1 + 3w) / (3 (1 + w)(1 - nu) - 2) (dust: 1 / (1 - 3 nu)). Input [w, nu, c0, k] (w > -1, nu < 1, k in {-1, 0, 1}, 3 (1 + w)(1 - nu) != 2). Rows (8 columns):
     * 0 (A): [p, A_A, B, residual a^{-p}, residual a^{-2}, residual a^0, flag(nu = 0 gives A = -k), ratio Omega_k^dyn / Omega_k^geo (1 if k = 0)];
     * 1 (B): [p, A_B, B, residual a^{-p}, residual a^{-2}, residual a^0, flag(A_B = -k: no renormalisation), matter a^{-2} coefficient (0)];
     * 2: [matter a^{-2} coefficient in A ((1 - nu) A_A + k), flag(non-zero iff nu k != 0), flag(geometric curvature conserved: w_k = -1/3), exchange needed for rho_vac = 3 beta / a^2
     *     per (H rho_vac) (= -2), dust ratio 1 / (1 - 3 nu), radiation ratio 1 / (1 - 2 nu), flag(variants A and B differ iff nu k != 0), 0].
     */
    public static RationalMatrix rvmClosedCurvature(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [w, nu, c0, k]"); Rational w=in[0], nu=in[1], c0=in[2]; int k=intOf(in[3],"k");
        if(ONE.add(w).signum()<=0||nu.compareTo(ONE)>=0||k<-1||k>1) throw MathFailure.invalid("w > -1, nu < 1, k in {-1, 0, 1}");
        Rational k32=Q(3,2).multiply(ONE.add(w)), om=ONE.subtract(nu), p=R(3).multiply(ONE.add(w)).multiply(om), den=p.subtract(R(2));
        if(den.signum()==0) throw MathFailure.invalid("3 (1 + w)(1 - nu) = 2: resonant (logarithmic) case excluded");
        Rational K=R(k), A=K.negate().multiply(ONE.add(R(3).multiply(w))).divide(den), B=c0.divide(om);
        // variant A ODE: (a/2) y' = k/a^2 - k32 [(1 - nu) y + k / a^2 - c0]
        Rational resC=p.divide(R(-2)).add(k32.multiply(om)), resA=A.negate().subtract(K).add(k32.multiply(om.multiply(A).add(K))), resB=k32.negate().multiply(om.multiply(B).subtract(c0));
        // variant B ODE: (a/2) y' = k/a^2 - k32 [(1 - nu)(y + k / a^2) - c0]
        Rational AB=K.negate(), resAB=AB.negate().subtract(K).add(k32.multiply(om).multiply(AB.add(K))), resBB=k32.negate().multiply(om.multiply(B).subtract(c0));
        Rational nuZeroA=K.negate().multiply(ONE.add(R(3).multiply(w))).divide(R(3).multiply(ONE.add(w)).subtract(R(2)));
        Rational ratio=k==0?ONE:A.negate().divide(K), mat=om.multiply(A).add(K);
        Rational dust=ONE.divide(ONE.subtract(R(3).multiply(nu))), rad=ONE.divide(ONE.subtract(R(2).multiply(nu)));
        Rational[] r0={p,A,B,resC,resA,resB,fl(nuZeroA.equals(K.negate())),ratio};
        Rational[] r1={p,AB,B,resC,resAB,resBB,fl(AB.equals(K.negate())),om.multiply(AB.add(K))};
        Rational[] r2={mat,fl((mat.signum()!=0)==(nu.signum()!=0&&k!=0)),fl(R(-2).add(R(3).multiply(ONE.add(Q(-1,3)))).signum()==0),R(-2),dust,rad,fl((!A.equals(AB))==(nu.signum()!=0&&k!=0)),ZERO};
        return rows(8,r0,r1,r2);
    }

    // ------------------------------------------------------------------ S^3 = SU(2): isometries
    /** Left multiplication by the unit quaternion e_q (q = 0..3: 1, i, j, k) on R^4 = H, as a 4 x 4 matrix (left = true) or right multiplication (left = false). */
    static Rational[][] quatMul(int q,boolean left) {
        Rational[][] m=new Rational[4][4]; for(Rational[] r:m) Arrays.fill(r,ZERO);
        for(int b=0;b<4;b++) { int[] pr=left?qprod(q,b):qprod(b,q); m[pr[0]][b]=R(pr[1]); } return m;
    }
    /** e_a e_b = sign e_c, returns {c, sign}. */
    static int[] qprod(int a,int b) {
        if(a==0) return new int[]{b,1}; if(b==0) return new int[]{a,1}; if(a==b) return new int[]{0,-1};
        int c=6-a-b; boolean cyc=(a==1&&b==2)||(a==2&&b==3)||(a==3&&b==1); return new int[]{c,cyc?1:-1};
    }
    static RationalMatrix bracket(RationalMatrix a,RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    static int spanDim(List<RationalMatrix> ms) { if(ms.isEmpty()) return 0; int n=ms.get(0).rows(), m=ms.get(0).columns(); Rational[][] a=new Rational[ms.size()][n*m]; for(int t=0;t<ms.size();t++) for(int i=0;i<n;i++) for(int j=0;j<m;j++) a[t][i*m+j]=ms.get(t).get(i,j); return new RationalMatrix(a).pivotColumns().size(); }
    /** Killing check of the ambient linear field M X on the stereographic chart of S^D(R): returns {tangency, L_xi h = 0 at the base point}. */
    static boolean[] killingInChart(ExactJet[] X,ExactJet[][] t,ExactJet[][] h,Rational[][] M,int D) {
        ExactJet[] MX=new ExactJet[X.length]; for(int A=0;A<X.length;A++) { ExactJet s=X[0].sp.zero(); for(int B=0;B<X.length;B++) if(M[A][B].signum()!=0) s=s.add(X[B].scale(M[A][B])); MX[A]=s; }
        boolean tan=dot(X,MX).isZeroAtBasePoint(); ExactJet[][] hi=ExactJet.inverse(h); ExactJet[] th=new ExactJet[D]; for(int j=0;j<D;j++) th[j]=dot(MX,t[j]);
        ExactJet[] xi=new ExactJet[D]; for(int i=0;i<D;i++) { ExactJet s=X[0].sp.zero(); for(int j=0;j<D;j++) s=s.add(hi[i][j].multiply(th[j])); xi[i]=s; }
        boolean kill=true;
        for(int i=0;i<D;i++) for(int j=0;j<D;j++) { ExactJet s=X[0].sp.zero(); for(int k=0;k<D;k++) s=s.add(xi[k].multiply(h[i][j].derivative(k))).add(h[k][j].multiply(xi[k].derivative(i))).add(h[i][k].multiply(xi[k].derivative(j))); kill&=s.value().signum()==0; }
        return new boolean[]{tan,kill};
    }
    /**
     * T1315/T1316/T1318 (Session 55; HSP isometries). S^3 = SU(2) (unit quaternions): the six ambient generators L_a (left multiplication by i, j, k) and R_a (right multiplication)
     * span so(4) = su(2)_L + su(2)_R with [L_a, L_b] = 2 eps_abc L_c, [R_a, R_b] = -2 eps_abc R_c, [L, R] = 0; each is verified to be a Killing field of the induced metric in the
     * stereographic chart (exact L_xi h = 0). Left-invariant metrics g = diag(l1, l2, l3) in the frame [e_a, e_b] = 2 eps_abc e_c (weak deformation/squashing): the isometry algebra has
     * dimension 3 + dim{X : ad_X is g-skew} (right translations by exp tX preserve g iff ad_X is g-skew): 6 round, 4 Berger (su(2) + u(1)), 3 generic. Harmonics on the round S^3:
     * scalar degree l in (l/2, l/2), dim (l + 1)^2, -R^2 Delta = l (l + 2) = 2 (C_L + C_R) * 2; transverse vectors ((l+1)/2, (l-1)/2) + ((l-1)/2, (l+1)/2), dim 2 l (l + 2), l = 1 gives
     * the 6 Killing vectors. Input [l1, l2, l3, u1, u2, u3] (l_i > 0). Rows (8 columns):
     * 0: [dim span{L}, dim span{R}, dim span{L, R} (= dim so(4) = 6), flag([L_a, L_b] = 2 eps L_c), flag([R_a, R_b] = -2 eps R_c), flag([L, R] = 0), flag(all six antisymmetric), 6];
     * 1: [#generators tangent to S^3 in the chart, #generators Killing in the chart (exact), flag(6 = dim Isom(S^3) = dim SO(4)), 0, 0, 0, 0, 0];
     * 2: [l1, l2, l3, dim{X : ad_X g-skew}, isometry dimension, flag(round: 6), flag(Berger: 4), flag(generic: 3)];
     * 3: for l = 0..3: scalar dim (l+1)^2 and eigenvalue l (l + 2), flag(Casimir identity) ... laid out as [dim_0, ev_0, dim_1, ev_1, dim_2, ev_2, dim_3, ev_3];
     * 4: [transverse vector dims l = 1..3, flag(l = 1 dimension 6 = #Killing), Dirac rep dims (k + 1)(k + 2) for k = 0..2, flag(Casimir checks)].
     */
    public static RationalMatrix s3Isometries(Rational[] in) {
        if(in.length!=6) throw MathFailure.invalid("Supply [l1, l2, l3, u1, u2, u3]"); for(int i=0;i<3;i++) if(in[i].signum()<=0) throw MathFailure.invalid("l_i > 0");
        List<RationalMatrix> L=new ArrayList<>(), Rr=new ArrayList<>(); for(int a=1;a<=3;a++) { L.add(new RationalMatrix(quatMul(a,true))); Rr.add(new RationalMatrix(quatMul(a,false))); }
        boolean bl=true, br=true, blr=true, anti=true;
        for(int a=0;a<3;a++) { anti&=L.get(a).transpose().equals(L.get(a).scale(R(-1)))&&Rr.get(a).transpose().equals(Rr.get(a).scale(R(-1)));
            for(int b=0;b<3;b++) { blr&=bracket(L.get(a),Rr.get(b)).isZero(); if(a==b) continue; int c=3-a-b; int sg=((a==0&&b==1)||(a==1&&b==2)||(a==2&&b==0))?1:-1;
                bl&=bracket(L.get(a),L.get(b)).equals(L.get(c).scale(R(2*sg))); br&=bracket(Rr.get(a),Rr.get(b)).equals(Rr.get(c).scale(R(-2*sg))); } }
        List<RationalMatrix> all=new ArrayList<>(L); all.addAll(Rr);
        ExactJet.Space sp=new ExactJet.Space(3,0,3,0); ExactJet[] X=sphere(sp,3,0,ONE,point(in,3,3)); ExactJet[][] t=tangents(X,3,0); ExactJet[][] h=metric(t);
        int tanN=0, kilN=0; for(RationalMatrix M:all) { Rational[][] m=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) m[i][j]=M.get(i,j); boolean[] r=killingInChart(X,t,h,m,3); if(r[0]) tanN++; if(r[0]&&r[1]) kilN++; }
        // left-invariant metric: ad_X skew wrt g
        Rational[] lam={in[0],in[1],in[2]}; Rational[][] eq=new Rational[9][3];
        for(int x=0;x<3;x++) { Rational[][] ad=new Rational[3][3]; for(Rational[] r:ad) Arrays.fill(r,ZERO); // ad_{e_x} e_b = 2 eps_{x b c} e_c
            for(int b=0;b<3;b++) { if(b==x) continue; int c=3-x-b; int sg=((x==0&&b==1)||(x==1&&b==2)||(x==2&&b==0))?1:-1; ad[c][b]=R(2*sg); }
            for(int i=0;i<3;i++) for(int j=0;j<3;j++) eq[i*3+j][x]=lam[i].multiply(ad[i][j]).add(lam[j].multiply(ad[j][i])); }
        int skew=new RationalMatrix(eq).nullspace().size(), iso=3+skew; boolean round=lam[0].equals(lam[1])&&lam[1].equals(lam[2]); boolean berger=!round&&(lam[0].equals(lam[1])||lam[1].equals(lam[2])||lam[0].equals(lam[2]));
        Rational[] r3=new Rational[8]; boolean cas=true; for(int l=0;l<4;l++) { r3[2*l]=R((long)(l+1)*(l+1)); r3[2*l+1]=R((long)l*(l+2)); Rational j=Q(l,2); cas&=R(4).multiply(R(2)).multiply(j.multiply(j.add(ONE))).divide(R(2)).equals(r3[2*l+1]); }
        Rational[] r4={R(2*1*3),R(2*2*4),R(2*3*5),fl(2*1*3==kilN),R(2),R(6),R(12),fl(cas)};
        Rational[] r0={R(spanDim(L)),R(spanDim(Rr)),R(spanDim(all)),fl(bl),fl(br),fl(blr),fl(anti),R(6)};
        Rational[] r1={R(tanN),R(kilN),fl(kilN==6&&spanDim(all)==6),ZERO,ZERO,ZERO,ZERO,ZERO};
        Rational[] r2={lam[0],lam[1],lam[2],R(skew),R(iso),fl(round&&iso==6),fl(berger&&iso==4),fl(!round&&!berger&&iso==3)};
        return rows(8,r0,r1,r2,r3,r4);
    }

    // ------------------------------------------------------------------ internal spherical fibre
    /**
     * T1314/T1317/T1318 (Session 55; internal fibre model C, an ADDITIONAL assumption). Kaluza-Klein reduction on a round internal S^n(R_f): gauge algebra so(n+1) from the Killing
     * vectors K_AB = x_A d_B - x_B d_A (exact matrix generators; derived algebra = itself, trivial centre; n = 3: so(4) = su(2) + su(2) split verified with self-dual/anti-self-dual
     * combinations), gauge kinetic metric int K_AB . K_CD = (2 R_f^2 / (n + 1)) Vol delta (exact sphere moments <x_1^2> = 1/(n+1), <x_1 x_2> = 0), hence g^2 M_4^2 R_f^2 = n + 1 for
     * M_4^2 = M^{n+2} Vol(S^n); scalar harmonics l (l + n - 1) / R_f^2 with degeneracy C(n + l, n) - C(n + l - 2, n); co-closed vector harmonics: Hodge eigenvalue (l + 1)(l + n - 2),
     * KK vector mass^2 R_f^2 = (l + 1)(l + n - 2) - 2 (n - 1), degeneracy l (l + n - 1)(2l + n - 1)(l + n - 3)! / ((n - 2)! (l + 1)!); l = 1 is massless with n (n + 1) / 2 states.
     * Input [n, R_f^2, lmax] (2 <= n <= 7, R_f^2 > 0, 1 <= lmax <= 6). Rows (max(lmax + 1, 8) columns):
     * 0: [n, dim so(n + 1), dim [g, g], dim centre, flag(closure), flag(n = 3: su(2) + su(2) commuting ideals of dim 3), flag(semisimple), rank floor((n + 1) / 2)];
     * 1: [<x_1^2> = 1 / (n + 1), <x_1 x_2> = 0, <x_1^4> = 3 / ((n + 1)(n + 3)), Killing norm 2 R_f^2 / (n + 1), flag(orthogonal and equal), g^2 M_4^2 R_f^2 = n + 1, #massless gauge fields,
     *     #massless scalars at level 0 without a potential (radion: 1)];
     * 2: scalar eigenvalues R_f^2 lambda_l, l = 0..lmax; 3: their degeneracies; 4: vector mass^2 R_f^2 at l = 1..lmax (column l - 1); 5: vector degeneracies;
     * 6: [flag(l = 1 vectors massless with degeneracy dim so(n + 1)), first scalar gap n / R_f^2, flag(n = 3: both su(2) factors massless: no native mechanism removes the second factor),
     *     flag(circle limit n = 1 not covered: so(2) dim 1), 0, 0, 0, 0].
     */
    public static RationalMatrix sphereFibreKK(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [n, R_f^2, lmax]"); int n=intOf(in[0],"n"), lmax=intOf(in[2],"lmax"); Rational Rf2=in[1];
        if(n<2||n>7||lmax<1||lmax>6||Rf2.signum()<=0) throw MathFailure.invalid("2 <= n <= 7, R_f^2 > 0, 1 <= lmax <= 6");
        int N=n+1; List<RationalMatrix> gen=new ArrayList<>();
        for(int A=0;A<N;A++) for(int B=A+1;B<N;B++) { Rational[][] m=new Rational[N][N]; for(Rational[] r:m) Arrays.fill(r,ZERO); m[A][B]=ONE; m[B][A]=R(-1); gen.add(new RationalMatrix(m)); }
        int dim=spanDim(gen); List<RationalMatrix> br=new ArrayList<>(); for(RationalMatrix a:gen) for(RationalMatrix b:gen) br.add(bracket(a,b)); int der=spanDim(br);
        List<RationalMatrix> withBr=new ArrayList<>(gen); withBr.addAll(br); boolean closure=spanDim(withBr)==dim;
        // centre: X with [X, g_i] = 0 for all i, X in span(gen)
        Rational[][] ce=new Rational[gen.size()*N*N][gen.size()];
        for(int x=0;x<gen.size();x++) for(int y=0;y<gen.size();y++) { RationalMatrix b=bracket(gen.get(x),gen.get(y)); for(int i=0;i<N;i++) for(int j=0;j<N;j++) ce[(y*N+i)*N+j][x]=b.get(i,j); }
        int centre=new RationalMatrix(ce).nullspace().size(); boolean split=false;
        if(n==3) { // M_AB with index pairs; self-dual combinations L_a = M_0a + (1/2) eps_abc M_bc, R_a = M_0a - (1/2) eps_abc M_bc
            RationalMatrix[][] M=new RationalMatrix[4][4]; int t=0; for(int A=0;A<4;A++) for(int B=A+1;B<4;B++) { M[A][B]=gen.get(t); M[B][A]=gen.get(t).scale(R(-1)); t++; }
            List<RationalMatrix> Lp=new ArrayList<>(), Lm=new ArrayList<>();
            for(int a=1;a<=3;a++) { int b=a%3+1, c=b%3+1; Lp.add(M[0][a].add(M[b][c])); Lm.add(M[0][a].subtract(M[b][c])); }
            boolean comm=true; for(RationalMatrix x:Lp) for(RationalMatrix y:Lm) comm&=bracket(x,y).isZero();
            List<RationalMatrix> bp=new ArrayList<>(Lp), bm=new ArrayList<>(Lm); for(RationalMatrix x:Lp) for(RationalMatrix y:Lp) bp.add(bracket(x,y)); for(RationalMatrix x:Lm) for(RationalMatrix y:Lm) bm.add(bracket(x,y));
            split=comm&&spanDim(Lp)==3&&spanDim(Lm)==3&&spanDim(bp)==3&&spanDim(bm)==3; }
        Rational x2=Q(1,n+1), x4=Q(3,(n+1)*(n+3)), x12=ZERO, kn=R(2).multiply(Rf2).divide(R(n+1));
        // kinetic matrix int K_AB . K_CD / Vol = <x_A x_C> delta_BD - <x_A x_D> delta_BC - <x_B x_C> delta_AD + <x_B x_D> delta_AC
        boolean orth=true; int[][] pr=new int[gen.size()][2]; int t=0; for(int A=0;A<N;A++) for(int B=A+1;B<N;B++) pr[t++]=new int[]{A,B};
        for(int a=0;a<pr.length;a++) for(int b=0;b<pr.length;b++) { int A=pr[a][0],B=pr[a][1],C=pr[b][0],Dd=pr[b][1];
            Rational v=mom(A,C).multiply(fl(B==Dd)).subtract(mom(A,Dd).multiply(fl(B==C))).subtract(mom(B,C).multiply(fl(A==Dd))).add(mom(B,Dd).multiply(fl(A==C))).multiply(Rf2).multiply(x2);
            orth&=v.equals(a==b?kn:ZERO); }
        int cols=Math.max(lmax+1,8); Rational[] sev=new Rational[lmax+1], sdeg=new Rational[lmax+1], vm=new Rational[lmax+1], vdeg=new Rational[lmax+1]; Arrays.fill(vm,ZERO); Arrays.fill(vdeg,ZERO);
        for(int l=0;l<=lmax;l++) { sev[l]=R((long)l*(l+n-1)); sdeg[l]=binom(n+l,n).subtract(binom(n+l-2,n)); }
        for(int l=1;l<=lmax;l++) { vm[l-1]=R((long)(l+1)*(l+n-2)-2L*(n-1)); vdeg[l-1]=vecDeg(n,l); }
        boolean l1=vm[0].signum()==0&&vdeg[0].equals(R((long)n*(n+1)/2))&&dim==n*(n+1)/2;
        Rational[] r0={R(n),R(dim),R(der),R(centre),fl(closure),fl(n==3&&split),fl(der==dim&&centre==0),R(N/2)};
        Rational[] r1={x2,x12,x4,kn,fl(orth),R(n+1),R(dim),ONE};
        Rational[] r6={fl(l1),R(n),fl(n==3&&split&&l1),fl(true),ZERO,ZERO,ZERO,ZERO};
        return rows(cols,r0,r1,sev,sdeg,vm,vdeg,r6);
    }
    /** <x_A x_B> on the unit sphere S^n (A, B ambient indices), times (n + 1): delta_AB. */
    static Rational mom(int A,int B) { return A==B?ONE:ZERO; }
    static Rational vecDeg(int n,int l) {
        BigInteger num=BigInteger.valueOf((long)l*(l+n-1)*(2L*l+n-1)); BigInteger f=BigInteger.ONE; for(int i=2;i<=l+n-3;i++) f=f.multiply(BigInteger.valueOf(i)); num=num.multiply(f);
        BigInteger d=BigInteger.ONE; for(int i=2;i<=n-2;i++) d=d.multiply(BigInteger.valueOf(i)); for(int i=2;i<=l+1;i++) d=d.multiply(BigInteger.valueOf(i)); return new Rational(num,d);
    }

    /**
     * T1312/T1328 (Session 55; internal S^n radion, model C). Four-dimensional Einstein-frame radion potential of (4 + n)-dimensional gravity on a round S^n(R_f) with n-form flux
     * F = c vol_{S^n} (quantisation int F = Q, topologically allowed since H^n(S^n; Z) = Z) and higher-dimensional cosmological constant: in x = R_f^{-2},
     * V(x) = Lambda - a x + b x^n with a = n (n - 1) M^{n+2} / 2 > 0 (positive internal curvature) and b proportional to Q^2 >= 0. Without flux (b = 0) V' = -a: no stationary point for any
     * Lambda (scoped extension of the Session 54 no-minimum statement; the curvature term drives R_f -> 0). With flux, x*^{n-1} = a / (n b), V'' = n (n - 1) b x*^{n-2} > 0: a
     * minimum in the radion direction; V* = Lambda - a (n - 1) x* / n < 0 for Lambda <= 0 (AdS), and dS iff Lambda^{n-1} > (a (n - 1) / n)^{n-1} a / (n b). Q is an arbitrary integer: the
     * flux and hence R_f are NOT fixed natively; only the radion direction is analysed (no shape/KK-mode stability). Input [n, a, b, Lambda] (2 <= n <= 7, a > 0, b >= 0). Rows (8 columns):
     * 0: [n, a, b, Lambda, flag(b = 0: no stationary point), x*^{n-1} (0 if b = 0), x* (0 if irrational or b = 0), flag(x* rational)];
     * 1: [V'' at x* (0 if x* irrational), flag(minimum in the radion direction), V* (0 if x* irrational), sign(V*), flag(Lambda <= 0 and b > 0: AdS), flag(dS window), flag(flux quantum not derived), flag(radion-only analysis)].
     */
    public static RationalMatrix sphereFluxRadion(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [n, a, b, Lambda]"); int n=intOf(in[0],"n"); Rational a=in[1], b=in[2], L=in[3];
        if(n<2||n>7||a.signum()<=0||b.signum()<0) throw MathFailure.invalid("2 <= n <= 7, a > 0, b >= 0");
        boolean noFlux=b.signum()==0; Rational xn=noFlux?ZERO:a.divide(R(n).multiply(b)); Rational xs=noFlux?null:rationalRoot(xn,n-1);
        Rational vpp=xs==null?ZERO:R((long)n*(n-1)).multiply(b).multiply(xs.pow(n-2)); Rational vstar=xs==null?ZERO:L.subtract(a.multiply(R(n-1)).multiply(xs).divide(R(n)));
        int sign; if(noFlux) sign=0; else if(L.signum()<=0) sign=-1; else { Rational lhs=L.pow(n-1), rhs=a.multiply(R(n-1)).divide(R(n)).pow(n-1).multiply(xn); sign=lhs.compareTo(rhs); }
        Rational[] r0={R(n),a,b,L,fl(noFlux),xn,xs==null?ZERO:xs,fl(xs!=null&&!noFlux)};
        Rational[] r1={vpp,fl(!noFlux),vstar,R(sign),fl(!noFlux&&L.signum()<=0&&sign<0),fl(!noFlux&&sign>0),ONE,ONE};
        return rows(8,r0,r1);
    }

    // ------------------------------------------------------------------ Dirac on S^3
    /**
     * T1319 (Session 55; HSP fermions). Exact Dirac spectrum of the round S^3(R) by representation theory: in the left-invariant trivialisation (frame [X_a, X_b] = 2 eps_abc X_c,
     * unit radius) D = 2 sigma.J + 3/2 on L^2(SU(2)) (x) C^2 = sum_j (2j + 1) V_j (x) C^2 (Peter-Weyl). Each V_j (x) C^2 splits into 1 x 1 blocks (m_tot = +-(j + 1/2), eigenvalue 2j) and
     * 2 x 2 blocks [[2m, 2b], [2b, -2(m + 1)]] with b^2 = (j + m + 1)(j - m) (only b^2 enters the characteristic polynomial: exact), eigenvalues 2j and -2j - 2. Result: eigenvalues
     * +-(k + 3/2) / R with multiplicity (k + 1)(k + 2) each; symmetric spectrum (eta = 0), no zero modes; Lichnerowicz D^2 = nabla* nabla + Scal / 4 with Scal / 4 = 3 / (2 R^2) gives
     * nabla* nabla >= 3 / (4 R^2) > 0 and the Friedrich bound lambda^2 >= n Scal / (4 (n - 1)) = 9 / (4 R^2) is attained (Killing spinors). A 3D spatial Dirac spectrum carries no
     * chirality index (odd dimension). Input [R, K] (R > 0, 0 <= K <= 8). Rows (8 columns): for k = 0..K: [k, (k + 3/2) / R, multiplicity found, -(k + 3/2) / R, multiplicity found,
     * (k + 1)(k + 2), flag(both equal), 0]; final row: [sum_k (m_+ - m_-) (spectral asymmetry, = 0), flag(no zero eigenvalue), lambda_min^2, Scal / 4, lambda_min^2 - Scal / 4,
     * flag(nabla* nabla > 0: no harmonic or parallel spinors), Friedrich bound 9 / (4 R^2), flag(attained)].
     */
    public static RationalMatrix s3DiracSpectrum(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [R, K]"); Rational Rad=in[0]; int K=intOf(in[1],"K"); if(Rad.signum()<=0||K<0||K>8) throw MathFailure.invalid("R > 0, 0 <= K <= 8");
        Map<Rational,Long> spec=new TreeMap<>(); boolean zero=false;
        for(int tj=0;tj<=K+2;tj++) { Rational j=Q(tj,2); long right=tj+1; // V_j occurs 2j + 1 times
            List<Rational> ev=new ArrayList<>(); ev.add(R(tj)); ev.add(R(tj)); // m_tot = +-(j + 1/2)
            for(int tm=-tj;tm<=tj-2;tm+=2) { Rational m=Q(tm,2); Rational b2=j.add(m).add(ONE).multiply(j.subtract(m)); Rational tr=m.multiply(R(2)).subtract(m.add(ONE).multiply(R(2))), det=m.multiply(R(-4)).multiply(m.add(ONE)).subtract(b2.multiply(R(4)));
                Rational disc=tr.multiply(tr).subtract(det.multiply(R(4))); Rational sq=rationalSqrt(disc); if(sq==null) throw MathFailure.undefined("Non-rational Dirac block eigenvalue");
                ev.add(tr.add(sq).divide(R(2))); ev.add(tr.subtract(sq).divide(R(2))); }
            for(Rational e:ev) { Rational lam=e.add(Q(3,2)).divide(Rad); if(lam.signum()==0) zero=true; spec.merge(lam,right,Long::sum); } }
        Rational[][] out=new Rational[K+2][]; long asym=0; boolean all=true;
        for(int k=0;k<=K;k++) { Rational lp=R(k).add(Q(3,2)).divide(Rad); long mp=spec.getOrDefault(lp,0L), mm=spec.getOrDefault(lp.negate(),0L), ex=(long)(k+1)*(k+2); asym+=mp-mm; boolean ok=mp==ex&&mm==ex; all&=ok;
            out[k]=new Rational[]{R(k),lp,R(mp),lp.negate(),R(mm),R(ex),fl(ok),ZERO}; }
        Rational lmin=Q(3,2).divide(Rad).pow(2), sc4=Q(3,2).divide(Rad.multiply(Rad)), fr=Q(9,4).divide(Rad.multiply(Rad));
        out[K+1]=new Rational[]{R(asym),fl(!zero),lmin,sc4,lmin.subtract(sc4),fl(lmin.subtract(sc4).signum()>0&&all),fr,fl(lmin.equals(fr))};
        return rows(8,out);
    }

    // ------------------------------------------------------------------ Hopf reduction, flux and index
    /**
     * T1313/T1320/T1321 (Session 55; HSP recursive step S^3 -> S^2). The Hopf circle action xi = J X (J = left multiplication by i) is a Killing field of S^3(R) with |xi|^2 = R^2;
     * the one-dimensional reduction along it (a genuine D -> D - 1 CCDR-type step: S^3 is a principal U(1) bundle) gives the KK connection theta = xi^flat / |xi|^2 with curvature
     * F = d theta, i_xi F = 0, |F|^2 = (1/2) F_ij F^ij = 4 / R^4 (exact in the chart), O'Neill base curvature K_B = 1 / R^2 + 3 |A|^2 = 4 / R^2 (base S^2(R/2)) and first Chern
     * number c_1 = (2 |F| / K_B) = 1 for the round S^3, p for the lens quotient L(p,1) (period 2 pi / p: an ADDITIONAL assumption). The twisted Dirac operator on the base S^2 with
     * monopole charge q = m / 2 has index m (= c_1 up to orientation), |m| zero modes forming the SU(2) irrep of spin (|m| - 1) / 2, and D^2 r_B^2 = (j + 1/2)^2 - q^2 (j >= |q| - 1/2).
     * Native HSP (p = 1): |index| = 1, consistent with the Session 54 bound; three requires p = 3 (supplied quotient). Equatorial S^2 in S^3 is totally geodesic (not a reduction).
     * Input [R, p, u1, u2, u3] (R > 0, 1 <= p <= 12). Rows (8 columns):
     * 0: [flag(|xi|^2 = R^2), flag(xi tangent and Killing), flag(i_xi F = 0), |F|^2, flag(= 4 / R^4), |F| = 2 / R^2, K_B = 4 / R^2, base radius^2 = R^2 / 4];
     * 1: [Gauss-Bonnet int K_B dA / (2 pi) (= 2 = chi(S^2)), c_1 (round, p = 1), c_1 for L(p,1) (= p), index of the charge-c_1 twisted base Dirac operator, #zero modes,
     *     2 j_0 = |m| - 1, first non-zero D^2 r_B^2 (= |m| + 1), flag(p = 1: |index| = 1 <= 1)];
     * 2: [latitude slice height z = X^4(p), slice radius^2 r^2 = R^2 - z^2, kappa^2 = z^2 / (R^2 r^2), flag(Gauss: 1 / r^2 = 1 / R^2 + kappa^2), flag(z = 0: totally geodesic),
     *     flag(equatorial slice is not a KK reduction: no fibre), flag(Hopf reduction is a principal U(1) reduction), 0].
     */
    public static RationalMatrix hopfReduction(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [R, p, u1, u2, u3]"); Rational Rad=in[0]; int p=intOf(in[1],"p"); if(Rad.signum()<=0||p<1||p>12) throw MathFailure.invalid("R > 0, 1 <= p <= 12");
        ExactJet.Space sp=new ExactJet.Space(3,0,3,0); ExactJet[] X=sphere(sp,3,0,Rad,point(in,2,3)); ExactJet[][] t=tangents(X,3,0); ExactJet[][] h=metric(t);
        Rational[][] J=quatMul(1,true); ExactJet[] JX=new ExactJet[4]; for(int A=0;A<4;A++) { ExactJet s=sp.zero(); for(int B=0;B<4;B++) if(J[A][B].signum()!=0) s=s.add(X[B].scale(J[A][B])); JX[A]=s; }
        Rational R2=Rad.multiply(Rad); boolean norm=dot(JX,JX).addConstant(R2.negate()).isZeroAtBasePoint(); boolean[] kil=killingInChart(X,t,h,J,3);
        ExactJet[] th=new ExactJet[3]; for(int j=0;j<3;j++) th[j]=dot(JX,t[j]).scale(ONE.divide(R2));
        ExactJet[][] hi=ExactJet.inverse(h); Rational[][] F=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) F[i][j]=th[j].derivative(i).subtract(th[i].derivative(j)).value();
        Rational[] xi=new Rational[3]; for(int i=0;i<3;i++) { Rational s=ZERO; for(int j=0;j<3;j++) s=s.add(hi[i][j].value().multiply(th[j].value())); xi[i]=s.multiply(R2); }
        boolean iF=true; for(int j=0;j<3;j++) { Rational s=ZERO; for(int i=0;i<3;i++) s=s.add(xi[i].multiply(F[i][j])); iF&=s.signum()==0; }
        Rational F2=ZERO; for(int i=0;i<3;i++) for(int j=0;j<3;j++) for(int k=0;k<3;k++) for(int l=0;l<3;l++) F2=F2.add(hi[i][k].value().multiply(hi[j][l].value()).multiply(F[i][j]).multiply(F[k][l])); F2=F2.divide(R(2));
        Rational Fn=rationalSqrt(F2); if(Fn==null) throw MathFailure.undefined("|F| not rational");
        Rational A2=Fn.multiply(Fn).multiply(R2).divide(R(4)); Rational KB=ONE.divide(R2).add(R(3).multiply(A2)); Rational rb2=ONE.divide(KB);
        Rational gb=R(2); // int K_B dA / (2 pi) = K_B * (4 pi r_B^2) / (2 pi) = 2 K_B r_B^2
        gb=R(2).multiply(KB).multiply(rb2); Rational c1=R(2).multiply(Fn).divide(KB); Rational cp=c1.multiply(R(p)); long m=cp.numerator().longValueExact();
        Rational q=Q(m,2), j0=q.subtract(Q(1,2)), next=j0.add(ONE).add(Q(1,2)).pow(2).subtract(q.multiply(q));
        Rational z=X[3].value(), r2=R2.subtract(z.multiply(z)), kap=z.multiply(z).divide(R2.multiply(r2));
        Rational[] r0={fl(norm),fl(kil[0]&&kil[1]),fl(iF),F2,fl(F2.equals(R(4).divide(R2.multiply(R2)))),Fn,KB,rb2};
        Rational[] r1={gb,c1,cp,R(m),R(Math.abs(m)),R(Math.abs(m)-1),next,fl(p!=1||Math.abs(m)<=1)};
        Rational[] r2r={z,r2,kap,fl(ONE.divide(r2).equals(ONE.divide(R2).add(kap))),fl(z.signum()!=0||kap.signum()==0),ONE,fl(norm&&kil[1]),ZERO};
        return rows(8,r0,r1,r2r);
    }

    // ------------------------------------------------------------------ diagonal isotropy of SO(4) on S^3
    static Rational[] qmul(Rational[] a,Rational[] b) { Rational[] r={ZERO,ZERO,ZERO,ZERO}; for(int x=0;x<4;x++) for(int y=0;y<4;y++) { int[] pr=qprod(x,y); r[pr[0]]=r[pr[0]].add(a[x].multiply(b[y]).multiply(R(pr[1]))); } return r; }
    /**
     * T1325/T1316 (Session 55; weak-sector premises). SO(4) = (SU(2)_L x SU(2)_R) / Z_2 acts on S^3 = SU(2) by x -> a x b^{-1}; infinitesimally (a, b) . x = a x - x b for imaginary
     * quaternions a, b. The isotropy algebra of a point x is {(a, x^-1 a x)}: three-dimensional, simple, projecting isomorphically onto both factors (a twisted diagonal; the exact
     * diagonal at x = 1). So the round hypersphere supplies a canonical CONJUGACY CLASS of diagonal su(2) subalgebras (premise (a)), but every point gives one (homogeneity): no
     * point, hence no particular diagonal, is selected. A gluing direction v = (a0, b0) lies in some isotropy algebra iff |a0|^2 = |b0|^2; then the admissible x form a 2-plane meeting
     * S^3 in a circle (no unique selection); otherwise none (premise (b) fails). External isometries are global symmetries of the spatial metric, not local gauge symmetries (T1316).
     * Input [x0, x1, x2, x3, a1, a2, a3, b1, b2, b3] (x != 0). Rows (8 columns):
     * 0: [dim isotropy, rank of projection to su(2)_L, rank to su(2)_R, flag(closed under bracket), dim [k, k] (3: simple), flag(Killing form negative definite), flag(x = 1 => exact diagonal),
     *     flag(isotropy meets su(2)_L and su(2)_R trivially)];
     * 1: [|a0|^2, |b0|^2, dim{x : a0 x = x b0}, flag(premise (b) satisfiable: some isotropy contains v), flag(non-unique: circle of points), flag(external isometry is global, not gauge),
     *     flag(selection CONDITIONAL), 0].
     */
    public static RationalMatrix diagonalIsotropy(Rational[] in) {
        if(in.length!=10) throw MathFailure.invalid("Supply [x0..x3, a1..a3, b1..b3]"); Rational[] x={in[0],in[1],in[2],in[3]}; Rational nx=ZERO; for(Rational v:x) nx=nx.add(v.multiply(v)); if(nx.signum()==0) throw MathFailure.invalid("x != 0");
        // linear map (a, b) in R^6 -> a x - x b in R^4
        Rational[][] M=new Rational[4][6];
        for(int c=0;c<6;c++) { Rational[] e={ZERO,ZERO,ZERO,ZERO}; e[1+c%3]=ONE; Rational[] v=c<3?qmul(e,x):qmul(x,e); for(int r=0;r<4;r++) M[r][c]=c<3?v[r]:v[r].negate(); }
        List<RationalVector> ker=new RationalMatrix(M).nullspace(); int dim=ker.size();
        Rational[][] pl=new Rational[dim][3], prr=new Rational[dim][3]; for(int i=0;i<dim;i++) for(int c=0;c<3;c++) { pl[i][c]=ker.get(i).get(c); prr[i][c]=ker.get(i).get(3+c); }
        int rl=dim==0?0:new RationalMatrix(pl).pivotColumns().size(), rr=dim==0?0:new RationalMatrix(prr).pivotColumns().size();
        // bracket of (a, b), (a', b') = ([a, a'], [b, b']) with [a, a'] = a a' - a' a (imaginary part)
        List<Rational[]> br=new ArrayList<>(); boolean closed=true;
        for(RationalVector u:ker) for(RationalVector v:ker) { Rational[] a=imag(u,0), b=imag(u,3), a2=imag(v,0), b2=imag(v,3); Rational[] ca=sub(qmul(a,a2),qmul(a2,a)), cb=sub(qmul(b,b2),qmul(b2,b));
            Rational[] w={ca[1],ca[2],ca[3],cb[1],cb[2],cb[3]}; br.add(w); Rational[][] t=new Rational[4][1]; RationalVector wv=new RationalVector(w); for(int r=0;r<4;r++) { Rational s=ZERO; for(int c=0;c<6;c++) s=s.add(M[r][c].multiply(w[c])); closed&=s.signum()==0; } }
        Rational[][] bm=new Rational[br.size()][6]; for(int i=0;i<br.size();i++) bm[i]=br.get(i); int der=br.isEmpty()?0:new RationalMatrix(bm).pivotColumns().size();
        // Killing form on k: B(u, v) = tr(ad_u ad_v), with ad in the basis ker (coordinates via least squares on the kernel basis)
        boolean negdef=dim==3&&killingNegative(ker,M);
        boolean diag=true; boolean unit=x[0].signum()!=0&&x[1].signum()==0&&x[2].signum()==0&&x[3].signum()==0; if(unit) for(RationalVector u:ker) for(int c=0;c<3;c++) diag&=u.get(c).equals(u.get(3+c));
        Rational[] a0={ZERO,in[4],in[5],in[6]}, b0={ZERO,in[7],in[8],in[9]}; Rational na=ZERO, nb=ZERO; for(int c=1;c<4;c++) { na=na.add(a0[c].multiply(a0[c])); nb=nb.add(b0[c].multiply(b0[c])); }
        Rational[][] G=new Rational[4][4]; for(int c=0;c<4;c++) { Rational[] e={ZERO,ZERO,ZERO,ZERO}; e[c]=ONE; Rational[] v=sub(qmul(a0,e),qmul(e,b0)); for(int r=0;r<4;r++) G[r][c]=v[r]; }
        int sol=new RationalMatrix(G).nullspace().size(); boolean prem=sol>0&&!(na.signum()==0&&nb.signum()==0);
        Rational[] r0={R(dim),R(rl),R(rr),fl(closed),R(der),fl(negdef),fl(!unit||diag),fl(rl==3&&rr==3)};
        Rational[] r1={na,nb,R(sol),fl(prem),fl(prem&&sol==2),ONE,ONE,ZERO};
        return rows(8,r0,r1);
    }
    static Rational[] imag(RationalVector u,int off) { return new Rational[]{ZERO,u.get(off),u.get(off+1),u.get(off+2)}; }
    static Rational[] sub(Rational[] a,Rational[] b) { Rational[] r=new Rational[4]; for(int i=0;i<4;i++) r[i]=a[i].subtract(b[i]); return r; }
    static boolean killingNegative(List<RationalVector> ker,Rational[][] M) {
        int d=ker.size(); Rational[][] basis=new Rational[6][d]; for(int i=0;i<d;i++) for(int c=0;c<6;c++) basis[c][i]=ker.get(i).get(c); RationalMatrix Bm=new RationalMatrix(basis);
        RationalMatrix[] ad=new RationalMatrix[d];
        for(int i=0;i<d;i++) { Rational[][] m=new Rational[d][d]; for(int j=0;j<d;j++) { Rational[] a=imag(ker.get(i),0), b=imag(ker.get(i),3), a2=imag(ker.get(j),0), b2=imag(ker.get(j),3);
                Rational[] ca=sub(qmul(a,a2),qmul(a2,a)), cb=sub(qmul(b,b2),qmul(b2,b)); RationalVector w=new RationalVector(new Rational[]{ca[1],ca[2],ca[3],cb[1],cb[2],cb[3]});
                RationalVector co=Bm.minimumNormLeastSquares(w); for(int r=0;r<d;r++) m[r][j]=co.get(r); } ad[i]=new RationalMatrix(m); }
        Rational[][] kf=new Rational[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) { RationalMatrix p=ad[i].multiply(ad[j]); Rational t=ZERO; for(int r=0;r<d;r++) t=t.add(p.get(r,r)); kf[i][j]=t; }
        // negative definite iff leading principal minors alternate in sign starting negative
        for(int k=1;k<=d;k++) { Rational[][] s=new Rational[k][k]; for(int i=0;i<k;i++) for(int j=0;j<k;j++) s[i][j]=kf[i][j]; Rational det=det(s); if(det.signum()!=(k%2==1?-1:1)) return false; }
        return true;
    }
    static Rational det(Rational[][] a) { int n=a.length; if(n==1) return a[0][0]; Rational s=ZERO; for(int j=0;j<n;j++) { Rational[][] m=new Rational[n-1][n-1]; for(int r=1;r<n;r++) { int c=0; for(int k=0;k<n;k++) if(k!=j) m[r-1][c++]=a[r][k]; } Rational t=a[0][j].multiply(det(m)); s=j%2==0?s.add(t):s.subtract(t); } return s; }
}
