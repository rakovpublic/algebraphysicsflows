#!/usr/bin/env python3
"""Resolve and hash-bind S120 originals and inherited references in the S125 run projection."""
import argparse
from collections import Counter
import hashlib
import json
from pathlib import Path
import re


def sha(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()


def resolve(doc, pointer):
    for token in pointer.split('/')[1:]:
        part = token.replace('~1', '/').replace('~0', '~')
        doc = doc[int(part)] if isinstance(doc, list) else doc[part]
    return doc


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('projection', type=Path, help='existing S125 run queue; active continuation state is preserved')
    args = parser.parse_args()
    queue = json.loads(args.projection.read_text())
    p = Path('docs/audit/session120/SESSION120_TASK_LEDGER.json')
    digest = sha(p)
    s120 = json.loads(p.read_text())
    originals = s120['initial_obligations']
    inherited = s120['inherited_obligations']
    expected = queue['original_obligations']
    counts = Counter(row['status'] for row in originals)
    assert len(originals) == expected['total'] == 4096
    assert len(inherited) == expected['references'] == 2207
    assert counts == {'NOT_EXECUTED_NO_COMPLETION_CLAIM':expected['not_executed'],
        'PARTIAL_SCOPED_CONTRIBUTION_NOT_FULL_OBLIGATION':expected['partial'],
        'SCIENTIFIC_DECISION_RECORDED_ORIGINAL_TARGET_UNPROVED':expected['scientific_or_original_unproved']}
    assert sum(bool(row['full_actual_source_obligation_discharged']) for row in originals) == 0
    assert [row['id'] for row in originals] == [f'T{i}' for i in range(11540,15636)]
    assert len({row['id'] for row in inherited}) == len(inherited)
    assert not {row['id'] for row in originals} & {row['id'] for row in inherited}
    clauses = {}
    ranges = {}
    records = {}
    sources = {}
    receipts = []
    for i,row in enumerate(inherited):
        src = row['source']; path = Path(src['path'])
        if path not in sources:
            if not path.is_file():
                sources[path] = (None, None)
            else:
                actual = sha(path)
                sources[path] = (actual, json.loads(path.read_text()))
        actual,doc = sources[path]
        status = 'NOT_RECOVERED' if doc is None else 'SOURCE_HASH_MISMATCH' if actual != src['sha256'] else 'MATCHED'
        if status == 'MATCHED':
            try:
                if resolve(doc,row['json_pointer'])['id'] != row['id']:
                    status = 'POINTER_ID_MISMATCH'
            except (KeyError,IndexError,ValueError,TypeError):
                status = 'POINTER_NOT_RECOVERED'
        receipts.append({'id':row['id'],'pointer_to_inherited_record':f'/inherited_obligations/{i}',
                         'source_validation':status})
        for span in row['S120_dependency_ranges']:
            bounds = tuple(map(int,re.findall(r'T(\d+)',span)))
            assert len(bounds) == 2 and 11540 <= bounds[0] <= bounds[1] <= 15635
            ranges.setdefault(span, {'start':bounds[0],'end':bounds[1],'inherited_reference_ids':[]})['inherited_reference_ids'].append(row['id'])
    for i,row in enumerate(originals):
        clause = row['clause']['clause']
        assert clauses.setdefault(clause,row['clause']) == row['clause']
        seq = int(row['id'][1:])
        prior = queue.get('original_items', {}).get(row['id'], {}) if queue.get('original_item_level_queue', {}).get('source_sha256') == digest else {}
        records[row['id']] = {'source_pointer':f'/initial_obligations/{i}','program':row['program'],
            'target':row['target'],'clause':clause,'source_status':row['status'],
            'run_status':'NOT_STARTED','priority':'UNTRIAGED',
            'dependency_range_refs':[key for key,v in ranges.items() if v['start'] <= seq <= v['end']]}
        records[row['id']].update({k:prior[k] for k in ('run_status','priority','blocker','proof_or_gap_reference') if k in prior})
    queue.update(original_item_level_queue={'status':'RECOVERED_STATIC_NOT_EXECUTABLE_BY_DEFAULT',
        'source_path':str(p),'source_sha256':digest,'record_count':len(records),
        'first':'T11540','last':'T15635','source_status_counts':dict(counts),
        'source_pointer_convention':'RFC 6901; every row resolves against source_path and source_sha256. The authoritative row supplies exact stream scope, residual, proof links, possible decisions and clause contract.',
        'scope':'All original allocation rows recovered, but a static status and a historical range cross-reference do not establish readiness or prove a task. Only the explicit S125 execution frontier is prioritized by this run.',
        'dependency_semantics':'Ranges below are historical reference-to-original associations; do not infer a directed scientific prerequisite or execution order from their membership.',
        'inherited_source_sha256':{str(k):v[0] for k,v in sources.items()},
        'inherited_reference_status_counts':dict(Counter(r['source_validation'] for r in receipts))},
        original_clause_contracts=clauses, original_items=records, inherited_reference_index=receipts,
        historical_dependency_ranges=ranges)
    args.projection.write_text(json.dumps(queue,indent=2)+'\n')
    print(f'{len(records)} original rows; {len(receipts)} inherited reference checks; {len(ranges)} historical ranges')
    print(queue['original_item_level_queue']['inherited_reference_status_counts'])


if __name__ == '__main__':
    main()
