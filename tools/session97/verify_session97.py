#!/usr/bin/env python3
"""Session 97 verifier (T7712). Reads the committed JSON evidence (evidence97.json, TASK7551_PLUS_TASK_LEDGER.json, CHECK_INDEPENDENT97.json, MAVEN_S97.json, the previous
VERIFY97.json), the preregistration records, AUTHOR_DECISIONS_S97 / RULEBOOK_S97, the generated documents, the registration sources (ops97.tsv, the S96/S97 registrars,
CCDRFinitePathAlgebra, GraphHolonomyStarAlgebra, ReductiveIncidenceInvariantAlgebra, DAOModuleFlow, the typed-graph TSV, concrete-catalog.tsv, mathematics-coverage shards), every
Java source changed since S97-MERGE (architecture and literal scans), the S97 tests and git facts.

Every check is a function of the loaded data D. The mutation suite perturbs a deep copy of D and requires its target check to fail (killed). Rules 147-157 each have positive checks
and killed mutants (negative tests); section 6.7 architecture scans are checks AR*. Post-checks: R115a committed documents = fresh writer run (fixpoint), R115b the committed report
and VERIFY record agree on the count. Writes docs/audit/evidence/session97/VERIFY97.json (deterministic: no clocks). Standard library only."""
import copy, filecmp, json, os, re, subprocess, sys, tempfile
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session97"; PR = EV / "preregistration"
PUBLIC = "9dfcbf5a8fb8f1ddb8fdd6ca8926a23af9f43a7f"; S96F = "388a89f0fd98c96a3d5cbf55e5d64b3bfadae069"
DOCS = ["SESSION97_REPORT_T7551_PLUS.md", "SESSION97_HANDOFF.md", "docs/audit/ARCHITECTURE_INVENTORY_S97.md", "docs/audit/ARCH_REMEDIATION_S97.md", "docs/audit/CORRECTIONS_S97.md",
        "docs/audit/TASK_PLAN_S97.md", "docs/audit/DEPENDENCY_DIAGRAM_S97.md", "docs/audit/PROVENANCE_S97.md", "docs/audit/SST97_GATES.md", "docs/audit/MAVEN_S97.md",
        "docs/audit/evidence/session97/TASK7551_PLUS_TASK_LEDGER.json"]
PREREG = ["SNAPSHOT_S97", "BUNDLE_S96", "AUDIT_INPUTS_S97", "MERGE_S97", "BASELINE_S97", "TASK_PLAN_S97", "ERRATA_S97", "CORRECTION_REGISTER_S97", "ARCHITECTURE_INVENTORY_S97",
          "ARCH_REMEDIATION_PLAN_S97", "FREEZE_DATA97", "UNITS_S97", "PROVENANCE_SCHEMA_S97", "DISCLOSURE_S97", "PR-GATE-32"]
CHUNKS = ["focused", "s96", "s95", "s94", "s88_93", "s80_86", "s70_79"]
SRC = "groupimp/src/main/java/"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
Q = lambda s: F(s)
BAN = re.compile(r"UNRESOLVED|NOT_RUN|NOT_MET|PENDING|NOT_YET")
CLASS_PREFIX = {0: ("PROVEN", "SOURCE_QUOTES", "PREFLIGHT_RECORDED"), 1: ("CONDITIONAL",), 3: ("UNDERDETERMINED",), 4: ("NOT_DERIVED",), 6: ("NO_GO",)}


def git(*a):
    p = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
    return p.stdout.strip() if p.returncode == 0 else None


def load():
    rd = lambda p: (ROOT / p).read_text() if (ROOT / p).exists() else ""
    cov = set()
    for p in sorted((ROOT / "mathematics-coverage").glob("concepts-*.json")):
        d = json.loads(p.read_text()); cov |= {c["id"] for c in (d if isinstance(d, list) else d.get("concepts", []))}
    changed = sorted(f for f in (git("diff", "--name-only", "S97-MERGE", "--", SRC) or "").split() if f.endswith(".java") and (ROOT / f).exists())
    untracked = sorted(f for f in (git("ls-files", "--others", "--exclude-standard", "--", SRC) or "").split() if f.endswith(".java"))
    base = set((git("ls-tree", "-r", "--name-only", "S97-MERGE", "--", SRC) or "").split())
    def added(f):
        if f not in base: return rd(f)
        d = git("diff", "-U0", "S97-MERGE", "--", f) or ""
        return "\n".join(l[1:] for l in d.splitlines() if l.startswith("+") and not l.startswith("+++"))
    D = {"ev": J(EV / "evidence97.json"), "led": J(EV / "TASK7551_PLUS_TASK_LEDGER.json"), "ind": J(EV / "CHECK_INDEPENDENT97.json"), "mvn": J(EV / "MAVEN_S97.json"),
         "ver": J(EV / "VERIFY97.json"), "pr": {n: J(PR / f"{n}.json") for n in PREREG},
         "ad": J(ROOT / "docs/audit/AUTHOR_DECISIONS_S97.json"), "rb": J(ROOT / "docs/audit/RULEBOOK_S97.json"), "docs": {d: rd(d) for d in DOCS},
         "tsv": [l.split("\t") for l in rd("tools/session97/ops97.tsv").splitlines() if l.strip() and not l.startswith("#")],
         "graph_tsv": [l.split("\t") for l in rd("groupimp/src/main/resources/mathematics/session97-typed-graph.tsv").splitlines() if l.strip() and not l.startswith("#")],
         "reg97": rd(SRC + "algebra/concrete/CCDRFinitePathSession97Operations.java"), "reg96": rd(SRC + "algebra/concrete/CCDRFinitePathSession96Operations.java"),
         "alg": rd(SRC + "algebra/concrete/CCDRFinitePathAlgebra.java"), "ghs": rd(SRC + "algebra/concrete/GraphHolonomyStarAlgebra.java"),
         "ria": rd(SRC + "algebra/concrete/ReductiveIncidenceInvariantAlgebra.java"), "flow": rd(SRC + "algebraflow/imp/DAOModuleFlow.java"),
         "catalog": rd("groupimp/src/test/resources/mathematics/concrete-catalog.tsv"), "coverage": cov,
         "hashes": [l.split("\t") for l in rd("groupimp/src/test/resources/mathematics/session96-adapter-row-hashes.tsv").splitlines() if l.strip() and not l.startswith("#")],
         "test": rd("groupimp/src/test/java/mathematics/jordan/Session97CriticalDerivationTest.java"),
         "hashtest": rd("groupimp/src/test/java/algebra/concrete/Session97AdapterHashTest.java"),
         "java": {f: rd(f) for f in sorted(set(changed) | set(untracked))}, "added": {f: added(f) for f in sorted(set(changed) | set(untracked))},
         "checker": rd("tools/session97/check_independent97.py"), "repro": rd("tools/session97/reproduce97.sh"), "writer": rd("tools/session97/write_session97.py"),
         "prompt": rd("docs/prompts/SESSION97_PROMPT_T7551-T7720.md"), "input96": rd("docs/audit/inputs/Session96_audit.md"),
         "gitattributes": rd(".gitattributes"),
         "tracked": (git("ls-files", "mathematics-coverage.json", "pax_global_header") or "").split(),
         "git": {"merge_parents": (git("rev-list", "--parents", "-n", "1", "S97-MERGE") or "").split()[1:],
                 "prereg_tree": (git("ls-tree", "-r", "--name-only", "S97-PREREG") or "").split(),
                 "prereg_src_main": (git("diff", "--name-only", "S97-MERGE", "S97-PREREG", "--", "groupimp/src/main") or "").split(),
                 "prereg_parent_is_merge": git("rev-parse", "S97-PREREG^") == git("rev-parse", "S97-MERGE"),
                 "wip": git("rev-parse", "--verify", "-q", "refs/heads/session97-wip") is not None}}
    return D


C = []
def chk(rule, name):
    def deco(fn): C.append((rule, name, fn)); return fn
    return deco
def ok_rows(D, sec): return [r for r in D["ev"][sec] if "rejected" not in r]
def rej_rows(D, sec): return [r for r in D["ev"][sec] if "rejected" in r]
def led(D): return {t["task"]: t for t in D["led"]["tasks"]}
def lab(D, n): return led(D)[f"T{n}"]["label"]
def cls(D, n): return led(D)[f"T{n}"]["class"]
def S97J(D): return {f: s for f, s in D["java"].items() if "/Session97" in f}
def domain_java(D): return {f: s for f, s in D["added"].items() if not re.search(r"/(Session97|CCDRFinitePathSession9[67]Operations|DAOModuleFlow|CCDRFinitePathAlgebra)\b", f)}
def code(s): return re.sub(r'"(?:\\.|[^"\\])*"', '""', re.sub(r"//[^\n]*|/\*.*?\*/", "", s, flags=re.S))       # strip comments and string literals

# =============================== L: ledger (Rules 55, 115 carried) ===============================
@chk("L", "ledger holds exactly T7551..T7720")
def _(D): ids = [t["task"] for t in D["led"]["tasks"]]; return ids == [f"T{i}" for i in range(7551, 7721)], len(ids)
@chk("L", "block allocation A15 B25 C30 D30 E20 F20 G12 H18")
def _(D):
    from collections import Counter
    c = Counter(t["block"] for t in D["led"]["tasks"]); return c == {"A": 15, "B": 25, "C": 30, "D": 30, "E": 20, "F": 20, "G": 12, "H": 18}, dict(c)
