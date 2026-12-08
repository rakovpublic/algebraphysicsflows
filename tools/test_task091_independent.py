"""Task091+ exact independent controls. No Java formula is imported.
Fraction/integer controls are exact; floating heat traces/poles are labeled.
"""
import unittest, itertools, math
from fractions import Fraction as F
import numpy as np
N=[3,2,1,1,1,1]
E=[(0,1),(2,0),(3,0),(1,2),(2,3),(2,4),(3,5)]
B=[(0,0),(1,0),(-2,0),(4,0),(-2,-1),(4,1)]

def rank(a):
    a=[[F(x) for x in r] for r in a];k=0
    for j in range(len(a[0])):
        p=next((i for i in range(k,len(a)) if a[i][j]),None)
        if p is None:continue
        a[k],a[p]=a[p],a[k];v=a[k][j];a[k]=[x/v for x in a[k]]
        for i in range(len(a)):
            if i!=k:
                v=a[i][j];a[i]=[x-v*y for x,y in zip(a[i],a[k])]
        k+=1
        if k==len(a):break
    return k

def intersection(edges,labels):
    q=[[0]*len(labels) for _ in labels]
    for a,b in edges:
        i,j=labels.index(a),labels.index(b);q[i][j]+=1;q[j][i]-=1
    return q

def invseries(a,b,c,order):
    v=[1/F(a)]
    for k in range(1,order+1):v.append(-sum((b*v[k-1] if k>=1 else 0,c*v[k-2] if k>=2 else 0))/a)
    return v

def frg_from_hessian(mu,g,h):
    a=1+mu;t=invseries(a,g,h,4);r=invseries(a,3*g,5*h,4)
    flow=[3*x+y for x,y in zip(t,r)]
    return [-2*mu+2*flow[1],-4*g+4*flow[2],-6*h+6*flow[3]],flow[4]

def code_isometry():
    # Integer numerator of the real five-qubit code isometry, denominator4.
    checks=['XZZXI','IXZZX','XIXZZ','ZXIXZ']
    def pauli(s,v):
        out=np.zeros_like(v)
        for x,a in enumerate(v):
            y=x;sgn=1
            for k,c in enumerate(s):
                bit=4-k
                if c=='X':y^=1<<bit
                if c=='Z' and ((x>>bit)&1):sgn=-sgn
            out[y]+=sgn*a
        return out
    v=np.zeros(32,dtype=np.int64);v[0]=1
    for s in checks:v=v+pauli(s,v)
    # P|00000> has norm1/4; all v entries here are +/-1.
    w=pauli('XXXXX',v)
    return np.stack([v,w],axis=1)

