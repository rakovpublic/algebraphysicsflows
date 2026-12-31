#!/usr/bin/env python3
"""Replay immutable S120 rows and later item-level evidence. Run at repository root."""
import argparse
from collections import Counter
from hashlib import sha256
import json
from pathlib import Path

AUDIT = Path('docs/audit')
SOURCE = AUDIT / 'session120/SESSION120_TASK_LEDGER.json'
DEFAULT = 'NOT_YET_TRIAGED'
SCOPED = 'SCOPED_CONDITIONAL_RESULT_NATIVE_TARGET_OPEN'


def replay(include_session131=False, include_resumption=False):
    if include_resumption and not include_session131:
        raise ValueError('Resumption evidence follows the initial Session131 overlay')
    loaded = {}
    digests = {}

    def load(path):
        path = Path(path)
        if str(path) not in loaded:
            raw = path.read_bytes()
            digests[str(path)] = sha256(raw).hexdigest()
            loaded[str(path)] = json.loads(raw)
        return loaded[str(path)]

    source = load(SOURCE)
    inherited = source['inherited_obligations']
    original = source['initial_obligations']
    assert len(inherited) == 2207 and len(original) == 4096
    ids = {r['id']: i for i, r in enumerate(original)}
    assert len(ids) == len(original)
    changes = [[] for _ in original]
    conflicts = []

    def append(path, record, status, key=None):
        pointer = record['source_pointer']
        i = int(pointer.rsplit('/', 1)[1]); assert pointer == f'/initial_obligations/{i}'
        row = original[i]
        assert key is None or row['id'] == key
        assert 'original_row' not in record or record['original_row'] == row
        previous = changes[i][-1]['status'] if changes[i] else DEFAULT
        if 'previous_status' in record and record['previous_status'] != previous:
            conflicts.append({'ledger': str(path), 'id': row['id'], 'pointer': pointer,
                              'claimed_previous': record['previous_status'], 'replayed_previous': previous,
                              'resolution': 'Keep both observations; use later explicit item status.'})
        assert not record.get('original_closed', False)
        changes[i].append({'ledger': str(path), 'status': status,
                           'relation': record.get('continuation', record.get('related', record.get('conditional_continuation_id'))),
                           'evidence': record.get('evidence', record.get('scope_evidence')),
                           'residual': record.get('residual', record.get('crosswalk', record.get('exact_residual')))})

    # Load the continuation ledgers, including cross-references. Only explicit item statuses override original rows.
    for p in sorted(AUDIT.glob('session12*/**/*.json')):
        if 'evidence' not in p.parts and any(k in p.name for k in ('TASK_LEDGER', 'OVERLAY', 'QUEUE_DELTA', 'TASK_QUEUE_RUN')):
            load(p)
    for k, d in list(loaded.items()):
        if not isinstance(d, dict):
            continue
        for entry in d.get('overlay_order', []) + d.get('source_ledger_index', []):
            load(entry['path'])
            assert entry['sha256'] == digests[entry['path']], (k, entry['path'])
        for field in ('source_ledger', 'base_queue', 'prior_queue', 'prior_ledger', 'recovery_overlay',
                      'previous_overlay', 'prior_overlay', 'original_source'):
            if field + '_sha256' in d:
                load(d[field])
                assert d[field + '_sha256'] == digests[d[field]], (k, field)

    for s in (125, 126, 127):
        p = AUDIT / f'session{s}/TASK_QUEUE_RUN.json'
        d = load(p)
        assert len(d['original_items']) == len(original)
        for key, row in d['original_items'].items():
            i = ids[key]; o = original[i]
            assert row['source_pointer'] == f'/initial_obligations/{i}'
            assert (row['program'], row['target'], row['clause'], row['source_status']) == (o['program'], o['target'], o['clause']['clause'], o['status'])
            if row.get('triage_status', DEFAULT) != DEFAULT:
                append(p, row, row['triage_status'], key)
        assert len(d['inherited_reference_index']) == len(inherited)
        for i, row in enumerate(d['inherited_reference_index']):
            assert row['pointer_to_inherited_record'] == f'/inherited_obligations/{i}' and row['id'] == inherited[i]['id']

    p = AUDIT / 'session127/RECOVERY_QUEUE_OVERLAY.json'
    for key, row in load(p)['original_triage_delta'].items():
        append(p, row, row['triage_status'], key)
    p = AUDIT / 'session128/TASK_QUEUE_RUN.json'
    for row in load(p)['new_delta']:
        append(p, row, row['triage'], row['id'])
    p = AUDIT / 'session128/java17-continuation/QUEUE_DELTA.json'
    row = load(p)
    append(p, row, row['triage'])
    for f, status_key in [('session128/covector-continuation/QUEUE_DELTA.json', 'decision'),
                          ('session129/TASK_LEDGER.json', 'new_status'),
                          ('session129/CONTINUATION2_QUEUE_DELTA.json', 'new_status')]:
        p = AUDIT / f
        for row in load(p)['updates']:
            append(p, row, row[status_key])

    def counts():
        return dict(sorted(Counter(c[-1]['status'] if c else DEFAULT for c in changes).items()))

    baseline_counts = counts()
    reported = load(AUDIT / 'session129/CONTINUATION2_QUEUE_DELTA.json')['effective_counts']
    if include_session131:
        for i, status, tid, residual in [
            (1765, SCOPED, 'T15776', 'A sign twist preserves endomorphism conjugation but multiplies the equivariant index character; actual common family lift remains unconstructed.'),
            (2038, SCOPED, 'T15768', 'Relative vector, Spin, kinetic metric, J, grading and labelled actions checked on supplied histories; native event/line/physical arrow not selected.'),
            (2039, SCOPED, 'T15769', 'Exact two-step central sign control: vector map, rays and annihilator data agree while actual representatives do not. No native uniqueness.'),
            (2040, SCOPED, 'T15770', 'Composed supplied equipped conjugation on labelled actions and full family; no native fold-to-gauge image.'),
            (2041, SCOPED, 'T15770', 'Central-sign blind endomorphism transport and criterion stated only for the supplied represented fibre.'),
            (2042, SCOPED, 'T15770', 'Kinetic metric, anti-linear J, grading, left/right and family equations at the same supplied root; no physical connection or boundary identification.'),
            (2043, SCOPED, 'T15770', 'Central sign is detected by vector representatives but not endomorphism conjugation; comparison does not establish a physical signed fold.'),
            (2045, SCOPED, 'T15774', 'Conditional equivariant marking section criterion on given authentic fibres; the native event and comparison parents do not exist in this construction.'),
            (2069, SCOPED, 'T15775', 'Charge conjugation reverses S119 fixed-sign local parity at every jet degree on supplied S113/S119 factors; physical domain and fold identification remain open.')]:
            append('SESSION131', {'source_pointer': f'/initial_obligations/{i}', 'continuation': tid, 'evidence': 'DERIVATION.md', 'residual': residual}, status)
    if include_resumption:
        for i, key, status, tid, residual in [
            (1946, 'T13486', SCOPED, 'T15795', 'Exact exterior fermion weight lattice and its full torus annihilator; the represented scalar adds no faithfulness constraint. Not a native source gauge action.'),
            (1950, 'T13490', SCOPED, 'T15796', 'Exact unimodular comparison between represented quotient cocharacters and determinant-one block torus cocharacters; the connected group comparison does not supply a native gauge realization.'),
            (1950, 'T13490', SCOPED, 'T15808', 'The identical actual A1 module comparison yields a unimodular period comparison and the same full spinor weight multiset in the generated represented lift. Different oriented parent rejected; no native gauge admission.'),
            (1954, 'T13494', SCOPED, 'T15795', 'Dual period lattice on the actual connected quotient, including mixed fractional cover periods. No native gauge normalization or source identification.'),
            (1958, 'T13498', SCOPED, 'T15809', 'The actual same-parent period comparison matches complete integral weight multisets separately in each of the six exterior sectors. It does not identify physically gauged source fields.'),
            (2026, 'T13566', SCOPED, 'T15799', 'Actual S89 endpoint phase kernels compared on the same edge in both orders. Oriented first-vector and common-phase cuts differ despite equal dimension. No native orientation selection.'),
            (2026, 'T13566', SCOPED, 'T15803', 'Actual central-line nullities distinguish either vector cut from the common-phase cut even under invertible linear or conjugate-linear conjugacy on the spinor module. No native phase selection.'),
            (2027, 'T13567', SCOPED, 'T15800', 'Actual authenticated adapted pair has independent primitive compact Spin endpoint characters on the even-sum rotation lattice; no native endpoint phases selected.'),
            (2027, 'T13567', SCOPED, 'T15804', 'The compact common-phase stabilizer has two center components; either actual single-vector cut has connected center. Thus even the compact groups differ; no native phase choice is inferred.'),
            (2030, 'T13570', SCOPED, 'T15801', 'Actual A1 ray exchanges have opposite normalized Spin squares when the vector involution is changed by a shared-annihilator half-turn. A sign change over the same vector involution cannot do this; no physical marked equivalence.'),
            (2031, 'T13571', SCOPED, 'T15810', 'Two actual exchanges match the reversed cut, its primitive charge and all six sector projectors, yet their relative action is nonscalar in three sectors. Projector and charge data alone do not select the marked field map.'),
            (2031, 'T13571', SCOPED, 'T15812', 'The existing same-family rank-one singlet form transports to the endpoint-square line. The relative exchange fixes that line but negates a chosen nonzero form. No adopted coefficient or physical marked equivalence.'),
            (1298, 'T12838', SCOPED, 'T15791', 'Actual moving-frame overlap profile square and a genuine site-only inclusion leakage witness; no recovered physical operator or local moving-profile term.'),
            (1764, 'T13304', SCOPED, 'T15784', 'Actual nontrivial supplied graph fibre holonomy enters the reconstructed coefficient differential and kernels; no native common family factor.'),
            (1766, 'T13306', SCOPED, 'T15784', 'Actual orientation-sensitive local coefficient lift square, group composition and fixed-cell comparison; no universal physical sector/family equivalence.'),
            (1766, 'T13306', SCOPED, 'T15786', 'Actual equipped J-fixed real descent and weighted adjoint under S122 frame change, retaining T15784 group squares; no native certified group action or common SM sector factor.'),
            (1766, 'T13306', SCOPED, 'T15787', 'Complete actual S122 linear/semilinear parallel Hom with J and grading; equal graph index need not give an equipped isometry or common physical family.'),
            (1767, 'T13307', SCOPED, 'T15785', 'Actual S122 link and incidence square reproduces the holonomy fixed kernel; equal ordinary cochain index does not identify it or implement a native family.'),
            (2039, 'T13579', SCOPED, 'T15783', 'Actual supplied vector-relator sign correction or exact joint obstruction in the common rooted Clifford model; no native transport lift.'),
            (2042, 'T13582', SCOPED, 'T15787', 'Exact actual connection/real/graded squares for the supplied same-graph S122 links; no native fold, physical gauge or boundary arrow.'),
            (2042, 'T13582', SCOPED, 'T15789', 'Same equipped Hom restricted by the independently required odd kinetic and weighted even Wilson squares; no missing native field/domain replaced.'),
            (2044, 'T13584', 'BLOCKED_MISSING_NATIVE_EVENT_TO_MARKING_MAP', 'T15779', 'Neither the admitted local transition types nor the supplied pair and jet comparisons produce the actual pre/post event-to-marking map.'),
            (2046, 'T13586', SCOPED, 'T15777', 'Same-root supplied Frame/Spin, Fock, determinant-line and covector comparisons are implemented. Native gauge and boundary/domain squares are open.'),
            (2047, 'T13587', SCOPED, 'T15783', 'Commuting supplied vector half-turns have central-negative Spin commutator. Joint finite relation tests cannot authorize a native coupled-fold lift.'),
            (2048, 'T13588', SCOPED, 'T15778', 'Existing ordinary Spin action on supplied S119 signed jets is implemented; no native admitted field/domain or selected physical chirality.'),
            (2050, 'T13590', SCOPED, 'T15781', 'Exact normal/value symbol leakage and a trace-only counterexample on supplied signed jets; native operator-domain/boundary comparison remains open.'),
            (2052, 'T13592', SCOPED, 'T15780', 'Actual finite S122 GW modified-to-ordinary coefficient grading map with computed cutoff defect; no native equivalence to spacetime Weyl.'),
            (2053, 'T13593', SCOPED, 'T15780', 'Cutoff complement graded inverse and exact ambient multiplicity obstruction; requires actual supplied S122 overlap and positive metric.'),
            (2054, 'T13594', SCOPED, 'T15780', 'Exact covariance under the existing equipped S122 coordinate changes; no physical Lorentz, boundary, or field identification.'),
            (2054, 'T13594', SCOPED, 'T15790', 'Actual Wilson Hom carries the certified overlap sign, modified grading, spectral square and cutoff with equal mass and spacing; no spacetime Weyl selection.'),
            (2055, 'T13595', SCOPED, 'T15793', 'Actual equal-input-Hessian S122 controls give different certified overlap zero-mode spaces at a common comparison mass; no physical lattice-to-Weyl claim.'),
            (2056, 'T13596', SCOPED, 'T15782', 'The supplied sign fixes the trace eigenvalue and opposite signs have an exact linear Spin Hom obstruction; no native sign selection.'),
            (2060, 'T13600', SCOPED, 'T15782', 'The complementary supplied Weyl trace is an anti-linear charge partner and not complex-linearly Spin equivalent; physical mirror sector remains open.'),
            (2222, 'T13762', SCOPED, 'T15815', 'Actual same-family full Clifford tensor occupies all nine nonzero S105 gauge Hom channels among 84, without freedom to choose separate coefficients from that one tensor.'),
            (2222, 'T13762', SCOPED, 'T15816', 'On the actual nine-dimensional gauge channel space, full Clifford covariance has exact rank eight and leaves the original Clifford tensor line. This is a comparison premise, not admitted physical coupling.'),
            (2223, 'T13763', SCOPED, 'T15817', 'The actual weak-only tensor has a compact mixed-generator defect; full Spin covariance and deleting the five colour channels leave only zero. Both A1 exchanges agree on the weak Clifford pullbacks; no native Higgs selection.'),
            (2223, 'T13763', SCOPED, 'T15818', 'The extra full Clifford premise with trivial action on the actual generated common factor selects a six-dimensional symmetric family coefficient subspace of the 78-dimensional split S106 evaluator space; nine ambient probes checked. Not native Yukawa or family selection.'),
            (2618, 'T14158', SCOPED, 'T15791', 'Actual full Grassmann Hessian congruence and separate profile leakage checked on the supplied same-parent overlap actions; no native admitted physical action.'),
            (2619, 'T14159', SCOPED, 'T15792', 'The actual finite Wilson operator is not recoverable from its full Grassmann Hessian: exact transpose split and equal-Hessian/different-operator control. No native action or operator selected.'),
            (2619, 'T14159', SCOPED, 'T15793', 'Verified different overlap zero-mode spaces from equal pre-overlap Hessians; no native physical action or operator recovered.'),
        ]:
            append('SESSION131_RESUMPTION', {'source_pointer': f'/initial_obligations/{i}', 'continuation': tid, 'evidence': 'RESUMPTION_DERIVATION.md', 'residual': residual}, status, key)
    rows = []
    for i, (row, events) in enumerate(zip(original, changes, strict=True)):
        rows.append({'id': row['id'], 'pointer': f'/initial_obligations/{i}', 'program': row['program'],
                     'clause': row['clause']['clause'], 'target': row['target'], 'immutable_source_status': row['status'],
                     'current_overlay_status': events[-1]['status'] if events else DEFAULT,
                     'original_closed': row['full_actual_source_obligation_discharged'], 'overlays': events})
    wording = Counter((r['target'], r['stream_scope'], r['clause']['contract']) for r in original)
    return {'source': str(SOURCE), 'loaded_input_hashes': digests, 'original_rows': len(original),
            'immutable_status_counts': dict(sorted(Counter(r['status'] for r in original).items())),
            'original_rows_with_source_proof_references': sum(bool(r['new_proof_references']) for r in original),
            'exact_duplicate_contract_text_groups': sum(n > 1 for n in wording.values()),
            'supersession_policy': 'Only explicit original-clause supersession counts; later continuation or a narrower theorem does not close an original.',
            'inherited_references_separate': len(inherited), 'baseline_replayed_counts': baseline_counts,
            'baseline_reported_counts': reported, 'reported_counts_equal_replay': baseline_counts == reported,
            'previous_status_conflicts': conflicts,
            'effective_counts': counts(), 'original_closed': sum(r['original_closed'] for r in rows),
            'rows': rows}


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('output', type=Path)
    parser.add_argument('--include-verified-s131', action='store_true', help='enable only after S131 evidence has verified')
    parser.add_argument('--include-verified-resumption', action='store_true', help='enable only with the verified resumption evidence')
    args = parser.parse_args()
    report = replay(args.include_verified_s131, args.include_verified_resumption)
    args.output.write_text(json.dumps(report, indent=2) + '\n')
    print(json.dumps({k: v for k, v in report.items() if k not in ('rows', 'loaded_input_hashes')}, indent=2))
