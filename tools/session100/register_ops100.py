#!/usr/bin/env python3
"""Session 100 administrative helper: coverage records for the operations added in Session 100 (CCDRFinitePath occupancy / reset / cascade / P7 descent / A3 / E8 Kac / fermionic / SST-100
ops, the new CompactificationCascadeAlgebra and EquivariantLocalCarrierDescentAlgebra, the new ConstrainedEvolutionSystem ops and the six section 6.5 extensions), read from the runtime-regenerated
groupimp/src/test/resources/mathematics/concrete-catalog.tsv (rows absent from the manifest), copied from the box-fold-occupancy-comparison record (ids, domains, signature, scope and paths
change). The two new algebras get a domain record and a concrete-algebra record copied from GraphHolonomyStar(K). Writes tools/session100/ops100.tsv. Domain participation recomputed.
Administrative only."""
import copy, csv, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
TEST = "groupimp/src/test/java/mathematics/jordan/Session100CriticalDerivationTest.java"
C = "groupimp/src/main/java/algebra/concrete/"; T = "groupimp/src/main/java/mathematics/topology/"; J = "groupimp/src/main/java/mathematics/jordan/"; L = "groupimp/src/main/java/mathematics/linear/"
CCDR = {"fold-occupancy-tensor-v2": T + "OccupancySelectionTheory",
        "fold-selection-subspace": T + "OccupancySelectionTheory",
        "fold-source-frame-selection": T + "OccupancySelectionTheory",
        "fold-selection-codimension": T + "OccupancySelectionTheory",
        "fold-selection-rules": T + "OccupancySelectionTheory",
        "fold-hard-core-test": T + "OccupancySelectionTheory",
        "fold-compactification-amount-v2": T + "OccupancySelectionTheory",
        "fold-metric-reset": T + "OccupancySelectionTheory",
        "fold-first-hit": T + "OccupancySelectionTheory",
        "fold-trigger-reached": T + "OccupancySelectionTheory",
        "fold-product-region": T + "CompactificationCascadeTheory",
        "cascade-capacity-ratio": T + "CompactificationCascadeTheory",
        "cascade-timing-branch": T + "CompactificationCascadeTheory",
        "cascade-burst": T + "CompactificationCascadeTheory",
        "cascade-endpoint": T + "CompactificationCascadeTheory",
        "cascade-direct-vs-burst": T + "CompactificationCascadeTheory",
        "cascade-history": T + "CompactificationCascadeTheory",
        "p7-local-atlas": J + "LocalCarrierDescentTheory",
        "q-invariant-plane-variety": J + "LocalCarrierDescentTheory",
        "q-extension": J + "LocalCarrierDescentTheory",
        "q-fibre-product": J + "LocalCarrierDescentTheory",
        "q-descent-determined": J + "LocalCarrierDescentTheory",
        "p7-path-independence": J + "LocalCarrierDescentTheory",
        "p7-descent": J + "LocalCarrierDescentTheory",
        "a3-selector-theorem": J + "LocalCarrierDescentTheory",
        "e8-kac-scan": J + "E8KacGradings",
        "e8-graded-constituents": J + "E8KacGradings",
        "e8-graded-anomaly": J + "E8KacGradings",
        "fold-kk-action-criterion": T + "FermionicRealizationTheory",
        "fold-fibre-spin-lift": T + "FermionicRealizationTheory",
        "fold-burst-index": T + "FermionicRealizationTheory",
        "p7-fermionic-realization": T + "FermionicRealizationTheory",
        "p7-lorentz-compatibility": T + "FermionicRealizationTheory",
        "fold-cascade-recurrence": T + "CompactificationCascadeTheory",
        "sst100-inputs": J + "Session100Pipeline",
        "sst100-arrow-certificate": J + "Session100Integration",
        "sst100-split-all": J + "Session100Integration",
        "sst100-fixture-gate": J + "Session100Integration",
        "sst100-gate": J + "Session100Integration"}
ALG = {"CascadeHistory": (C + "CompactificationCascadeAlgebra", T + "CompactificationCascadeTheory", "mathematics.topology.CascadeHistory", "CompactificationCascadeAlgebra"),
       "LocalCarrierAtlas": (C + "EquivariantLocalCarrierDescentAlgebra", J + "LocalCarrierDescentTheory", "mathematics.topology.LocalCarrierAtlas", "EquivariantLocalCarrierDescentAlgebra")}
OLD = {"ConstrainedEvolutionSystem": (C + "ConstrainedEvolutionEventAlgebra", T + "S100SystemBridge")}
EXT = {"FiniteCategory": "FiniteCategoryAlgebra", "RootSystem(A-G)": "RootSystemAlgebra", "SpinAtlas(Q)": "SpinGeometryAlgebra", "MatrixLie(Q)": "MatrixLieRepresentationAlgebra",
       "FiniteDiracModuli(Q(i))": "FiniteDiracModuliAlgebra", "LocalBRSTComplex(Q)": "LocalBRSTCohomologyAlgebra"}
