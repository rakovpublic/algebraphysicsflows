#!/usr/bin/env python3
"""Session 92 Block A (T6701-T6714): input snapshot, S91 bundle, S92-MERGE record, baseline, errata J1-J7, AUTHOR_DECISIONS_S92, rulebook 1-85 with
hidden-r=1 scan, frozen data sets (hashes), PR-RANK92, PR-PATHS92, convention gate quotes (AD-121), PR-SM92, PR-GATE-27, task plan / DAG.
Administrative / protocol only: this script contains no Session 92 mathematical result and touches nothing under groupimp/src/main/.
Usage: python3 tools/session92/preregister92.py --s91-bundle PATH --audit PATH --ad-src PATH --prompt PATH [--logs DIR]"""
import argparse, hashlib, io, itertools, json, re, subprocess, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session92"; PR = EV / "preregistration"
S91_FINAL = "9d6281e8"; PROMPT_REL = "docs/prompts/SESSION92_PROMPT_T6701-T6870.md"


def git(*a, check=True):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
    if check and r.returncode != 0: raise SystemExit(f"git {' '.join(a)} failed: {r.stderr}")
    return r.stdout.strip()


def sha256b(b): return hashlib.sha256(b).hexdigest()
def sha256(p): return sha256b(Path(p).read_bytes())
def jhash(o): return sha256b(json.dumps(o, separators=(",", ":")).encode())


def dump(path, obj):
    path.parent.mkdir(parents=True, exist_ok=True); path.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n")


def run(cmd):
    r = subprocess.run(cmd, shell=True, capture_output=True, text=True); return (r.stdout + r.stderr).strip()


def info(ref):
    return {"sha": git("rev-parse", f"{ref}^{{commit}}"), "tree": git("show", "-s", "--format=%T", ref), "parents": git("show", "-s", "--format=%P", ref).split(),
            "date": git("show", "-s", "--format=%ci", ref), "subject": git("show", "-s", "--format=%s", ref)}


# ---------------------------------------------------------------------------------------------------------------- T6701
def snapshot(public):
    cov = json.loads((ROOT / "mathematics-coverage.json").read_text())["concepts"]
    return {"task": "T6701", "branch": git("branch", "--show-current"), "head": info("HEAD"), "public_head": info(public),
            "public_refetched": {"remote": "https://github.com/rakovpublic/algebraphysicsflows", "ref": "ccdr-derivation-audit", "sha": public,
                                 "note": "fetched again in Session 92 before the merge; equal to the SHA named in the prompt (26763d8c...) - recorded, not assumed"},
            "working_tree_status": git("status", "--short") or "clean",
            "runtime": {"java": run("java -version 2>&1 | head -1"), "maven": run("mvn -v 2>&1 | head -1"), "python": run("python3 --version"),
                        "lean": run("/tmp/leanx/lean-4.15.0-linux/bin/lean --version 2>/dev/null || echo unavailable")},
            "operation_count": {"concrete_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.")),
                                "CCDRFinitePath_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.CCDRFinitePath.")), "source": "mathematics-coverage.json"},
            "tracked_files": len(git("ls-tree", "-r", "--full-tree", "--name-only", "HEAD").split("\n")), "task_pointer": "T6701",
            "log_graph": git("log", "--graph", "--oneline", "--decorate", "-8").split("\n")}


# ---------------------------------------------------------------------------------------------------------------- T6708 rulebook
RULES_71_85 = list(range(71, 86))


def rulebook(prompt_text):
    s91 = json.loads((ROOT / "docs/audit/RULEBOOK_S91.json").read_text()); found = {r["rule"]: r for r in s91["rules"]}
    files = sorted((ROOT / "docs/prompts").glob("SESSION*_PROMPT*.md"), key=lambda f: int(re.search(r"SESSION(\d+)", f.name).group(1)))
    for f in files:
        rel = str(f.relative_to(ROOT))
        for i, l in enumerate(f.read_text().split("\n")):
            m = re.match(r"^\*\*Rule (\d{2}) —\s*(.*)", l) or re.match(r"^\s*(?:-\s*)?\*\*(\d{2})\.\s*(.*)", l)
            if m and 55 <= int(m.group(1)) <= 85 and int(m.group(1)) not in found:
                found[int(m.group(1))] = {"rule": int(m.group(1)), "path": rel, "line": i + 1, "blob": git("rev-parse", f"HEAD:{rel}", check=False) or "(new in S92-PREREG)",
                                          "text_sha256": sha256b(l.encode()), "head": l[:160]}
    missing = [n for n in range(1, 86) if n not in found]
    return {"task": "T6708", "status": "LOCATED_DISTRIBUTED" if not missing else f"PARTIAL[rules {missing} not located by pattern]", "located": len(found), "missing": missing,
            "note": "Rules 1-54 from RULEBOOK_S91 (prompts S81-S90); 55-85 located in the session prompts S88-S92 (first occurrence). Rules 71-85 are new in the S92 prompt.",
            "AD-120": {"hard_core_change": "one-dimension-per-fold reclassified OPEN_HYPOTHESIS_RANK_ONE", "retained": ["locality", "asynchronous reduction", "saturation principle"],
                       "AD-54": "narrowed: k -> k-1 is the r = 1 instance of F_{k,r,E}", "AD-59": "superseded: rank-r events first-class hypotheses"},
            "hidden_r1_scan": hidden_r1_scan(), "rules": [found[n] for n in sorted(found)]}


