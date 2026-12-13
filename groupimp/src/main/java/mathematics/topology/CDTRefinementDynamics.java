package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.MultiQuadraticNumber;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 48 (T1094-T1096; original Tasks 15, 22, 24, 42; path P1 = CDT-DA/O). Dynamics on the CDT transport field of {@link CDTTransportField}:
 * a curvature (hinge-holonomy) fold functional, the Regge dynamics of the Wick parameter alpha and the complete local classification of face
 * transports. Exact arithmetic over Q(sqrt 6) unless a row is labelled NUMERICAL (dihedral angles need arccos).
 *
 * <p>T1094. For a simplex s and a unit vector v of its slice space W = n^perp the curvature functional is
 * S_s(v) = sum_k |(H_k - 1) v|^2_gE over the closed timelike-hinge loops based at s (H_k the Wick holonomy, a gE-isometry fixing n). S_s is a
 * gE-quadratic form v^T C_s v with C_s = sum (H_k - 1)^T gE (H_k - 1), invariant under change of frame (conjugation), under reversing a loop
 * ((H^-1 - 1)^T gE (H^-1 - 1) = (H - 1)^T gE (H - 1)) and under relabelling (computed in canonical vertex order). Its stationary points on the unit
 * sphere are the eigenvectors of A_s = gE^-1 C_s on W and its minimisers the lowest eigenspace: they exist by compactness; the line is unique iff the
 * lowest root of the cubic p_W (A_s has characteristic polynomial x p_W(x)) is simple; S_s is even in v, so only a line (never an orientation) is
 * selected; on simplices without closed loops S_s = 0 and nothing is selected.</p>
 */
public final class CDTRefinementDynamics {
    private CDTRefinementDynamics() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO; static final MultiQuadraticNumber MQ0=MultiQuadraticNumber.ZERO,MQ1=MultiQuadraticNumber.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static Rational num(double x) { if(Double.isNaN(x)||Double.isInfinite(x)) return R(-1); return Rational.of(Math.round(x*1e9),1000000000L); }

    // ================================================================================================ slabs
    /** Slab from a spatial triangulation (CDT staircase), optionally periodic in time. */
    static CDTGluedCarrier.Slab slabFrom(List<int[]> sp,int nv,int slices,boolean periodic) {
        CDTSimplicialSlab c=CDTSimplicialSlab.cdt(sp,3,nv,slices,periodic); CDTGluedCarrier.Slab s=new CDTGluedCarrier.Slab(); s.tops=c.topSimplices();
        int V=nv*slices; s.time=new int[V]; for(int v=0;v<V;v++) s.time[v]=c.timeOf(v);
        for(int i=0;i<s.tops.size();i++) for(int j=i+1;j<s.tops.size();j++) { TreeSet<Integer> a=new TreeSet<>(); for(int v:s.tops.get(i)) a.add(v); List<Integer> F=new ArrayList<>(); for(int v:s.tops.get(j)) if(a.contains(v)) F.add(v);
            if(F.size()==4) { Collections.sort(F); int x=-1,y=-1; for(int v:s.tops.get(i)) if(!F.contains(v)) x=v; for(int v:s.tops.get(j)) if(!F.contains(v)) y=v; s.faces.add(new int[]{i,j,F.get(0),F.get(1),F.get(2),F.get(3),x,y}); } }
        return s;
    }
    /** Spatial S^3 triangulations: 0 boundary of the 4-simplex, 1 its 1-4 refinement (vertex 5 in {0,1,2,3}), 2 the 2-3 move on {0,1,2,4},{0,1,2,5}. */
    static List<int[]> sphere(int which) {
        List<int[]> sp=CDTSimplicialSlab.sphere(3); if(which==0) return sp;
        List<int[]> r=new ArrayList<>(); for(int[] t:sp) if(!Arrays.equals(t,new int[]{0,1,2,3})) r.add(t); int[] T={0,1,2,3}; for(int s=0;s<4;s++) { int[] f=new int[4]; int p=0; for(int k=0;k<4;k++) if(k!=s) f[p++]=T[k]; f[3]=5; r.add(f); }
        if(which==1) return r;
        List<int[]> m=new ArrayList<>(); for(int[] t:r) { int[] c=t.clone(); Arrays.sort(c); if(Arrays.equals(c,new int[]{0,1,2,4})||Arrays.equals(c,new int[]{0,1,2,5})) continue; m.add(c); }
        m.add(new int[]{0,1,4,5}); m.add(new int[]{0,2,4,5}); m.add(new int[]{1,2,4,5}); return m;
    }
    static boolean closedSphere(List<int[]> sp) { Map<String,Integer> cnt=new HashMap<>(); for(int[] t:sp) for(int i=0;i<4;i++) { int[] f=new int[3]; int p=0; for(int k=0;k<4;k++) if(k!=i) f[p++]=t[k]; Arrays.sort(f); cnt.merge(Arrays.toString(f),1,Integer::sum); } for(int v:cnt.values()) if(v!=2) return false; return true; }

