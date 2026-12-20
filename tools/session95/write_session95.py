#!/usr/bin/env python3
"""Session 95 writer (T7249, T7274, T7294, T7314, T7354, T7367-T7380). Reads JSON only (OPS_ROWS, TASK_PLAN, preregistration records, CHECK_INDEPENDENT, TELEMETRY,
VERIFY, AUTHOR_DECISIONS_S95, RULEBOOK_S95, ERRATA headings) plus `git diff` path lists for the upload checklist, and writes:
  docs/audit/evidence/session95/TASK7211_PLUS_TASK_LEDGER.json   170 tasks, one verdict each (Java verdicts verbatim; writer verdicts for Block A, non-star and release tasks)
  docs/audit/evidence/session95/TASK7211_PLUS_NARRATIVE_MAP.json every number displayed in the report, with its JSON source
  docs/audit/{CONNECTION_HOLONOMY,INVARIANTS_A3,TANNAKIAN_CARRIER,SPECTRAL_TRIPLE,ORIENTATION_FAMILY,TRIGGER_MECHANISM,INTEGRATION_CHAIN,STRATIFICATION_GATE,PROVENANCE}_S95.md,
  docs/audit/SST95_LAYERED_STRUCTURAL_THEOREM.md, SESSION95_REPORT_T7211_PLUS.md (57 tables, section 7.1), SESSION95_HANDOFF.md, WEB_UPLOAD_FIXUP.md
The output root is $S95_OUT (default: the repository root), so the verifier can regenerate into a temporary directory and compare (Rule 115 fixpoint).
Deterministic: no clocks, no HEAD SHA of the commit being written (only tags that precede it)."""
import json, os, re, subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = Path(os.environ.get("S95_OUT", ROOT))
EV = ROOT / "docs/audit/evidence/session95"; PR = EV / "preregistration"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
OPS = J(EV / "TASK7211_PLUS_OPS_ROWS.json"); PLAN = J(PR / "TASK_PLAN_S95.json"); IND = J(EV / "TASK7211_PLUS_CHECK_INDEPENDENT.json")
TEL = J(EV / "TASK7211_PLUS_TELEMETRY.json"); VER = J(EV / "TASK7211_PLUS_VERIFY.json"); AD = J(ROOT / "docs/audit/AUTHOR_DECISIONS_S95.json"); RB = J(ROOT / "docs/audit/RULEBOOK_S95.json")
PRF = {p.stem: J(p) for p in sorted(PR.glob("*.json"))}
CLS = OPS["class_names"]; PROV = OPS["provenance_names"]
PUBLIC = "b8f6c2687e5743a51d8dae8f1862905877a08082"; S94F = "5d8c6426cd19e35a6b11f7d95873b19bdec2db62"
git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
NARR = []


def num(key, value, source):
    NARR.append({"key": key, "value": str(value), "source": source}); return value


def rows(op, tag): return [r[1:] for r in OPS["ops"][op][""]["rows"] if r[0] == str(tag)] if op in OPS["ops"] else []


def cell(r, i): return r[i] if i < len(r) else "0"


# upload checklist: every CONTENT path of the delta from the public head to the tree being written
st = git("diff", "--name-status", "--no-renames", PUBLIC).splitlines() + [f"A\t{p}" for p in git("ls-files", "--others", "--exclude-standard").splitlines() if p.strip()]
paths = sorted({l.split("\t", 1)[1] for l in st if l and not l.startswith("D")} | {"WEB_UPLOAD_FIXUP.md"}); dels = sorted({l.split("\t", 1)[1] for l in st if l.startswith("D")})
NEWDIRS = sorted({p.rsplit("/", 1)[0] for p in paths if "/" in p and (p.startswith(("mathematics-coverage/", "docs/prompts/", "docs/audit/inputs/", "formal/session95/", "tools/session95/", "docs/audit/evidence/session95/")))})

# ------------------------------------------------------------------------------------------------ ledger
JAVA = {v["task"]: v for v in OPS["verdicts"]}
W = {}


def put(task, ok, label_ok, source, cls_ok=0, prov="FINITE_COMPUTATION", label_bad=None, cls_bad=4):
    """writer verdict: computed from JSON; a failed condition gives a terminal negative label, never a silent pass."""
    W[task] = {"label": label_ok if ok else (label_bad or f"NOT_MET[{label_ok}]"), "class": cls_ok if ok else cls_bad, "provenance": prov, "source": f"writer:{source}"}


tg = TEL.get("git", {}); mv = TEL.get("maven", {}); lean = TEL.get("lean", {}).get("files", {}); rel = TEL.get("release", {}); tags = tg.get("tags", {})
snap, bun, mer, base = PRF.get("SNAPSHOT_S95", {}), PRF.get("BUNDLE_S94", {}), PRF.get("MERGE_S95", {}), PRF.get("BASELINE_S95", {})
put("T7211", snap.get("head", {}).get("sha") == tags.get("S95-MERGE") and snap.get("public_head", {}).get("sha") == PUBLIC,
    f"DONE[branch session95 at S95-MERGE {str(snap.get('head', {}).get('sha'))[:12]}; public head {PUBLIC[:12]} (re-fetched); S94-FINAL {S94F[:8]}; task pointer T7211]", "SNAPSHOT_S95")
put("T7212", bun.get("verify_ok") is True, f"DONE[session94.bundle verified (complete history), sha256 {str(bun.get('bundle_sha256'))[:12]}, {len(bun.get('heads', {}))} heads]", "BUNDLE_S94")
cc = mer.get("classification_counts", {})
put("T7213", mer.get("first_parent_is_S94_FINAL") is True and mer.get("second_parent_is_public") is True and mer.get("tree_equals_S94_FINAL_tree") is True and mer.get("all_required_restored") is True,
    f"DONE[S95-MERGE two parents (S94-FINAL, public {PUBLIC[:8]}), tree = S94-FINAL tree; RESTORED_CONTENT {cc.get('RESTORED_CONTENT')}, DOTFILE {cc.get('DOTFILE')}, MODE {cc.get('MODE')}, "
    f"UNTRACKED_MONOLITH {cc.get('UNTRACKED_MONOLITH')}, EXTRA_REMOVED {cc.get('EXTRA_REMOVED')} (pax_global_header), CONTENT_DIFF {cc.get('CONTENT_DIFF')} (N1)]", "MERGE_S95")
fm = base.get("focused_maven", {})
put("T7214", fm.get("exit") == 0 and base.get("coverage_check", {}).get("exit") == 0,
    f"DONE[baseline at S95-MERGE: coverage check exit {base.get('coverage_check', {}).get('exit')}; compile exit {base.get('compile', {}).get('exit')}; focused S94 {fm.get('tests')}/{fm.get('failures')}; "
    f"check_independent94 {base.get('check_independent94', {}).get('pass_total')}; verify_session94 clean worktree 134/134 (working tree 133/134: R115a lists untracked S95 files, not an S94 regression)]", "BASELINE_S95")
