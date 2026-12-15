"""Session 65 independent verifier library (T1745-T1820).

Pure-Python re-implementation (exact Fractions; numpy only for spectra) of the Session 65 constructions: labelled 3-spheres and bistellar moves, canonical forms,
edge-orientation counting, exact local-move layer enumeration, stacked transfer data and the non-stacked layered ensemble. Ported from the Session 65 scratch
prototypes; it does not call the Java code. Imported by tools/session65/verify_session65.py.
"""
import itertools, math
from fractions import Fraction as F
from collections import Counter
"""Scratch prototype (Session 65): port of Session 64 layered configurations + new invariants."""
import itertools
from fractions import Fraction as F

def boundary(d):
    allv = frozenset(range(d + 2)); return frozenset(allv - {v} for v in range(d + 2))
def verts(K): return sorted(set().union(*K))
def bits(x):
    return [v for v in range(31) if x >> v & 1]

# Sph as sorted tuple of bitmasks
def sph(facets): return tuple(sorted(facets))
def bnd(d):
    allm = (1 << (d + 2)) - 1; return sph([allm & ~(1 << v) for v in range(d + 2)])
def vmask(K):
    m = 0
    for x in K: m |= x
    return m
def nverts(K): return bin(vmask(K)).count('1')
def faces(K):
    s = set()
    for x in K:
        sub = x
        while sub:
            s.add(sub); sub = (sub - 1) & x
    return s
def degree(K, v): return sum(1 for x in K if x >> v & 1)
def stellar(K, tau, w):
    nf = [x for x in K if x != tau]
    for v in bits(tau): nf.append((tau & ~(1 << v)) | (1 << w))
    return sph(nf)
def removable(K):
    out = []; fs = faces(K); m = vmask(K)
    for w in range(31):
        if not (m >> w & 1) or degree(K, w) != 4: continue
        U = 0
        for x in K:
            if x >> w & 1: U |= x & ~(1 << w)
        if bin(U).count('1') != 4 or U in fs: continue
        out.append((w, U))
    return out
def remove(K, w, tau): return sph([x for x in K if not (x >> w & 1)] + [tau])
def key(K): return K

def configurations(T, m, cap):
    out = []; K0 = bnd(3)
    slices = [K0]; layers = []
    def grow():
        if len(out) >= cap: return
        t = len(layers); K = slices[t]
        if t == T: return
        opts = [(0, 0, 0, K)]
        if nverts(K) < 5 + m:
            w = vmask(K).bit_length()
            for x in K: opts.append((1, x, w, stellar(K, x, w)))
        for (w, U) in removable(K): opts.append((2, U, w, remove(K, w, U)))
        for o in opts:
            nx = o[3]
            if t == T - 1 and nx != slices[0]: continue
            if nverts(nx) - 5 > T - 1 - t: continue
            layers.append(o[:3])
            if t < T - 1: slices.append(nx)
            if t == T - 1: out.append((list(slices), list(layers)))
            else: grow()
            layers.pop()
            if t < T - 1: slices.pop()
            if len(out) >= cap: return
    grow(); return out

def gid(label, t): return 64 * t + label
def build(slices, layers, T, order=None):
    """order: optional dict t -> rank function on labels (staircase order); default label order."""
    tops = []
    for t in range(T):
        typ, tau, w = layers[t]; u = (t + 1) % T
        base = slices[u] if typ == 2 else slices[t]
        rk = (order[t] if order else (lambda v: v))
        for fct in base:
            cv = sorted(bits(fct), key=rk)
            for i in range(4):
                if typ == 1 and fct == tau and i == 0:
                    for j in range(4):
                        s = [gid(cv[0], t), gid(w, u)] + [gid(cv[a], u) for a in range(4) if a != j]; tops.append(tuple(sorted(s)))
                    continue
                if typ == 2 and fct == tau and i == 3:
                    for j in range(4):
                        s = [gid(w, t), gid(cv[3], u)] + [gid(cv[a], t) for a in range(4) if a != j]; tops.append(tuple(sorted(s)))
                    continue
                s = [gid(cv[a], t) for a in range(i + 1)] + [gid(cv[a], u) for a in range(i, 4)]; tops.append(tuple(sorted(s)))
    return tops

