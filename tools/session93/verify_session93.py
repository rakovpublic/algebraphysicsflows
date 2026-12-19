#!/usr/bin/env python3
"""Session 93 verifier (T7029, T7033). Reads JSON evidence (OPS_ROWS, TASK_LEDGER, TASK_PLAN, STRUCT93, NARRATIVE_MAP, TELEMETRY, CHECK_INDEPENDENT, preregistration,
AUTHOR_DECISIONS_S93, RULEBOOK_S93, UPLOAD_PROFILE, MERGE, the S92 OPS_ROWS for the K2 regression), the registration sources (ops89..93 tsv, CCDRFinitePathSession*Operations.java,
DAOModuleFlow.java, concrete-catalog.tsv, mathematics-coverage.json) and git facts. Every check is a function of the loaded data D; the mutation suite perturbs a copy of D and
requires the targeted check to fail. Rule 96: every number >= 13 displayed in a Java verdict is recomputed from the rows of its source operation (cells, column sums, row counts).
Writes docs/audit/evidence/session93/TASK6871_PLUS_VERIFY.json; exit 1 on any failed check or surviving mutant."""
import json, copy, os, re, subprocess, sys, tempfile, filecmp
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session93"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
G = ROOT / "groupimp"
TERM_BAD = ("UNRESOLVED[", "RECORDED[", "RECORDED_POST_HOC", "CARRIED[", "PARTIALLY_PROVEN", "OPEN[")
S = list(range(89, 94))


def load():
    rd = lambda p: (ROOT / p).read_text() if (ROOT / p).exists() else ""
    D = {"ops": J(EV / "TASK6871_PLUS_OPS_ROWS.json"), "led": J(EV / "TASK6871_PLUS_TASK_LEDGER.json"), "plan": J(EV / "TASK6871_PLUS_TASK_PLAN.json"), "struct": J(EV / "TASK6871_PLUS_STRUCT93.json"),
         "narr": J(EV / "TASK6871_PLUS_NARRATIVE_MAP.json"), "tel": J(EV / "TASK6871_PLUS_TELEMETRY.json"), "ind": J(EV / "TASK6871_PLUS_CHECK_INDEPENDENT.json"),
         "merge": J(EV / "TASK6871_PLUS_MERGE.json"), "upl": J(EV / "TASK6871_PLUS_UPLOAD_PROFILE.json"),
         "s92ops": J(ROOT / "docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json"),
         "pr": {p.stem: J(p) for p in sorted((EV / "preregistration").glob("PR-*.json"))}, "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S93.json"), "rb": J(ROOT / "docs/audit/RULEBOOK_S93.json"),
         "errata": rd("docs/audit/ERRATA_S92_IN_S93.md"),
         "tsv": {s: [l.split("\t")[0] for l in (ROOT / f"tools/session{s}/ops{s}.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")] for s in S},
         "regsrc": {s: (G / f"src/main/java/algebra/concrete/CCDRFinitePathSession{s}Operations.java").read_text() for s in S},
         "flow": (G / "src/main/java/algebraflow/imp/DAOModuleFlow.java").read_text(), "catalog": (G / "src/test/resources/mathematics/concrete-catalog.tsv").read_text(),
         "coverage": {c["id"] for c in J(ROOT / "mathematics-coverage.json")["concepts"]}, "report": rd("SESSION93_REPORT_T6871_PLUS.md"), "handoff": rd("SESSION93_HANDOFF.md"),
         "test": rd("groupimp/src/test/java/mathematics/jordan/Session93CriticalDerivationTest.java"),
         "java": "\n".join((G / f"src/main/java/mathematics/jordan/Session93{n}.java").read_text() for n in ("Base", "Rank", "Local", "Capacity", "A3", "Carrier", "Bundle", "Terminal", "Export"))}
    D["prereg_tree"] = subprocess.run(["git", "ls-tree", "-r", "--name-only", "S93-PREREG", "docs/audit/evidence/session93/preregistration"], cwd=ROOT, capture_output=True, text=True).stdout.split()
    return D


def rows(D, op, tag):
    return [r[1:] for r in D["ops"]["ops"][op][""]["rows"] if r[0] == str(tag)]


def cell(r, c):
    return r[c] if c < len(r) else "0"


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


def opvals(D, op):
    s, by = set(), {}
    for r in D["ops"]["ops"][op][""]["rows"]:
        for x in r[1:]:
            try: s.add(F(x))
            except (ValueError, ZeroDivisionError): pass
        by.setdefault(r[0], []).append(r[1:])
    for rs in by.values():
        s.add(F(len(rs)))
        for c in range(max(len(r) for r in rs)):
            try: s.add(sum(F(cell(r, c)) for r in rs))
            except (ValueError, ZeroDivisionError): pass
    return s


def rule96(D):
    """numbers >= 13 in Java verdict labels must be values of the source rows (cells, column sums, row counts); 'a + b + c = n' is checked arithmetically;
    rule / row / paragraph / AD / task references are not data."""
    bad = []
    for v in D["ops"]["verdicts"]:
        lab = v["label"]; vs = opvals(D, v["source"])
        for m in re.finditer(r"((?:\d+ \+ )+\d+) = (\d+)", lab):
            if sum(int(x) for x in m.group(1).split(" + ")) != int(m.group(2)): bad.append((v["task"], m.group(0)))
        arith = {int(m.group(2)) for m in re.finditer(r"((?:\d+ \+ )+\d+) = (\d+)", lab)}
        for m in re.finditer(r"(?<![A-Za-z\-_\d.^])(\d+)(?!\d)", lab):
            n = int(m.group(1)); pre = lab[max(0, m.start() - 5):m.start()]
            if n <= 12 or n in arith or pre.endswith(("Rule ", "row ", "para ", "paras ")): continue
            if F(n) not in vs: bad.append((v["task"], n))
    return bad


C = []
def chk(rule, name):
    def deco(f): C.append((rule, name, f)); return f
    return deco


