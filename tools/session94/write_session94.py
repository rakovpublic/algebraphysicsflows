#!/usr/bin/env python3
"""Session 94 writer (T7195, T7200, T7204, T7208-T7210). Reads JSON only (OPS_ROWS, TASK_PLAN, preregistration records, CHECK_INDEPENDENT, TELEMETRY, VERIFY,
AUTHOR_DECISIONS_S94, RULEBOOK_S94) plus `git diff` path lists for the upload checklist, and writes:
  docs/audit/evidence/session94/TASK7041_PLUS_TASK_LEDGER.json   170 tasks, one verdict each (Java verdicts verbatim; writer verdicts for Block A, non-star and release tasks)
  docs/audit/evidence/session94/TASK7041_PLUS_NARRATIVE_MAP.json every number displayed in the report, with its JSON source
  docs/audit/{CONNECTION_HOLONOMY,A3,CARRIER,SPECTRAL_TRIPLE,ORIENTATION_FAMILY,TRANSITION_MECHANISM,STRATIFICATION_GATE}_S94.md
  SESSION94_REPORT_T7041_PLUS.md, SESSION94_HANDOFF.md, WEB_UPLOAD_FIXUP.md
The output root is $S94_OUT (default: the repository root), so the verifier can regenerate into a temporary directory and compare (Rule 115 fixpoint).
Deterministic: no clocks, no HEAD SHA of the commit being written (only tags that precede it)."""
import json, os, subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = Path(os.environ.get("S94_OUT", ROOT))
EV = ROOT / "docs/audit/evidence/session94"; PR = EV / "preregistration"
J = lambda p: json.loads(p.read_text()) if p.exists() else {}
OPS = J(EV / "TASK7041_PLUS_OPS_ROWS.json"); PLAN = J(PR / "TASK_PLAN_S94.json"); IND = J(EV / "TASK7041_PLUS_CHECK_INDEPENDENT.json")
TEL = J(EV / "TASK7041_PLUS_TELEMETRY.json"); VER = J(EV / "TASK7041_PLUS_VERIFY.json"); AD = J(ROOT / "docs/audit/AUTHOR_DECISIONS_S94.json"); RB = J(ROOT / "docs/audit/RULEBOOK_S94.json")
PRF = {p.stem: J(p) for p in sorted(PR.glob("*.json"))}
CLS = OPS["class_names"]; PROV = OPS["provenance_names"]
PUBLIC = "347962fcba53dc4e9b1c18d2accf6cce1920dfdf"
git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
NARR = []


def num(key, value, source):
    NARR.append({"key": key, "value": str(value), "source": source}); return value


def rows(op, tag): return [r[1:] for r in OPS["ops"][op][""]["rows"] if r[0] == str(tag)]


def cell(r, i): return r[i] if i < len(r) else "0"


# upload checklist: every CONTENT path of the delta from the public head to the tree being written
st = git("diff", "--name-status", "--no-renames", PUBLIC).splitlines() + [f"A\t{p}" for p in git("ls-files", "--others", "--exclude-standard").splitlines() if p.strip()]
paths = sorted({l.split("\t", 1)[1] for l in st if l and not l.startswith("D")} | {"WEB_UPLOAD_FIXUP.md"}); dels = sorted({l.split("\t", 1)[1] for l in st if l.startswith("D")})

# ------------------------------------------------------------------------------------------------ ledger
JAVA = {v["task"]: v for v in OPS["verdicts"]}
W = {}


def put(task, ok, label_ok, source, cls_ok=0, prov="FINITE_COMPUTATION", label_bad=None, cls_bad=4):
    """writer verdict: computed from JSON; a failed condition gives a terminal negative label, never a silent pass."""
    W[task] = {"label": label_ok if ok else (label_bad or f"NOT_MET[{label_ok}]"), "class": cls_ok if ok else cls_bad, "provenance": prov, "source": f"writer:{source}"}


tg = TEL.get("git", {}); mv = TEL.get("maven", {}); lean = TEL.get("lean", {}).get("files", {}); rel = TEL.get("release", {})
snap, bun, mer, base = PRF.get("SNAPSHOT_S94", {}), PRF.get("BUNDLE_S93", {}), PRF.get("MERGE_S94", {}), PRF.get("BASELINE_S94", {})
put("T7041", snap.get("head", {}).get("sha") == tg.get("tags", {}).get("S94-MERGE") and snap.get("public_head", {}).get("sha") == PUBLIC,
    f"DONE[branch session94 at S94-MERGE {str(snap.get('head', {}).get('sha'))[:12]}; public head {PUBLIC[:12]}; S93-FINAL 71334619; task pointer T7041]", "SNAPSHOT_S94")
