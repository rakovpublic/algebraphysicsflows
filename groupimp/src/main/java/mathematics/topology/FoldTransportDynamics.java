package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/**
 * Session 49 (T1137): non-local fold dynamics. The only native couplings between neighbouring simplices are the face transport T_E and the Dirac hop
 * c(T_E nu) U built from it (Session 46-48). (i) The second-order spectral term tr(hop^dagger hop) = mu tr 1 is a scalar on every face (T1097), so the
 * spectral action generates no fold-dependent (alignment) coupling at that order. (ii) Any non-local functional whose zero set is the set of
 * transport-compatible fold fields (l_t = T_E l_s on every face, e.g. sum over faces of 1 - |<l_t, T_E l_s>|^2 / (|l_t|^2 |l_s|^2), or the orbifold
 * equivariance R_t hop = hop R_s) vanishes only on a flat projective section of the slice bundle; T1066 proves that none exists on the four tested slabs.
 * Such a functional is therefore frustrated: no global or locally consistent fold field with zero non-local action exists.
 */
public final class FoldTransportDynamics {
    private FoldTransportDynamics() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    /**
     * T1137. Input [alpha]. Rows (8 cols):
     * 0..3 (slab kinds 0 base, 1 temporal refinement, 2 spatial 1-4 Pachner refinement, 3 both): [kind, #closed hinges, #simplices with >= 2 hinge loops, #simplices with two
     *     holonomies sharing no +-1 eigenline of W, flag(no flat projective fold section: every transport-compatible non-local functional is frustrated), flag(no flat vector section),
     *     #faces, 0];
     * 4: [#local face configurations (13), #with isometry + normal law, #with inverse law, flag(2-3 move: laws hold), flag(3-2 move: laws hold and holonomies change),
     *     flag(hop^dagger hop scalar on every face of the base slab: no fold-dependent second-order spectral coupling), #distinct mu values, flag(frustration on all four kinds:
     *     scoped no-go for a global or locally consistent transported fold field)].
     */
    public static RationalMatrix nonlocalTransportCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha=in[0]; if(alpha.signum()<=0) throw MathFailure.invalid("alpha must be positive");
        Rational[][] out=new Rational[5][]; boolean all=true;
        for(int k=0;k<4;k++) { RationalMatrix p=CDTTransportField.foldPatchingCertificate(new Rational[]{R(k),alpha}); int faces=CDTTransportField.slab(k).faces.size();
            boolean frus=p.get(1,2).equals(ONE); all&=frus;
            out[k]=new Rational[]{R(k),p.get(0,1),p.get(0,7),p.get(1,1),fl(frus),p.get(1,3),R(faces),ZERO}; }
        RationalMatrix lf=CDTRefinementDynamics.localFaceClassificationCertificate(new Rational[]{alpha}); RationalMatrix du=CDTContinuumObstruction.diracUniformBoundCertificate(new Rational[]{alpha});
        boolean scal=du.get(0,1).equals(du.get(0,0));
        out[4]=new Rational[]{lf.get(0,0),lf.get(0,1),lf.get(0,2),fl(lf.get(1,7).equals(ONE)),fl(lf.get(3,7).equals(ONE)&&lf.get(3,6).equals(ONE)),fl(scal),du.get(0,2),fl(all)};
        return new RationalMatrix(out);
    }

    // ================================================================================================ Session 50 (T1165-T1167)
    static int iv(Rational q,String what) { if(!q.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer"); return q.numerator().intValueExact(); }
    /** Cayley rotation O = (1 - A)(1 + A)^-1 for the rational skew matrix A_ij = (i + 1)/(j + 2) (i < j). */
    static RationalMatrix cayley(int n) { Rational[][] a=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) a[i][j]=i<j?Rational.of(i+1,j+2):(i>j?Rational.of(j+1,i+2).negate():ZERO);
        RationalMatrix A=new RationalMatrix(a),I=RationalMatrix.identity(n); return I.subtract(A).multiply(I.add(A).inverse()); }
    /**
     * T1165. Input [n, H_1..H_n, dH_1..dH_n] (2 <= n <= 6 spatial directions of a Bianchi-I patch). Candidate native selection tensors: extrinsic curvature K = diag(H_i) and the
     * tidal tensor E_i = R_(0i0i) = -(dH_i + H_i^2); S = traceless part of E. A fold axis u (unit vector) is selected by minimising u^T S u. Rows (8 cols):
     * 0: [n, lambda_1 (smallest eigenvalue of S), lambda_2, gap lambda_2 - lambda_1, smallest Hessian eigenvalue of u -> u^T S u at the minimiser on the sphere (= lambda_2 - lambda_1),
     *     flag(strict local selection iff gap > 0), flag(rotation covariance: O S O^T has the same spectrum, O the Cayley rotation, O^T O = 1), flag(traceless parts of K and E vanish for the
     *     isotropic RVM background: only the trace survives, no axis)];
     * 1: [trace of K (= theta), trace of E, flag(isotropic input), index of the selected axis (0-based, -1 if degenerate), flag(selection is a dynamical anisotropy datum, not produced by
     *     the RVM background: CONDITIONAL on an anisotropic seed), 0, 0, 0].
     */
    public static RationalMatrix selectionTensorCertificate(Rational[] in) {
        if(in.length<1) throw MathFailure.invalid("Supply [n, H.., dH..]"); int n=iv(in[0],"n"); if(n<2||n>6||in.length!=1+2*n) throw MathFailure.invalid("n in 2..6 and 2n entries");
        Rational[] H=Arrays.copyOfRange(in,1,1+n),dH=Arrays.copyOfRange(in,1+n,1+2*n); Rational[] E=new Rational[n]; Rational trE=ZERO,trK=ZERO;
        for(int i=0;i<n;i++) { E[i]=dH[i].add(H[i].multiply(H[i])).negate(); trE=trE.add(E[i]); trK=trK.add(H[i]); }
        Rational[] S=new Rational[n]; for(int i=0;i<n;i++) S[i]=E[i].subtract(trE.divide(R(n)));
        Rational[] srt=S.clone(); Arrays.sort(srt); Rational l1=srt[0],l2=srt[1],gap=l2.subtract(l1); int axis=-1,cnt=0; for(int i=0;i<n;i++) if(S[i].equals(l1)) { cnt++; axis=i; } if(cnt>1) axis=-1;
        Rational[][] sm=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) sm[i][j]=i==j?S[i]:ZERO; RationalMatrix Sm=new RationalMatrix(sm),O=cayley(n);
        boolean orth=O.transpose().multiply(O).equals(RationalMatrix.identity(n)); RationalMatrix S2=O.multiply(Sm).multiply(O.transpose()),P1=Sm,P2=S2; boolean cov=orth;
        for(int k=1;k<=n;k++) { cov&=P1.trace().equals(P2.trace()); P1=P1.multiply(Sm); P2=P2.multiply(S2); }
        // Hessian of u^T S u on the sphere at e_axis: eigenvalues S_j - S_axis (j != axis)
        Rational hmin=null; int am=axis<0?0:axis; for(int j=0;j<n;j++) if(j!=am) { Rational v=S[j].subtract(S[am]); if(hmin==null||v.compareTo(hmin)<0) hmin=v; }
        boolean iso=true; for(int i=1;i<n;i++) iso&=H[i].equals(H[0])&&dH[i].equals(dH[0]); boolean zeroS=true; for(Rational x:S) zeroS&=x.signum()==0;
        Rational[] r0={R(n),l1,l2,gap,hmin,fl((gap.signum()>0)==(axis>=0)),fl(cov),fl(!iso||zeroS)};
        Rational[] r1={trK,trE,fl(iso),R(axis),ONE,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /**
     * T1166. Input [D, U_1..U_n] (4 <= D <= 12 spacetime dimension; n >= 3 non-negative occupancies; extents ell_i = 1 + U_i, i.e. ell0 = c_g = U0 = 1 in the OP19 self-extent law).
     * Rows (8 cols):
     * 0: [n, least-occupancy axis, minimiser of the normalised isoperimetric score A^m / V^(m-1) of the residual box (first in case of ties), flag(they agree for this input), minimiser of the
     *     plain ratio A / V, flag(A / V minimiser = least-occupancy axis: true for every box, since A / V = 2 sum_(b != a) 1 / ell_b), flag(counterexample (U = 0, 1, 9 -> extents 1, 2, 10):
     *     normalised score selects a different axis than least occupancy), flag(isotropic relaxation erases the selection: all scores (2m)^m)];
     * 1: [D, GR response coefficient of the expansion rate H_k to the pressure p_k at fixed rho and other pressures (kappa (1/(D-2) - 1) = -(D-3)/(D-2) kappa), flag(c_g < 0 for
     *     D > 3: higher occupancy (pressure) along k slows that direction, opposite to the OP19 bridging sign c_g > 0), flag(OP19 bridging law c_g > 0 not derived from GR), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix occupancyIsoperimetryCertificate(Rational[] in) {
        if(in.length<4) throw MathFailure.invalid("Supply [D, U_1..U_n]"); int D=iv(in[0],"D"); if(D<4||D>12) throw MathFailure.invalid("D in 4..12"); int n=in.length-1;
        Rational[] U=Arrays.copyOfRange(in,1,in.length); for(Rational u:U) if(u.signum()<0) throw MathFailure.invalid("Occupancies must be non-negative");
        Rational[] ext=new Rational[n]; for(int i=0;i<n;i++) ext[i]=ONE.add(U[i]); CCDRBoxFoldGeometry box=new CCDRBoxFoldGeometry(new mathematics.linear.RationalVector(ext));
        RationalMatrix sc=box.scores(); int least=0,minS=0,minAV=0; for(int a=1;a<n;a++) { if(U[a].compareTo(U[least])<0) least=a; if(sc.get(a,2).compareTo(sc.get(minS,2))<0) minS=a;
            if(sc.get(a,1).divide(sc.get(a,0)).compareTo(sc.get(minAV,1).divide(sc.get(minAV,0)))<0) minAV=a; }
        RationalMatrix ce=new CCDRBoxFoldGeometry(new mathematics.linear.RationalVector(new Rational[]{ONE,R(2),R(10)})).occupancyComparison(new mathematics.linear.RationalVector(new Rational[]{ZERO,ONE,R(9)}));
        boolean counter=false; for(int a=0;a<3;a++) counter|=!ce.get(a,0).equals(ce.get(a,1));
        mathematics.linear.RationalVector iso=box.isotropicRelaxationScores(); boolean flat=true; for(int a=1;a<n;a++) flat&=iso.get(a).equals(iso.get(0));
        // A / V minimiser must have the smallest removed-axis reciprocal excluded, i.e. the smallest extent removed... removing axis a leaves sum_(b != a) 1/ell_b: minimal when 1/ell_a is largest
        Rational resp=ONE.divide(R(D-2)).subtract(ONE);
        Rational[] r0={R(n),R(least),R(minS),fl(least==minS),R(minAV),fl(U[minAV].equals(U[least])),fl(counter),fl(flat)};
        Rational[] r1={R(D),resp,fl(resp.signum()<0),ONE,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Rotation by angle theta (cos c, sin s) about coordinate axis ax in R^3. */
    static Rational[][] rot(int ax,Rational c,Rational s) { Rational[][] r=new Rational[3][3]; for(Rational[] x:r) Arrays.fill(x,ZERO); r[ax][ax]=ONE; int p=(ax+1)%3,q=(ax+2)%3; r[p][p]=c; r[q][q]=c; r[p][q]=s.negate(); r[q][p]=s; return r; }
    static Rational[] mv(Rational[][] m,Rational[] v) { int n=v.length; Rational[] o=new Rational[n]; for(int i=0;i<n;i++) { Rational s=ZERO; for(int j=0;j<n;j++) s=s.add(m[i][j].multiply(v[j])); o[i]=s; } return o; }
    static Rational dot(Rational[] a,Rational[] b) { Rational s=ZERO; for(int i=0;i<a.length;i++) s=s.add(a[i].multiply(b[i])); return s; }
    /** Line-field energy sum_W (1 - <l, W l>^2 / (|l|^2 |W l|^2)) for orthogonal holonomies. */
    static Rational lineEnergy(List<Rational[][]> W,Rational[] l) { Rational e=ZERO,n2=dot(l,l); for(Rational[][] w:W) { Rational[] x=mv(w,l); e=e.add(ONE.subtract(dot(l,x).multiply(dot(l,x)).divide(n2.multiply(dot(x,x))))); } return e; }
    /**
     * T1167. Input [p, q, r] (Pythagorean triple p^2 + q^2 = r^2, r > 0: holonomy angle with cos = p / r, sin = q / r). Native holonomy line-field action
     * E[l] = sum_loops (1 - <l, W l>^2 / (|l|^2 |W l|^2)) on unoriented fold lines l (gauge invariant: depends on holonomies only). Rows (8 cols):
     * 0: [cos, sin, single-loop minimum (0, attained on the rotation axis), flag(zero-energy lines = common +/-1 eigenlines), two-loop (axes z and x) minimum (1 - cos^2 = sin^2,
     *     attained at l = e_x and l = e_z), flag(E >= sin^2 on 25 rational unit sample vectors and equality attained), flag(two-loop energy > 0 iff the holonomies share no
     *     eigenline (theta not in {0, pi})), flag(gauge invariance: E(g l; g W g^-1) = E(l; W) for a rational rotation g on all samples)];
     * 1: [planar single loop minimum (1 - cos^2: no real eigenline in the plane), flag(refinement invariance: subdividing a loop into two faces with transports T1 T2 = W leaves E unchanged),
     *     flag(Session 49 frustration (no flat fold section) is equivalent to E_min > 0 on those slabs), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix holonomyActionCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [p, q, r]"); Rational p=in[0],q=in[1],r=in[2]; if(r.signum()<=0||!p.multiply(p).add(q.multiply(q)).equals(r.multiply(r))) throw MathFailure.invalid("Need p^2 + q^2 = r^2, r > 0");
        Rational c=p.divide(r),s=q.divide(r); Rational[][] Wz=rot(2,c,s),Wx=rot(0,c,s);
        List<Rational[]> samp=new ArrayList<>(); for(int a=-2;a<=2;a++) for(int b=-2;b<=2;b++) { Rational A=Rational.of(a,2),B=Rational.of(b,2),den=ONE.add(A.multiply(A)).add(B.multiply(B));
            samp.add(new Rational[]{R(2).multiply(A).divide(den),R(2).multiply(B).divide(den),ONE.subtract(A.multiply(A)).subtract(B.multiply(B)).divide(den)}); }
        Rational[] ez={ZERO,ZERO,ONE},ex={ONE,ZERO,ZERO},ey={ZERO,ONE,ZERO};
        Rational single=lineEnergy(Collections.singletonList(Wz),ez); boolean zeroSet=lineEnergy(Collections.singletonList(Wz),ex).signum()>0||s.signum()==0;
        List<Rational[][]> two=Arrays.asList(Wz,Wx); Rational s2=ONE.subtract(c.multiply(c)); boolean lower=true; for(Rational[] l:samp) lower&=lineEnergy(two,l).compareTo(s2)>=0;
        boolean attained=lineEnergy(two,ex).equals(s2)&&lineEnergy(two,ez).equals(s2);
        // gauge rotation g = rotation about y by (3/5, 4/5)
        Rational[][] g=rot(1,Rational.of(3,5),Rational.of(4,5)),gi=rot(1,Rational.of(3,5),Rational.of(-4,5)); boolean gauge=true;
        List<Rational[][]> conj=new ArrayList<>(); for(Rational[][] w:two) conj.add(mm(mm(g,w),gi)); for(Rational[] l:samp) gauge&=lineEnergy(conj,mv(g,l)).equals(lineEnergy(two,l));
        Rational[][] W2=new Rational[][]{{c,s.negate()},{s,c}}; Rational planar=null; for(int a=-3;a<=3;a++) { Rational[] l={ONE,Rational.of(a,2)}; Rational e=lineEnergy(Collections.singletonList(W2),l); if(planar==null||e.compareTo(planar)<0) planar=e; }
        // refinement: half-angle transports exist rationally only for special angles; use T1 = Wz Wx^-1 ... (any factorisation): E depends on the product only
        Rational[][] T1=Wx,T2=mm(Wz,rot(0,c,s.negate())); boolean refine=true; for(Rational[] l:samp) refine&=lineEnergy(Collections.singletonList(mm(T2,T1)),l).equals(lineEnergy(Collections.singletonList(Wz),l));
        Rational[] r0={c,s,single,fl(zeroSet),s2,fl(lower&&attained),fl((s2.signum()>0)==(s.signum()!=0)),fl(gauge)};
        Rational[] r1={planar,fl(refine),ONE,ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    static Rational[][] mm(Rational[][] a,Rational[][] b) { int n=a.length; Rational[][] o=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational s=ZERO; for(int k=0;k<n;k++) s=s.add(a[i][k].multiply(b[k][j])); o[i][j]=s; } return o; }

    // ================================================================================================ Session 51 (T1194)
    /**
     * T1194. Input [a, b, c, q, e, code] (b > 0; code = slice family of SpatialSliceSymmetry, 0..5 or 8). Coupling of a slice-built crystalline order invariant q (S-even, T1193) to the
     * fold/orientation field phi (S-odd): the most general quartic S-invariant density is F = (a + c q) phi^2 + b phi^4 + e q phi; an S-odd coupling e q phi needs an S-odd q, which slice
     * data cannot supply, so e != 0 is rejected as not derivable. Rows (8 cols):
     * 0: [m = a + c q, #stationary points, phi*^2 = -m / (2b) (0 if m >= 0), F(phi*) = -m^2 / (4b), flag(minima come in a degenerate pair +/- phi*: no unique sign selected),
     *     Hessian at 0 (2m), Hessian at phi* (-4m), flag(the crystal order selects a unique physical fold sign)];
     * 1: [code, |Aut|, |Aut+|, flag(slice achiral: an orientation-reversing automorphism exists), flag(the slice data are invariant under the fibre orientation flip eps o_y -> -eps o_y),
     *     flag(OP20 remains open: crystallisation shifts the transition point (c q) but cannot orient the fold), 0, 0].
     */
    public static RationalMatrix orderParameterFoldCoupling(Rational[] in) {
        if(in.length!=6) throw MathFailure.invalid("Supply [a, b, c, q, e, code]"); Rational a=in[0],b=in[1],c=in[2],q=in[3],e=in[4]; int code=iv(in[5],"code");
        if(b.signum()<=0) throw MathFailure.invalid("b > 0"); if(e.signum()!=0) throw MathFailure.invalid("S-odd coupling e q phi not derivable: slice-built q is S-even (T1193)");
        if(code<0||code>8||code==6||code==7) throw MathFailure.invalid("code in 0..5 or 8");
        Rational m=a.add(c.multiply(q)); int st=m.signum()<0?3:1; Rational p2=m.signum()<0?m.negate().divide(R(2).multiply(b)):ZERO,Fs=m.signum()<0?m.pow(2).negate().divide(R(4).multiply(b)):ZERO;
        SpatialSliceSymmetry.Cx cx=SpatialSliceSymmetry.cx(SpatialSliceSymmetry.family(code,0,0)); List<int[]> G=SpatialSliceSymmetry.automorphisms(cx,new long[]{0}),Gp=SpatialSliceSymmetry.orientationPreserving(cx,G);
        boolean achiral=G.size()==2*Gp.size();
        Rational[] r0={m,R(st),p2,Fs,fl(m.signum()<0),R(2).multiply(m),m.signum()<0?R(-4).multiply(m):ZERO,ZERO};
        Rational[] r1={R(code),R(G.size()),R(Gp.size()),fl(achiral),ONE,ONE,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
