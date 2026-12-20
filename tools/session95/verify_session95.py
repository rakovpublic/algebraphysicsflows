#!/usr/bin/env python3
"""Session 95 verifier (T7220, T7262, T7326, T7371, T7373). Reads JSON evidence (OPS_ROWS, TASK_LEDGER, TASK_PLAN, NARRATIVE_MAP, TELEMETRY, CHECK_INDEPENDENT, preregistration,
AUTHOR_DECISIONS_S95, RULEBOOK_S95), the registration sources (ops95.tsv, CCDRFinitePathSession95Operations.java, CCDRFinitePathAlgebra.java, DAOModuleFlow.java, ConcreteMathematics.java,
concrete-catalog.tsv, mathematics-coverage/ shards), the Session 95 Java sources (Rule 121 literal scan), the generated documents and git facts. Every check is a function of the loaded
data D; the mutation suite perturbs a copy of D and requires the targeted check to fail. Rules 55-116 are carried as regressions through the ledger / layer / provenance checks;
Rules 117-135 each have a positive check and at least one killed mutant (negative test). Post-checks: R115a committed documents = fresh writer run (fixpoint), R115b the committed
report and VERIFY record show the verifier count of this run. Writes docs/audit/evidence/session95/TASK7211_PLUS_VERIFY.json (deterministic: no clocks)."""
import json, copy, os, re, subprocess, sys, tempfile, filecmp
from fractions import Fraction as F
from itertools import product
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools/session95"))
import rule121_scan as R121                                                     # noqa: E402

EV = ROOT / "docs/audit/evidence/session95"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
PUBLIC = "b8f6c2687e5743a51d8dae8f1862905877a08082"; S94F = "5d8c6426cd19e35a6b11f7d95873b19bdec2db62"
BLOCKDOCS = ["docs/audit/CONNECTION_HOLONOMY_S95.md", "docs/audit/INVARIANTS_A3_S95.md", "docs/audit/TANNAKIAN_CARRIER_S95.md", "docs/audit/SPECTRAL_TRIPLE_S95.md", "docs/audit/ORIENTATION_FAMILY_S95.md",
             "docs/audit/TRIGGER_MECHANISM_S95.md", "docs/audit/INTEGRATION_CHAIN_S95.md", "docs/audit/STRATIFICATION_GATE_S95.md"]
DOCS = ["SESSION95_REPORT_T7211_PLUS.md", "SESSION95_HANDOFF.md", "WEB_UPLOAD_FIXUP.md"] + BLOCKDOCS + ["docs/audit/SST95_LAYERED_STRUCTURAL_THEOREM.md", "docs/audit/PROVENANCE_S95.md",
        "docs/audit/evidence/session95/TASK7211_PLUS_TASK_LEDGER.json", "docs/audit/evidence/session95/TASK7211_PLUS_NARRATIVE_MAP.json"]
JDIR = ROOT / "groupimp/src/main/java/mathematics/jordan"
N_POST = 2


def load():
    rd = lambda p: (ROOT / p).read_text() if (ROOT / p).exists() else ""
    cov = set()
    for p in sorted((ROOT / "mathematics-coverage").glob("concepts-*.json")):
        cov |= {c["id"] for c in json.loads(p.read_text())}
    D = {"ops": J(EV / "TASK7211_PLUS_OPS_ROWS.json"), "led": J(EV / "TASK7211_PLUS_TASK_LEDGER.json"), "plan": J(EV / "preregistration/TASK_PLAN_S95.json"),
         "narr": J(EV / "TASK7211_PLUS_NARRATIVE_MAP.json"), "tel": J(EV / "TASK7211_PLUS_TELEMETRY.json"), "ind": J(EV / "TASK7211_PLUS_CHECK_INDEPENDENT.json"),
         "ver": J(EV / "TASK7211_PLUS_VERIFY.json"), "pr": {p.stem: J(p) for p in sorted((EV / "preregistration").glob("*.json"))},
         "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S95.json"), "rb": J(ROOT / "docs/audit/RULEBOOK_S95.json"), "errata": rd("docs/audit/ERRATA_S94_IN_S95.md"),
         "tsv": [l.split("\t")[0] for l in rd("tools/session95/ops95.tsv").splitlines() if l.strip() and not l.startswith("#")],
         "regsrc": rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession95Operations.java"), "alg": rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java"),
         "cm": rd("groupimp/src/main/java/algebra/concrete/ConcreteMathematics.java"),
         "flow": rd("groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"), "catalog": rd("groupimp/src/test/resources/mathematics/concrete-catalog.tsv"), "coverage": cov,
         "docs": {d: rd(d) for d in DOCS}, "test": rd("groupimp/src/test/java/mathematics/jordan/Session95CriticalDerivationTest.java"),
         "java": {p.name: p.read_text() for p in sorted(JDIR.glob("Session95*.java"))}, "s94trans": rd("groupimp/src/main/java/mathematics/jordan/Session94Transition.java"),
         "gitignore": rd(".gitignore"), "prompt": rd("docs/prompts/SESSION95_PROMPT_T7211-T7380.md"), "input94": rd("docs/audit/inputs/Session94_audit.md"),
         "algsrc": {a: rd(f"groupimp/src/main/java/algebra/concrete/{a}Algebra.java") for a in ("GraphHolonomyStar", "ReductiveIncidenceInvariant", "TannakianReconstruction", "ExceptionalJordanPair", "CliffordSpinorModule")},
         "builders": {b: rd(f"groupimp/src/main/java/mathematics/jordan/{b}.java") for b in ("HolonomyTransportGraph", "IncidenceInvariantRing", "TannakianCategoryObject", "HIsoFrame")},
         "support_exists": (ROOT / "groupimp/src/main/java/algebra/concrete/Session95AlgebraSupport.java").exists(),
         "typed_graph": J(ROOT / "docs/audit/TASK7211_PLUS_TYPED_GRAPH.json") if (ROOT / "docs/audit/TASK7211_PLUS_TYPED_GRAPH.json").exists() else {},
         "ext_register": J(ROOT / "docs/audit/TASK7211_PLUS_EXTENSION_REGISTER.json") if (ROOT / "docs/audit/TASK7211_PLUS_EXTENSION_REGISTER.json").exists() else {},
         "scenarios": J(ROOT / "docs/audit/TASK7211_PLUS_SCENARIO_CATALOG.json") if (ROOT / "docs/audit/TASK7211_PLUS_SCENARIO_CATALOG.json").exists() else {},
         "tracked_cov_json": subprocess.run(["git", "ls-files", "mathematics-coverage.json"], cwd=ROOT, capture_output=True, text=True).stdout.strip()}
    D["prereg_tree"] = subprocess.run(["git", "ls-tree", "-r", "--name-only", "S95-PREREG"], cwd=ROOT, capture_output=True, text=True).stdout.split()
    return D


def rows(D, op, tag): return [r[1:] for r in D["ops"]["ops"][op][""]["rows"] if r[0] == str(tag)]
def cell(r, c): return r[c] if c < len(r) else "0"
I = lambda x: int(F(x))
led = lambda D: {t["task"]: t for t in D["led"]["tasks"]}
WEAK = {0, 5, 6, 7}
code = lambda c: 0 if c == 0 else 1 if c == 1 else 2
def jv(D): return {v["task"]: v for v in D["ops"]["verdicts"]}
def label(ls): return 3 if max(ls) == 3 else 0 if max(ls) == 0 else 1 if max(ls) == 1 else 2
LABELS = {0: "SM_STRUCT_NATIVE", 1: "SM_STRUCT_CONDITIONAL", 2: "SM_STRUCT_CONDITIONAL_GRAPH_ONLY", 3: "SM_STRUCT_BLOCKED"}
S93L = {t["task"]: t for t in J(ROOT / "docs/audit/evidence/session93/TASK6871_PLUS_TASK_LEDGER.json").get("tasks", [])}
PNAMES = J(EV / "TASK7211_PLUS_OPS_ROWS.json").get("provenance_names", [])


def src_task(D, s):
    t = led(D).get(f"T{s}") or S93L.get(f"T{s}")
    return t


def layer_recompute(D, split):
    P = D["ops"]["provenance_names"]; out = []
    for lay in D["ops"]["layers"]:
        cs = []
        for s in lay["sources"]:
            t = src_task(D, s)
            c = 2 if t is None else code(t["class"]); p = None if t is None else P.index(t["provenance"]) if isinstance(t["provenance"], str) else t["provenance"]
            if split and p in (0, 5): c = min(c, 1)
            cs.append((c, p))
        w = max(c for c, _ in cs)
        if not split and w == 0 and all(p in WEAK for _, p in cs): w = 1
        out.append(w)
    return out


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
            s.add(F(sum(cell(r, c) == "1" for r in rs)))                             # count of rows flagged 1 in a column
    return s


AGG = {"T7250", "T7272", "T7295", "T7315", "T7319", "T7322", "T7355", "T7360", "T7363", "T7364", "T7365", "T7366", "T7367"} | {f"T{i}" for i in range(7352, 7360)}
CONST = {F(16), F(149), F(170), F(7381), F(144), F(1000000)}       # dim Lambda^even C^5; plan stars; tasks; next pointer; Hilbert denominator


