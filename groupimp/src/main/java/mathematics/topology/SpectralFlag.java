package mathematics.topology;

import java.io.Serializable;
import java.util.*;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

/** Exact gap/tie certificate. A basis describes an entire eigenspace; it never selects a line in a tie. */
public final class SpectralFlag implements Serializable {
    private static final long serialVersionUID=1L;
    public enum Status { CANONICAL_GAP_FLAG, SPECTRAL_FLAG_NOT_CANONICAL, ALGEBRAIC_EXTENSION_REQUIRED, RESOURCE_LIMIT, SPATIAL_METRIC_ABSENT, OCCUPANCY_TENSOR_ABSENT, METRIC_AND_TENSOR_ABSENT }
    public final SpectralFlagRequest input;
    public final DerivationIdentity identity;
    public final Status status;
    public final RationalMatrix endomorphism,projector,clusterProjector,lowerProjector;
    public final Integer selectedRank,qSel,lowerRank,clusterRank,ambiguityDimension;
    public final Rational minimumEigenvalue,gapLower,gapUpper;
    public final String characteristicPolynomial,coefficientField,regularity="finite-dimensional positive-definite spatial space";
    public final SymmetricTensorSelection.AlgebraicResolution algebraicResolution;
    public final SymmetricTensorSelection.ProjectorSum algebraicProjector,algebraicCluster,algebraicLower;
    private final String frontier;
    private final List<Rational> eigenvalues;
    private final List<Integer> multiplicities;
    private final List<List<RationalVector>> eigenspaces;
    private SpectralFlag(String operation,SpectralFlagRequest r){this(operation,r,true);}
    /** Pure replay uses the same existing exact engine but allocates no execution identity. */
    private SpectralFlag(String operation,SpectralFlagRequest r,boolean bindExecution) {
        input=r;
        RationalMatrix m=null,p=null,c=null,l=null;Integer sr=null,qs=null,lr=null,cr=null,ad=null;
        Rational minimum=null,lo=null,hi=null;String poly="NOT_COMPUTED",detail="";Status s;
        SymmetricTensorSelection.AlgebraicResolution af=null;
        SymmetricTensorSelection.ProjectorSum ap=null,ac=null,al=null;
        List<Rational> values=new ArrayList<>();List<Integer> mult=new ArrayList<>();List<List<RationalVector>> spaces=new ArrayList<>();
        if(r.metric==null&&r.tensor==null)s=Status.METRIC_AND_TENSOR_ABSENT;
        else if(r.metric==null)s=Status.SPATIAL_METRIC_ABSENT;
        else if(r.tensor==null)s=Status.OCCUPANCY_TENSOR_ABSENT;
        else {
            m=r.metric.inverse().multiply(r.tensor);poly=m.characteristicPolynomial().toString();
            try{values.addAll(m.rationalEigenvalues());}catch(MathFailure rationalSearchLimit){if(rationalSearchLimit.kind()!=MathFailure.Kind.IMPLEMENTATION_FAILURE)throw rationalSearchLimit;/* Complete Sturm branch: no rational factor search needed. */}
            int known=0;
            for(Rational v:values){List<RationalVector> b=m.eigenspace(v);int multiplicity=m.eigenvalueMultiplicity(v);
                if(b.size()!=multiplicity)throw new IllegalStateException("self-adjoint eigenspace multiplicity mismatch");
                known+=multiplicity;mult.add(multiplicity);spaces.add(Collections.unmodifiableList(new ArrayList<>(b)));}
            if(known!=r.dimension){
                try{
                    af=SymmetricTensorSelection.algebraicResolution(array(r.metric),array(r.tensor));qs=af.roots().get(0).multiplicity;
                    SymmetricTensorSelection.RootInterval first=af.roots().get(0);
                    for(Rational value:values)if(value.compareTo(first.lower)>0&&value.compareTo(first.upper)<=0)minimum=value;
                    List<Integer> below=new ArrayList<>();int start=0,tied=-1;
                    for(int i=0;i<af.roots().size();i++){
                        int end=start+af.roots().get(i).multiplicity;
                        if(start<r.cut&&r.cut<end){tied=i;break;}
                        if(end<=r.cut)below.add(i);start=end;
                    }
                    if(tied>=0){
                        lr=start;cr=af.roots().get(tied).multiplicity;ad=(r.cut-start)*(start+cr-r.cut);
                        al=af.sum(below);ac=af.sum(Collections.singletonList(tied));s=Status.SPECTRAL_FLAG_NOT_CANONICAL;
                    }else{
                        ap=af.sum(below);al=ap;ac=af.sum(Collections.emptyList());sr=ap.rank;lr=sr;cr=0;ad=0;
                        if(sr!=r.cut)throw new IllegalStateException("algebraic cut rank mismatch");
                        if(r.cut==0)p=zero(r.dimension);else if(r.cut==r.dimension)p=RationalMatrix.identity(r.dimension);
                        s=Status.CANONICAL_GAP_FLAG;
                    }
                }catch(SymmetricTensorSelection.SpectralLimit limit){s=Status.RESOURCE_LIMIT;detail=limit.getMessage();}
            }
            else {
                qs=mult.get(0);minimum=values.get(0);int start=0,index=-1;
                for(int i=0;i<mult.size();i++){int end=start+mult.get(i);if(start<r.cut&&r.cut<end){index=i;break;}start=end;}
                if(index>=0){
                    lr=start;cr=mult.get(index);ad=(r.cut-start)*(start+cr-r.cut);
                    List<RationalVector> below=new ArrayList<>();for(int i=0;i<index;i++)below.addAll(spaces.get(i));
                    l=project(below,r.metric);c=project(spaces.get(index),r.metric);s=Status.SPECTRAL_FLAG_NOT_CANONICAL;
                    lo=values.get(index);hi=values.get(index);
                }else{
                    List<RationalVector> chosen=new ArrayList<>();int count=0;
                    for(int i=0;i<values.size();i++){if(count<r.cut){chosen.addAll(spaces.get(i));lo=values.get(i);}else if(hi==null)hi=values.get(i);count+=mult.get(i);}
                    p=project(chosen,r.metric);sr=r.cut;lr=r.cut;cr=0;ad=0;l=p;c=zero(r.dimension);s=Status.CANONICAL_GAP_FLAG;
                    if(!p.multiply(p).equals(p)||!p.transpose().multiply(r.metric).equals(r.metric.multiply(p))||!p.multiply(m).equals(m.multiply(p))||p.rank()!=r.cut)throw new IllegalStateException("spectral projector certificate failed");
                }
            }
        }
        status=s;endomorphism=m;projector=p;clusterProjector=c;lowerProjector=l;selectedRank=sr;qSel=qs;lowerRank=lr;clusterRank=cr;ambiguityDimension=ad;
        minimumEigenvalue=minimum;gapLower=lo;gapUpper=hi;characteristicPolynomial=poly;
        algebraicResolution=af;algebraicProjector=ap;algebraicCluster=ac;algebraicLower=al;frontier=detail;
        coefficientField=af==null?"Q":"REAL_ALGEBRAIC_OVER_Q";
        eigenvalues=Collections.unmodifiableList(values);multiplicities=Collections.unmodifiableList(mult);eigenspaces=Collections.unmodifiableList(spaces);
        identity=bindExecution?new DerivationIdentity(operation,r.canonical(),payload(),r.region,DerivationProvenance.EXTERNAL_COMPARATOR):null;
    }
    public static SpectralFlag compute(String operation,SpectralFlagRequest input){if(input==null||!input.isValid())throw new IllegalArgumentException("valid spectral request required");return new SpectralFlag(operation,input);}
    static RationalMatrix zero(int n){return RationalMatrix.identity(n).scale(Rational.ZERO);}
    static RationalMatrix columns(List<RationalVector> basis,int n){
        Rational[][] b=new Rational[n][basis.size()];for(int i=0;i<n;i++)for(int j=0;j<basis.size();j++)b[i][j]=basis.get(j).get(i);return new RationalMatrix(b);
    }
    static RationalMatrix project(List<RationalVector> basis,RationalMatrix metric){
        if(basis.isEmpty())return zero(metric.rows());RationalMatrix b=columns(basis,metric.rows());
        return b.multiply(b.transpose().multiply(metric).multiply(b).inverse()).multiply(b.transpose()).multiply(metric);
    }
    public static final class GapDerivativeRequest implements Serializable {
        private static final long serialVersionUID=1L;
        public final SpectralFlag flag;
        public final RationalMatrix metricDerivative,tensorDerivative;
        public GapDerivativeRequest(SpectralFlag flag,RationalMatrix metricDerivative,RationalMatrix tensorDerivative) {
            this.flag=flag;this.metricDerivative=metricDerivative;this.tensorDerivative=tensorDerivative;
            if(!valid())throw new IllegalArgumentException("actual spectral flag and symmetric supplied metric and tensor derivatives required");
        }
        public boolean valid(){try{
            if(flag==null||!flag.isValid()||metricDerivative==null||tensorDerivative==null)return false;
            SpectralFlagRequest.symmetric(metricDerivative,flag.input.dimension);
            SpectralFlagRequest.symmetric(tensorDerivative,flag.input.dimension);
            return true;
        }catch(RuntimeException malformed){return false;}}
    }

