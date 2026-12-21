package algebra.concrete;

import mathematics.jordan.LocalCarrierDescentTheory;
import mathematics.linear.RationalVector;
import mathematics.topology.LocalCarrierAtlas;

/**
 * Session 100 (T8143-T8161, mandatory new algebra): EquivariantLocalCarrierDescentAlgebra. Carrier: {@link LocalCarrierAtlas} - a set of the S99 P7 complexes whose OG+(5,10) fibres and
 * native polar transports are the charts (no Q datum is stored). Operations call {@link LocalCarrierDescentTheory}: overlap recount, Inv_2 per component, Q extension, fibre products at
 * shared fibres, equivariant transport, path independence on the complete path groupoid, the holonomy cocycle, descent existence / uniqueness on the glued atlas, the minimal (pairwise)
 * obstruction witness, and the typed absences of edge-selector and fermionic-carrier data.
 */
public final class EquivariantLocalCarrierDescentAlgebra extends ConcreteAlgebra<LocalCarrierAtlas> {
    public EquivariantLocalCarrierDescentAlgebra(ConcreteMathematics m) {
        super(m.ccdrFinitePaths.session100.atlas, m.unit);
        CCDRFinitePathSession100Operations.Carriers c = m.ccdrFinitePaths.session100; algebra.imp.Algebra<RationalVector> vec = m.finiteVectors.algebra();
        unary("p7-atlas", vec, algebra(), true, CCDRFinitePathSession100Operations::atlas);
        unary("overlap-compare", algebra(), c.qExt, true, a -> LocalCarrierDescentTheory.overlapCompare("overlap-compare", a));
        unary("invariant-plane-variety", algebra(), c.inv2, true, a -> LocalCarrierDescentTheory.invariantPlaneVariety("invariant-plane-variety", a, false));
        unary("q-extension", algebra(), c.qExt, true, a -> LocalCarrierDescentTheory.qExtension("q-extension", a));
        unary("q-fibre-product", algebra(), c.qExt, true, a -> LocalCarrierDescentTheory.fibreProduct("q-fibre-product", a));
        unary("equivariant-transport", algebra(), c.paths, true, a -> LocalCarrierDescentTheory.transport("equivariant-transport", a));
        unary("path-independence", algebra(), c.paths, true, a -> LocalCarrierDescentTheory.pathIndependence("path-independence", a));
        unary("cocycle", algebra(), c.descent, true, a -> LocalCarrierDescentTheory.cocycle("cocycle", a));
        unary("descent-existence", algebra(), c.descent, true, a -> LocalCarrierDescentTheory.descent("descent-existence", a));
        unary("descent-uniqueness", algebra(), c.descent, true, a -> LocalCarrierDescentTheory.descent("descent-uniqueness", a));
        unary("obstruction-witness", algebra(), c.descent, true, a -> LocalCarrierDescentTheory.pairwise("obstruction-witness", a));
        unary("edge-selector-compatibility", algebra(), c.descent, true, a -> LocalCarrierDescentTheory.absentData("edge-selector-compatibility", "EDGE_SELECTOR_DATA_ABSENT", "no native A1 edge selector on " + a.id));
        unary("fermionic-carrier-descent", algebra(), c.descent, true, a -> LocalCarrierDescentTheory.absentData("fermionic-carrier-descent", "FERMIONIC_CARRIER_ABSENT", "no fermionic state carrier on the P7 fibres (BOSONIC_DIMENSION_MATCH_ONLY)"));
        law("A local Q datum is DETERMINED only when Inv_2 of its component is a point; MODULI and OBSTRUCTED are typed statuses and never filled by a choice (AD-215).");
        law("Path independence is certified on the complete path groupoid: the fundamental cycles of a spanning forest (|cycles| = E - V + 1) generate it; sampled walks are never used.");
        law("Global descent exists iff every component of the glued atlas has nonempty Inv_2; the obstruction is a groupoid holonomy obstruction with a witness; no Cech H^1 without a cover.");
        law("Edge-selector and fermionic-carrier descent return typed absences without native data.");
    }
}
