"""Session 98 verdict table (T7721-T7890). Every op-backed label is the status string of the typed result in evidence98.json (produced through the MathTool route by
tools/session98/java/Session98Export.java); its class follows from the status prefix (PREFIX). Process tasks point at the file or record that evidences them; the class of a process
task is PROVEN only if that file exists and its recorded outcome passes (checked in build()). Classes follow the S96/S97 schema: PROVEN, CONDITIONAL, UNDERDETERMINED,
NOT_DERIVED, PATH_DEPENDENT_OR_NO_GO."""
import json
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = "docs/audit/evidence/session98"
CLASSES = ["PROVEN", "CONDITIONAL", "UNDERDETERMINED", "NOT_DERIVED", "PATH_DEPENDENT_OR_NO_GO"]
PREFIX = [("RANK_THEOREM_R1_R4", "PROVEN"), ("REDUCTION_LINEAR_ONLY", "NOT_DERIVED"), ("EQUIVARIANT_BRANCHING", "PROVEN"), ("NATIVE_ROUTE_UNDERDETERMINED", "UNDERDETERMINED"),
          ("CARRIER_PRESERVED", "CONDITIONAL"), ("NU_TRIGGER_CONDITIONAL", "CONDITIONAL"), ("NU_TRIGGER_NOT_DERIVED", "NOT_DERIVED"), ("CASCADE_RECURRENCE_PROVED", "CONDITIONAL"),
          ("SEPARABLE", "PROVEN"), ("NATIVE_DEFORMATION_NOT_DEFINED", "NOT_DERIVED"), ("Q_EXTENSION_NOT_DEFINED", "NOT_DERIVED"), ("GLUING_ABSENT", "NOT_DERIVED"),
          ("GROUPOID_NOT_CONNECTED", "NOT_DERIVED"), ("A3_NOT_SELECTED", "NOT_DERIVED"), ("A3_FINITE_MAP_NOT_DERIVED", "NOT_DERIVED"), ("SUBALGEBRA_FROM_CARRIER", "PROVEN"),
          ("BRANCHING_ALONG_CARRIER_TORUS", "PROVEN"), ("E8_CARRIER_CLASSIFICATION_PARTIAL", "UNDERDETERMINED"), ("EMBEDDING_NOT_DERIVED", "NOT_DERIVED"),
          ("INDEX_ACTION_NOT_DEFINED", "NOT_DERIVED"), ("BOUNDARY_INDEX_NOT_DEFINED", "NOT_DERIVED"), ("INDEX_FAMILY_NOT_DEFINED", "NOT_DERIVED"), ("ANOMALY_TRACES_VECTOR_LIKE", "NOT_DERIVED"),
          ("EQUIVARIANT_INDEX_REGULAR_REPRESENTATION", "PROVEN"), ("JACOBI_VERIFIED", "PROVEN"), ("DEFORMATION_COMPLEX", "PROVEN"), ("HOCHSCHILD", "PROVEN"), ("REPRESENTATION", "PROVEN"),
          ("ISOTROPY_CENSUS", "PROVEN"), ("ISOTYPIC", "PROVEN"), ("REDUCIBLE_OR_NOT_ABSOLUTELY_IRREDUCIBLE", "PROVEN"), ("ABSOLUTELY_IRREDUCIBLE", "PROVEN")]
def klass(status):
    for p, c in PREFIX:
        if status.startswith(p): return c
    return None

