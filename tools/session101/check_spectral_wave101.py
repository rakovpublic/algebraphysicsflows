#!/usr/bin/env python3
"""Independent fraction arithmetic: Lagrange projector (Java uses Gram matrices), metric covariance and G7. No Java imports or expected-value files."""
from fractions import Fraction as F
from pathlib import Path
import argparse,json
checks=[]
def check(name,value):
    checks.append({'id':name,'pass':bool(value)})
def eye(n):return [[F(i==j) for j in range(n)] for i in range(n)]
def diag(v):return [[F(v[i]) if i==j else F(0) for j in range(len(v))] for i in range(len(v))]
def tr(a):return [list(x) for x in zip(*a)]
def mul(a,b):return [[sum(x*y for x,y in zip(row,col)) for col in zip(*b)] for row in a]
def scale(a,s):return [[x*s for x in row] for row in a]
def add(a,b):return [[x+y for x,y in zip(r,s)] for r,s in zip(a,b)]
def sub(a,b):return add(a,scale(b,-1))
def inv(a):
    n=len(a);x=[list(map(F,row))+e for row,e in zip(a,eye(n))]
    for c in range(n):
        p=next(r for r in range(c,n) if x[r][c]);x[c],x[p]=x[p],x[c]
        k=x[c][c];x[c]=[t/k for t in x[c]]
        for r in range(n):
            if r!=c:
                k=x[r][c];x[r]=[u-k*v for u,v in zip(x[r],x[c])]
    return [r[n:] for r in x]
def projector(m,selected,values):
    n=len(m);out=scale(eye(n),0)
    for v in selected:
        term=eye(n)
        for w in values:
            if v!=w:term=mul(term,scale(sub(m,scale(eye(n),w)),1/(v-w)))
        out=add(out,term)
    return out
# Similarity from all tested rational coordinate shears: no orthogonal-coordinate assumption.
for a in range(-3,4):
    for b in range(-2,3):
        s=[[F(1),F(a),F(b)],[F(0),F(1),F(a)],[F(0),F(0),F(1)]]
        g=mul(tr(s),s);u=mul(mul(tr(s),diag([1,1,4])),s);m=mul(inv(g),u)
        p=projector(m,[F(1)],[F(1),F(4)]);expected=mul(mul(inv(s),diag([1,1,0])),s)
        key=f'shear_{a}_{b}'
        check(key+'.projector',p==expected)
        check(key+'.idempotent',mul(p,p)==p)
        check(key+'.metric_adjoint',mul(tr(p),g)==mul(g,p))
        check(key+'.commutes',mul(m,p)==mul(p,m))
        # Trace of an idempotent gives its exact rank; selecting a rank1 subspace of this block is noncanonical.
        check(key+'.whole_tied_block_rank',sum(p[i][i] for i in range(3))==2)
# A symmetry within the tied block commutes with M but exchanges two different proposed lines.
m=diag([1,1,4]);swap=[[F(0),F(1),F(0)],[F(1),F(0),F(0)],[F(0),F(0),F(1)]]
check('tie.symmetry_commutes',mul(swap,m)==mul(m,swap))
check('tie.arbitrary_line_not_invariant_under_stabilizer',mul(mul(swap,diag([1,0,0])),tr(swap))!=diag([1,0,0]))
check('tie.grassmann_dimension',1*(2-1)==1)
# Zero trace does not prevent a self-adjoint spectral decomposition; normalization is not used.
check('signed.zero_trace_projector',projector(diag([-1,1]),[F(-1)],[F(-1),F(1)])==diag([1,0]))
# Exact compression of diag(1,3) on span(1,-1): eigenvalue2, not deletion of eigenvalue1/3.
v=[[F(1)],[F(1)]];c=[[F(1)],[F(-1)]];m=diag([1,3])
gp=mul(tr(c),c);up=mul(mul(tr(c),m),c);mp=mul(inv(gp),up)
check('G7.noneigen_compression',mp==[[F(2)]] and mul(m,c)!=mul(c,mp))
c=[[F(0)],[F(1)]];mp=mul(mul(tr(c),m),c)
check('G7.eigenline_invariant_complement',mul(m,c)==mul(c,mp) and mp==[[F(3)]] )
check('G7.fresh_tensor_need_not_equal_restriction',[[F(9)]]!=mp)
# Fixed finite source frame: changing both coordinates of vectors and tensor preserves Rayleigh values.
for a in [-2,-1,0,1,2]:
    s=[[F(1),F(a)],[F(0),F(1)]];g=mul(tr(s),s);u=mul(mul(tr(s),diag([1,3])),s)
    for j in range(2):
        v=[[inv(s)[i][j]] for i in range(2)]
        ray=mul(mul(tr(v),u),v)[0][0]/mul(mul(tr(v),g),v)[0][0]
        check(f'frame.{a}.{j}',ray==[1,3][j])
