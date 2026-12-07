"""Additional exact checks for analytic continuation results (not production).
Run from repository root: python3 docs/audit/evidence/task061/check_continuation.py
"""
from pathlib import Path
import sys,json
from decimal import Decimal,localcontext
ROOT=Path(__file__).resolve().parents[4]
sys.path.insert(0,str(ROOT/'tools'))
from test_task061_independent import F,ten_point,atoms_functionals,pauli,lag
from test_task060_independent import centralizer,mul
OUT=Path(__file__).resolve().parent

checks=[]
for n in [2,3]:
    units=[{(i,j):F(1)}for i in range(n)for j in range(n)]
    fundamental=len(centralizer(units,n));left=[];right=[]
    for i in range(n):
        for j in range(n):
            left.append({(i*n+k,j*n+k):F(1)for k in range(n)})
            right.append({(k*n+j,k*n+i):F(1)for k in range(n)})
    assert all(mul(a,b,n*n)==mul(b,a,n*n)for a in left for b in right)
    both=len(centralizer(left+right,n*n));assert fundamental==both==1
    checks.append({'n':n,'fundamental_commutant_complex_dimension':fundamental,'bimodule_complex_dimension':n*n,'joint_bimodule_commutant_complex_dimension':both,'all_matrix_unit_order_zero_pairs_passed':n**4})
out={'statement':'Full matrix algebra on its fundamental complex module cannot satisfy real order zero for n>1. Minimal faithful complex bimodule has dimension n^2; a nontrivial real-even grading requires multiplicity >=2.','grade':'P4 general module proof; exact independent n=2,3 witnesses','checks':checks,'n64_minimal_bimodule_complex_dimension':4096,'n64_minimal_nontrivially_graded_bimodule_complex_dimension':8192}
(OUT/'spectral-envelope-obstruction.json').write_text(json.dumps(out,indent=2)+'\n')

atoms=ten_point();shell9=[(F(1,9),x,v)for w,x,v in atoms[:9]];atom=[(F(1),atoms[9][1],atoms[9][2])]
A=atoms_functionals(shell9)[0];C=atoms_functionals(atom)[0];X=sum(w*z*lag(pauli(x,v),pauli(y,u))for w,x,v in shell9 for z,y,u in atom)
c,b,a=C,2*(X-C),A-2*X+C
ds=sum(w*(sum(z*z for z in v)-x*x)for w,x,v in shell9);dc=sum(w*(sum(z*z for z in v)-x*x)for w,x,v in atom);dd=ds-dc
S=lambda e:c+b*e+a*e*e
B=lambda e:2*S(e)+4*(dc+dd*e)**2
Bp=lambda e:2*b+4*a*e+8*dd*(dc+dd*e)
lo,hi=F(782131,1000000),F(782132,1000000)
assert S(lo)>F(1,6)>S(hi)
assert a>0 and b+2*a*hi<0
assert Bp(F(3,4))>0 and 4*a+8*dd*dd>0
assert S(F(3,4))>F(1,6) and S(F(1))>F(1,6)
assert F(3,4)<lo<hi<F(39107,50000)<1
for e in [F(0),F(1,2),F(39107,50000),F(1)]:
    explicit=[(e*w,x,v)for w,x,v in shell9]+[((1-e),atom[0][1],atom[0][2])]
    ss,bb=atoms_functionals(explicit);assert ss==S(e) and bb==B(e)
with localcontext()as ctx:
    ctx.prec=60
    def dec(x):return Decimal(x.numerator)/Decimal(x.denominator)
    aa,bb,cc=dec(a),dec(b),dec(c-F(1,6))
    root=(-bb-(bb*bb-4*aa*cc).sqrt())/(2*aa)
    limiting=Decimal(1)/3+4*(dec(dc)+root*dec(dd))**2
    out={'support':'nine shell atoms (indices 0,2,3,4,5,6,8,9,11) and one (r,-r,r) atom','q':'987/1220','r':'47/120','S9':str(A),'S9x':str(X),'Sx':str(C),'action_coefficients':[str(x)for x in [c,b,a]],'shell_depth':str(ds),'single_atom_depth':str(dc),'downward_crossing_root':str(root),'root_rational_isolation':[str(lo),str(hi)],'limiting_cap':str(limiting),'exact_root_isolation_passed':True,'exact_monotonicity_proof_checks_passed':True,'literal_measure_checks':4,'status':'restricted one-parameter family infimum and global transition upper bound only; native rational witness separately tested'}
