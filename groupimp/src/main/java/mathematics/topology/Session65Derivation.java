package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 65 (T1745-T1820): native action / measure identifiability, a non-stacked causal ensemble built from exact local
 * move layers, an extended transfer matrix, and phase / refinement / radion / species / six-path audits. Every routine works
 * on the finite native data of Session 64 (labelled stacked and bistellar 3-sphere slices, staircase / cone layers, the
 * AJL edge-length rule) and returns an exact matrix (approximate quantities are rounded to 1e-4 and labelled NUMERICAL in the
 * records). No physical constant, coupling, measure, fugacity or threshold is fixed here: fugacities and alpha are inputs.
 */
public final class Session65Derivation {
    private Session65Derivation() {}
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
    static void positive(Rational q,String w) { if(q.signum()<=0) throw MathFailure.invalid(w+" must be positive"); }
    static int rankOf(List<long[]> rs) { if(rs.isEmpty()) return 0; int c=rs.get(0).length; Rational[][] a=new Rational[rs.size()][c]; for(int i=0;i<rs.size();i++) for(int j=0;j<c;j++) a[i][j]=R(rs.get(i)[j]); return new RationalMatrix(a).rank(); }
    static int[] bits(int x) { int[] b=new int[Integer.bitCount(x)]; int p=0; for(int v=0;v<31;v++) if((x>>v&1)!=0) b[p++]=v; return b; }

    // ================================================================================================ invariants of a closed layered complex
    /** Counts c = {N0, N1s, N1t, N2s, N2t, N3s, N3t, N41, N32, T, n41, n14, n32, n23}, hinge signature histogram, sum of squared timelike valences, #timelike hinges of valence 4. */
    static final class Inv { long[] c=new long[14]; Map<String,Integer> sig=new HashMap<>(); long q2, h4; }
    static long key3(int a,int b,int c) { return ((long)a<<20)|((long)b<<10)|c; }
    static long key4(int a,int b,int c,int d) { return ((long)a<<30)|((long)b<<20)|((long)c<<10)|d; }
    static Inv invariants(List<int[]> tops,int T) {
        Inv r=new Inv(); Set<Integer> V=new HashSet<>(); Set<Long> E=new HashSet<>(), TE=new HashSet<>(); Map<Long,List<Integer>> H=new HashMap<>();
        for(int[] s:tops) { boolean[] low=Session64Derivation.lowness(s,T); int nl=0; for(boolean b:low) if(b) nl++;
            if(nl==4) r.c[10]++; else if(nl==1) r.c[11]++; else if(nl==3) r.c[12]++; else r.c[13]++;
            for(int v:s) V.add(v);
            for(int a=0;a<5;a++) for(int b=a+1;b<5;b++) E.add(((long)s[a]<<10)|s[b]);
            for(int x=0;x<5;x++) { int[] f=new int[4]; int q=0; for(int j=0;j<5;j++) if(j!=x) f[q++]=s[j]; TE.add(key4(f[0],f[1],f[2],f[3])); }
            int big=nl>=3?nl:5-nl;
            for(int i=0;i<5;i++) for(int j=i+1;j<5;j++) { int[] t=new int[3]; int q=0, tl=0; for(int k=0;k<5;k++) if(k!=i&&k!=j) { t[q++]=s[k]; if(low[k]) tl++; } if(nl<3) tl=3-tl;
                H.computeIfAbsent(key3(t[0],t[1],t[2]),z->new ArrayList<>()).add(big*10+tl); } }
        r.c[0]=V.size(); for(long e:E) { int a=(int)(e>>10), b=(int)(e&1023); if(a/64==b/64) r.c[1]++; else r.c[2]++; }
        for(long t:TE) { int a=(int)(t>>30), b=(int)((t>>20)&1023), c=(int)((t>>10)&1023), d=(int)(t&1023); if(a/64==b/64&&b/64==c/64&&c/64==d/64) r.c[5]++; else r.c[6]++; }
        for(Map.Entry<Long,List<Integer>> e:H.entrySet()) { long k=e.getKey(); int a=(int)(k>>20), b=(int)((k>>10)&1023), c=(int)(k&1023); boolean sp=a/64==b/64&&b/64==c/64;
            if(sp) r.c[3]++; else r.c[4]++; List<Integer> ks=new ArrayList<>(e.getValue()); Collections.sort(ks); String key=(sp?"s":"t")+ks; r.sig.merge(key,1,Integer::sum);
            if(!sp) { r.q2+=(long)ks.size()*ks.size(); if(ks.size()==4) r.h4++; } }
        r.c[7]=r.c[10]+r.c[11]; r.c[8]=r.c[12]+r.c[13]; r.c[9]=T; return r; }
    static boolean fRelations(long[] c) { return 2*c[1]==2*c[0]+c[7]&&2*c[2]==4*c[0]+c[8]&&c[3]==c[7]&&c[4]==2*c[0]+c[7]+2*c[8]&&2*c[5]==c[7]&&2*c[6]==4*c[7]+5*c[8]; }
    static List<Session64Derivation.Config> s64configs(int m) { List<Session64Derivation.Config> out=new ArrayList<>(); for(int T=3;T<=5;T++) out.addAll(Session64Derivation.configurations(T,m,T==3?400:120)); return out; }

