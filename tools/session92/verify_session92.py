#!/usr/bin/env python3
"""Session 92 verifier (T6863, T6866). Reads JSON evidence (OPS_ROWS, TASK_LEDGER, TASK_PLAN, STRUCT92, NARRATIVE_MAP, TELEMETRY, CHECK_INDEPENDENT, preregistration,
AUTHOR_DECISIONS_S92, RULEBOOK_S92), the registration sources (ops89..92 tsv, CCDRFinitePathSession*Operations.java, DAOModuleFlow.java, concrete-catalog.tsv,
mathematics-coverage.json) and git facts. Every check is a function of the loaded data D; the mutation suite perturbs a copy of D and requires the targeted check to fail.
Writes docs/audit/evidence/session92/TASK6701_PLUS_VERIFY.json; exit 1 on any failed check or surviving mutant."""
import json, copy, os, re, subprocess, sys, tempfile, filecmp
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session92"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
G = ROOT / "groupimp"
TERM_BAD = ("UNRESOLVED[", "RECORDED[", "RECORDED_POST_HOC", "CARRIED[", "PARTIALLY_PROVEN", "OPEN[")


def load():
    rd = lambda p: (ROOT / p).read_text() if (ROOT / p).exists() else ""
    D = {"ops": J(EV / "TASK6701_PLUS_OPS_ROWS.json"), "led": J(EV / "TASK6701_PLUS_TASK_LEDGER.json"), "plan": J(EV / "TASK6701_PLUS_TASK_PLAN.json"), "struct": J(EV / "TASK6701_PLUS_STRUCT92.json"),
         "narr": J(EV / "TASK6701_PLUS_NARRATIVE_MAP.json"), "tel": J(EV / "TASK6701_PLUS_TELEMETRY.json"), "ind": J(EV / "TASK6701_PLUS_CHECK_INDEPENDENT.json"),
         "pr": {p.stem: J(p) for p in sorted((EV / "preregistration").glob("PR-*.json"))}, "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S92.json"), "rb": J(ROOT / "docs/audit/RULEBOOK_S92.json"),
         "tsv": {s: [l.split("\t")[0] for l in (ROOT / f"tools/session{s}/ops{s}.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")] for s in (89, 90, 91, 92)},
         "regsrc": {s: (G / f"src/main/java/algebra/concrete/CCDRFinitePathSession{s}Operations.java").read_text() for s in (89, 90, 91, 92)},
         "flow": (G / "src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(), "catalog": (G / "src/test/resources/mathematics/concrete-catalog.tsv").read_text(),
         "coverage": {c["id"] for c in J(ROOT / "mathematics-coverage.json")["concepts"]}, "report": rd("SESSION92_REPORT_T6701_PLUS.md"), "handoff": rd("SESSION92_HANDOFF.md"),
         "test": rd("groupimp/src/test/java/mathematics/jordan/Session92CriticalDerivationTest.java"),
         "java": "\n".join((G / f"src/main/java/mathematics/jordan/Session92{n}.java").read_text() for n in ("Base", "Foundations", "PathA", "PathB", "PathC", "PathD", "SM", "Terminal", "Export"))}
    D["prereg_tree"] = subprocess.run(["git", "ls-tree", "-r", "--name-only", "S92-PREREG", "docs/audit/evidence/session92/preregistration"], cwd=ROOT, capture_output=True, text=True).stdout.split()
    return D


def rows(D, op, tag):
    return [r[1:] for r in D["ops"]["ops"][op][""]["rows"] if r[0] == str(tag)]


I = lambda x: int(F(x))
led = lambda D: {t["task"]: t for t in D["led"]["tasks"]}
WEAK = {0, 5, 6, 7}
code = lambda c: 0 if c == 0 else 1 if c == 1 else 2


def pidx(D, name): return D["ops"]["provenance_names"].index(name)


def layer_recompute(D, split):
    L = led(D); out = []
    for lay in D["ops"]["layers"]:
        cs = []
        for s in lay["sources"]:
            t = L.get(f"T{s}"); c = 2 if t is None else code(t["class"]); p = None if t is None else pidx(D, t["provenance"])
            if split and p in (0, 5): c = min(c, 1)
            cs.append((c, p))
        w = max(c for c, _ in cs)
        if not split and w == 0 and all(p in WEAK for _, p in cs): w = 1
        out.append(w)
    return out


def label(ls): return 3 if max(ls) == 3 else 0 if max(ls) == 0 else 1 if max(ls) == 1 else 2