# ---------------- Rule 55 / star discipline
@chk("R55", "ledger has exactly 170 tasks T6871..T7040, one verdict each")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return ids == [f"T{i}" for i in range(6871, 7041)], len(ids)
@chk("R55", "star set equals the task plan (135)")
def _(D): return {t["task"] for t in D["led"]["tasks"] if t["star"]} == {t["id"] for t in D["plan"]["tasks"] if t["star"]} and D["plan"]["stars"] == 135, D["plan"]["stars"]
@chk("R55", "every star task has a terminal label (no UNRESOLVED / RECORDED / OPEN / condition not met)")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["star"] and (t["label"].startswith(TERM_BAD) or "condition not met" in t["label"])]; return not bad, bad
@chk("R55", "Java star discipline row (diagram-93 #7029) reports 0 violations")
def _(D): r = rows(D, "diagram-93", 7029)[0]; return r[0] == r[1] and cell(r, 2) == "0", r[:3]
@chk("R55", "ledger rule55_violations empty")
def _(D): return D["led"]["rule55_violations"] == [], D["led"]["rule55_violations"]
@chk("R55", "122 Java star verdicts in Blocks B-H")
def _(D): L = led(D); return sum(1 for t in L.values() if t["star"] and t["source"] == "java") == 122, sum(1 for t in L.values() if t["star"] and t["source"] == "java")
# ---------------- Rule 56 preregistration order
@chk("R56", "S93-PREREG is an ancestor of S93-FLOW")
def _(D): return D["tel"]["git"]["prereg_is_ancestor_of_flow"] is True, D["tel"]["git"]["prereg_is_ancestor_of_flow"]
@chk("R56", "S93-PREREG changes nothing under groupimp/src/main")
def _(D): return D["tel"]["git"]["prereg_src_main_changes"] == 0, D["tel"]["git"]["prereg_src_main_changes"]
@chk("R56", "all six PR files frozen and present in the S93-PREREG tree")
def _(D): ok = len(D["pr"]) == 6 and all(v.get("frozen_before_results") is True for v in D["pr"].values()) and all(f"docs/audit/evidence/session93/preregistration/{k}.json" in D["prereg_tree"] for k in D["pr"]); return ok, sorted(D["pr"])
@chk("R56", "FLOW adds the Session 93 operations under groupimp/src/main")
def _(D): return D["tel"]["git"]["flow_src_main_changes"] > 0, D["tel"]["git"]["flow_src_main_changes"]
@chk("R56", "S93-MERGE first parent is the actual public head, second S92-FINAL")
def _(D): p = D["tel"]["git"]["parents"]["S93-MERGE"]; return p == [D["tel"]["git"]["public"], D["tel"]["git"]["s92_final"]], p
@chk("K1", "S93-MERGE tree = S92-FINAL tree; CONTENT class empty; dotfiles restored")
def _(D): m = D["merge"]; return m["tree_equals_S92_FINAL_tree"] is True and m["classification"]["CONTENT"] == 0 and m["gitattributes_present"] is True and m["pax_global_header_present"] is False, m["classification"]
# ---------------- Rule 86 / 98 / 99 / 100 identifiability
@chk("R86", "RANK_IDENTIFIABILITY terminal is RANK_UNDERDETERMINED (not PROVEN)")
def _(D): t = led(D)["T6905"]; return t["label"].startswith("RANK_UNDERDETERMINED") and t["class"] != 0, t["label"][:40]
@chk("R86", "outcome identifiability: O_ev 1, O_term relax-first 1, relax-after 0 (6896)")
def _(D): r = rows(D, "telescoping-93", 6896); return [cell(x, 1) for x in r] == ["1", "1", "0"], [x[:2] for x in r]
@chk("R86", "identifiability verdicts carry the AD-133 symbolic ordering")
def _(D): return "AD-133" in led(D)["T6896"]["label"] and led(D)["T6896"]["class"] == 1, led(D)["T6896"]["class"]
@chk("R87", "independence pair: equal observables and different direct rank on every common box (6889)")
def _(D): return all(r[2] == r[3] == r[4] == r[5] for r in rows(D, "rank-premises-93", 6889)) and len(rows(D, "rank-premises-93", 6889)) == 4, [r[:6] for r in rows(D, "rank-premises-93", 6889)]
@chk("R87", "per-axiom certificates of both models (6890 all 1)")
def _(D): r = rows(D, "rank-premises-93", 6890); return bool(r) and all(x[2] == x[3] == x[4] == x[5] == "1" for x in r), len(r)
@chk("R87", "minimal witness: unit 5-cube with r(M1) != r(M2) (16889)")
def _(D): r = rows(D, "rank-premises-93", 16889)[0]; return r[0] == "5" and r[2] != r[3], r[:4]
@chk("R98", "no coercion from m_cascade to r_direct (16886 coercions 0) and typed domains frozen")
def _(D): r = rows(D, "rank-premises-93", 16886)[0]; return cell(r, 2) == "0" and set(D["pr"]["PR-RANK93"]["typed_domains"]) >= {"H_direct", "H_seq", "H_unresolved"}, r[:3]
@chk("R98", "direct / sequential theorem stated as event decomposition (history only), not a rank statement")
def _(D): t = led(D)["T6894"]["label"]; return t.startswith("EVENT_DECOMPOSITION_HISTORY_ONLY") and "r_direct" not in t, t[:50]
@chk("R99", "O_term with relaxation after re-trigger has colliding keys for every (d, c); O_ev none (6895)")
def _(D): r = rows(D, "telescoping-93", 6895); post = [x for x in r if x[0] == "2"]; ev = [x for x in r if x[0] == "0"]; return bool(post) and all(I(cell(x, 5)) > 0 for x in post) and all(cell(x, 5) == "0" for x in ev), [x[:6] for x in post]
@chk("R99", "O_term with relaxation first: 0 collisions, 0 undecided (6895)")
def _(D): r = [x for x in rows(D, "telescoping-93", 6895) if x[0] == "1"]; return bool(r) and all(cell(x, 5) == "0" and cell(x, 6) == "0" for x in r), len(r)
@chk("R99", "T6897 criterion not inferred from relaxation non-triviality")
def _(D): return "not inferred" in led(D)["T6897"]["label"], led(D)["T6897"]["label"][:60]
@chk("R100", "PR-RANK93: P-RET-core LOC/ASY/TRG/ENC frozen separately from the SEL augmentation")
def _(D): p = D["pr"]["PR-RANK93"]; return set(p["P-RET-core"]["axioms"]) == {"LOC", "ASY", "TRG", "ENC"} and "SEL" in p["P-RET+selector"]["axiom"], sorted(p["P-RET-core"]["axioms"])
@chk("R100", "augmented selector conditional on the tensor gate (T6891 + T6937 not PROVEN)")
def _(D): L = led(D); return "CONDITIONAL" in L["T6891"]["label"] and L["T6937"]["class"] != 0, L["T6937"]["class"]
@chk("R100", "premise determination tested separately (T6902 both orderings, certificates 4/4)")
def _(D): r = rows(D, "telescoping-93", 6902); return len(r) == 2 and all(x[1] == x[2] == "4" and x[3] == "1" for x in r), [x[:4] for x in r]
# ---------------- telescoping, routes
@chk("TEL", "telescoping holds on every (box, F, order) (6893)")
def _(D): return all(r[2] == r[3] for r in rows(D, "telescoping-93", 6893)) and len(rows(D, "telescoping-93", 6893)) == 8, True
@chk("TEL", "relaxation breaks telescoping on the unit 4-cube: 2 vs 4/3 (26893)")
def _(D): r = rows(D, "telescoping-93", 26893)[0]; return F(r[0]) == 2 and F(r[1]) == F(4, 3), r[:2]
@chk("TEL", "c = 1: every direct record has an admissible realisation; c = 2: proper subset (6894)")
def _(D): r = rows(D, "telescoping-93", 6894); return all((x[1] == "1") == (x[4] == x[2]) for x in r) and all(I(x[4]) < I(x[2]) for x in r if x[1] == "2"), [x[:5] for x in r]
@chk("ROUTE", "dynamical route inputs: only the second variation (as a condition) is stated (6898)")
def _(D): r = rows(D, "rank-routes-93", 6898); return [cell(x, 1) for x in r] == ["0", "2", "0", "0", "0"], [x[:3] for x in r]
@chk("ROUTE", "K4 axial tr A^3 = p(n-p)(n-2p)n on all 15 (n, p) (6899)")
def _(D): r = rows(D, "rank-routes-93", 6899); return len(r) == 15 and all(I(x[2]) == I(x[0]) * 0 + I(x[1]) * (I(x[0]) - I(x[1])) * (I(x[0]) - 2 * I(x[1])) * I(x[0]) == I(cell(x, 3)) for x in r), len(r)
@chk("ROUTE", "cubic sign UNDERDETERMINED; one-trigger chi BLOCKED")
def _(D): L = led(D); return L["T6900"]["class"] == 3 and L["T6901"]["class"] == 2, (L["T6900"]["class"], L["T6901"]["class"])
# ---------------- Rule 104 local maps
@chk("R104", "collar continuous (jump^2 0) vs S92 sharp cutoff (> 0) (6907)")
def _(D): r = rows(D, "collar-93", 6907); return bool(r) and all(cell(x, 4) == "0" and I(cell(x, 5)) > 0 for x in r), [x[4:6] for x in r]
@chk("R104", "fixed-plane derivative exact remainder and Lipschitz bound hold on every sample (6908 / 16908)")
def _(D): return all(r[1] == r[2] for r in rows(D, "collar-93", 6908)) and all(r[1] == r[2] for r in rows(D, "collar-93", 16908)), True
@chk("R104", "varying-plane first-order term present (26908)")
def _(D): r = rows(D, "collar-93", 26908)[0]; return r[0] == r[1] and I(r[0]) > 0, r[:2]
@chk("R104", "pushforward preserves mass not volume (6909 det DF = 0 on core; transition points det != 1)")
def _(D): r = rows(D, "collar-93", 6909); return all(x[2] == x[3] == x[4] == x[5] == "1" and I(x[6]) > 0 for x in r), [x[:7] for x in r]
@chk("R104", "local chi exclusion BLOCKED; global ratio not a local law (T6915 class 2, T6916 GLOBAL_ONLY)")
def _(D): L = led(D); return L["T6915"]["class"] == 2 and "GLOBAL_ONLY" in L["T6916"]["label"], (L["T6915"]["class"],)
@chk("LOC", "same-E chart compatibility equals the prediction (6911)")
def _(D): r = rows(D, "collar-93", 6911)[0]; return r[1] == r[2], r[:3]
@chk("LOC", "commuting projections alone insufficient: case 1 commuting < total (6912)")
def _(D): r = rows(D, "overlap-93", 6912)[0]; return I(r[2]) < I(r[1]) and all(x[1] == x[3] for x in rows(D, "overlap-93", 6912)), r[:4]
@chk("LOC", "S_x premise AD-130: T6906 CONDITIONAL on PREMISE_SUPPLIED; collar CANDIDATE (AD-134)")
def _(D): L = led(D); return L["T6906"]["class"] == 1 and L["T6906"]["provenance"] == "PREMISE_SUPPLIED" and L["T6925"]["label"].startswith("CANDIDATE_LOCAL_MAP"), L["T6906"]["provenance"]
@chk("LOC", "S conservation over 6 orders (6919) is the AD-124 premise")
def _(D): r = rows(D, "overlap-93", 6919)[0]; return r[0] == r[1] and "AD-124" in led(D)["T6919"]["label"], r[:2]
# ---------------- Rule 88 / 89 capacity and topology
@chk("R88", "no CAPACITY_DERIVED label anywhere in the ledger")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if "CAPACITY_DERIVED" in t["label"] and "NOT_DERIVED" not in t["label"]]; return not bad, bad
@chk("R88", "direct rank capacity NOT_DERIVED (6928 = 0, 3 missing items)")
def _(D): r = rows(D, "capacity-triad-93", 6928)[0]; return cell(r, 0) == "0" and r[1] == "3" and led(D)["T6928"]["class"] == 4, r[:2]
@chk("R88", "pre capacity re-indexed only: ratio exponent 0, literal exponent 1 (6926)")
def _(D): return all(cell(r, 3) == "0" and cell(r, 4) == "1" for r in rows(D, "capacity-triad-93", 6926)), True
@chk("R89", "KK area identity on every (box, F) for c = 1, 2 (6931)")
def _(D): return all(r[1] == r[2] for r in rows(D, "capacity-triad-93", 6931)), [r[:3] for r in rows(D, "capacity-triad-93", 6931)]
@chk("R89", "Path D: c = 2 irreducible = criterion; c = 1 none (6933)")
def _(D): r = rows(D, "capacity-triad-93", 6933); return all((x[0] == "2" and cell(x, 4) == cell(x, 5)) or (x[0] == "1" and cell(x, 4) == "0") for x in r), [x[:6] for x in r]
@chk("R89", "ball ratios: c = 1 marginal at n = 3, below 1 for n >= 4; c = 2 below 1 everywhere (6932)")
def _(D): r = rows(D, "capacity-triad-93", 6932); return all((x[0] == "2" and cell(x, 5) == "-1") or (x[0] == "1" and ((x[1] == "2" and cell(x, 5) == "1") or (x[1] == "3" and cell(x, 5) == "0") or (I(x[1]) >= 4 and cell(x, 5) == "-1"))) for x in r), len(r)
# ---------------- Rule 101 tensor
@chk("R101", "signed PSD control PD, signed non-PSD control detected, quadratic-form identity 49/49 (6936)")
def _(D): r = rows(D, "tensor-93", 6936); return cell(r[0], 4) == "1" and cell(r[1], 4) == "0" and all(cell(x, 6) == "49" for x in r), [x[:7] for x in r]
@chk("R101", "polarisation reconstructs U_ab in every frame (6935)")
def _(D): return all(r[1] == r[2] and r[3] == "1" for r in rows(D, "tensor-93", 6935)), True
@chk("R101", "tensor is frame-labelled (T6937 CONDITIONAL, extension X-UTENSOR)")
def _(D): t = led(D)["T6937"]; return t["class"] == 1 and "X-UTENSOR" in t["label"], t["class"]
@chk("CLU", "cluster rule refuted at isotropy: r = n, endpoint-inadmissible (6939)")
def _(D): return all(r[1] == r[0] and cell(r, 2) == "0" for r in rows(D, "tensor-93", 6939)), True
# ---------------- K2 regression / OP19
@chk("K2", "corrected OP19 table equals S92 selectors-92 #6773 rows [d, r, n, eq] with differ = n - eq")
def _(D):
    s92 = [r[1:5] for r in D["s92ops"]["ops"]["selectors-92"][""]["rows"] if r[0] == "6773"]; s93 = rows(D, "op19-93", 6940)
    return [x[:4] for x in s93] == s92 and all(I(x[4]) == I(x[2]) - I(x[3]) for x in s93), len(s92)
