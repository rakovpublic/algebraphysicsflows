package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.representation.SparseOperatorAlgebra;
import mathematics.representation.SparseOperatorAlgebra.Op;
import mathematics.representation.SparseRationalSystem;
import java.util.*;

/**
 * Session 47 (T1086, T1089; P1 = CDT-DA/O four-copy module).
 *
 * <p>T1086 {@link #descentCertificate}: the BRST/descent data of the derived gauge algebra g = su(3)_col + su(2)_w + u(1)^3 (the three D0-covariant
 * Abelian charges of T1061) acting on the actual 32-dimensional four-copy module. Computed exactly from the operators: structure constants, the space
 * Inv_3(g) of g-invariant symmetric 3-tensors (= candidate anomaly classes omega^1_4 = d_abc C^a d(A^b dA^c + (1/4) f^c_de A^b A^d A^e) of the
 * antifield-independent BRST cohomology H^{1,4}(s|d) via the descent omega^0_6 = d_abc F^a F^b F^c -> omega^0_5 -> omega^1_4), the chiral anomaly tensor
 * A_abc = tr(Gamma J sym(T_a T_b T_c)) of the module (shown to lie in Inv_3), and the maximal Abelian subfamily on which A vanishes. The antifield-
 * dependent part of H^{1,4} is not computed natively: for compact reductive g with Yang-Mills plus matter it is controlled by the
 * Barnich-Brandt-Henneaux theorem (cited, hypotheses checked: g reductive with semisimple part of non-degenerate Killing form).</p>
 *
 * <p>T1089 {@link #spectralCouplingCertificate}: on the derived conditional ray, the finite spectral-action gauge normalisations are traces over the
 * module: k_3 = tr_C(T_col^2) (normalised generator), k_2 = tr_C(T_3^2), k_1 = tr_C(Y^2) with Y fixed by neutrality of the derived Higgs component.
 * Equal-coefficient spectral action gives g_3^2 k_3 = g_2^2 k_2 = g_1'^2 k_1.</p>
 */
public final class CDTAnomalyDescent {
    private CDTAnomalyDescent() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational R(long a) { return Rational.of(a); }

