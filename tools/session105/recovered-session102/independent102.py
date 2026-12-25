#!/usr/bin/env python3
"""One combined S102 final gate. Independent Fraction/field arithmetic on frozen raw
inputs and actual public-flow output; no Java verdict is an expected answer.
The existing independent P7 Field/Span library is reused ONLY for the actual15:0
matrix profile,not its historical suite or any historical PASS receipt.
"""
import argparse,hashlib,importlib.util,itertools,json,math,re,subprocess,time,traceback
from fractions import Fraction as Q
from pathlib import Path
ROOT=Path(__file__).resolve().parents[2]
spec=importlib.util.spec_from_file_location('p7_independent_arithmetic',ROOT/'tools/session101/check_p7_matrices101.py')
p7=importlib.util.module_from_spec(spec);spec.loader.exec_module(p7)
M=lambda a:[[Q(x) for x in row] for row in a]
T=lambda a:[list(x) for x in zip(*a)]
def mm(a,b):return [[sum((x*y for x,y in zip(r,c)),Q(0)) for c in zip(*b)] for r in a]
def mv(a,v):return [sum((x*y for x,y in zip(r,v)),Q(0)) for r in a]
def dot(a,b):return sum((x*y for x,y in zip(a,b)),Q(0))
def rref(rows,width=None):
    a=M(rows);w=len(a[0]) if a else (width or 0);p=[];r=0
    for j in range(w):
        i=next((i for i in range(r,len(a)) if a[i][j]),None)
        if i is None:continue
        a[i],a[r]=a[r],a[i];s=a[r][j];a[r]=[x/s for x in a[r]]
        for i in range(len(a)):
            if i!=r:
                s=a[i][j];a[i]=[x-s*y for x,y in zip(a[i],a[r])]
        p.append(j);r+=1
        if r==len(a):break
    return a,p
def rank(a):return len(rref(a)[1])
def kernel(a):
    b,p=rref(a);n=len(a[0]);out=[]
    for j in range(n):
        if j not in p:
            v=[Q(0)]*n;v[j]=Q(1)
            for i,k in enumerate(p):v[k]=-b[i][j]
            out.append(v)
    return out
def sha(s):return hashlib.sha256(s.encode() if isinstance(s,str) else s).hexdigest()
def area(v):return 2*sum(math.prod(v[j] for j in range(len(v)) if i!=j) for i in range(len(v)))
parser=argparse.ArgumentParser();parser.add_argument('--observations',required=True);parser.add_argument('--output',required=True);parser.add_argument('--freeze',default='docs/audit/session102/FREEZE_CONTINUATION.json');args=parser.parse_args()
obs=Path(args.observations);raw=json.loads((ROOT/'tools/session102/raw_inputs.json').read_text());results=[];count=0

def check(ok,msg):
    global count
    count+=1
    if not ok:raise AssertionError(msg)
def read(name):return json.loads((obs/(name+'.json')).read_text())
def cert(name):return read(name)['certificate']
def profile(name,fn):
    before=count;t=time.monotonic()
    try:fn();results.append({'profile':name,'status':'PASS','checks':count-before,'seconds':round(time.monotonic()-t,3)})
    except Exception as e:results.append({'profile':name,'status':'FAIL','checks':count-before,'error':str(e),'traceback':traceback.format_exc(),'seconds':round(time.monotonic()-t,3)})

def affine():
    for fixture in raw['affine']:
        name=fixture['id'];d=read(name);c=d['certificate'];parent=json.loads(c['parent_payload'])['certificate']
        a=M(fixture['A']);b=list(map(Q,fixture['b']));cov=list(map(Q,fixture['c']));aug=[r+[x] for r,x in zip(a,b)]
        check(M(parent['A'])==a and list(map(Q,parent['b']))==b and list(map(Q,c['c']))==cov,name+':raw inputs not rebound')
        ra,rab=rank(a),rank(aug);check((ra,rab)==(parent['rank_A'],parent['rank_augmented']),name+':independent ranks')
        if ra!=rab:
            y=list(map(Q,parent['inconsistency_left_annihilator']));check(mv(T(a),y)==[0]*len(a[0]) and dot(y,b)!=0,'exact inconsistent annihilator');check(c['identifiability_applied'] is False and 'lambda' not in c,'no empty-set theorem')
            continue
        f=list(map(Q,c['particular_generator']));check(mv(a,f)==b,name+':particular solution')
        independently_fixed=rank(a+[cov])==ra
        check((d['status']=='POINTWISE_IDENTIFIABLE')==independently_fixed,name+':independent row-space criterion')
        if independently_fixed:
            lam=list(map(Q,c['lambda']));check(mv(T(a),lam)==cov,'lambda A=c');check(Q(c['derivative'])==dot(lam,b),'lambda b value')
        else:
            v=list(map(Q,c['kernel_witness']));check(mv(a,v)==[0]*len(a) and dot(cov,v)!=0,'exact kernel nonidentifiability witness')
            plus=list(map(Q,c['F_plus']));minus=list(map(Q,c['F_minus']));check(mv(a,plus)==mv(a,minus)==b,'both tangent witnesses solve actual affine constraints')
            check(dot(cov,plus)*dot(cov,minus)<0,'opposite derivative signs independently recomputed')
            check(c['trajectory_nonidentifiability_proved'] is False,'not physical trajectories')
    check(cert('nonlinear-frontier')['identifiability_applied'] is False,'nonlinear/inequality directions excluded')
    s,g,a=Q(2),Q(3),Q(4);c=[4*g/a,4*s/a,-4*g*s/a**2];check(dot(c,[1,1,1])==Q(7,2),'moving area and variable G derivative')