    // ================================================================================================ T1752-T1758 action identifiability
    /**
     * T1752-T1758 (S65-Q01/Q02). Native action identifiability on the Session-64 layered ensemble (T = 3 cap 400, T = 4, 5 cap 120). The ten global counts
     * {N0, N1s, N1t, N2s, N2t, N3s, N3t, N41, N32, T} span a rank-3 lattice (exact f-relations: 2N1s = 2N0+N41, 2N1t = 4N0+N32, N2s = N41,
     * N2t = 2N0+N41+2N32, 2N3s = N41, 2N3t = 4N41+5N32, and the stacked relation N41 = 6N0 - 20T), so every LOCAL ADDITIVE action that depends only on
     * counts is a 3-parameter family. Local hinge-signature histograms (kind = simplex type x number of low vertices) are local and additive but have larger
     * rank, and two configurations with EQUAL counts but DIFFERENT timelike histograms exist (witness), so the native data do not single out one local action:
     * the action is NON-UNIQUE. Additivity under concatenation (gluing two closed periodic configurations at the shared labelled slice) is verified.
     * Input [m] (1 or 2). Rows (8 columns):
     * <pre>
     * 0: [m, #configurations, rank of the ten counts, rank(N0, N41, N32, T), flag(N41 = 6N0 - 20T on all), flag(time reversal: n41 = n14, n32 = n23), flag(f-relations on all), #signature classes]
     * 1: [rank(full signature histogram), rank(timelike histogram), rank(counts + timelike histogram), witness i, witness j, flag(counts equal), flag(timelike histograms differ), Q_i - Q_j]
     * 2: [Q_i = sum of squared timelike valences, Q_j, #valence-4 timelike hinges i, j, flag(concatenation counts additive), flag(timelike histogram additive), flag(spacelike histogram additive), T of the concatenation]
     * </pre>
     */
    public static RationalMatrix actionIdentifiability65(Rational[] in) { return memo("actionIdentifiability65",in,()->actionIdentifiability65Impl(in)); }
    static RationalMatrix actionIdentifiability65Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [m]"); int m=intIn(in[0],1,2,"m");
        List<Session64Derivation.Config> cs=s64configs(m); List<Inv> iv=new ArrayList<>();
        for(Session64Derivation.Config c:cs) iv.add(invariants(Session64Derivation.build(c),c.T));
        TreeSet<String> keys=new TreeSet<>(); for(Inv x:iv) keys.addAll(x.sig.keySet()); List<String> tk=new ArrayList<>(); for(String k:keys) if(k.startsWith("t")) tk.add(k);
        List<long[]> c10=new ArrayList<>(), c4=new ArrayList<>(), hall=new ArrayList<>(), ht=new ArrayList<>(), cth=new ArrayList<>(); boolean deg=true, tr=true, frel=true;
        for(Inv x:iv) { long[] c=x.c; c10.add(Arrays.copyOf(c,10)); long[] k4={c[0],c[7],c[8],c[9]}; c4.add(k4);
            long[] h=new long[keys.size()]; int p=0; for(String k:keys) h[p++]=x.sig.getOrDefault(k,0); hall.add(h);
            long[] t=new long[tk.size()]; p=0; for(String k:tk) t[p++]=x.sig.getOrDefault(k,0); ht.add(t);
            long[] ct=new long[4+t.length]; System.arraycopy(k4,0,ct,0,4); System.arraycopy(t,0,ct,4,t.length); cth.add(ct);
            deg&=c[7]==6*c[0]-20*c[9]; tr&=c[10]==c[11]&&c[12]==c[13]; frel&=fRelations(c); }
        Map<String,Integer> seen=new HashMap<>(); int wi=-1, wj=-1;
        for(int i=0;i<iv.size();i++) { String k=Arrays.toString(c4.get(i)); Integer j=seen.get(k); if(j!=null&&!Arrays.equals(ht.get(j),ht.get(i))) { wi=j; wj=i; break; } seen.putIfAbsent(k,i); }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),R(cs.size()),R(rankOf(c10)),R(rankOf(c4)),fl(deg),fl(tr),fl(frel),R(keys.size())));
        if(wi<0) { out.add(row(R(rankOf(hall)),R(rankOf(ht)),R(rankOf(cth)),R(-1),R(-1),ZERO,ZERO,ZERO)); out.add(row(ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO,ZERO)); return rows(out); }
        Inv a=iv.get(wi), b=iv.get(wj);
        out.add(row(R(rankOf(hall)),R(rankOf(ht)),R(rankOf(cth)),R(wi),R(wj),fl(Arrays.equals(c4.get(wi),c4.get(wj))),fl(!Arrays.equals(ht.get(wi),ht.get(wj))),R(a.q2-b.q2)));
        Session64Derivation.Config A=cs.get(wi), B=cs.get(wj), D=new Session64Derivation.Config(); D.T=A.T+B.T; D.slices.addAll(A.slices); D.slices.addAll(B.slices); D.layers.addAll(A.layers); D.layers.addAll(B.layers);
        Inv d=invariants(Session64Derivation.build(D),D.T); boolean addC=true; for(int k=0;k<9;k++) addC&=d.c[k]==a.c[k]+b.c[k];
        Set<String> all=new TreeSet<>(d.sig.keySet()); all.addAll(a.sig.keySet()); all.addAll(b.sig.keySet()); boolean addT=true, addS=true;
        for(String k:all) { boolean ok=d.sig.getOrDefault(k,0)==a.sig.getOrDefault(k,0)+b.sig.getOrDefault(k,0); if(k.startsWith("t")) addT&=ok; else addS&=ok; }
        out.add(row(R(a.q2),R(b.q2),R(a.h4),R(b.h4),fl(addC),fl(addT),fl(addS),R(D.T)));
        return rows(out); }

    // ================================================================================================ T1759-T1762 exact Regge family
    static double[] dihedralsByKind(boolean[] low,double a,int[] kindsOut) { double[][] G=Session64Derivation.gradGram(Session64Derivation.gramE(low,a)); int nl=0; for(boolean b:low) if(b) nl++; int big=nl>=3?nl:5-nl;
        double[] th=new double[10]; int p=0; for(int i=0;i<5;i++) for(int j=i+1;j<5;j++) { int tl=0; for(int k=0;k<5;k++) if(k!=i&&k!=j&&low[k]) tl++; if(nl<3) tl=3-tl; kindsOut[p]=big*10+tl; th[p++]=Math.acos(-G[i][j]/Math.sqrt(G[i][i]*G[j][j])); } return th; }
    static double angle(boolean[] low,double a,int kind) { int[] k=new int[10]; double[] th=dihedralsByKind(low,a,k); for(int i=0;i<10;i++) if(k[i]==kind) return th[i]; throw MathFailure.undefined("hinge kind absent"); }
    static final boolean[] LOW41={true,true,true,true,false}, LOW32={true,true,true,false,false};
    /** Closed-form Regge coefficients {k0, k41, k32} with S_R = sum_h A_h delta_h = k0 N0 + k41 N41 + k32 N32 on every closed layered complex (T1759). */
    static double[] reggeCoefficients(double a) { double as=Math.sqrt(3)/4, at=0.5*Math.sqrt(a-0.25);
        double t43=angle(LOW41,a,43), t42=angle(LOW41,a,42), t33=angle(LOW32,a,33), t32=angle(LOW32,a,32), t31=angle(LOW32,a,31);
        double th41=4*as*t43+6*at*t42, th32=as*t33+6*at*t32+3*at*t31; return new double[]{4*Math.PI*at,2*Math.PI*(as+at)-th41,4*Math.PI*at-th32}; }
    /**
     * T1759-T1762 (S65-Q02). Exact Regge family. The Regge action is a fixed linear functional of the counts: S_R = k0 N0 + k41 N41 + k32 N32 with closed-form
     * k0 = 4 pi a_t, k41 = 2 pi (a_s + a_t) - Theta41, k32 = 4 pi a_t - Theta32, a_s = sqrt3/4, a_t = sqrt(alpha - 1/4)/2 and Theta the area-weighted dihedral
     * sums of one simplex (proof: every hinge's deficit is 2 pi minus the angles of its simplices; group by simplices, use the f-relations). Hence on the
     * native ensemble the Regge action is ONE point of the 3-parameter count family, and (G, Lambda, alpha) give a 3-parameter OPEN family: the Jacobian
     * det[R_c, V_c, dR_c/dalpha] is non-zero. The bare native data therefore do not select alpha, G or Lambda. The (non-additive in counts) R^3 term separates
     * the action witness pair. Input [alpha] (alpha > 7/12). Rows (8 columns):
     * <pre>
     * 0: [alpha, k0, k41, k32, cN0 = k0 + 6 k41, cN32 = k32, cT = -20 k41, flag(c's equal the Session-64 least-squares fit to 1e-4)]
     * 1: [flag(max relative deviation of closed form from the hinge sum < 1e-10 on all m = 1 configurations), R3 difference on the witness pair, flag(non-zero), V41, V32, det Jacobian, flag(non-zero), #configurations]
     * </pre>
     */
    public static RationalMatrix reggeExact65(Rational[] in) { return memo("reggeExact65",in,()->reggeExact65Impl(in)); }
    static RationalMatrix reggeExact65Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=in[0]; if(alpha.compareTo(Q(7,12))<=0) throw MathFailure.invalid("alpha must exceed 7/12"); double a=toD(alpha);
        double[] k=reggeCoefficients(a); double cN0=k[0]+6*k[1], cN32=k[2], cT=-20*k[1];
        RationalMatrix fit=Session64Derivation.layeredEnsemble64(new Rational[]{R(3),R(1),alpha}); boolean agree=dbl(cN0).equals(fit.get(2,0))&&dbl(cN32).equals(fit.get(2,1))&&dbl(cT).equals(fit.get(2,2));
        List<Session64Derivation.Config> cs=s64configs(1); double dev=0; for(Session64Derivation.Config c:cs) { Session64Derivation.build(c); double[] r=Session64Derivation.regge(c,a); double pred=k[0]*r[0]+k[1]*r[1]+k[2]*r[2]; dev=Math.max(dev,Math.abs(pred-r[3])/Math.max(1,Math.abs(r[3]))); }
        RationalMatrix act=actionIdentifiability65(new Rational[]{ONE}); int wi=act.get(1,3).numerator().intValue(), wj=act.get(1,4).numerator().intValue(); double r3=0;
        if(wi>=0) r3=Session64Derivation.regge(cs.get(wi),a)[4]-Session64Derivation.regge(cs.get(wj),a)[4];
        double v41=Math.sqrt(Session64Derivation.det4(Session64Derivation.gramE(LOW41,a)))/24, v32=Math.sqrt(Session64Derivation.det4(Session64Derivation.gramE(LOW32,a)))/24;
        double h=1e-5; double[] kp=reggeCoefficients(a+h), km=reggeCoefficients(a-h);
        double[] Rc={k[0],k[1],k[2]}, Vc={0,v41,v32}, Dc={(kp[0]-km[0])/(2*h),(kp[1]-km[1])/(2*h),(kp[2]-km[2])/(2*h)};
        double det=Rc[0]*(Vc[1]*Dc[2]-Vc[2]*Dc[1])-Vc[0]*(Rc[1]*Dc[2]-Rc[2]*Dc[1])+Dc[0]*(Rc[1]*Vc[2]-Rc[2]*Vc[1]);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(alpha,dbl(k[0]),dbl(k[1]),dbl(k[2]),dbl(cN0),dbl(cN32),dbl(cT),fl(agree)));
        out.add(row(fl(dev<1e-10),dbl(r3),fl(Math.abs(r3)>1e-6),dbl(v41),dbl(v32),dbl(det),fl(Math.abs(det)>1e-6),R(cs.size())));
        return rows(out); }

    // ================================================================================================ orientation counting (layer sample space over a slice)
    /** Orientations of the edges of K (minus skipEdges) acyclic on every triangle not in skipTris; returns pattern -> count (pattern over the boundary edges bnd[j] = {edge mask, forward}; key 0 when bnd = null). */
    static Map<Integer,Long> orientPatterns(Session64Derivation.Sph K,Set<Integer> skipTris,Set<Integer> skipEdges,int[][] bnd) {
        TreeSet<Integer> es=new TreeSet<>(), ts=new TreeSet<>(); for(int x:K.f) { int[] b=bits(x); for(int i=0;i<b.length;i++) for(int j=i+1;j<b.length;j++) { es.add((1<<b[i])|(1<<b[j])); for(int l=j+1;l<b.length;l++) ts.add((1<<b[i])|(1<<b[j])|(1<<b[l])); } }
        es.removeAll(skipEdges); ts.removeAll(skipTris); int[] E=es.stream().mapToInt(Integer::intValue).toArray(); Map<Integer,Integer> idx=new HashMap<>(); for(int i=0;i<E.length;i++) idx.put(E[i],i);
        List<List<int[]>> checks=new ArrayList<>(); for(int i=0;i<E.length;i++) checks.add(new ArrayList<>());
        for(int t:ts) { int[] b=bits(t); int ab=idx.get((1<<b[0])|(1<<b[1])), bc=idx.get((1<<b[1])|(1<<b[2])), ac=idx.get((1<<b[0])|(1<<b[2])); checks.get(Math.max(ab,Math.max(bc,ac))).add(new int[]{ab,bc,ac}); }
        int[][] bi=null; if(bnd!=null) { bi=new int[bnd.length][2]; for(int j=0;j<bnd.length;j++) { bi[j][0]=idx.get(bnd[j][0]); bi[j][1]=bnd[j][1]; } }
        Map<Integer,Long> out=new HashMap<>(); orientRec(0,new int[E.length],checks,bi,out); return out; }
    static void orientRec(int i,int[] val,List<List<int[]>> checks,int[][] bi,Map<Integer,Long> out) {
        if(i==val.length) { int k=0; if(bi!=null) for(int j=0;j<bi.length;j++) if(val[bi[j][0]]==bi[j][1]) k|=1<<j; out.merge(k,1L,Long::sum); return; }
        for(int s=1;s>=0;s--) { val[i]=s; boolean ok=true; for(int[] t:checks.get(i)) { int x=val[t[0]], y=val[t[1]], z=val[t[2]]; if((x==1&&y==1&&z==0)||(x==0&&y==0&&z==1)) { ok=false; break; } } if(ok) orientRec(i+1,val,checks,bi,out); } }
    static long orientCount(Session64Derivation.Sph K) { long s=0; for(long v:orientPatterns(K,Collections.emptySet(),Collections.emptySet(),null).values()) s+=v; return s; }

    // ================================================================================================ T1771-T1774 exact local move layers
    /** Region data: rational 3D coordinates per name, bottom / top triangulations (name sets), side triangles, side edges (pattern order), symmetry permutations. */
    static final class Region { Rational[][] xyz; List<int[]> bot=new ArrayList<>(), top=new ArrayList<>(), sides=new ArrayList<>(); int[][] sideEdges; int[][] perms; }
    /** Regions: 0 tetrahedron stay, 1 tetrahedron 1-4, 2 bipyramid stay, 3 bipyramid 2-3, 4 bipyramid 3-2, 5 tetrahedron 4-1 (reverse of 1). */
    static Region region(int r) { Region g=new Region(); boolean tau=r<=1||r==5;
        if(tau) { g.xyz=new Rational[][]{{ZERO,ZERO,ZERO},{ONE,ZERO,ZERO},{ZERO,ONE,ZERO},{ZERO,ZERO,ONE},{Q(1,4),Q(1,4),Q(1,4)}}; int[] T={0,1,2,3}; List<int[]> sub=new ArrayList<>();
            for(int x=0;x<4;x++) { int[] s=new int[4]; int p=0; for(int v=0;v<4;v++) if(v!=x) s[p++]=v; s[3]=4; Arrays.sort(s); sub.add(s); int[] sd=new int[3]; p=0; for(int v=0;v<4;v++) if(v!=x) sd[p++]=v; g.sides.add(sd); }
            if(r==0) { g.bot.add(T); g.top.add(T); } else if(r==1) { g.bot.add(T); g.top.addAll(sub); } else { g.bot.addAll(sub); g.top.add(T); }
            g.sideEdges=new int[][]{{0,1},{0,2},{0,3},{1,2},{1,3},{2,3}}; List<int[]> ps=new ArrayList<>(); int[] p={0,1,2,3}; do { ps.add(new int[]{p[0],p[1],p[2],p[3],4}); } while(Session62Derivation.nextPerm(p)); g.perms=ps.toArray(new int[0][]); }
        else { g.xyz=new Rational[][]{{ONE,ZERO,ZERO},{ZERO,ONE,ZERO},{R(-1),R(-1),ZERO},{ZERO,ZERO,ONE},{ZERO,ZERO,R(-1)}};
            List<int[]> T0=Arrays.asList(new int[]{0,1,2,3},new int[]{0,1,2,4}), T1=Arrays.asList(new int[]{0,1,3,4},new int[]{1,2,3,4},new int[]{0,2,3,4});
            if(r==2) { g.bot.addAll(T0); g.top.addAll(T0); } else if(r==3) { g.bot.addAll(T0); g.top.addAll(T1); } else { g.bot.addAll(T1); g.top.addAll(T0); }
            for(int[] s:new int[][]{{0,1,3},{1,2,3},{0,2,3},{0,1,4},{1,2,4},{0,2,4}}) g.sides.add(s);
            g.sideEdges=new int[][]{{0,1},{1,2},{0,2},{0,3},{1,3},{2,3},{0,4},{1,4},{2,4}}; List<int[]> ps=new ArrayList<>(); int[] p={0,1,2};
            do { ps.add(new int[]{p[0],p[1],p[2],3,4}); ps.add(new int[]{p[0],p[1],p[2],4,3}); } while(Session62Derivation.nextPerm(p)); g.perms=ps.toArray(new int[0][]); }
        return g; }
    static int nameMask(int[] codes) { int m=0; for(int c:codes) m|=1<<(c>>1); return m; }
    static final Map<Integer,List<int[][]>> LAYERS=new HashMap<>();
    /** All triangulations of the prism region x [0,1] by 4-simplices with vertices on the two levels restricting to the given bottom / top triangulations (exact search; point code = 2 name + level). */
    static synchronized List<int[][]> layers(int r) { List<int[][]> got=LAYERS.get(r); if(got!=null) return got; Region g=region(r);
        Set<Integer> botN=new TreeSet<>(), topN=new TreeSet<>(); for(int[] t:g.bot) for(int v:t) botN.add(v); for(int[] t:g.top) for(int v:t) topN.add(v);
        List<Integer> pts=new ArrayList<>(); for(int v:botN) pts.add(2*v); for(int v:topN) pts.add(2*v+1); Collections.sort(pts);
        Set<Integer> bset=new HashSet<>(), tset=new HashSet<>(); for(int[] t:g.bot) bset.add(fkey(new int[]{2*t[0],2*t[1],2*t[2],2*t[3]})); for(int[] t:g.top) tset.add(fkey(new int[]{2*t[0]+1,2*t[1]+1,2*t[2]+1,2*t[3]+1}));
        List<int[]> cand=new ArrayList<>(); Map<Integer,Rational> vol=new HashMap<>(); int P=pts.size();
        for(int a=0;a<P;a++) for(int b=a+1;b<P;b++) for(int c=b+1;c<P;c++) for(int d=c+1;d<P;d++) for(int e=d+1;e<P;e++) { int[] s={pts.get(a),pts.get(b),pts.get(c),pts.get(d),pts.get(e)}; int lv=0; for(int x:s) lv|=1<<(x&1); if(lv!=3) continue;
            Rational v=vol4(g,s); if(v.signum()==0) continue; cand.add(s); vol.put(skey(s),v.signum()<0?v.negate():v); }
        Rational target=ZERO; for(int[] t:g.bot) { Rational v=det3(g,new int[]{2*t[0],2*t[1],2*t[2],2*t[3]}); target=target.add(v.signum()<0?v.negate():v); } target=target.multiply(R(4));
        Map<Integer,Integer> cover=new HashMap<>(); List<int[]> open=new ArrayList<>(); for(int b:bset) { cover.put(b,1); open.add(new int[]{b,1}); }
        open.sort(Comparator.comparingInt(x->x[0]));
        List<int[][]> res=new ArrayList<>(); Set<String> seen=new HashSet<>(); Map<Long,Integer> sideCache=new HashMap<>();
        // orient the initial bottom facets: the required side is the one containing the top level
        List<int[]> open2=new ArrayList<>(); for(int[] o:open) { int[] fc=fcodes(o[0]); int up=-1; for(int q:pts) if((q&1)==1) { up=q; break; } open2.add(new int[]{o[0],side(g,o[0],up,sideCache)}); }
        layerRec(g,cand,vol,bset,tset,cover,open2,new ArrayList<>(),ZERO,target,res,seen,sideCache);
        LAYERS.put(r,res); return res; }
    static int fkey(int[] c) { int[] s=c.clone(); Arrays.sort(s); return s[0]|s[1]<<4|s[2]<<8|s[3]<<12; }
    static int skey(int[] c) { int[] s=c.clone(); Arrays.sort(s); return s[0]|s[1]<<4|s[2]<<8|s[3]<<12|s[4]<<16; }
    static int[] fcodes(int k) { return new int[]{k&15,k>>4&15,k>>8&15,k>>12&15}; }
    static Rational[] pt(Region g,int code) { Rational[] x=g.xyz[code>>1]; return new Rational[]{x[0],x[1],x[2],R(code&1)}; }
    static Rational vol4(Region g,int[] s) { Rational[] p0=pt(g,s[0]); Rational[][] m=new Rational[4][4]; for(int i=0;i<4;i++) { Rational[] p=pt(g,s[i+1]); for(int j=0;j<4;j++) m[i][j]=p[j].subtract(p0[j]); } return new RationalMatrix(m).determinant(); }
    static Rational det3(Region g,int[] s) { Rational[] p0=pt(g,s[0]); Rational[][] m=new Rational[3][3]; for(int i=0;i<3;i++) { Rational[] p=pt(g,s[i+1]); for(int j=0;j<3;j++) m[i][j]=p[j].subtract(p0[j]); } return new RationalMatrix(m).determinant(); }
    /** Side (+1/-1/0) of point code q relative to the hyperplane of the facet key f (orientation fixed by the facet's sorted codes). */
    static int side(Region g,int f,int q,Map<Long,Integer> cache) { long key=((long)f<<4)|q; Integer c=cache.get(key); if(c!=null) return c; int[] fc=fcodes(f); int s=vol4(g,new int[]{fc[0],fc[1],fc[2],fc[3],q}).signum(); cache.put(key,s); return s; }
    static char btype(Region g,int f) { int[] c=fcodes(f); int lv=0; for(int x:c) lv|=1<<(x&1); if(lv==1) return 'B'; if(lv==2) return 'T'; int nm=nameMask(c); for(int[] sd:g.sides) { int sm=(1<<sd[0])|(1<<sd[1])|(1<<sd[2]); if((nm&~sm)==0) return 'S'; } return 'I'; }
    /** Depth-first completion: the first open facet must be closed by a simplex on its required side; interior facets are paired with opposite sides (cover codes 1 boundary, 2 closed, 3/4 open with side +/-). */
    static void layerRec(Region g,List<int[]> cand,Map<Integer,Rational> vol,Set<Integer> bset,Set<Integer> tset,Map<Integer,Integer> cover,List<int[]> open,List<int[]> used,Rational v,Rational target,List<int[][]> res,Set<String> seen,Map<Long,Integer> sc) {
        if(open.isEmpty()) { if(!v.equals(target)) return; for(int t:tset) if(!cover.containsKey(t)) return; List<int[]> L=new ArrayList<>(); for(int[] s:used) { int[] c=s.clone(); Arrays.sort(c); L.add(c); } L.sort(Session65Derivation::cmpArr);
            StringBuilder k=new StringBuilder(); for(int[] s:L) k.append(Arrays.toString(s)); if(seen.add(k.toString())) res.add(L.toArray(new int[0][])); return; }
        int[] o=open.get(0); int G=o[0], sreq=o[1]; int[] gc=fcodes(G); Set<Integer> usedK=new HashSet<>(); for(int[] s:used) usedK.add(skey(s));
        for(int[] S:cand) { boolean contains=true; for(int x:gc) { boolean in=false; for(int y:S) in|=x==y; contains&=in; } if(!contains||usedK.contains(skey(S))) continue;
            int q=-1; for(int y:S) { boolean in=false; for(int x:gc) in|=x==y; if(!in) q=y; } if(side(g,G,q,sc)!=sreq) continue;
            Rational nv=v.add(vol.get(skey(S))); if(nv.compareTo(target)>0) continue;
            Map<Integer,Integer> nc=new HashMap<>(cover); List<int[]> no=new ArrayList<>(); for(int i=1;i<open.size();i++) no.add(open.get(i)); boolean ok=true;
            for(int p:S) { int[] hc=new int[4]; int t=0; for(int y:S) if(y!=p) hc[t++]=y; int H=fkey(hc); if(H==G) continue; char bt=btype(g,H); int sp=side(g,H,p,sc);
                if(bt=='B') { if(!bset.contains(H)||nc.containsKey(H)) { ok=false; break; } nc.put(H,1); }
                else if(bt=='T') { if(!tset.contains(H)||nc.containsKey(H)) { ok=false; break; } nc.put(H,1); }
                else if(bt=='S') { if(nc.containsKey(H)) { ok=false; break; } nc.put(H,1); }
                else { Integer c=nc.get(H); if(c==null) { nc.put(H,sp>0?3:4); no.add(new int[]{H,-sp}); } else if(c==1||c==2) { ok=false; break; } else { int csp=c==3?1:-1; if(csp==sp) { ok=false; break; } nc.put(H,2); final int HH=H; no.removeIf(x->x[0]==HH); } } }
            if(!ok) continue; Integer cg=cover.get(G); nc.put(G,(cg!=null&&cg>=3)?2:1);
            List<int[]> nu=new ArrayList<>(used); nu.add(S); layerRec(g,cand,vol,bset,tset,nc,no,nu,nv,target,res,seen,sc); } }
    static int cmpArr(int[] a,int[] b) { for(int i=0;i<Math.min(a.length,b.length);i++) if(a[i]!=b[i]) return Integer.compare(a[i],b[i]); return Integer.compare(a.length,b.length); }
    static int cmpLayer(int[][] a,int[][] b) { for(int i=0;i<Math.min(a.length,b.length);i++) { int c=cmpArr(a[i],b[i]); if(c!=0) return c; } return Integer.compare(a.length,b.length); }
    static int layerN32(int[][] L) { int n=0; for(int[] s:L) { int lo=0; for(int c:s) if((c&1)==0) lo++; if(lo==2||lo==3) n++; } return n; }
    /** Side pattern: bit j set iff the timelike edge (x_j at level 0, y_j at level 1) is present (x_j precedes y_j). */
    static int layerPattern(int[][] L,int[][] se) { Set<Integer> E=new HashSet<>(); for(int[] s:L) for(int a:s) for(int b:s) if((a&1)==0&&(b&1)==1) E.add(a<<4|b); int k=0; for(int j=0;j<se.length;j++) if(E.contains((2*se[j][0])<<4|(2*se[j][1]+1))) k|=1<<j; return k; }
    static int reverseRegion(int r) { return r==1?5:r==5?1:r==3?4:r==4?3:r; }
    static Map<Integer,Integer> patternCounts(int r) { Region g=region(r); Map<Integer,Integer> C=new HashMap<>(); for(int[][] L:layers(r)) C.merge(layerPattern(L,g.sideEdges),1,Integer::sum); return C; }
    static int actPattern(int p,int[] perm,int[][] se) { int k=0; for(int j=0;j<se.length;j++) { int s=p>>j&1; int X=perm[se[j][0]], Y=perm[se[j][1]]; for(int i=0;i<se.length;i++) { if(se[i][0]==X&&se[i][1]==Y&&s==1) k|=1<<i; if(se[i][0]==Y&&se[i][1]==X&&s==0) k|=1<<i; } } return k; }
    /** Chosen layer per side pattern for regions 3 (2-3) and 4 (3-2): minimal N32, then lexicographic. */
    static final Map<Integer,Map<Integer,int[][]>> CHOSEN=new HashMap<>();
    static synchronized Map<Integer,int[][]> chosen(int r) { Map<Integer,int[][]> c=CHOSEN.get(r); if(c!=null) return c; c=new HashMap<>(); Region g=region(r);
        for(int[][] L:layers(r)) { int p=layerPattern(L,g.sideEdges); int[][] o=c.get(p); if(o==null||layerN32(L)<layerN32(o)||(layerN32(L)==layerN32(o)&&cmpLayer(L,o)<0)) c.put(p,L); } CHOSEN.put(r,c); return c; }
    /**
     * T1771-T1774 (S65-Q04). Exact local move layers. For each region (0: tetrahedron stay, 1: tetrahedron 1-4 (cone), 2: bipyramid stay, 3: bipyramid 2-3,
     * 4: bipyramid 3-2) ALL triangulations of region x [0,1] by 4-simplices with vertices on the two levels that restrict to the given slice triangulations are
     * enumerated exactly (rational orientation tests, pairing of interior facets, volume certificate). Results: the staircase is the unique layer per side
     * pattern for the stay over a tetrahedron; the cone admits FOUR layers per pattern with region-N32 = 2, 4, 6, 8 (Session 64 used only N32 = 2, the factor
     * 1 + u^2 + u^4 + u^6 was missing); bipyramid stay layers are not only products; flip layers exist but NOT for every total order of the five vertices.
     * The counts are symmetric under the region symmetry group and time-reversal consistent (N_r(o) = N_rev(r)(complement o)). Input [region]. Rows:
     * <pre>
     * 0: [region, #layers, #side patterns, min multiplicity, max multiplicity, #product layers (every simplex inside a bottom and a top tetrahedron), min #simplices, max #simplices]
     * 1: [#layers with region-N32 = 2, 4, 6, 8, flag(symmetric), flag(time-reversal consistent), #total-order patterns with no layer, #total-order patterns]
     * </pre>
     */
    public static RationalMatrix localMoveLayers65(Rational[] in) { return memo("localMoveLayers65",in,()->localMoveLayers65Impl(in)); }
    static RationalMatrix localMoveLayers65Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [region]"); int r=intIn(in[0],0,4,"region"); Region g=region(r); List<int[][]> Ls=layers(r); Map<Integer,Integer> C=patternCounts(r);
        int mn=Integer.MAX_VALUE, mx=0; for(int v:C.values()) { mn=Math.min(mn,v); mx=Math.max(mx,v); }
        int prod=0, smin=Integer.MAX_VALUE, smax=0; int[] h=new int[10];
        for(int[][] L:Ls) { smin=Math.min(smin,L.length); smax=Math.max(smax,L.length); h[Math.min(9,layerN32(L))]++; boolean all=true;
            for(int[] s:L) { int nm=nameMask(s); boolean inB=false, inT=false; for(int[] t:g.bot) { int tm=0; for(int v:t) tm|=1<<v; inB|=(nm&~tm)==0; } for(int[] t:g.top) { int tm=0; for(int v:t) tm|=1<<v; inT|=(nm&~tm)==0; } all&=inB&&inT; } if(all) prod++; }
        boolean sym=true; for(Map.Entry<Integer,Integer> e:C.entrySet()) for(int[] p:g.perms) sym&=C.getOrDefault(actPattern(e.getKey(),p,g.sideEdges),0).equals(e.getValue());
        Map<Integer,Integer> Cr=patternCounts(reverseRegion(r)); int full=(1<<g.sideEdges.length)-1; boolean trc=Ls.size()==layers(reverseRegion(r)).size(); for(Map.Entry<Integer,Integer> e:C.entrySet()) trc&=Cr.getOrDefault(full&~e.getKey(),0).equals(e.getValue());
        Set<Integer> botN=new TreeSet<>(); for(int[] t:g.bot) for(int v:t) botN.add(v); int[] perm=botN.stream().mapToInt(Integer::intValue).toArray(); Set<Integer> tops=new HashSet<>();
        do { int[] rk=new int[5]; for(int i=0;i<perm.length;i++) rk[perm[i]]=i; int k=0; for(int j=0;j<g.sideEdges.length;j++) if(rk[g.sideEdges[j][0]]<rk[g.sideEdges[j][1]]) k|=1<<j; tops.add(k); } while(Session62Derivation.nextPerm(perm));
        int z=0; for(int p:tops) if(!C.containsKey(p)) z++;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(r),R(Ls.size()),R(C.size()),R(mn),R(mx),R(prod),R(smin),R(smax)));
        out.add(row(R(h[2]),R(h[4]),R(h[6]),R(h[8]),fl(sym),fl(trc),R(z),R(tops.size())));
        return rows(out); }
    /** Cone polynomial: sum over the cone layers of one side pattern of u^(N32 - min N32) (pattern-independent by the symmetry check). */
    static Rational conePolynomial(Rational u) { TreeMap<Integer,Integer> byN=new TreeMap<>(); Region g=region(1); int p0=-1; for(int[][] L:layers(1)) { int p=layerPattern(L,g.sideEdges); if(p0<0) p0=p; if(p==p0) byN.merge(layerN32(L),1,Integer::sum); }
        int lo=byN.firstKey(); Rational s=ZERO; for(Map.Entry<Integer,Integer> e:byN.entrySet()) s=s.add(R(e.getValue()).multiply(u.pow(e.getKey()-lo))); return s; }

    // ================================================================================================ T1763-T1770 measure identifiability
    static Rational tr3(RationalMatrix W) { return W.multiply(W).multiply(W).trace(); }
    /**
     * T1763-T1770 (S65-Q03). Measure identifiability on the stacked sector. Four natural measures: M0 = Aut-orbit counts and M1 = labelled/|Aut| (Session 64),
     * G1 = groupoid (labelled layers between fixed labelled slices divided by |Aut| of the target, Session-64 cone only), G4 = G1 with all cone layers
     * (factor 1 + u^2 + u^4 + u^6 from the local enumeration). Layer counts are computed: a(K) = #edge orientations of K acyclic on every triangle
     * (= #stay layers over K), with the closed form a = 120 * 5^(n-5) on the stacked sector checked by enumeration; the stay layers over K5 are injective in
     * (orientation, identification). Gauge-invariant cycle weights decide equivalence modulo coupling redefinitions (y, z, u and a per-layer constant): with
     * E the integer exponent matrix of the basic cycles, two measures are absorbable into each other iff prod rho^w = 1 for every w in the left null space of E
     * (rho = exact cycle-weight ratio). Input [y, z, u, m] (m = 1..4). Rows (8 columns):
     * <pre>
     * 0: [m, #states, flag(a = 120 5^(n-5) on all states), #cone layers per side pattern, #stay layers over a tetrahedron, flag(K5 stay layers injective), min |Aut|, max |Aut|]
     * 1: [tr W^3 for M0, M1, G1, G4, flag(M0 symmetric), flag(M1 symmetric), flag(G reversible: W_ij Aut_j = W_ji Aut_i), flag(the four tr W^3 pairwise distinct)]
     * 2: [#negative eigenvalues M0, M1, G1, G4 (exact inertia), #zero eigenvalues M0, M1, G1, G4]
     * 3: [m >= 3 witness: |Aut| of two n = 8 classes reached from n = 7 (min, max), G1/M1 2-cycle ratio for each, flag(differ), M0/M1 2-cycle ratio for each, flag(differ)]
     * 4: [#basic cycles, rank E, dim left null space, flag(G1 ~ M1 absorbable), flag(M0 ~ M1 absorbable), flag(G4 ~ G1 absorbable at u = 1), 0, 0]
     * </pre>
     */
    public static RationalMatrix measureIdentifiability65(Rational[] in) { return memo("measureIdentifiability65",in,()->measureIdentifiability65Impl(in)); }
    static RationalMatrix measureIdentifiability65Impl(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [y, z, u, m]"); Rational y=in[0], z=in[1], u=in[2]; positive(y,"y"); positive(z,"z"); positive(u,"u"); int m=intIn(in[3],1,4,"m");
        Session64Derivation.TM t=Session64Derivation.stacked(m); int s=t.s; long[] a=new long[s]; boolean form=true; int amin=Integer.MAX_VALUE, amax=0;
        for(int i=0;i<s;i++) { a[i]=orientCount(t.reps.get(i)); form&=a[i]==120L*BigInteger.valueOf(5).pow(t.n0[i]-5).longValue(); amin=Math.min(amin,t.aut[i]); amax=Math.max(amax,t.aut[i]); }
        Map<Integer,Integer> cone=patternCounts(1), stay=patternCounts(0); int cmult=Collections.max(cone.values()); int nstay=0; for(int v:stay.values()) nstay+=v;
        Rational cp=conePolynomial(u); boolean inj=k5Injective();
        RationalMatrix M0=Session64Derivation.transfer(t,y,z,u,0), M1=Session64Derivation.transfer(t,y,z,u,1); RationalMatrix G1=groupoid(t,a,y,z,u,ONE), G4=groupoid(t,a,y,z,u,cp);
        boolean s0=M0.equals(M0.transpose()), s1=M1.equals(M1.transpose()), rev=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) rev&=G1.get(i,j).multiply(R(t.aut[j])).equals(G1.get(j,i).multiply(R(t.aut[i])));
        Rational[] z3={tr3(M0),tr3(M1),tr3(G1),tr3(G4)}; boolean dist=true; for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) dist&=!z3[i].equals(z3[j]);
        int[] i0=Session58P1Integration.inertia(M0), i1=Session58P1Integration.inertia(M1), ig1=Session58P1Integration.inertia(sym(G1,t.aut)), ig4=Session58P1Integration.inertia(sym(G4,t.aut));
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),R(s),fl(form),R(cmult),R(nstay),fl(inj),R(amin),R(amax)));
        out.add(row(z3[0],z3[1],z3[2],z3[3],fl(s0),fl(s1),fl(rev),fl(dist)));
        out.add(row(R(i0[1]),R(i1[1]),R(ig1[1]),R(ig4[1]),R(i0[2]),R(i1[2]),R(ig1[2]),R(ig4[2])));
        Rational[] w=new Rational[8]; Arrays.fill(w,ZERO);
        if(m>=3) { int i7=-1; for(int i=0;i<s;i++) if(t.n0[i]==7) i7=i; int lo=-1, hi=-1;
            for(int j=0;j<s;j++) if(t.n0[j]==8&&t.lab[i7][j]>0) { if(lo<0||t.aut[j]<t.aut[lo]||(t.aut[j]==t.aut[lo]&&t.lab[i7][j]>t.lab[i7][lo])) lo=j; if(hi<0||t.aut[j]>t.aut[hi]||(t.aut[j]==t.aut[hi]&&t.lab[i7][j]>t.lab[i7][hi])) hi=j; }
            Rational gl=ratioG1M1(t,a,i7,lo), gh=ratioG1M1(t,a,i7,hi), ml=ratioM0M1(t,i7,lo), mh=ratioM0M1(t,i7,hi);
            w=new Rational[]{R(t.aut[lo]),R(t.aut[hi]),gl,gh,fl(!gl.equals(gh)),ml,mh,fl(!ml.equals(mh))}; }
        out.add(row(w));
        List<long[]> E=new ArrayList<>(); List<Rational> rG=new ArrayList<>(), rM0=new ArrayList<>(), rG4=new ArrayList<>(); Rational c1=conePolynomial(ONE);
        for(int i=0;i<s;i++) { E.add(new long[]{2L*t.n0[i],2L*t.n3[i],2L*t.n3[i],1}); rG.add(R(a[i])); rM0.add(ONE); rG4.add(ONE); }
        for(int i=0;i<s;i++) for(int j=0;j<s;j++) if(t.lab[i][j]>0) { int nm=Math.min(t.n3[i],t.n3[j]); E.add(new long[]{2L*(t.n0[i]+t.n0[j]),2L*(2*nm+3),4L*nm,2}); rG.add(ratioG1M1(t,a,i,j)); rM0.add(ratioM0M1(t,i,j)); rG4.add(c1.multiply(c1)); }
        Rational[][] em=new Rational[E.size()][4]; for(int i=0;i<E.size();i++) for(int j=0;j<4;j++) em[i][j]=R(E.get(i)[j]); RationalMatrix EM=new RationalMatrix(em); List<RationalVector> ln=EM.transpose().nullspace();
        out.add(row(R(E.size()),R(EM.rank()),R(ln.size()),fl(absorbable(ln,rG)),fl(absorbable(ln,rM0)),fl(absorbable(ln,rG4)),ZERO,ZERO));
        return rows(out); }
    static boolean absorbable(List<RationalVector> ln,List<Rational> rho) { for(RationalVector w:ln) { BigInteger l=BigInteger.ONE; for(int i=0;i<w.dimension();i++) { BigInteger d=w.get(i).denominator(); l=l.divide(l.gcd(d)).multiply(d); }
            Rational p=ONE; for(int i=0;i<w.dimension();i++) { Rational e=w.get(i).multiply(Rational.of(l)); int ex=e.numerator().intValueExact(); if(ex!=0) p=p.multiply(rho.get(i).pow(ex)); } if(!p.equals(ONE)) return false; } return true; }
    /** Groupoid transfer: stay a_i, up lab a_i c(u), down lab_{j->i} a_j |Aut_i| / |Aut_j| c(u), with the Session-64 fugacity exponents. */
    static RationalMatrix groupoid(Session64Derivation.TM t,long[] a,Rational y,Rational z,Rational u,Rational cp) { int s=t.s; Rational[][] w=new Rational[s][s];
        for(int i=0;i<s;i++) for(int j=0;j<s;j++) { Rational mu=ZERO; if(i==j) mu=R(a[i]); else if(t.n0[j]==t.n0[i]+1&&t.lab[i][j]>0) mu=R(t.lab[i][j]*a[i]).multiply(cp); else if(t.n0[j]==t.n0[i]-1&&t.lab[j][i]>0) mu=R(t.lab[j][i]*a[j]*t.aut[i]).divide(R(t.aut[j])).multiply(cp);
            if(mu.signum()==0) { w[i][j]=ZERO; continue; } int[] e=Session64Derivation.layerExp(t,i,j); w[i][j]=mu.multiply(y.pow(e[0])).multiply(z.pow(e[1])).multiply(u.pow(e[2])); } return new RationalMatrix(w); }
    /** Symmetric form F_ij = W_ij |Aut_j| (congruent to the symmetrised transfer matrix, hence the same inertia). */
    static RationalMatrix sym(RationalMatrix W,int[] aut) { int s=W.rows(); Rational[][] f=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) f[i][j]=W.get(i,j).multiply(R(aut[j])); return new RationalMatrix(f); }
    static Rational ratioG1M1(Session64Derivation.TM t,long[] a,int i,int j) { Rational g=R(t.lab[i][j]*a[i]).multiply(R(t.lab[i][j]*a[i]*t.aut[j]).divide(R(t.aut[i]))); Rational m1=Q(t.lab[i][j],t.aut[i]).multiply(Q(t.labD[j][i],t.aut[j])); return g.divide(m1); }
    static Rational ratioM0M1(Session64Derivation.TM t,int i,int j) { Rational m0=R((long)t.orb[i][j]*t.orbD[j][i]); Rational m1=Q(t.lab[i][j],t.aut[i]).multiply(Q(t.labD[j][i],t.aut[j])); return m0.divide(m1); }
    /** Injectivity of (orientation, automorphism identification) -> stay layer complex over K5. */
    static boolean k5Injective() { Session64Derivation.Sph K=Session64Derivation.boundarySimplex(3); Session64Derivation.Canon cn=Session64Derivation.canon(K); Set<String> S=new HashSet<>(); int[] ord={0,1,2,3,4}; int n=0;
        do { final int[] rk=new int[5]; for(int i=0;i<5;i++) rk[ord[i]]=i;
            for(int[] phi:cn.auts) { List<String> L=new ArrayList<>(); for(int f:K.f) { int[] cv=bits(f); Integer[] c=new Integer[4]; for(int i=0;i<4;i++) c[i]=cv[i]; Arrays.sort(c,Comparator.comparingInt(v->rk[v]));
                    for(int i=0;i<4;i++) { int[] smp=new int[5]; int q=0; for(int x=0;x<=i;x++) smp[q++]=c[x]; for(int x=i;x<4;x++) smp[q++]=100+cn.verts[phi[Session64Derivation.indexOf(cn.verts,c[x])]]; Arrays.sort(smp); L.add(Arrays.toString(smp)); } }
                Collections.sort(L); S.add(L.toString()); n++; } } while(Session62Derivation.nextPerm(ord));
        return S.size()==n&&n==120*cn.aut; }

    // ================================================================================================ T1775-T1782 non-stacked causal ensemble
    /** A layer of the extended model: type 0 stay, 1 up, 2 down, 3 2-3, 4 3-2; for flips the name -> label map and the chosen region layer. */
    static final class XLayer { int type, tau, w; int[] names; int[][] L; }
    static final class XConfig { List<Session64Derivation.Sph> slices=new ArrayList<>(); List<XLayer> layers=new ArrayList<>(); int T; }
    static int[] flipNames(Session64Derivation.Move mv) { int[] nm=new int[5]; if(mv.k==1) { int[] a=bits(mv.sigma), d=bits(mv.tau); nm[0]=a[0]; nm[1]=a[1]; nm[2]=a[2]; nm[3]=d[0]; nm[4]=d[1]; } else { int[] d=bits(mv.sigma), a=bits(mv.tau); nm[0]=a[0]; nm[1]=a[1]; nm[2]=a[2]; nm[3]=d[0]; nm[4]=d[1]; } return nm; }
    static int labelPattern(int[] nm,int[][] se) { int k=0; for(int j=0;j<se.length;j++) if(nm[se[j][0]]<nm[se[j][1]]) k|=1<<j; return k; }
    static List<XConfig> xconfigurations(int T,int m,int cap,int[] rejected) { List<XConfig> out=new ArrayList<>(); XConfig c=new XConfig(); c.T=T; c.slices.add(Session64Derivation.boundarySimplex(3)); xgrow(c,T,m,cap,out,rejected); return out; }
    static void xgrow(XConfig c,int T,int m,int cap,List<XConfig> out,int[] rejected) {
        if(out.size()>=cap) return; int t=c.layers.size(); Session64Derivation.Sph K=c.slices.get(t); if(t==T) return;
        List<Object[]> opts=new ArrayList<>(); XLayer st=new XLayer(); opts.add(new Object[]{st,K});
        if(K.n()<5+m) { int w=31-Integer.numberOfLeadingZeros(K.vertexMask())+1; for(int x:K.f) { XLayer l=new XLayer(); l.type=1; l.tau=x; l.w=w; opts.add(new Object[]{l,Session64Derivation.stellarLabelled(K,x,w)}); } }
        for(int[] r:Session64Derivation.removable(K)) { XLayer l=new XLayer(); l.type=2; l.tau=r[1]; l.w=r[0]; opts.add(new Object[]{l,Session64Derivation.removeLabelled(K,r[0],r[1])}); }
        Region gB=region(3); List<Session64Derivation.Move> mvs=Session64Derivation.moves(K);
        for(int kk=1;kk<=2;kk++) for(Session64Derivation.Move mv:mvs) { if(mv.k!=kk) continue; int[] nm=flipNames(mv); int[][] L=chosen(kk==1?3:4).get(labelPattern(nm,gB.sideEdges)); if(L==null) { rejected[0]++; continue; }
            XLayer l=new XLayer(); l.type=kk==1?3:4; l.tau=mv.sigma; l.w=mv.tau; l.names=nm; l.L=L; opts.add(new Object[]{l,mv.out}); }
        for(Object[] o:opts) { Session64Derivation.Sph nx=(Session64Derivation.Sph)o[1]; if(t==T-1&&!nx.key().equals(c.slices.get(0).key())) continue; if(nx.n()-5>T-1-t) continue;
            c.layers.add((XLayer)o[0]); if(t<T-1) c.slices.add(nx);
            if(t==T-1) { XConfig d=new XConfig(); d.T=T; d.slices.addAll(c.slices); d.layers.addAll(c.layers); out.add(d); } else xgrow(c,T,m,cap,out,rejected);
            c.layers.remove(c.layers.size()-1); if(t<T-1) c.slices.remove(c.slices.size()-1); if(out.size()>=cap) return; } }
    static int gid(int v,int t) { return 64*t+v; }
    static List<int[]> xbuild(XConfig c) { List<int[]> tops=new ArrayList<>(); int T=c.T;
        for(int t=0;t<T;t++) { XLayer ly=c.layers.get(t); int u=(t+1)%T; Session64Derivation.Sph base=ly.type==2?c.slices.get(u):c.slices.get(t); Set<Integer> region=new HashSet<>();
            if(ly.type>=3) { for(int[] s:ly.L) { int lo=0, msk=0; for(int x:s) if((x&1)==0) { lo++; msk|=1<<ly.names[x>>1]; } if(lo==4) region.add(msk); int[] q=new int[5]; for(int i=0;i<5;i++) q[i]=gid(ly.names[s[i]>>1],(s[i]&1)==0?t:u); tops.add(q); } }
            for(int fct:base.f) { if(region.contains(fct)) continue; int[] cv=bits(fct);
                for(int i=0;i<4;i++) { if(ly.type==1&&fct==ly.tau&&i==0) { for(int j=0;j<4;j++) { int[] s=new int[5]; int q=0; s[q++]=gid(cv[0],t); s[q++]=gid(ly.w,u); for(int a=0;a<4;a++) if(a!=j) s[q++]=gid(cv[a],u); tops.add(s); } continue; }
                    if(ly.type==2&&fct==ly.tau&&i==3) { for(int j=0;j<4;j++) { int[] s=new int[5]; int q=0; s[q++]=gid(ly.w,t); s[q++]=gid(cv[3],u); for(int a=0;a<4;a++) if(a!=j) s[q++]=gid(cv[a],t); tops.add(s); } continue; }
                    int[] s=new int[5]; int q=0; for(int a=0;a<=i;a++) s[q++]=gid(cv[a],t); for(int a=i;a<4;a++) s[q++]=gid(cv[a],u); tops.add(s); } } }
        for(int[] s:tops) Arrays.sort(s); return tops; }
    static boolean hasFlip(XConfig c) { for(XLayer l:c.layers) if(l.type>=3) return true; return false; }
    static boolean closedPseudo(List<int[]> tops) { Map<Long,Integer> fm=new HashMap<>(); for(int[] s:tops) for(int x=0;x<5;x++) { int[] f=new int[4]; int q=0; for(int j=0;j<5;j++) if(j!=x) f[q++]=s[j]; fm.merge(key4(f[0],f[1],f[2],f[3]),1,Integer::sum); } for(int v:fm.values()) if(v!=2) return false; return true; }
    static boolean foliated(List<int[]> tops) { for(int[] s:tops) { Set<Integer> ts=new HashSet<>(); for(int v:s) ts.add(v/64); if(ts.size()!=2) return false; } return true; }
    /** Greedy certification that the link of every vertex is a combinatorial 3-sphere: vertex removals (smallest label first), then 3-2 moves (smallest edge first), down to the boundary of the 4-simplex. */
    static boolean linksAreSpheres(List<int[]> tops) { Set<Integer> V=new TreeSet<>(); for(int[] s:tops) for(int v:s) V.add(v);
        for(int v:V) { List<int[]> L=new ArrayList<>(); TreeSet<Integer> lv=new TreeSet<>(); for(int[] s:tops) { boolean has=false; for(int x:s) has|=x==v; if(!has) continue; int[] f=new int[4]; int q=0; for(int x:s) if(x!=v) { f[q++]=x; lv.add(x); } L.add(f); }
            if(lv.size()>30) return false; Map<Integer,Integer> mp=new HashMap<>(); int p=0; for(int x:lv) mp.put(x,p++); List<Integer> fs=new ArrayList<>(); for(int[] f:L) { int m=0; for(int x:f) m|=1<<mp.get(x); fs.add(m); }
            if(!reduceToSimplex(new Session64Derivation.Sph(3,fs))) return false; } return true; }
    static boolean reduceToSimplex(Session64Derivation.Sph K) { for(int it=0;it<400;it++) { if(K.n()==5&&K.f.length==5) return true; Session64Derivation.Sph nx=null; List<Session64Derivation.Move> mv=Session64Derivation.moves(K);
            if(K.n()>5) for(Session64Derivation.Move x:mv) if(x.k==3) { nx=x.out; break; } if(nx==null) for(Session64Derivation.Move x:mv) if(x.k==2) { nx=x.out; break; } if(nx==null) return false; K=nx; } return false; }
    /**
     * T1775-T1782 (S65-Q05). Non-stacked causal ensemble. Periodic layered configurations whose layers are stay, cone (up), removal (down), and exact 2-3 / 3-2
     * flip layers taken from the local enumeration (T1771-T1774; per label pattern the layer of minimal N32; flips without a layer for the label order are
     * rejected and counted). Every configuration is checked to be a closed foliated 4-pseudomanifold with F2 Betti numbers (1,1,0,1,1) of S^3 x S^1 and with
     * every vertex link certified a combinatorial 3-sphere. On the union T = 3..5 the count lattice gains rank: (N0, N41, N32, T) has rank 4 (the stacked
     * relation N41 = 6N0 - 20T fails exactly on the flip configurations) while the f-relations persist. Input [T, m] (T = 3..5, m = 1..2). Rows (8 columns):
     * <pre>
     * 0: [T, m, #configurations, #with flip layers, #closed, #foliated, #with Betti (1,1,0,1,1), #with all vertex links certified 3-spheres]
     * 1: [rank(N0, N41, N32) on the union T = 3..5, rank(N0, N41, N32, T) on the union, #union configurations violating N41 = 6N0 - 20T, #union configurations with flip layers, flag(f-relations on the union), flag(b2 = 0 on all of this T), #rejected flip options at this T, #union configurations]
     * </pre>
     */
    public static RationalMatrix nonstackedEnsemble65(Rational[] in) { return memo("nonstackedEnsemble65",in,()->nonstackedEnsemble65Impl(in)); }
    static RationalMatrix nonstackedEnsemble65Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [T, m]"); int T=intIn(in[0],3,5,"T"), m=intIn(in[1],1,2,"m"); int cap=400;
        int[] rej=new int[1]; List<XConfig> cs=xconfigurations(T,m,cap,rej); int nfl=0, cl=0, fo=0, bt=0, lk=0; boolean b2=true;
        for(XConfig c:cs) { List<int[]> tops=xbuild(c); if(hasFlip(c)) nfl++; if(closedPseudo(tops)) cl++; if(foliated(tops)) fo++;
            int[] b=new Session63Derivation.Cx(tops).betti(Collections.emptySet(),2); if(b.length>=5&&b[0]==1&&b[1]==1&&b[2]==0&&b[3]==1&&b[4]==1) bt++; b2&=b.length>2&&b[2]==0; if(linksAreSpheres(tops)) lk++; }
        List<long[]> c3=new ArrayList<>(), c4=new ArrayList<>(); int viol=0, ufl=0; boolean frel=true; int[] rj=new int[1];
        for(int TT=3;TT<=5;TT++) for(XConfig c:xconfigurations(TT,m,cap,rj)) { Inv x=invariants(xbuild(c),TT); c3.add(new long[]{x.c[0],x.c[7],x.c[8]}); c4.add(new long[]{x.c[0],x.c[7],x.c[8],TT}); if(x.c[7]!=6*x.c[0]-20L*TT) viol++; if(hasFlip(c)) ufl++; frel&=fRelations(x.c); }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(T),R(m),R(cs.size()),R(nfl),R(cl),R(fo),R(bt),R(lk)));
        out.add(row(R(rankOf(c3)),R(rankOf(c4)),R(viol),R(ufl),fl(frel),fl(b2),R(rej[0]),R(c3.size())));
        return rows(out); }

    // ================================================================================================ T1783-T1790 extended transfer matrix
    static final class XState { Session64Derivation.Sph K; int n0, f3, aut; long a; boolean stacked; int n23, n32, nst; }
    /**
     * T1783-T1790 (S65-Q06). Extended transfer matrix on ALL slice classes with at most 5 + m vertices (stacked and non-stacked), groupoid measure
     * (W_ij = #layers between fixed labelled slices / |Aut_j|) with stay a_i, all four cone layers, removals, and the exact 2-3 / 3-2 flip layers summed
     * over every orientation of the slice: W(2-3: i -> j) = sum over flips mu with result ~ j of sum_o N(o) u^(N32 region). Time-reversal consistency
     * of the layer counts (aut_j W_ij = aut_i W_ji, computed independently from both sides) is verified exactly. Fugacities are inputs. Input [y, z, u, m]
     * (m = 1, 2). Rows (8 columns):
     * <pre>
     * 0: [m, #states, #stacked states, #state pairs joined by flips, flag(layer counts time-reversal symmetric), flag(irreducible), flag(aperiodic: positive diagonal), primitivity exponent]
     * 1: [tr W^3 extended, tr W^3 stacked-only (same fugacities, flips off), lambda0 extended, lambda0 stacked, xi extended, xi stacked, #negative eigenvalues extended (exact), stacked (exact)]
     * 2..: per state sorted by (n0, -f3, |Aut|): [n0, f3, |Aut|, a = #stay layers, flag(stacked), #2-3 moves, #3-2 moves, #stellar moves (0 at the top level)]
     * </pre>
     */
    public static RationalMatrix extendedTransfer65(Rational[] in) { return memo("extendedTransfer65",in,()->extendedTransfer65Impl(in)); }
    static RationalMatrix extendedTransfer65Impl(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [y, z, u, m]"); Rational y=in[0], z=in[1], u=in[2]; positive(y,"y"); positive(z,"z"); positive(u,"u"); int m=intIn(in[3],1,2,"m");
        Session64Derivation.Cat cat=Session64Derivation.catalogue(3,5+m,false); List<XState> S=new ArrayList<>();
        for(Session64Derivation.Sph K:cat.reps) { XState x=new XState(); x.K=K; x.n0=K.n(); x.f3=K.f.length; x.aut=Session64Derivation.canon(K).aut; x.a=orientCount(K); x.stacked=x.f3==3*x.n0-10; S.add(x); }
        S.sort((p,q)->p.n0!=q.n0?Integer.compare(p.n0,q.n0):p.f3!=q.f3?Integer.compare(q.f3,p.f3):Integer.compare(p.aut,q.aut));
        Map<String,Integer> idx=new HashMap<>(); for(int i=0;i<S.size();i++) idx.put(S.get(i).K.key(),i); int s=S.size();
        int[][] lab=new int[s][s]; Map<Long,long[]> f23=new HashMap<>(), f32=new HashMap<>(); Region gB=region(3);
        Map<Integer,int[]> N23=new HashMap<>(), N32m=new HashMap<>(); for(int[][] L:layers(3)) N23.computeIfAbsent(layerPattern(L,gB.sideEdges),kk->new int[10])[layerN32(L)]++; for(int[][] L:layers(4)) N32m.computeIfAbsent(layerPattern(L,gB.sideEdges),kk->new int[10])[layerN32(L)]++;
        for(int i=0;i<s;i++) { XState x=S.get(i); Session64Derivation.Sph K=x.K; int n=x.n0;
            if(n<5+m) for(int f:K.f) { Integer j=idx.get(Session64Derivation.canon(Session64Derivation.stellarLabelled(K,f,n)).c.key()); if(j==null) throw MathFailure.undefined("class missing"); lab[i][j]++; x.nst++; }
            for(Session64Derivation.Move mv:Session64Derivation.moves(K)) { if(mv.k!=1&&mv.k!=2) continue; Integer j=idx.get(Session64Derivation.canon(mv.out).c.key()); if(j==null) throw MathFailure.undefined("flip class missing");
                int[] nm=flipNames(mv); int[][] bnd=new int[9][2]; for(int e=0;e<9;e++) { int X=nm[gB.sideEdges[e][0]], Y=nm[gB.sideEdges[e][1]]; bnd[e][0]=(1<<X)|(1<<Y); bnd[e][1]=X<Y?1:0; }
                Set<Integer> st=new HashSet<>(), se=new HashSet<>();
                if(mv.k==1) { st.add(mv.sigma); x.n23++; } else { for(int v:bits(mv.tau)) st.add(mv.sigma|(1<<v)); se.add(mv.sigma); x.n32++; }
                Map<Integer,Long> pc=orientPatterns(K,st,se,bnd); Map<Integer,int[]> tab=mv.k==1?N23:N32m; long[] acc=(mv.k==1?f23:f32).computeIfAbsent((long)i*1000+j,kk->new long[10]);
                for(Map.Entry<Integer,Long> en:pc.entrySet()) { int[] c=tab.get(en.getKey()); if(c==null) continue; for(int q=0;q<10;q++) acc[q]+=en.getValue()*c[q]; } } }
        boolean trs=f23.size()==f32.size(); for(Map.Entry<Long,long[]> e:f23.entrySet()) { int i=(int)(e.getKey()/1000), j=(int)(e.getKey()%1000); long[] r=f32.get((long)j*1000+i); if(r==null) { trs=false; continue; } for(int q=0;q<10;q++) trs&=S.get(j).aut*e.getValue()[q]==S.get(i).aut*r[q]; }
        Rational cp=conePolynomial(u); RationalMatrix W=xtransfer(S,lab,f23,f32,y,z,u,cp,true,null); List<Integer> stk=new ArrayList<>(); for(int i=0;i<s;i++) if(S.get(i).stacked) stk.add(i);
        RationalMatrix Ws=xtransfer(S,lab,f23,f32,y,z,u,cp,false,stk);
        int[] aut=new int[s]; for(int i=0;i<s;i++) aut[i]=S.get(i).aut; int[] auts=new int[stk.size()]; for(int i=0;i<stk.size();i++) auts[i]=aut[stk.get(i)];
        double[] sp=spectrum(W,aut), ss=spectrum(Ws,auts); int[] in1=Session58P1Integration.inertia(sym(W,aut)), in2=Session58P1Integration.inertia(sym(Ws,auts));
        boolean[][] P=new boolean[s][s]; boolean ap=true; for(int i=0;i<s;i++) { for(int j=0;j<s;j++) P[i][j]=W.get(i,j).signum()>0; ap&=P[i][i]; }
        boolean[][] Rr=P; int prim=0; for(int k=1;k<=4*s*s;k++) { boolean all=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) all&=Rr[i][j]; if(all) { prim=k; break; } boolean[][] nx=new boolean[s][s]; for(int i=0;i<s;i++) for(int l=0;l<s;l++) if(Rr[i][l]) for(int j=0;j<s;j++) if(P[l][j]) nx[i][j]=true; Rr=nx; }
        boolean[] reach=new boolean[s]; Deque<Integer> dq=new ArrayDeque<>(); reach[0]=true; dq.add(0); while(!dq.isEmpty()) { int x=dq.poll(); for(int j=0;j<s;j++) if(P[x][j]&&!reach[j]) { reach[j]=true; dq.add(j); } } boolean irr=true; for(boolean b:reach) irr&=b;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(m),R(s),R(stk.size()),R(f23.size()),fl(trs),fl(irr),fl(ap),R(prim)));
        out.add(row(tr3(W),tr3(Ws),dbl(sp[0]),dbl(ss[0]),dbl(sp[1]),dbl(ss[1]),R(in1[1]),R(in2[1])));
        for(XState x:S) out.add(row(R(x.n0),R(x.f3),R(x.aut),R(x.a),fl(x.stacked),R(x.n23),R(x.n32),R(x.nst)));
        return rows(out); }
    static RationalMatrix xtransfer(List<XState> S,int[][] lab,Map<Long,long[]> f23,Map<Long,long[]> f32,Rational y,Rational z,Rational u,Rational cp,boolean flips,List<Integer> keep) {
        int s=S.size(); Rational[][] w=new Rational[s][s]; for(Rational[] r:w) Arrays.fill(r,ZERO);
        for(int i=0;i<s;i++) { XState x=S.get(i); w[i][i]=w[i][i].add(R(x.a).multiply(y.pow(2*x.n0)).multiply(z.pow(2*x.f3)).multiply(u.pow(2*x.f3)));
            for(int j=0;j<s;j++) if(lab[i][j]>0) { XState q=S.get(j); Rational up=R(lab[i][j]*x.a).multiply(cp).multiply(y.pow(x.n0+q.n0)).multiply(z.pow(2*x.f3+3)).multiply(u.pow(2*x.f3)); w[i][j]=w[i][j].add(up); w[j][i]=w[j][i].add(up.multiply(Q(q.aut,x.aut))); } }
        if(flips) { for(int pass=0;pass<2;pass++) for(Map.Entry<Long,long[]> e:(pass==0?f23:f32).entrySet()) { int i=(int)(e.getKey()/1000), j=(int)(e.getKey()%1000); int f3=pass==0?S.get(i).f3:S.get(j).f3; int n=S.get(i).n0;
                for(int k=0;k<10;k++) if(e.getValue()[k]!=0) w[i][j]=w[i][j].add(R(e.getValue()[k]).multiply(y.pow(2*n)).multiply(z.pow(2*f3+1)).multiply(u.pow(2*f3-4+k))); } }
        if(keep==null) return new RationalMatrix(w); Rational[][] r=new Rational[keep.size()][keep.size()]; for(int a=0;a<keep.size();a++) for(int b=0;b<keep.size();b++) r[a][b]=w[keep.get(a)][keep.get(b)]; return new RationalMatrix(r); }
    /** {lambda0, xi = 1/ln(lambda0/max(|lambda1|, |lambda_min|))} of the symmetrised D^(-1/2) F D^(-1/2), F_ij = W_ij Aut_j. */
    static double[] spectrum(RationalMatrix W,int[] aut) { int s=W.rows(); double[][] a=new double[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) a[i][j]=toD(W.get(i,j).multiply(R(aut[j])))/Math.sqrt((double)aut[i]*aut[j]);
        double[] ev=Session64Derivation.jacobi(a)[0][0]; double l1=s>1?Math.max(Math.abs(ev[1]),Math.abs(ev[s-1])):0; return new double[]{ev[0],l1>0?1/Math.log(ev[0]/l1):0}; }

    // ================================================================================================ T1791-T1796 refinement and metric
    static double[][] invD(double[][] g) { int n=g.length; double[][] a=new double[n][2*n]; for(int i=0;i<n;i++) { for(int j=0;j<n;j++) a[i][j]=g[i][j]; a[i][n+i]=1; }
        for(int c=0;c<n;c++) { int p=c; for(int r=c+1;r<n;r++) if(Math.abs(a[r][c])>Math.abs(a[p][c])) p=r; double[] t=a[p]; a[p]=a[c]; a[c]=t; double d=a[c][c]; for(int j=0;j<2*n;j++) a[c][j]/=d; for(int r=0;r<n;r++) if(r!=c) { double f=a[r][c]; for(int j=0;j<2*n;j++) a[r][j]-=f*a[c][j]; } }
        double[][] o=new double[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) o[i][j]=a[i][n+j]; return o; }
    /** Dihedral angle at the codim-2 face opposite vertices {i, j} of a simplex given by its vertex-0 edge Gram matrix (barycentric gradients). */
    static double dihedral(double[][] G,int i,int j) { int n=G.length; double[][] K=invD(G); double[][] g=new double[n+1][n+1]; for(int a=1;a<=n;a++) for(int b=1;b<=n;b++) g[a][b]=K[a-1][b-1];
        for(int a=1;a<=n;a++) { double s=0; for(int b=1;b<=n;b++) s+=g[a][b]; g[0][a]=-s; g[a][0]=-s; } double s=0; for(int a=1;a<=n;a++) s-=g[0][a]; g[0][0]=s; return Math.acos(-g[i][j]/Math.sqrt(g[i][i]*g[j][j])); }
    /** Stellar subdivision of one simplex (edge Gram G, exact): new squared edge lengths, exact volume ratios, maximal deficit at the new codim-2 faces. */
    static Object[] stellarRefine(Rational[][] G) { int n=G.length; Rational[][] P=new Rational[n+2][n]; for(Rational[] r:P) Arrays.fill(r,ZERO); for(int i=1;i<=n;i++) P[i][i-1]=ONE; for(int i=0;i<n;i++) P[n+1][i]=Q(1,n+1);
        Rational detG=new RationalMatrix(G).determinant(); List<Rational> el=new ArrayList<>(); for(int k=0;k<=n;k++) { Rational[] d=new Rational[n]; for(int i=0;i<n;i++) d[i]=P[n+1][i].subtract(P[k][i]); el.add(form(G,d,d)); }
        boolean vol=true; Map<String,Double> ang=new HashMap<>();
        for(int omit=0;omit<=n;omit++) { int[] vs=new int[n+1]; int q=0; for(int v=0;v<=n;v++) if(v!=omit) vs[q++]=v; vs[n]=n+1; Rational[][] gs=new Rational[n][n]; double[][] gd=new double[n][n];
            for(int a=0;a<n;a++) for(int b=0;b<n;b++) { Rational[] da=new Rational[n], db=new Rational[n]; for(int i=0;i<n;i++) { da[i]=P[vs[a+1]][i].subtract(P[vs[0]][i]); db[i]=P[vs[b+1]][i].subtract(P[vs[0]][i]); } gs[a][b]=form(G,da,db); gd[a][b]=toD(gs[a][b]); }
            vol&=new RationalMatrix(gs).determinant().equals(detG.multiply(Q(1,(long)(n+1)*(n+1))));
            for(int i=0;i<=n;i++) for(int j=i+1;j<=n;j++) { int[] face=new int[n-1]; int p=0; boolean hasC=false; for(int k=0;k<=n;k++) if(k!=i&&k!=j) { face[p++]=vs[k]; hasC|=vs[k]==n+1; } if(!hasC) continue; Arrays.sort(face); ang.merge(Arrays.toString(face),dihedral(gd,i,j),Double::sum); } }
        double dev=0; for(double v:ang.values()) dev=Math.max(dev,Math.abs(2*Math.PI-v)); return new Object[]{el,vol,dev}; }
    static Rational form(Rational[][] G,Rational[] a,Rational[] b) { Rational s=ZERO; for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) s=s.add(a[i].multiply(G[i][j]).multiply(b[j])); return s; }
    /** First non-zero eigenvalue of the normalised graph Laplacian and of the plain graph Laplacian of the k-fold midpoint subdivision of the tetrahedron boundary. */
    static double[] surfaceSpectrum(int k) { List<int[]> tris=new ArrayList<>(Arrays.asList(new int[]{1,2,3},new int[]{0,2,3},new int[]{0,1,3},new int[]{0,1,2})); int nv=4;
        for(int it=0;it<k;it++) { Map<Long,Integer> mid=new HashMap<>(); List<int[]> nt=new ArrayList<>(); for(int[] t:tris) { int[] m=new int[3]; for(int e=0;e<3;e++) { int a=t[e], b=t[(e+1)%3]; long key=(long)Math.min(a,b)*100000+Math.max(a,b); Integer v=mid.get(key); if(v==null) { v=nv++; mid.put(key,v); } m[e]=v; }
                nt.add(new int[]{t[0],m[0],m[2]}); nt.add(new int[]{m[0],t[1],m[1]}); nt.add(new int[]{m[2],m[1],t[2]}); nt.add(new int[]{m[0],m[1],m[2]}); } tris=nt; }
        double[][] L=new double[nv][nv]; Set<Long> E=new HashSet<>(); for(int[] t:tris) for(int e=0;e<3;e++) { int a=Math.min(t[e],t[(e+1)%3]), b=Math.max(t[e],t[(e+1)%3]); if(E.add((long)a*100000+b)) { L[a][b]-=1; L[b][a]-=1; L[a][a]+=1; L[b][b]+=1; } }
        double[][] N=new double[nv][nv]; for(int i=0;i<nv;i++) for(int j=0;j<nv;j++) N[i][j]=L[i][j]/Math.sqrt(L[i][i]*L[j][j]);
        double[] en=Session64Derivation.jacobi(N)[0][0], el=Session64Derivation.jacobi(L)[0][0]; return new double[]{en[nv-2],el[nv-2]}; }
    /**
     * T1791-T1796 (S65-Q07). Refinement and metric. (a) 3D: the stellar subdivision of an equilateral tetrahedron gives new squared edge 3/8, exact sub-volumes V/4
     * and zero deficit at the new edges. (b) 4D: the barycentric subdivision of the AJL (4,1) simplex gives new squared edges NOT in {1, alpha} (39/100 and 6/25
     * at alpha = 3/4) and a vertex off every slice: refinement leaves the CDT length / foliation class. (c) On the 2-sphere the cotangent-FEM eigenvalue of the
     * midpoint-refined tetrahedron boundary is lambda_FEM = 4^(k+1) mu_1 (exact: all triangles equilateral, cot = 1/sqrt3, lumped mass deg A/3), and it
     * converges (differences fall by ~4 per step, O(h^2)); the plain graph Laplacian scaled by 4^k tends to a DIFFERENT limit (valence factor), so graph
     * spectra are not a geometric limit without a metric. No continuum limit or scale is established. Input [alpha]. Rows (8 columns):
     * <pre>
     * 0: [3D new squared edge, flag(3D sub-volumes exactly V/4), flag(3D new-edge deficits < 1e-12), alpha, 4D new squared edge to a low vertex, to the high vertex, flag(4D sub-volumes exactly V/5), flag(new lengths outside {1, alpha})]
     * 1: [lambda_FEM k = 0, 1, 2, 3, graph lambda1 4^k for k = 0, 1, 2, 3]
     * 2: [flag(FEM differences decreasing), last difference ratio, graph/FEM ratio at k = 3, flag(4D new-face deficits < 1e-9), flag(new vertex off-slice), flag(scale selected), flag(continuum limit established), 0]
     * </pre>
     */
    public static RationalMatrix refinementMetric65(Rational[] in) { return memo("refinementMetric65",in,()->refinementMetric65Impl(in)); }
    static RationalMatrix refinementMetric65Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational al=Session63Derivation.positiveAlpha(in[0]);
        Rational h=Q(1,2); Rational[][] G3={{ONE,h,h},{h,ONE,h},{h,h,ONE}}; Object[] r3=stellarRefine(G3); @SuppressWarnings("unchecked") List<Rational> e3=(List<Rational>)r3[0];
        Rational[][] G4=new Rational[4][4]; boolean[] low=LOW41; for(int i=1;i<5;i++) for(int j=1;j<5;j++) { Rational l0i=low[0]==low[i]?ONE:al, l0j=low[0]==low[j]?ONE:al, lij=i==j?ZERO:(low[i]==low[j]?ONE:al); G4[i-1][j-1]=l0i.add(l0j).subtract(lij).multiply(h); }
        Object[] r4=stellarRefine(G4); @SuppressWarnings("unchecked") List<Rational> e4=(List<Rational>)r4[0]; boolean outside=true; for(Rational e:e4) outside&=!e.equals(ONE)&&!e.equals(al);
        double[] fem=new double[4], gr=new double[4]; for(int k=0;k<4;k++) { double[] sp=surfaceSpectrum(k); fem[k]=Math.pow(4,k+1)*sp[0]; gr[k]=Math.pow(4,k)*sp[1]; }
        boolean dec=Math.abs(fem[3]-fem[2])<Math.abs(fem[2]-fem[1])&&Math.abs(fem[2]-fem[1])<Math.abs(fem[1]-fem[0]); double ratio=(fem[2]-fem[1])/(fem[3]-fem[2]);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(e3.get(0),fl((Boolean)r3[1]),fl((Double)r3[2]<1e-12),al,e4.get(0),e4.get(4),fl((Boolean)r4[1]),fl(outside)));
        out.add(row(dbl(fem[0]),dbl(fem[1]),dbl(fem[2]),dbl(fem[3]),dbl(gr[0]),dbl(gr[1]),dbl(gr[2]),dbl(gr[3])));
        out.add(row(fl(dec),dbl(ratio),dbl(gr[3]/fem[3]),fl((Double)r4[2]<1e-9),ONE,ZERO,ZERO,ZERO));
        return rows(out); }

    // ================================================================================================ T1801-T1804 radion stability
    /**
     * T1801-T1804 (S65-Q09). Radion stabilisation criterion. For V(b) = s1 A b^p1 + s2 B b^p2 with A, B > 0 (symbolic) a stationary point exists iff
     * s1 p1 s2 p2 < 0 (and p1 != p2), and it is a minimum iff s1 p1 (p1 - p2) > 0 (exact: V'' b^2 = s1 A p1 (p1 - p2) b^p1 at the stationary point). The native
     * Session-64 potential has ONE term c0 b^(-nInt) and runs away; no second native term exists (no internal metric, b2 = 0 on the native ensemble, no loop
     * data), so stabilisation needs an additional ingredient. Input [nInt, p1, p2, s1, s2]. Rows (8 columns):
     * <pre>
     * 0: [nInt, flag(single native term runs away), #native H = 0 terms, p1, p2, s1, s2, flag(stationary point exists)]
     * 1: [flag(minimum), p1 - p2, sign of b^(p1-p2) at stationarity, flag(numerical V''(b*) sign agrees at A = B = 1), flag(native b2 carrier available), flag(radion potential derived natively), flag(stable vacuum derived), 0]
     * </pre>
     */
    public static RationalMatrix radionStability65(Rational[] in) { return memo("radionStability65",in,()->radionStability65Impl(in)); }
    static RationalMatrix radionStability65Impl(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [nInt, p1, p2, s1, s2]"); int nInt=intIn(in[0],1,7,"nInt"), p1=intIn(in[1],-16,16,"p1"), p2=intIn(in[2],-16,16,"p2"), s1=intIn(in[3],-1,1,"s1"), s2=intIn(in[4],-1,1,"s2");
        if(p1==p2||p1==0||p2==0||s1==0||s2==0) throw MathFailure.invalid("need distinct non-zero powers and signs +-1");
        RationalMatrix rv=Session64Derivation.rvmChiRadion64(new Rational[]{R(4),R(nInt)}); boolean runaway=rv.get(2,4).equals(ONE);
        boolean stat=(long)s1*p1*s2*p2<0; boolean min=stat&&(long)s1*p1*(p1-p2)>0; int sign=Long.signum(-(long)s2*p2*s1*p1);
        boolean agree=true; if(stat) { double bs=Math.pow(-(double)(s2*p2)/(s1*p1),1.0/(p1-p2)); double v2=s1*p1*(p1-1.0)*Math.pow(bs,p1-2)+s2*p2*(p2-1.0)*Math.pow(bs,p2-2); agree=(v2>0)==min; }
        RationalMatrix ns=nonstackedEnsemble65(new Rational[]{R(4),ONE}); boolean carrier=!ns.get(1,5).equals(ONE);
        List<Rational[]> out=new ArrayList<>();
        out.add(row(R(nInt),fl(runaway),ONE,R(p1),R(p2),R(s1),R(s2),fl(stat)));
        out.add(row(fl(min),R(p1-p2),R(sign),fl(agree),fl(carrier),ZERO,ZERO,ZERO));
        return rows(out); }

    // ================================================================================================ T1805-T1808 global species obstruction
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return a.multiply(b).equals(b.multiply(a)); }
    /**
     * T1805-T1808 (S65-Q10). Global species obstruction: the Session-64 test at ONE base is repeated at EVERY base of the closed rational hinges. At each
     * base the commutant of the left Clifford action and the transported hinge holonomies is computed; where it equals Q[omega_R] with omega_R^2 a negative
     * scalar it is a field and no invariant species idempotent exists. Input [alpha]. Rows (8 columns):
     * <pre>
     * 0: [alpha, #hinges, #bases, #bases with commutant = Q[omega_R], #bases where it is a field, #bases with omega_R outside the commutant, min dim commutant, max dim commutant]
     * 1: [flag(global obstruction: a field base exists), flag(hinges partitioned by bases), omega_R^2 at the base with most hinges, flag(omega_R^2 equal on all field bases), #bases with commutant dim >= 3, flag(field at the base with most hinges), #hinges at that base, 0]
     * </pre>
     */
    public static RationalMatrix speciesGlobal65(Rational[] in) { return memo("speciesGlobal65",in,()->speciesGlobal65Impl(in)); }
    static RationalMatrix speciesGlobal65Impl(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=Session63Derivation.positiveAlpha(in[0]);
        List<Object[]> hs=Session64Derivation.hinges(alpha); Map<String,List<Object[]>> byBase=new LinkedHashMap<>(); for(Object[] h:hs) byBase.computeIfAbsent(Arrays.toString(((CDTGluedCarrier.Geo)h[0]).verts),z->new ArrayList<>()).add(h);
        String bestKey=null; for(Map.Entry<String,List<Object[]>> e:byBase.entrySet()) if(bestKey==null||e.getValue().size()>byBase.get(bestKey).size()) bestKey=e.getKey();
        int qom=0, fields=0, outC=0, dmin=Integer.MAX_VALUE, dmax=0, big=0, tot=0; Rational bestSq=ZERO; boolean bestField=false; Set<Rational> sqs=new HashSet<>();
        for(Map.Entry<String,List<Object[]>> e:byBase.entrySet()) { List<Object[]> at=e.getValue(); tot+=at.size(); CDTGluedCarrier.Geo base=(CDTGluedCarrier.Geo)at.get(0)[0]; RationalMatrix G=base.G;
            RationalMatrix[] c=Session63Derivation.cliffordLambda(G,1); RationalMatrix om=Session63Derivation.volume(Session63Derivation.rightLambda(G,1)); List<RationalMatrix> ga=new ArrayList<>(Arrays.asList(c));
            for(Object[] h:at) ga.add(Session63Derivation.compound(CDTGluedCarrier.M.of((RationalMatrix)h[1])).toRational()); int dA=Session63Derivation.commutantDim(ga);
            boolean omIn=true; for(RationalMatrix x:ga) omIn&=commutes(om,x); RationalMatrix om2=om.multiply(om); Rational sq=om2.get(0,0); boolean scalar=true; for(int i=0;i<om2.rows();i++) for(int j=0;j<om2.columns();j++) scalar&=om2.get(i,j).equals(i==j?sq:ZERO);
            boolean field=dA==2&&omIn&&scalar&&sq.signum()<0; if(dA==2&&omIn) qom++; if(field) { fields++; sqs.add(sq); } if(!omIn) outC++; if(dA>=3) big++; dmin=Math.min(dmin,dA); dmax=Math.max(dmax,dA);
            if(e.getKey().equals(bestKey)) { bestSq=scalar?sq:ZERO; bestField=field; } }
        List<Rational[]> out=new ArrayList<>();
        out.add(row(alpha,R(hs.size()),R(byBase.size()),R(qom),R(fields),R(outC),R(dmin),R(dmax)));
        out.add(row(fl(fields>0),fl(tot==hs.size()),bestSq,fl(sqs.size()<=1),R(big),fl(bestField),R(byBase.get(bestKey).size()),ZERO));
        return rows(out); }

    // ================================================================================================ T1809-T1816 P1 derivation graph and six-path ledger
    /**
     * T1809-T1816 (S65-Q11/Q12). P1 derivation graph rebuilt with the Session-65 results: nodes 0..20 and edges as in Session 64 (statuses recomputed by the
     * Session-64 operations) with updates from Session 65 (2 Regge geometry: exact linear identity, derived; 3 native action: non-unique (witness);
     * 4 measure: non-unique (non-absorbable cycles); 12 radion: runaway; 14 species: global obstruction), plus 21 non-stacked ensemble (constructed) and
     * 22 action/measure selection principle (BLOCKED: no native principle). Status codes 0 derived, 1 conditional, 2 numerical, 3 obstruction / no-go /
     * non-unique, 4 blocked. Followed by the six-path ledger: the five flags are DECLARED source-inspection entries of each path's own native structures (not
     * derived here), imports from P1 are 0 by policy, and the status is the one computed by the Session-64 six-path operation. Input [face, alpha]. Rows:
     * <pre>
     * 0..22: [node, status, #parents, #ancestors, #ancestors with status 4, flag(all ancestors derived), source session (64 or 65), 0]
     * 23: [#nodes, #edges, flag(acyclic), #status 0, #status 1, #status 2 or 3, #status 4, flag(SM node blocked)]
     * 24..29: [path 1..6, own configuration space, unique native action, native measure, native transition law, continuum candidate, #imports from P1, status]
     * </pre>
     */
    public static RationalMatrix p1DerivationGraph65(Rational[] in) { return memo("p1DerivationGraph65",in,()->p1DerivationGraph65Impl(in)); }
    static RationalMatrix p1DerivationGraph65Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]"); Rational alpha=Session63Derivation.positiveAlpha(in[1]);
        RationalMatrix g64=Session64Derivation.p1DerivationGraph64(in); int N=23; int[] st=new int[N]; int[] src=new int[N]; for(int i=0;i<21;i++) { st[i]=g64.get(i,1).numerator().intValue(); src[i]=64; }
        Rational a=alpha.compareTo(Q(7,12))>0?alpha:Q(3,4);
        RationalMatrix re=reggeExact65(new Rational[]{a}), ac=actionIdentifiability65(new Rational[]{ONE}), me=measureIdentifiability65(new Rational[]{Q(1,2),ONE,ONE,R(3)}), ns=nonstackedEnsemble65(new Rational[]{R(4),ONE});
        RationalMatrix ra=radionStability65(new Rational[]{R(2),R(-2),R(-4),R(-1),ONE}), sg=speciesGlobal65(new Rational[]{alpha});
        st[2]=re.get(1,0).equals(ONE)?0:2; src[2]=65; st[3]=ac.get(1,6).equals(ONE)?3:1; src[3]=65; st[4]=me.get(4,3).equals(ZERO)?3:1; src[4]=65; st[12]=ra.get(0,1).equals(ONE)?3:1; src[12]=65; st[14]=sg.get(1,0).equals(ONE)?3:1; src[14]=65;
        st[21]=ns.get(0,4).equals(ns.get(0,2))&&ns.get(0,6).equals(ns.get(0,2))&&ns.get(0,7).equals(ns.get(0,2))?0:2; src[21]=65; st[22]=4; src[22]=65;
        int[][] E={{0,1},{1,2},{2,3},{1,4},{3,5},{4,5},{5,6},{6,7},{2,7},{1,8},{8,7},{9,7},{5,13},{10,11},{7,11},{10,12},{11,12},{14,15},{2,15},{7,15},{15,16},{16,20},{17,20},{18,20},{15,20},{7,19},{19,20},{12,20},{13,20},{3,19},
            {1,21},{21,3},{21,4},{21,5},{22,3},{22,4}};
        List<List<Integer>> par=new ArrayList<>(); for(int i=0;i<N;i++) par.add(new ArrayList<>()); for(int[] e:E) par.get(e[1]).add(e[0]);
        int[] indeg=new int[N]; for(int[] e:E) indeg[e[1]]++; Deque<Integer> q=new ArrayDeque<>(); for(int i=0;i<N;i++) if(indeg[i]==0) q.add(i); int seen=0; while(!q.isEmpty()) { int x=q.poll(); seen++; for(int[] e:E) if(e[0]==x&&--indeg[e[1]]==0) q.add(e[1]); }
        List<Rational[]> out=new ArrayList<>(); int[] cnt=new int[5];
        for(int i=0;i<N;i++) { Set<Integer> anc=new HashSet<>(); Deque<Integer> d=new ArrayDeque<>(par.get(i)); while(!d.isEmpty()) { int x=d.poll(); if(anc.add(x)) d.addAll(par.get(x)); } int b=0; boolean der=true; for(int x:anc) { if(st[x]==4) b++; der&=st[x]==0; }
            out.add(row(R(i),R(st[i]),R(par.get(i).size()),R(anc.size()),R(b),fl(der),R(src[i]),ZERO)); cnt[st[i]]++; }
        out.add(row(R(N),R(E.length),fl(seen==N),R(cnt[0]),R(cnt[1]),R(cnt[2]+cnt[3]),R(cnt[4]),fl(st[20]==4)));
        int[][] led={{1,0,0,1,0},{1,0,0,0,0},{1,1,0,0,0},{0,0,0,0,0},{1,0,0,0,0},{0,0,0,0,0}}; RationalMatrix sp=Session64Derivation.sixPath64(new Rational[]{R(3)});
        for(int p=1;p<=6;p++) { int[] l=led[p-1]; out.add(row(R(p),R(l[0]),R(l[1]),R(l[2]),R(l[3]),R(l[4]),ZERO,sp.get(p-1,6))); }
        return rows(out); }
}
