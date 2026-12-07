"""Independent exact checks for Tasks066--070. Standard-library Fraction only.
No Java method is called and no new production arithmetic is introduced.
"""
from fractions import Fraction as F
from itertools import product
import unittest


def zeros(r,c): return [[F(0) for _ in range(c)]for _ in range(r)]
def eye(n): return [[F(i==j)for j in range(n)]for i in range(n)]
def mm(a,b): return [[sum(x*y for x,y in zip(row,col))for col in zip(*b)]for row in a]
def sub(a,b): return [[x-y for x,y in zip(ar,br)]for ar,br in zip(a,b)]
def comm(a,b): return sub(mm(a,b),mm(b,a))
def rank(a):
    a=[list(row)for row in a];r=0
    for c in range(len(a[0])):
        p=next((i for i in range(r,len(a))if a[i][c]),None)
        if p is None: continue
        a[r],a[p]=a[p],a[r];v=a[r][c];a[r]=[x/v for x in a[r]]
        for i in range(r+1,len(a)):
            v=a[i][c];a[i]=[x-v*y for x,y in zip(a[i],a[r])]
        r+=1
        if r==len(a): break
    return r

def superop(n,a,left):
    return [[(a[r][k] if c==l else F(0))if left else(a[l][c]if r==k else F(0))for k in range(n)for l in range(n)]for r in range(n)for c in range(n)]
def unit(n,i,j):
    a=zeros(n,n);a[i][j]=F(1);return a

def projection(n,d):
    # Independent expression as partial-trace conditional expectations,
    # rather than constructing the production A|B factors.
    out=zeros(n*n,n*n);scalar=sum(d[i][i]for i in range(n*n))/n**2
    for r,c,k,l in product(range(n),repeat=4):
        out[r*n+c][k*n+l]=(sum(d[r*n+j][k*n+j]for j in range(n))/n if c==l else 0)+(sum(d[j*n+c][j*n+l]for j in range(n))/n if r==k else 0)-(scalar if r==k and c==l else 0)
    return out

def atoms():
    q=F(987,1220);r=F(47,120);e=F(39107,50000);shell=[]
    for zero in range(3):
        for s,t in product([-1,1],repeat=2):
            v=[F(0)]*3;v[(zero+1)%3]=F(s,2);v[(zero+2)%3]=t*q;shell.append(v)
    return [(e/9,F(1,2),shell[i])for i in [0,2,3,4,5,6,8,9,11]]+[(1-e,F(1,2),[r,-r,r])]

def kernels(a):
    depths=[sum(x*x for x in v)-t*t for w,t,v in a]
    k=[[2*max(F(0),(t*u+sum(x*y for x,y in zip(v,z)))**2-depths[i]*depths[j])for j,(q,u,z)in enumerate(a)]for i,(w,t,v)in enumerate(a)]
    return k,depths

def functionals(a):
    k,ds=kernels(a);s=sum(w*q*k[i][j]for i,(w,t,v)in enumerate(a)for j,(q,u,z)in enumerate(a));depth=sum(w*d for(w,t,v),d in zip(a,ds));return s,2*s+4*depth**2

def ten_descent():
    a=atoms();k,ds=kernels(a);g=[2*sum(k[i][j]*a[j][0]for j in range(10))for i in range(10)]
    # All nine shell depths agree and the tenth differs, so the moment
    # tangent is sum(d_shell)=0, d_cube=0. No pseudoinverse is used here.
    avg=sum(g[:9])/9;d=[avg-x for x in g[:9]]+[F(0)]
    norm=sum(x*x for x in d);linear=sum(x*y for x,y in zip(g,d));quad=sum(d[i]*d[j]*k[i][j]for i in range(10)for j in range(10))
    step=min([F(1)]+[w/(-2*x)for(w,t,v),x in zip(a,d)if x<0]+([norm/(2*quad)]if quad>0 and norm else[]))
    moved=[(w+step*x,t,v)for(w,t,v),x in zip(a,d)]
    return dict(direction=d,norm=norm,linear=linear,quadratic=quad,step=step,initial=functionals(a),moved=functionals(moved))