def rank(a):
    a=[list(map(F,row)) for row in a];r=0
    for c in range(len(a[0])):
        p=next((i for i in range(r,len(a)) if a[i][c]),None)
        if p is None:continue
        a[r],a[p]=a[p],a[r];z=a[r][c];a[r]=[x/z for x in a[r]]
        for i in range(len(a)):
            if i!=r:
                z=a[i][c];a[i]=[x-z*y for x,y in zip(a[i],a[r])]
        r+=1
        if r==len(a):break
    return r
p=argparse.ArgumentParser();p.add_argument('--output',required=True);p.add_argument('--observations');p.add_argument('--expected-observations',type=int,default=10);p.add_argument('--algebraic-observations');args=p.parse_args()
observed=[];algebraic_rows=[];algebraic_verification=None
if args.algebraic_observations:
    # Reuse the established independent certificate verifier; do not infer success
    # merely from CANONICAL_GAP_FLAG or the presence of a symbolic payload.
    import subprocess,sys,tempfile,hashlib
    algebraic_rows=[json.loads(x) for x in Path(args.algebraic_observations).read_text().splitlines() if x.strip()]
    with tempfile.TemporaryDirectory() as temporary:
        report=Path(temporary)/'algebraic.json'
        completed=subprocess.run([sys.executable,str(Path(__file__).with_name('check_algebraic_spectral101.py')),'--observations',args.algebraic_observations,'--output',str(report)],capture_output=True,text=True,timeout=600)
        algebraic_verification=json.loads(report.read_text()) if report.exists() else {}
        if completed.returncode or not algebraic_verification.get('total') or algebraic_verification.get('passed')!=algebraic_verification.get('total'):
            raise RuntimeError('Independent algebraic certificate verification failed: '+completed.stdout+completed.stderr)
    algebraic_verification={k:v for k,v in algebraic_verification.items() if k!='checks'}
    algebraic_verification['raw_sha256']=hashlib.sha256(Path(args.algebraic_observations).read_bytes()).hexdigest()
