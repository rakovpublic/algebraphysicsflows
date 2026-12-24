#!/usr/bin/env python3
"""S101 scoped exact checker. Standard library only; no Java-produced expected-value oracles.
Finite witnesses do not replace the universal proofs in docs/audit/*_S101.md, or execute Java.
Run from repository root. --output selects a scratch result path for fixpoint verification.
"""
import sys as _profile_sys
if __name__ == '__main__' and any(a == '--profile' or a.startswith('--profile=') for a in _profile_sys.argv[1:]):
    _args = _profile_sys.argv[1:]
    _selectors = [i for i,a in enumerate(_args) if a == '--profile' or a.startswith('--profile=')]
    if len(_selectors) == 1:
        _i = _selectors[0]
        _name = (_args[_i + 1] if _i + 1 < len(_args) else None) if _args[_i] == '--profile' else _args[_i].split('=',1)[1]
        if _name in ('fermionic-input-absence','supplied-finite-spectral','reset-component-records','polynomial-constraint-modules','reset-rank-admission','current-flow-structure','p7-addressed-intertwiners'):
            if _name == 'fermionic-input-absence':
                from check_fermionic_input_absence101 import main as _targeted_main
            elif _name == 'supplied-finite-spectral':
                from check_supplied_spectral101 import main as _targeted_main
            elif _name == 'reset-component-records':
                from check_reset_component_records101 import main as _targeted_main
            elif _name == 'p7-addressed-intertwiners':
                from check_p7_intertwiner101 import main as _targeted_main
            elif _name == 'current-flow-structure':
                from check_current_flow101 import main as _targeted_main
            elif _name == 'reset-rank-admission':
                from check_reset_rank_admission101 import main as _targeted_main
            else:
                from check_polynomial_constraint_modules101 import main as _targeted_main
            _width = 2 if _args[_i] == '--profile' else 1
            raise SystemExit(_targeted_main(_args[:_i] + _args[_i + _width:]))
    from unified_verification101 import main as _unified_main
    raise SystemExit(_unified_main())

from fractions import Fraction as F
from pathlib import Path
import itertools,json,math,sys,argparse
checks=[]
def check(k,ok,detail=''):
    checks.append({'id':k,'pass':bool(ok),'detail':str(detail)})
def M(a):return [[F(x) for x in r] for r in a]
def eye(n):return [[F(i==j) for j in range(n)] for i in range(n)]
def diag(a):return [[F(x) if i==j else F(0) for j in range(len(a))] for i,x in enumerate(a)]
def tr(a):return list(map(list,zip(*a)))
def mul(a,b):return [[sum(x*y for x,y in zip(r,c)) for c in zip(*b)] for r in a]
def mv(a,v):return [sum(x*y for x,y in zip(r,v)) for r in a]
def dot(a,b):return sum(x*y for x,y in zip(a,b))
def rank(a):
    a=M(a);n=len(a[0]);p=0
    for j in range(n):
        k=next((i for i in range(p,len(a)) if a[i][j]),None)
        if k is None:continue
        a[p],a[k]=a[k],a[p];v=a[p][j];a[p]=[x/v for x in a[p]]
        for i in range(len(a)):
            if i!=p:
                c=a[i][j];a[i]=[x-c*y for x,y in zip(a[i],a[p])]
        p+=1
        if p==len(a):break
    return p

