package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.ComplexRationalMatrix;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * A finite causal fermion system in the sense of Finster, restricted to the exactly
 * computable case of 2x2 rational-Hermitian operators with spin dimension n = 1.
 * The original real-symmetric API remains an explicit subdomain.
 *
 * <p>Definition used (Finster): a causal fermion system is a triple (H, F, rho) where F
 * consists of self-adjoint finite-rank operators with at most n positive and n negative
 * eigenvalues, rho is a positive measure, and the causal Lagrangian is</p>
 * <pre>
 *   L(x,y) = |(xy)^2| - (1/(2n)) |xy|^2
 *          = (1/(4n)) sum_{i,j} (|lambda_i| - |lambda_j|)^2,
 * </pre>
 * <p>with lambda_i the non-trivial eigenvalues of xy, and the causal action is the
 * double integral of L against rho.</p>
 *
 * <p><b>Why 2x2 is enough for exact arithmetic.</b> For 2x2 operators, xy has trace T
 * and determinant D, and its eigenvalues are (T +/- sqrt(T^2-4D))/2. If T^2-4D &lt; 0 the
 * eigenvalues are complex conjugates and have equal modulus; if D &gt;= 0 the two moduli
 * differ by sqrt(T^2-4D); if D &lt; 0 the eigenvalues have opposite signs and the moduli
 * differ by |T|. Therefore, for n = 1,</p>
 * <pre>
 *   L = 0                          if T^2 - 4D &lt; 0,
 *     = (T^2 - 4D)/2               if T^2 - 4D &gt;= 0 and D &gt;= 0,
 *     = T^2/2                      if D &lt; 0.
 * </pre>
 * <p>This is exact rational arithmetic. The causal classification is derived from the
 * same data: spacelike separation is exactly the vanishing of L; timelike separation is
 * L &gt; 0. With 2x2 operators lightlike separation cannot occur, because a complex
 * conjugate pair always has equal modulus. That limitation is recorded rather than
 * hidden.</p>
 */
