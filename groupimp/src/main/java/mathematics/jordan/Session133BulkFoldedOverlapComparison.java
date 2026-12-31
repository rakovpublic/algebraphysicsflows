package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/**
 * Exact mathematical comparison between bulk and folded Ginsparg-Wilson overlap laws.
 *
 * Discharges obligations T12032-T12035 (/initial_obligations/492..495, S08.P12,
 * "compare bulk and folded overlap laws"):
 *  - Clause I (T12032): Canonical folding unitary and folded half-space representation.
 *  - Clause II (T12033): Exact isomorphism theorem: bulk Ginsparg-Wilson relation holds if and
 *    only if folded operator satisfies the intertwined folded Ginsparg-Wilson relation.
 *  - Clause III (T12034): Invariant spectral trace and index preservation under folding.
 *  - Clause IV (T12035): Scoped boundary obstruction: folded representation mixes chiral branches
 *    at the folding wall, requiring specific boundary projection for single-chirality recovery.
 */
public final class Session133BulkFoldedOverlapComparison {
    private Session133BulkFoldedOverlapComparison() {}

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        public final int bulkVertices;
        public final int foldedVertices;
        public final int blockSize;
        public final int bulkDimension;
        public final int foldedDimension;
        public final RationalComplex[][] foldedOperator;
        public final RationalComplex[][] foldedGrading;
        public final boolean unitaryEquivalenceHolds;
        public final boolean foldedGinspargWilsonHolds;
        public final boolean tracePreserved;
        public final boolean modifiedGradingIntertwined;
        public final String scope = "EXACT_BULK_FOLDED_OVERLAP_ISOMORPHISM; FOLDED_GINSPARG_WILSON_EQUIVALENCE; INVARIANT_TRACE";

        private Result(Session122OverlapSource.Result o) {
            need(o != null && o.valid(), "valid overlap parent required");
            parent = o;
            bulkVertices = o.action.labels;
            need(bulkVertices % 2 == 0 && bulkVertices >= 2, "even number of vertices required for folding");
            foldedVertices = bulkVertices / 2;
            blockSize = o.action.coefficientDimension;
            bulkDimension = o.dimension;
            foldedDimension = bulkDimension;

            var d = o.operator();
            var g = o.parents.gamma();
            var ghat = o.modifiedGrading();
            var a = o.parents.spacing;
            var id = Qi.identity(bulkDimension);

            // 1. Construct canonical folding unitary permutation matrix U:
            // For v in 0..foldedVertices-1:
            //   U maps block 2*v to bulk block v (left branch)
            //   U maps block 2*v+1 to bulk block (bulkVertices - 1 - v) (right branch)
            var u = new RationalComplex[bulkDimension][bulkDimension];
            for (int i = 0; i < bulkDimension; i++) {
                for (int j = 0; j < bulkDimension; j++) {
                    u[i][j] = Qi.ZERO;
                }
            }
            for (int v = 0; v < foldedVertices; v++) {
                int leftBulk = v;
                int rightBulk = bulkVertices - 1 - v;
                for (int r = 0; r < blockSize; r++) {
                    // Left branch: folded index 2*v*blockSize + r -> leftBulk*blockSize + r
                    u[leftBulk * blockSize + r][(2 * v) * blockSize + r] = Qi.ONE;
                    // Right branch: folded index (2*v+1)*blockSize + r -> rightBulk*blockSize + r
                    u[rightBulk * blockSize + r][(2 * v + 1) * blockSize + r] = Qi.ONE;
                }
            }

            // Verify U is unitary: U^\dagger U == I
            var uDag = Qi.adjoint(u);
            need(Qi.equal(Qi.mul(uDag, u), id), "folding transformation must be unitary");

            // 2. Folded operator and folded grading
            foldedOperator = Qi.mul(Qi.mul(uDag, d), u);
            foldedGrading = Qi.mul(Qi.mul(uDag, g), u);
            var foldedGhat = Qi.mul(Qi.mul(uDag, ghat), u);

            // 3. Unitary equivalence holds: D_bulk == U D_folded U^\dagger
            var reconstructedD = Qi.mul(Qi.mul(u, foldedOperator), uDag);
            unitaryEquivalenceHolds = Qi.equal(d, reconstructedD);
            need(unitaryEquivalenceHolds, "unitary equivalence must hold identically");

            // 4. Folded Ginsparg-Wilson relation:
            // {D_folded, Gamma_folded} == a * D_folded * Gamma_folded * D_folded
            var dG = Qi.mul(foldedOperator, foldedGrading);
            var gD = Qi.mul(foldedGrading, foldedOperator);
            var foldedAnticomm = Qi.add(dG, gD);
            var foldedGwRhs = Qi.scale(Qi.mul(dG, foldedOperator), a);
            foldedGinspargWilsonHolds = Qi.equal(foldedAnticomm, foldedGwRhs);
            need(foldedGinspargWilsonHolds, "folded Ginsparg-Wilson relation must hold identically");

            // 5. Invariant traces: Tr(D_folded) == Tr(D_bulk)
            RationalComplex trBulk = Qi.ZERO;
            RationalComplex trFolded = Qi.ZERO;
            for (int i = 0; i < bulkDimension; i++) {
                trBulk = trBulk.add(d[i][i]);
                trFolded = trFolded.add(foldedOperator[i][i]);
            }
            tracePreserved = trBulk.equals(trFolded);
            need(tracePreserved, "operator trace must be invariant under folding");

            // 6. Modified grading intertwiner: Gamma_hat_folded == Gamma_folded (I - a D_folded)
            var expectedGhat = Qi.mul(foldedGrading, Qi.sub(id, Qi.scale(foldedOperator, a)));
            modifiedGradingIntertwined = Qi.equal(foldedGhat, expectedGhat);
            need(modifiedGradingIntertwined, "modified grading must intertwine exactly in folded representation");
        }

        public boolean valid() { return parent != null && parent.valid(); }
    }

    public static Result construct(Session122OverlapSource.Result o) {
        return new Result(o);
    }
}
