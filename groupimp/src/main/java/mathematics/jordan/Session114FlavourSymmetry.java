package mathematics.jordan;
import java.util.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;
/** Six family frames, four Yukawas, optional Majorana, and ALL positive
 * semidefinite kinetic strata, including zero. Singular kinetic isometries
 * need not be compact/unitary. Supplied spurions, NOT a source coupling image. */
public final class Session114FlavourSymmetry {
 private Session114FlavourSymmetry(){}
 private static final int[][] EDGES={{0,1},{0,2},{3,4},{3,5}};
 static void semidefinite(RationalComplex[][] g){Session107TensorLaws.shape(g,3,3);need(Qi.equal(g,Qi.adjoint(g)),"Hermitian kinetic pairing");RationalComplex[][] a=Qi.copy(g);for(int k=0;k<3;k++){RationalComplex pivot=a[k][k];need(pivot.imaginary.signum()==0&&pivot.real.signum()>=0,"positive semidefinite kinetic pairing");if(pivot.real.signum()==0){for(int i=k+1;i<3;i++)need(Qi.isZero(a[i][k]),"positive semidefinite zero-pivot kinetic row");}else for(int i=k+1;i<3;i++)for(int j=k+1;j<3;j++)a[i][j]=a[i][j].subtract(a[i][k].multiply(a[k][j]).divide(pivot));}}
 public static final class Request implements java.io.Serializable {
  public final Session114SourcePairStandardModel.Certificate parent;
  private final List<RationalComplex[][]> kinetic,yukawa;private final RationalComplex[][] majorana;
  public Request(Session114SourcePairStandardModel.Certificate p,List<RationalComplex[][]> gs,List<RationalComplex[][]> ys,RationalComplex[][] n){need(p!=null&&p.valid()&&gs!=null&&gs.size()==6&&ys!=null&&ys.size()==4,"actual SP1 family parent, six kinetic pairings and four supplied Yukawa maps");for(RationalComplex[][] g:gs)semidefinite(g);for(RationalComplex[][] y:ys)Session107TensorLaws.shape(y,3,3);if(n!=null){Session107TensorLaws.shape(n,3,3);need(Qi.equal(n,Qi.transpose(n)),"symmetric neutral Majorana coefficient");}parent=p;kinetic=Session107Operator.copy(gs);yukawa=Session107Operator.copy(ys);majorana=n==null?null:Qi.copy(n);}
  public boolean valid(){return parent.valid();}public List<RationalComplex[][]> kinetic(){return Session107Operator.copy(kinetic);}public List<RationalComplex[][]> yukawa(){return Session107Operator.copy(yukawa);}public RationalComplex[][] majorana(){return majorana==null?null:Qi.copy(majorana);}
 }
 static void column(Rational[][] e,int offset,int k,RationalComplex[][] z){for(int i=0;i<3;i++)for(int j=0;j<3;j++){e[offset+2*(3*i+j)][k]=z[i][j].real;e[offset+2*(3*i+j)+1][k]=z[i][j].imaginary;}}
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int lieDimension;
  public final String scope="EXACT_ALL_PSD_KINETIC_YUKAWA_MAJORANA_ISOTROPY_AT_SUPPLIED_SAME_FAMILY_CARRIERS; singular kinetic group may be noncompact; NO_FAMILY_GAUGING_OR_SOURCE_COUPLING_IMAGE";
  private final RationalMatrix equations;private final List<RationalVector> kernel;private final List<RationalComplex[][]> bases;
  private Result(Request q){parents=q;List<RationalComplex[][]> bs=new ArrayList<>();for(int i=0;i<3;i++)for(int j=0;j<3;j++){RationalComplex[][] a=Qi.zero(3,3),b=Qi.zero(3,3);a[i][j]=Qi.ONE;b[i][j]=Qi.I;bs.add(a);bs.add(b);}bases=Session107Operator.copy(bs);int rows=q.majorana==null?180:198;Rational[][] eq=Session106Geometry.zeros(rows,108);
   for(int k=0;k<108;k++){int f=k/18;RationalComplex[][] x=bases.get(k%18),g=q.kinetic.get(f);column(eq,18*f,k,Qi.add(Qi.mul(Qi.adjoint(x),g),Qi.mul(g,x)));for(int e=0;e<4;e++){RationalComplex[][] z=Qi.zero(3,3),y=q.yukawa.get(e);if(f==EDGES[e][0])z=Qi.add(z,Qi.mul(Qi.transpose(x),y));if(f==EDGES[e][1])z=Qi.add(z,Qi.mul(y,x));column(eq,108+18*e,k,z);}if(q.majorana!=null&&f==5)column(eq,180,k,Qi.add(Qi.mul(Qi.transpose(x),q.majorana),Qi.mul(q.majorana,x)));}equations=new RationalMatrix(eq);kernel=Collections.unmodifiableList(equations.nullspace());lieDimension=kernel.size();
  }
  public boolean valid(){return parents.valid();}public RationalMatrix equations(){return equations;}public List<RationalVector> directions(){return kernel;}public List<RationalComplex[][]> ambientLieBases(){return Session107Operator.copy(bases);}
  public List<RationalComplex[][]> generator(RationalVector c){need(c!=null&&c.dimension()==108,"six factored complex3 by3 Lie blocks");List<RationalComplex[][]> out=new ArrayList<>();for(int f=0;f<6;f++){RationalComplex[][] x=Qi.zero(3,3);for(int j=0;j<18;j++)x=Qi.add(x,Qi.scale(bases.get(j),c.get(18*f+j)));out.add(x);}return Session107Operator.copy(out);}
  /** Full finite-group equations, not just the identity-component Lie algebra.
   * Invertibility is indispensable when any kinetic pairing is singular. */
  public boolean preserves(List<RationalComplex[][]> us){need(us!=null&&us.size()==6,"six actual family frame maps");for(int f=0;f<6;f++){RationalComplex[][] u=us.get(f);Session107TensorLaws.shape(u,3,3);if(Qi.rank(u)!=3||!Qi.equal(Qi.mul(Qi.adjoint(u),Qi.mul(parents.kinetic.get(f),u)),parents.kinetic.get(f)))return false;}for(int e=0;e<4;e++)if(!Qi.equal(Qi.mul(Qi.transpose(us.get(EDGES[e][0])),Qi.mul(parents.yukawa.get(e),us.get(EDGES[e][1]))),parents.yukawa.get(e)))return false;return parents.majorana==null||Qi.equal(Qi.mul(Qi.transpose(us.get(5)),Qi.mul(parents.majorana,us.get(5))),parents.majorana);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual simultaneous flavour-spurion request");return new Result(q);}
}