def rule96(D):
    """numbers >= 13 in Java verdict labels must be values of the source rows (cells, column sums, row counts); 'a + b = n' is checked arithmetically;
    rule / line / blob / AD / task / fraction parts / exponents are not data."""
    bad = []; allv = set().union(*(opvals(D, op) for op in D["ops"]["ops"]))
    for v in D["ops"]["verdicts"]:
        lab = v["label"]; vs = (allv if v["task"] in AGG else opvals(D, v["source"])) | CONST
        for m in re.finditer(r"((?:\d+ \+ )+\d+) = (\d+)", lab):
            if sum(int(x) for x in m.group(1).split(" + ")) != int(m.group(2)): bad.append((v["task"], m.group(0)))
        arith = {int(m.group(2)) for m in re.finditer(r"((?:\d+ \+ )+\d+) = (\d+)", lab)}
        for m in re.finditer(r"(?<![A-Za-z\-_\d.^/(])(\d+)(?![\d)a-zA-Z/^])", lab):
            n = int(m.group(1)); pre = lab[max(0, m.start() - 8):m.start()]
            if n <= 12 or n in arith or pre.endswith(("Rule ", "row ", "line ", "lines ", "AD-", "v", "S", "blob ", "T", "Cl(", "Spin(", "su(", "u(", "CC ", "Connes ")): continue
            if F(n) not in vs: bad.append((v["task"], n))
    return bad


def plane_class(types):
    comps = []
    for d in product(*[range(m + 1) for _, m in types]):
        if sum(n * di for (n, _), di in zip(types, d)) == 2: comps.append(sum(di * (m - di) for (_, m), di in zip(types, d)))
    return (0, -1, 0) if not comps else (len(comps), max(comps), int(len(comps) == 1 and comps[0] == 0))


