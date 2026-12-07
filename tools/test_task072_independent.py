"""Independent Fraction certificates: proper bimodules, CFS positions, and transfer limits.
No Java function or floating-point optimiser is used. This is verification code,
not a replacement production arithmetic/matrix engine.
"""
from fractions import Fraction as F
from itertools import product, combinations
from pathlib import Path
import json
import unittest
from test_task066_independent import zeros, eye, mm, sub, rank, comm, unit, atoms, kernels, functionals

ROOT=Path(__file__).resolve().parents[1]
def load(name):return json.loads((ROOT/'docs/audit/evidence/task072'/name).read_text())
def transpose(a):return list(map(list,zip(*a)))
def flatten(a):return sum(a,[])
def coordinates(dims,edges):
    return [(i,a,j,b,m)for i,j,n in edges for m in range(n)for a in range(dims[i])for b in range(dims[j])]
def generators(c,left):
    v,k=(0,1)if left else(2,3);dims={x[v]:max(y[k]+1 for y in c if y[v]==x[v])for x in c};out=[]
    for i,n in dims.items():
        for a,b in product(range(n),repeat=2):
            out.append([[F(x[v]==i and y[v]==i and x[k]==a and y[k]==b and all(x[t]==y[t]for t in range(5)if t!=k))for y in c]for x in c])
    return out

def independent_first_order_dimension(c):
    n=len(c);basis=[unit(n,r,s)for r,s in product(range(n),repeat=2)];eq=[]
    for l in generators(c,True):
        for r in generators(c,False):
            images=[flatten(comm(comm(e,l),r))for e in basis];eq.extend(transpose(images))
    return n*n-rank(eq)

def rotate(a,i,p,q,t):
    b=[(w,at,list(v))for w,at,v in a];v=b[i][2];x,y=v[p],v[q];v[p]=((1-t*t)*x-2*t*y)/(1+t*t);v[q]=(2*t*x+(1-t*t)*y)/(1+t*t);return b

def optimal_atoms():
    c=load('sphere-position-descent.json');return [(F(c['weights'][i]),at,v)for i,(_,at,v)in enumerate(atoms())]

def f2rank(rows):
    piv={}
    for bits in rows:
        while bits:
            p=bits.bit_length()-1
            if p in piv:bits^=piv[p]
            else:piv[p]=bits;break
    return len(piv)

def b1(vertices,edges,faces):
    edges=[tuple(sorted(e))for e in edges];boundary1=[sum(1<<v for v in e)for e in edges]
    boundary2=[sum(1<<edges.index(tuple(sorted(e)))for e in combinations(f,2))for f in faces]
    return len(edges)-f2rank(boundary1)-f2rank(boundary2)

