package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.numbers.Rational;
import mathematics.representation.LieStructure;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.topology.CDTChiralCompletion.Ctx;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Session 56 (T1331-T1360; P1). Independent, exact audits of the native CDT-DA/O carrier, built only from the native four-copy module of
 * {@link CDTGluedCarrier} through exact rational arithmetic. No Standard-Model representation, quantum number or fitted constant is supplied.
 *
 * <ol>
 *   <li>{@link #nativeCommutantAudit56}: explicit exact dimensions of the full and metric-skew commutants of colour, the complex structure J, the grading
 *       Gamma, D0 and the carrier weak algebra, on the full 32-dimensional module and on a 16-dimensional isotype. This replaces dimension claims by
 *       computed values and records the algebraic shape of the compact commutant.</li>
 *   <li>{@link #higgsFullFieldAudit56}: the Session 54 complete self-adjoint Higgs fluctuation space recomputed, with a Clifford certificate and a
 *       deterministic rational-grid check that every field in the space satisfies D^2 = rho 1. The potential depends on rho only; equal-rho fields are
 *       shown to have equal spectral cutoff traces. This does not lift the degeneracy and does not select a breaking direction.</li>
 *   <li>{@link #weakAlgebraFamilyAudit56}: conditional on the both-isotype (diagonal graph) premise, the compact 3-dimensional algebras containing the
 *       native O-linear gluing generator form a one-parameter family. Native data therefore do not select a unique weak algebra; the family is reported
 *       instead of an unsupported uniqueness claim.</li>
 * </ol>
 */
public final class Session56P1Audit {
    private Session56P1Audit() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO;
    static Rational R(long a) { return Rational.of(a); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational cAt(Rational[] a,int i) { return i>=0&&i<a.length?a[i]:ZERO; }

    /** Dense images of native operators. */
    static List<RationalMatrix> dense(List<Op> ops) { List<RationalMatrix> out=new ArrayList<>(); for(Op o:ops) out.add(o.dense()); return out; }
    /** Top-left 16 x 16 blocks of native operators (the + isotype of the 32-dimensional carrier). */
    static List<RationalMatrix> sub16List(List<Op> ops) { List<RationalMatrix> out=new ArrayList<>(); for(Op o:ops) out.add(CDTChiralCompletion.sub16(o)); return out; }
    static List<RationalMatrix> with(List<RationalMatrix> a,RationalMatrix... b) { List<RationalMatrix> out=new ArrayList<>(a); out.addAll(Arrays.asList(b)); return out; }
    static int comm(List<RationalMatrix> g,int n) { return DAOCommutantDerivation.commutantSkew52(g,null,n).size(); }
    static boolean allSkew(List<RationalMatrix> g,RationalMatrix h) {
        for(RationalMatrix x:g) { RationalMatrix p=x.transpose().multiply(h).add(h.multiply(x)); if(!p.isZero()) return false; } return true;
    }
    static boolean allCommute(List<RationalMatrix> g) {
        for(RationalMatrix x:g) for(RationalMatrix y:g) if(!x.multiply(y).equals(y.multiply(x))) return false; return true;
    }
    static boolean commutesWithAll(List<RationalMatrix> a,List<RationalMatrix> b) {
        for(RationalMatrix x:a) for(RationalMatrix y:b) if(!x.multiply(y).equals(y.multiply(x))) return false; return true;
    }
    /** Rectangular array whose rows are the entries of the given matrices. */
    static Rational[][] flatten(List<RationalMatrix> xs) { int n=xs.get(0).rows(), c=xs.get(0).columns(); Rational[][] a=new Rational[xs.size()][n*c]; for(int t=0;t<xs.size();t++) for(int i=0;i<n;i++) for(int j=0;j<c;j++) a[t][i*c+j]=xs.get(t).get(i,j); return a; }
    static int span(List<RationalMatrix> xs) { return xs.isEmpty()?0:new RationalMatrix(flatten(xs)).rank(); }
    /** Closed under the commutator, measured by the span of the bracket of every pair of basis elements. */
    static boolean closed(List<RationalMatrix> basis) {
        int r=span(basis); for(RationalMatrix a:basis) for(RationalMatrix b:basis) { List<RationalMatrix> t=new ArrayList<>(basis); t.add(a.multiply(b).subtract(b.multiply(a))); if(span(t)>r) return false; } return true;
    }
    static List<Op> toOps(List<RationalMatrix> xs) { List<Op> out=new ArrayList<>(); for(RationalMatrix x:xs) out.add(Op.of(x)); return out; }
    /** Leading-principal-minor test of negative definiteness of a symmetric rational matrix. */
    static boolean negativeDefinite(RationalMatrix k) {
        int d=k.rows(); if(d==0) return false;
        for(int m=1;m<=d;m++) { Rational[][] s=new Rational[m][m]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) s[i][j]=k.get(i,j);
            Rational det=new RationalMatrix(s).determinant(); if(det.signum()!=(m%2==1?-1:1)) return false; }
        return true;
    }
    static RationalMatrix traceForm(List<RationalMatrix> g) {
        Rational[][] a=new Rational[g.size()][g.size()]; for(int i=0;i<g.size();i++) for(int j=0;j<g.size();j++) a[i][j]=g.get(i).multiply(g.get(j)).trace();
        return new RationalMatrix(a);
    }
    static List<RationalMatrix> concat(List<RationalMatrix> a,List<RationalMatrix> b) { List<RationalMatrix> o=new ArrayList<>(a); o.addAll(b); return o; }

    // ============================================================================================== T1342 commutant audit
    /**
     * T1342 (Session 56; P1). Exact commutant audit of the native carrier. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: dim Comm(colour), Comm(colour,J), Comm(colour,J,Gamma), Comm(colour,J,Gamma,D0), dim of the h-skew part of the last,
     *    dim of its centre, #simple ideals, #3-dimensional simple ideals
     * 1: dim Comm(weak), Comm(colour,weak,J,Gamma), Comm(colour,weak,J,Gamma,D0), span(weak), Lie dimension of weak,
     *    span(weak P_s) on M_+, span(weak P_t) on M_+, flag(weak faithful: span = Lie dimension = 3)
     * 2: [dim M, rank P_s, rank P_t, flag(compact commutant is h-skew), flag(it commutes with colour, J, Gamma, D0),
     *    flag(it is closed under the bracket), scalar coefficient of J^2, flag(J^2 is scalar)]
     * 3: [dim Comm(weak) on M_+, span(weak P_s) on M_+, #simple ideals, Killing rank of the compact commutant,
     *    rank of its trace form, dim of its derived algebra, flag(weak preserves both isotypes), 1]
     * </pre>
     */
    public static RationalMatrix nativeCommutantAudit56(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n;
        RationalMatrix h=CDTChiralCompletion.invariantForm(c).dense();
        List<RationalMatrix> col=dense(f.col), weak=dense(f.weak);
        RationalMatrix J=f.J.dense(), G=f.gamma.dense(), D=f.d0.dense();
        List<RationalMatrix> cJ=with(col,J), cJG=with(cJ,G), cJGD=with(cJG,D);
        int dCol=comm(col,n), dColJ=comm(cJ,n), dColJG=comm(cJG,n), dColJGD=comm(cJGD,n);
        List<RationalMatrix> compact=DAOCommutantDerivation.commutantSkew52(cJGD,h,n);
        LieStructure ls=compact.isEmpty()?null:LieStructure.of(toOps(compact));
        List<List<RationalMatrix>> ideals=DAOCommutantDerivation.simpleIdeals52(compact);
        int simple3=0; for(List<RationalMatrix> id:ideals) if(id.size()==3) simple3++;
        List<RationalMatrix> cwJG=with(with(col,weak.toArray(new RationalMatrix[0])),J,G);
        int dWeak=comm(weak,n), dCWJG=comm(cwJG,n), dCWJGD=comm(with(cwJG,D),n);
        int dWeakSpan=span(weak), lie=CDTGluedCarrier.lieDim(f.weak);
        RationalMatrix Ps=CDTChiralCompletion.sub16(f.ps), Pt=CDTChiralCompletion.sub16(f.pt);
        List<RationalMatrix> W=sub16List(f.weak), Ws=new ArrayList<>(), Wt=new ArrayList<>();
        for(RationalMatrix w:W) { Ws.add(w.multiply(Ps)); Wt.add(w.multiply(Pt)); }
        boolean compOk=allSkew(compact,h)&&commutesWithAll(compact,col)&&commutesWithAll(compact,Arrays.asList(J,G,D));
        boolean cl=closed(compact);
        RationalMatrix j2m=J.multiply(J); Rational j2=j2m.get(0,0);
        boolean jscalar=j2m.equals(RationalMatrix.identity(n).scale(j2)), g2=G.multiply(G).equals(RationalMatrix.identity(n));
        int weakOnPlus=comm(Ws,16);
        int killRank=0, derived=0, centreDim=0;
        if(ls!=null) { killRank=ls.killingInertiaDerived[0]+ls.killingInertiaDerived[1]; derived=ls.derived; centreDim=ls.centre; }
        int traceRank=compact.isEmpty()?0:traceForm(compact).rank();
        boolean both=span(Ws)==3&&span(Wt)==3;
        Rational[] r0={R(dCol),R(dColJ),R(dColJG),R(dColJGD),R(compact.size()),R(centreDim),R(ideals.size()),R(simple3)};
        Rational[] r1={R(dWeak),R(dCWJG),R(dCWJGD),R(dWeakSpan),R(lie),R(span(Ws)),R(span(Wt)),fl(dWeakSpan==3&&lie==3)};
        Rational[] r2={R(n),R(Ps.rank()),R(Pt.rank()),fl(allSkew(compact,h)),fl(compOk),fl(cl),j2,fl(jscalar)};
        Rational[] r3={R(weakOnPlus),R(span(Ws)),R(ideals.size()),R(killRank),R(traceRank),R(derived),fl(both),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }

    // ============================================================================================== T1348 full-field Higgs audit
    /**
     * T1348/T1349 (Session 56; P1). The complete self-adjoint Higgs fluctuation space of the native carrier, tested as a variable-coefficient object
     * rather than at one selected ray. The admissible space is F_sa = {X in span(Phi_i) : h X = X^T h}; it contains D0 and a trace-orthogonal H-basis
     * with D0^2 = c0 1, H_k^2 = c_k 1 and pairwise anticommutation. Hence for every field D = (1+s) D0 + sum y_k H_k we have D^2 = rho 1 with
     * rho = (1+s)^2 c0 + sum y_k^2 c_k, so V = -f2 Tr D^2 + (f0/2) Tr D^4 = n (-f2 rho + f0 rho^2 / 2) depends on rho only. The minimum set is the
     * ellipsoid rho = rho* = f2/f0 (dimension dim F_sa - 1) and does not define a unique ray. Input [face, alpha, f2, f0, L^2] (f2, f0, L^2 > 0).
     * Rows (10 columns):
     * <pre>
     * 0: dim span(Phi), dim F_sa, dim H, #grid field points, #grid points with D^2 = rho 1, flag(all), c0, c1, c2, c3
     * 1: rho*, V_min = -n f2^2/(2 f0), rank grad rho, dim minimum set, flag(D0 satisfies rho = rho*), flag(minimum set is positive-dimensional),
     *    codimension 1, flag(equal-rho generic fields have equal cutoff trace), n, flag(Clifford certificate)
     * 2: [s, y_1, rho(A), V(A), rho(B), V(B), flag(rho(A)=rho(B)), flag(traces equal), flag(D_A^2 = rho 1), flag(D_B^2 = rho 1)]
     * 3: [#positive c_k, #negative c_k, #zero c_k, flag(grad rho non-zero), flag(bounded below), V(D0) by matrix traces,
     *    flag(V(D0) equals the rho formula), 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix higgsFullFieldAudit56(Rational[] in) {
        if(in.length!=5) throw MathFailure.invalid("Supply [face, alpha, f2, f0, L^2]");
        for(int i=2;i<5;i++) if(in[i].signum()<=0) throw MathFailure.invalid("f2, f0, L^2 > 0");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; int n=c.n;
        Rational f2=in[2], f0=in[3], L2=in[4];
        RationalMatrix h=CDTChiralCompletion.invariantForm(c).dense();
        List<Op> fb=c.fb;
        List<RationalVector> sa=CompactificationAnomaly.selfAdjointCoefficients54(fb,h);
        List<Op> Fsa=new ArrayList<>(); for(RationalVector v:sa) Fsa.add(CompactificationAnomaly.combination54(fb,v,n));
        Rational dd=f.d0.multiply(f.d0).trace();
        List<Op> H=new ArrayList<>();
        for(Op x:Fsa) { Op y=x.subtract(f.d0.scale(f.d0.multiply(x).trace().divide(dd)));
            List<Op> t=new ArrayList<>(H); t.add(y); if(!y.isZero()&&SparseOperatorAlgebra.spanDimension(t)>H.size()) H.add(y); }
        List<Op> cl=new ArrayList<>(); cl.add(f.d0); cl.addAll(H);
        boolean cliff=true; Rational[] cs=new Rational[cl.size()];
        for(int i=0;i<cl.size();i++) { cs[i]=CompactificationAnomaly.scalarOf54(cl.get(i).multiply(cl.get(i)),n); cliff&=cs[i]!=null;
            for(int j=i+1;j<cl.size();j++) cliff&=cl.get(i).multiply(cl.get(j)).add(cl.get(j).multiply(cl.get(i))).isZero(); }
        Op I=Op.identity(n);
        Rational[] sv={Q(-1,2),Q(-1,3),ZERO,Q(1,3),Q(1,2)}, yv={Q(-1,2),ZERO,Q(1,2)};
        int m=Math.min(H.size(),3), total=1; for(int t=0;t<m;t++) total*=yv.length;
        int tested=0; boolean allRho=true;
        for(Rational s:sv) for(int code=0;code<total;code++) {
            int q=code; Op D=f.d0.scale(ONE.add(s)); Rational rho=ONE.add(s).pow(2).multiply(cs[0]);
            for(int t=0;t<m;t++) { int ix=q%yv.length; q/=yv.length; Rational y=yv[ix]; D=D.add(H.get(t).scale(y)); rho=rho.add(y.multiply(y).multiply(cs[t+1])); }
            allRho&=D.multiply(D).equals(I.scale(rho)); tested++;
        }
        Rational rhoStar=f2.divide(f0), vmin=R(n).multiply(f2).multiply(f2).divide(f0.multiply(R(2))).negate();
        Op DA=f.d0.scale(Q(4,3)); Rational[] yg={Q(1,2),Q(1,3),Q(1,4)};
        for(int t=0;t<m;t++) DA=DA.add(H.get(t).scale(yg[t]));
        Op DB=f.d0.scale(Q(4,3)); for(int t=0;t<m;t++) DB=DB.add(H.get(t).scale(yg[t].negate()));
        Rational rhoA=rhoOf(cs,Q(1,3),yg,true), rhoB=rhoOf(cs,Q(1,3),yg,false);
        Rational trA=cutoff56(DA,L2,I), trB=cutoff56(DB,L2,I);
        List<Rational> grad=new ArrayList<>(); grad.add(Q(4,3).multiply(cs[0]).multiply(R(2)));
        for(int t=0;t<m;t++) grad.add(yg[t].multiply(cs[t+1]).multiply(R(2)));
        Rational[][] gr=new Rational[1][grad.size()]; for(int j=0;j<grad.size();j++) gr[0][j]=grad.get(j);
        int gradRank=new RationalMatrix(gr).rank();
        int pos=0,neg=0,zer=0; for(int t=1;t<cs.length;t++) { Rational cc=cs[t]; if(cc.signum()>0) pos++; else if(cc.signum()<0) neg++; else zer++; }
        boolean bounded=cs[0].signum()>0&&neg==0&&zer==0;
        Rational vD0=f2.negate().multiply(R(n)).multiply(cs[0]).add(f0.multiply(R(n)).multiply(cs[0].pow(2)).divide(R(2)));
        Rational[] r0={R(SparseOperatorAlgebra.spanDimension(fb)),R(Fsa.size()),R(H.size()),R(tested),R(allRho?tested:0),fl(allRho),
            cAt(cs,0),cAt(cs,1),cAt(cs,2),cAt(cs,3)};
        Rational[] r1={rhoStar,vmin,R(gradRank),R(Fsa.size()-1),fl(rhoStar.equals(cs[0])),fl(Fsa.size()>1),ONE,
            fl(trA.equals(trB)),R(n),fl(cliff)};
        Rational[] r2={Q(1,3),m>0?yg[0]:ZERO,rhoA,vOf(n,f2,f0,rhoA),rhoB,vOf(n,f2,f0,rhoB),
            fl(rhoA.equals(rhoB)),fl(trA.equals(trB)),fl(DA.multiply(DA).equals(I.scale(rhoA))),fl(DB.multiply(DB).equals(I.scale(rhoB)))};
        Rational[] r3={R(pos),R(neg),R(zer),fl(gradRank>0),fl(bounded),vD0,fl(vD0.equals(vOf(n,f2,f0,cs[0]))),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }
    static Rational rhoOf(Rational[] cs,Rational s,Rational[] y,boolean plus) {
        Rational rho=ONE.add(s).pow(2).multiply(cs[0]); for(int t=0;t<Math.min(3,cs.length-1);t++) { Rational v=plus?y[t]:y[t].negate(); rho=rho.add(v.multiply(v).multiply(cs[t+1])); } return rho;
    }
    static Rational vOf(int n,Rational f2,Rational f0,Rational rho) {
        return R(n).multiply(f2.negate().multiply(rho).add(f0.multiply(rho).multiply(rho).divide(R(2))));
    }
    /** Tr (1 - D^2 / L^2)^2 for an internal field D (a matrix trace, not the closed formula). */
    static Rational cutoff56(Op D,Rational L2,Op I) {
        Op X=D.multiply(D).scale(ONE.divide(L2)); Op y=I.subtract(X); return y.multiply(y).trace();
    }

    // ============================================================================================== T1343 weak-algebra family
    /**
     * T1343/T1344 (Session 56; P1; CONDITIONAL on the both-isotype premise). On the + isotype M_+ (16 real), let W_s = weak P_s and W_t = weak P_t and
     * X = W_s,1 + W_t,1 the gluing generator. The two isotype projections have the same structure constants (checked), so the diagonal graph
     * i -> W_s,i + W_t,i is a compact 3-dimensional algebra containing X. For every rational t the rotation R(t) with cos = (1-t^2)/(1+t^2),
     * sin = 2t/(1+t^2) about the middle generator is a rational automorphism of the common structure constants and fixes X; the graph
     * g_t = span{ W_s,i + sum_j R(t)[i][j] W_t,j } is a compact 3-dimensional algebra containing X, distinct for distinct t. A rational circle of
     * such algebras exists, so native data do not select one algebra. This is CONDITIONAL on the both-isotype premise, which no native commuting
     * operator supplies (T1248). Input [face, alpha, #parameters]
     * (3 <= #parameters <= 12). Rows (8 columns):
     * <pre>
     * 0: [dim M_+, span(W_s), span(W_t), flag(W_s and W_t annihilate each other and have equal structure constants), flag(each graph is closed), flag(each graph contains X),
     *    #parameters, #distinct algebras]
     * 1..: [t, cos, sin, span(g_t), flag(closed), flag(X in g_t), flag(compact: negative-definite trace form), flag(distinct from previous)]
     * </pre>
     */
    public static RationalMatrix weakAlgebraFamilyAudit56(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face, alpha, #parameters]");
        int kp=CDTGluedCarrier.intOf(in[2]); if(kp<3||kp>12) throw MathFailure.invalid("3 <= #parameters <= 12");
        Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]);
        List<RationalMatrix> W=sub16List(c.f.weak); RationalMatrix Ps=CDTChiralCompletion.sub16(c.f.ps), Pt=CDTChiralCompletion.sub16(c.f.pt);
        List<RationalMatrix> Ws=new ArrayList<>(), Wt=new ArrayList<>(); for(RationalMatrix w:W) { Ws.add(w.multiply(Ps)); Wt.add(w.multiply(Pt)); }
        boolean cross=true; for(RationalMatrix a:Ws) for(RationalMatrix b:Wt) cross&=a.multiply(b).isZero()&&b.multiply(a).isZero();
        Rational[][][] fs=CDTChiralCompletion.structure(Ws), ft=CDTChiralCompletion.structure(Wt);
        boolean same=true; for(int i=0;i<3;i++) for(int j=0;j<3;j++) same&=Arrays.equals(fs[i][j],ft[i][j]);
        Rational[] tv={ZERO,Q(1,3),Q(1,2),ONE,R(2),R(3),Q(-1,3),Q(-1,2),R(-2),R(-3),Q(2,3),Q(3,2)};
        List<Rational[]> rows=new ArrayList<>(); List<RationalMatrix> previous=null; int distinct=0;
        boolean closedAll=true, containsAll=true, compactAll=true;
        for(int p=0;p<kp;p++) {
            Rational t=tv[p], den=ONE.add(t.multiply(t)), cos=ONE.subtract(t.multiply(t)).divide(den), sin=t.multiply(R(2)).divide(den);
            // R(t) is a rational rotation about the middle generator; it is an automorphism of the common structure constants and fixes index 1.
            Rational[][] Rm={{cos,ZERO,sin},{ZERO,ONE,ZERO},{sin.negate(),ZERO,cos}};
            List<RationalMatrix> g=new ArrayList<>();
            for(int i=0;i<3;i++) { RationalMatrix gi=Ws.get(i); for(int j=0;j<3;j++) if(Rm[i][j].signum()!=0) gi=gi.add(Wt.get(j).scale(Rm[i][j])); g.add(gi); }
            int d=span(g); boolean cl=closed(g); RationalMatrix X=Ws.get(1).add(Wt.get(1));
            boolean contains=span(with(new ArrayList<>(g),X))==d, comp=negativeDefinite(traceForm(g));
            boolean dist=previous==null||span(concat(g,previous))>d;
            if(dist) distinct++;
            rows.add(new Rational[]{t,cos,sin,R(d),fl(cl),fl(contains),fl(comp),fl(dist)});
            closedAll&=cl; containsAll&=contains; compactAll&=comp; previous=g;
        }
        Rational[] r0={R(16),R(span(Ws)),R(span(Wt)),fl(cross&&same),fl(closedAll),fl(containsAll),R(kp),R(distinct)};
        Rational[][] out=new Rational[rows.size()+1][]; out[0]=r0; for(int i=0;i<rows.size();i++) out[i+1]=rows.get(i);
        return new RationalMatrix(out);
    }
}
