package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Which actual-endpoint tensors distinguish the two given orthogonal exchange maps? */
public final class Session131A1ExchangeTensorComparison {
    private Session131A1ExchangeTensorComparison() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1SectorExchange.Result sectors;
        public final Session131A1EndpointTensors.Result tensors;
        public Request(Session131A1SectorExchange.Result s,Session131A1EndpointTensors.Result t){
            sectors=s;tensors=t;need(valid(),"actual same ordered A1 parent in sector and tensor comparisons");
        }
        public boolean valid(){return sectors!=null&&tensors!=null&&sectors.valid()&&tensors.valid()
                &&sectors.parents.exchanges.parent==tensors.parents.phases.parent;}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final boolean firstSquareDistinguishes,mixedBilinearDistinguishes,relativeSesquilinearDistinguishes;
        public final Rational relativeNormSquared;
        public final String scope="DECLARED_TENSORS_ON_IDENTICAL_ACTUAL_ORDERED_A1_PARENT; no adopted tensor or physical exchange";
        private Result(Request q){
            parents=q;
            var e=q.sectors.parents.exchanges;
            var r=Qi.mul(Session107Effective.inverse(e.oldExchange.spin()),e.changedVectorExchange.spin());
            relativeNormSquared=e.changedVectorExchange.normSquared.divide(e.oldExchange.normSquared);
            need(Qi.equal(Qi.mul(Qi.adjoint(r),r),Qi.scale(Qi.identity(r.length),relativeNormSquared)),"actual relative exchange normalization");
            var first=q.tensors.firstSquare();var mixed=q.tensors.mixedBilinear();var rel=q.tensors.relativeSesquilinear();
            var a=normalizedPull(r,first,false);var b=normalizedPull(r,mixed,false);var c=normalizedPull(r,rel,true);
            firstSquareDistinguishes=!Qi.equal(a,first);
            mixedBilinearDistinguishes=!Qi.equal(b,mixed);
            relativeSesquilinearDistinguishes=!Qi.equal(c,rel);
            need(Qi.equal(a,Qi.scale(first,Qi.ONE.negate()))&&Qi.equal(b,Qi.scale(mixed,Qi.ONE.negate()))&&!relativeSesquilinearDistinguishes,
                    "actual relative map flips the two declared bilinear tensors but fixes the sesquilinear relative-phase tensor");
        }
        private RationalComplex[][] normalizedPull(RationalComplex[][] r,RationalComplex[][] b,boolean sesqui){
            return Qi.scale(Qi.mul(sesqui?Qi.adjoint(r):Qi.transpose(r),Qi.mul(b,r)),Rational.ONE.divide(relativeNormSquared));
        }
        public boolean valid(){return parents.valid();}
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual same-parent tensor exchange comparison");return new Result(q);}
}
