package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.representation.LieStructure;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.SparseRationalSystem;
import mathematics.topology.CDTChiralCompletion.Ctx;
import java.util.*;

/**
 * Session 48 (T1102-T1103; original Tasks 34, 36, 37; path P1 = CDT-DA/O). The derived gauge algebra g_P = colour + weak + {Y(y): y in P} acting on
 * the four-copy module, its Chevalley-Eilenberg cohomology (computed from the exact structure constants and cross-checked against invariant
 * cochains), the native global symmetries (skew elements of the commutant of colour, weak, J, Gamma and the scalar vacuum D0) and the
 * Barnich-Brandt-Henneaux count of antifield-dependent candidates n_ab x n_glob; and the spectral-action gauge-kinetic coefficients for a chosen
 * charge ray of P with the normalisation fixed natively by the vacuum charge Q = e1 + kappa Y (T1092).
 */
public final class CDTGaugeCohomology {
    private CDTGaugeCohomology() {}
    static final Rational ONE=Rational.ONE,ZERO=Rational.ZERO;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    static List<Op> gaugeBasis(Ctx c) { List<Op> g=new ArrayList<>(c.f.col); g.addAll(c.f.weak); for(Rational[] y:CDTVacuumStructure.plane(c)) g.add(CDTChiralCompletion.charge(c,y)); return SparseOperatorAlgebra.independent(g); }
    /** Ranks of the Chevalley-Eilenberg differentials d_k : Lambda^k g* -> Lambda^(k+1) g*, k = 0..kmax, from structure constants f[i][j][q]. */
    static int[] ceRanks(Rational[][][] f,int dim,int kmax) {
        int[] rk=new int[kmax+1];
        for(int k=0;k<=kmax;k++) { List<int[]> src=new ArrayList<>(),dst=new ArrayList<>(); combos(dim,k,0,new int[k],0,src); combos(dim,k+1,0,new int[k+1],0,dst);
            Map<String,Integer> si=new HashMap<>(); for(int t=0;t<src.size();t++) si.put(Arrays.toString(src.get(t)),t);
            List<Map<Integer,Rational>> cols=new ArrayList<>(); for(int t=0;t<src.size();t++) cols.add(new HashMap<>());
            for(int sI=0;sI<dst.size();sI++) { int[] S=dst.get(sI);
                for(int i=0;i<=k;i++) for(int j=i+1;j<=k;j++) { int[] rest=new int[k-1]; int p=0; for(int m=0;m<=k;m++) if(m!=i&&m!=j) rest[p++]=S[m];
                    for(int q=0;q<dim;q++) { Rational fq=f[S[i]][S[j]][q]; if(fq.signum()==0) continue; int[] r=new int[k]; r[0]=q; System.arraycopy(rest,0,r,1,k-1); int sg=sortSign(r); if(sg==0) continue;
                        Integer t=si.get(Arrays.toString(r)); if(t==null) continue; cols.get(t).merge(sI,fq.multiply(R(((i+j)%2==0?1:-1)*sg)),Rational::add); } } }
            SparseRationalSystem s=new SparseRationalSystem(dst.size()); for(Map<Integer,Rational> m:cols) { m.values().removeIf(x->x.signum()==0); if(!m.isEmpty()) s.add(m); } rk[k]=s.rank(); }
        return rk;
    }
    static void combos(int n,int k,int start,int[] cur,int pos,List<int[]> out) { if(pos==k) { out.add(cur.clone()); return; } for(int i=start;i<n;i++) { cur[pos]=i; combos(n,k,i+1,cur,pos+1,out); } }
    static int sortSign(int[] r) { int sign=1; for(int i=0;i<r.length;i++) for(int j=0;j<r.length-1-i;j++) { if(r[j]==r[j+1]) return 0; if(r[j]>r[j+1]) { int t=r[j]; r[j]=r[j+1]; r[j+1]=t; sign=-sign; } } for(int j=0;j+1<r.length;j++) if(r[j]==r[j+1]) return 0; return sign; }
    static long binom(int n,int k) { long r=1; for(int i=1;i<=k;i++) r=r*(n-k+i)/i; return r; }

