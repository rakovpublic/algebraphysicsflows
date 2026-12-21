#!/usr/bin/env python3
"""Session 98 administrative helper: coverage records for the operations added in Session 98 (28 CCDRFinitePath ops, the four new algebras of AD-194 and the six in-place
extensions), read from the runtime-regenerated groupimp/src/test/resources/mathematics/concrete-catalog.tsv (rows absent from the manifest), copied from the
box-fold-occupancy-comparison record (ids, domains, signature, scope and paths change). The four new algebras get a domain record and a concrete-algebra record copied from
GraphHolonomyStar(K). Writes tools/session98/ops98.tsv (op id, signature, implementation). Domain participation recomputed. Administrative only."""
import copy, csv, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
TEST = "groupimp/src/test/java/mathematics/jordan/Session98CriticalDerivationTest.java"
C = "groupimp/src/main/java/algebra/concrete/"; T = "groupimp/src/main/java/mathematics/topology/"; J = "groupimp/src/main/java/mathematics/jordan/"; L = "groupimp/src/main/java/mathematics/linear/"
CCDR = {"fold-bifurcation-adm": T + "CompactificationRankTheory", "fold-bifurcation-occupancy": T + "OccupancyHessianAnalysis", "fold-bifurcation-cluster": L + "EquivariantBifurcationTheory",
        "fold-rank-theorem": T + "CompactificationRankTheory", "fold-kk-reduce": T + "KaluzaKleinReduction", "fold-nu-bridge": T + "RunningVacuumBridge", "fold-cascade-recurrence": T + "CascadeRecurrence",
        "sm-deformation-comparator": L + "SpectralTripleDeformationTheory", "sm-deformation-native": L + "SpectralTripleDeformationTheory", "q-extension-uniqueness": L + "SpectralTripleDeformationTheory",
        "q-shared-vertex-morphism": J + "QStarStructureAnalysis", "q-groupoid-holonomy": J + "QStarStructureAnalysis", "a3-star71-analysis": J + "QStarStructureAnalysis", "a3-native-selector": J + "QStarStructureAnalysis",
        "a3-finite-map": J + "QStarStructureAnalysis", "e8-carrier-subalgebra": J + "ExceptionalLieAlgorithms", "e8-carrier-branching": J + "ExceptionalLieAlgorithms", "e8-g0-conjugacy": J + "ExceptionalLieAlgorithms",
        "e8-sm-chain": J + "ExceptionalLieAlgorithms", "fold-index-free-quotient": T + "EquivariantIndexTheory", "fold-index-boundary": T + "EquivariantIndexTheory", "fold-index-family": T + "EquivariantIndexTheory",
        "sm-anomaly-derived": T + "EquivariantIndexTheory", "sst98-inputs": J + "Session98Pipeline", "sst98-arrow-certificate": J + "Session98Integration", "sst98-split-all": J + "Session98Integration",
        "sst98-fixture-gate": J + "Session98Integration", "sst98-gate": J + "Session98Integration"}
ALG = {"EquivariantBifurcation(Q)": (C + "EquivariantBifurcationAlgebra", L + "EquivariantBifurcationTheory", "mathematics.linear.EquivariantOperatorFamily", "EquivariantBifurcationAlgebra"),
       "SpectralTripleDeformation(Q)": (C + "SpectralTripleDeformationAlgebra", L + "SpectralTripleDeformationTheory", "mathematics.linear.DeformationProblem", "SpectralTripleDeformationAlgebra"),
       "ExceptionalLieRepresentation(Q)": (C + "ExceptionalLieRepresentationAlgebra", J + "ExceptionalLieAlgorithms", "mathematics.jordan.ExceptionalLieData", "ExceptionalLieRepresentationAlgebra"),
       "EquivariantIndex(Q)": (C + "EquivariantIndexAlgebra", T + "EquivariantIndexTheory", "mathematics.topology.IndexProblem", "EquivariantIndexAlgebra")}
EXT = {"ReductiveIncidenceInvariant(Q)": "ReductiveIncidenceInvariantAlgebra", "TannakianReconstruction(Q(i))": "TannakianReconstructionAlgebra", "MatrixLie(Q)": "MatrixLieRepresentationAlgebra",
       "FiniteDiracModuli(Q(i))": "FiniteDiracModuliAlgebra", "SpinAtlas(Q)": "SpinGeometryAlgebra", "LocalBRSTComplex(Q)": "LocalBRSTCohomologyAlgebra"}
PROV = dict(date="2026-12-21", implemented_by="Academia Co-scientist (Session 98)", generated_by_model="Opus 5.5")
cov = coverage_store.load(); have = {r["id"] for r in cov["concepts"]}
with (ROOT / "groupimp/src/test/resources/mathematics/concrete-catalog.tsv").open(encoding="utf-8-sig") as f:
    rows = [r for r in csv.DictReader(f, delimiter="\t") if "concrete-operation." + r["id"] not in have]