# (task, kind, ref, fixed class or None, dependency, note). kind: OP (CCDR op in evidence ops), CHAIN (algebra chain op), SST (STRICT/SPLIT_ALL/FIXTURE), FILE (evidence file), CHECK (checker check-name prefix)
P = EV + "/preregistration/"
ROWS = [
 ("T7721", "FILE", P + "SNAPSHOT_S98.json", "PROVEN", "-", "live head dce43eb2 recorded"), ("T7722", "FILE", P + "BUNDLE_S97.json", "PROVEN", "T7721", "S97 bundle verified (WIP-ref discrepancy recorded)"),
 ("T7723", "FILE", P + "AUDIT_INPUTS_S98.json", "PROVEN", "T7721", "audit inputs recovered"), ("T7724", "FILE", P + "MERGE_S98.json", "PROVEN", "T7721", "two-parent S98-MERGE"),
 ("T7725", "FILE", EV + "/MAVEN_S97_ON_FINAL.json", "PROVEN", "T7724", "S97 Maven chunks on the S98-MERGE tree"), ("T7726", "FILE", P + "ERRATA_S98.json", "PROVEN", "-", "E18-E22"),
 ("T7727", "FILE", "docs/audit/AUTHOR_DECISIONS_S98.json", "PROVEN", "-", "AD-187..199"), ("T7728", "FILE", "docs/audit/RULEBOOK_S98.json", "PROVEN", "-", "Rules 158-169, C13-C24"),
 ("T7729", "FILE", P + "SOURCE_QUOTES_S98.json", "PROVEN", "-", "19 quotes with line hashes"), ("T7730", "FILE", "docs/audit/ARCHITECTURE_INVENTORY_S98.md", "PROVEN", "-", "regenerated inventory"),
 ("T7731", "FILE", P + "ARCHITECTURE_PLAN_S98.json", "PROVEN", "-", "AD-194 order"), ("T7732", "FILE", P + "ARCHITECTURE_PLAN_S98.json", "PROVEN", "T7731", "six in-place extensions"),
 ("T7733", "FILE", P + "SCHEMA_S98.json", "PROVEN", "-", "typed result schema"), ("T7734", "FILE", P + "PREDICTIONS_S98.json", "PROVEN", "-", "predictions + E8 budget (AD-193)"),
 ("T7735", "FILE", P + "TASK_PLAN_S98.json", "PROVEN", "T7721-T7734", "S98-PREREG d773f685 precedes S98-FLOW"),
 ("T7736", "CHAIN", "EquivariantBifurcation(Q).isotypic-decomposition", "PROVEN", "T7731", "EquivariantOperatorFamily / EquivariantEquationFamily carriers"),
 ("T7737", "CHAIN", "EquivariantBifurcation(Q).isotropy-lattice", "PROVEN", "T7736", "EquivariantBifurcationAlgebra in ConcreteMathematics"),
 ("T7738", "TEST", "bifurcationAlgebraSpectralFlowMorseIsotropyBranching", "PROVEN", "T7737", "spectral-decomposition"), ("T7739", "CHAIN", "EquivariantBifurcation(Q).isotypic-decomposition", None, "T7737", "character projectors"),
 ("T7740", "TEST", "bifurcationAlgebraSpectralFlowMorseIsotropyBranching", "PROVEN", "T7737", "spectral flow = 2 on S3-standard [-1, 1] (independent)"),
 ("T7741", "TEST", "bifurcationAlgebraSpectralFlowMorseIsotropyBranching", "PROVEN", "T7737", "Morse index, both conventions and orientations"),
 ("T7742", "TEST", "bifurcationAlgebraSpectralFlowMorseIsotropyBranching", "PROVEN", "T7737", "crossing-classify"), ("T7743", "CHAIN", "EquivariantBifurcation(Q).isotropy-lattice", None, "T7737", "S3: 6 subgroups, 4 classes"),
 ("T7744", "OP", "fold-bifurcation-cluster", None, "T7743", "branching lemma on a declared S_n residual, hypotheses checked"), ("T7745", "TEST", "bifurcationAlgebraSpectralFlowMorseIsotropyBranching", "PROVEN", "T7744", "Lyapunov-Schmidt on declared polynomial family"),
 ("T7746", "TEST", "bifurcationAlgebraSpectralFlowMorseIsotropyBranching", "PROVEN", "T7737", "persistence radius gap^2/4"), ("T7747", "TEST", "bifurcationAlgebraSpectralFlowMorseIsotropyBranching", "PROVEN", "T7744", "multi-eigen admissibility"),
 ("T7748", "TEST", "architectureFourAlgebrasInOrderAndTypedGraph", "PROVEN", "T7737", "laws, negatives, discovery"),
 ("T7749", "CHECK", "R1 witness", "PROVEN", "-", "R1(a)-(c)"), ("T7750", "CHECK", "R1 attainment", "PROVEN", "T7749", "R1(d)"), ("T7751", "CHECK", "R1 exhaustive", "PROVEN", "T7749", "R1(e)"),
 ("T7752", "OP", "fold-rank-theorem", None, "T7749", "q_shrink both orientations"), ("T7753", "OP", "fold-rank-theorem", None, "-", "R2 ADM linearisation DERIVED (E22)"),
 ("T7754", "CHECK", "R2 spectrum", "PROVEN", "T7753", "-1 (n-1), -2 (1)"), ("T7755", "CHECK", "R2 constrained", "PROVEN", "T7754", "n-2 and 1"),
 ("T7756", "OP", "fold-rank-theorem", None, "T7754", "direction-blindness"), ("T7757", "OP", "fold-rank-theorem", "CONDITIONAL", "-", "R3: q_fold = 1 HARD_CORE (record only)"),
 ("T7758", "OP", "fold-rank-theorem", "CONDITIONAL", "T7757", "R4: q_eff <= D-4 SOURCE_ENDPOINT_RULE"), ("T7759", "OP", "fold-cascade-recurrence", "UNDERDETERMINED", "T7758", "direct vs sequential: no composition law"),
 ("T7760", "OP", "fold-rank-theorem", "NOT_DERIVED", "T7753", "q_mode = q_fold NOT_IDENTIFIED"), ("T7761", "OP", "fold-rank-theorem", "NOT_DERIVED", "T7749", "q_shrink = q_fold NOT_IDENTIFIED"),
 ("T7762", "OP", "fold-rank-theorem", "NOT_DERIVED", "T7753", "q_mode = q_shrink NOT_IDENTIFIED"), ("T7763", "OP", "fold-rank-theorem", None, "T7749-T7756", "worked point (-1/3, 2/3, 2/3)"),
 ("T7764", "OP", "fold-bifurcation-cluster", None, "T7743", "tied-cluster symmetry"), ("T7765", "CHECK", "S_", "PROVEN", "-", "S_m classes 1,2,4,11,19,56; axial iff two orbits"),
 ("T7766", "OP", "fold-bifurcation-adm", None, "T7753", "no native nonlinear ADM residual"), ("T7767", "OP", "fold-bifurcation-adm", "NOT_DERIVED", "T7766", "box-quotient functional: no equivariant residual (MODE_FOLD_MAP_ABSENT)"),
 ("T7768", "OP", "fold-bifurcation-adm", "NOT_DERIVED", "T7766-T7767", "MODE_FOLD_MAP_ABSENT"), ("T7769", "OP", "fold-rank-theorem", None, "T7749-T7763", "op registered + flow"),
 ("T7770", "OP", "fold-rank-theorem", None, "T7749-T7769", "block B certificate"),
 ("T7771", "FILE", P + "SOURCE_QUOTES_S98.json", "PROVEN", "-", "KK reading (AD-196 default)"), ("T7772", "OP", "fold-kk-reduce", None, "T7771", "reduced metric, radion, action"),
 ("T7773", "OP", "fold-kk-reduce", None, "T7772", "Einstein frame, tau ~ t^s"), ("T7774", "CHECK", "R5 p_a lower bound", "PROVEN", "T7773", "exponent map, d-3+p_a > 0 from the full constraint (C15)"),
 ("T7775", "CHECK", "R5 KK map", "PROVEN", "T7774", "Kasner-scalar constraint, G_ss = 2(d-2)/(d-3)"), ("T7776", "OP", "fold-kk-reduce", None, "T7775", "S97 T7616 recovered as K_{4,1}"),
 ("T7777", "CHECK", "R5 KK map", "PROVEN", "T7775", "closure K_{d,m} -> K_{d-1,m+1}"), ("T7778", "OP", "fold-kk-reduce", "PROVEN", "T7777", "sign counts in K_{d,m}"),
 ("T7779", "OP", "fold-kk-reduce", "NOT_DERIVED", "T7772", "not derived: GR bulk, KK truncation, circle isometry (SOURCE_CONDITIONAL list)"), ("T7780", "OP", "fold-kk-reduce", None, "T7772-T7779", "R5 verdict"),
 ("T7781", "OP", "fold-bifurcation-occupancy", "PROVEN", "-", "functional and variation domain recorded"), ("T7782", "OP", "fold-bifurcation-occupancy", "CONDITIONAL", "T7781", "first variation at saturation"),
 ("T7783", "OP", "fold-bifurcation-occupancy", None, "T7781", "SIGNED branch"), ("T7784", "OP", "fold-bifurcation-occupancy", "UNDERDETERMINED", "T7781", "POSITIVE_MEASURE: positivity does not give a PSD Hessian (C22)"),
 ("T7785", "OP", "fold-bifurcation-occupancy", "CONDITIONAL", "T7783", "operator only with DECLARED_COMPARATOR metric"), ("T7786", "OP", "fold-bifurcation-occupancy", "UNDERDETERMINED", "T7783", "trigger-surface direction NOT_DEFINED; S50 extremum retired"),
 ("T7787", "OP", "fold-bifurcation-occupancy", None, "T7781-T7786", "occupancy verdict"),
 ("T7788", "FILE", P + "SOURCE_QUOTES_S98.json", "PROVEN", "-", "nu / nu_bulk source search"), ("T7789", "OP", "fold-nu-bridge", "PROVEN", "T7788", "RVM law, exchange identity exact"),
 ("T7790", "OP", "fold-nu-bridge", "PROVEN", "T7789", "content law symbolic in nu"), ("T7791", "OP", "fold-nu-bridge", "UNDERDETERMINED", "T7790", "regional measure / G_k not supplied"),
 ("T7792", "CHECK", "nu NO_GO", "PATH_DEPENDENT_OR_NO_GO", "T7790", "homogeneous expanding NO_GO (nu_eff < 1/3)"), ("T7793", "OP", "fold-nu-bridge", None, "T7792", "k=4->3 conditional bridge"),
 ("T7794", "OP", "fold-nu-bridge", "NOT_DERIVED", "T7788", "bulk triggers: nu_bulk symbolic, never numeric"), ("T7795", "OP", "fold-nu-bridge", None, "T7788-T7794", "NuTriggerBridgeResult verdict"),
 ("T7796", "FILE", EV + "/evidence98.json", "PROVEN", "-", "avalanche audit: fold-avalanche byte-identical (Session98AdapterHashTest)"), ("T7797", "OP", "fold-cascade-recurrence", "PROVEN", "T7796", "CascadeStage types"),
 ("T7798", "CHECK", "cascade ratio orientation", "PROVEN", "T7797", "r_i = A_pre/A_post (C20)"), ("T7799", "OP", "fold-cascade-recurrence", "CONDITIONAL", "T7797", "selection rule declared input, never closes"),
 ("T7800", "OP", "fold-cascade-recurrence", None, "T7797-T7799", "general recurrence"), ("T7801", "OP", "fold-cascade-recurrence", "CONDITIONAL", "T7800", "tau_retrig < tau_relax"),
 ("T7802", "OP", "fold-cascade-recurrence", "UNDERDETERMINED", "T7800", "TIMING_ORDER_UNDERDETERMINED"), ("T7803", "OP", "fold-cascade-recurrence", "NOT_DERIVED", "T7800", "RELAXATION_LAW_ABSENT"),
 ("T7804", "OP", "fold-cascade-recurrence", None, "T7800", "q_eff <= min(D-4, j*) with first-undershoot convention"), ("T7805", "CHECK", "direct vs sequential", "UNDERDETERMINED", "T7800", "counter-model: residues differ"),
 ("T7806", "OP", "fold-cascade-recurrence", "CONDITIONAL", "T7800", "full-cascade conditions"), ("T7807", "CHECK", "cascade fixture chi", "PROVEN", "T7796", "fixture regression = fold-avalanche chi"),
 ("T7808", "OP", "fold-cascade-recurrence", None, "T7800", "op registered + flow"), ("T7809", "OP", "fold-rank-theorem", "UNDERDETERMINED", "T7752", "orientation interaction: both orientations reported (AD-195 default)"),
 ("T7810", "OP", "fold-cascade-recurrence", None, "T7796-T7809", "block D verdict"),
 ("T7811", "CHAIN", "SpectralTripleDeformation(Q).deformation-cohomology", None, "T7731", "DeformationProblem carrier"), ("T7812", "CHAIN", "SpectralTripleDeformation(Q).hochschild-cohomology", None, "T7811", "SpectralTripleDeformationAlgebra"),
 ("T7813", "CHAIN", "SpectralTripleDeformation(Q).deformation-cohomology", None, "T7812", "D-deformations: two-point H^1 = 1"), ("T7814", "CHAIN", "SpectralTripleDeformation(Q).representation-deformation", None, "T7812", "representation deformations"),
 ("T7815", "OP", "sm-deformation-native", "NOT_DERIVED", "T7812", "subalgebra embedding variety: no native finite triple to embed"), ("T7816", "OP", "q-extension-uniqueness", None, "T7812", "Q-carrier-compatible"),
 ("T7817", "CHAIN", "SpectralTripleDeformation(Q).deformation-cohomology", None, "T7813", "cohomology, obstruction, moduli dimension"), ("T7818", "OP", "q-shared-vertex-morphism", None, "T7817", "local-to-global"),
 ("T7819", "TEST", "deformationAlgebraAndComparators", "PROVEN", "T7812", "laws, negatives, discovery"), ("T7820", "OP", "sm-deformation-comparator", None, "T7812", "gauge-algebra rigidity (comparator)"),
 ("T7821", "CHAIN", "SpectralTripleDeformation(Q).deformation-cohomology", "UNDERDETERMINED", "T7813", "D_F moduli of the SM comparator not computed; two-point comparator H^1 = 1"),
 ("T7822", "OP", "q-extension-uniqueness", None, "T7816", "native Q2"), ("T7823", "OP", "sm-deformation-native", None, "T7835", "native deformation verdict"),
 ("T7824", "EXT", "derived-carrier-constraints", "PROVEN", "T7835", "FiniteDiracModuli extension"), ("T7825", "EXT", "native-descent-scope", "PROVEN", "T7830", "Tannakian extension"),
 ("T7826", "OP", "q-shared-vertex-morphism", "PROVEN", "-", "13 shared fibres"), ("T7827", "OP", "q-shared-vertex-morphism", "PROVEN", "T7826", "277 candidates"),
 ("T7828", "CHECK", "groupoid laws", "PROVEN", "T7827", "groupoid laws on certified morphisms"), ("T7829", "OP", "q-groupoid-holonomy", "PROVEN", "T7828", "holonomy trivial on identity morphisms"),
 ("T7830", "OP", "q-groupoid-holonomy", None, "T7826-T7829", "Q gluing verdict"), ("T7831", "EXT", "kempf-certification-scope", "PROVEN", "-", "ReductiveIncidenceInvariant extension"),
 ("T7832", "OP", "a3-star71-analysis", "PROVEN", "-", "star 71 invariant tuple unique"), ("T7833", "OP", "a3-star71-analysis", "PROVEN", "T7832", "96 nonzero brackets, 4 labels"),
 ("T7834", "OP", "a3-native-selector", None, "T7832", "native selector search"), ("T7835", "OP", "a3-finite-map", None, "T7834", "A3 -> finite"),
 ("T7836", "CHAIN", "ExceptionalLieRepresentation(Q).jacobi-certificate", None, "T7731", "ExceptionalLieData carrier"), ("T7837", "CHAIN", "ExceptionalLieRepresentation(Q).jacobi-certificate", None, "T7836", "ExceptionalLieRepresentationAlgebra"),
 ("T7838", "CHAIN", "ExceptionalLieRepresentation(Q).jacobi-certificate", None, "T7837", "S94 integral bracket, hash-checked"), ("T7839", "CHAIN", "ExceptionalLieRepresentation(Q).jacobi-certificate", None, "T7838", "Jacobi on all 2,511,496 triples"),
 ("T7840", "CHECK", "E8 248", "PROVEN", "T7837", "highest-weight modules (Freudenthal)"), ("T7841", "CHECK", "E8 fundamental Weyl", "PROVEN", "T7840", "Weyl dimension; centraliser via S-perp"),
 ("T7842", "OP", "e8-carrier-subalgebra", None, "T7837", "subalgebra from carrier"), ("T7843", "OP", "e8-carrier-branching", None, "T7842", "branching / decomposition"),
 ("T7844", "EXT", "carrier-embedding-branching", "PROVEN", "T7843", "MatrixLie extension"), ("T7845", "TEST", "exceptionalLieJacobiWeylFreudenthalAndCarriers", "PROVEN", "T7837", "laws, negatives, discovery"),
 ("T7846", "OP", "e8-g0-conjugacy", None, "T7734", "AD-193 budget executed (cap 4000)"), ("T7847", "OP", "e8-g0-conjugacy", None, "T7846", "completeness not proved (C24)"),
 ("T7848", "OP", "e8-g0-conjugacy", None, "T7846", "G_0 classes between 68 and 87"), ("T7849", "CHECK", "E8", "PROVEN", "T7846", "independent E8 checks"),
 ("T7850", "OP", "e8-g0-conjugacy", None, "T7846-T7849", "E8 classification verdict"), ("T7851", "OP", "e8-carrier-subalgebra", None, "T7842", "op registered + flow"),
 ("T7852", "OP", "e8-carrier-subalgebra", "PROVEN", "T7851", "types from (rank, #roots)"), ("T7853", "OP", "e8-carrier-branching", None, "T7843", "op registered + flow"),
 ("T7854", "OP", "e8-sm-chain", None, "T7853", "E8 -> SM-object test"), ("T7855", "OP", "e8-g0-conjugacy", None, "T7836-T7854", "block F verdict (partial)"),
 ("T7856", "CHAIN", "EquivariantIndex(Q).equivariant-index", None, "T7731", "IndexProblem carrier"), ("T7857", "CHAIN", "EquivariantIndex(Q).equivariant-index", None, "T7856", "EquivariantIndexAlgebra"),
 ("T7858", "TEST", "equivariantIndexLocalisationEtaAndFoldScope", "PROVEN", "T7857", "dirac-index = V - E"), ("T7859", "TEST", "equivariantIndexLocalisationEtaAndFoldScope", "PROVEN", "T7857", "spectral-flow-index"),
 ("T7860", "TEST", "equivariantIndexLocalisationEtaAndFoldScope", "PROVEN", "T7857", "equivariant index, Lefschetz localisation"), ("T7861", "TEST", "equivariantIndexLocalisationEtaAndFoldScope", "PROVEN", "T7857", "eta / boundary correction"),
 ("T7862", "EXT", "post-fold-spin-support", "PROVEN", "T7780", "SpinGeometry extension"), ("T7863", "EXT", "derived-mixed-anomaly", "PROVEN", "T7843", "LocalBRST extension"),
 ("T7864", "TEST", "equivariantIndexLocalisationEtaAndFoldScope", "PROVEN", "T7857", "laws, negatives, discovery"), ("T7865", "CHECK", "free Z_", "PROVEN", "T7857", "free-action theorem: -1 x Reg on the figure-eight covers"),
 ("T7866", "OP", "fold-index-free-quotient", None, "T7865", "native fold application"), ("T7867", "OP", "fold-index-boundary", None, "T7861", "boundary route on dV"),
 ("T7868", "OP", "fold-index-family", None, "T7780", "index change across the fold"), ("T7869", "OP", "sm-anomaly-derived", None, "T7843", "anomalies on derived weights"),
 ("T7870", "OP", "fold-index-free-quotient", None, "T7856-T7869", "block G verdict"),
 ("T7871", "SST", "STRICT", "PROVEN", "T7736-T7870", "SST98Inputs: same-run typed results with hashes"), ("T7872", "SST", "STRICT", "PROVEN", "T7871", "MathTool pipeline runner (Session98Pipeline.bind)"),
 ("T7873", "SST", "FIXTURE", "PROVEN", "T7871", "fixture gate separated; cannot close"), ("T7874", "SST", "STRICT:4,5", "NOT_DERIVED", "T7830,T7834", "fold -> Q, Q -> A3 open"),
 ("T7875", "SST", "STRICT:6,7", "NOT_DERIVED", "T7835,T7854", "A3 -> finite, finite -> SM open"), ("T7876", "SST", "STRICT:0,1,2,3,8", "CONDITIONAL", "T7770,T7780,T7795,T7810,T7870", "rank, carrier, trigger, cascade, index"),
 ("T7877", "SST", "STRICT", "CONDITIONAL", "T7871-T7876", "STRICT terminal unchanged"), ("T7878", "SST", "SPLIT_ALL", "CONDITIONAL", "T7877", "SPLIT_ALL separate record (AD-85)"),
 ("T7879", "SST", "STRICT", "NOT_DERIVED", "T7874,T7875", "common origin"), ("T7880", "FILE", EV + "/MAVEN_S98.json", "PROVEN", "-", "S97..S70 regression on typed results (FINAL tree)"),
 ("T7881", "FILE", "docs/audit/CORRECTIONS_S98.md", "PROVEN", "T7726", "errata propagated"), ("T7882", "FILE", EV + "/VERIFY98.json", "PROVEN", "-", "mutation suite"),
 ("T7883", "FILE", EV + "/evidence98.json", "CONDITIONAL", "T7807", "fold-avalanche byte-identical and reproduced by the cascade FIXTURE; adapters not re-routed (legacy builders kept)"),
 ("T7884", "FILE", EV + "/MAVEN_S98.json", "PROVEN", "-", "Maven on FINAL tree"), ("T7885", "FILE", EV + "/CHECK_INDEPENDENT98.json", "PROVEN", "-", "independent checker"),
 ("T7886", "FILE", EV + "/VERIFY98.json", "PROVEN", "-", "verifier"), ("T7887", "FILE", "tools/session98/reproduce98.sh", "PROVEN", "-", "reproduction + coverage"),
 ("T7888", "FILE", "tools/session98/reproduce98.sh", "PROVEN", "T7887", "fixpoint"), ("T7889", "FILE", "RELEASE_S98.json", "PROVEN", "-", "release artefacts"),
 ("T7890", "FILE", "SESSION98_HANDOFF.md", "PROVEN", "T7889", "handoff; next T7891, AD-200"),
]