C = []
def chk(rule, name):
    def deco(f): C.append((rule, name, f)); return f
    return deco


# ---------------- Rule 55 / star discipline
@chk("R55", "ledger has exactly 170 tasks T6701..T6870, one verdict each")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return ids == [f"T{i}" for i in range(6701, 6871)], len(ids)
@chk("R55", "star set equals the task plan (116)")
def _(D): return {t["task"] for t in D["led"]["tasks"] if t["star"]} == {t["id"] for t in D["plan"]["tasks"] if t["star"]} and D["plan"]["stars"] == 116, D["plan"]["stars"]
@chk("R55", "every star task has a terminal label (no UNRESOLVED / RECORDED / OPEN / condition not met)")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["star"] and (t["label"].startswith(TERM_BAD) or "condition not met" in t["label"])]; return not bad, bad
@chk("R55", "Java star discipline row (diagram-92 #6863) reports 0 violations")
def _(D): r = rows(D, "diagram-92", 6863)[0]; return r[0] == r[1] and r[2] == "0", r[:3]
@chk("R55", "ledger rule55_violations empty")
def _(D): return D["led"]["rule55_violations"] == [], D["led"]["rule55_violations"]
@chk("R55", "all 98 Block B-G star tasks carry a Java-computed verdict")
def _(D): st = [t for t in D["plan"]["tasks"] if t["star"] and t["block"] in "BCDEFG"]; L = led(D); return len(st) == 98 and all(L[t["id"]]["source"] == "java" for t in st), len(st)
# ---------------- Rule 56 preregistration order
@chk("R56", "S92-PREREG is an ancestor of S92-FLOW")
def _(D): return D["tel"]["git"]["prereg_is_ancestor_of_flow"] is True, D["tel"]["git"]["prereg_is_ancestor_of_flow"]
@chk("R56", "S92-PREREG changes nothing under groupimp/src/main")
def _(D): return D["tel"]["git"]["prereg_src_main_changes"] == 0, D["tel"]["git"]["prereg_src_main_changes"]
@chk("R56", "all six PR files frozen and present in the S92-PREREG tree")
def _(D): ok = len(D["pr"]) == 6 and all(v.get("frozen_before_results") is True for v in D["pr"].values()) and all(f"docs/audit/evidence/session92/preregistration/{k}.json" in D["prereg_tree"] for k in D["pr"]); return ok, sorted(D["pr"])
@chk("R56", "FLOW adds the Session 92 operations under groupimp/src/main")
def _(D): return D["tel"]["git"]["flow_src_main_changes"] > 0, D["tel"]["git"]["flow_src_main_changes"]
@chk("R56", "S92-MERGE first parent is the actual public head, second S91-FINAL")
def _(D): p = D["tel"]["git"]["parents"]["S92-MERGE"]; return p == [D["tel"]["git"]["public"], D["tel"]["git"]["s91_final"]], p
# ---------------- Rule 71 rank is an event property
@chk("R71", "no Session 92 operation takes an argument (rank never supplied): every op rejects non-empty input in the focused test")
def _(D): n = len(re.findall(r'rejects\(Z', D["test"])); return n >= 7 and D["java"].count("takes []") >= len(D["tsv"][92]), (n, D["java"].count("takes []"))
@chk("R71", "typed objects 8, rank read from the record (event-types-92 #6716)")
def _(D): r = rows(D, "event-types-92", 6716)[0]; return r[0] == "8" and r[4] == "1", r[:5]
@chk("R71", "hidden r = 1 scan classified every historical hit (RULEBOOK_S92)")
def _(D): s = D["rb"]["hidden_r1_scan"]["rows"]; return bool(s) and all(r.get("classification") for r in s), len(s)
# ---------------- Rule 72 physical vs algebraic planes
@chk("R72", "E_coll -> Q: no native map (L_x cap sigma L_x = 0 at every vertex)")
def _(D): r = rows(D, "ecoll-q-92", 6841)[0]; return r[0] == r[1] and r[5] == "0", r[:7]
@chk("R72", "T6841 not PROVEN")
def _(D): return led(D)["T6841"]["class"] != 0, led(D)["T6841"]["class"]
# ---------------- Rule 73 outcome irreducibility
@chk("R73", "equivalence tautology regression: history equivalence would make every direct record irreducible, outcome equivalence none")
def _(D): r = rows(D, "equivalence-92", 16721)[0]; e = rows(D, "equivalence-92", 6721)[0]; return r[0] == e[0] and r[1] == "0" and e[3] == "0", (r[:2], e[3])
@chk("R73", "c = 1 boxes: every direct record outcome-equivalent")
def _(D): return all(r[3] == r[4] for r in rows(D, "direct-sequential-92", 6816) if r[1] == "1"), len(rows(D, "direct-sequential-92", 6816))
@chk("R73", "irreducibility witnesses are subspace inequalities, never N_events (6822 kind = 1)")
def _(D): w = rows(D, "generic-models-92", 6822); return bool(w) and all(r[6] == "1" for r in w), len(w)
@chk("R73", "history-equivalent direct records 0 (16816)")
def _(D): return all(r[1] == "0" for r in rows(D, "direct-sequential-92", 16816)), True
# ---------------- Rule 74 multiplicity is not rank
@chk("R74", "(1,1,1,2): lambda_min multiplicity 3 but endpoint-inadmissible in d = 4 (6754)")
def _(D): r = rows(D, "path-a-aux-92", 6754)[0]; return r[0] == "3" and r[1] == "3" and r[2] == "0", r[:3]
@chk("R74", "symmetry-forced multiplicity n - 1 recorded as multiplicity, Path A terminal not a rank law")
def _(D): L = led(D); return "multiplicity is not rank" in L["T6739"]["label"] and L["T6759"]["class"] != 0, L["T6759"]["class"]
# ---------------- Rule 75 no inserted capacity
@chk("R75", "rank-one capacity consistency 8946/8946 (6788) and no inserted area")
def _(D): r = rows(D, "capacity-92", 6788)[0]; return r[0] == r[1] and "no inserted area" in led(D)["T6789"]["label"], r[:2]
@chk("R75", "capacity layer CONDITIONAL (AD-121 / AD-122), not PROVEN")
def _(D): return led(D)["T6786"]["class"] == 1 and led(D)["T6789"]["class"] == 1, (led(D)["T6786"]["class"], led(D)["T6789"]["class"])
# ---------------- Rule 76 cross-rank comparability
@chk("R76", "Ky Fan selects E given r: RANK_SUPPLIED (T6766) and no cross-rank currency (T6771)")
def _(D): L = led(D); return L["T6766"]["label"].startswith("RANK_SUPPLIED") and L["T6771"]["class"] != 0, (L["T6766"]["class"], L["T6771"]["class"])
@chk("R76", "raw isoperimetric across ranks NOT_COMPARABLE")
def _(D): return led(D)["T6768"]["label"].startswith("NOT_COMPARABLE"), led(D)["T6768"]["label"][:40]
# ---------------- Rule 77 dynamics provenance
@chk("R77", "Path A: NO_STABILITY_OPERATOR natively; candidate dynamics labelled CANDIDATE")
def _(D): L = led(D); return L["T6738"]["label"].startswith("NO_STABILITY_OPERATOR") and L["T6748"]["label"].startswith("CANDIDATE_DYNAMICS"), True
@chk("R77", "candidate Hessian rows: interior 2 <= m <= n-1 never strict (6747 violations 0)")
def _(D): return all(r[4] == "0" for r in rows(D, "mode-hessian-92", 16747)), [r[4] for r in rows(D, "mode-hessian-92", 16747)]
# ---------------- Rule 78 dimension convention
@chk("R78", "endpoint table D = d + 1, max r = d - 3 (6729)")
def _(D): return all(I(r[1]) == I(r[0]) + 1 and I(r[2]) == I(r[0]) - 3 for r in rows(D, "event-types-92", 6729)), True
@chk("R78", "PR-CONV92 quotes the literal source indices and an alternative reading")
def _(D): p = D["pr"]["PR-CONV92"]; return len(p["quotes"]) > 0 and bool(p.get("alternative_reading")) and bool(p.get("literal_mismatch_rule")), len(p["quotes"])
@chk("R78", "ratio dimensionless under AD-121 (6786 ratio exponent 0), literal source exponent flagged (1)")
def _(D): r = rows(D, "capacity-92", 6786)[0]; return r[3] == "0" and r[4] == "1", r[:6]
# ---------------- Rule 79 generic vs stratum
@chk("R79", "genericity: TS89 lattice ties vs LCG 0 ties reported separately (6752)")
def _(D): r = rows(D, "path-a-aux-92", 6752); return r[0][2] != "0" and r[2][2] == "0" and r[2][1] != "0", [x[:3] for x in r]
@chk("R79", "finite-only flags 6/6 (T6830) and generic families labelled finite samples (T6821)")
def _(D): L = led(D); return "6/6" in L["T6830"]["label"] and "finite samples only" in L["T6821"]["label"], True
# ---------------- Rule 80 endpoint is not event law
@chk("R80", "endpoint labels separate from rank distributions (6823 endpoint column, 6816 endpoint column)")
def _(D): return all(len(r) >= 9 for r in rows(D, "distributions-92", 6823)) and all(r[8] in ("0", "1") for r in rows(D, "direct-sequential-92", 6816)), True
@chk("R80", "EVENT-RANK terminal does not cite the endpoint as a law")
def _(D): return "endpoint" not in led(D)["T6857"]["label"].split("[")[0], led(D)["T6857"]["label"][:40]
# ---------------- Rule 81 delta release
@chk("R81", "public delta computed against the actual public head and dry-run equals the target tree")
def _(D): d = D["tel"]["release"].get("delta", {}); return d.get("base") == D["tel"]["git"]["public"] and d.get("dry_run_equals_target") is True, (d.get("base"), d.get("dry_run_equals_target"))
@chk("R81", "zip union manifest equals ls-tree of the release ref")
def _(D): z = D["tel"]["release"].get("zip", {}); return z.get("union_equals_tree") is True and z.get("entries") == z.get("tree_entries"), (z.get("entries"), z.get("tree_entries"))
@chk("R81", "public-tree check: public vs target FAIL expected, dry-run vs target PASS, never a self-comparison")
def _(D): p = D["tel"]["release"].get("public_tree", {}); return p.get("public_expected_fail") is True and p.get("dry_run_pass") is True and p.get("self_compare") is False, p.get("self_compare")
@chk("R81", "bundle verified with refs session80..86, 88..92")
def _(D): b = D["tel"]["release"].get("bundle", {}); need = {f"session{i}" for i in list(range(80, 87)) + list(range(88, 93))}; return b.get("verify_ok") is True and need <= set(b.get("refs", [])), sorted(need - set(b.get("refs", [])))
# ---------------- Rule 82 external comparators
@chk("R82", "Zel'dovich comparator labelled EXTERNAL_COMPARATOR (T6751), KK EXTERNAL_STANDARD (T6789)")
def _(D): L = led(D); return L["T6751"]["label"].startswith("EXTERNAL_COMPARATOR") and "EXTERNAL_STANDARD" in L["T6789"]["label"], True
@chk("R82", "BWB / Kodaira only MODULO (T6847 not PROVEN)")
def _(D): L = led(D); return "MODULO" in L["T6847"]["label"] and L["T6847"]["class"] != 0, L["T6847"]["class"]
# ---------------- Rule 83 local event support
@chk("R83", "local map discontinuous across dU: weak* continuity remains a premise (T6718 CONDITIONAL)")
def _(D): return led(D)["T6718"]["class"] == 1, led(D)["T6718"]["class"]
@chk("R83", "overlaps: commuting direction pairs proper subset (6731)")
def _(D): r = rows(D, "local-update-92", 6731)[0]; return 0 < I(r[1]) < I(r[0]), r[:4]
# ---------------- Rule 84 cascade length is not event rank
@chk("R84", "m_cascade reported separately from the direct rank (6799 direct law 0; 26823 separate rows)")
def _(D): return all(r[1] == "0" for r in rows(D, "cascade-92", 6799)) and bool(rows(D, "distributions-92", 26823)), True
@chk("R84", "T6799 NO_DIRECT_ONE_TRIGGER_LAW and T6857 not RANK_BOUNDED by cascade")
def _(D): L = led(D); return L["T6799"]["label"].startswith("NO_DIRECT_ONE_TRIGGER_LAW") and not L["T6857"]["label"].startswith("RANK_BOUNDED"), True
# ---------------- Rule 85 occupancy tensor gate
@chk("R85", "tensor gate: U_ab symmetric and finite; PSD only on frozen w = 1 models (6761)")
def _(D): r = rows(D, "kyfan-92", 6761)[0]; return r[0] == "1" and r[1] == "1" and r[5] == r[6] and r[7] == "0", r[:8]
@chk("R85", "Ky Fan monotonicity not claimed for indefinite U (T6766 class != 0)")
def _(D): return led(D)["T6766"]["class"] != 0, led(D)["T6766"]["class"]
# ---------------- projection counterexample, foundations
@chk("FND", "projection counterexample (-1/2, 1/2) and orthogonal special case (6719 / 26719)")
def _(D): r = rows(D, "composition-92", 6719)[0]; o = rows(D, "composition-92", 26719)[0]; return F(r[0]) == F(-1, 2) and F(r[1]) == F(1, 2) and o[0] == o[1] and o[3] == "0", (r[:2], o[:4])
@chk("FND", "quotient composition 40/40 and pushforward functoriality 4000/4000")
def _(D): a = rows(D, "composition-92", 16719)[0]; b = rows(D, "composition-92", 36719)[0]; return a[0] == a[1] and b[0] == b[1], (a[:2], b[:2])
@chk("FND", "N_events <= R_total, equality iff all ranks one (6727)")
def _(D): return all(r[1] == r[2] and r[3] == "1" and r[4] == "1" for r in rows(D, "bookkeeping-92", 6727)), True
# ---------------- SM chain AD-113..119
@chk("SM", "AD-114: twisted group isomorphic to W(D5), not equal as subsets (6837)")
def _(D): r = rows(D, "holonomy-iso-92", 6837)[0]; return r[0] == r[1] == "1920" and r[5] == "1" and r[6] == "960" and r[7] == "0", r[:9]
@chk("SM", "AD-115: second neighbourhood searched before any supplied matching; no new frames (6839)")
def _(D): r = rows(D, "star2-92", 16838)[0]; return r[0] == "81" and r[4] == "0", r[:5]
@chk("SM", "AD-117: no native double cover; ORIENTATION layer not DERIVED")
def _(D): o = next(l for l in D["ops"]["layers"] if l["layer"] == "ORIENTATION"); return o["strict"] >= 2 and led(D)["T6844"]["class"] != 0, o["strict"]
@chk("SM", "AD-118: 81/73 retired")
def _(D): return led(D)["T6846"]["label"].startswith("RETIRED"), led(D)["T6846"]["label"][:30]
# ---------------- Rule 64 diagram / gate
@chk("R64", "diagram arrows recomputed from ledger classes (worst over sources)")
def _(D): L = led(D); return all(a["code"] == max(code(L[f"T{s}"]["class"]) if f"T{s}" in L else 2 for s in a["sources"]) for a in D["ops"]["arrows"]), len(D["ops"]["arrows"])
@chk("R64", "every arrow source is a Session 92 task and diagram includes TransitionState -> event class/rank")
def _(D): return all(6701 <= s <= 6870 for a in D["ops"]["arrows"] for s in a["sources"]) and D["ops"]["arrows"][0]["arrow"].startswith("TransitionState"), len(D["ops"]["arrows"])
@chk("R64", "STRICT layers recomputed from the ledger")
def _(D): got = layer_recompute(D, False); return got == [l["strict"] for l in D["ops"]["layers"]], got
@chk("R64", "SPLIT_ALL layers recomputed from the ledger")
def _(D): got = layer_recompute(D, True); return got == [l["split_all"] for l in D["ops"]["layers"]], got
@chk("R64", "STRICT gate code equals the truth table and STRUCT92")
def _(D): g = label(layer_recompute(D, False)); return g == int(rows(D, "gate-92", 16859)[0][0]) == D["struct"]["strict"]["code"], g
@chk("R64", "SPLIT_ALL reported separately and does not govern; AD-85 pending")
def _(D): s = D["struct"]["split_all"]; return s["governs"] is False and "PENDING" in str(D["ad"]["AD-85"]), s["governs"]
@chk("R64", "gate v27: 6/6 synthetic cases reached, 3 negative controls rejected (16861)")
def _(D): r = rows(D, "gate-92", 16861)[0]; return r == ["6", "6", "3"] + r[3:], r[:3]
@chk("R64", "EVENT_RANK layer is first and sourced from T6857")
def _(D): l = D["ops"]["layers"][0]; return l["layer"] == "EVENT_RANK" and l["sources"] == [6857], l
@chk("R64", "EVENT-RANK terminal is one of the four preregistered forms")
def _(D): t = led(D)["T6857"]["label"]; return any(t.startswith(x.split("[")[0] + "[") for x in D["pr"]["PR-GATE-27"]["event_rank_terminals"]), t[:40]
# ---------------- narrative / writer
@chk("NARR", "every narrative entry resolves to its JSON value")
def _(D):
    bad = []
    for e in D["narr"]["entries"]:
        op, rest = e["path"][4:].split("#"); tag, occ, col = rest.split("[")[0], int(rest.split("[")[1][:-1]), int(rest.split("[")[2][:-1])
        if rows(D, op, tag)[occ][col] != e["value"]: bad.append(e["path"])
    return not bad and len(D["narr"]["entries"]) > 0, bad[:5]