public final class FiniteCausalFermionSystem implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final FiniteCausalFermionSystem MODEL = example();

    private final int spinDimension;
    private final List<RationalMatrix> operators;
    private final List<Rational> weights;
    private final List<ComplexRationalMatrix> hermitianOperators;

    private FiniteCausalFermionSystem(int spinDimension, List<RationalMatrix> operators,
            List<Rational> weights) {
        this.spinDimension = spinDimension;
        this.operators = Collections.unmodifiableList(operators);
        this.weights = Collections.unmodifiableList(weights);
        List<ComplexRationalMatrix> hs=new ArrayList<>();
        for(RationalMatrix x:operators) hs.add(ComplexRationalMatrix.real(x));
        this.hermitianOperators=Collections.unmodifiableList(hs);
    }

    private FiniteCausalFermionSystem(List<ComplexRationalMatrix> xs,List<Rational> ws) {
        spinDimension=1; operators=null;
        hermitianOperators=Collections.unmodifiableList(new ArrayList<>(xs));
        weights=Collections.unmodifiableList(new ArrayList<>(ws));
    }
    /** Full rational-Hermitian C^2 support, reusing the existing complex matrix type. */
    public static FiniteCausalFermionSystem ofHermitian(List<ComplexRationalMatrix> xs,List<Rational> ws) {
        if(xs==null || ws==null || xs.isEmpty() || xs.size()!=ws.size()) throw new IllegalArgumentException("Nonempty aligned support and weights required");
        Rational volume=Rational.ZERO;
        for(int k=0;k<xs.size();k++) {
            ComplexRationalMatrix x=xs.get(k);
            if(x==null || x.rows()!=2 || x.columns()!=2 || !x.isHermitian() || complexDeterminant(x).signum()>0)
                throw new IllegalArgumentException("Hermitian 2x2 det<=0 operators required");
            if(ws.get(k)==null || ws.get(k).signum()<0) throw new IllegalArgumentException("Nonnegative weights required");
            volume=volume.add(ws.get(k));
        }
        if(volume.signum()<=0) throw new IllegalArgumentException("Positive volume required");
        return new FiniteCausalFermionSystem(xs,ws);
    }
    /** Rows [weight,a,v_x,v_y,v_z], x=a I+v.sigma. */
    public static FiniteCausalFermionSystem fromPauliTable(RationalMatrix table) {
        if(table.columns()!=5) throw mathematics.core.MathFailure.invalid("Rows [weight,a,vx,vy,vz] required");
        List<ComplexRationalMatrix> xs=new ArrayList<>(); List<Rational> ws=new ArrayList<>();
        for(int k=0;k<table.rows();k++) {
            Rational a=table.get(k,1),x=table.get(k,2),y=table.get(k,3),z=table.get(k,4);
            xs.add(new ComplexRationalMatrix(new RationalMatrix(new Rational[][]{{a.add(z),x},{x,a.subtract(z)}}),
                    new RationalMatrix(new Rational[][]{{Rational.ZERO,y.negate()},{y,Rational.ZERO}})));
            ws.add(table.get(k,0));
        }
        return ofHermitian(xs,ws);
    }
    /** Task108/P3: ordered triple closed-chain traces on the ACTUAL CFS support.
     * Rows [i,j,k,Re tr(x_i x_j x_k),Im tr(x_i x_j x_k)], lexicographic order.
     * Simultaneous-unitary invariant, with imaginary part reversed by complex
     * conjugation. The scalar weight Hessian can lose this information. This is
     * not a spacetime chirality, a causal spin connection or a selected Dixon J. */
    public RationalMatrix hermitianTripleTraceTable() {
        int n=size(); Rational[][] table=new Rational[n*n*n][5]; int row=0;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) {
            RationalComplex t=hermitianOperator(i).multiply(hermitianOperator(j)).multiply(hermitianOperator(k)).trace();
            table[row++]=new Rational[]{Rational.of(i),Rational.of(j),Rational.of(k),t.real,t.imaginary};
        }
        return new RationalMatrix(table);
    }
    /** Task118/P3,P6: the antiunitary complex conjugate measure (x_i -> conj x_i, same weights). */
    public FiniteCausalFermionSystem hermitianComplexConjugate() {
        if(operators!=null) throw mathematics.core.MathFailure.invalid("Rational-Hermitian C2 support required");
        List<ComplexRationalMatrix> xs=new ArrayList<>();
        for(ComplexRationalMatrix x:hermitianOperators) xs.add(new ComplexRationalMatrix(x.realPart(),x.imaginaryPart().scale(Rational.of(-1))));
        return ofHermitian(xs,weights);
    }
    /** Task118/P3,P6: MIRROR certificate for the actual n=1 CFS action.
     * Row 0: [S(rho), S(conj rho), B(rho), B(conj rho), T(rho), T(conj rho)];
     * row 1: [number of ordered pairs with L(x_i,x_j) != L(conj x_i,conj x_j),
     *         number of ordered triples with Im tr(x_i x_j x_k) + Im tr(conj ...) != 0,
     *         number of ordered triples with Im tr != 0,
     *         Bloch flag: Im tr(x_i x_j x_k) = 2 v_i.(v_j x v_k) for every triple,
     *         achiral flag: conj rho equals rho as a weighted multiset,
     *         number of ordered triples with Re tr changed].
     * Theorem (exact): L, |xy|^2 and the trace depend only on the spectrum of x_i x_j up to
     * complex conjugation, so S, B, T and every scalar jet are invariant under x -> conj x,
     * whereas the oriented triple invariant Im tr(xyz) changes sign. The CFS action therefore
     * cannot select the sign of this orientation datum; any chiral minimiser has an
     * equal-action mirror minimiser. This is not a spacetime chirality. */
    public RationalMatrix hermitianMirrorCertificate() {
        FiniteCausalFermionSystem c=hermitianComplexConjugate();
        int n=size(),lag=0,odd=0,nonzero=0,re=0; boolean bloch=true;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!lagrangian(i,j).equals(c.lagrangian(i,j))) lag++;
        Rational[][] v=new Rational[n][3];
        for(int i=0;i<n;i++) { ComplexRationalMatrix x=hermitianOperator(i);
            v[i][0]=x.realPart().get(0,1); v[i][1]=x.imaginaryPart().get(1,0); v[i][2]=x.realPart().get(0,0).subtract(x.realPart().get(1,1)).divide(Rational.of(2)); }
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) {
            RationalComplex t=hermitianOperator(i).multiply(hermitianOperator(j)).multiply(hermitianOperator(k)).trace();
            RationalComplex s=c.hermitianOperator(i).multiply(c.hermitianOperator(j)).multiply(c.hermitianOperator(k)).trace();
            if(t.imaginary.add(s.imaginary).signum()!=0) odd++;
            if(!t.real.equals(s.real)) re++;
            if(t.imaginary.signum()!=0) nonzero++;
            Rational det=v[i][0].multiply(v[j][1].multiply(v[k][2]).subtract(v[j][2].multiply(v[k][1])))
                .subtract(v[i][1].multiply(v[j][0].multiply(v[k][2]).subtract(v[j][2].multiply(v[k][0]))))
                .add(v[i][2].multiply(v[j][0].multiply(v[k][1]).subtract(v[j][1].multiply(v[k][0]))));
            bloch&=t.imaginary.equals(det.multiply(Rational.of(2)));
        }
        java.util.Map<ComplexRationalMatrix,Rational> mine=new java.util.HashMap<>(),theirs=new java.util.HashMap<>();
        for(int i=0;i<n;i++) { mine.merge(hermitianOperator(i),weight(i),Rational::add); theirs.merge(c.hermitianOperator(i),c.weight(i),Rational::add); }
        return new RationalMatrix(new Rational[][]{
            {action(),c.action(),boundednessFunctional(),c.boundednessFunctional(),traceConstraintValue(),c.traceConstraintValue()},
            {Rational.of(lag),Rational.of(odd),Rational.of(nonzero),bloch?Rational.ONE:Rational.ZERO,mine.equals(theirs)?Rational.ONE:Rational.ZERO,Rational.of(re)}});
    }
    /** Rational Cayley rotation of one support vector. Parameters [atom,p,q,t],
     * 0<=p<q<3. Preserves every weight, trace, radius and determinant depth. */
    public FiniteCausalFermionSystem hermitianSphereRotate(mathematics.linear.RationalVector parameters) {
        if(parameters.dimension()!=4) throw mathematics.core.MathFailure.invalid("Rotation needs [atom,p,q,t]");
        int[] indices=new int[3];
        for(int k=0;k<3;k++) {
            try {indices[k]=parameters.get(k).numerator().intValueExact();}
            catch(ArithmeticException ex) {throw mathematics.core.MathFailure.invalid("Rotation index overflow");}
            if(!parameters.get(k).equals(Rational.of(indices[k]))) throw mathematics.core.MathFailure.invalid("Integer rotation indices required");
        }
        int i=indices[0],p=indices[1],q=indices[2];
        if(i<0||i>=size()||p<0||p>=q||q>=3) throw mathematics.core.MathFailure.invalid("Invalid sphere rotation indices");
        RationalMatrix original=pauliTable();Rational[][] table=new Rational[size()][5];
        for(int r=0;r<size();r++)for(int k=0;k<5;k++)table[r][k]=original.get(r,k);
        Rational t=parameters.get(3),tt=t.multiply(t),den=Rational.ONE.add(tt);
        Rational x=table[i][2+p],y=table[i][2+q],c=Rational.ONE.subtract(tt),s=t.multiply(Rational.of(2));
        table[i][2+p]=c.multiply(x).subtract(s.multiply(y)).divide(den);
        table[i][2+q]=s.multiply(x).add(c.multiply(y)).divide(den);
        return fromPauliTable(new RationalMatrix(table));
    }
    /** Right angular action derivatives including clipping kinks. Rows
     * [atom,p,q,sign,S'(0+),B'(0+)]. A negative entry is a strict feasible
     * position descent at fixed all moments; not a full minimiser algorithm. */
    public RationalMatrix hermitianSphereRotationJets() {
        RationalMatrix table=pauliTable();Rational[][] jets=new Rational[6*size()][6];int row=0;
        for(int i=0;i<size();i++)for(int p=0;p<3;p++)for(int q=p+1;q<3;q++)for(int sign:new int[]{-1,1}) {
            Rational derivative=Rational.ZERO;
            for(int j=0;j<size();j++)if(i!=j) {
                Rational dot=table.get(i,1).multiply(table.get(j,1));
                for(int k=0;k<3;k++)dot=dot.add(table.get(i,2+k).multiply(table.get(j,2+k)));
                Rational depthProduct=complexDeterminant(hermitianOperator(i)).multiply(complexDeterminant(hermitianOperator(j)));
                Rational discriminant=dot.multiply(dot).subtract(depthProduct);
                Rational cross=table.get(i,2+p).multiply(table.get(j,2+q)).subtract(table.get(i,2+q).multiply(table.get(j,2+p)));
                Rational slope=dot.multiply(cross).multiply(Rational.of(4*sign));
                if(discriminant.signum()>0 || (discriminant.signum()==0 && slope.signum()>0)) derivative=derivative.add(weight(i).multiply(weight(j)).multiply(slope).multiply(Rational.of(4)));
            }
            jets[row++]=new Rational[]{Rational.of(i),Rational.of(p),Rational.of(q),Rational.of(sign),derivative,derivative.multiply(Rational.of(2))};
        }
        return new RationalMatrix(jets);
    }
    public ComplexRationalMatrix hermitianOperator(int index) { return hermitianOperators.get(index); }
    private static Rational complexDeterminant(ComplexRationalMatrix x) {
        RationalComplex d=x.get(0,0).multiply(x.get(1,1)).subtract(x.get(0,1).multiply(x.get(1,0)));
        if(d.imaginary.signum()!=0) throw new IllegalStateException("Expected real determinant");
        return d.real;
    }
    private Rational pairTrace(int i,int j) {
        RationalComplex t=hermitianOperator(i).multiply(hermitianOperator(j)).trace();
        if(t.imaginary.signum()!=0) throw new IllegalStateException("Expected real pair trace");
        return t.real;
    }
    private Rational pairDeterminant(int i,int j) { return complexDeterminant(hermitianOperator(i)).multiply(complexDeterminant(hermitianOperator(j))); }
    /** Actual Euclidean support projectors, NOT physical chiral projectors.
     * Rows [weight,complex rank,Pauli a,Pauli vx,Pauli vy,Pauli vz] of P_x.
     * Rank2 gives I, rank1 gives x/tr(x), and x=0 gives the zero projector.
     * Rank-loss discontinuity is retained, not regularised away. */
    public RationalMatrix hermitianSpinProjectors() {
        RationalMatrix table=pauliTable();Rational[][] out=new Rational[size()][6];
        for(int i=0;i<size();i++) {
            Arrays.fill(out[i],Rational.ZERO);out[i][0]=weight(i);
            if(complexDeterminant(hermitianOperator(i)).signum()<0) {
                out[i][1]=Rational.of(2);out[i][2]=Rational.ONE;
            } else {
                boolean nonzero=false;for(int k=1;k<5;k++)if(table.get(i,k).signum()!=0)nonzero=true;
                if(nonzero) {
                    out[i][1]=Rational.ONE;Rational trace=table.get(i,1).multiply(Rational.of(2));
                    for(int k=1;k<5;k++)out[i][k+1]=table.get(i,k).divide(trace);
                }
            }
        }
        return new RationalMatrix(out);
    }

    public RationalMatrix pauliTable() {
        Rational[][] out=new Rational[size()][5];
        for(int k=0;k<size();k++) {
            ComplexRationalMatrix x=hermitianOperator(k);
            out[k][0]=weight(k); out[k][1]=x.trace().real.divide(Rational.of(2));
            out[k][2]=x.get(0,1).real; out[k][3]=x.get(1,0).imaginary;
            out[k][4]=x.get(0,0).real.subtract(x.get(1,1).real).divide(Rational.of(2));
        }
        return new RationalMatrix(out);
    }
    /** Task122/P3,P6: EXACT O(3) chirality decision for the actual n=1 Hermitian measure.
     * The n=1 action, B and T depend only on (a, |v|, v.v'), so their symmetry group is O(3)
     * acting on the Bloch vectors (complex conjugation = a reflection). rho is ACHIRAL iff some
     * improper orthogonal R maps the weighted support {(w,a,v)} onto itself; coplanar Bloch
     * supports are achiral (reflection in their plane). Candidate R are generated exactly from
     * images of one non-coplanar reference triple (equal weights, traces, Gram matrix).
     * Row 0: [S, B, T, number of improper symmetries, number of proper symmetries, achiral flag];
     * row 1: [S(conj rho), S of the mirror mixture (rho+conj rho)/2, improper symmetries of the
     *         mixture, mixture achiral flag, 0, 0].
     * This corrects the Task118 'achiral' flag, which compared conj rho with rho in a FIXED basis
     * and is not rotation invariant ({e_x,e_y,e_z} is O(3)-achiral). */
    public RationalMatrix hermitianChiralityCertificate() {
        int[] me=symmetryCounts(pauliTable());
        FiniteCausalFermionSystem c=hermitianComplexConjugate();
        List<ComplexRationalMatrix> xs=new ArrayList<>(); List<Rational> ws=new ArrayList<>();
        for(int k=0;k<size();k++) { xs.add(hermitianOperator(k)); ws.add(weight(k).divide(Rational.of(2))); }
        for(int k=0;k<c.size();k++) { xs.add(c.hermitianOperator(k)); ws.add(c.weight(k).divide(Rational.of(2))); }
        FiniteCausalFermionSystem mix=ofHermitian(xs,ws); int[] mm=symmetryCounts(mix.pauliTable());
        return new RationalMatrix(new Rational[][]{
            {action(),boundednessFunctional(),traceConstraintValue(),Rational.of(me[0]),Rational.of(me[1]),me[0]>0?Rational.ONE:Rational.ZERO},
            {c.action(),mix.action(),Rational.of(mm[0]),mm[0]>0?Rational.ONE:Rational.ZERO,Rational.ZERO,Rational.ZERO}});
    }
    /** [improper, proper] orthogonal symmetries of a weighted Pauli table (merged duplicate atoms). */
    private static int[] symmetryCounts(RationalMatrix table) {
        java.util.Map<List<Rational>,Rational> pts=new java.util.LinkedHashMap<>();
        for(int k=0;k<table.rows();k++) { if(table.get(k,0).signum()==0) continue;
            List<Rational> key=Arrays.asList(table.get(k,1),table.get(k,2),table.get(k,3),table.get(k,4));
            Rational old=pts.get(key); pts.put(key,old==null?table.get(k,0):old.add(table.get(k,0))); }
        List<List<Rational>> keys=new ArrayList<>(pts.keySet()); int n=keys.size(); int[] base=null;
        for(int i=0;i<n && base==null;i++) for(int j=i+1;j<n && base==null;j++) for(int k=j+1;k<n && base==null;k++)
            if(det3(vec(keys.get(i)),vec(keys.get(j)),vec(keys.get(k))).signum()!=0) base=new int[]{i,j,k};
        if(base==null) return new int[]{1,1}; // coplanar Bloch support: reflection in the plane (counted once)
        Rational[][] x=new Rational[3][3]; for(int c=0;c<3;c++) { Rational[] v=vec(keys.get(base[c])); for(int r=0;r<3;r++) x[r][c]=v[r]; }
        RationalMatrix xinv=new RationalMatrix(x).inverse(); int improper=0,proper=0;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) {
            if(i==j||j==k||i==k) continue; int[] t={i,j,k}; boolean ok=true;
            for(int a=0;a<3 && ok;a++) { ok=pts.get(keys.get(t[a])).equals(pts.get(keys.get(base[a]))) && keys.get(t[a]).get(0).equals(keys.get(base[a]).get(0));
                for(int b=0;b<3 && ok;b++) ok=dot3(vec(keys.get(t[a])),vec(keys.get(t[b]))).equals(dot3(vec(keys.get(base[a])),vec(keys.get(base[b])))); }
            if(!ok) continue;
            Rational[][] y=new Rational[3][3]; for(int c=0;c<3;c++) { Rational[] v=vec(keys.get(t[c])); for(int r=0;r<3;r++) y[r][c]=v[r]; }
            RationalMatrix rm=new RationalMatrix(y).multiply(xinv);
            if(!rm.transpose().multiply(rm).equals(RationalMatrix.identity(3))) continue;
            boolean maps=true;
            for(List<Rational> key:keys) { Rational[] v=vec(key); Rational[] img=new Rational[3];
                for(int r=0;r<3;r++) img[r]=rm.get(r,0).multiply(v[0]).add(rm.get(r,1).multiply(v[1])).add(rm.get(r,2).multiply(v[2]));
                Rational w=pts.get(Arrays.asList(key.get(0),img[0],img[1],img[2])); if(w==null || !w.equals(pts.get(key))) { maps=false; break; } }
            if(!maps) continue;
            if(rm.determinant().signum()<0) improper++; else proper++;
        }
        return new int[]{improper,proper};
    }
    private static Rational[] vec(List<Rational> key) { return new Rational[]{key.get(1),key.get(2),key.get(3)}; }
    private static Rational dot3(Rational[] a,Rational[] b) { return a[0].multiply(b[0]).add(a[1].multiply(b[1])).add(a[2].multiply(b[2])); }
    private static Rational det3(Rational[] a,Rational[] b,Rational[] c) {
        return a[0].multiply(b[1].multiply(c[2]).subtract(b[2].multiply(c[1])))
              .subtract(a[1].multiply(b[0].multiply(c[2]).subtract(b[2].multiply(c[0]))))
              .add(a[2].multiply(b[0].multiply(c[1]).subtract(b[1].multiply(c[0]))));
    }
    /** Full-Hermitian Pauli second-moment coercivity. With u=(a,v),
     * M=int u u^t, K(x,y)=4 max((u.u')^2,d d') >=4(u.u')^2.
     * Hence B>=4Tr(M^2)>=(Tr M)^2, with NO fixed-depth/cone restriction.
     * Row [volume,trace,Tr M,B,4Tr(M^2),B-4Tr(M^2),4Tr(M^2)-(Tr M)^2].
     * Certifies finite inputs; the associated Borel-measure existence theorem
     * requires the separate tightness/lower-semicontinuity proof, not this test. */
    public RationalMatrix hermitianCoercivityCertificate() {
        RationalMatrix table=pauliTable();Rational[][] m=new Rational[4][4];for(Rational[] row:m)Arrays.fill(row,Rational.ZERO);
        Rational volume=Rational.ZERO;
        for(int r=0;r<size();r++) {
            volume=volume.add(weight(r));
            for(int i=0;i<4;i++)for(int j=0;j<4;j++)m[i][j]=m[i][j].add(weight(r).multiply(table.get(r,i+1)).multiply(table.get(r,j+1)));
        }
        Rational second=Rational.ZERO,square=Rational.ZERO;
        for(int i=0;i<4;i++) {
            second=second.add(m[i][i]);
            for(int j=0;j<4;j++)square=square.add(m[i][j].pow(2));
        }
        Rational lower=square.multiply(Rational.of(4)),b=boundednessFunctional();
        Rational pairResidual=b.subtract(lower),matrixResidual=lower.subtract(second.pow(2));
        if(pairResidual.signum()<0 || matrixResidual.signum()<0)throw new IllegalStateException("Hermitian coercivity identity failed");
        return new RationalMatrix(new Rational[][]{{volume,traceConstraintValue(),second,b,lower,pairResidual,matrixResidual}});
    }

    /** Full Hermitian (including indefinite) determinant-depth certificate.
     * A=int a^2, D=int(-det x); requires 0<=D<=A.
     * Columns V,T,A,D,S,lower,variance,mean,isotropy,depth,clipping,residual.
     * Restricted global bound; full-complex local minimum in second-moment topology
     * at rank-one attaining measures with T!=0. Not unrestricted global minimization.
     */
    public RationalMatrix hermitianMomentConeCertificate() { return hermitianMomentCertificate(true); }
    private RationalMatrix hermitianMomentCertificate(boolean requireCone) {
        RationalMatrix table=pauliTable();
        Rational v=Rational.ZERO,t=Rational.ZERO,a2=Rational.ZERO,r2=Rational.ZERO;
        Rational[] m={Rational.ZERO,Rational.ZERO,Rational.ZERO};
        Rational[][] mm=new Rational[3][3]; for(Rational[] row:mm) Arrays.fill(row,Rational.ZERO);
        for(int k=0;k<size();k++) {
            Rational w=weight(k),a=table.get(k,1); v=v.add(w);t=t.add(w.multiply(a).multiply(Rational.of(2)));a2=a2.add(w.multiply(a.pow(2)));
            for(int i=0;i<3;i++) {
                Rational x=table.get(k,i+2);r2=r2.add(w.multiply(x.pow(2)));m[i]=m[i].add(w.multiply(a).multiply(x));
                for(int j=0;j<3;j++) mm[i][j]=mm[i][j].add(w.multiply(x).multiply(table.get(k,j+2)));
            }
        }
        Rational d=r2.subtract(a2);
        if(d.signum()<0) throw new IllegalStateException("Admissible support must have nonnegative determinant depth");
        if(requireCone && d.compareTo(a2)>0) throw mathematics.core.MathFailure.invalid("Moment-cone theorem requires 0<=D<=A; outside is inconclusive");
        Rational mean=Rational.ZERO,iso=Rational.ZERO;
        for(int i=0;i<3;i++) {
            mean=mean.add(m[i].pow(2).multiply(Rational.of(4)));
            for(int j=0;j<3;j++) iso=iso.add(mm[i][j].subtract(i==j?r2.divide(Rational.of(3)):Rational.ZERO).pow(2).multiply(Rational.of(2)));
        }
        Rational lower=t.pow(4).divide(v.pow(2)).divide(Rational.of(6));
        Rational variance=a2.pow(2).multiply(Rational.of(8,3)).subtract(lower);
        Rational depth=d.multiply(a2.subtract(d)).multiply(Rational.of(4,3));
        Rational raw=mean.add(iso).add(a2.pow(2).multiply(Rational.of(8,3))).add(depth);
        Rational s=action(),clip=s.subtract(raw),res=s.subtract(lower).subtract(variance).subtract(mean).subtract(iso).subtract(depth).subtract(clip);
        if(variance.signum()<0 || (requireCone && depth.signum()<0) || clip.signum()<0 || res.signum()!=0) throw new IllegalStateException("Hermitian moment identity failed");
        return new RationalMatrix(new Rational[][]{{v,t,a2,d,s,lower,variance,mean,iso,depth,clip,res}});
    }
    /** Full-Hermitian global boundedness minimum, with NO determinant-depth cap.
     * B=2S+4D^2 >= T^4/(3V^2). At equality all positive-weight support is
     * constant-trace rank one (zero if T=0), and S=T^4/(6V^2).
     * Thus C<B_min is infeasible; C=B_min gives a full-domain constrained
     * global action minimum. Together with D<=A this also proves the same
     * action minimum for B_min<=C<=7*T^4/(12*V^2): D>A would force B above
     * that upper threshold. For sufficiently loose C, a rational twelve-point
     * indefinite support has smaller S; the general optimum remains open.
     * Columns V,T,A,D,S,B,Bmin,variance,mean,isotropy,depth,clipping,residual,relationResidual.
     */
    public RationalMatrix hermitianBoundednessCertificate() {
        RationalMatrix c=hermitianMomentCertificate(false);Rational a=c.get(0,2),d=c.get(0,3),s=c.get(0,4),b=boundednessFunctional();
        Rational lower=c.get(0,5).multiply(Rational.of(2)),variance=c.get(0,6).multiply(Rational.of(2)),mean=c.get(0,7).multiply(Rational.of(2)),iso=c.get(0,8).multiply(Rational.of(2));
        Rational depth=a.multiply(d).multiply(Rational.of(8,3)).add(d.pow(2).multiply(Rational.of(4,3))),clip=c.get(0,10).multiply(Rational.of(2));
        Rational residual=b.subtract(lower).subtract(variance).subtract(mean).subtract(iso).subtract(depth).subtract(clip),relation=b.subtract(s.multiply(Rational.of(2))).subtract(d.pow(2).multiply(Rational.of(4)));
        if(depth.signum()<0 || residual.signum()!=0 || relation.signum()!=0) throw new IllegalStateException("Full Hermitian boundedness certificate failed");
        return new RationalMatrix(new Rational[][]{{c.get(0,0),c.get(0,1),a,d,s,b,lower,variance,mean,iso,depth,clip,residual,relation}});
    }
    /** Steepest Euclidean weight descent preserving volume, integrated trace,
     * and integrated determinant depth. Their constraint rows can be dependent.
     * For d=-P grad S, S'=-||d||^2 and B'=2S'. At a weight boundary this
     * linear direction need not lie in the positive-measure tangent cone. */
    public mathematics.linear.RationalVector hermitianFixedMomentWeightDescent() {
        RationalMatrix table=pauliTable();
        Rational[][] constraints=new Rational[3][size()];
        Rational[] gradient=new Rational[size()];
        for(int i=0;i<size();i++) {
            constraints[0][i]=Rational.ONE;
            constraints[1][i]=table.get(i,1).multiply(Rational.of(2));
            constraints[2][i]=complexDeterminant(hermitianOperator(i)).negate();
            gradient[i]=Rational.ZERO;
            for(int j=0;j<size();j++) gradient[i]=gradient[i].add(lagrangian(i,j).multiply(weight(j)).multiply(Rational.of(2)));
        }
        RationalMatrix c=new RationalMatrix(constraints);
        return RationalMatrix.identity(size()).subtract(c.rowProjector())
                .multiply(new mathematics.linear.RationalVector(gradient)).scale(Rational.of(-1));
    }
    /** Exact descent witness [||d||^2,S',S2,B',B2,t,S(t),B(t),rank C].
     * A positive t is selected conservatively using weight positivity and the
     * exact quadratic. If a zero-weight atom points outward t=0: no feasibility
     * claim. If ||d||>0 and t>0 both S and B decrease, disproving local minimality
     * at every cap that admits the input measure. No global solver is asserted. */
    public RationalMatrix hermitianFixedMomentDescentCertificate() {
        mathematics.linear.RationalVector d=hermitianFixedMomentWeightDescent();
        RationalMatrix jet=hermitianWeightJet(d);
        Rational norm=d.dot(d),step=Rational.ONE;
        for(int i=0;i<size();i++) if(d.get(i).signum()<0) {
            Rational limit=weight(i).divide(d.get(i).negate().multiply(Rational.of(2)));
            if(limit.compareTo(step)<0) step=limit;
        }
        if(jet.get(0,2).signum()>0 && norm.signum()>0) {
            Rational limit=norm.divide(jet.get(0,2).multiply(Rational.of(2)));
            if(limit.compareTo(step)<0) step=limit;
        }
        if(!jet.get(0,1).equals(norm.negate()) || !jet.get(1,1).equals(jet.get(0,1).multiply(Rational.of(2)))
                || !jet.get(1,2).equals(jet.get(0,2).multiply(Rational.of(2))))
            throw new IllegalStateException("Fixed-moment descent identities failed");
        RationalMatrix table=pauliTable();Rational[][] constraints=new Rational[3][size()];
        for(int i=0;i<size();i++) {constraints[0][i]=Rational.ONE;constraints[1][i]=table.get(i,1).multiply(Rational.of(2));constraints[2][i]=complexDeterminant(hermitianOperator(i)).negate();}
        Rational s=jet.get(0,0).add(step.multiply(jet.get(0,1))).add(step.pow(2).multiply(jet.get(0,2)));
        Rational b=jet.get(1,0).add(step.multiply(jet.get(1,1))).add(step.pow(2).multiply(jet.get(1,2)));
        return new RationalMatrix(new Rational[][]{{norm,jet.get(0,1),jet.get(0,2),jet.get(1,1),jet.get(1,2),step,s,b,Rational.of(new RationalMatrix(constraints).rank())}});
    }

    public RationalMatrix hermitianWeightHessian() {
        Rational[][] h=new Rational[size()][size()];
        for(int i=0;i<size();i++) for(int j=0;j<size();j++) h[i][j]=lagrangian(i,j).multiply(Rational.of(2));
        return new RationalMatrix(h);
    }
    /** Exact fixed-support weight polynomial. Rows S,B,V,T; columns t^0,t^1,t^2
     * for w_i(t)=w_i+t*d_i. Valid for arbitrary Hermitian supports, unequal traces
     * and radii. Positivity of weights and the cap must be checked separately;
     * this operation does not claim stationarity or a global minimum. */
    public RationalMatrix hermitianWeightJet(mathematics.linear.RationalVector direction) {
        if(direction.dimension()!=size()) throw mathematics.core.MathFailure.invalid("One weight tangent per atom required");
        Rational[][] out=new Rational[4][3];
        for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<size();i++) {
            Rational wi=weight(i),di=direction.get(i),trace=hermitianOperator(i).trace().real;
            out[2][0]=out[2][0].add(wi);out[2][1]=out[2][1].add(di);
            out[3][0]=out[3][0].add(wi.multiply(trace));out[3][1]=out[3][1].add(di.multiply(trace));
            for(int j=0;j<size();j++) {
                Rational[] coefficients={wi.multiply(weight(j)),di.multiply(weight(j)).add(wi.multiply(direction.get(j))),di.multiply(direction.get(j))};
                Rational l=lagrangian(i,j),b=spectralWeightSumSquared(i,j);
                for(int k=0;k<3;k++) {
                    out[0][k]=out[0][k].add(coefficients[k].multiply(l));
                    out[1][k]=out[1][k].add(coefficients[k].multiply(b));
                }
            }
        }
        return new RationalMatrix(out);
    }
    /** Exact first-order insertion potentials on arbitrary admissible Hermitian
     * probes, including unequal trace/radius and points outside current support.
     * Input rows [a,vx,vy,vz]. Output [tr(x),-det(x),2 int L(x,y),
     * 2 int |xy|^2,L(x,x),|xx|^2]. These are diagnostics, not an assertion of
     * a global supporting inequality. Zero-weight probes are genuine insertions. */
    public RationalMatrix hermitianInsertionPotentials(RationalMatrix probes) {
        if(probes.columns()!=4)throw mathematics.core.MathFailure.invalid("Probe rows [a,vx,vy,vz] required");
        RationalMatrix own=pauliTable();Rational[][] combined=new Rational[size()+probes.rows()][5];
        for(int i=0;i<size();i++)for(int j=0;j<5;j++)combined[i][j]=own.get(i,j);
        for(int i=0;i<probes.rows();i++) {
            combined[size()+i][0]=Rational.ZERO;
            for(int j=0;j<4;j++)combined[size()+i][j+1]=probes.get(i,j);
        }
        FiniteCausalFermionSystem enlarged=fromPauliTable(new RationalMatrix(combined));
        Rational[][] out=new Rational[probes.rows()][6];
        for(int i=0;i<probes.rows();i++) {
            int k=size()+i;Rational s=Rational.ZERO,b=Rational.ZERO;
            for(int j=0;j<size();j++) {
                s=s.add(weight(j).multiply(enlarged.lagrangian(k,j)).multiply(Rational.of(2)));
                b=b.add(weight(j).multiply(enlarged.spectralWeightSumSquared(k,j)).multiply(Rational.of(2)));
            }
            out[i]=new Rational[]{enlarged.hermitianOperator(k).trace().real,
                    complexDeterminant(enlarged.hermitianOperator(k)).negate(),s,b,
                    enlarged.lagrangian(k,k),enlarged.spectralWeightSumSquared(k,k)};
        }
        return new RationalMatrix(out);
    }
    /** Finite-support cap-constrained KKT residuals for supplied multipliers
     * [eta,alpha,beta,cap], eta>=0, Lagrangian S+eta(B-cap)-alpha(V-V0)-beta(T-T0).
     * Rows [w_i,r_i,w_i*r_i,cap-B,eta*(B-cap)], where
     * r_i=2[(K+eta H)w]_i-alpha-beta*tr(x_i).
     * Necessity requires nonnegative r_i, zero products, cap feasibility and
     * complementarity, under an appropriate constraint qualification. No
     * sufficiency or support-position/global inequality is inferred. */
    public RationalMatrix hermitianWeightKktResiduals(mathematics.linear.RationalVector multipliers) {
        if(multipliers.dimension()!=4 || multipliers.get(0).signum()<0)
            throw mathematics.core.MathFailure.invalid("Require [eta>=0,alpha,beta,cap]");
        Rational eta=multipliers.get(0),alpha=multipliers.get(1),beta=multipliers.get(2),cap=multipliers.get(3);
        Rational b=boundednessFunctional(),slack=cap.subtract(b),comp=eta.multiply(b.subtract(cap));
        Rational[][] out=new Rational[size()][5];
        for(int i=0;i<size();i++) {
            Rational residual=alpha.negate().subtract(beta.multiply(hermitianOperator(i).trace().real));
            for(int j=0;j<size();j++)residual=residual.add(weight(j).multiply(lagrangian(i,j)
                    .add(eta.multiply(spectralWeightSumSquared(i,j)))).multiply(Rational.of(2)));
            out[i]=new Rational[]{weight(i),residual,weight(i).multiply(residual),slack,comp};
        }
        return new RationalMatrix(out);
    }

    /** Six Pauli attaining projectors; not full unrestricted global minimization. */
    public static FiniteCausalFermionSystem hermitianRankOneMinimum(Rational volume,Rational trace) {
        if(volume.signum()<=0 || trace.signum()<0) throw mathematics.core.MathFailure.invalid("Require V>0,T>=0");
        Rational[][] a=new Rational[6][5]; Rational h=trace.divide(volume).divide(Rational.of(2));
        for(int k=0;k<6;k++) { Arrays.fill(a[k],Rational.ZERO);a[k][0]=volume.divide(Rational.of(6));a[k][1]=h;a[k][2+k/2]=(k%2==0?h:h.negate()); }
        return fromPauliTable(new RationalMatrix(a));
    }

    /** Twelve equally weighted points, cyclic permutations of (0,+/-1/2,+/-q),
     * with a=1/2, scaled by T/V. q>=1/2, V>0; negative and zero T are allowed.
     * This is a variational competitor family, NOT a selected CFS vacuum.
     */
    public static FiniteCausalFermionSystem cyclicShellMeasure(Rational volume,Rational trace,Rational q) {
        if(volume.signum()<=0 || q.compareTo(Rational.of(1,2))<0)
            throw mathematics.core.MathFailure.invalid("Require V>0 and q>=1/2");
        Rational[][] rows=new Rational[12][5];int k=0;Rational scale=trace.divide(volume);
        for(int zero=0;zero<3;zero++) for(int s:new int[]{-1,1}) for(int t:new int[]{-1,1}) {
            Arrays.fill(rows[k],Rational.ZERO);rows[k][0]=volume.divide(Rational.of(12));rows[k][1]=scale.divide(Rational.of(2));
            rows[k][2+(zero+1)%3]=scale.multiply(Rational.of(s,2));rows[k][2+(zero+2)%3]=scale.multiply(q).multiply(Rational.of(t));k++;
        }
        return fromPauliTable(new RationalMatrix(rows));
    }
    /** Eighteen-point convex mixture of the six Pauli-axis rank-one core and the
     * twelve-point cyclic shell: six core atoms of weight (1-epsilon)V/6 and twelve
     * shell atoms of weight epsilon V/12, all with a=(T/V)/2. Requires V>0,
     * q>=1/2 and 0<=epsilon<=1. This is a variational competitor family, not a
     * selected CFS vacuum; epsilon=1 recovers {@link #cyclicShellMeasure} and
     * epsilon=0 the six-point rank-one core. The rational witness
     * (q,epsilon)=(17/21,14/15) has S=7081/42525 and B=1633738/893025.
     */
    public static FiniteCausalFermionSystem mixedRankOneShellMeasure(Rational volume,Rational trace,Rational q,Rational epsilon) {
        if(volume.signum()<=0 || q.compareTo(Rational.of(1,2))<0
                || epsilon.signum()<0 || epsilon.compareTo(Rational.ONE)>0)
            throw mathematics.core.MathFailure.invalid("Require V>0, q>=1/2 and 0<=epsilon<=1");
        Rational scale=trace.divide(volume);
        Rational[][] rows=new Rational[18][5];
        int k=0;
        Rational coreWeight=volume.multiply(Rational.ONE.subtract(epsilon)).divide(Rational.of(6));
        for(int axis=0;axis<3;axis++) for(int s:new int[]{-1,1}) {
            Arrays.fill(rows[k],Rational.ZERO);
            rows[k][0]=coreWeight; rows[k][1]=scale.divide(Rational.of(2));
            rows[k][2+axis]=scale.multiply(Rational.of(s,2)); k++;
        }
        Rational shellWeight=volume.multiply(epsilon).divide(Rational.of(12));
        for(int zero=0;zero<3;zero++) for(int s:new int[]{-1,1}) for(int t:new int[]{-1,1}) {
            Arrays.fill(rows[k],Rational.ZERO);
            rows[k][0]=shellWeight; rows[k][1]=scale.divide(Rational.of(2));
            rows[k][2+(zero+1)%3]=scale.multiply(Rational.of(s,2));
            rows[k][2+(zero+2)%3]=scale.multiply(q).multiply(Rational.of(t)); k++;
        }
        return fromPauliTable(new RationalMatrix(rows));
    }
    /** Exact normalized piecewise shell energy and derivatives; columns
     * [q,S,B,dS/dq,dB/dq,clipped-branch].
     * S=(1/4+q^2)/6+(2/3)max((1/4+q/2)^2-q^4,0), B=2S+4q^4.
     * The branch threshold is irrational (1+sqrt(5))/4, hence no rational input
     * lies at the nonsmooth cusp. No general optimum or cap transition follows.
     */
    public static RationalMatrix cyclicShellCurve(Rational q) {
        if(q.compareTo(Rational.of(1,2))<0) throw mathematics.core.MathFailure.invalid("Require q>=1/2");
        Rational term=Rational.of(1,4).add(q.divide(Rational.of(2))).pow(2).subtract(q.pow(4));
        boolean clipped=term.signum()<=0;
        Rational s=Rational.of(1,4).add(q.pow(2)).divide(Rational.of(6));
        Rational ds=q.divide(Rational.of(3));
        if(!clipped) {
            s=s.add(term.multiply(Rational.of(2,3)));
            ds=ds.add(Rational.of(1,4).add(q.divide(Rational.of(2))).subtract(q.pow(3).multiply(Rational.of(4))).multiply(Rational.of(2,3)));
        }
        Rational b=s.multiply(Rational.of(2)).add(q.pow(4).multiply(Rational.of(4)));
        Rational db=ds.multiply(Rational.of(2)).add(q.pow(3).multiply(Rational.of(16)));
        return new RationalMatrix(new Rational[][]{{q,s,b,ds,db,clipped?Rational.ONE:Rational.ZERO}});
    }

    public static FiniteCausalFermionSystem model() { return MODEL; }

    public static FiniteCausalFermionSystem of(List<RationalMatrix> operators, List<Rational> weights) {
        if (operators.isEmpty()) throw new IllegalArgumentException("at least one operator is required");
        if (operators.size() != weights.size()) {
            throw new IllegalArgumentException("one weight per operator is required");
        }
        List<RationalMatrix> copy = new ArrayList<RationalMatrix>(operators);
        List<Rational> weightCopy = new ArrayList<Rational>(weights);
        Rational total = Rational.ZERO;
        for (Rational weight : weightCopy) {
            if (weight.signum() < 0) throw new IllegalArgumentException("weights must be non-negative");
            total = total.add(weight);
        }
        if (total.signum() == 0) throw new IllegalArgumentException("total weight must be positive");
        int spin = 1;
        for (RationalMatrix operator : copy) {
            if (operator.rows() != 2 || operator.columns() != 2) {
                throw new IllegalArgumentException("the exact implementation is restricted to 2x2 operators");
            }
            if (!operator.equals(operator.transpose())) {
                throw new IllegalArgumentException("causal fermion operators must be self-adjoint");
            }
            Rational trace = operator.trace();
            Rational determinant = operator.determinant();
            // At most one positive and one negative eigenvalue. For a symmetric 2x2
            // matrix with det <= 0 this holds; det > 0 would require two eigenvalues
            // of the same sign unless the matrix is zero.
            if (determinant.signum() > 0) {
                throw new IllegalArgumentException("operator violates spin dimension n = 1: det > 0");
            }
            if (trace.signum() != 0 && determinant.signum() > 0) {
                throw new IllegalArgumentException("operator violates spin dimension n = 1");
            }
        }
        return new FiniteCausalFermionSystem(spin, copy, weightCopy);
    }

    public int spinDimension() { return spinDimension; }
    public List<RationalMatrix> operators() {
        if(operators!=null) return operators;
        List<RationalMatrix> real=new ArrayList<>(); for(int i=0;i<size();i++) real.add(operator(i));
        return Collections.unmodifiableList(real);
    }
    public List<Rational> weights() { return weights; }
    public int size() { return hermitianOperators.size(); }

    public RationalMatrix operator(int index) {
        if(operators!=null) return operators.get(index);
        ComplexRationalMatrix x=hermitianOperator(index);
        if(!x.imaginaryPart().isZero()) throw mathematics.core.MathFailure.invalid("Real-symmetric API cannot discard imaginary support; use Hermitian API");
        return x.realPart();
    }
    public Rational weight(int index) { return weights.get(index); }

    /** Exact causal Lagrangian L(x_i,x_j) for n = 1. */
    public Rational lagrangian(int i, int j) {
        Rational trace = pairTrace(i,j);
        Rational determinant = pairDeterminant(i,j);
        Rational discriminant = trace.multiply(trace)
                .add(determinant.multiply(Rational.of(4)).negate());
        if (discriminant.signum() < 0) return Rational.ZERO;
        if (determinant.signum() >= 0) {
            return discriminant.divide(Rational.of(2));
        }
        return trace.multiply(trace).divide(Rational.of(2));
    }

    /**
     * Sum of |lambda|^2 over the two eigenvalues of xy, i.e. Tr(|(xy)^2|).
     *
     * <p>For a 2x2 matrix with trace T and determinant D the eigenvalues are real when
     * T^2 - 4D &gt;= 0, and then the sum of squared moduli is T^2 - 2D. When
     * T^2 - 4D &lt; 0 the eigenvalues are a complex conjugate pair lambda, conj(lambda)
     * with |lambda|^2 = D, so the sum is 2D. Using T^2 - 2D in that branch would give
     * a negative and therefore meaningless value.</p>
     */
    public Rational spectralWeightSquared(int i, int j) {
        Rational trace = pairTrace(i,j);
        Rational determinant = pairDeterminant(i,j);
        Rational discriminant = trace.multiply(trace)
                .add(determinant.multiply(Rational.of(4)).negate());
        if (discriminant.signum() < 0) return determinant.multiply(Rational.of(2));
        return trace.multiply(trace).add(determinant.multiply(Rational.of(2)).negate());
    }

    /** Square of the spectral weight |xy|: (sum_a |lambda_a|)^2.
     * Distinct from spectralWeightSquared(), which retains the legacy sum of
     * squared moduli |(xy)^2|. For valid n=1 support det(xy)>=0.
     */
    public Rational spectralWeightSumSquared(int i, int j) {
        Rational traceSquared = pairTrace(i,j).pow(2);
        Rational determinant = pairDeterminant(i,j);
        Rational discriminant = traceSquared.subtract(determinant.multiply(Rational.of(4)));
        if (discriminant.signum() < 0) return determinant.multiply(Rational.of(4));
        if (determinant.signum() < 0) return discriminant;
        return traceSquared;
    }

    /** The causal action for the discrete measure rho = sum_i w_i delta_{x_i}. */
    public Rational action() {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                sum = sum.add(weights.get(i).multiply(weights.get(j)).multiply(lagrangian(i, j)));
            }
        }
        return sum;
    }

    /** The boundedness functional T(rho) = sum_ij w_i w_j |x_i x_j|^2. */
    public Rational boundednessFunctional() {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                sum = sum.add(weights.get(i).multiply(weights.get(j)).multiply(spectralWeightSumSquared(i, j)));
            }
        }
        return sum;
    }

    /** The trace constraint integrand sum_i w_i tr(x_i). */
    public Rational traceConstraintValue() {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < size(); i++) sum = sum.add(weights.get(i).multiply(hermitianOperator(i).trace().real));
        return sum;
    }

    /** Exact PSD rank<=1 moment lower bound; see RANK_ONE_MINIMUM_AND_EL_055.md.
     * Columns: V,T,M,S,lower,traceVarianceGap,firstMomentGap,isotropyGap,residual.
     * Zero-mass atoms do not restrict the measure's support subclass.
     */
    public RationalMatrix rankOneMomentCertificate() {
        Rational v=Rational.ZERO,t=Rational.ZERO,mass2=Rational.ZERO;
        Rational m1=Rational.ZERO,m2=Rational.ZERO,q11=Rational.ZERO,q12=Rational.ZERO,q22=Rational.ZERO;
        for(int i=0;i<size();i++) {
            Rational w=weight(i); if(w.signum()==0) continue;
            RationalMatrix x=operator(i); Rational ti=x.trace();
            if(x.determinant().signum()!=0 || ti.signum()<0)
                throw mathematics.core.MathFailure.invalid("Certificate requires PSD rank<=1 positive-weight support");
            Rational a=x.get(0,0).subtract(x.get(1,1)),b=x.get(0,1).multiply(Rational.of(2));
            v=v.add(w); t=t.add(w.multiply(ti)); mass2=mass2.add(w.multiply(ti.pow(2)));
            m1=m1.add(w.multiply(ti).multiply(a)); m2=m2.add(w.multiply(ti).multiply(b));
            q11=q11.add(w.multiply(a.pow(2))); q12=q12.add(w.multiply(a).multiply(b)); q22=q22.add(w.multiply(b.pow(2)));
        }
        Rational lower=t.pow(4).divide(v.pow(2)).multiply(Rational.of(3,16));
        Rational variance=mass2.pow(2).subtract(t.pow(4).divide(v.pow(2))).multiply(Rational.of(3,16));
        Rational mean=m1.pow(2).add(m2.pow(2)).divide(Rational.of(4));
        Rational half=mass2.divide(Rational.of(2));
        Rational iso=q11.subtract(half).pow(2).add(q22.subtract(half).pow(2)).add(q12.pow(2).multiply(Rational.of(2))).divide(Rational.of(8));
        Rational s=action(),residual=s.subtract(lower).subtract(variance).subtract(mean).subtract(iso);
        if(residual.signum()!=0 || variance.signum()<0 || mean.signum()<0 || iso.signum()<0)
            throw new IllegalStateException("Rank-one moment identity failed");
        return new RationalMatrix(new Rational[][]{{v,t,mass2,s,lower,variance,mean,iso,residual}});
    }

    /** Four rational noncommuting projectors attain the real rank-one bound.
     * V>0,T>=0; this does NOT assert a full indefinite/complex CFS minimum.
     */
    public static FiniteCausalFermionSystem rankOneMinimum(Rational volume,Rational trace) {
        if(volume.signum()<=0 || trace.signum()<0)
            throw mathematics.core.MathFailure.invalid("Require V>0,T>=0");
        Rational scale=trace.divide(volume),h=scale.divide(Rational.of(2)),z=Rational.ZERO;
        List<RationalMatrix> xs=Arrays.asList(
            new RationalMatrix(new Rational[][]{{scale,z},{z,z}}),
            new RationalMatrix(new Rational[][]{{z,z},{z,scale}}),
            new RationalMatrix(new Rational[][]{{h,h},{h,h}}),
            new RationalMatrix(new Rational[][]{{h,h.negate()},{h.negate(),h}}));
        return of(xs,Arrays.asList(volume.divide(Rational.of(4)),volume.divide(Rational.of(4)),volume.divide(Rational.of(4)),volume.divide(Rational.of(4))));
    }

    /** For a normalized rank-one minimum (V=T=1), evaluate [U(x),ell(x),SOS residual]
     * on ANY real-symmetric admissible n=1 insertion. First variation, not full stability.
     */
    public RationalMatrix rankOneSupportingPotential(RationalMatrix x) {
        RationalMatrix cert=rankOneMomentCertificate();
        if(!cert.get(0,0).equals(Rational.ONE) || !cert.get(0,1).equals(Rational.ONE)
                || !cert.get(0,3).equals(cert.get(0,4)))
            throw mathematics.core.MathFailure.invalid("Supporting potential requires normalized attaining rank-one measure");
        List<RationalMatrix> xs=new ArrayList<>(operators()); xs.add(x);
        List<Rational> ws=new ArrayList<>(weights); ws.add(Rational.ZERO);
        FiniteCausalFermionSystem extended=of(xs,ws); Rational u=Rational.ZERO;
        for(int i=0;i<size();i++) u=u.add(weight(i).multiply(extended.lagrangian(i,size())));
        Rational ell=u.subtract(x.trace().multiply(Rational.of(3,8))).add(Rational.of(3,16));
        Rational sos=x.trace().subtract(Rational.ONE).pow(2).multiply(Rational.of(3,16)).subtract(x.determinant().divide(Rational.of(4)));
        Rational residual=ell.subtract(sos);
        if(residual.signum()!=0 || ell.signum()<0) throw new IllegalStateException("Supporting EL identity failed");
        return new RationalMatrix(new Rational[][]{{u,ell,residual}});
    }

    public boolean everyTermIsNonNegative() {
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                if (lagrangian(i, j).signum() < 0) return false;
            }
        }
        return true;
    }

    public enum CausalType { SPACELIKE, TIMELIKE, LIGHTLIKE }

    /**
     * Causal relation in the spectral sense. For 2x2 operators lightlike separation
     * cannot occur: a non-real conjugate pair has equal modulus, hence is spacelike.
     */
    public CausalType causalType(int i, int j) {
        Rational value = lagrangian(i, j);
        return value.signum() == 0 ? CausalType.SPACELIKE : CausalType.TIMELIKE;
    }

    public int spacelikePairCount() {
        int count = 0;
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                if (lagrangian(i, j).signum() == 0) count++;
            }
        }
        return count;
    }

    /**
     * A small model with non-commuting operators and both spacelike and timelike pairs.
     * All data are exact rationals; no measured quantity enters.
     */
    public static FiniteCausalFermionSystem example() {
        List<RationalMatrix> operators = new ArrayList<RationalMatrix>();
        operators.add(matrix(2, 0, 0, -1));                    // diag(2,-1)
        operators.add(matrix(1, 0, 0, -1));                    // diag(1,-1)
        operators.add(matrix(1, Rational.of(1, 10), Rational.of(1, 10), -1)); // indefinite, non-commuting
        operators.add(matrix(0, 1, 1, 0));                     // sigma_x
        operators.add(matrix(3, 0, 0, -1));                    // diag(3,-1)
        List<Rational> weights = new ArrayList<Rational>();
        Rational fifth = Rational.of(1, 5);
        for (int i = 0; i < operators.size(); i++) weights.add(fifth);
        return of(operators, weights);
    }

    private static RationalMatrix matrix(long a, long b, long c, long d) {
        return new RationalMatrix(new Rational[][]{
                {Rational.of(a), Rational.of(b)},
                {Rational.of(c), Rational.of(d)}
        });
    }

    private static RationalMatrix matrix(long a, Rational b, Rational c, long d) {
        return new RationalMatrix(new Rational[][]{
                {Rational.of(a), b},
                {c, Rational.of(d)}
        });
    }

    /** Exposed for diagnostics. */
    public List<String> descriptions() {
        List<String> result = new ArrayList<String>();
        for (RationalMatrix operator : operators()) {
            result.add("tr=" + operator.trace() + ", det=" + operator.determinant());
        }
        return Collections.unmodifiableList(result);
    }

    static List<RationalMatrix> unmodifiable(List<RationalMatrix> values) {
        return Collections.unmodifiableList(new ArrayList<RationalMatrix>(values));
    }

    static List<Rational> weightsOf(Rational... values) {
        return Collections.unmodifiableList(Arrays.asList(values));
    }
    /** Session 16, Tasks142/143/145 (P3,P6): MIRROR-MIXTURE ENERGY GAP of the actual n=1 Hermitian measure.
     * For any quadratic functional F(rho)=iint K drho drho: F((rho+conj rho)/2) = F(rho)/2+F(conj rho)/2 - Q_F/4 with
     * Q_F = iint K d(rho-conj rho)^2 = 2F(rho)+2F(conj rho)-4F(mix). Since L and |xy|^2 are conjugation invariant
     * (spectrum of conj(x)conj(y) is the conjugate spectrum), F(conj rho)=F(rho) for EVERY spin dimension.
     * Definition (unchanged sign convention): Q_S = 2S(rho)+2S(conj rho)-4S(mix) = S(rho-conj rho), mix=(rho+conj rho)/2.
     * Lemma (P4, corrected in Sessions 17/18): if rho minimises S over a convex admissible class containing mix and S(rho)=S(conj rho),
     * then S(mix) >= S(rho) gives Q_S = 4(S(rho)-S(mix)) <= 0; the minimiser is ENERGETICALLY chiral (the mirror mixture is strictly
     * worse, strict Z2 breaking) iff Q_S < 0; Q_S = 0 is the degenerate case (e.g. conj rho = rho). Any rho with Q_S > 0 is NOT a
     * minimiser in such a class (its mirror mixture has strictly lower action). Boundedness compatibility (Session 18, P4 for this
     * n=1 C^2 implementation): pairwise B(x,y)-B(x,conj y) = 2[L(x,y)-L(x,conj y)], hence Q_B = 2 Q_S EXACTLY and
     * B(mix) = B - Q_S/2. So the mixture is admissible under an ACTIVE boundedness constraint iff Q_S >= 0: the Session 17 claim
     * "the boundedness kernel is PSD, so the mixture is admissible" is false exactly in the chiral case Q_S < 0. With a Lagrange
     * multiplier (kappa-action S + kappa B, no constraint) Q = (1+2 kappa) Q_S and the lemma applies unchanged.
     * (Session 16 stated "Q_S >= 0 / Q_S > 0"; that sign was wrong.) Rows: [S, S(conj), S(mix), Q_S, flag S=S(conj)];
     * [B, B(conj), B(mix), Q_B, flag B=B(conj)]. */
    public RationalMatrix hermitianMirrorEnergyGap() {
        FiniteCausalFermionSystem c=hermitianComplexConjugate();
        List<ComplexRationalMatrix> xs=new ArrayList<>(); List<Rational> ws=new ArrayList<>();
        for(int k=0;k<size();k++) { xs.add(hermitianOperator(k)); ws.add(weight(k).divide(Rational.of(2))); }
        for(int k=0;k<c.size();k++) { xs.add(c.hermitianOperator(k)); ws.add(c.weight(k).divide(Rational.of(2))); }
        FiniteCausalFermionSystem mix=ofHermitian(xs,ws);
        Rational s=action(),sc=c.action(),sm=mix.action(),b=boundednessFunctional(),bc=c.boundednessFunctional(),bm=mix.boundednessFunctional(),two=Rational.of(2),four=Rational.of(4);
        return new RationalMatrix(new Rational[][]{
            {s,sc,sm,s.multiply(two).add(sc.multiply(two)).subtract(sm.multiply(four)),s.equals(sc)?Rational.ONE:Rational.ZERO},
            {b,bc,bm,b.multiply(two).add(bc.multiply(two)).subtract(bm.multiply(four)),b.equals(bc)?Rational.ONE:Rational.ZERO}});
    }
}