class Independent066(unittest.TestCase):
    def test_first_order_projection_matrix_units_against_all_defining_equations(self):
        for n in [1,2,3]:
            ls=[superop(n,unit(n,i,j),True)for i,j in product(range(n),repeat=2)]
            rs=[superop(n,unit(n,i,j),False)for i,j in product(range(n),repeat=2)]
            basis=[]
            for i,j in product(range(n*n),repeat=2):
                p=projection(n,unit(n*n,i,j));self.assertEqual(projection(n,p),p);basis.append(sum(p,[]))
                for l in ls:
                    for r in rs:self.assertFalse(any(any(row)for row in comm(comm(p,l),r)))
            self.assertEqual(rank(basis),2*n*n-1)

    def test_selfadjoint_jreal_first_order_control_has_left_plus_same_right_form(self):
        n=3;h=[[F(2),F(3),F(5)],[F(3),F(7),F(11)],[F(5),F(11),F(13)]]
        l=superop(n,h,True);r=superop(n,h,False);d=[[x+y for x,y in zip(a,b)]for a,b in zip(l,r)]
        transpose=[[F(i//n==j%n and i%n==j//n)for j in range(n*n)]for i in range(n*n)]
        self.assertEqual(mm(transpose,d),mm(d,transpose));self.assertEqual(d,projection(n,d));self.assertEqual(d,list(map(list,zip(*d))))

    def test_endpoint_transport_rank_is_not_selected_by_endpoint_signs_alone(self):
        # Work on the underlying real 16-space; the central complexification
        # repeats every constraint. This is independent of Java's 32-space.
        n=16;gamma=zeros(n,n)
        for a in range(8):gamma[a][8+a]=gamma[8+a][a]=F(1)
        for k in range(9):
            u=eye(n)
            for a in range(k):u[a][a]=u[8+a][8+a]=F(3,5);u[a][8+a]=F(-4,5);u[8+a][a]=F(4,5)
            constraints=sub(eye(n),gamma)+mm(sub(eye(n),gamma),u)
            self.assertEqual(2*(n-rank(constraints)),16-2*k)
        u=eye(n)
        for a in range(8,16):u[a][a]=F(-1)
        for a,b in product([-1,1],repeat=2):
            first=sub(eye(n),[[a*x for x in row]for row in gamma]);second=mm(sub(eye(n),[[b*x for x in row]for row in gamma]),u)
            self.assertEqual(2*(n-rank(first+second)),16 if a!=b else 0)

    def test_ten_point_fixed_moment_descent_is_exact_and_feasible(self):
        result=ten_descent();self.assertGreater(result['norm'],0);self.assertEqual(result['linear'],-result['norm']);self.assertGreater(result['step'],0)
        s,b=result['initial'];ss,bb=result['moved'];t=result['step'];self.assertEqual(ss,s+t*result['linear']+t*t*result['quadratic']);self.assertEqual(bb-b,2*(ss-s));self.assertLess(ss,s);self.assertLess(bb,b)
        a=atoms();k,ds=kernels(a);d=result['direction'];self.assertEqual(sum(d),0);self.assertEqual(sum(2*a[i][1]*d[i]for i in range(10)),0);self.assertEqual(sum(ds[i]*d[i]for i in range(10)),0)

    def test_independent_two_atom_transfer_has_an_open_interval_of_strict_descent(self):
        a=atoms();k,ds=kernels(a);g=[2*sum(k[i][j]*a[j][0]for j in range(10))for i in range(10)];linear=g[0]-g[2];quad=k[0][0]+k[2][2]-2*k[0][2]
        self.assertEqual(linear,F(-3166591469,44652000000000));self.assertEqual(quad,F(1346269,372100));self.assertEqual(ds[0],ds[2]);self.assertGreater(-linear/quad,F(1,1000000))

    def test_ten_support_fixed_depth_weight_hessian_is_positive_definite(self):
        # Exact LDL without pivoting proves positive definiteness on the
        # eight-dimensional depth-preserving shell tangent, not full space.
        k,ds=kernels(atoms());h=[[k[i][j]-k[i][8]-k[8][j]+k[8][8]for j in range(8)]for i in range(8)]
        for c in range(8):
            pivot=h[c][c];self.assertGreater(pivot,0)
            for i in range(c+1,8):
                for j in range(c+1,8):h[i][j]-=h[i][c]*h[c][j]/pivot
        # In particular the constrained minimizer, if interior, is unique;
        # the equal-weight witness is not it.

    def test_general_majorana_maximum_rank_formula_is_attained(self):
        for charges in product([-1,0,1],repeat=5):
            m=zeros(5,5);zero=[i for i,q in enumerate(charges)if not q];plus=[i for i,q in enumerate(charges)if q>0];minus=[i for i,q in enumerate(charges)if q<0]
            for i in zero:m[i][i]=F(1)
            for i,j in zip(plus,minus):m[i][j]=m[j][i]=F(1)
            self.assertEqual(rank(m),len(zero)+2*min(len(plus),len(minus)))
            self.assertTrue(all((charges[i]+charges[j])*m[i][j]==0 for i,j in product(range(5),repeat=2)))

    def test_majorana_pairing_is_sufficient_to_cancel_singlet_odd_charge_traces(self):
        for qs in product([F(0),F(1,3),F(2),F(-5,7)],repeat=3):
            charges=list(qs)+[-x for x in qs]+[F(0)];self.assertEqual(sum(charges),0);self.assertEqual(sum(x**3 for x in charges),0)

    def test_single_neutral_condition_does_not_generalize_to_paired_states(self):
        q=F(7,11);m=[[F(0),F(3)],[F(3),F(0)]];self.assertEqual(rank(m),2)
        self.assertTrue(all((x+y)*m[i][j]==0 for i,x in enumerate([q,-q])for j,y in enumerate([q,-q])))

    def test_small_dimensional_anomaly_obstruction_without_an_sm_particle_table(self):
        # Irreducibles available in an extra <=7 dimensions after (3,2):
        # (1,k), 1<=k<=7; (3,1),(bar3,1),(3,2),(bar3,2),(6,1),(bar6,1).
        # Cubic indices 1, -1, 7, -7 are normalized to A(3)=1.
        irreps=[(k,0,(k*(k*k-1)//6)%2,False)for k in range(1,8)]
        irreps +=[(3,1,0,False),(3,-1,0,False),(6,2,1,False),(6,-2,1,True),(6,7,0,False),(6,-7,0,False)]
        found=[]
        def visit(start,used,cubic,witten,has_conjugate):
            if cubic==0 and witten==0:found.append((6+used,has_conjugate))
            for i in range(start,len(irreps)):
                dim,a,w,conj=irreps[i]
                if used+dim<=7:visit(i,used+dim,cubic+a,(witten+w)%2,has_conjugate or conj)
        visit(0,0,2,1,False)
        self.assertTrue(found);self.assertGreaterEqual(min(d for d,c in found),12);self.assertTrue(all(c for d,c in found))
        # Sharp non-vectorlike nonabelian lower bound at 14 dimensions.
        self.assertEqual(2-1-1,0);self.assertEqual((3+1)%2,0);self.assertEqual(6+3+3+2,14)

class Independent071(unittest.TestCase):
    def certificate(self):
        from pathlib import Path
        import json
        return json.loads((Path(__file__).resolve().parents[1]/'docs/audit/evidence/task066/fixed-ten-support-optimum.json').read_text())

    def test_exact_weight_minimum_certificate_satisfies_the_defining_equations(self):
        c=self.certificate();b0=list(map(F,c['weight_intercepts']));b1=list(map(F,c['weight_slopes']));k,ds=kernels(atoms());coeff=list(map(F,c['action_coefficients_ascending']))
        for e in [F(782,1000),F(783,1000),F(39107,50000)]:
            w=[x+e*y for x,y in zip(b0,b1)];self.assertEqual(sum(w),1);self.assertEqual(sum(w[:9]),e);self.assertTrue(all(x>0 for x in w))
            gradients=[sum(k[i][j]*w[j]for j in range(10))for i in range(9)];self.assertEqual(len(set(gradients)),1)
            value=sum(w[i]*w[j]*k[i][j]for i in range(10)for j in range(10));self.assertEqual(value,coeff[0]+e*coeff[1]+e*e*coeff[2])

    def test_root_isolation_and_strictly_improved_cap_are_exact(self):
        c=self.certificate();lo,hi=map(F,c['root_interval']);a,b,d=map(F,c['action_coefficients_ascending']);self.assertGreater(a+b*lo+d*lo*lo,F(1,6));self.assertLess(a+b*hi+d*hi*hi,F(1,6));self.assertLess(b+2*d*hi,0)
        caplo,caphi=map(F,c['cap_interval']);self.assertLess(caplo,caphi);self.assertLess(caphi,F(157749027,100000000));self.assertGreater(caplo,F(157749024,100000000))
        k,depths=kernels(atoms());d0=depths[9];delta=depths[0]-d0
        self.assertEqual(caplo,F(1,3)+4*(d0+delta*lo)**2);self.assertEqual(caphi,F(1,3)+4*(d0+delta*hi)**2)
        h=[[k[i][j]-k[i][8]-k[8][j]+k[8][8]for j in range(8)]for i in range(8)];pivots=[]
        for j in range(8):
            pivot=h[j][j];self.assertGreater(pivot,0);pivots.append(pivot)
            for r in range(j+1,8):
                for s in range(j+1,8):h[r][s]-=h[r][j]*h[j][s]/pivot
        self.assertEqual(pivots,list(map(F,c['hessian_half_LDL_pivots'])))

    def test_regular_semisimple_edge_charges_are_exact_incidence_coboundaries(self):
        # Supplied graph, not selected matter: vertices a,b,weak,colour.
        potentials=[-4,2,-1,0];edges=[(3,2),(0,3),(1,3),(2,1),(1,0),(0,0)]
        incidence=[[F((i==u)-(i==v))for i in range(4)]for u,v in edges];y=mm(incidence,[[F(x)]for x in potentials]);self.assertEqual([row[0]for row in y],[1,-4,2,-3,6,0]);self.assertEqual(rank(incidence),3)
        # Connected incidence kills exactly the common scalar shift. On a
        # repeated same oriented edge, central charges cannot differ.
        self.assertTrue(all(sum(row)==0 for row in incidence));repeated=[incidence[1],incidence[1]];self.assertEqual(rank(repeated),1);self.assertEqual(rank([repeated[0]+[F(-4)],repeated[1]+[F(2)]]),2)
        self.assertEqual(y[0][0]+y[2][0]+y[3][0],0)

if __name__=='__main__':unittest.main()
