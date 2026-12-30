package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Local serial composition with a shared affine lift at every interface; project only after the last step. */
public final class Session124LiftPath {
 private Session124LiftPath(){}
 public static final class Request implements Serializable {
  public final List<Session124ResetJetRelation.Result> steps;
  public Request(List<Session124ResetJetRelation.Result> path){
   need(path!=null&&!path.isEmpty(),"actual nonempty ordered comparator path");
   List<Session124ResetJetRelation.Result> a=new ArrayList<>(path);
   for(int i=0;i<a.size();i++)need(a.get(i)!=null&&a.get(i).valid()&&(i==0||a.get(i-1).parents.after==a.get(i).parents.before),"identical intermediate configuration jet parent in supplied order");
   steps=Collections.unmodifiableList(a);
  }
  public boolean valid(){return !steps.isEmpty();}
 }
 public static final class Result implements Serializable {
  public final Request parents;public final List<Integer> realPrefixLiftDimensions;
  public final int realLiftDimension,realGraphDimension,realDomain,realImage,realIndeterminacy;
  public final String scope="SUPPLIED_SERIAL_DECLARED_COMPARATORS_ONLY; NO NATIVE EVENT ORDER OR TRANSITION";
  private final RationalComplex[][] graph,initial,landing,coefficients;
  private Result(Request p){
   parents=p;Session124ResetJetRelation.Result first=p.steps.get(0);RationalComplex[][] G=first.admissibleLiftBasis(),L=first.landingLiftBasis(),A=first.sourceQuotientMap(),B=first.targetQuotientMap();
   int d=first.realAdmittedLiftDimension;RationalComplex[][] W=Qi.identity(d);List<Integer> dims=new ArrayList<>();dims.add(d);
   for(int i=1;i<p.steps.size();i++){
    Session124ResetJetRelation.Result r=p.steps.get(i);RationalComplex[][] U=r.admissibleLiftBasis();int j=r.realAdmittedLiftDimension;
    need(L.length==U.length,"actual shared affine ambient dimension");RationalComplex[][] m=Qi.zero(L.length,d+j);
    for(int u=0;u<m.length;u++){System.arraycopy(L[u],0,m[u],0,d);for(int v=0;v<j;v++)m[u][d+v]=U[u][v].negate();}
    RationalComplex[][] S=Qi.columns(Qi.kernel(m),d+j);int next=d+j==0?0:S[0].length;
    RationalComplex[][] w1=Arrays.copyOfRange(S,0,d),w2=Arrays.copyOfRange(S,d,d+j);
    G=times(G,w1,next);A=times(A,w1,next);W=stack(times(W,w1,next),w2);
    L=times(r.landingLiftBasis(),w2,next);B=times(r.targetQuotientMap(),w2,next);
    need(next<=d&&Qi.rank(G)==next,"ordered deterministic comparator lift path is parameterized injectively by the initial lift");
    d=next;dims.add(d);
   }
   initial=G;landing=L;coefficients=W;realLiftDimension=d;realPrefixLiftDimensions=Collections.unmodifiableList(dims);
   RationalComplex[][] e=stack(A,B);graph=Qi.columns(Qi.image(e),e.length);
   realGraphDimension=Qi.rank(graph);realDomain=Qi.rank(A);realImage=Qi.rank(B);realIndeterminacy=realGraphDimension-realDomain;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] quotientGraph(){return Qi.copy(graph);}
  public RationalComplex[][] initialLiftBasis(){return Qi.copy(initial);}
  public RationalComplex[][] finalLiftImages(){return Qi.copy(landing);}
  /** Stacked coefficient blocks in each stored step basis, ordered exactly as the supplied path. */
  public RationalComplex[][] stepLiftCoefficients(){return Qi.copy(coefficients);}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual comparator path");return new Result(p);}
 private static RationalComplex[][] times(RationalComplex[][] a,RationalComplex[][] b,int cols){return a.length==0||b.length==0?Qi.zero(a.length,cols):Qi.mul(a,b);}
 private static RationalComplex[][] stack(RationalComplex[][] a,RationalComplex[][] b){RationalComplex[][] c=Arrays.copyOf(a,a.length+b.length);System.arraycopy(b,0,c,a.length,b.length);return c;}
}
