#!/usr/bin/env python3
"""Independently replay original item statuses through S134; no inherited rows are closed.

Status policy: an explicit later scoped delta replaces the row's earlier BLOCKED
status as its exclusive category; the earlier blocker remains an annotated
residual, not a second counted row.
"""
import hashlib
import json
from collections import Counter
from pathlib import Path

ROOT=Path(__file__).resolve().parent.parent
BLOCKED='BLOCKED_ACROSS_RECORDED_CATEGORIES'
SCOPED='SCOPED_CONDITIONAL_RESULT_NATIVE_TARGET_OPEN'
DEFAULT='NOT_YET_TRIAGED'

def load(name):return json.loads((ROOT/name).read_text())
def expand(s):
    prefix,indices=s.rsplit('/',1)
    assert prefix=='/initial_obligations'
    a,b=map(int,indices.split('..'))
    assert 0<=a<=b<4096
    return range(a,b+1)

def replay():
    immutable_path=ROOT/'docs/audit/session120/SESSION120_TASK_LEDGER.json'
    digest=hashlib.sha256(immutable_path.read_bytes()).hexdigest()
    baseline=load('SESSION132_EFFECTIVE_LEDGER.json')
    inherited=load('SESSION133_ORIGINAL_QUEUE_DELTA.json')
    current=load('SESSION134_ORIGINAL_QUEUE_DELTA.json')
    original=json.loads(immutable_path.read_text())['initial_obligations']
    assert len(original)==len(baseline['rows'])==4096
    assert digest==current['base_ledger_sha256']==inherited['base_ledger_sha256']
    rows=baseline['rows']
    statuses=[row['current_overlay_status'] for row in rows]
    for i,(record,row) in enumerate(zip(original,rows)):
        assert row['pointer']==f'/initial_obligations/{i}'
        assert row['id']==record['id'] and row['target']==record['target']
    inherited_blocker_reasons={i:s for i,s in enumerate(statuses) if s.startswith('BLOCKED_')}
    assert inherited_blocker_reasons=={
        240:'BLOCKED_MISSING_SOURCE_EQUATION',
        2000:'BLOCKED_MISSING_SOURCE_EQUATION',
        2001:'BLOCKED_MISSING_SOURCE_EQUATION',
        2002:'BLOCKED_MISSING_NATIVE_EVENT_TO_MARKING_MAP',
        2004:'BLOCKED_MISSING_AUTHENTICATED_PRIMAL_MAP',
        2008:'BLOCKED_MISSING_SOURCE_PARITY_MAP',
        2012:'BLOCKED_DEPENDENCY',
        2032:'BLOCKED_MISSING_SOURCE_EQUATION',
        2044:'BLOCKED_MISSING_NATIVE_EVENT_TO_MARKING_MAP'},inherited_blocker_reasons
    replaced_blockers=[]
    def apply(entry,kind):
        a=list(expand(entry['pointer_range']))
        lo,hi=entry['task_range'].split('-')
        prefix=lo[0]
        assert prefix==hi[0]=='T'
        assert int(lo[1:])==int(original[a[0]]['id'][1:])
        assert int(hi[1:])==int(original[a[-1]]['id'][1:])
        for i in a:
            if statuses[i].startswith('BLOCKED_'):replaced_blockers.append((kind,i,statuses[i]))
            assert statuses[i]==DEFAULT or statuses[i]==SCOPED or statuses[i].startswith('BLOCKED_')
            statuses[i]=entry.get('new_status',entry.get('delta_status'))
            assert statuses[i]==SCOPED and not entry.get('original_closed',False)
    for row in inherited['queue_deltas']:apply(row,'S133')
    after133=Counter(BLOCKED if s.startswith('BLOCKED_') else s for s in statuses)
    assert dict(after133)=={DEFAULT:3992,SCOPED:98,BLOCKED:6}, after133
    for row in current['new_scoped_advances']:
        first=list(expand(row['pointer_range']))[0]
        assert row['program']==original[first]['program']
        assert row['target']==original[first]['target']
        apply(row,'S134')
    counts=Counter(BLOCKED if s.startswith('BLOCKED_') else s for s in statuses)
    assert counts=={DEFAULT:3968,SCOPED:122,BLOCKED:6},counts
    assert sum(counts.values())==4096 and len(replaced_blockers)==3
    assert [i for kind,i,_ in replaced_blockers]==[2000,2001,2002]
    assert current['unresolved_inherited_blocker_annotations']==len(inherited_blocker_reasons)
    for i,reason in inherited_blocker_reasons.items():
        assert statuses[i]==(SCOPED if i in (2000,2001,2002) else reason),(i,statuses[i])
    assert current['new_full_discharge_count']==0
    return digest,after133,counts,replaced_blockers

if __name__=='__main__':
    digest,earlier,now,replaced=replay()
    print('PASS immutable source sha256',digest)
    print('S133 replay',dict(earlier),'vs reported 3989/98/9')
    print('S134 replay',dict(now),'3 former blockers now scoped but still residually blocked:',replaced)