(OUT/'cfs-ten-family.json').write_text(json.dumps(out,indent=2)+'\n')
# Complex trace, not trace after realification: the latter hides conjugation.
h6=[1,-1,0];h7=[1,0,-1]
cubic_component=8*sum(2*x*x*y for x,y in zip(h6,h7))
assert cubic_component==16
out={'module':'supplied envelope su3, eight complex triplets plus forty singlets','normalization':'H6=diag(1,-1,0), H7=diag(1,0,-1) on each triplet','Tr_H7_anticommutator_H6_H6':cubic_component,'single_left_Weyl_interpretation':'nonzero SU3 cubic gauge anomaly; excluded under this extra interpretation','vectorlike_doubling':'conjugate/opposite-chirality copy cancels, but is not selected by CCDR','not_a_physical_spectrum_derivation':True}
(OUT/'envelope-cubic-invariant.json').write_text(json.dumps(out,indent=2)+'\n')
# Full global kernel on the explicitly assumed representation types. These are
# integer U(1) weights after fixing a period, not charges selected by CCDR.
from math import gcd
kernel_cases=0
for q in range(-2,3):
    for n in range(-3,4):
        for s in range(-3,4):
            if q==n==s==0:continue
            u,d,l,e=-q+s,-q-s,-3*q,6*q-n
            order=gcd(gcd(abs(2*s),abs(3*q+s)),abs(n))
            bound=abs(n) if n else (abs(e) if e else abs(3*u))
            assert bound>0 and order>0 and bound%order==0
            points=[]
            for aa in range(3):
                for bb in range(2):
                    for k in range(bound):
                        t=F(k,bound)
                        phases=[F(aa,3)+F(bb,2)+q*t,-F(aa,3)+u*t,-F(aa,3)+d*t,F(bb,2)+l*t,e*t,n*t]
                        if all(z.denominator==1 for z in phases):points.append((aa,bb,t))
            assert len(points)==order
            assert {z[2]for z in points}=={F(k,order)for k in range(order)}
            kernel_cases+=1
primitive_checks=0
for q in range(-3,4):
    if q==0:continue
    for n in range(-6,7):
        h=gcd(abs(q),abs(n));qq,nn=q//h,n//h
        for sign in [-1,1]:
            ss=sign*(3*qq-nn)
            assert gcd(gcd(abs(2*ss),abs(3*qq+ss)),abs(nn))==gcd(6,abs(nn))
            primitive_checks+=1
out={'assumptions':'All six explicitly supplied Q,U,D,L,E,N representation types; integer U1 weights with chosen period; linear anomaly charges [q,-q+s,-q-s,-3q,6q-n,n]','kernel_order_formula':'gcd(2*s,3*q+s,n)','kernel_type':'cyclic finite kernel for any nonzero charge vector; full U1 if all charges vanish','exact_phase_enumeration_cases':kernel_cases,'primitive_generic_anomaly_free_checks':primitive_checks,'primitive_generic_result':'gcd(q,n)=1 and s=+/- (3q-n) imply kernel order gcd(6,n), hence1,2,3 or6','q_zero_primitive_exception':'kernel trivial','physical_SM_global_group_selected':False}
(OUT/'conditional-global-kernel.json').write_text(json.dumps(out,indent=2)+'\n')
yukawa_cases=0
for q in range(-3,4):
    for n in range(-3,4):
        s=n-3*q;u,d,l,e=-q+s,-q-s,-3*q,6*q-n;h=3*q-n
        assert q+h+u==q-h+d==l-h+e==l+h+n==0
        # For one N, a nonzero bare NN mass is gauge invariant iff n=0.
        assert (2*n==0)==(n==0)
        if n==0:assert [q,u,d,l,e,n]==[q,-4*q,2*q,-3*q,6*q,0]
        yukawa_cases+=1
out={'additional_assumptions':'Assumed Q,U,D,L,E,N types; one supplied scalar H=(1,2)_h and all four Dirac Yukawa monomials QHU,QHcD,LHcE,LHN','selected_linear_anomaly_branch':'s=n-3q, h=3q-n; n remains free','single_N_bare_Majorana_assumption':'A nonzero gauge-invariant bare NN term additionally forces n=0 for a continuous U1, giving charges q*[1,-4,2,-3,6,0]','exact_integer_controls':yukawa_cases,'limitations':'No H, Yukawa monomial, nonzero bare Majorana term, nontrivial q or physical representation is selected by this conditional theorem. Charged scalar mass generation and opposite-charge multi-N pairings change its assumptions.'}
(OUT/'conditional-yukawa-majorana.json').write_text(json.dumps(out,indent=2)+'\n')
print('PASS: spectral obstruction; exact ten-family polynomial/root/cap; cubic invariant16; conditional global-kernel congruences ('+str(kernel_cases)+' cases).')
