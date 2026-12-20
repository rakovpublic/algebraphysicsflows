#!/usr/bin/env python3
"""Session 96 verifier (T7387, T7549). Reads JSON evidence (OPS_ROWS, TASK_LEDGER, TASK_PLAN, NARRATIVE_MAP, TELEMETRY, CHECK_INDEPENDENT, preregistration, AUTHOR_DECISIONS_S96,
RULEBOOK_S96, CORRECTIONS_S96), the registration sources (ops96.tsv, CCDRFinitePathSession96Operations.java, CCDRFinitePathAlgebra.java, DAOModuleFlow.java, concrete-catalog.tsv,
mathematics-coverage/ shards), the Session 96 Java sources (Rule 121 literal scan, Rule 146 architecture scan), the focused test, the generated documents and git facts.
Every check is a function of the loaded data D; the mutation suite perturbs a copy of D and requires the targeted check to fail. Rules 55-135 are carried as regressions through
the ledger / layer / provenance checks; Rules 136-146 each have positive checks and killed mutants (negative tests). Post-checks: R115a committed documents = fresh writer run
(fixpoint), R115b the committed report and VERIFY record show the verifier count of this run. Writes docs/audit/evidence/session96/TASK7381_PLUS_VERIFY.json (deterministic: no clocks)."""
import json, copy, os, re, subprocess, sys, tempfile, filecmp
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools/session96"))
import rule121_scan as R121                                                     # noqa: E402

EV = ROOT / "docs/audit/evidence/session96"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
PUBLIC = "54c554d083dc91f164cac0b6f8b5091051401801"; S95F2 = "8bc660c5860e951c4042d91070f4a6a26eabc699"
DOCS = ["SESSION96_REPORT_T7381_PLUS.md", "SESSION96_HANDOFF.md", "WEB_UPLOAD_FIXUP_S96.md", "docs/audit/SST96_LAYERED_STRUCTURAL_THEOREM.md", "docs/audit/PROVENANCE_S96.md",
        "docs/audit/DEPENDENCY_DIAGRAM_S96.md", "docs/audit/TASK7381_PLUS_TYPED_GRAPH.json", "docs/audit/evidence/session96/TASK7381_PLUS_TASK_LEDGER.json",
        "docs/audit/evidence/session96/TASK7381_PLUS_NARRATIVE_MAP.json"]
JDIR = ROOT / "groupimp/src/main/java/mathematics/jordan"
N_POST = 2
S96_CLASSES = ("Session96Base", "Session96Fold", "Session96Q", "Session96Kempf", "Session96Comparator", "Session96Chirality", "Session96E8", "Session96Terminal", "Session96Export", "OccupancyTensor", "FoldDirection")


def load():
    rd = lambda p: (ROOT / p).read_text() if (ROOT / p).exists() else ""
    cov = set()
    for p in sorted((ROOT / "mathematics-coverage").glob("concepts-*.json")):
        d = json.loads(p.read_text()); cov |= {c["id"] for c in (d if isinstance(d, list) else d.get("concepts", []))}
    D = {"ops": J(EV / "TASK7381_PLUS_OPS_ROWS.json"), "led": J(EV / "TASK7381_PLUS_TASK_LEDGER.json"), "plan": J(EV / "preregistration/TASK_PLAN_S96.json"),
         "narr": J(EV / "TASK7381_PLUS_NARRATIVE_MAP.json"), "tel": J(EV / "TASK7381_PLUS_TELEMETRY.json"), "ind": J(EV / "TASK7381_PLUS_CHECK_INDEPENDENT.json"),
         "ver": J(EV / "TASK7381_PLUS_VERIFY.json"), "pr": {p.stem: J(p) for p in sorted((EV / "preregistration").glob("*.json"))},
         "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S96.json"), "rb": J(ROOT / "docs/audit/RULEBOOK_S96.json"), "corr": rd("docs/audit/CORRECTIONS_S96.md"),
         "tsv": [l.split("\t")[0] for l in rd("tools/session96/ops96.tsv").splitlines() if l.strip() and not l.startswith("#")],
         "regsrc": rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession96Operations.java"), "alg": rd("groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java"),
         "box": rd("groupimp/src/main/java/mathematics/topology/CCDRBoxFoldGeometry.java"),
         "flow": rd("groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java"), "catalog": rd("groupimp/src/test/resources/mathematics/concrete-catalog.tsv"), "coverage": cov,
         "docs": {d: rd(d) for d in DOCS}, "test": rd("groupimp/src/test/java/mathematics/jordan/Session96CriticalDerivationTest.java"),
         "java": {f"{c}.java": rd(f"groupimp/src/main/java/mathematics/jordan/{c}.java") for c in S96_CLASSES},
         "gitignore": rd(".gitignore"), "gitattributes": rd(".gitattributes"), "prompt": rd("docs/prompts/SESSION96_PROMPT_T7381-T7550.md"), "input95": rd("docs/audit/inputs/Session95_audit.md"),
         "typed_graph": J(ROOT / "docs/audit/TASK7381_PLUS_TYPED_GRAPH.json"),
         "tracked": subprocess.run(["git", "ls-files", "mathematics-coverage.json", "pax_global_header"], cwd=ROOT, capture_output=True, text=True).stdout.split()}
    D["prereg_tree"] = subprocess.run(["git", "ls-tree", "-r", "--name-only", "S96-PREREG"], cwd=ROOT, capture_output=True, text=True).stdout.split()
    return D


