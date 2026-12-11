package mathematics;

import java.io.Serializable;
import java.util.*;

/**
 * Algebraic structure for metric spaces.
 */
public final class MetricSpacesAlgebra implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private List<Object> metrics;
    private Map<java.lang.Object, Object> distanceMaps;
    
    public MetricSpacesAlgebra() {
        this.metrics = new ArrayList<>();
        this.distanceMaps = new HashMap<>();
    }
    
    public List<Object> getMetrics() {
        return Collections.unmodifiableList(metrics);
    }
    
    public void setMetrics(List<Object> metrics) {
        this.metrics = new ArrayList<>(metrics);
    }
    
    public Map<java.lang.Object, Object> getDistanceMaps() {
        return Collections.unmodifiableMap(distanceMaps);
    }
    
    public void addMetric(Object metric) {
        this.metrics.add(metric);
    }
}
