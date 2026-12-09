"""Session26 independent exact controls (pure Python Fractions; no Java code shared).
T778: full-carrier audit of j = r(n) x sigma on Lambda x O with the ACTUAL octonions (128 real dims).
T779: first-order algebra dimensions recomputed by the Session25 Fraction routine and compared with the closed-form Goursat bound.
T782: W_Q charge lattice, A <=> U as equality of linear functionals, and the discrete kernel recomputed from the derived ray.
T783: Higgs fluctuation rank by the REDUCED 2x2 model F = span{a Y h} (a in the T- part of K*, h in the T+ part), a different route from the 16x16 Java computation.
See docs/audit/TASK778_PLUS_MATHEMATICAL_RESULTS.md."""
import sys,os,itertools; sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from session25_controls import *
from session24_core import Lmat, unit, derivations_O
from fractions import Fraction as F
def t778(kind,v,t2):
    G,sl,o=gram(kind,v,F(t2))
    diffs=[]
    for p,q in itertools.combinations(range(5),2):
        if sl[p]==sl[q]:
            x=[F(0)]*4
            for a in range(4):
                if o[a]==p:x[a]+=1
                if o[a]==q:x[a]-=1
            diffs.append(x)
    n=nullspace(mm(diffs,G),4)[0]; tau=sum(n[a]*(sl[o[a]]-sl[v]) for a in range(4))
    if tau<0:n=[-x for x in n]
    Gn=[sum(G[a][b]*n[b] for b in range(4)) for a in range(4)]; q=-sum(n[a]*Gn[a] for a in range(4))
    subsets,c,r=clifford(G); B=exterior(G,subsets)
    R=[[(F(1) if i==j else F(0))+2*n[i]*Gn[j]/q for j in range(4)] for i in range(4)]
    P=mm(B,exterior(R,subsets))
    rn=zeros(16)
    for a in range(4):
        if n[a]: rn=add(rn,sc(r[a],n[a]))
    # antisymmetrised right volume
    wR=zeros(16)
    import itertools as it
    for perm in it.permutations(range(4)):
        sgn=1
        for i in range(4):
            for k in range(i+1,4):
                if perm[i]>perm[k]: sgn=-sgn
        X=ident(16)
        for a in perm: X=mm(X,r[a])
        wR=add(wR,sc(X,F(sgn,24)))
    Lu=Lmat(unit(8,7)); sig=[[F(1) if (i==j and i==0) else (F(-1) if i==j else F(0)) for j in range(8)] for i in range(8)]
    I8=ident(8); I16=ident(16)
    j=kron(rn,sig); Gam=kron(wR,Lu); L1=kron(I16,Lu)
    line=[0,7]; W=[1,2,3,4,5,6]
    idx=lambda S:[a*8+s for a in range(16) for s in S]
    def block(M,S): I=idx(S); return [[M[i][k] for k in I] for i in I]
    def offblock(M,S,T): I=idx(S);K=idx(T); return [[M[i][k] for k in K] for i in I]
    comm_=lambda A,Bm: add(mm(A,Bm),mm(Bm,A),-1); acom=lambda A,Bm: add(mm(A,Bm),mm(Bm,A))
    z=lambda M: all(x==0 for row in M for x in row)
    res={}
    w2=mm(wR,wR); res['wR^2 scalar']=w2==sc(I16,w2[0][0]); res['wR^2']=str(w2[0][0]); res['detG']=str(det(G)); res['q']=str(q)
    res['j^2=-q']=mm(j,j)==sc(ident(128),-q)
    res['{j, wR x 1}=0']=z(acom(j,kron(wR,I8)))
    C=comm_(j,Gam); A=acom(j,Gam)
    res['[j,Gam]=0 on line']=z(block(C,line)); res['{j,Gam}=0 on W']=z(block(A,W)); res['[j,Gam]=0 full']=z(C)
    res['j antilinear on line']=z(block(acom(j,L1),line)); res['j linear on W']=z(block(comm_(j,L1),W))
    res['j preserves line/W']=z(offblock(j,line,W)) and z(offblock(j,W,line))
    even=[]
    for s in subsets:
        if len(s)%2==0:
            X=ident(16)
            for a in s:X=mm(X,r[a])
            even.append(X)
    big=[kron(X,I8) for X in even]+[kron(X,Lu) for X in even]
    Pb=kron(P,I8)
    comp=[sum_comb(big,cv) for cv in kernel([flat(add(mm(tr(X),Pb),mm(Pb,X))) for X in big])]
    res['compact taste dim full']=len(comp)
    derived=lambda xs: span_rank([comm_(x,y) for x in xs for y in xs]) if xs else 0
    for name,S in (('line',line),('W',W),('full',None)):
        ims=[flat(block(comm_(j,X),S)) if S else flat(comm_(j,X)) for X in comp]
        jc=[sum_comb(comp,cv) for cv in kernel(ims)]
        res['jcomm dim '+name]=len(jc); res['derived '+name]=derived(jc)
        if name=='full':
            res['full jcomm inside even x 1 (no L_u part)']=span_rank(jc+[kron(X,I8) for X in even])==span_rank([kron(X,I8) for X in even])
            res['full jcomm commutes with Gam (vectorial on T+-)']=all(z(comm_(X,Gam)) for X in jc)
            res['full jcomm commutes with wR x 1']=all(z(comm_(X,kron(wR,I8))) for X in jc)
    D=derivations_O(); u=unit(8,7)
    im=[[sum(d[i][k]*u[k] for k in range(8)) for i in range(8)] for d in D]
    su3=[sum_comb(D,cv) for cv in kernel(im)]
    res['dim su3_u']=len(su3)
    rows=[]
    for k in range(64):
        E=zeros(8); E[k//8][k%8]=F(1)
        rows.append(flat(acom(E,Lu))+[x for d in su3 for x in flat(comm_(E,d))])
    sol=kernel(rows); res['dim antilinear su3-equivariant on O']=len(sol)
    res['all vanish on W (cols)']=all(all(cv[a*8+b]==0 for a in range(8) for b in W) for cv in sol)
    return res

# ---------------- T779 ----------------
import session25_controls as s25
def t779_dims(M):
    Mc = s25.realM(M)
    return tuple(s25.first_order_dim(s25.pairs(cf), Mc, False) for cf in (True, False))
def t779_is_segre(M):
    """chirality-pure colour-singlet rank one: M = c phi phi^T with phi supported on {0,4} or on {8,12}"""
    supp = {i for i in range(16) for j in range(16) if M[i][j] != 0}
    if not supp: return False
    if not (supp <= {0, 4} or supp <= {8, 12}): return False
    return rank(M) == 1
def t779_bound_ok(M):
    ku, kq = t779_dims(M)
    return (ku, kq) == (32, 24) if t779_is_segre(M) else (ku <= 28 and kq <= 23), (ku, kq)

# ---------------- T782 ----------------
from math import gcd
def t782_wq():
    """charges (Q,L,u,d,nu,e) = (-psi,-th,th-psi,-th-psi,0,-2th) written by hand from K*_Q = H + C + M3 (centre phases th, psi)."""
    Yth = [0, -1, 1, -1, 0, -2]; Yps = [-1, 0, -1, -1, 0, 0]
    su2 = [3, 1, 0, 0, 0, 0]; su3 = [2, 0, -1, -1, 0, 0]; grav = [6, 2, -3, -3, -1, -1]
    lin = lambda l: (sum(a * b for a, b in zip(l, Yth)), sum(a * b for a, b in zip(l, Yps)))
    uni = (4, 12)   # Im tr_{V+Vbar}: theta-phase 4 (singlet line x 4 tastes), psi-phase 12 (3 colours x 4 tastes)
    A = lin(su2)
    proportional = A[0] * uni[1] - A[1] * uni[0] == 0
    th, ps = 3, -1
    ray = [th * a + ps * b for a, b in zip(Yth, Yps)]
    cubic = sum(m * y ** 3 for m, y in zip([6, 2, -3, -3, -1, -1], ray))
    # discrete kernel of SU(3) x SU(2) x U(1) on the six sectors: central elements (omega^k, (-1)^l, exp(2 pi i n/N))
    col = [1, 0, 1, 1, 0, 0]; dbl = [1, 1, 0, 0, 0, 0]
    N = 1
    for y in ray:
        if y: N = N * abs(y) // gcd(N, abs(y))
    ker = []
    for n in range(N):
        for k in range(3):
            for l in range(2):
                if all((F(k * col[s], 3) + F(l * dbl[s], 2) + F(n * ray[s], N)) % 1 == 0 for s in range(6)): ker.append((n, k, l))
    orders = []
    for (n, k, l) in ker:
        o = 1
        while not (F(o * n, N) % 1 == 0 and (o * k) % 3 == 0 and (o * l) % 2 == 0): o += 1
        orders.append(o)
    return dict(su3=lin(su3), grav=lin(grav), su2=A, uni=uni, A_equals_U=proportional, ray=ray, cubic=cubic,
                kernel_order=len(ker), cyclic=max(orders) == len(ker))

# ---------------- T783 (reduced 2x2 model) ----------------
def cm(a, b): return (a[0] * b[0] - a[1] * b[1], a[0] * b[1] + a[1] * b[0])
def cmat(A, B): return [[(sum(cm(A[i][t], B[t][k])[0] for t in range(2)), sum(cm(A[i][t], B[t][k])[1] for t in range(2))) for k in range(2)] for i in range(2)]
def t783_reduced(Yl, Yq, quaternionic):
    """F = span_R{ a Y h : a in T- part of K* (torus diag(z, zbar) for W_Q / diag(z1, z2) for W_U), h in T+ part (H / M2(C)) } on the pair (Yl, Yq)."""
    one, z, i_ = (F(1), F(0)), (F(0), F(0)), (F(0), F(1))
    mi = (F(0), F(-1)); m1 = (F(-1), F(0))
    if quaternionic:
        As = [[[one, z], [z, one]], [[i_, z], [z, mi]]]
        Hs = [[[one, z], [z, one]], [[i_, z], [z, mi]], [[z, one], [m1, z]], [[z, i_], [i_, z]]]
    else:
        As = [[[one, z], [z, z]], [[i_, z], [z, z]], [[z, z], [z, one]], [[z, z], [z, i_]]]
        Hs = []
        for p in range(2):
            for q in range(2):
                for ph in (one, i_):
                    E = [[z, z], [z, z]]; E[p][q] = ph; Hs.append(E)
    vecs = []
    for a in As:
        for h in Hs:
            v = []
            for Y in (Yl, Yq):
                P = cmat(cmat(a, Y), h)
                v += [x for row in P for c in row for x in c]
            vecs.append(v)
    return rank(vecs)
def yk(re, im=None):
    im = im or [[0, 0], [0, 0]]
    return [[(F(re[i][k]), F(im[i][k])) for k in range(2)] for i in range(2)]


def t785_overlap_index(weights_seed=0, wilson=None, m=1.0):
    """T785.1 NUMERICAL control (numpy, not a proof): KD operator on the boundary of a 3-simplex (S^2, chi = 2)
    with a random positive diagonal cochain metric, a U(1) twist on edges, overlap D_ov = 1 + gamma eps(H),
    H = gamma(iD + W - m).  Returns (index, GW residual)."""
    import itertools
    import numpy as np
    rng = np.random.default_rng(weights_seed)
    verts = range(4)
    simp = [list(itertools.combinations(verts, k + 1)) for k in range(3)]
    sizes = [len(s) for s in simp]
    off = [0, sizes[0], sizes[0] + sizes[1]]
    n = sum(sizes)
    phase = {e: np.exp(1j * rng.uniform(0, 2 * np.pi)) for e in simp[1]}
    d = np.zeros((n, n), complex)
    for k in range(2):
        for i, s in enumerate(simp[k]):
            for j, t in enumerate(simp[k + 1]):
                if set(s) <= set(t):
                    missing = [x for x in t if x not in s][0]
                    sign = (-1) ** t.index(missing)
                    c = phase[t] if k == 0 else 1.0
                    d[off[k + 1] + j, off[k] + i] = sign * (c if k == 0 else 1.0)
    w = np.diag(rng.uniform(0.5, 2.0, n))
    sq = np.sqrt(w)
    dd = sq @ d @ np.linalg.inv(sq)
    D = dd + dd.conj().T
    gamma = np.diag([(-1) ** k for k in range(3) for _ in range(sizes[k])]).astype(complex)
    W = np.zeros((n, n)) if wilson is None else wilson(D, gamma)
    H = gamma @ (1j * D + W - m * np.eye(n))
    vals, vecs = np.linalg.eigh(H)
    eps = vecs @ np.diag(np.sign(vals)) @ vecs.conj().T
    Dov = np.eye(n) + gamma @ eps
    gw = np.abs(gamma @ Dov + Dov @ gamma - Dov @ gamma @ Dov).max()
    index = 0.5 * (np.trace(gamma).real - np.trace(eps).real)
    return round(index), gw
