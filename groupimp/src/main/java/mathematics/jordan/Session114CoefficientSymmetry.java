package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;
/** Exact coefficient isotropy on supplied family C3 with standard positive metric.
 * Frame/global-spurion covariance, NOT gauged-family selection. */
public final class Session114CoefficientSymmetry {
 private Session114CoefficientSymmetry(){}
 public static final class Request implements java.io.Serializable {
  public final Session114SourcePairStandardModel.Certificate parent;
  public Request(Session114SourcePairStandardModel.Certificate p){need(p!=null&&p.valid(),"actual SP1 certificate and its supplied family coefficient");parent=p;}
  public boolean valid(){return parent.valid();}
 }
 static List<RationalComplex[][]> antihermitian(){List<RationalComplex[][]> out=new ArrayList<>();for(int i=0;i<3;i++){RationalComplex[][] a=Qi.zero(3,3);a[i][i]=Qi.I;out.add(a);}for(int i=0;i<3;i++)for(int j=i+1;j<3;j++){RationalComplex[][] a=Qi.zero(3,3),b=Qi.zero(3,3);a[i][j]=Qi.ONE;a[j][i]=Qi.ONE.negate();b[i][j]=b[j][i]=Qi.I;out.add(a);out.add(b);}return out;}
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final int lieDimension;
  public final String scope="UNITARY_CONGRUENCE_ISOTROPY_OF_THE_ACTUAL_SUPPLIED_SYMMETRIC3_COEFFICIENT; standard family metric supplied; no physical or gauged-family selection";
  private final RationalComplex[][] y;private final RationalMatrix equations,kernel;private final List<RationalComplex[][]> generators;
  private Result(Request q){parents=q;y=q.parent.interaction.parents.family();List<RationalComplex[][]> bs=antihermitian();Rational[][] rows=Session106Geometry.zeros(18,9);for(int k=0;k<9;k++){RationalComplex[][] defect=Qi.add(Qi.mul(Qi.transpose(bs.get(k)),y),Qi.mul(y,bs.get(k)));for(int i=0;i<3;i++)for(int j=0;j<3;j++){rows[2*(3*i+j)][k]=defect[i][j].real;rows[2*(3*i+j)+1][k]=defect[i][j].imaginary;}}
   equations=new RationalMatrix(rows);List<RationalVector> ns=equations.nullspace();kernel=Session111SourceReduction.mat(ns,9);lieDimension=ns.size();List<RationalComplex[][]> gs=new ArrayList<>();for(RationalVector v:ns)gs.add(Session111SourceInteraction.linear(bs,v));generators=Session107Operator.copy(gs);
  }
  public boolean valid(){return parents.valid();}public RationalComplex[][] coefficient(){return Qi.copy(y);}public RationalMatrix equations(){return equations;}public RationalMatrix kernel(){return kernel;}public List<RationalComplex[][]> generators(){return Session107Operator.copy(generators);}
  public boolean preserves(RationalComplex[][] u){Session107TensorLaws.shape(u,3,3);return Qi.equal(Qi.mul(Qi.adjoint(u),u),Qi.identity(3))&&Qi.equal(Qi.mul(Qi.transpose(u),Qi.mul(y,u)),y);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual supplied-family coefficient symmetry request");return new Result(q);}
}
