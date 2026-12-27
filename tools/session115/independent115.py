#!/usr/bin/env python3
"""One combined S115 verifier: new rotor/exterior/sector maps and source-bound semantics.
No predecessor driver import, status-boolean proof, private-parent claim or old census.
"""
import argparse, hashlib, json, time, re
from pathlib import Path
import sympy as s

counts = dict(matrix_identities=0, entry_comparisons=0, scalar_identities=0,
              semantic_assertions=0, private_parent_claims=0)
def sem(ok, label):
    assert ok, label
    counts['semantic_assertions'] += 1

def eq(a,b,label):
    assert a.shape == b.shape, (label,a.shape,b.shape)
    for x,y in zip(a,b):
        assert s.expand(x-y) == 0, (label,x,y)
    counts['matrix_identities'] += 1
    counts['entry_comparisons'] += a.rows*a.cols

def cm(a): return s.Matrix([[s.Rational(z[0])+s.I*s.Rational(z[1]) for z in row] for row in a])
def rm(a): return s.Matrix([[s.Rational(z) for z in row] for row in a])
def load(p): return json.loads(Path(p).read_text())
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()

EVEN=[m for m in range(32) if m.bit_count()%2==0]
# Exterior operators from bitset insertion/deletion signs, not exported gamma arrays.
def clifford():
    creation=[];annihilation=[]
    for j in range(5):
        c=s.zeros(32);a=s.zeros(32)
        for m in range(32):
            sign=(-1)**((m & ((1<<j)-1)).bit_count())
            if not m & (1<<j): c[m|(1<<j),m]=sign
            else: a[m^(1<<j),m]=sign
        creation.append(c);annihilation.append(a)
    gamma=[]
    for c,a in zip(creation,annihilation):gamma += [c+a,s.I*(c-a)]
    return creation,annihilation,gamma

def exterior(u):
    out=s.zeros(16)
    for i,m in enumerate(EVEN):
        rows=[j for j in range(5) if m>>j&1]
        for k,n in enumerate(EVEN):
            cols=[j for j in range(5) if n>>j&1]
            if len(rows)==len(cols):out[i,k]=u.extract(rows,cols).det() if rows else 1
    return out.applyfunc(s.expand)

