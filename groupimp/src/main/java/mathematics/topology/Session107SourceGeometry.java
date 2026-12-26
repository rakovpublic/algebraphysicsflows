package mathematics.topology;
import mathematics.core.MathFailure;
import mathematics.numbers.*;
import mathematics.linear.*;
import java.util.*;

/** Bounded audit of the ACTUAL pre-existing S46 slab adjacency, not an invented
 * adjacent simplex. Only original Regge T is eligible. Boost-corrected TE is
 * deliberately not exported as a replacement foliation-compatible Regge map. */
public final class Session107SourceGeometry {
 private Session107SourceGeometry(){}
 public static final class Request implements java.io.Serializable {
  public final Rational alpha;
  public Request(Rational a){if(a==null||a.signum()<=0)throw MathFailure.invalid("S107 source geometry: positive edge parameter");alpha=a;}
  public boolean valid(){return alpha.signum()>0;}
 }
 public static final class Facet implements java.io.Serializable {
  private final CDTGluedCarrier.Pair parent;private final int[] vertices;private final MultiQuadraticNumber[][] map;
  public final RationalMatrix sourceGram,targetGram,sourceWick,targetWick;public final RationalVector sourceNormal,targetNormal;
  public final boolean sharedMetric,lorentzIsometry,normalCompatible,wickCompatible;public final List<java.math.BigInteger> exactRadicals;
  private Facet(CDTGluedCarrier.Pair p){parent=p;vertices=p.f.clone();sourceGram=p.s.G;targetGram=p.t.G;sourceWick=p.s.gE;targetWick=p.t.gE;sourceNormal=new RationalVector(p.s.n);targetNormal=new RationalVector(p.t.n);map=new MultiQuadraticNumber[4][4];for(int i=0;i<4;i++)map[i]=p.T.a[i].clone();boolean shared=true;for(int i=1;i<4;i++)for(int j=1;j<4;j++)shared&=p.s.G.get(i,j).equals(p.t.G.get(i,j));sharedMetric=shared;lorentzIsometry=p.T.t().mul(CDTGluedCarrier.M.of(p.t.G)).mul(p.T).eq(CDTGluedCarrier.M.of(p.s.G));normalCompatible=CDTGluedCarrier.parallel(p.T.mul(CDTGluedCarrier.col(p.s.n)),CDTGluedCarrier.col(p.t.n));wickCompatible=p.T.t().mul(CDTGluedCarrier.M.of(p.t.gE)).mul(p.T).eq(CDTGluedCarrier.M.of(p.s.gE));exactRadicals=Collections.unmodifiableList(new ArrayList<>(p.T.radicals()));if(!sharedMetric||!lorentzIsometry)throw MathFailure.invalid("S107 actual source facet metric/Regge mismatch");if(normalCompatible!=wickCompatible)throw MathFailure.invalid("S107 normal/Wick iff theorem violated");}
  public int[] simplexAndFacet(){return vertices.clone();}public MultiQuadraticNumber[][] regge(){MultiQuadraticNumber[][] a=new MultiQuadraticNumber[4][];for(int i=0;i<4;i++)a[i]=map[i].clone();return a;}
  public boolean eligibleWickComparison(){return sharedMetric&&lorentzIsometry&&normalCompatible&&wickCompatible;}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;private final CDTGluedCarrier.Slab actualSlab;public final List<Facet> facets;public final int simplices,eligible,withheld;
  public final String scope="ACTUAL_S46_ADJACENT_SLAB_PARENTS; no boost/polar replacement, no second sequential event; standard-O4 frame export/Spin descent remains separate finite adapter";
  private Result(Request q,CDTGluedCarrier.Slab s,List<Facet> fs){parents=q;actualSlab=s;facets=Collections.unmodifiableList(fs);simplices=s.tops.size();int n=0;for(Facet f:fs)if(f.eligibleWickComparison())n++;eligible=n;withheld=fs.size()-n;}
  public boolean valid(){return parents.valid()&&actualSlab.faces.size()==facets.size();}
 }
 public static Result construct(Request q){if(q==null||!q.valid())throw MathFailure.invalid("S107 source geometry: actual edge-law request");CDTGluedCarrier.Slab s=CDTGluedCarrier.slab();List<Facet> fs=new ArrayList<>();for(int i=0;i<s.faces.size();i++)fs.add(new Facet(CDTGluedCarrier.pair(s,i,q.alpha)));return new Result(q,s,fs);}
}
