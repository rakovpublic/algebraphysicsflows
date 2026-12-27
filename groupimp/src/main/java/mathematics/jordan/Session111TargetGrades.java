package mathematics.jordan;

import mathematics.numbers.*;
import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Disjoint S111 target-side audit. Does NOT construct or replace the owned S110
 * Jordan/Clifford/graded producer. All brackets delegate to the actual S94 parent;
 * grading comes from S106 integer cocharacter, NEVER S94's mod-five array. */
public final class Session111TargetGrades {
 private Session111TargetGrades(){}
 static List<Integer> freeze(Collection<Integer> v){return Collections.unmodifiableList(new ArrayList<>(v));}
 static int[][] cp(int[][] v){int[][] z=new int[v.length][];for(int i=0;i<v.length;i++)z[i]=v[i].clone();return z;}
 static RationalComplex[][] cp(RationalComplex[][] v){return Qi.copy(v);}
 static int weight(int r,int a){return Session94Strat.dot(Session94Strat.e8().roots.get(r),Session94Strat.e8().roots.get(a));}
 static List<Integer> generators(Collection<Integer> roots){List<Integer> z=new ArrayList<>();for(int r:roots)z.add(r+8);return z;}
 static boolean highest(int r,List<Integer> simple){for(int a:simple)if(!Session94Strat.br(Session94Strat.e8(),a+8,r+8).isEmpty())return false;return true;}
 static int[] weights(int r,List<Integer> simple){int[] w=new int[simple.size()];for(int i=0;i<w.length;i++)w[i]=weight(r,simple.get(i));return w;}
 static Map<Integer,List<Integer>> paths(int seed,List<Integer> simple,Collection<Integer> allowed){Map<Integer,List<Integer>> p=new LinkedHashMap<>();p.put(seed,Collections.emptyList());Deque<Integer> q=new ArrayDeque<>();q.add(seed);while(!q.isEmpty()){int r=q.remove();for(int a:simple){int lo=E8SubsystemClassification.neg(a);for(int g:Session94Strat.br(Session94Strat.e8(),lo+8,r+8).keySet())if(g>=8&&allowed.contains(g-8)&&!p.containsKey(g-8)){List<Integer> w=new ArrayList<>(p.get(r));w.add(lo);p.put(g-8,w);q.add(g-8);}}}return p;}
 static int imageRoot(int seed,List<Integer> path,int[] sign){int r=seed;for(int a:path){Map<Integer,Integer> b=Session94Strat.br(Session94Strat.e8(),a+8,r+8);need(b.size()==1,"actual nonzero lowering word");Map.Entry<Integer,Integer> e=b.entrySet().iterator().next();need(e.getKey()>=8,"lowering word stays in nonzero grade");r=e.getKey()-8;sign[0]*=e.getValue();}return r;}
 public static final class Piece implements java.io.Serializable {
  public final Session106Parabolic.Result parent;public final int grade,dimension;public final List<Integer> roots,d5Highest,a2Highest,jointHighest;
  private final int[][] jointWeights;
  private Piece(Session106Parabolic.Result p,int q,List<Integer> rs,List<Integer> d,List<Integer> a){parent=p;grade=q;roots=freeze(rs);dimension=rs.size()+(q==0?8:0);List<Integer> dh=new ArrayList<>(),ah=new ArrayList<>(),jh=new ArrayList<>();List<Integer> all=new ArrayList<>(d);all.addAll(a);for(int r:rs){if(highest(r,d))dh.add(r);if(highest(r,a))ah.add(r);if(highest(r,all))jh.add(r);}d5Highest=freeze(dh);a2Highest=freeze(ah);jointHighest=freeze(jh);jointWeights=new int[jh.size()][];for(int i=0;i<jh.size();i++)jointWeights[i]=weights(jh.get(i),all);if(q!=0){need(jh.size()==1,"unique joint highest weight from actual root actions");need(paths(jh.get(0),all,rs).size()==rs.size(),"full cyclic lowering support, not dimension-guessed irreducibility");}}
  public int[][] highestWeights(){return cp(jointWeights);}
 }
 /** A Hom basis from an ACTUAL D5 subspace in grade -1 (or +1), not a copied
  * native Jordan grade. Source-pair identification remains a predecessor task. */
 public static final class Hom implements java.io.Serializable {
  public final Session106Parabolic.Result parent;public final int referenceGrade,targetGrade;public final List<Integer> referenceRoots,targetRoots,highestRoots;
  private final List<RationalComplex[][]> maps;
  private Hom(int ref,int q,Piece source,Piece target,List<Integer> d){need(source.parent==target.parent,"same actual root-action parent");parent=source.parent;referenceGrade=ref;targetGrade=q;int seed=source.jointHighest.get(0);Map<Integer,List<Integer>> p=paths(seed,d,source.roots);referenceRoots=freeze(p.keySet());targetRoots=target.roots;List<Integer> hs=new ArrayList<>();maps=new ArrayList<>();for(int h:target.d5Highest)if(Arrays.equals(weights(seed,d),weights(h,d))){RationalComplex[][] M=Qi.zero(target.roots.size(),p.size());int col=0;for(Map.Entry<Integer,List<Integer>> x:p.entrySet()){int[] s={1},t={1};int rr=imageRoot(h,x.getValue(),s);imageRoot(seed,x.getValue(),t);M[target.roots.indexOf(rr)][col++]=Qi.of(s[0]*t[0],0);}hs.add(h);maps.add(M);}highestRoots=freeze(hs);
   // New target-Hom identity controls; no old D5-D5 Lie/Schur census.
   // D5 root actions also imply its coroot actions by their brackets;
   // the other three Cartan directions must NOT be imposed as D5 equations.
   List<Integer> gs=generators(E8SubsystemClassification.closure(d));
   for(RationalComplex[][] M:maps)for(int g:gs)need(Qi.equal(Qi.mul(action(g,target.roots),M),Qi.mul(M,action(g,referenceRoots))),"every actual D5 root action on Hom basis");
   need(q!=0||maps.isEmpty(),"no half-spin in grade-zero adjoint plus trivial summands");
  }
  public int dimension(){return maps.size();}
  public RationalComplex[][] evaluate(RationalComplex[] c){need(c!=null&&c.length==dimension(),"complete unfixed target-Hom coefficient count");RationalComplex[][] M=Qi.zero(targetRoots.size(),referenceRoots.size());for(int j=0;j<c.length;j++){need(c[j]!=null,"exact target-Hom coefficient field Q(i)");M=Qi.add(M,Qi.scale(maps.get(j),c[j]));}return M;}
  public RationalComplex[] reconstruct(RationalComplex[][] M){need(M!=null&&M.length==targetRoots.size(),"actual target-Hom output carrier");for(RationalComplex[] row:M)need(row!=null&&row.length==referenceRoots.size(),"actual target-Hom reference carrier");RationalComplex[] c=Qi.zeros(dimension());for(int j=0;j<c.length;j++)c[j]=M[targetRoots.indexOf(highestRoots.get(j))][0];need(Qi.equal(evaluate(c),M),"outside complete actual target-Hom space");return c;}
  public List<RationalComplex[][]> basis(){List<RationalComplex[][]> z=new ArrayList<>();for(RationalComplex[][] M:maps)z.add(cp(M));return Collections.unmodifiableList(z);}
 }
 static RationalComplex[][] action(int g,List<Integer> rs){RationalComplex[][] M=Qi.zero(rs.size(),rs.size());for(int j=0;j<rs.size();j++)for(Map.Entry<Integer,Integer> e:Session94Strat.br(Session94Strat.e8(),g,rs.get(j)+8).entrySet()){int i=rs.indexOf(e.getKey()-8);need(i>=0,"actual D5 stable root subspace");M[i][j]=Qi.of(e.getValue(),0);}return M;}
 public static final class Result implements java.io.Serializable {
  public final Session106Parabolic.Result parent;public final ExceptionalLieData rootParent;
  private final Session94Strat.E8 bracketParent;
  public final List<Integer> d5Simple,a2Simple,d5Roots,a2Roots,fullD5CentralizerRoots,a2CommutingRoots;
  public final List<Piece> pieces;public final List<Hom> homs;
  public final int leviCenterDimension,leviD5CentralizerDimension,fullD5CentralizerDimension,degreeThreeBracketRank,degreeThreeCentralizerDimension;
  public final int mixedRoot,mixedInput,mixedOutput;
  public final String field="Q (split target tensors); scalar extension to any characteristic-zero field. NO native-pair descent or compact reality claim";
  public final String scope="ACTUAL_TARGET_ONLY; NO_SOURCE_PAIR_EXTENSION_OR_NATIVE_INDUCTION";
  private final int[] grades;private final RationalComplex[] center;
  private final RationalComplex[][] fullCentralizerCartan;
  private final List<int[]> brackets;
  private Result(Session106Parabolic.Result p){need(p!=null&&p.valid(),"actual immutable S106 parabolic parent");parent=p;rootParent=p.parent;bracketParent=Session94Strat.e8();grades=new int[240];List<Integer> zero=new ArrayList<>();for(int r=0;r<240;r++){int[] x=bracketParent.roots.get(r);grades[r]=x[5]+x[6]+x[7];need(grades[r]==p.grades()[r],"S106 actual integer cocharacter agreement");if(grades[r]==0)zero.add(r);}
   List<Integer> d=new ArrayList<>(),a=new ArrayList<>();for(List<Integer> c:E8SubsystemClassification.components(p.leviSimple)){String t=E8SubsystemClassification.compType(c);if(t.equals("D5"))d.addAll(c);else if(t.equals("A2"))a.addAll(c);else need(false,"unexpected actual Levi factor");}d5Simple=freeze(d);a2Simple=freeze(a);d5Roots=freeze(E8SubsystemClassification.closure(d));a2Roots=freeze(E8SubsystemClassification.closure(a));Set<Integer> union=new TreeSet<>(d5Roots);union.addAll(a2Roots);need(union.equals(new TreeSet<>(zero)),"all actual grade-zero roots accounted for by commuting D5 and A2");
   // Derive central direction from the complete Cartan commuting equations,
   // then impose the ACTUAL grading eigenvalues (not 54 minus 53).
   RationalComplex[][] W=Qi.zero(p.leviSimple.size(),8);for(int i=0;i<W.length;i++)for(int j=0;j<8;j++)W[i][j]=Qi.of(Session94Strat.dot(Session94Strat.SIMPLE[j],bracketParent.roots.get(p.leviSimple.get(i))),0);
   leviCenterDimension=Qi.kernel(W).size();RationalComplex[][] C=Qi.zero(8,8);RationalComplex[] g=Qi.zeros(8);for(int i=0;i<8;i++){g[i]=Qi.of(Session94Strat.SIMPLE[i][5]+Session94Strat.SIMPLE[i][6]+Session94Strat.SIMPLE[i][7],0);for(int j=0;j<8;j++)C[i][j]=Qi.of(bracketParent.cartan[i][j],0);}center=Qi.solve(C,g);need(Qi.isZero(Qi.apply(W,center)),"derived Cartan center, all Levi simple actions");
   for(int r=0;r<240;r++)need(cartanWeight(center,r).equals(Qi.of(grades[r],0)),"grading-center normalization on every root");
   List<Integer> cr=new ArrayList<>();for(int r=0;r<240;r++){boolean ok=true;for(int h:d)if(weight(r,h)!=0)ok=false;if(ok){for(int h:d5Roots)need(Session94Strat.br(bracketParent,r+8,h+8).isEmpty(),"zero-weight root actually commutes with whole D5, not weights alone");cr.add(r);}}
   fullD5CentralizerRoots=freeze(cr);RationalComplex[][] DW=Qi.zero(d.size(),8);for(int i=0;i<d.size();i++)for(int j=0;j<8;j++)DW[i][j]=Qi.of(Session94Strat.dot(Session94Strat.SIMPLE[j],bracketParent.roots.get(d.get(i))),0);List<RationalComplex[]> ck=Qi.kernel(DW);fullCentralizerCartan=Qi.columns(ck,8);fullD5CentralizerDimension=cr.size()+ck.size();int c0=ck.size();for(int r:cr)if(grades[r]==0)c0++;leviD5CentralizerDimension=c0;
   List<Piece> ps=new ArrayList<>();for(int q=-4;q<=4;q++){List<Integer> rs=new ArrayList<>();for(int r=0;r<240;r++)if(grades[r]==q)rs.add(r);ps.add(new Piece(p,q,rs,d,a));}pieces=Collections.unmodifiableList(ps);
   List<Integer> ac=new ArrayList<>();for(int r=0;r<240;r++){boolean ok=true;for(int h:a)if(weight(r,h)!=0)ok=false;if(ok){for(int h:a2Roots)need(Session94Strat.br(bracketParent,r+8,h+8).isEmpty(),"full A2 root centralizer from actions");ac.add(r);}}a2CommutingRoots=freeze(ac);Set<Integer> expectedAC=new TreeSet<>(d5Roots);expectedAC.addAll(piece(3).roots);expectedAC.addAll(piece(-3).roots);need(new TreeSet<>(ac).equals(expectedAC),"external degree-three subalgebra is the actual A2 centralizer");
   RationalComplex[][] HW=Qi.zero(d.size()+1,8);for(int i=0;i<d.size();i++)HW[i]=DW[i].clone();for(int j=0;j<8;j++)HW[d.size()][j]=Qi.of(Session94Strat.dot(Session94Strat.SIMPLE[j],bracketParent.roots.get(piece(3).roots.get(0))),0);int hc=Qi.kernel(HW).size();degreeThreeCentralizerDimension=a2Roots.size()+hc;for(int r:a2Roots)for(int q:new int[]{-3,3})for(int x:piece(q).roots)need(Session94Strat.br(bracketParent,r+8,x+8).isEmpty(),"A2 acts trivially on both degree-three half-spin pieces by actual brackets");
   List<Hom> hh=new ArrayList<>();for(int ref:new int[]{-1,1})for(int q=-4;q<=4;q++)hh.add(new Hom(ref,q,piece(ref),piece(q),d));homs=Collections.unmodifiableList(hh);
   brackets=new ArrayList<>();for(int x=0;x<248;x++)for(int y=x+1;y<248;y++)for(Map.Entry<Integer,Integer> e:Session94Strat.br(bracketParent,x,y).entrySet()){int gx=x<8?0:grades[x-8],gy=y<8?0:grades[y-8],gz=e.getKey()<8?0:grades[e.getKey()-8];need(gx+gy==gz,"complete integer grade-pair support, no mod-five aliasing");brackets.add(new int[]{x,y,e.getKey(),e.getValue()});}
   // External 16+(45+1)+16 closure, with FULL zero outputs kept.
   RationalComplex[][] B=Qi.zero(8,6);for(int i=0;i<8;i++){for(int j=0;j<d.size();j++)B[i][j]=Qi.of(bracketParent.coef.get(d.get(j))[i],0);B[i][5]=center[i];}need(Qi.rank(B)==6,"independent D5 Cartan and actual grading center");
   List<RationalComplex[]> images=new ArrayList<>();List<Integer> zg=p.negative.get(0).generators;for(int x:piece(3).roots)for(int y:piece(-3).roots){Map<Integer,Integer> br=Session94Strat.br(bracketParent,x+8,y+8);RationalComplex[] cartan=Qi.zeros(8),v=Qi.zeros(zg.size());for(Map.Entry<Integer,Integer> e:br.entrySet()){need(e.getKey()<8||d5Roots.contains(e.getKey()-8),"opposite degree-three bracket has no A2 root output");if(e.getKey()<8)cartan[e.getKey()]=Qi.of(e.getValue(),0);int j=zg.indexOf(e.getKey());need(j>=0,"all target grade-zero output retained");v[j]=Qi.of(e.getValue(),0);}RationalComplex[] c=Qi.solve(B,cartan);need(Qi.equal(Qi.apply(B,c),cartan),"no hidden A2 Cartan output in opposite degree-three bracket");images.add(v);}degreeThreeBracketRank=Qi.rank(Qi.columns(images,zg.size()));
   // A concrete full-centralizer root unipotent mixes target degrees. Since
   // it centralizes D5, it preserves fixed-D5 comparison, not the grading.
   int mr=-1,mi=-1,mo=-1;for(int r:cr)if(grades[r]==-4&&mr<0)for(int x:piece(3).roots){Map<Integer,Integer> b=Session94Strat.br(bracketParent,r+8,x+8);if(!b.isEmpty()){mr=r;mi=x;mo=b.keySet().iterator().next()-8;break;}}need(mr>=0&&grades[mo]==-1,"actual nonhomogeneous image witness under exp(ad grade-minus-four root)");mixedRoot=mr;mixedInput=mi;mixedOutput=mo;
  }
  public Piece piece(int q){need(q>=-4&&q<=4,"integer target grade -4..4");return pieces.get(q+4);}
  public Hom hom(int ref,int q){need(ref==-1||ref==1,"actual reference half-spin grade +/-1");need(q>=-4&&q<=4,"integer target grade -4..4");return homs.get((ref==-1?0:9)+q+4);}
  public int[] grades(){return grades.clone();}public RationalComplex[] gradingCenter(){return center.clone();}public RationalComplex[][] centralizerCartan(){return cp(fullCentralizerCartan);}
  public List<int[]> bracketEntries(){List<int[]> a=new ArrayList<>();for(int[] b:brackets)a.add(b.clone());return Collections.unmodifiableList(a);}
  public int[] root(int r){need(r>=0&&r<240,"actual root index");return bracketParent.roots.get(r).clone();}
  public int[] rootCoefficients(int r){need(r>=0&&r<240,"actual root index");return bracketParent.coef.get(r).clone();}
  public boolean valid(){return parent.valid()&&parent.parent==rootParent&&Session94Strat.e8()==bracketParent;}
  public void requireParent(Session106Parabolic.Result p){need(p==parent,"exact actual parabolic parent identity, not array or dimension equality");}
  public RationalComplex bilinearRootPair(int r){int n=E8SubsystemClassification.neg(r);return Qi.of(Session94Strat.eps(bracketParent.coef.get(r),bracketParent.coef.get(n),bracketParent.cartan),0);}
  public RationalComplex cartanWeight(RationalComplex[] h,int r){RationalComplex v=Qi.ZERO;for(int i=0;i<8;i++){int w=Session94Strat.dot(Session94Strat.SIMPLE[i],bracketParent.roots.get(r));v=v.add(h[i].multiply(Qi.of(w,0)));}return v;}
 }
 /** Sparse one-root unipotent on the EXTERNAL degree-three subalgebra.
  * This is not a second native bridge or graded coefficient engine. */
 public static final class MixingRequest implements java.io.Serializable {
  public final Result parent;public final RationalComplex parameter;
  public MixingRequest(Result p,RationalComplex t){need(p!=null&&p.valid()&&t!=null,"actual target audit and exact Q(i) coefficient");parent=p;parameter=t;}
  public boolean valid(){return parent.valid();}
 }
 static Map<Integer,RationalComplex> sparseBracket(Map<Integer,RationalComplex> a,Map<Integer,RationalComplex> b){Map<Integer,RationalComplex> z=new TreeMap<>();for(Map.Entry<Integer,RationalComplex> x:a.entrySet())for(Map.Entry<Integer,RationalComplex> y:b.entrySet())for(Map.Entry<Integer,Integer> e:Session94Strat.br(Session94Strat.e8(),x.getKey(),y.getKey()).entrySet())z.merge(e.getKey(),x.getValue().multiply(y.getValue()).multiply(Qi.of(e.getValue(),0)),RationalComplex::add);z.values().removeIf(Qi::isZero);return z;}
 static Map<Integer,RationalComplex> unit(int x){Map<Integer,RationalComplex> z=new TreeMap<>();z.put(x,Qi.ONE);return z;}
 static Map<Integer,RationalComplex> scale(Map<Integer,RationalComplex> a,RationalComplex t){Map<Integer,RationalComplex> z=new TreeMap<>();for(Map.Entry<Integer,RationalComplex> e:a.entrySet())if(!Qi.isZero(e.getValue().multiply(t)))z.put(e.getKey(),e.getValue().multiply(t));return z;}
 static Map<Integer,RationalComplex> exponential(int root,RationalComplex t,Map<Integer,RationalComplex> x){Map<Integer,RationalComplex> z=new TreeMap<>(x),a=new TreeMap<>(x);for(int k=1;k<=4;k++){a=scale(sparseBracket(unit(root+8),a),t.divide(Qi.of(k,0)));if(a.isEmpty())break;need(k<4,"bounded actual root-string exponential");for(Map.Entry<Integer,RationalComplex> e:a.entrySet())z.merge(e.getKey(),e.getValue(),RationalComplex::add);}z.values().removeIf(Qi::isZero);return z;}
 static Map<Integer,RationalComplex> fromIntegers(Map<Integer,Integer> b){Map<Integer,RationalComplex> z=new TreeMap<>();for(Map.Entry<Integer,Integer> e:b.entrySet())z.put(e.getKey(),Qi.of(e.getValue(),0));return z;}
 public static final class MixingWitness implements java.io.Serializable {
  public final MixingRequest parents;public final int root;public final List<Map<Integer,RationalComplex>> positive,negative;private final Map<Integer,RationalComplex> grading;
  private MixingWitness(MixingRequest q){parents=q;Result p=q.parent;root=p.mixedRoot;List<Map<Integer,RationalComplex>> plus=new ArrayList<>(),minus=new ArrayList<>();for(int r:p.piece(3).roots)plus.add(Collections.unmodifiableMap(exponential(root,q.parameter,unit(r+8))));for(int r:p.piece(-3).roots)minus.add(Collections.unmodifiableMap(exponential(root,q.parameter,unit(r+8))));positive=Collections.unmodifiableList(plus);negative=Collections.unmodifiableList(minus);Map<Integer,RationalComplex> h=new TreeMap<>();for(int i=0;i<8;i++)if(!Qi.isZero(p.center[i]))h.put(i,p.center[i].divide(Qi.of(3,0)));grading=Collections.unmodifiableMap(exponential(root,q.parameter,h));
   for(int i=0;i<16;i++){need(sparseBracket(grading,positive.get(i)).equals(positive.get(i)),"actual mixed source-grading eigenvalue plus-one");need(sparseBracket(grading,negative.get(i)).equals(scale(negative.get(i),Qi.of(-1,0))),"actual mixed source-grading eigenvalue minus-one");need(exponential(root,q.parameter.negate(),positive.get(i)).equals(unit(p.piece(3).roots.get(i)+8)),"integrated inverse, not a Lie-dimension transitivity claim");for(int j=0;j<16;j++){Map<Integer,RationalComplex> original=fromIntegers(Session94Strat.br(Session94Strat.e8(),p.piece(3).roots.get(i)+8,p.piece(-3).roots.get(j)+8));need(sparseBracket(positive.get(i),negative.get(j)).equals(exponential(root,q.parameter,original)),"all opposite brackets of mixed external inclusion");if(i<j){need(sparseBracket(positive.get(i),positive.get(j)).isEmpty(),"all same-positive mixed outputs retained");need(sparseBracket(negative.get(i),negative.get(j)).isEmpty(),"all same-negative mixed outputs retained");}}}
  }
  public boolean valid(){return parents.valid();}public Map<Integer,RationalComplex> gradingImage(){return grading;}
 }
 public static MixingWitness mix(MixingRequest q){need(q!=null&&q.valid(),"actual target mixing request");return new MixingWitness(q);}
 private static final Map<Session106Parabolic.Result,Result> CACHE=new IdentityHashMap<>();
 public static synchronized Result construct(Session106Parabolic.Result p){need(p!=null&&p.valid(),"actual S106 integer parabolic parent");Result r=CACHE.get(p);if(r==null){r=new Result(p);CACHE.put(p,r);}return r;}
}
