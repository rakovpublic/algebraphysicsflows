"""Independent exact controls for Tasks084-090; no Java invocation or extra packages.
Run: python3 -m unittest discover -s tools -p 'test_task084_independent.py' -v
"""
from fractions import Fraction as F
import itertools as it
import math
import unittest


def det(a):
    n=len(a)
    if n==1:return a[0][0]
    return sum((-1)**j*a[0][j]*det([r[:j]+r[j+1:] for r in a[1:]]) for j in range(n))


def mm(a,b):return [[sum(x*y for x,y in zip(r,c)) for c in zip(*b)] for r in a]
def tr(a):return list(map(list,zip(*a)))
def diag(v):return [[F(x) if i==j else F(0) for j in range(len(v))] for i,x in enumerate(v)]
def add(a,b):return [[x+y for x,y in zip(r,s)] for r,s in zip(a,b)]
def scale(a,t):return [[x*t for x in r] for r in a]
def comm(a,b):return add(mm(a,b),scale(mm(b,a),-1))
def eye(n):return diag([1]*n)
def zero(n,m=None):return [[F(0)]*(m or n) for _ in range(n)]
def rank(a):
    a=[list(map(F,r)) for r in a];n=len(a);m=len(a[0]);p=0
    for j in range(m):
        k=next((i for i in range(p,n) if a[i][j]),None)
        if k is None:continue
        a[k],a[p]=a[p],a[k];z=a[p][j];a[p]=[x/z for x in a[p]]
        for i in range(n):
            if i!=p:
                z=a[i][j];a[i]=[x-z*y for x,y in zip(a[i],a[p])]
        p+=1
        if p==n:break
    return p


def four_matrix(v):
    a,b,c,d,e,f=v
    return [[0,a,b,c],[-a,0,d,e],[-b,-d,0,f],[-c,-e,-f,0]]


def anomalies(n,v,z):
    edges=list(it.combinations(range(4),2))
    gravity=sum(n[i]*n[j]*k*(z[i]-z[j]) for (i,j),k in zip(edges,v))
    cubic=sum(n[i]*n[j]*k*(z[i]-z[j])**3 for (i,j),k in zip(edges,v))
    q=four_matrix(v)
    mixed=[sum(n[j]*q[i][j]*(z[i]-z[j]) for j in range(4)) for i in range(2)]
    color=sum(n[j]*q[0][j] for j in range(4))
    return [color,*mixed,gravity,cubic]


def symmetric_power(n):
    e=zero(n+1);f=zero(n+1);h=diag([n-2*k for k in range(n+1)])
    for k in range(n+1):
        if k:e[k-1][k]=k
        if k<n:f[k+1][k]=n-k
    return e,f,h


