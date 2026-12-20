#!/usr/bin/env python3
"""Session 96 administrative helper: coverage records for the CCDRFinitePath operations added in Session 96, read from the runtime-regenerated
groupimp/src/test/resources/mathematics/concrete-catalog.tsv (rows absent from the manifest), copied from the box-fold-occupancy-comparison record (ids, domains,
signature, scope and paths change). Writes tools/session96/ops96.tsv (op id, signature, implementation). Domain participation recomputed. Administrative only."""
import copy, csv, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
TEST = "groupimp/src/test/java/mathematics/jordan/Session96CriticalDerivationTest.java"
IMPL = {"fold-occupancy-tensor": "OccupancyTensor", "fold-rayleigh-certificate": "OccupancyTensor", "fold-direction-line": "OccupancyTensor", "fold-direction-certificate": "FoldDirection",
        "fold-occupancy-96": "Session96Fold", "fold-projection-96": "Session96Fold", "fold-rayleigh-96": "Session96Fold", "fold-stability-96": "Session96Fold", "fold-cascade-96": "Session96Fold",
        "fold-transition-96": "Session96Fold", "q-generator-96": "Session96Q", "q-gluing-96": "Session96Q", "a3-kempf-96": "Session96Kempf", "comparator-cc08-96": "Session96Comparator",
        "comparator-ccm07-96": "Session96Comparator", "comparator-native-96": "Session96Comparator", "fold-chirality-96": "Session96Chirality", "e8-support-enumerate": "Session96E8",
        "e8-support-independent": "Session96E8", "e8-vinberg-carrier": "Session96E8", "provenance-96": "Session96Terminal", "gate-96": "Session96Terminal", "diagram-96": "Session96Terminal",
        "export-session96": "Session96Terminal"}
BOX = {"fold-coarea-law": "exact coarea quotient ratio of chi for the fold along an axis under the content-preserved (0) or fixed-density (1) convention",
       "fold-occupancy-moment": "centred second-moment tensor diag(V l_a^2 / 12) of the uniform box"}
cov = coverage_store.load(); have = {r["id"] for r in cov["concepts"]}
with (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").open(encoding="utf-8-sig") as f:
    rows = [r for r in csv.DictReader(f, delimiter="\t") if r["id"].startswith("CCDRFinitePath.") and "concrete-operation." + r["id"] not in have]
tmpl = next(r for r in cov["concepts"] if r["id"] == "concrete-operation.CCDRFinitePath.box-fold-occupancy-comparison")
recs, tsv = [], ["# op id\tsignature\timplementation"]
for r in rows:
    n = r["id"].split(".", 1)[1]; o = copy.deepcopy(tmpl)
    o["id"] = "concrete-operation." + r["id"]; o["concept"] = r["id"]; o["runtime_operation_id"] = r["id"]; o["legacy_operation_name"] = r["alias"]; o["legacy_operation_interface"] = r["interface"]
    o["domain_A"] = r["first"]; o["domain_B"] = None if r["second"] == "-" else r["second"]; o["domain_C"] = r["result"]; o["arity"] = 1 if r["second"] == "-" else 2
    o["operation_signature"] = r["first"] + (" x " + r["second"] if r["second"] != "-" else "") + " -> " + r["result"]
    o["scalar_or_flat"] = r["semantics"]; o["total_or_partial"] = r["partiality"]
    o["framework_mapping"] = r["interface"] + " installed in the original Algebra registry; invoked by IAlgebraItem and AlgebraFlow."
    if n in BOX:
        src = "groupimp/src/main/java/mathematics/topology/CCDRBoxFoldGeometry.java"
        o["representation_scope"] = "Session 96 (Rule 146) box carrier operation: " + BOX[n] + "; native operation " + r["id"]
    else:
        src = "groupimp/src/main/java/mathematics/jordan/" + IMPL[n] + ".java"
        o["representation_scope"] = ("Session 96 (T7381-T7550) " + ("carrier operation on " + IMPL[n] if IMPL[n] in ("OccupancyTensor", "FoldDirection") else "certified-row operation (rows begin with the task number)")
                                     + "; exact finite computation; no physical claim; native operation " + r["id"])
    o["required_invariants"] = tmpl["required_invariants"][:3] + ["Rows are typed results of the registered operation; verdicts read them only through the MathTool flow (Rule 146)."]
    o["implementation_paths"] = ["groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java", "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession96Operations.java", src]
    o["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]; o["provenance"] = dict(o["provenance"], date="2026-12-20", implemented_by="Academia Co-scientist (Session 96)", generated_by_model="Opus 5.5")
    recs.append(o); tsv.append(f"{r['id']}\t{o['operation_signature']}\t{src}")
pos = next(i for i, r in enumerate(cov["concepts"]) if r["id"] == "concrete-operation.CCDRFinitePath.export-session95")
cov["concepts"] = cov["concepts"][:pos + 1] + recs + cov["concepts"][pos + 1:]
for d in cov["domains"]:
    exp = sorted({r["runtime_operation_id"] for r in cov["concepts"] if r.get("runtime_operation_id") and d["id"] in (r["domain_A"], r["domain_B"], r["domain_C"])})
    if set(d.get("supported_operations", [])) != set(exp): d["supported_operations"] = exp
coverage_store.save(cov)
(ROOT / "tools/session96/ops96.tsv").write_text("\n".join(tsv) + "\n")
print("records", len(recs), "total", len(cov["concepts"]))
