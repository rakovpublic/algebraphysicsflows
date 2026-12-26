package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.*;
import mathematics.linear.IntegerMatrix;
import java.math.BigInteger;
import java.util.*;
import static mathematics.jordan.TannakianCategoryObject.*;

/** Consuming construction over produced division modules. No spectrum fixture is read.
 * This is an explicitly declared product/direct-sum model, NOT an intertwiner to A1/P7.
 * Coefficients use the existing field, exterior, restriction and Smith engines. */
public final class ExteriorModuleFamily implements java.io.Serializable {
 private static final long serialVersionUID=1L;
 public enum Vacuum { ORDINARY_UNIT, CHARGED_LINE, HALF_DETERMINANT }
 public static final class Characters implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final Vacuum vacuum;
  private final List<BigInteger> a,b,c;
  public Characters(Vacuum v,List<BigInteger> x,List<BigInteger> y,List<BigInteger> z){
   if(v==null||x==null||y==null||z==null||x.isEmpty()||x.size()>4||x.size()!=y.size()||x.size()!=z.size())throw MathFailure.invalid("explicit vacuum and 1..4 equally sized integer character vectors required");
   for(List<BigInteger> row:Arrays.asList(x,y,z))for(BigInteger q:row)if(q==null||q.bitLength()>20)throw MathFailure.invalid("bounded integer torus characters required");
   if(v!=Vacuum.CHARGED_LINE)for(BigInteger q:z)if(q.signum()!=0)throw MathFailure.invalid("ordinary unit and half-determinant derive their vacuum; supplied c must be zero, not an override");
   vacuum=v;a=Collections.unmodifiableList(new ArrayList<>(x));b=Collections.unmodifiableList(new ArrayList<>(y));c=Collections.unmodifiableList(new ArrayList<>(z));
  }
  public List<BigInteger> a(){return a;} public List<BigInteger> b(){return b;} public List<BigInteger> declaredC(){return c;}
 }
 public static final class Request implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final DivisionModule colour,weak;public final Characters characters;
  public Request(DivisionModule x,DivisionModule y,Characters c){colour=x;weak=y;characters=c;}
  public boolean valid(){return colour!=null&&weak!=null&&characters!=null&&colour.valid()&&weak.valid()&&colour.kind==DivisionModule.Kind.OCTONION_STABILIZER&&weak.kind==DivisionModule.Kind.QUATERNION_LEFT;}
  /** Complete unit-character lattice, not a hypercharge vector. */
  public static Request ordinaryCharacterTorus(DivisionModule c,DivisionModule w){return new Request(c,w,new Characters(Vacuum.ORDINARY_UNIT,Arrays.asList(BigInteger.ONE,BigInteger.ZERO),Arrays.asList(BigInteger.ZERO,BigInteger.ONE),Arrays.asList(BigInteger.ZERO,BigInteger.ZERO)));}
  public static Request freeVacuumCharacterTorus(DivisionModule c,DivisionModule w){return new Request(c,w,new Characters(Vacuum.CHARGED_LINE,Arrays.asList(BigInteger.ONE,BigInteger.ZERO,BigInteger.ZERO),Arrays.asList(BigInteger.ZERO,BigInteger.ONE,BigInteger.ZERO),Arrays.asList(BigInteger.ZERO,BigInteger.ZERO,BigInteger.ONE)));}
 }
 public static final class Block implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final int colourDegree,weakDegree,dimension;
  public final List<Rational> weights;
  public final ActualAction action;
  private Block(int p,int q,List<Rational> w,ActualAction a){colourDegree=p;weakDegree=q;weights=Collections.unmodifiableList(new ArrayList<>(w));action=a;dimension=a.dimension;}
 }
 public final mathematics.topology.DerivationProvenance provenance=mathematics.topology.DerivationProvenance.CONDITIONAL;
 public final String premiseOrigin="NEW_CANDIDATE_PREMISE",logicalResult="CONDITIONAL_THEOREM",physicalIdentification="CORE_RELATIVE_MODEL",verification="IMPLEMENTED_UNVERIFIED";
 public final Request parents;
 public final AnomalyLattice characterLatticeParent;
 public final ActualAction fundamental,even;
 public final List<ActualAction> grades;
 public final List<Block> blocks;
 public final List<Rational> vacuumWeights,gravity,mixedColour,mixedWeak;
 public final List<BigInteger> kernelInvariantFactors;
 public final int kernelCircleRank;
 public final String groupCover;
 private final Rational[][][] abelianCubic;
 private ExteriorModuleFamily(Request q,ActualAction w,ActualAction e,List<ActualAction> gs,List<Block> bs,List<Rational> c,List<Rational> grav,List<Rational> mc,List<Rational> mw,Rational[][][] cubic,List<BigInteger> torsion,int circles,String cover){
  characterLatticeParent=null;parents=q;fundamental=w;even=e;grades=Collections.unmodifiableList(gs);blocks=Collections.unmodifiableList(bs);vacuumWeights=Collections.unmodifiableList(c);gravity=Collections.unmodifiableList(grav);mixedColour=Collections.unmodifiableList(mc);mixedWeak=Collections.unmodifiableList(mw);abelianCubic=cubic;kernelInvariantFactors=Collections.unmodifiableList(torsion);kernelCircleRank=circles;groupCover=cover;
 }
 private ExteriorModuleFamily(ExteriorModuleFamily f,AnomalyLattice p){parents=f.parents;characterLatticeParent=p;fundamental=f.fundamental;even=f.even;grades=f.grades;blocks=f.blocks;vacuumWeights=f.vacuumWeights;gravity=f.gravity;mixedColour=f.mixedColour;mixedWeak=f.mixedWeak;abelianCubic=f.abelianCubic;kernelInvariantFactors=f.kernelInvariantFactors;kernelCircleRank=f.kernelCircleRank;groupCover=f.groupCover;}
 public boolean valid(){return parents.valid()&&fundamental.valid()&&even.valid()&&!grades.isEmpty()&&!blocks.isEmpty();}
 public Rational cubic(int i,int j,int k){return abelianCubic[i][j][k];}
 /** Saturated integral kernel of the actual mixed/gravitational trace equations.
  * Every cubic polarization is then checked on that lattice, never merely along a
  * selected vector. If nonlinear restrictions remain this producer does not hide them. */
 public static final class AnomalyLattice implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final ExteriorModuleFamily parent;
  public final IntegerMatrix constraints;
  public final List<mathematics.linear.IntegerVector> basis;
  public final boolean allCubicPolarizationsVanish;
  private AnomalyLattice(ExteriorModuleFamily f,IntegerMatrix m,List<mathematics.linear.IntegerVector> b,boolean z){parent=f;constraints=m;basis=Collections.unmodifiableList(b);allCubicPolarizationsVanish=z;}
  public boolean valid(){return parent!=null&&parent.valid()&&constraints!=null&&basis!=null;}
 }
 /** Consume existing exact Hom/Burnside branching, merging only proven isomorphic blocks. */
 public static TannakianCategoryObject.BranchingRequest branchingRequest(ExteriorModuleFamily f){
  if(f==null||!f.valid())throw MathFailure.invalid("actual exterior family required");List<ActualAction> simples=new ArrayList<>();for(Block b:f.blocks){boolean same=false;for(ActualAction a:simples)if(a.hom(b.action).dimension!=0){same=true;break;}if(!same)simples.add(b.action);}return new TannakianCategoryObject.BranchingRequest(f.even,simples);
 }
 public static AnomalyLattice anomalyLattice(ExteriorModuleFamily f){
  if(f==null||!f.valid())throw MathFailure.invalid("actual exterior family parent required");int r=f.gravity.size();BigInteger[][] equations=new BigInteger[3][r];List<List<Rational>> rows=Arrays.asList(f.mixedColour,f.mixedWeak,f.gravity);
  for(int k=0;k<3;k++){BigInteger lcm=BigInteger.ONE;for(Rational x:rows.get(k))lcm=lcm.multiply(x.denominator()).divide(lcm.gcd(x.denominator()));for(int j=0;j<r;j++)equations[k][j]=rows.get(k).get(j).multiply(Rational.of(lcm)).numerator();}
  IntegerMatrix matrix=new IntegerMatrix(equations);List<mathematics.linear.IntegerVector> bs=matrix.kernelBasis();boolean zero=true;
  for(mathematics.linear.IntegerVector a:bs)for(mathematics.linear.IntegerVector b:bs)for(mathematics.linear.IntegerVector c:bs){Rational t=Rational.ZERO;for(int i=0;i<r;i++)for(int j=0;j<r;j++)for(int k=0;k<r;k++)t=t.add(f.cubic(i,j,k).multiply(rr(a.get(i).multiply(b.get(j)).multiply(c.get(k)))));zero&=t.signum()==0;}
  return new AnomalyLattice(f,matrix,bs,zero);
 }
 public static ExteriorModuleFamily primitiveOrdinaryBranch(AnomalyLattice lattice){
  if(lattice==null||!lattice.valid()||!lattice.allCubicPolarizationsVanish||lattice.basis.size()!=1)throw MathFailure.invalid("one-dimensional fully anomaly-free actual lattice required");ExteriorModuleFamily f=lattice.parent;Characters q=f.parents.characters;
  if(q.vacuum!=Vacuum.ORDINARY_UNIT||!q.a.equals(Arrays.asList(BigInteger.ONE,BigInteger.ZERO))||!q.b.equals(Arrays.asList(BigInteger.ZERO,BigInteger.ONE)))throw MathFailure.invalid("canonical ordinary two-character parent required; charged-vacuum/Spin lattice cannot be promoted");
  mathematics.linear.IntegerVector v=lattice.basis.get(0);BigInteger a=v.get(0),b=v.get(1),g=a.gcd(b);a=a.divide(g);b=b.divide(g);if(a.signum()>0){a=a.negate();b=b.negate();}
  return new ExteriorModuleFamily(construct(new Request(f.parents.colour,f.parents.weak,new Characters(Vacuum.ORDINARY_UNIT,Collections.singletonList(a),Collections.singletonList(b),Collections.singletonList(BigInteger.ZERO)))),lattice);
 }
 /** Exact group implementer on full Fock space. Scalar phase is derived from the
  * actual declared vacuum character; the Spin branch retains its lambda cover. */
 public static final class FockRequest implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final ExteriorModuleFamily family;
  private final RationalComplex[][][] colour,weak;
  private final List<RationalComplex[]> torus;private final RationalComplex[] lambda;
  public FockRequest(ExteriorModuleFamily f,RationalComplex[][][] c,RationalComplex[][][] w,List<RationalComplex[]> z,RationalComplex[] l){
   if(f==null||!f.valid()||c==null||w==null||z==null||l==null)throw MathFailure.invalid("actual exterior, group factors, torus and cover parameter required");family=f;Session94Field K=Session94Field.fromRadicands(f.fundamental.radicands());colour=matrix(K,c,f.parents.colour.action.dimension);weak=matrix(K,w,f.parents.weak.action.dimension);if(z.size()!=f.gravity.size())throw MathFailure.invalid("full torus coordinate vector required");List<RationalComplex[]> v=new ArrayList<>();for(RationalComplex[] x:z)v.add(scalar(K,x));torus=Collections.unmodifiableList(v);lambda=scalar(K,l);
  }
  private static RationalComplex[] scalar(Session94Field K,RationalComplex[] z){if(z==null||z.length!=K.n)throw MathFailure.invalid("actual coefficient field required");for(RationalComplex x:z)if(x==null)throw MathFailure.invalid("null coefficient");return z.clone();}
  private static RationalComplex[][][] matrix(Session94Field K,RationalComplex[][][] a,int n){if(a.length!=n)throw MathFailure.invalid("factor dimension mismatch");RationalComplex[][][] b=K.zeroM(n,n);for(int i=0;i<n;i++){if(a[i].length!=n)throw MathFailure.invalid("factor shape mismatch");for(int j=0;j<n;j++)b[i][j]=scalar(K,a[i][j]);}return b;}
  public static FockRequest identity(ExteriorModuleFamily f){if(f==null||!f.valid())throw MathFailure.invalid("actual family required");Session94Field K=Session94Field.fromRadicands(f.fundamental.radicands());List<RationalComplex[]> zs=new ArrayList<>();for(int i=0;i<f.gravity.size();i++)zs.add(K.one());return new FockRequest(f,K.idM(f.parents.colour.action.dimension),K.idM(f.parents.weak.action.dimension),zs,K.one());}
  public FockRequest compose(FockRequest b){if(b==null||family!=b.family)throw MathFailure.invalid("same ACTUAL family parent required for group composition");Session94Field K=Session94Field.fromRadicands(family.fundamental.radicands());List<RationalComplex[]> z=new ArrayList<>();for(int i=0;i<torus.size();i++)z.add(K.mul(torus.get(i),b.torus.get(i)));return new FockRequest(family,K.mulM(colour,b.colour),K.mulM(weak,b.weak),z,K.mul(lambda,b.lambda));}
 }
 public static final class FockImplementer implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final FockRequest parents;public final ActualAction fullLie;
  public final int creationSquares,contractionSquares,lieCovarianceSquares;private final RationalComplex[][][] group,inverse,fundamentalGroup,evenGroup;
  private FockImplementer(FockRequest p,ActualAction a,RationalComplex[][][] g,RationalComplex[][][] gi,RationalComplex[][][] w,RationalComplex[][][] e,int n,int l){parents=p;fullLie=a;group=g;inverse=gi;fundamentalGroup=w;evenGroup=e;creationSquares=n;contractionSquares=n;lieCovarianceSquares=l;}
  public boolean valid(){return parents.family.valid()&&fullLie.valid();}
  private RationalComplex[][][] copy(RationalComplex[][][] x){RationalComplex[][][] y=new RationalComplex[x.length][][];for(int i=0;i<x.length;i++){y[i]=new RationalComplex[x[i].length][];for(int j=0;j<x[i].length;j++)y[i][j]=x[i][j].clone();}return y;}
  public RationalComplex[][][] group(){return copy(group);}public RationalComplex[][][] inverse(){return copy(inverse);}public RationalComplex[][][] fundamentalGroup(){return copy(fundamentalGroup);}public RationalComplex[][][] evenGroup(){return copy(evenGroup);}
 }
 private static RationalComplex[] power(Session94Field K,RationalComplex[] a,BigInteger exponent){boolean neg=exponent.signum()<0;BigInteger n=exponent.abs();RationalComplex[] z=K.one(),b=neg?K.inv(a):a;while(n.signum()>0){if(n.testBit(0))z=K.mul(z,b);n=n.shiftRight(1);if(n.signum()>0)b=K.mul(b,b);}return z;}
 public static FockImplementer fockImplementer(FockRequest q){
  if(q==null||!q.family.valid())throw MathFailure.invalid("actual Fock group request required");ExteriorModuleFamily f=q.family;Session94Field K=Session94Field.fromRadicands(f.fundamental.radicands());int nc=f.parents.colour.action.dimension,nw=f.parents.weak.action.dimension,n=nc+nw,r=f.gravity.size(),ng=f.fundamental.labels().size(),ss=ng-r;
  TannakianCategoryObject.DivisionModule[] modules={f.parents.colour,f.parents.weak};RationalComplex[][][][] factors={q.colour,q.weak};for(int a=0;a<2;a++){Session94Field old=Session94Field.fromRadicands(modules[a].action.radicands());RationalComplex[][][] h=extendField(old,K,modules[a].hermitianGram()),g=factors[a];if(!K.eq(K.det(g),K.one())||!K.eqM(K.mulM(K.adj(g),K.mulM(h,g)),h))throw MathFailure.invalid("actual special-unitary group factor required");}
  RationalComplex[] za=K.one(),zb=K.one(),phase=K.one();for(int j=0;j<r;j++){RationalComplex[] z=q.torus.get(j);if(!K.eq(K.mul(K.conj(z),z),K.one()))throw MathFailure.invalid("standard torus point must have unit norm");za=K.mul(za,power(K,z,f.parents.characters.a.get(j)));zb=K.mul(zb,power(K,z,f.parents.characters.b.get(j)));if(f.parents.characters.vacuum==Vacuum.CHARGED_LINE)phase=K.mul(phase,power(K,z,f.parents.characters.c.get(j)));}
  RationalComplex[][][] G=Session95Holonomy.blockDiag(K,Arrays.asList(K.scaleM(q.colour,za),K.scaleM(q.weak,zb)));
  if(f.parents.characters.vacuum==Vacuum.HALF_DETERMINANT){if(!K.eq(K.mul(q.lambda,q.lambda),K.det(G))||!K.eq(K.mul(K.conj(q.lambda),q.lambda),K.one()))throw MathFailure.invalid("Spin lambda must satisfy the actual determinant pullback relation");phase=K.inv(q.lambda);}else if(!K.eq(q.lambda,K.one()))throw MathFailure.invalid("ordinary/charged branch has no hidden Spin cover parameter");
  List<ActualAction> grades=new ArrayList<>();List<RationalComplex[][][]> gs=new ArrayList<>(),evenGs=new ArrayList<>();List<Integer> masks=new ArrayList<>();for(int k=0;k<=n;k++){
   ActualAction a=f.fundamental.exterior(BigInteger.valueOf(k));List<RationalComplex[][][]> xs=a.matrices();for(int j=0;j<r;j++)xs.set(ss+j,K.addM(xs.get(ss+j),K.scaleM(K.idM(a.dimension),K.of(new RationalComplex(Rational.ZERO,f.vacuumWeights.get(j))))));grades.add(new ActualAction(f.even.identity,f.fundamental.algebraId,"full Fock grade"+k+" with retained vacuum",a.radicands(),a.labels(),xs,a.dimension));RationalComplex[][][] g=K.scaleM(Session95Holonomy.wedge(K,G,k),phase);gs.add(g);if(k%2==0)evenGs.add(g);for(int[] s:Session95Holonomy.subsets(n,k)){int mask=0;for(int i:s)mask|=1<<i;masks.add(mask);}}
  ActualAction full=sum(grades,f.even.identity);RationalComplex[][][] U=Session95Holonomy.blockDiag(K,gs),Ui=Session95Wedderburn.inv(K,U),Gi=Session95Wedderburn.inv(K,G);int dim=full.dimension,lie=0;
  List<RationalComplex[][][]> C=new ArrayList<>(),A=new ArrayList<>();for(int j=0;j<n;j++){RationalComplex[][] c=Session95Tannakian.cre(j),a=Session95Tannakian.ann(j);RationalComplex[][][] cc=K.zeroM(dim,dim),aa=K.zeroM(dim,dim);for(int x=0;x<dim;x++)for(int y=0;y<dim;y++){cc[x][y]=K.of(c[masks.get(x)][masks.get(y)]);aa[x][y]=K.of(a[masks.get(x)][masks.get(y)]);}C.add(cc);A.add(aa);}
  List<RationalComplex[][][]> wm=f.fundamental.matrices(),fm=full.matrices();for(int j=0;j<n;j++){RationalComplex[][][] cg=K.zeroM(dim,dim),ag=K.zeroM(dim,dim);for(int i=0;i<n;i++){cg=K.addM(cg,K.scaleM(C.get(i),G[i][j]));ag=K.addM(ag,K.scaleM(A.get(i),Gi[j][i]));}if(!K.eqM(K.mulM(U,K.mulM(C.get(j),Ui)),cg)||!K.eqM(K.mulM(U,K.mulM(A.get(j),Ui)),ag))throw MathFailure.invalid("actual Fock group Clifford covariance failed");
   for(int g=0;g<ng;g++){RationalComplex[][][] cl=K.zeroM(dim,dim),al=K.zeroM(dim,dim);for(int i=0;i<n;i++){cl=K.addM(cl,K.scaleM(C.get(i),wm.get(g)[i][j]));al=K.subM(al,K.scaleM(A.get(i),wm.get(g)[j][i]));}if(!K.eqM(K.subM(K.mulM(fm.get(g),C.get(j)),K.mulM(C.get(j),fm.get(g))),cl)||!K.eqM(K.subM(K.mulM(fm.get(g),A.get(j)),K.mulM(A.get(j),fm.get(g))),al))throw MathFailure.invalid("actual Fock Lie Clifford covariance failed");lie+=2;}}
  return new FockImplementer(q,full,U,Ui,G,Session95Holonomy.blockDiag(K,evenGs),n,lie);
 }
 /** S105 complete symmetric singlet channels, calculated from the actual tuple. */
 private static RationalComplex[][][] s105Copy(RationalComplex[][][] a){RationalComplex[][][] b=new RationalComplex[a.length][][];for(int i=0;i<a.length;i++){b[i]=new RationalComplex[a[i].length][];for(int j=0;j<a[i].length;j++)b[i][j]=a[i][j].clone();}return b;}
 private static RationalComplex[][] s105Flat(RationalComplex[][][] a){int rows=a.length,cols=rows==0?0:a[0].length;RationalComplex[][] v=new RationalComplex[rows*cols][];for(int i=0;i<rows;i++)for(int j=0;j<cols;j++)v[i*cols+j]=a[i][j];return v;}
 public static final class SingletForms implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final ExteriorModuleFamily parent;public final ActualAction singlets;
  public final List<Block> blocks;public final List<Integer> neutralIndices;
  public final boolean rankOneExists;private final List<RationalComplex[][][]> symmetric;
  private SingletForms(ExteriorModuleFamily f,ActualAction a,List<Block> bs,List<Integer> ns,List<RationalComplex[][][]> b){parent=f;singlets=a;blocks=Collections.unmodifiableList(bs);neutralIndices=Collections.unmodifiableList(ns);rankOneExists=!ns.isEmpty();symmetric=b;}
  public boolean valid(){return parent!=null&&parent.valid()&&singlets.valid();}
  public List<RationalComplex[][][]> basis(){Session94Field K=Session94Field.fromRadicands(singlets.radicands());List<RationalComplex[][][]> out=new ArrayList<>();for(RationalComplex[][][] a:symmetric)out.add(s105Copy(a));return out;}
 }
 public static SingletForms singletForms(ExteriorModuleFamily f){
  if(f==null||!f.valid())throw MathFailure.invalid("actual exterior family required");Session94Field K=Session94Field.fromRadicands(f.even.radicands());int ss=f.even.labels().size()-f.gravity.size();List<Block> bs=new ArrayList<>();List<ActualAction> as=new ArrayList<>();List<Integer> ns=new ArrayList<>();
  for(Block b:f.blocks){boolean z=true;for(int g=0;g<ss;g++)z&=K.isZeroM(b.action.matrices().get(g));if(z){if(b.dimension!=1)throw MathFailure.invalid("supported singlet blocks must be lines");boolean neutral=true;for(Rational x:b.weights)neutral&=x.signum()==0;if(neutral)ns.add(bs.size());bs.add(b);as.add(b.action);}}
  if(as.isEmpty())throw MathFailure.invalid("no nonabelian singlet lines in actual family");ActualAction a=sum(as,f.even.identity);HomResult hom=a.hom(a.dual());List<RationalComplex[][][]> sym=new ArrayList<>();List<RationalComplex[][]> flat=new ArrayList<>();
  for(RationalComplex[][][] B:hom.basis()){RationalComplex[][][] S=K.zeroM(a.dimension,a.dimension);for(int i=0;i<a.dimension;i++)for(int j=0;j<a.dimension;j++)S[i][j]=K.scale(K.add(B[i][j],B[j][i]),Qi.of(Rational.of(1,2)));List<RationalComplex[][]> test=new ArrayList<>(flat);test.add(K.flat(S));if(K.rank(test)>flat.size()){sym.add(S);flat.add(K.flat(S));}}
  return new SingletForms(f,a,bs,ns,sym);
 }
 /** Both rank-one-channel branches of the canonical free (a,b,c) torus. No
  * channel is imposed upstream, and an off-diagonal rank-two form is not rank one. */
 public static final class NeutralBranches implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final SingletForms parent;
  public final List<ExteriorModuleFamily> families;public final List<mathematics.linear.IntegerVector> cocharacters;
  private NeutralBranches(SingletForms p,List<ExteriorModuleFamily> fs,List<mathematics.linear.IntegerVector> vs){parent=p;families=Collections.unmodifiableList(fs);cocharacters=Collections.unmodifiableList(vs);}
  public boolean valid(){return parent.valid()&&families.size()==cocharacters.size();}
 }
 public static NeutralBranches neutralBranches(SingletForms p){
  if(p==null||!p.valid())throw MathFailure.invalid("actual singlet form parent required");ExteriorModuleFamily f=p.parent;Characters ch=f.parents.characters;
  if(ch.vacuum!=Vacuum.CHARGED_LINE||!ch.a.equals(Arrays.asList(BigInteger.ONE,BigInteger.ZERO,BigInteger.ZERO))||!ch.b.equals(Arrays.asList(BigInteger.ZERO,BigInteger.ONE,BigInteger.ZERO))||!ch.c.equals(Arrays.asList(BigInteger.ZERO,BigInteger.ZERO,BigInteger.ONE)))throw MathFailure.invalid("canonical free vacuum-character torus required; no preselected line");
  AnomalyLattice lattice=anomalyLattice(f);List<ExteriorModuleFamily> fs=new ArrayList<>();List<mathematics.linear.IntegerVector> vs=new ArrayList<>();
  for(Block b:p.blocks){BigInteger[][] rows=new BigInteger[4][3];List<List<Rational>> eq=Arrays.asList(f.mixedColour,f.mixedWeak,f.gravity,b.weights);for(int i=0;i<4;i++){BigInteger den=BigInteger.ONE;for(Rational x:eq.get(i))den=den.multiply(x.denominator()).divide(den.gcd(x.denominator()));for(int j=0;j<3;j++)rows[i][j]=eq.get(i).get(j).multiply(Rational.of(den)).numerator();}
   List<mathematics.linear.IntegerVector> ker=new IntegerMatrix(rows).kernelBasis();if(ker.size()!=1||!lattice.allCubicPolarizationsVanish)throw MathFailure.invalid("neutral branch must be a cubic-free primitive line");mathematics.linear.IntegerVector v=ker.get(0);BigInteger sign=v.get(1).signum()<0?BigInteger.valueOf(-1):BigInteger.ONE;BigInteger a=v.get(0).multiply(sign),w=v.get(1).multiply(sign),c=v.get(2).multiply(sign);v=new mathematics.linear.IntegerVector(a,w,c);vs.add(v);fs.add(construct(new Request(f.parents.colour,f.parents.weak,new Characters(Vacuum.CHARGED_LINE,Collections.singletonList(a),Collections.singletonList(w),Collections.singletonList(c)))));
  }return new NeutralBranches(p,fs,vs);
 }
 /** Full Clifford-vector candidate, NOT selected physical Higgs content. Each
  * small pair is solved with the existing exact Hom engine; zero channels remain. */
 public static final class YukawaChannel implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final Block first,second;public final ActualAction scalar,product;public final HomResult tensors;
  public final int symmetricGaugeDimension,alternatingGaugeDimension;
  public final String familyFactor;
  private YukawaChannel(Block a,Block b,ActualAction s,ActualAction p,HomResult h,int sy,int an){first=a;second=b;scalar=s;product=p;tensors=h;symmetricGaugeDimension=sy;alternatingGaugeDimension=an;familyFactor=a==b?"symmetric gauge tensors x Sym^2 K*; alternating gauge tensors x Lambda^2 K*":"general K_first* tensor K_second*; no coefficient prediction";}
 }
 public static final class ScalarYukawa implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final ExteriorModuleFamily parent;public final List<ActualAction> scalarPieces;public final List<YukawaChannel> channels;
  public final ActualAction vector;private final RationalComplex[][][] reality;
  public final int candidateComplexDimension;public final int fixedRealDimension;public final String selection="FULL_VECTOR_CANDIDATE_NOT_SELECTED; W plus W* has conjugate reality, five complex scalar coordinates, including colour triplet; no exotic removal";
  public final boolean faithfulMatterKernelAlsoActsTrivially;
  private ScalarYukawa(ExteriorModuleFamily p,List<ActualAction> ss,List<YukawaChannel> cs,boolean kernel,ActualAction v,RationalComplex[][][] J){parent=p;scalarPieces=Collections.unmodifiableList(ss);channels=Collections.unmodifiableList(cs);int d=0;for(ActualAction a:ss)d+=a.dimension;candidateComplexDimension=d;fixedRealDimension=d;faithfulMatterKernelAlsoActsTrivially=kernel;vector=v;reality=s105Copy(J);}
  public RationalComplex[][][] reality(){return s105Copy(reality);}
  public boolean valid(){return parent!=null&&parent.valid()&&candidateComplexDimension>0;}
 }
 private static int s105SymmetryRank(Session94Field K,HomResult h,int n,int sign){List<RationalComplex[][]> rows=new ArrayList<>();for(RationalComplex[][][] t:h.basis()){RationalComplex[][][] a=K.zeroM(t.length,n*n);for(int r=0;r<t.length;r++)for(int i=0;i<n;i++)for(int j=0;j<n;j++)a[r][i*n+j]=K.scale(K.add(t[r][i*n+j],K.scale(t[r][j*n+i],Qi.of(sign,0))),Qi.of(Rational.of(1,2)));rows.add(s105Flat(a));}return rows.isEmpty()?0:K.rank(rows);}
 public static ScalarYukawa scalarYukawa(ExteriorModuleFamily f){
  if(f==null||!f.valid())throw MathFailure.invalid("actual family required");ActualAction W=f.fundamental;Session94Field K=Session94Field.fromRadicands(W.radicands());int nc=f.parents.colour.action.dimension,nw=f.parents.weak.action.dimension;List<ActualAction> scalars=new ArrayList<>();
  for(int k=0;k<2;k++){int n=k==0?nc:nw,off=k==0?0:nc;RationalComplex[][][] B=K.zeroM(W.dimension,n);for(int i=0;i<n;i++)B[off+i][i]=K.one();ActualAction s=W.restrictTo(B);scalars.add(s);scalars.add(s.dual());}
  List<YukawaChannel> cs=new ArrayList<>();for(int i=0;i<f.blocks.size();i++)for(int j=i;j<f.blocks.size();j++)for(ActualAction scalar:scalars){Block a=f.blocks.get(i),b=f.blocks.get(j);ActualAction product=a.action.tensor(b.action);HomResult h=product.hom(scalar.dual());int sy=0,an=0;if(i==j){sy=s105SymmetryRank(K,h,a.dimension,1);an=s105SymmetryRank(K,h,a.dimension,-1);if(sy+an!=h.dimension)throw MathFailure.invalid("flip eigenspaces must exhaust actual invariant tensors");}cs.add(new YukawaChannel(a,b,scalar,product,h,sy,an));}
  // On W, common kernel is alpha I_C plus beta I_H. The actual (2,0),
  // (1,1), (0,2), (0,0) blocks force alpha^2=alpha beta=beta^2=1
  // on ordinary vacuum; odd (3,1) forces no further sign. Primitive ordinary
  // anomaly line has 3a+2b=0, and the faithful kernel of the even module
  // has alpha=beta=1 (alpha^3 beta^2=1 kills the common -1).
  boolean kernel=f.parents.characters.vacuum==Vacuum.ORDINARY_UNIT&&f.parents.characters.a.size()==1&&f.parents.characters.a.get(0).multiply(BigInteger.valueOf(nc)).add(f.parents.characters.b.get(0).multiply(BigInteger.valueOf(nw))).signum()==0&&nc==3&&nw==2;
  ActualAction vector=sum(Arrays.asList(W,W.dual()),f.even.identity);List<RationalComplex[][][]> grams=new ArrayList<>();for(DivisionModule dm:Arrays.asList(f.parents.colour,f.parents.weak))grams.add(extendField(Session94Field.fromRadicands(dm.action.radicands()),K,dm.hermitianGram()));RationalComplex[][][] h=Session95Holonomy.blockDiag(K,grams),hi=Session95Wedderburn.inv(K,h),J=K.zeroM(2*W.dimension,2*W.dimension);for(int i=0;i<W.dimension;i++)for(int j=0;j<W.dimension;j++){J[i][W.dimension+j]=hi[i][j];J[W.dimension+i][j]=h[j][i];}
  RationalComplex[][][] barJ=K.zeroM(J.length,J.length);for(int i=0;i<J.length;i++)for(int j=0;j<J.length;j++)barJ[i][j]=K.conj(J[i][j]);if(!K.eqM(K.mulM(J,barJ),K.idM(J.length)))throw MathFailure.invalid("scalar reality must square to identity");for(RationalComplex[][][] X:vector.matrices()){RationalComplex[][][] barX=K.zeroM(X.length,X.length);for(int i=0;i<X.length;i++)for(int j=0;j<X.length;j++)barX[i][j]=K.conj(X[i][j]);if(!K.eqM(K.mulM(J,barX),K.mulM(X,J)))throw MathFailure.invalid("actual scalar reality must intertwine all gauge generators");}
  return new ScalarYukawa(f,scalars,cs,kernel,vector,J);
 }
 /** Sectorwise isotypic evaluation. Identification of Hom spaces with one K is
  * SUPPLIED as actual invertible matrices, never inferred from equal integers. */
 public static final class CommonFamilyRequest implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final ExteriorModuleFamily family;public final List<ActualAction> ambient;
  private final List<RationalComplex[][][]> identifications;
  private final List<Rational> coefficientRadicands;
  public List<Rational> radicands(){return coefficientRadicands;}
  public CommonFamilyRequest(ExteriorModuleFamily f,List<ActualAction> a,List<RationalComplex[][][]> maps){if(f==null||!f.valid()||a==null||maps==null||a.size()!=f.blocks.size()||maps.size()!=a.size())throw MathFailure.invalid("all actual sector ambients and common-Hom identification maps required");family=f;List<Rational> joined=new ArrayList<>(f.even.radicands());for(ActualAction x:a){if(x==null||!x.valid())throw MathFailure.invalid("actual ambient required");joined.addAll(x.radicands());}ambient=Collections.unmodifiableList(new ArrayList<>(a));Session94Field K=Session94Field.fromRadicands(joined);if(K.k>6)throw MathFailure.invalid("common-family exact join exceeds six independent radicals");List<Rational> exact=new ArrayList<>();for(BigInteger prime:K.p)exact.add(Rational.of(prime));coefficientRadicands=Collections.unmodifiableList(exact);List<RationalComplex[][][]> ms=new ArrayList<>();for(RationalComplex[][][] m:maps){if(m==null||m.length<1||m.length>64)throw MathFailure.invalid("bounded nonempty common K identification required");for(RationalComplex[][] row:m){if(row==null||row.length!=m.length)throw MathFailure.invalid("square common K identification required");for(RationalComplex[] entry:row){if(entry==null||entry.length!=K.n)throw MathFailure.invalid("actual coefficient masks required");for(RationalComplex x:entry)if(x==null)throw MathFailure.invalid("non-null coefficient required");}}ms.add(s105Copy(m));}identifications=Collections.unmodifiableList(ms);}
  public boolean valid(){return family.valid()&&ambient.size()==family.blocks.size();}
 }
 public static final class CommonFamily implements java.io.Serializable {
  private static final long serialVersionUID=1L;public final CommonFamilyRequest parents;public final List<HomResult> multiplicities;public final int dimension;
  public final String origin="SUPPLIED_AMBIENTS_AND_ALIGNMENT; multiplicity computed by Hom, no native selector or inserted integer credited";
  private final List<RationalComplex[][][]> evaluations;
  private CommonFamily(CommonFamilyRequest q,List<HomResult> h,int n,List<RationalComplex[][][]> ev){parents=q;multiplicities=Collections.unmodifiableList(h);dimension=n;evaluations=ev;}
  public boolean valid(){return parents.valid()&&dimension>0;}
  public List<RationalComplex[][][]> evaluations(){Session94Field K=Session94Field.fromRadicands(parents.radicands());List<RationalComplex[][][]> out=new ArrayList<>();for(RationalComplex[][][] x:evaluations)out.add(s105Copy(x));return out;}
 }
 public static CommonFamily commonFamily(CommonFamilyRequest q){
  if(q==null||!q.valid())throw MathFailure.invalid("complete common-family request required");Session94Field K=Session94Field.fromRadicands(q.radicands());List<HomResult> hs=new ArrayList<>();List<RationalComplex[][][]> ev=new ArrayList<>();int n=-1;
  for(int s=0;s<q.ambient.size();s++){ActualAction original=q.family.blocks.get(s).action,ar=q.ambient.get(s);ActualAction simple=new ActualAction(original.identity,original.algebraId,original.basisConvention,q.radicands(),original.labels(),rebase(original,K),original.dimension),ambient=new ActualAction(ar.identity,ar.algebraId,ar.basisConvention,q.radicands(),ar.labels(),rebase(ar,K),ar.dimension);BranchingResult b=ambient.branch(Collections.singletonList(simple));HomResult h=b.embeddings.get(0);if(n<0)n=h.dimension;if(n<1||h.dimension!=n)throw MathFailure.invalid("sectorwise multiplicities do not admit a common K");RationalComplex[][][] id=q.identifications.get(s);if(id.length!=n||id[0].length!=n||K.rank(id)!=n)throw MathFailure.invalid("actual invertible Hom/K alignment required");List<RationalComplex[][][]> bases=h.basis();RationalComplex[][][] E=K.zeroM(ambient.dimension,simple.dimension*n);for(int j=0;j<n;j++)for(int k=0;k<n;k++)for(int r=0;r<ambient.dimension;r++)for(int c=0;c<simple.dimension;c++)E[r][c*n+j]=K.add(E[r][c*n+j],K.mul(bases.get(k)[r][c],id[k][j]));if(K.rank(E)!=ambient.dimension||ambient.dimension!=simple.dimension*n)throw MathFailure.invalid("evaluation must be full-rank and complete");hs.add(h);ev.add(E);}
  return new CommonFamily(q,hs,n,ev);
 }
 private static Rational rr(BigInteger n){return Rational.of(n);}
 static RationalComplex[][][] extendField(Session94Field old,Session94Field K,RationalComplex[][][] X){
  RationalComplex[][][] Y=K.zeroM(X.length,X[0].length);for(int i=0;i<X.length;i++)for(int j=0;j<X[0].length;j++)for(int m=0;m<old.n;m++)if(!Qi.isZero(X[i][j][m]))Y[i][j]=K.add(Y[i][j],K.scale(K.sqrt(old.radProd(m)),X[i][j][m]));return Y;
 }
 static List<RationalComplex[][][]> rebase(ActualAction a,Session94Field K){
  Session94Field old=Session94Field.fromRadicands(a.radicands());List<RationalComplex[][][]> out=new ArrayList<>();
  for(RationalComplex[][][] X:a.matrices()){
   out.add(extendField(old,K,X));
  }return out;
 }
 static ActualAction sum(List<ActualAction> actions,String parent){
  ActualAction a=actions.get(0);Session94Field K=Session94Field.fromRadicands(a.radicands());int d=0;for(ActualAction x:actions){if(!a.algebraId.equals(x.algebraId)||!a.labels().equals(x.labels())||!a.radicands().equals(x.radicands()))throw MathFailure.invalid("direct sum requires the actual common tuple and field");d+=x.dimension;}
  List<RationalComplex[][][]> out=new ArrayList<>();for(int g=0;g<a.labels().size();g++){RationalComplex[][][] Z=K.zeroM(d,d);int off=0;for(ActualAction x:actions){RationalComplex[][][] X=x.matrices().get(g);for(int i=0;i<x.dimension;i++)for(int j=0;j<x.dimension;j++)Z[off+i][off+j]=X[i][j];off+=x.dimension;}out.add(Z);}
  return new ActualAction(parent,a.algebraId,"ordered direct sum of actual even exterior grades",a.radicands(),a.labels(),out,d);
 }
 private static Rational rational(Session94Field K,RationalComplex[] z){if(!K.inQi(z)||z[0].imaginary.signum()!=0)throw MathFailure.invalid("expected a rational invariant trace");return z[0].real;}
 private static void specialUnitary(DivisionModule a){
  Session94Field K=Session94Field.fromRadicands(a.action.radicands());RationalComplex[][][] h=a.hermitianGram();List<RationalComplex[][]> flat=new ArrayList<>();
  for(RationalComplex[][][] X:a.action.matrices()){
   if(!K.isZero(K.trace(X))||!K.isZeroM(K.addM(K.mulM(K.adj(X),h),K.mulM(h,X))))throw MathFailure.invalid("division action is not traceless anti-Hermitian for its actual metric");flat.add(K.flat(X));
  }
  if(K.rank(flat)!=a.action.dimension*a.action.dimension-1)throw MathFailure.invalid("actual image does not span the special-unitary algebra");
 }
 public static ExteriorModuleFamily construct(Request q){
  if(q==null||!q.valid())throw MathFailure.invalid("produced actual colour and quaternion parents and vacuum character required");specialUnitary(q.colour);specialUnitary(q.weak);
  ActualAction C=q.colour.action,H=q.weak.action;int nc=C.dimension,nw=H.dimension,n=nc+nw,r=q.characters.a.size(),gc=C.labels().size(),gw=H.labels().size();
  if(n>6)throw MathFailure.undefined("bounded even exterior module at most six parent dimensions");
  List<Rational> rs=new ArrayList<>(C.radicands());rs.addAll(H.radicands());Session94Field K=Session94Field.fromRadicands(rs);
  List<RationalComplex[][][]> cm=rebase(C,K),hm=rebase(H,K),wm=new ArrayList<>();List<String> labels=new ArrayList<>();
  for(int g=0;g<gc+gw;g++){
   RationalComplex[][][] X=K.zeroM(n,n);boolean colour=g<gc;int d=colour?nc:nw,off=colour?0:nc;RationalComplex[][][] Y=colour?cm.get(g):hm.get(g-gc);
   for(int i=0;i<d;i++)for(int j=0;j<d;j++)X[off+i][off+j]=Y[i][j];wm.add(X);labels.add((colour?"colour:":"weak:")+(colour?C.labels().get(g):H.labels().get(g-gc)));
  }
  List<Rational> cv=new ArrayList<>();for(int j=0;j<r;j++){
   Rational c=q.characters.vacuum==Vacuum.HALF_DETERMINANT?rr(q.characters.a.get(j).multiply(BigInteger.valueOf(nc)).add(q.characters.b.get(j).multiply(BigInteger.valueOf(nw)))).divide(Rational.of(-2)):rr(q.characters.c.get(j));cv.add(c);
   RationalComplex[][][] X=K.zeroM(n,n);for(int i=0;i<n;i++)X[i][i]=K.of(new RationalComplex(Rational.ZERO,rr(i<nc?q.characters.a.get(j):q.characters.b.get(j))));wm.add(X);labels.add("torus:"+j);
  }
  String parent=C.identity+":"+H.identity+":"+q.characters.vacuum+":"+q.characters.a+":"+q.characters.b+":"+q.characters.c;
  ActualAction W=new ActualAction(parent,"DECLARED_PRODUCT_DIRECT_SUM:"+C.identity+":"+H.identity,"ordered actual colour then weak bases",rs,labels,wm,n);
  List<ActualAction> grades=new ArrayList<>();List<Block> bs=new ArrayList<>();
  for(int k=0;k<=n;k+=2){
   ActualAction E=W.exterior(BigInteger.valueOf(k));List<RationalComplex[][][]> em=E.matrices();for(int j=0;j<r;j++)em.set(gc+gw+j,K.addM(em.get(gc+gw+j),K.scaleM(K.idM(E.dimension),K.of(new RationalComplex(Rational.ZERO,cv.get(j))))));
   E=new ActualAction(W.identity+":"+q.characters.vacuum+":"+cv,W.algebraId,"actual Lambda^"+k+" twisted by explicit vacuum line",rs,labels,em,E.dimension);grades.add(E);
   List<int[]> subsets=Session95Holonomy.subsets(n,k);
   for(int p=0;p<=nc;p++){int t=k-p;if(t<0||t>nw)continue;List<Integer> ids=new ArrayList<>();for(int i=0;i<subsets.size();i++){int count=0;for(int v:subsets.get(i))if(v<nc)count++;if(count==p)ids.add(i);}if(ids.isEmpty())continue;
    RationalComplex[][][] B=K.zeroM(E.dimension,ids.size());for(int j=0;j<ids.size();j++)B[ids.get(j)][j]=K.one();List<Rational> weights=new ArrayList<>();for(int j=0;j<r;j++)weights.add(cv.get(j).add(rr(q.characters.a.get(j)).multiply(Rational.of(p))).add(rr(q.characters.b.get(j)).multiply(Rational.of(t))));bs.add(new Block(p,t,weights,E.restrictTo(B)));
   }
  }
  ActualAction even=sum(grades,parent);List<Rational> grav=new ArrayList<>(),mc=new ArrayList<>(),mw=new ArrayList<>();Rational[][][] cubic=new Rational[r][r][r];
  List<RationalComplex[][][]> all=even.matrices();RationalComplex[][][] csq=K.mulM(cm.get(0),cm.get(0)),hsq=K.mulM(hm.get(0),hm.get(0));
  for(int i=0;i<r;i++){
   Rational g=Rational.ZERO;for(Block b:bs)g=g.add(b.weights.get(i).multiply(Rational.of(b.dimension)));grav.add(g);
   RationalComplex[][][] Q=K.scaleM(all.get(gc+gw+i),K.of(Qi.I.negate()));
   RationalComplex[] ct=K.trace(K.mulM(K.mulM(all.get(0),all.get(0)),Q)),wt=K.trace(K.mulM(K.mulM(all.get(gc),all.get(gc)),Q));
   mc.add(rational(K,K.div(ct,K.scale(K.trace(csq),Qi.of(2,0)))));mw.add(rational(K,K.div(wt,K.scale(K.trace(hsq),Qi.of(2,0)))));
   for(int j=0;j<r;j++)for(int k=0;k<r;k++){Rational x=Rational.ZERO;for(Block b:bs)x=x.add(b.weights.get(i).multiply(b.weights.get(j)).multiply(b.weights.get(k)).multiply(Rational.of(b.dimension)));cubic[i][j][k]=x;}
  }
  // Pontryagin-dual presentation of the complete common central kernel. All state
  // characters enter. For the Spin pullback lambda^2=det W, lambda is retained.
  boolean spin=q.characters.vacuum==Vacuum.HALF_DETERMINANT;int vars=2+r+(spin?1:0);List<BigInteger[]> relations=new ArrayList<>();
  BigInteger[] rel=new BigInteger[vars];Arrays.fill(rel,BigInteger.ZERO);rel[0]=BigInteger.valueOf(nc);relations.add(rel);rel=new BigInteger[vars];Arrays.fill(rel,BigInteger.ZERO);rel[1]=BigInteger.valueOf(nw);relations.add(rel);
  if(spin){rel=new BigInteger[vars];Arrays.fill(rel,BigInteger.ZERO);for(int j=0;j<r;j++)rel[2+j]=q.characters.a.get(j).multiply(BigInteger.valueOf(-nc)).subtract(q.characters.b.get(j).multiply(BigInteger.valueOf(nw)));rel[vars-1]=BigInteger.valueOf(2);relations.add(rel);}
  for(Block b:bs){rel=new BigInteger[vars];Arrays.fill(rel,BigInteger.ZERO);rel[0]=BigInteger.valueOf(b.colourDegree);rel[1]=BigInteger.valueOf(b.weakDegree);for(int j=0;j<r;j++){
    Rational w=spin?rr(q.characters.a.get(j)).multiply(Rational.of(b.colourDegree)).add(rr(q.characters.b.get(j)).multiply(Rational.of(b.weakDegree))):b.weights.get(j);
    if(!w.denominator().equals(BigInteger.ONE))throw MathFailure.invalid("nonintegral standard-cover character");rel[2+j]=w.numerator();
   }if(spin)rel[vars-1]=BigInteger.valueOf(-1);relations.add(rel);}
  BigInteger[][] presentation=new BigInteger[vars][relations.size()];for(int i=0;i<vars;i++)for(int j=0;j<relations.size();j++)presentation[i][j]=relations.get(j)[i];
  List<BigInteger> factors=new IntegerMatrix(presentation).smithInvariantFactors(),torsion=new ArrayList<>();for(BigInteger f:factors)if(f.compareTo(BigInteger.ONE)>0)torsion.add(f);
  return new ExteriorModuleFamily(q,W,even,grades,bs,cv,grav,mc,mw,cubic,torsion,vars-factors.size(),spin?"{(gC,gH,z,lambda):lambda^2=product z_j^(dimC*a_j+dimH*b_j)}; action lambda^-1 Lambda_even; do not identify with standard torus":"SU(dimC) x SU(dimH) x T^r, each z_j period 2pi; vacuum is explicitly "+q.characters.vacuum);
 }
}
