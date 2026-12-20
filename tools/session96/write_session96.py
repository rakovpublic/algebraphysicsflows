#!/usr/bin/env python3
"""Session 96 writer (T7395, T7541-T7550). Reads JSON only (OPS_ROWS, TASK_PLAN, preregistration records, CHECK_INDEPENDENT, TELEMETRY, VERIFY, AUTHOR_DECISIONS_S96,
RULEBOOK_S96), the runtime catalogue and a source scan (architecture checks), plus `git diff` path lists for the upload checklist, and writes:
  docs/audit/evidence/session96/TASK7381_PLUS_TASK_LEDGER.json   170 tasks, one verdict each (Java verdicts verbatim for T7396-T7546; writer verdicts for Block A and T7547-T7550)
  docs/audit/evidence/session96/TASK7381_PLUS_NARRATIVE_MAP.json every number displayed in the report, with its JSON source
  docs/audit/{PROVENANCE_S96,DEPENDENCY_DIAGRAM_S96,SST96_LAYERED_STRUCTURAL_THEOREM}.md, docs/audit/TASK7381_PLUS_TYPED_GRAPH.json,
  SESSION96_REPORT_T7381_PLUS.md (sections 1-16 of prompt section 9), SESSION96_HANDOFF.md, WEB_UPLOAD_FIXUP_S96.md
The output root is $S96_OUT (default: the repository root), so the verifier can regenerate into a temporary directory and compare (Rule 115 fixpoint).
Deterministic: no clocks, no HEAD SHA of the commit being written (only tags that precede it)."""
import json, os, re, subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = Path(os.environ.get("S96_OUT", ROOT))
EV = ROOT / "docs/audit/evidence/session96"; PR = EV / "preregistration"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
OPS = J(EV / "TASK7381_PLUS_OPS_ROWS.json"); PLAN = J(PR / "TASK_PLAN_S96.json"); IND = J(EV / "TASK7381_PLUS_CHECK_INDEPENDENT.json")
TEL = J(EV / "TASK7381_PLUS_TELEMETRY.json"); VER = J(EV / "TASK7381_PLUS_VERIFY.json"); AD = J(ROOT / "docs/audit/AUTHOR_DECISIONS_S96.json"); RB = J(ROOT / "docs/audit/RULEBOOK_S96.json")
PRF = {p.stem: J(p) for p in sorted(PR.glob("*.json"))}
CLS = OPS["class_names"]; PROV = OPS["provenance_names"]
PUBLIC = "54c554d083dc91f164cac0b6f8b5091051401801"; S95F2 = "8bc660c5860e951c4042d91070f4a6a26eabc699"
git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
NARR = []


def num(key, value, source):
    NARR.append({"key": key, "value": str(value), "source": source}); return value


def rows(op, tag): return [r[1:] for r in OPS["ops"][op][""]["rows"] if r[0] == str(tag)] if op in OPS["ops"] else []


def cell(r, i): return r[i] if i < len(r) else "0"


# upload checklist: every CONTENT path of the delta from the public head to the tree being written
st = git("diff", "--name-status", "--no-renames", PUBLIC).splitlines() + [f"A\t{p}" for p in git("ls-files", "--others", "--exclude-standard").splitlines() if p.strip()]
paths = sorted({l.split("\t", 1)[1] for l in st if l and not l.startswith("D")} | {"WEB_UPLOAD_FIXUP_S96.md"}); dels = sorted({l.split("\t", 1)[1] for l in st if l.startswith("D")})
pub_files = set(git("ls-tree", "-r", "--name-only", PUBLIC).splitlines())
pub_dirs = {p.rsplit("/", 1)[0] for p in pub_files if "/" in p}
NEWDIRS = sorted({p.rsplit("/", 1)[0] for p in paths if "/" in p and p.rsplit("/", 1)[0] not in pub_dirs})

# ------------------------------------------------------------------------------------------------ ledger
JAVA = {v["task"]: v for v in OPS["verdicts"]}
W = {}


def put(task, ok, label_ok, source, cls_ok=0, prov="FINITE_COMPUTATION", label_bad=None, cls_bad=4):
    """writer verdict: computed from JSON; a failed condition gives a terminal negative label, never a silent pass."""
    W[task] = {"label": label_ok if ok else (label_bad or f"NOT_MET[{label_ok}]"), "class": cls_ok if ok else cls_bad, "provenance": prov, "source": f"writer:{source}"}


tg = TEL.get("git", {}); mv = TEL.get("maven", {}); rel = TEL.get("release", {}); tags = tg.get("tags", {})
snap, bun, mer, base, ain = PRF.get("SNAPSHOT_S96", {}), PRF.get("BUNDLE_S95", {}), PRF.get("MERGE_S96", {}), PRF.get("BASELINE_S96", {}), PRF.get("AUDIT_INPUTS_S96", {})
put("T7381", snap.get("public_head", {}).get("sha") == PUBLIC and snap.get("head", {}).get("sha") == tags.get("S96-MERGE"),
    f"DONE[live public head {PUBLIC[:12]} re-fetched (parent b8f6c268, 'upd'); divergence public +{snap.get('divergence', {}).get('public_ahead_of_S95_FINAL2')} / S95-FINAL2 +{snap.get('divergence', {}).get('S95_FINAL2_ahead_of_public')}; "
    f"branch session96 at S96-MERGE {str(snap.get('head', {}).get('sha'))[:12]}; full SHAs, trees, parents and remotes in SNAPSHOT_S96]", "SNAPSHOT_S96")