def main():
    ap=argparse.ArgumentParser();ap.add_argument('--export',required=True);ap.add_argument('--records',required=True);ap.add_argument('--freeze',required=True);ap.add_argument('--out',required=True);a=ap.parse_args()
    start=time.time();data=load(a.export);records=Path(a.records);freeze=load(a.freeze)
    for name,h in freeze['files'].items():sem(sha(name)==h,'as-used file '+name)
    for name,h in freeze['inputs'].items():sem(sha(name)==h,'input authority '+name)
    creation,annihilation,gamma=clifford();R=s.zeros(10)
    for j in range(5):R[j,2*j]=R[j+5,2*j]=1;R[j,2*j+1]=s.I;R[j+5,2*j+1]=-s.I
    bridge=cm(data['bridge']);spins=[];vectors=[];us=[];adapted=[];sectors=[]
    for index,item in enumerate(data['arrows']):
        full=s.eye(32)
        for p,q,t0 in item['steps']:
            t=s.Rational(t0)
            full=(((1-t*t)*s.eye(32)+2*t*gamma[p]*gamma[q])/(1+t*t))*full
        spin=full.extract(EVEN,EVEN).applyfunc(s.expand)
        # Vector action independently extracted from Clifford conjugation by trace.
        inv=full.conjugate().T
        conjugated=[(full*g*inv).applyfunc(s.expand) for g in gamma]
        vector=s.Matrix(10,10,lambda i,j:s.expand(s.trace(gamma[i]*conjugated[j])/32))
        eq(spin,cm(item['spin']),'spin from new rotor word')
        eq(vector,rm(item['vector']),'vector from Clifford conjugation trace')
        eq(spin*cm(item['inverse_spin']),s.eye(16),'inverse spin')
        src=item['source'];dst=item['target'];F=cm(src['fock']);G=cm(dst['fock'])
        C=cm(src['creator']);D=cm(dst['creator']);U=((D.conjugate().T*D).inv()*D.conjugate().T*R*vector*R.inv()*C).applyfunc(s.expand)
        eq(D*U,R*vector*R.inv()*C,'creator solution full equation')
        eq(U,cm(item['creator_coordinates']),'creator comparison from Gram left inverse')
        eq(U.conjugate().T*(D.conjugate().T*D)*U,C.conjugate().T*C,'induced metric')
        for i in range(5):
            for j in range(5):
                if (i<2)!=(j<2):
                    assert U[i,j]==0,'cross E/N mixing';counts['scalar_identities']+=1
        # Rebuild NEW endpoint Fock map from transported vacuum and creation words.
        vacuum=s.zeros(32,1)
        for i,m in enumerate(EVEN):vacuum[m,0]=(spin*F[:,0])[i]
        operators=[sum((D[j,k]*creation[j]+D[j+5,k]*annihilation[j] for j in range(5)),s.zeros(32)) for k in range(5)]
        columns=[]
        for m in EVEN:
            v=vacuum
            for j in reversed(range(5)):
                if m>>j&1:v=operators[j]*v
            columns.append(v.extract(EVEN,[0]))
        rebuilt=s.Matrix.hstack(*columns)
        eq(rebuilt,G,'new target creator Fock construction')
        A=exterior(U);eq(A,cm(item['adapted_spin']),'exterior minors')
        eq(G*A,spin*F,'Fock/Spin naturality')
        eq(G*cm(dst['inverse']),s.eye(16),'new endpoint inverse')
        eq(rm(dst['plane']),vector*rm(src['plane'])*vector.T,'plane transport')
        eq(rm(dst['I']),vector*rm(src['I'])*vector.T,'I transport')
        eq(cm(dst['central_spin'])*spin,spin*cm(src['central_spin']),'central intertwiner')
        N=bridge*spin*bridge.inv();eq(N,cm(item['native_spin']),'actual native comparison')
        eq(N*cm(src['native_fock']),cm(dst['native_fock'])*A,'native Fock square')
        maps=[]
        for k,(bs,bt) in enumerate(zip(src['branches'],dst['branches'])):
            degrees=bs['degrees'];positions=[i for i,m in enumerate(EVEN) if [(m&3).bit_count(),(m>>2).bit_count()]==degrees]
            eq(cm(bt['inclusion']),G[:,positions],'target actual exterior inclusion')
            eq(cm(bt['projection']),cm(dst['inverse'])[positions,:],'target actual exterior projection')
            Z=cm(bt['projection'])*spin*cm(bs['inclusion']);eq(Z,cm(item['sectors'][k]),'complete sector comparison')
            eq(cm(bt['inclusion'])*Z,spin*cm(bs['inclusion']),'sector square')
            eq(cm(item['inverse_sectors'][k])*Z,s.eye(len(positions)),'two-sided sector inverse')
            maps.append(Z)
        spins.append(spin);vectors.append(vector);us.append(U);adapted.append(A);sectors.append(maps)
    eq(spins[1]*spins[0],cm(data['composite_spin']),'ordered spin composition')
    sem(spins[1]*spins[0] != spins[0]*spins[1],'new words genuinely noncommute')
    eq(us[1]*us[0],cm(data['composite_creator']),'creator composition')
    eq(adapted[1]*adapted[0],cm(data['composite_adapted']),'adapted composition')
    eq(spins[2]*spins[1],cm(data['closed_spin']),'nonroot history composition')
    eq(spins[2]*spins[1]*spins[0],s.eye(16),'inverse history closes')
    for k in range(6):eq(sectors[1][k]*sectors[0][k],cm(data['composite_sectors'][k]),'six composite sectors')
    source=data['arrows'][0]['source'];target=data['arrows'][0]['target'];U=us[0]
    factors=s.diag(cm(data['factor_a']),cm(data['factor_b']))
    expected=cm(target['fock'])*exterior(U*factors*U.inv())*cm(target['inverse'])
    eq(expected,cm(data['transported_action']),'actual target factor action')
    eq(expected*spins[0],spins[0]*cm(source['fock'])*exterior(factors)*cm(source['inverse']),'group-action comparison')
    r=cm(data['restriction']);vertices=data['vertices'];n=len(vertices)
    eq(r,s.Matrix(n,len(data['values']),lambda i,j:1 if vertices[i]==j else 0),'vertex restriction')
    values=[cm(x).T for x in data['values']]
    for v,w in enumerate(vertices):
        expected=spins[0].inv()*values[w];eq(expected,cm(data['pulled'][v]).T,'raw Spin/vertex pullback')
        reconstruction=s.zeros(16,1)
        for k in range(6):
            z=sectors[0][k].inv()*cm(data['split'][k][w]).T
            eq(z,cm(data['pulled_split'][k][v]).T,'actual sector pullback')
            eq(cm(data['split'][k][w]).T,cm(target['branches'][k]['projection'])*values[w],'target split domain')
            reconstruction += cm(source['branches'][k]['inclusion'])*z
        eq(reconstruction,expected,'six-sector pullback reconstruction')
    provenance=load(records/'SESSION115_INPUT_PROVENANCE.json')
    old=load('docs/audit/session114/SESSION114_INPUT_PROVENANCE_CONTINUATION.json')
    sem(provenance['rows'][:95]==old['rows'],'all historical provenance content/classes retained')
    sem(len({x['row_uid'] for x in provenance['rows']})==len(provenance['rows']),'unique provenance uids')
    for row in provenance['rows'][95:]:
        sem(row['initial_class']==row['final_class']=='Derived object','no new premise/input promotion')
        for uid in row['parent_uids']:sem(uid in {x['row_uid'] for x in provenance['rows']},'actual proof-parent uid exists')
    sem(provenance['resolved_parent_uids']['S113:77:D21'][1]=='S113:74:E25','D21 supplied-sum E25 occurrence2')
    coverage=load(records/'SESSION115_COVERAGE.json');ledger=load(records/'SESSION115_TASK_LEDGER.json')
    sem(len(ledger['assertions'])==128,'all initial obligations retained')
    sem([x['id'] for x in ledger['assertions']]==['T'+str(i) for i in range(9681,9809)],'collision-free IDs, no relabelled discoveries')
    for k,n0 in [('all168_S114_original_obligations',168),('all180_inherited_S113_assertions',180),('P0_P9',10),('nine_goals',9),('all47_saved_suggestions',47),('all43_source_recovered_original_blind_spots',43),('all36_execution_blind_topics',36),('six_inherited_risks',6)]:sem(len(coverage[k])==n0,'coverage '+k)
    # Recompute correspondence to source-bound preparation content, not agreement of verdict booleans.
    original43=load(freeze['authority_paths']['original43'])['coverage']['all43_original_blind_spots']
    sem(coverage['original43_source_records']==original43==load(records/'SOURCE_COVERAGE_43.json'),'original43 exact external source content')
    inherited_ledger=load('docs/audit/session114/SESSION114_TASK_LEDGER_CONTINUATION.json')
    inherited_coverage=load('docs/audit/session114/SESSION114_COVERAGE_CONTINUATION.json')
    sem(ledger['all_original_168_S114_assertions']==inherited_ledger['assertions'],'all168 exact original assertions retained')
    sem(ledger['all_original_180_S113_assertions']==inherited_coverage['s113_rows'],'all180 exact inherited original assertions retained')
    for item in ledger['assertions']:
        if item['id'] in ('T9699','T9702'):
            sem(not item['full_mathematical_obligation_proved'] and item['residual'],'family-three/commonB not fabricated')
    for risk in coverage['six_inherited_risks']:sem(bool(risk.get('S115_tasks')),'risk source linked to actual obligations')
    indexed={x['id']:x for x in ledger['assertions']}
    # Six logical firewalls: exact historical classes; domain scope; no fabricated
    # physical-three; no diagnostic exclusivity; no narrowed fullP7; no stage swap.
    background={x['input_id']:x for x in provenance['rows'] if x['input_id'] in ('E14','E17')}
    sem('signature(1,3)' in background['E14']['object_or_equation'],'ordinary Lorentzian signature retained as equipment')
    sem('ordinary Spin' in background['E17']['object_or_equation'],'ordinary Spin structure not silently replaced')
    sem(all(not indexed[k]['full_mathematical_obligation_proved'] for k in ('T9731','T9734','T9739','T9750','T9755','T9756')),'native Weyl/mirror and diagnostic exclusivity remain unproved')
    sem('15:0/DNT' in indexed['T9767']['subclaim_result'] and not indexed['T9767']['full_mathematical_obligation_proved'],'no narrower fullP7 repair')
    sem('12n' in indexed['T9780']['subclaim_result'] and not indexed['T9784']['full_mathematical_obligation_proved'],'original AD150 and no completed-S elimination shortcut')
    sem(all(x['physical_selection_role']=='NONE' for x in provenance['rows'][95:]),'no new physical selector by input promotion')
    sem(provenance['EL114_v1']['sufficient_physical_extension'] is None,'no rank-tuned physical predicate')
    # Source-hypothesis inventory: PAIR115 explicitly uses equipped source arrows, RAW115 is not physical U.
    sem(set(provenance['new_proofs']['PAIR115']['retained_equipment_uids']) >= {'S113:19:E07','S113:20:E08','S113:17:E05','S113:30:L11','S113:31:E11'},'real stronger transport parents retained')
    result=dict(status='PASS',counts=counts,elapsed_seconds=time.time()-start,export_sha256=sha(a.export),scope='S115 new actual pair/sector/raw-section equations and source-bound semantics only; no physical U/t selection, old census or predecessor checker')
    Path(a.out).write_text(json.dumps(result,indent=2)+'\n');print(json.dumps(result,indent=2))

if __name__=='__main__':main()
