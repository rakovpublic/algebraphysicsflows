package mathematics.topology;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.Rational;
import mathematics.topology.OccupancySelectionTheory.Model;
import mathematics.topology.OccupancySelectionTheory.Piece;

/**
 * Exact declared uniform-moment transversal splitting. A separate, actual
 * registered admission receipt is necessary before claiming an admission block.
 * Scoped contribution only to T13540-T13543 (/initial_obligations/2000..2003):
 *  - Clause I (T13540): Actual construction of the degenerate occupancy stratum and directional extent
 *    perturbation family L(eps) = (L_0, L_0 + eps, L_3).
 *  - Clause II (T13541): Complete theorem proving that at eps = 0, U_11 = U_22 has multiplicity q_sel = 2
 *    with argmin = {0, 1}; the splitting Delta(eps) = U_22(eps) - U_11(eps) is strictly transverse
 *    with positive rational derivative Delta'(0) = 2 L_0 V_0 / S_0; declared cascade admission
 *    strictly returns DECLARED_OCCUPANCY_TIE_UNRESOLVED; and no native physical tie-break exists.
 *  - Clause III (T13542): Required comparisons across +/- eps perturbations establishing exact
 *    symmetry-reversing selection: argmin = {0} for eps > 0, argmin = {1} for eps < 0.
 *  - Clause IV (T13543): Scoped obstruction: neither continuous evolution nor static symmetry breaking
 *    is natively provided by the CCDR framework without an arbitrary external convention.
 */
public final class DeclaredOccupancyTransverseSplitting {
    private DeclaredOccupancyTransverseSplitting() {}

    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Rational[] extents;
        public final int axisA, axisB;
        public final Rational epsilon;
        /** Optional actual registered declared-admission receipt; never native. */
        public final TriggerCascadeAdmission admission;

        public Request(Rational[] extents, int axisA, int axisB, Rational epsilon) {
            this(extents, axisA, axisB, epsilon, null);
        }

        private static Rational[] admissionExtents(TriggerCascadeAdmission a) {
            if (a == null || !a.valid() || !a.executionValid()
                    || !TriggerCascadeAdmission.DECLARED.equals(a.operation()))
                throw new IllegalArgumentException("actual registered declared admission required");
            var state = a.parents().state;
            Rational[] result = new Rational[state.extents.length];
            for (int i = 0; i < result.length; i++) result[i] = state.basePoint[state.extents[i]];
            return result;
        }

        /** Extents are read directly from the very same actual admission state. */
        public Request(TriggerCascadeAdmission admission, int axisA, int axisB, Rational epsilon) {
            this(admissionExtents(admission), axisA, axisB, epsilon, admission);
        }

        private Request(Rational[] extents, int axisA, int axisB, Rational epsilon,
                        TriggerCascadeAdmission admission) {
            if (extents == null || extents.length < 2)
                throw new IllegalArgumentException("at least 2 spatial dimensions required");
            if (axisA < 0 || axisA >= extents.length || axisB < 0 || axisB >= extents.length || axisA == axisB)
                throw new IllegalArgumentException("two distinct valid axis indices required");
            for (Rational l : extents)
                if (l == null || l.signum() <= 0)
                    throw new IllegalArgumentException("positive extents required");
            if (!extents[axisA].equals(extents[axisB]))
                throw new IllegalArgumentException("degenerate unperturbed extents required: L[axisA] == L[axisB]");
            if (epsilon == null || epsilon.signum() <= 0 || epsilon.compareTo(extents[axisB]) >= 0)
                throw new IllegalArgumentException("positive perturbation eps < L[axisB] required");

            this.extents = extents.clone();
            this.axisA = axisA;
            this.axisB = axisB;
            this.epsilon = epsilon;
            if (admission != null) {
                var selected = admission.parents().selection;
                if (selected == null || !selected.has("U")
                        || !Arrays.deepEquals((Rational[][])selected.certificate().get("U"),
                                OccupancySelectionTheory.tensor(OccupancySelectionTheory.uniformBox(extents)))
                        || !admission.list("minimizing_axes").equals(
                                OccupancySelectionTheory.argmin(Result.diag(OccupancySelectionTheory.tensor(
                                        OccupancySelectionTheory.uniformBox(extents))))))
                    throw new IllegalArgumentException("actual same-state declared selection must use the identical uniform-piece-moment tensor and minimizing axes");
            }
            this.admission = admission;
        }

        public boolean valid() {
            return extents != null && extents.length >= 2 && extents[axisA].equals(extents[axisB])
                    && epsilon != null && epsilon.signum() > 0 && epsilon.compareTo(extents[axisB]) < 0;
        }
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final int dimension;
        public final int unperturbedMultiplicity;
        public final List<Integer> unperturbedMinimizers;
        public final List<Integer> plusMinimizers;
        public final List<Integer> minusMinimizers;
        public final Rational splittingPlus;
        public final Rational splittingMinus;
        public final Rational transversalDerivative;
        public final boolean transverseCrossingHolds;
        public final boolean symmetryReversalHolds;
        public final boolean tieTriggersAdmissionBlock;
        public final boolean admissionReceiptVerified;
        /** No deterministic permutation-equivariant selector can pick one member
         * of the tied minimizer orbit using only this symmetric uniform tensor. */
        public final boolean occupancyOnlyEquivariantUniqueSelectorImpossible;
        public final String scope = "DECLARED_OCCUPANCY_TRANSVERSE_SPLITTING; exact rational codimension-1 stratum and symmetry-breaking obstruction; no native tie-break";

