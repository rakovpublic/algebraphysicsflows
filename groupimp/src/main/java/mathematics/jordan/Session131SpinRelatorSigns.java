package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact central sign consistency for supplied relators on one rooted Clifford coordinate model. */
public final class Session131SpinRelatorSigns {
    private Session131SpinRelatorSigns() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final List<Session111SourceReduction.Result> generators;
        private final List<int[]> relators;
        /** Relator words are listed in order of application; entries +/-1, +/-2, ... refer to the generator or its inverse. */
        public Request(List<Session111SourceReduction.Result> generators, List<int[]> relators) {
            need(generators != null && !generators.isEmpty() && relators != null && !relators.isEmpty(), "actual supplied generators and explicit relators");
            this.generators = List.copyOf(generators);
            var copy = new ArrayList<int[]>();
            for (var word : relators) {
                need(word != null, "actual relator word");
                for (int letter : word) need(letter != 0 && Math.abs((long) letter) <= generators.size(), "actual signed generator index");
                copy.add(word.clone());
            }
            this.relators = List.copyOf(copy);
            need(valid(), "same actual rooted source interaction for every generator");
        }
        public boolean valid() {
            var root = generators.get(0).parents.source;
            for (var g : generators) if (!g.valid() || g.parents.previous != null || g.parents.source != root) return false;
            return true;
        }
        public List<int[]> relators() {
            var copy = new ArrayList<int[]>();
            for (var word : relators) copy.add(word.clone());
            return List.copyOf(copy);
        }
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final boolean signsExist;
        public final int signEquationRank;
        public final String scope = "SUPPLIED_VECTOR_RELATORS_ONLY; no claim of a complete group presentation or native physical Spin structure";
        private final BitSet relatorSigns, signChanges, obstructionRelators;
        private Result(Request q) {
            parents = q;
            int n = q.generators.size();
            var vec = new ArrayList<RationalMatrix>();
            var spin = new ArrayList<RationalComplex[][]>();
            var inverse = new ArrayList<RationalComplex[][]>();
            for (var g : q.generators) {
                vec.add(g.vector());
                var s = g.incomingCliffordSpin();
                spin.add(s);
                inverse.add(Session107Effective.inverse(s));
            }
            var vi = RationalMatrix.identity(vec.get(0).rows());
            var si = Qi.identity(spin.get(0).length);
            var minus = Qi.scale(si, Qi.ONE.negate());
            var raw = new ArrayList<BitSet>();
            relatorSigns = new BitSet(q.relators.size());
            for (int k = 0; k < q.relators.size(); k++) {
                var v = vi;
                var s = si;
                var row = new BitSet(n);
                for (int l : q.relators.get(k)) {
                    int i = Math.abs(l) - 1;
                    row.flip(i);
                    v = (l > 0 ? vec.get(i) : vec.get(i).transpose()).multiply(v);
                    s = Qi.mul(l > 0 ? spin.get(i) : inverse.get(i), s);
                }
                need(v.equals(vi), "every supplied relator must be identity on the actual vector action");
                boolean negative = Qi.equal(s, minus);
                need(negative || Qi.equal(s, si), "actual Clifford relator lies in the central sign kernel");
                if (negative) relatorSigns.set(k);
                raw.add(row);
            }

            BitSet[] echelon = new BitSet[n], combinations = new BitSet[n];
            BitSet contradiction = null;
            int rank = 0;
            for (int k = 0; k < raw.size(); k++) {
                var row = (BitSet) raw.get(k).clone();
                if (relatorSigns.get(k)) row.set(n);
                var combination = new BitSet();
                combination.set(k);
                int i = row.nextSetBit(0);
                while (i >= 0 && i < n && echelon[i] != null) {
                    row.xor(echelon[i]);
                    combination.xor(combinations[i]);
                    i = row.nextSetBit(0);
                }
                if (i == n && contradiction == null) contradiction = combination;
                else if (i >= 0 && i < n) {
                    echelon[i] = row;
                    combinations[i] = combination;
                    rank++;
                }
            }
            signEquationRank = rank;
            signsExist = contradiction == null;
            if (signsExist) {
                var x = new BitSet(n);
                for (int i = n-1; i >= 0; i--) if (echelon[i] != null) {
                    x.set(i, echelon[i].get(n) != parity(echelon[i], x));
                }
                for (int k = 0; k < raw.size(); k++) need(parity(raw.get(k), x) == relatorSigns.get(k), "verified sign correction on each actual relator");
                signChanges = x;
                obstructionRelators = null;
            } else {
                var sum = new BitSet(n);
                for (int k = contradiction.nextSetBit(0); k >= 0; k = contradiction.nextSetBit(k+1)) sum.xor(raw.get(k));
                need(sum.isEmpty() && parity(contradiction, relatorSigns), "verified binary left obstruction witness");
                signChanges = null;
                obstructionRelators = contradiction;
            }
        }
        public boolean valid() { return parents.valid(); }
        public BitSet relatorSigns() { return (BitSet) relatorSigns.clone(); }
        public BitSet signChanges() { return signChanges == null ? null : (BitSet) signChanges.clone(); }
        public BitSet obstructionRelators() { return obstructionRelators == null ? null : (BitSet) obstructionRelators.clone(); }
    }
    private static boolean parity(BitSet a, BitSet b) {
        var overlap = (BitSet) a.clone();
        overlap.and(b);
        return (overlap.cardinality() & 1) != 0;
    }
    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual rooted relator-sign input");
        return new Result(q);
    }
}