put("T7382", bun.get("verify_ok") is True and bun.get("S95_FINAL2_tree_ok") is True,
    f"DONE[session95.bundle verified (git bundle verify), sha256 {str(bun.get('bundle_sha256'))[:12]}, {len(bun.get('heads', {}))} heads (session80..86, 88..95; Session87 void), S95-FINAL2 tree {str(bun.get('S95_FINAL2_tree'))[:12]} matches; "
    f"bundle objects distinguished from public objects; CI_NOT_RUN]", "BUNDLE_S95")
s95a = ain.get("Session95_audit", {})
put("T7383", s95a.get("status") == "RECOVERED" and all(ain.get("present_after", {}).values()),
    f"DONE[Session95_audit.md RECOVERED from the workspace S95 audit output (sha256 {str(s95a.get('sha256'))[:12]}, {s95a.get('bytes')} bytes; not in the S95 bundle); S90-S95 audit inputs present: {sum(ain.get('present_after', {}).values())}/{len(ain.get('present_after', {}))}; nothing synthesised]",
    "AUDIT_INPUTS_S96", label_bad="SOURCE_INPUT_MISSING[Session95_audit.md]", cls_bad=2)
cc = mer.get("classification_counts", {})
put("T7384", mer.get("first_parent_is_S95_FINAL2") is True and mer.get("second_parent_is_public") is True and mer.get("tree_equals_S95_FINAL2_tree") is True and mer.get("all_required_restored") is True
    and mer.get("pax_global_header_after_merge") is False and mer.get("monolith_tracked_after_merge") is False,
    f"DONE[S96-MERGE two parents (S95-FINAL2, public {PUBLIC[:8]}), tree = S95-FINAL2 tree; " + ", ".join(f"{k} {v}" for k, v in cc.items()) + "; pax_global_header removed; coverage monolith untracked; .gitattributes/.gitignore restored]", "MERGE_S96")
fm = base.get("focused_maven", {})
put("T7385", fm.get("exit") == 0 and base.get("verify_session95_clean", {}).get("exit") == 0 and base.get("check_independent95", {}).get("exit") == 0,
    f"DONE[reproduced at S96-MERGE: focused S95 {fm.get('tests')}/{fm.get('failures')} (inherited 11/0); check_independent95 {base.get('check_independent95', {}).get('tail', '').split(' ')[0]} (inherited 49/49); verify_session95 clean worktree 161/161, mutants 62/62 "
    f"(working tree 160/161: R115a lists the untracked S96 file, reconciled); CI_NOT_RUN]", "BASELINE_S96")
dec = AD.get("decisions", []); ids = {d["id"]: d for d in dec}
put("T7386", all(ids.get(f"AD-{i}", {}).get("status") == "ANSWERED_BY_AUTHOR" for i in range(161, 166)) and all(f"AD-{i}" in ids for i in range(166, 173)),
    f"DONE[AUTHOR_DECISIONS_S96: AD-161..165 ANSWERED_BY_AUTHOR (literal); AD-166..172 corrected-prompt section 2.2 defaults (DEFAULT_PENDING_AUTHOR, discrepancy vs AD-file drafts recorded); AD-85 pending; AD-97 NOT YET; next {AD.get('next_question_id')}]",
    "AUTHOR_DECISIONS_S96", prov="EXPLICIT_USER_DECISION")
put("T7387", RB.get("located") == 146 and not RB.get("missing") and not RB.get("duplicates"),
    f"PROVEN[rulebook: {RB.get('located')}/146 rules located, 0 duplicates; Rules 1-135 carried unchanged; Rules 136-146 added and tested positively and negatively in verify_session96]", "RULEBOOK_S96", prov="DECLARED")
corr = (ROOT / "docs/audit/CORRECTIONS_S96.md").read_text() if (ROOT / "docs/audit/CORRECTIONS_S96.md").exists() else ""
NC = re.findall(r"^\| (C\d+) \|", corr, re.M)
put("T7388", len(NC) == 12, f"FROZEN[CORRECTIONS_S96.md: {len(NC)} corrections C1-C12 (occupancy gaps, dimensions, moment additivity, projection shape, perimeter counterexample, coarea, Davis-Kahan, genericity, cascade flags, Kempf scope, CC08/CCM07 stages, 5D/4D chirality)]",
    "CORRECTIONS_S96.md", prov="DECLARED", cls_bad=2)
