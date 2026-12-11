package mathematics.foundations;

import java.io.Serializable;
import java.util.*;

/**
 * Implementation of relation composition for binary relations.
 * Given R -> A-B and S -> B-C, computes the composite relation S*R -> A-C
 * where (a,c) in S*R iff exists b such that (a,b) in R and (b,c) in S.
 */
public class RelationComposition implements Serializable {

    private static final long serialVersionUID = 1L;
    private String name;
    private List<Relation> relations;

    /**
     * Creates a relation composition object.
     * @param name Name of the relation composition (nullable)
     */
    public RelationComposition(String name) {
        this.name = (name != null ? name : "R");
        this.relations = new ArrayList<>();
    }

    /**
     * Performs composition of two relations R and S.
     * @param r1 Left relation R -> A-B
     * @param r2 Right relation S -> B-C
     * @return Composite relation S*R -> A-C
     */
    public Relation compose(Relation r1, Relation r2) {
        if (r1 == null || r2 == null) {
            throw new IllegalArgumentException("Null relation in composition");
        }

        Set<Pair> composite = new HashSet<>();

        // Build composite relation by joining on intermediate elements
        for (Pair p1 : r1.getPairs()) {
            for (Pair p2 : r2.getPairs()) {
                if (p1.getSecond().equals(p2.getFirst())) {
                    String left = (String) p1.getFirst();
                    String right = (String) p2.getSecond();
                    composite.add(new Pair(left, right));
                }
            }
        }

        return new Relation(composite);
    }

    /**
     * Returns the name of this relation composition.
     */
    public String getName() {
        return (name != null ? name : getClass().getSimpleName());
    }

    /**
     * Sets the name of this relation composition.
     */
    public void setName(String name) {
        this.name = (name != null ? name : "");
    }

    /**
     * Gets the relations in this composition.
     */
    public List<Relation> getRelations() {
        return Collections.unmodifiableList(relations);
    }

    /**
     * Checks if a pair exists in the composition.
     */
    public boolean contains(String left, String right) {
        for (Pair pair : getCompositePairs()) {
            if (pair.getFirst().equals(left) && pair.getSecond().equals(right)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Gets all pairs in the composition.
     */
    public List<Pair> getCompositePairs() {
        if (relations.isEmpty()) {
            return Collections.emptyList();
        }

        Set<Pair> composite = new HashSet<>();

        for (Pair p1 : relations.get(0).getPairs()) {
            for (Pair p2 : relations.get(1).getPairs()) {
                if (p1.getSecond().equals(p2.getFirst())) {
                    Pair pair = new Pair(p1.getFirst(), p2.getSecond());
                    composite.add(pair);
                }
            }
        }

        return Collections.unmodifiableList(new ArrayList<>(composite));
    }

    /**
     * Computes the inverse of this relation composition.
     */
    public Relation getInverse() {
        if (relations.isEmpty()) return new Relation();

        List<Relation> reversedRelations = new ArrayList<>();
        for (int i = relations.size() - 1; i >= 0; i--) {
            reversedRelations.add(relations.get(i).getInverse());
        }

        // Inverse of composition: (S*R)^-1 = R^-1 * S^-1
        if (reversedRelations.size() == 2) {
            return compose(reversedRelations.get(0), reversedRelations.get(1));
        } else if (reversedRelations.size() > 1) {
            Relation composite = reversedRelations.get(0);
            for (int i = 1; i < reversedRelations.size(); i++) {
                composite = compose(composite, reversedRelations.get(i));
            }
            return composite;
        }
        return new Relation();
    }

    /**
     * Checks if this relation is symmetric.
     */
    public boolean isSymmetric() {
        Set<String> pairs = getCompositePairs().stream()
            .map(p -> p.getFirst() + "," + p.getSecond())
            .collect(java.util.stream.Collectors.toSet());

        for (String pair : pairs) {
            String[] parts = pair.split(",", -1);
            String inverted = parts[1] + "," + parts[0];
            if (!pairs.contains(inverted)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if this relation is transitive.
     */
    public boolean isTransitive() {
        for (Pair pair1 : getCompositePairs()) {
            for (Pair pair2 : getCompositePairs()) {
                if (pair1.getSecond().equals(pair2.getFirst())) {
                    String compositeKey = pair1.getFirst() + "," + pair2.getSecond();
                    Set<String> pairs = getCompositePairs().stream()
                        .map(p -> p.getFirst() + "," + p.getSecond())
                        .collect(java.util.stream.Collectors.toSet());
                    if (!pairs.contains(compositeKey)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return "RelationComposition{name='" + name + "', relations=" + relations.size() + "}";
    }
}
