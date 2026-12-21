#!/usr/bin/env python3
"""Session 97 administrative helper: coverage records for the operations added in Session 97 (CCDRFinitePath, GraphHolonomyStar(K), ReductiveIncidenceInvariant(Q)), read from the
runtime-regenerated groupimp/src/test/resources/mathematics/concrete-catalog.tsv (rows absent from the manifest), copied from the box-fold-occupancy-comparison record (ids, domains,
signature, scope and paths change). Writes tools/session97/ops97.tsv (op id, signature, implementation). Domain participation recomputed. Administrative only."""
import copy, csv, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
TEST = "groupimp/src/test/java/mathematics/jordan/Session97CriticalDerivationTest.java"
T = "groupimp/src/main/java/mathematics/topology/"; J = "groupimp/src/main/java/mathematics/jordan/"
IMPL = {"fold-chi-dimension": T + "ChiDimensionAnalysis", "fold-occupancy-branch": T + "OccupancyBranchAnalysis", "fold-weyl-eb-split": T + "WeylFrameDecomposition",
        "fold-kasner-classify": T + "KasnerBianchiModel", "fold-tidal-operator": T + "KasnerBianchiModel", "fold-bianchi1-flow": T + "KasnerBianchiModel", "fold-sign-reconcile": T + "KasnerBianchiModel",
        "fold-trigger-predicate": T + "KasnerBianchiModel", "fold-instability-eigenspace": T + "ModeDirectionAnalysis", "fold-dynamics-theorem": T + "ModeDirectionAnalysis",
        "fold-quotient-rank-q": T + "ConvexQuotientGeometry", "fold-polytope-quotient": T + "ConvexQuotientGeometry", "fold-ellipsoid-projection-q": T + "ConvexQuotientGeometry",
        "fold-event-rank": T + "FoldEventRankAnalysis", "fold-direct-vs-sequential": T + "FoldEventRankAnalysis", "fold-avalanche": T + "FoldEventRankAnalysis",
        "q-transport-census": J + "ProjectorTransportDescent", "q-intercomponent-probe": J + "ProjectorTransportDescent", "q-kato-transport": J + "ProjectorTransportDescent", "q-descent-object": J + "ProjectorTransportDescent",
        "a3-selection-audit": J + "SubspaceConfigurationStability", "a3-mumford-certificate": J + "SubspaceConfigurationStability", "a3-hn-filtration": J + "SubspaceConfigurationStability",
        "e8-carrier-closure": J + "VinbergCarrierBuilder", "sst97-arrow-certificate": J + "Session97Integration", "sst97-gate": J + "Session97Integration"}
REG = {"CCDRFinitePath": "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession97Operations.java", "GraphHolonomyStar(K)": "groupimp/src/main/java/algebra/concrete/GraphHolonomyStarAlgebra.java",
       "ReductiveIncidenceInvariant(Q)": "groupimp/src/main/java/algebra/concrete/ReductiveIncidenceInvariantAlgebra.java"}
cov = coverage_store.load(); have = {r["id"] for r in cov["concepts"]}
with (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").open(encoding="utf-8-sig") as f:
    rows = [r for r in csv.DictReader(f, delimiter="\t") if r["id"].split(".", 1)[1] in IMPL and "concrete-operation." + r["id"] not in have]
tmpl = next(r for r in cov["concepts"] if r["id"] == "concrete-operation.CCDRFinitePath.box-fold-occupancy-comparison")
recs, tsv = [], ["# op id\tsignature\timplementation"]
for r in rows:
    alg, n = r["id"].split(".", 1); o = copy.deepcopy(tmpl)
    o["id"] = "concrete-operation." + r["id"]; o["concept"] = r["id"]; o["runtime_operation_id"] = r["id"]; o["legacy_operation_name"] = r["alias"]; o["legacy_operation_interface"] = r["interface"]
    o["domain_A"] = r["first"]; o["domain_B"] = None if r["second"] == "-" else r["second"]; o["domain_C"] = r["result"]; o["arity"] = 1 if r["second"] == "-" else 2
    o["operation_signature"] = r["first"] + (" x " + r["second"] if r["second"] != "-" else "") + " -> " + r["result"]
    o["scalar_or_flat"] = r["semantics"]; o["total_or_partial"] = r["partiality"]
    o["framework_mapping"] = r["interface"] + " installed in the original Algebra registry; invoked by IAlgebraItem and AlgebraFlow."
    src = IMPL[n] + ".java"
    o["representation_scope"] = "Session 97 (T7551-T7720) typed-result operation: returns the immutable typed result " + r["result"] + " built by " + IMPL[n].rsplit("/", 1)[1] + "; exact finite computation; no physical claim; native operation " + r["id"]
    o["required_invariants"] = tmpl["required_invariants"][:3] + ["Typed result with provenance; carrier predicate is the result's own validity check; output type checked against session97-typed-graph.tsv (S97 section 6)."]
    o["implementation_paths"] = ["groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java", REG[alg], src]
    o["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]; o["provenance"] = dict(o["provenance"], date="2026-12-20", implemented_by="Academia Co-scientist (Session 97)", generated_by_model="Opus 5.5")
    recs.append(o); tsv.append(f"{r['id']}\t{o['operation_signature']}\t{src}")
pos = next(i for i, r in enumerate(cov["concepts"]) if r["id"] == "concrete-operation.CCDRFinitePath.export-session96")
cov["concepts"] = cov["concepts"][:pos + 1] + recs + cov["concepts"][pos + 1:]
for d in cov["domains"]:
    exp = sorted({r["runtime_operation_id"] for r in cov["concepts"] if r.get("runtime_operation_id") and d["id"] in (r["domain_A"], r["domain_B"], r["domain_C"])})
    if set(d.get("supported_operations", [])) != set(exp): d["supported_operations"] = exp
coverage_store.save(cov)
(ROOT / "tools/session97/ops97.tsv").write_text("\n".join(tsv) + "\n")
print("records", len(recs), "total", len(cov["concepts"]))