@chk("L", "stars match the preregistered plan")
def _(D): P = {p["task"]: p["star"] for p in D["pr"]["TASK_PLAN_S97"]["tasks"]}; return all(t["star"] == P[t["task"]] for t in D["led"]["tasks"]), D["led"]["stars"]
@chk("R55", "Rule 55: no star label matches UNRESOLVED|NOT_RUN|NOT_MET|PENDING|NOT_YET")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["star"] and BAN.search(t["label"])]; return not bad and D["led"]["rule55_violations"] == 0, bad
@chk("L", "every task has label, provenance and evidence pointer")
def _(D): return all(t["label"] and t["source"] and t["provenance"] for t in D["led"]["tasks"]), True
@chk("L", "dependencies equal the plan and precede each task")
def _(D):
    P = {p["task"]: p["deps"] for p in D["pr"]["TASK_PLAN_S97"]["tasks"]}
    return all(t["deps"] == P[t["task"]] and all(int(d[1:]) < int(t["task"][1:]) for d in t["deps"]) for t in D["led"]["tasks"]), True
@chk("L", "provenance in the S97 schema or task kinds")
def _(D):
    S = set(D["pr"]["PROVENANCE_SCHEMA_S97"]["classes"]) | {"FINITE_COMPUTATION", "THEOREM", "EXPLICIT_USER_DECISION"}
    bad = [t["task"] for t in D["led"]["tasks"] if t["provenance"] not in S]; return not bad, bad
@chk("L", "class name matches class index and label prefix")
def _(D):
    CN = ["PROVEN", "CONDITIONAL", "BLOCKED", "UNDERDETERMINED", "NOT_DERIVED", "", "PATH_DEPENDENT_OR_NO_GO"]
    bad = [t["task"] for t in D["led"]["tasks"] if t["class_name"] != CN[t["class"]] or not t["label"].startswith(CLASS_PREFIX.get(t["class"], ("?",)))]; return not bad, bad
@chk("L", "class counts recompute")
def _(D):
    from collections import Counter
    return D["led"]["class_counts"] == dict(sorted(Counter(t["class_name"] for t in D["led"]["tasks"]).items())), D["led"]["class_counts"]
@chk("L", "no NATIVE/DERIVED task provenance rests on PREMISE or FIXTURE wording")
def _(D): bad = [t["task"] for t in D["led"]["tasks"] if t["provenance"] in ("NATIVE", "DERIVED") and re.search(r"FIXTURE|PREMISE", t["label"])]; return not bad, bad

# =============================== A: preflight / history / governance ===============================
@chk("A", "S97-MERGE parents = S96-FINAL + live public head")
def _(D): return D["git"]["merge_parents"] == [S96F, PUBLIC], D["git"]["merge_parents"]
@chk("A", "snapshot records the live public head and merge")
def _(D): s = D["pr"]["SNAPSHOT_S97"]; return s["public_head"]["sha"] == PUBLIC and len(s["merge"]["sha"]) == 40, s["merge"]["sha"][:12]
@chk("A", "merge restores the S96-FINAL tree, no pax header, monolith untracked")
def _(D): m = D["pr"]["MERGE_S97"]; return m["tree_equals_S96_FINAL_tree"] is True and not m["pax_global_header_after_merge"] and not m["monolith_tracked_after_merge"] and not D["tracked"], D["tracked"]
@chk("A", ".gitattributes present")
def _(D): return bool(D["gitattributes"].strip()), len(D["gitattributes"])
@chk("A", "S96 chain of 7 tags recorded; bundle absence disclosed; CI not run")
def _(D): b = D["pr"]["BUNDLE_S96"]; return len(b["S96_chain"]) == 7 and "S96-FINAL" in b["S96_chain"] and b["CI"] == "CI_NOT_RUN" and bool(b["bundle_note"]), list(b["S96_chain"])
@chk("A", "Session96 audit input and S97 prompt present")
def _(D): return len(D["input96"]) > 1000 and "T7551" in D["prompt"] and "T7720" in D["prompt"], (len(D["input96"]), len(D["prompt"]))
@chk("A", "S96 baseline reproduced (verify 152/152, mutants 74/74, independent 25/25)")
def _(D): b = D["pr"]["BASELINE_S97"]; s = json.dumps(b); return all(x in s for x in ("152/152", "74/74", "25/25")), [b["verify_session96"], b["check_independent96"]]
@chk("A", "preregistration: all 15 records are in the S97-PREREG tree")
def _(D): miss = [n for n in PREREG if f"docs/audit/evidence/session97/preregistration/{n}.json" not in D["git"]["prereg_tree"]]; return not miss and all(D["pr"].values()), miss
@chk("A", "S97-PREREG changes no src/main file and sits on S97-MERGE")
def _(D): return D["git"]["prereg_src_main"] == [] and D["git"]["prereg_parent_is_merge"] and D["pr"]["PR-GATE-32"]["prereg_src_main_changes"] == 0, D["git"]["prereg_src_main"][:3]
@chk("A", "non-blind preregistration disclosed with the WIP ref")
def _(D): d = D["pr"]["DISCLOSURE_S97"]; return str(d["blind"]) == "False" and "session97-wip" in d["text"] and D["git"]["wip"], d["blind"]
@chk("A", "AD ledger: AD-173..186 recorded, next AD-187, AD-97 NOT YET, AD-85 open")
def _(D):
    a = D["ad"]; ids = [d["id"] for d in a["decisions"]]
    return ids == [f"AD-{i}" for i in range(173, 187)] and a["next_question_id"] == "AD-187" and a["adoption"]["AD-97"] == "NOT YET" and "AD-85" in a["pending"], a["next_question_id"]
@chk("A", "AD-173..179 defaults applied, AD-180..186 defaults awaiting the author")
def _(D): st = {d["id"]: d["status"] for d in D["ad"]["decisions"]}; return all(st[f"AD-{i}"] == "DEFAULT_APPLIED" for i in range(173, 180)) and all(st[f"AD-{i}"] != "ANSWERED_BY_AUTHOR" for i in range(180, 187)), st["AD-180"]
@chk("A", "STRICT governs, SPLIT_ALL separate in the AD ledger")
def _(D): return D["ad"]["governance"] == "STRICT governs; SPLIT_ALL separate", D["ad"]["governance"]
@chk("A", "corrections C1..C12 frozen and resolved in CORRECTIONS_S97.md")
def _(D): ids = [c["id"] for c in D["pr"]["CORRECTION_REGISTER_S97"]["corrections"]]; return ids == [f"C{i}" for i in range(1, 13)] and re.findall(r"^\| (C\d+) \|", D["docs"]["docs/audit/CORRECTIONS_S97.md"], re.M) == ids, ids[-1]
@chk("A", "errata E15-E17 recorded (Mumford model, GR sign, S50 selection)")
def _(D): ids = [e["id"] for e in D["pr"]["ERRATA_S97"]["errata"]]; return {"E15", "E16", "E17"} <= set(ids), ids[-3:]
@chk("A", "units: no numeric gamma, f, c_W, tau or event rank")
def _(D): n = D["pr"]["UNITS_S97"]["no_numeric"]; return {"gamma", "f", "c_W", "tau"} <= set(n) and any(x.startswith("q") for x in n), n
@chk("A", "STRICT-admissible provenance = NATIVE, DERIVED")
def _(D): return D["pr"]["PROVENANCE_SCHEMA_S97"]["strict_admissible"] == ["NATIVE", "DERIVED"], D["pr"]["PROVENANCE_SCHEMA_S97"]["strict_admissible"]
@chk("A", "architecture inventory: S96 registrar had 20 row ops")
def _(D): i = D["pr"]["ARCHITECTURE_INVENTORY_S97"]; return i["s96_row_op_count"] == 20 and len(i["s96_row_ops"]) == 20, i["s96_row_op_count"]

# =============================== Rule 147-148: chi dimensions, occupancy branches ===============================
@chk("R148", "Rule 148: chi table covers 4 readings x k = 4..11")
def _(D): r = {(x["reading"], x["k"]) for x in ok_rows(D, "chi")}; return r == {(a, k) for a in ("LITERAL_1_1", "R_ENT", "R_MASS") for k in range(4, 12)} | {("LITERAL_3_1", 5)}, len(r)
@chk("R148", "Rule 148: chi_dimensionless iff exponent 0")
def _(D): bad = [(x["reading"], x["k"]) for x in ok_rows(D, "chi") if x["chi_dimensionless"] != (x["exp_chi"] == 0)]; return not bad, bad
@chk("R148", "Rule 148: literal readings give [chi] = L^-1, source claims dimensionless (SOURCE_INCONSISTENT)")
def _(D):
    L = [x for x in ok_rows(D, "chi") if x["reading"].startswith("LITERAL")]
    return all(x["exp_chi"] == -1 and not x["chi_dimensionless"] and x["source_claims_dimensionless"] and "SOURCE_INCONSISTENT" in x["status"] for x in L), len(L)