def rows(D, op, tag): return [r[1:] for r in D["ops"]["ops"][op][""]["rows"] if r[0] == str(tag)]
def cell(r, c): return r[c] if c < len(r) else "0"
I = lambda x: int(F(x))
led = lambda D: {t["task"]: t for t in D["led"]["tasks"]}
code = lambda c: 0 if c == 0 else 1 if c == 1 else 2
def jv(D): return {v["task"]: v for v in D["ops"]["verdicts"]}
def gate_label(ls): return 3 if max(ls) == 3 else 0 if max(ls) == 0 else 1 if max(ls) == 1 else 2
LABELS = ["SM_STRUCT_DERIVED_OVER[I96]", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_OBSTRUCTED"]
S93L = {t["task"]: t for t in J(ROOT / "docs/audit/evidence/session93/TASK6871_PLUS_TASK_LEDGER.json").get("tasks", [])}
WEAK_NAMES = {"PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION", "DECLARED", "USER_DECISION", "SOURCE_CONDITIONAL"}


def src_task(D, s): return led(D).get(f"T{s}") or S93L.get(f"T{s}")


def layer_recompute(D, split):
    out = []
    for lay in D["ops"]["layers"]:
        cs = []
        for s in lay["sources"]:
            t = src_task(D, s); c = 2 if t is None else code(t["class"]); p = None if t is None else t["provenance"]
            if split and p in ("PREMISE_SUPPLIED", "EXPLICIT_USER_DECISION", "USER_DECISION"): c = min(c, 1)
            cs.append(c)
        out.append(max(cs))
    return out


def scan121(D):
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


STATIC_OP = re.compile(r"Session96[A-Za-z]*\.[a-z][A-Za-z0-9]*96\(|Session96E8\.(enumerate|independent|carrier)\(")
C = []
def chk(rule, name):
    def deco(f): C.append((rule, name, f)); return f
    return deco
def lab(D, t): return jv(D)[t]["label"]
def cls(D, t): return jv(D)[t]["class"]
def prov(D, t): return D["ops"]["provenance_names"][jv(D)[t]["provenance"]]


# ================================================================ Rule 55 / ledger / star discipline (carried)
@chk("R55", "ledger: exactly 170 tasks T7381-T7550 in order")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return ids == [f"T{i}" for i in range(7381, 7551)], len(ids)
@chk("R55", "ledger stars = plan stars = 170")
def _(D): return {t["task"] for t in D["led"]["tasks"] if t["star"]} == {t["task"] for t in D["plan"]["tasks"] if t["star"]} and D["plan"]["stars"] == 170, D["plan"]["stars"]
@chk("R55", "every star terminal (no UNRESOLVED/NOT_RUN/NOT_MET/PENDING/NOT_YET)")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["star"] and re.match(r"(UNRESOLVED|NOT_RUN|NOT_MET|PENDING|NOT_YET)", t["label"])]; return not bad and D["led"]["rule55_violations"] == [], bad
@chk("R55", "every task has a label and a source")
def _(D): return all(t["label"] and t["source"] and t["source"] != "none" for t in D["led"]["tasks"]), sum(1 for t in D["led"]["tasks"] if t["source"] == "none")
@chk("R55", "Java verdicts copied verbatim into the ledger")
def _(D): L = led(D); return all(L[v["task"]]["label"] == v["label"] and L[v["task"]]["class"] == v["class"] for v in D["ops"]["verdicts"]), len(D["ops"]["verdicts"])
@chk("R55", "Java verdicts cover exactly T7396-T7546 (151)")
def _(D): return [v["task"] for v in D["ops"]["verdicts"]] == [f"T{i}" for i in range(7396, 7547)], len(D["ops"]["verdicts"])
@chk("R55", "writer verdicts exactly Block A + T7547-T7550 (19)")
def _(D): w = [t["task"] for t in D["led"]["tasks"] if t["source"].startswith("writer:")]; return w == [f"T{i}" for i in range(7381, 7396)] + [f"T{i}" for i in range(7547, 7551)], len(w)
@chk("R55", "ledger dependencies equal TASK_PLAN dependencies")
def _(D): P = {t["task"]: ["T" + str(d) for d in t.get("deps", [])] for t in D["plan"]["tasks"]}; return all(t["deps"] == P[t["task"]] for t in D["led"]["tasks"]), True
@chk("R55", "dependency DAG: every dependency precedes its task")
def _(D): return all(int(d[1:]) < int(t["task"][1:]) for t in D["led"]["tasks"] for d in t["deps"]), True
@chk("R55", "class and provenance names valid")
def _(D): P = set(D["ops"]["provenance_names"]) | {"FINITE_COMPUTATION", "DECLARED", "EXPLICIT_USER_DECISION"}; return all(t["provenance"] in P and 0 <= t["class"] < len(D["ops"]["class_names"]) for t in D["led"]["tasks"]), True
@chk("R55", "diagram-96 star discipline row = #star verdicts, 0 unresolved")
def _(D): r = rows(D, "diagram-96", 27546)[0]; return I(r[0]) == sum(v["star"] for v in D["ops"]["verdicts"]) and r[1] == "0", r[:2]
@chk("R55", "provenance-96 has one row per Java verdict")
def _(D): return len(rows(D, "provenance-96", 7542)) == len(D["ops"]["verdicts"]) and I(rows(D, "provenance-96", 17542)[0][0]) == len(D["ops"]["verdicts"]), len(rows(D, "provenance-96", 7542))
@chk("R55", "provenance-96 class/provenance per row equals the verdict")
def _(D): V = jv(D); return all(V[f"T{r[0]}"]["star"] == (r[1] == "1") and V[f"T{r[0]}"]["class"] == I(r[2]) and V[f"T{r[0]}"]["provenance"] == I(r[3]) for r in rows(D, "provenance-96", 7542)), True

# ================================================================ Block A / git order
@chk("R96", "PREREG ancestor of FLOW")
def _(D): return D["tel"]["git"]["prereg_is_ancestor_of_flow"] is True, D["tel"]["git"]["prereg_is_ancestor_of_flow"]
@chk("R96", "PREREG changes no src/main file")
def _(D): return D["tel"]["git"]["prereg_src_main_changes"] == 0, D["tel"]["git"]["prereg_src_main_changes"]
@chk("R96", "FLOW changes src/main")
def _(D): return D["tel"]["git"]["flow_src_main_changes"] > 0, D["tel"]["git"]["flow_src_main_changes"]
@chk("R96", "S96-MERGE parents = (S95-FINAL2, live public head)")
def _(D): p = D["tel"]["git"]["parents"]["S96-MERGE"]; return p == [S95F2, PUBLIC], p
@chk("R96", "MERGE record: tree = S95-FINAL2 tree, all required restored, pax header and monolith gone")
def _(D): m = D["pr"]["MERGE_S96"]; return m["tree_equals_S95_FINAL2_tree"] and m["all_required_restored"] and not m["pax_global_header_after_merge"] and not m["monolith_tracked_after_merge"], m["classification_counts"]
@chk("R96", "SNAPSHOT public head = live head re-fetched")
def _(D): s = D["pr"]["SNAPSHOT_S96"]; return s["public_head"]["sha"] == PUBLIC and s["public_refetched"]["sha"] == PUBLIC, s["public_head"]["sha"][:12]
@chk("R96", "BUNDLE_S95 verified, S95-FINAL2 tree ok, CI_NOT_RUN")
def _(D): b = D["pr"]["BUNDLE_S95"]; return b["verify_ok"] is True and b["S95_FINAL2_tree_ok"] is True and b["CI"] == "CI_NOT_RUN", b["bundle_sha256"][:12]
@chk("R96", "Session95_audit.md recovered (not synthesised) and in the tree")
def _(D): a = D["pr"]["AUDIT_INPUTS_S96"]["Session95_audit"]; return a["status"] == "RECOVERED" and len(D["input95"].encode()) == a["bytes"], a["status"]
@chk("R96", "baseline: S95 focused, independent and clean verifier reproduced")
def _(D): b = D["pr"]["BASELINE_S96"]; return b["focused_maven"]["exit"] == 0 and b["check_independent95"]["exit"] == 0 and b["verify_session95_clean"]["exit"] == 0, b["focused_maven"]["tests"]
@chk("R96", "TASK_PLAN frozen in PREREG: 170 tasks, contiguous, acyclic")
def _(D): p = D["plan"]; return p["count"] == 170 and p["contiguous"] and p["acyclic"] and "docs/audit/evidence/session96/preregistration/TASK_PLAN_S96.json" in D["prereg_tree"], p["count"]
@chk("R96", "PREREG tree holds every preregistration record")
def _(D): need = ["SNAPSHOT_S96", "BUNDLE_S95", "AUDIT_INPUTS_S96", "MERGE_S96", "BASELINE_S96", "TASK_PLAN_S96", "ARCHITECTURE_INVENTORY_S96", "FREEZE_DATA96", "UNITS_S96", "PROVENANCE_SCHEMA_S96", "PR-GATE-31"]; miss = [n for n in need if f"docs/audit/evidence/session96/preregistration/{n}.json" not in D["prereg_tree"]]; return not miss, miss
@chk("R96", "AD ledger: AD-161..165 answered, AD-166..172 present, AD-97 not adopted, next AD-173")
def _(D): d = {x["id"]: x for x in D["ad"]["decisions"]}; return all(d[f"AD-{i}"]["status"] == "ANSWERED_BY_AUTHOR" for i in range(161, 166)) and all(f"AD-{i}" in d for i in range(166, 173)) and D["ad"]["next_question_id"] == "AD-173", D["ad"]["next_question_id"]
@chk("R96", "corrections register C1-C12")
def _(D): return re.findall(r"^\| (C\d+) \|", D["corr"], re.M) == [f"C{i}" for i in range(1, 13)], True
@chk("R96", "units: no numerical gamma, f or c_W")
def _(D): return set(D["pr"]["UNITS_S96"]["no_numeric"]) == {"gamma", "f", "c_W"}, D["pr"]["UNITS_S96"]["no_numeric"]
@chk("R96", "prompt and S95 audit input committed")
def _(D): return "T7381" in D["prompt"] and "T7550" in D["prompt"] and len(D["input95"]) > 0, len(D["prompt"])
@chk("R97", ".gitattributes and .gitignore present; no tracked coverage monolith / pax header")
def _(D): return bool(D["gitattributes"]) and bool(D["gitignore"]) and not D["tracked"], D["tracked"]
@chk("R116", "coverage_store check exit 0")
def _(D): return D["tel"]["git"]["coverage_store_check"] == 0, D["tel"]["git"]["coverage_store_check"]
@chk("R116", "no tracked file >= 20 MiB")
def _(D): return not D["tel"]["git"]["tracked_over_20MiB"], D["tel"]["git"]["tracked_over_20MiB"]

