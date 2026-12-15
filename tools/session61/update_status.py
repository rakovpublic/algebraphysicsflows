"""Session 61: prepend the Session 61 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md, README.md, the six docs/derivations/*/PATH_STATUS.md files,
and update both SM_DERIVATION_STATUS.json files."""
import json, os, re
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
V = json.load(open(os.path.join(ROOT, "docs/audit/TASK1501_PLUS_VERIFICATION_SUMMARY.json")))
t = V["maven_targeted"]["classes"]
def tc(name):
    c = t.get("mathematics.topology." + name, {}); return "%s run / %s fail / %s err" % (c.get("tests", "?"), c.get("failures", "?"), c.get("errors", "?"))
HEAD = ("**SM NOT_DERIVED; 0/36; P1 OPEN (68-node acyclic graph). L is the field of the CDT unit normal on the whole admissible domain (D = -det G, class(-g(n,n)) = class(D det G_S): "
        "Q(sqrt 2) on types 1/4, Q(sqrt 3) on types 2/3, never Q); every L-realising root breaks U(1)_em, so L is geometric, not a root (node 47 NO_GO). Root modulus tau is spectrally flat "
        "but gauge-mass dependent (NO_GO for spectral selection). Rational descent: bimodule/sigma/grading/first order descend; no rational complex structure commutes with g (B-L forces J). "
        "Majorana existence selects Y = T3R +- B-L (CONDITIONAL; sign = S-relabelling); Majorana blocks break B-L; anomalies vanish identically. Electroweak stabiliser su(3) + u(1)_em, Q_em = W_0 + Y_+ "
        "(CONDITIONAL); masses degenerate (hierarchy NO_GO). B-L flux: n = 2 only, window 0 < A kappa q^2 < 4/3, index |q|/3 vs |q| not family-universal. P1 colour/J commutant degrees (4,4): "
        "explicit equivariant maps for chains 3, 4, CDT [2,2]; P3 CFS orbit flat (NO_GO), P6 fold non-unique (BLOCKED).** Catalogue 3993 ops / 143 builders.")
VER = ("**Verification:** one Maven compile (exit 0); one targeted invocation `Session61CriticalDerivationTest`: %s; "
       "Python `tools/session61/verify_session61.py` PASS; `sync_native_catalog --check` 0, `coverage.py --check` 0; `git diff --check` 0. Full suites NOT_RUN_RESOURCE_LIMIT. "
       "CI_NOT_RUN — Co-Scientist cannot launch CI in this session.") % (tc("Session61CriticalDerivationTest"),)
NEXT = "**Next T1551:** non-spectral potential for the root modulus tau, derivation of the Majorana-existence criterion, B-L breaking sector, reduction map for P2/P4/P5, CFS-derived P6 boundary map. Report: `SESSION61_REPORT_T1501_PLUS.md`."
TITLE = "Session61 CURRENT — T1501–T1550 on 3a3e2aa, 2026-12-15 (root selection, rational descent, hypercharge rays)"


def prepend(path):
    s = open(path).read(); block = "## %s\n\n%s\n\n%s\n\n%s\n\n" % (TITLE, HEAD, VER, NEXT)
    m = re.search(r"^## Session60 CURRENT.*$", s, re.M)
    if m: s = s.replace(m.group(0), block + m.group(0).replace("CURRENT", "(historical)"), 1)
    else: s = block + s
    open(path, "w").write(s)


prepend(os.path.join(ROOT, "CCDR_MASTER_CHECKPOINT.md")); prepend(os.path.join(ROOT, "SM_DERIVATION_PROGRESS.md"))
r = open(os.path.join(ROOT, "README.md")).read()
line = "> **Current session 61 (T1501–T1550) — input `3a3e2aafb634fa3c3f8dfacea933cf8ba7b242db` (2026-12-15):** " + HEAD + " Report: `SESSION61_REPORT_T1501_PLUS.md`.\n\n"
i = r.find("> **Current session 60")
r = (r[:i] + line + r[i:].replace("> **Current session 60", "> **Session 60 (historical)", 1)) if i >= 0 else line + r
open(os.path.join(ROOT, "README.md"), "w").write(r)

