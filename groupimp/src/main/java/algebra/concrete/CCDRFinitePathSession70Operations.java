package algebra.concrete;

/**
 * Session 70 (T2961-T3130) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix): the Block B
 * coupling dictionary / M-2 decision / entropy window / sector parity (P1) and the Block F/G/H exceptional transport, selector and CFS action
 * certificates (P7/P8/P9). Rows begin with the certified task number.
 */
final class CCDRFinitePathSession70Operations {
    private CCDRFinitePathSession70Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("coupling-dictionary-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session70Derivation.couplingDictionary70(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [m, T]")));
        a.unary("m2-decision-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session70Derivation.m2Decision70(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [m, c]")));
        a.unary("entropy-window-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session70Derivation.entropyWindow70(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [m]")));
        a.unary("sector-parity-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session70Derivation.sectorParity70(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [m, c, x, T]")));
        a.unary("cdt-transport-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session70CausalEJP::cdtTransport);
        a.unary("cdt-selector-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session70CausalEJP::cdtSelector);
        a.unary("cst-transport-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session70CausalEJP::cstTransport);
        a.unary("cfs-action-70",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session70CausalEJP::cfsAction);
    }
}