def composite():
    for f in raw['composites']:
        c=cert(f['id']);l,k=M(f['L']),M(f['K']);kl=mm(k,l)
        check(M(c['L'])==l and M(c['K'])==k,'raw maps frozen')
        j0,i0,j1,i1=[M(c[x]) for x in ['J0','I0','J1','I1']]
        check(mm(j0,i0)==mm(i1,l),'actual post-spatial-leaf compatibility')
        check(mm(j1,mm(j0,i0))==kl,'actual composite restriction')
        w=[mv(l,v) for v in kernel(kl)];meet=rank(w) if w else 0
        ql=len(l[0])-rank(l);qk=len(k[0])-rank(k);qn=len(l[0])-rank(kl)
        check(qn==ql+meet,'independent exact sequence identity')
        check([ql,qk,qn,meet]==[c[x] for x in ['q_first','q_second','q_net','intersection_dimension']],'independently reconstructed rank quantities')
        basis=M(c['intersection_basis']);check((rank(basis) if basis else 0)==meet,'intersection basis rank')
        for v in basis:check(mv(k,v)==[0]*len(k) and rank(T(l)+[v])==rank(l),'actual kerK intersect imL membership')
        check(c['q_eff']==ql+qk and c['additive']==(qn==ql+qk),'sum differs from net unless proved')
        check(c['q_event_native'] is None and c['elementary_event_count'] is None,'no fictitious physical event count')
    for row in read('block-raw'):
        j,i=M(row['J']),M(row['I']);restricted=mm(j,i)
        check(2-rank(restricted)==row['q_diff'],'general block spatial restriction')
        check(3-rank(j)==row['q_fullJac'],'full versus spatial nullity')
        expected=1 if j[2][0]==0 else 0;check(row['q_diff']==expected,'intersection independent of arbitrary top-right block')
    text=(ROOT/'groupimp/src/main/java/mathematics/topology/CompositeSpatialRankCertificate.java').read_text()
    signature=re.search(r'public Request\(([^)]*)\)',text).group(1)
    check(not any(x in signature for x in ['qSource','q_source','target','rankOne']),'H1 target excluded from evaluator API')
    check(cert('h1-reset')['H1_result']=='UNDERDETERMINED' and cert('h1-reset')['source_admissible_q_not_one_witness'] is False,'q2 comparator not a source-admissible independence witness')

def occupancy():
    f=raw['ordinary_moment_comparator'];v=list(map(Q,f['extents']));total=Q(f['rho'])*math.prod(v);u=[total*x*x/sum(y*y for y in v) for x in v]
    axes=[i for i,x in enumerate(u) if x==min(u)]
    c=cert('ordinary-moment-comparator');check(c['selected_axes']==axes,'full tied least-occupancy minimizers')
    # Compare positive scale-invariant residual I powers exactly, avoiding radicals.
    n=len(v)-1;vals=[]
    for i in range(len(v)):
        residual=v[:i]+v[i+1:];vals.append(Q(area(residual))**n/Q(math.prod(residual))**(n-1))
    geometric=[i for i,x in enumerate(vals) if x==min(vals)]
    check(axes!=geometric,'independent isoperimetric disagreement,not an equivalence')
    check(c['all_rules_agree'] is False and c['geometric_override_adopted'] is False,'occupancy not replaced by geometry')
    c=cert('source-trigger-selection');check(c['minimizing_axes'] is None and not c['argmin_invariance_proved'] and not c['source_admissible_kernel_family_characterized'],'actual source kernel frontier,not a fabricated counterfamily')
    check(c['q_frame'] is None and c['q_sel'] is None and c['q_sat'] is None,'separate absent quantities')
    metric=cert('metric-comparison');rows=metric['candidates'];check([r['q_metric'] for r in rows]==[1,2],'distinct SINGLE/PROJECTOR ranks')
    for r in rows:
        h=M(r['metric']);i=M(metric['spatial_inclusion']);restricted=mm(T(i),mm(h,i));check(rank(h)==r['metric_rank'] and rank(restricted)==r['spatial_rank'],'actual metric and spatial rank')
    check(metric['neither_adopted'] is True and metric['native_event_rank'] is None,'not complete native reset')

