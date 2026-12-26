package mathematics.jordan;
import java.util.*;

/** Finite intrinsic admission inside fixed complex E8. Existing root and Dynkin
 * owners only. Consumes, and does not rerun, the S106 quotient construction. */
public final class Session107IntrinsicParabolic {
 private Session107IntrinsicParabolic(){}
 public static final class Deletion implements java.io.Serializable {
  public final int bourbakiNode,depth;public final String leviType;public final List<String> simpleFactors;
  private Deletion(int n,int d,String t,List<String> fs){bourbakiNode=n;depth=d;leviType=t;simpleFactors=Collections.unmodifiableList(fs);}
 }
 public static final class Result implements java.io.Serializable {
  public final Session106Generated.Result generated;public final ExceptionalLieData rootParent;public final List<Deletion> domain;public final Deletion admitted;public final int familyRank;
  public final String scope="E8_COMPLEX_MAXIMAL_PARABOLICS_ONLY; D5_SIMPLE_LEVI_FACTOR; single conjugacy CLASS, not source point; AD229 retained";
  public final String naturality="Conjugacy transports nilradical, derived ideal, quotient, Levi action and evaluation; opposite parabolic dualizes complex chirality/family. Actual S106 representative retained, no canonical conjugator or orientation selection.";
  private Result(Session106Generated.Result g,List<Deletion> ds,Deletion a){generated=g;rootParent=g.parents.parabolic.parent;domain=Collections.unmodifiableList(ds);admitted=a;familyRank=g.common.dimension;}
  public boolean valid(){return generated.valid()&&domain.size()==8&&admitted!=null;}
  public List<BroaderParabolic> broaderDomain(){return broader(this);}
 }
 public static Result construct(Session106Generated.Result g){Session107TensorLaws.need(g!=null&&g.valid(),"actual completed generated quotient parent");Session106Parabolic.Result p=g.parents.parabolic;Session94Strat.E8 e=Session94Strat.e8();List<Integer> simples=new ArrayList<>();for(int[] s:Session94Strat.SIMPLE)simples.add(E8SubsystemClassification.idx(s));List<Deletion> ds=new ArrayList<>();Deletion admitted=null;
  for(int node=0;node<8;node++){List<Integer> levi=new ArrayList<>(simples);levi.remove(node);List<String> factors=new ArrayList<>();for(List<Integer> component:E8SubsystemClassification.components(levi))factors.add(E8SubsystemClassification.compType(component));Collections.sort(factors);int maximum=0;for(int[] root:e.roots){int[] r=root.clone();int[] wordRoot=r; // coefficients via the existing Cartan/root convention
    // q_node is found from the inverse Gram matrix of the fixed simple basis.
    int coefficient=coefficient(wordRoot,node);maximum=Math.max(maximum,coefficient);
   }Deletion d=new Deletion(node+1,maximum,E8SubsystemClassification.type(levi),factors);ds.add(d);if(factors.contains("D5")){Session107TensorLaws.need(admitted==null,"unique D5 simple Levi factor in eight-deletion domain");admitted=d;}}
  Session107TensorLaws.need(admitted!=null&&admitted.bourbakiNode==p.deletedNode&&admitted.depth==4,"consumed grading has admitted intrinsic maximal-parabolic class and depth four");Session107TensorLaws.need(p.matchingDeletedNodes.size()==1&&p.matchingDeletedNodes.get(0)==admitted.bourbakiNode,"existing Weyl-dominant comparison matches intrinsic admission");return new Result(g,ds,admitted);
 }
 public static final class BroaderParabolic implements java.io.Serializable {public final int leviMask,quotientRootDimension,nilradicalDimension;public final List<String> factors;BroaderParabolic(int m,int q,int n,List<String> f){leviMask=m;quotientRootDimension=q;nilradicalDimension=n;factors=Collections.unmodifiableList(f);}}
 /** All256 standard Levi subsets: a finite counterdomain audit, not an
  * assertion that every quotient is a pure spinor tensor family. */
 public static List<BroaderParabolic> broader(Result p){Session107TensorLaws.need(p!=null&&p.valid(),"actual intrinsic parent");List<Integer> simple=new ArrayList<>();for(int[] s:Session94Strat.SIMPLE)simple.add(E8SubsystemClassification.idx(s));List<int[]> coefficients=new ArrayList<>();for(int[] r:Session94Strat.e8().roots){int[] c=new int[8];for(int i=0;i<8;i++)c[i]=coefficient(r,i);coefficients.add(c);}List<BroaderParabolic> all=new ArrayList<>();for(int mask=0;mask<256;mask++){List<Integer> kept=new ArrayList<>();for(int i=0;i<8;i++)if((mask&(1<<i))!=0)kept.add(simple.get(i));List<String> factors=new ArrayList<>();for(List<Integer> component:E8SubsystemClassification.components(kept))factors.add(E8SubsystemClassification.compType(component));Collections.sort(factors);int q=0,n=0;for(int[] c:coefficients){int degree=0;for(int i=0;i<8;i++)if((mask&(1<<i))==0)degree+=c[i];if(degree<0)n++;if(degree==-1)q++;}all.add(new BroaderParabolic(mask,q,n,factors));}return Collections.unmodifiableList(all);}
 private static mathematics.linear.RationalMatrix inverseSimple;
 /** Existing exact rational engine; not a replacement root system. */
 static synchronized int coefficient(int[] root,int node){if(inverseSimple==null){mathematics.numbers.Rational[][] b=new mathematics.numbers.Rational[8][8];for(int i=0;i<8;i++)for(int j=0;j<8;j++)b[i][j]=mathematics.numbers.Rational.of(Session94Strat.SIMPLE[j][i]);inverseSimple=new mathematics.linear.RationalMatrix(b).inverse();}mathematics.numbers.Rational z=mathematics.numbers.Rational.ZERO;for(int i=0;i<8;i++)z=z.add(inverseSimple.get(node,i).multiply(mathematics.numbers.Rational.of(root[i])));Session107TensorLaws.need(z.denominator().equals(java.math.BigInteger.ONE),"integral simple-root coefficient");return z.numerator().intValueExact();}
}
