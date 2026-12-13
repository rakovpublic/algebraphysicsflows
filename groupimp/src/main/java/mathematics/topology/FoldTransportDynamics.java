package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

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
}