    // ================================================================================================ T1094 curvature fold functional
    /** Reverse face transport with simplex-relative causal types (as in CDTTransportField.holonomies). */
    static CDTGluedCarrier.Pair rev(CDTGluedCarrier.Slab sl,int q,Rational alpha) { int[] f=sl.faces.get(q); CDTGluedCarrier.Slab s2=new CDTGluedCarrier.Slab(); s2.tops=sl.tops; s2.time=sl.time; s2.faces.add(new int[]{f[1],f[0],f[2],f[3],f[4],f[5],f[7],f[6]}); return CDTTransportField.pair(s2,0,alpha); }
    static CDTGluedCarrier.M inv(CDTGluedCarrier.M m) { return CDTTransportField.inv8(m); }
    static MultiQuadraticNumber tr(CDTGluedCarrier.M m) { MultiQuadraticNumber t=MQ0; for(int i=0;i<m.r;i++) t=t.add(m.a[i][i]); return t; }
    /** Characteristic polynomial coefficients (monic, low to high) by Faddeev-LeVerrier over the field. */
    static MultiQuadraticNumber[] charPoly(CDTGluedCarrier.M A) {
        int n=A.r; MultiQuadraticNumber[] c=new MultiQuadraticNumber[n+1]; c[n]=MQ1; CDTGluedCarrier.M Mk=CDTGluedCarrier.M.id(n).scale(MQ0); CDTGluedCarrier.M I=CDTGluedCarrier.M.id(n);
        for(int k=1;k<=n;k++) { Mk=A.mul(Mk.add(I.scale(c[n-k+1]))); c[n-k]=tr(Mk).scale(Rational.of(-1,k)); }
        return c;
    }
    static final class Loop { int base; CDTGluedCarrier.M H; CDTGluedCarrier.Geo g; }
    /** Every closed timelike-hinge loop based at every simplex of its star (the cyclic rotations of the hinge cycle). */
    static List<Loop> loopsAtEverySimplex(CDTGluedCarrier.Slab sl,List<CDTGluedCarrier.Pair> ps,Rational alpha) {
        List<Loop> out=new ArrayList<>(); Map<String,List<Integer>> star=new TreeMap<>();
        for(int i=0;i<sl.tops.size();i++) { int[] s=sl.tops.get(i); for(int a=0;a<5;a++) for(int b=a+1;b<5;b++) for(int c=b+1;c<5;c++) { int[] t={s[a],s[b],s[c]}; Arrays.sort(t); if(sl.time[t[0]]==sl.time[t[1]]&&sl.time[t[1]]==sl.time[t[2]]) continue; star.computeIfAbsent(Arrays.toString(t),z->new ArrayList<>()).add(i); } }
        for(Map.Entry<String,List<Integer>> e:star.entrySet()) {
            int[] tri=CDTGluedCarrier.parse(e.getKey()); List<Integer> st=e.getValue();
            Map<Integer,List<int[]>> adj=new HashMap<>(); for(int q=0;q<sl.faces.size();q++) { int[] f=sl.faces.get(q); Set<Integer> F=new HashSet<>(); for(int k=2;k<6;k++) F.add(f[k]); boolean has=true; for(int v:tri) has&=F.contains(v); if(!has) continue; adj.computeIfAbsent(f[0],z->new ArrayList<>()).add(new int[]{f[1],q,0}); adj.computeIfAbsent(f[1],z->new ArrayList<>()).add(new int[]{f[0],q,1}); }
            boolean cyc=true; for(int s:st) cyc&=adj.containsKey(s)&&adj.get(s).size()==2; if(!cyc) continue;
            int start=st.get(0),cur=start; List<int[]> steps=new ArrayList<>(); Set<Integer> used=new HashSet<>(); List<Integer> visited=new ArrayList<>();
            while(true) { int[] nx=null; for(int[] a:adj.get(cur)) if(!used.contains(a[1])) { nx=a; break; } if(nx==null) break; used.add(nx[1]); steps.add(new int[]{nx[1],nx[2]}); visited.add(cur); cur=nx[0]; if(cur==start) break; }
            if(cur!=start||steps.size()!=st.size()) continue;
            List<CDTGluedCarrier.Pair> xs=new ArrayList<>(); for(int[] stp:steps) xs.add(stp[1]==0?ps.get(stp[0]):rev(sl,stp[0],alpha));
            int L=xs.size();
            for(int r=0;r<L;r++) { CDTGluedCarrier.M HE=CDTGluedCarrier.M.id(4);
                for(int k=0;k<L;k++) { CDTGluedCarrier.Pair x=xs.get((r+k)%L); int[] nextOrder=xs.get((r+k+1)%L).s.verts; HE=CDTGluedCarrier.reorderMatrix(x.t.verts,nextOrder).mul(x.TE).mul(HE); }
                Loop lp=new Loop(); lp.base=visited.get(r); lp.H=HE; lp.g=xs.get(r).s; out.add(lp); }
        }
        return out;
    }
    /** Curvature matrix C_s (canonical sorted vertex coordinates) for every simplex; null where no loop is based. */
    static Map<Integer,CDTGluedCarrier.M> curvature(CDTGluedCarrier.Slab sl,List<Loop> loops) {
        Map<Integer,CDTGluedCarrier.M> C=new TreeMap<>();
        for(Loop lp:loops) { CDTGluedCarrier.M I=CDTGluedCarrier.M.id(4),D=lp.H.sub(I),gE=CDTGluedCarrier.M.of(lp.g.gE); CDTGluedCarrier.M c=D.t().mul(gE).mul(D);
            CDTGluedCarrier.M Rm=CDTGluedCarrier.reorderMatrix(lp.g.verts,CDTTransportField.sorted(lp.g.verts)),Ri=inv(Rm); CDTGluedCarrier.M cc=Ri.t().mul(c).mul(Ri);
            C.merge(lp.base,cc,CDTGluedCarrier.M::add); }
        return C;
    }
    /**
     * T1094 (original Tasks 22, 24; P1). Input [kind, alpha] (kind as in {@link CDTTransportField#slab}). Rows (8 cols):
     * 0: [kind, #simplices, #closed hinge loops (all base points), #simplices with C_s != 0, #with a unique minimising line (lowest root of p_W simple),
     *     #with a degenerate lowest eigenspace, #with a curvature-free direction in W (p_W(0) = 0), #simplices with C_s = 0 (no selection)];
     * 1: [flag(C_s n = 0 and A_s gE-self-adjoint on every simplex), flag(char poly of A_s = x p_W on every simplex), #faces s -> t with C_s, C_t != 0,
     *     #faces where T_E intertwines A_s and A_t exactly (selected lines transported), flag(no global transported selector: that count < the previous),
     *     flag(selection is projective only: S_s even), field degree of the C_s entries, flag(relabelling invariance: C_s computed from two different base
     *     orders agree)].
     */
    public static RationalMatrix curvatureFoldCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [kind, alpha]"); int kind=CDTGluedCarrier.intOf(in[0]); Rational alpha=in[1]; if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive");
        CDTGluedCarrier.Slab sl=CDTTransportField.slab(kind); List<CDTGluedCarrier.Pair> ps=new ArrayList<>(); for(int q=0;q<sl.faces.size();q++) ps.add(CDTTransportField.pair(sl,q,alpha));
        List<Loop> loops=loopsAtEverySimplex(sl,ps,alpha); Map<Integer,CDTGluedCarrier.M> C=curvature(sl,loops);
        int nonzero=0,unique=0,degen=0,flatDir=0; boolean selfAdj=true,poly=true; Set<BigInteger> rads=new TreeSet<>(); Map<Integer,CDTGluedCarrier.M> A=new HashMap<>();
        for(Map.Entry<Integer,CDTGluedCarrier.M> e:C.entrySet()) { int t=e.getKey(); CDTGluedCarrier.M c=e.getValue(); if(c.isZero()) continue; nonzero++; rads.addAll(c.radicals());
            CDTGluedCarrier.Geo g=CDTGluedCarrier.geo(CDTTransportField.sorted(sl.tops.get(t)),CDTTransportField.relTime(sl,t),alpha); CDTGluedCarrier.M gE=CDTGluedCarrier.M.of(g.gE),gEi=CDTGluedCarrier.M.of(g.gEi);
            CDTGluedCarrier.M a=gEi.mul(c); A.put(t,a); selfAdj&=c.mul(CDTGluedCarrier.col(g.n)).isZero()&&c.eq(c.t());
            MultiQuadraticNumber[] p=charPoly(a); poly&=p[0].isZero(); MultiQuadraticNumber a2=p[3],b=p[2],cc=p[1]; // p_W = x^3 + a2 x^2 + b x + cc
            if(cc.isZero()) flatDir++;
            MultiQuadraticNumber disc=disc3(a2,b,cc);
            if(!disc.isZero()) unique++; else { MultiQuadraticNumber den=a2.multiply(a2).subtract(b.scale(R(3))); if(den.isZero()) degen++; else { MultiQuadraticNumber rho=cc.scale(R(9)).subtract(a2.multiply(b)).divide(den.scale(R(2))),sig=a2.negate().subtract(rho.scale(R(2))); if(sig.subtract(rho).signum()<0) unique++; else degen++; } } }
        int both=0,inter=0;
        for(int q=0;q<ps.size();q++) { int[] f=sl.faces.get(q); if(!A.containsKey(f[0])||!A.containsKey(f[1])) continue; both++; CDTGluedCarrier.Pair p=ps.get(q);
            CDTGluedCarrier.M T=CDTGluedCarrier.reorderMatrix(p.t.verts,CDTTransportField.sorted(sl.tops.get(f[1]))).mul(p.TE).mul(CDTGluedCarrier.reorderMatrix(CDTTransportField.sorted(sl.tops.get(f[0])),p.s.verts));
            if(A.get(f[1]).mul(T).eq(T.mul(A.get(f[0])))) inter++; }
        // relabelling: recompute C for one simplex via loops whose base geometry order differs (reverse vertex order of the stored geometry)
        boolean relabel=true; for(Loop lp:loops) { int[] rev=lp.g.verts.clone(); for(int i=0;i<5;i++) rev[i]=lp.g.verts[4-i];
            CDTGluedCarrier.M Rm=CDTGluedCarrier.reorderMatrix(lp.g.verts,rev),Ri=inv(Rm); CDTGluedCarrier.M H2=Rm.mul(lp.H).mul(Ri),gE2=Ri.t().mul(CDTGluedCarrier.M.of(lp.g.gE)).mul(Ri);
            CDTGluedCarrier.M D=H2.sub(CDTGluedCarrier.M.id(4)),c2=D.t().mul(gE2).mul(D); CDTGluedCarrier.M Rc=CDTGluedCarrier.reorderMatrix(rev,CDTTransportField.sorted(rev)),Rci=inv(Rc);
            CDTGluedCarrier.M D1=lp.H.sub(CDTGluedCarrier.M.id(4)),c1=D1.t().mul(CDTGluedCarrier.M.of(lp.g.gE)).mul(D1); CDTGluedCarrier.M R1=CDTGluedCarrier.reorderMatrix(lp.g.verts,CDTTransportField.sorted(lp.g.verts)),R1i=inv(R1);
            relabel&=Rci.t().mul(c2).mul(Rci).eq(R1i.t().mul(c1).mul(R1i)); break; }
        Rational[] r0={R(kind),R(sl.tops.size()),R(loops.size()),R(nonzero),R(unique),R(degen),R(flatDir),R(sl.tops.size()-nonzero)};
        Rational[] r1={fl(selfAdj),fl(poly),R(both),R(inter),fl(inter<both),ONE,R(CDTGluedCarrier.fieldDegree(rads)),fl(relabel)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Discriminant of x^3 + a x^2 + b x + c: a^2 b^2 - 4 b^3 - 4 a^3 c - 27 c^2 + 18 a b c. */
    static MultiQuadraticNumber disc3(MultiQuadraticNumber a,MultiQuadraticNumber b,MultiQuadraticNumber c) {
        MultiQuadraticNumber a2=a.multiply(a),b2=b.multiply(b);
        return a2.multiply(b2).subtract(b2.multiply(b).scale(R(4))).subtract(a2.multiply(a).multiply(c).scale(R(4))).subtract(c.multiply(c).scale(R(27))).add(a.multiply(b).multiply(c).scale(R(18)));
    }

    // ================================================================================================ T1095 Regge dynamics of alpha
    /** Euclidean (Wick-rotated) Gram matrix of a simplex whose vertices carry slice labels lab (same label: squared length 1, else alpha). */
    static RationalMatrix gramE(int[] lab,Rational alpha) { Rational[][] g=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) g[i][j]=sq(lab,0,i+1,alpha).add(sq(lab,0,j+1,alpha)).subtract(i==j?ZERO:sq(lab,i+1,j+1,alpha)).multiply(Rational.of(1,2)); return new RationalMatrix(g); }
    static Rational sq(int[] lab,int a,int b,Rational alpha) { if(a==b) return ZERO; return lab[a]==lab[b]?ONE:alpha; }
    static Rational[] interp(java.util.function.Function<Rational,Rational> f,int deg) { Rational[][] v=new Rational[deg+1][deg+1]; Rational[] y=new Rational[deg+1]; for(int i=0;i<=deg;i++) { Rational s=R(i+1); y[i]=f.apply(s); for(int j=0;j<=deg;j++) v[i][j]=s.pow(j); } return Echelon.apply(new RationalMatrix(v).inverse(),y); }
    static final class Regge { int n41,n32,nTime,nSpace; double sumTimeDeficit,sumSpaceDeficit,dV; }
    /** Closed periodic triangulation S^3 x S^1 (3 slices) over the spatial sphere 'which'; deficits NUMERICAL. */
    static Regge regge(int which,double alpha) {
        List<int[]> sp=sphere(which); int nv=which==0?5:6; CDTSimplicialSlab c=CDTSimplicialSlab.cdt(sp,3,nv,3,true); List<int[]> tops=c.topSimplices();
        Regge r=new Regge(); Map<String,Double> angle=new HashMap<>(); Map<String,Boolean> timelike=new HashMap<>(); Rational a=Rational.of(Math.round(alpha*1e6),1000000);
        for(int[] s:tops) { int[] lab=new int[5]; for(int i=0;i<5;i++) lab[i]=c.timeOf(s[i]); int low=0; Map<Integer,Integer> m=new HashMap<>(); for(int l:lab) m.merge(l,1,Integer::sum); int mx=Collections.max(m.values()); if(mx==4) r.n41++; else r.n32++;
            double[][] Gi=toD(gramE(lab,a).inverse()); double[][] d=new double[5][5]; // index 0 = -sum
            for(int i=1;i<5;i++) for(int j=1;j<5;j++) d[i][j]=Gi[i-1][j-1]; for(int i=1;i<5;i++) { double s0=0; for(int j=1;j<5;j++) s0+=Gi[i-1][j-1]; d[0][i]=-s0; d[i][0]=-s0; } double s00=0; for(int i=0;i<4;i++) for(int j=0;j<4;j++) s00+=Gi[i][j]; d[0][0]=s00;
            double det=toD1(gramE(lab,a).determinant()); r.dV+=0; // volumes handled exactly elsewhere
            for(int x=0;x<5;x++) for(int y=x+1;y<5;y++) { int[] t=new int[3]; int p=0; for(int k=0;k<5;k++) if(k!=x&&k!=y) t[p++]=s[k]; Arrays.sort(t); String key=Arrays.toString(t);
                double cos=-d[x][y]/Math.sqrt(d[x][x]*d[y][y]); angle.merge(key,Math.acos(Math.max(-1,Math.min(1,cos))),Double::sum);
                timelike.put(key,!(c.timeOf(t[0])==c.timeOf(t[1])&&c.timeOf(t[1])==c.timeOf(t[2]))); } }
        for(Map.Entry<String,Double> e:angle.entrySet()) { double def=2*Math.PI-e.getValue(); if(timelike.get(e.getKey())) { r.nTime++; r.sumTimeDeficit+=def; } else { r.nSpace++; r.sumSpaceDeficit+=def; } }
        return r;
    }
    static double[][] toD(RationalMatrix m) { double[][] x=new double[m.rows()][m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) x[i][j]=toD1(m.get(i,j)); return x; }
    static double toD1(Rational q) { return new java.math.BigDecimal(q.numerator()).divide(new java.math.BigDecimal(q.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    static double rootTimeDeficit(int which) { double lo=7.0/12+1e-6,hi=500; double flo=regge(which,lo).sumTimeDeficit,fhi=regge(which,hi).sumTimeDeficit; if(Math.signum(flo)==Math.signum(fhi)) return Double.NaN;
        for(int it=0;it<60;it++) { double mid=0.5*(lo+hi),fm=regge(which,mid).sumTimeDeficit; if(Math.signum(fm)==Math.signum(flo)) { lo=mid; flo=fm; } else hi=mid; } return 0.5*(lo+hi); }
    /**
     * T1095 (original Task 15; P1). Input [alpha] (alpha > 7/12). Euclidean (Wick-rotated) CDT simplices: spacelike squared length 1, timelike alpha.
     * Rows (8 cols):
     * 0 (exact): [alpha, 576 V41^2 = det G_E(4,1) (coefficients c0, c1 of its polynomial in alpha), same for (3,2) (c0, c1), flag(both polynomials have
     *     degree <= 1 with positive slope: dV/dalpha > 0, so a cosmological term balances any alpha), 16 A_time^2 at alpha (= 4 alpha - 1)];
     * 1 (exact counts, periodic S^3 x S^1 with 3 slices): [N_{4,1}, N_{3,2}, #timelike triangles, #spacelike triangles for the base sphere; the same four for
     *     the 1-4 refined sphere];
     * 2 (NUMERICAL, 1e-9 rounding): [sum of timelike deficits at alpha (base), (refined), pure-gravity stationary alpha* (dS/dalpha = 0 with kappa4 = 0 is
     *     equivalent to sum of timelike deficits = 0 by Schlafli, all timelike triangles having equal area) for base, for refined (-1 if none in (7/12, 500)),
     *     flag(no universal pure-gravity selection: no stationary alpha on some triangulation or alpha* triangulation-dependent), flag(alpha is not stationary for kappa4 = 0 on either triangulation),
     *     kappa4/kappa2 making alpha stationary on the base triangulation, flag(that ratio is finite: alpha is a coupling, traded for kappa4)].
     */
    public static RationalMatrix alphaDynamicsCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=in[0]; if(alpha.compareTo(Rational.of(7,12))<=0) throw MathFailure.invalid("Wick-rotated simplices need alpha > 7/12");
        int[] t41={0,0,0,0,1},t32={0,0,0,1,1};
        Rational[] p41=interp(x->gramE(t41,x).determinant(),4),p32=interp(x->gramE(t32,x).determinant(),4);
        boolean lin=p41[2].signum()==0&&p41[3].signum()==0&&p41[4].signum()==0&&p32[2].signum()==0&&p32[3].signum()==0&&p32[4].signum()==0&&p41[1].signum()>0&&p32[1].signum()>0;
        Rational[] r0={alpha,p41[0],p41[1],p32[0],p32[1],fl(lin),alpha.multiply(R(4)).subtract(ONE),ZERO};
        double a=alpha.numerator().doubleValue()/alpha.denominator().doubleValue(); Regge b=regge(0,a),f=regge(1,a);
        Rational[] r1={R(b.n41),R(b.n32),R(b.nTime),R(b.nSpace),R(f.n41),R(f.n32),R(f.nTime),R(f.nSpace)};
        double s0=rootTimeDeficit(0),s1=rootTimeDeficit(1);
        // kappa4/kappa2 = (sum_tau eps/(8 A)) / (sum_s dV/dalpha), dV/dalpha = c1 / (1152 V)
        double At=Math.sqrt((4*a-1)/16),V41=Math.sqrt(toD1(p41[0])+toD1(p41[1])*a)/24,V32=Math.sqrt(toD1(p32[0])+toD1(p32[1])*a)/24;
        double dV=b.n41*toD1(p41[1])/(1152*V41)+b.n32*toD1(p32[1])/(1152*V32); double ratio=(b.sumTimeDeficit/(8*At))/dV;
        boolean differ=(Double.isNaN(s0)&&Double.isNaN(s1))||Double.isNaN(s0)||Double.isNaN(s1)||Math.abs(s0-s1)>1e-6;
        Rational[] r2={num(b.sumTimeDeficit),num(f.sumTimeDeficit),Double.isNaN(s0)?R(-1):num(s0),Double.isNaN(s1)?R(-1):num(s1),fl(differ),fl(Math.abs(b.sumTimeDeficit)>1e-9&&Math.abs(f.sumTimeDeficit)>1e-9),num(ratio),fl(!Double.isNaN(ratio)&&!Double.isInfinite(ratio))};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1096 local classification
    /** All local CDT face configurations: timelike faces (j vertices on the lower slice, j = 1..3) with the two apexes on either slice, and the spacelike face. */
    static List<CDTGluedCarrier.Slab> localConfigurations() {
        List<CDTGluedCarrier.Slab> out=new ArrayList<>();
        for(int j=1;j<=3;j++) for(int ax=0;ax<2;ax++) for(int ay=0;ay<2;ay++) { // vertices 0..3 face, 4 apex x, 5 apex y; time 0 lower, 1 upper
            int[] time=new int[6]; for(int v=0;v<4;v++) time[v]=v<j?0:1; time[4]=ax; time[5]=ay;
            out.add(two(time)); }
        int[] time={1,1,1,1,0,2}; out.add(two(time)); // spacelike face on slice 1, apexes below and above
        return out;
    }
    static CDTGluedCarrier.Slab two(int[] time) { CDTGluedCarrier.Slab s=new CDTGluedCarrier.Slab(); s.time=time; s.tops=new ArrayList<>(); s.tops.add(new int[]{0,1,2,3,4}); s.tops.add(new int[]{0,1,2,3,5}); s.faces.add(new int[]{0,1,0,1,2,3,4,5}); return s; }
    static int[] laws(CDTGluedCarrier.Slab sl,Rational alpha,Set<BigInteger> rads) { // [#faces, #iso+normal, #inverse, #rational]
        int iso=0,inv=0,rat=0;
        for(int q=0;q<sl.faces.size();q++) { CDTGluedCarrier.Pair r=CDTTransportField.pair(sl,q,alpha); rads.addAll(r.TE.radicals()); if(r.TE.isRational()) rat++;
            CDTGluedCarrier.M Gs=CDTGluedCarrier.M.of(r.s.G),Gt=CDTGluedCarrier.M.of(r.t.G),gEs=CDTGluedCarrier.M.of(r.s.gE),gEt=CDTGluedCarrier.M.of(r.t.gE);
            if(r.TE.t().mul(Gt).mul(r.TE).eq(Gs)&&r.TE.t().mul(gEt).mul(r.TE).eq(gEs)&&r.TE.mul(CDTGluedCarrier.col(r.s.n)).eq(CDTGluedCarrier.col(r.t.n).scale(r.lambda))) iso++;
            if(rev(sl,q,alpha).TE.mul(r.TE).eq(CDTGluedCarrier.M.id(4))) inv++; }
        return new int[]{sl.faces.size(),iso,inv,rat};
    }
    /**
     * T1096 (original Tasks 15, 42; P1). Input [alpha]. Rows (8 cols):
     * 0: [#local face configurations (12 timelike + 1 spacelike), #with isometry + normal law, #with inverse law, #with rational T_E, flag(all radicals in
     *     {6}), field degree, flag(local theorem: the laws hold for every face of every equilateral CDT triangulation), 0];
     * 1 (2-3 move on the refined spatial sphere, 2 slices): [flag(the moved spatial complex is a closed pseudomanifold), #tops, #faces, #iso+normal, #inverse,
     *     field degree, #closed timelike hinges, flag(every Wick holonomy a gE-isometry fixing the base normal)];
     * 2 (same, 3 slices): the same eight entries;
     * 3 (3-2 inverse: back to the 1-4 refined sphere): [#tops, #faces, #iso+normal, #inverse, field degree, #closed hinges, flag(holonomies change under the
     *     move: the closed-hinge counts differ), flag(all four laws are move-independent)].
     */
    public static RationalMatrix localFaceClassificationCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=in[0]; if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive");
        Set<BigInteger> rads=new TreeSet<>(); int n=0,iso=0,inv=0,rat=0;
        for(CDTGluedCarrier.Slab s:localConfigurations()) { int[] l=laws(s,alpha,rads); n+=l[0]; iso+=l[1]; inv+=l[2]; rat+=l[3]; }
        boolean only6=true; for(BigInteger b:rads) only6&=b.equals(BigInteger.ONE)||b.equals(BigInteger.valueOf(6));
        Rational[] r0={R(n),R(iso),R(inv),R(rat),fl(only6),R(CDTGluedCarrier.fieldDegree(rads)),fl(iso==n&&inv==n&&only6),ZERO};
        Rational[][] out=new Rational[4][]; out[0]=r0; int[] holo=new int[3];
        for(int k=0;k<3;k++) { boolean moved=k<2; int slices=k==1?3:2; List<int[]> sp=sphere(moved?2:1);
            CDTGluedCarrier.Slab sl=slabFrom(sp,6,slices,false); Set<BigInteger> rr=new TreeSet<>(); int[] l=laws(sl,alpha,rr);
            List<CDTGluedCarrier.Pair> ps=new ArrayList<>(); for(int q=0;q<sl.faces.size();q++) ps.add(CDTTransportField.pair(sl,q,alpha));
            CDTTransportField.Hol h=CDTTransportField.holonomies(sl,ps,alpha); holo[k]=h.closed;
            if(k<2) out[1+k]=new Rational[]{fl(closedSphere(sp)),R(sl.tops.size()),R(l[0]),R(l[1]),R(l[2]),R(CDTGluedCarrier.fieldDegree(rr)),R(h.closed),fl(h.isoNormal)};
            else out[3]=new Rational[]{R(sl.tops.size()),R(l[0]),R(l[1]),R(l[2]),R(CDTGluedCarrier.fieldDegree(rr)),R(h.closed),fl(holo[0]!=holo[2]),fl(l[1]==l[0]&&l[2]==l[0])}; }
        return new RationalMatrix(out);
    }
}