if args.observations:
    import hashlib,math
    observed=[json.loads(x) for x in Path(args.observations).read_text().splitlines() if x.strip()]
    assert len(observed)==args.expected_observations
    def matrix(a):return None if a is None else [list(map(F,row)) for row in a]
    for o in observed:
        key='observed.'+o['label'];h=lambda x:hashlib.sha256(x.encode()).hexdigest()
        check(key+'.input_hash',h(o['input_canonical'])==o['input_sha256'])
        check(key+'.output_hash',h(o['operation']+'\n'+o['input_sha256']+'\n'+o['region']+'\n'+o['provenance']+'\n'+o['payload_canonical'])==o['output_sha256'])
        check(key+'.actual_operation_identity',o['run_id'].startswith(o['operation']+':') and o['operation'] in ['NativeLocalDynamics.spectral-flag','NativeLocalDynamics.spectral-restriction'])
        g,u=matrix(o['g']),matrix(o['U'])
        if o['kind']=='flag':
            check(key+'.comparator_provenance',o['provenance']=='EXTERNAL_COMPARATOR')
            if g is None or u is None:
                expected='METRIC_AND_TENSOR_ABSENT' if g is None and u is None else 'SPATIAL_METRIC_ABSENT' if g is None else 'OCCUPANCY_TENSOR_ABSENT'
                check(key+'.missing_propagation',o['status']==expected and o['P'] is None and o['q_sel'] is None)
                continue
            m=mul(inv(g),u);n=len(m);check(key+'.raised_tensor',matrix(o['M'])==m)
            values=list(map(F,o['eigenvalues']));mult=[n-rank(sub(m,scale(eye(n),v))) for v in values]
            if sum(mult)!=n:
                if o['status']=='ALGEBRAIC_EXTENSION_REQUIRED':
                    check(key+'.extension_not_silently_solved',o['P'] is None and o['q_sel'] is None)
                else:
                    matches=[a for a in algebraic_rows if a['g']==o['g'] and a['U']==o['U'] and a['cut']==o['cut'] and a['operation']==o['operation'] and a['provenance']==o['provenance'] and a['payload_canonical']==o['payload_canonical']]
                    check(key+'.separately_verified_algebraic_certificate',algebraic_verification is not None and len(matches)==1 and matches[0]['status']==o['status'] and matches[0]['q_sel']==o['q_sel'] and matches[0]['selected_rank']==o['rank'] and o['P'] is None and o['cluster'] is None and o['lower'] is None)
                if n==2:
                    delta=(m[0][0]+m[1][1])**2-4*(m[0][0]*m[1][1]-m[0][1]*m[1][0])
                    check(key+'.irrational_quadratic_certificate',delta>0 and (math.isqrt(delta.numerator)**2!=delta.numerator or math.isqrt(delta.denominator)**2!=delta.denominator))
                continue
            check(key+'.sorted_exact_eigenspace_multiplicity',values==sorted(set(values)) and all(x>0 for x in mult) and o['q_sel']==mult[0])
            start=0;chosen=[];tie=None
            for i,(v,d) in enumerate(zip(values,mult)):
                if start<o['cut']<start+d:tie=(v,d,start)
                if start+d<=o['cut']:chosen.append(v)
                start+=d
            if tie:
                v,d,start=tie;r=o['cut']-start
                check(key+'.tie_no_assigned_line',o['P'] is None and o['rank'] is None and o['status']=='SPECTRAL_FLAG_NOT_CANONICAL')
                check(key+'.whole_cluster',matrix(o['cluster'])==projector(m,[v],values) and o['cluster_rank']==d and o['moduli_dimension']==r*(d-r))
                check(key+'.lower_prefix',matrix(o['lower'])==projector(m,chosen,values))
            else:check(key+'.canonical_projector',matrix(o['P'])==projector(m,chosen,values) and o['rank']==o['cut'] and o['status']=='CANONICAL_GAP_FLAG')
        else:
            c=matrix(o['C']);v=[[F(x)] for x in o['line']];m=mul(inv(g),u);gp=mul(mul(tr(c),g),c);up=mul(mul(tr(c),u),c);mp=mul(inv(gp),up)
            check(key+'.complete_orthogonal_complement',rank(c)==len(g)-1 and mul(mul(tr(v),g),c)==[[F(0)]*(len(g)-1)])
            check(key+'.exact_compression',gp==matrix(o['g_restricted']) and up==matrix(o['U_restricted']) and mp==matrix(o['M_restricted']))
            invariant=mul(m,c)==mul(c,mp);post=matrix(o['proposed_post']);expected='SELECTED_LINE_NOT_EIGENLINE' if not invariant else 'POST_TENSOR_NOT_RESTRICTION' if post is not None and post!=up else 'CONDITIONAL_ON_AD93'
            check(key+'.conditional_G7_and_reevaluation',o['status']==expected and o['invariant_complement']==invariant and o['eigenline']==invariant and o['provenance']=='CONDITIONAL')
out={'profile':'S101_SPECTRAL_WAVE_INDEPENDENT_EXACT','checks':checks,'passed':sum(x['pass'] for x in checks),'total':len(checks),'uses_Java_expected_values':False,'actual_Java_observations_verified':len(observed),'algorithm':'exact Lagrange polynomial spectral projectors; fraction Gauss-Jordan for coordinate changes','theorem_proof':'docs/audit/SPECTRAL_WAVE_THEOREMS_S101.md','algebraic_certificate_verification':algebraic_verification,'scope':'Rational-split spectra, conditional G7, complete tied cluster; symbolic results require a matching raw certificate passed by the existing independent algebraic verifier; no new solver or source adoption'}
Path(args.output).write_text(json.dumps(out,indent=2)+'\n');print(f"spectral independent: {out['passed']}/{out['total']}")
if out['passed']!=out['total']:raise SystemExit(1)
