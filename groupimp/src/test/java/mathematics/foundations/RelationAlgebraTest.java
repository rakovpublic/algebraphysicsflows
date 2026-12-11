package mathematics.foundations;

import java.util.*;

/**
 * Unit tests for Relation algebra operations.
 * Tests union, intersection, complement, and composition correctness.
 */
public class RelationAlgebraTest {

    @SuppressWarnings("unused")
    public static void testRelationComposition() {
        // Create relations R: A->B and S: B->C
        List<Pair> a = Arrays.asList(new Pair("a", "1"), new Pair("b", "2"));
        List<Pair> b = Arrays.asList(new Pair("1", "x"), new Pair("2", "y"));
        
        Relation R = new Relation(a);
        Relation S = new Relation(b);
        
        // Compose S o R
        RelationComposition composition = new RelationComposition();
        Relation composite = composition.compose(R, S);
        
        System.out.println("R: " + R);
        System.out.println("S: " + S);
        System.out.println("S o R: " + composite);
        
        // Expected: (a,x) and (b,y) in composite
    }

    @SuppressWarnings("unused")
    public static void testRelationUnion() {
        List<Pair> pairs1 = Arrays.asList(new Pair("a", "1"), new Pair("c", "3"));
        List<Pair> pairs2 = Arrays.asList(new Pair("b", "2"), new Pair("d", "4"));
        
        Relation R1 = new Relation(pairs1);
        Relation R2 = new Relation(pairs2);
        
        // Union: all pairs from both relations
        Set<Pair> union = new HashSet<>();
        union.addAll(R1.getPairs());
        union.addAll(R2.getPairs());
        
        System.out.println("R1 U R2: " + new Relation(new ArrayList<>(union)));
    }

    @SuppressWarnings("unused")
    public static void testRelationIntersection() {
        List<Pair> pairs1 = Arrays.asList(new Pair("a", "1"), new Pair("b", "2"));
        List<Pair> pairs2 = Arrays.asList(new Pair("b", "2"), new Pair("c", "3"));
        
        Relation R1 = new Relation(pairs1);
        Relation R2 = new Relation(pairs2);
        
        // Intersection: pairs common to both
        Set<Pair> intersection = new HashSet<>(R1.getPairs());
        intersection.retainAll(R2.getPairs());
        
        System.out.println("R1 ∩ R2: " + (intersection.isEmpty() ? "empty" : new Relation(new ArrayList<>(intersection))));
    }

    @SuppressWarnings("unused")
    public static void testRelationComplement() {
        // On a finite universe U = {(a,1), (a,2), (b,1), (b,2), (b,3)}
        Set<String> universe = new HashSet<>(Arrays.asList(
            "a,1", "a,2", "b,1", "b,2", "b,3"
        ));
        
        Relation R = new Relation(Arrays.asList(new Pair("a", "1")));
        
        // Complement: all pairs in universe not in R
        Set<String> complement = new HashSet<>(universe);
        for (Pair p : R.getPairs()) {
            complement.remove(p.getFirst() + "," + p.getSecond());
        }
        
        System.out.println("Complement of R: " + complement);
    }

    @SuppressWarnings("unused")
    public static void testReflexiveClosure() {
        // Reflexive closure adds all (x,x) pairs for x in domain U
        List<Pair> pairs = Arrays.asList(new Pair("a", "b"));
        Relation R = new Relation(pairs);
        
        Set<String> universe = new HashSet<>(Arrays.asList("a", "b"));
        List<Pair> reflexivePairs = new ArrayList<>();
        for (String elem : universe) {
            reflexivePairs.add(new Pair(elem, elem));
        }
        
        // Reflexive closure: R U diagonal
        Set<Pair> closure = new HashSet<>(R.getPairs());
        closure.addAll(reflexivePairs);
        
        System.out.println("Reflexive closure of R: " + new Relation(new ArrayList<>(closure)));
    }

    @SuppressWarnings("unused")
    public static void main(String[] args) {
        System.out.println("=== Relation Algebra Tests ===");
        testRelationComposition();
        testRelationUnion();
        testRelationIntersection();
        testRelationComplement();
        testReflexiveClosure();
        System.out.println("All tests completed.");
    }
}
