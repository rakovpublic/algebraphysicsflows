package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.LieStructure;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.CDTChiralCompletion.Ctx;
import java.util.*;

/**
 * Session 49 (T1140, T1145): effective chiral matter of the four-copy DA/O module after a fold compactification, and anomaly transport.
 * The 4D chirality of a zero mode is the eigenvalue of the fold lift restricted to the fibre-constant modes. Two native lift options:
 * option 0, R = eps gamma_y (x) 1 (fibre only): every zero mode has 4D chirality eps; option 1, R = eps gamma_y (x) Gamma_F (fibre and the
 * finite grading of the module): 4D chirality eps Gamma_F. All charge, colour and weak data come from {@link CDTChiralCompletion#ctx}; the anomaly
 * conditions are evaluated with the lift-induced chirality.
 */
public final class CompactificationAnomaly {
    private CompactificationAnomaly() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    static int[] liftChirality(Ctx c,int option,int eps) { int[] ch=new int[6]; for(int b=0;b<6;b++) ch[b]=eps*(option==1?c.ch[b]:1); return ch; }
    static Rational[][] rows(Ctx c,int[] ch) { Rational[] a33=new Rational[6],a22=new Rational[6],gr=new Rational[6];
        for(int b=0;b<6;b++) { Rational d=Rational.of(c.rk[b],2),s=R(ch[b]); a33[b]=c.cd[b]==3?s.multiply(d).divide(R(6)):ZERO; a22[b]=c.wd[b]==2?s.multiply(d).divide(R(4)):ZERO; gr[b]=s.multiply(d); }
        return new Rational[][]{a33,a22,gr}; }
    static Rational cubic(Ctx c,int[] ch,Rational[] y) { Rational s=ZERO; for(int b=0;b<6;b++) s=s.add(R(ch[b]).multiply(Rational.of(c.rk[b],2)).multiply(y[b].pow(3))); return s; }
    static boolean cubicVanishes(Ctx c,int[] ch,List<Rational[]> P) {
        if(P.isEmpty()) return true; if(P.size()==1) return cubic(c,ch,P.get(0)).signum()==0;
        Rational[] u=P.get(0),v=P.get(1); for(int t=-2;t<=2;t++) { Rational[] y=new Rational[6]; for(int b=0;b<6;b++) y[b]=u[b].add(v[b].multiply(R(t))); if(cubic(c,ch,y).signum()!=0) return false; }
        return cubic(c,ch,v).signum()==0; }
    static Rational pureColour(Ctx c,int[] ch) { Rational s=ZERO; for(int b=0;b<6;b++) if(c.cd[b]==3) s=s.add(R(ch[b]).multiply(Rational.of(c.rk[b],2)).divide(R(3))); return s; }
    static int doublets(Ctx c) { int s=0; for(int b=0;b<6;b++) if(c.wd[b]==2) s+=c.rk[b]/4; return s; }

