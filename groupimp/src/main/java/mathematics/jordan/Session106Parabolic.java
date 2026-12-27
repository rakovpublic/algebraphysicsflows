package mathematics.jordan;

import mathematics.core.MathFailure;
import java.util.*;

/** One admitted external parabolic, consuming the S94 root/bracket parent.
 * No support census, replacement root engine, or native-induction claim. */
public final class Session106Parabolic {
 private Session106Parabolic(){}
 private static void need(boolean b,String s){if(!b)throw MathFailure.invalid("S106 parabolic: "+s);}
 private static List<Integer> frozen(Collection<Integer> a){return Collections.unmodifiableList(new ArrayList<>(a));}
 public static final class BracketEntry implements java.io.Serializable {
  public final int left,right,target,coefficient;
  private BracketEntry(int a,int b,int c,int v){left=a;right=b;target=c;coefficient=v;}
 }
 public static final class GradedPiece implements java.io.Serializable {
  public final int grade;public final List<Integer> roots;public final List<Integer> generators;
  private final List<int[][]> matrices;private final List<int[]> weights;
  private GradedPiece(int q,List<Integer> rs,List<Integer> gs,List<int[][]> ms,List<int[]> ws){grade=q;roots=frozen(rs);generators=frozen(gs);matrices=ms;weights=ws;}
  public List<int[][]> matrices(){List<int[][]> a=new ArrayList<>();for(int[][] x:matrices)a.add(copy(x));return a;}
  public List<int[]> weights(){List<int[]> a=new ArrayList<>();for(int[] x:weights)a.add(x.clone());return a;}
  public int dimension(){return roots.size();}
 }
 public static final class Result implements java.io.Serializable {
  public final ExceptionalLieData parent;public final List<GradedPiece> negative;
  public final List<BracketEntry> brackets;public final List<Integer> derived,quotient,weylWord,leviSimple,matchingDeletedNodes;
  public final int deletedNode,leviDimension;public final String leviType;
  public final String origin="EXTERNAL_COMPLEX_PARABOLIC_AND_INDECOMPOSABLE_GENERATOR_FUNCTOR; AD229 NOT ADOPTED";
  public final String comparison="ACTUAL_D5_A2_ACTION_AND_FACTORIZATION; S89/S104_INTERTWINER_CONSUMED_BY_Session106Generated";
  private final int[] grades,dominant;private final int[][] factorEvaluation;
  private final List<int[][]> spinorMatrices,familyMatrices;
  public final int spinorDimension,familyDimension;public final long jacobiTriples,leviJacobiPairs;
  private Result(ExceptionalLieData p,List<GradedPiece> ns,List<BracketEntry> bs,Set<Integer> d,List<Integer> qu,List<Integer> w,List<Integer> ls,List<Integer> dn,int node,int[] gr,int[] dom,int[][] ev,List<int[][]> sm,List<int[][]> fm,int sd,int kd,long jt,long lj){parent=p;negative=Collections.unmodifiableList(ns);brackets=Collections.unmodifiableList(bs);derived=frozen(d);quotient=frozen(qu);weylWord=frozen(w);leviSimple=frozen(ls);matchingDeletedNodes=frozen(dn);deletedNode=node;grades=gr.clone();dominant=dom.clone();factorEvaluation=copy(ev);spinorMatrices=sm;familyMatrices=fm;spinorDimension=sd;familyDimension=kd;jacobiTriples=jt;leviJacobiPairs=lj;leviDimension=8+count(gr,0);leviType=E8SubsystemClassification.type(ls);}
  public boolean valid(){return ExceptionalLieData.isValid(parent)&&!quotient.isEmpty();}
  public int[] grades(){return grades.clone();}public int[] dominant(){return dominant.clone();}
  public int[][] evaluation(){return copy(factorEvaluation);}
  public List<int[][]> spinorMatrices(){List<int[][]> a=new ArrayList<>();for(int[][] x:spinorMatrices)a.add(copy(x));return a;}
  public List<int[][]> familyMatrices(){List<int[][]> a=new ArrayList<>();for(int[][] x:familyMatrices)a.add(copy(x));return a;}
  public int bracketRank(int a,int b){Set<Integer> out=new HashSet<>();for(BracketEntry x:brackets)if(grades[x.left]==a&&grades[x.right]==b||grades[x.left]==b&&grades[x.right]==a)out.add(x.target);return out.size();}
  public int[] root(int id){return Session94Strat.e8().roots.get(id).clone();}
  /** Cubic trace on an actual traceless family Cartan element with eigenvalues
   * (1,1,-2) up to sign; absolute fundamental normalization gives dim spinor. */
  public int familyCubicAnomalyMagnitude(){for(int[][] A:familyMatrices)for(int[][] B:familyMatrices){int n=familyDimension;int[][] H=new int[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++)for(int k=0;k<n;k++)H[i][j]+=A[i][k]*B[k][j]-B[i][k]*A[k][j];for(int[][] D:familyMatrices)for(int[][] F:familyMatrices){int[][] T=copy(H);for(int i=0;i<n;i++)for(int j=0;j<n;j++)for(int k=0;k<n;k++)T[i][j]+=2*(D[i][k]*F[k][j]-F[i][k]*D[k][j]);boolean diag=true;int trace=0,cube=0;for(int i=0;i<n;i++){trace+=T[i][i];cube+=T[i][i]*T[i][i]*T[i][i];for(int j=0;j<n;j++)if(i!=j&&T[i][j]!=0)diag=false;}if(diag&&trace==0&&Math.abs(cube)==6)return Math.abs(spinorDimension*cube/6);}}throw MathFailure.invalid("actual fundamental cubic normalization not found");}
  public boolean bracketIsSymmetricWeylYukawa(){Map<String,Integer> b=new HashMap<>();for(BracketEntry x:brackets)if(grades[x.left]==-1&&grades[x.right]==-1)b.put(x.left+":"+x.right+":"+x.target,x.coefficient);for(BracketEntry x:brackets)if(grades[x.left]==-1&&grades[x.right]==-1&&!Objects.equals(b.get(x.right+":"+x.left+":"+x.target),x.coefficient))return false;return true;}
 }
 /** Correct-category inherited quotient action plus one exact full-E8 adjoint obstruction. */
 public enum QuotientCategory { LEVI_LIE_ACTION, FULL_E8_ADJOINT_QUOTIENT, ASSOCIATIVE_E8_PRODUCT }
 public static final class QuotientRequest implements java.io.Serializable {
  public final Result parent;public final QuotientCategory category;
  public QuotientRequest(Result p,QuotientCategory c){need(p!=null&&p.valid(),"actual parabolic/Levi parent");need(c==QuotientCategory.LEVI_LIE_ACTION,"quotient action is Levi/parabolic Lie, not full-E8 adjoint or associative E8 product");parent=p;category=c;}
  public boolean valid(){return parent.valid()&&category==QuotientCategory.LEVI_LIE_ACTION;}
 }
 public static final class QuotientInterface implements java.io.Serializable {
  public final QuotientRequest parents;public final GradedPiece action;public final int nilradicalRoot,oppositeGenerator;public final Map<Integer,Integer> obstructionBracket;
  private QuotientInterface(QuotientRequest q,int r,int g,Map<Integer,Integer> b){parents=q;action=q.parent.negative.get(0);nilradicalRoot=r;oppositeGenerator=g;obstructionBracket=Collections.unmodifiableMap(new TreeMap<>(b));}
  public boolean valid(){return parents.valid()&&!obstructionBracket.isEmpty();}
 }
 public static QuotientInterface quotientInterface(QuotientRequest q){need(q!=null&&q.valid(),"actual correct-category quotient request");Result p=q.parent;need(p.negative.get(0).roots.equals(p.quotient),"same actual grade-minus-one indecomposable quotient and Levi action");int r=p.quotient.get(0),opposite=E8SubsystemClassification.neg(r);Map<Integer,Integer> bracket=Session94Strat.br(Session94Strat.e8(),opposite+8,r+8);need(!bracket.isEmpty(),"opposite-root bracket is nonzero Cartan");for(int key:bracket.keySet())need(key<8,"bracket exits nilradical, so FULL E8 inherited adjoint quotient is not defined");return new QuotientInterface(q,r,opposite+8,bracket);}
 private static int count(int[] a,int x){int n=0;for(int v:a)if(v==x)n++;return n;}
 private static int[][] copy(int[][] a){int[][] b=new int[a.length][];for(int i=0;i<a.length;i++)b[i]=a[i].clone();return b;}
 private static Map<Integer,Integer> jacobi(Session94Strat.E8 e,int a,int b,int c){Map<Integer,Integer> s=Session94Strat.brV(e,Session94Strat.br(e,a,b),c);for(Map.Entry<Integer,Integer> x:Session94Strat.brV(e,Session94Strat.br(e,b,c),a).entrySet())s.merge(x.getKey(),x.getValue(),Integer::sum);for(Map.Entry<Integer,Integer> x:Session94Strat.brV(e,Session94Strat.br(e,c,a),b).entrySet())s.merge(x.getKey(),x.getValue(),Integer::sum);s.values().removeIf(v->v==0);return s;}
 public static Result construct(ExceptionalLieData L){
  need(ExceptionalLieData.isValid(L)&&L.e8&&"E8".equals(L.type),"actual E8 bracket parent required");Session94Strat.E8 e=Session94Strat.e8();
  int[] grade=new int[240];List<Integer> zero=new ArrayList<>(),neg=new ArrayList<>();for(int i=0;i<240;i++){int[] r=e.roots.get(i);grade[i]=r[5]+r[6]+r[7];if(grade[i]==0)zero.add(i);if(grade[i]<0)neg.add(i);}
  List<Integer> simple=new ArrayList<>();for(int[] s:Session94Strat.SIMPLE)simple.add(E8SubsystemClassification.idx(s));
  List<Integer> word=new ArrayList<>();int[] dom=E8SubsystemClassification.dominant(new int[]{0,0,0,0,0,4,4,4},simple,word);
  int node=-1;for(int i=0;i<8;i++){int t=Session94Strat.dot(dom,Session94Strat.SIMPLE[i]);need(t>=0,"dominant cocharacter");if(t>0){need(node<0&&t==1,"primitive maximal parabolic");node=i;}}
  need(node>=0,"deleted node");List<Integer> levi=E8SubsystemClassification.simple(zero);String type=E8SubsystemClassification.type(levi);
  List<Integer> matching=new ArrayList<>();for(int i=0;i<8;i++){List<Integer> s=new ArrayList<>(simple);s.remove(i);if(E8SubsystemClassification.type(s).equals(type))matching.add(i+1);}
  for(int k=0;k<240;k++){int[] r=e.roots.get(k).clone();for(int a:word)r=E8SubsystemClassification.refl(r,e.roots.get(a));need(grade[k]==Session94Strat.dot(dom,r),"Weyl conjugacy for every root");}
  // Calculate sparse maps first. A nonzero column is exactly a signed target
  // root basis vector, so distinct target supports ARE an exact image-rank proof.
  List<BracketEntry> bs=new ArrayList<>();Set<Integer> derived=new TreeSet<>();
  for(int a:neg)for(int b:neg){Map<Integer,Integer> ab=Session94Strat.br(e,a+8,b+8),ba=Session94Strat.br(e,b+8,a+8);Map<Integer,Integer> sum=new HashMap<>(ab);for(Map.Entry<Integer,Integer> x:ba.entrySet())sum.merge(x.getKey(),x.getValue(),Integer::sum);sum.values().removeIf(v->v==0);need(sum.isEmpty(),"antisymmetry");need(ab.size()<=1,"root bracket column");for(Map.Entry<Integer,Integer> x:ab.entrySet()){int c=x.getKey()-8;need(c>=0&&grade[c]==grade[a]+grade[b]&&grade[c]<0,"integer grading closure");bs.add(new BracketEntry(a,b,c,x.getValue()));derived.add(c);}}
  List<Integer> qu=new ArrayList<>(neg);qu.removeAll(derived);for(int a:neg)need(derived.contains(a)==(grade[a]<-1),"calculated derived ideal equals lower grades");
  long jt=0;for(int i=0;i<neg.size();i++)for(int j=i+1;j<neg.size();j++)for(int k=j+1;k<neg.size();k++){need(jacobi(e,neg.get(i)+8,neg.get(j)+8,neg.get(k)+8).isEmpty(),"nilradical Jacobi");jt++;}
  // Whole Levi: Cartan plus every grade-zero root, not only dimension labels.
  List<Integer> gens=new ArrayList<>();for(int i=0;i<8;i++)gens.add(i);for(int r:zero)gens.add(r+8);
  long lj=0;for(int i=0;i<gens.size();i++)for(int j=i+1;j<gens.size();j++)for(int a:neg){need(jacobi(e,gens.get(i),gens.get(j),a+8).isEmpty(),"Levi representation identity");lj++;}
  List<GradedPiece> pieces=new ArrayList<>();for(int q=-1;q>=-4;q--){List<Integer> rs=new ArrayList<>();for(int a:neg)if(grade[a]==q)rs.add(a);List<int[][]> ms=new ArrayList<>();for(int g:gens){int[][] M=new int[rs.size()][rs.size()];for(int j=0;j<rs.size();j++)for(Map.Entry<Integer,Integer> x:Session94Strat.br(e,g,rs.get(j)+8).entrySet()){int i=rs.indexOf(x.getKey()-8);need(i>=0,"graded Levi invariant subspace");M[i][j]=x.getValue();}ms.add(M);}List<int[]> ws=new ArrayList<>();for(int r:rs){int[] w=new int[levi.size()];for(int i=0;i<w.length;i++)w[i]=Session94Strat.dot(e.roots.get(r),e.roots.get(levi.get(i)));ws.add(w);}pieces.add(new GradedPiece(q,rs,gens,ms,ws));}
  List<Integer> d5=new ArrayList<>(),a2=new ArrayList<>();for(List<Integer> c:E8SubsystemClassification.components(levi)){String t=E8SubsystemClassification.compType(c);if(t.equals("D5"))d5.addAll(c);else if(t.equals("A2"))a2.addAll(c);else need(false,"unexpected Levi factor");}
  need(d5.size()==5&&a2.size()==2,"D5+A2 Levi");
  // Extract two actual highest-weight slices. No C^3 is an input.
  List<Integer> kh=new ArrayList<>(),sh=new ArrayList<>();for(int r:qu){if(highest(e,r,d5))kh.add(r);if(highest(e,r,a2))sh.add(r);}
  int seed=-1;for(int r:kh)if(sh.contains(r)){need(seed<0,"unique joint highest root");seed=r;}need(seed>=0,"joint highest root");
  // A D5 lowering path for each spinor basis weight. Apply the SAME word to
  // each actual K highest vector; commutation gives the evaluation columns.
  Map<Integer,List<Integer>> paths=new LinkedHashMap<>();paths.put(seed,new ArrayList<>());Deque<Integer> todo=new ArrayDeque<>();todo.add(seed);while(!todo.isEmpty()){int r=todo.remove();for(int a:d5){int lo=E8SubsystemClassification.neg(a);Map<Integer,Integer> b=Session94Strat.br(e,lo+8,r+8);for(int t:b.keySet()){int z=t-8;if(sh.contains(z)&&!paths.containsKey(z)){List<Integer> p=new ArrayList<>(paths.get(r));p.add(lo);paths.put(z,p);todo.add(z);}}}}
  need(paths.size()==sh.size(),"D5 cyclic highest slice");List<Integer> spin=new ArrayList<>(paths.keySet());int sd=spin.size(),kd=kh.size();need(sd*kd==qu.size(),"complete tensor evaluation");int[][] E=new int[qu.size()][qu.size()];
  for(int i=0;i<sd;i++)for(int j=0;j<kd;j++){int r=kh.get(j),sign=1;for(int lo:paths.get(spin.get(i))){Map<Integer,Integer> b=Session94Strat.br(e,lo+8,r+8);need(b.size()==1,"lowering path exists on every family vector");Map.Entry<Integer,Integer> z=b.entrySet().iterator().next();r=z.getKey()-8;sign*=z.getValue();}int row=qu.indexOf(r);need(row>=0&&Math.abs(sign)==1,"signed evaluation basis");E[row][i*kd+j]=sign;}
  for(int[] row:E){int n=0;for(int x:row)n+=x*x;need(n==1,"invertible signed-permutation evaluation");}
  List<int[][]> sm=new ArrayList<>(),fm=new ArrayList<>();GradedPiece q1=pieces.get(0);Set<Integer> dRoots=E8SubsystemClassification.closure(d5),aRoots=E8SubsystemClassification.closure(a2);
  for(int g=0;g<gens.size();g++){int[][] B=conjugate(E,q1.matrices.get(g)); // E^-1 X E
   boolean isD=gens.get(g)>=8&&dRoots.contains(gens.get(g)-8);
   boolean isA=gens.get(g)>=8&&aRoots.contains(gens.get(g)-8);
   if(isD){int[][] S=new int[sd][sd];for(int i=0;i<sd;i++)for(int j=0;j<sd;j++)S[i][j]=B[i*kd][j*kd];for(int i=0;i<sd;i++)for(int j=0;j<sd;j++)for(int k=0;k<kd;k++)for(int l=0;l<kd;l++)need(B[i*kd+k][j*kd+l]==(k==l?S[i][j]:0),"D5 action = spinor x identity, every entry");sm.add(S);}
   if(isA){int[][] F=new int[kd][kd];for(int i=0;i<kd;i++)for(int j=0;j<kd;j++)F[i][j]=B[i][j];for(int i=0;i<sd;i++)for(int j=0;j<sd;j++)for(int k=0;k<kd;k++)for(int l=0;l<kd;l++)need(B[i*kd+k][j*kd+l]==(i==j?F[k][l]:0),"A2 action = identity x family, every entry");fm.add(F);}
  }
  return new Result(L,pieces,bs,derived,qu,word,levi,matching,node+1,grade,dom,E,sm,fm,sd,kd,jt,lj);
 }
 private static boolean highest(Session94Strat.E8 e,int r,List<Integer> simple){for(int a:simple)if(!Session94Strat.br(e,a+8,r+8).isEmpty())return false;return true;}
 private static int[][] conjugate(int[][] E,int[][] X){int n=E.length;int[] p=new int[n],sg=new int[n];for(int i=0;i<n;i++)for(int j=0;j<n;j++)if(E[i][j]!=0){p[j]=i;sg[j]=E[i][j];}int[][] B=new int[n][n];for(int i=0;i<n;i++)for(int j=0;j<n;j++)B[i][j]=sg[i]*sg[j]*X[p[i]][p[j]];return B;}
}
