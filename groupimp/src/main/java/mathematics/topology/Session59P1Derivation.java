package mathematics.topology;

import mathematics.analytic.NumberFieldMatrix;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.DAOCommutantDerivation;
import mathematics.numbers.Rational;
import mathematics.numbers.RestrictedColorStabilizer;
import mathematics.representation.Echelon;
import mathematics.representation.ExactGradedComplex;
import mathematics.representation.MatrixLieAlgebra;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseRationalSystem;
import mathematics.structures.ExactScalarExtension;
import mathematics.structures.NumberFieldElement;
import mathematics.structures.RootSystem;
import mathematics.topology.Session57P1Derivation.Data;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 59 (T1421-T1450; P1 CDT-DA/O): derivation attack on the bridge, the real structure, the native scalar field, the hypercharge ray, B-L, the Higgs
 * orbit, compactified chirality, the order-three datum, BV, the six independent paths and the P1 dependency graph. All results are exact (rational or
 * quadratic-number-field arithmetic). Every public method is registered as a CCDRFinitePath operation (CCDRFinitePathSession59Operations) and exposed as a
 * typed flow in DAOModuleFlow.
 *
 * <p>Main results (statuses and levels in docs/audit/TASK1421_PLUS_MATHEMATICAL_RESULTS.md):
 * <ul>
 * <li>T1427-T1429: the colour identification psi is DERIVED over the adjoined field L = Q(sqrt(-gamma)) (not over Q, where the Killing discriminants differ):
 * irreducible rational colour submodules V_P, V_D are cut out by rational idempotents of the triplet commutants, the unique invariant forms are made
 * L(J)-hermitian, an explicit hermitian similitude Y : V_P -> V_D with Y J^ = J_D Y is constructed (Gram-Schmidt + exact norm equations), and
 * psi(x) = Y x Y^-1 lands in span_L(Dixon colour), preserves brackets and the trace form; the full 16-dimensional bridge with derived psi is then a linear system.</li>
 * <li>T1425/T1426: Galois restriction Res_{L/Q} H carries the Q-linear involution sigma with sigma J^ sigma = -J^ commuting with all rational native data
 * (Galois doubling H (+) Hbar); order zero for colour is impossible for ANY invertible U (linear or semilinear, any field) on the undoubled carrier, because the
 * Q-simple ideals of the triplet part of Comm(colour, Gamma, D0) have dimension below 8.</li>
 * <li>T1430: Comm(C, J, Gamma, D0, weak) = K (+) K, K = Q(sqrt gamma); sqrt(-gamma) is not in K: no weak-compatible native square root (scoped NO_GO).</li>
 * <li>T1431/T1432: the Session 57 swap S is an automorphism of the whole native datum (colour, J, Gamma, D0, h, weak span, B-L) with S T3R S = -T3R: no
 * automorphism-equivariant hypercharge-ray selector exists on equal-type carriers (scoped NO_GO, complete over all equivariant constructions).</li>
 * </ul>
 */
