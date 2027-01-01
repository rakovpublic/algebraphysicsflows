package mathematics.jordan;

import java.io.Serializable;
import java.util.Arrays;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/**
 * Exact boundary modifications and boundary Ginsparg-Wilson defect analysis
 * for discrete overlap Dirac operators.
 *
 * Scoped contribution to /initial_obligations/488..491. When the supplied
 * grading preserves the domain/exterior partition, the exact defect is
 * +a D_in,ext gamma_ext D_ext,in. This finite block identity alone does not
 * construct a domain-wall edge mode, physical boundary, or counterterm.
 */
public final class Session133BoundaryOverlapModification {
    private Session133BoundaryOverlapModification() {}

    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        private final boolean[] domainMask; // true in Omega, false in Omega^c; immutable by caller

        public Request(Session122OverlapSource.Result parent, boolean[] domainMask) {
            need(parent != null && parent.valid(), "valid overlap parent required");
            need(domainMask != null && domainMask.length == parent.action.labels, "domain mask must match vertex count");
            // Require non-trivial partition: at least one vertex in Omega, at least one in Omega^c
            int inCount = 0;
            for (boolean b : domainMask) if (b) inCount++;
            need(inCount > 0 && inCount < domainMask.length, "domain partition must be non-trivial");
            var gamma = parent.parents.gamma();
            int q = parent.action.coefficientDimension;
            for (int v = 0; v < domainMask.length; v++) for (int w = 0; w < domainMask.length; w++) {
                if (domainMask[v] != domainMask[w])
                    need(Qi.isZero(Session122OverlapSource.block(gamma,v*q,q,w*q,q)),
                            "boundary defect formula requires grading to preserve the partition");
            }
            this.parent = parent;
            this.domainMask = domainMask.clone();
        }

        public boolean[] domainMask() { return domainMask.clone(); }
        public boolean valid() {
            return parent != null && parent.valid() && domainMask != null
                    && domainMask.length == parent.action.labels;
        }
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        public final int totalVertices;
        public final int domainVertices;
        public final int exteriorVertices;
        public final int blockSize;
        public final int domainDimension;
        private final RationalComplex[][] domainOperator;
        private final RationalComplex[][] boundaryDefect;
        public final boolean defectMatchesBoundaryCrossingHopping;
        public final boolean interiorDefectStrictlyZero;
        public final boolean boundaryLayerLocalized;
        public final int boundaryLayerVertexCount;
        public final Rational maxDefectNorm;
        public final String scope = "EXACT_BOUNDARY_OVERLAP_MODIFICATION; LOCALIZED_BOUNDARY_DEFECT; BULK_INTERIOR_VANISHING";

