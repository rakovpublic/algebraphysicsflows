package mathematics.calculus;

import mathematics.linear.*;
import mathematics.structures.FiniteAssociativeElement;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Polynomial Hamiltonian BFV/BRST with odd canonical ghost/antighost momenta and a checked finite constraint algebra. */
public final class CanonicalBRSTState implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class Constraints implements Serializable {
        private static final long serialVersionUID=1L;
        private final int pairs,ghosts,ambient,antighostWeight;
        private final List<MultivariatePolynomial> generators;
        private final RationalTensor structure;
        private final PolynomialDifferentialForm charge;
        public Constraints(int physicalPairs,List<MultivariatePolynomial> generators,RationalTensor structure) {
            pairs=physicalPairs;ghosts=generators.size();ambient=Math.max(2*pairs,2*ghosts);
            if(pairs<1||pairs>2||ghosts<1||ghosts>3)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"BRST supports 1..2 phase pairs and 1..3 constraints");
            this.structure=Objects.requireNonNull(structure);if(!structure.shape().equals(Arrays.asList(ghosts,ghosts,ghosts)))throw MathFailure.invalid("Constraint constants are [output,left,right]");
            List<MultivariatePolynomial> copy=new ArrayList<>();int weight=1;
            for(MultivariatePolynomial p:generators){if(p.variableCount()!=ambient||p.degree()>2)throw MathFailure.invalid("Constraint polynomials have ambient variables and degree<=2");checkPhysicalPolynomial(p,pairs);copy.add(p);weight=Math.max(weight,p.degree());}
            this.generators=Collections.unmodifiableList(copy);antighostWeight=weight;
            for(int a=0;a<ghosts;a++)for(int b=0;b<ghosts;b++){
                MultivariatePolynomial expected=MultivariatePolynomial.constant(ambient,Rational.ZERO);
                for(int o=0;o<ghosts;o++){if(!structure.get(o,a,b).equals(structure.get(o,b,a).negate()))throw MathFailure.invalid("Constraint constants must be antisymmetric");expected=expected.add(copy.get(o).scale(structure.get(o,a,b)));}
                if(!physicalBracket(copy.get(a),copy.get(b),pairs).equals(expected))throw MathFailure.invalid("Constraints fail their supplied Poisson closure relation");
            }
            PolynomialDifferentialForm omega=PolynomialDifferentialForm.zero(ambient);
            for(int a=0;a<ghosts;a++)omega=omega.add(PolynomialDifferentialForm.coordinate(ambient,a).multiplyPolynomial(copy.get(a)));
            for(int o=0;o<ghosts;o++)for(int a=0;a<ghosts;a++)for(int b=0;b<ghosts;b++)if(structure.get(o,a,b).signum()!=0)
                omega=omega.add(PolynomialDifferentialForm.coordinate(ambient,a).wedge(PolynomialDifferentialForm.coordinate(ambient,b)).wedge(PolynomialDifferentialForm.coordinate(ambient,ghosts+o)).scale(structure.get(o,a,b).multiply(Rational.of(-1,2))));
            charge=omega;
            CanonicalBRSTState q=new CanonicalBRSTState(this,charge);if(!q.poisson(q).value.isZero())throw MathFailure.invalid("BFV charge fails the master equation (including Jacobi)");
        }
        public int physicalPairs(){return pairs;}
        public int ghostCount(){return ghosts;}
        public int ambient(){return ambient;}
        public int antighostWeight(){return antighostWeight;}
        public List<MultivariatePolynomial> generators(){return generators;}
        public RationalTensor structure(){return structure;}
        @Override public boolean equals(Object o){return o instanceof Constraints&&pairs==((Constraints)o).pairs&&generators.equals(((Constraints)o).generators)&&structure.equals(((Constraints)o).structure);}
        @Override public int hashCode(){return Objects.hash(pairs,generators,structure);}
        @Override public String toString(){return "Constraints(pairs="+pairs+",G="+generators+",f="+structure+")";}
    }
    private final Constraints constraints;
    private final PolynomialDifferentialForm value;
    public CanonicalBRSTState(Constraints constraints,PolynomialDifferentialForm value){
        this.constraints=Objects.requireNonNull(constraints);this.value=Objects.requireNonNull(value);
        if(value.dimension()!=constraints.ambient)throw MathFailure.invalid("BRST ambient coordinate dimension mismatch");
        if(value.coefficientTermCount()>4096)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"BRST coefficient-term bound is 4096");
        for(Map.Entry<Integer,MultivariatePolynomial> t:value.coefficients().entrySet()){if(t.getKey()>=(1<<(2*constraints.ghosts)))throw MathFailure.invalid("Odd coordinate is not a declared ghost or antighost momentum");checkPhysicalPolynomial(t.getValue(),constraints.pairs);if(t.getValue().degree()>12)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"BRST polynomial-degree bound is twelve");}
    }
    private static void checkPhysicalPolynomial(MultivariatePolynomial p,int pairs){for(List<Integer> powers:p.coefficients().keySet())for(int j=2*pairs;j<powers.size();j++)if(powers.get(j)!=0)throw MathFailure.invalid("Undeclared even coordinate in BRST polynomial");}
    private static MultivariatePolynomial physicalBracket(MultivariatePolynomial a,MultivariatePolynomial b,int pairs){MultivariatePolynomial out=MultivariatePolynomial.constant(a.variableCount(),Rational.ZERO);for(int i=0;i<pairs;i++)out=out.add(a.partial(2*i).multiply(b.partial(2*i+1)).subtract(a.partial(2*i+1).multiply(b.partial(2*i))));return out;}
    public Constraints constraints(){return constraints;}
    public PolynomialDifferentialForm coordinates(){return value;}
    public CanonicalBRSTState charge(){return new CanonicalBRSTState(constraints,constraints.charge);}
    private void same(CanonicalBRSTState b){if(!constraints.equals(b.constraints))throw MathFailure.undefined("BRST constraint problems differ");}
    public CanonicalBRSTState add(CanonicalBRSTState b){same(b);return new CanonicalBRSTState(constraints,value.add(b.value));}
    public CanonicalBRSTState scale(Rational q){return new CanonicalBRSTState(constraints,value.scale(q));}
    public CanonicalBRSTState multiply(CanonicalBRSTState b){same(b);return new CanonicalBRSTState(constraints,value.wedge(b.value));}
    private PolynomialDifferentialForm evenPartial(PolynomialDifferentialForm f,int axis){Map<Integer,MultivariatePolynomial> out=new TreeMap<>();for(Map.Entry<Integer,MultivariatePolynomial> t:f.coefficients().entrySet())out.put(t.getKey(),t.getValue().partial(axis));return new PolynomialDifferentialForm(constraints.ambient,out);}
    private PolynomialDifferentialForm oddPartial(PolynomialDifferentialForm f,int axis){Map<Integer,MultivariatePolynomial> out=new TreeMap<>();int bit=1<<axis;for(Map.Entry<Integer,MultivariatePolynomial> t:f.coefficients().entrySet())if((t.getKey()&bit)!=0)out.put(t.getKey()^bit,t.getValue().scale(Rational.of((Integer.bitCount(t.getKey()&(bit-1))&1)==0?1:-1)));return new PolynomialDifferentialForm(constraints.ambient,out);}
    public CanonicalBRSTState poisson(CanonicalBRSTState b){
        same(b);PolynomialDifferentialForm out=PolynomialDifferentialForm.zero(constraints.ambient);
        for(int i=0;i<constraints.pairs;i++)out=out.add(evenPartial(value,2*i).wedge(evenPartial(b.value,2*i+1)).subtract(evenPartial(value,2*i+1).wedge(evenPartial(b.value,2*i))));
        for(int parity=0;parity<2;parity++){
            Map<Integer,MultivariatePolynomial> terms=new TreeMap<>();for(Map.Entry<Integer,MultivariatePolynomial> t:value.coefficients().entrySet())if((Integer.bitCount(t.getKey())&1)==parity)terms.put(t.getKey(),t.getValue());PolynomialDifferentialForm f=new PolynomialDifferentialForm(constraints.ambient,terms);
            for(int i=0;i<constraints.ghosts;i++){PolynomialDifferentialForm contribution=oddPartial(f,i).wedge(oddPartial(b.value,constraints.ghosts+i)).add(oddPartial(f,constraints.ghosts+i).wedge(oddPartial(b.value,i)));out=out.add(contribution.scale(Rational.of(parity==0?-1:1)));}
        }return new CanonicalBRSTState(constraints,out);
    }
    public CanonicalBRSTState differential(){return charge().poisson(this);}
    public int ghostNumber(){Integer degree=null;for(int mask:value.coefficients().keySet()){int g=Integer.bitCount(mask&((1<<constraints.ghosts)-1))-Integer.bitCount(mask>>constraints.ghosts);if(degree!=null&&degree!=g)throw MathFailure.undefined("BRST state has mixed ghost number");degree=g;}return degree==null?0:degree;}
    public int filtration(){int out=-1;for(Map.Entry<Integer,MultivariatePolynomial> t:value.coefficients().entrySet())out=Math.max(out,t.getValue().degree()+constraints.antighostWeight*Integer.bitCount(t.getKey()>>constraints.ghosts));return out;}
    public CanonicalBRSTState physicalCoordinate(int axis){if(axis<0||axis>=2*constraints.pairs)throw MathFailure.undefined("Physical coordinate index out of range");return new CanonicalBRSTState(constraints,PolynomialDifferentialForm.scalar(MultivariatePolynomial.variable(constraints.ambient,axis)));}
    public CanonicalBRSTState oddCoordinate(int axis){if(axis<0||axis>=2*constraints.ghosts)throw MathFailure.undefined("Ghost/antighost index out of range");return new CanonicalBRSTState(constraints,PolynomialDifferentialForm.coordinate(constraints.ambient,axis));}
    private void monomials(int at,int remaining,int[] powers,List<int[]> out){if(at==2*constraints.pairs){out.add(powers.clone());return;}for(int i=0;i<=remaining;i++){powers[at]=i;monomials(at+1,remaining-i,powers,out);}powers[at]=0;}
    private List<CanonicalBRSTState> basis(int ghost,int cutoff){
        if(cutoff<0||cutoff>3)throw MathFailure.undefined("Invariant filtered BRST cohomology supports cutoff 0..3");List<CanonicalBRSTState> out=new ArrayList<>();
        for(int mask=0;mask<(1<<(2*constraints.ghosts));mask++)if(Integer.bitCount(mask&((1<<constraints.ghosts)-1))-Integer.bitCount(mask>>constraints.ghosts)==ghost){int remaining=cutoff-constraints.antighostWeight*Integer.bitCount(mask>>constraints.ghosts);if(remaining<0)continue;List<int[]> powers=new ArrayList<>();monomials(0,remaining,new int[constraints.ambient],powers);for(int[] p:powers)out.add(new CanonicalBRSTState(constraints,new PolynomialDifferentialForm(constraints.ambient,Collections.singletonMap(mask,MultivariatePolynomial.monomial(Rational.ONE,p)))));}
        if(out.size()>256)throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"BRST cohomology sector basis bound is 256");return out;
    }
    private RationalVector coordinatesIn(List<CanonicalBRSTState> basis,CanonicalBRSTState state){
        Rational[] coordinates=FiniteAssociativeElement.zeros(basis.size());Map<Integer,Map<List<Integer>,Integer>> lookup=new HashMap<>();
        for(int i=0;i<basis.size();i++){Map.Entry<Integer,MultivariatePolynomial> t=basis.get(i).value.coefficients().entrySet().iterator().next();lookup.computeIfAbsent(t.getKey(),k->new HashMap<>()).put(t.getValue().coefficients().firstKey(),i);}
        for(Map.Entry<Integer,MultivariatePolynomial> t:state.value.coefficients().entrySet())for(Map.Entry<List<Integer>,Rational> p:t.getValue().coefficients().entrySet()){Integer index=lookup.getOrDefault(t.getKey(),Collections.emptyMap()).get(p.getKey());if(index==null)throw new IllegalStateException("BRST differential left its declared invariant filtered subcomplex");coordinates[index]=p.getValue();}return new RationalVector(coordinates);
    }
    private RationalMatrix differentialMatrix(int ghost,int cutoff){List<CanonicalBRSTState> source=basis(ghost,cutoff),target=basis(ghost+1,cutoff);Rational[][] a=new Rational[Math.max(1,target.size())][Math.max(1,source.size())];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);for(int j=0;j<source.size();j++){RationalVector v=coordinatesIn(target,source.get(j).differential());for(int i=0;i<target.size();i++)a[i][j]=v.get(i);}return new RationalMatrix(a);}
    public int cohomologyDimension(int ghost,int cutoff){return basis(ghost,cutoff).size()-differentialMatrix(ghost,cutoff).rank()-differentialMatrix(ghost-1,cutoff).rank();}
    private static int spanRank(List<RationalVector> v){if(v.isEmpty())return 0;Rational[][] a=new Rational[v.get(0).dimension()][v.size()];for(int i=0;i<a.length;i++)for(int j=0;j<v.size();j++)a[i][j]=v.get(j).get(i);return new RationalMatrix(a).rank();}
    public List<CanonicalBRSTState> cohomologyRepresentatives(int ghost,int cutoff){
        List<CanonicalBRSTState> basis=basis(ghost,cutoff),out=new ArrayList<>();if(basis.isEmpty())return out;RationalMatrix previous=differentialMatrix(ghost-1,cutoff);List<RationalVector> span=new ArrayList<>();if(!basis(ghost-1,cutoff).isEmpty())for(int j=0;j<previous.columns();j++)span.add(previous.column(j));int rank=spanRank(span);
        for(RationalVector v:differentialMatrix(ghost,cutoff).nullspace()){span.add(v);int next=spanRank(span);if(next>rank){rank=next;CanonicalBRSTState representative=new CanonicalBRSTState(constraints,PolynomialDifferentialForm.zero(constraints.ambient));for(int i=0;i<basis.size();i++)representative=representative.add(basis.get(i).scale(v.get(i)));out.add(representative);}else span.remove(span.size()-1);}return Collections.unmodifiableList(out);
    }
    public static CanonicalBRSTState fromConstraints(PolynomialMap generators,RationalTensor structure){
        int physical=generators.inputDimension();if((physical&1)!=0||physical<2||physical>4)throw MathFailure.undefined("Constraint map has 2 or 4 canonical phase coordinates");int ambient=Math.max(physical,2*generators.outputDimension());List<MultivariatePolynomial> padded=new ArrayList<>();
        for(MultivariatePolynomial p:generators.components()){Map<List<Integer>,Rational> coefficients=new HashMap<>();for(Map.Entry<List<Integer>,Rational> t:p.coefficients().entrySet()){List<Integer> powers=new ArrayList<>(t.getKey());while(powers.size()<ambient)powers.add(0);coefficients.put(powers,t.getValue());}padded.add(new MultivariatePolynomial(ambient,coefficients));}
        return new CanonicalBRSTState(new Constraints(physical/2,padded,structure),PolynomialDifferentialForm.one(ambient));
    }
    public static CanonicalBRSTState translation(){int n=2;MultivariatePolynomial p=MultivariatePolynomial.variable(n,1);return new CanonicalBRSTState(new Constraints(1,Collections.singletonList(p),new RationalTensor(new int[]{1,1,1},Rational.ZERO)),PolynomialDifferentialForm.one(n));}
    public static CanonicalBRSTState affineLine(){int n=4;MultivariatePolynomial p=MultivariatePolynomial.variable(n,1),q=MultivariatePolynomial.variable(n,0);Rational[] f=FiniteAssociativeElement.zeros(8);f[1]=Rational.of(-1);f[2]=Rational.ONE;return new CanonicalBRSTState(new Constraints(1,Arrays.asList(p,q.multiply(p)),new RationalTensor(new int[]{2,2,2},f)),PolynomialDifferentialForm.one(n));}
    @Override public boolean equals(Object o){return o instanceof CanonicalBRSTState&&constraints.equals(((CanonicalBRSTState)o).constraints)&&value.equals(((CanonicalBRSTState)o).value);}
    @Override public int hashCode(){return Objects.hash(constraints,value);}
    @Override public String toString(){return "CanonicalBRST("+constraints+","+value+")";}
}
