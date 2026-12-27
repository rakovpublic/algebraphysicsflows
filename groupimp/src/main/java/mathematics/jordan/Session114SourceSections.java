package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;
/** Actual raw cochain/exterior splitting. No new physical predicate or rank selector. */
public final class Session114SourceSections {
 private Session114SourceSections(){}
 public static final class Request implements java.io.Serializable {
  public final Session109SourceMultiplicity.Cochains source;
  public final Session114SourcePairStandardModel.PairCore pair;
  public Request(Session109SourceMultiplicity.Cochains s,Session114SourcePairStandardModel.PairCore p){need(s!=null&&s.valid()&&p!=null&&p.valid(),"actual source cochain and pair parents");
   Session85Complex.Cx c=Session91Base.cxs().get(s.parent.parents.complex),e=Session91Base.cxs().get(p.parents.flag.parents.edge.complex);Session89Local.LocalAction a=p.parents.flag.parents.edge;boolean found=false;
   for(int i=0;i<c.V.size();i++)for(int j=0;j<c.V.size();j++)if(c.adj[i][j]&&Qi.equal(c.V.get(i).p,e.V.get(a.x).p)&&Qi.equal(c.V.get(j).p,e.V.get(a.y).p))found=true;
   need(found,"actual source cochains contain the same labelled A1 edge");source=s;pair=p;
  }
  public boolean valid(){return source.valid()&&pair.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="ALGEBRAIC_C0_SIX_SECTOR_SPLITTING_ONLY; no physical eligibility, rank-three or common-B selection";
  private Result(Request q){parents=q;}
  public boolean valid(){return parents.valid();}
  /** Outer index is exterior summand, inner index is the actual source vertex. */
  public List<List<RationalComplex[]>> split(List<RationalComplex[]> section){parents.source.coordinates(section);List<List<RationalComplex[]>> out=new ArrayList<>();for(Session114SourcePairStandardModel.Branch b:parents.pair.branches){List<RationalComplex[]> part=new ArrayList<>();for(RationalComplex[] x:section)part.add(Qi.apply(b.projection(),x));out.add(Collections.unmodifiableList(part));}return Collections.unmodifiableList(out);}
  public List<RationalComplex[]> reconstruct(List<List<RationalComplex[]>> sectors){need(sectors!=null&&sectors.size()==parents.pair.branches.size(),"all actual exterior sectors");List<RationalComplex[]> out=new ArrayList<>();for(int v=0;v<parents.source.multiplicity;v++){RationalComplex[] x=Qi.zeros(16);for(int k=0;k<sectors.size();k++){List<RationalComplex[]> a=sectors.get(k);Session114SourcePairStandardModel.Branch b=parents.pair.branches.get(k);need(a!=null&&a.size()==parents.source.multiplicity&&a.get(v)!=null&&a.get(v).length==b.dimension,"actual sector and cochain factor domains");x=Qi.add(x,Qi.apply(b.inclusion(),a.get(v)));}out.add(x);}return Collections.unmodifiableList(out);}
  /** r:from->to has contravariant cochain pullback. Its actual parents must match. */
  public List<List<RationalComplex[]>> pullback(Session109SourceMultiplicity.Restriction r,Result target,List<List<RationalComplex[]>> sections){need(r!=null&&r.valid()&&target!=null&&target.valid()&&r.parents.from==parents.source&&r.parents.to==target.parents.source&&target.parents.pair==parents.pair,"actual cochain arrow middle parents and SAME pair");List<RationalComplex[]> whole=target.reconstruct(sections);return split(r.pullback(whole));}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual raw cochain/exterior request");return new Result(q);}
}