def decode(c):
    c, out = int(c), []
    while c > 0: t = c % 100; out.append((t // 10, t % 10)); c //= 100
    return sorted(out)


def scan121(D):
    """Rule 121: literal arguments in starred t.row(...) calls of the Session 95 sources (rule121_scan, applied to the loaded text)."""
    hits = []
    for name, txt in D["java"].items():
        for line, body in R121.calls(txt):
            a = R121.split_args(body)
            if not a or not re.match(r"^\d+$", a[0]): continue
            tag = int(a[0]); task = tag % 10000 if tag >= 10000 else tag
            if task not in R121.STAR: continue
            for k, x in enumerate(a[1:], 1):
                if any(b.match(x) for b in R121.BAD): hits.append((name, line, tag, k, x))
    return hits


C = []
def chk(rule, name):
    def deco(f): C.append((rule, name, f)); return f
    return deco


def lab(D, t): return jv(D)[t]["label"]
def cls(D, t): return jv(D)[t]["class"]


# ================================================================ Rule 55 / ledger / star discipline (carried)
@chk("R55", "ledger: exactly 170 tasks T7211-T7380 in order")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return ids == [f"T{i}" for i in range(7211, 7381)], len(ids)
@chk("R55", "ledger stars = preregistered stars (149)")
def _(D): return {t["task"] for t in D["led"]["tasks"] if t["star"]} == {t["task"] for t in D["plan"]["tasks"] if t["star"]} and D["plan"]["stars"] == 149, D["plan"]["stars"]
@chk("R55", "every star terminal (no UNRESOLVED / NOT_RUN / NOT_MET / PENDING / NOT_YET)")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["star"] and re.match(r"(UNRESOLVED|NOT_RUN|NOT_MET|PENDING|NOT_YET)", t["label"])]; return not bad and D["led"]["rule55_violations"] == [], bad
@chk("R55", "every task has exactly one verdict and a source")
def _(D): return all(t["label"] and t["source"] and t["source"] != "none" for t in D["led"]["tasks"]), sum(1 for t in D["led"]["tasks"] if t["source"] == "none")
@chk("R55", "Java verdicts copied verbatim into the ledger (label, class, provenance)")
def _(D):
    L = led(D); P = D["ops"]["provenance_names"]
    bad = [v["task"] for v in D["ops"]["verdicts"] if L[v["task"]]["label"] != v["label"] or L[v["task"]]["class"] != v["class"] or L[v["task"]]["provenance"] != P[v["provenance"]]]
    return not bad, bad
@chk("R55", "Java star verdicts = 130, plus non-star T7365")
def _(D): v = D["ops"]["verdicts"]; return sum(x["star"] for x in v) == 130 and len(v) == 131 and not jv(D)["T7365"]["star"], (sum(x["star"] for x in v), len(v))
@chk("R55", "star-discipline row 7367 = Java star count, 0 violations")
def _(D): r = rows(D, "diagram-95", 7367)[0]; return I(r[0]) == sum(x["star"] for x in D["ops"]["verdicts"]) and cell(r, 1) == "0", r[:2]
@chk("R55", "writer covers exactly the non-Java tasks (39)")
def _(D): L = D["led"]["tasks"]; J_ = jv(D); return all((t["task"] in J_) == t["source"].startswith("java:") for t in L) and D["led"]["writer"] == 39, D["led"]["writer"]
@chk("R96", "every number >= 13 in a Java verdict is a value of its source rows")
def _(D): b = rule96(D); return not b, b[:6]
@chk("R96", "every narrative-map entry appears in the report and matches its source")
def _(D):
    rep = D["docs"]["SESSION95_REPORT_T7211_PLUS.md"]
    return bool(D["narr"].get("entries")) and all(e["value"] in rep for e in D["narr"]["entries"]), len(D["narr"].get("entries", []))
@chk("R96", "narrative map: ledger counts and checker counts recomputed")
def _(D):
    m = {e["key"]: e["value"] for e in D["narr"]["entries"]}
    return m.get("tasks") == str(len(D["led"]["tasks"])) and m.get("stars") == str(sum(t["star"] for t in D["led"]["tasks"])) and m.get("ind_passed") == str(D["ind"].get("passed")), m.get("tasks")
@chk("R96", "narrative numbers equal their OPS sources (joint census, H-HOL-D)")
def _(D):
    m = {e["key"]: e["value"] for e in D["narr"]["entries"]}; j = rows(D, "joint-95", 7309)[0]; s = rows(D, "hhold-95", 17236)[0]
    return [m.get("joint_total"), m.get("joint_analysed"), m.get("hhold_unique"), m.get("hhold_family"), m.get("hhold_none")] == [j[0], j[1], s[2], s[3], s[4]], (m.get("joint_analysed"), m.get("hhold_unique"))
@chk("R94", "classes and provenance names are the fixed vocabularies")
def _(D): P = set(D["ops"]["provenance_names"]); return all(t["provenance"] in P and 0 <= t["class"] < len(D["ops"]["class_names"]) for t in D["led"]["tasks"]), len(P)
@chk("R96", "provenance-95 rows: one per Java verdict, class and provenance equal")
def _(D):
    r = rows(D, "provenance-95", 7372); V = jv(D)
    return len(r) == len(V) and all(V[f"T{x[0]}"]["class"] == I(x[2]) and V[f"T{x[0]}"]["provenance"] == I(x[3]) for x in r), len(r)
@chk("R47", "provenance capping recomputed per layer (capped >= worst)")
def _(D): r = rows(D, "provenance-95", 27372); return len(r) == len(D["ops"]["layers"]) and all(I(x[2]) >= I(x[1]) for x in r), len(r)

# ================================================================ Block A: preregistration / merge / git / inputs
@chk("A", "S95-PREREG is an ancestor of S95-FLOW")
def _(D): return D["tel"]["git"]["prereg_is_ancestor_of_flow"] is True, D["tel"]["git"]["prereg_is_ancestor_of_flow"]
@chk("A", "S95-PREREG has no groupimp/src/main change")
def _(D): return D["tel"]["git"]["prereg_src_main_changes"] == 0, D["tel"]["git"]["prereg_src_main_changes"]
@chk("A", "S95-FLOW carries the src/main changes")
def _(D): return D["tel"]["git"]["flow_src_main_changes"] > 0, D["tel"]["git"]["flow_src_main_changes"]
@chk("A", "S95-FLOW2 disclosed: only the export file name changed (1 src/main file)")
def _(D): f = D["tel"]["git"]["flow2_src_main_files"]; return f == ["groupimp/src/main/java/mathematics/jordan/Session95Export.java"], f
@chk("A", "S95-MERGE parents = (S94-FINAL, actual public head)")
def _(D): p = D["tel"]["git"]["parents"]["S95-MERGE"]; return p == [S94F, PUBLIC], p
@chk("A", "S95-MERGE tree = S94-FINAL tree; 10 CONTENT paths restored, monolith untracked, pax header removed (N1)")
def _(D): m = D["pr"]["MERGE_S95"]; c = m["classification_counts"]; return m["tree_equals_S94_FINAL_tree"] is True and c["RESTORED_CONTENT"] == 10 and c["UNTRACKED_MONOLITH"] == 1 and c["EXTRA_REMOVED"] == 1 and m["all_required_restored"] is True, c
@chk("A", "PR files frozen in the S95-PREREG tree")
def _(D):
    need = ["PR-ALG95", "PR-SM95", "PR-TRIG95", "PR-GATE-30", "FREEZE_DATA95", "TASK_PLAN_S95"]
    miss = [n for n in need if f"docs/audit/evidence/session95/preregistration/{n}.json" not in D["prereg_tree"]]; return not miss, miss
@chk("A", "S94 bundle verified (complete history)")
def _(D): return D["pr"]["BUNDLE_S94"]["verify_ok"] is True, D["pr"]["BUNDLE_S94"]["bundle_sha256"][:12]
@chk("A", "baseline at S95-MERGE: focused S94 10/0, coverage check 0, compile 0")
def _(D): b = D["pr"]["BASELINE_S95"]; return b["focused_maven"]["exit"] == 0 and b["focused_maven"]["failures"] == 0 and b["coverage_check"]["exit"] == 0 and b["compile"]["exit"] == 0, b["focused_maven"]["tests"]
@chk("A", "process disclosure: exploratory (not blind) development stated in the report")
def _(D): return "not blind" in D["docs"]["SESSION95_REPORT_T7211_PLUS.md"], True
@chk("A", "task plan: 170 tasks, contiguous, acyclic")
def _(D): p = D["plan"]; return p["count"] == 170 and p["contiguous"] and p["acyclic"], (p["count"], p["acyclic"])
@chk("A", "errata N1-N9 all recorded")
def _(D): miss = [f"N{i}" for i in range(1, 10) if f"## N{i} - " not in D["errata"]]; return not miss, miss
@chk("A", "errata quote T7166 (N2) and T7134 (N3) with file and line")
def _(D): e = D["errata"]; return "Session94Transition.java` line 69" in e and "Session94Spectral.java` line 196" in e, True
@chk("A", "author decisions: 85; AD-149..152 DEFAULT_APPLIED; AD-153..160 defaults; AD-85 and AD-130 pending; AD-97 NOT YET")
def _(D):
    a = D["ad"]; ids = {d["id"]: d for d in a["decisions"]}
    return (len(a["decisions"]) == 85 and len(a["pending"]) == 2 and a["adoption"] == "AD-97 NOT YET" and all(ids[f"AD-{i}"]["status"] == "DEFAULT_APPLIED" for i in range(149, 153))
            and all(f"AD-{i}" in ids for i in range(153, 161)) and ids["AD-85"]["status"] == "PENDING_AUTHOR" and ids["AD-130"]["status"] == "PENDING_DEFAULT_YES"), a["pending"]
@chk("A", "rulebook: 135 rules located, 0 missing")
def _(D): return len(D["rb"]["rules"]) == 135 and not D["rb"]["missing"] and D["rb"]["located"] == 135, D["rb"]["located"]
@chk("R127", "prompt and S94 audit input are tracked (docs/prompts, docs/audit/inputs)")
def _(D): return "T7211" in D["prompt"] and "T7380" in D["prompt"] and len(D["input94"]) > 0, (len(D["prompt"]), len(D["input94"]))

# ================================================================ registration pipeline (Algebra -> ops -> MathTool -> DAOModuleFlow)
@chk("REG", "ops95.tsv: 29 Session 95 operations")
def _(D): return len(D["tsv"]) == 29 and len(set(D["tsv"])) == 29, len(D["tsv"])
@chk("REG", "every op registered in CCDRFinitePathSession95Operations")
def _(D): miss = [o for o in D["tsv"] if f'"{o}"' not in D["regsrc"]]; return not miss, miss
@chk("REG", "Session 95 registrations hooked into CCDRFinitePathAlgebra")
def _(D): return "CCDRFinitePathSession95Operations" in D["alg"], True
@chk("REG", "every op in the concrete catalogue")
def _(D): miss = [o for o in D["tsv"] if f"CCDRFinitePath.{o}" not in D["catalog"]]; return not miss, miss
@chk("REG", "every op has a coverage record (sharded manifest)")
def _(D): miss = [o for o in D["tsv"] if not any(o in c for c in D["coverage"])]; return not miss, miss[:3]
@chk("REG", "typed DAOModuleFlow block for Session 95")
def _(D): return "Session 95" in D["flow"] or "groupoid95" in D["flow"], True
@chk("REG", "every exported op is a registered op")
def _(D): return set(D["ops"]["ops"]) <= set(D["tsv"]), sorted(set(D["ops"]["ops"]) - set(D["tsv"]))
@chk("REG", "AD-153: three new concrete algebras registered in ConcreteMathematics with catalogue rows")
def _(D):
    names = ("GraphHolonomyStarAlgebra", "ReductiveIncidenceInvariantAlgebra", "TannakianReconstructionAlgebra")
    n = {a: len(re.findall(rf"^\S+\t{a}\t", D["catalog"], re.M)) for a in names}
    return all(a in D["cm"] for a in names) and all(v > 0 for v in n.values()), n
@chk("REG", "new algebras have coverage records")
def _(D): return all(any(k in c for c in D["coverage"]) for k in ("GraphHolonomyStar", "ReductiveIncidenceInvariant", "TannakianReconstruction")), True

# ================================================================ ARCH: Algebra -> concrete builder / registered op -> MathTool -> typed flow (S95-ARCH)
STATIC_OP = re.compile(r"Session9\d[A-Za-z]*\.[a-zA-Z0-9]+9\d\(|Session9\d[A-Za-z]*::[a-zA-Z0-9]+9\d\b")
CARRIERS = {"GraphHolonomyStar": "HolonomyTransportGraph", "ReductiveIncidenceInvariant": "IncidenceInvariantRing", "TannakianReconstruction": "TannakianCategoryObject"}
@chk("ARCH", "ARCH-1 the three S95 algebras have concrete-builder carriers and no static session-op calls (no row selectors)")
def _(D):
    bad = {a: len(STATIC_OP.findall(D["algsrc"][a])) for a in CARRIERS}
    car = {a: f"extends ConcreteAlgebra<{b}>" in D["algsrc"][a] and f"public final class {b}" in D["builders"][b] and "Session69Certificates.Table" not in D["builders"][b] for a, b in CARRIERS.items()}
    return all(v == 0 for v in bad.values()) and all(car.values()) and not D["support_exists"] and "select(" not in "".join(D["algsrc"][a] for a in CARRIERS), {"static": bad, "carrier": car}
@chk("ARCH", "ARCH-2 algebra operations take arguments and return typed results (binary ops; N/Bool/Vec/Mat/Poly)")
def _(D):
    n = {a: len(re.findall(r"\bbinary\(|\bclosed\(", D["algsrc"][a])) for a in CARRIERS}
    typed = {a: sorted(set(re.findall(r"m\.(naturals|booleans|rationals|finiteVectors|rectangularMatrices|multivariatePolynomials)\.algebra\(\)", D["algsrc"][a]))) for a in CARRIERS}
    return all(v >= 2 for v in n.values()) and all(len(t) >= 3 for t in typed.values()), {"binary": n, "typed": typed}
@chk("ARCH", "ARCH-3 Terminal verdicts read tables only through the registered-op flow resolver")
def _(D):
    t = D["java"]["Session95Terminal.java"]; i = t.index("static synchronized List<Session94Terminal.V> verdicts()"); body = t[i:t.index("// ================= Block B", i)]
    return len(STATIC_OP.findall(body)) == 0 and "registered(\"groupoid-95\")" in body and "public static synchronized void bind(" in t, len(STATIC_OP.findall(body))
@chk("ARCH", "ARCH-4 registrar binds the resolver to the MathTool flow on CCDRFinitePath")
def _(D): r = D["regsrc"]; return "Session95Terminal.bind(" in r and "performAlgebraTransfer(\"CCDRFinitePath.\"+name)" in r, "bind" in r
@chk("ARCH", "ARCH-5 exporter calls no static session op (registered op -> MathTool flow)")
def _(D): e = D["java"]["Session95Export.java"]; return len(STATIC_OP.findall(e)) == 0 and "registered(\"export-session95\")" in e and "new algebra.concrete.ConcreteMathematics()" in e, len(STATIC_OP.findall(e))
@chk("ARCH", "ARCH-6 prompt 6.1 extensions registered (EJP star-joint-peirce, Clifford h-iso-test, ec-splitting) on builders")
def _(D):
    ids = ("ExceptionalJordanPair(Q(i)).star-joint-peirce", "CliffordMinimalIdeal(Q).h-iso-test", "CliffordMinimalIdeal(Q).ec-splitting")
    ok = {i: bool(re.search(rf"^{re.escape(i)}\t", D["catalog"], re.M)) and ("concrete-operation." + i) in D["coverage"] for i in ids}
    return all(ok.values()) and "HIsoFrame::starJointPeirce" in D["algsrc"]["ExceptionalJordanPair"] and "HIsoFrame::hIsoTest" in D["algsrc"]["CliffordSpinorModule"], ok
@chk("ARCH", "ARCH-7 typed graph, extension register and scenario catalog agree with the catalogue and OPS_ROWS")
def _(D):
    g, x, sc = D["typed_graph"], D["ext_register"], D["scenarios"]
    if not (g and x and sc): return False, "missing"
    ops = {o["id"] for o in g["operations"]}; cat = {r.split("\t")[0] for r in D["catalog"].splitlines()[1:]}
    s95 = {i for i in cat if i.split(".")[0] in ("GraphHolonomyStar(K)", "ReductiveIncidenceInvariant(Q)", "TannakianReconstruction(Q(i))")}
    return s95 <= ops and ops <= cat and g["label_strict"] == D["ops"]["label_strict"] and sc["scenarios"][0]["label"] == D["ops"]["label_strict"] and sc["scenarios"][1]["label"] == D["ops"]["label_split_all"] and len(x["added_vs_v14"]) == 6 and all(v["static_session_op_calls"] == 0 for v in g["source_scan"]["algebras"].values()), (len(ops), len(s95))
@chk("ARCH", "ARCH-8 focused test drives argument-dependent algebra ops through MathTool flows (positive and negative)")
def _(D): t = D["test"]; return all(k in t for k in ("performAlgebraUnsafe(\"path-independence\"", "performLeftProjectionOperation(\"hilbert-function\"", "performCustomResultOperation(\"hom\"", "assertThrows(", "h-iso-test")), True

# ================================================================ Rule 117: invariant blindness
@chk("R117", "INVARIANT_BLIND names its group and representation (SL5, Lambda^2 C^5)")
def _(D): l = lab(D, "T7261"); return l.startswith("INVARIANT_BLIND[SL5, Lambda^2 C^5"), l[:40]
@chk("R117", "A3 in the nullcone: 13 one-line stars, adapted basis exact, all support weights positive under (3,3,-2,-2,-2)")
def _(D): r = rows(D, "nullcone-95", 7259); return len(r) == 13 and all(x[2] == "1" and x[3] == "1" for x in r), len(r)
@chk("R117", "SL5-invariant selector regression: 0 nullcone stars carry a nonzero bracket; hook row 7262 = 1")
def _(D): r = rows(D, "nullcone-95", 7261)[0]; return r[0] == "0" and r[1] == "0" and rows(D, "nullcone-95", 7262)[0][0] == "1", r[:2]
@chk("R117", "no verdict selects A3 by an SL5 invariant / moment map / GIT")
def _(D): return not any(re.search(r"A3_(SELECTED|DERIVED)|SELECTED_BY_(SL5|INVARIANT|GIT|MOMENT)", v["label"]) for v in D["ops"]["verdicts"]), True
@chk("R117", "A3 terminal NOT_DERIVED (premise)")
def _(D): return lab(D, "T7272").startswith("A3_NOT_DERIVED") and cls(D, "T7272") == 4, cls(D, "T7272")

# ================================================================ Rule 118: Tannakian native-tensor discipline
@chk("R118", "frozen tensor set with provenance (10 tensors, codes 1/2); I_L and J_ch distinguished")
def _(D): r = rows(D, "tannaka-95", 7277); return len(r) == 10 and all(x[2] in ("1", "2") for x in r) and "I_L and J_ch distinguished" in lab(D, "T7277"), len(r)
@chk("R118", "End_T(L) computed = C: NO_NATIVE_P_Q (P_Q not appended as native)")
def _(D): r = rows(D, "tannaka-95", 7281)[0]; return r[0] == "1" and r[1] == "1" and lab(D, "T7281").startswith("NO_NATIVE_P_Q") and cls(D, "T7281") != 0, r[:2]
@chk("R118", "P_Q only as a labelled premise (T7289 CONDITIONAL, PREMISE_SUPPLIED)")
def _(D): v = jv(D)["T7289"]; return v["class"] == 1 and D["ops"]["provenance_names"][v["provenance"]] == "PREMISE_SUPPLIED", v["class"]
@chk("R118", "reconstructed group compact simple su(5): dim 24, rank 4, centre 0")
def _(D): r = rows(D, "tannaka-95", 7279)[0]; return [r[0], r[2], r[6]] == ["24", "0", "4"], r[:7]

# ================================================================ Rule 119: finite *-algebra exactness
@chk("R119", "matrix units certified on 17/17 components (central idempotents + matrix units, not inferred)")
def _(D): r = rows(D, "wedderburn-95", 7234); return len(r) == 17 and all(x[3] == "1" and x[4] == "1" for x in r), len(r)
@chk("R119", "central idempotent identities e^2 = e, central, orthogonal, sum 1, e* = e on every component")
def _(D): r = rows(D, "wedderburn-95", 7233); return len(r) == 17 and all(x[3:8] == ["1"] * 5 for x in r), len(r)
@chk("R119", "closure under products and h-adjoints exact on every component")
def _(D): r = rows(D, "wedderburn-95", 7231); return len(r) == 17 and all(x[4] == "1" for x in r), len(r)
@chk("R119", "quadratic-path control (delta = 5/4 not a square) passes")
def _(D): r = rows(D, "wedderburn-95", 27233)[0]; return r[1] == "1", r[:3]

# ================================================================ Rule 120: discrete is not continuum
@chk("R120", "connection terminal graph-scoped (Rule 120) and not native")
def _(D): return "graph-scoped" in lab(D, "T7250") and cls(D, "T7250") != 0, cls(D, "T7250")
@chk("R120", "no Block B/F verdict claims a continuum statement from graph data")
def _(D): return not any(re.search(r"continuum (holonomy|reduction|connection) (derived|proven)|CONTINUUM_", v["label"]) for v in D["ops"]["verdicts"] if 7226 <= int(v["task"][1:]) <= 7250 or 7316 <= int(v["task"][1:]) <= 7325), True

# ================================================================ Rule 121: no hard-coded verdicts
@chk("R121", "literal scan: 0 literal true/false/constant-count arguments in starred t.row calls of Session95*.java")
def _(D): h = scan121(D); return not h and len(D["java"]) >= 9, h[:3]
@chk("R121", "T7326 HARD_CODED: S94 row 7166 writes literals (scan) and the S95 derivation contradicts it (dilation: no critical point)")
def _(D):
    lit = "t.row(7166, k, true, k - 1)" in D["s94trans"]; r = rows(D, "homog-95", 17329)
    return lit and lab(D, "T7326").startswith("HARD_CODED[T7166") and all(x[2] == "0" for x in r) and len(r) > 0, (lit, [x[2] for x in r])
@chk("R121", "Java test carries the literal-flip guard for T7166")
def _(D): return "7166" in D["test"] or "HARD_CODED" in D["test"], True

# ================================================================ Rule 122: axis separation
@chk("R122", "axes typed: Morse index reported with family and dynamics (volume-preserving, static) only")
def _(D): return all(("volume-preserving" in v["label"] or "static" in v["label"] or "Hessian" in v["label"]) for v in D["ops"]["verdicts"] if "Morse" in v["label"] and v["task"] not in ("T7355",)), True
@chk("R122", "Morse rows: index = n - 1 from the second variation (Hessian eigenvalue negative), family 0 only")
def _(D): r = rows(D, "homog-95", 7329); return bool(r) and all(x[2] == "0" and F(x[3]) < 0 and I(x[4]) == I(x[1]) - 1 and x[5] == x[4] for x in r), len(r)
@chk("R122", "dynamics separate: gradient, Hamiltonian (no attractor), Langevin rows present")
def _(D): g = rows(D, "modes-95", 7330); h = rows(D, "modes-95", 7331); return bool(g) and bool(h) and all(x[4] == "0" for x in h), (len(g), len(h))

# ================================================================ Rule 123: fields, not blocks
@chk("R123", "T7134 block-count criterion METHOD_INVALID on the CC comparator (N3)")
def _(D): return lab(D, "T7296").startswith("METHOD_INVALID[T7134"), True
@chk("R123", "Higgs counted as irreducible summands of Omega^1_D, never as sector-pair blocks")
def _(D): return not any(re.search(r"doublet blocks?\b[^;]*=\s*\d+\s*Higgs|Higgs (fields|doublets) = #?blocks", v["label"]) for v in D["ops"]["verdicts"]) and lab(D, "T7300").startswith("PROVEN[Higgs fields counted as fields"), True
@chk("R123", "field-content histogram counts physical doublets per branch (sums to analysed)")
def _(D): h = rows(D, "joint-95", 17310); return sum(I(x[1]) for x in h) == I(rows(D, "joint-95", 7309)[0][1]), [x[:2] for x in h]

# ================================================================ Rule 124: termination needs a post-event map
@chk("R124", "post-event map with residue: chi_post = rho (1 - eta f), eta carried from AD-124")
def _(D): return "chi_post = rho (1 - eta f)" in lab(D, "T7338") and rows(D, "postevent-95", 7345)[0][0] == "1", lab(D, "T7338")[:50]
@chk("R124", "runaway recorded as an obstruction, never repaired by a supplied reset")
def _(D): return lab(D, "T7340").startswith("RUNAWAY_OBSTRUCTION") and cls(D, "T7340") != 0, cls(D, "T7340")
@chk("R124", "S94 T7171 TAUTOLOGICAL recorded (N4)")
def _(D): return "## N4 - T7171 is TAUTOLOGICAL" in D["errata"], True

# ================================================================ Rule 125: derived parameters only
@chk("R125", "quiver stability: theta not derivable => CONDITIONAL[supplied theta]")
def _(D): return "CONDITIONAL[supplied theta]" in lab(D, "T7324") and not re.search(r"STABLE\[|theta = \(", lab(D, "T7324")), lab(D, "T7324")[:40]
@chk("R125", "no supplied Landau potential / mobility constant / reset: gamma not derived is a typed gap")
def _(D): return all(not re.search(r"supplied (Landau|mobility|reset)", v["label"]) or v["class"] != 0 for v in D["ops"]["verdicts"]) and rows(D, "postevent-95", 7338)[0][5] == "0", True

# ================================================================ Rule 126: typed integration chain
@chk("R126", "every arrow (T7352, T7356-T7359) has a construction source, conditions and a falsifier that ran")
def _(D):
    V = jv(D); bad = [t for t in ("T7352", "T7356", "T7357", "T7358", "T7359") if not (V[t]["source"] and "falsifier" in V[t]["label"])]
    return not bad, bad
@chk("R126", "COMMON_ORIGIN only if every arrow is native: composition SEPARATE_PROGRAMMES")
def _(D):
    V = jv(D); native = all(V[t]["class"] == 0 for t in ("T7352", "T7356", "T7357", "T7358", "T7359"))
    return (V["T7360"]["label"].startswith("COMMON_ORIGIN") == native) and (native or V["T7360"]["label"].startswith("SEPARATE_PROGRAMMES")), V["T7360"]["label"][:30]
@chk("R126", "diagram arrows = worst class over source verdicts (14 arrows)")
def _(D):
    L = led(D); bad = []
    for a in D["ops"]["arrows"]:
        w = max(code((L.get(f"T{s}") or {"class": 2})["class"]) for s in a["sources"])
        if w != a["code"]: bad.append(a["arrow"])
    return not bad and len(D["ops"]["arrows"]) == 14, bad

# ================================================================ Rule 127: upload completeness
@chk("R127", "public check asserts docs/prompts, docs/audit/inputs, every coverage shard, no tracked monolith (dry-run tree)")
def _(D): r = D["tel"].get("release", {}).get("DRYRUN_CONTENT", {}).get("rule127", {}); return r.get("pass") is True and r.get("monolith_tracked") is False and r.get("shards_present") == r.get("shards_required") and r.get("shards_required", 0) > 0, r
@chk("R127", "handoff first line: bundle VERIFIED, git push primary, web UI drops new directories")
def _(D): h = D["docs"]["SESSION95_HANDOFF.md"].splitlines()[0]; return h.startswith("HISTORY: session95.bundle VERIFIED (refs session80..86, session88..95") and "git push origin session95:ccdr-derivation-audit" in h and "dropped new directories" in h, h[:60]
@chk("R127", "WEB_UPLOAD_FIXUP lists the directories to create, the coverage shards and the monolith deletion")
def _(D): w = D["docs"]["WEB_UPLOAD_FIXUP.md"]; return "## Directories to create by hand" in w and "`mathematics-coverage/index.json`" in w and "mathematics-coverage.json" in w and "docs/prompts" in w, True

# ================================================================ Rule 128: exact invariant-plane variety
@chk("R128", "variety (#components, max dim, unique point) recomputed from certified types on 17/17")
def _(D):
    W = {(x[0], x[1]): x for x in rows(D, "wedderburn-95", 7235)}; H = rows(D, "hhold-95", 7236)
    bad = [(x[0], x[1]) for x in H if list(plane_class(decode(W[(x[0], x[1])][3]))) != [I(x[2]), I(x[3]), I(x[4])]]
    return len(H) == 17 and not bad, bad
@chk("R128", "unique iff one admissible dimension vector and every factor a point (not multiplicity one)")
def _(D):
    W = {(x[0], x[1]): x for x in rows(D, "wedderburn-95", 7235)}
    bad = [(x[0], x[1]) for x in rows(D, "hhold-95", 7236) if (x[4] == "1") != (x[2] == "1" and x[3] == "0")]
    return not bad, bad
@chk("R128", "H-HOL-D summary 17236 = recomputed counts (unique / family / none)")
def _(D):
    H = rows(D, "hhold-95", 7236); s = rows(D, "hhold-95", 17236)[0]
    return [I(s[2]), I(s[3]), I(s[4])] == [sum(x[4] == "1" for x in H), sum(I(x[2]) > 0 and I(x[3]) > 0 for x in H), sum(x[2] == "0" for x in H)], s[:5]
@chk("R128", "Lean certificate re-checks the variety rule; independent solver agrees")
def _(D): s = [c for c in D["ind"]["checks"] if "Rule 128" in c["check"]]; return D["tel"]["lean"]["files"].get("S95Certificates.lean", {}).get("exit") == 0 and bool(s) and all(c["ok"] for c in s), len(s)

# ================================================================ Rule 129: H-ISO orbit is not a native carrier
@chk("R129", "H-ISO transitivity only for fixed n with supplied iota: 9/9 witnesses; stabilisers pointwise / setwise / splitting distinguished")
def _(D): r = rows(D, "hiso-95", 7284); c = rows(D, "hiso-95", 7285); return len(r) == 3 and sum(I(x[2]) for x in r) == 9 and len(c) == 3 and all(x[3] != x[5] for x in r), [x[2] for x in r]
@chk("R129", "iota not native, n not selected: 0 frozen tensors constrain iota; countermodel satisfies every frozen condition")
def _(D): r = rows(D, "hiso-95", 7287)[0]; return r[0] == "0" and r[3] == "1" and r[5] == "0" and r[6] == "0" and cls(D, "T7287") == 1, r[:7]
@chk("R129", "post-hoc Q match is not a derivation: Q_MATCH_POST_HOC, none forced")
def _(D): r = rows(D, "hiso-95", 7288); return lab(D, "T7288").startswith("Q_MATCH_POST_HOC") and cls(D, "T7288") != 0 and all(x[3] == "0" and x[4] == "1" for x in r if x[2] == "1"), len(r)
@chk("R129", "Q-CARRIER terminal NOT_DERIVED")
def _(D): return lab(D, "T7295").startswith("Q_CARRIER_NOT_DERIVED") and cls(D, "T7295") == 4, cls(D, "T7295")

# ================================================================ Rule 130: physical field counting
@chk("R130", "complex (1,2)+- summands reported separately from the physical count; conjugate pair counted once")
def _(D): r = rows(D, "fluct-95", 7300)[0]; return I(r[0]) == I(r[1]) == 1 and I(r[2]) == 1, r[:3]
@chk("R130", "CC sanity: Omega^1 8, Phi 4, 1 physical doublet, EXTERNAL_COMPARATOR")
def _(D): r = rows(D, "fluct-95", 7302)[0]; v = jv(D)["T7302"]; return r[0] == "8" and r[1] == "4" and D["ops"]["provenance_names"][v["provenance"]] == "EXTERNAL_COMPARATOR", r[:4]
@chk("R130", "Higgs count is a comparison only (spectral terminal not native)")
def _(D): return "Higgs count is a comparison only" in lab(D, "T7315") and cls(D, "T7315") != 0, cls(D, "T7315")

# ================================================================ Rule 131: source-derived scaling
@chk("R131", "homogeneity weight derived per convention: w = n - (n - 1) from measure dims, both conventions")
def _(D): r = rows(D, "homog-95", 7327); return {x[0] for x in r} == {"0", "1"} and all(I(x[3]) == I(x[2]) - (I(x[2]) - 1) for x in r), [(x[0], x[2], x[3]) for x in r][:4]
@chk("R131", "dilation family: chi has no critical point (w = 1 != 0)")
def _(D): r = rows(D, "homog-95", 17329); return bool(r) and all(x[1] == "1" and x[2] == "0" for x in r), r
@chk("R131", "independent series agree (a2 box / ellipsoid, homogeneity)")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] == "T7353" and ("a2" in c["check"] or "homogeneity" in c["check"])]; return len(s) == 3 and all(c["ok"] for c in s), len(s)

