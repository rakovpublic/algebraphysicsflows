package mathematics.jordan;
import mathematics.numbers.*;import java.util.*;import static mathematics.jordan.Session107TensorLaws.need;
/** Complete E8 centralizer of ONE actually closed fixed-D5 graded embedding, by nine
 * separate graded kernels (max54 variables). No dense248 adjoint, no old990 replay. */
public final class Session110Centralizer {
 private Session110Centralizer(){}
 static List<Integer> grade(Session106Parabolic.Result p,int q){List<Integer> a=new ArrayList<>();if(q==0)for(int i=0;i<8;i++)a.add(i);int[] gr=p.grades();for(int r=0;r<240;r++)if(gr[r]==q)a.add(r+8);return a;}
 public static final class Piece implements java.io.Serializable {
  public final int grade,dimension;public final List<Integer> actualGenerators;private final RationalComplex[][][] kernel,equations;
  Piece(int q,List<Integer> a,RationalComplex[][][] b,RationalComplex[][][] e){grade=q;dimension=b.length==0?0:b[0].length;actualGenerators=Collections.unmodifiableList(new ArrayList<>(a));kernel=Session106Couplings.cp(b);equations=Session106Couplings.cp(e);}
  public RationalComplex[][][] basis(){return Session106Couplings.cp(kernel);}public RationalComplex[][][] equations(){return Session106Couplings.cp(equations);}
 }
 public static final class Result implements java.io.Serializable {
  public final Session110Graded.Result parent;public final List<Piece> pieces;public final int dimension;public final boolean semisimple;public final String scope="CENTRALIZER_OF_SUPPLIED_EXTERNAL_EMBEDDING; NOT_NATIVE_FAMILY_SYMMETRY_OR_SELECTED_PAIR";
  private final RationalComplex[][][] structure,killing;
  private Result(Session110Graded.Result g){parent=g;need(g.parents.branch!=Session110Graded.Branch.MIXED,"nonhomogeneous centralizer uses S111 full multiplicity kernel, not incorrect separate-grade kernels");need(g.bracketClosed&&g.fixedD5Compatible,"actual both-grade bracket-closed fixed-D5 embedding required, not mere matching dimensions");Session94Field K=Session94Field.fromRadicands(g.parents.target.radicands);Session106Parabolic.Result p=g.parents.target.parents.parabolic;RationalComplex[][][] gm=g.negativeMap(),gp=g.positiveMap();List<Piece> ps=new ArrayList<>();int dim=0;List<Piece> which=new ArrayList<>();List<Integer> index=new ArrayList<>();
   for(int q=-4;q<=4;q++){List<Integer> a=grade(p,q);need(a.size()<=64,"factored graded centralizer variable bound");List<RationalComplex[][]> rows=new ArrayList<>();List<Integer> qm=grade(p,q+g.sourceMinusTargetGrade),qp=grade(p,q+g.sourcePlusTargetGrade);RationalComplex[][][] I=K.idM(a.size());for(int j=0;j<16;j++){RationalComplex[][][] A=K.zeroM(qm.size(),a.size()),B=K.zeroM(qp.size(),a.size());for(int i=0;i<a.size();i++){RationalComplex[][][] x=Session110Graded.bracket(K,a,I,i,g.negativeRoots,gm,j,qm),y=Session110Graded.bracket(K,a,I,i,g.positiveRoots,gp,j,qp);for(int r=0;r<A.length;r++)A[r][i]=x[r][0];for(int r=0;r<B.length;r++)B[r][i]=y[r][0];}rows.addAll(Arrays.asList(A));rows.addAll(Arrays.asList(B));}
    RationalComplex[][][] eq=rows.toArray(new RationalComplex[0][][]);List<RationalComplex[][]> ks=K.kernel(eq,a.size());RationalComplex[][][] bas=K.zeroM(a.size(),ks.size());for(int j=0;j<ks.size();j++)for(int i=0;i<a.size();i++)bas[i][j]=ks.get(j)[i];need(K.isZeroM(K.mulM(eq,bas)),"every actual graded centralizer vector satisfies all generator equations");Piece c=new Piece(q,a,bas,eq);ps.add(c);for(int j=0;j<ks.size();j++){which.add(c);index.add(j);}dim+=ks.size();}
   pieces=Collections.unmodifiableList(ps);dimension=dim;need(dim>0&&dim<=64,"bounded actual centralizer carrier");structure=K.zeroM(dim,dim*dim);
   for(int i=0;i<dim;i++)for(int j=i+1;j<dim;j++){Piece a=which.get(i),b=which.get(j);int gr=a.grade+b.grade;List<Integer> out=grade(p,gr);RationalComplex[][][] z=Session110Graded.bracket(K,a.actualGenerators,a.kernel,index.get(i),b.actualGenerators,b.kernel,index.get(j),out);if(gr < -4||gr>4){need(K.isZeroM(z),"out-of-range centralizer bracket zero");continue;}Piece c=ps.get(gr+4);RationalComplex[][][] bas=c.kernel,co;if(c.dimension==0){need(K.isZeroM(z),"centralizer graded bracket closes");continue;}co=K.mulM(K.mulM(Session95Wedderburn.inv(K,K.mulM(K.adj(bas),bas)),K.adj(bas)),z);need(K.eqM(K.mulM(bas,co),z),"actual centralizer bracket in computed kernel, not declared Lie type");int off=0;for(Piece d:ps){if(d==c)break;off+=d.dimension;}for(int r=0;r<c.dimension;r++){structure[off+r][dim*i+j]=co[r][0];structure[off+r][dim*j+i]=K.neg(co[r][0]);}}
   killing=K.zeroM(dim,dim);for(int i=0;i<dim;i++)for(int j=0;j<dim;j++)for(int a=0;a<dim;a++)for(int b=0;b<dim;b++)killing[i][j]=K.add(killing[i][j],K.mul(structure[a][dim*i+b],structure[b][dim*j+a]));semisimple=K.rank(killing)==dim;
  }
  public boolean valid(){return parent.valid()&&parent.bracketClosed&&parent.fixedD5Compatible;}public RationalComplex[][][] structureConstants(){return Session106Couplings.cp(structure);}public RationalComplex[][][] killingForm(){return Session106Couplings.cp(killing);}
 }
 public static Result construct(Session110Graded.Result p){need(p!=null&&p.valid(),"actual parameterized graded result");return new Result(p);}
}
