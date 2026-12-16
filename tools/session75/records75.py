"""Session 75 (T3811-T3980) task records. Exactly one record per task; titles are NOT stored here: they are extracted verbatim (first sentence, the bold
lead of each task) from the committed prompt docs/prompts/SESSION75_PROMPT_T3811-T3980.md by title(). Closed verdict enum, NO_GO sub-labels with scope,
CONDITIONAL_ON[...] dependencies, one primary path tag (P1, P7, P8, P9 or CROSS_PATH), STRUCT components, statistics tag, AD branch, evidence and next
dependency. Row ids ("row 3830") are certificate rows of the registered *-75 operations (DAOModuleFlow typed flows, Session75CriticalDerivationTest)."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PROMPT = ROOT / "docs/prompts/SESSION75_PROMPT_T3811-T3980.md"
ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
        "BLOCKED_WITH_EXACT_REASON", "OPEN"]
SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["P1", "P7", "P8", "P9", "CROSS_PATH"]
STATS = ["FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"]
PREREG = "082c1cb2"
PI, PC, PP, CO, NG, BL, OP = ENUM[0], ENUM[1], ENUM[2], ENUM[3], ENUM[6], ENUM[7], ENUM[8]
NS, UD = "NO_GO_SCOPED", "UNDERDETERMINED"
F, A0, SEL, GEO, NA = STATS
X = "CROSS_PATH"
def op(name, rows=""): return "op CCDRFinitePath.%s-75%s; typed flow DAOModuleFlow; Session75CriticalDerivationTest" % (name, (" rows " + rows) if rows else "")
TG = "docs/audit/TASK3811_PLUS_TYPED_GRAPH.json (Session75TypedGraph v10)"
NOTRUN = ("Not attempted in Session 75: the session budget was spent on the gated ★ Blocks B and C, PR-SH-3 and the cheap exact Block E-G operations "
          "(timing table T3849); no computation, no claim. ")
_tasks = None
def tasks():
    global _tasks
    if _tasks is None:
        t = PROMPT.read_text(encoding="utf-8"); _tasks = {}
        for m in re.finditer(r"^\*\*T(\d{4})\.\s*(.*?)\*\*", t, re.M):
            s = m.group(2).replace("★", "").strip(); _tasks[int(m.group(1))] = (s, "★" in m.group(2))
    return _tasks
def title(n): return tasks()[n][0]
def star(n): return tasks()[n][1]

# (task, verdict, sublabel, conditional_on, path, struct, stats, AD, result, evidence, next)
R = [
# ---------------------------------------------------------------- Block A
(3811, PI, None, None, X, [], NA, None, "HEAD 55cbaaf (parent f2a210e) on ccdr-derivation-audit; T3811-T3980 unused; prompt stored verbatim; S75-PREREG commit 082c1cb (prompt, AUTHOR_DECISIONS_S75.json, 7 principle files, ledger; no code, no results) is a strict ancestor of the result commit.", "git log; docs/audit/TASK3811_PLUS_PREREGISTRATION_LEDGER.json; TASK3811_PLUS_BASELINE.json", "none"),
(3812, PI, None, None, X, [], NA, None, "The upstream squash 55cbaaf dropped Session 74 provenance. Recovered EXACT from session74.bundle (commit 92de968e): 57 deleted files (docs/audit/TASK3641_PLUS_*, evidence/session74, TASK3641_PLUS_TASK_RECORDS.json, registers, .gitattributes), 17 executable modes, mathematics-coverage.json and two catalogue docs; Session 74 ledger/principle files in the prereg commit; session74 history imported so 5878683b -> 5f3898e7 -> 92de968e are reachable in session75.bundle.", "TASK3811_PLUS_BASELINE.json recovered_files; git diff 92de968e", "none"),
(3813, PI, None, None, X, [], NA, None, "pax_global_header removed from index and tree (git rm --cached), .gitattributes restored, 100755 restored on tools/hooks/pre-commit and 16 tools scripts, hook installed in .git/hooks (the prereg commit used hooksPath=/dev/null because pax was still tracked at that moment; disclosed).", "verify_session75 hygiene checks", "none"),
(3814, PP, None, None, X, [], NA, None, "Session 75 titles are extracted verbatim from the committed prompt and compared by the verifier (170/170). Session 74 prompt: a candidate copy was recovered from the workspace output of the Session 74 prompt-writing audit (sha256 1ccc3089..., 170 tasks), stored as docs/prompts/SESSION74_PROMPT_T3641-T3810_RECOVERED.md; it is not proven to be the exact file handed to the Session 74 implementer, so the historical map is labelled RECOVERED_CANDIDATE. On that basis 13 Session 74 P1 OPEN records (T3775, T3777-T3788) do not correspond to their prompt tasks, and the prompt tasks with those ids (T3775 P1 relaxed first order; T3777 P1 role; T3778 P1 STRUCT row; T3779 P1 Python check; T3780 P7 assembled content; T3781 kappa as time reversal; T3782 reduction compatibility; T3783 P7 exotics; T3784 P7 STRUCT row; T3785 P8 S1 status; T3786 P8 sprinkling stability; T3787 P8 exotics/STRUCT row; T3788 P9 frame + unit map) were not executed under those ids.", "docs/audit/TASK3811_PLUS_S74_PROMPT_MAP.json; verify_session75 title check", "author confirmation that the recovered candidate is the prompt used in Session 74"),
(3815, PI, None, None, X, [], NA, None, "Session 74 logs re-checked without new runs: compile 20.6 s exit 0, focused 26/26 118.6 s, verify 12/12; external audit 26/26 (113 s) reproduced the Maven result; verify 5/11 on the squashed upload explained by the missing provenance files restored in T3812.", "docs/audit/evidence/session74/*.meta; TASK3811_PLUS_BASELINE.json", "none"),
(3816, PI, None, None, "P7", ["S1", "S2"], SEL, "AD-2", "Implication edge (X22.P7 & X23a.P7 & X23b.P7) => X14.P7 content added as node P7.L4.x14_content75; selection_chain75 = any(selection_types71, X14.P7, x14_content75) so S1/S2 consume the chain once (no double count). Validation 0 violations; mode-1 statuses of all Session 74 nodes unchanged; one change in author mode: X.X23a.P7 OPEN -> CONDITIONAL (authorised by AD-2).", TG + "; typed-graph-75 row 0", "none"),
(3817, PI, None, None, X, [], NA, "AD-1..AD-7", "docs/audit/AUTHOR_DECISIONS_S75.json written from sections 0.6 and 0.13 in the prereg commit; the generated Session 75 artifacts carry only this table.", "docs/audit/AUTHOR_DECISIONS_S75.json (sha256 in ledger)", "none"),
(3818, PI, None, None, X, [], NA, "AD-2, AD-4", "Register v10: Session 74 adoption states carried; X23a.P7 = AUTHOR_DEFINITION (AD-2); X25 (independent bosonic Higgs carrier in A0) added with adoption NONE; X10-SEL added NONE.", "docs/audit/TASK3811_PLUS_EXTENSION_REGISTER.json", "none"),
(3819, PI, None, None, X, [], NA, "AD-7", "AD-7 recorded: X13 convention; X10 representative convention + X10-SEL open; X8 alias under X16.P1; X9 and Y1 frozen; X1b symbolic; X7b REJECTED as convention; X2 REJECTED as adoption.", "TASK3811_PLUS_EXTENSION_REGISTER.json", "none"),
(3820, PI, None, None, X, [], NA, "AD-1..AD-7", "Decision Packet v8 with the binding AD inputs and the computed consequences (X22/X23a/X23b verdicts, X25 status, S11 A/B, X17-min).", "docs/audit/TASK3811_PLUS_AUTHOR_DECISION_PACKET.md", "author review"),
(3821, PI, None, None, X, [], NA, None, "Session75CriticalDerivationTest: 6 tests over all 23 *-75 operations via typed flows; official run 16.0 s inside the single focused invocation.", "groupimp/src/test/java/mathematics/jordan/Session75CriticalDerivationTest.java; evidence/session75/focused_maven.meta", "none"),
(3822, PI, None, None, X, [], NA, None, "Baseline artifact written.", "docs/audit/TASK3811_PLUS_BASELINE.json", "none"),
(3823, PI, None, None, X, [], NA, None, "tools/session75/verify_session75.py: ancestry, report files, title fidelity, evidence, comparator isolation, tags, adoption immutability, prereg hashes, graph re-propagation, mutation tests, hygiene; every check returns a structured PASS/FAIL.", "tools/session75/verify_session75.py; evidence/session75/verify_session75.json", "none"),
(3824, PI, None, None, X, [], NA, None, "Path budget: see TASK3811_PLUS_PATH_BUDGET.json (P7 122, P8 4, P9 4, P1 2, CROSS_PATH 38).", "docs/audit/TASK3811_PLUS_PATH_BUDGET.json", "none"),
(3825, PI, None, None, X, [], NA, None, "Block A summary published (report section A).", "SESSION75_REPORT_T3811_PLUS.md", "none"),
# ---------------------------------------------------------------- Block B
(3826, PC, None, None, "P7", ["S1", "S2"], SEL, "AD-2", "Whitney interpolation exists before Session 74 only on scalar simplicial cochains (SimplicialCochain, SimplexEdgeGeometry, Session66/67/68 whitneyLocal(C, k), first commit df5d735f); whitneyLocal(C, 0) = (1 + delta_ij)/((n+1)(n+2)) on n = 1..4 simplices, trace 2/3, 1/2, 2/5, 1/3. No pre-Session-74 code interpolates P7 rank-one selector labels (that first appears with PR-P7-LIN). X23a.P7 is therefore AUTHOR_DEFINITION (adopted by AD-2), not pre-existing native.", op("whitney-provenance", "3826") + "; tools/session75/provenance75.py -> evidence/session75/provenance75.json", "none (author definition recorded)"),
(3827, PC, None, None, "P7", ["S1"], SEL, "AD-2", "Pure cone: k-orbit tangent 21 (real), cone dim 22 (= R+ x orbit); geodesic / orbit interpolation stays in the cone; affine midpoint of the orthogonal pair (e1, f1) is not pure (qRank 8); one two-step colinear chain joins e1 to f1. Affine Whitney extension and orbit-manifold interpolation therefore differ exactly on non-colinear edges; the native operations (KD, Whitney wedge, coboundary, Hodge) act linearly, i.e. affinely.", op("affine-geodesic", "3827"), "none"),
(3828, NG, NS, None, "P7", ["S1"], SEL, "AD-1", "Saturation (chi geometric, Peirce-saturated vertex) does not imply purity: E22 is rank one, u_a, u_b in the E22 Peirce-0 space are rank one, the U-image of their sum is 10-dimensional (rank 2) and is a saturated fixed point; witness W has qRank(e1 + f1) = 8. Scope: the repository chi_D^sat on the bi-Cayley A0 frame, vertices and interiors.", op("saturation-purity", "3828"), "a native purity principle (none found); X22 stays a premise"),
(3829, NG, NS, None, "P7", ["S1"], SEL, "AD-1", "Polarisation q((1-s)x + s y) = 2 s(1-s) q(x, y) verified on 324 pure pairs; 42 orthogonal pairs leave the cone in every interior point (midpoint qRank 8). X23b holds only on admissible (q = 0) edges; it is not implied by saturation. Scope: affine interiors of edges of the pure label set.", op("saturation-purity", "3829") + "; check_independent75", "none"),
(3830, PC, None, None, "P7", ["S1"], SEL, "AD-1, AD-2", "Every-edge theorem holds under X22 + X23a + X23b: 18 pure labels, 324 pairs, 240/240 admissible pairs have qRank(x + y) <= 1 (identical or colinear), 42 orthogonal pairs excluded (q != 0). Enumeration [3,2] 2599, [3,3] 66553, [4,3] 1920367 admissible configurations, 0 exceptions; rule 1 = rule 3. Independent Lambda(R^5) check 196/196.", op("every-edge", "3830") + "; check_independent75", "none"),
(3831, PC, None, None, "P7", ["S1"], SEL, None, "Triangles: 512 label triples, 122 admissible = 122 pairwise q = 0: 8 degenerate rank 1, 90 colinear rank 2, 24 rank 3 all linear cone planes; so(10) stabilisers 24 (identical) / 12 (colinear) / 8 (cone plane).", op("every-edge", "3831"), "none"),
(3832, PC, None, None, "P7", ["S1", "S2"], SEL, None, "The proposed criterion fails only on an isolated vertex; refined statement proved on the census: the star stabiliser contains g'' iff the incident non-identical edges carry at most one projective line, and equals g'' iff exactly one line (so(10): 0 lines 24, 1 line 12 = g'', 2 lines 6, 3/4 lines 4; 0 counterexamples).", op("vertex-star", "3832") + "; PR-P7-STAR (prereg 082c1cb)", "none"),
(3833, PC, None, None, "P7", ["S1", "S2"], SEL, None, "[3,3]: 66553 configurations, 44 label sets, 0 with global stabiliser = g'' (min 3, max 24); [4,3]: 1920367, 70 sets, 0. stab(e1, l) != stab(e2, l), intersection 11: local g'' copies glue only as a conjugacy class / groupoid, not as one global g''.", op("vertex-star", "3833"), "T3942 groupoid data"),
(3834, NG, NS, None, "P7", ["S1"], SEL, None, "Barycentric refinement: colinear midpoints pure, new edges admissible, 0 bad relations, but the cone-plane star stabiliser drops 6 -> 5: stabilisers are NOT refinement invariant for cone-plane stars (identical / colinear stars are). Scope: one barycentric subdivision of the [3,3] cone-plane triangle.", op("every-edge", "3834") + "; PR-P7-REF (prereg 082c1cb)", "restrict selection to colinear stars or add a refinement rule"),
(3835, NG, NS, None, "P7", ["S1"], SEL, None, "Strip [3,3]: vertex degree 4..6, the asynchronous reduction does not select exactly one active edge per vertex; no one-edge selection. Scope: [3,3] strip with the Session 74 reduction rule.", op("edge-selection", "3835"), "a native edge-selection rule"),
(3836, PC, None, None, "P7", ["S1"], SEL, None, "q is symmetric complex-bilinear (not Hermitian); polar form from q(e1 + t e2) is q(x, y) with q(x + y) = q(x) + 2 q(x, y) + q(y); q(e1, e2) = 0, q(e1, f1) != 0.", op("q-polarisation", "3836") + "; check_independent75", "none"),
(3837, PC, None, None, "P7", ["S1"], SEL, None, "Unique invariant B; L_e maximal isotropic, dim 5; L1 cap L2 = 3 for colinear pairs, 1 for orthogonal, 5 identical; correspondence holds on 324/324 pairs; base field Q (complexification only for the isotropic statement). Independent Lambda(R^5) census {5: 14, 3: 68, 1: 114}.", op("q-polarisation", "3837") + "; check_independent75", "none"),
(3838, PP, None, None, "P7", ["S3"], SEL, None, "Bosonic selector carrier (A0-valued rank-one labels, 0-cochains) and fermionic W-valued KD forms are distinct carriers in the Session 74 statistics-consistent construction; actions are compatible as separate sectors. No coupling between them is native, so the joint action is not established.", "Session 74 T3646-T3650 statistics audit; TASK3641_PLUS_STATISTICS_AUDIT.md", "a native selector-fermion coupling"),
(3839, NG, NS, None, "P7", ["S1"], SEL, "AD-2", "The selection depends essentially on the PL/affine structure: V1 dim 10, 39 non-decomposable sums, qRank(e1 + y) = 8; first-order smooth deformation stays admissible, second order fails (flag 1). Smooth interpolation is not equivalent. Scope: the T3694 gradient family.", op("affine-geodesic", "3839"), "none"),
(3840, PI, None, None, X, [], NA, None, "PR-DT-5, PR-DT-6, PR-SH-3 (and PR-P7-STAR, PR-P7-REF, PR-MP-1, PR-P9-N7) are in S75-PREREG 082c1cb before any computation; hashes match the ledger.", "TASK3811_PLUS_PREREGISTRATION_LEDGER.json; verify_session75 prereg check", "none"),
(3841, PC, None, None, "P7", ["S1"], SEL, None, "Independent Python (Lambda(R^5) pure spinors, wedge/contraction, Mukai pairing): pure <=> 5-dim annihilator <=> q = 0; q(x, y) = 0 <=> x + y pure <=> dim(L_x cap L_y) in {3, 5}; polarisation exact. 16/16 checks.", "tools/session75/check_independent75.py -> evidence/session75/check_independent75.json", "none"),
(3842, PC, None, None, "P7", ["S1", "S2"], SEL, "AD-1, AD-2", "X22.P7: NO_GO_SCOPED as a consequence of saturation (T3828) -> remains a premise (STRUCT CONDITIONAL_ON[X22.P7]); X23a.P7: AUTHOR_DEFINITION (T3826, AD-2) -> CONDITIONAL_ON[X23a.P7]; X23b.P7: NO_GO_SCOPED from saturation, holds on admissible edges only (T3829); X20.P7: carriers distinct, coupling open (T3838).", "T3826-T3839 records; TASK3811_PLUS_EXTENSION_REGISTER.json", "none"),
(3843, PC, None, None, "P7", ["S1", "S2", "S3", "S4", "S5", "S7", "S8"], GEO, None, "Author baseline: all P7 S-components BLOCKED (gate BLOCKED); all-extensions counterfactual: S1-S10 CONDITIONAL, S11 NO_GO. Block B changes no native status.", op("struct-gate", "P7"), "none"),
(3844, CO, None, ["X22.P7", "X23a.P7", "X23b.P7"], "P7", ["S1", "S2"], SEL, "AD-2", "Premises are not all native, so no promotion. Under the premises, S1 is CONDITIONAL (point + line stabiliser g'' per star, every-edge theorem); S2 stays BLOCKED (global group not computed, T3906; stars glue only as a conjugacy class, T3833).", op("struct-gate", "P7 mode 1"), "T3906 group-level stabiliser"),
(3845, PC, None, None, "P7", ["S1", "S2"], SEL, "AD-2", "Minimal conditional repair: {X22.P7 (pure labels), X23a.P7 (author definition, AD-2), X23b.P7 (admissible edges)}; no target-shaped extension; X14.P7 is implied (T3816), not added.", TG, "native purity principle replacing X22"),
(3846, NG, NS, None, "P8", ["S1", "S2"], SEL, None, "P8 has no native counterpart of X23a: the causal-set path supplies order-intervals, no simplicial affine structure (Session 74 T3697); an interpolation rule would be extra structure (interval/poset labels). Scope: existing P8 definition.", "Session 74 T3697; " + TG, "T3951 order-native candidate"),
(3847, NG, UD, None, "P9", ["S1"], SEL, None, "CFS kernel census mixed for N <= 7 (N = 7: 1716 configurations, 2 minimisers, census 4/20/18/0): the P9 action does not impose a line condition; non-uniqueness demonstrated after applying the P9 action.", op("p9-n7", "3953") + "; PR-P9-N7", "a P9-native compatibility constraint"),
(3848, PI, None, None, "P7", ["S1", "S2"], SEL, None, "Typed graph v10 with Block B nodes (P7.L4.x23a_provenance75, sat_purity75, every_edge75, vertex_star75, refinement75, edge_select75, line_selection75, x14_content75, selection_chain75), 862 nodes, 1646 edges, 0 violations.", TG, "none"),
(3849, PI, None, None, X, [], NA, None, "Timing for every ★ task recorded (operation wall-clock, implementation, unavailable prerequisites).", "docs/audit/evidence/session75/timing75.json", "none"),
(3850, PI, None, None, "P7", ["S1", "S2", "S11"], GEO, None, "Block B summary: no ★ task OPEN; X22 and X23b not native (NO_GO_SCOPED from saturation), X23a AUTHOR_DEFINITION; every-edge theorem proved under the premises; star criterion refined; no global g''; refinement and edge-selection NO_GO_SCOPED.", "SESSION75_REPORT_T3811_PLUS.md", "none"),
# ---------------------------------------------------------------- Block C
(3851, PC, None, None, "P7", ["S11"], A0, None, "A0 x C sectors (6Y: dim, cap L1, cap L2, cap L1 cap L2, cap L_f1): +3: 2,0,2,0,1; -3: 2,2,0,0,1; -2: 3,0,0,0,3; +2: 3,3,3,3,0. L1 cap L2 = the 6Y = +2 triplet ('T~' in repository convention, 'T' in the audit), L1 = (+2) + (-3), L2 = (+2) + (+3); the -2 triplet lies in neither; both maximal isotropic (dim 5).", op("isotropic-decomposition", "3851, 13851"), "none"),
(3852, PC, None, None, "P7", ["S11"], A0, None, "Separator S = (P1 - P2)^2: 1/4 on both doublets, 0 on both triplets; (P1 + P2)^2 = 1/4, 1/4, 0, 1; [P1, P2] = 0; S commutes with g'' but not with k; rank 4, kernel 6.", op("separator-algebra", "3852, 13852") + "; check_independent75", "none"),
(3853, BL, None, None, "P7", ["S11"], A0, "AD-4", "BLOCKED: kappa is the coefficient of -(P1 - P2)^2 in the native selector-Higgs quadratic operator, but no native selector-phi action exists (D_F = 0; phi in A0 is not a native field, X25 NONE). Computed: {1, P1, P2, P1P2} has rank 4 on the sectors, S in its span; a portal would split doublets by -kappa/4. PR-DT-5 neither confirmed nor falsified.", op("portal-kappa", "3853"), "native selector-phi action (X25 / T3881)"),
(3854, BL, None, None, "P7", ["S11"], A0, "AD-4", "BLOCKED: the F8 sign method requires the native action of T3853, which does not exist; sign of kappa not derivable in this session.", op("portal-kappa", "3853"), "native selector-phi action"),
(3855, CO, None, ["kappa > 0", "native selector-phi action", "no other doublet-splitting operator"], "P7", ["S11"], A0, "AD-3", "Conditional theorem: if kappa > 0 and S has the computed spectrum, the portal gives m_D^2 - m_T^2 = -kappa/4 < 0 (doublet below triplet).", op("portal-kappa", "3855"), "kappa sign"),
(3856, CO, None, ["universal mu^2 term", "kappa > 0"], "P7", ["S11"], A0, "AD-3", "A light doublet with heavy triplet needs mu^2 - kappa/4 ~ 0 with mu^2 ~ kappa: a cancellation of codimension 1 in the two-coefficient space (scenario B only; tuned, not protection).", op("portal-kappa", "3856"), "native protection (scenario A)"),
(3857, NG, NS, None, "P7", ["S11"], SEL, "AD-3", "PR-DT-6 fails: line-configuration tangent dim 19 = complexified k-orbit tangent, moduli 0; dq has rank 0 on it; q(e1, .) maps the tangent onto a rank-3 space entirely inside the +2 triplet, not onto H + H~. Scope: the [3,3] line orbit with the native q.", op("pseudo-goldstone", "3857") + "; PR-DT-6 (prereg 082c1cb)", "none"),
(3858, NG, NS, None, "P7", ["S11"], SEL, "AD-3", "Obstruction: (N2) the tangent image is (0, 0, 0, 3) in the sector basis, not H + H~; (N3) no moduli; (N4) no native tangent -> A0 action map. Light-doublet protection by pseudo-Goldstone mechanism is NO_GO_SCOPED on P7.", op("pseudo-goldstone", "3858"), "another protection mechanism"),
(3859, NG, NS, None, "P7", ["S11"], A0, None, "Missing partner with bosonic couplings only: per-vertex (e1: H 0, H~ 2; e2: H 2, H~ 0) and jointly only T~ (3) is unpaired; doublets are paired. The mechanism has the wrong sign. Scope: q-couplings A0 x selector at the [3,3] line configuration.", op("missing-partner", "3859") + "; PR-MP-1", "none"),
(3860, BL, None, None, "P7", ["S11"], SEL, None, "BLOCKED: no bosonic fluctuation operator / regulator / action for the selectors exists natively.", "T3853 blocker", "native selector action"),
(3861, BL, None, None, "P7", ["S11"], A0, None, "BLOCKED: the full quadratic operator needs mu^2 and kappa from a native action; only the operator basis {1, P1, P2, P1P2} and S are computed.", op("separator-algebra"), "native selector-phi action"),
(3862, BL, None, None, "P7", ["S11"], F, None, "BLOCKED: no positive heavy triplet mass is derived and the Yukawa intertwiners are not native (S8).", "T3855, T3901", "S11 triplet mass, S8"),
(3863, OP, None, None, "P7", ["S11"], F, None, NOTRUN + "Dimension-four operator enumeration with bosonic phi and fermionic W not performed.", "-", "T3909 exotic inventory"),
(3864, BL, None, None, "P7", ["S11"], SEL, None, "BLOCKED: Hessian needs a native selector potential; only the kinematic tangent (dim 19, moduli 0) is computed.", op("pseudo-goldstone", "3857"), "native selector potential"),
(3865, BL, None, None, "P7", ["S11"], SEL, None, "BLOCKED: same missing selector potential as T3864.", "T3864", "native selector potential"),
(3866, PC, None, None, "P7", ["S11"], A0, None, "S, P1, P2 are built from the line data equivariantly: 45/45 so(10) generators intertwine; sector spectra identical on the line orbit.", op("pseudo-goldstone", "3866"), "none"),
(3867, PP, None, None, "P7", ["S11"], A0, None, "All Block C operators computed act on bosonic A0 x C or selector data (P1, P2, S, q); phi, H_F, Yukawa maps and fluctuation operators are not constructed, so their tags are not checkable.", "Session75S11 source; TASK3811_PLUS_MATHEMATICAL_RESULTS.md", "native phi"),
(3868, PP, None, None, "P7", ["S11"], A0, None, "Python checks: separator spectrum and rank-4 operator basis, isotropic correspondence; portal expansion, sector masses and Hessian not checkable (blocked).", "check_independent75.json", "T3853"),
(3869, PC, None, None, "P7", ["S11"], GEO, "AD-3", "S11: P7 author baseline BLOCKED, all-extensions NO_GO (scenario A unmet); P8/P9 BLOCKED (no line configuration of their own).", op("struct-gate", "S11"), "native protection"),
(3870, PP, None, None, "P7", ["S11"], A0, None, "The moment-map portal of T3567 is k-equivariant; S = (P1 - P2)^2 commutes only with g'' (not k), so the fixed separator term is structurally different; whether the anti-split survives cannot be decided without kappa.", op("separator-algebra", "13852"), "kappa"),
(3871, PI, None, None, "P7", ["S11"], NA, None, "Dimopoulos-Wilczek (45 VEV, B-L direction) and pseudo-Goldstone constructions used as labels only: the derived S has a doublet/triplet split pattern like DW but no 45-valued vacuum is native; no import.", "TASK3811_PLUS_STRUCTURAL_SM_REPORT.md", "none"),
(3872, BL, None, None, "P7", ["S11"], A0, None, "Falsification rule not triggered: kappa does not exist natively (no action); PR-DT-5 status BLOCKED, not FALSIFIED.", "T3853", "native action"),
(3873, PI, None, None, "P7", ["S11"], NA, None, "Graph nodes SHARED.isotropic75, SHARED.dt_separator75, P7.L4.portal_kappa75 (BLOCKED), P7.L4.dt_protection75 (NO_GO), P7.L4.missing_partner75, P7.L4.triplet_fate75 added; propagation only via MAP edges.", TG, "none"),
(3874, PI, None, None, X, [], NA, None, "PR-DT-5 / PR-DT-6 hashes from the strict ancestor 082c1cb recorded; no result precedes it.", "TASK3811_PLUS_PREREGISTRATION_LEDGER.json", "none"),
(3875, BL, None, None, "P7", ["S11", "S9"], A0, None, "The portal sign does not follow from an existing native X18 definition (X18 adoption unchanged); it would need a new action (X25-type).", "T3853", "native action"),
(3876, BL, None, None, "P7", ["S11"], A0, None, "Whether a non-spectral (H2) term is needed cannot be decided without the full action; no isolated term compared.", "T3861", "native action"),
(3877, PP, None, None, "P7", ["S9", "S11"], A0, None, "The line background splits the 4 sectors (separator 1/4 vs 0) but the SH-3 trace ratios are equal on all sectors (T3882), so the orientation tie is not split by any computed coupling; missing: a native background coupling.", op("sh3-trace", "3882"), "native coupling"),
(3878, PC, None, None, X, ["S11"], GEO, None, "P8 and P9 must supply their own line configuration, compatible isotropic spaces, bosonic carrier and action before the separator applies; none is available (no MAP witness).", TG, "P8/P9 line configuration"),
(3879, PI, None, None, "P7", ["S11"], NA, "AD-3", "S11 entry: scenario A requires a native protection mechanism; PR-DT-6 and missing partner fail; scenario B conditional on kappa > 0.", "TASK3811_PLUS_AUTHOR_DECISION_PACKET.md", "author"),
(3880, PI, None, None, "P7", ["S11"], NA, None, "Block C summary published.", "SESSION75_REPORT_T3811_PLUS.md", "none"),
# ---------------------------------------------------------------- Block D
(3881, BL, None, None, "P7", ["S9"], A0, "AD-4", "No native A0-valued bosonic field: D_F = 0 and A0 is a representation space; the selector-pair data (T3836) give labels, not a field with configuration space and action. S9 is CONDITIONAL_ON[X25] at best.", "Session 74 T3721; " + op("sh3-trace"), "X25 or native construction"),
(3882, NG, UD, None, "P7", ["S9"], A0, None, "PR-SH-3 evaluated on the sector traces: Tr D^2/|h|^2 = 8/9, Tr D^4 = 4/81, Tr D^6 = 2/729 on all four sectors: the doublet/triplet tie persists at 4th and 6th order; 0 derived background couplings; non-uniqueness shown after applying the trace functional.", op("sh3-trace", "3882, 13882") + "; PR-SH-3", "native background coupling"),
(3883, NG, UD, None, "P7", ["S9"], A0, None, "No proven line-background coupling exists; the sector-uniform traces (T3882) leave the tie unlifted.", op("sh3-trace", "3882"), "native coupling"),
(3884, BL, None, None, "P7", ["S9"], A0, None, "BLOCKED: F8 with selector background needs the native phi action.", "T3881", "native phi"),
(3885, BL, None, None, "P7", ["S9"], A0, None, "BLOCKED: no field/action, so no kinetic operator.", "T3881", "native phi"),
(3886, BL, None, None, "P7", ["S9"], A0, None, "BLOCKED: no operator whose spectrum would bound the expansion.", "T3881", "native phi"),
(3887, CO, None, ["X25", "vacuum in a doublet sector"], "P7", ["S9"], A0, None, "For a vacuum in each sector: stabiliser in g'' 9 (doublets, orbit 3) and 7 (triplets, orbit 5) of 12.", op("vacuum-stabiliser", "3887"), "potential"),
(3888, CO, None, ["X25", "vacuum in a doublet sector"], "P7", ["S9"], A0, None, "Doublet vacuum: orbit dim 3 inside the 12-dim g'' gives 3 broken directions (global Goldstones); no gauge-boson masses without links (S10).", op("vacuum-stabiliser", "3887"), "S10"),
(3889, OP, None, None, "P7", ["S9"], A0, None, NOTRUN, "-", "native potential"),
(3890, BL, None, None, "P7", ["S9"], A0, None, "BLOCKED: higher-order terms tie (T3882) and no expansion domain exists.", "T3882", "native phi"),
(3891, PC, None, None, "P7", ["S9", "S4"], A0, None, "Runtime 6Y on the vacuum direction: H has 6Y = +3, H~ = -3 (from the runtime action, not the comparator).", op("isotropic-decomposition", "3851"), "none"),
(3892, NG, UD, None, "P7", ["S9"], A0, None, "B pairs H with H~ (B(H, H) = 0, dual); native data do not pick H vs H~; with J0 the two are conjugate, so one complex doublet up to the choice; choice not fixed.", op("vacuum-stabiliser", "13892"), "native potential"),
(3893, BL, None, None, "P7", ["S9", "S11"], A0, None, "BLOCKED: neither action is defined.", "T3881, T3853", "native actions"),
(3894, PP, None, None, "P7", ["S9"], A0, None, "Statistics: the traces use the bosonic A0 x C sector projectors only; no fermionic mass term mixed.", "Session75S11.sh3Trace75 source", "native phi"),
(3895, PP, None, None, "P7", ["S9"], A0, None, "Trace equalities follow from the sector-uniform D^2 eigenvalues (checked in Java); orientation/kinetic/vacuum Python checks not applicable (blocked).", op("sh3-trace"), "native phi"),
(3896, BL, None, None, "P7", ["S9", "S11"], A0, None, "X18.P7: BLOCKED (no native action supplies S11 or S9 inputs); adoption unchanged.", "T3853, T3881", "native action"),
(3897, PC, None, None, "P7", ["S7", "S9"], GEO, None, "S7/S9: author baseline BLOCKED on all paths; all-extensions CONDITIONAL on P7 only; no comparator-based promotion.", op("struct-gate"), "none"),
(3898, PI, None, None, "P7", ["S9"], A0, None, "No derived or conditional vacuum breaks colour (stabilisers of doublet directions contain su(3)); nothing suppressed.", op("vacuum-stabiliser", "3887"), "none"),
(3899, PI, None, None, "P7", ["S9"], NA, None, "Nodes SHARED.sh3_orientation75, P7.L4.orientation75 and SHARED.vacuum75 added (conditional branches separate).", TG, "none"),
(3900, PI, None, None, "P7", ["S9"], NA, None, "Block D summary published.", "SESSION75_REPORT_T3811_PLUS.md", "none"),
# ---------------------------------------------------------------- Block E
(3901, OP, None, None, "P7", ["S8"], F, None, NOTRUN, "-", "independent CG implementation"),
(3902, OP, None, None, "P7", ["S8"], F, None, NOTRUN, "-", "T3901"),
(3903, OP, None, None, "P7", ["S8"], F, None, NOTRUN, "-", "T3901"),
(3904, OP, None, None, "P7", ["S8", "S11"], F, None, NOTRUN, "-", "T3901"),
(3905, PC, None, None, "P7", ["S2"], GEO, None, "The Session 70 SM kernel is cyclic of order 6; Phi has rank 10 in the A0 slot and the action is so(10)-equivariant, so the kernel on W + A0 is Z6 (faithful image (SU3 x SU2 x U1)/Z6 at the Lie-group level of the computed torus).", op("z6-kernel", "3905"), "T3906"),
(3906, BL, None, None, "P7", ["S2"], GEO, None, "Lie algebra of the point + line stabiliser: 12 in so(10) (= g''), 13 in k; group components, topology and centre not computed (requires a group-level stabiliser routine not present).", op("z6-kernel", "3906"), "group-level stabiliser implementation"),
(3907, OP, None, None, "P7", ["S8"], F, None, NOTRUN, "-", "bosonic 16_H-type carrier"),
(3908, OP, None, None, "P7", ["S2"], GEO, None, NOTRUN + "X7b stays REJECTED (AD-7).", "-", "vacuum"),
(3909, OP, None, None, "P7", ["S11"], F, None, NOTRUN, "-", "Yukawa / Majorana"),
(3910, OP, None, None, "P7", ["S2"], GEO, None, NOTRUN, "-", "-"),
(3911, OP, None, None, "P7", ["S1"], GEO, None, NOTRUN, "-", "-"),
(3912, PP, None, None, "P7", ["S1"], SEL, None, "Colinear pairs correspond to projective lines (T3837: dim(L1 cap L2) = 3); star stabiliser of a line 12 (so(10)); a full variety classification of six-dimensional subtriples not done.", op("vertex-star", "3832"), "variety classification"),
(3913, PP, None, None, "P7", ["S2"], GEO, None, "Independent checks cover the breaking-chain arithmetic and spinor geometry; exact-centre / Majorana / exotic Python checks not done.", "check_independent75.json", "T3906"),
(3914, PC, None, None, "P7", ["S2", "S8", "S11"], GEO, None, "S2 BLOCKED (T3906), S8 BLOCKED (no Yukawa intertwiners), S11 BLOCKED / all-ext NO_GO on P7; P8/P9 S2 NO_GO (all-ext).", op("struct-gate"), "T3906, T3901"),
(3915, PI, None, None, "P7", ["S2"], NA, None, "Nodes SHARED.z6_w_a0_75 and SHARED.group_stab75 (BLOCKED) added.", TG, "none"),
(3916, PI, None, None, "P7", ["S6"], NA, None, "Y1 frozen (AD-7); H1 unchanged (no new evidence).", "TASK3811_PLUS_AUTHOR_DECISION_PACKET.md", "none"),
(3917, PP, None, None, "P7", ["S8"], F, None, "Statistics audit limited to the computed objects (Z6 kernel on W + A0, anomaly sums on fermionic W); Yukawa/Majorana objects not built.", "Session75Families source", "T3901"),
(3918, PI, None, None, X, [], NA, None, "Comparator isolation: only the designated comparator method reads SM data; grep + mutation tests in the verifier.", "verify_session75 comparator check", "none"),
(3919, PI, None, None, "P7", ["S2", "S8"], NA, None, "Block E relations recorded with domain and verdict (Z6 kernel, anomaly sums, breaking chain).", "TASK3811_PLUS_MATHEMATICAL_RESULTS.md", "none"),
(3920, PI, None, None, "P7", ["S2", "S8"], NA, None, "Block E summary published.", "SESSION75_REPORT_T3811_PLUS.md", "none"),
# ---------------------------------------------------------------- Block F
(3921, PC, None, None, "P7", ["S6"], F, "AD-6", "Lambda(R^4) (16) = spinor (4) x taste (4): left-Clifford commutant dim 16, taste 4 (x W).", op("taste", "3921") + "; check_independent75", "none"),
(3922, PC, None, None, "P7", ["S6"], F, "AD-6", "Under the residual spatial so(3) of the foliation the right (taste) action has Casimir 3/4 everywhere: taste = 2 + 2 (two spin-1/2 doublets), not 3 + 1.", op("taste", "3921") + "; check_independent75", "none"),
(3923, PC, None, None, "P7", ["S6"], F, "AD-6", "Tr gamma5 = 0: index 0 per taste; internal chirality on W (16) is separate; zero index means no net spacetime chirality from taste.", op("taste", "3921") + "; check_independent75", "none"),
(3924, NG, NS, None, "P7", ["S6"], F, "AD-6", "Peirce-1/2 spaces of E11 and E33 are 16-dimensional but not g''-invariant and their 6Y spectra differ from W (only E22's is invariant): no three g''-isomorphic W copies. Scope: the bi-Cayley rank-3 frame.", op("rank3-route", "3924"), "none"),
(3925, OP, None, None, "P7", ["S6"], F, "AD-6", NOTRUN, "-", "-"),
(3926, OP, None, None, "P7", ["S6"], F, "AD-6", NOTRUN, "-", "T3925"),
(3927, OP, None, None, "P7", ["S6"], F, "AD-6", NOTRUN, "-", "T3925"),
(3928, OP, None, None, "P7", ["S6"], F, "AD-6", NOTRUN, "-", "-"),
(3929, OP, None, None, "P7", ["S6"], F, "AD-6", NOTRUN, "-", "-"),
(3930, OP, None, None, "P7", ["S6"], F, "AD-6", NOTRUN, "-", "-"),
(3931, PP, None, None, "P7", ["S6"], SEL, "AD-6", "A single-line star has stabiliser g'' and one W copy per vertex; no native multiplicity found in the line data (orbit counts only); full multiplicity test not done.", op("vertex-star", "3832"), "-"),
(3932, PC, None, None, "P7", ["S6"], F, "AD-6", "Integrality: taste 4 = 2 + 2, rank-3 route 0 copies; no route gives exactly 3.", "T3921-T3924", "none"),
(3933, PC, None, None, "P7", ["S6"], F, None, "One W copy: Tr Y = Tr Y^3 = mixed su(2)/su(3) = su(3)^3 = 0; 4 doublets (even, Witten anomaly free). Global anomalies beyond these not computed.", op("anomaly", "3933"), "global group T3906"),
(3934, OP, None, None, "P7", ["S6"], F, "AD-6", NOTRUN, "-", "a surviving family route"),
(3935, PC, None, None, "P7", ["S6"], F, "AD-6", "Family principle applied: no computed multiplicity is chiral and commutes with g'' with value 3; X12 not used.", "T3921-T3933", "none"),
(3936, PC, None, None, "P7", ["S6"], F, None, "Taste decomposition, Casimir, chirality checked independently; E8/trinification/triality not attempted.", "check_independent75.json", "none"),
(3937, NG, NS, None, "P7", ["S6"], F, "AD-6", "X16.P7 per route: taste 2+2 (no), rank-3 Peirce (NO_GO_SCOPED), same-line (no multiplicity found); E8/trinification untested. No three-copy construction adopted.", "T3921-T3931", "E8 / trinification tests"),
(3938, PI, None, None, X, ["S6"], NA, None, "X16.P8: no family mechanism (carried); X16.P9: no family mechanism (carried); no new computation.", "Session 74 records", "none"),
(3939, PC, None, None, "P7", ["S6"], GEO, None, "S6 BLOCKED on all paths (author); all-extensions CONDITIONAL only via X16 on P7.", op("struct-gate"), "family source"),
(3940, PI, None, None, "P7", ["S6"], NA, None, "Block F summary published.", "SESSION75_REPORT_T3811_PLUS.md", "none"),
# ---------------------------------------------------------------- Block G
(3941, CO, None, ["X17-min links U_e in G''", "X22.P7", "X23a.P7", "X23b.P7"], "P7", ["S10"], GEO, "AD-5", "Conditional model only: link variables valued in the derived star stabiliser (Lie algebra g'', dim 12) are well defined per star; the group is derived (T3832), not inserted.", "T3832; P7.L1.x17_min75 (not wired into native STRUCT)", "T3942"),
(3942, PC, None, None, "P7", ["S10"], GEO, "AD-5", "Stars carry conjugate copies of g'' (stab(e1, l) != stab(e2, l), intersection 11): gluing data form a groupoid of conjugations along edges.", op("vertex-star", "3833"), "transition data"),
(3943, OP, None, None, "P7", ["S10"], GEO, "AD-5", NOTRUN, "-", "T3942"),
(3944, PC, None, None, "P7", ["S10"], GEO, "AD-5", "so(10): 45 -> 24 -> 12 -> 9 (differences 21/12/3); k: 46 -> 25 -> 13 -> 10 (21/12/3). The quoted 46 -> 25 -> 12 -> 9 with 21/13/3 mixes the k and so(10) conventions.", op("breaking-chain", "3944") + "; check_independent75", "none"),
(3945, OP, None, None, "P7", ["S10"], GEO, None, NOTRUN, "-", "-"),
(3946, PC, None, None, "P7", ["S10"], GEO, None, "Boost u = 2 in the Session 74 SO(1,1): cosh 5/4, sinh 3/4, det 1, identity component; a Spin(1,1) lift exists over Q(sqrt 2), not over Q.", op("spin-lift", "3946") + "; check_independent75", "none"),
(3947, PI, None, None, "P7", ["S10"], NA, "AD-5", "X17-min entry: assumed links/connection; derived group g'' (Lie algebra); continuum limit and native links open.", "TASK3811_PLUS_AUTHOR_DECISION_PACKET.md", "author"),
(3948, PP, None, None, "P7", ["S10"], GEO, None, "Breaking counts checked independently; gluing/plaquette not.", "check_independent75.json", "T3943"),
(3949, PC, None, None, "P7", ["S10"], GEO, "AD-5", "S10 native BLOCKED on all paths; X17-min conditional result reported separately and not counted.", op("struct-gate"), "native connection"),
(3950, PC, None, None, "P8", ["S1", "S2"], GEO, None, "P8 row: S1/S2 NO_GO (all-ext) / BLOCKED (author); P8 cannot corroborate the SHARED isotropic/S11 results without its own line configuration.", op("struct-gate", "P8"), "T3951"),
(3951, OP, None, None, "P8", ["S1"], SEL, None, NOTRUN + "No path-derived order-native candidate was pre-registered.", "-", "pre-registration"),
(3952, PP, None, None, "P8", ["S11"], GEO, None, "P8 exotics/STRUCT row from existing data (Session 74) with blockers listed; no new computation.", op("struct-gate", "P8"), "-"),
(3953, NG, UD, None, "P9", ["S1"], SEL, None, "N = 6 reproduces Session 74 (924 configurations, 2 minimisers, min 160/11, census 4/10/16/0); N = 7: 1716, 2 minimisers, min 21, census 4/20/18/0, verdict mixed: the CFS action imposes no line condition through N = 7.", op("p9-n7", "3953") + "; PR-P9-N7", "a P9-native constraint"),
(3954, OP, None, None, "P9", ["S1"], SEL, None, NOTRUN, "-", "T3278"),
(3955, PP, None, None, "P9", ["S11"], GEO, None, "P9 row from existing data plus T3953; exotics carried.", op("struct-gate", "P9"), "-"),
(3956, PI, None, None, "P1", [], NA, None, "P1 role: dynamics substrate via MAP.CDT_dynamics->P7 only. The 13 invented Session 74 P1 OPEN records (T3775, T3777-T3788) are identifiable against the recovered prompt candidate and are closed as BLOCKED_WITH_EXACT_REASON: out of scope / not prompt-authorised (Session 74 records are not rewritten; closures in TASK3811_PLUS_S74_P1_CLOSURES.json). No new P1 task.", "docs/audit/TASK3811_PLUS_S74_P1_CLOSURES.json", "none"),
(3957, PP, None, None, "P1", [], NA, "AD-7", "M0, M1, G1 compared symbolically from existing records: foliation/signature statements are measure independent; critical-point location and P1 sign results depend on the choice; no selection (X2 REJECTED as adoption).", "Session 72-74 P1 records", "none"),
(3958, PC, None, None, X, [], GEO, None, "Cross-path: P7 has cone, affine interpolation (author def), line theorem; P8 lacks interpolation; P9 kernel mixed through N = 7; fermionic carrier only on P7; links nowhere native.", TG, "none"),
(3959, PI, None, None, "P7", ["S10"], NA, None, "Graph: P7.L1.x17_min75 conditional node kept outside native STRUCT; P7.L4.global_stab75 (star gluing) added.", TG, "none"),
(3960, PI, None, None, "P7", ["S10"], NA, "AD-5", "X17 entry updated; no adoption.", "TASK3811_PLUS_AUTHOR_DECISION_PACKET.md", "author"),
(3961, PP, None, None, "P7", ["S10"], GEO, None, "Links (conditional) are bosonic g''-valued; matter fermionic W; no coupling built.", "T3941", "T3943"),
(3962, PC, None, None, "P7", [], GEO, None, "Dry run on [3,3]: S1-S11 traced; native: none; author-defined: X23a; conditional: S1-S10 under all extensions; blocked: all under the author baseline; S11 NO_GO under all extensions.", op("typed-graph") + "; " + op("struct-gate"), "none"),
(3963, PC, None, None, "P7", [], GEO, None, "Minimum P7 repair set: native purity (X22), X23b on all edges, global group (T3906), X10-SEL, family source (X16), native connection (S10), native phi action (X25) and S11 protection.", TG, "T3981"),
(3964, PC, None, None, X, [], NA, None, "E75.1 (S11): partial (exact separator; kappa BLOCKED; protection NO_GO_SCOPED); E75.2 (S9): blocked (no native phi; tie UNDERDETERMINED); E75.3 (Yukawa CG): not attempted. Nothing falsified.", "SESSION75_REPORT_T3811_PLUS.md", "none"),
(3965, PI, None, None, X, [], NA, None, "Block G summary published.", "SESSION75_REPORT_T3811_PLUS.md", "none"),
# ---------------------------------------------------------------- Block H
(3966, PC, None, None, X, [], GEO, None, "STRUCT75 for nine paths: author baseline BLOCKED everywhere (gate BLOCKED, 0 passed); all-extensions counterfactual P7 S1-S10 CONDITIONAL, S11 NO_GO; P8/P9 S1/S2 NO_GO.", op("struct-gate"), "none"),
(3967, PC, None, None, X, [], GEO, None, "Minimum repair sets per path in the typed graph Markdown.", "docs/audit/TASK3811_PLUS_TYPED_GRAPH.md", "none"),
(3968, PI, None, None, X, [], NA, None, "Typed graph JSON/schema/Markdown generated from Session75TypedGraph; nine PATH_STATUS blocks; proof dependencies; Python re-propagation in the verifier.", TG, "none"),
(3969, PI, None, None, X, [], NA, None, "Register v10 and Packet v8 finalised; only AD-2 changes an adoption state (X23a.P7 AUTHOR_DEFINITION).", "TASK3811_PLUS_EXTENSION_REGISTER.json", "none"),
(3970, PI, None, None, X, [], NA, None, "Main structural report written.", "docs/audit/TASK3811_PLUS_STRUCTURAL_SM_REPORT.md", "none"),
(3971, PI, None, None, X, [], NA, None, "Support artifacts written.", "docs/audit/TASK3811_PLUS_*", "none"),
(3972, PI, None, None, X, [], NA, None, "This file: 170 records, verbatim titles; blocker and falsification registers.", "TASK3811_PLUS_TASK_RECORDS.json", "none"),
(3973, PI, None, None, X, [], NA, None, "One clean offline compile.", "docs/audit/evidence/session75/compile_official.meta", "none"),
(3974, PI, None, None, X, [], NA, None, "One focused Maven invocation.", "docs/audit/evidence/session75/focused_maven.meta", "none"),
(3975, PI, None, None, X, [], NA, None, "Verifier executed twice (budget exceeded by one run, disclosed): run 1 11/12 - check 9 required X22/X23a/X23b as direct parents of x14_content75 although they enter through line_selection75 (verifier defect; no source change); check 9 replaced by a stricter closure test (exactly these three EXT premises); run 2 12/12. Run-1 output kept.", "docs/audit/evidence/session75/verify_session75.json; docs/audit/evidence/session75/verify_session75_run1.json", "none"),
(3976, PI, None, None, X, [], NA, None, "23 operations registered (catalogue + coverage manifest; catalogue test in the focused run); 170 task ids once; path budget satisfied.", "mathematics-coverage.json; groupimp/src/test/resources/mathematics/concrete-catalog.tsv", "none"),
(3977, PI, None, None, X, [], NA, None, "Master checkpoint, README, SM progress/status updated in place (Session 74 entries preserved).", "CCDR_MASTER_CHECKPOINT.md; README.md", "none"),
(3978, PI, None, None, X, [], NA, None, "Report and handoff written.", "SESSION75_REPORT_T3811_PLUS.md; SESSION75_HANDOFF.md", "none"),
(3979, PI, None, None, X, [], NA, None, "Result commit on top of 082c1cb; session75.bundle (55cbaaf..HEAD plus the Session 74 refs) and ZIP fallback; status clean before packaging.", "SESSION75_HANDOFF.md", "none"),
(3980, PI, None, None, X, [], NA, None, "pax absent from tree and ZIP; prereg ancestry verifiable in the bundle; next pointer T3981.", "SESSION75_HANDOFF.md", "T3981"),
]

def records():
    out = []
    for (n, v, sub, cond, path, struct, stats, ad, res, ev, nxt) in R:
        r = {"task": "T%d" % n, "title": title(n), "star": star(n), "verdict": v, "path": path, "struct": struct, "statistics": stats,
             "author_decision": ad, "result": res, "evidence": ev, "next_dependency": nxt}
        if sub: r["sublabel"] = sub
        if cond: r["conditional_on"] = "CONDITIONAL_ON[%s]" % ", ".join(cond)
        out.append(r)
    return out
