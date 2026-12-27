package mathematics.jordan;
import java.util.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.representation.Echelon;
import static mathematics.jordan.Session107TensorLaws.need;
/** New graded-kernel decomposition on the existing diagnostic full282 domain.
 * Elimination has at most62 variables and512 scalar rows, not a new solver or
 * dense96-dimensional family representation. No physical-channel inference. */
public final class Session114MixedChannels {
 private Session114MixedChannels(){}
 static Rational[] flat(RationalComplex[][] b){Rational[] a=Echelon.zeros(512);for(int i=0;i<16;i++)for(int j=0;j<16;j++){a[2*(16*i+j)]=b[i][j].real;a[2*(16*i+j)+1]=b[i][j].imaginary;}return a;}
 static RationalComplex[][] block(Rational[] a){RationalComplex[][] b=Qi.zero(16,16);for(int i=0;i<16;i++)for(int j=0;j<16;j++)b[i][j]=new RationalComplex(a[2*(16*i+j)],a[2*(16*i+j)+1]);return b;}
 public static final class Degree implements java.io.Serializable {
  public final int degree,dimension;
  private final RationalMatrix complementEquations;private final List<RationalVector> directions;
  private Degree(int d,RationalMatrix e){degree=d;complementEquations=e;directions=Collections.unmodifiableList(e.nullspace());dimension=directions.size();}
  public RationalMatrix equations(){return complementEquations;}public List<RationalVector> directions(){return directions;}
 }
 public static final class Slot implements java.io.Serializable {
  public final Result parent;public final int familySlot,dimension,mixedQuotientDimension;
  public final List<Degree> degrees;
  private final List<RationalComplex[][]> basis;private final List<RationalVector> mixed;
  private Slot(Result p,int slot){parent=p;familySlot=slot;Echelon e=new Echelon(512);for(Map<Integer,RationalComplex> s:p.parent.coefficientBasis()){Rational[] v=Echelon.zeros(512);for(Map.Entry<Integer,RationalComplex> z:s.entrySet())if(z.getKey()%9==slot){int site=z.getKey()/9;v[2*site]=z.getValue().real;v[2*site+1]=z.getValue().imaginary;}e.add(v);}dimension=e.dimension();need(dimension>0&&dimension<=64,"matched full-kernel diagonal/paired factor within exact elimination bounds");List<RationalComplex[][]> bs=new ArrayList<>();for(Rational[] v:e.basis())bs.add(block(v));basis=Session107Operator.copy(bs);
   int[] ds=p.parent.parents.tensors.degrees();Rational[][][] eq=new Rational[3][][];for(int t=0;t<3;t++)eq[t]=Session106Geometry.zeros(512,dimension);
   for(int j=0;j<dimension;j++){RationalComplex[][] b=basis.get(j);RationalComplex[] coeff=p.parent.parents.tensors.coefficients(b);for(int k=0;k<3;k++){RationalComplex[] chosen=coeff.clone();int degree=2*k+1;for(int t=0;t<chosen.length;t++)if(ds[t]!=degree)chosen[t]=Qi.ZERO;Rational[] residual=flat(Qi.sub(b,p.parent.parents.tensors.reconstruct(chosen)));for(int row=0;row<512;row++)eq[k][row][j]=residual[row];}}
   List<Degree> out=new ArrayList<>();Echelon separated=new Echelon(dimension);int pure=0;for(int k=0;k<3;k++){Degree d=new Degree(2*k+1,new RationalMatrix(eq[k]));out.add(d);pure+=d.dimension;for(RationalVector v:d.directions)need(separated.add(Session107FluctuationMap.values(v)),"distinct Clifford-degree pure subspaces are a direct sum");}degrees=Collections.unmodifiableList(out);mixedQuotientDimension=dimension-pure;List<RationalVector> mm=new ArrayList<>();for(int j=0;j<dimension;j++)if(separated.add(Echelon.unit(dimension,j)))mm.add(new RationalVector(Echelon.unit(dimension,j)));need(mm.size()==mixedQuotientDimension,"actual complement to the sum of all pure-degree admitted kernels");mixed=Collections.unmodifiableList(mm);
  }
  public List<RationalComplex[][]> basis(){return Session107Operator.copy(basis);}public List<RationalVector> mixedRepresentatives(){return mixed;}
  public RationalComplex[][] coefficient(RationalVector c){need(c!=null&&c.dimension()==dimension,"actual factored admitted-kernel coordinates");return Session111SourceInteraction.linear(basis,c);}
  public RationalComplex[][] project(RationalComplex[][] b,int degree){need(degree==1||degree==3||degree==5,"existing chiral Clifford degrees only");RationalComplex[] c=parent.parent.parents.tensors.coefficients(b);int[] ds=parent.parent.parents.tensors.degrees();for(int j=0;j<c.length;j++)if(ds[j]!=degree)c[j]=Qi.ZERO;return parent.parent.parents.tensors.reconstruct(c);}
  public List<RationalComplex[][]> familyBlocks(RationalComplex[][] b){Session107TensorLaws.shape(b,16,16);List<RationalComplex[][]> ss=new ArrayList<>();for(int t=0;t<9;t++)ss.add(Qi.zero(16,16));ss.set(familySlot,Qi.copy(b));if(familySlot==0)need(Qi.equal(b,Qi.transpose(b)),"diagonal family symmetry");else ss.set(3,Qi.transpose(b));return Session107Operator.copy(ss);}
 }
 public static final class Result implements java.io.Serializable {
  public final Session112Channels.Admission parent;public final Slot diagonal,paired;public final int mixedDimension;
  public final String scope="EXACT_DIAGNOSTIC_CLIFFORD_GRADE_KERNEL_DECOMPOSITION_AT_THIS_SUPPLIED_LIFT; NOT_PHYSICAL_EXTRA_FIELDS";
  private Result(Session112Channels.Admission p){parent=p;diagonal=new Slot(this,0);paired=new Slot(this,1);need(3*diagonal.dimension+3*paired.dimension==p.dimension,"complete family-factor decomposition of the inherited admitted space");mixedDimension=3*diagonal.mixedQuotientDimension+3*paired.mixedQuotientDimension;}
  public boolean valid(){return parent.valid();}
 }
 public static Result construct(Session112Channels.Admission p){need(p!=null&&p.valid(),"actual complete diagnostic tensor/admission parent");return new Result(p);}
}
