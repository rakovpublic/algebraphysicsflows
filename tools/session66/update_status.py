"""Session 66: prepend the Session 66 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md, README.md and the six PATH_STATUS files,
and update both SM_DERIVATION_STATUS.json files. Idempotent guard: does nothing if the Session66 block is already present."""
import json, os, re
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
V = json.load(open(os.path.join(ROOT, "docs/audit/TASK1821_PLUS_VERIFICATION_SUMMARY.json")))
c = V["maven_targeted"]["classes"].get("mathematics.topology.Session66CriticalDerivationTest", {})
TC = "%s run / %s fail / %s err (%s s)" % (c.get("tests", "?"), c.get("failures", "?"), c.get("errors", "?"), c.get("seconds", "?"))
HEAD = ("**SM NOT_DERIVED; 0/36; P1 OPEN (35-node Session 66 graph: 9 derived / 3 conditional / 2 numerical / 14 obstruction / 7 blocked). "
        "Manuscripts fix the FORM Z = sum_T exp(-S_Regge) but not labelled vs unlabelled sum_T (M0 vs M1), couplings, Wick or scale. "
        "Action NON-UNIQUE on 560 configs (count rank 4, hinge rank 22-23, 5002 equal-count witness pairs); exact Schlaefli Jacobian 0.098 (G, Lambda, alpha identifiable, not fixed). "
        "Exact LDL inertia: reflection positivity selects M1 (positive definite m = 1..3) among M0/M1/G1/G4 on the stacked sector; extended groupoid transfer indefinite. "
        "Layer orbits exact (empty flip orders = 2 intrinsic orbits); minimal-N32 representative rule FALSIFIED as canonical. Non-stacked configs: PL S^3 x S^1-homology certificates. "
        "S^3 does not force positive curvature (C(4,15) R < 0). No CDT-class refinement (Chebyshev); (4,1) not well-centred. Kaehler-Dirac: index 0, 4 tastes. "
        "Radion minima all AdS. Doubling gives species projectors exchanged by J (no J-invariant projector). Lens/monopole: zero modes 0 or |g| (input). "
        "P2 BD numerics; P3 rank-one CFS exact bounds; Two-Tier selector unique up to automorphism; derived carriers vector-like.** Catalogue 4062 ops / 143 builders.")
VER = ("**Verification:** Maven compile run 1 exit 0; targeted `Session66CriticalDerivationTest` run 2: %s (run 1: 17/18, test-expectation error); Python `tools/session66/verify_session66.py` %s (%s; 3 runs, run 1 crashed on verifier bugs and exposed a Java eta flag error, fixed); "
       "`sync_native_catalog --check` 0, `coverage.py --check` 0; `git diff --check` 0. Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.") % (
    TC, V["python"]["result"], V["python"]["checks"])
NEXT = ("**Next T2121:** build the M1 (groupoid-cardinality / labelled) extended non-stacked transfer and test whether reflection positivity still selects M1 with flips; "
        "then B8 (no native finite Dirac operator D_F). Report: `SESSION66_REPORT_T1821_PLUS.md`.")
TITLE = "Session66 CURRENT — T1821–T2120 on 1935038, 2026-12-15 (action non-uniqueness, M1 positivity, metric/Dirac, real structure, six-path)"
MARK = "Session66 CURRENT"


def prepend(path):
    s = open(path).read()
    if MARK in s:
        return
    block = "## %s\n\n%s\n\n%s\n\n%s\n\n" % (TITLE, HEAD, VER, NEXT)
    m = re.search(r"^## Session65 CURRENT.*$", s, re.M)
    s = s.replace(m.group(0), block + m.group(0).replace("CURRENT", "(historical)"), 1) if m else block + s
    open(path, "w").write(s)


def path_status(rel, text):
    p = os.path.join(ROOT, rel)
    if not os.path.exists(p):
        print("missing", rel); return
    s = open(p).read()
    if "## Session66" in s:
        return
    lines = s.split("\n")
    s = lines[0] + "\n\n" + "## Session66 — 2026-12-15, input 1935038 (T1821–T2120)\n\n" + text + "\n\n" + "\n".join(lines[1:]).lstrip("\n")
    open(p, "w").write(s)


prepend(os.path.join(ROOT, "CCDR_MASTER_CHECKPOINT.md")); prepend(os.path.join(ROOT, "SM_DERIVATION_PROGRESS.md"))
r = open(os.path.join(ROOT, "README.md")).read()
if "Current session 66" not in r:
    line = "> **Current session 66 (T1821–T2120) — input `1935038b13f459fc62aa45af92ada5d2cd19c677` (2026-12-15):** " + HEAD + " Report: `SESSION66_REPORT_T1821_PLUS.md`.\n\n"
    i = r.find("> **Current session 65")
    r = (r[:i] + line + r[i:].replace("> **Current session 65", "> **Session 65 (historical)", 1)) if i >= 0 else line + r
    open(os.path.join(ROOT, "README.md"), "w").write(r)

