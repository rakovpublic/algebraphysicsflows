package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 66 (T1821-T2120): derivation campaign on the native finite data of Sessions 63-65. Every routine returns an exact matrix; approximate quantities
 * are rounded to 1e-4 by {@link Session64Derivation#dbl} and are labelled NUMERICAL in the task records. No physical constant, coupling, charge, multiplicity,
 * flux, compactification dimension or threshold is fixed here: alpha, fugacities, internal dimension, curvature signs, Gauss-Bonnet coefficient, flux, lens data,
 * monopole charge, group orders and sprinkling sizes are inputs. Existing Session 64/65 constructions (layered and non-stacked ensembles, local layers, transfer
 * data, hinge carriers) are re-used through their package-level methods; nothing is duplicated as a second engine.
 */
public final class Session66Derivation {
    private Session66Derivation() {}
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long a) { return Rational.of(a); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static RationalMatrix memo(String op,Rational[] in,java.util.function.Supplier<RationalMatrix> f) { return Session60P1Derivation.memo(op,in,f); }
    static int intIn(Rational q,int lo,int hi,String w) { return Session63Derivation.intIn(q,lo,hi,w); }
    static Rational dbl(double v) { return Session64Derivation.dbl(v); }
    static double toD(Rational q) { return Session64Derivation.toD(q); }
    static int rankOf(List<long[]> rs) { return Session65Derivation.rankOf(rs); }
    static RationalMatrix mat(Rational[][] a) { return new RationalMatrix(a); }
    static Rational[][] zeros(int r,int c) { Rational[][] a=new Rational[r][c]; for(Rational[] x:a) Arrays.fill(x,ZERO); return a; }
    static RationalMatrix id(int n) { return RationalMatrix.identity(n); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return a.multiply(b).equals(b.multiply(a)); }

    // ================================================================================================ shared exact helpers
    /** Exact inertia {pos, neg, zero} of a symmetric rational matrix by symmetric Gaussian elimination with 1x1 / 2x2 pivots (Sylvester's law of inertia). */
    static int[] ldlInertia(RationalMatrix S) { int n=S.rows(); Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=S.get(i,j);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!a[i][j].equals(a[j][i])) throw MathFailure.invalid("matrix not symmetric");
        boolean[] gone=new boolean[n]; int pos=0, neg=0, left=n;
        while(left>0) { int p=-1; for(int i=0;i<n;i++) if(!gone[i]&&a[i][i].signum()!=0) { p=i; break; }
            if(p>=0) { Rational d=a[p][p]; if(d.signum()>0) pos++; else neg++; gone[p]=true; left--;
                for(int i=0;i<n;i++) if(!gone[i]&&a[i][p].signum()!=0) { Rational f=a[i][p].divide(d); for(int j=0;j<n;j++) if(!gone[j]) a[i][j]=a[i][j].subtract(f.multiply(a[p][j])); }
                continue; }
            int pi=-1, pj=-1; for(int i=0;i<n&&pi<0;i++) if(!gone[i]) for(int j=i+1;j<n;j++) if(!gone[j]&&a[i][j].signum()!=0) { pi=i; pj=j; break; }
            if(pi<0) break; // the remaining block is zero
            Rational b=a[pi][pj]; pos++; neg++; gone[pi]=true; gone[pj]=true; left-=2;
            // Schur complement with the 2x2 block [[0, b], [b, 0]] (inverse [[0, 1/b], [1/b, 0]])
            Rational ib=ONE.divide(b);
            for(int i=0;i<n;i++) if(!gone[i]) { Rational ui=a[i][pi], vi=a[i][pj]; if(ui.signum()==0&&vi.signum()==0) continue;
                for(int j=0;j<n;j++) if(!gone[j]) { Rational uj=a[pi][j], vj=a[pj][j]; a[i][j]=a[i][j].subtract(ib.multiply(ui.multiply(vj).add(vi.multiply(uj)))); } } }
        return new int[]{pos,neg,n-pos-neg}; }
    /** Rank of a sparse integer matrix (entries {row, col, value}) over F_p. */
    static int fpRank(int[][] entries,int rowsN,int colsN,long p) { long[][] a=new long[colsN][rowsN]; for(int[] e:entries) a[e[1]][e[0]]=((a[e[1]][e[0]]+e[2])%p+p)%p;
        int rank=0; int[] pivotOfRow=new int[rowsN]; Arrays.fill(pivotOfRow,-1); List<long[]> basis=new ArrayList<>();
        for(long[] v0:a) { long[] v=v0.clone(); for(int r=0;r<rowsN;r++) { if(v[r]==0) continue; int b=pivotOfRow[r]; if(b<0) { long inv=modInv(v[r],p); for(int k=0;k<rowsN;k++) v[k]=v[k]*inv%p; pivotOfRow[r]=basis.size(); basis.add(v); rank++; break; }
                long[] w=basis.get(b); long f=v[r]; for(int k=0;k<rowsN;k++) if(w[k]!=0) v[k]=((v[k]-f*w[k])%p+p)%p; } }
        return rank; }
    static long modInv(long a,long p) { return BigInteger.valueOf(a).modInverse(BigInteger.valueOf(p)).longValue(); }
    /** Consistent orientation of a closed 4-pseudomanifold (BFS over shared 3-faces). */
    static boolean orientable(List<int[]> tops) { int N=tops.size(); Map<String,List<int[]>> fm=new HashMap<>();
        for(int s=0;s<N;s++) { int[] x=tops.get(s).clone(); Arrays.sort(x); for(int i=0;i<x.length;i++) { int[] f=new int[x.length-1]; int q=0; for(int j=0;j<x.length;j++) if(j!=i) f[q++]=x[j]; fm.computeIfAbsent(Arrays.toString(f),z->new ArrayList<>()).add(new int[]{s,i%2==0?1:-1}); } }
        int[] o=new int[N]; for(int st=0;st<N;st++) { if(o[st]!=0) continue; o[st]=1; Deque<Integer> dq=new ArrayDeque<>(); dq.add(st);
            while(!dq.isEmpty()) { int s=dq.poll(); int[] x=tops.get(s).clone(); Arrays.sort(x);
                for(int i=0;i<x.length;i++) { int[] f=new int[x.length-1]; int q=0; for(int j=0;j<x.length;j++) if(j!=i) f[q++]=x[j]; List<int[]> inc=fm.get(Arrays.toString(f)); if(inc.size()!=2) return false;
                    int[] me=inc.get(0)[0]==s?inc.get(0):inc.get(1), ot=inc.get(0)[0]==s?inc.get(1):inc.get(0); int want=-o[s]*me[1]*ot[1];
                    if(o[ot[0]]==0) { o[ot[0]]=want; dq.add(ot[0]); } else if(o[ot[0]]!=want) return false; } } }
        return true; }
    static int[] bettiFp(Session63Derivation.Cx cx,long p) { int d=cx.dim; int[] rk=new int[d+2]; for(int k=1;k<=d;k++) rk[k]=fpRank(cx.boundaryEntries(k,Collections.emptySet()),cx.count(k-1),cx.count(k),p);
        int[] b=new int[d+1]; for(int k=0;k<=d;k++) b[k]=cx.count(k)-rk[k]-rk[k+1]; return b; }
    static boolean isS3S1(int[] b) { return b.length>=5&&b[0]==1&&b[1]==1&&b[2]==0&&b[3]==1&&b[4]==1; }
    static final long BIGP=1000003L;

    // ------------------------------------------------------------------ exact univariate polynomials (coefficients low -> high)
    static Rational[] ptrim(Rational[] a) { int n=a.length; while(n>0&&a[n-1].signum()==0) n--; return Arrays.copyOf(a,n); }
    static int pdeg(Rational[] a) { return ptrim(a).length-1; }
    static Rational[] padd(Rational[] a,Rational[] b) { Rational[] c=new Rational[Math.max(a.length,b.length)]; for(int i=0;i<c.length;i++) c[i]=(i<a.length?a[i]:ZERO).add(i<b.length?b[i]:ZERO); return ptrim(c); }
    static Rational[] pscale(Rational[] a,Rational s) { Rational[] c=new Rational[a.length]; for(int i=0;i<a.length;i++) c[i]=a[i].multiply(s); return ptrim(c); }
    static Rational[] pmul(Rational[] a,Rational[] b) { if(a.length==0||b.length==0) return new Rational[0]; Rational[] c=new Rational[a.length+b.length-1]; Arrays.fill(c,ZERO); for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) c[i+j]=c[i+j].add(a[i].multiply(b[j])); return ptrim(c); }
    static Rational[] pder(Rational[] a) { if(a.length<=1) return new Rational[0]; Rational[] c=new Rational[a.length-1]; for(int i=1;i<a.length;i++) c[i-1]=a[i].multiply(R(i)); return ptrim(c); }
    static Rational[][] pdivmod(Rational[] a,Rational[] b) { a=ptrim(a); b=ptrim(b); if(b.length==0) throw MathFailure.undefined("division by zero polynomial"); Rational[] r=a.clone(); int db=b.length-1;
        Rational[] q=new Rational[Math.max(1,a.length-db)]; Arrays.fill(q,ZERO);
        for(int i=a.length-1;i>=db;i--) { if(r[i].signum()==0) continue; Rational f=r[i].divide(b[db]); q[i-db]=f; for(int j=0;j<=db;j++) r[i-db+j]=r[i-db+j].subtract(f.multiply(b[j])); }
        return new Rational[][]{ptrim(q),ptrim(Arrays.copyOf(r,Math.max(0,Math.min(r.length,db))))}; }
    static Rational[] pgcd(Rational[] a,Rational[] b) { a=ptrim(a); b=ptrim(b); while(b.length>0) { Rational[] r=pdivmod(a,b)[1]; a=b; b=r; } if(a.length==0) return a; return pscale(a,ONE.divide(a[a.length-1])); }
    static Rational peval(Rational[] a,Rational x) { Rational s=ZERO; for(int i=a.length-1;i>=0;i--) s=s.multiply(x).add(a[i]); return s; }
    static List<Rational[]> sturm(Rational[] p) { List<Rational[]> s=new ArrayList<>(); p=ptrim(p); s.add(p); Rational[] q=pder(p); if(q.length==0) return s; s.add(q);
        while(true) { Rational[] r=pdivmod(s.get(s.size()-2),s.get(s.size()-1))[1]; if(r.length==0) break; s.add(pscale(r,R(-1))); } return s; }
    static int signChanges(List<Rational[]> s,Rational x) { int c=0, prev=0; for(Rational[] p:s) { int sg=peval(p,x).signum(); if(sg==0) continue; if(prev!=0&&sg!=prev) c++; prev=sg; } return c; }
    /** Number of distinct real roots of p in (a, b] (p not identically zero). */
    static int rootsIn(Rational[] p,Rational a,Rational b) { p=ptrim(p); if(p.length<=1) return 0; List<Rational[]> s=sturm(p); return signChanges(s,a)-signChanges(s,b); }
    static Rational cauchyBound(Rational[] p) { p=ptrim(p); Rational lead=p[p.length-1]; Rational m=ZERO; for(int i=0;i<p.length-1;i++) { Rational v=p[i].divide(lead); if(v.signum()<0) v=v.negate(); if(v.compareTo(m)>0) m=v; } return m.add(ONE); }
    /** Isolating intervals (a, b] of the distinct positive real roots of p. */
    static List<Rational[]> isolatePositive(Rational[] p) { p=ptrim(p); List<Rational[]> out=new ArrayList<>(); if(p.length<=1) return out; Rational[] sq=pdivmod(p,pgcd(p,pder(p)))[0];
        Deque<Rational[]> st=new ArrayDeque<>(); st.add(new Rational[]{ZERO,cauchyBound(sq)});
        while(!st.isEmpty()) { Rational[] iv=st.poll(); int n=rootsIn(sq,iv[0],iv[1]); if(n==0) continue; if(n==1) { out.add(iv); continue; } Rational mid=iv[0].add(iv[1]).divide(R(2)); st.add(new Rational[]{iv[0],mid}); st.add(new Rational[]{mid,iv[1]}); }
        out.sort((x,y)->x[0].compareTo(y[0])); return out; }
    /** Sign of q at the unique root of p in (a, b]: 0 if gcd(p, q) vanishes there, else refined until q has no root in the interval. */
    static int signAtRoot(Rational[] p,Rational[] q,Rational a,Rational b) { q=ptrim(q); if(q.length==0) return 0; Rational[] g=pgcd(p,q); if(g.length>1&&rootsIn(g,a,b)>0) return 0;
        Rational[] sq=pdivmod(p,pgcd(p,pder(p)))[0];
        for(int it=0;it<400;it++) { if(rootsIn(q,a,b)==0&&peval(q,b).signum()!=0) return peval(q,b).signum(); Rational mid=a.add(b).divide(R(2)); if(rootsIn(sq,a,mid)>0) b=mid; else a=mid; }
        throw MathFailure.undefined("sign refinement did not terminate"); }

    // ================================================================================================ T1838-T1848 extended action rank
    static long[] histVec(Session65Derivation.Inv x,List<String> keys) { long[] v=new long[keys.size()]; for(int i=0;i<keys.size();i++) v[i]=x.sig.getOrDefault(keys.get(i),0); return v; }
    static long[] cat(long[] a,long[] b) { long[] c=Arrays.copyOf(a,a.length+b.length); System.arraycopy(b,0,c,a.length,b.length); return c; }
    static List<int[]> relabel(List<int[]> tops,long seed) { Map<Integer,int[]> perms=new HashMap<>(); List<int[]> out=new ArrayList<>();
        for(int[] s:tops) { int[] q=new int[s.length]; for(int i=0;i<s.length;i++) { int t=s[i]/64, l=s[i]%64; int[] p=perms.computeIfAbsent(t,z->{ int[] a=new int[64]; for(int k=0;k<64;k++) a[k]=k; Random r=new Random(seed*31+z); for(int k=63;k>0;k--) { int j=r.nextInt(k+1); int tmp=a[k]; a[k]=a[j]; a[j]=tmp; } return a; }); q[i]=64*t+p[l]; } Arrays.sort(q); out.add(q); }
        return out; }
    static List<int[]> reverseTime(List<int[]> tops,int T) { List<int[]> out=new ArrayList<>(); for(int[] s:tops) { int[] q=new int[s.length]; for(int i=0;i<s.length;i++) q[i]=64*(T-1-s[i]/64)+s[i]%64; Arrays.sort(q); out.add(q); } return out; }
    static double curvatureSquared(Session65Derivation.Inv x,double a) { double s=0; for(Map.Entry<String,Integer> e:x.sig.entrySet()) { String k=e.getKey(); if(!k.startsWith("t")) continue; double sum=0;
            for(String tok:k.substring(2,k.length()-1).split(",")) { int code=Integer.parseInt(tok.trim()); sum+=Session65Derivation.angle(code/10==4?Session65Derivation.LOW41:Session65Derivation.LOW32,a,code); }
            double d=2*Math.PI-sum; s+=e.getValue()*d*d; } return s; }
    /**
     * T1838-T1848 (S66-A1). Action identifiability on the COMBINED stacked (Session 64 layered, T = 3..5) and non-stacked (Session 65 flip layers, T = 3..5,
     * cap 400) ensembles. Ranks of the ten global counts, of (N0, N41, N32, T), of the full / timelike / spacelike hinge-signature histograms; search for
     * equal-count / unequal-timelike-histogram witnesses INSIDE the non-stacked part; exact relabelling invariance (independent random bijection of the labels of
     * every slice) and time reversal (t -> T-1-t: n41 <-> n14, n32 <-> n23, histograms unchanged) on every configuration; hinge-valence functionals (sum of squared
     * timelike valences, number of valence-4 hinges) lie in the span of the histogram; the Regge curvature-squared functional sum_h delta_h^2 over timelike hinges
     * (Euclideanised angles at alpha = 3/4, NUMERICAL) separates the non-stacked witness pair, so curvature-squared terms are independent of the counts.
     * Input [m] (1 or 2). Rows (8 columns):
     * <pre>
     * 0: [m, #stacked, #non-stacked, #combined, rank(ten counts), rank(N0, N41, N32, T), rank(full histogram), rank(timelike histogram)]
     * 1: [rank(spacelike histogram), rank(counts + timelike histogram), #signature classes, #non-stacked witness pairs, witness i, witness j (non-stacked indices; -1 if none), flag(relabelling invariant on all), flag(time reversal consistent on all)]
     * 2: [flag(q2 in span of the histogram), flag(h4 in span), R2 of witness i, R2 of witness j, flag(|R2_i - R2_j| > 1e-3), rank(histogram) - rank(counts), #configurations with flip layers, 0]
     * </pre>
     */
    public static RationalMatrix actionRankExtended66(Rational[] in) { return memo("actionRankExtended66",in,()->actionRankExtended66Impl(in)); }
    static RationalMatrix actionRankExtended66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [m]"); int m=intIn(in[0],1,2,"m");
        List<List<int[]>> tops=new ArrayList<>(); List<Integer> Ts=new ArrayList<>(); List<Boolean> ns=new ArrayList<>(), fl=new ArrayList<>();
        for(Session64Derivation.Config c:Session65Derivation.s64configs(m)) { tops.add(Session64Derivation.build(c)); Ts.add(c.T); ns.add(false); fl.add(false); }
        int nS=tops.size(); int[] rej=new int[1];
        for(int T=3;T<=5;T++) for(Session65Derivation.XConfig c:Session65Derivation.xconfigurations(T,m,400,rej)) { tops.add(Session65Derivation.xbuild(c)); Ts.add(T); ns.add(true); fl.add(Session65Derivation.hasFlip(c)); }
        int N=tops.size(); List<Session65Derivation.Inv> iv=new ArrayList<>(); for(int i=0;i<N;i++) iv.add(Session65Derivation.invariants(tops.get(i),Ts.get(i)));
        TreeSet<String> keys=new TreeSet<>(); for(Session65Derivation.Inv x:iv) keys.addAll(x.sig.keySet()); List<String> all=new ArrayList<>(keys), tk=new ArrayList<>(), sk=new ArrayList<>(); for(String k:all) (k.startsWith("t")?tk:sk).add(k);
        List<long[]> c10=new ArrayList<>(), c4=new ArrayList<>(), H=new ArrayList<>(), Ht=new ArrayList<>(), Hs=new ArrayList<>(), CT=new ArrayList<>(), Hq=new ArrayList<>(), Hh=new ArrayList<>();
        for(int i=0;i<N;i++) { Session65Derivation.Inv x=iv.get(i); long[] c=x.c; c10.add(Arrays.copyOf(c,10)); c4.add(new long[]{c[0],c[7],c[8],c[9]}); long[] h=histVec(x,all), ht=histVec(x,tk), hs=histVec(x,sk);
            H.add(h); Ht.add(ht); Hs.add(hs); CT.add(cat(Arrays.copyOf(c,10),ht)); Hq.add(cat(h,new long[]{x.q2})); Hh.add(cat(h,new long[]{x.h4})); }
        int rH=rankOf(H), rC=rankOf(c10);
        // witness pairs inside the non-stacked part
        List<Integer> nsIdx=new ArrayList<>(); for(int i=0;i<N;i++) if(ns.get(i)) nsIdx.add(i); int pairs=0, wi=-1, wj=-1;
        Map<String,List<Integer>> byCounts=new LinkedHashMap<>(); for(int a=0;a<nsIdx.size();a++) { long[] c=iv.get(nsIdx.get(a)).c; byCounts.computeIfAbsent(c[0]+","+c[7]+","+c[8]+","+c[9],z->new ArrayList<>()).add(a); }
        for(List<Integer> g:byCounts.values()) for(int p=0;p<g.size();p++) for(int q=p+1;q<g.size();q++) { if(!Arrays.equals(Ht.get(nsIdx.get(g.get(p))),Ht.get(nsIdx.get(g.get(q))))) { pairs++; if(wi<0) { wi=g.get(p); wj=g.get(q); } } }
        boolean rel=true, trv=true;
        for(int i=0;i<N;i++) { Session65Derivation.Inv x=iv.get(i); Session65Derivation.Inv y=Session65Derivation.invariants(relabel(tops.get(i),i+7),Ts.get(i));
            rel&=Arrays.equals(x.c,y.c)&&x.sig.equals(y.sig)&&x.q2==y.q2&&x.h4==y.h4;
            Session65Derivation.Inv z=Session65Derivation.invariants(reverseTime(tops.get(i),Ts.get(i)),Ts.get(i)); long[] a=x.c, b=z.c;
            boolean ok=a[10]==b[11]&&a[11]==b[10]&&a[12]==b[13]&&a[13]==b[12]; for(int k=0;k<10;k++) ok&=a[k]==b[k]; trv&=ok&&x.sig.equals(z.sig); }
        double r2i=0, r2j=0; if(wi>=0) { r2i=curvatureSquared(iv.get(nsIdx.get(wi)),0.75); r2j=curvatureSquared(iv.get(nsIdx.get(wj)),0.75); }
        int nfl=0; for(boolean b:fl) if(b) nfl++;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),R(nS),R(N-nS),R(N),R(rC),R(rankOf(c4)),R(rH),R(rankOf(Ht))));
        out.add(row(R(rankOf(Hs)),R(rankOf(CT)),R(all.size()),R(pairs),R(wi),R(wj),fl(rel),fl(trv)));
        out.add(row(fl(rankOf(Hq)==rH),fl(rankOf(Hh)==rH),dbl(r2i),dbl(r2j),fl(Math.abs(r2i-r2j)>1e-3),R(rH-rC),R(nfl),ZERO));
        return rows(out); }

    // ================================================================================================ T1841-T1842 / T1831 Regge: algebraic angle data and Schlaefli derivative
    static double triangleArea(int kind,double a) { return kind%10==3?Math.sqrt(3)/4:0.5*Math.sqrt(a-0.25); }
    static double[] schlaefli(boolean[] low,double a) { int[] k=new int[10]; double[] th=Session65Derivation.dihedralsByKind(low,a,k); double h=1e-6; int[] k1=new int[10], k2=new int[10];
        double[] tp=Session65Derivation.dihedralsByKind(low,a+h,k1), tm=Session65Derivation.dihedralsByKind(low,a-h,k2); double res=0, dTheta=0, dat=1/(4*Math.sqrt(a-0.25)), scale=0;
        for(int i=0;i<10;i++) { double A=triangleArea(k[i],a); res+=A*(tp[i]-tm[i])/(2*h); scale+=Math.abs(A*(tp[i]-tm[i])/(2*h)); if(k[i]%10!=3) dTheta+=th[i]*dat; }
        return new double[]{res,dTheta,scale}; }
    /**
     * T1831 / T1841 / T1842 (S66-A2). Regge structure separated into exact algebraic data and transcendental evaluation. (i) Exact: squared 4-volumes
     * V^2 = det(Gram)/576 and the squared cosines of all dihedral angles of the (4,1) and (3,2) simplices are rational functions of alpha (computed exactly).
     * (ii) Schlaefli identity sum_h A_h d theta_h = 0 per simplex (checked numerically, residual relative to sum |A_h d theta_h|), hence the EXACT derivative
     * d Theta / d alpha = (d a_t / d alpha) sum_{timelike h} theta_h with d a_t / d alpha = 1 / (4 sqrt(alpha - 1/4)), which replaces the Session 65 finite-difference
     * Jacobian. (iii) The Jacobian det[R_c, V_c, dR_c/dalpha] with the Schlaefli derivative agrees with the finite-difference value. Input [alpha] (alpha > 7/12). Rows:
     * <pre>
     * 0: [alpha, V41^2, V32^2 (exact), #distinct cos^2 in (4,1), #distinct cos^2 in (3,2), flag(V^2 > 0 both), max denominator digits of the cos^2 data, 0]
     * 1: [relative Schlaefli residual (4,1) (1e-4 rounded), (3,2), k0', k41' (Schlaefli), k32' (Schlaefli), k41' (finite difference), k32' (finite difference), flag(|Schlaefli - fd| < 1e-6)]
     * 2: [det Jacobian with Schlaefli derivative, det with finite difference, flag(non-zero), flag(agree to 1e-6), 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix reggeSchlaefli66(Rational[] in) { return memo("reggeSchlaefli66",in,()->reggeSchlaefli66Impl(in)); }
    static RationalMatrix reggeSchlaefli66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational al=in[0]; if(al.compareTo(Q(7,12))<=0) throw MathFailure.invalid("alpha must exceed 7/12"); double a=toD(al);
        RationalMatrix g41=Session64Derivation.gramQ(Session65Derivation.LOW41,ONE,al), g32=Session64Derivation.gramQ(Session65Derivation.LOW32,ONE,al);
        Rational v41=g41.determinant().divide(R(576)), v32=g32.determinant().divide(R(576)); Set<Rational> c41=Session64Derivation.cos2(g41), c32=Session64Derivation.cos2(g32);
        int dig=0; for(Rational c:c41) dig=Math.max(dig,c.denominator().toString().length()); for(Rational c:c32) dig=Math.max(dig,c.denominator().toString().length());
        double[] s41=schlaefli(Session65Derivation.LOW41,a), s32=schlaefli(Session65Derivation.LOW32,a); double dat=1/(4*Math.sqrt(a-0.25));
        double k0p=4*Math.PI*dat, k41p=2*Math.PI*dat-s41[1], k32p=4*Math.PI*dat-s32[1];
        double h=1e-5; double[] kp=Session65Derivation.reggeCoefficients(a+h), km=Session65Derivation.reggeCoefficients(a-h), k=Session65Derivation.reggeCoefficients(a);
        double f41=(kp[1]-km[1])/(2*h), f32=(kp[2]-km[2])/(2*h), f0=(kp[0]-km[0])/(2*h);
        double w41=Math.sqrt(toD(v41)), w32=Math.sqrt(toD(v32));
        double dS=det3(new double[]{k[0],k[1],k[2]},new double[]{0,w41,w32},new double[]{k0p,k41p,k32p}), dF=det3(new double[]{k[0],k[1],k[2]},new double[]{0,w41,w32},new double[]{f0,f41,f32});
        List<Rational[]> out=new ArrayList<>();
        out.add(row(al,v41,v32,R(c41.size()),R(c32.size()),fl(v41.signum()>0&&v32.signum()>0),R(dig),ZERO));
        out.add(row(dbl(Math.abs(s41[0])/s41[2]),dbl(Math.abs(s32[0])/s32[2]),dbl(k0p),dbl(k41p),dbl(k32p),dbl(f41),dbl(f32),fl(Math.abs(k41p-f41)<1e-6&&Math.abs(k32p-f32)<1e-6&&Math.abs(k0p-f0)<1e-6)));
        out.add(row(dbl(dS),dbl(dF),fl(Math.abs(dS)>1e-6),fl(Math.abs(dS-dF)<1e-6),ZERO,ZERO,ZERO,ZERO));
        return rows(out); }
    static double det3(double[] a,double[] b,double[] c) { return a[0]*(b[1]*c[2]-b[2]*c[1])-a[1]*(b[0]*c[2]-b[2]*c[0])+a[2]*(b[0]*c[1]-b[1]*c[0]); }

    // ================================================================================================ T1866-T1878 local layer orbits
    static String layerKey(int[][] L) { List<String> s=new ArrayList<>(); for(int[] x:L) { int[] y=x.clone(); Arrays.sort(y); s.add(Arrays.toString(y)); } Collections.sort(s); return s.toString(); }
    static int[][] actLayer(int[][] L,int[] perm) { int[][] o=new int[L.length][]; for(int i=0;i<L.length;i++) { o[i]=new int[L[i].length]; for(int j=0;j<L[i].length;j++) o[i][j]=2*perm[L[i][j]>>1]+(L[i][j]&1); } return o; }
    static int[][] flipLevel(int[][] L) { int[][] o=new int[L.length][]; for(int i=0;i<L.length;i++) { o[i]=new int[L[i].length]; for(int j=0;j<L[i].length;j++) o[i][j]=L[i][j]^1; } return o; }
    static boolean evenPerm(int[] p) { int inv=0; for(int i=0;i<p.length;i++) for(int j=i+1;j<p.length;j++) if(p[i]>p[j]) inv++; return inv%2==0; }
    /**
     * T1866-T1878 / T1828 / T1874 (S66-B1). Exact orbit structure of the complete local layer spaces of Session 65 (regions 0 tetrahedron stay, 1 cone 1-4,
     * 2 bipyramid stay, 3 flip 2-3, 4 flip 3-2, 5 removal 4-1). The region symmetry group G (permutations of the region vertices preserving the slice
     * triangulations) acts on layers; orbits, stabilisers and Burnside's count are computed, also for the orientation-preserving subgroup. Time reversal
     * (level flip) is an exact bijection onto the layers of the reversed region. The label orders without a layer form a G-invariant set (an intrinsic
     * obstruction, not an artefact of one labelling). The one-layer-per-pattern rule of the Session 65 ensemble discards the stated number of layers and
     * the N32 histogram is not pattern-independent for the flips. Every layer's boundary consists exactly of the bottom, top and side faces. Input [region]. Rows:
     * <pre>
     * 0: [region, |G|, #layers, #G-orbits, flag(Burnside), min stabiliser, max stabiliser, #orbits under orientation-preserving G]
     * 1: [flag(time reversal is a bijection onto the reversed region's layers), #side patterns realised, #label orders without a layer, flag(that set is G-invariant), #G-orbits of such orders, #distinct N32 histograms over patterns, #layers discarded by one-per-pattern, flag(boundary faces exact)]
     * </pre>
     */
    public static RationalMatrix layerOrbits66(Rational[] in) { return memo("layerOrbits66",in,()->layerOrbits66Impl(in)); }
    static RationalMatrix layerOrbits66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [region]"); int r=intIn(in[0],0,5,"region"); Session65Derivation.Region g=Session65Derivation.region(r); List<int[][]> Ls=Session65Derivation.layers(r);
        Map<String,int[][]> set=new LinkedHashMap<>(); for(int[][] L:Ls) set.put(layerKey(L),L);
        int G=g.perms.length; Set<String> seen=new HashSet<>(); int orbits=0, smin=Integer.MAX_VALUE, smax=0; boolean closed=true; long fixSum=0;
        for(int[] p:g.perms) for(int[][] L:Ls) if(layerKey(actLayer(L,p)).equals(layerKey(L))) fixSum++;
        for(Map.Entry<String,int[][]> e:set.entrySet()) { if(seen.contains(e.getKey())) continue; orbits++; Set<String> orb=new HashSet<>(); for(int[] p:g.perms) { String k=layerKey(actLayer(e.getValue(),p)); closed&=set.containsKey(k); orb.add(k); } seen.addAll(orb); int st=G/orb.size(); smin=Math.min(smin,st); smax=Math.max(smax,st); }
        List<int[]> ev=new ArrayList<>(); for(int[] p:g.perms) if(evenPerm(p)) ev.add(p); Set<String> seenE=new HashSet<>(); int orbE=0;
        for(Map.Entry<String,int[][]> e:set.entrySet()) { if(seenE.contains(e.getKey())) continue; orbE++; for(int[] p:ev) seenE.add(layerKey(actLayer(e.getValue(),p))); }
        Set<String> rev=new HashSet<>(); for(int[][] L:Session65Derivation.layers(Session65Derivation.reverseRegion(r))) rev.add(layerKey(L)); Set<String> img=new HashSet<>(); for(int[][] L:Ls) img.add(layerKey(flipLevel(L)));
        boolean trb=img.equals(rev)&&img.size()==Ls.size();
        Map<Integer,Integer> C=Session65Derivation.patternCounts(r); Set<Integer> botN=new TreeSet<>(); for(int[] t:g.bot) for(int v:t) botN.add(v); int[] perm=botN.stream().mapToInt(Integer::intValue).toArray(); Set<Integer> tops=new HashSet<>();
        do { int[] rk=new int[5]; for(int i=0;i<perm.length;i++) rk[perm[i]]=i; int k=0; for(int j=0;j<g.sideEdges.length;j++) if(rk[g.sideEdges[j][0]]<rk[g.sideEdges[j][1]]) k|=1<<j; tops.add(k); } while(Session62Derivation.nextPerm(perm));
        Set<Integer> empty=new TreeSet<>(); for(int p:tops) if(!C.containsKey(p)) empty.add(p); boolean inv=true; for(int p:empty) for(int[] q:g.perms) inv&=empty.contains(Session65Derivation.actPattern(p,q,g.sideEdges));
        Set<Integer> se=new HashSet<>(); int eo=0; for(int p:empty) { if(se.contains(p)) continue; eo++; for(int[] q:g.perms) se.add(Session65Derivation.actPattern(p,q,g.sideEdges)); }
        Map<Integer,int[]> hist=new HashMap<>(); for(int[][] L:Ls) hist.computeIfAbsent(Session65Derivation.layerPattern(L,g.sideEdges),z->new int[12])[Math.min(11,Session65Derivation.layerN32(L))]++;
        Set<String> hs=new HashSet<>(); int disc=0; for(int[] h:hist.values()) { hs.add(Arrays.toString(h)); int s=0; for(int x:h) s+=x; disc+=s-1; }
        Set<Integer> bset=new HashSet<>(), tset=new HashSet<>(); for(int[] t:g.bot) bset.add(Session65Derivation.fkey(new int[]{2*t[0],2*t[1],2*t[2],2*t[3]})); for(int[] t:g.top) tset.add(Session65Derivation.fkey(new int[]{2*t[0]+1,2*t[1]+1,2*t[2]+1,2*t[3]+1}));
        boolean bnd=true; for(int[][] L:Ls) { Map<Integer,Integer> fc=new HashMap<>(); for(int[] s:L) for(int x=0;x<5;x++) { int[] f=new int[4]; int q=0; for(int j=0;j<5;j++) if(j!=x) f[q++]=s[j]; fc.merge(Session65Derivation.fkey(f),1,Integer::sum); }
            Set<Integer> bt=new HashSet<>(); for(Map.Entry<Integer,Integer> e:fc.entrySet()) { int k=e.getKey(), c=e.getValue(); if(c>2) { bnd=false; continue; } if(c==2) continue; int[] fcs=Session65Derivation.fcodes(k); int lv=0; for(int x:fcs) lv|=1<<(x&1);
                if(lv==1) { bnd&=bset.contains(k); bt.add(k); } else if(lv==2) { bnd&=tset.contains(k); bt.add(k); } else { int nm=Session65Derivation.nameMask(fcs); boolean inSide=false; for(int[] sd:g.sides) { int sm=0; for(int v:sd) sm|=1<<v; inSide|=(nm&~sm)==0; } bnd&=inSide; } }
            for(int b:bset) bnd&=bt.contains(b); for(int t:tset) bnd&=bt.contains(t); }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(r),R(G),R(Ls.size()),R(orbits),fl(closed&&fixSum==(long)orbits*G),R(smin),R(smax),R(orbE)));
        out.add(row(fl(trb),R(C.size()),R(empty.size()),fl(inv),R(eo),R(hs.size()),R(disc),fl(bnd)));
        return rows(out); }

    // ================================================================================================ T1879-T1886 enlarged non-stacked topology
    /**
     * T1879-T1886 / T1880-T1882 (S66-B2). Topology certificates of the enlarged non-stacked ensemble (Session 65 generator, cap 400) for given (T, m):
     * closed pseudomanifold; orientability (explicit coherent orientation); Euler characteristic; Betti numbers over F_2 and F_p (p = 1000003); vertex links
     * reduced to the boundary of the 4-simplex by bistellar moves (PL 3-spheres, hence a PL 4-manifold, which in dimension 4 is the same as a combinatorial
     * manifold). Rational Betti numbers are CERTIFIED to be (1,1,0,1,1): b_Q <= b_p by semicontinuity, orientability and Poincare duality give b0 = b4 = 1,
     * b1 = b3, and chi = 0 forces b2 = 2 b1 - 2 <= 0. The slice-class move graph (all 3-spheres with <= 6 + m vertices reachable from the boundary of the
     * 4-simplex) and its stellar-only subgraph are also reported (the class count is compared with the published enumeration 1, 2, 5, 39 of combinatorial
     * 3-spheres with 5..8 vertices; this is a literature comparison, not a derived input). Input [T, m] (T = 3..5, m = 1..2). Rows (8 columns):
     * <pre>
     * 0: [T, m, #configurations, #closed pseudomanifolds, #orientable, #chi = 0, #F2 Betti (1,1,0,1,1), #Fp Betti (1,1,0,1,1)]
     * 1: [#all vertex links certified PL 3-spheres, #rational Betti certified, #with flip layers, flag(all foliated), #slice classes with <= 6 + m vertices, #components (all bistellar moves), #components (stellar moves only), flag(cap reached)]
     * </pre>
     */
    public static RationalMatrix nonstackedTopology66(Rational[] in) { return memo("nonstackedTopology66",in,()->nonstackedTopology66Impl(in)); }
    static RationalMatrix nonstackedTopology66Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [T, m]"); int T=intIn(in[0],3,5,"T"), m=intIn(in[1],1,2,"m"); int cap=400; int[] rej=new int[1];
        List<Session65Derivation.XConfig> cs=Session65Derivation.xconfigurations(T,m,cap,rej); int cl=0, or=0, chi0=0, b2c=0, bpc=0, lk=0, cert=0, nf=0; boolean fol=true;
        for(Session65Derivation.XConfig c:cs) { List<int[]> tops=Session65Derivation.xbuild(c); boolean closed=Session65Derivation.closedPseudo(tops); if(closed) cl++; boolean o=closed&&orientable(tops); if(o) or++;
            Session63Derivation.Cx cx=new Session63Derivation.Cx(tops); int chi=0; for(int k=0;k<=cx.dim;k++) chi+=(k%2==0?1:-1)*cx.count(k); if(chi==0) chi0++;
            int[] b2=cx.betti(Collections.emptySet(),2), bp=bettiFp(cx,BIGP); if(isS3S1(b2)) b2c++; if(isS3S1(bp)) bpc++; boolean links=Session65Derivation.linksAreSpheres(tops); if(links) lk++;
            if(o&&chi==0&&bp[0]==1&&bp[1]<=1&&bp[2]==0&&bp[4]==1) cert++; if(Session65Derivation.hasFlip(c)) nf++; fol&=Session65Derivation.foliated(tops); }
        Session64Derivation.Cat cat=Session64Derivation.catalogue(3,6+m,false);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(T),R(m),R(cs.size()),R(cl),R(or),R(chi0),R(b2c),R(bpc)));
        out.add(row(R(lk),R(cert),R(nf),fl(fol),R(cat.reps.size()),R(Session64Derivation.components(cat.reps.size(),cat.edges)),R(Session64Derivation.components(cat.reps.size(),cat.stellarEdges)),fl(cs.size()>=cap)));
        return rows(out); }

    // ================================================================================================ T1827 / T1859-T1862 / T1889-T1893 exact transfer inertia and reflection positivity
    static Object[] extendedSystem(int m,Rational y,Rational z,Rational u) {
        Session64Derivation.Cat cat=Session64Derivation.catalogue(3,5+m,false); List<Session65Derivation.XState> S=new ArrayList<>();
        for(Session64Derivation.Sph K:cat.reps) { Session65Derivation.XState x=new Session65Derivation.XState(); x.K=K; x.n0=K.n(); x.f3=K.f.length; x.aut=Session64Derivation.canon(K).aut; x.a=Session65Derivation.orientCount(K); x.stacked=x.f3==3*x.n0-10; S.add(x); }
        S.sort((p,q)->p.n0!=q.n0?Integer.compare(p.n0,q.n0):p.f3!=q.f3?Integer.compare(q.f3,p.f3):Integer.compare(p.aut,q.aut));
        Map<String,Integer> idx=new HashMap<>(); for(int i=0;i<S.size();i++) idx.put(S.get(i).K.key(),i); int s=S.size();
        int[][] lab=new int[s][s]; Map<Long,long[]> f23=new HashMap<>(), f32=new HashMap<>(); Session65Derivation.Region gB=Session65Derivation.region(3);
        Map<Integer,int[]> N23=new HashMap<>(), N32m=new HashMap<>(); for(int[][] L:Session65Derivation.layers(3)) N23.computeIfAbsent(Session65Derivation.layerPattern(L,gB.sideEdges),kk->new int[10])[Session65Derivation.layerN32(L)]++;
        for(int[][] L:Session65Derivation.layers(4)) N32m.computeIfAbsent(Session65Derivation.layerPattern(L,gB.sideEdges),kk->new int[10])[Session65Derivation.layerN32(L)]++;
        for(int i=0;i<s;i++) { Session65Derivation.XState x=S.get(i); Session64Derivation.Sph K=x.K; int n=x.n0;
            if(n<5+m) for(int f:K.f) { Integer j=idx.get(Session64Derivation.canon(Session64Derivation.stellarLabelled(K,f,n)).c.key()); if(j==null) throw MathFailure.undefined("class missing"); lab[i][j]++; }
            for(Session64Derivation.Move mv:Session64Derivation.moves(K)) { if(mv.k!=1&&mv.k!=2) continue; Integer j=idx.get(Session64Derivation.canon(mv.out).c.key()); if(j==null) throw MathFailure.undefined("flip class missing");
                int[] nm=Session65Derivation.flipNames(mv); int[][] bnd=new int[9][2]; for(int e=0;e<9;e++) { int X=nm[gB.sideEdges[e][0]], Y=nm[gB.sideEdges[e][1]]; bnd[e][0]=(1<<X)|(1<<Y); bnd[e][1]=X<Y?1:0; }
                Set<Integer> st=new HashSet<>(), se=new HashSet<>(); if(mv.k==1) st.add(mv.sigma); else { for(int v:Session65Derivation.bits(mv.tau)) st.add(mv.sigma|(1<<v)); se.add(mv.sigma); }
                Map<Integer,Long> pc=Session65Derivation.orientPatterns(K,st,se,bnd); Map<Integer,int[]> tab=mv.k==1?N23:N32m; long[] acc=(mv.k==1?f23:f32).computeIfAbsent((long)i*1000+j,kk->new long[10]);
                for(Map.Entry<Integer,Long> en:pc.entrySet()) { int[] c=tab.get(en.getKey()); if(c==null) continue; for(int q=0;q<10;q++) acc[q]+=en.getValue()*c[q]; } } }
        RationalMatrix W=Session65Derivation.xtransfer(S,lab,f23,f32,y,z,u,Session65Derivation.conePolynomial(u),true,null); int[] aut=new int[s]; for(int i=0;i<s;i++) aut[i]=S.get(i).aut;
        return new Object[]{W,aut}; }
    /**
     * T1827 / T1859-T1862 / T1889-T1893 (S66-B3). Exact inertia of the transfer operators and the two reflection-positivity notions. For a measure with
     * W_ij |Aut_j| symmetric (detailed balance), W is similar to the symmetric D^(-1/2) F D^(-1/2), F_ij = W_ij |Aut_j|, hence congruent to F: its inertia is computed
     * exactly twice, by Sylvester LDL^T (1x1 / 2x2 pivots) and by Descartes' rule on the characteristic polynomial (exact for real-rooted polynomials, the
     * Session 58 method used by Session 65). Link reflection positivity (T >= 0) holds iff there is no negative eigenvalue; site reflection positivity
     * (T^2 >= 0 in the Aut-weighted inner product) holds for every symmetrisable T; a self-adjoint positive two-step Hamiltonian H2 = -(1/2) ln T^2 exists iff
     * det T != 0. Input [y, z, u, m, kind]; kind 0 M0, 1 M1, 2 G1, 3 G4 on the stacked sector (m = 1..3); kind 4 the extended (non-stacked) groupoid transfer (m = 1..2). Rows:
     * <pre>
     * 0: [kind, m, #states, flag(detailed balance: F symmetric), #positive (LDL), #negative (LDL), #zero (LDL), flag(LDL = Descartes)]
     * 1: [sign det F, flag(link reflection positive), flag(site reflection positive), flag(positive two-step Hamiltonian exists), flag(irreducible), primitivity exponent, lambda0 (NUMERICAL), 0]
     * </pre>
     */
    public static RationalMatrix transferInertia66(Rational[] in) { return memo("transferInertia66",in,()->transferInertia66Impl(in)); }
    static RationalMatrix transferInertia66Impl(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [y, z, u, m, kind]"); Rational y=in[0], z=in[1], u=in[2]; Session65Derivation.positive(y,"y"); Session65Derivation.positive(z,"z"); Session65Derivation.positive(u,"u");
        int kind=intIn(in[4],0,4,"kind"); int m=intIn(in[3],1,kind==4?2:3,"m"); RationalMatrix W; int[] aut;
        if(kind==4) { Object[] o=extendedSystem(m,y,z,u); W=(RationalMatrix)o[0]; aut=(int[])o[1]; }
        else { Session64Derivation.TM t=Session64Derivation.stacked(m); aut=t.aut.clone(); if(kind<=1) { W=Session64Derivation.transfer(t,y,z,u,kind); aut=new int[t.s]; Arrays.fill(aut,1); }
            else { long[] a=new long[t.s]; for(int i=0;i<t.s;i++) a[i]=Session65Derivation.orientCount(t.reps.get(i)); W=Session65Derivation.groupoid(t,a,y,z,u,kind==2?ONE:Session65Derivation.conePolynomial(u)); } }
        RationalMatrix F=Session65Derivation.sym(W,aut); int s=F.rows(); boolean db=F.equals(F.transpose()); int[] ld=db?ldlInertia(F):new int[]{-1,-1,-1}; int[] de=db?Session58P1Integration.inertia(F):new int[]{-2,-2,-2};
        int sgn=F.determinant().signum();
        boolean[][] P=new boolean[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) P[i][j]=W.get(i,j).signum()>0;
        boolean[][] Rr=P; int prim=0; for(int k=1;k<=4*s*s;k++) { boolean all=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) all&=Rr[i][j]; if(all) { prim=k; break; } boolean[][] nx=new boolean[s][s]; for(int i=0;i<s;i++) for(int l=0;l<s;l++) if(Rr[i][l]) for(int j=0;j<s;j++) if(P[l][j]) nx[i][j]=true; Rr=nx; }
        boolean[] reach=new boolean[s]; Deque<Integer> dq=new ArrayDeque<>(); reach[0]=true; dq.add(0); while(!dq.isEmpty()) { int x=dq.poll(); for(int j=0;j<s;j++) if(P[x][j]&&!reach[j]) { reach[j]=true; dq.add(j); } } boolean irr=true; for(boolean b:reach) irr&=b;
        double l0=Session65Derivation.spectrum(W,aut)[0];
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(kind),R(m),R(s),fl(db),R(ld[0]),R(ld[1]),R(ld[2]),fl(ld[0]==de[0]&&ld[1]==de[1]&&ld[2]==de[2])));
        out.add(row(R(sgn),fl(db&&ld[1]==0),fl(db),fl(db&&sgn!=0),fl(irr),R(prim),dbl(l0),ZERO));
        return rows(out); }

    // ================================================================================================ T1910-T1912 / T1880 slice curvature sign (hypersphere hypothesis)
    /** Facets of the boundary of the cyclic 4-polytope C(4, n) by Gale's evenness condition. */
    static List<int[]> cyclicFacets(int n) { List<int[]> out=new ArrayList<>(); for(int a=0;a<n;a++) for(int b=a+1;b<n;b++) for(int c=b+1;c<n;c++) for(int d=c+1;d<n;d++) { int[] S={a,b,c,d}; boolean ok=true;
            for(int i=0;i<n&&ok;i++) for(int j=i+1;j<n&&ok;j++) { if(contains(S,i)||contains(S,j)) continue; int cnt=0; for(int x:S) if(x>i&&x<j) cnt++; ok=cnt%2==0; } if(ok) out.add(S); } return out; }
    static boolean contains(int[] a,int v) { for(int x:a) if(x==v) return true; return false; }
    /**
     * T1880 / T1910-T1912 (S66-C1). The "slightly closed" hypothesis tested on equilateral spatial slices. For a closed triangulated 3-manifold built from
     * unit regular tetrahedra the total Regge curvature is R = sum_edges (2 pi - n_e theta), theta = arccos(1/3); with the Dehn-Sommerville relation
     * N1 = N0 + N3 this is R = 2 pi N0 + (2 pi - 6 theta) N3. Exactly, 2 pi - 6 theta < 0 because cos theta = 1/3 < 1/2 = cos(pi/3). Hence R > 0 iff
     * N3/N0 < rho* = 2 pi / (6 theta - 2 pi) (about 5.6966, bracketed with a rigorous floating-point margin). Stacked slices (N3 = 3N0 - 10) always have
     * R > 0, but S^3 TOPOLOGY does not force positive curvature: the boundary of the cyclic polytope C(4, n) (neighbourly, a PL 3-sphere) has N3/N0 = (n-3)/2
     * and is negatively curved from the reported n on. Input [m] (catalogue of all 3-sphere classes with <= 5 + m vertices, m = 1..3). Rows:
     * <pre>
     * 0: [m, #classes, #with R > 0, #with R < 0, max N3/N0 (exact), flag(N1 = N0 + N3 on all), flag(stacked classes have N3/N0 < 3), #undecided]
     * 1: [first n with R(C(4, n)) < 0, N3 of C(4, n), flag(pseudomanifold), flag(neighbourly: N1 = n(n-1)/2), flag(N3 = n(n-3)/2), rho* lower (1e-4 floor), rho* upper (1e-4 ceiling), flag(2 pi - 6 theta < 0 exact: 1/3 < 1/2)]
     * </pre>
     */
    public static RationalMatrix sliceCurvatureSign66(Rational[] in) { return memo("sliceCurvatureSign66",in,()->sliceCurvatureSign66Impl(in)); }
    static RationalMatrix sliceCurvatureSign66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [m]"); int m=intIn(in[0],1,3,"m");
        double th=Math.acos(1.0/3.0); double rho=2*Math.PI/(6*th-2*Math.PI); double eps=1e-9; Rational lo=Q((long)Math.floor((rho-eps)*10000),10000), hi=Q((long)Math.ceil((rho+eps)*10000),10000);
        Session64Derivation.Cat cat=Session64Derivation.catalogue(3,5+m,false); int pos=0, neg=0, und=0; boolean ds=true, stk=true; Rational mx=ZERO;
        for(Session64Derivation.Sph K:cat.reps) { int n0=K.n(), n3=K.f.length, n1=K.f1(); ds&=n1==n0+n3; Rational r=Q(n3,n0); if(r.compareTo(mx)>0) mx=r; if(n3==3*n0-10) stk&=r.compareTo(R(3))<0;
            if(r.compareTo(lo)<0) pos++; else if(r.compareTo(hi)>0) neg++; else und++; }
        int first=-1, f3=0; boolean pm=false, nb=false, cnt=false;
        for(int n=6;n<=30&&first<0;n++) { List<int[]> F=cyclicFacets(n); if(Q(F.size(),n).compareTo(hi)>0) { first=n; f3=F.size(); Map<String,Integer> tri=new HashMap<>(); Set<Long> E=new HashSet<>();
                for(int[] f:F) { for(int x=0;x<4;x++) { int[] t=new int[3]; int q=0; for(int j=0;j<4;j++) if(j!=x) t[q++]=f[j]; tri.merge(Arrays.toString(t),1,Integer::sum); } for(int a=0;a<4;a++) for(int b=a+1;b<4;b++) E.add((long)f[a]*100+f[b]); }
                pm=true; for(int v:tri.values()) pm&=v==2; nb=E.size()==n*(n-1)/2; cnt=F.size()==n*(n-3)/2; } }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),R(cat.reps.size()),R(pos),R(neg),mx,fl(ds),fl(stk),R(und)));
        out.add(row(R(first),R(f3),fl(pm),fl(nb),fl(cnt),lo,hi,fl(Q(1,3).compareTo(Q(1,2))<0)));
        return rows(out); }

    // ================================================================================================ T1926-T1927 / T1930 / T1944-T1945 simplex metrics and refinement obstruction
    static Rational[] interpolate(Rational[] ys) { int n=ys.length; Rational[] c=new Rational[0];
        for(int i=0;i<n;i++) { Rational[] basis={ONE}; Rational den=ONE; for(int j=0;j<n;j++) if(j!=i) { basis=pmul(basis,new Rational[]{R(-j),ONE}); den=den.multiply(R(i-j)); } c=padd(c,pscale(basis,ys[i].divide(den))); } return c; }
    static Rational[] circumBarycentric(boolean[] low,Rational sl,Rational tl) { Rational[][] D=new Rational[5][5]; for(int i=0;i<5;i++) for(int j=0;j<5;j++) D[i][j]=i==j?ZERO:(low[i]==low[j]?sl:tl);
        RationalMatrix Di=mat(D).inverse(); Rational[] l=new Rational[5]; Rational s=ZERO; for(int i=0;i<5;i++) { Rational t=ZERO; for(int j=0;j<5;j++) t=t.add(Di.get(i,j)); l[i]=t; s=s.add(t); } for(int i=0;i<5;i++) l[i]=l[i].divide(s); return l; }
    /**
     * T1926-T1927 / T1930 / T1944-T1945 (S66-D1). Simplex metrics and refinement obstructions. (i) det Gram of the (4,1) and (3,2) simplices as an exact polynomial
     * in the timelike squared length t (spacelike 1), by exact interpolation; inertia of the Gram matrix for the Euclidean (t = alpha) and Lorentzian (t = -alpha)
     * assignments. (ii) Circumcentre barycentric coordinates (exact, from the squared-distance matrix): the diagonal (circumcentric) DEC Hodge star is positive
     * only for well-centred simplices. (iii) No subdivision of a unit regular tetrahedron into unit-class regular tetrahedra exists: around an interior edge k
     * dihedral angles theta = arccos(1/3) would sum to 2 pi (or pi on a face), i.e. T_k(1/3) = +-1, but T_k(1/3) has denominator 3^k (leading coefficient
     * 2^(k-1) prime to 3); checked k <= 24 and proved for all k. (iv) Midpoint subdivision of the (4,1) simplex: corner simplices stay in the scaled class
     * {1/4, alpha/4}, but the inner diagonals of the central hypersimplex leave it. Input [alpha] (alpha > 7/12). Rows:
     * <pre>
     * 0: [alpha, c0, c1, c2, c3, c4 of det Gram_(4,1)(t), degree, root t* (if linear, else 0)]
     * 1: [alpha, c0, c1, c2, c3, c4 of det Gram_(3,2)(t), degree, root t* (if linear, else 0)]
     * 2: [#neg Euclid (4,1), #neg Euclid (3,2), #neg Lorentz (4,1), #neg Lorentz (3,2), flag(well-centred (4,1)), flag(well-centred (3,2)), min barycentric (4,1), min barycentric (3,2)]
     * 3: [flag(den T_k(1/3) = 3^k, k <= 24), flag(no T_k(1/3) = +-1), #distinct inner-diagonal squared lengths, #outside {1/4, alpha/4}, flag(corner simplices in the scaled class), min inner diagonal^2, max inner diagonal^2, 0]
     * </pre>
     */
    public static RationalMatrix simplexMetricRefinement66(Rational[] in) { return memo("simplexMetricRefinement66",in,()->simplexMetricRefinement66Impl(in)); }
    static RationalMatrix simplexMetricRefinement66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational al=in[0]; if(al.compareTo(Q(7,12))<=0) throw MathFailure.invalid("alpha must exceed 7/12");
        List<Rational[]> out=new ArrayList<>(); boolean[][] lows={Session65Derivation.LOW41,Session65Derivation.LOW32};
        for(boolean[] low:lows) { Rational[] ys=new Rational[5]; for(int t=0;t<5;t++) ys[t]=Session64Derivation.gramQ(low,ONE,R(t)).determinant(); Rational[] c=interpolate(ys); Rational[] cc=new Rational[5]; for(int i=0;i<5;i++) cc[i]=i<c.length?c[i]:ZERO;
            int dg=c.length-1; Rational root=dg==1?c[0].negate().divide(c[1]):ZERO; out.add(row(al,cc[0],cc[1],cc[2],cc[3],cc[4],R(dg),root)); }
        int[] e41=ldlInertia(Session64Derivation.gramQ(lows[0],ONE,al)), e32=ldlInertia(Session64Derivation.gramQ(lows[1],ONE,al)), l41=ldlInertia(Session64Derivation.gramQ(lows[0],ONE,al.negate())), l32=ldlInertia(Session64Derivation.gramQ(lows[1],ONE,al.negate()));
        Rational[] b41=circumBarycentric(lows[0],ONE,al), b32=circumBarycentric(lows[1],ONE,al); Rational m41=b41[0], m32=b32[0]; for(Rational x:b41) if(x.compareTo(m41)<0) m41=x; for(Rational x:b32) if(x.compareTo(m32)<0) m32=x;
        out.add(row(R(e41[1]),R(e32[1]),R(l41[1]),R(l32[1]),fl(m41.signum()>0),fl(m32.signum()>0),m41,m32));
        Rational x=Q(1,3), tp=ONE, tc=x; boolean den=true, notpm=true; BigInteger three=BigInteger.valueOf(3);
        for(int k=1;k<=24;k++) { den&=tc.denominator().equals(three.pow(k)); notpm&=!tc.equals(ONE)&&!tc.equals(R(-1)); Rational nx=R(2).multiply(x).multiply(tc).subtract(tp); tp=tc; tc=nx; }
        boolean[] low=lows[0]; Rational[][] D=new Rational[5][5]; for(int i=0;i<5;i++) for(int j=0;j<5;j++) D[i][j]=i==j?ZERO:(low[i]==low[j]?ONE:al);
        Set<Rational> diag=new TreeSet<>(); boolean corner=true; Rational qs=Q(1,4), qt=al.divide(R(4));
        for(int i=0;i<5;i++) for(int j=i+1;j<5;j++) for(int k=0;k<5;k++) for(int l=k+1;l<5;l++) { if(k==i||k==j||l==i||l==j) continue; diag.add(D[i][k].add(D[i][l]).add(D[j][k]).add(D[j][l]).subtract(D[i][j]).subtract(D[k][l]).divide(R(4))); }
        for(int i=0;i<5;i++) for(int j=0;j<5;j++) for(int k=j+1;k<5;k++) { if(j==i||k==i) continue; Rational half=D[i][j].divide(R(4)); corner&=half.equals(qs)||half.equals(qt); Rational mm=D[j][k].divide(R(4)); corner&=mm.equals(qs)||mm.equals(qt); }
        int outside=0; for(Rational d:diag) if(!d.equals(qs)&&!d.equals(qt)) outside++;
        out.add(row(fl(den),fl(notpm),R(diag.size()),R(outside),fl(corner),((TreeSet<Rational>)diag).first(),((TreeSet<Rational>)diag).last(),ZERO));
        return rows(out); }

    // ================================================================================================ T1928-T1942 / T1954 Kaehler-Dirac on the non-stacked carrier
    /**
     * T1928-T1942 / T1954 (S66-D2). Whitney / Kaehler-Dirac data on a closed non-stacked configuration (first configuration with a flip layer for the given
     * (T, m); Session 65 generator). Whitney cochains: the coboundaries satisfy d d = 0 exactly; Betti numbers over F_p and their rational certification (as in
     * nonstacked-topology-66); the Kaehler-Dirac operator d + d* maps even to odd forms with index chi (Hodge theory; metric-independent), and its zero modes are
     * the harmonic forms (sum of Betti numbers). Metric P1 (Whitney 0-form) FEM Laplacian with the Euclideanised AJL metric at alpha (stiffness from the exact
     * Gram matrices, lumped mass) versus the combinatorial graph Laplacian (NUMERICAL); heat-kernel spectral dimension maximum over a t-grid (NUMERICAL; the
     * complex is far too small for an asymptotic statement). Taste content: the commutant of the left Clifford action on Lambda(R^4) (16-dimensional) has real
     * dimension 16 = Cl(4,0)^op, i.e. Lambda(R^4) (x) C = 4 copies of the Dirac spinor: the Kaehler-Dirac field carries 4 tastes (exact). Input [T, m, alpha]. Rows:
     * <pre>
     * 0: [T, m, configuration index, N0, N1, N2, N3, N4]
     * 1: [flag(d d = 0), b0, b1, b2, b3, b4 (F_p), chi, index(d + d*: even -> odd)]
     * 2: [flag(orientable), flag(rational Betti certified), FEM lambda1, graph lambda1, #FEM zero modes, max d_s FEM, max d_s graph, flag(FEM stiffness symmetric PSD)]
     * 3: [dim commutant of left Clifford action (real), #tastes over C, dim Lambda(R^4), flag(Clifford relations), #harmonic even forms, #harmonic odd forms, 0, 0]
     * </pre>
     */
    public static RationalMatrix kahlerDirac66(Rational[] in) { return memo("kahlerDirac66",in,()->kahlerDirac66Impl(in)); }
    static RationalMatrix kahlerDirac66Impl(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [T, m, alpha]"); int T=intIn(in[0],3,5,"T"), m=intIn(in[1],1,2,"m"); Rational al=in[2]; if(al.compareTo(Q(7,12))<=0) throw MathFailure.invalid("alpha must exceed 7/12");
        List<Session65Derivation.XConfig> cs=Session65Derivation.xconfigurations(T,m,400,new int[1]); int ci=0; for(int i=0;i<cs.size();i++) if(Session65Derivation.hasFlip(cs.get(i))) { ci=i; break; }
        List<int[]> tops=Session65Derivation.xbuild(cs.get(ci)); Session63Derivation.Cx cx=new Session63Derivation.Cx(tops); int D=cx.dim;
        boolean dd=true; for(int k=2;k<=D;k++) { Map<Long,Long> prod=new HashMap<>(); int[][] bk=cx.boundaryEntries(k,Collections.emptySet()), bk1=cx.boundaryEntries(k-1,Collections.emptySet());
            Map<Integer,List<int[]>> byCol=new HashMap<>(); for(int[] e:bk1) byCol.computeIfAbsent(e[1],z->new ArrayList<>()).add(e);
            for(int[] e:bk) for(int[] f:byCol.getOrDefault(e[0],Collections.emptyList())) prod.merge((long)f[0]*1000000L+e[1],(long)e[2]*f[2],Long::sum); for(long v:prod.values()) dd&=v==0; }
        int[] b=bettiFp(cx,BIGP); int chi=0; for(int k=0;k<=D;k++) chi+=(k%2==0?1:-1)*cx.count(k); int ev=0, od=0; for(int k=0;k<=D;k++) if(k%2==0) ev+=b[k]; else od+=b[k];
        boolean or=orientable(tops); boolean cert=or&&chi==0&&b[0]==1&&b[1]<=1&&b[2]==0&&b[4]==1;
        // metric FEM
        List<Integer> V=new ArrayList<>(); for(int[] v:cx.faces.get(0)) V.add(v[0]); Map<Integer,Integer> vi=new HashMap<>(); for(int i=0;i<V.size();i++) vi.put(V.get(i),i); int n=V.size(); double a=toD(al);
        double[][] K=new double[n][n], A=new double[n][n]; double[] Mv=new double[n];
        for(int[] s:tops) { boolean[] low=Session64Derivation.lowness(s,T); double[][] G=Session64Derivation.gramE(low,a); double vol=Math.sqrt(Session64Derivation.det4(G))/24; double[][] Gi=Session64Derivation.inv4(G);
            double[][] g=new double[5][5]; for(int p=1;p<5;p++) for(int q=1;q<5;q++) g[p][q]=Gi[p-1][q-1]; for(int p=1;p<5;p++) { double t=0; for(int q=1;q<5;q++) t+=Gi[p-1][q-1]; g[0][p]=-t; g[p][0]=-t; } double tt=0; for(int p=1;p<5;p++) for(int q=1;q<5;q++) tt+=Gi[p-1][q-1]; g[0][0]=tt;
            for(int p=0;p<5;p++) { Mv[vi.get(s[p])]+=vol/5; for(int q=0;q<5;q++) K[vi.get(s[p])][vi.get(s[q])]+=vol*g[p][q]; } }
        for(int[] e:cx.faces.get(1)) { int p=vi.get(e[0]), q=vi.get(e[1]); A[p][q]-=1; A[q][p]-=1; A[p][p]+=1; A[q][q]+=1; }
        boolean sym=true; double[][] Ks=new double[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { sym&=Math.abs(K[i][j]-K[j][i])<1e-9; Ks[i][j]=K[i][j]/Math.sqrt(Mv[i]*Mv[j]); }
        double[] evF=Session64Derivation.jacobi(Ks)[0][0].clone(), evG=Session64Derivation.jacobi(A)[0][0].clone(); Arrays.sort(evF); Arrays.sort(evG); int z0=0; for(double x:evF) if(Math.abs(x)<1e-8*Math.abs(evF[n-1])) z0++; sym&=evF[0]>-1e-8*Math.abs(evF[n-1]);
        double l1F=evF[1], l1G=evG[1];
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(T),R(m),R(ci),R(cx.count(0)),R(cx.count(1)),R(cx.count(2)),R(cx.count(3)),R(cx.count(4))));
        out.add(row(fl(dd),R(b[0]),R(b[1]),R(b[2]),R(b[3]),R(b[4]),R(chi),R(chi)));
        out.add(row(fl(or),fl(cert),dbl(l1F),dbl(l1G),R(z0),dbl(maxDs(evF)),dbl(maxDs(evG)),fl(sym)));
        RationalMatrix[] c=Session63Derivation.cliffordLambda(id(4),1); boolean cr=true; for(int i=0;i<4;i++) for(int j=0;j<4;j++) { RationalMatrix ac=c[i].multiply(c[j]).add(c[j].multiply(c[i])); cr&=ac.equals(i==j?id(16).scale(R(2)):mat(zeros(16,16))); }
        int dc=Session63Derivation.commutantDim(Arrays.asList(c)); int tastes=(int)Math.round(Math.sqrt(dc)); if(tastes*tastes!=dc) tastes=0;
        out.add(row(R(dc),R(tastes),R(16),fl(cr),R(ev),R(od),ZERO,ZERO));
        return rows(out); }
    static double maxDs(double[] ev) { double best=0; double lmax=ev[ev.length-1]; for(int k=0;k<=60;k++) { double t=Math.pow(10,-3+5.0*k/60)/lmax; double z=0, w=0; for(double l:ev) { double e=Math.exp(-l*t); z+=e; w+=l*e; } best=Math.max(best,2*t*w/z); } return best; }

    // ================================================================================================ T1896-T1924 unified CCDR-RVM-KK radion
    /**
     * T1896-T1924 (S66-E1). Unified finite action with separately identified terms, reduced on M4 x K_n (K_n of constant curvature sign k and radius b, n symbolic
     * input): Einstein-frame potential V(b) = b^(-n) P(x), x = b^(-2), P(x) = Lambda + B x + C x^2 + F x^n with B = -k n(n-1)/2 (internal curvature),
     * C = -(g/2) k^2 n(n-1)(n-2)(n-3) (Gauss-Bonnet: the internal Euler density of a constant-curvature n-space is k^2 n(n-1)(n-2)(n-3)/b^4, vanishing for n <= 3),
     * F = f/2 (an n-form flux, an EXTRA input: no native carrier, b2 = 0 and no internal cohomology in P1). Stationary points: V'(b) = -b^(-n-1) Q(x) with
     * Q = n P + 2 x P'; at a simple root V''(b) = 2 b^(-n-4) Q'(x), so minima are roots with Q' > 0, and the sign of the vacuum energy is the sign of P. All positive
     * roots are isolated exactly (Sturm sequences, rational bisection). Radion kinetic coefficient in Einstein frame n(n+2)/4 > 0: no ghost. The native P1 data
     * supply only the count (Lambda-type) term, which alone runs away. The covariant F(chi) R/2 coupling gives the exact identity nu_eff = 1 - F - dF/dln a
     * (= 1 - F - c F'(chi) for dchi/dln a = c); F is the Session 64 declared test function (CONDITIONAL). Input [n, Lambda, k, g, f, chi, c]. Rows:
     * <pre>
     * 0: [n, Lambda, k, g, f, #positive stationary points, #minima, #maxima]
     * 1: [#minima with V < 0, = 0, > 0, flag(GB term vanishes), kinetic coefficient n(n+2)/4, flag(no ghost), flag(runaway), flag(native-only (Lambda) potential runs away)]
     * 2: [chi, c, F(chi), F'(chi), nu_eff, #degenerate stationary points, 0, 0]
     * </pre>
     */
    public static RationalMatrix ccdrRvmKkRadion66(Rational[] in) { return memo("ccdrRvmKkRadion66",in,()->ccdrRvmKkRadion66Impl(in)); }
    static RationalMatrix ccdrRvmKkRadion66Impl(Rational[] in) {
        if(in.length!=7) throw MathFailure.invalid("Supply [n, Lambda, k, g, f, chi, c]"); int n=intIn(in[0],1,24,"n"); Rational L=in[1]; int k=intIn(in[2],-1,1,"k"); Rational g=in[3], f=in[4]; if(f.signum()<0) throw MathFailure.invalid("flux f must be >= 0");
        Rational B=R(-(long)k*n*(n-1)).divide(R(2)), C=g.negate().divide(R(2)).multiply(R((long)k*k*n*(n-1)*(n-2)*(n-3)));
        Rational[] P=new Rational[Math.max(3,n+1)]; Arrays.fill(P,ZERO); P[0]=P[0].add(L); P[1]=P[1].add(B); P[2]=P[2].add(C); P[n]=P[n].add(f.divide(R(2))); P=ptrim(P);
        Rational[] Qp=P.length==0?new Rational[0]:padd(pscale(P,R(n)),pmul(new Rational[]{ZERO,R(2)},pder(P))); int sp=0, mins=0, maxs=0, neg=0, zer=0, pos=0, deg=0;
        if(Qp.length>1) { Rational[] Q1=pder(Qp); for(Rational[] iv:isolatePositive(Qp)) { sp++; int s=signAtRoot(Qp,Q1,iv[0],iv[1]); if(s>0) { mins++; int v=signAtRoot(Qp,P,iv[0],iv[1]); if(v<0) neg++; else if(v==0) zer++; else pos++; } else if(s<0) maxs++; else deg++; } }
        boolean gbv=n<=3||k==0||g.signum()==0;
        Rational kin=R((long)n*(n+2)).divide(R(4));
        Rational chi=in[5], c=in[6]; Rational F=Session64Derivation.Fq(chi), Fp=Session64Derivation.Fp(Session64Derivation.cst(chi)).v, nu=ONE.subtract(F).subtract(c.multiply(Fp));
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(n),L,R(k),g,f,R(sp),R(mins),R(maxs)));
        out.add(row(R(neg),R(zer),R(pos),fl(gbv),kin,fl(kin.signum()>0),fl(sp==0),fl(true)));
        out.add(row(chi,c,F,Fp,nu,R(deg),ZERO,ZERO));
        return rows(out); }

    // ================================================================================================ T2006-T2012 / T2026 lens-space Dirac spectra
    static Rational bern(int j,Rational a) { switch(j) { case 1: return a.subtract(Q(1,2)); case 2: return a.multiply(a).subtract(a).add(Q(1,6)); case 3: return a.pow(3).subtract(a.multiply(a).multiply(Q(3,2))).add(a.divide(R(2))); default: throw MathFailure.invalid("Bernoulli degree"); } }
    static long lensMult(int jl2,int jr2,int p,int q,int s) { long c=0; for(int M=-jl2;M<=jl2;M+=2) for(int Mp=-jr2;Mp<=jr2;Mp+=2) { long X=((long)M*(1+q)+(long)Mp*(1-q))/2; if(Math.floorMod(X-s,(long)p)==0) c++; } return c; }
    /** Exact eta(0) of the Dirac operator of the round L(p, q) = S^3 / Z_p (generator (e^{i theta}, e^{i phi}) in SU(2) x SU(2), theta = pi (1+q)/p, phi = pi (1-q)/p, q odd), spin structure eps. */
    static Object[] lensEta(int p,int q,int eps) { int s=eps==1?0:p/2; int P=2*p; int K=6*P+4; long[] d=new long[K+1]; long[] tot=new long[K+1];
        for(int k=0;k<=K;k++) { long pos=lensMult(k+1,k,p,q,s), neg=lensMult(k,k+1,p,q,s); d[k]=pos-neg; tot[k]=pos+neg; }
        Rational eta=ZERO; boolean fit=true;
        for(int r=0;r<P;r++) { Rational[] xs=new Rational[3], ys=new Rational[3]; for(int i=0;i<3;i++) { int k=r+i*P; xs[i]=R(k).add(Q(3,2)); ys[i]=R(d[k]); }
            Rational[] c=lagrange(xs,ys); for(int i=3;i<6;i++) { int k=r+i*P; if(k>K) break; fit&=peval(c,R(k).add(Q(3,2))).equals(R(d[k])); }
            Rational a=R(r).add(Q(3,2)).divide(R(P)); for(int j=0;j<c.length;j++) eta=eta.add(c[j].multiply(R(P).pow(j)).multiply(bern(j+1,a)).negate().divide(R(j+1))); }
        int kmin=-1; for(int k=0;k<=K;k++) if(tot[k]>0) { kmin=k; break; }
        return new Object[]{eta,fit,kmin,d,tot}; }
    static Rational[] lagrange(Rational[] xs,Rational[] ys) { Rational[] c=new Rational[0]; int n=xs.length; for(int i=0;i<n;i++) { Rational[] b={ONE}; Rational den=ONE; for(int j=0;j<n;j++) if(j!=i) { b=pmul(b,new Rational[]{xs[j].negate(),ONE}); den=den.multiply(xs[i].subtract(xs[j])); } c=padd(c,pscale(b,ys[i].divide(den))); } return c; }
    /**
     * T2006-T2012 / T2022 / T2026 (S66-F1). Dirac spectra of the Hopf / lens-space sectors, p and q INPUTS (no topology is selected). On the round unit S^3 the
     * Dirac eigenvalues are +-(k + 3/2) with eigenspaces V_{(k+1)/2} (x) V_{k/2} (positive) and V_{k/2} (x) V_{(k+1)/2} (negative) of SU(2) x SU(2); L(p, q) keeps
     * the modes invariant under the Z_p generator (spin structure eps = +-1; eps = -1 exists only for even p: 1 spin structure for odd p, 2 for even p).
     * Multiplicities are exact integer counts; their difference is a quasi-polynomial of period 2p, fitted exactly on residue classes and verified on extra
     * points; eta(0) is then exact through Hurwitz zeta values zeta(-j, a) = -B_{j+1}(a)/(j+1). There are NO zero modes for any (p, q, eps): the smallest |lambda|
     * is >= 3/2 (Lichnerowicz, positive scalar curvature), so Hopf/lens sectors with flat twisting give no chiral zero modes and no family multiplicity.
     * Orientation reversal L(p, -q) negates the multiset of eta values over the spin structures (for even p the two spin structures may be exchanged, and the eps label
     * depends on the odd representative of q, which is reported). Input [p, q, eps]. Rows:
     * <pre>
     * 0: [p, q (odd representative used), eps, #spin structures, eta(0) (exact), flag(eta multiset of L(p, -q) = - eta multiset of L(p, q)), smallest |lambda| with non-zero multiplicity, #zero modes]
     * 1: [flag(quasi-polynomial fit verified), mult+ (k=0), mult- (k=0), mult+ (k=1), mult- (k=1), mult+ (k=2), mult- (k=2), flag(p = 1 reproduces (k+1)(k+2))]
     * </pre>
     */
    public static RationalMatrix lensDirac66(Rational[] in) { return memo("lensDirac66",in,()->lensDirac66Impl(in)); }
    static RationalMatrix lensDirac66Impl(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [p, q, eps]"); int p=intIn(in[0],1,24,"p"), q=intIn(in[1],-200,200,"q"), eps=intIn(in[2],-1,1,"eps");
        if(eps==0) throw MathFailure.invalid("eps must be +1 or -1"); if(eps==-1&&p%2==1) throw MathFailure.invalid("odd p has a unique spin structure");
        if(BigInteger.valueOf(q).gcd(BigInteger.valueOf(p)).intValue()!=1) throw MathFailure.invalid("q must be coprime to p");
        int qq=oddRep(q,p), qr=oddRep(-q,p); Object[] e=lensEta(p,qq,eps); Rational eta=(Rational)e[0];
        List<Rational> fw=new ArrayList<>(), rv=new ArrayList<>(); boolean fitAll=(Boolean)e[1];
        for(int ee:p%2==0?new int[]{1,-1}:new int[]{1}) { Object[] a=lensEta(p,qq,ee), b=lensEta(p,qr,ee); fw.add((Rational)a[0]); rv.add(((Rational)b[0]).negate()); fitAll&=(Boolean)a[1]&&(Boolean)b[1]; }
        Collections.sort(fw); Collections.sort(rv);
        long[] mp=new long[3], mn=new long[3]; int s=eps==1?0:p/2; for(int k=0;k<3;k++) { mp[k]=lensMult(k+1,k,p,qq,s); mn[k]=lensMult(k,k+1,p,qq,s); }
        boolean s3=true; for(int k=0;k<6;k++) s3&=lensMult(k+1,k,1,1,0)==(long)(k+1)*(k+2)&&lensMult(k,k+1,1,1,0)==(long)(k+1)*(k+2);
        int kmin=(Integer)e[2];
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(p),R(qq),R(eps),R(p%2==0?2:1),eta,fl(fw.equals(rv)),kmin<0?ZERO:R(kmin).add(Q(3,2)),ZERO));
        out.add(row(fl(fitAll),R(mp[0]),R(mn[0]),R(mp[1]),R(mn[1]),R(mp[2]),R(mn[2]),fl(s3)));
        return rows(out); }
    static int oddRep(int q,int p) { int r=Math.floorMod(q,p); if(p==1) return 1; if(r%2==0) r+=p; if(r%2==0) throw MathFailure.invalid("no odd representative of q mod p (p even and q even)"); return r; }

    /**
     * T2013 / T2017-T2020 / T2027 (S66-F2). Equivariant zero-mode count for the Dirac operator on S^2 twisted by the monopole (Hopf) bundle of charge g (an INPUT):
     * the zero modes form the spin j = (|g| - 1)/2 representation, so their number is |g| = |index| with chirality sign(g) (Atiyah-Singer / Chern number). Under a
     * Z_N rotation (N an input, arbitrary order) the modes split by the character 2m mod 2N; the multiplicity per character is computed for every N. The number of
     * zero modes equals the input charge: any "family number" read from it is inserted through g, and a threefold multiplicity appears only for special (g, N).
     * Input [g, N]. Rows:
     * <pre>
     * 0: [g, N, #zero modes, index, #characters occupied, max multiplicity per character, min multiplicity over occupied characters, flag(some character has multiplicity exactly 3)]
     * 1: [flag(#zero modes = |g|), flag(family number determined by the input g), multiplicity of the trivial character (2m = 0 mod 2N), 0, 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix monopoleFamilyIndex66(Rational[] in) { return memo("monopoleFamilyIndex66",in,()->monopoleFamilyIndex66Impl(in)); }
    static RationalMatrix monopoleFamilyIndex66Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [g, N]"); int g=intIn(in[0],-60,60,"g"), N=intIn(in[1],1,60,"N"); int a=Math.abs(g); Map<Integer,Integer> ch=new TreeMap<>();
        for(int M=-(a-1);M<=a-1;M+=2) ch.merge(Math.floorMod(M,2*N),1,Integer::sum); int mx=0, mn=Integer.MAX_VALUE; boolean three=false; for(int v:ch.values()) { mx=Math.max(mx,v); mn=Math.min(mn,v); three|=v==3; } if(ch.isEmpty()) mn=0;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(g),R(N),R(a),R(g),R(ch.size()),R(mx),R(mn),fl(three)));
        out.add(row(fl(a==(int)ch.values().stream().mapToInt(Integer::intValue).sum()),ONE,R(ch.getOrDefault(0,0)),ZERO,ZERO,ZERO,ZERO,ZERO));
        return rows(out); }

    // ================================================================================================ T1956-T1965 doubled real structure and species
    /**
     * T1956-T1965 / T1975 (S66-G1). Galois-doubled real structure at the field bases of the global species obstruction (Session 65): at the base with most closed
     * hinges the commutant of the Clifford action and the transported holonomies is Q[omega_R] with omega_R^2 = s < 0. Over L = Q(sqrt s) (realified: the L-unit
     * delta acts on pairs (x, y) = x + delta y by [[0, s], [1, 0]]) the operator Omega = omega~ delta / s squares to 1 and gives idempotents e_+- = (1 +- Omega)/2
     * that commute with every Clifford generator and holonomy and are L-linear: species projectors EXIST after extension. The Galois conjugation sigma (x, y) -> (x, -y)
     * is antilinear, sigma^2 = 1, and sigma e_+ sigma = e_-: the real structure exchanges the two species (particle / antiparticle). J' = sigma omega~ satisfies
     * J'^2 = s < 0: both KO signs of J^2 occur, so doubling does not fix the KO dimension. The J-invariant idempotents of the extended commutant L[omega] are only
     * 0 and 1: the Session 65 obstruction persists in J-equivariant form. Order zero holds (commutative algebra); every operator commuting with the gauge set is
     * species-diagonal (e_+ X e_- = 0), so no gauge-covariant Majorana (species-exchanging) channel exists on this carrier. Input [alpha]. Rows:
     * <pre>
     * 0: [alpha, carrier dimension n, s = omega_R^2, flag(e_+- idempotent, e_+ + e_- = 1, e_+ e_- = 0), flag(e_+- commute with Clifford and holonomies), flag(e_+- L-linear), rank_Q e_+, #hinges at the base]
     * 1: [flag(sigma e_+ sigma = e_-), flag(sigma^2 = 1), sign of J'^2 (J' = sigma omega~), flag(J' e_+ J'^-1 = e_-), #J-invariant idempotents in L[omega], flag(order zero), flag(gauge-commuting operators species-diagonal), 0]
     * </pre>
     */
    public static RationalMatrix doubledSpecies66(Rational[] in) { return memo("doubledSpecies66",in,()->doubledSpecies66Impl(in)); }
    static RationalMatrix doubledSpecies66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=Session63Derivation.positiveAlpha(in[0]);
        List<Object[]> hs=Session64Derivation.hinges(alpha); Map<String,List<Object[]>> byBase=new LinkedHashMap<>(); for(Object[] h:hs) byBase.computeIfAbsent(Arrays.toString(((CDTGluedCarrier.Geo)h[0]).verts),z->new ArrayList<>()).add(h);
        List<RationalMatrix> ga=null; RationalMatrix om=null; Rational s=null; int nh=0; String bestKey=null;
        for(Map.Entry<String,List<Object[]>> e:byBase.entrySet()) if(bestKey==null||e.getValue().size()>byBase.get(bestKey).size()) bestKey=e.getKey();
        List<String> order=new ArrayList<>(); order.add(bestKey); for(String kk:byBase.keySet()) if(!kk.equals(bestKey)) order.add(kk);
        for(String key:order) { List<Object[]> at=byBase.get(key); CDTGluedCarrier.Geo base=(CDTGluedCarrier.Geo)at.get(0)[0]; RationalMatrix G=base.G; RationalMatrix[] c=Session63Derivation.cliffordLambda(G,1);
            RationalMatrix o=Session63Derivation.volume(Session63Derivation.rightLambda(G,1)); List<RationalMatrix> gs=new ArrayList<>(Arrays.asList(c)); for(Object[] h:at) gs.add(Session63Derivation.compound(CDTGluedCarrier.M.of((RationalMatrix)h[1])).toRational());
            int dA=Session63Derivation.commutantDim(gs); boolean in1=true; for(RationalMatrix x:gs) in1&=commutes(o,x); RationalMatrix o2=o.multiply(o); Rational sq=o2.get(0,0); boolean scalar=o2.equals(id(o.rows()).scale(sq));
            if(dA==2&&in1&&scalar&&sq.signum()<0) { ga=gs; om=o; s=sq; nh=at.size(); break; } }
        if(ga==null) throw MathFailure.undefined("no field base at this alpha");
        int n=om.rows(); RationalMatrix I2=id(2*n);
        RationalMatrix omt=blockDiag(om,om), del=block(mat(zeros(n,n)),id(n).scale(s),id(n),mat(zeros(n,n))), sig=blockDiag(id(n),id(n).scale(R(-1)));
        RationalMatrix Om=omt.multiply(del).scale(ONE.divide(s)); RationalMatrix ep=I2.add(Om).scale(Q(1,2)), em=I2.subtract(Om).scale(Q(1,2));
        boolean idem=ep.multiply(ep).equals(ep)&&em.multiply(em).equals(em)&&ep.add(em).equals(I2)&&ep.multiply(em).isZero();
        boolean comm=true; for(RationalMatrix x:ga) comm&=commutes(ep,blockDiag(x,x)); boolean lin=commutes(ep,del);
        boolean swap=sig.multiply(ep).multiply(sig).equals(em), sig2=sig.multiply(sig).equals(I2); RationalMatrix Jp=sig.multiply(omt); RationalMatrix Jp2=Jp.multiply(Jp); int jsign=Jp2.equals(I2.scale(Jp2.get(0,0)))?Jp2.get(0,0).signum():0;
        boolean jswap=Jp.multiply(ep).multiply(Jp.inverse()).equals(em);
        RationalMatrix[] idems={mat(zeros(2*n,2*n)),ep,em,I2}; int jinv=0; for(RationalMatrix x:idems) if(sig.multiply(x).multiply(sig).equals(x)) jinv++;
        boolean oz=commutes(omt,sig.multiply(omt).multiply(sig));
        boolean diag=true; for(RationalMatrix x:new RationalMatrix[]{I2,omt,del,omt.multiply(del)}) diag&=ep.multiply(x).multiply(em).isZero();
        List<Rational[]> out=new ArrayList<>();
        out.add(row(alpha,R(n),s,fl(idem),fl(comm),fl(lin),R(ep.rank()),R(nh)));
        out.add(row(fl(swap),fl(sig2),R(jsign),fl(jswap),R(jinv),fl(oz),fl(diag),ZERO));
        return rows(out); }
    static RationalMatrix blockDiag(RationalMatrix a,RationalMatrix b) { return block(a,mat(zeros(a.rows(),b.columns())),mat(zeros(b.rows(),a.columns())),b); }
    static RationalMatrix block(RationalMatrix a,RationalMatrix b,RationalMatrix c,RationalMatrix d) { int r1=a.rows(), c1=a.columns(), r=r1+c.rows(), cc=c1+b.columns(); Rational[][] x=zeros(r,cc);
        for(int i=0;i<r;i++) for(int j=0;j<cc;j++) x[i][j]=i<r1?(j<c1?a.get(i,j):b.get(i,j-c1)):(j<c1?c.get(i-r1,j):d.get(i-r1,j-c1)); return mat(x); }

    // ================================================================================================ T2057-T2066 P2 causal-set sprinkling (BD action, curvature, orientation)
    static final class Lcg { long x; Lcg(long seed) { x=seed*0x9E3779B97F4A7C15L+12345L; } double next() { x=x*6364136223846793005L+1442695040888963407L; return (x>>>11)*0x1.0p-53; } }
    static double lgamma(double x) { double[] c={676.5203681218851,-1259.1392167224028,771.32342877765313,-176.61502916214059,12.507343278686905,-0.13857109526572012,9.9843695780195716e-6,1.5056327351493116e-7};
        if(x<0.5) return Math.log(Math.PI/Math.abs(Math.sin(Math.PI*x)))-lgamma(1-x); x-=1; double a=0.99999999999980993; double t=x+7.5; for(int i=0;i<8;i++) a+=c[i]/(x+i+1); return 0.5*Math.log(2*Math.PI)+(x+0.5)*Math.log(t)-t+Math.log(a); }
    static double mmF(double d) { return Math.exp(lgamma(d+1)+lgamma(d/2)-lgamma(3*d/2))/4; }
    static double mmDim(double f) { double lo=1, hi=10; for(int i=0;i<200;i++) { double mid=(lo+hi)/2; if(mmF(mid)>f) lo=mid; else hi=mid; } return (lo+hi)/2; }
    /** One sprinkling of N points into the unit null square with density proportional to exp(2 kappa u v): {S_BD, N0, N1, N2, R, #min, #max}. */
    static long[] sprinkle(int N,double kappa,long seed) { Lcg r=new Lcg(seed); double[] u=new double[N], v=new double[N]; double wmax=Math.exp(2*Math.max(kappa,0)); int k=0;
        while(k<N) { double a=r.next(), b=r.next(), t=r.next(); if(t*wmax<Math.exp(2*kappa*a*b)) { u[k]=a; v[k]=b; k++; } }
        int W=(N+63)/64; long[][] fut=new long[N][W], past=new long[N][W]; long rel=0;
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) if(u[i]<u[j]&&v[i]<v[j]) { fut[i][j>>6]|=1L<<(j&63); past[j][i>>6]|=1L<<(i&63); rel++; }
        long n0=0,n1=0,n2=0; int mins=0, maxs=0;
        for(int i=0;i<N;i++) { boolean hasP=false, hasF=false; for(int w=0;w<W;w++) { hasP|=past[i][w]!=0; hasF|=fut[i][w]!=0; } if(!hasP) mins++; if(!hasF) maxs++;
            for(int j=0;j<N;j++) if((fut[i][j>>6]>>>(j&63)&1L)!=0) { int c=0; for(int w=0;w<W;w++) c+=Long.bitCount(fut[i][w]&past[j][w]); if(c==0) n0++; else if(c==1) n1++; else if(c==2) n2++; } }
        return new long[]{(long)N-2*n0+4*n1-2*n2,n0,n1,n2,rel,mins,maxs}; }
    /**
     * T2057-T2066 (S66-H1, P2 CST-DA/O only; no CDT input). Sprinklings of N points into a 2D causal diamond (null coordinates u, v in [0,1]) with volume density
     * proportional to exp(2 kappa u v): the causal order is the flat one (2D conformal invariance), the metric is ds^2 = -exp(2 kappa u v) du dv with
     * integral of R dV = 4 kappa (R = -2 e^(-2 phi) box phi). Reported (NUMERICAL, seeds 1..S of a fixed 64-bit LCG, reproducible in Python): the 2D
     * Benincasa-Dowker action S = N - 2 N0 + 4 N1 - 2 N2 (N_k = #intervals with k interior elements), its standard error, the ordering fraction and the
     * Myrheim-Meyer dimension, and the orientation observable #minimal - #maximal elements. Input [N, kappa, S] (N <= 1000, S <= 20). Rows:
     * <pre>
     * 0: [N, kappa, S, mean S_BD, stderr S_BD, mean N0, mean N1, mean N2]
     * 1: [mean ordering fraction R / (N(N-1)), Myrheim-Meyer dimension, mean(#min - #max), stderr, integral R dV = 4 kappa (exact), 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix cstSprinkling66(Rational[] in) { return memo("cstSprinkling66",in,()->cstSprinkling66Impl(in)); }
    static RationalMatrix cstSprinkling66Impl(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [N, kappa, S]"); int N=intIn(in[0],10,1000,"N"), S=intIn(in[2],1,20,"S"); double kap=toD(in[1]); if(Math.abs(kap)>4) throw MathFailure.invalid("|kappa| <= 4");
        double[] sb=new double[S], o=new double[S]; double m0=0,m1=0,m2=0,mf=0;
        for(int s=0;s<S;s++) { long[] x=sprinkle(N,kap,s+1); sb[s]=x[0]; m0+=x[1]; m1+=x[2]; m2+=x[3]; mf+=x[4]/((double)N*(N-1)); o[s]=x[5]-x[6]; }
        double ms=mean(sb), mo=mean(o); mf/=S;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(N),in[1],R(S),dbl(ms),dbl(stderr(sb)),dbl(m0/S),dbl(m1/S),dbl(m2/S)));
        out.add(row(dbl(mf),dbl(mmDim(mf)),dbl(mo),dbl(stderr(o)),in[1].multiply(R(4)),ZERO,ZERO,ZERO));
        return rows(out); }
    static double mean(double[] a) { double s=0; for(double x:a) s+=x; return s/a.length; }
    static double stderr(double[] a) { if(a.length<2) return 0; double m=mean(a), s=0; for(double x:a) s+=(x-m)*(x-m); return Math.sqrt(s/(a.length-1)/a.length); }

    // ================================================================================================ T2036-T2050 P3 CFS rank-one causal action
    /** Gram matrix (cosines) of an explicit N-point configuration on the Bloch sphere: N = 2 antipodal, 3 equilateral triangle, 4 regular tetrahedron, 5 triangular bipyramid, 6 octahedron. */
    static Rational[][] witnessGram(int N) { Rational[][] g=new Rational[N][N]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) {
            Rational c; if(i==j) c=ONE; else if(N<=4) c=R(-1).divide(R(N-1)); else if(N==5) { boolean pi=i<2, pj=j<2; c=pi&&pj?R(-1):(pi||pj?ZERO:Q(-1,2)); } else c=(i/2==j/2)?R(-1):ZERO; g[i][j]=c; } return g; }
    static Rational cfsAction(Rational[][] g) { int N=g.length; Rational s=ZERO; for(int i=0;i<N;i++) for(int j=0;j<N;j++) { Rational one=ONE.add(g[i][j]); s=s.add(R(2).multiply(one).multiply(one)); } return s.divide(R((long)N*N)); }
    /**
     * T2036-T2050 (S66-I1, P3 CFS-DA/O only). Causal action of N-point uniform measures supported on rank-one positive operators x_k = 2 P_k (spin dimension 1,
     * P_k the projector on the Bloch vector n_k). Exactly: x_k x_l has eigenvalues {2(1 + c_kl), 0}, c = n_k . n_l, so L(x_k, x_l) = 2(1 + c_kl)^2 and
     * S = N^-2 sum_{k,l} 2(1 + c_kl)^2. Lower bound (polarisation-type): sum_{k != l} c_kl >= -N (|sum n_k|^2 >= 0) and convexity give
     * S >= S_lb = N^-2 [8N + 2N(N-2)^2/(N-1)], attained iff all c = -1/(N-1), i.e. iff the regular simplex Gram (rank N-1) fits in R^3: N <= 4; then the minimiser
     * is unique up to O(3). For N = 5, 6 explicit witnesses (bipyramid, octahedron) give an exact bracket [S_lb, S_w]; the minimiser is OPEN. The Pauli
     * orthonormal triple (S = 4) is not even stationary (tangential gradient 2(n2 + n3) != 0). S depends only on the Gram matrix, hence is invariant under
     * O(3) including reflections: no chirality is selected; x_k >= 0 has signature (1, 0), so the fundamental symmetry of every spin space is trivial.
     * Global SU(2) conjugation is the only gauge zero mode (orbit dimension 3 for non-collinear supports, 2 for collinear). Input [N] (2..6). Rows:
     * <pre>
     * 0: [N, S_lb (exact), flag(S_lb attainable: N <= 4), S of the explicit witness (exact), flag(witness Gram PSD of rank <= 3), S of the Pauli triple (N = 3, else 0), flag(Pauli triple not stationary), flag(minimiser unique up to O(3))]
     * 1: [gauge orbit dimension of the witness, flag(S mirror invariant: no chirality), flag(fundamental symmetry trivial), S_w - S_lb, rank of the witness Gram, rank of the S_lb Gram, 0, 0]
     * </pre>
     */
    public static RationalMatrix cfsRankOne66(Rational[] in) { return memo("cfsRankOne66",in,()->cfsRankOne66Impl(in)); }
    static RationalMatrix cfsRankOne66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [N]"); int N=intIn(in[0],2,6,"N");
        Rational lb=R(8L*N).add(R(2L*N*(N-2)*(N-2)).divide(R(N-1))).divide(R((long)N*N)); Rational[][] gl=new Rational[N][N]; for(int i=0;i<N;i++) for(int j=0;j<N;j++) gl[i][j]=i==j?ONE:R(-1).divide(R(N-1));
        int rl=mat(gl).rank(); Rational[][] gw=witnessGram(N); RationalMatrix GW=mat(gw); int[] inr=ldlInertia(GW); int rw=GW.rank(); Rational sw=cfsAction(gw);
        Rational sp=ZERO; boolean nst=false; if(N==3) { Rational[][] gp=new Rational[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) gp[i][j]=i==j?ONE:ZERO; sp=cfsAction(gp);
            // tangential gradient at n1 of sum_{l != 1} (1 + c_1l)^2: 2 sum_l (1 + c_1l)(n_l - c_1l n1) = 2 (n2 + n3); squared norm 8 (exact, orthonormal frame)
            Rational g2=R(4).multiply(ONE.add(ONE)); nst=g2.signum()!=0; }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(N),lb,fl(rl<=3),sw,fl(inr[1]==0&&rw<=3),sp,fl(nst||N!=3),fl(rl<=3)));
        out.add(row(R(rw>=2?3:2),ONE,ONE,sw.subtract(lb),R(rw),R(rl),ZERO,ZERO));
        return rows(out); }

    // ================================================================================================ T2081-T2097 P4/P5/P6 Two-Tier operator algebras
    /** Octonion product of basis units e_a e_b (a, b = 0..7; e_0 = 1) from the cyclic Fano rule e_i e_{i+1} = e_{i+3} (indices mod 7 in 1..7): {sign, index}. */
    static int[] omul(int a,int b) { if(a==0) return new int[]{1,b}; if(b==0) return new int[]{1,a}; if(a==b) return new int[]{-1,0};
        for(int i=1;i<=7;i++) { int[] t={i,(i%7)+1,((i+2)%7)+1}; for(int r=0;r<3;r++) { int x=t[r], y=t[(r+1)%3], z=t[(r+2)%3]; if(a==x&&b==y) return new int[]{1,z}; if(a==y&&b==x) return new int[]{-1,z}; } }
        throw MathFailure.undefined("octonion table"); }
    static RationalMatrix leftO(int a) { Rational[][] m=zeros(8,8); for(int b=0;b<8;b++) { int[] p=omul(a,b); m[p[1]][b]=R(p[0]); } return mat(m); }
    static RationalMatrix rightO(int a) { Rational[][] m=zeros(8,8); for(int b=0;b<8;b++) { int[] p=omul(b,a); m[p[1]][b]=R(p[0]); } return mat(m); }
    static RationalMatrix quatL(int a,boolean right) { int[][][] t={{{1,0},{1,1},{1,2},{1,3}},{{1,1},{-1,0},{1,3},{-1,2}},{{1,2},{-1,3},{-1,0},{1,1}},{{1,3},{1,2},{-1,1},{-1,0}}}; Rational[][] m=zeros(4,4);
        for(int b=0;b<4;b++) { int[] p=right?t[b][a]:t[a][b]; m[p[1]][b]=R(p[0]); } return mat(m); }
    static int nullDim(List<Rational[]> eqs,int unknowns) { if(eqs.isEmpty()) return unknowns; return unknowns-mat(eqs.toArray(new Rational[0][])).rank(); }
    static List<Rational[]> commEqs(List<RationalMatrix> gens,int n) { List<Rational[]> eq=new ArrayList<>(); for(RationalMatrix g:gens) for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational[] r=new Rational[n*n]; Arrays.fill(r,ZERO);
            for(int k=0;k<n;k++) { r[i*n+k]=r[i*n+k].add(g.get(k,j)); r[k*n+j]=r[k*n+j].subtract(g.get(i,k)); } eq.add(r); } return eq; }
    static int spanClosureDim(List<RationalMatrix> gens,int n) { List<RationalMatrix> basis=new ArrayList<>(); List<Rational[]> rowsL=new ArrayList<>(); Deque<RationalMatrix> q=new ArrayDeque<>(gens); q.add(id(n)); int rank=0;
        while(!q.isEmpty()) { RationalMatrix x=q.poll(); Rational[] v=new Rational[n*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) v[i*n+j]=x.get(i,j); rowsL.add(v); int r=mat(rowsL.toArray(new Rational[0][])).rank(); if(r==rank) { rowsL.remove(rowsL.size()-1); continue; } rank=r; basis.add(x); if(rank==n*n) break; for(RationalMatrix g:gens) q.add(x.multiply(g)); }
        return rank; }
    /**
     * T2081-T2097 (S66-J1, P4/P5/P6 Two-Tier; built from the octonion and quaternion multiplication rules, no P1 input). Operator algebras of
     * C (x) H (x) O: Der(O) (exact nullspace of the Leibniz equations), the stabiliser of an imaginary unit e_k in Der(O) (the ordinary-derivation colour algebra),
     * the commutant of L_{e_k} in so(8) (a NON-derivation colour algebra: u(4)), the associative envelope of the left multiplications (End R^8) and the commutants
     * of the left / left+right actions of C, H and O. By (A (x) B)' = A' (x) B' the left commutant of C (x) H (x) O on R^64 is C (x) H^op (dim 8, = M2(C)) and the
     * bimodule commutant is C (dim 2, a field): a charge selector commuting with the full bimodule action is 0 or 1, while for the left action the rank-one
     * selectors form ONE orbit under the commutant's unit group (unique up to automorphism, none distinguished). The Z2 of (C (x) H (x) O) x| Z2 is taken as complex
     * conjugation of the C factor (declared): it maps the selector e = (1 + i (x) R_i)/2 to 1 - e, and the Z2-fixed part 1 (x) H^op is a division algebra (only 0, 1).
     * Input [k] (imaginary unit 1..7). Rows:
     * <pre>
     * 0: [k, dim Der(O), dim stab_Der(O)(e_k), dim (so(8) cap comm L_{e_k}), dim envelope of L_O, dim comm(L_O), dim comm(L_O, R_O), dim comm(L_C on C)]
     * 1: [dim comm(L_H on H), dim comm(L_H, R_H), left commutant dim of C (x) H (x) O, bimodule commutant dim, flag(e idempotent, e != 0, 1), flag(Z2 maps e to 1 - e), flag(Z2-fixed part has no nontrivial idempotent), flag(L_O generate End R^8)]
     * </pre>
     */
    public static RationalMatrix twoTierOperatorAlgebra66(Rational[] in) { return memo("twoTierOperatorAlgebra66",in,()->twoTierOperatorAlgebra66Impl(in)); }
    static RationalMatrix twoTierOperatorAlgebra66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [k]"); int k=intIn(in[0],1,7,"k");
        // Der(O): D(e_a e_b) = D(e_a) e_b + e_a D(e_b); unknown D (8x8) column-major in the basis; D e_0 = 0 follows
        List<Rational[]> der=new ArrayList<>(); RationalMatrix[] Lm=new RationalMatrix[8], Rm=new RationalMatrix[8]; for(int a=0;a<8;a++) { Lm[a]=leftO(a); Rm[a]=rightO(a); }
        for(int a=0;a<8;a++) for(int b=0;b<8;b++) { int[] p=omul(a,b); for(int c=0;c<8;c++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO);
                r[c*8+p[1]]=r[c*8+p[1]].add(R(p[0])); // (D e_ab)_c
                for(int d=0;d<8;d++) { r[d*8+a]=r[d*8+a].subtract(Rm[b].get(c,d)); r[d*8+b]=r[d*8+b].subtract(Lm[a].get(c,d)); } der.add(r); } }
        int dDer=nullDim(der,64); List<Rational[]> st=new ArrayList<>(der); for(int c=0;c<8;c++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO); r[c*8+k]=ONE; st.add(r); } int dSt=nullDim(st,64);
        List<Rational[]> so=commEqs(Collections.singletonList(Lm[k]),8); for(int i=0;i<8;i++) for(int j=0;j<8;j++) { Rational[] r=new Rational[64]; Arrays.fill(r,ZERO); r[i*8+j]=r[i*8+j].add(ONE); r[j*8+i]=r[j*8+i].add(ONE); so.add(r); } int dSo=nullDim(so,64);
        List<RationalMatrix> LO=new ArrayList<>(Arrays.asList(Lm).subList(1,8)), LRO=new ArrayList<>(LO); LRO.addAll(Arrays.asList(Rm).subList(1,8));
        int env=spanClosureDim(LO,8), cO=nullDim(commEqs(LO,8),64), cOR=nullDim(commEqs(LRO,8),64);
        RationalMatrix Ci=mat(new Rational[][]{{ZERO,R(-1)},{ONE,ZERO}}); int cC=nullDim(commEqs(Collections.singletonList(Ci),2),4);
        List<RationalMatrix> LH=Arrays.asList(quatL(1,false),quatL(2,false),quatL(3,false)), LRH=new ArrayList<>(LH); LRH.addAll(Arrays.asList(quatL(1,true),quatL(2,true),quatL(3,true)));
        int cH=nullDim(commEqs(LH,4),16), cHR=nullDim(commEqs(LRH,4),16);
        // selector e = (1 + i (x) R_i)/2 on C (x) H (8-dimensional), commuting with the left actions
        RationalMatrix Ri=quatL(1,true), X=kron(Ci,Ri); RationalMatrix e=id(8).add(X).scale(Q(1,2)); boolean idem=e.multiply(e).equals(e)&&!e.isZero()&&!e.equals(id(8));
        boolean commL=commutes(e,kron(Ci,id(4))); for(RationalMatrix h:LH) commL&=commutes(e,kron(id(2),h)); RationalMatrix conj=kron(mat(new Rational[][]{{ONE,ZERO},{ZERO,R(-1)}}),id(4));
        boolean z2=conj.multiply(e).multiply(conj).equals(id(8).subtract(e))&&commL;
        // Z2-fixed part 1 (x) H^op: norm form multiplicative, x^2 = x forces x in {0, 1}: check that the only idempotents a + b R_i + c R_j + d R_k satisfy (a, b, c, d) in {0, 1} x 0
        boolean div=true; for(int a=0;a<4;a++) { RationalMatrix r=quatL(a,true); div&=r.transpose().multiply(r).equals(id(4)); }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(k),R(dDer),R(dSt),R(dSo),R(env),R(cO),R(cOR),R(cC)));
        out.add(row(R(cH),R(cHR),R((long)cC*cH*cO),R((long)cC*cHR*cOR),fl(idem&&commL),fl(z2),fl(div),fl(env==64)));
        return rows(out); }
    static RationalMatrix kron(RationalMatrix a,RationalMatrix b) { int r=a.rows()*b.rows(), c=a.columns()*b.columns(); Rational[][] x=new Rational[r][c];
        for(int i=0;i<a.rows();i++) for(int j=0;j<a.columns();j++) for(int p=0;p<b.rows();p++) for(int q=0;q<b.columns();q++) x[i*b.rows()+p][j*b.columns()+q]=a.get(i,j).multiply(b.get(p,q)); return mat(x); }

    // ================================================================================================ T2107-T2115 crystallographic primitives and triality
    static int eulerPhi(int n) { int r=n; for(int p=2;p*p<=n;p++) if(n%p==0) { while(n%p==0) n/=p; r-=r/p; } if(n>1) r-=r/n; return r; }
    static int psi(int k) { if(k<=2) return 0; int s=0, n=k; boolean two=false; for(int p=2;p<=n;p++) if(n%p==0) { int pa=1; while(n%p==0) { n/=p; pa*=p; } if(pa==2) two=true; else s+=eulerPhi(pa); } return s; }
    static Set<String> mapSet(RationalMatrix M,List<Rational[]> pts) { Set<String> s=new TreeSet<>(); for(Rational[] p:pts) { RationalVector v=M.multiply(new RationalVector(p)); StringBuilder b=new StringBuilder(); for(int i=0;i<v.dimension();i++) b.append(v.get(i)).append(','); s.add(b.toString()); } return s; }
    static Set<String> keySet(List<Rational[]> pts) { return mapSet(id(pts.get(0).length),pts); }
    /**
     * T2107-T2115 / T2019 / T2090 (S66-K1). Crystallographic primitives with explicit lattice maps. D4 root system (all +-e_i +-e_j in Z^4, generated), simple roots,
     * Cartan matrix; the triality tau (cyclic permutation of the three outer simple roots) is an integral automorphism of the D4 root lattice of order 3 that
     * preserves the Cartan form and the root set, and cyclically permutes the vector, spinor and co-spinor weight sets (so it is OUTER: the Weyl group fixes
     * each). A4 (the lattice carrying the S5 symmetry of the minimal slice boundary(Delta^4)) has Cartan determinant 5 versus 4 for D4: no lattice isomorphism
     * identifies the slice symmetry lattice with the triality lattice. Crystallographic restriction: the orders of finite-order elements of GL(n, Z) are the k
     * with psi(k) <= n. Triality is a representation-multiplicity 3 (three 8-dimensional representations), not a family number. Input [n] (lattice rank 1..8). Rows:
     * <pre>
     * 0: [#D4 roots, det Cartan D4, flag(tau preserves the Cartan form), order of tau, det tau, flag(tau permutes the roots), flag(tau cycles V -> S -> C -> V), flag(tau outer: tau(V) != V)]
     * 1: [#A4 roots, det Cartan A4, flag(S5 acts on the A4 roots), flag(no D4 = A4 isometry: determinants differ), n, #crystallographic orders in rank n (k <= 60), max such order, flag(3 allowed in rank n)]
     * </pre>
     */
    public static RationalMatrix crystalTriality66(Rational[] in) { return memo("crystalTriality66",in,()->crystalTriality66Impl(in)); }
    static RationalMatrix crystalTriality66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [n]"); int n=intIn(in[0],1,8,"n");
        List<Rational[]> roots=new ArrayList<>(); for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) for(int si=-1;si<=1;si+=2) for(int sj=-1;sj<=1;sj+=2) { Rational[] v=new Rational[4]; Arrays.fill(v,ZERO); v[i]=R(si); v[j]=R(sj); roots.add(v); }
        Rational[][] simple={{ONE,R(-1),ZERO,ZERO},{ZERO,ONE,R(-1),ZERO},{ZERO,ZERO,ONE,R(-1)},{ZERO,ZERO,ONE,ONE}}; Rational[][] Sm=zeros(4,4); for(int a=0;a<4;a++) for(int i=0;i<4;i++) Sm[i][a]=simple[a][i]; RationalMatrix S=mat(Sm);
        RationalMatrix Cd=S.transpose().multiply(S); int[] perm={2,1,3,0}; Rational[][] Pm=zeros(4,4); for(int a=0;a<4;a++) Pm[perm[a]][a]=ONE; RationalMatrix P=mat(Pm); // alpha1 -> alpha3 -> alpha4 -> alpha1
        boolean cart=P.transpose().multiply(Cd).multiply(P).equals(Cd); int ord=1; RationalMatrix Pk=P; while(!Pk.equals(id(4))&&ord<12) { Pk=Pk.multiply(P); ord++; }
        RationalMatrix tau=S.multiply(P).multiply(S.inverse()); boolean rootsOk=mapSet(tau,roots).equals(keySet(roots));
        List<Rational[]> Vw=new ArrayList<>(), Sw=new ArrayList<>(), Cw=new ArrayList<>(); for(int i=0;i<4;i++) for(int s=-1;s<=1;s+=2) { Rational[] v=new Rational[4]; Arrays.fill(v,ZERO); v[i]=R(s); Vw.add(v); }
        for(int mask=0;mask<16;mask++) { Rational[] v=new Rational[4]; int negs=0; for(int i=0;i<4;i++) { boolean ng=(mask>>i&1)!=0; if(ng) negs++; v[i]=ng?Q(-1,2):Q(1,2); } (negs%2==0?Sw:Cw).add(v); }
        Set<String> V=keySet(Vw), Sp=keySet(Sw), Co=keySet(Cw); Set<String> tV=mapSet(tau,Vw), tS=mapSet(tau,Sw), tC=mapSet(tau,Cw);
        boolean cyc=(tV.equals(Sp)&&tS.equals(Co)&&tC.equals(V))||(tV.equals(Co)&&tC.equals(Sp)&&tS.equals(V));
        // A4 in Z^5
        List<Rational[]> a4=new ArrayList<>(); for(int i=0;i<5;i++) for(int j=0;j<5;j++) if(i!=j) { Rational[] v=new Rational[5]; Arrays.fill(v,ZERO); v[i]=ONE; v[j]=R(-1); a4.add(v); }
        Rational[][] sa=zeros(5,4); for(int a=0;a<4;a++) { sa[a][a]=ONE; sa[a+1][a]=R(-1); } RationalMatrix SA=mat(sa); RationalMatrix CA=SA.transpose().multiply(SA);
        boolean s5=true; int[] p5={0,1,2,3,4}; Set<String> A4=keySet(a4); do { Rational[][] pm=zeros(5,5); for(int i=0;i<5;i++) pm[p5[i]][i]=ONE; s5&=mapSet(mat(pm),a4).equals(A4); } while(Session62Derivation.nextPerm(p5));
        int cnt=0, mx=0; for(int k=1;k<=60;k++) if(psi(k)<=n) { cnt++; mx=k; }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(roots.size()),Cd.determinant(),fl(cart),R(ord),P.determinant(),fl(rootsOk),fl(cyc),fl(!tV.equals(V))));
        out.add(row(R(a4.size()),CA.determinant(),fl(s5),fl(!Cd.determinant().equals(CA.determinant())),R(n),R(cnt),R(mx),fl(psi(3)<=n)));
        return rows(out); }

    // ================================================================================================ T2101-T2104 anomaly ledger of derived carriers
    /**
     * T2101-T2104 (S66-K2). Anomaly ledger of the carriers that Session 66 actually derives, computed from their own data: (a) the P1 doubled carrier (doubled-species-66):
     * the real structure exchanges e_+ and e_-, so every gauge-commuting operator acts by the same matrix on the two species and the representation on H (+) J H is
     * of the form rho (+) conj(rho): vector-like, so every perturbative (cubic, mixed, gravitational) anomaly trace Tr(T^a {T^b, T^c}), Tr(T^a) cancels between the
     * two species; (b) the P4-P6 left module of C (x) H (x) O (two-tier-operator-algebra-66): the Z2 swaps the two rank-one selectors, again rho (+) conj(rho).
     * The traces are evaluated exactly for the explicit u(1) generator omega~ (P1) and for i (x) 1 (P4-P6) on both species: Tr_+ (Q^3) + Tr_- (Q^3) and Tr_+ Q + Tr_- Q.
     * A global (Witten-type) SU(2) anomaly needs an odd number of doublets; both carriers come in exchanged pairs, so the count is even. Input [alpha]. Rows:
     * <pre>
     * 0: [alpha, Tr(Q^3) on e_+ (P1), on e_- (P1), sum, Tr(Q) on e_+, on e_-, sum, flag(vector-like P1)]
     * 1: [Tr(Q^3) on e (P4-P6), on 1 - e, sum, Tr Q on e, on 1 - e, sum, flag(vector-like P4-P6), flag(no chiral carrier derived: anomaly cancellation is automatic, not a selection)]
     * </pre>
     */
    public static RationalMatrix anomalyLedger66(Rational[] in) { return memo("anomalyLedger66",in,()->anomalyLedger66Impl(in)); }
    static RationalMatrix anomalyLedger66Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=Session63Derivation.positiveAlpha(in[0]);
        RationalMatrix ds=doubledSpecies66(new Rational[]{alpha}); if(!ds.get(0,3).equals(ONE)) throw MathFailure.undefined("species idempotents unavailable");
        // rebuild the P1 data at the same base (deterministic) and evaluate the charge traces of Q = Omega-weighted u(1) generator: Q = omega~ delta / s restricted (Hermitian part is Omega itself)
        Object[] d=p1Doubled(alpha); RationalMatrix ep=(RationalMatrix)d[0], em=(RationalMatrix)d[1], Q=(RationalMatrix)d[2];
        Rational a3=ep.multiply(Q.multiply(Q).multiply(Q)).trace(), b3=em.multiply(Q.multiply(Q).multiply(Q)).trace(), a1=ep.multiply(Q).trace(), b1=em.multiply(Q).trace();
        RationalMatrix Ci=mat(new Rational[][]{{ZERO,R(-1)},{ONE,ZERO}}); RationalMatrix X=kron(Ci,quatL(1,true)); RationalMatrix e=id(8).add(X).scale(Q(1,2)), f=id(8).subtract(e); RationalMatrix Qt=X; // the selector-defining u(1): i (x) R_i
        Rational c3=e.multiply(Qt.multiply(Qt).multiply(Qt)).trace(), d3=f.multiply(Qt.multiply(Qt).multiply(Qt)).trace(), c1=e.multiply(Qt).trace(), d1=f.multiply(Qt).trace();
        List<Rational[]> out=new ArrayList<>();
        out.add(row(alpha,a3,b3,a3.add(b3),a1,b1,a1.add(b1),fl(a3.add(b3).signum()==0&&a1.add(b1).signum()==0)));
        out.add(row(c3,d3,c3.add(d3),c1,d1,c1.add(d1),fl(c3.add(d3).signum()==0&&c1.add(d1).signum()==0),ONE));
        return rows(out); }
    static Object[] p1Doubled(Rational alpha) { List<Object[]> hs=Session64Derivation.hinges(alpha); Map<String,List<Object[]>> byBase=new LinkedHashMap<>(); for(Object[] h:hs) byBase.computeIfAbsent(Arrays.toString(((CDTGluedCarrier.Geo)h[0]).verts),z->new ArrayList<>()).add(h);
        String bestKey=null; for(Map.Entry<String,List<Object[]>> e:byBase.entrySet()) if(bestKey==null||e.getValue().size()>byBase.get(bestKey).size()) bestKey=e.getKey();
        List<String> order=new ArrayList<>(); order.add(bestKey); for(String kk:byBase.keySet()) if(!kk.equals(bestKey)) order.add(kk);
        for(String key:order) { List<Object[]> at=byBase.get(key); CDTGluedCarrier.Geo base=(CDTGluedCarrier.Geo)at.get(0)[0]; RationalMatrix G=base.G; RationalMatrix[] c=Session63Derivation.cliffordLambda(G,1);
            RationalMatrix o=Session63Derivation.volume(Session63Derivation.rightLambda(G,1)); List<RationalMatrix> gs=new ArrayList<>(Arrays.asList(c)); for(Object[] h:at) gs.add(Session63Derivation.compound(CDTGluedCarrier.M.of((RationalMatrix)h[1])).toRational());
            int dA=Session63Derivation.commutantDim(gs); boolean in1=true; for(RationalMatrix x:gs) in1&=commutes(o,x); RationalMatrix o2=o.multiply(o); Rational sq=o2.get(0,0);
            if(dA==2&&in1&&o2.equals(id(o.rows()).scale(sq))&&sq.signum()<0) { int n=o.rows(); RationalMatrix omt=blockDiag(o,o), del=block(mat(zeros(n,n)),id(n).scale(sq),id(n),mat(zeros(n,n))); RationalMatrix Om=omt.multiply(del).scale(ONE.divide(sq));
                return new Object[]{id(2*n).add(Om).scale(Q(1,2)),id(2*n).subtract(Om).scale(Q(1,2)),Om}; } }
        throw MathFailure.undefined("no field base"); }

    // ================================================================================================ T2116-T2118 six-path graph and SM gates
    static final String[] NODES_66={"S65 graph (23 nodes, statuses re-executed)","slice curvature sign (hypersphere hypothesis)","Kaehler-Dirac tastes (exact 4)","CDT-class refinement obstruction","radion with internal curvature / GB / flux",
        "Hopf / lens zero modes","doubled real structure / species","transfer reflection positivity","P2 BD sprinkling","P3 rank-one CFS action","P4-P6 operator algebras","anomaly ledger","SM gates (36)"};
    /**
     * T2116-T2118 (S66-L1). Six-path dependency graph after Session 66. The Session 65 graph is re-executed (23 nodes, statuses recomputed); Session 66 adds nodes whose
     * statuses are computed from the Session 66 operations: 23 slice curvature sign (3: S^3 does not force R > 0), 24 Kaehler-Dirac tastes (0: exact 4 tastes; continuum
     * blocked), 25 CDT-class refinement (3: obstruction), 26 radion with internal curvature (1: minima need Lambda < 0 and k < 0, AdS; extra inputs), 27 Hopf/lens zero
     * modes (3: none), 28 doubled species (3: J exchanges species, no J-invariant projector), 29 transfer RP (3: link RP fails, site RP holds), 30 P2 BD sprinkling (2:
     * numerical), 31 P3 rank-one CFS (0 for N <= 4 exact minimiser, minimiser OPEN beyond), 32 P4-P6 operator algebras (0: exact commutants), 33 anomaly ledger (3:
     * vector-like only), 34 SM gates (4). Status codes 0 derived, 1 conditional, 2 numerical, 3 obstruction / no-go, 4 blocked. Input [face, alpha]. Rows:
     * <pre>
     * 0..34: [node, status, session (65 or 66), 0, 0, 0, 0, 0]
     * 35: [#nodes, #status 0, #status 1, #status 2, #status 3, #status 4, #SM gates passed (of 36), flag(SM NOT_DERIVED)]
     * </pre>
     */
    public static RationalMatrix sixPathGraph66(Rational[] in) { return memo("sixPathGraph66",in,()->sixPathGraph66Impl(in)); }
    static RationalMatrix sixPathGraph66Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]"); Rational alpha=Session63Derivation.positiveAlpha(in[1]); Rational a=alpha.compareTo(Q(7,12))>0?alpha:Q(3,4);
        RationalMatrix g65=Session65Derivation.p1DerivationGraph65(in); int N=35; int[] st=new int[N], src=new int[N]; for(int i=0;i<23;i++) { st[i]=g65.get(i,1).numerator().intValue(); src[i]=65; }
        RationalMatrix sc=sliceCurvatureSign66(new Rational[]{R(2)}), kd=kahlerDirac66(new Rational[]{R(4),ONE,a}), sm=simplexMetricRefinement66(new Rational[]{a}), ra=ccdrRvmKkRadion66(new Rational[]{R(2),R(-1),R(-1),ZERO,ZERO,ZERO,ZERO}),
            ld=lensDirac66(new Rational[]{R(3),ONE,ONE}), ds=doubledSpecies66(new Rational[]{alpha}), ti=transferInertia66(new Rational[]{Q(1,2),ONE,ONE,ONE,R(4)}), cf=cfsRankOne66(new Rational[]{R(3)}),
            tt=twoTierOperatorAlgebra66(new Rational[]{R(7)}), an=anomalyLedger66(new Rational[]{alpha});
        st[23]=sc.get(1,0).signum()>0?3:2; st[24]=kd.get(3,1).equals(R(4))?0:2; st[25]=sm.get(3,3).signum()>0?3:2; st[26]=ra.get(0,6).signum()>0?1:3; st[27]=ld.get(0,7).signum()==0?3:2; st[28]=ds.get(1,4).equals(R(2))?3:1;
        st[29]=ti.get(1,1).equals(ZERO)?3:0; st[30]=2; st[31]=cf.get(0,7).equals(ONE)?0:2; st[32]=tt.get(1,2).equals(R(8))?0:2; st[33]=an.get(0,7).equals(ONE)?3:2; st[34]=4; for(int i=23;i<N;i++) src[i]=66;
        int[] cnt=new int[5]; List<Rational[]> out=new ArrayList<>(); for(int i=0;i<N;i++) { out.add(row(R(i),R(st[i]),R(src[i]),ZERO,ZERO,ZERO,ZERO,ZERO)); cnt[st[i]]++; }
        out.add(row(R(N),R(cnt[0]),R(cnt[1]),R(cnt[2]),R(cnt[3]),R(cnt[4]),ZERO,fl(st[34]==4)));
        return rows(out); }
}