def firsthit_capacity():
    c=cert('first-hit-conditional');check(Q(c['time_bound'])==(1-Q(c['chi0']))/Q(c['c0']),'first-hit bound from raw conditional hypotheses')
    check(len(c['supplied_hypotheses'])==6 and not c['missing_hypotheses'],'all six assumptions explicit')
    check(not c['native_first_hit'] and not c['uniform_bound_from_pointwise_parent'],'no existence or uniform bound manufactured')
    for name,f in zip(['capacity-arbitrary','capacity-equality','capacity-below'],raw['capacity']):
        c=cert(name);chi,frac,phi=map(Q,[f['chi_minus'],f['f'],f['phi']]);expected=chi*(1-frac)/(1-phi)
        check([Q(c[k]) for k in ['chi_minus','f','phi']]==[chi,frac,phi],'actual raw capacity inputs')
        check(Q(c['chi_plus'])==expected,'arbitrary-prevalue quotient identity')
        check(c['equality_fires_native_event'] is False and c['ordering_policy_adopted'] is False and c['simultaneous_collapse_adopted'] is False,'AD226 no implicit scheduler or equality firing')
    check(Q(cert('capacity-arbitrary')['chi_plus'])==Q(1,2),'f=phi preserves arbitrary pre-value')

def p7_obstruction():
    refined=read('p7-refinement');rc=refined['certificate'];original=json.loads(rc['parent_payload']);rows=original['certificate']['components'];f=raw['p7']
    check(len(rows)==f['components'] and {r['complex_index'] for r in rows}==set(range(f['complexes'])),'all16 complexes and17 components retained')
    occurrences=sum(len(r['vertex_indices']) for r in rows);check(occurrences==f['occurrences']==rc['original_occurrences'],'all addressed vertices')
    check(len({r['component'] for r in rows})==len(rows),'no duplicate component substitution')
    witness=next(r for r in rows if r['component']==f['obstructed_component'])
    F=p7.Field(witness['field_generators_squared']);I=F.eye(5);H=[F.mat(x) for x in witness['cycle_holonomies']]
    check(len(H)==witness['fundamental_cycles'] and witness['fundamental_cycles']==witness['nonsingular_edges']-witness['vertices']+1,'complete actual fundamental cycles,not sampled holonomy')
    # Reconstruct actual generated algebra from raw cycle matrices,not Java block status.
    generated=[I];span=p7.Span(F);span.add(p7.flat(I));cursor=0
    while cursor<len(generated):
        for h in H:
            x=F.mm(h,generated[cursor])
            if span.add(p7.flat(x)):generated.append(x)
        cursor+=1
        check(len(generated)<=25,'finite End(K^5) algebra bound')
    blocks=witness['central_blocks'];types=[];idempotents=[];zero=[[F.z]*5 for _ in range(5)]
    for b in blocks:
        e=F.mat(b['e0']);e1=F.mat(b['e1']);n,m=b['n'],b['m'];types.append((n,m));idempotents.append(e)
        check(not b['quadratic'] and e1==zero,'actual split field,not unproved absolute splitting')
        check(F.mm(e,e)==e and span.has(p7.flat(e)),'idempotent in independently generated algebra')
        check(F.rank(e)==n*m,'independent central block rank')
        for h in H:check(F.mm(e,h)==F.mm(h,e),'actual centrality on generating matrices')
        ae=p7.Span(F)
        for x in generated:ae.add(p7.flat(F.mm(x,e)))
        check(len(ae)==n*n and m==1,'block algebra equals full End on rank n: absolute split certificate')
    total=zero
    for i,e in enumerate(idempotents):
        total=F.ma(total,e)
        for other in idempotents[:i]:check(F.mm(e,other)==zero,'orthogonal block projections')
    check(total==I and sorted(types)==sorted(map(tuple,f['split_type'])),'actual15:0 split representation')
    ranks=sorted({sum(n*d for (n,m),d in zip(types,ds)) for ds in itertools.product(*(range(m+1) for n,m in types))})
    check(ranks==[0,1,4,5] and f['target_rank'] not in ranks,'independent exact empty local rank2 locus')
    check(len(span)==sum(n*n for n,m in types),'complete generated block algebra')
    original_components={r['component']:r for r in rows}
    for r in rc['components']:
        base=original_components[r['component']];types=[(b['n'],b['m']) for b in base['central_blocks']]
        computed=sorted({sum(n*d for (n,m),d in zip(types,ds)) for ds in itertools.product(*(range(m+1) for n,m in types))})
        check(computed==r['original_invariant_ranks']==r['refined_invariant_ranks'],'all component ranks recomputed on pulled-back representation')
    check(rc['left_multiplicities']==f['copies_left'] and rc['right_multiplicities']==f['copies_right'],'frozen full cover multiplicities')
    charts={(r['complex'],r['left_copy'],r['right_copy']) for r in rc['common_refinement_charts']}
    expected={(i,l,r) for i in range(16) for l in range(2) for r in range(3)}
    check(charts==expected and len(charts)==96,'explicit full common-refinement maps')
    check(rc['refined_occurrences']==6*occurrences,'no component removed')
    for c in rc['common_refinement_charts']:check(c['projection_left']==[c['complex'],c['left_copy']] and c['projection_right']==[c['complex'],c['right_copy']],'both projection maps')
    check(rc['native_transitions_preserved'] and rc['all_overlap_compatibilities_preserved'] and rc['copy_bridge_matrix'].startswith('identity5'),'strict pullback,not changed representation')
    # The strict arrow definition pulls back ALL native arrows including shared overlaps.
    # Identity arrows between copies force equality,so restriction has no new sections.
    check('Hom_G(x,y)' in rc['arrow_definition'] and rc['projection_fully_faithful'] and rc['projection_essentially_surjective'],'scoped section-equivalence proof premises')
    bridge=cert('physical-bridge');check(bridge['refinement_outcome']=='OBSTRUCTION_PERSISTS_UNDER_ADMISSIBLE_REFINEMENT' and bridge['positive_Q_A3_admitted'] is False,'positive fixed-carrier branch remains closed')
    check(not cert('p7-unspecified')['refinement_established'] and cert('p7-unspecified')['refined_global_Q_exists'] is None,'unspecified geometric covers remain underdetermined')

