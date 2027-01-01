package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Structural assembly on the ACTUAL S109 graph retained by the S119 parent.
 * Links and odd edge coefficients are explicit additional equipment, NOT the
 * native projector comparisons, a canonical connection, or adopted dynamics.
 * No full Wilson matrix, family count or gauge algebra is supplied as input. */
public final class Session122ConnectionWilson {
 private Session122ConnectionWilson() {}
 private static RationalComplex[][][] copy(RationalComplex[][][] a){RationalComplex[][][] b=new RationalComplex[a.length][][];for(int i=0;i<a.length;i++)b[i]=Qi.copy(a[i]);return b;}
 private static List<Session109SourceIncidence.Edge> edges(Session119SourceDomain.Result s){return s.parent.parents.source.parent.edges;}
 public static final class Request implements java.io.Serializable {
  public final Session120SourceFermionAction.Request equipment;
  public final Rational wilsonWeight;
  private final RationalComplex[][][] grading,links,odd;
  private final Rational[] weights;
  public Request(Session119SourceDomain.Result source,int q,int square,RationalComplex alpha,
    RationalComplex[][][] real,RationalComplex[][][] metric,RationalComplex[][][] frames,
    RationalComplex[][][] gamma,RationalComplex[][][] u,RationalComplex[][][] c,Rational[] w,Rational r){
   need(source!=null&&source.valid()&&q>0&&r!=null&&r.signum()>=0,"actual source, coefficient factor and nonnegative finite Wilson weight");
   int n=source.vertices,m=edges(source).size();RationalComplex[][][][] zero=new RationalComplex[n][n][][];for(int v=0;v<n;v++)for(int t=0;t<n;t++)zero[v][t]=Qi.zero(q,q);
   equipment=new Session120SourceFermionAction.Request(source,q,square,alpha,real,metric,frames,zero);
   need(gamma!=null&&gamma.length==n&&u!=null&&u.length==m&&c!=null&&c.length==m&&w!=null&&w.length==m,"one grading per actual vertex and one link/coefficient/positive weight per actual source edge");
   for(int v=0;v<n;v++){
    Session107TensorLaws.shape(gamma[v],q,q);Session122OverlapSource.requirePositive(metric[v],"positive finite coefficient metric, NOT physical signature adoption");
    need(Qi.equal(Qi.mul(gamma[v],gamma[v]),Qi.identity(q)),"actual local involution");need(Qi.equal(Qi.mul(Qi.adjoint(gamma[v]),metric[v]),Qi.mul(metric[v],gamma[v])),"local grading self-adjoint for the actual pairing");
   }
   for(int e=0;e<m;e++){
    Session109SourceIncidence.Edge a=edges(source).get(e);int v=a.source,t=a.target;Session107TensorLaws.shape(u[e],q,q);Session107TensorLaws.shape(c[e],q,q);
    need(w[e]!=null&&w[e].signum()>0,"strictly positive edge weight: zero edges are not silently deleted");
    need(Qi.equal(Qi.mul(Qi.adjoint(u[e]),Qi.mul(metric[v],u[e])),metric[t]),"link isometry in the represented endpoint metrics");
    need(Qi.equal(Qi.mul(gamma[v],u[e]),Qi.mul(u[e],gamma[t])),"link intertwines supplied gradings");
    need(Qi.equal(Qi.mul(Qi.adjoint(c[e]),metric[v]),Qi.mul(metric[v],c[e])),"edge coefficient is metric-self-adjoint at its source");
    need(Qi.isZero(Qi.add(Qi.mul(gamma[v],c[e]),Qi.mul(c[e],gamma[v]))),"edge coefficient is odd for its source grading");
   }
   grading=copy(gamma);links=copy(u);odd=copy(c);weights=w.clone();wilsonWeight=r;
  }
  public boolean valid(){return equipment!=null&&equipment.valid();}
  public RationalComplex[][] gamma(int v){return Qi.copy(grading[v]);}public RationalComplex[][] link(int e){return Qi.copy(links[e]);}public RationalComplex[][] odd(int e){return Qi.copy(odd[e]);}public Rational weight(int e){return weights[e];}
  public Request inFrame(RationalComplex[][][] t){
   Session120SourceFermionAction.Request b=equipment.inFrame(t);int n=b.source.vertices,m=links.length,q=b.coefficientDimension;
   RationalComplex[][][] g=new RationalComplex[n][][],u=new RationalComplex[m][][],c=new RationalComplex[m][][];
   for(int v=0;v<n;v++)g[v]=Qi.mul(Session107Effective.inverse(t[v]),Qi.mul(grading[v],t[v]));
   for(int e=0;e<m;e++){Session109SourceIncidence.Edge a=edges(b.source).get(e);RationalComplex[][] ti=Session107Effective.inverse(t[a.source]);u[e]=Qi.mul(ti,Qi.mul(links[e],t[a.target]));c[e]=Qi.mul(ti,Qi.mul(odd[e],t[a.source]));}
   RationalComplex[][][] mm=new RationalComplex[n][][],gg=new RationalComplex[n][][],xx=new RationalComplex[n][][];for(int v=0;v<n;v++){mm[v]=b.real(v);gg[v]=b.metric(v);xx[v]=b.frame(v);}
   return new Request(b.source,q,b.realSquare,b.normalization,mm,gg,xx,g,u,c,weights,wilsonWeight);
  }
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  /** Null for a direct assembly; nonnull only for an actual registered frame transport. */
  public final TransportRequest transportParent;
  /** Serializable operation-lineage token, not a physical source or invariant. */
  public final UUID connectionIdentity;
  public final Session120SourceFermionAction.Request wilson;
  public final int vertices,edgeCount,coefficientDimension,dimension,components,parallelDimension,endomorphismDimension;
  public final String scope="SOURCE_GRAPH_PLUS_SUPPLIED_LINK_AND_ODD_EDGE_EQUIPMENT; NOT_NATIVE_CONNECTION_PHYSICAL_FAMILIES_GAUGE_GROUP_OR_SM";
  private final RationalComplex[][] metric,grading,incidence,edgeMetric,laplacian,kinetic,operator,forestEmbedding,cycleEquations,parallelBasis,endomorphismEquations,endomorphismBasis;
  private final RationalComplex[][][] forest,holonomies,realDefects;
  private final int[] component,roots;
  private Result(Request p){this(p,null);}
  private Result(Request p,TransportRequest transport){
   parents=p;transportParent=transport;
   connectionIdentity=transport==null?UUID.randomUUID():transport.source.connectionIdentity;
   vertices=p.equipment.source.vertices;coefficientDimension=p.equipment.coefficientDimension;edgeCount=edges(p.equipment.source).size();int n=vertices,q=coefficientDimension;dimension=n*q;
   metric=Qi.zero(dimension,dimension);grading=Qi.zero(dimension,dimension);incidence=Qi.zero(edgeCount*q,dimension);edgeMetric=Qi.zero(edgeCount*q,edgeCount*q);kinetic=Qi.zero(dimension,dimension);realDefects=new RationalComplex[edgeCount][][];
   for(int v=0;v<n;v++){put(metric,v*q,v*q,p.equipment.metric(v));put(grading,v*q,v*q,p.grading[v]);}
   for(int e=0;e<edgeCount;e++){
    Session109SourceIncidence.Edge a=edges(p.equipment.source).get(e);int v=a.source,t=a.target;RationalComplex[][] u=p.links[e],cu=Qi.scale(Qi.mul(p.odd[e],u),p.weights[e]);
    add(incidence,e*q,v*q,Qi.identity(q));add(incidence,e*q,t*q,Qi.scale(u,Rational.of(-1)));put(edgeMetric,e*q,e*q,Qi.scale(p.equipment.metric(v),p.weights[e]));
    add(kinetic,v*q,t*q,cu);RationalComplex[][] reverse=Qi.mul(Session107Effective.inverse(p.equipment.metric(t)),Qi.mul(Qi.adjoint(cu),p.equipment.metric(v)));add(kinetic,t*q,v*q,Qi.scale(reverse,Rational.of(-1)));
    realDefects[e]=Qi.sub(Qi.mul(u,p.equipment.real(t)),Qi.mul(p.equipment.real(v),Qi.conj(u)));
   }
   laplacian=edgeCount==0?Qi.zero(dimension,dimension):Qi.mul(Session107Effective.inverse(metric),Qi.mul(Qi.adjoint(incidence),Qi.mul(edgeMetric,incidence)));
   operator=Qi.add(kinetic,Qi.scale(laplacian,p.wilsonWeight));
   need(Qi.equal(sharp(laplacian),laplacian)&&Qi.isZero(Qi.commutator(laplacian,grading)),"assembled connection Laplacian is even and metric-self-adjoint");
   need(Qi.isZero(Qi.add(sharp(kinetic),kinetic))&&Qi.isZero(Qi.add(Qi.mul(grading,kinetic),Qi.mul(kinetic,grading))),"assembled kinetic edge operator is odd and metric-skew-adjoint");
   need(Qi.equal(sharp(operator),Qi.mul(grading,Qi.mul(operator,grading))),"assembled Wilson-type operator is gamma-Hermitian; no supplied full D premise");
   component=new int[n];Arrays.fill(component,-1);forest=new RationalComplex[n][][];List<Integer> rs=new ArrayList<>();
   for(int root=0;root<n;root++)if(component[root]<0){int ci=rs.size();rs.add(root);component[root]=ci;forest[root]=Qi.identity(q);Deque<Integer> todo=new ArrayDeque<>();todo.add(root);
    while(!todo.isEmpty()){int v=todo.remove();for(int e=0;e<edgeCount;e++){Session109SourceIncidence.Edge a=edges(p.equipment.source).get(e);int t=-1;RationalComplex[][] step=null;
     if(a.source==v){t=a.target;step=Session107Effective.inverse(p.links[e]);}else if(a.target==v){t=a.source;step=p.links[e];}
     if(t>=0&&component[t]<0){component[t]=ci;forest[t]=Qi.mul(step,forest[v]);todo.add(t);}
    }}
   }
   components=rs.size();roots=new int[components];for(int c=0;c<components;c++)roots[c]=rs.get(c);
   forestEmbedding=Qi.zero(dimension,components*q);for(int v=0;v<n;v++)put(forestEmbedding,v*q,component[v]*q,forest[v]);
   holonomies=new RationalComplex[edgeCount][][];cycleEquations=Qi.zero(Math.max(1,edgeCount*q),components*q);
   for(int e=0;e<edgeCount;e++){Session109SourceIncidence.Edge a=edges(p.equipment.source).get(e);holonomies[e]=Qi.mul(Session107Effective.inverse(forest[a.source]),Qi.mul(p.links[e],forest[a.target]));put(cycleEquations,e*q,component[a.source]*q,Qi.sub(holonomies[e],Qi.identity(q)));}
   RationalComplex[][] fixed=Qi.columns(Qi.kernel(cycleEquations),components*q);parallelDimension=fixed[0].length;parallelBasis=Qi.mul(forestEmbedding,fixed);
   need(Qi.isZero(Qi.mul(laplacian,parallelBasis))&&Qi.rank(parallelBasis)==parallelDimension&&dimension-Qi.rank(laplacian)==parallelDimension,"FULL Laplacian kernel equals transported common holonomy fixed space, not selected profiles");
   // Endomorphisms of this equipped graph connection, not a second action-isotropy engine.
   // Root restriction is an algebra isomorphism to the simultaneous cycle commutant.
   endomorphismEquations=Qi.zero(Math.max(1,edgeCount*q*q),components*q*q);
   for(int e=0;e<edgeCount;e++){int c=component[edges(p.equipment.source).get(e).source];for(int i=0;i<q;i++)for(int j=0;j<q;j++){RationalComplex[][] unit=Qi.zero(q,q);unit[i][j]=Qi.ONE;RationalComplex[][] d=Qi.commutator(unit,holonomies[e]);for(int a=0;a<q;a++)for(int b=0;b<q;b++)endomorphismEquations[e*q*q+a*q+b][c*q*q+i*q+j]=d[a][b];}}
   endomorphismBasis=Qi.columns(Qi.kernel(endomorphismEquations),components*q*q);endomorphismDimension=endomorphismBasis[0].length;
   for(int j=0;j<endomorphismDimension;j++)parallelEndomorphism(Qi.column(endomorphismBasis,j));
   RationalComplex[][][] mm=new RationalComplex[n][][],gg=new RationalComplex[n][][],xx=new RationalComplex[n][][];RationalComplex[][][][] dd=new RationalComplex[n][n][][];
   for(int v=0;v<n;v++){mm[v]=p.equipment.real(v);gg[v]=p.equipment.metric(v);xx[v]=p.equipment.frame(v);for(int t=0;t<n;t++)dd[v][t]=Session122OverlapSource.block(operator,v*q,q,t*q,q);}
   wilson=new Session120SourceFermionAction.Request(p.equipment.source,q,p.equipment.realSquare,p.equipment.normalization,mm,gg,xx,dd);
  }
  public boolean valid(){return parents!=null&&parents.valid()&&wilson!=null&&wilson.valid()&&connectionIdentity!=null;}
  public RationalComplex[][] metric(){return Qi.copy(metric);}public RationalComplex[][] grading(){return Qi.copy(grading);}public RationalComplex[][] incidence(){return Qi.copy(incidence);}public RationalComplex[][] edgeMetric(){return Qi.copy(edgeMetric);}public RationalComplex[][] laplacian(){return Qi.copy(laplacian);}public RationalComplex[][] kinetic(){return Qi.copy(kinetic);}public RationalComplex[][] operator(){return Qi.copy(operator);}public RationalComplex[][] forestEmbedding(){return Qi.copy(forestEmbedding);}public RationalComplex[][] cycleEquations(){return Qi.copy(cycleEquations);}public RationalComplex[][] parallelBasis(){return Qi.copy(parallelBasis);}public RationalComplex[][] endomorphismEquations(){return Qi.copy(endomorphismEquations);}public RationalComplex[][] endomorphismBasis(){return Qi.copy(endomorphismBasis);}public RationalComplex[][] holonomy(int e){return Qi.copy(holonomies[e]);}public RationalComplex[][] realDefect(int e){return Qi.copy(realDefects[e]);}public int[] componentOf(){return component.clone();}public int[] roots(){return roots.clone();}
  private RationalComplex[][] sharp(RationalComplex[][] x){return Qi.mul(Session107Effective.inverse(metric),Qi.mul(Qi.adjoint(x),metric));}
  public RationalComplex[][] parallelEndomorphism(RationalComplex[] a){
   int q=coefficientDimension;need(a!=null&&a.length==components*q*q,"actual full root endomorphism coordinates");for(RationalComplex z:a)need(z!=null,"exact root coefficient");need(Qi.isZero(Qi.apply(endomorphismEquations,a)),"failed holonomy commutants reject, never project");
   RationalComplex[][] x=Qi.zero(dimension,dimension);for(int v=0;v<vertices;v++){RationalComplex[][] b=Qi.zero(q,q);for(int i=0;i<q;i++)for(int j=0;j<q;j++)b[i][j]=a[component[v]*q*q+i*q+j];put(x,v*q,v*q,Qi.mul(forest[v],Qi.mul(b,Session107Effective.inverse(forest[v]))));}
   for(int e=0;e<edgeCount;e++){Session109SourceIncidence.Edge t=edges(parents.equipment.source).get(e);RationalComplex[][] xv=Session122OverlapSource.block(x,t.source*q,q,t.source*q,q),xt=Session122OverlapSource.block(x,t.target*q,q,t.target*q,q);need(Qi.equal(Qi.mul(xv,parents.links[e]),Qi.mul(parents.links[e],xt)),"actual edge endomorphism square");}
   need(Qi.isZero(Qi.commutator(x,laplacian)),"parallel endomorphisms commute with the assembled Laplacian; not necessarily with odd coefficients/J/action");return x;
  }
  /** General noncommuting square. Omitting r[L,Q] is NOT licensed. */
  public RationalComplex[][] hermitianKernelSquare(Rational mass){need(mass!=null,"actual mass");RationalComplex[][] r=Qi.sub(Qi.scale(laplacian,parents.wilsonWeight),Qi.scale(Qi.identity(dimension),mass)),h=Qi.mul(grading,Qi.sub(operator,Qi.scale(Qi.identity(dimension),mass))),rhs=Qi.add(Qi.sub(Qi.mul(r,r),Qi.mul(kinetic,kinetic)),Qi.commutator(r,kinetic));need(Qi.equal(Qi.mul(h,h),rhs),"full noncommuting Wilson-kernel square");return rhs;}
 }
 public static final class OverlapRequest implements java.io.Serializable {
  public final Result source;public final Rational mass,spacing;private final Rational[] polynomial;
  public OverlapRequest(Result s,Rational m,Rational a,Rational[] p){need(s!=null&&s.valid(),"actual assembled connection parent");new Session122OverlapSource.Request(s.wilson,s.grading(),m,a,p);source=s;mass=m;spacing=a;polynomial=p.clone();}
  public boolean valid(){return source!=null&&source.valid();}
 }
 public static Session122OverlapSource.Request overlapInput(OverlapRequest p){need(p!=null&&p.valid(),"actual assembled connection-to-overlap request");return new Session122OverlapSource.Request(p.source.wilson,p.source.grading(),p.mass,p.spacing,p.polynomial);}
 public static final class TransportRequest implements java.io.Serializable {
  public final Result source;private final RationalComplex[][][] frames;
  public TransportRequest(Result s,RationalComplex[][][] t){need(s!=null&&s.valid(),"actual connection parent");s.parents.equipment.inFrame(t);source=s;frames=copy(t);}
  public boolean valid(){return source!=null&&source.valid();}
  public RationalComplex[][] frame(int v){return Qi.copy(frames[v]);}
 }
 public static Result transport(TransportRequest p){need(p!=null&&p.valid(),"actual all-equipment connection transport");Result b=new Result(p.source.parents.inFrame(p.frames),p);RationalComplex[][] t=Session122OverlapSource.local(p.frames,b.vertices,b.coefficientDimension),ti=Session107Effective.inverse(t);
  need(Qi.equal(b.laplacian,Qi.mul(ti,Qi.mul(p.source.laplacian,t)))&&Qi.equal(b.kinetic,Qi.mul(ti,Qi.mul(p.source.kinetic,t)))&&Qi.equal(b.operator,Qi.mul(ti,Qi.mul(p.source.operator,t))),"source-edge assembly naturality");need(b.parallelDimension==p.source.parallelDimension&&b.endomorphismDimension==p.source.endomorphismDimension,"holonomy fixed and commutant dimensions are frame independent");return b;
 }
 private static void put(RationalComplex[][] a,int r,int c,RationalComplex[][] b){Session120SingularFermionDescent.put(a,r,c,b);}
 private static void add(RationalComplex[][] a,int r,int c,RationalComplex[][] b){for(int i=0;i<b.length;i++)for(int j=0;j<b[i].length;j++)a[r+i][c+j]=a[r+i][c+j].add(b[i][j]);}
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual source-edge connection request");return new Result(p);}
}
