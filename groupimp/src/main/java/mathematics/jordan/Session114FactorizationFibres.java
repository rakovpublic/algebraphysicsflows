package mathematics.jordan;
import java.util.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.representation.Echelon;
import static mathematics.jordan.Session107TensorLaws.need;
/** Complete rank-stratum/irreducible-component classification of the LABELLED
 * real factorization fibre XY^t=T. Individual columns need not be admitted.
 * Missing labelled columns in the sparse point representation are exactly zero. */
public final class Session114FactorizationFibres {
 private Session114FactorizationFibres(){}
 public static final class Request implements java.io.Serializable {
  public final Session114VectorSumGeometry.Result geometry; public final int copies;
  private final RationalMatrix target;
  public Request(Session114VectorSumGeometry.Result g,RationalMatrix t,int m){need(g!=null&&g.valid()&&m>=0,"actual geometry and supplied nonnegative copy count");need(g.admittedFactor(t),"target in the matched admitted vector-sum image");need(t.rank()<=m,"factorization fibre is nonempty iff rank target <= copies");geometry=g;target=t;copies=m;}
  public boolean valid(){return geometry.valid();} public RationalMatrix target(){return target;}
 }
 public static final class Stratum implements java.io.Serializable {
  public final int xRank,yRank; public final long dimension;
  private Stratum(int a,int b,int r,int m){xRank=a;yRank=b;dimension=(long)(a-r)*(10-a)+(long)(b-r)*(12-b)+(long)m*(a+b)-(long)a*b;}
 }
 public static final class Point implements java.io.Serializable {
  public final Result parent; public final int xRank,yRank;
  private final Map<Integer,RationalVector> x,y;
  private Point(Result p,Map<Integer,RationalVector> xx,Map<Integer,RationalVector> yy){parent=p;x=checked(xx,p.parents.copies,10);y=checked(yy,p.parents.copies,12);Echelon ex=new Echelon(10),ey=new Echelon(12);for(RationalVector v:x.values())ex.add(Session107FluctuationMap.values(v));for(RationalVector v:y.values())ey.add(Session107FluctuationMap.values(v));xRank=ex.dimension();yRank=ey.dimension();need(product().equals(p.parents.target),"actual full labelled product equals the fixed T; no per-column admission imposed");}
  public Map<Integer,RationalVector> x(){return x;}public Map<Integer,RationalVector> y(){return y;}
  public RationalMatrix product(){Rational[][] t=Session106Geometry.zeros(10,12);for(Map.Entry<Integer,RationalVector> e:x.entrySet()){RationalVector b=y.get(e.getKey());if(b!=null)for(int i=0;i<10;i++)for(int j=0;j<12;j++)t[i][j]=t[i][j].add(e.getValue().get(i).multiply(b.get(j)));}return new RationalMatrix(t);}
 }
 static Map<Integer,RationalVector> checked(Map<Integer,RationalVector> in,int m,int n){need(in!=null,"explicit sparse labelled columns");Map<Integer,RationalVector> out=new TreeMap<>();for(Map.Entry<Integer,RationalVector> e:in.entrySet()){need(e.getKey()!=null&&e.getKey()>=0&&e.getKey()<m&&e.getValue()!=null&&e.getValue().dimension()==n,"actual copy label and factor-vector domain");out.put(e.getKey(),new RationalVector(Session107FluctuationMap.values(e.getValue())));}return Collections.unmodifiableMap(out);}
 static RationalMatrix complete(List<RationalVector> first,int n){Echelon e=new Echelon(n);List<RationalVector> cols=new ArrayList<>();for(RationalVector v:first){need(e.add(Session107FluctuationMap.values(v)),"independent rank-factor columns");cols.add(v);}for(int i=0;i<n;i++)if(e.add(Echelon.unit(n,i)))cols.add(new RationalVector(Echelon.unit(n,i)));return Session111SourceReduction.mat(cols,n);}
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int targetRank;public final List<Stratum> components;
  public final String scope="ALL_LABELLED_REAL_VECTOR_FACTORIZATION_FIBRE_COMPONENTS_AT_FIXED_ADMITTED_T; no physical copy law, no restriction that individual summands be admitted";
  private final RationalMatrix leftFrame,rightFrame;
  private Result(Request q){parents=q;targetRank=q.target.rank();List<RationalVector> cc=q.target.columnSpace();leftFrame=complete(cc,10);List<RationalVector> rr=new ArrayList<>();if(targetRank>0){RationalMatrix c=Session111SourceReduction.mat(cc,10);rr.addAll(c.pseudoinverse().multiply(q.target).rowVectors());}rightFrame=complete(rr,12);
   List<Stratum> all=new ArrayList<>();for(int a=targetRank;a<=Math.min(10,q.copies);a++)for(int b=targetRank;b<=Math.min(12,q.copies);b++)if((long)a+b<=(long)q.copies+targetRank)all.add(new Stratum(a,b,targetRank,q.copies));List<Stratum> max=new ArrayList<>();for(Stratum s:all){boolean dominated=false;for(Stratum t:all)if(t.xRank>=s.xRank&&t.yRank>=s.yRank&&(t.xRank>s.xRank||t.yRank>s.yRank))dominated=true;if(!dominated)max.add(s);}components=Collections.unmodifiableList(max);
  }
  public boolean valid(){return parents.valid();}
  public boolean feasible(int a,int b){return a>=targetRank&&b>=targetRank&&a<=10&&b<=12&&a<=parents.copies&&b<=parents.copies&&(long)a+b<=(long)parents.copies+targetRank;}
  public Stratum stratum(int a,int b){need(feasible(a,b),"feasible ranks r<=a,b; a+b<=m+r and ambient bounds");return new Stratum(a,b,targetRank,parents.copies);}
  public Point point(Map<Integer,RationalVector> x,Map<Integer,RationalVector> y){return new Point(this,x,y);}
  /** Exact representative of EVERY feasible rank stratum, including zero and
   * nonminimal fibres. Uses at most a+b-r nonzero labels regardless of m. */
  public Point representative(int a,int b){stratum(a,b);Map<Integer,RationalVector> x=new TreeMap<>(),y=new TreeMap<>();for(int i=0;i<targetRank;i++){x.put(i,leftFrame.column(i));y.put(i,rightFrame.column(i));}for(int i=targetRank;i<a;i++)x.put(i,leftFrame.column(i));for(int j=targetRank;j<b;j++)y.put(a+j-targetRank,rightFrame.column(j));return new Point(this,x,y);}
  /** Tangent to the defining multiplication fibre scheme. No claim about
   * a nonreduced scheme is inferred merely from these Jacobian dimensions. */
  public long schemeTangentDimension(Point p){need(p!=null&&p.parent==this,"same actual factorization-fibre parent");return 22L*parents.copies-10L*p.yRank-12L*p.xRank+(long)p.xRank*p.yRank;}
  public long reducedLocalDimension(Point p){need(p!=null&&p.parent==this,"same actual factorization-fibre parent");long dim=-1;for(Stratum c:components)if(inComponent(p,c))dim=Math.max(dim,c.dimension);return dim;}
  public boolean inComponent(Point p,Stratum c){need(p!=null&&p.parent==this&&components.contains(c),"same actual factorization-fibre/component parents");return p.xRank<=c.xRank&&p.yRank<=c.yRank;}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual labelled-fibre request");return new Result(q);}
}
