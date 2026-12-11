package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Standard Model gauge action on the 16 occupation states, plus the defect of the
 * historical octonion-stabilizer and quaternion-adjoint matrices on that span.
 */
public final class WittGaugeAction implements Serializable {
    private static final long serialVersionUID=1L;
    private static final WittGaugeAction MODEL=build();
    private final RationalMatrix isospin;
    private final RationalMatrix hypercharge;
    private final RationalMatrix weakSwap;
    private final RationalMatrix colorCycle;
    private final Rational historicalResidual;
    private final boolean historicallyInvariant;

    private WittGaugeAction(RationalMatrix isospin,RationalMatrix hypercharge,RationalMatrix weakSwap,RationalMatrix colorCycle,Rational historicalResidual){
        this.isospin=isospin;this.hypercharge=hypercharge;this.weakSwap=weakSwap;this.colorCycle=colorCycle;this.historicalResidual=historicalResidual;
        this.historicallyInvariant=historicalResidual.equals(Rational.ZERO);
    }
    public static WittGaugeAction model(){return MODEL;}
    public RationalMatrix isospin(){return isospin;}
    public RationalMatrix hypercharge(){return hypercharge;}
    public RationalMatrix weakSwap(){return weakSwap;}
    public RationalMatrix colorCycle(){return colorCycle;}
    public Rational historicalResidual(){return historicalResidual;}
    public boolean historicallyInvariant(){return historicallyInvariant;}

    public boolean hyperchargeCommutesWithGauge(){
        return commutator(hypercharge,isospin).equals(zero16())
                &&commutator(hypercharge,weakSwap).equals(zero16())
                &&commutator(hypercharge,colorCycle).equals(zero16());
    }
    public boolean colorCommutesWithIsospin(){return commutator(colorCycle,isospin).equals(zero16());}

    /**
     * Origin of each gauge datum, distinguishing algebraic derivation from supplied input.
     */
    public enum Origin {
        DERIVED_FROM_ALGEBRA,
        DERIVED_FROM_IDEAL_ACTION,
        SUPPLIED_INPUT,
        FINITE_TOY,
        UNVERIFIED,
        FALSIFIED
    }

    /**
     * Classifies every gauge datum on the 16-state occupation module.  The t3 and
     * hypercharge eigenvalues are supplied by the occupation dictionary; the weak
     * swap and colour cycle are hand-built 16x16 matrices; the genuine su(2) and
     * su(3) generators live in {@link RationalOctonionDerivations} and
     * {@link RestrictedColorStabilizer} but do not act on this module by derivation.
     */
    public java.util.Map<String,Origin> classification(){
        java.util.LinkedHashMap<String,Origin> map=new java.util.LinkedHashMap<String,Origin>();
        map.put("isospin",Origin.SUPPLIED_INPUT);
        map.put("hypercharge",Origin.SUPPLIED_INPUT);
        map.put("weakSwap",Origin.SUPPLIED_INPUT);
        map.put("colorCycle",Origin.SUPPLIED_INPUT);
        map.put("representationLabel",Origin.SUPPLIED_INPUT);
        map.put("su2Casimir",Origin.SUPPLIED_INPUT);
        map.put("su3Casimir",Origin.DERIVED_FROM_IDEAL_ACTION);
        map.put("historicalResidual",Origin.DERIVED_FROM_IDEAL_ACTION);
        return map;
    }

    /**
     * Whether a genuine three-generator su(2) is derived acting on the 16-state ideal.
     * It is not: the quaternion-adjoint su(2) of {@link RationalOctonionDerivations}
     * does not preserve the occupation span (nonzero {@link HistoricalIdealInvariance}
     * residual), so the weak action here is a supplied finite module, not a derivation.
     */
    public boolean su2IsDerivedOnIdeal(){return false;}

    /**
     * The third real weak generator derived from the two supplied ones:
     * {@code T2 = [T3, T1]} with {@code T1 = weakSwap} and {@code T3 = isospin}.
     * On every weak doublet this is the real antisymmetric generator, so the real span
     * {T1, T2, T3} is a non-compact sl(2,R) real form, not the compact su(2) of the
     * complex Hermitian convention.  It is supplied input, not a derivation from the ideal.
     */
    public RationalMatrix weakThirdGenerator(){
        return commutator(isospin,weakSwap);
    }

