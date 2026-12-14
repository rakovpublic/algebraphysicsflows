package mathematics.structures;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * B4/C2 foundation: finite crystallographic root systems of types A-G (rank<=8) from their simple-root Gram matrices.
 * Positive roots by root strings, Weyl group orders by orbit-stabiliser recursion over parabolic subgroups, Weyl dimension
 * formula, Freudenthal dominant multiplicities, tensor-product decomposition through characters, Chevalley-generator
 * realisations (classical types) and Drinfeld-Jimbo quantum Serre presentations of U_q(n+).
 * Labels: lambda_i = <lambda, alpha_i^vee>; Cartan matrix A[i][j] = <alpha_j, alpha_i^vee> = 2 B_ij / B_ii.
 */
public final class RootSystem implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_RANK=8, MAX_ORBIT=100000, MAX_WEIGHTS=20000;
    private final String type; private final int rank; private final Rational[][] gram; private final int[][] cartan; private final List<int[]> positive;

    public RootSystem(String type,int rank) {
        this.type=type.toUpperCase(Locale.ROOT); this.rank=rank;
        if(rank<1||rank>MAX_RANK) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Root systems of rank 1..8 are supported");
        gram=gram(this.type,rank); cartan=new int[rank][rank];
        for(int i=0;i<rank;i++) for(int j=0;j<rank;j++) { Rational a=gram[i][j].multiply(Rational.of(2)).divide(gram[i][i]); if(!a.denominator().equals(BigInteger.ONE)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Non-integral Cartan entry"); cartan[i][j]=a.numerator().intValueExact(); }
        positive=positiveRoots();
    }
    public static RootSystem fromCartan(int[][] a) { throw MathFailure.undefined("Use a named type"); }
    static Rational[][] gram(String t,int n) {
        Rational[][] b=new Rational[n][n]; for(Rational[] r:b) Arrays.fill(r,Rational.ZERO); Rational two=Rational.of(2),m1=Rational.of(-1);
        switch(t) {
            case "A": for(int i=0;i<n;i++) { b[i][i]=two; if(i+1<n) { b[i][i+1]=m1; b[i+1][i]=m1; } } break;
            case "B": if(n<2) throw MathFailure.undefined("B_n needs n>=2"); for(int i=0;i<n;i++) { b[i][i]=i==n-1?Rational.ONE:two; if(i+1<n) { b[i][i+1]=m1; b[i+1][i]=m1; } } break;
            case "C": if(n<2) throw MathFailure.undefined("C_n needs n>=2"); for(int i=0;i<n;i++) { b[i][i]=i==n-1?two:Rational.ONE; if(i+1<n) { Rational x=i+1==n-1?m1:Rational.of(-1,2); b[i][i+1]=x; b[i+1][i]=x; } } break;
            case "D": if(n<3) throw MathFailure.undefined("D_n needs n>=3"); for(int i=0;i<n;i++) b[i][i]=two; for(int i=0;i+1<n-1;i++) { b[i][i+1]=m1; b[i+1][i]=m1; } b[n-3][n-1]=m1; b[n-1][n-3]=m1; break;
            case "E": if(n<6||n>8) throw MathFailure.undefined("E_n needs n=6,7,8"); for(int i=0;i<n;i++) b[i][i]=two; // Bourbaki: 1-3-4-5-6-7-8, 2-4
                int[][] e={{0,2},{2,3},{3,4},{4,5},{5,6},{6,7},{1,3}}; for(int[] x:e) if(x[0]<n&&x[1]<n) { b[x[0]][x[1]]=m1; b[x[1]][x[0]]=m1; } break;
            case "F": if(n!=4) throw MathFailure.undefined("F_4 only"); b[0][0]=two; b[1][1]=two; b[2][2]=Rational.ONE; b[3][3]=Rational.ONE; b[0][1]=b[1][0]=m1; b[1][2]=b[2][1]=m1; b[2][3]=b[3][2]=Rational.of(-1,2); break;
            case "G": if(n!=2) throw MathFailure.undefined("G_2 only"); b[0][0]=two; b[1][1]=Rational.of(6); b[0][1]=b[1][0]=Rational.of(-3); break;
            default: throw MathFailure.undefined("Unknown Cartan type "+t);
        }
        return b;
    }
    public String type() { return type; }
    public int rank() { return rank; }
    public int[][] cartanMatrix() { int[][] c=new int[rank][]; for(int i=0;i<rank;i++) c[i]=cartan[i].clone(); return c; }
    public RationalMatrix gramMatrix() { return new RationalMatrix(gram); }
    /** Positive roots as simple-root coordinates. */
    public List<int[]> positive() { List<int[]> o=new ArrayList<>(); for(int[] r:positive) o.add(r.clone()); return o; }
    public int dimensionOfLieAlgebra() { return rank+2*positive.size(); }
    int pairing(int[] beta,int i) { int s=0; for(int j=0;j<rank;j++) s+=beta[j]*cartan[i][j]; return s; }
    private List<int[]> positiveRoots() {
        List<int[]> roots=new ArrayList<>(); Set<List<Integer>> seen=new HashSet<>();
        for(int i=0;i<rank;i++) { int[] r=new int[rank]; r[i]=1; roots.add(r); seen.add(key(r)); }
        for(int idx=0;idx<roots.size();idx++) { int[] beta=roots.get(idx);
            for(int i=0;i<rank;i++) { int p=0; int[] down=beta.clone(); while(true) { down[i]--; if(down[i]<0||!seen.contains(key(down))) break; p++; }
                int q=p-pairing(beta,i); if(q>0) { int[] up=beta.clone(); up[i]++; if(seen.add(key(up))) roots.add(up); } }
            if(roots.size()>200) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Root enumeration exceeded 200 positive roots"); }
        roots.sort(Comparator.comparingInt(RootSystem::height)); return roots;
    }
    static int height(int[] r) { int h=0; for(int x:r) h+=x; return h; }
    static List<Integer> key(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
    public int[] highestRoot() { return positive.get(positive.size()-1).clone(); }
    /** Dynkin labels of a root (in simple-root coordinates). */
    public int[] labelsOfRoot(int[] beta) { int[] l=new int[rank]; for(int i=0;i<rank;i++) l[i]=pairing(beta,i); return l; }

    // ---------- Weyl group ----------
    int[] reflect(int[] lambda,int j) { int[] mu=lambda.clone(); for(int i=0;i<rank;i++) mu[i]-=lambda[j]*cartan[i][j]; return mu; }
    public Set<List<Integer>> orbit(int[] lambda,List<Integer> nodes) {
        Set<List<Integer>> seen=new HashSet<>(); Deque<int[]> work=new ArrayDeque<>(); seen.add(key(lambda)); work.add(lambda);
        while(!work.isEmpty()) { int[] x=work.poll(); for(int j:nodes) { int[] y=reflect(x,j); if(seen.add(key(y))) { if(seen.size()>MAX_ORBIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Weyl orbit exceeds "+MAX_ORBIT); work.add(y); } } }
        return seen;
    }
    /** |W| by |W| = |W.omega_k| |W_omega_k| recursively on parabolic subdiagrams (choosing the node with the smallest orbit that fits the budget). */
    public BigInteger weylGroupOrder() { List<Integer> all=new ArrayList<>(); for(int i=0;i<rank;i++) all.add(i); return weylOrder(all); }
    BigInteger weylOrder(List<Integer> nodes) {
        if(nodes.isEmpty()) return BigInteger.ONE;
        // split into connected components
        List<List<Integer>> comps=components(nodes); if(comps.size()>1) { BigInteger r=BigInteger.ONE; for(List<Integer> c:comps) r=r.multiply(weylOrder(c)); return r; }
        BigInteger best=null; for(int k:nodes) { int[] w=new int[rank]; w[k]=1; Set<List<Integer>> o;
            try { o=orbit(w,nodes); } catch(MathFailure e) { continue; }
            List<Integer> rest=new ArrayList<>(nodes); rest.remove((Integer)k); BigInteger v=BigInteger.valueOf(o.size()).multiply(weylOrder(rest)); if(best!=null&&!best.equals(v)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Inconsistent Weyl order recursion"); best=v; break; }
        if(best==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No fundamental-weight orbit within budget");
        return best;
    }
    List<List<Integer>> components(List<Integer> nodes) {
        List<List<Integer>> out=new ArrayList<>(); Set<Integer> left=new LinkedHashSet<>(nodes);
        while(!left.isEmpty()) { Integer s=left.iterator().next(); List<Integer> c=new ArrayList<>(); Deque<Integer> q=new ArrayDeque<>(); q.add(s); left.remove(s);
            while(!q.isEmpty()) { int x=q.poll(); c.add(x); for(Iterator<Integer> it=left.iterator();it.hasNext();) { int y=it.next(); if(cartan[x][y]!=0) { it.remove(); q.add(y); } } }
            Collections.sort(c); out.add(c); }
        return out;
    }

    // ---------- weights and representations ----------
    /** (lambda, mu) for weights given by Dynkin labels: lambda = sum x_j alpha_j with x = A^{-1}-type solve. */
    Rational[] rootCoordinates(int[] labels) { Rational[][] a=new Rational[rank][rank]; for(int i=0;i<rank;i++) for(int j=0;j<rank;j++) a[i][j]=Rational.of(cartan[i][j]);
        Rational[] l=new Rational[rank]; for(int i=0;i<rank;i++) l[i]=Rational.of(labels[i]); RationalVector x=new RationalMatrix(a).inverse().multiply(new RationalVector(l)); Rational[] o=new Rational[rank]; for(int i=0;i<rank;i++) o[i]=x.get(i); return o; }
    public Rational inner(int[] lambda,int[] mu) { Rational[] x=rootCoordinates(lambda),y=rootCoordinates(mu); Rational s=Rational.ZERO; for(int i=0;i<rank;i++) for(int j=0;j<rank;j++) s=s.add(x[i].multiply(gram[i][j]).multiply(y[j])); return s; }
    /** Weyl dimension formula prod_{alpha>0} (lambda+rho, alpha^vee)/(rho, alpha^vee). */
    public BigInteger weylDimension(int[] lambda) {
        dominant(lambda); Rational d=Rational.ONE;
        for(int[] a:positive) { Rational num=Rational.ZERO,den=Rational.ZERO; for(int j=0;j<rank;j++) { Rational w=gram[j][j].multiply(Rational.of(a[j])); num=num.add(w.multiply(Rational.of(lambda[j]+1))); den=den.add(w); } d=d.multiply(num).divide(den); }
        if(!d.denominator().equals(BigInteger.ONE)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Weyl dimension not integral"); return d.numerator();
    }
    void dominant(int[] lambda) { if(lambda.length!=rank) throw MathFailure.invalid("Weight needs "+rank+" Dynkin labels"); for(int x:lambda) if(x<0) throw MathFailure.undefined("Highest weight must be dominant"); }
    static int[] add(int[] a,int[] b,int s) { int[] c=a.clone(); for(int i=0;i<c.length;i++) c[i]+=s*b[i]; return c; }
    int[] rootLabels(int[] beta) { return labelsOfRoot(beta); }
    int[] toDominant(int[] mu) { int[] x=mu.clone(); boolean changed=true; while(changed) { changed=false; for(int i=0;i<rank;i++) if(x[i]<0) { x=reflect(x,i); changed=true; } } return x; }
    /** Dominant weight multiplicities of V(lambda) by Freudenthal's formula; keys are Dynkin labels. */
    public Map<List<Integer>,Integer> dominantMultiplicities(int[] lambda) {
        dominant(lambda); int[] rho=new int[rank]; Arrays.fill(rho,1);
        // dominant weights below lambda: closure of lambda under mu -> mu - alpha (alpha>0) staying dominant (covers of the dominance order, Stembridge)
        List<int[]> doms=new ArrayList<>(); List<int[]> rootsBelow=new ArrayList<>(); Deque<int[]> q=new ArrayDeque<>(); Set<List<Integer>> seen=new HashSet<>();
        q.add(lambda.clone()); seen.add(key(lambda));
        while(!q.isEmpty()) { int[] mu=q.poll(); doms.add(mu); Rational[] x=rootCoordinates(lambda),y=rootCoordinates(mu); int[] n=new int[rank]; for(int i=0;i<rank;i++) n[i]=x[i].subtract(y[i]).numerator().intValueExact(); rootsBelow.add(n);
            for(int[] al:positive) { int[] nu=add(mu,labelsOfRoot(al),-1); boolean dom=true; for(int v:nu) if(v<0) dom=false;
                if(dom&&seen.add(key(nu))) { if(seen.size()>MAX_WEIGHTS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Weight enumeration exceeds "+MAX_WEIGHTS); q.add(nu); } } }
        // process in increasing depth
        List<Integer> order=new ArrayList<>(); for(int i=0;i<doms.size();i++) order.add(i); order.sort(Comparator.comparingInt(i->height(rootsBelow.get(i))));
        Map<List<Integer>,Integer> mult=new LinkedHashMap<>(); Rational top=inner(add(lambda,rho,1),add(lambda,rho,1));
        for(int idx:order) { int[] mu=doms.get(idx); if(Arrays.equals(mu,lambda)) { mult.put(key(mu),1); continue; }
            Rational denom=top.subtract(inner(add(mu,rho,1),add(mu,rho,1))); if(denom.signum()<=0) { mult.put(key(mu),0); continue; }
            Rational s=Rational.ZERO;
            for(int[] a:positive) { int[] al=labelsOfRoot(a); for(int k=1;;k++) { int[] nu=add(mu,al,k); int[] d=toDominant(nu); Integer m=mult.get(key(d)); if(!withinModule(d,lambda)) break; if(m==null) m=0; if(m!=0) s=s.add(Rational.of(m).multiply(inner(nu,al))); } }
            Rational r=s.multiply(Rational.of(2)).divide(denom); if(!r.denominator().equals(BigInteger.ONE)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Freudenthal multiplicity not integral");
            mult.put(key(mu),r.numerator().intValueExact()); }
        mult.values().removeIf(v->v==0); Map<List<Integer>,Integer> clean=new LinkedHashMap<>(); for(Map.Entry<List<Integer>,Integer> e:mult.entrySet()) if(e.getValue()>0) clean.put(e.getKey(),e.getValue()); return clean;
    }
    int heightBound(int[] lambda) { Rational[] x=rootCoordinates(lambda); Rational s=Rational.ZERO; for(Rational v:x) s=s.add(v); return s.numerator().divide(s.denominator()).intValue()+1; }
    /** Dominant nu lies in the weight set of V(lambda) iff lambda - nu is a nonnegative integral combination of simple roots. */
    boolean withinModule(int[] nu,int[] lambda) { Rational[] x=rootCoordinates(lambda),y=rootCoordinates(nu); for(int i=0;i<rank;i++) { Rational d=x[i].subtract(y[i]); if(d.signum()<0||!d.denominator().equals(BigInteger.ONE)) return false; } return true; }
    /** Full character: all weights with multiplicities (Weyl orbits of dominant weights). */
    public Map<List<Integer>,Integer> character(int[] lambda) {
        Map<List<Integer>,Integer> out=new HashMap<>(); List<Integer> all=new ArrayList<>(); for(int i=0;i<rank;i++) all.add(i);
        for(Map.Entry<List<Integer>,Integer> e:dominantMultiplicities(lambda).entrySet()) { int[] mu=new int[rank]; for(int i=0;i<rank;i++) mu[i]=e.getKey().get(i);
            for(List<Integer> w:orbit(mu,all)) { out.merge(w,e.getValue(),Integer::sum); if(out.size()>MAX_WEIGHTS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Character exceeds "+MAX_WEIGHTS+" weights"); } }
        return out;
    }
    /** Highest weights (with multiplicity) of V(lambda) tensor V(mu), by repeatedly removing the character of the highest remaining weight. */
    public Map<List<Integer>,Integer> tensorDecomposition(int[] lambda,int[] mu) {
        Map<List<Integer>,Integer> a=character(lambda),b=character(mu),prod=new HashMap<>();
        for(Map.Entry<List<Integer>,Integer> x:a.entrySet()) for(Map.Entry<List<Integer>,Integer> y:b.entrySet()) { List<Integer> s=new ArrayList<>(); for(int i=0;i<rank;i++) s.add(x.getKey().get(i)+y.getKey().get(i)); prod.merge(s,x.getValue()*y.getValue(),Integer::sum); }
        Map<List<Integer>,Integer> out=new TreeMap<>((u,v)->{ for(int i=0;i<u.size();i++) if(!u.get(i).equals(v.get(i))) return Integer.compare(u.get(i),v.get(i)); return 0; });
        while(true) { prod.values().removeIf(v->v==0); if(prod.isEmpty()) break;
            List<Integer> best=null; Rational bh=null; for(List<Integer> w:prod.keySet()) { boolean dom=true; for(int x:w) if(x<0) dom=false; if(!dom) continue; int[] wa=new int[rank]; for(int i=0;i<rank;i++) wa[i]=w.get(i); Rational h=Rational.ZERO; for(Rational r:rootCoordinates(wa)) h=h.add(r); if(best==null||h.compareTo(bh)>0) { best=w; bh=h; } }
            if(best==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Residual character has no dominant weight");
            int m=prod.get(best); if(m<0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Negative multiplicity in decomposition"); int[] hw=new int[rank]; for(int i=0;i<rank;i++) hw[i]=best.get(i);
            out.merge(best,m,Integer::sum); for(Map.Entry<List<Integer>,Integer> e:character(hw).entrySet()) prod.merge(e.getKey(),-m*e.getValue(),Integer::sum); }
        return out;
    }

    // ---------- Session 58 (T1408): weight-lattice and character algebra ----------
    /** Simple reflection s_j on Dynkin labels. */
    public int[] reflectWeight(int[] lambda,int j) { if(lambda.length!=rank||j<0||j>=rank) throw MathFailure.invalid("Weight must have "+rank+" labels and node 0.."+(rank-1)); return reflect(lambda,j); }
    /** [dominant conjugate labels..., length of the reducing word] by repeated reflection at a negative label (terminates: each step raises the weight). */
    public int[] dominantConjugate(int[] lambda) {
        if(lambda.length!=rank) throw MathFailure.invalid("Weight must have "+rank+" labels"); int[] x=lambda.clone(); int steps=0;
        while(true) { int j=-1; for(int i=0;i<rank;i++) if(x[i]<0) { j=i; break; } if(j<0) break; x=reflect(x,j); if(++steps>MAX_ORBIT) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Dominance reduction did not terminate"); }
        int[] out=Arrays.copyOf(x,rank+1); out[rank]=steps; return out;
    }
    /** Multiplicity of an arbitrary weight mu in V(lambda) (Weyl invariance + Freudenthal on the dominant conjugate). */
    public int weightMultiplicity(int[] lambda,int[] mu) { for(int v:lambda) if(v<0) throw MathFailure.invalid("Highest weight must be dominant"); int[] d=Arrays.copyOf(dominantConjugate(mu),rank); Integer m=dominantMultiplicities(lambda).get(key(d)); return m==null?0:m; }
    /** <lambda, beta^vee> = 2 (lambda, beta)/(beta, beta) for a root beta in simple-root coordinates (integral for every integral weight). */
    public Rational corootPairing(int[] lambda,int[] beta) { int[] bl=labelsOfRoot(beta); Rational bb=inner(bl,bl); if(bb.signum()==0) throw MathFailure.invalid("Zero root"); return inner(lambda,bl).multiply(Rational.of(2)).divide(bb); }
    /** [|P/Q| = det(Cartan), order of lambda + Q in P/Q, then the root coordinates of lambda times |P/Q| (integral)]. */
    public int[] congruence(int[] lambda) {
        Rational[][] a=new Rational[rank][rank]; for(int i=0;i<rank;i++) for(int j=0;j<rank;j++) a[i][j]=Rational.of(cartan[i][j]); int det=new RationalMatrix(a).determinant().numerator().intValueExact();
        Rational[] x=rootCoordinates(lambda); BigInteger l=BigInteger.ONE; for(Rational v:x) { BigInteger dd=v.denominator(); l=l.divide(l.gcd(dd)).multiply(dd); }
        int[] out=new int[rank+2]; out[0]=Math.abs(det); out[1]=l.intValueExact(); for(int i=0;i<rank;i++) out[2+i]=x[i].multiply(Rational.of(Math.abs(det))).numerator().intValueExact(); return out;
    }
    /** Product of two formal characters (weights in Dynkin labels). */
    public static Map<List<Integer>,Integer> characterProduct(Map<List<Integer>,Integer> a,Map<List<Integer>,Integer> b) {
        Map<List<Integer>,Integer> out=new HashMap<>(); for(Map.Entry<List<Integer>,Integer> x:a.entrySet()) for(Map.Entry<List<Integer>,Integer> y:b.entrySet()) { List<Integer> s=new ArrayList<>(); for(int i=0;i<x.getKey().size();i++) s.add(x.getKey().get(i)+y.getKey().get(i)); out.merge(s,x.getValue()*y.getValue(),Integer::sum); }
        out.values().removeIf(v->v==0); return out;
    }
    public static Map<List<Integer>,Integer> characterSum(Map<List<Integer>,Integer> a,Map<List<Integer>,Integer> b,int sign) { Map<List<Integer>,Integer> out=new HashMap<>(a); for(Map.Entry<List<Integer>,Integer> y:b.entrySet()) out.merge(y.getKey(),sign*y.getValue(),Integer::sum); out.values().removeIf(v->v==0); return out; }
    /**
     * Decomposition of a Weyl-invariant virtual character into irreducible characters (highest weight -> signed multiplicity), by peeling the highest
     * dominant weight; throws if the input is not Weyl invariant (a weight multiplicity differs from that of its dominant conjugate).
     */
    public Map<List<Integer>,Integer> decompose(Map<List<Integer>,Integer> ch) {
        Map<List<Integer>,Integer> prod=new HashMap<>(ch); prod.values().removeIf(v->v==0);
        for(Map.Entry<List<Integer>,Integer> e:prod.entrySet()) { int[] w=new int[rank]; for(int i=0;i<rank;i++) w[i]=e.getKey().get(i); List<Integer> d=key(Arrays.copyOf(dominantConjugate(w),rank)); if(!e.getValue().equals(prod.get(d))) throw MathFailure.undefined("Character is not Weyl invariant at weight "+e.getKey()); }
        Map<List<Integer>,Integer> out=new TreeMap<>((u,v)->{ for(int i=0;i<u.size();i++) if(!u.get(i).equals(v.get(i))) return Integer.compare(u.get(i),v.get(i)); return 0; });
        while(true) { prod.values().removeIf(v->v==0); if(prod.isEmpty()) break; List<Integer> best=null; Rational bh=null;
            for(List<Integer> w:prod.keySet()) { boolean dom=true; for(int x:w) if(x<0) dom=false; if(!dom) continue; int[] wa=new int[rank]; for(int i=0;i<rank;i++) wa[i]=w.get(i); Rational h=Rational.ZERO; for(Rational r:rootCoordinates(wa)) h=h.add(r); if(best==null||h.compareTo(bh)>0) { best=w; bh=h; } }
            if(best==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Residual character has no dominant weight");
            int m=prod.get(best); int[] hw=new int[rank]; for(int i=0;i<rank;i++) hw[i]=best.get(i); out.merge(best,m,Integer::sum); for(Map.Entry<List<Integer>,Integer> e:character(hw).entrySet()) prod.merge(e.getKey(),-m*e.getValue(),Integer::sum); }
        return out;
    }

    // ---------- Lie algebras and quantum groups ----------
    /** Chevalley generators e_i,f_i in the defining representation of the classical types A_n (sl(n+1)), B_n (so(2n+1)), C_n (sp(2n)), D_n (so(2n)) and G_2 (7-dim). Lie algebra = generated subalgebra (dimension<=16). */
    public LieSuperElement.Structure lieAlgebra() {
        List<RationalSuperMatrix> gens=new ArrayList<>(); int N; List<int[][]> e=new ArrayList<>(); // pairs (row,col,coef) for e_i
        switch(type) {
            case "A": N=rank+1; for(int i=0;i<rank;i++) e.add(new int[][]{{i,i+1,1}}); break;
            case "B": { int n=rank; N=2*n+1; // basis e_1..e_n, e_{-1}..e_{-n}, e_0 ; form pairs i<->n+i, 2n <-> 2n
                for(int i=0;i<n-1;i++) e.add(new int[][]{{i,i+1,1},{n+i+1,n+i,-1}}); e.add(new int[][]{{n-1,2*n,1},{2*n,2*n-1,-1}}); break; }
            case "C": { int n=rank; N=2*n; for(int i=0;i<n-1;i++) e.add(new int[][]{{i,i+1,1},{n+i+1,n+i,-1}}); e.add(new int[][]{{n-1,2*n-1,1}}); break; }
            case "D": { int n=rank; N=2*n; for(int i=0;i<n-1;i++) e.add(new int[][]{{i,i+1,1},{n+i+1,n+i,-1}}); e.add(new int[][]{{n-2,2*n-1,1},{n-1,2*n-2,-1}}); break; }
            default: throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Matrix realisations exist for classical types A-D only; exceptional Lie algebras are not realised (G2 would fit the dimension bound but has no implemented matrix model)");
        }
        if(dimensionOfLieAlgebra()>LieSuperElement.MAX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Lie algebra dimension "+dimensionOfLieAlgebra()+" exceeds 16");
        for(int[][] x:e) { Rational[][] m=new Rational[N][N],t=new Rational[N][N]; for(int i=0;i<N;i++) { Arrays.fill(m[i],Rational.ZERO); Arrays.fill(t[i],Rational.ZERO); }
            for(int[] c:x) { m[c[0]][c[1]]=Rational.of(c[2]); t[c[1]][c[0]]=Rational.of(c[2]); }
            gens.add(new RationalSuperMatrix(N,new RationalMatrix(m))); gens.add(new RationalSuperMatrix(N,new RationalMatrix(t))); }
        LieSuperElement.Structure g=LieSuperElement.Structure.generatedBySuperMatrices(gens);
        if(g.dimension()!=dimensionOfLieAlgebra()) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Generated algebra has dimension "+g.dimension()+", expected "+dimensionOfLieAlgebra());
        return g;
    }
    /** Gaussian integer [n]_v = (v^n - v^-n)/(v - v^-1) at rational v. */
    static Rational qInt(int n,Rational v) { Rational s=Rational.ZERO; for(int k=0;k<n;k++) s=s.add(v.pow(n-1-2*k)); return s; }
    static Rational qBinom(int n,int k,Rational v) { Rational num=Rational.ONE,den=Rational.ONE; for(int i=1;i<=k;i++) { num=num.multiply(qInt(n-k+i,v)); den=den.multiply(qInt(i,v)); } return num.divide(den); }
    /** Quantum Serre relations of U_v(n+) at a rational v (v=1: classical U(n+)); q_i = v^{d_i}, d_i = B_ii/2 (requires integral d_i, true for this normalisation except C_n, rescaled). */
    public List<Map<List<Integer>,Rational>> quantumSerreRelations(Rational v) {
        if(v.signum()==0) throw MathFailure.undefined("v must be nonzero");
        Rational minB=null; for(int i=0;i<rank;i++) if(minB==null||gram[i][i].compareTo(minB)<0) minB=gram[i][i];
        List<Map<List<Integer>,Rational>> rels=new ArrayList<>();
        for(int i=0;i<rank;i++) for(int j=0;j<rank;j++) { if(i==j) continue; int m=1-cartan[i][j];
            Rational di=gram[i][i].divide(minB); if(!di.denominator().equals(BigInteger.ONE)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Non-integral symmetriser");
            Rational vi=v.pow(di.numerator().intValueExact()); Map<List<Integer>,Rational> r=new HashMap<>();
            for(int k=0;k<=m;k++) { List<Integer> w=new ArrayList<>(); for(int t=0;t<m-k;t++) w.add(i); w.add(j); for(int t=0;t<k;t++) w.add(i);
                Rational c=qBinom(m,k,vi); if(k%2==1) c=c.negate(); r.merge(w,c,Rational::add); }
            rels.add(r); }
        return rels;
    }
    public NCQuotientElement.Presentation quantumBorel(Rational v) { return new NCQuotientElement.Presentation(rank,quantumSerreRelations(v)); }
    /** Kostant partition function generating coefficients: number of multisets of positive roots of total height n, n=0..d. */
    public List<Integer> kostantHeightSeries(int d) {
        long[] c=new long[d+1]; c[0]=1; for(int[] a:positive) { int h=height(a); for(int n=h;n<=d;n++) c[n]+=c[n-h]; }
        List<Integer> o=new ArrayList<>(); for(long x:c) o.add((int)x); return o;
    }
    @Override public boolean equals(Object o) { return o instanceof RootSystem&&type.equals(((RootSystem)o).type)&&rank==((RootSystem)o).rank; }
    @Override public int hashCode() { return Objects.hash(type,rank); }
    @Override public String toString() { return type+rank; }
}