@chk("NARR", "report has 31 numbered tables and the STRICT terminal / EVENT-RANK from JSON")
def _(D): return len(re.findall(r"^## \d+\. ", D["report"], re.M)) == 31 and D["struct"]["strict"]["terminal"] in D["report"] and led(D)["T6857"]["label"] in D["report"], True
@chk("NARR", "handoff first line follows template 7.2 when release verified, next pointer T6871")
def _(D): first = D["handoff"].splitlines()[0] if D["handoff"] else ""; return first.startswith("HISTORY: session92.bundle VERIFIED") and "T6871" in D["handoff"] and int(rows(D, "export-session92", 16864)[0][0]) == 6871, first[:60]
# ---------------- registrations
@chk("REG", "ops89/90/91/92 registered, flow-reachable, catalogued, coverage records")
def _(D):
    miss = []
    for s, names in D["tsv"].items():
        for n in names:
            if f'"{n}"' not in D["regsrc"][s]: miss.append(("reg", n))
            if f'performAlgebraTransfer("CCDRFinitePath.{n}")' not in D["flow"]: miss.append(("flow", n))
            if f"CCDRFinitePath.{n}\t" not in D["catalog"]: miss.append(("catalog", n))
            if f"concrete-operation.CCDRFinitePath.{n}" not in D["coverage"]: miss.append(("coverage", n))
    return not miss, f"{sum(len(v) for v in D['tsv'].values())} ops; missing {miss[:4]}"
