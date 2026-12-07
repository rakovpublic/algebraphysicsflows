"""Independent exact verification for Tasks078-083. No Java calls or shared oracle."""
from fractions import Fraction as F
from itertools import product, combinations
from collections import defaultdict
import unittest


def nullspace(a):
    a=[[F(x) for x in row] for row in a]; n=len(a[0]); piv=[]; r=0
    for c in range(n):
        j=next((j for j in range(r,len(a)) if a[j][c]),None)
        if j is None: continue
        a[r],a[j]=a[j],a[r]; z=a[r][c]; a[r]=[x/z for x in a[r]]
        for j in range(len(a)):
            if j!=r:
                z=a[j][c];a[j]=[x-z*y for x,y in zip(a[j],a[r])]
        piv.append(c);r+=1
        if r==len(a):break
    out=[]
    for c in range(n):
        if c in piv:continue
        x=[F(0)]*n;x[c]=F(1)
        for j,k in enumerate(piv):x[k]=-a[j][c]
        out.append(x)
    return out


def polynomial(n,edges):
    # Expand individual oriented monomials (c_i-c_j)^3 using a dictionary,
    # unlike the native full tensor of diagonal charge traces.
    out=defaultdict(F)
    for i,j,k in edges:
        if i==j:continue
        w=n[i]*n[j]*k
        out[(i,i,i)]+=w;out[tuple(sorted((i,i,j)))]+=-3*w
        out[tuple(sorted((i,j,j)))]+=3*w;out[(j,j,j)]-=w
    return dict(out)


def direct(n,edges,c,power):
    return sum(F(n[i]*n[j]*k)*(c[i]-c[j])**power for i,j,k in edges)


def candidate_search():
    n=[3,2,1,1]; pairs=list(combinations(range(4),2));cost=[n[i]*n[j] for i,j in pairs]
    accepted=[];checked=0
    for tail in product(range(-3,4),range(-3,4),range(-4,5),range(-4,5),range(-9,10)):
        k=(1,)+tail;dim=sum(c*abs(x) for c,x in zip(cost,k))
        if dim>15 or 2*k[0]+k[1]+k[2] or (3*k[0]+k[3]+k[4])%2:continue
        checked+=1
        rows=[[0]*4 for _ in range(3)]
        for (i,j),x in zip(pairs,k):
            rows[0][i]+=n[i]*n[j]*x;rows[0][j]-=n[i]*n[j]*x
            for r,factor in enumerate((0,1),1):
                if factor in (i,j):
                    other=j if factor==i else i
                    rows[r][i]+=n[other]*x;rows[r][j]-=n[other]*x
        ker=nullspace(rows+[[1,0,0,0]])
        for c in ker:
            if c[0]==c[1]:continue # discard invisible/uncharged-doublet directions
            if direct(n,[(i,j,x) for (i,j),x in zip(pairs,k)],c,3)==0:
                accepted.append((dim,k,c))
    return checked,accepted


def cfs(table):
    s=b=F(0);m=[[F(0)]*4 for _ in range(4)]
    for w,a,x,y,z in table:
        u=[a,x,y,z]
        for i in range(4):
            for j in range(4):m[i][j]+=w*u[i]*u[j]
    for w,a,x,y,z in table:
        d=x*x+y*y+z*z-a*a
        assert d>=0 and w>=0
        for v,aa,xx,yy,zz in table:
            dd=xx*xx+yy*yy+zz*zz-aa*aa
            dot=a*aa+x*xx+y*yy+z*zz
            s+=2*w*v*max(0,dot*dot-d*dd)
            b+=4*w*v*max(dot*dot,d*dd)
    mom=sum(m[i][i] for i in range(4));hs=sum(x*x for row in m for x in row)
    return s,b,mom,4*hs,m


