package mathematics.topology;

import java.io.Serializable;
import java.util.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;

/** Actual declared-map post-state and supplied constraint identity, revalidated by pure exact recomputation. */
public final class ResetStateCertificate implements Serializable,ConstraintTransportResult {
    private static final long serialVersionUID=1L;
    public enum Status { RESET_TRANSPORT_NOT_DERIVED, CONSTRAINT_MAP_ABSENT, DECLARED_CONSTRAINT_TRANSPORT_VERIFIED, CONSTRAINT_TRANSPORT_FAILED, NONLINEAR_CONSTRAINT_TRANSPORT_NOT_DERIVED }
    public final ResetStateRequest input;
    public final DerivationIdentity identity,resetProducer;
    public final RationalVector postState,preResidual,postResidual;
    public final RationalMatrix generatorCommutationResidual;
    public final RationalVector constantTransportResidual;
    public final Status status;
    public final boolean moduleMapVerified;
    private final List<ResetMapDefinition.Polynomial> polynomialResiduals,polynomialDifferentialResiduals;
    public final RationalMatrix polynomialMultiplierAtPoint;
    private static final class Data {
        RationalVector post,pr,qr,constant;RationalMatrix residual;boolean verified;Status status;
        List<ResetMapDefinition.Polynomial> polys=Collections.emptyList(),differentials=Collections.emptyList();RationalMatrix pointMultiplier;
        String payload(){String s=status+";post="+post+";preResidual="+pr+";postResidual="+qr+";AJ-TA="+residual+";Tb-d="+constant+";verified="+verified;for(ResetMapDefinition.Polynomial p:polys)s+=";polynomialResidual="+p.canonical();if(pointMultiplier!=null)s+=";polynomialMultiplierAtPoint="+pointMultiplier;for(ResetMapDefinition.Polynomial p:differentials)s+=";differentialModuloConstraintResidual="+p.canonical();return s;}
    }
    private static Data calculate(ResetStateRequest r){
        Data d=new Data();
        if(r.preState==null||r.reset.input.kind==ResetDifferentialInput.Kind.NATIVE_MAP_ABSENT){d.status=Status.RESET_TRANSPORT_NOT_DERIVED;return d;}
        boolean linear=r.reset.input.kind==ResetDifferentialInput.Kind.DECLARED_LINEAR_MAP;
        boolean polynomial=r.reset.input.kind==ResetDifferentialInput.Kind.DECLARED_POLYNOMIAL_MAP;
        RationalMatrix j=linear?new RationalMatrix(r.reset.input.jacobian()):null;
        if(linear)d.post=j.multiply(r.preState);
        else if(polynomial)d.post=new RationalVector(r.reset.input.mapDefinition.evaluate(r.reset.input.spatialLeaf.point()));
        else{Rational x=r.preState.get(0);d.post=new RationalVector(r.reset.input.kind==ResetDifferentialInput.Kind.SQUARE?x.multiply(x):x.signum()<0?x.negate():x);}
        if(r.constraints==null){d.status=Status.CONSTRAINT_MAP_ABSENT;return d;}
        ResetStateRequest.ConstraintModule c=r.constraints;
        d.pr=c.preGenerators.multiply(r.preState).add(c.preConstants.scale(Rational.of(-1)));
        d.qr=c.postGenerators.multiply(d.post).add(c.postConstants.scale(Rational.of(-1)));
        if(!linear&&!polynomial){d.status=Status.NONLINEAR_CONSTRAINT_TRANSPORT_NOT_DERIVED;return d;}
        if(c.polynomialCoefficients()!=null){polynomialModule(r,d,c);d.status=d.verified?Status.DECLARED_CONSTRAINT_TRANSPORT_VERIFIED:Status.CONSTRAINT_TRANSPORT_FAILED;return d;}
        d.constant=c.coefficients.multiply(c.preConstants).add(c.postConstants.scale(Rational.of(-1)));
        if(linear){d.residual=c.postGenerators.multiply(j).subtract(c.coefficients.multiply(c.preGenerators));d.verified=d.residual.isZero()&&zero(d.constant);}
        else {
            ResetMapDefinition map=r.reset.input.mapDefinition;RationalMatrix ta=c.coefficients.multiply(c.preGenerators);List<ResetMapDefinition.Polynomial> out=new ArrayList<>();d.verified=true;
            for(int row=0;row<c.postGenerators.rows();row++){
                Rational[] weights=new Rational[map.codomainDimension()],minusTA=new Rational[map.domainDimension()];
                for(int col=0;col<weights.length;col++)weights[col]=c.postGenerators.get(row,col);
                for(int col=0;col<minusTA.length;col++)minusTA[col]=ta.get(row,col).negate();
                ResetMapDefinition.Polynomial p=map.linearCombination(weights,d.constant.get(row)).add(ResetMapDefinition.Polynomial.affine(minusTA,Rational.ZERO));out.add(p);d.verified&=p.isZero();
            }
            d.polys=Collections.unmodifiableList(out);
        }
        if(d.verified&&!d.qr.equals(c.coefficients.multiply(d.pr)))throw new IllegalStateException("constraint residual transport does not commute");
        d.status=d.verified?Status.DECLARED_CONSTRAINT_TRANSPORT_VERIFIED:Status.CONSTRAINT_TRANSPORT_FAILED;return d;
    }
    /** Verify supplied C R-d=T(x)(A x-b) and its product-rule differential identity modulo the pre-constraint ideal. */
    private static void polynomialModule(ResetStateRequest r,Data d,ResetStateRequest.ConstraintModule c){
        ResetMapDefinition map=r.reset.input.mapDefinition;int n=map.domainDimension(),s=c.preGenerators.rows(),t=c.postGenerators.rows();Rational[] point=r.reset.input.spatialLeaf.point(),zero=new Rational[n];Arrays.fill(zero,Rational.ZERO);Rational[][] a=new Rational[s][n],atPoint=new Rational[t][s];for(int i=0;i<s;i++)for(int k=0;k<n;k++)a[i][k]=c.preGenerators.get(i,k);List<ResetMapDefinition.Polynomial> identities=new ArrayList<>(),commutations=new ArrayList<>();d.verified=true;
        for(int i=0;i<t;i++){
            Rational[] weights=new Rational[map.codomainDimension()];for(int k=0;k<weights.length;k++)weights[k]=c.postGenerators.get(i,k);ResetMapDefinition.Polynomial lhs=map.linearCombination(weights,c.postConstants.get(i).negate()),rhs=ResetMapDefinition.Polynomial.affine(zero,Rational.ZERO);
            for(int j=0;j<s;j++){ResetMapDefinition.Polynomial coefficient=c.polynomialCoefficients().get(i).get(j);atPoint[i][j]=coefficient.evaluate(point);rhs=rhs.add(coefficient.multiplyAffine(a[j],c.preConstants.get(j).negate()));}
            ResetMapDefinition.Polynomial residual=lhs.add(rhs.scale(Rational.of(-1)));identities.add(residual);d.verified&=residual.isZero();
            for(int k=0;k<n;k++){ResetMapDefinition.Polynomial differential=lhs.derivative(k);for(int j=0;j<s;j++){ResetMapDefinition.Polynomial coefficient=c.polynomialCoefficients().get(i).get(j);differential=differential.add(coefficient.scale(a[j][k]).scale(Rational.of(-1))).add(coefficient.derivative(k).multiplyAffine(a[j],c.preConstants.get(j).negate()).scale(Rational.of(-1)));}commutations.add(differential);d.verified&=differential.isZero();}
        }
        d.polys=Collections.unmodifiableList(identities);d.differentials=Collections.unmodifiableList(commutations);d.pointMultiplier=new RationalMatrix(atPoint);if(d.verified&&!d.qr.equals(d.pointMultiplier.multiply(d.pr)))throw new IllegalStateException("polynomial constraint residual transport does not commute at actual point");
    }
    private ResetStateCertificate(String operation,ResetStateRequest r){
        input=r;resetProducer=r.reset.identity;Data d=calculate(r);postState=d.post;preResidual=d.pr;postResidual=d.qr;generatorCommutationResidual=d.residual;constantTransportResidual=d.constant;moduleMapVerified=d.verified;status=d.status;polynomialResiduals=d.polys;polynomialDifferentialResiduals=d.differentials;polynomialMultiplierAtPoint=d.pointMultiplier;
        identity=new DerivationIdentity(operation,r.canonical(),payload(),r.reset.input.region,DerivationProvenance.EXTERNAL_COMPARATOR);
    }
    private static boolean registered(String operation){return Arrays.asList("NativeResetDifferential.apply-reset","NativeResetDifferential.constraint-transport").contains(operation);}
    public static ResetStateCertificate compute(String operation,ResetStateRequest r){if(!registered(operation)||r==null||!r.isValid())throw new IllegalArgumentException("registered reset-state operation and valid request required");return new ResetStateCertificate(operation,r);}
    @Override public DerivationIdentity producingIdentity(){return identity;}
    @Override public DerivationIdentity differentialParentIdentity(){return resetProducer;}
    @Override public Status transportStatus(){return status;}
    @Override public Optional<RationalVector> actualPostState(){return Optional.ofNullable(postState);}
    @Override public Optional<RationalVector> preConstraintResidual(){return Optional.ofNullable(preResidual);}
    @Override public Optional<RationalVector> postConstraintResidual(){return Optional.ofNullable(postResidual);}
    @Override public boolean generatorIdentityVerified(){return isValid()&&moduleMapVerified;}
    @Override public boolean constraintEventPreserved(){return eventConstraintTransportVerified();}
    @Override public boolean nativeTransportDerived(){return nativeReset();}
    public boolean nativeReset(){return false;}