EVR = " Evidence: ../../audit/TASK1821_PLUS_MATHEMATICAL_RESULTS.md."
path_status("docs/derivations/CDT_DAO/PATH_STATUS.md",
            "P1 OPEN. Action NON-UNIQUE on the combined 560-configuration ensemble (count rank 4, hinge rank 23, 5002 witness pairs); exact Schlaefli Jacobian; "
            "reflection positivity selects M1 on the stacked sector (exact LDL inertia), extended groupoid transfer indefinite; layer orbits exact, minimal-N32 representative rule falsified as canonical; "
            "PL certificates for all T = 3, 4 non-stacked configurations; no CDT-class refinement; Kaehler-Dirac index 0 with 4 tastes; radion minima AdS only; "
            "doubled real structure exchanges the species projectors. Operations *-66. Nothing transferred from another path. SM NOT_DERIVED." + EVR)
NT = "Session 66 P1 results are NOT transferred to this path. "
path_status("docs/derivations/CST_DAO/PATH_STATUS.md", "P2 PARTIAL (ledger status 2). " + NT + "New: cst-sprinkling-66 (2D Benincasa-Dowker action, Myrheim-Meyer dimension, orientation counts on conformally curved diamonds; NUMERICAL, boundary-dominated at N = 200). CST fibre, Dirac operator, measure and dynamics BLOCKED (no construction)." + EVR)
path_status("docs/derivations/CFS_DAO/PATH_STATUS.md", "P3 BLOCKED (ledger status 4). " + NT + "New: cfs-rank-one-66 exact lower bound S >= S_lb(N) for uniform rank-one measures (attained for N <= 4; exact brackets for N = 5, 6). CFS-DA/O coupling BLOCKED: spin dimension 1 cannot carry an octonionic action. Session 48 bracket [0.9607581, 1.0346028] unchanged." + EVR)
TT = "Algebraic Two-Tier data (two-tier-operator-algebra-66, shared, path-independent): Der(O) = 14, colour stabiliser 8, non-derivation u(4) = 16, envelope End(R^8), left commutant of C(x)H(x)O = 8, rank-one selector unique up to automorphism and exchanged by the declared Z2; carrier vector-like (anomaly-free automatically). "
path_status("docs/derivations/CDT_TWOTIER/PATH_STATUS.md", "P4 BLOCKED (ledger status 4). " + NT + TT + "No CDT-to-Two-Tier map." + EVR)
path_status("docs/derivations/CST_TWOTIER/PATH_STATUS.md", "P5 PARTIAL (ledger status 0 for the Session 62 window homomorphism only). " + NT + TT + "No CST carrier map." + EVR)
path_status("docs/derivations/CFS_TWOTIER/PATH_STATUS.md", "P6 BLOCKED (ledger status 4). " + NT + TT + "No CFS boundary map." + EVR)

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json"); d = json.load(open(p))
d.update(current_phase="SESSION66_T1821_PLUS_ON_1935038", current_path="P1 CDT-DA/O (+ P2-P6 path-native computations)", current_task_id="T1821-T2120",
         current_task_status="SM NOT_DERIVED; P1 OPEN (action NON-UNIQUE; measure: M1 selected by reflection positivity on the stacked sector only; Wick/scale/continuum BLOCKED; radion AdS-only; species exchanged by J; no native D_F); 0/36.",
         last_completed_action_id="Session66 T1821-T2120; no physical promotion",
         last_source_change="+18 operations (4044 -> 4062): CCDRFinitePath *-66; Session66Derivation",
         last_successful_test="Maven compile exit 0; targeted S66 %s" % TC,
         next_task_id="T2121", current_input_head="1935038b13f459fc62aa45af92ada5d2cd19c677", authoritative_checkpoint="SESSION66_REPORT_T1821_PLUS.md")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json"); g = json.load(open(p))
g.update(last_updated="2026-12-15", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION66_REPORT_T1821_PLUS.md",
         current_increment="Session66 T1821-T2120: action non-uniqueness on the combined ensemble, exact inertia (M1 positivity), layer orbits, PL certificates, metric FEM / Kaehler-Dirac, radion, doubled real structure, lens/monopole indices, P2 CST, P3 CFS, Two-Tier algebras, anomalies, crystallography, six-path graph; SM NOT_DERIVED")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
print("status updated")
