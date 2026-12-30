package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Minimal common zero subspace needed for partial bijective descent of declared endorelations. */
public final class Session124ResetCommonCarrier {
 private Session124ResetCommonCarrier(){}
 public static final class Request implements Serializable {
  public final Session124ConfigurationJets.Result object;
  public final List<Session124ResetJetRelation.Result> comparators;
  public Request(Session124ConfigurationJets.Result o,List<Session124ResetJetRelation.Result> a){
   need(o!=null&&o.valid()&&a!=null&&!a.isEmpty(),"actual object and nonempty declared endorelation family");object=o;
   for(Session124ResetJetRelation.Result r:a)need(r!=null&&r.valid()&&r.parents.before==o&&r.parents.after==o,"identical actual jet quotient at both endpoints of every comparator");
   comparators=Collections.unmodifiableList(new ArrayList<>(a));
  }
  public boolean valid(){return object.valid();}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int realDimension,realForcedZeroDimension,realRemainingDimension,realOriginalSymmetricFormDimension,realDescendedSymmetricFormDimension;
  public final List<Integer> closureDimensions,realDescendedGraphDimensions;
  public final String scope="DIAGNOSTIC_COMMON_PARTIAL_BIJECTION_FOR_DECLARED_RELATIONS_ONLY; NO_NATIVE_QUOTIENT_OR_PAIRING";
  private final RationalComplex[][] radical,quotient;
  private final List<RationalComplex[][]> descended;
  private final RationalComplex[][] originalForms,descendedForms;
  private Result(Request p){
   parents=p;int d=2*p.object.orbitQuotientDimension;realDimension=d;
   RationalComplex[][] U=Qi.zero(d,0);List<Integer> trace=new ArrayList<>();trace.add(0);
   if(d>0)while(true){
    RationalComplex[][] V=U;
    for(Session124ResetJetRelation.Result r:p.comparators){
     RationalComplex[][] A=r.sourceQuotientMap(),B=r.targetQuotientMap();
     V=span(V,partners(U,A,B));V=span(V,partners(U,B,A));
    }
    if(V[0].length==U[0].length)break;U=V;trace.add(U[0].length);
   }
   radical=U;closureDimensions=Collections.unmodifiableList(trace);realForcedZeroDimension=Qi.rank(U);realRemainingDimension=d-realForcedZeroDimension;
   quotient=realRemainingDimension==0?Qi.zero(0,d):realForcedZeroDimension==0?Qi.identity(d):Qi.transpose(Qi.columns(Qi.kernel(Qi.transpose(U)),d));
   List<Integer> sizes=new ArrayList<>();List<RationalComplex[][]> gs=new ArrayList<>();
   for(Session124ResetJetRelation.Result r:p.comparators){
    if(realRemainingDimension==0){gs.add(Qi.zero(0,0));sizes.add(0);continue;}
    RationalComplex[][] A=Qi.mul(quotient,r.sourceQuotientMap()),B=Qi.mul(quotient,r.targetQuotientMap());
    RationalComplex[][] g=Qi.columns(Qi.image(stack(A,B)),2*realRemainingDimension);int dim=Qi.rank(g);
    need(dim==Qi.rank(A)&&dim==Qi.rank(B),"descended relation is a partial bijection");gs.add(g);sizes.add(dim);
   }
   descended=Collections.unmodifiableList(gs);realDescendedGraphDimensions=Collections.unmodifiableList(sizes);
   List<RationalComplex[][]> rawGraphs=new ArrayList<>();
   for(Session124ResetJetRelation.Result r:p.comparators){RationalComplex[][] g=stack(r.sourceQuotientMap(),r.targetQuotientMap());rawGraphs.add(Qi.columns(Qi.image(g),g.length));}
   originalForms=forms(d,rawGraphs);descendedForms=forms(realRemainingDimension,gs);
   realOriginalSymmetricFormDimension=Qi.rank(originalForms);realDescendedSymmetricFormDimension=Qi.rank(descendedForms);
   need(realOriginalSymmetricFormDimension>=realDescendedSymmetricFormDimension,"pullback injects compatible forms from the quotient");
  }
  public boolean valid(){return parents.valid();}
  public RationalComplex[][] forcedZeroBasis(){return Qi.copy(radical);}
  public RationalComplex[][] quotientMatrix(){return Qi.copy(quotient);}
  public RationalComplex[][] descendedGraph(int comparatorIndex){return Qi.copy(descended.get(comparatorIndex));}
  /** Columns parameterize symmetric forms, using upper-triangular (i,j) entries in lexicographic order. */
  public RationalComplex[][] compatibleOriginalForms(){return Qi.copy(originalForms);}
  public RationalComplex[][] compatibleDescendedForms(){return Qi.copy(descendedForms);}
 }
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual declared family input");return new Result(p);}
 private static RationalComplex[][] forms(int d,List<RationalComplex[][]> graphs){
  if(d==0)return Qi.zero(0,0);
  int unknowns=d*(d+1)/2;List<RationalComplex[]> rows=new ArrayList<>();
  for(RationalComplex[][] g:graphs)for(int s=0;s<g[0].length;s++)for(int t=s;t<g[0].length;t++){
   RationalComplex[] eq=Qi.zeros(unknowns);int k=0;
   for(int i=0;i<d;i++)for(int j=i;j<d;j++){
    RationalComplex z=g[i][s].multiply(g[j][t]).subtract(g[d+i][s].multiply(g[d+j][t]));
    if(i!=j)z=z.add(g[j][s].multiply(g[i][t])).subtract(g[d+j][s].multiply(g[d+i][t]));eq[k++]=z;
   }
   rows.add(eq);
  }
  RationalComplex[][] m=rows.isEmpty()?Qi.zero(1,unknowns):rows.toArray(new RationalComplex[rows.size()][]);
  return Qi.columns(Qi.kernel(m),unknowns);
 }
 private static RationalComplex[][] partners(RationalComplex[][] U,RationalComplex[][] A,RationalComplex[][] B){
  int ka=A[0].length,ku=U[0].length;RationalComplex[][] eq=Qi.zero(A.length,ka+ku);
  for(int i=0;i<A.length;i++){System.arraycopy(A[i],0,eq[i],0,ka);for(int j=0;j<ku;j++)eq[i][ka+j]=U[i][j].negate();}
  RationalComplex[][] K=Qi.columns(Qi.kernel(eq),ka+ku);if(ka==0)return Qi.zero(B.length,0);
  return Qi.mul(B,Arrays.copyOf(K,ka));
 }
 private static RationalComplex[][] span(RationalComplex[][] a,RationalComplex[][] b){
  int k=a[0].length,l=b[0].length;RationalComplex[][] c=Qi.zero(a.length,k+l);
  for(int i=0;i<a.length;i++){System.arraycopy(a[i],0,c[i],0,k);System.arraycopy(b[i],0,c[i],k,l);}return Qi.columns(Qi.image(c),a.length);
 }
 private static RationalComplex[][] stack(RationalComplex[][] a,RationalComplex[][] b){
  RationalComplex[][] c=Arrays.copyOf(a,a.length+b.length);System.arraycopy(b,0,c,a.length,b.length);return c;
 }
}
