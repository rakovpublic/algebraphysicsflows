"""Session 62: prepend the Session 62 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md, README.md, the six docs/derivations/*/PATH_STATUS.md files,
and update both SM_DERIVATION_STATUS.json files."""
import json, os, re
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
V = json.load(open(os.path.join(ROOT, "docs/audit/TASK1551_PLUS_VERIFICATION_SUMMARY.json")))
t = V["maven_targeted"].get("classes", {})
def tc(name):
    c = t.get("mathematics.topology." + name, {}); return "%s run / %s fail / %s err" % (c.get("tests", "?"), c.get("failures", "?"), c.get("errors", "?"))
HEAD = ("**SM NOT_DERIVED; 0/36; P1 OPEN (82-node acyclic graph). Root class: no root both realises L and preserves U(1)_em, for every c (scoped NO_GO); J realises L = Q(sqrt 3) "
        "centrally (commutes with g, D0, Gamma, Q_em; not in g). One loop drives the root modulus to tau = 1 (CONDITIONAL). Colour admits a rational complex structure, colour + weak does not. "
        "Majorana criterion = gauge-covariant real Majorana block, reduced to axiom A_M; native B-L order parameter sigma (singlet, charge 2). KO6 selected by the chiral Pfaffian form. "
        "Spectral Higgs: one quadratic invariant; degenerate masses at every minimum (NO_GO). Native trace form: g3 = g2, sin^2 theta_W = 3/8, y_H^2 = 1/4, N_g cancels (CONDITIONAL on the ray); "
        "one-loop B-test with n_H <= 4 FALSIFIED against external data compared after the prediction. Global group (SU(3) x SU(2) x U(1))/Z6 from the native kernel; anomaly traces vanish, "
        "4 doublets. Family-universal flux breaks colour or weak (NO_GO). Flux vacuum needs one-parameter tuning in every dimension; alpha: infinite admissible conic, 3/4 minimal height, "
        "bare coupling. Complex indefinite CFS on S^2: octahedron is a certified minimiser (LP), unitarily non-unique, so P3/P6 selection NO_GO (scoped). Finite-window reduction for "
        "P2/P4/P5 proven at the order level.** Catalogue 4007 ops / 143 builders.")
VER = ("**Verification:** one Maven compile (exit 0); one targeted invocation `Session62CriticalDerivationTest`: %s; "
       "Python `tools/session62/verify_session62.py` PASS; `sync_native_catalog --check` 0, `coverage.py --check` 0; `git diff --check` 0. Full suites NOT_RUN_RESOURCE_LIMIT. "
       "CI_NOT_RUN — Co-Scientist cannot launch CI in this session.") % (tc("Session62CriticalDerivationTest"),)
NEXT = ("**Next T1601:** derive or refute axiom A_M from P1 data; two-loop / scalar contributions to the root modulus; threshold-free alternatives to the falsified B-test "
        "(native intermediate scale); map of the window-type catalogue to the Two-Tier targets (P4/P5); non-invariant boundary datum for P3/P6. Report: `SESSION62_REPORT_T1551_PLUS.md`.")
TITLE = "Session62 CURRENT — T1551–T1600 on 52979b8, 2026-12-15 (central L, Majorana axiom, gauge normalisation, global group, CFS minimiser, windows)"


def prepend(path):
    s = open(path).read(); block = "## %s\n\n%s\n\n%s\n\n%s\n\n" % (TITLE, HEAD, VER, NEXT)
    m = re.search(r"^## Session61 CURRENT.*$", s, re.M)
    if m: s = s.replace(m.group(0), block + m.group(0).replace("CURRENT", "(historical)"), 1)
    else: s = block + s
    open(path, "w").write(s)


prepend(os.path.join(ROOT, "CCDR_MASTER_CHECKPOINT.md")); prepend(os.path.join(ROOT, "SM_DERIVATION_PROGRESS.md"))
r = open(os.path.join(ROOT, "README.md")).read()
line = "> **Current session 62 (T1551–T1600) — input `52979b8dc70f4d72fdfeec4b0a5fc761a9f9bcf0` (2026-12-15):** " + HEAD + " Report: `SESSION62_REPORT_T1551_PLUS.md`.\n\n"
i = r.find("> **Current session 61")
r = (r[:i] + line + r[i:].replace("> **Current session 61", "> **Session 61 (historical)", 1)) if i >= 0 else line + r
open(os.path.join(ROOT, "README.md"), "w").write(r)

