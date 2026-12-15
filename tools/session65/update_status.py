"""Session 65: prepend the Session 65 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md, README.md and the PATH_STATUS files,
and update both SM_DERIVATION_STATUS.json files. Idempotent guard: does nothing if the Session65 block is already present."""
import json, os, re
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
V = json.load(open(os.path.join(ROOT, "docs/audit/TASK1745_PLUS_VERIFICATION_SUMMARY.json")))
c = V["maven_targeted"]["classes"].get("mathematics.topology.Session65CriticalDerivationTest", {})
TC = "%s run / %s fail / %s err" % (c.get("tests", "?"), c.get("failures", "?"), c.get("errors", "?"))
HEAD = ("**SM NOT_DERIVED; 0/36; P1 OPEN (23-node Session 65 graph). Action NON-UNIQUE (count lattice rank 3 + hinge witness pair); exact Regge closed form, (G, Lambda, alpha) open family; "
        "Wick prescription external. Measure NON-UNIQUE (M0/M1/G1/G4 distinct, absorbable only at m = 1; negative transfer eigenvalues). Exact local layers: cone has 4 layers per pattern "
        "(S64 weights corrected), 18/96 label orders admit no flip layer. Non-stacked ensemble: closed S^3 x S^1, links certified, count rank 4. Extended transfer primitive but not positive. "
        "4D refinement leaves the CDT length class; graph spectra not geometric; continuum, scale and critical behaviour BLOCKED. Radion runaway (exact two-term criterion). "
        "Global species obstruction. Next cycle needs an explicit axiom extension (action, measure, Wick, scale).** Catalogue 4044 ops / 143 builders.")
VER = ("**Verification:** one Maven compile (exit 0); one targeted invocation `Session65CriticalDerivationTest`: %s; Python `tools/session65/verify_session65.py` %s (%s, second run; run 1 failed on a verifier integer-division bug); "
       "`sync_native_catalog --check` 0, `coverage.py --check` 0; `git diff --check` 0. Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.") % (
    TC, V["python"]["result"], V["python"]["checks"])
NEXT = ("**Next T1821:** an explicit author-stated axiom extension fixing action, measure, Wick prescription and scale (gap register B1-B4); without it P1 stays a conditional CDT-inspired model. "
        "Report: `SESSION65_REPORT_T1745_PLUS.md`.")
TITLE = "Session65 CURRENT — T1745–T1820 on 20e4217, 2026-12-15 (action and measure identifiability, non-stacked ensemble)"
MARK = "Session65 CURRENT"


def prepend(path):
    s = open(path).read()
    if MARK in s:
        return
    block = "## %s\n\n%s\n\n%s\n\n%s\n\n" % (TITLE, HEAD, VER, NEXT)
    m = re.search(r"^## Session64 CURRENT.*$", s, re.M)
    s = s.replace(m.group(0), block + m.group(0).replace("CURRENT", "(historical)"), 1) if m else block + s
    open(path, "w").write(s)


def path_status(rel, text):
    p = os.path.join(ROOT, rel)
    if not os.path.exists(p):
        print("missing", rel); return
    s = open(p).read()
    if "## Session65" in s:
        return
    lines = s.split("\n")
    s = lines[0] + "\n\n" + "## Session65 — 2026-12-15, input 20e4217 (T1745–T1820)\n\n" + text + "\n\n" + "\n".join(lines[1:]).lstrip("\n")
    open(p, "w").write(s)


prepend(os.path.join(ROOT, "CCDR_MASTER_CHECKPOINT.md")); prepend(os.path.join(ROOT, "SM_DERIVATION_PROGRESS.md"))
r = open(os.path.join(ROOT, "README.md")).read()
if "Current session 65" not in r:
    line = "> **Current session 65 (T1745–T1820) — input `20e4217276d93ea0a3d2a7fc81b72ef365a9a9da` (2026-12-15):** " + HEAD + " Report: `SESSION65_REPORT_T1745_PLUS.md`.\n\n"
    i = r.find("> **Current session 64")
    r = (r[:i] + line + r[i:].replace("> **Current session 64", "> **Session 64 (historical)", 1)) if i >= 0 else line + r
    open(os.path.join(ROOT, "README.md"), "w").write(r)

path_status("docs/derivations/CDT_DAO/PATH_STATUS.md",
            "P1 OPEN. Action NON-UNIQUE (rank-3 count lattice, hinge witness); Regge exact closed form, couplings open; measure NON-UNIQUE (absorbable only at m = 1); "
            "exact local layers (cone 4 per pattern, 18/96 orders without flip layer); non-stacked ensemble constructed (closed S^3 x S^1, links certified); extended transfer primitive, not positive; "
            "4D refinement leaves the CDT class; continuum/scale/criticality BLOCKED; radion runaway; global species obstruction. Operations *-65. Nothing transferred from another path. "
            "SM NOT_DERIVED. Evidence: ../../audit/TASK1745_PLUS_MATHEMATICAL_RESULTS.md.")
NT = "Session 65 P1 results (action/measure identifiability, local layers, non-stacked ensemble, extended transfer, species) are NOT transferred to this path. "
path_status("docs/derivations/CST_DAO/PATH_STATUS.md", "P2 PARTIAL (ledger status 2). " + NT + "No native CST action or measure.")
path_status("docs/derivations/CFS_DAO/PATH_STATUS.md", "P3 BLOCKED (ledger status 4). " + NT + "No CFS ensemble or transfer operator.")
path_status("docs/derivations/CDT_TWOTIER/PATH_STATUS.md", "P4 BLOCKED (ledger status 4). " + NT + "No map from the non-stacked CDT ensemble to the Two-Tier algebra.")
path_status("docs/derivations/CST_TWOTIER/PATH_STATUS.md", "P5 PARTIAL (ledger status 0 for the Session 62 window homomorphism only). " + NT + "No new map.")
path_status("docs/derivations/CFS_TWOTIER/PATH_STATUS.md", "P6 BLOCKED (ledger status 4). " + NT + "No CFS-Two-Tier action or boundary map.")

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json"); d = json.load(open(p))
d.update(current_phase="SESSION65_T1745_PLUS_ON_20E4217", current_path="P1 CDT-DA/O", current_task_id="T1745-T1820",
         current_task_status="SM NOT_DERIVED; P1 OPEN (action and measure NON-UNIQUE; non-stacked ensemble constructed; extended transfer not positive; continuum/scale/criticality BLOCKED; radion runaway; global species obstruction); 0/36.",
         last_completed_action_id="Session65 T1745-T1820; no physical promotion",
         last_source_change="+10 operations (4034 -> 4044): CCDRFinitePath *-65; Session65Derivation",
         last_successful_test="Maven compile exit 0; targeted S65 %s" % TC,
         next_task_id="T1821", current_input_head="20e4217276d93ea0a3d2a7fc81b72ef365a9a9da", authoritative_checkpoint="SESSION65_REPORT_T1745_PLUS.md")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json"); g = json.load(open(p))
g.update(last_updated="2026-12-15", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION65_REPORT_T1745_PLUS.md",
         current_increment="Session65 T1745-T1820: action/measure identifiability (both NON-UNIQUE), exact Regge family, exact local layers, non-stacked ensemble, extended transfer, refinement/radion/species audits; SM NOT_DERIVED")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
print("status updated")
