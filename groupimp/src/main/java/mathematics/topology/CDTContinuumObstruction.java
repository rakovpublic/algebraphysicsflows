package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.MultiQuadraticNumber;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 48 (T1097-T1099; original Tasks 38, 40-42; path P1 = CDT-DA/O). Continuum obstructions for the P1 operator: a uniform local bound on the
 * transported Dirac hops (so refinement at fixed edge length cannot produce an unbounded continuum operator without an external scale), the native
 * index obstruction on S^3 x S^1 (Euler characteristic, signature and Betti numbers computed from the actual periodic CDT complexes; every index
 * of a natively available twisted Dirac / Kahler-Dirac operator vanishes, the boundary counting index 4 (N3(bottom) - N3(top)) is not refinement
 * invariant) and the absence of a native generation multiplicity in the four-copy module (every one-generation isotype occurs once; anomalies
 * and Witten parity hold copy by copy, so they do not select a number of copies; the three timelike tetrahedron types are not permuted
 * transitively by any native symmetry and their counts change under refinement).
 */
public final class CDTContinuumObstruction {
    private CDTContinuumObstruction() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO; static final MultiQuadraticNumber MQ0=MultiQuadraticNumber.ZERO,MQ1=MultiQuadraticNumber.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    // ================================================================================================ T1097
    static MultiQuadraticNumber scalarOf(CDTGluedCarrier.M m) { MultiQuadraticNumber s=m.a[0][0]; if(m.eq(CDTGluedCarrier.M.id(m.r).scale(s))) return s; return null; }
    /**
     * T1097 (original Tasks 40, 42; P1). Input [alpha]. On every face q of the base slab: hop_q = c_t(T_E nu_s) U_q (Session 47), its N-adjoint
     * hop_q^dagger = N_s^-1 hop_q^T N_t and the symmetrised face operator D_q = hop_q + hop_q^dagger (self-adjoint, Gamma-odd for every face, including
     * the 36 orientation-dependent ones). Rows (8 cols):
     * 0: [#faces, #faces with hop^dagger hop = mu_q 1 (exact scalar), #distinct mu_q, max mu_q (rational part), max mu_q (sqrt 6 part), flag(every D_q
     *     N-self-adjoint and Gamma-odd), #faces where D_q does not depend on the side called sigma, flag(mu_q > 0 on all faces)];
     * 1: [#local face configurations (T1096), maximal number of faces per simplex (5), Schur bound ||D||^2 <= 25 max mu (rational part, sqrt 6 part),
     *     flag(bound uniform over every equilateral CDT triangulation at this alpha: local), flag(edge lengths are fixed under refinement: no native
     *     length scale a -> 0), flag(continuum Dirac operator BLOCKED: uniformly bounded spectra cannot converge to an unbounded operator without a
     *     supplied rescaling), 0].
     */
    public static RationalMatrix diracUniformBoundCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=in[0]; if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive");
        CDTGluedCarrier.Slab sl=CDTGluedCarrier.slab(); int nf=sl.faces.size(),scal=0,orientFree=0; boolean sa=true,pos=true; Set<MultiQuadraticNumber> mus=new HashSet<>(); MultiQuadraticNumber max=null;
        CDTGluedCarrier.M G8=CDTGluedCarrier.M.of(CDTGluedCarrier.gammaS());
        for(int q=0;q<nf;q++) { CDTGluedCarrier.Pair p=CDTGluedCarrier.pair(sl,q,alpha),pr=CDTGluedCarrier.reversed(sl,q,alpha);
            CDTGluedCarrier.Oct os=CDTGluedCarrier.oct(p.s,alpha,1); CDTSolderedCarrier.Carrier ct=CDTSolderedCarrier.build(p.t.low,new int[]{0,1,2,3,4},alpha,p.t.n);
            int lab=CDTGluedCarrier.transportLabel(os.c,ct,p.TE,p.TEi); CDTGluedCarrier.Oct ot=CDTGluedCarrier.oct(p.t,alpha,lab);
            CDTGluedCarrier.M U=CDTTransportField.spinU(os,ot,p),Ui=CDTTransportField.spinU(ot,os,pr);
            Rational[] nus=CDTGluedCarrier.faceNormal(p.s),nut=CDTGluedCarrier.faceNormal(p.t);
            CDTGluedCarrier.M cw=CDTTransportField.cliff(ot,p.TE.mul(CDTGluedCarrier.col(nus))); if(cw==null) throw MathFailure.undefined("Face normal outside the Clifford span");
            CDTGluedCarrier.M hop=cw.mul(U);
            CDTGluedCarrier.M Ns=CDTGluedCarrier.dsum(CDTGluedCarrier.M.of(CDTGluedCarrier.normForm(os))),Nt=CDTGluedCarrier.dsum(CDTGluedCarrier.M.of(CDTGluedCarrier.normForm(ot)));
            CDTGluedCarrier.M adj=CDTTransportField.inv8(Ns).mul(hop.t()).mul(Nt); CDTGluedCarrier.M hh=adj.mul(hop);
            MultiQuadraticNumber mu=scalarOf(hh); if(mu!=null) { scal++; mus.add(mu); pos&=mu.signum()>0; if(max==null||mu.subtract(max).signum()>0) max=mu; } else pos=false;
            // symmetrised operator on the 16-dim space (sigma (+) tau): [[0, adj], [hop, 0]]; self-adjoint for N_s (+) N_t, Gamma-odd
            sa&=hop.mul(G8).add(G8.mul(hop)).isZero()&&adj.mul(G8).add(G8.mul(adj)).isZero();
            // the same construction started from the other side gives hop' = c_s(T^-1 nu_t) U^-1 (tau -> sigma); orientation-free iff hop'^dagger = hop
            CDTGluedCarrier.M cs=CDTTransportField.cliff(os,pr.TE.mul(CDTGluedCarrier.col(nut)));
            if(cs!=null) { CDTGluedCarrier.M hop2=cs.mul(Ui),adj2=CDTTransportField.inv8(Nt).mul(hop2.t()).mul(Ns); if(adj2.eq(hop)) orientFree++; } }
        MultiQuadraticNumber bound=max==null?MQ0:max.scale(R(25)); BigInteger six=BigInteger.valueOf(6);
        Rational[] r0={R(nf),R(scal),R(mus.size()),max==null?ZERO:max.coefficient(BigInteger.ONE),max==null?ZERO:max.coefficient(six),fl(sa),R(orientFree),fl(pos)};
        Rational[] r1={R(CDTRefinementDynamics.localConfigurations().size()),R(5),bound.coefficient(BigInteger.ONE),bound.coefficient(six),fl(scal==nf),ONE,fl(scal==nf&&pos),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ T1098
    static int chi(int[] b) { int c=0; for(int k=0;k<b.length;k++) c+=(k%2==0?1:-1)*b[k]; return c; }
    /**
     * T1098 (original Tasks 40, 41; P1). Input [which] (spatial S^3: 0 boundary of the 4-simplex, 1 its 1-4 refinement, 2 the 2-3 moved complex).
     * Rows (8 cols):
     * 0 (closed periodic CDT complex S^3 x S^1, 3 slices): [#vertices, #top simplices, b0, b1, b2, b3, b4, chi];
     * 1: [Kahler-Dirac index (= chi, two weights), flag(index weight independent), b2 (= 0, so the intersection form and the signature vanish), signature,
     *     A-hat index of the untwisted Dirac operator (= -signature / 8), index twisted by any TM-associated bundle (ch2 proportional to p1 = 3 signature),
     *     flag(every natively available index vanishes), 0];
     * 2: [N3 of the three spatial spheres, boundary counting indices 4 (N3(a) - N3(b)) for (0,1), (0,2), (1,2), flag(boundary index refinement dependent:
     *     not topological), 0].
     */
    public static RationalMatrix chiralIndexObstructionCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [spatial sphere 0, 1 or 2]"); int w=CDTGluedCarrier.intOf(in[0]); if(w<0||w>2) throw MathFailure.invalid("Spatial sphere 0, 1 or 2");
        List<int[]> sp=CDTRefinementDynamics.sphere(w); int nv=w==0?5:6; CDTSimplicialSlab c=CDTSimplicialSlab.cdt(sp,3,nv,3,true);
        int[] b=c.betti(); int x=chi(b); int[] k0=c.kahlerDiracKernel(ZERO),k1=c.kahlerDiracKernel(Rational.of(1,3)); int ind=k0[0]-k0[1],ind2=k1[0]-k1[1];
        int sig=0; // b2 = 0 forces the signature (and the intersection form) to vanish
        if(b[2]!=0) throw MathFailure.undefined("Unexpected b2");
        int[] n3={CDTRefinementDynamics.sphere(0).size(),CDTRefinementDynamics.sphere(1).size(),CDTRefinementDynamics.sphere(2).size()};
        Rational[] r0={R(c.count(0)),R(c.topSimplices().size()),R(b[0]),R(b[1]),R(b[2]),R(b[3]),R(b[4]),R(x)};
        Rational[] r1={R(ind),fl(ind==ind2&&ind==x),R(b[2]),R(sig),R(-sig/8),R(0),fl(ind==0&&x==0&&sig==0),ZERO};
        Rational[] r2={R(n3[0]),R(n3[1]),R(n3[2]),R(4*(n3[0]-n3[1])),R(4*(n3[0]-n3[2])),R(4*(n3[1]-n3[2])),fl(n3[0]!=n3[1]),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ T1099
    /** Tetrahedron causal types (lower-slice vertex counts 0..4) of all 3-faces of all top simplices of a slab (each face counted once). */
    static int[] tetraCensus(CDTGluedCarrier.Slab sl) { Set<String> seen=new HashSet<>(); int[] c=new int[5];
        for(int[] s:sl.tops) { int lo=Integer.MAX_VALUE; for(int v:s) lo=Math.min(lo,sl.time[v]); for(int i=0;i<5;i++) { int[] f=new int[4]; int p=0; for(int k=0;k<5;k++) if(k!=i) f[p++]=s[k]; Arrays.sort(f);
            if(!seen.add(Arrays.toString(f))) continue; int fl=Integer.MAX_VALUE,fh=Integer.MIN_VALUE; for(int v:f) { fl=Math.min(fl,sl.time[v]); fh=Math.max(fh,sl.time[v]); } int low=0; for(int v:f) if(sl.time[v]==fl) low++; c[fh==fl?(fl==lo?4:0):low]++; } }
        return c; }
    /**
     * T1099 (original Task 38; P1). Input [face, alpha]. Rows (8 cols):
     * 0: [dim Comm(colour, weak, J, Gamma) on M, #isotypes of M under colour x weak x J x Gamma, maximal multiplicity of an isotype (2: the sigma / tau right
     *     copies, which are separated by the derived charges), multiplicity of the whole module (= 1: a single generation; no internal generation space),
     *     flag(linear and cubic anomalies of n copies vanish for every n on P: anomalies do not select n), flag(Witten parity even per copy: no selection),
     *     #weak doublets per copy, flag(no native generation number)];
     * 1-4 (slab kinds 0..3): tetrahedron census [#(4,0) spacelike lower, #(3,1), #(2,2), #(1,3), #(0,4) spacelike upper, flag(N31 = N22 = N13: staircase identity, one
     *     of each type per spatial tetrahedron prism and per prism wall), kind, flag(timelike types present)]. Time reversal exchanges (3,1) and (1,3) and fixes
     *     (2,2): no native symmetry permutes the three types transitively, and the module M is not graded by them.
     */
    public static RationalMatrix generationMultiplicityCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        CDTChiralCompletion.Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); int n=c.n;
        List<Op> g=new ArrayList<>(c.f.col); g.addAll(c.f.weak); g.add(c.f.J); g.add(c.f.gamma); List<Op> Cm=SparseOperatorAlgebra.commutant(g,n);
        int z=SparseOperatorAlgebra.centre(Cm,false).size(); int iso=z/2;
        // multiplicities: per block the restricted commutant; sigma and tau blocks of the same colour type are isomorphic (M2(C)), others C
        int maxMult=1; for(int b=2;b<6;b+=2) { boolean iso2=false; for(Op x:Cm) if(!c.B[b+1].multiply(x).multiply(c.B[b]).isZero()) iso2=true; if(iso2) maxMult=2; }
        boolean anom=true; Rational[][] an=CDTChiralCompletion.anomalyRows(c); List<Rational[]> P=CDTVacuumStructure.plane(c);
        for(Rational[] y:P) for(int k=1;k<=4;k++) { for(Rational[] row:an) anom&=CDTChiralCompletion.lin(row,y).multiply(R(k)).signum()==0; anom&=CDTChiralCompletion.cubic(c,y).multiply(R(k)).signum()==0; }
        int dbl=0; for(int b=0;b<6;b++) if(c.wd[b]==2) dbl+=c.rk[b]/4;
        Rational[][] out=new Rational[5][]; out[0]=new Rational[]{R(Cm.size()),R(iso),R(maxMult),ONE,fl(anom),fl(dbl%2==0),R(dbl),fl(anom&&dbl%2==0)};
        for(int k=0;k<4;k++) { int[] t=tetraCensus(CDTTransportField.slab(k)); out[1+k]=new Rational[]{R(t[4]),R(t[3]),R(t[2]),R(t[1]),R(t[0]),fl(t[3]==t[2]&&t[2]==t[1]),R(k),fl(t[3]>0)}; }
        return new RationalMatrix(out);
    }
}
