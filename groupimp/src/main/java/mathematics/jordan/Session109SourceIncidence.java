package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Sparse metric incidence comparison on ORIGINAL P7 graphs. Neither polar transport nor physical D. */
public final class Session109SourceIncidence {
 private Session109SourceIncidence(){}
 public static final class Request implements java.io.Serializable {
  public final int complex;private final Session94Kato.Graph graph;
  public Request(int ci){need(ci>=0&&ci<Session91Base.cxs().size(),"original admitted P7 complex address");complex=ci;graph=Session94Kato.complexGraph(ci);}
  public boolean valid(){return graph!=null;}
 }
 public static final class Edge implements java.io.Serializable {
  public final int source,target;private final RationalComplex[][] sourceP,targetP;
  private Edge(int x,int y,RationalComplex[][] px,RationalComplex[][] py){source=x;target=y;sourceP=Qi.copy(px);targetP=Qi.copy(py);}
  public RationalComplex[][] comparison(){return Qi.mul(targetP,sourceP);}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;public final String sourceId;public final List<Edge> edges;private final List<RationalComplex[][]> projectors;private final List<int[]> triangles;
  private Result(Request q,List<RationalComplex[][]> ps,List<Edge> es){parents=q;sourceId=q.graph.id;projectors=Session107Operator.copy(ps);edges=Collections.unmodifiableList(es);List<int[]> ts=new ArrayList<>();for(int[] t:q.graph.tri)ts.add(t.clone());triangles=Collections.unmodifiableList(ts);}
  public boolean valid(){return parents.valid();}public int vertices(){return projectors.size();}public List<RationalComplex[][]> projectors(){return Session107Operator.copy(projectors);}public List<int[]> triangles(){List<int[]> ts=new ArrayList<>();for(int[] t:triangles)ts.add(t.clone());return Collections.unmodifiableList(ts);}
  /** delta s(e)=s_target-P_target s_source, target-fibre metric retained. */
  public List<RationalComplex[]> differential(List<RationalComplex[]> section){need(section!=null&&section.size()==vertices(),"actual source cochain domain");for(int i=0;i<vertices();i++)need(section.get(i)!=null&&section.get(i).length==10&&Qi.equal(Qi.apply(projectors.get(i),section.get(i)),section.get(i)),"source section belongs to actual L_x, not a zero-filled source state");List<RationalComplex[]> out=new ArrayList<>();for(Edge e:edges)out.add(Qi.sub(section.get(e.target),Qi.apply(e.targetP,section.get(e.source))));return Collections.unmodifiableList(out);}
  public List<RationalComplex[]> adjoint(List<RationalComplex[]> cochain){need(cochain!=null&&cochain.size()==edges.size(),"actual edge-cochain domain");List<RationalComplex[]> out=new ArrayList<>();for(int i=0;i<vertices();i++)out.add(Qi.zeros(10));for(int k=0;k<edges.size();k++){Edge e=edges.get(k);RationalComplex[] t=cochain.get(k);need(t!=null&&t.length==10&&Qi.equal(Qi.apply(e.targetP,t),t),"edge value in actual target fibre");out.set(e.source,Qi.sub(out.get(e.source),Qi.apply(e.sourceP,t)));out.set(e.target,Qi.add(out.get(e.target),t));}return Collections.unmodifiableList(out);}
 }
 public static Result construct(Request q){need(q!=null&&q.valid(),"actual P7 metric-incidence parent");List<RationalComplex[][]> ps=new ArrayList<>();for(Session86Base.Sp L:q.graph.L){RationalComplex[][] P=Session94Kato.P(L);need(Qi.equal(Qi.mul(P,P),P)&&Qi.equal(Qi.adjoint(P),P),"actual positive h-induced orthogonal projector");ps.add(P);}List<Edge> es=new ArrayList<>();for(int[] e:q.graph.edges)es.add(new Edge(e[0],e[1],ps.get(e[0]),ps.get(e[1])));return new Result(q,ps,es);}
}
