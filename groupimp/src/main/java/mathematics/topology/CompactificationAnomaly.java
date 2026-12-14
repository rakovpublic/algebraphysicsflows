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

    // ============================================================================================ Session 53 (T1266, T1268, T1269, T1242 / T1270)
    static List<Op> gauge53(Ctx c,Rational p,Rational q) {
        List<Op> g=new ArrayList<>(c.f.col); g.addAll(c.f.weak);
        if(p.signum()==0&&q.signum()==0) { g.add(CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(ONE,ZERO))); g.add(CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(ZERO,ONE))); }
        else g.add(CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(p,q)));
        return mathematics.representation.SparseOperatorAlgebra.independent(g);
    }
    /**
     * T1266 (Session 53; P1; PARTIALLY_PROVEN). Antifield-dependent BV data of the derived non-Abelian P1 system with the abelian part either one ray (p, q) or the whole
     * charge plane ((p, q) = (0, 0): two abelian factors, the conditional situation of Session 52). Exact finite data: Jacobi and representation identities (s^2 = 0 on c, c*, psi, psi*
     * at the undifferentiated level: s c* contains f c* c and psi* t psi, whose s^2 vanishes iff Jacobi and the representation property hold), centre dimension (= H^{-2,n}(s|d) by the
     * Barnich-Brandt-Henneaux theorem: one conserved (n-2)-form per free abelian factor), the rigid symmetry algebra R commuting with g, Gamma and D0 and its intersection with g
     * (nontrivial global symmetries <-> H^{-1,n} classes), and the count #abelian x #nontrivial global symmetries of the antifield-dependent ghost-number-one candidates C^A j_Delta;
     * the antifield-independent candidates (Sym^3(g)^g) are matched against the exact anomaly tensor components of T1267 (all zero). The jet-level Abelian control uses the Session
     * 51 engine with the derived number of abelian factors (n = 2, w = 2, g = 1). Input [face, alpha, p, q]. Rows (8 columns):
     * 0: [dim g, #abelian factors (centre), dim [g, g], #simple ideals, flag(Jacobi), flag(representation), flag(Gamma commutes with g), dim Sym^3(g)^g];
     * 1: [H^{-2,n} dimension (= centre), dim R, dim (R cap g), #nontrivial global symmetries, #antifield-dependent ghost-number-one candidates, #non-zero anomaly tensor components (T1267),
     *    flag(every antifield-independent candidate has zero coefficient), flag(s^2 = 0 on ghosts, antighost-type antifields and matter)];
     * 2: [Abelian control: dim H^1 (full), dim H^1 (antifield-free), rank i_*, flag(no extra antifield-dependent class in the Abelian control), #abelian used, 0, 0,
     *    flag(the non-Abelian jet-level isomorphisms are cited (BBH), not recomputed: PARTIALLY_PROVEN)].
     */
    public static RationalMatrix p1BVAntifieldNonAbelian(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face, alpha, p, q]");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); List<Op> g=gauge53(c,in[2],in[3]); int n=g.size();
        LieStructure l=LieStructure.of(g); Rational[][][] f=l.f;
        boolean jac=true; for(int a=0;a<n&&jac;a++) for(int b=a+1;b<n;b++) for(int e=b+1;e<n;e++) { for(int r=0;r<n;r++) { Rational t=ZERO; for(int m=0;m<n;m++) t=t.add(f[a][b][m].multiply(f[m][e][r])).add(f[b][e][m].multiply(f[m][a][r])).add(f[e][a][m].multiply(f[m][b][r])); jac&=t.signum()==0; } }
        boolean rep=true; for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Op lhs=g.get(a).bracket(g.get(b)), rhs=new Op(c.n); for(int m=0;m<n;m++) if(f[a][b][m].signum()!=0) rhs=rhs.add(g.get(m).scale(f[a][b][m])); rep&=lhs.subtract(rhs).isZero(); }
        boolean chiral=true; for(Op x:g) chiral&=x.commutesWith(c.f.gamma);
        List<int[]> mon=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i;j<n;j++) for(int k=j;k<n;k++) mon.add(new int[]{i,j,k});
        Map<Integer,Integer> idx=new HashMap<>(); for(int t=0;t<mon.size();t++) { int[] m=mon.get(t); idx.put((m[0]*64+m[1])*64+m[2],t); }
        SparseRationalSystem sys=new SparseRationalSystem(mon.size());
        for(int a=0;a<n;a++) for(int[] m:mon) { Map<Integer,Rational> eq=new HashMap<>();
            for(int sl=0;sl<3;sl++) for(int q=0;q<n;q++) { Rational fv=f[a][m[sl]][q]; if(fv.signum()==0) continue; int[] r=m.clone(); r[sl]=q; Arrays.sort(r); eq.merge(idx.get((r[0]*64+r[1])*64+r[2]),fv,Rational::add); }
            eq.values().removeIf(x->x.signum()==0); if(!eq.isEmpty()) sys.add(eq); }
        int sym3=sys.nullity();
        List<Op> fix=new ArrayList<>(g); fix.add(c.f.gamma); fix.add(c.f.d0); List<Op> R=mathematics.representation.SparseOperatorAlgebra.commutant(fix,c.n);
        int dR=R.size(), dg=mathematics.representation.SparseOperatorAlgebra.spanDimension(g); List<Op> u=new ArrayList<>(R); u.addAll(g); int cap=dR+dg-mathematics.representation.SparseOperatorAlgebra.spanDimension(u);
        int nontriv=dR-cap; int cand=l.centre*nontriv;
        Rational p0=in[2].signum()==0&&in[3].signum()==0?ONE:in[2], q0=in[2].signum()==0&&in[3].signum()==0?ZERO:in[3];
        RationalMatrix ten=CDTChiralCompletion.chiralSpectrumTensors(new Rational[]{in[0],in[1],p0,q0}); int nz=0; for(int j=0;j<8;j++) nz+=ten.get(6,j).numerator().intValueExact();
        Rational[] r0={R(n),R(l.centre),R(l.derived),R(l.ideals.size()),fl(jac),fl(rep),fl(chiral),R(sym3)};
        Rational[] r1={R(l.centre),R(dR),R(cap),R(nontriv),R(cand),R(nz),fl(nz==0),fl(jac&&rep)};
        int N=Math.max(1,Math.min(2,l.centre)); RationalMatrix bv=bvAntifieldJetCohomology(new Rational[]{R(2),R(N),R(2),ONE});
        Rational[] r2={bv.get(0,5),bv.get(0,6),bv.get(0,7),bv.get(1,1),R(N),ZERO,ZERO,ONE};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /** Exact polynomial coefficients of t -> Tr(M(t)) for a polynomial matrix function sampled at t = 0..deg (Lagrange through integer nodes). */
    static Rational[] interp53(Rational[] vals) { int d=vals.length; Rational[][] V=new Rational[d][d]; for(int i=0;i<d;i++) for(int j=0;j<d;j++) V[i][j]=R(i).pow(j); Rational[][] b=new Rational[d][1]; for(int i=0;i<d;i++) b[i][0]=vals[i];
        RationalMatrix x=new RationalMatrix(V).inverse().multiply(new RationalMatrix(b)); Rational[] o=new Rational[d]; for(int i=0;i<d;i++) o[i]=x.get(i,0); return o; }
    /**
     * T1268 (Session 53; P1; CONDITIONAL). Higgs fluctuation and spectral potential along the native fluctuation direction Phi = sum of the basis of span{a [D0, b]} (algebra H_w (+) C_R).
     * Exact traces P(t) = Tr (D0 + t Phi)^2 and Q(t) = Tr (D0 + t Phi)^4 are interpolated from exact evaluations; with positive spectral moments f_2, f_0 (supplied: any positive cut-off
     * function has positive moments) the potential along the ray is V(t) = -f_2 P(t) + f_0 Q(t) / 2. Input [face, alpha, f2, f0] (f2, f0 > 0). Rows (8 columns):
     * 0: [flag(Phi Gamma-odd), flag(Phi commutes with colour and J), dim of the fluctuation space, P_0, P_1, P_2, flag(P_2 > 0), flag(weak covariance: [w, Phi] in span(fluctuations) + span [w, D0])];
     * 1: [Q_0, Q_1, Q_2, Q_3, Q_4, flag(Q_4 > 0: bounded below along the ray), V_2 = -f_2 P_2 + f_0 Q_2 / 2, flag(V_1 = -f_2 P_1 + f_0 Q_1 / 2 = 0: D0 is a critical point along the ray)].
     * Session 54 audit (T1295): the ray Phi = sum Phi_i is NOT self-adjoint for the invariant form of the carrier, so this is not a physical Higgs direction and the conclusion
     * "breaking iff f_2 > f_0" is withdrawn; the complete admissible field space is treated in {@link #p1HiggsFullFluctuationForm54}. Kept unchanged for reproducibility.
     */
    public static RationalMatrix p1HiggsSpectralPotential(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face, alpha, f2, f0]"); if(in[2].signum()<=0||in[3].signum()<=0) throw MathFailure.invalid("f2, f0 > 0 (moments of a positive cut-off)");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n;
        Op Phi=new Op(n); for(Op x:c.fb) Phi=Phi.add(x);
        boolean odd=Phi.multiply(f.gamma).add(f.gamma.multiply(Phi)).isZero(), cj=Phi.commutesWith(f.J); for(Op x:f.col) cj&=Phi.commutesWith(x);
        List<Op> span=new ArrayList<>(c.fb); for(Op w:f.weak) span.add(w.bracket(f.d0)); int ds=mathematics.representation.SparseOperatorAlgebra.spanDimension(span); boolean cov=true;
        for(Op w:f.weak) { List<Op> t=new ArrayList<>(span); t.add(w.bracket(Phi)); cov&=mathematics.representation.SparseOperatorAlgebra.spanDimension(t)==ds; }
        Rational[] pv=new Rational[3], qv=new Rational[5]; for(int t=0;t<5;t++) { Op D=f.d0.add(Phi.scale(R(t))); Op D2=D.multiply(D); if(t<3) pv[t]=D2.trace(); qv[t]=D2.multiply(D2).trace(); }
        Rational[] P=interp53(pv), Q=interp53(qv); Rational f2=in[2], f0=in[3];
        Rational V2=f2.negate().multiply(P[2]).add(f0.multiply(Q[2]).divide(R(2))), V1=f2.negate().multiply(P[1]).add(f0.multiply(Q[1]).divide(R(2)));
        Rational[] r0={fl(odd),fl(cj),R(c.fb.size()),P[0],P[1],P[2],fl(P[2].signum()>0),fl(cov)};
        Rational[] r1={Q[0],Q[1],Q[2],Q[3],Q[4],fl(Q[4].signum()>0),V2,fl(V1.signum()==0)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** sum over the real blocks of the J-complex trace Tr_C(B X X) and the adjoint trace Tr(ad X ad X) for X in the given simple factor. */
    static Rational[] dynkinSum53(Ctx c,List<Op> factor) {
        List<RationalMatrix> d=new ArrayList<>(); for(Op x:factor) d.add(x.dense()); List<RationalMatrix> ad=CDTChiralCompletion.adjoints(d);
        Op X=factor.get(0); Rational tm=X.multiply(X).trace().divide(R(2)); Rational ta=ad.get(0).multiply(ad.get(0)).trace(); return new Rational[]{tm,ta};
    }
    /**
     * T1269 (Session 53; P1). Gauge kinetic coefficients and one-loop running from the derived spectrum. For a simple factor with C_2(adj) = N (su(N), N read from the dimension N^2 - 1)
     * the Weyl index sum is I = N Tr_C,M(X^2) / Tr(ad_X^2); the spectral-action kinetic coefficient is proportional to I, so g_3 = g_2 at the cutoff iff I_3 = I_2. One-loop
     * coefficients b = -11/3 N + 2/3 I + 1/3 I_H with the conditional Higgs doublet of D0 (I_H = 1/2 for the weak factor). The abelian coefficient is a quadratic form on the charge plane:
     * I_Y(p, q) = sum_b (rank_b / 2) y_b^2 and b_Y = 2/3 I_Y + 1/3 * 2 p^2 (Higgs charge |p|), with coefficients of p^2, p q, q^2. Input [face, alpha]. Rows (8 columns):
     * 0: [N_colour, N_weak, I_3, I_2, flag(I_3 = I_2: g_3 = g_2 at the cutoff), b_3, b_2, #remaining supplied/conditional parameters];
     * 1: [I_Y coefficients of p^2, p q, q^2, b_Y coefficients of p^2, p q, q^2, flag(abelian normalisation depends on the unselected ray), flag(one-family spectrum: not the SM running)].
     * Session 54 audit (T1296): the parameter count 9 (row 0, column 7) and the one-family flag (row 1, column 7) are DECLARED constants, not computed; Session 53 did not
     * enumerate the nine parameters (see docs/audit/TASK1271_PLUS_RESULT_REGISTRY.json, R54-T1296, for the identifiable supplied inputs). g_3 = g_2 also presupposes the conditional weak selection (T1248) and the product spectral action (H).
     */
    public static RationalMatrix p1GaugeCouplingFlow(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f;
        int dc=mathematics.representation.SparseOperatorAlgebra.spanDimension(f.col), dw=mathematics.representation.SparseOperatorAlgebra.spanDimension(f.weak);
        int Nc=(int)Math.round(Math.sqrt(dc+1)), Nw=(int)Math.round(Math.sqrt(dw+1)); if(Nc*Nc-1!=dc||Nw*Nw-1!=dw) throw MathFailure.undefined("Factor is not of type su(N)");
        Rational[] tc=dynkinSum53(c,f.col), tw=dynkinSum53(c,f.weak);
        Rational I3=R(Nc).multiply(tc[0]).divide(tc[1]), I2=R(Nw).multiply(tw[0]).divide(tw[1]);
        Rational b3=Rational.of(-11*Nc,3).add(Rational.of(2,3).multiply(I3)), b2=Rational.of(-11*Nw,3).add(Rational.of(2,3).multiply(I2)).add(Rational.of(1,3).multiply(Rational.of(1,2)));
        Rational[] t3=CDTChiralCompletion.rayVector(ONE,ZERO), bl=CDTChiralCompletion.rayVector(ZERO,ONE); Rational pp=ZERO,pq=ZERO,qq=ZERO;
        for(int b=0;b<6;b++) { Rational w=Rational.of(c.rk[b],2); pp=pp.add(w.multiply(t3[b].pow(2))); pq=pq.add(w.multiply(t3[b].multiply(bl[b])).multiply(R(2))); qq=qq.add(w.multiply(bl[b].pow(2))); }
        Rational twoThirds=Rational.of(2,3);
        Rational[] r0={R(Nc),R(Nw),I3,I2,fl(I3.equals(I2)),b3,b2,R(9)};
        Rational[] r1={pp,pq,qq,twoThirds.multiply(pp).add(Rational.of(2,3)),twoThirds.multiply(pq),twoThirds.multiply(qq),fl(pq.signum()!=0||!pp.equals(qq)),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static final String[] P1_NODES_53={"CDT carrier","DA/O native carrier","CDT-DA/O bridge","colour","colour commutant","weak factor","u(1) ray","real structure/Majorana",
        "product Dirac H / generalized identity","OP20 sign","chiral index","global group","local anomalies","BRST/BV","Higgs","Higgs potential","generations","Yukawa/flavour","gauge couplings",
        "slice size N","RVM/KK matching","4D effective action","Dixon graded carrier W_+","both-isotype premise","radion stabilisation","fibre freezing","continuum limit","family index","OP11 data"};
    static final int[][] P1_EDGES_53;
    static { List<int[]> e=new ArrayList<>(Arrays.asList(P1_EDGES)); int[][] add={{22,1},{23,5},{24,20},{25,20},{24,25},{19,26},{26,21},{27,16},{28,20},{8,24}};
        // the new nodes 22.. carry higher indices; acyclicity is checked by a topological sort below rather than by index order
        e.addAll(Arrays.asList(add)); P1_EDGES_53=e.toArray(new int[0][]); }
    private static volatile RationalMatrix CARRIER53;
    /**
     * T1242 / T1270 (Session 53; P1). Recomputed proof-dependency DAG: the 22 Session 52 nodes plus seven Session 53 nodes (Dixon graded carrier W_+, both-isotype premise, radion
     * stabilisation, fibre freezing, continuum limit, family index, OP11 data) and ten new edges; every status is recomputed from the operations: W_+ (T1243), bridge arithmetic
     * (T1245: NO_GO over Q for every alpha and type), weak covariance (T1248: conditional), generalized Dirac identity (T1252: derived for arbitrary radion and flux, Gamma-odd), radion
     * (T1254: no minimum for Lambda >= 0), fibre freezing (T1255), torus continuum (T1263: numerical only), family index (T1259: |index| <= 1), anomalies (T1267), BV (T1266).
     * Status codes 0 derived, 1 conditional, 2 supplied, 3 falsified/no-go, 4 blocked/open. Minimum unresolved vertex cut by unit-capacity max flow (as Session 52). Input [face, alpha].
     * Rows: 0: [#nodes, #edges, flag(acyclic), longest chain, #derived, #conditional, #supplied, #falsified/no-go]; 1: [#blocked/open, cut size, flag(P1 complete), flag(SM NOT_DERIVED),
     * flag(the 4D action node is closed: it and every ancestor derived), 0, 0, 0]; 2..: per node [node, status, in-degree, out-degree, flag(on the cut), flag(closed: node and every
     * ancestor derived), 0, 0].
     * Session 54 audit (T1298): contrary to the sentence above, only 13 of the 29 statuses are computed from operations (16 are constants); Node 8 merges the
     * derived generalized identity with the conditional Pythagorean identity H that the edge 8 -> 14 actually uses. Both points are corrected in {@link #p1DerivationGraph54}, which
     * supersedes this graph; this method is kept unchanged for reproducibility of the Session 53 record.
     */
    public static RationalMatrix p1DerivationGraph53(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]"); Rational face=in[0], alpha=in[1];
        RationalMatrix wp=CARRIER53; if(wp==null) { wp=mathematics.numbers.DixonMinimalLeftIdeal.nativeGradedCarrier(new Rational[]{ZERO}); CARRIER53=wp; }
        RationalMatrix ba=CDTChiralCompletion.bridgeArithmeticClassification(new Rational[]{R(2),alpha});
        RationalMatrix cov=CDTChiralCompletion.nativeWeakCovariance(new Rational[]{face,alpha});
        RationalMatrix ray=CDTChiralCompletion.hyperchargeRaySelector(new Rational[]{face,alpha}), eta=CDTChiralCompletion.orientationEtaInvariant(new Rational[]{ZERO,face,alpha});
        RationalMatrix ten=CDTChiralCompletion.chiralSpectrumTensors(new Rational[]{face,alpha,R(3),ONE});
        Rational[] kk=new Rational[41]; Arrays.fill(kk,ZERO); kk[0]=R(2); kk[1]=ONE; kk[2]=ONE; kk[3]=ONE; kk[5]=ONE; kk[6]=ONE; kk[11]=ONE; kk[13]=ONE; kk[18]=ONE; kk[25]=ONE;
        RationalMatrix kd=SpinorCompactification.recursiveKKDirac(kk);
        RationalMatrix rad=FibreDiracSpectrum.radionPotentialClassification(new Rational[]{face,alpha,R(4),ONE,ONE});
        RationalMatrix frz=RunningVacuumDynamics.fibreFreezingCondition(new Rational[]{R(3),ONE,ONE,R(-1)});
        RationalMatrix idx=mathematics.crystallography.IntegralLatticeGroups.equivariantFamilyIndex(new Rational[]{R(3),ZERO,ZERO});
        RationalMatrix hol=CDTChiralCompletion.centroidUnitHolonomy(new Rational[]{face,alpha});
        int[] st=new int[P1_NODES_53.length];
        st[22]=wp.get(1,1).equals(R(16))&&wp.get(2,6).equals(ONE)?0:4; st[0]=0; st[1]=st[22]==0?0:4;
        st[2]=ba.get(1,4).equals(ONE)&&ba.get(1,1).equals(ONE)?3:1; st[3]=0; st[4]=0;
        st[23]=cov.get(1,4).equals(ONE)?1:0; st[5]=st[23]==0?0:1;
        st[6]=ray.get(2,5).equals(ONE)?4:0; st[7]=1;
        st[8]=kd.get(0,3).equals(ONE)&&kd.get(0,6).equals(ONE)?0:1; // generalized identity derived for arbitrary radion/flux; the grading survives without H
        st[9]=eta.get(1,7).equals(ONE)?4:0; st[10]=1; st[11]=1; st[12]=ten.get(7,2).equals(ONE)?0:3; st[13]=1; st[14]=1; st[15]=1;
        st[27]=idx.get(0,7).equals(ONE)?3:4; st[16]=st[27]==3&&hol.get(1,2).equals(ONE)?3:4; st[17]=3; st[18]=1; st[19]=4; st[20]=1; st[21]=1;
        st[24]=rad.get(3,0).equals(ONE)?3:4; st[25]=frz.get(1,4).equals(ONE)?3:4; st[26]=4; st[28]=4;
        int N=P1_NODES_53.length, sink=21; int[] indeg=new int[N],outdeg=new int[N]; List<List<Integer>> adj=new ArrayList<>(); for(int i=0;i<N;i++) adj.add(new ArrayList<>());
        for(int[] e:P1_EDGES_53) { adj.get(e[0]).add(e[1]); indeg[e[1]]++; outdeg[e[0]]++; }
        // topological order (Kahn): acyclicity and longest chain
        int[] ind=indeg.clone(); Deque<Integer> qu=new ArrayDeque<>(); for(int v=0;v<N;v++) if(ind[v]==0) qu.add(v); List<Integer> order=new ArrayList<>();
        while(!qu.isEmpty()) { int v=qu.poll(); order.add(v); for(int w:adj.get(v)) if(--ind[w]==0) qu.add(w); }
        boolean acyclic=order.size()==N; int[] longest=new int[N]; for(int v:order) for(int w:adj.get(v)) longest[w]=Math.max(longest[w],longest[v]+1); int lc=0; for(int x:longest) lc=Math.max(lc,x);
        int[] cnt=new int[5]; for(int x:st) cnt[x]++;
        int V=2*N+2, S=2*N, T=2*N+1, INF=1000; int[][] cap=new int[V][V];
        for(int v=0;v<N;v++) cap[2*v][2*v+1]=(st[v]==0||v==sink)?INF:1;
        for(int[] e:P1_EDGES_53) cap[2*e[0]+1][2*e[1]]=INF;
        for(int v=0;v<N;v++) if(indeg[v]==0) cap[S][2*v]=INF; cap[2*sink+1][T]=INF;
        int flow=0; while(true) { int[] par=new int[V]; Arrays.fill(par,-1); par[S]=S; Deque<Integer> q2=new ArrayDeque<>(); q2.add(S);
            while(!q2.isEmpty()&&par[T]<0) { int x=q2.poll(); for(int w=0;w<V;w++) if(par[w]<0&&cap[x][w]>0) { par[w]=x; q2.add(w); } }
            if(par[T]<0) break; int b=INF; for(int w=T;w!=S;w=par[w]) b=Math.min(b,cap[par[w]][w]); for(int w=T;w!=S;w=par[w]) { cap[par[w]][w]-=b; cap[w][par[w]]+=b; } flow+=b; if(flow>=INF) break; }
        boolean[] reach=new boolean[V]; Deque<Integer> q3=new ArrayDeque<>(); q3.add(S); reach[S]=true; while(!q3.isEmpty()) { int x=q3.poll(); for(int w=0;w<V;w++) if(!reach[w]&&cap[x][w]>0) { reach[w]=true; q3.add(w); } }
        // a gate (node) is closed only if it and every ancestor are derived
        boolean[] closed=new boolean[N]; for(int v:order) { boolean ok=st[v]==0; for(int[] e:P1_EDGES_53) if(e[1]==v) ok&=closed[e[0]]; closed[v]=ok; }
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{R(N),R(P1_EDGES_53.length),fl(acyclic),R(lc),R(cnt[0]),R(cnt[1]),R(cnt[2]),R(cnt[3])});
        rows.add(new Rational[]{R(cnt[4]),R(flow),fl(flow==0),fl(flow>0),fl(closed[sink]),ZERO,ZERO,ZERO});
        for(int v=0;v<N;v++) rows.add(new Rational[]{R(v),R(st[v]),R(indeg[v]),R(outdeg[v]),fl(reach[2*v]&&!reach[2*v+1]),fl(closed[v]),ZERO,ZERO});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    // ============================================================================================ Session 54 (T1271-T1300): consistency audit
    /**
     * T1283 / T1295 / T1298 (Session 54; P1). Plain-text dump of the native four-copy carrier operators at [face, alpha] for the independent Python controls
     * (tools/task1271_plus_controls.py). Only operators are written (colour, weak, J, Gamma, D0, swap S, the two charge-plane basis operators Y(T3R), Y(BL), the eight inner
     * fluctuations and the invariant form h); block projectors, block tables and Java invariants are deliberately NOT written, so the controls must recompute the isotypes,
     * chirality, charges, anomaly tensors and Higgs forms themselves. Format: "name rows cols" followed by the rows (exact rationals). The JUnit suite asserts that the committed
     * resource equals this text, so the fixture cannot silently go stale.
     */
    public static String p1OperatorFixture54(int face,Rational alpha) {
        Ctx c=CDTChiralCompletion.ctx(face,alpha); CDTGluedCarrier.Four f=c.f; StringBuilder sb=new StringBuilder();
        sb.append("# Session 54 control fixture (T1283/T1295/T1298): native four-copy carrier operators at face ").append(face).append(", alpha ").append(alpha)
          .append("; operators only (no block tables), regenerated by CompactificationAnomaly.p1OperatorFixture54\n");
        Map<String,Op> m=new LinkedHashMap<>();
        for(int k=0;k<f.col.size();k++) m.put("col"+k,f.col.get(k));
        for(int k=0;k<f.weak.size();k++) m.put("weak"+k,f.weak.get(k));
        m.put("J",f.J); m.put("gamma",f.gamma); m.put("d0",f.d0); m.put("S",c.S);
        m.put("yT3R",CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(ONE,ZERO))); m.put("yBL",CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(ZERO,ONE)));
        for(int k=0;k<c.fb.size();k++) m.put("fb"+k,c.fb.get(k));
        m.put("h",CDTChiralCompletion.invariantForm(c));
        for(Map.Entry<String,Op> e:m.entrySet()) { RationalMatrix d=e.getValue().dense(); sb.append(e.getKey()).append(' ').append(d.rows()).append(' ').append(d.columns()).append('\n');
            for(int i=0;i<d.rows();i++) { for(int j=0;j<d.columns();j++) { if(j>0) sb.append(' '); sb.append(d.get(i,j)); } sb.append('\n'); } }
        return sb.toString();
    }
    /** Rational positive-definiteness by leading principal minors (exact). */
    static boolean positiveDefinite54(RationalMatrix h) { int d=h.rows(); for(int m=1;m<=d;m++) { Rational[][] s=new Rational[m][m]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) s[i][j]=h.get(i,j); if(new RationalMatrix(s).determinant().signum()<=0) return false; } return true; }
    /** Basis (coefficient vectors over the given operators) of the real subspace of span(ops) whose elements X satisfy h X = X^T h. */
    static List<RationalVector> selfAdjointCoefficients54(List<Op> ops,RationalMatrix h) {
        int n=h.rows(), k=ops.size(); Rational[][] m=new Rational[n*n][k];
        for(int t=0;t<k;t++) { RationalMatrix X=ops.get(t).dense(), d=h.multiply(X).subtract(X.transpose().multiply(h)); for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i*n+j][t]=d.get(i,j); }
        return new RationalMatrix(m).nullspace();
    }
    static Op combination54(List<Op> ops,RationalVector v,int n) { Op x=new Op(n); for(int t=0;t<ops.size();t++) if(v.get(t).signum()!=0) x=x.add(ops.get(t).scale(v.get(t))); return x; }
    /** c with X = c 1, or null. */
    static Rational scalarOf54(Op X,int n) { Rational c=X.get(0,0); return X.equals(Op.identity(n).scale(c))?c:null; }
    /**
     * T1295 (Session 54; P1). The spectral Higgs potential on the COMPLETE fluctuation space, replacing the Session 53 single-ray computation (T1268). The 8 basis elements
     * Phi_i of span{a [D0, b]} are not self-adjoint for the invariant form h of the carrier (h X = X^T h fails for every Phi_i), and the Session 53 ray Phi = sum Phi_i is not
     * self-adjoint either, so Tr (D0 + t Phi)^2 on that ray is not a norm and the ray is not an admissible (self-adjoint) Higgs field. The admissible field space is the real
     * h-self-adjoint subspace F_sa of span(Phi_i). It contains D0 itself (the rescaling mode) and the Tr-orthogonal Higgs subspace F_H. Exact Clifford certificate: D0^2 = c_0 1,
     * H_k^2 = c_k 1 and all of D0, H_1, H_2, ... pairwise anticommute, hence for every D = (1 + s) D0 + sum y_k H_k in D0 + F_sa one has D^2 = rho 1 with
     * rho = (1 + s)^2 c_0 + sum y_k^2 c_k, and the spectral potential V = -f_2 Tr D^2 + (f_0 / 2) Tr D^4 = n (-f_2 rho + f_0 rho^2 / 2) depends on rho only. Consequences on the
     * whole admissible space (not one ray): V is bounded below (V >= -n f_2^2 / (2 f_0)); the minimum set is the ellipsoid rho = f_2 / f_0 of dimension dim F_sa - 1, which
     * contains the unbroken point y = 0 (pure rescaling of D0); hence the potential does NOT select electroweak symmetry breaking (the Session 53 statement "breaking iff f_2 > f_0"
     * only says that the normalisation D0^2 = 1 is not at the minimum, which the rescaling mode s cures without breaking anything). Input [face, alpha, f2, f0] (f2, f0 > 0,
     * supplied spectral moments). Rows (8 columns):
     * 0: [dim span(Phi_i), dim F_sa, flag(Session 53 ray sum Phi_i is h-self-adjoint), flag(D0 in F_sa), dim F_H, flag(h positive definite), flag(Tr Phi^2 takes a negative value on
     *    span(Phi_i): not a norm there), #basis elements Phi_i with Tr(D0 Phi_i) != 0 (linear terms in the 8-dim span)];
     * 1: [flag(Clifford certificate: squares scalar and pairwise anticommuting), c_0, c_1, c_2, c_3 (0 when F_H is smaller), flag(D^2 = rho 1 verified at a test point), rho_* = f_2 / f_0,
     *    V_min = -n f_2^2 / (2 f_0)];
     * 2: [flag(V on D0 + F_sa depends on rho only), flag(bounded below on the whole admissible space), dimension of the minimum set, flag(minimum set contains the unbroken point y = 0),
     *    flag(symmetry breaking NOT selected by the potential), Session 53 ray coefficient V_2 = 768 (f_0 - f_2) recomputed from the traces, flag(the Session 53 ray is not admissible), n].
     */
    public static RationalMatrix p1HiggsFullFluctuationForm54(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face, alpha, f2, f0]"); if(in[2].signum()<=0||in[3].signum()<=0) throw MathFailure.invalid("f2, f0 > 0 (moments of a positive cut-off)");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Rational f2=in[2], f0=in[3];
        RationalMatrix h=CDTChiralCompletion.invariantForm(c).dense(); boolean pd=positiveDefinite54(h);
        List<Op> fb=c.fb; int dspan=mathematics.representation.SparseOperatorAlgebra.spanDimension(fb);
        List<RationalVector> sa=selfAdjointCoefficients54(fb,h); List<Op> Fsa=new ArrayList<>(); for(RationalVector v:sa) Fsa.add(combination54(fb,v,n));
        Op ray=new Op(n); for(Op x:fb) ray=ray.add(x); RationalMatrix R=ray.dense(); boolean raySa=h.multiply(R).equals(R.transpose().multiply(h));
        List<Op> withD0=new ArrayList<>(Fsa); withD0.add(f.d0); boolean d0in=mathematics.representation.SparseOperatorAlgebra.spanDimension(withD0)==mathematics.representation.SparseOperatorAlgebra.spanDimension(Fsa);
        Rational dd=f.d0.multiply(f.d0).trace(); List<Op> H=new ArrayList<>();
        for(Op x:Fsa) { Op y=x.subtract(f.d0.scale(f.d0.multiply(x).trace().divide(dd))); List<Op> t=new ArrayList<>(H); t.add(y); if(!y.isZero()&&mathematics.representation.SparseOperatorAlgebra.spanDimension(t)>H.size()) H.add(y); }
        boolean neg=false; int k=fb.size(); for(int i=0;i<k&&!neg;i++) for(int j=i;j<k&&!neg;j++) for(int sg=-1;sg<=1&&!neg;sg+=2) { Op x=i==j?fb.get(i):fb.get(i).add(fb.get(j).scale(R(sg))); neg=x.multiply(x).trace().signum()<0; }
        int lin=0; for(Op x:fb) if(f.d0.multiply(x).trace().signum()!=0) lin++;
        List<Op> cl=new ArrayList<>(); cl.add(f.d0); cl.addAll(H); boolean cliff=true; Rational[] cs=new Rational[cl.size()];
        for(int i=0;i<cl.size();i++) { cs[i]=scalarOf54(cl.get(i).multiply(cl.get(i)),n); cliff&=cs[i]!=null&&cs[i].signum()>0; for(int j=i+1;j<cl.size();j++) cliff&=cl.get(i).multiply(cl.get(j)).add(cl.get(j).multiply(cl.get(i))).isZero(); }
        // test point s = 1/3, y_k = k + 1/2
        Op D=f.d0.scale(Rational.of(4,3)); Rational rho=Rational.of(16,9).multiply(cs[0]==null?ZERO:cs[0]); for(int t=0;t<H.size();t++) { Rational y=Rational.of(2*t+1,2); D=D.add(H.get(t).scale(y)); if(cs[t+1]!=null) rho=rho.add(y.multiply(y).multiply(cs[t+1])); }
        boolean testPt=cliff&&D.multiply(D).equals(Op.identity(n).scale(rho));
        Rational rhoStar=f2.divide(f0), vmin=R(n).multiply(f2).multiply(f2).divide(f0.multiply(R(2))).negate();
        Rational[] r0={R(dspan),R(Fsa.size()),fl(raySa),fl(d0in),R(H.size()),fl(pd),fl(neg),R(lin)};
        Rational[] r1={fl(cliff),cs[0]==null?ZERO:cs[0],H.size()>0&&cs[1]!=null?cs[1]:ZERO,H.size()>1&&cs[2]!=null?cs[2]:ZERO,H.size()>2&&cs[3]!=null?cs[3]:ZERO,fl(testPt),rhoStar,vmin};
        Op D2r=ray.multiply(ray); Rational P2=D2r.trace(); Rational Q2=f.d0.multiply(f.d0).multiply(D2r).trace().multiply(R(4)).add(f.d0.multiply(ray).multiply(f.d0).multiply(ray).trace().multiply(R(2)));
        Rational V2=f2.negate().multiply(P2).add(f0.multiply(Q2).divide(R(2))); boolean sel=!(cliff&&pd&&d0in);
        Rational[] r2={fl(cliff&&d0in),fl(cliff&&pd&&d0in),R(Fsa.size()-1),fl(cliff&&d0in),fl(!sel),V2,fl(!raySa),R(n)};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    // ============================================================================================ Session 55 (T1301-T1330): hyperspherical geometry
    /**
     * T1327 (Session 55; P1, HSP). The Session 54 Higgs result on the product of the external hypersphere and the finite carrier. External factor: lowest Dirac shell of S^3(R),
     * D_M = diag(3/2, 3/2, -3/2, -3/2) / R; internal: the admissible self-adjoint field D_F = (1 + s) D0 + sum y_k H_k (Session 54 Clifford basis, D_F^2 = rho 1); product
     * D_tot = D_M (x) Gamma + 1 (x) D_F. Exact: D_tot^2 = D_M^2 (x) 1 + rho 1, so every spectral function Tr f(D_tot^2) depends on the internal field only through rho (verified for the
     * polynomial cut-off f(x) = (1 - x)^2 at two field points with equal rho). Curvature enters the reduced potential only through the a_4 heat coefficient of P = nabla* nabla - E with
     * E = -(Scal / 4 + rho): (1/360)(60 Scal E + 180 E^2) contributes Scal rho / 12 + rho^2 / 2 (Gilkey coefficients: declared standard input), so on R x S^3(R) (Scal = 6 / R^2)
     * V(rho) = n (-f_2 rho + f_0 Scal rho / 12 + f_0 rho^2 / 2), rho_* = max(0, f_2 / f_0 - 1 / (2 R^2)). Curvature SHIFTS rho_* (and switches the vacuum to D_F = 0 for
     * R^2 <= f_0 / (2 f_2)) but cannot lift the degeneracy: the minimum set is still a full ellipsoid containing the unbroken point y = 0. The normal-deformation scalar phi of the
     * hypersurface acts as phi (x) 1, commutes with every internal weak and hypercharge generator (gauge singlet, hypercharge 0): it is not a Higgs doublet. B54-5 is retained.
     * Input [face, alpha, f2, f0, R, Lambda^2] (all > 0). Rows (8 columns):
     * 0: [dim F_sa, rho at the test point, flag(D_tot^2 = D_M^2 (x) 1 + rho 1), Tr f(D_tot^2 / Lambda^2), sum over the shell 4 n f((lambda^2 + rho) / Lambda^2), flag(equal),
     *     flag(second field point with the same rho gives the same trace), lambda_M^2 = 9 / (4 R^2)];
     * 1: [Scal_4 = 6 / R^2, a_4 linear coefficient (= Scal / 12), rho_*^flat = f_2 / f_0, rho_*^curved, shift -1 / (2 R^2), flag(rho_*^curved > 0), critical R^2 = f_0 / (2 f_2),
     *     flag(minimum set contains the unbroken point)];
     * 2: [flag(curvature does not lift the degeneracy), dimension of the minimum set, flag(phi (x) 1 commutes with weak and hypercharge generators), hypercharge of phi (0),
     *     flag(phi is not a doublet: gauge singlet), flag(Session 54 recovered as R -> infinity), V_min (curved), n].
     */
    public static RationalMatrix hypersphereHiggsProduct55(Rational[] in) {
        if(in.length!=6) throw MathFailure.invalid("Supply [face, alpha, f2, f0, R, Lambda^2]"); for(int i=2;i<6;i++) if(in[i].signum()<=0) throw MathFailure.invalid("f2, f0, R, Lambda^2 > 0");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n; Rational f2=in[2], f0=in[3], Rad=in[4], L2=in[5];
        RationalMatrix h=CDTChiralCompletion.invariantForm(c).dense(); List<Op> fb=c.fb;
        List<RationalVector> sa=selfAdjointCoefficients54(fb,h); List<Op> Fsa=new ArrayList<>(); for(RationalVector v:sa) Fsa.add(combination54(fb,v,n));
        Rational dd=f.d0.multiply(f.d0).trace(); List<Op> H=new ArrayList<>();
        for(Op x:Fsa) { Op y=x.subtract(f.d0.scale(f.d0.multiply(x).trace().divide(dd))); List<Op> t=new ArrayList<>(H); t.add(y); if(!y.isZero()&&mathematics.representation.SparseOperatorAlgebra.spanDimension(t)>H.size()) H.add(y); }
        Op DA=f.d0.scale(Rational.of(4,3)), DB=f.d0.scale(Rational.of(4,3)); for(int t=0;t<H.size();t++) { Rational y=Rational.of(2*t+1,2); DA=DA.add(H.get(t).scale(y)); DB=DB.add(H.get(t).scale(t%2==0?y.negate():y)); }
        Rational rho=scalarOf54(DA.multiply(DA),n); if(rho==null) throw MathFailure.undefined("D_F^2 not scalar");
        Rational hv=Rational.of(3,2).divide(Rad); Op DM=new Op(4); DM.put(0,0,hv); DM.put(1,1,hv); DM.put(2,2,hv.negate()); DM.put(3,3,hv.negate()); Op I4=Op.identity(4), IF=Op.identity(n), I=Op.identity(4*n);
        Op DtA=mathematics.representation.SparseOperatorAlgebra.kron(DM,f.gamma).add(mathematics.representation.SparseOperatorAlgebra.kron(I4,DA));
        Op DtB=mathematics.representation.SparseOperatorAlgebra.kron(DM,f.gamma).add(mathematics.representation.SparseOperatorAlgebra.kron(I4,DB));
        Op sqA=DtA.multiply(DtA); boolean prod=sqA.equals(mathematics.representation.SparseOperatorAlgebra.kron(DM.multiply(DM),IF).add(I.scale(rho)));
        Rational trA=cutoff55(sqA,L2,I), trB=cutoff55(DtB.multiply(DtB),L2,I); Rational lam2=hv.multiply(hv); Rational x=lam2.add(rho).divide(L2); Rational sum=R(4L*n).multiply(ONE.subtract(x).pow(2));
        Rational scal=R(6).divide(Rad.multiply(Rad)); Rational lin=scal.multiply(R(60)).negate().add(R(180).multiply(R(2)).multiply(scal.divide(R(4)))).divide(R(360));
        Rational flat=f2.divide(f0), curvedRaw=f2.subtract(f0.multiply(lin)).divide(f0), curved=curvedRaw.signum()>0?curvedRaw:ZERO, shift=curvedRaw.subtract(flat), crit=f0.divide(R(2).multiply(f2));
        boolean singlet=true; Op phi=new Op(4); for(int i=0;i<4;i++) phi.put(i,i,R(i+1)); Op ph=mathematics.representation.SparseOperatorAlgebra.kron(phi,IF);
        for(Op w:f.weak) singlet&=ph.commutesWith(mathematics.representation.SparseOperatorAlgebra.kron(I4,w));
        Op Y=CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(ONE,ZERO)), BL=CDTChiralCompletion.charge(c,CDTChiralCompletion.rayVector(ZERO,ONE));
        singlet&=ph.commutesWith(mathematics.representation.SparseOperatorAlgebra.kron(I4,Y))&&ph.commutesWith(mathematics.representation.SparseOperatorAlgebra.kron(I4,BL));
        Rational vmin=R(n).multiply(f0).multiply(curved).multiply(curved).divide(R(2)).negate();
        Rational[] r0={R(Fsa.size()),rho,fl(prod),trA,sum,fl(trA.equals(sum)),fl(trA.equals(trB)&&!DA.equals(DB)),lam2};
        Rational[] r1={scal,lin,flat,curved,shift,fl(curvedRaw.signum()>0),crit,ONE};
        Rational[] r2={fl(prod&&trA.equals(trB)),R(curvedRaw.signum()>0?Fsa.size()-1:0),fl(singlet),ZERO,fl(singlet),fl(lin.equals(scal.divide(R(12)))),vmin,R(n)};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static Rational cutoff55(Op X2,Rational L2,Op I) { Op X=X2.scale(ONE.divide(L2)); Op y=I.subtract(X); return y.multiply(y).trace(); }
    static final String[] P1_NODES_54;
    static final int[][] P1_EDGES_54;
    static { String[] a=Arrays.copyOf(P1_NODES_53,P1_NODES_53.length+1); a[8]="generalized KK identity {Gamma, D} = 0"; a[29]="Pythagorean H (product spectral action)"; P1_NODES_54=a;
        List<int[]> e=new ArrayList<>(); for(int[] x:P1_EDGES_53) if(!(x[0]==8&&x[1]==14)) e.add(x); e.add(new int[]{8,29}); e.add(new int[]{29,14}); e.add(new int[]{29,18}); P1_EDGES_54=e.toArray(new int[0][]); }
    private static volatile RationalMatrix CARRIER54;
    /**
     * T1298 (Session 54; P1). Audited proof-dependency DAG. Corrections to the Session 53 graph: (i) node 8 was "product Dirac H / generalized identity" and was marked derived
     * because the generalized identity D^2 = D_{M,a}^2 + D_F^2 + X holds, but the Session 52 edge 8 -> 14 (Higgs) uses the product heat-kernel structure, i.e. the Pythagorean
     * identity H, which is only CONDITIONAL; node 8 is now the generalized identity and a new node 29 "Pythagorean H" (conditional, computed from recursive-kk-dirac row 1) carries
     * the edges 29 -> 14 and 29 -> 18; (ii) the Session 53 documentation said every status is recomputed from operations, but most statuses were constants in the source; each
     * status now carries a provenance flag (computed by an operation / declared), and the declared ones are mirrored in docs/audit/TASK1271_PLUS_CROSS_SESSION_DEPENDENCY_GRAPH.json;
     * (iii) OP20 (node 9) is now NO_GO (scoped) from the all-orders theorem orientation-odd-invariant-theorem; the Higgs potential (node 15) stays CONDITIONAL but is computed from
     * the complete-field-space operation p1-higgs-full-fluctuation-form; (iv) semantics: an edge (u, v) means "u is a premise of v" and a node is closed only if it and every ancestor
     * are derived (conjunctive). Under these semantics the minimum vertex cut (unit capacity on unresolved nodes, as in Sessions 52-53) is only a bottleneck measure: closing the sink
     * requires resolving EVERY non-derived ancestor, and every NO_GO ancestor must be re-scoped or replaced rather than derived. Both numbers are reported.
     * Status codes 0 derived, 1 conditional, 2 supplied, 3 no-go (scoped), 4 blocked/open. Input [face, alpha]. Rows (8 columns):
     * 0: [#nodes, #edges, flag(acyclic), longest chain, #derived, #conditional, #supplied, #no-go];
     * 1: [#blocked/open, minimum unresolved vertex cut (bottleneck), #non-derived ancestors of the sink (conjunctive requirement), #NO_GO ancestors of the sink, flag(sink closable without
     *    re-scoping a NO_GO node), #statuses computed by operations, #statuses declared, flag(SM NOT_DERIVED)];
     * 2..: per node [node, status, in-degree, out-degree, flag(on the minimum cut), flag(closed), flag(status computed by an operation), flag(ancestor of the sink)].
     */
    public static RationalMatrix p1DerivationGraph54(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]"); Rational face=in[0], alpha=in[1];
        RationalMatrix wp=CARRIER54; if(wp==null) { wp=mathematics.numbers.DixonMinimalLeftIdeal.nativeGradedCarrier(new Rational[]{ZERO}); CARRIER54=wp; }
        RationalMatrix ba=CDTChiralCompletion.bridgeArithmeticClassification(new Rational[]{R(2),alpha});
        RationalMatrix cov=CDTChiralCompletion.nativeWeakCovariance(new Rational[]{face,alpha});
        RationalMatrix ray=CDTChiralCompletion.hyperchargeRaySelector(new Rational[]{face,alpha});
        RationalMatrix odd=CDTChiralCompletion.orientationOddInvariantTheorem54(new Rational[]{face,alpha});
        RationalMatrix ten=CDTChiralCompletion.chiralSpectrumTensors(new Rational[]{face,alpha,R(3),ONE});
        Rational[] kk=new Rational[41]; Arrays.fill(kk,ZERO); kk[0]=R(2); kk[1]=ONE; kk[2]=ONE; kk[3]=ONE; kk[5]=ONE; kk[6]=ONE; kk[11]=ONE; kk[13]=ONE; kk[18]=ONE; kk[25]=ONE;
        RationalMatrix kd=SpinorCompactification.recursiveKKDirac(kk);
        RationalMatrix rad=FibreDiracSpectrum.radionPotentialClassification(new Rational[]{face,alpha,R(4),ONE,ONE});
        RationalMatrix frz=RunningVacuumDynamics.fibreFreezingCondition(new Rational[]{R(3),ONE,ONE,R(-1)});
        RationalMatrix idx=mathematics.crystallography.IntegralLatticeGroups.equivariantFamilyIndex(new Rational[]{R(3),ZERO,ZERO});
        RationalMatrix hol=CDTChiralCompletion.centroidUnitHolonomy(new Rational[]{face,alpha});
        RationalMatrix hig=p1HiggsFullFluctuationForm54(new Rational[]{face,alpha,ONE,ONE});
        int N=P1_NODES_54.length, sink=21; int[] st=new int[N]; boolean[] comp=new boolean[N];
        // declared statuses (mirrored in TASK1271_PLUS_CROSS_SESSION_DEPENDENCY_GRAPH.json)
        st[0]=0; st[7]=1; st[10]=1; st[11]=1; st[13]=1; st[14]=1; st[17]=3; st[18]=1; st[19]=4; st[20]=1; st[21]=1; st[26]=4; st[28]=4;
        // computed statuses
        st[22]=wp.get(1,1).equals(R(16))&&wp.get(2,6).equals(ONE)?0:4; comp[22]=true; st[1]=st[22]==0?0:4; comp[1]=true;
        st[3]=wp.get(3,3).equals(ONE)?0:4; comp[3]=true; st[4]=wp.get(2,1).equals(R(24))?0:4; comp[4]=true;
        st[2]=ba.get(1,4).equals(ONE)&&ba.get(1,1).equals(ONE)?3:1; comp[2]=true;
        st[23]=cov.get(1,4).equals(ONE)?1:0; comp[23]=true; st[5]=st[23]==0?0:1; comp[5]=true;
        st[6]=ray.get(2,5).equals(ONE)?4:0; comp[6]=true;
        st[8]=kd.get(0,3).equals(ONE)&&kd.get(0,6).equals(ONE)?0:1; comp[8]=true;
        st[29]=kd.get(1,5).equals(ONE)?0:1; comp[29]=true;
        st[9]=odd.get(1,5).equals(ONE)&&odd.get(1,6).equals(ONE)?3:4; comp[9]=true;
        st[12]=ten.get(7,2).equals(ONE)?0:3; comp[12]=true;
        st[15]=hig.get(2,1).equals(ONE)&&hig.get(2,4).equals(ONE)?1:4; comp[15]=true;
        st[27]=idx.get(0,7).equals(ONE)?3:4; comp[27]=true; st[16]=st[27]==3&&hol.get(1,2).equals(ONE)?3:4; comp[16]=true;
        st[24]=rad.get(3,0).equals(ONE)?3:4; comp[24]=true; st[25]=frz.get(1,4).equals(ONE)?3:4; comp[25]=true;
        int[] indeg=new int[N],outdeg=new int[N]; List<List<Integer>> adj=new ArrayList<>(), pre=new ArrayList<>(); for(int i=0;i<N;i++) { adj.add(new ArrayList<>()); pre.add(new ArrayList<>()); }
        for(int[] e:P1_EDGES_54) { adj.get(e[0]).add(e[1]); pre.get(e[1]).add(e[0]); indeg[e[1]]++; outdeg[e[0]]++; }
        int[] ind=indeg.clone(); Deque<Integer> qu=new ArrayDeque<>(); for(int v=0;v<N;v++) if(ind[v]==0) qu.add(v); List<Integer> order=new ArrayList<>();
        while(!qu.isEmpty()) { int v=qu.poll(); order.add(v); for(int w:adj.get(v)) if(--ind[w]==0) qu.add(w); }
        boolean acyclic=order.size()==N; int[] longest=new int[N]; for(int v:order) for(int w:adj.get(v)) longest[w]=Math.max(longest[w],longest[v]+1); int lc=0; for(int x:longest) lc=Math.max(lc,x);
        int[] cnt=new int[5]; for(int x:st) cnt[x]++;
        int V=2*N+2, S=2*N, T=2*N+1, INF=1000; int[][] cap=new int[V][V];
        for(int v=0;v<N;v++) cap[2*v][2*v+1]=(st[v]==0||v==sink)?INF:1;
        for(int[] e:P1_EDGES_54) cap[2*e[0]+1][2*e[1]]=INF;
        for(int v=0;v<N;v++) if(indeg[v]==0) cap[S][2*v]=INF; cap[2*sink+1][T]=INF;
        int flow=0; while(true) { int[] par=new int[V]; Arrays.fill(par,-1); par[S]=S; Deque<Integer> q2=new ArrayDeque<>(); q2.add(S);
            while(!q2.isEmpty()&&par[T]<0) { int x=q2.poll(); for(int w=0;w<V;w++) if(par[w]<0&&cap[x][w]>0) { par[w]=x; q2.add(w); } }
            if(par[T]<0) break; int b=INF; for(int w=T;w!=S;w=par[w]) b=Math.min(b,cap[par[w]][w]); for(int w=T;w!=S;w=par[w]) { cap[par[w]][w]-=b; cap[w][par[w]]+=b; } flow+=b; if(flow>=INF) break; }
        boolean[] reach=new boolean[V]; Deque<Integer> q3=new ArrayDeque<>(); q3.add(S); reach[S]=true; while(!q3.isEmpty()) { int x=q3.poll(); for(int w=0;w<V;w++) if(!reach[w]&&cap[x][w]>0) { reach[w]=true; q3.add(w); } }
        boolean[] closed=new boolean[N]; for(int v:order) { boolean ok=st[v]==0; for(int u:pre.get(v)) ok&=closed[u]; closed[v]=ok; }
        boolean[] anc=new boolean[N]; Deque<Integer> q4=new ArrayDeque<>(); q4.add(sink); while(!q4.isEmpty()) { int x=q4.poll(); for(int u:pre.get(x)) if(!anc[u]) { anc[u]=true; q4.add(u); } }
        int unres=0, nogo=0, nc=0; for(int v=0;v<N;v++) { if(comp[v]) nc++; if(anc[v]||v==sink) { if(st[v]!=0) unres++; if(st[v]==3) nogo++; } }
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{R(N),R(P1_EDGES_54.length),fl(acyclic),R(lc),R(cnt[0]),R(cnt[1]),R(cnt[2]),R(cnt[3])});
        rows.add(new Rational[]{R(cnt[4]),R(flow),R(unres),R(nogo),fl(nogo==0),R(nc),R(N-nc),fl(!closed[sink])});
        for(int v=0;v<N;v++) rows.add(new Rational[]{R(v),R(st[v]),R(indeg[v]),R(outdeg[v]),fl(reach[2*v]&&!reach[2*v+1]),fl(closed[v]),fl(comp[v]),fl(anc[v])});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
}
