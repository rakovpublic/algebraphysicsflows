package algebra.concrete;

/**
 * Session 69 (T2916-T2960) registrations of the exceptional-Jordan path operations P7 (CDT), P8 (CST) and P9 (CFS) on the existing
 * CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix). The Jordan data are attached fibrewise; certificates are exact
 * tables whose rows begin with the certified task number.
 */
final class CCDRFinitePathSession69Operations {
    private CCDRFinitePathSession69Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("cdt-exceptional-jordan-69",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session69Certificates::cdtCertificate);
        a.unary("cst-exceptional-jordan-69",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session69Certificates::cstCertificate);
        a.unary("cfs-exceptional-jordan-69",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session69Certificates::cfsCertificate);
    }
}