@chk("REG", "every Session 92 op exported with certificate rows")
def _(D): return set(D["tsv"][92]) == set(D["ops"]["ops"]) and all(D["ops"]["ops"][n][""]["rows"] for n in D["tsv"][92]), len(D["ops"]["ops"])
@chk("REG", "every Java verdict source is a registered Session 92 op")
def _(D): return all(v["source"] in D["tsv"][92] for v in D["ops"]["verdicts"]), len(D["ops"]["verdicts"])
@chk("REG", "every Session 92 op is called in the focused test through DAOModuleFlow")
def _(D): flows = re.findall(r"public static IAlgebraFlow<RationalMatrix> (\w+)\(ConcreteMathematics m,RationalVector v\) \{\n\s+return m\.flow\(m\.finiteVectors,Collections\.singletonList\(v\)\)\.performAlgebraTransfer\(\"CCDRFinitePath\.([\w-]+92)\"\)", D["flow"]); miss = [f for f, n in flows if f"DAOModuleFlow.{f}(" not in D["test"]]; return len(flows) == len(D["tsv"][92]) and not miss, miss
# ---------------- provenance
@chk("PROV", "every ledger entry carries a known provenance")
def _(D): return all(t["provenance"] in D["ops"]["provenance_names"] for t in D["led"]["tasks"]), True
@chk("PROV", "Rule 47: no class-0 layer rests only on weak provenance")
def _(D): L = led(D); bad = [l["layer"] for l in D["ops"]["layers"] if l["strict"] == 0 and all(pidx(D, L[f"T{s}"]["provenance"]) in WEAK for s in l["sources"])]; return not bad, bad
@chk("PROV", "ledger classes of Java tasks equal the Java verdicts")
def _(D): L = led(D); return all(L[v["task"]]["class"] == v["class"] and L[v["task"]]["label"] == v["label"] for v in D["ops"]["verdicts"]), len(D["ops"]["verdicts"])
@chk("PROV", "UPDATE layer: T6836 CONDITIONAL (AD-113 hypotheses visible)")
def _(D): return led(D)["T6836"]["class"] == 1 and "DIRAC_COMPATIBLE" in led(D)["T6836"]["label"], led(D)["T6836"]["class"]
@chk("PROV", "nothing adopted: AD-97 NOT YET in non-claims and STRUCT92")
def _(D): return any("AD-97" in n for n in D["ops"]["nonclaims"]) and "NOT YET" in D["struct"]["adoption"], True
# ---------------- runs
@chk("RUN", "independent checks all pass (>= 20)")
def _(D): return D["ind"]["n"] >= 20 and D["ind"]["passed"] == D["ind"]["n"], (D["ind"]["passed"], D["ind"]["n"])
@chk("RUN", "Lean: certificates check, every negative control fails")
def _(D): f = D["tel"]["lean"]["files"]; return bool(f) and all((v["exit"] != 0) == v["expect_fail"] for v in f.values()) and sum(v["expect_fail"] for v in f.values()) >= 3, {k: v["exit"] for k, v in f.items()}
@chk("RUN", "focused Maven exit 0, 0 failures / errors")
def _(D): m = D["tel"]["maven"].get("focused", {}); return m.get("exit") == 0 and m.get("failures") == 0 and m.get("errors") == 0 and m.get("tests", 0) > 0, (m.get("tests"), m.get("exit"))
@chk("RUN", "regression chunks S70-S92 exit 0")
def _(D): ch = {k: v for k, v in D["tel"]["maven"].items() if k.startswith("s")}; return set(ch) >= {"s70_79", "s80_86", "s88_92"} and all(v["exit"] == 0 and v["failures"] == 0 and v["errors"] == 0 for v in ch.values()), {k: v["exit"] for k, v in ch.items()}
@chk("RUN", "CI reported as CI_NOT_RUN")
def _(D): return D["tel"]["ci"] == "CI_NOT_RUN", D["tel"]["ci"]


