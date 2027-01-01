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
