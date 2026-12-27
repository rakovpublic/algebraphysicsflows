package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Raw C0 pullback with a genuine, different pair at each endpoint.
 * Reuses the actual vertex restriction and actual inverse Spin comparison.
 * This is not a physical-state selector or a full-P7 arrow. */
public final class Session115SourceSectionArrow {
 private Session115SourceSectionArrow(){}
 public static final class Request implements java.io.Serializable {
  public final Session115PairTransport.Arrow pair;
  public final Session109SourceMultiplicity.Restriction restriction;
  public final Session114SourceSections.Result from,to;
  public Request(Session115PairTransport.Arrow p,Session109SourceMultiplicity.Restriction r,Session114SourceSections.Result a,Session114SourceSections.Result b){
   need(p!=null&&p.valid()&&r!=null&&r.valid()&&a!=null&&a.valid()&&b!=null&&b.valid(),"actual pair comparison, restriction and section parents");
   need(a.parents.pair==p.source&&b.parents.pair==p.target&&r.parents.from==a.parents.source&&r.parents.to==b.parents.source,"actual endpoint pair/cochain identities, not equal dimensions");
   pair=p;restriction=r;from=a;to=b;
  }
  public boolean valid(){return pair.valid()&&restriction.valid()&&from.valid()&&to.valid();}
 }
 public static final class Arrow implements java.io.Serializable {
  public final Request parents;
  private Arrow(Request q){parents=q;}
  public boolean valid(){return parents.valid();}
  public List<RationalComplex[]> pullback(List<RationalComplex[]> values){
   List<RationalComplex[]> restricted=parents.restriction.pullback(values),out=new ArrayList<>();
   RationalComplex[][] inverse=parents.pair.inverseSpin();
   for(RationalComplex[] x:restricted)out.add(Qi.apply(inverse,x));
   parents.from.parents.source.coordinates(out);return Collections.unmodifiableList(out);
  }
  public List<List<RationalComplex[]>> pullbackSectors(List<List<RationalComplex[]>> values){
   // Validate complete actual target domains through the existing reconstruction.
   parents.to.reconstruct(values);
   List<List<RationalComplex[]>> out=new ArrayList<>();int[] vertices=parents.restriction.parents.vertices();
   List<RationalComplex[][]> maps=parents.pair.inverseSectors();
   for(int k=0;k<maps.size();k++){
    List<RationalComplex[]> part=new ArrayList<>();
    for(int v:vertices)part.add(Qi.apply(maps.get(k),values.get(k).get(v)));
    out.add(Collections.unmodifiableList(part));
   }
   return Collections.unmodifiableList(out);
  }
 }
 public static Arrow construct(Request q){need(q!=null&&q.valid(),"actual raw section-arrow request");return new Arrow(q);}
}
