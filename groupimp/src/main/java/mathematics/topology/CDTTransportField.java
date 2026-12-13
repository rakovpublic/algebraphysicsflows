package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.MultiQuadraticNumber;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.SparseRationalSystem;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 47 (T1066-T1070; original Tasks 15, 22, 24, 40, 42; path P1 = CDT-DA/O). Field, refinement, fold patching and finite Dirac data of
 * the native carrier transport on actual CDT slabs S^3 x I, generalising the Session 46 transport of {@link CDTGluedCarrier} to slabs with more
 * slices and to a spatially refined 3-sphere (one 1-4 Pachner move), with simplex causal types read relative to the simplex's own lower slice.
 *
 * <p>Theorem (T1067, exact). For the equilateral CDT simplices with squared spacelike length 1 and timelike length -alpha:
 * gamma_1 = -2(8 alpha + 3), gamma_4 = -(8 alpha + 3)/8, gamma_2 = -3(12 alpha + 7)/4, gamma_3 = -(12 alpha + 7)/3 (foliation normal norms) and
 * det gE = (8 alpha + 3)/16 (types 1, 4), (12 alpha + 7)/16 (types 2, 3). Native ideals are rational iff 8 alpha + 3 = u^2 and 12 alpha + 7 = v^2,
 * i.e. (u, v) is a rational point of the conic 3u^2 - 2v^2 = -5 (alpha = (u^2 - 3)/8); on every type-changing face lambda^2 is in the class of
 * 6 (8 alpha + 3)(12 alpha + 7), hence in 6 Q*^2 for EVERY admissible alpha. Q(sqrt 6) is forced, never removable, and alpha = 3/4 (u, v) = (3, 4)
 * is one point of an infinite rational family.</p>
 */