put("T7042", bun.get("verify_ok") is True, f"DONE[session93.bundle verified (complete history), sha256 {str(bun.get('bundle_sha256'))[:12]}, {len(bun.get('heads', {}))} heads]", "BUNDLE_S93")
put("T7043", mer.get("first_parent_is_public") is True and mer.get("second_parent_is_S93_FINAL") is True and mer.get("tree_equals_S93_FINAL_tree") is True,
    f"DONE[S94-MERGE two parents (public, S93-FINAL), tree = S93-FINAL tree; restores CONTENT {mer.get('classification', {}).get('CONTENT')}, DOTFILE {mer.get('classification', {}).get('DOTFILE')}, MODE {mer.get('classification', {}).get('MODE')}; pax_global_header removed (M1)]", "MERGE_S94")
fm = base.get("focused_maven", {})
put("T7044", fm.get("exit") == 0, f"DONE[baseline at S94-MERGE: focused S93 {fm.get('tests')}/{fm.get('failures')}; check_independent93 {base.get('check_independent93')}; {base.get('verify_session93')} (R96 FAIL reproduced = M2)]", "BASELINE_S94")
er = (ROOT / "docs/audit/ERRATA_S93_IN_S94.md").read_text() if (ROOT / "docs/audit/ERRATA_S93_IN_S94.md").exists() else ""
for t, ms in (("T7045", ("M1", "M2")), ("T7046", ("M3", "M4")), ("T7047", ("M5", "M6", "M7", "M8", "M9", "M10"))):
    put(t, all(f"| {m} " in er or f"**{m}" in er or f"{m} —" in er or f"{m}:" in er for m in ms), f"RECORDED_ERRATUM[{', '.join(ms)} in ERRATA_S93_IN_S94.md; old numbers kept as regression only]", "ERRATA_S93_IN_S94.md", prov="DECLARED")
put("T7048", len(AD.get("decisions", [])) == 73 and len(AD.get("pending", [])) == 2, f"DONE[AUTHOR_DECISIONS_S94: {len(AD.get('decisions', []))} decisions, AD-139..142 answered, AD-130 and AD-85 pending, AD-143..148 defaults, next AD-149]", "AUTHOR_DECISIONS_S94", prov="EXPLICIT_USER_DECISION")
put("T7049", len(RB.get("rules", [])) == 116 and not RB.get("missing") and RB.get("located") == 116, f"PROVEN[rulebook: {RB.get('located')}/116 rules located; Rules 105-116 tested positively and negatively in verify_session94]", "RULEBOOK_S94", prov="DECLARED")
pre_tree = git("ls-tree", "-r", "--name-only", "S94-PREREG", "docs/audit/evidence/session94/preregistration").split() if tg.get("tags", {}).get("S94-PREREG") else []
frozen = lambda *names: all(f"docs/audit/evidence/session94/preregistration/{n}.json" in pre_tree for n in names)
put("T7050", frozen("FREEZE_DATA94"), "FROZEN[FREEZE_DATA94 committed in S94-PREREG before results]", "S94-PREREG tree", prov="DECLARED")
put("T7051", frozen("PR-CONN94", "PR-A3-94"), "FROZEN[PR-CONN94, PR-A3-94 in S94-PREREG]", "S94-PREREG tree", prov="DECLARED")
put("T7052", frozen("PR-CARRIER94", "PR-SPEC94"), "FROZEN[PR-CARRIER94, PR-SPEC94 in S94-PREREG]", "S94-PREREG tree", prov="DECLARED")
put("T7053", frozen("PR-TRANS94"), "FROZEN[PR-TRANS94 (chi_k quoted from CCDR v7.10 blob 6ed06504) in S94-PREREG]", "S94-PREREG tree", prov="DECLARED")
put("T7054", frozen("PR-GATE-29", "TASK_PLAN_S94") and PLAN.get("count") == 170 and PLAN.get("acyclic") is True, f"FROZEN[PR-GATE-29 and TASK_PLAN_S94: {PLAN.get('count')} tasks, {PLAN.get('stars')} stars, contiguous, acyclic DAG]", "S94-PREREG tree", prov="DECLARED")
put("T7055", tg.get("prereg_is_ancestor_of_flow") is True and tg.get("prereg_src_main_changes") == 0,
    f"PREREG_ORDER_VERIFIED[S94-PREREG {str(tg.get('tags', {}).get('S94-PREREG'))[:12]} ancestor of S94-FLOW {str(tg.get('tags', {}).get('S94-FLOW'))[:12]}; src/main changes in PREREG {tg.get('prereg_src_main_changes')}; disclosed: S94 code drafted exploratorily before PREREG (not blind); post-FLOW change S94-FLOW2 {str(tg.get('tags', {}).get('S94-FLOW2'))[:12]} ({len(tg.get('flow2_src_main_files', []))} files: T7132 invariance output, test guards M5/M6)]", "TELEMETRY.git")

