#!/usr/bin/env python3
"""Independent exact declared-circle/orbifold, Clifford and native-route firewall checks."""
import argparse,hashlib,json,time,itertools
from pathlib import Path
from fractions import Fraction as Q
from check_p7_matrices101 import Field,dumps,digest

def verify(folder,q_observations):
    start=time.monotonic();D=Path(folder);checks=0;summary=[]
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    def load(p):
        p=Path(p);check(p.stat().st_size<=16*1024*1024,'observation shard cap');return json.loads(p.read_text())
    def mm(a,b):return [[sum((x*y for x,y in zip(row,col)),Q(0)) for col in zip(*b)] for row in a]
    def eye(n):return [[Q(i==j) for j in range(n)]for i in range(n)]
    def add(a,b):return [[x+y for x,y in zip(u,v)]for u,v in zip(a,b)]
    def scale(s,a):return [[s*x for x in row]for row in a]
    def kron(a,b):return [[a[i//len(b)][j//len(b[0])]*b[i%len(b)][j%len(b[0])]for j in range(len(a[0])*len(b[0]))]for i in range(len(a)*len(b))]
    for file in sorted(D.glob('circle-*.json')):
        doc=load(file);c=doc['certificate'];r=c['record'];radius=Q(r['radius']);bit=r['spin_bit'];alpha=Q(r['alpha']);N=r['display_window']
        check(doc['provenance']=='CONDITIONAL' and c['declared_operator_model'] and c['operator_domain_declared'],'declared circle provenance and actual domain')
        check(radius>0 and bit in (0,1) and alpha==Q(bit,2) and 0<=N<=64,'exact circle input domain')
        rows={v['integer']:v for v in r['modes']};check(set(rows)==set(range(-N-bit,N+1)) and len(rows)==len(r['modes']),'full declared symmetric display, no duplicate/missing modes')
        for n,v in rows.items():
            f=(Q(n)+alpha)/radius;partner=-n-bit;check(Q(v['frequency'])==f and v['paired_integer']==partner,'Fourier eigenvalue and all-integer pairing formula')
            check(partner in rows and Q(rows[partner]['frequency'])==-f,'paired opposite eigenvalue, including window endpoints')
            check(v['spectator_chiral_sectors']==['LEFT','RIGHT'],'neither external spectator sector silently projected')
        zeros=int((-alpha).denominator==1);check(r['left_zero_sectors']==r['right_zero_sectors']==zeros and r['zero_mode_chiral_asymmetry']==0,'all-Z zero-mode proof from integer condition, not a sampled window')
        check(not c['index_claimed'] and not c['native_spin_action_derived'] and not r['orientation_is_chiral_grading'] and not r['extra_projection'],'odd circle, native spin and orientation/index firewalls')
        summary.append({'model':file.stem,'zero_sectors':[zeros,zeros],'asymmetry':0})
    F=Field([]);ii=(Q(0),Q(1));minus_i=F.neg(ii)
    def real(x):return (Q(x),Q(0))
    def fmat(a):return [[real(x) for x in row]for row in a]
    for file in sorted(D.glob('orbifold-*.json')):
        doc=load(file);c=doc['certificate'];r=c['record'];radius=Q(r['radius']);e0,ep=r['eta0'],r['etaPi'];N=r['display_window'];same=e0==ep;shift=Q(0) if same else Q(1,2)
        check(doc['provenance']=='CONDITIONAL' and c['operator_domain_declared'] and radius>0 and e0 in(-1,1) and ep in(-1,1),'external orbifold operator and both actual endpoint domains')
        s1=[[Q(x) for x in row]for row in r['sigma1']];g=[[Q(x)for x in row]for row in r['grading']];I=eye(2);Z=scale(Q(0),I)
        check(mm(g,g)==I and [list(x)for x in zip(*g)]==g and mm(s1,s1)==I and add(mm(s1,g),mm(g,s1))==Z,'actual gamma square, adjoint, invertibility and anticommutation')
        expected={(n,sign)for n in range(N+1)for sign in ((0,)if n==0 and same else(-1,1))};seen=set()
        for v in r['modes']:
            n=v['integer'];k=(Q(n)+shift)/radius;lam=Q(v['signed_frequency']);sign=0 if k==0 else int(lam/k);check((n,sign)in expected and (n,sign)not in seen and Q(v['wave_number'])==k,'actual orbifold eigenvalue branches');seen.add((n,sign))
            C=[F.o,F.z]if e0==1 else[F.z,F.o];S=[F.z,F.scale(ii,sign)]if e0==1 else[F.scale(ii,sign),F.z]
            cos_coeff=[F.mul(minus_i,F.scale(x,k))for x in F.mv(fmat(s1),S)];sin_coeff=[F.mul(ii,F.scale(x,k))for x in F.mv(fmat(s1),C)]
            check(cos_coeff==[F.scale(x,lam)for x in C]and sin_coeff==[F.scale(x,lam)for x in S],'D_y eigen-equation coefficientwise for all y, not numerical samples')
            end=[F.scale(x,(-1)**n)for x in(C if same else S)]
            check(F.mv(fmat(g),C)==[F.scale(x,e0)for x in C]and F.mv(fmat(g),end)==[F.scale(x,ep)for x in end],'both exact endpoint projectors')
            for point in(C,end):check(F.sum(F.mul(F.conj(a),b)for a,b in zip(point,F.mv(fmat(s1),point)))==F.z,'self-adjoint boundary form on each one-dimensional endpoint line')
        check(seen==expected,'every displayed signed orbifold mode exactly once')
        left=int(e0==ep==1);right=int(e0==ep==-1);check((r['left_zero_sectors'],r['right_zero_sectors'],r['conditional_chiral_index'])==(left,right,left-right),'constant solutions of invertible sigma1 derivative and adjoint kernels; index=(eta0+etaPi)/2')
        check(c['index_domain_verified'] and c['index_claimed'] and not c['native_projection_adopted'] and not r['native_orbifold_projection_adopted'] and not r['orientation_is_chiral_grading'],'conditional index has explicit compact-domain proof, never native projection/chirality')
        summary.append({'model':file.stem,'zero_sectors':[left,right],'conditional_index':left-right})
    cliff=load(D/'conditional-clifford.json');lemma=cliff['certificate']['product_lemma'];E=[[[Q(x)for x in row]for row in a]for a in lemma['clifford_generators']];T=[[Q(x)for x in row]for row in lemma['declared_internal_generator']];I=eye(4);Z=scale(Q(0),I);signature=(1,1,1,-1)
    check(len(E)==4,'four actual exported conditional Clifford generators')
    for a,b in itertools.product(range(4),repeat=2):check(add(mm(E[a],E[b]),mm(E[b],E[a]))==(scale(2*signature[a],I)if a==b else Z),'exact Cl(3,1) relations')
    volume=mm(mm(E[0],E[1]),mm(E[2],E[3]));check(volume==[[Q(x)for x in row]for row in lemma['volume_element']]and mm(volume,volume)==scale(-1,I),'actual real volume square -1, not an assumed native chiral grading')
    internal=kron(I,T)
    for e in E:check(mm(kron(e,eye(len(T))),internal)==mm(internal,kron(e,eye(len(T)))),'conditional spacetime/internal tensor commutation')
    native=load(D/'native-route.json');nc=native['certificate'];a3=json.loads(nc['native_a3_parent_payload']);ac=a3['certificate'];q=json.loads(ac['q_parent_payload']);qc=q['certificate'];reference=load(q_observations);refc=reference['certificate'];qp=dict(qc);rp=dict(refc);qp.pop('execution');rp.pop('execution')
    check(qp==rp and q['operation']==reference['operation']=='LocalCarrierAtlas.p7-q-descent-presentation','native audit consumes same actual Q mathematics as separately checked equaliser data')
    check(digest(ac['q_parent_payload'])==ac['q_parent_hash'] and digest(nc['native_a3_parent_payload'])==nc['native_a3_parent_hash'],'actual parent payload hashes, no copied proof label')
    check(qc['global_existence'] is False and ac['selected_native'] is False and ac['target_group'] is None and ac['target_action'] is None,'actual constructor route has no descended Q/A3 selector/action input')
    check(nc['native_fermionic_terminal']=='BLOCKED' and len(nc['components'])==5 and nc['actual_native_constructor_module'] is None and nc['actual_native_spacetime_factor'] is None and nc['actual_native_operator_domain'] is None,'five-way native constructor absences kept separate')
    check(len(nc['independent_extensions'])==12 and all(x=='BLOCKED_NATIVE_CONSTRUCTOR_INPUT_NOT_PRODUCED'for x in nc['independent_extensions'].values()),'J/gamma/D, descent, index and actual-module anomalies not filled from a charge table')
    check(not nc['gauge_rep_certifies_fermions'] and not nc['dimension_match_certifies_carrier'] and not nc['chirality_claimed_native'],'gauge/dimension/orientation firewalls')
    return {'status':'PASS_SCOPED','profile':'INDEPENDENT_EXACT_CONDITIONAL_FOURIER_BOUNDARY_CLIFFORD_AND_NATIVE_CONSTRUCTOR_FIREWALL','checks':checks,'failures':0,'models':summary,'native_fermionic_terminal':'BLOCKED','scientific_scope':'actual native constructor route lacks the module/spacetime/operator inputs; conditional declared circle/orbifold results are not native physical fermions or a universal nonexistence theorem','full_170_acceptance':False,'elapsed_seconds':round(time.monotonic()-start,3),'inputs':{p.name:hashlib.sha256(p.read_bytes()).hexdigest()for p in sorted(D.glob('*.json'))}}

if __name__=='__main__':
    p=argparse.ArgumentParser();p.add_argument('observations');p.add_argument('--q-observations',required=True);p.add_argument('--output',required=True);a=p.parse_args();r=verify(a.observations,a.q_observations);Path(a.output).write_text(json.dumps(r,indent=2)+'\n');print('PASS',r['checks'],'independent fermionic/conditional-operator checks',flush=True)