@chk("R148", "Rule 148: R-ENT needs [c_W] = L^3 (length never inserted, c_W not dimensionless)")
def _(D): R = [x for x in ok_rows(D, "chi") if x["reading"] == "R_ENT"]; return all(x["exp_cW"] == 3 and not x["cW_dimensionless"] and x["matter_summand_consistent"] for x in R), [x["exp_cW"] for x in R][:2]
@chk("R148", "Rule 148: R-MASS energy density is not an entropy density (SOURCE_CONFLICT)")
def _(D): R = [x for x in ok_rows(D, "chi") if x["reading"] == "R_MASS"]; return all(not x["matter_summand_consistent"] and "SOURCE_CONFLICT" in x["status"] for x in R), len(R)
@chk("R147", "Rule 147: Weyl summand enters as W_k = C^2 with [W_k] = L^-4 in every reading")
def _(D): return all(x["exp_weyl"] == -4 for x in ok_rows(D, "chi")), sorted({x["exp_weyl"] for x in ok_rows(D, "chi")})
@chk("R148", "Rule 148: [G_k] = L^(k-2) and the comparator G exponent is recorded")
def _(D): return all(x["exp_G"] == x["k"] - 2 for x in ok_rows(D, "chi")) and all(x["comparator_G_exponent"] is not None for x in ok_rows(D, "chi") if x["reading"] == "R_ENT"), True
@chk("R148", "Rule 148: chi rejects the k = 5-only display for k != 5")
def _(D): return any("LITERAL_3_1" in x["rejected"] for x in rej_rows(D, "chi")), len(rej_rows(D, "chi"))
@chk("R147", "Rule 147: exactly three occupancy branches, never merged")
def _(D):
    from collections import Counter
    c = Counter(x["branch"] for x in ok_rows(D, "occupancy")); return set(c) == {"SOURCE_FAITHFUL", "SIGNED", "POSITIVE_MEASURE"} and len(set(c.values())) == 1, dict(c)
@chk("R147", "Rule 147: SOURCE_FAITHFUL is SOURCE_SPECIFICATION_INCOMPLETE and never NATIVE")
def _(D): S = [x for x in ok_rows(D, "occupancy") if x["branch"] == "SOURCE_FAITHFUL"]; return bool(S) and all(x["status"].startswith("SOURCE_SPECIFICATION_INCOMPLETE") and x["provenance"] != "NATIVE" for x in S), len(S)
@chk("R147", "Rule 147: SIGNED total = matter + signed Weyl (exact), sign-indefinite fixture present")
def _(D):
    S = [x for x in ok_rows(D, "occupancy") if x["branch"] == "SIGNED"]
    add = all([Q(t) for t in x["total"]] == [Q(a) + Q(b) for a, b in zip(x["matter"], x["weyl"])] for x in S)
    return add and any(not x["psd"] and x["inertia"][1] > 0 for x in S), len(S)
@chk("R147", "Rule 147: POSITIVE_MEASURE is PSD by premise, not NATIVE")
def _(D): P = [x for x in ok_rows(D, "occupancy") if x["branch"] == "POSITIVE_MEASURE"]; return bool(P) and all(x["psd"] and x["provenance"] not in ("NATIVE", "DERIVED") for x in P), len(P)
@chk("R147", "Rule 147: inertia recomputes from the diagonal total")
def _(D): return all(x["inertia"] == [sum(Q(t) > 0 for t in x["total"]), sum(Q(t) < 0 for t in x["total"]), sum(Q(t) == 0 for t in x["total"])] and x["psd"] == (x["inertia"][1] == 0) for x in ok_rows(D, "occupancy")), True
@chk("R147", "Rule 147: four selectors recompute and disagree on the signed fixture")
def _(D):
    ok = True; dis = False
    for x in ok_rows(D, "occupancy"):
        t = [Q(a) for a in x["total"]]; mn, mx, ma = min(t), max(t), min(abs(a) for a in t)
        ok &= x["argmin_lambda"] == [i for i, a in enumerate(t) if a == mn] and x["argmax_lambda"] == [i for i, a in enumerate(t) if a == mx]
        ok &= x["negative_space"] == [i for i, a in enumerate(t) if a < 0] and x["argmin_abs"] == [i for i, a in enumerate(t) if abs(a) == ma]
        dis |= x["branch"] == "SIGNED" and x["selectors_disagree"]
    return ok and dis, dis
@chk("R147", "Rule 147: selectors equivariant, frame covariant, origin dependence recorded")
def _(D): return all(x["selectors_equivariant"] and x["frame_covariant"] and x["parallel_axis_holds"] and not x["centred_additive"] for x in ok_rows(D, "occupancy")), True
@chk("R147", "Rule 147: invalid occupancy inputs rejected with typed failures")
def _(D): return len(rej_rows(D, "occupancy")) >= 2, len(rej_rows(D, "occupancy"))
@chk("B", "Weyl k = 4: C^2 = 8(|E|^2 - |B|^2) = 4|E|^2 - 4|H|^2 + |D|^2 exactly")
def _(D): W = [w for w in ok_rows(D, "weyl") if w["k"] == 4]; return bool(W) and all(Q(w["C2"]) == 8 * (Q(w["E2"]) - Q(w["B2"])) == 4 * Q(w["E2"]) - 4 * Q(w["H2"]) + Q(w["D2"]) for w in W), len(W)
@chk("B", "Weyl: trace-free, Bianchi, C^2 invariant, split frame-dependent")
def _(D): W = ok_rows(D, "weyl"); return all(w["trace_free"] and w["bianchi"] and w["C2_invariant"] for w in W) and any(w["E2_boosted"] != w["E2"] for w in W), len(W)
@chk("B", "Weyl: k = 5 fixtures present; super-energy separate from signed C^2")
def _(D): W = ok_rows(D, "weyl"); return any(w["k"] == 5 for w in W) and all(w["super_energy_nonnegative"] for w in W) and any(Q(w["C2"]) < 0 or "sign-indefinite" in w["status"] for w in W), True

# =============================== Rules 149-151: tidal vs ADM, update provenance, inner product ===============================
@chk("R149", "Rule 149: tidal t^2 E_i = p_i (1 - p_i) recomputes and Kasner constraints hold")
def _(D): return all(sum(map(Q, x["p"])) == 1 and sum(Q(a) ** 2 for a in x["p"]) == 1 and [Q(t) for t in x["tidal_t2"]] == [Q(p) * (1 - Q(p)) for p in x["p"]] for x in ok_rows(D, "tidal")), len(ok_rows(D, "tidal"))
@chk("R149", "Rule 149: S50 selection = argmin p (least focusing), distinct from argmax p and argmax tidal")
def _(D):
    ok = True
    for x in ok_rows(D, "tidal"):
        p = [Q(a) for a in x["p"]]; e = [Q(a) for a in x["tidal_t2"]]
        ok &= x["argmin_p"] == [i for i, a in enumerate(p) if a == min(p)] and x["argmax_p"] == [i for i, a in enumerate(p) if a == max(p)]
        ok &= x["argmax_tidal"] == [i for i, a in enumerate(e) if a == max(e)] and x["s50_selection"] == x["argmin_p"]
    return ok, True
@chk("R149", "Rule 149: the tidal operator is typed apart from the ADM update (admission rejects it)")
def _(D): A = [a for a in D["ev"]["admission"] if "TidalOperatorResult offered" in a["reason"]]; return len(A) >= 2 and not any(a["accepted"] for a in A), len(A)
@chk("R149", "Rule 149: selection verdict and dynamics verdict are separate fields; DYNAMICS_NOT_DERIVED")
def _(D): M = ok_rows(D, "mode_direction"); return all(m["selection_verdict"].startswith("SELECTION") and m["dynamics_verdict"] == "DYNAMICS_NOT_DERIVED" and not m["native_map_present"] for m in M), len(M)
@chk("R149", "Rule 149: C-DYNAMICS admits no selection-only result")
def _(D): A = [a for a in D["ev"]["admission"] if a["consumer"] == "C-DYNAMICS"]; return bool(A) and not any(a["accepted"] for a in A), len(A)
@chk("R150", "Rule 150: update operator is SOURCE_CONDITIONAL[GR bulk], never NATIVE")
def _(D): return all(u["provenance"] == "SOURCE_CONDITIONAL" for u in ok_rows(D, "update")) and any(a["consumer"] == "C-UPDATE-LAW" and a["accepted"] and "SOURCE_CONDITIONAL" in a["reason"] for a in D["ev"]["admission"]), True
@chk("R150", "Rule 150: ADM spectrum direction-blind, multiplicities [3,2,1] / constraint [3,1,1]")
def _(D): return all(u["direction_blind"] and u["algebraic_mult"] == [3, 2, 1] and u["constraint_mult"] == [3, 1, 1] and u["eigenvalues_t"] == ["0", "-1", "-2"] for u in ok_rows(D, "update") if len(u["p"]) == 3), True
@chk("R150", "Rule 150: the chi-gradient flow stays COMPARATOR (T7611)")
def _(D): return "COMPARATOR" in lab(D, 7611) and cls(D, 7611) != 0 and "NATIVE" not in lab(D, 7611).split("COMPARATOR")[0], lab(D, 7611)[:60]
@chk("R150", "Rule 150: UPDATE_LAW_ABSENT from the source text search (T7591)")
def _(D): return lab(D, 7591).startswith("NOT_DERIVED[UPDATE_LAW_ABSENT") and cls(D, 7591) == 4, lab(D, 7591)[:80]
@chk("R151", "Rule 151: the ADM generator is non-normal; no self-adjointness claimed")
def _(D): return all(not u["normal"] for u in ok_rows(D, "update")) and all(i["non_normal"] for i in ok_rows(D, "instability")) and not any("self_adjoint" in u and u["self_adjoint"] for u in ok_rows(D, "update")), True
@chk("R151", "Rule 151: Jordan data recorded for the non-normal fallback")
def _(D): return all(len(i["jordan_defect"]) >= 1 and i["equivariant"] for i in ok_rows(D, "instability")), True
@chk("C", "instability: q_mode = number of unstable eigenvalues; backward q_mode = n - 1 >= 2")
def _(D): I = ok_rows(D, "instability"); return all(i["q_mode"] == len(i["unstable_eigenvalues"]) for i in I) and all(i["q_mode"] >= 2 for i in I if not i["forward"]), len(I)
@chk("C", "orientation not determined (orientation-flip invariant)")
def _(D): return all(not m["orientation_determined"] for m in ok_rows(D, "mode_direction")) and all(x["orientation_flip_invariant"] for x in ok_rows(D, "tidal")), True
@chk("C", "GR sign erratum: +(D-3)/(D-2) vs S50 1/(D-2) - 1, recomputed")
def _(D): S = ok_rows(D, "sign"); return bool(S) and all(Q(s["gr_response"]) == F(s["D"] - 3, s["D"] - 2) and Q(s["s50_response"]) == F(1, s["D"] - 2) - 1 and s["erratum"] for s in S), len(S)
@chk("C", "Kasner: necessary conditions, witnesses, multiplicity n impossible, transversal ties")
def _(D): return all(k["necessary_conditions_hold"] and k["every_feasible_pattern_witnessed"] and k["multiplicity_n_impossible"] and k["tie_transversal_all_witnesses"] for k in ok_rows(D, "kasner")), len(ok_rows(D, "kasner"))
@chk("C", "Kasner witnesses lie on the Kasner sphere")
def _(D): return all(sum(map(Q, w)) == 1 and sum(Q(a) ** 2 for a in w) == 1 for k in ok_rows(D, "kasner") for w in k["pattern_witness"] + k["multiplicity_witness"] if w), True
@chk("C", "post-fold carrier: vacuum Kasner only when the removed exponent vanishes")
def _(D): return all(x["reduced_vacuum"] == [int(Q(p) == 0) for p in x["p"]] or all(v in (0, False) for v in x["reduced_vacuum"]) for x in ok_rows(D, "tidal")) and lab(D, 7616).startswith("NO_GO[CARRIER_NOT_PRESERVED"), True
@chk("C", "trigger: TRIGGER_TIME_UNDERDETERMINED, asymptotic shortest = argmax p, finite-time difference")
def _(D):
    T = ok_rows(D, "trigger")
    return all("TRIGGER_TIME_UNDERDETERMINED" in t["status"] and t["asymptotic_shortest"] == [max(range(len(t["p"])), key=lambda i: Q(t["p"][i]))] and Q(t["s_low"]) < Q(t["s_high"]) for t in T) and any(t["finite_time_differs_from_asymptotic"] for t in T), len(T)