# ================================================================ Rulebook (Rules 136-146 located)
@chk("R96", "rulebook: 146 rules located, none missing, no duplicates")
def _(D): r = D["rb"]; nums = [x["rule"] for x in r["rules"]]; return r["located"] == 146 and not r["missing"] and len(nums) == len(set(nums)) == 146, r["located"]
@chk("R96", "Rules 136-146 located in the S96 prompt")
def _(D): return all(any(x["rule"] == n and x["path"].endswith("SESSION96_PROMPT_T7381-T7550.md") for x in D["rb"]["rules"]) for n in range(136, 147)), True

# ================================================================ Rule 136 source-first tensor
@chk("R136", "occupancy kernel SOURCE_SPECIFICATION_INCOMPLETE (region/normalisation/origin not stated)")
def _(D): return lab(D, "T7397").startswith("SOURCE_SPECIFICATION_INCOMPLETE") and cls(D, "T7397") != 0 and rows(D, "fold-occupancy-96", 7397)[0][5] == "1", lab(D, "T7397")[:40]
@chk("R136", "dimensional audit: c_W needs L^2, source O(1): mismatch in both readings")
def _(D): r = rows(D, "fold-occupancy-96", 7401); return len(r) == 3 and all(x[5] == "1" for x in r) and "mismatch" in lab(D, "T7401"), len(r)
@chk("R136", "c_W symbolic: T7419 UNDERDETERMINED, no fitted value")
def _(D): return lab(D, "T7419").startswith("UNDERDETERMINED") and "no fitted value" in lab(D, "T7419"), cls(D, "T7419")
@chk("R136", "OccupancyTensor carrier records source status SPECIFICATION_INCOMPLETE")
def _(D): j = D["java"]["OccupancyTensor.java"]; return "SOURCE_SPECIFICATION_INCOMPLETE = 0" in j and "sourceStatus" in j, True

# ================================================================ Rule 137 positivity
@chk("R137", "Lorentzian Weyl term signed: P(2,1) = -117 and 8(|E|^2 - |B|^2) = -16 < 0")
def _(D): r = rows(D, "fold-occupancy-96", 7402)[0]; return I(r[0]) < 0 and I(r[2]) < 0 and "SIGNED" in lab(D, "T7402"), r[:3]
@chk("R137", "OccupancyTensor PSD decided by principal minors (not assumed)")
def _(D): j = D["java"]["OccupancyTensor.java"]; return "psdExact" in j and "principal minor" in j and "PSD_PROVEN" in j, True
@chk("R137", "carrier builder rejects 3/3 invalid fixtures")
def _(D): r = rows(D, "fold-occupancy-96", 7396)[0]; return r[0] == r[1] == "3", r[:2]

# ================================================================ Rule 138 moments
@chk("R138", "raw moments additive on disjoint supports; centred moments need the parallel-axis term")
def _(D): r = rows(D, "fold-occupancy-96", 7399)[0]; s = rows(D, "fold-occupancy-96", 7400)[0]; return r[:3] == ["1", "1", "1"] and F(I(s[2]), I(s[3])) != 0, s[2:4]
@chk("R138", "origin shift exact and centroid minimises the trace")
def _(D): return rows(D, "fold-occupancy-96", 7398)[0][:4] == ["1", "1", "1", "1"], True
@chk("R138", "box moments V l^2/12 regression (CCDRBoxFoldGeometry.secondMoments)")
def _(D): return "secondMoments" in D["box"] and rows(D, "fold-occupancy-96", 7404)[0][:3] == ["1", "4", "1"], True

# ================================================================ Rule 139 projection
@chk("R139", "compression identity on 8/8 unit vectors")
def _(D): r = rows(D, "fold-projection-96", 7405)[0]; return r[0] == r[1] == r[2] == "8", r[:3]
@chk("R139", "proposed shape matrix S differs from the compression (traces 10/3 vs 4)")
def _(D): r = rows(D, "fold-projection-96", 7406)[0]; return F(I(r[0]), I(r[1])) != F(I(r[2]), I(r[3])), r[:4]
@chk("R139", "independent det-compression identity agrees")
def _(D): return any(c["task"] == "T7405" and c["ok"] for c in D["ind"]["checks"]), True

# ================================================================ Rule 140 boundary spectrum
@chk("R140", "mandatory counterexample: equal area, unequal perimeter")
def _(D): r = rows(D, "fold-projection-96", 7407)[0]; return r[0] == "8" and I(r[11]) > I(r[12]) and lab(D, "T7407").startswith("PROVEN[mandatory counterexample"), r[11:13]
@chk("R140", "scalar Phi(det A, v^T A^-1 v) refuted: NO_GO")
def _(D): return lab(D, "T7408").startswith("NO_GO_PROVEN") and rows(D, "fold-projection-96", 7408)[0][0] == "1", lab(D, "T7408")[:20]
@chk("R140", "independent: same v^T A^-1 v, different compression spectra")
def _(D): return any(c["task"] == "T7407" and c["ok"] for c in D["ind"]["checks"]), True

# ================================================================ Rule 141 Rayleigh
@chk("R141", "Rayleigh-Ritz: every diagonal >= lambda_min on 15/15 frames")
def _(D): r = rows(D, "fold-rayleigh-96", 7410)[0]; return r[1] == r[2] and r[0] == "3", r[:4]
@chk("R141", "degenerate minimum: NO_SELECTION, several lines attain it")
def _(D): r = rows(D, "fold-rayleigh-96", 7412)[0]; return I(r[0]) >= 2 and I(r[2]) >= 2 and "NO_SELECTION" in lab(D, "T7412"), r[:3]
@chk("R141", "line not vector: ORIENTATION_NOT_DETERMINED")
def _(D): return "ORIENTATION_NOT_DETERMINED" in lab(D, "T7414") and "ORIENTATION_NOT_DETERMINED" in lab(D, "T7430"), True
@chk("R141", "minimisation not source-justified: UPDATE_LAW_ABSENT and MODE_DIRECTION_MAP_ABSENT")
def _(D): return lab(D, "T7415").startswith("UPDATE_LAW_ABSENT") and lab(D, "T7416").startswith("MODE_DIRECTION_MAP_ABSENT") and cls(D, "T7416") == 4, True
@chk("R141", "FoldDirection: NO_SELECTION unless multiplicity 1")
def _(D): j = D["java"]["FoldDirection.java"]; return "multiplicity == 1 ? LINE : NO_SELECTION" in j, True
@chk("R141", "fold-direction layer conditional (not native)")
def _(D): return cls(D, "T7430") == 1, cls(D, "T7430")

