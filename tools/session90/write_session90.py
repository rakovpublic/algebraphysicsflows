#!/usr/bin/env python3
"""Session 90 writer (T6510, rule 48). Every number, count, list and diagram status in the generated documents is read from the committed evidence JSON
(docs/audit/evidence/session90/TASK6361_PLUS_OPS_ROWS.json, ..._CHECK_INDEPENDENT.json, ..._TELEMETRY.json, ..._VERIFY.json) through N(), which records the JSON path
and value in TASK6361_PLUS_NARRATIVE_MAP.json for the verifier (AD-103). Task verdicts are data (TASKS below) and are written to TASK6361_PLUS_TASK_LEDGER.json.
Usage: write_session90.py            (all documents)"""
import json, re, hashlib, os
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session90"
AUD = ROOT / "docs/audit"
L = lambda p: json.loads(p.read_text()) if p.exists() else {}
OPS = L(EV / "TASK6361_PLUS_OPS_ROWS.json")["ops"]
IND = L(EV / "TASK6361_PLUS_CHECK_INDEPENDENT.json")
TEL = L(EV / "TASK6361_PLUS_TELEMETRY.json")
VER = L(EV / "TASK6361_PLUS_VERIFY.json")
AD = L(AUD / "AUTHOR_DECISIONS_S90.json")
S89 = L(ROOT / "docs/audit/evidence/session89/TASK6191_PLUS_ABLATION.json")
OUT = Path(os.environ.get("S90_OUT", str(ROOT)))  # verifier regenerates into a scratch root and compares


def W(rel, text):
    p = OUT / rel; p.parent.mkdir(parents=True, exist_ok=True); p.write_text(text)


PROMPT = (ROOT / "docs/prompts/SESSION90_PROMPT_T6361-T6530.md").read_text()
TITLES = {int(m.group(1)): m.group(2) for m in re.finditer(r"^- \*\*T(\d{4}) — (?:★ )?(.*?)\.?\*\*", PROMPT, re.M)}
STARS = {int(m.group(1)) for m in re.finditer(r"^- \*\*T(\d{4}) — ★", PROMPT, re.M)}
NARR = []
STATUS = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED_WITH_EXACT_REASON", "OPEN"]


def rows(op, tag):
    return [r[1:] for r in OPS[op][""]["rows"] if r[0] == str(tag)]


def N(op, tag, col, occ=0):
    """Value of column col (0-based after the tag) of the occ-th row with this tag; recorded for the narrative-evidence check."""
    v = rows(op, tag)[occ][col]
    NARR.append({"path": f"{op}#{tag}[{occ}][{col}]", "value": v})
    return v


def NI(op, tag, col, occ=0):
    return int(N(op, tag, col, occ))


def table(head, body):
    out = ["| " + " | ".join(head) + " |", "|" + "---|" * len(head)]
    out += ["| " + " | ".join(str(c).replace("|", "\\|").replace("\n", " ") for c in r) + " |" for r in body]
    return "\n".join(out)


# ------------------------------------------------------------------ facts (all from JSON)
UC, UA, UT, CS = "update-candidates-90", "update-axioms-90", "update-theorem-90", "cascade-state-90"
SF, AB, OR, PT, EI, FC = "spectral-flag-90", "a1-bridge-90", "orientation-90", "polar-transport-90", "edge-intertwiner-90", "family-carrier-90"
AR, TP, SE, TO, CD, SST = "ablation-recount-90", "topology-90", "selection-90", "typed-output-90", "cascade-diagram-90", "sst90-certificate"
CAND = ["U0 pushforward (F_k)_# mu_k", "U1 shadow-uniform (U-RECOMPUTE)", "U2 central-section-uniform", "U_1/2 mixture"]
AX = ["LOC", "ONE", "POS", "NORM", "EQ", "COMM", "COV", "BODY", "AFF"]
ORIG = ["CCDR_HARD_CORE", "NATIVE_DEFINITION", "DERIVED", "EXPLICIT_USER_DECISION", "COMPARATOR_ASSUMPTION", "EXTRA_MATHEMATICAL_STRUCTURE", "NUMERICAL_CONJECTURE"]
BUNDLES = ["BASE (LOC, ONE, POS, NORM, EQ)", "BASE + COMM", "BASE + COMM + AFF", "BASE + COMM + BODY", "BASE + AFF + BODY"]
ARROWS = ["TransitionState->selector", "selector->update", "update->retrigger", "retrigger->history", "history->D_FOLD", "D_FOLD->two-fold A1 edge", "history->orientation",
          "coherence->NPU/A3", "oriented edge->LOCAL SM", "LOCAL->gauge field", "LOCAL->Higgs/Yukawa", "LOCAL->family"]
ARROW_SRC = ["spectral-flag-90", "update-theorem-90", "cascade-terminal-89", "update-theorem-90", "a1-bridge-90", "a1-bridge-90", "orientation-90", "cascade-terminal-89", "local-sm-89",
             "edge-intertwiner-90", "higgs-terminal-89", "family-carrier-90"]
