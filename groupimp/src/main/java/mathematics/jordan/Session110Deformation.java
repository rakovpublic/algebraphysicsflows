package mathematics.jordan;
import mathematics.numbers.*;import mathematics.representation.SparseRationalSystem;import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Factored affine-cone configuration Zariski tangent / common complexified Spin action.
 * Vertex tangent frames have size16x11, edge operators size<=19x22. NO dense16|V|
 * representation is constructed. Global elimination uses the existing sparse Q engine,
 * restricting scalars Q(i)/Q, not a new Hom/representation solver.
 * Multiple-edge configurations may be singular: this is H^1 of the linearized constraints,
 * not a claim that every infinitesimal variation integrates. */
public final class Session110Deformation {
 private Session110Deformation(){}
 public static final class Edge implements java.io.Serializable {
  public final int source,target;private final RationalComplex[][] M,K,C,left,right;
  private Edge(int x,int y,Session110Normal.Bundle p){source=x;target=y;Session110Normal.Result a=p.vertices.get(x),b=p.vertices.get(y);
   M=Qi.zero(10,10);RationalComplex[][] A=a.annihilator(),B=b.annihilator();for(int i=0;i<10;i++)for(int j=0;j<5;j++){M[i][j]=A[i][j];M[i][5+j]=B[i][j];}
   need(Qi.rank(M)==7,"actual A1 exact rank-seven stratum; lower ranks need a different tangent-cone analysis");
   K=Qi.columns(Qi.kernel(M),10);C=Qi.transpose(Qi.columns(Qi.kernel(Qi.transpose(M)),10));
   need(K[0].length==3&&C.length==3,"actual kernel and cokernel of rank-seven frame matrix");
   left=Qi.zero(19,11);right=Qi.zero(19,11);
   RationalComplex[] px=a.parents.point(),py=b.parents.point();
   for(int j=0;j<11;j++){
    RationalComplex[] u=Qi.column(a.tangent(),j),v=Qi.column(b.tangent(),j);
    RationalComplex[] dl=flatten(Qi.mul(C,Qi.mul(concat(annihilatorVariation(a,u),Qi.zero(10,5)),K)));
    RationalComplex[] dr=flatten(Qi.mul(C,Qi.mul(concat(Qi.zero(10,5),annihilatorVariation(b,v)),K)));
    RationalComplex[] bl=p.parent.tensor.beta(u,py),br=p.parent.tensor.beta(px,v);
    for(int i=0;i<10;i++){left[i][j]=bl[i];right[i][j]=br[i];}for(int i=0;i<9;i++){left[10+i][j]=dl[i];right[10+i][j]=dr[i];}
   }
  }
  public RationalComplex[][] frameMatrix(){return Qi.copy(M);}public RationalComplex[][] kernel(){return Qi.copy(K);}public RationalComplex[][] cokernel(){return Qi.copy(C);}public RationalComplex[][] left(){return Qi.copy(left);}public RationalComplex[][] right(){return Qi.copy(right);}
 }
 static RationalComplex[][] concat(RationalComplex[][] a,RationalComplex[][] b){RationalComplex[][] M=Qi.zero(a.length,a[0].length+b[0].length);for(int i=0;i<M.length;i++){System.arraycopy(a[i],0,M[i],0,a[i].length);System.arraycopy(b[i],0,M[i],a[i].length,b[i].length);}return M;}
 static RationalComplex[] flatten(RationalComplex[][] A){RationalComplex[] f=Qi.zeros(A.length*A[0].length);for(int i=0;i<A.length;i++)for(int j=0;j<A[i].length;j++)f[i*A[i].length+j]=A[i][j];return f;}
 /** Source-induced Grassmannian variation: c(delta l)p=-c(l)delta p.
  * The solution is defined modulo L_p (Stiefel-frame gauge), NOT a new physical variation. */
 public static RationalComplex[][] annihilatorVariation(Session110Normal.Result n,RationalComplex[] u){n.tangentCoordinates(u);RationalComplex[] p=Session110Polarization.full(n.parents.point()),du=Session110Polarization.full(u);RationalComplex[][] A=Qi.zero(16,10);
  for(int a=0;a<10;a++){RationalComplex[] cp=Session86Gauge.apply(Session86Gauge.cop(a),p);for(int i=0;i<16;i++)A[i][a]=cp[Session84Base.ODD[i]];}
  RationalComplex[][] L=n.annihilator(),out=Qi.zero(10,5);
  // A has rank FIVE, not full column rank ten. Solve on its actual pivot image,
  // then embed with free coordinates zero: a Stiefel gauge choice modulo L_p.
  List<Integer> piv=Qi.rref(Qi.copy(A));need(piv.size()==5,"actual pure annihilation image rank5");List<RationalComplex[]> cols=new ArrayList<>();for(int i:piv)cols.add(Qi.column(A,i));RationalComplex[][] image=Qi.columns(cols,16);
  for(int j=0;j<5;j++){RationalComplex[] rhs=Qi.zeros(16);for(int a=0;a<10;a++)if(!Qi.isZero(L[a][j])){RationalComplex[] v=Session86Gauge.apply(Session86Gauge.cop(a),du);for(int i=0;i<16;i++)rhs[i]=rhs[i].subtract(L[a][j].multiply(v[Session84Base.ODD[i]]));}RationalComplex[] dl=Qi.solve(image,rhs);for(int i=0;i<piv.size();i++)out[piv.get(i)][j]=dl[i];need(Qi.equal(Qi.apply(A,Qi.column(out,j)),rhs),"pure tangent induces actual annihilator variation");}return out;
 }
 public static final class Complex implements java.io.Serializable {
  public final Session110Normal.Bundle parent;public final List<Edge> edges;
  public final int localCoordinates=11,complexConstraintRank,tangentDimension,actionRank,stabilizerDimension,quotientDimension;
  public final String scope="AFFINE_NONZERO_PURE_CONFIGURATION_ZARISKI_TANGENT; FIXED_VECTOR_STABILIZER; NOT_FULL_SPIN_MODULE_OR_PHYSICAL_FAMILIES";
  private final SparseRationalSystem constraints,actionImage;private final List<Map<Integer,Rational>> tangentBasis,quotientBasis,stabilizer;
  private final List<Map<Integer,Rational>> action;
  private Complex(Session110Normal.Bundle p){parent=p;int nv=p.vertices.size(),w=22*nv;constraints=new SparseRationalSystem(w);List<Edge> es=new ArrayList<>();
   Session85Complex.Cx cx=Session91Base.cxs().get(p.parent.parent.parents.complex);
   for(int[] e:cx.edges){Edge d=new Edge(e[0],e[1],p);es.add(d);for(int i=0;i<19;i++){Map<Integer,RationalComplex> row=new TreeMap<>();for(int j=0;j<11;j++){put(row,11*d.source+j,d.left[i][j]);put(row,11*d.target+j,d.right[i][j]);}addComplex(constraints,row);}}
   edges=Collections.unmodifiableList(es);complexConstraintRank=constraints.rank()/2;need(constraints.rank()%2==0,"complex-linear constraint rank");tangentDimension=11*nv-complexConstraintRank;tangentBasis=freeze(constraints.sparseNullspace());
   action=new ArrayList<>();actionImage=new SparseRationalSystem(w);SparseRationalSystem stab=new SparseRationalSystem(90);
   for(int t=0;t<45;t++){List<RationalComplex[]> v=new ArrayList<>();for(Session110Normal.Result n:p.vertices)v.add(Qi.apply(Session110Polarization.spin(t),n.parents.point()));Map<Integer,Rational> r=coordinates(v);need(annihilates(r),"common source Lie action preserves ALL purity and determinantal edge constraints");Map<Integer,Rational> ir=timesI(r);action.add(r);action.add(ir);actionImage.add(r);actionImage.add(ir);}
   actionRank=actionImage.rank()/2;need(actionImage.rank()%2==0,"complex source-action rank");stabilizerDimension=45-actionRank;quotientDimension=tangentDimension-actionRank;
   for(int v=0;v<nv;v++)for(int j=0;j<11;j++){Map<Integer,RationalComplex> row=new TreeMap<>();for(int t=0;t<45;t++)put(row,t,coefficient(action.get(2*t),11*v+j));addComplex(stab,row);}
   stabilizer=freeze(stab.sparseNullspace());need(stabilizer.size()==2*stabilizerDimension,"actual fixed-configuration vector stabilizer");
   SparseRationalSystem total=new SparseRationalSystem(w);for(Map<Integer,Rational> r:action)total.add(r);List<Map<Integer,Rational>> qb=new ArrayList<>();for(Map<Integer,Rational> r:tangentBasis)if(total.add(r))qb.add(actionImage.remainder(r));quotientBasis=freeze(qb);need(quotientBasis.size()==2*quotientDimension,"actual quotient representatives, not a desired dimension");
  }
  public boolean valid(){return parent.valid()&&quotientDimension>=0;}
  public List<Map<Integer,Rational>> tangentBasis(){return freeze(tangentBasis);}public List<Map<Integer,Rational>> quotientBasis(){return freeze(quotientBasis);}public List<Map<Integer,Rational>> stabilizerBasis(){return freeze(stabilizer);}public List<Map<Integer,Rational>> actionVectors(){return freeze(action);}
  public List<RationalComplex[]> reconstruct(Map<Integer,Rational> c){checkCoordinates(c);List<RationalComplex[]> v=new ArrayList<>();for(int i=0;i<parent.vertices.size();i++){RationalComplex[] x=Qi.zeros(11);for(int j=0;j<11;j++)x[j]=coefficient(c,11*i+j);v.add(Qi.apply(parent.vertices.get(i).tangent(),x));}return Collections.unmodifiableList(v);}
  public Map<Integer,Rational> coordinates(List<RationalComplex[]> v){need(v!=null&&v.size()==parent.vertices.size(),"factored actual configuration variations");Map<Integer,Rational> out=new TreeMap<>();for(int i=0;i<v.size();i++){RationalComplex[] c=parent.vertices.get(i).tangentCoordinates(v.get(i));for(int j=0;j<11;j++){if(c[j].real.signum()!=0)out.put(2*(11*i+j),c[j].real);if(c[j].imaginary.signum()!=0)out.put(2*(11*i+j)+1,c[j].imaginary);}}return Collections.unmodifiableMap(out);}
  private void checkCoordinates(Map<Integer,Rational> c){need(c!=null,"actual variation coordinates");for(Map.Entry<Integer,Rational> e:c.entrySet())need(e.getKey()>=0&&e.getKey()<22*parent.vertices.size()&&e.getValue()!=null,"factored coordinate address");}
  public boolean annihilates(Map<Integer,Rational> c){checkCoordinates(c);for(Map<Integer,Rational> r:constraintRows()){Rational s=Rational.ZERO;for(Map.Entry<Integer,Rational> e:r.entrySet())s=s.add(e.getValue().multiply(c.getOrDefault(e.getKey(),Rational.ZERO)));if(s.signum()!=0)return false;}return true;}
  /** Export original sparse rows, not producer verdict strings. */
  public List<Map<Integer,Rational>> constraintRows(){List<Map<Integer,Rational>> rows=new ArrayList<>();for(Edge d:edges)for(int i=0;i<19;i++){Map<Integer,RationalComplex> row=new TreeMap<>();for(int j=0;j<11;j++){put(row,11*d.source+j,d.left[i][j]);put(row,11*d.target+j,d.right[i][j]);}rows.addAll(realRows(row));}return freeze(rows);}
  public Map<Integer,Rational> quotient(List<RationalComplex[]> v){Map<Integer,Rational> c=coordinates(v);need(annihilates(c),"actual determinantal incidence tangent, not just polarization equations");return actionImage.remainder(c);}
  /** Only the FIXED-vector stabilizer acts on this same tangent/quotient. */
  public List<RationalComplex[]> act(RationalComplex[] z,List<RationalComplex[]> v){need(z!=null&&z.length==45,"actual source Lie coefficients");Map<Integer,Rational> c=coordinates(v);need(annihilates(c),"admissible configuration tangent");RationalComplex[][] S=Qi.zero(16,16);for(int t=0;t<45;t++)S=Qi.add(S,Qi.scale(Session110Polarization.spin(t),z[t]));for(Session110Normal.Result n:parent.vertices)need(Qi.isZero(Qi.apply(S,n.parents.point())),"only fixed-configuration stabilizer acts at p; moving full Spin category is invalid");List<RationalComplex[]> o=new ArrayList<>();for(RationalComplex[] u:v)o.add(Qi.apply(S,u));need(annihilates(coordinates(o)),"stabilizer preserves constraints");return Collections.unmodifiableList(o);}
 }
 public static Complex construct(Session110Normal.Bundle p){need(p!=null&&p.valid(),"actual nonzero pure normal bundle parent");return new Complex(p);}
 public static List<RationalComplex[]> restrict(Session109SourceMultiplicity.Restriction map,Complex coarse,Complex fine,List<RationalComplex[]> v){need(map!=null&&map.valid()&&coarse!=null&&fine!=null&&map.parents.from.parent==coarse.parent.parent.parent&&map.parents.to.parent==fine.parent.parent.parent,"same actual S109 restriction/incidence parents, not a filled history arrow");need(fine.annihilates(fine.coordinates(v)),"fine admissible variation");List<RationalComplex[]> out=map.pullback(v);need(coarse.annihilates(coarse.coordinates(out)),"actual restriction chain square");return out;}
 static void put(Map<Integer,RationalComplex> m,int j,RationalComplex q){if(!Qi.isZero(q))m.merge(j,q,RationalComplex::add);}
 static RationalComplex coefficient(Map<Integer,Rational> x,int j){return new RationalComplex(x.getOrDefault(2*j,Rational.ZERO),x.getOrDefault(2*j+1,Rational.ZERO));}
 static List<Map<Integer,Rational>> realRows(Map<Integer,RationalComplex> row){Map<Integer,Rational> re=new TreeMap<>(),im=new TreeMap<>();for(Map.Entry<Integer,RationalComplex> e:row.entrySet()){int j=2*e.getKey();RationalComplex a=e.getValue();if(a.real.signum()!=0){re.put(j,a.real);im.put(j+1,a.real);}if(a.imaginary.signum()!=0){re.put(j+1,a.imaginary.negate());im.put(j,a.imaginary);}}return Arrays.asList(re,im);}
 static void addComplex(SparseRationalSystem s,Map<Integer,RationalComplex> row){for(Map<Integer,Rational> r:realRows(row))s.add(r);}
 static Map<Integer,Rational> timesI(Map<Integer,Rational> x){Map<Integer,Rational> y=new TreeMap<>();for(Map.Entry<Integer,Rational> e:x.entrySet())y.put(e.getKey()^1,(e.getKey()&1)==0?e.getValue():e.getValue().negate());return Collections.unmodifiableMap(y);}
 static List<Map<Integer,Rational>> freeze(List<Map<Integer,Rational>> xs){List<Map<Integer,Rational>> out=new ArrayList<>();for(Map<Integer,Rational> x:xs)out.add(Collections.unmodifiableMap(new TreeMap<>(x)));return Collections.unmodifiableList(out);}
}
