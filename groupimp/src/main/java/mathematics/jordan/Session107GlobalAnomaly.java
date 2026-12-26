package mathematics.jordan;
import java.util.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Representation-specific global anomaly proof by extension, NOT a new bordism
 * engine or a claim about arbitrary representations of the quotient. Ordinary
 * four-dimensional Spin backgrounds, connected physical Z6 quotient only. */
public final class Session107GlobalAnomaly {
 private Session107GlobalAnomaly(){}
 public static final class Result implements java.io.Serializable {
  public final Session107Characters.Result parent;public final RationalMatrix cartanWeights,ahssDifferential;
  public final List<Rational> cubicPolarizations;public final List<Integer> fieldWeights;
  public final int su5BordismDegree5=0;public final boolean quotientAnomalyTrivial=true;
  public final String domain="4D_SPIN; connected G=(SU3xSU2xU1)/Z6; actual 1+Lambda2(C5)+Lambda4(C5), three copies; no gauged family, extra discrete group, non-Spin or Spin-Z4 assertion";
  public final String argument="rho_G is restriction of 1+10+bar5 of SU5 via diag(z^-2 C,z^3 W). Its cubic invariant vanishes. In total AHSS degree5 for Spin bordism of BSU5 only E2[4,1]=Z2 survives the E2 page; d2:H6(BSU5;Z)->H4(BSU5;Z2) is onto since Sq2(c2)=c3 mod2. Therefore Omega5^Spin(BSU5)=0 and the anomaly pulls back trivially to EVERY G bundle, including non-liftable quotient bundles. This does not infer quotient gaugeability merely from pi4 of its cover.";
  private Result(Session107Characters.Result c,RationalMatrix w,List<Rational> p,List<Integer> fs){parent=c;cartanWeights=w;cubicPolarizations=Collections.unmodifiableList(p);fieldWeights=Collections.unmodifiableList(fs);ahssDifferential=new RationalMatrix(new Rational[][]{{Rational.ONE}});}
  public boolean valid(){return parent.valid()&&parent.wittenParity==0;}
 }
 public static final class RepresentationResult implements java.io.Serializable {
  public final Session107Characters.LiftCharacters parent;public final RationalMatrix cartanWeights,ahssDifferential;public final List<Rational> cubicPolarizations;public final List<Integer> fieldWeights;public final boolean quotientAnomalyTrivial=true;
  public final String domain="ORDINARY_4D_SPIN_CONNECTED_PHYSICAL_Z6; all bundles including non-liftable; no non-Spin/Spin-Z4/disconnected/gauged-family claim";
  private RepresentationResult(Session107Characters.LiftCharacters p,Extension e){parent=p;cartanWeights=e.weights;cubicPolarizations=Collections.unmodifiableList(e.cubic);fieldWeights=Collections.unmodifiableList(e.fields);ahssDifferential=new RationalMatrix(new Rational[][]{{Rational.ONE}});}
  public boolean valid(){return parent.valid()&&parent.wittenParity==0;}
 }
 private static final class Extension {RationalMatrix weights;List<Rational> cubic;List<Integer> fields;Extension(RationalMatrix w,List<Rational> c,List<Integer> f){weights=w;cubic=c;fields=f;}}
 public static RepresentationResult fromLift(Session107Characters.LiftCharacters c){need(c!=null&&c.valid()&&c.physicalKernel.size()==6&&c.wittenParity==0,"actual faithful connected quotient and representation parity");Extension e=extension(c.parent.exterior(),c.parent.fieldBlocks());need(e.fields.equals(c.primitive.subList(0,6)),"same actual lift/exterior characters for SU5 extension");return new RepresentationResult(c,e);}
 public static Result construct(Session107Characters.Result c){need(c!=null&&c.valid()&&c.primitiveLine().equals(Arrays.asList(1,-4,2,-3,6,0,3))&&c.physicalKernel.size()==6,"actual reconstructed connected Z6 quotient");Extension e=extension(c.parent.parents.scalar.parent.parent,c.parent.slots.fieldBlocks());need(e.fields.equals(c.primitiveLine().subList(0,6)),"actual exterior action restricts to reconstructed primitive characters");need(c.wittenParity==0,"actual Witten parity");return new Result(c,e.weights,e.cubic,e.fields);}
 private static Extension extension(ExteriorModuleFamily f,int[] slots){List<Integer> masks=Session106Generated.masks();need(f.fundamental.dimension==5&&f.even.dimension==masks.size(),"actual even exterior C5 parent");Rational[][] weights=new Rational[masks.size()][4];for(int i=0;i<masks.size();i++)for(int j=0;j<4;j++){int value=((masks.get(i)&(1<<j))!=0?1:0)-((masks.get(i)&16)!=0?1:0);weights[i][j]=Rational.of(value);}RationalMatrix W=new RationalMatrix(weights);List<Rational> cubic=new ArrayList<>();for(int a=0;a<4;a++)for(int b=0;b<4;b++)for(int d=0;d<4;d++){Rational trace=Rational.ZERO;for(int i=0;i<W.rows();i++)trace=trace.add(W.get(i,a).multiply(W.get(i,b)).multiply(W.get(i,d)));need(trace.signum()==0,"actual SU5 cubic invariant polarization vanishes");cubic.add(trace);}List<Integer> fields=new ArrayList<>();for(int slot:slots){ExteriorModuleFamily.Block b=f.blocks.get(slot);fields.add(-2*b.colourDegree+3*b.weakDegree);}
  // Splitting-principle verification of Sq2(c2)=c1*c2+c3 over F2.
  Map<String,Integer> sq=new HashMap<>(),rhs=new HashMap<>();for(int i=0;i<5;i++)for(int j=i+1;j<5;j++){monomial(sq,i,i,j);monomial(sq,i,j,j);for(int k=0;k<5;k++)monomial(rhs,i,j,k);}for(int i=0;i<5;i++)for(int j=i+1;j<5;j++)for(int k=j+1;k<5;k++)monomial(rhs,i,j,k);need(sq.equals(rhs),"Chern-root Steenrod differential identity mod2");return new Extension(W,cubic,fields);
 }
 static void monomial(Map<String,Integer> p,int i,int j,int k){int[] a={i,j,k};Arrays.sort(a);String s=Arrays.toString(a);if(p.containsKey(s))p.remove(s);else p.put(s,1);}
}