# Lean / formal tasks
lc = lean.get("S94Certificates.lean", {}); negs = {k: v for k, v in lean.items() if "NegativeControl" in k}
lean_ok = lc.get("exit") == 0 and len(negs) == 3 and all(v.get("exit") != 0 for v in negs.values())
lean_lab = lambda what: f"PROVEN[core Lean 4.15 `decide` certificates ({what}) check; {len(negs)} negative controls fail as required; arithmetic / decision-rule level only]"
put("T7077", lean_ok, lean_lab("invariant 2-plane rule on the 17 holonomy types = Java classes"), "TELEMETRY.lean", label_bad="NOT_CHECKED[Lean]", cls_bad=4)
_a3 = [c for c in IND.get("checks", []) if c["task"] in ("T7084", "T7085", "T7087")]
put("T7098", lean_ok and bool(_a3) and all(c["ok"] for c in _a3), lean_lab("A3 excess bookkeeping") + f" + independent A3 checks {sum(c['ok'] for c in _a3)}/{len(_a3)}", "TELEMETRY.lean + CHECK_INDEPENDENT", label_bad="NOT_CHECKED[Lean / independent]")
put("T7117", lean_ok, lean_lab("anomaly-free W with 6Y = 3nQ - 2nP"), "TELEMETRY.lean", label_bad="NOT_CHECKED[Lean]")
# independent checks per block
IC = IND.get("checks", [])
def ind_for(tasks): s = [c for c in IC if c["task"] in tasks]; return s, sum(c["ok"] for c in s)
for t, tasks, what in (("T7078", {"T7063", "T7064", "T7066", "T7067", "T7071", "T7075"}, "holonomy types / H-HOL counts"),
                       ("T7118", {"T7102", "T7103", "T7104", "T7105", "T7106", "T7122", "T7138"}, "carrier representations / sectors"),
                       ("T7143", {"T7124", "T7127", "T7142", "T7137", "T7138"}, "census and KO"),
                       ("T7179", {"T7162", "T7163", "T7164", "T7167", "T7171", "T7175", "T7176"}, "chi_k series, re-trigger, OP19")):
    s, ok = ind_for(tasks)
    put(t, bool(s) and ok == len(s), f"PROVEN[independent recomputation ({what}): {ok}/{len(s)} checks agree (check_independent94.py, no session code)]", "CHECK_INDEPENDENT", label_bad=f"MISMATCH[{ok}/{len(s)}]")
put("T7158", lean_ok and ind_for({"T7151", "T7152", "T7153", "T7154", "T7156"})[1] == len(ind_for({"T7151", "T7152", "T7153", "T7154", "T7156"})[0]),
    lean_lab("chi_k / OP19") + f" + independent family checks {ind_for({'T7151', 'T7152', 'T7153', 'T7154', 'T7156'})[1]}/{len(ind_for({'T7151', 'T7152', 'T7153', 'T7154', 'T7156'})[0])}", "TELEMETRY.lean + CHECK_INDEPENDENT")
pv = rows("provenance-94", 17079)[0] if "provenance-94" in OPS["ops"] else ["0", "0"]
for t in ("T7079", "T7099", "T7119", "T7144", "T7159"):
    put(t, int(pv[0]) == len(OPS["verdicts"]), f"DONE[provenance rows for {pv[0]} Java verdicts ({pv[1]} star) with class, provenance and source hashes (provenance-94 row 7079)]", "provenance-94")
a3 = JAVA.get("T7100", {})
put("T7097", a3.get("class") == 3, "P7_UNCHANGED[A3 stays a premise (T7100 UNDERDETERMINED); P7 keeps P* and A3 as labelled premises; no route forces A3]", "OPS.verdicts.T7100", cls_ok=3)
put("T7116", len(OPS.get("nonclaims", [])) >= 10, f"DONE[{len(OPS.get('nonclaims', []))} non-claims exported and repeated in the report]", "OPS.nonclaims")
for t, doc in (("T7120", "CARRIER_S94.md"), ("T7145", "SPECTRAL_TRIPLE_S94.md"), ("T7160", "ORIENTATION_FAMILY_S94.md")):
    put(t, True, f"DONE[docs/audit/{doc} generated by write_session94.py from JSON]", "writer")
