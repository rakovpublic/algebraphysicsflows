package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Off-shell quadratic action pullback, actual stationary elimination and
 * functional descent on the SAME generated source. The counting form and
 * graph Laplacian are explicit mathematical diagnostics, NOT physical kinetics
 * or D_CDT. No field-admission, desired-rank or eligibility flag is accepted. */
public final class Session119VariationalDescent {
 private Session119VariationalDescent() {}
 public enum Kind { HERMITIAN, SYMMETRIC, ALTERNATING }
 private static RationalComplex[][] dual(RationalComplex[][] a,Kind k){return k==Kind.HERMITIAN?Qi.adjoint(a):Qi.transpose(a);}
 private static void check(RationalComplex[][] a,int n,Kind k){
  need(k!=null,"actual quadratic pairing convention");Session107TensorLaws.shape(a,n,n);
  need(Qi.equal(dual(a,k),k==Kind.ALTERNATING?Qi.scale(a,Qi.ONE.negate()):a),"actual Hermitian/symmetric/alternating coefficient law");
 }
 public static final class Result implements java.io.Serializable {
  public final Session119SourceDomain.Result parent;
  public final int vertices,families,complementDimension;
  public final String scope="EXACT_QUADRATIC_SOURCE_VARIATION_AND_ARROW_DESCENT; NOT_PHYSICAL_ADMISSION_OPERATOR_OR_SM_SELECTION";
  private final RationalComplex[][] inclusion,complement,split,inverseSplit,countingGram,countingRetraction;
  private Result(Session119SourceDomain.Result p){
   parent=p;vertices=p.vertices;families=p.familyRank;complementDimension=vertices-families;
   inclusion=p.parent.inclusion();RationalComplex[][] it=Qi.adjoint(inclusion);
   countingGram=Qi.mul(it,inclusion);countingRetraction=Qi.mul(Session107Effective.inverse(countingGram),it);
   complement=Qi.columns(Qi.kernel(it),vertices);split=Qi.zero(vertices,vertices);
   for(int v=0;v<vertices;v++){for(int j=0;j<families;j++)split[v][j]=inclusion[v][j];for(int j=0;j<complementDimension;j++)split[v][families+j]=complement[v][j];}
   inverseSplit=Session107Effective.inverse(split);
  }
  public boolean valid(){return parent!=null&&parent.valid();}
  public RationalComplex[][] inclusion(){return Qi.copy(inclusion);}
  public RationalComplex[][] complement(){return Qi.copy(complement);}
  public RationalComplex[][] split(){return Qi.copy(split);}
  public RationalComplex[][] inverseSplit(){return Qi.copy(inverseSplit);}
  /** Native-coordinate counting diagnostic, deliberately NOT intrinsic H. */
  public RationalComplex[][] countingGram(){return Qi.copy(countingGram);}
  public RationalComplex[][] countingRetraction(){return Qi.copy(countingRetraction);}
  public Action action(RationalComplex[][] coefficient,Kind kind){check(coefficient,vertices,kind);return new Action(this,coefficient,kind);}
  public Form form(RationalComplex[][] coefficient,Kind kind){check(coefficient,families,kind);return new Form(this,coefficient,kind);}
  /** Exact scalar graph energy from existing actual edges, not a Dirac choice. */
  public Action graphEnergy(){return action(parent.incidenceLaplacian().raw(),Kind.HERMITIAN);}
 }
 public static final class Action implements java.io.Serializable {
  public final Result parent;public final Kind kind;
  private final RationalComplex[][] raw,light,lightComplement,complementLight,normal,stationaryEmbeddingDefect;
  private Action(Result p,RationalComplex[][] coefficient,Kind k){
   parent=p;kind=k;raw=Qi.copy(coefficient);RationalComplex[][] left=dual(p.inclusion,k);
   light=Qi.mul(left,Qi.mul(raw,p.inclusion));
   if(p.complementDimension==0){lightComplement=Qi.zero(p.families,0);complementLight=Qi.zero(0,p.families);normal=Qi.zero(0,0);}
   else {lightComplement=Qi.mul(left,Qi.mul(raw,p.complement));complementLight=Qi.mul(dual(p.complement,k),Qi.mul(raw,p.inclusion));normal=Qi.mul(dual(p.complement,k),Qi.mul(raw,p.complement));}
   RationalComplex[][] ker=Qi.columns(Qi.kernel(light),p.families);
   stationaryEmbeddingDefect=p.complementDimension==0?Qi.zero(0,ker[0].length):Qi.mul(complementLight,ker);
  }
  public RationalComplex[][] raw(){return Qi.copy(raw);}
  public RationalComplex[][] lightComplement(){return Qi.copy(lightComplement);}
  public RationalComplex[][] complementLight(){return Qi.copy(complementLight);}
  public RationalComplex[][] normal(){return Qi.copy(normal);}
  public Form restricted(){return new Form(parent,light,kind);}
  /** Every critical point of the restricted quadratic embeds into a full
   * critical point iff this matrix is zero. This is NOT an off-shell species gate. */
  public RationalComplex[][] stationaryEmbeddingDefect(){return Qi.copy(stationaryEmbeddingDefect);}
  public boolean stationaryEmbedding(){return Qi.isZero(stationaryEmbeddingDefect);}
  public boolean noOffShellComplementForcing(){return Qi.isZero(complementLight);}
  /** Matrix of the counting-metric compressed operator, not old coordinate RKI. */
  public RationalComplex[][] countingCompression(){return Qi.mul(parent.countingRetraction,Qi.mul(raw,parent.inclusion));}
  public Elimination eliminate(){need(parent.complementDimension==0||Qi.rank(normal)==parent.complementDimension,"actual invertible complement coefficient required; no gap/inverse/three-family assumption");return new Elimination(this);}
  /** Actual affine source coefficient with constant complementary block.
   * The resulting effective source image is generally quadratic, not affine. */
  public Pencil withLinearCoupling(Action interaction){need(interaction!=null&&interaction.parent==parent&&interaction.kind==kind,"identical source and pairing for interaction pencil");need(Qi.isZero(interaction.normal),"constant complementary block required for exact degree-two theorem");return new Pencil(this,interaction,eliminate());}
 }
 public static final class Pencil implements java.io.Serializable {
  public final Action base,interaction;private final Form constant,linear,quadratic;
  private Pencil(Action a,Action b,Elimination e){
   base=a;interaction=b;Result p=a.parent;constant=e.effective;
   RationalComplex[][] l=Qi.copy(b.light),q=Qi.zero(p.families,p.families);
   if(p.complementDimension>0){RationalComplex[][] ei=e.inverseNormal;l=Qi.sub(l,Qi.add(Qi.mul(b.lightComplement,Qi.mul(ei,a.complementLight)),Qi.mul(a.lightComplement,Qi.mul(ei,b.complementLight))));q=Qi.scale(Qi.mul(b.lightComplement,Qi.mul(ei,b.complementLight)),Qi.ONE.negate());}
   linear=new Form(p,l,a.kind);quadratic=new Form(p,q,a.kind);
  }
  public Form constant(){return constant;}public Form linear(){return linear;}public Form quadratic(){return quadratic;}
  private void scalar(RationalComplex z){need(z!=null&&(base.kind!=Kind.HERMITIAN||z.imaginary.signum()==0),"Hermitian pencil parameter must be real; bilinear parameter may be complex");}
  public Form at(RationalComplex z){scalar(z);return new Form(base.parent,Qi.add(constant.coefficient,Qi.add(Qi.scale(linear.coefficient,z),Qi.scale(quadratic.coefficient,z.multiply(z)))),base.kind);}
  public Action sourceAt(RationalComplex z){scalar(z);return base.parent.action(Qi.add(base.raw,Qi.scale(interaction.raw,z)),base.kind);}
 }
 public static final class Elimination implements java.io.Serializable {
  public final Action parent;
  private final RationalComplex[][] inverseNormal,correction,lift,fullKernel,lightKernel;
  private final Form effective;
  private Elimination(Action a){
   parent=a;Result p=a.parent;RationalComplex[][] s;
   if(p.complementDimension==0){inverseNormal=Qi.zero(0,0);correction=Qi.zero(p.families,p.families);lift=Qi.copy(p.inclusion);s=Qi.copy(a.light);}
   else {inverseNormal=Session107Effective.inverse(a.normal);RationalComplex[][] ec=Qi.mul(inverseNormal,a.complementLight);correction=Qi.mul(a.lightComplement,ec);s=Qi.sub(a.light,correction);lift=Qi.sub(p.inclusion,Qi.mul(p.complement,ec));}
   effective=new Form(p,s,a.kind);lightKernel=Qi.columns(Qi.kernel(s),p.families);fullKernel=Qi.mul(lift,lightKernel);
  }
  public RationalComplex[][] inverseNormal(){return Qi.copy(inverseNormal);}
  public RationalComplex[][] correction(){return Qi.copy(correction);}
  public RationalComplex[][] lift(){return Qi.copy(lift);}
  public Form effective(){return effective;}
  public RationalComplex[][] lightKernel(){return Qi.copy(lightKernel);}
  public RationalComplex[][] fullKernel(){return Qi.copy(fullKernel);}
 }
 public static final class Form implements java.io.Serializable {
  public final Result parent;public final Kind kind;private final RationalComplex[][] coefficient;
  private Form(Result p,RationalComplex[][] a,Kind k){parent=p;kind=k;coefficient=Qi.copy(a);}
  public RationalComplex[][] coefficient(){return Qi.copy(coefficient);}
  public RationalComplex[] gradient(RationalComplex[] x){need(x!=null&&x.length==parent.families,"actual reduced off-shell coordinate domain");for(RationalComplex z:x)need(z!=null,"exact reduced field coefficient");return Qi.apply(coefficient,x);}
  public Descent descend(Result coarse,Session119SourceDomain.Arrow arrow){need(coarse!=null&&coarse.valid()&&arrow!=null&&arrow.to==parent.parent&&arrow.from==coarse.parent,"identical fine/coarse generated-domain arrow parents");return new Descent(this,coarse,arrow);}
 }
 public static final class Descent implements java.io.Serializable {
  public final Form fine;public final Result coarseParent;public final Session119SourceDomain.Arrow arrow;
  private final Form candidate;
  private final RationalComplex[][] defect,rightVertical,leftVertical;
  private Descent(Form f,Result c,Session119SourceDomain.Arrow a){
   fine=f;coarseParent=c;arrow=a;RationalComplex[][] t=a.sourceArrow.familyMap(),s=a.metricAdjoint(),k=a.kernelProjector();
   RationalComplex[][] q=Qi.mul(dual(s,f.kind),Qi.mul(f.coefficient,s));candidate=new Form(c,q,f.kind);
   defect=Qi.sub(f.coefficient,Qi.mul(dual(t,f.kind),Qi.mul(q,t)));
   rightVertical=Qi.mul(f.coefficient,k);leftVertical=Qi.mul(dual(k,f.kind),f.coefficient);
  }
  public RationalComplex[][] defect(){return Qi.copy(defect);}
  public RationalComplex[][] rightVertical(){return Qi.copy(rightVertical);}
  public RationalComplex[][] leftVertical(){return Qi.copy(leftVertical);}
  public boolean descends(){return Qi.isZero(defect);}
  public Form descended(){need(descends(),"quadratic functional does not descend: nonzero vertical dependence; a coisometry is not action equality");return candidate;}
 }
 public static Result construct(Session119SourceDomain.Result p){need(p!=null&&p.valid(),"identical accepted S119 source-domain parent, not supplied physical admission or desired rank");return new Result(p);}
}
