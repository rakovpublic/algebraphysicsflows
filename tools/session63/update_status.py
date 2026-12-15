"""Session 63: prepend the Session 63 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md, README.md and docs/derivations/CDT_DAO/PATH_STATUS.md,
and update both SM_DERIVATION_STATUS.json files."""
import json, os, re
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
V = json.load(open(os.path.join(ROOT, "docs/audit/TASK1601_PLUS_VERIFICATION_SUMMARY.json")))
c = V["maven_targeted"]["classes"].get("mathematics.topology.Session63CriticalDerivationTest", {})
TC = "%s run / %s fail / %s err" % (c.get("tests", "?"), c.get("failures", "?"), c.get("errors", "?"))
HEAD = ("**SM NOT_DERIVED; 0/36; P1 OPEN (16-node Session 63 chain). Spin: native slab S^3 x I spin (unique), S^3 x S^1 two structures. Clifford fibre: Cl(V,G) = M_4(Q) for c^2 = +g "
        "(rational Majorana fibre); DK transport Lambda(T) canonical and rational; irreducible lift needs Q(sqrt 5, sqrt 13). Chirality Gamma = omega J / sqrt(12(-det G)) is over L exactly "
        "at admissible alpha. Cochains = 4 vector-like species (reduction BLOCKED). Weak must be internal; A_M: spectral slice vacuum has sigma = 0 for all moments (NO_GO), B-L unbroken. "
        "Z6 kernel survives on spinor x H; -1 only via B-L. 16 invariant Higgs quadratics; splitting needs free weights (NO_GO). One family (multiplicity 1, b_2 = 0, index 0). "
        "alpha conic fully parametrised; alpha non-redundant. Single configuration class; d_s < 4 (NUMERICAL). Native B-L threshold leaves B unchanged: B-test FALSIFIED (extended).** "
        "Catalogue 4020 ops / 143 builders.")
VER = ("**Verification:** one Maven compile (exit 0); one targeted invocation `Session63CriticalDerivationTest`: %s; Python `tools/session63/verify_session63.py` %s; "
       "`sync_native_catalog --check` 0, `coverage.py --check` 0; `git diff --check` 0. Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.") % (TC, V["python"]["status"])
NEXT = ("**Next T1679:** holonomy-invariant species projector; native non-spectral sigma principle or explicit A_M; native CDT weight/transfer matrix over variable slices; "
        "geometric family multiplicity. Report: `SESSION63_REPORT_T1601_PLUS.md`.")
TITLE = "Session63 CURRENT — T1601–T1678 on 372d7fb, 2026-12-15 (spinor bridge, A_M vacuum, families, alpha conic, B-test extension)"


def prepend(path):
    s = open(path).read(); block = "## %s\n\n%s\n\n%s\n\n%s\n\n" % (TITLE, HEAD, VER, NEXT)
    m = re.search(r"^## Session62 CURRENT.*$", s, re.M)
    if m: s = s.replace(m.group(0), block + m.group(0).replace("CURRENT", "(historical)"), 1)
    else: s = block + s
    open(path, "w").write(s)


prepend(os.path.join(ROOT, "CCDR_MASTER_CHECKPOINT.md")); prepend(os.path.join(ROOT, "SM_DERIVATION_PROGRESS.md"))
r = open(os.path.join(ROOT, "README.md")).read()
line = "> **Current session 63 (T1601–T1678) — input `372d7fb743ac9cde7991f4c1229702b5a13e361d` (2026-12-15):** " + HEAD + " Report: `SESSION63_REPORT_T1601_PLUS.md`.\n\n"
i = r.find("> **Current session 62")
r = (r[:i] + line + r[i:].replace("> **Current session 62", "> **Session 62 (historical)", 1)) if i >= 0 else line + r
open(os.path.join(ROOT, "README.md"), "w").write(r)

p = os.path.join(ROOT, "docs/derivations/CDT_DAO/PATH_STATUS.md"); s = open(p).read(); lines = s.split("\n")
block = ("## Session63 — 2026-12-15, input 372d7fb (T1601–T1678)\n\nP1 OPEN. Spin structure derived on the native slab; rational Majorana Clifford fibre (c^2 = +g); DK transport canonical; "
         "irreducible transport over Q(sqrt 5, sqrt 13); chirality over L iff alpha admissible; 4 DK species (reduction BLOCKED); weak internal and chiral; A_M NO_GO at the spectral vacuum; "
         "one family; alpha conic parametrised, alpha non-redundant; d_s < 4 (NUMERICAL); B-test FALSIFIED for every native threshold. Operations *-63. "
         "No result is transferred from another path. Physical SM NOT_DERIVED. Evidence: ../../audit/TASK1601_PLUS_MATHEMATICAL_RESULTS.md.\n")
s = lines[0] + "\n\n" + block + "\n" + "\n".join(lines[1:]).lstrip("\n"); open(p, "w").write(s)

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json"); d = json.load(open(p))
d.update(current_phase="SESSION63_T1601_PLUS_ON_372D7FB", current_path="P1 CDT-DA/O", current_task_id="T1601-T1678",
         current_task_status="SM NOT_DERIVED; P1 OPEN (spin structure, rational Majorana fibre, DK transport, chirality over L at admissible alpha derived; species reduction BLOCKED; A_M NO_GO at the spectral vacuum; one family; B-test FALSIFIED in the extended scope); 0/36.",
         last_completed_action_id="Session63 T1601-T1678; no physical promotion",
         last_source_change="+13 operations (4007 -> 4020): CCDRFinitePath *-63; Session63Derivation",
         last_successful_test="Maven compile exit 0; targeted S63 %s" % TC,
         next_task_id="T1679", current_input_head="372d7fb743ac9cde7991f4c1229702b5a13e361d", authoritative_checkpoint="SESSION63_REPORT_T1601_PLUS.md")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json"); g = json.load(open(p))
g.update(last_updated="2026-12-15", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION63_REPORT_T1601_PLUS.md",
         current_increment="Session63 T1601-T1678: CDT spin structure, Clifford fibre and DK transport, chirality over L, A_M vacuum NO_GO, Higgs weights, one family, alpha conic, B-test extension; SM NOT_DERIVED")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False); open(p, "a").write("\n")
print("status updated")
