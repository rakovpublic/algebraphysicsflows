"""Task113 independent controls; imports no Java source or results.
P1: own periodic-slice CDT strip, cochain Hodge-Dirac, chiral-kernel lemma counts via a
multiplicity FORMULA (not the Java nullspace). Task108: exact KKT multiplier at the
nine-frame from the independently rebuilt Dixon product. P2/P5: own order-complex homology.
Run OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p test_task113_independent.py -v.
"""
import unittest, itertools
from fractions import Fraction as F
import numpy as np
from test_task108_independent import T, NINE, rref

def rank_q(rows):
    if not rows or not rows[0]: return 0
    return len(rref(rows)[1])

def strip(layers, periodic):
    vid=[];n=0
    for s in layers: vid.append(list(range(n,n+s))); n+=s
    tri=[]
    for b,t in zip(vid,vid[1:]):
        m,k=len(b),len(t)
        if periodic:
            i=j=0
            while i<m or j<k:
                if j==k or (i<m and (i+1)*k<=(j+1)*m): tri.append((b[i%m],b[(i+1)%m],t[j%k])); i+=1
                else: tri.append((b[i%m],t[(j+1)%k],t[j%k])); j+=1
        else:
            i=j=0
            while i<m-1 or j<k-1:
                if j==k-1 or (i<m-1 and (i+1)*k>=(j+1)*m): tri.append((b[i],b[i+1],t[j])); i+=1
                else: tri.append((b[i],t[j+1],t[j])); j+=1
    edges=sorted({tuple(sorted(e)) for f in tri for e in itertools.combinations(f,2)})
    return n,edges,[tuple(sorted(f)) for f in tri]

def boundaries(n,edges,faces):
    d1=np.zeros((n,len(edges)),dtype=np.int64)
    for c,(a,b) in enumerate(edges): d1[a,c]=-1; d1[b,c]=1
    ix={e:i for i,e in enumerate(edges)}
    d2=np.zeros((len(edges),len(faces)),dtype=np.int64)
    for c,f in enumerate(faces):
        for om in range(3):
            e=tuple(v for k,v in enumerate(f) if k!=om); d2[ix[e],c]=1 if om%2==0 else -1
    assert not np.any(d1@d2)
    return d1,d2

def betti(d1,d2):
    r1,r2=rank_q(d1.tolist()),rank_q(d2.tolist())
    return d1.shape[0]-r1, d1.shape[1]-r1-r2, d2.shape[1]-r2

def commutant_dim_formula(d1,d2):
    """dim comm{D,Gamma} = b_ev^2+b_odd^2+sum_{mu>0} m(mu)^2, m from D_{-+}^T D_{-+} (numerical clustering)."""
    v,e=d1.shape; f=d2.shape[1]
    A=np.hstack([d1.T,d2]).astype(float)        # odd(C1) <- even(C0+C2)
    w=np.linalg.eigvalsh(A.T@A); pos=np.sort(w[w>1e-9])
    ev=np.sum(abs(w)<=1e-9); od=e-len(pos)
    groups=[];
    for x in pos:
        if groups and abs(x-groups[-1][0])<1e-7: groups[-1][1]+=1
        else: groups.append([x,1])
    return int(ev*ev+od*od+sum(m*m for _,m in groups)),int(ev),int(od)

