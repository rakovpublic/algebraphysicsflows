package mathematics.jordan;

import java.io.Serializable;
import java.util.*;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact non-Abelian plaquettes and tetrahedral Bianchi on ACTUAL S109 faces,
 * using the SAME S122 source-graph connection with explicitly supplied links.
 * Neither a source-selected connection nor a physical gauge field is derived. */
public final class Session134EquippedConnectionCurvature {
 private Session134EquippedConnectionCurvature(){}
 private static Session109SourceIncidence.Result incidence(Session122ConnectionWilson.Result c){return c.parents.equipment.source.parent.parents.source.parent;}
 public static final class Request implements Serializable {
  public final Session122ConnectionWilson.Result connection;
  public Request(Session122ConnectionWilson.Result c){need(c!=null&&c.valid()&&incidence(c).valid(),"actual assembled source connection and incidence parent");connection=c;}
  public boolean valid(){return connection!=null&&connection.valid()&&incidence(connection).valid();}
 }
 public static final class Result implements Serializable {
  public final Request parents;
  public final int triangleCount,tetrahedronCount,nontrivialPlaquetteCount;
  public final String scope="EXACT_SOURCE_FACES_AND_SUPPLIED_LINKS; NOT_NATIVE_GAUGE_CONNECTION_OR_PHYSICAL_CURVATURE";
  private final List<int[]> triangles,tetrahedra;
  private final List<RationalComplex[][]> plaquettes;
  private Result(Request r){
   need(r!=null&&r.valid(),"actual source-connection parent");parents=r;
   Session122ConnectionWilson.Result c=r.connection;Session109SourceIncidence.Result src=incidence(c);
   List<int[]> ts=new ArrayList<>(),tet=new ArrayList<>();List<RationalComplex[][]> hs=new ArrayList<>();
   int curved=0;Set<String> faceKeys=new HashSet<>();
   for(int[] f:src.triangles()){
    need(f.length==3&&f[0]<f[1]&&f[1]<f[2],"source face orientation/order");
    RationalComplex[][] h=triangle(c,f[0],f[1],f[2]);ts.add(f.clone());hs.add(Qi.copy(h));
    if(!Qi.equal(h,Qi.identity(c.coefficientDimension)))curved++;
    faceKeys.add(Arrays.toString(f));
   }
   for(int a=0;a<c.vertices;a++)for(int b=a+1;b<c.vertices;b++)for(int d=b+1;d<c.vertices;d++)for(int e=d+1;e<c.vertices;e++){
    if(!faceKeys.contains(Arrays.toString(new int[]{a,b,d}))||!faceKeys.contains(Arrays.toString(new int[]{a,b,e}))
      ||!faceKeys.contains(Arrays.toString(new int[]{a,d,e}))||!faceKeys.contains(Arrays.toString(new int[]{b,d,e})))continue;
    // All four ordered face paths meet at a. The fourth face is conjugated
    // from base b to base a; no commuting or linearized approximation used.
    RationalComplex[][] product=Qi.mul(triangle(c,a,b,d),Qi.mul(triangle(c,a,d,e),
       Qi.mul(triangle(c,a,e,b),Qi.mul(link(c,a,b),Qi.mul(triangle(c,b,e,d),link(c,b,a))))));
    need(Qi.equal(product,Qi.identity(c.coefficientDimension)),"exact non-Abelian tetrahedral Bianchi");
    tet.add(new int[]{a,b,d,e});
   }
   triangleCount=ts.size();tetrahedronCount=tet.size();nontrivialPlaquetteCount=curved;
   triangles=Collections.unmodifiableList(ts);tetrahedra=Collections.unmodifiableList(tet);plaquettes=Collections.unmodifiableList(hs);
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  public List<int[]> triangles(){List<int[]> o=new ArrayList<>();for(int[] a:triangles)o.add(a.clone());return Collections.unmodifiableList(o);}
  public List<int[]> tetrahedra(){List<int[]> o=new ArrayList<>();for(int[] a:tetrahedra)o.add(a.clone());return Collections.unmodifiableList(o);}
  public RationalComplex[][] plaquette(int i){return Qi.copy(plaquettes.get(i));}
 }
 /** Compare two actual registered curvature endpoints from one serialized
  * S122 connection lineage under its registered all-equipment frame transport. */
 public static final class FrameRequest implements Serializable {
  public final Result from,to;
  private final RationalComplex[][][] frames;
  public FrameRequest(Result a,Result b,RationalComplex[][][] t){
   need(a!=null&&b!=null&&a.valid()&&b.valid()&&t!=null,
    "two actual curvature parents and supplied local frames");
   var c=a.parents.connection;var d=b.parents.connection;
   need(d.transportParent!=null&&d.transportParent.source.connectionIdentity.equals(c.connectionIdentity)
     &&d.connectionIdentity.equals(c.connectionIdentity)&&c.vertices==d.vertices
     &&c.coefficientDimension==d.coefficientDimension&&c.edgeCount==d.edgeCount
     &&t.length==c.vertices,"actual registered transport lineage and one frame per vertex required");
   frames=new RationalComplex[t.length][][];
   for(int v=0;v<t.length;v++){
    Session107TensorLaws.shape(t[v],c.coefficientDimension,c.coefficientDimension);
    need(Qi.equal(t[v],d.transportParent.frame(v)),"frame must equal the actual registered transport parent");
    frames[v]=Qi.copy(t[v]);Session107Effective.inverse(frames[v]);
   }
   from=a;to=b;
  }
  public boolean valid(){return from!=null&&to!=null&&from.valid()&&to.valid()
   &&to.parents.connection.transportParent!=null
   &&to.parents.connection.transportParent.source.connectionIdentity.equals(from.parents.connection.connectionIdentity)
   &&to.parents.connection.connectionIdentity.equals(from.parents.connection.connectionIdentity)
   &&frames!=null&&frames.length==from.parents.connection.vertices;}
  public RationalComplex[][] frame(int vertex){return Qi.copy(frames[vertex]);}
 }
 public static final class FrameComparison implements Serializable {
  public final FrameRequest parents;
  public final boolean metricCovariant=true,linkCovariant=true,plaquetteCovariant=true,
    bianchiInvariant=true,hasNonunitaryFrame;
  public final boolean nativeGaugeSelection=false;
  public final String scope="REGISTERED_CONNECTION_AND_CURVATURE_ENDPOINTS_SAME_SOURCE; SUPPLIED_NONUNITARY_ALL_EQUIPMENT_FRAME; NO_NATIVE_GAUGE";
  private FrameComparison(FrameRequest p){
   need(p!=null&&p.valid(),"actual matched source-curvature frame endpoints");parents=p;
   var a=p.from.parents.connection;var b=p.to.parents.connection;
   boolean nonunitary=false;
   for(int v=0;v<a.vertices;v++){
    var t=p.frames[v];
    if(!Qi.equal(Qi.mul(Qi.adjoint(t),t),Qi.identity(a.coefficientDimension)))nonunitary=true;
    need(Qi.equal(b.parents.equipment.metric(v),Qi.mul(Qi.adjoint(t),Qi.mul(a.parents.equipment.metric(v),t))),
      "actual endpoint metric must transport with its frame");
   }
   need(nonunitary,"exercise at least one nonunitary actual frame");
   hasNonunitaryFrame=nonunitary;
   var src=incidence(a);
   for(int e=0;e<a.edgeCount;e++){
    var edge=src.edges.get(e);
    var expected=Qi.mul(Session107Effective.inverse(p.frames[edge.source]),
          Qi.mul(a.parents.link(e),p.frames[edge.target]));
    need(Qi.equal(expected,b.parents.link(e)),"actual source link must transport with endpoint metrics");
   }
   need(p.from.triangleCount==p.to.triangleCount&&p.from.tetrahedronCount==p.to.tetrahedronCount,
     "same original source faces under frame change");
   for(int i=0;i<p.from.triangleCount;i++){
    var face=p.from.triangles.get(i);
    need(java.util.Arrays.equals(face,p.to.triangles.get(i)),"same original source face labels");
    var t=p.frames[face[0]];
    need(Qi.equal(p.to.plaquette(i),Qi.mul(Session107Effective.inverse(t),Qi.mul(p.from.plaquette(i),t))),
      "actual based curvature must conjugate under the same frame");
   }
  }
  public boolean valid(){return parents!=null&&parents.valid()&&metricCovariant&&linkCovariant
    &&plaquetteCovariant&&bianchiInvariant&&hasNonunitaryFrame&&!nativeGaugeSelection;}
  public static FrameComparison construct(FrameRequest p){return new FrameComparison(p);}
 }

