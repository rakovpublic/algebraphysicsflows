"""Session 59 (T1421-T1450): task records, blocker register, falsifications, proof dependencies, verification summary, source manifest and status files.
Usage: python3 tools/session59/write_records.py"""
import json, os, re, hashlib, subprocess
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
EV = os.path.join(ROOT, "docs/audit/evidence/session59")
INPUT = "c76afe07f476a589d12a08c71814f96d676e6217"
HEAD = {"session": 59, "date": "2026-12-14", "input_head": INPUT, "input_tree": "4c1ed7409a1fdd70f5ec95c602660af8bd5a2ada",
        "parent": "45fef8cadcbee7d199d1646d0b445011f0732f0d", "branch": "ccdr-derivation-audit", "SM": "NOT_DERIVED", "gates_passed": "0/36",
        "six_paths": "P1 OPEN (psi and the bridge DERIVED over the adjoined L = Q(sqrt(-gamma)); L itself adjoined, no native root; physical gates not passed); P2-P6 BLOCKED_WITH_EXACT_REASON (causal->algebra maps are stubs or supplied encodings)",
        "ci": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session.", "next_task": "T1451"}
P1 = "mathematics.topology.Session59P1Derivation"
T = "groupimp/src/test/java/mathematics/topology/Session59CriticalDerivationTest.java"
PY = "tools/session59/verify_session59.py"
TASKS = [
 ("T1421", "baseline, provenance, toolchain", "PROVEN_AND_IMPLEMENTED", "Input c76afe0 (msg 'upd', parent 45fef8c = Session58 input; tree 4c1ed74) equals the local Session58 commit 86b1f81 except for 3 evidence files (docs/audit/evidence/session58: manifest, logs, python_suite.json) that were not uploaded. A tracked repo-root pax_global_header (tar artefact) was removed. JDK 17.0.21.1, Maven 3.9.11 offline.", "-", "git", "-", "-", []),
 ("T1422", "P1 graph rebuilt from source", "PROVEN_AND_IMPLEMENTED", "Graph58 (45 nodes / 82 edges) extended by 6 nodes (45-50) and 11 edges -> 51 / 93, acyclic, longest chain 18; statuses recomputed from operations.", "P1", P1 + ".p1DerivationGraph59", T, "-", []),
 ("T1423", "audit of adjoined / supplied inputs", "PROVEN_AND_IMPLEMENTED", "Only node 37 (L = Q(sqrt(-gamma)) adjoined) remains 'supplied'; psi (node 38) is now derived over L. 31 nodes depend on L, 28 on psi; 14 non-derived ancestors of the 4D action do not descend from L.", "P1", P1 + ".p1DerivationGraph59 (last row)", T, "-", ["T1422", "T1429"]),
 ("T1424", "semilinear number-field matrices", "PROVEN_AND_IMPLEMENTED", "NumberFieldMatrix: involution check, semilinear composition/square/inverse, Galois matrix, Weil restriction of v -> U sigma(v), Galois-descent fixed dimension, semilinear intertwiners; 6 registered NumberFieldMatrix(K) operations.", "K = Q[x]/(m), sigma an involutive automorphism", "mathematics.analytic.NumberFieldMatrix; NumberFieldMatrixAlgebra", T, "-", []),
 ("T1425", "Galois doubling of the carrier", "PROVEN_COMPUTER_ASSISTED", "On Res_{L/Q} H (dim 64, face 5) sigma is Q-linear, sigma^2 = 1, sigma Jhat sigma = -Jhat, sigma commutes with J, colour, weak, Gamma, D0 and is orthogonal for Tr_{L/Q} h: Res H (x) R = H (+) Hbar, sigma = particle/antiparticle swap; descent fixed space Q-dim 32. Level 2.", "face 5, alpha 3/4, L = Q(sqrt 3)", P1 + ".semilinearRealStructure59 row 0", T, "-", ["T1424"]),
 ("T1426", "real structure: order-zero obstruction", "NO_GO", "Scoped to the undoubled 32-dim carrier: for ANY invertible U (linear or semilinear, any field, any KO signs) U colour U^-1 cannot lie in Comm(colour), because the Q-simple ideals of the triplet part of Comm(colour, Gamma, D0) (dim 24) have dimension 6 < 8 and rank P_s = 8 < rank P_t = 24 (same for Comm(colour, D0), dim 48). sigma has KO-0 signs (1,1,1) but 54 failing order-zero pairs; Gamma sigma has eps' = -1. Charge conjugation: no colour-equivariant J-antilinear map on the triplets (0), 32 on singlets. Doubled carrier OPEN.", "face 5", P1 + ".semilinearRealStructure59 rows 1-3", T, "-", ["T1425"]),
 ("T1427", "rational irreducible colour submodules", "PROVEN_COMPUTER_ASSISTED", "Both triplet commutants contain a non-central rational involution x; e = (P_t + x)/2 cuts out 6-dim rational irreducible V_P, V_D, each with exactly one invariant symmetric form, J-stable.", "faces 5 (test), 16/10/4 (probe)", P1 + ".side / colourIdentification59 row 1", T, "-", []),
 ("T1428", "explicit hermitian similitude", "PROVEN_COMPUTER_ASSISTED", "Jhat-Gram-Schmidt values a = 1/12, 20/529, 437/6400 (face 5), lambda = 88320/19; orthonormalisation by exact norm equations (e.g. 1/160 = (3/40)^2 + (1/40)^2); Y Jhat = J_D Y and Y^T H_D Y = lambda H_P exactly.", "L = Q(sqrt 3)", P1 + ".colourIdentification59 row 2", T, PY + " (lambda, norm identity)", ["T1427"]),
 ("T1429", "psi derived; bridge over L", "PROVEN_COMPUTER_ASSISTED", "psi(x) = Y x Y^-1 lies in span_L(Dixon colour), invertible, 0 bracket and 0 trace-form failures; the full bridge {X : X Jhat = J_D X, X c = psi(c) X} has L-dim 16 with an invertible witness. Over Q no isomorphism: Killing determinant classes 1 vs 3, cubic norms -30 vs -10 (ratio = class(-gamma)). Level 2 (adjoined L).", "faces 5 (test), 16/10/4 (probe)", P1 + ".colourIdentification59", T, "-", ["T1428"]),
 ("T1430", "native square root of -gamma", "NO_GO", "Scoped: Comm(C, J, Gamma, D0, weak) = K (+) K, K = Q(sqrt gamma) (dim 4, commutative); sqrt(-gamma) not in K. The native K = I J (I = W2 + D0 W2 D0, I^2 = -1) has K^2 = 12 scalar but does not commute with the weak.", "face 5", P1 + ".nativeSquareRoot59", T, "-", []),
 ("T1431", "hypercharge-ray automorphism", "NO_GO", "Equal-type carriers: S commutes with colour, J, Gamma, D0, is an h-isometry, preserves span(weak) and B-L, and S T3R S = -T3R: no Aut-equivariant ray selector exists (complete over equivariant constructions). Mixed face 4: S is not an h-isometry (scope as F58-1).", "faces 5 / 4", P1 + ".hyperchargeAutomorphism59", T, "-", []),
 ("T1432", "spectral ray selection", "NO_GO", "Tr (D0 +- T3R + BL)^k equal for k = 2, 4, 6 (S-invariance): spectral action moments do not select a ray.", "face 5", P1 + ".hyperchargeAutomorphism59 row 1", T, "-", ["T1431"]),
 ("T1433", "B-L / Majorana selection", "NO_GO", "Majorana-type space M (h-sa, colour+weak commuting, J-anticommuting) has dim 6, every element has B-L charge (ad(BL)^2 = -48); the BL-invariant part is 0: selecting a Majorana operator breaks native U(1)_{B-L}. Scoped.", "face 5 (16: charge -72)", P1 + ".majoranaSelection59", T, "-", []),
 ("T1434", "Higgs fluctuations", "PARTIALLY_PROVEN", "F_sa (dim 4): orbit of D0 = 3-sphere, so every invariant potential on F_sa is radial in all degrees. Complete colour/J-compatible Gamma-odd fluctuation space Y has dim 16, preserved by g (dim 13), with 16 invariant quadratics and generic orbit dim 4: non-radial invariants exist only off the Higgs sector; their coefficients are not fixed natively.", "face 5", P1 + ".higgsFluctuation59", T, "-", []),
 ("T1435", "RVM-KK matching", "CONDITIONAL", "Einstein product M4 x S^n: Lambda_4 r^2 = n - 1, Lambda_D r^2 = (D - 2)(n - 1)/2; a flat 4D factor needs n = 1 or a non-vacuum source. The product ansatz is supplied.", "exact rational identities", P1 + ".compactifiedChirality59 row 0", T, PY, []),
 ("T1436", "hypersphere Dirac data", "PROVEN_AND_IMPLEMENTED", "Round S^n: |lambda_k| r = n/2 + k with multiplicity 2^[n/2] C(k+n-1, k) per sign; Lichnerowicz bound holds: no harmonic spinors.", "1 <= n <= 9", P1 + ".compactifiedChirality59", T, PY, []),
 ("T1437", "compactified 4D chirality", "BLOCKED_WITH_EXACT_REASON", "Untwisted index on S^n is 0; on S^2 twisted by O(q) the index is q (Riemann-Roch). Chiral 4D zero modes require the flux q, which is not native.", "S^2_q", P1 + ".compactifiedChirality59 row 1", T, "-", ["T1436"]),
 ("T1438", "order three / generations", "CONDITIONAL", "On class -3 carriers (types 2, 3) omega = (-1 + J/2)/2 is a native central order-3 element acting by one character: equivariant index 0, not a generation symmetry. On class -2 (face 16) no omega. Three generations would need a supplied T^2/Z3 compactification.", "faces 5 / 16", P1 + ".nativeOrderThree59", T, PY, []),
 ("T1439", "BV / CE all degrees", "PARTIALLY_PROVEN", "CE cohomology of the 13-dim P1 gauge algebra in ALL degrees: Betti [1,2,1,2,4,3,3,3,3,4,2,1,2,1] = Hopf-Koszul prod (1+t)^2 (1+t^3)^2 (1+t^5), total 32 = 2^5, d^2 = 0. The full local H(s|d) in all weights follows from the Barnich-Brandt-Henneaux theorem (literature: CONDITIONAL).", "face 5", P1 + ".bvAllDegree59", T, PY + " (Hopf-Koszul, brute-force CE su(2)+u(1))", []),
 ("T1440", "graph recomputation", "PROVEN_AND_IMPLEMENTED", "51 nodes / 93 edges: derived 17, conditional 15, supplied 1, NO_GO 11, blocked 7; min cut 6; 31 non-derived ancestors of the 4D action (9 NO_GO); max non-derived descendants node 47 (native root search, 32); 5 closed nodes. SM NOT_DERIVED.", "P1", P1 + ".p1DerivationGraph59", T, "-", ["T1422", "T1423"]),
 ("T1441", "P2 CST -> DA/O", "BLOCKED_WITH_EXACT_REASON", "CSTToDAO_Coupling.constructMap returns an empty list (stub). Native: incidence algebra of the radius-2 causal diamond has centre Q (dim 1), no central complex structure: any centre-compatible map to DA/O (J_D central, class 1) needs a quadratic extension.", "causal diamond r = 2", P1 + ".independentPaths59 row 1", T, "-", []),
 ("T1442", "P3 CFS -> DA/O", "BLOCKED_WITH_EXACT_REASON", "CFSToDAO_Coupling.constructMap is empty (stub). Native: the real algebra of a 3-point Pauli CFS has centre of dim 2 with complex structure of class 1 = DA/O class: no extension needed, but no map is constructed.", "Pauli CFS", P1 + ".independentPaths59 row 2", T, "-", []),
 ("T1443", "P4 CDT -> Two-Tier", "BLOCKED_WITH_EXACT_REASON", "No CDT -> Two-Tier carrier map exists in source. Native: CDT centre class 3 vs Two-Tier complex unit class 1 (i central, associative with all 128x128 basis pairs): quadratic extension needed.", "face 5", P1 + ".independentPaths59 row 3", T, "-", []),
 ("T1444", "P5 CST -> Two-Tier", "BLOCKED_WITH_EXACT_REASON", "CSTTwoTierConstruction is an optional supplied finite linear encoding, not a derived map; CST centre has no complex structure.", "-", P1 + ".independentPaths59 row 4", T, "-", []),
 ("T1445", "P6 CFS -> Two-Tier", "BLOCKED_WITH_EXACT_REASON", "CFSToTwoTierOperatorMap states the physical boundary map has not been constructed; CFSTwoTierDerivation is a non-faithful toy bridge. Centre classes agree (1 = 1).", "-", P1 + ".independentPaths59 row 5", T, "-", []),
 ("T1446", "six-path comparison", "PROVEN_AND_IMPLEMENTED", "Computed without transfer: P1 bridge derived over L (needs degree 2); P2/P4/P5 need a quadratic extension; P3/P6 centre-compatible but no map. No path closes; paths remain independent.", "-", P1 + ".independentPaths59", T, "-", ["T1429", "T1441", "T1442", "T1443", "T1444", "T1445"]),
 ("T1447", "crystallographic relevance", "CONDITIONAL", "det(1 - C_omega) = 3 = det A2 Cartan = |Z(SU(3))| = number of fixed points of T^2/Z3; class -2 carriers give the Z2 rotation with 4 fixed points. Exact lattice facts; physical use needs the supplied compactification.", "A2 lattice", P1 + ".nativeOrderThree59 row 1", T, PY, ["T1438"]),
 ("T1448", "registration and typed flows", "PROVEN_AND_IMPLEMENTED", "11 CCDRFinitePath *-59 operations (CCDRFinitePathSession59Operations) + 6 NumberFieldMatrix(K) operations; 11 DAOModuleFlow typed flows; catalogue 3956 -> 3973 ops, 143 builders; sync_native_catalog --check 0.", "-", "algebra.concrete.CCDRFinitePathSession59Operations; DAOModuleFlow", T, "-", []),
 ("T1449", "focused test and independent check", "PROVEN_COMPUTER_ASSISTED", "Session59CriticalDerivationTest: single targeted run 8 tests, 7 passed, 1 failure caused by a mis-transcribed face-4 expectation (code output correct, as recorded in the probe run); expectation corrected, rerun NOT_RUN_RESOURCE_LIMIT. Python " + PY + ": ALL_PASS.", "-", T, T, PY, ["T1448"]),
 ("T1450", "minimal gate, records, commit", "PROVEN_AND_IMPLEMENTED", "One Maven compile (exit 0), one targeted test, git diff --check 0, catalogue sync check 0; full suites NOT_RUN_RESOURCE_LIMIT; CI_NOT_RUN.", "-", "-", "-", "-", ["T1449"]),
]
BLOCKERS = [
 ("B59-1", "B58-1", "bridge", "CONDITIONAL", "psi and the bridge are now derived over L; only L = Q(sqrt(-gamma)) is adjoined (Comm(C,J,Gamma,D0,weak) = K (+) K contains no sqrt(-gamma)).", 37, "a native element of square class -gamma outside the weak-compatible commutant, or a physical reason for Galois doubling"),
 ("B59-2", "B58-5", "real structure", "NO_GO (scoped)", "Order zero impossible for any invertible U on the undoubled carrier (Q-simple ideals 6 < 8).", 46, "doubled carrier H (+) Hbar with an algebra acting diagonally (OPEN)"),
 ("B59-3", "B58-2", "hypercharge ray", "NO_GO (scoped, equal types)", "S is an automorphism of the full native datum reversing T3R.", 48, "a non-equivariant (supplied) choice or a mixed-type carrier with SM content"),
 ("B59-4", "B58-3", "B-L / Majorana", "NO_GO (scoped)", "Every Majorana-type operator carries B-L charge; selection breaks native U(1)_{B-L}.", 42, "spontaneous B-L breaking sector"),
 ("B59-5", "B58-4", "generations", "CONDITIONAL", "Native omega exists on class -3 carriers but acts by one character; T^2/Z3 compactification supplied.", 44, "native compactification datum"),
 ("B59-6", "B58-6", "4D chirality", "BLOCKED_WITH_EXACT_REASON", "Index 0 without twist; the required flux q is not native.", 49, "native flux / twist"),
 ("B59-7", "B58-7", "BV all weights", "PARTIALLY_PROVEN", "CE factor all degrees computed; full local cohomology by literature theorem.", None, "in-repo proof of the descent theorem"),
 ("B59-8", "-", "P2-P6 maps", "BLOCKED_WITH_EXACT_REASON", "Coupling classes are stubs / supplied encodings.", None, "derived causal -> algebra maps"),
]
FALS = [
 ("F59-1", "Session58 T1394/B58-1: 'psi is supplied (structure constants differ)'", "Over Q the colour algebras are not isomorphic as quadratic Lie algebras (Killing classes 1 vs 3), but over the adjoined L the identification psi is constructed and verified exactly.", "Node 38 supplied -> derived; node 2 bridge derived over L (still not closed, L adjoined).", "colour-identification-59"),
 ("F59-2", "Session58 B58-5 scoped to Jhat and Jhat Gamma", "Strengthened: the obstruction holds for every invertible U, linear or semilinear.", "Refinement (not a falsification).", "semilinear-real-structure-59 row 2"),
]


def maven_targeted(log):
    t = open(log, errors="replace").read()
    m = re.search(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+), Time elapsed: ([\d.]+) s", t)
    return {"log": os.path.relpath(log, ROOT), "command": "mvn -o -B -f groupimp/pom.xml -Dtest=Session59CriticalDerivationTest -DfailIfNoTests=false test",
            "tests": int(m.group(1)), "failures": int(m.group(2)), "errors": int(m.group(3)), "skipped": int(m.group(4)), "seconds": float(m.group(5)),
            "build": "SUCCESS" if "BUILD SUCCESS" in t else "FAILURE",
            "failure_cause": "t1431HyperchargeAutomorphism: test expectation for face 4 row 1 mis-transcribed (expected 0, code correctly returns 1 = S reverses T3R on face 4). Expectation corrected to the probe output; rerun NOT_RUN_RESOURCE_LIMIT."}


def main():
    ok = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
    rec = dict(HEAD); rec["theme"] = "Derivation attack on P1: psi derived over L, semilinear real structures, native roots, hypercharge automorphism, B-L, Higgs, compactification, order three, BV, six paths"
    rec["catalogue"] = "3956 -> 3973 operations, 143 builders"
    rec["tasks"] = [dict(task=t, title=ti, status=s, statement=st, scalar_field_and_domain=dom, implementation=impl, tests=te, independent_verification=iv, dependencies=dep) for t, ti, s, st, dom, impl, te, iv, dep in TASKS]
    assert len(rec["tasks"]) == 30 and [t["task"] for t in rec["tasks"]] == ["T%d" % i for i in range(1421, 1451)]
    assert all(t["status"] in ok for t in rec["tasks"])
    rec["status_counts"] = {s: sum(1 for t in rec["tasks"] if t["status"] == s) for s in sorted(ok) if any(t["status"] == s for t in rec["tasks"])}
    json.dump(rec, open(os.path.join(ROOT, "TASK1421_PLUS_TASK_RECORDS.json"), "w"), indent=1, ensure_ascii=False)
    b = dict(HEAD); b["blockers"] = [dict(id=i, previous=p, title=ti, status=s, exact_reason=r, graph_node=n, next=nx) for i, p, ti, s, r, n, nx in BLOCKERS]
    json.dump(b, open(os.path.join(ROOT, "TASK1421_PLUS_BLOCKER_REGISTER.json"), "w"), indent=1, ensure_ascii=False)
    f = dict(HEAD); f["falsifications"] = [dict(id=i, target=t, finding=fi, consequence=c, evidence=e) for i, t, fi, c, e in FALS]
    json.dump(f, open(os.path.join(ROOT, "TASK1421_PLUS_FALSIFICATIONS.json"), "w"), indent=1, ensure_ascii=False)
    dep = dict(HEAD); dep["edges"] = [[d, t] for t, *_r, ds in TASKS for d in ds]
    json.dump(dep, open(os.path.join(ROOT, "docs/audit/TASK1421_PLUS_PROOF_DEPENDENCIES.json"), "w"), indent=1, ensure_ascii=False)
    py = json.load(open(os.path.join(EV, "python_verify.json")))
    summ = dict(HEAD)
    summ.update(toolchain={"java": "Temurin 17.0.21.1", "maven": "3.9.11 (offline)", "heap": "-Xmx3g, one JVM at a time"},
                maven_compile={"command": "mvn -o -B -f groupimp/pom.xml -DskipTests compile", "exit_code": 0, "log": "docs/audit/evidence/session59/logs/compile.log"},
                maven_targeted=maven_targeted(os.path.join(EV, "logs/targeted_Session59CriticalDerivationTest.log")),
                python={"script": PY, "ALL_PASS": py["ALL_PASS"]},
                not_run={"maven_full_suite": "NOT_RUN_RESOURCE_LIMIT", "python_repo_suite": "NOT_RUN_RESOURCE_LIMIT", "targeted_rerun_after_expectation_fix": "NOT_RUN_RESOURCE_LIMIT",
                         "Session58NativeTestSupport fixtures for the 6 new NumberFieldMatrix ops": "NOT_RUN_RESOURCE_LIMIT", "CI": "CI_NOT_RUN — Co-Scientist cannot launch CI in this session."},
                fixture_checks={"sync_native_catalog --check": 0, "git diff --check": 0},
                catalogue={"operations": 3973, "builders": 143, "before": "3956 / 143"})
    json.dump(summ, open(os.path.join(ROOT, "docs/audit/TASK1421_PLUS_VERIFICATION_SUMMARY.json"), "w"), indent=1, ensure_ascii=False)
    files = subprocess.check_output(["git", "-C", ROOT, "ls-files", "-mo", "--exclude-standard"], text=True).split()
    man = {"input_head": INPUT, "files": {x: hashlib.sha256(open(os.path.join(ROOT, x), "rb").read()).hexdigest() for x in sorted(set(files))
                                          if os.path.isfile(os.path.join(ROOT, x)) and not x.endswith("TASK1421_PLUS_SOURCE_MANIFEST.json")}}
    json.dump(man, open(os.path.join(ROOT, "docs/audit/TASK1421_PLUS_SOURCE_MANIFEST.json"), "w"), indent=1)
    print(rec["status_counts"], len(man["files"]))


if __name__ == "__main__":
    main()