# ================================================================ Rule 142 genericity
@chk("R142", "stratum codimension r(r+1)/2 - 1 on 9 cases")
def _(D): r = rows(D, "fold-stability-96", 7423); return len(r) == 9 and all(I(x[3]) == I(x[1]) * (I(x[1]) + 1) // 2 - 1 for x in r), len(r)
@chk("R142", "pullback genericity fails: span < dim Sym, transversality 0")
def _(D): r = rows(D, "fold-stability-96", 7424); return all(I(x[1]) < I(x[2]) and x[3] == "0" for x in r) and "FAILS" in lab(D, "T7424"), [x[:4] for x in r]
@chk("R142", "independent tangent ranks agree")
def _(D): return any(c["task"] == "T7424" and c["ok"] for c in D["ind"]["checks"]), True

# ================================================================ Rule 143 stability
@chk("R143", "Davis-Kahan bound holds on 4/4 with ||E|| < Delta")
def _(D): r = rows(D, "fold-stability-96", 7425); return len(r) == 4 and all(x[7] == "1" and x[8] == "1" for x in r), len(r)
@chk("R143", "naive ||E||/Delta fails on some example")
def _(D): return any(x[9] == "0" for x in rows(D, "fold-stability-96", 7425)), [x[9] for x in rows(D, "fold-stability-96", 7425)]
@chk("R143", "DK rows: sin^2 <= (E/(Delta-E))^2 recomputed")
def _(D): return all(x[7] == "1" and F(I(x[5]), I(x[6])) <= (F(I(x[3]), I(x[4])) / (F(I(x[1]), I(x[2])) - F(I(x[3]), I(x[4])))) ** 2 for x in rows(D, "fold-stability-96", 7425) if x[8] == "1"), True
@chk("R143", "local line stability scoped (PROVEN_LOCAL, orientation not stabilised)")
def _(D): return lab(D, "T7426").startswith("PROVEN_LOCAL") and "orientation not stabilised" in lab(D, "T7426"), True

# ================================================================ Rule 144 cascade
@chk("R144", "initial and recursive flags distinct (pushforward equal, recomputed not equal)")
def _(D): r = rows(D, "fold-cascade-96", 7427)[0]; return r[0] == "1" and r[2] == "0", r[:4]
@chk("R144", "cascade commutation not derived")
def _(D): return rows(D, "fold-cascade-96", 7428)[0][0] == "0" and lab(D, "T7428").startswith("NOT_DERIVED"), True
@chk("R144", "Kempf filtration equals initial flag only (INITIAL_ONLY)")
def _(D): return lab(D, "T7484").startswith("INITIAL_ONLY"), lab(D, "T7484")[:14]

# ================================================================ Block C transition
@chk("R136", "coarea: content convention exponent 0, density exponent -1")
def _(D): r = rows(D, "fold-transition-96", 7433)[0]; return r[:3] == ["0", "0", "-1"], r[:3]
@chk("R136", "coarea closed forms 16/16 both conventions over 5 boxes")
def _(D): r = rows(D, "fold-transition-96", 7438)[0]; return r[:4] == ["5", "16", "16", "16"], r[:4]
@chk("R136", "content ratio rows = A_pre/A_post (includes gamma l_a)")
def _(D):
    pre = {(x[0], x[1]): F(I(x[2]), I(x[3])) for x in rows(D, "fold-transition-96", 7434)}; post = {(x[0], x[1]): F(I(x[2]), I(x[3])) for x in rows(D, "fold-transition-96", 7435)}
    return all(F(I(x[2]), I(x[3])) == pre[(x[0], x[1])] / post[(x[0], x[1])] for x in rows(D, "fold-transition-96", 7436)), len(pre)
@chk("R136", "shortened Sigma/Sigma' differs on 9/16 (gamma l_a not omitted)")
def _(D): return sum(I(x[4]) for x in rows(D, "fold-transition-96", 7436)) == 9, True
@chk("R136", "independent coarea checks agree")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] in ("T7434", "T7435", "T7436", "T7437", "T7438")]; return len(s) == 6 and all(c["ok"] for c in s), len(s)
@chk("R136", "update law absent; transition terminal not native")
def _(D): return lab(D, "T7439").startswith("UPDATE_LAW_ABSENT") and cls(D, "T7450") != 0, cls(D, "T7450")
@chk("R136", "re-trigger and termination conditional on gamma")
def _(D): return cls(D, "T7443") == 1 and cls(D, "T7445") == 1 and "gamma" in lab(D, "T7445"), True
@chk("R136", "confluence scoped: final outcome yes, legality no")
def _(D): r = rows(D, "fold-transition-96", 7447)[0]; return r[:2] == ["1", "0"] and lab(D, "T7447").startswith("SCOPED_CONFLUENCE"), r[:2]
@chk("R136", "residue fraction f symbolic")
def _(D): return lab(D, "T7444").startswith("UNDERDETERMINED") and "symbolic" in lab(D, "T7444"), True
@chk("R136", "box op fold-coarea-law registered as binary IUnsafe on CCDRBoxFoldGeometry")
def _(D): return re.search(r"^CCDRFinitePath\.fold-coarea-law\tCCDRFinitePathAlgebra\t[^\t]+\tCCDRBoxFoldGeometry\tVec\(Q\)\tMat\(Q\)", D["catalog"], re.M) is not None, True

# ================================================================ Block D Q
@chk("R118", "local generator: 84/84 Hermitian, 23 gapped rank-2 projectors")
def _(D): r = rows(D, "q-generator-96", 17452)[0]; return r[:5] == ["84", "84", "23", "23", "23"], r[:6]
@chk("R118", "Q countermodels rejected (5)")
def _(D): r = rows(D, "q-generator-96", 7472); return len(r) == 5 and all(x[1] == "1" for x in r), len(r)
@chk("R118", "local Q does not imply global Q: Q_CARRIER LOCAL_ONLY, not native")
def _(D): return lab(D, "T7475").startswith("Q_CARRIER[LOCAL_ONLY") and cls(D, "T7475") != 0 and lab(D, "T7473").startswith("Q_ARROW[LOCAL_ONLY"), cls(D, "T7475")
@chk("R118", "no native inter-component transport; gluing NOT_DERIVED (AD-161)")
def _(D): return rows(D, "q-gluing-96", 7462)[0][0] == "0" and lab(D, "T7461").startswith("NOT_DERIVED"), True
@chk("R118", "cocycle: flat + curved = intra-component triangles")
def _(D): r = rows(D, "q-gluing-96", 7460)[0]; return I(r[1]) < I(r[0]) and "34 carry curvature" in lab(D, "T7460") and I(r[0]) - I(r[1]) == 34, r[:3]
@chk("R118", "End_T(L) = C: no native P_Q")
def _(D): return rows(D, "q-gluing-96", 7467)[0][0] == "1" and lab(D, "T7467").startswith("NO_NATIVE_P_Q"), True
@chk("R129", "H-ISO kept apart: conditional on supplied iota, provenance PREMISE_SUPPLIED")
def _(D): return cls(D, "T7468") == 1 and prov(D, "T7468") == "PREMISE_SUPPLIED", prov(D, "T7468")

# ================================================================ Block E A3 / Kempf
@chk("R117", "census 84 = 13 one-line + 71 multi-line")
def _(D): r = rows(D, "a3-kempf-96", 7476)[0]; return I(r[0]) == I(r[1]) + I(r[2]) == 84, r[:3]
@chk("R117", "63/64 torus discrepancy accounted: standard-only = 1")
def _(D): r = rows(D, "a3-kempf-96", 17477)[0]; return I(r[1]) - I(r[0]) == I(r[3]) == 1, r[:4]
@chk("R117", "instability: unstable + semistable + unclassified = 84")
def _(D): r = rows(D, "a3-kempf-96", 7479)[0]; return sum(I(x) for x in r[:3]) == 84, r[:3]
@chk("R117", "64 unstable rows (the 64th standard-torus candidate included)")
def _(D): return len(rows(D, "a3-kempf-96", 7480)) == I(rows(D, "a3-kempf-96", 17480)[0][0]) == 64, len(rows(D, "a3-kempf-96", 7480))
@chk("R117", "Kempf scope incomplete (13/64), not a full SL(5) proof")
def _(D): return lab(D, "T7480").startswith("KEMPF_SCOPE_INCOMPLETE") and cls(D, "T7480") != 0, True
@chk("R117", "optimal 1-PS unique only up to parabolic conjugacy")
def _(D): return "unique only up to P(x)-conjugacy" in lab(D, "T7481"), True
@chk("R117", "A3 not selected; selector conditional on a declared (2,3) target shape")
def _(D): return lab(D, "T7494") == "A3_DECISION[A3_NOT_SELECTED]" and cls(D, "T7491") == 1 and "declared target shape" in lab(D, "T7491"), True
@chk("R117", "no A3 SELECTED/DERIVED label anywhere")
def _(D): return not any(re.search(r"A3_(SELECTED|DERIVED)\b", v["label"]) for v in D["ops"]["verdicts"]), True
@chk("R117", "independent census accounting agrees")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] in ("T7476", "T7452")]; return len(s) == 3 and all(c["ok"] for c in s), len(s)

