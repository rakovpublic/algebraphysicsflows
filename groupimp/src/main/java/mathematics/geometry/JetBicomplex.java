package mathematics.geometry;

import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * D4 graded jet algebra and variational bicomplex for gauge theory with ghosts on R^n (n<=3), jets of order <= K:
 * generators A^a_{mu,J} (even), ghosts C^a_J (odd, ghost number 1), horizontal forms dx^mu (odd) and optional vertical
 * forms dA, dC (parity flipped).  Polynomials are graded-commutative with total parity.  Provides total derivatives D_mu,
 * d_H = dx^mu D_mu, d_V, the BRST differential s (prolonged by s phi_J = D_J s phi), exact checks of s^2 = 0,
 * {s,d_H} = 0, d_V^2 = 0, {d_H,d_V} = 0 on all generators where the jet order allows, the Euler-Lagrange operator,
 * the Russian formula (d_H + s)(A+C) + (A+C)^2 = F and the Chern-Simons descent in 3 dimensions, using a matrix
 * representation of the gauge Lie algebra.  Jet-order truncation is explicit: an operation needing jets above K fails.
 */
public final class JetBicomplex implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_VARIABLES=4000;
    final int n,K,dimG; final boolean vertical; final Rational[][][] f; final Rational[][][] rep; final int repSize; final int sSign;
    final List<int[]> multi=new ArrayList<>(); final Map<List<Integer>,Integer> multiIndex=new HashMap<>();
    // variable kinds: 0 A(a,mu,J), 1 C(a,J), 2 dx(mu), 3 dA(a,mu,J), 4 dC(a,J)
    final List<int[]> vars=new ArrayList<>(); final Map<List<Integer>,Integer> varIndex=new HashMap<>(); final int[] parity;
    /**
     * @param f structure constants f[a][b][c] = f^a_{bc}; rep[a] = matrix of T_a with [T_b,T_c] = f^a_{bc} T_a (checked)
     * @param sSign +1 for the standard BRST operator; -1 flips the sign of the f-term in s A (an invalid operator used in tests)
     */
    public JetBicomplex(int n,int K,Rational[][][] f,Rational[][][] rep,boolean vertical,int sSign) {
        if(n<1||n>3||K<1||K>3) throw MathFailure.undefined("n<=3, jet order 1..3"); this.n=n; this.K=K; this.f=f; dimG=f.length; this.rep=rep; repSize=rep[0].length; this.vertical=vertical; this.sSign=sSign;
        for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) { Rational[][] lhs=msub(mmul(rep[b],rep[c]),mmul(rep[c],rep[b])); Rational[][] rhs=mzero(repSize); for(int a=0;a<dimG;a++) rhs=madd(rhs,mscale(rep[a],f[a][b][c])); if(!meq(lhs,rhs)) throw MathFailure.invalid("Matrix representation does not satisfy [T_b,T_c] = f^a_bc T_a"); }
        enumerate(new int[n],0,0);
        List<Integer> par=new ArrayList<>();
        for(int[] J:multi) for(int a=0;a<dimG;a++) for(int mu=0;mu<n;mu++) add(new int[]{0,a,mu,id(J)},0,par);
        for(int[] J:multi) for(int a=0;a<dimG;a++) add(new int[]{1,a,0,id(J)},1,par);
        for(int mu=0;mu<n;mu++) add(new int[]{2,0,mu,0},1,par);
        if(vertical) { for(int[] J:multi) for(int a=0;a<dimG;a++) for(int mu=0;mu<n;mu++) add(new int[]{3,a,mu,id(J)},1,par); for(int[] J:multi) for(int a=0;a<dimG;a++) add(new int[]{4,a,0,id(J)},0,par); }
        if(vars.size()>MAX_VARIABLES) throw MathFailure.undefined("Too many jet variables"); parity=new int[par.size()]; for(int i=0;i<parity.length;i++) parity[i]=par.get(i);
    }
    void enumerate(int[] cur,int i,int used) { if(i==n) { multi.add(cur.clone()); multiIndex.put(toList(cur),multi.size()-1); return; } for(int v=0;v+used<=K;v++) { cur[i]=v; enumerate(cur,i+1,used+v); } cur[i]=0; }
    static List<Integer> toList(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
    int id(int[] J) { return multiIndex.get(toList(J)); }
    void add(int[] key,int p,List<Integer> par) { varIndex.put(toList(key),vars.size()); vars.add(key); par.add(p); }
    public int variableCount() { return vars.size(); }
    public int dimension() { return n; } public int jetOrder() { return K; } public int gaugeDimension() { return dimG; }
    // ------------------------------------------------------------------ polynomials
    /** Graded-commutative polynomial: monomial = nondecreasing variable list (odd variables at most once). */
    public static final class Poly implements Serializable { private static final long serialVersionUID=1L; final HashMap<List<Integer>,Rational> t=new HashMap<>();
        void add(List<Integer> m,Rational q) { if(q.signum()==0) return; Rational s=t.get(m); s=s==null?q:s.add(q); if(s.signum()==0) t.remove(m); else t.put(m,s); }
        public boolean isZero() { return t.isEmpty(); } public int size() { return t.size(); }
        public Map<List<Integer>,Rational> terms() { return Collections.unmodifiableMap(t); }
        @Override public boolean equals(Object o) { return o instanceof Poly&&t.equals(((Poly)o).t); } @Override public int hashCode() { return t.hashCode(); } }
    public Poly zero() { return new Poly(); }
    public Poly constant(Rational q) { Poly p=new Poly(); p.add(Collections.<Integer>emptyList(),q); return p; }
    public Poly var(int v) { Poly p=new Poly(); p.add(Collections.singletonList(v),Rational.ONE); return p; }
    public Poly A(int a,int mu,int[] J) { return var(index(0,a,mu,J)); }
    public Poly C(int a,int[] J) { return var(index(1,a,0,J)); }
    public Poly dx(int mu) { return var(varIndex.get(Arrays.asList(2,0,mu,0))); }
    int index(int kind,int a,int mu,int[] J) { Integer j=multiIndex.get(toList(J)); if(j==null) throw new MathFailure(MathFailure.Kind.OPERATION_UNDEFINED,"Jet order exceeds the truncation K="+K); return varIndex.get(Arrays.asList(kind,a,mu,j)); }
    public Poly add(Poly a,Poly b) { Poly r=new Poly(); r.t.putAll(a.t); for(Map.Entry<List<Integer>,Rational> e:b.t.entrySet()) r.add(e.getKey(),e.getValue()); return r; }
    public Poly scale(Poly a,Rational q) { Poly r=new Poly(); if(q.signum()==0) return r; for(Map.Entry<List<Integer>,Rational> e:a.t.entrySet()) r.t.put(e.getKey(),e.getValue().multiply(q)); return r; }
    public Poly subtract(Poly a,Poly b) { return add(a,scale(b,Rational.of(-1))); }
    /** Product of monomials with the Koszul sign of sorting odd variables; 0 if an odd variable repeats. */
    Object[] mono(List<Integer> x,List<Integer> y) { int sign=1; int[] m=new int[x.size()+y.size()]; int i=0,j=0,k=0; int oddRemainingX=0; for(int v:x) if(parity[v]==1) oddRemainingX++;
        // merge: when taking y[j] before remaining x elements, sign flips by (#odd remaining in x) if y[j] odd
        int[] xs=new int[x.size()]; for(int a=0;a<xs.length;a++) xs[a]=x.get(a);
        while(i<xs.length||j<y.size()) { if(j>=y.size()||(i<xs.length&&xs[i]<=y.get(j))) { if(i<xs.length&&j<y.size()&&xs[i]==y.get(j)&&parity[xs[i]]==1) return null; if(parity[xs[i]]==1) oddRemainingX--; m[k++]=xs[i++]; } else { int v=y.get(j++); if(parity[v]==1&&(oddRemainingX&1)==1) sign=-sign; m[k++]=v; } }
        for(int a=1;a<m.length;a++) if(m[a]==m[a-1]&&parity[m[a]]==1) return null; List<Integer> l=new ArrayList<>(m.length); for(int v:m) l.add(v); return new Object[]{l,sign}; }
    public Poly multiply(Poly a,Poly b) { Poly r=new Poly(); for(Map.Entry<List<Integer>,Rational> x:a.t.entrySet()) for(Map.Entry<List<Integer>,Rational> y:b.t.entrySet()) { Object[] m=mono(x.getKey(),y.getKey()); if(m==null) continue; @SuppressWarnings("unchecked") List<Integer> l=(List<Integer>)m[0]; Rational q=x.getValue().multiply(y.getValue()); r.add(l,(Integer)m[1]>0?q:q.negate()); } return r; }
    int monoParity(List<Integer> m) { int p=0; for(int v:m) p+=parity[v]; return p&1; }
    /** Apply the derivation with given parity defined by images of generators (null image = 0). */
    public Poly derive(Poly x,Map<Integer,Poly> images,int derivParity) { Poly r=new Poly();
        for(Map.Entry<List<Integer>,Rational> e:x.t.entrySet()) { List<Integer> m=e.getKey(); int before=0;
            for(int i=0;i<m.size();i++) { int v=m.get(i); if(i>0&&m.get(i-1)==v&&parity[v]==0) { before+=parity[v]; continue; } Poly img=images.get(v); if(img==null||img.isZero()) { before+=parity[v]; continue; }
                // multiplicity of an even variable: d(v^k) = k v^{k-1} dv handled by counting equal neighbours
                int mult=1; if(parity[v]==0) { int j=i+1; while(j<m.size()&&m.get(j)==v) { mult++; j++; } }
                List<Integer> left=new ArrayList<>(m.subList(0,i)),right=new ArrayList<>(m.subList(i+1,m.size())); int s=(derivParity==1&&(before&1)==1)?-1:1;
                Poly L=new Poly(); L.add(left,Rational.ONE); Poly R=new Poly(); R.add(right,Rational.ONE); Poly term=multiply(multiply(L,img),R); r=add(r,scale(term,e.getValue().multiply(Rational.of(s*mult))));
                before+=parity[v]; } }
        return r; }
    // ------------------------------------------------------------------ operators
    int[] plus(int[] J,int mu) { int[] r=J.clone(); r[mu]++; return r; }
    /** Total derivative D_mu (even derivation). */
    public Poly totalDerivative(Poly x,int mu) { Map<Integer,Poly> im=new HashMap<>(); for(List<Integer> m:x.t.keySet()) for(int v:m) if(!im.containsKey(v)) im.put(v,dVar(v,mu)); return derive(x,im,0); }
    Poly dVar(int v,int mu) { int[] k=vars.get(v); if(k[0]==2) return zero(); int[] J=plus(multi.get(k[3]),mu); return var(index(k[0],k[1],k[2],J)); }
    /** d_H = sum_mu dx^mu D_mu (odd derivation). */
    public Poly dH(Poly x) { Map<Integer,Poly> im=new HashMap<>(); for(List<Integer> m:x.t.keySet()) for(int v:m) if(!im.containsKey(v)) { int[] k=vars.get(v); if(k[0]==2) { im.put(v,zero()); continue; } Poly s=zero(); for(int mu=0;mu<n;mu++) s=add(s,multiply(dx(mu),dVar(v,mu))); im.put(v,s); } return derive(x,im,1); }
    /** d_V: phi_J -> d phi_J (odd derivation); requires the vertical generators. */
    public Poly dV(Poly x) { if(!vertical) throw MathFailure.undefined("Vertical forms not enabled"); Map<Integer,Poly> im=new HashMap<>(); for(List<Integer> m:x.t.keySet()) for(int v:m) { int[] k=vars.get(v); if(k[0]==0) im.put(v,var(varIndex.get(Arrays.asList(3,k[1],k[2],k[3])))); else if(k[0]==1) im.put(v,var(varIndex.get(Arrays.asList(4,k[1],k[2],k[3])))); } return derive(x,im,1); }
    /** s on undifferentiated generators: s A^a_mu = D_mu C^a + sSign f^a_bc A^b_mu C^c, s C^a = -1/2 f^a_bc C^b C^c. */
    Poly sBase(int kind,int a,int mu) { int[] z=new int[n]; if(kind==0) { Poly r=C(a,plus(z,mu)); for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) if(f[a][b][c].signum()!=0) r=add(r,scale(multiply(A(b,mu,z),C(c,z)),f[a][b][c].multiply(Rational.of(sSign)))); return r; }
        Poly r=zero(); for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) if(f[a][b][c].signum()!=0) r=add(r,scale(multiply(C(b,z),C(c,z)),f[a][b][c].multiply(Rational.of(-1,2)))); return r; }
    final Map<Integer,Poly> sCache=new HashMap<>();
    /** s on a jet generator: D_J (s phi). */
    public Poly sVar(int v) { Poly c=sCache.get(v); if(c!=null) return c; int[] k=vars.get(v); if(k[0]==2) return zero(); if(k[0]>=3) throw MathFailure.undefined("s on vertical forms not implemented");
        Poly r=sBase(k[0],k[1],k[2]); int[] J=multi.get(k[3]); for(int mu=0;mu<n;mu++) for(int t=0;t<J[mu];t++) r=totalDerivative(r,mu); sCache.put(v,r); return r; }
    public Poly s(Poly x) { Map<Integer,Poly> im=new HashMap<>(); for(List<Integer> m:x.t.keySet()) for(int v:m) if(!im.containsKey(v)) im.put(v,sVar(v)); return derive(x,im,1); }
    int order(int v) { int[] k=vars.get(v); if(k[0]==2) return 0; int s=0; for(int x:multi.get(k[3])) s+=x; return s; }
    /** Exact nilpotency/anticommutation checks on all generators with jet order <= K - 2; returns failures. */
    public List<String> differentialChecks() { List<String> out=new ArrayList<>(); for(int v=0;v<vars.size();v++) { int[] k=vars.get(v); if(k[0]>=3||order(v)>K-2) continue; Poly x=var(v);
            if(!s(s(x)).isZero()) out.add("s^2 != 0 on "+Arrays.toString(k)); if(!add(s(dH(x)),dH(s(x))).isZero()) out.add("{s,d_H} != 0 on "+Arrays.toString(k)); if(!dH(dH(x)).isZero()) out.add("d_H^2 != 0 on "+Arrays.toString(k));
            if(vertical) { if(!dV(dV(x)).isZero()) out.add("d_V^2 != 0"); if(!add(dH(dV(x)),dV(dH(x))).isZero()) out.add("{d_H,d_V} != 0 on "+Arrays.toString(k)); } }
        return out; }
    // ------------------------------------------------------------------ Euler operator
    /** Euler-Lagrange expression E_{A^a_mu}(L) = sum_J (-D)_J dL/dA^a_{mu,J} for an even Lagrangian density L. */
    public Poly euler(Poly L,int a,int mu) { Poly r=zero(); for(int j=0;j<multi.size();j++) { int[] J=multi.get(j); int v=varIndex.get(Arrays.asList(0,a,mu,j)); Map<Integer,Poly> im=Collections.singletonMap(v,constant(Rational.ONE)); Poly d=derive(L,im,0); if(d.isZero()) continue; int tot=0; for(int x:J) tot+=x; for(int m2=0;m2<n;m2++) for(int t=0;t<J[m2];t++) d=totalDerivative(d,m2); r=add(r,tot%2==0?d:scale(d,Rational.of(-1))); } return r; }
    // ------------------------------------------------------------------ matrix-valued forms
    public Poly[][] gaugeField() { Poly[][] m=pzero(); int[] z=new int[n]; for(int a=0;a<dimG;a++) for(int mu=0;mu<n;mu++) m=padd(m,pscale(rep[a],multiply(A(a,mu,z),dx(mu)))); return m; }
    public Poly[][] ghostField() { Poly[][] m=pzero(); int[] z=new int[n]; for(int a=0;a<dimG;a++) m=padd(m,pscale(rep[a],C(a,z))); return m; }
    public Poly[][] curvature() { return padd(mapEntries(gaugeField(),0),pmul(gaugeField(),gaugeField())); }
    Poly[][] mapEntries(Poly[][] m,int which) { Poly[][] r=new Poly[repSize][repSize]; for(int i=0;i<repSize;i++) for(int j=0;j<repSize;j++) r[i][j]=which==0?dH(m[i][j]):which==1?s(m[i][j]):add(dH(m[i][j]),s(m[i][j])); return r; }
    /** Russian formula: (d_H + s)(A + C) + (A + C)^2 - F = 0 entrywise. */
    public boolean russianFormula() { Poly[][] At=padd(gaugeField(),ghostField()); Poly[][] lhs=padd(mapEntries(At,2),pmul(At,At)); Poly[][] F=curvature(); for(int i=0;i<repSize;i++) for(int j=0;j<repSize;j++) if(!subtract(lhs[i][j],F[i][j]).isZero()) return false; return true; }
    /** Chern-Simons form tr(A d_H A + 2/3 A^3) for a matrix-valued odd form (trace in the given representation). */
    public Poly chernSimons(Poly[][] A,boolean extended) { Poly[][] dA=mapEntries(A,extended?2:0); Poly[][] t=padd(pmul(A,dA),pmulScalar(pmul(pmul(A,A),A),Rational.of(2,3))); Poly tr=zero(); for(int i=0;i<repSize;i++) tr=add(tr,t[i][i]); return tr; }
    /**
     * Descent in n = 3: CS(A+C) = sum_g omega^g (ghost number g, form degree 3-g) and (d_H + s) CS(A+C) = tr F^2 = 0
     * (a 4-form).  Returns the ghost-number components omega^0..omega^3 and the list of failed descent equations
     * s omega^g + d_H omega^{g+1} = 0 (with s omega^3 = 0 and d_H omega^0 = 0).
     */
    public Object[] chernSimonsDescent() { if(n!=3) throw MathFailure.undefined("Chern-Simons descent needs n=3"); Poly cs=chernSimons(padd(gaugeField(),ghostField()),true);
        Poly[] om=new Poly[4]; for(int g=0;g<4;g++) om[g]=zero(); for(Map.Entry<List<Integer>,Rational> e:cs.t.entrySet()) { int gh=0; for(int v:e.getKey()) if(vars.get(v)[0]==1) gh++; if(gh>3) continue; om[gh].add(e.getKey(),e.getValue()); }
        List<String> fail=new ArrayList<>(); for(int g=0;g<=3;g++) { Poly eq=s(om[g]); if(g<3) eq=add(eq,dH(om[g+1])); if(!eq.isZero()) fail.add("ghost "+(g+1)+": s omega^"+g+(g<3?" + d omega^"+(g+1):"")+" != 0"); }
        if(!dH(om[0]).isZero()) fail.add("d omega^0 != 0"); return new Object[]{om,fail}; }
    Poly[][] pzero() { Poly[][] m=new Poly[repSize][repSize]; for(int i=0;i<repSize;i++) for(int j=0;j<repSize;j++) m[i][j]=zero(); return m; }
    Poly[][] padd(Poly[][] a,Poly[][] b) { Poly[][] r=pzero(); for(int i=0;i<repSize;i++) for(int j=0;j<repSize;j++) r[i][j]=add(a[i][j],b[i][j]); return r; }
    Poly[][] pmul(Poly[][] a,Poly[][] b) { Poly[][] r=pzero(); for(int i=0;i<repSize;i++) for(int j=0;j<repSize;j++) for(int k=0;k<repSize;k++) r[i][j]=add(r[i][j],multiply(a[i][k],b[k][j])); return r; }
    Poly[][] pmulScalar(Poly[][] a,Rational q) { Poly[][] r=pzero(); for(int i=0;i<repSize;i++) for(int j=0;j<repSize;j++) r[i][j]=scale(a[i][j],q); return r; }
    Poly[][] pscale(Rational[][] m,Poly x) { Poly[][] r=pzero(); for(int i=0;i<repSize;i++) for(int j=0;j<repSize;j++) if(m[i][j].signum()!=0) r[i][j]=scale(x,m[i][j]); return r; }
    static Rational[][] mzero(int n) { Rational[][] r=new Rational[n][n]; for(Rational[] x:r) Arrays.fill(x,Rational.ZERO); return r; }
    static Rational[][] mmul(Rational[][] a,Rational[][] b) { int n=a.length; Rational[][] r=mzero(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) r[i][j]=r[i][j].add(a[i][k].multiply(b[k][j])); return r; }
    static Rational[][] madd(Rational[][] a,Rational[][] b) { int n=a.length; Rational[][] r=mzero(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].add(b[i][j]); return r; }
    static Rational[][] msub(Rational[][] a,Rational[][] b) { return madd(a,mscale(b,Rational.of(-1))); }
    static Rational[][] mscale(Rational[][] a,Rational q) { int n=a.length; Rational[][] r=mzero(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) r[i][j]=a[i][j].multiply(q); return r; }
    static boolean meq(Rational[][] a,Rational[][] b) { for(int i=0;i<a.length;i++) for(int j=0;j<a.length;j++) if(!a[i][j].equals(b[i][j])) return false; return true; }
    // ------------------------------------------------------------------ standard gauge data
    /** Abelian u(1): f = 0, T = [[1]]. */
    public static Object[] abelian() { return new Object[]{new Rational[][][]{{{Rational.ZERO}}},new Rational[][][]{{{Rational.ONE}}}}; }
    /** sl2 in the basis (e,f,h) with the defining 2x2 representation. */
    public static Object[] sl2() { Rational[][][] f=new Rational[3][3][3]; for(Rational[][] x:f) for(Rational[] y:x) Arrays.fill(y,Rational.ZERO);
        // [e,f]=h, [h,e]=2e, [h,f]=-2f ; f^a_bc with a the output index
        f[2][0][1]=Rational.ONE; f[2][1][0]=Rational.of(-1); f[0][2][0]=Rational.of(2); f[0][0][2]=Rational.of(-2); f[1][2][1]=Rational.of(-2); f[1][1][2]=Rational.of(2);
        Rational Z=Rational.ZERO,O=Rational.ONE; Rational[][][] T={{{Z,O},{Z,Z}},{{Z,Z},{O,Z}},{{O,Z},{Z,Rational.of(-1)}}}; return new Object[]{f,T}; }
    /** Ghost sector of s as a map generator index a -> s C^a restricted to undifferentiated ghosts (for comparison with Chevalley-Eilenberg). */
    public Poly ghostDifferential(int a) { return sBase(1,a,0); }
    /** Coefficient of C^b C^c (b<c) in a ghost-sector polynomial. */
    public Rational ghostCoefficient(Poly p,int b,int c) { int[] z=new int[n]; List<Integer> m=new ArrayList<>(Arrays.asList(index(1,b,0,z),index(1,c,0,z))); Collections.sort(m); Rational q=p.t.getOrDefault(m,Rational.ZERO); return index(1,b,0,z)<=index(1,c,0,z)?q:q.negate(); }
    /** The gauge Lie algebra as a (purely even) structure-constant Lie superalgebra of the structures layer. */
    public mathematics.structures.LieSuperElement.Structure lieStructure() { Rational[] flat=new Rational[dimG*dimG*dimG]; int t=0; for(int a=0;a<dimG;a++) for(int b=0;b<dimG;b++) for(int c=0;c<dimG;c++) flat[t++]=f[a][b][c];
        return new mathematics.structures.LieSuperElement.Structure(new int[dimG],new mathematics.linear.RationalTensor(new int[]{dimG,dimG,dimG},flat)); }
}
