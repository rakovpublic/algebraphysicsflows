package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual S71 FTS parent; NEW A5/A2 maps, not another exceptional closure engine.
 * Q(i) is the computational field, with extension to C understood.
 * The choice O>=Q(e1), Cartan, bases and determinant sections is equipment.
 * No source-to-fermion map, physical eligibility or common B is asserted.
 */
public final class Session116Adjoint {
 private Session116Adjoint(){}
 public static final class Request implements java.io.Serializable {
  public final String choice="Cayley-Dickson e1; matrix-unit/weight bases; local determinant sections";
  public Request(){}
  public boolean valid(){return true;}
 }
 /** Immutable view of the SAME cached FTS, with no dense structure-constant call. */
 public static final class Parent implements java.io.Serializable {
  private final Session71Families.FTS actual;
  private Parent(){actual=Session71Families.fts();need(actual.e7.dim()==133,"actual inherited FTS E7 dimension");}
  public int dimension(){return actual.e7.dim();}
  public String realForm(){return "source E7(-25), real Albert FTS; complexification over Q(i)";}
  public Element element(RationalComplex[] c){need(c!=null&&c.length==dimension(),"actual E7 coordinates");Rational[] r=new Rational[c.length],s=new Rational[c.length];for(int i=0;i<c.length;i++){need(c[i]!=null,"nonnull coefficient");r[i]=c[i].real;s[i]=c[i].imaginary;}return new Element(this,Qi.add(actual.e7.elem(r),Qi.scale(actual.e7.elem(s),Qi.I)));}
  public Element fromMatrix(RationalComplex[][] a){Session107TensorLaws.shape(a,56,56);RationalComplex[][] r=Qi.scale(Qi.add(a,Qi.conj(a)),Rational.of(1,2)),s=Qi.scale(Qi.sub(a,Qi.conj(a)),Qi.of(0,-1).divide(Qi.of(2,0)));need(actual.e7.contains(r)&&actual.e7.contains(s),"matrix belongs to SAME complexified FTS parent, not foreign E8/type label");return new Element(this,a);}
  public RationalComplex[] coordinates(Element e){same(e);RationalComplex[][] a=e.a;RationalComplex[][] r=Qi.scale(Qi.add(a,Qi.conj(a)),Rational.of(1,2)),s=Qi.scale(Qi.sub(a,Qi.conj(a)),Qi.of(0,-1).divide(Qi.of(2,0)));Rational[] x=actual.e7.coords(r),y=actual.e7.coords(s);RationalComplex[] z=Qi.zeros(x.length);for(int i=0;i<z.length;i++)z[i]=new RationalComplex(x[i],y[i]);return z;}
  public Element sum(List<Element> es,RationalComplex[] c){need(es!=null&&c!=null&&es.size()==c.length,"actual parent-bound linear combination");RationalComplex[][] out=Qi.zero(56,56);for(int i=0;i<c.length;i++){same(es.get(i));need(c[i]!=null,"nonnull coefficient");if(!Qi.isZero(c[i]))out=Qi.add(out,Qi.scale(es.get(i).a,c[i]));}return new Element(this,out);}
  void same(Element e){need(e!=null&&e.parent==this,"identical actual E7 parent");}
  public Element bracket(Element x,Element y){same(x);same(y);return new Element(this,Qi.commutator(x.a,y.a));}
  public Element realConjugate(Element x){same(x);return new Element(this,Qi.conj(x.a));}
 }
 public static final class Element implements java.io.Serializable {
  public final Parent parent;private final RationalComplex[][] a;
  private Element(Parent p,RationalComplex[][] x){parent=p;a=Qi.copy(x);}
  public RationalComplex[][] matrix(){return Qi.copy(a);}
 }
 static RationalComplex[][] unit(int n,int a,int b){RationalComplex[][] x=Qi.zero(n,n);x[a][b]=Qi.ONE;return x;}
 static RationalComplex tr(RationalComplex[][] x,RationalComplex[][] y){RationalComplex s=Qi.ZERO;for(int i=0;i<x.length;i++)for(int j=0;j<x.length;j++)if(!Qi.isZero(x[i][j])&&!Qi.isZero(y[j][i]))s=s.add(x[i][j].multiply(y[j][i]));return s;}
 static RationalComplex[][] combine(List<RationalComplex[][]> b,RationalComplex[] c){RationalComplex[][] o=Qi.zero(b.get(0).length,b.get(0)[0].length);for(int i=0;i<c.length;i++)if(!Qi.isZero(c[i]))o=Qi.add(o,Qi.scale(b.get(i),c[i]));return o;}
 static RationalComplex[][] flatten(List<RationalComplex[][]> b){int n=b.get(0).length,m=b.get(0)[0].length;List<RationalComplex[]> rows=new ArrayList<>();for(int i=0;i<n;i++)for(int j=0;j<m;j++){RationalComplex[] r=Qi.zeros(b.size());for(int k=0;k<b.size();k++)r[k]=b.get(k)[i][j];if(!Qi.isZero(r))rows.add(r);}return rows.toArray(new RationalComplex[0][]);}
 static RationalOctonion oct(int i){Rational[] c=new Rational[8];Arrays.fill(c,Rational.ZERO);c[i]=Rational.ONE;return new RationalOctonion(c);}
 /** Actual octonion derivation equations in 15 skew variables (<=512 rows).
  * Fixing 1,e1 is imposed BEFORE solving; it is not a generation-rank predicate. */
 static List<RationalComplex[][]> octDerivations(){List<RationalComplex[][]> candidates=new ArrayList<>();for(int a=2;a<8;a++)for(int b=a+1;b<8;b++){RationalComplex[][] d=Qi.zero(8,8);d[a][b]=Qi.ONE;d[b][a]=Qi.ONE.negate();candidates.add(d);}List<RationalComplex[]> rows=new ArrayList<>();for(int a=0;a<8;a++)for(int b=0;b<8;b++)for(int k=0;k<8;k++){RationalComplex[] row=Qi.zeros(15);RationalOctonion ab=oct(a).multiply(oct(b));for(int v=0;v<15;v++){RationalComplex[][] d=candidates.get(v);RationalComplex s=Qi.ZERO;for(int l=0;l<8;l++){s=s.add(d[k][l].multiply(Qi.of(ab.coordinate(l))));s=s.subtract(d[l][a].multiply(Qi.of(oct(l).multiply(oct(b)).coordinate(k))));s=s.subtract(d[l][b].multiply(Qi.of(oct(a).multiply(oct(l)).coordinate(k))));}row[v]=s;}if(!Qi.isZero(row))rows.add(row);}need(rows.size()*15<=32768,"factored new derivation kernel bound");List<RationalComplex[]> ker=Qi.kernel(rows.toArray(new RationalComplex[0][]));List<RationalComplex[][]> out=new ArrayList<>();for(RationalComplex[] c:ker)out.add(combine(candidates,c));need(out.size()==8,"derived stabilizer derivations, not supplied dimension");return out;}
 static RationalComplex[][] derivationLift(RationalComplex[][] d){RationalComplex[][] o=Qi.zero(56,56);for(int block:new int[]{2,29})for(int slot:new int[]{3,11,19})for(int i=0;i<8;i++)for(int j=0;j<8;j++)o[block+slot+i][block+slot+j]=d[i][j];return o;}
 static RationalComplex[][] phi(RationalComplex[] c,boolean positive){need(c.length==27,"actual Albert coordinates");RationalComplex[][] o=Qi.zero(56,56);for(int j=0;j<27;j++)if(!Qi.isZero(c[j])){Rational[] e=Session71StructuralChain.unit27(j);RationalComplex[][] m=positive?Session71Families.matrix(x->Session71Families.phi(e,x)):Session71Families.matrix(x->Session71Families.psi(e,x));o=Qi.add(o,Qi.scale(m,c[j]));}return o;}
 /** Complexification h3(Q(e1))->M3(Q(i)), NOT replacement of the real Albert algebra. */
 static RationalComplex[] albertMatrixUnit(int a,int b){RationalComplex[] c=Qi.zeros(27);if(a==b){c[a]=Qi.ONE;return c;}int p=Math.min(a,b),q=Math.max(a,b),slot=p==0?(q==1?3:11):19;c[slot]=Qi.of(Rational.of(1,2));c[slot+1]=Qi.of(0,a<b?-1:1).divide(Qi.of(2,0));return c;}
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final Parent source;
  public final String scope="CHOICE_RELATIVE_COMPLEX_E7_A5_A2_BRANCHING; no physical U, species, fermionic statistics, selected B or native Weyl/mirror law";
  private final RationalComplex[][][][] p=new RationalComplex[3][3][][],q=new RationalComplex[3][3][][];
  private final RationalComplex[][][][] a5=new RationalComplex[6][6][][],a2=new RationalComplex[3][3][][];
  private final List<RationalComplex[][]> oct;
  private RationalComplex[][] triplet,dual;
  private final Map<Integer,RationalComplex[][][]> plus=new TreeMap<>(),minus=new TreeMap<>();
  private final RationalComplex[] pairing=new RationalComplex[64];
  private RationalComplex k5,k2;
  private Result(Request r){parents=r;source=new Parent();
   for(int i=0;i<3;i++)for(int j=0;j<3;j++){RationalComplex[] c=albertMatrixUnit(i,j);p[i][j]=phi(c,true);q[i][j]=phi(c,false);}
   for(int i=0;i<6;i++)for(int j=0;j<6;j++)if(i!=j){if(i<3&&j>=3)a5[i][j]=p[i][j-3];else if(i>=3&&j<3)a5[i][j]=q[i-3][j];else if(i<3)a5[i][j]=Qi.commutator(p[i][0],q[0][j]);else a5[i][j]=Qi.commutator(q[i-3][0],p[0][j-3]);}
   for(int i=0;i<3;i++)a5[i][i]=Qi.commutator(p[i][2],q[2][i]);
   for(int i=3;i<5;i++)a5[i][i]=Qi.add(Qi.commutator(q[i-3][0],p[0][i-3]),a5[0][0]);a5[5][5]=Qi.zero(56,56);
   oct=octDerivations();RationalComplex[][] J=Qi.zero(8,8);for(int j=0;j<8;j++)for(int i=0;i<8;i++)J[i][j]=Qi.of(oct(1).multiply(oct(j)).coordinate(i));
   triplet=Qi.columns(Qi.kernel(Qi.sub(J,Qi.scale(Qi.identity(8),Qi.I))),8);need(triplet[0].length==4,"full octonion i eigenspace includes chosen scalar C line");
   // Discard the C(e1) eigenline; only its invariant orthogonal six-real-dimensional complement.
   RationalComplex[][] six=Qi.zero(6,6);for(int i=0;i<6;i++)for(int j=0;j<6;j++)six[i][j]=J[2+i][2+j];List<RationalComplex[]> tv=new ArrayList<>();for(RationalComplex[] v:Qi.kernel(Qi.sub(six,Qi.scale(Qi.identity(6),Qi.I)))){RationalComplex[] z=Qi.zeros(8);System.arraycopy(v,0,z,2,6);tv.add(z);}triplet=Qi.columns(tv,8);setA2();
   RationalComplex[][] seed=highest(triplet,0);if(!weight(seed,2)){RationalComplex[][] old=triplet;triplet=dual;dual=old;setA2();seed=highest(triplet,0);}need(weight(seed,2),"actual positive piece has Lambda2 defining weights, no 5/bar5 substitution");
   Map<Integer,RationalComplex[][]> b=lower(seed,2);for(Map.Entry<Integer,RationalComplex[][]> e:b.entrySet()){RationalComplex[][][] cols=new RationalComplex[3][][];cols[0]=e.getValue();for(int j=1;j<3;j++)cols[j]=Qi.commutator(a2[j][0],cols[0]);plus.put(e.getKey(),cols);}
   RationalComplex[][] ds=highest(dual,2);need(weight(ds,4),"actual opposite piece is Lambda4/dual");Map<Integer,RationalComplex[][]> db=lower(ds,4);for(Map.Entry<Integer,RationalComplex[][]> e:db.entrySet()){RationalComplex[][][] cols=new RationalComplex[3][][];cols[2]=e.getValue();for(int j=0;j<2;j++)cols[j]=Qi.scale(Qi.commutator(a2[2][j],cols[2]),Qi.of(-1,0));minus.put(e.getKey(),cols);}
   k5=tr(a5[0][1],a5[1][0]);k2=tr(a2[0][1],a2[1][0]);need(!Qi.isZero(k5)&&!Qi.isZero(k2),"faithful trace pairings on actual simple parents");
   for(int mask:plus.keySet()){pairing[mask]=tr(plus.get(mask)[0],minus.get(63^mask)[0]);need(!Qi.isZero(pairing[mask]),"actual opposite-weight trace pairing");}
   // Only NEW source embeddings: no inherited struct()/adjoint/root census.
   for(RationalComplex[][] d:oct)source.fromMatrix(derivationLift(d));
  }
  private void setA2(){RationalComplex[][] gram=Qi.mul(Qi.transpose(triplet),Qi.conj(triplet));dual=Qi.mul(Qi.conj(triplet),Session107Effective.inverse(gram));List<RationalComplex[][]> reps=new ArrayList<>();for(RationalComplex[][] d:oct){RationalComplex[][] rd=Qi.zero(3,3);for(int j=0;j<3;j++){RationalComplex[] c=Qi.solve(triplet,Qi.apply(d,Qi.column(triplet,j)));for(int i=0;i<3;i++)rd[i][j]=c[i];}need(Qi.isZero(Qi.trace(rd)),"traceless actual octonion derivation action");reps.add(rd);}RationalComplex[][] eq=Qi.zero(9,8);for(int k=0;k<8;k++)for(int i=0;i<3;i++)for(int j=0;j<3;j++)eq[3*i+j][k]=reps.get(k)[i][j];for(int i=0;i<3;i++)for(int j=0;j<3;j++){RationalComplex[][] target=unit(3,i,j);if(i==j){if(i==2){a2[i][j]=Qi.zero(56,56);continue;}target[2][2]=Qi.ONE.negate();}RationalComplex[] v=Qi.zeros(9);for(int a=0;a<3;a++)for(int b=0;b<3;b++)v[3*a+b]=target[a][b];a2[i][j]=derivationLift(combine(oct,Qi.solve(eq,v)));}}
  private RationalComplex[][] highest(RationalComplex[][] vectors,int column){List<RationalComplex[][]> cs=new ArrayList<>();for(int slot:new int[]{3,11,19}){RationalComplex[] c=Qi.zeros(27);for(int j=0;j<8;j++)c[slot+j]=vectors[j][column];cs.add(phi(c,true));}List<RationalComplex[]> eq=new ArrayList<>();for(int i=0;i<5;i++){List<RationalComplex[][]> images=new ArrayList<>();for(RationalComplex[][] c:cs)images.add(Qi.commutator(a5[i][i+1],c));eq.addAll(Arrays.asList(flatten(images)));}need(eq.size()*3<=32768,"factored highest-weight kernel bound");List<RationalComplex[]> ns=Qi.kernel(eq.toArray(new RationalComplex[0][]));need(ns.size()==1,"actual unique highest-weight seed");RationalComplex[][] s=combine(cs,ns.get(0));need(!Qi.isZero(s),"nonzero actual source seed");return s;}
  private boolean weight(RationalComplex[][] s,int degree){for(int i=0;i<5;i++)if(!Qi.equal(Qi.commutator(a5[i][i],s),Qi.scale(s,Qi.of(i<degree?1:0,0))))return false;return true;}
  private Map<Integer,RationalComplex[][]> lower(RationalComplex[][] seed,int degree){Map<Integer,RationalComplex[][]> o=new TreeMap<>();int h=(1<<degree)-1;o.put(h,seed);ArrayDeque<Integer> todo=new ArrayDeque<>();todo.add(h);while(!todo.isEmpty()){int m=todo.remove();for(int i=0;i<5;i++)if((m&(1<<i))!=0&&(m&(1<<(i+1)))==0){int n=m^(1<<i)^(1<<(i+1));RationalComplex[][] v=Qi.commutator(a5[i+1][i],o.get(m));if(o.containsKey(n))need(Qi.equal(o.get(n),v),"actual lowering-path agreement");else{o.put(n,v);todo.add(n);}}}need(o.size()==15,"all fifteen actual exterior weight lines constructed");return o;}
  public boolean valid(){return source.dimension()==133;}
  public Element sl6(RationalComplex[][] x){Session107TensorLaws.shape(x,6,6);need(Qi.isZero(Qi.trace(x)),"traceless defining sl6 matrix");RationalComplex[][] o=Qi.zero(56,56);for(int i=0;i<6;i++)for(int j=0;j<6;j++)if(!Qi.isZero(x[i][j]))o=Qi.add(o,Qi.scale(a5[i][j],x[i][j]));return new Element(source,o);}
  public Element sl3(RationalComplex[][] x){Session107TensorLaws.shape(x,3,3);need(Qi.isZero(Qi.trace(x)),"traceless generation sl3 matrix");RationalComplex[][] o=Qi.zero(56,56);for(int i=0;i<3;i++)for(int j=0;j<3;j++)if(!Qi.isZero(x[i][j]))o=Qi.add(o,Qi.scale(a2[i][j],x[i][j]));return new Element(source,o);}
  public Element evaluate(int degree,int mask,int family){need((degree==2||degree==4)&&Integer.bitCount(mask)==degree&&mask<64&&mask>=0&&family>=0&&family<3,"actual exterior/generation weight line");return new Element(source,(degree==2?plus:minus).get(mask)[family]);}
  public RationalComplex[][] sl6Coordinates(Element e){source.same(e);return simpleCoordinates(e.a,a5,6,k5);}
  public RationalComplex[][] sl3Coordinates(Element e){source.same(e);return simpleCoordinates(e.a,a2,3,k2);}
  private RationalComplex[][] simpleCoordinates(RationalComplex[][] x,RationalComplex[][][][] basis,int n,RationalComplex k){RationalComplex[][] c=Qi.zero(n,n);RationalComplex last=Qi.ZERO;for(int i=0;i<n-1;i++){c[i][i]=tr(x,basis[i][i]).divide(k);last=last.subtract(c[i][i]);}last=last.divide(Qi.of(n,0));c[n-1][n-1]=last;for(int i=0;i<n-1;i++)c[i][i]=c[i][i].add(last);for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(i!=j)c[i][j]=tr(x,basis[j][i]).divide(k);return c;}
  /** Coefficient retraction paired against the ACTUAL opposite summand. */
  public RationalComplex coefficient(Element e,int degree,int mask,int f){source.same(e);need(f>=0&&f<3,"generation coordinate");if(degree==2){need(plus.containsKey(mask),"Lambda2 mask");return tr(e.a,minus.get(63^mask)[f]).divide(pairing[mask]);}need(degree==4&&minus.containsKey(mask),"Lambda4 mask");return tr(e.a,plus.get(63^mask)[f]).divide(pairing[63^mask]);}
  public Element reconstruct(Element e){source.same(e);RationalComplex[][] o=Qi.add(sl6(sl6Coordinates(e)).a,sl3(sl3Coordinates(e)).a);for(int d:new int[]{2,4})for(int mask:(d==2?plus:minus).keySet())for(int f=0;f<3;f++)o=Qi.add(o,Qi.scale(evaluate(d,mask,f).a,coefficient(e,d,mask,f)));return new Element(source,o);}
  public Element familyProject(Element e,int k){source.same(e);need(k>=0&&k<3,"Cartan-labelled family direction");RationalComplex[][] o=Qi.zero(56,56);for(int d:new int[]{2,4})for(int mask:(d==2?plus:minus).keySet())o=Qi.add(o,Qi.scale(evaluate(d,mask,k).a,coefficient(e,d,mask,k)));RationalComplex[][] c=sl3Coordinates(e),r=Qi.zero(3,3);int i=(k+1)%3,j=(k+2)%3;r[i][j]=c[i][j];r[j][i]=c[j][i];return new Element(source,Qi.add(o,sl3(r).a));}
  public Element complementProject(Element e){source.same(e);RationalComplex[][] c=sl3Coordinates(e);for(int i=0;i<3;i++)for(int j=0;j<3;j++)if(i!=j)c[i][j]=Qi.ZERO;return new Element(source,Qi.add(sl6(sl6Coordinates(e)).a,sl3(c).a));}
  public Element generationRoot(int i,int j){need(i>=0&&i<3&&j>=0&&j<3&&i!=j,"generation root, not colour A2");return sl3(unit(3,i,j));}
  /** An actual supplied inner change of Cartan/weight lines, NOT a native source arrow. */
  public Element generationRootChange(int i,int j,RationalComplex t,Element x){source.same(x);RationalComplex[][] n=generationRoot(i,j).a;need(Qi.isZero(Qi.mul(n,n)),"actual faithful56 root nilpotency");RationalComplex[][] u=Qi.add(Qi.identity(56),Qi.scale(n,t)),v=Qi.sub(Qi.identity(56),Qi.scale(n,t));return new Element(source,Qi.mul(u,Qi.mul(x.a,v)));}
  public Element generationWeyl(int i,int j,Element x){return generationRootChange(i,j,Qi.ONE,generationRootChange(j,i,Qi.ONE.negate(),generationRootChange(i,j,Qi.ONE,x)));}
  /** Coordinates of Hom_sl6(Lambda2 W6,g7), determined by evaluation at e0 wedge e1. */
  public Multiplicity hom(RationalComplex[] c){need(c!=null&&c.length==3,"coordinates in the DERIVED three-dimensional Hom, not physical eligibility");return new Multiplicity(this,c);}
  public RationalComplex[][] definingRealInvolution(RationalComplex[][] x){Session107TensorLaws.shape(x,6,6);RationalComplex[][] h=Qi.zero(6,6);for(int i=0;i<3;i++){h[i][3+i]=Qi.I;h[3+i][i]=Qi.I.negate();}return Qi.scale(Qi.mul(h,Qi.mul(Qi.adjoint(x),h)),Qi.of(-1,0));}
  public RationalComplex[][] generationRealInvolution(RationalComplex[][] x){Session107TensorLaws.shape(x,3,3);RationalComplex[][] h=Qi.mul(Qi.adjoint(triplet),triplet);return Qi.scale(Qi.mul(Session107Effective.inverse(h),Qi.mul(Qi.adjoint(x),h)),Qi.of(-1,0));}
  public List<Integer> masks(int d){need(d==2||d==4,"degree2/4");return Collections.unmodifiableList(new ArrayList<>((d==2?plus:minus).keySet()));}
  public List<RationalComplex[][]> octonionDerivations(){return Session107Operator.copy(oct);}
  public RationalComplex[][] octonionTriplet(){return Qi.copy(triplet);}
  public RationalComplex[][] octonionDual(){return Qi.copy(dual);}
 }
 public static final class Multiplicity implements java.io.Serializable {
  public final Result parent;private final RationalComplex[] c;
  private Multiplicity(Result p,RationalComplex[] x){parent=p;c=x.clone();for(RationalComplex z:c)need(z!=null,"nonnull Hom coordinates");}
  public RationalComplex[] coordinates(){return c.clone();}
  public Element apply(RationalComplex[] exterior15){need(exterior15!=null&&exterior15.length==15,"Lambda2 W6 coordinates in actual mask order");RationalComplex[][] x=Qi.zero(56,56);int j=0;for(int mask:parent.masks(2)){for(int f=0;f<3;f++)x=Qi.add(x,Qi.scale(parent.evaluate(2,mask,f).a,exterior15[j].multiply(c[f])));j++;}return new Element(parent.source,x);}
  public Multiplicity generationAction(RationalComplex[][] x){Session107TensorLaws.shape(x,3,3);need(Qi.isZero(Qi.trace(x)),"generation sl3 action");return parent.hom(Qi.apply(x,c));}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"S116 declared algebraic choice, no physical eligibility switch");return new Result(q);}
}