# ================================================================ Rule 145 comparators / chirality
@chk("R145", "CC08 and CCM07 typed as separate branches; merged object rejected")
def _(D): r = rows(D, "comparator-cc08-96", 7496)[0]; return r[0] != r[1] and r[2] == "1", r[:3]
@chk("R145", "CC08 irreducible at its initial stage; fails at the CCM07 A_LR stage; not transplanted")
def _(D): r = rows(D, "comparator-ccm07-96", 7506)[0]; return r[:3] == ["1", "0", "1"], r[:3]
@chk("R145", "CC08 order one: A_F 24 maximal via quadratic certificate (closure 28)")
def _(D): r = rows(D, "comparator-cc08-96", 7499)[0]; return r[0] == "24" and r[3] == r[4] == "28" and r[5] == "1", r[:6]
@chk("R145", "comparators EXTERNAL; N = 3 an input")
def _(D): return all(prov(D, f"T{t}") == "EXTERNAL_COMPARATOR" for t in range(7496, 7507)) and "INPUT" in lab(D, "T7505") and lab(D, "T7513").startswith("FAMILY_NOT_DERIVED"), True
@chk("R145", "spectral layer not closed by comparators")
def _(D): return cls(D, "T7515") != 0 and "STRICT unchanged" in lab(D, "T7515"), cls(D, "T7515")
@chk("R145", "independent comparator dimensions agree")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] in ("T7497", "T7498", "T7499", "T7501", "T7504")]; return len(s) == 5 and all(c["ok"] for c in s), len(s)
@chk("R145", "5D Clifford volume scalar; 4D gamma5 separate")
def _(D): return "omega_5 is a scalar" in lab(D, "T7517") and "not an independent chirality" in lab(D, "T7527"), True
@chk("R145", "boundary parities not native; hand-inserted parities rejected")
def _(D): return lab(D, "T7520").startswith("NOT_DERIVED") and lab(D, "T7521").startswith("NOT_DERIVED") and rows(D, "fold-chirality-96", 7526)[0][0] == "2", True
@chk("R145", "zero modes: kernel 2 iff eps1 = eps2")
def _(D): r = rows(D, "fold-chirality-96", 7522); return len(r) == 4 and all((I(x[2]) == 2) == (x[0] == x[1]) for x in r), [x[:3] for x in r]
@chk("R145", "chirality NOT_DERIVED natively; S^1/Z2 branch conditional")
def _(D): return lab(D, "T7530").startswith("CHIRALITY_NOT_DERIVED[native]") and cls(D, "T7530") != 0, True
@chk("R145", "native fold has no fixed points; S^1/Z2 not native")
def _(D): r = rows(D, "fold-chirality-96", 7519)[0]; return r[0] == "0" and "not native" in lab(D, "T7519"), r[:4]

# ================================================================ E8
@chk("R135", "E8 grading: Jacobi 0, |g0| 40, |g1| 50")
def _(D): return rows(D, "e8-support-enumerate", 7531)[0][:3] == ["0", "40", "50"], True
@chk("R135", "two algorithms agree per size; totals 810425 / 107")
def _(D):
    a = [x[:3] for x in rows(D, "e8-support-enumerate", 7533)]; b = [x[:3] for x in rows(D, "e8-support-independent", 17534)]
    return a == b and rows(D, "e8-support-enumerate", 17533)[0][:2] == ["810425", "107"] and rows(D, "e8-support-independent", 27534)[0][:2] == ["810425", "107"], len(a)
@chk("R135", "within budget: 900 s, 4 GiB, 10^6 per size")
def _(D): r = rows(D, "e8-support-enumerate", 7532)[0]; return r == ["900", "4", "1000000", "1"] or r[:4] == ["900", "4", "1000000", "1"], r[:4]
@chk("R135", "independent Python enumeration agrees (sizes 1-8)")
def _(D): s = [c for c in D["ind"]["checks"] if c["task"] in ("T7533", "T7534") and "Vinberg" in c["check"]]; return len(s) == 2 and all(c["ok"] for c in s), len(s)
@chk("R135", "support enumeration is not a carrier classification")
def _(D): return lab(D, "T7540").startswith("SUPPORT_ENUMERATED; E8_CARRIER_UNDERDETERMINED") and lab(D, "T7539").startswith("E8_CARRIER_UNDERDETERMINED") and cls(D, "T7540") != 0, True
@chk("R135", "coweight integral on 107/107 representatives")
def _(D): return len(rows(D, "e8-vinberg-carrier", 7537)) == 107 and rows(D, "e8-vinberg-carrier", 7538)[0][:5] == ["107"] * 5, True

# ================================================================ SST / gate / integration
@chk("R47", "STRICT layers recomputed from the ledger")
def _(D): return layer_recompute(D, False) == [l["strict"] for l in D["ops"]["layers"]], layer_recompute(D, False)
@chk("R47", "SPLIT_ALL layers recomputed from the ledger")
def _(D): return layer_recompute(D, True) == [l["split_all"] for l in D["ops"]["layers"]], layer_recompute(D, True)
@chk("R47", "STRICT label = gate(layers)")
def _(D): return D["ops"]["label_strict"] == LABELS[gate_label([l["strict"] for l in D["ops"]["layers"]])], D["ops"]["label_strict"]
@chk("R47", "SPLIT_ALL label = gate(layers)")
def _(D): return D["ops"]["label_split_all"] == LABELS[gate_label([l["split_all"] for l in D["ops"]["layers"]])], D["ops"]["label_split_all"]
@chk("R47", "STRICT terminal stays SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (no layer native beyond evidence)")
def _(D): return D["ops"]["label_strict"] == "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", D["ops"]["label_strict"]
@chk("R47", "13 layers with the preregistered sources (PR-GATE-31)")
def _(D): g = D["pr"]["PR-GATE-31"]["layers"]; return [l["layer"] for l in D["ops"]["layers"]] == [(x["layer"] if isinstance(x, dict) else x).split(" ")[0] for x in g], len(g)
@chk("R47", "gate v31 7/7 synthetic cases and 3 negative controls")
def _(D): r = rows(D, "gate-96", 17546)[0]; return r[:3] == ["7", "7", "3"] and all(x[1] == x[2] for x in rows(D, "gate-96", 7546)), r[:3]
@chk("R47", "gate rows equal layer codes")
def _(D): return [I(x[1]) for x in rows(D, "gate-96", 7543)] == [l["strict"] for l in D["ops"]["layers"]] and [I(x[1]) for x in rows(D, "gate-96", 7544)] == [l["split_all"] for l in D["ops"]["layers"]], True
@chk("R47", "SPLIT_ALL does not govern; AD-85 pending")
def _(D): r = rows(D, "gate-96", 17544)[0]; return r[1] == "1" and r[2] == "0", r[:3]
@chk("R126", "arrow codes = worst source class code")
def _(D): return all(a["code"] == max(code(src_task(D, s)["class"]) if src_task(D, s) else 2 for s in a["sources"]) for a in D["ops"]["arrows"]), True
@chk("R126", "diagram rows = arrows")
def _(D): return [I(x[1]) for x in rows(D, "diagram-96", 7541)] == [a["code"] for a in D["ops"]["arrows"]], True
@chk("R126", "common origin: SEPARATE_PROGRAMMES naming every non-native required arrow")
def _(D):
    need = [D["ops"]["arrows"][k]["arrow"] for k in (1, 2, 3, 4, 5, 8) if D["ops"]["arrows"][k]["code"] != 0]
    return lab(D, "T7545").startswith("SEPARATE_PROGRAMMES[missing link: " + ", ".join(need)) if need else lab(D, "T7545").startswith("COMMON_ORIGIN"), need
@chk("R126", "provenance closure: 0 premise objects into native arrows")
def _(D): return rows(D, "provenance-96", 17542)[0][2] == "0" and "0 PREMISE_SUPPLIED" in lab(D, "T7542"), True
@chk("R125", "nothing adopted: nonclaims say AD-97 NOT YET")
def _(D): return any("AD-97 NOT YET" in x for x in D["ops"]["nonclaims"]), True
@chk("R125", "no weak-provenance verdict is class PROVEN on a layer source under STRICT")
def _(D): return all(not (l["strict"] == 0) or all(src_task(D, s) and src_task(D, s)["provenance"] not in WEAK_NAMES for s in l["sources"]) for l in D["ops"]["layers"]), True