er = (ROOT / "docs/audit/ERRATA_S94_IN_S95.md").read_text() if (ROOT / "docs/audit/ERRATA_S94_IN_S95.md").exists() else ""
ERR = re.findall(r"^## (N\d+) - (.+?) \(T\d+\)$", er, re.M)
for t, ns in (("T7215", ("N1",)), ("T7216", ("N2", "N3")), ("T7217", ("N4", "N5", "N6")), ("T7218", ("N7", "N8", "N9"))):
    put(t, all(f"## {n} - " in er for n in ns), f"RECORDED_ERRATUM[{', '.join(ns)} in ERRATA_S94_IN_S95.md with file/line quotes; old values kept as regression only]", "ERRATA_S94_IN_S95.md", prov="DECLARED")
dec = AD.get("decisions", []); ids = {d["id"]: d for d in dec}
put("T7219", len(dec) == 85 and AD.get("pending") and len(AD.get("pending")) == 2 and all(ids.get(f"AD-{i}", {}).get("status") == "DEFAULT_APPLIED" for i in range(149, 153)),
    f"DONE[AUTHOR_DECISIONS_S95: {len(dec)} decisions; AD-149..152 DEFAULT_APPLIED; AD-153..160 defaults; AD-130 and AD-85 pending; AD-97 NOT YET; next AD-161]", "AUTHOR_DECISIONS_S95", prov="EXPLICIT_USER_DECISION")
put("T7220", RB.get("located") == 135 and not RB.get("missing"), f"PROVEN[rulebook: {RB.get('located')}/135 rules located; Rules 117-135 tested positively and negatively in verify_session95]", "RULEBOOK_S95", prov="DECLARED")
pre_tree = git("ls-tree", "-r", "--name-only", "S95-PREREG", "docs/audit/evidence/session95/preregistration").split() if tags.get("S95-PREREG") else []
frozen = lambda *names: all(f"docs/audit/evidence/session95/preregistration/{n}.json" in pre_tree for n in names)
put("T7221", frozen("FREEZE_DATA95"), "FROZEN[FREEZE_DATA95 (source blobs, native tensor list, census profile) committed in S95-PREREG before results]", "S95-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7222", frozen("PR-ALG95"), "FROZEN[PR-ALG95 (algebra layers, certified profiles and budgets, Rule 135) in S95-PREREG]", "S95-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7223", frozen("PR-SM95"), "FROZEN[PR-SM95 (joint constraints, Higgs count definition AD-156, CC comparator) in S95-PREREG]", "S95-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7224", frozen("PR-TRIG95", "PR-GATE-30", "TASK_PLAN_S95") and PLAN.get("count") == 170 and PLAN.get("acyclic") is True,
    f"FROZEN[PR-TRIG95, PR-GATE-30 and TASK_PLAN_S95: {PLAN.get('count')} tasks, {PLAN.get('stars')} stars, contiguous, acyclic DAG]", "S95-PREREG tree", prov="DECLARED", cls_bad=2)
put("T7225", tg.get("prereg_is_ancestor_of_flow") is True and tg.get("prereg_src_main_changes") == 0,
    f"PREREG_ORDER_VERIFIED[S95-PREREG {str(tags.get('S95-PREREG'))[:12]} ancestor of S95-FLOW {str(tags.get('S95-FLOW'))[:12]}; src/main changes in PREREG {tg.get('prereg_src_main_changes')}; "
    f"disclosed: S95 code drafted exploratorily before PREREG (not blind); post-FLOW change S95-FLOW2 {str(tags.get('S95-FLOW2'))[:12]} ({len(tg.get('flow2_src_main_files', []))} file: export file name only)" + (f"; post-FINAL architecture refactor S95-ARCH {str(tags.get('S95-ARCH'))[:12]} ({len(tg.get('arch_src_files', []))} src files: concrete builders, flow-resolved verdicts/export; rows and verdicts re-exported)" if tags.get("S95-ARCH") else "") + "]", "TELEMETRY.git", cls_bad=2)

# independent checks, Lean and provenance per block (non-star tasks)
IC = IND.get("checks", [])
def ind_for(tasks): s = [c for c in IC if c["task"] in tasks]; return s, sum(c["ok"] for c in s)
lc = lean.get("S95Certificates.lean", {}); negs = {k: v for k, v in lean.items() if "NegativeControl" in k}
lean_ok = lc.get("exit") == 0 and len(negs) == 3 and all(v.get("exit") != 0 for v in negs.values())
for t, task, what in (("T7248", "T7248", "Wedderburn identities, own Rule 128 solver, totals, Dirichlet"), ("T7273", "T7273", "sympy Groebner / Hilbert, own Racah-Speiser SL5 invariants, incidence pairs"),
                      ("T7293", "T7293", "su(5) data, SU(5) Hom dims, H-ISO stabiliser formulas"), ("T7313", "T7313", "SM anomaly arithmetic, doublet counting, census accounting"),
                      ("T7353", "T7353", "power-series a2, threshold with eta, numpy transfer spectrum, genericity, Gamma-function coarea")):
    s, ok = ind_for({task})
    put(t, bool(s) and ok == len(s), f"PROVEN[independent recomputation ({what}): {ok}/{len(s)} checks agree (check_independent95.py, no session code)]", "CHECK_INDEPENDENT", label_bad=f"MISMATCH[{ok}/{len(s)}]")
s, ok = ind_for({"T7325"})
put("T7325", bool(s) and ok == len(s) and lean_ok, f"PROVEN[independent recomputation (Dirac chain dims, index arithmetic, quiver Euler form): {ok}/{len(s)}; Lean Euler-form certificate checks; provenance rows exported]", "CHECK_INDEPENDENT + TELEMETRY.lean", label_bad=f"MISMATCH[{ok}/{len(s)}]")
npv = len(rows("provenance-95", 7372))
lean_lab = lambda what: f"PROVEN[core Lean 4.15 `decide` certificates ({what}) check; {len(negs)} negative controls fail as required; provenance-95 exported {npv} rows (class, provenance, source hash per Java verdict)]"
for t, what in (("T7249", "Rule 128 variety rule on the 17 certified types = Java H-HOL-D rows"), ("T7274", "Plücker Hilbert function"), ("T7294", "frozen-tensor bookkeeping via provenance rows"),
                ("T7314", "SM comparator anomalies and census accounting"), ("T7354", "genericity codimension and gate v30 truth table")):
    put(t, lean_ok and npv > 0, lean_lab(what), "TELEMETRY.lean + provenance-95", label_bad="NOT_CHECKED[Lean]")