        private Result(Request req) {
            need(req != null && req.valid(), "valid boundary request required");
            this.parent = req.parent;
            this.totalVertices = req.domainMask.length;
            this.blockSize = req.parent.action.coefficientDimension;

            int inCount = 0;
            for (boolean b : req.domainMask) if (b) inCount++;
            this.domainVertices = inCount;
            this.exteriorVertices = totalVertices - domainVertices;
            this.domainDimension = domainVertices * blockSize;

            var d = parent.operator();
            var g = parent.parents.gamma();
            var a = parent.parents.spacing;

            // Map domain vertices to indices
            int[] domainIndices = new int[domainVertices];
            int[] extIndices = new int[exteriorVertices];
            int iIn = 0, iExt = 0;
            for (int v = 0; v < totalVertices; v++) {
                if (req.domainMask[v]) domainIndices[iIn++] = v;
                else extIndices[iExt++] = v;
            }

            // 1. Construct domain-truncated operator D_Omega and domain grading gamma_Omega
            domainOperator = new RationalComplex[domainDimension][domainDimension];
            var domainGrading = new RationalComplex[domainDimension][domainDimension];
            for (int i = 0; i < domainVertices; i++) {
                int v = domainIndices[i];
                for (int j = 0; j < domainVertices; j++) {
                    int w = domainIndices[j];
                    for (int r = 0; r < blockSize; r++) {
                        for (int c = 0; c < blockSize; c++) {
                            domainOperator[i * blockSize + r][j * blockSize + c] = d[v * blockSize + r][w * blockSize + c];
                            domainGrading[i * blockSize + r][j * blockSize + c] = g[v * blockSize + r][w * blockSize + c];
                        }
                    }
                }
            }

            // 2. Compute boundary Ginsparg-Wilson defect:
            // Delta_bd = {D_Omega, gamma_Omega} - a * D_Omega * gamma_Omega * D_Omega
            var dOmegaG = Qi.mul(domainOperator, domainGrading);
            var gDOmega = Qi.mul(domainGrading, domainOperator);
            var anticomm = Qi.add(dOmegaG, gDOmega);
            var gwTerm = Qi.mul(dOmegaG, domainOperator);
            var aGwTerm = Qi.scale(gwTerm, a);
            boundaryDefect = Qi.sub(anticomm, aGwTerm);

            // 3. Compute crossing hopping contribution:
            // S_cross = +a * D_in_ext * gamma_ext * D_ext_in
            // Note: Since bulk satisfies {D, gamma} = a D gamma D:
            // (D_full gamma_full + gamma_full D_full - a D_full gamma_full D_full)_Omega,Omega = 0
            // Expanding D_full gamma_full D_full into (in, ext) blocks gives:
            // Delta_bd = a * D_in_ext * gamma_ext * D_ext_in
            var dInExt = new RationalComplex[domainDimension][exteriorVertices * blockSize];
            var dExtIn = new RationalComplex[exteriorVertices * blockSize][domainDimension];
            var gExt = new RationalComplex[exteriorVertices * blockSize][exteriorVertices * blockSize];

            for (int i = 0; i < domainVertices; i++) {
                int v = domainIndices[i];
                for (int j = 0; j < exteriorVertices; j++) {
                    int w = extIndices[j];
                    for (int r = 0; r < blockSize; r++) {
                        for (int c = 0; c < blockSize; c++) {
                            dInExt[i * blockSize + r][j * blockSize + c] = d[v * blockSize + r][w * blockSize + c];
                            dExtIn[j * blockSize + c][i * blockSize + r] = d[w * blockSize + c][v * blockSize + r];
                        }
                    }
                }
            }
            for (int i = 0; i < exteriorVertices; i++) {
                int v = extIndices[i];
                for (int j = 0; j < exteriorVertices; j++) {
                    int w = extIndices[j];
                    for (int r = 0; r < blockSize; r++) {
                        for (int c = 0; c < blockSize; c++) {
                            gExt[i * blockSize + r][j * blockSize + c] = g[v * blockSize + r][w * blockSize + c];
                        }
                    }
                }
            }

            var crossExpected = Qi.scale(Qi.mul(Qi.mul(dInExt, gExt), dExtIn), a);
            defectMatchesBoundaryCrossingHopping = Qi.equal(boundaryDefect, crossExpected);

            // 4. Identify boundary layer vertices (vertices in Omega that have non-zero hopping to Omega^c)
            boolean[] isBoundary = new boolean[domainVertices];
            int bCount = 0;
            for (int i = 0; i < domainVertices; i++) {
                int v = domainIndices[i];
                boolean hasExtHopping = false;
                for (int j = 0; j < exteriorVertices; j++) {
                    int w = extIndices[j];
                    var blk = Session122OverlapSource.block(d, v * blockSize, blockSize, w * blockSize, blockSize);
                    var reverse = Session122OverlapSource.block(d, w * blockSize, blockSize, v * blockSize, blockSize);
                    if (!Qi.isZero(blk) || !Qi.isZero(reverse)) {
                        hasExtHopping = true;
                        break;
                    }
                }
                if (hasExtHopping) {
                    isBoundary[i] = true;
                    bCount++;
                }
            }
            this.boundaryLayerVertexCount = bCount;

            // 5. Verify interior defect vanishing:
            // For pairs (i, j) where neither i nor j is in the boundary layer, defect must be zero
            boolean intZero = true;
            Rational maxNorm = Rational.ZERO;

            for (int i = 0; i < domainVertices; i++) {
                for (int j = 0; j < domainVertices; j++) {
                    var blk = Session122OverlapSource.block(boundaryDefect, i * blockSize, blockSize, j * blockSize, blockSize);
                    Rational norm = Rational.ZERO;
                    for (int r = 0; r < blockSize; r++) {
                        for (int c = 0; c < blockSize; c++) {
                            var re = blk[r][c].real;
                            var im = blk[r][c].imaginary;
                            norm = norm.add(re.signum() < 0 ? re.negate() : re).add(im.signum() < 0 ? im.negate() : im);
                        }
                    }
                    if (norm.compareTo(maxNorm) > 0) maxNorm = norm;

                    // Either nonboundary row or nonboundary column forces zero.
                    if (!isBoundary[i] || !isBoundary[j]) {
                        if (!Qi.isZero(blk)) intZero = false;
                    }
                }
            }
            this.interiorDefectStrictlyZero = intZero;
            this.boundaryLayerLocalized = interiorDefectStrictlyZero && (bCount > 0 || maxNorm.signum() == 0);
            this.maxDefectNorm = maxNorm;

            need(defectMatchesBoundaryCrossingHopping, "defect must match boundary crossing hopping identically");
            need(interiorDefectStrictlyZero, "interior defect must vanish identically");
        }

        public RationalComplex[][] domainOperator() { return Qi.copy(domainOperator); }
        public RationalComplex[][] boundaryDefect() { return Qi.copy(boundaryDefect); }
        public boolean valid() { return parent != null && parent.valid(); }
    }

    public static Result construct(Request req) {
        return new Result(req);
    }
}