PATHS = {
 "CDT_DAO": "P1 OPEN. L = Q(sqrt(-g(n,n))) is derived as the field of the unit normal on the whole admissible domain (Q(sqrt 2) or Q(sqrt 3), never Q); every L-realising root breaks U(1)_em (NO_GO for root realisation); root modulus tau spectrally flat (NO_GO, scoped); no rational complex structure commutes with g; hypercharge rays T3R +- B-L CONDITIONAL on Majorana existence; electroweak stabiliser su(3) + u(1)_em CONDITIONAL. Operations unit-normal-domain-61, root-moduli-61, chiral-descent-61, majorana-hypercharge-61, electroweak-vacuum-61, flux-index-61, p1-derivation-graph-61.",
 "CST_DAO": "P2: the degree-2 NO_GO of Session60 is specific to the Dixon target. Necessary target-degree bounds (max degree >= ell, rank >= |C|) are implemented; the diamond r = 2 (|C| 15, ell 5) is obstructed also for the P1 colour/J commutant (degrees 4, 4), and ell grows with r (no fixed finite target). Reduction map BLOCKED. Operation incidence-target-degree-61.",
 "CFS_DAO": "P3: the Pauli-presentation map lies in an orbit (conjugation by the commutant, complex conjugation; dim 12) on which every CFS spectral functional is constant: NO_GO (scoped) for variational selection inside the orbit. Operation cfs-orbit-selection-61 row 0.",
 "CDT_TWOTIER": "P4: necessary target-degree bounds; CDT [3,3,3] (|C| 9) exceeds the rank 8 of the P1 colour/J commutant and the Two-Tier degree-2 target; CDT [2,2] embeds explicitly into the P1 singlet component (colour/J-equivariant). Operation incidence-target-degree-61.",
 "CST_TWOTIER": "P5: as P2 against the Two-Tier left nucleus (degrees 2, 2): diamonds obstructed; no fixed finite target for the diamond family. Operation incidence-target-degree-61 row 7.",
 "CFS_TWOTIER": "P6 BLOCKED: L_u splits Q^128 into E+ and E- (64 each, multiplicity 16), Hom(E+, E-) has dim 512, so the fold intertwiner is not unique; the fold (1 + L_u)/2 is multiplicative on the Pauli image but not CFS-selected. Operation cfs-orbit-selection-61 row 1.",
}
for k, txt in PATHS.items():
    p = os.path.join(ROOT, "docs/derivations", k, "PATH_STATUS.md"); s = open(p).read(); lines = s.split("\n")
    block = "## Session61 — 2026-12-15, input 3a3e2aa (T1527–T1533, T1548)\n\n" + txt + " No result is transferred from another path. Physical SM NOT_DERIVED. Evidence: ../../audit/TASK1501_PLUS_MATHEMATICAL_RESULTS.md.\n"
    s = lines[0] + "\n\n" + block + "\n" + "\n".join(lines[1:]).lstrip("\n")
    open(p, "w").write(s)

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json"); d = json.load(open(p))
d.update(current_phase="SESSION61_T1501_PLUS_ON_3A3E2AA", current_path="P1 CDT-DA/O + six-path target degrees", current_task_id="T1501-T1550",
         current_task_status="SM NOT_DERIVED; P1 OPEN (68-node acyclic graph; L derived as unit-normal field; root realisation NO_GO; hypercharge rays CONDITIONAL); P3 NO_GO (orbit-flat), P6 BLOCKED; P2/P4/P5 target-degree bounds; 0/36.",
         last_completed_action_id="Session61 T1501-T1550; no physical promotion",
         last_source_change="+9 operations (3984 -> 3993): CCDRFinitePath *-61; Session61P1Derivation",
         last_successful_test="Maven compile exit 0; targeted S61 %s" % (tc("Session61CriticalDerivationTest"),),
         next_task_id="T1551", current_input_head="3a3e2aafb634fa3c3f8dfacea933cf8ba7b242db", authoritative_checkpoint="SESSION61_REPORT_T1501_PLUS.md")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json"); g = json.load(open(p))
g.update(last_updated="2026-12-15", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION61_REPORT_T1501_PLUS.md",
         current_increment="Session61 T1501-T1550: unit-normal L on the admissible domain, root modulus, rational descent, Majorana-selected hypercharge, electroweak vacuum, target degrees; SM NOT_DERIVED")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
print("status updated")