    /** Formal derivative of a gap projector, not the derivative of a selected native trajectory. */
    public static final class GapDerivative implements Serializable {
        private static final long serialVersionUID=1L;
        public enum Status { DERIVED_ON_DECLARED_TANGENT, NO_CANONICAL_GAP, RATIONAL_SPLITTING_REQUIRED }
        public final GapDerivativeRequest parents;
        public final Status status;
        public final RationalMatrix endomorphismDerivative,projectorDerivative;
        public final String scope="SUPPLIED_SPATIAL_TENSOR_AND_METRIC_TANGENT; not native source evolution, occupancy choice, or event";
        private GapDerivative(GapDerivativeRequest p){
            parents=p;
            var flag=p.flag;
            var g=flag.input.metric;
            int n=flag.input.dimension;
            if(flag.status!=SpectralFlag.Status.CANONICAL_GAP_FLAG){
                status=Status.NO_CANONICAL_GAP;endomorphismDerivative=null;projectorDerivative=null;return;
            }
            endomorphismDerivative=g.inverse().multiply(p.tensorDerivative.add(p.metricDerivative.multiply(flag.endomorphism).scale(Rational.of(-1))));
            int cut=flag.input.cut;
            if(cut==0||cut==n)projectorDerivative=zero(n);
            else if(flag.projector==null||flag.algebraicResolution!=null){
                status=Status.RATIONAL_SPLITTING_REQUIRED;projectorDerivative=null;return;
            }else{
                List<RationalVector> basis=new ArrayList<>();List<Rational> values=new ArrayList<>();
                for(int b=0;b<flag.eigenvalues.size();b++)for(var v:flag.eigenspaces.get(b)){
                    basis.add(v);values.add(flag.eigenvalues.get(b));
                }
                var e=columns(basis,n);var inv=e.inverse();
                var a=inv.multiply(endomorphismDerivative).multiply(e);
                var dp=new Rational[n][n];
                for(int i=0;i<n;i++)for(int j=0;j<n;j++){
                    if((i<cut)==(j<cut)) dp[i][j]=Rational.ZERO;
                    else dp[i][j]=a.get(i,j).multiply(Rational.of(j<cut?1:-1)).divide(values.get(j).subtract(values.get(i)));
                }
                projectorDerivative=e.multiply(new RationalMatrix(dp)).multiply(inv);
            }
            var q=flag.projector;var dq=projectorDerivative;var a=flag.endomorphism;var da=endomorphismDerivative;
            if(!q.multiply(dq).add(dq.multiply(q)).equals(dq)
                    || !da.multiply(q).add(a.multiply(dq)).equals(dq.multiply(a).add(q.multiply(da)))
                    || !dq.transpose().multiply(g).add(q.transpose().multiply(p.metricDerivative)).equals(g.multiply(dq).add(p.metricDerivative.multiply(q)))) {
                throw new IllegalStateException("projector idempotence, commutation or metric tangent square failed");
            }
            status=Status.DERIVED_ON_DECLARED_TANGENT;
        }
        public boolean valid(){return parents.valid();}
    }