class Task113Independent(unittest.TestCase):
    def test_p1_periodic_and_disk_cochain_betti_and_euler_index(self):
        for layers,periodic,expect in [((3,3),True,(1,1,0)),((3,4),True,(1,1,0)),((3,3,3),True,(1,1,0)),((2,2),False,(1,0,0)),((3,3),False,(1,0,0))]:
            n,e,f=strip(layers,periodic); d1,d2=boundaries(n,e,f)
            self.assertEqual(expect,betti(d1,d2))
            self.assertEqual(expect[0]-expect[1]+expect[2],n-len(e)+len(f))
            if periodic:
                self.assertEqual(sum(layers[:-1])+sum(layers[1:]),len(f))
                use={}
                for t in f:
                    for x in itertools.combinations(t,2): use[x]=use.get(x,0)+1
                self.assertTrue(max(use.values())<=2)

    def test_p1_chiral_kernel_commutant_counts_match_java_values_by_formula(self):
        # Java nullspace values: disk[2,2]=14, disk[3,3]=10, cylinder[3,3]=37, cylinder[3,4]=21
        for layers,periodic,expect,ev,od in [((2,2),False,14,1,0),((3,3),False,10,1,0),((3,3),True,37,1,1),((3,4),True,21,1,1)]:
            n,e,f=strip(layers,periodic); d1,d2=boundaries(n,e,f)
            self.assertEqual((expect,ev,od),commutant_dim_formula(d1,d2))

    def test_p1_cell_local_symmetry_is_constant_on_connected_support(self):
        for layers,periodic in [((3,3),False),((3,3),True)]:
            n,e,f=strip(layers,periodic); d1,d2=boundaries(n,e,f)
            N=n+len(e)+len(f); adj=np.zeros((N,N),dtype=bool)
            adj[:n,n:n+len(e)]=d1!=0; adj[n:n+len(e),n+len(e):]=d2!=0; adj|=adj.T
            seen={0}; stack=[0]
            while stack:
                x=stack.pop()
                for y in np.flatnonzero(adj[x]):
                    if y not in seen: seen.add(int(y)); stack.append(int(y))
            self.assertEqual(N,len(seen))

    def test_task108_exact_kkt_multiplier_at_nine_frame(self):
        theta=T[0]; idx=list(np.flatnonzero(np.diag(theta)==1)); m=len(idx)
        C=(T+T.transpose(0,2,1))[idx][:,idx][:,:,idx]      # integer anticommutator tensor
        pos=[idx.index(i) for i in NINE]
        q0=F(int(sum(C[:,a,b]@C[:,a,b] for a in pos for b in pos)),81)
        self.assertEqual(F(4,9),q0)
        G9=sum(C[:,:,a].T@C[:,:,a] for a in pos)*2          # 9*G, integer
        Z81=9*G9-162*q0*np.eye(m,dtype=np.int64)             # 81*Z
        Z81=Z81.astype(np.int64)
        self.assertTrue(np.array_equal(Z81,Z81.T))
        self.assertFalse(np.any(Z81[:,pos]))
        P=np.eye(m,dtype=object)
        for k in range(5): P=P.dot((Z81-144*k*np.eye(m,dtype=np.int64)).astype(object))
        self.assertFalse(np.any(P!=0))                       # eigenvalues in {0,16/9,32/9,48/9,64/9}
        mult=[m-rank_q((Z81-144*k*np.eye(m,dtype=np.int64)).tolist()) for k in range(5)]
        self.assertEqual([9,30,18,6,1],mult)

    def test_task108_first_order_spin_frame_deformations(self):
        theta=T[0]; idx=list(np.flatnonzero(np.diag(theta)==1)); m=len(idx)
        C=(T+T.transpose(0,2,1))[idx][:,idx][:,:,idx]
        pos=[idx.index(i) for i in NINE]; perp=[i for i in range(m) if i not in pos]; p=len(perp)
        rows=[]
        for i in range(9):
            for j in range(i,9):
                for k in range(1,m):
                    r=[0]*(9*p)
                    for c,q in enumerate(perp):
                        r[j*p+c]+=int(C[k,pos[i],q]); r[i*p+c]+=int(C[k,q,pos[j]])
                    if any(r): rows.append(r)
        self.assertEqual(13,9*p-rank_q(rows))

    def test_p2_p5_order_complex_homology(self):
        def betti_order(n,rel):
            lt=lambda a,b:(a,b) in rel
            # transitive closure
            changed=True; rel=set(rel)
            while changed:
                changed=False
                for (a,b) in list(rel):
                    for (c,d) in list(rel):
                        if b==c and (a,d) not in rel: rel.add((a,d)); changed=True
            chains=[[ (a,) for a in range(n)]]
            while True:
                nxt=[c+(b,) for c in chains[-1] for b in range(n) if (c[-1],b) in rel]
                if not nxt: break
                chains.append(nxt)
            ranks=[0]*(len(chains)+1)
            for k in range(1,len(chains)):
                ix={c:i for i,c in enumerate(chains[k-1])}
                M=[[0]*len(chains[k]) for _ in chains[k-1]]
                for col,c in enumerate(chains[k]):
                    for om in range(len(c)): M[ix[c[:om]+c[om+1:]]][col]=1 if om%2==0 else -1
                ranks[k]=rank_q(M)
            return [len(chains[k])-ranks[k]-ranks[k+1] for k in range(len(chains))]
        crown={(0,3),(0,4),(1,4),(1,5),(2,5),(2,3)}
        self.assertEqual([1,1],betti_order(6,crown))
        self.assertEqual([2,0],betti_order(4,{(0,1),(2,3)}))
        s=set(crown)|{(i,6) for i in range(6)}|{(i,7) for i in range(6)}
        self.assertEqual([1,0,1],betti_order(8,s))

if __name__=='__main__':
    unittest.main()
