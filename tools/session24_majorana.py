"""Session24 independent exact control (Fractions/sympy, no Java code shared). See docs/audit/TASK733_PLUS_MATHEMATICAL_RESULTS.md."""
"""T736/T737/T741 independent controls on the native PS bimodule V = M (x) O_u, M = T+ (+) T-.
Gaussian-rational exact linear algebra via sympy DomainMatrix(QQ_I)."""
import json, itertools
from sympy import I, Rational as R
from sympy.polys.matrices import DomainMatrix
from sympy.polys.domains import QQ_I, QQ

N=16  # V basis: index m*4+o, m in (t+1,t+2,t-1,t-2), o in (1,w1,w2,w3)
def E(n,i,j):
    M=[[0]*n for _ in range(n)]; M[i][j]=1; return M
def u_basis(n):
    out=[]
    for k in range(n):
        M=[[0]*n for _ in range(n)]; M[k][k]=I; out.append(M)
    for k in range(n):
        for l in range(k+1,n):
            A=[[0]*n for _ in range(n)]; A[k][l]=1; A[l][k]=-1; out.append(A)
            S=[[0]*n for _ in range(n)]; S[k][l]=I; S[l][k]=I; out.append(S)
    return out
def kron(A,B):
    n,m=len(A),len(B)
    return [[A[i//m][j//m]*B[i%m][j%m] for j in range(n*m)] for i in range(n*m)]
def eye(n): return [[1 if i==j else 0 for j in range(n)] for i in range(n)]
def embed_M(X,block):  # X 2x2 acting on T+ (block 0) or T- (block 1), tensor 1_O
    Mx=[[0]*4 for _ in range(4)]
    for i in range(2):
        for j in range(2): Mx[2*block+i][2*block+j]=X[i][j]
    return kron(Mx,eye(4))
def embed_O(Y): return kron(eye(4),Y)
GENS=[('u2+',embed_M(X,0)) for X in u_basis(2)]+[('u2-',embed_M(X,1)) for X in u_basis(2)]+[('u4',embed_O(Y)) for Y in u_basis(4)]
from sympy import sympify
def dm(A): return DomainMatrix([[QQ_I.from_sympy(sympify(x)) for x in r] for r in A],(len(A),len(A[0])),QQ_I)
def to_list(D): return [[QQ_I.to_sympy(x) for x in r] for r in D.to_Matrix().tolist()] if False else D.to_Matrix().tolist()

def stabilizer(phi):
    """real Lie algebra coordinates c (len 24) with X=sum c_k G_k satisfying X^T B + B X = 0, B=phi phi^T."""
    B=[[phi[i]*phi[j] for j in range(N)] for i in range(N)]
    Bd=dm(B)
    cols=[]
    for _,G in GENS:
        Gd=dm(G); Z=(Gd.transpose()*Bd+Bd*Gd).to_Matrix()
        vec=[]
        for x in Z:
            vec+= list(sympify(x).as_real_imag())
        cols.append(vec)
    A=DomainMatrix([[QQ.from_sympy(cols[k][r]) for k in range(len(cols))] for r in range(len(cols[0]))],(len(cols[0]),len(cols)),QQ)
    ns=A.nullspace().to_Matrix().tolist()
    mats=[]
    for c in ns:
        X=[[0]*N for _ in range(N)]
        for k,(_,G) in enumerate(GENS):
            if c[k]!=0:
                for i in range(N):
                    for j in range(N):
                        if G[i][j]!=0: X[i][j]+=c[k]*G[i][j]
        mats.append(X)
    return len(ns),mats
def real_span_rank(mats):
    rows=[]
    for X in mats:
        v=[]
        for r in X:
            for x in r:
                re,im=sympify(x).as_real_imag(); v+=[re,im]
        rows.append(v)
    if not rows: return 0
    return DomainMatrix([[QQ.from_sympy(sympify(x)) for x in r] for r in rows],(len(rows),len(rows[0])),QQ).rank()
def complex_commutant_dim(mats):
    # unknown Y (16x16 complex): X Y - Y X = 0
    rows=[]
    for X in mats:
        for i in range(N):
            for j in range(N):
                row=[0]*(N*N)
                for k in range(N):
                    if X[i][k]!=0: row[k*N+j]+=X[i][k]
                    if X[k][j]!=0: row[i*N+k]-=X[k][j]
                if any(x!=0 for x in row): rows.append(row)
    if not rows: return N*N
    return N*N-dm(rows).rank()
def block_abelian(mats):
    """dimension of stabilizer intersected with the 6 block-scalar phases (T+⊗1,T+⊗W,l⊗1,l⊗W,l'⊗1,l'⊗W)"""
    return None

def vec(m,o):
    v=[0]*N; v[m*4+o]=1; return v
CASES={
 'product_Tminus_singlet': vec(2,0),
 'product_Tplus_singlet': vec(0,0),
 'product_Tminus_triplet': vec(2,1),
 'mixed_Tplus_plus_Tminus': [a+b for a,b in zip(vec(0,0),vec(2,0))],
 'entangled_Tminus': [a+b for a,b in zip(vec(2,0),vec(3,1))],
 'generic': [a+2*b+3*c for a,b,c in zip(vec(0,0),vec(2,1),vec(3,3))],
}
if __name__=='__main__':
    res={}
    # kernel of the action map (abstract 24 -> operators)
    res['abstract_dim']=len(GENS); res['effective_full_dim']=real_span_rank([G for _,G in GENS])
    for name,phi in CASES.items():
        d,mats=stabilizer(phi)
        eff=real_span_rank(mats)
        cc=complex_commutant_dim(mats)
        res[name]={'abstract_stabilizer_dim':d,'effective_dim':eff,'complex_commutant_dim':cc}
        print(name,res[name],flush=True)
    # symmetric invariant forms under the full PS algebra: B with X^T B + B X = 0 for all generators
