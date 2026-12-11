package mathematics.foundations;

import java.io.Serializable;
import java.util.*;

/**
 * Represents a binary relation on sets.
 * A relation R is a subset of A->B, represented as a collection of ordered pairs.
 */
public class Relation implements Serializable {

    private static final long serialVersionUID = 1L;
    private String name;
    private List<Pair> pairs;
    private Set<String> domainElements;
    private Set<String> rangeElements;

    /**
     * Creates a relation from two relations (for composition result).
     */
    public Relation(Relation r1, Relation r2, String name) {
        this.name = (name != null ? name : "R");
        this.pairs = new ArrayList<>();
        this.domainElements = new HashSet<>();
        this.rangeElements = new HashSet<>();
    }

    /**
     * Creates a relation with initial pairs.
     */
    public Relation(List<Pair> pairs) {
        this.name = getClass().getSimpleName();
        this.pairs = (pairs != null ? pairs : new ArrayList<>());
        this.domainElements = new HashSet<>();
        this.rangeElements = new HashSet<>();
        if (pairs.isEmpty()) {
            this.domainElements = Collections.emptySet();
            this.rangeElements = Collections.emptySet();
        } else {
            for (Pair p : pairs) {
                domainElements.add(p.getFirst());
                rangeElements.add(p.getSecond());
            }
        }
    }

    /**
     * Creates an empty relation.
     */
    public Relation() {
        this.name = "R";
        this.pairs = new ArrayList<>();
        this.domainElements = Collections.emptySet();
        this.rangeElements = Collections.emptySet();
    }

    /**
     * Gets the pairs in this relation.
     */
    public List<Pair> getPairs() {
        return (pairs != null ? pairs : new ArrayList<>());
    }

    /**
     * Adds a pair to the relation.
     */
    public void addPair(Pair p) {
        if (p == null || p.getFirst() == null) return;
        this.pairs.add(p);
        domainElements.add(p.getFirst());
        rangeElements.add(p.getSecond());
    }

    /**
     * Removes a pair from the relation.
     */
    public void removePair(Pair p) {
        if (p != null && !pairs.isEmpty()) {
            pairs.remove(p);
            domainElements.remove(p.getFirst());
            rangeElements.remove(p.getSecond());
        }
    }

    /**
     * Checks if the relation is empty.
     */
    public boolean isEmpty() {
        return pairs.isEmpty();
    }

    /**
     * Gets the domain elements.
     */
    public Set<String> getDomainElements() {
        return (domainElements != null ? domainElements : Collections.emptySet());
    }

    /**
     * Gets the range elements.
     */
    public Set<String> getRangeElements() {
        return (rangeElements != null ? rangeElements : Collections.emptySet());
    }

    /**
     * Gets the name of this relation.
     */
    public String getName() {
        return (name != null ? name : getClass().getSimpleName());
    }

    /**
     * Sets the name of this relation.
     */
    public void setName(String name) {
        this.name = (name != null ? name : "");
    }

    @Override
    public String toString() {
        if (pairs.isEmpty()) {
            return "Relation{name='" + getName() + "', pairs=[], domain={}, range={}}";
        }
        return "Relation{name='" + getName() + "', pairs=" + pairs + ", domain=" + domainElements + ", range=" + rangeElements + "}";
    }

    /**
     * Creates the inverse relation.
     */
    public Relation getInverse() {
        List<Pair> inversePairs = new ArrayList<>();
        for (Pair p : pairs) {
            inversePairs.add(new Pair(p.getSecond(), p.getFirst()));
        }
        Relation inverse = new Relation(inversePairs);
        inverse.setName(getName() + "^-1");
        return inverse;
    }

    /**
     * Union of this relation with another relation.
     * MSC 03E90: Binary relation union R U S = {p | p in R or p in S}
     */
    public static Relation union(Relation r1, Relation r2) {
        if (r1 == null) return r2;
        if (r2 == null) return r1;
        
        Set<Pair> union = new HashSet<>(r1.getPairs());
        union.addAll(r2.getPairs());
        
        Relation result = new Relation(new ArrayList<>(union));
        result.setName(getUnionName(r1.getName(), r2.getName()));
        return result;
    }
    
    private static String getUnionName(String n1, String n2) {
        return (n1 != null && n2 != null ? "U(" + n1 + "," + n2 + ")" : "U");
    }

    /**
     * Intersection of this relation with another relation.
     * MSC 03E90: Binary relation intersection R ∩ S = {p | p in R and p in S}
     */
    public static Relation intersection(Relation r1, Relation r2) {
        if (r1 == null || r2 == null) return new Relation();
        
        Set<Pair> intersection = new HashSet<>(r1.getPairs());
        intersection.retainAll(r2.getPairs());
        
        Relation result = new Relation(new ArrayList<>(intersection));
        result.setName(getIntersectionName(r1.getName(), r2.getName()));
        return result;
    }
    
    private static String getIntersectionName(String n1, String n2) {
        return (n1 != null && n2 != null ? "I(" + n1 + "," + n2 + ")" : "I");
    }

    /**
     * Complement of this relation in a given universe.
     * R^c = {(a,b) | (a,b) in U but (a,b) not in R}
     */
    public Relation complement(Set<String> universe) {
        if (universe == null || pairs.isEmpty()) return new Relation();
        
        Set<Pair> universePairs = new HashSet<>();
        for (String pairStr : universe) {
            String[] parts = pairStr.split(",", -1);
            if (parts.length == 2) {
                universePairs.add(new Pair(parts[0], parts[1]));
            }
        }
        
        Set<Pair> complement = new HashSet<>(universePairs);
        complement.removeAll(pairs);
        
        Relation result = new Relation(new ArrayList<>(complement));
        result.setName(getComplementName());
        return result;
    }
    
    private static String getComplementName() {
        return "^c";
    }

    /**
     * Reflexive closure: R U diagonal
     * Adds all (x,x) pairs for x in universe
     */
    public Relation reflexiveClosure(Set<String> universe) {
        if (universe == null) return this;
        
        List<Pair> closurePairs = new ArrayList<>(pairs);
        for (String elem : universe) {
            closurePairs.add(new Pair(elem, elem));
        }
        
        Relation result = new Relation(closurePairs);
        result.setName(getReflexiveClosureName());
        return result;
    }
    
    private static String getReflexiveClosureName() {
        return "rc(" + getName() + ")";
    }

    /**
     * Symmetric closure: R U R^-1
     */
    public Relation symmetricClosure() {
        Set<Pair> symmetric = new HashSet<>(pairs);
        for (Pair p : pairs) {
            symmetric.add(new Pair(p.getSecond(), p.getFirst()));
        }
        
        Relation result = new Relation(new ArrayList<>(symmetric));
        result.setName(getSymmetricClosureName());
        return result;
    }
    
    private static String getSymmetricClosureName() {
        return "sc(" + getName() + ")";
    }
}
