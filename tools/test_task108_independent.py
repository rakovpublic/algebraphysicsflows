"""Tasks108-112: independent exact controls; imports no Java source or results.
Rebuilds the native signed product from the older independent Cayley-Dickson code.
Fractions for nullspaces and moments; bounded integer tensor/matrix products for Clifford/selector checks.
Run OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p test_task108_independent.py -v.
"""
import unittest
from fractions import Fraction as F
import itertools
import numpy as np
import test_task100_independent as old

D=128
T=np.zeros((D,D,D),dtype=np.int64)
for i in range(D):
    bi,ci=divmod(i,2); gi,ni=divmod(bi,32); qi,oi=divmod(ni,8)
    for j in range(D):
        bj,cj=divmod(j,2); gj,nj=divmod(bj,32)
        q,o,sign=old.STRUCT[ni][nj]
        if gi and nj%8>=4: sign=-sign
        if ci and cj: sign=-sign
        out=2*((gi^gj)*32+q*8+o)+(ci^cj)
        T[out,i,j]=int(sign)
O=np.array([[list(old.omul(a,b)) for b in old.OB] for a in old.OB],dtype=np.int64).transpose(2,0,1)
IDX=np.argmax(abs(T),axis=0); SIGN=np.take_along_axis(T,IDX[None,:,:],axis=0)[0]
NINE=[3,5,7,9,121,105,26,28,30]

def mul(x,y):
    out=[F(0)]*128
    for i,a in enumerate(x):
        if not a: continue
        for j,b in enumerate(y):
            if b: out[int(IDX[i,j])]+=int(SIGN[i,j])*a*b
    return out

def basis(i):
    x=[F(0)]*128; x[i]=F(1); return x

def dot(a,b): return sum(x*y for x,y in zip(a,b))
def plus(a,b): return [x+y for x,y in zip(a,b)]
def scale(a,t): return [t*x for x in a]
def star(x):
    out=[]
    for i,a in enumerate(x):
        n,c=divmod(i,2); g,n=divmod(n,32);q,o=divmod(n,8)
        sign=(-1)**(c+(q!=0)+(o!=0)+(g and o>=4));out.append(sign*a)
    return out

def rref(a):
    a=[[F(x) for x in row] for row in a]; nr=len(a); nc=len(a[0]); r=0;p=[]
    for c in range(nc):
        hit=next((i for i in range(r,nr) if a[i][c]),None)
        if hit is None: continue
        a[r],a[hit]=a[hit],a[r];v=a[r][c];a[r]=[x/v for x in a[r]]
        for i in range(nr):
            if i!=r and a[i][c]:
                v=a[i][c];a[i]=[x-v*y for x,y in zip(a[i],a[r])]
        p.append(c);r+=1
        if r==nr: break
    return a,p

def null(a):
    a,p=rref(a);n=len(a[0]);out=[]
    for c in range(n):
        if c not in p:
            v=[F(0)]*n;v[c]=F(1)
            for i,j in enumerate(p):v[j]=-a[i][c]
            out.append(v)
    return out

def central(ambient,targets):
    cols=[np.concatenate([(x@y-y@x).ravel() for y in targets]) for x in ambient]
    co=null(np.array(cols,dtype=object).T.tolist())
    return [sum((c*x for c,x in zip(v,ambient)),np.zeros_like(ambient[0],dtype=object)) for v in co]

def moments(rows):
    n=sum(dot(x,x) for x in rows);q=F(0);s=F(0);purity=F(0)
    for x in rows:
        for y in rows:
            a=plus(mul(x,y),mul(y,x));q+=dot(a,a);s+=a[0]**2;purity+=dot(x,y)**2
    tau=sum(mul(x,x)[0] for x in rows)/n
    return q/n**2,tau,s/n**2,purity/n**2