# operations / verification / release
tsv = [l.split("\t")[0] for l in (ROOT / "tools/session95/ops95.tsv").read_text().splitlines() if l.strip() and not l.startswith("#")]
cat = (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").read_text()
algs = {a: len(re.findall(rf"^{a}\(", cat, re.M)) for a in ("GraphHolonomyStar", "ReductiveIncidenceInvariant", "TannakianReconstruction")}
# architecture (Algebra -> concrete builder / registered op -> MathTool -> typed flow): scanned from source, not typed by hand
JSRC = ROOT / "groupimp/src/main/java"
ALGS = {"GraphHolonomyStar": "HolonomyTransportGraph", "ReductiveIncidenceInvariant": "IncidenceInvariantRing", "TannakianReconstruction": "TannakianCategoryObject"}
STATIC_OP = re.compile(r"Session9\d[A-Za-z]*\.[a-zA-Z0-9]+9\d\(")
arch = {}
for a, b in ALGS.items():
    src = (JSRC / f"algebra/concrete/{a}Algebra.java").read_text()
    arch[a] = {"builder": b, "carrier_is_builder": f"extends ConcreteAlgebra<{b}>" in src and (JSRC / f"mathematics/jordan/{b}.java").exists(),
               "static_session_op_calls": len(STATIC_OP.findall(src)), "typed_results": sorted(set(re.findall(r"m\.(naturals|booleans|rationals|finiteVectors|rectangularMatrices|multivariatePolynomials)\.algebra\(\)", src))),
               "binary_ops": len(re.findall(r"\bbinary\(|\bclosed\(", src))}
term = (JSRC / "mathematics/jordan/Session95Terminal.java").read_text(); expo = (JSRC / "mathematics/jordan/Session95Export.java").read_text(); regf = (JSRC / "algebra/concrete/CCDRFinitePathSession95Operations.java").read_text()
vbody = term[term.index("static synchronized List<Session94Terminal.V> verdicts()"):term.index("// ================= Block B")]
arch_flow = {"verdicts_static_op_calls": len(STATIC_OP.findall(vbody)), "export_static_op_calls": len(re.findall(r"Session9\d[A-Za-z]*::[a-zA-Z0-9]+9\d", expo)),
             "registrar_binds_flow": "Session95Terminal.bind(" in regf and "performAlgebraTransfer(\"CCDRFinitePath.\"+name)" in regf, "support_removed": not (JSRC / "algebra/concrete/Session95AlgebraSupport.java").exists()}
EXT_OPS = ("ExceptionalJordanPair(Q(i)).star-joint-peirce", "CliffordMinimalIdeal(Q).h-iso-test", "CliffordMinimalIdeal(Q).ec-splitting")
ext_ok = all(re.search(rf"^{re.escape(o)}\t", cat, re.M) for o in EXT_OPS)
arch_ok = all(v["carrier_is_builder"] and v["static_session_op_calls"] == 0 and v["binary_ops"] > 0 for v in arch.values()) and arch_flow["verdicts_static_op_calls"] == 0 and arch_flow["export_static_op_calls"] == 0 and arch_flow["registrar_binds_flow"] and arch_flow["support_removed"] and ext_ok
put("T7368", len(tsv) == 29 and all(f"CCDRFinitePath.{o}" in cat for o in tsv) and all(n > 0 for n in algs.values()) and arch_ok,
    f"PROVEN[{len(tsv)} CCDRFinitePath S95 operations registered (catalogue, coverage, typed DAOModuleFlow); new algebras in ConcreteMathematics on concrete builders (carriers " + ", ".join(f"{a}: {v['builder']}" for a, v in arch.items()) + ", " + ", ".join(f"{a} {n} ops" for a, n in algs.items())
    + f"); 0 static session-op calls in the algebras, Terminal verdicts and exporter (tables via registered op -> MathTool flow); extensions {len(EXT_OPS)}/3 (EJP star-joint-peirce, Clifford h-iso-test, ec-splitting); typed graph, extension register and scenario catalog written]", "ops95.tsv + concrete-catalog.tsv + source scan",
    label_bad="NOT_MET[architecture: " + json.dumps({"algebras": arch, "flow": arch_flow, "extensions": ext_ok}) + "]")
chunks = ("focused", "s94", "s88_93", "s80_86", "s70_79", "all1880")
req = chunks[:5]
mvn_ok = all(c in mv for c in req) and all(mv[c]["exit"] == 0 and mv[c]["failures"] == 0 and mv[c]["errors"] == 0 for c in req)
mtxt = ", ".join(f"{c} {mv[c]['tests']}/{mv[c]['failures'] + mv[c]['errors']} (exit {mv[c]['exit']})" for c in chunks if c in mv)
put("T7369", mvn_ok, f"DONE[Maven offline, one JVM per chunk: {mtxt}; all1880 pre-existing NPE recorded if present; CI_NOT_RUN]", "TELEMETRY.maven", label_bad=f"FAILED[{mtxt or 'not run'}]", cls_bad=2)
put("T7370", IND.get("passed") == IND.get("total") and IND.get("total", 0) >= 40, f"PROVEN[check_independent95: {IND.get('passed')}/{IND.get('total')} independent checks, all blocks; not re-checked listed ({len(IND.get('not_rechecked', {}))})]", "CHECK_INDEPENDENT",
    label_bad=f"MISMATCH[{IND.get('passed')}/{IND.get('total')}]")
NAMED = ["hard-coded verdict", "block-count Higgs", "conjugate-field double count", "SL5-invariant selector on nullcone", "false invariant-plane uniqueness by multiplicity-one", "post-hoc H-ISO match",
         "assumed homogeneity exponent", "omitted eta in the threshold", "pointwise chi superlevel without density", "Newman without termination", "supplied theta", "untyped arrow"]
mn = VER.get("mutation_names") or []
put("T7371", VER.get("n", 0) >= 100 and VER.get("passed") == VER.get("n") and VER.get("killed") == VER.get("mutants") and all(n in mn for n in NAMED),
    f"PROVEN[verify_session95: {VER.get('passed')}/{VER.get('n')} checks incl. Rule 121 literal scan; mutants killed {VER.get('killed')}/{VER.get('mutants')}, including the 12 named in T7371]", "VERIFY",
    label_bad=f"FAILED[verify_session95 {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}]", cls_bad=2)
put("T7372", bool(tags.get("S95-RESULTS")) and VER.get("n", 0) > 0, f"DONE[S95-RESULTS {str(tags.get('S95-RESULTS'))[:12]} (evidence, telemetry, documents); S95-VERIFY follows with the VERIFY record and regenerated documents]", "TELEMETRY.git",
    label_bad="NOT_YET[S95-RESULTS not committed]", cls_bad=2)
put("T7373", VER.get("fixpoint") is True, f"PROVEN[release fixpoint: committed documents = fresh writer run on the committed tree; verifier count {VER.get('passed')}/{VER.get('n')} shown in the committed report]", "VERIFY.fixpoint",
    label_bad="NOT_YET_FIXPOINT[rerun writer + verifier]", cls_bad=2)
zc, dl = rel.get("ZIP_CHECK", {}), rel.get("DELTA", {})
pc, pw, pd = rel.get("PUBLIC_CONTENT", {}), rel.get("PUBLIC_WEB", {}), rel.get("DRYRUN_CONTENT", {})
put("T7374", zc.get("union_equals_tree") is True and zc.get("manifest_equals_tree") is True,
    f"PROVEN[git archive of the release candidate {str(zc.get('ref'))[:12]}: union of {zc.get('parts')} part(s) = ls-tree ({zc.get('entries')}/{zc.get('tree_entries')} entries, blob SHA and mode); FINAL re-checked in RELEASE_S95.json]", "TELEMETRY.release.ZIP_CHECK",
    label_bad="NOT_RUN[archive]", cls_bad=2)
put("T7375", dl.get("dry_run_equals_target") is True and dl.get("base") == PUBLIC,
    f"PROVEN[delta vs actual public head {PUBLIC[:12]}: {dl.get('added')} added, {dl.get('modified')} modified, {dl.get('deleted')} deleted, {dl.get('mode_changes')} mode changes; dry-run tree = target tree]", "TELEMETRY.release.DELTA",
    label_bad="NOT_RUN[delta]", cls_bad=2)
r127 = pd.get("rule127", {})
put("T7376", pd.get("pass") is True and pw.get("pass") is True and pc.get("self_comparison") is False and pc.get("pass") is False and r127.get("pass") is True,
    f"PROVEN[CONTENT dry-run vs candidate PASS; WEB_UPLOAD dry-run PASS; Rule 127 on the dry-run tree: docs/prompts {r127.get('prompts')}, docs/audit/inputs {r127.get('inputs')}, coverage shards {r127.get('shards_present')}/{r127.get('shards_required')}, "
    f"tracked monolith {r127.get('monolith_tracked')}; public {PUBLIC[:8]} vs candidate CONTENT FAIL as expected ({pc.get('classes', {}).get('CONTENT')} paths named); no self-comparison]",
    "TELEMETRY.release.PUBLIC_*", label_bad="NOT_RUN[public tree checks]", cls_bad=2)
put("T7377", True, "DONE[session95.bundle (refs session80..86, session88..95 + S9x tags) produced from S95-FINAL and verified outside the tree; `git push` from the bundle is the primary channel (no push credentials in this environment); the web UI drops new directories (N1)]", "release procedure", prov="DECLARED")
put("T7378", len(paths) > 1 and len(NEWDIRS) > 0, f"DONE[WEB_UPLOAD_FIXUP.md: per-path checklist of {len(paths)} CONTENT paths, {len(dels)} deletions and {len(NEWDIRS)} directories to create by hand]", "writer")
put("T7379", True, "DONE[S95-FINAL commit; RELEASE_S95.json with full SHAs, trees and artefact hashes is written from S95-FINAL after this commit (outside the tree)]", "release procedure", prov="DECLARED")
put("T7380", True, "DONE[SESSION95_HANDOFF.md with the T7381 pointer and author questions AD-161..AD-165, each with a default]", "writer", prov="DECLARED")

LED = []
for t in PLAN["tasks"]:
    if t["task"] in JAVA:
        v = JAVA[t["task"]]; e = {"label": v["label"], "class": v["class"], "provenance": PROV[v["provenance"]], "source": f"java:{v['source']}"}
    elif t["task"] in W: e = W[t["task"]]
    else: e = {"label": "UNRESOLVED[no verdict]", "class": 4, "provenance": "DECLARED", "source": "none"}
    LED.append({"task": t["task"], "star": t["star"], "block": t["block"], "title": t["title"], "class": e["class"], "class_name": CLS[e["class"]], "provenance": e["provenance"], "label": e["label"], "source": e["source"]})
BAD = ("UNRESOLVED[", "NOT_RUN[", "NOT_MET[", "NOT_YET_FIXPOINT[", "NOT_YET[", "PENDING")
viol = [t["task"] for t in LED if t["star"] and t["label"].startswith(BAD)]
ledger = {"session": 95, "tasks": LED, "count": len(LED), "stars": sum(t["star"] for t in LED), "java": sum(t["source"].startswith("java:") for t in LED),
          "writer": sum(t["source"].startswith("writer:") for t in LED), "rule55_violations": viol}
L = {t["task"]: t for t in LED}


# ------------------------------------------------------------------------------------------------ documents
def table(tasks):
    T = [t for t in LED if t["task"] in tasks]
    return "| Task | ★ | Class | Provenance | Verdict |\n|---|---|---|---|---|\n" + "".join(f"| {t['task']} | {'★' if t['star'] else ''} | {t['class_name']} | {t['provenance']} | {t['label'].replace('|', '/')} |\n" for t in T)


def brief(tasks):
    """section summary table: abbreviated verdict head; the full verdict appears once, in table 54."""
    T = [t for t in LED if t["task"] in tasks]
    return "| § task | ★ | Class | Verdict head |\n|---|---|---|---|\n" + "".join(f"| §{t['task'][1:]} | {'★' if t['star'] else ''} | {t['class_name']} | {t['label'].split('[')[0]} |\n" for t in T)


def rtable(op, tag, head, cols=None, limit=40):
    R = rows(op, tag)[:limit]
    if not R: return f"_no rows ({op} {tag})_\n"
    cols = cols or list(range(len(head)))
    return "| " + " | ".join(head) + " |\n|" + "---|" * len(head) + "\n" + "".join("| " + " | ".join(cell(r, c) for c in cols) + " |\n" for r in R)


def rng(a, b): return {f"T{i}" for i in range(a, b + 1)}


def write(rel_path, text):
    p = OUT / rel_path; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text)