    public enum DeclaredLeafStatus {
        NO_ADDRESSED_LEAF_OR_CONSTRAINT_MODULE, ANCHOR_OFF_PRE_LOCUS,
        DIRECTION_LEAVES_PRE_LOCUS, TRANSPORT_IDENTITY_UNVERIFIED, VERIFIED_DECLARED_TRANSPORT
    }

    /** Audit the affine leaf already owned by this result's addressed reset. No external
     * point, inclusion or constraint module can be substituted. A verified module identity
     * transports the entire leaf only when A x=b and A I=0. This is not native admission.
     * The view is derived on demand; it changes neither the serialized payload nor event semantics.
     */
    public DeclaredLeafStatus declaredLeafTransport() {
        if (!isValid()) throw new IllegalStateException("invalid reset-state certificate");
        SpatialTangentEmbedding leaf = input.reset.input.spatialLeaf;
        if (leaf == null || input.constraints == null || input.preState == null)
            return DeclaredLeafStatus.NO_ADDRESSED_LEAF_OR_CONSTRAINT_MODULE;
        if (!preSatisfiesConstraints()) return DeclaredLeafStatus.ANCHOR_OFF_PRE_LOCUS;
        if (!input.constraints.preGenerators.multiply(new RationalMatrix(leaf.inclusion())).isZero())
            return DeclaredLeafStatus.DIRECTION_LEAVES_PRE_LOCUS;
        return moduleMapVerified && postSatisfiesConstraints()
                ? DeclaredLeafStatus.VERIFIED_DECLARED_TRANSPORT : DeclaredLeafStatus.TRANSPORT_IDENTITY_UNVERIFIED;
    }