def admission_profile():
    fixture=raw['admission'];required={'admission-source','admission-source-trace','admission-source-minimal','admission-declared','admission-declared-trace','admission-missing-occupancy','admission-tie','admission-frame','admission-policy-absent-trace','admission-boundary-strict_above','admission-boundary-at_or_above','admission-boundary-external_event_required','admission-axis-mismatch-trace','admission-polynomial-trace','admission-nonlinear-trace','admission-nonproduct-trace'}
    check(required<={p.stem for p in obs.glob('admission-*.json')},'all declared native-negative/comparator boundary witnesses actually emitted')
    def identity(e):
        check(sha(e['input_canonical'])==e['input_hash'],'legacy parent exact input identity')
        check(sha('\n'.join([e['operation'],e['input_hash'],e['region'],e['provenance'],e['payload_canonical']]))==e['output_hash'],'legacy parent exact output identity')
        check(e['run_id'].startswith(e['operation']+':'),'legacy parent actual run identity')
    def admission(d,label):
        c=d['certificate'];t=json.loads(c['trigger_parent_payload']);r=json.loads(c['reset_cut_parent_payload'])
        check(t['operation']=='NativeLocalDynamics.source-trigger-selection-audit' and r['operation']=='NativeResetDifferential.source-reset-h1-audit','source parents cannot swap roles')
        tc,rc=t['certificate'],r['certificate'];check(c['state_sha256']==tc['state_sha256']==rc['state_sha256']==sha(tc['state_key'])==sha(rc['state_key']),'full state binding,not merely same region/name')
        point=re.search(r';point=\[([^\]]*)\]',tc['state_key']).group(1);point=list(map(Q,point.split(',')))
        lengths=list(map(Q,fixture['extents']));check(point==lengths==list(map(Q,c['extents'])),'raw state coordinates to actual extents')
        numerator=fixture['boundary_content'] if 'admission-boundary-' in label else fixture['content']
        check(Q(c['chi_before'])==Q(numerator)/area(lengths),'actual supplied c/A,not an invented entropy normalization')
        selection=c['selection_parent_payload'];axes=None
        if selection is not None:
            sd=json.loads(selection);sc=sd['certificate'];check(sd['operation']=='NativeLocalDynamics.source-frame-selection' and sc['execution']['region']==c['region'],'actual registered region-bound occupancy parent')
            if 'U' in sc:
                u,frame=M(sc['U']),M(sc['frame']);columns=T(frame);vals=[dot(x,mv(u,x)) for x in columns];axes=[i for i,x in enumerate(vals) if x==min(vals)]
                check(axes==sc['argmin_frame_axes']==c['minimizing_axes'],'independent full frame minimizer set')
        check(c['minimizing_axes']==axes,'absent/tied minimizers not silently completed')
        if d['operation']=='CascadeHistory.source-event-admission':
            check(c['selected_axis'] is None and c['step_canonical'] is None,'source path cannot borrow comparator admission')
        elif c['selected_axis'] is not None:
            check(axes is not None and len(axes)==1 and c['selected_axis']==axes[0],'unique least-occupancy axis,not shortest-axis substitution')
            check(M(json.loads(selection)['certificate']['frame'])==M([[1,0,0],[0,1,0],[0,0,1]]),'coordinate geometry compatibility actually supplied')
            check(sha(c['step_canonical'])==c['step_sha256'] and ';axis='+str(axes[0])+';' in c['step_canonical'],'adapted actual request binds selected axis')
        else:check(c['step_canonical'] is None,'blocked adapter does not fabricate a request')
        check(c['native_event'] is False and c['native_selection'] is False and c['q_event_native'] is None and c['source_minimizing_axes'] is None,'all adapter mathematics stays conditional')
        return c
    for label in sorted(required):
        d=read(label);c=d['certificate']
        if d['operation']!='CascadeHistory.trace-admitted-event':admission(d,label);continue
        a=admission(json.loads(c['admission_parent_payload']),label);queue=c['queue'];history=c['history']
        check(sha(c['admission_parent_payload'])==c['admission_parent_hash'],'trace consumes exact admission')
        check(c['q_event_native'] is None and c['native_event_count'] is None and c['native_event'] is False,'comparator event is not a native event')
        if queue is None:
            check(a['step_canonical'] is None and history is None and c['executed_comparator_event_count']==0,'complete negative trace with no phantom event');continue
        e=queue['identity'];identity(e);check(e['operation'] in ['CascadeHistory.queue-step','CascadeHistory.queue-boundary'] and e['input_canonical']==a['step_canonical'],'actual public queue consumed adapted step')
        for key in ['transition']:
            identity(queue[key]);check(queue[key]['region']==c['region'] and queue[key]['output_hash'] in e['input_canonical'],'actual transition region/parent')
        tr=queue['transfer'];reset=queue['reset'];identity(tr['identity']);identity(reset['identity']);identity(reset['differential_identity'])
        check(tr['identity']['output_hash'] in e['input_canonical'] and reset['identity']['output_hash'] in e['input_canonical'],'actual transfer/reset,not compatible placeholders')
        j,i=M(reset['J']),M(reset['I']);n=len(i[0]);nullity=n-rank(mm(j,i));check(nullity==queue['spatial_rank']==c['q_diff'],'spatial rank independently calculated before hard-core comparison')
        check(len(j[0])-rank(j)==reset['full_nullity'],'full Jacobian quantity independently retained')
        axis=a['selected_axis'];projection=[[Q(k==col) for col in range(n)] for k in range(n) if k!=axis]
        globally_correct=j==projection
        if reset['map_kind']=='DECLARED_POLYNOMIAL_MAP':
            encoded=re.findall(r'Q\[3\]((?:\[[^\]]*\]=[^;]+;)*)',reset['map_canonical']);tables=[]
            for s in encoded:
                tables.append({tuple(map(int,p.split(','))):Q(v) for p,v in re.findall(r'\[([^\]]*)\]=([^;]+);',s)})
            kind='nonlinear_polynomials' if 'admission-nonlinear-' in label else 'coordinate_polynomials'
            expected=[{tuple(x[:3]):Q(x[3]) for x in row} for row in fixture[kind]]
            check(tables==expected,'raw complete polynomial coefficient tables,not point/Jacobian alone')
            pre=list(map(Q,reset['pre']));post=[sum((q*math.prod(x**p for x,p in zip(pre,powers)) for powers,q in row.items()),Q(0)) for row in tables]
            jac=[[sum((q*powers[k]*math.prod(x**(p-(1 if col==k else 0)) for col,(x,p) in enumerate(zip(pre,powers))) for powers,q in row.items() if powers[k]),Q(0)) for k in range(3)] for row in tables]
            check(post==list(map(Q,reset['post'])) and jac==j,'independent polynomial evaluation and differentiation')
            expected_projection=[{tuple(int(col==k) for col in range(3)):Q(1)} for k in range(3) if k!=axis]
            globally_correct=tables==expected_projection
        constraints=queue['constraints'];aa,cc,tt=[M(constraints[k]) for k in ['pre_generators','post_generators','coefficients']]
        b,dd=[list(map(Q,constraints[k])) for k in ['pre_constants','post_constants']]
        check(all(x==0 for row in aa+cc for x in row) and all(x==0 for x in b+dd),'actual supplied zero module: full polynomial constraint identity holds identically')
        check(mm(cc,j)==mm(tt,aa) and mv(tt,b)==dd and mv(cc,list(map(Q,reset['post'])))==dd,'exact constraint map and actual post-state checked')
        policy=queue.get('policy');nonproduct='geometry=NONPRODUCT_OR_WARPED' in a['candidate_canonical']
        if policy:check(sha(policy['canonical'])==policy['hash'] and policy['hash'] in a['step_canonical'],'explicit policy/version hash retained')
        if nonproduct:
            expected_status='NONPRODUCT_CAPACITY_NOT_DERIVED';enabled=False
            check(queue['phi'] is None and queue['chi_after'] is None,'warped geometry cannot use flat-box capacity')
        else:
            lengths=list(map(Q,queue['extents']));phi=2*math.prod(lengths[:axis]+lengths[axis+1:])/area(lengths)
            before,after=Q(tr['before']),Q(tr['after']);chi=Q(queue['chi_before']);post=chi*after/before/(1-phi)
            check(Q(queue['phi'])==phi and Q(queue['chi_after'])==post,'independent conditional capacity and actual content ratio')
            capacity=json.loads(queue['capacity']);check(capacity['provenance']=='SOURCE_CONDITIONAL' and capacity['certificate']['native_kk_derived'] is False and capacity['certificate']['kk_closes_missing_compactification'] is False,'KK relation remains conditional')
            if policy is None:expected_status='QUEUE_SEMANTICS_ABSENT';enabled=False
            elif not globally_correct:expected_status='RESET_GEOMETRY_INTERTWINING_NOT_VERIFIED';enabled=False
            elif policy['boundary']=='EXTERNAL_EVENT_REQUIRED':expected_status='EXTERNAL_EVENT_CERTIFICATE_REQUIRED';enabled=False
            else:
                decision=chi if policy['continuity']=='LEFT_LIMIT_INPUT' else post
                enabled=decision>1 if policy['boundary']=='STRICT_ABOVE' else decision>=1
                expected_status='DECLARED_COMPARATOR_EVENT' if enabled else 'EVENT_NOT_ENABLED_NO_FINALITY'
        check(queue['enabled']==enabled and queue['status']==expected_status,'independent event-admission outcome,not a Java status expected answer')
        if enabled:
            check(history is not None and history['events']==1 and c['executed_comparator_event_count']==1,'actual nonempty comparator history only when all contracts hold')
            identity(history['identity']);check(history['identity']['operation']=='CascadeHistory.event-history' and history['queue_output_hash']==e['output_hash'],'actual existing-owner history parent')
            check(history['transition_hash']==queue['transition']['output_hash'] and history['reset_hash']==reset['identity']['output_hash'] and history['spatial_rank_hash']==reset['differential_identity']['output_hash'] and history['capacity_hash']==sha(queue['capacity']),'history retains actual producer hashes')
            check(history['rank']==nullity==history['from_D']-history['to_D']==c['q_eff']==c['q_net']==c['executed_geometric_delta'],'single declared event theorem only,not a general sum/net identification')
        else:check(history is None and c['executed_comparator_event_count']==0 and c['q_eff'] is None and c['q_net'] is None,'no history or cumulative loss from rejected candidate')
    text=(ROOT/'groupimp/src/main/java/mathematics/topology/TriggerCascadeAdmission.java').read_text();signature=re.search(r'public Candidate\(([^)]*)\)',text).group(1)
    check(not re.search(r'\b(axis|qSource|targetRank|nativeSuccess)\b',signature),'adapter candidate API has no target rank,preferred axis or native success switch')