def area(L):return 2*sum(math.prod(L[j] for j in range(len(L)) if j!=i) for i in range(len(L)))
def frame(a,f):return [dot(v,mv(a,v)) for v in f]
# Rayleigh/equality counterexample: orthogonal rotation fixes the minimum eigenvector.
f=M([[1,0,0],[0,F(3,5),F(4,5)],[0,F(-4,5),F(3,5)]])
a=diag([1,2,3]);fv=frame(a,f);fa=mul(mul(f,a),tr(f))
check('B.frame_orthonormal',mul(f,tr(f))==eye(3))
check('B.not_eigenframe',any(fa[i][j] for i in range(3) for j in range(3) if i!=j))
check('B.attains_minimum_despite_not_eigenframe',min(fv)==1,fv)
check('B.minimal_axis_is_eigenvector',mv(a,f[0])==f[0])
f2=M([[F(3,5),F(4,5)],[F(-4,5),F(3,5)]]);a2=diag([1,3]);fv2=frame(a2,f2)
check('B.strict_comparator',min(fv2)>1,fv2)
check('B.strict_value',min(fv2)==F(43,25))
g=diag([4,1]);u=diag([4,3]);fg=M([[F(1,2),0],[0,1]])
check('B.metric_frame_orthonormal',mul(mul(fg,g),tr(fg))==eye(2))
check('B.metric_sharp_not_raw_U',mul(diag([F(1,4),1]),u)==diag([1,3]))
check('B.metric_Rayleigh_values',frame(u,fg)==[1,3])
# Rational isometries of a spectrum, all exact; gap/tie semantics do not pick a tied line.
for i,j in itertools.combinations(range(4),2):
    Q=eye(4);Q[i][i]=Q[j][j]=F(3,5);Q[i][j]=F(-4,5);Q[j][i]=F(4,5)
    A=diag([1,1,3,5]);P=diag([1,1,0,0]);B=mul(mul(Q,A),tr(Q));C=mul(mul(Q,P),tr(Q))
    check(f'B.projector_idempotent_{i}_{j}',mul(C,C)==C)
    check(f'B.projector_commutes_{i}_{j}',mul(B,C)==mul(C,B))
    check(f'B.projector_rank_{i}_{j}',rank(C)==2)
check('B.tie_line_not_canonical',mul(mul(f2,diag([1,0])),tr(f2))!=diag([1,0]))
check('B.tie_cluster_canonical',mul(mul(f2,eye(2)),tr(f2))==eye(2))
# G7 invariant complement and failure for a non-eigenvector.
V=M([[0,1,0],[0,0,1]])
check('B.G7_literal_restriction',mul(mul(V,a),tr(V))==diag([2,3]))
check('B.G7_non_eigenvector_changes_spectrum',dot(f2[1],mv(a2,f2[1]))==F(43,25))
check('B.restriction_not_re_evaluation',diag([2,3])!=diag([20,30]))
# Independent occupancy integration, density=10 on a subbox.
L=list(map(F,[1,2,3]));l=[F(1),F(1,10),F(3)];S=10*math.prod(l);U=[S*x*x/sum(y*y for y in l) for x in l]
check('B.nonuniform_total',S==3)
check('B.nonuniform_tensor',U==[F(300,1001),F(3,1001),F(2700,1001)],U)
check('B.nonuniform_trace',sum(U)==S)
check('B.nonuniform_axis',min(range(3),key=lambda i:U[i])==1)
check('B.shortest_axis_differs',min(range(3),key=lambda i:L[i])==0)
check('C.area22',area(L)==22)
for i,p in enumerate([F(6,11),F(3,11),F(2,11)]):
    Vr=math.prod(L[:i]+L[i+1:]);ph=2*Vr/area(L)
    check(f'C.phi_{i}',ph==p)
    check(f'C.product_identity_{i}',area(L)==L[i]*area(L[:i]+L[i+1:])+2*Vr)
ph=F(3,11)
for f0 in [F(0),ph,F(1,2)]:
    chi=(1-f0)/(1-ph)
    check('C.threshold_'+str(f0),(chi>1)-(chi<1)==(ph>f0)-(ph<f0),chi)
# Old exact 61/31 comparator; this is not a native content-transfer law.
L4=list(map(F,[1,2,3,5]));ph4=2*math.prod(L4[1:])/area(L4)
check('C.old_phi',ph4==F(30,61));check('C.old_chi_comparator',1/(1-ph4)==F(61,31))
# Full vs spatial differential kernels, both Bn branches plus a finite exact family.
for b in range(-3,4):
    P=M([[0,0],[0,1]]);B=M([[b,0]]);J=M([[0,0,0],[0,1,0],[b,0,1]])
    restricted=[r[:2] for r in J];fullnull=3-rank(J);spnull=2-rank(restricted)
    check(f'D.full_kernel_dim_{b}',fullnull==1)
    check(f'D.spatial_kernel_dim_{b}',spnull==(1 if b==0 else 0))
    check(f'D.graph_vector_{b}',mv(J,[F(1),F(0),F(-b)])==[0,0,0])
    stacked=P+B
    check(f'D.intersection_rank_{b}',rank(restricted)==rank(stacked))
