package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Phase constraints on the two actual orthogonal-representative spinors of one A1 edge. */
public final class Session131A1EndpointPhases {
    private Session131A1EndpointPhases() {}
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session89Local.LocalAction parent;
        public final RationalMatrix phase;
        public final int rays, bothVectors, firstVector, secondVector, commonPhase;
        public final int firstCentreNullity, secondCentreNullity, commonCentreNullity;
        public final boolean firstAndCommonNonconjugate, secondAndCommonNonconjugate;
        public final String scope="ACTUAL_S89_ORTHOGONAL_REPRESENTATIVE_A1_CUT; infinitesimal endpoint phases only; no native marked event or orientation selection";
        private final List<RationalComplex[][]> rayBasis, firstBasis, secondBasis, commonBasis, bothBasis;
        private final RationalComplex[][] firstCentre, secondCentre, commonCentre;
        private Result(Session89Local.LocalAction p){
            parent=p;
            var x=p.sourceSpinor();var y=p.targetSpinor();
            need(Qi.isZero(Session89Local.herm(x,y)),"actual S89 orthogonal representatives");
            rayBasis=Session89Local.lcOf(x,y);
            rays=rayBasis.size();
            need(rays==p.leviDimension&&Session89Local.realRank(rayBasis)==rays,"actual independent ray stabilizer basis");
            var a=new Rational[2][rays];
            for(int j=0;j<rays;j++){
                a[0][j]=rate(rayBasis.get(j),x);
                a[1][j]=rate(rayBasis.get(j),y);
            }
            phase=new RationalMatrix(a);
            var diff=new Rational[rays];
            for(int j=0;j<rays;j++)diff[j]=a[0][j].subtract(a[1][j]);
            firstBasis=kernel(rayBasis,List.<Rational[]>of(a[0]));secondBasis=kernel(rayBasis,List.<Rational[]>of(a[1]));
            commonBasis=kernel(rayBasis,List.<Rational[]>of(diff));bothBasis=kernel(rayBasis,List.<Rational[]>of(a[0],a[1]));
            firstVector=firstBasis.size();secondVector=secondBasis.size();bothVectors=bothBasis.size();commonPhase=commonBasis.size();
            need(phase.rank()==2&&firstVector==rays-1&&secondVector==rays-1&&commonPhase==rays-1&&bothVectors==rays-2,
                    "two independent endpoint phases; one vector cut does not impose equal or vanishing second phase");
            var actual=new ArrayList<RationalComplex[][]>();
            var k=Session94Field.fromRadicands(p.action.radicands());
            for(var m:p.action.matrices())actual.add(Session107Operator.gaussian(k,m));
            need(sameSpan(firstBasis,actual),"the actual oriented cut is exactly the first-vector kernel, not the common-phase kernel");
            for(var a1:rayBasis)for(var a2:rayBasis){
                var b=Qi.commutator(a1,a2);
                need(rate(b,x).signum()==0&&rate(b,y).signum()==0,"endpoint phase functionals kill actual commutators");
            }
            var edge=Session89Local.edge(p.complex,p.x,p.y,p.orientation==1);
            var zx=edge.centreX;var zy=edge.centreY;
            need(edge.zDim==2&&Session89Local.realRank(List.of(zx,zy))==2
                    &&Session89Local.inRealSpan(rayBasis,zx)&&Session89Local.inRealSpan(rayBasis,zy)
                    &&Session89Local.commutesWithAll(zx,rayBasis)&&Session89Local.commutesWithAll(zy,rayBasis),
                    "actual two endpoint centre generators");
            var centrePhase=new RationalMatrix(new Rational[][]{{rate(zx,x),rate(zy,x)},{rate(zx,y),rate(zy,y)}});
            need(centrePhase.rank()==2,"actual endpoint characters restrict independently to the centre");
            var inverse=centrePhase.inverse();
            firstCentre=centreAt(zx,zy,inverse,Rational.ZERO,Rational.ONE);
            secondCentre=centreAt(zx,zy,inverse,Rational.ONE,Rational.ZERO);
            commonCentre=centreAt(zx,zy,inverse,Rational.ONE,Rational.ONE);
            need(Qi.isZero(Qi.trace(firstCentre))&&Qi.isZero(Qi.trace(secondCentre))&&Qi.isZero(Qi.trace(commonCentre)),"traceless representatives of the three central lines");
            firstCentreNullity=firstCentre.length-Qi.rank(firstCentre);
            secondCentreNullity=secondCentre.length-Qi.rank(secondCentre);
            commonCentreNullity=commonCentre.length-Qi.rank(commonCentre);
            firstAndCommonNonconjugate=firstCentreNullity!=commonCentreNullity;
            secondAndCommonNonconjugate=secondCentreNullity!=commonCentreNullity;
        }
        public boolean valid(){return parent.valid();}
        public RationalComplex[][] firstCentre(){return Qi.copy(firstCentre);}
        public RationalComplex[][] secondCentre(){return Qi.copy(secondCentre);}
        public RationalComplex[][] commonCentre(){return Qi.copy(commonCentre);}
        public List<RationalComplex[][]> rays(){return copies(rayBasis);}
        public List<RationalComplex[][]> fixedFirst(){return copies(firstBasis);}
        public List<RationalComplex[][]> fixedSecond(){return copies(secondBasis);}
        public List<RationalComplex[][]> fixedBoth(){return copies(bothBasis);}
        public List<RationalComplex[][]> equalPhase(){return copies(commonBasis);}
    }
    private static List<RationalComplex[][]> copies(List<RationalComplex[][]> xs){return xs.stream().map(Qi::copy).toList();}
    private static RationalComplex[][] centreAt(RationalComplex[][] x,RationalComplex[][] y,RationalMatrix inverse,Rational a,Rational b){
        var v=inverse.multiply(new RationalVector(new Rational[]{a,b}));
        return Qi.add(Qi.scale(x,v.get(0)),Qi.scale(y,v.get(1)));
    }
    private static Rational rate(RationalComplex[][] m,RationalComplex[] x){
        var u=Qi.apply(m,x);var s=Session89Local.herm(x,u).divide(Session89Local.herm(x,x));
        need(s.real.signum()==0&&Qi.isZero(Qi.sub(u,Qi.scale(x,s))),"actual compact infinitesimal phase on endpoint ray");
        return s.imaginary;
    }
    private static List<RationalComplex[][]> kernel(List<RationalComplex[][]> b,List<Rational[]> rows){
        var out=new ArrayList<RationalComplex[][]>();
        for(var v:RationalEchelon.nullspace(rows,b.size())){
            var s=Qi.zero(b.get(0).length,b.get(0).length);
            for(int j=0;j<v.length;j++)if(v[j].signum()!=0)s=Qi.add(s,Qi.scale(b.get(j),v[j]));
            out.add(s);
        }
        return out;
    }
    private static boolean sameSpan(List<RationalComplex[][]> a,List<RationalComplex[][]> b){
        var both=new ArrayList<>(a);both.addAll(b);
        int r=Session89Local.realRank(both);
        return r==Session89Local.realRank(a)&&r==Session89Local.realRank(b);
    }
    public static Result construct(Session89Local.LocalAction p){need(p!=null&&p.valid(),"actual S89 oriented edge parent");return new Result(p);}
}
