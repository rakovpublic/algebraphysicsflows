#!/usr/bin/env python3
"""Session 83 document writer (T5199, T5233, T5254, T5279, T5300, T5321, T5325, T5335, T5337, T5339). Reads only machine outputs: the Java typed graph v18
(docs/audit/TASK5171_PLUS_TYPED_GRAPH.json, Session83StructGate), the rows of the registered CCDRFinitePath.*-83 operations (OPS_ROWS_S83.json, Session83Export),
the independent Python record (check_independent83.json), the verifier record, the official run metas and records83.py. Writes the report, handoff, the seven
Session 83 audit documents and the Session 83 JSON files. Computes no mathematics. Idempotent: rerun after the official runs."""
import hashlib, json, re, subprocess, sys, zipfile
from collections import Counter
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent)); import records83  # noqa: E402

ROOT = Path(__file__).resolve().parents[2]; AUD = ROOT / "docs/audit"; EV = AUD / "evidence/session83"; DATE = "2026-12-17"
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
BASE = git("rev-parse", "ea571a9d"); S82TIP = git("rev-parse", "57d5a306"); PREREG = "11774ac34bf45e78fecab8519358aca9789c2345"
CI = "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
def dump(p, obj): p.parent.mkdir(parents=True, exist_ok=True); p.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
def write(p, lines): p.parent.mkdir(parents=True, exist_ok=True); p.write_text("\n".join(l.rstrip() for l in "\n".join(lines).split("\n")).rstrip() + "\n", encoding="utf-8")
def jl(p): q = ROOT / p; return json.loads(q.read_text(encoding="utf-8")) if q.exists() else None
def meta(name):
    f = EV / name; out = {}
    if f.exists():
        for l in f.read_text().split("\n"):
            if ": " in l: k, v = l.split(": ", 1); out[k.strip()] = v.strip()
    return out
def I(x):
    try: return int(x)
    except ValueError: return x
def tbl(h, rows): return ["| " + " | ".join(h) + " |", "|" + "---|" * len(h)] + ["| " + " | ".join(str(c) for c in r) + " |" for r in rows]
def short(e): return e[2:] if e.startswith("X.") else e

G = jl("docs/audit/TASK5171_PLUS_TYPED_GRAPH.json"); nodes = {n["id"]: n for n in G["nodes"]}; ST = G["struct_table"]; LG = G["ledger"]; COLS = G["columns"]
O = jl("docs/audit/evidence/session83/OPS_ROWS_S83.json")["ops"]
def rows(op, m, task): return [[I(x) for x in r[1:]] for r in O[op][str(m)]["rows"] if r[0] == str(task)]
def allrows(op, m): return [[I(x) for x in r] for r in O[op][str(m)]["rows"]]
cm, fm = meta("compile_official.meta"), meta("focused_maven.meta")
compile_txt = ("clean offline, exit %s, %s s" % (cm["exit"], cm.get("elapsed_s", "-"))) if cm.get("exit") else "NOT_RUN (filled after the official compile)"
_fr = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)", fm.get("result", ""))
focused = ("PASS %d/%s (failures %s, errors %s, skipped %s), exit 0, %s s" % (int(_fr.group(1)) - int(_fr.group(2)) - int(_fr.group(3)), _fr.group(1), _fr.group(2), _fr.group(3), _fr.group(4), fm.get("elapsed_s"))) \
    if fm.get("exit") == "0" and _fr else ("exit %s (%s)" % (fm["exit"], fm.get("result", "-")) if fm.get("exit") else "NOT_RUN (filled after the official focused run)")
INDJ = jl("docs/audit/evidence/session83/check_independent83.json")
ind = ("PASS %d/%d (%s s)" % (INDJ["passed"], INDJ["total"], INDJ["elapsed_s"]) if INDJ["passed"] == INDJ["total"] else "FAIL %d/%d" % (INDJ["passed"], INDJ["total"])) if INDJ else "NOT_RUN"
VER = jl("docs/audit/evidence/session83/verify_session83.json")
verify = ("PASS %d/%d (mutations %s)" % (VER["passed"], VER["total"], VER.get("mutations", "-")) if VER["passed"] == VER["total"] else "FAIL %d/%d" % (VER["passed"], VER["total"])) if VER else "run on the result commit (evidence/session83/verify_session83.json, reported in the handoff)"
recs = records83.records({"@COMPILE@": compile_txt, "@FOCUSED@": focused, "@IND@": ind, "@VERIFY@": verify}); SC = Counter(r["verdict"] for r in recs)
cat = [l.split("\t")[0] for l in (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text().split("\n")[1:] if l.strip() and not l.startswith("#")]
NOPS = len(cat); NEW_OPS = ["CCDRFinitePath." + l.split("\t")[0] for l in (ROOT / "tools/session83/ops83.tsv").read_text().split("\n") if l.strip() and not l.startswith("#")]
STATUS = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]

