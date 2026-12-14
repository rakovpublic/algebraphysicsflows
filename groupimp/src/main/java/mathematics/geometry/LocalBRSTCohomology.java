package mathematics.geometry;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.representation.SparseRationalSystem;
import java.io.Serializable;
import java.util.*;

/**
 * Exact local BRST cohomology H^{g,p}(s|d) of pure Yang-Mills-type gauge theory without antifields on R^n, n&lt;=4, in
 * the algebra of x-independent polynomial local forms in the jet coordinates A^a_{mu,J}, C^a_J and dx^mu.
 *
 * <p><b>Differentials</b> (same conventions as {@link JetBicomplex}): s A^a_mu = D_mu C^a + f^a_bc A^b_mu C^c,
 * s C^a = -1/2 f^a_bc C^b C^c, s commutes with total derivatives, s dx = 0; d = dx^mu D_mu. Both are odd derivations for
 * the total parity (ghost number + form degree); s^2 = d^2 = sd + ds = 0 are rechecked exactly on every generator used.</p>
 *
 * <p><b>Finite semantics.</b> Give A_{mu,J} weight 1+|J|, C_J weight |J| and dx^mu weight -1. s and d preserve this weight,
 * the ghost number grading is raised by s and the form degree by d. Hence for every weight w the space
 * V(g,p,w) of forms of ghost number g, form degree p and weight w is finite-dimensional and the triple complex splits as
 * an exact direct sum over w: no truncation of s or d occurs and H^{g,p}(s|d) = sum_w H^{g,p}_w(s|d) exactly. A sector
 * computation is therefore a complete computation of that summand, not an approximation.
 * dim H^{g,p}_w = dim Z - dim B with Z = {omega : exists eta, s omega + d eta = 0}, dim Z = dim V(g,p) - rank[S|D] +
 * rank D_{g+1,p-1}, and B = image of [S_{g-1,p} | D_{g,p-1}].</p>
 *
 * <p><b>Scope.</b> No explicit x-dependence, no antifields (so this is off-shell H(s|d), not the BV cohomology
 * H(s_BV|d)), no Lorentz-invariance restriction, no global (topological) data. Chevalley-Eilenberg cohomology appears as
 * the sector p=0, w=0 (undifferentiated ghosts only) of H(s). Constant forms dx^mu... are d-closed but not d-exact in
 * the x-independent algebra, so H(s|d) here contains classes that would be trivial with x-dependence; they are counted,
 * not removed. Anomaly cancellation is not inferred from any sector dimension.</p>
 */