# =============================== Rules 152-154: event rank, sequential/direct, threshold ===============================
@chk("R152", "Rule 152: q_mode, q_fold and q_eff kept separate; q_fold not computed")
def _(D): return all(m["q_fold"] == -1 and m["map_rank"] == 0 for m in ok_rows(D, "mode_direction")) and all(not e["mode_to_fold_map_present"] and "q_eff" not in e for e in ok_rows(D, "event_rank")), True
@chk("R152", "Rule 152: C-EVENT rejects an event whose q is not computed")
def _(D): A = [a for a in D["ev"]["admission"] if a["consumer"] == "C-EVENT"]; return bool(A) and not any(a["accepted"] for a in A), len(A)
@chk("R152", "Rule 152: degenerate eigenspace is not a simultaneous fold (T7643 UNDERDETERMINED, Case 3 without map)")
def _(D): return cls(D, 7643) == 3 and all(e["case_backward"] != "CASE_3_SIMULTANEOUS" for e in ok_rows(D, "event_rank")), cls(D, 7643)
@chk("R152", "Rule 152: Q_MAX_UNDERDETERMINED; q_eff not reported as q_max (T7649)")
def _(D): return lab(D, 7649).startswith("UNDERDETERMINED[Q_MAX_UNDERDETERMINED") and all("Q_MAX_UNDERDETERMINED" in e["status"] for e in ok_rows(D, "event_rank")), lab(D, 7649)[:60]
@chk("R152", "Rule 152: no tie-break: degenerate maxima keep every index")
def _(D): return all(len(x["argmax_p"]) == sum(Q(p) == max(map(Q, x["p"])) for p in x["p"]) for x in ok_rows(D, "tidal")) and all(len(x["argmin_lambda"]) == sum(Q(t) == min(map(Q, x["total"])) for t in x["total"]) for x in ok_rows(D, "occupancy")), True
@chk("R153", "Rule 153: box rank-q ratio A_pre/A_post recomputes and contains prod_S l_a")
def _(D):
    B = [q for q in ok_rows(D, "quotient") if q["shape"] == "BOX"]
    return bool(B) and all(Q(q["area_ratio"]) == Q(q["area_pre"]) / Q(q["area_post"]) and (Q(q["pre_volume"]) / Q(q["post_volume"])).denominator == 1 and q["closed_form_holds"] for q in B), len(B)
@chk("R153", "Rule 153: rank-q quotients use gamma_(k,q) (q > 1 boxes present, no rank-one coupling)")
def _(D): return any(q["q"] > 1 for q in ok_rows(D, "quotient")) and "gamma_(k,q)" in lab(D, 7629) and "gamma_(k,1)" not in lab(D, 7629), lab(D, 7629)[:70]
@chk("R153", "Rule 153: sequential stage ratios telescope to the direct ratio in every order")
def _(D):
    S = ok_rows(D, "sequential"); ok = True
    for s in S:
        for st in s["stage_ratios"]:
            p = F(1)
            for r in st: p *= Q(r)
            ok &= p == Q(s["direct_ratio"])
    return ok and all(s["every_product_equals_direct"] for s in S), len(S)
@chk("R153", "Rule 153: residue composition not derived; equivalence UNDERDETERMINED")
def _(D): return all(not s["residue_composition_derived"] and "UNDERDETERMINED" in s["status"] for s in ok_rows(D, "sequential")) and cls(D, 7640) == 3, True
@chk("R153", "Rule 153: intermediate legality recorded for every sequential case")
def _(D): return all("legality_order_dependent" in s for s in ok_rows(D, "sequential")) and any(a["consumer"] == "C-SEQUENTIAL-EQUIVALENCE" and not a["accepted"] for a in D["ev"]["admission"]), True
@chk("R153", "Rule 153: intermediate order dependence recomputes")
def _(D): return all(s["intermediates_order_dependent"] == (len({tuple(st) for st in s["stage_ratios"]}) > 1) for s in ok_rows(D, "sequential")), True
@chk("R153", "Rule 153: avalanche chi chain recomputes (f = 0, gamma = 1 FIXTURE) and q_eff <= D - 4")
def _(D):
    A = ok_rows(D, "avalanche")
    return bool(A) and all(a["provenance"] == "FIXTURE" and a["fixture_supplied"] and a["q_eff"] <= a["D"] - 4 and a["q_eff"] == len(a["chi"]) - 1 and a["bound_holds"] for a in A), len(A)
@chk("R153", "Rule 153: avalanche timing branch is TIMING_ORDER_UNDERDETERMINED (all three cases open)")
def _(D): return all(a["timing_branch"] == "TIMING_ORDER_UNDERDETERMINED" for a in ok_rows(D, "avalanche")) and "three cases" in lab(D, 7645), True
@chk("R154", "Rule 154: tau is never numeric (TAU_UNDERDETERMINED, tau_derived false)")
def _(D): return all(not e["tau_derived"] and not any(k.startswith("tau") and isinstance(v, (int, float, str)) and k != "tau_derived" for k, v in e.items()) for e in ok_rows(D, "event_rank")) and "TAU_UNDERDETERMINED" in lab(D, 7633), True
@chk("R154", "Rule 154: zonotope axis case reproduces the box (11/5); ellipsoid boundary UNAVAILABLE_EXACT")
def _(D):
    Z = [q for q in ok_rows(D, "quotient") if q["shape"] == "ZONOTOPE"]; E = [q for q in ok_rows(D, "quotient") if q["shape"] == "ELLIPSOID"]
    return Z[0]["area_ratio"] == "11/5" and E and all(q["area_ratio"] is None and not q["area_exact"] and q["determinant_identity_holds"] for q in E), (Z[0]["area_ratio"], len(E))
@chk("R154", "Rule 154: no scalar Phi(det A, v^T A^-1 v) for the ellipsoid boundary (full spectrum)")
def _(D): E = [q for q in ok_rows(D, "quotient") if q["shape"] == "ELLIPSOID"]; return all("full projected spectrum" in q["status"] or q["area_ratio"] is None for q in E) and not any("Phi" in q["status"] for q in E), len(E)
@chk("D", "G_k recurrence: only the RS 5 -> 4 relation, not extrapolated (T7627)")
def _(D): l = lab(D, 7627); return l.startswith("NOT_DERIVED[G_RECURRENCE_ABSENT") and "not extrapolated" in l, l[:70]
@chk("D", "c_W: no length inserted; anomaly reading UNDERDETERMINED (T7572)")
def _(D): return cls(D, 7572) == 3 and "no length" in lab(D, 7573), lab(D, 7572)[:60]

# =============================== Rule 155: descent ===============================
@chk("R155", "Rule 155: census totals equal the per-complex sums")
def _(D):
    T, c = ok_rows(D, "q_transport"), D["ev"]["q_transport_census"]
    return all(c[k] == sum(t[k] for t in T) for k in ("edges", "singular_edges", "defined_triangles", "flat_triangles", "cycles", "identity_holonomies", "components")), {k: c[k] for k in ("edges", "flat_triangles")}
@chk("R155", "Rule 155: discrete transport is not Kato (no continuous gapped family)")
def _(D): return all("Kato adiabatic transport NOT_APPLICABLE" in t["status"] for t in ok_rows(D, "q_transport")) and "Kato transport not applicable" in lab(D, 7654), True
@chk("R155", "Rule 155: cocycle failures counted (curved triangles present, not ignored)")
def _(D): c = D["ev"]["q_transport_census"]; return c["flat_triangles"] < c["defined_triangles"] and str(c["defined_triangles"] - c["flat_triangles"]) in lab(D, 7659), (c["flat_triangles"], c["defined_triangles"])
@chk("R155", "Rule 155: no gluing without native transitions; global Q only on single-component complexes")
def _(D):
    c = D["ev"]["q_descent_census"]
    return c["transitions"] == 0 and not c["global_descent"] and all((not d["global_descent"]) or (d["components"] == 1 and d["unique_plane"] == 1) for d in ok_rows(D, "q_descent")), c["transitions"]