# ------------------------------------------------------------------------------------------------ key numbers
g0 = allrows("typed-graph-83", "0,1")[0]; reg = allrows("typed-graph-83", "2,0")[0]
led0 = allrows("ledger-83", 0)[0]; sst = {r[0]: r[1:] for r in allrows("sst83-certificate-83", 0)}
u0 = rows("universe-u83-finite-83", 0, 5189)[0]; ls = rows("universe-u83-finite-83", 1, 5186)[0]; nf = rows("universe-u83-finite-83", 2, 5190)
g3 = {t: rows("universe-u83-finite-83", 3, t)[0] for t in (5193, 5194, 5196)}; cu = rows("universe-u83-finite-83", 4, 5203)[0]
sm0 = rows("sigma-summand-83", 0, 5187)[0]; sm1 = rows("sigma-summand-83", 1, 5188)[0]; crs = rows("sigma-summand-83", 2, 15200); cr0 = rows("sigma-summand-83", 2, 5200)[0]
ch3 = rows("sigma-summand-83", 3, 5201)[0]; coc = rows("sigma-summand-83", 4, 5202)[0]
fr = rows("fold-reflect-83", 0, 5210)[0]; fp0 = rows("fold-pair-83", 0, 5211)[0]; fp1 = rows("fold-pair-83", 1, 5213)[0]; fp2 = rows("fold-pair-83", 2, 5214)[0]; fp3 = rows("fold-pair-83", 3, 5220)[0]
fs = rows("fold-star-83", 0, 5215)[0]; ds = rows("dictionary-search-83", 0, 15208); chr_ = rows("chr-reading-83", 0, 15209); chs = rows("chr-reading-83", 0, 5209)[0]
gf0 = rows("gfam-grammar-83", 0, 5258)[0]; gf1 = rows("gfam-grammar-83", 1, 15261); gfz = rows("gfam-grammar-83", 2, 5264)[0]; gfi = rows("gfam-grammar-83", 4, 15271)
cen = rows("family-census-83", 0, 15264); cenh = rows("family-census-83", 0, 5264)[0]; car = rows("family-census-83", 1, 15265); cn = rows("family-census-83", 2, 5267)[0]
thc = rows("theta-character-83", 0, 15281); thw = rows("theta-character-83", 1, 15284); thk = rows("theta-characteristic-83", 0, 15282)
NOTE = {0: "dim N (colour 3-plane of an A1 edge)", 1: "dim(L cap L') = 5", 2: "dim(L cap L') = 1", 3: "projective rigidity (PGL2 sharply 3-transitive)", 4: "cascade integer N - 4", 5: "tau-bundle chi(P^1)",
        6: "chi(pure spinor variety)", 7: "chi(Gr(2,5))", 8: "orbit count k = 1", 9: "orbit count k = 2", 10: "orbit count k = 3 (lower bound)", 11: "orbit count k = 4 (lower bound)", 12: "|Omega_5^{Spin-Z4}| (cited)", 13: "order of the volume element"}
CHRN = ["CHR-a single folds", "CHR-b fold sequence, free planes", "CHR-c descent (common annihilator)", "CHR-d cascade history (D_FOLD + H_UNIQUE)", "CHR-e local asynchronous patches", "CHR-f least-occupancy order"]
A3C = {0: "countermodel", 1: "yes", 2: "CONDITIONAL on D_FOLD + H_UNIQUE", 3: "by definition (R1 of A3)"}
VERD = {"DERIVED_FROM_HC": 0, "INDEPENDENT[U83]": 0, "INDEPENDENT[Ufam]": 0, "ELIMINABLE": 0, "BLOCKED_WITH_EXACT_REASON": 0}
for v in LG["verdicts"].values(): VERD[v["verdict"]] += 1
TERM = "SST83_NOT_CLOSED_WITH_EXACT_REASON" if sst[5326][0] == 2 else ("SST83(b)" if sst[5326][0] == 1 else "SST83(a)")
HEAD = git("rev-parse", "HEAD")

def struct_rows(path, cols):
    out = []
    for c in ["S%d" % s for s in range(1, 12)] + ["GATE", "S6_count", "S6_completeW", "S6_align"]:
        rec = ST[path][c]; out.append([c] + [rec[k] for k in cols])
    return out
# ------------------------------------------------------------------------------------------------ JSON outputs
predq = []
def paras(f):
    x = zipfile.ZipFile(ROOT / f).read("word/document.xml").decode("utf-8"); out = []
    for p in x.split("</w:p>"):
        s = re.sub(r"<[^>]+>", "", p).replace("&lt;", "<").replace("&gt;", ">").replace("&amp;", "&").replace("&quot;", '"').replace("&apos;", "'").strip()
        if s: out.append(s)
    return out
SRC = {"CCDR_v7_10_EN.docx": ([9, 18, 26, 27, 67, 116, 120, 133, 134, 135], "1c44b70d", "2026-12-07"), "Synthesis_v3_9_EN.docx": ([653, 655, 657, 726], "30755c7c", "2026-12-02")}
for f, (idx, c0, d0) in SRC.items():
    P = paras(f); blob = git("hash-object", f)
    for i in idx: predq.append({"source": f, "blob": blob, "earliest_commit": c0, "earliest_date": d0, "paragraph_index": i, "text": P[i]})
