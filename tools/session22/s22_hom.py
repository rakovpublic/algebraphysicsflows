import numpy as np
def E(n,i,j):
    M=np.zeros((n,n),dtype=complex); M[i,j]=1; return M
def gens_full(n):
    G=[]
    for i in range(n):
        for j in range(n):
            G.append(E(n,i,j)); G.append(1j*E(n,i,j))
    return G
def cdim_hom(gens,n,kind):
    rows=[]
    for g in gens:
        if kind=='comm': A=np.kron(np.eye(n),g)-np.kron(g.T,np.eye(n))
        elif kind=='hom': A=np.kron(np.eye(n),g)-np.kron(np.conj(g).T,np.eye(n))
        elif kind=='bilin': A=np.kron(np.eye(n),g.T)-np.kron(g.conj(),np.eye(n))
        Ar=np.vstack([np.hstack([A.real,-A.imag]),np.hstack([A.imag,A.real])])
        rows.append(Ar)
    A=np.vstack(rows); u,s,vh=np.linalg.svd(A); r=int((s>1e-8).sum())
    return (2*n*n-r)//2
for n in (2,3):
    G=gens_full(n)
    print("n=",n,"commutant",cdim_hom(G,n,'comm'),"Hom(V,V*)",cdim_hom(G,n,'hom'),"bilinear",cdim_hom(G,n,'bilin'))
# order zero on V+V*: pi(a)=diag(g,conj(g)), J=[[0,1],[1,0]] (real), check [pi(a), J pi(b) J]=0
for n in (2,3):
    G=gens_full(n); ok=True; fails=False
    for a in G:
        for b in G:
            pa=np.block([[a,np.zeros_like(a)],[np.zeros_like(a),np.conj(a)]])
            pb=np.block([[b,np.zeros_like(b)],[np.zeros_like(b),np.conj(b)]])
            J=np.block([[np.zeros((n,n)),np.eye(n)],[np.eye(n),np.zeros((n,n))]])
            ok &= np.abs(pa@(J@pb@J)-(J@pb@J)@pa).max()<1e-9
            # diagonal module: pi=diag(a,a)
            qa=np.block([[a,np.zeros_like(a)],[np.zeros_like(a),a]])
            qb=np.block([[b,np.zeros_like(b)],[np.zeros_like(b),b]])
            if np.abs(qa@(J@qb@J)-(J@qb@J)@qa).max()>1e-9: fails=True
    print("n=",n,"order zero on V+V*:",ok," diagonal fails:",fails)