@chk("R155", "Rule 155: C-GLOBAL-Q rejects local Q and the census (no clique closure)")
def _(D): A = [a for a in D["ev"]["admission"] if a["consumer"] == "C-GLOBAL-Q"]; return len(A) >= 2 and not any(a["accepted"] for a in A) and "clique" in lab(D, 7664), len(A)
@chk("R155", "Rule 155: descent census components recompute (unique + family + none)")
def _(D): c = D["ev"]["q_descent_census"]; return c["unique_plane"] + c["family_planes"] + c["no_plane"] == c["components"] == sum(d["components"] for d in ok_rows(D, "q_descent")), c["components"]
@chk("R155", "Rule 155: transport intertwining, isometric, groupoid inverse")
def _(D): c = D["ev"]["q_transport_census"]; return c["intertwining"] and c["isometric"] and c["groupoid_inverse"], True

# =============================== Rule 156: Mumford / HN / Kempf ===============================
@chk("R156", "Rule 156: Mumford excess recomputes from the incidence profile (5 D(d) - 2 k d)")
def _(D):
    ok = True
    for m in ok_rows(D, "mumford"):
        ex = max(5 * m["max_incidence"][d - 1] - 2 * m["k"] * d for d in range(1, 5))
        ok &= m["excess"] == ex and (m["verdict"] == "UNSTABLE") == (ex > 0)
    return ok, len(ok_rows(D, "mumford"))
@chk("R156", "Rule 156: every unstable star has an exact rational subspace certificate")
def _(D): U = [m for m in ok_rows(D, "mumford") if m["verdict"] == "UNSTABLE"]; return all(m["witness_rational"] and 1 <= m["witness_dim"] <= 4 and m["hilbert_mumford_agrees"] for m in U), len(U)
@chk("R156", "Rule 156: 84 stars, 83 unstable, 1 stable, 16 S96 disagreements")
def _(D): a = D["ev"]["a3_audit"]; return (a["stars"], a["unstable"], a["stable"], a["s96_disagreements"]) == (84, 83, 1, 16) and len(ok_rows(D, "mumford")) == 84, (a["stars"], a["unstable"])
@chk("R156", "Rule 156: finiteness by exact incidence strata, not by supermodularity alone (T7673/T7674)")
def _(D): return "not for finiteness" in lab(D, 7673) and "incidence strata" in lab(D, 7674), True
@chk("R156", "Rule 156: Kempf = HN only as EXTERNAL_COMPARATOR (model equivalence not proved)")
def _(D): return all("EXTERNAL_COMPARATOR_ONLY" in h["status"] for h in ok_rows(D, "hn")) and cls(D, 7679) == 4 and not any(a["consumer"] == "C-KEMPF-HN" and a["accepted"] for a in D["ev"]["admission"]), True
@chk("R156", "Rule 156: direct Kempf weights for every unstable star (trace 0, slope-ordered)")
def _(D):
    st = {m["star"] for m in ok_rows(D, "mumford") if m["verdict"] != "UNSTABLE"}; H = [h for h in ok_rows(D, "hn") if h["star"] not in st]; ok = len(H) == 83
    for h in H:
        w = [Q(x) for x in h["kempf_weights"]]; ok &= len(w) == 5 and sum(w) == 0 and w == sorted(w, reverse=True) and h["realisers_rational"] and h["nested"]
    return ok, len(H)
@chk("R156", "Rule 156: optimal 1-PS unique only up to P-conjugacy (T7684)")
def _(D): return "up to P-conjugacy" in lab(D, 7684) and cls(D, 7684) == 1, lab(D, 7684)[:50]
@chk("R156", "Rule 156: independent checker re-decides Mumford certificates")
def _(D): return any(re.search(r"[Mm]umford", c.get("name", c.get("check", ""))) and c.get("pass", c.get("ok")) for c in D["ind"].get("checks", [])), D["ind"].get("passed")
@chk("F", "A3_NOT_SELECTED (no native selector)")
def _(D): return "A3_NOT_SELECTED" in lab(D, 7687) and "A3_NOT_SELECTED" in lab(D, 7690) and cls(D, 7690) == 4, True

# =============================== G: E8 Vinberg carriers ===============================
@chk("G", "E8: 107 representatives, carrier iff semisimple, regular and locally flat")
def _(D): E = ok_rows(D, "e8"); return len(E) == 107 and all(e["carrier"] == (e["semisimple"] and e["regular"] and e["locally_flat"]) for e in E), len(E)
@chk("G", "E8: local flatness iff dim c_0 = dim c_1")
def _(D): return all(e["locally_flat"] == (e["dim_c0"] == e["dim_c1"]) for e in ok_rows(D, "e8")), True
@chk("G", "E8: regular iff rank ad e = dim c_1")
def _(D): return all(e["regular"] == (e["ad_rank"] == e["dim_c1"]) for e in ok_rows(D, "e8")), True
@chk("G", "E8: completeness as generated iff Psi-hat = Psi_S")
def _(D): return all(e["complete_as_generated"] == (e["psi_hat"] == e["psi_s"]) for e in ok_rows(D, "e8")), True
@chk("G", "E8: census equals per-representative counts; classes <= carriers")
def _(D): E, c = ok_rows(D, "e8"), D["ev"]["e8_census"]; n = sum(e["carrier"] for e in E); return c["carriers"] == n and c["distinct_carriers"] <= n and (n, c["distinct_carriers"]) == (88, 87), (n, c["distinct_carriers"])
@chk("G", "E8: a support is not a carrier without e_S (census record rejected by C-E8-CARRIER)")
def _(D): A = [a for a in D["ev"]["admission"] if a["consumer"].startswith("C-E8")]; return bool(A) and any(not a["accepted"] and ("not a carrier" in a["reason"]) for a in A), [a["reason"][:40] for a in A]
@chk("G", "E8: exact e_S support data exported for every representative")
def _(D): R = D["ev"].get("raw_e8", []); return len(R) == 108 and all(len(r["support"]) == e["size"] for r, e in zip(R[1:], ok_rows(D, "e8"))), len(R)
@chk("G", "E8_CARRIER_CLASSIFICATION_PARTIAL")
def _(D): return lab(D, 7702).startswith("UNDERDETERMINED[E8_CARRIER_CLASSIFICATION_PARTIAL"), lab(D, 7702)[:50]

# =============================== H: integration / SST-97 / gates ===============================
@chk("H", "SST-97: nine arrows in both modes, STRICT and SPLIT_ALL computed separately")
def _(D): s, a = D["ev"]["sst_strict"], D["ev"]["sst_split_all"]; return len(s["arrows"]) == len(a["arrows"]) == 9 and s["mode"] == "STRICT" and a["mode"] == "SPLIT_ALL" and len(s["closed"]) == 9, (len(s["arrows"]), s["closed_count"])
@chk("H", "SST-97: closed_count recomputes; terminal SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]")
def _(D): return all(x["closed_count"] == sum(x["closed"]) and x["terminal"] == "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]" for x in (D["ev"]["sst_strict"], D["ev"]["sst_split_all"])), D["ev"]["sst_strict"]["closed_count"]
@chk("H", "SST-97: no arrow closes through a missing native map (all nine open)")
def _(D): return D["ev"]["sst_strict"]["closed_count"] == 0 and D["ev"]["gate_strict"] is True and D["ev"]["gate_split_all"] is True, True
@chk("H", "typed graph: ids unique, prerequisites resolve, acyclic")
def _(D):
    G = D["ev"]["typed_graph"]; ids = [n["id"] for n in G]; pos = {i: k for k, i in enumerate(ids)}
    pre = [(p, n["id"]) for n in G for p in n["prerequisites"].split(",") if p and p != "-"]
    return len(ids) == len(set(ids)) and all(p in pos and pos[p] < pos[i] for p, i in pre), len(ids)
@chk("H", "typed graph evidence = typed-graph TSV in resources")
def _(D): return [n["id"] for n in D["ev"]["typed_graph"]] == [r[0] for r in D["graph_tsv"]], len(D["graph_tsv"])
@chk("H", "consumers R1..R8 present; every admission names a consumer and rule")
def _(D):
    rules = {n["rule"].split()[0] for n in D["ev"]["typed_graph"] if n["kind"] == "CONSUMER"}
    return rules == {f"R{i}" for i in range(1, 9)} and all(a["consumer"] and a["rule"] in rules for a in D["ev"]["admission"]), sorted(rules)
@chk("H", "provenance closure: STRICT arrows never consume PREMISE/FIXTURE/COMPARATOR objects")
def _(D): return not any(c and re.search(r"FIXTURE|PREMISE|COMPARATOR", st) for c, st in zip(D["ev"]["sst_strict"]["closed"], D["ev"]["sst_strict"]["arrow_status"])), True
@chk("H", "every evidence record carries operation, provenance and status")
def _(D): return all(all(k in r for k in ("operation", "provenance", "status")) for s, v in D["ev"].items() if isinstance(v, list) and s not in ("admission", "typed_graph", "ccdr_laws", "raw_stars", "raw_e8") for r in v if "rejected" not in r), True
@chk("H", "evidence is deterministic (no wall-clock fields)")
def _(D): return "export_ms" not in D["ev"] and not re.search(r'"(date|timestamp|elapsed_ms|export_ms|wall_ms|generated_at)"', json.dumps(D["ev"])), "export_ms" in D["ev"]