    /** The three real matrices {@code T1=weakSwap}, {@code T2=[T3,T1]}, {@code T3=isospin}. */
    public java.util.List<RationalMatrix> realWeakTriple(){
        return Collections.unmodifiableList(Arrays.asList(weakSwap,weakThirdGenerator(),isospin));
    }

    /**
     * Supplied weak quadratic Casimir eigenvalue on the given occupation state.
     *
     * <p>The supplied weak module models the complex SU(2) doublet, where
     * {@code T1^2 = T2^2 = T3^2 = I/4} and the quadratic Casimir is
     * {@code T1^2+T2^2+T3^2 = (3/4) I} on a doublet and {@code 0} on a singlet.
     * Only {@code T1 = weakSwap} and {@code T3 = isospin} are realized as real matrices on
     * the 16-state occupation module; the complex third generator is not a real matrix
     * there.  Because the complex {@code T2^2 = T1^2} on a doublet, the exact real
     * computation {@code T3^2 + 2 T1^2} reproduces the same {@code 3/4}.  This is a
     * supplied complex-normalization value, not the invariant Casimir of the real
     * sl(2,R) slice; see {@link #realWeakGeneratorSquareSum(int)}.</p>
     */
    public Rational su2Casimir(int state){
        RationalVector basis=unit(state);
        RationalVector t3=isospin.multiply(basis);
        RationalVector t1=weakSwap.multiply(basis);
        return t3.dot(t3).add(t1.dot(t1)).add(t1.dot(t1));
    }

    /**
     * Exact value of the unweighted operator sum {@code T1^2+T2^2+T3^2} with the real
     * commutator {@code T2=[T3,T1]}.  On a doublet {@code T1^2=T3^2=I/4} and
     * {@code T2^2=-I/4}, so the sum is {@code 1/4}; on a singlet it is {@code 0}.
     *
     * <p>This is <em>not</em> a quadratic Casimir of the real sl(2,R) slice.  The real
     * Killing form is indefinite, {@code diag(2,-2,2)} in this basis, so the invariant
     * Casimir is {@code (1/2)T1^2-(1/2)T2^2+(1/2)T3^2 = 3/8} on a doublet.  The standard
     * supplied complex SU(2) Casimir {@code 3/4} is returned by {@link #su2Casimir(int)}.
     * The three exact numbers {@code 3/4}, {@code 1/4}, {@code 3/8} answer three different
     * questions and must not be conflated.</p>
     */
    public Rational realWeakGeneratorSquareSum(int state){
        RationalVector basis=unit(state);
        RationalMatrix t2=weakThirdGenerator();
        RationalMatrix sum=weakSwap.multiply(weakSwap)
                .add(t2.multiply(t2))
                .add(isospin.multiply(isospin));
        return basis.dot(sum.multiply(basis));
    }
    /**
     * Colour su(3) Casimir eigenvalue on the given state, computed from the eight
     * restricted octonion-stabilizer generators and their trace form in
     * {@link RestrictedColorStabilizer}, not hard-coded.  Normalization: the value
     * is 4/3 on the 8-dimensional octonion module (the su(3) fundamental), 2/3 on
     * the 16-dimensional restricted occupation module (two copies of the octonion
     * module, in the trace-form normalization used here), and 0 on the colour
     * singlets.  The familiar 4/3 on the 16D module would be the Gell-Mann
     * rescaling of the generators, not the derived trace-form value.
     */
    public Rational su3Casimir(int state){
        RationalMatrix casimir=RestrictedColorStabilizer.model().casimir();
        RationalVector basis=unit(state);
        return basis.dot(casimir.multiply(basis));
    }
    public String representationLabel(int state){
        DixonMinimalLeftIdeal.State value=DixonMinimalLeftIdeal.model().states().get(state);
        String color=colorIndex(state)<0?"1":(state>=10?"3bar":"3");
        String weak=value.t3().signum()==0?"1":"2";
        return "("+color+", "+weak+")_"+value.hypercharge();
    }

