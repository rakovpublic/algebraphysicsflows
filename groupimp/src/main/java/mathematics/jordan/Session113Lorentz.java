package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Lorentzian dictionary/conditional associated fields, NOT a source-to-spacetime
 * functor. No Wick rotation, Euclidean anomaly identification or manifold
 * recognition is asserted. All internal/family factors remain factored. */
public final class Session113Lorentz {
 private Session113Lorentz(){}
 public static final class Background implements java.io.Serializable {
  public final String manifold,metric,orientation,timeOrientation,spinStructure;
  public final String signature="(1,3); eta=diag(+1,-1,-1,-1)",group="Spin^+(1,3)=SL2(C)",measure="dvol_g=sqrt(abs(det g)) d^4x";
  public final String domain="Smooth oriented time-oriented Lorentzian spin manifold; supplied mathematical hypothesis; compactly supported variations; no boundary terms from varied fields";
  public Background(String m,String g,String o,String t,String p){for(String x:Arrays.asList(m,g,o,t,p))need(x!=null&&!x.trim().isEmpty(),"named supplied manifold/metric/orientation/time orientation/ordinary spin structure, not a geometry certificate");manifold=m;metric=g;orientation=o;timeOrientation=t;spinStructure=p;}
 }
 public static final class Request implements java.io.Serializable {
  public final Session107Operator.Frozen lift;public final Background background;
  public Request(Session107Operator.Frozen l,Background b){need(l!=null&&l.valid()&&b!=null,"actual equipped internal lift and explicit supplied Lorentzian background");lift=l;background=b;}
  public boolean valid(){return lift.valid();}
 }
 public static final class Weyl implements java.io.Serializable {
  public final Request parents;
  public final String scope="CONDITIONAL_ASSOCIATED_WEYL_ASSEMBLY; internal Splus is NOT spacetime SL/SR; source identification and physical mirror-removal map not constructed";
  public final String euclideanDictionary="gamma_L^0=gamma_E^4; gamma_L^k=i gamma_E^k (k=1,2,3); gamma5_L=-gamma5_E; representation dictionary only, NOT global Wick rotation";
  private final List<RationalComplex[][]> gamma;private final RationalComplex[][] five,left,right,B,C;
  private Weyl(Request q){parents=q;List<RationalComplex[][]> gs=new ArrayList<>();gs.add(Session96Chirality.gamma(4));for(int k=1;k<=3;k++)gs.add(Qi.scale(Session96Chirality.gamma(k),Qi.I));gamma=Session107Operator.copy(gs);
   for(int a=0;a<4;a++)for(int b=0;b<4;b++)need(Qi.equal(Qi.add(Qi.mul(gs.get(a),gs.get(b)),Qi.mul(gs.get(b),gs.get(a))),a==b?Qi.scale(Qi.identity(4),Qi.of(a==0?2:-2,0)):Qi.zero(4,4)),"exact Lorentzian Clifford convention");
   five=Qi.scale(Qi.mul(Qi.mul(gs.get(0),gs.get(1)),Qi.mul(gs.get(2),gs.get(3))),Qi.I);
   need(Qi.equal(five,Qi.scale(Session96Chirality.g5(),Qi.of(-1,0))),"explicit opposite Euclidean chirality dictionary");
   left=Qi.scale(Qi.sub(Qi.identity(4),five),Rational.of(1,2));right=Qi.sub(Qi.identity(4),left);
   need(Qi.rank(left)==2&&Qi.rank(right)==2&&Qi.isZero(Qi.mul(left,right)),"two-dimensional spacetime Weyl modules");
   for(int i=0;i<4;i++)need(left[i][i].equals(i<2?Qi.ONE:Qi.ZERO),"SL first two coordinates, gamma5 eigenvalue minus1");
   B=Qi.scale(gs.get(2),Qi.I);C=Qi.mul(B,gs.get(0));
   need(Qi.equal(Qi.mul(B,Qi.conj(B)),Qi.identity(4))&&Qi.equal(Qi.transpose(C),Qi.scale(C,Qi.of(-1,0))),"Lorentzian charge conjugation square and antisymmetric bilinear");
   need(Qi.equal(Qi.mul(B,Qi.mul(Qi.conj(left),B)),right),"charge conjugation exchanges Weyl modules; no simultaneous Majorana-Weyl constraint");
   for(RationalComplex[][] g:gs){need(Qi.equal(Qi.mul(Qi.adjoint(g),gs.get(0)),Qi.mul(gs.get(0),g)),"Dirac adjoint on signature +---");need(Qi.equal(Qi.mul(B,Qi.mul(Qi.conj(g),B)),Qi.scale(g,Qi.of(-1,0))),"charge-conjugation Clifford law");}
  }
  public boolean valid(){return parents.valid();}public List<RationalComplex[][]> gamma(){return Session107Operator.copy(gamma);}public RationalComplex[][] gamma5(){return Qi.copy(five);}public RationalComplex[][] leftProjector(){return Qi.copy(left);}public RationalComplex[][] rightProjector(){return Qi.copy(right);}public RationalComplex[][] chargeConjugation(){return Qi.copy(B);}public RationalComplex[][] chargeBilinear(){return Qi.copy(C);}
  /** g on SL, inverse adjoint on SR. This does not identify internal J with B. */
  public RationalComplex[][] spinLift(RationalComplex[][] g){Session107TensorLaws.shape(g,2,2);need(Session88Clifford.det(g).equals(Qi.ONE),"actual SL2(C) lift, not SO matrix or internal16");RationalComplex[][] d=Qi.zero(4,4),r=Qi.adjoint(Session107Effective.inverse(g));for(int i=0;i<2;i++)for(int j=0;j<2;j++){d[i][j]=g[i][j];d[2+i][2+j]=r[i][j];}return d;}
 }
 public static Weyl construct(Request q){need(q!=null&&q.valid(),"actual conditional Lorentzian request");return new Weyl(q);}
}