    public String certificatePayload(){return payload();}
    public List<ResetMapDefinition.Polynomial> polynomialConstraintResiduals(){return polynomialResiduals;}
    public List<ResetMapDefinition.Polynomial> polynomialDifferentialResiduals(){return polynomialDifferentialResiduals;}
    public boolean eventConstraintTransportVerified(){return postState!=null&&moduleMapVerified&&preSatisfiesConstraints()&&postSatisfiesConstraints()&&isValid();}
    public boolean preSatisfiesConstraints(){return zero(preResidual);}
    public boolean postSatisfiesConstraints(){return zero(postResidual);}
    private static boolean zero(RationalVector x){if(x==null)return false;for(int i=0;i<x.dimension();i++)if(x.get(i).signum()!=0)return false;return true;}
    private String payload(){Data d=new Data();d.status=status;d.post=postState;d.pr=preResidual;d.qr=postResidual;d.residual=generatorCommutationResidual;d.constant=constantTransportResidual;d.verified=moduleMapVerified;d.polys=polynomialResiduals;d.differentials=polynomialDifferentialResiduals;d.pointMultiplier=polynomialMultiplierAtPoint;return d.payload();}
    public boolean isValid(){try{return input!=null&&input.isValid()&&identity!=null&&registered(identity.operationId)&&resetProducer==input.reset.identity&&payload().equals(calculate(input).payload())&&identity.validFor(identity.operationId,input.canonical(),payload(),input.reset.input.region,DerivationProvenance.EXTERNAL_COMPARATOR);}catch(RuntimeException e){return false;}}
}
