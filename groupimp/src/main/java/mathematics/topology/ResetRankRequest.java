package mathematics.topology;

import java.io.Serializable;
import java.util.Objects;

/** A requested rank role is not itself evidence for that role. Missing exact evidence remains explicit. */
public final class ResetRankRequest implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Quantity { METRIC, FULL_JACOBIAN_NULLITY, SPATIAL_COMPARATOR_NULLITY, NATIVE_SPATIAL_EVENT, FULL_FIBRE_DIMENSION, SPATIAL_FIBRE_DIMENSION, SOURCE_HARD_CORE }
    public enum Evidence { EXACT_PARENT, NUMERICAL_ESTIMATE, METRIC_ONLY, SOURCE_PRESCRIPTION }
    public final ResetRankRecord parent;
    public final Quantity quantity;
    public final Evidence evidence;
    public final int claimedValue;
    public ResetRankRequest(ResetRankRecord parent,Quantity quantity,Evidence evidence,int claimedValue){this.parent=parent;this.quantity=Objects.requireNonNull(quantity);this.evidence=Objects.requireNonNull(evidence);if(claimedValue<0||claimedValue>12)throw new IllegalArgumentException("rank claim outside declared dimension cap12");this.claimedValue=claimedValue;}
    public boolean isValid(){return quantity!=null&&evidence!=null&&claimedValue>=0&&claimedValue<=12;}
    public String canonical(){return "ResetRankRequest-v1\n"+quantity+"\n"+evidence+"\n"+claimedValue+"\n"+(parent==null?"PARENT_NOT_SUPPLIED":parent.json());}
}
