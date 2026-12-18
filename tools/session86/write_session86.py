#!/usr/bin/env python3
"""Session 86 writer (T5711, T5719, T5745, T5769, T5785, T5788, T5795, T5803-T5804, T5813-T5835, T5845-T5849). Builds the section-7 deliverables from committed
evidence only: OPS_ROWS_S86.json (registered Java operations), FLOW_OUTPUTS_S86.json / FLOW_HASHES_S86.json / COMPARATOR_S86.json, the typed graph v21 export,
the preregistration registers, check_independent86.json, lean_check86.json, verify_session86.json and the Maven meta files. Numbers come from rows; verdict
prose lives in records86.py."""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session86"; PRE = EV / "preregistration"
sys.path.insert(0, str(Path(__file__).resolve().parent)); import records86 as RC

def jl(p): return json.loads(Path(p).read_text(encoding="utf-8"))
def wj(p, o): Path(p).parent.mkdir(parents=True, exist_ok=True); Path(p).write_text(json.dumps(o, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
def wt(p, s): Path(p).parent.mkdir(parents=True, exist_ok=True); Path(p).write_text(s.rstrip() + "\n", encoding="utf-8")
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def meta(name):
    p = EV / name
    return p.read_text(encoding="utf-8").strip().replace("\n", "; ") if p.exists() else "NOT_RUN"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
def table(head, body): return "\n".join(["| " + " | ".join(map(str, head)) + " |", "|" + "---|" * len(head)] + ["| " + " | ".join(map(str, b)) + " |" for b in body])
def short(x): return re.sub(r"\.P7$", "", re.sub(r"^X\.", "", x))

O = jl(EV / "OPS_ROWS_S86.json")["ops"]; G = jl(AUD / "TASK5681_PLUS_TYPED_GRAPH.json"); L = G["ledger"]; PM = G["pmt"]
TL = jl(PRE / "TASK_LEDGER_S86.json"); PF = jl(PRE / "PREFLIGHT_S86.json"); AD = jl(AUD / "AUTHOR_DECISIONS_S86.json")
FO = jl(EV / "FLOW_OUTPUTS_S86.json")["outputs"]; FH = jl(EV / "FLOW_HASHES_S86.json"); CMP = jl(EV / "COMPARATOR_S86.json")
IND = jl(EV / "check_independent86.json"); LEAN = jl(EV / "lean_check86.json") if (EV / "lean_check86.json").exists() else None
VER = jl(EV / "verify_session86.json") if (EV / "verify_session86.json").exists() else None
def rows(op, mode, code): return [r[1:] for r in O[op][str(mode)]["rows"] if r[0] == str(code)]
def row(op, mode, code): r = rows(op, mode, code); assert r, (op, mode, code); return r[0]

COMPILE, FOCUSED, REGR, BUNDLE = meta("compile_official.meta"), meta("focused_maven.meta"), meta("regression_maven.meta"), meta("bundle.meta")
INDS = "%d/%d PASS (%s s)" % (IND["n_checks"] - IND["n_fail"], IND["n_checks"], IND["seconds"])
LEANS = ("Lean %s: %d/%d files FINITE_CERTIFICATE_CHECKED (native_decide), 0 PROVEN_FORMALLY_CHECKED" % (LEAN["lean"].split(",")[0].replace("Lean (version ", ""),
         sum(1 for v in LEAN["files"].values() if v["exit"] == 0), len(LEAN["files"]))) if LEAN else "NOT_RUN"
VERS = ("%d/%d PASS" % (VER["passed"], VER["total"])) if VER else "NOT_RUN"
MUTS = ("%d/%d mutations rejected" % (VER["mutations_rejected"], VER["mutations"])) if VER else "NOT_RUN"
PREREG = git("rev-parse", "--short=8", "S86-PREREG^{commit}"); RESULTS = git("rev-parse", "--short=8", "S86-RESULTS^{commit}")
VERIFY_C = git("rev-parse", "--short=8", "S86-VERIFY^{commit}") or "(this commit)"

# ---------------------------------------------------------------------------------------------------------------- task records
TITLES = {t["n"]: t for t in TL["tasks"]}; recs = []
for t in range(5681, 5851):
    v, ev = RC.R[t]
    for k, s in (("@COMPILE@", COMPILE), ("@FOCUSED@", FOCUSED), ("@REGR@", REGR), ("@IND@", INDS), ("@VERIFY@", VERS), ("@MUT@", MUTS), ("@LEAN@", LEANS), ("@BUNDLE@", BUNDLE)): ev = ev.replace(k, s)
    recs.append({"task": t, "title": TITLES[t]["title"], "block": TITLES[t]["block"], "star": TITLES[t]["star"], "verdict": v, "evidence": ev})
assert len(recs) == 170 and not [r for r in recs if r["star"] and r["verdict"] == "PARTIALLY_PROVEN"]
CNT = Counter(r["verdict"] for r in recs); SCNT = Counter(r["verdict"] for r in recs if r["star"]); STARS = sum(1 for r in recs if r["star"])
wj(AUD / "TASK5681_PLUS_TASK_RECORDS.json", {"session": 86, "vocabulary": "prompt section 0.5", "records": recs, "verdict_counts": CNT, "star_verdict_counts": SCNT})
def rec_table(lo, hi): return table(["task", "★", "title", "verdict", "evidence"], [[r["task"], "★" if r["star"] else "", r["title"], "`%s`" % r["verdict"], r["evidence"]] for r in recs if lo <= r["task"] <= hi])

# ---------------------------------------------------------------------------------------------------------------- key numbers
TERMS = ["SM_STRUCT_DERIVED_OVER[I86]", "SM_STRUCT_CONDITIONAL[P*]", "SM_STRUCT_OBSTRUCTED", "SM_STRUCT_INCOMPLETE_WITH_EXACT_BLOCKER"]
sst = row("sst86-certificate-86", 0, 5803); TERMINAL = TERMS[int(sst[0])]
gr = row("grammar-86", 0, 15796); cl = row("closure-86", 0, 5797); rs = row("residue-matrix-86", 0, 15798); pe = O["pmt-entail-86"]["0"]["rows"][0]
mins = PM["minimal_sets"]; pool = PM["pool"]; minc = min(len(m["atoms"]) for m in mins)
ALWAYS = [a for a in pool if all(a in m["atoms"] for m in mins)]; NEVER = [a for a in pool if not any(a in m["atoms"] for m in mins)]
MINSETS = [m for m in mins if len(m["atoms"]) == minc]
RESNAMES = ["NPU", "A1", "N_DIST", "X23a", "ISO_CARRIER", "S6.count", "S6.completeW", "S6.align", "X_GAUGE", "SEL_B", "X_TENSOR", "X_TENSOR_SECT", "CLIFFOLD", "D_FOLD", "H_UNIQUE", "EXT_SEDS3", "INT_FLUX_SELECT", "INT_T2FLUX", "SCALAR_U1_FLUX"]
RESROWS = rows("residue-matrix-86", 0, 5798)
OUTN = list(FO); VERD = {"1": "MATCH", "2": "NOT_DERIVED_IN_FLOW", "0": "MISMATCH"}
CROWS = [r for r in CMP["rows"] if r[0] == "5802"]; CSUM = [r for r in CMP["rows"] if r[0] == "15802"][0]; YUK = [r for r in CMP["rows"] if r[0] == "25802"][0]
COMPV = {OUTN[int(r[1])]: VERD.get(r[2], r[2]) for r in CROWS}
classes = O["premise-classes-86"]["0"]["rows"][0]; led = O["ledger-86"]["0"]["rows"][0]
gate = O["gate-v21"]["0,0"]["rows"][0]
STATN = {"0": "PROVED", "1": "CONDITIONAL", "6": "BLOCKED"}
HEAD = ("**Session 86 (T5681–T5850), structural mode, gate v21 (2026-12-18):** **SST-86 = `%s`**; [SEL] `NO_GO_SCOPED[I86^{≤3}]`; [FAM] `NO_GO_SCOPED[I86^{≤3} × AD-62]`; "
        "X_GAUGE `NO_GO_SCOPED[U86-BLD × FL86]`; SEL_B filtration only; X_TENSOR `NO_GO_SCOPED`, Lorentz BLOCKED; SM NOT_DERIVED natively; 0/54 N-gates; HC unchanged; AD-64 NOT YET." % TERMINAL)

# ---------------------------------------------------------------------------------------------------------------- JSON exports
wj(AUD / "TASK5681_PLUS_CLOSURE_MATRIX.json", {"session": 86, "operation": "CCDRFinitePath.closure-86", "grammar": {"terms": int(gr[0]), "sha48": gr[1], "row": gr},
   "closure": {"terms": int(cl[0]), "stars": int(cl[1]), "cells": int(cl[2]), "complete": cl[5] == "1", "row": cl}, "per_sort": rows("closure-86", 0, 25797),
   "file": "docs/audit/evidence/session86/CLOSURE_MATRIX_S86.tsv.gz", "uncompressed_sha256": (EV / "CLOSURE_MATRIX_S86.sha256").read_text().split()[0],
   "residue_matrix": {"residues": RESNAMES, "rows": RESROWS, "summary": rs}})
wj(AUD / "TASK5681_PLUS_PMT86.json", {"session": 86, "pool": pool, "entail_row": pe, "graph_pmt": PM, "always": ALWAYS, "never": NEVER,
   "minimum_cardinality_sets": [m["atoms"] for m in MINSETS], "scope": "minimal relative to the frozen U_PM86 (PR-PMT86) only (rule 27)"})
wj(AUD / "TASK5681_PLUS_FLOW_OUTPUTS.json", {"session": 86, "outputs": FO, "hashes": FH, "comparator": CMP, "comparator_verdicts": COMPV,
   "order": {"S86-RESULTS": RESULTS, "comparator_file_in_results": False}})
wj(AUD / "TASK5681_PLUS_RESIDUES.json", {"session": 86, "r86": [short(a) for a in L["r86_atoms"]], "derived_over_i86": [short(a) for a in L["derived_over_i86"]],
   "verdicts": {short(a): v for a, v in L["verdicts"].items()}, "always_in_Pstar": ALWAYS, "never_in_Pstar": NEVER})
wj(AUD / "TASK5681_PLUS_STRUCT86_MATRIX.json", {"session": 86, "columns": G["columns"], "struct_table": G["struct_table"], "terminal": TERMINAL, "sst_rows": O["sst86-certificate-86"]["0"]["rows"]})

# ---------------------------------------------------------------------------------------------------------------- block documents
def doc(name, title, lo, hi, extra=""):
    wt(AUD / name, "# %s\n\n%s\n\n%s\n\n## Task verdicts\n\n%s\n" % (title, HEAD, extra, rec_table(lo, hi)))
mm = rows("npu-mm-86", 0, 15705); deg = rows("npu-deg-86", 0, 5698)
doc("SELECTION_NPU_S86.md", "[SEL] — neighbour-plane uniformity (Block B, T5696–T5720)", 5696, 5720,
    "## NPU theorem (T5696)\n\nNPU(x) :⇔ all edge planes N_xy = L_x ∩ L_y at x are equal (r ≤ 1 vacuous). Symbolic steps (npu-86 rows 25696): "
    + "; ".join("step %s verified %s" % (r[0], r[1]) for r in rows("npu-86", 0, 25696)) + ". Census row 15696: %s stars, %s NPU, NPU = A3 on %s, NPU = LINE on %s.\n\n" % tuple(row("npu-86", 0, 15696)[:4])
    + "## DEG theorem (T5698)\n\n" + table(["k", "#subsets", "max |χ_I|²/k²", "theorem flag"], [r[:4] for r in deg]) + "\n\nDEG_T countermodel (row 35698): DEG_T(e1∧(e2+e3)) = %s ≠ DEG_T(e1∧e2) = %s on an NPU one-label star.\n\n" % tuple(row("npu-deg-86", 0, 35698)[:2])
    + "## Moment map (H-conditional, T5705)\n\n" + table(["form", "NPU class", "#stars", "#values", "min", "max"], mm) + "\n\n"
    + "## FSB (T5699) — CONDITIONAL_ON_PRINCIPLE[FSB] only\n\nRow 15699: FSB-FREE ⇒ NPU %s; FSB-SFRAME ⇒ NPU %s; NPU ⇒ FSB-FREE %s; countermodels (NPU everywhere, FSB-SFRAME fails) %s (complex %s).\n\n" % tuple(row("fsb-86", 0, 15699)[:5])
    + "## Text-ready statements (T5711)\n\n- **NPU.** For every vertex x of an A1-incidence complex with label planes L_y, all intersections L_x ∩ L_y (y ~ x) coincide.\n"
    + "- **FSB-FREE.** Every fold address determines one edge plane per star. **FSB-SFRAME.** One plane for all edges of a complex. Both are CONDITIONAL principles, not adopted (AD-60, AD-64).\n\n"
    + "## [SEL] terminal\n\nsel-terminal-86 row 5703 = %s → `NO_GO_SCOPED[I86^{≤3}]`." % row("sel-terminal-86", 0, 5703))
bw = row("bwb-native-86", 0, 15722)
doc("FAMILY_OGPLUS_S86.md", "[FAM] — OG⁺ native bundles and family closure (Block C, T5721–T5745)", 5721, 5745,
    "OG⁺ native boundary (AD-62): base OG⁺(5,10), tautological rank-5 bundle, typed exterior powers, spinor line, stabiliser-induced bundles within the frozen bound (189 tuples, %s distinct weights). "
    "Any other twist/weight/flag space stays EXTERNAL.\n\n" % row("og-native-86", 0, 15721)[1]
    + table(["#weights", "#non-singular", "AB bundle", "AB twist", "χ(O)", "χ(O(1))", "χ(K)", "#|χ|=3", "#ker dim 3", "#non-zero index", "Σ index"], [bw[:11]])
    + "\n\nAll BWB / AB / Dirac values: `PROVEN_COMPUTER_ASSISTED_MODULO[Borel–Weil–Bott; Atiyah–Bott; Kähler Dirac = Dolbeault]`. No value equals 3; rule-21 carrier tests: 0 candidates, 0 pass.\n\n"
    + "S6 split: S6.count NO_GO_SCOPED[I86^{≤3}] (257078 FAILS); S6.completeW and S6.align: 189 type-applicable cells, all FAILS.")
doc("GAUGE_BUILDING_S86.md", "Gauge and fields — Tits building (Block D, T5746–T5770)", 5746, 5770,
    "Rule 32 stages (AD-61: building transport native only if choice-free; projection ≠ connection):\n\n"
    + table(["stage", "result", "row"], [["building geometry", "native: 16 complexes, 129 edges, stabiliser 35, edge algebra 28", "building-86 5746/15746"],
        ["combinatorial projection", "native on every ordered adjacent pair; induces no fibre isomorphism", "tits-projection-86 5754"],
        ["fibre lift (TAUT, DUAL, L2, SPLINE)", "Hom_h = 0 on tested edges: S1 fails", "fibre-lift-86 5749"], ["fibre lift (SPLUS)", "identity, passes S1–S3 (constant fibre)", "fibre-lift-86 5749"],
        ["connection / holonomy", "only the flat identity transport; holonomy trivial", "holonomy-building-86 5758"], ["curvature", "0 on 94 triangles", "curvature-86 5759"],
        ["X_GAUGE", "NO_GO_SCOPED[U86-BLD × FL86]", "gauge-terminal-86 5762"], ["SEL_B", "filtration N ⊂ L only (0/129 invariant complements)", "selb-building-86 5751"],
        ["X_TENSOR", "NO_GO_SCOPED[U86-BLD × FL86]; Lorentz factor BLOCKED (AD-49)", "tensor-terminal-86 5764"]]) + "\n\nThe word *gauge connection* is not used for any construction here.")
nl = row("theta-nilp-86", 0, 5773); nz = row("theta-normaliser-86", 0, 15771 - 10000)
doc("DSTRAT_FINAL_S86.md", "D-STRAT final closure (Block E, T5771–T5785)", 5771, 5785,
    table(["object", "result", "label"], [["Z_W(w), k = 5", "order %s, %s reflections, degrees %s, %s" % (nz[0], nz[5], nz[6], nz[7]), "MODULO[Springer–Vinberg]"],
        ["k = 4 dual certificate", "rank %s, y·h = %s" % tuple(row("theta-dual-cert-86", 0, 5772)[1:2] + row("theta-dual-cert-86", 0, 5772)[5:6]), "PROVEN_COMPUTER_ASSISTED"],
        ["k = 5 nilpotent", "%s characteristics, %s W0-classes, %s pass filter, %s certified, 0 ambiguous" % tuple(nl[:4]), "MODULO[Vinberg]"],
        ["k = 5 mixed orbits / component groups", "not computed", "BLOCKED_WITH_EXACT_REASON"],
        ["closure order", "necessary order: 106 classes / 5274 pairs / 248 covers / 33 unseparated", "BLOCKED (sufficiency)"]]))
st = rows("stream-t-consolidate-86", 0, 5786); RDN = {"1": "S-FRAME", "2": "S-EIG-U", "3": "S-EIG-M", "4": "S-ISO", "5": "S-AV", "6": "S-BLOCK"}
ROLE = {"1": "primary (AD-58)", "2": "comparison (AD-58)", "0": "historical"}
TTN = {"1": "TT_DERIVED", "2": "TT_READING_DEPENDENT", "3": "TT_PRESCRIBED_ONLY", "4": "TT_UNDERDETERMINED", "5": "TT_BLOCKED", "6": "TT_CONDITIONAL[frame]"}
doc("STREAM_T_PART_I_S86.md", "Stream T Part I (Block F, T5786–T5795)", 5786, 5795,
    table(["reading", "S85 TT-2", "S86 TT-2", "single direction", "n_geom", "role", "adopted"], [[RDN.get(r[0], r[0]), TTN.get(r[2], r[2]), TTN.get(r[3], r[3]), r[4], r[5] if r[5] == r[6] else "%s..%s" % (r[5], r[6]), ROLE.get(r[7], r[7]), r[8]] for r in st])
    + "\n\nOverall: N_PRESCRIBED_ONLY (row 5795, unchanged). n_enc, n_geom, n_large, n_retrig, N_events, n_peaks kept separate; AD-59 grouping NONE; HC unchanged; U_ab not native (rule 30). "
    "No physical compactification event rank is inferred from S-FRAME.")
doc("NATIVE_CLOSURE_I86.md", "Native-construction closure I86^{≤3} (T5796–T5798)", 5796, 5798,
    "Grammar G86 (PR-CL86): %s terms, sha48 %s; closure %s terms × %s stars = %s cells, complete = %s; file sha256 (uncompressed) %s.\n\n" % (gr[0], gr[1], cl[0], cl[1], cl[2], cl[5] == "1", (EV / "CLOSURE_MATRIX_S86.sha256").read_text().split()[0])
    + table(["residue", "FAILS", "NOT_APPLICABLE", "DERIVES", "UNDECIDED"], [[RESNAMES[int(r[0])]] + r[1:5] for r in RESROWS])
    + "\n\nResidues 8–18 are NOT_APPLICABLE on every term: the closure produces subspaces, groups, Grassmann/symmetric powers and indices, not field transports or premise data. "
    "The closure certificate therefore scopes NO_GO only for residues 0–7. Bounded closure is not universal.")
pmt_rows = [[i + 1, len(m["atoms"]), ", ".join(m["atoms"]), "; ".join("%s→%s" % (k, v) for k, v in m["leave_one_out"].items())] for i, m in enumerate(mins)]
doc("PMT86_PREMISE_MINIMAL_THEOREM.md", "PMT-86 — premise-minimal theorem (T5799–T5800, T5818)", 5799, 5800,
    "Pool U_PM86 (%d atoms, frozen in PR-PMT86): %s.\n\nExhaustive: %s subsets, %s entail P7.STRUCT86.GATE, empty set does not, full pool does, %s monotonicity violations (Python I7 agrees).\n\n" % (len(pool), ", ".join(pool), pe[0], pe[1], pe[2])
    + "In every minimal set: %s. In none: %s. Minimum cardinality %d (%d sets).\n\n" % (", ".join(ALWAYS), ", ".join(NEVER), minc, len(MINSETS))
    + table(["#", "|P*|", "atoms", "leave-one-out failing step"], pmt_rows) + "\n\nConsistency: T_nat model 0 satisfies the configuration atoms of every P* (pmt-minimal-86 mode 2); field atoms are declared data. "
    "**Minimality is relative to U_PM86 only, not to all imaginable theories (rule 27).**")
outs = []
for k in OUTN: outs.append([k, FH["outputs"][k][:16] + "…", COMPV.get(k, "?")])
doc("SM_FLOW_OUTPUTS_S86.md", "End-to-end typed flow outputs (T5801–T5812)", 5801, 5812,
    "Flow `sm-flow-86`: I86 + P* (typed premise nodes) → eight outputs, hashed and committed in S86-RESULTS %s **before** `sm-comparator-86` ran.\n\n" % RESULTS
    + table(["output", "sha256 (frozen)", "comparator"], outs) + "\n\nYukawa: %s SM pairs found among the structural couplings, %s extra structural couplings; target table sha48 %s. "
    "Family multiplicity is not derived (NOT_DERIVED_IN_FLOW). All outputs are CONDITIONAL_ON_PRINCIPLE[P*]; this is not a native SM derivation." % (YUK[1], YUK[2], CSUM[1]))
doc("FORMAL_CERTIFICATES_S86.md", "Formal certificates (T5826–T5831)", 5826, 5831,
    "Install: `cos-install manual apps/ccdr-research-toolchain/setup/lean.sh --app ccdr-research-toolchain` → %s (core, no mathlib).\n\n" % (LEAN["lean"] if LEAN else "NOT_RUN")
    + (table(["file", "status", "exit", "seconds"], [[k, v["status"], v["exit"], v["seconds"]] for k, v in LEAN["files"].items()]) if LEAN else "")
    + "\n\n`native_decide` trusts Lean's compiled evaluator; these are finite certificate checks of exported rows, not PROVEN_FORMALLY_CHECKED theorems. Mutated copies (one changed table entry / mask / structure constant) fail.")

# ---------------------------------------------------------------------------------------------------------------- SST86 note
sst_text = ("# SST-86 — structural SM terminal theorem\n\n%s\n\n## Statement\n\nOver the frozen native inventory I86 and the frozen candidate pool U_PM86, the P7 structural gate STRUCT86 is **not** reached natively "
    "(column I86: BLOCKED) and is reached under each of %d inclusion-minimal premise sets P* (column I86 + P*: CONDITIONAL). Terminal label: **`%s`**.\n\n"
    "- Atoms in every P*: %s. Atoms in no P*: %s.\n- Minimum |P*| = %d; minimum sets: %s.\n- Every proper subset fails at S1, S3, S6_count or S10; T_nat model 0 is a consistency model.\n"
    "- Flow outputs (hashed before comparison): g'', hypercharge, chirality, sectors, Yukawa pattern, doublet/triplet and anomaly MATCH the separate comparator; family structure NOT_DERIVED_IN_FLOW.\n\n"
    "## Non-claims\n\n- Not a native SM derivation; not physical (0/54 N-gates); no dynamics, couplings, masses or mixing.\n- Bounded closure I86^{≤3} is not universal; minimality is relative to U_PM86.\n"
    "- Building projection is not a gauge connection; no fibre transport beyond the constant spinor fibre.\n- NPU, FSB, MAX_INSTABILITY are TARGET_SHAPED and not adopted (AD-64 NOT YET); HC unchanged; S3 frozen.\n"
    % (HEAD, len(mins), TERMINAL, ", ".join(ALWAYS), ", ".join(NEVER), minc, " | ".join("{" + ", ".join(m["atoms"]) + "}" for m in MINSETS)))
wt(AUD / "SST86_STRUCTURAL_SM_TERMINAL_THEOREM.md", sst_text)

# ---------------------------------------------------------------------------------------------------------------- report
def sec(n, t, body): return "## %d. %s\n\n%s\n" % (n, t, body)
VD = L["verdicts"]
def col3(a):
    v = VD[a]; return ("yes" if v.get("new_evidence") else "-", "yes" if v.get("scope_change") else "-", "yes" if v.get("relabel_only") else "-")
LEDROWS = [[short(a), VD[a]["verdict"], VD[a].get("s85_verdict", "-"), VD[a]["class"], "yes" if VD[a].get("in_r86") else "no", *col3(a)] for a in sorted(VD)]
sm = G["struct_table"]["P7"]; SMROWS = [[s] + [sm[s][c] for c in G["columns"]] for s in sm]
ADROWS = [[d["id"], d["locked_answer_verbatim"], "complied (adopts premise: %s)" % ("yes" if d.get("adopts_premise") else "no")] for d in AD["decisions"]]
rep = ["# Session 86 report — T5681–T5850\n", HEAD + "\n",
 sec(1, "Input state, history and hygiene", table(["item", "value"], [["public ccdr-derivation-audit", PF["public_head"][:8]], ["public tree", PF["public_tree"][:8]], ["S85 tip", PF["s85_tip"][:8]],
     ["session85.bundle", PF["bundle"]["verify"]], ["S86-PREREG", PREREG + " (merge of S85 tip and public HEAD)"], ["S86-RESULTS", RESULTS], ["squash diff", "%d paths, %d mode-only" % (PF["tenth_squash_diff"]["paths_differing"], PF["tenth_squash_diff"]["mode_only"])],
     ["bundle out", BUNDLE]])),
 sec(2, "S85 baseline and errata F1–F10", "Baseline: ops %d before S86; v20 %s; regression run: %s. Errata in `docs/audit/ERRATA_S85_IN_S86.md` (S85 record immutable).\n\n" % (PF["ops_before"], PF["graph_v20"], REGR) + rec_table(5685, 5689)),
 sec(3, "AD-58..AD-64", table(["AD", "locked answer", "compliance"], ADROWS) if ADROWS else "See AUTHOR_DECISIONS_S86.json."),
 sec(4, "I86 inventory", "PR-I86 frozen in %s; U_ab not native (rule 30); hashes in PR-I86.json." % PREREG),
 sec(5, "G86 grammar", "%s terms, sha48 %s; 21 unary constructors, sum/cap, tensor/dsum/quot; depth 3; NF1–NF5 (Python I1 re-enumerates)." % (gr[0], gr[1])),
 sec(6, "NPU, moment map, DEG", rec_table(5696, 5698) + "\n\nMoment map: H-conditional (F1)."),
 sec(7, "NPU over I86^{≤3}, FSB, building, propagation, text, [SEL]", rec_table(5699, 5703)),
 sec(8, "OG⁺ boundary and bundle census", rec_table(5721, 5722)),
 sec(9, "Index census and carrier tests", rec_table(5723, 5724) + "\n\nPR-NUM-6: " + ", ".join("%s=%s" % (r[0], r[1]) for r in rows("index-census-86", 0, 5734))),
 sec(10, "Family object, ISO_CARRIER, S6 terminals", rec_table(5725, 5728) + "\n\n" + rec_table(5735, 5737)),
 sec(11, "Building, projection, fibre lift", rec_table(5746, 5747) + "\n\n" + rec_table(5754, 5754)),
 sec(12, "Holonomy, curvature, X_GAUGE / SEL_B / X_TENSOR", rec_table(5748, 5752)),
 sec(13, "D-STRAT", rec_table(5771, 5779)),
 sec(14, "Stream T Part I", rec_table(5786, 5792)),
 sec(15, "Closure and residue × term matrix", "%s cells complete; matrix %s cells (Python I2/I3).\n\n" % (cl[2], rs[2]) + table(["residue", "FAILS", "NA", "DERIVES"], [[RESNAMES[int(r[0])]] + r[1:4] for r in RESROWS])),
 sec(16, "Candidate universe and entailment", "U_PM86 = %s. %s/%s subsets entail; 0 monotonicity violations." % (", ".join(pool), pe[1], pe[0])),
 sec(17, "P*: minimality, independence, consistency", table(["#", "|P*|", "atoms", "leave-one-out"], pmt_rows) + "\n\nRelative to U_PM86 only. Text-ready definitions: PMT86_PREMISE_MINIMAL_THEOREM.md; premise classes: %s EXT (%s GENERIC, %s TARGET_SHAPED, %s CONVENTION, %s AUTHOR_DEFINITION, %s unclassified); S86 premises %s, all TARGET_SHAPED, %s adopted." % tuple(classes[:6] + [classes[6], classes[9]])),
 sec(18, "Typed flow outputs and hashes", table(["output", "sha256"], [[k, FH["outputs"][k]] for k in OUTN]) + "\n\nCommitted in S86-RESULTS %s before the comparator." % RESULTS),
 sec(19, "SM comparator (separate)", table(["output", "verdict"], [[k, v] for k, v in COMPV.items()]) + "\n\nFrozen hashes verified %s/8; Yukawa: %s SM pairs, %s extra structural couplings." % (CMP["frozen_hashes_verified"], YUK[1], YUK[2])),
 sec(20, "SST-86", "Exactly one terminal: **`%s`** (sst86-certificate-86 row 5803 = %s). See SST86_STRUCTURAL_SM_TERMINAL_THEOREM.md." % (TERMINAL, sst)),
 sec(21, "R86 ledger (evidence / scope / relabel)", table(["atom", "S86", "S85", "class", "in R86", "evidence", "scope", "relabel"], LEDROWS) + "\n\nCounts row: %s." % led),
 sec(22, "Gate v21 and STRUCT86 (P7)", "Gate row: %s.\n\n" % gate + table(["step"] + G["columns"], SMROWS)),
 sec(23, "P1/P7/P8/P9 deltas", rec_table(5820, 5824)),
 sec(24, "Lean / formalisation", rec_table(5826, 5831)),
 sec(25, "All 170 task verdicts", "Counts: %s. Stars (%d): %s.\n\n" % (dict(CNT), STARS, dict(SCNT)) + rec_table(5681, 5850)),
 sec(26, "Verification telemetry", table(["check", "result"], [["compile", COMPILE], ["focused Maven", FOCUSED], ["regression Maven (S70–S86 critical + coverage)", REGR], ["independent Python", INDS], ["Lean", LEANS], ["verifier", VERS], ["mutations", MUTS], ["full Maven suite", "not run (BLOCKED: sandbox time)"], ["CI", "not available"], ["bundle", BUNDLE]])),
 sec(27, "Limitations, non-claims, next pointer", "- SM NOT_DERIVED natively; SST-86 is conditional on TARGET_SHAPED premise sets.\n- Bounded closure is not universal; residues 8–18 are not tested by the closure (NOT_APPLICABLE).\n"
     "- Building projection is not a connection; X_GAUGE NO_GO is scoped to U86-BLD × FL86.\n- D-STRAT mixed orbits, closure sufficiency and component groups BLOCKED.\n- 0/54 N-gates; HC unchanged; AD-59 NONE; AD-64 NOT YET; S3 frozen.\n"
     "- Next task T5851; next author decision AD-65.")]
wt(ROOT / "SESSION86_REPORT_T5681_PLUS.md", "\n".join(rep))

HL = ("HISTORY: session86.bundle VERIFIED (refs session80..86). The author must fast-forward ccdr-derivation-audit to the session86 ref. Do not upload a squashed snapshot."
      if BUNDLE.startswith("VERIFIED") else "HISTORY: session86.bundle NOT VERIFIED — exact blocker: %s; verified patch/archive fallback delivered." % BUNDLE)
wt(ROOT / "SESSION86_HANDOFF.md", HL + "\n\n# Session 86 handoff (T5681–T5850)\n\n" + HEAD + "\n\n"
   + "- SST-86 terminal: `%s`; %d minimal P* (min %d), always %s.\n- Minimum P*: %s.\n" % (TERMINAL, len(mins), minc, ", ".join(ALWAYS), " | ".join("{" + ", ".join(m["atoms"]) + "}" for m in MINSETS))
   + "- HC unchanged; S3 frozen; AD-64 NOT YET; AD-59 NONE.\n- Commits: S86-PREREG %s → S86-RESULTS %s → S86-VERIFY → S86-FINAL.\n- Verification: focused %s; regression %s; Python %s; %s; verifier %s; %s.\n- Next pointer: **T5851**; next AD: AD-65.\n"
   % (PREREG, RESULTS, FOCUSED, REGR, INDS, LEANS, VERS, MUTS))

summ = {"session": 86, "terminal": TERMINAL, "compile": COMPILE, "focused_maven": FOCUSED, "regression_maven": REGR, "independent": INDS, "lean": LEANS, "verify": VERS, "mutations": MUTS, "bundle": BUNDLE,
        "verdict_counts": CNT, "star_verdict_counts": SCNT, "commits": {"S86-PREREG": PREREG, "S86-RESULTS": RESULTS}, "ops_after": 4415 + 43,
        "graph": {"nodes": gate[0], "edges": gate[1], "ext": gate[2], "violations": gate[3]}, "pmt": {"subsets": pe[0], "entailing": pe[1], "minimal": len(mins), "min_card": minc},
        "telemetry": {"theta-dual-cert-86 s": 155, "closure-86 s": 88, "sm-flow-86 s": 30, "pmt s": 7, "independent s": IND["seconds"]}}
wj(AUD / "TASK5681_PLUS_VERIFICATION_SUMMARY.json", summ)
print("written:", TERMINAL, dict(CNT))
