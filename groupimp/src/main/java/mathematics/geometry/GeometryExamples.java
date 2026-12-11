package mathematics.geometry;

import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.util.*;

/**
 * Exact example atlases: the round unit S^2 with three Moebius charts (stereographic projections composed with
 * rational SU(2)-rotations, transitions w_j = T_ij(w_i), T_ij = M_j adj(M_i)) and spin lifts L = Re(q) + Im(q) e_12,
 * q = gamma z + delta; and flat tori R^d/Z^d presented by deck translations with spin characters.
 */
public final class GeometryExamples implements java.io.Serializable {
    private GeometryExamples() {}
    /** Complex rational function as (re, im). */
    static RationalFunction[] cmul(RationalFunction[] a,RationalFunction[] b) { return new RationalFunction[]{a[0].multiply(b[0]).subtract(a[1].multiply(b[1])),a[0].multiply(b[1]).add(a[1].multiply(b[0]))}; }
    static RationalFunction[] cadd(RationalFunction[] a,RationalFunction[] b) { return new RationalFunction[]{a[0].add(b[0]),a[1].add(b[1])}; }
    static RationalFunction[] cconst(Rational re,Rational im) { return new RationalFunction[]{RationalFunction.constant(2,re),RationalFunction.constant(2,im)}; }
    /** Scaled-unitary matrices [[a, -conj b],[b, conj a]] given by (a_re, a_im, b_re, b_im). */
    static Rational[][] mobius(long ar,long ai,long br,long bi) { return new Rational[][]{{Rational.of(ar),Rational.of(ai),Rational.of(-br),Rational.of(bi)},{Rational.of(br),Rational.of(bi),Rational.of(ar),Rational.of(-ai)}}; }
    /** 2x2 complex matrix product / adjugate on rows [re00, im00, re01, im01]. */
    static Rational[][] cm(Rational[][] A,Rational[][] B) { Rational[][] r=new Rational[2][4]; for(int i=0;i<2;i++) for(int j=0;j<2;j++) { Rational re=Rational.ZERO,im=Rational.ZERO; for(int k=0;k<2;k++) { Rational ar=A[i][2*k],ai=A[i][2*k+1],br=B[k][2*j],bi=B[k][2*j+1]; re=re.add(ar.multiply(br)).subtract(ai.multiply(bi)); im=im.add(ar.multiply(bi)).add(ai.multiply(br)); } r[i][2*j]=re; r[i][2*j+1]=im; } return r; }
    static Rational[][] adj(Rational[][] M) { return new Rational[][]{{M[1][2],M[1][3],M[0][2].negate(),M[0][3].negate()},{M[1][0].negate(),M[1][1].negate(),M[0][0],M[0][1]}}; }
    /**
     * Round S^2: metric 4/(1+r^2)^2 delta, frame E_a = (1+r^2)/2 d_a in every chart; three charts (north, south, east).
     * flipLift negates the lift on the 0->1 / 1->0 overlap (invalid spin structure data); wrongRotor replaces the 0->2 lift by
     * its square (lifts a different rotation).
     */
    public static ChartAtlas sphere(boolean flipLift,boolean wrongRotor) {
        Rational[][][] M=new Rational[][][]{mobius(1,0,0,0),mobius(0,0,1,0),mobius(1,0,1,0)}; String[] names={"north","south","east"};
        RationalFunction x=RationalFunction.variable(2,0),y=RationalFunction.variable(2,1),one=RationalFunction.constant(2,Rational.ONE); RationalFunction r2=x.multiply(x).add(y.multiply(y)); RationalFunction conf=one.add(r2);
        RationalFunction fr=conf.scale(Rational.of(1,2)),co=conf.inverse().scale(Rational.of(2)),gg=co.multiply(co); RationalFunction z0=RationalFunction.constant(2,Rational.ZERO);
        List<ChartAtlas.Chart> charts=new ArrayList<>(); for(int k=0;k<3;k++) charts.add(new ChartAtlas.Chart(names[k],new RationalFunction[][]{{gg,z0},{z0,gg}},new RationalFunction[][]{{fr,z0},{z0,fr}},new RationalFunction[][]{{co,z0},{z0,co}},new RationalVector(new Rational[]{Rational.of(1,3),Rational.of(1,5)})));
        List<ChartAtlas.Transition> ts=new ArrayList<>(); RationalFunction[] z={x,y};
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) { if(i==j) continue; Rational[][] T=cm(M[j],adj(M[i]));
            RationalFunction[] num=cadd(cmul(cconst(T[0][0],T[0][1]),z),cconst(T[0][2],T[0][3])),q=cadd(cmul(cconst(T[1][0],T[1][1]),z),cconst(T[1][2],T[1][3]));
            RationalFunction[] qc={q[0],q[1].negate()}; RationalFunction den=q[0].multiply(q[0]).add(q[1].multiply(q[1])); RationalFunction[] w=cmul(num,qc); RationalFunction dinv=den.inverse();
            CliffordFunction L=CliffordFunction.scalar(2,q[0]).add(CliffordFunction.blade(2,3,q[1]));
            if(flipLift&&((i==0&&j==1)||(i==1&&j==0))) L=L.scale(Rational.of(-1)); if(wrongRotor&&i==0&&j==2) L=L.multiply(L);
            RationalVector s=null; for(int k=1;k<40&&s==null;k++) { RationalVector c=new RationalVector(new Rational[]{Rational.of(k,7),Rational.of(2*k+1,11)}); if(den.evaluate(c).signum()!=0) s=c; }
            ts.add(new ChartAtlas.Transition(i,j,Arrays.asList(w[0].multiply(dinv),w[1].multiply(dinv)),L,s)); }
        return new ChartAtlas("round S^2 (three Moebius charts)",2,charts,ts,Collections.singletonList("every pairwise and triple overlap is S^2 minus finitely many points, hence connected"));
    }
    /**
     * Flat torus R^d/Z^d (d<=4) with identity metric and frame, presented by the d deck translations x -> x + e_i
     * as self-transitions of a single chart, each carrying the spin lift eps_i in {+1,-1}.
     */
    public static ChartAtlas flatTorus(int d,int[] eps) {
        if(eps.length!=d) throw MathFailure.invalid("Need one spin sign per generator"); RationalFunction[][] I=ChartAtlas.identity(d,d); List<ChartAtlas.Transition> ts=new ArrayList<>();
        Rational[] s=new Rational[d]; Arrays.fill(s,Rational.of(1,3)); RationalVector sample=new RationalVector(s);
        for(int i=0;i<d;i++) { if(Math.abs(eps[i])!=1) throw MathFailure.invalid("Spin characters must be +1 or -1"); List<RationalFunction> map=new ArrayList<>(); for(int k=0;k<d;k++) map.add(RationalFunction.variable(d,k).add(RationalFunction.constant(d,k==i?Rational.ONE:Rational.ZERO))); ts.add(new ChartAtlas.Transition(0,0,map,CliffordFunction.scalar(d,RationalFunction.constant(d,Rational.of(eps[i]))),sample)); }
        return new ChartAtlas("flat torus R^"+d+"/Z^"+d+" eps="+Arrays.toString(eps),d,Collections.singletonList(new ChartAtlas.Chart("R^"+d,I,I,I,sample)),ts,Collections.singletonList("quotient presentation: Gamma = Z^"+d+" acts freely and properly by translations; spin structure = character Gamma -> {+1,-1}"));
    }
}
