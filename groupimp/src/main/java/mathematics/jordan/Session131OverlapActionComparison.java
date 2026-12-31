package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session120SingularFermionDescent.*;

/** Actual full and reduced overlap forms, keeping action congruence separate from profile descent. */
public final class Session131OverlapActionComparison {
    private Session131OverlapActionComparison() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131CertifiedOverlapHom.Result parent;
        private final Rational[] coordinates;
        public Request(Session131CertifiedOverlapHom.Result p,Rational[] coordinates){
            need(p!=null&&p.valid()&&coordinates!=null&&coordinates.length==p.verifiedHomDimension,"actual supplied member of the verified overlap Hom");
            for(var x:coordinates)need(x!=null,"exact Hom-coordinate scalar");
            parent=p;this.coordinates=coordinates.clone();
        }
        public boolean valid(){return parent.valid();}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final boolean isometry, normalizationCompatible, rawCongruence, fullHessianCongruence, profileMaps, reducedHessianCongruence;
        public final String scope="ACTUAL_EQUIPPED_OVERLAP_ACTION_AND_PROFILE_COMPARISON; no native source, actual physical admission or boundary operator";
        private final RationalComplex[][] fullDefect, profileLeakage, profileArrow;
        private Result(Request q){
            parents=q;
            var p=q.parent.parents;
            var a=p.from.action;var b=p.to.action;
            var x=q.parent.map(q.coordinates);
            var xt=Qi.transpose(x);
            isometry=p.wilsonHom.isIsometry(q.coordinates);
            var n=a.parents.normalization;
            normalizationCompatible=b.parents.normalization.equals(anti()?n.conjugate():n);
            rawCongruence=Qi.equal(Qi.mul(xt,Qi.mul(full(b,0),x)),variance(full(a,0)));
            fullDefect=Qi.sub(Qi.mul(xt,Qi.mul(full(b,1),x)),variance(full(a,1)));
            fullHessianCongruence=Qi.isZero(fullDefect);
            need(!isometry||rawCongruence,"actual J/metric/operator intertwiner implies raw coefficient congruence");
            need(!isometry||!normalizationCompatible||fullHessianCongruence,"actual normalized Grassmann Hessian congruence");
            var i=embedding(b);
            var r=Qi.mul(tensorIdentity(b.parents.source.parent.retraction(),b.profiles,b.labels,b.coefficientDimension),frames(b,true));
            need(Qi.equal(Qi.mul(r,i),Qi.identity(i[0].length)),"actual represented target profile retraction");
            var mapped=Qi.mul(x,variance(embedding(a)));
            var y=Qi.mul(r,mapped);
            profileLeakage=Qi.sub(mapped,Qi.mul(i,y));
            profileMaps=Qi.isZero(profileLeakage);
            profileArrow=profileMaps?y:null;
            reducedHessianCongruence=profileMaps&&Qi.equal(Qi.mul(Qi.transpose(y),Qi.mul(full(b,2),y)),variance(full(a,2)));
            need(!profileMaps||!fullHessianCongruence||reducedHessianCongruence,"actual reduced action congruence follows only on the verified profile comparison");
        }
        private boolean anti(){return parents.parent.parents.wilsonHom.parent.parents.semilinear;}
        private RationalComplex[][] variance(RationalComplex[][] a){return anti()?Qi.conj(a):a;}
        public boolean valid(){return parents.valid();}
        public RationalComplex[][] fullHessianDefect(){return Qi.copy(fullDefect);}
        public RationalComplex[][] profileLeakage(){return Qi.copy(profileLeakage);}
        public RationalComplex[][] profileArrow(){return profileArrow==null?null:Qi.copy(profileArrow);}
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual overlap action comparison request");return new Result(q);}
}
