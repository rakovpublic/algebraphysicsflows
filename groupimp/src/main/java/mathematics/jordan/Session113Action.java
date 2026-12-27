package mathematics.jordan;
import java.util.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Local polynomial operator-form classification on the equipped v6 fields.
 * Analytic proof and equivalence conventions: docs/audit/session113/PROOFS.md.
 * No source functional, manifold, source family selector or continuum heat
 * coefficient is constructed by listing the symmetry-allowed operators. */
public final class Session113Action {
 private Session113Action(){}
 public enum Coefficients { REAL, HERMITIAN_FAMILY, COMPLEX_FAMILY, SYMMETRIC_COMPLEX_FAMILY }
 public static final class Term implements java.io.Serializable {
  public final String operator,coefficient;public final int dimension,derivatives;public final Coefficients coefficientSpace;
  private Term(String o,String c,int d,int n,Coefficients s){operator=o;coefficient=c;dimension=d;derivatives=n;coefficientSpace=s;}
 }
 public static final class Request implements java.io.Serializable {
  public final Session107Completion.Minimal fields;public final Session113Lorentz.Weyl weyl;
  public Request(Session107Completion.Minimal f,Session113Lorentz.Weyl w){need(f!=null&&f.valid()&&w!=null&&w.valid(),"actual conditional v6 fields and Lorentzian Weyl construction");need(f.parents.lift==w.parents.lift,"same actual internal lift for physical/action classification");fields=f;weyl=w;}
  public boolean valid(){return fields.valid()&&weyl.valid();}
 }
 public static final class Form implements java.io.Serializable {
  public final Request parents;public final List<Term> terms;public final List<Session107Completion.YukawaSpace> yukawaSpaces;
  public final String scope="SYMMETRY_ALLOWED_LOCAL_POLYNOMIAL_DIMENSION_LE4_ON_EQUIPPED_V6_FIELDS; NOT_SOURCE_FUNCTIONAL_IMAGE_OR_SOURCE_SELECTED_SM";
  public final String integration="S=int_M L dvol_g; measure occurs exactly once; [H]=1,[psi]=3/2,[D]=1,[F]=2,[R]=2; formal classical odd Grassmann Weyl fields; modulo covariant integration by parts for compactly supported variations; global characteristic densities retained";
  private Form(Request q){parents=q;List<Term> ts=new ArrayList<>();
   // Three invariant real gauge forms on su3+su2+u1; no cross pairing of distinct simple ideals.
   for(String factor:Arrays.asList("su3","su2","u1")){ts.add(new Term("<F_"+factor+",F_"+factor+">_g","k_"+factor,4,2,Coefficients.REAL));ts.add(new Term("<F_"+factor+",star F_"+factor+">_g","theta_"+factor,4,2,Coefficients.REAL));}
   int n=q.fields.parents.lift.exterior().blocks.size();need(n==6,"actual conventional six-sector neutral-retaining branch; no automatic singlet removal");
   for(int sector=0;sector<n;sector++)ts.add(new Term("i psi_"+sector+"^dagger barsigma^mu D_mu psi_"+sector,"Z_"+sector,4,1,Coefficients.HERMITIAN_FAMILY));
   ts.add(new Term("(D_mu H)^dagger D^mu H","Z_H",4,2,Coefficients.REAL));
   ts.add(new Term("H^dagger H","m_H^2",2,0,Coefficients.REAL));ts.add(new Term("(H^dagger H)^2","lambda",4,0,Coefficients.REAL));
   ts.add(new Term("R H^dagger H","xi",4,2,Coefficients.REAL));
   for(Session107Completion.YukawaSpace y:q.fields.parents.couplings.spaces){need(y.gaugeTensors.dimension==1,"actual matched invariant tensor line");ts.add(new Term("epsilon_L psi_"+y.first+" psi_"+y.second+" H[charge="+y.scalarCharge+"] + h.c.","Y_"+y.first+"_"+y.second,4,0,Coefficients.COMPLEX_FAMILY));}
   ts.add(new Term("(1/2) epsilon_L nu^c nu^c + h.c.","M_N",3,0,Coefficients.SYMMETRIC_COMPLEX_FAMILY));
   // Pure prescribed-background counterterms are allowed, not dynamical-gravity equations.
   String[] bg={"1","R","R^2","R_mu_nu R^mu_nu","Euler4","Pontryagin4"};int[] dims={0,2,4,4,4,4};
   for(int i=0;i<bg.length;i++)ts.add(new Term(bg[i],"b_"+i,dims[i],dims[i],Coefficients.REAL));
   terms=Collections.unmodifiableList(ts);yukawaSpaces=q.fields.parents.couplings.spaces;
  }
  public boolean valid(){return parents.valid();}
 }
 public static Form classify(Request q){need(q!=null&&q.valid(),"actual equipped local-action request");return new Form(q);}
 /** A public simultaneous MATHEMATICAL finite compatibility result. Its title
  * deliberately does not assert S: the physical/source comparison is absent. */
 public static final class SliceRequest implements java.io.Serializable {
  public final Session112SourceFlag.Comparison sourcePlane;public final Session112SourceFlag.Reversal reversal;
  public final Session112Channels.RawResult channel;public final Form action;
  public SliceRequest(Session112SourceFlag.Comparison p,Session112SourceFlag.Reversal r,Session112Channels.RawResult c,Form a){need(p!=null&&p.valid()&&r!=null&&r.valid()&&c!=null&&c.valid()&&a!=null&&a.valid(),"actual finite comparison/reversal/residual/action parents");need(p.parents.flag==r.parent&&p.parents.equipped==c.parents.parent.parents.equipped,"same actual source flag and channel comparison parents");need(a.parents.fields.parents.lift==c.parents.parent.parents.equipped.audit.target.parent.lift(),"same actual equipped lift across channel and action");sourcePlane=p;reversal=r;channel=c;action=a;}
  public boolean valid(){return sourcePlane.valid()&&reversal.valid()&&channel.valid()&&action.valid();}
 }
 public static final class Slice implements java.io.Serializable {
  public final SliceRequest parents;
  public final String theorem="EQUIPPED_FINITE_COMPATIBILITY_AND_CONDITIONAL_LOCAL_ACTION_FORM";
  public final String indispensableSourceImplications="physical A1 marking; independently sourced algebra/full bimodule; physical-domain selection/exclusivity; physical Weyl identification; eligible rank-three/common B; required full-source descent; actual source-functional image if claimed";
  private Slice(SliceRequest q){parents=q;}
  public boolean valid(){return parents.valid();}
 }
 public static Slice compose(SliceRequest q){need(q!=null&&q.valid(),"actual simultaneous finite compatibility slice");return new Slice(q);}
}