PROV = dict(date="2026-12-21", implemented_by="Academia Co-scientist (Session 100)", generated_by_model="Opus 5.5")
cov = coverage_store.load(); have = {r["id"] for r in cov["concepts"]}
with (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").open(encoding="utf-8-sig") as f:
    rows = [r for r in csv.DictReader(f, delimiter="\t") if "concrete-operation." + r["id"] not in have]
def impl(alg, n):
    if alg == "CCDRFinitePath": return CCDR[n], C + "CCDRFinitePathSession100Operations.java"
    if alg in ALG: return ALG[alg][1], ALG[alg][0] + ".java"
    if alg in OLD: return OLD[alg][1], OLD[alg][0] + ".java"
    if alg in EXT: return C + "CCDRFinitePathSession100Operations", C + EXT[alg] + ".java"
    raise SystemExit("unexpected new op " + alg + "." + n)
tmpl = next(r for r in cov["concepts"] if r["id"] == "concrete-operation.CCDRFinitePath.box-fold-occupancy-comparison")
recs, tsv = [], ["# op id\tsignature\timplementation"]
for r in rows:
    alg, n = r["id"].split(".", 1) if not r["id"].startswith(tuple(a + "." for a in list(ALG) + list(OLD) + list(EXT))) else next((a, r["id"][len(a) + 1:]) for a in list(ALG) + list(OLD) + list(EXT) if r["id"].startswith(a + "."))
    src, reg = impl(alg, n); src += ".java"; o = copy.deepcopy(tmpl)
    o["id"] = "concrete-operation." + r["id"]; o["concept"] = r["id"]; o["runtime_operation_id"] = r["id"]; o["legacy_operation_name"] = r["alias"]; o["legacy_operation_interface"] = r["interface"]
    o["domain_A"] = r["first"]; o["domain_B"] = None if r["second"] == "-" else r["second"]; o["domain_C"] = r["result"]; o["arity"] = 1 if r["second"] == "-" else 2
    o["operation_signature"] = r["first"] + (" x " + r["second"] if r["second"] != "-" else "") + " -> " + r["result"]
    o["scalar_or_flat"] = r["semantics"]; o["total_or_partial"] = r["partiality"]
    o["framework_mapping"] = r["interface"] + " installed in the original Algebra registry; invoked by IAlgebraItem and AlgebraFlow."
    o["representation_scope"] = "Session 100 (T8061-T8230) operation " + r["id"] + ": result " + r["result"] + " built by " + src.rsplit("/", 1)[1][:-5] + "; exact finite computation over Q (or the stated field); structural, no physical claim."
    o["required_invariants"] = tmpl["required_invariants"][:3] + ["Typed result with provenance and SHA-256 result hash where certified; output type checked against session100-typed-graph.tsv for graph nodes (S100 section 6)."]
    o["implementation_paths"] = sorted({C + "CCDRFinitePathAlgebra.java" if alg == "CCDRFinitePath" else reg, reg, src})
    o["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]; o["provenance"] = dict(o["provenance"], **PROV)
    recs.append(o); tsv.append(f"{r['id']}\t{o['operation_signature']}\t{src}")
dtm = next(d for d in cov["domains"] if d["id"] == "GraphHolonomyStar(K)"); atm = next(r for r in cov["concepts"] if r["id"] == "concrete-algebra.GraphHolonomyStarAlgebra")
dom_ids = {d["id"] for d in cov["domains"]}; arecs = []
for name, (cls, builder, member, simple) in ALG.items():
    desc = {"CascadeHistory": "Typed compactification cascade histories (ordered fold events, each referencing its reset / capacity result hashes; identity-on-objects composition, additive q_eff, unique burst decomposition): capacity ratio, timing trichotomy, burst word, endpoint and compression checks", "LocalCarrierAtlas": "Typed local carrier atlases of the P7 complexes (vertices, local fibres, overlaps, transport maps; no stored Q): invariant-plane variety, Q extension / fibre product, path independence, descent existence / uniqueness / obstruction"}[name]
    if name not in dom_ids:
        d = copy.deepcopy(dtm); d["id"] = name; d["name"] = desc; d["description"] = desc; d["member_representation"] = member
        d["membership_rules"] = ["Built by the concrete builder; validated by the carrier predicate " + member.rsplit(".", 1)[1] + "::isValid"]; d["supported_operations"] = []
        d["provenance"] = dict(d["provenance"], definition_source="docs/SESSION100_REPORT_T8061_PLUS.md", **PROV); cov["domains"].append(d)
    aid = "concrete-algebra." + simple
    if aid not in have:
        a = copy.deepcopy(atm); a["id"] = aid; a["subfield"] = simple; a["concept"] = simple; a["domain_C"] = name; a["representation_scope"] = desc
        a["implementation_paths"] = [cls + ".java", builder + ".java"]; a["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]
        a["known_limitations"] = ["Only this concrete carrier is implemented, not every structure in its mathematical field.", "Session 100 structural scope: exact finite computations; no physical identification."]
        a["provenance"] = dict(a["provenance"], definition_source="docs/SESSION100_REPORT_T8061_PLUS.md", implementation_source=cls + ".java", **PROV); arecs.append(a)
pos = max(i for i, r in enumerate(cov["concepts"]) if r.get("provenance", {}).get("implemented_by") == "Academia Co-scientist (Session 99)")
cov["concepts"] = cov["concepts"][:pos + 1] + arecs + recs + cov["concepts"][pos + 1:]
for d in cov["domains"]:
    exp = sorted({r["runtime_operation_id"] for r in cov["concepts"] if r.get("runtime_operation_id") and d["id"] in (r["domain_A"], r["domain_B"], r["domain_C"])})
    if set(d.get("supported_operations", [])) != set(exp): d["supported_operations"] = exp
coverage_store.save(cov)
if not recs:   # idempotent rerun: rebuild the list from the committed Session 100 operation records
    tsv += [f"{r['runtime_operation_id']}\t{r['operation_signature']}\t{r['implementation_paths'][0]}" for r in cov["concepts"]
            if r["id"].startswith("concrete-operation.") and r.get("provenance", {}).get("implemented_by") == "Academia Co-scientist (Session 100)"]
(ROOT / "tools/session100/ops100.tsv").write_text("\n".join(tsv) + "\n")
print("records", len(recs), "algebra records", len(arecs), "total", len(cov["concepts"]), "domains", len(cov["domains"]))