@chk("K2", "errata K2 totals: equality 196/798 from the rows")
def _(D): r = rows(D, "op19-93", 6940); n = sum(I(x[2]) for x in r); e = sum(I(x[3]) for x in r); return (e, n) == (196, 798) and "196/798" in D["errata"], (e, n)
@chk("K2", "d = 3, r = 1 theorem matches on every TS89 box (16940)")
def _(D): r = rows(D, "op19-93", 16940)[0]; return r[1] == r[2] and r[3] == r[0], r[:4]
@chk("OP19", "restricted regions carry endpoint labels r <= d - 3 (6941)")
def _(D): r = rows(D, "op19-93", 6941); return len(r) == 5 and all(cell(x, 5) == ("1" if I(x[1]) <= I(x[0]) - 3 else "0") for x in r), [x[:6] for x in r]
# ---------------- Rule 102 / 90 A3
@chk("R102", "SL5 action fixed before line selection; invariance on every realisation (6947)")
def _(D): r = rows(D, "a3-git-93", 6947)[0]; return r[1] == r[2] and cell(r, 3) == "1", r[:4]
@chk("R102", "linearisation derived (Plücker O(1)), no inserted coefficient (6949)")
def _(D): r = rows(D, "a3-git-93", 6949)[0]; return r[0] == "1" and r[1] == "1" and cell(r, 2) == "0" and cell(r, 3) == "0", r[:4]
@chk("R102", "one-line locus unstable for every k; semistable 0 (6954, 16951)")
def _(D): a = rows(D, "a3-git-93", 16951)[0]; b = rows(D, "a3-git-93", 6954)[0]; return a[0] == a[1] and cell(b, 1) == "0", (a[:2], b[:2])
@chk("R102", "multi-line exclusion finite-only: uncertified stars > 0 so T6953 not PROVEN")
def _(D): r = rows(D, "a3-git-93", 26951)[0]; return I(r[2]) > 0 and led(D)["T6953"]["class"] != 0, r[:3]
@chk("R90", "closed orbit = maximum isotropy recorded as classification only; stratification not a selector")
def _(D): L = led(D); return L["T6961"]["label"].startswith("CLASSIFICATION_ONLY") and "not a selector" in L["T7021"]["label"], True
@chk("R90", "no A3_SELECTED anywhere; A3 terminal A3_PREMISE")
def _(D): return not any("A3_SELECTED" in t["label"] for t in D["led"]["tasks"]) and led(D)["T6970"]["label"].startswith("A3_PREMISE"), led(D)["T6970"]["label"][:20]
@chk("A3", "gluing countermodel: S83 two-patch, union not A3, overlap carries no label (6963)")
def _(D): r = rows(D, "a3-orbit-93", 6963)[0]; return cell(r, 1) == "1" and cell(r, 2) == "1" and cell(r, 3) == "0" and cell(r, 5) == "0", r[:6]
# ---------------- Q / orientation (Rule 103)
@chk("Q", "linear Hom no-go: all 0 for n = 2..4 (6977)")
def _(D): r = rows(D, "carrier-93", 6977); return len(r) == 3 and all(cell(x, 1) == "0" for x in r), len(r)
@chk("Q", "bilinear Hom: only Sym^2 -> End is 1 (6978)")
def _(D): return all(cell(x, 2) == ("1" if x[1] == "3" else "0") for x in rows(D, "carrier-93", 6978)), True
@chk("Q", "no native iota (6972) and Q not recovered without Q (6974)")
def _(D): a = rows(D, "carrier-93", 6972)[0]; b = rows(D, "carrier-93", 6974)[0]; return cell(a, 2) == "0" and cell(b, 1) == "0" and led(D)["T6979"]["class"] != 0, (a[:3], b[:3])
@chk("R103", "determinant holonomy: no negative or non-real cycle (6982, 16982)")
def _(D): return all(cell(r, 3) == "0" and cell(r, 4) == "0" for r in rows(D, "orientation-93", 6982) + rows(D, "orientation-93", 16982)), True
@chk("R103", "w1 = 0 reported separately from the local-system test; ORIENTATION not derived")
def _(D): t = led(D)["T6986"]; return "w1 = 0" in t["label"] and t["class"] != 0 and cell(rows(D, "orientation-93", 6983)[0], 0) == "0", t["label"][:40]
@chk("Q", "non-claims T6987 recorded (E_coll orientation, projective order, Segre scalars)")
def _(D): t = led(D)["T6987"]["label"]; return all(s in t for s in ("does not orient Q", "not chirality", "Segre")), t[:40]
# ---------------- bundle / spectral / family
@chk("BUN", "projection transport non-isometric on every edge and holonomy != id on every triangle (6992, 6993)")
def _(D): a = rows(D, "bundle-93", 6992)[0]; b = rows(D, "bundle-93", 6993)[0]; return cell(a, 2) == "0" and cell(b, 1) == "0", (a[:3], b[:3])
@chk("BUN", "BUNDLE_CONNECTION scoped NO_GO (T6998 class 6, AD-116)")
def _(D): t = led(D)["T6998"]; return t["class"] == 6 and "AD-116" in t["label"], t["class"]
@chk("SPT", "H_F sectors: dimension matched in every sector, total 16, H_F 32 (6999, 16999)")
def _(D): r = rows(D, "spectral-93", 6999); return all(x[5] == x[6] for x in r) and sum(I(x[5]) for x in r) == 16 and rows(D, "spectral-93", 16999)[0][1] == "32", len(r)
@chk("SPT", "A_F dimension = sum of squared sector dims (7001)")
def _(D): r = rows(D, "spectral-93", 6999); a = rows(D, "spectral-93", 7001)[0]; return I(a[0]) == sum(I(x[5]) ** 2 for x in r) and I(a[1]) == len(r), a[:3]
@chk("SPT", "KO-dimension 6 from J^2 = +1, J Gamma = -Gamma J (7000)")
def _(D): r = rows(D, "spectral-93", 7000)[0]; return r[:4] == ["1", "1", "6", "1"], r[:4]
@chk("SPT", "D_F first-order admissible space 0 and no doublet fluctuation; T7006 NOT_DERIVED")
def _(D): a = rows(D, "spectral-93", 7002)[0]; b = rows(D, "spectral-93", 7003)[0]; return cell(a, 1) == "0" and cell(b, 0) == "0" and led(D)["T7006"]["class"] == 4, (a[:2], b[:2])
@chk("SPT", "Yukawa doublet couplings counted from the 17005 rows (7005)")
def _(D): return I(rows(D, "spectral-93", 7005)[0][1]) == len(rows(D, "spectral-93", 17005)) and rows(D, "spectral-93", 7005)[0][0] == "21", rows(D, "spectral-93", 7005)[0][:3]
@chk("FAM", "per-generation anomalies all 0 and do not constrain m (7011, 17011)")
def _(D): return all(cell(r, 1) == "0" for r in rows(D, "family-93", 7011)) and cell(rows(D, "family-93", 17011)[0], 0) == "0", True
@chk("FAM", "index != kernel: chi = 1, 10, 50, 175; family count not claimed (T7012 UNDERDETERMINED)")
def _(D): return [r[1] for r in rows(D, "family-93", 7009)] == ["1", "10", "50", "175"] and led(D)["T7012"]["class"] == 3, True
# ---------------- stratification, cross matrix, comparator
@chk("STR", "E8 grading 48 + 4 x 50 = 248 (7020)")
def _(D): r = rows(D, "strat-93", 7020)[0]; return I(r[0]) + 4 * I(r[1]) == I(r[2]) == 248, r[:3]
@chk("STR", "E8/Z5 bracket blocked (7017 = 0) and T7018 / T7019 inherit the blocker")
def _(D): r = rows(D, "strat-93", 7017)[0]; L = led(D); return cell(r, 3) == "0" and L["T7017"]["class"] == 2 and L["T7018"]["class"] == 2 and L["T7019"]["class"] == 2, cell(r, 3)
@chk("CRS", "cross matrix computed: feeds = (B identifiable and native iota) (7022)")
def _(D): r = rows(D, "gate-93", 7022)[0]; return I(cell(r, 3)) == (1 if r[0] == "1" and cell(r, 2) == "1" else 0), r[:4]
@chk("CMP", "comparator v2.5 has 9 categories; spectral triple partial iff KO = 6")
def _(D): r = rows(D, "gate-93", 7024); return len(r) == 9 and r[7][1] == ("1" if rows(D, "spectral-93", 7000)[0][2] == "6" else "2"), len(r)
# ---------------- Rule 64 diagram / gate
@chk("R64", "diagram arrows recomputed from ledger classes (worst over sources)")
def _(D): L = led(D); return all(a["code"] == max(code(L[f"T{s}"]["class"]) if f"T{s}" in L else 2 for s in a["sources"]) for a in D["ops"]["arrows"]), len(D["ops"]["arrows"])
@chk("R64", "diagram chain matches T7028 (11 arrows, TransitionState first, family last), sources are S93 tasks")
def _(D): a = D["ops"]["arrows"]; return len(a) == 11 and a[0]["arrow"].startswith("TransitionState") and a[-1]["arrow"].endswith("family") and all(6871 <= s <= 7040 for x in a for s in x["sources"]), len(a)
@chk("R64", "STRICT layers recomputed from the ledger")
def _(D): got = layer_recompute(D, False); return got == [l["strict"] for l in D["ops"]["layers"]], got
@chk("R64", "SPLIT_ALL layers recomputed from the ledger")
def _(D): got = layer_recompute(D, True); return got == [l["split_all"] for l in D["ops"]["layers"]], got
@chk("R64", "STRICT gate code equals the truth table, gate-93 #17025 and STRUCT93")
def _(D): g = label(layer_recompute(D, False)); return g == int(rows(D, "gate-93", 17025)[0][0]) == D["struct"]["strict"]["code"], g
@chk("R64", "SPLIT_ALL separate, does not govern; AD-85 pending")
def _(D): s = D["struct"]["split_all"]; return s["governs"] is False and "PENDING" in str(D["ad"]["AD-85"]), s["governs"]
@chk("R64", "gate v28: 7/7 synthetic cases, 3 negative controls rejected (17027)")
def _(D): r = rows(D, "gate-93", 17027)[0]; return r[:3] == ["7", "7", "3"], r[:3]
@chk("R64", "gate v28 truth table: expected = got per case and every terminal reachable")
def _(D): r = rows(D, "gate-93", 7027); return all(x[1] == x[2] for x in r) and {x[1] for x in r} == {"0", "1", "2", "3"}, [x[:3] for x in r]
@chk("R64", "nine layers in the preregistered order")
def _(D): return [l["layer"] for l in D["ops"]["layers"]] == ["RANK_IDENTIFIABILITY", "LOCAL_MAP", "CAPACITY", "A3", "Q_CARRIER", "ORIENTATION", "BUNDLE_CONNECTION", "SPECTRAL_TRIPLE", "FAMILY"], True
# ---------------- narrative / writer (Rule 96)
@chk("R96", "every narrative entry resolves to its JSON value")
def _(D):
    bad = []
    for e in D["narr"]["entries"]:
        op, rest = e["path"][4:].split("#"); tag, occ, col = rest.split("[")[0], int(rest.split("[")[1][:-1]), int(rest.split("[")[2][:-1])
        if cell(rows(D, op, tag)[occ], col) != e["value"]: bad.append(e["path"])
    return not bad and len(D["narr"]["entries"]) > 0, bad[:5]
