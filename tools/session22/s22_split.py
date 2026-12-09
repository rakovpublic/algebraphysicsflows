from fractions import Fraction as F
import numpy as np, itertools

# basis: Q(3x2=6), u(3), d(3), L(2), e(1), nu(1)
S=[("Q",3,2,'f',0),("u",3,1,'c',6),("d",3,1,'c',9),("L",1,2,'f',12),("e",1,1,'f',14),("nu",1,1,'f',15)]
N=16
def rep_colour(M):
    R=np.zeros((N,N),dtype=complex)
    for (n,c,w,t,o) in S:
        for k in range(c):
            for l in range(c):
                for a in range(w):
                    R[o+k*w+a,o+l*w+a]=M[k,l] if t=='f' else np.conj(M[l,k])
    return R
def rep_weak(M):
    R=np.zeros((N,N),dtype=complex)
    for (n,c,w,t,o) in S:
        if w==2:
            for k in range(c):
                for a in range(2):
                    for b in range(2): R[o+k*2+a,o+k*2+b]=M[a,b]
    return R
I=np.eye(N)
def E(n,i,j):
    M=np.zeros((n,n),dtype=complex); M[i,j]=1; return M
def gens(kind):
    G=[]
    if kind=='M3':
        for i in range(3):
            for j in range(3):
                G.append(rep_colour(E(3,i,j))); G.append(1j*rep_colour(E(3,i,j)))
    elif kind=='M2':
        for i in range(2):
            for j in range(2):
                G.append(rep_weak(E(2,i,j))); G.append(1j*rep_weak(E(2,i,j)))
    else:
        G=[I,1j*I]
    return G
G={'M3':gens('M3'),'M2':gens('M2'),'C':gens('C')}
keys=['M3','M2','C']
def commutes(A,B): return all(np.abs(a@b-b@a).max()<1e-9 for a in A for b in B)
# enumerate assignments
oz=[]; fail=[]
for mL in range(8):
    for mR in range(8):
        SL=[keys[k] for k in range(3) if mL>>k&1]; SR=[keys[k] for k in range(3) if mR>>k&1]
        if set(SL)|set(SR)!=set(keys): continue   # faithful pair
        ok=commutes([g for k in SL for g in G[k]],[g for k in SR for g in G[k]])
        if ok: oz.append((SL,SR))
print("faithful order-zero assignments:",len(oz))
for x in oz: print("  ",x)
# up to swap
orb=set()
for SL,SR in oz:
    a=tuple(sorted(SL)); b=tuple(sorted(SR)); orb.add(min((a,b),(b,a)))
print("orbits up to left-right swap:",len(orb),sorted(orb))
print("diagonal fails:",not commutes([g for k in keys for g in G[k]],[g for k in keys for g in G[k]]))
# invariant bilinear forms for the joint (colour+weak) action: B g = g^dag B? use B g = g^T? 
# A-invariance: B(gx,y)=B(x,g^dag y) => g^T B = B g^dag
GJ=G['M3']+G['M2']
rows=[]
for g in GJ:
    A=np.kron(np.eye(N),g.T)-np.kron(np.conj(g),np.eye(N))
    Ar=np.vstack([np.hstack([A.real,-A.imag]),np.hstack([A.imag,A.real])]); rows.append(Ar)
A=np.vstack(rows); u,s,vh=np.linalg.svd(A); r=int((s>1e-8).sum())
print("dim invariant bilinear forms under colour+weak:",(2*N*N-r)//2)
# restricted to nu: 1
print("nu sector self-dual, dim 1")
# commutant of joint action
rows=[]
for g in GJ:
    A=np.kron(np.eye(N),g)-np.kron(g.T,np.eye(N))
    Ar=np.vstack([np.hstack([A.real,-A.imag]),np.hstack([A.imag,A.real])]); rows.append(Ar)
A=np.vstack(rows); u,s,vh=np.linalg.svd(A); r=int((s>1e-8).sum())
print("dim commutant of colour+weak:",(2*N*N-r)//2)
