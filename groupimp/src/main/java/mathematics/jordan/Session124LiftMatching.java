package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Compares two quotiented DECLARED reset steps with the same steps matched on actual affine lifts. */
public final class Session124LiftMatching {
 private Session124LiftMatching(){}
 public static final class Result implements Serializable {
  public final Session124ResetJetRelation.Composition relaxedParent;
  public final int realRelaxedParameterDimension,realStrictParameterDimension,realStrictGraphDimension,realRelaxedGraphDimension;
  public final int realGapDimension,realEndpointInvisibleGapDimension,realDefectDimension;
  public final int realStrictDomain,realStrictImage,realStrictIndeterminacy;
  public final String scope="DECLARED_COMPARATOR_AFFINE_MATCH_ONLY; NO_NATIVE_STATE_TO_SPINOR_MAP";
  private final RationalComplex[][] strictGraph,defectEndpoints,defectGaps,defectLiftCoefficients,relaxedFrame,strictLiftCoefficients;
  private Result(Session124ResetJetRelation.Composition p){
   relaxedParent=p;
   Session124ResetJetRelation.Result a=p.parents.first,b=p.parents.second;
   int k=a.realAdmittedLiftDimension,l=b.realAdmittedLiftDimension,t=k+l;
   int x=a.realBeforeDimension,y=b.realAfterDimension;
   RationalComplex[][] qm=difference(a.targetQuotientMap(),b.sourceQuotientMap(),k,l);
   RationalComplex[][] am=difference(a.landingLiftBasis(),b.admissibleLiftBasis(),k,l);
   RationalComplex[][] ep=Qi.zero(x+y,t),left=a.sourceQuotientMap(),right=b.targetQuotientMap();
   for(int i=0;i<x;i++)System.arraycopy(left[i],0,ep[i],0,k);
   for(int i=0;i<y;i++)System.arraycopy(right[i],0,ep[x+i],k,l);
   RationalComplex[][] W=nullSpace(qm,t),V=nullSpace(am,t);
   realRelaxedParameterDimension=width(W);realStrictParameterDimension=width(V);
   RationalComplex[][] E=product(ep,W,realRelaxedParameterDimension),F=product(ep,V,realStrictParameterDimension);
   RationalComplex[][] D=product(am,W,realRelaxedParameterDimension);
   realGapDimension=Qi.rank(D);
   RationalComplex[][] I=product(D,nullSpace(E,realRelaxedParameterDimension),realRelaxedParameterDimension-Qi.rank(E));
   realEndpointInvisibleGapDimension=Qi.rank(I);
   List<RationalComplex[]> fc=new ArrayList<>(),vc=new ArrayList<>();
   if(x+y>0)for(int j:Qi.rref(Qi.copy(F))){fc.add(Qi.column(F,j));vc.add(Qi.column(V,j));}
   strictGraph=Qi.columns(fc,x+y);strictLiftCoefficients=Qi.columns(vc,t);
   realStrictGraphDimension=fc.size();realRelaxedGraphDimension=Qi.rank(E);
   realDefectDimension=realRelaxedGraphDimension-realStrictGraphDimension;
   need(realStrictParameterDimension==realRelaxedParameterDimension-realGapDimension&&realDefectDimension==realGapDimension-realEndpointInvisibleGapDimension,"exact middle-gap/endpoint defect sequence");
   need(sameImage(E,p.graph()),"relaxed graph agrees with c2 quotient composition");
   realStrictDomain=Qi.rank(Arrays.copyOfRange(strictGraph,0,x));
   realStrictImage=Qi.rank(Arrays.copyOfRange(strictGraph,x,x+y));
   realStrictIndeterminacy=realStrictGraphDimension-realStrictDomain;
   // Fix a basis of strict endpoints first. Extend it to relaxed endpoints by actual W columns.
   List<RationalComplex[]> ecols=new ArrayList<>(),dcols=new ArrayList<>(),wcols=new ArrayList<>();
   if(x+y>0){
    int s=width(strictGraph),r=width(E);RationalComplex[][] aug=Qi.zero(x+y,s+r);
    for(int i=0;i<x+y;i++){System.arraycopy(strictGraph[i],0,aug[i],0,s);System.arraycopy(E[i],0,aug[i],s,r);}
    for(int j:Qi.rref(aug))if(j>=s){int h=j-s;ecols.add(Qi.column(E,h));dcols.add(Qi.column(D,h));wcols.add(Qi.column(W,h));}
   }
   need(ecols.size()==realDefectDimension,"defect representatives extend the strict endpoint graph");
   defectEndpoints=Qi.columns(ecols,x+y);defectGaps=Qi.columns(dcols,am.length);defectLiftCoefficients=Qi.columns(wcols,t);
   fc.addAll(ecols);relaxedFrame=Qi.columns(fc,x+y);
  }
  public boolean valid(){return relaxedParent!=null&&relaxedParent.valid();}
  public boolean agreesWithQuotientComposition(){return realDefectDimension==0;}
  public RationalComplex[][] strictGraph(){return Qi.copy(strictGraph);}
  /** Complement representatives modulo the strict graph, not a selected physical splitting. */
  public RationalComplex[][] defectEndpoints(){return Qi.copy(defectEndpoints);}
  public RationalComplex[][] defectMiddleGaps(){return Qi.copy(defectGaps);}
  /** Stacked first/second real lift coefficients, one witness for each defect column. */
  public RationalComplex[][] defectLiftCoefficients(){return Qi.copy(defectLiftCoefficients);}
  /** Coordinates in the obstruction quotient; zero exactly for endpoints admitting a strict lift. */
  public RationalComplex[] endpointObstruction(RationalComplex[] x,RationalComplex[] y){
   RationalComplex[] c=endpointCoordinates(x,y);return Arrays.copyOfRange(c,realStrictGraphDimension,c.length);
  }
  /** Actual coefficients in the two stored affine lift bases; rejects off-graph and obstructed pairs. */
  public RationalComplex[] matchedLiftCoefficients(RationalComplex[] x,RationalComplex[] y){
   RationalComplex[] c=endpointCoordinates(x,y);
   for(int i=realStrictGraphDimension;i<c.length;i++)need(Qi.isZero(c[i]),"quotient endpoints have no matched middle affine representative");
   return Qi.apply(strictLiftCoefficients,Arrays.copyOf(c,realStrictGraphDimension));
  }
  private RationalComplex[] endpointCoordinates(RationalComplex[] x,RationalComplex[] y){
   need(x!=null&&x.length==relaxedParent.parents.first.realBeforeDimension&&y!=null&&y.length==relaxedParent.parents.second.realAfterDimension,"actual ordered endpoint coordinate sizes");
   RationalComplex[] rhs=Arrays.copyOf(x,x.length+y.length);System.arraycopy(y,0,rhs,x.length,y.length);
   for(RationalComplex z:rhs)need(z!=null&&z.imaginary.signum()==0,"actual rational realified endpoint coordinates");
   return rhs.length==0?Qi.zeros(0):Qi.solve(relaxedFrame,rhs);
  }
 }
 public static Result analyze(Session124ResetJetRelation.Composition p){
  need(p!=null&&p.valid(),"actual previously computed quotient composition");return new Result(p);
 }
 private static int width(RationalComplex[][] a){return a.length==0?0:a[0].length;}
 private static RationalComplex[][] difference(RationalComplex[][] a,RationalComplex[][] b,int k,int l){
  need(a.length==b.length,"actual middle carrier row count");RationalComplex[][] m=Qi.zero(a.length,k+l);
  for(int i=0;i<a.length;i++){System.arraycopy(a[i],0,m[i],0,k);for(int j=0;j<l;j++)m[i][k+j]=b[i][j].negate();}return m;
 }
 private static RationalComplex[][] nullSpace(RationalComplex[][] m,int n){return Qi.columns(Qi.kernel(m.length==0?Qi.zero(1,n):m),n);}
 private static RationalComplex[][] product(RationalComplex[][] a,RationalComplex[][] b,int cols){return width(a)==0?Qi.zero(a.length,cols):Qi.mul(a,b);}
 private static boolean sameImage(RationalComplex[][] a,RationalComplex[][] b){
  if(a.length!=b.length)return false;
  int u=width(a),v=width(b);RationalComplex[][] c=Qi.zero(a.length,u+v);
  for(int i=0;i<a.length;i++){System.arraycopy(a[i],0,c[i],0,u);System.arraycopy(b[i],0,c[i],u,v);}
  int r=Qi.rank(c);return r==Qi.rank(a)&&r==Qi.rank(b);
 }
}
