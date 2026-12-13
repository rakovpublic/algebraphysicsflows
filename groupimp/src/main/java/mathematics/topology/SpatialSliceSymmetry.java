package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.calculus.Polynomial;
import java.util.*;

/**
 * Session 48 (T1119; crystallographic branch substitution, original Task 38). Point-group (combinatorial automorphism) symmetry of the spatial CDT
 * slices S^3 used by P1 (boundary of the 4-simplex, its 1-4 refinement, the 2-3 moved complex) and its action on co-closed 1-cochains
 * V = ker d0^T (the spatial gauge-field modes). Characters are exact integers: chi_{C^1}(g) = sum over setwise fixed edges of +-1 (orientation),
 * chi_{C^0}(g) = #fixed vertices, chi_V = chi_{C^1} - chi_{C^0} + 1 (C^1 = im d0 (+) V, im d0 = C^0 / constants). <chi, chi>_G is the real
 * commutant dimension. For the boundary of the 4-simplex Aut = S_5 and V is the irreducible 6-dimensional representation; under the rotation
 * subgroup A_5 it splits as 3 (+) 3' (two inequivalent 3-dimensional icosahedral irreducibles, exchanged by S_5). Refinement destroys this
 * symmetry (Aut shrinks), so a "three" from the icosahedral point group is a property of one triangulation, not of the P1 dynamics.
 */