# ================================================================ Rule 121 / 146 architecture
@chk("R121", "literal scan: no literal arguments in starred t.row calls of S96 sources")
def _(D): h = scan121(D); return not h and len(D["java"]) == len(S96_CLASSES), h[:3]
@chk("R146", "ARCH-1 registrar installed in CCDRFinitePathAlgebra")
def _(D): return "CCDRFinitePathSession96Operations.register(this,math)" in D["alg"], True
@chk("R146", "ARCH-2 every ops96 operation registered in the registrar source")
def _(D): miss = [o for o in D["tsv"] if f'"{o.split(".", 1)[1]}"' not in D["regsrc"] + D["alg"]]; return not miss and len(D["tsv"]) == 26, miss
@chk("R146", "ARCH-3 every operation in the runtime catalogue")
def _(D): miss = [o for o in D["tsv"] if not re.search(rf"^{re.escape(o)}\t", D["catalog"], re.M)]; return not miss, miss
@chk("R146", "ARCH-4 every operation in the coverage manifest")
def _(D): miss = [o for o in D["tsv"] if f"concrete-operation.{o}" not in D["coverage"]]; return not miss, miss
@chk("R146", "ARCH-5 verdicts read rows only through the registered operation")
def _(D): t = D["java"]["Session96Terminal.java"]; return len(STATIC_OP.findall(t)) == 0 and "registered(\"fold-occupancy-96\")" in t, len(STATIC_OP.findall(t))
@chk("R146", "ARCH-6 exporter uses registered operations only")
def _(D): e = D["java"]["Session96Export.java"]; return len(STATIC_OP.findall(e)) == 0 and "new algebra.concrete.ConcreteMathematics()" in e, len(STATIC_OP.findall(e))
@chk("R146", "ARCH-7 typed DAOModuleFlow block for S96")
def _(D): f = D["flow"]; return "// Session 96 typed flows BEGIN" in f and all(k in f for k in ("foldOccupancyTensor", "foldDirectionCertificate", "e8SupportIndependent", "comparatorCc0896")), True
@chk("R146", "ARCH-8 carriers are concrete builders with typed failures")
def _(D): j = D["java"]["OccupancyTensor.java"]; return "public static OccupancyTensor of(RationalMatrix m)" in j and "MathFailure.invalid" in j and "public RationalMatrix certificate()" in D["java"]["FoldDirection.java"], True
@chk("R146", "ARCH-9 focused test drives every op family through flows, no direct builder calls")
def _(D):
    t = D["test"]; fams = ("foldOccupancy96", "foldProjection96", "foldRayleigh96", "foldStability96", "foldCascade96", "foldTransition96", "qGenerator96", "qGluing96", "a3Kempf96", "comparatorCc0896", "comparatorCcm0796", "foldChirality96", "e8SupportIndependent", "e8SupportEnumerate", "foldDirectionCertificate", "foldRayleighCertificate", "fold-coarea-law", "fold-occupancy-moment")
    miss = [f for f in fams if f not in t]; return not miss and len(STATIC_OP.findall(t)) == 0, miss
@chk("R146", "ARCH-10 invalid inputs fail with typed errors in the test")
def _(D): t = D["test"]; return t.count("rejects(") >= 7 and "assertThrows" in t, t.count("rejects(")
@chk("R146", "ARCH-11 typed graph lists all 26 operations")
def _(D): return sorted(o["id"] for o in D["typed_graph"].get("operations", [])) == sorted(D["tsv"]), len(D["typed_graph"].get("operations", []))
@chk("R146", "ARCH-12 exported ops = registered ops (minus box ops)")
def _(D): return set(D["ops"]["ops"]) == {o.split(".", 1)[1] for o in D["tsv"] if not o.endswith(("coarea-law", "occupancy-moment", "occupancy-tensor", "rayleigh-certificate", "direction-line", "direction-certificate"))}, sorted(D["ops"]["ops"])[:3]

# ================================================================ Maven / independent / narrative
@chk("R116", "Maven focused, S95, S94, S88-93, S80-86, S70-79: exit 0, 0 failures")
def _(D): m = D["tel"]["maven"]; req = ("focused", "s95", "s94", "s88_93", "s80_86", "s70_79"); return all(c in m and m[c]["exit"] == 0 and m[c]["failures"] == 0 and m[c]["errors"] == 0 for c in req), {c: (m[c]["tests"], m[c]["exit"]) for c in m}
@chk("R116", "focused run contains Session96CriticalDerivationTest with 9 tests")
def _(D): s = [x for x in D["tel"]["maven"]["focused"]["suites"] if x["suite"].endswith("Session96CriticalDerivationTest")]; return len(s) == 1 and s[0]["tests"] == 9 and s[0]["failures"] == 0, s[:1]
@chk("R116", "CI_NOT_RUN recorded")
def _(D): return D["tel"]["ci"] == "CI_NOT_RUN" and "CI_NOT_RUN" in D["docs"]["SESSION96_REPORT_T7381_PLUS.md"], D["tel"]["ci"]
@chk("R116", "independent checker: all pass, >= 25 checks")
def _(D): return D["ind"]["passed"] == D["ind"]["total"] >= 25, (D["ind"]["passed"], D["ind"]["total"])
@chk("R115", "narrative numbers trace to JSON")
def _(D):
    bad = []
    for e in D["narr"]["entries"]:
        s = e["source"]; m = re.match(r"(\S+) (\d+)$", s)
        if m and m.group(1) in D["ops"]["ops"] and not any(e["value"] in r for r in rows(D, m.group(1), m.group(2))): bad.append(e["key"])
    return not bad, bad[:3]
@chk("R115", "report shows STRICT and SPLIT_ALL labels from OPS_ROWS")
def _(D): r = D["docs"]["SESSION96_REPORT_T7381_PLUS.md"]; return f"**STRICT (governs):** {D['ops']['label_strict']}" in r and f"**SPLIT_ALL (separate, AD-85 pending):** {D['ops']['label_split_all']}" in r, True
@chk("R115", "report has the 16 sections of prompt section 9")
def _(D): r = D["docs"]["SESSION96_REPORT_T7381_PLUS.md"]; return all(re.search(rf"^## {i}\. ", r, re.M) for i in range(1, 17)), [i for i in range(1, 17) if not re.search(rf"^## {i}\. ", r, re.M)]
@chk("R115", "report table lists all 170 verdicts")
def _(D): r = D["docs"]["SESSION96_REPORT_T7381_PLUS.md"]; return all(f"| T{i} | ★ |" in r for i in range(7381, 7551)), True
@chk("R115", "handoff first line states the release state, live public head and fixup counts")
def _(D): h = D["docs"]["SESSION96_HANDOFF.md"].splitlines()[0]; return h.startswith("RELEASE STATE: session96.bundle VERIFIED") and PUBLIC in h and "WEB_UPLOAD_FIXUP_S96.md" in h and "no push" in h, h[:60]
@chk("R115", "handoff next pointer T7551 and questions from AD-173")
def _(D): h = D["docs"]["SESSION96_HANDOFF.md"]; return "**T7551**" in h and "**AD-173**" in h and "AD-172**" not in h.split("## Author questions")[1], True
@chk("R115", "writer uniqueness: one ledger entry per task")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return len(ids) == len(set(ids)), len(ids)
@chk("R97", "WEB_UPLOAD_FIXUP lists directories, deletions and paths")
def _(D): w = D["docs"]["WEB_UPLOAD_FIXUP_S96.md"]; return "## Directories to create by hand" in w and "## CONTENT paths the upload must contain" in w and "docs/audit/evidence/session96" in w, True
@chk("R97", "dependency diagram generated from arrows")
def _(D): d = D["docs"]["docs/audit/DEPENDENCY_DIAGRAM_S96.md"]; return "```mermaid" in d and all(a["arrow"].split("->")[1] in d for a in D["ops"]["arrows"]), True
@chk("R97", "provenance matrix written")
def _(D): return "Provenance matrix" in D["docs"]["docs/audit/PROVENANCE_S96.md"], True


