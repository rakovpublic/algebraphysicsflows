package mathematics.jordan;
import mathematics.numbers.*;
import mathematics.representation.Echelon;
import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Endomorphism contracts on the source flag, NOT a postulated SM algebra.
 * The natural quaternion SUBALGEBRA is independent of the phase of a local
 * determinant trivialization; a particular quaternionic ANTILINEAR MAP is not. */
public final class Session112SourceAlgebra {
 private Session112SourceAlgebra(){}
 public enum Contract { ALL_GRADED_COMPLEX_ENDOMORPHISMS, WEAK_QUATERNION_SUBALGEBRA_CANDIDATE }
 public static final class Request implements java.io.Serializable {
  public final Session112SourceFlag.Flag flag;public final Contract contract;
  public Request(Session112SourceFlag.Flag f,Contract c){need(f!=null&&f.valid()&&c!=null,"actual source flag and declared endomorphism contract");flag=f;contract=c;}
  public boolean valid(){return flag.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int realDimension,realCentreDimension;
  public final String determinantStatus="Abstract det(E) and metric-induced determinant-line-twisted pseudoreality; no canonical unit epsilon section. Quaternion commutant/subalgebra is phase-independent.";
  public final String physicalSelection="UNDERDETERMINED: neither contract is adopted as the unique physical finite algebra; no independent extra C or full32-state bimodule follows";
  private final List<RationalComplex[][]> basis,centre;private final RationalComplex[][] metric,epsilon,j;
  private final List<mathematics.linear.RationalVector> products,stars;
  private Result(Request q){parents=q;RationalComplex[][] frame=Session112SourceFlag.join(q.flag.complement(),q.flag.intersection());metric=Qi.mul(Qi.adjoint(frame),frame);epsilon=new RationalComplex[][]{{Qi.ZERO,Qi.ONE},{Qi.ONE.negate(),Qi.ZERO}};RationalComplex[][] g=Qi.zero(2,2);for(int a=0;a<2;a++)for(int b=0;b<2;b++)g[a][b]=metric[a][b];j=Qi.mul(Session107Effective.inverse(g),epsilon);
   List<RationalComplex[][]> bs=new ArrayList<>();
   if(q.contract==Contract.ALL_GRADED_COMPLEX_ENDOMORPHISMS){for(int a=0;a<5;a++)for(int b=0;b<5;b++)if((a<2)==(b<2))for(RationalComplex z:Arrays.asList(Qi.ONE,Qi.I)){RationalComplex[][] m=Qi.zero(5,5);m[a][b]=z;bs.add(m);}}
   else { // Solve a j=j conjugate(a) over R, retaining the actual source metric.
    List<RationalComplex[][]> units=new ArrayList<>();List<mathematics.numbers.Rational[]> rows=new ArrayList<>();for(int a=0;a<2;a++)for(int b=0;b<2;b++)for(RationalComplex z:Arrays.asList(Qi.ONE,Qi.I)){RationalComplex[][] m=Qi.zero(2,2);m[a][b]=z;units.add(m);}mathematics.numbers.Rational[][] eq=Session106Geometry.zeros(8,8);for(int t=0;t<8;t++){Rational[] v=Qi.flattenRealified(Qi.sub(Qi.mul(units.get(t),j),Qi.mul(j,Qi.conj(units.get(t)))));for(int a=0;a<8;a++)eq[a][t]=v[a];}
    for(mathematics.linear.RationalVector v:new mathematics.linear.RationalMatrix(eq).nullspace()){RationalComplex[][] a=Session111SourceInteraction.linear(units,v),m=Qi.zero(5,5);for(int x=0;x<2;x++)for(int y=0;y<2;y++)m[x][y]=a[x][y];bs.add(m);}for(int a=2;a<5;a++)for(int b=2;b<5;b++)for(RationalComplex z:Arrays.asList(Qi.ONE,Qi.I)){RationalComplex[][] m=Qi.zero(5,5);m[a][b]=z;bs.add(m);}
   }
   basis=Session107Operator.copy(bs);realDimension=bs.size();Echelon span=new Echelon(50);for(RationalComplex[][] b:bs)need(span.add(Qi.flattenRealified(b)),"independent actual source algebra basis");need(span.coordinates(Qi.flattenRealified(Qi.identity(5)))!=null,"actual unit, not a dimension label");List<mathematics.linear.RationalVector> ps=new ArrayList<>(),ss=new ArrayList<>();List<Rational[]> centralRows=new ArrayList<>();
   for(RationalComplex[][] a:bs){Rational[] st=span.coordinates(Qi.flattenRealified(Session107Operator.hermitianReverse(metric,a)));need(st!=null,"source metric star closure");ss.add(new mathematics.linear.RationalVector(st));for(RationalComplex[][] b:bs){Rational[] c=span.coordinates(Qi.flattenRealified(Qi.mul(a,b)));need(c!=null,"complete multiplication closure");ps.add(new mathematics.linear.RationalVector(c));}}
   for(RationalComplex[][] b:bs){List<Rational[]> comm=new ArrayList<>();for(RationalComplex[][] a:bs)comm.add(Qi.flattenRealified(Qi.commutator(a,b)));for(int k=0;k<50;k++){Rational[] row=new Rational[realDimension];for(int t=0;t<realDimension;t++)row[t]=comm.get(t)[k];centralRows.add(row);}}
   List<RationalComplex[][]> ce=new ArrayList<>();for(Rational[] x:RationalEchelon.nullspace(centralRows,realDimension))ce.add(Session111SourceInteraction.linear(bs,new mathematics.linear.RationalVector(x)));centre=Session107Operator.copy(ce);realCentreDimension=ce.size();products=Collections.unmodifiableList(ps);stars=Collections.unmodifiableList(ss);
  }
  public boolean valid(){return parents.valid();}public List<RationalComplex[][]> basis(){return Session107Operator.copy(basis);}public List<RationalComplex[][]> centre(){return Session107Operator.copy(centre);}public RationalComplex[][] metric(){return Qi.copy(metric);}public RationalComplex[][] epsilon(){return Qi.copy(epsilon);}public RationalComplex[][] localPseudoreality(){return Qi.copy(j);}public List<mathematics.linear.RationalVector> products(){return products;}public List<mathematics.linear.RationalVector> stars(){return stars;}
  /** Coordinate antireal structure for a nonzero, supplied orientation/section
   * coefficient on the actual det(E) line. Does not choose such a section. */
  public RationalComplex[][] localPseudoreality(RationalComplex section){
   need(section!=null&&!Qi.isZero(section),"nonzero supplied determinant-line section");
   return Qi.scale(j,section);
  }
  /** Tests the real quaternion commutant in the same E coordinates. */
  public boolean commutesWithLocalPseudoreality(RationalComplex[][] x,RationalComplex section){
   Session107TensorLaws.shape(x,j.length,j.length);
   RationalComplex[][] k=localPseudoreality(section);
   return Qi.equal(Qi.mul(x,k),Qi.mul(k,Qi.conj(x)));
  }
  /** Actual associative defining action. The natural dual is a RIGHT action. */
  public RationalComplex[][] left(RationalComplex[][] a,RationalComplex[][] x){return Qi.mul(a,x);}
  public RationalComplex[][] right(RationalComplex[][] x,RationalComplex[][] b){return Qi.mul(x,b);}
 }
 /** A coordinate representative of the canonical alternating tensor E x E -> det(E).
  * The line itself, not a unit section, is part of this result. */
 public static final class DeterminantLine implements java.io.Serializable {
  public final Session112SourceFlag.Flag parent;public final int rank=1;
  private DeterminantLine(Session112SourceFlag.Flag f){parent=f;}
  public boolean valid(){return parent.valid();}
  public RationalComplex wedge(RationalComplex[] x,RationalComplex[] y){need(x!=null&&y!=null&&x.length==2&&y.length==2,"two actual E-coordinate vectors; output is det(E)-valued");for(RationalComplex z:x)need(z!=null,"exact scalar");for(RationalComplex z:y)need(z!=null,"exact scalar");return x[0].multiply(y[1]).subtract(x[1].multiply(y[0]));}
 }
 public static DeterminantLine determinantLine(Session112SourceFlag.Flag f){need(f!=null&&f.valid(),"actual flag determinant-line parent");return new DeterminantLine(f);}
 public static final class ArrowRequest implements java.io.Serializable {
  public final Result from,to;
  public ArrowRequest(Result a,Result b){need(a!=null&&b!=null&&a.valid()&&b.valid(),"actual source-algebra endpoints");need(a.parents.contract==b.parents.contract,"same declared source-algebra contract");need(b.parents.flag.previous==a.parents.flag&&b.parents.flag.sourceArrow!=null,"actual preceding-parent source flag arrow; not equal matrices");from=a;to=b;}
  public boolean valid(){return from.valid()&&to.valid();}
 }
 public static final class Arrow implements java.io.Serializable {
  public final ArrowRequest parents;public final DeterminantLine sourceLine,targetLine;public final LineTensors sourceTensors,targetTensors;
  private final RationalComplex[][] map,inverse;private final List<mathematics.linear.RationalVector> coordinates;
  public final RationalComplex determinantCharacter;
  private Arrow(ArrowRequest q){parents=q;Session112SourceFlag.Flag a=q.from.parents.flag,b=q.to.parents.flag;
   RationalComplex[][] f=Session112SourceFlag.join(a.complement(),a.intersection()),h=Session112SourceFlag.join(b.complement(),b.intersection()),R=Session112SourceFlag.compactCoordinateMap();
   RationalComplex[][] v=Qi.mul(R,Qi.mul(Session107FluctuationMap.realMatrix(b.sourceArrow.incomingVector()),Session107Effective.inverse(R)));
   map=Qi.mul(Session107Effective.inverse(Qi.mul(Qi.adjoint(h),h)),Qi.mul(Qi.adjoint(h),Qi.mul(v,f)));inverse=Session107Effective.inverse(map);
   need(Qi.equal(Qi.mul(h,map),Qi.mul(v,f)),"actual ambient source algebra arrow square");
   need(Qi.equal(Qi.mul(Qi.adjoint(map),Qi.mul(q.to.metric,map)),q.from.metric),"source metric isometry with actual endpoints");
   Echelon span=new Echelon(50);for(RationalComplex[][] x:q.to.basis)span.add(Qi.flattenRealified(x));List<mathematics.linear.RationalVector> cs=new ArrayList<>();
   for(RationalComplex[][] x:q.from.basis){RationalComplex[][] y=apply(x);Rational[] c=span.coordinates(Qi.flattenRealified(y));need(c!=null,"source-algebra arrow closure, not target product insertion");cs.add(new mathematics.linear.RationalVector(c));need(Qi.equal(apply(Session107Operator.hermitianReverse(q.from.metric,x)),Session107Operator.hermitianReverse(q.to.metric,y)),"actual source star arrow law");}
   coordinates=Collections.unmodifiableList(cs);RationalComplex[][] u=Qi.zero(2,2);for(int i=0;i<2;i++)for(int j=0;j<2;j++)u[i][j]=map[i][j];
   for(int i=0;i<5;i++)for(int j=0;j<5;j++)if((i<2)!=(j<2))need(Qi.isZero(map[i][j]),"actual E/N grading arrow");
   determinantCharacter=Session88Clifford.det(u);determinantTransform(u);sourceLine=determinantLine(a);targetLine=determinantLine(b);sourceTensors=lines(a);targetTensors=lines(b);
   for(Piece piece:Piece.values()){RationalComplex[][] block=pieceMap(piece);int r=block.length;RationalComplex det=Session88Clifford.det(block);for(int k=0;k<=r;k++)need(Qi.equal(Qi.mul(Qi.transpose(exterior(block,k)),Qi.mul(sourceTensors.pairing(piece,k),exterior(block,r-k))),Qi.scale(sourceTensors.pairing(piece,k),det)),"actual all-degree det(E)/det(N)/volume duality arrow law");}
   need(Qi.equal(Qi.mul(q.to.localPseudoreality(),Qi.conj(u)),Qi.scale(Qi.mul(u,q.from.localPseudoreality()),determinantCharacter.conjugate())),"metric-raised alternating tensor determinant character; no invariant chosen epsilon section");
  }
  public boolean valid(){return parents.valid();}public RationalComplex[][] map(){return Qi.copy(map);}public RationalComplex[][] inverse(){return Qi.copy(inverse);}public List<mathematics.linear.RationalVector> coordinates(){return coordinates;}
  public RationalComplex[][] apply(RationalComplex[][] x){Session107TensorLaws.shape(x,5,5);return Qi.mul(map,Qi.mul(x,inverse));}
  public RationalComplex[][] pieceMap(Piece p){return part(map,p);}
  /** Unique target section coefficient making the actual E-arrow intertwine
   * the two conjugate-linear local operators. This is not a new marking. */
  public RationalComplex intertwiningWeakSection(RationalComplex sourceSection){
   RationalComplex[][] before=parents.from.localPseudoreality(sourceSection),u=pieceMap(Piece.E);
   RationalComplex targetSection=sourceSection.divide(determinantCharacter.conjugate());
   RationalComplex[][] after=parents.to.localPseudoreality(targetSection);
   need(Qi.equal(Qi.mul(after,Qi.conj(u)),Qi.mul(u,before)),"same-source determinant-twisted pseudoreality square");
   return targetSection;
  }
  public LineValue transfer(LineValue x){need(x!=null&&x.parent==sourceTensors,"actual source determinant/conjugate line parent");RationalComplex d=Session88Clifford.det(pieceMap(x.piece));return new LineValue(targetTensors,x.piece,x.conjugated,x.value.multiply(x.conjugated?d.conjugate():d));}
 }
 public static Arrow arrow(ArrowRequest q){need(q!=null&&q.valid(),"actual algebra arrow request");return new Arrow(q);}
 /** Matrix laws are universal: Ad(g2)Ad(g1)=Ad(g2g1), with actual middle parent. */
 public static RationalComplex[][] compose(Arrow first,Arrow second){need(first!=null&&second!=null&&first.valid()&&second.valid()&&first.parents.to==second.parents.from,"actual shared algebra arrow middle parent");return Qi.mul(second.map,first.map);}
 public enum Piece { E, N, VOLUME }
 static int rank(Piece p){need(p!=null,"declared actual source summand");return p==Piece.E?2:p==Piece.N?3:5;}
 static RationalComplex[][] part(RationalComplex[][] m,Piece p){int n=rank(p),off=p==Piece.N?2:0;RationalComplex[][] b=Qi.zero(n,n);for(int i=0;i<n;i++)for(int j=0;j<n;j++)b[i][j]=m[off+i][off+j];return b;}
 static List<Integer> masks(int n,int k){need(k>=0&&k<=n,"exterior degree within actual rank");List<Integer> ms=new ArrayList<>();for(int a=0;a<(1<<n);a++)if(Integer.bitCount(a)==k)ms.add(a);return ms;}
 /** Exterior functor of the EXISTING source map, not the nonassociative dLambda. */
 public static RationalComplex[][] exterior(RationalComplex[][] u,int k){need(u!=null&&u.length>0&&u.length<=5,"source E/N/volume exterior map");Session107TensorLaws.shape(u,u.length,u.length);List<Integer> ms=masks(u.length,k);if(k==0)return Qi.identity(1);RationalComplex[][] out=Qi.zero(ms.size(),ms.size());for(int i=0;i<ms.size();i++)for(int j=0;j<ms.size();j++){RationalComplex[][] b=Qi.zero(k,k);int x=0;for(int a=0;a<u.length;a++)if((ms.get(i)&(1<<a))!=0){int y=0;for(int c=0;c<u.length;c++)if((ms.get(j)&(1<<c))!=0)b[x][y++]=u[a][c];x++;}out[i][j]=Session88Clifford.det(b);}return out;}
 public static final class LineValue implements java.io.Serializable {
  public final LineTensors parent;public final Piece piece;public final boolean conjugated;private final RationalComplex value;
  private LineValue(LineTensors p,Piece s,boolean c,RationalComplex v){parent=p;piece=s;conjugated=c;value=v;}
  public RationalComplex coefficient(){return value;}
 }
 /** Perfect line-valued dualities for E,N,E+N in the actual ordered frame.
  * No determinant line is identified with C as a source-natural trivialization. */
 public static final class LineTensors implements java.io.Serializable {
  public final Session112SourceFlag.Flag parent;private final RationalComplex[][] metric;
  private LineTensors(Session112SourceFlag.Flag f){parent=f;RationalComplex[][] b=Session112SourceFlag.join(f.complement(),f.intersection());metric=Qi.mul(Qi.adjoint(b),b);}
  public boolean valid(){return parent.valid();}public RationalComplex[][] metric(Piece p){return part(metric,p);}
  public RationalComplex[][] pairing(Piece p,int k){int r=rank(p);List<Integer> a=masks(r,k),b=masks(r,r-k);RationalComplex[][] out=Qi.zero(a.size(),b.size());for(int i=0;i<a.size();i++)for(int j=0;j<b.size();j++)if((a.get(i)&b.get(j))==0){int inversions=0;for(int x=0;x<r;x++)if((a.get(i)&(1<<x))!=0)for(int y=0;y<x;y++)if((b.get(j)&(1<<y))!=0)inversions++;out[i][j]=Qi.of((inversions%2==0)?1:-1,0);}return out;}
  public LineValue wedge(Piece p,int k,RationalComplex[] x,RationalComplex[] y){RationalComplex[][] b=pairing(p,k);need(x!=null&&y!=null&&x.length==b.length&&y.length==b[0].length,"actual complementary exterior coordinates");for(RationalComplex z:x)need(z!=null,"exact scalar");for(RationalComplex z:y)need(z!=null,"exact scalar");RationalComplex v=Qi.ZERO;for(int i=0;i<x.length;i++)for(int j=0;j<y.length;j++)v=v.add(x[i].multiply(b[i][j]).multiply(y[j]));return new LineValue(this,p,false,v);}
  public LineValue conjugate(LineValue x){need(x!=null&&x.parent==this,"actual determinant line before conjugation");return new LineValue(this,x.piece,!x.conjugated,x.value.conjugate());}
  public LineValue volume(LineValue e,LineValue n){need(e!=null&&n!=null&&e.parent==this&&n.parent==this&&e.piece==Piece.E&&n.piece==Piece.N&&e.conjugated==n.conjugated,"same actual det(E),det(N) or conjugate lines in E-before-N order");return new LineValue(this,Piece.VOLUME,e.conjugated,e.value.multiply(n.value));}
 }
 private static final Map<Session112SourceFlag.Flag,LineTensors> LINES=new IdentityHashMap<>();
 public static synchronized LineTensors lines(Session112SourceFlag.Flag f){need(f!=null&&f.valid(),"actual source flag for line tensors");return LINES.computeIfAbsent(f,LineTensors::new);}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual source endomorphism request");return new Result(q);}
 /** U^t epsilon U=det(U)epsilon, for arbitrary GL2, not an SU2 assertion. */
 public static RationalComplex[][] determinantTransform(RationalComplex[][] u){Session107TensorLaws.shape(u,2,2);RationalComplex d=Session88Clifford.det(u);need(!Qi.isZero(d),"invertible actual determinant-line frame");RationalComplex[][] ep={{Qi.ZERO,Qi.ONE},{Qi.ONE.negate(),Qi.ZERO}},out=Qi.mul(Qi.transpose(u),Qi.mul(ep,u));need(Qi.equal(out,Qi.scale(ep,d)),"determinant character, not epsilon invariance");return out;}
 /** For dLambda on Lambda^2 W, dLambda(I)=2I; hence not a unital associative
  * algebra homomorphism. This is a defect of that claimed functor only. */
 public static RationalComplex[][] exteriorDifferentialUnitDefect(){return Qi.scale(Qi.identity(10),Qi.of(2,0));}
}
