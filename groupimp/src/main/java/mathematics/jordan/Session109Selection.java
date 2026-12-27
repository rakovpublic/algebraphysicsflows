package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import mathematics.representation.Echelon;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact real orbit maps on the accepted FULL family domain. No source/admission filter. */
public final class Session109Selection {
 private Session109Selection(){}
 public enum Sector { WEAK, COMPLEMENT, NEUTRAL }
 public static final class SectorMap implements java.io.Serializable {
  public final Sector sector;public final int domainDimension,dimension;public final List<Integer> indices;
  private SectorMap(Sector s,int d,List<Integer> is){sector=s;domainDimension=d;indices=Collections.unmodifiableList(new ArrayList<>(is));dimension=is.size();}
  public RationalVector project(RationalVector x){need(x!=null&&x.dimension()==domainDimension,"full real coefficient domain");Rational[] y=Echelon.zeros(dimension);for(int k=0;k<dimension;k++)y[k]=x.get(indices.get(k));return new RationalVector(y);}
  public RationalVector include(RationalVector x){need(x!=null&&x.dimension()==dimension,"sector inclusion domain");Rational[] y=Echelon.zeros(domainDimension);for(int k=0;k<dimension;k++)y[indices.get(k)]=x.get(k);return new RationalVector(y);}
 }
 public static final class Decomposition implements java.io.Serializable {
  public final Session108FamilyFluctuations.Basis parent;public final SectorMap weak,complement,neutral;
  private Decomposition(Session108FamilyFluctuations.Basis b,List<List<Integer>> is){parent=b;weak=new SectorMap(Sector.WEAK,b.dimension,is.get(0));complement=new SectorMap(Sector.COMPLEMENT,b.dimension,is.get(1));neutral=new SectorMap(Sector.NEUTRAL,b.dimension,is.get(2));}
  public boolean valid(){return parent.valid();}
  public RationalVector reconstruct(RationalVector w,RationalVector x,RationalVector z){return weak.include(w).add(complement.include(x)).add(neutral.include(z));}
 }
 static int siteSector(int i){for(int s=0;s<12;s++)if(i>=Session107OperatorFamily.off(s)&&i<Session107OperatorFamily.off(s)+Session107OperatorFamily.dim(s))return s;throw new IllegalArgumentException("site bounds");}
 static int orbit(int s,int t){return Math.min(Math.min(12*s+t,12*t+s),Math.min(12*((s+6)%12)+(t+6)%12,12*((t+6)%12)+(s+6)%12));}
 static Sector sector(int key){int i=key/9/32,j=key/9%32,k=orbit(siteSector(i),siteSector(j));if(k==orbit(4,10))return Sector.NEUTRAL;for(int[] st:new int[][]{{0,2},{0,3},{1,4},{1,5}})if(k==orbit(st[0],st[1]))return Sector.WEAK;return Sector.COMPLEMENT;}
 public static Decomposition decompose(Session108FamilyFluctuations.Basis b){need(b!=null&&b.valid(),"actual accepted full family parent");List<List<Integer>> is=Arrays.asList(new ArrayList<>(),new ArrayList<>(),new ArrayList<>());for(int k=0;k<b.dimension;k++){Sector s=null;for(int key:b.columns().get(k).keySet()){Sector t=sector(key);need(s==null||s==t,"orbit-closed projection: a real basis column cannot be split");s=t;}need(s!=null,"nonzero accepted basis column");is.get(s.ordinal()).add(k);}Decomposition d=new Decomposition(b,is);need(d.weak.dimension==144&&d.complement.dimension==126&&d.neutral.dimension==12,"full accepted orbit reconstruction, not an aligned constructor");return d;}
 public static final class Request implements java.io.Serializable {
  public final Decomposition parent;public final RationalVector coordinates;
  public Request(Decomposition d,RationalVector c){need(d!=null&&d.valid()&&c!=null&&c.dimension()==d.parent.dimension,"actual decomposition and all real coefficients");parent=d;coordinates=new RationalVector(Session107FluctuationMap.values(c));}
  public boolean valid(){return parent.valid();}
 }
 public static final class Chart implements java.io.Serializable {
  public final int row,pivot;private final RationalComplex[] h,y;
  private Chart(RationalComplex[][] W,int r,int p){row=r;pivot=p;h=Qi.column(W,p);y=Qi.zeros(W[0].length);for(int j=0;j<y.length;j++)y[j]=W[r][j].divide(W[r][p]);for(int i=0;i<2;i++)for(int j=0;j<y.length;j++)need(W[i][j].equals(h[i].multiply(y[j])),"minor/pivot reconstruction");}
  public RationalComplex[] generator(){return h.clone();}public RationalComplex[] coefficients(){return y.clone();}
  public RationalComplex transitionTo(Chart other){need(other!=null,"actual second chart");int r=Qi.isZero(h[0])?1:0;RationalComplex l=other.h[r].divide(h[r]);need(!Qi.isZero(l)&&Qi.equal(other.h,Qi.scale(h,l))&&Qi.equal(other.y,Qi.scale(y,Qi.ONE.divide(l))),"same projective line and inverse rescaling");return l;}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final RationalVector weakCoordinates,complementCoordinates,neutralCoordinates;public final int rank;public final boolean active,complementZero;public final List<Chart> charts;
  private final RationalComplex[][] W;private final List<RationalComplex[][]> weak,complement,neutral,full;
  private Result(Request q,RationalVector w,RationalVector x,RationalVector z,List<RationalComplex[][]> a,List<RationalComplex[][]> b,List<RationalComplex[][]> c,List<RationalComplex[][]> f,RationalComplex[][] matrix,List<Chart> cs){parents=q;weakCoordinates=w;complementCoordinates=x;neutralCoordinates=z;weak=Session107Operator.copy(a);complement=Session107Operator.copy(b);neutral=Session107Operator.copy(c);full=Session107Operator.copy(f);W=Qi.copy(matrix);rank=Qi.rank(W);active=rank>0;boolean zero=true;for(int k=0;k<x.dimension();k++)zero&=x.get(k).signum()==0;complementZero=zero;charts=Collections.unmodifiableList(cs);}
  public boolean valid(){return parents.valid();}public RationalComplex[][] matrix(){return Qi.copy(W);}public List<RationalComplex[][]> full(){return Session107Operator.copy(full);}public List<RationalComplex[][]> weak(){return Session107Operator.copy(weak);}public List<RationalComplex[][]> complement(){return Session107Operator.copy(complement);}public List<RationalComplex[][]> neutral(){return Session107Operator.copy(neutral);}
  /** Empty at rank0 or2: neither has a distinguished image LINE. */
  public List<RationalComplex[]> imageLine(){List<RationalComplex[]> out=new ArrayList<>();if(rank==1)out.add(charts.get(0).generator());return Collections.unmodifiableList(out);}
 }
 static RationalComplex[][] extract(List<RationalComplex[][]> ds){RationalComplex[][] W=Qi.zero(2,36);int[] l={0,0,1,1},r={2,3,4,5};for(int t=0;t<4;t++)for(int a=0;a<3;a++)for(int b=0;b<3;b++){RationalComplex[][] D=ds.get(3*a+b);RationalComplex u=D[Session107Operator.OFF[l[t]]][Session107Operator.OFF[r[t]]],v=D[Session107Operator.OFF[l[t]]+1][Session107Operator.OFF[r[t]]];int j=9*t+3*a+b;W[0][j]=t%2==0?u:v.conjugate();W[1][j]=t%2==0?v:u.conjugate().negate();}return W;}
 static List<RationalComplex[][]> reconstructWeak(Session108FamilyFluctuations.Basis b,RationalComplex[][] W){Map<Integer,RationalComplex> sum=new TreeMap<>();int[] l={0,0,1,1},r={2,3,4,5};for(int t=0;t<4;t++)for(int a=0;a<3;a++)for(int c=0;c<3;c++){int j=9*t+3*a+c;RationalComplex u=W[0][j],v=W[1][j];if(t%2==1){RationalComplex old=u;u=v.conjugate().negate();v=old.conjugate();}if(Qi.isZero(u)&&Qi.isZero(v))continue;RationalComplex[][] B=Qi.zero(32,32);for(int colour=0;colour<(t<2?3:1);colour++){B[Session107Operator.OFF[l[t]]+2*colour][Session107Operator.OFF[r[t]]+colour]=u;B[Session107Operator.OFF[l[t]]+2*colour+1][Session107Operator.OFF[r[t]]+colour]=v;}RationalComplex[][] Y=Qi.zero(3,3);Y[a][c]=Qi.ONE;for(Map.Entry<Integer,RationalComplex> e:Session108FamilyFluctuations.pack(Session108FamilyFluctuations.project(b.lift(),B,Y)).entrySet())Session108FamilyFluctuations.add(sum,e.getKey(),e.getValue());}return Session108FamilyFluctuations.unpack(sum);}
 static boolean equal(List<RationalComplex[][]> a,List<RationalComplex[][]> b){for(int k=0;k<9;k++)if(!Qi.equal(a.get(k),b.get(k)))return false;return true;}
 public static Result extract(Request q){need(q!=null&&q.valid(),"actual full-family extraction request");Decomposition d=q.parent;RationalVector w=d.weak.project(q.coordinates),x=d.complement.project(q.coordinates),z=d.neutral.project(q.coordinates);need(d.reconstruct(w,x,z).equals(q.coordinates),"real sector inclusion/projection reconstruction");List<RationalComplex[][]> a=d.parent.components(d.weak.include(w)),b=d.parent.components(d.complement.include(x)),c=d.parent.components(d.neutral.include(z)),f=d.parent.components(q.coordinates);RationalComplex[][] W=extract(a);need(equal(a,reconstructWeak(d.parent,W)),"actual metric/star/J weak reconstruction");for(RationalComplex[][] N:c)for(RationalComplex[][] pi:d.parent.lift().left())need(Qi.isZero(Qi.commutator(N,pi)),"neutral orbit invisible under every labelled physical fluctuation");int rank=Qi.rank(W);boolean minors=true;for(int i=0;i<36;i++)for(int j=i+1;j<36;j++)minors&=Qi.isZero(W[0][i].multiply(W[1][j]).subtract(W[1][i].multiply(W[0][j])));need(minors==(rank<=1),"intrinsic rank/minor equivalence");List<Chart> cs=new ArrayList<>();if(rank==1)for(int r=0;r<2;r++)for(int p=0;p<36;p++)if(!Qi.isZero(W[r][p]))cs.add(new Chart(W,r,p));return new Result(q,w,x,z,a,b,c,f,W,cs);}
 public static final class FullCertificate implements java.io.Serializable {
  public final Result parent;public final Session108FamilyFluctuations.Aligned comparison;
  private FullCertificate(Result r,Session108FamilyFluctuations.Aligned a){parent=r;comparison=a;}
  public boolean valid(){return parent.valid()&&comparison.valid();}
 }
 /** PROPERTY certificate only: it does not remove complementary input coordinates. */
 public static FullCertificate fullComparison(Result r){need(r!=null&&r.valid()&&r.rank<=1&&r.complementZero,"full scalar certificate requires common weak line AND zero complementary sectors; R_col/rank alone insufficient");List<RationalComplex[][]> ys=new ArrayList<>();RationalComplex[] h=Qi.zeros(2),y=Qi.zeros(36);if(r.rank==1){h=r.charts.get(0).generator();y=r.charts.get(0).coefficients();}for(int t=0;t<4;t++){RationalComplex[][] Y=Qi.zero(3,3);for(int a=0;a<3;a++)for(int b=0;b<3;b++)Y[a][b]=t%2==0?y[9*t+3*a+b]:y[9*t+3*a+b].conjugate();ys.add(Y);}RationalComplex[][] M=Qi.zero(3,3);for(int a=0;a<3;a++)for(int b=0;b<3;b++)M[a][b]=r.neutral.get(3*a+b)[14][30];Session108FamilyFluctuations.Aligned proof=Session108FamilyFluctuations.aligned(new Session108FamilyFluctuations.AlignedRequest(r.parents.parent.parent,ys,h,M));need(equal(proof.point.dirac(),r.full),"same actual entire scalar operator, not an output filter");return new FullCertificate(r,proof);}
 public static final class FrameRequest implements java.io.Serializable {
  public final Result parent;private final RationalComplex[][] S,T;
  public FrameRequest(Result r,RationalComplex[][] s,RationalComplex[][] t){need(r!=null&&r.valid(),"actual extraction parent");Session107TensorLaws.shape(s,2,2);Session107TensorLaws.shape(t,36,36);need(Qi.rank(s)==2&&Qi.rank(t)==36,"invertible transported weak/column frames");parent=r;S=Qi.copy(s);T=Qi.copy(t);}
  public boolean valid(){return parent.valid();}public RationalComplex[][] weakFrame(){return Qi.copy(S);}public RationalComplex[][] columnFrame(){return Qi.copy(T);}
 }
 public static final class Frame implements java.io.Serializable {
  public final FrameRequest parents;private final RationalComplex[][] W,kappa,metric;
  private Frame(FrameRequest q,RationalComplex[][] w,RationalComplex[][] k){parents=q;W=Qi.copy(w);kappa=Qi.copy(k);RationalComplex[][] inv=Session107Effective.inverse(q.S),g=Qi.scale(Qi.identity(2),q.parent.parents.parent.parent.lift().metric()[6][6]);metric=Qi.mul(Qi.adjoint(inv),Qi.mul(g,inv));}
  public boolean valid(){return parents.valid();}public RationalComplex[][] matrix(){return Qi.copy(W);}public RationalComplex[][] pseudoreality(){return Qi.copy(kappa);}public RationalComplex[][] metric(){return Qi.copy(metric);}
 }
 public static Frame transport(FrameRequest q){need(q!=null&&q.valid(),"actual transported line data");RationalComplex[][] epsilon={{Qi.ZERO,Qi.ONE},{Qi.ONE.negate(),Qi.ZERO}},k=Qi.mul(q.S,Qi.mul(epsilon,Session107Effective.inverse(Qi.conj(q.S)))),W=Qi.mul(q.S,Qi.mul(q.parent.W,q.T));need(Qi.rank(W)==q.parent.rank&&Qi.equal(Qi.mul(k,Qi.conj(q.S)),Qi.mul(q.S,epsilon)),"transported pseudoreality and intrinsic line rank covariance");return new Frame(q,W,k);}
}