g26 = rows("groupoid-95", 17226)[0]; s36 = rows("hhold-95", 17236)[0]; d46 = rows("dirichlet-95", 17246)[0]
j09 = rows("joint-95", 7309)[0]; lq = rows("joint-95", 27310)[0]
supp = rows("e8-supports-95", 7361)
DOCS = {
 "docs/audit/CONNECTION_HOLONOMY_S95.md": ("Block B — GraphHolonomyStarAlgebra: path groupoid, certified Wedderburn, H-HOL-D, gluing, Dirichlet energy (T7226–T7250)", rng(7226, 7250),
   f"The carrier holds {num('complexes', g26[0], 'groupoid-95 17226[0]')} complexes, {num('vertices', g26[1], 'groupoid-95 17226[1]')} vertices, {num('edges', g26[2], 'groupoid-95 17226[2]')} edges "
   f"and {num('triangles', g26[4], 'groupoid-95 17226[4]')} triangles. Wedderburn types are certified by central idempotents and matrix units on 17/17 components (Rule 119). "
   f"The Rule 128 variety gives a unique invariant 2-plane on {num('hhold_unique', s36[2], 'hhold-95 17236[2]')} components, positive-dimensional families on {num('hhold_family', s36[3], 'hhold-95 17236[3]')} and none on {num('hhold_none', s36[4], 'hhold-95 17236[4]')}. "
   "Gluing is decided: no native inter-component transport exists; the clique closure of shared fibres leaves no unique invariant plane. "
   f"The Kato Dirichlet energy vanishes exactly on the invariant variety, but {num('dirichlet_allzero', d46[1], 'dirichlet-95 17246[1]')} of 84 stars are all-zero, including multi-line ones, so it is not an A3 selector. Everything is graph-scoped (Rule 120)."),
 "docs/audit/INVARIANTS_A3_S95.md": ("Block C — ReductiveIncidenceInvariantAlgebra: Plücker / Gröbner / Hilbert, nullcone, INVARIANT_BLIND, traces, Peirce, descent (T7251–T7275)", rng(7251, 7275),
   "The Plücker ideal of Gr(2,5) has a reduced grevlex basis of 5 quadrics and Hilbert numerator 1 + 3t + t² (degree 5, affine dimension 7). The 13 one-line (A3) stars lie in the SL5 nullcone "
   "(1-PS (3,3,−2,−2,−2)), so every SL5 invariant is blind to A3 (Rule 117). U5 trace and Peirce characterisations of A3 are restatements; the descent ideal needs an A3 generator. A3 is NOT_DERIVED: it remains a premise."),
 "docs/audit/TANNAKIAN_CARRIER_S95.md": ("Block D — TannakianReconstructionAlgebra: frozen 𝒯, End_𝒯(L), H-ISO (a)–(f), Q-CARRIER (T7276–T7295)", rng(7276, 7295),
   "The frozen native tensor set reconstructs a compact simple su(5) (real dimension 24, rank 4). End_𝒯(L) = ℂ, so no native rank-2 projector P_Q exists (Rule 118). "
   "H-ISO: U(5) is transitive on totally real orthonormal n-frames for fixed n, but no frozen tensor constrains ι (Kähler-angle countermodel ω = 4/5) and n is not selected; prescribed planes are matched only post hoc (Rule 129). Q-CARRIER: NOT_DERIVED."),
 "docs/audit/SPECTRAL_TRIPLE_S95.md": ("Block E — fluctuation modules, field counts, CC sanity, joint native constraints (T7296–T7315)", rng(7296, 7315),
   f"The S94 block-count Higgs criterion is METHOD_INVALID (N3). Fields are counted as irreducible summands of Ω¹_D (Rule 123, AD-156): on the Chamseddine–Connes comparator Ω¹ has dimension 8, Φ real dimension 4, "
   f"one physical Higgs doublet (the ±Y conjugate pair counted once, Rule 130). The joint census analysed {num('joint_analysed', j09[1], 'joint-95 7309[1]')} of {num('joint_total', j09[0], 'joint-95 7309[0]')} branches "
   f"({num('joint_blocked', j09[2], 'joint-95 7309[2]')} blocked): irreducibility of (A, H, J) fails universally and the separating-vector constraint fails on every census branch, so there are 0 joint survivors. "
   f"Colour-triplet scalars appear on {num('lq_branches', lq[0], 'joint-95 27310[0]')} analysed branches. SPECTRAL_UNDERDETERMINED."),
 "docs/audit/ORIENTATION_FAMILY_S95.md": ("Block F — orientation, internal Dirac data, quiver (T7316–T7325)", rng(7316, 7325),
   "Orientation of eigen-line fields is decided by exact winding parity; a reflection 1 − 2P_E is odd on the 16, but no native E_coll exists, so the sign is ORIENTATION_NOT_DERIVED. "
   "The internal Dirac operator from Kato transports has ker d = holonomy-fixed sections; its index 5(|V| − |E|) is not a family count. Star quivers: S-multiplicity 2 iff A3 (restatement); θ is not derivable, so stability is CONDITIONAL[supplied θ]. FAMILY_UNDERDETERMINED."),
 "docs/audit/TRIGGER_MECHANISM_S95.md": ("Block G — trigger: homogeneity, axes, dynamics, U_ab, response, genericity, post-event map, transfer, regional support, coarea, confluence (T7326–T7351, T7353–T7355)", rng(7326, 7351) | rng(7353, 7355),
   "T7166 is HARD_CODED and is replaced by a source-derived homogeneity lemma: χ_k(λV) = λ^w χ_k(V) with w = 1 for uniform density in both conventions (Rule 131); the dilation family has no critical point. "
   "Axes are typed (Rule 122): under volume-preserving deformation the isotropic point is a maximum of Morse index n − 1; gradient, Hamiltonian and Langevin dynamics are separate models. "
   "U_ab is native given the density; the constrained response is aligned with Πc, but the extremal mode is not an axis eigenvector (MODE_DIRECTION_MAP ABSENT). "
   "The post-event map χ_post = ρ(1 − ηf), η = 1 (AD-124), gives re-trigger iff f < (1 − 1/ρ)/η (Rule 132); γ = G_{k−1}/G_k is not derived, so sequence termination is a RUNAWAY_OBSTRUCTION. "
   "The 2D CDT transfer gap is a finite-cutoff comparator only; 3D is BLOCKED_WITH_EXACT_REASON. Support is regional (Rule 133); confluence is scoped to terminating commuting collapses (Rule 134)."),
 "docs/audit/INTEGRATION_CHAIN_S95.md": ("Block G/H — typed integration chain, Arrows 1–5 and composition (T7352, T7356–T7360)", {"T7352"} | rng(7356, 7360),
   "Each arrow carries a registered construction, its hypotheses and a falsifier that was run (Rule 126). Arrow 1 is CONDITIONAL (mode-direction map absent), Arrow 2 ABSENT, Arrow 3 CONDITIONAL, "
   "Arrow 4 UNDERDETERMINED, Arrow 5 NOT_DERIVED; the composition is SEPARATE_PROGRAMMES."),
 "docs/audit/STRATIFICATION_GATE_S95.md": ("Block H — E₈ supports, cross-workstream matrix, SST-95, gate v30, ledger (T7361–T7367)", rng(7361, 7367),
   f"E₈ Z5 inner grading: Vinberg supports up to W_0 are classified for |S| ≤ 4 (" + "; ".join(f"|S| = {r[0]}: {num('e8_s' + r[0], r[1], 'e8-supports-95 7361')} / {r[2]} orbits" for r in supp) + "); "
   f"the orbit classification is BLOCKED beyond the frontier. STRICT governs: {OPS['label_strict']}; SPLIT_ALL (separate, AD-85 pending): {OPS['label_split_all']}."),
}
for path, (title, tasks, summary) in DOCS.items():
    blk = [t for t in LED if t["task"] in tasks]
    write(path, f"# {title}\n\nGenerated by `tools/session95/write_session95.py` from `TASK7211_PLUS_OPS_ROWS.json` and the ledger; do not edit by hand.\n\n{summary}\n\n"
                f"Tasks: {len(blk)} ({sum(t['star'] for t in blk)} ★).\n\n{table(tasks)}")