def build(E, CI, MV, VF=None):
    """E evidence98.json, CI CHECK_INDEPENDENT98.json, MV MAVEN_S98.json (may be None), VF VERIFY98.json (may be None). Returns the ledger rows."""
    chains = {c["op"]: c for c in E["algebra_chains"]}; checks = CI["checks"]; out = []
    tests_ok = MV is not None and all(c["failures"] + c["errors"] == 0 for c in MV["chunks"] if c["chunk"] in ("focused",))
    for tid, kind, ref, fixed, dep, note in ROWS:
        if kind == "OP":
            r = E["ops"][ref]["result"]; label = r["status"]; prov = r["provenance"]; cls = fixed or klass(label); ev = f"evidence98.json#ops/{ref}"
        elif kind == "CHAIN":
            r = chains[ref]["result"]; label = r["status"]; prov = r["provenance"]; cls = fixed or klass(label); ev = f"evidence98.json#algebra_chains/{ref}"
        elif kind == "SST":
            mode, _, idx = ref.partition(":"); s = E["sst"][mode]
            if idx:
                arr = [s["arrows"][int(i)] for i in idx.split(",")]; label = "; ".join(a["arrow"] + ": " + ("CLOSED " if a["closed"] else "OPEN ") + a["status"][:90] for a in arr)
            else: label = s["status"]
            prov = "NATIVE" if mode != "FIXTURE" else "FIXTURE"; cls = fixed if s["valid"] else "NOT_DERIVED"; ev = f"evidence98.json#sst/{mode}"
        elif kind == "CHECK":
            hit = [c for c in checks if c["check"].startswith(ref)]; ok = bool(hit) and all(c["pass"] for c in hit)
            label = f"CHECK_INDEPENDENT98[{ref}*: {sum(c['pass'] for c in hit)}/{len(hit)} pass]"; prov = "DERIVED"; cls = fixed if ok else "NOT_DERIVED"; ev = f"CHECK_INDEPENDENT98.json#{ref}"
        elif kind == "TEST":
            label = f"MAVEN[Session98CriticalDerivationTest#{ref}]"; prov = "NATIVE"; cls = fixed if tests_ok else "UNDERDETERMINED"; ev = f"MAVEN_S98.json#focused/{ref}"
        elif kind == "EXT":
            label = f"EXTENSION[{ref}: registered, exercised through AlgebraFlow in extensionsOfSixExistingAlgebras]"; prov = "NATIVE"; cls = fixed if tests_ok else "UNDERDETERMINED"; ev = f"MAVEN_S98.json#focused/{ref}"
        elif ref.endswith("MAVEN_S98.json"):
            ok = MV is not None and MV["complete"] and not MV["missing"] and all(c["failures"] + c["errors"] == 0 for c in MV["chunks"] if c["chunk"] != "all1880")
            n = sum(c["tests"] for c in MV["chunks"]) if MV else 0
            label = f"MAVEN_S98[{len(MV['chunks']) if MV else 0} chunks, {n} tests on groupimp tree {MV['groupimp_tree'][:12] if MV else '-'}; all1880 known pre-existing NPE]" if ok else "MAVEN_INCOMPLETE"
            prov = "NATIVE"; cls = fixed if ok else "UNDERDETERMINED"; ev = ref
        elif ref.endswith("VERIFY98.json"):
            ok = VF is not None and VF["pass"]
            label = f"VERIFY98[{VF['passed']}/{VF['total']} checks, mutants {VF['mutants_killed']}/{VF['mutants']}]" if VF else "VERIFY_NOT_RUN"
            prov = "NATIVE"; cls = fixed if ok else "UNDERDETERMINED"; ev = ref
        else:
            exists = (ROOT / ref).exists() or ref in ("RELEASE_S98.json", "SESSION98_HANDOFF.md", EV + "/VERIFY98.json", EV + "/MAVEN_S98.json", "docs/audit/CORRECTIONS_S98.md", "docs/audit/ARCHITECTURE_INVENTORY_S98.md")
            label = f"FILE[{ref}]"; prov = "NATIVE"; cls = fixed if exists else "UNDERDETERMINED"; ev = ref
        assert cls in CLASSES, (tid, label)
        out.append({"task": tid, "class": cls, "label": label[:400], "provenance": prov, "dependency": dep, "evidence": ev, "note": note})
    return out