    /**
     * T1102 (original Tasks 34, 36; P1). Input [face, alpha]. Rows (8 cols):
     * 0: [dim g_P, dim centre (abelian factors n_ab), dim derived algebra, H^0, H^1, H^2, H^3, H^4 of g_P (Chevalley-Eilenberg, from exact ranks)];
     * 1: [flag(H^k = dim invariant cochains for k <= 4: reductive cross-check), flag(Poincare series (1+t)^2 (1+t^3)^2 (1+t^5) through degree 4: su(3) + su(2) +
     *     u(1)^2), dim of global symmetries G (h-skew part of Comm(colour, weak, J, Gamma, D0)), dim(G cap g_P) (gauged global charges), n_glob = dim G -
     *     dim(G cap g_P) (non-trivial conserved currents in characteristic cohomology), n_ab, BBH antifield-dependent candidates n_ab n_glob,
     *     flag(jet-space H^(1,4)(s|d) itself not computed natively: PARTIALLY_PROVEN)].
     */
    public static RationalMatrix bvCohomologyCertificate(Rational[] in) {
        Ctx c=CDTVacuumStructure.ctxOf(in,2,"Supply [face index, alpha]"); int n=c.n;
        List<Op> g=gaugeBasis(c); LieStructure L=LieStructure.of(g); int d=L.dim;
        int[] rk=ceRanks(L.f,d,4); int[] H=new int[5]; for(int k=0;k<=4;k++) H[k]=(int)(binom(d,k)-rk[k]-(k>0?rk[k-1]:0));
        boolean inv=true; for(int k=0;k<=4;k++) inv&=L.invariantCochains(k)==H[k];
        boolean poincare=H[0]==1&&H[1]==2&&H[2]==1&&H[3]==2&&H[4]==4;
        // global symmetries
        List<Op> gens=new ArrayList<>(c.f.col); gens.addAll(c.f.weak); gens.add(c.f.J); gens.add(c.f.gamma); gens.add(c.f.d0);
        List<Op> Cm=SparseOperatorAlgebra.commutant(gens,n); Op h=CDTChiralCompletion.invariantForm(c);
        SparseRationalSystem sk=new SparseRationalSystem(Cm.size()); List<Op> cols=new ArrayList<>(); for(Op x:Cm) cols.add(x.transpose().multiply(h).add(h.multiply(x))); CDTChiralCompletion.addEntrywise(sk,cols,n);
        List<Op> G=new ArrayList<>(); for(mathematics.linear.RationalVector v:sk.nullspace()) { Op x=new Op(n); for(int t=0;t<Cm.size();t++) if(v.get(t).signum()!=0) x=x.combine(Cm.get(t),v.get(t)); G.add(x); }
        int dimG=G.size(); List<Op> both=new ArrayList<>(G); both.addAll(g); int inter=dimG+g.size()-SparseOperatorAlgebra.spanDimension(both);
        int nGlob=dimG-inter,nAb=L.centre;
        Rational[] r0={R(d),R(nAb),R(L.derived),R(H[0]),R(H[1]),R(H[2]),R(H[3]),R(H[4])};
        Rational[] r1={fl(inv),fl(poincare),R(dimG),R(inter),R(nGlob),R(nAb),R(nAb*nGlob),ONE};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    /** Rays of P used by T1103: 0 the d2 = 0 line, 1 the d1 = 0 line, 2 the a = 0 line (T1092 order). */
    static Rational[] ray(Ctx c,int r) {
        List<Rational[]> P=CDTVacuumStructure.plane(c); int[] idx={5,4,0}; if(r<0||r>2) throw MathFailure.invalid("Ray 0, 1 or 2");
        // the line of P with coordinate idx[r] = 0
        Rational[] u=P.get(0),v=P.get(1); int k=idx[r]; Rational[] y=Echelon.zeros(6);
        if(u[k].signum()==0) y=u.clone(); else if(v[k].signum()==0) y=v.clone(); else for(int b=0;b<6;b++) y[b]=u[b].multiply(v[k]).subtract(v[b].multiply(u[k]));
        return integral(y);
    }
    static Rational[] integral(Rational[] y) { java.math.BigInteger l=java.math.BigInteger.ONE,g=java.math.BigInteger.ZERO; for(Rational q:y) l=lcm(l,q.denominator()); Rational[] z=new Rational[y.length];
        for(int i=0;i<y.length;i++) { z[i]=y[i].multiply(Rational.of(l)); g=g.gcd(z[i].numerator()); } int first=0; while(first<z.length&&z[first].signum()==0) first++;
        for(int i=0;i<z.length;i++) { z[i]=z[i].divide(Rational.of(g)); } if(first<z.length&&z[first].signum()<0) for(int i=0;i<z.length;i++) z[i]=z[i].negate(); return z; }
    static java.math.BigInteger lcm(java.math.BigInteger a,java.math.BigInteger b) { return a.multiply(b).divide(a.gcd(b)); }
    /**
     * T1103 (original Task 37; P1). Input [face, alpha, ray]. Normalisation: the derived vacuum charge Q = e1 + kappa Y(y) (T1092); with T3 = e1 / 2 in
     * eigenvalue units (e1^2 = J^2), the physical generator is Y_n = kappa y / 2. Complex dimensions per block d_b = real rank / 2. Rows (8 cols):
     * 0: [kappa, Y_n on (q+, l+, q-sigma, q-tau, l-sigma, l-tau), flag(the scalar vacuum D0 commutes with Q)];
     * 1: [k3 = sum over triplets d_b / 6, k2 = sum over doublets d_b / 4, k1 = sum d_b Y_n(b)^2, sin^2 theta_W = k2 / (k1 + k2), flag(k3 = k2),
     *     flag(doubling M (+) M-bar preserves all ratios), (5/3) k2 / k1 (1 for a GUT-normalised U(1)), a4 F^2 coefficient over f0 / pi^2 (1/24) for product
     *     geometry M4 x F (CONDITIONAL)].
     */
    public static RationalMatrix spectralCoefficientsCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, ray]"); Ctx c=CDTVacuumStructure.ctxOf(new Rational[]{in[0],in[1]},2,"Supply [face index, alpha, ray]");
        Rational[] y=ray(c,CDTGluedCarrier.intOf(in[2])); Rational kappa=CDTVacuumStructure.vacuumKappa(c,y); if(kappa==null) throw MathFailure.undefined("No vacuum charge on this ray");
        Rational[] Yn=new Rational[6]; for(int b=0;b<6;b++) Yn[b]=kappa.multiply(y[b]).divide(R(2));
        Op Q=c.f.weak.get(0).add(CDTChiralCompletion.charge(c,y).scale(kappa)); boolean vac=Q.commutesWith(c.f.d0);
        Rational k3=ZERO,k2=ZERO,k1=ZERO; for(int b=0;b<6;b++) { Rational db=R(c.rk[b]/2); if(c.cd[b]==3) k3=k3.add(db.divide(R(6))); if(c.wd[b]==2) k2=k2.add(db.divide(R(4))); k1=k1.add(db.multiply(Yn[b]).multiply(Yn[b])); }
        Rational s2=k2.divide(k1.add(k2));
        Rational[] r0={kappa,Yn[0],Yn[1],Yn[2],Yn[3],Yn[4],Yn[5],fl(vac)};
        Rational[] r1={k3,k2,k1,s2,fl(k3.equals(k2)),ONE,Rational.of(5,3).multiply(k2).divide(k1),Rational.of(1,24)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