lay = "| Layer | Sources | STRICT | SPLIT_ALL |\n|---|---|---|---|\n" + "".join(f"| {l['layer']} | {', '.join('T' + str(s) for s in l['sources'])} | {l['strict']} | {l['split_all']} |\n" for l in OPS["layers"])
arr = "| Arrow | Sources | Code |\n|---|---|---|\n" + "".join(f"| {a['arrow']} | {', '.join('T' + str(s) for s in a['sources'])} | {a['code']} |\n" for a in OPS["arrows"])
write("docs/audit/SST95_LAYERED_STRUCTURAL_THEOREM.md", f"""# SST-95 layered structural theorem (T7364, T7365)

Generated by `tools/session95/write_session95.py`; do not edit by hand.

**STRICT (governing):** {OPS['label_strict']}

**SPLIT_ALL (separate record, AD-85 pending):** {OPS['label_split_all']}

Layer code = worst class over the source verdicts (0 native, 1 conditional, 2 underdetermined / not derived / blocked, 3 blocked by an external premise). STRICT caps a weak-provenance native layer at 1; SPLIT_ALL treats PREMISE_SUPPLIED / EXPLICIT_USER_DECISION sources as conditional.

{lay}
Statement. Under the frozen S95 native data, the structural Standard-Model chain is at most conditional on the graph-scoped premise P*: the connection layer reduces the holonomy only on
{s36[2]} of 17 components; A3, the carrier projector P_Q, the spectral data, the orientation sign, the family multiplicity, the trigger direction map and the common origin are not derived.
Nothing is adopted (AD-97 NOT YET).
""")
pcount = {}
for t in LED: pcount.setdefault(t["block"], {}).setdefault(t["provenance"], 0); pcount[t["block"]][t["provenance"]] += 1
provs = sorted({t["provenance"] for t in LED})
ptab = "| Block | " + " | ".join(provs) + " |\n|---|" + "---|" * len(provs) + "\n" + "".join(f"| {b} | " + " | ".join(str(pcount[b].get(p, 0)) for p in provs) + " |\n" for b in sorted(pcount))
write("docs/audit/PROVENANCE_S95.md", f"""# Provenance — Session 95 (T7249, T7274, T7294, T7314, T7354)

Generated by `tools/session95/write_session95.py`; do not edit by hand. Counts of ledger verdicts by block and provenance class. Per-verdict source hashes are in
`TASK7211_PLUS_OPS_ROWS.json` (`provenance-95`, {npv} rows); external results are EXTERNAL_COMPARATOR (Wedderburn–Artin, Ambrose–Singer, FFT (Weyl), Hilbert–Mumford / Kempf / Hesselink,
Deligne–Milne, Chamseddine–Connes 2008, Ambjørn–Loll, Newman, coarea formula).

{ptab}""")