ABSENT_HIT='NOT_DERIVED: existence,invariant forward domain and uniform positive derivative bound absent'
def promotion_absent(doc,flag):
    c=doc['certificate'];value=c[flag]
    if type(value) is bool:return value is False
    # Only this exact versioned source-negative schema has a textual absence status.
    # Not a truthiness check,starts-with exception or permission for supplied success strings.
    return (flag=='native_first_hit' and type(value) is str and value==ABSENT_HIT
            and doc['operation']=='NativeLocalDynamics.source-trigger-selection-audit'
            and doc['provenance']=='SOURCE_CONDITIONAL' and doc['status']=='OCCUPANCY_FUNCTIONAL_NOT_COMPUTABLE'
            and c.get('first_missing_physical_producer')=='NATIVE_STATE_TO_BALANCE_PROJECTION_AND_ENTROPY_AREA_EVOLUTION'
            and c.get('minimizing_axes') is None and c.get('native_event') is False and c.get('native_selection') is False)

def schema_controls():
    original=read('source-trigger-selection')
    check(promotion_absent(original,'native_first_hit'),'exact textual source-negative schema accepted')
    for value in [True,None,0,1,'false','False','DERIVED','NOT_DERIVED','NOT_DERIVED: forged',{},[]]:
        d=json.loads(json.dumps(original));d['certificate']['native_first_hit']=value
        check(not promotion_absent(d,'native_first_hit'),'forged/ill-typed native-first-hit value rejected:'+repr(value))
    for key,value in [('operation','NativeLocalDynamics.conditional-first-hit-bound'),('provenance','DERIVED'),('status','NATIVE_FIRST_HIT')]:
        d=json.loads(json.dumps(original));d[key]=value;check(not promotion_absent(d,'native_first_hit'),'textual absence cannot change producer/schema:'+key)
    for key,value in [('native_event',True),('native_selection',True),('first_missing_physical_producer',None),('minimizing_axes',[0])]:
        d=json.loads(json.dumps(original));d['certificate'][key]=value;check(not promotion_absent(d,'native_first_hit'),'textual exception cannot close a source obligation:'+key)
    for name in ['first-hit-conditional','capacity-arbitrary','physical-bridge']:
        d=read(name)
        for flag in ['native_first_hit','native_event','native_sm_derived']:
            if flag in d['certificate']:
                check(promotion_absent(d,flag),'normal Boolean false remains valid')
                for value in [True,0,'NOT_DERIVED: forged']:
                    f=json.loads(json.dumps(d));f['certificate'][flag]=value;check(not promotion_absent(f,flag),'no truthiness/foreign text/native promotion:'+flag)

