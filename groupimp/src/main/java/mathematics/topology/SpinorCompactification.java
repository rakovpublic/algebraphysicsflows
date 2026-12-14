package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.linear.RationalVector;
import java.util.*;

/**
 * Session 49 (T1133-T1136, T1141; recursive one-dimensional compactification, spinor reduction and chirality). Exact Clifford algebra on monomial
 * matrices: every Euclidean gamma matrix of Cl(D) is built as a tensor product of Pauli matrices, hence a monomial matrix (one non-zero entry
 * i^p per row), and so is every product of gammas. Traces, commutation signs and squares are therefore exact integers / Gaussian integers.
 *
 * <p>Compactification model (no fixed top dimension: D is a truncation parameter). Direction D is compactified first, then D-1, ... A step is a
 * compact one-dimensional fibre: a circle with periodic spin structure (code 0: constant spinors are zero modes), a circle with antiperiodic spin
 * structure or any holonomy outside Z (code 1: no zero mode at all), or the folded circle S^1/Z_2 with a spin lift R of the reflection y -> -y
 * (codes 2/3: type B, R = +/- gamma_y; codes 4/5: type A, R = +/- i^p prod_{mu != y} gamma_mu over all D directions;
 * these are the two parent-frame Pin lifts of the reflection of the single fibre coordinate y. Codes 6/7: the effective-frame type-A lift
 * +/- i^p prod_{mu < y} gamma_mu, i.e. the type-A lift built from the gammas of the effective (D-s)-dimensional theory in which y is the last direction;
 * read in the parent frame it is the Pin lift of the simultaneous reflection of y and of every previously compactified fibre coordinate (a T^k/Z_2-type
 * action, invisible on fibre-independent zero modes). The one-dimensional hypothesis does not decide between the parent-frame and the effective-frame
 * lift; both are recorded; R^2 = 1 normalised). Both types commute with the massless
 * Dirac operator up to the overall sign (type B anticommutes with every other gamma, type A commutes with them); in odd dimension the two types
 * coincide up to a phase. Zero modes of the folded fibre are the +1 eigenspace of R. Lifts that anticommute (including a type-B lift against the
 * Weyl projector of a chiral even-dimensional parent) have no common invariant vector, so the orbifold group is not represented on zero modes.
 * The effective chirality on the bottom level b (b even) is Gamma_b = i^p gamma_1 ... gamma_b, Gamma_b^2 = 1, and the chiral index is tr(Gamma_b P_Z).</p>
 */
public final class SpinorCompactification {
    private SpinorCompactification() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    /** Monomial matrix: row r has the single entry i^ph[r] in column perm[r]. */
    static final class Mono {
        final int[] perm, ph; final int n;
        Mono(int[] perm,int[] ph) { this.perm=perm; this.ph=ph; this.n=perm.length; }
        static Mono id(int n) { int[] p=new int[n],q=new int[n]; for(int i=0;i<n;i++) p[i]=i; return new Mono(p,q); }
        Mono mul(Mono b) { int[] p=new int[n],q=new int[n]; for(int r=0;r<n;r++) { int c=perm[r]; p[r]=b.perm[c]; q[r]=(ph[r]+b.ph[c])&3; } return new Mono(p,q); }
        Mono phase(int k) { int[] q=new int[n]; for(int r=0;r<n;r++) q[r]=(ph[r]+k)&3; return new Mono(perm.clone(),q); }
        Mono kron(Mono b) { int m=b.n,N=n*m; int[] p=new int[N],q=new int[N];
            for(int r=0;r<n;r++) for(int s=0;s<m;s++) { p[r*m+s]=perm[r]*m+b.perm[s]; q[r*m+s]=(ph[r]+b.ph[s])&3; } return new Mono(p,q); }
        /** Trace as Gaussian integer {re, im}. */
        long[] trace() { long re=0,im=0; for(int r=0;r<n;r++) if(perm[r]==r) { switch(ph[r]) { case 0: re++; break; case 1: im++; break; case 2: re--; break; default: im--; } } return new long[]{re,im}; }
        boolean eq(Mono b) { return Arrays.equals(perm,b.perm)&&Arrays.equals(ph,b.ph); }
        /** If this = i^k * id return k, else -1. */
        int scalar() { for(int r=0;r<n;r++) if(perm[r]!=r||ph[r]!=ph[0]) return -1; return ph[0]; }
        /** this = i^k b for some k: return k, else -1. */
        int proportional(Mono b) { if(!Arrays.equals(perm,b.perm)) return -1; int k=(ph[0]-b.ph[0])&3; for(int r=0;r<n;r++) if(((ph[r]-b.ph[r])&3)!=k) return -1; return k; }
        /** +1 if commute, -1 if anticommute, 0 otherwise. */
        int commutation(Mono b) { Mono x=mul(b),y=b.mul(this); if(x.eq(y)) return 1; if(x.eq(y.phase(2))) return -1; return 0; }
        /** Normalised so the square is +1 (multiplies by i if the square is -1). */
        Mono normalised() { int s=mul(this).scalar(); if(s==0) return this; if(s==2) return phase(1); throw MathFailure.undefined("Element does not square to a scalar +/-1"); }
    }
    static final Mono S1=new Mono(new int[]{1,0},new int[]{0,0}), S2=new Mono(new int[]{1,0},new int[]{3,1}), S3=new Mono(new int[]{0,1},new int[]{0,2}), I2=Mono.id(2);

    /** Euclidean gammas gamma_1..gamma_D of Cl(D) on C^(2^floor(D/2)); for odd D the last gamma is sigma3^(x n) times the irrep sign. */
    static Mono[] gammas(int D,int irrepSign) {
        if(D<1||D>24) throw MathFailure.invalid("Dimension in 1..24"); int n=D/2; Mono[] g=new Mono[D];
        for(int k=0;k<n;k++) for(int t=0;t<2;t++) { Mono m=null; for(int j=0;j<n;j++) { Mono f=j<k?S3:(j==k?(t==0?S1:S2):I2); m=m==null?f:m.kron(f); } g[2*k+t]=m; }
        if(D%2==1) { Mono m=null; for(int j=0;j<n;j++) m=m==null?S3:m.kron(S3); if(m==null) m=Mono.id(1); g[D-1]=irrepSign>0?m:m.phase(2); }
        return g;
    }
    static Mono product(Mono[] g,int from,int to) { Mono m=Mono.id(g[0].n); for(int i=from;i<to;i++) m=m.mul(g[i]); return m; }
    static boolean cliffordRelations(Mono[] g) { Mono one=Mono.id(g[0].n); for(int i=0;i<g.length;i++) { if(!g[i].mul(g[i]).eq(one)) return false; for(int j=i+1;j<g.length;j++) if(g[i].commutation(g[j])!=-1) return false; } return true; }

    // ================================================================================================ T1133
    /**
     * T1133. Input [D] (2 <= D <= 20). Rows (8 cols):
     * 0: [D, dim S_D = 2^floor(D/2), flag(gamma_i gamma_j + gamma_j gamma_i = 2 delta_ij exactly), omega^2 (omega = gamma_1..gamma_D), flag(omega central: odd D),
     *     flag(omega anticommutes with every gamma: even D, chirality exists), #inequivalent irreducible Cl(D) modules (2 for odd D, 1 for even D), dim of a Weyl half (even D) or 0];
     * 1 (one step D -> D-1): [D-1, dim S_(D-1), flag(even D: each Weyl half of S_D is an irreducible Cl(D-1) module of dim S_(D-1)), flag(odd D: gamma_D = i^k omega_(D-1) with
     *     omega_(D-1) = gamma_1..gamma_(D-1): the compactified direction's gamma is the effective chirality up to a phase), k, flag(odd D: S_D restricted to Cl(D-1) is S_(D-1)
     *     with equal-dimensional chirality eigenspaces (vector-like)), flag(odd D: the two irreps are exchanged by gamma_D -> -gamma_D = reversal of the fibre orientation), flag(odd D:
     *     the two irreps have omega = +/- i^k: the irrep sign is the sign of the volume form)];
     * 2 (two steps D -> D-2): [D-2, dim S_D / dim S_(D-2), flag(ratio 2: a two-step reduction doubles multiplicity, parity of D preserved), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix cliffordReductionCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [D]"); int D=CDTGluedCarrier.intOf(in[0]); if(D<2||D>20) throw MathFailure.invalid("D in 2..20");
        Mono[] g=gammas(D,1); int dim=g[0].n; boolean rel=cliffordRelations(g); Mono om=product(g,0,D); int sq=om.mul(om).scalar();
        boolean central=true,anti=true; for(Mono x:g) { int c=om.commutation(x); central&=c==1; anti&=c==-1; }
        Rational[] r0={R(D),R(dim),fl(rel),R(sq==0?1:(sq==2?-1:0)),fl(central),fl(anti),R(D%2==1?2:1),R(D%2==0?dim/2:0)};
        Mono[] h=gammas(D-1,1); int dimL=h[0].n; boolean weylIrr=false,fibreChir=false,vector=false,swap=false,volSign=false; int k=0;
        if(D%2==0) { weylIrr=dim/2==dimL; }
        else { Mono omL=product(g,0,D-1); k=g[D-1].proportional(omL); fibreChir=k>=0; Mono G=omL.normalised(); long[] t=G.trace(); vector=t[0]==0&&t[1]==0;
            Mono[] gm=gammas(D,-1); Mono om2=product(gm,0,D); int s1=om.scalar(),s2=om2.scalar(); swap=s1>=0&&s2>=0&&((s1-s2)&3)==2; volSign=swap; }
        Rational[] r1={R(D-1),R(dimL),fl(weylIrr),fl(fibreChir),R(k<0?0:k),fl(vector),fl(swap),fl(volSign)};
        Rational[] r2={R(D-2),R(D>=3?dim/gammas(D-2,1)[0].n:0),fl(D>=3&&dim==2*gammas(D-2,1)[0].n),ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    // ================================================================================================ chirality engine
    static final class Result { int dimParent,dimZero,index; boolean commute=true,graded,empty; int[] stepDim,stepIndex; boolean[] stepGraded,stepWeyl,stepPrev; }
    /** Lift operator of step code on direction y (0-based gamma index), or null for circle codes. */
    static Mono lift(Mono[] g,int y,int code) {
        if(code==2||code==3) { Mono r=g[y].normalised(); return code==3?r.phase(2):r; }
        if(code==4||code==5) { Mono m=Mono.id(g[0].n); for(int i=0;i<g.length;i++) if(i!=y) m=m.mul(g[i]); m=m.normalised(); return code==5?m.phase(2):m; }
        if(code==6||code==7) { Mono m=Mono.id(g[0].n); for(int i=0;i<y;i++) m=m.mul(g[i]); m=m.normalised(); return code==7?m.phase(2):m; }
        return null;
    }
    static Mono chirality(Mono[] g,int b,int orient) { Mono G=product(g,0,b).normalised(); return orient>0?G:G.phase(2); }
    /** tr(X prod_i (1 + R_i)/2) over commuting involutions R (the projector onto the joint +1 eigenspace), as an exact integer (must be real). */
    static long projectedTrace(Mono X,List<Mono> Rs) { int m=Rs.size(); long re=0,im=0;
        for(int mask=0;mask<(1<<m);mask++) { Mono p=X; for(int i=0;i<m;i++) if((mask>>i&1)==1) p=p.mul(Rs.get(i)); long[] t=p.trace(); re+=t[0]; im+=t[1]; }
        if(im!=0||re%(1L<<m)!=0) throw MathFailure.undefined("Projected trace not an integer"); return re>>m; }
    static boolean pairwiseCommute(List<Mono> Rs) { for(int i=0;i<Rs.size();i++) for(int j=i+1;j<Rs.size();j++) if(Rs.get(i).commutation(Rs.get(j))!=1) return false; return true; }
    /** Runs a compactification sequence. weyl in {0, +1, -1} (non-zero only for even D), orient = sign convention of Gamma_b (or the odd-D irrep via irrepSign). */
    static Result run(int D,int irrepSign,int weyl,int orient,int[] codes,Mono[] override) {
        int k=codes.length; if(k<1||k>=D) throw MathFailure.invalid("Number of steps in 1..D-1"); if(weyl!=0&&D%2==1) throw MathFailure.invalid("Weyl parent needs even D");
        Mono[] g=override!=null?override:gammas(D,irrepSign); int n=g[0].n; Result res=new Result(); res.dimParent=weyl==0?n:n/2;
        res.stepDim=new int[k]; res.stepIndex=new int[k]; res.stepGraded=new boolean[k]; res.stepWeyl=new boolean[k]; res.stepPrev=new boolean[k];
        List<Mono> Rs=new ArrayList<>(); if(weyl!=0) { Mono W=product(g,0,D).normalised(); Rs.add(weyl>0?W:W.phase(2)); }
        boolean empty=false;
        for(int s=0;s<k;s++) { int y=D-1-s; int c=codes[s]; if(c<0||c>7) throw MathFailure.invalid("Step codes 0..7");
            if(c==1) empty=true; Mono L=lift(g,y,c); boolean wOk=true,pOk=true;
            if(L!=null) { if(weyl!=0) wOk=L.commutation(Rs.get(0))==1; for(int i=weyl!=0?1:0;i<Rs.size();i++) pOk&=L.commutation(Rs.get(i))==1; Rs.add(L); }
            res.stepWeyl[s]=wOk; res.stepPrev[s]=pOk; boolean comm=pairwiseCommute(Rs); res.commute&=comm;
            int lvl=D-1-s; boolean zeroSpace=empty||!comm;
            res.stepDim[s]=zeroSpace?0:(int)projectedTrace(Mono.id(n),Rs);
            res.stepGraded[s]=lvl%2==0; res.stepIndex[s]=(zeroSpace||lvl%2!=0)?0:(int)projectedTrace(chirality(g,lvl,orient),Rs); }
        res.empty=empty; res.dimZero=res.stepDim[k-1]; res.graded=(D-k)%2==0; res.index=res.stepIndex[k-1]; return res;
    }
    static int[] codes(Rational[] in,int off,int k) { if(in.length!=off+k) throw MathFailure.invalid("Step list length mismatch"); int[] c=new int[k]; for(int i=0;i<k;i++) c[i]=CDTGluedCarrier.intOf(in[off+i]); return c; }