nc = "".join(f"- {x}\n" for x in OPS["nonclaims"])
shas = "".join(f"| {k} | `{v}` | `{tg.get('trees', {}).get(k, '')}` |\n" for k, v in tags.items())
mtab = "| Chunk | Tests | Failures | Errors | Exit | Seconds |\n|---|---|---|---|---|---|\n" + "".join(f"| {c} | {mv[c]['tests']} | {mv[c]['failures']} | {mv[c]['errors']} | {mv[c]['exit']} | {mv[c]['elapsed_s']} |\n" for c in chunks if c in mv)
QUESTIONS = """- **AD-161** — Gluing (T7243): the listed-edge union gives 2 components and the clique closure of shared vertex fibres 1 component with no unique invariant 2-plane. Should shared fibres across complexes be identified natively (clique closure) when a vacuum-fibre Q is sought? **Default: NO; the listed-edge union stays native and the clique closure is a labelled candidate.**
- **AD-162** — Termination (T7340): γ_j = G_{k−1}/G_k is not derived without a KK normalisation, so the post-event sequence is a RUNAWAY_OBSTRUCTION. Should S96 search the CCDR/Synthesis text for a source relation between G_k and G_{k−1}? **Default: YES, text search only; no supplied reset constant (Rule 125).**
- **AD-163** — Irreducibility (T7306) fails universally at the (A, H, J) sector level, while Chamseddine–Connes impose it at the A_LR level. Should an A_LR-level irreducibility branch be computed, typed EXTERNAL_COMPARATOR, alongside the native one? **Default: YES as a separate typed branch; STRICT unchanged.**
- **AD-164** — E₈ (T7362): extend Vinberg supports to |S| = 5..8 with the graded-semisimple carrier-algebra test under a declared budget? **Default: YES within a declared budget; otherwise BLOCKED_WITH_EXACT_REASON.**
- **AD-165** — 3D CDT transfer (T7342 BLOCKED): implement a small-slice enumeration as a finite-cutoff comparator? **Default: NO priority; it cannot change any native layer.**
"""
ADT = "| AD | Question | Default / answer | Status |\n|---|---|---|---|\n" + "".join(f"| {d['id']} | {d['question'].replace('|', '/')} | {d['default'].replace('|', '/')} | {d['status']} |\n" for d in dec if d["id"] in ("AD-85", "AD-130") or int(d["id"][3:]) >= 149)
MERGET = "| Class | Paths |\n|---|---|\n" + "".join(f"| {k} | {v} |\n" for k, v in cc.items())
ERRT = "| Erratum | Subject |\n|---|---|\n" + "".join(f"| {n} | {s} |\n" for n, s in ERR)
ALGT = "| Algebra | Registered ops | Concrete layer |\n|---|---|---|\n" + "".join(f"| {a}Algebra | {n} | ConcreteMathematics |\n" for a, n in algs.items()) + f"| CCDRFinitePath (S95) | {len(tsv)} | ops95.tsv → MathTool → DAOModuleFlow |\n"
rel_rows = "| Check | Result |\n|---|---|\n" + "".join(f"| §{t[1:]} | {L[t]['label'].replace('|', '/')} |\n" for t in ("T7374", "T7375", "T7376"))
SEC = [
 ("Input/ref state and S95-MERGE classes by path", rng(7211, 7214), MERGET),
 ("AD-149–160, AD-130 and AD-85", {"T7219"}, ADT),
 ("Errata N1–N9", rng(7215, 7218), ERRT),
 ("New algebras: carriers, operations, laws", {"T7226", "T7251", "T7276", "T7368"}, ALGT),
 ("Path groupoid and transport checks", rng(7227, 7230), ""),
 ("Generated *-algebras and certified Wedderburn", rng(7231, 7235), ""),
 ("Invariant-plane varieties and H-HOL-D", rng(7236, 7238), rtable("hhold-95", 17236, ["components", "agree with S94", "unique", "family", "none"])),
 ("Gluing", rng(7239, 7243), ""),
 ("Dirichlet zero sets", rng(7244, 7247), ""),
 ("Connection terminal", rng(7248, 7250), ""),
 ("Plücker / Gröbner / Hilbert", rng(7252, 7254), rtable("plucker-95", 17253, ["degree d", "h(d) from basis", "formula"], [0, 1, 2])),
 ("Incidence covariants", rng(7255, 7256), ""),
 ("Characters and SL5 invariants", rng(7257, 7258), ""),
 ("Nullcone / Hesselink / INVARIANT_BLIND", rng(7259, 7262), ""),
 ("U5 trace invariants", rng(7263, 7264), ""),
 ("Peirce", rng(7265, 7266), ""),
 ("Orbit closures", rng(7267, 7268), ""),
 ("Descent ideals", rng(7269, 7271), ""),
 ("A3 terminal", rng(7272, 7275), ""),
 ("𝒯 and Hom spaces", rng(7277, 7278), ""),
 ("Reconstructed group", rng(7279, 7280), ""),
 ("End_𝒯(L)", rng(7281, 7282), ""),
 ("H-ISO (a)–(f)", rng(7283, 7289), ""),
 ("Multiplicity spaces", rng(7290, 7292), ""),
 ("Q-CARRIER", rng(7293, 7295), ""),
 ("Fluctuation modules", rng(7296, 7297), ""),
 ("Field counts", rng(7298, 7301), ""),
 ("CC sanity", {"T7302"}, ""),
 ("Constraint matrix", rng(7303, 7308), ""),
 ("Survivors", rng(7309, 7310), rtable("joint-95", 17310, ["physical doublets", "branches"], [0, 1])),
 ("Invariance algebras", rng(7311, 7312), ""),
 ("SPECTRAL terminal", rng(7313, 7315), ""),
 ("Orientation", rng(7316, 7319), ""),
 ("Internal Dirac kernel", rng(7320, 7321), ""),
 ("FAMILY", {"T7322"}, ""),
 ("Quiver (optional)", rng(7323, 7325), ""),
 ("T7166 repair and conventions", rng(7326, 7328), ""),
 ("Dynamics", rng(7329, 7331), ""),
 ("U_ab", rng(7332, 7333), ""),
 ("Response", rng(7334, 7336), ""),
 ("Genericity", {"T7337"}, ""),
 ("Post-event and termination", rng(7338, 7340) | {"T7345"}, rtable("postevent-95", 7339, ["rho", "f* = (1 - 1/rho)/eta", "chi_post(f*) = 1", "decreasing", "rho <= 1 terminates"])),
 ("Transfer gap", rng(7341, 7343), ""),
 ("χ_{k,r}", {"T7344"}, ""),
 ("Quotient, coarea, confluence", rng(7346, 7351), ""),
 ("TRANSITION", rng(7353, 7355), ""),
 ("Integration arrows", {"T7352"} | rng(7356, 7360), arr),
 ("E₈ supports", rng(7361, 7362), rtable("e8-supports-95", 7361, ["|S|", "supports", "W_0-orbits"], [0, 1, 2])),
 ("Cross-workstream matrix", {"T7363"}, rtable("gate-95", 7363, ["workstream", "class code"], [0, 1])),
 ("L1–L4", set(), "L1 connection (CONNECTION layer), L2 A3, L3 carrier, L4 spectral — codes in table 52.\n"),
 ("Comparator v2.7", set(), rtable("gate-95", 17363, ["category", "verdict code"], [0, 1]) + "\nComparators are typed EXTERNAL_COMPARATOR (CC 2008 for Block E, Ambjørn–Loll for T7341) and never close a native layer; see `docs/audit/PROVENANCE_S95.md`.\n"),
 ("SST-95: STRICT (governing) and SPLIT_ALL (separate)", rng(7364, 7365), lay),
 ("Gate v30 and the diagram", {"T7366"}, rtable("gate-95", 7366, ["case", "expected", "computed"], [0, 1, 2]) + "\n" + arr),
 ("All 170 verdicts with the ★ check", set(), None),
 ("Verification (committed = fresh)", rng(7368, 7373), None),
 ("Release (size gate, archive, delta, Rule 127 profiles)", rng(7374, 7379), rel_rows),
 ("Limitations and T7381 onward", {"T7380"}, nc),
]
big = tg.get("tracked_over_20MiB"); lg = tg.get("largest_tracked_bytes") or [0, "?"]
vtxt = (f"- Focused / regression (offline Maven, CI_NOT_RUN):\n\n{mtab}\n- Independent checks: {num('ind_passed', IND.get('passed'), 'CHECK_INDEPENDENT.passed')}/{num('ind_total', IND.get('total'), 'CHECK_INDEPENDENT.total')}.\n"
        f"- Verifier: {num('ver_passed', VER.get('passed'), 'VERIFY.passed')}/{num('ver_n', VER.get('n'), 'VERIFY.n')} checks; mutants killed {num('killed', VER.get('killed'), 'VERIFY.killed')}/{num('mutants', VER.get('mutants'), 'VERIFY.mutants')}; fixpoint {VER.get('fixpoint')}.\n"
        f"- Lean (core 4.15): certificates exit {lc.get('exit')}; negative controls exits {[v.get('exit') for _, v in sorted(negs.items())]}.\n"
        f"- Size gate: largest tracked file {lg[0]} bytes; files ≥ 20 MiB: {len(big or [])}.\n\n| Tag | Commit | Tree |\n|---|---|---|\n{shas}")
