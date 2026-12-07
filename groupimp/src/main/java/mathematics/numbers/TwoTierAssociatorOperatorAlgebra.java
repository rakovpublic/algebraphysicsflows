package mathematics.numbers;

import mathematics.linear.RationalHomogeneousSystem;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** Exact full-Q tensor stabilizer calculation for the actual 128-coordinate boundary.
 * Ordinary derivations and derivations of the ternary associator are different systems.
 * The signed XOR grading is checked against EVERY basis product before using it.
 * End(A) is the direct sum of shifts X(e_i)=x_i e_(i xor s); each defining
 * equation is homogeneous in the shift. Thus solving every shift loses no operators.
 *
 * Equations are streamed. A constraint is omitted ONLY when all current exact
 * nullspace directions satisfy it; subsequent kernels are smaller. Integer-scaled
 * certificates accelerate these checks without floating point or modular guesses.
 */
public final class TwoTierAssociatorOperatorAlgebra implements Serializable {
    private static final long serialVersionUID=1L;
    private final int n=TwoTierAlgebra.DIMENSION;
    private transient Model associatorModel,derivationModel,intersectionModel;
    private transient Boolean associatorLieClosed,ordinaryLieClosed;
    private transient byte[] associators;
    private static final class Direction {
        final int shift; final Rational[] values;
        Direction(int shift,RationalVector vector) {
            this.shift=shift; values=new Rational[vector.dimension()];
            for(int i=0;i<values.length;i++) values[i]=vector.get(i);
        }
    }
    private static final class Model {
        final List<Direction> directions=new ArrayList<>();
        final List<RationalMatrix> matrices=new ArrayList<>();
        final RationalHomogeneousSystem[] systems;
        Model(int n) { systems=new RationalHomogeneousSystem[n]; }
    }
    /** An exact integer multiple of a rational vector; long fast path has a proven bound. */
    private static final class Certificate {
        final long[] small; final BigInteger[] large;
        Certificate(RationalVector vector) {
            BigInteger lcm=BigInteger.ONE;
            for(int i=0;i<vector.dimension();i++) { BigInteger d=vector.get(i).denominator(); lcm=lcm.divide(lcm.gcd(d)).multiply(d); }
            BigInteger[] scaled=new BigInteger[vector.dimension()]; boolean fits=true;
            for(int i=0;i<scaled.length;i++) {
                scaled[i]=vector.get(i).numerator().multiply(lcm.divide(vector.get(i).denominator()));
                if(scaled[i].abs().bitLength()>59) fits=false;
            }
            if(fits) { small=new long[scaled.length]; for(int i=0;i<small.length;i++) small[i]=scaled[i].longValueExact(); large=null; }
            else { small=null; large=scaled; }
        }
        boolean satisfies(int[] index,int[] coefficient) {
            if(small!=null) {
                long sum=0; for(int j=0;j<index.length;j++) sum+=coefficient[j]*small[index[j]];
                return sum==0; // <= four terms, coefficients at most 2, entries < 2^59
            }
            BigInteger sum=BigInteger.ZERO;
            for(int j=0;j<index.length;j++) sum=sum.add(large[index[j]].multiply(BigInteger.valueOf(coefficient[j])));
            return sum.signum()==0;
        }
    }
    private static final class Constraints {
        final RationalHomogeneousSystem system;
        List<Certificate> candidates;
        Constraints(int n) { system=new RationalHomogeneousSystem(n); refresh(); }
        void refresh() { candidates=new ArrayList<>(); for(RationalVector v:system.nullspace()) candidates.add(new Certificate(v)); }
        void accept(int[] index,int[] coefficient,int n) {
            for(Certificate c:candidates) if(!c.satisfies(index,coefficient)) {
                Rational[] row=new Rational[n]; Arrays.fill(row,Rational.ZERO);
                for(int j=0;j<index.length;j++) row[index[j]]=row[index[j]].add(Rational.of(coefficient[j]));
                if(!system.add(row)) throw new IllegalStateException("Independent-constraint certificate mismatch");
                refresh(); return;
            }
        }
        boolean fullRank() { return candidates.isEmpty(); }
    }
    private void prepare() {
        if(associators!=null) return;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++)
            if(TwoTierAlgebra.productBasisIndex(i,j)!=(i^j)) throw new IllegalStateException("XOR optimization is invalid for this multiplication table");
        associators=new byte[n*n*n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++)
            associators[(i*n+j)*n+k]=(byte)(sign(i,j)*sign(i^j,k)-sign(j,k)*sign(i,j^k));
    }
    private int sign(int i,int j) { return TwoTierAlgebra.productBasisSign(i,j); }
    private int a(int i,int j,int k) { return associators[(i*n+j)*n+k]; }
    private Model compute(boolean binary,boolean ternary) {
        prepare(); Model model=new Model(n);
        for(int s=0;s<n;s++) {
            Constraints constraints=new Constraints(n);
            int[] index=new int[ternary?4:3], coefficient=new int[index.length];
            if(binary) {
                int[] bi=new int[3],bc=new int[3];
                outer:for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
                    bi[0]=i^j; bi[1]=i; bi[2]=j;
                    bc[0]=sign(i,j); bc[1]=-sign(i^s,j); bc[2]=-sign(i,j^s);
                    constraints.accept(bi,bc,n);
                    if(constraints.fullRank()) break outer;
                }
            }
            if(ternary && !constraints.fullRank()) {
                outer:for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) {
                    index[0]=i^j^k; index[1]=i; index[2]=j; index[3]=k;
                    coefficient[0]=a(i,j,k); coefficient[1]=-a(i^s,j,k);
                    coefficient[2]=-a(i,j^s,k); coefficient[3]=-a(i,j,k^s);
                    constraints.accept(index,coefficient,n);
                    if(constraints.fullRank()) break outer;
                }
            }
            model.systems[s]=constraints.system;
            for(RationalVector v:constraints.system.nullspace()) {
                Direction d=new Direction(s,v); model.directions.add(d); model.matrices.add(matrix(d));
            }
        }
        return model;
    }
    private RationalMatrix matrix(Direction d) {
        Rational[][] m=new Rational[n][n]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<n;i++) m[i^d.shift][i]=d.values[i];
        return new RationalMatrix(m);
    }
    private synchronized Model associatorModel() { if(associatorModel==null) associatorModel=compute(false,true); return associatorModel; }
    private synchronized Model derivationModel() { if(derivationModel==null) derivationModel=compute(true,false); return derivationModel; }
    public List<RationalMatrix> solve() { return Collections.unmodifiableList(associatorModel().matrices); }
    public List<RationalMatrix> ordinaryDerivations() { return Collections.unmodifiableList(derivationModel().matrices); }
    /** Computes the combined system, rather than assuming equality of the spaces. */
    public synchronized List<RationalMatrix> intersectWithDerivations() {
        if(intersectionModel==null) intersectionModel=compute(true,true);
        return Collections.unmodifiableList(intersectionModel.matrices);
    }
    /** Basis of the associator IMAGE in A, not a list of operator matrices. */
    public List<RationalMatrix> getAssociatorBasis() {
        prepare(); boolean[] seen=new boolean[n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) if(a(i,j,k)!=0) seen[i^j^k]=true;
        List<RationalMatrix> result=new ArrayList<>();
        for(int i=0;i<n;i++) if(seen[i]) {
            Rational[][] v=new Rational[n][1]; for(int r=0;r<n;r++) v[r][0]=r==i?Rational.ONE:Rational.ZERO;
            result.add(new RationalMatrix(v));
        }
        return Collections.unmodifiableList(result);
    }
    /** Common radical of the ternary tensor: associator vanishes with this vector
     * in ANY slot. XOR support makes distinct input coordinates independent for
     * each fixed pair, so checking each basis coordinate is complete over Q.
     */
    private boolean[] associatorRadicalCoordinates() {
        prepare(); boolean[] radical=new boolean[n]; Arrays.fill(radical,true);
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) if(a(i,j,k)!=0) {
            radical[i]=false; radical[j]=false; radical[k]=false;
        }
        return radical;
    }
    public RationalMatrix associatorRadicalProjector() {
        boolean[] radical=associatorRadicalCoordinates(); Rational[][] p=new Rational[n][n];
        for(Rational[] row:p) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<n;i++) if(radical[i]) p[i][i]=Rational.ONE;
        return new RationalMatrix(p);
    }
    /** Exact finite certificate for stab(associator) = gl(radical) direct-sum
     * the restriction of ordinary Der(A) to the associator image.
     * Does not assume a radical or a stabilizer dimension in advance.
     * Returns rows [radDim,imageDim,radDim^2,ternaryDim] and
     * [ordinaryDim,restrictionRank,radDim+imageDim,radDim^2+ordinaryDim].
     * Fails rather than naming a Lie decomposition if any hypothesis is false.
     */
    public RationalMatrix associatorSplittingCertificate() {
        boolean[] radical=associatorRadicalCoordinates(),image=new boolean[n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++) if(a(i,j,k)!=0) image[i^j^k]=true;
        int rdim=0,wdim=0;
        for(int i=0;i<n;i++) {
            if(radical[i]==image[i]) throw mathematics.core.MathFailure.undefined("Radical and image do not give complementary coordinate spaces");
            if(radical[i]) rdim++; if(image[i]) wdim++;
        }
        Model ordinary=derivationModel(); int dim=ordinary.directions.size();
        if(dim==0) throw mathematics.core.MathFailure.undefined("Zero ordinary space requires a separate zero-column certificate");
        RationalHomogeneousSystem rank=new RationalHomogeneousSystem(dim);
        outer:for(int c=0;c<n;c++) if(image[c]) for(int r=0;r<n;r++) if(image[r]) {
            Rational[] row=new Rational[dim];
            for(int k=0;k<dim;k++) { Direction d=ordinary.directions.get(k); row[k]=(c^d.shift)==r?d.values[c]:Rational.ZERO; }
            rank.add(row); if(rank.rank()==dim) break outer;
        }
        int ternary=solve().size();
        if(rank.rank()!=dim || ternary!=rdim*rdim+dim)
            throw mathematics.core.MathFailure.undefined("Restriction faithfulness or complementary stabilizer dimension failed");
        // Image and common radical are characteristic for tensor derivations.
        // On the radical every endomorphism is free; ordinary derivations restrict
        // injectively to the image. Equal dimensions prove surjectivity there.
        return new RationalMatrix(new Rational[][]{
                {Rational.of(rdim),Rational.of(wdim),Rational.of(rdim*rdim),Rational.of(ternary)},
                {Rational.of(dim),Rational.of(rank.rank()),Rational.of(rdim+wdim),Rational.of(rdim*rdim+dim)}});
    }
    /** Compact coordinate-metric, central-J-linear operators on the common
     * associator radical, zero on its complementary image. If graded=true,
     * also preserve the crossed-product even/odd grading. These are ternary
     * symmetries, NOT binary-product symmetries or selected gauge generators.
     * The basis is u(r/2), or u(r_even/2)+u(r_odd/2), after real extension.
     */
    public List<RationalMatrix> compactRadicalOperators(boolean graded) {
        boolean[] rad=associatorRadicalCoordinates();
        List<Integer> axes=new ArrayList<>();
        for(int i=0;i<n;i+=2) {
            if(rad[i]!=rad[i+1]) throw new IllegalStateException("Central complex phase does not preserve radical");
            if(rad[i]) axes.add(i);
        }
        // No nonzero associator output may lie in N; verify the support theorem.
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<n;k++)
            if(a(i,j,k)!=0 && rad[i^j^k]) throw new IllegalStateException("Associator image meets radical");
        List<RationalMatrix> out=new ArrayList<>();
        for(int a:axes) {
            Rational[][] phase=blank();phase[a+1][a]=Rational.ONE;phase[a][a+1]=Rational.of(-1);out.add(new RationalMatrix(phase));
        }
        for(int a:axes) for(int b:axes) if(a<b && (!graded || a/64==b/64)) {
            Rational[][] x=blank(),y=blank();
            x[a][b]=Rational.ONE;x[a+1][b+1]=Rational.ONE;x[b][a]=Rational.of(-1);x[b+1][a+1]=Rational.of(-1);
            y[a+1][b]=Rational.ONE;y[a][b+1]=Rational.of(-1);y[b+1][a]=Rational.ONE;y[b][a+1]=Rational.of(-1);
            out.add(new RationalMatrix(x));out.add(new RationalMatrix(y));
        }
        return Collections.unmodifiableList(out);
    }
    private Rational[][] blank() { Rational[][] a=new Rational[n][n];for(Rational[] r:a) Arrays.fill(r,Rational.ZERO);return a; }
    /** First exact native binary Leibniz witness [input_i,input_j,output,residual].
     * [-1,-1,-1,0] means all native basis pairs passed, not an unchecked assertion.
     */
    public RationalMatrix firstBinaryLeibnizDefect(RationalMatrix x) {
        prepare();
        if(x.rows()!=n || x.columns()!=n) throw mathematics.core.MathFailure.invalid("128x128 operator required");
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int r=0;r<n;r++) {
            Rational v=x.get(r,i^j).multiply(Rational.of(sign(i,j)));
            // XOR multiplication determines the unique potentially contributing coordinate.
            int k=r^j;v=v.subtract(x.get(k,i).multiply(Rational.of(sign(k,j))));
            k=r^i;v=v.subtract(x.get(k,j).multiply(Rational.of(sign(i,k))));
            if(v.signum()!=0) return new RationalMatrix(new Rational[][]{{Rational.of(i),Rational.of(j),Rational.of(r),v}});
        }
        return new RationalMatrix(new Rational[][]{{Rational.of(-1),Rational.of(-1),Rational.of(-1),Rational.ZERO}});
    }
    /** Constructive binary recovery of every common-associator-radical axis
     * from two axes in its complementary image. Rows [c,i,j,sign] certify
     * e_i e_j = sign e_c. Failure is explicit if this carrier loses the property.
     * For X=P_N X P_N, the Leibniz defect on this pair is sign X(e_c).
     * Consequently the FULL End(N) defect map is injective, not just each tested
     * compact basis direction. Also any binary automorphism fixing W pointwise
     * fixes N pointwise, including disconnected automorphisms.
     */
    public RationalMatrix radicalProductRecoveryCertificate() {
        boolean[] radical=associatorRadicalCoordinates();List<Rational[]> rows=new ArrayList<>();
        for(int c=0;c<n;c++) if(radical[c]) {
            boolean found=false;
            for(int i=0;i<n;i++) if(!radical[i]) {
                int j=i^c;
                if(!radical[j]) { rows.add(new Rational[]{Rational.of(c),Rational.of(i),Rational.of(j),Rational.of(sign(i,j))});found=true;break; }
            }
            if(!found) throw mathematics.core.MathFailure.undefined("Radical axis has no certified product of image axes");
        }
        if(rows.isEmpty()) throw mathematics.core.MathFailure.undefined("Empty radical requires a separate empty certificate");
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** Defect columns at the certified W x W recovery pairs, multiplied by the
     * product sign. Returns exactly the radical columns of X and verifies this
     * equality from the native binary rule. Domain is X=P_N X P_N only.
     */
    public RationalMatrix radicalBinaryDefectRecovery(RationalMatrix x) {
        boolean[] radical=associatorRadicalCoordinates();
        if(x.rows()!=n || x.columns()!=n) throw mathematics.core.MathFailure.invalid("128x128 operator required");
        for(int r=0;r<n;r++) for(int c=0;c<n;c++)
            if((!radical[r] || !radical[c]) && x.get(r,c).signum()!=0)
                throw mathematics.core.MathFailure.invalid("Operator must be supported N to N and vanish on W");
        RationalMatrix pairs=radicalProductRecoveryCertificate();Rational[][] out=new Rational[n][pairs.rows()];
        for(int k=0;k<pairs.rows();k++) {
            int c=pairs.get(k,0).numerator().intValueExact(),i=pairs.get(k,1).numerator().intValueExact(),j=pairs.get(k,2).numerator().intValueExact();
            for(int r=0;r<n;r++) {
                Rational defect=x.get(r,i^j).multiply(Rational.of(sign(i,j)))
                        .subtract(x.get(r^j,i).multiply(Rational.of(sign(r^j,j))))
                        .subtract(x.get(r^i,j).multiply(Rational.of(sign(i,r^i))));
                out[r][k]=defect.multiply(pairs.get(k,3));
                if(!out[r][k].equals(x.get(r,c))) throw new IllegalStateException("Binary defect recovery failed");
            }
        }
        return new RationalMatrix(out);
    }
    public int getDimension() { return solve().size(); }
    public boolean preservesAssociator(RationalMatrix x) { return contains(associatorModel(),x); }
    public boolean isOrdinaryDerivation(RationalMatrix x) { return contains(derivationModel(),x); }
    private boolean contains(Model model,RationalMatrix x) {
        if(x.rows()!=n || x.columns()!=n) return false;
        for(int s=0;s<n;s++) {
            Rational[] v=new Rational[n]; for(int i=0;i<n;i++) v[i]=x.get(i^s,i);
            if(!model.systems[s].annihilates(v)) return false;
        }
        return true;
    }
    /** Exact bracket membership in a space whose full defining equations were solved. */
    public synchronized boolean isLieClosed() {
        if(associatorLieClosed==null) associatorLieClosed=lieClosed(associatorModel());
        return associatorLieClosed;
    }
    public synchronized boolean areOrdinaryDerivationsLieClosed() {
        if(ordinaryLieClosed==null) ordinaryLieClosed=lieClosed(derivationModel());
        return ordinaryLieClosed;
    }
    private boolean lieClosed(Model model) {
        for(Direction x:model.directions) for(Direction y:model.directions) {
            Rational[] bracket=new Rational[n];
            for(int i=0;i<n;i++) bracket[i]=y.values[i].multiply(x.values[i^y.shift]).subtract(x.values[i].multiply(y.values[i^x.shift]));
            if(!model.systems[x.shift^y.shift].annihilates(bracket)) return false;
        }
        return true;
    }
}
