package mathematics.jordan;

import mathematics.numbers.*;
import mathematics.linear.*;
import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;
import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/** Target-free source geometry. This constructor has NO Dirac/algebra input.
 * Every coordinate is in the EXISTING native Clifford vector carrier. */
public final class Session112SourceFlag {
 private Session112SourceFlag(){}
 public enum Marking { PROJECTIVE_RAYS, FIRST_VECTOR_SECOND_RAY, BOTH_VECTORS, ANNIHILATOR_FLAG }
 public static final class Request implements java.io.Serializable {
  public final Session89Local.LocalAction edge;public final Marking marking;
  public Request(Session89Local.LocalAction e,Marking m){need(e!=null&&e.valid()&&m!=null,"actual oriented A1 source parent and explicit marking reading");edge=e;marking=m;}
  public boolean valid(){return edge.valid();}
 }
 static RationalComplex[][] cols(List<RationalComplex[]> a){return Qi.columns(a,10);}
 static RationalComplex[][] projector(RationalComplex[][] a){return Qi.mul(a,Qi.mul(Session107Effective.inverse(Qi.mul(Qi.adjoint(a),a)),Qi.adjoint(a)));}
 static RationalComplex[][] sigma(RationalComplex[][] a){RationalComplex[][] b=Qi.zero(10,a[0].length);for(int j=0;j<a[0].length;j++){RationalComplex[] v=Session88Clifford.sigma(Qi.column(a,j));for(int i=0;i<10;i++)b[i][j]=v[i];}return b;}
 /** Coordinates r_2j=e_j+e_(j+5), r_(2j+1)=i(e_j-e_(j+5)).
  * q(r_a,r_b)=2delta_ab, exactly the existing compact Clifford generators. */
 public static RationalComplex[][] compactCoordinateMap(){RationalComplex[][] r=Qi.zero(10,10);for(int j=0;j<5;j++){r[j][2*j]=r[j+5][2*j]=Qi.ONE;r[j][2*j+1]=Qi.I;r[j+5][2*j+1]=Qi.I.negate();}return r;}
 public static final class Flag implements java.io.Serializable {
  public final Request parents;public final Flag previous;public final Session111SourceReduction.Result sourceArrow;
  public final int firstRank,intersectionRank,complementRank,realPlaneRank;
  public final String orientationConvention="H_p=-1 on L_p; J_A1=iH_p; realification e->e+sigma(e) intertwines J_A1 with -i on E";
  public final String framingStatus="MARKING_IS_DECLARED_READING; LocalAction stores vectors after representative/orthogonalization choices, not physical phase selection";
  private final RationalComplex[] p,q,orth;
  private final RationalComplex[][] l,n,e,h,j,real,other,metric;
  private final RationalMatrix compactPlane;
  private Flag(Request r,Flag prev,Session111SourceReduction.Result arrow,RationalComplex[] pp,RationalComplex[] qq){
   parents=r;previous=prev;sourceArrow=arrow;p=pp.clone();q=qq.clone();orth=Session88Clifford.orth(p,q);
   Sp lp=Session88Clifford.Lof(p),lo=Session88Clifford.Lof(orth),raw=Session88Clifford.Lof(q);firstRank=lp.dim();
   need(firstRank==5&&lo.dim()==5&&raw.dim()==5,"supplied A1 endpoints must be nonzero pure spinors; no wrong-grade parent");
   Sp common=cap(lp,lo);n=cols(Session88Clifford.gs(common.vecs()));intersectionRank=common.dim();
   // Definition: E=L_p cap N^perp_h, using the source Hermitian metric only.
   List<RationalComplex[]> ext=new ArrayList<>(Session88Clifford.gs(common.vecs()));ext.addAll(lp.vecs());List<RationalComplex[]> orthogonal=Session88Clifford.gs(ext);
   l=cols(lp.vecs());e=cols(new ArrayList<>(orthogonal.subList(intersectionRank,orthogonal.size())));complementRank=e[0].length;
   need(intersectionRank==3&&complementRank==2,"actual supplied oriented A1 consequences: common annihilator rank3 and complement rank2");
   need(Session89Local.sameSp(cap(lp,raw),common),"original endpoint and orthogonalized pencil have same common annihilator");
   h=Session88Clifford.grading(lp);need(Qi.equal(Qi.mul(h,h),Qi.identity(10)),"source grading involution");
   RationalComplex[][] swap=Qi.zero(10,10);for(int k=0;k<10;k++)swap[k][(k+5)%10]=Qi.ONE;
   need(Qi.isZero(Qi.add(Qi.mul(swap,Qi.conj(h)),Qi.mul(h,swap))),"sigma H_p=-H_p sigma; sigma is ANTILINEAR");
   real=fixedBasis(e);other=fixedBasis(n);realPlaneRank=Qi.rank(real);j=Qi.scale(h,Qi.I);metric=Qi.mul(Qi.transpose(real),Qi.mul(Session88Clifford.Q(),real));
   need(Qi.equal(sigma(real),real)&&Qi.equal(sigma(other),other),"actual fixed real forms");
   need(Qi.rank(Qi.mul(projector(real),sigma(real)))==realPlaneRank,"sigma stable complexification");
   need(Qi.rank(join(e,sigma(e)))==realPlaneRank&&realPlaneRank==2*complementRank,"fixed real plane complexifies to E+sigmaE");
   need(Qi.isZero(Qi.mul(Qi.transpose(real),Qi.mul(Session88Clifford.Q(),other)))&&Qi.rank(join(real,other))==10,"orthogonal full compact-real reconstruction");
   need(Qi.isZero(Qi.add(Qi.mul(j,Qi.mul(j,real)),real))&&Qi.equal(sigma(Qi.mul(j,real)),Qi.mul(j,real)),"iH preserves real form and squares to minus1");
   need(Qi.isZero(Qi.add(Qi.mul(Qi.transpose(j),Session88Clifford.Q()),Qi.mul(Session88Clifford.Q(),j))),"metric compatible source complex structure");
   for(int k=0;k<metric.length;k++){need(metric[k][k].imaginary.signum()==0&&metric[k][k].real.signum()>0,"positive exact compact real metric");for(int t=0;t<metric.length;t++)if(k!=t)need(Qi.isZero(metric[k][t]),"orthogonal realification basis");}
   RationalComplex[][] coordinates=Qi.mul(Session88Clifford.inverse(compactCoordinateMap()),real);need(Qi.isRational(coordinates),"actual Clifford-real coordinate map");Rational[][] rr=Session106Geometry.zeros(10,realPlaneRank);for(int a=0;a<10;a++)for(int b=0;b<realPlaneRank;b++)rr[a][b]=coordinates[a][b].real;compactPlane=new RationalMatrix(rr);
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[] first(){return p.clone();}public RationalComplex[] originalSecond(){return q.clone();}public RationalComplex[] orthogonalSecond(){return orth.clone();}
  public RationalComplex[][] firstAnnihilator(){return Qi.copy(l);}public RationalComplex[][] intersection(){return Qi.copy(n);}public RationalComplex[][] complement(){return Qi.copy(e);}public RationalComplex[][] grading(){return Qi.copy(h);}public RationalComplex[][] complexStructure(){return Qi.copy(j);}public RationalComplex[][] realBasis(){return Qi.copy(real);}public RationalComplex[][] otherRealBasis(){return Qi.copy(other);}public RationalComplex[][] realMetric(){return Qi.copy(metric);}public RationalMatrix compactBasis(){return compactPlane;}
 }
 static RationalComplex[][] join(RationalComplex[][] a,RationalComplex[][] b){List<RationalComplex[]> c=new ArrayList<>();for(int i=0;i<a[0].length;i++)c.add(Qi.column(a,i));for(int i=0;i<b[0].length;i++)c.add(Qi.column(b,i));return cols(c);}
 static RationalComplex[][] fixedBasis(RationalComplex[][] a){List<RationalComplex[]> out=new ArrayList<>();for(int k=0;k<a[0].length;k++){RationalComplex[] x=Qi.column(a,k),s=Session88Clifford.sigma(x);out.add(Qi.add(x,s));out.add(Qi.scale(Qi.sub(x,s),Qi.I));}return cols(out);}
 /** Orthogonal-pair reversal, not reversal of the original nonorthogonal rays.
  * The result retains its source Flag rather than forging a reversed LocalAction. */
 public static final class Reversal implements java.io.Serializable {
  public final Flag parent;
  public final String scope="Actual orthogonal pencil endpoints exchanged; original nonorthogonal endpoint history retained only in parent; no physical orientation selector";
  private final RationalComplex[][] annihilator,complement,grading,complex;
  private Reversal(Flag f){parent=f;annihilator=cols(Session88Clifford.Lof(f.orth).vecs());
   Sp common=cap(Session88Clifford.Lof(f.p),Session88Clifford.Lof(f.orth));
   need(Session89Local.sameSp(common,span(10,columnsList(f.n))),"same actual reversal intersection");
   complement=sigma(f.e);grading=Session88Clifford.grading(Session88Clifford.Lof(f.orth));complex=Qi.scale(grading,Qi.I);
   need(Qi.isZero(Qi.sub(Qi.mul(projector(annihilator),join(f.n,complement)),join(f.n,complement))),"L_qperp=N+sigma(E)");
   need(Qi.isZero(Qi.add(Qi.mul(complex,f.real),Qi.mul(f.j,f.real))),"orthogonal reversal negates J on the SAME real four-plane");
   need(Qi.equal(projector(join(complement,sigma(complement))),projector(f.real)),"orthogonal reversal preserves real plane complexification");
  }
  public boolean valid(){return parent.valid();}
  public RationalComplex[] first(){return parent.orthogonalSecond();}public RationalComplex[] second(){return parent.first();}
  public RationalComplex[][] annihilator(){return Qi.copy(annihilator);}public RationalComplex[][] complement(){return Qi.copy(complement);}
  public RationalComplex[][] grading(){return Qi.copy(grading);}public RationalComplex[][] complexStructure(){return Qi.copy(complex);}
 }
 static List<RationalComplex[]> columnsList(RationalComplex[][] a){List<RationalComplex[]> out=new ArrayList<>();for(int i=0;i<a[0].length;i++)out.add(Qi.column(a,i));return out;}
 public static Reversal reverseOrthogonal(Flag f){need(f!=null&&f.valid(),"actual source flag for orthogonal reversal");return new Reversal(f);}
 public static Flag construct(Request r){need(r!=null&&r.valid(),"actual source flag request");Session89Local.LocalAction a=r.edge;Session85Complex.Cx cx=Session88Clifford.cx(a.complex);RationalComplex[] p=cx.V.get(a.x).p,q=cx.V.get(a.y).p;if(a.orientation==1){RationalComplex[] old=p;p=Session88Clifford.orth(old,q);q=old;}need(Qi.equal(Session89Local.s105Full(a.sourceSpinor()),p)&&Qi.equal(Session89Local.s105Full(a.targetSpinor()),Session88Clifford.orth(p,q)),"actual oriented LocalAction representative parents, not equal dimensions");return new Flag(r,null,null,p,q);}
 /** Same actual pencil, exact nonzero rescalings. Never overwrite endpoint history. */
 public static Flag representative(Flag f,RationalComplex a,RationalComplex b,RationalComplex c){need(f!=null&&f.valid()&&a!=null&&b!=null&&c!=null&&!Qi.isZero(a)&&!Qi.isZero(b),"nonzero permitted pencil representative scalars");return new Flag(f.parents,f,null,Qi.scale(f.p,a),Qi.add(Qi.scale(f.q,b),Qi.scale(f.p,c)));}
 /** Strips representative choices but never traverses a source transport arrow. */
 private static Flag pencilAnchor(Flag f){while(f.previous!=null&&f.sourceArrow==null)f=f.previous;return f;}
 public record ReadingRequest(Flag from,Flag to) implements java.io.Serializable {
  public ReadingRequest { need(samePencil(from,to),"same actual pencil anchor for representative comparison"); }
  private static boolean samePencil(Flag f,Flag t){return f!=null&&t!=null&&f.valid()&&t.valid()&&pencilAnchor(f)==pencilAnchor(t);}
  public boolean valid(){return samePencil(from,to);}
 }
 public static final class ReadingComparison implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final ReadingRequest parents;
  public final Flag anchor;
  /** Relative marks obey p'=a p and q'=b q+c p. */
  public final RationalComplex a,b,c;
  public final String scope="REPRESENTATIVE COMPARISON ON THE IDENTICAL SUPPLIED PENCIL; no physical marking or event";
  private ReadingComparison(ReadingRequest r){
   parents=r;anchor=pencilAnchor(r.from());
   var x=r.from();var y=r.to();
   var p=x.first();var q=x.originalSecond();var up=y.first();var uq=y.originalSecond();
   int i=0;while(i<p.length&&Qi.isZero(p[i]))i++;
   need(i<p.length,"nonzero first mark");
   int j=0;while(j<p.length&&Qi.isZero(p[i].multiply(q[j]).subtract(p[j].multiply(q[i]))))j++;
   need(j<p.length,"independent ordered endpoint marks");
   var det=p[i].multiply(q[j]).subtract(p[j].multiply(q[i]));
   a=up[i].divide(p[i]);
   b=p[i].multiply(uq[j]).subtract(p[j].multiply(uq[i])).divide(det);
   c=uq[i].multiply(q[j]).subtract(uq[j].multiply(q[i])).divide(det);
   need(!Qi.isZero(a)&&!Qi.isZero(b)&&Qi.equal(up,Qi.scale(p,a))&&Qi.equal(uq,Qi.add(Qi.scale(q,b),Qi.scale(p,c))),
    "invertible triangular representative relation on the identical pencil");
   need(Qi.equal(projector(x.firstAnnihilator()),projector(y.firstAnnihilator()))
     &&Qi.equal(projector(x.intersection()),projector(y.intersection())),"actual first and common annihilator flag unchanged");
   need(Qi.equal(y.orthogonalSecond(),Qi.scale(x.orthogonalSecond(),b)),"orthogonalized second mark removes first-direction addition");
  }
  public boolean preserves(Marking reading){return switch(reading){
   case PROJECTIVE_RAYS -> Qi.isZero(c);
   case FIRST_VECTOR_SECOND_RAY -> a.equals(Qi.ONE)&&Qi.isZero(c);
   case BOTH_VECTORS -> a.equals(Qi.ONE)&&b.equals(Qi.ONE)&&Qi.isZero(c);
   case ANNIHILATOR_FLAG -> true;
  };}
  public boolean preservesDeclaredReading(){return preserves(parents.from().parents.marking);}
  public boolean valid(){return parents.valid()&&anchor==pencilAnchor(parents.from());}
 }
 public static ReadingComparison compareReading(ReadingRequest p){need(p!=null&&p.valid(),"valid actual pencil reading comparison");return new ReadingComparison(p);}
 public record ReadingCompositionRequest(ReadingComparison first,ReadingComparison second) implements java.io.Serializable {
  public ReadingCompositionRequest { need(composable(first,second),"same actual intermediate representative for reading composition"); }
  private static boolean composable(ReadingComparison f,ReadingComparison s){
   return f!=null&&s!=null&&f.valid()&&s.valid()&&f.parents.to()==s.parents.from();
  }
  public boolean valid(){return composable(first,second);}
 }
 public static final class ReadingComposition implements java.io.Serializable {
  private static final long serialVersionUID=1L;
  public final ReadingCompositionRequest parents;
  public final ReadingComparison direct;
  private ReadingComposition(ReadingCompositionRequest r){
   parents=r;
   var f=r.first();var s=r.second();
   direct=compareReading(new ReadingRequest(f.parents.from(),s.parents.to()));
   need(direct.a.equals(s.a.multiply(f.a))&&direct.b.equals(s.b.multiply(f.b))
     &&direct.c.equals(s.b.multiply(f.c).add(s.c.multiply(f.a))),"ordered triangular composition equals direct coordinates");
  }
  public boolean valid(){return parents.valid()&&direct.valid()&&direct.parents.from()==parents.first().parents.from()
    &&direct.parents.to()==parents.second().parents.to();}
 }
 public static ReadingComposition composeReading(ReadingCompositionRequest p){
  need(p!=null&&p.valid(),"valid actual intermediate representative for reading composition");return new ReadingComposition(p);
 }
 public static final class ComparisonRequest implements java.io.Serializable {
  public final Flag flag;public final Session111SourceInteraction.Result equipped;
  public ComparisonRequest(Flag f,Session111SourceInteraction.Result d){need(f!=null&&f.valid()&&d!=null&&d.valid(),"independently built flag and equipped D parent");need(f.parents.edge==d.audit.target.parent.lift().generated().parents.comparison.parents.edge,"same actual native A1 comparison parent, not dimensions or hashes");flag=f;equipped=d;}
  public boolean valid(){return flag.valid()&&equipped.valid();}
 }
 public static final class Comparison implements java.io.Serializable {
  public final ComparisonRequest parents;public final int intersectionDimension;public final boolean equalPlanes;
  public final String removedPremise="Only if equality holds: the source real four-plane is constructed before the supplied lift. The lift/bimodule/physical marking themselves are NOT selected.";
  private final RationalMatrix sourceToEquipped;
  private Comparison(ComparisonRequest r){parents=r;RationalMatrix a=r.flag.compactBasis(),b=r.equipped.audit.admittedBasis();List<RationalVector> both=new ArrayList<>();for(int i=0;i<a.columns();i++)both.add(a.column(i));for(int i=0;i<b.columns();i++)both.add(b.column(i));RationalMatrix sum=Session111SourceReduction.mat(both,10);intersectionDimension=a.rank()+b.rank()-sum.rank();equalPlanes=intersectionDimension==a.rank()&&intersectionDimension==b.rank();
   // Actual gamma diagram identifies the compact source coordinates and D111's native vector.
   List<RationalComplex[][]> gs=Session111SourceReduction.clifford();RationalComplex[][] R=compactCoordinateMap();for(int k=0;k<10;k++)need(Qi.equal(Session89Local.gamma32(Qi.column(R,k)),gs.get(k)),"actual native vector/Clifford coordinate diagram");sourceToEquipped=equalPlanes?b.pseudoinverse().multiply(a):null;
  }
  public boolean valid(){return parents.valid();}public RationalMatrix coordinates(){return sourceToEquipped;}
 }
 public static Comparison compare(ComparisonRequest r){need(r!=null&&r.valid(),"actual source/equipped comparison");return new Comparison(r);}
 public static final class ArrowRequest implements java.io.Serializable {
  public final Flag previous;public final Session111SourceReduction.Result arrow;
  public ArrowRequest(Flag f,Session111SourceReduction.Result a){check(f,a);previous=f;arrow=a;}
  private static void check(Flag f,Session111SourceReduction.Result a){
   need(f!=null&&f.valid()&&a!=null&&a.valid(),"actual source flag and accepted Frame/Spin arrow");
   need(f.previous==null||f.sourceArrow!=null,"representative comparison is not an actual source transport predecessor");
   need(f.parents.edge==a.parents.source.audit.target.parent.lift().generated().parents.comparison.parents.edge,"same native edge/Frame owner");
   need(f.sourceArrow==a.parents.previous,"actual previous transported flag parent, no identity-filled arrows");
  }
  public boolean valid(){try{check(previous,arrow);return true;}catch(RuntimeException badParent){return false;}}
 }
 public static Flag transport(ArrowRequest r){
  need(r!=null&&r.valid(),"actual source flag arrow request");
  RationalComplex[][] s=r.arrow.incomingSpin();Flag before=r.previous;
  Flag out=new Flag(before.parents,before,r.arrow,Session89Local.s105Full(Qi.apply(s,Session88Clifford.even(before.p))),Session89Local.s105Full(Qi.apply(s,Session88Clifford.even(before.q))));
  need(Qi.equal(Qi.apply(s,Session88Clifford.even(before.orth)),Session88Clifford.even(out.orth)),"actual orthogonalized representative transported, not merely its ray");
  RationalMatrix mapped=r.arrow.incomingVector().multiply(before.compactBasis());
  need(mapped.columnProjector().equals(out.compactBasis().columnProjector()),"new target-free flag/actual source Spin square");return out;
 }
}