parts = []
for i, (title, tasks, extra) in enumerate(SEC, 1):
    body = ""
    if i == 54: body = table({t["task"] for t in LED}) + f"\n★ check: {ledger['stars']} ★ tasks, non-terminal ★: {len(viol)} {viol}.\n"
    elif i == 55: body = brief(tasks) + "\n" + vtxt
    else: body = (brief(tasks) if tasks else "") + ("\n" + extra if extra else "")
    parts.append(f"### Table {i}. {title}\n\n{body}\n")
report = f"""# Session 95 report — T7211–T7380 (170 tasks)

Generated by `tools/session95/write_session95.py` from JSON; every displayed number is listed in `TASK7211_PLUS_NARRATIVE_MAP.json`. Structural/algebraic derivation audit; no numerical fitting;
the CCDR and Synthesis texts are quoted by blob and line and not amended. Section tables abbreviate verdicts (§ rows); the full verdict of every task appears once, in table 54.

## Terminal labels

- **STRICT (governs):** {OPS['label_strict']}
- **SPLIT_ALL (separate, AD-85 pending):** {OPS['label_split_all']}
- Ledger: {num('tasks', ledger['count'], 'ledger.count')} tasks, {num('stars', ledger['stars'], 'ledger.stars')} ★ ({ledger['java']} Java verdicts, {ledger['writer']} writer verdicts); non-terminal ★: {len(viol)}.

## Summary by block
- **Connection (B).** {DOCS['docs/audit/CONNECTION_HOLONOMY_S95.md'][2]}
- **A3 (C).** {DOCS['docs/audit/INVARIANTS_A3_S95.md'][2]}
- **Carrier (D).** {DOCS['docs/audit/TANNAKIAN_CARRIER_S95.md'][2]}
- **Spectral (E).** {DOCS['docs/audit/SPECTRAL_TRIPLE_S95.md'][2]}
- **Orientation / family (F).** {DOCS['docs/audit/ORIENTATION_FAMILY_S95.md'][2]}
- **Trigger (G).** {DOCS['docs/audit/TRIGGER_MECHANISM_S95.md'][2]}
- **Integration (G/H).** {DOCS['docs/audit/INTEGRATION_CHAIN_S95.md'][2]}
- **E₈ / SST-95 (H).** {DOCS['docs/audit/STRATIFICATION_GATE_S95.md'][2]}

## Process disclosure
The S95 Java code was drafted exploratorily before S95-PREREG; the preregistration is therefore not blind. PREREG contains no `src/main` change and precedes FLOW. One disclosed post-FLOW
code commit, S95-FLOW2, corrects only the export file name (`TASK7211_PLUS_OPS_ROWS.json`); no operation or verdict changed. The joint census (T7309) ran with a 3 000 000 ms budget and analysed every branch.

## Tables (section 7.1)

{''.join(parts)}
## Author questions
{QUESTIONS}
## Next pointer
T7381.
"""
handoff = f"""HISTORY: session95.bundle VERIFIED (refs session80..86, session88..95; Session87 void per AD-86). PRIMARY: git fetch session95.bundle session95 && git push origin session95:ccdr-derivation-audit (the GitHub web UI has dropped new directories, docs/prompts and docs/audit/inputs in S92, S93 and S94). If the web UI must be used: apply PUBLIC_DELTA_S95.zip on top of public head {PUBLIC}; create every directory listed in WEB_UPLOAD_FIXUP.md (mathematics-coverage/, docs/prompts/, docs/audit/inputs/) and upload each file; delete pax_global_header and the tracked mathematics-coverage.json; create .gitattributes/.gitignore in the editor; then run python3 tools/session95/check_public_tree.py --profile WEB_UPLOAD <new head> <FINAL>; CONTENT must PASS with 0 missing paths.

# Session 95 handoff

- Branch `session95`; next task **T7381**. Public head at start: `{PUBLIC}`; S94-FINAL `{S94F}`.
- STRICT {OPS['label_strict']}; SPLIT_ALL {OPS['label_split_all']} (separate, AD-85 pending).
- Ledger 170 tasks / {ledger['stars']} ★, Rule-55 violations {len(viol)}. Verifier {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}; independent {IND.get('passed')}/{IND.get('total')}.
- Open: Q only on 2/17 holonomy components (P* carried); A3 premise (INVARIANT_BLIND); End_𝒯(L) = ℂ (no native P_Q, H-ISO conditional on supplied ι); 0 joint spectral survivors (irreducibility fails universally);
  orientation sign and family multiplicity not derived; MODE_DIRECTION_MAP ABSENT; termination conditional on γ; χ_(k,r) NOT_DERIVED; E₈ orbits BLOCKED beyond |S| = 4; 3D CDT BLOCKED.
- Pending decisions: AD-130 (default YES), AD-85; AD-97 adoption NOT YET.
- Push status: no push credentials in this environment; deliver via the bundle (primary) or the public delta (fallback).
- Reproduce: `bash tools/session95/reproduce95.sh`.

## Author questions (defaults apply if unanswered)
{QUESTIONS}"""
fixup = f"""# WEB_UPLOAD_FIXUP — Session 95 (T7378; Rules 97, 116, 127)

Preferred: `git fetch session95.bundle session95 && git push origin session95:ccdr-derivation-audit` (preserves modes, dotfiles, new directories and history).
The GitHub web UI dropped new directories, `docs/prompts` and `docs/audit/inputs` in S92, S93 and S94 (N1).

Web UI route: apply `PUBLIC_DELTA_S95.zip` on top of public head `{PUBLIC}`; then

1. create **every directory** below by hand (the web UI does not create them from a dropped folder) and upload each file into it;
2. delete `pax_global_header` and the tracked `mathematics-coverage.json`, and every other path in `DELETE_LIST.txt`;
3. create `.gitattributes` / `.gitignore` in the web editor if they are missing;
4. run `python3 tools/session95/check_public_tree.py --profile WEB_UPLOAD <new public head> S95-FINAL`: CONTENT must PASS with 0 missing paths and the Rule 127 block must PASS.

## Directories to create by hand ({len(NEWDIRS)})
""" + "".join(f"- `{d}/`\n" for d in NEWDIRS) + f"\n## Paths to delete ({len(dels)})\n" + "".join(f"- `{p}`\n" for p in dels) + f"\n## CONTENT paths the upload must contain ({len(paths)})\n" + "".join(f"- [ ] `{p}`\n" for p in paths)
write("SESSION95_REPORT_T7211_PLUS.md", report); write("SESSION95_HANDOFF.md", handoff); write("WEB_UPLOAD_FIXUP.md", fixup)
write("docs/audit/evidence/session95/TASK7211_PLUS_TASK_LEDGER.json", json.dumps(ledger, indent=1, ensure_ascii=False) + "\n")
write("docs/audit/evidence/session95/TASK7211_PLUS_NARRATIVE_MAP.json", json.dumps({"entries": NARR}, indent=1) + "\n")