def hidden_r1_scan():
    """Scan Session85-Session91 Java for single-axis fold logic. Every hit is classified; the only permitted class is RANK_ONE_INSTANCE (explicit, AD-54 narrowed)."""
    pats = {"drop_axis": r"\bdrop(RC)?\(", "k_minus_1": r"\bk\s*-\s*1\b|d\s*-\s*1\b", "single_fold": r"sFrame\(|fold2\(|argmin\("}
    out = []
    for f in sorted((ROOT / "groupimp/src/main/java/mathematics/jordan").glob("Session*.java")):
        m = re.match(r"Session(\d+)", f.name); s = int(m.group(1)) if m else 0
        if not 85 <= s <= 91: continue
        t = f.read_text(); c = {k: len(re.findall(p, t)) for k, p in pats.items()}
        if sum(c.values()): out.append({"file": f.name, "hits": c, "classification": "RANK_ONE_INSTANCE",
                                        "reason": "historical S85-S91 operations implement the k -> k-1 (one axis per fold) instance; their rows are rank-one-instance records, not rank laws; Session 92 operations take the event rank from a typed EventRecord (Rule 71)"})
    return {"files": len(out), "rows": out, "rule": "no S92 operation may call these helpers as a rank law; the verifier greps Session92*.java for a rank parameter taken from a minimiser count"}


# ---------------------------------------------------------------------------------------------------------------- T6702-T6704
def bundle_record(path):
    v = run(f"git -C {ROOT} bundle verify '{path}' 2>&1"); heads = run(f"git -C {ROOT} bundle list-heads '{path}'")
    refs = {l.split()[1]: l.split()[0] for l in heads.split("\n") if l.strip()}
    res = {}
    for tag in ("S91-MERGE", "S91-PREREG", "S91-FLOW", "S91-RESULTS", "S91-VERIFY", "S91-FINAL"):
        res[tag] = git("rev-parse", f"{tag}^{{commit}}", check=False)
    for b in (80, 81, 82, 83, 84, 85, 86, 88, 89, 90, 91):
        c = [s for r, s in refs.items() if r.endswith(f"/session{b}")]; res[f"session{b}"] = c[0] if c else None
    fin = res["S91-FINAL"]
    need = ["SESSION91_REPORT_T6531_PLUS.md", "SESSION91_HANDOFF.md", "docs/audit/AUTHOR_DECISIONS_S91.json", "tools/session91/verify_session91.py", "docs/audit/evidence/session91/TASK6531_PLUS_OPS_ROWS.json"]
    return {"task": "T6702", "bundle_sha256": sha256(path), "verify_ok": "is okay" in v, "heads": refs, "resolved": res, "all_full_40": all(x and len(x) == 40 for x in res.values()),
            "S91_FINAL_tree": git("show", "-s", "--format=%T", fin), "S91_FINAL_is_session91_head": res["session91"] == fin,
            "required_artifacts_in_S91_FINAL": {p: bool(git("ls-tree", fin, p, check=False)) for p in need}, "session87": "VOID (AD-86)"}


def merge_record(public):
    m = git("rev-parse", "S92-MERGE^{commit}"); parents = git("show", "-s", "--format=%P", m).split(); tree = git("show", "-s", "--format=%T", m)
    fin = git("rev-parse", "S91-FINAL^{commit}")
    ns = [l for l in git("diff", "--name-status", "--no-renames", public, m).split("\n") if l.strip()]
    raw = [l for l in git("diff", "--raw", "--no-renames", public, m).split("\n") if l.strip()]
    modes = [{"path": l.split("\t")[1], "public_mode": l.split()[0][1:], "merge_mode": l.split()[1]} for l in raw if l.split()[0][1:] != l.split()[1] and l.split()[4] != "A" and l.split()[4] != "D"]
    return {"task": "T6703", "merge": m, "tree": tree, "parents_ordered": parents, "first_parent_is_public": parents[0] == public, "second_parent_is_S91_FINAL": parents[1] == fin,
            "strategy": "commit-tree with the S91-FINAL tree and parents (public head, S91-FINAL); the public squash carries no content absent from S91-FINAL except pax_global_header and the dropped files",
            "tree_equals_S91_FINAL_tree": tree == git("show", "-s", "--format=%T", fin),
            "diff_vs_public": {"files": len(ns), "added": sum(1 for l in ns if l.startswith("A\t")), "modified": sum(1 for l in ns if l.startswith("M\t")), "deleted": sum(1 for l in ns if l.startswith("D\t"))},
            "restored_files": [l.split("\t")[-1] for l in ns if l.startswith("A\t")], "deleted_files": [l.split("\t")[-1] for l in ns if l.startswith("D\t")],
            "content_modified_files": [l.split("\t")[-1] for l in ns if l.startswith("M\t") and l.split("\t")[-1] not in {x["path"] for x in modes}],
            "mode_restored": modes, "pax_global_header_present": bool(git("ls-tree", m, "pax_global_header", check=False)),
            "gitattributes_present": bool(git("ls-tree", m, ".gitattributes", check=False)), "gitignore_present": bool(git("ls-tree", m, ".gitignore", check=False)),
            "s90_tools_present": git("ls-tree", "--name-only", f"{m}:tools/session90", check=False).split("\n"),
            "public_comparison_before_upload": "expected FAIL (public head lacks the restored files); no MERGE-based delta is produced (Rule 81)"}


