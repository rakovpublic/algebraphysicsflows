package mathematics.crystallography;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import java.io.Serializable;
import java.util.*;

/**
 * Harmonic lattice dynamics with exact arithmetic. Coordinates: displacements u are in lattice (fractional) coordinates, so the
 * kinetic energy is (1/2) sum_i m_i u_i^T G u_i and the potential (1/2) sum Phi(i,j,R) pairs u_i(0) with u_j(R). Force-constant blocks
 * Phi(i,j,R) are rational 3x3 matrices in these coordinates. Dynamical-matrix convention (lattice-vector phase):
 * D_ij(q) = sum_R Phi(i,j,R) exp(2 pi i q.R) with q in reciprocal fractional coordinates; eigenvalues lambda = omega^2 solve
 * det(D(q) - lambda M) = 0 with M = diag(m_i) (x) G (mass-weighted convention; the unweighted matrix is D itself).
 */
public final class Phonons {
    private Phonons() { }
    /** Finite-range harmonic force-constant model. Membership enforces the pair symmetry Phi(j,i,-R) = Phi(i,j,R)^T. */
    public static final class ForceConstantModel implements Serializable {
        private static final long serialVersionUID=1L;
        private final Lattice lattice; private final Rational[] masses; private final Map<String,Rational[][]> blocks; private final Map<String,int[]> index; private final List<Rational[]> positions;
        public ForceConstantModel(Lattice lattice,List<Rational> masses,Map<String,RationalMatrix> blocks) { this(lattice,masses==null?null:masses.toArray(new Rational[0]),convert(blocks)); }
        /** Model with site positions (fractional), enabling space-group invariance checks. */
        public ForceConstantModel(Lattice lattice,List<Rational> masses,Map<String,RationalMatrix> blocks,List<RationalVector> sitePositions) { this(lattice,masses==null?null:masses.toArray(new Rational[0]),convert(blocks),positionsOf(sitePositions)); }
        private static List<Rational[]> positionsOf(List<RationalVector> p) { if(p==null) throw MathFailure.invalid("null positions"); List<Rational[]> r=new ArrayList<>(); for(RationalVector v:p) { if(v==null || v.dimension()!=3) throw MathFailure.invalid("positions need 3 coordinates"); r.add(Cx.arr(v)); } return r; }
        private static Map<String,Rational[][]> convert(Map<String,RationalMatrix> b) { if(b==null) throw MathFailure.invalid("null blocks"); Map<String,Rational[][]> r=new TreeMap<>(); for(Map.Entry<String,RationalMatrix> e:b.entrySet()) r.put(e.getKey(),Cx.arr(e.getValue())); return r; }
        ForceConstantModel(Lattice lattice,Rational[] masses,Map<String,Rational[][]> blocks) { this(lattice,masses,blocks,null); }
        ForceConstantModel(Lattice lattice,Rational[] masses,Map<String,Rational[][]> blocks,List<Rational[]> positions) {
            if(positions!=null && (masses==null || positions.size()!=masses.length)) throw MathFailure.invalid("one position per site required");
            if(lattice==null || masses==null || masses.length==0 || masses.length>8) throw MathFailure.invalid("Model needs a lattice and 1..8 site masses");
            for(Rational m:masses) if(m==null || m.signum()<=0) throw MathFailure.invalid("masses must be positive");
            Map<String,Rational[][]> b=new TreeMap<>(); Map<String,int[]> idx=new TreeMap<>();
            for(Map.Entry<String,Rational[][]> e:blocks.entrySet()) { int[] k=parse(e.getKey(),masses.length); Cx.requireSquare(e.getValue(),3,"force-constant block"); String c=canon(k); b.put(c,Cx.copy(e.getValue())); idx.put(c,k); }
            for(Map.Entry<String,int[]> e:idx.entrySet()) { int[] k=e.getValue(); String t=canon(new int[]{k[1],k[0],-k[2],-k[3],-k[4]}); Rational[][] other=b.get(t);
                if(other==null || !Cx.eq(other,Cx.t(b.get(e.getKey())))) throw MathFailure.invalid("missing or inconsistent partner block for "+e.getKey()+" (need Phi(j,i,-R) = Phi(i,j,R)^T)"); }
            this.lattice=lattice; this.masses=masses.clone(); this.blocks=b; this.index=idx; this.positions=positions==null?null:new ArrayList<>(positions);
        }
        /** Block key "i,j,R1,R2,R3". */
        public static String key(int i,int j,int r1,int r2,int r3) { return canon(new int[]{i,j,r1,r2,r3}); }
        static String canon(int[] k) { return k[0]+","+k[1]+","+k[2]+","+k[3]+","+k[4]; }
        static int[] parse(String s,int n) { if(s==null) throw MathFailure.invalid("null key"); String[] p=s.split(","); if(p.length!=5) throw MathFailure.invalid("block key must be i,j,R1,R2,R3");
            int[] k=new int[5]; try { for(int i=0;i<5;i++) k[i]=Integer.parseInt(p[i].trim()); } catch(NumberFormatException e) { throw MathFailure.invalid("bad block key "+s); }
            if(k[0]<0 || k[1]<0 || k[0]>=n || k[1]>=n) throw MathFailure.invalid("site index out of range in "+s); return k; }
        public Lattice lattice() { return lattice; }
        public int sites() { return masses.length; }
        public List<Rational> masses() { return Arrays.asList(masses.clone()); }
        public Map<String,RationalMatrix> blocks() { Map<String,RationalMatrix> r=new TreeMap<>(); for(Map.Entry<String,Rational[][]> e:blocks.entrySet()) r.put(e.getKey(),Cx.mat(e.getValue())); return r; }
        /** Acoustic sum rule (translational invariance): sum_{j,R} Phi(i,j,R) = 0 for every i. */
        public boolean satisfiesAcousticSumRule() { for(int i=0;i<masses.length;i++) if(!Cx.eq(rowSum(i),Cx.zeros(3,3))) return false; return true; }
        Rational[][] rowSum(int i) { Rational[][] s=Cx.zeros(3,3); for(Map.Entry<String,int[]> e:index.entrySet()) if(e.getValue()[0]==i) s=Cx.add(s,blocks.get(e.getKey())); return s; }
        /** Impose the ASR by correcting on-site blocks Phi(i,i,0) -= sum_{j,R} Phi(i,j,R); defined when each row sum is symmetric. */
        public ForceConstantModel withAcousticSumRule() { Map<String,Rational[][]> b=new TreeMap<>(blocks);
            for(int i=0;i<masses.length;i++) { Rational[][] s=rowSum(i); if(!Cx.symmetric(s)) throw MathFailure.undefined("row sum is not symmetric; ASR cannot be imposed on the on-site block alone");
                String k=key(i,i,0,0,0); b.put(k,Cx.sub(b.containsKey(k)?b.get(k):Cx.zeros(3,3),s)); }
            return new ForceConstantModel(lattice,masses,b,positions); }
        /**
         * Exact space-group invariance of the force constants for a structure whose site i sits at positions.get(i):
         * for every (W,w), with W x_i + w = x_{pi(i)} + L_i, Phi(pi i, pi j, W R + L_j - L_i) = W^-T Phi(i,j,R) W^-1.
         */
        public boolean isInvariantUnder(SpaceGroup g) { if(positions==null) throw MathFailure.undefined("model carries no site positions"); return isInvariantUnder(g,positions); }
        public boolean isInvariantUnder(SpaceGroup g,List<Rational[]> positions) {
            if(positions.size()!=masses.length) throw MathFailure.invalid("one position per site required");
            for(SymmetryOperation o:g.representatives()) { int[] pi=new int[masses.length]; Rational[][] l=new Rational[masses.length][];
                for(int i=0;i<masses.length;i++) { Rational[] y=o.apply(positions.get(i)); pi[i]=-1; for(int j=0;j<masses.length;j++) if(Cx.isInteger(Cx.sub(y,positions.get(j)))) { pi[i]=j; l[i]=Cx.sub(y,positions.get(j)); }
                    if(pi[i]<0 || !masses[pi[i]].equals(masses[i])) return false; }
                Rational[][] w=o.W(),wi=Cx.inv(w),wit=Cx.t(wi);
                for(Map.Entry<String,int[]> e:index.entrySet()) { int[] k=e.getValue(); Rational[] r=Cx.add(Cx.sub(Cx.mul(w,Cx.ints(k[2],k[3],k[4])),l[k[0]]),l[k[1]]);
                    Rational[][] img=blocks.get(key(pi[k[0]],pi[k[1]],r[0].numerator().intValueExact(),r[1].numerator().intValueExact(),r[2].numerator().intValueExact()));
                    if(img==null || !Cx.eq(img,Cx.mul(Cx.mul(wit,blocks.get(e.getKey())),wi))) return false; } }
            return true;
        }
        Map<String,int[]> index() { return index; }
        Rational[][] block(String k) { return blocks.get(k); }
        @Override public boolean equals(Object o) { if(!(o instanceof ForceConstantModel)) return false; ForceConstantModel m=(ForceConstantModel)o; if(!lattice.equals(m.lattice) || !Arrays.equals(masses,m.masses) || !blocks.keySet().equals(m.blocks.keySet())) return false; for(String k:blocks.keySet()) if(!Cx.eq(blocks.get(k),m.blocks.get(k))) return false; return true; }
        @Override public int hashCode() { return lattice.hashCode()*31+blocks.keySet().hashCode(); }
        @Override public String toString() { return "ForceConstantModel(sites="+masses.length+", blocks="+blocks.size()+")"; }
    }
    /** Model paired with a rational wavevector q (reciprocal fractional coordinates). */
    public static final class Wavevector implements Serializable {
        private static final long serialVersionUID=1L; final ForceConstantModel model; final Rational[] q;
        public Wavevector(ForceConstantModel model,RationalVector q) { if(model==null || q==null || q.dimension()!=3) throw MathFailure.invalid("model and 3-component q required"); this.model=model; this.q=Cx.arr(q); }
        public ForceConstantModel model() { return model; }
        public RationalVector q() { return Cx.vec(q); }
        @Override public boolean equals(Object o) { return o instanceof Wavevector && model.equals(((Wavevector)o).model) && Arrays.equals(q,((Wavevector)o).q); }
        @Override public int hashCode() { return model.hashCode()*31+Arrays.hashCode(q); }
        @Override public String toString() { return "q="+Cx.str(q); }
    }
    /** Exact dynamical matrix over Q(zeta_N) with its mass matrix and wavevector. */
    public static final class DynamicalMatrix implements Serializable {
        private static final long serialVersionUID=1L;
        private final ForceConstantModel model; private final Rational[] q; private final int order; private final RationalCyclotomic[][] d;
        public DynamicalMatrix(Wavevector k) {
            this.model=k.model; this.q=k.q.clone(); List<Rational> ph=new ArrayList<>(); for(int[] e:model.index().values()) ph.add(Cx.dot(q,Cx.ints(e[2],e[3],e[4]))); ph.add(Rational.ZERO);
            this.order=Diffraction.order(ph.toArray(new Rational[0])); int n=3*model.sites(); d=new RationalCyclotomic[n][n];
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) d[i][j]=RationalCyclotomic.zero(order);
            for(Map.Entry<String,int[]> e:model.index().entrySet()) { int[] x=e.getValue(); RationalCyclotomic p=Diffraction.rootOfUnity(order,Cx.dot(q,Cx.ints(x[2],x[3],x[4]))); Rational[][] b=model.block(e.getKey());
                for(int a=0;a<3;a++) for(int c=0;c<3;c++) if(b[a][c].signum()!=0) d[3*x[0]+a][3*x[1]+c]=d[3*x[0]+a][3*x[1]+c].add(p.scale(b[a][c])); }
        }
        public int dimension() { return d.length; }
        public int cyclotomicOrder() { return order; }
        public RationalCyclotomic entry(int i,int j) { return d[i][j]; }
        public RationalVector q() { return Cx.vec(q); }
        public ForceConstantModel model() { return model; }
        public boolean isHermitian() { for(int i=0;i<d.length;i++) for(int j=0;j<d.length;j++) if(!d[i][j].subtract(d[j][i].conjugate()).isZero()) return false; return true; }
        Rational[][] massInverse() { Rational[][] gi=model.lattice().gStar(); int n=d.length; Rational[][] m=Cx.zeros(n,n); List<Rational> ms=model.masses();
            for(int s=0;s<ms.size();s++) for(int a=0;a<3;a++) for(int b=0;b<3;b++) m[3*s+a][3*s+b]=gi[a][b].divide(ms.get(s)); return m; }
        /** Characteristic polynomial det(lambda I - M^-1 D) via Faddeev-LeVerrier over Q(zeta_N); defined when its coefficients are rational. */
        public Polynomial characteristicPolynomial() {
            int n=d.length; RationalCyclotomic[][] a=mul(scalarMatrix(massInverse()),d); RationalCyclotomic[] c=new RationalCyclotomic[n+1]; c[n]=RationalCyclotomic.one(order);
            RationalCyclotomic[][] mk=identity(n); RationalCyclotomic[][] prev=null;
            for(int k=1;k<=n;k++) { if(prev!=null) { mk=mul(a,prev); for(int i=0;i<n;i++) mk[i][i]=mk[i][i].add(c[n-k+1]); } else mk=identity(n);
                RationalCyclotomic[][] am=mul(a,mk); RationalCyclotomic tr=RationalCyclotomic.zero(order); for(int i=0;i<n;i++) tr=tr.add(am[i][i]);
                c[n-k]=tr.scale(Rational.of(-1,k)); prev=mk; }
            Rational[] r=new Rational[n+1]; for(int i=0;i<=n;i++) { try { r[i]=c[i].toRational(); } catch(MathFailure f) { throw MathFailure.undefined("characteristic polynomial has irrational real coefficients in Q(zeta_"+order+")"); } }
            return new Polynomial(r);
        }
        /** Certified spectrum of lambda = omega^2 (with exact multiplicities). */
        public RealRoots spectrum(Rational tolerance) { return new RealRoots(characteristicPolynomial(),tolerance); }
        /** Dynamical stability: all eigenvalues omega^2 >= 0, certified (D is Hermitian and M positive definite). */
        public boolean isStable() { RealRoots r=spectrum(Rational.of(1,1024)); if(r.realRootCount()!=d.length) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Hermitian pencil with non-real eigenvalues"); return r.countWithSign(-1)==0; }
        /** Exact eigenvectors (lattice coordinates, as real/imaginary parts) for a rational eigenvalue; supported for N in {1,2,4}. */
        public List<RationalVector> eigenvectors(Rational lambda) {
            if(4%order!=0) throw MathFailure.undefined("exact eigenvectors implemented for phases in Q(i) (N | 4)");
            int n=d.length; Rational[][] g=model.lattice().g(); List<Rational> ms=model.masses(); Rational[][] re=Cx.zeros(n,n),im=Cx.zeros(n,n);
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { mathematics.numbers.RationalComplex z=PeriodicField.embed(d[i][j],4).toComplex(); re[i][j]=z.real; im[i][j]=z.imaginary; }
            for(int s=0;s<ms.size();s++) for(int a=0;a<3;a++) for(int b=0;b<3;b++) re[3*s+a][3*s+b]=re[3*s+a][3*s+b].subtract(lambda.multiply(ms.get(s)).multiply(g[a][b]));
            Rational[][] big=Cx.zeros(2*n,2*n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) { big[i][j]=re[i][j]; big[i][j+n]=im[i][j].negate(); big[i+n][j]=im[i][j]; big[i+n][j+n]=re[i][j]; }
            List<RationalVector> ns=Cx.mat(big).nullspace(); if(ns.isEmpty()) throw MathFailure.undefined(lambda+" is not an eigenvalue"); return ns;
        }
        @Override public boolean equals(Object o) { if(!(o instanceof DynamicalMatrix)) return false; DynamicalMatrix m=(DynamicalMatrix)o; if(!model.equals(m.model) || !Arrays.equals(q,m.q)) return false; return true; }
        @Override public int hashCode() { return model.hashCode()*31+Arrays.hashCode(q); }
        @Override public String toString() { return "D(q="+Cx.str(q)+", "+d.length+"x"+d.length+", Q(zeta_"+order+"))"; }
        private RationalCyclotomic[][] identity(int n) { RationalCyclotomic[][] m=new RationalCyclotomic[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i][j]=i==j?RationalCyclotomic.one(order):RationalCyclotomic.zero(order); return m; }
        private RationalCyclotomic[][] scalarMatrix(Rational[][] r) { int n=r.length; RationalCyclotomic[][] m=new RationalCyclotomic[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i][j]=RationalCyclotomic.fromRational(order,r[i][j]); return m; }
        private RationalCyclotomic[][] mul(RationalCyclotomic[][] a,RationalCyclotomic[][] b) { int n=a.length; RationalCyclotomic[][] m=new RationalCyclotomic[n][n];
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { RationalCyclotomic s=RationalCyclotomic.zero(order); for(int k=0;k<n;k++) if(!a[i][k].isZero() && !b[k][j].isZero()) s=s.add(a[i][k].multiply(b[k][j])); m[i][j]=s; } return m; }
    }
    /**
     * Branches along an explicit finite list of wavevectors: rows [path index, lower, upper, multiplicity] in ascending order at each q
     * (eigenvalue ordering only; no symmetry-based band connectivity is claimed).
     */
    public static RationalMatrix branches(ForceConstantModel model,List<Rational[]> path,Rational tolerance) {
        if(path==null || path.isEmpty() || path.size()>64) throw MathFailure.invalid("path must contain 1..64 wavevectors"); List<Rational[]> rows=new ArrayList<>();
        for(int p=0;p<path.size();p++) for(RealRoots.Root r:new DynamicalMatrix(new Wavevector(model,Cx.vec(path.get(p)))).spectrum(tolerance).roots()) rows.add(new Rational[]{Rational.of(p),r.lower(),r.upper(),Rational.of(r.multiplicity())});
        return Cx.mat(rows.toArray(new Rational[0][]));
    }
    /**
     * Finite-order anharmonic Taylor expansion on a d-dimensional displacement space: V(u) = 1/2 Phi2 uu + 1/6 Phi3 uuu + 1/24 Phi4 uuuu,
     * with fully symmetric rational coefficient tensors. This is a classical finite-order expansion with exact contractions; it is not a
     * many-body (thermal/quantum) phonon theory.
     */
    public static final class AnharmonicExpansion implements Serializable {
        private static final long serialVersionUID=1L;
        private final int dim; private final RationalTensor phi2,phi3,phi4;
        public AnharmonicExpansion(RationalTensor phi2,RationalTensor phi3,RationalTensor phi4) {
            if(phi2==null || phi3==null || phi4==null || phi2.order()!=2 || phi3.order()!=3 || phi4.order()!=4) throw MathFailure.invalid("need rank-2, rank-3 and rank-4 tensors");
            int d=phi2.shape().get(0); if(d<1 || d>12) throw MathFailure.invalid("displacement dimension must be 1..12");
            for(RationalTensor t:Arrays.asList(phi2,phi3,phi4)) { for(int s:t.shape()) if(s!=d) throw MathFailure.invalid("all tensors must be square of the same dimension"); if(!fullySymmetric(t)) throw MathFailure.invalid("force-constant tensors must be fully symmetric"); }
            this.dim=d; this.phi2=phi2; this.phi3=phi3; this.phi4=phi4;
        }
        static boolean fullySymmetric(RationalTensor t) { for(int a=0;a+1<t.order();a++) if(!t.swapAxes(a,a+1).equals(t)) return false; return true; }
        public int dimension() { return dim; }
        public RationalTensor harmonic() { return phi2; }
        public RationalTensor cubic() { return phi3; }
        public RationalTensor quartic() { return phi4; }
        /** Contract a tensor with vectors in all slots. */
        static Rational contract(RationalTensor t,List<RationalVector> v) { RationalTensor r=t; for(int k=v.size()-1;k>=0;k--) r=r.tensorProduct(RationalTensor.fromVector(v.get(k))).contract(k,r.order()); return r.scalar(); }
        public Rational energy(RationalVector u) { check(u); List<RationalVector> v2=Arrays.asList(u,u),v3=Arrays.asList(u,u,u),v4=Arrays.asList(u,u,u,u);
            return contract(phi2,v2).divide(Rational.of(2)).add(contract(phi3,v3).divide(Rational.of(6))).add(contract(phi4,v4).divide(Rational.of(24))); }
        /** Translational invariance along t: Phi_n(t, ., ...) = 0 for n = 2,3,4. */
        public boolean invariantUnderTranslation(RationalVector t) { check(t); for(RationalTensor p:Arrays.asList(phi2,phi3,phi4)) { RationalTensor r=RationalTensor.fromVector(t).tensorProduct(p).contract(0,1); for(Rational x:r.entries()) if(x.signum()!=0) return false; } return true; }
        /** Cubic mode-coupling coefficient Phi3(e_a, e_b, e_c) for supplied mode vectors (exact). */
        public Rational cubicCoupling(RationalVector a,RationalVector b,RationalVector c) { check(a); check(b); check(c); return contract(phi3,Arrays.asList(a,b,c)); }
        /** Quartic coefficient Phi4(e_a,e_a,e_b,e_b) entering first-order quartic frequency corrections. */
        public Rational quarticDiagonal(RationalVector a,RationalVector b) { check(a); check(b); return contract(phi4,Arrays.asList(a,a,b,b)); }
        private void check(RationalVector v) { if(v==null || v.dimension()!=dim) throw MathFailure.invalid("vector dimension must be "+dim); }
        @Override public boolean equals(Object o) { return o instanceof AnharmonicExpansion && phi2.equals(((AnharmonicExpansion)o).phi2) && phi3.equals(((AnharmonicExpansion)o).phi3) && phi4.equals(((AnharmonicExpansion)o).phi4); }
        @Override public int hashCode() { return phi2.hashCode()*31+phi3.hashCode(); }
        @Override public String toString() { return "AnharmonicExpansion(d="+dim+")"; }
    }
}
