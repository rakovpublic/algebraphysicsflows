package mathematics.jordan;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Collections;
import java.util.List;
import mathematics.linear.IntegerMatrix;
import mathematics.linear.IntegerSmithNormalForm;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Declared tensors on actual A1 endpoint lines: infinitesimal fixation need not fix the vector globally. */
public final class Session131A1EndpointTensors {
    private Session131A1EndpointTensors() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session131A1EndpointPhases.Result phases;
        public final Session131A1PhasePeriods.Result periods;
        public Request(Session131A1EndpointPhases.Result p,Session131A1PhasePeriods.Result t){
            phases=p;periods=t;need(valid(),"identical actual ordered A1 edge in phase and adapted-period parents");
        }
        public boolean valid(){return phases!=null&&periods!=null&&phases.valid()&&periods.valid()
                &&phases.parent==periods.parent.parent.parents.edge;}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Request parents;
        public final BigInteger firstSquareComponents, mixedBilinearComponents, relativeSesquilinearComponents;
        public final List<BigInteger> jointQuadraticInvariantFactors, withFirstVectorInvariantFactors;
        public final boolean simultaneousMinusSurvivesQuadratics;
        public final String scope="DECLARED_TENSORS_ON_ACTUAL_A1_ENDPOINTS; no adopted Majorana term or native phase marking";
        private final RationalComplex[][] square,mixed,relative;
        private Result(Request p){
            parents=p;
            var x=dual(p.phases.parent.sourceSpinor());var y=dual(p.phases.parent.targetSpinor());
            square=Qi.mul(Qi.transpose(x),x);
            var xy=Qi.mul(Qi.transpose(x),y);
            mixed=Qi.add(xy,Qi.transpose(xy));
            relative=Qi.mul(Qi.adjoint(x),y);
            need(Qi.rank(square)==1&&Qi.rank(mixed)==2&&Qi.rank(relative)==1,"nonzero tensors in the actual endpoint lines");
            var rs=p.phases.rays();
            for(int j=0;j<rs.size();j++){
                var a=rs.get(j);var u=p.phases.phase.get(0,j);var v=p.phases.phase.get(1,j);
                check(a,square,false,new RationalComplex(Rational.ZERO,u.add(u)));
                check(a,mixed,false,new RationalComplex(Rational.ZERO,u.add(v)));
                check(a,relative,true,new RationalComplex(Rational.ZERO,v.subtract(u)));
            }
            var periods=p.periods.endpointCharacters;
            var sq=new BigInteger[periods.columns()];var mix=sq.clone();var rel=sq.clone();var first=sq.clone();
            for(int j=0;j<periods.columns();j++){
                var a=periods.get(0,j);var b=periods.get(1,j);
                sq[j]=a.add(a);mix[j]=a.add(b);rel[j]=b.subtract(a);first[j]=a;
            }
            firstSquareComponents=components(sq);mixedBilinearComponents=components(mix);relativeSesquilinearComponents=components(rel);
            var smith=new IntegerSmithNormalForm.Computation();
            jointQuadraticInvariantFactors=List.copyOf(smith.decompose(new IntegerMatrix(new BigInteger[][]{sq,mix,rel})).invariantFactors());
            withFirstVectorInvariantFactors=List.copyOf(smith.decompose(new IntegerMatrix(new BigInteger[][]{sq,mix,rel,first})).invariantFactors());
            var minus=Qi.scale(Qi.identity(square.length),Qi.ONE.negate());
            simultaneousMinusSurvivesQuadratics=Qi.equal(Qi.mul(Qi.transpose(minus),Qi.mul(square,minus)),square)
                    &&Qi.equal(Qi.mul(Qi.transpose(minus),Qi.mul(mixed,minus)),mixed)
                    &&Qi.equal(Qi.mul(Qi.adjoint(minus),Qi.mul(relative,minus)),relative);
            need(simultaneousMinusSurvivesQuadratics&&jointQuadraticInvariantFactors.equals(List.of(BigInteger.ONE,BigInteger.TWO))
                    &&withFirstVectorInvariantFactors.equals(List.of(BigInteger.ONE,BigInteger.ONE)),
                    "exact simultaneous Spin sign residue; an added vector marking kills it on the declared tensor locus");
        }
        public boolean valid(){return parents.valid();}
        public RationalComplex[][] firstSquare(){return Qi.copy(square);}
        public RationalComplex[][] mixedBilinear(){return Qi.copy(mixed);}
        public RationalComplex[][] relativeSesquilinear(){return Qi.copy(relative);}
    }
    private static RationalComplex[][] dual(RationalComplex[] x){
        var n=Session89Local.herm(x,x);
        need(n.imaginary.signum()==0&&n.real.signum()>0,"positive actual endpoint norm");
        return Qi.scale(Qi.adjoint(Qi.columns(Collections.singletonList(x),x.length)),Rational.ONE.divide(n.real));
    }
    private static void check(RationalComplex[][] x,RationalComplex[][] b,boolean sesqui,RationalComplex z){
        var left=sesqui?Qi.adjoint(x):Qi.transpose(x);
        need(Qi.equal(Qi.add(Qi.mul(left,b),Qi.mul(b,x)),Qi.scale(b,z)),"exact weight of actual line tensor under all ray stabilizer generators");
    }
    private static BigInteger components(BigInteger[] row){
        var factors=new IntegerSmithNormalForm.Computation().decompose(new IntegerMatrix(new BigInteger[][]{row})).invariantFactors();
        need(factors.size()==1,"nontrivial declared tensor character");
        return factors.get(0);
    }
    public static Result construct(Request q){need(q!=null&&q.valid(),"same actual A1 phase-tensor parents");return new Result(q);}
}