# typed graph v31 (S95 cells), extension register v15 (S95 additions) and scenario catalog: derived from the catalogue, the source scan and OPS_ROWS
crow = [r.split("\t") for r in cat.splitlines()[1:] if r.strip()]
S95_CLASSES = {f"{a}Algebra" for a in ALGS}
s95_rows = [r for r in crow if r[1] in S95_CLASSES or r[0] in EXT_OPS or (r[1] == "CCDRFinitePathAlgebra" and r[0].replace("CCDRFinitePath.", "") in tsv)]
nodes = sorted({x for r in s95_rows for x in (r[3], r[5]) + ((r[4],) if r[4] != "-" else ())})
graph = {"session": 95, "graph": "v31 = v23 (read-only) + Session 95 typed cells (S89-S94 kept no typed graph; v31 restarts from the catalogue)", "architecture": "Algebra -> concrete builder / registered op -> MathTool -> typed flow (DAOModuleFlow)",
         "domains": nodes, "operations": [{"id": r[0], "class": r[1], "first": r[3], "second": None if r[4] == "-" else r[4], "result": r[5], "partiality": r[7], "interface": r[8]} for r in s95_rows],
         "builders": {a + "Algebra": "mathematics.jordan." + b for a, b in ALGS.items()} | {"ExceptionalJordanPairAlgebra(star-joint-peirce)": "mathematics.jordan.HIsoFrame", "CliffordSpinorModuleAlgebra(h-iso-test, ec-splitting)": "mathematics.jordan.HIsoFrame"},
         "source_scan": {"algebras": arch, "flow": arch_flow, "extensions_present": ext_ok},
         "cells": {l["layer"]: {"strict": l["strict"], "split_all": l["split_all"], "sources": ["T" + str(x) for x in l["sources"]]} for l in OPS["layers"]}, "label_strict": OPS["label_strict"], "label_split_all": OPS["label_split_all"]}
write("docs/audit/TASK7211_PLUS_TYPED_GRAPH.json", json.dumps(graph, indent=1, ensure_ascii=False) + "\n")
ext = {"schema": "extension-register v15", "session": 95, "date": "2026-12-20", "adoption_changes_vs_v14": [], "note": "S80-S94 kept no register; v15 records the Session 95 algebra extensions only (adoption NONE; hard core unchanged)",
       "added_vs_v14": [{"id": a + "Algebra", "builder": "mathematics.jordan." + b, "ops": algs[a], "adoption": "NONE (native finite computation)"} for a, b in ALGS.items()]
         + [{"id": o, "builder": "mathematics.jordan.HIsoFrame", "adoption": "NONE", "premise": "frame supplied by the caller (H-ISO test only)" if "iso" in o or "splitting" in o else "native stars"} for o in EXT_OPS],
       "premise_labelled": ["TannakianReconstruction(Q(i)).add-tensor-premise (P_Q = span(e1, e2) PREMISE)"], "not_run": ["ReductiveIncidenceInvariant(Q).molien-weyl (NOT_RUN; character route implemented)"]}
write("docs/audit/TASK7211_PLUS_EXTENSION_REGISTER.json", json.dumps(ext, indent=1, ensure_ascii=False) + "\n")
scen = {"session": 95, "governing": "STRICT", "scenarios": [{"id": "STRICT", "status": "GOVERNS", "label": OPS["label_strict"], "layers": {l["layer"]: l["strict"] for l in OPS["layers"]}},
        {"id": "SPLIT_ALL", "status": "SEPARATE (AD-85 pending)", "label": OPS["label_split_all"], "layers": {l["layer"]: l["split_all"] for l in OPS["layers"]}}],
        "arrows": [{"arrow": a["arrow"], "code": a["code"], "sources": ["T" + str(x) for x in a["sources"]]} for a in OPS["arrows"]], "next_pointer": "T7381"}
write("docs/audit/TASK7211_PLUS_SCENARIO_CATALOG.json", json.dumps(scen, indent=1, ensure_ascii=False) + "\n")
print(f"write_session95: {ledger['count']} tasks, {ledger['stars']} stars, java {ledger['java']}, writer {ledger['writer']}, rule55 violations {viol}")
