package mathematics.jordan;
import java.util.*;
import java.math.BigInteger;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Colour-central original-(A,J) obstruction. No D-inclusive stage substitution. */
public final class Session109CentralSupport {
 private Session109CentralSupport(){}
 public static final class Request implements java.io.Serializable {
  public final Session107Operator.Lift parent;public final BigInteger n;public final String stage;
  public Request(Session107Operator.Lift p,BigInteger families,String irreducibilityStage){need(p!=null&&p.valid()&&families!=null&&families.signum()>0,"actual lift and positive family multiplicity");need("(A,J)".equals(irreducibilityStage),"original AD150 stage (A,J), not (A,J,D) or A_LR");parent=p;n=families;stage=irreducibilityStage;}
  public boolean valid(){return parent.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int rankL,rankR,rankLR,rankP,complement;public final BigInteger uniformLower,uniformUpper,ambient;
  public final String field="complex ranks; fixed real algebra C+H+M3(C)";
  public final String realStructureClass="All invertible G-antiunitary J on H_site tensor C^n, J^2=+1, full order zero, JGamma=-GammaJ; fixed even pi and induced G. No factorization or central-overlap support restriction.";
  private final RationalComplex[][] L,R,P;
  private Result(Request q,RationalComplex[][] l,RationalComplex[][] r,RationalComplex[][] p){parents=q;L=Qi.copy(l);R=Qi.copy(r);P=Qi.copy(p);rankL=Qi.rank(l);rankR=Qi.rank(r);rankLR=Qi.rank(Qi.mul(l,r));rankP=Qi.rank(p);complement=32-rankP;uniformLower=q.n.multiply(BigInteger.valueOf(rankL));uniformUpper=uniformLower.multiply(BigInteger.valueOf(2));ambient=q.n.multiply(BigInteger.valueOf(32));need(uniformLower.signum()>0&&uniformUpper.compareTo(ambient)<0,"properness from independently computed central rank bound, not a class definition");}
  public boolean valid(){return parents.valid();}public RationalComplex[][] left(){return Qi.copy(L);}public RationalComplex[][] right(){return Qi.copy(R);}public RationalComplex[][] projector(){return Qi.copy(P);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual central-support request");Session107Operator.Lift p=q.parent;List<RationalComplex[][]> pi=p.left();RationalComplex[][] G=p.metric(),J=p.realStructure(),gamma=p.grading(),one=Qi.identity(32),L=Qi.zero(32,32);need(Qi.equal(Qi.adjoint(G),G),"actual Hermitian metric; positivity inherited from induced division-module metric, not assumed silently");need(Qi.equal(Qi.mul(J,Qi.conj(J)),one)&&Qi.equal(Qi.mul(Qi.adjoint(J),Qi.mul(G,J)),Qi.conj(G)),"actual antiunitary J and J^2=+1");need(Qi.equal(Qi.mul(J,Qi.conj(gamma)),Qi.scale(Qi.mul(gamma,J),Qi.of(-1,0))),"actual JGamma=-GammaJ sign");for(int k=0;k<24;k++){RationalComplex[][] star;int i=k-6;if(k==1||k>=3&&k<=5)star=Qi.scale(pi.get(k),Qi.of(-1,0));else if(k<6)star=pi.get(k);else star=Qi.scale(pi.get(6+2*((i/2%3)*3+i/6)+i%2),Qi.of(i%2==0?1:-1,0));need(Qi.equal(Session107Operator.hermitianReverse(G,pi.get(k)),star),"actual source metric-* generator representation");need(Qi.isZero(Qi.commutator(pi.get(k),gamma)),"even representation");for(RationalComplex[][] b:pi)need(Qi.isZero(Qi.commutator(pi.get(k),Session107Operator.realConjugate(J,b))),"FULL order zero on represented real-algebra basis");}for(int i=0;i<3;i++)L=Qi.add(L,pi.get(6+8*i));need(Qi.equal(Qi.mul(L,L),L)&&Qi.equal(Session107Operator.hermitianReverse(G,L),L),"colour e^2=e=e* represented projection");for(RationalComplex[][] a:pi)need(Qi.isZero(Qi.commutator(L,a)),"actual colour centrality");RationalComplex[][] R=Session107Operator.realConjugate(J,L),P=Qi.sub(Qi.add(L,R),Qi.mul(L,R));need(Qi.isZero(Qi.commutator(L,R))&&Qi.equal(Qi.mul(R,R),R)&&Qi.equal(Session107Operator.hermitianReverse(G,R),R),"commuting metric-self-adjoint left/right projections");need(Qi.equal(Qi.mul(P,P),P)&&Qi.equal(Session107Operator.hermitianReverse(G,P),P)&&Qi.equal(Session107Operator.realConjugate(J,P),P)&&Qi.isZero(Qi.commutator(P,gamma)),"central union projector, J-invariance and Gamma-evenness");for(RationalComplex[][] a:pi)need(Qi.isZero(Qi.commutator(P,a)),"original (A,J)-invariant image");Result r=new Result(q,L,R,P);need(r.rankP==r.rankL+r.rankR-r.rankLR&&r.rankL==12&&r.rankR==12&&r.rankLR==0&&r.complement==8,"actual independent support realization, complex ranks");return r;}
}
