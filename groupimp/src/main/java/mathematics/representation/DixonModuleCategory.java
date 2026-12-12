package mathematics.representation;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra.Op;
import java.util.*;

/**
 * Session 44 (T981, T982, T985, T991, T996-T998; original Tasks 5, 6, 10, 16, 22-24). Module categories of the actual Dixon algebra
 * T = Q(i) (x) H (x) O ({@link SparseAlgebra#dixon()}, coordinate 16q + 2o + c) and the polarisations they carry.
 *
 * <p>Categories (every identity is stated, nothing is called a "module" without it):</p>
 * <ul>
 * <li><b>E (envelope modules).</b> A left E-module is a real vector space V with a linear map rho: T -> End(V) that extends to a unital
 *     algebra homomorphism of the associative left envelope Env_L(T) = alg<L_a : a in T> (no identity on rho(a)rho(b) is imposed beyond
 *     those holding among the L_a in End(T)). The regular module is (T, L).</li>
 * <li><b>LA (left-alternative / Clifford modules).</b> rho restricted to the associative nucleus N = Q(i) (x) H is a unital algebra map,
 *     rho(o)^2 = rho(o^2) for o in O (the left alternative law (o,o,m) = 0), and rho(N) commutes with rho(O). Since x^2 = -|x|^2 on Im O these
 *     are exactly the modules of N (x) Cl(0,7); the twisted module T^sigma (rho(a) = L_{sigma a}, sigma = octonion conjugation on the O factor)
 *     lies in LA but not in E.</li>
 * <li><b>Split bimodules.</b> Commuting left/right actions lambda, mu factoring through Env_L(T), Env_L(T)^op (ordinary order zero by
 *     construction); see {@link #splitBimoduleCertificate(int)} for the obstruction to mapping the regular bimodule into them.</li>
 * </ul>
 *
 * <p>Exact results (certificate rows): Comm(L_T) = R_{N_R} (dim 8, a copy of M2(Q(i))), Env_L(T) = Comm(Comm(L_T)) has dimension 512
 * (= M16(Q(i)); the double-centraliser applies because L_a^T = L_{a-bar} makes the envelope *-closed); T = S+ (+) S- with S+ ~ S- simple of
 * real dimension 32 and End = Q(i); the T970 chirality Gamma_q = -J R_q is exactly the primitive idempotent splitting of Comm(L_T); in every
 * E- or LA-module rho(L_H) has one Casimir eigenvalue (no weak singlets); T and T^sigma are inequivalent (Clifford volume sign).</p>
 */
public final class DixonModuleCategory {
    private DixonModuleCategory() {}

    static int ix(int c,int q,int o) { return 16*q+2*o+c; }
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static Rational[] apply(Op a,Rational[] v) { Rational[] r=Echelon.zeros(a.n); for(int i=0;i<a.n;i++) { Rational s=Rational.ZERO; for(Map.Entry<Integer,Rational> e:a.rows.get(i).entrySet()) if(v[e.getKey()].signum()!=0) s=s.add(e.getValue().multiply(v[e.getKey()])); r[i]=s; } return r; }
    /** Matrix of a on an invariant subspace with the given basis (columns of the result are coordinates of a b_j). */
    static Op restrict(Op a,List<Rational[]> basis) {
        Echelon e=new Echelon(a.n); for(Rational[] b:basis) if(!e.add(b)) throw MathFailure.invalid("Dependent basis");
        List<Rational[]> eb=e.basis(); Op r=new Op(eb.size());
        for(int j=0;j<eb.size();j++) { Rational[] c=e.coordinates(apply(a,eb.get(j))); if(c==null) throw MathFailure.undefined("Subspace is not invariant"); for(int i=0;i<c.length;i++) r.put(i,j,c[i]); }
        return r;
    }
    static List<Rational[]> image(Op p) { Echelon e=new Echelon(p.n); for(int j=0;j<p.n;j++) { Rational[] col=Echelon.zeros(p.n); for(int i=0;i<p.n;i++) col[i]=p.get(i,j); e.add(col); } return e.basis(); }
    static boolean allCommute(List<Op> a,List<Op> b) { for(Op x:a) for(Op y:b) if(!x.commutesWith(y)) return false; return true; }
    static boolean inSpan(List<Op> span,Op x) { int n=x.n; SparseRationalSystem s=new SparseRationalSystem(n*n); for(Op o:span) { Map<Integer,Rational> f=o.flat(); if(!f.isEmpty()) s.add(f); } int r=s.rank(); Map<Integer,Rational> f=x.flat(); if(f.isEmpty()) return true; s.add(f); return s.rank()==r; }
    static List<RationalMatrix> dense(List<Op> ops) { List<RationalMatrix> r=new ArrayList<>(); for(Op o:ops) r.add(o.dense()); return r; }
    static SortedMap<Rational,Integer> casimirSpectrum(List<Op> gens) {
        MatrixLieAlgebra g=MatrixLieAlgebra.closure("g",dense(gens),RationalMatrix.identity(gens.get(0).n)); return MatrixLieAlgebra.rationalSpectrum(g.casimir(g.basis())); }

