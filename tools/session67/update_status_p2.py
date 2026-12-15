"""Session 67 Part 2: prepend the Session 67 Part 2 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md and README.md,
extend docs/CURRENT_ARCHITECTURE.md, and update both SM_DERIVATION_STATUS.json files. Reads the verifier result from
docs/audit/evidence/session67/verify_session67.json and the run facts from docs/audit/evidence/session67/part2_runs.json.
Idempotent: does nothing for a file that already carries the Session67 Part 2 marker."""
import json
import os
import re

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = os.path.join(ROOT, "docs/audit/evidence/session67/")
MARK = "Session67 Part 2 CURRENT"
INPUT = "2431ab757d3468b54244f6b58f4d4202514068db"
TITLE = MARK + " — T2251–T2290 + T2331–T2440 + T2481–T2500 on 2431ab7, 2026-12-15 (CDT branch, Majorana/hypercharge, family index, radion, extension independence)"
py = json.load(open(EV + "verify_session67.json"))
runs = json.load(open(EV + "part2_runs.json"))
HEAD = ("**SM NOT_DERIVED; 0/36; Session 67 is NOT complete (Parts 1+2 of 3).** "
        "**D:** exact map count action <-> standard CDT action (det -1); on stacked configurations N41 = 6N0 - 20T so Delta is identifiable only with flips (affine rank 3 -> 4); "
        "Gram det41 = t/2 - 3/16, det32 = 3t/4 - 7/16: alpha -> -alpha gives Euclidean-admissible data iff alpha > 7/12 (X3 consistent there); exact finite branch "
        "(Z, profiles, order parameters, labelled != unlabelled) CONDITIONAL_ON[X1a,X1b,X2]; all branch slices positively curved (n3/n0 <= 11/7 < rho*), finite-size artefact. "
        "**F:** 16 native first-order KO-6 Majorana blocks (inclusion not forced: X7a = inclusion choice); sigma = 0 for all positive moments in the unweighted product class "
        "(X7b NO_GO_SCOPED), sigma != 0 from weight 3 in weighted functionals (UNDERDETERMINED); under X7b: Y+ = T3R + (B-L), algebra dim 12, Z6, anomalies 0. "
        "**G:** index qQ per chiral block for any single abelian flux in span{T3R,B-L}: never universal (X8 NO_GO_SCOPED); lattice index -k at L = 4,6,8 (NUMERICAL). "
        "**H:** theorem: native radion terms {Lambda, B} give AdS minima only (symbolic n); flux window Lambda C/B^2 <= (n+2)^2/(4n(n+4)), Minkowski at 1/4 (codim 1); Casimir witness dS. "
        "**K:** 20 independent / 2 implied / 0 contradicted / 33 unknown pairs; largest proved independent set {X2,X4,X7b,X8}; no candidate eliminated. "
        "Typed graph 170 nodes (DERIVED 31 / CONDITIONAL 40 / NUMERICAL 3 / NO_GO_SCOPED 10 / UNDERDETERMINED 4 / BLOCKED 44 / OPEN 38). Catalogue 4077 ops / 143 builders.")
VER = ("**Verification:** Maven compile exit 0; focused `Session67CriticalDerivationTest` %s; `tools/session67/verify_session67.py` %d/%d (%s s; %s); "
       "registration audit; `sync_native_catalog --check`, `coverage.py --check`, `generate_path_status.py --check`, `git diff --check`: see TASK2121_PLUS_VERIFICATION_SUMMARY.json. "
       "Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session."
       % (runs["maven_focused"]["result"], py["passed"], py["total"], py["seconds"], runs["python"]["runs"]))
NEXT = ("**Next: Session 67 Part 3** — Blocks I, J, L, M, N, O, P (T2441–T2480, T2501–T2620); after Part 3 the next task is T2621. "
        "Handoff: `SESSION67_PART2_HANDOFF.md`; report `SESSION67_REPORT_T2121_PLUS.md`.")