def run(D):
    out = []
    for rule, name, f in C:
        try: ok, det = f(D)
        except Exception as e: ok, det = False, f"exception {type(e).__name__}: {e}"
        out.append({"rule": rule, "check": name, "pass": bool(ok), "detail": str(det)[:300]})
    return out


def setv(D, path, v):
    x = D
    for k in path[:-1]: x = x[k]
    x[path[-1]] = v


def rowmut(op, tag, col, val):
    def m(D):
        for r in D["ops"]["ops"][op][""]["rows"]:
            if r[0] == str(tag): r[col + 1] = val; return
    return m


def ledmut(task, key, val):
    def m(D):
        for t in D["led"]["tasks"]:
            if t["task"] == task: t[key] = val
    return m


MUT = [("ledger has exactly", lambda D: D["led"]["tasks"].pop()),
       ("star set equals", ledmut("T6701", "star", True)),
       ("every star task has a terminal", ledmut("T6857", "label", "UNRESOLVED[x]")),
       ("Java star discipline", rowmut("diagram-92", 6863, 2, "1")),
       ("ledger rule55_violations", lambda D: setv(D, ["led", "rule55_violations"], ["T6857"])),
       ("all 98 Block B-G", ledmut("T6776", "source", "python")),
       ("S92-PREREG is an ancestor", lambda D: setv(D, ["tel", "git", "prereg_is_ancestor_of_flow"], False)),
       ("S92-PREREG changes nothing", lambda D: setv(D, ["tel", "git", "prereg_src_main_changes"], 1)),
       ("all six PR files", lambda D: D["prereg_tree"].clear()),
       ("S92-MERGE first parent", lambda D: D["tel"]["git"]["parents"]["S92-MERGE"].reverse()),
       ("no Session 92 operation takes", lambda D: setv(D, ["test"], "")),
       ("E_coll -> Q: no native map", rowmut("ecoll-q-92", 6841, 5, "3")),
       ("equivalence tautology", rowmut("equivalence-92", 16721, 1, "5")),
       ("c = 1 boxes", rowmut("direct-sequential-92", 6816, 4, "0")),
       ("irreducibility witnesses", rowmut("generic-models-92", 6822, 6, "2")),
       ("(1,1,1,2)", rowmut("path-a-aux-92", 6754, 2, "1")),
       ("rank-one capacity consistency", rowmut("capacity-92", 6788, 0, "1")),
       ("capacity layer CONDITIONAL", ledmut("T6789", "class", 0)),
       ("Ky Fan selects E given r", ledmut("T6771", "class", 0)),
       ("Path A: NO_STABILITY_OPERATOR", ledmut("T6748", "label", "BRANCH_SELECTED[x]")),
       ("candidate Hessian rows", rowmut("mode-hessian-92", 16747, 4, "1")),
       ("endpoint table", rowmut("event-types-92", 6729, 2, "9")),
       ("ratio dimensionless", rowmut("capacity-92", 6786, 3, "1")),
       ("genericity: TS89", rowmut("path-a-aux-92", 6752, 2, "0")),
       ("public delta computed", lambda D: setv(D, ["tel", "release", "delta", "base"], "8699e4c15c78f1b0d85fe75766cdaa0a404b2879")),
       ("zip union manifest", lambda D: setv(D, ["tel", "release", "zip", "union_equals_tree"], False)),
       ("public-tree check", lambda D: setv(D, ["tel", "release", "public_tree", "self_compare"], True)),
       ("bundle verified", lambda D: D["tel"]["release"]["bundle"]["refs"].remove("session92")),
       ("Zel'dovich comparator", ledmut("T6751", "label", "PROVEN[x]")),
       ("local map discontinuous", ledmut("T6718", "class", 0)),
       ("m_cascade reported separately", rowmut("cascade-92", 6799, 1, "1")),
       ("T6799 NO_DIRECT", ledmut("T6857", "label", "RANK_BOUNDED[cascade]")),
       ("tensor gate", rowmut("kyfan-92", 6761, 7, "1")),
       ("projection counterexample", rowmut("composition-92", 6719, 0, "0")),
       ("AD-114", rowmut("holonomy-iso-92", 6837, 7, "1")),
       ("AD-117", lambda D: setv(D, ["ops", "layers", 3, "strict"], 0)),
       ("diagram arrows recomputed", ledmut("T6845", "class", 0)),
       ("STRICT layers recomputed", lambda D: setv(D, ["ops", "layers", 0, "strict"], 0)),
       ("SPLIT_ALL layers recomputed", lambda D: setv(D, ["ops", "layers", 2, "split_all"], 1)),
       ("STRICT gate code", rowmut("gate-92", 16859, 0, "1")),
       ("SPLIT_ALL reported separately", lambda D: setv(D, ["struct", "split_all", "governs"], True)),
       ("gate v27", rowmut("gate-92", 16861, 2, "2")),
       ("EVENT-RANK terminal is one", ledmut("T6857", "label", "RANK_TWO[x]")),
       ("every narrative entry", lambda D: D["narr"]["entries"][0].__setitem__("value", "-999")),
       ("ops89/90/91/92 registered", lambda D: D["tsv"][92].append("phantom-92")),
       ("ledger classes of Java tasks", ledmut("T6809", "class", 1)),
       ("UPDATE layer", ledmut("T6836", "class", 0)),
       ("Lean: certificates", lambda D: D["tel"]["lean"]["files"]["S92NegativeControl1.lean"].__setitem__("exit", 0)),
       ("focused Maven", lambda D: D["tel"]["maven"]["focused"].__setitem__("failures", 1)),
       ("regression chunks", lambda D: D["tel"]["maven"]["s80_86"].__setitem__("exit", 1)),
       ("CI reported", lambda D: setv(D, ["tel", "ci"], "PASSED"))]