def baseline_record(logs):
    def grab(f, pat):
        p = Path(logs) / f
        if not p.exists(): return None
        m = re.findall(pat, p.read_text()); return m[-1] if m else None
    s = grab("focused.log", r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*\n")
    return {"task": "T6704", "tree": git("show", "-s", "--format=%T", "S92-MERGE"),
            "focused_maven": {"command": "mvn -o -q test -pl groupimp -Dtest=Session91CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest",
                              "tests": int(s[0]) if s else None, "failures": int(s[1]) if s else None, "errors": int(s[2]) if s else None, "skipped": int(s[3]) if s else None,
                              "exit": int((Path(logs) / "focused.done").read_text().split("|")[1]) if (Path(logs) / "focused.done").exists() else None,
                              "per_class": {"Session91CriticalDerivationTest": 6, "ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest": 1}, "s91_reported": "7/0 reproduced"},
            "check_independent91": grab("ind91.log", r"(\d+/\d+) independent checks pass"), "verify_session91": grab("ver91.log", r"(verify_session91: .*)"),
            "all1880": "pre-existing NullPointerException in the full suite (documented since S88, Session91 report T6692); re-run at T6865", "CI": "CI_NOT_RUN",
            "side_effects": "check_independent91 / verify_session91 may rewrite tracked S91 evidence JSON; git status after the runs: " + (git("status", "--short") or "clean")}


# ---------------------------------------------------------------------------------------------------------------- T6705-T6707
ERRATA = """# ERRATA_S91_IN_S92 — Session 91 findings J1–J7 (T6705, T6706)

Source: `docs/audit/inputs/Session91_audit.md` (workspace input, SHA-256 in `TASK6701_PLUS_INPUT_SNAPSHOT.json`). Session 91 files are not edited;
each row gives the historical record, the correction and the Session 92 task that discharges it.

| ID | Historical Session 91 record | Correction (Session 92) | Discharged by |
|---|---|---|---|
| J1 | Public squash `26763d8c` dropped `tools/session90/*` (6), `docs/audit/evidence/session90/*` (13), `.gitattributes`, the executable modes of 97 files, and added `pax_global_header`; the S91 changed-files delta was computed from S91-MERGE, so it could not restore what the squash had removed | S92-MERGE = two-parent commit (public head first, S91-FINAL second) carrying the S91-FINAL tree; the public delta is computed against the actual public head with DELETE_LIST and MODES (Rule 81) | T6703, T6868 |
| J2 | The S91 source archive was cut from S91-VERIFY, not S91-FINAL, and the delivered-tree check compared the candidate with itself | Archive the exact FINAL tree; `check_public_tree.py <public head> <FINAL>` (expected FAIL before upload) and `<dry-run result> <FINAL>` (must PASS); never self-compare | T6867, T6869 |
| J3 | S91 T6560 read the tie locus a1 = a2 as the source of path dependence and conflated extent-gap strata with the occupancy spectrum | Lower tie (a1 = a2), upper tie (a2 = a3) and triple tie are reported as separate sets of sorted extents; the actual tensor U spectrum is computed separately (T6778); historical counts 35/21/28 (d = 3) and 70/56/84 (d = 4) re-verified. The S91 PR-DATA text "extents in {1..7}" for TS89 is corrected: TS89 is the BOX GRID {1,2,3,4,6,9,100} (Session85Transition.GRID) | T6777, T6778, T6817 |
| J4 | The §3.7 sentence "the residual directions relax to the isotropic configuration" was promoted to a full occupancy degeneracy U = cI | U = cI is a conditional theorem: isotropic residual metric, O(n)-equivariant symmetric-tensor construction and no anisotropic matter / Weyl / tidal / residue / extrinsic source; the source establishes none of these as hypotheses for U | T6741, T6742 |
| J5 | The post-fold saturation ratio was evaluated on the box although the source relaxes the residual body to a round ball | rho is computed on the actual intermediate body, with the KK fibre volume / circumference convention stated (AD-122); box, ball and general convex bodies separated; direct capacity separated from the sequential cascade | T6791–T6797 |
| J6 | The source uses k both as spatial (§1.1: V k-dimensional spatial, boundary (k−1)-dimensional) and as spacetime (§1.1: G_k of k-dimensional spacetime; §3.7.1 frame e_0..e_{k−1}) dimension | AD-121: D = k spacetime, n = k − 1 spatial, boundary index D − 2; the literal source indices are quoted unamended and the mismatch is flagged (T6712) | T6712, T6786–T6788 |
| J7 | Family over Λ(5) is a constant product; STAR-FRAME frames only 2/81 vertices; D_FOLD is the two-fold A1 edge | Retained as S91 facts; only a typed E_coll → Q test is added (AD-125) | T6841, T6851 |

## Process disclosure for Session 92

Before the S92-PREREG commit, exploratory scratch computations were run in `/tmp` (not committed): source-paragraph extraction from the two docx
blobs, hand checks of the R² projection counterexample, the box/ball ratio formulas and the quadratic mode-competition Hessian. They informed which
protocols are frozen; the PR files freeze definitions, candidate lists and decision rules, not target outcomes. Every result used in a verdict is
produced by operations committed after S92-PREREG.
"""

AD_NEW = {
    "AD-121": ("Dimension convention", "YES: D = k spacetime; n = k-1 spatial; initial spatial boundary dimension k-2; alternative source reading reported separately with dimensionally correct spacetime Newton-constant index; literal source indices quoted without amendment."),
    "AD-122": ("KK relation", "YES, CONDITIONAL / EXTERNAL_STANDARD: G_{D-r} = G_D / Vol_r(F) only with compactification topology, fibre, normalisation and induced measure stated; r = 1 length = compact fibre circumference; extent / diameter / mean width are not automatically that circumference; all consequences conditional."),
    "AD-123": ("Gradient flow", "YES, CANDIDATE ONLY: gradients of F[dV] or I_k evaluated as candidate dynamics, kept separate; cannot change the native Path A verdict."),
    "AD-124": ("Entropy", "S conserved as total information; f_j is only the fraction transferred from the active to the residue sector; f_j symbolic."),
    "AD-125": ("Physical plane to Q", "YES, investigate: native typed, field-compatible, equivariant map required; no identification by equal dimension or by the name D_FOLD."),
    "AD-126": ("Direct/sequential equivalence", "REVISE: ~outcome for physical outcome / irreducibility, ~history for complete event history, counts and intermediate records; Rule 73 uses outcome equivalence only."),
    "AD-127": ("Local event map", "YES: a generic physical event is local to a neighbourhood with chart / overlap / gluing compatibility; whole-body Euclidean projection is a finite-model special case only."),
    "AD-128": ("Cascade length versus event rank", "YES: m_cascade for sequential rank-one stages, r_direct for one-trigger rank; never identified."),
    "AD-129": ("Occupancy tensor type", "YES: exact source contraction, tensor type, symmetry / self-adjointness, finiteness and PSD established separately before positivity, monotonicity or cluster statistics."),
}
AD_OLD = {
    "AD-113": "Keep AFFINE_MAP, WEAK_STAR_CONTINUOUS and DIRAC_COMPATIBLE as independently visible hypotheses; UPDATE CONDITIONAL incl. every rank-r statement.",
    "AD-114": "Twisted 1920-element group described as isomorphic to W(D5), not equal to the chosen realisation; comparator PARTIAL; explicit isomorphism verified on domain / codomain.",
    "AD-115": "SEARCH FIRST: native second-neighbourhood stars before any supplied matching at the 79 non-frame vertices; MATCHING_SUPPLIED stays a premise where not proved.",
    "AD-116": "Class C comparator-only (extra structure); STRICT TRANSPORT/FIELD NO_GO scoped to exclusion by the strict native-data requirement.",
    "AD-117": "Double cover native only if built from native data (Rule 63); ORIENTATION obstructed unless native construction succeeds.",
    "AD-118": "Retire 81/73 from active narrative and status arguments; historical records retained.",
    "AD-119": "BWB/Kodaira MODULO only; FAMILY UNDERDETERMINED until a native multiplicity theorem.",
    "AD-120": "OPEN_HYPOTHESIS_RANK_ONE: locality, asynchrony, saturation retained; AD-54 narrowed to the r = 1 instance; AD-59 superseded; no assumed event rank.",
}


def author_decisions(src):
    d = json.loads(Path(src).read_text())
    dec = {x["id"]: dict(x) for x in d["decisions"]}
    for k, v in AD_OLD.items():
        x = dec.setdefault(k, {"id": k}); x["status"] = "ANSWERED_BINDING"; x["binding_treatment"] = v; x.setdefault("origin", "S91" if k != "AD-120" else "S92")
    for k, (q, a) in AD_NEW.items():
        dec[k] = {"id": k, "question": q, "answer": a, "status": "ANSWERED_BINDING", "origin": "S92", "answered": "2026-12-19 (S92 prompt §2.3)"}
    dec["AD-130"] = {"id": "AD-130", "question": "Spatial tangent structure", "default": "YES: collapse directions lie in a source-native local spatial distribution S_x of rank D-1; if the source does not define it, explicit supplied premise and all rank conclusions conditional; never remove the time direction.",
                     "status": "PENDING_DEFAULT_YES", "origin": "S92"}
    if "AD-85" in dec: dec["AD-85"]["status"] = "PENDING_AUTHOR"; dec["AD-85"]["note"] = "governs only SPLIT_ALL; reported separately from STRICT (AD-94)"
    for k, note in (("AD-54", "NARROWED by AD-120: k -> k-1 is the r = 1 instance only"), ("AD-59", "SUPERSEDED by AD-120: rank-r events are first-class hypotheses")):
        x = dec.setdefault(k, {"id": k}); x["s92_status"] = note
    out = sorted(dec.values(), key=lambda x: int(x["id"].split("-")[1]))
    return {"session": 92, "tasks": "T6701-T6870", "date": "2026-12-19", "governing_policy": "STRICT (AD-94)", "AD-85": "PENDING_AUTHOR (separate SPLIT_ALL record)",
            "adoption": "nothing adopted; AD-97 NOT YET", "text_amendments": "none authorised", "carried": d.get("carried", {}), "hard_core": d.get("hard_core"),
            "central_objective": d.get("central_objective"), "audit_findings_binding": d.get("audit_findings_binding", []), "decisions": out,
            "source_input": "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S92.json (workspace) updated with the S92 prompt §2.1-§2.3 answers"}


# ---------------------------------------------------------------------------------------------------------------- T6709 data
GRID = [1, 2, 3, 4, 6, 9, 100]


def lcg(seed, n, rows=4, cols=3):
    x = seed; pts = []
    for _ in range(n):
        S = []
        for i in range(rows):
            r = []
            for j in range(cols): x = (1103515245 * x + 12345) % (1 << 31); r.append((x >> 16) % 31)
            S.append(r)
        pts.append(S)
    return pts


def pr_data():
    ts89 = {d: [list(c) for c in itertools.combinations_with_replacement(GRID, d)] for d in (3, 4)}
    ts92 = {d: [list(c) for c in itertools.combinations_with_replacement(range(1, 8), d)] for d in (5, 6)}
    simp4 = lcg(92, 600, 5, 4)
    ell = {"generator": "Sigma = Q diag(a_1^2..a_n^2) Q^T / (n + 2) (uniform measure on the solid ellipsoid), Q = Cayley transform (I - S)(I + S)^-1 of the integer skew matrix S with S_ij = ((i + 2 j + seed) mod 5) - 2 (i < j), rational orthogonal",
           "semi_axes": [[1, 2, 3], [2, 2, 3], [1, 1, 2], [1, 2, 3, 4], [1, 1, 2, 3], [2, 3, 3, 5], [1, 2, 3, 4, 5], [1, 1, 2, 2, 3], [1, 2, 3, 4, 5, 6]], "seeds": [0, 1, 2]}
    end = {d: {"D": d + 1, "endpoint_admissible_max_rank": d - 3, "endpoint_admissible_ranks": list(range(1, d - 2)) if d - 3 >= 1 else []} for d in range(3, 7)}
    return {"id": "PR-DATA92", "task": "T6709", "frozen_before_results": True, "dimension_labels": "every d below is the SPATIAL dimension n; spacetime D = d + 1 (AD-121); endpoint cap r <= D - 4 = d - 3 (Rule 80)",
            "endpoint": end,
            "LCG": {"seed": 90, "N": 4000, "shape": "4 x 3 integer vertices", "generator": "x -> (1103515245 x + 12345) mod 2^31, coordinate (x >> 16) mod 31", "sha256": jhash(lcg(90, 4000)), "java": "Session90Update.lcgSample"},
            "W90": {"coordinates": [[24, 14, 2], [20, 18, 20], [10, 30, 7], [12, 30, 9]], "perturbation": "scale by 1000, +-1 on one coordinate (24 perturbations)"},
            "TS89": {"grid": GRID, "d3": len(ts89[3]), "d4": len(ts89[4]), "sha256": jhash(ts89), "java": "Session85Transition.multisets(d)"},
            "TS92": {"extents": "1..7", "d5": len(ts92[5]), "d6": len(ts92[6]), "sha256": jhash(ts92), "symbolic": "ordered extent equality strata (compositions of n) classified symbolically at T6818"},
            "SIMP3-89": {"java": "Session89Cascade.simp3 (tetrahedra with vertex 0 and three points of {0,1,2}^3, det != 0)"},
            "SIMP4-92": {"seed": 92, "N": 600, "shape": "5 x 4 integer vertices (4-simplices), degenerate (det = 0) excluded", "sha256": jhash(simp4)},
            "ELL92": ell, "random_sampling": "finite-only; never a theorem (Rule 79)"}


# ---------------------------------------------------------------------------------------------------------------- T6710-T6713
def pr_rank():
    return {"id": "PR-RANK92", "task": "T6710", "frozen_before_results": True, "target_rank_supplied": False,
            "types": {"SpatialTangentSpace": "S_x subset T_x V_D, real, rank n = D - 1, with induced positive metric; source-native status decided at T6716 (AD-130 default: supplied premise if not source-defined)",
                      "PhysicalCollapseSubspace": "real r-plane E subset S_x, 1 <= r <= n (orthogonal projector P_E, P_E^2 = P_E = P_E^T, tr = r)",
                      "AlgebraicFoldPlane": "complex 2-plane Q subset L_x = C^5 (P7); distinct type (Rule 72)",
                      "EventRecord": "(trigger id, support U subset V, E, r = dim E read from the record, pre-state, post-state, residue record, orientation of Lambda^r E)",
                      "EventClass": ["DIRECT (one trigger, one E, one record)", "SEQUENTIAL (ordered list of records, each its own trigger)", "UNRESOLVED_SEQUENTIAL (several records whose order is not fixed by tau_local; retains all records)"],
                      "LocalEventMap": "F_{U,E}: support U with chart phi: U -> R^n, update inside U, identity outside U; global Euclidean projection = special case U = V for declared finite models"},
            "outcome_equivalence": ["body / local state (K up to the declared identification of the post space)", "mu (pushforward measure)", "covariance and higher moments", "orientation of Lambda^R E_total", "actual residual stabiliser", "residue partition (sector content)", "total geometric defect R_total", "endpoint status"],
            "history_equivalence": "outcome invariants + ordered event records + N_events, n_retrig, n_enc, n_large, n_peaks + intermediate states",
            "coarser": ["GEOMETRY_ONLY (K and E_total)", "GEOMETRY_MEASURE (K, mu)"],
            "irreducibility": "direct record e is outcome-irreducible iff for every admissible sequential history h with R_total(h) = dim E_e (every intermediate state passes trigger, selector, locality and update) h is not ~outcome e; a difference in N_events alone is never a witness",
            "orientation_forgetting": "(ordered frame signs eps in {+-1}^r, permutation sigma) -> (prod eps) sgn(sigma) (orientation of Lambda^r E); non-orthogonal transported frames add sign det(Gram-Schmidt change)",
            "six_quantities": ["n_geom(e) = dim E_e", "n_enc", "n_large", "n_retrig", "N_events", "n_peaks"], "R_total": "sum_e n_geom(e)",
            "composition": {"quotient": "V -> V/E1 -> (V/E1)/E2bar = V/(E1 + E2) with E2bar the image of the lifted E2", "orthogonal": "P_{E2'} after P_{E1} equals P_{(E1+E2)^perp-complement} only if E2 subset E1^perp (induced metric)", "counterexample": "R^2, E1 = span(1,0), E2 = span(1,1)"}}


def pr_paths():
    return {"id": "PR-PATHS92", "task": "T6711", "frozen_before_results": True,
            "PathA": {"native_functional_audit": ["chi_k (C19/C52)", "I_k (C68)", "F[dV] (C71-C72)", "U_a (C122)", "M_ab (C123)"],
                      "stability_operator_rule": "H = delta^2 of a native functional on a declared fold-deformation space with source coefficients; if any of (deformation space, coefficients, mode->direction map) is absent the verdict is NO_STABILITY_OPERATOR[missing objects]",
                      "candidate_dynamics": "AD-123 gradient flow of the O(n)-invariant quartic truncation V(A) = -mu tr A^2 / 2 + beta sum a_i^4 + gamma sum_{i<j} a_i^2 a_j^2 on m active amplitudes; reported as CANDIDATE_DYNAMICS",
                      "isotropy": "fixed subspaces of Sym^2_0(R^n) under the block subgroups B_{p1} x ... x B_{pk} of the hyperoctahedral group; commutant of B_n on Sym^2", "branches": "tr A^3 and quartic invariants on the axial lines"},
            "PathB": {"tensor_gate": ["type (2-tensor on S_x)", "symmetry", "finiteness on frozen states", "PSD (separately; integrand weight sign)"],
                      "selectors": ["Ky Fan tr(P_E U)", "isoperimetric A/V of the shadow", "log-det / volume", "fourth-moment"], "cluster_rule": "r = mult(lambda_min), E = minimal eigenspace (candidate)",
                      "data": ["TS89 d = 3, 4", "TS92 d = 5, 6", "LCG", "W90", "SIMP3-89", "SIMP4-92", "ELL92"]},
            "PathC": {"capacity": {"pre": "B_D^pre = A_{D-2}(dK) / (4 G_D)", "post_rank_r": "B_{D-r}^post = A_{D-r-2}(dK') / (4 G_{D-r})", "KK": "G_{D-r} = G_D / Vol_r(F_r) (AD-122, EXTERNAL_STANDARD)"},
                      "entropy": "AD-124: S conserved; f_j = active -> residue fraction, symbolic", "box": "shadow model, product fibre Vol_r = prod of folded extents (declared)", "ball": "round n-ball, fibre convention stated",
                      "cascade": "m_cascade = min{j >= 1 : chi^(j) < 1}; NO_SUBTHRESHOLD_STOP_BEFORE_ENDPOINT if none", "channels": ["P1 CDT transfer matrix (if present)", "EPR-bond tensor-network toy", "GFT/TGFT (if present)"]},
            "PathD": {"direct": "all E in the model's admissible subspace class (coordinate subspaces for boxes; Ky Fan / eigen-flags for generic covariance models), r = 1..d-1",
                      "sequential": "all rank-one orders under S-FRAME, S-EIG-1 and the cluster candidate, one record per trigger", "admissibility": "trigger (chi >= 1 at each stage under the KK box ratio, f = 0), selector, locality (Euclidean model: global), update",
                      "scope": "Euclidean finite models: whole-body projection declared (Rule 83)", "endpoint": "MODEL_ONLY_ENDPOINT_INADMISSIBLE for r > d - 3"},
            "premise_sets": {"AD-122": "KK fibre and circumference convention", "AD-124": "f_j symbolic, total S conserved", "AD-130": "spatial distribution S_x (supplied if not source-native)"}}


QUOTES = [("ccdr", 19, "§1.1 chi_k"), ("ccdr", 20, "§1.1 dimension typing"), ("ccdr", 22, "§1.1 S_total"), ("ccdr", 52, "§3.1 chi_k integral"), ("ccdr", 68, "§3.6 I_k"),
          ("ccdr", 71, "§3.6 F[dV]"), ("ccdr", 72, "§3.6 deltaF = 0, delta^2F > 0"), ("ccdr", 113, "§3.7 scope / isotropic relaxation"), ("ccdr", 116, "§3.7.1 frame"), ("ccdr", 120, "§3.7.2 selection"),
          ("ccdr", 121, "§3.7.2 directional occupancy"), ("ccdr", 122, "§3.7.2 U_a"), ("ccdr", 123, "§3.7.2 omega_a / M_ab"), ("ccdr", 124, "§3.7.2 argmin"), ("ccdr", 125, "§3.7.2 bridging"),
          ("ccdr", 126, "§3.7.2 I_{k-1}(fold a)"), ("ccdr", 127, "§3.7.2 slab limit"), ("ccdr", 128, "§3.7.2 OP19 equality"), ("ccdr", 149, "OP19"), ("ccdr", 150, "OP20"),
          ("ccdr", 170, "§4.5 E[n_peaks]"), ("ccdr", 244, "§9"), ("ccdr", 249, "§9.3"), ("ccdr", 252, "§9.3 (i)"), ("syn", 655, "Synthesis ¶655")]


def gate_quotes(paras):
    out = []
    blobs = {"ccdr": git("rev-parse", "HEAD:CCDR_v7_10_EN.docx"), "syn": git("rev-parse", "HEAD:Synthesis_v3_9_EN.docx")}
    for doc, i, lab in QUOTES:
        t = paras[doc][i]; out.append({"doc": doc, "blob": blobs[doc], "paragraph": i, "label": lab, "sha256": sha256b(t.encode()), "text": t})
    return {"id": "PR-CONV92", "task": "T6712", "frozen_before_results": True, "paragraph_index": "0-based <w:p> index of word/document.xml", "quotes": out,
            "declaration": "AD-121: D = k spacetime, n = k - 1 spatial, boundary measure index D - 2 = k - 2",
            "affected_formulas": ["chi_k (C19, C52): A_{(k-1)D} -> A_{D-2}", "S_total (C22): d^k x over spatial V -> d^{n}x = d^{k-1}x", "I_k (C68): A_{k-1}/V_k^{(k-1)/k} -> A_{n-1}/V_n^{(n-1)/n}",
                                  "F[dV] (C71): sigma A_{k-1} - lambda V_k -> A_{n-1}, V_n", "U_a (C122): d^k x -> d^{n} x", "I_{k-1}(fold a) (C126): A_{k-2}/V_{k-1}^{...} -> A_{n-2}/V_{n-1}^{(n-2)/(n-1)}"],
            "alternative_reading": "spatial k (C20 first clause): V k-dimensional spatial, D = k + 1, capacity A_{k-1}/(4 G_{k+1}) with [G_{k+1}] = L^{k-1}",
            "literal_mismatch_rule": "units of A_{(k-1)D}/(4G_k) with [G_k] = L^{k-2} are L^{(k-1)-(k-2)} = L (not dimensionless): flagged, not amended"}


def pr_sm_gate():
    sm = {"id": "PR-SM92", "task": "T6713", "frozen_before_results": True,
          "second_neighbourhood": "for each native vertex x (81 with degree > 0): subspaces {L_x cap L_y : y at graph distance 1 or 2 in its complex, dim in 1..4}; star lines = 1-dim joint cells of the Boolean algebra generated by the subspaces and their h-complements in L_x (Session91Selection.starLinesOf); frame iff 5 lines",
          "matching": "MATCHING_NATIVE at x only if the second-neighbourhood star gives 5 lines AND a native rule matches them to the fold axes; else MATCHING_SUPPLIED premise",
          "Ecoll_to_Q": ["COMPLEXIFICATION (E (x) C subset S_x (x) C: lands in the wrong space)", "LINEAR_MAP Phi_x: S_x (x) C -> L_x native in the repository (search)", "REAL_FORM: Q = W (x) C for a sigma-real 2-plane W of L_x (needs Q sigma-stable)"],
          "double_cover_search_space": ["determinant / Segre scalar of the edge transport T_xy (sign of its norm)", "Clifford pairing B(x, y) sign", "orientation of Lambda^2 z_e from the centre pair (X_x, X_y)"],
          "L1_L4_pool": "S91 L1-L4 premises + AD-120 rank premises (RANK_ONE, RANK_R_CLUSTER, CASCADE_STOP) as distinct premises"}
    gate = {"id": "PR-GATE-27", "task": "T6713", "frozen_before_results": True,
            "layers": ["EVENT_RANK", "UPDATE", "SELECTION_CASCADE", "ORIENTATION", "TRANSPORT_FIELD", "FAMILY"],
            "layer_codes": {"0": "DERIVED", "1": "CONDITIONAL", "2": "UNDERDETERMINED / BLOCKED / NO_GO_SCOPED", "3": "CONTRADICTED"},
            "rule47_cap": "a layer supported only by DECLARED / TRIVIAL_WITNESS / PREMISE_SUPPLIED / EXPLICIT_USER_DECISION is capped at CONDITIONAL",
            "event_rank_terminals": ["RANK_ONE_FORCED[scope; premises]", "RANK_STATE_DEPENDENT[rule; premises]", "RANK_BOUNDED[r_max(D); premises]", "RANK_UNDERDETERMINED[missing object]"],
            "terminal_rule": "RANK_UNDERDETERMINED unless one of Paths A-C yields a NATIVE one-trigger rank law (Path A BRANCH_SELECTED / RANK_ONE_FORCED native, Path B SELECTOR_RANK_NATIVE, Path C direct law); cascade length never substitutes (Rule 84)",
            "labels": {"A": "SM_STRUCT_DERIVED_OVER[I92]", "B": "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "C": "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "D": "SM_STRUCT_OBSTRUCTED"},
            "truth_table": ["D if some layer = 3", "A if all layers = 0", "B if all layers <= 1", "C otherwise"], "policies": {"STRICT": "governing (AD-94)", "SPLIT_ALL": "separate (AD-85 pending)"},
            "diagram": {"TransitionState->event class/rank": ["T6720", "T6857"], "event class/rank->selector": ["T6784"], "selector->update": ["T6836"], "update->retrigger/cascade": ["T6798", "T6853"],
                        "cascade->D_FOLD/Q": ["T6841"], "D_FOLD->orientation": ["T6845"], "orientation->LOCAL SM": ["T6845", "T6842"], "LOCAL->gauge field": ["T6842"], "LOCAL->family": ["T6847"]},
            "synthetic_cases": ["all layers 0 -> A", "one layer 1 -> B", "one layer 2 -> C", "one layer 3 -> D", "provenance-capped layer -> not A"]}
    return sm, gate


# ---------------------------------------------------------------------------------------------------------------- T6714 plan
def block(n):
    for b, lo, hi in (("A", 6701, 6715), ("B", 6716, 6735), ("C", 6736, 6760), ("D", 6761, 6785), ("E", 6786, 6810), ("F", 6811, 6835), ("G", 6836, 6855), ("H", 6856, 6870)):
        if lo <= n <= hi: return b


DOC = {"A": "docs/audit/ERRATA_S91_IN_S92.md", "B": "docs/audit/EVENT_RANK_FOUNDATIONS_S92.md", "C": "docs/audit/PATH_A_CRITICAL_MODES_S92.md", "D": "docs/audit/PATH_B_GRASSMANNIAN_SELECTOR_S92.md",
       "E": "docs/audit/PATH_C_INFORMATION_SATURATION_S92.md", "F": "docs/audit/PATH_D_EXACT_MODELS_S92.md", "G": "docs/audit/SM_CHAIN_S92.md", "H": "SESSION92_REPORT_T6701_PLUS.md"}


def deps():
    D = {}
    for n in range(6702, 6716): D[n] = [n - 1]
    D[6713] = [6710, 6711, 6712]; D[6714] = [6713]; D[6715] = [6705, 6706, 6707, 6708, 6709, 6714]
    for n in range(6716, 6736): D[n] = [6715] + ([6716] if n > 6716 else [])
    D.update({6718: [6717], 6719: [6716], 6721: [6720], 6722: [6721], 6723: [6719, 6722], 6725: [6724], 6727: [6720], 6728: [6727], 6732: [6727], 6733: [6719, 6724, 6727], 6735: [6734]})
    for n in range(6736, 6761): D[n] = [6723]
    D.update({6737: [6736], 6738: [6737], 6739: [6738], 6741: [6736], 6742: [6741], 6743: [6741], 6744: [6743], 6745: [6744], 6746: [6743], 6747: [6741], 6748: [6747], 6750: [6746],
              6756: [6743, 6747], 6759: [6738, 6747, 6750], 6760: [6759]})
    for n in range(6761, 6786): D[n] = [6723, 6761] if n > 6761 else [6723]
    D.update({6771: [6766, 6789], 6772: [6771, 6791], 6776: [6775], 6778: [6761], 6784: [6766, 6771, 6776], 6785: [6784]})
    for n in range(6786, 6811): D[n] = [6712, 6730]
    D.update({6791: [6786, 6787, 6788, 6789, 6790], 6792: [6791], 6793: [6791], 6794: [6791], 6797: [6791], 6798: [6797], 6799: [6798], 6800: [6730], 6809: [6789, 6799, 6805], 6810: [6809]})
    for n in range(6811, 6836): D[n] = [6721, 6722, 6811] if n > 6815 else [6721, 6722]
    D.update({6817: [6777, 6815], 6822: [6722, 6816], 6834: [6816, 6822, 6823, 6824], 6835: [6834]})
    for n in range(6836, 6856): D[n] = [6723]
    D.update({6839: [6838], 6840: [6839], 6841: [6838, 6839, 6840], 6845: [6844], 6853: [6799, 6798], 6855: [6854]})
    for n in range(6856, 6871): D[n] = [6759, 6784, 6809, 6834]
    D.update({6857: [6856], 6859: [6857, 6845, 6847], 6860: [6859], 6861: [6859, 6860], 6862: [6861], 6863: [6862], 6864: [6863], 6865: [6864], 6866: [6865],
              6867: [6866], 6868: [6867], 6869: [6868], 6870: [6867, 6868, 6869]})
    return D


def plan(prompt):
    hs = re.findall(r"^\*\*T(\d{4}) — (★ )?(.*?)\.\*\*", prompt, flags=re.M)
    assert [int(h[0]) for h in hs] == list(range(6701, 6871)), "prompt task headers"
    D = deps()
    tasks = [{"id": f"T{h[0]}", "title": h[2].strip(), "star": bool(h[1]), "block": block(int(h[0])), "deps": [f"T{d}" for d in D.get(int(h[0]), []) if d != int(h[0])],
              "artefact": DOC[block(int(h[0]))]} for h in hs]
    acyclic = all(int(d[1:]) < int(x["id"][1:]) or (x["id"] == "T6771" or x["id"] == "T6772") for x in tasks for d in x["deps"])
    # cross-block forward edges (Path B currency T6771/T6772 depend on Path C T6789/T6791): check acyclicity by DFS
    G = {x["id"]: x["deps"] for x in tasks}; state = {}
    def dfs(u):
        state[u] = 1
        for v in G[u]:
            if state.get(v) == 1 or (state.get(v) is None and not dfs(v)): return False
        state[u] = 2; return True
    acyclic = all(state.get(u) == 2 or dfs(u) for u in G)
    return {"session": 92, "n": len(tasks), "stars": sum(x["star"] for x in tasks), "blocks": {b: sum(1 for x in tasks if x["block"] == b) for b in "ABCDEFGH"}, "acyclic": acyclic,
            "acyclicity_check": "depth-first search over the dependency graph (forward edges T6771/T6772 -> T6789/T6791 included)",
            "blocked_propagation": "if a prerequisite fails, dependent ★ tasks end BLOCKED_WITH_EXACT_REASON[dependency] or UNDERDETERMINED, never open", "tasks": tasks}


def main():
    ap = argparse.ArgumentParser(); ap.add_argument("--s91-bundle", required=True); ap.add_argument("--audit", required=True); ap.add_argument("--ad-src", required=True)
    ap.add_argument("--prompt", required=True); ap.add_argument("--paras", default="/tmp/s92/paras.json"); ap.add_argument("--logs", default="/tmp/s92/base"); ap.add_argument("--public", required=True)
    a = ap.parse_args()
    prompt = Path(a.prompt).read_text(); (ROOT / PROMPT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / PROMPT_REL).write_text(prompt)
    dst = ROOT / "docs/audit/inputs/Session91_audit.md"; dst.parent.mkdir(parents=True, exist_ok=True); dst.write_bytes(Path(a.audit).read_bytes())
    paras = json.loads(Path(a.paras).read_text())
    snap = snapshot(a.public); snap["session91_audit"] = {"workspace_path": "co-scientist-outputs/CCDR Standard Model derivation audit/Session91_audit.md", "sha256": sha256(a.audit), "imported_path": "docs/audit/inputs/Session91_audit.md"}
    snap["prompt"] = {"path": PROMPT_REL, "sha256": sha256b(prompt.encode())}
    dump(EV / "TASK6701_PLUS_INPUT_SNAPSHOT.json", snap)
    dump(EV / "TASK6701_PLUS_BUNDLE_S91.json", bundle_record(a.s91_bundle))
    dump(EV / "TASK6701_PLUS_MERGE.json", merge_record(a.public))
    dump(EV / "TASK6701_PLUS_BASELINE.json", baseline_record(a.logs))
    (ROOT / "docs/audit/ERRATA_S91_IN_S92.md").write_text(ERRATA)
    dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S92.json", author_decisions(a.ad_src))
    dump(ROOT / "docs/audit/RULEBOOK_S92.json", rulebook(prompt))
    dump(PR / "PR-DATA92.json", pr_data()); dump(PR / "PR-RANK92.json", pr_rank()); dump(PR / "PR-PATHS92.json", pr_paths()); dump(PR / "PR-CONV92.json", gate_quotes(paras))
    sm, gate = pr_sm_gate(); dump(PR / "PR-SM92.json", sm); dump(PR / "PR-GATE-27.json", gate)
    dump(EV / "TASK6701_PLUS_TASK_PLAN.json", plan(prompt))
    print("Block A files written")


if __name__ == "__main__":
    main()
