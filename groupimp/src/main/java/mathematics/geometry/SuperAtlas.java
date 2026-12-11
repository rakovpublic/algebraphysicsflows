package mathematics.geometry;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;

/**
 * C4 supermanifold atlas with nonlinear transitions: charts R^{p|q} glued by superfunction coordinate changes
 * (even images may carry nilpotent parts), exact Jacobian supermatrices and Berezinians
 * Ber [[A,B],[C,D]] = det(A - B D^{-1} C) det(D)^{-1} over the Grassmann algebra (left-derivative Jacobian d_{x_i} y_j), inverse/cocycle checks,
 * multiplicativity of the Berezinian along cocycles, and the structure sheaf on the finite cover: restriction maps
 * (pullback), gluing of compatible local sections and detection of non-gluable data.
 */
public final class SuperAtlas implements java.io.Serializable {
    public static final class Transition implements java.io.Serializable { public final int from,to; final List<GrassmannFunction> even,odd; final RationalVector sample;
        public Transition(int from,int to,List<GrassmannFunction> even,List<GrassmannFunction> odd,RationalVector sample) { this.from=from; this.to=to; this.even=Collections.unmodifiableList(new ArrayList<>(even)); this.odd=Collections.unmodifiableList(new ArrayList<>(odd)); this.sample=sample; }
        public List<GrassmannFunction> even() { return even; } public List<GrassmannFunction> odd() { return odd; } }
    final String name; final int p,q,charts; final List<Transition> transitions;
    public SuperAtlas(String name,int p,int q,int charts,List<Transition> ts) { this.name=name; this.p=p; this.q=q; this.charts=charts; transitions=Collections.unmodifiableList(new ArrayList<>(ts));
        for(Transition t:ts) { if(t.even.size()!=p||t.odd.size()!=q) throw MathFailure.invalid("Transition arity"); for(GrassmannFunction g:t.even) if(g.parity()!=0) throw MathFailure.invalid("Even coordinate image must be even"); for(GrassmannFunction g:t.odd) if(g.parity()!=1) throw MathFailure.invalid("Odd coordinate image must be odd"); } }
    public String name() { return name; }
    public int evenDimension() { return p; } public int oddDimension() { return q; }
    public List<Transition> transitions() { return transitions; }
    public Transition transition(int a,int b) { for(Transition t:transitions) if(t.from==a&&t.to==b) return t; return null; }
    List<GrassmannFunction> identityImages(boolean even) { List<GrassmannFunction> l=new ArrayList<>(); if(even) for(int i=0;i<p;i++) l.add(GrassmannFunction.even(p,q,i)); else for(int j=0;j<q;j++) l.add(GrassmannFunction.odd(p,q,j)); return l; }
    /** Compose coordinate changes: (b o a) images. */
    static List<List<GrassmannFunction>> compose(Transition a,Transition b) { List<GrassmannFunction> e=new ArrayList<>(),o=new ArrayList<>(); for(GrassmannFunction g:b.even) e.add(g.compose(a.even,a.odd)); for(GrassmannFunction g:b.odd) o.add(g.compose(a.even,a.odd)); return Arrays.asList(e,o); }
    public boolean inverseTransitions() { for(Transition t:transitions) { Transition b=transition(t.to,t.from); if(b==null) continue; List<List<GrassmannFunction>> c=compose(t,b); if(!c.get(0).equals(identityImages(true))||!c.get(1).equals(identityImages(false))) return false; } return true; }
    public List<String> cocycleFailures() { List<String> out=new ArrayList<>(); for(Transition a:transitions) for(Transition b:transitions) { if(a.to!=b.from||a.from==b.to) continue; Transition c=transition(a.from,b.to); if(c==null) continue; List<List<GrassmannFunction>> x=compose(a,b); if(!x.get(0).equals(c.even)||!x.get(1).equals(c.odd)) out.add(a.from+"->"+a.to+"->"+b.to); } return out; }
    /** Berezinian of the Jacobian supermatrix of a transition (as a superfunction in from-coordinates). */
    public GrassmannFunction berezinian(Transition t) { return berezinian(t.even,t.odd); }
    public static GrassmannFunction berezinian(List<GrassmannFunction> even,List<GrassmannFunction> odd) {
        int p=even.size(),q=odd.size(); int P=even.get(0).p,Q=even.get(0).q; if(P!=p||Q!=q) throw MathFailure.invalid("Square Jacobian expected");
        // Left odd derivatives: the chain rule holds for M_{ij} = d_{x_i} y_j (rows = source coordinates, columns =
        // images), i.e. J(u o t) = M_t M_u(t).  Blocks: A = d_z w, B = d_z eta (even rows, odd columns),
        // C = d_theta w (odd rows, even columns), D = d_theta eta.  Ber M = det(A - B D^{-1} C) det(D)^{-1}.
        GrassmannFunction[][] A=new GrassmannFunction[p][p],B=new GrassmannFunction[p][q],C=new GrassmannFunction[q][p],D=new GrassmannFunction[q][q];
        for(int i=0;i<p;i++) { for(int j=0;j<p;j++) A[i][j]=even.get(j).partialEven(i); for(int j=0;j<q;j++) B[i][j]=odd.get(j).partialEven(i); }
        for(int i=0;i<q;i++) { for(int j=0;j<p;j++) C[i][j]=even.get(j).partialOdd(i); for(int j=0;j<q;j++) D[i][j]=odd.get(j).partialOdd(i); }
        GrassmannFunction[][] Di=inv(D); GrassmannFunction[][] S=new GrassmannFunction[p][p]; for(int i=0;i<p;i++) for(int j=0;j<p;j++) { GrassmannFunction s=A[i][j]; for(int k=0;k<q;k++) for(int l=0;l<q;l++) s=s.subtract(B[i][k].multiply(Di[k][l]).multiply(C[l][j])); S[i][j]=s; }
        return det(S).multiply(det(D).inverse()); }
    static GrassmannFunction det(GrassmannFunction[][] m) { int n=m.length; if(n==0) throw MathFailure.undefined("empty"); if(n==1) return m[0][0]; GrassmannFunction s=m[0][0].subtract(m[0][0]); for(int j=0;j<n;j++) { GrassmannFunction[][] mi=new GrassmannFunction[n-1][n-1]; for(int i=1;i<n;i++) for(int k=0,c=0;k<n;k++) if(k!=j) mi[i-1][c++]=m[i][k]; GrassmannFunction t=m[0][j].multiply(det(mi)); s=j%2==0?s.add(t):s.subtract(t); } return s; }
    static GrassmannFunction[][] inv(GrassmannFunction[][] m) { int n=m.length; GrassmannFunction d=det(m).inverse(); GrassmannFunction[][] r=new GrassmannFunction[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { if(n==1) { r[0][0]=d; continue; } GrassmannFunction[][] mi=new GrassmannFunction[n-1][n-1]; for(int a=0,ra=0;a<n;a++) { if(a==j) continue; for(int b=0,cb=0;b<n;b++) if(b!=i) mi[ra][cb++]=m[a][b]; ra++; } GrassmannFunction c=det(mi).multiply(d); r[i][j]=(i+j)%2==0?c:c.negate(); } return r; }
    /** Ber(J_jk o phi_ij) Ber(J_ij) = Ber(J_ik) on every triple. */
    public List<String> berezinianCocycleFailures() { List<String> out=new ArrayList<>(); for(Transition a:transitions) for(Transition b:transitions) { if(a.to!=b.from) continue; GrassmannFunction lhs=berezinian(b).compose(a.even,a.odd).multiply(berezinian(a));
            if(a.from==b.to) { GrassmannFunction one=GrassmannFunction.of(q,RationalFunction.constant(p,Rational.ONE)); if(!lhs.equals(one)) out.add(a.from+"->"+a.to+"->"+b.to+" (inverse)"); continue; }
            Transition c=transition(a.from,b.to); if(c==null) continue; if(!lhs.equals(berezinian(c))) out.add(a.from+"->"+a.to+"->"+b.to); } return out; }
    // ------------------------------------------------------------------ structure sheaf
    /** Restriction of a section on chart 'to' to the overlap, in from-coordinates (pullback). */
    public GrassmannFunction restrict(Transition t,GrassmannFunction sectionOnTo) { return sectionOnTo.compose(t.even,t.odd); }
    /** Local sections glue iff s_from = s_to o phi on every overlap; returns the failing overlaps. */
    public List<String> gluingFailures(List<GrassmannFunction> sections) { if(sections.size()!=charts) throw MathFailure.invalid("One section per chart"); List<String> out=new ArrayList<>(); for(Transition t:transitions) if(!restrict(t,sections.get(t.to)).equals(sections.get(t.from))) out.add(t.from+"->"+t.to); return out; }
    // ------------------------------------------------------------------ examples
    /** P^{1|1}: z <-> w = 1/z, theta <-> eta = theta/z. */
    public static SuperAtlas projectiveLine11() { RationalFunction z=RationalFunction.variable(1,0); RationalFunction zi=z.inverse(); RationalVector s=new RationalVector(new Rational[]{Rational.of(2)});
        Transition t=new Transition(0,1,Collections.singletonList(GrassmannFunction.of(1,zi)),Collections.singletonList(GrassmannFunction.odd(1,1,0).scale(zi)),s);
        Transition b=new Transition(1,0,Collections.singletonList(GrassmannFunction.of(1,zi)),Collections.singletonList(GrassmannFunction.odd(1,1,0).scale(zi)),s);
        return new SuperAtlas("P^{1|1}",1,1,2,Arrays.asList(t,b)); }
    /** P^{1|2} with nonlinear even transition w = 1/z + theta1 theta2 / z^2, eta_i = theta_i / z (and its exact inverse). */
    public static SuperAtlas projectiveLine12(boolean breakInverse) { RationalFunction z=RationalFunction.variable(1,0),zi=z.inverse(),zi2=zi.multiply(zi); RationalVector s=new RationalVector(new Rational[]{Rational.of(2)});
        GrassmannFunction t12=GrassmannFunction.odd(1,2,0).multiply(GrassmannFunction.odd(1,2,1));
        GrassmannFunction w=GrassmannFunction.of(2,zi).add(t12.scale(zi2)); List<GrassmannFunction> eta=Arrays.asList(GrassmannFunction.odd(1,2,0).scale(zi),GrassmannFunction.odd(1,2,1).scale(zi));
        // inverse: 1/z = w - eta1 eta2, so z = 1/w + eta1 eta2 / w^2 and theta_i = z eta_i = eta_i / w (same shape)
        GrassmannFunction winv=GrassmannFunction.of(2,zi).add(t12.scale(zi2).scale(Rational.of(breakInverse?-1:1)));
        Transition a=new Transition(0,1,Collections.singletonList(w),eta,s),b=new Transition(1,0,Collections.singletonList(winv),eta,s);
        return new SuperAtlas("P^{1|2} (nonlinear)",1,2,2,Arrays.asList(a,b)); }
}
