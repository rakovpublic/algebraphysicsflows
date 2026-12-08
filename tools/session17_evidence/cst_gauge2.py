"""Task182: for SO(2)=U(1) links, Pf(A_U) = det(i K_U), K_U the complex N x N skew-Hermitian Pauli-Jordan
operator with phases; hence sign Pf = (-1)^{n_-(iK_U)}: a spectral (eta mod 2) parity, gauge invariant but not topological."""
import numpy as np, random
def pf_float(A):
    """Pfaffian by recursive expansion along the first row (n<=12)."""
    n=A.shape[0]
    if n==0: return 1.0
    if n%2: return 0.0
    tot=0.0
    for j in range(1,n):
        if A[0,j]!=0:
            idx=[k for k in range(1,n) if k!=j]
            tot+=(-1)**(j-1)*A[0,j]*pf_float(A[np.ix_(idx,idx)])
    return tot
rng=np.random.default_rng(1); worst=0; flips=0; tot=0
for N in (2,3,4,5,6,7):
    for t in range(40):
        p=list(range(N)); random.Random(100+t).shuffle(p)
        K=np.zeros((N,N),complex); A=np.zeros((2*N,2*N))
        for i in range(N):
            for j in range(i+1,N):
                if p[i]<p[j]:
                    th=rng.uniform(0,2*np.pi); K[i,j]=np.exp(1j*th); K[j,i]=-np.exp(-1j*th)
                    R=np.array([[np.cos(th),-np.sin(th)],[np.sin(th),np.cos(th)]]); A[2*i:2*i+2,2*j:2*j+2]=R; A[2*j:2*j+2,2*i:2*i+2]=-R.T
        lhs=pf_float(A); rhs=np.linalg.det(1j*K).real
        worst=max(worst,abs(lhs-rhs)/max(1,abs(rhs))); tot+=1
        K0=np.where(abs(K)>0,np.sign(K.real+1e-300*0)+0j,0); K0=np.array([[1 if (i<j and p[i]<p[j]) else -1 if (j<i and p[j]<p[i]) else 0 for j in range(N)] for i in range(N)],complex)
        d0=np.linalg.det(1j*K0).real; d=np.linalg.det(1j*K).real
        if abs(d0)>1e-9 and abs(d)>1e-9 and np.sign(d0)!=np.sign(d): flips+=1
print("max relative deviation of Pf(A_U) from det(iK_U):",worst,"over",tot,"cases")
print("cases where the sign differs from the trivial-link sign (gauge-sensitive Z2):",flips)
# complete-graph (all pairs related, random phases): odd N is no longer forced to Pf=0
for N in (3,5):
    vals=[]
    for t in range(10):
        K=np.zeros((N,N),complex); A=np.zeros((2*N,2*N))
        for i in range(N):
            for j in range(i+1,N):
                th=rng.uniform(0,2*np.pi); K[i,j]=np.exp(1j*th); K[j,i]=-np.exp(-1j*th)
                R=np.array([[np.cos(th),-np.sin(th)],[np.sin(th),np.cos(th)]]); A[2*i:2*i+2,2*j:2*j+2]=R; A[2*j:2*j+2,2*i:2*i+2]=-R.T
        vals.append(round(pf_float(A),4))
    print("odd N",N,"chain-order with U(1) phases: Pf(A_U) samples",vals[:6])