public final class Session59P1Derivation {
    private Session59P1Derivation() {}
    static final Rational ONE=Rational.ONE, ZERO=Rational.ZERO;
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { Rational[] o=new Rational[8]; Arrays.fill(o,ZERO); System.arraycopy(r,0,o,0,Math.min(8,r.length)); return o; }
    static RationalMatrix rows(List<Rational[]> r) { return new RationalMatrix(r.toArray(new Rational[0][])); }
    static Data data(Rational[] in,int len,String usage) { if(in.length!=len) throw MathFailure.invalid(usage); return Session57P1Derivation.data(in[0],in[1]); }
    static List<RationalMatrix> L(List<RationalMatrix> a,RationalMatrix... b) { return Session57P1Derivation.list(a,b); }
    static boolean commutes(RationalMatrix a,RationalMatrix b) { return Session57P1Derivation.commutes(a,b); }
    static boolean commutesAll(RationalMatrix a,List<RationalMatrix> b) { return Session57P1Derivation.commutesAll(a,b); }
    static int span(List<RationalMatrix> xs) { return xs.isEmpty()?0:Session57P1Derivation.span(xs); }
    static Rational cls(Rational q) { return Session57P1Derivation.cls(q); }
    static Rational scalar(RationalMatrix x) { return Session57P1Derivation.scalar(x); }
    static RationalMatrix casimir(List<RationalMatrix> g) { return Session58P1Integration.casimir(g); }
    static RationalMatrix bl(Data d) { return d.J.multiply(d.Pt.scale(Rational.of(1,3)).subtract(d.Ps)); }
    /** Memo for the expensive [face, alpha] operations (results are immutable exact matrices; the graph operation reuses them). */
    private static final Map<String,RationalMatrix> MEMO=Collections.synchronizedMap(new HashMap<>());
    static RationalMatrix memo(String op,Rational[] in,java.util.function.Supplier<RationalMatrix> f) { String k=op+Arrays.toString(in); RationalMatrix r=MEMO.get(k); if(r==null) { r=f.get(); MEMO.put(k,r); } return r; }
    static double dbl(Rational r) { return new java.math.BigDecimal(r.numerator()).divide(new java.math.BigDecimal(r.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    static Rational abs(Rational r) { return r.signum()<0?r.negate():r; }

    // ================================================================================================ T1427 / T1428 / T1429: derived colour identification psi
    /** One side of the bridge: rational irreducible colour submodule V (basis columns B), restricted colour rho, restricted J, invariant form H. */
    static final class Side { RationalMatrix x, e, B, Jr, H; List<RationalMatrix> rho; int forms; boolean jPreserves; }
    /**
     * Rational irreducible colour submodule e(M) of the triplet isotype: e = (P_t + x)/2 for a non-central element x of the triplet commutant
     * Comm(colour, J) P_t with x^2 = q^2 P_t (q rational; deterministic search over basis elements and their pairwise sums/differences).
     */
    static Side side(List<RationalMatrix> col,RationalMatrix J) {
        int n=J.rows(); Side s=new Side(); RationalMatrix Pt=casimir(col); Rational c0=null;
        // the triplet isotype projector: Casimir / (its nonzero eigenvalue)
        for(Rational ev:MatrixLieAlgebra.rationalSpectrum(Pt).keySet()) if(ev.signum()!=0) c0=ev; if(c0==null) throw MathFailure.undefined("Colour acts trivially");
        Pt=Pt.scale(ONE.divide(c0)); if(!Pt.multiply(Pt).equals(Pt)) throw MathFailure.undefined("Colour Casimir has more than one nonzero eigenvalue");
        List<RationalMatrix> C=DAOCommutantDerivation.commutantSkew52(L(col,J),null,n), Ct=new ArrayList<>();
        for(RationalMatrix c:C) { RationalMatrix y=Pt.multiply(c).multiply(Pt); if(!y.isZero()&&span(L(Ct,y))>Ct.size()) Ct.add(y); }
        List<RationalMatrix> cand=new ArrayList<>(Ct); for(int i=0;i<Ct.size();i++) for(int j=i+1;j<Ct.size();j++) { cand.add(Ct.get(i).add(Ct.get(j))); cand.add(Ct.get(i).subtract(Ct.get(j))); }
        List<RationalMatrix> centre=Arrays.asList(Pt,J.multiply(Pt));
        for(RationalMatrix y:cand) { Rational q=Session57P1Derivation.ratio(y.multiply(y),Pt); if(q==null||q.signum()<=0||!ExactScalarExtension.isRationalSquare(q)) continue;
            if(span(L(centre,y))==2) continue; s.x=y.scale(ONE.divide(ExactScalarExtension.rationalSqrt(q))); break; }
        if(s.x==null) throw MathFailure.undefined("No rational non-central involution in the triplet commutant: no rational irreducible submodule found");
        s.e=Pt.add(s.x).scale(Rational.of(1,2));
        Echelon ech=new Echelon(n); List<Rational[]> cols=new ArrayList<>(); for(int j=0;j<n;j++) { Rational[] v=Echelon.flatten(s.e.multiply(unitColumn(n,j))); if(ech.add(v)) cols.add(v); }
        Rational[][] b=new Rational[n][cols.size()]; for(int j=0;j<cols.size();j++) for(int i=0;i<n;i++) b[i][j]=cols.get(j)[i]; s.B=new RationalMatrix(b);
        RationalMatrix left=s.B.transpose().multiply(s.B).inverse().multiply(s.B.transpose());
        s.rho=new ArrayList<>(); for(RationalMatrix c:col) s.rho.add(left.multiply(c).multiply(s.B)); s.Jr=left.multiply(J).multiply(s.B);
        s.jPreserves=J.multiply(s.B).equals(s.B.multiply(s.Jr));
        List<RationalMatrix> forms=MatrixLieAlgebra.closure("V",s.rho,null).invariantBilinearForms(true); s.forms=forms.size(); if(forms.isEmpty()) throw MathFailure.undefined("No invariant form on V");
        s.H=forms.get(0); if(s.H.get(0,0).signum()<0) s.H=s.H.scale(R(-1)); return s;
    }
    static RationalMatrix unitColumn(int n,int j) { Rational[][] a=new Rational[n][1]; for(int i=0;i<n;i++) a[i][0]=i==j?ONE:ZERO; return new RationalMatrix(a); }

    /** Exact bridge data over L. */
    static final class ColourBridge {
        NumberFieldElement.Field L; Rational d; Rational lambda; NumberFieldMatrix Y, X; NumberFieldElement[][] psi; List<NumberFieldMatrix> psiFull=new ArrayList<>();
        Side P, D; boolean yComplex, ySimilitude, psiInSpan, psiInvertible, witness, witnessEquations; int bracketFailures, traceFailures, bridgeDimL;
    }
    static ColourBridge colourBridge(Rational face,Rational alpha) {
        Data dd=Session57P1Derivation.data(face,alpha);
        List<RationalMatrix> colP=CDTChiralCompletion.sub16(dd.f.col), colD=RestrictedColorStabilizer.model().generators();
        RationalMatrix JP=CDTChiralCompletion.sub16(dd.f.J), JD=DAOCommutantDerivation.model().complexStructure();
        Rational gam=scalar(JP.multiply(JP)); if(gam==null||gam.signum()>=0) throw MathFailure.undefined("J restricted to M+ is not a negative scalar square");
        ColourBridge cb=new ColourBridge(); cb.P=side(colP,JP); cb.D=side(colD,JD);
        NumberFieldElement delta=ExactScalarExtension.sqrt(gam.negate()); NumberFieldElement.Field L=delta.field(); cb.L=L; cb.d=L.modulus().coefficient(0).negate();
        NumberFieldMatrix JhP=NumberFieldMatrix.of(L,cb.P.Jr).scale(delta.inverse()), JDL=NumberFieldMatrix.of(L,cb.D.Jr);
        Rational jd2=scalar(cb.D.Jr.multiply(cb.D.Jr)); if(jd2==null||!jd2.equals(R(-1))) throw MathFailure.undefined("Dixon complex structure must square to -1");
        NumberFieldMatrix HP=NumberFieldMatrix.of(L,cb.P.H), HD=NumberFieldMatrix.of(L,cb.D.H);
        Hermitian hp=orthonormalise(L,cb.d,HP,JhP), hd=orthonormalise(L,cb.d,HD,JDL);
        cb.lambda=hp.lambda.divide(hd.lambda);
        int n=cb.P.B.columns(), m=colP.size(); NumberFieldElement[][] src=new NumberFieldElement[n][n], dst=new NumberFieldElement[n][n];
        for(int i=0;i<n/2;i++) { NumberFieldMatrix s1=hp.basis.get(i), s2=JhP.multiply(s1), t1=hd.basis.get(i), t2=JDL.multiply(t1);
            for(int r=0;r<n;r++) { src[r][2*i]=s1.get(r,0); src[r][2*i+1]=s2.get(r,0); dst[r][2*i]=t1.get(r,0); dst[r][2*i+1]=t2.get(r,0); } }
        cb.Y=new NumberFieldMatrix(L,dst).multiply(new NumberFieldMatrix(L,src).inverse());
        cb.yComplex=cb.Y.multiply(JhP).equals(JDL.multiply(cb.Y)); cb.ySimilitude=cb.Y.transpose().multiply(HD).multiply(cb.Y).equals(HP.scale(L.constant(cb.lambda)));
        NumberFieldMatrix Yi=cb.Y.inverse(); NumberFieldElement[][] A=new NumberFieldElement[n*n][colD.size()];
        for(int b=0;b<colD.size();b++) { NumberFieldMatrix r=NumberFieldMatrix.of(L,cb.D.rho.get(b)); for(int i=0;i<n;i++) for(int j=0;j<n;j++) A[i*n+j][b]=r.get(i,j); }
        NumberFieldMatrix Am=new NumberFieldMatrix(L,A); cb.psi=new NumberFieldElement[m][colD.size()]; cb.psiInSpan=true;
        for(int a=0;a<m;a++) { NumberFieldMatrix im=cb.Y.multiply(NumberFieldMatrix.of(L,cb.P.rho.get(a))).multiply(Yi); NumberFieldElement[][] rhs=new NumberFieldElement[n*n][1]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) rhs[i*n+j][0]=im.get(i,j);
            NumberFieldMatrix sol; try { sol=Am.solve(new NumberFieldMatrix(L,rhs)); } catch(MathFailure e) { cb.psiInSpan=false; break; }
            for(int b=0;b<colD.size();b++) cb.psi[a][b]=sol.get(b,0); }
        if(!cb.psiInSpan) return cb;
        cb.psiInvertible=colD.size()==m&&!new NumberFieldMatrix(L,cb.psi).determinant().isZero();
        for(int a=0;a<m;a++) { NumberFieldMatrix z=NumberFieldMatrix.zero(L,16,16); for(int b=0;b<colD.size();b++) z=z.add(NumberFieldMatrix.of(L,colD.get(b)).scale(cb.psi[a][b])); cb.psiFull.add(z); }
        Echelon pe=new Echelon(256); for(RationalMatrix x:colP) pe.add(Echelon.flatten(x));
        for(int x=0;x<m;x++) for(int y=0;y<m;y++) { NumberFieldMatrix lhs=cb.psiFull.get(x).commutator(cb.psiFull.get(y)); Rational[] co=pe.coordinates(Echelon.flatten(Session57P1Derivation.br(colP.get(x),colP.get(y))));
            if(co==null) { cb.bracketFailures++; continue; } NumberFieldMatrix rhs=NumberFieldMatrix.zero(L,16,16); for(int c=0;c<m;c++) if(co[c].signum()!=0) rhs=rhs.add(cb.psiFull.get(c).scale(L.constant(co[c]))); if(!lhs.equals(rhs)) cb.bracketFailures++;
            if(!cb.psiFull.get(x).multiply(cb.psiFull.get(y)).trace().equals(L.constant(colP.get(x).multiply(colP.get(y)).trace()))) cb.traceFailures++; }
        List<NumberFieldMatrix> A16=new ArrayList<>(), B16=new ArrayList<>(); A16.add(NumberFieldMatrix.of(L,JP).scale(delta.inverse())); B16.add(NumberFieldMatrix.of(L,JD));
        for(int a=0;a<m;a++) { A16.add(NumberFieldMatrix.of(L,colP.get(a))); B16.add(cb.psiFull.get(a)); }
        List<NumberFieldMatrix> sp=NumberFieldMatrix.intertwinerSpanningSet(A16,B16); cb.bridgeDimL=sp.size()/L.degree();
        if(!sp.isEmpty()) for(int t=0;t<8&&!cb.witness;t++) { NumberFieldMatrix X=NumberFieldMatrix.zero(L,16,16); for(int i=0;i<sp.size();i++) X=X.add(sp.get(i).scale(L.constant(R(1+((long)(i+t)*7)%5))));
            if(!X.determinant().isZero()) { cb.witness=true; cb.X=X; } }
        if(cb.witness) { cb.witnessEquations=true; for(int i=0;i<A16.size();i++) cb.witnessEquations&=cb.X.multiply(A16.get(i)).equals(B16.get(i).multiply(cb.X)); }
        return cb;
    }

    /** L(J)-orthonormal basis of (V, lambda H) with lambda = 1 / (a_1 a_2 a_3) (rational Gram-Schmidt values), J an H-orthogonal complex structure over L. */
    static final class Hermitian { Rational lambda; List<NumberFieldMatrix> basis=new ArrayList<>(); }
    static NumberFieldElement ip(NumberFieldMatrix H,NumberFieldMatrix u,NumberFieldMatrix v) { return u.transpose().multiply(H).multiply(v).get(0,0); }
    static List<NumberFieldMatrix> gramSchmidt(NumberFieldElement.Field L,NumberFieldMatrix H,NumberFieldMatrix J) {
        List<NumberFieldMatrix> out=new ArrayList<>(); int n=H.rows();
        for(int c=0;c<n&&out.size()<n/2;c++) { NumberFieldElement[][] v=new NumberFieldElement[n][1]; for(int i=0;i<n;i++) v[i][0]=L.constant(i==c?ONE:ZERO); NumberFieldMatrix x=new NumberFieldMatrix(L,v);
            x=project(H,J,out,x); if(!x.isZero()) out.add(x); }
        return out;
    }
    static NumberFieldMatrix project(NumberFieldMatrix H,NumberFieldMatrix J,List<NumberFieldMatrix> on,NumberFieldMatrix x) {
        for(NumberFieldMatrix u:on) { NumberFieldElement uu=ip(H,u,u); NumberFieldMatrix Ju=J.multiply(u); x=x.subtract(u.scale(ip(H,u,x).divide(uu))).subtract(Ju.scale(ip(H,Ju,x).divide(uu))); } return x;
    }
    static Rational rationalValue(NumberFieldElement x) { if(!x.isRational()) throw MathFailure.undefined("Hermitian value is irrational: the rational Gram-Schmidt route does not apply"); return x.coordinates().get(0); }
    static Hermitian orthonormalise(NumberFieldElement.Field L,Rational d,NumberFieldMatrix H,NumberFieldMatrix J) {
        List<NumberFieldMatrix> basis=gramSchmidt(L,H,J); int k0=basis.size(); Rational prod=ONE; for(NumberFieldMatrix u:basis) prod=prod.multiply(rationalValue(ip(H,u,u)));
        Hermitian out=new Hermitian(); out.lambda=ONE.divide(prod); NumberFieldMatrix Hl=H.scale(L.constant(out.lambda));
        for(int step=0;step<k0;step++) {
            int k=basis.size(); Rational[] c=new Rational[k]; for(int i=0;i<k;i++) c[i]=rationalValue(ip(Hl,basis.get(i),basis.get(i)));
            NumberFieldMatrix v=null;
            if(k==1) { NumberFieldElement[] t=normSolve(L,d,L.constant(ONE.divide(c[0]))); if(t==null) throw MathFailure.undefined("Norm equation x^2 + y^2 = "+ONE.divide(c[0])+" unsolved in the bounded search");
                v=basis.get(0).scale(t[0]).add(J.multiply(basis.get(0)).scale(t[1])); }
            else { for(int i=0;i<k;i++) { Rational r=squarefreeScale(c[i]); NumberFieldElement sc=L.constant(r); c[i]=c[i].multiply(r).multiply(r);
                    long dd=d.numerator().longValueExact(); if(c[i].denominator().equals(BigInteger.ONE)&&c[i].numerator().mod(BigInteger.valueOf(Math.abs(dd))).signum()==0&&dd>1) { sc=sc.multiply(L.generator().scale(Rational.of(1,dd))); c[i]=c[i].divide(d); }
                    basis.set(i,basis.get(i).scale(sc)); }
                long[] sol=represent(c); if(sol==null) throw MathFailure.undefined("Diagonal form "+Arrays.toString(c)+" does not represent a square in the bounded search");
                for(int i=0;i<k;i++) { NumberFieldMatrix term=basis.get(i).scale(L.constant(Rational.of(sol[2*i],sol[2*k]))).add(J.multiply(basis.get(i)).scale(L.constant(Rational.of(sol[2*i+1],sol[2*k])))); v=v==null?term:v.add(term); } }
            if(!ip(Hl,v,v).equals(L.constant(ONE))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Orthonormalisation step failed");
            out.basis.add(v);
            List<NumberFieldMatrix> nb=new ArrayList<>(), sp=new ArrayList<>(out.basis);
            for(NumberFieldMatrix w:basis) { NumberFieldMatrix x=project(Hl,J,sp,w); if(!x.isZero()&&nb.size()<k-1) { nb.add(x); sp.add(x); } }
            basis=nb;
        }
        return out;
    }
    /** r with c r^2 a squarefree integer. */
    static Rational squarefreeScale(Rational c) { BigInteger pq=c.numerator().abs().multiply(c.denominator()); long n=pq.longValueExact(), m=1; for(long p=2;p*p<=n;p++) while(n%(p*p)==0) { n/=p*p; m*=p; }
        return new Rational(c.denominator(),BigInteger.ONE).divide(R(m)); }
    /** Integer solution of sum_i c_i (X_i^2 + Y_i^2) = D^2 (c_i positive integers), D <= 4000; returns [X_0, Y_0, ..., D]. */
    static long[] represent(Rational[] c) { int k=c.length; for(Rational x:c) if(x.signum()<=0||!x.denominator().equals(BigInteger.ONE)) throw MathFailure.undefined("Positive integer coefficients required");
        for(long D=1;D<=4000;D++) { long[] cur=new long[2*k+1]; cur[2*k]=D; if(search(c,0,R(D*D),cur)) return cur; } return null; }
    static boolean search(Rational[] c,int i,Rational rem,long[] cur) { int k=c.length;
        if(i==k-1) { Rational q=rem.divide(c[i]); if(q.signum()<0||!q.denominator().equals(BigInteger.ONE)) return false; long Q=q.numerator().longValueExact(); long[] t=twoSquares(Q); if(t==null) return false; cur[2*i]=t[0]; cur[2*i+1]=t[1]; return true; }
        long bound=(long)Math.floor(Math.sqrt(dbl(rem.divide(c[i]))))+1;
        for(long x=bound;x>=0;x--) for(long y=0;y<=x;y++) { Rational r=rem.subtract(c[i].multiply(R(x*x+y*y))); if(r.signum()<0) continue; cur[2*i]=x; cur[2*i+1]=y; if(search(c,i+1,r,cur)) return true; }
        return false; }
    static long[] twoSquares(long Q) { for(long x=0;x*x<=Q;x++) { long y2=Q-x*x; long y=(long)Math.round(Math.sqrt((double)y2)); while(y*y>y2) y--; while((y+1)*(y+1)<=y2) y++; if(y*y==y2) return new long[]{x,y}; } return null; }
    /** x, y in L = Q(sqrt d) with x^2 + y^2 = t (t rational: rational two-square decomposition of t or t/d; otherwise a bounded search). */
    static NumberFieldElement[] normSolve(NumberFieldElement.Field L,Rational d,NumberFieldElement t) {
        if(t.isRational()) { Rational r=t.coordinates().get(0); for(int pass=0;pass<2;pass++) { Rational rr=pass==0?r:r.divide(d); if(rr.signum()<0) continue; long n=rr.numerator().multiply(rr.denominator()).longValueExact(); long[] s=twoSquares(n);
                if(s!=null) { Rational q=new Rational(rr.denominator(),BigInteger.ONE); NumberFieldElement x=L.constant(R(s[0]).divide(q)), y=L.constant(R(s[1]).divide(q)); if(pass==1) { x=x.multiply(L.generator()); y=y.multiply(L.generator()); } return new NumberFieldElement[]{x,y}; } } }
        return null;
    }

    /**
     * T1427 / T1428 / T1429. Derived colour identification psi : su(3)_P1 -> su(3)_Dixon and the full 16-dimensional bridge. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [face, dim g_P, dim g_D, square class of det Killing (P), (D), flag(classes differ: no Q-isomorphism, the Killing forms are not Q-isometric),
     *     #invariant symmetric cubics (P), (D)]
     * 1: [class of &lt;d,d&gt;_Killing (P), (D), flag(class ratio = class of -gamma: the invariants agree over L), dim V_P, dim V_D, #invariant forms on V_P, on V_D, flag(J preserves V on both sides)]
     * 2: [similitude factor lambda, flag(Y J^ = J_D Y), flag(Y^T H_D Y = lambda H_P), flag(psi(colour_P) in span_L colour_D), #bracket failures, #trace-form failures,
     *     flag(psi invertible), d (L = Q(sqrt d))]
     * 3: [dim_L of the full bridge {X : X J^ = J_D X, X c = psi(c) X}, flag(invertible witness), flag(witness satisfies every equation), flag(psi DERIVED over L), 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix colourIdentification59(Rational[] in) { return memo("colourIdentification59",in,()->colourIdentification59Impl(in)); }
    static RationalMatrix colourIdentification59Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]"); Data dd=Session57P1Derivation.data(in[0],in[1]);
        List<RationalMatrix> colP=CDTChiralCompletion.sub16(dd.f.col), colD=RestrictedColorStabilizer.model().generators();
        MatrixLieAlgebra gP=MatrixLieAlgebra.closure("P",colP,null), gD=MatrixLieAlgebra.closure("D",colD,null);
        RationalMatrix kP=gP.killingForm(), kD=gD.killingForm(); Rational cP=cls(kP.determinant()), cD=cls(kD.determinant());
        List<Rational[]> cuP=cubicInvariants(gP.structureConstants()), cuD=cubicInvariants(gD.structureConstants());
        Rational qP=cuP.size()==1?cubicNorm(cuP.get(0),kP.inverse()):ZERO, qD=cuD.size()==1?cubicNorm(cuD.get(0),kD.inverse()):ZERO;
        Rational gam=scalar(CDTChiralCompletion.sub16(dd.f.J).multiply(CDTChiralCompletion.sub16(dd.f.J)));
        boolean ratio=qP.signum()!=0&&qD.signum()!=0&&cls(qP.divide(qD)).equals(cls(gam.negate()));
        ColourBridge cb=colourBridge(in[0],in[1]);
        boolean derived=cb.yComplex&&cb.ySimilitude&&cb.psiInSpan&&cb.bracketFailures==0&&cb.traceFailures==0&&cb.psiInvertible&&cb.witness&&cb.witnessEquations;
        return rows(Arrays.asList(row(in[0],R(gP.dimension()),R(gD.dimension()),cP,cD,fl(!cP.equals(cD)),R(cuP.size()),R(cuD.size())),
            row(qP.signum()==0?ZERO:cls(qP),qD.signum()==0?ZERO:cls(qD),fl(ratio),R(cb.P.B.columns()),R(cb.D.B.columns()),R(cb.P.forms),R(cb.D.forms),fl(cb.P.jPreserves&&cb.D.jPreserves)),
            row(cb.lambda,fl(cb.yComplex),fl(cb.ySimilitude),fl(cb.psiInSpan),R(cb.bracketFailures),R(cb.traceFailures),fl(cb.psiInvertible),cb.d),
            row(R(cb.bridgeDimL),fl(cb.witness),fl(cb.witnessEquations),fl(derived))));
    }
    /** Invariant symmetric trilinear forms on a Lie algebra with structure constants f[a][b][c] ([X_a, X_b] = sum_c f_abc X_c); full m^3 tensors. */
    static List<Rational[]> cubicInvariants(Rational[][][] f) {
        int m=f.length; Map<String,Integer> pos=new HashMap<>(); int cnt=0;
        for(int a=0;a<m;a++) for(int b=a;b<m;b++) for(int c=b;c<m;c++) pos.put(a+","+b+","+c,cnt++);
        SparseRationalSystem s=new SparseRationalSystem(cnt);
        for(int x=0;x<m;x++) for(int a=0;a<m;a++) for(int b=a;b<m;b++) for(int c=b;c<m;c++) { Map<Integer,Rational> eq=new HashMap<>();
            for(int e=0;e<m;e++) { put(eq,pos,f[x][a][e],e,b,c); put(eq,pos,f[x][b][e],a,e,c); put(eq,pos,f[x][c][e],a,b,e); }
            eq.values().removeIf(v->v.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        List<Rational[]> out=new ArrayList<>();
        for(RationalVector v:s.nullspace()) { Rational[] t=new Rational[m*m*m]; for(int a=0;a<m;a++) for(int b=0;b<m;b++) for(int c=0;c<m;c++) { int[] k={a,b,c}; Arrays.sort(k); t[(a*m+b)*m+c]=v.get(pos.get(k[0]+","+k[1]+","+k[2])); } out.add(t); }
        return out;
    }
    static void put(Map<Integer,Rational> eq,Map<String,Integer> pos,Rational co,int a,int b,int c) { if(co.signum()==0) return; int[] k={a,b,c}; Arrays.sort(k); eq.merge(pos.get(k[0]+","+k[1]+","+k[2]),co,Rational::add); }
    /** &lt;d, d&gt; = d_abc d_def K^ad K^be K^cf. */
    static Rational cubicNorm(Rational[] d,RationalMatrix Ki) { int m=Ki.rows(); Rational[] t1=new Rational[m*m*m], t2=new Rational[m*m*m]; Rational s=ZERO;
        for(int x=0;x<m;x++) for(int b=0;b<m;b++) for(int c=0;c<m;c++) { Rational v=ZERO; for(int a=0;a<m;a++) v=v.add(Ki.get(x,a).multiply(d[(a*m+b)*m+c])); t1[(x*m+b)*m+c]=v; }
        for(int x=0;x<m;x++) for(int y=0;y<m;y++) for(int c=0;c<m;c++) { Rational v=ZERO; for(int b=0;b<m;b++) v=v.add(Ki.get(y,b).multiply(t1[(x*m+b)*m+c])); t2[(x*m+y)*m+c]=v; }
        for(int x=0;x<m;x++) for(int y=0;y<m;y++) for(int z=0;z<m;z++) { Rational v=ZERO; for(int c=0;c<m;c++) v=v.add(Ki.get(z,c).multiply(t2[(x*m+y)*m+c])); s=s.add(v.multiply(d[(x*m+y)*m+z])); }
        return s; }

    // ================================================================================================ T1424 / T1425 / T1426: semilinear real structure
    /** Field L and J^ = J (P_s / delta_s + P_t / delta_t) on the 32-dimensional carrier (delta^2 = -gamma); throws if the two square classes differ. */
    static NumberFieldMatrix jHat(Data d) {
        RationalMatrix J2=d.J.multiply(d.J); Rational gs=Session57P1Derivation.ratio(J2.multiply(d.Ps),d.Ps), gt=Session57P1Derivation.ratio(J2.multiply(d.Pt),d.Pt);
        if(gs==null||gt==null) throw MathFailure.undefined("J^2 is not scalar on the isotypes");
        NumberFieldElement ds=ExactScalarExtension.sqrt(gs.negate()); Rational r=ExactScalarExtension.rationalSqrt(gt.divide(gs)); if(r==null) throw MathFailure.undefined("Different square classes on the two isotypes: no common L");
        NumberFieldElement.Field L=ds.field(); NumberFieldElement dt=ds.scale(r);
        return NumberFieldMatrix.of(L,d.J.multiply(d.Ps)).scale(ds.inverse()).add(NumberFieldMatrix.of(L,d.J.multiply(d.Pt)).scale(dt.inverse()));
    }
    static RationalMatrix res(NumberFieldElement.Field L,RationalMatrix x) { return NumberFieldMatrix.of(L,x).restrictionOfScalars(); }
    /**
     * T1424-T1426. Semilinear real structures on the P1 carrier. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0 (Galois restriction Res_{L/Q} H, dim 2n over Q): [2n, d (L = Q(sqrt d)), flag(sigma^2 = 1), flag(sigma J^ sigma = -J^: sigma is J^-antilinear), flag([sigma, J] = 0),
     *    flag(sigma commutes with colour, weak, Gamma, D0), flag(sigma orthogonal for the trace form Tr_{L/Q} h), Q-dimension of the sigma-fixed space (Galois descent)]
     * 1 (KO signs): [eps, eps', eps'' for J = sigma; eps, eps', eps'' for J = Gamma sigma; #order-zero failing colour pairs for J = sigma; KO dimension matched by sigma (-1 none)]
     * 2 (order-zero obstruction, ANY invertible U, linear or semilinear, any field): [dim Comm(colour, Gamma, D0), max Q-simple ideal dimension in its triplet part,
     *    rank P_t, rank P_s, flag(theorem, even KO), dim Comm(colour, D0), max Q-simple ideal dimension in its triplet part, flag(theorem, odd KO)]
     * 3 (charge conjugation): [dim{U : [U, colour] = 0, U J = -J U} supported on P_t, on P_s, flag(no colour-equivariant antilinear map on the triplets),
     *    flag(semilinear sigma-intertwiners of (colour, Gamma, D0) exist: L-dim > 0), L-dim of those intertwiners on the 16-dim chiral half, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix semilinearRealStructure59(Rational[] in) { return memo("semilinearRealStructure59",in,()->semilinearRealStructure59Impl(in)); }
    static RationalMatrix semilinearRealStructure59Impl(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); NumberFieldMatrix Jh=jHat(d); NumberFieldElement.Field L=Jh.field(); Rational dsq=L.modulus().coefficient(0).negate();
        NumberFieldElement sg=L.generator().negate(); int n=d.n;
        RationalMatrix S=NumberFieldMatrix.semilinearRestriction(NumberFieldMatrix.identity(L,n),sg), I2=RationalMatrix.identity(2*n), JhQ=Jh.restrictionOfScalars();
        boolean s2=S.multiply(S).equals(I2), anti=S.multiply(JhQ).multiply(S).add(JhQ).isZero(), sj=commutes(S,res(L,d.J));
        boolean sAll=commutes(S,res(L,d.G))&&commutes(S,res(L,d.D)); for(RationalMatrix x:L(d.col,d.W.toArray(new RationalMatrix[0]))) sAll&=commutes(S,res(L,x));
        Rational[][] tg=new Rational[2][2]; NumberFieldElement g=L.generator(); for(int p=0;p<2;p++) for(int q=0;q<2;q++) tg[p][q]=(p+q==0?L.constant(ONE):(p+q==1?g:g.multiply(g))).trace();
        RationalMatrix HQ=kron(d.h,new RationalMatrix(tg)); boolean orth=S.transpose().multiply(HQ).multiply(S).equals(HQ);
        int fixed=NumberFieldMatrix.semilinearFixedDimension(NumberFieldMatrix.identity(L,n),sg);
        Rational[] r0=row(R(2*n),dsq,fl(s2),fl(anti),fl(sj),fl(sAll),fl(orth),R(fixed));
        RationalMatrix GQ=res(L,d.G), DQ=res(L,d.D), GS=GQ.multiply(S);
        int[] e1=signs(S,DQ,GQ,I2), e2=signs(GS,DQ,GQ,I2);
        int f0=0; for(RationalMatrix a:d.col) for(RationalMatrix b:d.col) { RationalMatrix aq=res(L,a), bo=S.multiply(res(L,b)).multiply(S); if(!commutes(aq,bo)) f0++; }
        int ko=-1; for(int k=0;k<8;k+=2) if(e1[0]==NumberFieldSpectralSigns.EPS[k]&&e1[1]==NumberFieldSpectralSigns.EPS_D[k]&&e1[2]==NumberFieldSpectralSigns.EPS_G[k]) ko=k;
        Rational[] r1=row(R(e1[0]),R(e1[1]),R(e1[2]),R(e2[0]),R(e2[1]),R(e2[2]),R(f0),R(ko));
        int[] ev=obstruction(d,true), od=obstruction(d,false);
        boolean thE=ev[1]<8&&d.Ps.rank()<d.Pt.rank(), thO=od[1]<8&&d.Ps.rank()<d.Pt.rank();
        Rational[] r2=row(R(ev[0]),R(ev[1]),R(d.Pt.rank()),R(d.Ps.rank()),fl(thE),R(od[0]),R(od[1]),fl(thO));
        List<RationalMatrix> none=Collections.emptyList(), Jl=Collections.singletonList(d.J);
        int onT=Session58P1Integration.operatorSpace(d,d.col,Jl,false,d.Pt).size(), onS=Session58P1Integration.operatorSpace(d,d.col,Jl,false,d.Ps).size();
        List<RationalMatrix> c16=CDTChiralCompletion.sub16(d.f.col); List<NumberFieldMatrix> A=new ArrayList<>(); for(RationalMatrix x:c16) A.add(NumberFieldMatrix.of(L,x));
        int semi=NumberFieldMatrix.semilinearIntertwinerDimension(A,A,sg);
        Rational[] r3=row(R(onT),R(onS),fl(onT==0),fl(semi>0),R(semi));
        return rows(Arrays.asList(r0,r1,r2,r3));
    }
    /** Copies of the KO sign tables of NumberFieldSpectralCertificate (Connes' convention). */
    static final class NumberFieldSpectralSigns { static final int[] EPS=mathematics.analytic.NumberFieldSpectralCertificate.EPS, EPS_D=mathematics.analytic.NumberFieldSpectralCertificate.EPS_D, EPS_G=mathematics.analytic.NumberFieldSpectralCertificate.EPS_G; }
    static int[] signs(RationalMatrix J,RationalMatrix D,RationalMatrix G,RationalMatrix I) {
        RationalMatrix J2=J.multiply(J); int e=J2.equals(I)?1:(J2.add(I).isZero()?-1:0);
        int ed=J.multiply(D).equals(D.multiply(J))?1:(J.multiply(D).add(D.multiply(J)).isZero()?-1:0);
        int eg=J.multiply(G).equals(G.multiply(J))?1:(J.multiply(G).add(G.multiply(J)).isZero()?-1:0);
        return new int[]{e,ed,eg};
    }
    static RationalMatrix kron(RationalMatrix a,RationalMatrix b) { int ar=a.rows(),ac=a.columns(),br=b.rows(),bc=b.columns(); Rational[][] o=new Rational[ar*br][ac*bc];
        for(int i=0;i<ar;i++) for(int j=0;j<ac;j++) for(int p=0;p<br;p++) for(int q=0;q<bc;q++) o[i*br+p][j*bc+q]=a.get(i,j).multiply(b.get(p,q)); return new RationalMatrix(o); }
    /** [dim Comm(colour, (Gamma), D0), max dimension of a Q-simple ideal of the Lie algebra P_t Comm P_t]. */
    static int[] obstruction(Data d,boolean withGamma) {
        List<RationalMatrix> c=DAOCommutantDerivation.commutantSkew52(withGamma?L(d.col,d.G,d.D):L(d.col,d.D),null,d.n), pc=new ArrayList<>();
        for(RationalMatrix x:c) { RationalMatrix y=d.Pt.multiply(x).multiply(d.Pt); if(!y.isZero()&&span(L(pc,y))>pc.size()) pc.add(y); }
        int max=0; if(!pc.isEmpty()) for(MatrixLieAlgebra.SimpleIdeal s:MatrixLieAlgebra.closure("tc",pc,null).simpleIdeals()) max=Math.max(max,s.dimension());
        return new int[]{c.size(),max};
    }

    // ================================================================================================ T1430: native square root
    /**
     * T1430. Native square root of -gamma. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [face, gamma_sigma, dim A = Comm(C, J, Gamma, D0), dim B = Comm(C, J, Gamma, D0, weak), dim centre B, flag(B commutative), flag(B = span{P_s, P_t, J P_s, J P_t} = K (+) K),
     *     flag(sqrt(-gamma) not in K = Q(sqrt gamma): class(-gamma) not in {1, class(gamma)})]
     * 1: [flag(I = W_2 + D0 W_2 D0 has I^2 = -1), flag(K = I J has K^2 = -gamma 1), flag(K h-symmetric), flag(K commutes with the weak), flag(I commutes with S),
     *     flag(scoped NO_GO: no weak-compatible native root), dim Comm(C, J, Gamma, weak), dim of its centre]
     * </pre>
     */
    public static RationalMatrix nativeSquareRoot59(Rational[] in) { return memo("nativeSquareRoot59",in,()->nativeSquareRoot59Impl(in)); }
    static RationalMatrix nativeSquareRoot59Impl(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); Rational gam=Session57P1Derivation.ratio(d.J.multiply(d.J).multiply(d.Ps),d.Ps);
        List<RationalMatrix> W=d.W; List<RationalMatrix> A=DAOCommutantDerivation.commutantSkew52(L(d.col,d.J,d.G,d.D),null,d.n);
        List<RationalMatrix> B=DAOCommutantDerivation.commutantSkew52(L(L(d.col,d.J,d.G,d.D),W.toArray(new RationalMatrix[0])),null,d.n);
        int zB=SparseOperatorAlgebra.centre(Session57P1Derivation.toOps(B),false).size(); boolean comm=true; for(RationalMatrix x:B) for(RationalMatrix y:B) comm&=commutes(x,y);
        List<RationalMatrix> kk=Arrays.asList(d.Ps,d.Pt,d.J.multiply(d.Ps),d.J.multiply(d.Pt)); boolean isKK=B.size()==4&&span(kk)==4&&span(L(kk,B.toArray(new RationalMatrix[0])))==4;
        Rational gt=Session57P1Derivation.ratio(d.J.multiply(d.J).multiply(d.Pt),d.Pt);
        boolean noRoot=gam!=null&&gt!=null&&noSqrtMinus(gam)&&noSqrtMinus(gt);
        RationalMatrix I=Session57P1Derivation.sym(W.get(1),d.D), K=I.multiply(d.J); RationalMatrix K2=K.multiply(K); Rational k2=scalar(K2);
        boolean i2=I.multiply(I).add(d.I).isZero(), kRoot=k2!=null&&gam!=null&&k2.equals(gam.negate())&&(gt==null||gt.equals(gam)), kSym=K.transpose().multiply(d.h).equals(d.h.multiply(K)), kW=true; for(RationalMatrix w:W) kW&=commutes(K,w);
        List<RationalMatrix> B2=DAOCommutantDerivation.commutantSkew52(L(L(d.col,d.J,d.G),W.toArray(new RationalMatrix[0])),null,d.n);
        int zB2=SparseOperatorAlgebra.centre(Session57P1Derivation.toOps(B2),false).size();
        return rows(Arrays.asList(row(in[0],gam,R(A.size()),R(B.size()),R(zB),fl(comm),fl(isKK),fl(noRoot)),
            row(fl(i2),fl(kRoot),fl(kSym),fl(kW),fl(commutes(I,d.S)),fl(isKK&&comm&&noRoot),R(B2.size()),R(zB2))));
    }
    /** sqrt(-g) not in Q(sqrt g): -g is neither a rational square nor g times a rational square. */
    static boolean noSqrtMinus(Rational g) { Rational c=cls(g.negate()); return !c.equals(ONE)&&!c.equals(cls(g)); }

    // ================================================================================================ T1431 / T1432: hypercharge ray
    /**
     * T1431 / T1432. Native automorphism exchanging the two right-neutral rays. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [flag(S^2 = 1), flag(S commutes with colour), with J, with Gamma, with D0, flag(S^T h S = h), flag(S preserves span(weak)), flag(S BL S = BL)]
     * 1: [flag(S T3R S = -T3R), flag(S is an automorphism of the full native datum), flag(theorem: no Aut-equivariant ray selector),
     *     Tr (D0 + T3R + BL)^2 - Tr (D0 - T3R + BL)^2, the same for the 4th power, for the 6th power, flag(all three equal), 0]
     * </pre>
     */
    public static RationalMatrix hyperchargeAutomorphism59(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); RationalMatrix S=d.S, Si=S.inverse(), BL=bl(d);
        boolean s2=S.multiply(S).equals(d.I), sc=true; for(RationalMatrix c:d.col) sc&=commutes(S,c);
        boolean sj=commutes(S,d.J), sg=commutes(S,d.G), sd=commutes(S,d.D), sh=S.transpose().multiply(d.h).multiply(S).equals(d.h);
        List<RationalMatrix> img=new ArrayList<>(); for(RationalMatrix w:d.W) img.add(S.multiply(w).multiply(Si)); boolean sw=span(L(d.W,img.toArray(new RationalMatrix[0])))==span(d.W);
        boolean sb=S.multiply(BL).multiply(Si).equals(BL), st=S.multiply(d.T3R).multiply(Si).add(d.T3R).isZero();
        boolean aut=s2&&sc&&sj&&sg&&sd&&sh&&sw&&sb; boolean theorem=aut&&st;
        RationalMatrix Dp=d.D.add(d.T3R).add(BL), Dm=d.D.subtract(d.T3R).add(BL); Rational[] diff=new Rational[3]; RationalMatrix p=d.I, q=d.I; boolean eq=true;
        for(int k=1;k<=6;k++) { p=p.multiply(Dp); q=q.multiply(Dm); if(k%2==0) { diff[k/2-1]=p.trace().subtract(q.trace()); eq&=diff[k/2-1].signum()==0; } }
        return rows(Arrays.asList(row(fl(s2),fl(sc),fl(sj),fl(sg),fl(sd),fl(sh),fl(sw),fl(sb)),row(fl(st),fl(aut),fl(theorem),diff[0],diff[1],diff[2],fl(eq))));
    }

    // ================================================================================================ T1433: B-L / Majorana
    /**
     * T1433. Native selection of a Majorana-type (B-L-breaking) operator. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim M (h-self-adjoint, commuting with colour and weak, J-anticommuting), dim of M commuting with BL, flag([BL, D0] = 0), flag([BL, Gamma] = 0), flag(BL h-skew),
     *     c with ad(BL)^2 m = c m on the singlet-supported part (B-L charge^2), flag(every Majorana-type operator carries nonzero B-L charge),
     *     flag(scoped NO_GO: selection by native invariance impossible: an exp(t BL)-invariant native datum contains no element of M)]
     * </pre>
     */
    public static RationalMatrix majoranaSelection59(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); RationalMatrix BL=bl(d); List<RationalMatrix> cw=L(d.col,d.W.toArray(new RationalMatrix[0]));
        List<RationalMatrix> M=Session58P1Integration.operatorSpace(d,cw,Collections.singletonList(d.J),true,null), MB=Session58P1Integration.operatorSpace(d,L(cw,BL),Collections.singletonList(d.J),true,null);
        boolean bd=commutes(BL,d.D), bg=commutes(BL,d.G), bs=BL.transpose().multiply(d.h).add(d.h.multiply(BL)).isZero();
        Rational c=null; boolean charged=!M.isEmpty(); for(RationalMatrix m:M) { RationalMatrix a=Session57P1Derivation.br(BL,Session57P1Derivation.br(BL,m)); Rational r=Session57P1Derivation.ratio(a,m); if(r==null||r.signum()==0) charged=false; else if(c==null) c=r; }
        return rows(Collections.singletonList(row(R(M.size()),R(MB.size()),fl(bd),fl(bg),fl(bs),c==null?ZERO:c,fl(charged),fl(MB.isEmpty()&&bd&&bg&&bs&&!M.isEmpty()))));
    }

    // ================================================================================================ T1434: Higgs fluctuations
    /**
     * T1434. Complete colour/J-compatible Dirac fluctuation space and its gauge invariants. Y = {h-self-adjoint, Gamma-odd, commuting with colour and J}; the
     * 13-dimensional gauge algebra acts by commutators. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [dim F_sa (Session 58 Higgs space), orbit dimension on F_sa at D0, flag(orbit = sphere: every invariant potential on F_sa is radial, all degrees),
     *     dim Y, flag(gauge algebra preserves Y), #independent invariant quadratic forms on Y, generic orbit dimension on Y, flag(non-radial invariants exist on Y)]
     * </pre>
     */
    public static RationalMatrix higgsFluctuation59(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); RationalMatrix h58=Session58P1Integration.higgsOrbitInvariants58(in);
        int dimF=h58.get(0,0).numerator().intValueExact(), orb=h58.get(1,6).numerator().intValueExact();
        List<RationalMatrix> Y=Session58P1Integration.operatorSpace(d,L(d.col,d.J),Collections.singletonList(d.G),true,null); int dy=Y.size();
        List<RationalMatrix> gens=Session58P1Integration.gaugeGenerators(d,0); boolean pres=true; List<RationalMatrix> acts=new ArrayList<>();
        Echelon ye=new Echelon(d.n*d.n); for(RationalMatrix y:Y) ye.add(Echelon.flatten(y));
        for(RationalMatrix X:gens) { Rational[][] a=new Rational[dy][dy]; for(int j=0;j<dy;j++) { Rational[] co=ye.coordinates(Echelon.flatten(Session57P1Derivation.br(X,Y.get(j)))); if(co==null) { pres=false; co=new Rational[dy]; Arrays.fill(co,ZERO); } for(int i=0;i<dy;i++) a[i][j]=co[i]; } acts.add(new RationalMatrix(a)); }
        List<RationalMatrix> nz=new ArrayList<>(); for(RationalMatrix a:acts) if(!a.isZero()) nz.add(a);
        int inv=nz.isEmpty()?dy*(dy+1)/2:MatrixLieAlgebra.closure("g|Y",nz,null).invariantBilinearForms(true).size();
        Rational[] y0=new Rational[dy]; for(int i=0;i<dy;i++) y0[i]=R(1+(i*i+3*i)%7);
        Rational[][] t=new Rational[acts.size()][dy]; for(int a=0;a<acts.size();a++) t[a]=Echelon.apply(acts.get(a),y0); int orbY=new RationalMatrix(t).rank();
        return rows(Collections.singletonList(row(R(dimF),R(orb),fl(orb==dimF-1),R(dy),fl(pres),R(inv),R(orbY),fl(inv>1))));
    }

    // ================================================================================================ T1435-T1437: RVM-KK, hypersphere, compactified chirality
    /**
     * T1435-T1437. Exact compactification data for M4 x S^n (round, radius r, R = 1 units r^2 explicit) and the monopole-twisted S^2. Input [n, q, kmax]
     * (1 <= n <= 9, q integer flux, 0 <= kmax <= 6). Rows (8 columns):
     * <pre>
     * 0: [n, D = 4 + n, internal scalar curvature r^2 R_int = n (n - 1), Lambda_4 r^2 = n - 1 (Einstein product, pure vacuum term), Lambda_D r^2 = (D - 2)(n - 1) / 2,
     *     flag(flat 4D factor requires n = 1 or a non-vacuum source (flux)), Lichnerowicz bound r^2 lambda^2 >= n (n - 1) / 4, flag(no harmonic spinors on S^n)]
     * 1: [untwisted chiral index on S^n (0), index of the S^2 Dirac operator twisted by O(q) (Riemann-Roch: h^0(O(q - 1)) - h^1(O(q - 1)) = q), 4D chiral zero modes |q|,
     *     flag(q is supplied, not native), smallest |eigenvalue| r lambda_0 = n / 2, its multiplicity 2^[n/2], 0, 0]
     * 2..: per level k: [k, r lambda_k = n/2 + k, multiplicity of +lambda_k = 2^[n/2] C(k + n - 1, k), cumulative count, 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix compactifiedChirality59(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [n, q, kmax]"); int n=CDTGluedCarrier.intOf(in[0]), kmax=CDTGluedCarrier.intOf(in[2]); BigInteger q=in[1].numerator();
        if(!in[1].denominator().equals(BigInteger.ONE)||n<1||n>9||kmax<0||kmax>6) throw MathFailure.invalid("1 <= n <= 9, integer q, 0 <= kmax <= 6");
        int D=4+n; Rational l0=Rational.of(n,2), bound=Rational.of((long)n*(n-1),4); boolean noHarm=l0.multiply(l0).compareTo(bound)>=0&&l0.signum()>0;
        long spin=1L<<(n/2); Rational qq=new Rational(q,BigInteger.ONE);
        // Riemann-Roch on P^1 for O(m), m = q - 1: h^0 - h^1 = m + 1
        Rational idx=qq;
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(n),R(D),R((long)n*(n-1)),R(n-1),Rational.of((long)(D-2)*(n-1),2),fl(n!=1),bound,fl(noHarm)));
        out.add(row(ZERO,idx,abs(qq),ONE,l0,R(spin)));
        long cum=0; for(int k=0;k<=kmax;k++) { long mult=spin*binom(k+n-1,k); cum+=mult; out.add(row(R(k),l0.add(R(k)),R(mult),R(cum))); }
        return rows(out);
    }
    static long binom(int a,int b) { long r=1; for(int i=1;i<=b;i++) r=r*(a-b+i)/i; return r; }

    // ================================================================================================ T1438 / T1447: order three, crystallographic
    /**
     * T1438 / T1447. Native order-three element and its lattice/crystallographic content. Input [face, alpha]. Rows (8 columns):
     * <pre>
     * 0: [face, gamma_sigma, square class of gamma, flag(native omega = (-1 + x)/2 with x in Q[J], x^2 = -3 exists), flag(omega^3 = 1, omega != 1),
     *     flag(omega commutes with colour, weak, Gamma, D0), equivariant index tr(omega | ker D+) - tr(omega | ker D-) (D0 invertible: 0), flag(omega acts by one character: not a generation symmetry)]
     * 1: [|p(1)| for the minimal polynomial p of the native torsion element (omega: 3; otherwise -1: 2), fixed points of the induced lattice rotation on T^2 = Z^2 (x) R / Z^2 (det(1 - C_p) on the
     *     rank-2 lattice), det of the A2 Gram (Cartan) matrix, flag(fixed points = det A2 Cartan = |Z(SU(3))|), A2 Weyl group order, flag(compactification on T^2_omega is supplied: CONDITIONAL), 0, 0]
     * </pre>
     */
    public static RationalMatrix nativeOrderThree59(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]"); Rational gam=Session57P1Derivation.ratio(d.J.multiply(d.J).multiply(d.Ps),d.Ps), gt=Session57P1Derivation.ratio(d.J.multiply(d.J).multiply(d.Pt),d.Pt);
        // x = t J with x^2 = t^2 gamma = -3 on both isotypes
        Rational t2s=R(-3).divide(gam), t2t=gt==null?null:R(-3).divide(gt); Rational ts=ExactScalarExtension.rationalSqrt(t2s), tt=t2t==null?null:ExactScalarExtension.rationalSqrt(t2t);
        boolean exists=ts!=null&&tt!=null; boolean cube=false, central=false; Rational fixed;
        if(exists) { RationalMatrix x=d.J.multiply(d.Ps).scale(ts).add(d.J.multiply(d.Pt).scale(tt)), w=x.subtract(d.I).scale(Rational.of(1,2));
            cube=w.multiply(w).multiply(w).equals(d.I)&&!w.equals(d.I); central=commutes(w,d.G)&&commutes(w,d.D); for(RationalMatrix c:L(d.col,d.W.toArray(new RationalMatrix[0]))) central&=commutes(w,c); }
        RationalMatrix C=exists?new RationalMatrix(new Rational[][]{{ZERO,R(-1)},{ONE,R(-1)}}):new RationalMatrix(new Rational[][]{{R(-1),ZERO},{ZERO,R(-1)}});
        fixed=RationalMatrix.identity(2).subtract(C).determinant();
        RootSystem a2=new RootSystem("A",2); Rational cart=a2.gramMatrix().determinant(); BigInteger weyl=a2.weylGroupOrder();
        Rational p1=exists?R(3):R(2);
        boolean invertible=d.D.determinant().signum()!=0;
        return rows(Arrays.asList(row(in[0],gam,cls(gam),fl(exists),fl(cube),fl(central),invertible?ZERO:R(-1),fl(exists&&central)),
            row(p1,fixed,cart,fl(exists&&fixed.equals(cart)),new Rational(weyl,BigInteger.ONE),ONE)));
    }

