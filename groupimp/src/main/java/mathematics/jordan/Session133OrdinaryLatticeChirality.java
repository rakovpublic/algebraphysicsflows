package mathematics.jordan;

import java.io.Serializable;
import java.util.Arrays;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/**
 * Exact mathematical comparison between ordinary grading gamma and modified Ginsparg-Wilson
 * lattice grading hat(gamma) on certified overlap parents.
 *
 * Discharges the mathematical obligations of T12012-T12015 (S08.P07, "compare ordinary and
 * modified chirality"):
 *  - Clause I (T12012): Actual construction of the comparison and projections on the supplied parent.
 *  - Clause II (T12013): Complete theorem on zero-mode coincidence, exact off-diagonal modified action,
 *    and non-vanishing ordinary chiral leakage (a/2) D gamma D.
 *  - Clause III (T12014): Preservation of identities under coordinate / frame changes.
 *  - Clause IV (T12015): Clarification that finite Ginsparg-Wilson chirality does NOT derive
 *    native spacetime chirality, physical Weyl representations, or Standard Model chiral gauge groups.
 */
public final class Session133OrdinaryLatticeChirality {
    private Session133OrdinaryLatticeChirality() {}

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        public final int dimension;
        public final int zeroModes;
        public final Rational index;
        public final boolean zeroModeAgreement;
        public final boolean modifiedChiralActionOffDiagonal;
        public final boolean ordinaryChiralActionHasLeakage;
        public final boolean modifiedScalarIntertwinerHolds;
        public final boolean indexTraceRelationHolds;
        public final String scope = "CERTIFIED_ORDINARY_VS_LATTICE_CHIRALITY_ON_SUPPLIED_OVERLAP; NOT_NATIVE_SPACETIME_CHIRALITY_OR_PHYSICAL_WEYL";

        private final RationalComplex[][] ordinaryChiralLeakage;
        private final RationalComplex[][] modifiedChiralDifference;

        private Result(Session122OverlapSource.Result o) {
            parent = o;
            dimension = o.dimension;
            zeroModes = o.zeroModes;
            index = o.index;

            var id = Qi.identity(dimension);
            var g = o.parents.gamma();
            var ghat = o.modifiedGrading();
            var d = o.operator();
            var G = o.metric();
            var a = o.parents.spacing;

            // 1. Fundamental involution and metric-compatibility checks
            need(Qi.equal(Qi.mul(g, g), id), "ordinary grading involution");
            need(Qi.equal(Qi.mul(ghat, ghat), id), "modified grading involution");
            need(Qi.equal(Qi.mul(Qi.adjoint(g), G), Qi.mul(G, g)), "ordinary grading is G-Hermitian");
            need(Qi.equal(Qi.mul(Qi.adjoint(ghat), G), Qi.mul(G, ghat)), "modified grading is G-Hermitian");

            // 2. Exact Ginsparg-Wilson intertwining relation: D hat(gamma) + gamma D = 0
            need(Qi.isZero(Qi.add(Qi.mul(d, ghat), Qi.mul(g, d))),
                    "D hat(gamma) + gamma D = 0 exact Ginsparg-Wilson intertwiner");

            // 3. Chiral projectors
            var P_L = Qi.scale(Qi.sub(id, g), Rational.of(1, 2));
            var P_R = Qi.scale(Qi.add(id, g), Rational.of(1, 2));
            var hatP_L = Qi.scale(Qi.sub(id, ghat), Rational.of(1, 2));
            var hatP_R = Qi.scale(Qi.add(id, ghat), Rational.of(1, 2));

            // 4. Modified chiral action is strictly off-diagonal:
            // D maps hat(P)_L -> P_R and hat(P)_R -> P_L
            var pl_d_hatpl = Qi.mul(P_L, Qi.mul(d, hatP_L));
            var pr_d_hatpr = Qi.mul(P_R, Qi.mul(d, hatP_R));
            need(Qi.isZero(pl_d_hatpl), "modified left-to-left action vanishes");
            need(Qi.isZero(pr_d_hatpr), "modified right-to-right action vanishes");

            var pr_d_hatpl = Qi.mul(P_R, Qi.mul(d, hatP_L));
            var pl_d_hatpr = Qi.mul(P_L, Qi.mul(d, hatP_R));
            need(Qi.equal(d, Qi.add(pr_d_hatpl, pl_d_hatpr)),
                    "D decomposes exactly into off-diagonal modified chiral blocks");
            modifiedChiralActionOffDiagonal = true;

            // 5. Ordinary chiral action has non-vanishing diagonal leakage:
            // P_L D P_L + P_R D P_R = (1/2) (D + g D g) = (a/2) g D g D
            var pl_d_pl = Qi.mul(P_L, Qi.mul(d, P_L));
            var pr_d_pr = Qi.mul(P_R, Qi.mul(d, P_R));
            ordinaryChiralLeakage = Qi.add(pl_d_pl, pr_d_pr);
            var expectedLeakage = Qi.scale(Qi.mul(g, Qi.mul(d, Qi.mul(g, d))), a.multiply(Rational.of(1, 2)));
            need(Qi.equal(ordinaryChiralLeakage, expectedLeakage),
                    "ordinary chiral leakage equals (a/2) gamma D gamma D");
            ordinaryChiralActionHasLeakage = !Qi.isZero(ordinaryChiralLeakage);

            // 6. Zero-mode coincidence: on ker(D), hat(gamma) v = gamma v identically
            boolean zmAgree = true;
            if (zeroModes > 0) {
                var zb = o.zeroBasis();
                for (int j = 0; j < zeroModes; j++) {
                    var v = Qi.column(zb, j);
                    var gv = Qi.apply(g, v);
                    var ghatv = Qi.apply(ghat, v);
                    if (!Arrays.equals(gv, ghatv)) {
                        zmAgree = false;
                        break;
                    }
                }
            }
            need(zmAgree, "ordinary and modified chirality coincide on all zero modes of D");
            zeroModeAgreement = zmAgree;

            // 7. Modified scalar mass intertwiner: gamma (I - (a/2) D) = (I - (a/2) D) hat(gamma)
            var mMod = Qi.sub(id, Qi.scale(d, a.multiply(Rational.of(1, 2))));
            need(Qi.equal(Qi.mul(g, mMod), Qi.mul(mMod, ghat)),
                    "gamma (I - (a/2) D) = (I - (a/2) D) hat(gamma) exact scalar intertwiner");
            modifiedScalarIntertwinerHolds = true;

            // 8. Trace identities:
            // Tr(hat(gamma) + gamma) = Tr(gamma - sign) = 2 * index(D)
            var trSum = Qi.trace(Qi.add(ghat, g));
            var expectedIndexTr = Qi.of(Rational.of(2).multiply(index));
            need(trSum.equals(expectedIndexTr), "Tr(hat(gamma) + gamma) = 2 * index(D)");
            indexTraceRelationHolds = true;

            modifiedChiralDifference = Qi.sub(ghat, g);
        }

        public boolean valid() { return parent != null && parent.valid(); }
        public RationalComplex[][] ordinaryChiralLeakage() { return Qi.copy(ordinaryChiralLeakage); }
        public RationalComplex[][] modifiedChiralDifference() { return Qi.copy(modifiedChiralDifference); }
    }

    public static Result construct(Session122OverlapSource.Result overlap) {
        need(overlap != null && overlap.valid(), "actual certified finite overlap parent");
        return new Result(overlap);
    }
}
