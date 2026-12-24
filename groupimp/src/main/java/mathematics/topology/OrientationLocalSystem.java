package mathematics.topology;

import java.util.List;
import java.util.Map;

/**
 * Explicit orientation torsors on separately named bases, not a caller-set orientation or chirality flag.
 * Every system declares its objects/arrows or cover, fibre, coefficients, transition status,
 * gauge equivalence and local/equivariant-global section status. Undefined native transitions are not zero.
 * In particular an adjoint reversal groupoid, a discrete edge set and an edge-overlap graph are different bases.
 */
public final class OrientationLocalSystem extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public OrientationLocalSystem(String op,DerivationProvenance p,String status,List<String> assumptions,List<String> quotes,Map<String,Object> certificate,Map<String,String> hypotheses) {
        super(op,p,status,assumptions,quotes,certificate,hypotheses);
    }
    @Override protected boolean check() {
        if(!has("systems")||list("systems").isEmpty()||!has("orientation_section_chosen")||z("orientation_section_chosen")||!has("physical_chirality_derived")||z("physical_chirality_derived"))return false;
        for(Object o:list("systems")) {
            if(!(o instanceof Map))return false;Map<?,?> s=(Map<?,?>)o;
            for(String k:new String[]{"base","fibre","coefficient_system","transition_status","equivalence","section_status","provenance"})if(!s.containsKey(k)||s.get(k)==null)return false;
        }
        return true;
    }
}