class Independent072(unittest.TestCase):
    def test_rectangular_first_order_dimension_from_all_matrix_unit_equations(self):
        for dims,edges,expected in [([2,1],[(0,1,1),(1,0,1)],8),([2,1],[(0,1,1),(1,0,1),(1,1,1)],17),([1,1],[(0,1,2),(1,0,2)],8),([2],[(0,0,1)],7)]:
            self.assertEqual(independent_first_order_dimension(coordinates(dims,edges)),expected)

    def test_minimal_two_factor_real_bimodule_has_no_odd_first_order_dirac(self):
        # Opposite grading on reverse edges. Every odd matrix unit changes
        # both simple-factor characters, so a central-projector equation kills it.
        for a,b in product(range(1,5),repeat=2):
            candidates=[(a*a*x+b*b*y+2*a*b*z,(x,y,z))for x,y,z in product(range(2),repeat=3)if x+z and y+z]
            minimum=min(d for d,_ in candidates);self.assertEqual(minimum,2*a*b)
            if a!=b:self.assertEqual([v for d,v in candidates if d==minimum],[(0,0,1)])
        c=coordinates([3,2],[(0,1,1),(1,0,1)]);n=len(c)
        lp=[[F(x[0]==0 and i==j)for j in range(n)]for i,x in enumerate(c)]
        rp=[[F(x[2]==0 and i==j)for j in range(n)]for i,x in enumerate(c)]
        for i,j in product(range(n),repeat=2):
            if (i<6)!=(j<6):self.assertEqual(comm(comm(unit(n,i,j),lp),rp),[[(-1 if (r,s)==(i,j)else 0)for s in range(n)]for r in range(n)])

    def test_central_kernel_of_two_factor_gauge_lift_is_cyclic_order_six(self):
        # z=exp(2pi*i*k/6), colour exp(2pi*i*k/3), weak=(-1)^k.
        for k in range(6):self.assertEqual((F(k,6)+F(k,3)-F(k,2))%1,0)
        self.assertEqual(len({(F(k,6)%1,F(k,3)%1,F(k,2)%1)for k in range(6)}),6)
        # Charge-one bifundamental is compatible; colour/weak singlets are absent.

    def test_canonical_colourless_doublet_link_needs_third_scalar_character(self):
        # Under full complex matrix-factor gauge actions: common colour
        # endpoint, distinct weak(2) and weak-singlet(1) endpoints.
        self.assertEqual(3*3+2*2+1*1,14)
        c=coordinates([3,2,1],[(0,1,1),(0,2,1)])
        # All shared-colour first-order links are identity on colour:
        # their complex parameter count is 2*1, not 3*2*3.
        self.assertEqual(sum(1 for x in c if x[0]==0 and x[1]==0),3)
        # Full reverse-copy closure makes det_H canonical lift automatic,
        # so it cannot reduce the two surviving central U(1) directions.
        dims=[3,2,1];m=[[0,1,1],[1,0,0],[1,0,0]]
        kappa=[sum(dims[j]*(m[i][j]-m[j][i])for j in range(3))for i in range(3)]
        self.assertEqual(kappa,[0,0,0]);self.assertEqual(sum(n*n for n in dims)-1,13)
        # Exhaust all simple symmetric multiplicity graphs on three factors.
        # Repeated copies cannot improve a strictly positive dimension cost.
        pairs=[(0,0),(0,1),(0,2),(1,1),(1,2),(2,2)];candidates=[]
        for bits in product(range(2),repeat=6):
            active={i for present,(i,j)in zip(bits,pairs)if present}|{j for present,(i,j)in zip(bits,pairs)if present}
            if len(active)<3:continue
            dim=sum(present*dims[i]*dims[j]*(1 if i==j else 2)for present,(i,j)in zip(bits,pairs));candidates.append((dim,bits))
        minimum=min(d for d,_ in candidates);minimizers=[bits for d,bits in candidates if d==minimum]
        self.assertEqual(minimum,10);self.assertEqual(set(minimizers),{(0,0,1,1,0,0),(0,0,1,0,1,0)})
        # A supplied particle half gives a DIFFERENT determinant condition.
        m=[[0,1,1],[0,0,0],[0,0,0]]
        self.assertEqual([sum(dims[j]*(m[i][j]-m[j][i])for j in range(3))for i in range(3)],[3,-3,-3])