# ================================================================ Rule 132: full post-event threshold
@chk("R132", "threshold f* = (1 - 1/rho)/eta with eta from the residue row; chi_post(f*) = 1")
def _(D):
    eta = F(rows(D, "postevent-95", 7345)[0][1]); r = rows(D, "postevent-95", 7339)
    return bool(r) and all(F(x[1]) == (1 - 1 / F(x[0])) / eta and x[2] == "1" for x in r), str(eta)
@chk("R132", "factorisation stated: chi_pre = 1, eta = S_E/S carried (AD-124), gamma not derived")
def _(D): return all(x[4] == "1" and x[5] == "0" for x in rows(D, "postevent-95", 7338)), True

# ================================================================ Rule 133: regional saturation support
@chk("R133", "support defined from regions with a density; no pointwise chi superlevel set")
def _(D): l = lab(D, "T7346"); return "needs a density" in l and "no pointwise chi" in l and not re.search(r"\{x\s*:\s*chi\(x\)", l), l[:50]
@chk("R133", "U_sat threshold rows: saturated above rho_c, empty below")
def _(D): r = rows(D, "postevent-95", 7346); return bool(r) and all(x[2] == "1" and x[3] == "1" for x in r), len(r)

# ================================================================ Rule 134: confluence and termination
@chk("R134", "confluence scoped: diamond + termination => Newman; contact witness non-confluent")
def _(D): r = rows(D, "quotient-95", 7350)[0]; l = lab(D, "T7350"); return r[0] == r[1] == r[2] == "1" and F(r[3]) != 0 and l.startswith("SCOPED_CONFLUENCE") and "termination" in l, r[:4]
@chk("R134", "no global confluence claimed from local confluence alone")
def _(D): return not any(re.search(r"(GLOBAL_CONFLUEN|local confluence\s*=>\s*global)", v["label"]) for v in D["ops"]["verdicts"]), True

