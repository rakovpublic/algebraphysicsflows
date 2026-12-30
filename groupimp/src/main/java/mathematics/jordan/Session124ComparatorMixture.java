package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import static mathematics.jordan.Session107TensorLaws.need;

/** Conditional S90 comparator certificate; the interpolation parameter is never an event rate. */
public final class Session124ComparatorMixture {
 private Session124ComparatorMixture(){}
 public static final class Request implements Serializable {
  private final long[][] vertices;
  public Request(long[][] v){need(v!=null&&v.length==4,"tetrahedron required");vertices=new long[4][];
   for(int i=0;i<4;i++){need(v[i]!=null&&v[i].length==3,"three coordinates required");vertices[i]=v[i].clone();
    for(long x:vertices[i])need(x>=-1000000&&x<=1000000,"safe exact bounded lattice coordinates");}
   need(valid(),"nondegenerate tetrahedron with a unique first coordinate minimum");
  }
  public boolean valid(){return Session90Update.step(vertices,-1)!=null;}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int firstAxis;
  private final int[] retained;
  private final Rational[] varianceDifference,orderMeanDifference;
  private Result(Request r){
   parents=r;Session90Update.Step s=Session90Update.step(r.vertices,-1);firstAxis=s.a;
   retained=new int[2];for(int i=0,k=0;i<3;i++)if(i!=s.a)retained[k++]=i;
   Rational a=delta(s.C0),b=delta(s.C1),d=s.m0[0].subtract(s.m1[0]),e=s.m0[1].subtract(s.m1[1]);
   Rational k=d.multiply(d).subtract(e.multiply(e));
   varianceDifference=new Rational[]{a,b.subtract(a).add(k),k.negate()};
   orderMeanDifference=new Rational[3];
   for(int c=0;c<3;c++){
    int x=(c+1)%3,y=(c+2)%3;
    Session90Update.Law2 X=Session90Update.uniform2(Session90Update.shadow(r.vertices,x));
    Session90Update.Law2 Y=Session90Update.uniform2(Session90Update.shadow(r.vertices,y));
    orderMeanDifference[c]=X.mean[c<x?c:c-1].subtract(Y.mean[c<y?c:c-1]);
   }
  }
  public boolean valid(){return parents.valid();}
  public int[] retainedAxes(){return retained.clone();}
  public Rational[] varianceDifferenceCoefficients(){return varianceDifference.clone();}
  public Rational[] orderMeanDifferenceCoefficients(){return orderMeanDifference.clone();}
  public Rational varianceGap(Rational lambda){parameter(lambda);return varianceDifference[0].add(lambda.multiply(varianceDifference[1].add(lambda.multiply(varianceDifference[2]))));}
  public Rational orderMeanGap(int remaining,Rational lambda){parameter(lambda);need(remaining>=0&&remaining<3,"remaining axis index");return lambda.multiply(Rational.ONE.subtract(lambda)).multiply(orderMeanDifference[remaining]);}
  public boolean everyInteriorMixtureFailsFixedAxisCommutation(){for(Rational c:orderMeanDifference)if(c.signum()!=0)return true;return false;}
 }
 private static Rational delta(Rational[][] c){return c[0][0].subtract(c[1][1]);}
 private static void parameter(Rational x){need(x!=null&&x.signum()>=0&&x.compareTo(Rational.ONE)<=0,"mixture parameter in [0,1]");}
 public static Result construct(Request r){need(r!=null&&r.valid(),"actual S90-domain comparator input");return new Result(r);}
}