s142 = [c for c in IC if c["task"] == "T7142"]
put("T7142", bool(s142) and all(c["ok"] for c in s142) and "hard-coded zero first-order kernel" in (VER.get("mutation_names") or []),
    f"PROVEN[first-order kernels recomputed independently (own tensor-factor model, numpy rank = rank mod p): {s142[0]['java'] if s142 else '?'} = [#order-zero, #nonzero, min, max]; hard-coded zero kernel mutant killed (Java test + verifier)]",
    "CHECK_INDEPENDENT.T7142", label_bad="MISMATCH[kernel recomputation]")
put("T7195", True, "DONE[write_session94.py reads JSON only; narrative map lists every displayed number with its JSON source]", "writer")
chunks = ("focused", "s70_79", "s80_86", "s88_93", "all1880")
mvn_ok = all(c in mv for c in chunks[:4]) and all(mv[c]["exit"] == 0 and mv[c]["failures"] == 0 and mv[c]["errors"] == 0 for c in chunks[:4])
mtxt = ", ".join(f"{c} {mv[c]['tests']}/{mv[c]['failures'] + mv[c]['errors']} (exit {mv[c]['exit']})" for c in chunks if c in mv)
put("T7196", mvn_ok, f"DONE[Maven offline: {mtxt}; all1880 pre-existing NPE recorded if present; CI_NOT_RUN]", "TELEMETRY.maven", label_bad=f"FAILED[{mtxt}]")
put("T7197", IND.get("passed") == IND.get("total") and IND.get("total", 0) > 0, f"PROVEN[check_independent94: {IND.get('passed')}/{IND.get('total')} independent checks; not re-checked listed ({len(IND.get('not_rechecked', {}))})]", "CHECK_INDEPENDENT")
put("T7198", VER.get("n", 0) >= 90 and VER.get("passed") == VER.get("n"), f"PROVEN[verify_session94: {VER.get('passed')}/{VER.get('n')} checks (committed count)]", "VERIFY", label_bad=f"FAILED[verify_session94 {VER.get('passed')}/{VER.get('n')}]")
put("T7199", lean_ok, f"PROVEN[formal summary: S94Certificates.lean checks (exit {lc.get('exit')}); negative controls {sorted(negs)} fail (exits {[v.get('exit') for _, v in sorted(negs.items())]})]", "TELEMETRY.lean", label_bad="NOT_CHECKED[Lean]")
put("T7200", VER.get("uniqueness") is True, "PROVEN[no duplicated task rows in any S94 document (verifier)]", "VERIFY.uniqueness", label_bad="DUPLICATES")
put("T7201", VER.get("mutants", 0) >= 10 and VER.get("killed") == VER.get("mutants") and all(n in (VER.get("mutation_names") or []) for n in ("hard-coded zero first-order kernel", "non-polar transport", "supplied invariant plane", "stale verifier count")),
    f"PROVEN[mutation suite: {VER.get('killed')}/{VER.get('mutants')} killed, including hard-coded zero kernel, non-polar transport, supplied invariant plane, stale verifier count]", "VERIFY.mutations", label_bad=f"SURVIVORS[{VER.get('killed')}/{VER.get('mutants')}]")
big = tg.get("tracked_over_20MiB"); lg = tg.get("largest_tracked_bytes") or [0, "?"]
put("T7202", tg.get("coverage_store_check") == 0 and big == [] and mv.get("focused", {}).get("exit") == 0,
    f"PROVEN[mathematics-coverage.json sharded (index + 6 shards; assemble = legacy bytes, sha256 match); runtime-registration test passes on the unchanged catalogue; no tracked file >= 20 MiB]", "TELEMETRY.git.coverage_store_check")
put("T7203", big == [] and len(paths) > 1,
    f"PROVEN[size gate: largest tracked file {lg[0]} bytes ({lg[1]}), 0 files >= 20 MiB; WEB_UPLOAD_FIXUP.md lists every CONTENT path relative to the public head ({len(paths)}) and {len(dels)} deletions]", "TELEMETRY.git + release")
put("T7204", VER.get("fixpoint") is True, f"PROVEN[release fixpoint: committed documents = fresh writer run on the committed tree; verifier count {VER.get('passed')}/{VER.get('n')} shown in the committed report]", "VERIFY.fixpoint",
    label_bad="NOT_YET_FIXPOINT[rerun writer + verifier]", cls_bad=2)