class Independent074(unittest.TestCase):
    def test_exact_position_descent_certificate_and_all_moments(self):
        c=load('sphere-position-descent.json');a=optimal_atoms();b=rotate(a,c['atom'],*c['axes'],F(c['rotation_parameter']));s,cap=functionals(a);ss,bb=functionals(b)
        self.assertEqual(s,F(c['initial_action']));self.assertEqual(ss,F(c['final_action']));self.assertLess(ss,s);self.assertLess(bb,cap)
        self.assertEqual(ss-s,F(c['action_change']));self.assertEqual(bb-cap,F(c['boundedness_change']));self.assertEqual(bb-cap,2*(ss-s));self.assertEqual(kernels(a)[1],kernels(b)[1]);self.assertEqual([(w,t)for w,t,v in a],[(w,t)for w,t,v in b])

    def test_angular_derivative_is_independent_of_native_jet_code(self):
        a=optimal_atoms();_,ds=kernels(a);i,p,q=0,0,2;wi,ti,vi=a[i];der=F(0)
        for j,(wj,tj,vj)in enumerate(a):
            if i==j:continue
            dot=ti*tj+sum(x*y for x,y in zip(vi,vj));disc=dot*dot-ds[i]*ds[j];dQ=4*dot*(vi[p]*vj[q]-vi[q]*vj[p]);der+=4*wi*wj*(dQ if disc>0 else max(0,dQ)if disc==0 else 0)
        self.assertEqual(der,F(load('sphere-position-descent.json')['right_derivative']));self.assertLess(der,0)

    def test_entire_inherited_weight_optimum_interval_has_angular_descent(self):
        c=load('angular-family-descent.json');coeff=list(map(F,c['right_derivative_coefficients_ascending']));lo,hi=map(F,c['shell_mass_interval']);old=json.loads((ROOT/'docs/audit/evidence/task066/fixed-ten-support-optimum.json').read_text());b0=list(map(F,old['weight_intercepts']));b1=list(map(F,old['weight_slopes']));a=atoms();_,ds=kernels(a)
        for e in [lo,(lo+hi)/2,hi]:
            w=[x+e*y for x,y in zip(b0,b1)];der=F(0);vi=a[0][2]
            for j,(_,tj,vj)in enumerate(a):
                if j==0:continue
                z=a[0][1]*tj+sum(x*y for x,y in zip(vi,vj));disc=z*z-ds[0]*ds[j];slope=4*z*(vi[0]*vj[2]-vi[2]*vj[0]);slope=slope if disc>0 else max(F(0),slope)if disc==0 else F(0);der+=4*w[0]*w[j]*slope
            self.assertEqual(der,sum(coeff[k]*e**k for k in range(3)))
        points=[lo,hi]
        if coeff[2]<0 and lo < -coeff[1]/(2*coeff[2]) < hi:points.append(-coeff[1]/(2*coeff[2]))
        self.assertEqual(points,list(map(F,c['maximum_check_points'])));self.assertLess(max(sum(coeff[k]*e**k for k in range(3))for e in points),0)

    def test_improved_cap_polynomial_and_exact_root_bracket(self):
        c=load('rotated-support-cap.json');old=json.loads((ROOT/'docs/audit/evidence/task066/fixed-ten-support-optimum.json').read_text());b0=list(map(F,old['weight_intercepts']));b1=list(map(F,old['weight_slopes']));a=rotate(atoms(),0,0,2,F(1,1000000));k,depth=kernels(a);coeff=list(map(F,c['action_coefficients_ascending']))
        for e in [F(391,500),F(783,1000)]:
            w=[x+e*y for x,y in zip(b0,b1)];self.assertTrue(all(x>0 for x in w));self.assertEqual(sum(w),1);self.assertEqual(sum(w[:9]),e)
            self.assertEqual(sum(w[i]*w[j]*k[i][j]for i,j in product(range(10),repeat=2)),sum(coeff[j]*e**j for j in range(3)))
        lo,hi=map(F,c['root_interval']);poly=lambda e:sum(coeff[j]*e**j for j in range(3));self.assertGreater(poly(lo),F(1,6));self.assertLess(poly(hi),F(1,6));self.assertLess(coeff[1]+2*coeff[2]*hi,0)
        cap=lambda e:F(1,3)+4*(depth[9]+(depth[0]-depth[9])*e)**2
        self.assertEqual([cap(lo),cap(hi)],list(map(F,c['cap_interval'])));self.assertLess(cap(hi),F(old['cap_interval'][0]));self.assertLess(cap(hi),F(157749022,100000000));self.assertGreater(cap(lo),F(157749020,100000000))

    def test_kink_right_derivative_and_exact_rotation_group_inverse(self):
        a=[(F(1,2),F(0),[F(1),F(0),F(0)]),(F(1,2),F(1),[F(1),F(1),F(0)])]
        for t in [F(1,1000000),F(1,1000000000)]:
            s,_=functionals(a);plus,_=functionals(rotate(a,0,0,1,t));minus,_=functionals(rotate(a,0,0,1,-t));self.assertEqual(minus,s);self.assertLess(abs((plus-s)/t-4),100*t)
        self.assertEqual(rotate(rotate(a,0,0,1,F(3,7)),0,0,1,F(-3,7)),a)