@chk("R96", "every number displayed in a Java verdict is recomputed from its source rows")
def _(D): b = rule96(D); return not b, b[:5]
@chk("R96", "report has 41 numbered tables with STRICT and RANK_IDENTIFIABILITY from JSON")
def _(D): return len(re.findall(r"^## \d+\. ", D["report"], re.M)) == 41 and D["struct"]["strict"]["terminal"] in D["report"] and led(D)["T6905"]["label"] in D["report"], True
@chk("R96", "handoff first line follows template 7.2, next pointer T7041 (export row 17030)")
def _(D): first = D["handoff"].splitlines()[0] if D["handoff"] else ""; return first.startswith("HISTORY: session93.bundle VERIFIED") and "T7041" in D["handoff"] and int(rows(D, "export-session93", 17030)[0][0]) == 7041, first[:60]
# ---------------- registrations (ops89..93)
@chk("REG", "ops89..93 registered, flow-reachable, catalogued, coverage records")
def _(D):
    miss = []
    for s, names in D["tsv"].items():
        for n in names:
            if f'"{n}"' not in D["regsrc"][s]: miss.append(("reg", n))
            if f'performAlgebraTransfer("CCDRFinitePath.{n}")' not in D["flow"]: miss.append(("flow", n))
            if f"CCDRFinitePath.{n}\t" not in D["catalog"]: miss.append(("catalog", n))
            if f"concrete-operation.CCDRFinitePath.{n}" not in D["coverage"]: miss.append(("coverage", n))
    return not miss, f"{sum(len(v) for v in D['tsv'].values())} ops; missing {miss[:4]}"
