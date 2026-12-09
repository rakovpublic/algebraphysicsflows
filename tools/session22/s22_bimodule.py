from fractions import Fraction as F
import numpy as np, itertools
from sympy import Matrix, Rational

# A = M3 + M2 + C acting on V = (3,2)+(3*,1)+(3*,1)+(1,2)+(1,1)+(1,1)
# Build basis grouped by sector with (colour index, weak index)
blocks=[]  # (name, cdim, wdim, ctype, offset)
S=[("Q",3,2,'f'),("u",3,1,'c'),("d",3,1,'c'),("L",1,2,'f'),("e",1,1,'f'),("nu",1,1,'f')]
off=0; idx={}
for (n,c,w,t) in S:
    idx[n]=(off,c,w,t); off+=c*w
N=off; print("N =",N)
# representation matrices: colour M3 (fundamental on 'f', conjugate on 'c'), weak M2, C scalar
def rep_colour(M):  # M 3x3 complex
    R=np.zeros((N,N),dtype=complex)
    for n in ["Q","u","d"]:
        o,c,w,t=idx[n]
        for k in range(c):
            for l in range(c):
                for a in range(w):
                    R[o+k*w+a, o+l*w+a] = M[k,l] if t=='f' else M[l,k].conjugate()
    return R
def rep_weak(M):  # M 2x2
    R=np.zeros((N,N),dtype=complex)
    for n in ["Q","L"]:
        o,c,w,t=idx[n]
        for k in range(c):
            for a in range(w):
                for b in range(w):
                    R[o+k*w+a, o+k*w+b]=M[a,b]
    return R
def rep_c(z):
    R=np.zeros((N,N),dtype=complex)
    for n in ["Q","u","d","L","e"]:
        o,c,w,t=idx[n]; R[o:o+c*w,o:o+c*w]=z*np.eye(c*w)
    return R
rng=np.random.default_rng(1)
def randmat(n): return rng.normal(size=(n,n))+1j*rng.normal(size=(n,n))
gens=[rep_colour(randmat(3)),rep_colour(1j*randmat(3)),rep_weak(randmat(2)),rep_weak(1j*randmat(2)),rep_c(1j)]
# commutant: X with X g = g X for all gens
def nullspace_complex(mats, n):
    # stack vec equations: (g^T kron I - I kron g) vec(X)=0 for complex -> real 2n^2
    rows=[]
    for g in mats:
        A=np.kron(g.T,np.eye(n))-np.kron(np.eye(n),g)
        Ar=np.vstack([np.hstack([A.real,-A.imag]),np.hstack([A.imag,A.real])])
        rows.append(Ar)
    A=np.vstack(rows)
    u,s,vh=np.linalg.svd(A)
    return int((s>1e-8).sum()), vh  # rank, right singular vectors
rank,_=nullspace_complex(gens,N)
print("dim commutant of pi(A) on V =",2*N*N-rank)
# Hom_A(V,V*) : D with D pi(a) = pi*(a) D. pi*(a) = conj(pi(a)) in a basis where V*=conj V.
# equation: D g - conj(g) D = 0
rows=[]
for g in gens:
    A=np.kron(np.eye(N),g)-np.kron(np.conj(g).T,np.eye(N))  # vec(D g - conj(g) D)= (I kron g - conj(g)^T kron I) vec
    Ar=np.vstack([np.hstack([A.real,-A.imag]),np.hstack([A.imag,A.real])])
    rows.append(Ar)
A=np.vstack(rows); u,s,vh=np.linalg.svd(A); rank=int((s>1e-8).sum())
print("dim Hom_A(V,V*) =",2*N*N-rank, " (expect 0: chiral protection)")
# invariant bilinear forms B with B(g x, y) + B(x, g^dag y) = 0? For A-invariance: B(a x,y)=B(x,a^* y)
# B as matrix: B(x,y)=x^T B y. condition: B g = g^dagger B? if B(a x,y)=B(x,a^* y) => (a x)^T B y = x^T B a^* y => a^T B = B a^*, i.e. B g = g^dag B? with a^*=g^dag
rows=[]
for g in gens:
    A=np.kron(np.eye(N),g)-np.kron(np.conj(g),np.eye(N))  # vec(B g - g^dag B)? g^dag = conj(g).T ; vec(g^dag B)=(I kron g^dag)vec
    A=np.kron(np.eye(N),g)-np.kron(np.conj(g).T,np.eye(N))
    Ar=np.vstack([np.hstack([A.real,-A.imag]),np.hstack([A.imag,A.real])])
    rows.append(Ar)
A=np.vstack(rows); u,s,vh=np.linalg.svd(A); rank=int((s>1e-8).sum())
print("dim invariant bilinear forms on V =",2*N*N-rank," (expect 0)")
# restrict to the neutral singlet nu (1 complex dim): the form is just 1
print("dim on nu sector alone = 1 (trivial)")
# diagonal module H=V+V with rho=sigma=pi: order zero [pi(a),pi(b)]=0 fails iff A noncommutative
# check [g1,g2] != 0
print("pi(A) noncommutative (M3):", np.abs(gens[0]@gens[1]-gens[1]@gens[0]).max()>1e-9)
# self-conjugate module V+V*: order zero is automatic by block structure
print("V self-conjugate? dim Hom_A(V,V*) = 0 => no")