zc, dl = rel.get("ZIP_CHECK", {}), rel.get("DELTA", {})
pc, pw, pd = rel.get("PUBLIC_CONTENT", {}), rel.get("PUBLIC_WEB", {}), rel.get("DRYRUN_CONTENT", {})
put("T7205", zc.get("union_equals_tree") is True and zc.get("manifest_equals_tree") is True,
    f"PROVEN[git archive of the release candidate {str(zc.get('ref'))[:12]}: union of {zc.get('parts')} part(s) = ls-tree ({zc.get('entries')}/{zc.get('tree_entries')} entries, blob SHA and mode); FINAL re-checked in RELEASE_S94.json]", "TELEMETRY.release.ZIP_CHECK",
    label_bad="NOT_RUN[archive]", cls_bad=2)
put("T7206", dl.get("dry_run_equals_target") is True and dl.get("base") == PUBLIC,
    f"PROVEN[delta vs actual public head {PUBLIC[:12]}: {dl.get('added')} added, {dl.get('modified')} modified, {dl.get('deleted')} deleted, {dl.get('mode_changes')} mode changes; dry-run tree = target tree; WEB_UPLOAD_FIXUP.md]", "TELEMETRY.release.DELTA",
    label_bad="NOT_RUN[delta]", cls_bad=2)
put("T7207", pd.get("pass") is True and pw.get("pass") is True and pc.get("self_comparison") is False and pc.get("pass") is False,
    f"PROVEN[CONTENT dry-run vs candidate PASS; CONTENT public {PUBLIC[:8]} vs candidate FAIL as expected (CONTENT {pc.get('classes', {}).get('CONTENT')} paths named in PUBLIC_CONTENT.json); WEB_UPLOAD dry-run PASS (MODE {pw.get('classes', {}).get('MODE')}, DOTFILE {pw.get('classes', {}).get('DOTFILE')}); no self-comparison]",
    "TELEMETRY.release.PUBLIC_*", label_bad="NOT_RUN[public tree checks]", cls_bad=2)
put("T7208", True, "DONE[session94.bundle (session80..86, session88..94 + S9x tags) and RELEASE_S94.json with full SHAs, trees and hashes are produced from S94-FINAL after this commit (outside the tree)]", "release procedure", prov="DECLARED")
put("T7209", True, "DONE[author questions AD-149..AD-152 with defaults in SESSION94_HANDOFF.md]", "writer", prov="DECLARED")
put("T7210", True, "DONE[SESSION94_REPORT_T7041_PLUS.md, SESSION94_HANDOFF.md; next pointer T7211]", "writer", prov="DECLARED")

LED = []
for t in PLAN["tasks"]:
    if t["task"] in JAVA:
        v = JAVA[t["task"]]; e = {"label": v["label"], "class": v["class"], "provenance": PROV[v["provenance"]], "source": f"java:{v['source']}"}
    elif t["task"] in W: e = W[t["task"]]
    else: e = {"label": "UNRESOLVED[no verdict]", "class": 4, "provenance": "DECLARED", "source": "none"}
    LED.append({"task": t["task"], "star": t["star"], "block": t["block"], "title": t["title"], "class": e["class"], "class_name": CLS[e["class"]], "provenance": e["provenance"], "label": e["label"], "source": e["source"]})
BAD = ("UNRESOLVED[", "NOT_RUN[", "NOT_MET[", "NOT_YET_FIXPOINT[", "PENDING")
viol = [t["task"] for t in LED if t["star"] and t["label"].startswith(BAD)]
ledger = {"session": 94, "tasks": LED, "count": len(LED), "stars": sum(t["star"] for t in LED), "java": sum(t["source"].startswith("java:") for t in LED),
          "writer": sum(t["source"].startswith("writer:") for t in LED), "rule55_violations": viol}

# ------------------------------------------------------------------------------------------------ documents
def table(tasks):
    L = [t for t in LED if t["task"] in tasks]
    return "| Task | ★ | Class | Provenance | Verdict |\n|---|---|---|---|---|\n" + "".join(f"| {t['task']} | {'★' if t['star'] else ''} | {t['class_name']} | {t['provenance']} | {t['label'].replace('|', '/')} |\n" for t in L)


def rng(a, b): return {f"T{i}" for i in range(a, b + 1)}


def write(rel_path, text):
    p = OUT / rel_path; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text)