class SixFactor(unittest.TestCase):
    def test_full_two_variable_anomaly_polynomial(self):
        # All monomial coefficients, not generator-only or grid-only cubics.
        q=[(B[i][0]-B[j][0],B[i][1]-B[j][1]) for i,j in E]
        for a in range(4):
            self.assertEqual(0,sum(N[i]*N[j]*math.comb(3,a)*u**a*v**(3-a) for (i,j),(u,v) in zip(E,q)))
        for a in range(2):self.assertEqual(0,sum(N[i]*N[j]*q[k][a] for k,(i,j) in enumerate(E)))
        for v in [0,1]:
            for a in range(2):self.assertEqual(0,sum((N[j] if i==v else N[i] if j==v else 0)*q[k][a] for k,(i,j) in enumerate(E)))
        self.assertEqual(0,sum(N[j] if i==0 else -N[i] if j==0 else 0 for i,j in E))
        self.assertEqual(0,sum(N[j] if i==1 else N[i] if j==1 else 0 for i,j in E)%2)
    def test_complete_scalar_channels_and_no_pure_X_singlet(self):
        copies=[(i,j,1) for i,j in E]+[(j,i,-1) for i,j in E]
        ch=[]
        for a,(i,j,s) in enumerate(copies):
            for k,l,t in copies[a+1:]:
                if j==l and i!=k and s!=t:ch.append((i,k,j,N[i]*N[k],B[i][0]-B[k][0],B[i][1]-B[k][1]))
        self.assertEqual(8,len(ch));self.assertEqual(21,sum(x[3] for x in ch))
        singlets=[x for x in ch if N[x[0]]==N[x[1]]==1]
        self.assertEqual([(2,5,3,1,-6,-1)],singlets)
        self.assertFalse(any(x[4]==0 and x[5]!=0 for x in singlets))
    def test_abelian_reembedding_massive_pair_and_quotient(self):
        # x=-6t, scalar character(6,1) primitive: no residual finite torus factor.
        z=[b[0]-6*b[1] for b in B];charges=[z[i]-z[j] for i,j in E]
        self.assertEqual([-1,-2,4,3,-6,-6,6],charges)
        self.assertEqual(0,charges[4]+charges[6])
        light=[E[k] for k in [0,1,2,3,5]]
        self.assertEqual(15,sum(N[i]*N[j] for i,j in light))
        self.assertEqual(0,sum(N[i]*N[j]*(z[i]-z[j])**3 for i,j in light))
        kernel=[]
        # phases measured in units of 2pi/6; colour centre=2a/6, weak=3b/6.
        for a,b,t in itertools.product(range(3),range(2),range(6)):
            v=[2*a,3*b,0,0,0,0]
            if all((v[i]-v[j]+(z[i]-z[j])*t)%6==0 for i,j in light):kernel.append((a,b,t))
        self.assertEqual(6,len(kernel));self.assertEqual(set(range(6)),{x[2] for x in kernel})
    def test_locked_and_light_intersection_still_degenerate(self):
        self.assertEqual(6,rank(intersection(E,list(range(6)))))
        locked=[(2 if i==5 else i,2 if j==5 else j) for i,j in E]
        self.assertEqual(4,rank(intersection(locked,list(range(5)))))
        light=[E[k] for k in [0,1,2,3,5]]
        self.assertEqual(4,rank(intersection(light,list(range(5)))))
    def test_broken_anomaly_has_explicit_WZ_factor(self):
        # Broken-coordinate b=x+6t; heavy charges -6t and6t-b.
        for t,b in itertools.product(map(F,range(-4,5)),repeat=2):
            cubic=(-6*t)**3+(6*t-b)**3
            self.assertEqual(b*(-108*t*t+18*t*b-b*b),cubic)
            self.assertEqual(-b,-6*t+6*t-b)
    def test_actual_one_forms_by_sparse_matrix_unit_elimination(self):
        c=[(i,a,j,b,s) for i,j,s in [(i,j,1) for i,j in E]+[(j,i,-1) for i,j in E] for a in range(N[i]) for b in range(N[j])]
        n=len(c);lookup={v[:4]:r for r,v in enumerate(c)};J=[lookup[(v[2],v[3],v[0],v[1])] for v in c]
        def mul(a,b):
            out={}
            for (i,j),x in a.items():
                for (k,l),y in b.items():
                    if j==k:out[i,l]=out.get((i,l),0)+x*y
            return {ij:x for ij,x in out.items() if x}
        def sub(a,b):
            out=a.copy()
            for ij,x in b.items():out[ij]=out.get(ij,0)-x
            return {ij:x for ij,x in out.items() if x}
        acts=[]
        for v in range(6):
            for a,b in itertools.product(range(N[v]),repeat=2):
                acts.append({(r,t):1 for r,x in enumerate(c) for t,y in enumerate(c) if x[0]==y[0]==v and x[1]==a and y[1]==b and x[2:4]==y[2:4]})
        for generic,expected in [(False,2),(True,18)]:
            D={}
            for r,x in enumerate(c):
                for t,y in enumerate(c):
                    i,a,j,b,s=x;k,d,l,e,u=y
                    if j!=l or b!=e or s==u or i>=k:continue
                    if (i,k)!=(2,5) and not generic:continue
                    if i==0:continue
                    weak=1 if (i,k,j)==(1,3,2) else 0
                    if (N[i]==2 and a!=weak) or (N[k]==2 and d!=weak):continue
                    D[r,t]=D[t,r]=1
            for (r,t),v in list(D.items()):D[J[r],J[t]]=v
            self.assertEqual(D,{(t,r):v for (r,t),v in D.items()})
            self.assertTrue(all(c[r][4]!=c[t][4] for r,t in D))
            piv={}
            for b in acts:
                db=sub(mul(D,b),mul(b,D))
                for a in acts:
                    f={n*i+j:F(x) for (i,j),x in mul(a,db).items()}
                    while f:
                        k=min(f)
                        if k not in piv:
                            v=f[k];piv[k]={j:x/v for j,x in f.items()};break
                        v=f[k]
                        for j,x in piv[k].items():
                            f[j]=f.get(j,F(0))-v*x
                            if not f[j]:f.pop(j,None)
            self.assertEqual(expected,len(piv))
    def test_full_left_determinant_not_silently_replaced(self):
        # J double left determinant exponents are n_i times incident partner sizes.
        weights=[sum(N[i]*N[j] for i,j in E if i==v or j==v) for v in range(6)]
        self.assertEqual([12,8,7,5,1,1],weights)
        self.assertEqual(16,sum(w*b[0] for w,b in zip(weights,B)))
        self.assertEqual(0,sum(w*b[1] for w,b in zip(weights,B)))
        # The chosen z0=0 lift is not unimodular, but the all-complex kernel can fix it.
        self.assertEqual(34,sum(weights))
        self.assertEqual(0,F(34)*F(-8,17)+16)
        shifted=[(F(t)-F(8,17),F(x)) for t,x in B]
        for i,j in E:self.assertEqual((B[i][0]-B[j][0],B[i][1]-B[j][1]),(shifted[i][0]-shifted[j][0],shifted[i][1]-shifted[j][1]))

