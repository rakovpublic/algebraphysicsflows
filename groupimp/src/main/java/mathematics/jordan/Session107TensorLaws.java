package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.util.*;
import static mathematics.jordan.TannakianCategoryObject.*;

/** Fixed-law reconstruction after forgetting the inherited abelian action.
 * Uses existing actual-action Hom and exact rational elimination. No charge input. */
public final class Session107TensorLaws {
 private Session107TensorLaws(){}
 static void need(boolean b,String s){if(!b)throw MathFailure.invalid("S107 tensor laws: "+s);}
 public enum Origin { SUPPLIED_COEFFICIENT_SECTION, RECONSTRUCTION_ON_OLD_NEUTRAL_SUPPORT }
 public static final class Request implements java.io.Serializable {
  public final Session106Generated.Result generated;public final Session106Scalar.Result scalar;public final Session106Couplings.Result couplings;public final Origin origin;public final Session106Descent.Vertex vertex;
  private final List<RationalComplex[][]> values;private final RationalComplex[][] majorana;
  /** Values in derived Yu,Yd,Yn,Ye order, canonical doublet-first bilinear convention. */
  public Request(Session106Generated.Result g,Session106Scalar.Result s,Session106Couplings.Result c,List<RationalComplex[][]> ys,RationalComplex[][] m,Origin o){this(g,s,c,ys,m,o,null);}
  public Request(Session106Descent.Vertex v,List<RationalComplex[][]> ys,RationalComplex[][] m,Origin o){this(v==null?null:v.generated,v==null?null:v.scalar,v==null?null:v.couplings,ys,m,o,v);}
  private Request(Session106Generated.Result g,Session106Scalar.Result s,Session106Couplings.Result c,List<RationalComplex[][]> ys,RationalComplex[][] m,Origin o,Session106Descent.Vertex v){
   need(g!=null&&s!=null&&c!=null&&g.valid()&&s.valid()&&c.valid(),"actual generated, scalar and tensor parents");
   need(g.parents.comparison.parents.family==s.parent.parent,"matching actual generated/scalar parents");
   need(c.parents.scalars==s.parent&&(v==null?c.parents.family==g.common:v.generated==g&&v.scalar==s&&v.couplings==c&&c.parents.family==v.common),"matching actual evaluated generated-family parent");vertex=v;
   need(g.common.dimension==3&&ys!=null&&ys.size()==4&&o!=null,"three-family four-coefficient domain");generated=g;scalar=s;couplings=c;origin=o;
   values=new ArrayList<>();for(RationalComplex[][] y:ys){shape(y,3,3);values.add(Qi.copy(y));}if(m!=null){shape(m,3,3);need(Qi.equal(m,Qi.transpose(m)),"symmetric declared supported Majorana tensor");majorana=Qi.copy(m);}else majorana=null;
  }
  public List<RationalComplex[][]> coefficients(){List<RationalComplex[][]> a=new ArrayList<>();for(RationalComplex[][] y:values)a.add(Qi.copy(y));return a;}
  public RationalComplex[][] majorana(){return majorana==null?null:Qi.copy(majorana);}public boolean valid(){return generated.valid()&&scalar.valid()&&couplings.valid();}
 }
 static void shape(RationalComplex[][] a,int r,int c){need(a!=null&&a.length==r,"matrix rows");for(RationalComplex[] row:a){need(row!=null&&row.length==c,"matrix columns");for(RationalComplex z:row)need(z!=null,"matrix entries");}}
 public static final class Isotypic implements java.io.Serializable {
  public final ActualAction simple;public final List<Integer> blocks;public final int multiplicity;private final List<RationalComplex[][][]> comparisons;
  private Isotypic(ActualAction a,List<Integer> b,int n,List<ActualAction> restricted){simple=a;blocks=Collections.unmodifiableList(new ArrayList<>(b));multiplicity=n;comparisons=new ArrayList<>();for(int i:b)comparisons.add(Session106Couplings.cp(a.hom(restricted.get(i)).basis().get(0)));}
  public List<RationalComplex[][][]> comparisons(){List<RationalComplex[][][]> a=new ArrayList<>();for(RationalComplex[][][] x:comparisons)a.add(Session106Couplings.cp(x));return a;}
 }
 public static final class BasisElement implements java.io.Serializable {
  public final int factor;public final String coordinate;private final RationalComplex[][] value;
  private BasisElement(int f,String c,RationalComplex[][] v){factor=f;coordinate=c;value=Qi.copy(v);}public RationalComplex[][] matrix(){return Qi.copy(value);}
 }
 public static final class Ambient implements java.io.Serializable {
  public final Session106Generated.Result generated;public final List<Isotypic> isotypics;public final List<ActualAction> restrictedBlocks;public final List<BasisElement> basis;public final int dimension;
  private Ambient(Session106Generated.Result g,List<Isotypic> a,List<ActualAction> r,List<BasisElement> b){generated=g;isotypics=Collections.unmodifiableList(a);restrictedBlocks=Collections.unmodifiableList(r);basis=Collections.unmodifiableList(b);dimension=b.size();}
 }
 static ActualAction forget(ActualAction a,int ss){return new ActualAction(a.identity,a.algebraId,"S107 nonabelian restriction",a.radicands(),a.labels().subList(0,ss),a.matrices().subList(0,ss),a.dimension);}
 /** Every original small block is restricted BEFORE isotypic merging. */
 public static Ambient ambient(Session106Generated.Result g){need(g!=null&&g.valid(),"actual generated module");ExteriorModuleFamily f=g.parents.comparison.parents.family;int ss=f.even.labels().size()-f.gravity.size();need(ss>0,"nonabelian generator tuple");List<ActualAction> rs=new ArrayList<>();for(ExteriorModuleFamily.Block b:f.blocks)rs.add(forget(b.action,ss));List<ActualAction> reps=new ArrayList<>();List<List<Integer>> groups=new ArrayList<>();
  for(int i=0;i<rs.size();i++){ActualAction a=rs.get(i);need(a.hom(a).dimension==1,"absolute irreducibility of actual small block");int found=-1;for(int j=0;j<reps.size();j++)if(a.hom(reps.get(j)).dimension!=0){need(found<0,"distinct absolute isotypics");found=j;}if(found<0){found=reps.size();reps.add(a);groups.add(new ArrayList<>());}groups.get(found).add(i);}
  List<Isotypic> out=new ArrayList<>();for(int i=0;i<reps.size();i++)out.add(new Isotypic(reps.get(i),groups.get(i),g.common.dimension*groups.get(i).size(),rs));
  // Stable factor order by actual simple dimensions: Q, L, conjugate colour, singlet.
  out.sort((a,b)->Integer.compare(typeOrder(a.simple.dimension),typeOrder(b.simple.dimension)));List<BasisElement> basis=new ArrayList<>();for(int i=0;i<out.size();i++)unitaryBasis(i,out.get(i).multiplicity,basis);unitaryBasis(out.size(),1,basis);
  return new Ambient(g,out,rs,basis);
 }
 static int typeOrder(int dimension){return dimension==6?0:dimension==2?1:dimension==3?2:3;}
 static void unitaryBasis(int factor,int n,List<BasisElement> out){for(int i=0;i<n;i++){RationalComplex[][] x=Qi.zero(n,n);x[i][i]=Qi.I;out.add(new BasisElement(factor,"iE("+i+","+i+")",x));}for(int i=0;i<n;i++)for(int j=i+1;j<n;j++){RationalComplex[][] x=Qi.zero(n,n);x[i][j]=Qi.ONE;x[j][i]=Qi.of(-1,0);out.add(new BasisElement(factor,"E("+i+","+j+")-E("+j+","+i+")",x));x=Qi.zero(n,n);x[i][j]=Qi.I;x[j][i]=Qi.I;out.add(new BasisElement(factor,"i(E("+i+","+j+")+E("+j+","+i+"))",x));}}
 public static final class Slots implements java.io.Serializable {
  public final List<Session106Couplings.Tensor> tensors;public final List<Integer> tensorIndices;public final int Q,L,U,D,N,E;
  private Slots(List<Session106Couplings.Tensor> ts,List<Integer> ix,int q,int l,int u,int d,int n,int e){tensors=Collections.unmodifiableList(ts);tensorIndices=Collections.unmodifiableList(ix);Q=q;L=l;U=u;D=d;N=n;E=e;}
  public int[] fieldBlocks(){return new int[]{Q,U,D,L,E,N};}
 }
 /** Tensor endpoints and scalar/conjugate placement, NOT old abelian weights. */
 public static Slots slots(Request q,Ambient a){ExteriorModuleFamily f=q.scalar.parent.parent;need(a.isotypics.size()==4&&a.isotypics.get(0).simple.dimension==6&&a.isotypics.get(1).simple.dimension==2&&a.isotypics.get(2).simple.dimension==3&&a.isotypics.get(3).simple.dimension==1,"calculated 6,2,3,1 absolute types");int Q=a.isotypics.get(0).blocks.get(0),L=a.isotypics.get(1).blocks.get(0);int[] other={-1,-1,-1,-1},indices={-1,-1,-1,-1};List<Session106Couplings.Tensor> ts=new ArrayList<>(Arrays.asList(null,null,null,null));
  for(int ix=0;ix<q.couplings.tensors.size();ix++){Session106Couplings.Tensor t=q.couplings.tensors.get(ix);if(!q.scalar.survivingChannels.contains(t.gaugeParent))continue;int first=f.blocks.indexOf(t.gaugeParent.first),second=f.blocks.indexOf(t.gaugeParent.second),p=q.scalar.parent.scalarPieces.indexOf(t.gaugeParent.scalar);need(p==2||p==3,"actual weak scalar or its conjugate");int doublet=first==Q||first==L?first:second;need(doublet==Q||doublet==L,"tensor must contain derived doublet slot");int pos=(doublet==Q?0:2)+(p==2?0:1);need(ts.get(pos)==null,"one actual gauge tensor per supported channel");need(!Session94Field.fromRadicands(q.couplings.parents.family.parents.radicands()).isZeroM(t.gauge()),"nonzero actual gauge tensor");other[pos]=first==doublet?second:first;indices[pos]=ix;ts.set(pos,t);}
  for(int i:other)need(i>=0,"four derived tensor slots");need(other[0]!=other[1]&&other[2]!=other[3],"opposite scalar channels have distinct slots");need(a.isotypics.get(2).blocks.contains(other[0])&&a.isotypics.get(2).blocks.contains(other[1])&&a.isotypics.get(3).blocks.contains(other[2])&&a.isotypics.get(3).blocks.contains(other[3]),"actual mixed isotypic endpoints");
  return new Slots(ts,Arrays.asList(indices[0],indices[1],indices[2],indices[3]),Q,L,other[0],other[1],other[2],other[3]);
 }
 /** Real variables already parametrize anti-Hermitian matrices. Rows are Re then Im
  * of each row-major 3x6 law; optional 6x6 symmetric-support law follows. */
 public static RationalMatrix equations(Request q,Ambient a){need(a.dimension==91,"calculated ambient dimension, not a carrier dimension");List<List<Rational>> columns=new ArrayList<>();for(BasisElement b:a.basis){RationalComplex[][] xQ=Qi.zero(3,3),xL=Qi.zero(3,3),xUD=Qi.zero(6,6),xNE=Qi.zero(6,6);Rational h=Rational.ZERO;if(b.factor==0)xQ=b.value;if(b.factor==1)xL=b.value;if(b.factor==2)xUD=b.value;if(b.factor==3)xNE=b.value;if(b.factor==4)h=b.value[0][0].imaginary;
   List<Rational> col=new ArrayList<>();for(int t=0;t<4;t++){RationalComplex[][] B=Qi.zero(3,6);int off=(t%2)*3;for(int i=0;i<3;i++)for(int j=0;j<3;j++)B[i][off+j]=q.values.get(t)[i][j];RationalComplex[][] delta=Qi.add(Qi.mul(Qi.transpose(t<2?xQ:xL),B),Qi.mul(B,t<2?xUD:xNE));delta=Qi.add(delta,Qi.scale(B,new RationalComplex(Rational.ZERO,(t%2==0?h:h.negate()))));for(Rational r:Qi.flattenRealified(delta))col.add(r);}
   if(q.majorana!=null){RationalComplex[][] B=Qi.zero(6,6);for(int i=0;i<3;i++)for(int j=0;j<3;j++)B[i][j]=q.majorana[i][j];for(Rational r:Qi.flattenRealified(Qi.add(Qi.mul(Qi.transpose(xNE),B),Qi.mul(B,xNE))))col.add(r);}columns.add(col);}
  Rational[][] rows=new Rational[columns.get(0).size()][a.dimension];for(int i=0;i<rows.length;i++)for(int j=0;j<a.dimension;j++)rows[i][j]=columns.get(j).get(i);need(rows.length*a.dimension<=32768,"linear coefficient system bound");return new RationalMatrix(rows);
 }
 public static final class Minor implements java.io.Serializable {
  public final List<Integer> rows,columns;public final Rational determinant;
  private Minor(List<Integer> r,List<Integer> c,Rational d){rows=Collections.unmodifiableList(new ArrayList<>(r));columns=Collections.unmodifiableList(new ArrayList<>(c));determinant=d;}
 }
 public static Minor minor(RationalMatrix A){List<Integer> cols=A.pivotColumns();if(cols.isEmpty())return new Minor(Collections.emptyList(),cols,Rational.ONE);Rational[][] chosen=new Rational[A.rows()][cols.size()];for(int i=0;i<A.rows();i++)for(int j=0;j<cols.size();j++)chosen[i][j]=A.get(i,cols.get(j));List<Integer> rows=new RationalMatrix(chosen).transpose().pivotColumns();Rational[][] square=new Rational[cols.size()][cols.size()];for(int i=0;i<rows.size();i++)for(int j=0;j<cols.size();j++)square[i][j]=A.get(rows.get(i),cols.get(j));Rational det=new RationalMatrix(square).determinant();need(det.signum()!=0,"exact minor witness");return new Minor(rows,cols,det);}
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final Ambient ambient;public final Slots slots;public final RationalMatrix system;public final List<RationalVector> kernel;public final Minor minor,diracMinor;public final int rank;public final boolean genericDiracStratum,activeMajorana;
  public final String scope="FIXED_COEFFICIENT_CONNECTED_LIE_STABILIZER; reconstruction, not source selection; quotient torsion NOT_COMPUTED";
  private Result(Request q,Ambient a,Slots s,RationalMatrix A,List<RationalVector> k,Minor m,Minor dm,boolean active){parents=q;ambient=a;slots=s;system=A;kernel=Collections.unmodifiableList(k);minor=m;diracMinor=dm;rank=m.columns.size();activeMajorana=active;genericDiracStratum=dm.columns.size()==88;}
  public boolean valid(){return parents.valid()&&rank+kernel.size()==ambient.dimension;}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual request");return construct(q,ambient(q.generated));}
 public static Result construct(Request q,Ambient a){need(q!=null&&q.valid()&&a!=null&&a.generated==q.generated,"matching actual ambient parent");Slots s=slots(q,a);RationalMatrix A=equations(q,a);List<RationalVector> k=A.nullspace();Minor m=minor(A),dm=m;if(q.majorana!=null){Rational[][] rows=new Rational[144][a.dimension];for(int i=0;i<144;i++)for(int j=0;j<a.dimension;j++)rows[i][j]=A.get(i,j);dm=minor(new RationalMatrix(rows));}boolean active=q.majorana!=null&&!Qi.isZero(q.majorana);return new Result(q,a,s,A,k,m,dm,active);}
 /** Witnesses are independent mathematics inputs, never selected source couplings. */
 public static List<RationalComplex[][]> witnessDirac(){return Arrays.asList(integer(new long[][]{{1,0,0},{0,2,0},{0,0,3}}),integer(new long[][]{{1,1,0},{0,2,1},{1,0,3}}),integer(new long[][]{{2,0,0},{0,3,0},{0,0,5}}),integer(new long[][]{{2,1,0},{0,3,1},{1,0,4}}));}
 public static RationalComplex[][] integer(long[][] a){RationalComplex[][] b=Qi.zero(a.length,a[0].length);for(int i=0;i<a.length;i++)for(int j=0;j<a[0].length;j++)b[i][j]=Qi.of(a[i][j],0);return b;}
 /** Restrict the calculated equations to constant scalar phases, then solve;
  * the seven field weights are not input to the stabilizer. */
 public static RationalMatrix phaseKernel(Result r){Rational[][] embed=new Rational[r.ambient.dimension][7];for(Rational[] row:embed)Arrays.fill(row,Rational.ZERO);for(int b=0;b<r.ambient.basis.size();b++){BasisElement x=r.ambient.basis.get(b);if(!x.coordinate.startsWith("iE"))continue;int i=-1;for(int j=0;j<x.value.length;j++)if(!Qi.isZero(x.value[j][j]))i=j;int f=x.factor==0?0:x.factor==1?3:x.factor==2?(i<3?1:2):x.factor==3?(i<3?5:4):6;embed[b][f]=Rational.ONE;}
  RationalMatrix E=new RationalMatrix(embed);List<RationalVector> k=r.system.multiply(E).nullspace();Rational[][] out=new Rational[7][k.size()];for(int j=0;j<k.size();j++)for(int i=0;i<7;i++)out[i][j]=k.get(j).get(i);return new RationalMatrix(out);
 }
}
