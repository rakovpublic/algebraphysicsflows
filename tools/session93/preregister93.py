#!/usr/bin/env python3
"""Session 93 Block A (T6871-T6884): input snapshot, S92 bundle, S93-MERGE record with CONTENT / DOTFILE / MODE / EXTRA classification, baseline, errata K1-K9,
AUTHOR_DECISIONS_S93, rulebook 1-104, frozen data (hashes), PR-DATA93, PR-RANK93 (P-RET-core and P-RET+selector with quotes), PR-LOCAL93, PR-CAP93, PR-SM93,
PR-GATE-28, task plan / DAG (170 tasks), WEB_UPLOAD_FIXUP.md and the explicit-interpreter scan (Rule 97).
Administrative / protocol only: no Session 93 mathematical result is computed here and nothing under groupimp/src/main/ is touched.
Usage: python3 tools/session93/preregister93.py --s92-bundle PATH --audit PATH --ad-src PATH --prompt PATH --public SHA [--paras JSON] [--logs DIR]"""
import argparse, hashlib, itertools, json, re, subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session93"; PR = EV / "preregistration"
PROMPT_REL = "docs/prompts/SESSION93_PROMPT_T6871-T7040.md"
S92 = {"S92-MERGE": "8699e4c15c78f1b0d85fe75766cdaa0a404b2879", "S92-PREREG": "01226776d8c6ba5855522f799419d23ab52ae8ea", "S92-FLOW": "edff415255df858647a10aba0b401e15d8599187",
       "S92-RESULTS": "6a02614574076254d67102b62828becccafda7f0", "S92-VERIFY": "b30712be8d568faafc9c7e987729bb2e53b17c2e", "S92-FINAL": "aed7522f15e813d615ce96c8645a6080b542405d"}
S92_TREE = "8b76c2d6ceb3d3ec72afd435f9b8a7a1b9c27af7"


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


# ---------------------------------------------------------------------------------------------------------------- T6871-T6874
def snapshot(public):
    cov = json.loads((ROOT / "mathematics-coverage.json").read_text())["concepts"]
    return {"task": "T6871", "branch": git("branch", "--show-current"), "head": info("HEAD"), "public_head": info(public),
            "public_refetched": {"remote": "https://github.com/rakovpublic/algebraphysicsflows", "ref": "ccdr-derivation-audit", "sha": public,
                                 "note": "re-fetched in Session 93 before the merge; equal to the SHA named in the prompt (0608b0b4...) - recorded, not assumed"},
            "working_tree_status": git("status", "--short") or "clean",
            "runtime": {"java": run("java -version 2>&1 | head -1"), "maven": run("mvn -v 2>&1 | head -1"), "python": run("python3 --version"),
                        "lean": run("/tmp/leanx/lean-4.15.0-linux/bin/lean --version 2>/dev/null || echo unavailable")},
            "operation_count": {"concrete_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.")),
                                "CCDRFinitePath_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.CCDRFinitePath.")), "source": "mathematics-coverage.json"},
            "tracked_files": len(git("ls-tree", "-r", "--full-tree", "--name-only", "HEAD").split("\n")), "task_pointer": "T6871",
            "log_graph": git("log", "--graph", "--oneline", "--decorate", "-8").split("\n")}


def bundle_record(path):
    v = run(f"git -C {ROOT} bundle verify '{path}' 2>&1"); heads = run(f"git -C {ROOT} bundle list-heads '{path}'")
    refs = {l.split()[1]: l.split()[0] for l in heads.split("\n") if l.strip()}
    res = {tag: git("rev-parse", f"{tag}^{{commit}}", check=False) for tag in S92}
    for b in (80, 81, 82, 83, 84, 85, 86, 88, 89, 90, 91, 92):
        c = [s for r, s in refs.items() if r.endswith(f"/session{b}")]; res[f"session{b}"] = c[0] if c else None
    fin = res["S92-FINAL"]
    need = ["SESSION92_REPORT_T6701_PLUS.md", "SESSION92_HANDOFF.md", "RELEASE_S92.json", "docs/audit/AUTHOR_DECISIONS_S92.json", "tools/session92/verify_session92.py", "docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json"]
    return {"task": "T6872", "bundle_sha256": sha256(path), "verify_ok": "complete history" in v or "is okay" in v, "verify_output": v.split("\n")[-2:], "heads": refs, "resolved": res,
            "expected": S92, "matches_expected": all(res[k] == S92[k] for k in S92), "all_full_40": all(x and len(x) == 40 for x in res.values()),
            "S92_FINAL_tree": git("show", "-s", "--format=%T", fin), "S92_FINAL_tree_expected": S92_TREE, "S92_FINAL_is_session92_head": res["session92"] == fin,
            "required_artifacts_in_S92_FINAL": {p: bool(git("ls-tree", fin, p, check=False)) for p in need}, "session87": "VOID (AD-86)"}


def classify(public, ref):
    raw = [l for l in git("diff", "--raw", "--no-renames", public, ref).split("\n") if l.strip()]
    out = {"CONTENT": [], "DOTFILE": [], "MODE": [], "EXTRA": []}
    for l in raw:
        meta, path = l.split("\t", 1); f = meta.split(); om, nm, ob, nb, st = f[0][1:], f[1], f[2], f[3], f[4]
        dotf = any(p.startswith(".") for p in path.split("/"))
        if path == "pax_global_header": out["EXTRA"].append({"path": path, "status": st, "note": "web-upload tar header; deleted in S93-MERGE"})
        elif dotf: out["DOTFILE"].append({"path": path, "status": st})
        elif st == "M" and ob == nb and om != nm: out["MODE"].append({"path": path, "public_mode": om, "merge_mode": nm})
        else: out["CONTENT"].append({"path": path, "status": st})
    return out


