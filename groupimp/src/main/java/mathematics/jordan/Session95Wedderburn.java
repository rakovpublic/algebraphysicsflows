package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 95 certified Wedderburn decomposition of a finite-dimensional unital *-algebra of matrices over a multiquadratic field K = Q(i)(sqrt p_j) (Rule 119, PR-ALG95).
 *
 * <p>Input: generators (d x d over K) and the Hermitian Gram matrix G of the fibre form (h(x, y) = x^dagger G y), so that X* = G^-1 X^dagger G. Output: the generated algebra (closed under products
 * and *), its commutant and centre (exact linear algebra), and a certificate: central idempotents e_i (e^2 = e = e*, central, pairwise orthogonal, sum 1) obtained from the Yun square-free
 * factorisation of the characteristic polynomial of a self-adjoint central element z0 (a linear factor x - l gives e = g(z0) / g(l); one irreducible quadratic factor x^2 - t x + n gives the pair
 * e = E/2 +- s E (z0 - t/2) / (2 delta) in K[s]/(s^2 - delta), delta = t^2/4 - n, certified by formal identities in K[s]; a quadratic factor whose delta is a square in K is split
 * into two linear factors first); block sizes n_i = sqrt(dim A e_i) and multiplicities m_i = rank e_i / n_i;
 * matrix units e_ab = v_a v_b^dagger G / n_b (h-orthogonal basis v_a of the range, n_a = h(v_a, v_a)) with e_ab e_cd = delta_bc e_ad, sum e_aa = e, e_ab in A and e_ab* = (n_a / n_b) e_ba
 * (so sqrt(n_b / n_a) e_ab are *-matrix units). Outside the profile (several quadratic factors, cubic factors, n_i &gt; 1 and m_i &gt; 1) the result is BLOCKED with the exact reason.
 * No floating point; no target plane or type is an input.
 */
final class Session95Wedderburn {
    private Session95Wedderburn() {}

    static final class Block { int n, m, rank, dimAe; boolean quadratic, sign, unitsOK, unitsInProfile; RationalComplex[][][] e0, e1; RationalComplex[] delta; }
    static final class Cert { Session94Field K; int d, dimA, dimAstar, dimC, dimZ, zTries, splitQuadratics; boolean closedUnderStar, idemOK, centralOK, orthoOK, sumOK, selfAdjOK, blocked; String reason = ""; List<Block> blocks = new ArrayList<>();
        List<RationalComplex[][][]> A = new ArrayList<>(), comm = new ArrayList<>(), Z = new ArrayList<>(); RationalComplex[][][] G, Gi, z0; List<RationalComplex[][][]> gens;
        String centralSplitMethod="CHARACTERISTIC_POLYNOMIAL_PROFILE";int centralSeedsReceived,centralSeedsAccepted;
        List<int[]> types() { List<int[]> o = new ArrayList<>(); for (Block b : blocks) o.add(new int[]{b.n, b.m}); o.sort((x, y) -> x[0] != y[0] ? x[0] - y[0] : x[1] - y[1]); return o; } }