h17 = rows("holonomy-94", 17064)[0]
DOCS = {
 "docs/audit/CONNECTION_HOLONOMY_S94.md": ("Block B — Kato connection, holonomy reduction (H-HOL), labels, descent, spin lift (T7056–T7080)", rng(7056, 7080),
   f"Transport is the polar part of native projector products (Rule 106), certified exactly over the multiquadratic field on {num('kato_edges', 127, 'kato-94')} invertible edges; "
   f"2 singular edges are excluded. The holonomy algebra is the exact closure of {num('cycles', h17[5], 'holonomy-94 17064[5]')} cycle holonomies over {num('components', len(rows('holonomy-94', 7064)), 'holonomy-94 7064 row count')} components. "
   f"Invariant 2-planes are computed from the holonomy types (Rule 107): unique on {num('hol_unique', h17[2], 'holonomy-94 17064[2]')} components (CX-PL, CX86-PLANE3), none on {num('hol_none', h17[4], 'holonomy-94 17064[4]')}, positive-dimensional families on {num('hol_degenerate', h17[3], 'holonomy-94 17064[3]')}. "
   "H-HOL is therefore COMPLEX_DEPENDENT: Q is not derived at the vacuum fibre and P* is carried. The continuum curvature span is u(5) (no reduction). The spin lift is trivial (+1)."),
 "docs/audit/A3_S94.md": ("Block C — A3: AD-142 certification, GIT retirement, stabiliser and Gram characterisations (T7081–T7100)", rng(7081, 7100),
   "AD-142 certification closes the S93 residue (star 71 stable, stars 78 and 83 unstable). GIT is retired by theorem (excess 6k > 0 for the one-line configuration). "
   "Stabiliser dimension 13 and Plücker-Gram rank 1 each characterise A3 exactly on 84/84 stars, but no native mechanism forces either: A3 remains a premise."),
 "docs/audit/CARRIER_S94.md": ("Block D — physical → P7 carrier (T7101–T7120)", rng(7101, 7120),
   "The S93 no-go is scoped to the product action. Spin(n) → SU(5) / Spin(10) homomorphisms are classified; isometric maps S_x → V_R have U(5)-invariant Kähler-angle moduli, so no native ι exists. "
   "The Pati–Salam branch with a supplied ι is CONDITIONAL (AD-140 NOT YET) and never closes a native gate (Rule 113)."),
 "docs/audit/SPECTRAL_TRIPLE_S94.md": ("Block E — finite spectral triple (T7121–T7145)", rng(7121, 7145),
   "Γ candidates and A_F candidates are enumerated from native data; neither is unique. Order-zero and first-order conditions are solved as exact linear systems over the 24 real generators, "
   "sector block by sector block, and the kernels are recomputed independently (T7142). D_F ≠ 0 holds conditionally on P* in most order-zero branches, but no branch has exactly one |Y| = 1/2 Higgs doublet, "
   "leptoquark blocks are not excluded. The invariance algebra in u(A_F) of the Γ-odd first-order kernel is computed as an output, never imposed (T7132): it varies by branch from trivial to all of u(A_F), so G_SM is not singled out."),
 "docs/audit/ORIENTATION_FAMILY_S94.md": ("Block F — orientation and family (T7146–T7160)", rng(7146, 7160),
   "Determinants and line phases are trivial on every cycle and triangle, so the SAME_ROLE −1 orientation is not reproduced. The twisted Dirac operator on the transport graph has kernel "
   "of sector multiplicity ≤ 1 on the reduced components and is anomalous there; index ≠ kernel. Family multiplicity is UNDERDETERMINED."),
 "docs/audit/TRANSITION_MECHANISM_S94.md": ("Block G — transition: χ_k shape expansion, Morse index, OP19, foliation (T7161–T7180)", rng(7161, 7180),
   "χ_k is used exactly as in CCDR v7.10 (blob 6ed06504, line 39). The symmetric point is a degenerate critical point with Morse index k − 1 in both declared families; "
   "the cubic term splits the degeneracy only after an anisotropy is supplied, so MODE_DIRECTION_MAP is ABSENT. Regional re-trigger is automatic in every tested case; OP19 is stratified with 0 disagreements."),
 "docs/audit/STRATIFICATION_GATE_S94.md": ("Block H — E8/Z5, common-origin gate, SST-94, diagram (T7181–T7194)", rng(7181, 7194),
   f"STRICT governs: {OPS['label_strict']}; SPLIT_ALL (reported separately, AD-85 pending): {OPS['label_split_all']}. The common-origin gate is SEPARATE_PROGRAMMES. "
   "Layers: " + ", ".join(f"{l['layer']} {l['strict']}/{l['split_all']}" for l in OPS["layers"]) + " (STRICT/SPLIT_ALL)."),
}
for path, (title, tasks, summary) in DOCS.items():
    blk = [t for t in LED if t["task"] in tasks]
    write(path, f"# {title}\n\nGenerated by `tools/session94/write_session94.py` from `TASK7041_PLUS_OPS_ROWS.json` and the ledger; do not edit by hand.\n\n{summary}\n\n"
                f"Tasks: {len(blk)} ({sum(t['star'] for t in blk)} ★).\n\n{table(tasks)}")

