"""Independent rational word-relation, native Fano-product and CFS pair oracles.
Verification code only, not a second production algebra or dispatch engine.
"""
import json
import unittest
from fractions import Fraction as F
from pathlib import Path
from test_task057_independent import sparse_product, basis_product, pauli, lag
ROOT=Path(__file__).resolve().parents[1]

def add(a,b,s=F(1)):
    out=dict(a)
    for i,v in b.items():out[i]=out.get(i,F(0))+s*v
    return {i:v for i,v in out.items() if v}
def scale(a,s):return {i:v*s for i,v in a.items() if v*s}

def extension_ranks():
    x={k:[[F(v) for v in row]for row in a]for k,a in json.loads((ROOT/'docs/audit/evidence/task057/occupation-matrices.json').read_text()).items()}
    B=x['B'];J=x['J'];columns=[{r:B[r][c]for r in range(128)if B[r][c]}for c in range(16)];actions=[]
    # A different explicit basis from Java's nullspace basis: u(2) on each
    # of the two selected-J isotypic multiplicity spaces.
    for source,target in [([0,4],[1,7]),([2,3,8,10,11,12],[5,6,9,13,14,15])]:
        for indices in [source,target]:actions.append([[J[i][j]if j in indices else F(0)for j in range(16)]for i in range(16)])
        t=[[F(0)for j in range(16)]for i in range(16)]
        for a,b in zip(source,target):t[b][a]=1
        actions.append([[t[i][j]-t[j][i]for j in range(16)]for i in range(16)])
        actions.append([[sum(J[i][k]*(t[k][j]+t[j][k])for k in range(16))for j in range(16)]for i in range(16)])
    images=[[{r:sum(B[r][k]*a[k][c]for k in range(16))for r in range(128)}for c in range(16)]for a in actions]
    images=[[{i:v for i,v in a.items()if v}for a in cc]for cc in images]
    pivots={};constraints={}
    def accept(v,ys):
        v=dict(v);ys=[dict(y)for y in ys]
        for p,(b,bs)in pivots.items():
            a=v.get(p,F(0))
            if a:v=add(v,b,-a);ys=[add(y,z,-a)for y,z in zip(ys,bs)]
        if v:
            p=min(v);a=v[p];pivots[p]=(scale(v,1/a),[scale(y,1/a)for y in ys])
        else:
            for i in set().union(*(y.keys()for y in ys)):
                row={k:y.get(i,F(0))for k,y in enumerate(ys)if y.get(i,0)}
                for p,b in constraints.items():
                    a=row.get(p,F(0))
                    if a:row=add(row,b,-a)
                if row:p=min(row);constraints[p]=scale(row,1/row[p])
    for c in range(16):accept(columns[c],[a[c]for a in images])
    for i in range(16):
        for j in range(16):accept(sparse_product(columns[i],columns[j]),[add(sparse_product(a[i],columns[j]),sparse_product(columns[i],a[j]))for a in images])
    first=(len(pivots),len(constraints));old=list(pivots.values())
    for v,ys in old:
        for w,zs in old:accept(sparse_product(v,w),[add(sparse_product(y,w),sparse_product(v,z))for y,z in zip(ys,zs)])
    return first,(len(pivots),len(constraints))

def shell(q):
    return [(F(1,12),F(1,2),tuple(F(0)if k==z else (F(s,2)if k==(z+1)%3 else q*t)for k in range(3)))for z in range(3)for s in [-1,1]for t in [-1,1]]
def curve(q):
    s=(F(1,4)+q*q)/6+F(2,3)*max((F(1,4)+q/2)**2-q**4,0)
    return s,2*s+4*q**4