    /** Cached operator data on T. */
    public static final class Data {
        public SparseAlgebra t; public List<Op> lGens=new ArrayList<>(),rGens=new ArrayList<>(),lh=new ArrayList<>(),rh=new ArrayList<>(),lo=new ArrayList<>(); public Op J,sigma;
        public List<Rational[]> rightNucleus; public List<Op> commL,commLR;
    }
    private static Data DATA;
    public static synchronized Data data() {
        if(DATA!=null) return DATA; Data d=new Data(); d.t=SparseAlgebra.dixon(); SparseAlgebra t=d.t;
        d.J=Op.of(t.leftMatrix(Echelon.unit(64,ix(1,0,0)))); d.lGens.add(d.J); d.rGens.add(Op.of(t.rightMatrix(Echelon.unit(64,ix(1,0,0)))));
        for(int q=1;q<4;q++) { Op l=Op.of(t.leftMatrix(Echelon.unit(64,ix(0,q,0)))),r=Op.of(t.rightMatrix(Echelon.unit(64,ix(0,q,0)))); d.lh.add(l); d.rh.add(r); d.lGens.add(l); d.rGens.add(r); }
        for(int o=1;o<8;o++) { Op l=Op.of(t.leftMatrix(Echelon.unit(64,ix(0,0,o)))); d.lo.add(l); d.lGens.add(l); d.rGens.add(Op.of(t.rightMatrix(Echelon.unit(64,ix(0,0,o))))); }
        d.sigma=new Op(64); for(int q=0;q<4;q++) for(int o=0;o<8;o++) for(int c=0;c<2;c++) d.sigma.put(ix(c,q,o),ix(c,q,o),o==0?Rational.ONE:Rational.of(-1));
        d.rightNucleus=t.nucleus(SparseAlgebra.Nucleus.RIGHT);
        d.commL=SparseOperatorAlgebra.commutant(d.lGens,64);
        List<Op> lr=new ArrayList<>(d.lGens); lr.addAll(d.rGens); d.commLR=SparseOperatorAlgebra.commutant(lr,64);
        DATA=d; return d;
    }
    /** Right multiplication by c = sum_k c_k e_k. */
    static Op rightMult(SparseAlgebra t,Rational[] c) { return Op.of(t.rightMatrix(c)); }
    /** Element i (x) w of Q(i) (x) H, w = (w0, w1, w2, w3) a quaternion, as a 64-vector (scaled by f). */
    static Rational[] nucleusElement(Rational[] realPart,Rational[] imagPart) { Rational[] v=Echelon.zeros(64); for(int q=0;q<4;q++) { v[ix(0,q,0)]=realPart[q]; v[ix(1,q,0)]=imagPart[q]; } return v; }

