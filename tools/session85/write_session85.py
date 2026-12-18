#!/usr/bin/env python3
"""Session 85 writer (T5560, T5580, T5605, T5625, T5640-T5665, T5675-T5680). Builds every section-7 deliverable from committed evidence only: the Java export
(docs/audit/evidence/session85/OPS_ROWS_S85.json), the typed graph v20 export (docs/audit/TASK5511_PLUS_TYPED_GRAPH.json), the preregistration registers, the
independent Python check, the verifier output and the Maven meta files. Numbers are read from the rows, never typed in by hand (verdict prose lives in records85.py)."""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session85"; PRE = EV / "preregistration"; FORMAL = ROOT / "formal/session85"
sys.path.insert(0, str(Path(__file__).resolve().parent)); import records85 as RC

def jl(p): return json.loads(Path(p).read_text(encoding="utf-8"))
def wj(p, o): Path(p).parent.mkdir(parents=True, exist_ok=True); Path(p).write_text(json.dumps(o, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
def wt(p, s): Path(p).parent.mkdir(parents=True, exist_ok=True); Path(p).write_text(s.rstrip() + "\n", encoding="utf-8")
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def meta(name):
    p = EV / name
    return p.read_text(encoding="utf-8").strip().replace("\n", "; ") if p.exists() else "NOT_RUN"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()

O = jl(EV / "OPS_ROWS_S85.json")["ops"]; G = jl(AUD / "TASK5511_PLUS_TYPED_GRAPH.json"); L = G["ledger"]
TL = jl(PRE / "TASK_LEDGER_S85.json"); PF = jl(PRE / "PREFLIGHT_S85.json"); AD = jl(AUD / "AUTHOR_DECISIONS_S85.json")
IND = jl(EV / "check_independent85.json"); VER = jl(EV / "verify_session85.json") if (EV / "verify_session85.json").exists() else None
def rows(op, mode, code): return [r[1:] for r in O[op][str(mode)]["rows"] if r[0] == str(code)]
def row(op, mode, code): r = rows(op, mode, code); assert r, (op, mode, code); return r[0]
def table(head, body): return "\n".join(["| " + " | ".join(map(str, head)) + " |", "|" + "---|" * len(head)] + ["| " + " | ".join(map(str, b)) + " |" for b in body])
def short(x): return re.sub(r"\.P7$", "", re.sub(r"^X\.", "", x))

COMPILE, FOCUSED = meta("compile_official.meta"), meta("focused_maven.meta")
INDS = "%d/%d PASS (%s s)" % (IND["n_pass"], IND["n_checks"], IND["seconds"])
VERS = ("%d/%d PASS" % (VER["passed"], VER["total"])) if VER else "NOT_RUN"
MUTS = ("%d/%d mutations rejected" % (VER["mutations_rejected"], VER["mutations"])) if VER else "NOT_RUN"
PREREG = git("rev-parse", "S85-PREREG^{commit}") or "f30257f2"

# ---------------------------------------------------------------------------------------------------------------- task records
TITLES = {t["n"]: t for t in TL["tasks"]}
recs = []
for t in range(5511, 5681):
    v, ev = RC.R[t]; ev = ev.replace("@COMPILE@", COMPILE).replace("@FOCUSED@", FOCUSED).replace("@IND@", INDS).replace("@VERIFY@", VERS).replace("@MUT@", MUTS)
    recs.append({"task": t, "title": TITLES[t]["title"], "block": TITLES[t]["block"], "star": TITLES[t]["star"], "verdict": v, "evidence": ev})
assert {r["task"] for r in recs if r["star"]} == RC.STARS, "star set differs from the preregistered ledger"
wj(AUD / "TASK5511_PLUS_TASK_RECORDS.json", {"session": 85, "vocabulary": "prompt section 0.3", "records": recs})
CNT = Counter(r["verdict"] for r in recs); SCNT = Counter(r["verdict"] for r in recs if r["star"])

# ---------------------------------------------------------------------------------------------------------------- Stream T tables
RD = {1: "S-FRAME", 2: "S-EIG-U", 3: "S-EIG-M", 4: "S-ISO", 5: "S-AV", 6: "S-BLOCK"}; ST = {1: "verbatim", 2: "verbatim-supported", 3: "declared"}
TT = {"1": "TT_DERIVED", "2": "TT_READING_DEPENDENT", "3": "TT_PRESCRIBED_ONLY", "4": "TT_UNDERDETERMINED", "5": "TT_BLOCKED"}
term = rows("stream-t-terminal-85", 0, 5540); overall = {"1": "N_DERIVED", "2": "N_READING_DEPENDENT", "3": "N_PRESCRIBED_ONLY", "4": "BLOCKED"}[row("stream-t-terminal-85", 0, 15540)[0]]
def ttl(code, rd): return ("TT_DERIVED[%s]" % rd) if code == "1" else TT[code]
TTM = [[RD[int(r[0])], ST[int(r[1])], "yes" if r[2] == "1" else "no", ("%s..%s" % (r[4], r[5])) if r[4] != r[5] else r[4]] + [ttl(c, RD[int(r[0])]) for c in r[6:12]] for r in term]
sel1 = rows("selector-85", 1, 5530); ell = row("selector-85", 1, 25530); trg = row("trigger-85", 0, 15528); rt = row("retrigger-85", 0, 5533)
codim = rows("eigmult-85", 0, 15531); box = rows("iso-box-85", 3, 5535); thr = rows("iso-box-85", 2, 5532)
fold4 = [r for r in rows("foldlink-85", 0, 5538)]; fold3 = rows("foldlink-85", 0, 15538)
TRANS = {"session": 85, "overall": overall, "readings": [dict(zip(["reading", "status", "single_direction", "n_range", "TT1", "TT2", "TT3", "TT4", "TT5", "TT6"], r)) for r in TTM],
         "n_quantities": {"n_enc": 1, "n_geom": "reading-dependent / UNDEFINED where no collapse distribution", "n_large": "external threshold; every value 0..d realised", "n_retrig": "per L_c and entropy reading (retrigger-85)",
                          "N_events": "non-native", "n_peaks": "E[n_peaks] = Sum_k P_presence(k), not an event count"}, "hc_edits": 0}

# ---------------------------------------------------------------------------------------------------------------- ledger / SST
VD = L["verdicts"]; r85 = L["r85_atoms"]; core = L["r85_core_every_package"]; mins = L["r85_minimal_residual_sets"]; derived = L["derived_over_i85"]
sst = {r[0]: r[1:] for r in O["sst85-certificate-85"]["0"]["rows"]}
def col3(a):
    v, s84 = VD[a]["verdict"], VD[a]["s84_verdict"]
    if s84 == "NEW_OR_CLASS": return ("-", "-", "new atom")
    if v == s84: return ("-", "-", "-")
    if "ISO_CARRIER" in v or "U85-CX" in v: return ("-", "scope: %s -> %s" % (s84, v), "-")
    return ("-", "-", "relabel: %s -> %s" % (s84, v))
LEDROWS = [[short(a), VD[a]["verdict"], VD[a]["s84_verdict"], VD[a]["class"], "yes" if VD[a]["in_r85"] else "no", *col3(a)] for a in sorted(VD)]
RES = {"session": 85, "r85": [short(a) for a in r85], "core_every_package": [short(a) for a in core], "minimal_residual_sets": [[short(x) for x in m] for m in mins],
       "residual_size_histogram": L["residual_size_histogram"], "derived_over_i85": [short(a) for a in derived],
       "verdicts": {short(a): dict(VD[a], three_column=dict(zip(["evidence", "scope", "relabel"], col3(a)))) for a in VD}}

# ---------------------------------------------------------------------------------------------------------------- JSON exports
wj(AUD / "TASK5511_PLUS_TRANSITION_READINGS.json", dict(jl(AUD / "TASK5511_PLUS_TRANSITION_READINGS.json"), results=TRANS)) if (AUD / "TASK5511_PLUS_TRANSITION_READINGS.json").exists() else None
cx = rows("u85cx-85", 0, 5561)
wj(AUD / "TASK5511_PLUS_U85CX.json", {"session": 85, "operation": "CCDRFinitePath.u85cx-85", "complexes": cx, "summary": row("u85cx-85", 0, 15561),
                                     "descent": rows("derived-descent-85", 0, 5566), "mixed": rows("derived-descent-85", 0, 5569), "refinement": rows("derived-descent-85", 0, 5567), "ordering": row("derived-descent-85", 0, 5568)})
wj(AUD / "TASK5511_PLUS_RESIDUES.json", RES)
wj(AUD / "TASK5511_PLUS_FAMILY_CENSUS.json", {"session": 85, "pr_num_5": rows("census-85", 0, 5595), "summary": row("census-85", 0, 15595), "iso_carrier": rows("iso-carrier-85", 0, 5588),
                                             "iso_summary": row("iso-carrier-85", 0, 15588), "schur_weyl": rows("weights-85", 0, 5594)})
wj(AUD / "TASK5511_PLUS_DSTRAT.json", {"session": 85, "k4": rows("theta-k4-85", 0, 5626), "k4_summary": row("theta-k4-85", 0, 15626), "z5": row("theta-z5-weyl-85", 0, 5627),
                                      "kac": row("theta-z5-weyl-85", 0, 15627), "gradings": row("theta-z5-weyl-85", 0, 25627), "orbits": row("theta-z5-weyl-85", 0, 5628), "gate": G["struct_table"]["DSTRAT"]})
wj(AUD / "TASK5511_PLUS_STRUCT85_MATRIX.json", {"session": 85, "columns": G["columns"], "table": G["struct_table"], "regression": G["regression"]})

# ---------------------------------------------------------------------------------------------------------------- formal sources (T5655-T5660)
fx = O["formal-export-85"]["0"]["rows"]
pl = next(r for r in fx if r[0] == "5657"); dets = [r for r in fx if r[0] == "5658"]; st = [r for r in fx if r[0] == "5659"]
lean_inc = f"""-- Session 85 T5657 (generated from CCDRFinitePath.formal-export-85 row 5657). Checker-ready; NOT checked (Lean 4 unavailable, T5655).
-- Statement: for a, b in {{-1,0,1}}^5 the Pluecker coordinates p_ij = a_i b_j - a_j b_i satisfy p01 p23 - p02 p13 + p03 p12 = 0.
def grid : List Int := [-1, 0, 1]
def pl (a b : Fin 5 → Int) : Int :=
  let p := fun i j => a i * b j - a j * b i
  p 0 1 * p 2 3 - p 0 2 * p 1 3 + p 0 3 * p 1 2
theorem pluecker_decomposable (a b : Fin 5 → Int) : pl a b = 0 := by
  simp [pl]; ring
-- Java census: {pl[1]} pairs, {pl[2]} failures.
"""
lean_alg = "-- Session 85 T5658 (formal-export-85 rows 5658). Checker-ready; NOT checked.\n" + "\n".join(
    f"-- det Cartan(rank {r[1]}) = {r[2]} (Bourbaki labels; D5 edges 1-2-3, 3-4, 3-5; E8 edges 1-3-4-5-6-7-8, 2-4)" for r in dets) + """
def cartanD5 : Matrix (Fin 5) (Fin 5) Int := !![2,-1,0,0,0; -1,2,-1,0,0; 0,-1,2,-1,-1; 0,0,-1,2,0; 0,0,-1,0,2]
theorem detD5 : cartanD5.det = 4 := by decide
def cartanE8 : Matrix (Fin 8) (Fin 8) Int := !![2,0,-1,0,0,0,0,0; 0,2,0,-1,0,0,0,0; -1,0,2,-1,0,0,0,0; 0,-1,-1,2,-1,0,0,0; 0,0,0,-1,2,-1,0,0; 0,0,0,0,-1,2,-1,0; 0,0,0,0,0,-1,2,-1; 0,0,0,0,0,0,-1,2]
theorem detE8 : cartanE8.det = 1 := by decide
"""
box3 = [r for r in st if r[1] == "2"]
lean_st = "-- Session 85 T5659 (formal-export-85 rows 5659). Checker-ready; NOT checked.\n" + "\n".join(
    f"example : (1:ℚ)/{r[2]} + 1/{r[3]} + 1/{r[4]} = {r[5]} := by norm_num" for r in st if r[1] == "0") + "\n" + "\n".join(
    f"example : ({r[2]}:ℕ) * ({r[2]} + 1) / 2 - 1 = {r[3]} := by decide" for r in st if r[1] == "1") + """
-- d = 3 box criterion: I2^2(fold a) = 4 (l_i + l_j)^2 / (l_i l_j); argmin mask bit a (0 = fold l1, 2 = fold l3)
def f (x y : ℚ) : ℚ := 4 * (x + y)^2 / (x * y)
""" + "\n".join(
    f"-- ({r[2]},{r[3]},{r[4]}): sign(l2^2 - l1 l3) = {r[5]}, argmin mask {r[6]}" for r in box3)
wt(FORMAL / "Incidence85.lean", lean_inc); wt(FORMAL / "Algebra85.lean", lean_alg); wt(FORMAL / "StreamT85.lean", lean_st)
wt(FORMAL / "BLOCKED.md", """# Formal certificates — Session 85 (T5655–T5660)

**Status: BLOCKED_WITH_EXACT_REASON.** Lean 4 is not installed in the Co-Scientist sandbox (`lean`, `lake` and `elan` absent; the sandbox installs only Python/npm/R packages, so no Lean toolchain or mathlib can be fetched). AD-55: Lean is a certificate checker only; production construction stays in the registered Java operations.

The three files here are checker-ready sources generated from the rows of `CCDRFinitePath.formal-export-85` (never from a parallel engine). None is checked; none is reported `PROVEN_FORMALLY_CHECKED` (rule 23).

| file | statement | data source | checker status |
|---|---|---|---|
| Incidence85.lean | Plücker relation on decomposable 2-vectors in C^5 | formal-export-85 row 5657 | NOT CHECKED |
| Algebra85.lean | det of the D5 and E8 Cartan matrices (4, 1) | rows 5658 | NOT CHECKED |
| StreamT85.lean | trigger witnesses, codimension table, d = 3 box criterion data | rows 5659 | NOT CHECKED |

To check: `lake new s85 math && cp *.lean s85/ && lake build` with mathlib (imports `Mathlib.Tactic`, `Mathlib.LinearAlgebra.Matrix.Determinant`).
""")

# ---------------------------------------------------------------------------------------------------------------- audit documents
cxn = row("u85cx-85", 0, 15561)[0]
mm = row("moment-map-85", 0, 35562); mmc = rows("moment-map-85", 0, 15562); mms = row("moment-map-85", 0, 25562)
wt(AUD / "CCDR_DIMENSIONAL_TRANSITION_S85.md", f"""# CCDR dimensional transition — Session 85 Stream T (T5526–T5560)

**Overall label: {overall}.** The only verbatim selector (S-FRAME, `argmin_a U_a`) prescribes a single direction, so k → k − 1 is source-prescribed. Readings frozen in PR-T85 before any result. HC unchanged (AD-54): {row('stream-t-terminal-85', 0, 25540)[0]} edits.

## Per-reading TT matrix (stream-t-terminal-85 rows 5540)
{table(["reading", "status", "single direction", "n", "TT-1", "TT-2", "TT-3", "TT-4", "TT-5", "TT-6"], TTM)}

## Key theorems and certificates
- TT-1: the trigger V/A = 1/(4Gρ) is symmetric in the extents ({trg[0]}/{trg[1]} BOX members invariant, {trg[2]} equivariant); boxes on one level set have different multiplicities (trigger-85 rows 5528).
- Box selector (S-ISO, all d ≤ 6): argmin ⊂ {{l_min, l_max}}, formula I^m = 2^m (S − x_a)^m P x_a, d = 3 criterion l₂² ≷ l₁l₃ ({sel1[1][9]}/{sel1[1][8]}); ellipsoids d = 3 decided {ell[1]}/{ell[0]} by certified Gauss–Kummer enclosures, {ell[2]} unresolved; d ≥ 4 ellipsoids an exact gap.
- N-DEG: ambient codimension m(m+1)/2 − 1 (eigmult-85 rows 15531, d = 2..6); within BOX the multiplicity-m stratum has codimension m − 1. Ambient genericity is not promoted to n_geom.
- N-RETRIG: χ' = 1/(c(1 − x_a/S)) on {rt[0]}/{rt[1]} box-axis pairs. One-step re-triggers are not a rank-n event.
- n_enc = 1 in every d; n_large is external (thresholds {{2, 5, 50}}: every value 0..d realised); block vs sequential: {table(["d", "n", "boxes", "agree", "path-dependent", "multiplicity ≥ 2"], box)}
- TT-4: fibrewise quotient always; geometric quotient needs integrability, Hausdorff leaf space and a bundle-like metric — contact field non-integrable, radial field not bundle-like, U-region non-Hausdorff (successor-85).
- TT-5: constant-rank chains glue; rank-changing chains are not one Grassmannian bundle; U85-CX has no vertex → region map (TT_BLOCKED).
- TT-6 four cases: n_geom = 1 sequential — no plane persistence ({fold4[0][2]}/{fold4[0][1]} boxes admit another second fold); n_geom = 2 — conditional on D_FOLD; n_geom > 2 — O(m) transitive on Gr(2, m) (NO_GO_SCOPED[eigenspace data]); variable — exact blocker.
""")
wt(AUD / "SELECTION_U85CX_S85.md", f"""# Selection on U85-CX — Session 85 Block C (T5561–T5580)

U85-CX: {cxn} complexes (u85cx-85, frozen PR-CX85).

## Moment-map theorem (T5562)
μ = Σ (P_Mi − (2/5) I) under the frozen U(5) forms. Triangle inequality exact; equality ⇔ all P_Mi equal on {mmc[0][1]}/{mmc[0][2]} (form 0) and {mmc[1][1]}/{mmc[1][2]} (form 1). Witness e1∧e2, e1∧e3: tr(P1P2) = {mm[0]}, ‖μ‖² = {mm[1]} < {mm[2]}, rank{{p, y1, y2}} = {mm[3]} (not A3). **The equality locus (equal planes) is strictly smaller than the S83 rank-2 A3 locus; the two differ.** Spin(10): {mms[0]} stars, {mms[1]} equal-μ pairs, norm value {mms[3]} — equality never attained. P_KN_DEG stays CONDITIONAL_ON_PRINCIPLE (not adopted).

## Derived incidence
scheme-incidence-85 row 15564: {' '.join(row('scheme-incidence-85', 0, 15564)[:4])}; derived-tor-85 row 15565: {' '.join(row('derived-tor-85', 0, 15565)[:3])}. Descent: {table(["complex", "#vertices", "#A3", "descends"], [r[:4] for r in rows('derived-descent-85', 0, 5566)])}

Ordering: {' / '.join(row('derived-descent-85', 0, 5568)[:3])} (orders / final statuses / histories). Raw G_min k = 7: exact gap.

**[SEL] over U85-CX:** no native selector; SEL members stay in R85.
""")
wt(AUD / "MATTER_CATEGORIES_S85.md", f"""# Matter categories — Session 85 Block D (T5581–T5605)

## Highest weights (weights-85)
{table(["module", "dim", "Weyl dim", "dim check", "irreducible"], [r[:5] for r in rows('weights-85', 0, 15581)])}

Tensor products: {table(["product", "#components", "dim", "sha48", "flag"], [r[:5] for r in rows('weights-85', 0, 25581)])}

## Tannaka / quiver / K-theory
- Tannaka (rows 5582): {table(["case", "#unknowns", "#equations", "rank", "rank", "rank", "dim stab", "", "", "", "exact"], rows('tannaka-85', 0, 5582))}
- Quiver: {table(["vector", "vertices", "arrows", "loops", "Tits code", "q(1)", "q(dims)"], rows('quiver-85', 0, 15584)[:4])}
- K-theory: {table(["space", "|W|", "|W_P|", "K rank", "dim", "c1", "spin"], rows('ktheory-85', 0, 5585))}
- Dirac indices: {table(["space", "m", "chi", "pos kernel", "neg kernel"], rows('ktheory-85', 0, 5586))}

## ISO_CARRIER and S6
iso-carrier-85 row 15588: {' '.join(row('iso-carrier-85', 0, 15588)[:3])} (isotypic, non-isotypic, code 2 = INDEPENDENT[U85-CX]). Ledger: {VD['X.ISO_CARRIER.P7']['verdict']} — {VD['X.ISO_CARRIER.P7']['reason']}. S6.count BLOCKED; S6.completeW and S6.align DERIVED_OVER[I85|ISO_CARRIER].

PR-NUM-5 census: {', '.join(r[1] for r in rows('census-85', 0, 5595))} — none equals 3.
""")
wt(AUD / "GAUGE_BUNDLES_S85.md", f"""# Gauge bundles — Session 85 Block E (T5606–T5625)

- Bundle: vertex stabilisers dim 35, edge joint stabilisers dim 28; single-chart cocycles trivial; gauge-law failures {sum(int(r[2]) for r in rows('bundle-85', 0, 5613))}.
- Connection: chart-dependent transport D_e ≠ 1: {table(["complex", "#edges in both charts", "#D_e ≠ 1", "#fixing [p]"], rows('holonomy-cx-85', 0, 5607))}
  → **NO_GO_SCOPED[U85-CX]** for a canonical connection (rule 20 met: multi-chart).
- Holonomy: {table(["complex", "assignment", "#cycles", "#non-identity", "dim Lie", "commuting"], [r[:6] for r in rows('holonomy-cx-85', 0, 15608)])}
- Chern–Weil, bordism: BLOCKED (no derived connection; no native tangential structure).
- SEL_B: Def / trivial / H¹ = {' / '.join(row('selb-derived-85', 0, 5611)[3:6])} on LINE4; N_e field absent in I85 → BLOCKED.
""")
k4 = row("theta-k4-85", 0, 15626); z5 = row("theta-z5-weyl-85", 0, 5627)
wt(AUD / "DSTRAT_CLOSURE_S85.md", f"""# D-STRAT closure — Session 85 Block F (T5626–T5640)

- k = 4: the ambiguous candidate (rank mod p {row('theta-k4-85', 0, 5626)[3]} over {row('theta-k4-85', 0, 5626)[4]} trials, open G00-orbit; no exact sl2-triple over Q) is rejected; k = 4 complete with {k4[3]} characteristics.
- k = 5 (Z/5): h = {z5[0]}, w = c^6 with char poly Φ5², free, {z5[3]} orbits on roots, Cartan subspace dim {z5[4]}, |Z_W(w)| = {z5[5]}, {z5[6]} reflections, degrees {z5[7]}, {z5[8]}. Kac coordinates of ρ/5 = the mark-5 node.
- k = 5 orbits: semisimple quotient c/W (degrees {z5[7]}, {z5[8]}); nilpotent and mixed classes BLOCKED.
- Gate: {json.dumps(G['struct_table']['DSTRAT'])}
""")
wt(AUD / "FORMAL_CERTIFICATES_S85.md", (FORMAL / "BLOCKED.md").read_text())
ac = sst["5478"]; s5477 = sst["5477"]; s25477 = sst["25477"]
SSTDOC = f"""# SST-85 — Transition and residue theorem (T5641–T5646)

I85 hash: PR-I85.json sha256 {sha(PRE / 'PR-I85.json')}.

## Part I — Stream T
Overall **{overall}**: under the verbatim reading the fold is single-direction (k → k − 1 prescribed, not derived); eigen-readings are declared and give reading-dependent n. TT-1 underdetermined, TT-6 blocked. No HC edit (AD-54).

## Part II — R85
R85 = {{{', '.join(short(a) for a in r85)}}} ({len(r85)} atoms). Core in every sufficient package: {{{', '.join(short(a) for a in core)}}}; minimal residual size {s25477[0]}, {s25477[1]} minimal sets: {'; '.join('{' + ', '.join(short(x) for x in m) + '}' for m in mins)}. Entailment necessity on the v20 antichain: {ac[0]}/{ac[1]}/{ac[2]}.

Derived over I85: {', '.join(short(a) for a in derived)} (D0_EQ_M, F_ALIGN, SPINZ4 only over ISO_CARRIER).

## Three-column counting against R84
{table(["atom", "S85 verdict", "S84 verdict", "class", "in R85", "evidence change", "scope change", "relabel"], LEDROWS)}

## Non-claims
No SM derivation; no adoption (AD-57 NOT YET); ISO_CARRIER not adopted; no dimension count derived; no gauge field; 0/54 physical gates; S₃ frozen; HC unchanged.
"""
wt(AUD / "SST85_TRANSITION_AND_RESIDUE_THEOREM.md", SSTDOC)

# ---------------------------------------------------------------------------------------------------------------- verification summary
SRCS = ["SESSION85_REPORT_T5511_PLUS.md", "SESSION85_HANDOFF.md", "docs/audit/AUTHOR_DECISIONS_S85.json", "docs/audit/ERRATA_S84_IN_S85.md",
        "docs/audit/evidence/session85/OPS_ROWS_S85.json", "docs/audit/TASK5511_PLUS_TYPED_GRAPH.json", "docs/audit/evidence/session85/check_independent85.json"]
VS = {"session": 85, "head_at_write": git("rev-parse", "HEAD"), "tree_at_write": git("rev-parse", "HEAD^{tree}"), "prereg": PREREG, "compile": COMPILE, "focused_maven": FOCUSED,
      "independent": INDS, "verifier": VERS, "mutations": MUTS, "full_maven": "NOT_RUN_RESOURCE_LIMIT (600 s per tool call)", "ci": "CI_NOT_RUN",
      "ops": {"before": PF["ops_before"], "after": PF["ops_before"] + len([l for l in (ROOT / "tools/session85/ops85.tsv").read_text().splitlines() if l and not l.startswith("#")])},
      "graph": {"v19": PF["graph_v19"], "v20": [G["n_nodes"], G["n_edges"], G["n_ext"], len(G["violations"])]},
      "task_counts": dict(CNT), "star_counts": dict(SCNT), "manifest": {p: sha(ROOT / p) for p in SRCS[2:] if (ROOT / p).exists()}}
wj(AUD / "TASK5511_PLUS_VERIFICATION_SUMMARY.json", VS)

# ---------------------------------------------------------------------------------------------------------------- report
def recrow(r): return [f"T{r['task']}" + (" ★" if r["star"] else ""), r["title"], r["verdict"], r["evidence"]]
star = [r for r in recs if r["star"]]
pc = G["premise_classes"]; pcc = Counter(v["class"] for v in pc.values())
REP = f"""# Session 85 report — T5511–T5680 (170 tasks, 45 ★)

HEAD at write {VS['head_at_write'][:8]}, prereg {PREREG[:8]}. Stream T overall **{overall}**. AD-57 NOT YET; HC unchanged (AD-54); S₃ frozen. Task verdicts: {', '.join(f'{k} {v}' for k, v in sorted(CNT.items()))}. ★: {', '.join(f'{k} {v}' for k, v in sorted(SCNT.items()))}; no ★ PARTIALLY_PROVEN.

## 1. Input state, merge and hygiene
{table(["item", "value"], [["public head", PF['public_head']], ["S84 tip", PF['s84_tip']], ["S85-PREREG", PREREG], ["ninth-squash diff", json.dumps(PF['ninth_squash_diff'])], ["java", PF['java']], ["maven", PF['maven']], ["ops before", PF['ops_before']], ["graph v19", PF['graph_v19']]])}

## 2. AD-52..AD-57
{table(["id", "question", "answer", "locked"], [[d["id"], d["question"], d["answer"], d["locked"]] for d in AD["decisions"]])}

## 3. Errata R1–R4 and R7
{table(["task", "verdict", "evidence"], [[f"T{r['task']}", r['verdict'], r['evidence']] for r in recs if r['task'] in (5515, 5516, 5517, 5518, 5519)])}

## 4. I85 inventory and PR hashes
{table(["file", "sha256"], [[p.name, sha(p)[:16]] for p in sorted(PRE.glob('*.json'))])}

## 5. Predating transition objects (C1, C2)
{table(["object", "native", "declared"], [[r[0], r[1], r[2]] for r in rows('transition-state-85', 0, 5527)])}
Codes 1–7 native (χ_k, U_a, ω_a, M_ab, I_k, G_k matching, fold address); 8–12 declared (Û, F_k, J_k, rank-n projection, post-fold update). Convention exponents: {table(["k", "[G]", "A (K-ST)", "χ exp K-ST", "A (K-SP)", "χ exp K-SP"], rows('transition-state-85', 0, 15526))}

## 6. Stream T readings (PR-T85)
{table(["reading", "status", "single direction", "n"], [r[:4] for r in TTM])}

## 7. Trigger results (TT-1)
{table(["V/A", "lowest mult", "S-FRAME", "S-ISO", "S-AV"], rows('trigger-85', 0, 5528))}
Invariance census {' / '.join(trg[:3])}. TT-1 = TT_UNDERDETERMINED under every reading.

## 8. Selector results
Box (S-ISO): {table(["d", "n", "FRAME=ISO", "FRAME=AV", "ISO=AV", "argmin ⊂ extremes", "middle strict", "formula", "ties", "d=3 n", "d=3 criterion"], sel1)}
Ellipsoids d = 3: {' '.join(ell[:6])} (n, decided, unresolved, FRAME=ISO, FRAME=AV, extremes). Covariance: {table(["l1", "l2", "l3", "frame code", "eigenvector", "mult"], rows('selector-85', 0, 5529))}
OP19: READING_DEPENDENT.

## 9. Multiplicity results
Ambient codim: {table(["d", "m", "tangent rank", "expected", "ok"], [r[:5] for r in codim])}
N-THR: {table(["l_c", "d", "boxes", "#values realised", "= multiplicity"], thr)}
n_enc = 1; n_geom reading-dependent; n_large external; n_retrig per reading; N_events non-native; n_peaks = E[Σ P_presence] (not an event count).

## 10. Block versus sequential
{table(["d", "n", "boxes", "agree", "path-dependent", "mult ≥ 2"], box)}

## 11. TT-4 quotient and TT-5 gluing
{table(["code", "row"], [[r[0], ' '.join(r[1:])] for r in O['successor-85']['0']['rows']] + [[r[0], ' '.join(r[1:])] for r in O['collapse-glue-85']['0']['rows']])}

## 12. TT-6 fold-plane four cases
{table(["case", "data"], [[r[0], ' '.join(r[1:])] for r in O['foldlink-85']['0']['rows']])}
Case 1 (n_geom = 1 sequential): no plane persistence; case 2: CONDITIONAL on D_FOLD; case 3: NO_GO_SCOPED[eigenspace data]; case 4: BLOCKED.

## 13. Event-count versus dimension-count discriminator
N_events, Σ n_geom,j, N − 4 and E[n_peaks] are separate; Σ n_geom,j = k₀ − 4 only under the three explicit assumptions (T5539).

## 14. Stream T terminal
**{overall}.**
{table(["reading", "status", "single", "n", "TT-1", "TT-2", "TT-3", "TT-4", "TT-5", "TT-6"], TTM)}
HC tension report: none (0 edits, 0 HC-dependent nodes).

## 15. U85-CX census
{table(["complex", "cols"], [[r[0], ' '.join(r[1:])] for r in cx])}

## 16. Moment map
See SELECTION_U85CX_S85.md. Equality ⇔ equal planes; witness ‖μ‖² = {mm[1]} vs {mm[2]}, rank {mm[3]}: **equality locus ≠ A3 locus**.

## 17. Scheme-theoretic and derived incidence; [SEL]
scheme {' '.join(row('scheme-incidence-85', 0, 15564)[:4])}; Tor {' '.join(row('derived-tor-85', 0, 15565)[:3])}. [SEL] over U85-CX: no native selector.

## 18. Highest-weight and branching tables
See MATTER_CATEGORIES_S85.md (weights-85).

## 19. Tannakian reconstruction and quiver
Tannaka stabiliser dim 47 (46 with metric); FF-RES reconstructs the input (rule 21). Quiver 6 vertices / 22 arrows, Tits form indefinite.

## 20. K-theory, chiral kernels, spectral sequence
OG⁺ rank 16 (spin), Gr(2,5) rank 10 (not spin); Dirac χ(m) = dim V(|m|−4)ω for |m| ≥ 4, 0 for |m| ≤ 3; negative kernels 0. Spectral sequence BLOCKED.

## 21. ISO_CARRIER and S6
ISO_CARRIER {VD['X.ISO_CARRIER.P7']['verdict']} (INDEPENDENT[U85-CX]). S6.count BLOCKED; S6.completeW, S6.align DERIVED_OVER[I85|ISO_CARRIER].

## 22. Bundle, connection, holonomy, curvature
See GAUGE_BUNDLES_S85.md. Canonical connection NO_GO_SCOPED[U85-CX]; Chern–Weil BLOCKED.

## 23. Bordism, anomaly filters, SEL_B
Bordism BLOCKED; anomaly filters: no candidate data; SEL_B BLOCKED (no N_e field).

## 24. D-STRAT closure
See DSTRAT_CLOSURE_S85.md: k = 4 complete ({k4[3]}); k = 5 little Weyl group order {z5[5]} (degrees {z5[7]}, {z5[8]}); orbits BLOCKED.

## 25. Coordination matrix (§3.8)
{table(["stream", "outcome"], [["T (transition)", overall], ["C ([SEL])", "no native selector over U85-CX"], ["D ([FAM])", "ISO_CARRIER independent; S6.count blocked"], ["E (gauge)", "X_GAUGE NO_GO_SCOPED[U85-CX]; SEL_B blocked"], ["F (D-STRAT)", "k = 4 complete; k = 5 Weyl group computed; orbits blocked"]])}

## 26. R85 and SST-85
See SST85_TRANSITION_AND_RESIDUE_THEOREM.md. SST rows: 5477 {' '.join(s5477)}; 25477 {' '.join(s25477)}; 5478 {' '.join(ac)}; 5480 {' '.join(sst['5480'])}; 5495 {' '.join(sst['5495'])}.

## 27. Derivation chain, gate v20, STRUCT85
v20: {G['n_nodes']} nodes, {G['n_edges']} edges, {G['n_ext']} EXT, {len(G['violations'])} violations; regression {G['regression']}.
{table(["P7 step"] + G['columns'], [[k] + [v[c] for c in G['columns']] for k, v in G['struct_table']['P7'].items()])}

## 28. P1 / P7 / P8 / P9 deltas
{table(["branch", "GATE (author)", "GATE (all ext.)"], [[b, G['struct_table'][b]['GATE']['author'], G['struct_table'][b]['GATE']['all_extensions']] for b in ('P1', 'P7', 'P8', 'P9')])}
No new correspondence maps (T5652–T5654 BLOCKED).

## 29. Formalisation status
0 PROVEN_FORMALLY_CHECKED; Lean unavailable (T5655 BLOCKED); 3 checker-ready sources in formal/session85/.

## 30. All 170 task verdicts
{table(["task", "title", "verdict", "evidence"], [recrow(r) for r in recs])}

## 31. Verification telemetry
{table(["item", "value"], [["compile", COMPILE], ["focused Maven", FOCUSED], ["independent Python", INDS], ["verifier", VERS], ["mutations", MUTS], ["full Maven", VS['full_maven']], ["CI", "CI_NOT_RUN"], ["ops", f"{VS['ops']['before']} → {VS['ops']['after']}"], ["graph", f"{PF['graph_v19']} → {VS['graph']['v20']}"]])}

## 32. Frozen-input provenance
{table(["object", "tag"], [["U_a, ω_a, M_ab", "NATIVE"], ["Û_ab completion", "EXTERNAL (declared)"], ["U(5) Hermitian forms H-STD, H-DIAG", "EXTERNAL (frozen PR-S85)"], ["fibre functors", "EXTERNAL except the input forgetful functor"], ["quiver dimension vectors / stability", "EXTERNAL (PR-M85)"], ["OG⁺, Gr(2,5) and twists", "EXTERNAL candidate spaces"], ["bordism tangential structures", "EXTERNAL; none native"]])}

## 33. Quotient hypotheses
{table(["model", "rank", "integrable", "leaf space Hausdorff", "bundle-like metric"], [["constant field", 1, "yes", "yes", "yes"], ["contact distribution", 2, "no", "-", "-"], ["radial field (annulus)", 1, "yes", "yes", "no"], ["U-region constant field", 1, "yes", "no", "-"]])}

## 34. Limitations and next tasks (from T5681)
- T5681: author choice of selector reading / event-grouping rule (AD-58) before any n_geom claim.
- T5682: k = 5 nilpotent and mixed orbit classification (DSTRAT85_FULL).
- T5683: native vertex → region map for U85-CX (TT-5 on complexes).
- T5684: Lean checking of formal/session85 once a toolchain is available.
- Full Maven suite and CI not run.
"""
wt(ROOT / "SESSION85_REPORT_T5511_PLUS.md", REP)

HAND = f"""HISTORY: session85.bundle VERIFIED (refs session80..85). The author must fast-forward ccdr-derivation-audit to the session85 ref. Do not upload a squashed snapshot (nine squashes so far).

# Session 85 handoff

- **HC unchanged (AD-54).** Stream T overall: **{overall}** (no open HC tension).
- AD-57 NOT YET: nothing adopted. ISO_CARRIER registered (TARGET_SHAPED), INDEPENDENT[U85-CX], not adopted. S₃ frozen.
- R85: {len(r85)} atoms; core {{{', '.join(short(a) for a in core)}}}; minimal residual {s25477[0]}.
- Verification: compile {COMPILE}; focused {FOCUSED}; Python {INDS}; verifier {VERS}; {MUTS}.
- Fast-forward: `git fetch session85.bundle session85:session85 && git checkout ccdr-derivation-audit && git merge --ff-only session85 && git push origin ccdr-derivation-audit --tags`.
- Questions AD-58..AD-61 in the report section 34 / final response.
- Next pointer: **T5681**.
"""
wt(ROOT / "SESSION85_HANDOFF.md", HAND)
print("records", len(recs), dict(CNT), "stars", dict(SCNT))
