package algebra.concrete;

/**
 * Session 96 (T7381-T7550) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * Carriers: OccupancyTensor (fold-occupancy-tensor: symmetric rational matrix -&gt; tensor, exact PSD status) and FoldDirection (fold-direction-line: tensor -&gt; line in P(R^n), or NO_SELECTION).
 * B: occupancy, projection, Rayleigh, stability, cascade. C: transition chain on the box carrier (fold-coarea-law, fold-occupancy-moment registered next to the box operations).
 * D: Q generator and gluing. E: A3 / Kempf. F: CC08 and CCM07 comparators (separately typed). G: chirality. H: E8 supports (two implementations) and carrier tests, provenance, gate v31, diagram, export.
 * Rows begin with the certified task number.
 */
final class CCDRFinitePathSession96Operations {
    private CCDRFinitePathSession96Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        algebra.imp.Algebra<mathematics.jordan.OccupancyTensor> occupancy=ConcreteAlgebra.carrier("OccupancyTensor",mathematics.jordan.OccupancyTensor.class,"Symmetric occupancy tensor with exact PSD status and provenance; not a physical fold",x->true);
        algebra.imp.Algebra<mathematics.jordan.FoldDirection> direction=ConcreteAlgebra.carrier("FoldDirection",mathematics.jordan.FoldDirection.class,"Typed fold direction: a line in P(R^n) for a simple minimum, NO_SELECTION otherwise; orientation and dynamics not determined",x->true);
        a.unary("fold-occupancy-tensor",math.rectangularMatrices.algebra(),occupancy,true,mathematics.jordan.OccupancyTensor::of);
        a.unary("fold-rayleigh-certificate",occupancy,math.rectangularMatrices.algebra(),false,mathematics.jordan.OccupancyTensor::rayleighCertificate);
        a.unary("fold-direction-line",occupancy,direction,false,mathematics.jordan.OccupancyTensor::directionLine);
        a.unary("fold-direction-certificate",direction,math.rectangularMatrices.algebra(),false,mathematics.jordan.FoldDirection::certificate);
        a.unary("fold-occupancy-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.occupancy96(v));
        a.unary("fold-projection-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.projection96(v));
        a.unary("fold-rayleigh-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.rayleigh96(v));
        a.unary("fold-stability-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.stability96(v));
        a.unary("fold-cascade-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.cascade96(v));
        a.unary("fold-transition-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.transition96(v));
        a.unary("q-generator-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Q.qGenerator96(v));
        a.unary("q-gluing-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Q.qGluing96(v));
        a.unary("a3-kempf-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Kempf.a3Kempf96(v));
        a.unary("comparator-cc08-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Comparator.cc08(v));
        a.unary("comparator-ccm07-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Comparator.ccm07(v));
        a.unary("comparator-native-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Comparator.nativeCompare(v));
        a.unary("fold-chirality-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Chirality.chirality(v));
        a.unary("e8-support-enumerate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96E8.enumerate(v));
        a.unary("e8-support-independent",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96E8.independent(v));
        a.unary("e8-vinberg-carrier",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96E8.carrier(v));
        a.unary("provenance-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.provenance96(v));
        a.unary("gate-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.gate96(v));
        a.unary("diagram-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.diagram96(v));
        a.unary("export-session96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.exportSession96(v));
        mathematics.jordan.Session96Terminal.bind((name,v)->table(math,name,v));
    }
    /** A registered CCDRFinitePath operation executed through the MathTool flow (same path as the DAOModuleFlow typed entry points). */
    static mathematics.linear.RationalMatrix table(ConcreteMathematics math,String name,mathematics.linear.RationalVector v) {
        algebraflow.IAlgebraFlow<mathematics.linear.RationalMatrix> f=math.flow(math.finiteVectors,java.util.Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath."+name);
        return f.<mathematics.linear.RationalMatrix>collectAlgebraItems().get(0).getResult();
    }
}