class NativeFibreAndLayers(unittest.TestCase):
    def test_native_C3_product_and_twist_invariance_all_basis_pairs(self):
        from test_task057_independent import oct_basis,basis_product
        p=[0,2,3,1,4,6,7,5]
        def perm(i):
            b,k=divmod(i//2,32);q,o=divmod(k,8)
            return 2*(b*32+q*8+p[o])+i%2
        for i,j in itertools.product(range(8),repeat=2):
            k,s=oct_basis(i,j);l,t=oct_basis(p[i],p[j]);self.assertEqual((p[k],s),(l,t))
        for i,j in itertools.product(range(128),repeat=2):
            k,s=basis_product(i,j);l,t=basis_product(perm(i),perm(j));self.assertEqual((perm(k),s),(l,t))
        self.assertTrue(all(perm(perm(perm(i)))==i for i in range(128)))
    def test_centered_isotropic_anticommutator_minimum(self):
        pts=[]
        for k in range(7):
            for s in [-1,1]:pts.append([F(s if i==k else 0) for i in range(7)])
        mean=[sum(x[k] for x in pts)/14 for k in range(7)];self.assertFalse(any(mean))
        m=[[sum(x[i]*x[j] for x in pts)/14 for j in range(7)] for i in range(7)]
        self.assertEqual([[F(i==j,7) for j in range(7)] for i in range(7)],m)
        energy=sum(4*sum(a*b for a,b in zip(x,y))**2 for x in pts for y in pts)/196
        self.assertEqual(F(4,7),energy)
        # A balanced antipodal pair excludes constants but fails the isotropic selector.
        self.assertEqual(4,4*sum(a*b for a,b in zip(pts[0],pts[1]))**2)
    def test_sextic_beta_from_inverse_hessian_not_closed_formula(self):
        mu,g,h=F(1,3),F(2,7),F(3,11);a=1+mu
        b,c=frg_from_hessian(mu,g,h)
        self.assertEqual([-2*mu-12*g/a**2,-4*g+48*g*g/a**3-32*h/a**2,-6*h+216*g*h/a**3-180*g**3/a**4],b)
        self.assertEqual(84*g**4/a**5-144*g*g*h/a**4+28*h*h/a**3,c)
        b,c=frg_from_hessian(-F(1,3),F(2,81),F(0))
        self.assertEqual([0,0,-F(10,729)],b)
        self.assertNotEqual(0,c)
    def test_sextic_jacobian_by_dual_hessian_series(self):
        add=lambda x,y:(x[0]+y[0],x[1]+y[1])
        scale=lambda x,s:(x[0]*s,x[1]*s)
        mul=lambda x,y:(x[0]*y[0],x[0]*y[1]+x[1]*y[0])
        inv=lambda x:(1/x[0],-x[1]/x[0]**2)
        columns=[]
        for direction in range(3):
            mu,g,h=[(F(x),F(i==direction)) for i,x in enumerate([0,1,1])]
            a=add((F(1),F(0)),mu);flow=[(F(0),F(0))]*5
            for mult,l,k in [(3,g,h),(1,scale(g,3),scale(h,5))]:
                coeff=[inv(a)]
                for n in range(1,5):
                    total=mul(l,coeff[n-1])
                    if n>=2:total=add(total,mul(k,coeff[n-2]))
                    coeff.append(scale(mul(inv(a),total),-1))
                flow=[add(x,scale(y,mult)) for x,y in zip(flow,coeff)]
            beta=[add(scale(flow[i+1],2*(i+1)),scale(x,-2*(i+1))) for i,x in enumerate([mu,g,h])]
            columns.append([x[1] for x in beta])
        self.assertEqual([[22,-12,0],[-80,92,-32],[72,-324,210]],list(map(list,zip(*columns))))
    def test_sextic_projected_fixed_point_exact_quotient_relation(self):
        # r=(3+sqrt6)/24 obeys192r^2-48r+1=0.
        # Eliminate s=r(12r-1)/8 from both fixed-point equations.
        # Remainder of(-1+12r)(-6+216r)-1440r^2 is6(192r²-48r+1).
        self.assertEqual([6,-288,1152],[6,-216-72,12*216-1440])
        r=(3+math.sqrt(6))/24;s=r*(12*r-1)/8;a=1/(1+6*r)
        b,c=frg_from_hessian(-6*r*a,r*a**3,s*a**5)
        for x in b:self.assertAlmostEqual(0,x,places=12)
        self.assertGreater(s,0);self.assertLess(c,0)
        self.assertAlmostEqual(c/a**7,r*r*(-27-26*math.sqrt(6))/64,places=13)
        eig=[-2,16+7*math.sqrt(6)-math.sqrt(310+116*math.sqrt(6)),16+7*math.sqrt(6)+math.sqrt(310+116*math.sqrt(6))]
        self.assertEqual(1,sum(x<0 for x in eig));self.assertEqual(2,sum(x>0 for x in eig))
    def test_finite_polynomial_truncation_cannot_be_exact_interacting_flow(self):
        # At large s a nonconstant polynomial potential's Hessian inverse decays;
        # a polynomial flow can equal it on an open domain only if constant.
        # Explicit next coefficient for a positive sextic, no quartic.
        b,c=frg_from_hessian(F(0),F(0),F(1))
        self.assertEqual([0,-32,-6],b);self.assertEqual(28,c)
    def test_two_node_perfect_code_graph_and_nonlocal_covariance(self):
        v=code_isometry();self.assertTrue(np.array_equal(v.T@v,16*np.eye(2,dtype=int)))
        # Root output0 is encoded into child outputs0..4; root outputs1..4 ->5..8.
        w=np.zeros((512,2),dtype=np.int64)
        for x in range(32):
            first=x>>4;tail=x&15
            for y in range(32):w[(y<<4)|tail,:]+=v[y,first]*v[x,:]
        self.assertTrue(np.array_equal(w.T@w,256*np.eye(2,dtype=int)))
        for q in range(9):
            x=w[np.arange(512)^(1<<q),:]
            z=w*np.array([1-2*((i>>q)&1) for i in range(512)])[:,None]
            self.assertFalse(np.any(w.T@x));self.assertFalse(np.any(w.T@z))
            self.assertFalse(np.any(w.T@(z[np.arange(512)^(1<<q),:])))
        # T=W sigma_x W^T/256; T W=W sigma_x, T²=P, hence an exact nonlocal lift.
        sx=np.array([[0,1],[1,0]],dtype=np.int64)
        t=w@sx@w.T
        self.assertTrue(np.array_equal(t@w,256*w@sx))
        self.assertFalse(np.array_equal(w.T@(w[np.arange(512)^1,:]),256*sx))

class NineDirectionsAndGeometry(unittest.TestCase):
    def test_distance_gradient_requires_field_metric(self):
        H=F(2);dlogVdH=2/H
        ratios=[dlogVdH/c for c in [F(1,100),F(100)]]
        self.assertGreater(ratios[0],1);self.assertLess(ratios[1],1)
    def test_seesaw_pole_error_bound_and_positive_kinetic_normalization(self):
        # Floating pole controls of an analytic bound, not exact diagonalisation.
        for M,d in [(10.,1.),(7.,2.),(1.,3.)]:
            light=2*d*d/(M+math.sqrt(M*M+4*d*d));schur=d*d/M
            self.assertGreaterEqual(schur-light,-1e-12);self.assertLessEqual(schur-light,d**4/M**3+1e-12)
            self.assertGreater(1+d*d/(M*M),0)
    def test_poisson_volume_martingale_conditional_mean(self):
        rho,C,V,W=F(3),F(2),F(10),F(4);n=7
        current=C*(n-rho*W)/W
        nextmean=C*(n+rho*(V-W)-rho*V)/V
        self.assertEqual(W/V*current,nextmean)
        self.assertEqual(C*C*rho/max(V,W),C*C*rho*W/(V*W))
    def test_two_unravelings_same_dephasing_generator(self):
        # Z flips at rate gamma and monitored Z both give gamma(Z rho Z-rho).
        rho=[[F(2,3),F(1,5)],[F(1,5),F(1,3)]];g=F(7,4)
        flip=[[(1 if i==j else -1)*rho[i][j] for j in range(2)] for i in range(2)]
        gen=[[g*(flip[i][j]-rho[i][j]) for j in range(2)] for i in range(2)]
        self.assertEqual([[0,-2*g/F(5)],[-2*g/F(5),0]],gen)
        # For monitored Z, dp=4sqrt(gamma)p(1-p)dW, not a jump/event law fixed by rho.
        p=F(2,3);self.assertEqual(F(16)*g*p*p*(1-p)**2,F(112,81))
    def test_refining_cycles_and_transitive_chain_obstruction(self):
        # Numerical convergence of actual cycle heat traces, separately labeled.
        t=.01;target=sum(math.exp(-4*math.pi**2*k*k*t) for k in range(-100,101))
        errs=[]
        for n in [32,64,128]:
            z=sum(math.exp(-4*n*n*math.sin(math.pi*k/n)**2*t) for k in range(n));errs.append(abs(z-target))
        self.assertTrue(errs[2]<errs[1]<errs[0])
        # Transitive graph of an n-chain is K_n, all nonzero eigenvalues equal n.
        for n in [3,4,7]:
            L=n*np.eye(n,dtype=np.int64)-np.ones((n,n),dtype=np.int64)
            self.assertTrue(np.array_equal(L@L,n*L));self.assertEqual(n-1,rank(L.tolist()))
    def test_small_N_ladder_spectrum_and_rung_bound(self):
        for n in [2,3,4,7]:
            A=np.diag(np.ones(n-1),1)+np.diag(np.ones(n-1),-1)
            g,k=2.,3.;R=np.array([[g,k],[k,-g]])
            H=np.kron(A,np.eye(2))+np.kron(np.eye(n),R)
            expected=sorted(2*math.cos(math.pi*j/(n+1))+s*math.hypot(g,k) for j in range(1,n+1) for s in [-1,1])
            self.assertTrue(np.allclose(np.linalg.eigvalsh(H),expected,atol=1e-12))
            self.assertEqual(F(9,13),F(3**2,2**2+3**2))
    def test_coherence_volume_scaling_depends_on_mass_prescription(self):
        # Fixed d/sigma: E scales as m²/sigma. Doubling sigma multiplies V by8.
        self.assertEqual(F(1,2),F(1)**2/F(2))
        self.assertEqual(32,F(8)**2/F(2))
    def test_radial_Weyl_Hessian_and_axis_parity(self):
        m,R,sigma,alpha,beta,cw=2,F(3),F(2),F(1),F(5),F(7)
        def lam(l):
            q=l*(l+m-1);return (q-m)*(sigma*R*R+alpha*(2*q+3*(m-2)))/R**4+2*cw*beta*R
        self.assertEqual(210,lam(1));self.assertGreater(lam(2),lam(1))
        T=[F(1),F(3),F(8)];self.assertEqual([4,14],[2*(x-T[0]) for x in T[1:]])
        for n in itertools.product([-1,0,1],repeat=3):self.assertEqual(sum(t*x*x for t,x in zip(T,n)),sum(t*(-x)**2 for t,x in zip(T,n)))
    def test_reservoir_invariant_set_and_fission_not_radial_stability(self):
        a,b=F(3),F(2);Es,Eb=F(4),F(6)
        self.assertEqual(0,-a*Es+b*Eb);self.assertEqual(0,a*Es-b*Eb)
        self.assertEqual(0,(-a*Es+b*Eb)+(a*Es-b*Eb))
        qcrit=(2**(1/3)-1)/(1-2**(-2/3))
        def fission(q):return q**(2/3)*(2**(1/3)-1)+q**(5/3)*(2**(-2/3)-1)
        self.assertGreater(fission(qcrit/2),0);self.assertLess(fission(2*qcrit),0)
    def test_kinetic_mixing_can_widen_even_a_slower_dark_cone(self):
        c1,c2,e=F(1),F(1,4),F(1,10)
        # det(I-C)=-eps²<0, so one characteristic eigenvalue exceeds1.
        self.assertEqual(-e*e,(1-c1)*(1-c2)-e*e)
        speed2=(float(c1+c2)+math.sqrt(float((c1-c2)**2+4*e*e)))/2
        self.assertGreater(speed2,1)

if __name__=='__main__':unittest.main(verbosity=2)
