package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual source-real GSM inside the SAME su(3,3), not compact SU5.
 * The e1/A5/Cartan/pair and local determinant sections remain choices.
 * No adjoint-to-fermion or physical-eligibility map is asserted. */
public final class Session116RealGauge {
 private Session116RealGauge(){}
 public static final class Request implements java.io.Serializable {
  public final Session116Fock.Result family;
  public Request(Session116Fock.Result f){need(f!=null&&f.valid(),"actual same-parent E7/Fock family");family=f;}
  public boolean valid(){return family.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="CHOICE_RELATIVE_SOURCE_REAL_GSM_AND_CARTAN_REAL_FAMILY_CARRIER; not physical U/eligibility/commonB; compact SU5 is obstructed in this A5";
  private final RationalComplex[][] s,si,t,ti,reality,signature,normalizer,normalizerInverse;
  private final RationalComplex volume;
  private Result(Request q){parents=q;RationalComplex[][] base=Qi.zero(6,6);
   // H=[[0,iI],[-iI,0]]. Columns u+i v are negative, u-i v positive.
   int[] slots={0,1,0,1,2,2};int[] signs={1,1,-1,-1,-1,1};
   for(int j=0;j<6;j++){base[slots[j]][j]=Qi.ONE;base[3+slots[j]][j]=Qi.of(0,signs[j]);}
   Session114SourcePairStandardModel.PairCore pair=q.family.parents.pair,root=pair;while(root.parents.previous!=null)root=root.parents.previous;
   RationalComplex[][] rootCreator=root.creatorFrame(),rootGram=Qi.mul(Qi.adjoint(rootCreator),rootCreator);
   need(rootGram[0][0].imaginary.signum()==0&&rootGram[0][0].real.signum()>0&&Qi.equal(rootGram,Qi.scale(Qi.identity(5),rootGram[0][0])),"actual conformally orthonormal ROOT creator reference; no hidden square-root/field normalization");
   RationalComplex[][] transported=rootCreator;if(pair.parents.flag.sourceArrow!=null){RationalComplex[][] r=Session112SourceFlag.compactCoordinateMap(),v=Session107FluctuationMap.realMatrix(pair.parents.flag.sourceArrow.vector());transported=Qi.mul(r,Qi.mul(v,Qi.mul(Session107Effective.inverse(r),rootCreator)));}
   normalizer=Qi.zero(5,5);RationalComplex[][] creator=pair.creatorFrame();for(int j=0;j<5;j++){RationalComplex[] c=Qi.solve(transported,Qi.column(creator,j));for(int i=0;i<5;i++)normalizer[i][j]=c[i];}normalizerInverse=Session107Effective.inverse(normalizer);
   for(int i=0;i<5;i++)for(int j=0;j<5;j++)if((i<2)!=(j<2))need(Qi.isZero(normalizer[i][j]),"actual source history preserves labelled weak/colour creator factors");
   RationalComplex[][] ext=Qi.identity(6);for(int i=0;i<5;i++)for(int j=0;j<5;j++)ext[i][j]=normalizer[i][j];s=Qi.mul(base,ext);si=Session107Effective.inverse(s);volume=Session88Clifford.det(s);
   RationalComplex[][] h=Qi.zero(6,6);for(int i=0;i<3;i++){h[i][3+i]=Qi.I;h[3+i][i]=Qi.I.negate();}signature=Qi.mul(Qi.adjoint(s),Qi.mul(h,s));
   RationalComplex[][] gram=Qi.mul(Qi.adjoint(creator),creator),expected=Qi.zero(6,6);for(int i=0;i<5;i++)for(int j=0;j<5;j++)expected[i][j]=gram[i][j].multiply(Qi.of(i<2?-2:2,0)).divide(rootGram[0][0]);expected[5][5]=Qi.of(-2,0);
   need(Qi.equal(signature,expected),"actual transported weak/colour Hermitian form, not an unproved orthonormal target basis");
   t=Qi.zero(32,32);t[0][0]=Qi.ONE;t[31][31]=volume;
   for(int degree:new int[]{2,4}){List<Integer> masks=Session112SourceAlgebra.masks(6,degree);RationalComplex[][] c=compound(s,degree);for(int i=0;i<15;i++)for(int j=0;j<15;j++)t[masks.get(i)&31][masks.get(j)&31]=c[i][j];}
   ti=Session107Effective.inverse(t);reality=Qi.zero(32,32);
   for(int j=0;j<32;j++){Session116Adjoint.Element x=include(Qi.unit(32,j),0),y=q.family.parents.adjoint.source.realConjugate(x);RationalComplex[] c=project(y,0);for(int i=0;i<32;i++)reality[i][j]=c[i];need(Qi.equal(include(c,0).matrix(),y.matrix()),"actual source conjugation preserves this Cartan32; not presumed physical matter");}
   need(Qi.equal(Qi.mul(reality,Qi.conj(reality)),Qi.identity(32)),"derived source-real involution square");
   for(int i=0;i<32;i++)for(int j=0;j<32;j++)if((Integer.bitCount(i)&1)==(Integer.bitCount(j)&1))need(Qi.isZero(reality[i][j]),"actual source conjugation exchanges internal even/odd in this chart");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] chart(){return Qi.copy(s);}public RationalComplex[][] inverseChart(){return Qi.copy(si);}public RationalComplex[][] signature(){return Qi.copy(signature);}
  public RationalComplex[][] creatorNormalizer(){return Qi.copy(normalizer);}public RationalComplex[][] inverseCreatorNormalizer(){return Qi.copy(normalizerInverse);}
  public RationalComplex volume(){return volume;}public RationalComplex[][] exteriorChart(){return Qi.copy(t);}public RationalComplex[][] inverseExteriorChart(){return Qi.copy(ti);}public RationalComplex[][] sourceReality(){return Qi.copy(reality);}
  public Session116Adjoint.Element include(RationalComplex[] v,int family){need(v!=null&&v.length==32,"actual exterior32 coordinates");return parents.family.include(Qi.apply(t,v),family);}
  public RationalComplex[] project(Session116Adjoint.Element x,int family){return Qi.apply(ti,parents.family.project(x,family));}
  /** Complex A4 is su(3,2) in this source chart; only the specified compact GSM subalgebra below is source-real. */
  public Session116Adjoint.Element complexA4(RationalComplex[][] x){Session107TensorLaws.shape(x,5,5);need(Qi.isZero(Qi.trace(x)),"traceless complex A4");RationalComplex[][] b=Qi.zero(6,6);for(int i=0;i<5;i++)for(int j=0;j<5;j++)b[i][j]=x[i][j];return parents.family.parents.adjoint.sl6(Qi.mul(s,Qi.mul(b,si)));}
  public Session116Adjoint.Element lie(RationalComplex[][] weak,RationalComplex[][] colour,Rational theta){return complexA4(creatorLie(weak,colour,theta));}
  public RationalComplex[][] creatorLie(RationalComplex[][] weak,RationalComplex[][] colour,Rational theta){Session107TensorLaws.shape(weak,2,2);Session107TensorLaws.shape(colour,3,3);need(theta!=null&&Qi.isZero(Qi.trace(weak))&&Qi.isZero(Qi.trace(colour))&&Qi.isZero(Qi.add(weak,Qi.adjoint(weak)))&&Qi.isZero(Qi.add(colour,Qi.adjoint(colour))),"actual compact su2/su3 and real hypercharge parameter");RationalComplex[][] x=Qi.zero(5,5);for(int i=0;i<2;i++)for(int j=0;j<2;j++)x[i][j]=weak[i][j];for(int i=0;i<3;i++)for(int j=0;j<3;j++)x[2+i][2+j]=colour[i][j];for(int i=0;i<5;i++)x[i][i]=x[i][i].add(new RationalComplex(Rational.ZERO,theta.multiply(Rational.of(i<2?3:-2))));return Qi.mul(normalizerInverse,Qi.mul(x,normalizer));}
  /** Parameterization (a,b,z)->diag(z^3 a,z^-2 b,1); exact kernel is inherited/proved Z6, not a newly gauged family SU3. */
  public RationalComplex[][] group(RationalComplex[][] a,RationalComplex[][] b,RationalComplex z){Session107TensorLaws.shape(a,2,2);Session107TensorLaws.shape(b,3,3);need(z!=null&&z.multiply(z.conjugate()).equals(Qi.ONE)&&Session88Clifford.det(a).equals(Qi.ONE)&&Session88Clifford.det(b).equals(Qi.ONE)&&Qi.equal(Qi.mul(Qi.adjoint(a),a),Qi.identity(2))&&Qi.equal(Qi.mul(Qi.adjoint(b),b),Qi.identity(3)),"actual SU2/SU3/unit complex phase");RationalComplex[][] u=Qi.identity(6);RationalComplex za=z.multiply(z).multiply(z),zb=z.conjugate().multiply(z.conjugate());for(int i=0;i<2;i++)for(int j=0;j<2;j++)u[i][j]=a[i][j].multiply(za);for(int i=0;i<3;i++)for(int j=0;j<3;j++)u[2+i][2+j]=b[i][j].multiply(zb);RationalComplex[][] ext=Qi.identity(6);for(int i=0;i<5;i++)for(int j=0;j<5;j++)ext[i][j]=normalizerInverse[i][j];RationalComplex[][] exti=Session107Effective.inverse(ext);return Qi.mul(s,Qi.mul(ext,Qi.mul(u,Qi.mul(exti,si))));}
  /** Actual factored adjoint group action on the full SAME E7, not just a six-dimensional label. */
  public Session116Adjoint.Element groupAction(RationalComplex[][] weak,RationalComplex[][] colour,RationalComplex z,Session116Adjoint.Element x){Session116Adjoint.Result a=parents.family.parents.adjoint;a.source.same(x);RationalComplex[][] u=group(weak,colour,z),ui=Session107Effective.inverse(u);List<Session116Adjoint.Element> es=new ArrayList<>();List<RationalComplex> cs=new ArrayList<>();es.add(a.sl6(Qi.mul(u,Qi.mul(a.sl6Coordinates(x),ui))));cs.add(Qi.ONE);es.add(a.sl3(a.sl3Coordinates(x)));cs.add(Qi.ONE);for(int degree:new int[]{2,4}){List<Integer> masks=a.masks(degree);RationalComplex[][] c=compound(u,degree);for(int f=0;f<3;f++){RationalComplex[] v=Qi.zeros(15);for(int j=0;j<15;j++)v[j]=a.coefficient(x,degree,masks.get(j),f);RationalComplex[] w=Qi.apply(c,v);for(int j=0;j<15;j++){es.add(a.evaluate(degree,masks.get(j),f));cs.add(w[j]);}}}return a.source.sum(es,cs.toArray(new RationalComplex[0]));}
  /** Real-linear fixed-family evaluation. This is a derived real carrier, NOT sufficient physical eligibility. */
  public Session116Adjoint.Element realFamily(RationalComplex[] even,int k){need(even!=null&&even.length==16,"complete even16 complex coordinates, no physical species assignment");RationalComplex[] v=Qi.zeros(32);for(int i=0;i<16;i++)v[Session84Base.EVEN[i]]=even[i];RationalComplex[] c=Qi.apply(reality,conjugate(v));for(int i=0;i<32;i++)v[i]=v[i].add(c[i]);return include(v,k);}
  public RationalComplex[] realRetraction(Session116Adjoint.Element x,int k){Session116Adjoint.Result a=parents.family.parents.adjoint;a.source.same(x);need(Qi.equal(a.source.realConjugate(x).matrix(),x.matrix())&&Qi.equal(a.familyProject(x,k).matrix(),x.matrix()),"actual source-real element in the stated Cartan family, not an arbitrary physical domain");RationalComplex[] v=project(x,k),e=Qi.zeros(16);for(int i=0;i<16;i++)e[i]=v[Session84Base.EVEN[i]];return e;}
 }
 static RationalComplex[] conjugate(RationalComplex[] v){RationalComplex[] x=Qi.zeros(v.length);for(int i=0;i<v.length;i++)x[i]=v[i].conjugate();return x;}
 /** Fixed 6-dimensional Lambda2/Lambda4 compounds using the existing exact determinant, never a generic exterior/solver engine. */
 static RationalComplex[][] compound(RationalComplex[][] u,int degree){Session107TensorLaws.shape(u,6,6);need(degree==2||degree==4,"only required fifteen-dimensional compounds");List<Integer> masks=Session112SourceAlgebra.masks(6,degree);RationalComplex[][] out=Qi.zero(15,15);for(int a=0;a<15;a++)for(int b=0;b<15;b++){RationalComplex[][] m=Qi.zero(degree,degree);int i=0;for(int r=0;r<6;r++)if((masks.get(a)&(1<<r))!=0){int j=0;for(int c=0;c<6;c++)if((masks.get(b)&(1<<c))!=0)m[i][j++]=u[r][c];i++;}out[a][b]=Session88Clifford.det(m);}return out;}
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual source-real gauge request");return new Result(q);}
}
