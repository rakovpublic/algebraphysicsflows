package mathematics.topology;

import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;
import static mathematics.linear.SymmetricTensorSelection.*;

/** Exact composite-kernel theorem on two actual linear comparator parents and a checked post-leaf map.
 * Neither the request nor the evaluator has a target rank, H1, or q_source argument.
 */
public final class CompositeSpatialRankCertificate extends CertifiedResult {
    private static final long serialVersionUID=1L;
    public static final String OP="NativeResetDifferential.composite-spatial-rank";
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final ResetDifferentialCertificate first,second;private final Rational[][] postLeafMap;
        public Request(ResetDifferentialCertificate first,ResetDifferentialCertificate second,Rational[][] postLeafMap){
            if(first==null||second==null||!first.hasRegisteredProducer()||!second.hasRegisteredProducer()||first.input.kind!=ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP||second.input.kind!=ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP||!first.input.region.equals(second.input.region))throw new IllegalArgumentException("actual registered linear reset parents in same region required");
            ObservableIdentifiabilityCertificate.matrix(postLeafMap);
            Rational[][] j=first.input.jacobian(),i=first.input.spatialInclusion(),next=second.input.spatialInclusion();
            if(j.length!=next.length||next[0].length!=postLeafMap.length||postLeafMap[0].length!=i[0].length||!Arrays.deepEquals(mul(j,i),mul(next,postLeafMap)))throw new IllegalArgumentException("actual post-spatial-leaf compatibility J0 I0 = I1 L required");
            this.first=first;this.second=second;this.postLeafMap=copy(postLeafMap);
        }
        public Rational[][] postLeafMap(){return copy(postLeafMap);}
        public boolean isValid(){try{new Request(first,second,postLeafMap);return true;}catch(RuntimeException e){return false;}}
        public String canonical(){return first.identity.operationId+";"+first.identity.runId+";"+first.identity.outputHash+";"+first.input.canonical()+";"+second.identity.operationId+";"+second.identity.runId+";"+second.identity.outputHash+";"+second.input.canonical()+";postLeafMap="+Arrays.deepToString(postLeafMap);}
    }
    /** S109 typed extension of this SAME exact-sequence owner, not a reset engine. */
    public static final class Space implements Serializable {
        public final String name,field="Q";public final int dimension;
        public Space(String name,int dimension){if(name==null||name.isEmpty()||dimension<=0||dimension>64)throw new IllegalArgumentException("named bounded positive-dimensional Q space required");this.name=name;this.dimension=dimension;}
    }
    public static final class LinearMap implements Serializable {
        public final Space source,target;public final mathematics.linear.RationalMatrix matrix;
        public LinearMap(Space v,Space w,mathematics.linear.RationalMatrix m){if(v==null||w==null||m==null||m.rows()!=w.dimension||m.columns()!=v.dimension)throw new IllegalArgumentException("actual typed map domains required");source=v;target=w;matrix=m;}
    }
    public static final class SerialRequest implements Serializable {
        public final LinearMap cumulative,reset;public final Serial previous;public final Request resetParents;
        public SerialRequest(LinearMap c,LinearMap r,Serial previous){this(c,r,previous,null);}
        private SerialRequest(LinearMap c,LinearMap r,Serial previous,Request actual){if(c==null||r==null||c.target!=r.source||previous!=null&&previous.composition!=c)throw new IllegalArgumentException("same actual intermediate space and cumulative composition parent required");cumulative=c;reset=r;this.previous=previous;resetParents=actual;}
        public boolean valid(){return cumulative.target==reset.source&&(previous==null||previous.composition==cumulative);}
    }
    public static final class Serial implements Serializable {
        public final SerialRequest parents;public final LinearMap composition;public final int previousNullity,nullity,increment,resetNullity;
        public final boolean oneNewLoss,additive;public final List<mathematics.linear.RationalVector> oldKernel,compositeKernel,intersection,intersectionLifts,quotientImages;
        private Serial(SerialRequest q,LinearMap comp,List<mathematics.linear.RationalVector> old,List<mathematics.linear.RationalVector> ker,List<mathematics.linear.RationalVector> meet,List<mathematics.linear.RationalVector> lifts,List<mathematics.linear.RationalVector> images){parents=q;composition=comp;oldKernel=Collections.unmodifiableList(old);compositeKernel=Collections.unmodifiableList(ker);intersection=Collections.unmodifiableList(meet);intersectionLifts=Collections.unmodifiableList(lifts);quotientImages=Collections.unmodifiableList(images);previousNullity=old.size();nullity=ker.size();increment=meet.size();resetNullity=q.reset.source.dimension-q.reset.matrix.rank();oneNewLoss=increment==1;additive=increment==resetNullity;}
        public boolean valid(){return parents.valid()&&nullity==previousNullity+increment;}
    }
    public static Serial serial(SerialRequest q){if(q==null||!q.valid())throw new IllegalArgumentException("typed cumulative/reset parents required");mathematics.linear.RationalMatrix C=q.cumulative.matrix,R=q.reset.matrix,RC=R.multiply(C);LinearMap comp=new LinearMap(q.cumulative.source,q.reset.target,RC);List<mathematics.linear.RationalVector> old=new ArrayList<>(C.nullspace()),ker=new ArrayList<>(RC.nullspace()),meet=new ArrayList<>(),lifts=new ArrayList<>(),images=new ArrayList<>();mathematics.representation.Echelon span=new mathematics.representation.Echelon(q.cumulative.target.dimension);for(mathematics.linear.RationalVector v:ker){mathematics.linear.RationalVector w=C.multiply(v);images.add(w);Rational[] row=new Rational[w.dimension()];for(int i=0;i<row.length;i++)row[i]=w.get(i);if(span.add(row)){meet.add(w);lifts.add(v);}if(!R.multiply(w).equals(new mathematics.linear.RationalVector(mathematics.representation.Echelon.zeros(R.rows()))))throw new IllegalStateException("quotient map lands in ker R");}if(ker.size()!=old.size()+meet.size())throw new IllegalStateException("serial kernel exactness");for(mathematics.linear.RationalVector v:old)if(!RC.multiply(v).equals(new mathematics.linear.RationalVector(mathematics.representation.Echelon.zeros(RC.rows()))))throw new IllegalStateException("kernel inclusion");return new Serial(q,comp,old,ker,meet,lifts,images);}
    /** Reuses actual registered reset parents and the existing checked spatial-leaf square. */
    public static Serial serialFromResets(Request q){if(q==null||!q.isValid())throw new IllegalArgumentException("actual compatible reset/leaf parents required");mathematics.linear.RationalMatrix C=new mathematics.linear.RationalMatrix(q.postLeafMap()),R=new mathematics.linear.RationalMatrix(mul(q.second.input.jacobian(),q.second.input.spatialInclusion()));Space v=new Space("first spatial leaf",C.columns()),w=new Space("matched post spatial leaf",C.rows()),u=new Space("second full target",R.rows());return serial(new SerialRequest(new LinearMap(v,w,C),new LinearMap(w,u,R),null,q));}
    public static final class DerivativeRequest implements Serializable {
        public final ResetStateCertificate first,second;public final mathematics.linear.RationalMatrix postLeafMap;
        public DerivativeRequest(ResetStateCertificate a,ResetStateCertificate b,mathematics.linear.RationalMatrix leaf){if(a==null||b==null||leaf==null||!a.isValid()||!b.isValid()||a.postState==null||!a.postState.equals(b.input.preState)||!a.input.reset.input.region.equals(b.input.reset.input.region)||a.input.reset.input.kind!=ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP||b.input.reset.input.kind!=ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP)throw new IllegalArgumentException("actual matched polynomial pre/post-state derivative parents required");List<ResetMapDefinition.Component> target=a.input.reset.input.mapDefinition.codomain(),source=b.input.reset.input.mapDefinition.domain();if(target.size()!=source.size())throw new IllegalArgumentException("nonlinear intermediate domain dimensions");for(int i=0;i<target.size();i++)if(target.get(i)!=source.get(i))throw new IllegalArgumentException("same actual addressed nonlinear intermediate components required");if(a.input.constraints!=null&&!a.eventConstraintTransportVerified()||b.input.constraints!=null&&!b.eventConstraintTransportVerified())throw new IllegalArgumentException("supplied nonlinear constraint transport must hold");mathematics.linear.RationalMatrix J=new mathematics.linear.RationalMatrix(a.input.reset.input.jacobian()),I=new mathematics.linear.RationalMatrix(a.input.reset.input.spatialInclusion()),next=new mathematics.linear.RationalMatrix(b.input.reset.input.spatialInclusion());if(!J.multiply(I).equals(next.multiply(leaf)))throw new IllegalArgumentException("matched nonlinear spatial inclusion/chain-rule square required");first=a;second=b;postLeafMap=leaf;}
        public boolean valid(){try{new DerivativeRequest(first,second,postLeafMap);return true;}catch(RuntimeException e){return false;}}
    }
    public static final class DerivativeSerial implements Serializable {
        public final DerivativeRequest parents;public final Serial exactSequence;
        private DerivativeSerial(DerivativeRequest q,Serial s){parents=q;exactSequence=s;}
        public boolean valid(){return parents.valid()&&exactSequence.valid();}
    }
    public static DerivativeSerial serialDerivatives(DerivativeRequest q){if(q==null||!q.valid())throw new IllegalArgumentException("actual matched nonlinear derivative/leaf parents required");mathematics.linear.RationalMatrix C=q.postLeafMap,R=new mathematics.linear.RationalMatrix(mul(q.second.input.reset.input.jacobian(),q.second.input.reset.input.spatialInclusion()));Space v=new Space("first spatial tangent at actual prestate",C.columns()),w=new Space("matched second tangent at actual poststate",C.rows()),u=new Space("second reset target tangent",R.rows());return new DerivativeSerial(q,serial(new SerialRequest(new LinearMap(v,w,C),new LinearMap(w,u,R),null)));}
    private final Request request;
    private CompositeSpatialRankCertificate(Request r,Map<String,Object> d){super(OP,DerivationProvenance.EXTERNAL_COMPARATOR,"COMPOSITE_KERNEL_EXACT_SEQUENCE",Arrays.asList("Two declared linear maps; explicit injective leaves and exact leaf compatibility","Not native resets; not a physical event history"),Collections.singletonList("0 -> ker L -> ker(KL) -> ker K intersect im L -> 0"),immutableCertificate(d),h().put("post leaf compatibility checked",true).nc("native physical spatial identification").map());request=r;}
    public static CompositeSpatialRankCertificate compute(Request r){if(r==null||!r.isValid())throw new IllegalArgumentException("compatible actual reset parents required");CompositeSpatialRankCertificate p=new CompositeSpatialRankCertificate(r,data(r));return new CompositeSpatialRankCertificate(r,executionCertificate(p,r.canonical(),r.first.input.region));}
    protected boolean check(){try{Map<?,?> e=(Map<?,?>)certificate().get("execution");return request.isValid()&&executionValid()&&request.canonical().equals(e.get("input_canonical"))&&request.first.input.region.equals(e.get("region"))&&jsonWithoutCertificateField("execution").equals(new CompositeSpatialRankCertificate(request,data(request)).json());}catch(RuntimeException e){return false;}}
    public CompositeSpatialRankCertificate withCertificate(Map<String,Object> c){Map<String,Object>d=new LinkedHashMap<>(c);d.remove("execution");CompositeSpatialRankCertificate p=new CompositeSpatialRankCertificate(request,d);return new CompositeSpatialRankCertificate(request,executionCertificate(p,request.canonical(),request.first.input.region));}
    private static Map<String,Object> data(Request r){Rational[][] l=r.postLeafMap,k=mul(r.second.input.jacobian(),r.second.input.spatialInclusion()),kl=mul(k,l);List<Rational[]> imageIntersection=new ArrayList<>();
        for(Rational[] v:kernel(kl)){Rational[] w=apply(l,v);List<Rational[]> extended=new ArrayList<>(imageIntersection);extended.add(w);if(rank(extended)>imageIntersection.size())imageIntersection.add(w);}
        int ql=l[0].length-rank(l),qk=k[0].length-rank(k),qn=l[0].length-rank(kl),meet=imageIntersection.size();
        if(qn!=ql+meet)throw new IllegalStateException("exact sequence identity failed");
        return c().put("field","Q").put("region",r.first.input.region).put("first_operation",r.first.identity.operationId).put("first_run",r.first.identity.runId).put("first_hash",r.first.identity.outputHash).put("first_input",r.first.input.canonical()).put("second_operation",r.second.identity.operationId).put("second_run",r.second.identity.runId).put("second_hash",r.second.identity.outputHash).put("second_input",r.second.input.canonical()).put("J0",r.first.input.jacobian()).put("I0",r.first.input.spatialInclusion()).put("J1",r.second.input.jacobian()).put("I1",r.second.input.spatialInclusion()).put("L",l).put("K",k).put("KL",kl).put("intersection_basis",imageIntersection).put("intersection_dimension",meet).put("q_first",ql).put("q_second",qk).put("q_eff",ql+qk).put("q_net",qn).put("additive",qn==ql+qk).put("kerK_contained_in_imL",meet==qk).put("q_fullJac_first",r.first.fullNullity).put("q_fullJac_second",r.second.fullNullity).put("q_fibre_net",qn).put("q_event_native",null).put("geometric_delta_D",null).put("elementary_event_count",null).put("declared_map_count",2).put("native_physical_admission",false).put("H1_used",false).put("proof","L maps ker(KL) onto ker K intersect im L with kernel ker L. Exactness gives the nullity formula; injection of I1 proves ker(J0 I0)=ker L. Constant-rank linear fibres have q_net dimension, not a native dimension-loss identification.").map();}
}