    // ================================================================================================ T1439: BV / Chevalley-Eilenberg all degrees
    /**
     * T1439. All-degree Lie algebra cohomology of the actual P1 gauge algebra (the ghost-polynomial factor of the local BV cohomology). Input [face, alpha, sub]
     * (sub as in Session58P1Integration.gaugeGenerators). Rows (8 columns):
     * <pre>
     * 0: [dim g, dim centre, #Q-simple ideals, sum of their dimensions, flag(CE Betti numbers equal the Hopf-Koszul prediction prod (1 + t^(2m-1)) (1 + t)^c in ALL degrees), total Betti sum,
     *     2^(rank + c) (predicted total), #CE square-zero defects]
     * 1..2: Betti numbers b_0 .. b_15 (8 per row)
     * </pre>
     */
    public static RationalMatrix bvAllDegree59(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face, alpha, subalgebra]"); Data d=Session57P1Derivation.data(in[0],in[1]); int sub=CDTGluedCarrier.intOf(in[2]);
        MatrixLieAlgebra g=MatrixLieAlgebra.closure("g",Session58P1Integration.gaugeGenerators(d,sub),d.h); int dg=g.dimension();
        List<MatrixLieAlgebra.SimpleIdeal> ideals=g.derivedAlgebra().isEmpty()?Collections.emptyList():g.simpleIdeals(); int sum=0; for(MatrixLieAlgebra.SimpleIdeal s:ideals) sum+=s.dimension();
        int c=dg-sum; long[] pred=new long[dg+1]; pred[0]=1; int rank=c;
        for(int i=0;i<c;i++) pred=mulOnePlus(pred,1);
        for(MatrixLieAlgebra.SimpleIdeal s:ideals) { int[] deg=primitiveDegrees(s.dimension()); if(deg==null) throw MathFailure.undefined("Unclassified simple ideal of dimension "+s.dimension()); for(int e:deg) { pred=mulOnePlus(pred,e); rank++; } }
        ExactGradedComplex ce=ExactGradedComplex.chevalleyEilenberg(g.structureConstants(),dg); long[] b=new long[dg+1]; for(int[] r:ce.cohomology()) if(r[0]<=dg) b[r[0]]=r[5];
        boolean match=true; long tot=0; for(int i=0;i<=dg;i++) { match&=b[i]==pred[i]; tot+=b[i]; }
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(dg),R(c),R(ideals.size()),R(sum),fl(match),R(tot),R(1L<<rank),R(ce.squareDefects())));
        Rational[] r1=new Rational[8], r2=new Rational[8]; for(int i=0;i<8;i++) { r1[i]=i<=dg?R(b[i]):ZERO; r2[i]=i+8<=dg?R(b[i+8]):ZERO; } out.add(r1); out.add(r2);
        return rows(out);
    }
    static long[] mulOnePlus(long[] p,int e) { long[] o=p.clone(); for(int i=p.length-1;i>=e;i--) o[i]+=p[i-e]; return o; }
    /** Primitive degrees 2 m_i - 1 of the compact simple algebras by dimension (su(2): 3; su(3): 3, 5; so(5): 3, 7; g2: 3, 11; su(4): 3, 5, 7). */
    static int[] primitiveDegrees(int dim) { switch(dim) { case 3: return new int[]{3}; case 8: return new int[]{3,5}; case 10: return new int[]{3,7}; case 14: return new int[]{3,11}; case 15: return new int[]{3,5,7}; default: return null; } }

    // ================================================================================================ T1441-T1446: six independent paths
    /**
     * T1441-T1446. Six-path comparison from native computations only (no transfer). Input [face, alpha] (the CDT carrier used for P1/P4). Rows per path P1..P6 (8 columns):
     * [path, causal-side centre dimension, square class of -z^2 for a central complex structure z of the causal side (0: none), algebra-side carrier dimension over Q,
     * the same class for the algebra side, flag(causal -> algebra map implemented as a derived map), bridge status (0 derived, 1 conditional, 2 supplied, 4 blocked),
     * degree of the scalar extension a centre-compatible bridge needs (1 none, 2 quadratic)].
     * Causal sides: CDT = Comm(C, J, Gamma, D0, weak) on the CDT carrier (centre K (+) K); CST = incidence algebra of the causal diamond of radius 2 (centre computed);
     * CFS = real algebra generated by the realified operators of a three-point Pauli CFS (centre computed). Algebra sides: DA/O = Dixon model (J_D central, J_D^2 = -1);
     * Two-Tier = (C (x) H (x) O) x Z2 with the complex unit tested for centrality on all basis products and associators.
     */
    public static RationalMatrix independentPaths59(Rational[] in) {
        Data d=data(in,2,"Supply [face, alpha]");
        List<RationalMatrix> B=DAOCommutantDerivation.commutantSkew52(L(L(d.col,d.J,d.G,d.D),d.W.toArray(new RationalMatrix[0])),null,d.n);
        int zCDT=SparseOperatorAlgebra.centre(Session57P1Derivation.toOps(B),false).size(); Rational gam=Session57P1Derivation.ratio(d.J.multiply(d.J).multiply(d.Ps),d.Ps);
        boolean jCentral=true; for(RationalMatrix x:B) jCentral&=commutes(d.J,x); Rational kCDT=jCentral&&scalar(d.J.multiply(d.J))!=null?cls(gam.negate()):ZERO;
        FiniteCausalSet cs=FiniteCausalSet.causalDiamond(2); List<RationalMatrix> zc=centreOf(incidenceBasis(cs)); Rational kCST=centralComplexClass(zc);
        List<RationalMatrix> zf=centreOf(cfsRealAlgebra()); Rational kCFS=centralComplexClass(zf);
        RationalMatrix JD=DAOCommutantDerivation.model().complexStructure(); boolean iDAO=JD.multiply(JD).add(RationalMatrix.identity(JD.rows())).isZero(); for(RationalMatrix c:RestrictedColorStabilizer.model().generators()) iDAO&=commutes(JD,c);
        Rational kDAO=iDAO?ONE:ZERO, kTT=twoTierComplexUnitCentral()?ONE:ZERO;
        boolean cstMap=!new CSTToDAO_Coupling(Collections.singletonList(RationalMatrix.identity(1))).constructMap().isEmpty();
        boolean cfsMap=!new CFSToDAO_Coupling(Collections.singletonList(RationalMatrix.identity(1))).constructMap().isEmpty();
        int ttDim=mathematics.numbers.TwoTierAlgebra.DIMENSION;
        List<Rational[]> out=new ArrayList<>();
        out.add(row(ONE,R(zCDT),kCDT,R(32),kDAO,ONE,ONE,ext(kCDT,kDAO)));               // P1: psi and the bridge derived over the adjoined L (colour-identification-59)
        out.add(row(R(2),R(zc.size()),kCST,R(16),kDAO,fl(cstMap),R(4),ext(kCST,kDAO)));   // P2: CSTToDAO_Coupling.constructMap is empty: blocked
        out.add(row(R(3),R(zf.size()),kCFS,R(16),kDAO,fl(cfsMap),R(4),ext(kCFS,kDAO)));   // P3: CFSToDAO_Coupling.constructMap is empty: blocked
        out.add(row(R(4),R(zCDT),kCDT,R(ttDim),kTT,ZERO,R(4),ext(kCDT,kTT)));           // P4: no CDT -> Two-Tier carrier map derived
        out.add(row(R(5),R(zc.size()),kCST,R(ttDim),kTT,ZERO,R(2),ext(kCST,kTT)));        // P5: CSTTwoTierConstruction is a supplied encoding
        out.add(row(R(6),R(zf.size()),kCFS,R(ttDim),kTT,ZERO,R(4),ext(kCFS,kTT)));         // P6: CFSToTwoTierOperatorMap: boundary map not constructed
        return rows(out);
    }
    /** Degree of the scalar extension a centre-compatible map needs: 1 if both sides carry central complex structures of the same square class, else 2. */
    static Rational ext(Rational a,Rational b) { return a.signum()!=0&&a.equals(b)?ONE:R(2); }
    /** Square class of -z^2 for a trace-centred non-scalar central element z with z^2 a negative scalar (0 if the centre has no complex structure up to scale). */
    static Rational centralComplexClass(List<RationalMatrix> z) {
        if(z.isEmpty()) return ZERO; int n=z.get(0).rows(); RationalMatrix I=RationalMatrix.identity(n);
        for(RationalMatrix x:z) { if(Session57P1Derivation.ratio(x,I)!=null) continue; RationalMatrix y=x.subtract(I.scale(x.trace().divide(R(n)))); Rational r=Session57P1Derivation.ratio(y.multiply(y),I); if(r!=null&&r.signum()<0) return cls(r.negate()); }
        return ZERO; }
    /** Incidence algebra basis e_xy (x <= y) of a finite causal set, as n x n rational matrices. */
    static List<RationalMatrix> incidenceBasis(FiniteCausalSet c) { int n=c.size(); List<RationalMatrix> out=new ArrayList<>();
        for(int x=0;x<n;x++) for(int y=0;y<n;y++) if(x==y||c.precedes(x,y)) { Rational[][] a=new Rational[n][n]; for(Rational[] r:a) Arrays.fill(r,ZERO); a[x][y]=ONE; out.add(new RationalMatrix(a)); }
        return out; }
    /** Centre of the algebra spanned by the (closed) basis: z = sum c_i b_i with [z, b_j] = 0. */
    static List<RationalMatrix> centreOf(List<RationalMatrix> basis) { int k=basis.size(), n=basis.get(0).rows(); SparseRationalSystem s=new SparseRationalSystem(k);
        for(RationalMatrix y:basis) { List<RationalMatrix> br=new ArrayList<>(); for(RationalMatrix x:basis) br.add(Session57P1Derivation.br(x,y)); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>(); for(int a=0;a<k;a++) if(br.get(a).get(i,j).signum()!=0) eq.put(a,br.get(a).get(i,j)); if(!eq.isEmpty()) s.add(eq); } }
        List<RationalMatrix> out=new ArrayList<>(); for(RationalVector v:s.nullspace()) { RationalMatrix z=new RationalMatrix(zeros(n)); for(int a=0;a<k;a++) if(v.get(a).signum()!=0) z=z.add(basis.get(a).scale(v.get(a))); out.add(z); } return out; }
    static Rational[][] zeros(int n) { Rational[][] a=new Rational[n][n]; for(Rational[] r:a) Arrays.fill(r,ZERO); return a; }
    /** Real Q-algebra generated by the realified operators of the Pauli CFS with points x = 1 + sigma_x, 1 + sigma_y, 1 + sigma_z (weights 1). */
    static List<RationalMatrix> cfsRealAlgebra() {
        Rational[][] tab={{ONE,ONE,ONE,ZERO,ZERO},{ONE,ONE,ZERO,ONE,ZERO},{ONE,ONE,ZERO,ZERO,ONE}};
        mathematics.numbers.FiniteCausalFermionSystem f=mathematics.numbers.FiniteCausalFermionSystem.fromPauliTable(new RationalMatrix(tab));
        List<RationalMatrix> gens=new ArrayList<>(); for(int i=0;i<3;i++) gens.add(realify(f.hermitianOperator(i)));
        Echelon e=new Echelon(16); List<RationalMatrix> out=new ArrayList<>(); RationalMatrix id=RationalMatrix.identity(4); e.add(Echelon.flatten(id)); out.add(id);
        for(int i=0;i<out.size();i++) for(RationalMatrix x:gens) { RationalMatrix y=x.multiply(out.get(i)); if(e.add(Echelon.flatten(y))) out.add(y); }
        return out;
    }
    static RationalMatrix realify(mathematics.linear.ComplexRationalMatrix z) { int n=z.rows(); Rational[][] a=new Rational[2*n][2*n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational re=z.get(i,j).real, im=z.get(i,j).imaginary; a[2*i][2*j]=re; a[2*i][2*j+1]=im.negate(); a[2*i+1][2*j]=im; a[2*i+1][2*j+1]=re; } return new RationalMatrix(a); }
    /** The complex unit i of C (x) H (x) O commutes and associates with every basis element of the Two-Tier algebra and squares to -1. */
    static boolean twoTierComplexUnitCentral() {
        mathematics.numbers.RationalDixonZ2 i=mathematics.numbers.RationalDixonZ2.scalar(new mathematics.numbers.RationalComplex(ZERO,ONE));
        mathematics.numbers.RationalDixonZ2 one=mathematics.numbers.RationalDixonZ2.ONE; if(!mathematics.numbers.TwoTierAlgebra.multiply(i,i).equals(one.scale(R(-1)))) return false;
        List<mathematics.numbers.RationalDixonZ2> B=mathematics.numbers.TwoTierAlgebra.basisElements();
        for(mathematics.numbers.RationalDixonZ2 x:B) { if(!mathematics.numbers.TwoTierAlgebra.commutator(i,x).isZero()) return false; }
        for(mathematics.numbers.RationalDixonZ2 x:B) for(mathematics.numbers.RationalDixonZ2 y:B) { if(!mathematics.numbers.TwoTierAlgebra.associator(i,x,y).isZero()) return false; }
        return true;
    }

    // ================================================================================================ T1422 / T1440: graph
    static final String[] P1_NODES_59; static final int[][] P1_EDGES_59;
    static {
        String[] base=Session58P1Integration.P1_NODES_58;
        String[] add={"Galois restriction / semilinear real-structure theorem (T1424-T1426)","order-zero obstruction on the undoubled carrier (T1426)","native square-root search (T1430)",
            "S-automorphism ray theorem (T1431/T1432)","compactified 4D chirality: required twist (T1437)","RVM-KK / hypersphere product identities (T1435/T1436)"};
        String[] a=Arrays.copyOf(base,base.length+add.length); System.arraycopy(add,0,a,base.length,add.length); P1_NODES_59=a;
        int b=base.length; List<int[]> e=new ArrayList<>(Arrays.asList(Session58P1Integration.P1_EDGES_58));
        int[][] more={{37,38},{37,b},{b,b+1},{b+1,7},{30,b+2},{b+2,37},{31,b+3},{b+3,35},{8,b+4},{b+4,10},{b+5,20}};
        e.addAll(Arrays.asList(more)); P1_EDGES_59=e.toArray(new int[0][]);
    }
    public static List<String> p1NodeNames59() { return Collections.unmodifiableList(Arrays.asList(P1_NODES_59)); }
    /**
     * T1422 / T1440. The Session 58 graph (45 nodes) extended by six Session 59 nodes (45-50) and 11 edges (including 37 -> 38: psi is now derived over the adjoined L).
     * Statuses of the new nodes, of node 38 (psi) and node 2 (bridge) are recomputed from the Session 59 operations; all other statuses are those of
     * p1-derivation-graph-58 (recomputed by calling it). Codes 0 derived, 1 conditional, 2 supplied, 3 no-go (scoped), 4 blocked/open; conjunctive semantics.
     * Input [face, alpha]. Same row layout as p1-derivation-graph-57; one extra final row [#nodes depending on node 37 (L), #nodes depending on node 38 (psi),
     * #non-derived ancestors of the sink not descending from 37, #descendants of 37 that are derived, 0, 0, 0, 0].
     */
    public static RationalMatrix p1DerivationGraph59(Rational[] in) { return memo("p1DerivationGraph59",in,()->p1DerivationGraph59Impl(in)); }
    static RationalMatrix p1DerivationGraph59Impl(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face, alpha]");
        RationalMatrix g58=Session58P1Integration.p1DerivationGraph58(in), ci=colourIdentification59(in), rs=semilinearRealStructure59(in), sq=nativeSquareRoot59(in), hy=hyperchargeAutomorphism59(in);
        RationalMatrix cc=compactifiedChirality59(new Rational[]{R(2),ZERO,R(2)});
        int N=P1_NODES_59.length, b=Session58P1Integration.P1_NODES_58.length, sink=21; int[] st=new int[N];
        for(int v=0;v<b;v++) st[v]=g58.get(2+v,1).numerator().intValueExact();
        boolean psi=ci.get(3,3).equals(ONE); st[38]=psi?0:2; st[2]=psi?0:st[2];     // bridge and psi derived over L; L itself (node 37) stays adjoined (status 2)
        st[b]=rs.get(0,2).equals(ONE)&&rs.get(0,3).equals(ONE)&&rs.get(0,5).equals(ONE)?0:4;   // Galois-doubling theorem (exact)
        st[b+1]=rs.get(2,4).equals(ONE)&&rs.get(2,7).equals(ONE)?3:4;                         // order-zero NO_GO on the undoubled carrier
        st[b+2]=sq.get(1,5).equals(ONE)?3:4;
        st[b+3]=hy.get(1,2).equals(ONE)?3:4;
        st[b+4]=cc.get(1,0).signum()==0?4:1;                                                   // untwisted index 0: a supplied twist is required
        st[b+5]=1;                                                                             // exact identities, conditional on the product ansatz
        RationalMatrix g=Session57P1Derivation.analyseGraph(P1_EDGES_59,st,sink);
        boolean[] dl=descendants(P1_EDGES_59,N,37), dp=descendants(P1_EDGES_59,N,38); boolean[] anc=ancestors(P1_EDGES_59,N,sink);
        int nl=0,np=0,indep=0,dlDer=0; for(int v=0;v<N;v++) { if(dl[v]) nl++; if(dp[v]) np++; if(anc[v]&&st[v]!=0&&!dl[v]&&v!=37) indep++; if(dl[v]&&st[v]==0) dlDer++; }
        List<Rational[]> out=new ArrayList<>(); for(int i=0;i<g.rows();i++) { Rational[] r=new Rational[8]; for(int j=0;j<8;j++) r[j]=g.get(i,j); out.add(r); }
        out.add(row(R(nl),R(np),R(indep),R(dlDer)));
        return rows(out);
    }
    static boolean[] descendants(int[][] edges,int N,int s) { boolean[] seen=new boolean[N]; Deque<Integer> q=new ArrayDeque<>(); q.add(s); while(!q.isEmpty()) { int x=q.poll(); for(int[] e:edges) if(e[0]==x&&!seen[e[1]]) { seen[e[1]]=true; q.add(e[1]); } } return seen; }
    static boolean[] ancestors(int[][] edges,int N,int s) { boolean[] seen=new boolean[N]; Deque<Integer> q=new ArrayDeque<>(); q.add(s); while(!q.isEmpty()) { int x=q.poll(); for(int[] e:edges) if(e[1]==x&&!seen[e[0]]) { seen[e[0]]=true; q.add(e[0]); } } return seen; }
}