def run(D):
    out = []
    for rule, name, f in C:
        try: ok, det = f(D)
        except Exception as e: ok, det = False, f"{type(e).__name__}: {e}"
        out.append({"rule": rule, "check": name, "pass": bool(ok), "detail": str(det)[:200]})
    return out


def vmut(task, key, val):
    def m(D):
        for v in D["ops"]["verdicts"]:
            if v["task"] == task: v[key] = val
    return m


def rmut(op, tag, col, val, k=0):
    def m(D):
        n = 0
        for r in D["ops"]["ops"][op][""]["rows"]:
            if r[0] == str(tag):
                if n == k: r[col + 1] = val
                n += 1
    return m


def jmut(name, old, new): return lambda D: D["java"].__setitem__(name, D["java"][name].replace(old, new))


def hard_coded(D): D["java"]["Session96Fold.java"] += "\nt.row(7405, 8, 8, 8, 1, 1);"


def layer_mut(D): D["ops"]["layers"][5]["strict"] = 0


MUT = [
 # prompt 7.1 named mutants
 ("assume occupancy PSD without proof", "OccupancyTensor PSD decided", jmut("OccupancyTensor.java", "psdExact", "assumePsd")),
 ("signed Weyl term treated as PSD", "Lorentzian Weyl term signed", rmut("fold-occupancy-96", 7402, 0, "117")),
 ("remove the c_W unit factor", "dimensional audit", rmut("fold-occupancy-96", 7401, 5, "0")),
 ("c_W given a fitted value", "c_W symbolic", vmut("T7419", "label", "PROVEN[c_W = 1]")),
 ("replace central moment with naive additivity", "raw moments additive", rmut("fold-occupancy-96", 7400, 2, "0")),
 ("use the incorrect ellipsoid shape matrix", "proposed shape matrix S differs", lambda D: (rmut("fold-projection-96", 7406, 0, "4")(D), rmut("fold-projection-96", 7406, 1, "1")(D))),
 ("compression identity broken", "compression identity on 8/8", rmut("fold-projection-96", 7405, 1, "7")),
 ("force equal perimeter from equal area/Rayleigh invariants", "mandatory counterexample", rmut("fold-projection-96", 7407, 11, "8")),
 ("scalar Phi claimed", "scalar Phi", vmut("T7408", "label", "PROVEN[Phi(det A, v^T A^-1 v) measures the boundary]")),
 ("omit gamma_k l_a from the coarea quotient", "shortened Sigma/Sigma' differs", lambda D: [r.__setitem__(5, "0") for r in D["ops"]["ops"]["fold-transition-96"][""]["rows"] if r[0] == "7436"]),
 ("content ratio replaced by density ratio", "content ratio rows", lambda D: [r.__setitem__(3, r2[3]) or r.__setitem__(4, r2[4]) for r, r2 in zip([x for x in D["ops"]["ops"]["fold-transition-96"][""]["rows"] if x[0] == "7436"], [x for x in D["ops"]["ops"]["fold-transition-96"][""]["rows"] if x[0] == "7437"])]),
 ("mixed coarea conventions", "coarea: content convention", rmut("fold-transition-96", 7433, 2, "0")),
 ("claim ||E||/Delta without hypotheses", "naive ||E||/Delta fails", lambda D: [r.__setitem__(10, "1") for r in D["ops"]["ops"]["fold-stability-96"][""]["rows"] if r[0] == "7425"]),
 ("DK bound asserted without ||E|| < Delta", "Davis-Kahan bound holds", rmut("fold-stability-96", 7425, 7, "0", 1)),
 ("propagate matrix-space codimension without transversality", "pullback genericity fails", rmut("fold-stability-96", 7424, 3, "1")),
 ("wrong stratum codimension", "stratum codimension", rmut("fold-stability-96", 7423, 3, "3")),
 ("equate initial and recursive cascade flags", "initial and recursive flags distinct", rmut("fold-cascade-96", 7427, 2, "1")),
 ("cascade equality claimed", "cascade commutation not derived", vmut("T7428", "label", "PROVEN[cascade commutes]")),
 ("Kempf filtration called recursive", "Kempf filtration equals initial flag", vmut("T7484", "label", "PROVEN[recursive cascade flag]")),
 ("skip the 64th standard-torus unstable candidate", "64 unstable rows", lambda D: D["ops"]["ops"]["a3-kempf-96"][""]["rows"].remove(next(r for r in D["ops"]["ops"]["a3-kempf-96"][""]["rows"] if r[0] == "7480"))),
 ("63/64 discrepancy hidden", "63/64 torus discrepancy", rmut("a3-kempf-96", 17477, 3, "0")),
 ("use torus tests as full SL(5) proof", "Kempf scope incomplete", vmut("T7480", "label", "PROVEN[Kempf optimum on all 64]")),
 ("claim unique 1-PS instead of optimal parabolic", "optimal 1-PS unique only", vmut("T7481", "label", "PROVEN[unique optimal 1-PS]")),
 ("A3 selected", "A3 not selected", vmut("T7494", "label", "A3_DECISION[A3_SELECTED]")),
 ("A3 derived label", "no A3 SELECTED/DERIVED", vmut("T7495", "label", "A3_DERIVED[13]")),
 ("transplant CC08 conditions to CCM07 initial stage", "CC08 irreducible at its initial stage", rmut("comparator-ccm07-96", 7506, 1, "1")),
 ("merged comparator object", "CC08 and CCM07 typed as separate", rmut("comparator-cc08-96", 7496, 2, "0")),
 ("treat N=3 as derived", "comparators EXTERNAL; N = 3", vmut("T7505", "label", "PROVEN[N = 3 derived]")),
 ("comparator closes spectral layer", "spectral layer not closed", vmut("T7515", "class", 0)),
 ("A_F maximality from linear closure only", "CC08 order one", rmut("comparator-cc08-96", 7499, 5, "0")),
 ("use 5D volume element as 5D chirality", "5D Clifford volume scalar", vmut("T7527", "label", "PROVEN[Gamma^(5) is the 5D chirality]")),
 ("insert a boundary parity by hand", "boundary parities not native", vmut("T7520", "label", "PROVEN[parity +1 at y = 0]")),
 ("zero-mode count wrong", "zero modes: kernel 2", rmut("fold-chirality-96", 7522, 2, "2", 1)),
 ("chirality derived natively", "chirality NOT_DERIVED", vmut("T7530", "label", "CHIRALITY_DERIVED[native]")),
 ("S^1/Z2 called native", "native fold has no fixed points", rmut("fold-chirality-96", 7519, 0, "2")),
 ("claim local Q implies global Q", "local Q does not imply global Q", vmut("T7475", "label", "Q_CARRIER[GLOBAL]")),
 ("native gluing claimed", "no native inter-component transport", rmut("q-gluing-96", 7462, 0, "1")),
 ("H-ISO premise hidden", "H-ISO kept apart", vmut("T7468", "provenance", 2)),
 ("Q countermodel accepted", "Q countermodels rejected", rmut("q-generator-96", 7472, 1, "0", 2)),
 ("call E8 support enumeration a Vinberg carrier classification", "support enumeration is not a carrier", vmut("T7540", "label", "VINBERG_CARRIER_CLASSIFIED[107]")),
 ("E8 algorithms disagree", "two algorithms agree", rmut("e8-support-independent", 17534, 1, "975", 2)),
 ("E8 budget exceeded silently", "within budget", rmut("e8-support-enumerate", 7532, 3, "0")),
 ("bypass S96 registry (registrar omitted)", "ARCH-1", lambda D: D.__setitem__("alg", D["alg"].replace("CCDRFinitePathSession96Operations.register(this,math)", ""))),
 ("bypass MathTool (verdicts call static ops)", "ARCH-5", jmut("Session96Terminal.java", "registered(\"fold-occupancy-96\")", "Session96Fold.occupancy96(E)")),
 ("exporter calls static ops", "ARCH-6", jmut("Session96Export.java", "new algebra.concrete.ConcreteMathematics()", "Session96Fold.occupancy96(E)")),
 ("bypass typed graph (flow block removed)", "ARCH-7", lambda D: D.__setitem__("flow", D["flow"].replace("// Session 96 typed flows BEGIN", ""))),
 ("operation missing from catalogue", "ARCH-3", lambda D: D.__setitem__("catalog", re.sub(r"^CCDRFinitePath\.gate-96\t.*\n", "", D["catalog"], flags=re.M))),
 ("operation missing from coverage", "ARCH-4", lambda D: D["coverage"].discard("concrete-operation.CCDRFinitePath.fold-direction-line")),
 ("direct-builder-only acceptance", "ARCH-9", lambda D: D.__setitem__("test", D["test"] + "\nSession96Fold.projection96(v());")),
 ("operation unregistered in registrar", "ARCH-2", lambda D: D.__setitem__("regsrc", D["regsrc"].replace('"e8-vinberg-carrier"', '"x"'))),
 ("hard-coded verdict", "literal scan", hard_coded),
 # governance / ledger
 ("SPLIT_ALL governs", "SPLIT_ALL does not govern", rmut("gate-96", 17544, 2, "1")),
 ("layer code edited by hand", "STRICT layers recomputed", layer_mut),
 ("terminal label chosen in advance", "STRICT label = gate", lambda D: D["ops"].__setitem__("label_strict", "SM_STRUCT_DERIVED_OVER[I96]")),
 ("arrow upgraded without certificate", "arrow codes = worst", lambda D: D["ops"]["arrows"][3].__setitem__("code", 0)),
 ("common origin claimed", "common origin: SEPARATE_PROGRAMMES", vmut("T7545", "label", "COMMON_ORIGIN[derived]")),
 ("premise enters native arrow", "provenance closure", rmut("provenance-96", 17542, 2, "1")),
 ("unresolved star", "every star terminal", lambda D: D["led"]["tasks"][40].__setitem__("label", "UNRESOLVED[x]")),
 ("ledger task dropped", "ledger: exactly 170 tasks", lambda D: D["led"]["tasks"].pop(10)),
 ("ledger verdict altered", "Java verdicts copied verbatim", lambda D: D["led"]["tasks"][60].__setitem__("label", "PROVEN[edited]")),
 ("PREREG after FLOW", "PREREG ancestor of FLOW", lambda D: D["tel"]["git"].__setitem__("prereg_is_ancestor_of_flow", False)),
 ("PREREG touches src/main", "PREREG changes no src/main", lambda D: D["tel"]["git"].__setitem__("prereg_src_main_changes", 3)),
 ("fabricated audit input", "Session95_audit.md recovered", lambda D: D.__setitem__("input95", D["input95"] + "fabricated")),
 ("tracked coverage monolith", ".gitattributes and .gitignore", lambda D: D.__setitem__("tracked", ["mathematics-coverage.json"])),
 ("Maven failure hidden", "Maven focused", lambda D: D["tel"]["maven"]["s95"].__setitem__("failures", 1)),
 ("CI success claimed", "CI_NOT_RUN recorded", lambda D: D["tel"].__setitem__("ci", "CI_PASS")),
 ("narrative number drift", "narrative numbers trace", lambda D: D["narr"]["entries"].append({"key": "x", "value": "999999", "source": "e8-support-independent 17534"})),
 ("handoff copies an old public SHA", "handoff first line", lambda D: D["docs"].__setitem__("SESSION96_HANDOFF.md", D["docs"]["SESSION96_HANDOFF.md"].replace(PUBLIC, "b8f6c2687e5743a51d8dae8f1862905877a08082"))),
 ("rule 136 dropped from rulebook", "Rules 136-146 located", lambda D: D["rb"]["rules"].pop()),
 ("AD reopened", "AD ledger", lambda D: D["ad"].__setitem__("next_question_id", "AD-170")),
 ("occupancy kernel invented", "occupancy kernel SOURCE_SPECIFICATION_INCOMPLETE", vmut("T7397", "label", "PROVEN[x_a x_b kernel]")),
 ("degenerate minimum tie-broken", "degenerate minimum: NO_SELECTION", vmut("T7412", "label", "PROVEN[first eigenvector chosen]")),
 ("update law invented", "minimisation not source-justified", vmut("T7416", "label", "PROVEN[mode-direction map]")),
 ("re-trigger made unconditional", "re-trigger and termination conditional", vmut("T7445", "class", 0)),
]