dump(AUD / "PREDATING_QUOTES_S83.json", {"session": 83, "rule": "verbatim paragraphs (index = non-empty w:p paragraphs of word/document.xml, 0-based, as in dictionary-search-83); no paraphrase", "quotes": predq,
     "dictionary_search": [{"source": ["CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"][r[0]], "paragraphs": r[2], "fold": r[3], "A0": r[4], "both": r[5], "map_verb_candidates": r[6]} for r in ds],
     "verdict": "no predating sentence maps fold addresses (n_k, eps_k) to vectors of A0; the only map-verb co-occurrence (CCDR 9) is the idiom 'folded into the reshape'"})
dump(AUD / "TASK5171_PLUS_PREMISE_LEDGER.json", {"session": 83, "source": "Session83StructGate.ledger (Java)", **LG, "counts": {"lambda_all": led0[0], "sel": led0[1], "fam": led0[2], "lambda_gen": led0[3], "lambda_gen_minus": led0[4]},
     "v18_gate_antichain_members": led0[10], "v17_gate_antichain_members": led0[11], "new_premises_in_v18_antichains": led0[12], "dropped": led0[13],
     "r1_certificates_u83": allrows("ledger-83", 2)})
dump(AUD / "TASK5171_PLUS_UNIVERSES.json", {"session": 83, "U83": {"models": u0[0], "T_nat": u0[1], "A3": u0[2], "Sigma": u0[3], "undecided": u0[4], "families": u0[5]}, "line_span": ls,
     "nf_realisable": [{"k": r[0], "orbits": r[1], "realisable": r[2]} for r in nf], "gamma": {"5193": g3[5193], "5194": g3[5194], "alias_5196": g3[5196]}, "curie": cu,
     "Ufam": {"models": gf0[0], "T_models": gf0[1], "endpoint": gf0[2], "literals": gf0[3], "distinct_literal_extensions": gf0[4], "two_literal_extensions": gf0[5]}})
dump(AUD / "TASK5171_PLUS_FAMILY_CENSUS.json", {"session": 83, "frozen_sha48": cenh[1], "entries": [{"index": r[0], "value": r[1], "canonical": r[2], "native": r[3], "type": r[4], "what": NOTE[r[0]],
     "equals_3": car[r[0]][1], "carrier": car[r[0]][2], "verdict": ["not 3", "NUMERICAL_COINCIDENCE", "CARRIER"][car[r[0]][3]]} for r in cen], "carrier_test_N": {"dim_N": cn[0], "stabiliser_fixed": cn[1], "stabiliser_dim": cn[2]}})
dump(AUD / "TASK5171_PLUS_DSTRAT.json", {"session": 83, "theta": [{"k": r[0], "roots": r[1], "rank": r[2], "g": r[3:9], "character_ok": r[9]} for r in thc], "cosets": [{"k": r[0], "W_over_W0": r[1], "W0": r[2], "W": r[3]} for r in thw],
     "characteristics": [{"k": r[0], "orbits_lower_bound": r[1], "status": {1: "PROVEN (rank theorem)", 2: "PROVEN (Kronecker)", 5: "BLOCKED_WITH_EXACT_REASON"}[r[2]], "W_over_W0": r[3], "labellings": r[4],
     "blocker": "bracket g1 x g-1 -> g0 not built natively" if r[5] else None} for r in thk], "k5": "BLOCKED_WITH_EXACT_REASON: Cartan subspace of the Z/5-graded E8 needs g1 x g1 -> g2",
     "irrelevance_lemma": "line-span theorem: A3 depends only on the k = 1 stratum; D-STRAT k >= 2 off the SM-selection path", "X.CITED_GR_CLASS": "not adopted; retired from the SM path"})
dump(AUD / "TASK5171_PLUS_STRUCT83_MATRIX.json", {"session": 83, "columns": COLS, "rule": "one own-node status per cell (S82 dstrat-column erratum)", "matrix": ST})
dump(AUD / "TASK5171_PLUS_TASK_RECORDS.json", {"session": 83, "counts": dict(SC), "records": recs})

# ------------------------------------------------------------------------------------------------ audit documents
SSTSTMT = ("**%s.** Form (a) fails: A3 has no native derivation (D_FOLD is absent from the predating texts; dictionary-search-83). Form (b) fails containment necessity on the v18 gate: "
           "of %d sufficient packages, %d contain a [SEL] member (the other %d reach selection through D_FOLD + H_UNIQUE) and %d contain a [FAM] member (the other %d use EXT_SEDS3 or the flux packages); "
           "entailment necessity holds for both (%d/%d). **Strongest proved conditional theorem:** HC + T_pre + Λ_gen⁻ + [SEL] + [FAM] ⊢ S1 ∧ … ∧ S11 (P7.STRUCT83.GATE CONDITIONAL), where Λ_gen⁻ = Λ_gen minus "
           "{D_FOLD, H_UNIQUE, EXT_SEDS3, INT_FLUX_SELECT, INT_T2FLUX, SCALAR_U1_FLUX}; relative to Λ_gen⁻ both classes are necessary (gate BLOCKED with [SEL] alone, with [FAM] alone, and with neither), "
           "independent ([SEL] on U83, [FAM] on Ufam) and irreducible ([SEL] in G_min^R1 on U83, non-vacuous; [FAM] in G_fam on Ufam, non-vacuous but tautological on T). Failed-certificate bits %d. SM NOT_DERIVED; 0/54 N-gates."
           % (TERM, sst[5322][0], sst[5322][1], sst[5322][0] - sst[5322][1], sst[5323][1], sst[5323][0] - sst[5323][1], sst[5322][2], sst[5322][0], sst[5326][1]))
