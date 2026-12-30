package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.Rational;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session124LocalJetSupports.*;

/** Complete infinitesimal/displacement algebra of fixed-base, fixed-object single-site real 2x2 blocks.
 * The parameter describes I+K exactly (not a prescribed native differential or update).
 */
public final class Session124LocalBlockAlgebra {
 private Session124LocalBlockAlgebra(){}
 public static final class Result implements Serializable {
  public final Session124LocalJetSupports.Result parent;
  public final int site,admittedParameters,descendedParameters,effectiveAffineDimension,quotientActionDimension,quotientDisplacementDimension,descendedDisplacementDimension;
  public final String scope="DECLARED_FIXED_OBJECT_SINGLE_SITE_DIAGONAL_REAL_2X2_BLOCKS; NO_NATIVE_RESET";
  private final RationalComplex[][] admitted,descended,actions,displacements,descendedDisplacements,projectedOnAffine,quotientProjection;
  private Result(Session124LocalJetSupports.Result s){
   parent=s;site=s.parents.sites().nextSetBit(0);Session124ConfigurationJets.Result a=s.parents.parent;
   int q=a.tangent.source.spinDimension,dr=2*a.orbitQuotientDimension;
   need(q==16,"existing interleaved 16 ordered real 2x2 blocks");
   RationalComplex[][] G=a.basis(Session124ConfigurationJets.Domain.AFFINE_GENERATED);
   RationalComplex[][] E=siteReal(G,site,q), F=siteReal(s.affineBasis(),site,q);
   RationalComplex[][] normals=transposeKernel(F,2*q);
   RationalComplex[][] P=real(quotient(a,horizontalize(a,G)),width(G));quotientProjection=P;
   RationalComplex[][] PF=real(quotient(a,horizontalize(a,s.affineBasis())),width(s.affineBasis()));
   RationalComplex[][] extend=extend(PF,F,2*q);
   int ng=width(E),params=4*q;
   RationalComplex[] vp=Qi.column(a.tangent.source.parents.labels(),site),base=Qi.zeros(2*q);
   for(int j=0;j<q;j++){base[j]=Qi.of(vp[j].real);base[q+j]=Qi.of(vp[j].imaginary);}
   RationalComplex[][] baseAndNormal=Qi.zero(2*q+normals.length*ng,params);
   for(int k=0;k<params;k++){
    int row=row(k,q),col=col(k,q);baseAndNormal[row][k]=base[col];
    for(int i=0;i<normals.length;i++)for(int j=0;j<ng;j++)baseAndNormal[2*q+i*ng+j][k]=normals[i][row].multiply(E[col][j]);
   }
   admitted=Qi.columns(Qi.kernel(baseAndNormal),params);admittedParameters=width(admitted);
   RationalComplex[][] H=Qi.columns(Qi.kernel(P.length==0?Qi.zero(1,ng):P),ng), EH=Qi.mul(E,H);
   RationalComplex[][] extra=Qi.zero(Math.max(1,dr*width(EH)),params);
   for(int k=0;k<params;k++)for(int i=0;i<dr;i++)for(int j=0;j<width(EH);j++)extra[i*width(EH)+j][k]=extend[i][row(k,q)].multiply(EH[col(k,q)][j]);
   descended=admittedParameters==0?Qi.zero(params,0):Qi.mul(admitted,Qi.columns(Qi.kernel(Qi.mul(extra,admitted)),admittedParameters));descendedParameters=width(descended);
   RationalComplex[][] effective=Qi.zero(2*q*ng,admittedParameters);projectedOnAffine=Qi.zero(dr*ng,admittedParameters);
   for(int k=0;k<admittedParameters;k++){
    RationalComplex[][] s0=apply(Qi.column(admitted,k),E,q);vec(effective,k,s0);
    if(dr>0)vec(projectedOnAffine,k,Qi.mul(extend,s0));
   }
   effectiveAffineDimension=Qi.rank(effective);
   displacements=displacements(admitted,E,extend,q);descendedDisplacements=displacements(descended,E,extend,q);
   quotientDisplacementDimension=Qi.rank(displacements);descendedDisplacementDimension=Qi.rank(descendedDisplacements);
   need(quotientDisplacementDimension<=2*s.affineQuotientDimension,"fixed-object variation cannot leave the actual local quotient");
   actions=Qi.zero(dr*dr,descendedParameters);
   if(dr>0){
    RationalComplex[][] EV=Qi.mul(E,rightInverse(P));
    for(int k=0;k<descendedParameters;k++)vec(actions,k,Qi.mul(extend,apply(Qi.column(descended,k),EV,q)));
   }
   quotientActionDimension=Qi.rank(actions);
  }
  public boolean valid(){return parent.valid();}
  /** Ordered entries are (rr, ri, ir, ii) for each labelled spin coordinate. */
  public RationalComplex[][] admittedDisplacementParameters(){return Qi.copy(admitted);}
  public RationalComplex[][] descendedDisplacementParameters(){return Qi.copy(descended);}
  /** Flattened row-major real endomorphisms of the actual realified quotient. */
  public RationalComplex[][] quotientActionBasis(){return image(actions);}
  public RationalComplex[][] attainableQuotientDisplacements(){return Qi.copy(displacements);}
  public RationalComplex[][] attainableDescendedDisplacements(){return Qi.copy(descendedDisplacements);}
 }
 public static Result construct(Session124LocalJetSupports.Result s){
  need(s!=null&&s.valid()&&s.parents.sites().cardinality()==1,"one actual labelled site on the fixed configuration jet parent");return new Result(s);
 }
 public static final class AuditRequest implements Serializable {
  public final Result algebra;public final Session124ResetJetRelation.Result relation;
  public AuditRequest(Result a,Session124ResetJetRelation.Result r){
   need(a!=null&&a.valid()&&r!=null&&r.valid()&&r.parents.before==a.parent.parents.parent&&r.parents.after==r.parents.before,"actual fixed-object relation and matching local algebra");algebra=a;relation=r;
  }
  public boolean valid(){return algebra.valid()&&relation.valid();}
 }
 public static final class Audit implements Serializable {
  public final AuditRequest parents;public final boolean transportsEveryAffineLift,descendsOnAllLifts;
  private final RationalComplex[] parameters;
  private Audit(AuditRequest p){
   parents=p;int n=p.relation.parents.before.tangent.source.vertices;parameters=Qi.zeros(64);
   for(int v=0;v<n;v++){
    Rational[][] J=p.relation.parents.comparator.jacobian(v);
    for(int r=0;r<32;r++)for(int c=0;c<32;c++){
     Rational z=J[r][c].subtract(r==c?Rational.ONE:Rational.ZERO);
     if(v!=p.algebra.site||r/2!=c/2)need(z.signum()==0,"exact identity away from the actual address and prescribed ordered 2x2 shape at that address");
     else parameters[4*(r/2)+2*(r%2)+c%2]=Qi.of(z);
    }
   }
   transportsEveryAffineLift=member(p.algebra.admitted,parameters);
   descendsOnAllLifts=member(p.algebra.descended,parameters);
   need(transportsEveryAffineLift==p.relation.allAdmittedLiftsTransport,"two independent exact affine admission calculations agree");
   need(descendsOnAllLifts==(transportsEveryAffineLift&&p.relation.singleValued),"two independent exact quotient descent calculations agree on all-lift comparators");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[] displacementParameters(){return parameters.clone();}
 }
 public static Audit audit(AuditRequest p){need(p!=null&&p.valid(),"actual locality audit request");return new Audit(p);}
 public static final class CombinationRequest implements Serializable {
  public final List<Result> addresses;
  public CombinationRequest(List<Result> s){
   need(s!=null&&!s.isEmpty()&&s.get(0)!=null,"actual nonempty list of fixed-object address algebras");List<Result> r=new ArrayList<>(s);BitSet seen=new BitSet();
   Session124ConfigurationJets.Result parent=r.get(0).parent.parents.parent;
   for(Result a:r){need(a!=null&&a.valid()&&a.parent.parents.parent==parent&&!seen.get(a.site),"distinct addresses on the identical fixed configuration parent");seen.set(a.site);}addresses=Collections.unmodifiableList(r);
  }
  public boolean valid(){return !addresses.isEmpty();}
 }
 public static final class Combination implements Serializable {
  public final CombinationRequest parents;
  public final int allAdmittedParameters,descendedParameters,quotientActionDimension;
  private final RationalComplex[][] jointlyDescended,quotientActionBasis;
  private Combination(CombinationRequest p){
   parents=p;Result first=p.addresses.get(0);RationalComplex[][] P=first.quotientProjection;int dr=P.length;
   int total=0;for(Result a:p.addresses)total+=a.admittedParameters;allAdmittedParameters=total;
   if(dr==0){jointlyDescended=Qi.identity(total);descendedParameters=total;quotientActionBasis=Qi.zero(0,0);quotientActionDimension=0;return;}
   int ng=width(P);RationalComplex[][] H=Qi.columns(Qi.kernel(P),ng),V=rightInverse(P);
   RationalComplex[][] tests=Qi.zero(Math.max(1,dr*width(H)),total),acts=Qi.zero(dr*dr,total);int k=0;
   for(Result a:p.addresses)for(int j=0;j<a.admittedParameters;j++){
    RationalComplex[] x=Qi.column(a.projectedOnAffine,j);RationalComplex[][] Y=Qi.zero(dr,ng);
    for(int r=0;r<dr;r++)System.arraycopy(x,r*ng,Y[r],0,ng);
    vec(tests,k,Qi.mul(Y,H));vec(acts,k,Qi.mul(Y,V));k++;
   }
   jointlyDescended=Qi.columns(Qi.kernel(tests),total);descendedParameters=width(jointlyDescended);
   quotientActionBasis=total==0?Qi.zero(dr*dr,0):image(Qi.mul(acts,jointlyDescended));quotientActionDimension=Qi.rank(quotientActionBasis);
  }
  public boolean valid(){return parents.valid();}
  /** Columns are simultaneous coefficients in the ordered sites' all-admitted parameter bases. */
  public RationalComplex[][] jointlyDescendedCoefficients(){return Qi.copy(jointlyDescended);}
  public RationalComplex[][] quotientActionBasis(){return Qi.copy(quotientActionBasis);}
 }
 public static Combination combine(CombinationRequest p){need(p!=null&&p.valid(),"actual local addresses for an affine composite");return new Combination(p);}
 private static RationalComplex[][] rightInverse(RationalComplex[][] p){
  int d=p.length,n=width(p);List<Integer> piv=Qi.rref(Qi.copy(p));need(piv.size()==d,"full actual source quotient coordinates");
  List<RationalComplex[]> cols=new ArrayList<>();for(int j:piv)cols.add(Qi.column(p,j));RationalComplex[][] b=Qi.columns(cols,d),I=Qi.identity(d),out=Qi.zero(n,d);
  for(int j=0;j<d;j++){RationalComplex[] c=Qi.solve(b,Qi.column(I,j));for(int h=0;h<d;h++)out[piv.get(h)][j]=c[h];}return out;
 }
 private static boolean member(RationalComplex[][] b,RationalComplex[] z){return contains(b,Qi.columns(Collections.singletonList(z),z.length));}
 private static int row(int k,int q){return k/4+(k%4/2)*q;}
 private static int col(int k,int q){return k/4+(k%2)*q;}
 private static RationalComplex[][] real(RationalComplex[][] b,int c){return b.length==0?Qi.zero(0,2*c):Qi.fromRational(Qi.realify(b));}
 private static RationalComplex[][] siteReal(RationalComplex[][] a,int v,int q){return real(Arrays.copyOfRange(a,v*q,(v+1)*q),width(a));}
 private static RationalComplex[][] transposeKernel(RationalComplex[][] a,int rows){
  if(width(a)==0)return Qi.identity(rows);
  RationalComplex[][] k=Qi.columns(Qi.kernel(Qi.transpose(a)),rows);return Qi.transpose(k);
 }
 private static RationalComplex[][] extend(RationalComplex[][] values,RationalComplex[][] b,int ambient){
  RationalComplex[][] out=Qi.zero(values.length,ambient);int k=width(b);if(k==0||values.length==0)return out;
  List<Integer> rows=Qi.rref(Qi.transpose(b));RationalComplex[][] square=Qi.zero(k,k);
  for(int i=0;i<k;i++)square[i]=b[rows.get(i)].clone();
  for(int i=0;i<k;i++){
   RationalComplex[] s=Qi.apply(values,Qi.solve(square,Qi.column(Qi.identity(k),i)));
   for(int j=0;j<s.length;j++)out[j][rows.get(i)]=s[j];
  }return out;
 }
 private static RationalComplex[][] apply(RationalComplex[] p,RationalComplex[][] e,int q){
  RationalComplex[][] a=Qi.zero(2*q,width(e));for(int k=0;k<p.length;k++){
   int i=row(k,q),j=col(k,q);if(!Qi.isZero(p[k]))for(int h=0;h<width(e);h++)a[i][h]=a[i][h].add(p[k].multiply(e[j][h]));
  }return a;
 }
 private static void vec(RationalComplex[][] a,int col,RationalComplex[][] x){int t=0;for(RationalComplex[] r:x)for(RationalComplex y:r)a[t++][col]=y;}
 private static RationalComplex[][] displacements(RationalComplex[][] p,RationalComplex[][] E,RationalComplex[][] extend,int q){
  List<RationalComplex[]> l=new ArrayList<>();if(extend.length>0)for(int j=0;j<width(p);j++){
   RationalComplex[][] z=Qi.mul(extend,apply(Qi.column(p,j),E,q));for(int k=0;k<width(z);k++)l.add(Qi.column(z,k));
  }return image(Qi.columns(l,extend.length));
 }
}
