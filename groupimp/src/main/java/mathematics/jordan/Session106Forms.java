package mathematics.jordan;
import mathematics.core.MathFailure;
import mathematics.numbers.*;
import java.util.*;
/** Complete alternating singlet forms, using the existing actual Hom engine. */
public final class Session106Forms {
 private Session106Forms(){}
 public static final class Result implements java.io.Serializable {
  public final ExteriorModuleFamily.SingletForms parent;private final List<RationalComplex[][][]> basis;
  private Result(ExteriorModuleFamily.SingletForms p,List<RationalComplex[][][]> b){parent=p;basis=b;}
  public boolean valid(){return parent!=null&&parent.valid();}
  public List<RationalComplex[][][]> basis(){List<RationalComplex[][][]> b=new ArrayList<>();for(RationalComplex[][][] a:basis)b.add(Session106Couplings.cp(a));return b;}
 }
 public static Result construct(ExteriorModuleFamily.SingletForms p){if(p==null||!p.valid())throw MathFailure.invalid("actual singlet symmetric-form parent required");Session94Field K=Session94Field.fromRadicands(p.singlets.radicands());List<RationalComplex[][][]> basis=new ArrayList<>();List<RationalComplex[][]> flat=new ArrayList<>();for(RationalComplex[][][] a:p.singlets.hom(p.singlets.dual()).basis()){RationalComplex[][][] t=K.scaleM(K.subM(a,Session106Couplings.transpose(a)),K.of(Qi.of(Rational.of(1,2))));List<RationalComplex[][]> candidate=new ArrayList<>(flat);candidate.add(K.flat(t));if(K.rank(candidate)>flat.size()){flat.add(K.flat(t));basis.add(t);}}return new Result(p,basis);}
}