write(AUD / "SST83_STRUCTURAL_SM_THEOREM.md", ["# SST-83 — structural SM theorem: terminal verdict (T5301–T5325)", "", SSTSTMT, "",
    "## Certificates (sst83-certificate-83)", ""] + tbl(["Certificate", "[SEL]", "[FAM]"], [
    ["R1 class", ", ".join(short(x) for x in LG["sel"]), ", ".join(short(x) for x in LG["fam"])],
    ["Independence", "INDEPENDENT[U83]: 13 T_nat models with A3, 71 without", "INDEPENDENT[Ufam]: T-models with and without m = 3"],
    ["Containment necessity", "%d / %d packages — FAILS" % (sst[5322][1], sst[5322][0]), "%d / %d packages — FAILS" % (sst[5323][1], sst[5323][0])],
    ["Entailment necessity", "%d / %d" % (sst[5322][2], sst[5322][0]), "%d / %d" % (sst[5323][2], sst[5323][0])],
    ["Necessity relative to Λ_gen⁻", "gate BLOCKED without [SEL]", "gate BLOCKED without [FAM]"],
    ["Irreducibility", "G_min^R1 on U83: every R1 class meeting A3 contains a non-Σ model (E ≤ 2^16 < 2^84). Note: A3 itself is not R1-definable", "G_fam on Ufam: 15 weaker candidates, 0 sufficient (tautological on T)"]]) + [
    "", "## Derivation chain (gate column Λ_gen⁻ + [SEL] + [FAM])", ""] + tbl(["Component", "Status", "Λ_gen⁻ only", "+[SEL] only", "+[FAM] only"],
    [[c, ST["P7"][c]["lambda_gen_minus_sel_fam"], ST["P7"][c]["lambda_gen_minus"], ST["P7"][c]["lambda_gen_minus_sel"], ST["P7"][c]["lambda_gen_minus_fam"]] for c in ["S%d" % s for s in range(1, 12)] + ["GATE"]]) + [
    "", "## What SST-83 does not say (T5323)", "", "- It is not a native SM derivation: [SEL], [FAM] and 12 Λ_gen members are not derived from HC.", "- It does not adopt D_FOLD, H_UNIQUE or any Session 83 premise (AD-45 NOT YET).",
    "- It does not move any physical N-gate (0/54) and does not import P7 statuses to P1/P8/P9.", "- dim N = 3 is a numerical coincidence, not a family carrier.", "- D-STRAT completeness for k = 3, 4, 5 is not claimed."])
write(AUD / "CASCADE_HISTORY_ROUTE_S83.md", ["# Cascade-history selection route (Block C, T5206–T5235)", "",
    "**Terminal (T5235): CONDITIONAL_A3 on D_FOLD + H_UNIQUE; no native A3; dictionary NO_GO_SCOPED; unique history NO_GO_SCOPED under locality.**", "",
    "## Fold geometry (native, exact over Q(i))", "",
    "- Single fold: M(n)p is pure of the opposite chirality with annihilator r_n L; dim(L ∩ r_n L) = 4 — never an A1 edge (%d/%d)." % (fr[0], fr[1]),
    "- Two folds: N(m)M(n)p = g(m,n)p + ½Ψ(m,n); dim(L ∩ r_m r_n L) = 3 iff Π ∩ L = 0, Π = span(m, n), and then N = L ∩ Π^⊥ (%d/%d configurations D0–D4)." % (fp0[0], fp0[1]),
    "- Fold-plane star: %d pairs in one plane: all A1, one N, labels on one line (A3), %d distinct labels. Different planes: different N (%d distinct planes in the many-to-one test)." % (fp1[0], fp1[5], fp2[2]),
    "- Π ↦ [m̄ ∧ n̄] is many-to-one and Session81Fold.realise is endpoint-adaptive (λ = 1, 2, 3 give different planes): no canonical fold plane of an edge.",
    "- One-fold star: rank %d incl. p, span mod p of dim %d: not A3, not Σ." % (fs[1], fs[2]),
    "- Patching: two patches with different fold planes at one vertex: union not A3 (dim N1 ∩ N2 = %d)." % fp3[3], "", "## Readings CHR-a..f", ""] +
    tbl(["Reading", "Compatible with A1 edges", "A3", "Needs D_FOLD", "Needs H_UNIQUE", "Text supplies content (G6)"], [[CHRN[r[0]], r[1], A3C.get(r[2], r[2]), r[3], r[4], r[5]] for r in chr_]) + [
    "", "## Dictionary search (predating texts)", ""] + tbl(["Source", "Paragraphs", "fold", "A0", "both", "map-verb candidates"], [[["CCDR v7.10", "Synthesis v3.9"][r[0]], r[2], r[3], r[4], r[5], r[6]] for r in ds]) + [
    "", "The only map-verb co-occurrence (CCDR paragraph 9) is the idiom 'folded into the reshape'. CCDR 134 (4+1D Clifford non-chirality) mentions Clifford and folds but states no map. Quotes: PREDATING_QUOTES_S83.json.", "",
    "## Premises", "", "- **X.D_FOLD.P7** (TARGET_SHAPED, G = 110100): a canonical equivariant map from fold addresses to non-isotropic vectors of A0.", "- **X.H_UNIQUE.P7** (TARGET_SHAPED, G = 110100): one cascade history (one fold plane) per locality.",
    "- Jointly sufficient for A3 (fold-plane + line-span theorems), separately not (mutation tests). Adoption NONE (AD-45 NOT YET).", "",
    "## AD-45 decision packet (T5233)", "", "- YES to both: selection becomes CONDITIONAL on two adopted TARGET_SHAPED premises; G6 still fails (no predating source); [SEL] containment necessity unchanged.",
    "- NO: the chr route is removed; [SEL] containment necessity would then hold (52 → 52 of 52 packages) if EXT_SEDS3 / flux remain for [FAM] only.", "- NOT YET (current): both premises remain EXT, adoption NONE."])
