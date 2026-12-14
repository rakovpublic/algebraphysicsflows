package algebra.concrete;

/**
 * Session 55 (T1301-T1330, Hyperspherical Space Postulate: embedding geometry and curved compactification) registrations of the CCDR finite-path operations: same algebra
 * instance, same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor (companion class because of the JVM 64 KB lambda-deserialisation limit).
 */
final class CCDRFinitePathSession55Operations {
    private CCDRFinitePathSession55Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("hypersphere-embedding-curvature",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.embeddingCurvature(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [D, R, u_1..u_D]")));
        a.unary("hypersphere-flat-limit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.flatLimit(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [D, N]")));
        a.unary("hypersphere-normal-deformation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.normalDeformation(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [D, R, mode, u_1..u_D]")));
        a.unary("sphere-cellular-topology",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.sphereTopology(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [D, p]")));
        a.unary("closed-flrw-gauss-codazzi",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.closedFlrw(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [a0, a1, a2, Rdot]")));
        a.unary("rvm-closed-curvature",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.rvmClosedCurvature(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [w, nu, c0, k]")));
        a.unary("s3-isometry-algebra",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.s3Isometries(CCDRFinitePathAlgebra.s45Array(v,6,"Supply [l1, l2, l3, u1, u2, u3]")));
        a.unary("sphere-fibre-kk-reduction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.sphereFibreKK(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [n, R_f^2, lmax]")));
        a.unary("sphere-flux-radion-potential",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.sphereFluxRadion(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [n, a, b, Lambda]")));
        a.unary("s3-dirac-spectrum",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.s3DiracSpectrum(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [R, K]")));
        a.unary("hopf-reduction-flux-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.hopfReduction(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [R, p, u1, u2, u3]")));
        a.unary("hypersphere-diagonal-isotropy",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.geometry.HypersphereGeometry.diagonalIsotropy(CCDRFinitePathAlgebra.s45Array(v,10,"Supply [x0..x3, a1..a3, b1..b3]")));
        a.unary("hypersurface-orientation-op20",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.hypersurfaceOrientationOp20_55(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [face index, alpha, R]")));
        a.unary("hypersphere-higgs-product",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.hypersphereHiggsProduct55(CCDRFinitePathAlgebra.s45Array(v,6,"Supply [face, alpha, f2, f0, R, Lambda^2]")));
    }
}