public final class LocalBRSTCohomology implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_SECTOR=60000, MAX_ENUMERATION=400000;
    private final int n,dimG; private final Rational[][][] f;
    private final List<int[]> multi=new ArrayList<>(); private final Map<List<Integer>,Integer> multiIndex=new HashMap<>();
    private final int maxOrder;
    // generators: kind 0 A(a,mu,J), 1 C(a,J), 2 dx(mu) ; ordering kind, J (lex), a, mu as in JetBicomplex
    private final List<int[]> gens=new ArrayList<>(); private final Map<List<Integer>,Integer> genIndex=new HashMap<>(); private int[] parity,weight;
    private final boolean bv; private final Rational[][] k;

    /** @param f structure constants f[a][b][c] = f^a_bc (antisymmetry and Jacobi checked); maxOrder bounds jet order of generators */
    public LocalBRSTCohomology(int n,Rational[][][] f,int maxOrder) { this(n,f,maxOrder,null); }
    /**
     * Session 58 (T1417): with a non-null invariant metric k_ab the complex is the antifield-dependent jet BV complex of Euclidean Yang-Mills
     * L_0 = (1/4) k_ab F^a_{mu nu} F^b_{mu nu}: antifields A*^mu_{a,J} (odd, ghost -1, weight 3+|J|) and C*_{a,J} (even, ghost -2, weight 4+|J|) are
     * adjoined and s_BV is DERIVED from the master action S = L_0 + A*^mu_a (D_mu C)^a - C*_a (-1/2 f^a_bc C^b C^c) by graded Euler-Lagrange derivatives,
     * s X = (S, X) with the antibracket (X, Y) = delta^R X/delta Phi delta^L Y/delta Phi* - delta^R X/delta Phi* delta^L Y/delta Phi, which is a LEFT
     * derivation like the BRST s of this class: s Phi = - delta^R S / delta Phi*, s Phi* = delta^R S / delta Phi (then extended to jets by [s, D_mu] = 0).
     * The relative minus sign of the C* term is what this left-derivation convention requires; the classical master equation is verified exactly. k must be symmetric, invertible and
     * ad-invariant (checked). In this mode the direction grading N is only defined modulo 2 (the Euclidean contraction in L_0 changes N by 2 e_mu).
     */
    public LocalBRSTCohomology(int n,Rational[][][] f,int maxOrder,Rational[][] k) {
        if(n<1||n>4) throw MathFailure.invalid("Spacetime dimension must be 1..4");
        if(maxOrder<0||maxOrder>8) throw MathFailure.invalid("Jet order bound must be 0..8");
        this.n=n; this.f=f; dimG=f.length; this.maxOrder=maxOrder; this.bv=k!=null; this.k=k;
        if(dimG<1||dimG>16) throw MathFailure.invalid("Gauge algebra dimension must be 1..16");
        if(bv&&maxOrder<2) throw MathFailure.invalid("The BV complex needs jet order bound >= 2 (the field equations are second order)");
        if(bv) checkMetric();
        for(int a=0;a<dimG;a++) for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) if(!f[a][b][c].equals(f[a][c][b].negate())) throw MathFailure.invalid("Structure constants must be antisymmetric in the lower indices");
        for(int a=0;a<dimG;a++) for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) for(int d=0;d<dimG;d++) { Rational s=Rational.ZERO; for(int e=0;e<dimG;e++) s=s.add(f[a][b][e].multiply(f[e][c][d])).add(f[a][c][e].multiply(f[e][d][b])).add(f[a][d][e].multiply(f[e][b][c])); if(s.signum()!=0) throw MathFailure.invalid("Structure constants violate the Jacobi identity"); }
        enumerate(new int[n],0,0);
        List<int[]> g=new ArrayList<>(); List<Integer> par=new ArrayList<>(),wt=new ArrayList<>();
        for(int j=0;j<multi.size();j++) for(int a=0;a<dimG;a++) for(int mu=0;mu<n;mu++) { add(new int[]{0,a,mu,j}); par.add(0); wt.add(1+order(j)); }
        for(int j=0;j<multi.size();j++) for(int a=0;a<dimG;a++) { add(new int[]{1,a,0,j}); par.add(1); wt.add(order(j)); }
        for(int mu=0;mu<n;mu++) { add(new int[]{2,0,mu,0}); par.add(1); wt.add(-1); }
        if(bv) { for(int j=0;j<multi.size();j++) for(int a=0;a<dimG;a++) for(int mu=0;mu<n;mu++) { add(new int[]{3,a,mu,j}); par.add(1); wt.add(3+order(j)); }
            for(int j=0;j<multi.size();j++) for(int a=0;a<dimG;a++) { add(new int[]{4,a,0,j}); par.add(0); wt.add(4+order(j)); } }
        parity=new int[par.size()]; weight=new int[par.size()]; for(int i=0;i<parity.length;i++) { parity[i]=par.get(i); weight[i]=wt.get(i); }
    }
    private void enumerate(int[] cur,int i,int used) { if(i==n) { multi.add(cur.clone()); multiIndex.put(toList(cur),multi.size()-1); return; } for(int v=0;v+used<=maxOrder;v++) { cur[i]=v; enumerate(cur,i+1,used+v); } cur[i]=0; }
    private static List<Integer> toList(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
    private void add(int[] key) { genIndex.put(toList(key),gens.size()); gens.add(key); }
    private int order(int j) { int s=0; for(int x:multi.get(j)) s+=x; return s; }
    public int dimension() { return n; } public int gaugeDimension() { return dimG; } public int generatorCount() { return gens.size(); } public int maxOrder() { return maxOrder; }
    public int A(int a,int mu,int[] J) { Integer j=multiIndex.get(toList(J)); if(j==null) throw MathFailure.undefined("Jet order exceeds the declared bound"); return genIndex.get(Arrays.asList(0,a,mu,j)); }
    public int C(int a,int[] J) { Integer j=multiIndex.get(toList(J)); if(j==null) throw MathFailure.undefined("Jet order exceeds the declared bound"); return genIndex.get(Arrays.asList(1,a,0,j)); }
    public int dx(int mu) { return genIndex.get(Arrays.asList(2,0,mu,0)); }
    public int[] generator(int v) { return gens.get(v).clone(); }
    public int[] multiIndex(int v) { return multi.get(gens.get(v)[3]).clone(); }

    // ------------------------------------------------------------------ polynomials: canonical sorted monomials
    public static final class Poly implements Serializable { private static final long serialVersionUID=1L; final HashMap<List<Integer>,Rational> t=new HashMap<>();
        void add(List<Integer> m,Rational q) { if(q.signum()==0) return; Rational r=t.get(m); r=r==null?q:r.add(q); if(r.signum()==0) t.remove(m); else t.put(m,r); }
        public boolean isZero() { return t.isEmpty(); } public Map<List<Integer>,Rational> terms() { return Collections.unmodifiableMap(t); }
        @Override public boolean equals(Object o) { return o instanceof Poly&&((Poly)o).t.equals(t); } @Override public int hashCode() { return t.hashCode(); } @Override public String toString() { return t.toString(); } }
    public Poly var(int v) { Poly p=new Poly(); p.add(Collections.singletonList(v),Rational.ONE); return p; }
    /** The product of the listed generators (in the given order) times q, in canonical form. */
    @SuppressWarnings("unchecked") public Poly monomial(List<Integer> m,Rational q) { Poly p=new Poly(); Object[] c=canonical(m); if(c[0]!=null) p.add((List<Integer>)c[0],q.multiply(Rational.of((Integer)c[1]))); return p; }
    /** Canonical sorted form and Koszul sign of a product of generators; {null,0} when an odd generator repeats. */
    @SuppressWarnings("unchecked") Object[] canonical(List<Integer> m) {
        int[] a=new int[m.size()]; for(int i=0;i<a.length;i++) a[i]=m.get(i); int sign=1;
        for(int i=1;i<a.length;i++) { int x=a[i],j=i-1; while(j>=0&&a[j]>x) { if(parity[a[j]]==1&&parity[x]==1) sign=-sign; a[j+1]=a[j]; j--; } a[j+1]=x; }
        for(int i=1;i<a.length;i++) if(a[i]==a[i-1]&&parity[a[i]]==1) return new Object[]{null,0};
        List<Integer> l=new ArrayList<>(a.length); for(int x:a) l.add(x); return new Object[]{l,sign};
    }
    public Poly add(Poly a,Poly b) { Poly r=new Poly(); r.t.putAll(a.t); for(Map.Entry<List<Integer>,Rational> e:b.t.entrySet()) r.add(e.getKey(),e.getValue()); return r; }
    public Poly scale(Poly a,Rational q) { Poly r=new Poly(); if(q.signum()==0) return r; for(Map.Entry<List<Integer>,Rational> e:a.t.entrySet()) r.t.put(e.getKey(),e.getValue().multiply(q)); return r; }
    @SuppressWarnings("unchecked") public Poly multiply(Poly a,Poly b) { Poly r=new Poly(); for(Map.Entry<List<Integer>,Rational> x:a.t.entrySet()) for(Map.Entry<List<Integer>,Rational> y:b.t.entrySet()) { List<Integer> m=new ArrayList<>(x.getKey()); m.addAll(y.getKey()); Object[] c=canonical(m); if(c[0]==null) continue; Rational q=x.getValue().multiply(y.getValue()); r.add((List<Integer>)c[0],(Integer)c[1]>0?q:q.negate()); } return r; }
    /** Derivation of given parity from generator images: acts from the left with Koszul signs. */
    Poly derive(Poly x,java.util.function.IntFunction<Poly> image,int derivParity) {
        Poly r=new Poly();
        for(Map.Entry<List<Integer>,Rational> e:x.t.entrySet()) { List<Integer> m=e.getKey(); int before=0;
            for(int i=0;i<m.size();i++) { int v=m.get(i); Poly img=image.apply(v);
                if(img!=null&&!img.isZero()) { Poly L=new Poly(); L.add(new ArrayList<>(m.subList(0,i)),Rational.ONE); Poly R=new Poly(); R.add(new ArrayList<>(m.subList(i+1,m.size())),Rational.ONE);
                    int s=(derivParity==1&&(before&1)==1)?-1:1; r=add(r,scale(multiply(multiply(L,img),R),e.getValue().multiply(Rational.of(s)))); }
                before+=parity[v]; } }
        return r;
    }
    private int shifted(int v,int mu) { int[] k=gens.get(v); if(k[0]==2) return -1; int[] J=multi.get(k[3]).clone(); J[mu]++; Integer j=multiIndex.get(toList(J)); if(j==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Jet order bound "+maxOrder+" exceeded by a derivative"); return genIndex.get(Arrays.asList(k[0],k[1],k[2],j)); }
    public Poly totalDerivative(Poly x,int mu) { return derive(x,v->{ int w=shifted(v,mu); return w<0?null:var(w); },0); }
    private final Map<Integer,Poly> dCache=new HashMap<>(),sCache=new HashMap<>();
    public Poly d(Poly x) { return derive(x,v->dCache.computeIfAbsent(v,u->{ if(gens.get(u)[0]==2) return new Poly(); Poly s=new Poly(); for(int mu=0;mu<n;mu++) s=add(s,multiply(var(dx(mu)),var(shifted(u,mu)))); return s; }),1); }
    private Poly sBase(int kind,int a,int mu) { int[] z=new int[n];
        if(kind==0) { int[] e=z.clone(); e[mu]=1; Poly r=var(C(a,e)); for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) if(f[a][b][c].signum()!=0) r=add(r,scale(multiply(var(A(b,mu,z)),var(C(c,z))),f[a][b][c])); return r; }
        Poly r=new Poly(); for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) if(f[a][b][c].signum()!=0) r=add(r,scale(multiply(var(C(b,z)),var(C(c,z))),f[a][b][c].multiply(Rational.of(-1,2)))); return r; }
    public Poly sGenerator(int v) { Poly c=sCache.get(v); if(c!=null) return c; int[] k=gens.get(v); if(k[0]==2) return new Poly();
        Poly r=k[0]>=3?antifieldBase(k[0],k[1],k[2]):sBase(k[0],k[1],k[2]); int[] J=multi.get(k[3]); for(int mu=0;mu<n;mu++) for(int t=0;t<J[mu];t++) r=totalDerivative(r,mu); sCache.put(v,r); return r; }
    public Poly s(Poly x) { return derive(x,this::sGenerator,1); }
    /** Exact s^2, d^2 and sd+ds checks on all generators of jet order &lt;= maxOrder-2; returns the failures. */
    public List<String> differentialChecks() {
        List<String> out=new ArrayList<>();
        for(int v=0;v<gens.size();v++) { int[] k=gens.get(v); if(k[0]!=2&&order(k[3])>maxOrder-2) continue; Poly x=var(v);
            if(!s(s(x)).isZero()) out.add("s^2 on "+Arrays.toString(k)); if(!d(d(x)).isZero()) out.add("d^2 on "+Arrays.toString(k)); if(!add(s(d(x)),d(s(x))).isZero()) out.add("sd+ds on "+Arrays.toString(k)); }
        return out;
    }

    // ------------------------------------------------------------------ Session 58: antifield-dependent jet BV (T1417)
    private void checkMetric() {
        if(k.length!=dimG) throw MathFailure.invalid("Invariant metric must be dimG x dimG");
        for(int a=0;a<dimG;a++) { if(k[a].length!=dimG) throw MathFailure.invalid("Invariant metric must be square"); for(int b=0;b<dimG;b++) if(!k[a][b].equals(k[b][a])) throw MathFailure.invalid("Invariant metric must be symmetric"); }
        Rational[][] c=new Rational[dimG][]; for(int a=0;a<dimG;a++) c[a]=k[a].clone(); if(new mathematics.linear.RationalMatrix(c).determinant().signum()==0) throw MathFailure.invalid("Invariant metric must be nondegenerate");
        // ad-invariance: k_db f^d_ca + k_ad f^d_cb = 0 for all a, b, c
        for(int a=0;a<dimG;a++) for(int b=0;b<dimG;b++) for(int cc=0;cc<dimG;cc++) { Rational t=Rational.ZERO; for(int d=0;d<dimG;d++) t=t.add(k[d][b].multiply(f[d][cc][a])).add(k[a][d].multiply(f[d][cc][b])); if(t.signum()!=0) throw MathFailure.invalid("Metric is not ad-invariant: the Yang-Mills Lagrangian would not be gauge invariant"); }
    }
    public int Astar(int a,int mu,int[] J) { requireBV(); Integer j=multiIndex.get(toList(J)); if(j==null) throw MathFailure.undefined("Jet order exceeds the declared bound"); return genIndex.get(Arrays.asList(3,a,mu,j)); }
    public int Cstar(int a,int[] J) { requireBV(); Integer j=multiIndex.get(toList(J)); if(j==null) throw MathFailure.undefined("Jet order exceeds the declared bound"); return genIndex.get(Arrays.asList(4,a,0,j)); }
    private void requireBV() { if(!bv) throw MathFailure.undefined("Antifields exist only in the BV complex (construct with an invariant metric)"); }
    /** Graded left (fromLeft) or right partial derivative with respect to the generator v. */
    public Poly partial(Poly x,int v,boolean fromLeft) {
        Poly r=new Poly();
        for(Map.Entry<List<Integer>,Rational> e:x.t.entrySet()) { List<Integer> m=e.getKey(); int first=m.indexOf(v); if(first<0) continue;
            if(parity[v]==0) { int mult=0; for(int u:m) if(u==v) mult++; List<Integer> rest=new ArrayList<>(m); rest.remove(first); r.add(rest,e.getValue().multiply(Rational.of(mult))); continue; }
            int before=0,after=0; for(int i=0;i<m.size();i++) { if(i<first) before+=parity[m.get(i)]; else if(i>first) after+=parity[m.get(i)]; }
            List<Integer> rest=new ArrayList<>(m); rest.remove(first); int sg=((fromLeft?before:after)&1)==1?-1:1; r.add(rest,e.getValue().multiply(Rational.of(sg))); }
        return r;
    }
    /** Graded Euler-Lagrange derivative delta/delta phi of a density, phi the undifferentiated generator (kind, a, mu): sum_J (-D)_J d/d phi_J. */
    public Poly eulerLagrange(Poly x,int kind,int a,int mu,boolean fromLeft) {
        Poly r=new Poly();
        for(int j=0;j<multi.size();j++) { int v=genIndex.get(Arrays.asList(kind,a,kind==0||kind==3?mu:0,j)); Poly dp=partial(x,v,fromLeft); if(dp.isZero()) continue;
            int[] J=multi.get(j); int ord=0; for(int m2=0;m2<n;m2++) for(int t=0;t<J[m2];t++) { dp=totalDerivative(dp,m2); ord++; } r=add(r,(ord&1)==1?scale(dp,Rational.of(-1)):dp); }
        return r;
    }
    private Poly lagrangianCache,masterCache;
    /** F^a_{mu nu} = D_mu A^a_nu - D_nu A^a_mu + f^a_bc A^b_mu A^c_nu (undifferentiated jets). */
    public Poly fieldStrength(int a,int mu,int nu) { int[] z=new int[n]; int[] em=z.clone(); em[mu]=1; int[] en=z.clone(); en[nu]=1;
        Poly r=add(var(A(a,nu,em)),scale(var(A(a,mu,en)),Rational.of(-1))); for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) if(f[a][b][c].signum()!=0) r=add(r,scale(multiply(var(A(b,mu,z)),var(A(c,nu,z))),f[a][b][c])); return r; }
    /** Euclidean Yang-Mills density (1/4) k_ab F^a_{mu nu} F^b_{mu nu}. */
    public Poly yangMillsLagrangian() { requireBV(); if(lagrangianCache!=null) return lagrangianCache; Poly r=new Poly();
        for(int mu=0;mu<n;mu++) for(int nu=0;nu<n;nu++) { Poly[] F=new Poly[dimG]; for(int a=0;a<dimG;a++) F[a]=fieldStrength(a,mu,nu);
            for(int a=0;a<dimG;a++) for(int b=0;b<dimG;b++) if(k[a][b].signum()!=0) r=add(r,scale(multiply(F[a],F[b]),k[a][b].multiply(Rational.of(1,4)))); }
        return lagrangianCache=r; }
    /** BV master action density S = L_0 + A*^mu_a (s A^a_mu) - C*_a (s C^a), with s the gauge (BRST) transformations (left-derivation convention). */
    public Poly masterAction() { requireBV(); if(masterCache!=null) return masterCache; int[] z=new int[n]; Poly r=yangMillsLagrangian();
        for(int a=0;a<dimG;a++) { for(int mu=0;mu<n;mu++) r=add(r,multiply(var(Astar(a,mu,z)),sBase(0,a,mu))); r=add(r,scale(multiply(var(Cstar(a,z)),sBase(1,a,0)),Rational.of(-1))); }
        return masterCache=r; }
    private Poly antifieldBase(int kind,int a,int mu) { requireBV(); Poly S=masterAction(); return eulerLagrange(S,kind==3?0:1,a,mu,false); }
    /** Exact check that the field transformations are the antifield derivatives of S: s Phi = - delta^R S/delta Phi* for A and C (returns failures). */
    public List<String> masterActionGeneratesFieldTransformations() { requireBV(); List<String> out=new ArrayList<>(); Poly S=masterAction();
        for(int a=0;a<dimG;a++) { for(int mu=0;mu<n;mu++) if(!scale(eulerLagrange(S,3,a,mu,false),Rational.of(-1)).equals(sBase(0,a,mu))) out.add("A "+a+","+mu); if(!scale(eulerLagrange(S,4,a,0,false),Rational.of(-1)).equals(sBase(1,a,0))) out.add("C "+a); }
        return out; }
    /**
     * Classical master equation: P = sum_Phi delta^R S/delta Phi * delta^L S/delta Phi* (half the antibracket (S,S)) has vanishing Euler-Lagrange derivative
     * with respect to every field and antifield, i.e. (S,S) is a total derivative (algebraic Poincare lemma in top form degree for x-independent
     * densities with no constant term). Returns [number of EL derivatives checked, number nonzero, number of terms of P].
     */
    public int[] classicalMasterEquation() { requireBV(); Poly S=masterAction(), P=new Poly();
        for(int a=0;a<dimG;a++) { for(int mu=0;mu<n;mu++) P=add(P,multiply(eulerLagrange(S,0,a,mu,false),eulerLagrange(S,3,a,mu,true))); P=add(P,multiply(eulerLagrange(S,1,a,0,false),eulerLagrange(S,4,a,0,true))); }
        int checked=0,bad=0; for(int kind:new int[]{0,1,3,4}) for(int a=0;a<dimG;a++) for(int mu=0;mu<((kind==0||kind==3)?n:1);mu++) { checked++; if(!eulerLagrange(P,kind,a,mu,true).isZero()) bad++; }
        return new int[]{checked,bad,P.t.size()}; }
    /** s^2, d^2 and sd+ds on every generator whose images stay inside the jet bound; returns [checked generators, failures]. */
    public int[] bvDifferentialChecks() { int ok=0,fail=0;
        for(int v=0;v<gens.size();v++) { int[] kk=gens.get(v); int ord=kk[0]==2?0:order(kk[3]); int need=kk[0]>=3?3:2; if(kk[0]!=2&&ord>maxOrder-need) continue; Poly x=var(v);
            try { boolean good=s(s(x)).isZero()&&d(d(x)).isZero()&&add(s(d(x)),d(s(x))).isZero(); if(good) ok++; else fail++; } catch(MathFailure e) { if(e.getMessage()==null||!e.getMessage().contains("Jet order bound")) throw e; } }
        return new int[]{ok+fail,fail}; }
    /** BV sector enumeration: positive-weight monomials of exact field weight, then subsets of undifferentiated ghosts to reach ghost number g. */
    private void bvFields(List<Integer> pool,int g,int fieldWeight,List<List<Integer>> out) {
        List<Integer> pos=new ArrayList<>(), c0=new ArrayList<>(); for(int v:pool) { if(weight[v]==0) { if(gens.get(v)[0]==1) c0.add(v); } else pos.add(v); }
        List<List<Integer>> monos=new ArrayList<>(); posFields(pos,0,fieldWeight,new ArrayList<>(),monos);
        for(List<Integer> m:monos) { int gp=ghostNumber(m); int need=g-gp; if(need<0||need>c0.size()) continue; List<List<Integer>> subs=new ArrayList<>(); subsets(c0,0,need,new ArrayList<>(),subs);
            for(List<Integer> sb:subs) { List<Integer> t=new ArrayList<>(m); t.addAll(sb); out.add(t); if(out.size()>MAX_ENUMERATION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Field-monomial enumeration exceeds "+MAX_ENUMERATION); } }
    }
    private void posFields(List<Integer> pool,int idx,int left,List<Integer> cur,List<List<Integer>> out) {
        if(left==0) { out.add(new ArrayList<>(cur)); return; }
        for(int i=idx;i<pool.size();i++) { int v=pool.get(i); if(weight[v]>left) continue; cur.add(v); posFields(pool,parity[v]==1?i+1:i,left-weight[v],cur,out); cur.remove(cur.size()-1);
            if(out.size()>MAX_ENUMERATION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Field-monomial enumeration exceeds "+MAX_ENUMERATION); }
    }
    private static void subsets(List<Integer> pool,int idx,int left,List<Integer> cur,List<List<Integer>> out) { if(left==0) { out.add(new ArrayList<>(cur)); return; } for(int i=idx;i<=pool.size()-left;i++) { cur.add(pool.get(i)); subsets(pool,i+1,left-1,cur,out); cur.remove(cur.size()-1); } }
    /** Basis polynomial of a sector monomial (exposed so callers can build explicit representatives). */
    public Poly monomialPoly(List<Integer> m) { return monomial(m,Rational.ONE); }
    /**
     * Explicit representatives of H^{g,p}_w(s|d) in the summand N: a basis of Z modulo B, where Z = {omega : s omega in d V(g+1,p-1)} (computed from the
     * joint kernel of [S | D]), each representative re-verified to be a cocycle and not a coboundary. Returns the coefficient maps over sector(g,p,w,N).
     */
    public List<Map<List<Integer>,Rational>> relativeRepresentatives(int g,int p,int w,int[] N) {
        List<List<Integer>> V=sector(g,p,w,N); List<List<Integer>> T=sector(g+1,p,w,N); Map<List<Integer>,Integer> ti=index(T); List<List<Integer>> E=p>=1?sector(g+1,p-1,w,N):Collections.emptyList();
        int nv=V.size(), ne=E.size(); SparseRationalSystem sys=new SparseRationalSystem(Math.max(1,nv+ne));
        List<Map<Integer,Rational>> cols=new ArrayList<>(); for(List<Integer> m:V) cols.add(coordinates(s(basisPoly(m)),ti)); for(List<Integer> m:E) cols.add(coordinates(d(basisPoly(m)),ti));
        List<Map<Integer,Rational>> rows=new ArrayList<>(); for(int i=0;i<T.size();i++) rows.add(new HashMap<>());
        for(int j=0;j<cols.size();j++) for(Map.Entry<Integer,Rational> e:cols.get(j).entrySet()) rows.get(e.getKey()).put(j,e.getValue());
        for(Map<Integer,Rational> r:rows) if(!r.isEmpty()) sys.add(r);
        SparseRationalSystem B=imageSystem(g,p,w,N,true,true); List<Map<List<Integer>,Rational>> out=new ArrayList<>();
        for(mathematics.linear.RationalVector z:sys.nullspace()) { Map<Integer,Rational> om=new HashMap<>(); for(int i=0;i<nv;i++) if(z.get(i).signum()!=0) om.put(i,z.get(i)); if(om.isEmpty()) continue;
            if(B.inRowSpace(om)) continue; if(!B.add(om)) continue; Map<List<Integer>,Rational> rep=new LinkedHashMap<>(); for(Map.Entry<Integer,Rational> e:om.entrySet()) rep.put(V.get(e.getKey()),e.getValue());
            Poly pr=new Poly(); for(Map.Entry<List<Integer>,Rational> e:rep.entrySet()) pr.add(e.getKey(),e.getValue());
            if(!isRelativeCocycle(pr,g,p,w,N)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Representative failed the cocycle recheck");
            out.add(rep); }
        return out;
    }
    public int antifieldNumberOf(Map<List<Integer>,Rational> rep) { int m=0; for(List<Integer> mono:rep.keySet()) m=Math.max(m,antifieldNumber(mono)); return m; }

    // ------------------------------------------------------------------ sectors
    public int ghostNumber(List<Integer> m) { int g=0; for(int v:m) { int kd=gens.get(v)[0]; if(kd==1) g++; else if(kd==3) g--; else if(kd==4) g-=2; } return g; }
    public int antifieldNumber(List<Integer> m) { int g=0; for(int v:m) { int kd=gens.get(v)[0]; if(kd==3) g++; else if(kd==4) g+=2; } return g; }
    public boolean antifields() { return bv; }
    public int formDegree(List<Integer> m) { int p=0; for(int v:m) if(gens.get(v)[0]==2) p++; return p; }
    public int weight(List<Integer> m) { int w=0; for(int v:m) w+=weight[v]; return w; }
    /** Canonical basis of V(g,p,w); requires every needed jet order to be within the declared bound. */
    public List<List<Integer>> sector(int g,int p,int w) { return sector(g,p,w,null); }
    /** Direction multidegree N_mu = (#derivatives in direction mu) + (#A_mu) - (#dx^mu); preserved by s and d. */
    public int[] directionDegree(List<Integer> m) { int[] N=new int[n]; for(int v:m) { int[] k=gens.get(v); if(k[0]==2) { N[k[2]]--; continue; } int[] J=multi.get(k[3]); for(int mu=0;mu<n;mu++) N[mu]+=J[mu]; if(k[0]==0||k[0]==3) N[k[2]]++; } if(bv) for(int mu=0;mu<n;mu++) N[mu]=Math.floorMod(N[mu],2); return N; }
    /** Canonical basis of V(g,p,w) restricted to direction multidegree N (null = all multidegrees). */
    public List<List<Integer>> sector(int g,int p,int w,int[] N) {
        if(N!=null&&N.length!=n) throw MathFailure.invalid("Direction multidegree must have one entry per direction");
        if(N!=null&&bv) { int[] q=N.clone(); for(int i=0;i<n;i++) q[i]=Math.floorMod(q[i],2); N=q; }
        if((!bv&&g<0)||p<0||p>n) return Collections.emptyList(); int fieldWeight=w+p; if(fieldWeight<0) return Collections.emptyList();
        if(fieldWeight>maxOrder) throw MathFailure.undefined("Sector field weight "+fieldWeight+" needs jet order bound >= "+fieldWeight+" (declared "+maxOrder+"); refusing to truncate");
        List<Integer> fieldGens=new ArrayList<>(); for(int v=0;v<gens.size();v++) if(gens.get(v)[0]!=2&&weight[v]<=fieldWeight) fieldGens.add(v);
        List<List<Integer>> out=new ArrayList<>();
        List<List<Integer>> dxSets=new ArrayList<>(); chooseDx(0,p,new ArrayList<>(),dxSets);
        List<List<Integer>> fieldMonos=new ArrayList<>(); if(bv) bvFields(fieldGens,g,fieldWeight,fieldMonos); else fields(fieldGens,0,g,fieldWeight,new ArrayList<>(),fieldMonos);
        for(List<Integer> fm:fieldMonos) for(List<Integer> ds:dxSets) { List<Integer> m=new ArrayList<>(fm); m.addAll(ds); Collections.sort(m); if(N!=null&&!Arrays.equals(directionDegree(m),N)) continue; out.add(m); if(out.size()>MAX_SECTOR) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Sector dimension exceeds "+MAX_SECTOR); }
        return out;
    }
    private void chooseDx(int from,int left,List<Integer> cur,List<List<Integer>> out) { if(left==0) { out.add(new ArrayList<>(cur)); return; } for(int mu=from;mu<n;mu++) { cur.add(dx(mu)); chooseDx(mu+1,left-1,cur,out); cur.remove(cur.size()-1); } }
    private void fields(List<Integer> pool,int idx,int ghostsLeft,int weightLeft,List<Integer> cur,List<List<Integer>> out) {
        if(weightLeft==0&&ghostsLeft==0) { out.add(new ArrayList<>(cur)); }
        for(int i=idx;i<pool.size();i++) { int v=pool.get(i); int kind=gens.get(v)[0]; int wv=weight[v];
            if(wv>weightLeft) continue; if(kind==1&&ghostsLeft==0) continue; if(kind==0&&wv==0) continue;
            if(kind==1&&wv==0&&weightLeft==0&&ghostsLeft==0) continue;
            cur.add(v); fields(pool,kind==1?i+1:i,ghostsLeft-(kind==1?1:0),weightLeft-wv,cur,out); cur.remove(cur.size()-1);
            if(out.size()>MAX_ENUMERATION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Field-monomial enumeration exceeds "+MAX_ENUMERATION); }
    }
    private Map<List<Integer>,Integer> index(List<List<Integer>> basis) { Map<List<Integer>,Integer> m=new HashMap<>(); for(int i=0;i<basis.size();i++) m.put(basis.get(i),i); return m; }
    private Map<Integer,Rational> coordinates(Poly x,Map<List<Integer>,Integer> idx) { Map<Integer,Rational> r=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:x.t.entrySet()) { Integer i=idx.get(e.getKey()); if(i==null) throw new IllegalStateException("Image left its sector: "+e.getKey()); r.put(i,e.getValue()); } return r; }
    private Poly basisPoly(List<Integer> m) { Poly p=new Poly(); p.add(m,Rational.ONE); return p; }
    /** Rank of the span of the images of the given operator applications into the target sector. */
    private SparseRationalSystem imageSystem(int g,int p,int w,int[] N,boolean includeS,boolean includeD) {
        List<List<Integer>> target=sector(g,p,w,N); Map<List<Integer>,Integer> idx=index(target); SparseRationalSystem sys=new SparseRationalSystem(Math.max(1,target.size()));
        if(includeS) for(List<Integer> m:sector(g-1,p,w,N)) { Map<Integer,Rational> c=coordinates(s(basisPoly(m)),idx); if(!c.isEmpty()) sys.add(c); }
        if(includeD) for(List<Integer> m:sector(g,p-1,w,N)) { Map<Integer,Rational> c=coordinates(d(basisPoly(m)),idx); if(!c.isEmpty()) sys.add(c); }
        return sys;
    }
    /** Result of a sector computation. */
    public static final class Sector implements Serializable { private static final long serialVersionUID=1L;
        public final int g,p,w,dimension,cocycles,coboundaries; Sector(int g,int p,int w,int dim,int z,int b) { this.g=g; this.p=p; this.w=w; dimension=dim; cocycles=z; coboundaries=b; }
        public int cohomology() { return cocycles-coboundaries; }
        @Override public String toString() { return "H^{"+g+","+p+"}_w="+w+"(s|d): dim V="+dimension+", Z="+cocycles+", B="+coboundaries+", H="+cohomology(); } }
    public Sector relativeCohomology(int g,int p,int w) { return relativeCohomology(g,p,w,null); }
    /** Exact dim H^{g,p}_w(s|d) restricted to the direction multidegree N (an exact direct summand), or all of it for N=null. */
    public Sector relativeCohomology(int g,int p,int w,int[] N) {
        int dimV=sector(g,p,w,N).size();
        int rankSD=imageSystem(g+1,p,w,N,true,true).rank();
        int rankD=p>=1?imageSystem(g+1,p,w,N,false,true).rank():0;
        int z=dimV-rankSD+rankD;
        int b=imageSystem(g,p,w,N,true,true).rank();
        return new Sector(g,p,w,dimV,z,b);
    }
    public Sector absoluteCohomology(int g,int p,int w) { return absoluteCohomology(g,p,w,null); }
    /** Exact dim H^{g,p}_w(s) (absolute BRST cohomology on local forms). */
    public Sector absoluteCohomology(int g,int p,int w,int[] N) {
        int dimV=sector(g,p,w,N).size(); int z=dimV-imageSystem(g+1,p,w,N,true,false).rank(); int b=imageSystem(g,p,w,N,true,false).rank();
        return new Sector(g,p,w,dimV,z,b);
    }
    /** omega (in V(g,p,w,N)) is an (s|d)-cocycle iff s omega lies in d(V(g+1,p-1,w,N)). */
    public boolean isRelativeCocycle(Poly omega,int g,int p,int w,int[] N) {
        Map<List<Integer>,Integer> idx=index(sector(g+1,p,w,N)); Map<Integer,Rational> so=coordinates(s(omega),idx); if(so.isEmpty()) return true; if(p==0) return false;
        return imageSystem(g+1,p,w,N,false,true).inRowSpace(so);
    }
    /** omega is (s|d)-trivial iff omega lies in s V(g-1,p) + d V(g,p-1). */
    public boolean isRelativeCoboundary(Poly omega,int g,int p,int w,int[] N) {
        Map<Integer,Rational> c=coordinates(omega,index(sector(g,p,w,N))); if(c.isEmpty()) return true; return imageSystem(g,p,w,N,true,true).inRowSpace(c);
    }
    /** The abelian-anomaly candidate C^a (dA^a)^{n/2} (ghost 1, form degree n, weight 0, direction multidegree 0); n must be even. */
    public Poly abelianAnomalyCandidate(int a) {
        if(n%2!=0) throw MathFailure.undefined("C (dA)^{n/2} needs an even spacetime dimension");
        if(a<0||a>=dimG) throw MathFailure.invalid("Gauge index out of range");
        if(maxOrder<n) throw MathFailure.undefined("The candidate needs jet order bound >= "+n);
        int[] z=new int[n]; Poly A1=new Poly(); for(int mu=0;mu<n;mu++) A1=add(A1,multiply(var(A(a,mu,z)),var(dx(mu))));
        Poly F=d(A1); Poly r=var(C(a,z)); for(int i=0;i<n/2;i++) r=multiply(r,F); return r;
    }
    /** Exact test that C^a (dA^a)^{n/2} is a nontrivial class in H^{1,n}_0(s|d) (cocycle and not a coboundary), in the N=0 summand. */
    public boolean abelianAnomalyIsNontrivial(int a) { Poly w=abelianAnomalyCandidate(a); int[] N=new int[n]; if(w.isZero()) return false; return isRelativeCocycle(w,1,n,0,N)&&!isRelativeCoboundary(w,1,n,0,N); }
    /** Whether C^a (dA^a)^{n/2} is an (s|d)-cocycle at all (fails for non-central a in a non-abelian algebra). */
    public boolean abelianAnomalyIsCocycle(int a) { Poly w=abelianAnomalyCandidate(a); return isRelativeCocycle(w,1,n,0,new int[n]); }
    /** Abelian structure constants f=0 for u(1)^k. */
    public static Rational[][][] abelian(int k) { Rational[][][] f=new Rational[k][k][k]; for(Rational[][] x:f) for(Rational[] y:x) Arrays.fill(y,Rational.ZERO); return f; }
    /** su(2) in the basis with [T_a,T_b] = eps_abc T_c. */
    public static Rational[][][] su2() { Rational[][][] f=abelian(3); int[][] c={{0,1,2},{1,2,0},{2,0,1}}; for(int[] t:c) { f[t[2]][t[0]][t[1]]=Rational.ONE; f[t[2]][t[1]][t[0]]=Rational.of(-1); } return f; }
    /** Structure constants f^a_bc read from a supplied matrix Lie algebra basis (exact; the basis must close). */
    public static Rational[][][] fromStructure(Rational[][][] structure) { int d=structure.length; Rational[][][] f=new Rational[d][d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) f[a][b][c]=structure[b][c][a]; return f; }

    /** Symmetrized trace d_abc = STr(T_a T_b T_c) of a supplied representation (the cubic Casimir-type invariant entering consistent anomalies). */
    public static Rational[][][] symmetrizedCubicTrace(List<mathematics.linear.RationalMatrix> rep) {
        int d=rep.size(); Rational[][][] out=new Rational[d][d][d];
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=0;c<d;c++) { Rational s=rep.get(a).multiply(rep.get(b)).multiply(rep.get(c)).trace().add(rep.get(a).multiply(rep.get(c)).multiply(rep.get(b)).trace()); out[a][b][c]=s.multiply(Rational.of(1,2)); }
        return out;
    }
}