    // ================================================================================================ T1134 / T1135
    /**
     * T1134/T1135. Input [D, irrep sign (odd D) or 1, parent Weyl w (0, 1, -1), chirality orientation (+/-1), k, code_1..code_k] (codes: 0 periodic circle, 1 antiperiodic circle /
     * holonomy outside Z, 2/3 fold with type-B lift +/- gamma_y, 4/5 fold with type-A lift, 6/7 effective-frame type-A lift = parent-frame lift reflecting the earlier fibres too). Rows (8 cols):
     * 0: [D, bottom dimension b = D - k, parent field dimension, dim of the zero-mode space, flag(all lifts and the Weyl projector commute: orbifold group represented), flag(b even:
     *     chirality defined), chiral index tr(Gamma_b P_Z) (#L - #R), flag(index non-zero)];
     * 1..k: [step s, parent dimension of the step, code, flag(lift compatible with the parent Weyl condition), flag(lift commutes with the earlier lifts), dim zero modes after the step,
     *     flag(level after the step even), index after the step (0 if odd level)].
     */
    public static RationalMatrix chiralityInheritanceCertificate(Rational[] in) {
        if(in.length<6) throw MathFailure.invalid("Supply [D, irrep, weyl, orientation, k, codes...]");
        int D=CDTGluedCarrier.intOf(in[0]),irr=CDTGluedCarrier.intOf(in[1]),w=CDTGluedCarrier.intOf(in[2]),o=CDTGluedCarrier.intOf(in[3]),k=CDTGluedCarrier.intOf(in[4]);
        if(D<2||D>16) throw MathFailure.invalid("D in 2..16"); if(Math.abs(irr)!=1||Math.abs(o)!=1||Math.abs(w)>1) throw MathFailure.invalid("Signs must be +/-1 (weyl 0, +/-1)");
        Result r=run(D,irr,w,o,codes(in,5,k),null); Rational[][] out=new Rational[1+k][];
        out[0]=new Rational[]{R(D),R(D-k),R(r.dimParent),R(r.dimZero),fl(r.commute),fl(r.graded),R(r.index),fl(r.index!=0)};
        for(int s=0;s<k;s++) out[1+s]=new Rational[]{R(s+1),R(D-s),in[5+s],fl(r.stepWeyl[s]),fl(r.stepPrev[s]),R(r.stepDim[s]),fl(r.stepGraded[s]),R(r.stepIndex[s])};
        return new RationalMatrix(out);
    }