def lowness(s, T):
    ts = sorted(set(v // 64 for v in s))
    a = ts[0]; b = ts[1] if len(ts) > 1 else None
    if b is None: lo = a
    else: lo = a if (a + 1) % T == b else b
    return tuple(v // 64 == lo for v in s)
import itertools
def canon(K):
    vs=bits(vmask(K)); n=len(vs)
    deg={v:sum(1 for x in K if x>>v&1) for v in vs}
    inv={}
    for v in vs:
        nd=[]
        for w in vs:
            if w==v: continue
            e=(1<<v)|(1<<w); c=sum(1 for x in K if x&e==e)
            if c>0: nd.append(deg[w]*64+c)
        inv[v]=(deg[v],tuple(sorted(nd)))
    inv2={v:(inv[v],tuple(sorted(inv[w] for w in vs if w!=v and any((x>>v&1) and (x>>w&1) for x in K)))) for v in vs}
    order=sorted(vs,key=lambda v:inv2[v]); blocks=[]
    for v in order:
        if blocks and inv2[blocks[-1][0]]==inv2[v]: blocks[-1].append(v)
        else: blocks.append([v])
    best=None; auts=0
    def rec(bi,base,lab):
        nonlocal best,auts
        if bi==len(blocks):
            e=tuple(sorted(sum(1<<lab[v] for v in bits(x)) for x in K))
            if best is None or e<best: best=e; auts=1
            elif e==best: auts+=1
            return
        b=blocks[bi]
        for p in itertools.permutations(range(len(b))):
            for i,v in enumerate(b): lab[v]=base+p[i]
            rec(bi+1,base+len(b),lab)
    rec(0,0,{}); return best,auts
from fractions import Fraction as F
def flips23(K):
    fs=faces(K); out=[]
    for s in fs:
        if bin(s).count('1')==3:
            link=[x&~s for x in K if x&s==s]
            if len(link)!=2: continue
            U=link[0]|link[1]
            if U in fs: continue
            out.append((s,U,sph([x for x in K if x&s!=s]+[(s&~(1<<v))|U for v in bits(s)])))
    return out
def flips32(K):
    fs=faces(K); out=[]
    for s in fs:
        if bin(s).count('1')==2:
            link=[x&~s for x in K if x&s==s]
            if len(link)!=3: continue
            U=0
            for l in link: U|=l
            if bin(U).count('1')!=3 or U in fs: continue
            out.append((s,U,sph([x for x in K if x&s!=s]+[(s&~(1<<v))|U for v in bits(s)])))
    return out
def catalogue(nmax, stellar_only):
    c0,_=canon(bnd(3)); seen={c0:None}; q=[c0]
    while q:
        K=q.pop(); nv=vmask(K).bit_length(); outs=[]
        if nverts(K)<nmax:
            for x in K: outs.append(stellar(K,x,nv))
        if nverts(K)>5:
            for w,U in removable(K): outs.append(remove(K,w,U))
        if not stellar_only:
            outs+=[f[2] for f in flips23(K)]+[f[2] for f in flips32(K)]
        for L in outs:
            c,_=canon(L)
            if c not in seen: seen[c]=None; q.append(c)
    return list(seen)
import itertools
def edges_tris(K):
    E=set(); Tr=set()
    for x in K:
        b=bits(x)
        for e in itertools.combinations(b,2): E.add(e)
        for t in itertools.combinations(b,3): Tr.add(t)
    return sorted(E), sorted(Tr)
def count_orient(K, skip_tris=(), skip_edges=(), leaf=None, edges_first=()):
    """Count orientations of the edges of K (minus skip_edges) acyclic on every triangle not in skip_tris.
    bit=1: (a,b) a<b oriented a->b. leaf(assign dict)->weight (default 1)."""
    E,Tr=edges_tris(K); E=[e for e in E if e not in set(skip_edges)]
    E=sorted(E,key=lambda e:(0 if e in edges_first else 1, edges_first.index(e) if e in edges_first else 0, e))
    idx={e:i for i,e in enumerate(E)}
    tris=[t for t in Tr if t not in set(skip_tris)]
    # triangle check at the position of its last edge
    checks=[[] for _ in E]
    for (a,b,c) in tris:
        es=[(a,b),(b,c),(a,c)]; last=max(idx[e] for e in es); checks[last].append(tuple(idx[e] for e in es))
    val=[0]*len(E); tot=0
    def rec(i):
        nonlocal tot
        if i==len(E):
            tot+= 1 if leaf is None else leaf(val,E); return
        for s in (1,0):
            val[i]=s; ok=True
            for (x,y,z) in checks[i]:
                t=(val[x],val[y],val[z])
                if t==(1,1,0) or t==(0,0,1): ok=False; break
            if ok: rec(i+1)
    rec(0); return tot
"""Enumerate all triangulations of P x [0,1] (only given points) with prescribed bottom/top triangulations: CDT layers of a local move."""
import itertools, sys
from fractions import Fraction as F
def det(M):
    M=[list(map(F,r)) for r in M]; n=len(M); d=F(1)
    for c in range(n):
        p=next((r for r in range(c,n) if M[r][c]!=0),None)
        if p is None: return F(0)
        if p!=c: M[c],M[p]=M[p],M[c]; d=-d
        d*=M[c][c]
        for r in range(c+1,n):
            f=M[r][c]/M[c][c]; M[r]=[M[r][k]-f*M[c][k] for k in range(n)]
    return d
def vol4(pts):  # signed 4-volume * 24
    p0=pts[0]; return det([[pts[i][k]-p0[k] for k in range(4)] for i in range(1,5)])
def normal(F4):  # normal vector to hyperplane through 4 points in R^4
    p0=F4[0]; rows=[[F4[i][k]-p0[k] for k in range(4)] for i in range(1,4)]
    n=[]
    for k in range(4):
        minor=[[r[j] for j in range(4) if j!=k] for r in rows]; n.append((-1)**k*det(minor))
    return n
def side(F4,q):
    n=normal(F4); p0=F4[0]; s=sum(n[k]*(q[k]-p0[k]) for k in range(4)); return (s>0)-(s<0)
def enumerate_layers(P, names, bottom, top, sidefaces):
    """P: dict name->3D coords; bottom/top: list of 4-sets of names; sidefaces: list of 3-sets of names (boundary triangles of P).
    points: (name,0) bottom, (name,1) top (only names used by the respective triangulations)."""
    bot_names=sorted(set().union(*bottom)); top_names=sorted(set().union(*top))
    pts=[(x,0) for x in bot_names]+[(x,1) for x in top_names]
    co={p:tuple(map(F,P[p[0]]))+(F(p[1]),) for p in pts}
    bset={frozenset((x,0) for x in t) for t in bottom}; tset={frozenset((x,1) for x in t) for t in top}
    sf=[frozenset(s) for s in sidefaces]
    def btype(G):
        lv={p[1] for p in G}; nm={p[0] for p in G}
        if lv=={0}: return 'B'
        if lv=={1}: return 'T'
        for s in sf:
            if nm<=s: return 'S'
        return None
    totvol=None
    # total 4-volume = vol3(P) ; compute as sum of staircase over bottom tets: vol(tet)*1 ; 24*vol4 of prism = 4! * vol3*1 -> use 6*vol3 *4
    def vol3(t):
        a=[co[(x,0)][:3] for x in t]; return abs(det([[a[i][k]-a[0][k] for k in range(3)] for i in range(1,4)]))
    target=sum(vol3(t) for t in bottom)*4  # |vol4*24| of prism = 24*vol3/6 = 4*(6vol3)
    cand=[frozenset(c) for c in itertools.combinations(pts,5) if len({p[1] for p in c})==2 and vol4([co[p] for p in c])!=0]
    results=[]
    def rec(used, cover, openl, vol):
        if vol>target: return
        if not openl:
            if vol==target: results.append(frozenset(used))
            return
        G,sreq=openl[0]
        Gl=sorted(G); Gc=[co[p] for p in Gl]
        for S in cand:
            if not G<S or S in used: continue
            q=next(iter(S-G))
            if side(Gc,co[q])!=sreq: continue
            ok=True; newcover=dict(cover); newopen=[o for o in openl if o[0]!=G]
            for p in S:
                H=S-{p}
                if H==G: continue
                bt=btype(H)
                Hl=sorted(H); sp=side([co[x] for x in Hl],co[p])
                if bt=='B':
                    if H not in bset or H in newcover: ok=False; break
                    newcover[H]=1; continue
                if bt=='T':
                    if H not in tset or H in newcover: ok=False; break
                    newcover[H]=1; continue
                if bt=='S':
                    if H in newcover: ok=False; break
                    newcover[H]=1; continue
                # interior
                c=newcover.get(H,0)
                if c==0: newcover[H]=(1,sp); newopen.append((H,-sp))
                elif c==2 or c==1: ok=False; break
                else:
                    if c[1]==sp: ok=False; break
                    newcover[H]=2; newopen=[o for o in newopen if o[0]!=H]
            if not ok: continue
            newcover[G]=2 if isinstance(cover.get(G),tuple) else 1
            rec(used|{S},newcover,newopen,vol+abs(vol4([co[p] for p in S])))
    # start from bottom tets: required side +1 in time direction
    openl=[]; cover={}
    for t in bset:
        tl=sorted(t); q=(next(iter(top_names)),1)
        openl.append((t,side([co[x] for x in tl],co[q]))); cover[t]=1
    rec(frozenset(),cover,openl,F(0))
    # check all top tets covered
    out=[]
    for r in set(results):
        faces=set()
        for S in r:
            for p in S: faces.add(S-{p})
        if all(t in faces for t in tset): out.append(r)
    return out
def side_orient(layer, sideedges):
    E=set()
    for S in layer:
        for a,b in itertools.combinations(S,2):
            if a[1]!=b[1]: E.add((a,b) if a[1]==0 else (b,a))
    o={}
    for x,y in sideedges:
        if ((x,0),(y,1)) in E: o[(x,y)]=1
        elif ((y,0),(x,1)) in E: o[(x,y)]=-1
    return tuple(sorted(o.items()))
from fractions import Fraction as F
def perm_mask(x,phi):
    y=0
    for v in bits(x): y|=1<<phi[v]
    return y
def auts(K):
    import itertools
    c,_=canon(K); vs=bits(vmask(K)); out=[]
    # brute force via canon blocks is complex; use permutations filtered by degree (n<=9 ok for stacked small?)
    deg={v:sum(1 for x in K if x>>v&1) for v in vs}; Ks=set(K)
    def rec(i,phi,used):
        if i==len(vs):
            if all(perm_mask(x,phi) in Ks for x in K): out.append(dict(phi))
            return
        v=vs[i]
        for w in vs:
            if w in used or deg[w]!=deg[v]: continue
            phi[v]=w; used.add(w)
            # partial check: facets fully mapped
            ok=all(perm_mask(x,phi) in Ks for x in K if all(u in phi for u in bits(x)))
            if ok: rec(i+1,phi,used)
            del phi[v]; used.discard(w)
    rec(0,{},set()); return out
def compact(K):
    vs=bits(vmask(K)); mp={v:i for i,v in enumerate(vs)}; return sph([sum(1<<mp[v] for v in bits(x)) for x in K])
def stackedTM(m):
    reps=sorted(catalogue(5+m,True),key=lambda k:(nverts(k),k))
    idx={canon(k)[0]:i for i,k in enumerate(reps)}; s=len(reps)
    n0=[nverts(k) for k in reps]; n3=[len(k) for k in reps]; aut=[canon(k)[1] for k in reps]
    lab=[[0]*s for _ in range(s)]; labD=[[0]*s for _ in range(s)]; orb=[[0]*s for _ in range(s)]; orbD=[[0]*s for _ in range(s)]
    for i,K in enumerate(reps):
        A=auts(K); assert len(A)==aut[i]
        n=nverts(K)
        if n<5+m:
            tgt=[idx[canon(stellar(K,x,n))[0]] for x in K]
            for j in tgt: lab[i][j]+=1
            seen=set()
            for a,x in enumerate(K):
                if a in seen: continue
                orb[i][tgt[a]]+=1
                for phi in A: seen.add(K.index(perm_mask(x,phi)))
        if n>5:
            rem=removable(K); tgt=[idx[canon(compact(remove(K,w,U)))[0]] for w,U in rem]
            for j in tgt: labD[i][j]+=1
            seen=set()
            for a,(w,U) in enumerate(rem):
                if a in seen: continue
                orbD[i][tgt[a]]+=1
                for phi in A:
                    for b,(w2,U2) in enumerate(rem):
                        if w2==phi[w]: seen.add(b)
    return dict(s=s,reps=reps,n0=n0,n3=n3,aut=aut,lab=lab,labD=labD,orb=orb,orbD=orbD)
import sys, itertools, math
from fractions import Fraction as F

def rank(rows):
    M = [list(map(F, r)) for r in rows]; rk = 0; ncol = len(M[0]) if M else 0; piv = []
    for c in range(ncol):
        p = next((r for r in range(rk, len(M)) if M[r][c] != 0), None)
        if p is None: continue
        M[rk], M[p] = M[p], M[rk]
        for r in range(len(M)):
            if r != rk and M[r][c] != 0:
                f = M[r][c] / M[rk][c]; M[r] = [M[r][k] - f * M[rk][k] for k in range(ncol)]
        piv.append(c); rk += 1
    return rk

def invariants(tops, T):
    """Returns dict of counts + hinge signature histogram (timelike and spacelike separately)."""
    V = set(); E = {}; TR = {}; TET = {}
    n41 = n14 = n32 = n23 = 0
    hinge = {}
    for s in tops:
        low = lowness(s, T); nl = sum(low)
        typ = {4: '41', 1: '14', 3: '32', 2: '23'}[nl]
        if typ == '41': n41 += 1
        elif typ == '14': n14 += 1
        elif typ == '32': n32 += 1
        else: n23 += 1
        for v in s: V.add(v)
        for i in range(5):
            for j in range(i + 1, 5):
                tri = tuple(s[k] for k in range(5) if k not in (i, j))
                trl = tuple(low[k] for k in range(5) if k not in (i, j))
                opl = (low[i], low[j])
                # local hinge kind: (#low in simplex normalised to 'big side', #low in tri, #low in opposite pair) up to time reversal
                big = nl if nl >= 3 else 5 - nl
                tl = sum(trl) if nl >= 3 else 3 - sum(trl)
                kind = (big, tl)
                hinge.setdefault(tri, []).append(kind)
    sp = lambda tri: len(set(v // 64 for v in tri)) == 1
    edges = set(); tets = set()
    for s in tops:
        for e in itertools.combinations(s, 2): edges.add(e)
        for t4 in itertools.combinations(s, 4): tets.add(t4)
    N1s = sum(1 for e in edges if e[0] // 64 == e[1] // 64); N1t = len(edges) - N1s
    N2s = sum(1 for h in hinge if sp(h)); N2t = len(hinge) - N2s
    N3s = sum(1 for t4 in tets if len(set(v // 64 for v in t4)) == 1); N3t = len(tets) - N3s
    sig = {}
    for h, ks in hinge.items():
        k = ('s' if sp(h) else 't', tuple(sorted(ks)))
        sig[k] = sig.get(k, 0) + 1
    return dict(N0=len(V), N1s=N1s, N1t=N1t, N2s=N2s, N2t=N2t, N3s=N3s, N3t=N3t, N41=n41 + n14, n41=n41, n14=n14, N32=n32 + n23, n32=n32, n23=n23, T=T), sig
