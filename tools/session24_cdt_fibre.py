"""Session24 independent exact control (Fractions/sympy, no Java code shared). See docs/audit/TASK733_PLUS_MATHEMATICAL_RESULTS.md."""
import sys, json
sys.path.insert(0,__import__('os').path.dirname(__import__('os').path.abspath(__file__)))
from session24_core import *

# ---------- CDT vertex Gram matrices ----------
def cdt_gram(kind,v,t2):
    """kind 41 or 32; vertices 0..4; slice labels; spatial length^2 = 1, timelike = t2 (Lorentzian t2=-alpha)."""
    sl={41:[0,0,0,0,1],32:[0,0,0,1,1]}[kind]
    l2=lambda a,b: F(1) if sl[a]==sl[b] else F(t2)
    others=[w for w in range(5) if w!=v]
    return [[ (l2(v,a)+l2(v,b)-(F(0) if a==b else l2(a,b)))/2 for b in others] for a in others]
def det(A):
    A=[r[:] for r in A]; n=len(A); d=F(1)
    for c in range(n):
        p=next((r for r in range(c,n) if A[r][c]!=0),None)
        if p is None: return F(0)
        if p!=c: A[c],A[p]=A[p],A[c]; d=-d
        d*=A[c][c]
        for r in range(c+1,n):
            f=A[r][c]/A[c][c]; A[r]=[x-f*y for x,y in zip(A[r],A[c])]
    return d
def inertia(A):
    # signs of leading principal pivots via symmetric Gaussian elimination with congruence
    A=[r[:] for r in A]; n=len(A); pos=neg=0
    idx=list(range(n))
    while idx:
        p=next((i for i in idx if A[i][i]!=0),None)
        if p is None:
            # find off-diagonal, do x_i += x_j
            pair=next(((i,j) for i in idx for j in idx if i!=j and A[i][j]!=0),None)
            if pair is None: break
            i,j=pair
            for k in range(n): A[i][k]+=A[j][k]
            for k in range(n): A[k][i]+=A[k][j]
            continue
        piv=A[p][p]; pos+=piv>0; neg+=piv<0
        for i in idx:
            if i!=p:
                f=A[i][p]/piv
                for k in range(n): A[i][k]-=f*A[p][k]
        for i in idx:
            if i!=p: A[i][p]=F(0)
        idx.remove(p)
    return pos,neg

# ---------- fermionic Fock Clifford fibre ----------
SUBS=[frozenset(s) for k in range(5) for s in itertools.combinations(range(4),k)]
IDX={s:i for i,s in enumerate(SUBS)}
def eps(a):
    M=mat(16)
    for s in SUBS:
        if a not in s:
            sign=(-1)**sum(1 for b in s if b<a); M[IDX[s|{a}]][IDX[s]]=F(sign)
    return M
def iota(a):  # Euclidean adjoint of eps
    return T(eps(a))
GDEG=[[F((-1)**len(SUBS[i])) if i==j else F(0) for j in range(16)] for i in range(16)]
def clifford(G):
    c=[];r=[]
    for a in range(4):
        iG=mat(16)
        for b in range(4):
            if G[a][b]!=0: iG=add(iG,scal(iota(b),G[a][b]))
        c.append(add(eps(a),iG)); r.append(mul(add(eps(a),iG,-1),GDEG))
    return c,r

def vol(c):
    W=mat(16)
    for p in itertools.permutations(range(4)):
        sg=1
        for i in range(4):
            for j in range(i+1,4):
                if p[i]>p[j]: sg=-sg
        W=add(W,scal(mul(mul(c[p[0]],c[p[1]]),mul(c[p[2]],c[p[3]])),F(sg,24)))
    return W
def fibre_certificate(G):
    c,r=clifford(G); out={}
    ok=True
    for a in range(4):
        for b in range(4):
            ok&=eq(acomm(c[a],c[b]),scal(eye(16),2*G[a][b]))
            ok&=eq(acomm(r[a],r[b]),scal(eye(16),2*G[a][b]))
            ok&=is_zero(comm(c[a],r[b]))
    out['clifford_relations_and_commutation']=ok
    wL=vol(c); wR=vol(r)
    d=det(G); out['detG']=str(d); out['inertia']=inertia(G)
    out['wL_sq_eq_detG']=eq(mul(wL,wL),scal(eye(16),d)); out['wR_sq_eq_detG']=eq(mul(wR,wR),scal(eye(16),d))
    P=mul(wL,wR)
    sgn=None
    for s in (1,-1):
        if eq(P,scal(GDEG,s*d)): sgn=s
    out['wLwR_equals_sign_detG_Gdeg']=sgn
    out['left_algebra_dim']=envelope_dim(c,16); out['right_algebra_dim']=envelope_dim(r,16)
    # even left/right Clifford parts and the degree-parity
    cl0=[mul(c[a],c[b]) for a in range(4) for b in range(a+1,4)]
    cr0=[mul(r[a],r[b]) for a in range(4) for b in range(a+1,4)]
    out['left_even_dim']=envelope_dim(cl0,16); out['right_even_dim']=envelope_dim(cr0,16)
    out['joint_dim']=envelope_dim(c+r,16)
    out['even_forms_dim']=sum(1 for s in SUBS if len(s)%2==0)
    # on even forms: wR = s' wL ?
    ev=[i for i,s in enumerate(SUBS) if len(s)%2==0]
    res=None
    for s in (1,-1):
        if all(wR[i][j]==s*wL[i][j] for i in ev for j in range(16)): res=s
    out['on_even_forms_wR_equals_sign_wL']=res
    return out

grams={}
for kind in (41,32):
    for v in range(5):
        for name,t2 in (('lorentz_alpha1',F(-1)),('lorentz_alpha7_12',F(-7,12)),('euclid_alpha1',F(1)),('euclid_alpha2',F(2))):
            grams[f'{kind}_v{v}_{name}']=cdt_gram(kind,v,t2)

if __name__=='__main__':
    res={}
    for k,G in grams.items():
        res[k]={'gram':[[str(x) for x in r] for r in G],'det':str(det(G)),'inertia':inertia(G)}
    # one full fibre certificate per representative signature
    for k in ('41_v4_lorentz_alpha1','41_v0_lorentz_alpha1','32_v0_lorentz_alpha1','32_v3_euclid_alpha1','41_v4_euclid_alpha1'):
        res[k]['fibre']=fibre_certificate(grams[k])
    for k,v in res.items():
        print(k,v['det'],v['inertia'],v.get('fibre',''))