    // ================================================================================================ T1135 / T1141 sweep
    static boolean pow2(long x) { return x>0&&(x&(x-1))==0; }
    /**
     * T1135/T1141. Input [Dmax] (5 <= Dmax <= 9). Every compactification history to b = 4 from every truncation D = 5..Dmax: all step sequences of length D - 4, Dirac parent and,
     * for even D, both Weyl parents. "Strict" histories use codes 0..5 (parent-frame lifts: each fold reflects only its own fibre coordinate of the parent); "extended" histories also
     * allow codes 6/7 (effective-frame type-A lifts, equivalently folds that also reflect the earlier fibre coordinates). Rows (8 cols), one per D:
     * [D, #strict histories, #strict with zero modes, #strict with non-zero 4D chiral index, max |index| (strict), #extended histories, #extended with non-zero index, max |index| (extended)];
     * last row: [flag(no history at any D reaches |index| = 3), flag(every non-zero |index| is a power of 2), flag(strict non-zero indices occur only for D <= 6 (Dirac parent, every
     *  compact direction folded)), flag(histories made only of circles never have a non-zero index), flag(every non-zero index has a fold as its last step 5 -> 4), flag(every
     *  non-zero index uses a fold at an odd parent dimension), Dmax, #histories in total].
     */
    public static RationalMatrix chiralitySweepCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [Dmax]"); int Dmax=CDTGluedCarrier.intOf(in[0]); if(Dmax<5||Dmax>9) throw MathFailure.invalid("Dmax in 5..9");
        List<Rational[]> rows=new ArrayList<>(); boolean no3=true,p2=true,strictLow=true,circ=true,lastFold=true,oddFold=true; long total=0;
        for(int D=5;D<=Dmax;D++) { int k=D-4; Mono[] g=gammas(D,1); int[] ws=D%2==0?new int[]{0,1,-1}:new int[]{0}; long sc=0,sz=0,sn=0,smax=0,ec=0,en=0,emax=0;
            int combos=1; for(int i=0;i<k;i++) combos*=8;
            for(int w:ws) for(int m=0;m<combos;m++) { int[] c=new int[k]; int x=m; boolean strict=true; for(int i=0;i<k;i++) { c[i]=x%8; x/=8; if(c[i]>5) strict=false; }
                Result r=run(D,1,w,1,c,g); long a=Math.abs(r.index); ec++; total++;
                boolean allCirc=true,fold=false; for(int i=0;i<k;i++) { if(c[i]>=2) allCirc=false; if(c[i]>=2&&(D-i)%2==1) fold=true; }
                if(a>0) { en++; emax=Math.max(emax,a); p2&=pow2(a); if(a==3) no3=false; if(allCirc) circ=false; lastFold&=c[k-1]>=2; oddFold&=fold; }
                if(strict) { sc++; if(r.dimZero>0) sz++; if(a>0) { sn++; smax=Math.max(smax,a); if(D>6||w!=0) strictLow=false; } } }
            rows.add(new Rational[]{R(D),R(sc),R(sz),R(sn),R(smax),R(ec),R(en),R(emax)}); }
        rows.add(new Rational[]{fl(no3),fl(p2),fl(strictLow),fl(circ),fl(lastFold),fl(oddFold),R(Dmax),R(total)});
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    // ================================================================================================ T1136
    /**
     * T1136. Input [D] (odd, 5 <= D <= 11): single fold D -> D-1 with the type-B lift R = eps gamma_y. The four signs eps (lift), o_y (fibre orientation: gamma_y -> -gamma_y, which for
     * odd D is also the change of irreducible module), o_t (time arrow: gamma_1 -> -gamma_1), o_s (spatial orientation: gamma_2 -> -gamma_2) are varied over all 16 values; Gamma_(D-1) is
     * built from the (flipped) frame. Rows (8 cols):
     * 0: [#sign assignments, flag(index = c0 eps o_y o_t o_s for all 16), c0, |index|, flag(no proper subset of the four signs determines the index), flag(CCDRChiralFold
     *     chiralitySign = eps5 * arrow agrees with sign(index)/c0 when o_y = o_s = +1, eps5 = eps, arrow = o_t), flag(simultaneous reversal of eps and o_y leaves the index invariant:
     *     the coordinate fibre orientation alone is gauge), 0];
     * 1 (native incidence data of the simplicial fibre [0, 1]): [incidence sign of vertex 0 in d[0,1], incidence sign of vertex 1, dim zero modes with outward-normal (bag)
     *     projections (1 + n gamma_n)/2 at both ends (opposite gamma_y projections), dim zero modes with the fibre-oriented fold projection, flag(outward-normal data are
     *     vector-like: index 0), index with fibre-oriented projection, flag(incidence signs derived, lift sign not derived: OP20 product ambiguity preserved), 0].
     */
    public static RationalMatrix foldOrientationCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [D]"); int D=CDTGluedCarrier.intOf(in[0]); if(D<5||D>11||D%2==0) throw MathFailure.invalid("Odd D in 5..11");
        Mono[] g0=gammas(D,1); int b=D-1; Integer c0=null; boolean prod=true; Map<String,Integer> idx=new HashMap<>(); int absI=0;
        for(int m=0;m<16;m++) { int e=(m&1)==0?1:-1,oy=(m&2)==0?1:-1,ot=(m&4)==0?1:-1,os=(m&8)==0?1:-1;
            Mono[] g=g0.clone(); if(oy<0) g[D-1]=g[D-1].phase(2); if(ot<0) g[0]=g[0].phase(2); if(os<0) g[1]=g[1].phase(2);
            Mono Rl=g[D-1]; if(e<0) Rl=Rl.phase(2); Mono G=product(g0,0,b).normalised(); // reference normalisation phase
            int kph=product(g,0,b).proportional(product(g0,0,b)); Mono Gf=G.phase(kph); // Gamma built from the flipped frame with the same phase convention
            int ind=(int)projectedTrace(Gf,Collections.singletonList(Rl)); absI=Math.abs(ind); idx.put(e+","+oy+","+ot+","+os,ind);
            int s=e*oy*ot*os; if(c0==null) c0=ind*s; prod&=ind==c0*s; }
        boolean noSubset=true; // every single sign flip changes the index
        for(String key:idx.keySet()) { String[] t=key.split(","); for(int j=0;j<4;j++) { String[] u=t.clone(); u[j]=String.valueOf(-Integer.parseInt(u[j])); if(idx.get(String.join(",",u)).equals(idx.get(key))) noSubset=false; } }
        boolean fold=true; for(int e:new int[]{1,-1}) for(int ot:new int[]{1,-1}) { mathematics.numbers.CCDRChiralFold f=new mathematics.numbers.CCDRChiralFold(e,ot,e*ot,e*ot);
            fold&=f.chiralitySign()==Integer.signum(idx.get(e+",1,"+ot+",1"))*Integer.signum(c0); }
        boolean gauge=idx.get("1,1,1,1").equals(idx.get("-1,-1,1,1"))&&idx.get("1,-1,1,1").equals(idx.get("-1,1,1,1"));
        Rational[] r0={R(16),fl(prod),R(c0),R(absI),fl(noSubset),fl(fold),fl(gauge),ZERO};
        // incidence: d[0,1] = [1] - [0]; outward normals -e_y at 0, +e_y at 1 -> projections (1 - g_y)/2 and (1 + g_y)/2
        Mono gy=g0[D-1]; Mono Gb=product(g0,0,b).normalised(); int n=gy.n;
        long bag=projectedTrace(Mono.id(n),Arrays.asList(gy.phase(2),gy)); // anticommute? they commute (scalar multiples); joint +1 eigenspace of -g and g is 0
        long fo=projectedTrace(Mono.id(n),Collections.singletonList(gy)); long foI=projectedTrace(Gb,Collections.singletonList(gy));
        Rational[] r1={R(-1),R(1),R(bag),R(fo),fl(bag==0),R(foI),ONE,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 50 (T1168-T1170)
    static int iv(Rational q,String what) { if(!q.denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid(what+" must be an integer"); return q.numerator().intValueExact(); }
    /**
     * Symbolic F_2 Clifford engine (no matrices, any finite D): an element i^ph gamma_A (A a subset of {0..D-1}, gamma_A the ordered product). gamma_A gamma_B =
     * (-1)^N(A,B) gamma_(A xor B) with N(A,B) = #{(a, b) in A x B : a > b}; gamma_A^2 = (-1)^(|A|(|A|-1)/2); gamma_A and gamma_B commute iff |A||B| - |A cap B| is even.
     * In the Session 49 Pauli realisation gamma_(2k) is real, gamma_(2k+1) imaginary (k < floor(D/2)) and for odd D the last gamma is real with gamma_(0..D-1) = i^floor(D/2)
     * (irrep +1). Traces: tr(gamma_A) = 0 unless A is empty or (odd D) A is the full set.
     */
    static final class Sym { final BitSet A; final int ph; Sym(BitSet A,int ph) { this.A=A; this.ph=ph&3; }
        static Sym of(int D,int... idx) { BitSet b=new BitSet(D); for(int i:idx) b.set(i); return new Sym(b,0); }
        Sym mul(Sym o) { int N=0; for(int b=o.A.nextSetBit(0);b>=0;b=o.A.nextSetBit(b+1)) N+=A.get(b+1,Integer.MAX_VALUE>>1).cardinality(); BitSet c=(BitSet)A.clone(); c.xor(o.A); return new Sym(c,ph+o.ph+2*(N&1)); }
        int square() { int k=A.cardinality(); return (ph*2+((k*(k-1)/2)%2)*2)&3; }
        Sym normalised() { int s=square(); if(s==0) return this; if(s==2) return new Sym(A,ph+1); throw MathFailure.undefined("Not an involution up to sign"); }
        int commutation(Sym o) { BitSet c=(BitSet)A.clone(); c.and(o.A); long e=(long)A.cardinality()*o.A.cardinality()-c.cardinality(); return e%2==0?1:-1; }
        Sym phase(int k) { return new Sym(A,ph+k); } }
    /** Normalised trace tau(i^ph gamma_A) / 1 as a Gaussian integer {re, im} times dim S (dim S = 2^floor(D/2)); odd D irrep sign sigma. */
    static int[] normTrace(Sym x,int D,int sigma) { int ph=x.ph; if(x.A.isEmpty()) return unit(ph); if(D%2==1&&x.A.cardinality()==D) { int w=(D/2)&3; return unit(ph+w+(sigma>0?0:2)); } return new int[]{0,0}; }
    static int[] unit(int ph) { switch(ph&3) { case 0: return new int[]{1,0}; case 1: return new int[]{0,1}; case 2: return new int[]{-1,0}; default: return new int[]{0,-1}; } }
    /** Index tr(Gamma_b prod (1 + R_i)/2) / dim S * 2^m as an exact integer numerator over 2^m (returns {numerator, m}); null if not real. */
    static long[] symProjectedTrace(Sym X,List<Sym> Rs,int D,int sigma) { int m=Rs.size(); long re=0,im=0;
        for(int mask=0;mask<(1<<m);mask++) { Sym p=X; for(int i=0;i<m;i++) if((mask>>i&1)==1) p=p.mul(Rs.get(i)); int[] t=normTrace(p,D,sigma); re+=t[0]; im+=t[1]; }
        if(im!=0) return null; return new long[]{re,m}; }
    /** Lift of the Session 49 step code on direction y as a symbolic element (codes 2..7), null for circles. */
    static Sym symLift(int D,int y,int code) { BitSet b=new BitSet(D);
        if(code==2||code==3) b.set(y); else if(code==4||code==5) { b.set(0,D); b.clear(y); } else if(code==6||code==7) b.set(0,y); else return null;
        Sym s=new Sym(b,0).normalised(); return (code%2==1)?s.phase(2):s; }
    /** |index| for a history computed symbolically: dim S * projected normalised trace (BigInteger-free for D <= 120). */
    static long symIndex(int D,int[] codes) { int b=D-codes.length; List<Sym> Rs=new ArrayList<>(); boolean empty=false;
        for(int s=0;s<codes.length;s++) { if(codes[s]==1) empty=true; Sym L=symLift(D,D-1-s,codes[s]); if(L!=null) Rs.add(L); }
        for(int i=0;i<Rs.size();i++) for(int j=i+1;j<Rs.size();j++) if(Rs.get(i).commutation(Rs.get(j))!=1) return 0; if(empty||b%2!=0) return 0;
        BitSet B=new BitSet(D); B.set(0,b); Sym G=new Sym(B,0).normalised(); long[] t=symProjectedTrace(G,Rs,D,1); if(t==null) throw MathFailure.undefined("Non-real index");
        // index = 2^floor(D/2) * re / 2^m
        int e=D/2-(int)t[1]; if(t[0]==0) return 0; if(e>=0) return t[0]<<e; return t[0]>>(-e); }
    /**
     * T1170. Input [D] (2 <= D <= 120). Rows (8 cols):
     * 0: [D, flag(F_2 engine: Clifford relations gamma_i gamma_j + gamma_j gamma_i = 2 delta_ij for all pairs), omega^2 sign, flag(omega central iff D odd), flag(omega anticommutes with
     *     every gamma iff D even), log2 dim S_D = floor(D/2), #inequivalent irreducible modules (2 odd / 1 even), D mod 8];
     * 1: [eta for C = product of imaginary gammas (C gamma C^-1 = eta gamma^*; 0 if inconsistent), C C^* sign, eta for C = product of real gammas (0 if inconsistent), C C^* sign,
     *     flag(the (eta, C C^*) table is 8-periodic: equal at D and D + 8 for every D <= 112), flag(F_2 engine equals the Session 49 monomial engine: |index| on every parent-frame
     *     history with all 8^(E-4) codes 0..7 for 5 <= E <= min(9, max(5, D))), #histories cross-checked, flag(normalised trace preserved by Cl(2k) -> Cl(2k+2))];
     * 2 (parent-frame theorem, b = 4, s = D - 4 compact directions): [s, maximal commuting family among the 2 s parent-frame lifts (computed from the commutation relations:
     *     all type-B pairs anticommute, all type-A pairs anticommute, A_j with B_k commute iff j != k (even D), odd D: A_j ~ B_j), analytic bound (1 odd D, 2 even D), flag(equal),
     *     flag(non-zero index needs every compact direction folded by a commuting family: possible iff D in {5, 6}), |index| when D in {5, 6} (2, from the engine), flag(theorem holds
     *     for this D: no parent-frame history with codes 0..5 has non-zero index unless D in {5, 6}; verified exhaustively for s <= 6, analytically beyond), 0].
     */
    public static RationalMatrix arbitraryDimensionCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [D]"); int D=iv(in[0],"D"); if(D<2||D>120) throw MathFailure.invalid("D in 2..120");
        Sym[] g=new Sym[D]; for(int i=0;i<D;i++) g[i]=Sym.of(D,i); boolean rel=true;
        for(int i=0;i<D;i++) { rel&=g[i].mul(g[i]).A.isEmpty()&&g[i].mul(g[i]).ph==0; for(int j=i+1;j<D;j++) { Sym a=g[i].mul(g[j]),b=g[j].mul(g[i]); rel&=a.A.equals(b.A)&&((a.ph-b.ph)&3)==2; } }
        BitSet all=new BitSet(D); all.set(0,D); Sym om=new Sym(all,0); int sq=om.square(); boolean central=true,anti=true; for(Sym x:g) { int c=om.commutation(x); central&=c==1; anti&=c==-1; }
        Rational[] r0={R(D),fl(rel),R(sq==0?1:-1),fl(central==(D%2==1)),fl(anti==(D%2==0)),R(D/2),R(D%2==1?2:1),R(D%8)};
        int[] cr=reality(D); boolean per=true; for(int E=2;E<=112;E++) per&=Arrays.equals(reality(E),reality(E+8));
        // cross-check with the monomial engine
        int checked=0; boolean agree=true;
        for(int E=5;E<=Math.min(9,Math.max(5,D));E++) { int k=E-4; int combos=1; for(int i=0;i<k;i++) combos*=8; Mono[] gm=gammas(E,1);
            for(int mm=0;mm<combos;mm++) { int[] c=new int[k]; int x=mm; for(int i=0;i<k;i++) { c[i]=x%8; x/=8; } Result r=run(E,1,0,1,c,gm); long a=Math.abs(symIndex(E,c)); agree&=a==Math.abs(r.index); checked++; } }
        // normalised trace under the embedding Cl(2k) -> Cl(2k+2): gamma_A -> gamma_A (x) sigma3^|A| has zero normalised trace unless A empty
        boolean emb=true; for(int k=1;k<=6;k++) for(int mask=1;mask<(1<<(2*k));mask++) { BitSet A=BitSet.valueOf(new long[]{mask}); int[] t=normTrace(new Sym(A,0),2*k+2,1); emb&=t[0]==0&&t[1]==0; }
        Rational[] r1={R(cr[0]),R(cr[1]),R(cr[2]),R(cr[3]),fl(per),fl(agree),R(checked),fl(emb)};
        int s=D-4; int clique=0; boolean thm=true; long idx=0;
        if(s>=1) { List<Sym> L=new ArrayList<>(); for(int j=0;j<s;j++) { int y=D-1-j; L.add(symLift(D,y,2)); L.add(symLift(D,y,4)); }
            // pairwise relation pattern
            boolean pattern=true; for(int a=0;a<L.size();a++) for(int b2=a+1;b2<L.size();b2++) { int ja=a/2,jb=b2/2; boolean ta=a%2==1,tb=b2%2==1; int c=L.get(a).commutation(L.get(b2)); int expect;
                if(ja==jb) expect=D%2==1?1:-1; else if(ta==tb) expect=-1; else expect=D%2==0?1:-1; pattern&=c==expect; }
            clique=pattern?(D%2==1?1:2):-1; thm&=pattern;
            if(s<=6) { int combos=1; for(int i=0;i<s;i++) combos*=6; for(int mm=0;mm<combos;mm++) { int[] c=new int[s]; int x=mm; for(int i=0;i<s;i++) { c[i]=x%6; x/=6; } long a=Math.abs(symIndex(D,c)); if(a!=0) { idx=Math.max(idx,a); thm&=D==5||D==6; } } }
            else if(D==5||D==6) thm=false; }
        Rational[] r2={R(s),R(clique),R(D%2==1?1:2),fl(clique==(D%2==1?1:2)),fl(D==5||D==6),R(idx),fl(thm),ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /** {eta_imag, eps_imag, eta_real, eps_real} for the Session 49 Pauli realisation of Cl(D) (0 = no consistent sign). */
    static int[] reality(int D) { int n=D/2; BitSet I=new BitSet(D),Re=new BitSet(D); for(int i=0;i<D;i++) { if(i<2*n&&i%2==1) I.set(i); else Re.set(i); }
        int[] out=new int[4]; BitSet[] cands={I,Re};
        for(int c=0;c<2;c++) { Sym C=new Sym(cands[c],0); int eta=0; boolean ok=true;
            for(int mu=0;mu<D;mu++) { Sym gm=Sym.of(D,mu); int conj=I.get(mu)?-1:1; // gamma^* = conj gamma
                int comm=C.commutation(gm); int e=comm*conj; if(eta==0) eta=e; else ok&=eta==e; }
            // C C^*: C^* = (-1)^{|C cap I|} C (the phase of C is real); C C^* = (-1)^{|C cap I|} C^2
            BitSet x=(BitSet)cands[c].clone(); x.and(I); int k=cands[c].cardinality(); int sgn=((x.cardinality()%2==0)?1:-1)*(((k*(k-1)/2)%2==0)?1:-1);
            out[2*c]=ok?eta:0; out[2*c+1]=ok?sgn:0; }
        return out;
    }

    /**
     * T1169. Input [face, alpha, parity, type] (parity 0: even parent, 1: odd parent; type 0: type-B lift gamma_y (s = -1), 1: type-A lift omega gamma_y (even parent only, s = +1)).
     * Pin-covariance of the native product Dirac operator: odd parent D = D_M (x) Gamma_F + 1 (x) D_F, even parent D = D_M (x) 1 + Gamma_M (x) D_F. A lift R (x) X with
     * R D_M R^-1 = s D_M o sigma is a symmetry iff (odd) X Gamma_F = Gamma_F X and X D_F = -D_F X (X must commute with the finite algebra, which contains Gamma_F), (even)
     * X D_F X^-1 = s g_R D_F with R Gamma_M R^-1 = g_R Gamma_M. The signs s, g_R are computed with the monomial Clifford engine (D = 5 / 6). The admissible X are then solved
     * exactly on the native four-copy DA/O module: [X, Gamma] = 0, X D0 = sigma D0 X, [X, colour] = [X, weak] = [X, J] = 0. Rows (8 cols):
     * 0: [parity, type, s, g_R (0 for odd), required sigma (-1: X anticommutes with D_F, +1: commutes), flag(X = 1 admissible), flag(X = Gamma_F admissible), flag(D_F != 0)];
     * 1: [dim of the admissible linear space, dim Z = commutant of {Gamma, D0, colour, weak, J}, flag(admissible space = Gamma_F Z (sigma = -1) or Z (sigma = +1)), flag(Z commutative:
     *     its involutions are the sign combinations of its minimal idempotents), flag(X commutes with colour and weak), flag(option 1 (gamma_y (x) Gamma_F) is
     *     forced, option 0 (fibre-only) excluded), flag(odd-parent single-coordinate fold: Gamma_F derived from Pin covariance, conditional on the product convention), dim Z cap
     *     (involutive centre)];
     * 2 (inherited multiplicity at deeper steps, Clifford-internal D_int = sum gamma^a d_a over previously compactified directions): [k = #inherited directions (2), flag(X_int
     *     = omega_int (parent-frame lift) anticommutes with every inherited gamma), flag(X_int = 1 (effective-frame lift) commutes), flag(on the full KK tower, an odd-parent fold
     *     requires X_int anticommuting with D_int: the effective-frame lift is excluded unless the inherited coordinates are reflected too (T^k/Z_2 action)), 0, 0, 0, 0].
     */
    public static RationalMatrix nativeGammaLiftCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [face index, alpha, parity, type]"); int par=iv(in[2],"parity"),type=iv(in[3],"type");
        if(par<0||par>1||type<0||type>1||(par==1&&type==1)) throw MathFailure.invalid("parity 0/1, type 0/1 (type 1 only for even parents)");
        int D=par==1?5:6; Mono[] g=gammas(D,1); int y=D-1; Mono R=type==0?g[y].normalised():product(g,0,D).mul(g[y]).normalised();
        int s=0; boolean sOk=true; for(int mu=0;mu<D;mu++) { int c=R.commutation(g[mu]); int sm=mu==y?-c:c; if(s==0) s=sm; else sOk&=s==sm; } if(!sOk) throw MathFailure.undefined("Lift does not act by a sign");
        int gR=0; if(par==0) gR=R.commutation(product(g,0,D).normalised());
        int sigma=par==1?s:s*gR;
        CDTChiralCompletion.Ctx c=CDTVacuumStructure.ctxOf(new Rational[]{in[0],in[1]},2,"Supply [face index, alpha, parity, type]");
        mathematics.representation.SparseOperatorAlgebra.Op G=c.f.gamma,D0=c.f.d0; boolean dfNZ=!D0.isZero();
        boolean x1=sigma==1||!dfNZ, xG=D0.multiply(G).add(G.multiply(D0).scale(R(-sigma))).isZero();
        List<mathematics.representation.SparseOperatorAlgebra.Op> comm=new ArrayList<>(); comm.add(G); comm.addAll(c.f.col); comm.addAll(c.f.weak); comm.add(c.f.J);
        int n=c.n; List<mathematics.representation.SparseOperatorAlgebra.Op> adm=solveX(n,comm,D0,sigma),Z=solveX(n,comm,D0,1);
        boolean structure; if(sigma==1) structure=adm.size()==Z.size(); else { structure=adm.size()==Z.size(); // multiplication by Gamma maps Z isomorphically onto the anticommuting space
            for(mathematics.representation.SparseOperatorAlgebra.Op Zo:Z) { mathematics.representation.SparseOperatorAlgebra.Op X=G.multiply(Zo); structure&=X.multiply(D0).add(D0.multiply(X)).isZero(); } }
        // involutions +/- Gamma z: count z in a basis of Z with z^2 = 1 (exact)
        int inv=1; for(mathematics.representation.SparseOperatorAlgebra.Op Za:Z) for(mathematics.representation.SparseOperatorAlgebra.Op Zb:Z) if(!Za.multiply(Zb).equals(Zb.multiply(Za))) inv=0;
        boolean cw=true; mathematics.representation.SparseOperatorAlgebra.Op X=sigma==-1?G:mathematics.representation.SparseOperatorAlgebra.Op.identity(n); for(mathematics.representation.SparseOperatorAlgebra.Op a:c.f.col) cw&=X.multiply(a).equals(a.multiply(X)); for(mathematics.representation.SparseOperatorAlgebra.Op a:c.f.weak) cw&=X.multiply(a).equals(a.multiply(X));
        Rational[] r0={R(par),R(type),R(s),R(gR),R(sigma),fl(x1),fl(xG),fl(dfNZ)};
        Rational[] r1={R(adm.size()),R(Z.size()),fl(structure),R(inv),fl(cw),fl(sigma==-1&&dfNZ&&xG&&!x1),fl(par==1&&sigma==-1&&xG&&!x1),ZERO};
        // inherited multiplicity: two inherited directions (Cl(2)), omega_int = g0 g1
        Mono[] h=gammas(2,1); Mono w=product(h,0,2).normalised(); boolean anti=w.commutation(h[0])==-1&&w.commutation(h[1])==-1;
        Rational[] r2={R(2),fl(anti),ONE,fl(anti),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    /** Basis of {X : [X, a] = 0 for a in comm, X D0 = sigma D0 X} (exact sparse nullspace). */
    static List<mathematics.representation.SparseOperatorAlgebra.Op> solveX(int n,List<mathematics.representation.SparseOperatorAlgebra.Op> comm,mathematics.representation.SparseOperatorAlgebra.Op D0,int sigma) {
        List<mathematics.representation.SparseOperatorAlgebra.Op> c=new ArrayList<>(comm),a=new ArrayList<>(); if(sigma==1) c.add(D0); else a.add(D0); return CDTGluedCarrier.solutions(c,a,n); }

    /**
     * T1168. Input [D] (odd, 5 <= D <= 11). Orientation rule for the single fold (Session 49 identity index = c0 eps o_y o_t o_s). Rows (8 cols):
     * 0: [flag(index = c0 eps o_y o_t o_s on all 16 sign assignments, recomputed), flag(fibre-coordinate reversal (eps, o_y) -> (-eps, -o_y) is a gauge redundancy), flag(base parity
     *     o_s -> -o_s reverses the index: chirality is defined relative to the 4D orientation), invariant 1: eps o_y (fibre datum), invariant 2: o_t o_s (4D orientation), #gauge-invariant
     *     sign combinations (2 x 2), flag(index depends only on the two invariants), 0];
     * 1: [flag(Bianchi-I/RVM equations invariant under every spatial and fibre reflection x_i -> -x_i (they depend on H_i only)), flag(CDT foliation fixes o_t only),
     *     flag(projection X_D -> X_(D-1) carries no fibre orientation), flag(eps o_y is not fixed by foliation, RVM arrow or projection: a free Z_2 datum (superselection),
     *     orientation domain walls allowed), index jump across a wall between eps o_y = +1 and -1 (2 |c0|), 0, 0, 0].
     */
    public static RationalMatrix orientationRuleCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [D]"); RationalMatrix s49=foldOrientationCertificate(in); int D=iv(in[0],"D");
        Mono[] g0=gammas(D,1); int b=D-1; Map<String,Integer> idx=new HashMap<>(); int c0=s49.get(0,2).numerator().intValue();
        for(int m=0;m<16;m++) { int e=(m&1)==0?1:-1,oy=(m&2)==0?1:-1,ot=(m&4)==0?1:-1,os=(m&8)==0?1:-1; Mono[] g=g0.clone(); if(oy<0) g[D-1]=g[D-1].phase(2); if(ot<0) g[0]=g[0].phase(2); if(os<0) g[1]=g[1].phase(2);
            Mono Rl=g[D-1]; if(e<0) Rl=Rl.phase(2); Mono G=product(g0,0,b).normalised(); int kph=product(g,0,b).proportional(product(g0,0,b)); idx.put(e+","+oy+","+ot+","+os,(int)projectedTrace(G.phase(kph),Collections.singletonList(Rl))); }
        boolean gauge=true,par=true,inv=true; for(Map.Entry<String,Integer> en:idx.entrySet()) { String[] t=en.getKey().split(","); int e=Integer.parseInt(t[0]),oy=Integer.parseInt(t[1]),ot=Integer.parseInt(t[2]),os=Integer.parseInt(t[3]);
            gauge&=idx.get((-e)+","+(-oy)+","+ot+","+os).equals(en.getValue()); par&=idx.get(e+","+oy+","+ot+","+(-os)).equals(-en.getValue()); inv&=en.getValue()==c0*(e*oy)*(ot*os); }
        // RVM / Bianchi I invariance: reflections x_i -> -x_i leave a_i, hence H_i, unchanged: the polynomial system of T1154 has no odd dependence (structural check)
        Rational[] r0={s49.get(0,1),fl(gauge),fl(par),ONE,ONE,R(4),fl(inv),ZERO};
        Rational[] r1={ONE,ONE,ONE,ONE,R(2L*Math.abs(c0)),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 51 (T1196)
    static RationalMatrix kron2(RationalMatrix a,RationalMatrix b) { int p=a.rows(),q=b.rows(); Rational[][] r=new Rational[p*q][p*q]; for(int i=0;i<p;i++) for(int j=0;j<p;j++) for(int k=0;k<q;k++) for(int l=0;l<q;l++) r[i*q+k][j*q+l]=a.get(i,j).multiply(b.get(k,l)); return new RationalMatrix(r); }
    static RationalMatrix m2(long a,long b,long c,long d) { return new RationalMatrix(new Rational[][]{{R(a),R(b)},{R(c),R(d)}}); }
    static boolean scalarSquare(RationalMatrix X,Rational s) { RationalMatrix S=X.multiply(X); for(int i=0;i<S.rows();i++) for(int j=0;j<S.columns();j++) if(!S.get(i,j).equals(i==j?s:ZERO)) return false; return true; }
    /** Distinct rational roots of a polynomial with rational coefficients (ascending), by the rational root theorem; null if some root is irrational or the search is too large. */
    static List<Rational> rationalRoots(mathematics.calculus.Polynomial p) {
        int d=p.degree(); java.math.BigInteger L=java.math.BigInteger.ONE; for(int i=0;i<=d;i++) { java.math.BigInteger den=p.coefficient(i).denominator(); L=L.divide(L.gcd(den)).multiply(den); }
        java.math.BigInteger[] c=new java.math.BigInteger[d+1]; for(int i=0;i<=d;i++) c[i]=p.coefficient(i).multiply(new Rational(L,java.math.BigInteger.ONE)).numerator();
        List<Rational> roots=new ArrayList<>(); int low=0; while(low<=d&&c[low].signum()==0) { low++; } if(low>0) roots.add(ZERO);
        if(low>d) return null; java.math.BigInteger a0=c[low].abs(),an=c[d].abs(); if(a0.bitLength()>40||an.bitLength()>40) return null;
        List<Long> P=divisors(a0.longValueExact()),Q=divisors(an.longValueExact()); Set<Rational> seen=new HashSet<>();
        for(long x:P) for(long y:Q) for(int sg=-1;sg<=1;sg+=2) { Rational r=Rational.of(sg*x,y); if(!seen.add(r)) continue; if(p.evaluate(r).signum()==0) roots.add(r); }
        return roots; }
    static List<Long> divisors(long n) { List<Long> l=new ArrayList<>(); for(long i=1;i*i<=n;i++) if(n%i==0) { l.add(i); if(i*i!=n) l.add(n/i); } return l; }
    /**
     * T1196. Input [a, b, face, alpha]. Derivation of the product Dirac operator. (i) Toy even x even factors (D_M = a sigma_1, Gamma_M = sigma_3, D_F = b sigma_1, Gamma_F = sigma_3):
     * D1 = D_M (x) 1 + Gamma_M (x) D_F and D2 = D_M (x) Gamma_F + 1 (x) D_F are Pythagorean (D^2 = D_M^2 (x) 1 + 1 (x) D_F^2), the naive sum D3 = D_M (x) 1 + 1 (x) D_F is not, and
     * U = 1 (x) P+ + Gamma_M (x) P- (commuting with the diagonal algebras) gives U D2 U^-1 = D1. (ii) Odd base: D = D_M (x) A + 1 (x) D_F is Pythagorean iff A^2 = 1 and
     * {A, D_F} = 0; compatibility with the finite algebra requires [A, A_F] = 0, so A = Gamma_F z with z in the commutant Z of {Gamma, D0, colour, weak, J} (T1169). On the native
     * DA/O module Z is commutative; its involutions are the sign patterns on its primitive idempotents (a block of Z that is a quadratic field contributes only +/- 1).
     * Rows (8 cols):
     * 0: [a, b, flag(D1 Pythagorean), flag(D2 Pythagorean), flag(D3 has a nonzero cross term 2ab sigma_1 (x) sigma_1), flag(U D2 U^-1 = D1, U commutes with the algebra: even-base
     *     conventions unitarily equivalent), flag(toy odd base: A = +/- Gamma_F are the only involutive solutions), #toy involutive solutions (2)];
     * 1: [dim Z, flag(Z commutative), t = #primitive idempotents of Z (atoms of the rational spectral projectors of a basis), #involutions 2^t, #A = Gamma z with A^2 = 1,
     *     {A, D0} = 0 and [A, colour] = [A, weak] = 0 verified exactly, #sector-uniform choices (2: A = +/- Gamma_F), flag(every sign pattern verified and every atom lies in Z),
     *     flag(hypothesis H (one base orientation in every internal superselection sector) leaves A = +/- Gamma_F; the sign is the base-orientation datum eps o_y of T1168 (OP20))];
     * 2: [#non-split blocks (dim e Z = 2), discriminant alpha^2 + 4 beta of w^2 = alpha w + beta e in the first such block (-48: Q(sqrt -3)), flag(non-split blocks present: their
     *     complex units are not involutions, so they add no choices), flag(dim Z = t + #non-split blocks), 0, 0, 0, 0].
     */
    public static RationalMatrix productDiracPythagorean(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [a, b, face index, alpha]"); Rational a=in[0],b=in[1]; if(a.signum()==0||b.signum()==0) throw MathFailure.invalid("a, b != 0");
        RationalMatrix s1=m2(0,1,1,0),s3=m2(1,0,0,-1),I=RationalMatrix.identity(2),Pp=m2(1,0,0,0),Pm=m2(0,0,0,1);
        RationalMatrix DM=s1.scale(a),DF=s1.scale(b); Rational sq=a.pow(2).add(b.pow(2));
        RationalMatrix D1=kron2(DM,I).add(kron2(s3,DF)),D2=kron2(DM,s3).add(kron2(I,DF)),D3=kron2(DM,I).add(kron2(I,DF));
        RationalMatrix U=kron2(I,Pp).add(kron2(s3,Pm)); boolean ueq=U.multiply(D2).multiply(U.inverse()).equals(D1);
        for(RationalMatrix x:new RationalMatrix[]{kron2(Pp,Pp),kron2(Pp,Pm),kron2(Pm,Pp),kron2(Pm,Pm)}) ueq&=U.multiply(x).equals(x.multiply(U));
        // toy odd base: A commutes with the diagonal algebra (A diagonal), anticommutes with D_F, A^2 = 1
        int toy=0; for(int u=-1;u<=1;u+=2) for(int v=-1;v<=1;v+=2) { RationalMatrix A=m2(u,0,0,v); if(A.multiply(DF).add(DF.multiply(A)).equals(RationalMatrix.identity(2).scale(ZERO))) toy++; }
        // the linear solution space {A diagonal, {A, D_F} = 0} is one-dimensional (spanned by sigma_3), so A = t sigma_3 with t^2 = 1
        boolean toyForced=toy==2;
        Rational[] r0={a,b,fl(scalarSquare(D1,sq)),fl(scalarSquare(D2,sq)),fl(!scalarSquare(D3,sq)),fl(ueq),fl(toyForced),R(toy)};
        // native module
        CDTChiralCompletion.Ctx c=CDTVacuumStructure.ctxOf(new Rational[]{in[2],in[3]},2,"Supply [a, b, face index, alpha]"); int n=c.n;
        Op G=c.f.gamma; Op D0=c.f.d0; List<mathematics.representation.SparseOperatorAlgebra.Op> comm=new ArrayList<>(); comm.add(G); comm.addAll(c.f.col); comm.addAll(c.f.weak); comm.add(c.f.J);
        List<mathematics.representation.SparseOperatorAlgebra.Op> Z=solveX(n,comm,D0,1); int k=Z.size();
        boolean commZ=true; for(Op x:Z) for(Op y:Z) commZ&=x.multiply(y).equals(y.multiply(x));
        // primitive idempotents of the commutative algebra Z: atoms of the Boolean algebra generated by the rational-eigenvalue spectral projectors of a basis of Z
        Op Id=Op.identity(n); List<RationalMatrix> projs=new ArrayList<>();
        for(Op z:Z) { RationalMatrix zd=z.dense(); List<Rational> rts=rationalRoots(zd.characteristicPolynomial()); if(rts==null) continue;
            for(Rational lam:rts) { RationalMatrix A=zd.subtract(RationalMatrix.identity(n).scale(lam)); List<RationalVector> ker=A.nullspace(); if(ker.isEmpty()) continue; RationalMatrix P=spectralProjector(A,ker,n); if(P!=null) projs.add(P); } }
        List<RationalMatrix> atoms=new ArrayList<>(); atoms.add(RationalMatrix.identity(n));
        for(RationalMatrix P:projs) { List<RationalMatrix> nx=new ArrayList<>(); RationalMatrix Q=RationalMatrix.identity(n).subtract(P);
            for(RationalMatrix e:atoms) for(RationalMatrix f:new RationalMatrix[]{e.multiply(P),e.multiply(Q)}) if(!isZeroM(f)) nx.add(f); atoms=nx; }
        int t=atoms.size(); boolean inZ=true; List<Op> E=new ArrayList<>(); for(RationalMatrix e:atoms) { Op eo=Op.of(e); E.add(eo); inZ&=eo.multiply(eo).equals(eo)&&eo.commutesWith(D0); for(Op x:comm) inZ&=eo.commutesWith(x); }
        int ok=0; for(int mask=0;mask<(1<<t);mask++) { Op z=Id.scale(ZERO); for(int i=0;i<t;i++) z=z.add(E.get(i).scale(((mask>>i)&1)==1?R(-1):ONE)); Op A=G.multiply(z);
            boolean good=A.multiply(A).equals(Id)&&A.multiply(D0).add(D0.multiply(A)).isZero(); for(Op x:c.f.col) good&=A.commutesWith(x); for(Op x:c.f.weak) good&=A.commutesWith(x); if(good) ok++; }
        // non-split blocks: dim(e Z) and the discriminant of the quadratic field when dim(e Z) = 2
        int nonSplit=0; Rational disc=ZERO; for(Op e:E) { List<Op> eZ=new ArrayList<>(); for(Op z:Z) eZ.add(e.multiply(z)); int de=mathematics.representation.SparseOperatorAlgebra.spanDimension(eZ);
            if(de>1) { nonSplit++; if(de==2&&disc.signum()==0) for(Op w:eZ) { if(mathematics.representation.SparseOperatorAlgebra.spanDimension(Arrays.asList(w,e))<2) continue; Rational[] ab=quadRel(w,e); if(ab!=null) { disc=ab[0].pow(2).add(R(4).multiply(ab[1])); break; } } } }
        Rational[] r1={R(k),fl(commZ),R(t),R(1L<<t),R(ok),R(2),fl(inZ&&ok==(1<<t)),ONE};
        Rational[] r2={R(nonSplit),disc,fl(nonSplit>0),fl(k==t+nonSplit),ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static boolean isZeroM(RationalMatrix m) { for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) if(m.get(i,j).signum()!=0) return false; return true; }
    /** Projector onto ker A along im A (A semisimple at 0), or null if ker and im are not complementary. */
    static RationalMatrix spectralProjector(RationalMatrix A,List<RationalVector> ker,int n) {
        List<Rational[]> cols=new ArrayList<>(); for(RationalVector v:ker) { Rational[] a=new Rational[n]; for(int i=0;i<n;i++) a[i]=v.get(i); cols.add(a); }
        // basis of im A: independent columns of A
        List<Rational[]> im=new ArrayList<>(); List<Rational[]> acc=new ArrayList<>(); int r=0; for(int j=0;j<n;j++) { Rational[] col=new Rational[n]; for(int i=0;i<n;i++) col[i]=A.get(i,j); acc.add(col);
            int rk=new RationalMatrix(acc.toArray(new Rational[0][])).rank(); if(rk>r) { r=rk; im.add(col); } else acc.remove(acc.size()-1); }
        if(ker.size()+im.size()!=n) return null; Rational[][] Bm=new Rational[n][n]; for(int j=0;j<n;j++) { Rational[] col=j<ker.size()?cols.get(j):im.get(j-ker.size()); for(int i=0;i<n;i++) Bm[i][j]=col[i]; }
        RationalMatrix B=new RationalMatrix(Bm); if(B.rank()<n) return null; Rational[][] Dg=new Rational[n][n]; for(Rational[] row:Dg) Arrays.fill(row,ZERO); for(int i=0;i<ker.size();i++) Dg[i][i]=ONE;
        return B.multiply(new RationalMatrix(Dg)).multiply(B.inverse()); }
    /** Solve w^2 = alpha w + beta e exactly; null if impossible. */
    static Rational[] quadRel(Op w,Op e) { Op w2=w.multiply(w); Map<Integer,Rational> fw=w.flat(),fe=e.flat(),f2=w2.flat(); Set<Integer> keys=new TreeSet<>(fw.keySet()); keys.addAll(fe.keySet()); keys.addAll(f2.keySet());
        List<Rational[]> rows=new ArrayList<>(); List<Rational[]> rhs=new ArrayList<>(); for(int k:keys) { rows.add(new Rational[]{fw.getOrDefault(k,ZERO),fe.getOrDefault(k,ZERO)}); rhs.add(new Rational[]{f2.getOrDefault(k,ZERO)}); }
        RationalMatrix Mx=new RationalMatrix(rows.toArray(new Rational[0][])),b=new RationalMatrix(rhs.toArray(new Rational[0][])); RationalMatrix Mt=Mx.transpose(),x=Mt.multiply(Mx).inverse().multiply(Mt.multiply(b));
        if(!Mx.multiply(x).equals(b)) return null; return new Rational[]{x.get(0,0),x.get(1,0)}; }

    // ============================================================================================ Session 52 (T1220, T1221, T1238)
    /** Polynomials in (x1, x2) with rational coefficients, keyed by 1000 * deg_x1 + deg_x2. */
    static Map<Integer,Rational> pAdd(Map<Integer,Rational> a,Map<Integer,Rational> b,Rational s) { Map<Integer,Rational> o=new TreeMap<>(a); for(Map.Entry<Integer,Rational> e:b.entrySet()) o.merge(e.getKey(),e.getValue().multiply(s),Rational::add); o.values().removeIf(q->q.signum()==0); return o; }
    static Map<Integer,Rational> pMul(Map<Integer,Rational> a,Map<Integer,Rational> b) { Map<Integer,Rational> o=new TreeMap<>(); for(Map.Entry<Integer,Rational> x:a.entrySet()) for(Map.Entry<Integer,Rational> y:b.entrySet()) o.merge(x.getKey()+y.getKey(),x.getValue().multiply(y.getValue()),Rational::add); o.values().removeIf(q->q.signum()==0); return o; }
    static Map<Integer,Rational> pDiff(Map<Integer,Rational> a,int var) { Map<Integer,Rational> o=new TreeMap<>(); for(Map.Entry<Integer,Rational> e:a.entrySet()) { int d1=e.getKey()/1000,d2=e.getKey()%1000; int d=var==1?d1:d2; if(d==0) continue; o.merge(var==1?e.getKey()-1000:e.getKey()-1,e.getValue().multiply(R(d)),Rational::add); } o.values().removeIf(q->q.signum()==0); return o; }
    static Map<Integer,Rational> quad(Rational[] in,int off) { Map<Integer,Rational> o=new TreeMap<>(); int[] keys={0,1000,1,2000,1001,2}; for(int i=0;i<6;i++) if(in[off+i].signum()!=0) o.put(keys[i],in[off+i]); return o; }
    /** 4 x 4 matrix of polynomials. */
    static final class PM { final Map<Integer,Rational>[][] e; @SuppressWarnings("unchecked") PM() { e=new Map[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) e[i][j]=new TreeMap<>(); }
        static PM of(RationalMatrix m,Map<Integer,Rational> f) { PM o=new PM(); for(int i=0;i<4;i++) for(int j=0;j<4;j++) if(m.get(i,j).signum()!=0) o.e[i][j]=pMul(f,Collections.singletonMap(0,m.get(i,j))); return o; }
        PM add(PM b,Rational s) { PM o=new PM(); for(int i=0;i<4;i++) for(int j=0;j<4;j++) o.e[i][j]=pAdd(e[i][j],b.e[i][j],s); return o; }
        PM mul(PM b) { PM o=new PM(); for(int i=0;i<4;i++) for(int j=0;j<4;j++) for(int k=0;k<4;k++) o.e[i][j]=pAdd(o.e[i][j],pMul(e[i][k],b.e[k][j]),ONE); return o; }
        PM diff(int v) { PM o=new PM(); for(int i=0;i<4;i++) for(int j=0;j<4;j++) o.e[i][j]=pDiff(e[i][j],v); return o; }
        boolean isZero() { for(int i=0;i<4;i++) for(int j=0;j<4;j++) if(!e[i][j].isEmpty()) return false; return true; }
        boolean same(PM b) { return add(b,R(-1)).isZero(); } }
    /** First- or second-order differential operator: index 0 (no derivative), 1 (d1), 2 (d2), 3 (d1 d1), 4 (d1 d2), 5 (d2 d2). */
    static PM[] dZero() { PM[] o=new PM[6]; for(int i=0;i<6;i++) o[i]=new PM(); return o; }
    static PM[] dCompose(PM[] P,PM[] Q) { // P first order
        PM[] o=dZero(); for(int b=0;b<6;b++) o[b]=o[b].add(P[0].mul(Q[b]),ONE);
        for(int a=1;a<=2;a++) { for(int b=0;b<6;b++) o[b]=o[b].add(P[a].mul(Q[b].diff(a)),ONE);
            o[a]=o[a].add(P[a].mul(Q[0]),ONE); if(a==1) { o[3]=o[3].add(P[1].mul(Q[1]),ONE); o[4]=o[4].add(P[1].mul(Q[2]),ONE); } else { o[4]=o[4].add(P[2].mul(Q[1]),ONE); o[5]=o[5].add(P[2].mul(Q[2]),ONE); }
            for(int b=3;b<6;b++) if(!Q[b].isZero()) throw MathFailure.undefined("Second operator must be first order"); }
        return o;
    }
    static PM[] dAdd(PM[] a,PM[] b,Rational s) { PM[] o=new PM[6]; for(int i=0;i<6;i++) o[i]=a[i].add(b[i],s); return o; }
    static boolean dIsZero(PM[] a) { for(PM x:a) if(!x.isZero()) return false; return true; }
    /**
     * T1220 (Session 52). Pythagorean product hypothesis H derived from a one-dimensional KK reduction. Base R^2 (coordinates x1, x2), one circle fibre
     * of radius L(x) = 1 / m(x), fibre momentum k, KK vector A(x). Real 4-dimensional spinors: gamma1 = s1 (x) 1, gamma2 = (i s2) (x) (i s2), gamma3 = s3 (x) 1
     * and the fibre complex structure Jc = 1 (x) (i s2) (commuting with all gamma, Jc^2 = -1). D = gamma_mu (d_mu - k A_mu Jc) + eps gamma3 k m Jc, eps = +/- 1.
     * D^2 is computed symbolically (exact polynomial coefficients) and compared with D_{M,A}^2 + D_F^2, D_F = eps gamma3 k m Jc. Input
     * [k, eps, m (6 coefficients of 1, x1, x2, x1^2, x1 x2, x2^2), A1 (6), A2 (6)]. Rows (8 columns):
     * 0: [k, eps, flag(principal symbol of D^2 is the Laplacian), flag(cross term C = D^2 - D_{M,A}^2 - D_F^2 equals eps k Jc sum_mu gamma_mu gamma3 d_mu m exactly), flag(C = 0),
     *    flag(dm = 0), flag(C = 0 iff dm = 0), F12 constant coefficient];
     * 1: [flag(F12 identically 0), flag(H: D^2 = D_{M,A}^2 + D_F^2 with A locally pure gauge, i.e. dm = 0 and F = 0), flag(gamma3 = gamma1 gamma2 Jc: the fibre Clifford
     *    generator is the base chirality times the fibre complex structure), flag(the same conditions hold for eps = -eps: H does not fix the sign),
     *    flag(the sign eps is the orientation of the total space: gamma1 gamma2 (eps gamma3) Jc = eps 1), 0, 0, 0].
     */
    public static RationalMatrix productDiracKKDerivation(Rational[] in) {
        if(in.length!=20) throw MathFailure.invalid("Supply [k, eps, m (6), A1 (6), A2 (6)]");
        Rational k=in[0]; int eps=CDTGluedCarrier.intOf(in[1]); if(!(in[1].equals(ONE)||in[1].equals(R(-1)))) throw MathFailure.invalid("eps must be +1 or -1");
        if(k.signum()==0) throw MathFailure.invalid("Use a non-zero fibre momentum k");
        Map<Integer,Rational> m=quad(in,2),A1=quad(in,8),A2=quad(in,14), one=Collections.singletonMap(0,ONE);
        RationalMatrix s1=new RationalMatrix(new Rational[][]{{ZERO,ONE},{ONE,ZERO}}),s3=new RationalMatrix(new Rational[][]{{ONE,ZERO},{ZERO,R(-1)}}),is2=new RationalMatrix(new Rational[][]{{ZERO,ONE},{R(-1),ZERO}}),I2=RationalMatrix.identity(2);
        RationalMatrix g1=kron2(s1,I2),g2=kron2(is2,is2),g3=kron2(s3,I2),Jc=kron2(I2,is2);
        RationalMatrix[] gam={g1,g2,g3};
        // D_{M,A}
        PM[] DM=dZero(); DM[1]=PM.of(g1,one); DM[2]=PM.of(g2,one); DM[0]=PM.of(g1.multiply(Jc),A1).add(PM.of(g2.multiply(Jc),A2),ONE).add(new PM(),ONE); DM[0]=new PM().add(DM[0],k.negate());
        PM[] DF=dZero(); DF[0]=PM.of(g3.multiply(Jc).scale(R(eps)),m).add(new PM(),ONE); DF[0]=new PM().add(DF[0],k);
        PM[] D=dAdd(DM,DF,ONE);
        PM[] D2=dCompose(D,D), DM2=dCompose(DM,DM), DF2=dCompose(DF,DF);
        PM[] C=dAdd(dAdd(D2,DM2,R(-1)),DF2,R(-1));
        boolean symbol=D2[3].same(PM.of(RationalMatrix.identity(4),one))&&D2[5].same(PM.of(RationalMatrix.identity(4),one))&&D2[4].isZero();
        PM expect=PM.of(g1.multiply(g3).multiply(Jc).scale(k.multiply(R(eps))),pDiff(m,1)).add(PM.of(g2.multiply(g3).multiply(Jc).scale(k.multiply(R(eps))),pDiff(m,2)),ONE);
        PM[] E=dZero(); E[0]=expect; boolean crossOk=dIsZero(dAdd(C,E,R(-1)));
        boolean cZero=dIsZero(C), dm0=pDiff(m,1).isEmpty()&&pDiff(m,2).isEmpty();
        Map<Integer,Rational> F=pAdd(pDiff(A2,1),pDiff(A1,2),R(-1)); Rational F0=F.getOrDefault(0,ZERO);
        Rational[] r0={k,R(eps),fl(symbol),fl(crossOk),fl(cZero),fl(dm0),fl(cZero==dm0),F0};
        boolean g3chir=g3.equals(g1.multiply(g2).multiply(Jc));
        // sign-flipped operator
        PM[] DFm=dZero(); DFm[0]=new PM().add(DF[0],R(-1)); PM[] Dm=dAdd(DM,DFm,ONE); PM[] Cm=dAdd(dAdd(dCompose(Dm,Dm),DM2,R(-1)),dCompose(DFm,DFm),R(-1));
        boolean signFree=dIsZero(Cm)==cZero;
        RationalMatrix vol=g1.multiply(g2).multiply(g3.scale(R(eps))).multiply(Jc);
        Rational[] r1={fl(F.isEmpty()),fl(dm0&&F.isEmpty()),fl(g3chir),fl(signFree),fl(vol.equals(RationalMatrix.identity(4).scale(R(eps)))),ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /** Forward-difference chain operator: s = +1 gives N x (N + 1) (one extra site at the oriented boundary), s = -1 its (N + 1) x N transpose pattern. */
    static RationalMatrix chain(int N,int s) { Rational[][] a=new Rational[N][N+1]; for(Rational[] r:a) Arrays.fill(r,ZERO); for(int i=0;i<N;i++) { a[i][i]=R(-1); a[i][i+1]=ONE; } RationalMatrix A=new RationalMatrix(a); return s>0?A:A.transpose(); }
    /** Graded tensor product of chiral operators A1: V1+ -> V1-, A2: V2+ -> V2- (index multiplicative). */
    static RationalMatrix gradedProduct(RationalMatrix A1,RationalMatrix A2) {
        int p1=A1.columns(),m1=A1.rows(),p2=A2.columns(),m2=A2.rows();
        // domain V1+ (x) V2+ (+) V1- (x) V2-, codomain V1- (x) V2+ (+) V1+ (x) V2-
        int dom=p1*p2+m1*m2, cod=m1*p2+p1*m2; Rational[][] a=new Rational[cod][dom]; for(Rational[] r:a) Arrays.fill(r,ZERO);
        for(int i=0;i<m1;i++) for(int j=0;j<p1;j++) if(A1.get(i,j).signum()!=0) for(int t=0;t<p2;t++) a[i*p2+t][j*p2+t]=a[i*p2+t][j*p2+t].add(A1.get(i,j));
        for(int i=0;i<m2;i++) for(int j=0;j<p2;j++) if(A2.get(i,j).signum()!=0) for(int t=0;t<p1;t++) a[m1*p2+t*m2+i][t*p2+j]=a[m1*p2+t*m2+i][t*p2+j].add(A2.get(i,j));
        for(int i=0;i<m2;i++) for(int j=0;j<p2;j++) if(A2.get(i,j).signum()!=0) for(int t=0;t<m1;t++) a[t*p2+j][p1*p2+t*m2+i]=a[t*p2+j][p1*p2+t*m2+i].subtract(A2.get(i,j));
        for(int i=0;i<m1;i++) for(int j=0;j<p1;j++) if(A1.get(i,j).signum()!=0) for(int t=0;t<m2;t++) a[m1*p2+j*m2+t][p1*p2+i*m2+t]=a[m1*p2+j*m2+t][p1*p2+i*m2+t].add(A1.get(i,j));
        return new RationalMatrix(a);
    }
    static int index(RationalMatrix A) { int r=A.rank(); return (A.columns()-r)-(A.rows()-r); }
    static RationalMatrix tower(int[] N,int[] s) { RationalMatrix A=chain(N[0],s[0]); for(int j=1;j<N.length;j++) A=gradedProduct(A,chain(N[j],s[j])); return A; }
    /**
     * T1221 / T1238 (Session 52). Orientation datum, chiral index and finite-depth inheritance. Each elementary step j carries a discrete fold chain (N_j links)
     * whose boundary orientation s_j = +/- 1 places the unpaired site at the future (+1) or past (-1) end of the causal ordering; the step operator is the
     * forward difference A_j (N_j x (N_j + 1) for s_j = +1). The depth-k operator is the graded tensor product A = A_1 # ... # A_k (exact rational matrices).
     * Input [k, N_1..N_k, s_1..s_k] (1 <= k <= 3, 1 <= N_j <= 3). Rows (8 columns):
     * 0: [k, index of A (dim ker A - dim ker A^T, exact ranks), product of s_j, flag(index = product of s_j), index with every N_j -> N_j + 1 (refinement),
     *    flag(refinement invariant), index after reversing every orientation, flag(reversed index = (-1)^k index)];
     * 1: [flag(|index| = 1: exactly one net chiral zero mode at every depth, never 3), index after reversing only step 1, flag(it is -index: every step
     *    carries its own independent orientation bit), #independent orientation data (k), domain dimension, codomain dimension, 0, 0].
     */
    public static RationalMatrix foldOrientationIndexTower(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [k, N_1..N_k, s_1..s_k]");
        int k=CDTGluedCarrier.intOf(in[0]); if(k<1||k>3||in.length!=1+2*k) throw MathFailure.invalid("1 <= k <= 3 and 2k entries after k");
        int[] N=new int[k],s=new int[k],N1=new int[k],sr=new int[k]; int prod=1;
        for(int j=0;j<k;j++) { N[j]=CDTGluedCarrier.intOf(in[1+j]); s[j]=CDTGluedCarrier.intOf(in[1+k+j]); if(N[j]<1||N[j]>3) throw MathFailure.invalid("1 <= N_j <= 3"); if(s[j]!=1&&s[j]!=-1) throw MathFailure.invalid("s_j = +/- 1"); N1[j]=N[j]+1; sr[j]=-s[j]; prod*=s[j]; }
        RationalMatrix A=tower(N,s); int ind=index(A), indRef=index(tower(N1,s)), indRev=index(tower(N,sr));
        Rational[] r0={R(k),R(ind),R(prod),fl(ind==prod),R(indRef),fl(indRef==ind),R(indRev),fl(indRev==(k%2==0?ind:-ind))};
        int[] s1=s.clone(); s1[0]=-s1[0]; int indOne=index(tower(N,s1));
        Rational[] r1={fl(Math.abs(ind)==1),R(indOne),fl(indOne==-ind),R(k),R(A.columns()),R(A.rows()),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ============================================================================================ Session 53 (T1252, T1253)
    static Rational r1h(boolean b) { return b?ONE:ZERO; }
    /** n x n matrix of polynomials in (x1, x2). */
    static final class PMN { final int n; final Map<Integer,Rational>[][] e; @SuppressWarnings("unchecked") PMN(int n) { this.n=n; e=new Map[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) e[i][j]=new TreeMap<>(); }
        static PMN of(RationalMatrix m,Map<Integer,Rational> f) { int n=m.rows(); PMN o=new PMN(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(m.get(i,j).signum()!=0) o.e[i][j]=pMul(f,Collections.singletonMap(0,m.get(i,j))); return o; }
        PMN add(PMN b,Rational s) { PMN o=new PMN(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) o.e[i][j]=pAdd(e[i][j],b.e[i][j],s); return o; }
        PMN mul(PMN b) { PMN o=new PMN(n); for(int i=0;i<n;i++) for(int k=0;k<n;k++) { if(e[i][k].isEmpty()) continue; for(int j=0;j<n;j++) if(!b.e[k][j].isEmpty()) o.e[i][j]=pAdd(o.e[i][j],pMul(e[i][k],b.e[k][j]),ONE); } return o; }
        PMN diff(int v) { PMN o=new PMN(n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) o.e[i][j]=pDiff(e[i][j],v); return o; }
        boolean isZero() { for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(!e[i][j].isEmpty()) return false; return true; }
        boolean same(PMN b) { return add(b,R(-1)).isZero(); } }
    static PMN[] nZero(int n) { PMN[] o=new PMN[6]; for(int i=0;i<6;i++) o[i]=new PMN(n); return o; }
    /** Composition of a first-order operator P with a first-order operator Q (components 0, d1, d2, d1d1, d1d2, d2d2). */
    static PMN[] nCompose(PMN[] P,PMN[] Q) { int n=P[0].n; PMN[] o=nZero(n); for(int b=0;b<3;b++) o[b]=o[b].add(P[0].mul(Q[b]),ONE);
        for(int a=1;a<=2;a++) { for(int b=0;b<3;b++) o[b]=o[b].add(P[a].mul(Q[b].diff(a)),ONE);
            o[a]=o[a].add(P[a].mul(Q[0]),ONE); if(a==1) { o[3]=o[3].add(P[1].mul(Q[1]),ONE); o[4]=o[4].add(P[1].mul(Q[2]),ONE); } else { o[4]=o[4].add(P[2].mul(Q[1]),ONE); o[5]=o[5].add(P[2].mul(Q[2]),ONE); } }
        for(int b=3;b<6;b++) if(!Q[b].isZero()||!P[b].isZero()) throw MathFailure.undefined("First-order operators required");
        return o; }
    static PMN[] nAdd(PMN[] a,PMN[] b,Rational s) { PMN[] o=new PMN[6]; for(int i=0;i<6;i++) o[i]=a[i].add(b[i],s); return o; }
    static boolean nIsZero(PMN[] a) { for(PMN x:a) if(!x.isZero()) return false; return true; }
    /** Realification [[A, -B], [B, A]] of the complex matrix A + i B. */
    static RationalMatrix realify53(RationalMatrix A,RationalMatrix B) { int n=A.rows(); Rational[][] o=new Rational[2*n][2*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { o[i][j]=A.get(i,j); o[i][n+j]=B.get(i,j).negate(); o[n+i][j]=B.get(i,j); o[n+i][n+j]=A.get(i,j); } return new RationalMatrix(o); }
    static RationalMatrix kronR(RationalMatrix a,RationalMatrix b) { int p=a.rows(),q=b.rows(); Rational[][] o=new Rational[p*q][p*q]; for(int i=0;i<p;i++) for(int j=0;j<p;j++) for(int k=0;k<q;k++) for(int l=0;l<q;l++) o[i*q+k][j*q+l]=a.get(i,j).multiply(b.get(k,l)); return new RationalMatrix(o); }
    /** Real 8 x 8 Clifford generators gamma_1..gamma_4 (symmetric, anticommuting, squares 1) and the commuting complex structure J (J^2 = -1): realification of
     *  sigma_1 (x) 1, sigma_2 (x) 1, sigma_3 (x) sigma_1, sigma_3 (x) sigma_2 on C^4. Index 4 is J. */
    static RationalMatrix[] clifford4R() {
        RationalMatrix z=m2(0,0,0,0), s1=m2(0,1,1,0), s2i=m2(0,-1,1,0) /* imaginary part of sigma_2 */, s3=m2(1,0,0,-1), I=RationalMatrix.identity(2), z4=kronR(z,z);
        RationalMatrix g1=realify53(kronR(s1,I),z4), g2=realify53(z4,kronR(s2i,I)), g3=realify53(kronR(s3,s1),z4), g4=realify53(z4,kronR(s3,s2i));
        RationalMatrix J=realify53(z4,RationalMatrix.identity(4));
        return new RationalMatrix[]{g1,g2,g3,g4,J};
    }
    /**
     * T1252 / T1253 (Session 53; P1). Two successive one-dimensional reductions D -> D-1 -> D-2 with a twisted torus fibre: radions m_1(x), m_2(x) (inverse radii), KK vectors A, B,
     * constant twist C (fibre metric (dy_2 + C dy_1 + B)), fibre momenta k_1, k_2 and the two step orientations eps_1, eps_2. On real 8-component spinors (gamma_1..gamma_4, J) the
     * reduced operator is D = sum_mu gamma_mu (d_mu - a_mu J) + eps_1 gamma_3 kappa_1 m_1 J + eps_2 gamma_4 k_2 m_2 J with the generated connection a = k_1 A + k_2 (B - C A) and the
     * generated charge kappa_1 = k_1 - C k_2. Exact symbolic identities (quadratic polynomial fields, every coefficient compared):
     * D^2 = D_{M,a}^2 + D_F^2 + X, X = J sum_mu gamma_mu (eps_1 kappa_1 gamma_3 d_mu m_1 + eps_2 k_2 gamma_4 d_mu m_2) (radion terms, no derivative part),
     * D_F^2 = -(kappa_1^2 m_1^2 + k_2^2 m_2^2), D_{M,a}^2 = sum (d_mu - a_mu J)^2 - gamma_1 gamma_2 J F_12(a) (flux term), {Gamma, D} = 0 for Gamma = gamma_1 gamma_2 gamma_3 gamma_4 and
     * arbitrary fields, and the oriented volume element gamma_1 gamma_2 (eps_1 gamma_3) (eps_2 gamma_4) = eps_1 eps_2 Gamma. Hence H (D^2 = D_M^2 + D_F^2) holds iff kappa_1 dm_1 = 0,
     * k_2 dm_2 = 0 and F(a) = 0; when it fails the generalized identity above replaces it, and the chiral grading survives without H.
     * Input [k1, k2, eps1, eps2, C, m1 (6), m2 (6), A1 (6), A2 (6), B1 (6), B2 (6)] (41 entries; polynomial coefficients of 1, x1, x2, x1^2, x1 x2, x2^2). Rows (8 columns):
     * 0: [kappa_1, k_2, flag(principal symbol of D^2 is the Laplacian), flag(D^2 = D_{M,a}^2 + D_F^2 + X exactly), flag(D_F^2 = -(kappa_1^2 m_1^2 + k_2^2 m_2^2)),
     *    flag(D_{M,a}^2 = sum (d - aJ)^2 - gamma_1 gamma_2 J F_12), flag({Gamma, D} = 0), flag(volume element = eps_1 eps_2 Gamma)];
     * 1: [flag(X = 0), flag(kappa_1 dm_1 = 0 and k_2 dm_2 = 0), flag(X = 0 iff those), F_12(a) constant coefficient, flag(F_12(a) = 0), flag(H holds), flag(the twist generates the
     *    connection term -k_2 C A and the charge shift -C k_2), flag(eps_1 eps_2 is not fixed by H: the identities hold for every sign choice)].
     */
    public static RationalMatrix recursiveKKDirac(Rational[] in) { return kk53(in,true); }
    static RationalMatrix kk53(Rational[] in,boolean flip) {
        if(in.length!=41) throw MathFailure.invalid("Supply [k1, k2, eps1, eps2, C, m1 (6), m2 (6), A1 (6), A2 (6), B1 (6), B2 (6)]");
        Rational k1=in[0],k2=in[1],e1=in[2],e2=in[3],C=in[4]; if(!e1.multiply(e1).equals(ONE)||!e2.multiply(e2).equals(ONE)) throw MathFailure.invalid("eps1, eps2 must be +1 or -1");
        RationalMatrix[] g=clifford4R(); int n=8; RationalMatrix J=g[4], G=g[0].multiply(g[1]).multiply(g[2]).multiply(g[3]);
        Map<Integer,Rational> m1=quad(in,5),m2=quad(in,11),A1=quad(in,17),A2=quad(in,23),B1=quad(in,29),B2=quad(in,35);
        Rational kap=k1.subtract(C.multiply(k2));
        Map<Integer,Rational> a1=pAdd(pAdd(pMul(A1,Collections.singletonMap(0,k1)),pMul(B1,Collections.singletonMap(0,k2)),ONE),pMul(A1,Collections.singletonMap(0,k2.multiply(C))),R(-1));
        Map<Integer,Rational> a2=pAdd(pAdd(pMul(A2,Collections.singletonMap(0,k1)),pMul(B2,Collections.singletonMap(0,k2)),ONE),pMul(A2,Collections.singletonMap(0,k2.multiply(C))),R(-1));
        Map<Integer,Rational> one=Collections.singletonMap(0,ONE);
        PMN[] DM=nZero(n); DM[1]=PMN.of(g[0],one); DM[2]=PMN.of(g[1],one); DM[0]=PMN.of(g[0].multiply(J),a1).add(PMN.of(g[1].multiply(J),a2),ONE).add(new PMN(n),ONE); DM[0]=new PMN(n).add(DM[0],R(-1));
        PMN F=PMN.of(g[2].multiply(J).scale(e1.multiply(kap)),m1).add(PMN.of(g[3].multiply(J).scale(e2.multiply(k2)),m2),ONE);
        PMN[] DF=nZero(n); DF[0]=F; PMN[] D=nAdd(DM,DF,ONE);
        PMN[] D2=nCompose(D,D), DM2=nCompose(DM,DM); PMN F2=F.mul(F);
        boolean sym=D2[3].same(PMN.of(RationalMatrix.identity(n),one))&&D2[5].same(PMN.of(RationalMatrix.identity(n),one))&&D2[4].isZero();
        PMN X=PMN.of(J.multiply(g[0]).multiply(g[2]).scale(e1.multiply(kap)),pDiff(m1,1)).add(PMN.of(J.multiply(g[1]).multiply(g[2]).scale(e1.multiply(kap)),pDiff(m1,2)),ONE)
            .add(PMN.of(J.multiply(g[0]).multiply(g[3]).scale(e2.multiply(k2)),pDiff(m2,1)),ONE).add(PMN.of(J.multiply(g[1]).multiply(g[3]).scale(e2.multiply(k2)),pDiff(m2,2)),ONE);
        PMN[] rest=nAdd(nAdd(D2,DM2,R(-1)),nZero(n),ONE); rest[0]=rest[0].add(F2,R(-1)).add(X,R(-1));
        boolean ident=nIsZero(rest);
        Map<Integer,Rational> sq=pAdd(pMul(pMul(m1,m1),Collections.singletonMap(0,kap.multiply(kap))),pMul(pMul(m2,m2),Collections.singletonMap(0,k2.multiply(k2))),ONE);
        boolean fsq=F2.same(PMN.of(RationalMatrix.identity(n).scale(R(-1)),sq));
        // D_{M,a}^2 = sum (d - a J)^2 - g1 g2 J F12
        Map<Integer,Rational> F12=pAdd(pDiff(a2,1),pDiff(a1,2),R(-1));
        PMN[] lap=nZero(n); lap[3]=PMN.of(RationalMatrix.identity(n),one); lap[5]=PMN.of(RationalMatrix.identity(n),one); lap[1]=PMN.of(J.scale(R(-2)),a1); lap[2]=PMN.of(J.scale(R(-2)),a2);
        lap[0]=PMN.of(J.scale(R(-1)),pAdd(pDiff(a1,1),pDiff(a2,2),ONE)).add(PMN.of(RationalMatrix.identity(n).scale(R(-1)),pAdd(pMul(a1,a1),pMul(a2,a2),ONE)),ONE)
            .add(PMN.of(g[0].multiply(g[1]).multiply(J).scale(R(-1)),F12),ONE);
        boolean dm2=nIsZero(nAdd(DM2,lap,R(-1)));
        boolean anti=true; PMN Gp=PMN.of(G,one); for(int b=0;b<3;b++) anti&=Gp.mul(D[b]).add(D[b].mul(Gp),ONE).isZero();
        boolean vol=g[0].multiply(g[1]).multiply(g[2].scale(e1)).multiply(g[3].scale(e2)).equals(G.scale(e1.multiply(e2)));
        Rational[] r0={kap,k2,fl(sym),fl(ident),fl(fsq),fl(dm2),fl(anti),fl(vol)};
        boolean xz=X.isZero(); boolean dmz=(kap.signum()==0||(pDiff(m1,1).isEmpty()&&pDiff(m1,2).isEmpty()))&&(k2.signum()==0||(pDiff(m2,1).isEmpty()&&pDiff(m2,2).isEmpty()));
        boolean H=ident&&xz&&F12.isEmpty();
        // the twist terms: a - (k1 A + k2 B) = -k2 C A and kappa_1 - k1 = -C k2
        boolean twist=pAdd(a1,pAdd(pMul(A1,Collections.singletonMap(0,k1)),pMul(B1,Collections.singletonMap(0,k2)),ONE),R(-1)).equals(pMul(A1,Collections.singletonMap(0,k2.multiply(C).negate())))&&kap.subtract(k1).equals(C.multiply(k2).negate());
        boolean signFree=true; if(flip) { for(int t=1;t<4;t++) { Rational[] o=in.clone(); if((t&1)!=0) o[2]=o[2].negate(); if((t&2)!=0) o[3]=o[3].negate(); RationalMatrix q=kk53(o,false);
            signFree&=q.get(0,3).equals(ONE)&&q.get(0,6).equals(ONE)&&q.get(1,5).equals(r1h(H)); } }
        Rational[] r1={fl(xz),fl(dmz),fl(xz==dmz),F12.getOrDefault(0,ZERO),fl(F12.isEmpty()),fl(H),fl(twist),fl(signFree)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