    // ------------------------------------------------------------------------------------------------------------ K helpers
    static RationalComplex[][][] inv(Session94Field K, RationalComplex[][][] A) { int d = A.length; RationalComplex[][][] M = K.zeroM(d, 2 * d); for (int i = 0; i < d; i++) { for (int j = 0; j < d; j++) M[i][j] = A[i][j]; M[i][d + i] = K.one(); }
        List<Integer> piv = K.rref(M); Session85Base.need(piv.size() == d && piv.get(d - 1) == d - 1, "invertible"); RationalComplex[][][] o = K.zeroM(d, d); for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) o[i][j] = M[i][d + j]; return o; }
    static RationalComplex[][][] star(Session94Field K, RationalComplex[][][] X, RationalComplex[][][] G, RationalComplex[][][] Gi) { return K.mulM(Gi, K.mulM(K.adj(X), G)); }
    static RationalComplex[][][] comb(Session94Field K, List<RationalComplex[][][]> B, List<RationalComplex[]> c) { RationalComplex[][][] o = K.zeroM(B.get(0).length, B.get(0).length); for (int i = 0; i < B.size(); i++) if (!K.isZero(c.get(i))) o = K.addM(o, K.scaleM(B.get(i), c.get(i))); return o; }
    static boolean commutes(Session94Field K, RationalComplex[][][] a, RationalComplex[][][] b) { return K.eqM(K.mulM(a, b), K.mulM(b, a)); }

    /** Existing commutant equations generalized to explicitly matched representation-generator tuples.
     * No identification of unrelated groups/cycles is supplied: callers must state that matching themselves.
     * Solutions are targetDimension x sourceDimension matrices X with X A_j = B_j X. */
    static List<RationalComplex[][][]> intertwinerBasis(Session94Field K,List<RationalComplex[][][]> source,List<RationalComplex[][][]> target,int sourceDimension,int targetDimension) {
        Session85Base.need(sourceDimension>0&&targetDimension>0&&source.size()==target.size(),"matched representation generator tuples and positive dimensions required");
        int ns=sourceDimension,nt=targetDimension;Session94Kato.Ech E=new Session94Kato.Ech(K);
        for(int g=0;g<source.size();g++) {
            RationalComplex[][][] A=source.get(g),B=target.get(g);Session85Base.need(A.length==ns&&B.length==nt,"representation dimensions");
            for(RationalComplex[][] row:A)Session85Base.need(row.length==ns,"square source representation");for(RationalComplex[][] row:B)Session85Base.need(row.length==nt,"square target representation");
            for(int i=0;i<nt;i++)for(int j=0;j<ns;j++) {
                RationalComplex[][] row=new RationalComplex[nt*ns][];for(int t=0;t<row.length;t++)row[t]=K.zero();
                for(int t=0;t<ns;t++)row[i*ns+t]=K.add(row[i*ns+t],A[t][j]);
                for(int t=0;t<nt;t++)row[t*ns+j]=K.sub(row[t*ns+j],B[i][t]);E.add(row);
            }
        }
        // Same equation and pivot order; only independent echelon rows stay live, not every raw equation.
        List<RationalComplex[][][]> out=new ArrayList<>();for(RationalComplex[][] v:K.kernel(E.rows.toArray(new RationalComplex[0][][]),nt*ns)) {
            RationalComplex[][][] X=K.zeroM(nt,ns);for(int i=0;i<nt;i++)for(int j=0;j<ns;j++)X[i][j]=v[i*ns+j];out.add(X);
        }return out;
    }

    // ------------------------------------------------------------------------------------------------------------ polynomials over K (index = degree)
    static RationalComplex[][] ptrim(Session94Field K, RationalComplex[][] p) { int d = p.length - 1; while (d > 0 && K.isZero(p[d])) d--; return Arrays.copyOf(p, d + 1); }
    static int pdeg(Session94Field K, RationalComplex[][] p) { p = ptrim(K, p); return p.length == 1 && K.isZero(p[0]) ? -1 : p.length - 1; }
    static RationalComplex[][] psub(Session94Field K, RationalComplex[][] a, RationalComplex[][] b) { RationalComplex[][] o = new RationalComplex[Math.max(a.length, b.length)][]; for (int i = 0; i < o.length; i++) o[i] = K.sub(i < a.length ? a[i] : K.zero(), i < b.length ? b[i] : K.zero()); return ptrim(K, o); }
    static RationalComplex[][] pmul(Session94Field K, RationalComplex[][] a, RationalComplex[][] b) { RationalComplex[][] o = new RationalComplex[a.length + b.length - 1][]; for (int i = 0; i < o.length; i++) o[i] = K.zero();
        for (int i = 0; i < a.length; i++) if (!K.isZero(a[i])) for (int j = 0; j < b.length; j++) if (!K.isZero(b[j])) o[i + j] = K.add(o[i + j], K.mul(a[i], b[j])); return ptrim(K, o); }
    static RationalComplex[][][] pdivmod(Session94Field K, RationalComplex[][] a, RationalComplex[][] b) { a = ptrim(K, a); b = ptrim(K, b); int db = pdeg(K, b); Session85Base.need(db >= 0, "division by 0");
        RationalComplex[][] r = a.clone(); int dq = Math.max(0, pdeg(K, a) - db); RationalComplex[][] q = new RationalComplex[dq + 1][]; for (int i = 0; i <= dq; i++) q[i] = K.zero(); RationalComplex[] lb = K.inv(b[db]);
        for (int k = pdeg(K, r); k >= db && k >= 0; k = pdeg(K, r)) { RationalComplex[] f = K.mul(r[k], lb); q[k - db] = f; RationalComplex[][] r2 = r.clone(); for (int j = 0; j <= db; j++) r2[k - db + j] = K.sub(r2[k - db + j], K.mul(f, b[j])); r2[k] = K.zero(); r = ptrim(K, r2); if (pdeg(K, r) < 0) break; }
        return new RationalComplex[][][]{ptrim(K, q), r}; }
    static RationalComplex[][] pmonic(Session94Field K, RationalComplex[][] p) { p = ptrim(K, p); RationalComplex[] l = K.inv(p[p.length - 1]); RationalComplex[][] o = new RationalComplex[p.length][]; for (int i = 0; i < p.length; i++) o[i] = K.mul(p[i], l); return o; }
    static RationalComplex[][] pgcd(Session94Field K, RationalComplex[][] a, RationalComplex[][] b) { a = ptrim(K, a); b = ptrim(K, b); while (pdeg(K, b) >= 0) { RationalComplex[][] r = pdivmod(K, a, b)[1]; a = b; b = r; } return pdeg(K, a) < 0 ? a : pmonic(K, a); }
    static RationalComplex[][] pder(Session94Field K, RationalComplex[][] p) { if (p.length == 1) return new RationalComplex[][]{K.zero()}; RationalComplex[][] o = new RationalComplex[p.length - 1][]; for (int i = 1; i < p.length; i++) o[i - 1] = K.scale(p[i], Qi.of(i, 0)); return ptrim(K, o); }
    /** Yun square-free decomposition: list of (factor, multiplicity) with f = prod a_i^i (monic input). */
    static List<Object[]> yun(Session94Field K, RationalComplex[][] f) { f = pmonic(K, f); List<Object[]> out = new ArrayList<>(); RationalComplex[][] a = pgcd(K, f, pder(K, f)), b = pdivmod(K, f, a)[0], c = pdivmod(K, pder(K, f), a)[0], dd = psub(K, c, pder(K, b)); int i = 1;
        while (pdeg(K, b) > 0) { RationalComplex[][] g = pgcd(K, b, dd); if (pdeg(K, g) > 0) out.add(new Object[]{g, i}); RationalComplex[][] b2 = pdivmod(K, b, g)[0]; c = pdivmod(K, dd, g)[0]; b = b2; dd = psub(K, c, pder(K, b)); i++; } return out; }
    /** Faddeev - LeVerrier characteristic polynomial det(x I - A) over K. */
    static RationalComplex[][] charPoly(Session94Field K, RationalComplex[][][] A) { int n = A.length; RationalComplex[][] c = new RationalComplex[n + 1][]; c[n] = K.one(); RationalComplex[][][] M = K.zeroM(n, n), I = K.idM(n);
        for (int k = 1; k <= n; k++) { M = K.addM(K.mulM(A, M), K.scaleM(I, c[n - k + 1])); c[n - k] = K.scale(K.trace(K.mulM(A, M)), Qi.of(Rational.of(-1, k))); } return c; }
    static RationalComplex[][][] peval(Session94Field K, RationalComplex[][] p, RationalComplex[][][] X) { int d = X.length; RationalComplex[][][] o = K.zeroM(d, d), I = K.idM(d); for (int i = p.length - 1; i >= 0; i--) o = K.addM(K.mulM(o, X), K.scaleM(I, p[i])); return o; }
    static RationalComplex[] pevalK(Session94Field K, RationalComplex[][] p, RationalComplex[] x) { RationalComplex[] o = K.zero(); for (int i = p.length - 1; i >= 0; i--) o = K.add(K.mul(o, x), p[i]); return o; }

    // ------------------------------------------------------------------------------------------------------------ K[s] / (s^2 - delta) pairs
    static RationalComplex[][][][] smul(Session94Field K, RationalComplex[][][][] a, RationalComplex[][][][] b, RationalComplex[] delta) {
        return new RationalComplex[][][][]{K.addM(K.mulM(a[0], b[0]), K.scaleM(K.mulM(a[1], b[1]), delta)), K.addM(K.mulM(a[0], b[1]), K.mulM(a[1], b[0]))}; }
    static boolean seq(Session94Field K, RationalComplex[][][][] a, RationalComplex[][][][] b) { return K.eqM(a[0], b[0]) && K.eqM(a[1], b[1]); }
    static RationalComplex[][][][] pair(Block b) { return new RationalComplex[][][][]{b.e0, b.e1}; }

    // ------------------------------------------------------------------------------------------------------------ main certificate
    static Cert certify(Session94Field K,List<RationalComplex[][][]> gens,RationalComplex[][][] G){return certify(K,gens,G,Collections.emptyList());}
    /** Optional existing spectral projectors are independently checked for membership, centrality, idempotence and h-self-adjointness before refinement. */
    static Cert certify(Session94Field K,List<RationalComplex[][][]> gens,RationalComplex[][][] G,List<RationalComplex[][][]> centralSeeds) { Cert c = new Cert(); c.K = K; c.gens = gens; int d = G.length; c.d = d; c.G = G; c.Gi = inv(K, G);
        // closure under products and the h-adjoint
        List<RationalComplex[][][]> all = new ArrayList<>(); for (RationalComplex[][][] g : gens) { all.add(g); all.add(star(K, g, G, c.Gi)); }
        Session94Kato.Ech E = new Session94Kato.Ech(K); RationalComplex[][][] I = K.idM(d); E.add(K.flat(I)); c.A.add(I);
        Session94Kato.Ech E0 = new Session94Kato.Ech(K); E0.add(K.flat(I)); List<RationalComplex[][][]> b0 = new ArrayList<>(); b0.add(I);
        for (int i = 0; i < b0.size(); i++) for (RationalComplex[][][] g : gens) { RationalComplex[][][] m = K.mulM(g, b0.get(i)); if (E0.add(K.flat(m))) b0.add(m); }
        c.dimA = E0.dim();
        for (int i = 0; i < c.A.size(); i++) for (RationalComplex[][][] g : all) { RationalComplex[][][] m = K.mulM(g, c.A.get(i)); if (E.add(K.flat(m))) c.A.add(m); }
        c.dimAstar = E.dim(); c.closedUnderStar = true; for (RationalComplex[][][] a : c.A) { Session94Kato.Ech t = new Session94Kato.Ech(K); for (RationalComplex[][] r : E.rows) t.add(r.clone()); if (t.add(K.flat(star(K, a, G, c.Gi)))) c.closedUnderStar = false; }
        // commutant of the generators and their adjoints
        c.comm = intertwinerBasis(K,all,all,d,d); c.dimC = c.comm.size();
        // centre = A cap A'
        int na = c.A.size(), nc = c.comm.size(); RationalComplex[][][] M = K.zeroM(d * d, na + nc); for (int j = 0; j < na; j++) { RationalComplex[][] f = K.flat(c.A.get(j)); for (int r = 0; r < d * d; r++) M[r][j] = f[r]; }
        for (int j = 0; j < nc; j++) { RationalComplex[][] f = K.flat(c.comm.get(j)); for (int r = 0; r < d * d; r++) M[r][na + j] = f[r]; }
        for (RationalComplex[][] v : K.kernel(M, na + nc)) { List<RationalComplex[]> co = new ArrayList<>(); for (int j = 0; j < na; j++) co.add(v[j]); c.Z.add(comb(K, c.A, co)); } c.dimZ = c.Z.size();
        c.centralSeedsReceived=centralSeeds.size();List<RationalComplex[][][]> refined=refineKnownCentralProjectors(c,all,centralSeeds);
        if(!centralSeeds.isEmpty()&&refined.size()==c.dimZ) {
            c.centralSplitMethod="VALIDATED_CENTRAL_PROJECTOR_REFINEMENT";c.z0=K.zeroM(d,d);int label=0;
            for(RationalComplex[][][] e:refined){Block b=new Block();b.e0=e;b.e1=K.zeroM(d,d);b.delta=K.zero();c.blocks.add(b);c.z0=K.addM(c.z0,K.scaleM(e,K.of(Qi.of(++label,0))));}
            return finishCertificate(c,all);
        }
        // self-adjoint generic central element and the factorisation of its characteristic polynomial
        RationalComplex[][] sqf = null; List<Object[]> fac = null;
        for (int tr = 1; tr <= 6; tr++) { RationalComplex[][][] z = K.zeroM(d, d); for (int j = 0; j < c.Z.size(); j++) { RationalComplex[][][] zj = c.Z.get(j), zs = star(K, zj, G, c.Gi);
                z = K.addM(z, K.scaleM(K.addM(zj, zs), K.of(Qi.of(1 + j * tr + (j * j) % (tr + 2), 0)))); z = K.addM(z, K.scaleM(K.subM(zj, zs), K.of(Qi.of(0, 2 + j + tr)))); }
            List<Object[]> f = yun(K, charPoly(K, z)); int deg = 0; for (Object[] x : f) deg += pdeg(K, (RationalComplex[][]) x[0]); c.zTries = tr; if (deg == c.dimZ) { c.z0 = z; fac = f; break; } }
        if (fac == null) { c.blocked = true; c.reason = "no generic self-adjoint central element found in 6 deterministic tries"; return c; }
        RationalComplex[][] mp = new RationalComplex[][]{K.one()}; for (Object[] x : fac) mp = pmul(K, mp, (RationalComplex[][]) x[0]);
        List<RationalComplex[][]> quads = new ArrayList<>(); RationalComplex[][][] lin = K.zeroM(d, d); List<RationalComplex[]> roots = new ArrayList<>();
        for (Object[] x : fac) { RationalComplex[][] f = (RationalComplex[][]) x[0]; int dg = pdeg(K, f);
            if (dg == 1) roots.add(K.neg(f[0]));
            else if (dg == 2) { RationalComplex[] th = K.mul(K.neg(f[1]), K.of(Qi.of(Rational.of(1, 2)))), dl = K.sub(K.mul(th, th), f[0]); RationalComplex[] sq = null;
                if (K.inQi(dl) && dl[0].imaginary.signum() == 0 && dl[0].real.signum() > 0) try { sq = K.sqrt(dl[0].real); } catch (RuntimeException ex) { sq = null; }
                if (sq != null) { roots.add(K.add(th, sq)); roots.add(K.sub(th, sq)); c.splitQuadratics++; } else quads.add(f); }
            else { c.blocked = true; c.reason = "square-free factor of degree " + dg + " (outside the quadratic profile)"; return c; } }
        for (RationalComplex[] l : roots) { RationalComplex[][] g = pdivmod(K, mp, new RationalComplex[][]{K.neg(l), K.one()})[0]; Block b = new Block(); b.e0 = K.scaleM(peval(K, g, c.z0), K.inv(pevalK(K, g, l))); b.e1 = K.zeroM(d, d); b.delta = K.zero(); c.blocks.add(b); lin = K.addM(lin, b.e0); }
        if (quads.size() > 1) { c.blocked = true; c.reason = quads.size() + " quadratic factors (profile: at most one)"; return c; }
        if (quads.size() == 1) { RationalComplex[][] f = quads.get(0); RationalComplex[] t = K.neg(f[1]), n = f[0]; RationalComplex[] half = K.of(Qi.of(Rational.of(1, 2))); RationalComplex[] th = K.mul(t, half);
            RationalComplex[] delta = K.sub(K.mul(th, th), n); RationalComplex[][][] Eq = K.subM(K.idM(d), lin); RationalComplex[][][] w = K.mulM(Eq, K.subM(c.z0, K.scaleM(K.idM(d), th)));
            for (boolean sg : new boolean[]{true, false}) { Block b = new Block(); b.quadratic = true; b.sign = sg; b.delta = delta; b.e0 = K.scaleM(Eq, half); b.e1 = K.scaleM(w, K.mul(K.inv(K.scale(delta, Qi.of(2, 0))), sg ? K.one() : K.neg(K.one()))); c.blocks.add(b); } }
        return finishCertificate(c,all);
    }
    private static Cert finishCertificate(Cert c,List<RationalComplex[][][]> all) {
        Session94Field K=c.K;int d=c.d;RationalComplex[][][] G=c.G;
        // The same certificate identities and matrix-unit checks apply to both splitting routes.
        c.idemOK = c.centralOK = c.orthoOK = c.selfAdjOK = true; RationalComplex[][][][] sum = {K.zeroM(d, d), K.zeroM(d, d)};
        for (int i = 0; i < c.blocks.size(); i++) { Block b = c.blocks.get(i); RationalComplex[] dl = b.delta; RationalComplex[][][][] e = pair(b); if (!seq(K, smul(K, e, e, dl), e)) c.idemOK = false;
            if (!K.eqM(star(K, b.e0, G, c.Gi), b.e0) || !K.eqM(star(K, b.e1, G, c.Gi), b.e1)) c.selfAdjOK = false;
            for (RationalComplex[][][] g : all) if (!commutes(K, g, b.e0) || !commutes(K, g, b.e1)) c.centralOK = false;
            for (int j = 0; j < c.blocks.size(); j++) if (j != i) { Block o = c.blocks.get(j); RationalComplex[] dd = b.quadratic ? b.delta : o.delta; RationalComplex[][][][] p = smul(K, e, pair(o), dd); if (!K.isZeroM(p[0]) || !K.isZeroM(p[1])) c.orthoOK = false; }
            sum[0] = K.addM(sum[0], b.e0); sum[1] = K.addM(sum[1], b.e1); }
        c.sumOK = K.eqM(sum[0], K.idM(d)) && K.isZeroM(sum[1]);
        // block sizes, multiplicities, matrix units
        for (Block b : c.blocks) { RationalComplex[] tr0 = K.trace(b.e0), tr1 = K.trace(b.e1); Session85Base.need(K.isZero(tr1) && K.inQi(tr0) && tr0[0].imaginary.signum() == 0 && tr0[0].real.denominator().intValue() == 1, "integral rank");
            b.rank = tr0[0].real.numerator().intValue();
            if (b.quadratic) { if (b.rank == 1) { b.n = 1; b.m = 1; b.dimAe = 1; b.unitsInProfile = true; b.unitsOK = true; } else { b.unitsInProfile = false; c.reason += "quadratic block of rank " + b.rank + " outside profile; "; } continue; }
            Session94Kato.Ech ae = new Session94Kato.Ech(K); for (RationalComplex[][][] a : c.A) ae.add(K.flat(K.mulM(a, b.e0))); b.dimAe = ae.dim(); int n = (int) Math.round(Math.sqrt(b.dimAe)); Session85Base.need(n * n == b.dimAe, "dim A e is a square");
            b.n = n; b.m = b.rank / n; Session85Base.need(b.m * n == b.rank, "rank = n m");
            if (n == 1) { b.unitsInProfile = true; b.unitsOK = true; continue; }
            if (b.m != 1) { b.unitsInProfile = false; c.reason += "block (n, m) = (" + n + ", " + b.m + ") outside the matrix-unit profile; "; continue; }
            b.unitsInProfile = true; b.unitsOK = matrixUnits(K, c, b, ae); }
        return c; }

    private static List<RationalComplex[][][]> refineKnownCentralProjectors(Cert c,List<RationalComplex[][][]> generators,List<RationalComplex[][][]> seeds) {
        Session94Field K=c.K;int d=c.d;List<RationalComplex[][][]> pieces=new ArrayList<>();pieces.add(K.idM(d));
        for(RationalComplex[][][] seed:seeds) {
            Session85Base.need(seed.length==d,"central seed shape");for(RationalComplex[][] row:seed)Session85Base.need(row.length==d,"central seed shape");
            if(K.isZeroM(seed)||!K.eqM(K.mulM(seed,seed),seed)||!K.eqM(star(K,seed,c.G,c.Gi),seed))continue;
            boolean central=true;for(RationalComplex[][][] g:generators)if(!commutes(K,seed,g)){central=false;break;}if(!central)continue;
            Session94Kato.Ech span=new Session94Kato.Ech(K);for(RationalComplex[][][] a:c.A)span.add(K.flat(a));if(span.add(K.flat(seed)))continue;
            c.centralSeedsAccepted++;List<RationalComplex[][][]> next=new ArrayList<>();
            for(RationalComplex[][][] p:pieces){RationalComplex[][][] left=K.mulM(p,seed),right=K.subM(p,left);if(!K.isZeroM(left))next.add(left);if(!K.isZeroM(right))next.add(right);}
            pieces=next;if(pieces.size()==c.dimZ)break;
        }return pieces;
    }

    /** Matrix units for a K-rational block with m = 1: h-orthogonal basis of range(e), e_ab = v_a v_b^dagger G / n_b. */
    static boolean matrixUnits(Session94Field K, Cert c, Block b, Session94Kato.Ech ae) { int d = c.d; RationalComplex[][][] e = b.e0; List<RationalComplex[][]> cols = new ArrayList<>();
        Session94Kato.Ech span = new Session94Kato.Ech(K); for (int j = 0; j < d; j++) { RationalComplex[][] v = new RationalComplex[d][]; for (int i = 0; i < d; i++) v[i] = e[i][j]; if (span.add(v.clone())) cols.add(v); }
        if (cols.size() != b.n) return false; List<RationalComplex[][]> V = new ArrayList<>(); List<RationalComplex[]> nn = new ArrayList<>();
        for (RationalComplex[][] w : cols) { RationalComplex[][] v = w.clone(); for (int k = 0; k < V.size(); k++) { RationalComplex[] f = K.mul(h(K, c.G, V.get(k), w), K.inv(nn.get(k))); for (int i = 0; i < d; i++) v[i] = K.sub(v[i], K.mul(f, V.get(k)[i])); } V.add(v); nn.add(h(K, c.G, v, v)); }
        int n = V.size(); RationalComplex[][][][][] u = new RationalComplex[n][n][][][]; for (int a = 0; a < n; a++) for (int bb = 0; bb < n; bb++) { RationalComplex[][][] X = K.zeroM(d, d); RationalComplex[][] gb = new RationalComplex[d][];
                for (int j = 0; j < d; j++) { RationalComplex[] s = K.zero(); for (int i = 0; i < d; i++) s = K.add(s, K.mul(K.conj(V.get(bb)[i]), c.G[i][j])); gb[j] = s; }
                RationalComplex[] in = K.inv(nn.get(bb)); for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) X[i][j] = K.mul(K.mul(V.get(a)[i], gb[j]), in); u[a][bb] = X; }
        boolean ok = true; RationalComplex[][][] s = K.zeroM(d, d);
        for (int a = 0; a < n; a++) { s = K.addM(s, u[a][a]); for (int bb = 0; bb < n; bb++) { Session94Kato.Ech t = new Session94Kato.Ech(K); for (RationalComplex[][] r : ae.rows) t.add(r.clone()); if (t.add(K.flat(u[a][bb]))) ok = false;
                if (!K.eqM(star(K, u[a][bb], c.G, c.Gi), K.scaleM(u[bb][a], K.mul(nn.get(a), K.inv(nn.get(bb)))))) ok = false;
                for (int cc = 0; cc < n; cc++) for (int dd = 0; dd < n; dd++) { RationalComplex[][][] p = K.mulM(u[a][bb], u[cc][dd]); if (!(bb == cc ? K.eqM(p, u[a][dd]) : K.isZeroM(p))) ok = false; } } }
        return ok && K.eqM(s, e); }
    static RationalComplex[] h(Session94Field K, RationalComplex[][][] G, RationalComplex[][] x, RationalComplex[][] y) { RationalComplex[] s = K.zero(); for (int i = 0; i < x.length; i++) for (int j = 0; j < y.length; j++) if (!K.isZero(G[i][j])) s = K.add(s, K.mul(K.mul(K.conj(x[i]), G[i][j]), y[j])); return s; }

    // ------------------------------------------------------------------------------------------------------------ Rule 128: invariant k-plane variety from certified (n_i, m_i)
    /** Components of the invariant k-plane variety: list of {dimension vector d..., variety dimension sum d_i (m_i - d_i)}. */
    static List<int[]> variety(List<int[]> types, int k) { List<int[]> out = new ArrayList<>(); rec(types, k, 0, new int[types.size()], out); return out; }
    private static void rec(List<int[]> t, int k, int i, int[] d, List<int[]> out) { if (i == t.size()) { int s = 0, dim = 0; for (int j = 0; j < t.size(); j++) { s += t.get(j)[0] * d[j]; dim += d[j] * (t.get(j)[1] - d[j]); } if (s == k) { int[] o = Arrays.copyOf(d, d.length + 1); o[d.length] = dim; out.add(o); } return; }
        for (int x = 0; x <= t.get(i)[1]; x++) { d[i] = x; rec(t, k, i + 1, d, out); } d[i] = 0; }
    /** [#components, max dimension, unique (1/0) per Rule 128]: unique iff exactly one admissible d and every d_i in {0, m_i}. */
    static int[] classify(List<int[]> types, int k) { List<int[]> v = variety(types, k); int mx = -1; for (int[] x : v) mx = Math.max(mx, x[x.length - 1]); boolean pt = v.size() == 1; if (pt) for (int j = 0; j < types.size(); j++) { int dj = v.get(0)[j]; if (dj != 0 && dj != types.get(j)[1]) pt = false; }
        return new int[]{v.size(), mx, pt ? 1 : 0}; }
}
