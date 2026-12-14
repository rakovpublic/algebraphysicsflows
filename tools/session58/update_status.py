"""Session 58: prepend the Session 58 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md and README.md and reconcile both
SM_DERIVATION_STATUS.json files, using the verification summary for the test numbers."""
import json, os, re
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
V = json.load(open(os.path.join(ROOT, "docs/audit/TASK1391_PLUS_VERIFICATION_SUMMARY.json")))
f = V["maven_final_clean_verify"]; py = V.get("python_repo_suite") or {}; sc = V.get("domain_scan") or {}
INPUT = "45fef8c"
HEAD = ("**SM NOT_DERIVED; 0/36; P1 OPEN (45-node graph, cut 6, 29 non-derived ancestors of the 4D action; bridge node 2 NO_GO -> CONDITIONAL over the adjoined "
        "L_sigma = Q(sqrt(-gamma_sigma)) with a supplied colour identification psi); P2-P6 OPEN, unchanged.** "
        "T1404: rank-jump cause M = h^-1 D0^T h D0, (M-1)(M-rho)(M-1/rho) = 0, rho = gamma_s/gamma_t (= 9/4 on 2|3), k = span of h-skew candidates (216 carriers, Java + independent Python). "
        "F58-1: the Session57 S-pair NO_GO is scoped to equal types (on mixed carriers M separates the right-neutral rays, but k is abelian and dim F_sa = 1: no SM selection). "
        "T1410: 1183 anomaly components from characters = operator tensor. T1418: non-abelian antifield jet BV on g_A (dim 13): H^{1,2}_0 = 5, CE Betti = Kunneth. "
        "T1419: no native order-3 datum (Klein 4-group). Catalogue 3956 ops / 143 builders (new NumberFieldMatrix(K)).")
VER = ("**Verification:** Maven final `clean verify`: %s tests / %s suites, failures %s, errors %s, skipped %s, BUILD %s (exit %s). Baseline clean verify of %s was killed by an "
       "OOM sandbox restart after 191 suites with 0 failures (recorded as partial). Python suite: %s. Domain scan: %s.") % (
    f.get("tests"), f.get("suites"), f.get("failures"), f.get("errors"), f.get("skipped"), f.get("build"), f.get("exit_code"), INPUT,
    py.get("summary", "see verification summary"), sc.get("summary", "see verification summary"))
NEXT = "**Next T1421:** a native S-odd datum on equal-type carriers or a derivation of psi; B-L breaking; order-3 datum. Report: `SESSION58_REPORT_T1391_PLUS.md`."


def prepend(path, marker_regex, title):
    t = open(path).read()
    block = "## %s\n\n%s\n\n%s\n\n%s\n\n" % (title, HEAD, VER, NEXT)
    m = re.search(marker_regex, t, re.M)
    if m:
        old = m.group(0); t = t.replace(old, block + old.replace("CURRENT", "(historical)"), 1)
    else:
        t = block + t
    open(path, "w").write(t)


prepend(os.path.join(ROOT, "CCDR_MASTER_CHECKPOINT.md"), r"^## Session57 CURRENT.*$", "Session58 CURRENT — T1391–T1420 on 45fef8c, 2026-12-14 (exact capabilities + P1 integration)")
prepend(os.path.join(ROOT, "SM_DERIVATION_PROGRESS.md"), r"^## Session57 CURRENT.*$", "Session58 CURRENT — T1391–T1420 on 45fef8c, 2026-12-14 (exact capabilities + P1 integration)")
r = open(os.path.join(ROOT, "README.md")).read()
line = "> **Current session 58 (T1391–T1420) — input `45fef8cadcbee7d199d1646d0b445011f0732f0d` (2026-12-14, P1 only):** " + HEAD + " Report: `SESSION58_REPORT_T1391_PLUS.md`.\n\n"
i = r.find("> **Current session 57")
r = (r[:i] + line + r[i:].replace("> **Current session 57", "> **Session 57 (historical)", 1)) if i >= 0 else line + r
open(os.path.join(ROOT, "README.md"), "w").write(r)

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json"); d = json.load(open(p))
d.update(current_phase="SESSION58_T1391_PLUS_ON_45FEF8C", current_path="P1 CDT-DA/O", current_task_id="T1391-T1420",
         current_task_status="SM NOT_DERIVED; P1 OPEN (45-node graph, cut 6, 29 non-derived ancestors); P2-P6 OPEN; 0/36. Theme: exact scalar extensions, graded spectral checks over number fields, representation/invariant theory, CE and antifield jet BV, equivariant index, P1 integration.",
         last_completed_action_id="Session58 T1391-T1420; no physical promotion",
         last_source_change="+97 operations (3859 -> 3956), +1 builder NumberFieldMatrixAlgebra (142 -> 143); Session58P1Integration and five Session58 helper registrations",
         last_successful_test="Maven final clean verify: %s tests / %s suites, %s failures, %s errors (BUILD %s, exit %s)" % (f.get("tests"), f.get("suites"), f.get("failures"), f.get("errors"), f.get("build"), f.get("exit_code")),
         next_task_id="T1421", current_input_head="45fef8cadcbee7d199d1646d0b445011f0732f0d",
         authoritative_checkpoint="SESSION58_REPORT_T1391_PLUS.md",
         reconciliation_note_session58="Sessions 55-57 did not update this file (it still read T1301); fields reconciled to Session 58. Historical sections kept unchanged.")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json"); g = json.load(open(p))
g.update(last_updated="2026-12-14", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION58_REPORT_T1391_PLUS.md",
         current_increment="Session58 T1391-T1420: exact capabilities and P1 integration; SM NOT_DERIVED, P1 OPEN, P2-P6 OPEN",
         reconciliation_note_session58="last_verified_code_head is set by the Session 58 commit message (the commit cannot contain its own hash); earlier value kept in history.")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
print("status updated")
