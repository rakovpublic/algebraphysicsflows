package mathematics.analytic;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.core.MathFailure;
import java.util.*;

/**
 * G5 analytic K-homology: odd Fredholm modules over the Laurent polynomials C[z,z^{-1}] (dense in C(S^1)).
 * H = l^2(Z) (tensor C^r for direct sums), pi(u) = multiplication by u, F = 2P - 1 with P the Hardy projection onto
 * span{e_n : n>=0}, plus an optional finite-rank Hermitian perturbation K supported on a window of Z.  Commutators
 * [F, pi(u)] and F^2 - 1 are computed as exact finite matrices (so compactness is certified by finite rank);
 * operator homotopies F + sK, degenerate modules, direct sums and the index pairing with K_1 are exact, and the
 * six-term sequence of the Toeplitz extension 0 -> K -> T -> C(S^1) -> 0 is computed and checked for exactness.
 */
public final class FredholmModules implements java.io.Serializable {
    private FredholmModules() {}
    static final RationalComplex ZERO=new RationalComplex(Rational.ZERO,Rational.ZERO),ONE=new RationalComplex(Rational.ONE,Rational.ZERO);
    public static final class OddModule implements java.io.Serializable {
        final int copies; final boolean degenerate; final Map<List<Integer>,RationalComplex> K; final String name;
        /** copies of the Hardy module (direct sum) with perturbation K: (copy*N+row, copy*N+col) keys as (row, col) in Z^2 with a copy index. */
        OddModule(String name,int copies,boolean degenerate,Map<List<Integer>,RationalComplex> K) { this.name=name; this.copies=copies; this.degenerate=degenerate; this.K=K; }
        public static OddModule hardy() { return new OddModule("Hardy (Toeplitz) module",1,false,Collections.<List<Integer>,RationalComplex>emptyMap()); }
        /** Degenerate module on l^2(Z) (x) C^2, F = [[0,1],[1,0]] commuting with pi(u) (x) 1. */
        public static OddModule degenerateModule() { return new OddModule("degenerate swap module",1,true,Collections.<List<Integer>,RationalComplex>emptyMap()); }
        public OddModule directSum(OddModule o) { if(degenerate||o.degenerate) { if(degenerate&&o.degenerate) return this; return degenerate?o:this; } Map<List<Integer>,RationalComplex> k=new HashMap<>(K); for(Map.Entry<List<Integer>,RationalComplex> e:o.K.entrySet()) k.put(Arrays.asList(e.getKey().get(0),e.getKey().get(1),e.getKey().get(2)+copies),e.getValue()); return new OddModule(name+" (+) "+o.name,copies+o.copies,false,k); }
        /** Finite-rank Hermitian perturbation K (keys (row, col, copy)); rejected unless Hermitian. */
        public OddModule perturb(Map<List<Integer>,RationalComplex> k) { for(Map.Entry<List<Integer>,RationalComplex> e:k.entrySet()) { List<Integer> t=Arrays.asList(e.getKey().get(1),e.getKey().get(0),e.getKey().get(2)); if(!e.getValue().conjugate().equals(k.getOrDefault(t,ZERO))) throw MathFailure.invalid("Perturbation must be Hermitian"); } Map<List<Integer>,RationalComplex> m=new HashMap<>(K); for(Map.Entry<List<Integer>,RationalComplex> e:k.entrySet()) m.merge(e.getKey(),e.getValue(),RationalComplex::add); return new OddModule(name+" + K",copies,degenerate,m); }
        public int copies() { return copies; }
        public boolean isDegenerate() { return degenerate; }
        static int f(int n) { return n>=0?1:-1; }
        /** Exact matrix of 2[P, M_u] (unperturbed part) on its finite support: (row, col) -> entry. */
        public SortedMap<List<Integer>,RationalComplex> commutator(SortedMap<Integer,RationalComplex> u) {
            TreeMap<List<Integer>,RationalComplex> out=new TreeMap<>((Comparator<List<Integer>>&java.io.Serializable)(a,b)->{ int c=Integer.compare(a.get(0),b.get(0)); return c!=0?c:Integer.compare(a.get(1),b.get(1)); }); if(degenerate) return out;
            int K0=Math.max(Math.abs(u.firstKey()),Math.abs(u.lastKey()));
            for(int n=-K0-1;n<=K0+1;n++) for(Map.Entry<Integer,RationalComplex> e:u.entrySet()) { int m=n+e.getKey(); int d=f(m)-f(n); if(d!=0) out.put(Arrays.asList(m,n),e.getValue().multiply(new RationalComplex(Rational.of(d),Rational.ZERO))); }
            return out; }
        /** Rank of the commutator [F, pi(u)] (finite, hence compact), including the perturbation part. */
        public int commutatorRank(SortedMap<Integer,RationalComplex> u) { SortedMap<List<Integer>,RationalComplex> c=commutator(u); Map<List<Integer>,RationalComplex> full=new HashMap<>(); for(Map.Entry<List<Integer>,RationalComplex> e:c.entrySet()) full.put(e.getKey(),e.getValue());
            // [K, M_u] = K M_u - M_u K (copy 0 only shown for rank; copies are independent)
            for(Map.Entry<List<Integer>,RationalComplex> k:K.entrySet()) for(Map.Entry<Integer,RationalComplex> e:u.entrySet()) { List<Integer> a=Arrays.asList(k.getKey().get(0),k.getKey().get(1)-e.getKey()); full.merge(a,k.getValue().multiply(e.getValue()),RationalComplex::add); List<Integer> b=Arrays.asList(k.getKey().get(0)+e.getKey(),k.getKey().get(1)); full.merge(b,k.getValue().multiply(e.getValue()).negate(),RationalComplex::add); }
            return rank(full)*Math.max(1,copies); }
        /** Rank of F_1^2 - 1 = FK + KF + K^2 (finite: the perturbed module is a compact perturbation along F + sK). */
        public int perturbationDefectRank() { int total=0; for(int cp=0;cp<Math.max(1,copies);cp++) { Map<List<Integer>,RationalComplex> k=new HashMap<>(); for(Map.Entry<List<Integer>,RationalComplex> e:K.entrySet()) if(e.getKey().get(2)==cp) k.put(Arrays.asList(e.getKey().get(0),e.getKey().get(1)),e.getValue());
                Map<List<Integer>,RationalComplex> m=new HashMap<>(); for(Map.Entry<List<Integer>,RationalComplex> e:k.entrySet()) { int i=e.getKey().get(0),j=e.getKey().get(1); m.merge(e.getKey(),e.getValue().multiply(new RationalComplex(Rational.of(f(i)+f(j)),Rational.ZERO)),RationalComplex::add); }
                for(Map.Entry<List<Integer>,RationalComplex> x:k.entrySet()) for(Map.Entry<List<Integer>,RationalComplex> y:k.entrySet()) if(x.getKey().get(1).equals(y.getKey().get(0))) m.merge(Arrays.asList(x.getKey().get(0),y.getKey().get(1)),x.getValue().multiply(y.getValue()),RationalComplex::add);
                total+=rank(m); } return total; }
        /** Index pairing <[u],[F]> = index(P u P) for the Hardy module (copies add; degenerate modules pair to 0). */
        public Object[] indexPairing(SortedMap<Integer,RationalComplex> u) { if(degenerate) return new Object[]{0,Evidence.of(MathStatus.EXACT_EVALUATED,"degenerate module").certificate("[F, pi(u)] = 0 exactly")}; Object[] t=LaurentLoop.toeplitzIndex(u); Evidence ev=((Evidence)t[1]); if(!K.isEmpty()) ev=ev.certificate("finite-rank Hermitian perturbation: operator homotopy F+sK with F_s^2-1 finite rank").hypothesis("index pairing is invariant under compact perturbation"); return new Object[]{((Integer)t[0])*copies,ev}; }
    }
    static int rank(Map<List<Integer>,RationalComplex> m) { if(m.isEmpty()) return 0; TreeSet<Integer> rows=new TreeSet<>(),cols=new TreeSet<>(); for(Map.Entry<List<Integer>,RationalComplex> e:m.entrySet()) if(!e.getValue().equals(ZERO)) { rows.add(e.getKey().get(0)); cols.add(e.getKey().get(1)); } if(rows.isEmpty()) return 0;
        List<Integer> R=new ArrayList<>(rows),C=new ArrayList<>(cols); Rational[][] a=new Rational[2*R.size()][2*C.size()]; for(Rational[] r:a) Arrays.fill(r,Rational.ZERO);
        for(int i=0;i<R.size();i++) for(int j=0;j<C.size();j++) { RationalComplex v=m.getOrDefault(Arrays.asList(R.get(i),C.get(j)),ZERO); a[2*i][2*j]=v.real; a[2*i][2*j+1]=v.imaginary.negate(); a[2*i+1][2*j]=v.imaginary; a[2*i+1][2*j+1]=v.real; }
        return new RationalMatrix(a).rank()/2; }
    // ------------------------------------------------------------------ six-term sequence
    /** One group/map entry of the cyclic six-term sequence. */
    public static final class SixTerm implements java.io.Serializable { public final String[] groups; public final int[] ranks; public final int[][][] maps; public final boolean[] exactAt; public final List<String> certificates;
        SixTerm(String[] g,int[] r,int[][][] m,boolean[] e,List<String> c) { groups=g; ranks=r; maps=m; exactAt=e; certificates=c; }
        public boolean exact() { for(boolean b:exactAt) if(!b) return false; return true; } }
    /**
     * Six-term sequence of 0 -> K -> T -> C(S^1) -> 0 with groups K0(K)=Z, K0(T)=Z[1], K0(C(S^1))=Z[1], K1(K)=0,
     * K1(T)=0, K1(C(S^1))=Z[z] (recorded standard computations); the maps are computed: iota_*[e00] = [1]-[SS^*] = 0 from
     * the exact Murray-von Neumann equivalence SS^* ~ S^*S = 1; pi_*[1] = [sigma(1)] = [1]; the index map
     * d[z] = index(T_z)[e00] computed in the Fock representation; exponential map into K1(K)=0.
     */
    public static SixTerm toeplitzSixTerm() {
        List<String> cert=new ArrayList<>(); ToeplitzAlgebra.Element S=ToeplitzAlgebra.Element.shift(),Ss=ToeplitzAlgebra.Element.shiftAdjoint(),one=ToeplitzAlgebra.Element.one();
        boolean iso=Ss.multiply(S).equals(one); boolean proj=S.multiply(Ss).equals(one.subtract(ToeplitzAlgebra.Element.matrixUnit(0,0))); if(!iso||!proj) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Toeplitz relations failed");
        cert.add("S^*S = 1 and SS^* = 1 - e00 exactly: [e00] = [1] - [SS^*] = 0 in K0(T)"); int iota=0;
        int pi=one.symbol().equals(Collections.singletonMap(0,ONE))?1:0; cert.add("sigma(1) = 1: pi_*[1] = [1]");
        int index=ToeplitzAlgebra.monomialIndex(1,0)[2]; cert.add("index(T_z) = index(S) = "+index+" (Fock: kernel 0, cokernel span{e0})");
        String[] g={"K0(K)","K0(T)","K0(C(S1))","K1(K)","K1(T)","K1(C(S1))"}; int[] r={1,1,1,0,0,1};
        int[][][] maps={{{iota}},{{pi}},new int[0][1],new int[0][0],new int[1][0],{{index}}};
        // exactness at each group: ker(out) = im(in), checked for rank<=1 free groups: im(in) saturated and equal to ker(out)
        boolean[] ex=new boolean[6];
        ex[0]=exactZ(index,iota);   // in: d: K1(C)->K0(K) (1x1), out: iota (1x1)
        ex[1]=exactZ(iota,pi);      // in: iota, out: pi
        ex[2]=pi!=0&&Math.abs(pi)==1; // in: pi (iso onto Z), out: exp into 0 -> ker = Z = im
        ex[3]=true; ex[4]=true;     // zero groups
        ex[5]=index!=0;             // in: from K1(T)=0, out: d injective iff index != 0
        return new SixTerm(g,r,maps,ex,cert);
    }
    /** Exactness at Z with incoming 1x1 map a and outgoing 1x1 map b: im(a) = aZ must equal ker(b). */
    static boolean exactZ(int a,int b) { if(b!=0) return a==0; return Math.abs(a)==1; }
}