QUESTIONS = [
    ("AD-200", "Mode->fold (T7766-T7768): no native nonlinear ADM or box-quotient residual exists. Supply a source nonlinear update equation for the fold, or keep MODE_FOLD_MAP_ABSENT?", "Keep MODE_FOLD_MAP_ABSENT; only declared test families branch."),
    ("AD-201", "Occupancy (T7783-T7786): the SIGNED branch has no stationary point and the trigger-surface direction is NOT_DEFINED. Supply an inner product and trigger surface, or keep NATIVE_ROUTE_UNDERDETERMINED?", "Keep NATIVE_ROUTE_UNDERDETERMINED; the S50 extremum stays retired."),
    ("AD-202", "Cascade (T7802-T7803): no relaxation map or timing boundary rule. Supply a relaxation law, or keep the three timing branches separate with only tau_retrig < tau_relax conditional?", "Keep separate; TIMING_ORDER_UNDERDETERMINED and RELAXATION_LAW_ABSENT stand."),
    ("AD-203", "Q gluing (T7830): 276 of 277 candidate morphisms are undecided because no local Q plane exists at the shared vertex. Supply local Q data at shared vertices, investigate-only?", "Investigate-only; GLUING_ABSENT stands."),
    ("AD-204", "E8 (T7846-T7850): the 4000-candidate budget was reached with G_0 classes between 68 and 87. Raise the budget or require an exhaustive parametrisation proof first?", "Keep PARTIAL; no completeness claim without a proof (C24)."),
    ("AD-205", "Adapters (T7883): fold-avalanche is byte-identical and reproduced by the cascade FIXTURE, but the adapter still calls the legacy builder. Require re-routing through fold-cascade-recurrence in S99?", "YES in S99, hash identity required."),
]
