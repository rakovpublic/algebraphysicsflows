package mathematics.topology;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Exact local transition certificate; absent/ordering/queue evidence never manufactures a post-state. */
public final class TransitionState implements Serializable {
    private static final long serialVersionUID = 1L;
    public enum Status { UPDATE_LAW_ABSENT, TRANSITION_COMPARATOR }
    public final Status status;
    public final DerivationIdentity identity;
    public final LocalTransitionRequest request;
    public final RationalVector postState;
    public final boolean globallyWellPosedOnDeclaredSpace, linearConstraintInvariant, preSatisfiesConstraints, postSatisfiesConstraints;
    private final List<String> producers;

    private TransitionState(String operation, LocalTransitionRequest request, List<String> producers) {
        this.request = Objects.requireNonNull(request);
        if (!request.isValid()) throw new IllegalArgumentException("invalid transition input");
        this.producers = Collections.unmodifiableList(new ArrayList<>(producers));
        this.status = request.law.hasMap() ? Status.TRANSITION_COMPARATOR : Status.UPDATE_LAW_ABSENT;
        this.postState = request.law.hasMap() ? request.law.apply(request.preState, request.parameter) : null;
        this.globallyWellPosedOnDeclaredSpace = request.law.hasMap();
        this.linearConstraintInvariant = request.law.hasMap() && tangent(request);
        this.preSatisfiesConstraints = satisfies(request, request.preState);
        this.postSatisfiesConstraints = postState != null && satisfies(request, postState);
        this.identity = new DerivationIdentity(operation, inputCanonical(), outputCanonical(), request.region,
            postState == null ? DerivationProvenance.DECLARED : DerivationProvenance.EXTERNAL_COMPARATOR);
    }
    public static TransitionState apply(String operation, LocalTransitionRequest request) { return new TransitionState(operation, request, Collections.emptyList()); }
    public static TransitionState inspect(String operation, UpdateLaw law) {
        Rational[] zero = new Rational[law.dimension]; Arrays.fill(zero, Rational.ZERO);
        return apply(operation, LocalTransitionRequest.unconstrained(law, new RationalVector(zero), Rational.ZERO));
    }
    public static TransitionState compose(String operation, TransitionState first, TransitionState second) {
        if (!first.isValid() || !second.isValid() || first.postState == null || second.postState == null) throw new IllegalArgumentException("no map/post-state to compose");
        LocalTransitionRequest a=first.request,b=second.request;
        if (!a.law.hash().equals(b.law.hash()) || !a.region.equals(b.region) || !first.postState.equals(b.preState)
            || !Arrays.deepEquals(a.constraints(),b.constraints()) || !Arrays.equals(a.constants(),b.constants())) throw new IllegalArgumentException("incompatible local transition producers");
        LocalTransitionRequest joint=new LocalTransitionRequest(a.law,a.region,a.preState,a.parameter.add(b.parameter),a.constraints(),a.constants());
        TransitionState out=new TransitionState(operation,joint,Arrays.asList(first.identity.runId+":"+first.identity.outputHash,second.identity.runId+":"+second.identity.outputHash));
        if (!out.postState.equals(second.postState)) throw new IllegalStateException("semigroup identity failed");
        return out;
    }
    private static Rational dot(Rational[] row,RationalVector x) { Rational r=Rational.ZERO; for(int j=0;j<row.length;j++) r=r.add(row[j].multiply(x.get(j))); return r; }
    private static boolean tangent(LocalTransitionRequest r) { for(Rational[] row:r.constraints()) if(dot(row,r.law.generator()).signum()!=0) return false; return true; }
    private static boolean satisfies(LocalTransitionRequest r,RationalVector x) { Rational[][] a=r.constraints(); Rational[] c=r.constants(); for(int i=0;i<a.length;i++) if(!dot(a[i],x).equals(c[i])) return false; return true; }
    private String inputCanonical() {
        StringBuilder b=new StringBuilder(request.canonical());
        for(String producer:producers) b.append('\n').append(producer.substring(producer.lastIndexOf(':')+1));
        return b.toString();
    }
    private String outputCanonical() { return status+"\n"+postState+"\n"+globallyWellPosedOnDeclaredSpace+"\n"+linearConstraintInvariant+"\n"+preSatisfiesConstraints+"\n"+postSatisfiesConstraints; }
    public List<String> producers() { return producers; }
    public String certificateInput() { return inputCanonical(); }
    public String certificatePayload() { return outputCanonical(); }
    public boolean nativeTransition() { return false; }
    public boolean isValid() {
        if (!request.isValid() || !identity.validFor(identity.operationId,inputCanonical(),outputCanonical(),request.region,postState==null?DerivationProvenance.DECLARED:DerivationProvenance.EXTERNAL_COMPARATOR)) return false;
        if (!request.law.hasMap()) return status==Status.UPDATE_LAW_ABSENT && postState==null && !globallyWellPosedOnDeclaredSpace && !linearConstraintInvariant && !postSatisfiesConstraints;
        return status==Status.TRANSITION_COMPARATOR && postState.equals(request.law.apply(request.preState,request.parameter)) && globallyWellPosedOnDeclaredSpace
            && linearConstraintInvariant==tangent(request) && preSatisfiesConstraints==satisfies(request,request.preState) && postSatisfiesConstraints==satisfies(request,postState);
    }
}
