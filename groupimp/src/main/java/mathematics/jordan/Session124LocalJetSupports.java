package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Fixed-object labelled locality of actual source affine and projective jets, not state-event identification. */
public final class Session124LocalJetSupports {
 private Session124LocalJetSupports(){}
 public static final class Request implements Serializable {
  public final Session124ConfigurationJets.Result parent;
  private final BitSet sites;
  public Request(Session124ConfigurationJets.Result p,int... values){
   need(p!=null&&p.valid()&&values!=null,"actual configuration and explicit support");parent=p;sites=new BitSet();
   for(int v:values){need(v>=0&&v<p.tangent.source.vertices&&!sites.get(v),"distinct actual site indices");sites.set(v);}
  }
  public BitSet sites(){return (BitSet)sites.clone();}
  public boolean valid(){return parent.valid();}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int affineDimension,horizontalizedAffineDimension,projectiveDimension,affineQuotientDimension,projectiveQuotientDimension;
  public final int affineJointDefect,quotientJointDefect,labelFreedom,rawProfileDimensionBound;
  public final int observedQuotientDimension,affineObservationRank,orbitInvisibleObservationRank,unrestrictedLinearDisplacementRankBound;
  public final String scope="FIXED_SOURCE_LABEL_SUPPORT_ONLY; NO_NATIVE_EVENT_MARKING_OR_UPDATE";
  private final RationalComplex[][] affine,projective,affineQuotient,projectiveQuotient,singleSiteSum,singleSiteQuotient,unobservedQuotient;
  private Result(Request p){
   parents=p;Session124ConfigurationJets.Result a=p.parent;int n=a.tangent.source.vertices,q=a.tangent.source.spinDimension;
   RationalComplex[][] G=a.basis(Session124ConfigurationJets.Domain.AFFINE_GENERATED),B=a.basis(Session124ConfigurationJets.Domain.PROJECTIVIZED_GENERATED);
   affine=local(G,p.sites,q,n);projective=local(B,p.sites,q,n);RationalComplex[][] h=horizontalize(a,affine);
   affineDimension=width(affine);horizontalizedAffineDimension=Qi.rank(h);projectiveDimension=width(projective);
   RationalComplex[][] labels=a.tangent.source.parents.labels();List<RationalComplex[]> outside=new ArrayList<>();
   for(int v=0;v<n;v++)if(!p.sites.get(v))outside.add(Qi.column(labels,v));
   labelFreedom=Qi.rank(labels)-Qi.rank(Qi.columns(outside,q));rawProfileDimensionBound=q*labelFreedom;
   need(affineDimension<=rawProfileDimensionBound,"the generated label-profile extension bounds actual local jets");
   need(contains(projective,h),"horizontalization never extends actual labelled support");
   affineQuotient=image(quotient(a,h));projectiveQuotient=image(quotient(a,projective));
   affineQuotientDimension=Qi.rank(affineQuotient);projectiveQuotientDimension=Qi.rank(projectiveQuotient);
   List<RationalComplex[]> cols=new ArrayList<>();
   for(int v=p.sites.nextSetBit(0);v>=0;v=p.sites.nextSetBit(v+1)){
    BitSet b=new BitSet();b.set(v);RationalComplex[][] f=local(G,b,q,n);for(int j=0;j<width(f);j++)cols.add(Qi.column(f,j));
   }
   singleSiteSum=Qi.columns(cols,n*q);singleSiteQuotient=image(quotient(a,horizontalize(a,singleSiteSum)));
   need(contains(affine,singleSiteSum)&&contains(affineQuotient,singleSiteQuotient)&&contains(projectiveQuotient,affineQuotient),"affine single-site and projective support inclusions");
   affineJointDefect=affineDimension-cols.size();quotientJointDefect=affineQuotientDimension-Qi.rank(singleSiteQuotient);
   BitSet not=p.sites();not.flip(0,n);
   unobservedQuotient=image(quotient(a,horizontalize(a,local(G,not,q,n))));
   observedQuotientDimension=a.orbitQuotientDimension-Qi.rank(unobservedQuotient);
   RationalComplex[][] Pi=quotient(a,horizontalize(a,G));
   RationalComplex[][] Z=Qi.columns(Qi.kernel(Pi.length==0?Qi.zero(1,width(G)):Pi),width(G));
   RationalComplex[][] E=Qi.zero(q*p.sites.cardinality(),width(G));int k=0;
   for(int v=p.sites.nextSetBit(0);v>=0;v=p.sites.nextSetBit(v+1))for(int i=0;i<q;i++)E[k++]=G[v*q+i].clone();
   affineObservationRank=Qi.rank(E);orbitInvisibleObservationRank=E.length==0?0:Qi.rank(Qi.mul(E,Z));
   need(observedQuotientDimension==affineObservationRank-orbitInvisibleObservationRank,"exact quotient observation via invisible evaluations and complementary support");
   unrestrictedLinearDisplacementRankBound=Math.min(observedQuotientDimension,affineQuotientDimension);
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] affineBasis(){return Qi.copy(affine);}
  public RationalComplex[][] projectiveBasis(){return Qi.copy(projective);}
  public RationalComplex[][] affineQuotientBasis(){return Qi.copy(affineQuotient);}
  public RationalComplex[][] projectiveQuotientBasis(){return Qi.copy(projectiveQuotient);}
  public RationalComplex[][] affineSingleSiteSum(){return Qi.copy(singleSiteSum);}
  public RationalComplex[][] quotientSingleSiteSum(){return Qi.copy(singleSiteQuotient);}
  /** Annihilated by all quotient observables using only the selected site's data. */
  public RationalComplex[][] unobservedQuotientBasis(){return Qi.copy(unobservedQuotient);}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual labelled locality request");return new Result(p);}
 public static final class PullbackRequest implements Serializable {
  public final Result larger;public final Session124ConfigurationJets.Arrow arrow;
  public PullbackRequest(Result p,Session124ConfigurationJets.Arrow a){
   need(p!=null&&p.valid()&&a!=null&&a.valid()&&p.parents.parent==a.parents.to,"actual target localization and actual contravariant arrow endpoint");larger=p;arrow=a;
  }
  public boolean valid(){return larger.valid()&&arrow.valid();}
 }
 public static final class Pullback implements Serializable {
  public final PullbackRequest parents;public final Result smaller;
  public final int affineRank,affineLocalizedQuotientRank,projectiveRank,projectiveLocalizedQuotientRank;
  private Pullback(PullbackRequest p){
   parents=p;RationalComplex[][] L=p.arrow.parents.arrow.labelPullback(), F=p.arrow.fieldMap();BitSet selected=p.larger.parents.sites();
   List<Integer> sites=new ArrayList<>();int nv=p.arrow.parents.from.tangent.source.vertices;
   for(int i=0;i<nv;i++)for(int j=selected.nextSetBit(0);j>=0;j=selected.nextSetBit(j+1))if(!Qi.isZero(L[j][i])){sites.add(i);break;}
   int[] ids=new int[sites.size()];for(int i=0;i<ids.length;i++)ids[i]=sites.get(i);
   smaller=construct(new Request(p.arrow.parents.from,ids));
   RationalComplex[][] A=Qi.mul(F,p.larger.affine),B=Qi.mul(F,p.larger.projective);
   need(contains(smaller.affine,A)&&contains(smaller.projective,B),"native pullback preserves the actual induced label support and profile");
   affineRank=Qi.rank(A);projectiveRank=Qi.rank(B);
   affineLocalizedQuotientRank=Qi.rank(quotient(smaller.parents.parent,horizontalize(smaller.parents.parent,A)));
   projectiveLocalizedQuotientRank=Qi.rank(quotient(smaller.parents.parent,B));
  }
  public boolean valid(){return parents.valid()&&smaller.valid();}
 }
 public static Pullback pullback(PullbackRequest p){need(p!=null&&p.valid(),"actual localized contravariant arrow");return new Pullback(p);}
 static RationalComplex[][] local(RationalComplex[][] b,BitSet sites,int q,int n){
  RationalComplex[][] c=Qi.zero(Math.max(1,q*(n-sites.cardinality())),width(b));int k=0;
  for(int v=0;v<n;v++)if(!sites.get(v))for(int i=0;i<q;i++)c[k++]=b[v*q+i].clone();
  return Qi.mul(b,Qi.columns(Qi.kernel(c),width(b)));
 }
 static RationalComplex[][] horizontalize(Session124ConfigurationJets.Result a,RationalComplex[][] b){
  int q=a.tangent.source.spinDimension,n=a.tangent.source.vertices; RationalComplex[][] out=Qi.zero(n*q,width(b));
  for(int j=0;j<width(b);j++)for(int v=0;v<n;v++){
   RationalComplex[] x=Qi.zeros(q);for(int i=0;i<q;i++)x[i]=b[v*q+i][j];x=a.tangent.horizontal(v,x);for(int i=0;i<q;i++)out[v*q+i][j]=x[i];
  }return out;
 }
 static RationalComplex[][] quotient(Session124ConfigurationJets.Result a,RationalComplex[][] b){
  int q=a.tangent.source.spinDimension,n=a.tangent.source.vertices;RationalComplex[][] out=Qi.zero(a.orbitQuotientDimension,width(b));
  if(out.length>0)for(int j=0;j<width(b);j++){
   RationalComplex[][] u=Qi.zero(q,n);for(int v=0;v<n;v++)for(int i=0;i<q;i++)u[i][v]=b[v*q+i][j];
   RationalComplex[] z=a.quotient(u);for(int i=0;i<z.length;i++)out[i][j]=z[i];
  }return out;
 }
 static int width(RationalComplex[][] a){return a.length==0?0:a[0].length;}
 static RationalComplex[][] image(RationalComplex[][] a){return Qi.columns(Qi.image(a),a.length);}
 static boolean contains(RationalComplex[][] a,RationalComplex[][] b){return a.length==0||Qi.rank(Session110Deformation.concat(a,b))==Qi.rank(a);}
}