write(AUD / "LINE_SPAN_AND_SUMMANDS_S83.md", ["# Line-span theorem, Σ summands and τ ladder (Block B, T5186–T5205)", "",
    "**Line-span theorem.** For an A1 star at p with labels y_i = s_i p + Ψ(u_i), N_{p,y} depends only on [u_i]; A3 holds iff span{u_i} mod p is one decomposable line iff rank{p, y_i} = 2. "
    "U83: %d T_nat models, %d/%d/%d agreements, %d violations." % (ls[0], ls[1], ls[2], ls[3], ls[4]), "",
    "**Σ summands.** Levi l_M of the stabiliser of p: summands %s; End dimension %d; proper sums k = 1, 3, 4, 6, 7, 9 all realised (%d/%d); parabolic-invariant only k = 1, 7 (%d)." % ("1 + 6 + 3", sm0[0], sm0[3], sm0[4], sm0[2] - sm0[3]) if False else
    "**Σ summands.** Levi l_M of the stabiliser of p splits A0 mod p into centre eigenspaces 1 + 6 + 3 (dim End_l = 3); the six proper sums k = 1, 3, 4, 6, 7, 9 are realised by weight-decomposable A1 stars; S81 aligned Σ spans re-read (%d/%d)." % (sm1[0], sm1[1]), "",
    "**τ ladder (erratum R2).** Edge pairing canonical; transport defined iff consecutive annihilators coincide; loop transport on a label line = cross-ratio (%d/%d quadruples incl. ∞; harmonic −1 is the S82 value); "
    "two-step chart scalar (t_u − t_v)/(t_w − t_v) (%d/%d); centred cocycle a coboundary (%d defects). Independent Fock-model check: Python C4." % (cr0[0], cr0[1], ch3[0], ch3[1], coc[1]), "",
    "## U83", ""] + tbl(["Models", "T_nat", "A3", "Σ", "Undecided", "Families"], [u0[:6]]) + ["", "NF families (parametrised): " + ", ".join("k = %d: %d/%d realisable" % (r[0], r[2], r[1]) for r in nf), "",
    "## G_min and R1", "", "5193 = %s; 5194 = %s; alias audit 5196 = %s (NEQ3 = TCOMP = (N_e = N_f) on every ordered pair)." % (g3[5193][:13], g3[5194][:6], g3[5196][:5]),
    "A3: raw-definable, not R1-definable; [SEL] irreducible in G_min^R1 (non-vacuous: ≤ 2^16 extensions vs 2^84). Raw G_min: the k = 7 summand star forms a raw class inside Σ outside A3 — OPEN.", "",
    "Curie on U83: %d T_nat, %d with invariant N_i, %d A3, %d agreements (CURIE ≡ A3 modulo R1)." % tuple(cu[:4])])