def binding_and_semantics():
    seen={}
    def bind(doc):
        key=sha(p7.dumps(doc))
        if key in seen:return False
        check(len(seen)<128,'bounded actual-parent graph')
        c=doc['certificate'];e=c.get('execution');check(isinstance(e,dict),'actual execution binding exists:'+doc['operation'])
        payload=dict(doc);payload['certificate']={k:v for k,v in c.items() if k!='execution'};text=p7.dumps(payload)
        check(sha(text)==e['payload_sha256'],'payload SHA256 independently reserialized')
        check(sha(e['input_canonical'])==e['input_hash'],'canonical raw input hash')
        check(sha('\n'.join([e['operation_id'],e['input_hash'],e['region'],e['provenance'],text]))==e['output_hash'],'actual output identity hash')
        check(e['operation_id']==doc['operation'] and e['provenance']==doc['provenance'] and e['run_id'].startswith(doc['operation']+':'),'operation/run/provenance binding')
        if 'region' in c:check(c['region']==e['region'],'region identity')
        seen[key]=doc
        return True
    for path in sorted(obs.glob('*.json')):
        doc=json.loads(path.read_text())
        if isinstance(doc,dict) and 'certificate' in doc:
            if path.stem=='ordinary-moment-comparator':
                check(doc['provenance']=='CONDITIONAL' and 'execution' not in doc['certificate'] and doc['certificate']['geometric_override_adopted'] is False,'explicit independent-mathematics comparator,not an actual-parent physical producer')
            else:bind(doc)
    pending=list(seen.values());cursor=0;edges=0
    while cursor<len(pending):
        doc=pending[cursor];cursor+=1;c=doc['certificate']
        for payload_key,hash_key in [('parent_payload','parent_hash'),('refinement_parent_payload','refinement_parent_hash'),('reset_parent_payload','reset_parent_hash'),('q_parent_payload','q_parent_hash'),('native_a3_parent_payload','native_a3_parent_hash'),('conditional_fermion_parent_payload','conditional_fermion_parent_hash'),('observable_parent','observable_parent_hash'),('trigger_parent_payload','trigger_parent_hash'),('reset_cut_parent_payload','reset_cut_parent_hash'),('selection_parent_payload','selection_parent_hash'),('admission_parent_payload','admission_parent_hash')]:
            if payload_key in c:
                if c[payload_key] is None:
                    check(c.get(hash_key) is None,'absent parent has no counterfeit identity');continue
                parent=json.loads(c[payload_key]);check(sha(c[payload_key])==c[hash_key],'actual parent hash,not compatible replacement');edges+=1
                if bind(parent):pending.append(parent)
        for flag in ['native_trigger','native_event','native_first_hit','native_selection','native_physical_admission','native_sm_derived','positive_Q_A3_admitted','geometric_override_adopted','native_kk_derived','kk_closes_missing_compactification','native_E8_induction','SCAN_is_general_proof','type_compatibility_is_physical_bridge','finite_real_triple_is_spacetime_constructor']:
            if flag in c:check(promotion_absent(doc,flag),'no false native promotion:'+flag)
    check(cursor==len(seen) and edges>10,'entire reachable parent graph checked,not only initial root snapshots')
    a3=cert('canonical-a3');ferm=cert('canonical-fermion')
    check(read('canonical-a3')['operation']=='LocalCarrierAtlas.p7-a3-consume-descent','canonical actual-descent consumer')
    check(read('canonical-fermion')['operation']=='LocalCarrierAtlas.p7-fermionic-consume-a3','canonical actual-A3 consumer')
    check(ferm['native_a3_parent_hash']==sha((obs/'canonical-a3.json').read_bytes()),'fermion consumes exact separately emitted A3')
    check(a3['first_failing_condition']=='DESCENDED_Q_OBJECT_OBSTRUCTED' and a3['selected_native'] is False,'actual Q obstruction not bypassed')
    check(ferm['actual_native_constructor_module'] is None and ferm['dirac_terminal']=='DIRAC_NOT_DERIVED','finite reference not physical fermion constructor')
    check(cert('source-trigger-selection')['historical_native_arrow_denominator']==10,'historical gate denominator retained')
    check(cert('source-reset-absent')['H1_result']=='UNDERDETERMINED','no hidden rank-one entailment')