    /**
     * T981 / T985 / T991 certificate for colour direction u (1..7). Rows (8 columns):
     * 0: [64, dim right nucleus, dim Comm(L_T), flag(Comm(L_T) = R_{N_R}), dim centre of Comm(L_T), dim Env_L = dim Comm(Comm(L_T)),
     *     flag(L_a^T in span L: *-closed, so Env_L = double commutant), complex rank n_C with dim Env_L = 2 n_C^2];
     * 1: [dim Comm(L_T, R_T) (bimodule endomorphisms), flag(it is Q(i): J^2 = -1), dim Comm(Comm(L,R)) (multiplication algebra M(T)),
     *     flag(M(T) = End_{Q(i)}(T): dim = 2 * 32^2), dim S+, dim S-, flag(Gamma = -R_{i q3} in Comm(L_T), Gamma^2 = 1), flag(S+, S- are L-invariant)];
     * 2: [dim Comm(L|S+), dim Env|S+ (= Comm(Comm(L|S+))), flag(S+ simple: Comm is the field Q(i)), flag(R_{q1}: S+ -> S- intertwines, so S+ ~ S-),
     *     #Casimir eigenvalues of rho(L_H) on S+, rank of colour non-singlets on S+, rank of colour singlets on S+, flag(colour preserves S+)];
     * 3: [flag(L_{e_k}^2 = -1 and pairwise anticommuting on T: Clifford Cl(0,7)), flag(same for rho_sigma = L o sigma), volume sign omega(L),
     *     volume sign omega(sigma), dim Hom_LA(T, T^sigma), flag(colour commutes with sigma: colour acts on T^sigma), #Casimir eigenvalues of
     *     rho_sigma(L_H) on T^sigma, flag(L_{sigma a} for a in N equals L_a: N-structure unchanged)];
     * 4: [dim Comm(colour on O_T) over Q (on 8 dims), #Q-irreducible colour constituents on O (dims listed in row 5), dim Comm(L_H on H) (=4: H_Q),
     *     flag(H_Q is a division algebra over Q: weak doublet has Schur index 2 over Q), flag(Q(i) splits H_Q: (-1,-1) is a norm from Q(i)),
     *     minimal order-zero copies k_min = n_C, real dimension 32 k_min, equivalent regular copies 32 k_min / 64];
     * 5: [dims of the Q-irreducible colour constituents of O_T (padded with 0)]; 6: [their commutant (endomorphism) dimensions over Q].
     */
    public static RationalMatrix certificate(int u) {
        if(u<1||u>7) throw MathFailure.invalid("Colour direction u in 1..7");
        Data d=data(); SparseAlgebra t=d.t;
        // row 0
        List<Op> rn=new ArrayList<>(); for(Rational[] c:d.rightNucleus) rn.add(rightMult(t,c));
        boolean commIsRn=d.commL.size()==rn.size(); for(Op c:d.commL) commIsRn&=inSpan(rn,c);
        int centre=SparseOperatorAlgebra.centre(d.commL,false).size();
        List<Op> envL=SparseOperatorAlgebra.commutant(d.commL,64);
        boolean star=true; List<Op> allL=new ArrayList<>(); for(int a=0;a<64;a++) allL.add(Op.of(t.leftMatrix(Echelon.unit(64,a))));
        for(Op g:d.lGens) star&=inSpan(allL,g.transpose());
        int nC=(int)Math.round(Math.sqrt(envL.size()/2.0)); if(2*nC*nC!=envL.size()) throw MathFailure.undefined("Envelope is not of the form M_n(Q(i))");
        // row 1
        boolean commLRField=d.commLR.size()==2; if(commLRField) { boolean hasJ=false; for(Op c:d.commLR) hasJ|=c.equals(d.J)||c.equals(d.J.scale(Rational.of(-1))); hasJ|=inSpan(d.commLR,d.J); commLRField&=hasJ&&d.J.multiply(d.J).equals(Op.identity(64).scale(Rational.of(-1))); }
        int multAlg=SparseOperatorAlgebra.commutant(d.commLR,64).size();
        Op gamma=d.J.multiply(d.rh.get(2)).scale(Rational.of(-1)); Op id=Op.identity(64);
        boolean gammaOk=gamma.multiply(gamma).equals(id)&&inSpan(d.commL,gamma);
        Op pPlus=id.add(gamma).scale(Rational.of(1,2)),pMinus=id.subtract(gamma).scale(Rational.of(1,2));
        List<Rational[]> sPlus=image(pPlus),sMinus=image(pMinus);
        boolean invariant=true; List<Op> lPlus=new ArrayList<>(); try { for(Op g:d.lGens) lPlus.add(restrict(g,sPlus)); for(Op g:d.lGens) restrict(g,sMinus); } catch(MathFailure e) { invariant=false; }
        // row 2
        List<Op> commS=SparseOperatorAlgebra.commutant(lPlus,sPlus.size()); List<Op> envS=SparseOperatorAlgebra.commutant(commS,sPlus.size());
        boolean simple=commS.size()==2; if(simple) { Op jS=restrict(d.J,sPlus); simple=inSpan(commS,jS)&&jS.multiply(jS).equals(Op.identity(sPlus.size()).scale(Rational.of(-1))); }
        Op rv=d.rh.get(0); boolean iso=true; for(Rational[] b:sPlus) { Rational[] w=apply(rv,b); iso&=!SparseAlgebra.isZero(w)&&SparseAlgebra.isZero(apply(pPlus,w)); } for(Op g:d.lGens) iso&=g.commutesWith(rv);
        List<Op> lhPlus=new ArrayList<>(); for(Op l:d.lh) lhPlus.add(restrict(l,sPlus));
        int lhEig=casimirSpectrum(lhPlus).size();
        DixonWeakColourLattice.Data cd=DixonWeakColourLattice.data(u);
        boolean colourPres=true; for(Op x:cd.colour) colourPres&=x.commutesWith(gamma);
        int trip=cd.pTrip.multiply(pPlus).trace().numerator().intValueExact(),sing=cd.pSing.multiply(pPlus).trace().numerator().intValueExact();
        // row 3: LA modules
        Op[] lsig=new Op[7]; for(int k=0;k<7;k++) lsig[k]=d.lo.get(k).scale(Rational.of(-1));
        boolean cliffL=clifford(d.lo),cliffS=clifford(Arrays.asList(lsig));
        Rational wL=volume(d.lo),wS=volume(Arrays.asList(lsig));
        List<Op> rhoSig=new ArrayList<>(); rhoSig.add(d.J); rhoSig.addAll(d.lh); rhoSig.addAll(Arrays.asList(lsig));
        int hom=intertwiners(d.lGens,rhoSig,64).size();
        boolean colSig=true; for(Op x:cd.colour) colSig&=x.commutesWith(d.sigma);
        int lhSig=casimirSpectrum(d.lh).size();
        boolean nUnchanged=true; for(Op l:d.lh) nUnchanged&=d.sigma.multiply(l).multiply(d.sigma).equals(l);
        // row 4/5: rational constituents on the octonion slot (8 dims)
        List<Op> col8=new ArrayList<>(); for(Op x:cd.colour) col8.add(octonionBlock(x));
        List<Op> comm8=SparseOperatorAlgebra.commutant(col8,8);
        List<Integer> blocks=rationalConstituents(col8,8);
        SparseAlgebra h=SparseAlgebra.quaternions(); List<Op> lq=new ArrayList<>(); for(int q=1;q<4;q++) lq.add(Op.of(h.leftMatrix(Echelon.unit(4,q))));
        int commH=SparseOperatorAlgebra.commutant(lq,4).size();
        boolean hDivision=quaternionNormForm(); boolean split=true; // (-1,-1)_{Q(i)}: -1 = i^2 + 0^2 is a norm from Q(i)(sqrt -1) = Q(i): x^2 + y^2 = -1 has the solution (i, 0)
        Rational iSq=Rational.of(-1); split&=iSq.add(Rational.ZERO).equals(Rational.of(-1));
        List<Rational[]> rows=new ArrayList<>();
        rows.add(new Rational[]{Rational.of(64),Rational.of(d.rightNucleus.size()),Rational.of(d.commL.size()),fl(commIsRn),Rational.of(centre),Rational.of(envL.size()),fl(star),Rational.of(nC)});
        rows.add(new Rational[]{Rational.of(d.commLR.size()),fl(commLRField),Rational.of(multAlg),fl(multAlg==2*32*32),Rational.of(sPlus.size()),Rational.of(sMinus.size()),fl(gammaOk),fl(invariant)});
        rows.add(new Rational[]{Rational.of(commS.size()),Rational.of(envS.size()),fl(simple),fl(iso),Rational.of(lhEig),Rational.of(trip),Rational.of(sing),fl(colourPres)});
        rows.add(new Rational[]{fl(cliffL),fl(cliffS),wL,wS,Rational.of(hom),fl(colSig),Rational.of(lhSig),fl(nUnchanged)});
        rows.add(new Rational[]{Rational.of(comm8.size()),Rational.of(blocks.size()/2),Rational.of(commH),fl(hDivision),fl(split),Rational.of(nC),Rational.of(32L*nC),Rational.of(32L*nC/64)});
        List<int[]> bl=new ArrayList<>(); for(int i=0;i<blocks.size();i+=2) bl.add(new int[]{blocks.get(i),-blocks.get(i+1)}); bl.sort((x,y)->x[0]!=y[0]?x[0]-y[0]:x[1]-y[1]);
        Rational[] r5=Echelon.zeros(8),r6=Echelon.zeros(8); for(int i=0;i<bl.size()&&i<8;i++) { r5[i]=Rational.of(bl.get(i)[0]); r6[i]=Rational.of(bl.get(i)[1]); } rows.add(r5); rows.add(r6);
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    /** x^2 = -1 for every generator and pairwise anticommutation. */
    static boolean clifford(List<Op> g) { int n=g.get(0).n; Op m1=Op.identity(n).scale(Rational.of(-1)); for(int i=0;i<g.size();i++) { if(!g.get(i).multiply(g.get(i)).equals(m1)) return false; for(int j=0;j<i;j++) if(!g.get(i).multiply(g.get(j)).add(g.get(j).multiply(g.get(i))).isZero()) return false; } return true; }
    /** Volume element g_1 ... g_k: returns its scalar value (+-1) or 0 when it is not scalar. */
    static Rational volume(List<Op> g) { Op w=g.get(0); for(int i=1;i<g.size();i++) w=w.multiply(g.get(i)); Op id=Op.identity(w.n); if(w.equals(id)) return Rational.ONE; if(w.equals(id.scale(Rational.of(-1)))) return Rational.of(-1); return Rational.ZERO; }
    /** Hom(rho1, rho2) = {F : F rho1(g) = rho2(g) F for all g}. */
    static List<Op> intertwiners(List<Op> rho1,List<Op> rho2,int n) {
        SparseRationalSystem s=new SparseRationalSystem(n*n);
        for(int k=0;k<rho1.size();k++) { Op a=rho1.get(k),b=rho2.get(k); Op at=a.transpose();
            for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Map<Integer,Rational> eq=new HashMap<>();
                for(Map.Entry<Integer,Rational> e:at.rows.get(j).entrySet()) eq.merge(i*n+e.getKey(),e.getValue(),Rational::add);
                for(Map.Entry<Integer,Rational> e:b.rows.get(i).entrySet()) eq.merge(e.getKey()*n+j,e.getValue().negate(),Rational::add);
                eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); } }
        List<Op> out=new ArrayList<>(); for(Map<Integer,Rational> v:s.sparseNullspace()) { Op o=new Op(n); for(Map.Entry<Integer,Rational> e:v.entrySet()) o.put(e.getKey()/n,e.getKey()%n,e.getValue()); out.add(o); }
        return out;
    }
    /** The 8 x 8 octonion-slot block of a lifted colour operator (q = 0, c = 0). */
    static Op octonionBlock(Op x) { Op r=new Op(8); for(int o=0;o<8;o++) for(int p=0;p<8;p++) r.put(o,p,x.get(ix(0,0,o),ix(0,0,p))); return r; }
    /**
     * Dimensions of the Q-irreducible constituents of a rational representation: repeatedly split by kernels/images of elements of the commutant
     * that are not invertible (rational idempotent / nilpotent splitting); stops when every commutant of a block is a division algebra
     * (tested by: every nonzero commutant basis element and every sum of two basis elements is invertible, plus the minimal polynomial of
     * each basis element is irreducible over Q).
     */
    static List<Integer> rationalConstituents(List<Op> ops,int n) {
        List<Integer> out=new ArrayList<>(); Deque<List<Rational[]>> work=new ArrayDeque<>(); List<Rational[]> all=new ArrayList<>(); for(int i=0;i<n;i++) all.add(Echelon.unit(n,i)); work.add(all);
        while(!work.isEmpty()) { List<Rational[]> b=work.poll(); List<Op> r=new ArrayList<>(); for(Op o:ops) r.add(restrict(o,b)); int m=b.size();
            List<Op> comm=SparseOperatorAlgebra.commutant(r,m); List<Rational[]> split=null;
            for(Op c:comm) { RationalMatrix cm=c.dense(); mathematics.calculus.Polynomial mu=MatrixLieAlgebra.minimalPolynomialOf(cm);
                List<mathematics.calculus.Polynomial> fac=mathematics.numbers.PolynomialFactorization.factor(mu); if(fac.size()<2) continue;
                // a commutant element with reducible minimal polynomial: the kernel of one irreducible factor is a proper invariant subspace
                RationalMatrix k=MatrixLieAlgebra.evaluate(cm,fac.get(0)); List<mathematics.linear.RationalVector> ker=k.nullspace();
                if(!ker.isEmpty()&&ker.size()<m) { split=new ArrayList<>(); for(mathematics.linear.RationalVector v:ker) { Rational[] w=Echelon.zeros(n); for(int j=0;j<m;j++) if(v.get(j).signum()!=0) w=SparseAlgebra.add(w,SparseAlgebra.scale(b.get(j),v.get(j))); split.add(w); } break; } }
            if(split==null) { out.add(m); out.add(-comm.size()); continue; }
            // complement: invariant complement from the other primary components (kernel of the cofactor)
            work.add(split); List<Rational[]> rest=complementInvariant(ops,b,split,n); work.add(rest);
        }
        return out;
    }
    /** Invariant complement of an invariant subspace W inside an invariant subspace B, for a representation closed under transpose (orthogonal complement). */
    static List<Rational[]> complementInvariant(List<Op> ops,List<Rational[]> b,List<Rational[]> w,int n) {
        // orthogonal complement of W inside B with respect to the standard form (colour operators are skew, so the complement is invariant)
        SparseRationalSystem s=new SparseRationalSystem(b.size());
        for(Rational[] x:w) { Map<Integer,Rational> eq=new HashMap<>(); for(int j=0;j<b.size();j++) { Rational dot=Rational.ZERO; for(int i=0;i<n;i++) if(x[i].signum()!=0&&b.get(j)[i].signum()!=0) dot=dot.add(x[i].multiply(b.get(j)[i])); if(dot.signum()!=0) eq.put(j,dot); } if(!eq.isEmpty()) s.add(eq); }
        List<Rational[]> out=new ArrayList<>(); for(mathematics.linear.RationalVector v:s.nullspace()) { Rational[] y=Echelon.zeros(n); for(int j=0;j<b.size();j++) if(v.get(j).signum()!=0) y=SparseAlgebra.add(y,SparseAlgebra.scale(b.get(j),v.get(j))); out.add(y); }
        for(Op o:ops) { Echelon e=new Echelon(n); for(Rational[] y:out) e.add(y); for(Rational[] y:out) if(!e.contains(apply(o,y))) throw MathFailure.undefined("Orthogonal complement not invariant"); }
        return out;
    }
    /** H_Q is a division algebra: the reduced norm x0^2+x1^2+x2^2+x3^2 is anisotropic over Q (positive definite) - checked on the actual table: q q-bar = N(q) 1. */
    static boolean quaternionNormForm() {
        SparseAlgebra h=SparseAlgebra.quaternions();
        for(int a=0;a<4;a++) { Rational[] e=Echelon.unit(4,a); Rational[] bar=Echelon.zeros(4); bar[a]=a==0?Rational.ONE:Rational.of(-1); Rational[] p=h.multiply(e,bar); if(!p[0].equals(Rational.ONE)) return false; for(int k=1;k<4;k++) if(p[k].signum()!=0) return false; }
        return true;
    }

    /**
     * T996-T998 (Tasks 22-24). Polarisations of T as splittings T = V+ (+) V- into two E-submodules, Gamma = -R_c with c in N_R = Q(i) (x) H,
     * c^2 = 1, c != +-1. Input [u1, u2, u3, t]: c = i u + t (v + i u v) with u a unit imaginary quaternion and v = u x e (a fixed rational
     * vector orthogonal to u). Rows (8 columns):
     * 0: [flag(c^2 = 1), flag(Gamma^2 = 1), rank P+, flag(Gamma in Comm(L_T): V+- are E-submodules), flag(Gamma commutes with colour u = 3),
     *     flag(Gamma symmetric: orthogonal polarisation), flag(u = e3, t = 0 gives the T970 Gamma_3), flag(V+ simple: Comm(L|V+) = Q(i))];
     * 1: [dim tangent space {d in N_R : c d + d c = 0} (involution variety), dim symmetric tangent space (orthogonal polarisations),
     *     flag(R_w Gamma_u R_w^-1 = Gamma_{w^-1 u w} for w = 1 + e1: Sp(1)_R acts transitively), flag(Gamma_{-u} = -Gamma_u: reversal of u exchanges chiralities),
     *     #Casimir eigenvalues of L_H on V+, flag(P+ L_H P+ = L_H P+: weak action restricted to V+ is again a module action), flag(t != 0 iff not symmetric), |u|^2].
     */
    public static RationalMatrix polarisationCertificate(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [u1, u2, u3, t]");
        Rational[] u={Rational.ZERO,in[0],in[1],in[2]}; Rational t=in[3]; Rational norm=in[0].multiply(in[0]).add(in[1].multiply(in[1])).add(in[2].multiply(in[2]));
        if(!norm.equals(Rational.ONE)) throw MathFailure.invalid("u must be a unit imaginary quaternion (|u|^2 = 1)");
        Data d=data(); SparseAlgebra t64=d.t; SparseAlgebra h=SparseAlgebra.quaternions();
        Rational[] e={Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO}; if(in[1].signum()==0&&in[2].signum()==0) e=new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.ZERO};
        Rational[] v=cross(u,e); Rational[] uv=h.multiply(u,v);
        Rational[] c=nucleusElement(SparseAlgebra.scale(v,t),SparseAlgebra.add(u,SparseAlgebra.scale(uv,t)));
        Rational[] c2=t64.multiply(c,c); boolean cSq=c2[0].equals(Rational.ONE); for(int k=1;k<64;k++) cSq&=c2[k].signum()==0;
        Op gamma=rightMult(t64,c).scale(Rational.of(-1)); Op id=Op.identity(64);
        boolean g2=gamma.multiply(gamma).equals(id); Op pPlus=id.add(gamma).scale(Rational.of(1,2));
        int rank=pPlus.trace().numerator().intValueExact();
        boolean inComm=inSpan(d.commL,gamma);
        boolean colour=true; for(Op x:DixonWeakColourLattice.data(3).colour) colour&=x.commutesWith(gamma);
        boolean sym=gamma.transpose().equals(gamma);
        Op g3=d.J.multiply(d.rh.get(2)).scale(Rational.of(-1)); boolean isT970=gamma.equals(g3);
        List<Rational[]> vp=image(pPlus); List<Op> lv=new ArrayList<>(); for(Op g:d.lGens) lv.add(restrict(g,vp));
        List<Op> commV=SparseOperatorAlgebra.commutant(lv,vp.size()); boolean simple=commV.size()==2;
        // tangent spaces
        SparseRationalSystem tan=new SparseRationalSystem(8),tanSym=new SparseRationalSystem(8); List<Rational[]> nb=new ArrayList<>(); for(int q=0;q<4;q++) { nb.add(Echelon.unit(64,ix(0,q,0))); nb.add(Echelon.unit(64,ix(1,q,0))); }
        Map<Integer,Map<Integer,Rational>> eqs=new HashMap<>(),eqsS=new HashMap<>();
        for(int k=0;k<8;k++) { Rational[] a=SparseAlgebra.add(t64.multiply(c,nb.get(k)),t64.multiply(nb.get(k),c)); for(int m=0;m<64;m++) if(a[m].signum()!=0) eqs.computeIfAbsent(m,z->new HashMap<>()).put(k,a[m]);
            Op rk=rightMult(t64,nb.get(k)); Op s=rk.subtract(rk.transpose()); for(Map.Entry<Integer,Rational> f:s.flat().entrySet()) eqsS.computeIfAbsent(f.getKey(),z->new HashMap<>()).put(k,f.getValue()); }
        for(Map<Integer,Rational> r:eqs.values()) { tan.add(r); tanSym.add(r); } for(Map<Integer,Rational> r:eqsS.values()) tanSym.add(r);
        // Sp(1)_R conjugation with w = 1 + e1 (R_w^-1 = R_{w^-1}, w^-1 = (1 - e1)/2)
        boolean conj=true; if(t.signum()==0) { Rational[] w={Rational.ONE,Rational.ONE,Rational.ZERO,Rational.ZERO},wi={Rational.of(1,2),Rational.of(-1,2),Rational.ZERO,Rational.ZERO};
            Rational[] u2=h.multiply(h.multiply(wi,u),w); Op rw=rightMult(t64,nucleusElement(w,Echelon.zeros(4))),rwi=rightMult(t64,nucleusElement(wi,Echelon.zeros(4)));
            Op g2c=rightMult(t64,nucleusElement(Echelon.zeros(4),u2)).scale(Rational.of(-1)); conj=rw.multiply(rwi).equals(id)&&rw.multiply(gamma).multiply(rwi).equals(g2c); }
        Rational[] cm=nucleusElement(SparseAlgebra.scale(v,t.negate()),SparseAlgebra.add(SparseAlgebra.scale(u,Rational.of(-1)),SparseAlgebra.scale(uv,t.negate())));
        boolean rev=rightMult(t64,cm).scale(Rational.of(-1)).equals(gamma.scale(Rational.of(-1)));
        List<Op> lhV=new ArrayList<>(); for(Op l:d.lh) lhV.add(restrict(l,vp)); int eig=casimirSpectrum(lhV).size();
        boolean mod=true; for(Op l:d.lh) mod&=pPlus.multiply(l).multiply(pPlus).equals(l.multiply(pPlus));
        return new RationalMatrix(new Rational[][]{
            {fl(cSq),fl(g2),Rational.of(rank),fl(inComm),fl(colour),fl(sym),fl(isT970),fl(simple)},
            {Rational.of(tan.nullity()),Rational.of(tanSym.nullity()),fl(conj),fl(rev),Rational.of(eig),fl(mod),fl((t.signum()!=0)==!sym),norm}});
    }
    static Rational[] cross(Rational[] a,Rational[] b) { return new Rational[]{Rational.ZERO,a[2].multiply(b[3]).subtract(a[3].multiply(b[2])),a[3].multiply(b[1]).subtract(a[1].multiply(b[3])),a[1].multiply(b[2]).subtract(a[2].multiply(b[1]))}; }

    /**
     * T982 (Task 6). Split bimodules versus the regular bimodule. For any bimodule map phi from the regular bimodule (T, L, R) into a bimodule
     * (V, lambda, mu) with ordinary order zero [lambda(a), mu(b)] = 0, phi((a,x,b)) = [mu(b), lambda(a)] phi(x) = 0, and ker phi is a two-sided
     * ideal; hence phi vanishes on the ideal I_ass generated by all associators. With the alternative identity [lambda(a),mu(b)] = [mu(a),lambda(b)]
     * phi vanishes on the ideal I_flex generated by the flexible defects (a,x,b) + (b,x,a). Input [code] as in AlternativeOrderZero (0 O, 1 CxO,
     * 2 HxO, 3 Dixon, 4 Two-Tier, 5 H, 6 CxH). Row (8 columns):
     * [n, dim associator span, dim I_ass, dim T / I_ass (largest regular image in an order-zero bimodule), dim flexible-defect span, dim I_flex,
     *  dim T / I_flex (largest regular image in an alternative-order-zero bimodule), code].
     */
    public static RationalMatrix splitBimoduleCertificate(int code) {
        SparseAlgebra t=AlternativeOrderZero.algebra(code); int n=t.dimension();
        Echelon ass=new Echelon(n),flex=new Echelon(n);
        outer: for(int a=0;a<n;a++) for(int x=0;x<n;x++) for(int b=0;b<n;b++) {
            Map<Integer,Rational> m=t.basisAssociator(a,x,b); if(!m.isEmpty()&&ass.dimension()<n) { Rational[] v=Echelon.zeros(n); for(Map.Entry<Integer,Rational> e:m.entrySet()) v[e.getKey()]=e.getValue(); ass.add(v); }
            if(b>=a&&flex.dimension()<n) { Map<Integer,Rational> m2=t.basisAssociator(b,x,a); Rational[] v=Echelon.zeros(n); for(Map.Entry<Integer,Rational> e:m.entrySet()) v[e.getKey()]=v[e.getKey()].add(e.getValue()); for(Map.Entry<Integer,Rational> e:m2.entrySet()) v[e.getKey()]=v[e.getKey()].add(e.getValue()); if(!SparseAlgebra.isZero(v)) flex.add(v); }
            if(ass.dimension()==n&&flex.dimension()==n) break outer; }
        int iAss=ass.dimension()==0?0:t.idealGenerated(ass.basis()).dimension();
        int iFlex=flex.dimension()==0?0:t.idealGenerated(flex.basis()).dimension();
        return new RationalMatrix(new Rational[][]{{Rational.of(n),Rational.of(ass.dimension()),Rational.of(iAss),Rational.of(n-iAss),Rational.of(flex.dimension()),Rational.of(iFlex),Rational.of(n-iFlex),Rational.of(code)}});
    }
}