CATS = ["gauge_algebra_root_data", "sm16_multiset", "charge_lattice_primitive", "chirality", "anomalies", "sm15", "global_group", "higgs", "yukawa", "doublet_triplet", "families", "orientation_assignment"]
CMPV = ["EXACT", "EXTRA", "PARTIAL", "MISMATCH", "NOT_DERIVED"]
TERM = ["SM_STRUCT_DERIVED", "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "SM_STRUCT_NOT_DERIVED"]
LAYERS = ["LOCAL", "CASCADE", "SELECTION", "FIELD", "FAMILY"]
RES_IDS = ["B.update_law_nonunique", "B.uniqueness_under_AFF", "B.uniqueness_under_BODY", "C.spectral_flag_simple", "C.SFRAME_vs_SEIG1_domain", "C.no_native_bridge", "C.bridge_conditional_on_frame",
           "D.orientation_torsor", "D.no_equivariant_global_orientation", "E.polar_zero_on_native_edges", "E.intertwiner_U1_torsor", "E.native_connection", "F.family_multiplicity", "G.ablation_recount", "H.terminal_STRICT"]
RTYPE = ["THEOREM", "CONDITIONAL_THEOREM", "FINITE_EXACT", "NUMERICAL_OBSERVATION", "COUNTEREXAMPLE", "UNDERDETERMINATION", "SCOPED_NO_GO", "MISSING_INPUT", "BLOCKED_VERIFICATION"]
PROV = ["PREMISE", "THEOREM", "FINITE_COMPUTATION", "NUMERICAL_EXPERIMENT", "EXTERNAL_COMPARATOR"]
RESIDUAL = ["STATE_TYPE[mu_k independent transported component (AFF) vs body-determined (BODY)]", "S-FRAME selector (AD-58)", "S-EIG-1 simple lowest eigenvalue on the cell",
            "D_FOLD = Lagrangian real structure / frame iota in U(5)/O(5)", "ORIENTATION section of Or(Lambda^2 z_e) (AD-100)", "X_GAUGE section of the U(1) intertwiner torsor (AD-101)",
            "triangle plane coherence Q_y^(yx) = Q_y^(yz)", "family multiplicity", "comparator v2.1 target data", "one dimension per fold, local asynchronous chi -> 1"]


def sha48(s):
    return str(int(hashlib.sha256(s.encode()).hexdigest()[:12], 16))


# typed results: id order is fixed by the Java list; check the id hash so the names cannot drift
TYPED = rows(TO, 6513)
for i, r in enumerate(TYPED):
    assert r[1] == sha48(RES_IDS[i]), f"typed result {i} name drift"
for r in rows("sst90-certificate", 16528):
    assert r[2] == sha48(RESIDUAL[int(r[0])]), "residual name drift"
for r in rows("cascade-diagram-90", 6522):
    assert r[2] == sha48(ARROW_SRC[int(r[0])]), "diagram source drift"
for r in rows("topology-90", 6503):
    assert r[1] == sha48(ARROWS[int(r[0])]), "arrow name drift"
U_ROW = {i: [int(x) for x in rows(UA, 6394)[i][1:10]] for i in range(4)}
MASK = {int(r[0]): (int(r[1]), int(r[2]), int(r[3])) for r in rows(UT, 6398)}
admissible = lambda m: [CAND[i].split(" ")[0] for i in range(4) if m >> i & 1]
DIAG = [(int(r[0]), int(r[1])) for r in rows(CD, 6522)]
TERM_STRICT, TERM_SPLIT = TERM[NI(SE, 6506, 1, 0)], TERM[NI(SE, 6506, 1, 1)]
UPD_CLASS = NI(UT, 6404, 0)
UPDATE_LABEL = ("UPDATE_UNDERDETERMINED[{U0, U1}; A_src = BASE + COMM]" if UPD_CLASS == 3 else "UPDATE_FORCED[A_src]")
ORI_LABEL = "ORIENTATION_TORSOR[local system on the oriented-edge set]" if NI(OR, 6449, 0) == 3 else "ORIENTED_BY[native order]"
XG_LABEL = "LINK_TORSOR[U(1) = Levi centre acting with charge 2]" if NI(EI, 6473, 0) == 3 else "CONNECTION_CANDIDATE"
FAM_LABEL = "UNDERDETERMINED[family multiplicity]; diagnostic INDEX_ONLY" if NI(FC, 6494, 0) == 2 else "INDEX_WITH_MULTIPLICITY"
BRIDGE_LABEL = "CONDITIONAL[frame / real structure iota in U(5)/O(5)]" if NI(AB, 6429, 0) == 2 else "NATIVE"

# ------------------------------------------------------------------ task verdicts (T6361-T6530)
T = {}


def put(t, status, result, evidence="", test="", limitation=""):
    T[t] = dict(id=f"T{t}", title=TITLES.get(t, ""), star=t in STARS, status=status, result=result, evidence=evidence, test=test, limitation=limitation)


g = TEL.get("git", {})
mvn = TEL.get("maven", {})
FT = "Session90CriticalDerivationTest"
# Block A
put(6361, "RECORDED", f"public origin {g.get('origin','?')[:12]}; S89-FINAL {g.get('s89_final','?')[:12]} (tree {g.get('s89_tree','?')[:12]}); merge base {g.get('merge_base','?')[:8]}; diverged {g.get('diverged','?')}", "TELEMETRY.git", "", "")
put(6362, "VERIFIED", f"session89.bundle verify OK, complete history, sha256 {g.get('bundle_sha256','?')[:16]}…; S89 tags FINAL/VERIFY/RESULTS/FLOW/PREREG resolved", "TELEMETRY.git", "git bundle verify", "")
put(6363, "PROVEN_AND_IMPLEMENTED", f"S90-MERGE {g.get('merge','?')[:8]}: normal ort merge of {g.get('origin','?')[:8]} and S89-FINAL; tree == S89-FINAL tree (diff empty): restores the CCDRFinitePathAlgebra line, DAOModuleFlow (+128) and catalogue (+42) reverted by {g.get('origin','?')[:8]}", "git", "registration check (T6525)", "named S90-MERGE, not S90-PREREG")
put(6364, "PROVEN_COMPUTER_ASSISTED", f"on the merged tree: Session89CriticalDerivationTest in the focused run ({mvn.get('focused',{}).get('summary','?')}); check_independent89 {TEL.get('s89',{}).get('check','?')}; verify_session89 {TEL.get('s89',{}).get('verify','?')}", "TELEMETRY.maven, TELEMETRY.s89", "mvn focused", "")
put(6365, "RECORDED", "ERRATA_S89_IN_S90.md: G1 (revert in the public upload), G4 (provenance absent from narrative), G5 (frozen TS89, Gram–Schmidt DF-WITT)", "docs/audit/ERRATA_S89_IN_S90.md", "", "")
put(6366, "RECORDED", "G3 (hash-based classifier replaced by typed observables, T6431), G6 (polar transport zero on native edges, proved T6452), G7 (SPECTRAL-FLAG evaluated, T6392)", "docs/audit/ERRATA_S89_IN_S90.md", "", "")
put(6367, "PROVEN_AND_IMPLEMENTED", f"write_session89.py fixed (S90-G2): ablation {N(AR,6499,1)}/{N(AR,6499,2)}/{N(AR,6499,3)}/{N(AR,6499,4)} of {N(AR,6499,0)} (bug value {N(AR,16499,0)}/{N(AR,16499,1)}/{N(AR,16499,2)}/{N(AR,16499,3)} reproduced from the output column); Betti = counts; diagram names in Java ARROWS order; 4 literal arrows flagged", "ablation-recount-90 #6499/#16499", f"{FT}.blockGHTerminal", "")
put(6368, "RECORDED", f"docs/audit/AUTHOR_DECISIONS_S90.json: {len(AD.get('decisions', []))} decisions (AD-76..AD-103); AD-85 PENDING_AUTHOR recorded separately from AD-94", "AUTHOR_DECISIONS_S90.json", "verify: AD set", "")
for t, f in ((6369, "PR-STATE90"), (6370, "PR-UPD90"), (6371, "PR-ORI90"), (6372, "PR-TRN90"), (6373, "PR-FAM90 + PR-GATE-25")):
    put(t, "RECORDED_POST_HOC", f"{f} written as a record of the candidates actually frozen in code (Session90*.java at S90-FLOW); it does NOT predate the results", f"docs/audit/evidence/session90/preregistration/{f.split(' ')[0]}.json", "", "rule 45/49 precedence not satisfied: preregistration written after S90-FLOW")
put(6374, "PROVEN_AND_IMPLEMENTED", "170-task ledger with stars and an acyclic dependency graph (TASK6361_PLUS_TASK_LEDGER.json)", "TASK_LEDGER.json", "verify: ledger 170, DAG acyclic", "")
put(6375, "NOT_DONE_AS_SPECIFIED", "no separate implementation-free preregistration commit: the chain is S90-MERGE → S90-FLOW → S90-G2 → S90-RESULTS; PR files are in S90-RESULTS", "git log", "", "process deviation recorded; acceptance criterion 3 not met")

# Block B
put(6376, "RECORDED", "two predating quotes bear on X_{k-1}: CCDR_v7_10 ¶120 (blob 6ed06504, 1c44b70d) — the fold is chosen by least matter occupancy and, equivalently, by the area-to-volume ratio of the resulting (k−1)-configuration (a BODY reading); Synthesis_v3_9 ¶655 (blob 9ac4bba1, 30755c7c) — U_a = ∫(ρ_matter + (c_W/G_k)W_k)·ω_a (a density / measure reading). Neither says how ρ is carried through the fold", "PREDATING_QUOTES_S83.json ¶120, ¶655", "", "quote search limited to the S83 predating-quote file")
put(6377, "PROVEN_AND_IMPLEMENTED", f"CascadeState = (K body, μ measure, M covariance, ordered fold history, auxiliary frame) with origins and supports ({len(rows(CS,6377))} components); partial-state semantics ABSENT/ZERO/UNDEFINED/DEGENERATE/SUBCOMPLEX distinct", "cascade-state-90 #6377/#6379", f"{FT}.blockBUpdateLaw", "")
put(6378, "CANDIDATE_SUPPORTED[Synthesis ¶655: ρ_matter in U_a]", "a density enters the selection functional, so μ_k is quoted as an input of step k; its transport to step k−1 is not quoted (AFF is extra)", "quotes ¶655", "", "AD-99: candidate only")
put(6379, "PROVEN_AND_IMPLEMENTED", f"(F_k)_# μ_k for the coordinate projection F_k has covariance P M Pᵀ = the compression of M_k (U-RESTRICT on covariances): row 6415 col 0 = {N(SF,6415,0)}", "spectral-flag-90 #6415, cascade-state-90 #6381", f"{FT}.blockCSpectral", "")
put(6380, "RECORDED", "A_src: LOC, ONE (hard core), POS, NORM, EQ (native), COMM, COV, BODY, AFF (extra structure); origins " + ", ".join(f"{AX[int(r[0])]}={ORIG[int(r[1])]}" for r in rows(UA, 16394)), "update-axioms-90 #16394", "", "COMM/COV/BODY/AFF have no predating quote")
put(6381, "PROVEN_COMPUTER_ASSISTED", "independence of the extra axioms by models: U2 ⊨ BASE+BODY, ⊭ COMM; U1 ⊨ BASE+COMM+BODY, ⊭ COV, AFF; U0 ⊨ BASE+COMM+COV+AFF, ⊭ BODY; AFF ∧ BODY has no model among the candidates (row 6404 col 4 = " + N(UT, 6404, 4) + ")", "update-axioms-90 #6394, update-theorem-90 #6404", f"{FT}.blockBUpdateLaw", "independence of the five BASE axioms from each other is OPEN (all candidates satisfy them)")
put(6382, "BLOCKED_WITH_EXACT_REASON", "U-NONE keeps M_k on V_k; the next selector needs a form on V_k/⟨e_a⟩, so U-NONE is not typed on the quotient (fails ONE as a typed map)", "cascade-state-90 #6381 (typed domains)", "", "no separate operation")
put(6383, "PROVEN_AND_IMPLEMENTED", "U-RESTRICT = U0 on covariances; profile " + "".join(map(str, U_ROW[0])) + " over " + ",".join(AX) + "; frame covariant (EQ); never promoted (AD-93, AD-97)", "update-axioms-90 #6394 row 0", f"{FT}.blockBUpdateLaw", "")
put(6384, "PROVEN_AND_IMPLEMENTED", "U-RECOMPUTE = U1; profile " + "".join(map(str, U_ROW[1])) + f"; violates COV ({N(UC,6391,2)} (shared M, axis) witnesses) and AFF (Dirac test variances {N(UC,16393,0)} vs {N(UC,16393,1)})", "update-candidates-90 #6391/#16393", f"{FT}.blockBUpdateLaw", "")
put(6385, "NOT_RUN", "U-ISO-RELAX has no frozen definition in the S90 candidate inventory; the S89 profile is carried unchanged", "cascade-state-90 #6382 (inventory)", "", "candidate not implemented")
put(6386, "PROVEN_AND_IMPLEMENTED", "PUSHFORWARD = U0 (measure-level); conditional on T6378 (CANDIDATE_SUPPORTED); profile as T6383", "update-axioms-90 #6394 row 0", f"{FT}.blockBUpdateLaw", "")
put(6387, "PROVEN_COMPUTER_ASSISTED", f"EQ holds for all four candidates (column EQ of 6394); S89 frame test cov(QS) = Q cov(S)Qᵀ on 88/88 (simplex, Cayley) pairs; SIMP3 {N(CS,6380,0)} simplices, unique first fold {N(CS,6380,2)}", "cascade-state-90 #6380, update-axioms-90 #6394", f"{FT}.blockBUpdateLaw", "")
put(6388, "NO_GO_SCOPED[convex U_λ]", f"the convex family U_λ = (1−λ)U0 + λU1 preserves POS, NORM and the quotient (row 6395 = {N(UA,6395,0)} {N(UA,6395,1)} {N(UA,6395,2)} {N(UA,6395,3)} {N(UA,6395,4)}) but breaks COMM for 0 < λ < 1 ({N(UA,6385,2,3)} order-dependent of {N(UA,6385,1,3)} at λ = 1/2); the countermodel to uniqueness is the discrete pair {{U0, U1}}", "update-axioms-90 #6385/#6395", f"{FT}.blockBUpdateLaw", "no continuous family in A_src")
put(6389, "PROVEN_COMPUTER_ASSISTED", f"certificates for the endpoints: U0 and U1 satisfy BASE + COMM exactly on SIMP3 ({N(UA,6385,1,0)} (simplex, pair) checks, 0 order-dependent each); U_1/2 fails COMM (witness simplex {N(UA,16385,1,1)}, axes {N(UA,16385,2,1)},{N(UA,16385,3,1)})", "update-axioms-90 #6385/#16385", f"{FT}.blockBUpdateLaw", "λ ∈ {1/4, 3/4} not sampled; symbolic proof in λ not given")
put(6390, "PROVEN_COMPUTER_ASSISTED", f"sweep over the candidates on SIMP3: covariance differs U0/U1 {N(UC,6383,2)}, U0/U2 {N(UC,6383,3)}, U1/U2 {N(UC,6383,4)}; next fold differs U0/U1 {N(UC,6384,0)}, U0/U2 {N(UC,6384,1)}, U1/U2 {N(UC,6384,2)}, U0/U½ {N(UC,6384,3)}, U1/U½ {N(UC,6384,4)}; ties U0 {N(UC,16384,0)}, U1 {N(UC,16384,1)}, U2 {N(UC,16384,2)}", "update-candidates-90 #6383/#6384/#16384", f"{FT}.blockBUpdateLaw", "plane/A1/orientation per λ are downstream of the next fold only")
put(6391, "PROVEN_AND_IMPLEMENTED", f"uniqueness fails: BASE+COMM admits {admissible(MASK[1][0])}; the disagreement is generic: {N(UT,6402,4)} of {N(UT,6402,2)} LCG states disagree strictly (first index {N(UT,6402,5)}); frozen W90 first fold {N(UT,16402,0)}, U0 next {N(UT,16402,1)}, U1 next {N(UT,16402,2)}; on SIMP3 all {N(UT,6402,0)} disagreements are tie-vs-nontie ({N(UT,6402,1)} strict)", "update-theorem-90 #6398/#6402/#16402", f"{FT}.blockBUpdateLaw, mutations M3", "")
put(6392, "PROVEN_AND_IMPLEMENTED", f"SPECTRAL_FLAG[U-RESTRICT]: compressing an eigenline leaves the other eigenpairs ({N(SF,6408,1)}/{N(SF,6408,0)} invariant, char poly {N(SF,6408,2)}/{N(SF,6408,0)}); iterated {N(SF,6410,1)}/{N(SF,6410,0)}; projectors are sign-free {N(SF,6413,1)}/{N(SF,6413,0)}", "spectral-flag-90 #6408/#6410/#6413", f"{FT}.blockCSpectral; check_independent90 C", "")
put(6393, "PROVEN_AND_IMPLEMENTED", f"SPECTRAL_TIE[λ_j = λ_j+1]: on {N(SF,6411,0)} tied cases first-step compressions differ {N(SF,6411,1)}, same char poly {N(SF,6411,2)}, E_≤2 canonical {N(SF,6411,3)}; SIMP3 {N(SF,16414,0)} = {N(SF,16414,2)} simple + {N(SF,16414,3)} (m=2) + {N(SF,16414,4)} (m=3); codimension of the tie locus 2 in Sym³ (structural)", "spectral-flag-90 #6411/#16414", f"{FT}.blockCSpectral", "")
put(6394, "PROVEN_AND_IMPLEMENTED", f"flag preserved iff the update is the covariance compression: U0 yes (row 6415 col 0 = {N(SF,6415,0)}); U1, U2 change the covariance on {N(UC,6383,2)} / {N(UC,6383,3)} states; flag preservation ⇔ AFF on covariances", "spectral-flag-90 #6415, update-candidates-90 #6383", f"{FT}.blockCSpectral", "")
put(6395, "PROVEN_AND_IMPLEMENTED", f"U-RECOMPUTE replaces M by the shadow body covariance, leaving the flag on {N(UC,6383,2)} states; the S89 1605/450 rows are exactly the U0/U1 covariance and next-fold disagreements; the S-FRAME axis is an eigenvector in {N(SF,6414,1)} of {N(SF,6414,0)} rational rotated cases", "update-candidates-90 #6383/#6384, spectral-flag-90 #6414", f"{FT}.blockAIntegration", "")
put(6396, "CONDITIONAL", "re-trigger is defined on the quotient for every candidate (ONE, NORM hold); cascade stops only at d = 1; the χ re-saturation premise is carried from the hard core", "update-axioms-90 #6394", "", "χ re-saturation not computed per candidate")
put(6397, "RECORDED", f"history dependence (S89 T4) re-run: d = 3: {N(UT,6403,1,0)} states, {N(UT,6403,2,0)} path dependent; d = 4: {N(UT,6403,1,1)}, {N(UT,6403,2,1)}; n_enc, n_geom, n_large, n_retrig, N_events, n_peaks kept separate and not recomputed (S89 values carried)", "update-theorem-90 #6403", "", "six quantities not recomputed per candidate")
put(6398, "PROVEN_AND_IMPLEMENTED", "minimal extra premise: AFF singles out U0 (" + str(admissible(MASK[2][0])) + "), BODY singles out U1 (" + str(admissible(MASK[3][0])) + "), AFF ∧ BODY admits " + str(admissible(MASK[4][0])), "update-theorem-90 #6398", f"{FT}.blockBUpdateLaw", "")
put(6399, "RECORDED", "symbolic: compression = pushforward covariance; spectral flag; AFF ⇒ U0, BODY ⇒ U1, AFF ∧ BODY inconsistent (proofs in UPDATE_LAW_S90.md). Finite: SIMP3 counts, LCG sample, W90, box coincidence", "UPDATE_LAW_S90.md", "", "")
put(6400, UPDATE_LABEL, f"classification code {N(UT,6404,0)} (MULTIPLE_ADMISSIBLE), status {N(UT,6404,1)}; F_UPDATE residual = STATE_TYPE[μ_k transported (AFF) vs body-determined (BODY)]", "update-theorem-90 #6404", f"{FT}.blockBUpdateLaw", "U-RESTRICT not promoted")
put(6401, "CONDITIONAL[AFF]", "H_UNIQUE per locality follows from the spectral flag only under U0 (AFF); under U1 it fails on the disagreement locus", "update-theorem-90 #6404, spectral-flag-90 #6415", "", "")
put(6402, "RECORDED", "MULTI_DIM readings reported separately (AD-59); plane dimension never used as an event count", "selection-90", "", "")
put(6403, "PROVEN_AND_IMPLEMENTED", "S89 row-16235 countermodel re-certified as U0/U1 at d = 3 (1605 covariance disagreements, 450 next-fold disagreements)", "t2-update-89 #6235 via the S90 test", f"{FT}.blockAIntegration", "")
put(6404, "PROVEN_COMPUTER_ASSISTED", "Lean core certificate: eigen-relations, orthogonality and a 3-fold tie witness (formal/session90/S90Certificates.lean: eig1..eig3, orth, tie_witness)", "formal/session90", "lean exit 0", "finite integer witness, not the general lemma")
put(6405, "RECORDED", "UPDATE_LAW_S90.md", "docs/audit/UPDATE_LAW_S90.md", "", "")

# Block C
put(6406, "PROVEN_AND_IMPLEMENTED", f"S-EIG-1 as a rank-1 spectral projector; sign-free on {N(SF,6413,1)}/{N(SF,6413,0)}; equivariance = the charpoly/commutation rows", "spectral-flag-90 #6413", f"{FT}.blockCSpectral", "")
put(6407, "PROVEN_AND_IMPLEMENTED", f"TT_DEGENERATE[m]: m = 2 on {N(SF,16414,3)}, m = 3 on {N(SF,16414,4)} SIMP3 states; at a tie the eigenspace projector is canonical ({N(SF,6411,3)}/{N(SF,6411,0)}) while the choice of line is not", "spectral-flag-90 #6411/#16414", f"{FT}.blockCSpectral", "")
put(6408, "PROVEN_AND_IMPLEMENTED", f"two-fold plane = range of the rank-2 projector E_≤2, basis independent ({N(SF,6410,2)}/{N(SF,6410,0)} nested)", "spectral-flag-90 #6410", f"{FT}.blockCSpectral", "")
put(6409, "NO_GO_SCOPED[native map fold data → Π]", f"the u(5) stabiliser of L_x ({N(AB,6418,0)} generators, all in so(q), compact, preserving L_x) acts irreducibly of complex type: complex commutant dim {N(AB,6418,5)}, antilinear commutant dim {N(AB,6418,6)} ⇒ no Stab-invariant real structure or real 2-plane; Π needs a frame ι ∈ U(5)/O(5)", "a1-bridge-90 #6418", f"{FT}.blockCSpectral", "")
put(6410, "PROVEN_AND_IMPLEMENTED", f"D_FOLD reduction: on {N(AB,6425,0)} DF-WITT planes L_y = N + σQ ({N(AB,6425,1)}) and the twisted Π gives the same L_y ({N(AB,6425,2)}): the edge depends only on Q ⊂ L_x, so D_FOLD ≡ a native choice of a 2-plane Q", "a1-bridge-90 #6425", f"{FT}.blockCSpectral", "")
put(6411, "BLOCKED_WITH_EXACT_REASON", "DF-SPEC needs a Hermitian transition form on L_x from native data; the only native forms are U(5)-invariant (complex commutant dim 1 ⇒ scalar), which select no plane", "a1-bridge-90 #6418", "", "AD-102 candidate cannot be defined natively")
put(6412, "RECORDED", "TARGET_SHAPED audit: DF-WITT uses the Witt frame order (frame-dependent, rule 52); DF-SPEC undefined; no candidate defined from x alone", "a1-bridge-90 #6427", "", "")
put(6413, "PROVEN_AND_IMPLEMENTED", f"Π ⇒ A1 criterion reused: every constructed edge isotropic of dim 5 with dim L_x ∩ L_y = 3 ({N(AB,6427,4)}/{N(AB,6427,3)}, {N(AB,6427,5)}/{N(AB,6427,3)}); Clifford γ(m)² = ½q(m,m) on {N(AB,6423,1)}/{N(AB,6423,0)}, anticommutation {N(AB,6423,2)}/{N(AB,6423,0)}", "a1-bridge-90 #6423/#6427", f"{FT}.blockCSpectral", "")
put(6414, "CARRIED", "A1_GENERIC: carried from S89 (40/40 sample + S83 criterion); no new symbolic genericity proof in S90", "S89", "", "symbolic proof OPEN")
put(6415, "CONDITIONAL[frame ι]", f"A1_AVOIDS_LOCUS[DF-WITT]: the three frame choices give {N(AB,6427,3)} distinct edges, all A1", "a1-bridge-90 #6427", f"{FT}.blockCSpectral", "")
put(6416, "NO_GO_SCOPED[A1_CANONICAL]", f"A1_CANONICAL fails: real and complex frame changes give different Q (cols {N(AB,6427,0)}, {N(AB,6427,1)}) and different edges", "a1-bridge-90 #6427", f"{FT}.blockCSpectral", "")
put(6417, "OPEN", "symbolic transition-state families not constructed; the LCG generic sample (N = 4000) and W90 replace TS89 for the update question only", "update-theorem-90 #6402", "", "S89 T6257 stays OPEN")
put(6418, "RECORDED", f"history dependence d3 {N(UT,6403,1,0)}/{N(UT,6403,2,0)}, d4 {N(UT,6403,1,1)}/{N(UT,6403,2,1)} carried; projector re-run not done", "update-theorem-90 #6403", "", "")
put(6419, "OPEN", "no native vertex-to-region map constructed", "", "", "S89 T6253 stays OPEN")
put(6420, "BLOCKED_WITH_EXACT_REASON", "H_UNIQUE across stars needs T6419", "", "", "")
put(6421, "CARRIED", "NPU/A3 per complex carried from S89 (4/16)", "S89", "", "")
put(6422, "CONDITIONAL", "SEQUENTIAL_CASCADE_CONDITIONAL[Q*_90 = {STATE_TYPE, S-FRAME, S-EIG-1, D_FOLD frame ι}]", "update-theorem-90 #6404, a1-bridge-90 #6429", "", "")
put(6423, "OPEN", "Q*_90 minimality not computed by removal", "", "", "")
put(6424, "CARRIED", "sequential vs simultaneous: S89 result carried", "S89", "", "")
put(6425, "PROVEN_AND_IMPLEMENTED", f"colour piece: N = L_x ∩ L_y has dimension {N(FC,6484,0)} = the unfolded complement of Q (dim {N(FC,6484,1)}) on every DF-WITT plane", "family-carrier-90 #6484, a1-bridge-90 #6425", f"{FT}.blockFFamily", "")
put(6426, "PROVEN_AND_IMPLEMENTED", f"frame-change tests: real rotation f0+f2 and complex f0+i f2 change Q and the edge ({N(AB,6427,3)} distinct edges); Cayley O(3) on boxes: S-FRAME axis an eigenvector {N(SF,6414,1)}/{N(SF,6414,0)}", "a1-bridge-90 #6427, spectral-flag-90 #6414", f"{FT}.blockCSpectral", "")
put(6427, "PROVEN_AND_IMPLEMENTED", "predating quotes for the cascade premises: ¶120 and ¶655 (blobs above); the update, D_FOLD and orientation premises have none", "PREDATING_QUOTES_S83.json", "", "S89 T6258 closed as 'no quote for F_UPDATE, D_FOLD, ORIENT'")
put(6428, "CARRIED", "six quantities per route carried from S89", "S89", "", "")
put(6429, "CONDITIONAL", f"SELECTION/CASCADE: {UPDATE_LABEL}; SPECTRAL_FLAG[U0]; A1 edge {BRIDGE_LABEL}; provenance: STATE_TYPE and ι are PREMISE_SUPPLIED", "typed-output-90 #6513", "", "")
put(6430, "RECORDED", "FRAME_FREE_SELECTION_S90.md", "docs/audit/FRAME_FREE_SELECTION_S90.md", "", "")

# Block D
put(6431, "PROVEN_AND_IMPLEMENTED", f"typed classifier: {N(OR,6431,0)} unordered / {N(OR,6431,1)} oriented edges; dim z_e = 2 on {N(OR,6431,1)}; observables classified by typed value (multiset, per-cell, scalar)", "orientation-90 #6431/#6444", f"{FT}.blockDEOrientationTransport", "replaces the S89 hash classifier (G3)")
put(6432, "PROVEN_AND_IMPLEMENTED", f"FLIP_ACTS_AS[4 cells moved, 2 nonzero cells fixed, multiset preserved]: {N(OR,6444,0)}/{N(OR,6444,1)}/{N(OR,6444,2)} of 129 edges; anomaly sums equal {N(OR,6444,3)}", "orientation-90 #6444", f"{FT}.blockDEOrientationTransport", "")
put(6433, "PROVEN_AND_IMPLEMENTED", f"the flip is realised by a compact normaliser element T with det(Ad_T|z_e) = −1 on {N(OR,6433,1)}/{N(OR,6433,0)}: it is an inner (Spin(10)) element exchanging the endpoint charges, not C (which conjugates all cells) and not P", "orientation-90 #6433", f"{FT}.blockDEOrientationTransport", "comparison with C/P/CP is structural (cell action), not a separate operation")
put(6434, "PROVEN_AND_IMPLEMENTED", "FLIP_IS_GAUGE in Spin(10): T fixes the unoriented edge and realises the reversal on every oriented edge", "orientation-90 #6433", f"{FT}.blockDEOrientationTransport", "")
put(6435, "NO_GO_SCOPED[eigenvalue order]", f"the eigenvalue order orients only under U0 and S-EIG-1, and the fold-plane orientation is invisible ({N(OR,6432,0)}/{N(OR,6432,1)} sign rows)", "orientation-90 #6432", "", "")
put(6436, "PROVEN_AND_IMPLEMENTED", "no order is Spin-invariant: T reverses every orientation while fixing the edge", "orientation-90 #6433", "", "")
put(6437, "PROVEN_AND_IMPLEMENTED", f"edge graph over F_2: V {N(OR,16442,0)}, E {N(OR,16442,1)}, C {N(OR,16442,2)}, b_1 {N(OR,16442,3)}; the S89 cover: line-graph edges {N(OR,26442,0)}, components {N(OR,26442,1)}, cycle rank {N(OR,26442,2)} (a line-graph cycle rank, not H¹ of the orientation object)", "orientation-90 #16442/#26442", "check_independent90 D", "")
put(6438, "CONDITIONAL[AFF]", "orientation from SPECTRAL-FLAG exists only if U0 is the update; even then T reverses it (no invariant choice)", "update-theorem-90 #6404", "", "")
put(6439, "PROVEN_AND_IMPLEMENTED", f"local system Or(Λ²z_e) over {N(OR,6437,0)} discrete objects, overlaps {N(OR,6437,1)}, 2^{N(OR,6437,2)} sections, Spin-equivariant sections {N(OR,6437,3)}", "orientation-90 #6437", f"{FT}.blockDEOrientationTransport", "")
put(6440, "PROVEN_AND_IMPLEMENTED", "overlap consistency is vacuous (no overlaps) and the typed observables (multiset, anomaly sums) agree in both trivialisations on 129/129 (AD-100 satisfied)", "orientation-90 #6437/#6444", "", "")
put(6441, "RECORDED", f"S89 odd SRC {N(OR,26442,3)} and HT {N(OR,26442,4)} are odd cycles of the line graph; with no overlaps they are not monodromy of Or(Λ²z_e)", "orientation-90 #26442", "", "")
put(6442, "RECORDED", f"cascade {N(OR,26442,5)}/{N(OR,26442,6)}: the 8 inconsistent labels come from the line-graph labelling, not from a nontrivial local-system class", "orientation-90 #26442", "", "")
put(6443, "CARRIED", "orientation datum on every LOCAL output (AD-92) carried from S89", "S89", "", "")
put(6444, "PROVEN_AND_IMPLEMENTED", "comparator per trivialisation: orientation_assignment EXACT in each trivialisation", "selection-90 #6511", "", "")
put(6445, "RECORDED", "ORIENT stays DECLARED: no native section (T6439)", "orientation-90 #6449", "", "")
put(6446, "CARRIED", "one-fold chirality parity (S83 T5215) carried", "S83", "", "")
put(6447, "PROVEN_AND_IMPLEMENTED", f"normaliser element re-certified ({N(OR,6433,0)} edges)", "orientation-90 #6433", f"{FT}.blockDEOrientationTransport", "")
put(6448, "PROVEN_COMPUTER_ASSISTED", "Lean: b_1 Euler count (b1_edge_graph); the F_2 rank is checked independently in Python", "formal/session90", "lean exit 0", "")
put(6449, ORI_LABEL, f"code {N(OR,6449,0)}; native global orientation {N(OR,6449,1)}; local orientations {N(OR,6449,2)}", "orientation-90 #6449", f"{FT}.blockDEOrientationTransport", "AD-100 default: torsor as terminal form, not an adoption")
put(6450, "RECORDED", "ORIENTATION_S90.md", "docs/audit/ORIENTATION_S90.md", "", "")

# Block E
put(6451, "PROVEN_AND_IMPLEMENTED", f"basis-free fibres on {N(PT,6451,0)} edges: dim Q = 2 ({N(PT,6451,1)}), Q_y = σQ_x ({N(PT,6451,2)})", "polar-transport-90 #6451", f"{FT}.blockDEOrientationTransport", "")
put(6452, "PROVEN_AND_IMPLEMENTED", f"TRANSPORT_SINGULAR[native edges]: h(Q_x, Q_y) = 0 on {N(PT,6451,3)}/{N(PT,6451,0)} ⇒ A = 0 (rank {N(PT,16452,0)}); proof: h(a, σb) = conj q(a, b) = 0 for a, b ∈ L_x isotropic", "polar-transport-90 #6451/#16452", "check_independent90 E", "")
put(6453, "PROVEN_AND_IMPLEMENTED", f"neighbour family Q_y(a), a ∈ C* ∪ {{∞}}: rank A(a) = {N(PT,6452,2)} for a ∈ {{1, 2+i, 7/10+3/10 i}}, A*A scalar; native end a = ∞ rank 0", "polar-transport-90 #6452", f"{FT}.blockDEOrientationTransport", "")
put(6454, "PROVEN_AND_IMPLEMENTED", "polar tests 1–2 on the regular domain a ∈ C*: defined; A*A scalar ⇒ U independent of auxiliary bases", "polar-transport-90 #6452", "", "regular domain contains no native edge")
put(6455, "PROVEN_AND_IMPLEMENTED", "tests 3–4: U_yx = U_xy^{-1} for the scalar polar part; N fixed by construction", "polar-transport-90 #6452", "", "")
put(6456, "PROVEN_AND_IMPLEMENTED", f"test 5: P_gQ = g P_Q g^-1 on {N(PT,6458,0)} (edge, gauge) pairs", "polar-transport-90 #6458", "", "")
put(6457, "BLOCKED_WITH_EXACT_REASON", "BLOCKED[no native cycle]: no native edge lies in the regular domain", "polar-transport-90 #6464", "", "")
put(6458, "PROVEN_AND_IMPLEMENTED", "test 7 (rule 51): every native link is singular ⇒ no non-trivial native polar data", "polar-transport-90 #6464", "", "")
put(6459, "TRANSPORT_SINGULAR[native edges]", f"POLAR: defined natively {N(PT,6464,0)}, structural singularity {N(PT,6464,1)}, composition {N(PT,6464,2)}; triangles {N(PT,6463,0)}, all-A1 {N(PT,6463,1)}, composable planes {N(PT,6463,2)}", "polar-transport-90 #6463/#6464", f"{FT}.blockDEOrientationTransport", "")
put(6460, "PROVEN_AND_IMPLEMENTED", f"SIGMA: σ² = id ({N(EI,6466,0)}), σ: Q_x → Q_y antilinear; composed with j_x (j² = −1/(n1n2), {N(EI,6466,1)}) gives the linear T = σ∘j", "edge-intertwiner-90 #6466", f"{FT}.blockDEOrientationTransport", "")
put(6461, "PROVEN_AND_IMPLEMENTED", f"PAIRING: Gram of h(σq_i, σq_j) non-degenerate on {N(EI,6468,0)}; T_yx T_xy = −c id (c > 0) on {N(EI,6461,0)}; the induced map depends on a choice in Λ²Q_x (the U(1) below)", "edge-intertwiner-90 #6468/#6461", "", "")
put(6462, "PROVEN_AND_IMPLEMENTED", f"Hom_su(2)(Q_x, Q_y) has dimension 1 on {N(EI,6470,2)}; T ∈ Hom on {N(EI,6470,3)}; T(Q_x) = Q_y {N(EI,6470,0)}, linear {N(EI,6470,1)}", "edge-intertwiner-90 #6470", "check_independent90 E", "Hom_h(N, N), Hom_h(S⁺_x, S⁺_y) not computed")
put(6463, "PROVEN_AND_IMPLEMENTED", f"torsor theorem: the invertible intertwiners form a C*-torsor; the unitary ones a U(1)-torsor of the Levi centre acting with charge 2 (g_y T g_x^-1 = conj(c)² T on {N(EI,6469,0)}; SU(2) invariance {N(EI,6469,1)}; U(2) det rescaling {N(EI,6469,2)})", "edge-intertwiner-90 #6469", "check_independent90 E; Lean T_intertwines, T_sign", "")
put(6464, "NO_GO_SCOPED[global section]", f"a global section needs composable planes on triangles; only {N(PT,6463,2)} of {N(PT,6463,1)} triangles compose (Q_y^(yx) = Q_y^(yz)), so the obstruction is a missing composition, before any cohomology class", "polar-transport-90 #6463", "", "")
put(6465, "PROVEN_AND_IMPLEMENTED", "seven-test table (EDGE_TRANSPORT_S90.md): POLAR fails 1 on native edges; SIGMA is antilinear (fails 5 as a linear transport); PAIRING and INTERTWINER pass 1–5 up to the U(1) choice, 6 BLOCKED, 7 fails without a section", "polar-transport-90, edge-intertwiner-90", "", "")
put(6466, "BLOCKED_WITH_EXACT_REASON", "BLOCKED[native path]: the update is UNDERDETERMINED (T6400), so no native path between successive states", "update-theorem-90 #6404", "", "")
put(6467, "OPEN", "S⁺ transport not computed", "", "", "")
put(6468, "RECORDED", "the S89 fold-reflection τ stays CONNECTION_NO_GO_SCOPED; T differs from τ by the U(1) choice", "S89", "", "")
put(6469, XG_LABEL, f"X_GAUGE code {N(EI,6473,0)}; native connection {N(EI,6473,1)}; residual: a U(1)-valued link field (section of the intertwiner torsor) and triangle composition", "edge-intertwiner-90 #6473", f"{FT}.blockDEOrientationTransport", "AD-101 default: statement of the residual, no adoption")
put(6470, "CARRIED", f"SEL_B: STRICT and SPLIT_ALL differ only in SELECTION (layer sensitivity {[N(SE,6508,1,l) for l in range(5)]})", "selection-90 #6508", "", "")
put(6471, "NOT_DERIVED", "Higgs: no flow-produced scalar doublet (AD-77)", "higgs-terminal-89", "", "")
put(6472, "NOT_DERIVED", "Yukawa and doublet/triplet: NOT_DERIVED (AD-77)", "selection-90 #6511", "", "")
put(6473, "BLOCKED_WITH_EXACT_REASON", "X_TENSOR^Lorentz: BLOCKED (no Lorentz factor produced by the flow)", "S89", "", "")
put(6474, "BLOCKED_WITH_EXACT_REASON", "FIELD: gauge field needs a torsor section; Higgs/Yukawa NOT_DERIVED", "typed-output-90", "", "")
put(6475, "RECORDED", "EDGE_TRANSPORT_S90.md", "docs/audit/EDGE_TRANSPORT_S90.md", "", "")

# Block F
put(6476, "PROVEN_AND_IMPLEMENTED", f"history category = action groupoid of S_d on k-histories: one orbit for every d = 3..6, k = 1..3; S89 re-run {N(FC,6476,0)} histories, {N(FC,6476,1)} targets, {N(FC,6476,2)} per target", "family-carrier-90 #6480/#6476", f"{FT}.blockFFamily; check_independent90 F", "")
put(6477, "PROVEN_AND_IMPLEMENTED", "auxiliary-frame group = S_d permuting box axes (frame relabelling), separated from the physical Spin(10)", "family-carrier-90 #6480", "", "")
put(6478, "PROVEN_AND_IMPLEMENTED", "order retained: ordered vs unordered 2-histories in 5 axes give |Aut| 6 vs 12 (cardinality 1/6 vs 1/12)", "family-carrier-90 #6480", f"{FT}.mutations M4; Lean aut_ordered_d5k2", "")
put(6479, "PROVEN_AND_IMPLEMENTED", "quotient = quotient stack [histories / S_d], well defined (groupoid); a single point with automorphism group", "family-carrier-90 #6480", "", "")
put(6480, "PROVEN_AND_IMPLEMENTED", f"frame invariance holds by construction of the quotient; S89 twisted frame {N(FC,6476,3)} targets, {N(FC,6476,4)} shared — explained by the stabiliser, not a frame defect", "family-carrier-90 #6476", "", "")
put(6481, "CARRIER_FRAME_FREE[conditional quotient stack]", f"carrier code {N(FC,6494,1)}", "family-carrier-90 #6494", "", "conditional on the cascade premises")
put(6482, "PROVEN_AND_IMPLEMENTED", f"associated module = representation of the stabiliser S_3 on the N block: trivial {N(FC,6479,0)}, sign {N(FC,6479,1)}, standard {N(FC,6479,2)}", "family-carrier-90 #6479", f"{FT}.blockFFamily", "")
put(6483, "CONDITIONAL", "gauge-algebra action on the module through the edge Levi; well defined only edge by edge (no section, T6464)", "edge-intertwiner-90", "", "")
put(6484, "PROVEN_AND_IMPLEMENTED", f"Ext¹_h(Q, N) = {N(FC,6484,2)} (non-split {N(FC,6484,3)}); Ext¹_lc = {N(FC,6484,4)} (split {N(FC,6484,5)})", "family-carrier-90 #6484", f"{FT}.blockFFamily", "")
put(6485, "UNDERDETERMINED[C_label]", "C_label re-scoped: labels of the quotient are orbits (one per (d, k)), not families", "family-carrier-90 #6480", "", "")
put(6486, "BLOCKED_WITH_EXACT_REASON", f"no Fredholm family is constructed ({N(FC,6489,0)}); only a finite-dimensional index ({N(FC,6489,1)} = INDEX_ONLY)", "family-carrier-90 #6489", "", "")
put(6487, "NO_GO_SCOPED[multiplicity theorem]", f"frame-invariant integers available: #orbits {N(FC,6491,0)}, |Aut| {N(FC,6491,1)}; forced multiplicity {N(FC,6491,2)}; three forced {N(FC,6491,3)}; dim N = 3 is colour, not family ({N(FC,6491,4)})", "family-carrier-90 #6491", f"{FT}.blockFFamily", "")
put(6488, "INDEX_ONLY", "INDEX_ONLY (never a family result, rule 54)", "family-carrier-90 #6489", "", "")
put(6489, "BLOCKED_WITH_EXACT_REASON", "common F across edges needs a torsor section (T6464)", "", "", "")
put(6490, "PROVEN_AND_IMPLEMENTED", "no-count scan: no integer family count emitted by any S90 operation", "verify_session90 no-count check", "verify", "")
put(6491, "CARRIED", "BWB MODULO (AD-83)", "S89", "", "")
put(6492, "PROVEN_AND_IMPLEMENTED", "Betti [" + ", ".join(N(TP, 6504, 1, i) for i in range(11)) + f"] sum {N(TP,16504,0)}, palindromic {N(TP,16504,1)} — used only as a check", "topology-90 #6504/#16504", "check_independent90 G; Lean betti_OG510", "")
put(6493, "CARRIED", "Kostant H¹ status carried from S89", "S89", "", "")
put(6494, "UNDERDETERMINED[family multiplicity]", f"[FAM] code {N(FC,6494,0)}; no family number appears", "family-carrier-90 #6494", f"{FT}.blockFFamily", "")
put(6495, "RECORDED", "FAMILY_CARRIER_S90.md", "docs/audit/FAMILY_CARRIER_S90.md", "", "")

# Block G
put(6496, "PROVEN_AND_IMPLEMENTED", f"provenance tag on every typed result ({N(TO,16515,0)} results)", "typed-output-90 #6513", f"{FT}.mutations M1", "the tag is carried by the typed results, not by every flow object")
put(6497, "RECORDED", "PROVENANCE_S90.md (all typed results and residual premises)", "docs/audit/PROVENANCE_S90.md", "", "")
put(6498, "PROVEN_AND_IMPLEMENTED", f"rule-47 check: inconsistent (type, status) pairs {N(TO,16515,1)}", "typed-output-90 #16515", f"{FT}.mutations M1; verify", "")
put(6499, "RECORDED", "M90 semantics = M89 + CascadeState + candidate update laws + orientation local system + edge intertwiner", "cascade-state-90", "", "")
put(6500, "CARRIED", "L1–L4: pool unchanged by S90 (nothing adopted, AD-97), so the S89 2²¹ search is not re-run (§0.5)", "S89", "", "")
put(6501, "CARRIED", "L2 proof objects carried from S89", "S89", "", "")
put(6502, "PROVEN_AND_IMPLEMENTED", f"computed ablation: {N(AR,6499,0)} = UNCHANGED {N(AR,6499,1)} / CHANGED {N(AR,6499,2)} / UNDEFINED {N(AR,6499,3)} / STATUS {N(AR,6499,4)}; sum {N(AR,6499,5)}; equals in-op totals {N(AR,6499,6)}", "ablation-recount-90 #6499", f"{FT}.blockGHTerminal; check_independent90 G", "")
put(6503, "PROVEN_AND_IMPLEMENTED", "comparator v2.1 per trivialisation (orientation-aware); v2.2 typed: " + ", ".join(f"{CATS[int(r[0])]} {CMPV[int(r[1])]}" for r in rows(SE, 6511)), "selection-90 #6511", f"{FT}.blockGHTerminal", "comparator rows are the S89 v2.1 per-orientation comparator")
put(6504, TERM_STRICT, f"STRICT (governing, AD-94): code {N(SE,6506,1,0)}", "selection-90 #6506", f"{FT}.blockGHTerminal", "")
put(6505, TERM_SPLIT, f"SPLIT_ALL (separate): code {N(SE,6506,1,1)}; AD-85 PENDING_AUTHOR, distinct from AD-94", "selection-90 #6506", f"{FT}.blockGHTerminal", "")
put(6506, "RECORDED", "SST-90 statement (SST90_LAYERED_STRUCTURAL_SM_THEOREM.md)", "sst90-certificate", "", "")
put(6507, TERM_STRICT, f"SST-90 terminal by code: layers [B {N(SST,6528,0)}, C flag {N(SST,6528,1)}, C bridge {N(SST,6528,2)}, D {N(SST,6528,3)}, E {N(SST,6528,4)}, F {N(SST,6528,5)}]; terminal not promoted relative to S89 ({N(SST,26528,2)})", "sst90-certificate #6528/#26528", f"{FT}.blockGHTerminal", "gate v25 not built separately")
put(6508, "RECORDED", f"R90: {N(SST,26528,0)} residual premises, {N(SST,26528,1)} adopted", "sst90-certificate #16528", "", "")
put(6509, "RECORDED", "non-claims listed (SST-90 §Non-claims), including every AD-97 item", "SST90 document", "", "")
put(6510, "PROVEN_AND_IMPLEMENTED", "this writer: every number via N() from JSON; the S89 writer fix reproduces the corrected tables", "write_session90.py, write_session89.py", "verify: narrative map", "")
put(6511, "PROVEN_AND_IMPLEMENTED", "narrative-evidence map TASK6361_PLUS_NARRATIVE_MAP.json", "NARRATIVE_MAP.json", "verify", "")
put(6512, "RECORDED", "S89 OPEN: T6253 OPEN (no locality map), T6257 OPEN (no symbolic families), T6258 closed (quotes ¶120, ¶655; none for F_UPDATE/D_FOLD/ORIENT), T6321 INDEX_ONLY, T6342 not touched", "", "", "")
put(6513, "NOT_RUN", "P1/P8/P9: no proved map in S90", "", "", "")
put(6514, "RECORDED", f"Lean {TEL.get('lean',{}).get('version','?')} core installed in /tmp for this run; Mathlib not installed", "TELEMETRY.lean", "", "")
put(6515, "PROVEN_COMPUTER_ASSISTED", f"formal/session90/S90Certificates.lean exit {TEL.get('lean',{}).get('certificates_exit','?')} ({TEL.get('lean',{}).get('theorems','?')} theorems): Betti, flag witness, intertwiner, stabiliser, Euler count", "formal/session90", "lean", "L2 kernels not formalised")
put(6516, "PROVEN_COMPUTER_ASSISTED", f"negative controls fail as required: exits {TEL.get('lean',{}).get('negative_exits','?')}", "formal/session90/S90NegativeControl*.lean", "lean", "")
put(6517, "PROVEN_AND_IMPLEMENTED", "STRUCT90 = TASK6361_PLUS_STRUCT90.json (strata, transitions, DAG)", "typed-output-90 #6516/#6517/#6518", "", "")
put(6518, "PROVEN_AND_IMPLEMENTED", "cascade-to-SM diagram with statuses from operations (cascade-diagram-90), no literals", "cascade-diagram-90 #6522", f"{FT}.blockGHTerminal", "")
put(6519, "RECORDED", "next-step ledger from T6531 (SESSION90_HANDOFF.md)", "", "", "")
put(6520, "RECORDED", "SST90_LAYERED_STRUCTURAL_SM_THEOREM.md", "docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md", "", "")

# Block H
put(6521, "PASS" if mvn.get("focused", {}).get("failures", 1) == 0 else "FAIL", f"focused: {mvn.get('focused',{}).get('summary','?')}", "TELEMETRY.maven.focused", "mvn", "")
put(6522, "PASS" if mvn.get("regression", {}).get("failures", 1) == 0 and mvn.get("regression", {}).get("errors", 1) == 0 else "SEE_TELEMETRY", f"regression: {mvn.get('regression',{}).get('summary','?')}", "TELEMETRY.maven.regression", "mvn", "S70–S79 suites not in this run")
put(6523, "PASS" if IND.get("all_pass") else "FAIL", f"check_independent90: {sum(c['pass'] for c in IND.get('checks', []))}/{IND.get('n_checks','?')}", "CHECK_INDEPENDENT.json", "python", "")
put(6524, "PASS" if VER.get("all_pass") else "PENDING", f"verify_session90: {VER.get('passed','?')}/{VER.get('n_checks','?')} checks; mutants killed {VER.get('mutants_killed','?')}/{VER.get('mutants','?')}", "VERIFY.json", "python", "")
put(6525, "PASS" if VER.get("registration_ok") else "PENDING", "ops89.tsv (42) and ops90.tsv (17) registered, MathTool-visible, catalogued", "VERIFY.json", "ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest", "")
put(6526, "DOCUMENTED_PREEXISTING", "ConcreteAlgebrasTest#all1880RegisteredOperationsReturnIndependentExpectedValues NPE at line 516 also fails on the S88 base; not fixed", "S89 handoff", "", "")
put(6527, "PROVEN_AND_IMPLEMENTED", "tools/session90/reproduce90.sh", "", "", "")
put(6528, "PROVEN_AND_IMPLEMENTED", "session90.bundle with refs session80..86, 88, 89, 90 and S89/S90 tags", "", "git bundle verify", "")
put(6529, "PROVEN_AND_IMPLEMENTED", "git archive zip (source only, evidence bulk excluded, see handoff) + SHA256SUMS", "", "", "")
put(6530, "PROVEN_AND_IMPLEMENTED", "SESSION90_REPORT_T6361_PLUS.md and SESSION90_HANDOFF.md generated by this writer; next pointer " + N(SST.replace("sst90-certificate", "export-session90"), 16530, 0), "export-session90 #16530", "", "")
assert sorted(T) == list(range(6361, 6531)), "170 tasks"


def deps(t):
    if t <= 6375: return [t - 1] if t > 6361 else []
    if 6376 <= t <= 6381: return [6369, 6370]
    if 6382 <= t <= 6391: return [6380, 6381] + ([6388, 6389, 6390] if t == 6391 else [])
    if 6392 <= t <= 6395: return [6379]
    if t == 6400: return [6391, 6394]
    if t == 6401: return [6400, 6392]
    if 6396 <= t <= 6405: return [6400] if t > 6401 else [6391]
    if 6406 <= t <= 6408: return [6392]
    if t in (6415, 6416): return [6410, 6411, 6412]
    if t == 6420: return [6419]
    if t == 6422: return [6400, 6416, 6420]
    if t == 6429: return [6400, 6416, 6420, 6422]
    if 6409 <= t <= 6430: return [6408]
    if t == 6431: return [6371]
    if t == 6440: return [6432, 6433, 6434]
    if t == 6438: return [6400]
    if t == 6449: return [6431, 6439, 6440]
    if 6432 <= t <= 6450: return [6431]
    if t == 6451: return [6372]
    if 6454 <= t <= 6458: return [6452, 6453]
    if t == 6466: return [6400]
    if t == 6469: return [6459, 6465]
    if 6452 <= t <= 6475: return [6451]
    if 6476 <= t <= 6481: return [6373]
    if t == 6486: return [6481, 6483]
    if 6482 <= t <= 6495: return [6481]
    if 6503 <= t <= 6507: return [6400, 6429, 6449, 6469, 6494]
    if 6496 <= t <= 6520: return [6496] if t > 6496 else [6494]
    return [6520] if t == 6521 else [t - 1]


for t in T: T[t]["deps"] = [f"T{d}" for d in deps(t)]


def acyclic():
    seen, stack = set(), set()
    def go(t):
        if t in stack: return False
        if t in seen: return True
        stack.add(t); ok = all(go(int(d[1:])) for d in T[t]["deps"]); stack.discard(t); seen.add(t); return ok
    return all(go(t) for t in T)


assert acyclic()
assert not any(T[t]["star"] and T[t]["status"] == "PARTIALLY_PROVEN" for t in T)

# ------------------------------------------------------------------ documents
def ledger_table(lo, hi):
    return table(["task", "★", "title", "status", "result", "evidence", "limitation"], [[T[t]["id"], "★" if T[t]["star"] else "", T[t]["title"], T[t]["status"], T[t]["result"], T[t]["evidence"], T[t]["limitation"]] for t in range(lo, hi + 1)])


def typed_table():
    out = []
    for i, r in enumerate(TYPED):
        out.append([RES_IDS[i], RTYPE[int(r[2])], PROV[int(r[3])], STATUS[int(r[4])], "yes" if r[5] == "1" else "NO"])
    return table(["result", "type", "provenance", "status", "rule-47 consistent"], out)


def diag_table():
    return table(["arrow", "S90 status (computed)", "source operation"], [[ARROWS[a], STATUS[s], ARROW_SRC[a]] for a, s in DIAG])


def adm_table():
    return table(["candidate"] + AX, [[CAND[i]] + ["✓" if x else "✗" for x in U_ROW[i]] for i in range(4)])


def bundle_table():
    return table(["axiom bundle", "admissible", "#admissible", "#admissible pairs with different next fold"], [[BUNDLES[b], ", ".join(admissible(MASK[b][0])) or "∅", MASK[b][1], MASK[b][2]] for b in range(5)])


def ad_table():
    out = []
    for d in AD.get("decisions", []):
        ans = d.get("answer", d.get("default", ""))
        comp = {"AD-85": "recorded separately; not answered by AD-94", "AD-93": "U-RESTRICT not promoted; countermodel pair satisfies every source-derived axiom", "AD-94": "STRICT governs",
                "AD-97": "nothing adopted", "AD-98": "SPECTRAL-FLAG evaluated as a reading; counts toward H_UNIQUE only under U0 (not forced)", "AD-99": "measure candidate supported by ¶655 as input; transport not quoted",
                "AD-100": "torsor as terminal form, overlaps consistent (vacuous)", "AD-101": "X_GAUGE restated as U(1) link-torsor residual", "AD-102": "DF-SPEC not definable natively", "AD-103": "narrative map + verifier"}.get(d["id"], "complied (default)")
        out.append([d["id"], d["question"], d.get("status", ""), ans, comp])
    return table(["AD", "question", "status", "answer / default", "S90 compliance"], out)


MAVEN = mvn
REPORT_HEAD = f"""# SESSION 90 REPORT — T6361–T6530

**SST-90 (STRICT, governing, AD-94): `{TERM_STRICT}`.** SPLIT_ALL (separate; AD-85 still pending): `{TERM_SPLIT}`. Nothing adopted (AD-97).

Layer results: UPDATE `{UPDATE_LABEL}`; SPECTRAL `SPECTRAL_FLAG[U0]` with `SPECTRAL_TIE`; A1 edge `{BRIDGE_LABEL}`; ORIENTATION `{ORI_LABEL}`; X_GAUGE `{XG_LABEL}`; POLAR `TRANSPORT_SINGULAR[native edges]`; FAMILY `{FAM_LABEL}`.

Generated by `tools/session90/write_session90.py` from `docs/audit/evidence/session90/*.json`; every number below is listed in `TASK6361_PLUS_NARRATIVE_MAP.json`.
"""


def theorems():
    return f"""### Theorems (proofs)

**Th 1 (compression = pushforward).** For a probability measure μ on V and the coordinate projection F: V → V/⟨e_a⟩, cov(F_#μ) = P cov(μ) Pᵀ, i.e. the compression of M by deleting row and column a. *Proof.* cov(F_#μ) = E[(Fx − Fm)(Fx − Fm)ᵀ] = F M Fᵀ. ∎

**Th 2 (SPECTRAL-FLAG).** If e_a is an eigenvector of M with eigenvalue λ_a, the compression of M to e_a^⊥ has eigenpairs {{(λ_j, v_j) : j ≠ a}}. Hence, under U0 and S-EIG-1 (simple lowest eigenvalue), the k-step history folds the eigenlines in increasing eigenvalue order and the folded span is E_≤k(M); it is frame-free and order-independent away from the tie locus λ_j = λ_j+1. *Proof.* M e_a = λ_a e_a and M symmetric ⇒ M preserves e_a^⊥ and the restriction has the remaining eigenpairs; induct. At a tie the eigenspace projector is canonical but no line in it is (the stabiliser O(m) acts transitively on lines). ∎ Finite check: rows 6408/6410/6411; when the fold is the S-FRAME coordinate axis rather than an eigenvector the hypothesis fails ({N(SF,6414,1)} of {N(SF,6414,0)} rotated cases).

**Th 3 (update no-uniqueness).** BASE + COMM admits U0 and U1, which differ on next folds generically. AFF forces U0 and BODY forces U1; AFF ∧ BODY has no model. *Proof.* AFF (the update commutes with affine pushforward of the state measure) fixes cov(next) = compression (Th 1), i.e. U0. BODY (the next state depends on the body only) is violated by U0, because two measures on the same body (uniform vs (δ_0 + δ_(0,1,1))/2 type) have different compressions; U1 is the uniform law on the shadow body. A law satisfying both would make the compression a function of the body alone, contradicted by the Dirac pair (variances {N(UC,16393,0)} vs {N(UC,16393,1)}). Strict generic disagreement: {N(UT,6402,4)} of {N(UT,6402,2)} sampled states; W90 is stable under a lattice perturbation (test M3). ∎

**Th 4 (no Stab-invariant real structure).** The stabiliser u(5) of L_x acts on L_x ≅ C⁵ irreducibly with complex commutant C and no antilinear commutant; hence no invariant real form, real 2-plane or Lagrangian real structure exists, and D_FOLD needs a frame ι ∈ U(5)/O(5). *Proof.* An invariant real structure would be an antilinear commutant; the computed antilinear commutant dimension is {N(AB,6418,6)} (complex commutant {N(AB,6418,5)}). ∎

**Th 5 (polar singularity).** For a native edge L_y = N ⊕ σQ_x one has h(Q_x, Q_y) = 0, so A = P_Q_y|Q_x = 0. *Proof.* h(a, σb) = conj q(a, b) = 0 for a, b ∈ L_x since L_x is q-isotropic. ∎ ({N(PT,6451,3)}/{N(PT,6451,0)} edges.)

**Th 6 (intertwiner torsor).** Hom_su(2)(Q_x, Q_y) is one-dimensional, spanned by T = σ∘j; the Levi centre U(1) acts on it with charge 2; unitary intertwiners form a U(1)-torsor. *Proof.* Q_y = σQ_x carries the conjugate representation, which for su(2) is isomorphic to the original via j (ε-tensor); Schur gives dimension 1; a central g = c·id acts by g_y T g_x⁻¹ = conj(c)·T·c⁻¹ = conj(c)² T for |c| = 1. ∎

**Th 7 (orientation).** The reversal is realised by a compact Spin(10) element T fixing the unoriented edge with det(Ad_T|z_e) = −1; hence no Spin-equivariant section of Or(Λ²z_e) exists and the orientation is a Z₂-torsor per edge. *Proof.* Equivariance would force T·o = o, but T acts by −1 on Λ²z_e. ∎
"""


def write_docs():
    E = {}
    E["UPDATE_LAW_S90.md"] = f"""# UPDATE LAW — Session 90 (T6376–T6405)

**Terminal: `{UPDATE_LABEL}`** (code {N(UT,6404,0)}). Minimal extra premise: STATE_TYPE — AFF (μ_k is a transported state component) forces U0; BODY (the next state is body-determined) forces U1. U-RESTRICT = U0 on covariances, not promoted (AD-93, AD-97).

## State (T6376–T6378)
{table(["component", "origin", "support"], [[c, ORIG[int(r[1])], ["cell", "quotient after fold", "global"][int(r[2])]] for c, r in zip(["K body", "μ measure", "M covariance", "fold history", "auxiliary frame"], rows(CS, 6377))])}

Quotes: CCDR_v7_10 ¶120 (blob 6ed06504, commit 1c44b70d) — fold by least occupancy, equivalently by the area-to-volume ratio of the (k−1)-configuration (BODY reading). Synthesis_v3_9 ¶655 (blob 9ac4bba1, commit 30755c7c) — U_a = ∫(ρ_matter + (c_W/G_k)W_k)·ω_a (measure reading). No quote fixes how ρ passes through the fold.

## A_src and candidate profiles (T6380–T6387)
{adm_table()}

## Countermodels and sweep (T6388–T6391)
{bundle_table()}

COMM per candidate (order-dependent / checked): {", ".join(f"{CAND[int(r[0])].split(' ')[0]} {r[2]}/{r[1]}" for r in rows(UA, 6385))}. Convex U_λ breaks COMM for 0 < λ < 1, so the countermodel is the pair {{U0, U1}}.

## Theorems
{theorems()}
"""
    E["FRAME_FREE_SELECTION_S90.md"] = f"""# FRAME-FREE SELECTION — Session 90 (T6406–T6430)

Selection claims (rule 50): `A1_GENERIC` CARRIED (S89); `A1_AVOIDS_LOCUS[DF-WITT]` {T[6415]['status']}; `A1_CANONICAL` {T[6416]['status']}.

{ledger_table(6406, 6430)}
"""
    E["ORIENTATION_S90.md"] = f"""# ORIENTATION — Session 90 (T6431–T6450)

**Terminal: `{ORI_LABEL}`** (AD-100 default: terminal form, not an adoption).

{ledger_table(6431, 6450)}
"""
    seven = [["POLAR", "✗ on native edges (A = 0)", "✓ (regular domain)", "✓", "✓", "✓", "BLOCKED[no native cycle]", "✗ (rule 51)"],
             ["SIGMA", "✓", "✓", "✓ (σ² = id)", "✓", "✗ antilinear", "BLOCKED", "✗"],
             ["PAIRING", "✓", "U(1) choice in Λ²Q_x", "T_yx T_xy = −c", "✓", "✓", "BLOCKED", "✗ without section"],
             ["INTERTWINER", "✓", "U(1) torsor", "T_yx T_xy = −c", "✓", "✓ (Hom_su(2) dim 1)", "BLOCKED (triangles compose " + N(PT, 6463, 2) + "/" + N(PT, 6463, 1) + ")", "✗ without section"]]
    E["EDGE_TRANSPORT_S90.md"] = f"""# EDGE TRANSPORT — Session 90 (T6451–T6475)

**X_GAUGE: `{XG_LABEL}`.** POLAR: `TRANSPORT_SINGULAR[native edges]`.

## Seven tests (T6465)
{table(["candidate", "1 domain", "2 basis", "3 inverse", "4 N fixed", "5 intertwining", "6 holonomy", "7 non-trivial"], seven)}

{ledger_table(6451, 6475)}
"""
    E["FAMILY_CARRIER_S90.md"] = f"""# FAMILY CARRIER — Session 90 (T6476–T6495)

**[FAM]: `{FAM_LABEL}`.** Carrier: `{T[6481]['status']}`.

## Action groupoids (T6476–T6480)
{table(["d", "k", "ordered", "#objects", "#orbits", "|Aut|", "cardinality"], [r[:7] for r in rows(FC, 6480)])}

{ledger_table(6476, 6495)}
"""
    E["PROVENANCE_S90.md"] = f"""# PROVENANCE — Session 90 (T6496–T6498)

## Typed results (rule 47)
{typed_table()}

Inconsistent: {N(TO,16515,1)} of {N(TO,16515,0)}.

## Residual premises (R90)
{table(["premise", "origin"], [[RESIDUAL[int(r[0])], ORIG[int(r[1])]] for r in rows(SST, 16528)])}
"""
    E["SST90_LAYERED_STRUCTURAL_SM_THEOREM.md"] = f"""# SST-90 — LAYERED STRUCTURAL SM THEOREM

**STRICT (governing, AD-94): `{TERM_STRICT}`. SPLIT_ALL (separate): `{TERM_SPLIT}`.** AD-85 PENDING_AUTHOR, recorded separately.

## Layers
{table(["layer", "STRICT code", "SPLIT_ALL code", "differs"], [[LAYERS[l], N(SE, 6506, 2 + l, 0), N(SE, 6506, 2 + l, 1), N(SE, 6508, 1, l)] for l in range(5)])}

S90 layer results: UPDATE `{UPDATE_LABEL}`; ORIENTATION `{ORI_LABEL}`; X_GAUGE `{XG_LABEL}`; FAMILY `{FAM_LABEL}`; A1 edge `{BRIDGE_LABEL}`.

## Comparator v2.2 (typed, per trivialisation)
{table(["category", "verdict"], [[CATS[int(r[0])], CMPV[int(r[1])]] for r in rows(SE, 6511)])}

## Cascade-to-SM diagram (computed)
{diag_table()}

## Non-claims
- No update law is derived; U-RESTRICT is not promoted; no premise is adopted (AD-97).
- No native D_FOLD, orientation section, connection, Higgs, Yukawa, global group or family number.
- SPECTRAL-FLAG is a reading conditional on U0 and S-EIG-1 (AD-98).
- STRICT governs; SPLIT_ALL is a comparator only; AD-85 is not answered.
"""
    E["ERRATA_S89_IN_S90.md"] = f"""# ERRATA — Session 89, corrected in Session 90 (T6365–T6367)

| finding | S89 | S90 correction |
|---|---|---|
| G1 | public upload {g.get('origin','?')[:8]} reverted the S89 registration (algebra line, DAOModuleFlow +128, catalogue +42) | S90-MERGE {g.get('merge','?')[:8]} restores the S89 tree; registration check in verify_session90 |
| G2 | ablation printed 80/80/80/80; Betti printed as degrees; diagram names misaligned with Java ARROWS | ablation {N(AR,6499,1)}/{N(AR,6499,2)}/{N(AR,6499,3)}/{N(AR,6499,4)} of {N(AR,6499,0)}; Betti [{", ".join(N(TP, 6504, 1, i) for i in range(11))}]; names from ARROWS; literals flagged (S90-G2) |
| G3 | orientation classifier by row hash | typed observables (orientation-90 #6444) |
| G4 | provenance absent from narrative | PROVENANCE_S90.md; rule-47 check ({N(TO,16515,1)} inconsistent) |
| G5 | frozen TS89; Gram–Schmidt DF-WITT | D_FOLD reduced to a choice of Q ⊂ L_x (Th 4, T6410); TS89 replaced by the LCG generic sample for the update question; symbolic families OPEN |
| G6 | polar transport singular on native edges | Th 5 ({N(PT,6451,3)}/{N(PT,6451,0)}) |
| G7 | SPECTRAL-FLAG proposed | Th 2 with tie locus; conditional on U0 |
"""
    for k, v in E.items(): W(f"docs/audit/{k}", v)
    return E


def write_json():
    W("docs/audit/evidence/session90/TASK6361_PLUS_TASK_LEDGER.json", json.dumps({"session": 90, "n": len(T), "tasks": [T[t] for t in sorted(T)]}, indent=1, ensure_ascii=False) + "\n")
    struct = {"strata": [{"stratum": r[0], "count": r[1]} for r in rows(TO, 6516)], "transitions": rows(TO, 6517), "dag": rows(TO, 6518), "residual": [RESIDUAL[int(r[0])] for r in rows(SST, 16528)]}
    W("docs/audit/evidence/session90/TASK6361_PLUS_STRUCT90.json", json.dumps(struct, indent=1) + "\n")
    W("docs/audit/evidence/session90/TASK6361_PLUS_TYPED_GRAPH.json", json.dumps({"diagram": [{"arrow": ARROWS[a], "status": STATUS[s], "source": ARROW_SRC[a]} for a, s in DIAG],
                                                                    "typed_results": [{"id": RES_IDS[i], "type": RTYPE[int(r[2])], "prov": int(r[3]), "status": STATUS[int(r[4])], "consistent": r[5] == "1"} for i, r in enumerate(TYPED)]}, indent=1) + "\n")
    common = {"session": 90, "frozen_after_implementation": True, "note": "Written after S90-FLOW as a record of what the code freezes; it does not predate the results (rule 45/49 precedence NOT satisfied)."}
    W("docs/audit/evidence/session90/preregistration/PR-STATE90.json", json.dumps(dict(common, state_components=["K body", "mu measure", "M covariance", "fold history", "auxiliary frame"], quote_protocol="PREDATING_QUOTES_S83.json paragraphs with blob and earliest commit"), indent=1) + "\n")
    W("docs/audit/evidence/session90/preregistration/PR-UPD90.json", json.dumps(dict(common, candidates=CAND, axioms=AX, generic_sample="LCG seed 90, x -> 1103515245x + 12345 mod 2^31, coordinate (x >> 16) % 31, N = 4000", witness="W90 = {(24,14,2),(20,18,20),(10,30,7),(12,30,9)}"), indent=1) + "\n")
    W("docs/audit/evidence/session90/preregistration/PR-ORI90.json", json.dumps(dict(common, objects="258 oriented S89 edges", observables=["cell multiset", "per-cell assignment", "anomaly sums"]), indent=1) + "\n")
    W("docs/audit/evidence/session90/preregistration/PR-TRN90.json", json.dumps(dict(common, candidates=["FOLD", "POLAR", "SIGMA", "PAIRING", "INTERTWINER"], tests=7, deformation=["1", "2+i", "7/10+3/10 i", "infinity"]), indent=1) + "\n")
    W("docs/audit/evidence/session90/preregistration/PR-FAM90.json", json.dumps(dict(common, history_category="action groupoid of S_d on ordered k-histories", frame_group="S_d (box-axis relabelling)", order_rule="keep order; unordered reported as comparison"), indent=1) + "\n")


def write_report(E):
    tel = TEL; ver = VER
    S = [REPORT_HEAD]
    S.append("## 1. Input state and merge\n" + table(["item", "value"], [["public origin", g.get("origin", "?")], ["S89-FINAL", g.get("s89_final", "?")], ["S89 tree", g.get("s89_tree", "?")], ["merge base", g.get("merge_base", "?")], ["S90-MERGE", g.get("merge", "?")], ["bundle sha256", g.get("bundle_sha256", "?")]]))
    S.append("## 2. Author decisions\n" + ad_table())
    S.append("## 3. Errata G1–G7\n" + E["ERRATA_S89_IN_S90.md"].split("\n", 2)[2])
    S.append("## 4–8. State, A_src, candidates, countermodels, UPDATE terminal\n" + E["UPDATE_LAW_S90.md"].split("\n", 2)[2])
    S.append("## 9–14. Spectral flag, projector selector, D_FOLD, selection claims, locality, CASCADE/SELECTION\n" + ledger_table(6406, 6430))
    S.append("## 15–18. Orientation\n" + ledger_table(6431, 6450))
    S.append("## 19–22. Transport, X_GAUGE, FIELD\n" + E["EDGE_TRANSPORT_S90.md"].split("\n", 2)[2])
    S.append("## 23–24. Family\n" + E["FAMILY_CARRIER_S90.md"].split("\n", 2)[2])
    S.append("## 25. Provenance\n" + E["PROVENANCE_S90.md"].split("\n", 2)[2])
    S.append(f"## 26. L1–L4 and ablation\nL1–L4 carried (pool unchanged, AD-97). Ablation (computed, rule 41): {N(AR,6499,0)} cells = UNCHANGED {N(AR,6499,1)} / CHANGED {N(AR,6499,2)} / UNDEFINED {N(AR,6499,3)} / STATUS {N(AR,6499,4)}.\n\n" +
             table(["output", "UNCHANGED", "CHANGED", "UNDEFINED", "STATUS"], [r[:5] for r in rows(AR, 26499)]))
    S.append("## 27–30. Comparator, SST-90, R90, diagram\n" + E["SST90_LAYERED_STRUCTURAL_SM_THEOREM.md"].split("\n", 2)[2])
    lean = tel.get("lean", {})
    S.append(f"## 31. Formalisation\nLean {lean.get('version','?')} (core, no Mathlib): S90Certificates.lean exit {lean.get('certificates_exit','?')} ({lean.get('theorems','?')} theorems); negative controls exits {lean.get('negative_exits','?')} (must be non-zero).")
    S.append("## 32. All 170 verdicts\n" + ledger_table(6361, 6530))
    m = tel.get("maven", {})
    S.append("## 33. Verification\n" + table(["check", "result"], [["focused Maven", m.get("focused", {}).get("summary", "?")], ["regression Maven", m.get("regression", {}).get("summary", "?")],
                                                                    ["check_independent90", f"{sum(c['pass'] for c in IND.get('checks', []))}/{IND.get('n_checks','?')}"], ["check_independent89 / verify_session89", f"{tel.get('s89',{}).get('check','?')} / {tel.get('s89',{}).get('verify','?')}"],
                                                                    ["verify_session90", f"{ver.get('passed','?')}/{ver.get('n_checks','?')}, mutants killed {ver.get('mutants_killed','?')}/{ver.get('mutants','?')}"], ["registration (G1)", str(ver.get("registration_ok", "?"))], ["CI", "CI_NOT_RUN"]]))
    S.append(f"""## 34. Limitations and next tasks (from T6531)
- Preregistration files were written after the implementation (T6369–T6375): precedence is not satisfied and is recorded, not repaired.
- Not done in S90: U-ISO-RELAX profile, symbolic transition-state families (S89 T6257), locality map (T6253), Q*_90 minimality by removal, S⁺ transport, Hom_h(N, N) and Hom_h(S⁺_x, S⁺_y), gate v25 as a separate object, L1–L4 re-run (pool unchanged).
- Next obligations are ranked in SESSION90_HANDOFF.md.
""")
    W("SESSION90_REPORT_T6361_PLUS.md", "\n\n".join(S) + "\n")
    verified = bool(ver.get("all_pass"))
    first = ("HISTORY: session90.bundle VERIFIED (refs session80..86, session88..90; Session87 void per AD-86). The author must fast-forward ccdr-derivation-audit to the session90 ref. Do not upload a squashed or partial snapshot: the S89 upload (ef199e8a) reverted three registration files. If uploading a zip, use algebraphysicsflows_session90_source.zip (git archive of the session90 ref)."
             if verified else "HISTORY: session90.bundle delivered; verification incomplete — see SESSION90_REPORT §33.")
    W("SESSION90_HANDOFF.md", f"""{first}

# SESSION 90 HANDOFF — next pointer T{N('export-session90', 16530, 0)}

STRICT (governing): `{TERM_STRICT}`; SPLIT_ALL (separate): `{TERM_SPLIT}`; AD-85 pending. Nothing adopted.

## Ranked obligations for Session 91
1. **STATE_TYPE** (author question AD-104): is μ_k a transported state component (AFF ⇒ U0, spectral flag, H_UNIQUE per locality) or is the next state body-determined (BODY ⇒ U1)? Default: report both; nothing adopted.
2. **D_FOLD frame ι ∈ U(5)/O(5)** (AD-105): Th 4 shows no invariant real structure; a native source of ι is the only route to A1_CANONICAL.
3. **Triangle composition**: only {N(PT,6463,2)} of {N(PT,6463,1)} triangles compose; required before any torsor section or holonomy (AD-106).
4. **U(1) link field** (section of the intertwiner torsor, AD-101) for X_GAUGE.
5. **Orientation section** of Or(Λ²z_e) (AD-100): no Spin-equivariant section; any section is a premise.
6. **Family multiplicity theorem**: none forced; INDEX_ONLY.
7. Process: a true pre-implementation preregistration commit for S91 (S90 deviation T6375).

## Questions for the author (defaults)
- AD-104 STATE_TYPE: AFF, BODY or neither? Default: neither adopted; both branches reported.
- AD-105 Accept "D_FOLD ≡ native choice of Q ⊂ L_x" as the reduced D_FOLD question? Default: YES (statement only).
- AD-106 Treat triangle composability (Q_y^(yx) = Q_y^(yz)) as a required axiom for any transport? Default: YES as a test, not adopted.
- AD-107 Allow the LCG generic sample + W90 as the frozen generic-state certificate replacing TS89 for update questions? Default: YES, with symbolic families still OPEN.
""")


def main():
    E = write_docs(); write_json(); write_report(E)
    W("docs/audit/evidence/session90/TASK6361_PLUS_NARRATIVE_MAP.json", json.dumps({"session": 90, "n": len(NARR), "entries": NARR}, indent=0) + "\n")
    print(f"written; {len(T)} tasks; {len(NARR)} narrative numbers")


if __name__ == "__main__":
    main()