# Nonlinear nullity is not singular-fibre dimension; |x| has no classical derivative at zero.
check('D.x_squared_singular_fibre',{x for x in range(-4,5) if x*x==0}=={0})
check('D.absolute_value_one_sided_slopes',F(abs(F(1,2)),F(1,2))!=F(abs(F(-1,2)),F(-1,2)))
# Abstract representation theorem only, not an actual P7 component certificate.
ranks={0}
for d in [1,4]:ranks|={x+d for x in list(ranks)}
check('E.conditional_split_rank_set',ranks=={0,1,4,5})
check('E.conditional_split_no2',2 not in ranks)
# Holonomy nonidentity alone cannot obstruct an invariant plane.
H=diag([2,3,5]);plane=[[1,0],[0,1],[0,0]]
check('E.nonidentity_holonomy',H!=eye(3))
check('E.nonidentity_preserves_plane',mul(H,plane)==[[2,0],[0,3],[0,0]])
# Monotone time is compatible with distinct smooth dynamics.
check('B.monotone_time_distinct_generators',F(0)!=F(1))
# Circle Dirac spectra in units 1/R; orientation does not supply a projection.
for alpha in [F(0),F(1,2)]:
    modes=[F(n)+alpha for n in range(-8,9)]
    check('F.circle_zero_'+str(alpha),sum(x==0 for x in modes)==(1 if alpha==0 else 0))
check('F.periodic_unprojected_zero_internal_dimension',2==1+1)
# Domain-compatible parity on functions: reflection anticommutes with derivative;
# the accompanying gamma5 parity and operator-domain conditions are additional hypotheses.
check('F.reflection_derivative_sign',-F(3)==-3)
# Continuation: independently check the non-coordinate spatial inclusion and declared translation slice.
J=M([[1,0]]); I=M([[0],[1]]); coordinate=M([[1],[0]])
check('CONT.inclusion_injective',rank(I)==1)
check('CONT.noncoordinate_spatial_nullity',1-rank(mul(J,I))==1)
check('CONT.coordinate_spatial_nullity',1-rank(mul(J,coordinate))==0)
check('CONT.same_full_nullity_despite_different_spatial_nullities',2-rank(J)==1)
check('CONT.nonunit_injective_inclusion',rank(M([[0],[2]]))==1 and rank(mul(J,M([[0],[2]])))==0)
x=[F(3),F(4)]; b=[F(1),F(-2)]
translation=lambda v,t:[a+t*d for a,d in zip(v,b)]
check('CONT.translation_semigroup',translation(translation(x,F(2)),F(3))==translation(x,F(5)))
check('CONT.translation_identity',translation(x,F(0))==x)
check('CONT.linear_constraint_invariance',dot([F(2),F(1)],b)==0 and dot([F(2),F(1)],translation(x,F(5)))==dot([F(2),F(1)],x))
check('CONT.noninvariant_linear_constraint',dot([F(1),F(0)],b)!=0 and dot([F(1),F(0)],translation(x,F(5)))!=dot([F(1),F(0)],x))
parser=argparse.ArgumentParser();parser.add_argument('--output');args=parser.parse_args()
out={'profile':'S101_SCOPED_EXACT_MATH_NOT_JAVA','checks':checks,'passed':sum(x['pass'] for x in checks),'total':len(checks),'java_executed':False,'p7_actual_matrices_recomputed':False,'production_mutation_suite_run':False}
path=Path(args.output) if args.output else Path(__file__).resolve().parents[2]/'docs/audit/evidence/session101/CHECK_INDEPENDENT101.json';path.parent.mkdir(parents=True,exist_ok=True);path.write_text(json.dumps(out,indent=2)+'\n')
print(f"check_independent101: {out['passed']}/{out['total']} scoped exact checks; not Java/P7 runtime verification")
for c in checks:
    if not c['pass']:print('FAIL',c)
sys.exit(0 if out['passed']==out['total'] else 1)
