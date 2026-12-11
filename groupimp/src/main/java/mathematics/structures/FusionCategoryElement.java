package mathematics.structures;

import mathematics.calculus.Polynomial;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Element of the Grothendieck (fusion) ring of a multiplicity-free fusion category given by exact data: fusion rules
 * N_{ab}^c in {0,1}, F-symbols F^{abc}_d[e][f] and optional R-symbols R^{ab}_c in an algebraic number field K.  Every
 * presentation is validated exhaustively: associativity/unit/duality of N, invertibility of every F-matrix, unit
 * normalisation, the pentagon equations over all admissible labels, and (when R is present) both hexagon equations.
 * Derived data (quantum dimensions, twists, S-matrix, Verlinde) is computed exactly in K.  Labels 0..r-1, 0 = unit.
 */
public final class FusionCategoryElement implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_RANK=8;
    public static final class Structure implements Serializable {
        private static final long serialVersionUID=1L;
        final int r; final int[][][] n; final int[] dual; final NumberFieldElement.Field field; final Map<Long,NumberFieldElement> f; final Map<Long,NumberFieldElement> rs;
        public Structure(int[][][] fusion,NumberFieldElement.Field field,Map<Long,NumberFieldElement> fSymbols,Map<Long,NumberFieldElement> rSymbols) {
            this.r=fusion.length; if(r<1||r>MAX_RANK) throw MathFailure.undefined("Fusion rank must be 1.."+MAX_RANK);
            this.n=new int[r][r][r]; for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) { int v=fusion[a][b][c]; if(v!=0&&v!=1) throw MathFailure.undefined("Only multiplicity-free fusion rules (N in {0,1}) are supported"); n[a][b][c]=v; }
            for(int a=0;a<r;a++) for(int c=0;c<r;c++) if(n[0][a][c]!=(a==c?1:0)||n[a][0][c]!=(a==c?1:0)) throw MathFailure.invalid("Label 0 must be the unit object");
            dual=new int[r]; for(int a=0;a<r;a++) { int cnt=0; for(int b=0;b<r;b++) if(n[a][b][0]==1) { dual[a]=b; cnt++; } if(cnt!=1) throw MathFailure.invalid("Each simple object needs a unique dual"); }
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) for(int d=0;d<r;d++) { int x=0,y=0; for(int e=0;e<r;e++) { x+=n[a][b][e]*n[e][c][d]; y+=n[b][c][e]*n[a][e][d]; } if(x!=y) throw MathFailure.invalid("Fusion rules are not associative"); }
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) if(n[a][b][c]!=n[dual[b]][dual[a]][dual[c]]) throw MathFailure.invalid("Fusion rules violate N_ab^c = N_{b*a*}^{c*}");
            this.field=field; this.f=fSymbols==null?null:new HashMap<>(fSymbols); this.rs=rSymbols==null?null:new HashMap<>(rSymbols);
            if(f!=null) { if(field==null) throw MathFailure.undefined("F-symbols need a number field"); checkF(); pentagon(); }
            if(rs!=null) { if(f==null) throw MathFailure.undefined("R-symbols need F-symbols"); checkR(); hexagons(); }
        }
        public int rank() { return r; }
        public int fusion(int a,int b,int c) { return n[a][b][c]; }
        public int dual(int a) { return dual[a]; }
        public NumberFieldElement.Field field() { return field; }
        public boolean hasF() { return f!=null; }
        public boolean hasR() { return rs!=null; }
        long key(int... x) { long k=0; for(int v:x) k=k*r+v; return k; }
        boolean admissibleF(int a,int b,int c,int d,int e,int g) { return n[a][b][e]==1&&n[e][c][d]==1&&n[b][c][g]==1&&n[a][g][d]==1; }
        NumberFieldElement zero() { return field.constant(Rational.ZERO); }
        public NumberFieldElement F(int a,int b,int c,int d,int e,int g) { if(!admissibleF(a,b,c,d,e,g)) return zero(); return f.get(key(a,b,c,d,e,g)); }
        public NumberFieldElement R(int a,int b,int c) { return n[a][b][c]==1?rs.get(key(a,b,c)):zero(); }
        private void checkF() {
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) for(int d=0;d<r;d++) for(int e=0;e<r;e++) for(int g=0;g<r;g++) {
                long k=key(a,b,c,d,e,g); NumberFieldElement v=f.get(k);
                if(admissibleF(a,b,c,d,e,g)) { if(v==null) { v=zero(); f.put(k,v); } if(!v.field().equals(field)) throw MathFailure.invalid("F-symbol in the wrong field");
                    if((a==0||b==0||c==0)&&!v.equals(field.constant(Rational.ONE))) throw MathFailure.invalid("F-symbols with a unit label must equal 1 (normalisation)"); }
                else if(v!=null&&!v.isZero()) throw MathFailure.invalid("Nonzero F-symbol on inadmissible labels"); }
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) for(int d=0;d<r;d++) { List<Integer> es=new ArrayList<>(),gs=new ArrayList<>();
                for(int e=0;e<r;e++) if(n[a][b][e]==1&&n[e][c][d]==1) es.add(e); for(int g=0;g<r;g++) if(n[b][c][g]==1&&n[a][g][d]==1) gs.add(g);
                if(es.size()!=gs.size()) throw MathFailure.invalid("F-matrix is not square");
                if(es.isEmpty()) continue; int m=es.size(); NumberFieldElement det=determinant(es,gs,a,b,c,d); if(det.isZero()) throw MathFailure.invalid("F-matrix "+Arrays.asList(a,b,c,d)+" is singular"); }
        }
        private NumberFieldElement determinant(List<Integer> es,List<Integer> gs,int a,int b,int c,int d) {
            int m=es.size(); NumberFieldElement[][] x=new NumberFieldElement[m][m]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) x[i][j]=F(a,b,c,d,es.get(i),gs.get(j)); return det(x); }
        static NumberFieldElement det(NumberFieldElement[][] x) { int m=x.length; NumberFieldElement[][] a=new NumberFieldElement[m][]; for(int i=0;i<m;i++) a[i]=x[i].clone(); NumberFieldElement d=a[0][0].field().constant(Rational.ONE);
            for(int col=0;col<m;col++) { int p=-1; for(int i=col;i<m;i++) if(!a[i][col].isZero()) { p=i; break; } if(p<0) return a[0][0].field().constant(Rational.ZERO);
                if(p!=col) { NumberFieldElement[] t=a[p]; a[p]=a[col]; a[col]=t; d=d.negate(); } d=d.multiply(a[col][col]); NumberFieldElement inv=a[col][col].inverse();
                for(int i=col+1;i<m;i++) { NumberFieldElement fct=a[i][col].multiply(inv); if(fct.isZero()) continue; for(int j=col;j<m;j++) a[i][j]=a[i][j].subtract(fct.multiply(a[col][j])); } }
            return d; }
        private void checkR() {
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) { NumberFieldElement v=rs.get(key(a,b,c));
                if(n[a][b][c]==1) { if(v==null||v.isZero()) throw MathFailure.invalid("Missing or zero R-symbol "+Arrays.asList(a,b,c)); if(!v.field().equals(field)) throw MathFailure.invalid("R-symbol in the wrong field"); }
                else if(v!=null&&!v.isZero()) throw MathFailure.invalid("Nonzero R-symbol on inadmissible labels"); }
            for(int a=0;a<r;a++) if(!R(0,a,a).equals(field.constant(Rational.ONE))||!R(a,0,a).equals(field.constant(Rational.ONE))) throw MathFailure.invalid("R-symbols with the unit must equal 1");
        }
        /** Pentagon F^{fcd}_e[g][l] F^{abl}_e[f][k] = sum_h F^{abc}_g[f][h] F^{ahd}_e[g][k] F^{bcd}_k[h][l] on all labels. */
        public long pentagon() {
            long checked=0;
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int fl=0;fl<r;fl++) { if(n[a][b][fl]==0) continue;
              for(int c=0;c<r;c++) for(int g=0;g<r;g++) { if(n[fl][c][g]==0) continue;
                for(int d=0;d<r;d++) for(int e=0;e<r;e++) { if(n[g][d][e]==0) continue;
                  for(int l=0;l<r;l++) { if(n[c][d][l]==0) continue;
                    for(int k=0;k<r;k++) { if(n[b][l][k]==0||n[a][k][e]==0) continue;
                      NumberFieldElement lhs=F(fl,c,d,e,g,l).multiply(F(a,b,l,e,fl,k)),rhs=zero();
                      for(int h=0;h<r;h++) { if(n[b][c][h]==0||n[a][h][g]==0||n[h][d][k]==0) continue; rhs=rhs.add(F(a,b,c,g,fl,h).multiply(F(a,h,d,e,g,k)).multiply(F(b,c,d,k,h,l))); }
                      if(!lhs.equals(rhs)) throw MathFailure.invalid("Pentagon fails at "+Arrays.asList(a,b,c,d,e,fl,g,k,l)); checked++; } } } } }
            return checked;
        }
        /** Both hexagons: R^{ca}_e F^{acb}_d[e][g] R^{cb}_g = sum_f F^{cab}_d[e][f] R^{cf}_d F^{abc}_d[f][g], and the same with R^{-1}. */
        public long hexagons() {
            long checked=0;
            for(int inv=0;inv<2;inv++) for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) for(int d=0;d<r;d++) for(int e=0;e<r;e++) for(int g=0;g<r;g++) {
                if(n[c][a][e]==0||n[e][b][d]==0||n[c][b][g]==0||n[a][g][d]==0) continue;
                NumberFieldElement lhs=rr(c,a,e,inv).multiply(F(a,c,b,d,e,g)).multiply(rr(c,b,g,inv)),rhs=zero();
                for(int x=0;x<r;x++) { if(n[a][b][x]==0||n[c][x][d]==0) continue; rhs=rhs.add(F(c,a,b,d,e,x).multiply(rr(c,x,d,inv)).multiply(F(a,b,c,d,x,g))); }
                if(!lhs.equals(rhs)) throw MathFailure.invalid("Hexagon "+(inv+1)+" fails at "+Arrays.asList(a,b,c,d,e,g)); checked++; }
            return checked;
        }
        private NumberFieldElement rr(int a,int b,int c,int inv) { NumberFieldElement v=R(a,b,c); return inv==0?v:R(b,a,c).inverse(); }
        /** Quantum dimension d_a = 1/F^{a a* a}_a[1][1] (trivial Frobenius-Schur gauge), checked to be a fusion-ring character. */
        public NumberFieldElement[] dimensions() {
            if(f==null) throw MathFailure.undefined("Quantum dimensions need F-symbols");
            NumberFieldElement[] d=new NumberFieldElement[r]; for(int a=0;a<r;a++) d[a]=F(a,dual[a],a,a,0,0).inverse();
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) { NumberFieldElement s=zero(); for(int c=0;c<r;c++) if(n[a][b][c]==1) s=s.add(d[c]); if(!s.equals(d[a].multiply(d[b]))) throw MathFailure.undefined("1/F^{a a* a}_a[1][1] is not a fusion character in this gauge"); }
            return d;
        }
        /** Gauge-invariant global dimension sum_a 1/(F^{a a* a}_a[1][1] F^{a* a a*}_{a*}[1][1]) (= sum_a d_a d_{a*}). */
        public NumberFieldElement globalDimension() { if(f==null) throw MathFailure.undefined("Global dimension needs F-symbols"); NumberFieldElement s=zero(); for(int a=0;a<r;a++) s=s.add(F(a,dual[a],a,a,0,0).multiply(F(dual[a],a,dual[a],dual[a],0,0)).inverse()); return s; }
        /** Gauge-invariant squared norms d_a d_{a*}. */
        public NumberFieldElement normSquared(int a) { return F(a,dual[a],a,a,0,0).multiply(F(dual[a],a,dual[a],dual[a],0,0)).inverse(); }
        /** Twist theta_a = (1/d_a) sum_c d_c R^{aa}_c. */
        public NumberFieldElement[] twists() { if(rs==null) throw MathFailure.undefined("Twists need R-symbols"); NumberFieldElement[] d=dimensions(),t=new NumberFieldElement[r];
            for(int a=0;a<r;a++) { NumberFieldElement s=zero(); for(int c=0;c<r;c++) if(n[a][a][c]==1) s=s.add(d[c].multiply(R(a,a,c))); t[a]=s.divide(d[a]); } return t; }
        /** Unnormalised S_ab = sum_c N_{a* b}^c theta_c/(theta_a theta_b) d_c. */
        public NumberFieldElement[][] sMatrix() { NumberFieldElement[] d=dimensions(),t=twists(); NumberFieldElement[][] s=new NumberFieldElement[r][r];
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) { NumberFieldElement v=zero(); for(int c=0;c<r;c++) if(n[dual[a]][b][c]==1) v=v.add(t[c].multiply(d[c])); s[a][b]=v.divide(t[a].multiply(t[b])); } return s; }
        public boolean modular() { return !det(sMatrix()).isZero(); }
        /** Verlinde formula N_ab^c = (1/D^2) sum_x S_ax S_bx S_{c* x} / S_0x, checked for all labels (requires modularity). */
        public boolean verlinde() { if(!modular()) return false; NumberFieldElement[][] s=sMatrix(); NumberFieldElement D2=globalDimension();
            for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) { NumberFieldElement v=zero(); for(int x=0;x<r;x++) v=v.add(s[a][x].multiply(s[b][x]).multiply(s[dual[c]][x]).divide(s[0][x]));
                if(!v.divide(D2).equals(field.constant(Rational.of(n[a][b][c])))) return false; } return true; }
        /** Gauge transform by u^{ab}_c (nonzero, u^{0b}=u^{a0}=1): F'=u^{ab}_e u^{ec}_d F/(u^{bc}_g u^{ag}_d), R'=R u^{ba}_c/u^{ab}_c; the result is re-validated. */
        public Structure gauge(Map<Long,NumberFieldElement> u) {
            if(f==null) throw MathFailure.undefined("Gauge transformations act on F-symbols");
            java.util.function.IntFunction<NumberFieldElement> one=i->field.constant(Rational.ONE);
            Map<Long,NumberFieldElement> uu=new HashMap<>(); for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) if(n[a][b][c]==1) { NumberFieldElement v=(a==0||b==0)?one.apply(0):u.get(key(a,b,c)); if(v==null||v.isZero()) throw MathFailure.undefined("Gauge needs nonzero u^{ab}_c on admissible labels"); uu.put(key(a,b,c),v); }
            Map<Long,NumberFieldElement> nf=new HashMap<>(); for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) for(int d=0;d<r;d++) for(int e=0;e<r;e++) for(int g=0;g<r;g++) if(admissibleF(a,b,c,d,e,g))
                nf.put(key(a,b,c,d,e,g),uu.get(key(a,b,e)).multiply(uu.get(key(e,c,d))).multiply(F(a,b,c,d,e,g)).divide(uu.get(key(b,c,g)).multiply(uu.get(key(a,g,d)))));
            Map<Long,NumberFieldElement> nr=null; if(rs!=null) { nr=new HashMap<>(); for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) if(n[a][b][c]==1) nr.put(key(a,b,c),R(a,b,c).multiply(uu.get(key(b,a,c))).divide(uu.get(key(a,b,c)))); }
            return new Structure(n,field,nf,nr);
        }
        public RationalMatrix fusionMatrix(int a) { Rational[][] m=new Rational[r][r]; for(int b=0;b<r;b++) for(int c=0;c<r;c++) m[c][b]=Rational.of(n[a][b][c]); return new RationalMatrix(m); }
        public FusionCategoryElement simple(int a) { if(a<0||a>=r) throw MathFailure.undefined("Label out of range"); return new FusionCategoryElement(this,ExactLinear.unit(r,a)); }
        public int[][][] fusionRules() { int[][][] c=new int[r][r][]; for(int a=0;a<r;a++) for(int b=0;b<r;b++) c[a][b]=n[a][b].clone(); return c; }
        public Map<Long,NumberFieldElement> fSymbols() { return f==null?null:Collections.unmodifiableMap(f); }
        public Map<Long,NumberFieldElement> rSymbols() { return rs==null?null:Collections.unmodifiableMap(rs); }
        @Override public boolean equals(Object o) { if(!(o instanceof Structure)) return false; Structure s=(Structure)o; return Arrays.deepEquals(n,s.n)&&Objects.equals(field,s.field)&&Objects.equals(f,s.f)&&Objects.equals(rs,s.rs); }
        @Override public int hashCode() { return Arrays.deepHashCode(n); }
    }

    private final Structure structure; private final RationalVector coordinates;
    public FusionCategoryElement(Structure s,RationalVector c) { structure=Objects.requireNonNull(s); coordinates=Objects.requireNonNull(c); if(c.dimension()!=s.r) throw MathFailure.invalid("Fusion ring coordinate dimension mismatch"); }
    public Structure structure() { return structure; }
    public RationalVector coordinates() { return coordinates; }
    private void same(FusionCategoryElement b) { if(!structure.equals(b.structure)) throw MathFailure.undefined("Elements of different fusion categories"); }
    public FusionCategoryElement add(FusionCategoryElement b) { same(b); return new FusionCategoryElement(structure,coordinates.add(b.coordinates)); }
    public FusionCategoryElement scale(Rational q) { return new FusionCategoryElement(structure,coordinates.scale(q)); }
    public FusionCategoryElement multiply(FusionCategoryElement b) { same(b); int r=structure.r; Rational[] o=ExactLinear.zeros(r);
        for(int a=0;a<r;a++) for(int c=0;c<r;c++) { Rational x=coordinates.get(a).multiply(b.coordinates.get(c)); if(x.signum()==0) continue; for(int d=0;d<r;d++) if(structure.n[a][c][d]==1) o[d]=o[d].add(x); }
        return new FusionCategoryElement(structure,new RationalVector(o)); }
    public FusionCategoryElement dual() { Rational[] o=ExactLinear.zeros(structure.r); for(int a=0;a<structure.r;a++) o[structure.dual[a]]=coordinates.get(a); return new FusionCategoryElement(structure,new RationalVector(o)); }
    public NumberFieldElement dimension() { NumberFieldElement[] d=structure.dimensions(); NumberFieldElement s=structure.zero(); for(int a=0;a<structure.r;a++) s=s.add(d[a].scale(coordinates.get(a))); return s; }
    @Override public boolean equals(Object o) { return o instanceof FusionCategoryElement&&structure.equals(((FusionCategoryElement)o).structure)&&coordinates.equals(((FusionCategoryElement)o).coordinates); }
    @Override public int hashCode() { return Objects.hash(structure.hashCode(),coordinates); }
    @Override public String toString() { return "Fusion"+coordinates; }

    public static NumberFieldElement sDeterminant(Structure s) { return Structure.det(s.sMatrix()); }
    // ---------------- constructors ----------------
    /** Cyclotomic polynomial Phi_n by exact division. */
    public static Polynomial cyclotomic(int n) { Rational[] c=new Rational[n+1]; Arrays.fill(c,Rational.ZERO); c[0]=Rational.of(-1); c[n]=Rational.ONE; Polynomial p=new Polynomial(c); for(int d=1;d<n;d++) if(n%d==0) p=p.divideExact(cyclotomic(d)); return p; }
    static Map<Long,NumberFieldElement> ones(Structure shape,NumberFieldElement.Field k) { Map<Long,NumberFieldElement> m=new HashMap<>(); int r=shape.r; for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) for(int d=0;d<r;d++) for(int e=0;e<r;e++) for(int g=0;g<r;g++) if(shape.admissibleF(a,b,c,d,e,g)) m.put(shape.key(a,b,c,d,e,g),k.constant(Rational.ONE)); return m; }
    /** Vec_{Z_n}^{omega_k}: omega(a,b,c)=zeta_n^{k a floor((b+c)/n)}; with q given, R^{ab}=zeta_n^{q a b} (requires k=0). */
    public static Structure pointed(int n,int k,Integer q) {
        if(n<1||n>MAX_RANK) throw MathFailure.undefined("Pointed rank 1.."+MAX_RANK); if(q!=null&&Math.floorMod(k,n)!=0) throw MathFailure.undefined("Bicharacter braidings are provided for trivial associator only");
        int[][][] N=new int[n][n][n]; for(int a=0;a<n;a++) for(int b=0;b<n;b++) N[a][b][(a+b)%n]=1; Structure shape=new Structure(N,null,null,null);
        NumberFieldElement.Field K=new NumberFieldElement.Field(cyclotomic(n)); NumberFieldElement z=K.generator(); Map<Long,NumberFieldElement> F=new HashMap<>();
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) for(int c=0;c<n;c++) F.put(shape.key(a,b,c,(a+b+c)%n,(a+b)%n,(b+c)%n),z.pow(Math.floorMod(k*a*((b+c)/n),n)));
        Map<Long,NumberFieldElement> R=null; if(q!=null) { R=new HashMap<>(); for(int a=0;a<n;a++) for(int b=0;b<n;b++) R.put(shape.key(a,b,(a+b)%n),z.pow(Math.floorMod(q*a*b,n))); }
        return new Structure(N,K,F,R);
    }
    /** Fibonacci category over Q(zeta_5) in the gauge F^{ttt}_t=[[1/phi,1],[1/phi,-1/phi]], R^{tt}_1=zeta^3, R^{tt}_t=-zeta^4. */
    public static Structure fibonacci() {
        int[][][] N=new int[2][2][2]; N[0][0][0]=N[0][1][1]=N[1][0][1]=N[1][1][0]=N[1][1][1]=1; Structure shape=new Structure(N,null,null,null);
        NumberFieldElement.Field K=new NumberFieldElement.Field(cyclotomic(5)); NumberFieldElement z=K.generator(),phi=z.pow(2).add(z.pow(3)).negate(),ip=phi.inverse();
        Map<Long,NumberFieldElement> F=ones(shape,K); F.put(shape.key(1,1,1,1,0,0),ip); F.put(shape.key(1,1,1,1,0,1),K.constant(Rational.ONE)); F.put(shape.key(1,1,1,1,1,0),ip); F.put(shape.key(1,1,1,1,1,1),ip.negate());
        Map<Long,NumberFieldElement> R=new HashMap<>(); for(int a=0;a<2;a++) for(int b=0;b<2;b++) for(int c=0;c<2;c++) if(N[a][b][c]==1) R.put(shape.key(a,b,c),K.constant(Rational.ONE));
        R.put(shape.key(1,1,0),z.pow(3)); R.put(shape.key(1,1,1),z.pow(4).negate());
        return new Structure(N,K,F,R);
    }
    /** Ising category (1, sigma, psi) over Q(zeta_16). */
    public static Structure ising() {
        int[][][] N=new int[3][3][3]; for(int a=0;a<3;a++) { N[0][a][a]=1; N[a][0][a]=1; } N[1][1][0]=N[1][1][2]=1; N[1][2][1]=N[2][1][1]=1; N[2][2][0]=1; Structure shape=new Structure(N,null,null,null);
        NumberFieldElement.Field K=new NumberFieldElement.Field(cyclotomic(16)); NumberFieldElement z=K.generator(),s2=z.pow(2).subtract(z.pow(6)),is2=s2.inverse(),one=K.constant(Rational.ONE);
        Map<Long,NumberFieldElement> F=ones(shape,K); F.put(shape.key(1,1,1,1,0,0),is2); F.put(shape.key(1,1,1,1,0,2),is2); F.put(shape.key(1,1,1,1,2,0),is2); F.put(shape.key(1,1,1,1,2,2),is2.negate());
        F.put(shape.key(1,2,1,2,1,1),one.negate()); F.put(shape.key(2,1,2,1,1,1),one.negate());
        Map<Long,NumberFieldElement> R=new HashMap<>(); for(int a=0;a<3;a++) for(int b=0;b<3;b++) for(int c=0;c<3;c++) if(N[a][b][c]==1) R.put(shape.key(a,b,c),one);
        R.put(shape.key(1,1,0),z.pow(15)); R.put(shape.key(1,1,2),z.pow(3)); R.put(shape.key(1,2,1),z.pow(4).negate()); R.put(shape.key(2,1,1),z.pow(4).negate()); R.put(shape.key(2,2,0),one.negate());
        return new Structure(N,K,F,R);
    }
    /** Tambara-Yamagami TY(Z_n, chi(a,b)=zeta_n^{ab}, tau=sign/sqrt(n)) over the compositum Q(zeta_n, sqrt n). */
    public static Structure tambaraYamagami(int n,int sign) {
        if(n<1||n+1>MAX_RANK) throw MathFailure.undefined("TY group order 1.."+(MAX_RANK-1)); if(sign!=1&&sign!=-1) throw MathFailure.undefined("tau sign must be +1 or -1");
        int r=n+1,s=n; int[][][] N=new int[r][r][r]; for(int a=0;a<n;a++) for(int b=0;b<n;b++) N[a][b][(a+b)%n]=1; for(int a=0;a<n;a++) { N[a][s][s]=1; N[s][a][s]=1; N[s][s][a]=1; }
        Structure shape=new Structure(N,null,null,null);
        java.math.BigInteger rt=java.math.BigInteger.valueOf(n).sqrt(); NumberFieldElement zeta,root;
        NumberFieldElement.Field cyc=new NumberFieldElement.Field(cyclotomic(n));
        if(rt.multiply(rt).intValue()==n) { zeta=cyc.generator(); root=cyc.constant(Rational.of(rt)); }
        else { NumberFieldElement[] c=NumberFieldElement.compositum(cyc,new NumberFieldElement.Field(new Polynomial(Rational.of(-n),Rational.ZERO,Rational.ONE))); zeta=c[0]; root=c[1]; }
        NumberFieldElement.Field K=zeta.field(); NumberFieldElement tau=root.inverse().scale(Rational.of(sign));
        Map<Long,NumberFieldElement> F=ones(shape,K);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) { NumberFieldElement chi=zeta.pow(Math.floorMod(a*b,n)); if(a!=0&&b!=0) { F.put(shape.key(a,s,b,s,s,s),chi); F.put(shape.key(s,a,s,b,s,s),chi); } F.put(shape.key(s,s,s,s,a,b),tau.multiply(chi.inverse())); }
        return new Structure(N,K,F,null);
    }
    /** Encode symbols (F: arity 6, R/gauge: arity 3) as a tensor [r]^arity x [K:Q]. */
    public static RationalTensor symbolsToTensor(Structure s,Map<Long,NumberFieldElement> m,int arity) {
        if(m==null) throw MathFailure.undefined("No symbols of this kind"); int r=s.r,k=s.field.degree(); long total=1; for(int i=0;i<arity;i++) total*=r; if(total*k>RationalTensor.MAX_ENTRIES) throw MathFailure.undefined("Symbol tensor too large");
        int[] shape=new int[arity+1]; Arrays.fill(shape,r); shape[arity]=k; Rational[] e=new Rational[(int)(total*k)]; Arrays.fill(e,Rational.ZERO);
        for(long flat=0;flat<total;flat++) { int[] idx=new int[arity]; long x=flat; for(int i=arity-1;i>=0;i--) { idx[i]=(int)(x%r); x/=r; } NumberFieldElement v=m.get(s.key(idx)); if(v==null) continue; for(int j=0;j<k;j++) e[(int)(flat*k+j)]=v.coordinates().get(j); }
        return new RationalTensor(shape,e);
    }
    public static RationalTensor fusionToTensor(Structure s) { int r=s.r; Rational[] e=new Rational[r*r*r]; for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) e[(a*r+b)*r+c]=Rational.of(s.n[a][b][c]); return new RationalTensor(new int[]{r,r,r},e); }
    /** Decode a fusion tensor [r,r,r]. */
    public static int[][][] fusionFromTensor(RationalTensor t) { List<Integer> sh=t.shape(); if(sh.size()!=3||!sh.get(0).equals(sh.get(1))||!sh.get(0).equals(sh.get(2))) throw MathFailure.undefined("Fusion rules need an [r,r,r] tensor"); int r=sh.get(0); int[][][] n=new int[r][r][r];
        for(int a=0;a<r;a++) for(int b=0;b<r;b++) for(int c=0;c<r;c++) { Rational v=t.get(a,b,c); if(!v.denominator().equals(java.math.BigInteger.ONE)||v.signum()<0||v.compareTo(Rational.ONE)>0) throw MathFailure.undefined("Fusion multiplicities must be 0 or 1"); n[a][b][c]=v.numerator().intValue(); } return n; }
    /** Decode symbols from a tensor whose last axis holds power-basis coordinates in K. */
    public static Map<Long,NumberFieldElement> symbolsFromTensor(Structure shape,NumberFieldElement.Field k,RationalTensor t,int arity) {
        List<Integer> sh=t.shape(); if(sh.size()!=arity+1||sh.get(arity)!=k.degree()) throw MathFailure.undefined("Symbol tensor must have shape [r]^"+arity+" x [K:Q]"); for(int i=0;i<arity;i++) if(sh.get(i)!=shape.r) throw MathFailure.undefined("Symbol tensor label axis must have length r");
        Map<Long,NumberFieldElement> m=new HashMap<>(); int[] idx=new int[arity+1]; long total=1; for(int i=0;i<arity;i++) total*=shape.r;
        for(long flat=0;flat<total;flat++) { long x=flat; for(int i=arity-1;i>=0;i--) { idx[i]=(int)(x%shape.r); x/=shape.r; } Rational[] c=new Rational[k.degree()]; boolean nz=false;
            for(int j=0;j<k.degree();j++) { idx[arity]=j; c[j]=t.get(idx); nz|=c[j].signum()!=0; } if(nz) m.put(shape.key(Arrays.copyOf(idx,arity)),k.of(c)); }
        return m;
    }
}