def prepend(rel, prev="Session67 Part 1 CURRENT"):
    p = os.path.join(ROOT, rel)
    s = open(p).read()
    if MARK in s:
        return
    block = "## %s\n\n%s\n\n%s\n\n%s\n\n" % (TITLE, HEAD, VER, NEXT)
    m = re.search(r"^## %s.*$" % re.escape(prev), s, re.M)
    s = s.replace(m.group(0), block + m.group(0).replace("CURRENT", "(historical)"), 1) if m else block + s
    open(p, "w").write(s)


prepend("CCDR_MASTER_CHECKPOINT.md")
prepend("SM_DERIVATION_PROGRESS.md")
p = os.path.join(ROOT, "README.md")
r = open(p).read()
if MARK not in r:
    r = r.replace("> **Session67 Part 1 CURRENT", "> **Session67 Part 1 (historical)", 1)
    line = ("> **%s (T2251–T2290, T2331–T2440, T2481–T2500) — input `%s` (2026-12-15):** %s Handoff: `SESSION67_PART2_HANDOFF.md`.\n\n" % (MARK, INPUT, HEAD))
    r = line + r
    open(p, "w").write(r)

p = os.path.join(ROOT, "docs/CURRENT_ARCHITECTURE.md")
a = open(p).read()
if MARK not in a:
    a = a.rstrip("\n") + "\n\n### " + MARK + ": Part 2 operations\n\n" + (
        "- `mathematics.topology.Session67Part2Derivation` (registered in `CCDRFinitePathSession67Operations`, typed flows in `DAOModuleFlow`): "
        "`cdt-action-map-67` [kappa0, Delta, kappa4, alpha], `cdt-branch-67` [y, z, u, m <= 4, T <= 8, measure], `majorana-product-67` [face, alpha, w], "
        "`family-flux-67` [face, alpha, a, b, q], `lattice-twisted-index-67` [L, k], `radion-classify-67` [n, Lambda, B, C, F, p], "
        "`extension-independence-67` [mode]. All inputs explicit; extension flags are scenario inputs of the typed-graph queries only.\n"
        "- The typed-graph export carries `extension_independence` (relations with witnesses; unknown pairs listed, not counted).\n")
    open(p, "w").write(a)

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json")
d = json.load(open(p))
d.update(current_phase="SESSION67_PART2_T2251_PLUS_ON_2431ab7", current_path="P1 CDT-DA/O (+ typed six-path graph)",
         current_task_id="T2251-T2290, T2331-T2440, T2481-T2500 (Session 67 Part 2 of 3)",
         current_task_status="SM NOT_DERIVED; 0/36; standard-CDT branch exact but CONDITIONAL_ON[X1a,X1b,X2]; X3 consistent iff alpha > 7/12; "
                             "X7a = inclusion choice; X7b NO_GO_SCOPED (unweighted) / UNDERDETERMINED (weighted); X8 NO_GO_SCOPED (single abelian flux); "
                             "X9 NO_GO_SCOPED natively (AdS-only theorem); 20 proved independent pairs, 33 unknown. Session 67 NOT complete.",
         last_completed_action_id="Session67 Part 2 (T2251-T2290, T2331-T2440, T2481-T2500); no physical promotion",
         last_source_change="+7 operations (4070 -> 4077): CCDRFinitePath *-67; Session67Part2Derivation",
         last_successful_test="Maven compile exit 0; focused Session67CriticalDerivationTest %s; verify_session67 %d/%d" % (runs["maven_focused"]["result"], py["passed"], py["total"]),
         next_task_id="Session 67 Part 3: T2441-T2480, T2501-T2620 (then T2621)", current_input_head=INPUT,
         authoritative_checkpoint="SESSION67_PART2_HANDOFF.md")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False)
open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json")
g = json.load(open(p))
g.update(last_updated="2026-12-15", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION67_PART2_HANDOFF.md",
         current_increment="Session67 Part 2: standard-CDT branch (action map, Gram/Wick convention, exact finite branch), Majorana/sigma/hypercharge on the product, "
                           "family flux index and lattice twisted index, radion classification (native AdS-only theorem), extension independence")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False)
open(p, "a").write("\n")
print("status updated")