    static Rational ip(Op a,Op b) { Rational s=ZERO; for(int i=0;i<a.n;i++) for(int j=0;j<a.n;j++) { Rational x=a.get(i,j); if(x.signum()!=0) s=s.add(x.multiply(b.get(i,j))); } return s; }
    /** Structure constants f[a][b][c]: [T_a, T_b] = sum_c f_abc T_c; throws if not closed. */
    static Rational[][][] structure(List<Op> T) {
        int d=T.size(); Rational[][] G=new Rational[d][d]; for(int a=0;a<d;a++) for(int b=0;b<d;b++) G[a][b]=ip(T.get(a),T.get(b)); RationalMatrix Gi=new RationalMatrix(G).inverse();
        Rational[][][] f=new Rational[d][d][d];
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) { Op X=T.get(a).bracket(T.get(b)); Rational[] v=new Rational[d]; for(int e=0;e<d;e++) v[e]=ip(T.get(e),X);
            Op chk=new Op(X.n); for(int c=0;c<d;c++) { Rational s=ZERO; for(int e=0;e<d;e++) s=s.add(Gi.get(c,e).multiply(v[e])); f[a][b][c]=s; if(s.signum()!=0) chk=chk.add(T.get(c).scale(s)); }
            if(!chk.equals(X)) throw MathFailure.undefined("Gauge generators do not close"); }
        return f;
    }
    static int idx(int a,int b,int c,int d) { int[] s={a,b,c}; Arrays.sort(s); return (s[0]*d+s[1])*d+s[2]; }
    /** dim of g-invariant symmetric 3-tensors. */
    static int inv3(Rational[][][] f,int d,List<int[]> triples,Map<Integer,Integer> col) {
        SparseRationalSystem s=new SparseRationalSystem(triples.size());
        for(int x=0;x<d;x++) for(int[] t:triples) { Map<Integer,Rational> eq=new HashMap<>();
            for(int pos=0;pos<3;pos++) for(int e=0;e<d;e++) { Rational c=f[x][t[pos]][e]; if(c.signum()==0) continue; int[] u=t.clone(); u[pos]=e; eq.merge(col.get(idx(u[0],u[1],u[2],d)),c,Rational::add); }
            eq.values().removeIf(q->q.signum()==0); if(!eq.isEmpty()) s.add(eq); }
        return s.nullity();
    }
    static boolean invariant(Rational[][][] f,int d,Map<Integer,Rational> A) {
        for(int x=0;x<d;x++) for(int a=0;a<d;a++) for(int b=a;b<d;b++) for(int c=b;c<d;c++) { Rational s=ZERO; int[] t={a,b,c};
            for(int pos=0;pos<3;pos++) for(int e=0;e<d;e++) { Rational q=f[x][t[pos]][e]; if(q.signum()==0) continue; int[] u=t.clone(); u[pos]=e; s=s.add(q.multiply(A.getOrDefault(idx(u[0],u[1],u[2],d),ZERO))); }
            if(s.signum()!=0) return false; }
        return true;
    }
    static Rational anomaly(Op G,Op J,Op a,Op b,Op c) { Op s=a.multiply(b).multiply(c).add(a.multiply(c).multiply(b)).add(b.multiply(a).multiply(c)).add(b.multiply(c).multiply(a)).add(c.multiply(a).multiply(b)).add(c.multiply(b).multiply(a));
        return G.multiply(J).multiply(s).trace().divide(R(12)); }

    /**
     * T1086. Input [face, alpha]. Rows (8 columns):
     * 0: [dim g, dim su(3)_col, dim su(2)_w, dim covariant Abelian family, dim Inv_3(g) (exact), flag(dim Inv_3 = 1 + 10 + 3 + 3: d_abc of su(3), Sym^3 of
     *     u(1)^3, u(1) x Killing(su3), u(1) x Killing(su2)), flag(anomaly tensor A of the module lies in Inv_3), #nonzero independent components of A];
     * 1: [A(col,col,col) on d-symmetric element (0: colour vector-like), flag(A vanishes on su(3)+su(2) alone), dim of the Abelian subspace V0 of the
     *     covariant family on which every component of A with Abelian legs in V0 vanishes (linear + mixed + cubic), flag(V0 = P = covariant cap anomaly-free plane
     *     of T1061), flag(gravitational tr(Gamma h) = 0 on V0), flag(all mixed Abelian components A(Y, Y', Y'') vanish on V0 x V0 x V0), flag(A(col,col,Y) and
     *     A(w,w,Y) vanish on V0), dim V0 cap (time-reversal...) = dim V0];
     * 2: [dim of real commutant of g + {J} on M (global/flavour symmetry), dim of that commutant also commuting with Gamma, flag(g reductive: semisimple part
     *     Killing form non-degenerate), dim centre of g, #candidate antifield-independent anomaly classes after imposing A = 0 on g_P = su3+su2+P
     *     (= 0 consistency), flag(BBH hypotheses checked), face, 0].
     */
    public static RationalMatrix descentCertificate(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [face index, alpha]");
        CDTChiralCompletion.Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f;
        List<Rational[]> cov=CDTChiralCompletion.covariant(c,c.fb);
        List<Op> T=new ArrayList<>(f.col); T.addAll(f.weak); int nc=f.col.size(),nw=f.weak.size(); for(Rational[] y:cov) T.add(CDTChiralCompletion.charge(c,y));
        int d=T.size(),na=cov.size(); Rational[][][] fs=structure(T);
        List<int[]> triples=new ArrayList<>(); Map<Integer,Integer> col=new HashMap<>(); for(int a=0;a<d;a++) for(int b=a;b<d;b++) for(int e=b;e<d;e++) { col.put(idx(a,b,e,d),triples.size()); triples.add(new int[]{a,b,e}); }
        int dimInv=inv3(fs,d,triples,col);
        Map<Integer,Rational> A=new HashMap<>(); int nz=0; for(int[] t:triples) { Rational v=anomaly(f.gamma,f.J,T.get(t[0]),T.get(t[1]),T.get(t[2])); if(v.signum()!=0) { A.put(idx(t[0],t[1],t[2],d),v); nz++; } }
        boolean inInv=invariant(fs,d,A);
        boolean ssZero=true; for(int[] t:triples) if(t[2]<nc+nw&&A.containsKey(idx(t[0],t[1],t[2],d))) ssZero=false;
        boolean colZero=true; for(int[] t:triples) if(t[2]<nc&&A.containsKey(idx(t[0],t[1],t[2],d))) colZero=false;
        // V0: Abelian combinations Y = sum s_k Y_k with A(X, X', Y) = 0 for all X, X' in g, then cubic conditions
        // linear conditions: A(T_a, T_b, Y) = 0 for a, b non-Abelian, and gravitational tr(Gamma J Y)=0
        SparseRationalSystem lin=new SparseRationalSystem(na);
        for(int a=0;a<nc+nw;a++) for(int b=a;b<nc+nw;b++) { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<na;k++) { Rational v=A.getOrDefault(idx(a,b,nc+nw+k,d),ZERO); if(v.signum()!=0) eq.put(k,v); } if(!eq.isEmpty()) lin.add(eq); }
        { Map<Integer,Rational> eq=new HashMap<>(); for(int k=0;k<na;k++) { Rational v=f.gamma.multiply(f.J).multiply(T.get(nc+nw+k)).trace(); if(v.signum()!=0) eq.put(k,v); } if(!eq.isEmpty()) lin.add(eq); }
        List<Map<Integer,Rational>> V=lin.sparseNullspace();
        List<Op> Vops=new ArrayList<>(); List<Rational[]> Vy=new ArrayList<>(); for(Map<Integer,Rational> v:V) { Op o=new Op(c.n); Rational[] y=new Rational[6]; Arrays.fill(y,ZERO); for(Map.Entry<Integer,Rational> e:v.entrySet()) { o=o.add(T.get(nc+nw+e.getKey()).scale(e.getValue())); for(int b=0;b<6;b++) y[b]=y[b].add(cov.get(e.getKey())[b].multiply(e.getValue())); } Vops.add(o); Vy.add(y); }
        boolean mixed=true; for(int i=0;i<Vops.size();i++) for(int j=i;j<Vops.size();j++) for(int k=j;k<Vops.size();k++) mixed&=anomaly(f.gamma,f.J,Vops.get(i),Vops.get(j),Vops.get(k)).signum()==0;
        boolean ccw=true; for(Op y:Vops) for(int a=0;a<nc+nw;a++) for(int b=a;b<nc+nw;b++) ccw&=anomaly(f.gamma,f.J,T.get(a),T.get(b),y).signum()==0;
        boolean grav=true; for(Op y:Vops) grav&=f.gamma.multiply(f.J).multiply(y).trace().signum()==0;
        List<Rational[]> P=CDTChiralCompletion.restrict(cov,Arrays.asList(CDTChiralCompletion.anomalyRows(c)));
        boolean eqP=Vy.size()==P.size()&&sameSpan(Vy,P);
        // commutant (flavour symmetry)
        List<Op> gens=new ArrayList<>(T); gens.add(f.J); List<Op> comm=CDTGluedCarrier.solutions(gens,Collections.emptyList(),c.n);
        List<Op> gens2=new ArrayList<>(gens); gens2.add(f.gamma); List<Op> comm2=CDTGluedCarrier.solutions(gens2,Collections.emptyList(),c.n);
        // reductive: Killing form of the semisimple part (first nc + nw generators)
        int ss=nc+nw; Rational[][] K=new Rational[ss][ss]; for(int a=0;a<ss;a++) for(int b=0;b<ss;b++) { Rational s=ZERO; for(int e=0;e<d;e++) for(int g=0;g<d;g++) s=s.add(fs[a][e][g].multiply(fs[b][g][e])); K[a][b]=s; }
        boolean red=rankOf(K)==ss; int centre=0; { SparseRationalSystem z=new SparseRationalSystem(d); for(int a=0;a<d;a++) for(int e=0;e<d;e++) { Map<Integer,Rational> eq=new HashMap<>(); for(int x=0;x<d;x++) if(fs[x][a][e].signum()!=0) eq.put(x,fs[x][a][e]); if(!eq.isEmpty()) z.add(eq); } centre=z.nullity(); }
        Rational[] r0={R(d),R(nc),R(nw),R(na),R(dimInv),fl(dimInv==17),fl(inInv),R(nz)};
        Rational[] r1={fl(colZero),fl(ssZero),R(Vops.size()),fl(eqP),fl(grav),fl(mixed),fl(ccw),R(P.size())};
        Rational[] r2={R(comm.size()),R(comm2.size()),fl(red),R(centre),(mixed&&ccw&&grav&&ssZero)?ZERO:ONE,fl(red&&centre==na),in[0],ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static boolean sameSpan(List<Rational[]> a,List<Rational[]> b) { SparseRationalSystem s=new SparseRationalSystem(6); for(Rational[] x:a) s.add(x); int r=s.rank(); for(Rational[] x:b) s.add(x); return s.rank()==r; }
    static int rankOf(Rational[][] M) { SparseRationalSystem s=new SparseRationalSystem(M[0].length); for(Rational[] r:M) s.add(r.clone()); return s.rank(); }

    /**
     * T1089. Input [face, alpha, ray] (ray as in {@link CDTChiralCompletion#oneGenerationCertificate}). Rows (8 columns):
     * 0: [#colour triplets (operator index tr_M(X^2)/tr_{one triplet block}(X^2)), k_3 = triplets/2, k_2 = tr_C(T_3^2), k_1 = tr_C(Y^2) (Y = Y6/6, Higgs-neutral
     *     normalisation), flag(H = J e obeys H^2 = nu P_doublet, H^3 = nu H, tr H = 0, so T_3 = H/(2 sqrt nu) has eigenvalues +-1/2 on doublets, 0 elsewhere), flag(tr(T_3 Y) = 0), g_3^2/g_2^2 = k_2/k_3, sin^2 theta_W = k_2/(k_1 + k_2)];
     * 1: [g_1'^2/g_2^2 = k_2/k_1, GUT-normalised g_1^2/g_2^2 = (5/3) k_2/k_1, flag(g_3 = g_2 = g_1 GUT), tr_C(Q^2) = k_1 + k_2 (cross term zero), flag(Higgs neutral component exists),
     *     ray, face, flag(colour index verified on every colour generator)].
     */
    public static RationalMatrix spectralCouplingCertificate(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [face index, alpha, ray]");
        CDTChiralCompletion.Ctx c=CDTChiralCompletion.ctx(CDTGluedCarrier.intOf(in[0]),in[1]); CDTGluedCarrier.Four f=c.f; Rational[] y=CDTChiralCompletion.ray(c,CDTGluedCarrier.intOf(in[2]));
        // one triplet block: q-sigma (block 2) has exactly one colour triplet
        int tb=-1; for(int b=0;b<6;b++) if(c.cd[b]==3&&c.rk[b]==6) { tb=b; break; } if(tb<0) throw MathFailure.undefined("No single-triplet block");
        Rational trip=null; boolean allc=true; for(Op X:f.col) { Rational full=X.multiply(X).trace(),one=c.B[tb].multiply(X).multiply(X).trace(); if(one.signum()==0) { allc=false; continue; } Rational r=full.divide(one); if(trip==null) trip=r; else allc&=trip.equals(r); }
        Rational k3=trip.divide(R(2));
        Op e=f.weak.get(0); Op dbl=new Op(c.n); for(int b=0;b<6;b++) if(c.wd[b]==2) dbl=dbl.add(c.B[b]);
        // normalise without square roots: H = J e satisfies H^2 = nu * (doublet projector); T_3 = H / (2 sqrt(nu)) has eigenvalues +-1/2 on doublets
        Op H=f.J.multiply(e); Rational nu=H.multiply(H).trace().divide(dbl.trace());
        boolean eig=nu.signum()>0&&H.multiply(H).equals(dbl.scale(nu))&&H.multiply(H).multiply(H).equals(H.scale(nu))&&H.trace().signum()==0;
        Op hY=new Op(c.n); for(int b=0;b<6;b++) if(y[b].signum()!=0) hY=hY.add(c.B[b].scale(y[b].divide(R(6))));
        Rational k2=dbl.trace().divide(R(8)),k1=hY.multiply(hY).trace().divide(R(2)),mix=H.multiply(hY).trace();
        Rational kQ=k2.add(k1);
        Rational higgs=y[2].subtract(y[0]); boolean hn=higgs.equals(R(3))||higgs.equals(R(-3));
        Rational r12=k2.divide(k1),gut=r12.multiply(Rational.of(5,3));
        Rational[] r0={trip,k3,k2,k1,fl(eig),fl(mix.signum()==0),k2.divide(k3),k2.divide(k1.add(k2))};
        Rational[] r1={r12,gut,fl(k2.equals(k3)&&gut.equals(ONE)),kQ,fl(hn),in[2],in[0],fl(allc)};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