write(AUD / "PREMISE_LEDGER_S83.md", ["# Premise ledger Λ_all (Block D, T5236–T5255)", "",
    "|Λ_all| = %d = |[SEL]| %d + |[FAM]| %d + |Λ_gen| %d (disjoint). v18 gate antichain: %d members (v17: %d); new premises in v18 antichains: %d; dropped: %d." % tuple(led0[:4] + led0[10:14]), "",
    "**Erratum E83-4.** In v15–v17 the S8–S11 consumers (P7.L4.s9_alg79, P7.L1.s10_alg79, P7.L4.s11_alg79, P7.L6.yukawa79) depended on the stale P7.L4.selection_chain79, so the Session 80–82 routes "
    "(DESCENT/CLIFFOLD, TAU_TRANSPORT, CURIE) never reached the gate; the S82 statement 'new S82 routes are never minimal' was an artifact. v18 adds Session 83 lifts (*_s83) consuming selection_chain83; old nodes unchanged.", "",
    "## [SEL] and [FAM]", "", "- [SEL] = %s — R1-certified against A3 on the 84 T_nat models of U83 (TCOMP 84/84, X14 line orbit 84/84, CURIE 84/84, DESCENT/TAU definitional, SP_2 rank 84/84)." % ", ".join(short(x) for x in LG["sel"]),
    "- [FAM] = %s — R1-certified on the T-models of Ufam." % ", ".join(short(x) for x in LG["fam"]), "", "## Λ_gen verdicts", ""] +
    tbl(["Premise", "Class", "Verdict", "In Λ_gen⁻", "Served", "Evidence / exact reason"], [[short(e), v["class"], v["verdict"], "yes" if e in LG["lambda_gen_minus"] else "no", nodes[e]["struct"] if e in nodes else "-", v["reason"]] for e, v in LG["verdicts"].items()]) + [
    "", "Counts: " + ", ".join("%s %d" % kv for kv in VERD.items()) + ".", "", "## Primacy (T5246)", ""] +
    tbl(["Premise", "Class", "G1–G6", "Primacy"], [[short(e), G["premise_classes"][e]["class"], G["premise_classes"][e]["features_G1_G6"], G["premise_classes"][e]["primacy"][:140]] for e in LG["lambda_all"]]) + [
    "", "Adoption: no Session 83 premise adopted; AD-45 NOT YET."])
write(AUD / "FAMILY_ENDGAME_S83.md", ["# Family endgame (Block E, T5256–T5280)", "",
    "Ufam: %d models, %d T-models, %d endpoint model; G_fam: %d literal instances, %d distinct extensions, %d two-literal extensions (non-vacuous)." % tuple(gf0[:6]), "",
    "- MULT_F_3 INDEPENDENT[Ufam]; T ∧ MULT_F_3 = T ∧ endpoint; 15 weaker candidates, none sufficient (counterexample m: %s)." % [r[3] for r in gf1],
    "- Irreducibility is exact and non-vacuous but tautological on T (the endpoint restricted to T is m = 3) — recorded, not hidden.",
    "- Spin-Z4: %d box solutions of ν16 = 0, all with d0_total ≡ m (mod 16); every m admissible (%d of 20). D0_EQ_M and m̄ = 0 entail ν16 = 0, so SPINZ4 is ELIMINABLE relative to Λ_gen. d0_total is the total neutral count (d0_total = m + 16n)." % (gfz[0], gfz[3]), "",
    "## Census (frozen before comparison, sha48 %d)" % cenh[1], ""] + tbl(["#", "Quantity", "Value", "Canonical", "Native", "= 3", "Carrier", "Verdict"],
    [[r[0], NOTE[r[0]], r[1], r[2], r[3], car[r[0]][1], car[r[0]][2], ["not 3", "NUMERICAL_COINCIDENCE", "CARRIER"][car[r[0]][3]]] for r in cen]) + [
    "", "Carrier test for N: dim %d, stabiliser-fixed vectors %d (stabiliser algebra dim %d): N is a colour module, not a multiplicity space." % tuple(cn[:3]), "",
    "## Terminals", "", "- S6.count: CONDITIONAL on [FAM]; no native carrier for 3.", "- S6.completeW: CONDITIONAL (X_TENSOR, D0_EQ_M, [FAM]).", "- S6.align: CONDITIONAL (F_ALIGN, [FAM]).", "- [FAM] decision packet: adoption NOT YET."])
write(AUD / "DSTRAT_CHARACTERISTICS_S83.md", ["# D-STRAT by characteristics (Block F, T5281–T5300)", ""] +
    tbl(["k", "Roots", "Rank", "g0..g5", "Character", "|W/W0|", "Orbits (≥)", "Completeness", "Blocker"], [[r[0], r[1], r[2], tuple(r[3:9]), "OK" if r[9] else "FAIL", thw[i][1], thk[i][1],
    {1: "PROVEN", 2: "PROVEN (Kronecker)", 5: "BLOCKED"}[thk[i][2]], "bracket g1×g−1→g0" if thk[i][5] else "-"] for i, r in enumerate(thc)]) + [
    "", "- k = 5 (E8, Z/5): BLOCKED_WITH_EXACT_REASON — the Cartan subspace needs g1 × g1 → g2, not built natively.", "- **Irrelevance lemma:** by the line-span theorem A3 depends only on the k = 1 stratum of the star span, so D-STRAT k ≥ 2 is off the SM-selection path.",
    "- X.CITED_GR_CLASS: not adopted; retired from the SM path."])