    /** Real 4x4 form of (sigma_x^2+sigma_y^2+sigma_z^2)/4 = (3/4)I on one doublet. */
    public static RationalMatrix realDoubletCasimir(){
        RationalMatrix sx=pauli(new int[][]{{0,0,1,0},{0,0,0,1},{1,0,0,0},{0,1,0,0}});
        RationalMatrix sy=pauli(new int[][]{{0,0,0,-1},{0,0,1,0},{0,1,0,0},{-1,0,0,0}});
        RationalMatrix sz=pauli(new int[][]{{1,0,0,0},{0,1,0,0},{0,0,-1,0},{0,0,0,-1}});
        return sx.multiply(sx).add(sy.multiply(sy)).add(sz.multiply(sz)).scale(Rational.of(1,4));
    }

    private static WittGaugeAction build(){
        RationalMatrix t3=diagonal(isospinValues());
        RationalMatrix y=diagonal(hyperchargeValues());
        RationalMatrix swap=weakSwapMatrix();
        RationalMatrix color=colorCycleMatrix();
        Rational residual=historicalResidual(DixonMinimalLeftIdeal.model());
        return new WittGaugeAction(t3,y,swap,color,residual);
    }
    private static Rational[] isospinValues(){
        List<DixonMinimalLeftIdeal.State> states=DixonMinimalLeftIdeal.model().states();
        Rational[] values=new Rational[16];
        for(int i=0;i<16;i++) values[i]=states.get(i).t3();
        return values;
    }
    private static Rational[] hyperchargeValues(){
        List<DixonMinimalLeftIdeal.State> states=DixonMinimalLeftIdeal.model().states();
        Rational[] values=new Rational[16];
        for(int i=0;i<16;i++) values[i]=states.get(i).hypercharge();
        return values;
    }
    private static RationalMatrix weakSwapMatrix(){
        Rational[][] m=zero();
        int[][] pairs={{0,1},{2,5},{3,6},{4,7}};
        for(int[] pair:pairs){
            m[pair[0]][pair[1]]=Rational.of(1,2);
            m[pair[1]][pair[0]]=Rational.of(1,2);
        }
        return new RationalMatrix(m);
    }
    private static RationalMatrix colorCycleMatrix(){
        Rational[][] m=zero();
        int[][] cycles={{2,3,4},{5,6,7},{10,11,12},{13,14,15}};
        for(int[] cycle:cycles) for(int i=0;i<3;i++) m[cycle[(i+1)%3]][cycle[i]]=Rational.ONE;
        return new RationalMatrix(m);
    }
    private static int colorIndex(int state){
        if(state>=2&&state<=7) return state;
        if(state>=10) return state;
        return -1;
    }
    private static RationalVector unit(int state){
        Rational[] values=new Rational[16];
        Arrays.fill(values,Rational.ZERO);
        values[state]=Rational.ONE;
        return new RationalVector(values);
    }
    private static RationalMatrix diagonal(Rational[] values){
        Rational[][] m=zero();
        for(int i=0;i<16;i++) m[i][i]=values[i];
        return new RationalMatrix(m);
    }
    private static Rational[][] zero(){
        Rational[][] m=new Rational[16][16];
        for(int r=0;r<16;r++) Arrays.fill(m[r],Rational.ZERO);
        return m;
    }
    private static RationalMatrix zero16(){return diagonal(new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO});}
    private static RationalMatrix commutator(RationalMatrix a,RationalMatrix b){
        return a.multiply(b).add(b.multiply(a).scale(Rational.ONE.negate()));
    }
    private static RationalMatrix pauli(int[][] pattern){
        Rational[][] m=new Rational[4][4];
        for(int r=0;r<4;r++) for(int c=0;c<4;c++) m[r][c]=Rational.of(pattern[r][c]);
        return new RationalMatrix(m);
    }

    private static Rational historicalResidual(DixonMinimalLeftIdeal ideal){
        RationalMatrix basis=columns(ideal);
        RationalMatrix dual=basis.transpose().multiply(basis).inverse().multiply(basis.transpose());
        Rational sum=Rational.ZERO;
        List<RationalMatrix> color=RationalOctonionDerivations.su3StabilizerCandidates();
        List<RationalMatrix> weak=RationalOctonionDerivations.quaternionAdjointGenerators();
        for(DixonMinimalLeftIdeal.State state:ideal.states()){
            for(RationalMatrix generator:color) sum=sum.add(defect(basis,dual,applyOctonion(state.vector().toVector(),generator)));
            for(RationalMatrix generator:weak) sum=sum.add(defect(basis,dual,applyQuaternion(state.vector().toVector(),generator)));
        }
        return sum;
    }
    private static Rational defect(RationalMatrix basis,RationalMatrix dual,RationalVector image){
        RationalVector projection=basis.multiply(dual.multiply(image));
        RationalVector orthogonal=image.add(projection.scale(Rational.ONE.negate()));
        return orthogonal.dot(orthogonal);
    }
    private static RationalMatrix columns(DixonMinimalLeftIdeal ideal){
        Rational[][] rows=new Rational[128][16];
        for(int c=0;c<16;c++) for(int r=0;r<128;r++) rows[r][c]=ideal.states().get(c).vector().toVector().get(r);
        return new RationalMatrix(rows);
    }
    /** Lift of an octonion-index generator to the 128 rational coordinates. */
    public static RationalVector applyOctonion(RationalVector value,RationalMatrix generator){
        Rational[] out=new Rational[128];
        Arrays.fill(out,Rational.ZERO);
        for(int index=0;index<128;index++) if(value.get(index).signum()!=0){
            int octonion=octonionIndex(index);
            for(int image=0;image<8;image++){
                Rational weight=generator.get(image,octonion);
                if(weight.signum()==0) continue;
                int dest=pack(block(index),quaternion(index),image,part(index));
                out[dest]=out[dest].add(weight.multiply(value.get(index)));
            }
        }
        return new RationalVector(out);
    }
    /** Full 128x128 lift of an octonion-index generator. */
    public static RationalMatrix liftOctonion(RationalMatrix generator){
        return lift(generator,true);
    }
    /** Full 128x128 lift of a quaternion-index generator. */
    public static RationalMatrix liftQuaternion(RationalMatrix generator){
        return lift(generator,false);
    }
    private static RationalMatrix lift(RationalMatrix generator,boolean octonion){
        Rational[][] rows=new Rational[128][128];
        for(int column=0;column<128;column++){
            Rational[] values=new Rational[128];
            Arrays.fill(values,Rational.ZERO);
            values[column]=Rational.ONE;
            RationalVector image=octonion?applyOctonion(new RationalVector(values),generator)
                    :applyQuaternion(new RationalVector(values),generator);
            for(int row=0;row<128;row++) rows[row][column]=image.get(row);
        }
        return new RationalMatrix(rows);
    }
    /** Lift of a quaternion-index generator to the 128 rational coordinates. */
    public static RationalVector applyQuaternion(RationalVector value,RationalMatrix generator){
        Rational[] out=new Rational[128];
        Arrays.fill(out,Rational.ZERO);
        for(int index=0;index<128;index++) if(value.get(index).signum()!=0){
            int q=quaternion(index);
            for(int image=0;image<4;image++){
                Rational weight=generator.get(image,q);
                if(weight.signum()==0) continue;
                int dest=pack(block(index),image,octonionIndex(index),part(index));
                out[dest]=out[dest].add(weight.multiply(value.get(index)));
            }
        }
        return new RationalVector(out);
    }
    private static int block(int index){return (index/2)/32;}
    private static int quaternion(int index){return ((index/2)%32)/8;}
    private static int octonionIndex(int index){return (index/2)%8;}
    private static int part(int index){return index%2;}
    private static int pack(int block,int quaternion,int octonion,int part){return 2*(block*32+quaternion*8+octonion)+part;}
}