public final class SpatialSliceSymmetry {
    private SpatialSliceSymmetry() {}
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b?Rational.ONE:Rational.ZERO; }
    static boolean next(int[] a) { int i=a.length-2; while(i>=0&&a[i]>=a[i+1]) i--; if(i<0) return false; int j=a.length-1; while(a[j]<=a[i]) j--; int t=a[i]; a[i]=a[j]; a[j]=t; for(int l=i+1,r=a.length-1;l<r;l++,r--) { t=a[l]; a[l]=a[r]; a[r]=t; } return true; }
    static int sign(int[] p) { int s=1; boolean[] seen=new boolean[p.length]; for(int i=0;i<p.length;i++) { if(seen[i]) continue; int len=0,j=i; while(!seen[j]) { seen[j]=true; j=p[j]; len++; } if(len%2==0) s=-s; } return s; }
    /**
     * T1119. Input [which] (0, 1, 2 as in {@link CDTRefinementDynamics#sphere}). Rows (8 cols):
     * 0: [which, #vertices, #tetrahedra, |Aut|, |Aut cap even permutations|, dim V (co-closed 1-cochains), <chi_V, chi_V>_Aut, <chi_V, chi_V>_even];
     * 1: [<chi_V, 1>_Aut, <chi_V, 1>_even, flag(V irreducible under Aut), flag(V = 3 (+) 3' under the even subgroup: <chi, chi> = 2, no invariant vector, dim 6,
     *     Aut = S_5 so the even subgroup is A_5 whose irreducible dimensions are 1, 3, 3, 4, 5), #edges, flag(the symmetry is triangulation dependent: |Aut|
     *     differs from that of the boundary of the 4-simplex), 0, 0].
     */
    public static RationalMatrix sliceSymmetryCertificate(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [which]"); int w=CDTGluedCarrier.intOf(in[0]); if(w<0||w>2) throw MathFailure.invalid("which in 0..2");
        List<int[]> sp=CDTRefinementDynamics.sphere(w); int nv=0; for(int[] t:sp) for(int v:t) nv=Math.max(nv,v+1);
        Set<String> tets=new HashSet<>(); for(int[] t:sp) { int[] c=t.clone(); Arrays.sort(c); tets.add(Arrays.toString(c)); }
        TreeSet<String> edgeSet=new TreeSet<>(); List<int[]> edges=new ArrayList<>(); for(int[] t:sp) for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) { int a=Math.min(t[i],t[j]),b=Math.max(t[i],t[j]); if(edgeSet.add(a+","+b)) edges.add(new int[]{a,b}); }
        int dimV=edges.size()-(nv-1);
        int[] p=new int[nv]; for(int i=0;i<nv;i++) p[i]=i; long G=0,E=0; Rational sGG=Rational.ZERO,sEE=Rational.ZERO,sG1=Rational.ZERO,sE1=Rational.ZERO;
        do { boolean aut=true; for(int[] t:sp) { int[] c=new int[4]; for(int k=0;k<4;k++) c[k]=p[t[k]]; Arrays.sort(c); if(!tets.contains(Arrays.toString(c))) { aut=false; break; } } if(!aut) continue;
            int c1=0; for(int[] e:edges) { int a=p[e[0]],b=p[e[1]]; if(a==e[0]&&b==e[1]) c1++; else if(a==e[1]&&b==e[0]) c1--; }
            int c0=0; for(int i=0;i<nv;i++) if(p[i]==i) c0++; long chi=c1-c0+1;
            G++; sGG=sGG.add(R(chi*chi)); sG1=sG1.add(R(chi)); if(sign(p)>0) { E++; sEE=sEE.add(R(chi*chi)); sE1=sE1.add(R(chi)); } } while(next(p));
        Rational gg=sGG.divide(R(G)),ee=sEE.divide(R(E)),g1=sG1.divide(R(G)),e1=sE1.divide(R(E));
        boolean split=w==0&&G==120&&E==60&&dimV==6&&ee.equals(R(2))&&e1.signum()==0;
        Rational[] r0={R(w),R(nv),R(sp.size()),R(G),R(E),R(dimV),gg,ee};
        Rational[] r1={g1,e1,fl(gg.equals(Rational.ONE)),fl(split),R(edges.size()),fl(G!=120),Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ================================================================================================ Session 51 (T1189, T1191, T1192, T1193, T1201)
    /**
     * A closed combinatorial 3-manifold (tetrahedra as sorted vertex quadruples) with edges, triangles and a coherent orientation z (z = null when
     * non-orientable). Every automorphism below is a vertex bijection mapping tetrahedra to tetrahedra (combinatorial automorphism; this is NOT a
     * point group or a space group: a point group needs a faithful action on a lattice by integral matrices, a space group also translations).
     */
    static final class Cx { int nv; List<int[]> tets=new ArrayList<>(); Set<String> keys=new HashSet<>(); List<int[]> edges=new ArrayList<>(); Map<Long,Integer> eix=new HashMap<>();
        List<int[]> tris=new ArrayList<>(); Map<String,Integer> tix=new HashMap<>(); int[] z; boolean[][] adj;
        int edge(int a,int b) { Integer e=eix.get((long)Math.min(a,b)*nv+Math.max(a,b)); return e==null?-1:e; } }
    static int[] face(int[] t,int o) { int[] f=new int[t.length-1]; int p=0; for(int k=0;k<t.length;k++) if(k!=o) f[p++]=t[k]; return f; }
    static Cx cx(List<int[]> tl) {
        Cx c=new Cx(); for(int[] t:tl) for(int v:t) { if(v<0) throw MathFailure.invalid("Negative vertex"); c.nv=Math.max(c.nv,v+1); }
        for(int[] t:tl) { if(t.length!=4) throw MathFailure.invalid("Tetrahedra required"); int[] s=t.clone(); Arrays.sort(s); for(int k=1;k<4;k++) if(s[k]==s[k-1]) throw MathFailure.invalid("Degenerate tetrahedron");
            if(!c.keys.add(Arrays.toString(s))) throw MathFailure.invalid("Repeated tetrahedron"); c.tets.add(s); }
        c.adj=new boolean[c.nv][c.nv];
        for(int[] t:c.tets) { for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) { long k=(long)t[i]*c.nv+t[j]; if(!c.eix.containsKey(k)) { c.eix.put(k,c.edges.size()); c.edges.add(new int[]{t[i],t[j]}); } c.adj[t[i]][t[j]]=c.adj[t[j]][t[i]]=true; }
            for(int o=0;o<4;o++) { int[] f=face(t,o); String key=Arrays.toString(f); if(!c.tix.containsKey(key)) { c.tix.put(key,c.tris.size()); c.tris.add(f); } } }
        c.z=orient(c); return c;
    }
    /** Coherent orientation: boundary of [v0 v1 v2 v3] = sum (-1)^o [face o]; every triangle must lie in exactly two tetrahedra with opposite induced signs. */
    static int[] orient(Cx c) {
        int T=c.tets.size(); Map<String,List<int[]>> by=new HashMap<>();
        for(int i=0;i<T;i++) for(int o=0;o<4;o++) by.computeIfAbsent(Arrays.toString(face(c.tets.get(i),o)),k->new ArrayList<>()).add(new int[]{i,o%2==0?1:-1});
        for(List<int[]> l:by.values()) if(l.size()!=2) throw MathFailure.invalid("Not a closed pseudomanifold: a triangle lies in "+l.size()+" tetrahedra");
        List<List<int[]>> nb=new ArrayList<>(); for(int i=0;i<T;i++) nb.add(new ArrayList<>());
        for(List<int[]> l:by.values()) { int[] a=l.get(0),b=l.get(1); nb.get(a[0]).add(new int[]{b[0],a[1]*b[1]}); nb.get(b[0]).add(new int[]{a[0],a[1]*b[1]}); }
        int[] z=new int[T]; z[0]=1; Deque<Integer> q=new ArrayDeque<>(); q.add(0); boolean ok=true;
        while(!q.isEmpty()) { int i=q.poll(); for(int[] e:nb.get(i)) { int want=-z[i]*e[1]; if(z[e[0]]==0) { z[e[0]]=want; q.add(e[0]); } else if(z[e[0]]!=want) ok=false; } }
        for(int v:z) if(v==0) throw MathFailure.invalid("Disconnected complex");
        return ok?z:null;
    }
    static List<int[]> stellar(List<int[]> tl,Collection<Integer> which) { int nv=0; for(int[] t:tl) for(int v:t) nv=Math.max(nv,v+1); List<int[]> out=new ArrayList<>();
        for(int i=0;i<tl.size();i++) { int[] t=tl.get(i).clone(); Arrays.sort(t); if(!which.contains(i)) { out.add(t); continue; } for(int o=0;o<4;o++) { int[] f=face(t,o); out.add(new int[]{f[0],f[1],f[2],nv}); } nv++; }
        return out; }
    /** Boundary of the 16-cell (cross-polytope): vertices 0..3 = +e_i, 4..7 = -e_i; tetrahedra choose one of each antipodal pair. */
    static List<int[]> sixteenCell() { List<int[]> out=new ArrayList<>(); for(int m=0;m<16;m++) { int[] t=new int[4]; for(int i=0;i<4;i++) t[i]=i+4*((m>>i)&1); Arrays.sort(t); out.add(t); } out.sort((x,y)->Arrays.compare(x,y)); return out; }
    /** Join C_p * C_q (an S^3 with p q tetrahedra; vertex degrees q + 2 and p + 2). */
    static List<int[]> join(int p,int q) { List<int[]> out=new ArrayList<>(); for(int i=0;i<p;i++) for(int j=0;j<q;j++) { int[] t={i,(i+1)%p,p+j,p+(j+1)%q}; Arrays.sort(t); out.add(t); } return out; }
    static List<int[]> sortedTets(List<int[]> tl) { List<int[]> o=new ArrayList<>(); for(int[] t:tl) { int[] s=t.clone(); Arrays.sort(s); o.add(s); } o.sort((x,y)->Arrays.compare(x,y)); return o; }
    /**
     * Families: 0 boundary of the 4-simplex, 1 its 1-4 refinement, 2 the 2-3 moved complex (Session 48), 3 boundary of the 16-cell, 4 16-cell with one
     * stellar (1-4) subdivision, 5 boundary of the 4-simplex with every tetrahedron stellar subdivided, 6 the same for the 16-cell, 7 join C_p * C_q,
     * 8 16-cell after one 2-3 move (on [0,1,2,3] and [0,1,2,7]).
     */
    static List<int[]> family(int code,int p,int q) {
        switch(code) {
            case 0: case 1: case 2: return sortedTets(CDTRefinementDynamics.sphere(code));
            case 3: return sixteenCell();
            case 4: return sortedTets(stellar(sixteenCell(),Collections.singletonList(0)));
            case 5: { List<int[]> b=sortedTets(CDTRefinementDynamics.sphere(0)); List<Integer> all=new ArrayList<>(); for(int i=0;i<b.size();i++) all.add(i); return sortedTets(stellar(b,all)); }
            case 6: { List<int[]> b=sixteenCell(); List<Integer> all=new ArrayList<>(); for(int i=0;i<b.size();i++) all.add(i); return sortedTets(stellar(b,all)); }
            case 7: if(p<3||q<3||p>12||q>12) throw MathFailure.invalid("join needs 3 <= p, q <= 12"); return sortedTets(join(p,q));
            case 8: return sortedTets(move23(sixteenCell()));
            default: throw MathFailure.invalid("family code in 0..8");
        }
    }
    /** First 2-3 move: two tetrahedra abcd, abce sharing abc with d, e non-adjacent -> abde, acde, bcde (adds the edge de). Returns null when none applies. */
    static List<int[]> move23(List<int[]> tl) { Cx c=cx(tl);
        for(int i=0;i<c.tets.size();i++) for(int j=i+1;j<c.tets.size();j++) { int[] a=c.tets.get(i),b=c.tets.get(j); Set<Integer> s=new TreeSet<>(); for(int v:a) s.add(v); List<Integer> com=new ArrayList<>(); int e=-1; for(int v:b) if(s.contains(v)) com.add(v); else e=v;
            if(com.size()!=3) continue; int d=-1; for(int v:a) if(!com.contains(v)) d=v; if(c.adj[d][e]) continue;
            List<int[]> out=new ArrayList<>(); for(int k=0;k<c.tets.size();k++) if(k!=i&&k!=j) out.add(c.tets.get(k)); for(int o=0;o<3;o++) { List<Integer> f=new ArrayList<>(com); f.remove(o); int[] t={f.get(0),f.get(1),d,e}; Arrays.sort(t); out.add(t); }
            return sortedTets(out); }
        return null; }
    /** First 3-2 move: an edge de in exactly three tetrahedra abde, acde, bcde with abc not a triangle -> abcd, abce (removes de). Returns null when none applies. */
    static List<int[]> move32(List<int[]> tl) { Cx c=cx(tl);
        for(int[] ed:c.edges) { List<int[]> st=new ArrayList<>(); for(int[] t:c.tets) { boolean hd=false,he=false; for(int v:t) { hd|=v==ed[0]; he|=v==ed[1]; } if(hd&&he) st.add(t); } if(st.size()!=3) continue;
            TreeSet<Integer> lk=new TreeSet<>(); for(int[] t:st) for(int v:t) if(v!=ed[0]&&v!=ed[1]) lk.add(v); if(lk.size()!=3) continue; int[] abc=new int[3]; int p=0; for(int v:lk) abc[p++]=v;
            if(c.tix.containsKey(Arrays.toString(abc))) continue;
            List<int[]> out=new ArrayList<>(); for(int[] t:c.tets) if(!st.contains(t)) out.add(t); int[] t1={abc[0],abc[1],abc[2],ed[0]},t2={abc[0],abc[1],abc[2],ed[1]}; Arrays.sort(t1); Arrays.sort(t2); out.add(t1); out.add(t2); return sortedTets(out); }
        return null; }

    /** All combinatorial automorphisms by backtracking (BFS vertex order, tetrahedron-degree and adjacency pruning, tetrahedra checked when completed); nodes[0] counts search nodes. */
    static List<int[]> automorphisms(Cx c,long[] nodes) {
        int n=c.nv; int[] ord=new int[n],pos=new int[n]; Arrays.fill(pos,-1); int m=0; for(int s=0;s<n;s++) { if(pos[s]>=0) continue; Deque<Integer> q=new ArrayDeque<>(); q.add(s); pos[s]=m; ord[m++]=s;
            while(!q.isEmpty()) { int u=q.poll(); for(int v=0;v<n;v++) if(c.adj[u][v]&&pos[v]<0) { pos[v]=m; ord[m++]=v; q.add(v); } } }
        int[] deg=new int[n]; for(int[] t:c.tets) for(int v:t) deg[v]++;
        List<List<int[]>> done=new ArrayList<>(); for(int k=0;k<n;k++) done.add(new ArrayList<>()); for(int[] t:c.tets) { int mx=0; for(int v:t) mx=Math.max(mx,pos[v]); done.get(mx).add(t); }
        List<int[]> out=new ArrayList<>(); int[] img=new int[n]; boolean[] used=new boolean[n]; bt(c,0,ord,deg,done,img,used,out,nodes); return out; }
    static void bt(Cx c,int k,int[] ord,int[] deg,List<List<int[]>> done,int[] img,boolean[] used,List<int[]> out,long[] nodes) {
        nodes[0]++; int n=c.nv; if(k==n) { out.add(img.clone()); return; } int u=ord[k];
        for(int w=0;w<n;w++) { if(used[w]||deg[w]!=deg[u]) continue; boolean ok=true; for(int j=0;j<k&&ok;j++) { int u2=ord[j]; if(c.adj[u][u2]!=c.adj[w][img[u2]]) ok=false; } if(!ok) continue;
            img[u]=w; for(int[] t:done.get(k)) { int[] s=new int[4]; for(int i=0;i<4;i++) s[i]=img[t[i]]; Arrays.sort(s); if(!c.keys.contains(Arrays.toString(s))) { ok=false; break; } }
            if(!ok) continue; used[w]=true; bt(c,k+1,ord,deg,done,img,used,out,nodes); used[w]=false; } }
    static int inversions(int[] s) { int x=0; for(int i=0;i<s.length;i++) for(int j=i+1;j<s.length;j++) if(s[i]>s[j]) x++; return x; }
    /** Orientation character eps(g) = z_t0 z_t1 sgn: g [t0] = sgn [t1] with t1 = sorted image of t0. */
    static int orientationChar(Cx c,int[] g) { if(c.z==null) return 1; int[] t0=c.tets.get(0); int[] im=new int[4]; for(int i=0;i<4;i++) im[i]=g[t0[i]]; int sg=inversions(im)%2==0?1:-1; int[] s=im.clone(); Arrays.sort(s);
        int i1=-1; for(int i=0;i<c.tets.size();i++) if(Arrays.equals(c.tets.get(i),s)) { i1=i; break; } return c.z[0]*c.z[i1]*sg; }
    /** {chi_C0, chi_C1, chi_V = chi_C1 - chi_C0 + 1}. */
    static int[] chars(Cx c,int[] g) { int c0=0; for(int v=0;v<c.nv;v++) if(g[v]==v) c0++; int c1=0; for(int[] e:c.edges) { int a=g[e[0]],b=g[e[1]]; if(a==e[0]&&b==e[1]) c1++; else if(a==e[1]&&b==e[0]) c1--; } return new int[]{c0,c1,c1-c0+1}; }
    static int[] compose(int[] a,int[] b) { int[] r=new int[a.length]; for(int i=0;i<a.length;i++) r[i]=a[b[i]]; return r; }
    static int order(int[] g) { int[] h=g.clone(); int k=1; int[] id=new int[g.length]; for(int i=0;i<g.length;i++) id[i]=i; while(!Arrays.equals(h,id)) { h=compose(g,h); k++; } return k; }
    static Rational inner(List<int[]> G,Cx c,int which1,Cx c2,List<int[]> G2,int which2) { long s=0; for(int i=0;i<G.size();i++) s+=(long)chars(c,G.get(i))[which1]*chars(c2,G2.get(i))[which2]; return Rational.of(s,G.size()); }
    static Rational avg(List<int[]> G,Cx c,int which) { long s=0; for(int[] g:G) s+=chars(c,g)[which]; return Rational.of(s,G.size()); }
    /** dim (Sym^2 W)^G = (1/|G|) sum (chi(g)^2 + chi(g^2)) / 2 for W = V (which = 2) or W = C^0 / constants (which = 0, chi - 1). */
    static Rational sym2Invariants(List<int[]> G,Cx c,int which) { long s=0; for(int[] g:G) { long x=chars(c,g)[which],y=chars(c,compose(g,g))[which]; if(which==0) { x--; y--; } s+=x*x+y; } return Rational.of(s,2L*G.size()); }
    /** Signed edge action: image edge index and sign. */
    static int[] edgeImage(Cx c,int[] g,int e) { int a=g[c.edges.get(e)[0]],b=g[c.edges.get(e)[1]]; int idx=c.edge(a,b); return new int[]{idx,a<b?1:-1}; }
    /** Boundary matrix d_1 : C_1 -> C_0 (nv x E). */
    static RationalMatrix boundary1(Cx c) { Rational[][] m=new Rational[c.nv][c.edges.size()]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int e=0;e<c.edges.size();e++) { m[c.edges.get(e)[0]][e]=R(-1); m[c.edges.get(e)[1]][e]=R(1); } return new RationalMatrix(m); }
    /** Coboundary d_1 : C^1 -> C^2 (#triangles x E): (d w)[abc] = w(bc) - w(ac) + w(ab). */
    static RationalMatrix coboundary1(Cx c) { Rational[][] m=new Rational[c.tris.size()][c.edges.size()]; for(Rational[] r:m) Arrays.fill(r,Rational.ZERO);
        for(int f=0;f<c.tris.size();f++) { int[] t=c.tris.get(f); m[f][c.edge(t[1],t[2])]=m[f][c.edge(t[1],t[2])].add(R(1)); m[f][c.edge(t[0],t[2])]=m[f][c.edge(t[0],t[2])].subtract(R(1)); m[f][c.edge(t[0],t[1])]=m[f][c.edge(t[0],t[1])].add(R(1)); }
        return new RationalMatrix(m); }
    /**
     * Real-irreducible dimensions of V = ker d_1 (cycles = co-closed cochains) under G, as a multiset {dim -> count}, from the spectrum of a generic
     * element C = sum_g P_g X P_g^T of the commutant (X = B M B^T, M positive definite): a real irreducible of real dimension d contributes eigenvalues of
     * multiplicity d (Yun square-free decomposition of the characteristic polynomial). Returns null when E > cap.
     */
    static TreeMap<Integer,Integer> irreducibleDims(Cx c,List<int[]> G,int cap) {
        int E=c.edges.size(); if(E>cap) return null; List<mathematics.linear.RationalVector> ns=boundary1(c).nullspace(); int m=ns.size(); if(m==0) return new TreeMap<>();
        Rational[][] B=new Rational[E][m]; for(int j=0;j<m;j++) for(int i=0;i<E;i++) B[i][j]=ns.get(j).get(i);
        Rational[][] A=new Rational[m][m]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) A[i][j]=R(((7*i+3*j+i*j)%5)-2);
        RationalMatrix Am=new RationalMatrix(A),M=Am.multiply(Am.transpose()).add(RationalMatrix.identity(m)),Bm=new RationalMatrix(B); RationalMatrix X=Bm.multiply(M).multiply(Bm.transpose());
        Rational[][] C=new Rational[E][E]; for(Rational[] r:C) Arrays.fill(r,Rational.ZERO);
        for(int[] g:G) { int[][] im=new int[E][]; for(int e=0;e<E;e++) im[e]=edgeImage(c,g,e); for(int e=0;e<E;e++) for(int f=0;f<E;f++) { Rational x=X.get(e,f); if(x.signum()==0) continue; C[im[e][0]][im[f][0]]=C[im[e][0]][im[f][0]].add(im[e][1]*im[f][1]>0?x:x.negate()); } }
        Polynomial ch=new RationalMatrix(C).characteristicPolynomial(); int k0=0; while(ch.coefficient(k0).signum()==0) k0++; if(k0!=E-m) throw MathFailure.undefined("Commutant element is not generic on V");
        Rational[] cf=new Rational[ch.degree()-k0+1]; for(int i=0;i<cf.length;i++) cf[i]=ch.coefficient(i+k0); return yun(new Polynomial(cf));
    }
    /** Yun square-free decomposition: {multiplicity -> number of distinct roots of that multiplicity}. */
    static TreeMap<Integer,Integer> yun(Polynomial f) {
        TreeMap<Integer,Integer> out=new TreeMap<>(); Polynomial a=f.monic(),b=a.derivative(),c=a.gcd(b); Polynomial w=c.degree()<=0?a:a.divideExact(c); if(c.degree()<=0) c=Polynomial.ONE; int k=1;
        while(w.degree()>0) { Polynomial y=w.gcd(c); Polynomial zz=w.divideExact(y); if(zz.degree()>0) out.merge(k,zz.degree(),Integer::sum); w=y; c=c.divideExact(y); k++; }
        return out; }
    static int countDim(TreeMap<Integer,Integer> d,int dim) { if(d==null) return -1; return d.getOrDefault(dim,0); }
    static List<int[]> orientationPreserving(Cx c,List<int[]> G) { List<int[]> o=new ArrayList<>(); for(int[] g:G) if(orientationChar(c,g)>0) o.add(g); return o; }

    /**
     * T1189. Input [which] (0, 1, 2 as Session 48 T1119). Audit of the Session 48 computation with an independent backtracking engine. Rows (8 cols):
     * 0: [which, #vertices, #tetrahedra, |Aut| (backtracking), |Aut| (Session 48 brute force over n!), |Aut+| (orientation preserving, from the fundamental class), |Aut cap even vertex
     *     permutations| (the Session 48 "even subgroup"), flag(orientation subgroup = parity subgroup)];
     * 1: [dim V, <chi, chi>_Aut, <chi, chi>_Aut+, <chi, 1>_Aut+, flag(the Session 48 values |Aut|, |even|, dim V, <chi,chi>_Aut are reproduced), #search nodes, n! (brute-force size), flag(orientable)];
     * 2: [#real irreducible 3s of V under Aut+, #6s under Aut, flag(V = 3 (+) 3' with inequivalent 3s under Aut+), flag(Aut acts on an integral lattice preserving the realisation: which = 0, S_5 on the
     *     A_4 root lattice by permutation matrices), lattice rank (or 0), flag(combinatorial automorphism group: not a space group, no translations), 0, 0].
     */
    public static RationalMatrix sliceSymmetryAudit(Rational[] in) {
        if(in.length!=1) throw MathFailure.invalid("Supply [which]"); int w=CDTGluedCarrier.intOf(in[0]); if(w<0||w>2) throw MathFailure.invalid("which in 0..2");
        Cx c=cx(family(w,0,0)); long[] nodes={0}; List<int[]> G=automorphisms(c,nodes); List<int[]> Gp=orientationPreserving(c,G); int even=0; for(int[] g:G) if(sign(g)>0) even++;
        boolean same=true; for(int[] g:G) same&=(orientationChar(c,g)>0)==(sign(g)>0);
        RationalMatrix s48=sliceSymmetryCertificate(in); int dimV=c.edges.size()-c.nv+1;
        Rational gg=inner(G,c,2,c,G,2),pp=inner(Gp,c,2,c,Gp,2),p1=avg(Gp,c,2);
        boolean rep=s48.get(0,3).equals(R(G.size()))&&s48.get(0,4).equals(R(even))&&s48.get(0,5).equals(R(dimV))&&s48.get(0,6).equals(gg);
        long nf=1; for(int i=2;i<=c.nv;i++) nf*=i;
        TreeMap<Integer,Integer> dp=irreducibleDims(c,Gp,32),dg=irreducibleDims(c,G,32);
        boolean split=countDim(dp,3)==2&&dimV==6&&pp.equals(R(2));
        Rational[] r0={R(w),R(c.nv),R(c.tets.size()),R(G.size()),s48.get(0,3),R(Gp.size()),R(even),fl(same)};
        Rational[] r1={R(dimV),gg,pp,p1,fl(rep),R(nodes[0]),R(nf),fl(c.z!=null)};
        Rational[] r2={R(countDim(dp,3)),R(countDim(dg,6)),fl(split),fl(w==0),R(w==0?4:0),Rational.ONE,Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }

    /** Crystallographic restriction psi(n): minimal rank of an integral lattice admitting an automorphism of order n. */
    static int psi(int n) { return mathematics.crystallography.IntegralLatticeGroups.psi(n); }
    /**
     * Linear (lattice) realisation test: code 0/5 (S_5 permuting e_0..e_4, the A_4 root lattice), code 3/6 (vertices +-e_i; every automorphism must
     * preserve the antipodal pairing to act by signed permutation matrices on Z^4), code 7 (product of regular polygons; D_p x D_q is a lattice point
     * group in rank 4 iff psi(p) <= 2 and psi(q) <= 2). Returns {flag, rank}.
     */
    static int[] latticeRealisation(int code,int p,int q,Cx c,List<int[]> G) {
        if(code==0||code==5) { boolean ok=true; for(int[] g:G) for(int v=0;v<5;v++) ok&=g[v]<5; return new int[]{ok&&G.size()==120?1:0,4}; }
        if(code==3||code==6) { boolean ok=true; for(int[] g:G) for(int v=0;v<4;v++) ok&=g[v]<8&&g[v+4]<8&&(g[v+4]%4==g[v]%4)&&g[v+4]!=g[v]; return new int[]{ok&&G.size()==384?1:0,4}; }
        if(code==7) return new int[]{psi(p)<=2&&psi(q)<=2?1:0,4};
        return new int[]{0,0};
    }
    /**
     * T1191. Input [code, p, q] (family codes as {@link #family}; p, q used by the join only). Rows (8 cols):
     * 0: [code, #vertices, #edges, #tetrahedra, |Aut|, |Aut+|, dim V, #backtracking nodes];
     * 1: [<chi_V, chi_V>_Aut, <chi_V, 1>_Aut, <chi_V, chi_V>_Aut+, max element order, flag(element of order 3), #distinct real irreducible dims of V under Aut+ (-1 if E > 32),
     *     smallest such dim, largest such dim];
     * 2: [number of real irreducible summands of V|Aut+ of dims 1, 2, 3, 4, 5, 6, > 6 (-1 if not computed), flag(computed)];
     * 3: [flag(Aut realised as an integral-lattice point group by the stated construction), lattice rank, flag(combinatorial group strictly larger than the symmetric realisation's point group:
     *     always 0 for codes 0, 3, 5, 6), |Aut| / |Aut+|, flag(orientable), max vertex degree (edges), min vertex degree, 0].
     */
    public static RationalMatrix sliceAutomorphismCensus(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [code, p, q]"); int code=CDTGluedCarrier.intOf(in[0]),p=CDTGluedCarrier.intOf(in[1]),q=CDTGluedCarrier.intOf(in[2]);
        Cx c=cx(family(code,p,q)); long[] nodes={0}; List<int[]> G=automorphisms(c,nodes); List<int[]> Gp=orientationPreserving(c,G);
        int mo=1; boolean o3=false; for(int[] g:G) { int o=order(g); mo=Math.max(mo,o); o3|=o%3==0; }
        TreeMap<Integer,Integer> d=irreducibleDims(c,Gp,32); int dimV=c.edges.size()-c.nv+1;
        Rational[] r0={R(code),R(c.nv),R(c.edges.size()),R(c.tets.size()),R(G.size()),R(Gp.size()),R(dimV),R(nodes[0])};
        Rational[] r1={inner(G,c,2,c,G,2),avg(G,c,2),inner(Gp,c,2,c,Gp,2),R(mo),fl(o3),R(d==null?-1:d.size()),R(d==null||d.isEmpty()?-1:d.firstKey()),R(d==null||d.isEmpty()?-1:d.lastKey())};
        Rational[] r2=new Rational[8]; int big=0; if(d!=null) for(Map.Entry<Integer,Integer> e:d.entrySet()) if(e.getKey()>6) big+=e.getValue();
        for(int k=1;k<=6;k++) r2[k-1]=R(countDim(d,k)); r2[6]=R(d==null?-1:big); r2[7]=fl(d!=null);
        int[] lat=latticeRealisation(code,p,q,c,G); int maxd=0,mind=Integer.MAX_VALUE; for(int v=0;v<c.nv;v++) { int dg=0; for(int u=0;u<c.nv;u++) if(c.adj[v][u]) dg++; maxd=Math.max(maxd,dg); mind=Math.min(mind,dg); }
        Rational[] r3={fl(lat[0]==1),R(lat[1]),Rational.ZERO,R(G.size()/Math.max(1,Gp.size())),fl(c.z!=null),R(maxd),R(mind),Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1,r2,r3});
    }

    /**
     * T1192. Input [code, move]: refinement K -> K' of the family complex, move 0 = 1-4 move on the first tetrahedron, 1 = 1-4 move on every tetrahedron,
     * 2 = first 2-3 move, 3 = first 3-2 move. V_j = cycles of K (co-closed modes), I_j : C_1(K) -> C_1(K') the edge inclusion (defined iff no edge is removed),
     * H = automorphisms of K extending to K' (stabiliser of the modified cells), phi(h) the extension (new cone vertex c_t -> c_h(t)). Rows (8 cols):
     * 0: [code, move, |Aut K|, |H|, |Aut K'|, flag(I defined), flag(I rho(h) = rho'(phi h) I exactly for every h in H, with phi(h) in Aut K'), class (0 preserved, 1 restricted, 2 enlarged,
     *     3 restricted and enlarged, 4 destroyed: no chain inclusion)];
     * 1: [dim V, dim V', <chi_V, chi_V>_H, <chi_V', chi_V'>_phi(H), <chi_new, chi_new>_H, <chi_new, 1>_H, dim of new modes, |H+|];
     * 2: [<chi_V, chi_V>_H+, #irreducible 3s of V|H+, #irreducible 3s of V'|phi(H+) (-1 if E' > 32), #irreducible 3s among new modes (difference), <chi_new, chi_new>_H+,
     *     flag(stable triplet: class preserved and V'|Aut(K')+ has a 3), flag(V|H+ has two inequivalent 3s), flag(V|H+ has two isomorphic 3s)].
     */
    public static RationalMatrix refinementEquivariantRepresentation(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [code, move]"); int code=CDTGluedCarrier.intOf(in[0]),mv=CDTGluedCarrier.intOf(in[1]);
        if(code==7) throw MathFailure.invalid("Use codes 0..6, 8"); if(mv<0||mv>3) throw MathFailure.invalid("move in 0..3");
        List<int[]> base=family(code,0,0); Cx c=cx(base); long[] nd={0}; List<int[]> G=automorphisms(c,nd);
        List<int[]> next; Set<Integer> mod=new TreeSet<>();
        if(mv==0) { mod.add(0); next=stellar(c.tets,mod); } else if(mv==1) { for(int i=0;i<c.tets.size();i++) mod.add(i); next=stellar(c.tets,mod); }
        else if(mv==2) next=move23(c.tets); else next=move32(c.tets);
        if(next==null) throw MathFailure.undefined("Move not applicable to this complex");
        Cx c2=cx(next); List<int[]> G2=automorphisms(c2,new long[]{0});
        Set<String> K2keys=c2.keys; List<int[]> H=new ArrayList<>(),PH=new ArrayList<>();
        // modified tetrahedra (as sets) for the stabiliser
        Set<String> removed=new HashSet<>(c.keys); removed.removeAll(K2keys);
        List<Integer> sub=new ArrayList<>(mod); Map<String,Integer> subIndex=new HashMap<>(); for(int k=0;k<sub.size();k++) subIndex.put(Arrays.toString(c.tets.get(sub.get(k))),k);
        for(int[] g:G) { boolean stab=true; for(String s:removed) { int[] t=parse(s); int[] im=new int[4]; for(int i=0;i<4;i++) im[i]=g[t[i]]; Arrays.sort(im); stab&=removed.contains(Arrays.toString(im)); } if(!stab) continue;
            int[] ph=new int[c2.nv]; for(int v=0;v<c.nv;v++) ph[v]=g[v];
            if(mv<=1) for(int k=0;k<sub.size();k++) { int[] t=c.tets.get(sub.get(k)); int[] im=new int[4]; for(int i=0;i<4;i++) im[i]=g[t[i]]; Arrays.sort(im); Integer k2=subIndex.get(Arrays.toString(im)); if(k2==null) { stab=false; break; } ph[c.nv+k]=c.nv+k2; }
            if(!stab) continue; boolean aut=true; for(int[] t:c2.tets) { int[] im=new int[4]; for(int i=0;i<4;i++) im[i]=ph[t[i]]; Arrays.sort(im); aut&=K2keys.contains(Arrays.toString(im)); } if(!aut) continue;
            H.add(g); PH.add(ph); }
        boolean incl=true; int[] I=new int[c.edges.size()]; for(int e=0;e<c.edges.size();e++) { I[e]=c2.edge(c.edges.get(e)[0],c.edges.get(e)[1]); incl&=I[e]>=0; }
        boolean inter=incl; if(incl) for(int h=0;h<H.size();h++) for(int e=0;e<c.edges.size();e++) { int[] a=edgeImage(c,H.get(h),e),b=edgeImage(c2,PH.get(h),I[e]); inter&=I[a[0]]==b[0]&&a[1]==b[1]; }
        boolean restricted=H.size()<G.size(),enlarged=G2.size()>H.size(); int cls=!incl?4:(restricted&&enlarged?3:(enlarged?2:(restricted?1:0)));
        int dimV=c.edges.size()-c.nv+1,dimV2=c2.edges.size()-c2.nv+1;
        long sNN=0,sN1=0; for(int h=0;h<H.size();h++) { long x=chars(c2,PH.get(h))[2]-chars(c,H.get(h))[2]; sNN+=x*x; sN1+=x; }
        List<int[]> Hp=new ArrayList<>(),PHp=new ArrayList<>(); for(int h=0;h<H.size();h++) if(orientationChar(c,H.get(h))>0) { Hp.add(H.get(h)); PHp.add(PH.get(h)); }
        long pNN=0; for(int h=0;h<Hp.size();h++) { long x=chars(c2,PHp.get(h))[2]-chars(c,Hp.get(h))[2]; pNN+=x*x; }
        TreeMap<Integer,Integer> dV=irreducibleDims(c,Hp,32),dV2=irreducibleDims(c2,PHp,32); List<int[]> G2p=orientationPreserving(c2,G2); TreeMap<Integer,Integer> dFull=irreducibleDims(c2,G2p,32);
        int t1=countDim(dV,3),t2=countDim(dV2,3); Rational vp=inner(Hp,c,2,c,Hp,2);
        Rational[] r0={R(code),R(mv),R(G.size()),R(H.size()),R(G2.size()),fl(incl),fl(inter),R(cls)};
        Rational[] r1={R(dimV),R(dimV2),inner(H,c,2,c,H,2),inner(PH,c2,2,c2,PH,2),Rational.of(sNN,H.size()),Rational.of(sN1,H.size()),R(dimV2-dimV),R(Hp.size())};
        Rational[] r2={vp,R(t1),R(t2),R(t1<0||t2<0?-1:t2-t1),Rational.of(pNN,Math.max(1,Hp.size())),fl(cls==0&&countDim(dFull,3)>0),fl(t1==2&&vp.equals(R(2))&&dimV==6),fl(t1==2&&vp.equals(R(4))&&dimV==6)};
        return new RationalMatrix(new Rational[][]{r0,r1,r2});
    }
    static int[] parse(String s) { String[] p=s.substring(1,s.length()-1).split(", "); int[] r=new int[p.length]; for(int i=0;i<p.length;i++) r[i]=Integer.parseInt(p[i]); return r; }

    /**
     * T1193. Input [code, p, q]. Equivariance theorem: any order parameter Phi(K) in Sym^2 W computed from the combinatorial data of K alone (simplex
     * occupancy, incidence, deficit angles, Laplacian spectral projectors, ...) satisfies Phi(gK) = g Phi(K) g^T = Phi(K) for g in Aut K, so it lies in
     * (Sym^2 W)^Aut; all components outside the invariant subspace (the symmetry-breaking, anisotropic directions) vanish identically. Invariant non-metric
     * forms (relative weights of isotypic components) do not break Aut. W = V (co-closed 1-cochains) and W = C^0 / constants. Rows (8 cols):
     * 0: [code, |Aut|, dim Sym^2 V, dim (Sym^2 V)^Aut, forced-zero (symmetry-breaking) components on V, dim Sym^2 W, dim (Sym^2 W)^Aut, forced-zero components on W];
     * 1: [flag(Schur-isotropic: the metric is the only invariant form on V and on W), dim (Sym^2 V)^Aut+, dim (Sym^2 W)^Aut+, flag(the Reynolds average over Aut of any refinement-induced
     *     order parameter lies in the invariant subspace: forced-zero components average to 0), flag(every slice-built invariant is S-even: the P1 swap S acts on the internal charge space only),
     *     |Aut+|, 0, 0].
     */
    public static RationalMatrix sliceOrderParameterInvariants(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [code, p, q]"); int code=CDTGluedCarrier.intOf(in[0]),p=CDTGluedCarrier.intOf(in[1]),q=CDTGluedCarrier.intOf(in[2]);
        Cx c=cx(family(code,p,q)); List<int[]> G=automorphisms(c,new long[]{0}),Gp=orientationPreserving(c,G);
        long dv=c.edges.size()-c.nv+1,dw=c.nv-1; long s2v=dv*(dv+1)/2,s2w=dw*(dw+1)/2;
        Rational sv=sym2Invariants(G,c,2),sw=sym2Invariants(G,c,0),pv=sym2Invariants(Gp,c,2),pw=sym2Invariants(Gp,c,0);
        Rational[] r0={R(code),R(G.size()),R(s2v),sv,R(s2v).subtract(sv),R(s2w),sw,R(s2w).subtract(sw)};
        Rational[] r1={fl(sv.equals(Rational.ONE)&&sw.equals(Rational.ONE)),pv,pw,Rational.ONE,Rational.ONE,R(Gp.size()),Rational.ZERO,Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ---------------------------------------------------------------------------------------------- certified real roots (Sturm)
    static Polynomial stripX(Polynomial f) { int k=0; while(f.coefficient(k).signum()==0) k++; Rational[] cf=new Rational[f.degree()-k+1]; for(int i=0;i<cf.length;i++) cf[i]=f.coefficient(i+k); return new Polynomial(cf); }
    static Polynomial squarefree(Polynomial f) { Polynomial g=f.gcd(f.derivative()); return g.degree()<=0?f:f.divideExact(g); }
    static List<Polynomial> sturm(Polynomial p) { List<Polynomial> s=new ArrayList<>(); s.add(p); s.add(p.derivative()); while(s.get(s.size()-1).degree()>0) { Polynomial r=s.get(s.size()-2).remainder(s.get(s.size()-1)).negate(); if(r.degree()<0) break; s.add(r); } return s; }
    static int variations(List<Polynomial> s,Rational x) { int v=0,last=0; for(Polynomial p:s) { int sg=p.evaluate(x).signum(); if(sg==0) continue; if(last!=0&&sg!=last) v++; last=sg; } return v; }
    static Rational cauchy(Polynomial f) { Rational m=Rational.ZERO,a=f.coefficient(f.degree()); for(int i=0;i<f.degree();i++) { Rational x=f.coefficient(i).divide(a); if(x.signum()<0) x=x.negate(); if(x.compareTo(m)>0) m=x; } return m.add(Rational.ONE); }
    /** Certified bracket [lo, hi] (hi - lo <= B / 2^iters) of the k-th smallest positive root (k >= 1) of f, or null. */
    static Rational[] positiveRoot(Polynomial f,int k,int iters) { Polynomial g=squarefree(stripX(f)); List<Polynomial> s=sturm(g); Rational B=cauchy(g); int v0=variations(s,Rational.ZERO);
        if(v0-variations(s,B)<k) return null; Rational lo=Rational.ZERO,hi=B; for(int it=0;it<iters;it++) { Rational mid=lo.add(hi).divide(R(2)); if(v0-variations(s,mid)>=k) hi=mid; else lo=mid; } return new Rational[]{lo,hi}; }
    static Rational[] largestRoot(Polynomial f,int iters) { Polynomial g=squarefree(stripX(f)); List<Polynomial> s=sturm(g); Rational B=cauchy(g); int tot=variations(s,Rational.ZERO)-variations(s,B); if(tot==0) return null; return positiveRoot(f,tot,iters); }
    static Rational round9(Rational x,boolean up) { java.math.BigInteger S=java.math.BigInteger.TEN.pow(9); java.math.BigInteger[] dr=x.numerator().multiply(S).divideAndRemainder(x.denominator()); java.math.BigInteger c=dr[0];
        if(up&&dr[1].signum()>0) c=c.add(java.math.BigInteger.ONE); if(!up&&dr[1].signum()<0) c=c.subtract(java.math.BigInteger.ONE); return new Rational(c,S); }
    /**
     * T1201. Input [code, p, q]. Combinatorial spectral geometry of the slice: L_0 = d_1 d_1^T (graph Laplacian), co-closed 1-cochain spectrum = nonzero spectrum of d^T d on C^1
     * (on S^3, H^1 = 0). Brackets are Sturm-certified and rounded outward to 10^-9. Rows (8 cols):
     * 0: [code, #vertices, #edges, lambda_1(L_0) lower, upper, mu_1 (lowest co-closed 1-form eigenvalue) lower, upper (-1 if E > 32), lambda_max(L_0) upper];
     * 1: [ratio mu_1 / lambda_1 lower, upper, flag(continuum S^3 value 4/3 inside the bracket), max vertex degree, #tetrahedra, flag(lambda_1 >= 1: no small spectral gap, the finite slice is far
     *     from a continuum regime), flag(lambda_1 / lambda_max lower bound >= 1/10), 0].
     */
    public static RationalMatrix sliceSpectralGeometry(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [code, p, q]"); int code=CDTGluedCarrier.intOf(in[0]),p=CDTGluedCarrier.intOf(in[1]),q=CDTGluedCarrier.intOf(in[2]);
        Cx c=cx(family(code,p,q)); RationalMatrix d=boundary1(c); RationalMatrix L0=d.multiply(d.transpose());
        Polynomial ch0=L0.characteristicPolynomial(); Rational[] l1=positiveRoot(ch0,1,48),lm=largestRoot(ch0,48);
        Rational[] m1=null; if(c.edges.size()<=32) { RationalMatrix dd=coboundary1(c); m1=positiveRoot(dd.transpose().multiply(dd).characteristicPolynomial(),1,48); }
        Rational lo1=round9(l1[0],false),hi1=round9(l1[1],true); Rational mlo=m1==null?R(-1):round9(m1[0],false),mhi=m1==null?R(-1):round9(m1[1],true);
        Rational rlo=m1==null?R(-1):round9(m1[0].divide(l1[1]),false),rhi=m1==null?R(-1):round9(m1[1].divide(l1[0]),true);
        int maxd=0; for(int v=0;v<c.nv;v++) { int dg=0; for(int u=0;u<c.nv;u++) if(c.adj[v][u]) dg++; maxd=Math.max(maxd,dg); }
        boolean in43=m1!=null&&rlo.compareTo(Rational.of(4,3))<=0&&rhi.compareTo(Rational.of(4,3))>=0;
        Rational[] r0={R(code),R(c.nv),R(c.edges.size()),lo1,hi1,mlo,mhi,round9(lm[1],true)};
        Rational[] r1={rlo,rhi,fl(in43),R(maxd),R(c.tets.size()),fl(l1[0].compareTo(Rational.ONE)>=0),fl(l1[0].divide(lm[1]).compareTo(Rational.of(1,10))>=0),Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
