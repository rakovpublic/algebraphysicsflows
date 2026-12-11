package mathematics.numbers;

import mathematics.linear.RationalAffineSpace;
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
    /** Rank of the projection of a model onto the mixed N<->W coordinate blocks.
     * Zero exactly when every operator in the model is block-diagonal for N/W. */
    private int mixedProjectionRank(Model model) {
        boolean[] rad=associatorRadicalCoordinates();
        List<int[]> mixed=new ArrayList<>();
        for(int s=0;s<n;s++) for(int c=0;c<n;c++) if(rad[c]!=rad[c^s]) mixed.add(new int[]{s,c});
        if(mixed.isEmpty()) return 0;
        Rational[][] m=new Rational[mixed.size()][model.directions.size()];
        for(int r=0;r<mixed.size();r++) for(int k=0;k<model.directions.size();k++) {
            Direction d=model.directions.get(k);
            m[r][k]=d.shift==mixed.get(r)[0]?d.values[mixed.get(r)[1]]:Rational.ZERO;
        }
        return new RationalMatrix(m).rank();
    }
    /** The coordinate-skew subspace of one shift, written as full 128-coordinate
     * shift vectors x with X[r,c]=x[c] at r=c^shift. The condition is
     * x[r]+x[r^shift]=0 for every column r. */
    private List<Rational[]> skewVectors(int shift,List<Direction> dirs) {
        int d=dirs.size();
        Rational[][] rows=new Rational[n][d];int rr=0;
        for(int r=0;r<n;r++) {
            boolean nz=false;
            for(int k=0;k<d;k++){rows[rr][k]=dirs.get(k).values[r].add(dirs.get(k).values[r^shift]);if(rows[rr][k].signum()!=0)nz=true;}
            if(nz)rr++;
        }
        List<Rational[]> out=new ArrayList<>();
        if(rr==0) {
            for(Direction direction:dirs) out.add(direction.values);
            return out;
        }
        for(RationalVector coefficient:new RationalMatrix(Arrays.copyOf(rows,rr)).nullspace()) {
            Rational[] x=new Rational[n];Arrays.fill(x,Rational.ZERO);
            for(int k=0;k<d;k++){Rational t=coefficient.get(k);if(t.signum()!=0)for(int i=0;i<n;i++)x[i]=x[i].add(t.multiply(dirs.get(k).values[i]));}
            out.add(x);
        }
        return out;
    }
    /** Dimension of the coordinate-metric skew-adjoint (compact) subspace of a model.
     * For each shift the condition is x_s[r]+x_s[r^s]=0 on the solution space. */
    private int skewDimension(Model model) {
        Map<Integer,List<Direction>> byShift=new TreeMap<>();
        for(Direction d:model.directions) byShift.computeIfAbsent(d.shift,k->new ArrayList<>()).add(d);
        int total=0;
        for(Map.Entry<Integer,List<Direction>> e:byShift.entrySet()) total+=skewVectors(e.getKey(),e.getValue()).size();
        return total;
    }
    /** Row [dim, mixedProjectionRank, coordinateSkewDim] for the binary derivations.
     * mixedProjectionRank=0 means NO derivation has an N->W or W->N component. */
    public RationalMatrix binaryStructureCertificate() {
        Model model=derivationModel();
        return new RationalMatrix(new Rational[][]{{Rational.of(model.directions.size()),
                Rational.of(mixedProjectionRank(model)),Rational.of(skewDimension(model))}});
    }
    /** Row [dim, mixedProjectionRank, coordinateSkewDim] for the ternary
     * associator stabilizer. Zero mixed rank means no ternary stabilizer mixes N and W. */
    public RationalMatrix ternaryStructureCertificate() {
        Model model=associatorModel();
        return new RationalMatrix(new Rational[][]{{Rational.of(model.directions.size()),
                Rational.of(mixedProjectionRank(model)),Rational.of(skewDimension(model))}});
    }
    private static int rankOfRows(List<Rational[]> rows,int width) {
        return rows.isEmpty()?0:new RationalMatrix(rows.toArray(new Rational[0][])).rank();
    }
    /** Exact rational congruence inertia (positive,negative,zero) of a symmetric matrix. */
    private static int[] inertia(Rational[][] source) {
        int size=source.length;Rational[][] a=new Rational[size][];
        for(int i=0;i<size;i++) a[i]=source[i].clone();
        int positive=0,negative=0,zero=0,i=0;
        while(i<size) {
            int pivot=-1;
            for(int r=i;r<size;r++) if(a[r][r].signum()!=0){pivot=r;break;}
            if(pivot<0) {
                boolean found=false;
                for(int r=i;r<size&&!found;r++) for(int c=i;c<size;c++) if(a[r][c].signum()!=0) {
                    if(r!=i){Rational[] tmp=a[i];a[i]=a[r];a[r]=tmp;for(Rational[] row:a){Rational x=row[i];row[i]=row[r];row[r]=x;}}
                    if(c!=i){Rational[] tmp=a[i];a[i]=a[c];a[c]=tmp;for(Rational[] row:a){Rational x=row[i];row[i]=row[c];row[c]=x;}}
                    pivot=i;found=true;break;
                }
                if(!found){zero+=size-i;break;}
            }
            Rational d=a[i][i];
            if(d.signum()>0) positive++; else if(d.signum()<0) negative++; else zero++;
            for(int r=i+1;r<size;r++) if(a[r][i].signum()!=0) {
                Rational f=a[r][i].divide(d);
                for(int c=i;c<size;c++) a[r][c]=a[r][c].subtract(f.multiply(a[i][c]));
            }
            for(int r=i+1;r<size;r++) for(int c=i+1;c<size;c++) a[c][r]=a[r][c];
            i++;
        }
        return new int[]{positive,negative,zero};
    }
    /** Row [dim,closed,derivedDim,centerDim,killingPositive,killingNegative,killingZero]
     * for the coordinate-skew (compact-type) binary derivation subspace. The structure
     * constants are recomputed from the native shift formula. For the 128-dimensional
     * Two-Tier boundary the result is [13,1,12,1,0,12,1]: a closed compact-type Lie
     * subalgebra of dimension 13 with 12-dimensional negative-definite derived algebra.
     * Dimension alone then forces the abstract semisimple type su(2)^4, so the result is
     * u(1)+su(2)^4 abstractly; this is not a physical gauge-group identification. */
    public RationalMatrix compactDerivationStructureCertificate() {
        Model model=derivationModel();
        Map<Integer,List<Direction>> byShift=new TreeMap<>();
        for(Direction d:model.directions) byShift.computeIfAbsent(d.shift,k->new ArrayList<>()).add(d);
        Map<Integer,List<Rational[]>> skew=new TreeMap<>();
        for(Map.Entry<Integer,List<Direction>> e:byShift.entrySet()) {
            List<Rational[]> value=skewVectors(e.getKey(),e.getValue());
            if(!value.isEmpty()) skew.put(e.getKey(),value);
        }
        List<int[]> index=new ArrayList<>();int[][] position=new int[n][];
        for(Map.Entry<Integer,List<Rational[]>> e:skew.entrySet()) {
            position[e.getKey()]=new int[e.getValue().size()];
            for(int k=0;k<e.getValue().size();k++){position[e.getKey()][k]=index.size();index.add(new int[]{e.getKey(),k});}
        }
        int q=index.size();
        if(q==0) return new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
        Map<Integer,RationalMatrix> gram=new HashMap<>();
        for(Map.Entry<Integer,List<Rational[]>> e:skew.entrySet()) {
            List<Rational[]> basis=e.getValue();int d=basis.size();Rational[][] g=new Rational[d][d];
            for(int i=0;i<d;i++) for(int j=0;j<d;j++) {
                Rational sum=Rational.ZERO;
                for(int c=0;c<n;c++) sum=sum.add(basis.get(i)[c].multiply(basis.get(j)[c]));
                g[i][j]=sum;
            }
            gram.put(e.getKey(),new RationalMatrix(g));
        }
        Rational[][][] structure=new Rational[q][q][q];
        for(int k=0;k<q;k++) for(int i=0;i<q;i++) for(int j=0;j<q;j++) structure[k][i][j]=Rational.ZERO;
        boolean closed=true;
        for(int i=0;i<q;i++) for(int j=0;j<q;j++) {
            int t=index.get(i)[0],ki=index.get(i)[1],u=index.get(j)[0],kj=index.get(j)[1];
            Rational[] x=skew.get(t).get(ki),y=skew.get(u).get(kj);int w=t^u;
            Rational[] bracket=new Rational[n];
            for(int c=0;c<n;c++) bracket[c]=y[c].multiply(x[c^u]).subtract(x[c].multiply(y[c^t]));
            List<Rational[]> basis=skew.get(w);
            if(basis==null) {
                for(int c=0;c<n;c++) if(bracket[c].signum()!=0){closed=false;break;}
                continue;
            }
            int d=basis.size();Rational[] rhs=new Rational[d];
            for(int k=0;k<d;k++){Rational sum=Rational.ZERO;for(int c=0;c<n;c++)sum=sum.add(basis.get(k)[c].multiply(bracket[c]));rhs[k]=sum;}
            RationalAffineSpace solution=gram.get(w).solve(new RationalVector(rhs));
            if(solution.isEmpty()){closed=false;continue;}
            RationalVector value=solution.particular();
            for(int k=0;k<d;k++) structure[position[w][k]][i][j]=value.get(k);
        }
        if(!closed) return new RationalMatrix(new Rational[][]{{Rational.of(q),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO}});
        List<Rational[]> brackets=new ArrayList<>();
        for(int i=0;i<q;i++) for(int j=0;j<q;j++) {
            Rational[] row=new Rational[q];boolean nonzero=false;
            for(int k=0;k<q;k++){row[k]=structure[k][i][j];if(row[k].signum()!=0)nonzero=true;}
            if(nonzero) brackets.add(row);
        }
        int derived=rankOfRows(brackets,q);
        List<Rational[]> centerRows=new ArrayList<>();
        for(int j=0;j<q;j++) for(int k=0;k<q;k++) {
            Rational[] row=new Rational[q];boolean nonzero=false;
            for(int t=0;t<q;t++){row[t]=structure[k][t][j];if(row[t].signum()!=0)nonzero=true;}
            if(nonzero) centerRows.add(row);
        }
        int center=q-rankOfRows(centerRows,q);
        Rational[][] killing=new Rational[q][q];
        for(int a=0;a<q;a++) for(int b=0;b<q;b++) {
            Rational sum=Rational.ZERO;
            for(int p=0;p<q;p++) for(int r=0;r<q;r++) sum=sum.add(structure[p][a][r].multiply(structure[r][b][p]));
            killing[a][b]=sum;
        }
        int[] in=inertia(killing);
        return new RationalMatrix(new Rational[][]{{Rational.of(q),Rational.ONE,Rational.of(derived),Rational.of(center),
                Rational.of(in[0]),Rational.of(in[1]),Rational.of(in[2])}});
    }
    /** Row [dim,closed,derivedDim,centerDim,killingPositive,killingNegative,killingZero]
     * for a Lie algebra given by exact structure constants {@code structure[output][i][j]}. */
    private static RationalMatrix structureCertificate(int q, Rational[][][] structure, boolean closed) {
        if (!closed) return new RationalMatrix(new Rational[][]{{Rational.of(q), Rational.ZERO, Rational.ZERO, Rational.ZERO,
                Rational.ZERO, Rational.ZERO, Rational.ZERO}});
        List<Rational[]> brackets = new ArrayList<>();
        for (int i = 0; i < q; i++) for (int j = 0; j < q; j++) {
            Rational[] row = new Rational[q]; boolean nonzero = false;
            for (int k = 0; k < q; k++) { row[k] = structure[k][i][j]; if (row[k].signum() != 0) nonzero = true; }
            if (nonzero) brackets.add(row);
        }
        int derived = rankOfRows(brackets, q);
        List<Rational[]> centerRows = new ArrayList<>();
        for (int j = 0; j < q; j++) for (int k = 0; k < q; k++) {
            Rational[] row = new Rational[q]; boolean nonzero = false;
            for (int t = 0; t < q; t++) { row[t] = structure[k][t][j]; if (row[t].signum() != 0) nonzero = true; }
            if (nonzero) centerRows.add(row);
        }
        int center = q - rankOfRows(centerRows, q);
        Rational[][] killing = new Rational[q][q];
        for (int a = 0; a < q; a++) for (int b = 0; b < q; b++) {
            Rational sum = Rational.ZERO;
            for (int p = 0; p < q; p++) for (int r = 0; r < q; r++) sum = sum.add(structure[p][a][r].multiply(structure[r][b][p]));
            killing[a][b] = sum;
        }
        int[] in = inertia(killing);
        return new RationalMatrix(new Rational[][]{{Rational.of(q), Rational.ONE, Rational.of(derived), Rational.of(center),
                Rational.of(in[0]), Rational.of(in[1]), Rational.of(in[2])}});
    }

    // ------------------------------------------------------------------
    // Task060: product-compatible module and bimodule endomorphisms
    //
    // For a unital algebra A, T(xy) = (Tx)y forces T = L_{T(1)} and T(1) to
    // lie in the left nucleus.  The classes below are therefore derived from
    // the native product, not supplied.  Because every basis product is a
    // signed basis element, all three defining systems are diagonal in the
    // acting coordinate, so their exact dimensions are counted, not guessed.
    // ------------------------------------------------------------------

    private static volatile int[] leftAxesCache, rightAxesCache, centralAxesCache, derivationCompatibleAxesCache;

    private static int[] axes(boolean left, boolean right, boolean central) {
        List<Integer> axes = new ArrayList<>();
        for (int m = 0; m < TwoTierAlgebra.DIMENSION; m++) {
            if (left && !TwoTierAlgebra.isLeftNuclearBasisElement(m)) continue;
            if (right && !TwoTierAlgebra.isRightNuclearBasisElement(m)) continue;
            if (central && !TwoTierAlgebra.isCentralBasisElement(m)) continue;
            axes.add(m);
        }
        int[] out = new int[axes.size()];
        for (int i = 0; i < out.length; i++) out[i] = axes.get(i);
        return out;
    }

    private static int[] leftAxes() {
        if (leftAxesCache == null) leftAxesCache = axes(true, false, false);
        return leftAxesCache;
    }

    private static int[] rightAxes() {
        if (rightAxesCache == null) rightAxesCache = axes(false, true, false);
        return rightAxesCache;
    }

    private static int[] centralAxes() {
        if (centralAxesCache == null) centralAxesCache = axes(false, false, true);
        return centralAxesCache;
    }

    /** Coordinate axes on which {@code a(xy) = (ax)y + x(ay)} holds for all x,y.
     * This system is diagonal in the acting coordinate for the same reason as the
     * nucleus system; its dimension is exact.  Expected dimension is zero. */
    private static int[] derivationCompatibleAxes() {
        if (derivationCompatibleAxesCache == null) {
            List<Integer> axes = new ArrayList<>();
            for (int m = 0; m < TwoTierAlgebra.DIMENSION; m++) {
                boolean ok = true;
                for (int x = 0; x < TwoTierAlgebra.DIMENSION && ok; x++) {
                    for (int y = 0; y < TwoTierAlgebra.DIMENSION; y++) {
                        int t = TwoTierAlgebra.productBasisIndex(x, y);
                        int lhsSign = TwoTierAlgebra.productBasisSign(m, t) * TwoTierAlgebra.productBasisSign(x, y);
                        int mx = TwoTierAlgebra.productBasisIndex(m, x);
                        int my = TwoTierAlgebra.productBasisIndex(m, y);
                        int first = TwoTierAlgebra.productBasisSign(m, x) * TwoTierAlgebra.productBasisSign(mx, y);
                        int second = TwoTierAlgebra.productBasisSign(m, y) * TwoTierAlgebra.productBasisSign(x, my);
                        if (lhsSign != first + second) { ok = false; break; }
                    }
                }
                if (ok) axes.add(m);
            }
            int[] out = new int[axes.size()];
            for (int i = 0; i < out.length; i++) out[i] = axes.get(i);
            derivationCompatibleAxesCache = out;
        }
        return derivationCompatibleAxesCache;
    }

    private static RationalMatrix leftMultiplication(int m) {
        int n = TwoTierAlgebra.DIMENSION;
        Rational[][] entries = new Rational[n][n];
        for (Rational[] row : entries) Arrays.fill(row, Rational.ZERO);
        for (int c = 0; c < n; c++)
            entries[TwoTierAlgebra.productBasisIndex(m, c)][c] = Rational.of(TwoTierAlgebra.productBasisSign(m, c));
        return new RationalMatrix(entries);
    }

    private static RationalMatrix rightMultiplication(int m) {
        int n = TwoTierAlgebra.DIMENSION;
        Rational[][] entries = new Rational[n][n];
        for (Rational[] row : entries) Arrays.fill(row, Rational.ZERO);
        for (int c = 0; c < n; c++)
            entries[TwoTierAlgebra.productBasisIndex(c, m)][c] = Rational.of(TwoTierAlgebra.productBasisSign(c, m));
        return new RationalMatrix(entries);
    }

    /** All operators T with T(xy) = (Tx)y.  These are exactly the left
     * multiplications by left-nuclear coordinates, proved by the unit argument. */
    public List<RationalMatrix> leftModuleEndomorphisms() {
        List<RationalMatrix> out = new ArrayList<>();
        for (int m : leftAxes()) out.add(leftMultiplication(m));
        return Collections.unmodifiableList(out);
    }

    /** All operators T with T(xy) = x(Ty); exactly the right multiplications by
     * right-nuclear coordinates. */
    public List<RationalMatrix> rightModuleEndomorphisms() {
        List<RationalMatrix> out = new ArrayList<>();
        for (int m : rightAxes()) out.add(rightMultiplication(m));
        return Collections.unmodifiableList(out);
    }

    /** Operators that are both left and right module endomorphisms.  They are
     * exactly the multiplications by central elements, so their dimension equals
     * the centre dimension. */
    public List<RationalMatrix> bimoduleEndomorphisms() {
        List<RationalMatrix> out = new ArrayList<>();
        for (int m : centralAxes()) out.add(leftMultiplication(m));
        return Collections.unmodifiableList(out);
    }

    /** Row [leftDim, rightDim, bimoduleDim, leftNucleusDim, rightNucleusDim,
     * centreDim, derivationDim, leftModuleIntersectionDerivationDim].  Every entry
     * is computed from the native product; the last entry solves the intersection
     * of the two diagonal systems and is expected to be zero. */
    public RationalMatrix moduleEndomorphismCertificate() {
        int left = leftAxes().length, right = rightAxes().length, central = centralAxes().length;
        int compatible = derivationCompatibleAxes().length;
        int intersection = 0;
        for (int m : leftAxes()) for (int c : derivationCompatibleAxes()) if (m == c) intersection++;
        return new RationalMatrix(new Rational[][]{{Rational.of(left), Rational.of(right), Rational.of(central),
                Rational.of(left), Rational.of(right), Rational.of(central), Rational.of(derivationModel().directions.size()),
                Rational.of(intersection)}});
    }

    /** Row [dim,closed,derivedDim,centerDim,killingPositive,killingNegative,killingZero]
     * for the Lie algebra of the left module endomorphisms, using
     * [L_a,L_b] = L_{ab-ba} and the exact native product. */
    public RationalMatrix leftModuleLieCertificate() {
        int[] axes = leftAxes(); int q = axes.length;
        int[] position = new int[TwoTierAlgebra.DIMENSION]; Arrays.fill(position, -1);
        for (int k = 0; k < q; k++) position[axes[k]] = k;
        Rational[][][] structure = new Rational[q][q][q];
        for (int i = 0; i < q; i++) for (int j = 0; j < q; j++) for (int k = 0; k < q; k++) structure[k][i][j] = Rational.ZERO;
        boolean closed = true;
        for (int i = 0; i < q; i++) for (int j = 0; j < q; j++) {
            int t = TwoTierAlgebra.productBasisIndex(axes[i], axes[j]);
            int difference = TwoTierAlgebra.productBasisSign(axes[i], axes[j]) - TwoTierAlgebra.productBasisSign(axes[j], axes[i]);
            int target = position[t];
            if (target < 0) { if (difference != 0) closed = false; continue; }
            structure[target][i][j] = structure[target][i][j].add(Rational.of(difference));
        }
        return structureCertificate(q, structure, closed);
    }

    /** Row [dim, compactDim, compactClosed] for the coordinate-skew (compact-type)
     * part of the left module endomorphism algebra.  The condition
     * L_a^T = -L_a is the exact sign identity sign(a,a^c) = -sign(a,c) for all c. */
    public RationalMatrix leftModuleCompactCertificate() {
        int[] compact = compactLeftAxes();
        boolean closed = true;
        for (int i : compact) for (int j : compact) {
            int t = TwoTierAlgebra.productBasisIndex(i, j);
            int difference = TwoTierAlgebra.productBasisSign(i, j) - TwoTierAlgebra.productBasisSign(j, i);
            if (difference != 0 && !contains(compact, t)) closed = false;
        }
        return new RationalMatrix(new Rational[][]{{Rational.of(leftAxes().length), Rational.of(compact.length),
                closed ? Rational.ONE : Rational.ZERO}});
    }

    private static boolean contains(int[] values, int target) {
        for (int value : values) if (value == target) return true;
        return false;
    }

    private static volatile int[] compactLeftAxesCache;

    private static int[] compactLeftAxes() {
        if (compactLeftAxesCache == null) {
            List<Integer> compact = new ArrayList<>();
            for (int a : leftAxes()) {
                boolean ok = true;
                for (int c = 0; c < TwoTierAlgebra.DIMENSION; c++) {
                    int ac = TwoTierAlgebra.productBasisIndex(a, c);
                    if (TwoTierAlgebra.productBasisSign(a, ac) != -TwoTierAlgebra.productBasisSign(a, c)) { ok = false; break; }
                }
                if (ok) compact.add(a);
            }
            int[] out = new int[compact.size()];
            for (int i = 0; i < out.length; i++) out[i] = compact.get(i);
            compactLeftAxesCache = out;
        }
        return compactLeftAxesCache;
    }

    /** Row [dim,closed,derivedDim,centerDim,killingPositive,killingNegative,killingZero]
     * for the compact-type subalgebra of the left module endomorphism algebra. */
    public RationalMatrix leftModuleCompactLieCertificate() {
        int[] axes = compactLeftAxes(); int q = axes.length;
        int[] position = new int[TwoTierAlgebra.DIMENSION]; Arrays.fill(position, -1);
        for (int k = 0; k < q; k++) position[axes[k]] = k;
        Rational[][][] structure = new Rational[q][q][q];
        for (int i = 0; i < q; i++) for (int j = 0; j < q; j++) for (int k = 0; k < q; k++) structure[k][i][j] = Rational.ZERO;
        boolean closed = true;
        for (int i = 0; i < q; i++) for (int j = 0; j < q; j++) {
            int t = TwoTierAlgebra.productBasisIndex(axes[i], axes[j]);
            int difference = TwoTierAlgebra.productBasisSign(axes[i], axes[j]) - TwoTierAlgebra.productBasisSign(axes[j], axes[i]);
            int target = position[t];
            if (target < 0) { if (difference != 0) closed = false; continue; }
            structure[target][i][j] = structure[target][i][j].add(Rational.of(difference));
        }
        return structureCertificate(q, structure, closed);
    }

    /** Exact membership test for the left module endomorphism class:
     * {@code T(xy) = (Tx)y} is checked on every native basis pair. */
    public boolean isLeftModuleElement(RationalMatrix x) {
        if (x.rows() != TwoTierAlgebra.DIMENSION || x.columns() != TwoTierAlgebra.DIMENSION) return false;
        for (int c = 0; c < TwoTierAlgebra.DIMENSION; c++) for (int d = 0; d < TwoTierAlgebra.DIMENSION; d++) {
            int t = TwoTierAlgebra.productBasisIndex(c, d);
            int s = TwoTierAlgebra.productBasisSign(c, d);
            for (int r = 0; r < TwoTierAlgebra.DIMENSION; r++) {
                int shifted = r ^ d;
                Rational left = s == 1 ? x.get(r, t) : x.get(r, t).negate();
                Rational right = TwoTierAlgebra.productBasisSign(shifted, d) == 1
                        ? x.get(shifted, c) : x.get(shifted, c).negate();
                if (!left.equals(right)) return false;
            }
        }
        return true;
    }

    /** Exact membership test for the right module endomorphism class:
     * {@code T(xy) = x(Ty)} is checked on every native basis pair. */
    public boolean isRightModuleElement(RationalMatrix x) {
        if (x.rows() != TwoTierAlgebra.DIMENSION || x.columns() != TwoTierAlgebra.DIMENSION) return false;
        for (int c = 0; c < TwoTierAlgebra.DIMENSION; c++) for (int d = 0; d < TwoTierAlgebra.DIMENSION; d++) {
            int t = TwoTierAlgebra.productBasisIndex(c, d);
            int s = TwoTierAlgebra.productBasisSign(c, d);
            for (int r = 0; r < TwoTierAlgebra.DIMENSION; r++) {
                int shifted = r ^ c;
                Rational left = s == 1 ? x.get(r, t) : x.get(r, t).negate();
                Rational right = TwoTierAlgebra.productBasisSign(c, shifted) == 1
                        ? x.get(shifted, d) : x.get(shifted, d).negate();
                if (!left.equals(right)) return false;
            }
        }
        return true;
    }

    /** The coordinate-skew (compact-type) product-compatible left actions. */
    public List<RationalMatrix> leftModuleCompactEndomorphisms() {
        List<RationalMatrix> out = new ArrayList<>();
        for (int a : compactLeftAxes()) out.add(leftMultiplication(a));
        return Collections.unmodifiableList(out);
    }

    private List<RationalMatrix> compactDerivationMatrices() {
        Model model = derivationModel();
        Map<Integer, List<Direction>> byShift = new TreeMap<>();
        for (Direction d : model.directions) byShift.computeIfAbsent(d.shift, k -> new ArrayList<>()).add(d);
        List<RationalMatrix> out = new ArrayList<>();
        for (Map.Entry<Integer, List<Direction>> e : byShift.entrySet())
            for (Rational[] x : skewVectors(e.getKey(), e.getValue())) {
                Rational[][] entries = new Rational[n][n];
                for (Rational[] row : entries) Arrays.fill(row, Rational.ZERO);
                for (int c = 0; c < n; c++) entries[c ^ e.getKey()][c] = x[c];
                out.add(new RationalMatrix(entries));
            }
        return Collections.unmodifiableList(out);
    }

    private static RationalMatrix columnsOf(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) throw mathematics.core.MathFailure.undefined("Empty generator list requires a separate certificate");
        int rows = matrices.get(0).rows() * matrices.get(0).columns();
        Rational[][] entries = new Rational[rows][matrices.size()];
        for (int k = 0; k < matrices.size(); k++) {
            RationalMatrix m = matrices.get(k);
            for (int r = 0; r < m.rows(); r++) for (int c = 0; c < m.columns(); c++) entries[r * m.columns() + c][k] = m.get(r, c);
        }
        return new RationalMatrix(entries);
    }

    /** Row [derivationDim, compactDerivationDim, moduleDim, preservesModule,
     * actionImageRank, fixedSubspaceDimension, generatedSpanRank, commutantDim]
     * for the action L_a -> L_{Da} of the compact derivations on the left module
     * endomorphism space. The action-image rank is the dimension of an operator
     * span, not a vector-space image rank. The fixed dimension is computed from
     * the joint kernel, and the generated span is closed to stabilization. */
    public synchronized RationalMatrix derivationModuleActionCertificate() {
        if (derivationActionCertificateCache != null) return derivationActionCertificateCache;
        List<RationalMatrix> derivations = ordinaryDerivations();
        int[] axes = leftAxes(); int q = axes.length;
        boolean[] inAxes = new boolean[TwoTierAlgebra.DIMENSION];
        for (int a : axes) inAxes[a] = true;
        int preserves = 1;
        for (RationalMatrix d : derivations) for (int a : axes)
            for (int r = 0; r < TwoTierAlgebra.DIMENSION; r++)
                if (!inAxes[r] && d.get(r, a).signum() != 0) { preserves = 0; break; }
        List<RationalMatrix> compact = compactDerivationMatrices();
        List<RationalMatrix> actions = new ArrayList<>();
        for (RationalMatrix d : compact) {
            Rational[][] action = new Rational[q][q];
            for (int k = 0; k < q; k++) for (int m = 0; m < q; m++) action[m][k] = d.get(axes[m], axes[k]);
            actions.add(new RationalMatrix(action));
        }
        int imageRank = columnsOf(actions).rank();
        int spanRank = generatedAssociativeAlgebraDimension(actions);
        int commutant = commutantBasis(actions).size();
        int fixed = compactActionFixedProjector().rank();
        derivationActionCertificateCache = new RationalMatrix(new Rational[][]{{Rational.of(derivations.size()),
                Rational.of(compact.size()), Rational.of(q), Rational.of(preserves), Rational.of(imageRank),
                Rational.of(fixed), Rational.of(spanRank), Rational.of(commutant)}});
        return derivationActionCertificateCache;
    }

    // ------------------------------------------------------------------
    // Task060 follow-up: full associative closure and double centralizer
    // of the compact product-compatible derivation action on the left module.
    // ------------------------------------------------------------------

    /** The 16x16 matrices of the compact derivations acting on the 16-dimensional
     *  left-module-endomorphism space, {@code D |-> (L_a |-> L_{D(a)})}.
     *  Here [D,L_a]=L_{D(a)}; this is the action whose image rank is reported by
     *  {@link #derivationModuleActionCertificate()}. */
    public List<RationalMatrix> compactActionMatrices() {
        List<RationalMatrix> compact = compactDerivationMatrices();
        int[] axes = leftAxes(); int q = axes.length;
        boolean[] inAxes = new boolean[TwoTierAlgebra.DIMENSION];
        for (int a : axes) inAxes[a] = true;
        List<RationalMatrix> actions = new ArrayList<RationalMatrix>();
        for (RationalMatrix d : compact) {
            Rational[][] action = new Rational[q][q];
            for (int k = 0; k < q; k++) for (int m = 0; m < q; m++)
                action[m][k] = d.get(axes[m], axes[k]);
            actions.add(new RationalMatrix(action));
        }
        return Collections.unmodifiableList(actions);
    }

    /** Exact basis, over Q, of the associative algebra generated by the given
     *  operators under linear span and multiplication (non-unital: the identity
     *  is included only if it is generated).  Closure is iterated until it
     *  stabilizes, so the returned dimension is the true generated dimension,
     *  not merely the span of generators and pairwise products. */
    public static List<RationalMatrix> generatedAssociativeAlgebraBasis(List<RationalMatrix> generators) {
        if (generators.isEmpty()) return Collections.emptyList();
        int n = squareDimension(generators);
        RationalHomogeneousSystem span = new RationalHomogeneousSystem(n * n);
        List<RationalMatrix> basis = new ArrayList<RationalMatrix>();
        List<RationalMatrix> work = new ArrayList<RationalMatrix>();
        for (RationalMatrix g : generators) consider(span, basis, work, g);
        while (!work.isEmpty()) {
            RationalMatrix m = work.remove(0);
            // Every positive word is obtained by right-appending one generator.
            // Testing basis-by-basis products is unnecessary: right stability
            // and induction on word length prove the same associative closure.
            for (RationalMatrix generator : generators)
                consider(span, basis, work, m.multiply(generator));
        }
        return Collections.unmodifiableList(basis);
    }

    private static void consider(RationalHomogeneousSystem span, List<RationalMatrix> basis,
            List<RationalMatrix> work, RationalMatrix m) {
        if (span.add(flatten(m))) {
            basis.add(m);
            work.add(m);
        }
    }

    /** Dimension of the associative algebra generated by the operators. */
    public static int generatedAssociativeAlgebraDimension(List<RationalMatrix> generators) {
        return generatedAssociativeAlgebraBasis(generators).size();
    }

    /** Kronecker product; skipped entries must be initialized to rational zero.
     * Row-major v(X)[r*n+c]=X[r,c] is used everywhere below.
     * (GX)[r,c]=sum_k G[r,k]X[k,c] implies v(GX)=(G tensor I)v(X).
     * (XG)[r,c]=sum_k X[r,k]G[k,c] implies v(XG)=(I tensor G^T)v(X). */
    private static RationalMatrix kron(RationalMatrix a, RationalMatrix b) {
        int ar = a.rows(), ac = a.columns(), br = b.rows(), bc = b.columns();
        Rational[][] out = new Rational[ar * br][ac * bc];
        for (Rational[] row : out) Arrays.fill(row, Rational.ZERO);
        for (int r = 0; r < ar; r++) for (int c = 0; c < ac; c++) {
            Rational av = a.get(r, c);
            if (av.signum() == 0) continue;
            for (int s = 0; s < br; s++) for (int t = 0; t < bc; t++)
                out[r * br + s][c * bc + t] = av.multiply(b.get(s, t));
        }
        return new RationalMatrix(out);
    }

    /** Double-centralizer certificate for the given operators.
     *  Returns rows [generatedDim, commutantDim, bicommutantDim, consistent],
     *  where consistent is 1 exactly when the bicommutant equals the generated
     *  algebra (not an error flag). Generated-algebra inclusion is verified by
     *  exact commutators. Equality then follows precisely from equal dimensions.
     *  Empty centralizer inputs are rejected because the ambient size is unknown. */
    public static RationalMatrix bicommutantCertificate(List<RationalMatrix> generators) {
        squareDimension(generators);
        List<RationalMatrix> generated = generatedAssociativeAlgebraBasis(generators);
        List<RationalMatrix> commutant = commutantBasis(generators);
        List<RationalMatrix> bicommutant = commutantBasis(commutant);
        // Exact inclusion, independent of dimension comparison. A nonunital
        // generated algebra need not equal its always-unital bicommutant.
        for (RationalMatrix a : generated) for (RationalMatrix c : commutant)
            if (!a.multiply(c).equals(c.multiply(a)))
                throw new IllegalStateException("Generated algebra is not contained in bicommutant");
        return new RationalMatrix(new Rational[][]{{Rational.of(generated.size()), Rational.of(commutant.size()),
                Rational.of(bicommutant.size()), generated.size() == bicommutant.size() ? Rational.ONE : Rational.ZERO}});
    }

    private static int squareDimension(List<RationalMatrix> generators) {
        if (generators.isEmpty()) throw new IllegalArgumentException("Ambient dimension requires at least one matrix (a zero matrix is allowed)");
        int size = generators.get(0).rows();
        for (RationalMatrix g : generators)
            if (g.rows() != size || g.columns() != size)
                throw new IllegalArgumentException("Generators must be square and have the same dimension");
        return size;
    }

    /** Full centralizer, using the row-major identities documented at kron.
     * This is also the centralizer of the full generated algebra since
     * [X,AB]=[X,A]B+A[X,B], by induction on words and linearity. */
    public static List<RationalMatrix> commutantBasis(List<RationalMatrix> generators) {
        int size = squareDimension(generators);
        RationalMatrix identity = RationalMatrix.identity(size);
        RationalHomogeneousSystem system = new RationalHomogeneousSystem(size * size);
        for (RationalMatrix g : generators) {
            RationalMatrix difference = kron(g, identity).subtract(kron(identity, g.transpose()));
            for (int r = 0; r < difference.rows(); r++) {
                Rational[] row = new Rational[size * size];
                for (int c = 0; c < row.length; c++) row[c] = difference.get(r, c);
                system.add(row);
            }
        }
        List<RationalMatrix> out = new ArrayList<>();
        for (RationalVector v : system.nullspace()) out.add(matrixFromVector(v, size));
        return Collections.unmodifiableList(out);
    }

    /** Orthogonal projector onto the joint kernel, not 16 minus operator-span rank. */
    public RationalMatrix compactActionFixedProjector() {
        List<RationalMatrix> actions = compactActionMatrices();
        int size = actions.get(0).rows();
        RationalHomogeneousSystem kernel = new RationalHomogeneousSystem(size);
        for (RationalMatrix a : actions) for (int r = 0; r < size; r++) {
            Rational[] row = new Rational[size];
            for (int c = 0; c < size; c++) row[c] = a.get(r, c);
            kernel.add(row);
        }
        List<RationalVector> vectors = kernel.nullspace();
        if (vectors.isEmpty()) return RationalMatrix.identity(size).scale(Rational.ZERO);
        Rational[][] entries = new Rational[size][vectors.size()];
        for (int r = 0; r < size; r++) for (int c = 0; c < vectors.size(); c++) entries[r][c] = vectors.get(c).get(r);
        return new RationalMatrix(entries).columnProjector();
    }

    private static RationalMatrix matrixFromVector(RationalVector v, int n) {
        Rational[][] entries = new Rational[n][n];
        for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) entries[r][c] = v.get(r * n + c);
        return new RationalMatrix(entries);
    }

    private static Rational[] flatten(RationalMatrix matrix) {
        Rational[] out = new Rational[matrix.rows() * matrix.columns()];
        for (int r = 0; r < matrix.rows(); r++) for (int c = 0; c < matrix.columns(); c++)
            out[r * matrix.columns() + c] = matrix.get(r, c);
        return out;
    }

    /** Dimension of the associative algebra generated by the compact derivation
     *  action on the left module (the 16x16 matrices from {@link #compactActionMatrices()}). */
    public int compactActionGeneratedAlgebraDimension() {
        return generatedAssociativeAlgebraDimension(compactActionMatrices());
    }

    /** Double-centralizer certificate for the compact derivation action on the
     *  left module: rows [generatedDim, commutantDim, bicommutantDim, consistent]. */
    public RationalMatrix compactActionBicommutantCertificate() {
        return bicommutantCertificate(compactActionMatrices());
    }

    /** Coefficient-space kernel of [sum c_i X_i,T]=0 for signed-permutation T.
     * It solves for arbitrary rational combinations, rather than filtering a basis. */
    private static void constrainCommuting(RationalHomogeneousSystem system,List<RationalMatrix> basis,RationalMatrix target) {
        int size=target.rows(),q=basis.size();int[] image=new int[size],source=new int[size];
        Rational[] columnSign=new Rational[size],rowSign=new Rational[size];
        Arrays.fill(source,-1);
        for(int c=0;c<size;c++) {
            image[c]=-1;
            for(int r=0;r<size;r++) if(target.get(r,c).signum()!=0) {
                if(image[c]>=0 || source[r]>=0)throw new IllegalArgumentException("Signed permutation target required");
                image[c]=r;source[r]=c;columnSign[c]=target.get(r,c);rowSign[r]=target.get(r,c);
            }
            if(image[c]<0)throw new IllegalArgumentException("Signed permutation target required");
        }
        for(int r=0;r<size;r++)for(int c=0;c<size;c++) {
            Rational[] row=new Rational[q];
            for(int k=0;k<q;k++)row[k]=basis.get(k).get(r,image[c]).multiply(columnSign[c])
                    .subtract(rowSign[r].multiply(basis.get(k).get(source[r],c)));
            system.add(row);
        }
    }
    /** Row [compactLeftDim,JcentralizerDim,gradingCentralizerDim,
     * DcentralizerDim,realStructureCentralizerDim,jointCentralizerDim].
     * The central i is a linear complex structure; the spectral real structure
     * is a different, antilinear map. [X,D]=0 tests the stabilizer of fixed D,
     * NOT the full fluctuated gauge group. */
    public RationalMatrix compactLeftSpectralCompatibilityCertificate() {
        List<RationalMatrix> basis=leftModuleCompactEndomorphisms();int q=basis.size();
        FiniteDiracSpectralAction spectral=FiniteDiracSpectralAction.model();
        RationalMatrix[] targets={FiniteDiracSpectralAction.complexScalarMatrix(new RationalComplex(Rational.ZERO,Rational.ONE)),
                spectral.gamma(),spectral.dirac(),spectral.realStructure()};
        Rational[] out=new Rational[6];out[0]=Rational.of(q);
        RationalHomogeneousSystem joint=new RationalHomogeneousSystem(q);
        for(int i=0;i<targets.length;i++) {
            RationalHomogeneousSystem system=new RationalHomogeneousSystem(q);
            constrainCommuting(system,basis,targets[i]);constrainCommuting(joint,basis,targets[i]);
            out[i+1]=Rational.of(q-system.rank());
        }
        out[5]=Rational.of(q-joint.rank());return new RationalMatrix(new Rational[][]{out});
    }

    /** Compact mixed semidirect algebra Der_skew(A)+L(N_left)_skew.
     * [D,L_a]=L_{D(a)}; the unit proves the intersection is zero.
     * Row [derivationDim,leftDim,intersection,preservesCompactLeft,sumDim]. */
    public RationalMatrix compactMixedActionCertificate() {
        int[] all=leftAxes(),compact=compactLeftAxes();
        List<RationalMatrix> actions=compactActionMatrices();int preserves=1;
        for(RationalMatrix d:actions)for(int c=0;c<all.length;c++)if(contains(compact,all[c]))
            for(int r=0;r<all.length;r++)if(!contains(compact,all[r]) && d.get(r,c).signum()!=0)preserves=0;
        return new RationalMatrix(new Rational[][]{{Rational.of(actions.size()),Rational.of(compact.length),Rational.ZERO,
                Rational.of(preserves),Rational.of(actions.size()+compact.length)}});
    }

    private transient RationalMatrix derivationActionCertificateCache;

    private static int commutantRank(List<RationalMatrix> generators) {
        int size = generators.get(0).rows();
        List<Rational[]> rows = new ArrayList<>();
        for (RationalMatrix g : generators) for (int r = 0; r < size; r++) for (int c = 0; c < size; c++) {
            Rational[] row = new Rational[size * size];
            Arrays.fill(row, Rational.ZERO);
            for (int k = 0; k < size; k++) {
                row[r * size + k] = row[r * size + k].add(g.get(k, c));
                row[k * size + c] = row[k * size + c].subtract(g.get(r, k));
            }
            rows.add(row);
        }
        return rankOfRows(rows, size * size);
    }

    /** Native O crossed C2 factor, embedded by real q=1 coordinates. This is
     * restriction of actual left/right multiplications, not a new product. */
    public static List<RationalMatrix> crossedOctonionEnvelopeGenerators() {
        TwoTierOperatorAlgebra existing=TwoTierOperatorAlgebra.model();
        List<RationalMatrix> out=new ArrayList<>();
        // Reuse the established multiplication-factor owner, not a parallel product.
        for(int i=1;i<=7;i++)out.add(existing.coreLeftMultiplication(i));
        out.add(existing.coreRightMultiplication(4));out.add(existing.coreRightMultiplication(8));
        return Collections.unmodifiableList(out);
    }
    /** Exact associative multiplication-envelope certificate, not a gauge selection.
     * Columns [dim M(O crossed C2), dim M(H), central scalar dimension,
     * dim M(A), dim End_R(A)]. Proof uses the independently generated factors
     * and central-complex linearity: M(A)=End_C(C^64), real dimension 8192.
     * This changes the action class beyond nuclear multiplications/derivations. */
    public RationalMatrix fullMultiplicationEnvelopeCertificate() {
        int crossed=generatedAssociativeAlgebraDimension(crossedOctonionEnvelopeGenerators());
        List<RationalMatrix> hs=new ArrayList<>();TwoTierOperatorAlgebra existing=TwoTierOperatorAlgebra.model();
        for(int g=1;g<4;g++) {hs.add(existing.quaternionLeftMultiplication(g));hs.add(existing.quaternionRightMultiplication(g));}
        int quaternion=generatedAssociativeAlgebraDimension(hs);
        if(crossed!=256 || quaternion!=16)throw new IllegalStateException("Full-factor closure failed");
        return new RationalMatrix(new Rational[][]{{Rational.of(crossed),Rational.of(quaternion),Rational.of(2),
                Rational.of(2*crossed*quaternion),Rational.of(n*n)}});
    }
    /** An explicit, SUPPLIED su(3) in the full multiplication envelope. It acts
     * on octonion coordinates 0,1,2 in each quaternion/crossed block: eight
     * triplets plus forty complex singlets. The choice is arbitrary, not colour
     * selected by CCDR, and these operators are not binary derivations. */
    public List<RationalMatrix> envelopeSu3Candidates() {
        List<RationalMatrix> out=new ArrayList<>();
        for(int i=0;i<3;i++)for(int j=i+1;j<3;j++)for(boolean imaginary:new boolean[]{false,true}) {
            Rational[][] a=blank();
            for(int block=0;block<2;block++)for(int q=0;q<4;q++) {
                int x=64*block+16*q+2*i,y=64*block+16*q+2*j;
                if(!imaginary){a[x][y]=a[x+1][y+1]=Rational.ONE;a[y][x]=a[y+1][x+1]=Rational.of(-1);}
                else {a[x+1][y]=a[y+1][x]=Rational.ONE;a[x][y+1]=a[y][x+1]=Rational.of(-1);}
            }
            out.add(new RationalMatrix(a));
        }
        for(int j=1;j<3;j++) {
            Rational[][] a=blank();
            for(int block=0;block<2;block++)for(int q=0;q<4;q++) {
                int x=64*block+16*q,y=x+2*j;
                a[x+1][x]=Rational.ONE;a[x][x+1]=Rational.of(-1);
                a[y+1][y]=Rational.of(-1);a[y][y+1]=Rational.ONE;
            }
            out.add(new RationalMatrix(a));
        }
        return Collections.unmodifiableList(out);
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