write(AUD / "ERRATA_S82_IN_S83.md", ["# Errata to Session 82 issued in Session 83", ""] + tbl(["Id", "Old result", "New result", "Affected"], [
    ["R2", "τ loop holonomy on a line star = −1", "loop transport = cross-ratio of the four labels; −1 is the harmonic case", "SHARED.tau_ladder83 (new); S82 node text historical"],
    ["R3", "STRUCT82 table column 'dstrat' showed P7.DSTRAT82 in every row (GATE row 'DERIVED')", "v18 matrix: one own-node status per cell; D-STRAT in its own rows", "TASK5171_PLUS_STRUCT83_MATRIX.json"],
    ["R4", "G_min census treated NEQ3 and TCOMP as distinct atoms", "NEQ3 = TCOMP = (N_e = N_f) on all 1842 pairs; R1 grammar drops them", "SHARED.gmin_r1_83"],
    ["R5", "S82 weaker-selector test", "could not succeed by construction (alias); replaced by the R1 forced-class criterion", "SHARED.gmin_r1_83"],
    ["E83-4", "S82: 'TAU_TRANSPORT / CURIE never minimal'", "artifact of S8–S11 consuming selection_chain79; with lifted consumers the routes are minimal (60 antichain members)", "P7.*_s83 lifts, P7.STRUCT83.*"],
    ["Hygiene", "prompt: public .gitignore identical", "it differs (duplicate pax line removed)", ".gitignore"]]))

# ------------------------------------------------------------------------------------------------ report + handoff
VERLINE = "compile %s; focused Maven %s; independent Python %s; verify_session83 %s; full suite NOT_RUN_RESOURCE_LIMIT; %s" % (compile_txt, focused, ind, verify, CI)
dump(AUD / "TASK5171_PLUS_VERIFICATION_SUMMARY.json", {"session": 83, "compile": cm, "focused_maven": fm, "independent": {k: INDJ[k] for k in ("passed", "total", "elapsed_s")} if INDJ else None,
     "verifier": {k: VER[k] for k in ("passed", "total")} if VER else None, "full_suite": "NOT_RUN_RESOURCE_LIMIT", "ci": "CI_NOT_RUN", "ops_total": NOPS, "new_ops": NEW_OPS,
     "graph": {"nodes": g0[0], "edges": g0[1], "ext": g0[2], "violations": g0[3]}, "regression": reg,
     "evidence_sha256": {str(p.relative_to(ROOT)): hashlib.sha256(p.read_bytes()).hexdigest() for p in sorted(list(EV.glob("*.json")) + list(EV.glob("*.meta")) + list(AUD.glob("TASK5171_PLUS_*.json"))) if p.name != "TASK5171_PLUS_VERIFICATION_SUMMARY.json"}})