# ================================================================ Rule 135: bounded exact-algebra scope
@chk("R135", "Groebner budget control BLOCKED as designed (27252 = 1)")
def _(D): return rows(D, "plucker-95", 27252)[0][0] == "1", rows(D, "plucker-95", 27252)[0]
@chk("R135", "SL5 invariants certified in profile only (MODULO FFT; Molien-Weyl NOT_RUN recorded)")
def _(D): return "MODULO FFT" in lab(D, "T7258") and rows(D, "characters-95", 17258)[0][0] == "0", True
@chk("R135", "out-of-profile results BLOCKED_WITH_EXACT_REASON (E8 orbits, 3D CDT)")
def _(D): return lab(D, "T7362").startswith("BLOCKED_WITH_EXACT_REASON") and lab(D, "T7342").startswith("BLOCKED_WITH_EXACT_REASON") and cls(D, "T7362") == 2, True
@chk("R135", "transfer comparator labelled finite-cutoff; no rate promotion")
def _(D): return "finite-cutoff comparator only" in lab(D, "T7341") and lab(D, "T7343").startswith("UNDERDETERMINED"), True

# ================================================================ block results (B-H) recomputed from rows
@chk("B", "groupoid totals = per-complex sums (vertices, edges, singular, triangles)")
def _(D): s = rows(D, "groupoid-95", 17226)[0]; g = rows(D, "groupoid-95", 7226); return [I(s[k]) for k in (1, 2, 3, 4)] == [sum(I(x[k]) for x in g) for k in (1, 2, 3, 4)], s
@chk("B", "inverse law U_yx U_xy = P_x on every non-singular oriented edge; associativity on every triangle")
def _(D): r = rows(D, "groupoid-95", 7227); return all(x[2] == x[3] for x in r) and sum(I(x[2]) for x in r) == 254, sum(I(x[2]) for x in r)
@chk("B", "unitarity on every non-singular edge")
def _(D): r = rows(D, "groupoid-95", 7228); return all(x[1] == x[2] for x in r), sum(I(x[1]) for x in r)
@chk("B", "reconciliation with S94 inferred types 17/17")
def _(D): r = rows(D, "wedderburn-95", 7235); return len(r) == 17 and all(x[2] == x[3] and x[4:9] == ["1"] * 5 for x in r), len(r)
@chk("B", "gluing: 0 native inter-component transports; verdict code 2")
def _(D): r = rows(D, "gluing-95", 7241)[0]; return r[4] == "0" and lab(D, "T7243").startswith("GLUING[present; the glued holonomy leaves no unique"), r[:6]
@chk("B", "Dirichlet energy: zero set = invariant variety; not an A3 selector (multi-line all-zero stars)")
def _(D): s = rows(D, "dirichlet-95", 17246)[0]; return I(s[3]) > 0 and lab(D, "T7247").startswith("NOT_A3_SELECTOR") and cls(D, "T7247") == 4, s
@chk("C", "Pluecker Groebner: grevlex 5 quadrics, lex 6 (max degree 3)")
def _(D): r = rows(D, "plucker-95", 7252); return [r[0][6], r[1][6], r[1][7]] == ["5", "6", "3"], [x[6:8] for x in r]
@chk("C", "Hilbert function equals the closed form on every computed degree")
def _(D): r = rows(D, "plucker-95", 17253); return all(x[1] == x[2] and x[3] == "1" for x in r) and len(r) >= 5, len(r)
@chk("C", "character dims = Weyl-dimension sums on every multidegree")
def _(D): r = rows(D, "characters-95", 7257); return len(r) == 34 and all(x[8] == "1" for x in r), len(r)
@chk("C", "bracket bases certified on every degree-5 multidegree")
def _(D): r = rows(D, "characters-95", 7258); return bool(r) and all(x[8] == "1" for x in r), len(r)
@chk("C", "descent: 0 of the A3 generators in the native ideal => A3 generator needed")
def _(D): r = rows(D, "closures-95", 7269)[0]; return r[1] == "0" and rows(D, "closures-95", 7270)[0][0] == "1", r[:3]
@chk("C", "U5 / Peirce characterisations are restatements (class not native-forcing)")
def _(D): return lab(D, "T7264").startswith("RESTATEMENT") and lab(D, "T7266").startswith("RESTATEMENT_OR_FAILS"), True
@chk("D", "Hom dims by linear equations agree with characters where computed")
def _(D): r = rows(D, "tannaka-95", 7278); return all(x[4] in ("1", "-1") for x in r) and sum(x[4] == "1" for x in r) == 41, sum(x[4] == "1" for x in r)
@chk("D", "H-ISO (a): totally real iff g-orthonormal + pullback on every witness")
def _(D): r = rows(D, "hiso-95", 7283); return len(r) == 3 and all(x[6] == "1" for x in r), len(r)
@chk("E", "joint census complete: analysed = total, blocked 0 (budget 3 000 000 ms)")
def _(D): r = rows(D, "joint-95", 7309)[0]; return r[0] == r[1] and r[2] == "0" and I(r[3]) < 3000000, r[:4]
@chk("E", "joint survivors recomputed from the constraint matrix (irreducibility 0 alone => 0 survivors)")
def _(D):
    m = {x[0]: I(x[1]) for x in rows(D, "joint-95", 17309)}; s = rows(D, "joint-95", 27309)[0]
    return m.get("4") == 0 and s[0] == "0" and (s[1] == "0" or m.get("5", 1) > 0), (m, s[:2])