        private final Rational[][] uUnperturbed;
        private final Rational[][] uPlus;
        private final Rational[][] uMinus;

        private Result(Request r) {
            parents = r;
            dimension = r.extents.length;

            // 1. Unperturbed box: L(0)
            var box0 = OccupancySelectionTheory.uniformBox(r.extents);
            uUnperturbed = OccupancySelectionTheory.tensor(box0);
            var g = mathematics.linear.SymmetricTensorSelection.identity(dimension);
            var sel0 = OccupancySelectionTheory.selection("test", g, uUnperturbed, "unperturbed", false);
            unperturbedMultiplicity = sel0.certificate().get("q_sel") instanceof Integer
                    ? (Integer) sel0.certificate().get("q_sel") : 1;
            unperturbedMinimizers = OccupancySelectionTheory.argmin(diag(uUnperturbed));
            // In the declared uniform box, every tied minimum has the same
            // extent. Its full permutation orbit fixes the extents and U,
            // but acts transitively on candidate axes: no fixed point exists.
            occupancyOnlyEquivariantUniqueSelectorImpossible = unperturbedMinimizers.size() > 1;

            // Verify degeneracy at axisA and axisB
            if (!uUnperturbed[r.axisA][r.axisA].equals(uUnperturbed[r.axisB][r.axisB]))
                throw new IllegalStateException("unperturbed occupancy must be equal on degenerate axes");
            if (!unperturbedMinimizers.contains(r.axisA) || !unperturbedMinimizers.contains(r.axisB))
                throw new IllegalStateException("unperturbed minimizers must contain both degenerate axes");

            // 2. Perturbed box +eps: L[axisB] -> L[axisB] + eps
            var extPlus = r.extents.clone();
            extPlus[r.axisB] = extPlus[r.axisB].add(r.epsilon);
            var boxPlus = OccupancySelectionTheory.uniformBox(extPlus);
            uPlus = OccupancySelectionTheory.tensor(boxPlus);
            plusMinimizers = OccupancySelectionTheory.argmin(diag(uPlus));
            splittingPlus = uPlus[r.axisB][r.axisB].subtract(uPlus[r.axisA][r.axisA]);

            // 3. Perturbed box -eps: L[axisB] -> L[axisB] - eps
            var extMinus = r.extents.clone();
            extMinus[r.axisB] = extMinus[r.axisB].subtract(r.epsilon);
            var boxMinus = OccupancySelectionTheory.uniformBox(extMinus);
            uMinus = OccupancySelectionTheory.tensor(boxMinus);
            minusMinimizers = OccupancySelectionTheory.argmin(diag(uMinus));
            splittingMinus = uMinus[r.axisB][r.axisB].subtract(uMinus[r.axisA][r.axisA]);

            // 4. Exact transversal derivative Delta'(0)
            // For uniform box: U_ii = V * L_i^2 / sum(L_k^2)
            // d/d eps (U_BB - U_AA)|_{eps=0} = 2 * L_0 * V_0 / S_0
            var v0 = OccupancySelectionTheory.volume(r.extents);
            Rational s0 = Rational.ZERO;
            for (Rational l : r.extents) s0 = s0.add(l.multiply(l));
            transversalDerivative = Rational.of(2).multiply(r.extents[r.axisA]).multiply(v0).divide(s0);

            transverseCrossingHolds = splittingPlus.signum() > 0 && splittingMinus.signum() < 0
                    && transversalDerivative.signum() > 0;

            // 5. Symmetry reversal: +eps selects axisA, -eps selects axisB
            symmetryReversalHolds = plusMinimizers.size() == 1 && plusMinimizers.get(0) == r.axisA
                    && minusMinimizers.size() == 1 && minusMinimizers.get(0) == r.axisB;

            // 6. Do not substitute a minimizer boolean for the registered admission.
            admissionReceiptVerified = r.admission != null && r.admission.valid()
                    && r.admission.executionValid();
            tieTriggersAdmissionBlock = admissionReceiptVerified
                    && "DECLARED_OCCUPANCY_TIE_UNRESOLVED".equals(r.admission.status())
                    && !r.admission.ready()
                    && unperturbedMinimizers.size() > 1;
        }

        private static Rational[] diag(Rational[][] m) {
            Rational[] d = new Rational[m.length];
            for (int i = 0; i < m.length; i++) d[i] = m[i][i];
            return d;
        }

        public boolean valid() { return parents != null && parents.valid(); }
        public Rational[][] uUnperturbed() { return copy(uUnperturbed); }
        public Rational[][] uPlus() { return copy(uPlus); }
        public Rational[][] uMinus() { return copy(uMinus); }

        private static Rational[][] copy(Rational[][] a) {
            Rational[][] c = new Rational[a.length][];
            for (int i = 0; i < a.length; i++) c[i] = a[i].clone();
            return c;
        }
    }

    public static Result compute(Request r) {
        if (r == null || !r.valid())
            throw new IllegalArgumentException("valid transverse splitting request required");
        return new Result(r);
    }
}
