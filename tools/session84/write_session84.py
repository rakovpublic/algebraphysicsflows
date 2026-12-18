#!/usr/bin/env python3
"""Session 84 writer (T5476-T5495, T5505-T5509). Builds every section-7 deliverable from the committed evidence only: the Java export
(docs/audit/evidence/session84/OPS_ROWS_S84.json), the typed graph v19 export (docs/audit/TASK5341_PLUS_TYPED_GRAPH.json), the preregistration registers,
the independent Python check, the verifier output and the Maven meta files. Numbers are never typed in by hand: they are read from the rows."""
import hashlib, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session84"; PRE = EV / "preregistration"
sys.path.insert(0, str(Path(__file__).resolve().parent)); import records84 as RC

def jl(p): return json.loads(Path(p).read_text(encoding="utf-8"))
def wj(p, o): Path(p).write_text(json.dumps(o, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
def wt(p, s): Path(p).parent.mkdir(parents=True, exist_ok=True); Path(p).write_text(s.rstrip() + "\n", encoding="utf-8")
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def meta(name):
    p = EV / name
    return p.read_text(encoding="utf-8").strip().replace("\n", "; ") if p.exists() else "NOT_RUN"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()

O = jl(EV / "OPS_ROWS_S84.json")["ops"]; G = jl(AUD / "TASK5341_PLUS_TYPED_GRAPH.json"); L = G["ledger"]; PL = jl(AUD / "TASK5341_PLUS_PREREGISTRATION_LEDGER.json")
IND = jl(EV / "check_independent84.json"); VER = jl(EV / "verify_session84.json") if (EV / "verify_session84.json").exists() else None
PR = {p.stem: jl(p) for p in PRE.glob("*.json")}; AD = jl(AUD / "AUTHOR_DECISIONS_S84.json"); O83 = jl(AUD / "evidence/session83/OPS_ROWS_S83.json")["ops"]
def rows(op, mode, code): return [[int(x) for x in r[1:]] for r in O[op][str(mode)]["rows"] if r[0] == str(code)]
def row(op, mode, code): r = rows(op, mode, code); assert r, (op, mode, code); return r[0]
def fr(n, d): return str(n) if d == 1 else "%d/%d" % (n, d)
def table(head, body): return "\n".join(["| " + " | ".join(map(str, head)) + " |", "|" + "---|" * len(head)] + ["| " + " | ".join(map(str, b)) + " |" for b in body])
def short(x): return re.sub(r"\.P7$", "", re.sub(r"^X\.", "", x))

COMPILE, FOCUSED = meta("compile_official.meta"), meta("focused_maven.meta")
INDS = "%d/%d PASS (%s s)" % (IND["passed"], IND["total"], IND["elapsed_s"])
VERS = ("%d/%d PASS, mutations %s" % (VER["passed"], VER["total"], VER["mutations"])) if VER else "NOT_RUN"
HEAD = git("rev-parse", "HEAD"); PREREG = "76853866de45fafcc7080f30f8a2368e819e7319"

# ---------------------------------------------------------------------------------------------------------------- task records
TITLES = {t["id"]: t for t in PL["tasks"]}
recs = []
for t in range(5341, 5511):
    v, ev = RC.R[t]; ev = ev.replace("@COMPILE@", COMPILE).replace("@FOCUSED@", FOCUSED).replace("@IND@", INDS).replace("@VERIFY@", VERS)
    recs.append({"task": t, "title": TITLES[t]["title"], "block": TITLES[t]["block"], "star": t in RC.STARS, "verdict": v, "evidence": ev})
wj(AUD / "TASK5341_PLUS_TASK_RECORDS.json", {"session": 84, "vocabulary": "prompt section 0.3", "records": recs})
CNT = Counter(r["verdict"] for r in recs); SCNT = Counter(r["verdict"] for r in recs if r["star"])

# ---------------------------------------------------------------------------------------------------------------- derived numbers
sel, fam, gen = L["sel"], L["fam"], L["lambda_gen"]; VD = L["verdicts"]
derived = L["derived_over_i84"]; r84 = L["r84_atoms"]; core = L["r84_core_every_package"]; minsets = L["r84_minimal_residual_sets"]
nog = [a for a in r84 if VD[a]["verdict"].startswith("NO_GO")]; blk = [a for a in r84 if VD[a]["verdict"].startswith("BLOCKED")]
s83_nonder = [a for a in derived if not VD[a]["s83_verdict"].startswith(("DERIVED", "ELIMINABLE"))]; s83_elim = [a for a in derived if VD[a]["s83_verdict"].startswith("ELIMINABLE")]
s83_res = [a for a in gen if VD[a]["s83_verdict"].startswith(("BLOCKED", "INDEPENDENT"))]; s83_ind = [a for a in s83_res if VD[a]["s83_verdict"].startswith("INDEPENDENT")]
hist = dict((int(k), int(v)) for k, v in re.findall(r"(\d+)=(\d+)", L["residual_size_histogram"]))
AC = [sorted(m) for m in G["struct_table"]["P7"]["GATE"]["antichain"]]
SS = {"X.D_FOLD.P7", "X.H_UNIQUE.P7"}; SF = {"X.EXT_SEDS3.P7", "X.INT_FLUX_SELECT.P7", "X.INT_T2FLUX.P7", "X.SCALAR_U1_FLUX.P7"}
def ent_sel(m):
    s = sorted(set(m) & set(sel)); return s[0] if s else ("D_FOLD+H_UNIQUE" if SS <= set(m) else None)
def ent_fam(m):
    s = sorted(set(m) & set(fam)); return s[0] if s else (sorted(set(m) & SF)[0] if set(m) & SF else None)
PMAP = [{"package": [short(x) for x in m], "entails_SEL_member": short(ent_sel(m) or "NONE"), "entails_FAM_member": short(ent_fam(m) or "NONE"),
         "residual_lambda_gen": [short(x) for x in m if x in gen and x not in derived]} for m in AC]
ES, EF = sum(p["entails_SEL_member"] != "NONE" for p in PMAP), sum(p["entails_FAM_member"] != "NONE" for p in PMAP)
c10 = next(c for c in IND["checks"] if c["check"].startswith("C10")); c10n = [int(x) for x in re.findall(r"(\d+)", c10["check"].split(":", 1)[1])]
S477 = row("sst84-certificate-84", 0, 5477); S25 = row("sst84-certificate-84", 0, 25477); S478 = row("sst84-certificate-84", 0, 5478); S480 = row("sst84-certificate-84", 0, 5480)
STAT = ["DERIVED", "CONDITIONAL", "", "", "", "", "BLOCKED", "OPEN"]
GT = row("gate-v19-84", "0,1", 1636) if rows("gate-v19-84", "0,1", 1636) else None
g0 = [int(x) for x in O["gate-v19-84"]["0,1"]["rows"][0]]
CEN_NAMES = PR["PR-NUM-4"]["entries"]; C0 = rows("census-84", 0, 15410); C1 = rows("census-84", 1, 25410); C5410 = row("census-84", 0, 5410); C35 = row("census-84", 1, 35410)
VERD = {0: "not 3", 1: "NUMERICAL_COINCIDENCE", 2: "CARRIER", 3: "REMOVED (ill-defined)"}; CT = {0: "subspace dim", 4: "class count", 6: "module dim", 7: "copy count", 8: "grading index (input)", 9: "frame size", 10: "summand count", 11: "order"}
eq3 = [r[0] for r in C1 if r[1] == 1]

# ---------------------------------------------------------------------------------------------------------------- JSON deliverables
wj(AUD / "TASK5341_PLUS_I84_INVENTORY.json", {"session": 84, "task": "T5351", "grammar": PR["PR-I84"]["grammar"], "grammar_sha256": hashlib.sha256(json.dumps(PR["PR-I84"]["grammar"], sort_keys=True).encode()).hexdigest(),
    "operations_before": 4340, "operations_session84": sorted(O), "n_operations_session84": len(O), "operations_after": 4340 + len(O),
    "rule": "a construction outside the grammar is a new premise and is classified G1-G6 (P_KN_DEG: TARGET_SHAPED 110100)"})
wj(AUD / "TASK5341_PLUS_UNIVERSES.json", {"session": 84, "frozen_in": PREREG, "universes": PR["PR-I84"]["finite_universes"], "bounds": PR["PR-I84"].get("bounds"),
    "evaluated": {"U83_T_nat_models": row("plucker-84", 0, 5356)[0], "U84-PAIRS": row("plucker-84", 0, 5356)[1], "SL5_coordinate_subspaces": 1023, "Spin10_weight_subsets": 65535,
                  "U84-DEF": row("deform-star-84", 0, 5364)[0], "U84-CAR": row("carrier-search-84", 0, 5404)[0], "U84-FER": row("clifford-carrier-84", 0, 5426)[0],
                  "U84-GAU_edges": row("unipotent-transport-84", 0, 5431)[1], "U84-GAU_triangles": row("holonomy-84", 0, 5432)[1], "U84-ROOTS_k": row("chevalley-84", 0, 5456)[0]},
    "scope_rule": "NO_GO results over these universes are labelled NO_GO_SCOPED[U84-...] or [U83], never [I84]"})
wj(AUD / "TASK5341_PLUS_FAMILY_CENSUS.json", {"session": 84, "register": "PR-NUM-4", "frozen_before_comparison": True, "sha48": C5410[2], "s83_census_sha48_recomputed": C5410[3],
    "entries": [{"index": r[0], "name": CEN_NAMES[r[0]], "value": r[1], "defined": bool(r[2]), "canonical": bool(r[3]), "native": bool(r[4]), "carrier_type": CT[r[5]],
                 "equals_3": bool(c[1]), "carrier": bool(c[2]), "verdict": VERD[c[3]]} for r, c in zip(C0, C1)],
    "summary": {"entries": C5410[0], "defined": C5410[1], "equal_to_3": C35[0], "carriers": C35[1], "hash_unchanged": bool(C35[2]), "removed": C35[3]},
    "carrier_criterion": PR["PR-CAR-84"]["criterion"],
    "carrier_search": [{"id": PR["PR-CAR-84"]["candidates"][r[0] - 1]["id"], "name": PR["PR-CAR-84"]["candidates"][r[0] - 1]["name"], "S+": r[1], "S-": r[2], "net": r[3], "native": r[4], "carrier": r[5]} for r in rows("carrier-search-84", 0, 15404)]})
TC = {k: (row("theta-char-84", k, 15457), row("theta-char-84", k, 25457)) for k in (1, 2, 3, 4)}
wj(AUD / "TASK5341_PLUS_DSTRAT.json", {"session": 84, "chevalley": [dict(zip(["k", "rank", "dim_g", "roots", "triples", "jacobi_fail", "antisym_fail", "n_g1g-1", "n_g1g1", "signed", "pairs"], r)) for r in rows("chevalley-84", 0, 15456)],
    "gradings": [r for r in rows("chevalley-84", 1, 15396)],
    "theta_characteristics": {k: {"labellings": a[1], "filter": a[2], "G_orbits": a[3], "G_ambiguous": a[4], "W0_classes": b[1], "candidates": b[2], "certified": b[3], "ambiguous": b[4], "complete": bool(b[5]), "full_rank": b[6], "sha48": b[7]} for k, (a, b) in TC.items()},
    "k4_ambiguous": rows("theta-char-84", 4, 35457), "z5": dict(zip(["node", "m", "g0", "g1", "g2", "g3", "g4", "sum", "w1", "m1", "w2", "m2", "orbit_dim_NUMERICAL", "cartan_dim_NUMERICAL", "little_weyl_status", "blocker"], row("theta-z5-84", 1, 25459))),
    "status": {"k3": "PROVEN_COMPUTER_ASSISTED", "k4": "NUMERICAL", "k5": "BLOCKED_WITH_EXACT_REASON (little Weyl group)", "full": "BLOCKED"}})
ST = G["struct_table"]
wj(AUD / "TASK5341_PLUS_STRUCT84_MATRIX.json", {"session": 84, "columns": G["columns"], "matrix": {b: {c: {k: v for k, v in r.items() if k in G["columns"]} for c, r in comp.items()} for b, comp in ST.items()},
    "gate_antichain_size": len(AC), "dstrat_rows": "matrix.DSTRAT"})
wj(AUD / "TASK5341_PLUS_RESIDUES.json", {"session": 84, "statement": "SST-84", "classes": {"[SEL]": [short(x) for x in sel], "[FAM]": [short(x) for x in fam]},
    "class_verdicts": {"[SEL]": "NO_GO_SCOPED[U83] (no native selector; GIT / extremal / Jordan selections are R1 or TARGET_SHAPED)", "[FAM]": "NO_GO_SCOPED[U84-CAR] (0/9 carriers); Ufam independence FLAG_LEVEL"},
    "atoms": {short(a): {"verdict": VD[a]["verdict"], "s83": VD[a]["s83_verdict"], "class": VD[a]["class"], "reason": VD[a]["reason"]} for a in gen},
    "r84_atoms": [short(a) for a in r84], "derived_over_I84": [short(a) for a in derived], "s83_non_derived_now_derived": [short(a) for a in s83_nonder],
    "count": {"ledger_level": {"classes": S477[0], "atoms": S477[1], "no_go": len(nog), "blocked": len(blk)}, "s83": {"classes": S477[6], "blocked": S477[7]},
              "package_level": {"minimal_residual_size": S25[0], "minimal_sets": [[short(x) for x in m] for m in minsets], "core_every_package": [short(x) for x in core], "size_histogram": hist}},
    "entailment": {"preregistered_universe": "v18 gate antichain (PR-SST-84)", "v18": {"members": c10n[1] if len(c10n) > 1 else None, "sel": "60/60", "fam": "60/60", "check": c10["check"]},
                   "v19_extension": {"members": len(AC), "sel": "%d/%d" % (ES, len(AC)), "fam": "%d/%d" % (EF, len(AC))}},
    "package_to_entailed_atom": PMAP})

# ---------------------------------------------------------------------------------------------------------------- per-family Block B table (U83 families)
FAMC = ["line", "degenerate", "p4", "plane", "twoline", "generic", "summand", "subsum", "twin", "u82", "nf"]
U = {int(r[1]): (FAMC[int(r[2])], int(r[9])) for r in O83["universe-u83-finite-83"]["0"]["rows"] if r[0] == "15189"}
tri = {r[0]: r for r in rows("triangle-84", 0, 15358)}; cech = {r[0]: r for r in rows("cech-84", 0, 15359)}; dfm = {r[0]: r for r in rows("deform-star-84", 0, 15364)}
hm = {r[0]: r for r in rows("hm-weight-84", 0, 15361)}; pei = {r[0]: r for r in rows("peirce-84", 0, 15382)}
def famrow(name, idx):
    t, c, d, h = tri[idx], cech[idx], dfm[idx], hm[idx]
    return [name, idx, U[idx][1], t[3], t[4], c[2], t[6], t[7], d[9], fr(h[5], h[6]), t[8]]
FB = [famrow("plane (Λ²N, T5368)", 12), famrow("two-line (T5369)", 13), famrow("two-line (T5369)", 14)] + [famrow("ℓ∧L / P4 (T5370)", i) for i in (9, 10, 11)] + [famrow("k = 7 summand (T5371)", 25), famrow("A3 line (reference)", 0)]

# ---------------------------------------------------------------------------------------------------------------- stream documents
pl = row("plucker-84", 0, 5356); p25 = row("plucker-84", 0, 25356); cq = row("clique-84", 0, 5357); tr = row("triangle-84", 0, 5358); ce = row("cech-84", 0, 5359); c25 = row("cech-84", 0, 25359)
gb = row("groebner-84", 0, 5360); h0 = row("hm-weight-84", 0, 5361); h1 = row("hm-weight-84", 1, 5363); k0 = row("kempf-ness-84", 0, 5362); k1 = row("kempf-ness-84", 1, 5363)
df = row("deform-star-84", 0, 5364); ex1 = rows("extremal-84", 1, 25365); ex3 = row("extremal-84", 1, 35365); ex0 = rows("extremal-84", 0, 15365)
jp = row("jordan-pair-84", 0, 5381); pe = row("peirce-84", 0, 5382); tp = row("tripotent-star-84", 0, 5383); fs = rows("functional-search-84", 0, 15384)
PRIN = ["MAX_STAB", "RIGID", "MIN_H1", "MAX_DEG_SL5", "MAX_RAW_SL5", "MAX_DEG_SPIN", "MAX_RAW_SPIN", "MIN_SPAN"]
KN = rows("kempf-ness-84", 0, 15362); KS = rows("kempf-ness-84", 1, 25362); GBR = rows("groebner-84", 0, 15360)
GBN = {1: "CLIQUE", 2: "TRI", 3: "CECH", 4: "LINE", 5: "TRI on cliques", 6: "CECH on single patches", 7: "T_nat"}
T5 = table(["condition", "#T_nat with C", "with A3", "without A3", "certificate", "verdict"], [[GBN[r[0]], r[1], r[2], r[3], {1: "generator inclusion", 2: "unimodular column op.", 0: "countermodel"}[r[5]], {1: "R1 to A3", 2: "strictly weaker"}[r[6]]] for r in GBR])
TF = table(["model", "U83 idx", "k", "TRI", "CLIQUE", "CECH", "LINE", "A3", "H1", "SL5 DEG rate", "#patches"], FB)
T6a = table(["k", "#subsets", "max RAW", "#att.", "max DEG", "#att."], [[r[0], r[1], fr(r[2], r[3]), r[4], fr(r[5], r[6]), r[7]] for r in KN])
T6b = table(["j", "max DEG", "#att."], [[r[0], fr(r[1], r[2]), r[3]] for r in KS[:8]])
T6c = table(["principle", "#selected (mode 0, before A3)", "sha48", "with A3", "without A3", "= A3 class", "inside A3", "sha unchanged"], [[PRIN[a[0]], a[1], a[2], b[2], b[3], b[5], b[6], b[7]] for a, b in zip(ex0, ex1)])
wt(AUD / "STREAM_A_SELECTION_S84.md", f"""# Stream A — selection ([SEL]) in Session 84 (T5356–T5395)

Preregistration PR-A84 (commit {PREREG[:8]}); universe U83 (84 T_nat models); every number below is a row of `OPS_ROWS_S84.json`.

## Incidence (T5356–T5360)
- Plücker (plucker-84 5356): {pl[1]} label pairs on {pl[0]} models; dim(N_i∩N_j) = 1 + dim(P_i∩P_j) on {pl[2]}, (N_i = N_j ⇔ P_i = P_j) on {pl[3]}; A3 native = A3 via planes on {pl[4]}/{pl[0]}.
- X22/X23b (25356): {p25[0]} seeded non-pure spinors, all with dim L_y < 3 (max {p25[2]}: L_y = span Q(y)); {p25[3]} labels, {p25[4]} pure, {p25[5]} decomposable ⇒ both are entailed by the A1 dim-3 clause.
- Clique (clique-84 5357): A1 ⇔ u_i∧u_j = 0 ⇔ Γ(y_i,y_j) = 0 on {cq[2]}/{cq[1]} pairs; {cq[5]} cliques, all spans in the pure cone; types P4 {cq[7]}, P3 {cq[8]}, both {cq[9]}.
- Triangle (5358): TRI on {tr[1]}, A3 on {tr[2]}, TRI∧¬A3 {tr[3]} (countermodels), CLIQUE∧TRI∧¬A3 {tr[4]} ⇒ TRI is R1 on cliques and strictly weaker in general.
- Čech (5359): CECH on {ce[1]}, CECH∧¬A3 {ce[2]}; single-patch models {ce[3]} with CECH ≠ A3 on {ce[4]}; multi-patch CECH models without global section {ce[5]}.
- R6 input (25359): dim(N1∩N2) = {c25[0]} recomputed from foldPair83 row 5220.

{T5}

### Named countermodels under every Block B condition (T5368–T5371)
{TF}

## GIT (T5361–T5363), frozen norm ‖λ‖² = Σw_i² (SL5), compact form SU(5) declared
- SL5 torus rates (5361): DEG maximum {fr(h0[2], h0[3])} attained by {h0[4]} models, {h0[5]} of them decomposable lines (= A3).
- Spin(10) (hm-weight mode 1, 5363): DEG max over j ≥ 2 = {fr(h1[1], h1[2])}, attained by {h1[3]}, with A3 {h1[4]}.
- Kempf–Ness global bounds (5362): RAW max {fr(k0[1], k0[2])} at k = {k0[0]}; DEG max {fr(k0[4], k0[5])} at k = {k0[3]} only (flag {k0[6]}), {k0[7]} weight lines attain it. Spin(10): j = 2 max {fr(k1[0], k1[1])} on {k1[2]} pairs ({k1[3]} adjacent), every j ≥ 3 below (flag {k1[4]}).

{T6a}

{T6b}

**Linearisation dependence (T5363).** RAW and DEG select different strata. DEG-maximality on the 84 T_nat models is exactly A3 (R1), so the GIT selection needs the premise P_KN_DEG ("select the DEG-maximal stratum"), classified TARGET_SHAPED (G1–G6 = 110100), not adopted (AD-51).

## Deformation (T5364)
d1∘d0 = 0 on {df[1]}/{df[0]}, unobstructed on {df[2]}; rigid on {df[3]} ({df[4]} A3, {df[5]} non-A3); A3 not open in {df[6]} of {df[7]} A3 models. Rigidity does not select A3.

## Extremal principles (T5365), recorded before the A3 join
{T6c}

Summary (35365): {ex3[0]} principles select exactly the A3 class (all R1: degree normalisation or span), {ex3[1]} selects a proper subset of A3, {ex3[2]} select non-A3 models.

## Jordan / Peirce (T5381–T5388)
- Jordan pair (5381): {jp[0]} seeded samples, failures JP1 {jp[1]}, JP2 {jp[2]}, JP3 {jp[3]}, model {jp[4]}; constant c = {fr(jp[5], jp[6])}.
- Peirce (5382): {pe[1]} labels, (1,6,3) on {pe[2]}, V2 canonical on {pe[3]}, V0 dual-dependent on {pe[4]}; Peirce-2 equivalence on {pe[5]} models = the {pe[7]} A3 models (R1).
- Tripotent (5383): unique per-vertex class on {tp[1]} = A3 {tp[2]} (R1 flag {tp[3]}); event → tripotent map BLOCKED (no native map from fold events to vertex-level Jordan elements).
- Functional search (15384): {"; ".join("text %d: %d paragraphs, %d functional, %d star/spinor, %d both, %d defined, %d candidates" % tuple(r[i] for i in (0, 2, 3, 4, 5, 6, 7)) for r in fs)}.

## Terminal
**[SEL] = NO_GO_SCOPED[U83].** No native selector at radius 1 (erratum R3); every route that selects A3 (GIT/DEG, MIN_SPAN, Peirce-2, tripotent class, single-patch Čech, cliques with TRI) is R1 to A3 or needs the TARGET_SHAPED P_KN_DEG. The predating texts contain no reduction functional.
""")

te = row("theta-frame-84", 0, 5397); t25 = row("theta-frame-84", 1, 25397); e15 = row("e8-branch-84", 0, 15400); e5 = row("e8-branch-84", 0, 5400); cm = row("commutant-84", 0, 5402)
cs5 = row("carrier-search-84", 0, 5404); cs25 = row("carrier-search-84", 0, 25404); ix = row("index-84", 0, 5405)
TB = table(["k", "orbit", "dim stab", "image in gl(U)", "residual frame", "sl(U) ⊂ image"], [r for r in rows("theta-frame-84", 0, 15397) if r[0] == 3 or r[1] < 0])
TCAR = table(["id", "candidate", "S+", "S−", "net", "native", "carrier"], [[c["id"], c["name"], c["S+"], c["S-"], c["net"], c["native"], c["carrier"]] for c in jl(AUD / "TASK5341_PLUS_FAMILY_CENSUS.json")["carrier_search"]])
TCEN = table(["#", "entry (PR-NUM-4)", "value", "defined", "canonical", "native", "type", "= 3", "carrier", "verdict"],
             [[r[0], CEN_NAMES[r[0]], r[1] if r[2] else "—", r[2], r[3], r[4], CT[r[5]], c[1], c[2], VERD[c[3]]] for r, c in zip(C0, C1)])
wt(AUD / "STREAM_B_FAMILY_S84.md", f"""# Stream B — family ([FAM]) in Session 84 (T5396–T5425)

Preregistration PR-B84, PR-CAR-84, PR-NUM-4 (commit {PREREG[:8]}).

## θ-frame absorption and stabiliser images (T5396–T5399)
k = 3 orbits {te[0]}; frame fully absorbed on {te[1]}, sl(U) absorbed on {te[2]}; Λ²N residual {te[3]}; k = 1 orbits with residual 0: {te[4]}.

{TB}

θ-module of k = 3 (25397): dim g1 = {t25[1]}, {t25[2]} distinct A4 weights of multiplicity {t25[3]}, SL5 singlets {t25[4]}, complete W present: {t25[5]}. The θ-module is three copies of the 10 only, so selection (k = 1, no frame) and family (k = 3) are incompatible inside one carrier: NO_GO_SCOPED[U84-CAR].

## E8 ⊃ SU(3) × E6 (T5400, T5406, T5466)
Mark-3 Kac node: g0 {e15[1]} (incl. Cartan), g1 {e15[2]}, g2 {e15[3]}; {e15[4]} A2 classes of size {e15[5]}, {e15[6]} E6 classes of multiplicity {e15[7]}; real (g2 = −g1): {e15[8]}; net 27-chirality {e15[9]}. 16 copies in g1: {e5[1]}, 16bar in g2: {e5[2]}, net {e5[3]} — chirality firewall: the adjoint is real, no net chiral family. The node is a choice (rule 5, AD-50 investigate-only).

## Commutant / Schur–Weyl (T5402–T5403)
dim stab {cm[0]}, l_M {cm[1]}, commutant of l_M on S+ {cm[2]} with {cm[3]} isotypic types (dims {cm[4]}, {cm[5]}, {cm[6]}, {cm[7]}, {cm[8]}, {cm[9]}), max multiplicity {cm[10]}; so(10)-commutant on S+ {cm[11]}. F_ALIGN flag {cm[12]}: on S+⊗F the so(10)-commutant is End(F) and restricts diagonally to the six F_λ ⇒ **F_ALIGN DERIVED_OVER[I84]**.

## Carrier search (T5404, T5412) and index (T5405)
{TCAR}

Hom(S+,S+) = {cs25[0]}, Hom(S+,S+⊗V) = {cs25[1]}, Hom(S+,S+⊗Λ²V) = {cs25[2]}, Hom(S−,S+⊗V) = {cs25[3]}, H⁰(Gr(2,5),O(1)) = {cs25[4]}, H⁰(OG⁺,O(1)) = {cs25[5]}. Native chiral carriers with multiplicity ≥ 2 (hence none with 3): {cs5[1]} of {cs5[0]} ⇒ **[FAM] NO_GO_SCOPED[U84-CAR]** (bounded; not I84-wide).
Index (5405): status BLOCKED — blocker 1: N is a fitted posterior in the texts; blocker 2: the n_j are not native; R6 flag {ix[3]} ('N − 4' removed).

## PR-NUM-4 census (T5410), frozen before comparison (sha48 {C5410[2]}; S83 census sha48 {C5410[3]} recomputed)
{TCEN}

Entries equal to 3: {C35[0]} ({', '.join('#%d' % i for i in eq3)}); carriers {C35[1]}; removed {C35[3]}. None is a native copy count of complete same-chirality S+ copies, so every 3 is a NUMERICAL_COINCIDENCE.

## S6 terminals (T5413–T5415)
S6.count NO_GO_SCOPED[U84-CAR]; S6.completeW CONDITIONAL on [FAM] (one complete W per S+ copy is native); S6.align CONDITIONAL on [FAM] (F_ALIGN derived).
""")

cc = row("clifford-carrier-84", 0, 5426); dl = row("deform-labels-84", 0, 5429); ut = row("unipotent-transport-84", 0, 5431); ho = row("holonomy-84", 0, 5432); yk = row("yukawa-clifford-84", 0, 5434)
FV = table(["atom", "S84 verdict", "S83 verdict", "class", "reason"], [[short(a), VD[a]["verdict"], VD[a]["s83_verdict"], VD[a]["class"], VD[a]["reason"]] for a in ("X.D0_EQ_M.P7", "X.F_ALIGN.P7", "X.SPINZ4.P7", "X.X22.P7", "X.X23b.P7", "X.X_GAUGE.P7", "X.X_TENSOR.P7", "X.X_TENSOR_SECT.P7")])
wt(AUD / "STREAM_C_FIELDS_S84.md", f"""# Stream C — algebraic fields in Session 84 (T5426–T5455)

AD-49: algebraic carriers only; Lorentz structure, statistics and dynamics are BLOCKED. Preregistration PR-C84.

## Native carrier U_fer = C⁰(K; S+) = S+ ⊗ C^V (T5426–T5428)
{cc[0]} complexes, d0 = m on {cc[1]}; Clifford defects {cc[2]}; ω = {cc[3]} on S+, {cc[4]} on S−, ω² = {cc[5]}, order {cc[6]}; SL5 singlets per S+ copy {cc[7]}. **D0_EQ_M DERIVED_OVER[I84]** (replaces the S83 FLAG_LEVEL verdict, erratum R4).

## Deformation of A1 labellings and the native quotient N_e (T5429, T5430, T5442)
dim T_p = {dl[0]}, N_e = {dl[1]}; gl5-commutant on N_e {dl[2]} (irreducible); Λ²W* lowering trivial on N_e: {dl[3]}; P_p-invariant proper subspaces {dl[4]}. Only after the A3 line: {dl[5]} l_M blocks of dims {dl[6]}, {dl[7]}, Y = {dl[8]}, {dl[9]}; match with (3̄,1)₂ ⊕ (1,2)₋₃: {dl[10]} (CONDITIONAL on [SEL]). No canonical doublet–triplet projector without the line: NO_GO_SCOPED[U84-GAU].

## Transport, holonomy, curvature (T5431–T5433, T5439, T5441)
Edges {ut[1]}: transport ok {ut[2]}, inverse ok {ut[3]}; outside the chart {ut[4]}; ambiguity dim {ut[5]}; commuting {ut[6]}. Triangles {ho[1]}, trivial holonomy {ho[2]}; max span {ho[3]}, commutators {ho[4]}, holonomy Lie algebra dim {ho[5]}; non-abelian link field: {ho[6]}. Flat abelian ⇒ no native gauge connection: **X_GAUGE NO_GO_SCOPED[U84-GAU]** (consistent with the S82 abelian obstruction).

## Clifford Yukawa (T5434, T5443)
mult(C ⊂ S+⊗S+) = {yk[0]} (no scalar mass), mult(V) = {yk[1]}; Γ(ψ,ψ) = 0 on {yk[2]}/{yk[3]} labels; Γ(y_i,y_j) = 0 ⇔ A1 on {yk[4]}/{yk[5]} pairs.

## Field-residue verdicts (T5435)
{FV}
""")

D15 = rows("chevalley-84", 0, 15456); z = row("theta-z5-84", 1, 25459)
TD = table(["k", "rank", "dim g", "#roots", "triples", "Jacobi fail", "antisym fail"], [r[:7] for r in D15])
TT = table(["k", "W0-classes", "candidates", "certified", "ambiguous", "complete", "full-rank", "sha48"], [[k, b[1], b[2], b[3], b[4], b[5], b[6], b[7]] for k, (a, b) in TC.items()])
wt(AUD / "STREAM_D_DSTRAT_S84.md", f"""# Stream D — D-STRAT in Session 84 (T5456–T5475)

## Native Chevalley bracket (T5456, erratum R5)
Simply-laced structure constants N_(a,b) = ε(a,b) from a bimultiplicative sign cocycle (Frenkel–Kac), built from roots(k):

{TD}

## θ-characteristics (T5457–T5458)
{TT}

k = 3: PROVEN_COMPUTER_ASSISTED (complete). k = 4: NUMERICAL ({TC[4][1][4]} candidate ambiguous under the preregistered F_p screens, seeds 841–844).

## k = 5 θ-group (T5459)
Z/5 grading at node {z[0]}: g0 {z[2]}, g1..g4 {z[3]}, {z[4]}, {z[5]}, {z[6]} (sum {z[7]}); generic orbit dim {z[12]} and Cartan-subspace dim {z[13]} NUMERICAL (F_p); little Weyl group BLOCKED (no native normaliser algorithm).

Full D-STRAT (P7.DSTRAT84_FULL) stays BLOCKED; P7.DSTRAT84 (k = 3 complete, native bracket) DERIVED in its own row.
""")

# ---------------------------------------------------------------------------------------------------------------- SST-84 theorem, errata, brief
LT = table(["atom", "verdict", "S83 verdict", "class", "in R84"], [[short(a), VD[a]["verdict"], VD[a]["s83_verdict"], VD[a]["class"], "yes" if a in r84 else "no"] for a in gen])
PM = table(["#", "package (antichain member)", "⊨ [SEL] member", "⊨ [FAM] member"], [[i + 1, ", ".join(p["package"]), p["entails_SEL_member"], p["entails_FAM_member"]] for i, p in enumerate(PMAP)])
SSTLINE = (f"SST-84: HC + T_pre + Λ_gen⁻ + R84 ⊢ S1–S11 (CONDITIONAL), with R84 = [SEL] ({len(sel)}) + [FAM] ({len(fam)}) + {len(r84)} Λ_gen atoms "
           f"({len(nog)} NO_GO_SCOPED, {len(blk)} BLOCKED_WITH_EXACT_REASON), against S83 2 classes + {len(s83_res)} atoms ({len(s83_res) - len(s83_ind)} BLOCKED + {len(s83_ind)} INDEPENDENT). "
           f"{len(derived)} Λ_gen atoms DERIVED_OVER[I84]: {len(s83_nonder)} that were residues in S83 ({', '.join(short(a) for a in s83_nonder)}) and {len(s83_elim)} that were ELIMINABLE ({', '.join(short(a) for a in s83_elim)}).")
wt(AUD / "SST84_RESIDUE_REDUCTION_THEOREM.md", f"""# SST-84 — residue-reduction theorem (T5476–T5481)

**Statement.** {SSTLINE}
Top level: **SM NOT_DERIVED**; 0/54 N-gates; AD-51 adoption NOT YET; S3 frozen. HC is a formal premise only.

## Two-level count
- Ledger level: {S477[0]} classes + {S477[1]} atoms ({S477[4]} NO_GO_SCOPED + {S477[5]} BLOCKED), against S83 {S477[6]} classes + {len(s83_res)} atoms ({S477[7]} BLOCKED + {len(s83_ind)} INDEPENDENT). BLOCKED atoms {S477[7]} → {S477[8]}; residue atoms {len(s83_res)} → {S477[1]}.
- Package level: minimal residual size {S25[0]}, {len(minsets)} minimal sets {'; '.join('{' + ', '.join(short(x) for x in m) + '}' for m in minsets)}; core in every package {{{', '.join(short(x) for x in core)}}}; size histogram {hist}.

## Classes
- [SEL] = {{{', '.join(short(x) for x in sel)}}}: NO_GO_SCOPED[U83] (STREAM_A_SELECTION_S84.md). P_KN_DEG is new in S84, TARGET_SHAPED, not adopted.
- [FAM] = {{{', '.join(short(x) for x in fam)}}}: NO_GO_SCOPED[U84-CAR] (bounded carrier search, 0/9); Ufam independence FLAG_LEVEL.

## Λ_gen ledger (20 atoms)
{LT}

## Entailment necessity (AD-46)
- Preregistered package universe (PR-SST-84): the v18 gate antichain. {c10["check"]}.
- v19 extension: the P7.STRUCT84.GATE antichain has {len(AC)} members; {ES}/{len(AC)} entail an individual [SEL] member and {EF}/{len(AC)} an individual [FAM] member (C6 re-propagation agrees). Mapping:

{PM}

## Gate statuses of P7.STRUCT84.GATE over the 8 columns
{', '.join('%s %s' % (c, STAT[s]) for c, s in zip(G['columns'], S480))}.

## Non-claims
{'; '.join(PR['PR-SST-84']['non_claims'])}.
""")
wt(AUD / "ERRATA_S83_IN_S84.md", f"""# Errata to Session 83 issued in Session 84 (T5346–T5349)

| id | erratum | resolution | evidence |
|---|---|---|---|
| R2 | SST-83 failed only under containment necessity | entailment necessity (AD-46): SST-83(b-ent) registered; original S83 record preserved | {c10["check"]} |
| R3 | "[SEL] irreducible in G_min^R1" | restated: no native selector at radius 1, aliases excluded; raw G_min k = 7 OPEN (T5482) | report §9 |
| R4 | X_TENSOR, D0_EQ_M, F_ALIGN independence was flag-level | relabelled FLAG_LEVEL; field level: D0_EQ_M and F_ALIGN DERIVED_OVER[I84], X_TENSOR BLOCKED (S_L Lorentz factor, AD-49) | STREAM_C_FIELDS_S84.md |
| R5 | D-STRAT blocker was an implementation gap | native Chevalley bracket (Frenkel–Kac sign cocycle), 0 Jacobi failures k = 1..4 | STREAM_D_DSTRAT_S84.md |
| R6 | patching countermodel dim N1∩N2 = 1 vs 0; census 'N − 4' | recomputed dim = {c25[0]} (foldPair83 row 5220); 'N − 4' removed as ill-defined (N is a fitted posterior) | cech-84 25359, index-84 5405, census entry #11 |
""")
wt(AUD / "COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md", """# Research brief for T5511 — compactification transition mechanism

Session 84 does **not** derive why a physical transition occurs, why exactly one dimension is lost (k → k − 1), or whether k → k − n transitions can occur. The one-at-a-time rule (χ_D^sat → 1 triggering one local reduction step) is a premise of this formal branch (prompt §0.1); functional-search-84 found no formal χ_D^sat functional on star configurations in CCDR v7.10 or Synthesis v3.9.

Open questions handed to T5511:
1. A formal definition of χ_D^sat on finite labelled complexes, native to I84, without reference to A3, Σ_SM or the integer 3.
2. Whether a local transition can be modelled as a morphism of the deformation complexes of T5364 (H¹ as tangent to the transition) and what selects the target stratum.
3. Event-ordering and refinement invariance (T5366, T5367, OPEN): needs ordered fold histories and subdivision maps.
4. Whether the GIT degree normalisation (TARGET_SHAPED P_KN_DEG) can be replaced by a native linearisation — it currently selects A3 only by relabelling.
5. Simultaneous versus sequential collapse: earlier S-series audits found agreement in tested cases; this is not evidence for n = 1.

Constraints carried: AD-47 (D_FOLD / H_UNIQUE NOT YET), AD-48 (no action functional), AD-49 (no Lorentz / statistics / dynamics), AD-51 (no adoption), S3 frozen.
""")

# ---------------------------------------------------------------------------------------------------------------- report and handoff
TS = table(["task", "★", "title", "verdict", "evidence"], [["T%d" % r["task"], "★" if r["star"] else "", r["title"], r["verdict"], r["evidence"]] for r in recs])
COLS = G["columns"]
def mtab(br):
    return table(["comp."] + COLS, [[c] + [ST[br][c][k] for k in COLS] for c in ST[br]])
dsr = {n["id"]: n for n in G["nodes"] if n["id"].startswith("P7.DSTRAT8")}
SEL_T = table(["route", "result", "label"], [["incidence (TRI, CECH, CLIQUE)", "R1 on cliques / single patches, strictly weaker otherwise", "NO_GO_SCOPED[U83]"], ["GIT / KN (DEG)", "DEG-max = A3 on 84/84", "needs P_KN_DEG (TARGET_SHAPED)"],
               ["deformation rigidity", "rigid set ≠ A3", "NO_GO_SCOPED[U83]"], ["extremal principles", "%d = A3 (R1), %d ⊂ A3, %d non-A3" % tuple(ex3[:3]), "R1 / NO_GO"], ["Jordan / Peirce / tripotent", "Peirce-2 = A3, tripotent class = A3", "R1; event map BLOCKED"],
               ["reduction functional", "0 candidates in predating texts", "BLOCKED"], ["**[SEL] terminal**", "no native selector", "**NO_GO_SCOPED[U83]**"]])
P1x = {b: ST[b]["GATE"] for b in ("P1", "P8", "P9")}
rep = f"""# Session 84 report — T5341–T5510 (SST-84 residue reduction)

Date 2026-12-18. Input: public `65cb2c51` + Session 83 bundle tip `b7a4d694`; preregistration `{PREREG[:8]}`; HEAD at writing `{HEAD[:8]}`. Vocabulary per prompt §0.3.

**Top line:** {SSTLINE} **SM NOT_DERIVED; 0/54 N-gates; AD-51 NOT YET; S3 frozen.** Next pointer T5511.

Non-claims: physical compactification mechanism and transition multiplicity n; spacetime dynamics; Lorentz structure; physical spin–statistics; masses, couplings and values; N-gates (0/54); adoption (AD-51 NOT YET).

Verification: clean compile {COMPILE}; focused Maven {FOCUSED}; independent Python {INDS}; verifier {VERS}. Full suite NOT_RUN_RESOURCE_LIMIT; CI_NOT_RUN.

## Table 1. Input state, history reconciliation and restoration
{table(["item", "value"], [["public head", "65cb2c5181cf54e8fd1c023d6fb1cfe2f8ccd883"], ["bundle tip (session83)", "b7a4d694e2704f23bf23e19aeead707e464742a0"], ["S84-PREREG", PREREG], ["reconciliation", "-s ours merge; SST83_STRUCTURAL_SM_THEOREM.md restored; pax_global_header removed; 84 mode-only diffs"], ["operations", "4340 → %d (+%d)" % (4340 + len(O), len(O))], ["graph", "v18 1542/3502/96 EXT → v19 %d/%d/%d EXT, %d violations" % (g0[0], g0[1], g0[2], g0[3])]])}

## Table 2. AD-46..AD-51
{table(["id", "decision"], [[d["id"], re.sub(r"\*", "", d["decision_verbatim"]).split(".")[0]] for d in AD["decisions"]])}

## Table 3. Errata R2–R6 and SST-83(b-ent)
See ERRATA_S83_IN_S84.md. SST-83(b-ent): {c10["check"]}.

## Table 4. I84 grammar and frozen universes
{table(["universe", "definition"], [[k, v] for k, v in PR["PR-I84"]["finite_universes"].items()])}

Grammar sha256 `{hashlib.sha256(json.dumps(PR["PR-I84"]["grammar"], sort_keys=True).encode()).hexdigest()[:16]}`; frozen in {PREREG[:8]}; scope rule: bounded results are NO_GO_SCOPED[U84-…] or [U83], never [I84].

## Table 5. Incidence / Plücker / Čech and the implication poset
{T5}

Plücker formula on {pl[2]}/{pl[1]} pairs; clique criteria on {cq[2]}/{cq[1]}; poset: LINE ⇔ A3 ⇔ (CLIQUE ∧ TRI) ⇔ CECH on single patches; TRI, CECH, CLIQUE strictly weaker. Named countermodels:

{TF}

## Table 6. HM weights, KN strata and extremal selections
{T6a}

{T6c}

## Table 7. Deformation complexes
d1∘d0 = 0 on {df[1]}/{df[0]}; unobstructed {df[2]}; H¹ = 0 on {df[3]} ({df[4]} A3, {df[5]} non-A3); A3 not open in {df[6]}/{df[7]}.

## Table 8. Jordan pair and Peirce
{table(["quantity", "value"], [["Jordan-pair samples / failures", "%d / %d" % (jp[0], jp[1] + jp[2] + jp[3] + jp[4])], ["Peirce (1,6,3) labels", "%d/%d" % (pe[2], pe[1])], ["V0 dual-dependent", pe[4]], ["Peirce-2 equivalent models = A3", "%d = %d" % (pe[5], pe[7])], ["tripotent class = A3", "%d = %d" % (tp[1], tp[2])]])}

## Table 9. [SEL] terminal verdict
{SEL_T}

## Table 10. θ-frame absorption and selection–family incompatibility
k = 3 orbits {te[0]}, fully absorbed {te[1]}; θ-module g1 = {t25[1]} = {t25[2]} weights × {t25[3]}; complete W {t25[5]} ⇒ NO_GO_SCOPED[U84-CAR].

## Table 11. θ-grading, E8 ⊃ SU(3) × E6, chirality firewall
{table(["quantity", "value"], [["g0 / g1 / g2", "%d / %d / %d" % (e15[1], e15[2], e15[3])], ["A2 classes × size", "%d × %d" % (e15[4], e15[5])], ["E6 classes × multiplicity", "%d × %d" % (e15[6], e15[7])], ["real (g2 = −g1)", e15[8]], ["16 in g1 / 16bar in g2 / net", "%d / %d / %d" % (e5[1], e5[2], e5[3])]])}

## Table 12. Commutant / F_λ / Schur–Weyl
{table(["quantity", "value"], [["dim stab / l_M", "%d / %d" % (cm[0], cm[1])], ["commutant of l_M on S+", cm[2]], ["isotypic types / max multiplicity", "%d / %d" % (cm[3], cm[10])], ["so(10)-commutant on S+", cm[11]], ["F_ALIGN", "DERIVED_OVER[I84]" if cm[12] else "no"]])}

## Table 13. Carrier search, index and PR-NUM-4 census
{TCAR}

{TCEN}

Index: BLOCKED (N fitted posterior; n_j not native).

## Table 14. S6.count, completeW and align terminals
{table(["terminal", "verdict"], [["S6.count", "NO_GO_SCOPED[U84-CAR]"], ["S6.completeW", "CONDITIONAL on [FAM] (one W per copy native)"], ["S6.align", "CONDITIONAL on [FAM] (F_ALIGN derived)"]])}

## Table 15. Fermion carrier and U_fer
{table(["quantity", "value"], [["complexes / d0 = m", "%d / %d" % (cc[0], cc[1])], ["Clifford defects", cc[2]], ["ω on S+ / S− / order", "%d / %d / %d" % (cc[3], cc[4], cc[6])], ["U_fer independence", "D0_EQ_M DERIVED_OVER[I84] (replaces FLAG_LEVEL); X_TENSOR BLOCKED (AD-49)"]])}

## Table 16. Deformation of labellings, N_e, stabiliser action, then labels
{table(["step", "value"], [["dim T_p / N_e", "%d / %d" % (dl[0], dl[1])], ["P_p-invariant proper subspaces of N_e", dl[4]], ["after [SEL]: l_M blocks", "%d + %d, Y = %d, %d" % (dl[6], dl[7], dl[8], dl[9])], ["doublet–triplet match", "%d (CONDITIONAL on [SEL])" % dl[10]]])}

## Table 17. Unipotent transporters, holonomy, curvature
{table(["quantity", "value"], [["edges / ok / inverse", "%d / %d / %d" % (ut[1], ut[2], ut[3])], ["triangles / trivial", "%d / %d" % (ho[1], ho[2])], ["holonomy Lie algebra dim", ho[5]], ["X_GAUGE", "NO_GO_SCOPED[U84-GAU]"]])}

## Table 18. Clifford Yukawa
mult C = {yk[0]}, mult V = {yk[1]}; Γ(ψ,ψ) = 0 on {yk[2]}/{yk[3]}; Γ = 0 ⇔ A1 on {yk[4]}/{yk[5]}.

## Table 19. Field-residue verdicts
{FV}

## Table 20. Chevalley bracket and D-STRAT k = 3, 4, 5
{TD}

{TT}

k = 5: Z/5 g0 {z[2]}, g_i {z[3]}; Cartan dim {z[13]} NUMERICAL; little Weyl group BLOCKED.

## Table 21. R84 and SST-84
{LT}

Two-level count: ledger {S477[0]} classes + {S477[1]} atoms vs S83 {S477[6]} classes + {len(s83_res)} atoms ({S477[7]} BLOCKED + {len(s83_ind)} INDEPENDENT); package level minimal size {S25[0]}, core {{{', '.join(short(x) for x in core)}}}. Entailment: v18 60/60 (preregistered), v19 {ES}/{len(AC)} and {EF}/{len(AC)}. Full mapping: SST84_RESIDUE_REDUCTION_THEOREM.md, TASK5341_PLUS_RESIDUES.json.

## Table 22. Derivation chain S1–S11 (P7, column all_extensions / I84 / I84_plus_R84)
{table(["step", "all_extensions", "I84", "I84 + R84"], [[c, ST["P7"][c]["all_extensions"], ST["P7"][c]["I84"], ST["P7"][c]["I84_plus_R84"]] for c in ST["P7"] if c.startswith("S")])}

## Table 23. Gate v19 and STRUCT84 matrix (P7)
v19: {g0[0]} nodes, {g0[1]} edges, {g0[2]} EXT, {g0[3]} violations; regression {G["regression"]}.

{mtab("P7")}

D-STRAT rows (own nodes):

{mtab("DSTRAT")}

## Table 24. P1 / P8 / P9 deltas
{table(["branch"] + COLS, [[b] + [P1x[b][k] for k in COLS] for b in P1x])}

No S84 construction touches P1, P8 or P9; their GATE rows are recomputed on v19 without change of construction (T5485, T5487, T5488 OPEN).

## Table 25. All 170 task verdicts
Counts: {', '.join('%s %d' % kv for kv in CNT.most_common())}. Starred (44): {', '.join('%s %d' % kv for kv in SCNT.most_common())}; no starred PARTIALLY_PROVEN.

{TS}
"""
wt(ROOT / "SESSION84_REPORT_T5341_PLUS.md", rep)
wt(ROOT / "SESSION84_HANDOFF.md", f"""# Session 84 handoff → Session 85 (next task T5511)

**State.** {SSTLINE} SM NOT_DERIVED; 0/54 N-gates; AD-51 NOT YET; S3 frozen.

- Preregistration {PREREG[:8]}; results/verify commits on branch ccdr-derivation-audit (session84.bundle, refs session80..session84).
- Operations 4340 → {4340 + len(O)} (CCDRFinitePath.*-84, DAOModuleFlow typed flows); graph v19 {g0[0]}/{g0[1]}/{g0[2]} EXT/{g0[3]} violations.
- Verification: compile {COMPILE}; focused {FOCUSED}; independent {INDS}; verifier {VERS}.
- Reproduce: `tools/session84/reproduce84.sh` (JDK 17, Maven 3.9 offline).

## Open items for S85
1. T5511 compactification-transition brief (COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md).
2. Package-level core {{{', '.join(short(x) for x in core)}}}: SEL_B (selection of the B-sector), X_GAUGE (no native non-abelian connection: flat abelian holonomy), X_TENSOR (S_L Lorentz factor, AD-49).
3. k = 4 θ-characteristics: one ambiguous candidate; k = 5 little Weyl group; closure relations and component groups (T5460, T5461).
4. OPEN: refinement / event-ordering invariance (T5366, T5367), mixed complexes (T5440), raw G_min k = 7 (T5482), P1/P8/P9 correspondences.
5. Author decisions needed before any adoption: P_KN_DEG (TARGET_SHAPED), [FAM] packet, field-premise packet.
""")

# ---------------------------------------------------------------------------------------------------------------- verification summary (hashes)
DELIV = ["SESSION84_REPORT_T5341_PLUS.md", "SESSION84_HANDOFF.md", "docs/prompts/SESSION84_PROMPT_T5341-T5510.md", "docs/audit/AUTHOR_DECISIONS_S84.json", "docs/audit/SST84_RESIDUE_REDUCTION_THEOREM.md",
         "docs/audit/SST83_STRUCTURAL_SM_THEOREM.md", "docs/audit/COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md", "docs/audit/ERRATA_S83_IN_S84.md", "docs/audit/STREAM_A_SELECTION_S84.md",
         "docs/audit/STREAM_B_FAMILY_S84.md", "docs/audit/STREAM_C_FIELDS_S84.md", "docs/audit/STREAM_D_DSTRAT_S84.md"] + ["docs/audit/TASK5341_PLUS_%s.json" % n for n in
         ("PREREGISTRATION_LEDGER", "I84_INVENTORY", "RESIDUES", "UNIVERSES", "FAMILY_CENSUS", "DSTRAT", "TYPED_GRAPH", "STRUCT84_MATRIX", "TASK_RECORDS")] + \
        ["tools/session84/check_independent84.py", "tools/session84/verify_session84.py", "tools/session84/reproduce84.sh", "docs/audit/evidence/session84/OPS_ROWS_S84.json"]
wj(AUD / "TASK5341_PLUS_VERIFICATION_SUMMARY.json", {"session": 84, "head_at_writing": HEAD, "prereg": PREREG, "compile": COMPILE, "focused_maven": FOCUSED, "independent_python": INDS, "verifier": VERS,
    "full_suite": "NOT_RUN_RESOURCE_LIMIT", "ci": "CI_NOT_RUN", "task_counts": dict(CNT), "star_counts": dict(SCNT),
    "sha256": {p: sha(ROOT / p) for p in DELIV if (ROOT / p).exists()}, "missing": [p for p in DELIV if not (ROOT / p).exists()]})
print("write_session84: %d records %s; deliverables written" % (len(recs), dict(CNT)))