class Task108Independent(unittest.TestCase):
    def test_p1_all_transport_automorphism_products_and_fixed_spaces(self):
        C=np.eye(8,dtype=np.int64)[:,[0,3,1,2,4,7,5,6]]
        A=np.diag([1,1,-1,-1,1,1,-1,-1]);a,b,c=old.OB[4],old.OB[2],old.OB[1]
        Fm=np.array([old.OB[0],a,b,old.omul(a,b),c,old.omul(a,c),old.omul(b,c),old.omul(old.omul(a,b),c)],dtype=np.int64).T
        for g in [C,A,Fm]:
            np.testing.assert_array_equal(g.T@g,np.eye(8,dtype=np.int64))
            for i in range(8):
                for j in range(8):
                    np.testing.assert_array_equal(g@O[:,i,j],np.einsum('kab,a,b->k',O,g[:,i],g[:,j]))
        for gs,dim in [([C],3),([C,A],1),([C,A,Fm],0)]:
            eq=np.vstack([(g-np.eye(8,dtype=np.int64))[:,1:] for g in gs]);self.assertEqual(dim,len(null(eq.tolist())))

    def test_p1_left_right_and_full_clifford_centralisers_exact(self):
        L=[O[:,i,:].astype(object) for i in range(1,8)];B=[L[i]@L[j] for i in range(7) for j in range(i+1,7)]
        for u in [np.array([0,0,0,0,1,0,0,0],dtype=object),np.array([0,F(3,5),0,0,F(4,5),0,0,0],dtype=object)]:
            R=sum((u[k]*O[:,:,k] for k in range(8)),np.zeros((8,8),dtype=object))
            Lu=sum((u[k]*O[:,k,:] for k in range(8)),np.zeros((8,8),dtype=object))
            self.assertEqual(9,len(central(B,[R])));self.assertEqual(15,len(central(B,[Lu])));self.assertEqual(16,len(central(B+L,[R])))

    def test_p1_internal_spin_lift_is_not_a_product_automorphism(self):
        L=[O[:,i,:] for i in range(1,8)];U=L[0]@L[1]
        for sign in [1,-1]:
            v=sign*U
            for i in range(7):np.testing.assert_array_equal(v@L[i]@v.T,(-1 if i<2 else 1)*L[i])
        self.assertFalse(np.array_equal(U[:,0],np.eye(8,dtype=np.int64)[:,0]))
        self.assertTrue(np.array_equal((-np.eye(8,dtype=np.int64))@L[0]@(-np.eye(8,dtype=np.int64)),L[0]))

    def test_p1_colour_compact_commutant_is_abelian_even_in_so8(self):
        L=[O[:,i,:].astype(object) for i in range(1,8)];B=[L[i]@L[j] for i in range(7) for j in range(i+1,7)]
        R=O[:,:,4].astype(object);z=central(B,[R]);br=[a@b-b@a for i,a in enumerate(z) for b in z[i+1:]]
        _,p=rref(np.array([a.ravel() for a in br],dtype=object).T.tolist());colour=[br[i] for i in p]
        self.assertEqual(8,len(colour));compact=central(B+L,colour+[R]);self.assertEqual(2,len(compact))
        full=[]
        for i in range(8):
            for j in range(8):
                e=np.zeros((8,8),dtype=object);e[i,j]=F(1);full.append(e)
        self.assertEqual(6,len(central(full,colour)))
        self.assertEqual(4,len(central(full,colour+[R])))
        for a in compact:
            for b in compact:self.assertFalse(np.any(a@b-b@a))

    def test_p1_and_task110_entire_right_complex_compatibility_forms(self):
        for tensor,indices,expected in [(O,list(range(1,8)),[72]*7),(T,NINE,[1792,1792,1792,1920,1792,1792,1792])]:
            L=[tensor[:,i,:] for i in indices];B=[L[i]@L[j] for i in range(len(L)) for j in range(i+1,len(L))]
            C=np.array([np.concatenate([(b@tensor[:,:,a*(1 if tensor is O else 2)]-tensor[:,:,a*(1 if tensor is O else 2)]@b).ravel() for b in B]) for a in range(1,8)])
            np.testing.assert_array_equal(C@C.T,4*np.diag(expected))

    def test_task108_scalar_purity_sos_and_rank_nine_equality(self):
        rows=[basis(i) for i in NINE];q,t,s,p=moments(rows)
        self.assertEqual(F(4,9),q);self.assertEqual(F(1),t);self.assertEqual(4*p,s);self.assertEqual(q,s)
        rows=[plus(basis(NINE[i]),scale(basis(NINE[(i+1)%9]),F(i+1,3))) for i in range(4)]
        q,t,s,p=moments(rows);self.assertEqual(s,4*p);self.assertGreaterEqual(q,s);self.assertGreaterEqual(q,F(4,4))

    def test_task109_exact_native_nucleus_boost(self):
        for s in [F(0),F(1,2),F(2,3),F(-2,5)]:
            g=plus(basis(0),scale(basis(17),s));inv=scale(plus(basis(0),scale(basis(17),-s)),1/(1-s*s))
            rows=[mul(mul(g,basis(i)),inv) for i in NINE]
            for i,x in enumerate(rows):
                for j,y in enumerate(rows):self.assertEqual(scale(basis(0),2 if i==j else 0),plus(mul(x,y),mul(y,x)))
            n=9+4*(2*s/(1-s*s))**2;q,t,scalar,p=moments(rows);lam=4/n
            self.assertEqual(F(36)/n**2,q);self.assertEqual(F(9)/n,t);self.assertEqual(q,scalar)
            self.assertEqual(2*lam-F(9,4)*lam**2,q+2*lam*(1-t))
            if s:self.assertTrue(any(x!=star(x) for x in rows))

    def test_task109_universal_trace_bound_and_exact_rank_at_most_nine_optimum(self):
        rows=[plus(basis(NINE[i]),scale(basis(2+2*i),F(i+1,4))) for i in range(5)]
        q,t,scalar,p=moments(rows);self.assertGreaterEqual(scalar,4*t*t/5);self.assertGreaterEqual(q,scalar)
        # Complete square is the lower-bound proof, not a numerical minimisation.
        for lam in [F(0),F(1,20),F(1,5),F(4,9),F(1),F(3)]:
            for tau in [F(i,10) for i in range(-10,11)]:
                f=F(4,9)*tau*tau+2*lam*(1-tau)
                if lam<=F(4,9):
                    minimum=2*lam-F(9,4)*lam*lam
                    self.assertEqual(F(4,9)*(tau-F(9,4)*lam)**2,f-minimum)
                else:
                    minimum=F(4,9)
                    self.assertEqual((1-tau)*(2*lam-F(4,9)*(1+tau)),f-minimum)
                self.assertGreaterEqual(f,minimum)

    def test_task111_operator_level_odd_volume(self):
        for tensor,indices,signature in [(O,range(1,8),-1),(T,NINE,1)]:
            d=tensor.shape[0];L=[tensor[:,i,:] for i in indices];I=np.eye(d,dtype=np.int64);v=I
            for i,a in enumerate(L):
                v=v@a
                for j,b in enumerate(L):np.testing.assert_array_equal(a@b+b@a,(2*signature if i==j else 0)*I)
            self.assertIn(int(v[0,0]),[-1,1]);np.testing.assert_array_equal(v,int(v[0,0])*I)

    def test_task111B_distinct_native_cl10_cl11_and_internal_chirality(self):
        oldL=[T[:,i,:] for i in NINE];right=[T[:,:,16*j+1] for j in [1,2,3]];I=np.eye(128,dtype=np.int64);jc=T[:,:,1]
        for a in right:
            np.testing.assert_array_equal(a@a,I)
            for b in oldL:np.testing.assert_array_equal(a@b,b@a)
        G=oldL[:8]+[oldL[-1]@a for a in right];volume=I
        for i,a in enumerate(G):
            volume=volume@a
            for j,b in enumerate(G):np.testing.assert_array_equal(a@b+b@a,(2 if i==j else 0)*I)
            if i==9:vol10=volume.copy()
        np.testing.assert_array_equal(volume,jc);np.testing.assert_array_equal(vol10@vol10,-I)
        grade=jc@vol10;np.testing.assert_array_equal(grade,-G[-1]);np.testing.assert_array_equal(grade@grade,I);self.assertEqual(0,np.trace(grade))
        self.assertEqual(256,int(np.sum((grade@T[:,:,8]-T[:,:,8]@grade)**2)))
        self.assertEqual(256,int(np.sum((grade@T[:,:,8]+T[:,:,8]@grade)**2)))

    def test_task111B_exact_extended_centraliser_dimensions_from_compressed_equations(self):
        L=[T[:,i,:] for i in NINE];G=L[:8]+[L[-1]@T[:,:,16*j+1] for j in [1,2,3]];J=T[:,:,8];grade=-G[-1]
        for k,graded,expected in [(10,False,10),(11,False,13),(11,True,10)]:
            B=[G[i]@G[j] for i in range(k) for j in range(i+1,k)]
            equations=np.array([np.concatenate([(b@x-x@b).ravel() for x in ([J,grade] if graded else [J])]) for b in B]).T
            unique=np.unique(equations,axis=0)
            co=null(unique.tolist());self.assertEqual(expected,len(co))
            vector=[]
            for i in range(k):
                for j in range(i+1,k):
                    v=np.zeros((k,k),dtype=object);v[i,j]=F(1);v[j,i]=F(-1);vector.append(v)
            Z=[sum((c*v for c,v in zip(a,vector)),np.zeros((k,k),dtype=object)) for a in co]
            self.assertEqual(1,len(central(Z,Z)))
            brackets=[a@b-b@a for a in Z for b in Z]
            _,p=rref(np.array([a.ravel() for a in brackets],dtype=object).T.tolist());self.assertEqual(expected-1,len(p))

    def test_p3_cfs_conjugate_measures_retain_opposite_triple_phase(self):
        # Exact complex scalars are pairs of Fractions, not binary complex floats.
        a,b=F(3,5),F(4,5);zero=(F(0),F(0))
        def outer(v):return [[old.cmul(x,old.cconj(y)) for y in v] for x in v]
        def mm(A,B):return [[tuple(sum(old.cmul(A[i][k],B[k][j])[c] for k in range(2)) for c in range(2)) for j in range(2)] for i in range(2)]
        def tr(A):return old.cadd(A[0][0],A[1][1])
        for sign in [1,-1]:
            P=[outer([(F(1),F(0)),zero]),outer([(a,F(0)),(b,F(0))]),outer([(a,F(0)),(F(0),sign*b)])]
            self.assertEqual((F(81,625),sign*F(144,625)),tr(mm(mm(P[0],P[1]),P[2])))
            H=[[tr(mm(x,y))[0]**2 for y in P] for x in P]
            if sign==1: original=H
            else:self.assertEqual(original,H)
            self.assertEqual(3,sum(H[i][i] for i in range(3)))

    def test_p2_p5_cover_graph_not_generic_chiral_grading(self):
        for n,edges,expected in [(4,[(0,1),(0,2),(1,3),(2,3)],2),(5,[(0,1),(1,4),(0,2),(2,3),(3,4)],0)]:
            count=sum(all(bits[i]!=bits[j] for i,j in edges) for bits in itertools.product([-1,1],repeat=n));self.assertEqual(expected,count)

    def test_task112_native_charge_projectors_and_disconnected_normalizer(self):
        L=[T[:,i,:] for i in NINE];J=T[:,:,8];I=np.eye(128,dtype=np.int64)
        twiceY=L[0]@L[6]+L[1]@L[7]+L[2]@L[8]
        np.testing.assert_array_equal(twiceY@J,J@twiceY)
        w=L[0]@L[1]@L[2]@L[3]
        np.testing.assert_array_equal(w@twiceY,-twiceY@w);np.testing.assert_array_equal(w@J,-J@w);np.testing.assert_array_equal(w@w,I)
        A=J@twiceY
        np.testing.assert_array_equal((A@A-I)@(A@A-9*I),np.zeros_like(I))
        for eigen,multiplicity in [(-3,16),(-1,48),(1,48),(3,16)]:
            numerator=I.copy();denominator=1
            for other in [-3,-1,1,3]:
                if other!=eigen:numerator=numerator@(A-other*I);denominator*=eigen-other
            self.assertEqual(multiplicity*denominator,int(np.trace(numerator)))
            np.testing.assert_array_equal(numerator@numerator,denominator*numerator)

    def test_task112_exact_centre_kernel_congruences(self):
        solutions=[(a,b,k) for a in range(3) for b in range(2) for k in range(6) if (2*a+3*b+k)%6==0 and (3*b-3*k)%6==0]
        self.assertEqual([(k%3,k%2,k) for k in range(6)],sorted(solutions,key=lambda x:x[2]))

if __name__=='__main__':unittest.main(verbosity=2)
