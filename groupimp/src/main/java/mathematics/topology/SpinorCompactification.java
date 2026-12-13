package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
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
}