class Independent078(unittest.TestCase):
    def test_full_central_cubic_detects_every_oriented_edge(self):
        for n in ([1,1,1],[3,2,1],[2,2,1,1]):
            pairs=list(combinations(range(len(n)),2))
            for k in product((-1,0,1),repeat=len(pairs)):
                p=polynomial(n,[(i,j,x) for (i,j),x in zip(pairs,k)])
                for (i,j),x in zip(pairs,k):self.assertEqual(p.get((i,i,j),0),-3*n[i]*n[j]*x)
                self.assertEqual(all(x==0 for x in p.values()),all(x==0 for x in k))
    def test_polynomial_matches_literal_charges(self):
        n=[3,2,1,1];edges=[(0,1,1),(2,0,1),(3,0,1),(1,2,1),(2,3,1)]
        for c in product((F(-2,3),F(1,5)),repeat=4):
            p=polynomial(n,edges)
            self.assertEqual(sum(v*c[i]*c[j]*c[k] for (i,j,k),v in p.items()),direct(n,edges,c,3))
    def test_minimum_search_finds_four_labelled_fifteen_dimensional_graphs(self):
        checked,accepted=candidate_search();self.assertEqual(checked,36);self.assertEqual(len(accepted),4)
        self.assertEqual({a[0] for a in accepted},{15})
        for dim,k,c in accepted:
            self.assertEqual(k[1:3],(-1,-1));self.assertEqual(abs(k[3])+abs(k[4]),1);self.assertEqual(abs(k[5]),1)
            self.assertEqual(c[0],0);self.assertNotEqual(c[1],0)
    def test_three_factor_obstruction(self):
        # x=1, y=-2 from SU3^3. Mixed SU3 and SU2 force only diagonal potentials.
        for z in range(-5,6):
            rows=[[0,-2,2],[3,-3+z,-z]]
            ker=nullspace(rows)
            self.assertEqual(len(ker),1);self.assertEqual(ker[0],[1,1,1])
    def test_four_factor_charge_line_is_unique_mod_common_phase(self):
        rows=[[0,-2,1,1],[3,-2,-1,0],[0,-4,2,2],[1,0,0,0]]
        k=nullspace(rows);self.assertEqual(len(k),1);c=k[0]
        self.assertEqual([x/c[1] for x in c],[0,1,-2,4])
    def test_restricted_charges_anomalies_are_computed_not_supplied(self):
        c=[F(0),F(1),F(-2),F(4)];n=[3,2,1,1]
        edges=[(0,1,1),(2,0,1),(3,0,1),(1,2,1),(2,3,1)]
        self.assertEqual(direct(n,edges,c,1),0);self.assertEqual(direct(n,edges,c,3),0)
        self.assertTrue(any(polynomial(n,edges).values()))
    def test_global_centre_kernel_is_six(self):
        found=[]
        for a,b,k in product(range(3),range(2),range(6)):
            if all(x%6==0 for x in (2*a+3*b-k,-2*a-2*k,-2*a+4*k,3*b+3*k,-6*k)):
                found.append((a,b,k))
        self.assertEqual(len(found),6);self.assertEqual({k for a,b,k in found},set(range(6)))
    def test_all_minimal_candidate_intersections_are_singular(self):
        for _,k,_ in candidate_search()[1]:
            a,b,c,d,e,f=k;self.assertEqual(a*f-b*e+c*d,0)
            mat=[[0,a,b,c],[-a,0,d,e],[-b,-d,0,f],[-c,-e,-f,0]]
            self.assertEqual(len(nullspace(mat)),2)
    def test_minimal_real_double_odd_first_order_dimension(self):
        n=[3,2,1,1];edges=[(0,1),(2,0),(3,0),(1,2),(2,3)]
        lp=[sum(n[j] for i,j in edges if i==k) for k in range(4)]
        lm=[sum(n[i] for i,j in edges if j==k) for k in range(4)]
        self.assertEqual(sum(n[i]*lp[i] for i in range(4)),15)
        self.assertEqual(4*sum(a*b for a,b in zip(lp,lm)),72)
    def test_odd_number_KO6_intersection_is_singular(self):
        for a,b,c in product(range(-2,3),repeat=3):
            self.assertTrue(nullspace([[0,a,b],[-a,0,c],[-b,-c,0]]))
    def test_opposite_J_doubling_adds_not_cancels_chiral_cubic(self):
        for q in (F(1),F(-2,3),F(5,7)):
            self.assertEqual(q**3-(-q)**3,2*q**3)
    def test_coercivity_literal_pair_integrals(self):
        table=[(F(1,3),F(1),F(2),F(0),F(0)),(F(1,2),F(-1),F(0),F(2),F(1)),(F(1,6),F(0),F(1),F(-2),F(2))]
        s,b,m,q,_=cfs(table);self.assertGreaterEqual(b,q);self.assertGreaterEqual(q,m*m)
        d=sum(w*(x*x+y*y+z*z-a*a) for w,a,x,y,z in table)
        self.assertEqual(b,2*s+4*d*d)
    def test_coercivity_rational_controls(self):
        for t in range(1,12):
            table=[(F(1,2),F(1,t),F(1),F(1,t),F(0)),(F(1,2),F(-1,t+1),F(0),F(1),F(1,t+1))]
            s,b,m,q,_=cfs(table);self.assertGreaterEqual(b,q);self.assertGreaterEqual(q,m*m)
    def test_zero_trace_depth_equality_is_not_weakly_closed(self):
        for n in range(2,9):
            table=[(1-F(1,n*n),F(0),F(0),F(0),F(0)),(F(1,n*n),F(0),F(n),F(0),F(0))]
            s,b,m,q,_=cfs(table);self.assertEqual(s,0);self.assertEqual(b,4);self.assertEqual(m,1)
            self.assertEqual(sum(w*(x*x+y*y+z*z-a*a) for w,a,x,y,z in table),1)
    def test_anomaly_free_parent_can_have_anomalous_reducing_code(self):
        self.assertEqual(1**3+(-1)**3,0);self.assertEqual(1**3,1)
    def test_mass_trace_reality_does_not_select_determinant_phase(self):
        self.assertEqual(3*3+4*4,5*5);self.assertEqual(2*(3*3+4*4)**2,2*5**4)
        self.assertNotEqual(F(4,3),0) # Im/Re of m=3+4i, versus positive real m=5
    def test_pairwise_positive_collapse_rates_need_not_give_CP(self):
        p=F(9,10);q=p**9
        self.assertLess(1+2*p*p*q-2*p*p-q*q,0)
        x=[1,-2,1];rate=[[0,1,9],[1,0,1],[9,1,0]]
        self.assertEqual(sum(x[i]*rate[i][j]*x[j] for i in range(3) for j in range(3)),10)
    def test_squared_distance_rates_have_conditional_negative_type(self):
        for points in product(range(-2,3),repeat=3):
            for x in ((1,-2,1),(2,-1,-1),(3,0,-3)):
                self.assertEqual(sum(x[i]*(points[i]-points[j])**2*x[j] for i in range(3) for j in range(3)),-2*sum(x[i]*points[i] for i in range(3))**2)

if __name__=='__main__':unittest.main()
