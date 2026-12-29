package mathematics.jordan;

import java.util.*;
import mathematics.numbers.*;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual native S122 source characters and FULL Hom trace tensors.
 * No chirality, field deletion or physical gauge-selection axiom is adopted.
 * Uniform complex-Weyl anomaly language is only a conditional interpretation.
 * Uses the existing S121 trace engine, native Lie coordinates and Q(i) engine. */
public final class Session123NativeCharacter {
 private Session123NativeCharacter() {}
 private static List<RationalComplex[][]> left(Session122NativeIsotropy.Result p){List<RationalComplex[][]> xs=new ArrayList<>();for(int a=0;a<p.rayDimension;a++)xs.add(p.generator(a));return xs;}
 private static List<RationalComplex[][]> right(Session122NativeIsotropy.Result p){List<RationalComplex[][]> xs=new ArrayList<>();for(int a=0;a<p.rayDimension;a++)xs.add(p.seedGenerator(a));return xs;}
 private static RationalComplex[][] row(RationalComplex[] v){RationalComplex[][] a=Qi.zero(1,v.length);a[0]=v.clone();return a;}
 private static List<RationalComplex[][]> restrict(List<RationalComplex[][]> xs,RationalComplex[][] k,int size){List<RationalComplex[][]> out=new ArrayList<>();for(int a=0;a<(k.length==0?0:k[0].length);a++){RationalComplex[][] z=Qi.zero(size,size);for(int j=0;j<xs.size();j++)if(!Qi.isZero(k[j][a]))z=Qi.add(z,Qi.scale(xs.get(j),k[j][a]));out.add(z);}return out;}
 public static final class Result implements java.io.Serializable {
  public final Session122NativeIsotropy.Result parents;
  public final Session121GradedAnomalies.HomTraces traces,kernelTraces;
  public final int generators,fieldDimension,linearKernelDimension;
  public final boolean connectedGram,pointIsLinearKernel,kernelCubicZero,maximalLocalTraceFreeIdeal;
  public final String scope="NATIVE_FULL_HOM_TRACE_TENSORS; UNIFORM_COMPLEX_WEYL_INTERPRETATION_CONDITIONAL; NO_PHYSICAL_CHIRALITY_GAUGING_OR_FIELD_REMOVAL";
  private final RationalComplex[][] linearKernel,linearKernelNative;
  private Result(Session122NativeIsotropy.Result p){
   parents=p;generators=p.rayDimension;fieldDimension=16*p.seedRank;connectedGram=p.gramComponents==1;
   List<RationalComplex[][]> xs=left(p),ys=right(p);
   traces=Session121GradedAnomalies.homTraces(16,p.seedRank,xs,ys);
   need(Qi.equal(row(traces.linear()),p.moduleTrace()),"SAME actual S122 full Hom linear trace, not left-only trace");
   need(traces.leftLinearZero&&traces.leftCubicZero,"actual native Spin module linear and cubic tensors vanish, computed not supplied");
   // Compact generators have purely imaginary traces. Solve over the REAL Lie coordinates.
   RationalComplex[][] equation=Qi.zero(1,generators);for(int a=0;a<generators;a++){need(traces.linear()[a].real.signum()==0,"compact source trace is imaginary");equation[0][a]=Qi.of(traces.linear()[a].imaginary);}
   linearKernel=generators==0?Qi.zero(0,0):Qi.columns(Qi.kernel(equation),generators);
   linearKernelDimension=generators==0?0:linearKernel[0].length;
   linearKernelNative=generators==0?Qi.zero(45,0):Qi.mul(p.rayBasis(),linearKernel);
   pointIsLinearKernel=Session122NativeIsotropy.same(linearKernelNative,p.pointBasis());
   if(connectedGram)need(pointIsLinearKernel,"connected native Gram graph: FULL linear trace kernel equals point stabilizer");
   kernelTraces=Session121GradedAnomalies.homTraces(16,p.seedRank,restrict(xs,linearKernel,16),restrict(ys,linearKernel,p.seedRank));
   need(kernelTraces.linearZero,"maximal real linear trace kernel, no projected generators");kernelCubicZero=kernelTraces.cubicZero;
   if(connectedGram)need(kernelCubicZero,"point stabilizer acts trivially on seed; all remaining cubic tensors vanish");
   // Every subalgebra with vanishing linear trace lies in this ideal. Cubic vanishing
   // on the whole ideal is exactly the criterion for it to be the greatest such algebra.
   maximalLocalTraceFreeIdeal=kernelCubicZero;
   for(int a=0;a<generators;a++)for(int b=0;b<generators;b++){
    Rational[] bracket=p.rayLie.bracket(a,b);RationalComplex ward=Qi.ZERO;
    for(int c=0;c<generators;c++)ward=ward.add(traces.linear()[c].multiply(Qi.of(bracket[c])));
    need(Qi.isZero(ward),"native mixed trace character vanishes on actual commutators");
   }
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  public RationalComplex[][] linearKernel(){return Qi.copy(linearKernel);}
  public RationalComplex[][] linearKernelNative(){return Qi.copy(linearKernelNative);}
 }
 public static Result construct(Session122NativeIsotropy.Result p){need(p!=null&&p.valid(),"actual native S122 isotropy parent required");return new Result(p);}
 /** A CHARACTER TWIST, not coordinate equivalence and not a physical adoption.
  * For Gram-connected labels, the common group character already exists on
  * the full unitary labelled-ray stabilizer; no determinant root is chosen. */
 public static final class Untwist implements java.io.Serializable {
  public final Result parents;
  public final Session121GradedAnomalies.HomTraces traces;
  public final String scope="CANONICAL_NATIVE_COMMON_RAY_CHARACTER_TWIST; EXACT_RECOVERY_OF_EXISTING_LEFT_ONLY_ACTION; NOT_PHYSICAL_REPRESENTATION_SELECTION";
  private final RationalComplex[][] character;
  private Untwist(Result p){parents=p;Session122NativeIsotropy.Result s=p.parents;character=Qi.zero(1,s.rayDimension);
   List<RationalComplex[][]> zeroRight=new ArrayList<>();RationalComplex[][] phases=s.phases();
   for(int a=0;a<s.rayDimension;a++){
    RationalComplex lambda=phases[0][a];character[0][a]=lambda;
    for(int v=0;v<s.vertices;v++)need(phases[v][a].equals(lambda),"common character independent of source label");
    RationalComplex[][] centered=Qi.sub(s.seedGenerator(a),Qi.scale(Qi.identity(s.seedRank),Qi.I.multiply(lambda)));
    need(Qi.isZero(centered),"native seed action is EXACT common character, not an averaged replacement");zeroRight.add(centered);
    need(Qi.I.multiply(lambda).multiply(Qi.of(-16*s.seedRank,0)).equals(p.traces.linear()[a]),"unique infinitesimal scalar twist cancelling the full Hom trace");
   }
   traces=Session121GradedAnomalies.homTraces(16,s.seedRank,left(s),zeroRight);
   need(traces.linearZero&&traces.cubicZero,"canonical common-character untwist has all local linear/cubic trace tensors zero");
  }
  public boolean valid(){return parents!=null&&parents.valid()&&parents.connectedGram;}
  public RationalComplex[][] character(){return Qi.copy(character);}
  public RationalComplex[][] act(int a,RationalComplex[][] c){Session122NativeIsotropy.Result s=parents.parents;need(a>=0&&a<s.rayDimension,"actual source Lie index");Session107TensorLaws.shape(c,16,s.seedRank);RationalComplex[][] z=Qi.add(s.act(a,c),Qi.scale(c,Qi.I.multiply(character[0][a])));need(Qi.equal(z,Qi.mul(s.generator(a),c)),"character untwist recovers SAME old left-only action on every full coefficient");return z;}
 }
 public static Untwist untwist(Result p){need(p!=null&&p.valid()&&p.connectedGram,"actual Gram-connected native source; no disconnected averaging or root choice");return new Untwist(p);}
 /** Full kernel theorem is proved in DERIVATION.md, using the existing native
  * faithful half-spin action. This certificate constructs its central elements
  * from actual Clifford products; it does not infer maximality from enumeration. */
 public static final class GlobalKernel implements java.io.Serializable {
  public final Session122NativeIsotropy.Result parents;
  public final int centralOrder,conjugationCentralKernelOrder,leftCentralKernelOrder;
  public final String effectiveConjugationGroup="NATIVE_LABELLED_RAY_STABILIZER_IN_SPIN / GROUP_GENERATED_BY_NATIVE_CLIFFORD_VOLUME";
  public final String scope="EXACT_GLOBAL_REPRESENTATION_KERNEL_OF_SPECIFIED_NATIVE_HOM_ACTION; NOT_PHYSICAL_GAUGE_GROUP_SELECTION";
  private final RationalComplex[][] volume;
  private final List<RationalComplex[][]> center;
  private GlobalKernel(Session122NativeIsotropy.Result p){parents=p;need(p.seedRank>0,"nonzero actual source span");
   Session109SourceMultiplicity.Spinor spin=p.parents.parents.source.spinor;
   need(spin.endomorphisms.dimension==1,"existing exact native Schur certificate");
   List<int[]> pairs=spin.generatorPairs();RationalComplex[][] v=Qi.identity(spin.dimension);
   // An ordered orthonormal Clifford volume, using the SAME existing 45 products.
   for(int axis=0;axis<10;axis+=2){int found=-1;for(int j=0;j<pairs.size();j++)if(pairs.get(j)[0]==axis&&pairs.get(j)[1]==axis+1)found=j;need(found>=0,"native disjoint Clifford pair present");v=Qi.mul(v,Session88Clifford.kS().get(found));}
   volume=Qi.copy(v);need(Qi.equal(Qi.mul(v,v),Qi.scale(Qi.identity(spin.dimension),Qi.of(-1,0))),"actual volume squares to minus identity");
   RationalComplex scalar=v[0][0];need(Qi.equal(v,Qi.scale(Qi.identity(spin.dimension),scalar)),"actual half-spin volume acts by a primitive scalar");
   List<RationalComplex[][]> cs=new ArrayList<>();RationalComplex[][] z=Qi.identity(spin.dimension);int leftCount=0,homCount=0;
   do {cs.add(Qi.copy(z));if(Qi.equal(z,Qi.identity(spin.dimension)))leftCount++;
    RationalComplex phase=z[0][0];need(Qi.equal(z,Qi.scale(Qi.identity(spin.dimension),phase)),"every constructed central action is the same native scalar");
    RationalComplex[][] zw=Qi.mul(p.parents.spanRetraction(),Qi.mul(z,p.parents.span()));
    need(Qi.equal(zw,Qi.scale(Qi.identity(p.seedRank),phase)),"center preserves actual native seed span by identical scalar");
    for(int j=0;j<p.vertices;j++)need(Qi.equal(Qi.apply(z,Qi.column(p.labels(),j)),Qi.scale(Qi.column(p.labels(),j),phase)),"all native labelled rays are preserved, not only source span");
    // For every C, z C zw^-1=C because both scalars are the SAME.
    need(phase.multiply(phase.conjugate()).equals(Qi.ONE),"central scalar is unitary");homCount++;
    z=Qi.mul(z,v);need(cs.size()<=2*10,"finite Clifford volume order certificate");
   }while(!Qi.equal(z,Qi.identity(spin.dimension)));
   center=Session107Operator.copy(cs);centralOrder=cs.size();leftCentralKernelOrder=leftCount;conjugationCentralKernelOrder=homCount;
  }
  public boolean valid(){return parents!=null&&parents.valid();}
  public RationalComplex[][] volume(){return Qi.copy(volume);}
  public List<RationalComplex[][]> centralActions(){return Session107Operator.copy(center);}
 }
 public static GlobalKernel globalKernel(Session122NativeIsotropy.Result p){need(p!=null&&p.valid(),"actual native isotropy source for global representation kernel");return new GlobalKernel(p);}
}