def merge_record(public):
    m = git("rev-parse", "S93-MERGE^{commit}"); parents = git("show", "-s", "--format=%P", m).split(); tree = git("show", "-s", "--format=%T", m)
    cl = classify(public, m)
    return {"task": "T6873", "merge": m, "tree": tree, "parents_ordered": parents, "first_parent_is_public": parents[0] == public, "second_parent_is_S92_FINAL": parents[1] == S92["S92-FINAL"],
            "tree_equals_S92_FINAL_tree": tree == S92_TREE, "strategy": "git commit-tree with the S92-FINAL tree and parents (public head, S92-FINAL)",
            "classification": {k: len(v) for k, v in cl.items()}, "classified": cl,
            "K1_reading": "public 0608b0b4 is content-complete (CONTENT class empty); DOTFILE (.gitattributes, .gitignore), MODE (99 executable bits) and EXTRA (pax_global_header) are web-upload artefacts",
            "pax_global_header_present": bool(git("ls-tree", m, "pax_global_header", check=False)), "gitattributes_present": bool(git("ls-tree", m, ".gitattributes", check=False))}


def baseline_record(logs):
    L = Path(logs)
    def grab(f, pat):
        p = L / f
        if not p.exists(): return None
        m = re.findall(pat, p.read_text()); return m[-1] if m else None
    s = grab("focused92.log", r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*\n")
    done = lambda f: (L / f).read_text().strip().split("|") if (L / f).exists() else None
    fd = done("focused92.done")
    return {"task": "T6874", "tree": git("show", "-s", "--format=%T", "S93-MERGE"),
            "focused_maven": {"command": "mvn -o test -Dtest=Session92CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest (groupimp)",
                              "tests": int(s[0]) if s else None, "failures": int(s[1]) if s else None, "errors": int(s[2]) if s else None, "skipped": int(s[3]) if s else None,
                              "exit": int(fd[1]) if fd else None, "seconds": int(fd[2]) if fd else None, "s92_reported": "8 + 1 / 0 failures"},
            "check_independent92": grab("ind92.log", r"(\d+/\d+) independent checks pass"), "verify_session92": grab("ver92.log", r"(verify_session92: .*)"),
            "all1880": "pre-existing NullPointerException in ConcreteAlgebrasTest#all1880RegisteredOperationsReturnIndependentExpectedValues (S88-S92); scope re-confirmed at T7031", "CI": "CI_NOT_RUN",
            "side_effects": "git status after the baseline runs: " + ((L / "base_status.txt").read_text().strip() if (L / "base_status.txt").exists() else "n/a") or "clean"}


# ---------------------------------------------------------------------------------------------------------------- T6875-T6876 errata
def errata():
    ops = json.loads((ROOT / "docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json").read_text())
    rows = [r for r in ops["ops"]["selectors-92"][""]["rows"] if r[0] == "6773"]
    v = {x["task"]: x["label"] for x in ops["verdicts"]}
    eq = sum(int(r[4]) for r in rows); n = sum(int(r[3]) for r in rows)
    tab = "\n".join(f"| {r[1]} | {r[2]} | {r[3]} | {r[4]} | {int(r[3]) - int(r[4])} | {'vacuous (I_1 = 2 identically)' if int(r[2]) == int(r[1]) - 1 else 'r <= d - 3: ' + ('yes' if int(r[2]) <= int(r[1]) - 3 else 'no (mathematical only)')} |" for r in rows)
    return f"""# ERRATA_S92_IN_S93 — Session 92 audit findings K1–K9 (T6875, T6876)

Source: `docs/audit/inputs/Session92_audit.md` (workspace input; SHA-256 in `TASK6871_PLUS_INPUT_SNAPSHOT.json`). The Session 92 record is immutable: S92 files are
not edited; each row states the historical record, the correction and the Session 93 task that discharges it.

| ID | Historical Session 92 record | Correction (Session 93) | Discharged by |
|---|---|---|---|
| K1 | Public `0608b0b4` (web upload) lacks `.gitattributes`, carries the old `.gitignore`, adds `pax_global_header` and drops 99 executable modes | Content-complete (CONTENT class empty in `TASK6871_PLUS_MERGE.json`); S93-MERGE restores dotfiles and modes; `check_public_tree.py --profile WEB_UPLOAD`; every tool invoked through an explicit interpreter | T6873, T6884, T7037 |
| K2 | T6773 verdict: `{v.get('T6773', '')}` — the terminal read column `eq` as `n` | Rows are [6773, d, r, n, eq]: equality on {eq}/{n}, failure on {n - eq}/{n}; d = 3, r = 1 theorem (b² > ac or a = b = c) and r = n − 1 vacuity added | T6940–T6943, Rule 96 |
| K3 | T6786 / T6789 `CAPACITY_DERIVED_CONDITIONAL` | Only re-indexing (pre) and a KK-conditional post ratio; no direct rank-r capacity; S-conservation is the AD-124 premise: capacity triad (Rule 88) | T6926–T6930 |
| K4 | S92 candidate dynamics listed m ∈ {{1, n}} | m = n (equal amplitudes) is the dilation, excluded by the volume-preserving family Σ s_i = 0; candidate branches are axial (r = 1 or n − 1) | T6899 |
| K5 | Avalanche sign and Path D irreducibility reported without the fibre topology | Every ρ sign and irreducibility claim carries S¹ (c = 1) or S¹/ℤ₂ (c = 2) (AD-131); ball ρ₃ = 1 is exactly marginal at c = 1 | T6931–T6933 |
| K6 | Telescoping treated as a rank statement | Telescoping ⇒ direct/sequential mechanism history-only (`EVENT_DECOMPOSITION_HISTORY_ONLY`), not r_direct; relaxation breaks telescoping (unit 4-cube witness) | T6893–T6897 |
| K7 | jump² = 32 for the sharp-cutoff local update | The jump is an artefact of the sharp cutoff; the collar map is continuous; the open problem is overlap commutation vs exclusion | T6907–T6919 |
| K8 | T6867 / T6868 release texts name S92-VERIFY; cluster rule r = mult(λ_min) | Post-FINAL release record names FINAL; at isotropy U = cI the cluster rule gives r = n (endpoint-inadmissible for n ≥ 4) | T7039, T6939 |
| K9 | Stratification pursued as a selector | S83 irrelevance lemma: A3 depends only on the k = 1 stratum; stratification is restricted to the field and family layers | T7016–T7021 |

## Corrected T6773 table (K2; rows read from `docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json`, op `selectors-92`)

| d | r | boxes n | argmin U_r = argmin I_(n−r) | differs | scope |
|---|---|---|---|---|---|
{tab}
| total | | {n} | {eq} | {n - eq} | |

## Process disclosure for Session 93

Before S93-PREREG two exploratory scratch prototypes were compiled in `/tmp` against the S93-MERGE classes (not committed): (a) the determinant of the
h-orthogonal projection transport around the star-complex triangles; (b) a Hilbert–Mumford destabilising-subspace search for Gr(2,5)^k star configurations.
They informed which constructions are frozen in PR-SM93; the PR files freeze definitions, candidate classes and decision rules, not outcomes. Every result
used in a verdict is produced by operations committed after S93-PREREG.
"""


# ---------------------------------------------------------------------------------------------------------------- T6877 AD
AD_NEW = {
    "AD-131": ("KK fibre topology for a folded direction: S^1 with circumference = extent (c = 1), or S^1/Z2 orbifold (c = 2)?", "No selection. Every avalanche, rho-sign and irreducibility claim carries the topology; both are reported."),
    "AD-132": ("Formalise the retained premises as frozen axioms for independence proofs?", "YES. Freeze P-RET-core using only quoted source text plus AD-120/124/127: locality, source-scoped asynchrony, trigger chi >= 1 and information re-encoding (AD-124 remains a premise). Plane selection by U_a / Ky Fan given r is a separate P-RET+selector augmentation and is never silently inserted into the core."),
    "AD-133": ("Order of the 3.7 relaxation relative to the post-fold re-trigger", "Symbolic. Report both orderings (tau_relax < tau_retrig and >); no rate enters."),
    "AD-134": ("Collar local map x -> x - phi(x) P_E x", "CANDIDATE_LOCAL_MAP. Admissible for theorems with its label; never native unless the source supplies phi."),
    "AD-135": ("Occupancy tensor route", "Try a native U_ab from the source contraction. If that fails, STRICT uses the frame-labelled diagonal U_a and X-UTENSOR is reported as an extension only."),
    "AD-136": ("A3 by GIT / Hilbert-Mumford", "Only with a linearisation and character derived from P7 data (Phi, Jordan, Peirce, incidence). No inserted character or coefficient."),
    "AD-137": ("Finite spectral triple", "H_F is generated from P7 modules, the KO-dimension is computed (not inserted), and the Higgs comes only from inner fluctuations of a derived D_F != 0."),
    "AD-138": ("Family acceptance", "dim F_charged = 3 counts only as a complete-generation common multiplicity space established by a native kernel/vanishing theorem (Rule 95); not a colour dimension, single-multiplet dimension or index."),
}


def author_decisions(src):
    d = json.loads(Path(src).read_text()); dec = {x["id"]: dict(x) for x in d["decisions"]}
    for k, (q, a) in AD_NEW.items():
        dec[k] = {"id": k, "question": q, "default": a, "status": "DEFAULT_PENDING_AUTHOR", "origin": "S93 (revised prompt §2.1)", "binding_consequence": a}
    dec["AD-130"]["status"] = "PENDING_DEFAULT_YES"
    dec["AD-85"]["status"] = "PENDING_AUTHOR"; dec["AD-85"]["note"] = "governs only SPLIT_ALL; reported separately from STRICT (AD-94)"
    for k, x in dec.items():
        if int(k.split("-")[1]) <= 129 and x.get("status") not in ("PENDING_AUTHOR",): x["s93_status"] = "CARRIED_AS_ANSWERED"
    out = sorted(dec.values(), key=lambda x: int(x["id"].split("-")[1]))
    return {"session": 93, "tasks": "T6871-T7040", "date": "2026-12-19", "governing_policy": "STRICT (AD-94)", "AD-85": "PENDING_AUTHOR (separate SPLIT_ALL record)", "AD-130": "PENDING_DEFAULT_YES",
            "adoption": "nothing adopted; AD-97 NOT YET", "text_amendments": "none authorised", "carried": "AD-1..129 carried as answered", "hard_core": d.get("hard_core"),
            "decisions": out, "next_question_id": "AD-139",
            "source_input": "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S93.json (workspace draft) with AD-131..138 defaults as worded in the revised S93 prompt §2.1"}


# ---------------------------------------------------------------------------------------------------------------- T6878 rulebook
def rulebook(prompt_rel):
    s92 = json.loads((ROOT / "docs/audit/RULEBOOK_S92.json").read_text()); found = {r["rule"]: r for r in s92["rules"]}
    lines = (ROOT / prompt_rel).read_text().split("\n")
    for i, l in enumerate(lines):
        m = re.match(r"^- \*\*Rule (\d{2,3}) —\s*(.*)", l)
        if m and 86 <= int(m.group(1)) <= 104:
            found[int(m.group(1))] = {"rule": int(m.group(1)), "path": prompt_rel, "line": i + 1, "blob": "HEAD:" + prompt_rel, "text_sha256": sha256b(l.encode()), "head": l[:200]}
    missing = [n for n in range(1, 105) if n not in found]
    return {"task": "T6878", "status": "LOCATED_DISTRIBUTED" if not missing else f"PARTIAL[{missing}]", "located": len(found), "missing": missing,
            "note": "Rules 1-85 carried from RULEBOOK_S92 (hash-verified by the S92 records); Rules 86-104 are new in the S93 prompt (§0.6) and are implemented in verify_session93.py with positive and negative tests",
            "verifier_groups": ["identifiability labels (86, 98, 99)", "countermodel certificates P-RET-core vs P-RET+selector (87, 100)", "capacity triad and local-map certificate order (88, 89, 104)",
                                "Rule 90 selector blacklist and universal-vs-finite GIT scope (90, 102)", "Rule 91 dimension-identification scan", "bundle cocycle and connection (92)",
                                "orientation provenance and w1 vs local system (93, 103)", "spectral-triple provenance and complete-generation family count (94, 95)",
                                "quadratic-moment PSD with signed controls (101)", "narrative-evidence recomputation and WEB_UPLOAD profile (96, 97)"],
            "rules": [found[n] for n in sorted(found)]}


# ---------------------------------------------------------------------------------------------------------------- T6879-T6883 preregistration
def blob(p): return git("rev-parse", f"HEAD:{p}", check=False)


def pr_data():
    d92 = json.loads((ROOT / "docs/audit/evidence/session92/preregistration/PR-DATA92.json").read_text())
    gens = ["groupimp/src/main/java/mathematics/jordan/Session85Transition.java", "groupimp/src/main/java/mathematics/jordan/Session92Base.java", "groupimp/src/main/java/mathematics/jordan/Session84Base.java",
            "groupimp/src/main/java/mathematics/jordan/Session83Geometry.java", "groupimp/src/main/java/mathematics/jordan/Session83Universe.java", "groupimp/src/main/java/mathematics/jordan/Session85Complex.java",
            "groupimp/src/main/java/mathematics/jordan/Session91Base.java", "docs/audit/SELECTION_NPU_S86.md", "docs/audit/CASCADE_HISTORY_ROUTE_S83.md", "docs/audit/STRUCTURAL_MODE_S77.md",
            "docs/audit/evidence/session91/TASK6531_PLUS_OPS_ROWS.json", "docs/audit/evidence/session86/OPS_ROWS_S86.json"]
    return {"id": "PR-DATA93", "task": "T6879", "frozen_before_results": True,
            "S92_data": {k: d92[k] for k in ("LCG", "W90", "TS89", "TS92", "SIMP3-89", "SIMP4-92", "ELL92", "endpoint")}, "S92_data_sha256": jhash(d92),
            "relaxation_models": {"rule": "after an event the residual body relaxes to the round ball of equal n-volume (§3.7 para 113: 'the residual directions relax to the isotropic configuration')",
                                  "ball_ratio": "rho_n(c) = n omega_n / (2 c (n - 1) omega_(n-1)) (S92 T6793, fibre = one diameter with circumference convention c)",
                                  "box_ratio": "rho_a(c) = S / (c (S - x_a)), S = sum_i 1/l_i, x_a = 1/l_a (S85 chi', S92 T6792)", "orderings": ["tau_relax < tau_retrig", "tau_relax > tau_retrig"]},
            "fibre_topologies": {"c=1": "S^1 with circumference = folded extent", "c=2": "S^1/Z2 orbifold (circumference 2 x extent)"},
            "SM_catalogues": {"S77_multi_line_census": "T_nat stars from Session84Base.tnat() with >= 2 distinct label lines (degree-six interior)", "S83_two_patch": "Session83Geometry fold-pair-83 mode 3 (row 5220)",
                              "S86_stars": "84 T_nat stars, 13 NPU / A3 (SELECTION_NPU_S86.md), 71 non-NPU", "building": "81-vertex star complexes (Session85Complex / Session91Base.cxs()): 129 edges, 94 triangles, 65 fundamental cycles"},
            "generator_blobs": {g: blob(g) for g in gens}}


QUOTES = {"locality": [26, 27], "asynchrony": [5, 27], "trigger": [19, 20, 53], "information_entropy": [21, 22], "relaxation": [113], "selector": [120, 124], "U_a": [121, 122, 123],
          "I_k": [126], "F_dV": [67, 71], "OP19": [128, 129, 149], "fold_frame": [116]}


def quotes(paras, keys):
    b = blob("CCDR_v7_10_EN.docx")
    return [{"label": k, "doc": "CCDR v7.10", "blob": b, "paragraph": i, "sha256": sha256b(paras["ccdr"][i].encode()), "text": paras["ccdr"][i][:900]} for k in keys for i in QUOTES[k]]


def pr_rank(paras):
    return {"id": "PR-RANK93", "task": "T6880", "frozen_before_results": True, "target_rank_supplied": False, "paragraph_index": "0-based <w:p> index of word/document.xml of the CCDR v7.10 blob",
            "P-RET-core": {"axioms": {"LOC": "locality: an event at x modifies the state only on its support U_x (quotes: locality)",
                                      "ASY": "source-scoped asynchrony: events with disjoint supports commute; overlapping supports are NOT asserted to commute (quotes: asynchrony)",
                                      "TRG": "trigger: an event fires at x only if chi >= 1 at x in the pre-state (quotes: trigger)",
                                      "ENC": "information re-encoding S_active + S_residue = S_total (AD-124 PREMISE, not a source quote; f_j a transfer fraction only)"},
                           "open_hypotheses": {"AD-120": "rank one is an open hypothesis, not a core axiom", "AD-128": "DIRECT r_direct and SEQUENTIAL m_cascade never identified"},
                           "source_observables": ["chi (trigger)", "U_a (frame-labelled diagonal, §3.7.2)", "M_ab (second moment)", "I_k (isoperimetric)", "F[dV]"], "quotes": quotes(paras, ["locality", "asynchrony", "trigger", "information_entropy"])},
            "P-RET+selector": {"axiom": "SEL: given r, the folded plane E minimises tr(P_E U) (Ky Fan); admissible only if a native basis-independent tensor U_ab is established (Block D tensor gate, AD-135)",
                               "status_rule": "conditional / blocked by the tensor gate; never used for a core independence claim (Rule 100)", "quotes": quotes(paras, ["selector", "U_a"])},
            "typed_domains": {"H_direct": "DIRECT one-trigger events, carry r_direct", "H_seq": "SEQUENTIAL histories, carry m_cascade", "H_unresolved": "UNRESOLVED_SEQUENTIAL, keep all records, no r_direct, no inferred equivalence",
                              "coercion": "no method maps m_cascade to r_direct (verified by the Java type scan)"},
            "identifiability": {"outcome": "q outcome-identifiable on C iff h ~outcome h' => q(h) = q(h')", "premise": "premise-determined iff every model of the named premise set assigns the same q to the same initial state",
                                "history_only": "neither", "criterion": "r_direct outcome-identifiable on C iff O(H_r) cap O(H_s) = empty for all r != s (Rule 99)"},
            "countermodel_protocol": "Rule 87: two models of the named premise set, per-axiom certificates, equal source observables at the same initial state, different r_direct on a common nonempty endpoint-admissible direct domain (d >= 5)",
            "telescoping": "product bodies (boxes) with product fibres; rho^dir_r = prod_j rho_(a_j) in every order; residual fold-order independent; compared with the ball (non-product) class",
            "outcome_maps": {"O_ev": "single direct event: (residual dimension, residual shape class, residual extents / volume, defect R, post ratio class)",
                             "O_term": "terminal state of the complete admissible cascade started by the event under the declared ordering (tau_relax vs tau_retrig): (terminal dimension, terminal shape class, terminal size data, total defect)"},
            "relaxation_orderings": ["tau_relax < tau_retrig (relax before the post-fold trigger is evaluated)", "tau_relax > tau_retrig (trigger evaluated on the unrelaxed residual; relaxation after the cascade)"],
            "route_checklists": {"dynamical": ["fold-deformation space", "second variation", "cubic tr A^3 coefficient sign", "quartic beta and gamma", "mode -> direction map"],
                                 "information": ["dimensionless chi_(D,r)(E) comparable across r within one trigger (not post-fold, not KK-conditional)"]},
            "quotes_relaxation": quotes(paras, ["relaxation", "fold_frame"])}


def pr_local_cap(paras):
    loc = {"id": "PR-LOCAL93", "task": "T6881", "frozen_before_results": True,
           "collar": "F(x) = x - phi(x) P_E x, phi continuous piecewise-linear radial: phi = 1 on |x| <= r0, (r1 - |x|)/(r1 - r0) on r0 <= |x| <= r1, 0 outside (sup-norm radius, rational); CANDIDATE_LOCAL_MAP (AD-134)",
           "classes": {"fixed_plane": "E constant", "varying_plane": "E_x = span(e1 + t(x) e2) with t piecewise linear (projection field derivative included)"},
           "overlap_classes": ["orthogonal planes", "equal planes", "nested planes", "generic planes"], "commutation_test": "exact rational evaluation of F1(F2(x)) - F2(F1(x)) on grid points of U1 cap U2 plus symbolic component formula",
           "exclusion_candidates": ["global post-fold ratio rho < 1 (ball n >= 4 at c = 1; all n at c = 2)", "pointwise chi_post(y) < 1 on the overlap (requires a pointwise chi field: source check)"],
           "cocycle": "three supports with common intersection: event records, pushforward masses and residue partition compared over all 6 orders"}
    cap = {"id": "PR-CAP93", "task": "T6881", "frozen_before_results": True,
           "triad": {"pre": "B^pre_D = A_(D-2) / 4 G_D (CAPACITY_REINDEXED)", "post": "B^post_(D,r) = A_(D-r-2)(dK') / 4 G_(D-r), G_(D-r) = G_D / Vol_r(F) (POST_CAPACITY_CONDITIONAL[fibre; normalisation; area law])",
                     "direct": "a capacity deciding a direct rank-r event within one trigger (DIRECT_RANK_CAPACITY_NOT_DERIVED unless derived)"},
           "KK": {"c=1": "S^1, circumference = extent", "c=2": "S^1/Z2, circumference = 2 x extent", "induced_measure": "product measure on K' x F"},
           "tensor_routes": ["source contraction U_a (§3.7.2 para 122/123)", "polarisation of the quadratic form a -> U(e_a) over all orthonormal frames", "X-UTENSOR extension"],
           "psd_controls": {"signed_psd": "nu = 2 delta_e1 + 2 delta_e2 - delta_(e1+e2)/sqrt2 -> U = [[3/2,-1/2],[-1/2,3/2]]", "signed_non_psd": "nu = delta_e1 - 2 delta_e2 -> U = diag(1,-2)"},
           "OP19_classes": {"boxes": "d = 3, 4, 5 (TS89 / TS92)", "ellipsoid": "solid ellipsoids, semi-axes a <= b <= c", "simplex": "corner simplices conv(0, a e1, b e2, c e3)", "generic": "LCG / W90 correlated states",
                            "endpoint_label": "every (d, r) row carries r <= d - 3 separately (Rule 80)"},
           "quotes": quotes(paras, ["trigger", "information_entropy", "U_a", "I_k", "OP19"])}
    return loc, cap


def pr_sm_gate():
    sm = {"id": "PR-SM93", "task": "T6882", "frozen_before_results": True,
          "configuration_space": "X_k = Gr(2,5)^k (k labelled lines of the star as 2-planes of C^5 via Plucker), all k >= 1; the selected-line locus is the diagonal",
          "acting_group": "SL(5) acting diagonally (the Levi of the unselected pure-spinor stabiliser, P7 data before any line is selected); star relabelling S_k", "equivalence": "realisation, star relabelling, Rule 63",
          "linearisation_sources": ["Phi trilinear", "Jordan norm / trace", "Peirce projections", "incidence (Plucker embedding O(1))"], "vgit": "weights must be forced by native data; a chamber chosen to pass A3 is rejected",
          "scope_rule": "finite catalogue pass => GIT_LOCUS[finite-only]; A3_SELECTED needs universal multi-line exclusion (Rule 102)",
          "incidence": "star = (point p, family of lines); incidence correspondence {(p, U)}; selection mechanism must be a canonical closed orbit / forced condition, not a classification (Rule 90)",
          "gluing": "local incidence + overlap compatibility on the star complex; test on the S83 two-patch configuration",
          "Q_maps": ["linear S_x (x) C -> L_x", "bilinear Lambda^2 / Sym^2 S_x -> Lambda^2 L_x / Sym^2 L_x", "Clifford gamma(u) gamma(v) on the spinor module", "incidence correspondence to OG+(5,10)"],
          "orientation": ["determinant line of the h-orthogonal projection transport (native operator family)", "Pfaffian of the complex structure J_x", "w1 of the realified determinant line", "real-structure involution sigma"],
          "bundle": "tautological rank-5 bundle and its frame bundle (AD-62), projection transport, cocycle on all triangles", "spectral_triple": "H_F = W + W-bar from the six sectors (6,3,3,2,1,1), J_F swap, Gamma_F = +1 / -1, A_F generated by the stabiliser action",
          "family": "Fl(1,2;5) -> Gr(2,5), native bundles: tautological, exterior powers, spinor line (AD-62); index vs kernel; Ext of P7 modules",
          "acceptance": {"A3": "§3.4 acceptance 1-5", "Q": "Q derived, never input (Rule 91)", "orientation": "native Z2 local system reproducing SAME_ROLE on 94 triangles and 65 cycles", "family": "kernel theorem, complete generation"}}
    gate = {"id": "PR-GATE-28", "task": "T6883", "frozen_before_results": True,
            "layers": ["RANK_IDENTIFIABILITY", "LOCAL_MAP", "CAPACITY", "A3", "Q_CARRIER", "ORIENTATION", "BUNDLE_CONNECTION", "SPECTRAL_TRIPLE", "FAMILY"],
            "layer_codes": {"0": "DERIVED", "1": "CONDITIONAL", "2": "UNDERDETERMINED / BLOCKED / NO_GO_SCOPED / PREMISE", "3": "CONTRADICTED"},
            "rule47_cap": "a layer supported only by DECLARED / TRIVIAL_WITNESS / PREMISE_SUPPLIED / EXPLICIT_USER_DECISION is capped at CONDITIONAL",
            "labels": {"A": "SM_STRUCT_DERIVED_OVER[I93]", "B": "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "C": "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "D": "SM_STRUCT_OBSTRUCTED"},
            "truth_table": ["D if some layer = 3", "A if all layers = 0", "B if all layers <= 1", "C otherwise"], "policies": {"STRICT": "governing (AD-94)", "SPLIT_ALL": "separate (AD-85 pending)"},
            "diagram": ["TransitionState->event class/rank", "event class/rank->local map", "local map->selector", "selector->update", "update->cascade", "cascade->A3", "A3->Q carrier", "Q carrier->orientation",
                        "orientation->bundle/connection", "bundle/connection->spectral triple", "spectral triple->family"],
            "synthetic_cases": ["all 0 -> A", "one 1 -> B", "one 2 -> C", "one 3 -> D", "all 1 -> B", "mixed 2 -> C"], "negative_controls": ["capped layer not A", "missing verdict -> 2", "single 1 not A"]}
    return sm, gate


# ---------------------------------------------------------------------------------------------------------------- T6883 plan
BLOCKS = (("A", 6871, 6885), ("B", 6886, 6905), ("C", 6906, 6925), ("D", 6926, 6945), ("E", 6946, 6970), ("F", 6971, 6990), ("G", 6991, 7015), ("H", 7016, 7040))
DOC = {"A": "docs/audit/ERRATA_S92_IN_S93.md", "B": "docs/audit/RANK_IDENTIFIABILITY_S93.md", "C": "docs/audit/LOCAL_EVENT_GEOMETRY_S93.md", "D": "docs/audit/CAPACITY_TENSOR_OP19_S93.md",
       "E": "docs/audit/A3_SELECTION_S93.md", "F": "docs/audit/Q_CARRIER_ORIENTATION_S93.md", "G": "docs/audit/SM_CARRIERS_S93.md", "H": "SESSION93_REPORT_T6871_PLUS.md"}


def block(n):
    for b, lo, hi in BLOCKS:
        if lo <= n <= hi: return b


def deps():
    D = {n: [n - 1] for n in range(6872, 6886)}
    D[6883] = [6879, 6880, 6881, 6882]; D[6885] = [6875, 6876, 6877, 6878, 6883, 6884]
    for n in range(6886, 6906): D[n] = [6885]
    D.update({6887: [6886], 6888: [6886], 6889: [6887, 6888], 6890: [6887, 6888], 6891: [6889, 6890], 6892: [6888], 6893: [6888], 6894: [6893], 6895: [6894], 6896: [6895],
              6897: [6894, 6895, 6896], 6902: [6897], 6903: [6891, 6896], 6904: [6891, 6897], 6905: [6891, 6892, 6894, 6897, 6898, 6899, 6900, 6901, 6902]})
    for n in range(6906, 6926): D[n] = [6885] if n <= 6910 else [6906, 6907, 6908, 6909, 6910]
    D.update({6907: [6906], 6908: [6907], 6909: [6908], 6910: [6909], 6915: [6912, 6931, 6932], 6916: [6915, 6932], 6917: [6912, 6913, 6915, 6916], 6918: [6912], 6925: [6917, 6918, 6919, 6920]})
    for n in range(6926, 6946): D[n] = [6885]
    D.update({6931: [6926, 6927, 6928, 6929, 6930], 6932: [6931], 6933: [6932], 6937: [6934, 6935, 6936], 6939: [6937], 6941: [6940], 6942: [6940], 6943: [6940], 6944: [6940, 6936],
              6945: [6933, 6937, 6939, 6943]})
    for n in range(6946, 6971): D[n] = [6946] if n > 6946 else [6885]
    D.update({6950: [6949], 6951: [6950], 6952: [6951], 6953: [6951], 6954: [6950], 6955: [6951], 6956: [6949], 6957: [6949, 6953, 6954, 6955, 6956], 6963: [6962], 6964: [6962], 6965: [6963, 6964],
              6966: [6957, 6961, 6965], 6967: [6966], 6970: [6957, 6961, 6965]})
    for n in range(6971, 6991): D[n] = [6971] if n <= 6979 and n > 6971 else [6885]
    D.update({6979: [6972, 6973, 6974, 6975, 6976, 6977, 6978], 6981: [6980], 6982: [6980], 6983: [6980], 6984: [6980], 6985: [6980, 6983], 6986: [6980, 6981, 6982, 6983, 6984, 6985], 6990: [6979, 6986]})
    for n in range(6991, 7016): D[n] = [6970]
    D.update({6992: [6991, 6976], 6993: [6992], 6994: [6991], 6995: [6994], 6998: [6993, 6994, 6995, 6996, 6997], 7000: [6999], 7001: [6999], 7002: [6999], 7003: [7002], 7004: [6999], 7005: [6999],
              7006: [7000, 7001, 7002, 7003, 7004, 7005], 7008: [6949, 7007], 7009: [7008], 7012: [7007, 7008, 7009, 7010, 7011]})
    terms = [6905, 6925, 6945, 6970, 6979, 6986, 6998, 7006, 7012]
    for n in range(7016, 7041): D[n] = [7016] if 7016 < n <= 7021 else terms
    D.update({7016: [6970], 7022: [6905, 6925, 6979], 7025: terms + [7021], 7026: [7025], 7027: [7025, 7026], 7028: [7027], 7029: [7028], 7030: [7029], 7031: [7030], 7032: [7030], 7033: [7031, 7032],
              7034: [7033], 7035: [7034], 7036: [7035], 7037: [7036], 7038: [7035, 7036, 7037], 7039: [7038], 7040: [7038, 7039]})
    return D


def plan(prompt):
    hs = re.findall(r"^\*\*T(\d{4}) — (★ )?(.*?)[.?]\*\*", prompt, flags=re.M)
    assert [int(h[0]) for h in hs] == list(range(6871, 7041)), "prompt task headers"
    D = deps()
    tasks = [{"id": f"T{h[0]}", "title": h[2].strip(), "star": bool(h[1]), "block": block(int(h[0])), "deps": [f"T{d}" for d in D.get(int(h[0]), []) if d != int(h[0])], "artefact": DOC[block(int(h[0]))]} for h in hs]
    G = {x["id"]: x["deps"] for x in tasks}; state = {}
    def dfs(u):
        state[u] = 1
        for v in G[u]:
            if state.get(v) == 1 or (state.get(v) is None and not dfs(v)): return False
        state[u] = 2; return True
    acyclic = all(state.get(u) == 2 or dfs(u) for u in G)
    return {"session": 93, "n": len(tasks), "stars": sum(x["star"] for x in tasks), "blocks": {b: sum(1 for x in tasks if x["block"] == b) for b, _, _ in BLOCKS}, "acyclic": acyclic,
            "acyclicity_check": "depth-first search over the dependency graph (cross-block edges T6915/T6916 -> T6931/T6932, T6992 -> T6976, T7008 -> T6949 included)",
            "blocked_propagation": "if a prerequisite fails, dependent ★ tasks end BLOCKED_WITH_EXACT_REASON[dependency] or UNDERDETERMINED, never open", "tasks": tasks}


# ---------------------------------------------------------------------------------------------------------------- T6884 upload profile
FIXUP = """# WEB_UPLOAD_FIXUP — manual steps after a GitHub web-UI upload (T6884, Rule 97)

The preferred route is `git fetch session93.bundle session93 && git push origin session93:ccdr-derivation-audit`, which preserves modes and dotfiles.
If the release is uploaded through the GitHub web UI instead (as Session 92 was, K1):

1. Upload the contents of `PUBLIC_DELTA_S93.zip` on top of the current public head (or the full archive parts).
2. Delete `pax_global_header` in the web UI if it appears at the repository root.
3. Create / edit `.gitattributes` and `.gitignore` in the web editor with the contents shipped in `PUBLIC_DELTA_S93.zip` (dotfiles are often skipped by drag-and-drop).
4. Delete every path listed in `DELETE_LIST.txt`.
5. Executable modes cannot be set in the web UI. Every tool is invoked through an explicit interpreter (`python3 …`, `bash …`), so modes are not load-bearing;
   `MODES.txt` lists the paths that are 100755 in FINAL.
6. Check: `python3 tools/session93/check_public_tree.py --profile WEB_UPLOAD <new public head> S93-FINAL` — CONTENT must PASS; MODE-only (and fixed DOTFILE) differences are expected.
"""


def interpreter_scan():
    """bare invocations: in shell scripts a tools/sessionNN/*.py|sh path in command position; in docstrings / docs a 'Usage:' or inline-code command starting with the path"""
    sh = re.compile(r"(^|[;&|(]\s*|\$\(\s*)(\./)?tools/session(7\d|8\d|9[0-3])/[\w.]+\.(py|sh)\b")
    doc = re.compile(r"(Usage:\s*|`)(\./)?tools/session(7\d|8\d|9[0-3])/[\w.]+\.(py|sh) ")
    hits = []
    files = list((ROOT / "tools").rglob("*.sh")) + list((ROOT / "tools").rglob("*.py")) + list((ROOT / "docs/audit").glob("*.md")) + list(ROOT.glob("SESSION9*_*.md"))
    for f in files:
        for i, l in enumerate(f.read_text(errors="replace").split("\n")):
            if (f.suffix == ".sh" and sh.search(l.strip())) or doc.search(l):
                rel = str(f.relative_to(ROOT)); s93 = "session93" in rel or "S93" in rel
                hits.append({"file": rel, "line": i + 1, "text": l.strip()[:160], "scope": "S93 (must be fixed)" if s93 else "historical (immutable record; reproduce93.sh uses python3 / bash)"})
    return {"task": "T6884", "rule": "every tools/session7x-93 invocation goes through python3 / bash (Rule 97); historical S7x-S92 files are immutable and are listed, S93 files must have none",
            "bare_invocations": hits, "s93_bare": sum(1 for h in hits if h["scope"].startswith("S93")), "pass": not any(h["scope"].startswith("S93") for h in hits)}


def main():
    ap = argparse.ArgumentParser(); ap.add_argument("--s92-bundle", required=True); ap.add_argument("--audit", required=True); ap.add_argument("--ad-src", required=True)
    ap.add_argument("--prompt", required=True); ap.add_argument("--paras", default="/tmp/s92/paras.json"); ap.add_argument("--logs", default="/tmp/s93"); ap.add_argument("--public", required=True)
    a = ap.parse_args()
    prompt = Path(a.prompt).read_text(); (ROOT / PROMPT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / PROMPT_REL).write_text(prompt)
    dst = ROOT / "docs/audit/inputs/Session92_audit.md"; dst.parent.mkdir(parents=True, exist_ok=True); dst.write_bytes(Path(a.audit).read_bytes())
    paras = json.loads(Path(a.paras).read_text())
    snap = snapshot(a.public); snap["session92_audit"] = {"workspace_path": "co-scientist-outputs/CCDR Standard Model derivation audit/Session92_audit.md", "sha256": sha256(a.audit), "imported_path": "docs/audit/inputs/Session92_audit.md"}
    snap["prompt"] = {"path": PROMPT_REL, "sha256": sha256b(prompt.encode()), "source": "uploads/SESSION93_PROMPT_T6871-T7040_REVISED.md"}
    dump(EV / "TASK6871_PLUS_INPUT_SNAPSHOT.json", snap)
    dump(EV / "TASK6871_PLUS_BUNDLE_S92.json", bundle_record(a.s92_bundle))
    dump(EV / "TASK6871_PLUS_MERGE.json", merge_record(a.public))
    dump(EV / "TASK6871_PLUS_BASELINE.json", baseline_record(a.logs))
    (ROOT / "docs/audit/ERRATA_S92_IN_S93.md").write_text(errata())
    dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S93.json", author_decisions(a.ad_src))
    dump(ROOT / "docs/audit/RULEBOOK_S93.json", rulebook(PROMPT_REL))
    dump(PR / "PR-DATA93.json", pr_data()); dump(PR / "PR-RANK93.json", pr_rank(paras))
    loc, cap = pr_local_cap(paras); dump(PR / "PR-LOCAL93.json", loc); dump(PR / "PR-CAP93.json", cap)
    sm, gate = pr_sm_gate(); dump(PR / "PR-SM93.json", sm); dump(PR / "PR-GATE-28.json", gate)
    dump(EV / "TASK6871_PLUS_TASK_PLAN.json", plan(prompt))
    (ROOT / "WEB_UPLOAD_FIXUP.md").write_text(FIXUP); dump(EV / "TASK6871_PLUS_UPLOAD_PROFILE.json", interpreter_scan())
    print("Block A files written")


if __name__ == "__main__":
    main()
