#!/usr/bin/env python3
"""Replay the exact S124 receipts from source, recording each checker and comparison separately."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor

CASES = [
    (0, 'independent124', 'INDEPENDENT_EXACT'),
    (1, 'independent124_c1', 'INDEPENDENT_EXACT'),
    (1, 'verify124_c1_circles', 'SPIN_CIRCLES'),
    (2, 'independent124_c2', 'RESET_RELATIONS_EXACT'),
    (2, 'verify124_c2_unitaries', 'UNITARY_COMPARATORS'),
    (3, 'independent124_c3', 'STRICT_MATCH_EXACT'),
    (3, 'verify124_c3_common_carrier', 'COMMON_CARRIER_EXACT'),
    (3, 'verify124_c3_paths', 'SERIAL_PATHS_EXACT'),
    (4, 'independent124_c4_support', 'SUPPORT_EXACT'),
    (4, 'verify124_c4_support_arrows', 'ARROW_SUPPORT_EXACT'),
    (4, 'verify124_c4_local_blocks', 'SINGLE_BLOCKS_EXACT'),
    (4, 'verify124_c4_straight', 'STRAIGHT_JETS_EXACT'),
    (4, 'verify124_c4_observability', 'OBSERVABILITY_EXACT'),
    (4, 'verify124_c4_joint_blocks', 'JOINT_BLOCKS_EXACT'),
    (4, 'verify124_c4_fock_edge', 'FOCK_EDGE_EXACT'),
    (5, 'independent124_c5_extensions', 'EXTENSION_EXACT'),
    (5, 'verify124_c5_diagram', 'DIAGRAM_EXACT'),
    (5, 'verify124_c5_forks', 'FORK_EXACT'),
    (5, 'verify124_c5_radials', 'FINITE_RADIAL_EXACT'),
    (5, 'verify124_c5_stabilizers', 'STABILIZER_EXACT'),
    (6, 'verify124_c6_mixture', 'MIXTURE_EXACT'),
    (6, 'verify124_c6_isotropy', 'ISOTROPY_EXACT'),
    (7, 'verify124_c7_calibration', 'CALIBRATION_EXACT'),
    (7, 'verify124_c7_square', 'SQUARE_EXACT'),
    (7, 'verify124_c7_tangent_prototype', 'TANGENT_PROTOTYPE_EXACT'),
]


def digest(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('output', type=Path, help='new output directory')
    parser.add_argument('--workers', type=int, default=3)
    args = parser.parse_args()
    args.output.mkdir(parents=True, exist_ok=False)
    head = subprocess.check_output(['git', 'rev-parse', 'HEAD'], text=True).strip()
    first = args.output / 'independent124_c1.json'

    def replay(case):
        continuation, name, receipt = case
        checker = Path('tools/session124', name + '.py')
        expected = Path('docs/audit/session124')
        if continuation:
            expected /= f'continuation{continuation}'
        expected /= f'evidence/{receipt}.json'
        fresh = args.output / (name + '.json')
        log = args.output / (name + '.log')
        command = [sys.executable, '-u', str(checker), '--receipt', str(fresh)]
        if name == 'verify124_c1_circles':
            command += ['--e1', str(first)]
        with log.open('wb') as out:
            status = subprocess.run(command, stdout=out, stderr=subprocess.STDOUT,
                                    env={**os.environ, 'PYTHONDONTWRITEBYTECODE': '1'}).returncode
        data = {'epoch': head, 'command': command, 'exit': status, 'scope': str(expected),
                'checker_sha256': digest(checker), 'committed_sha256': digest(expected),
                'fresh_sha256': digest(fresh) if fresh.is_file() else None}
        if status == 0 and fresh.is_file():
            actual = fresh.read_bytes()
            original = expected.read_bytes()
            data['cmp_exit'] = int(actual != original)
            data['byte_flip_rejected'] = original != actual[:-1] + bytes([actual[-1] ^ 1]) if actual == original else None
        (args.output / (name + '.result.json')).write_text(json.dumps(data, indent=2) + '\n')
        print(f'{name}: exit={status} compare={data.get("cmp_exit")}', flush=True)
        return data

    # Checkers use repository raw inputs, except circles, which requires the fresh c1 receipt.
    with ThreadPoolExecutor(max_workers=args.workers) as pool:
        pending = {name: pool.submit(replay, case) for case in CASES if (name := case[1]) != 'verify124_c1_circles'}
        if pending['independent124_c1'].result().get('cmp_exit') == 0:
            circles = next(case for case in CASES if case[1] == 'verify124_c1_circles')
            pending[circles[1]] = pool.submit(replay, circles)
        results = [pending[case[1]].result() for case in CASES if case[1] in pending]
    (args.output / 'SUMMARY.json').write_text(json.dumps(results, indent=2) + '\n')
    return int(len(results) != len(CASES) or any(r.get('cmp_exit') != 0 for r in results))


if __name__ == '__main__':
    raise SystemExit(main())