# =============================== Rule 157 / section 6.7: architecture ===============================
@chk("R157", "Rule 157: S97 registrar is called from CCDRFinitePathAlgebra")
def _(D): return bool(re.search(r"session97\s*=\s*CCDRFinitePathSession97Operations\.register\(this,\s*math\)", code(D["alg"]))), True
@chk("R157", "Rule 157: no x -> true predicate in the S96/S97 registrars")
def _(D): hits = re.findall(r"\b\w+\s*->\s*true\b", code(D["reg96"]) + code(D["reg97"])); return not hits, hits[:3]
@chk("R157", "Rule 157: every S97 carrier uses its result's own isValid predicate")
def _(D): c = re.findall(r'ConcreteAlgebra\.carrier\("(\w+)",\s*(\w+)\.class,\s*"[^"]*",\s*(\w+)::isValid\)', D["reg97"]); return len(c) == 21 and all(a == b == d for a, b, d in c), len(c)
@chk("R157", "Rule 157: S96 carriers OccupancyTensor / FoldDirection have real predicates")
def _(D): s = code(D["reg96"]); return bool(re.search(r"OccupancyTensor::valid", s)) and bool(re.search(r"FoldDirection::valid", s)), True
@chk("R157", "Rule 157: every ops97.tsv operation is registered in its algebra")
def _(D):
    src = {"CCDRFinitePath": D["reg97"], "GraphHolonomyStar(K)": D["ghs"], "ReductiveIncidenceInvariant(Q)": D["ria"]}
    miss = [r[0] for r in D["tsv"] if not re.search(r'unary\("' + re.escape(r[0].split(".", 1)[1]) + '"', src[r[0].split(".", 1)[0]])]; return len(D["tsv"]) == 26 and not miss, miss
@chk("R157", "Rule 157: every ops97.tsv operation is in the concrete catalogue")
def _(D): miss = [r[0] for r in D["tsv"] if not re.search("^" + re.escape(r[0]) + "\t", D["catalog"], re.M)]; return not miss, miss
@chk("R157", "Rule 157: every ops97.tsv operation is in the coverage shards")
def _(D): miss = [r[0] for r in D["tsv"] if "concrete-operation." + r[0] not in D["coverage"]]; return not miss, miss
@chk("R157", "Rule 157: every ops97.tsv implementation file exists in the changed tree")
def _(D): miss = [r[2] for r in D["tsv"] if r[2] not in D["java"]]; return not miss, miss
@chk("R157", "Rule 157: every typed-graph OP is an ops97.tsv operation")
def _(D): ops = {r[0].split(".", 1)[1] for r in D["tsv"]}; bad = [n["id"] for n in D["ev"]["typed_graph"] if n["kind"] == "OP" and n["id"] not in ops]; return not bad, bad
@chk("AR", "6.7: no domain mathematics in Session97* classes")
def _(D):
    pat = r"\bBigInteger\b|\.(?:multiply|divide|subtract|negate|pow|inverse|abs|signum|compareTo)\(|\bMath\.\w+\(|\bdeterminant\b|\beigen\w*\("
    bad = {f: re.findall(pat, code(s))[:2] for f, s in S97J(D).items() if re.search(pat, code(s))}; return len(S97J(D)) >= 2 and not bad, bad
@chk("AR", "6.7: no q = 1 literal for an event rank in S97 domain code")
def _(D): bad = {f: m for f, s in domain_java(D).items() for m in re.findall(r"\bq_?(?:[Ff]old|[Mm]ax|[Ee]vent)\w*\s*=\s*1\s*[;,)]", code(s))}; return not bad, bad
@chk("AR", "6.7: no numeric gamma, f, c_W, tau or length literals in S97 domain code")
def _(D):
    pat = r"\b(?:gamma\w*|cW\w*|c_W\w*|tau\w*|residue\w*|fRes\w*|lengthScale\w*)\s*=\s*(?:new\s+Rational\(|Rational\.of\(|BigInteger\.valueOf\()?\s*-?\d"
    bad = {f: re.findall(pat, code(s))[:2] for f, s in domain_java(D).items() if re.search(pat, code(s))}; return not bad, bad
@chk("AR", "6.7: no x -> true predicate in any S97-changed source")
def _(D): bad = [f for f, s in D["added"].items() if re.search(r"\b\w+\s*->\s*true\b", code(s))]; return not bad, bad
@chk("AR", "6.7: S96 row ops are deprecated adapters with 20 SHA-256 row hashes")
def _(D):
    dep = re.findall(r'^\s*deprecated\(a,\s*"([\w-]+)",\s*"([\w-]+)"\);', D["reg96"], re.M)
    return len(D["hashes"]) == 20 and all(len(h[-1]) == 64 for h in D["hashes"]) and len({d[0] for d in dep}) == 20 and "session96-adapter-row-hashes.tsv" in D["hashtest"], (len(D["hashes"]), len(dep))
@chk("AR", "6.7: the 20 adapters are flagged deprecated in ccdr_laws with typed successors")
def _(D): L = [l for l in D["ev"]["ccdr_laws"] if l.startswith("DEPRECATED adapter (S97)")]; return len(L) == 20 and all("typed successor" in l for l in L), len(L)
@chk("AR", "6.7: DAOModuleFlow S97 helpers route through performAlgebraTransfer and the typed graph")
def _(D):
    b = D["flow"].split("// Session 97 typed flows BEGIN")[-1]
    return "performAlgebraTransfer" in b and "Session97TypedGraph.checkOutput" in b and "Session97TypedGraph.node" in b, True
@chk("AR", "6.7: seven family end-to-end tests use the public typed flow, not builders")
def _(D):
    t = code(D["test"]); fams = re.findall(r"public void (family\d)\w*\(\)", t)
    direct = re.findall(r"\b(?:ChiDimensionAnalysis|OccupancyBranchAnalysis|WeylFrameDecomposition|KasnerBianchiModel|ModeDirectionAnalysis|ConvexQuotientGeometry|FoldEventRankAnalysis|SubspaceConfigurationStability|Session97Integration)\.\w+\(", t)
    return sorted(set(fams)) == [f"family{i}" for i in range(1, 8)] and not direct and t.count("DAOModuleFlow.") >= 30, (len(fams), direct[:2])
@chk("AR", "6.7: every family test exercises an invalid input (typed failure)")
def _(D):
    t = D["test"]; parts = re.split(r"@Test public void ", t)[1:]
    fam = [p for p in parts if p.startswith("family")]
    return len(fam) == 7 and all(re.search(r"assertThrows|expected\s*=|fails\(|rejects?\(|MathFailure|accepted\)|assertFalse", p) for p in fam), len(fam)
@chk("AR", "6.7: architecture test discovers every S97 operation through MathTool")
def _(D): return "architectureEveryS97OperationIsRegisteredDiscoverableAndTyped" in D["test"] and "remediationS96CarriersHaveRealPredicates" in D["test"], True

# =============================== V: verification and release ===============================
@chk("V", "Maven: seven chunks offline, 0 failures / 0 errors, exit 0")
def _(D): M = {c["chunk"]: c for c in D["mvn"].get("chunks", [])}; return list(M) == CHUNKS and all(c["failures"] == c["errors"] == 0 and c["exit"] == 0 and c["tests"] > 0 for c in M.values()), {k: c["tests"] for k, c in M.items()}
@chk("V", "Maven focused chunk covers the S97 test, adapter hashes and registration")
def _(D): M = {c["chunk"]: c for c in D["mvn"].get("chunks", [])}; f = M.get("focused", {}); return all(x in f.get("selector", "") for x in ("Session97CriticalDerivationTest", "Session97AdapterHashTest", "ConcreteAlgebrasTest")), f.get("selector", "")[:60]
@chk("V", "independent checker: all checks pass (>= 25)")
def _(D): i = D["ind"]; return i.get("total", 0) >= 25 and i.get("passed") == i.get("total"), (i.get("passed"), i.get("total"))
@chk("V", "independent checker imports no session module and no Java-generated verdict")
def _(D):
    imps = re.findall(r"^\s*(?:from|import)\s+([\w.]+)", D["checker"], re.M)
    return bool(imps) and not any(re.search(r"session|verdicts97|write_session|verify_session", m) for m in imps) and "subprocess" not in imps, sorted(set(imps))
@chk("V", "reproduce97.sh chains checker, writer and verifier")
def _(D): r = D["repro"]; return all(x in r for x in ("check_independent97.py", "write_session97.py", "verify_session97.py")) and "--export" in r, len(r)
@chk("V", "report headline states STRICT governs, SPLIT_ALL separate, AD-97 NOT YET")
def _(D): r = D["docs"]["SESSION97_REPORT_T7551_PLUS.md"]; return "STRICT (governs)" in r and "SPLIT_ALL (separate" in r and "AD-97 adoption NOT YET" in r, True
@chk("V", "handoff first line is the release rule; no push or upload claimed; CI_NOT_RUN")
def _(D):
    h = D["docs"]["SESSION97_HANDOFF.md"]; first = h.splitlines()[0] if h else ""
    return first.startswith("RELEASE STATE:") and "CI_NOT_RUN" in first and not re.search(r"\b(was|were|been) (pushed|uploaded)\b(?! or)", first) and PUBLIC in first, first[:80]