def source_and_freeze():
    doc=json.loads((ROOT/'docs/audit/session102/SOURCE_PACK.json').read_text())
    work=next(p for p in ROOT.parents if (p/'uploads').exists())
    for d in doc['documents']:
        check(sha((work/d['file']).read_bytes())==d['sha256'],'exact supplied source bytes unchanged')
        check(all(e['paragraphs'] and e['start_paragraph']>0 for e in d['excerpts']),'fresh exact source locators')
    decisions=json.loads((ROOT/'docs/audit/session102/AUTHOR_DECISIONS_S102.json').read_text());text=(ROOT/'docs/audit/session102/AUTHOR_DECISIONS_SOURCE_S102.md').read_bytes()
    check(sha(text)==decisions['utf8_sha256'] and text.decode()==decisions['verbatim_text'],'exact supplied decision text hash')
    check(all(decisions['pending'][f'AD-{i}']=='UNANSWERED' for i in range(230,233)),'new questions not answered by identifier collision')
    freeze=json.loads((ROOT/args.freeze).read_text())
    for path,expected in freeze['files_sha256'].items():check(sha((ROOT/path).read_bytes())==expected,'tested frozen source/test/input file:'+path)
    check(freeze['ci']=='CI_NOT_RUN','no invented CI')

for name,fn in [('native_status_schema_controls',schema_controls),('trigger_cascade_admission',admission_profile),('affine_observability',affine),('reset_composite_H1',composite),('occupancy_metric',occupancy),('firsthit_capacity_queue',firsthit_capacity),('full_atlas_refinement_15_0',p7_obstruction),('actual_parent_provenance_semantics',binding_and_semantics),('source_decision_freeze',source_and_freeze)]:profile(name,fn)
result={'session':102,'status':'PASS' if all(r['status']=='PASS' for r in results) else 'FAIL','checks':count,'profiles':results,'native_physical_arrows_newly_closed':0,'CI':'CI_NOT_RUN','scope':'independent exact finite conditional mathematics;only15:0 actual matrix profile,all-atlas inventory/refinement semantics;not full historical replay'}
Path(args.output).parent.mkdir(parents=True,exist_ok=True);Path(args.output).write_text(json.dumps(result,indent=2)+'\n');print(json.dumps(result,indent=2));raise SystemExit(0 if result['status']=='PASS' else 1)