@chk("REG", "every Session 93 op exported with certificate rows")
def _(D): return set(D["tsv"][93]) == set(D["ops"]["ops"]) and all(D["ops"]["ops"][n][""]["rows"] for n in D["tsv"][93]), len(D["ops"]["ops"])
@chk("REG", "every Java verdict source is a registered Session 93 op")
def _(D): return all(v["source"] in D["tsv"][93] for v in D["ops"]["verdicts"]), len(D["ops"]["verdicts"])
@chk("REG", "every Session 93 op is called in the focused test through DAOModuleFlow")
def _(D): flows = re.findall(r"public static IAlgebraFlow<RationalMatrix> (\w+)\(ConcreteMathematics m,RationalVector v\) \{\n\s+return m\.flow\(m\.finiteVectors,Collections\.singletonList\(v\)\)\.performAlgebraTransfer\(\"CCDRFinitePath\.([\w-]+93)\"\)", D["flow"]); miss = [f for f, n in flows if f"DAOModuleFlow.{f}(" not in D["test"]]; return len(flows) == len(D["tsv"][93]) and not miss, miss
@chk("REG", "no Session 93 operation takes an argument (target rank / plane / Q never supplied)")
def _(D): n = len(re.findall(r"rejects\(Z", D["test"])); return n >= 7 and D["java"].count("takes []") >= len(D["tsv"][93]), (n, D["java"].count("takes []"))
# ---------------- provenance, decisions
@chk("PROV", "every ledger entry carries a known provenance")
def _(D): return all(t["provenance"] in D["ops"]["provenance_names"] for t in D["led"]["tasks"]), True
@chk("PROV", "Rule 47: no class-0 layer rests only on weak provenance")
def _(D): L = led(D); bad = [l["layer"] for l in D["ops"]["layers"] if l["strict"] == 0 and all(pidx(D, L[f"T{s}"]["provenance"]) in WEAK for s in l["sources"])]; return not bad, bad
@chk("PROV", "ledger classes of Java tasks equal the Java verdicts")
def _(D): L = led(D); return all(L[v["task"]]["class"] == v["class"] and L[v["task"]]["label"] == v["label"] for v in D["ops"]["verdicts"]), len(D["ops"]["verdicts"])
@chk("PROV", "nothing adopted: AD-97 NOT YET in non-claims and STRUCT93")
def _(D): return any("AD-97" in n for n in D["ops"]["nonclaims"]) and "NOT YET" in D["struct"]["adoption"], True
@chk("AD", "AD-131..138 recorded with defaults; AD-130 PENDING_DEFAULT_YES; next AD-139")
def _(D): ids = {d["id"] for d in D["ad"]["decisions"]}; return {f"AD-{i}" for i in range(131, 139)} <= ids and D["ad"]["AD-130"] == "PENDING_DEFAULT_YES" and D["ad"]["next_question_id"] == "AD-139", sorted(ids)[-3:]
@chk("AD", "rulebook: rules 1-104 located")
def _(D): return D["rb"]["located"] == 104 and not D["rb"]["missing"], D["rb"]["located"]
@chk("R97", "upload profile: S93 tools invoked through interpreters (0 bare invocations)")
def _(D): return D["upl"]["pass"] is True and D["upl"]["s93_bare"] == 0, D["upl"]["s93_bare"]
@chk("ERR", "errata K1-K9 present")
def _(D): return all(f"| K{i} |" in D["errata"] for i in range(1, 10)), True
# ---------------- runs
@chk("RUN", "independent checks all pass (>= 25)")
def _(D): return D["ind"]["n"] >= 25 and D["ind"]["passed"] == D["ind"]["n"], (D["ind"]["passed"], D["ind"]["n"])
@chk("RUN", "Lean: certificates check, every negative control fails")
def _(D): f = D["tel"]["lean"]["files"]; return bool(f) and all((v["exit"] != 0) == v["expect_fail"] for v in f.values()) and sum(v["expect_fail"] for v in f.values()) >= 3, {k: v["exit"] for k, v in f.items()}
@chk("RUN", "focused Maven exit 0, 0 failures / errors")
def _(D): m = D["tel"]["maven"].get("focused", {}); return m.get("exit") == 0 and m.get("failures") == 0 and m.get("errors") == 0 and m.get("tests", 0) > 0, (m.get("tests"), m.get("exit"))
@chk("RUN", "regression chunks S70-S93 exit 0")
def _(D): ch = {k: v for k, v in D["tel"]["maven"].items() if k.startswith("s")}; return set(ch) >= {"s70_79", "s80_86", "s88_93"} and all(v["exit"] == 0 and v["failures"] == 0 and v["errors"] == 0 for v in ch.values()), {k: v["exit"] for k, v in ch.items()}
@chk("RUN", "CI reported as CI_NOT_RUN")
def _(D): return D["tel"]["ci"] == "CI_NOT_RUN", D["tel"]["ci"]
# ---------------- release
@chk("REL", "public delta against the actual public head, dry-run equals the target tree")
def _(D): d = D["tel"]["release"].get("delta", {}); return d.get("base") == D["tel"]["git"]["public"] and d.get("dry_run_equals_target") is True, (d.get("base"), d.get("dry_run_equals_target"))
@chk("REL", "zip union manifest equals ls-tree of the release ref")
def _(D): z = D["tel"]["release"].get("zip", {}); return z.get("union_equals_tree") is True and z.get("entries") == z.get("tree_entries"), (z.get("entries"), z.get("tree_entries"))
@chk("REL", "CONTENT profile: dry-run vs target PASS; never a self-comparison; WEB_UPLOAD profile run")
def _(D): p = D["tel"]["release"].get("public_tree", {}); return p.get("content_dry_run_pass") is True and p.get("self_compare") is False and p.get("web_upload_profile_ran") is True, p.get("self_compare")
@chk("REL", "bundle verified with refs session80..86, 88..93")
def _(D): b = D["tel"]["release"].get("bundle", {}); need = {f"session{i}" for i in list(range(80, 87)) + list(range(88, 94))}; return b.get("verify_ok") is True and need <= set(b.get("refs", [])), sorted(need - set(b.get("refs", [])))
@chk("REL", "post-FINAL record names FINAL (K8); no VERIFY-named release claim")
def _(D): p = D["tel"]["release"].get("post_final", {}); t = led(D)["T7039"]["label"] + led(D)["T7035"]["label"] + led(D)["T7036"]["label"]; return p.get("names_final") is True and "S93-VERIFY" not in t, p.get("names_final")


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