public final class CDTTransportField {
    private CDTTransportField() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }
    static final MultiQuadraticNumber MQ0=MultiQuadraticNumber.ZERO,MQ1=MultiQuadraticNumber.ONE;

    // ================================================================================================ slabs
    /** kind 0: Session 46 slab (boundary of the 4-simplex, 2 slices); 1: 3 slices; 2: spatial 1-4 Pachner refinement (6 vertices), 2 slices; 3: both. */
    static CDTGluedCarrier.Slab slab(int kind) {
        if(kind<0||kind>3) throw MathFailure.invalid("Slab kind in 0..3");
        List<int[]> sp=CDTSimplicialSlab.sphere(3); int nv=5;
        if(kind>=2) { sp=new ArrayList<>(); for(int[] t:CDTSimplicialSlab.sphere(3)) if(!Arrays.equals(t,new int[]{0,1,2,3})) sp.add(t); int[] T={0,1,2,3}; for(int s=0;s<4;s++) { int[] f=new int[4]; int p=0; for(int k=0;k<4;k++) if(k!=s) f[p++]=T[k]; f[3]=5; sp.add(f); } nv=6; }
        int slices=(kind==1||kind==3)?3:2;
        CDTSimplicialSlab c=CDTSimplicialSlab.cdt(sp,3,nv,slices,false); CDTGluedCarrier.Slab s=new CDTGluedCarrier.Slab(); s.tops=c.topSimplices();
        int V=nv*slices; s.time=new int[V]; for(int v=0;v<V;v++) s.time[v]=c.timeOf(v);
        for(int i=0;i<s.tops.size();i++) for(int j=i+1;j<s.tops.size();j++) { TreeSet<Integer> a=new TreeSet<>(); for(int v:s.tops.get(i)) a.add(v); List<Integer> F=new ArrayList<>(); for(int v:s.tops.get(j)) if(a.contains(v)) F.add(v);
            if(F.size()==4) { Collections.sort(F); int x=-1,y=-1; for(int v:s.tops.get(i)) if(!F.contains(v)) x=v; for(int v:s.tops.get(j)) if(!F.contains(v)) y=v; s.faces.add(new int[]{i,j,F.get(0),F.get(1),F.get(2),F.get(3),x,y}); } }
        return s;
    }
    /** Relative time: 0 on the lower slice of the simplex, 1 on its upper slice. */
    static int[] relTime(CDTGluedCarrier.Slab sl,int top) { int[] t=sl.tops.get(top); int lo=Integer.MAX_VALUE; for(int v:t) lo=Math.min(lo,sl.time[v]); int[] r=new int[sl.time.length]; Arrays.fill(r,1); for(int v:t) r[v]=sl.time[v]==lo?0:1; return r; }
    /** Session 46 face transport with simplex-relative causal types (identical to CDTGluedCarrier.pair on a 2-slice slab). */
    static CDTGluedCarrier.Pair pair(CDTGluedCarrier.Slab sl,int p,Rational alpha) {
        int[] f=sl.faces.get(p); CDTGluedCarrier.Pair r=new CDTGluedCarrier.Pair(); r.f=f;
        r.s=CDTGluedCarrier.geo(new int[]{f[2],f[6],f[3],f[4],f[5]},relTime(sl,f[0]),alpha); r.t=CDTGluedCarrier.geo(new int[]{f[2],f[7],f[3],f[4],f[5]},relTime(sl,f[1]),alpha);
        Rational[] hs=CDTGluedCarrier.height(r.s.G),ht=CDTGluedCarrier.height(r.t.G); r.h2=hs[3].divide(ht[3]); r.h=MultiQuadraticNumber.sqrt(r.h2);
        CDTGluedCarrier.M T=CDTGluedCarrier.M.id(4); T.a[0][0]=r.h.negate(); for(int k=0;k<3;k++) T.a[k+1][0]=MultiQuadraticNumber.of(hs[k]).add(r.h.multiply(MultiQuadraticNumber.of(ht[k]))); r.T=T;
        CDTGluedCarrier.M Gt=CDTGluedCarrier.M.of(r.t.G); CDTGluedCarrier.M uu=T.mul(CDTGluedCarrier.col(r.s.n)),vv=CDTGluedCarrier.col(r.t.n);
        MultiQuadraticNumber guu=CDTGluedCarrier.form(Gt,uu,uu),gvv=CDTGluedCarrier.form(Gt,vv,vv); r.lambda2=guu.divide(gvv).toRational();
        if(r.lambda2.signum()<=0) throw MathFailure.undefined("Foliation normals of different causal character across face "+p);
        r.lambda=MultiQuadraticNumber.sqrt(r.lambda2);
        CDTGluedCarrier.M vh=vv.scale(r.lambda); MultiQuadraticNumber N=guu.negate(); r.cosh=CDTGluedCarrier.form(Gt,uu,vh).negate().divide(N); r.coshOk=r.cosh.subtract(MQ1).signum()>=0;
        if(r.cosh.add(MQ1).isZero()) { r.B=CDTGluedCarrier.M.id(4); r.TE=T; } // antiparallel normals cannot occur for a G-isometry fixing a face with apexes on opposite sides
        else { CDTGluedCarrier.M w=uu.add(vh); r.B=CDTGluedCarrier.M.id(4).add(w.mul(w.t().mul(Gt)).scale(N.multiply(MQ1.add(r.cosh)).inverse())).sub(vh.mul(uu.t().mul(Gt)).scale(MultiQuadraticNumber.of(2).divide(N))); r.TE=r.B.mul(T); }
        r.TEi=CDTGluedCarrier.M.of(r.s.gEi).mul(r.TE.t()).mul(CDTGluedCarrier.M.of(r.t.gE));
        return r;
    }

    // ================================================================================================ T1067: alpha
    /**
     * T1067 (original Task 15; P1). Input [alpha] (alpha > 0) or [0, m] (the admissible alpha obtained from the rational parameter m on the conic
     * 3u^2 - 2v^2 = -5 through (3, 4)). Rows (8 columns):
     * 0: [alpha, squarefree class of 8 alpha + 3, of 12 alpha + 7, flag(native ideals rational: both squares), flag(on the conic), class of lambda^2
     *     on the type-changing faces of the base slab (all equal), flag(class = 6 whenever the ideals are rational), flag(Wick-rotated Euclidean simplices exist: alpha > 7/12)];
     * 1: [#faces with rational T_E on the base slab, #type-changing faces, field degree of all T_E entries, flag(T_E isometry, gE-isometry and normal law on
     *     every face), u, v (if on the conic, else 0), flag(alpha = 3/4), 0].
     */
    public static RationalMatrix alphaCertificate(Rational[] in) {
        Rational alpha; if(in.length==1) alpha=in[0]; else if(in.length==2&&in[0].signum()==0) alpha=fromConic(in[1]); else throw MathFailure.invalid("Supply [alpha] or [0, m]");
        if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive (got "+alpha+")");
        Rational A=alpha.multiply(R(8)).add(R(3)),B=alpha.multiply(R(12)).add(R(7));
        boolean sq=CDTSolderedCarrier.isSquare(A)&&CDTSolderedCarrier.isSquare(B);
        Rational u=sq?sqrtQ(A):ZERO,v=sq?sqrtQ(B):ZERO; boolean conic=sq&&u.pow(2).multiply(R(3)).subtract(v.pow(2).multiply(R(2))).equals(R(-5));
        CDTGluedCarrier.Slab sl=slab(0); int rat=0,change=0; Set<BigInteger> rads=new TreeSet<>(),lc=new TreeSet<>(); boolean ok=true;
        for(int q=0;q<sl.faces.size();q++) { CDTGluedCarrier.Pair r=pair(sl,q,alpha); if(r.TE.isRational()) rat++; rads.addAll(r.TE.radicals());
            if(r.s.type!=r.t.type&&r.s.type+r.t.type!=5) { change++; lc.add(MultiQuadraticNumber.squareClass(r.lambda2)); }
            CDTGluedCarrier.M Gs=CDTGluedCarrier.M.of(r.s.G),Gt=CDTGluedCarrier.M.of(r.t.G),gEs=CDTGluedCarrier.M.of(r.s.gE),gEt=CDTGluedCarrier.M.of(r.t.gE);
            ok&=r.TE.t().mul(Gt).mul(r.TE).eq(Gs)&&r.TE.t().mul(gEt).mul(r.TE).eq(gEs)&&r.TE.mul(CDTGluedCarrier.col(r.s.n)).eq(CDTGluedCarrier.col(r.t.n).scale(r.lambda)); }
        Rational cls=lc.size()==1?Rational.of(lc.iterator().next()):R(-1);
        Rational[] r0={alpha,Rational.of(MultiQuadraticNumber.squareClass(A)),Rational.of(MultiQuadraticNumber.squareClass(B)),fl(sq),fl(conic),cls,fl(!sq||cls.equals(R(6))),fl(alpha.compareTo(Rational.of(7,12))>0)};
        Rational[] r1={R(rat),R(change),R(CDTGluedCarrier.fieldDegree(rads)),fl(ok),u,v,fl(alpha.equals(Rational.of(3,4))),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Rational point (u, v) = (3 + t, 4 + m t), t = (16 m - 18)/(3 - 2 m^2), of 3u^2 - 2v^2 = -5; alpha = (u^2 - 3)/8. */
    static Rational fromConic(Rational m) { Rational den=R(3).subtract(m.pow(2).multiply(R(2))); if(den.signum()==0) throw MathFailure.invalid("Parameter m^2 = 3/2 is not rational anyway"); Rational t=m.multiply(R(16)).subtract(R(18)).divide(den); Rational u=R(3).add(t); return u.pow(2).subtract(R(3)).divide(R(8)); }
    static Rational sqrtQ(Rational q) { BigInteger a=q.numerator().sqrt(),b=q.denominator().sqrt(); return new Rational(a,b); }

    // ================================================================================================ T1068: refinement and field
    /**
     * T1068 (original Tasks 15, 42; P1). Input [kind, alpha] (kind as in {@link #slab}). Rows (8 columns):
     * 0: [kind, #top simplices, #interior faces, #same-type, #mirror, #type-changing, #spacelike (inter-slice) faces, field degree of Q(all T_E)];
     * 1: [flag(every T_E a G- and gE-isometry with T_E n_s = lambda n_t), flag(inverse law T_E(t->s) T_E(s->t) = 1 on all faces), #faces with rational T_E,
     *     product of the distinct squarefree classes of lambda^2 (1 if none), flag(all radicals in {6}), #closed timelike hinges, field degree of all
     *     Wick hinge holonomies, flag(every Wick holonomy a gE-isometry fixing the base normal)].
     */
    public static RationalMatrix refinementCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [kind, alpha]"); int kind=CDTGluedCarrier.intOf(in[0]); Rational alpha=in[1]; if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive");
        CDTGluedCarrier.Slab sl=slab(kind); int same=0,mirror=0,change=0,space=0,rat=0; boolean iso=true,inv=true; Set<BigInteger> rads=new TreeSet<>(),lc=new TreeSet<>();
        List<CDTGluedCarrier.Pair> ps=new ArrayList<>();
        for(int q=0;q<sl.faces.size();q++) { CDTGluedCarrier.Pair r=pair(sl,q,alpha); ps.add(r); int[] f=sl.faces.get(q);
            int kF=0; for(int k=2;k<6;k++) kF+=relTime(sl,f[0])[f[k]]==0?1:0; boolean spacelike=isSpacelikeFace(sl,f);
            if(spacelike) space++; else if(r.s.type==r.t.type) same++; else if(r.s.type+r.t.type==5) mirror++; else change++;
            if(r.TE.isRational()) rat++; rads.addAll(r.TE.radicals()); if(!r.lambda.isRational()) lc.add(MultiQuadraticNumber.squareClass(r.lambda2));
            CDTGluedCarrier.M Gs=CDTGluedCarrier.M.of(r.s.G),Gt=CDTGluedCarrier.M.of(r.t.G),gEs=CDTGluedCarrier.M.of(r.s.gE),gEt=CDTGluedCarrier.M.of(r.t.gE);
            iso&=r.TE.t().mul(Gt).mul(r.TE).eq(Gs)&&r.TE.t().mul(gEt).mul(r.TE).eq(gEs)&&r.TE.mul(CDTGluedCarrier.col(r.s.n)).eq(CDTGluedCarrier.col(r.t.n).scale(r.lambda));
            CDTGluedCarrier.Slab s2=new CDTGluedCarrier.Slab(); s2.tops=sl.tops; s2.time=sl.time; s2.faces.add(new int[]{f[1],f[0],f[2],f[3],f[4],f[5],f[7],f[6]});
            inv&=pair(s2,0,alpha).TE.mul(r.TE).eq(CDTGluedCarrier.M.id(4)); }
        BigInteger prod=BigInteger.ONE; for(BigInteger b:lc) prod=prod.multiply(b); boolean only6=true; for(BigInteger b:rads) only6&=b.equals(BigInteger.ONE)||b.equals(BigInteger.valueOf(6));
        Hol h=holonomies(sl,ps,alpha);
        Rational[] r0={R(kind),R(sl.tops.size()),R(sl.faces.size()),R(same),R(mirror),R(change),R(space),R(CDTGluedCarrier.fieldDegree(rads))};
        Rational[] r1={fl(iso),fl(inv),R(rat),Rational.of(prod),fl(only6),R(h.closed),R(CDTGluedCarrier.fieldDegree(h.rads)),fl(h.isoNormal)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static boolean isSpacelikeFace(CDTGluedCarrier.Slab sl,int[] f) { int t0=sl.time[f[2]]; for(int k=3;k<6;k++) if(sl.time[f[k]]!=t0) return false; return true; }

    // ================================================================================================ holonomies and fold patching
    static final class Hol { int closed; Set<BigInteger> rads=new TreeSet<>(); boolean isoNormal=true; List<int[]> hinge=new ArrayList<>(); List<CDTGluedCarrier.M> HE=new ArrayList<>(); List<CDTGluedCarrier.Geo> base=new ArrayList<>(); List<Integer> baseTop=new ArrayList<>(); }
    static Hol holonomies(CDTGluedCarrier.Slab sl,List<CDTGluedCarrier.Pair> ps,Rational alpha) {
        Hol out=new Hol(); Map<String,List<Integer>> star=new TreeMap<>();
        for(int i=0;i<sl.tops.size();i++) { int[] s=sl.tops.get(i); for(int a=0;a<5;a++) for(int b=a+1;b<5;b++) for(int c=b+1;c<5;c++) { int[] t={s[a],s[b],s[c]}; Arrays.sort(t); if(sl.time[t[0]]==sl.time[t[1]]&&sl.time[t[1]]==sl.time[t[2]]) continue; star.computeIfAbsent(Arrays.toString(t),z->new ArrayList<>()).add(i); } }
        for(Map.Entry<String,List<Integer>> e:star.entrySet()) {
            int[] tri=CDTGluedCarrier.parse(e.getKey()); List<Integer> st=e.getValue();
            Map<Integer,List<int[]>> adj=new HashMap<>(); for(int q=0;q<sl.faces.size();q++) { int[] f=sl.faces.get(q); Set<Integer> F=new HashSet<>(); for(int k=2;k<6;k++) F.add(f[k]); boolean has=true; for(int v:tri) has&=F.contains(v); if(!has) continue; adj.computeIfAbsent(f[0],z->new ArrayList<>()).add(new int[]{f[1],q,0}); adj.computeIfAbsent(f[1],z->new ArrayList<>()).add(new int[]{f[0],q,1}); }
            boolean cyc=true; for(int s:st) cyc&=adj.containsKey(s)&&adj.get(s).size()==2; if(!cyc) continue;
            int start=st.get(0),cur=start; List<int[]> steps=new ArrayList<>(); Set<Integer> used=new HashSet<>();
            while(true) { int[] nx=null; for(int[] a:adj.get(cur)) if(!used.contains(a[1])) { nx=a; break; } if(nx==null) break; used.add(nx[1]); steps.add(new int[]{nx[1],nx[2]}); cur=nx[0]; if(cur==start) break; }
            if(cur!=start||steps.size()!=st.size()) continue;
            List<CDTGluedCarrier.Pair> xs=new ArrayList<>(); for(int[] stp:steps) { if(stp[1]==0) xs.add(ps.get(stp[0])); else { int[] f=sl.faces.get(stp[0]); CDTGluedCarrier.Slab s2=new CDTGluedCarrier.Slab(); s2.tops=sl.tops; s2.time=sl.time; s2.faces.add(new int[]{f[1],f[0],f[2],f[3],f[4],f[5],f[7],f[6]}); xs.add(pair(s2,0,alpha)); } }
            CDTGluedCarrier.M HE=CDTGluedCarrier.M.id(4);
            for(int k=0;k<xs.size();k++) { CDTGluedCarrier.Pair x=xs.get(k); int[] nextOrder=xs.get((k+1)%xs.size()).s.verts; HE=CDTGluedCarrier.reorderMatrix(x.t.verts,nextOrder).mul(x.TE).mul(HE); }
            CDTGluedCarrier.Geo base=xs.get(0).s; CDTGluedCarrier.M gE=CDTGluedCarrier.M.of(base.gE);
            out.isoNormal&=HE.t().mul(gE).mul(HE).eq(gE)&&HE.mul(CDTGluedCarrier.col(base.n)).eq(CDTGluedCarrier.col(base.n));
            out.closed++; out.rads.addAll(HE.radicals()); out.hinge.add(tri); out.HE.add(HE); out.base.add(base); out.baseTop.add(start);
        }
        return out;
    }
    /** Rational 4k x 4k realisation of a matrix over Q(sqrt r) (basis 1, sqrt r per entry); radicals must lie in {1, r}. */
    static RationalMatrix split(CDTGluedCarrier.M m,BigInteger r) {
        int R=m.r,C=m.c; Rational[][] a=new Rational[2*R][2*C]; for(Rational[] row:a) Arrays.fill(row,ZERO); Rational rr=Rational.of(r);
        for(int i=0;i<R;i++) for(int j=0;j<C;j++) { MultiQuadraticNumber x=m.a[i][j]; for(BigInteger b:x.radicals()) if(!b.equals(BigInteger.ONE)&&!b.equals(r)) throw MathFailure.undefined("Entry outside Q(sqrt "+r+")");
            Rational p=x.coefficient(BigInteger.ONE),q=x.coefficient(r); a[2*i][2*j]=p; a[2*i][2*j+1]=q.multiply(rr); a[2*i+1][2*j]=q; a[2*i+1][2*j+1]=p; }
        return new RationalMatrix(a);
    }
    static int nullityOver(CDTGluedCarrier.M m,BigInteger r) { RationalMatrix s=split(m,r); return (s.columns()-s.rank())/2; }
    /**
     * T1066 (original Tasks 22, 24; P1). Input [kind, alpha]. Fold data as a section: parallel sections of the transport bundle and holonomy
     * eigenlines (the candidates for a line bundle / projective fold section). Rows (8 columns):
     * 0: [kind, #closed hinges, dim over Q(sqrt 6) of global parallel sections of the 4-dim bundle (u_t = T_E u_s on every face, simplex-canonical
     *     coordinates), dim of parallel sections inside the slice bundle W = n^perp, #hinges whose Wick holonomy fixes a line of W (eigenvalue +1),
     *     #hinges with a reversed line of W (eigenvalue -1), #hinges with trivial holonomy on W, #simplices carrying >= 2 closed-hinge loops];
     * 1: [#such simplices where the +1 eigenlines of all their hinge holonomies coincide (a common curvature axis), #simplices where some two hinge
     *     holonomies share no common +-1 eigenline, flag(no flat line (projective) fold section exists: some simplex has two holonomies with no common
     *     +-1 eigenline in W), flag(no flat vector fold section: W-parallel dim = 0), field degree of the holonomies, 0, 0, 0].
     */
    public static RationalMatrix foldPatchingCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [kind, alpha]"); int kind=CDTGluedCarrier.intOf(in[0]); Rational alpha=in[1];
        CDTGluedCarrier.Slab sl=slab(kind); List<CDTGluedCarrier.Pair> ps=new ArrayList<>(); for(int q=0;q<sl.faces.size();q++) ps.add(pair(sl,q,alpha));
        Set<BigInteger> rads=new TreeSet<>(); for(CDTGluedCarrier.Pair p:ps) rads.addAll(p.TE.radicals());
        BigInteger r=BigInteger.valueOf(6); for(BigInteger b:rads) if(!b.equals(BigInteger.ONE)&&!b.equals(r)) throw MathFailure.undefined("Transport field is not Q(sqrt 6)");
        // parallel sections: unknowns u_s (4 per simplex, canonical sorted vertex order), over Q(sqrt 6) split into rational pairs
        int nt=sl.tops.size(); int W=nt*8; SparseRationalSystem s=new SparseRationalSystem(W),sW=new SparseRationalSystem(W);
        for(int q=0;q<ps.size();q++) { CDTGluedCarrier.Pair p=ps.get(q); int[] f=sl.faces.get(q);
            int[] cs=sorted(sl.tops.get(f[0])),ct=sorted(sl.tops.get(f[1]));
            CDTGluedCarrier.M A=CDTGluedCarrier.reorderMatrix(p.t.verts,ct).mul(p.TE).mul(CDTGluedCarrier.reorderMatrix(cs,p.s.verts));
            RationalMatrix Ar=split(A,r);
            for(int i=0;i<8;i++) { Map<Integer,Rational> eq=new HashMap<>(); for(int j=0;j<8;j++) if(Ar.get(i,j).signum()!=0) eq.put(f[0]*8+j,Ar.get(i,j)); eq.merge(f[1]*8+i,R(-1),Rational::add); eq.values().removeIf(x->x.signum()==0); if(!eq.isEmpty()) { s.add(new HashMap<>(eq)); sW.add(new HashMap<>(eq)); } } }
        for(int t=0;t<nt;t++) { CDTGluedCarrier.Geo g=CDTGluedCarrier.geo(sorted(sl.tops.get(t)),relTime(sl,t),alpha); Rational[] gn=CDTSolderedCarrier.apply(g.gE,g.n);
            for(int part=0;part<2;part++) { Map<Integer,Rational> eq=new HashMap<>(); for(int i=0;i<4;i++) if(gn[i].signum()!=0) eq.put(t*8+2*i+part,gn[i]); sW.add(eq); } }
        int par=s.nullity()/2,parW=sW.nullity()/2;
        Hol h=holonomies(sl,ps,alpha); int plus=0,minus=0,triv=0; Map<Integer,List<Integer>> byBase=new TreeMap<>();
        List<RationalMatrix> fixP=new ArrayList<>(),fixM=new ArrayList<>();
        for(int k=0;k<h.closed;k++) { CDTGluedCarrier.M H=h.HE.get(k); CDTGluedCarrier.Geo g=h.base.get(k);
            // restrict to W: eigenvectors of H with eigenvalue +-1 orthogonal (gE) to n
            CDTGluedCarrier.M I=CDTGluedCarrier.M.id(4); CDTGluedCarrier.M nrow=CDTGluedCarrier.M.of(new RationalMatrix(new Rational[][]{CDTSolderedCarrier.apply(g.gE,g.n)}));
            int dP=nullityOver(stack(H.sub(I),nrow),r),dM=nullityOver(stack(H.add(I),nrow),r); if(dP>0) plus++; if(dM>0) minus++; if(dP==3) triv++;
            fixP.add(kernelBasis(stack(H.sub(I),nrow),r)); fixM.add(kernelBasis(stack(H.add(I),nrow),r));
            byBase.computeIfAbsent(h.baseTop.get(k),z->new ArrayList<>()).add(k); }
        int multi=0,commonAxis=0,noCommon=0;
        for(Map.Entry<Integer,List<Integer>> e:byBase.entrySet()) { List<Integer> ks=e.getValue(); if(ks.size()<2) continue; multi++;
            // hinge loops based at the same simplex are expressed in the same base order only if their base vertex orders agree; re-express in canonical order
            boolean allSame=true,someDisjoint=false;
            for(int i=0;i<ks.size();i++) for(int j=i+1;j<ks.size();j++) { RationalMatrix a=canon(fixP.get(ks.get(i)),h.base.get(ks.get(i))),b=canon(fixP.get(ks.get(j)),h.base.get(ks.get(j)));
                RationalMatrix am=canon(fixM.get(ks.get(i)),h.base.get(ks.get(i))),bm=canon(fixM.get(ks.get(j)),h.base.get(ks.get(j)));
                allSame&=sameSpan(a,b)&&a!=null; boolean common=intersects(union(a,am),union(b,bm)); if(!common) someDisjoint=true; }
            if(allSame) commonAxis++; if(someDisjoint) noCommon++; }
        Rational[] r0={R(kind),R(h.closed),R(par),R(parW),R(plus),R(minus),R(triv),R(multi)};
        Rational[] r1={R(commonAxis),R(noCommon),fl(noCommon>0),fl(parW==0),R(CDTGluedCarrier.fieldDegree(h.rads)),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static int[] sorted(int[] t) { int[] c=t.clone(); Arrays.sort(c); return c; }
    static CDTGluedCarrier.M stack(CDTGluedCarrier.M a,CDTGluedCarrier.M b) { CDTGluedCarrier.M x=new CDTGluedCarrier.M(a.r+b.r,a.c); for(int i=0;i<a.r;i++) for(int j=0;j<a.c;j++) x.a[i][j]=a.a[i][j]; for(int i=0;i<b.r;i++) for(int j=0;j<a.c;j++) x.a[a.r+i][j]=b.a[i][j]; return x; }
    /** Rational basis (columns, split coordinates of length 8) of the kernel over Q(sqrt r); null if trivial. */
    static RationalMatrix kernelBasis(CDTGluedCarrier.M m,BigInteger r) {
        RationalMatrix s=split(m,r); SparseRationalSystem sys=new SparseRationalSystem(s.columns()); for(int i=0;i<s.rows();i++) { Rational[] row=new Rational[s.columns()]; for(int j=0;j<s.columns();j++) row[j]=s.get(i,j); sys.add(row); }
        List<RationalVector> k=sys.nullspace(); if(k.isEmpty()) return null; Rational[][] a=new Rational[s.columns()][k.size()]; for(int j=0;j<k.size();j++) for(int i=0;i<s.columns();i++) a[i][j]=k.get(j).get(i); return new RationalMatrix(a);
    }
    /** Re-express split coordinates in the base geometry's order (verts) in the canonical sorted order of the same simplex. */
    static RationalMatrix canon(RationalMatrix k,CDTGluedCarrier.Geo g) { if(k==null) return null; RationalMatrix R4=split(CDTGluedCarrier.reorderMatrix(g.verts,sorted(g.verts)),BigInteger.valueOf(6)); return R4.multiply(k); }
    static boolean sameSpan(RationalMatrix a,RationalMatrix b) { if(a==null||b==null) return a==b; return a.rank()==b.rank()&&concat(a,b).rank()==a.rank(); }
    static RationalMatrix union(RationalMatrix a,RationalMatrix b) { if(a==null) return b; if(b==null) return a; return concat(a,b); }
    static RationalMatrix concat(RationalMatrix a,RationalMatrix b) { Rational[][] x=new Rational[a.rows()][a.columns()+b.columns()]; for(int i=0;i<a.rows();i++) { for(int j=0;j<a.columns();j++) x[i][j]=a.get(i,j); for(int j=0;j<b.columns();j++) x[i][a.columns()+j]=b.get(i,j); } return new RationalMatrix(x); }
    static boolean intersects(RationalMatrix a,RationalMatrix b) { if(a==null||b==null) return false; return a.rank()+b.rank()>concat(a,b).rank(); }

    // ================================================================================================ T1069 / T1070: finite Dirac operator
    /**
     * T1069 / T1070 (original Tasks 38, 40, 42; P1). Input [kind, alpha] (face-local data on the base slab, kind 0 only for the carrier part;
     * boundary census for every kind). Finite transported-normal Dirac hop on each face: tau <- sigma: c_tau(w_q) U_q with w_q = T_E nu_sigma and the
     * reverse hop its N-adjoint (Hermitian by construction). Rows (8 columns):
     * 0: [#faces, #faces with covariance c_tau(T_E v) U = lambda U c_sigma(v) for v = nu_sigma, #faces where w_q is parallel to the tau face normal
     *     (two-sided geometric compatibility), #faces where the N-adjoint reverse hop equals the tau-side geometric construction c_sigma(T^-1 nu_tau) U^-1
     *     up to a field scalar, #faces where the hop depends on which side is called sigma, flag(every hop Gamma-odd), flag(every U an N-isometry), 0];
     * 1: [kind, total spinor dimension, tr Gamma, #bottom-boundary tetrahedra, #top-boundary tetrahedra, finite index of ANY Hermitian Gamma-odd operator
     *     (= tr Gamma, rank-nullity), index under the time-reflection-covariant chiral boundary projection (= 4 (b_bottom - b_top)), flag(continuum
     *     limit unavailable at fixed edge length: BLOCKED)].
     */
    public static RationalMatrix diracCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [kind, alpha]"); int kind=CDTGluedCarrier.intOf(in[0]); Rational alpha=in[1]; if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive");
        CDTGluedCarrier.Slab sl=CDTGluedCarrier.slab(); int nf=sl.faces.size(); int cov=0,geom=0,recip=0,orient=0; boolean odd=true,isoAll=true;
        CDTGluedCarrier.M G8=CDTGluedCarrier.M.of(CDTGluedCarrier.gammaS());
        for(int q=0;q<nf;q++) { CDTGluedCarrier.Pair p=CDTGluedCarrier.pair(sl,q,alpha); CDTGluedCarrier.Pair pr=CDTGluedCarrier.reversed(sl,q,alpha);
            CDTGluedCarrier.Oct os=CDTGluedCarrier.oct(p.s,alpha,1); CDTSolderedCarrier.Carrier ct=CDTSolderedCarrier.build(p.t.low,new int[]{0,1,2,3,4},alpha,p.t.n);
            int lab=CDTGluedCarrier.transportLabel(os.c,ct,p.TE,p.TEi); CDTGluedCarrier.Oct ot=CDTGluedCarrier.oct(p.t,alpha,lab);
            CDTGluedCarrier.M U=spinU(os,ot,p),Ui=spinU(ot,os,pr);
            Rational[] nus=CDTGluedCarrier.faceNormal(p.s),nut=CDTGluedCarrier.faceNormal(p.t);
            CDTGluedCarrier.M w=p.TE.mul(CDTGluedCarrier.col(nus)); CDTGluedCarrier.M cw=cliff(ot,w),cs=cliff(os,CDTGluedCarrier.col(nus));
            if(cw==null||cs==null) throw MathFailure.undefined("Face normal outside the Clifford span");
            if(cw.mul(U).eq(U.mul(cs).scale(p.lambda))) cov++;
            boolean par=CDTGluedCarrier.parallel(w,CDTGluedCarrier.col(nut)); if(par) geom++; else orient++;
            CDTGluedCarrier.M hop=cw.mul(U);
            odd&=hop.mul(G8).add(G8.mul(hop)).isZero();
            CDTGluedCarrier.M Ns=CDTGluedCarrier.dsum(CDTGluedCarrier.M.of(CDTGluedCarrier.normForm(os))),Nt=CDTGluedCarrier.dsum(CDTGluedCarrier.M.of(CDTGluedCarrier.normForm(ot)));
            isoAll&=U.t().mul(Nt).mul(U).eq(Ns);
            CDTGluedCarrier.M back=inv8(Ns).mul(hop.t()).mul(Nt);
            CDTGluedCarrier.M alt=cliff(os,pr.TE.mul(CDTGluedCarrier.col(nut))); if(alt!=null&&ratioScalar(back,alt.mul(Ui))) recip++; }
        CDTGluedCarrier.Slab sk=slab(kind); int bot=0,top=0,tMin=Integer.MAX_VALUE,tMax=Integer.MIN_VALUE; for(int v:sk.time) { tMin=Math.min(tMin,v); tMax=Math.max(tMax,v); }
        for(int[] t:sk.tops) { int lo=0,hi=0; for(int v:t) { if(sk.time[v]==tMin) lo++; if(sk.time[v]==tMax) hi++; } if(lo==4) bot++; if(hi==4) top++; }
        int dim=8*sk.tops.size();
        Rational[] r0={R(nf),R(cov),R(geom),R(recip),R(orient),fl(odd),fl(isoAll),ZERO};
        Rational[] r1={R(kind),R(dim),ZERO,R(bot),R(top),ZERO,R(4*(bot-top)),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static CDTGluedCarrier.Pair reverse(CDTGluedCarrier.Slab sl,int q,Rational alpha) { return CDTGluedCarrier.reversed(sl,q,alpha); }
    static CDTGluedCarrier.M spinU(CDTGluedCarrier.Oct a,CDTGluedCarrier.Oct b,CDTGluedCarrier.Pair p) { CDTGluedCarrier.M U4=CDTGluedCarrier.induced(a,b,p.TE,p.TEi,MQ1); CDTGluedCarrier.M U=new CDTGluedCarrier.M(8,8); for(int i=0;i<4;i++) for(int j=0;j<4;j++) { U.a[i][j]=U4.a[i][j]; U.a[4+i][4+j]=U4.a[i][j]; } return U; }
    static CDTGluedCarrier.M cliff(CDTGluedCarrier.Oct o,CDTGluedCarrier.M v) { MultiQuadraticNumber[] y=CDTGluedCarrier.vectorAsQ(o,v,MQ1); if(y==null) return null; CDTGluedCarrier.M c=new CDTGluedCarrier.M(8,8); for(int t=0;t<4;t++) if(!y[t].isZero()) c=c.add(CDTGluedCarrier.M.of(CDTGluedCarrier.cliffordOf(o,o.q.get(t)).toRational()).scale(y[t])); return c; }
    static CDTGluedCarrier.M inv8(CDTGluedCarrier.M m) { // Gauss-Jordan over the field
        int n=m.r; CDTGluedCarrier.M a=new CDTGluedCarrier.M(n,2*n); for(int i=0;i<n;i++) { for(int j=0;j<n;j++) a.a[i][j]=m.a[i][j]; a.a[i][n+i]=MQ1; }
        for(int c=0;c<n;c++) { int p=-1; for(int i=c;i<n;i++) if(!a.a[i][c].isZero()) { p=i; break; } if(p<0) throw MathFailure.undefined("Singular");
            MultiQuadraticNumber[] t=a.a[p]; a.a[p]=a.a[c]; a.a[c]=t; MultiQuadraticNumber iv=a.a[c][c].inverse(); for(int j=0;j<2*n;j++) a.a[c][j]=a.a[c][j].multiply(iv);
            for(int i=0;i<n;i++) if(i!=c&&!a.a[i][c].isZero()) { MultiQuadraticNumber fct=a.a[i][c]; for(int j=0;j<2*n;j++) a.a[i][j]=a.a[i][j].subtract(fct.multiply(a.a[c][j])); } }
        CDTGluedCarrier.M r=new CDTGluedCarrier.M(n,n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) r.a[i][j]=a.a[i][n+j]; return r;
    }
    static boolean ratioScalar(CDTGluedCarrier.M a,CDTGluedCarrier.M b) { MultiQuadraticNumber s=null; for(int i=0;i<a.r&&s==null;i++) for(int j=0;j<a.c;j++) if(!b.a[i][j].isZero()) { s=a.a[i][j].divide(b.a[i][j]); break; } return s!=null&&a.eq(b.scale(s)); }
}
