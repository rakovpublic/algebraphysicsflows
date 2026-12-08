import numpy as np, itertools
def lattice(L, U1, U2):
    n=L*L; idx=lambda x,y:(x%L)*L+(y%L)
    T=[np.zeros((n,n),complex),np.zeros((n,n),complex)]
    for x in range(L):
        for y in range(L):
            T[0][idx(x,y),idx(x+1,y)]=U1[x,y]; T[1][idx(x,y),idx(x,y+1)]=U2[x,y]
    return T, idx
def ops(L,U1,U2,s5,c):
    T,idx=lattice(L,U1,U2); n=L*L
    eta=[np.ones(n),np.array([(-1)**(x) for x in range(L) for y in range(L)],float)]
    eps=np.array([(-1)**(x+y) for x in range(L) for y in range(L)],float)
    D=0.5*sum(np.diag(eta[m])@(T[m]-T[m].conj().T) for m in range(2))
    C=[0.5*(T[m]+T[m].conj().T) for m in range(2)]
    s=np.array([s5(x,y) for x in range(L) for y in range(L)],float)
    G5=c*np.diag(s)@(0.5*(C[0]@C[1]+C[1]@C[0]))
    return D,np.diag(eps),G5
L=4; one=np.ones((L,L),complex)
for name,s5 in [('1',lambda x,y:1),('x',lambda x,y:(-1)**x),('y',lambda x,y:(-1)**y),('xy',lambda x,y:(-1)**(x+y))]:
    for c in (1,1j):
        D,E,G=ops(L,one,one,s5,c)
        herm=np.allclose(G,G.conj().T); sq=np.allclose(G@G,np.eye(L*L))
        acD=np.allclose(G@D+D@G,0); cE=np.allclose(G@E-E@G,0); aE=np.allclose(G@E+E@G,0)
        G55=E@G; cG55D=np.allclose(G55@D-D@G55,0)
        print(name,c,'herm',herm,'sq',sq,'{G,D}=0',acD,'[G,E]=0',cE,'{G,E}=0',aE,'[G55,D]=0',cG55D)
