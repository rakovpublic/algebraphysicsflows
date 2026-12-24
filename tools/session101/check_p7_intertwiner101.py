#!/usr/bin/env python3
"""Independent addressed fixed-native intertwiners; no Java expected answers as oracles."""
import argparse,ast,copy,itertools,json,re
from pathlib import Path
from check_p7_matrices101 import Field,Span,flat,dumps,digest,verify as verify_native_matrices
from check_p7_q101 import em,positive_root
from p7_family_equations101 import verify_family
from p7_unit_incidence101 import verify_relative_graph_geometry

OP='LocalCarrierAtlas.p7-intertwiner-family'
MODES={'NATIVE_SELF','DECLARED_BIJECTION','NOT_SUPPLIED'}

def determinant(F,M):
    result=F.z
    for p in itertools.permutations(range(5)):
        value=F.o
        for i in range(5):value=F.mul(value,M[i][p[i]])
        sign=-1 if sum(p[i]>p[j] for i in range(5) for j in range(i+1,5))%2 else 1
        result=F.add(result,F.scale(value,sign))
    return result


def verify_document(doc,native):
    checks=0
    def check(ok,label):
        nonlocal checks
        if not ok:raise AssertionError(label)
        checks+=1
    c=doc['certificate'];e=c['execution'];body=copy.deepcopy(doc);body['certificate'].pop('execution');payload=dumps(body)
    check(c['assertion_id']=='T8337.INTERTWINER.'+digest(c['request_canonical']) and c['falsifier_id']=='S101.INTERTWINER.REHASHED-TUPLE-BASIS-WITNESS','request-specific assertion and falsifier identity')
    check(doc['status']=='INTERTWINER_FAMILY['+c['exact_status']+']','header agrees with exact scoped computation status')
    check(doc['operation']==e['operation_id']==OP,'actual registered producer')
    check(re.fullmatch(re.escape(OP)+r':[1-9][0-9]*',e['run_id']) is not None,'actual invocation format')
    check(e['input_canonical']==c['request_canonical'] and digest(payload)==e['payload_sha256'] and digest(e['input_canonical'])==e['input_hash'],'complete input and output binding')
    check(digest('\n'.join(str(e[k]) for k in ['operation_id','input_hash','region','provenance'])+'\n'+payload)==e['output_hash'],'actual output identity,not authentication')
    prefix,edge,mode,permutation=c['request_canonical'].rsplit('\n',3)
    check(mode in MODES and c['matching']==mode,'matching mode bound')
    check(prefix=='P7IntertwinerRequest-v1\n'+native['certificate']['execution']['input_canonical'],'actual queried atlas equals independent raw native matrix atlas')
    check(e['region']==native['certificate']['execution']['region'],'actual native atlas region identity')
    addresses=re.fullmatch(r'([0-9]+):([0-9]+)->([0-9]+):([0-9]+)',edge);check(addresses is not None,'explicit component addresses')
    s=list(map(int,addresses.groups()[:2]));t=list(map(int,addresses.groups()[2:]));check(c['source_address']==s and c['target_address']==t,'addresses bound to actual request')
    by={x['component']:x for x in native['certificate']['components']};source=by[':'.join(map(str,s))];target=by[':'.join(map(str,t))]
    check(c['source_generator_count']==len(source['cycle_holonomies']) and c['target_generator_count']==len(target['cycle_holonomies']),'actual native generator counts')
    provenance='DECLARED' if mode=='DECLARED_BIJECTION' else 'NATIVE';check(doc['provenance']==e['provenance']==provenance,'declared identification cannot become native')
    if mode=='DECLARED_BIJECTION':check(bool(doc['assumptions']),'conditional matching premise retained')
    check(all(c[k] is False for k in ['native_transporter_chosen','physical_connection_derived','arbitrary_external_matrices_accepted']),'no invented connection or generic input engine')
    check((c['matrix_dimension'],c['probe_cap'],c['scalar_bit_cap'],c['compositum_degree_cap'])==(5,10000,4096,128),'fixed native arithmetic limits')
    if mode=='NOT_SUPPLIED':
        check(permutation=='null' and c['exact_status']=='GENERATOR_CORRESPONDENCE_NOT_SUPPLIED' and c['linear_space_complete'] is False and c['hom_dimension']==-1 and not c['hom_basis'] and c['invertible_status']=='NOT_COMPUTED' and 'parameterized_plane_graph' not in c,'absent matching is not a zero space or mathematical obstruction')
        return {'checks':checks,'mode':mode,'linear_complete':False,'invertible':'NOT_COMPUTED','scope':'explicit caller-input absence,not universal nonexistence'}
    match=list(range(len(source['cycle_holonomies']))) if mode=='NATIVE_SELF' else ast.literal_eval(permutation)
    if mode=='NATIVE_SELF':check(s==t and permutation=='null','native identity matching only on same actual component')
    check(isinstance(match,list) and all(type(j) is int for j in match) and sorted(match)==list(range(len(source['cycle_holonomies']))) and len(match)==len(target['cycle_holonomies']) and match==c['generator_map'],'complete explicitly matched generator bijection')
    if c['linear_space_complete'] is not True:
        check(c['exact_status'].startswith('RESOURCE_LIMIT_') and c['hom_dimension']==-1 and c['invertible_status']=='NOT_COMPUTED' and not c['hom_basis'] and 'parameterized_plane_graph' not in c,'resource limitation never becomes no-go')
        return {'checks':checks,'mode':mode,'linear_complete':False,'invertible':'NOT_COMPUTED','scope':'partial resource record,not mathematical acceptance'}
    check(len(c['field_generators_squared'])<=6,'common field cap before allocation');F=Field(c['field_generators_squared']);check(F.N<=128,'actual common field degree')
    S=Field(source['field_generators_squared']);T=Field(target['field_generators_squared']);A=[em(F,S,S.mat(H)) for H in source['cycle_holonomies']];B=[em(F,T,T.mat(target['cycle_holonomies'][j])) for j in match]
    square_classes={}
    for rad in S.rad+T.rad:
        root=positive_root(F,rad);mask=next(i for i,x in enumerate(root[:F.n]) if x)
        while mask:
            pivot=mask.bit_length()-1
            if pivot not in square_classes:square_classes[pivot]=mask;break
            mask^=square_classes[pivot]
    check(len(square_classes)==len(F.rad),'common field is the actual compositum,not an unrequested extension')
    check(A==[F.mat(H) for H in c['source_generators']] and B==[F.mat(H) for H in c['target_generators']],'actual native matrices independently embedded and matched,not tuple aliases')
    equations=Span(F)
    for a,b in zip(A,B):
        for i in range(5):
            for j in range(5):
                row=[F.z]*25
                for k in range(5):row[i*5+k]=F.add(row[i*5+k],a[k][j]);row[k*5+j]=F.sub(row[k*5+j],b[i][k])
                equations.add(row)
    d=25-len(equations);check(c['hom_dimension']==d and c['equation_rank']==len(equations),'complete solution dimension from independently assembled linear equations')
    basis=[F.mat(H) for H in c['hom_basis']];span=Span(F)
    for H in basis:
        check(len(H)==5 and all(len(row)==5 for row in H),'matrix dimensions');check(span.add(flat(H)),'basis linearly independent')
        check(all(F.mm(H,a)==F.mm(b,H) for a,b in zip(A,B)),'each basis matrix solves all actual equations')
        check(all(abs(q.numerator).bit_length()<=4096 and q.denominator.bit_length()<=4096 for x in flat(H) for q in x),'basis bit cap')
    check(len(span)==d,'basis spans full independently computed kernel')
    check(c['graph_assertion_id']=='T8327.PARAMETERIZED-GRAPH.'+digest(c['request_canonical']) and c['graph_falsifier_id']=='S101.GRAPH-PQ.PARAMETERS-OPENS-FRONTIER','graph-specific assertion/falsifier binds actual request')
    check(c['exact_status_scope']=='Linear Hom and invertibility classification only;relative graph expansion has its own completion status','linear classification does not claim solved graph geometry')
    graph=verify_family(F,basis,c['parameterized_plane_graph'],check,graph=True)
    check(c['linear_classification']==('ZERO_SPACE' if d==0 else 'UNIQUE_UP_TO_SCALAR' if d==1 else 'MODULI'),'zero/scalar/moduli branches')
    def witness(raw,label,invertible):
        H=F.mat(raw);rank=F.rank(H);check(span.has(flat(H)),label+' in complete actual linear space');check(all(F.mm(H,a)==F.mm(b,H) for a,b in zip(A,B)),label+' intertwines actual tuples');check(rank==5 if invertible else 0<rank<5,label+' exact rank');return H
    inv=c['invertible_status'];check(inv in ('YES','NO','RESOURCE_LIMIT'),'typed invertibility status')
    if inv=='YES':
        H=witness(c['invertible_witness'],'invertible witness',True);det=determinant(F,H);check(det!=F.z and det==F.read(c['invertible_determinant']),'independent permutation determinant,not Java wedge answer')
        verify_relative_graph_geometry(F,source,A,d,c['relative_graph_geometry'],check,target_cycles=B,unit_witness=H,source_projectors=[em(F,S,S.mat(b['e0'])) for b in source['central_blocks']])
    else:
        check(c['invertible_witness'] is None,'no fictitious witness')
        check(c['relative_graph_geometry']=={'status':'EMPTY_NO_UNIT_INTERTWINER' if inv=='NO' else 'RESOURCE_LIMIT_UNIT_LOCUS_NOT_CLASSIFIED','components':[],'invertibility_reason':c['invertibility_reason'],'frontier':c['frontier'],'native_physical_connection_derived':False},'empty unit graph or exact resource frontier,not an invented transporter')
    tested=c['candidates_tested'];grid=c['grid_points_tested'];check(0<=grid<=tested<=10000 and c['cartesian_grid_total']==str(6**d) and c['probe_seed']==1018337,'bounded probe/grid metadata')
    if inv=='NO':
        reason=c['invertibility_reason']
        if reason=='ZERO_SPACE':check(d==0,'zero-space obstruction')
        elif reason=='SINGULAR_LINE':check(d==1 and F.rank(basis[0])<5,'all multiples of singular line')
        else:
            check(reason=='FULL_CARTESIAN_GRID' and grid==6**d<=10000,'only exhaustive grid can exclude invertibility')
            for weights in itertools.product(range(6),repeat=d):
                H=[[F.sum(F.scale(basis[k][i][j],weights[k]) for k in range(d)) for j in range(5)] for i in range(5)]
                check(determinant(F,H)==F.z,'full independent degree-five grid replay')
    if inv=='RESOURCE_LIMIT':check(c['exact_status']=='RESOURCE_LIMIT_INVERTIBILITY' and bool(c['frontier']),'partial search never claims nonexistence')
    sk=c['nonzero_singular_over_K'];check(sk in ('YES','NO','UNKNOWN'),'K-rational singular branch')
    if sk=='YES':witness(c['nonzero_singular_witness'],'nonzero singular witness',False)
    elif sk=='NO':check(d==0 or d==1 and F.rank(basis[0])==5,'K-rational singular absence proved,not inferred from no sample')
    sg='NO' if d==0 or d==1 and F.rank(basis[0])==5 else 'YES';check(c['nonzero_singular_over_Kbar']==sg,'geometric homogeneous determinant theorem,not rational-point assertion')
    check(c['exact_status']==('RESOURCE_LIMIT_INVERTIBILITY' if inv=='RESOURCE_LIMIT' else 'CLASSIFIED'),'explicit computation scope')
    return {'checks':checks,'mode':mode,'linear_complete':True,'dimension':d,'invertible':inv,'singular_over_K':sk,'singular_over_Kbar':sg,'relative_graph':graph,'full_170_acceptance':False}


def main(argv=None):
    p=argparse.ArgumentParser();p.add_argument('--input',required=True);p.add_argument('--matrices',required=True);p.add_argument('--output',required=True);a=p.parse_args(argv)
    prior=verify_native_matrices(a.matrices);native=json.loads(Path(a.matrices).read_text());path=Path(a.input);files=sorted(path.glob('*.json')) if path.is_dir() else [path]
    if not files:raise AssertionError('actual Java addressed intertwiner observations required')
    reports=[]
    for file in files:
        raw=file.read_text();r=verify_document(json.loads(raw),native);r['input_sha256']=digest(raw);reports.append(r)
    if path.is_dir() and {r['mode'] for r in reports}!=MODES:raise AssertionError('native self,declared bijection and explicit absent matching observations all required')
    out={'profile':'p7-addressed-intertwiners','native_matrix_check':prior,'observations':reports,'checks':sum(r['checks'] for r in reports),'failures':0,'full_170_acceptance':False};Path(a.output).write_text(json.dumps(out,indent=2)+'\n');return 0


if __name__=='__main__':raise SystemExit(main())
