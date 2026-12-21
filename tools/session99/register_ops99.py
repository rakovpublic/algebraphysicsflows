#!/usr/bin/env python3
"""Session 99 administrative helper: coverage records for the operations added in Session 99 (CCDRFinitePath fold-event / Q / A3 / E8 / chiral / SST-99 ops, the mandatory new
ConstrainedEvolutionEventAlgebra and the five section 6.5 extensions), read from the runtime-regenerated groupimp/src/test/resources/mathematics/concrete-catalog.tsv (rows absent from the manifest), copied from the
box-fold-occupancy-comparison record (ids, domains, signature, scope and paths change). The four new algebras get a domain record and a concrete-algebra record copied from
GraphHolonomyStar(K). Writes tools/session99/ops99.tsv (op id, signature, implementation). Domain participation recomputed. Administrative only."""
import copy, csv, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
TEST = "groupimp/src/test/java/mathematics/jordan/Session99CriticalDerivationTest.java"
C = "groupimp/src/main/java/algebra/concrete/"; T = "groupimp/src/main/java/mathematics/topology/"; J = "groupimp/src/main/java/mathematics/jordan/"; L = "groupimp/src/main/java/mathematics/linear/"
CCDR = {"fold-event-system": C + "CCDRFinitePathSession99Operations", "fold-spatial-fibration": T + "ConstrainedEvolutionTheory", "fold-directional-saturation": T + "ConstrainedEvolutionTheory",
        "fold-event-theorem": T + "FoldEventTheory", "fold-reset-map": T + "ConstrainedEvolutionTheory", "fold-retrigger": T + "ConstrainedEvolutionTheory", "fold-no-map": T + "FoldEventTheory",
        "fold-compactification-amount": T + "FoldEventTheory", "fold-kinetic-metric": T + "BianchiCosmology", "fold-gauge-reduced-spectrum": T + "BianchiCosmology", "fold-event-genericity": T + "BianchiCosmology",
        "fold-tie-orbit": T + "BianchiCosmology", "fold-gr-comparator": T + "BianchiCosmology", "fold-cascade-dynamics": T + "FoldEventTheory", "q-local-fibre": J + "QDescentTheory", "q-plane-transport": J + "QDescentTheory",
        "q-overlap-intertwiner": J + "QDescentTheory", "q-cocycle": J + "QDescentTheory", "q-global-descent": J + "QDescentTheory", "a3-native-fold-q-selector": J + "A3SpectralBridge", "a3-equivariant-star-map": J + "A3SpectralBridge",
        "a3-spectral-triple-constructor": J + "A3SpectralBridge", "e8-subsystem-parametrisation": J + "E8SubsystemClassification", "e8-vinberg-closure": J + "E8SubsystemClassification", "e8-graded-chirality": J + "E8SubsystemClassification",
        "fold-kk-action": T + "ChiralSectorTheory", "fold-spin-lift": T + "ChiralSectorTheory", "fold-equivariant-dirac": T + "ChiralSectorTheory", "fold-torus-gauge-index": T + "ChiralSectorTheory",
        "sst99-inputs": J + "Session99Pipeline", "sst99-arrow-certificate": J + "Session99Integration", "sst99-split-all": J + "Session99Integration", "sst99-fixture-gate": J + "Session99Integration", "sst99-gate": J + "Session99Integration"}
ALG = {"ConstrainedEvolutionSystem": (C + "ConstrainedEvolutionEventAlgebra", T + "ConstrainedEvolutionTheory", "mathematics.topology.ConstrainedEvolutionSystem", "ConstrainedEvolutionEventAlgebra")}
EXT = {"ReductiveIncidenceInvariant(Q)": "ReductiveIncidenceInvariantAlgebra", "TannakianReconstruction(Q(i))": "TannakianReconstructionAlgebra", "ExceptionalLieRepresentation(Q)": "ExceptionalLieRepresentationAlgebra",
       "EquivariantIndex(Q)": "EquivariantIndexAlgebra", "SpectralTripleDeformation(Q)": "SpectralTripleDeformationAlgebra"}
