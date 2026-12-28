package mathematics.jordan;

import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** The existing native cochain pullback tensored with the SAME untouched
 * coefficient space, expressed in actual local X frames. Not an invented
 * physical Spin/gauge/P7 comparison; every compatibility defect is computed. */
public final class Session120FullSourceArrow {
 private Session120FullSourceArrow() {}
 public static final class Request implements java.io.Serializable {
  public final Session120SourceFermionAction.Result coarse,fine;
  public final Session119SourceDomain.Arrow source;
  public Request(Session120SourceFermionAction.Result c,Session120SourceFermionAction.Result f,Session119SourceDomain.Arrow a){need(c!=null&&c.valid()&&f!=null&&f.valid()&&a!=null&&a.from==c.parents.source&&a.to==f.parents.source&&c.coefficientDimension==f.coefficientDimension,"identical existing native arrow endpoints and unchanged coefficient factor; not supplied physical equivalence");coarse=c;fine=f;source=a;}
  public boolean valid(){return coarse.valid()&&fine.valid();}
 }
 public static final class Result implements java.io.Serializable {
  public final Request parents;
  public final String scope="EXACT_NATIVE_COCHAIN_PULLBACK_FULL_D_J_PAIRING_ODD_ACTION_DEFECTS; NOT_PHYSICAL_SOURCE_MAP_OR_FULL_P7_REPAIR";
  private final RationalComplex[][] rawMap,familyMap,inclusionDefect,operatorDefect,realDefect,pairingDefect,coefficientDefect,hessianDefect,reducedHessianDefect;
  private Result(Request p){
   parents=p;Session120SourceFermionAction.Result c=p.coarse,f=p.fine;int q=c.coefficientDimension;
   RationalComplex[][] j=p.source.sourceArrow.sourceArrow.multiplicityMap();
   rawMap=Qi.mul(Session120SingularFermionDescent.frames(c,false),Qi.mul(Session120SingularFermionDescent.tensorIdentity(j,c.labels,f.labels,q),Session120SingularFermionDescent.frames(f,true)));
   familyMap=Session120SingularFermionDescent.tensorIdentity(p.source.sourceArrow.familyMap(),c.profiles,f.profiles,q);
   RationalComplex[][] ec=Session120SingularFermionDescent.embedding(c),ef=Session120SingularFermionDescent.embedding(f);
   inclusionDefect=Qi.sub(Qi.mul(rawMap,ef),Qi.mul(ec,familyMap));
   operatorDefect=Qi.sub(Qi.mul(rawMap,Session120SingularFermionDescent.operator(f)),Qi.mul(Session120SingularFermionDescent.operator(c),rawMap));
   realDefect=Qi.sub(Qi.mul(Session120SingularFermionDescent.real(c),Qi.conj(rawMap)),Qi.mul(rawMap,Session120SingularFermionDescent.real(f)));
   pairingDefect=Qi.sub(metric(f),Qi.mul(Qi.adjoint(rawMap),Qi.mul(metric(c),rawMap)));
   coefficientDefect=Qi.sub(Session120SingularFermionDescent.full(f,0),Qi.mul(Qi.transpose(rawMap),Qi.mul(Session120SingularFermionDescent.full(c,0),rawMap)));
   hessianDefect=Qi.sub(Session120SingularFermionDescent.full(f,1),Qi.mul(Qi.transpose(rawMap),Qi.mul(Session120SingularFermionDescent.full(c,1),rawMap)));
   reducedHessianDefect=Qi.sub(Session120SingularFermionDescent.full(f,2),Qi.mul(Qi.transpose(familyMap),Qi.mul(Session120SingularFermionDescent.full(c,2),familyMap)));
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  public RationalComplex[][] rawMap(){return Qi.copy(rawMap);}public RationalComplex[][] familyMap(){return Qi.copy(familyMap);}
  public RationalComplex[][] inclusionDefect(){return Qi.copy(inclusionDefect);}public RationalComplex[][] operatorDefect(){return Qi.copy(operatorDefect);}public RationalComplex[][] realDefect(){return Qi.copy(realDefect);}public RationalComplex[][] pairingDefect(){return Qi.copy(pairingDefect);}public RationalComplex[][] coefficientDefect(){return Qi.copy(coefficientDefect);}public RationalComplex[][] hessianDefect(){return Qi.copy(hessianDefect);}public RationalComplex[][] reducedHessianDefect(){return Qi.copy(reducedHessianDefect);}
  public boolean fullActionCompatible(){return Qi.isZero(hessianDefect);}public boolean reducedActionCompatible(){return Qi.isZero(reducedHessianDefect);}
  public RationalComplex normalizationDifference(){return parents.fine.parents.normalization.subtract(parents.coarse.parents.normalization);}
  public RationalComplex[][] descendedReduced(){need(reducedActionCompatible(),"actual reduced odd action must descend, not merely the source/family incidence");return Session120SingularFermionDescent.full(parents.coarse,2);}
  public Result then(Result next){need(next!=null&&parents.fine==next.parents.coarse,"identical actual full-action middle object");Session118GeneratedSource.Arrow a=parents.source.sourceArrow.then(next.parents.source.sourceArrow);Session119SourceDomain.Arrow d=parents.source.from.arrowTo(next.parents.source.to,a);return construct(new Request(parents.coarse,next.parents.fine,d));}
 }
 static RationalComplex[][] metric(Session120SourceFermionAction.Result a){int n=a.labels,q=a.coefficientDimension;RationalComplex[][] g=Qi.zero(n*q,n*q);for(int v=0;v<n;v++)Session120SingularFermionDescent.put(g,v*q,v*q,a.parents.metric(v));return g;}
 public static Result construct(Request p){need(p!=null&&p.valid(),"actual full native source-arrow request");return new Result(p);}
}
