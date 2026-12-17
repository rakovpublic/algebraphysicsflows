#!/usr/bin/env python3
"""Session 82 pre-registration writer (T5007, T5009-T5015). Writes administrative records only; no results."""
import hashlib, json, os, re, subprocess, sys
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), '..', '..'))
EV = os.path.join(ROOT, 'docs/audit/evidence/session82'); PR = os.path.join(EV, 'preregistration')
os.makedirs(PR, exist_ok=True)
def w(path, text):
    p = os.path.join(ROOT, path); os.makedirs(os.path.dirname(p), exist_ok=True)
    open(p, 'w', encoding='utf-8').write(text if text.endswith('\n') else text + '\n')
def sha(path): return hashlib.sha256(open(os.path.join(ROOT, path), 'rb').read()).hexdigest()
def canon(o): return json.dumps(o, sort_keys=True, separators=(',', ':'), ensure_ascii=False)

# ---------------------------------------------------------------- frozen selector signature (T5011, T5061)
SIGNATURE = {
  "grammar": "G_min(3,1,3,2,12)",
  "degree_max": 3, "radius_max": 1, "variables_max": 3, "alternations_max": 2, "boolean_nodes_max": 12,
  "connectives": ["AND", "OR", "NOT", "IMPLIES"], "quantifiers": ["FORALL", "EXISTS"],
  "variable_domain": "edges e = (x, y) of the supplied radius-1 star of the selected vertex x (finite, input-supplied)",
  "constants": ["TRUE", "FALSE"],
  "atoms": [
    {"name": "A1E", "arity": 1, "source": "CCDRFinitePath.annihilator-81 (dim L_x cap L_y = 3)", "codomain": [0, 1], "degree": 2},
    {"name": "EQL", "arity": 1, "source": "CCDRFinitePath.annihilator-81 (dim L_x cap L_y = 5: projectively equal labels)", "codomain": [0, 1], "degree": 2},
    {"name": "BNZ", "arity": 1, "source": "hard-core spinor pairing B(x,y) != 0 (degree-2 invariant contraction)", "codomain": [0, 1], "degree": 2},
    {"name": "NEQ3", "arity": 2, "source": "CCDRFinitePath.annihilator-81 (dim N_e cap N_f = 3; FALSE unless both edges A1)", "codomain": [0, 1], "degree": 3},
    {"name": "NGE2", "arity": 2, "source": "CCDRFinitePath.annihilator-81 (dim N_e cap N_f >= 2; FALSE unless both edges A1)", "codomain": [0, 1], "degree": 3},
    {"name": "NGE1", "arity": 2, "source": "CCDRFinitePath.annihilator-81 (dim N_e cap N_f >= 1; FALSE unless both edges A1)", "codomain": [0, 1], "degree": 3},
    {"name": "TCOMP", "arity": 2, "source": "CCDRFinitePath.tau-transport-82 (two-step quotient-pairing transport L_y/N_e -> L_x/N_e -> L_z/N_f defined at the centre); first defined in S82: mathematically admissible, historically NOT predating (G6 fails if used as a premise)", "codomain": [0, 1], "degree": 3},
    {"name": "ID", "arity": 2, "source": "edge identity (logical)", "codomain": [0, 1], "degree": 0}],
  "forbidden": ["Sigma_SM membership", "rank labels of the comparator types", "family multiplicity 3", "Standard Model charges or hypercharges", "measured constants", "A3 / one-projective-line comparator", "target-derived constants"],
  "universe": {"name": "U82_star", "description": "radius-1 stars (x; y_1..y_n) with x the selected vertex label, every y_i pure, B(x, y_i) = 0, labels pairwise projectively distinct (N-DIST); built from Session80/81 native weight spinors",
               "models": ["LINE4 (four labels on one projective line through x)", "LINE2 (two labels on one line)", "EDGE1 (one edge)", "PLANE4 (S81 moment-curve plane countermodel)", "TWOLINE_B0 (two lines, labels B-orthogonal across lines)", "TWOLINE_BNZ (two lines, B != 0 across lines)", "GENERIC3 (three generic B-orthogonal labels)"]},
  "equivalence": "semantic: phi ~ psi iff they have the same truth value on every model of U82_star",
  "comparator": "evaluated only after the census is frozen: A3(star) iff rank span(x, y_1..y_n) = 2",
  "sensitivity_appendix": ["d<=4", "r<=2"],
}
SIG_HASH = hashlib.sha256(canon(SIGNATURE).encode()).hexdigest()

S1S11_SRC = 'docs/audit/SESSION71_PROMPT_T3131-T3300.md'
def s1s11():
    lines = open(os.path.join(ROOT, S1S11_SRC), encoding='utf-8').read().split('\n')
    rows = [(i + 1, l) for i, l in enumerate(lines) if re.match(r'^\| S(\d+) \|', l)]
    return rows

def main():
    prompt_src = sys.argv[1]
    w('docs/prompts/SESSION82_PROMPT_T5001-T5170.md', open(prompt_src, encoding='utf-8').read())
    ad = json.load(open(sys.argv[2], encoding='utf-8'))
    ad['prompt_section_2_verbatim'] = open(prompt_src, encoding='utf-8').read().split('## 2. AUTHOR DECISIONS — FROZEN FOR SESSION 82')[1].split('---')[0].strip()
    ad['adoption_change'] = 'NONE (AD-39: adoption NOT_YET)'
    w('docs/audit/AUTHOR_DECISIONS_S82.json', json.dumps(ad, indent=2, ensure_ascii=False))
    rows = s1s11()
    src_hash = sha(S1S11_SRC)
    w('docs/audit/evidence/session82/S1_S11_SOURCE.md', '# Frozen S1–S11 source (T5009)\n\nAuthoritative definition: `' + S1S11_SRC + '` §0.8 (Session 71 structural-SM gate), sha256 `' + src_hash + '`.\n'
      'S6 sub-obligations S6.count / S6.completeW / S6.align: AD-32 (docs/audit/AUTHOR_DECISIONS_S81.json, sha256 `' + sha('docs/audit/AUTHOR_DECISIONS_S81.json') + '`) and Session 82 prompt §3.2. Definitions are copied verbatim below, not rewritten.\n\n'
      + '\n'.join('* line %d: %s' % (n, l) for n, l in rows) + '\n')
    sig = dict(SIGNATURE); w('docs/audit/evidence/session82/preregistration/PR-MINSEL-82.json', json.dumps({"signature": sig, "sha256_canonical": SIG_HASH}, indent=2, ensure_ascii=False))
    ledger = json.load(open(os.path.join(os.path.dirname(__file__), 'prereg_ledger82.json'), encoding='utf-8'))
    w('docs/audit/TASK5001_PLUS_PREREGISTRATION_LEDGER.json', json.dumps(ledger, indent=2, ensure_ascii=False))
    print('signature sha256', SIG_HASH); print('S1-S11 rows', len(rows), src_hash)
if __name__ == '__main__': main()