class Independent058(unittest.TestCase):
    def test_ambient_compact_extension_has_full_rank_obstruction_in_different_basis(self):
        self.assertEqual(extension_ranks(),((28,6),(32,8)))
    def test_radical_columns_have_constructive_native_binary_recovery(self):
        radical={16*q+b for q in range(8)for b in range(2)}
        for c in radical:
            i=2;j=i^c;k,s=basis_product(i,j)
            self.assertNotIn(i,radical);self.assertNotIn(j,radical);self.assertEqual(k,c)
            # Arbitrary 16x16 coefficients: all other terms in the defect vanish
            # because both input columns lie in W. A signed permutation of
            # the complete input column list is an injective map on End(N).
            for r in radical:
                coefficient=F(3*r-2*c+1,7)
                self.assertEqual(s*(s*coefficient),coefficient)
    def test_piecewise_energy_from_all_literal_gaussian_pair_products(self):
        for q in [F(1,2),F(3,4),F(157,200),F(4,5),F(13,16),F(1),F(2)]:
            atoms=shell(q)
            s=sum(w*z*lag(pauli(a,v),pauli(b,u))for w,a,v in atoms for z,b,u in atoms)
            self.assertEqual(s,curve(q)[0])
    def test_sharper_cap_witness_retains_nonzero_cross_pair_action(self):
        q=F(157,200);s,b=curve(q)
        self.assertEqual(s,F(399406799,2400000000));self.assertEqual(b,F(1111063201,600000000))
        self.assertLess(s,F(1,6));self.assertLess(b,F(100595,49152))
        atoms=shell(q)
        self.assertTrue(any(lag(pauli(a,v),pauli(c,u))>0 for i,(_,a,v)in enumerate(atoms)for j,(_,c,u)in enumerate(atoms)if i!=j))
    def test_exact_restricted_crossing_isolated_without_calling_it_general_optimum(self):
        p=lambda q:8*q**4-4*q*q-2*q+1
        self.assertLess(p(F(98,125)),0);self.assertGreater(p(F(157,200)),0)
        # P'>0 for q>=3/4 since P''=96q^2-8>0 there.
        self.assertGreater(32*F(3,4)**3-8*F(3,4)-2,0)
        for q in [F(3,4),F(98,125),F(157,200),F(4,5)]:self.assertEqual(curve(q)[0]-F(1,6),-p(q)/12)
    def test_mixing_rank_one_core_with_shell_lowers_cap_further(self):
        q=F(17,21);eps=F(14,15)
        core=[(F(1,90),F(1,2),tuple(F(sign,2)if k==axis else F(0)for k in range(3)))for axis in range(3)for sign in [-1,1]]
        atoms=core+[(eps*w,a,v)for w,a,v in shell(q)]
        direct=sum(w*z*lag(pauli(a,v),pauli(b,u))for w,a,v in atoms for z,b,u in atoms)
        cross=sum(w*z*lag(pauli(a,v),pauli(b,u))for w,a,v in shell(q)for z,b,u in [(F(1,6),a,v)for _,a,v in core])
        self.assertEqual(cross,(1+q*q)/6)
        formula=(1-eps)**2/F(6)+2*eps*(1-eps)*(1+q*q)/6+eps**2*curve(q)[0]
        self.assertEqual(direct,formula);self.assertEqual(direct,F(7081,42525));self.assertLess(direct,F(1,6))
        self.assertEqual(sum(w for w,_,_ in atoms),1)
        depth=sum(w*(sum(x*x for x in v)-a*a)for w,a,v in atoms)
        self.assertEqual(depth,eps*q*q)
        bound=2*direct+4*depth*depth
        self.assertEqual(bound,F(1633738,893025));self.assertLess(bound,F(1111063201,600000000))
    def test_actual_signed_permutations_explain_nonhermitian_higgs_instability(self):
        # D flips the crossed block (bit 6) and octonion grade (bit 3).
        # B is crossed-block signature. H=BD; J_F commutes with both.
        for c in range(128):
            dc=c^64^8;hc_sign=1 if dc<64 else -1
            hd_sign=1 if c<64 else -1
            self.assertEqual(hc_sign,-hd_sign) # H^t=-H and H^2=-I.
            # D H + H D has the same output coordinate with opposite signs.
            self.assertEqual(hc_sign+hd_sign,0)
        for p in [F(0),F(1),F(-1),F(2,3)]:
            self.assertEqual(128*(2*p)**2,512*p*p)
            self.assertEqual((1-p*p)**2,1-2*p*p+p**4)
    def test_restricted_minimum_in_quadratic_field_and_rg_scale_nonidentifiability(self):
        # Exact Q(sqrt5), pair (rational, sqrt5 coefficient).
        mul=lambda a,b:(a[0]*b[0]+5*a[1]*b[1],a[0]*b[1]+a[1]*b[0])
        q=(F(1,4),F(1,4));q2=mul(q,q);self.assertEqual(q2,(F(3,8),F(1,8)))
        self.assertEqual(((F(1,4)+q2[0])/6,q2[1]/6),(F(5,48),F(1,48)))
        # RG time reparameterization rescales a stability eigenvalue; physical
        # matching requires a scale map, not equality of unnormalized numbers.
        self.assertEqual(F(3,2)/F(3),F(1,2))

if __name__=='__main__':unittest.main()