    public static GapDerivative differentiateGap(GapDerivativeRequest p){
        if(p==null||!p.valid())throw new IllegalArgumentException("actual supplied spectral gap tangent required");
        return new GapDerivative(p);
    }

    public List<Rational> eigenvalues(){return eigenvalues;}
    public List<Integer> multiplicities(){return multiplicities;}
    public List<List<RationalVector>> eigenspaces(){return eigenspaces;}
    private static Rational[][] array(RationalMatrix m){Rational[][] a=new Rational[m.rows()][m.columns()];for(int i=0;i<m.rows();i++)for(int j=0;j<m.columns();j++)a[i][j]=m.get(i,j);return a;}
    public boolean nativeSelection(){return false;}
    public String certificatePayload(){return payload();}
    public String unresolvedReason(){return status==Status.RESOURCE_LIMIT?frontier:status==Status.ALGEBRAIC_EXTENSION_REQUIRED?"Legacy unresolved algebraic spectral representation":"";}
    private String payload(){return status+";M="+endomorphism+";char="+characteristicPolynomial+";eigenvalues="+eigenvalues+";multiplicities="+multiplicities+";spaces="+eigenspaces+";P="+projector+";cluster="+clusterProjector+";lower="+lowerProjector+";rank="+selectedRank+";qSel="+qSel+";moduli="+ambiguityDimension+(algebraicResolution==null?"":";algebraic="+algebraicResolution.canonical()+";selected="+algebraicProjector+";cluster="+algebraicCluster+";lower="+algebraicLower)+((frontier==null||frontier.isEmpty())?"":";resource="+frontier);}
    public boolean isValid(){try{if(input==null||!input.isValid()||identity==null||!identity.validFor(identity.operationId,input.canonical(),payload(),input.region,DerivationProvenance.EXTERNAL_COMPARATOR))return false;SpectralFlag expected=new SpectralFlag(identity.operationId,input,false);return payload().equals(expected.payload())&&Objects.equals(lowerRank,expected.lowerRank)&&Objects.equals(clusterRank,expected.clusterRank)&&Objects.equals(minimumEigenvalue,expected.minimumEigenvalue)&&Objects.equals(gapLower,expected.gapLower)&&Objects.equals(gapUpper,expected.gapUpper)&&Objects.equals(coefficientField,expected.coefficientField)&&Objects.equals(frontier,expected.frontier);}catch(RuntimeException malformed){return false;}}
}