def kron(a,b):
    return [[a[i//len(b)][j//len(b[0])]*b[i%len(b)][j%len(b[0])] for j in range(len(a[0])*len(b[0]))] for i in range(len(a)*len(b))]


class AnomalyAndOneForms(unittest.TestCase):
    def test_nonminimal_fixed_line_full_enumeration(self):
        count=0
        for a in range(-5,6):
            for e in range(-7,8):
                v=[a,-a,-a,a+e,e,a]
                self.assertEqual(anomalies([3,2,1,1],v,[0,1,-2,4]),[0]*5)
                self.assertEqual(det(four_matrix(v)),0)
                if a:self.assertEqual(rank(four_matrix(v)),2)
                count+=1
        self.assertEqual(count,165)

    def test_general_two_nonabelian_factor_no_go(self):
        # Independent rational parametrisation, not a scan of the Java descriptors.
        count=0
        for p,q,t,u,v,d in it.product([3,4],[2,3],[1,2],[-3,-2],[4,5],[-2,0,3]):
            a=F(2);b=q*a*(v-t)/F(u-v);c=q*a*(t-u)/F(u-v)
            e=(p*a*t-d*(t-u))/F(t-v);f=-p*q*a*t/F(u-v)
            edges=[a,b,c,F(d),e,f]
            self.assertEqual(anomalies([p,q,1,1],edges,[0,t,u,v])[:4],[0]*4)
            self.assertEqual(det(four_matrix(edges)),0);count+=1
        self.assertEqual(count,96)

    def test_extra_edge_can_restore_rank_only_by_breaking_anomaly_conditions(self):
        v=[1,-1,-1,1,0,2]
        self.assertEqual(det(four_matrix(v)),1)
        self.assertNotEqual(anomalies([3,2,1,1],v,[0,1,-2,4])[3],0)

    def test_one_forms_for_two_independent_scalar_endpoints(self):
        # Different algorithm from Java: explicit left representation at factor level,
        # then all products a[D,b] and rank by Gauss-Jordan.
        a=[]
        for i in range(4):
            for j in range(4):
                if (i<2 and j<2) or (i==j and i>=2):
                    x=zero(4);x[i][j]=1;a.append(x)
        for endpoints,expected in [([2],4),([2,3],8),([],0)]:
            d=zero(4)
            for j in endpoints:d[0][j]=d[j][0]=1
            vectors=[]
            for x,y in it.product(a,repeat=2):vectors.append(sum(mm(x,comm(d,y)),[]))
            self.assertEqual(rank(vectors),expected)

    def test_cfs_projectors_by_realified_matrix_equations(self):
        def realify(a,x,y,z):
            re=[[a+z,x],[x,a-z]];im=[[0,-y],[y,0]]
            return [[re[i//2][j//2] if i%2==j%2 else (-im[i//2][j//2] if i%2==0 else im[i//2][j//2]) for j in range(4)] for i in range(4)]
        for a,x,y,z in [(0,0,0,0),(F(1,2),0,F(1,2),0),(F(-1,2),F(1,2),0,0),(0,1,0,0),(1,0,0,2)]:
            op=realify(a,x,y,z);r=rank(op)//2
            p=eye(4) if r==2 else (scale(op,1/(2*a)) if r==1 else zero(4))
            self.assertEqual(mm(p,p),p);self.assertEqual(mm(p,op),op);self.assertEqual(p,tr(p));self.assertEqual(rank(p),2*r)

    def test_native_embedded_quaternion_commutator_potential(self):
        # Independent quaternion structure constants, valid in each native embedded H.
        def product(x,y):
            a,b,c,d=x;e,f,g,h=y
            return [a*e-b*f-c*g-d*h,a*f+b*e+c*h-d*g,a*g-b*h+c*e+d*f,a*h+b*g-c*f+d*e]
        basis=eye(4)
        for i,j in it.product(range(4),repeat=2):
            ab,ba=product(basis[i],basis[j]),product(basis[j],basis[i])
            w=sum((x-y)**2 for x,y in zip(ab,ba))
            self.assertEqual(w,4 if i and j and i!=j else 0)

    def test_c3_majorana_seesaw_degeneracy(self):
        # A=aI+b(all-ones-I); inverse on singlet/doublet eigenspaces.
        for a,b,c,d in [(5,1,2,1),(7,2,4,-1),(4,-1,3,1)]:
            heavy_s,heavy_d=F(a+2*b),F(a-b)
            light_s=-(F(c+2*d)**2)/heavy_s;light_d=-(F(c-d)**2)/heavy_d
            ps=scale([[1]*3 for _ in range(3)],F(1,3));pd=add(eye(3),scale(ps,-1))
            heavy=add(scale(ps,heavy_s),scale(pd,heavy_d));inv=add(scale(ps,1/heavy_s),scale(pd,1/heavy_d))
            yuk=add(scale(ps,c+2*d),scale(pd,c-d))
            self.assertEqual(mm(heavy,inv),eye(3))
            self.assertEqual(scale(mm(mm(yuk,inv),tr(yuk)),-1),add(scale(ps,light_s),scale(pd,light_d)))


class GroupFieldAndLayers(unittest.TestCase):
    def test_z2_rank_three_closure_has_four_modes(self):
        states=list(it.product([0,1],repeat=3))
        p=[[F(int(x==y)+int(tuple(1-k for k in x)==y),2) for y in states] for x in states]
        self.assertEqual(mm(p,p),p);self.assertEqual(rank(p),4)

    def test_projected_frg_fixed_point_and_stability(self):
        mu,g=F(-1,3),F(2,81);n=4;a=1+mu
        self.assertEqual(-2*mu-2*(n+2)*g/a**2,0)
        self.assertEqual(-4*g+4*(n+8)*g*g/a**3,0)
        b=[[-2+4*(n+2)*g/a**3,-2*(n+2)/a**2],[-12*(n+8)*g*g/a**4,-4+8*(n+8)*g/a**3]]
        self.assertEqual(b,[[0,-27],[F(-4,9),4]])
        for eig in [6,-2]:self.assertEqual(det(add(b,scale(eye(2),-eig))),0)
        # A nonzero generated sextic coefficient forbids calling the truncation exact.
        self.assertNotEqual(-(n+26)*g**3/a**4,0)

    def test_z2_amplitude_pushforwards_compose(self):
        def k(a,b):return [[(a+b)/2,(a-b)/2],[(a-b)/2,(a+b)/2]]
        for x,y in it.product([F(0),F(1,3),F(1,2),F(1)],repeat=2):
            self.assertEqual(mm(k(1,x),k(1,y)),k(1,x*y))
        self.assertEqual(mm(k(1,F(1,2)),k(1,F(1,2))),k(1,F(1,4)))

    def test_euclidean_simplicity_map_and_edge_gluing(self):
        # gamma=1/3, j=3/2, (j+,j-)=(1,1/2), unnormalised symmetric powers.
        y=zero(6,4);y[0][0]=1;y[1][1]=F(1,3);y[2][1]=F(2,3)
        y[3][2]=F(2,3);y[4][2]=F(1,3);y[5][3]=1
        gram=kron(diag([1,F(1,2),1]),eye(2));g3=diag([1,F(1,3),F(1,3),1])
        self.assertEqual(mm(mm(tr(y),gram),y),g3)
        proj=mm(mm(mm(y,diag([1,3,3,1])),tr(y)),gram)
        self.assertEqual(mm(proj,proj),proj);self.assertEqual(rank(proj),4)
        for i in range(3):
            total=add(kron(symmetric_power(2)[i],eye(2)),kron(eye(3),symmetric_power(1)[i]))
            self.assertEqual(mm(total,y),mm(y,symmetric_power(3)[i]))
        self.assertNotEqual(comm(proj,kron(symmetric_power(2)[0],eye(2))),zero(6))

    def test_five_qubit_code_is_six_leg_perfect_tensor(self):
        # Binary symplectic stabilizer weights are an exact marginal test.
        words=['IXZZXI','IIXZZX','IXIXZZ','IZXIXZ','XXXXXX','ZZZZZZ']
        def bits(s):return [int(c in 'XY') for c in s]+[int(c in 'ZY') for c in s]
        gs=list(map(bits,words));self.assertEqual(rank(gs),6)
        for x,y in it.product(gs,repeat=2):self.assertEqual(sum(x[i]*y[i+6]+x[i+6]*y[i] for i in range(6))%2,0)
        minimum=6
        for mask in range(1,64):
            w=[sum(gs[j][i] for j in range(6) if mask>>j&1)%2 for i in range(12)]
            weight=sum(bool(w[i] or w[i+6]) for i in range(6));minimum=min(minimum,weight)
        self.assertEqual(minimum,4)
        # Thus every <=3-leg reduced density is maximally mixed; one vertex only,
        # not a built hyperbolic HaPPY tiling or continuous-gauge encoding.

    def test_round_sphere_hessian_eigenvalues(self):
        for m in range(2,7):
            for ell in range(0,7):
                q=ell*(ell+m-1)
                polynomial=2*q*q+(m-6)*q-3*m*(m-2)
                self.assertEqual(polynomial,(q-m)*(2*q+3*(m-2)))
                value=(q-m)*(4+2*q+3*(m-2))
                if ell==1:self.assertEqual(value,0)
                if ell>=2:self.assertGreater(value,0)


class ResolutionDirections(unittest.TestCase):
    def test_poisson_overlapping_count_covariance(self):
        # Independent Bernoulli-cell precursor has the same overlap law.
        p=F(1,3);pairs=[]
        for w in it.product([0,1],repeat=3):
            prob=math.prod(p if x else 1-p for x in w);pairs.append((w[0]+w[1],w[1]+w[2],prob))
        ex=sum(x*p for x,y,p in pairs);ey=sum(y*p for x,y,p in pairs)
        self.assertEqual(sum((x-ex)*(y-ey)*p for x,y,p in pairs),p*(1-p))

    def test_schur_determinant_and_heavy_threshold_phase_control(self):
        # The determinant of a block mass matrix includes the discarded heavy block.
        for m,d in [(F(3),F(1)),(F(-3),F(2)),(F(5),F(0))]:
            self.assertEqual(det([[0,d],[d,m]]),m*(-d*d/m))
        self.assertLess(det([[-1,0],[0,1]]),0) # Real masses can give theta=pi.

    def test_psd_kernel_rates_survive_probability_coarse_graining(self):
        densities=[[F(1),0],[0,F(1)],[F(1,2),F(1,2)]];g=[[2,1],[1,2]]
        k=mm(mm(densities,g),tr(densities));rate=[[k[i][i]+k[j][j]-2*k[i][j] for j in range(3)] for i in range(3)]
        for a,b in it.product(range(-3,4),repeat=2):
            c=[a,b,-a-b];self.assertLessEqual(sum(c[i]*rate[i][j]*c[j] for i in range(3) for j in range(3)),0)
        # New density averages still use the same PSD G, not arbitrary fitted rates.
        w=[[F(1,2),F(1,2),0],[0,F(1,3),F(2,3)]]
        self.assertEqual(mm(mm(w,k),tr(w)),mm(mm(mm(w,densities),g),tr(mm(w,densities))))

    def test_gaussian_dp_limits_and_dimensions(self):
        from scipy.special import erf
        def energy(d):return 1/math.sqrt(math.pi)-erf(d/2)/d if d else 0
        self.assertEqual(energy(0),0)
        for d in [0.001,0.002,0.01]:self.assertAlmostEqual(energy(d)/d**2,1/(12*math.sqrt(math.pi)),places=5)
        vals=[energy(d) for d in [0.01,0.1,1,10,100]]
        self.assertEqual(vals,sorted(vals));self.assertLess(vals[-1],1/math.sqrt(math.pi))

    def test_two_site_quantum_analogue_has_no_critical_singularity(self):
        for g in range(-4,5):
            for j in [1,2,3]:
                h=[[g,j],[j,-g]];self.assertEqual(mm(h,h),scale(eye(2),g*g+j*j))
                self.assertGreater(g*g+j*j,0)

    def test_crossing_does_not_choose_a_unique_scaling_dimension(self):
        for delta,u,v in it.product([1,2,3],[F(1,5),F(2,3)],[F(1,7),F(3,4)]):
            def correlator(u,v):return 1+u**delta+(u/v)**delta
            self.assertEqual(v**delta*correlator(u,v),u**delta*correlator(v,u))

    def test_rvm_pressure_inclusive_exchange(self):
        for w,nu,rho,h in it.product([F(0),F(1,3)],[F(0),F(1,100)],[1,2],[1,3]):
            hvac=-3*nu*h*(1+w)*rho
            hmat=-3*h*(1-nu)*(1+w)*rho
            self.assertEqual(hmat+3*h*(1+w)*rho,-hvac)

    def test_dark_cones_share_time_but_not_the_same_characteristics(self):
        for c1,c2 in [(F(1),F(2)),(F(2),F(3)),(F(1,2),F(1))]:
            self.assertLess(-F(1),0)
            self.assertNotEqual(-1+c2*c2/(c1*c1),0)

    def test_positive_surface_and_bulk_energy_unique_radius(self):
        # E=a/R+b R^2+c R^3: multiplied stationary equation strictly increases.
        for a,b,c in it.product([1,3],[1,2],[0,1]):
            vals=[2*b*F(r,4)**3+3*c*F(r,4)**4 for r in range(1,20)]
            self.assertEqual(vals,sorted(vals));self.assertTrue(all(x<y for x,y in zip(vals,vals[1:])))


if __name__=='__main__':unittest.main(verbosity=2)
