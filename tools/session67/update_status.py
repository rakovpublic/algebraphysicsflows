"""Session 67 Part 1: prepend the Session 67 Part 1 entry to CCDR_MASTER_CHECKPOINT.md, SM_DERIVATION_PROGRESS.md and README.md,
add the typed-graph API section to docs/CURRENT_ARCHITECTURE.md, and update both SM_DERIVATION_STATUS.json files.
Idempotent: does nothing for a file that already carries the Session67 Part 1 marker. (PATH_STATUS files: generate_path_status.py.)"""
import json
import os
import re

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
MARK = "Session67 Part 1 CURRENT"
TITLE = MARK + " — T2121–T2250 + T2291–T2330 on 2044a3f, 2026-12-15 (typed graph, measure positivity, native D0 product, species polarisation)"
HEAD = ("**SM NOT_DERIVED; 0/36; Session 67 is NOT complete (Part 1 of 3).** Typed derivation graph (158 nodes, AND/OR/regime/level semantics, "
        "registered `CCDRFinitePath.typed-graph-67`): DERIVED 26 / CONDITIONAL 39 / NUMERICAL 1 / NO_GO_SCOPED 8 / UNDERDETERMINED 3 / BLOCKED 43 / OPEN 38; "
        "P1 Level-A sink BLOCKED, minimum cut 1 (M-1 continuum limit); with every extension enabled counterfactually only P1 N1-N3 and P2-P6 N2 hold; "
        "P1 repair set {M-1, M-2, critical point, EWSB, one Higgs doublet}. "
        "**F67-1:** 'reflection positivity selects M1' FALSIFIED as unconditional (m = 4, u = 1: inertia (12,1,0)); stacked M1 PD iff u > u*(m), "
        "u*(m) = 0.3467, 0.5559, 0.8466, 1.2282, 1.6260, 1.9669 (m = 1..6, algebraic), non-decreasing and unbounded (sup u* = infinity, path-stacked spheres); "
        "M0/G1 PD above their own thresholds, G4 never; all-layer M1 has no window from m = 2 (flips) / m = 3. No measure selected (X2 author choice). "
        "**F67-2/F67-A:** native internal D0 exists and ANTIcommutes with Gamma_int; product D = D_KD(x)1 + Gamma_KD(x)D0 is graded with KO-6 signs, "
        "but first order fails for C(V)(x)A_F (no unitary front/back J). **F67-3:** species: e+ is a polarisation (J e+ J^-1 = 1 - e+); 2 tastes remain on e+H (M_2(Q(i))). "
        "rho* = pi/(3 arccos(1/3) - pi) = 5.6986663. Catalogue 4070 ops / 143 builders.")
VER = ("**Verification:** Maven compile exit 0; focused `Session67CriticalDerivationTest` 7/7 (428.5 s, one run); "
       "`tools/session67/verify_session67.py` 26/26 (88.3 s; run 1 22/24 on verifier defects, fixed); Session 66 verifier re-run 42/42; registration 8/8; "
       "`sync_native_catalog --check` 0, `coverage.py --check` 0 (incl. typed-graph schema and pax_global_header guard), `generate_path_status.py --check` 0, `git diff --check` 0. "
       "Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.")
NEXT = "**Next: Session 67 Part 2** — Blocks D, F, G, H, K (T2251–T2290, T2331–T2440, T2481–T2500). Handoff: `SESSION67_PART1_HANDOFF.md`; report `SESSION67_REPORT_T2121_PLUS.md`."


def prepend(rel, prev="Session66 CURRENT"):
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
    line = ("> **%s (T2121–T2250, T2291–T2330) — input `2044a3f10b541b6b97930c2bd836ef13125d070c` (2026-12-15):** %s Handoff: `SESSION67_PART1_HANDOFF.md`.\n\n"
            % (MARK, HEAD))
    m = re.search(r"^> \*\*Current session 66", r, re.M)
    r = r[:m.start()] + line + r[m.start():] if m else line + r
    open(p, "w").write(r)