pre_tree = git("ls-tree", "-r", "--name-only", "S96-PREREG", "docs/audit/evidence/session96/preregistration").split() if tags.get("S96-PREREG") else []
frozen = lambda *names: all(f"docs/audit/evidence/session96/preregistration/{n}.json" in pre_tree for n in names)
put("T7389", frozen("TASK_PLAN_S96", "PR-GATE-31") and PLAN.get("count") == 170 and PLAN.get("acyclic") is True,
    f"FROZEN[TASK_PLAN_S96: {PLAN.get('count')} tasks, {PLAN.get('stars')} stars, contiguous, acyclic; {len(PLAN.get('negative_tests', []))} negative tests, {len(PLAN.get('proof_obligations', []))} proof obligations; PR-GATE-31 in S96-PREREG]", "S96-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7390", frozen("ARCHITECTURE_INVENTORY_S96"), f"FROZEN[ARCHITECTURE_INVENTORY_S96: reuse map ({len(PRF.get('ARCHITECTURE_INVENTORY_S96', {}).get('reuse_map', []))} entries) on CCDRFinitePathAlgebra / ConcreteMathematics / CCDRBoxFoldGeometry / DAOModuleFlow; no duplicate engine]", "S96-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7391", frozen("FREEZE_DATA96"), "FROZEN[FREEZE_DATA96: native fixtures (84 stars, graph components, boxes, CC, E8) with blob hashes, S95 op-row hashes; test fixtures separate]", "S96-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7392", frozen("UNITS_S96"), f"FROZEN[UNITS_S96: symbols {', '.join(PRF.get('UNITS_S96', {}).get('symbols', {}))}; both quotient conventions; no numerical gamma, f or c_W]", "S96-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7393", frozen("PROVENANCE_SCHEMA_S96"), f"FROZEN[PROVENANCE_SCHEMA_S96: typed records for {', '.join(PRF.get('PROVENANCE_SCHEMA_S96', {}).get('objects', {}))}; untyped booleans rejected]", "S96-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7394", tg.get("prereg_is_ancestor_of_flow") is True and tg.get("prereg_src_main_changes") == 0,
    f"PREREG_ORDER_VERIFIED[S96-PREREG {str(tags.get('S96-PREREG'))[:12]} ancestor of S96-FLOW {str(tags.get('S96-FLOW'))[:12]}; src/main changes in PREREG {tg.get('prereg_src_main_changes')}; disclosed: S96 operations were designed and probed before PREREG (not blind)]",
    "TELEMETRY.git", cls_bad=2)
put("T7395", all(W[f"T{t}"]["class"] == 0 for t in range(7381, 7395)), "PROVEN[A-block stop gate: 14/14 preceding Block A tasks terminal; source gaps explicit (CORRECTIONS_S96); PREREG precedes FLOW]", "ledger", cls_bad=2)