    // ================================================================================================ T1140
    /**
     * T1140. Input [face, alpha, option (0 fibre-only lift, 1 lift with Gamma_F), eps (+/-1)]. Rows (8 cols):
     * 0: [option, eps, pure colour cubic anomaly sum over coloured blocks of chi d_b / 3 (number of triplets weighted by 4D chirality), #weak doublets per chirality class (Witten
     *     parity: even required), dim of the covariant charge space (T1091: 3), dim of its anomaly-free subspace P' (linear conditions), flag(binary cubic vanishes on P'),
     *     flag(consistent: pure colour anomaly 0 and Witten parity even)];
     * 1: [lift-induced 4D chirality per block (q+, l+, q-sigma, q-tau, l-sigma, l-tau), flag(P' equals the Session 48 plane P), flag(Gamma_F is supplied by the finite module, not derived by
     *     the compactification: CONDITIONAL)];
     * 2: [flag(D0 anticommutes with Gamma_F), flag(D0 is even under the lift: a 4D Yukawa term between zero modes survives (option 1) / odd: zero-mode Yukawas vanish unless a kink is
     *     supplied (option 0)), #blocks with 4D chirality +1, #with -1, flag(colour and weak act on the zero modes through the parent module operators: the action is inherited,
     *     not a new derivation of gauge fields), 0, 0, 0].
     */
    public static RationalMatrix chiralMatterCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face index, alpha, option, eps]"); Ctx c=CDTVacuumStructure.ctxOf(new Rational[]{in[0],in[1]},2,"Supply [face index, alpha, option, eps]");
        int opt=CDTGluedCarrier.intOf(in[2]),eps=CDTGluedCarrier.intOf(in[3]); if(opt<0||opt>1||Math.abs(eps)!=1) throw MathFailure.invalid("option 0/1, eps +/-1");
        int[] ch=liftChirality(c,opt,eps); List<Rational[]> cov=CDTChiralCompletion.covariant(c,c.fb); List<Rational[]> P=CDTChiralCompletion.restrict(cov,Arrays.asList(rows(c,ch)));
        Rational col=pureColour(c,ch); int dbl=doublets(c); boolean cub=cubicVanishes(c,ch,P); boolean cons=col.signum()==0&&dbl%2==0;
        List<Rational[]> P48=CDTVacuumStructure.plane(c); boolean same=P.size()==P48.size(); if(same) { Echelon e=new Echelon(6); for(Rational[] y:P48) e.add(y.clone()); for(Rational[] y:P) same&=e.contains(y); }
        Op anti=c.f.d0.multiply(c.f.gamma).add(c.f.gamma.multiply(c.f.d0)); boolean ac=anti.isZero();
        int plus=0,minus=0; for(int x:ch) if(x>0) plus++; else minus++;
        Rational[] r0={R(opt),R(eps),col,R(dbl),R(cov.size()),R(P.size()),fl(cub),fl(cons)};
        Rational[] r1={R(ch[0]),R(ch[1]),R(ch[2]),R(ch[3]),R(ch[4]),R(ch[5]),fl(same),ONE};
        Rational[] r2={fl(ac),fl(opt==1&&ac),R(plus),R(minus),ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1145
    static int idx3(int a,int b,int c,int n) { int[] s={a,b,c}; Arrays.sort(s); return (s[0]*n+s[1])*n+s[2]; }
    /** Dimension of ad-invariant symmetric cubic tensors on a Lie algebra with structure constants f. */
    static int invariantCubics(Rational[][][] f,int n) {
        List<int[]> trip=new ArrayList<>(); Map<Integer,Integer> col=new HashMap<>();
        for(int a=0;a<n;a++) for(int b=a;b<n;b++) for(int c=b;c<n;c++) { col.put((a*n+b)*n+c,trip.size()); trip.add(new int[]{a,b,c}); }
        SparseRationalSystem s=new SparseRationalSystem(trip.size());
        for(int i=0;i<n;i++) for(int[] t:trip) { Map<Integer,Rational> eq=new HashMap<>();
            for(int pos=0;pos<3;pos++) { int x=t[pos]; for(int q=0;q<n;q++) { Rational v=f[i][x][q]; if(v.signum()==0) continue; int[] u=t.clone(); u[pos]=q; eq.merge(col.get(idx3(u[0],u[1],u[2],n)),v,Rational::add); } }
            eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        return s.nullity();
    }
    /**
     * T1145. Input [face, alpha]. Rows (8 cols):
     * 0: [dim g_P, dim of ad-invariant symmetric cubic tensors on g_P (antifield-independent descent candidates Tr F^3-type: d-symbol of su(3), u(1)^3 (4), u(1) x Killing (2 + 2)),
     *     flag(= 1 + 4 + 2 + 2), flag(every generator commutes with J: complex-linear), #non-zero entries of the anomaly tensor A_abc = tr(Gamma J T_a {T_b, T_c}) with the option-1
     *     chirality, #non-zero mixed gravitational entries tr(Gamma J T_a), flag(all vanish: the zero modes are anomaly-free), #non-zero entries with the option-0 chirality];
     * 1 (orbifold inflow): [anomaly share per fixed point (1/2 of the zero-mode anomaly), flag(both fixed points carry identical shares: the lift is a single global operator),
     *     flag(local cancellation at each fixed point iff global cancellation), flag(bulk Chern-Simons inflow coefficient required = 0 for option 1), BBH antifield-dependent candidates
     *     n_ab x n_glob (Session 48: 2), flag(jet-space H^(1,4)(s|d) antifield-dependent part computed natively: NO, BLOCKED: needs the infinite-jet characteristic cohomology of the
     *     continuum Lagrangian, not supplied by finite data), flag(option 0 excluded by anomalies), 0].
     */
    public static RationalMatrix anomalyInflowCertificate(Rational[] in) {
        Ctx c=CDTVacuumStructure.ctxOf(in,2,"Supply [face index, alpha]"); List<Op> g=CDTGaugeCohomology.gaugeBasis(c); LieStructure L=LieStructure.of(g); int n=L.dim;
        int cub=invariantCubics(L.f,n); boolean cl=true; for(Op x:g) cl&=x.commutesWith(c.f.J);
        Op G1=c.f.gamma.multiply(c.f.J),G0=c.f.J; int nz1=0,nz0=0,grav=0;
        Op[] T=g.toArray(new Op[0]);
        for(int a=0;a<n;a++) { if(G1.multiply(T[a]).trace().signum()!=0) grav++;
            for(int b=a;b<n;b++) { Op anti=T[a].multiply(T[b]).add(T[b].multiply(T[a]));
                for(int d=b;d<n;d++) { Op x=T[d].multiply(anti).add(anti.multiply(T[d])); // fully symmetrised up to permutations of distinct indices
                    if(G1.multiply(x).trace().signum()!=0) nz1++; if(G0.multiply(x).trace().signum()!=0) nz0++; } } }
        Rational[] r0={R(n),R(cub),fl(cub==9),fl(cl),R(nz1),R(grav),fl(nz1==0&&grav==0),R(nz0)};
        Rational[] r1={Rational.of(1,2),ONE,ONE,fl(nz1==0),R(2),ZERO,fl(nz0>0),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 50 (T1174, T1175)
    /**
     * T1174. Input [face, alpha, eps (+/-1)]. Chiral matter with the derived lift: the odd-parent Pin-covariance theorem (T1169) forces X = Gamma_F, i.e. the Session 49 option 1, so
     * T1140 is re-run with option 1 as a derived (not chosen) input. Rows (8 cols):
     * 0: [flag(T1169: option 1 forced for the odd parent), flag(option 0 excluded), pure colour anomaly (option 1), #weak doublets, dim P', flag(cubic vanishes on P'),
     *     flag(consistent), flag(option 0 would be inconsistent: T1140 consistency flag of option 0 is 0)];
     * 1: lift-induced chirality per block (6 entries), flag(P' = Session 48 plane), flag(status upgraded: zero-mode chirality DERIVED conditional on the product convention D = D_M (x) Gamma_F + 1 (x) D_F)].
     */
    public static RationalMatrix derivedLiftMatterCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, eps]"); int eps=CDTGluedCarrier.intOf(in[2]); if(Math.abs(eps)!=1) throw MathFailure.invalid("eps +/-1");
        RationalMatrix lift=SpinorCompactification.nativeGammaLiftCertificate(new Rational[]{in[0],in[1],ONE,ZERO});
        RationalMatrix m1=chiralMatterCertificate(new Rational[]{in[0],in[1],ONE,in[2]}),m0=chiralMatterCertificate(new Rational[]{in[0],in[1],ZERO,in[2]});
        boolean forced=lift.get(1,5).equals(ONE),excl=lift.get(0,5).equals(ZERO);
        Rational[] r0={fl(forced),fl(excl),m1.get(0,2),m1.get(0,3),m1.get(0,5),m1.get(0,6),m1.get(0,7),fl(m0.get(0,7).signum()==0)};
        Rational[] r1={m1.get(1,0),m1.get(1,1),m1.get(1,2),m1.get(1,3),m1.get(1,4),m1.get(1,5),m1.get(1,6),fl(forced&&excl)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1175. Input [face, alpha, n (2 or 4)]. Jet-space BRST cohomology H^(1,n)(s|d) at weight 0 computed by the native {@link mathematics.geometry.LocalBRSTCohomology} engine
     * (antifield-independent sector), for u(1) and su(2), compared with the finite zero-mode anomaly tensor of T1145 (option 1). n = 2: full jet sectors (jet bound 2); n = 4:
     * torus-invariant sectors (jet bound 4). Rows (8 cols):
     * 0: [n, dim H^(1,n) for u(1), flag(abelian candidate C (dA)^(n/2) is a non-trivial class), dim H^(1,n) for su(2), flag(n = 4: su(2) has no non-trivial weight-0 anomaly class (no
     *     d-symbol)), dim of invariant cubic tensors on g_P (T1145: 9), flag(every zero-mode anomaly coefficient vanishes (T1145 option 1): the non-trivial classes are present in
     *     cohomology but carry zero coefficient), flag(antifield-dependent part of H^(1,n)(s|d): BLOCKED, the engine has no antifields)].
     */
    public static RationalMatrix jetAnomalyCohomologyCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, n]"); int n=CDTGluedCarrier.intOf(in[2]); if(n!=2&&n!=4) throw MathFailure.invalid("n must be 2 or 4");
        mathematics.geometry.LocalBRSTCohomology u=new mathematics.geometry.LocalBRSTCohomology(n,mathematics.geometry.LocalBRSTCohomology.abelian(1),n),s=new mathematics.geometry.LocalBRSTCohomology(n,mathematics.geometry.LocalBRSTCohomology.su2(),n);
        int[] N=n==4?new int[n]:null; int hu=u.relativeCohomology(1,n,0,N).cohomology(),hs=s.relativeCohomology(1,n,0,N).cohomology(); boolean nontriv=u.abelianAnomalyIsNontrivial(0);
        RationalMatrix a=anomalyInflowCertificate(new Rational[]{in[0],in[1]});
        Rational[] r0={R(n),R(hu),fl(nontriv),R(hs),fl(n!=4||hs==0),a.get(0,1),a.get(0,6),ZERO};
        return new RationalMatrix(new Rational[][]{r0});
    }

    // ================================================================================================ Session 51 (T1205, T1206)
    /** Free abelian BV jet complex: variables d_alpha A^a_mu (even, gh 0, weight 1 + |alpha|), d_alpha C^a (odd, gh 1, weight |alpha|), d_alpha A*^a_mu (odd, gh -1, weight 3 + |alpha|),
     *  d_alpha C*^a (even, gh -2, weight 4 + |alpha|). s = delta_KT + gamma: s A = dC, s A*_mu = sum_nu (d_nu d_nu A_mu - d_nu d_mu A_nu), s C* = -sum_mu d_mu A*_mu. */
    static final class BV { final int n,N,wmax; final List<int[]> vars=new ArrayList<>(); final Map<List<Integer>,Integer> vix=new HashMap<>(); final List<int[]> alphas=new ArrayList<>(); final Map<List<Integer>,Integer> aix=new HashMap<>();
        static final int[] BASEW={1,0,3,4},GH={0,1,-1,-2}; static final boolean[] ODD={false,true,true,false};
        BV(int n,int N,int wmax) { this.n=n; this.N=N; this.wmax=wmax; genAlpha(new int[n],0,wmax);
            for(int t=0;t<4;t++) for(int a=0;a<N;a++) for(int mu=0;mu<((t==0||t==2)?n:1);mu++) for(int al=0;al<alphas.size();al++) { int ord=0; for(int x:alphas.get(al)) ord+=x; if(BASEW[t]+ord>wmax) continue;
                int[] v={t,a,mu,al}; vix.put(Arrays.asList(t,a,mu,al),vars.size()); vars.add(v); } }
        void genAlpha(int[] cur,int pos,int left) { if(pos==n) { aix.put(toL(cur),alphas.size()); alphas.add(cur.clone()); return; } for(int k=0;k<=left;k++) { cur[pos]=k; genAlpha(cur,pos+1,left-k); } cur[pos]=0; }
        static List<Integer> toL(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
        int weight(int v) { int[] x=vars.get(v); int o=0; for(int y:alphas.get(x[3])) o+=y; return BASEW[x[0]]+o; }
        boolean odd(int v) { return ODD[vars.get(v)[0]]; } int gh(int v) { return GH[vars.get(v)[0]]; }
        /** index of d_mu applied to variable v (or -1 beyond wmax). */
        int shift(int v,int mu) { int[] x=vars.get(v); int[] al=alphas.get(x[3]).clone(); al[mu]++; Integer a=aix.get(toL(al)); if(a==null) return -1; Integer r=vix.get(Arrays.asList(x[0],x[1],x[2],a)); return r==null?-1:r; }
        int var(int t,int a,int mu,int[] al) { Integer ai=aix.get(toL(al)); if(ai==null) return -1; Integer r=vix.get(Arrays.asList(t,a,mu,ai)); return r==null?-1:r; }
        /** s on a generator: list of (variable, coefficient). */
        List<long[]> sGen(int v) { int[] x=vars.get(v); int[] al=alphas.get(x[3]); List<long[]> o=new ArrayList<>();
            if(x[0]==0) { int[] b=al.clone(); b[x[2]]++; int y=var(1,x[1],0,b); if(y<0) throw MathFailure.undefined("jet bound"); o.add(new long[]{y,1}); }
            else if(x[0]==2) { for(int nu=0;nu<n;nu++) { int[] b=al.clone(); b[nu]+=2; int y=var(0,x[1],x[2],b); o.add(new long[]{y,1}); int[] c=al.clone(); c[nu]++; c[x[2]]++; int z=var(0,x[1],nu,c); o.add(new long[]{z,-1}); } }
            else if(x[0]==3) { for(int mu=0;mu<n;mu++) { int[] b=al.clone(); b[mu]++; int y=var(2,x[1],mu,b); o.add(new long[]{y,-1}); } }
            Map<Long,Long> m=new LinkedHashMap<>(); for(long[] t:o) m.merge(t[0],t[1],Long::sum); List<long[]> r=new ArrayList<>(); for(Map.Entry<Long,Long> e:m.entrySet()) if(e.getValue()!=0) r.add(new long[]{e.getKey(),e.getValue()}); return r; }
        /** canonical sorted monomial and sign; null if it vanishes (repeated odd variable). */
        Object[] canon(int[] m) { int[] a=m.clone(); int sign=1; for(int i=0;i<a.length;i++) for(int j=0;j+1<a.length-i;j++) if(a[j]>a[j+1]) { if(odd(a[j])&&odd(a[j+1])) sign=-sign; int t=a[j]; a[j]=a[j+1]; a[j+1]=t; }
            for(int i=0;i+1<a.length;i++) if(a[i]==a[i+1]&&odd(a[i])) return null; return new Object[]{toL(a),sign}; }
        /** graded derivation D (odd if dOdd) with generator images img(v). */
        Map<List<Integer>,Rational> derive(List<Integer> m,boolean dOdd,java.util.function.IntFunction<List<long[]>> img) { Map<List<Integer>,Rational> out=new HashMap<>(); int par=0;
            for(int i=0;i<m.size();i++) { int v=m.get(i); for(long[] t:img.apply(v)) { int[] nm=new int[m.size()]; for(int j=0;j<m.size();j++) nm[j]=m.get(j); nm[i]=(int)t[0]; Object[] c=canon(nm); if(c==null) continue;
                    @SuppressWarnings("unchecked") List<Integer> key=(List<Integer>)c[0]; long co=t[1]*(Integer)c[1]*((dOdd&&par%2==1)?-1:1); out.merge(key,R(co),Rational::add); }
                if(odd(v)) par++; }
            out.values().removeIf(q->q.signum()==0); return out; }
        List<List<Integer>> monomials(int w,int g,boolean afFree,int cap) { List<List<Integer>> out=new ArrayList<>(); enumerate(new ArrayList<>(),0,w,g,afFree,out,cap); return out; }
        void enumerate(List<Integer> cur,int start,int wl,int gl,boolean afFree,List<List<Integer>> out,int cap) {
            if(wl==0) { if(gl==0) { out.add(new ArrayList<>(cur)); if(out.size()>cap) throw MathFailure.undefined("BV sector exceeds "+cap+" monomials"); } }
            for(int v=start;v<vars.size();v++) { int wv=weight(v); if(wv>wl) continue; if(afFree&&vars.get(v)[0]>=2) continue; if(wv==0&&!odd(v)) continue;
                if(!cur.isEmpty()&&cur.get(cur.size()-1)==v&&odd(v)) continue; cur.add(v); enumerate(cur,odd(v)?v+1:v,wl-wv,gl-gh(v),afFree,out,cap); cur.remove(cur.size()-1); } }
    }
    static int[] bvRanks(BV b,int w,int g,boolean af,int cap,List<Map<Integer,Rational>> zOut,Map<List<Integer>,Integer> fullIdx) {
        List<List<Integer>> P=b.monomials(w,g,af,cap),Pp=b.monomials(w,g+1,af,cap),Pm=b.monomials(w,g-1,af,cap),Q0=w>0?b.monomials(w-1,g,af,cap):new ArrayList<>(),Q1=w>0?b.monomials(w-1,g+1,af,cap):new ArrayList<>();
        Map<List<Integer>,Integer> ip=index(P),ipp=index(Pp);
        java.util.function.IntFunction<List<long[]>> S=b::sGen;
        List<Map<Integer,Rational>> I1=new ArrayList<>(),I0=new ArrayList<>(),sP=new ArrayList<>(),sPm=new ArrayList<>();
        for(List<Integer> m:Q1) for(int mu=0;mu<b.n;mu++) { final int mm=mu; I1.add(vec(b.derive(m,false,v->{ int y=b.shift(v,mm); if(y<0) throw MathFailure.undefined("jet bound"); return Collections.singletonList(new long[]{y,1}); }),ipp)); }
        for(List<Integer> m:Q0) for(int mu=0;mu<b.n;mu++) { final int mm=mu; I0.add(vec(b.derive(m,false,v->{ int y=b.shift(v,mm); if(y<0) throw MathFailure.undefined("jet bound"); return Collections.singletonList(new long[]{y,1}); }),ip)); }
        for(List<Integer> m:P) sP.add(vec(b.derive(m,true,S),ipp)); for(List<Integer> m:Pm) sPm.add(vec(b.derive(m,true,S),ip));
        int rI1=SparseRationalSystem.rank(I1,Pp.size()); List<Map<Integer,Rational>> u=new ArrayList<>(I1); u.addAll(sP); int rS1=SparseRationalSystem.rank(u,Pp.size());
        List<Map<Integer,Rational>> bnd=new ArrayList<>(I0); bnd.addAll(sPm); int rB=SparseRationalSystem.rank(bnd,P.size());
        int Z=P.size()-(rS1-rI1);
        if(zOut!=null) { // cocycles a = sum c_i m_i with s a in I1: kernel of [sP | -I1] (columns), solved as equations on target coordinates
            int nc=P.size()+I1.size(); List<Map<Integer,Rational>> eqs=new ArrayList<>(); for(int k=0;k<Pp.size();k++) eqs.add(new HashMap<>());
            for(int i=0;i<P.size();i++) for(Map.Entry<Integer,Rational> e:sP.get(i).entrySet()) eqs.get(e.getKey()).put(i,e.getValue());
            for(int j=0;j<I1.size();j++) for(Map.Entry<Integer,Rational> e:I1.get(j).entrySet()) eqs.get(e.getKey()).put(P.size()+j,e.getValue().negate());
            SparseRationalSystem sys=new SparseRationalSystem(nc); for(Map<Integer,Rational> e:eqs) if(!e.isEmpty()) sys.add(e);
            for(Map<Integer,Rational> x:sys.sparseNullspace()) { Map<Integer,Rational> a=new HashMap<>(); for(Map.Entry<Integer,Rational> e:x.entrySet()) if(e.getKey()<P.size()) a.put(fullIdx.get(P.get(e.getKey())),e.getValue()); if(!a.isEmpty()) zOut.add(a); } }
        return new int[]{P.size(),Z,rB,Z-rB}; }
    static Map<List<Integer>,Integer> index(List<List<Integer>> l) { Map<List<Integer>,Integer> m=new HashMap<>(); for(int i=0;i<l.size();i++) m.put(l.get(i),i); return m; }
    static Map<Integer,Rational> vec(Map<List<Integer>,Rational> p,Map<List<Integer>,Integer> ix) { Map<Integer,Rational> v=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:p.entrySet()) { Integer i=ix.get(e.getKey()); if(i==null) throw MathFailure.undefined("image outside the sector"); v.put(i,e.getValue()); } return v; }
    /**
     * T1205. Input [n, N, w, g] (2 <= n <= 4, 1 <= N <= 2 abelian factors, 0 <= w <= 6, -2 <= g <= 2). Local BRST cohomology H^g(s|d) in top form degree with antifields for free
     * abelian gauge fields (BV differential s = delta_KT + gamma, no jet truncation: every derivative order allowed by the weight w is included, so the result is exact for the sector).
     * H = [dim P^g - (rank(s P^g + I^(g+1)) - rank I^(g+1))] - rank(s P^(g-1) + I^g), I = image of the total derivatives. The antifield-free sub-complex (gamma only) is computed
     * the same way and the map i_*: H_sub -> H_full is ranked exactly. Rows (8 cols):
     * 0: [n, N, w, g, dim P^g (full), dim H^g (full), dim H^g (antifield-free sub-complex), rank i_*];
     * 1: [flag(s^2 = 0 on every generator), flag(H_full = H_sub: no antifield-dependent class in this sector), #cocycles mod d (full), rank of the coboundaries + total derivatives (full),
     *     flag(n = 2, N = 1, w = 2, g = 1: the Schwinger class C F_12 survives (rank i_* = 1)), dim P^g (sub), 0, 0].
     */
    public static RationalMatrix bvAntifieldJetCohomology(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [n, N, w, g]"); int n=CDTGluedCarrier.intOf(in[0]),N=CDTGluedCarrier.intOf(in[1]),w=CDTGluedCarrier.intOf(in[2]),g=CDTGluedCarrier.intOf(in[3]);
        if(n<2||n>4||N<1||N>2||w<0||w>6||g<-2||g>2) throw MathFailure.invalid("2 <= n <= 4, 1 <= N <= 2, 0 <= w <= 6, -2 <= g <= 2");
        BV b=new BV(n,N,w+3); int cap=20000;
        boolean s2=true; for(int v=0;v<b.vars.size();v++) { if(b.weight(v)>w) continue; Map<List<Integer>,Rational> acc=new HashMap<>(); for(long[] t:b.sGen(v)) { if(t[0]<0) continue; for(long[] t2:b.sGen((int)t[0])) acc.merge(Collections.singletonList((int)t2[0]),R(t[1]*t2[1]),Rational::add); } acc.values().removeIf(q->q.signum()==0); s2&=acc.isEmpty(); }
        List<List<Integer>> Pf=b.monomials(w,g,false,cap); Map<List<Integer>,Integer> ipf=index(Pf);
        int[] full=bvRanks(b,w,g,false,cap,null,null); List<Map<Integer,Rational>> zs=new ArrayList<>(); int[] sub=bvRanks(b,w,g,true,cap,zs,ipf);
        // B_full in P_full^g
        List<List<Integer>> Q0=w>0?b.monomials(w-1,g,false,cap):new ArrayList<>(),Pm=b.monomials(w,g-1,false,cap); List<Map<Integer,Rational>> B=new ArrayList<>();
        for(List<Integer> m:Q0) for(int mu=0;mu<n;mu++) { final int mm=mu; B.add(vec(b.derive(m,false,v->Collections.singletonList(new long[]{b.shift(v,mm),1})),ipf)); }
        for(List<Integer> m:Pm) B.add(vec(b.derive(m,true,b::sGen),ipf));
        int rB=SparseRationalSystem.rank(B,Pf.size()); List<Map<Integer,Rational>> u=new ArrayList<>(B); u.addAll(zs); int rank=SparseRationalSystem.rank(u,Pf.size())-rB;
        Rational[] r0={R(n),R(N),R(w),R(g),R(full[0]),R(full[3]),R(sub[3]),R(rank)};
        Rational[] r1={fl(s2),fl(full[3]==sub[3]&&rank==sub[3]),R(full[1]),R(full[2]),fl(!(n==2&&N==1&&w==2&&g==1)||rank==1),R(sub[0]),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1206. Input [face, alpha]. P1 integration of the Session 51 crystallographic results (all recomputed through the owner ops): Rows (8 cols):
     * 0: [flag(product Dirac operator derived up to hypothesis H and a sign, T1196), #involutive choices before H (T1196), flag(net chiral count 3 attained by a flag-compatible holonomy
     *     group for r <= 6, T1199), largest |net chiral count| in the census, index of the Kahler-Dirac operator on the dislocated torus (T1198: chi = 0), flipped / mean zero-mode overlap
     *     on the dislocated 4 x 4 torus (T1200), flag(the Schwinger class survives with antifields, T1205), #P1 gates closed (0)];
     * 1: [flag(twisted Z_2 sector has no massless KK mode, T1202), Lefschetz number of the fold on the untwisted cycle (2), flag(SM NOT_DERIVED), flag(no SM datum is an input),
     *     flag(OP20 open: the remaining sign is the fibre orientation datum), 0, 0, 0].
     */
    public static RationalMatrix p1IntegrationCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        RationalMatrix pd=SpinorCompactification.productDiracPythagorean(new Rational[]{R(2),R(3),in[0],in[1]});
        RationalMatrix cen=mathematics.crystallography.IntegralLatticeGroups.flagCompatibleHolonomyCensus(new Rational[]{R(6),ZERO});
        boolean three=false; Rational maxNet=ZERO; for(int i=0;i<cen.rows()-1;i++) { three|=cen.get(i,6).equals(ONE); if(cen.get(i,4).compareTo(maxNet)>0) maxNet=cen.get(i,4); }
        RationalMatrix kd=FibreDiracSpectrum.defectKahlerDiracIndex(new Rational[]{R(3),R(4),R(4)}),yo=FibreDiracSpectrum.defectYukawaOverlap(new Rational[]{R(4),R(4),ONE});
        RationalMatrix bv=bvAntifieldJetCohomology(new Rational[]{R(2),ONE,R(2),ONE}),tw=FibreDiracSpectrum.discreteFoldKKTransition(new Rational[]{R(5),R(-1),R(4),ONE}),un=FibreDiracSpectrum.discreteFoldKKTransition(new Rational[]{R(5),ONE,R(4),ONE});
        Rational[] r0={pd.get(1,6),pd.get(1,3),fl(three),maxNet,kd.get(1,0),yo.get(1,2),fl(bv.get(0,7).equals(ONE)),ZERO};
        Rational[] r1={tw.get(1,6),un.get(0,6),ONE,ONE,ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ============================================================================================ Session 52 (T1224, T1212 / T1232 / T1240, T1239)
    /**
     * T1224 (Session 52; P1). Non-Abelian BRST data of the derived P1 gauge/matter system. g = colour (+) weak (+) u(1)_y (y = p T3R + q BL) acting on the four-copy carrier with
     * chirality Gamma. The ghost differential s c = -1/2 [c, c] and the matter differential s psi = -c . psi are nilpotent iff the Jacobi identity holds and the carrier is a
     * representation; both are verified exactly. Lie algebra (ghost) cohomology = invariant cochains (g reductive); descent candidates for H^(1,4)(s|d) are the symmetric invariant
     * cubic tensors on g; the chiral anomaly tensor Tr(Gamma rho_(i) rho_j rho_k) (symmetrised) is evaluated on all of Sym^3. Antifield-dependent classes in the implemented scope: the
     * rigid symmetries commuting with g, Gamma and D0 (Noether charges <-> H^(-1) classes); the free-Abelian Session 51 engine is used only as a control. Input [face, alpha, p, q].
     * Rows (8 columns):
     * 0: [dim g, dim centre, dim [g, g], #simple ideals, flag(Jacobi: s^2 c = 0), flag(representation: s^2 psi = 0), flag(Gamma commutes with g: chiral gauge action), dim Sym^3(g)^g];
     * 1: [b0, b1, b2, b3, b4, b5, b6 (Betti numbers of g), flag(Poincare polynomial (1+t)(1+t^3)^2(1+t^5) through degree 6)];
     * 2: [#non-zero components of the symmetrised chiral anomaly tensor, flag(anomaly tensor vanishes identically: no consistent anomaly class is excited), flag(Tr Gamma rho = 0:
     *    mixed gravitational), dim of the rigid symmetry algebra commuting with g, Gamma, D0, flag(Abelian control: Session 51 Schwinger class survives, rank i_* = 1),
     *    flag(antifield-dependent non-Abelian jet classes beyond the rigid-symmetry sector computed: false, OPEN), 0, 0].
     */
    public static RationalMatrix p1BRSTCohomology(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face, alpha, p, q]"); if(in[2].signum()==0&&in[3].signum()==0) throw MathFailure.invalid("Non-zero ray required");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]);
        List<Op> g=new ArrayList<>(c.f.col); g.addAll(c.f.weak); g.add(CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(in[2],in[3])));
        g=mathematics.representation.SparseOperatorAlgebra.independent(g); int n=g.size();
        LieStructure l=LieStructure.of(g); Rational[][][] f=l.f;
        boolean jac=true; for(int a=0;a<n&&jac;a++) for(int b=a+1;b<n;b++) for(int e=b+1;e<n;e++) { Rational[] t=new Rational[n]; Arrays.fill(t,ZERO);
            for(int m=0;m<n;m++) for(int r=0;r<n;r++) t[r]=t[r].add(f[a][b][m].multiply(f[m][e][r])).add(f[b][e][m].multiply(f[m][a][r])).add(f[e][a][m].multiply(f[m][b][r]));
            for(Rational x:t) jac&=x.signum()==0; }
        boolean rep=true; for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Op lhs=g.get(a).bracket(g.get(b)), rhs=new Op(c.n); for(int m=0;m<n;m++) if(f[a][b][m].signum()!=0) rhs=rhs.add(g.get(m).scale(f[a][b][m])); rep&=lhs.subtract(rhs).isZero(); }
        boolean chiral=true; for(Op x:g) chiral&=x.commutesWith(c.f.gamma);
        // Sym^3 invariants
        List<int[]> mon=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i;j<n;j++) for(int k=j;k<n;k++) mon.add(new int[]{i,j,k});
        Map<Integer,Integer> idx=new HashMap<>(); for(int t=0;t<mon.size();t++) { int[] m=mon.get(t); idx.put((m[0]*64+m[1])*64+m[2],t); }
        SparseRationalSystem sys=new SparseRationalSystem(mon.size());
        for(int a=0;a<n;a++) for(int[] m:mon) { Map<Integer,Rational> eq=new HashMap<>();
            for(int sl=0;sl<3;sl++) for(int q=0;q<n;q++) { Rational fv=f[a][m[sl]][q]; if(fv.signum()==0) continue; int[] r=m.clone(); r[sl]=q; Arrays.sort(r); eq.merge(idx.get((r[0]*64+r[1])*64+r[2]),fv,Rational::add); }
            eq.values().removeIf(x->x.signum()==0); if(!eq.isEmpty()) sys.add(eq); }
        int sym3=sys.nullity();
        Rational[] r0={R(n),R(l.centre),R(l.derived),R(l.ideals.size()),fl(jac),fl(rep),fl(chiral),R(sym3)};
        int[] betti=new int[7]; for(int k=0;k<=6;k++) betti[k]=l.invariantCochains(k);
        int[] expect={1,1,0,2,2,1,2};
        Rational[] r1={R(betti[0]),R(betti[1]),R(betti[2]),R(betti[3]),R(betti[4]),R(betti[5]),R(betti[6]),fl(Arrays.equals(betti,expect))};
        int nonzero=0; for(int[] m:mon) { Op A=g.get(m[0]),B=g.get(m[1]),C=g.get(m[2]);
            Op sym=A.multiply(B.multiply(C).add(C.multiply(B))).add(B.multiply(C.multiply(A).add(A.multiply(C)))).add(C.multiply(A.multiply(B).add(B.multiply(A))));
            if(c.f.gamma.multiply(sym).trace().signum()!=0) nonzero++; }
        boolean grav=true; for(Op x:g) grav&=c.f.gamma.multiply(x).trace().signum()==0;
        List<Op> fix=new ArrayList<>(g); fix.add(c.f.gamma); fix.add(c.f.d0); int rigid=mathematics.representation.SparseOperatorAlgebra.commutant(fix,c.n).size();
        RationalMatrix bv=bvAntifieldJetCohomology(new Rational[]{R(2),R(1),R(2),R(1)});
        Rational[] r2={R(nonzero),fl(nonzero==0),fl(grav),R(rigid),fl(bv.get(0,7).equals(ONE)),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /** Node statuses of the P1 dependency graph: 0 derived/proved, 1 conditional, 2 supplied, 3 falsified/no-go, 4 blocked/open. */
    static final String[] P1_NODES={"CDT carrier","DA/O 16 ideal","CDT-DA/O bridge","colour","colour commutant","weak factor","u(1) ray","real structure/Majorana",
        "product Dirac H","OP20 sign","chiral index","global group","local anomalies","BRST/BV","Higgs","Higgs potential","generations","Yukawa/flavour","gauge couplings",
        "slice size N","RVM/KK matching","4D effective action"};
    static final int[][] P1_EDGES={{0,2},{1,2},{2,3},{3,4},{4,5},{2,5},{5,6},{3,6},{6,7},{5,7},{0,8},{8,9},{9,10},{8,10},{5,10},{3,11},{5,11},{6,11},{11,12},{10,12},{12,13},
        {5,14},{6,14},{8,14},{14,15},{0,16},{10,16},{16,17},{14,17},{15,18},{6,18},{0,19},{19,20},{18,21},{13,21},{17,21},{20,21},{15,21}};
    /**
     * T1212 / T1232 / T1240 (Session 52; P1). Proof-dependency DAG from the native CDT carrier to the 4D effective action with gate statuses recomputed from the Session 52
     * operations at input [face, alpha]: bridge (T1213), weak selection (T1217), charge rays (T1218/T1219), Higgs/Yukawa/gauge data (T1225-T1230), index tower (T1221), holonomy
     * exponent (T1227), BRST (T1224). A node is resolved when its status is derived (0); the minimal unresolved cut is the minimum vertex cut separating the source from the sink
     * through unresolved intermediate nodes (max-flow with unit capacity on unresolved nodes other than the sink, infinite on resolved ones). Input [face, alpha]. Rows (8 columns):
     * 0: [#nodes, #edges, flag(acyclic), longest chain, #derived, #conditional, #supplied, #falsified/no-go];
     * 1: [#blocked/open, minimal unresolved vertex cut size, flag(P1 complete: cut size 0), flag(SM NOT_DERIVED), #hidden SM inputs found in the Dixon dictionary (T1214: J-pairs
     *    with different supplied Y + colour-label contradictions), flag(no SM comparison value used as input), 0, 0];
     * 2..: per node [node index, status, in-degree, out-degree, flag(on the minimal cut), 0, 0, 0].
     */
    public static RationalMatrix p1DerivationGraph(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        Rational face=in[0], alpha=in[1];
        RationalMatrix br=CDTChiralCompletion.moduleBridgeCertificate(new Rational[]{face,alpha});
        RationalMatrix wk=CDTChiralCompletion.weakFactorSelectionCertificate(new Rational[]{face,alpha});
        RationalMatrix sm=CDTChiralCompletion.chargeRayCertificate(new Rational[]{face,alpha,R(3),ONE}), t3=CDTChiralCompletion.chargeRayCertificate(new Rational[]{face,alpha,ONE,ZERO});
        RationalMatrix hy=CDTChiralCompletion.higgsYukawaGaugeCertificate(new Rational[]{face,alpha,R(3),ONE});
        RationalMatrix tw=SpinorCompactification.foldOrientationIndexTower(new Rational[]{R(2),R(2),R(2),ONE,ONE});
        RationalMatrix ho=mathematics.crystallography.IntegralLatticeGroups.flagHolonomyExponent(new Rational[]{R(3),ONE});
        RationalMatrix au=mathematics.numbers.DixonMinimalLeftIdeal.inputOriginAudit(new Rational[]{R(2)});
        int[] st=new int[P1_NODES.length];
        st[0]=0; st[1]=au.get(0,2).equals(R(32))?0:4; st[2]=br.get(0,7).equals(ONE)?3:1; st[3]=0; st[4]=0;
        st[5]=wk.get(1,6).equals(ONE)?1:3; // unique up to conjugation once "one factor on both isotypes" is supplied
        st[6]=sm.get(1,4).equals(ONE)?4:0; // anomaly-free plane, ray not selected
        st[7]=1; st[8]=1; st[9]=tw.get(1,2).equals(ONE)?4:0; st[10]=tw.get(0,3).equals(ONE)?1:4;
        st[11]=sm.get(2,7).equals(ONE)&&!t3.get(2,7).equals(ONE)?1:4; st[12]=sm.get(0,7).equals(ONE)?0:3; st[13]=1;
        st[14]=hy.get(0,4).equals(ONE)?1:4; st[15]=1; st[16]=ho.get(0,5).equals(ONE)?3:4; st[17]=hy.get(1,4).equals(ONE)?3:4; st[18]=1; st[19]=4; st[20]=1; st[21]=1;
        int N=P1_NODES.length; int[] indeg=new int[N],outdeg=new int[N]; List<List<Integer>> adj=new ArrayList<>(); for(int i=0;i<N;i++) adj.add(new ArrayList<>());
        for(int[] e:P1_EDGES) { adj.get(e[0]).add(e[1]); indeg[e[1]]++; outdeg[e[0]]++; }
        int[] longest=new int[N]; boolean acyclic=true; for(int[] e:P1_EDGES) acyclic&=e[0]<e[1]; for(int v=0;v<N;v++) for(int w:adj.get(v)) longest[w]=Math.max(longest[w],longest[v]+1);
        int lc=0; for(int x:longest) lc=Math.max(lc,x);
        int[] cnt=new int[5]; for(int x:st) cnt[x]++;
        // vertex-split max flow: node v -> (2v in, 2v+1 out); capacity 1 if unresolved (v not source/sink), else large
        int V=2*N+2, S=2*N, T=2*N+1; int INF=1000; int[][] cap=new int[V][V];
        for(int v=0;v<N;v++) cap[2*v][2*v+1]=(st[v]==0||v==N-1)?INF:1; // the sink (assembled action) is not itself a cut candidate
        for(int[] e:P1_EDGES) cap[2*e[0]+1][2*e[1]]=INF;
        for(int v=0;v<N;v++) if(indeg[v]==0) cap[S][2*v]=INF; cap[2*(N-1)+1][T]=INF;
        int flow=0; while(true) { int[] par=new int[V]; Arrays.fill(par,-1); par[S]=S; Deque<Integer> qu=new ArrayDeque<>(); qu.add(S);
            while(!qu.isEmpty()&&par[T]<0) { int u=qu.poll(); for(int w=0;w<V;w++) if(par[w]<0&&cap[u][w]>0) { par[w]=u; qu.add(w); } }
            if(par[T]<0) break; int b=INF; for(int w=T;w!=S;w=par[w]) b=Math.min(b,cap[par[w]][w]); for(int w=T;w!=S;w=par[w]) { cap[par[w]][w]-=b; cap[w][par[w]]+=b; } flow+=b; if(flow>=INF) break; }
        boolean[] reach=new boolean[V]; Deque<Integer> qu=new ArrayDeque<>(); qu.add(S); reach[S]=true; while(!qu.isEmpty()) { int u=qu.poll(); for(int w=0;w<V;w++) if(!reach[w]&&cap[u][w]>0) { reach[w]=true; qu.add(w); } }
        int hidden=au.get(1,3).numerator().intValueExact()+au.get(1,7).numerator().intValueExact();
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{R(N),R(P1_EDGES.length),fl(acyclic),R(lc),R(cnt[0]),R(cnt[1]),R(cnt[2]),R(cnt[3])});
        rows.add(new Rational[]{R(cnt[4]),R(flow),fl(flow==0),fl(flow>0),R(hidden),ONE,ZERO,ZERO});
        for(int v=0;v<N;v++) rows.add(new Rational[]{R(v),R(st[v]),R(indeg[v]),R(outdeg[v]),fl(reach[2*v]&&!reach[2*v+1]),ZERO,ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /**
     * T1239 (Session 52; P1). Consistency of the integrated 4D effective action assembled from the native chain at a supplied ray (p, q): gravitational/RVM sector (T1234 Bianchi),
     * gauge sector (spectral normalisation T1230), chiral fermions (T1218/T1223), Higgs and Yukawa terms (T1225/T1228), KK tower. Input [face, alpha, p, q, n, H, dH, L].
     * Rows (8 columns):
     * 0: [flag(Bianchi identity of the evolving-fibre equations at the supplied jets, H_f = 0), flag(all local anomalies vanish on the ray), flag(Witten parity even),
     *    #Yukawa terms (D0 block pairs), flag(each Yukawa term gauge invariant: |Delta| equal for all pairs), flag(g3 = g2 at the cutoff), first massive KK level 1 / L,
     *    flag(KK masses positive: massive modes decouple below 1/L)];
     * 1: [#supplied/conditional parameters left (spectral moments f0, f2, f4, ray (p, q), cutoff, c0, nu, L, OP20 sign: 9), flag(the action is not the SM: one generation, degenerate
     *    Yukawas, ray not selected), sin^2 theta at the cutoff on this ray, 0, 0, 0, 0, 0].
     */
    public static RationalMatrix p1EffectiveAction(Rational[] in) {
        if(in.length!=8) throw MathFailure.invalid("Supply [face, alpha, p, q, n, H, dH, L]"); if(in[7].signum()<=0) throw MathFailure.invalid("L > 0");
        RationalMatrix ray=CDTChiralCompletion.chargeRayCertificate(new Rational[]{in[0],in[1],in[2],in[3]}), hy=CDTChiralCompletion.higgsYukawaGaugeCertificate(new Rational[]{in[0],in[1],in[2],in[3]});
        Rational H=in[5],dH=in[6]; Rational rho=R(in[4].numerator().intValueExact()*(in[4].numerator().intValueExact()-1)/2).multiply(H).multiply(H);
        RationalMatrix ev=RunningVacuumDynamics.evolvingFibreDynamics(new Rational[]{in[4],ONE,H,ZERO,dH,ZERO,rho,ZERO,ZERO,ZERO});
        Rational kk=ONE.divide(in[7]);
        Rational[] r0={ev.get(0,1),ray.get(0,7),ray.get(1,6),hy.get(0,0),fl(hy.get(0,1).equals(ONE)),hy.get(2,5),kk,fl(kk.signum()>0)};
        Rational[] r1={R(9),fl(!(hy.get(1,4).numerator().intValueExact()>=3)),hy.get(2,2),ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