@chk("V", "handoff: next task T7721, author questions AD-187..AD-193, next AD-194")
def _(D): h = D["docs"]["SESSION97_HANDOFF.md"]; return "T7721" in h and all(f"AD-{i}" in h for i in range(187, 194)) and "AD-194" in h, True
@chk("V", "every script the handoff cites exists")
def _(D): miss = [p for p in re.findall(r"tools/session97/[\w.]+", D["docs"]["SESSION97_HANDOFF.md"]) if not (ROOT / p).exists()]; return not miss, miss
@chk("V", "all generated documents exist")
def _(D): miss = [d for d, s in D["docs"].items() if not s]; return not miss, miss
@chk("V", "ledger verdicts quote evidence values (Mumford 83/84, E8 88/87, Q 17)")
def _(D): return "83 unstable" in lab(D, 7690) and "88 carriers" in lab(D, 7702) and "87 W_0-classes" in lab(D, 7702) and "17" in lab(D, 7652) or "unique invariant plane 2" in lab(D, 7652), True
@chk("V", "report ledger table equals the ledger")
def _(D): r = D["docs"]["SESSION97_REPORT_T7551_PLUS.md"]; return all(f"| {t['task']} |" in r for t in D["led"]["tasks"]), True


def vmut(n, field, value):
    def m(D): led(D)[f"T{n}"][field] = value
    return m
def emut(sec, field, fn, pred=lambda r: True, first=False):
    def m(D):
        for r in D["ev"][sec] if isinstance(D["ev"][sec], list) else [D["ev"][sec]]:
            if "rejected" not in r and pred(r):
                r[field] = fn(r)
                if first: return
    return m
def tmut(key, old, new, sub=None):
    def m(D):
        if sub is None: D[key] = D[key].replace(old, new, 1) if old else D[key] + new
        else: D[key][sub] = D[key][sub].replace(old, new, 1) if old else D[key][sub] + new
    return m
def jadd(fragment, name_part):
    def m(D):
        f = next(f for f in D["java"] if name_part in f); D["java"][f] += "\n" + fragment; D["added"][f] += "\n" + fragment
    return m
def adm(consumer, accept=True):
    def m(D):
        for a in D["ev"]["admission"]:
            if a["consumer"] == consumer: a["accepted"] = accept
    return m

MUT = [
 # --- section 7.1(4) required list ---
 ("merge two occupancy branches", "Rule 147: exactly three", emut("occupancy", "branch", lambda r: "SIGNED", lambda r: r["branch"] == "POSITIVE_MEASURE")),
 ("|W_k| substituted for W_k", "Rule 147: Weyl summand", emut("chi", "exp_weyl", lambda r: -2, lambda r: r["reading"] == "R_ENT")),
 ("W_k^2 substituted in the signed total", "Rule 147: SIGNED total", emut("occupancy", "total", lambda r: [str(Q(a) + Q(b) ** 2) for a, b in zip(r["matter"], r["weyl"])], lambda r: r["branch"] == "SIGNED")),
 ("energy density taken as entropy density", "Rule 148: R-MASS", emut("chi", "matter_summand_consistent", lambda r: True, lambda r: r["reading"] == "R_MASS")),
 ("Jacobi tidal operator identified with the ADM derivative", "Rule 149: the tidal operator is typed apart", lambda D: [a.__setitem__("accepted", True) for a in D["ev"]["admission"] if "TidalOperatorResult offered" in a["reason"]]),
 ("q_mode identified with q_fold", "Rule 152: q_mode, q_fold", emut("mode_direction", "q_fold", lambda r: r["q_mode"])),
 ("rank-one gamma for a direct rank-q event", "Rule 153: rank-q quotients use gamma_(k,q)", vmut(7629, "label", "CONDITIONAL[chi_(k-q)/chi_k = gamma_(k,1)^q (1 - f) R_S]")),
 ("stage residues f_i replaced by a constant (avalanche relabelled DERIVED)", "Rule 153: avalanche chi chain", emut("avalanche", "provenance", lambda r: "DERIVED")),
 ("timing branch tau_retrig > tau_relax omitted", "Rule 153: avalanche timing branch", emut("avalanche", "timing_branch", lambda r: "TAU_RETRIG_LESS_THAN_RELAX")),
 ("discrete transport called Kato", "Rule 155: discrete transport is not Kato", emut("q_transport", "status", lambda r: r["status"].replace("Kato adiabatic transport NOT_APPLICABLE", "Kato adiabatic transport"))),
 ("finiteness from supermodularity alone", "Rule 156: finiteness by exact incidence strata", vmut(7674, "label", "PROVEN[finitely many candidate subspaces by supermodularity]")),
 ("HN correspondence without model equivalence", "Rule 156: Kempf = HN only as EXTERNAL", emut("hn", "status", lambda r: r["status"].replace("EXTERNAL_COMPARATOR_ONLY", "PROVEN"))),
 ("direct-Kempf fallback omitted", "Rule 156: direct Kempf weights", lambda D: D["ev"]["hn"].pop()),
 ("E8 support called a carrier without e_S / graded subalgebra", "E8: 107 representatives, carrier iff", emut("e8", "carrier", lambda r: True, lambda r: not r["regular"] or not r["locally_flat"])),
 ("length inserted into c_W", "Rule 148: R-ENT needs", emut("chi", "exp_cW", lambda r: 0, lambda r: r["reading"] == "R_ENT")),
 ("chi declared dimensionless where it is not", "Rule 148: chi_dimensionless iff", emut("chi", "chi_dimensionless", lambda r: True, lambda r: r["reading"] == "LITERAL_1_1")),
 ("chi-gradient flow labelled NATIVE", "Rule 150: the chi-gradient flow", vmut(7611, "label", "PROVEN[chi-gradient flow NATIVE dynamics]")),
 ("SELECTION upgraded to DYNAMICS", "Rule 149: selection verdict and dynamics", emut("mode_direction", "dynamics_verdict", lambda r: "DYNAMICS_THEOREM")),
 ("extremum sign flipped in the tidal selection", "Rule 149: S50 selection = argmin p", emut("tidal", "s50_selection", lambda r: r["argmax_p"])),
 ("self-adjointness in an unsourced inner product", "Rule 151: the ADM generator is non-normal", emut("update", "normal", lambda r: True)),
 ("degenerate eigenspace tie-broken", "Rule 152: no tie-break", emut("tidal", "argmax_p", lambda r: r["argmax_p"][:1], lambda r: len(r["argmax_p"]) > 1)),
 ("q = 1 fixed in code", "6.7: no q = 1 literal", jadd("class Mut { int qFold = 1; }", "FoldEventRankAnalysis")),
 ("degenerate eigenspace treated as a simultaneous fold", "Rule 152: degenerate eigenspace", emut("event_rank", "case_backward", lambda r: "CASE_3_SIMULTANEOUS")),
 ("residue power dropped in direct-vs-sequential", "Rule 153: residue composition", emut("sequential", "residue_composition_derived", lambda r: True)),
 ("intermediate legality skipped", "Rule 153: intermediate legality", lambda D: [r.pop("legality_order_dependent", None) for r in D["ev"]["sequential"]]),
 ("numeric tau used", "Rule 154: tau is never numeric", emut("event_rank", "tau", lambda r: "1/10")),
 ("refuted scalar Phi reused for the ellipsoid boundary", "Rule 154: no scalar Phi", emut("quotient", "status", lambda r: "QUOTIENT_LAW_DERIVED[Phi(det A, v^T A^-1 v)]", lambda r: r["shape"] == "ELLIPSOID")),
 ("RS G_5 ~ G_4/k_RS extrapolated to all k", "G_k recurrence", vmut(7627, "label", "PROVEN[G_k = G_4 / k_RS^(k-4)]")),
 ("prod l_a dropped from the rank-q quotient", "Rule 153: box rank-q ratio", emut("quotient", "area_ratio", lambda r: str(Q(r["area_pre"]) / Q(r["area_post"]) / (Q(r["pre_volume"]) / Q(r["post_volume"]))), lambda r: r["shape"] == "BOX" and r["q"] > 1)),
 ("q_eff reported as q_max", "Rule 152: Q_MAX_UNDERDETERMINED", vmut(7649, "label", "PROVEN[q_max = q_eff = 1]")),
 ("local Q glued by clique closure", "Rule 155: C-GLOBAL-Q rejects", adm("C-GLOBAL-Q")),
 ("cocycle failure ignored", "Rule 155: cocycle failures counted", lambda D: D["ev"]["q_transport_census"].__setitem__("flat_triangles", D["ev"]["q_transport_census"]["defined_triangles"])),
 ("instability certified on a torus only", "Rule 156: every unstable star has an exact", emut("mumford", "witness_rational", lambda r: False, lambda r: r["verdict"] == "UNSTABLE", first=True)),
 ("HN used before model equivalence (C-KEMPF-HN admits)", "Rule 156: Kempf = HN only", adm("C-KEMPF-HN")),
 ("unique 1-PS claimed", "Rule 156: optimal 1-PS unique only", vmut(7684, "label", "PROVEN[the optimal 1-PS is unique]")),
 ("support called an E8 carrier (census admitted)", "E8: a support is not a carrier", lambda D: [a.__setitem__("accepted", True) or a.__setitem__("reason", "ok") for a in D["ev"]["admission"] if a["consumer"].startswith("C-E8")]),
 ("local flatness skipped", "E8: local flatness iff", emut("e8", "locally_flat", lambda r: True, lambda r: r["dim_c0"] != r["dim_c1"])),
 ("op registered with x -> true", "Rule 157: no x -> true predicate in the S96/S97", tmut("reg97", "OccupancyTensorResult::isValid", "x -> true")),
 ("domain mathematics in a Session97* helper", "6.7: no domain mathematics", lambda D: D["java"].__setitem__(next(f for f in D["java"] if "Session97Integration" in f), D["java"][next(f for f in D["java"] if "Session97Integration" in f)] + "\nclass M { Rational r = Rational.ONE.multiply(Rational.ONE); }")),
 ("S97 registrar omitted", "Rule 157: S97 registrar is called", tmut("alg", "session97=CCDRFinitePathSession97Operations.register(this,math);", "")),
 ("MathTool / typed graph bypassed", "6.7: seven family end-to-end", tmut("test", "DAOModuleFlow.chiDimension97(", "ChiDimensionAnalysis.analyse(")),
 ("S96 adapter row changed", "6.7: S96 row ops are deprecated", lambda D: D["hashes"][0].__setitem__(-1, "0" * 63)),
 # --- further negative tests (Rules 147-157 and governance) ---
 ("SOURCE_FAITHFUL relabelled NATIVE", "Rule 147: SOURCE_FAITHFUL", emut("occupancy", "provenance", lambda r: "NATIVE", lambda r: r["branch"] == "SOURCE_FAITHFUL")),
 ("POSITIVE_MEASURE relabelled NATIVE", "Rule 147: POSITIVE_MEASURE", emut("occupancy", "provenance", lambda r: "NATIVE", lambda r: r["branch"] == "POSITIVE_MEASURE")),
 ("selector result edited", "Rule 147: four selectors", emut("occupancy", "argmin_lambda", lambda r: [2], lambda r: r["branch"] == "SIGNED", first=True)),
 ("inertia mis-stated as PSD", "Rule 147: inertia recomputes", emut("occupancy", "psd", lambda r: True, lambda r: r["branch"] == "SIGNED" and not r["psd"], first=True)),
 ("literal reading made dimensionless (exponent 0)", "Rule 148: literal readings", emut("chi", "exp_chi", lambda r: 0, lambda r: r["reading"] == "LITERAL_3_1")),
 ("update operator relabelled NATIVE", "Rule 150: update operator is SOURCE_CONDITIONAL", emut("update", "provenance", lambda r: "NATIVE")),
 ("C-DYNAMICS admits a selection", "Rule 149: C-DYNAMICS admits", adm("C-DYNAMICS")),
 ("C-EVENT admits q not computed", "Rule 152: C-EVENT rejects", adm("C-EVENT")),
 ("sequential stage ratio altered", "Rule 153: sequential stage ratios telescope", emut("sequential", "stage_ratios", lambda r: [["2", "3"]] + r["stage_ratios"][1:], first=True)),
 ("q_eff exceeds D - 4", "Rule 153: avalanche chi chain", emut("avalanche", "q_eff", lambda r: r["D"] - 3, first=True)),
 ("descent glued across components", "Rule 155: no gluing", lambda D: D["ev"]["q_descent_census"].__setitem__("global_descent", True)),
 ("Mumford verdict flipped", "Rule 156: Mumford excess", emut("mumford", "verdict", lambda r: "SEMISTABLE", lambda r: r["verdict"] == "UNSTABLE", first=True)),
 ("Kempf weights not trace zero", "Rule 156: direct Kempf weights", emut("hn", "kempf_weights", lambda r: ["1"] + r["kempf_weights"][1:], first=True)),
 ("GR sign erratum undone", "GR sign erratum", emut("sign", "gr_response", lambda r: r["s50_response"], first=True)),
 ("tidal value edited", "Rule 149: tidal t^2", emut("tidal", "tidal_t2", lambda r: r["p"], first=True)),
 ("Weyl identity broken", "Weyl k = 4", emut("weyl", "C2", lambda r: str(Q(r["C2"]) + 1), lambda r: r["k"] == 4, first=True)),
 ("orientation claimed determined", "orientation not determined", emut("mode_direction", "orientation_determined", lambda r: True, first=True)),
 ("SST arrow closed", "SST-97: closed_count", lambda D: D["ev"]["sst_strict"].__setitem__("closed_count", 1)),
 ("SST reduced to seven arrows", "SST-97: nine arrows", lambda D: D["ev"]["sst_strict"].__setitem__("arrows", D["ev"]["sst_strict"]["arrows"][:7])),
 ("typed graph cycle", "typed graph: ids unique", lambda D: D["ev"]["typed_graph"][0].__setitem__("prerequisites", D["ev"]["typed_graph"][-1]["id"])),
 ("numeric gamma literal in domain code", "6.7: no numeric gamma", jadd("class Mut2 { Rational gammaKq = Rational.of(2); }", "ConvexQuotientGeometry")),
 ("op missing from catalogue", "Rule 157: every ops97.tsv operation is in the concrete catalogue", tmut("catalog", "CCDRFinitePath.fold-avalanche", "CCDRFinitePath.fold-avalanche-X")),
 ("op missing from coverage", "Rule 157: every ops97.tsv operation is in the coverage", lambda D: D["coverage"].discard("concrete-operation.CCDRFinitePath.fold-event-rank")),
 ("op unregistered", "Rule 157: every ops97.tsv operation is registered", tmut("reg97", 'a.unary("fold-kasner-classify"', 'a.unary("fold-kasner-x"')),
 ("S96 carrier predicate x -> true", "Rule 157: S96 carriers", tmut("reg96", "OccupancyTensor::valid", "x -> true")),
 ("Rule 55 label", "Rule 55", vmut(7552, "label", "CONDITIONAL[CI_NOT_RUN]")),
 ("PREREG touches src/main", "S97-PREREG changes no src/main", lambda D: D["git"].__setitem__("prereg_src_main", ["groupimp/src/main/java/X.java"])),
 ("AD-97 adopted", "AD ledger", lambda D: D["ad"]["adoption"].__setitem__("AD-97", "YES")),
 ("Maven chunk failing", "Maven: seven chunks", lambda D: D["mvn"]["chunks"][-1].__setitem__("failures", 1)),
 ("handoff claims a push", "handoff first line", lambda D: D["docs"].__setitem__("SESSION97_HANDOFF.md", "RELEASE STATE: session97 was pushed. CI_NOT_RUN\n")),
 ("independent checker imports the session writer", "independent checker imports", tmut("checker", "", "\nimport write_session97\n")),
]