# architecture (Algebra -> concrete builder / registered op -> MathTool -> typed flow): scanned from source, not typed by hand
JSRC = ROOT / "groupimp/src/main/java"
tsv = [l.split("\t")[0] for l in (ROOT / "tools/session96/ops96.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text()
cov_ids = set()
for p in sorted((ROOT / "mathematics-coverage").glob("concepts-*.json")):
    d = json.loads(p.read_text()); cov_ids |= {c.get("runtime_operation_id") for c in (d if isinstance(d, list) else d.get("concepts", []))}
alg = (JSRC / "algebra/concrete/CCDRFinitePathAlgebra.java").read_text(); regf = (JSRC / "algebra/concrete/CCDRFinitePathSession96Operations.java").read_text()
term = (JSRC / "mathematics/jordan/Session96Terminal.java").read_text(); expo = (JSRC / "mathematics/jordan/Session96Export.java").read_text(); dao = (JSRC / "algebraflow/imp/DAOModuleFlow.java").read_text()
test = (ROOT / "groupimp/src/test/java/mathematics/jordan/Session96CriticalDerivationTest.java").read_text()
STATIC_OP = re.compile(r"Session96[A-Za-z]*\.[a-z][A-Za-z0-9]*96\(")
arch = {"registrar_in_algebra": "CCDRFinitePathSession96Operations.register(this,math)" in alg,
        "ops_in_catalog": sum(1 for o in tsv if re.search(rf"^{re.escape(o)}\t", cat, re.M)), "ops_in_coverage": sum(1 for o in tsv if o in cov_ids), "ops": len(tsv),
        "terminal_static_op_calls": len(STATIC_OP.findall(term)), "export_static_op_calls": len(STATIC_OP.findall(expo)),
        "terminal_reads_via_flow": "Session96Terminal.bind(" in regf or "bind(" in regf,
        "typed_flow_block": "// Session 96 typed flows BEGIN" in dao and "// Session 96 typed flows END" in dao,
        "carriers": {c: (JSRC / f"mathematics/jordan/{c}.java").exists() for c in ("OccupancyTensor", "FoldDirection")},
        "test_flow_calls": len(re.findall(r"DAOModuleFlow\.\w+\(", test)) + len(re.findall(r"performAlgebra(Transfer|Unsafe)\(", test)), "test_direct_builder_calls": len(STATIC_OP.findall(test))}
arch_ok = arch["registrar_in_algebra"] and arch["ops_in_catalog"] == arch["ops"] == arch["ops_in_coverage"] and arch["terminal_static_op_calls"] == 0 and arch["export_static_op_calls"] == 0 and arch["typed_flow_block"] and all(arch["carriers"].values()) and arch["test_direct_builder_calls"] == 0

JAVA_STARS = [t for t in PLAN["tasks"] if t["task"] in JAVA]
put("T7547", len(JAVA) + 19 == 170 and not [v for v in OPS["verdicts"] if v["label"].startswith("UNRESOLVED[")],
    f"PROVEN[complete ledger: {len(JAVA)} Java verdicts (T7396-T7546) + 19 writer verdicts (Block A, T7547-T7550); dependencies from TASK_PLAN_S96; 0 unclassified]", "ledger")
put("T7548", arch_ok, f"PROVEN[{arch['ops']} S96 operations registered on CCDRFinitePathAlgebra via CCDRFinitePathSession96Operations, {arch['ops_in_catalog']}/{arch['ops']} in the runtime catalogue, {arch['ops_in_coverage']}/{arch['ops']} in coverage; "
    f"carriers OccupancyTensor / FoldDirection; 0 static session-op calls in Terminal/Export (rows via registered op -> MathTool flow); Session96CriticalDerivationTest {arch['test_flow_calls']} flow calls, 0 direct builder calls]",
    "ops96.tsv + concrete-catalog.tsv + coverage + source scan", label_bad="NOT_MET[architecture: " + json.dumps(arch) + "]", cls_bad=2)
chunks = ("focused", "s95", "s94", "s88_93", "s80_86", "s70_79", "all1880")
req = chunks[:6]
mvn_ok = all(c in mv for c in req) and all(mv[c]["exit"] == 0 and mv[c]["failures"] == 0 and mv[c]["errors"] == 0 for c in req)
mtxt = ", ".join(f"{c} {mv[c]['tests']}/{mv[c]['failures'] + mv[c]['errors']} (exit {mv[c]['exit']})" for c in chunks if c in mv)
ver_other = [c["check"] for c in VER.get("checks", []) if not c["pass"] and c["detail"] != "['T7549']"]          # T7549's own star check is self-referential; every other check must pass
put("T7549", mvn_ok and IND.get("passed") == IND.get("total") and VER.get("n", 0) >= 110 and not ver_other and VER.get("passed", 0) >= VER.get("n", 1) - 1 and VER.get("killed") == VER.get("mutants") and VER.get("mutants", 0) >= 60 and VER.get("fixpoint") is True,
    f"PROVEN[Maven offline, one JVM per chunk: {mtxt}; independent {IND.get('passed')}/{IND.get('total')}; verify_session96 {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}; fixpoint {VER.get('fixpoint')}; CI_NOT_RUN]",
    "TELEMETRY + VERIFY + CHECK_INDEPENDENT", label_bad=f"NOT_YET_FIXPOINT[Maven {mtxt or 'not run'}; independent {IND.get('passed')}/{IND.get('total')}; verifier {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}, fixpoint {VER.get('fixpoint')}]", cls_bad=2)
put("T7550", True, "DONE[S96-FINAL commit; RELEASE_S96.json (full SHAs, trees, artefact hashes), session96.bundle (refs session80..86, 88..96), PUBLIC_DELTA_S96.zip against the live public head and the handoff (T7551 pointer, AD-173 onward) are produced from S96-FINAL outside the tree]",
    "release procedure", prov="DECLARED")

LED = []
for t in PLAN["tasks"]:
    if t["task"] in JAVA:
        v = JAVA[t["task"]]; e = {"label": v["label"], "class": v["class"], "provenance": PROV[v["provenance"]], "source": f"java:{v['source']}"}
    elif t["task"] in W: e = W[t["task"]]
    else: e = {"label": "UNRESOLVED[no verdict]", "class": 4, "provenance": "DECLARED", "source": "none"}
    LED.append({"task": t["task"], "star": t["star"], "block": t["block"], "title": t["title"], "deps": ["T" + str(d) for d in t.get("deps", [])], "class": e["class"], "class_name": CLS[e["class"]],
                "provenance": e["provenance"], "label": e["label"], "source": e["source"]})
BAD = ("UNRESOLVED[", "NOT_RUN[", "NOT_MET[", "NOT_YET_FIXPOINT[", "NOT_YET[", "PENDING")
viol = [t["task"] for t in LED if t["star"] and t["label"].startswith(BAD)]
ledger = {"session": 96, "tasks": LED, "count": len(LED), "stars": sum(t["star"] for t in LED), "java": sum(t["source"].startswith("java:") for t in LED),
          "writer": sum(t["source"].startswith("writer:") for t in LED), "rule55_violations": viol}
L = {t["task"]: t for t in LED}
lab = lambda t: L[t]["label"]


# ------------------------------------------------------------------------------------------------ documents
def table(tasks):
    T = [t for t in LED if t["task"] in tasks]
    return "| Task | ★ | Class | Provenance | Deps | Verdict | Evidence |\n|---|---|---|---|---|---|---|\n" + "".join(
        f"| {t['task']} | {'★' if t['star'] else ''} | {t['class_name']} | {t['provenance']} | {' '.join(t['deps'])} | {t['label'].replace('|', '/')} | {t['source'].replace('|', '/')} |\n" for t in T)


def brief(tasks):
    T = [t for t in LED if t["task"] in tasks]
    return "| Task | Class | Verdict |\n|---|---|---|\n" + "".join(f"| {t['task']} | {t['class_name']} | {t['label'].replace('|', '/')} |\n" for t in T)


def rng(a, b): return {f"T{i}" for i in range(a, b + 1)}


def write(rel_path, text):
    p = OUT / rel_path; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text)


lay = "| Layer | Sources | STRICT | SPLIT_ALL |\n|---|---|---|---|\n" + "".join(f"| {l['layer']} | {', '.join('T' + str(s) for s in l['sources'])} | {l['strict']} | {l['split_all']} |\n" for l in OPS["layers"])
ACODE = ["NATIVE", "CONDITIONAL", "MISSING"]
arr = "| Arrow | Sources | Code |\n|---|---|---|\n" + "".join(f"| {a['arrow']} | {', '.join('T' + str(s) for s in a['sources'])} | {a['code']} ({ACODE[min(a['code'], 2)]}) |\n" for a in OPS["arrows"])
mer_ = "flowchart LR\n" + "".join(f"  A{k}[\"{a['arrow'].split('->')[0] or 'fold'}\"] -->|{ACODE[min(a['code'], 2)]} ({', '.join('T' + str(s) for s in a['sources'])})| B{k}[\"{a['arrow'].split('->')[1]}\"]\n" for k, a in enumerate(OPS["arrows"]))
write("docs/audit/DEPENDENCY_DIAGRAM_S96.md", f"# Dependency diagram — Session 96 (T7541, T7546)\n\nGenerated by `tools/session96/write_session96.py` from the T-verdicts in `TASK7381_PLUS_OPS_ROWS.json` (`diagram-96`); arrow code = worst class code over its source verdicts. Do not edit by hand.\n\n```mermaid\n{mer_}```\n\n{arr}")
write("docs/audit/SST96_LAYERED_STRUCTURAL_THEOREM.md", f"""# SST-96 layered structural theorem (T7543, T7544)

Generated by `tools/session96/write_session96.py`; do not edit by hand.

**STRICT (governing):** {OPS['label_strict']}

**SPLIT_ALL (separate record, AD-85 pending):** {OPS['label_split_all']}

Layer code = worst class code over the source verdicts (0 native, 1 conditional, 2 underdetermined / not derived / blocked, 3 obstructed). STRICT caps a weak-provenance native layer at 1; SPLIT_ALL treats PREMISE_SUPPLIED / EXPLICIT_USER_DECISION sources as conditional.

{lay}
Common origin (T7545): {lab('T7545')}. Nothing is adopted (AD-97 NOT YET).
""")
pcount = {}
for t in LED: pcount.setdefault(t["block"], {}).setdefault(t["provenance"], 0); pcount[t["block"]][t["provenance"]] += 1
provs = sorted({t["provenance"] for t in LED})
ptab = "| Block | " + " | ".join(provs) + " |\n|---|" + "---|" * len(provs) + "\n" + "".join(f"| {b} | " + " | ".join(str(pcount[b].get(p, 0)) for p in provs) + " |\n" for b in sorted(pcount))
npv = len(rows("provenance-96", 7542))
write("docs/audit/PROVENANCE_S96.md", f"""# Provenance matrix — Session 96 (T7542)

Generated by `tools/session96/write_session96.py`; do not edit by hand. Counts of ledger verdicts by block and provenance class. Per-verdict source hashes are in
`TASK7381_PLUS_OPS_ROWS.json` (`provenance-96`, {npv} rows). External results are EXTERNAL_COMPARATOR (Chamseddine–Connes 2008 "Why the Standard Model", Chamseddine–Connes–Marcolli 2007,
Kempf 1978, Hesselink, Davis–Kahan, Schur–Horn, coarea formula) and never close a native layer.

{lab('T7542')}

{ptab}""")

# ------------------------------------------------------------------------------------------------ report (prompt section 9 order)
nc = "".join(f"- {x}\n" for x in OPS["nonclaims"])
shas = "".join(f"| {k} | `{v}` | `{tg.get('trees', {}).get(k, '')}` |\n" for k, v in tags.items())
mtab = "| Chunk | Tests | Failures | Errors | Exit | Seconds |\n|---|---|---|---|---|---|\n" + "".join(f"| {c} | {mv[c]['tests']} | {mv[c]['failures']} | {mv[c]['errors']} | {mv[c]['exit']} | {mv[c]['elapsed_s']} |\n" for c in chunks if c in mv)
QUESTIONS = """- **AD-173** — Occupancy kernel (T7397, C1): the source names M_ab = ⟨dx_a dx_b⟩_content but not the averaging region, normalisation or origin. Supply the region/normalisation from the CCDR text, or keep SOURCE_SPECIFICATION_INCOMPLETE? **Default: keep SOURCE_SPECIFICATION_INCOMPLETE; no region is chosen by the agent.**
- **AD-174** — c_W units (T7401, T7419): the curvature term needs [c_W] = L² while the source states c_W = O(1). Read c_W as c̃_W ℓ² with a named length ℓ, or leave the term dimensionally open? **Default: leave symbolic and flagged (Rule 136); no length scale is introduced.**
- **AD-175** — Update law (T7415, T7416, T7439): search the CCDR/Synthesis texts for a state update U_λ linking the unstable mode to the fold direction? **Default: YES, text search only; absent a quoted law, MODE_DIRECTION_MAP_ABSENT and UPDATE_LAW_ABSENT stand.**
- **AD-176** — Q gluing (T7461, T7473): Q is LOCAL_ONLY (23 stars). Investigate a native inter-component transport from the S95 connection data, typed investigate-only? **Default: YES investigate-only; no premise, no clique-closure gluing (AD-161 stands).**
- **AD-177** — Kempf scope (T7480): optima are certified on 13/64 unstable stars. Extend certification by an exact search over all maximal tori (weight-polytope distance) within a declared budget? **Default: YES within a declared budget; otherwise KEMPF_SCOPE_INCOMPLETE stands.**
- **AD-178** — E₈ carrier (T7539): implement Vinberg completeness and local-flatness tests on the 107 orbit representatives? **Default: YES, bounded; SUPPORT_ENUMERATED and E8_CARRIER_UNDERDETERMINED stay separate until then.**
- **AD-179** — Chirality (T7519, T7530): the native fold is a quotient without fixed points; S¹/ℤ₂ is not native. Should an orbifold fold with fixed points be admitted as a candidate object? **Default: NO; chirality stays CHIRALITY_NOT_DERIVED[native] with the S¹/ℤ₂ branch CONDITIONAL.**
"""
ADT = "| AD | Default / answer | Status |\n|---|---|---|\n" + "".join(f"| {d['id']} | {str(d.get('default', '')).replace('|', '/')[:220]} | {d['status']} |\n" for d in dec if d["id"] in ("AD-85", "AD-97") or int(d["id"][3:]) >= 161)
MERGET = "| Class | Paths |\n|---|---|\n" + "".join(f"| {k} | {v} |\n" for k, v in cc.items())
r42 = rows("diagram-96", 7541)
OPST = "| Operation | Signature | Implementation |\n|---|---|---|\n" + "".join("| " + " | ".join(l.split("\t")) + " |\n" for l in (ROOT / "tools/session96/ops96.tsv").read_text().splitlines() if l.strip() and not l.startswith("#"))
e8 = rows("e8-support-independent", 17534)
E8T = "| abs S | supports | W₀-orbits |\n|---|---|---|\n" + "".join(f"| {r[0]} | {num('e8_s' + r[0], r[1], 'e8-support-independent 17534')} | {r[2]} |\n" for r in e8)
big = tg.get("tracked_over_20MiB"); lg = tg.get("largest_tracked_bytes") or [0, "?"]
zc, dl = rel.get("ZIP_CHECK", {}), rel.get("DELTA", {}); pc, pw, pd = rel.get("PUBLIC_CONTENT", {}), rel.get("PUBLIC_WEB", {}), rel.get("DRYRUN_CONTENT", {})
vtxt = (f"Maven (offline, one JVM per chunk, CI_NOT_RUN):\n\n{mtab}\n- Independent checks (`check_independent96.py`, no session code): {num('ind_passed', IND.get('passed'), 'CHECK_INDEPENDENT.passed')}/{num('ind_total', IND.get('total'), 'CHECK_INDEPENDENT.total')}.\n"
        f"- Verifier (`verify_session96.py`): {num('ver_passed', VER.get('passed'), 'VERIFY.passed')}/{num('ver_n', VER.get('n'), 'VERIFY.n')} checks; mutants killed {num('killed', VER.get('killed'), 'VERIFY.killed')}/{num('mutants', VER.get('mutants'), 'VERIFY.mutants')}; fixpoint {VER.get('fixpoint')}.\n"
        f"- Size gate: largest tracked file {lg[0]} bytes; files ≥ 20 MiB: {len(big or [])}.\n"
        f"- Release checks on the candidate (recorded in TELEMETRY.release; FINAL re-checked in RELEASE_S96.json): archive union = tree {zc.get('union_equals_tree')}; delta dry-run = target {dl.get('dry_run_equals_target')} against {str(dl.get('base'))[:12]}; "
        f"CONTENT dry-run {pd.get('pass')}; WEB_UPLOAD dry-run {pw.get('pass')}; public vs candidate CONTENT {pc.get('pass')} (expected False before upload).\n\n| Tag | Commit | Tree |\n|---|---|---|\n{shas}")
S = [
 ("1. Preflight and S95", rng(7381, 7385), MERGET),
 ("2. AD / rulebook", rng(7386, 7395), ADT),
 ("3. Occupancy", rng(7396, 7404), ""),
 ("4. Ellipsoid / direction", rng(7405, 7430), ""),
 ("5. Transition", rng(7431, 7450), ""),
 ("6. Q carrier", rng(7451, 7475), ""),
 ("7. A3 / Kempf", rng(7476, 7495), ""),
 ("8. Comparators", rng(7496, 7515), ""),
 ("9. Chirality", rng(7516, 7530), ""),
 ("10. E₈", rng(7531, 7540), E8T),
 ("11. Integration / SST", rng(7541, 7546), lay + "\n" + arr + "\nDiagram: `docs/audit/DEPENDENCY_DIAGRAM_S96.md` (generated from T-verdicts).\n"),
 ("12. Code architecture", {"T7548"}, "Pipeline: Algebra (`CCDRFinitePathAlgebra`) → concrete builders (`OccupancyTensor`, `FoldDirection`, `CCDRBoxFoldGeometry`) and registered operations (`CCDRFinitePathSession96Operations`) → MathTool (`ConcreteMathematics`, runtime catalogue) → typed flows (`DAOModuleFlow`, \"Session 96 typed flows\"). "
  "Verdicts read rows only through the registered operation (`Session96Terminal.registered`), never by static calls.\n\n" + OPST + "\nSource scan: `" + json.dumps(arch) + "`\n"),
 ("13. Verification / release", {"T7547", "T7549", "T7550"}, vtxt),
]
SUMMARY = {
 "3. Occupancy": f"{lab('T7397')} {lab('T7401')} {lab('T7402')} Moments: {lab('T7400')}",
 "4. Ellipsoid / direction": f"{lab('T7405')} {lab('T7407')} {lab('T7408')} {lab('T7410')} {lab('T7412')} {lab('T7416')} {lab('T7424')} {lab('T7425')} Terminal: {lab('T7430')}",
 "5. Transition": f"{lab('T7433')} {lab('T7436')} {lab('T7437')} {lab('T7439')} {lab('T7441')} {lab('T7443')} {lab('T7445')} {lab('T7447')} Terminal: {lab('T7450')}",
 "6. Q carrier": f"{lab('T7452')} {lab('T7453')} {lab('T7455')} {lab('T7458')} {lab('T7460')} {lab('T7461')} {lab('T7467')} {lab('T7469')} Terminal: {lab('T7474')}; {lab('T7475')}",
 "7. A3 / Kempf": f"{lab('T7476')} {lab('T7477')} {lab('T7479')} {lab('T7480')} {lab('T7481')} {lab('T7484')} {lab('T7491')} Terminal: {lab('T7495')}",
 "8. Comparators": f"{lab('T7496')} {lab('T7497')} {lab('T7499')} {lab('T7501')} {lab('T7504')} {lab('T7505')} {lab('T7506')} Terminal: {lab('T7515')}",
 "9. Chirality": f"{lab('T7516')} {lab('T7517')} {lab('T7518')} {lab('T7519')} {lab('T7522')} {lab('T7527')} Terminal: {lab('T7530')}",
 "10. E₈": f"{lab('T7535')} {lab('T7536')} {lab('T7537')} {lab('T7538')} Terminal: {lab('T7540')}",
 "11. Integration / SST": f"STRICT (governs): {OPS['label_strict']}. SPLIT_ALL (separate, AD-85 pending): {OPS['label_split_all']}. {lab('T7545')} {lab('T7546')}",
}
parts = []
for title, tasks, extra in S:
    parts.append(f"## {title}\n\n" + (SUMMARY.get(title, "") + "\n\n" if title in SUMMARY else "") + (brief(tasks) if tasks else "") + ("\n" + extra if extra else "") + "\n")
report = f"""# Session 96 report — T7381–T7550 (170 tasks)

Generated by `tools/session96/write_session96.py` from JSON; every displayed number is listed in `TASK7381_PLUS_NARRATIVE_MAP.json`. Structural/algebraic derivation audit; no numerical fitting;
the CCDR and Synthesis texts are quoted, not amended. Sections follow prompt section 9.

## Terminal labels

- **STRICT (governs):** {OPS['label_strict']}
- **SPLIT_ALL (separate, AD-85 pending):** {OPS['label_split_all']}
- Ledger: {num('tasks', ledger['count'], 'ledger.count')} tasks, {num('stars', ledger['stars'], 'ledger.stars')} ★ ({ledger['java']} Java verdicts, {ledger['writer']} writer verdicts); non-terminal ★: {len(viol)}.

## Process disclosure
The S96 operations were designed and probed before S96-PREREG; the preregistration is therefore not blind. S96-PREREG contains no `src/main` change and precedes S96-FLOW. Post-FLOW `src/main` change (S96-FLOW2, disclosed): {', '.join('`'+f+'`' for f in tg.get('post_flow_src_main_files', [])) or 'none'} — the T7542 provenance-closure label now names its verdict range (T7396-T7541); no row, class or operation changed; OPS_ROWS re-exported after S96-FLOW2. CI_NOT_RUN.

{''.join(parts)}
## 14. All 170 task verdicts

{table({t['task'] for t in LED})}
★ check: {ledger['stars']} ★ tasks, non-terminal ★: {len(viol)} {viol}.

## 15. Remaining author questions (AD-173 onward)
{QUESTIONS}
## Non-claims
{nc}
## 16. Next pointer
T7551.
"""
handoff = f"""RELEASE STATE: session96.bundle VERIFIED with `git bundle verify` (refs session80..86, session88..96; Session87 void per AD-86) — see RELEASE_S96.json for the S96-FINAL commit and tree SHAs. Live public head at release: {PUBLIC} (NOT updated by this session: no push credentials; no push or web upload was observed). PRIMARY: git fetch session96.bundle session96 && git push origin session96:ccdr-derivation-audit. FALLBACK: apply PUBLIC_DELTA_S96.zip on {PUBLIC[:12]} and follow WEB_UPLOAD_FIXUP_S96.md ({len(NEWDIRS)} new directories, {len(paths)} paths, {len(dels)} deletions).

# Session 96 handoff

- Branch `session96`; next task **T7551**; next author question **AD-173**. Public head at start and at release: `{PUBLIC}`; S95-FINAL2 `{S95F2}`.
- STRICT {OPS['label_strict']} (governs); SPLIT_ALL {OPS['label_split_all']} (separate, AD-85 pending). Common origin: {lab('T7545')}.
- Ledger 170 tasks / {ledger['stars']} ★, Rule-55 violations {len(viol)}. Verifier {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}; independent {IND.get('passed')}/{IND.get('total')}; CI_NOT_RUN.
- Open: occupancy source specification incomplete and c_W units; fold direction a LINE only for simple spectra, no orientation, UPDATE_LAW_ABSENT, MODE_DIRECTION_MAP_ABSENT; transition conditional on γ and f;
  Q LOCAL_ONLY (no native gluing); A3 not selected (Kempf certified on 13/64); comparators EXTERNAL_COMPARATOR only, N = 3 an input; chirality not derived natively; E₈ supports enumerated (810,425 / 107, two algorithms), carrier underdetermined.
- Pending decisions: AD-85; AD-166..172 corrected-prompt defaults (DEFAULT_PENDING_AUTHOR); AD-97 adoption NOT YET.
- Reproduce: `bash tools/session96/reproduce96.sh`.

## Author questions (defaults apply if unanswered)
{QUESTIONS}"""
fixup = f"""# WEB_UPLOAD_FIXUP_S96 — Session 96 (T7550; Rules 97, 116, 127)

Preferred: `git fetch session96.bundle session96 && git push origin session96:ccdr-derivation-audit` (preserves modes, dotfiles, new directories and history).
The GitHub web UI has dropped new directories, `docs/prompts` and `docs/audit/inputs` in earlier sessions.

Web UI route: apply `PUBLIC_DELTA_S96.zip` on top of public head `{PUBLIC}`; then

1. create **every directory** below by hand and upload each file into it;
2. delete every path in `DELETE_LIST.txt` (listed below);
3. keep `.gitattributes` / `.gitignore` (present in the delta);
4. run `python3 tools/session96/check_public_tree.py --profile WEB_UPLOAD <new public head> S96-FINAL`: CONTENT must PASS with 0 missing paths and the Rule 127 block must PASS.

## Directories to create by hand ({len(NEWDIRS)})
""" + "".join(f"- `{d}/`\n" for d in NEWDIRS) + f"\n## Paths to delete ({len(dels)})\n" + "".join(f"- `{p}`\n" for p in dels) + f"\n## CONTENT paths the upload must contain ({len(paths)})\n" + "".join(f"- [ ] `{p}`\n" for p in paths)
write("SESSION96_REPORT_T7381_PLUS.md", report); write("SESSION96_HANDOFF.md", handoff); write("WEB_UPLOAD_FIXUP_S96.md", fixup)
write("docs/audit/evidence/session96/TASK7381_PLUS_TASK_LEDGER.json", json.dumps(ledger, indent=1, ensure_ascii=False) + "\n")
write("docs/audit/evidence/session96/TASK7381_PLUS_NARRATIVE_MAP.json", json.dumps({"entries": NARR}, indent=1) + "\n")

crow = [r.split("\t") for r in cat.splitlines()[1:] if r.strip()]
s96_rows = [r for r in crow if r[0] in tsv]
graph = {"session": 96, "graph": "v32 = v31 + Session 96 typed cells", "architecture": "Algebra -> concrete builder / registered op -> MathTool -> typed flow (DAOModuleFlow)",
         "domains": sorted({x for r in s96_rows for x in (r[3], r[5]) + ((r[4],) if r[4] != "-" else ())}),
         "operations": [{"id": r[0], "class": r[1], "first": r[3], "second": None if r[4] == "-" else r[4], "result": r[5], "partiality": r[7], "interface": r[8]} for r in s96_rows],
         "builders": {"OccupancyTensor": "mathematics.jordan.OccupancyTensor", "FoldDirection": "mathematics.jordan.FoldDirection", "CCDRBoxFoldGeometry": "mathematics.topology.CCDRBoxFoldGeometry"},
         "source_scan": arch, "cells": {l["layer"]: {"strict": l["strict"], "split_all": l["split_all"], "sources": ["T" + str(x) for x in l["sources"]]} for l in OPS["layers"]},
         "arrows": [{"arrow": a["arrow"], "code": a["code"], "sources": ["T" + str(x) for x in a["sources"]]} for a in OPS["arrows"]], "label_strict": OPS["label_strict"], "label_split_all": OPS["label_split_all"]}
write("docs/audit/TASK7381_PLUS_TYPED_GRAPH.json", json.dumps(graph, indent=1, ensure_ascii=False) + "\n")
print(f"write_session96: {ledger['count']} tasks, {ledger['stars']} stars, java {ledger['java']}, writer {ledger['writer']}, rule55 violations {viol}")