p = os.path.join(ROOT, "docs/CURRENT_ARCHITECTURE.md")
a = open(p).read()
if MARK not in a:
    a = a.rstrip("\n") + "\n\n### " + MARK + ": typed derivation graph API\n\n" + (
        "- `mathematics.topology.Session67TypedGraph` reads `groupimp/src/main/resources/mathematics/session67-typed-graph.tsv` "
        "(id, path, layer, regime, kind, own claim, evidence grade, all_of, any_of, continuum_required, level, source, operation, scope) and computes statuses "
        "by fixpoint propagation (AND over all_of, OR over complete any_of alternatives, CONTINUUM regime required for continuum_required, CONDITIONAL_ON unions, "
        "NUMERICAL propagation). `validate()` rejects cycles, missing evidence, cross-path edges without a MAP node.\n"
        "- Registered operations `CCDRFinitePath.typed-graph-67` (query 0 counts, 1 nodes, 2 scenario mask, 3 rule probes, 4 cuts/repair) and "
        "`CCDRFinitePath.extension-register-67` (single-extension changes, pairwise synergy, minimal scenarios); typed flows `DAOModuleFlow.typedGraph67`, "
        "`DAOModuleFlow.extensionRegister67`. Scenario masks are explicit inputs; statuses never depend on them; author_approved is always false.\n"
        "- Export `docs/audit/TASK2121_PLUS_TYPED_GRAPH.json` (schema `TASK2121_PLUS_TYPED_GRAPH.schema.json`) by `tools/session67/typed_graph.py`; "
        "`tools/coverage.py --check` runs `tools/session67/check_typed_graph.py` (schema, export freshness, pax_global_header guard).\n"
        "- Measure / product operations: `m1-threshold-67`, `measure-comparison-67`, `m1-all-layer-67`, `reflection-transfer-67`, `product-triple-67`, "
        "`species-polarisation-67` (Session67Derivation).\n")
    open(p, "w").write(a)

p = os.path.join(ROOT, "SM_DERIVATION_STATUS.json")
d = json.load(open(p))
d.update(current_phase="SESSION67_PART1_T2121_PLUS_ON_2044a3f", current_path="P1 CDT-DA/O (+ typed six-path graph)",
         current_task_id="T2121-T2250, T2291-T2330 (Session 67 Part 1 of 3)",
         current_task_status="SM NOT_DERIVED; 0/36; P1 Level-A sink BLOCKED (min cut 1: M-1); no measure selected by positivity (F67-1); native D0 product graded, KO 6, first order fails for the full algebra; species polarisation leaves 2 tastes. Session 67 NOT complete.",
         last_completed_action_id="Session67 Part 1 (T2121-T2250, T2291-T2330); no physical promotion",
         last_source_change="+8 operations (4062 -> 4070): CCDRFinitePath *-67; Session67Derivation, Session67TypedGraph",
         last_successful_test="Maven compile exit 0; focused Session67CriticalDerivationTest 7/7 (428.5 s); verify_session67 26/26",
         next_task_id="Session 67 Part 2: T2251-T2290, T2331-T2440, T2481-T2500", current_input_head="2044a3f10b541b6b97930c2bd836ef13125d070c",
         authoritative_checkpoint="SESSION67_PART1_HANDOFF.md")
json.dump(d, open(p, "w"), indent=2, ensure_ascii=False)
open(p, "a").write("\n")
p = os.path.join(ROOT, "groupimp/SM_DERIVATION_STATUS.json")
g = json.load(open(p))
g.update(last_updated="2026-12-15", last_successful_test=d["last_successful_test"], authoritative_checkpoint="../SESSION67_PART1_HANDOFF.md",
         current_increment="Session67 Part 1: typed derivation graph + extension register, M1 positivity thresholds (unbounded), measure comparison, all-layer M1, reflection transfer, native D0 product triple candidate, species polarisation; SM NOT_DERIVED")
json.dump(g, open(p, "w"), indent=2, ensure_ascii=False)
open(p, "a").write("\n")
print("status updated")