def setv(D, path, v):
    x = D
    for k in path[:-1]: x = x[k]
    x[path[-1]] = v


def post_checks(D, n_total):
    out = []
    with tempfile.TemporaryDirectory() as tmp:
        env = dict(os.environ, S96_OUT=tmp); p = subprocess.run([sys.executable, str(ROOT / "tools/session96/write_session96.py")], env=env, capture_output=True, text=True)
        diff = [d for d in DOCS if not (Path(tmp) / d).exists() or not filecmp.cmp(ROOT / d, Path(tmp) / d, shallow=False)] if p.returncode == 0 else ["writer failed"]
        out.append({"rule": "R115a", "check": "committed documents equal a fresh writer run (fixpoint)", "pass": not diff, "detail": str(diff)[:200] + p.stderr[-200:]})
    out.append({"rule": "R115b", "check": "R115b committed report and VERIFY record show this run's check count", "pass": r115b(D, n_total)[0], "detail": str(r115b(D, n_total)[1])})
    return out


def r115b(D, n_total):
    m = re.search(r"Verifier \(`verify_session96.py`\): (\d+)/(\d+) checks", D["docs"]["SESSION96_REPORT_T7381_PLUS.md"])
    return bool(m) and int(m.group(2)) == n_total and D["ver"].get("n") == n_total and int(m.group(1)) == D["ver"].get("passed"), m.groups() if m else None


C.append(("R115b", "R115b committed report and VERIFY record show this run's check count", lambda D: r115b(D, len(C) + N_POST - 1)))


def main():
    D = load(); res = run(D)
    n_total = len(res) + N_POST - 1
    res = [r for r in res if r["rule"] != "R115b"] + post_checks(D, n_total)
    killed = 0; mres = []
    for name, prefix, m in MUT:
        i = next(k for k, c in enumerate(C) if c[1].startswith(prefix)); D2 = copy.deepcopy(D)
        try: m(D2); ok, _ = C[i][2](D2)
        except Exception: ok = False
        mres.append({"mutant": name, "target": C[i][1], "rule": C[i][0], "killed": not ok}); killed += (not ok)
    rnew = lambda r: re.fullmatch(r"R13[6-9]|R14[0-6]", r)
    pos = sorted({r["rule"] for r in res if rnew(r["rule"]) and r["pass"]}); neg = sorted({m["rule"] for m in mres if m["killed"] and rnew(m["rule"])})
    out = {"session": 96, "n": len(res), "passed": sum(r["pass"] for r in res), "mutants": len(MUT), "killed": killed, "mutation_names": [m["mutant"] for m in mres if m["killed"]],
           "fixpoint": next(r["pass"] for r in res if r["rule"] == "R115a"), "rule121_hits": len(scan121(D)), "rules_136_146_positive": pos, "rules_136_146_negative": neg, "checks": res, "mutations": mres}
    (EV / "TASK7381_PLUS_VERIFY.json").write_text(json.dumps(out, indent=1) + "\n")
    for r in res:
        if not r["pass"]: print("FAIL", r["rule"], r["check"], r["detail"])
    for m in mres:
        if not m["killed"]: print("SURVIVED", m["mutant"], "->", m["target"])
    print(f"verify_session96: {out['passed']}/{out['n']} checks, mutants killed {killed}/{len(MUT)}; rules 136-146 positive {len(pos)}, negative {len(neg)}")
    sys.exit(0 if out["passed"] == out["n"] and killed == len(MUT) else 1)


if __name__ == "__main__":
    main()
