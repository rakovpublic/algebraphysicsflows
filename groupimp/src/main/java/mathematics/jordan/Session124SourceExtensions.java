package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Relative lifts along an actual contravariant label restriction, not an assigned physical source change. */
public final class Session124SourceExtensions {
 private Session124SourceExtensions(){}
 public enum Stage { PROFILE, PURE, MIXED, RANK_SEVEN }
 public static final class Lift implements Serializable {
  public final int smallDimension,largeDimension,rank,freeDimension,obstructionDimension;
  final RationalComplex[][] small,large,R,image,section,vertical,cokernelFrame;
  private final int[] piv;
  Lift(RationalComplex[][] s,RationalComplex[][] l,RationalComplex[][] r){
   small=s;large=l;smallDimension=width(s);largeDimension=width(l);R=r;
   List<Integer> js=Qi.rref(Qi.copy(r));rank=js.size();piv=new int[rank];List<RationalComplex[]> cols=new ArrayList<>();
   for(int i=0;i<rank;i++){piv[i]=js.get(i);cols.add(Qi.column(r,piv[i]));}
   image=Qi.columns(cols,smallDimension);freeDimension=largeDimension-rank;obstructionDimension=smallDimension-rank;
   RationalComplex[][] kernel=kernel(r,largeDimension);
   vertical=product(l,kernel,freeDimension);section=Qi.zero(largeDimension,rank);for(int i=0;i<rank;i++)section[piv[i]][i]=Qi.ONE;
   cokernelFrame=extendToIdentity(image,smallDimension);
  }
  public RationalComplex[][] mapInCoordinates(){return Qi.copy(R);}
  public RationalComplex[][] kernelInFineAmbient(){return Qi.copy(vertical);}
  public RationalComplex[][] liftableCoarseBasis(){return product(small,image,rank);}
  public RationalComplex[] obstruction(RationalComplex[] coarse){
   need(coarse!=null&&coarse.length==small.length,"actual coarse ambient row count");
   RationalComplex[] c=coordinates(small,coarse),h=coordinates(cokernelFrame,c);return Arrays.copyOfRange(h,rank,h.length);
  }
  public RationalComplex[] lift(RationalComplex[] coarse){
   need(coarse!=null&&coarse.length==small.length,"actual coarse ambient row count");
   RationalComplex[] c=coordinates(small,coarse),x=coordinates(image,c);
   return largeDimension==0?Qi.zeros(large.length):Qi.apply(large,Qi.apply(section,x));
  }
 }
 public static final class Result implements Serializable {
  public final Session124ConfigurationJets.Arrow parent;
  public final int rawProfileRank,rawProfileFreedom,radialOnlyCokernelDimension;
  public final String scope="CONTRAVARIANT_LABEL_RESTRICTION_AND_CONDITIONAL_RELATIVE_LIFTS; NO_NATIVE_RESET";
  private final EnumMap<Session124ConfigurationJets.Domain,Lift> domains=new EnumMap<>(Session124ConfigurationJets.Domain.class);
  private final EnumMap<Stage,RationalComplex[][]> obstruction=new EnumMap<>(Stage.class);
  private final EnumMap<Stage,Integer> fibreDimensions=new EnumMap<>(Stage.class);
  private final BitSet newSites;
  private final RationalComplex[][] seedSection,profileInvisible;
  final Lift profileRestriction,rayRelaxedAffine;
  private Result(Session124ConfigurationJets.Arrow a){
   parent=a;Session124ConfigurationJets.Result f=a.parents.from,t=a.parents.to;int n=t.tangent.source.vertices,q=t.tangent.source.spinDimension;
   RationalComplex[][] F=a.fieldMap(),L=a.parents.arrow.labelPullback();
   newSites=new BitSet(n);newSites.set(0,n);
   for(int v=0;v<L[0].length;v++){
    int found=-1;for(int w=0;w<n;w++)if(!Qi.isZero(L[w][v])){need(found<0&&L[w][v].equals(Qi.ONE),"actual one-address retained label column");found=w;}
    need(found>=0&&newSites.get(found),"injective actual retained addresses");newSites.clear(found);
   }
   for(Session124ConfigurationJets.Domain d:Session124ConfigurationJets.Domain.values()){
    RationalComplex[][] X=f.basis(d),Y=t.basis(d);domains.put(d,new Lift(X,Y,coords(X,Qi.mul(F,Y))));
   }
   Lift af=domain(Session124ConfigurationJets.Domain.AFFINE_GENERATED),pr=domain(Session124ConfigurationJets.Domain.PROJECTIVIZED_GENERATED);
   rayRelaxedAffine=new Lift(pr.small,af.large,coords(pr.small,Session124LocalJetSupports.horizontalize(f,Qi.mul(F,af.large))));
   need(rayRelaxedAffine.rank==pr.rank,"projective restriction equals the relaxation of affine representative matching");
   radialOnlyCokernelDimension=af.obstructionDimension-pr.obstructionDimension;
   need(radialOnlyCokernelDimension>=0,"affine cokernel surjects onto the projective cokernel");
   RationalComplex[][] X=profile(f),Y=profile(t);Lift raw=new Lift(X,Y,coords(X,Qi.mul(F,Y)));profileRestriction=raw;rawProfileRank=raw.rank;rawProfileFreedom=raw.freeDimension;
   need(raw.rank==raw.smallDimension,"unrestricted profile extension along the actual label span");profileInvisible=raw.kernelInFineAmbient();
   seedSection=Qi.zero(n*q,af.smallDimension);for(int j=0;j<af.smallDimension;j++)put(seedSection,j,raw.lift(Qi.column(af.small,j)));
   obstruction.put(Stage.PROFILE,Qi.zero(0,af.smallDimension));fibreDimensions.put(Stage.PROFILE,rawProfileFreedom);
   RationalComplex[][] all=t.equations();int pureRows=0;for(Session110Normal.Result v:t.incidence.parent.vertices)pureRows+=v.differential().length;
   RationalComplex[][] pure=Arrays.copyOf(all,pureRows);List<RationalComplex[]> mix=new ArrayList<>(Arrays.asList(pure));int k=pureRows;
   for(Session110Deformation.Edge e:t.incidence.edges){
    int count=e.left().length;need(count>=10,"actual ten polarization equations precede rank-seven derivatives");for(int i=0;i<10;i++)mix.add(all[k+i]);k+=count;
   }
   need(k==all.length,"actual first jet equation partition");
   stage(Stage.PURE,pure,af.smallDimension);stage(Stage.MIXED,mix.toArray(new RationalComplex[mix.size()][]),af.smallDimension);stage(Stage.RANK_SEVEN,all,af.smallDimension);
   need(obstructionRank(Stage.RANK_SEVEN)==af.obstructionDimension&&fibreDimension(Stage.RANK_SEVEN)==af.freeDimension,"relative residual and direct restriction give the same liftability defects");
   need(Qi.isZero(product(obstruction.get(Stage.RANK_SEVEN),af.image,af.rank)),"all native liftable coarse jets have zero final correction obstruction");
   for(int v=newSites.nextClearBit(0);v<n;v=newSites.nextClearBit(v+1))for(int i=0;i<q;i++)need(Qi.isZero(profileInvisible[v*q+i])&&Qi.isZero(af.vertical[v*q+i]),"relative freedoms vanish on each retained label");
  }
  private void stage(Stage s,RationalComplex[][] eq,int c){
   RationalComplex[][] A=Qi.mul(eq,profileInvisible),B=Qi.mul(eq,seedSection);
   RationalComplex[][] R=Session110Deformation.concat(A,B);int r=Qi.rref(R).size();int k=rawProfileFreedom;
   if(r==0){obstruction.put(s,Qi.zero(0,c));fibreDimensions.put(s,k);return;}
   RationalComplex[][] X=Qi.zero(r,k),Y=Qi.zero(r,c);
   for(int i=0;i<r;i++){System.arraycopy(R[i],0,X[i],0,k);System.arraycopy(R[i],k,Y[i],0,c);}
   RationalComplex[][] D=Qi.transpose(kernel(Qi.transpose(X),r));
   obstruction.put(s,product(D,Y,c));fibreDimensions.put(s,k-Qi.rank(X));
  }
  public boolean valid(){return parent.valid();}
  public BitSet introducedSites(){return (BitSet)newSites.clone();}
  public Lift domain(Session124ConfigurationJets.Domain d){need(d!=null,"explicit domain of extension");return domains.get(d);}
  public int obstructionRank(Stage s){return Qi.rank(obstruction.get(s));}
  public int fibreDimension(Stage s){return fibreDimensions.get(s);}
  /** Residual covectors on the coordinates of the coarser AFFINE_GENERATED basis. */
  public RationalComplex[][] profileObstruction(Stage s){return Qi.copy(obstruction.get(s));}
  public RationalComplex[][] rawParticularExtensions(){return Qi.copy(seedSection);}
  public RationalComplex[][] rawInvisibleFineBasis(){return Qi.copy(profileInvisible);}
 }
 public static Result construct(Session124ConfigurationJets.Arrow a){need(a!=null&&a.valid(),"actual configuration arrow for relative lifts");return new Result(a);}
 public static final class RepresentativeRequest implements Serializable {
  public final Result parent;private final RationalComplex[] coarse;
  public RepresentativeRequest(Result p,RationalComplex[] x){
   need(p!=null&&p.valid()&&x!=null&&x.length==p.parent.fieldMap().length,"actual coarse affine ambient velocity");for(RationalComplex z:x)need(z!=null,"exact entries");parent=p;coarse=x.clone();
  }
  public boolean valid(){return parent.valid();}
 }
 public static final class Representative implements Serializable {
  public final RepresentativeRequest parents;public final boolean exactAffineLift;
  private final RationalComplex[] fine,corrected,difference;
  private Representative(RepresentativeRequest p){
   parents=p;Result r=p.parent;RationalComplex[] u=p.coarse;Lift a=r.domain(Session124ConfigurationJets.Domain.AFFINE_GENERATED);
   exactAffineLift=Qi.isZero(a.obstruction(u));
   RationalComplex[][] h=Session124LocalJetSupports.horizontalize(r.parent.parents.from,Qi.columns(Collections.singletonList(u),u.length));
   fine=exactAffineLift?a.lift(u):r.rayRelaxedAffine.lift(Qi.column(h,0));corrected=Qi.apply(r.parent.fieldMap(),fine);difference=Qi.sub(corrected,u);
   need(Qi.isZero(Session124LocalJetSupports.horizontalize(r.parent.parents.from,Qi.columns(Collections.singletonList(difference),u.length))),"relative repair changes only the actual retained radial representative");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[] fineVelocity(){return fine.clone();}
  public RationalComplex[] correctedCoarseVelocity(){return corrected.clone();}
  public RationalComplex[] radialCorrection(){return difference.clone();}
 }
 public static Representative repairRepresentative(RepresentativeRequest p){need(p!=null&&p.valid(),"actual coarse representative for conditional ray lift");return new Representative(p);}
 static RationalComplex[][] profile(Session124ConfigurationJets.Result j){
  RationalComplex[][] p=j.tangent.source.parents.labels(),W=Qi.columns(Qi.image(p),p.length),A=coords(W,p);
  int q=p.length,n=p[0].length,r=width(W);RationalComplex[][] X=Qi.zero(q*n,q*r);
  for(int v=0;v<n;v++)for(int i=0;i<q;i++)for(int k=0;k<r;k++)X[v*q+i][i*r+k]=A[k][v];return X;
 }
 static int width(RationalComplex[][] a){return a.length==0?0:a[0].length;}
 static RationalComplex[][] product(RationalComplex[][] a,RationalComplex[][] b,int columns){return a.length==0||b.length==0?Qi.zero(a.length,columns):Qi.mul(a,b);}
 static RationalComplex[][] kernel(RationalComplex[][] a,int n){return Qi.columns(Qi.kernel(a.length==0?Qi.zero(1,n):a),n);}
 static RationalComplex[] coordinates(RationalComplex[][] b,RationalComplex[] v){
  if(b.length==0){need(v.length==0,"actual zero fibre");return Qi.zeros(0);}return Qi.solve(b,v);
 }
 static RationalComplex[][] coords(RationalComplex[][] b,RationalComplex[][] x){
  need(b.length==x.length,"same ambient rows for coordinate solver");RationalComplex[][] m=Qi.zero(width(b),width(x));
  for(int j=0;j<width(x);j++)put(m,j,coordinates(b,Qi.column(x,j)));return m;
 }
 static RationalComplex[][] extendToIdentity(RationalComplex[][] b,int n){
  if(n==0)return Qi.zero(0,0);RationalComplex[][] a=Session110Deformation.concat(b,Qi.identity(n));return Qi.columns(Qi.image(a),n);
 }
 static void put(RationalComplex[][] a,int j,RationalComplex[] x){need(a.length==x.length,"actual target shape");for(int i=0;i<a.length;i++)a[i][j]=x[i];}
}
