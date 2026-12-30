package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124SourceExtensions.*;

/** Compatible-section limit of explicitly given actual source objects and restrictions. */
public final class Session124SourceDiagram {
 private Session124SourceDiagram(){}
 public enum Mode { AFFINE, PROJECTIVE, STRICT_HORIZONTAL, COMMON_SPIN_ORBIT, ORBIT_QUOTIENT }
 public static final class Request implements Serializable {
  public final List<Session124ConfigurationJets.Result> objects;
  public final List<Session124ConfigurationJets.Arrow> arrows;
  public final Mode mode;
  public Request(List<Session124ConfigurationJets.Result> o,List<Session124ConfigurationJets.Arrow> a,Mode m){
   need(o!=null&&!o.isEmpty()&&a!=null&&m!=null,"explicit nonempty source diagram and one actual domain");
   Set<Session124ConfigurationJets.Result> set=Collections.newSetFromMap(new IdentityHashMap<>());
   for(Session124ConfigurationJets.Result v:o)need(v!=null&&v.valid()&&set.add(v),"distinct actual object parents");
   for(Session124ConfigurationJets.Arrow x:a)need(x!=null&&x.valid()&&set.contains(x.parents.from)&&set.contains(x.parents.to),"actual arrow endpoints present by identity");
   objects=Collections.unmodifiableList(new ArrayList<>(o));arrows=Collections.unmodifiableList(new ArrayList<>(a));mode=m;
  }
  public boolean valid(){return !objects.isEmpty();}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int dimension,connectedComponents,objectDimensionsSum;
  public final List<Integer> marginalDimensions,localOneArrowDimensions,globalMarginalLosses;
  public final String scope="COMPATIBLE_LINEAR_SECTIONS_OF_SUPPLIED_ACTUAL_DIAGRAM_ONLY; NOT_A_PHYSICAL_SECTION";
  private final RationalComplex[][] sections;
  private final List<RationalComplex[][]> frames;
  private final int[] offsets;
  private Result(Request p){
   parents=p;int n=p.objects.size();List<RationalComplex[][]> b=new ArrayList<>();List<RationalComplex[][]> q=new ArrayList<>();offsets=new int[n+1];int[] component=new int[n];
   for(int i=0;i<n;i++){
    Session124ConfigurationJets.Result j=p.objects.get(i);RationalComplex[][] B=frame(j,p.mode),Q=p.mode==Mode.ORBIT_QUOTIENT?orbitFrame(j):B;
    b.add(B);q.add(Q);offsets[i+1]=offsets[i]+width(B);component[i]=i;
   }
   objectDimensionsSum=offsets[n];frames=Collections.unmodifiableList(b);
   List<RationalComplex[]> constraintRows=new ArrayList<>();List<List<RationalComplex[]>> incomingAnnihilators=new ArrayList<>();for(int i=0;i<n;i++)incomingAnnihilators.add(new ArrayList<>());
   for(Session124ConfigurationJets.Arrow a:p.arrows){
    int i=p.objects.indexOf(a.parents.from),j=p.objects.indexOf(a.parents.to),d=width(b.get(i)),e=width(b.get(j));
    int x=root(component,i),y=root(component,j);component[x]=y;
    RationalComplex[][] moved=Qi.mul(a.fieldMap(),b.get(j));RationalComplex[][] r=coords(q.get(i),moved);
    if(p.mode==Mode.ORBIT_QUOTIENT)r=Arrays.copyOfRange(r,r.length-d,r.length);
    for(int k=0;k<d;k++){
     RationalComplex[] row=Qi.zeros(objectDimensionsSum);row[offsets[i]+k]=Qi.ONE;
     for(int l=0;l<e;l++)row[offsets[j]+l]=row[offsets[j]+l].subtract(r[k][l]);constraintRows.add(row);
    }
    if(d>0){
     RationalComplex[][] annihilator=Qi.transpose(kernel(Qi.transpose(r),d));
     incomingAnnihilators.get(i).addAll(Arrays.asList(annihilator));
    }
   }
   int nc=0;for(int i=0;i<n;i++)if(component[i]==i)nc++;connectedComponents=nc;
   RationalComplex[][] A=constraintRows.toArray(new RationalComplex[constraintRows.size()][]);sections=kernel(A,objectDimensionsSum);
   dimension=width(sections);List<Integer> ms=new ArrayList<>(),ls=new ArrayList<>(),ds=new ArrayList<>();
   for(int i=0;i<n;i++){
    int local=offsets[i+1]-offsets[i]-Qi.rank(incomingAnnihilators.get(i).toArray(new RationalComplex[0][]));
    int global=Qi.rank(marginal(i));need(global<=local,"limit marginals satisfy every incident restriction equation");
    ms.add(global);ls.add(local);ds.add(local-global);
   }
   marginalDimensions=Collections.unmodifiableList(ms);localOneArrowDimensions=Collections.unmodifiableList(ls);globalMarginalLosses=Collections.unmodifiableList(ds);
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] basis(){return Qi.copy(sections);}
  public RationalComplex[][] marginal(int index){return Qi.copy(Arrays.copyOfRange(sections,offsets[index],offsets[index+1]));}
  /** Coordinates in the compatible-section frame for one prescribed marginal; no canonical physical choice. */
  public RationalComplex[] liftMarginal(int i,RationalComplex[] coefficients){
   RationalComplex[][] a=marginal(i);need(coefficients!=null&&coefficients.length==a.length,"actual marginal coordinate sizes");
   List<Integer> j=Qi.rref(Qi.copy(a));List<RationalComplex[]> c=new ArrayList<>();for(int k:j)c.add(Qi.column(a,k));
   RationalComplex[] s=coordinates(Qi.columns(c,a.length),coefficients),v=Qi.zeros(dimension);for(int k=0;k<j.size();k++)v[j.get(k)]=s[k];return v;
  }
  public RationalComplex[][] objectFrame(int i){return Qi.copy(frames.get(i));}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual compatible-section request");return new Result(p);}
 private static int root(int[] a,int n){while(n!=a[n])n=a[n];return n;}
 private static RationalComplex[][] orbitFrame(Session124ConfigurationJets.Result j){
  RationalComplex[][] O=j.basis(Session124ConfigurationJets.Domain.COMMON_SPIN_ORBIT),B=j.basis(Session124ConfigurationJets.Domain.PROJECTIVIZED_GENERATED);
  return Qi.columns(Qi.image(Session110Deformation.concat(O,B)),O.length);
 }
 private static RationalComplex[][] frame(Session124ConfigurationJets.Result j,Mode m){
  switch(m){
   case AFFINE:return j.basis(Session124ConfigurationJets.Domain.AFFINE_GENERATED);
   case PROJECTIVE:return j.basis(Session124ConfigurationJets.Domain.PROJECTIVIZED_GENERATED);
   case STRICT_HORIZONTAL:return j.basis(Session124ConfigurationJets.Domain.STRICT_HORIZONTAL);
   case COMMON_SPIN_ORBIT:return j.basis(Session124ConfigurationJets.Domain.COMMON_SPIN_ORBIT);
   case ORBIT_QUOTIENT:{RationalComplex[][] x=orbitFrame(j);RationalComplex[][] a=Qi.zero(x.length,j.orbitQuotientDimension);
    for(int i=0;i<x.length;i++)System.arraycopy(x[i],x[i].length-a[i].length,a[i],0,a[i].length);return a;}
   default:throw new IllegalArgumentException("unknown section mode");
  }
 }
}