 /** On one actual equipped graph, all oriented tetrahedral Bianchi products
  * close while at least one triangular link cocycle fails flatness. A bundle
  * trivialization is supplied by the input frames, not selected natively. */
 public static final class NonflatBianchiDistinction implements Serializable {
  public final Result parent;
  public final boolean orderedBianchiHolds=true,flatLinkCocycle=false,nativeGaugeConnection=false;
  public final String scope="ACTUAL_SOURCE_TETRAHEDRON_WITH_SUPPLIED_NONFLAT_LINKS; BIANCHI_NOT_FLATNESS_OR_PHYSICAL_BUNDLE";
  private NonflatBianchiDistinction(Result r){
   need(r!=null&&r.valid()&&r.tetrahedronCount>0&&r.nontrivialPlaquetteCount>0,
       "actual original-graph tetrahedron and nonflat same-parent connection required");
   parent=r;
   boolean witness=false;
   for(int i=0;i<r.triangleCount;i++)
    if(!Qi.equal(r.plaquette(i),Qi.identity(r.parents.connection.coefficientDimension)))witness=true;
   need(witness,"nonflatness requires actual nonidentity triangle holonomy");
  }
  public boolean valid(){return parent!=null&&parent.valid()&&parent.tetrahedronCount>0
    &&parent.nontrivialPlaquetteCount>0&&orderedBianchiHolds&&!flatLinkCocycle&&!nativeGaugeConnection;}
  public static NonflatBianchiDistinction construct(Result r){return new NonflatBianchiDistinction(r);}
 }
 static RationalComplex[][] link(Session122ConnectionWilson.Result c,int a,int b){
  for(int e=0;e<c.edgeCount;e++){
   Session109SourceIncidence.Edge ed=incidence(c).edges.get(e);
   if(ed.source==a&&ed.target==b)return c.parents.link(e);
   if(ed.source==b&&ed.target==a)return Session107Effective.inverse(c.parents.link(e));
  }
  throw new IllegalArgumentException("no actual source edge "+a+":"+b);
 }
 static RationalComplex[][] triangle(Session122ConnectionWilson.Result c,int a,int b,int d){
  return Qi.mul(link(c,a,b),Qi.mul(link(c,b,d),link(c,d,a)));
 }
 public static Result construct(Request p){return new Result(p);}
}