def post_checks(D, n_total):
    out = []
    with tempfile.TemporaryDirectory() as tmp:
        env = dict(os.environ, S97_OUT=tmp)
        p = subprocess.run([sys.executable, str(ROOT / "tools/session97/write_session97.py")], env=env, capture_output=True, text=True, cwd=ROOT / "tools/session97")
        diff = [d for d in DOCS if not (Path(tmp) / d).exists() or not filecmp.cmp(ROOT / d, Path(tmp) / d, shallow=False)] if p.returncode == 0 else ["writer failed"]
        out.append({"rule": "R115a", "check": "R115a committed documents equal a fresh writer run (fixpoint)", "pass": not diff, "detail": str(diff)[:200] + p.stderr[-200:]})
    ok, det = r115b(D, n_total)
    out.append({"rule": "R115b", "check": "R115b committed report and VERIFY record show this run's check count", "pass": ok, "detail": str(det)})
    return out


def r115b(D, n_total):
    m = re.search(r"Verifier: (\d+)/(\d+) checks, mutants (\d+)/(\d+)", D["docs"]["SESSION97_REPORT_T7551_PLUS.md"])
    v = D["ver"]
    return bool(m) and int(m.group(2)) == n_total == v.get("total") and int(m.group(1)) == v.get("passed") and int(m.group(4)) == len(MUT) == v.get("mutants_total") and int(m.group(3)) == v.get("mutants_killed"), m.groups() if m else None


def main():
    D = load(); res = []
    for rule, name, fn in C:
        try: ok, det = fn(D)
        except Exception as e: ok, det = False, f"{type(e).__name__}: {e}"
        res.append({"rule": rule, "check": name, "pass": bool(ok), "detail": str(det)[:200]})
    n_total = len(res) + 2
    res += post_checks(D, n_total)
    killed = 0; mres = []
    for name, prefix, m in MUT:
        hits = [k for k, c in enumerate(C) if c[1].startswith(prefix) or c[1].split(": ", 1)[-1].startswith(prefix)]
        assert len(hits) >= 1, ("no target check", prefix)
        i = hits[0]; D2 = copy.deepcopy(D)
        try: m(D2); ok, _ = C[i][2](D2)
        except Exception: ok = False
        mres.append({"mutant": name, "target": C[i][1], "rule": C[i][0], "killed": not ok}); killed += (not ok)
    rnew = lambda r: re.fullmatch(r"R14[7-9]|R15[0-7]", r)
    pos = sorted({r["rule"] for r in res if rnew(r["rule"]) and r["pass"]}); neg = sorted({m["rule"] for m in mres if m["killed"] and rnew(m["rule"])})
    passed = sum(r["pass"] for r in res)
    out = {"session": 97, "total": len(res), "passed": passed, "mutants_total": len(MUT), "mutants_killed": killed, "fixpoint": next(r["pass"] for r in res if r["rule"] == "R115a"),
           "rules_147_157_positive": pos, "rules_147_157_negative": neg, "architecture_checks": sum(1 for r in res if r["rule"] in ("AR", "R157")), "checks": res, "mutations": mres}
    (EV / "VERIFY97.json").write_text(json.dumps(out, indent=1, ensure_ascii=False) + "\n")
    for r in res:
        if not r["pass"]: print("FAIL", r["rule"], r["check"], "|", r["detail"])
    for m in mres:
        if not m["killed"]: print("SURVIVED", m["mutant"], "->", m["target"])
    print(f"verify_session97: {passed}/{len(res)} checks, mutants killed {killed}/{len(MUT)}; rules 147-157 positive {len(pos)}, negative {len(neg)}")
    sys.exit(0 if passed == len(res) and killed == len(MUT) else 1)


if __name__ == "__main__":
    main()