def rowmut(op, tag, col, val, occ=0):
    def m(D):
        k = 0
        for r in D["ops"]["ops"][op][""]["rows"]:
            if r[0] == str(tag):
                if k == occ:
                    while len(r) <= col + 1: r.append("0")
                    r[col + 1] = val; return
                k += 1
    return m


def ledmut(task, key, val):
    def m(D):
        for t in D["led"]["tasks"]:
            if t["task"] == task: t[key] = val
    return m


MUT = [("ledger has exactly", lambda D: D["led"]["tasks"].pop()),
       ("star set equals", ledmut("T6871", "star", True)),
       ("every star task has a terminal", ledmut("T6905", "label", "UNRESOLVED[x]")),
       ("Java star discipline", rowmut("diagram-93", 7029, 2, "1")),
       ("ledger rule55_violations", lambda D: setv(D, ["led", "rule55_violations"], ["T6905"])),
       ("122 Java star", ledmut("T6889", "source", "python")),
       ("S93-PREREG is an ancestor", lambda D: setv(D, ["tel", "git", "prereg_is_ancestor_of_flow"], False)),
       ("S93-PREREG changes nothing", lambda D: setv(D, ["tel", "git", "prereg_src_main_changes"], 1)),
       ("all six PR files", lambda D: D["prereg_tree"].clear()),
       ("S93-MERGE first parent", lambda D: D["tel"]["git"]["parents"]["S93-MERGE"].reverse()),
       ("S93-MERGE tree", lambda D: D["merge"]["classification"].__setitem__("CONTENT", 3)),
       ("RANK_IDENTIFIABILITY terminal", ledmut("T6905", "class", 0)),
       ("outcome identifiability", rowmut("telescoping-93", 6896, 1, "1", 2)),
       ("independence pair", rowmut("rank-premises-93", 6889, 4, "0")),
       ("per-axiom certificates", rowmut("rank-premises-93", 6890, 2, "0")),
       ("minimal witness", rowmut("rank-premises-93", 16889, 3, "1")),
       ("no coercion", rowmut("rank-premises-93", 16886, 2, "1")),
       ("direct / sequential theorem", ledmut("T6894", "label", "RANK_HISTORY_ONLY[r_direct]")),
       ("O_term with relaxation after", rowmut("telescoping-93", 6895, 5, "0", 8)),
       ("O_term with relaxation first", rowmut("telescoping-93", 6895, 5, "3", 4)),
       ("T6897 criterion", ledmut("T6897", "label", "RANK_OUTCOME_IDENTIFIABLE[relaxation]")),
       ("PR-RANK93", lambda D: D["pr"]["PR-RANK93"]["P-RET-core"]["axioms"].__setitem__("SEL", "x")),
       ("augmented selector", ledmut("T6937", "class", 0)),
       ("telescoping holds", rowmut("telescoping-93", 6893, 3, "1")),
       ("relaxation breaks", rowmut("telescoping-93", 26893, 1, "2")),
       ("dynamical route inputs", rowmut("rank-routes-93", 6898, 1, "1")),
       ("K4 axial", rowmut("rank-routes-93", 6899, 2, "7")),
       ("collar continuous", rowmut("collar-93", 6907, 4, "5")),
       ("pushforward preserves mass", rowmut("collar-93", 6909, 6, "0")),
       ("local chi exclusion", ledmut("T6915", "class", 0)),
       ("commuting projections alone", rowmut("overlap-93", 6912, 2, "380")),
       ("S_x premise", ledmut("T6906", "provenance", "FINITE_COMPUTATION")),
       ("no CAPACITY_DERIVED", ledmut("T6926", "label", "CAPACITY_DERIVED[x]")),
       ("direct rank capacity", rowmut("capacity-triad-93", 6928, 0, "1")),
       ("KK area identity", rowmut("capacity-triad-93", 6931, 1, "1")),
       ("Path D: c = 2", rowmut("capacity-triad-93", 6933, 5, "1", 2)),
       ("ball ratios", rowmut("capacity-triad-93", 6932, 5, "1", 5)),
       ("signed PSD control", rowmut("tensor-93", 6936, 4, "1", 1)),
       ("tensor is frame-labelled", ledmut("T6937", "label", "TENSOR_NATIVE[x]")),
       ("cluster rule refuted", rowmut("tensor-93", 6939, 1, "1")),
       ("corrected OP19 table", rowmut("op19-93", 6940, 3, "5")),
       ("d = 3, r = 1 theorem", rowmut("op19-93", 16940, 3, "80")),
       ("restricted regions", rowmut("op19-93", 6941, 5, "1", 1)),
       ("linearisation derived", rowmut("a3-git-93", 6949, 2, "1")),
       ("one-line locus unstable", rowmut("a3-git-93", 6954, 1, "2")),
       ("multi-line exclusion", ledmut("T6953", "class", 0)),
       ("no A3_SELECTED", ledmut("T6970", "label", "A3_SELECTED[x]")),
       ("gluing countermodel", rowmut("a3-orbit-93", 6963, 3, "1")),
       ("linear Hom no-go", rowmut("carrier-93", 6977, 1, "1")),
       ("bilinear Hom", rowmut("carrier-93", 6978, 2, "1")),
       ("no native iota", rowmut("carrier-93", 6972, 2, "1")),
       ("determinant holonomy", rowmut("orientation-93", 6982, 3, "2")),
       ("w1 = 0", ledmut("T6986", "class", 0)),
       ("projection transport", rowmut("bundle-93", 6993, 1, "94")),
       ("H_F sectors", rowmut("spectral-93", 6999, 6, "2", 2)),
       ("A_F dimension", rowmut("spectral-93", 7001, 0, "61")),
       ("KO-dimension", rowmut("spectral-93", 7000, 2, "2")),
       ("D_F first-order", rowmut("spectral-93", 7002, 1, "1")),
       ("Yukawa doublet", rowmut("spectral-93", 7005, 1, "5")),
       ("per-generation anomalies", rowmut("family-93", 7011, 1, "1")),
       ("E8 grading", rowmut("strat-93", 7020, 2, "249")),
       ("E8/Z5 bracket", ledmut("T7018", "class", 0)),
       ("cross matrix", rowmut("gate-93", 7022, 3, "1")),
       ("diagram arrows recomputed", ledmut("T6905", "class", 0)),
       ("STRICT layers recomputed", lambda D: setv(D, ["ops", "layers", 0, "strict"], 0)),
       ("SPLIT_ALL layers recomputed", lambda D: setv(D, ["ops", "layers", 3, "split_all"], 1)),
       ("STRICT gate code", rowmut("gate-93", 17025, 0, "1")),
       ("SPLIT_ALL separate", lambda D: setv(D, ["struct", "split_all", "governs"], True)),
       ("gate v28: 7/7", rowmut("gate-93", 17027, 2, "2")),
       ("every narrative entry", lambda D: D["narr"]["entries"][0].__setitem__("value", "-999")),
       ("every number displayed", lambda D: D["ops"]["verdicts"][3].__setitem__("label", D["ops"]["verdicts"][3]["label"] + " 987654")),
       ("ops89..93 registered", lambda D: D["tsv"][93].append("phantom-93")),
       ("ledger classes of Java tasks", ledmut("T6945", "class", 0)),
       ("AD-131..138", lambda D: D["ad"].__setitem__("AD-130", "ANSWERED")),
       ("Lean: certificates", lambda D: D["tel"]["lean"]["files"]["S93NegativeControl1.lean"].__setitem__("exit", 0)),
       ("focused Maven", lambda D: D["tel"]["maven"]["focused"].__setitem__("failures", 1)),
       ("regression chunks", lambda D: D["tel"]["maven"]["s80_86"].__setitem__("exit", 1)),
       ("CI reported", lambda D: setv(D, ["tel", "ci"], "PASSED")),
       ("public delta against", lambda D: setv(D, ["tel", "release", "delta", "base"], "c6f41162d0fd127779bddc78ee09301cd5911a5a")),
       ("zip union manifest", lambda D: setv(D, ["tel", "release", "zip", "union_equals_tree"], False)),
       ("CONTENT profile", lambda D: setv(D, ["tel", "release", "public_tree", "self_compare"], True)),
       ("bundle verified", lambda D: D["tel"]["release"]["bundle"]["refs"].remove("session93")),
       ("post-FINAL record", lambda D: setv(D, ["tel", "release", "post_final", "names_final"], False))]