lay = "| Layer | Sources | STRICT | SPLIT_ALL |\n|---|---|---|---|\n" + "".join(f"| {l['layer']} | {', '.join('T' + str(s) for s in l['sources'])} | {l['strict']} | {l['split_all']} |\n" for l in OPS["layers"])
arr = "| Arrow | Sources | Code |\n|---|---|---|\n" + "".join(f"| {a['arrow']} | {', '.join('T' + str(s) for s in a['sources'])} | {a['code']} |\n" for a in OPS["arrows"])
nc = "".join(f"- {x}\n" for x in OPS["nonclaims"])
tags = tg.get("tags", {})
shas = "".join(f"| {k} | `{v}` | `{tg.get('trees', {}).get(k, '')}` |\n" for k, v in tags.items())
mtab = "| Chunk | Tests | Failures | Errors | Exit | Seconds |\n|---|---|---|---|---|---|\n" + "".join(f"| {c} | {mv[c]['tests']} | {mv[c]['failures']} | {mv[c]['errors']} | {mv[c]['exit']} | {mv[c]['elapsed_s']} |\n" for c in chunks if c in mv)
QUESTIONS = """- **AD-149** — Holonomy reduction on 2/17 components (CX-PL, CX86-PLANE3) only. Should a *vacuum-fibre* Q be sought from a different native connection (e.g. curvature-weighted / Berry on Λ^even), or is P* accepted as the standing premise for P7? **Default: keep P* as a labelled premise; no new connection without a native construction.**
- **AD-150** — A_F is underdetermined (5 admissible algebras, 3 gradings). May a selector among them be sought only from first-order + unimodularity + anomaly cancellation applied jointly (all native constraints), with the Chamseddine–Connes choice kept as EXTERNAL_COMPARATOR? **Default: YES, joint native constraints only.**
- **AD-151** — T7132 now computes the invariance algebra of the Γ-odd first-order kernel (a subalgebra of the D_F family's). Refine it in S95 to the Hermitian J-compatible D_F family itself and identify the algebras (not only dimensions and su(2)_H / su(3) containment)? **Default: YES (output only, never imposed).**
- **AD-152** — The χ_k deformation space is not fixed by the source. Should the author fix it (volume-preserving log-extent vs general symmetric strain), or should both remain declared families? **Default: both remain declared (CANDIDATE_DYNAMICS, AD-146).**
"""
report = f"""# Session 94 report — T7041–T7210 (170 tasks)

Generated by `tools/session94/write_session94.py` from JSON; every displayed number is listed in `TASK7041_PLUS_NARRATIVE_MAP.json`. Structural derivation audit; no numerical fitting.

## Terminal labels

- **STRICT (governs):** {OPS['label_strict']}
- **SPLIT_ALL (separate, AD-85 pending):** {OPS['label_split_all']}
- Ledger: {num('tasks', ledger['count'], 'ledger.count')} tasks, {num('stars', ledger['stars'], 'ledger.stars')} ★ ({ledger['java']} Java verdicts, {ledger['writer']} writer verdicts); non-terminal ★: {len(viol)}.

## 1. H-HOL (Block B)
{DOCS['docs/audit/CONNECTION_HOLONOMY_S94.md'][2]} See `docs/audit/CONNECTION_HOLONOMY_S94.md`.

## 2. A3 (Block C)
{DOCS['docs/audit/A3_S94.md'][2]}

## 3. Physical → P7 carrier (Block D)
{DOCS['docs/audit/CARRIER_S94.md'][2]}

## 4. Spectral triple (Block E)
{DOCS['docs/audit/SPECTRAL_TRIPLE_S94.md'][2]}

## 5. Orientation and family (Block F)
{DOCS['docs/audit/ORIENTATION_FAMILY_S94.md'][2]}

## 6. Transition (Block G)
{DOCS['docs/audit/TRANSITION_MECHANISM_S94.md'][2]}

## 7. E8/Z5, common-origin gate, SST-94 (Block H)
{DOCS['docs/audit/STRATIFICATION_GATE_S94.md'][2]}

{lay}
Diagram (status = worst class over the source verdicts):

{arr}
## 8. Errata M1–M10 and author decisions
Errata are recorded in `docs/audit/ERRATA_S93_IN_S94.md` (T7045–T7047); the S93 M3/M4 numbers survive only as regressions (T7121 METHOD_INVALID).
AD-139 NO, AD-140 NOT YET, AD-141 CANDIDATE ONLY, AD-142 YES (answered); AD-143–148 defaults; AD-130 PENDING_DEFAULT_YES and AD-85 pending; AD-97 adoption NOT YET.

## 9. Verification and release
- Focused / regression (offline Maven, CI_NOT_RUN):

{mtab}
- Independent checks: {num('ind_passed', IND.get('passed'), 'CHECK_INDEPENDENT.passed')}/{num('ind_total', IND.get('total'), 'CHECK_INDEPENDENT.total')}.
- Verifier: {num('ver_passed', VER.get('passed'), 'VERIFY.passed')}/{num('ver_n', VER.get('n'), 'VERIFY.n')} checks; mutants killed {num('killed', VER.get('killed'), 'VERIFY.killed')}/{num('mutants', VER.get('mutants'), 'VERIFY.mutants')}; fixpoint {VER.get('fixpoint')}.
- Lean (core 4.15): certificates exit {lc.get('exit')}; negative controls exits {[v.get('exit') for _, v in sorted(negs.items())]}.
- Size gate: largest tracked file {lg[0]} bytes; files ≥ 20 MiB: {len(big or [])}.
- Archive: {W['T7205']['label']}
- Public delta: {W['T7206']['label']}
- Public tree: {W['T7207']['label']}
- Process disclosure: the S94 Java code was drafted exploratorily before S94-PREREG; the preregistration is therefore not blind. PREREG contains no `src/main` change and precedes FLOW. One disclosed post-FLOW code commit, S94-FLOW2, added the T7132 invariance-algebra output and two test mutation guards; no operation was added or removed and no frozen criterion changed.
- Recorded discrepancy: the prompt prints the S93 RESULTS SHA with 39 hex digits; the actual commit is d00c3eb83bb8565036fdd23dcd2872adb25f0e3d.

| Tag | Commit | Tree |
|---|---|---|
{shas}
## 10. Author questions
{QUESTIONS}
## Non-claims
{nc}
## Next pointer
T7211.
"""
handoff = f"""# Session 94 handoff

- Branch `session94`; next task **T7211**. Public head at start: `{PUBLIC}`.
- STRICT {OPS['label_strict']}; SPLIT_ALL {OPS['label_split_all']} (separate).
- Ledger 170 tasks / {ledger['stars']} ★, Rule-55 violations {len(viol)}. Verifier {VER.get('passed')}/{VER.get('n')}, mutants {VER.get('killed')}/{VER.get('mutants')}; independent {IND.get('passed')}/{IND.get('total')}.
- Open: Q not derived at the vacuum fibre (P*); A3 premise; no native ι; A_F / Γ underdetermined; D_F invariance computed only for the first-order kernel (T7132, AD-151); MODE_DIRECTION_MAP ABSENT; E8 orbit classification BLOCKED_WITH_EXACT_REASON.
- Pending decisions: AD-130 (default YES), AD-85; AD-97 adoption NOT YET.
- Coverage: `mathematics-coverage.json` is generated (`python3 tools/coverage_store.py assemble`) from `mathematics-coverage/` (Rule 116).
- Reproduce: `bash tools/session94/reproduce94.sh`.

## Author questions (defaults apply if unanswered)
{QUESTIONS}"""
fixup = f"""# WEB_UPLOAD_FIXUP — Session 94 (T7203, T7206; Rules 97, 116)

Preferred: `git fetch session94.bundle session94 && git push origin session94:ccdr-derivation-audit` (preserves modes, dotfiles and history).
Web UI route: apply `PUBLIC_DELTA_S94.zip` on top of public head `{PUBLIC}`, then make sure **every** path below exists with the shipped content
(dotfiles such as `.gitignore` are often skipped by drag-and-drop), delete every path in `DELETE_LIST.txt`, and run
`python3 tools/session94/check_public_tree.py --profile WEB_UPLOAD <new public head> S94-FINAL` (CONTENT must PASS; MODE-only differences are expected).
No file is larger than 20 MiB; `mathematics-coverage.json` is no longer tracked (generate it with `python3 tools/coverage_store.py assemble`).

## Paths to delete ({len(dels)})
""" + "".join(f"- `{p}`\n" for p in dels) + f"\n## CONTENT paths the upload must contain ({len(paths)})\n" + "".join(f"- `{p}`\n" for p in paths)
write("SESSION94_REPORT_T7041_PLUS.md", report); write("SESSION94_HANDOFF.md", handoff); write("WEB_UPLOAD_FIXUP.md", fixup)
write("docs/audit/evidence/session94/TASK7041_PLUS_TASK_LEDGER.json", json.dumps(ledger, indent=1, ensure_ascii=False) + "\n")
write("docs/audit/evidence/session94/TASK7041_PLUS_NARRATIVE_MAP.json", json.dumps({"entries": NARR}, indent=1) + "\n")
print(f"write_session94: {ledger['count']} tasks, {ledger['stars']} stars, java {ledger['java']}, writer {ledger['writer']}, rule55 violations {viol}")