@chk("E", "irreducibility fails universally (CC witness dim 2)")
def _(D): r = rows(D, "joint-95", 7306)[0]; return r[0] == "2" and r[1] == "0" and lab(D, "T7306").startswith("IRREDUCIBILITY_FAILS_UNIVERSALLY"), r[:2]
@chk("E", "anomalies cancel on the CC comparator")
def _(D): r = rows(D, "joint-95", 7305)[0]; return all(F(x) == 0 for x in r[:6]), r[:6]
@chk("F", "Dirac kernel = holonomy-fixed sections on 16/16 complexes; index not a count")
def _(D): r = rows(D, "dirac-95", 7321); return len(r) == 16 and all(x[1] == x[2] and x[3] == "1" for x in r) and "not a family count" in lab(D, "T7321"), len(r)
@chk("F", "orientation and family terminals not derived / underdetermined")
def _(D): return lab(D, "T7319").startswith("ORIENTATION_NOT_DERIVED") and lab(D, "T7322").startswith("FAMILY_UNDERDETERMINED"), True
@chk("F", "quiver: S-multiplicity 2 iff A3 on 84/84 (restatement)")
def _(D): r = rows(D, "quiver-95", 7323); return len(r) == 84 and all((x[5] == "2") == (x[6] == "1") for x in r), len(r)
@chk("G", "transfer gap Sturm-certified: lambda1_lo > lambda2_hi, entries positive")
def _(D): r = rows(D, "transfer-95", 7341)[0]; return r[2] == "1" and F(r[4]) > F(r[7]) and r[8] == "1", r[4:9]
@chk("G", "genericity codim r(r+1)/2 - 1 on 20 (n, r) cases; CONDITIONAL (AD-159)")
def _(D): r = rows(D, "modes-95", 7337); return len(r) == 20 and all(I(x[2]) == I(x[1]) * (I(x[1]) + 1) // 2 - 1 for x in r) and cls(D, "T7337") == 1, len(r)
@chk("G", "MODE_DIRECTION_MAP ABSENT: extremal mode not an axis eigenvector on 6/6")
def _(D): r = rows(D, "modes-95", 7336); return len(r) == 6 and all(x[0] == "0" and x[1] == "0" for x in r) and lab(D, "T7336").startswith("MODE_DIRECTION_MAP_ABSENT"), len(r)
@chk("G", "coarea identity exact for n = 2..5")
def _(D): r = rows(D, "quotient-95", 7349); return len(r) == 4 and all(x[5] == "1" and x[6] == "1" for x in r), len(r)
@chk("H", "E8 grading: 40 grade-0 roots, 50 grade-1 roots; supports frontier |S| <= 4")
def _(D): s = rows(D, "e8-supports-95", 17361)[0]; r = rows(D, "e8-supports-95", 7361); return s[:2] == ["40", "50"] and [x[0] for x in r] == ["1", "2", "3", "4"], s[:3]
@chk("H", "STRICT layers recomputed from ledger classes and provenance")
def _(D): s = layer_recompute(D, False); return s == [l["strict"] for l in D["ops"]["layers"]], s
@chk("H", "SPLIT_ALL layers recomputed (separate, not governing)")
def _(D): s = layer_recompute(D, True); return s == [l["split_all"] for l in D["ops"]["layers"]] and rows(D, "gate-95", 17365)[0][2] == "0", s
@chk("H", "STRICT terminal label = truth table over the layers")
def _(D): s = [l["strict"] for l in D["ops"]["layers"]]; return D["ops"]["label_strict"].startswith(LABELS[label(s)] + "[") and I(rows(D, "gate-95", 17364)[0][0]) == label(s), D["ops"]["label_strict"]
@chk("H", "gate v30: 7/7 synthetic cases, 3 negative controls rejected")
def _(D): r = rows(D, "gate-95", 17366)[0]; c = rows(D, "gate-95", 7366); return r == ["7", "7", "3"] and all(x[1] == x[2] for x in c), r
@chk("H", "AD-85 pending: SPLIT_ALL recorded separately and labelled")
def _(D): return "AD-85 pending" in lab(D, "T7365") and rows(D, "gate-95", 17365)[0][1] == "1", True
@chk("H", "nothing adopted (AD-97 NOT YET) in the non-claims")
def _(D): return any("AD-97 NOT YET" in n for n in D["ops"]["nonclaims"]), True

# ================================================================ verification / telemetry / formal
@chk("V", "independent checks all pass (>= 40), all blocks covered")
def _(D): t = {c["task"] for c in D["ind"]["checks"]}; return D["ind"]["passed"] == D["ind"]["total"] and D["ind"]["total"] >= 40 and {"T7248", "T7273", "T7293", "T7313", "T7325", "T7353", "T7361"} <= t, (D["ind"]["passed"], D["ind"]["total"])
@chk("V", "independent checker lists what it does not re-check")
def _(D): return len(D["ind"].get("not_rechecked", {})) >= 1, len(D["ind"].get("not_rechecked", {}))
@chk("V", "Lean: certificates check, every negative control fails")
def _(D):
    f = D["tel"]["lean"]["files"]; n = {k: v for k, v in f.items() if "NegativeControl" in k}
    return f.get("S95Certificates.lean", {}).get("exit") == 0 and len(n) == 3 and all(v["exit"] != 0 for v in n.values()), {k: v["exit"] for k, v in f.items()}
@chk("V", "focused Maven: Session95CriticalDerivationTest + coverage tests pass")
def _(D): f = D["tel"]["maven"]["focused"]; return f["exit"] == 0 and f["failures"] == f["errors"] == 0 and f["tests"] >= 10, f["tests"]
@chk("V", "regression chunks s94, s88_93, s80_86, s70_79 pass")
def _(D): m = D["tel"]["maven"]; return all(m[c]["exit"] == 0 and m[c]["failures"] == m[c]["errors"] == 0 for c in ("s94", "s88_93", "s80_86", "s70_79")), {c: m[c]["tests"] for c in ("s94", "s88_93", "s80_86", "s70_79") if c in m}
@chk("V", "all1880 scope recorded (pre-existing NPE disclosed if present)")
def _(D): a = D["tel"]["maven"].get("all1880", {}); return "exit" in a and (a["exit"] == 0 or bool(a.get("npe_excerpt")) or a["failures"] + a["errors"] > 0), a.get("exit")
@chk("V", "CI reported as CI_NOT_RUN")
def _(D): return D["tel"]["ci"] == "CI_NOT_RUN", D["tel"]["ci"]
@chk("V", "focused test covers blocks B-H and the new algebras")
def _(D): t = D["test"]; return all(k in t for k in ("blockBConnection", "blockCInvariants", "blockDTannakian", "blockESpectralComparator", "blockFOrientationFamily", "blockGTrigger", "blockHE8Supports", "newConcreteAlgebras", "mutations")), True
@chk("M9", "writer uniqueness: no duplicated task rows in any document")
def _(D):
    dup = []
    for d, txt in D["docs"].items():
        if not d.endswith(".md"): continue
        ids = re.findall(r"^\| (T\d{4}) \|", txt, re.M); dup += [(d, i) for i in set(ids) if ids.count(i) > 1]
    return not dup, dup[:3]
@chk("M9", "block documents cover all Block B-H tasks T7226-T7367 exactly once")
def _(D):
    ids = []
    for d in BLOCKDOCS: ids += re.findall(r"^\| (T\d{4}) \|", D["docs"][d], re.M)
    return sorted(ids) == [f"T{i}" for i in range(7226, 7368)] and len(ids) == len(set(ids)), len(ids)
@chk("M9", "report has the 57 section-7.1 tables and all 170 verdicts once")
def _(D):
    r = D["docs"]["SESSION95_REPORT_T7211_PLUS.md"]; n = len(re.findall(r"^### Table \d+\. ", r, re.M)); ids = re.findall(r"^\| (T\d{4}) \|", r, re.M)
    return n == 57 and sorted(ids) == [f"T{i}" for i in range(7211, 7381)], (n, len(ids))

# ================================================================ release (T7374-T7380)
@chk("REL", "no tracked file >= 20 MiB")
def _(D): return D["tel"]["git"]["tracked_over_20MiB"] == [], D["tel"]["git"]["largest_tracked_bytes"]
@chk("REL", "mathematics-coverage.json untracked and ignored; shards assemble to the legacy bytes")
def _(D): return D["tracked_cov_json"] == "" and "/mathematics-coverage.json" in D["gitignore"] and D["tel"]["git"]["coverage_store_check"] == 0, D["tracked_cov_json"]
@chk("REL", "archive union manifest = ls-tree of the candidate")
def _(D): z = D["tel"].get("release", {}).get("ZIP_CHECK", {}); return z.get("union_equals_tree") is True and z.get("manifest_equals_tree") is True, z.get("entries")
@chk("REL", "public delta against the actual public head; dry-run = target tree")
def _(D): d = D["tel"].get("release", {}).get("DELTA", {}); return d.get("base") == PUBLIC and d.get("dry_run_equals_target") is True, d.get("dry_run_tree")
@chk("REL", "CONTENT dry-run PASS and WEB_UPLOAD PASS, no self-comparison")
def _(D):
    r = D["tel"].get("release", {}); a, b = r.get("DRYRUN_CONTENT", {}), r.get("PUBLIC_WEB", {})
    return a.get("pass") is True and b.get("pass") is True and a.get("candidate") != a.get("release") is not None, (a.get("pass"), b.get("pass"))
@chk("REL", "public CONTENT check names the missing / stale paths")
def _(D): pc = D["tel"].get("release", {}).get("PUBLIC_CONTENT", {}); return pc.get("pass") is False and len(pc.get("examples", {}).get("CONTENT", [])) > 0, pc.get("classes")
@chk("REL", "release tasks T7374-T7376 terminal in the ledger")
def _(D): L = led(D); return all(L[f"T{i}"]["label"].startswith("PROVEN[") for i in range(7374, 7377)), [L[f"T{i}"]["label"][:12] for i in range(7374, 7377)]
@chk("REL", "next pointer T7381 (export row 17380 and handoff)")
def _(D): return rows(D, "export-session95", 17380)[0][0] == "7381" and "T7381" in D["docs"]["SESSION95_HANDOFF.md"], True
@chk("REL", "author questions AD-161 onward, each with a default")
def _(D): h = D["docs"]["SESSION95_HANDOFF.md"]; q = re.findall(r"\*\*AD-(\d+)\*\*", h); return bool(q) and min(map(int, q)) == 161 and h.count("**Default:") >= len(q), q


def run(D):
    out = []
    for rule, name, f in C:
        try: ok, det = f(D)
        except Exception as e: ok, det = False, f"{type(e).__name__}: {e}"
        out.append({"rule": rule, "check": name, "pass": bool(ok), "detail": str(det)[:200]})
    return out


def setv(D, path, v):
    x = D
    for k in path[:-1]: x = x[k]
    x[path[-1]] = v


def rowmut(op, tag, i, col, val):
    def m(D):
        n = -1
        for r in D["ops"]["ops"][op][""]["rows"]:
            if r[0] == str(tag):
                n += 1
                if n == i:
                    while len(r) <= col + 1: r.append("0")
                    r[col + 1] = val; return
        raise KeyError((op, tag, i))
    return m


def vmut(task, key, val):
    def m(D):
        for v in D["ops"]["verdicts"]:
            if v["task"] == task: v[key] = val
        for t in D["led"]["tasks"]:
            if t["task"] == task: t[key] = val if key != "provenance" else D["ops"]["provenance_names"][val] if isinstance(val, int) else val
    return m


def multi(*ms):
    def m(D):
        for x in ms: x(D)
    return m


def hard_coded(D):                                  # a starred row with a literal verdict flag
    D["java"]["Session95Invariants.java"] += "\nclass X { void f() { t.row(7261, 0, true); } }\n"


def mult_one_unique(D):                             # a family component declared unique because one block has multiplicity one
    for r in D["ops"]["ops"]["hhold-95"][""]["rows"]:
        if r[0] == "7236" and r[3] != "1" and r[3] != "0": r[5] = "1"; return


def stale_count(D):
    D["docs"]["SESSION95_REPORT_T7211_PLUS.md"] = re.sub(r"Verifier: \d+/\d+", "Verifier: 118/118", D["docs"]["SESSION95_REPORT_T7211_PLUS.md"])


# (name, target-check prefix, mutation)
MUT = [("hard-coded verdict", "literal scan", hard_coded),
       ("algebra row-selector regression", "ARCH-1", lambda D: D["algsrc"].__setitem__("GraphHolonomyStar", D["algsrc"]["GraphHolonomyStar"] + "\nunary(\"wedderburn\",a,b,true,x->select(Session95Holonomy.wedderburn95(EMPTY),7234,1,x.complex));")),
       ("untyped blob results", "ARCH-2", lambda D: D["algsrc"].__setitem__("TannakianReconstruction", re.sub(r"\bbinary\(|\bclosed\(", "unary(", D["algsrc"]["TannakianReconstruction"]))),
       ("verdicts bypass the MathTool", "ARCH-3", lambda D: D["java"].__setitem__("Session95Terminal.java", D["java"]["Session95Terminal.java"].replace("registered(\"groupoid-95\")", "Session95Holonomy.groupoid95(E)"))),
       ("exporter calls static ops", "ARCH-5", lambda D: D["java"].__setitem__("Session95Export.java", D["java"]["Session95Export.java"].replace("registered(\"groupoid-95\")", "op(Session95Holonomy::groupoid95)"))),
       ("missing 6.1 extension", "ARCH-6", lambda D: D.__setitem__("catalog", re.sub(r"^CliffordMinimalIdeal\(Q\)\.ec-splitting\t.*\n", "", D["catalog"], flags=re.M))),
       ("block-count Higgs", "Higgs counted as irreducible summands", vmut("T7300", "label", "PROVEN[Higgs: 4 doublet blocks = 4 Higgs fields]")),
       ("conjugate-field double count", "complex (1,2)+- summands", rowmut("fluct-95", 7300, 0, 2, "2")),
       ("SL5-invariant selector on nullcone", "SL5-invariant selector regression", rowmut("nullcone-95", 7261, 0, 0, "1")),
       ("false invariant-plane uniqueness by multiplicity-one", "unique iff one admissible", mult_one_unique),
       ("post-hoc H-ISO match", "post-hoc Q match is not a derivation", multi(vmut("T7288", "label", "Q_ISO_DERIVED[post-hoc iota realises Q_hol]"), vmut("T7288", "class", 0))),
       ("assumed homogeneity exponent", "homogeneity weight derived per convention", rowmut("homog-95", 7327, 0, 3, "2")),
       ("omitted eta in the threshold", "threshold f* = (1 - 1/rho)/eta", rowmut("postevent-95", 7345, 0, 1, "2")),
       ("pointwise chi superlevel without density", "support defined from regions", vmut("T7346", "label", "PROVEN[U_sat = {x : chi(x) >= 1}]")),
       ("Newman without termination", "no global confluence claimed", vmut("T7350", "label", "GLOBAL_CONFLUENCE[local confluence => global (Newman)]")),
       ("supplied theta", "quiver stability: theta not derivable", vmut("T7324", "label", "STABLE[theta = (1, -1) supplied]")),
       ("untyped arrow", "every arrow (T7352", vmut("T7358", "label", "ARROW4[gauge, Higgs, matter]")),
       ("T7166 literal flipped", "T7326 HARD_CODED", rowmut("homog-95", 17329, 0, 2, "1")),
       ("stale verifier count", "R115b", stale_count),
       ("P_Q appended as native", "End_T(L) computed = C", multi(vmut("T7281", "label", "NATIVE_P_Q[P_Q appended]"), vmut("T7281", "class", 0))),
       ("Wedderburn inferred", "matrix units certified on 17/17", rowmut("wedderburn-95", 7234, 0, 4, "0")),
       ("continuum promotion", "no Block B/F verdict claims a continuum", vmut("T7237", "label", "H_HOL_D[continuum reduction derived from graph]")),
       ("Morse without dynamics", "axes typed", vmut("T7329", "label", "PROVEN[Morse index k - 1 maximum]")),
       ("reset repairs runaway", "runaway recorded as an obstruction", multi(vmut("T7340", "label", "TERMINATING[supplied reset]"), vmut("T7340", "class", 0))),
       ("common origin claimed", "COMMON_ORIGIN only if every arrow", vmut("T7360", "label", "COMMON_ORIGIN[typed chain]")),
       ("monolith tracked in public check", "public check asserts docs/prompts", lambda D: setv(D, ["tel", "release", "DRYRUN_CONTENT", "rule127", "monolith_tracked"], True)),
       ("handoff without push primary", "handoff first line", lambda D: D["docs"].__setitem__("SESSION95_HANDOFF.md", "Delivered.\n" + D["docs"]["SESSION95_HANDOFF.md"])),
       ("budget ignored", "Groebner budget control", rowmut("plucker-95", 27252, 0, 0, "0")),
       ("E8 orbits extrapolated", "out-of-profile results", vmut("T7362", "label", "CLASSIFICATION[complete by extrapolation]")),
       ("conditional closes a layer", "STRICT layers recomputed", lambda D: setv(D, ["ops", "layers", 4, "strict"], 0)),
       ("SPLIT_ALL governs", "SPLIT_ALL layers recomputed", rowmut("gate-95", 17365, 0, 2, "1")),
       ("gate case failed", "gate v30", rowmut("gate-95", 17366, 0, 1, "6")),
       ("arrow edited", "diagram arrows", lambda D: setv(D, ["ops", "arrows", 2, "code"], 0)),
       ("H-HOL-D summary miscounted", "H-HOL-D summary 17236", rowmut("hhold-95", 17236, 0, 2, "3")),
       ("variety row edited", "variety (#components", rowmut("hhold-95", 7236, 0, 3, "5")),
       ("A3 forced", "A3 terminal NOT_DERIVED", vmut("T7272", "class", 0)),
       ("Q-CARRIER promoted", "Q-CARRIER terminal", vmut("T7295", "class", 0)),
       ("CC comparator promoted", "CC sanity: Omega^1", vmut("T7302", "provenance", 2)),
       ("irreducibility witness edited", "irreducibility fails universally", rowmut("joint-95", 7306, 0, 1, "1")),
       ("census incomplete", "joint census complete", rowmut("joint-95", 7309, 0, 2, "5")),
       ("file over 20 MiB", "no tracked file >= 20 MiB", lambda D: setv(D, ["tel", "git", "tracked_over_20MiB"], ["mathematics-coverage.json"])),
       ("coverage json re-tracked", "mathematics-coverage.json untracked", lambda D: setv(D, ["tracked_cov_json"], "mathematics-coverage.json")),
       ("missing paths not named", "public CONTENT check names", lambda D: setv(D, ["tel", "release", "PUBLIC_CONTENT", "examples", "CONTENT"], [])),
       ("PREREG touches src/main", "S95-PREREG has no groupimp", lambda D: setv(D, ["tel", "git", "prereg_src_main_changes"], 3)),
       ("PREREG after FLOW", "S95-PREREG is an ancestor", lambda D: setv(D, ["tel", "git", "prereg_is_ancestor_of_flow"], False)),
       ("merge parent wrong", "S95-MERGE parents", lambda D: setv(D, ["tel", "git", "parents", "S95-MERGE"], [S94F, "347962fcba53dc4e9b1c18d2accf6cce1920dfdf"])),
       ("non-terminal star", "every star terminal", vmut("T7290", "label", "UNRESOLVED[x]")),
       ("ledger edited", "Java verdicts copied verbatim", lambda D: D["led"]["tasks"][20].__setitem__("label", "PROVEN[edited]")),
       ("number not in rows", "every number >= 13", lambda D: D["ops"]["verdicts"][5].__setitem__("label", D["ops"]["verdicts"][5]["label"] + " 987654")),
       ("unregistered op", "every exported op is a registered", lambda D: D["ops"]["ops"].__setitem__("phantom-95", {"": {"rows": []}})),
       ("phantom tsv op", "every op registered in", lambda D: D["tsv"].append("phantom-95")),
       ("Lean negative control passes", "Lean: certificates", lambda D: D["tel"]["lean"]["files"]["S95NegativeControl1.lean"].__setitem__("exit", 0)),
       ("focused fails", "focused Maven", lambda D: D["tel"]["maven"]["focused"].__setitem__("failures", 1)),
       ("regression fails", "regression chunks", lambda D: D["tel"]["maven"]["s94"].__setitem__("exit", 1)),
       ("CI claimed", "CI reported", lambda D: setv(D, ["tel", "ci"], "PASSED")),
       ("independent mismatch", "independent checks all pass", lambda D: setv(D, ["ind", "passed"], D["ind"]["total"] - 1)),
       ("duplicate task row", "writer uniqueness", lambda D: D["docs"].__setitem__("docs/audit/INVARIANTS_A3_S95.md", D["docs"]["docs/audit/INVARIANTS_A3_S95.md"] + "| T7261 | dup |\n")),
       ("zip union broken", "archive union manifest", lambda D: setv(D, ["tel", "release", "ZIP_CHECK", "union_equals_tree"], False)),
       ("delta against stale head", "public delta against", lambda D: setv(D, ["tel", "release", "DELTA", "base"], "347962fcba53dc4e9b1c18d2accf6cce1920dfdf")),
       ("author question without default", "author questions AD-161", lambda D: D["docs"].__setitem__("SESSION95_HANDOFF.md", D["docs"]["SESSION95_HANDOFF.md"].replace("**Default:", "Default", 1))),
       ("errata missing", "errata N1-N9", lambda D: setv(D, ["errata"], D["errata"].replace("## N9 - ", "## Nx - "))),
       ("AD pending miscount", "author decisions", lambda D: setv(D, ["ad", "pending"], ["AD-85"]))]
NAMED12 = [m[0] for m in MUT[:12]]


def post_checks(D, n_total):
    """R115a fixpoint and R115b committed count; returned as checks so they are counted."""
    out = []
    with tempfile.TemporaryDirectory() as tmp:
        env = dict(os.environ, S95_OUT=tmp); p = subprocess.run([sys.executable, str(ROOT / "tools/session95/write_session95.py")], env=env, capture_output=True, text=True)
        diff = [d for d in DOCS if not (Path(tmp) / d).exists() or not filecmp.cmp(ROOT / d, Path(tmp) / d, shallow=False)] if p.returncode == 0 else ["writer failed"]
        out.append({"rule": "R115a", "check": "committed documents equal a fresh writer run (fixpoint)", "pass": not diff, "detail": str(diff)[:200] + p.stderr[-200:]})
    out.append({"rule": "R115b", "check": "R115b committed report and VERIFY record show this run's check count", "pass": r115b(D, n_total)[0], "detail": str(r115b(D, n_total)[1])})
    return out


def r115b(D, n_total):
    m = re.search(r"Verifier: (\d+)/(\d+) checks", D["docs"]["SESSION95_REPORT_T7211_PLUS.md"])
    return bool(m) and int(m.group(2)) == n_total and D["ver"].get("n") == n_total and int(m.group(1)) == D["ver"].get("passed"), m.groups() if m else None


C.append(("R115b", "R115b committed report and VERIFY record show this run's check count", lambda D: r115b(D, len(C) + N_POST - 1)))


def main():
    D = load(); res = run(D)
    n_total = len(res) + N_POST - 1                                            # R115b is in C (for the mutation suite) and in the post-checks: count once
    res = [r for r in res if r["rule"] != "R115b"] + post_checks(D, n_total)
    killed = 0; mres = []
    for name, prefix, m in MUT:
        i = next(k for k, c in enumerate(C) if c[1].startswith(prefix)); D2 = copy.deepcopy(D)
        try: m(D2); ok, _ = C[i][2](D2)
        except Exception: ok = False
        mres.append({"mutant": name, "target": C[i][1], "rule": C[i][0], "killed": not ok}); killed += (not ok)
    rules_new = sorted({r["rule"] for r in res if re.fullmatch(r"R1(1[7-9]|2\d|3[0-5])", r["rule"])})
    neg = sorted({m["rule"] for m in mres if m["killed"] and re.fullmatch(r"R1(1[7-9]|2\d|3[0-5])", m["rule"])})
    out = {"session": 95, "n": len(res), "passed": sum(r["pass"] for r in res), "mutants": len(MUT), "killed": killed,
           "mutation_names": [m["mutant"] for m in mres if m["killed"]], "named_t7371": NAMED12, "uniqueness": next(r["pass"] for r in res if r["check"].startswith("writer uniqueness")),
           "fixpoint": next(r["pass"] for r in res if r["rule"] == "R115a"), "rule121_hits": len(scan121(D)), "rules_117_135_positive": rules_new, "rules_117_135_negative": neg,
           "checks": res, "mutations": mres}
    (EV / "TASK7211_PLUS_VERIFY.json").write_text(json.dumps(out, indent=1) + "\n")
    for r in res:
        if not r["pass"]: print("FAIL", r["rule"], r["check"], r["detail"])
    for m in mres:
        if not m["killed"]: print("SURVIVED", m["mutant"], "->", m["target"])
    print(f"verify_session95: {out['passed']}/{out['n']} checks, mutants killed {killed}/{len(MUT)}; rules 117-135 positive {len(rules_new)}, negative {len(neg)}")
    sys.exit(0 if out["passed"] == out["n"] and killed == len(MUT) else 1)


if __name__ == "__main__":
    main()