PATHS = {
 "CDT_DAO": "P1 OPEN. J realises L centrally; root class NO_GO for every c (scoped); tau -> 1 at one loop (CONDITIONAL); Majorana criterion reduced to axiom A_M; KO6 by the Pfaffian form; native gauge normalisation g3 = g2, sin^2 = 3/8 (CONDITIONAL on the ray); one-loop B-test FALSIFIED for n_H <= 4; global group (SU(3) x SU(2) x U(1))/Z6; Higgs masses degenerate at every spectral minimum (NO_GO); family flux NO_GO; alpha conic infinite (3/4 minimal height). Operations *-62.",
 "CST_DAO": "P2: finite-window reduction proven at the order level: restriction to convex windows is a surjective algebra map, F_2 = N^2, finitely many window types for each size bound (window-reduction-62). Target stage OPEN.",
 "CFS_DAO": "P3: complex indefinite CFS on S^2 (f = 2): LP certificate S >= 8/3 at tau^2 = 2, attained by the octahedron; the action is unitarily invariant, so minimisers are not unique and cannot select the P3 orbit point (NO_GO, scoped). Operation cfs-sphere-minimizer-62.",
 "CDT_TWOTIER": "P4: window reduction as P2 on CDT [2,2,2], [3,3,3] (window-reduction-62); map of window types to the Two-Tier target OPEN.",
 "CST_TWOTIER": "P5: window reduction as P2 on causal diamonds r = 1..3 (k = 2: 3 types; k = 4: 19 types); Two-Tier target stage OPEN.",
 "CFS_TWOTIER": "P6 BLOCKED: rotated octahedra are also minimisers (cfs-sphere-minimizer-62 row 2); missing datum: a non-invariant boundary state for the fold intertwiner.",
}
for k, txt in PATHS.items():
    p = os.path.join(ROOT, "docs/derivations", k, "PATH_STATUS.md"); s = open(p).read(); lines = s.split("\n")
    block = "## Session62 — 2026-12-15, input 52979b8 (T1551–T1600)\n\n" + txt + " No result is transferred from another path. Physical SM NOT_DERIVED. Evidence: ../../audit/TASK1551_PLUS_MATHEMATICAL_RESULTS.md.\n"
    s = lines[0] + "\n\n" + block + "\n" + "\n".join(lines[1:]).lstrip("\n")
    open(p, "w").write(s)

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json"); d = json.load(open(p))
d.update(current_phase="SESSION62_T1551_PLUS_ON_52979B8", current_path="P1 CDT-DA/O + six-path closure", current_task_id="T1551-T1600",
         current_task_status="SM NOT_DERIVED; P1 OPEN (82-node acyclic graph; central L via J; gauge normalisation CONDITIONAL; one-loop B-test FALSIFIED for n_H <= 4; global group Z6 quotient); P3/P6 CFS selection NO_GO (scoped); P2/P4/P5 window reduction order-level; 0/36.",
         last_completed_action_id="Session62 T1551-T1600; no physical promotion",
         last_source_change="+14 operations (3993 -> 4007): CCDRFinitePath *-62; Session62Derivation",
         last_successful_test="Maven compile exit 0; targeted S62 %s" % (tc("Session62CriticalDerivationTest"),),
         next_task_id="T1601", current_input_head="52979b8dc70f4d72fdfeec4b0a5fc761a9f9bcf0", authoritative_checkpoint="SESSION62_REPORT_T1551_PLUS.md")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json"); g = json.load(open(p))
g.update(last_updated="2026-12-15", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION62_REPORT_T1551_PLUS.md",
         current_increment="Session62 T1551-T1600: central L, Majorana axiom A_M, KO6, Higgs degeneracy, native gauge normalisation and B-test, global group, CFS sphere minimiser, finite windows; SM NOT_DERIVED")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
print("status updated")