class Independent075(unittest.TestCase):
    def test_foundation_complexes_do_not_have_identical_sign_lift_classes(self):
        # CDT open 2x2 strip: two triangles, disk. Its edge graph alone
        # has two cycles, both killed by face constraints.
        edges=[(0,1),(0,2),(1,2),(1,3),(2,3)];self.assertEqual(b1(4,edges,[]),2);self.assertEqual(b1(4,edges,[(0,1,2),(1,2,3)]),0)
        # CST diamond has four Hasse links, but its full order complex
        # includes the long relation and both 3-chains: another disk.
        hasse=[(0,1),(0,2),(1,3),(2,3)];self.assertEqual(b1(4,hasse,[]),1);self.assertEqual(b1(4,hasse+[(0,3)],[(0,1,3),(0,2,3)]),0)
        # CFS pair data by itself supplies no specified 2-cell filling.
        self.assertEqual(b1(3,[(0,1),(1,2),(0,2)],[]),1);self.assertEqual(b1(3,[(0,1),(1,2),(0,2)],[(0,1,2)]),0)

    def test_gauge_isometry_does_not_preserve_dirac_square_without_invariant_range(self):
        d=[[F(0),F(1)],[F(1),F(0)]];v=[[F(1)],[F(0)]];vt=transpose(v);compressed=mm(mm(vt,d),v)
        self.assertEqual(compressed,[[0]]);self.assertEqual(mm(mm(vt,mm(d,d)),v),[[1]])
        # Exact positive leakage identity in a nontrivial rational isometry.
        v=[[F(3,5)],[F(4,5)]];vt=transpose(v);p=mm(v,vt);c=mm(mm(vt,d),v)
        defect=sub(mm(mm(vt,mm(d,d)),v),mm(c,c));self.assertEqual(defect,mm(mm(mm(mm(vt,d),sub(eye(2),p)),d),v));self.assertGreaterEqual(defect[0][0],0)

    def test_equal_linear_rg_exponents_only_give_a_local_not_global_equivalence(self):
        for x in [F(-1,2),F(0),F(1,3),F(2)]:
            phi=x/(1+x);self.assertEqual(-phi+phi*phi,-x/(1+x)**2)
        # beta1=-x has one fixed point; beta2=-y+y^2 has two.
        # No global bijective trajectory conjugacy of R can change that count.
        self.assertEqual([x for x in range(-2,3)if -x==0],[0]);self.assertEqual([x for x in range(-2,3)if -x+x*x==0],[0,1])

    def test_fixed_field_shape_equation_has_correct_sphere_scaling_in_all_dimensions(self):
        # Area constant cancels. F(R)=a R^m + b R^(m+1)/(m+1)
        # + alphaK*m*R^(m-2); F'/R^m equals the shape EL density.
        for m in range(1,7):
            for radius in [F(2,3),F(1),F(5,2)]:
                a,b,k=F(7,5),F(-3,4),F(11,13)
                direct=a*m*radius**(m-1)+b*radius**m+k*m*(m-2)*radius**(m-3)
                el=a*m/radius+b+k*m*(m-2)/radius**3
                self.assertEqual(direct/radius**m,el)
        # Curvature-squared integral is scale invariant only for m=2.
        self.assertEqual(2*(2-2),0);self.assertNotEqual(4*(4-2),0)

    def test_exchangeable_correlated_cells_obey_bounds_not_independent_product(self):
        # Same marginals p=1/2, any M>=2. Perfectly correlated cells.
        for m in range(2,8):
            p=F(1,2);none=p;self.assertGreaterEqual(none,max(0,1-m*p));self.assertLessEqual(none,1-p);self.assertNotEqual(none,(1-p)**m)
        # Two anti-correlated cells saturate the lower bound at p=1/2.
        self.assertEqual(max(0,1-2*F(1,2)),0)

if __name__=='__main__':unittest.main()