PROV = dict(date="2026-12-21", implemented_by="Academia Co-scientist (Session 99)", generated_by_model="Opus 5.5")
cov = coverage_store.load(); have = {r["id"] for r in cov["concepts"]}
with (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").open(encoding="utf-8-sig") as f:
    rows = [r for r in csv.DictReader(f, delimiter="\t") if "concrete-operation." + r["id"] not in have]
def impl(alg, n):
    if alg == "CCDRFinitePath": return CCDR[n], C + "CCDRFinitePathSession99Operations.java"
    if alg in ALG: return ALG[alg][1], ALG[alg][0] + ".java"
    if alg in EXT: return C + "CCDRFinitePathSession99Operations", C + EXT[alg] + ".java"
    raise SystemExit("unexpected new op " + alg + "." + n)
tmpl = next(r for r in cov["concepts"] if r["id"] == "concrete-operation.CCDRFinitePath.box-fold-occupancy-comparison")
recs, tsv = [], ["# op id\tsignature\timplementation"]
for r in rows:
    alg, n = r["id"].split(".", 1) if not r["id"].startswith(tuple(a + "." for a in list(ALG) + list(EXT))) else next((a, r["id"][len(a) + 1:]) for a in list(ALG) + list(EXT) if r["id"].startswith(a + "."))
    src, reg = impl(alg, n); src += ".java"; o = copy.deepcopy(tmpl)
    o["id"] = "concrete-operation." + r["id"]; o["concept"] = r["id"]; o["runtime_operation_id"] = r["id"]; o["legacy_operation_name"] = r["alias"]; o["legacy_operation_interface"] = r["interface"]
    o["domain_A"] = r["first"]; o["domain_B"] = None if r["second"] == "-" else r["second"]; o["domain_C"] = r["result"]; o["arity"] = 1 if r["second"] == "-" else 2
    o["operation_signature"] = r["first"] + (" x " + r["second"] if r["second"] != "-" else "") + " -> " + r["result"]
    o["scalar_or_flat"] = r["semantics"]; o["total_or_partial"] = r["partiality"]
    o["framework_mapping"] = r["interface"] + " installed in the original Algebra registry; invoked by IAlgebraItem and AlgebraFlow."
    o["representation_scope"] = "Session 99 (T7891-T8060) operation " + r["id"] + ": result " + r["result"] + " built by " + src.rsplit("/", 1)[1][:-5] + "; exact finite computation over Q (or the stated field); structural, no physical claim."
    o["required_invariants"] = tmpl["required_invariants"][:3] + ["Typed result with provenance and SHA-256 result hash where certified; output type checked against session99-typed-graph.tsv for graph nodes (S99 section 6)."]
    o["implementation_paths"] = sorted({C + "CCDRFinitePathAlgebra.java" if alg == "CCDRFinitePath" else reg, reg, src})
    o["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]; o["provenance"] = dict(o["provenance"], **PROV)
    recs.append(o); tsv.append(f"{r['id']}\t{o['operation_signature']}\t{src}")
dtm = next(d for d in cov["domains"] if d["id"] == "GraphHolonomyStar(K)"); atm = next(r for r in cov["concepts"] if r["id"] == "concrete-algebra.GraphHolonomyStarAlgebra")
dom_ids = {d["id"] for d in cov["domains"]}; arecs = []
for name, (cls, builder, member, simple) in ALG.items():
    desc = {"ConstrainedEvolutionSystem": "Typed constrained evolution systems (configuration, polynomial constraints, rational vector field with time form, kinetic metric, saturation functional, directional data, reset maps; per-part provenance): constraint manifold, preservation certificates, exact flows, trigger surfaces, transversality, reset / post-fold carrier, re-trigger, event sequence"}[name]
    if name not in dom_ids:
        d = copy.deepcopy(dtm); d["id"] = name; d["name"] = desc; d["description"] = desc; d["member_representation"] = member
        d["membership_rules"] = ["Built by the concrete builder; validated by the carrier predicate " + member.rsplit(".", 1)[1] + "::isValid"]; d["supported_operations"] = []
        d["provenance"] = dict(d["provenance"], definition_source="docs/SESSION99_REPORT_T7891_PLUS.md", **PROV); cov["domains"].append(d)
    aid = "concrete-algebra." + simple
    if aid not in have:
        a = copy.deepcopy(atm); a["id"] = aid; a["subfield"] = simple; a["concept"] = simple; a["domain_C"] = name; a["representation_scope"] = desc
        a["implementation_paths"] = [cls + ".java", builder + ".java"]; a["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]
        a["known_limitations"] = ["Only this concrete carrier is implemented, not every structure in its mathematical field.", "Session 99 structural scope: exact finite computations; no physical identification."]
        a["provenance"] = dict(a["provenance"], definition_source="docs/SESSION99_REPORT_T7891_PLUS.md", implementation_source=cls + ".java", **PROV); arecs.append(a)
# Session 99 repairs E24: signature drift of existing records (fold-index-family now consumes the typed CarrierTransitionResult)
with (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").open(encoding="utf-8-sig") as f:
    allrows = {r["id"]: r for r in csv.DictReader(f, delimiter="\t")}
for rec in cov["concepts"]:
    r = allrows.get(rec.get("runtime_operation_id"))
    if r is None or not rec["id"].startswith("concrete-operation."): continue
    if (rec["domain_A"], rec["domain_B"] or "-", rec["domain_C"]) != (r["first"], r["second"], r["result"]):
        rec["domain_A"] = r["first"]; rec["domain_B"] = None if r["second"] == "-" else r["second"]; rec["domain_C"] = r["result"]
        rec["operation_signature"] = r["first"] + (" x " + r["second"] if r["second"] != "-" else "") + " -> " + r["result"]
        rec["representation_scope"] = rec["representation_scope"] + " Session 99 repair E24: input is the typed " + r["first"] + " (no hard-coded point)."
        print("signature repaired", rec["id"])
pos = max(i for i, r in enumerate(cov["concepts"]) if r.get("provenance", {}).get("implemented_by") == "Academia Co-scientist (Session 98)")
cov["concepts"] = cov["concepts"][:pos + 1] + arecs + recs + cov["concepts"][pos + 1:]
for d in cov["domains"]:
    exp = sorted({r["runtime_operation_id"] for r in cov["concepts"] if r.get("runtime_operation_id") and d["id"] in (r["domain_A"], r["domain_B"], r["domain_C"])})
    if set(d.get("supported_operations", [])) != set(exp): d["supported_operations"] = exp
coverage_store.save(cov)
if not recs:   # idempotent rerun: rebuild the list from the committed Session 99 operation records
    tsv += [f"{r['runtime_operation_id']}\t{r['operation_signature']}\t{r['implementation_paths'][0]}" for r in cov["concepts"]
            if r["id"].startswith("concrete-operation.") and r.get("provenance", {}).get("implemented_by") == "Academia Co-scientist (Session 99)"]
(ROOT / "tools/session99/ops99.tsv").write_text("\n".join(tsv) + "\n")
print("records", len(recs), "algebra records", len(arecs), "total", len(cov["concepts"]), "domains", len(cov["domains"]))
