package mathematics.analytic;

import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Immutable typed evidence attached to Campaign 33 objects: status, coefficient domain, assumptions (hypotheses),
 * checked certificates, unresolved proof obligations, truncation order and an optional rigorous error bound.
 * Certificates record facts that were actually checked by the producing algorithm; hypotheses are not checked.
 */
public final class Evidence implements Serializable {
    private static final long serialVersionUID=1L;
    private final MathStatus status; private final String domain;
    private final List<String> hypotheses, certificates, obligations; private final int truncationOrder; private final Rational errorBound;
    private Evidence(MathStatus s,String d,List<String> h,List<String> c,List<String> o,int t,Rational e) {
        status=Objects.requireNonNull(s); domain=Objects.requireNonNull(d); hypotheses=Collections.unmodifiableList(new ArrayList<>(h)); certificates=Collections.unmodifiableList(new ArrayList<>(c));
        obligations=Collections.unmodifiableList(new ArrayList<>(o)); truncationOrder=t; errorBound=e;
        if(s==MathStatus.CERTIFIED_APPROXIMATION&&e==null) throw new IllegalArgumentException("A certified approximation needs an error bound");
        if(e!=null&&e.signum()<0) throw new IllegalArgumentException("Negative error bound");
    }
    public static Evidence of(MathStatus s,String domain) { return new Evidence(s,domain,Collections.<String>emptyList(),Collections.<String>emptyList(),Collections.<String>emptyList(),-1,null); }
    /** A certified approximation with its rigorous error bound. */
    public static Evidence approximation(String domain,Rational bound) { return new Evidence(MathStatus.CERTIFIED_APPROXIMATION,domain,Collections.<String>emptyList(),Collections.<String>emptyList(),Collections.<String>emptyList(),-1,Objects.requireNonNull(bound)); }
    public Evidence status(MathStatus s) { return new Evidence(s,domain,hypotheses,certificates,obligations,truncationOrder,errorBound); }
    public Evidence hypothesis(String h) { List<String> l=new ArrayList<>(hypotheses); l.add(h); return new Evidence(status,domain,l,certificates,obligations,truncationOrder,errorBound); }
    public Evidence certificate(String c) { List<String> l=new ArrayList<>(certificates); l.add(c); return new Evidence(status,domain,hypotheses,l,obligations,truncationOrder,errorBound); }
    public Evidence obligation(String o) { List<String> l=new ArrayList<>(obligations); l.add(o); return new Evidence(status,domain,hypotheses,certificates,l,truncationOrder,errorBound); }
    public Evidence truncation(int order) { return new Evidence(status,domain,hypotheses,certificates,obligations,order,errorBound); }
    public Evidence errorBound(Rational e) { return new Evidence(status,domain,hypotheses,certificates,obligations,truncationOrder,e); }
    public MathStatus status() { return status; }
    public String domain() { return domain; }
    public List<String> hypotheses() { return hypotheses; }
    public List<String> certificates() { return certificates; }
    public List<String> obligations() { return obligations; }
    /** -1 when the object is not truncated. */
    public int truncationOrder() { return truncationOrder; }
    public Rational errorBound() { return errorBound; }
    @Override public boolean equals(Object o) { if(!(o instanceof Evidence)) return false; Evidence e=(Evidence)o; return status==e.status&&domain.equals(e.domain)&&hypotheses.equals(e.hypotheses)&&certificates.equals(e.certificates)&&obligations.equals(e.obligations)&&truncationOrder==e.truncationOrder&&Objects.equals(errorBound,e.errorBound); }
    @Override public int hashCode() { return Objects.hash(status,domain,hypotheses,certificates,obligations,truncationOrder,errorBound); }
    @Override public String toString() { return status+"["+domain+"; hyp="+hypotheses+"; cert="+certificates.size()+"; open="+obligations+(truncationOrder>=0?"; order="+truncationOrder:"")+(errorBound!=null?"; err<="+errorBound:"")+"]"; }
}
