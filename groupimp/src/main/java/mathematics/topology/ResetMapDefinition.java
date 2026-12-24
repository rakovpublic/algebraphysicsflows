package mathematics.topology;

import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Immutable addressed polynomial reset over R with rational coefficients. A declaration, not a native law. */
public final class ResetMapDefinition implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Field { GEOMETRY, MATTER, WEYL, GAUGE, CONTENT, OTHER }
    public static final class Component implements Serializable {
        private static final long serialVersionUID=1L;
        public final String address; public final Field field;
        public Component(String address,Field field){this.address=DerivationIdentity.requireText(address);this.field=Objects.requireNonNull(field);}
        String canonical(){return text(address)+field.name();}
    }
    public static final class Term implements Serializable {
        private static final long serialVersionUID=1L;
        public final Rational coefficient; private final int[] powers;
        public Term(Rational coefficient,int... powers){
            this.coefficient=Objects.requireNonNull(coefficient);if(powers==null||powers.length<1||powers.length>12)throw new IllegalArgumentException("1..12 variables required");
            int degree=0;for(int p:powers){if(p<0||p>8)throw new IllegalArgumentException("nonnegative bounded powers required");degree+=p;}
            if(degree>8)throw new IllegalArgumentException("degree cap8");this.powers=powers.clone();
        }
        public int[] powers(){return powers.clone();}
    }
    /** Sparse coefficient table. Only evaluation, differentiation and supplied-identity checking; no equation solver. */
    public static final class Polynomial implements Serializable {
        private static final long serialVersionUID=1L;
        public final int variables; private final List<Term> terms;
        private Polynomial(int n,Collection<Term> input){
            if(n<1||n>12||input==null||input.size()>4096)throw new IllegalArgumentException("bounded exact polynomial required");variables=n;
            Comparator<List<Integer>> cmp=(a,b)->{for(int k=0;k<a.size();k++){int c=Integer.compare(a.get(k),b.get(k));if(c!=0)return c;}return 0;};
            Map<List<Integer>,Rational> table=new TreeMap<>(cmp);
            for(Term t:input){if(t==null||t.powers.length!=n)throw new IllegalArgumentException("term variable dimension mismatch");List<Integer> key=new ArrayList<>();for(int p:t.powers)key.add(p);table.put(key,table.getOrDefault(key,Rational.ZERO).add(t.coefficient));}
            List<Term> out=new ArrayList<>();for(Map.Entry<List<Integer>,Rational> e:table.entrySet())if(e.getValue().signum()!=0){int[] p=new int[n];for(int k=0;k<n;k++)p[k]=e.getKey().get(k);out.add(new Term(e.getValue(),p));}terms=Collections.unmodifiableList(out);
        }
        public static Polynomial of(int n,Term... terms){return new Polynomial(n,Arrays.asList(Objects.requireNonNull(terms).clone()));}
        public static Polynomial affine(Rational[] coefficients,Rational constant){
            Objects.requireNonNull(coefficients);List<Term> t=new ArrayList<>();int n=coefficients.length;t.add(new Term(constant,new int[n]));for(int k=0;k<n;k++){int[] p=new int[n];p[k]=1;t.add(new Term(coefficients[k],p));}return new Polynomial(n,t);
        }
        public List<Term> terms(){return terms;}
        public int degree(){int d=0;for(Term t:terms){int s=0;for(int p:t.powers)s+=p;d=Math.max(d,s);}return d;}
        public boolean isZero(){return terms.isEmpty();}
        public Polynomial add(Polynomial other){if(other==null||variables!=other.variables)throw new IllegalArgumentException("same coefficient domain required");List<Term> t=new ArrayList<>(terms);t.addAll(other.terms);return new Polynomial(variables,t);}
        public Polynomial scale(Rational q){List<Term> t=new ArrayList<>();for(Term a:terms)t.add(new Term(a.coefficient.multiply(q),a.powers));return new Polynomial(variables,t);}
        /** Bounded supplied-identity arithmetic only;not polynomial equation or ideal solving. */
        public Polynomial multiplyAffine(Rational[] coefficients,Rational constant){
            if(coefficients==null||coefficients.length!=variables||constant==null)throw new IllegalArgumentException("same affine coefficient domain required");int count=constant.signum()==0?0:1;for(Rational q:coefficients){Objects.requireNonNull(q);if(q.signum()!=0)count++;}if((long)terms.size()*count>4096)throw new IllegalArgumentException("affine product term cap4096");List<Term> out=new ArrayList<>();
            for(Term a:terms){if(constant.signum()!=0)out.add(new Term(a.coefficient.multiply(constant),a.powers));for(int k=0;k<variables;k++)if(coefficients[k].signum()!=0){int[] powers=a.powers.clone();powers[k]++;out.add(new Term(a.coefficient.multiply(coefficients[k]),powers));}}return new Polynomial(variables,out);
        }
        public Polynomial derivative(int j){if(j<0||j>=variables)throw new IllegalArgumentException("derivative coordinate");List<Term> t=new ArrayList<>();for(Term a:terms)if(a.powers[j]>0){int[] p=a.powers.clone();int v=p[j]--;t.add(new Term(a.coefficient.multiply(Rational.of(v)),p));}return new Polynomial(variables,t);}
        public Rational evaluate(Rational[] point){
            if(point==null||point.length!=variables)throw new IllegalArgumentException("full domain point required");for(Rational q:point)Objects.requireNonNull(q);Rational sum=Rational.ZERO;
            for(Term t:terms){Rational v=t.coefficient;for(int j=0;j<variables;j++)for(int k=0;k<t.powers[j];k++)v=v.multiply(point[j]);sum=sum.add(v);}return sum;
        }
        public String canonical(){StringBuilder s=new StringBuilder("Q["+variables+"]");for(Term t:terms)s.append(Arrays.toString(t.powers)).append('=').append(t.coefficient).append(';');return s.toString();}
    }
    private final List<Component> domain,codomain;
    private final List<Polynomial> outputs;
    public final String fibreAddress,locality,orientation;
    private final List<String> constraintDeclarations;
    public ResetMapDefinition(List<Component> domain,List<Component> codomain,List<Polynomial> outputs,String fibreAddress,String locality,String orientation,List<String> constraints){
        this.domain=components(domain);this.codomain=components(codomain);if(outputs==null||outputs.size()!=this.codomain.size())throw new IllegalArgumentException("one explicit map per codomain component required");
        List<Polynomial> out=new ArrayList<>();for(Polynomial p:outputs){if(p==null||p.variables!=this.domain.size()||p.terms.size()>256)throw new IllegalArgumentException("matching polynomial domain,at most256 terms/output required");out.add(p);}this.outputs=Collections.unmodifiableList(out);
        this.fibreAddress=DerivationIdentity.requireText(fibreAddress);this.locality=DerivationIdentity.requireText(locality);this.orientation=DerivationIdentity.requireText(orientation);List<String> c=new ArrayList<>();for(String x:Objects.requireNonNull(constraints))c.add(DerivationIdentity.requireText(x));constraintDeclarations=Collections.unmodifiableList(c);
    }
    private static List<Component> components(List<Component> x){if(x==null||x.size()<1||x.size()>12)throw new IllegalArgumentException("1..12 addressed components required");Set<String> names=new HashSet<>();for(Component c:x)if(c==null||!names.add(c.address))throw new IllegalArgumentException("unique field addresses required");return Collections.unmodifiableList(new ArrayList<>(x));}
    static String text(String x){return x.length()+":"+x;}
    public int domainDimension(){return domain.size();}public int codomainDimension(){return codomain.size();}
    public List<Component> domain(){return domain;}public List<Component> codomain(){return codomain;}public List<Polynomial> outputs(){return outputs;}public List<String> constraintDeclarations(){return constraintDeclarations;}
    public String domainCanonical(){StringBuilder s=new StringBuilder();for(Component c:domain)s.append(text(c.canonical()));return s.toString();}
    public boolean affine(){for(Polynomial p:outputs)if(p.degree()>1)return false;return true;}
    public Rational[] evaluate(Rational[] point){Rational[] v=new Rational[outputs.size()];for(int k=0;k<v.length;k++)v[k]=outputs.get(k).evaluate(point);return v;}
    public Rational[][] jacobian(Rational[] point){Rational[][] j=new Rational[outputs.size()][domain.size()];for(int k=0;k<j.length;k++)for(int a=0;a<j[k].length;a++)j[k][a]=outputs.get(k).derivative(a).evaluate(point);return j;}
    public Polynomial linearCombination(Rational[] weights,Rational constant){if(weights==null||weights.length!=outputs.size())throw new IllegalArgumentException("codomain covector dimension");Polynomial p=Polynomial.affine(zeros(domain.size()),constant);for(int j=0;j<weights.length;j++)p=p.add(outputs.get(j).scale(weights[j]));return p;}
    private static Rational[] zeros(int n){Rational[] a=new Rational[n];Arrays.fill(a,Rational.ZERO);return a;}
    public String canonical(){StringBuilder s=new StringBuilder("DECLARED_POLYNOMIAL_OVER_REAL_Q_COEFFICIENTS;domain=").append(domain.size()).append(':').append(text(domainCanonical())).append(";codomain=").append(codomain.size()).append(':');for(Component c:codomain)s.append(text(c.canonical()));s.append(";outputs=").append(outputs.size()).append(':');for(Polynomial p:outputs)s.append(text(p.canonical()));s.append(";fibre=").append(text(fibreAddress)).append(";locality=").append(text(locality)).append(";orientation=").append(text(orientation)).append(";constraints=").append(constraintDeclarations.size()).append(':');for(String c:constraintDeclarations)s.append(text(c));return s.toString();}
}