R = ["# Session 83 report — T5171–T5340 (structural mode, SST-83)", "", "Date %s. Input `%s` (origin/ccdr-derivation-audit) + Session 82 tip `%s`; preregistration `%s`. Status vocabulary per prompt §0.3." % (DATE, BASE[:8], S82TIP[:8], PREREG[:8]), "",
     "**Top line:** %s SM NOT_DERIVED; 0/54 N-gates; AD-45 NOT YET; S3 frozen." % TERM, "",
     "## 1. Input state and history", "", "- Branch s83work = merge of %s and %s (86 differing paths reconciled); bundle refs session80 49e9db4e, session81 05d0594e, session82 57d5a306." % (BASE[:8], S82TIP[:8]),
     "- Preregistration %s precedes every result commit (verified by check_independent83 C8)." % PREREG[:8], "",
     "## 2. AD-40..AD-45", "", "AD-40 SST-83 YES; AD-41 cascade route YES (strict); AD-42 D-STRAT by Vinberg YES; AD-43 G_fam YES; AD-44 U83 YES; AD-45 adoption NOT YET (docs/audit/AUTHOR_DECISIONS_S83.json).", "",
     "## 3. Errata", "", "See ERRATA_S82_IN_S83.md (R2 τ cross-ratio, R3 one-status-per-cell, R4 semantic alias, R5 impossible weaker test, E83-4 stale selection consumers, hygiene).", "",
     "## 4–5. Line-span theorem, Σ summands, τ ladder", "", "See LINE_SPAN_AND_SUMMANDS_S83.md. Line-span: %d/%d T_nat models, 0 violations. τ: loop = cross-ratio (%d/%d), harmonic −1." % (ls[0], ls[1], cr0[0], cr0[1]), "",
     "## 6–8. U83, G_min, A3 independence and irreducibility", "", "U83 %d models (%d T_nat, %d A3, %d Σ, 0 undecided). Γ: %d raw / %d R1 classes. A3 INDEPENDENT[U83]; IRREDUCIBLE[G_min^R1, U83] (non-vacuous); raw G_min OPEN (k = 7 summand class)." % (u0[0], u0[1], u0[2], u0[3], g3[5193][1], g3[5193][2]), "",
     "## 9–12. Predating quotes, readings, dictionary, selection verdict", "", "PREDATING_QUOTES_S83.json; CASCADE_HISTORY_ROUTE_S83.md. **Selection terminal (T5235): CONDITIONAL_A3 on D_FOLD + H_UNIQUE; dictionary NO_GO_SCOPED; unique history NO_GO_SCOPED under locality (patching countermodel).**", "",
     "## 13–14. Premise ledger and R1 classes", "", "PREMISE_LEDGER_S83.md, TASK5171_PLUS_PREMISE_LEDGER.json. Λ_all %d = [SEL] %d + [FAM] %d + Λ_gen %d; verdicts %s." % (led0[0], led0[1], led0[2], led0[3], ", ".join("%s %d" % kv for kv in VERD.items())), "",
     "## 15–17. Families", "", "FAMILY_ENDGAME_S83.md. G_fam on Ufam (%d models): [FAM] independent and irreducible (tautological on T). Census frozen (sha48 %d): two entries equal 3, 0 carriers — dim N = 3 NUMERICAL_COINCIDENCE. S6.count / completeW / align CONDITIONAL, separately." % (gf0[0], cenh[1]), "",
     "## 18–19. D-STRAT", "", "DSTRAT_CHARACTERISTICS_S83.md. Modules identified (40/72/126/240 roots); |W/W0| 16/216/4032/241920; k = 3, 4 completeness and k = 5 BLOCKED_WITH_EXACT_REASON (no native bracket); irrelevance lemma holds.", "",
     "## 20–22. SST-83, certificates, derivation chain", "", SSTSTMT, "", "Details: SST83_STRUCTURAL_SM_THEOREM.md.", "",
     "## 23. Gate v18 and STRUCT83 matrix (P7)", "", "v18: %d nodes, %d edges, %d EXT, %d violations; regression %s (pre-83 status changes, STRUCT83 vs STRUCT82, antichain failures, non-minimal, unclassified, permuted differences, edges equal, N-gate leaks)." % (g0[0], g0[1], g0[2], g0[3], reg), ""] + \
    tbl(["Comp."] + COLS, struct_rows("P7", COLS)) + ["", "D-STRAT rows (own nodes): " + "; ".join("%s: all %s, Λ_gen⁻+[SEL]+[FAM] %s" % (k, v["all_extensions"], v["lambda_gen_minus_sel_fam"]) for k, v in ST["DSTRAT"].items()), "",
     "## 24. P1 / P8 / P9", "", "STRUCT83 = STRUCT82 componentwise (no proved map; nothing imported from P7). Author/all/none statuses: " + "; ".join("%s GATE all-ext %s" % (p, ST[p]["GATE"]["all_extensions"]) for p in ("P1", "P8", "P9")), "",
     "## 25. Task verdicts (170)", "", "Counts: " + ", ".join("%s %d" % kv for kv in SC.most_common()) + ". Starred tasks never PARTIALLY_PROVEN.", ""] + \
    tbl(["Task", "★", "Title", "Verdict", "Evidence"], [[r["task"], "★" if r["star"] else "", r["title"].replace("|", "/"), r["verdict"], r["evidence"].replace("|", "/")] for r in recs]) + [
     "", "## 26. Verification telemetry", "", VERLINE + ".", "Registered operations: %d (16 new *-83)." % NOPS, "",
     "## 27. Limitations and next tasks (from T5341)", "",
     "1. T5341 — build the bracket g1 × g−1 → g0 natively (structure constants from the root data) and run the characteristic test for k = 3, 4; then the k = 5 Cartan subspace.",
     "2. T5342 — decide the R1 status of EXT_SEDS3 / INT_FLUX_SELECT packages against MULT_F_3 on an extended family universe that represents flux / degree data (needed for [FAM] containment necessity).",
     "3. T5343 — author ruling on D_FOLD / H_UNIQUE (AD-45); with NO, recompute [SEL] containment necessity.",
     "4. T5344 — decide the raw G_min class of the k = 7 summand star (bounded sentence isolating it, or a proof that none exists).",
     "5. T5345 — native family carrier search beyond the frozen census (no carrier for 3 so far).",
     "Op-internal row codes in the *-83 operations are labels, not task numbers; task mapping is in this report."]
write(ROOT / "SESSION83_REPORT_T5171_PLUS.md", R)
bund = meta("bundle.meta"); bl = ("HISTORY: session83.bundle VERIFIED (refs session80..83). The author must fast-forward ccdr-derivation-audit to the session83 ref. Do not upload a squashed snapshot."
      if bund.get("verify") == "OK" else "HISTORY: session83.bundle not yet verified — see the delivery folder for the bundle / patch fallback.")
write(ROOT / "SESSION83_HANDOFF.md", [bl, "", "# Session 83 handoff", "", "- Result: %s; selection CONDITIONAL_A3 (D_FOLD + H_UNIQUE); families CONDITIONAL on [FAM]; D-STRAT k = 3, 4, 5 BLOCKED (off-path)." % TERM,
    "- AD-45 NOT YET; S3 line frozen; top-level SM NOT_DERIVED; 0/54 N-gates.", "- Verification: " + VERLINE + ".", "- Commits: preregistration %s; results and verification commits on top (see bundle.meta)." % PREREG[:8],
    "- Next task pointer: **T5341** (native bracket g1 × g−1 → g0 and k = 3, 4 characteristics), then T5342–T5345 as listed in the report."])
print("wrote report, handoff, 7 audit md, JSON files; tasks", dict(SC))
