package mathematics.topology;

import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Full versus spatial differential/fibre certificate for an explicit comparator, or a typed native absence. */
public final class ResetDifferentialCertificate implements Serializable {
    private static final long serialVersionUID = 1L;
    public enum Status { NATIVE_RESET_NOT_DERIVED, COMPARATOR_DIFFERENTIAL, DIFFERENTIAL_NOT_DEFINED }
    public final ResetDifferentialInput input;
    public final DerivationIdentity identity;
    public final Status status;
    public final boolean differentialDefined, constantRankNearPoint, constantSpatialRankNearPoint;
    public final Integer fullRank, fullNullity, spatialRank, spatialNullity, fullFibreDimension, spatialFibreDimension;
    private final Rational[][] fullKernel, spatialKernel;

    private static final class Data {
        Status status; boolean defined,constantRank,spatialConstantRank;
        Integer fr,fn,sr,sn,ff,sf;
        Rational[][] fk=new Rational[0][],sk=new Rational[0][];
        String canonical() { return status+"\n"+defined+"\n"+constantRank+"\nspatialConstantRank="+spatialConstantRank+"\n"+fr+":"+fn+":"+sr+":"+sn+":"+ff+":"+sf+"\n"+Arrays.deepToString(fk)+"\n"+Arrays.deepToString(sk); }
    }
    private ResetDifferentialCertificate(String operation,ResetDifferentialInput input) {
        this.input=Objects.requireNonNull(input); if(!input.isValid()) throw new IllegalArgumentException("invalid reset input");
        Data d=calculate(input); status=d.status;differentialDefined=d.defined;constantRankNearPoint=d.constantRank;
        fullRank=d.fr;fullNullity=d.fn;spatialRank=d.sr;spatialNullity=d.sn;fullFibreDimension=d.ff;spatialFibreDimension=d.sf;constantSpatialRankNearPoint=d.spatialConstantRank;
        fullKernel=SymmetricTensorSelection.copy(d.fk);spatialKernel=SymmetricTensorSelection.copy(d.sk);
        identity=new DerivationIdentity(operation,input.canonical(),d.canonical(),input.region,input.kind==ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT?DerivationProvenance.DECLARED:DerivationProvenance.EXTERNAL_COMPARATOR);
    }
    public static ResetDifferentialCertificate compute(String operation,ResetDifferentialInput input) { return new ResetDifferentialCertificate(operation,input); }
    private static Data calculate(ResetDifferentialInput input) {
        Data d=new Data();
        if(input.kind==ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT) { d.status=Status.NATIVE_RESET_NOT_DERIVED;return d; }
        if(input.kind==ResetDifferentialInput.Kind.ABSOLUTE_VALUE && input.point.signum()==0) { d.status=Status.DIFFERENTIAL_NOT_DEFINED;d.ff=0;d.sf=0;return d; }
        Rational[][] j,inc;
        if(input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP || input.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP) { j=input.jacobian();inc=input.spatialInclusion();d.constantRank=input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP || input.mapDefinition.affine(); }
        else {
            Rational derivative=input.kind==ResetDifferentialInput.Kind.SQUARE?input.point.multiply(Rational.of(2)):Rational.of(input.point.signum());
            j=new Rational[][]{{derivative}};inc=new Rational[][]{{Rational.ONE}};
            d.constantRank=derivative.signum()!=0;d.ff=0;d.sf=0;
        }
        d.status=Status.COMPARATOR_DIFFERENTIAL;d.defined=true;
        Rational[][] restricted=SymmetricTensorSelection.mul(j,inc);
        d.fr=SymmetricTensorSelection.rank(j);d.fn=j[0].length-d.fr;
        d.sr=SymmetricTensorSelection.rank(restricted);d.sn=inc[0].length-d.sr;
        d.fk=SymmetricTensorSelection.kernel(j).toArray(new Rational[0][]);d.sk=SymmetricTensorSelection.kernel(restricted).toArray(new Rational[0][]);
        d.spatialConstantRank=d.constantRank;
        if(input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP) { d.ff=d.fn;d.sf=d.sn; }
        if(input.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP){
            // A nonzero maximal minor persists locally; rank cannot exceed the dimensional bound.
            d.constantRank=d.constantRank || d.fr==Math.min(j.length,j[0].length);
            d.spatialConstantRank=input.mapDefinition.affine() || d.sr==Math.min(j.length,inc[0].length);
            d.ff=d.constantRank?d.fn:null;d.sf=d.spatialConstantRank?d.sn:null;
        }
        return d;
    }
    private Data data() { Data d=new Data();d.status=status;d.defined=differentialDefined;d.constantRank=constantRankNearPoint;d.spatialConstantRank=constantSpatialRankNearPoint;d.fr=fullRank;d.fn=fullNullity;d.sr=spatialRank;d.sn=spatialNullity;d.ff=fullFibreDimension;d.sf=spatialFibreDimension;d.fk=fullKernel;d.sk=spatialKernel;return d; }
    public Rational[][] fullKernel() { return SymmetricTensorSelection.copy(fullKernel); }
    public Rational[][] spatialKernel() { return SymmetricTensorSelection.copy(spatialKernel); }
    public boolean hasRegisteredProducer(){return identity!=null&&Arrays.asList("NativeResetDifferential.validate-map","NativeResetDifferential.rank-comparison","NativeResetDifferential.differentiate","NativeResetDifferential.spatial-kernel","NativeResetDifferential.full-nullity","NativeResetDifferential.fibre-analysis").contains(identity.operationId)&&isValid();}
    public boolean nativeMap() { return false; }
    public Integer qMetric(){return null;}
    public Integer qFullJac(){return fullNullity;}
    public Integer qEventNative(){return null;}
    public Integer qFibre(){return spatialFibreDimension;}
    public String regularity(){return input.kind==ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT?"NOT_SUPPLIED":differentialDefined?"C_INFINITY_ON_DECLARED_STRATUM":"NONDIFFERENTIABLE_AT_POINT";}
    public String fibreJustification(){return input.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP?"REAL_CONSTANT_RANK_WHERE_CERTIFIED;OTHERWISE_UNKNOWN":input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP?"AFFINE_CONSTANT_RANK":"EXACT_SCALAR_LEVEL_SET_OR_ABSENT";}
    public String certificatePayload() { return data().canonical(); }
    public String field() { return "Q (scalar nonlinear examples interpreted on R with rational evaluation point)"; }
    public boolean isValid() {
        try {if(input==null||identity==null||!input.isValid()) return false;
        String payload=data().canonical();
        return payload.equals(calculate(input).canonical()) && identity.validFor(identity.operationId,input.canonical(),payload,input.region,input.kind==ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT?DerivationProvenance.DECLARED:DerivationProvenance.EXTERNAL_COMPARATOR);}catch(RuntimeException e){return false;}
    }
}
