package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual canonical source-fold Fourier/domain maps. Neither physical matter
 * admission nor native D_CDT nor a selected three-family quotient is claimed. */
public final class Session117FoldDescent {
 private Session117FoldDescent(){}
 public enum SpinStructure { PERIODIC, ANTIPERIODIC }
 public static final class Request implements java.io.Serializable {
  public final Session109SourceMultiplicity.Cochains source;
  public final Session113Lorentz.Weyl weyl;
  public final SpinStructure spinStructure;
  public final int orientation;
  public final Rational radius;
  public Request(Session109SourceMultiplicity.Cochains s,Session113Lorentz.Weyl w,SpinStructure t,int e,Rational r){
   need(s!=null&&s.valid()&&w!=null&&w.valid()&&t!=null&&r!=null&&r.signum()>0&&(e==1||e==-1),"actual source/Weyl parents, explicit circle spin structure, orientation and positive radius");source=s;weyl=w;spinStructure=t;orientation=e;radius=r;
  }
  public boolean valid(){return source.valid()&&weyl.valid();}
 }
 /** Eight cosine/sine spin rows; each row retains native16 x actual vertices. */
 public static final class Mode implements java.io.Serializable {
  public final Result parent;public final int harmonic;
  private final RationalComplex[][][] coefficients;
  private Mode(Result p,int k,RationalComplex[][][] c){parent=p;harmonic=k;coefficients=copy(c);}
  public RationalComplex[][][] coefficients(){return copy(coefficients);}
 }
 static RationalComplex[][][] copy(RationalComplex[][][] a){RationalComplex[][][] b=new RationalComplex[a.length][][];for(int i=0;i<a.length;i++)b[i]=Qi.copy(a[i]);return b;}
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="CANONICAL_PRODUCT_FOLD_RAW_SOURCE_NORMAL_KERNEL_ONLY; no physical eligibility/rank3/commonB selector, holonomy, potential or native source-operator identification";
  private final RationalComplex[][] g5,parity,zeroBasis;
  private Result(Request q){parents=q;g5=q.weyl.gamma5();parity=Qi.zero(8,8);for(int i=0;i<4;i++)for(int j=0;j<4;j++){parity[i][j]=g5[i][j].multiply(Qi.of(q.orientation,0));parity[4+i][4+j]=parity[i][j].negate();}zeroBasis=kernelInclusion(0);}
  public boolean valid(){return parents.valid();}
  public Rational frequency(int k){need(k>=0,"nonnegative Fourier harmonic");Rational a=parents.spinStructure==SpinStructure.PERIODIC?Rational.ZERO:Rational.of(1,2);return Rational.of(k).add(a).divide(parents.radius);}
  public RationalComplex[][] parity(){return Qi.copy(parity);}
  public RationalComplex[][] projector(int sign){need(sign==1||sign==-1,"actual parity eigenvalue +/-1");return Qi.scale(Qi.add(Qi.identity(8),Qi.scale(parity,Qi.of(sign,0))),Rational.of(1,2));}
  public RationalComplex[][] derivative(int k){Rational n=frequency(k);RationalComplex[][] d=Qi.zero(8,8);for(int i=0;i<4;i++){d[i][4+i]=new RationalComplex(n,Rational.ZERO);d[4+i][i]=d[i][4+i].negate();}return d;}
  public RationalComplex[][] normalMatrix(int k){RationalComplex[][] d=derivative(k),g=Qi.zero(8,8);for(int b=0;b<2;b++)for(int i=0;i<4;i++)for(int j=0;j<4;j++)g[4*b+i][4*b+j]=g5[i][j].negate();return Qi.mul(g,d);}
  /** Complete kernel in a frequency block, including the sine-zero exclusion. */
  public RationalComplex[][] kernelEquations(int k){RationalComplex[][] n=normalMatrix(k),p=Qi.sub(parity,Qi.identity(8)),e=Qi.zero(frequency(k).signum()==0?20:16,8);for(int i=0;i<8;i++){e[i]=n[i].clone();e[8+i]=p[i].clone();}if(e.length==20)for(int i=0;i<4;i++)e[16+i][4+i]=Qi.ONE;return e;}
  public RationalComplex[][] kernelInclusion(int k){return Qi.columns(Qi.kernel(kernelEquations(k)),8);}
  public RationalComplex[][] zeroInclusion(){return Qi.copy(zeroBasis);}
  public int zeroSpinDimension(){return zeroBasis[0].length;}
  public int zeroComplexDimension(){return zeroSpinDimension()*parents.source.dimension;}
  public int rawFamilyMultiplicity(){return parents.source.multiplicity;}
  public RationalComplex[][] bulkGamma(int a){need(a>=0&&a<5,"five Lorentzian bulk Clifford indices");return a==4?Qi.scale(g5,Qi.I):parents.weyl.gamma().get(a);}
  public RationalComplex[][] weylProjector(){return Qi.scale(Qi.add(Qi.identity(4),Qi.scale(g5,Qi.of(parents.orientation,0))),Rational.of(1,2));}
  public RationalComplex[][] chiralityDiracBilinear(){RationalComplex[][] q=weylProjector();return Qi.mul(Qi.adjoint(q),Qi.mul(parents.weyl.gamma().get(0),q));}
  public RationalComplex[][] chiralityChargeBilinear(){RationalComplex[][] q=weylProjector();return Qi.mul(Qi.transpose(q),Qi.mul(parents.weyl.chargeBilinear(),q));}
  public Mode mode(int k,RationalComplex[][][] c){frequency(k);need(c!=null&&c.length==8,"eight factored Fourier spin rows");for(RationalComplex[][] row:c)Session107TensorLaws.shape(row,16,parents.source.multiplicity);if(frequency(k).signum()==0)for(int i=4;i<8;i++)need(Qi.isZero(c[i]),"sine-zero is not an independent Fourier coefficient");return new Mode(this,k,c);}
  private void own(Mode x){need(x!=null&&x.parent==this,"identical actual fold-mode parent");}
  private Mode linear(Mode x,RationalComplex[][] a){own(x);Session107TensorLaws.shape(a,8,8);RationalComplex[][][] out=new RationalComplex[8][][];for(int i=0;i<8;i++){out[i]=Qi.zero(16,parents.source.multiplicity);for(int j=0;j<8;j++)if(!a[i][j].equals(Qi.ZERO))out[i]=Qi.add(out[i],Qi.scale(x.coefficients[j],a[i][j]));}return mode(x.harmonic,out);}
  public Mode parity(Mode x){return linear(x,parity);}
  public Mode project(Mode x,int sign){return linear(x,projector(sign));}
  public Mode normal(Mode x){own(x);return linear(x,normalMatrix(x.harmonic));}
  public Mode derivative(Mode x){own(x);return linear(x,derivative(x.harmonic));}
  public Mode massSquared(Mode x){own(x);return linear(x,Qi.scale(Qi.identity(8),frequency(x.harmonic).pow(2)));}
  public boolean isZero(Mode x){own(x);for(RationalComplex[][] row:x.coefficients)if(!Qi.isZero(row))return false;return true;}
  public boolean equal(Mode x,Mode y){own(x);own(y);if(x.harmonic!=y.harmonic)return false;for(int i=0;i<8;i++)if(!Qi.equal(x.coefficients[i],y.coefficients[i]))return false;return true;}
  /** Coordinates are the computed two (or zero) normal-kernel spin rows. */
  public Mode includeZero(RationalComplex[][][] coordinates){need(coordinates!=null&&coordinates.length==zeroSpinDimension(),"actual computed normal-kernel coordinate domain, not desired family dimension");for(RationalComplex[][] c:coordinates)Session107TensorLaws.shape(c,16,parents.source.multiplicity);RationalComplex[][][] out=new RationalComplex[8][][];for(int i=0;i<8;i++){out[i]=Qi.zero(16,parents.source.multiplicity);for(int j=0;j<coordinates.length;j++)out[i]=Qi.add(out[i],Qi.scale(coordinates[j],zeroBasis[i][j]));}return mode(0,out);}
  public RationalComplex[][][] extractZero(Mode x){own(x);need(x.harmonic==0&&isZero(normal(x))&&equal(project(x,1),x),"actual kept normal-zero mode required");RationalComplex[][][] out=new RationalComplex[zeroSpinDimension()][][];for(int i=0;i<out.length;i++){out[i]=Qi.zero(16,parents.source.multiplicity);for(int j=0;j<8;j++)out[i]=Qi.add(out[i],Qi.scale(x.coefficients[j],zeroBasis[j][i].conjugate()));}return out;}
  /** Actual existing ordinarySpin lift; no new Lorentz/Clifford engine. */
  public Mode spinAction(Mode x,RationalComplex[][] sl2){RationalComplex[][] s=parents.weyl.spinLift(sl2),a=Qi.zero(8,8);for(int k=0;k<2;k++)for(int i=0;i<4;i++)for(int j=0;j<4;j++)a[4*k+i][4*k+j]=s[i][j];return linear(x,a);}
  /** Every constant internal map, not a newly selected physical gauge action. */
  public Mode internal(Mode x,RationalComplex[][] a){own(x);Session107TensorLaws.shape(a,16,16);RationalComplex[][][] c=new RationalComplex[8][][];for(int i=0;i<8;i++)c[i]=Qi.mul(a,x.coefficients[i]);return mode(x.harmonic,c);}
  /** Existing actual source pullback, not a new general path/Frame engine. */
  public Mode pullback(Session109SourceMultiplicity.Restriction r,Result target,Mode x){need(r!=null&&r.valid()&&target!=null&&r.parents.from==parents.source&&r.parents.to==target.parents.source&&parents.weyl==target.parents.weyl&&parents.orientation==target.parents.orientation&&parents.spinStructure==target.parents.spinStructure&&parents.radius.equals(target.parents.radius),"same actual source arrow and identical Weyl/fold equipment");target.own(x);RationalComplex[][][] c=new RationalComplex[8][][];for(int i=0;i<8;i++)c[i]=parents.source.coordinates(r.pullback(target.parents.source.reconstruct(x.coefficients[i])));return mode(x.harmonic,c);}
  public ChargeTensor polarization(Session110Polarization.Result p){need(p!=null&&p.valid()&&p.parent==parents.source.parent,"identical actual source-incidence/polarization parent");return new ChargeTensor(this,p);}
  public List<List<List<RationalComplex[]>>> splitZero(Session114SourceSections.Result sectors,Mode x){need(sectors!=null&&sectors.valid()&&sectors.parents.source==parents.source,"identical actual cochain/sector parent");RationalComplex[][][] c=extractZero(x);List<List<List<RationalComplex[]>>> out=new ArrayList<>();for(RationalComplex[][] row:c)out.add(sectors.split(parents.source.reconstruct(row)));return Collections.unmodifiableList(out);}
 }
 /** Actual native pointwise polarization composed with the folded Lorentz charge
  * form. Coefficients encode an odd exterior2 form, NOT a scalar species law. */
 public static final class ChargeTensor implements java.io.Serializable {
  public final Result parent;public final Session110Polarization.Result polarization;
  private final RationalComplex[][] spin;
  private ChargeTensor(Result p,Session110Polarization.Result b){parent=p;polarization=b;int d=p.zeroSpinDimension();spin=Qi.zero(d,d);RationalComplex[][] c=p.parents.weyl.chargeBilinear();for(int i=0;i<d;i++)for(int j=0;j<d;j++)for(int a=0;a<4;a++)for(int k=0;k<4;k++)spin[i][j]=spin[i][j].add(p.zeroBasis[a][i].multiply(c[a][k]).multiply(p.zeroBasis[k][j]));}
  public RationalComplex[][] spinForm(){return Qi.copy(spin);}
  public RationalComplex[][] internalForm(RationalComplex[] dual){need(dual!=null&&dual.length==10,"actual native vector-dual coefficient domain, not a physical Higgs selector");RationalComplex[][] t=Qi.zero(16,16);List<RationalComplex[][]> bs=polarization.tensor.coefficients();for(int a=0;a<10;a++){need(dual[a]!=null,"exact native vector-dual coefficient");t=Qi.add(t,Qi.scale(bs.get(a),dual[a]));}return t;}
  /** 1/2 theta^T A theta has coefficients A_IJ for I<J; A is antisymmetric. */
  public RationalComplex[][] oddForm(RationalComplex[] dual){RationalComplex[][] t=internalForm(dual),a=Qi.zero(16*spin.length,16*spin.length);for(int r=0;r<spin.length;r++)for(int s=0;s<spin.length;s++)for(int i=0;i<16;i++)for(int j=0;j<16;j++)a[16*r+i][16*s+j]=spin[r][s].multiply(t[i][j]);return a;}
  /** Distinct commuting arguments expose the alternating tensor; physical odd
   * fields use its exterior2 coefficients, not substitution theta=ordinary x. */
  public RationalComplex[] pointwise(RationalComplex[] dual,Mode x,Mode y){RationalComplex[][] t=internalForm(dual);RationalComplex[][][] a=parent.extractZero(x),b=parent.extractZero(y);RationalComplex[] out=Qi.zeros(parent.parents.source.multiplicity);for(int v=0;v<out.length;v++)for(int r=0;r<spin.length;r++)for(int s=0;s<spin.length;s++)if(!spin[r][s].equals(Qi.ZERO))for(int i=0;i<16;i++)for(int j=0;j<16;j++)if(!t[i][j].equals(Qi.ZERO))out[v]=out[v].add(spin[r][s].multiply(a[r][i][v]).multiply(t[i][j]).multiply(b[s][j][v]));return out;}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual canonical-fold request");return new Result(q);}
}
