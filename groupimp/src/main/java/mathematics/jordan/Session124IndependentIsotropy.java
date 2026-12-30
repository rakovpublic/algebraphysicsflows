package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Invariant complex-linear blocks under independently acting raw-ray Lie algebras at isolated objects. */
public final class Session124IndependentIsotropy {
 private Session124IndependentIsotropy(){}
 public static final class Request implements Serializable {
  public final Session124SourceDiagram.Result diagram;
  public final Session124ConfigurationJets.Result first,second;
  public Request(Session124SourceDiagram.Result diagram,Session124ConfigurationJets.Result first,Session124ConfigurationJets.Result second){
   this.diagram=diagram;this.first=first;this.second=second;
   need(valid(),"different nonzero quotient objects, isolated in the supplied actual quotient diagram");
  }
  public boolean valid(){return diagram!=null&&diagram.valid()&&diagram.parents.mode==Session124SourceDiagram.Mode.ORBIT_QUOTIENT
   &&first!=null&&second!=null&&first!=second&&isolated(first)&&isolated(second);}
  private boolean isolated(Session124ConfigurationJets.Result o){
   if(o.orbitQuotientDimension==0||!diagram.parents.objects.contains(o))return false;
   for(Session124ConfigurationJets.Arrow a:diagram.parents.arrows)
    if(a.parents.from!=a.parents.to&&(a.parents.from==o||a.parents.to==o))return false;
   return true;
  }
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int firstFixed,secondFixed,firstCommutant,secondCommutant,firstHermitian,secondHermitian,firstToSecond,secondToFirst;
  private final RationalComplex[][] forward,reverse;
  public final String scope="INDEPENDENT_OBJECT_ISOTROPY; NO_PHYSICAL_KINETIC_OR_GAUGE_LAW";
  private Result(Request p){
   parents=p;int m=p.first.orbitQuotientDimension,n=p.second.orbitQuotientDimension;
   List<RationalComplex[][]> X=actions(p.first),Y=actions(p.second);
   firstFixed=fixed(X,m);secondFixed=fixed(Y,n);
   firstCommutant=dimension(X,X,m,m,0);secondCommutant=dimension(Y,Y,n,n,0);
   firstHermitian=dimension(X,X,m,m,1);secondHermitian=dimension(Y,Y,n,n,1);
   forward=blocks(X,Y,m,n,2);reverse=blocks(Y,X,n,m,2);
   firstToSecond=forward[0].length;secondToFirst=reverse[0].length;
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] firstToSecondBasis(){return Qi.copy(forward);}
  public RationalComplex[][] secondToFirstBasis(){return Qi.copy(reverse);}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual isolated quotient objects");return new Result(p);}
 private static List<RationalComplex[][]> actions(Session124ConfigurationJets.Result o){
  List<RationalComplex[][]> out=new ArrayList<>();for(int i=0;i<o.tangent.source.parents.rayDimension;i++)out.add(o.quotientAction(i));return out;
 }
 private static int fixed(List<RationalComplex[][]> g,int d){
  RationalComplex[][] a=Qi.zero(g.size()*d,d);int r=0;
  for(RationalComplex[][] x:g)for(RationalComplex[] row:x)a[r++]=row.clone();
  return g.isEmpty()?d:d-Qi.rank(a);
 }
 private static int dimension(List<RationalComplex[][]> X,List<RationalComplex[][]> Y,int m,int n,int mode){return blocks(X,Y,m,n,mode)[0].length;}
 /** Row-major entry basis. Mode 1 first solves complex-linear equations for all sesquilinear matrices;
  * the adjoint involution then gives real Hermitian dimension equal to complex solution dimension. */
 private static RationalComplex[][] blocks(List<RationalComplex[][]> X,List<RationalComplex[][]> Y,int m,int n,int mode){
  int width=m*n,count=mode==2?X.size()+Y.size():X.size();
  if(count==0)return Qi.identity(width);
  RationalComplex[][] eq=Qi.zero(width*count,width);
  for(int c=0;c<width;c++){
   RationalComplex[][] E=Qi.zero(n,m);E[c/m][c%m]=Qi.ONE;
   List<RationalComplex[][]> residuals=new ArrayList<>();
   if(mode==2){for(RationalComplex[][] x:X)residuals.add(Qi.mul(E,x));for(RationalComplex[][] y:Y)residuals.add(Qi.mul(y,E));}
   else for(RationalComplex[][] x:X){
    RationalComplex[][] lhs=Qi.mul(mode==0?x:Qi.adjoint(x),E),rhs=Qi.mul(E,x);
    residuals.add(Qi.add(lhs,mode==0?Qi.scale(rhs,Qi.of(-1,0)):rhs));
   }
   int row=0;for(RationalComplex[][] A:residuals)for(RationalComplex[] r:A)for(RationalComplex a:r)eq[row++][c]=a;
  }
  return Qi.columns(Qi.kernel(eq),width);
 }
}