def main():
    D = load(); res = run(D)
    with tempfile.TemporaryDirectory() as tmp:
        env = dict(os.environ, S93_OUT=tmp); p = subprocess.run([sys.executable, str(ROOT / "tools/session93/write_session93.py")], env=env, capture_output=True, text=True)
        docs = ["SESSION93_REPORT_T6871_PLUS.md", "SESSION93_HANDOFF.md", "docs/audit/SST93_LAYERED_STRUCTURAL_THEOREM.md", "docs/audit/RANK_IDENTIFIABILITY_S93.md", "docs/audit/LOCAL_EVENT_GEOMETRY_S93.md",
                "docs/audit/CAPACITY_TENSOR_OP19_S93.md", "docs/audit/A3_SELECTION_S93.md", "docs/audit/Q_CARRIER_ORIENTATION_S93.md", "docs/audit/SM_CARRIERS_S93.md", "docs/audit/STRATIFICATION_S93.md",
                "docs/audit/PROVENANCE_S93.md", "docs/audit/evidence/session93/TASK6871_PLUS_TASK_LEDGER.json", "docs/audit/evidence/session93/TASK6871_PLUS_STRUCT93.json"]
        same = p.returncode == 0 and all(filecmp.cmp(ROOT / d, Path(tmp) / d, shallow=False) for d in docs)
        res.append({"rule": "R96", "check": "committed documents equal a fresh writer run (no hand edits)", "pass": same, "detail": p.stderr[-200:]})
    killed = 0; mres = []
    for prefix, m in MUT:
        i = next(k for k, c in enumerate(C) if c[1].startswith(prefix)); D2 = copy.deepcopy(D)
        try: m(D2); ok, _ = C[i][2](D2)
        except Exception: ok = False
        mres.append({"target": C[i][1], "killed": not ok}); killed += (not ok)
    out = {"session": 93, "n": len(res), "passed": sum(r["pass"] for r in res), "mutants": len(MUT), "killed": killed, "checks": res, "mutations": mres}
    (EV / "TASK6871_PLUS_VERIFY.json").write_text(json.dumps(out, indent=1) + "\n")
    for r in res:
        if not r["pass"]: print("FAIL", r["rule"], r["check"], r["detail"])
    for m in mres:
        if not m["killed"]: print("SURVIVED", m["target"])
    print(f"verify_session93: {out['passed']}/{out['n']} checks, mutants killed {killed}/{len(MUT)}")
    sys.exit(0 if out["passed"] == out["n"] and killed == len(MUT) else 1)


if __name__ == "__main__":
    main()
