package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session89Local.*;

/** Same two actual rays, but inequivalent orthogonal exchanges with different Spin squares. */
public final class Session131A1ExchangeSquares {
    private Session131A1ExchangeSquares() {}
    public static final class Exchange implements Serializable {
        private static final long serialVersionUID=1L;
        public final Rational normSquared;
        public final int normalizedSquare;
        public final RationalComplex forwardCoefficient, backwardCoefficient;
        private final RationalComplex[][] vector,spin;
        private Exchange(RationalComplex[][] v,RationalComplex[][] s,Rational n,RationalComplex[] x,RationalComplex[] y){
            vector=v;spin=s;normSquared=n;
            need(n.signum()>0&&compact(v)&&Qi.equal(Qi.mul(v,v),Qi.identity(10)),"compact involutive vector exchange with positive Clifford norm");
            need(Qi.equal(Qi.mul(Qi.adjoint(s),s),Qi.scale(Qi.identity(NP),n)),"Clifford product has the asserted normalization");
            var square=Qi.mul(s,s);var central=square[0][0];
            need(central.imaginary.signum()==0&&(central.real.equals(n)||central.real.equals(n.negate()))&&Qi.equal(square,Qi.scale(Qi.identity(NP),central)),"real central square of the spin exchange");
            normalizedSquare=central.real.signum();
            forwardCoefficient=coefficient(Qi.apply(s,x),y);
            backwardCoefficient=coefficient(Qi.apply(s,y),x);
            need(forwardCoefficient.multiply(backwardCoefficient).equals(central),"actual endpoint product equals the central square");
        }
        public RationalComplex[][] vector(){return Qi.copy(vector);}
        /** Clifford product before division by the positive real square root of normSquared. */
        public RationalComplex[][] spin(){return Qi.copy(spin);}
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID=1L;
        public final Session89Local.LocalAction parent;
        public final Exchange oldExchange, changedVectorExchange;
        public final String scope="ACTUAL_S89_ORTHOGONAL_REPRESENTATIVES; changing the vector transformation is not a change of Spin sign or a native orientation choice";
        private Result(Session89Local.LocalAction p){
            parent=p;
            var x=p.sourceSpinor();var y=p.targetSpinor();
            var e=edge(p.complex,p.x,p.y,p.orientation==1);
            need(Qi.equal(x,e.a.p16)&&Qi.equal(y,e.b.p16),"retained ordered actual endpoint representatives");
            oldExchange=new Exchange(e.reversalVector,e.reversalSpin,e.h4h5,x,y);
            var lx=Session88Clifford.Lof(s105Full(x));var ly=Session88Clifford.Lof(s105Full(y));
            var shared=Session86Base.cap(lx,ly);
            need(shared.dim()==3,"actual shared annihilator provides a common plane");
            var f=shared.vecs().get(0);var sf=sigma(f);
            var u=Qi.sub(f,sf);var v=Qi.scale(Qi.add(f,sf),Qi.I);
            need(Qi.isZero(q(u,v)),"orthogonal compact common-plane axes");
            var cu=q(u,u);var cv=q(v,v);
            need(cu.imaginary.signum()==0&&cv.imaginary.signum()==0&&cu.real.signum()<0&&cv.real.signum()<0,"nonisotropic compact common-plane axes");
            var cVector=Qi.mul(refl(u),refl(v));var cSpin=even(Qi.mul(gamma32(u),gamma32(v)));
            // The existing creation/contraction matrices obey γ(w)^2 = q(w,w)/2.
            var cn=cu.real.multiply(cv.real).multiply(Rational.of(1,4));
            need(Qi.equal(Qi.mul(cSpin,cSpin),Qi.scale(Qi.identity(NP),cn.negate())),"common-plane half-turn Spin square");
            need(Qi.isZero(Qi.commutator(cSpin,e.reversalSpin))&&Qi.isZero(Qi.commutator(cVector,e.reversalVector)),"common-plane half-turn commutes with the actual exchange");
            need(coefficient(Qi.apply(cSpin,x),x).equals(coefficient(Qi.apply(cSpin,y),y)),"the common-plane half-turn has the same phase on both endpoints");
            var newVector=Qi.mul(cVector,e.reversalVector);
            need(!Qi.equal(newVector,e.reversalVector)&&sameSp(image(newVector,lx),ly)&&sameSp(image(newVector,ly),lx),"different vector involution exchanging the same actual annihilators");
            changedVectorExchange=new Exchange(newVector,Qi.mul(cSpin,e.reversalSpin),cn.multiply(e.h4h5),x,y);
            need(oldExchange.normalizedSquare==-1&&changedVectorExchange.normalizedSquare==1,"opposite normalized squares for the two actual ray exchanges");
        }
        public boolean valid(){return parent.valid();}
    }
    private static RationalComplex coefficient(RationalComplex[] u,RationalComplex[] x){
        var z=herm(x,u).divide(herm(x,x));
        need(!Qi.isZero(z)&&Qi.isZero(Qi.sub(u,Qi.scale(x,z))),"nonzero scalar on the actual endpoint ray");
        return z;
    }
    public static Result construct(Session89Local.LocalAction p){need(p!=null&&p.valid(),"actual S89 edge exchange parent");return new Result(p);}
}
