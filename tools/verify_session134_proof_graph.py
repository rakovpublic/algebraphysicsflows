#!/usr/bin/env python3
"""Check dependency-graph well-formedness without treating conditional cuts as native proofs."""
import json
from collections import deque
from pathlib import Path

def verify():
    root=Path(__file__).resolve().parent.parent
    graph=json.loads((root/'SESSION134_PROOF_DEPENDENCY_GRAPH.json').read_text())
    nodes=graph['nodes'];edges=[tuple(e) for e in graph['edges']]
    assert len(nodes)==len(set(nodes)) and len(edges)==len(set(edges))
    assert all(len(e)==2 and all(n in nodes for n in e) and e[0]!=e[1] for e in edges)
    forward={n:set() for n in nodes};indeg={n:0 for n in nodes}
    for u,v in edges:forward[u].add(v);indeg[v]+=1
    ready=deque(n for n in nodes if not indeg[n]);visited=[]
    while ready:
        u=ready.popleft();visited.append(u)
        for v in sorted(forward[u]):
            indeg[v]-=1
            if indeg[v]==0:ready.append(v)
    assert len(visited)==len(nodes),'cyclic proof dependencies'
    for supplied,cut in (
        ('supplied oriented A1 edge','projective signed-marking cut'),
        ('supplied S122 link equipment','real-link compatibility cut'),
        ('supplied local real structure and metric','real-link compatibility cut'),
        ('exact equipped curvature and Bianchi','same-lineage curvature frame comparison'),
        ('registered S122 all-equipment frame endpoint','same-lineage curvature frame comparison')):
        assert cut in forward[supplied],(supplied,cut)
    conditional={'projective signed-marking cut','real-link compatibility cut',
                 'same-lineage curvature frame comparison','unique-axis sign obstruction'}
    native={'signed A1 edge','physical Standard Model'}
    for start in conditional:
        pending=list(forward[start]);seen=set()
        while pending:
            u=pending.pop()
            if u in seen:continue
            seen.add(u);pending.extend(forward[u])
        assert not (native&seen),(start,native&seen)
    ledger=json.loads((root/'SESSION134_EFFECTIVE_LEDGER.json').read_text())
    assert ledger['fully_discharged_original_contracts']==0
    assert sum(ledger['effective_overlay_categories'].values())==4096
    return len(nodes),len(edges)

if __name__=='__main__':print('PASS: proof graph is acyclic, parented and conditional cuts do not close native goals',verify())