def main():
    D = load(); res = run(D)
    with tempfile.TemporaryDirectory() as tmp:
        env = dict(os.environ, S92_OUT=tmp); p = subprocess.run([sys.executable, str(ROOT / "tools/session92/write_session92.py")], env=env, capture_output=True, text=True)
        docs = ["SESSION92_REPORT_T6701_PLUS.md", "SESSION92_HANDOFF.md", "docs/audit/SST92_LAYERED_STRUCTURAL_THEOREM.md", "docs/audit/EVENT_RANK_FOUNDATIONS_S92.md", "docs/audit/PATH_A_CRITICAL_MODES_S92.md",
                "docs/audit/PATH_B_GRASSMANNIAN_SELECTOR_S92.md", "docs/audit/PATH_C_INFORMATION_SATURATION_S92.md", "docs/audit/PATH_D_EXACT_MODELS_S92.md", "docs/audit/SM_CHAIN_S92.md",
                "docs/audit/PROVENANCE_S92.md", "docs/audit/evidence/session92/TASK6701_PLUS_TASK_LEDGER.json", "docs/audit/evidence/session92/TASK6701_PLUS_STRUCT92.json"]
        same = p.returncode == 0 and all(filecmp.cmp(ROOT / d, Path(tmp) / d, shallow=False) for d in docs)
        res.append({"rule": "NARR", "check": "committed documents equal a fresh writer run (no hand edits)", "pass": same, "detail": p.stderr[-200:]})
    killed = 0; mres = []
    for prefix, m in MUT:
        i = next(k for k, c in enumerate(C) if c[1].startswith(prefix)); D2 = copy.deepcopy(D)
        try: m(D2); ok, _ = C[i][2](D2)
        except Exception: ok = False
        mres.append({"target": C[i][1], "killed": not ok}); killed += (not ok)
    out = {"session": 92, "n": len(res), "passed": sum(r["pass"] for r in res), "mutants": len(MUT), "killed": killed, "checks": res, "mutations": mres}
    (EV / "TASK6701_PLUS_VERIFY.json").write_text(json.dumps(out, indent=1) + "\n")
    for r in res:
        if not r["pass"]: print("FAIL", r["rule"], r["check"], r["detail"])
    for m in mres:
        if not m["killed"]: print("SURVIVED", m["target"])
    print(f"verify_session92: {out['passed']}/{out['n']} checks, mutants killed {killed}/{len(MUT)}")
    sys.exit(0 if out["passed"] == out["n"] and killed == len(MUT) else 1)


if __name__ == "__main__":
    main()