def impl(alg, n):
    if alg == "CCDRFinitePath": return CCDR[n], C + "CCDRFinitePathSession98Operations.java"
    if alg in ALG: return ALG[alg][1], ALG[alg][0] + ".java"
    if alg in EXT: return J + "AlgebraExtensionScopes", C + EXT[alg] + ".java"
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
    o["representation_scope"] = "Session 98 (T7721-T7890) operation " + r["id"] + ": result " + r["result"] + " built by " + src.rsplit("/", 1)[1][:-5] + "; exact finite computation over Q (or the stated field); structural, no physical claim."
    o["required_invariants"] = tmpl["required_invariants"][:3] + ["Typed result with provenance and SHA-256 result hash where certified; output type checked against session98-typed-graph.tsv for graph nodes (S98 section 6)."]
    o["implementation_paths"] = sorted({C + "CCDRFinitePathAlgebra.java" if alg == "CCDRFinitePath" else reg, reg, src})
    o["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]; o["provenance"] = dict(o["provenance"], **PROV)
    recs.append(o); tsv.append(f"{r['id']}\t{o['operation_signature']}\t{src}")
dtm = next(d for d in cov["domains"] if d["id"] == "GraphHolonomyStar(K)"); atm = next(r for r in cov["concepts"] if r["id"] == "concrete-algebra.GraphHolonomyStarAlgebra")
dom_ids = {d["id"] for d in cov["domains"]}; arecs = []
for name, (cls, builder, member, simple) in ALG.items():
    desc = {"EquivariantBifurcation(Q)": "Polynomial families of exact G-equivariant operators between finite-group representations (Gram matrix with provenance): spectral flow, Morse index, isotypic/isotropy data, Lyapunov-Schmidt and equivariant branching on declared equation families",
            "SpectralTripleDeformation(Q)": "Finite real spectral-triple deformation problems (A, H, D, J, Gamma): D-moduli complex, Hochschild HH^1/HH^2, representation H^1, trace-form separability; Q-carrier deformation NOT_DEFINED",
            "ExceptionalLieRepresentation(Q)": "Finite-type Cartan data (G2, F4, E8) with positive roots and the S94 integral E8 bracket: Jacobi certificate, Weyl dimension, Freudenthal multiplicities, E8 carrier subalgebras, branching and bounded G_0 classification",
            "EquivariantIndex(Q)": "Declared finite spectral geometries (oriented cell complexes, D = d + d^T, chirality) with certified finite actions and declared boundaries: Dirac index, equivariant index and Lefschetz localisation, eta / boundary correction"}[name]
    if name not in dom_ids:
        d = copy.deepcopy(dtm); d["id"] = name; d["name"] = desc; d["description"] = desc; d["member_representation"] = member
        d["membership_rules"] = ["Built by the concrete builder; validated by the carrier predicate " + member.rsplit(".", 1)[1] + "::isValid"]; d["supported_operations"] = []
        d["provenance"] = dict(d["provenance"], definition_source="docs/SESSION98_REPORT.md", **PROV); cov["domains"].append(d)
    aid = "concrete-algebra." + simple
    if aid not in have:
        a = copy.deepcopy(atm); a["id"] = aid; a["subfield"] = simple; a["concept"] = simple; a["domain_C"] = name; a["representation_scope"] = desc
        a["implementation_paths"] = [cls + ".java", builder + ".java"]; a["tests"] = ["groupimp/src/test/java/mathematics/ConcreteAlgebrasTest.java", TEST]
        a["known_limitations"] = ["Only this concrete carrier is implemented, not every structure in its mathematical field.", "Session 98 structural scope: exact finite computations; no physical identification."]
        a["provenance"] = dict(a["provenance"], definition_source="docs/SESSION98_REPORT.md", implementation_source=cls + ".java", **PROV); arecs.append(a)
pos = max(i for i, r in enumerate(cov["concepts"]) if r.get("provenance", {}).get("implemented_by") == "Academia Co-scientist (Session 97)")
cov["concepts"] = cov["concepts"][:pos + 1] + arecs + recs + cov["concepts"][pos + 1:]
for d in cov["domains"]:
    exp = sorted({r["runtime_operation_id"] for r in cov["concepts"] if r.get("runtime_operation_id") and d["id"] in (r["domain_A"], r["domain_B"], r["domain_C"])})
    if set(d.get("supported_operations", [])) != set(exp): d["supported_operations"] = exp
coverage_store.save(cov)
(ROOT / "tools/session98/ops98.tsv").write_text("\n".join(tsv) + "\n")
print("records", len(recs), "algebra records", len(arecs), "total", len(cov["concepts"]), "domains", len(cov["domains"]))
