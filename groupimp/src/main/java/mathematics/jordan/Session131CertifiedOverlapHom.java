package mathematics.jordan;

import java.io.Serializable;
import java.util.Arrays;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Compares certified overlap outputs on the actual Wilson Hom, not merely their dimensions. */
public final class Session131CertifiedOverlapHom {
    private Session131CertifiedOverlapHom() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session131WilsonOperatorHom.Result wilsonHom;
        public final Session122OverlapSource.Result from,to;
        public Request(Session131WilsonOperatorHom.Result hom,Session122OverlapSource.Result from,Session122OverlapSource.Result to) {
            this.wilsonHom=hom;this.from=from;this.to=to;
            need(valid(),"actual Wilson parent identity, actual coefficient gradings and same overlap mass and spacing");
        }
        public boolean valid() {
            if(wilsonHom==null||!wilsonHom.valid()||from==null||!from.valid()||to==null||!to.valid())return false;
            var p=wilsonHom.parent.parents;
            return p.from.wilson==from.parents.wilson && p.to.wilson==to.parents.wilson
                    && Qi.equal(p.from.grading(),from.parents.gamma()) && Qi.equal(p.to.grading(),to.parents.gamma())
                    && from.parents.mass.equals(to.parents.mass) && from.parents.spacing.equals(to.parents.spacing);
        }
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final Session131OverlapChirality.Result fromChirality,toChirality;
        public final int verifiedHomDimension;
        public final String scope="ACTUAL_CERTIFIED_OVERLAP_NATURALITY_ON_SUPPLIED_WILSON_HOM; no physical group, Lorentz or field-domain identification";
        private Result(Request q){
            parents=q;
            var a=q.from;var b=q.to;
            fromChirality=Session131OverlapChirality.construct(a);
            toChirality=Session131OverlapChirality.construct(b);
            var va = new RationalComplex[][][]{variance(a.kernel()),variance(a.sign()),variance(a.operator()),variance(a.modifiedGrading()),
                variance(a.spectralSquare()),variance(fromChirality.comparison()),variance(fromChirality.cutoffProjector()),variance(fromChirality.inverseOnComplement())};
            var vb = new RationalComplex[][][]{b.kernel(),b.sign(),b.operator(),b.modifiedGrading(),b.spectralSquare(),
                toChirality.comparison(),toChirality.cutoffProjector(),toChirality.inverseOnComplement()};
            verifiedHomDimension=q.wilsonHom.fullyCompatible;
            var coeff=new Rational[verifiedHomDimension];
            Arrays.fill(coeff,Rational.ZERO);
            for(int k=0;k<verifiedHomDimension;k++){
                coeff[k]=Rational.ONE;
                var x=q.wilsonHom.coefficientMap(coeff);
                coeff[k]=Rational.ZERO;
                for(int i=0;i<va.length;i++) need(Qi.equal(Qi.mul(x,va[i]),Qi.mul(vb[i],x)),"actual overlap kernel/sign/operator/modified grading/cutoff intertwiner");
            }
        }
        private RationalComplex[][] variance(RationalComplex[][] a){return parents.wilsonHom.parent.parents.semilinear?Qi.conj(a):a;}
        public boolean valid(){return parents.valid();}
        public RationalComplex[][] map(Rational[] coordinates){return parents.wilsonHom.coefficientMap(coordinates);}
        public Rational[] coordinatesFor(RationalComplex[][] coefficientMap){
            Session107TensorLaws.shape(coefficientMap,parents.to.dimension,parents.from.dimension);
            if(verifiedHomDimension==0){need(Qi.isZero(coefficientMap),"actual map does not belong to the overlap Hom");return new Rational[0];}
            var flat=Qi.flattenRealified(coefficientMap);
            var a=ExactMatrices.zero(flat.length,verifiedHomDimension);
            var x=new Rational[verifiedHomDimension];Arrays.fill(x,Rational.ZERO);
            for(int j=0;j<x.length;j++){
                x[j]=Rational.ONE;
                var column=Qi.flattenRealified(map(x));
                x[j]=Rational.ZERO;
                for(int i=0;i<column.length;i++) a[i][j]=column[i];
            }
            var y=ExactMatrices.solve(a,flat);
            need(y!=null&&Qi.equal(map(y),coefficientMap),"actual map does not belong to the overlap Hom");
            return y;
        }
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"actual registered Wilson and overlap parents");return new Result(q);}
}
