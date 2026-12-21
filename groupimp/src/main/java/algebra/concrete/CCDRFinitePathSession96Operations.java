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
        algebra.imp.Algebra<mathematics.jordan.OccupancyTensor> occupancy=ConcreteAlgebra.carrier("OccupancyTensor",mathematics.jordan.OccupancyTensor.class,"Symmetric occupancy tensor with exact PSD status and provenance; not a physical fold",mathematics.jordan.OccupancyTensor::valid);
        algebra.imp.Algebra<mathematics.jordan.FoldDirection> direction=ConcreteAlgebra.carrier("FoldDirection",mathematics.jordan.FoldDirection.class,"Typed fold direction: a line in P(R^n) for a simple minimum, NO_SELECTION otherwise; orientation and dynamics not determined",mathematics.jordan.FoldDirection::valid);
        a.unary("fold-occupancy-tensor",math.rectangularMatrices.algebra(),occupancy,true,mathematics.jordan.OccupancyTensor::of);
        a.unary("fold-rayleigh-certificate",occupancy,math.rectangularMatrices.algebra(),false,mathematics.jordan.OccupancyTensor::rayleighCertificate);
        a.unary("fold-direction-line",occupancy,direction,false,mathematics.jordan.OccupancyTensor::directionLine);
        a.unary("fold-direction-certificate",direction,math.rectangularMatrices.algebra(),false,mathematics.jordan.FoldDirection::certificate);
        deprecated(a,"fold-occupancy-96","fold-occupancy-branch");
        a.unary("fold-occupancy-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.occupancy96(v));
        deprecated(a,"fold-projection-96","fold-quotient-rank-q");
        a.unary("fold-projection-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.projection96(v));
        deprecated(a,"fold-rayleigh-96","fold-tidal-operator");
        a.unary("fold-rayleigh-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.rayleigh96(v));
        deprecated(a,"fold-stability-96","fold-instability-eigenspace");
        a.unary("fold-stability-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.stability96(v));
        deprecated(a,"fold-cascade-96","fold-avalanche");
        a.unary("fold-cascade-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.cascade96(v));
        deprecated(a,"fold-transition-96","fold-direct-vs-sequential");
        a.unary("fold-transition-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Fold.transition96(v));
        deprecated(a,"q-generator-96","q-kato-transport");
        a.unary("q-generator-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Q.qGenerator96(v));
        deprecated(a,"q-gluing-96","q-descent-object");
        a.unary("q-gluing-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Q.qGluing96(v));
        deprecated(a,"a3-kempf-96","a3-hn-filtration");
        a.unary("a3-kempf-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Kempf.a3Kempf96(v));
        deprecated(a,"comparator-cc08-96","sst97-arrow-certificate");
        a.unary("comparator-cc08-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Comparator.cc08(v));
        deprecated(a,"comparator-ccm07-96","sst97-arrow-certificate");
        a.unary("comparator-ccm07-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Comparator.ccm07(v));
        deprecated(a,"comparator-native-96","sst97-arrow-certificate");
        a.unary("comparator-native-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Comparator.nativeCompare(v));
        deprecated(a,"fold-chirality-96","fold-dynamics-theorem");
        a.unary("fold-chirality-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Chirality.chirality(v));
        deprecated(a,"e8-support-enumerate","e8-carrier-closure");
        a.unary("e8-support-enumerate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96E8.enumerate(v));
        deprecated(a,"e8-support-independent","e8-carrier-closure");
        a.unary("e8-support-independent",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96E8.independent(v));
        deprecated(a,"e8-vinberg-carrier","e8-carrier-closure");
        a.unary("e8-vinberg-carrier",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96E8.carrier(v));
        deprecated(a,"provenance-96","sst97-gate");
        a.unary("provenance-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.provenance96(v));
        deprecated(a,"gate-96","sst97-gate");
        a.unary("gate-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.gate96(v));
        deprecated(a,"diagram-96","sst97-gate");
        a.unary("diagram-96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.diagram96(v));
        deprecated(a,"export-session96","sst97-gate");
        a.unary("export-session96",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session96Terminal.exportSession96(v));
        mathematics.jordan.Session96Terminal.bind((name,v)->table(math,name,v));
    }
    /** Session 97 (T7711): the S96 row-table operation keeps its id and byte-identical rows (SHA-256 recorded in session96-adapter-row-hashes.tsv) but is DEPRECATED in favour of a typed S97 family. */
    static final java.util.Map<String,String> DEPRECATED=new java.util.LinkedHashMap<>();
    static void deprecated(CCDRFinitePathAlgebra a,String id,String successor) { DEPRECATED.put(id,successor); a.law("DEPRECATED adapter (S97): CCDRFinitePath."+id+" -> typed successor CCDRFinitePath."+successor+"; rows unchanged (hash-checked)."); }
    /** A registered CCDRFinitePath operation executed through the MathTool flow (same path as the DAOModuleFlow typed entry points). */
    static mathematics.linear.RationalMatrix table(ConcreteMathematics math,String name,mathematics.linear.RationalVector v) {
        algebraflow.IAlgebraFlow<mathematics.linear.RationalMatrix> f=math.flow(math.finiteVectors,java.util.Collections.singletonList(v)).performAlgebraTransfer("CCDRFinitePath."+name);
        return f.<mathematics.linear.RationalMatrix>collectAlgebraItems().get(0).getResult();
    }
}
