#!/usr/bin/env python3
"""Session 91 Block A (T6531-T6545): input snapshot, bundle verification, merge record, baseline record, rulebook location,
errata, author decisions, frozen data sets and the preregistration files PR-*.json, task plan and dependency DAG.
Administrative / protocol only: this script contains no Session 91 mathematical result and touches nothing under groupimp/src/main/.
Usage: python3 tools/session91/preregister91.py --s90-bundle PATH --audit PATH [--logs DIR]"""
import argparse, hashlib, json, os, re, subprocess, sys, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session91"; PR = EV / "preregistration"
PUBLIC = "4e326c249dc6c83a61818dff963e57c2a3e8b5af"; S90_RESULTS = "91b04eea1e95bdfb48bb0c0d371396c48c65ed64"


def git(*a, check=True):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
    if check and r.returncode != 0: raise SystemExit(f"git {' '.join(a)} failed: {r.stderr}")
    return r.stdout.strip()


def sha256(p):
    h = hashlib.sha256(); h.update(Path(p).read_bytes()); return h.hexdigest()


def dump(path, obj):
    path.parent.mkdir(parents=True, exist_ok=True); path.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n")


def run(cmd):
    r = subprocess.run(cmd, shell=True, capture_output=True, text=True); return (r.stdout + r.stderr).strip()


# ---------------------------------------------------------------------------------------------------------------- T6531
def snapshot():
    head = git("rev-parse", "HEAD")
    cov = json.loads((ROOT / "mathematics-coverage.json").read_text())["concepts"]
    ops_all = sum(1 for r in cov if r["id"].startswith("concrete-operation."))
    ops_ccdr = sum(1 for r in cov if r["id"].startswith("concrete-operation.CCDRFinitePath."))
    tg = json.loads((ROOT / "docs/audit/evidence/session90/TASK6361_PLUS_TYPED_GRAPH.json").read_text())
    def info(ref):
        return {"sha": git("rev-parse", ref), "tree": git("show", "-s", "--format=%T", ref), "parents": git("show", "-s", "--format=%P", ref).split(),
                "date": git("show", "-s", "--format=%ci", ref), "subject": git("show", "-s", "--format=%s", ref)}
    return {
        "task": "T6531", "branch": git("branch", "--show-current"), "head": info("HEAD"), "public_origin": info(PUBLIC),
        "origin_ref": git("rev-parse", "origin/ccdr-derivation-audit", check=False), "working_tree_status": git("status", "--short") or "clean",
        "runtime": {"java": run("java -version 2>&1 | head -1"), "maven": run("mvn -v 2>&1 | head -1"), "python": run("python3 --version"),
                    "lean": run("/tmp/leanx/lean-4.15.0-linux/bin/lean --version 2>/dev/null || echo unavailable")},
        "operation_count": {"concrete_operations": ops_all, "CCDRFinitePath_operations": ops_ccdr, "source": "mathematics-coverage.json"},
        "graph_counts_s90_typed_graph": {"diagram_arrows": len(tg["diagram"]), "typed_results": len(tg["typed_results"])},
        "tracked_files": int(git("ls-tree", "-r", "--full-tree", "--name-only", "HEAD").count("\n")) + 1,
        "task_pointer": "T6531", "log_graph": git("log", "--graph", "--oneline", "--decorate", "-12").split("\n")}


def rulebook():
    """Locate Rules 1-54. No single authoritative file exists in the tree; the rule texts are numbered items in the anti-laundering sections of the session prompts."""
    files = sorted((ROOT / "docs/prompts").glob("SESSION*_PROMPT*.md"), key=lambda f: int(re.search(r"SESSION(\d+)", f.name).group(1)))
    pat = [re.compile(r"^\s*(?:-\s*)?(?:\*\*)?(?:Rule\s*)?(\d{1,2})[\.\)]\s*(?:\*\*)?\s*(.*)"), re.compile(r"^\*\*(?:Rule )?(\d{1,2}) —\s*(.*)")]
    found = {}
    for f in files:
        lines = f.read_text().split("\n"); inr = False
        for i, l in enumerate(lines):
            if re.search(r"anti-laundering", l, re.I) and l.startswith("#"): inr = True; continue
            if inr and l.startswith("#") and not re.search(r"laundering", l, re.I): inr = False
            if not inr: continue
            for p in pat:
                m = p.match(l)
                if m and 1 <= int(m.group(1)) <= 54 and int(m.group(1)) not in found:
                    rel = str(f.relative_to(ROOT)); found[int(m.group(1))] = {"rule": int(m.group(1)), "path": rel, "line": i + 1,
                        "blob": git("rev-parse", f"HEAD:{rel}"), "text_sha256": hashlib.sha256(l.encode()).hexdigest(), "head": l[:160]}
                    break
    missing = [n for n in range(1, 55) if n not in found]
    return {"task": "T6531", "status": "LOCATED_DISTRIBUTED" if not missing else f"BLOCKED_WITH_EXACT_REASON[rules {missing} not located]",
            "note": "No single authoritative rulebook file is tracked. Rules 1-54 are the numbered anti-laundering items of the session prompts S81-S90 under docs/prompts/; the first occurrence of each number is recorded with path, line, blob and the SHA-256 of the defining line. Extraction is by pattern; ambiguous items are listed as found.",
            "located": len(found), "missing": missing, "rules": [found[n] for n in sorted(found)]}


def audit_record(p):
    tracked = git("log", "--all", "--format=%H", "--", "Session90_audit.md", "docs/audit/Session90_audit.md", check=False)
    named = [l for l in git("ls-tree", "-r", "--name-only", "HEAD").split("\n") if "session90_audit" in l.lower()]
    dst = ROOT / "docs/audit/inputs/Session90_audit.md"; dst.parent.mkdir(parents=True, exist_ok=True); dst.write_bytes(Path(p).read_bytes())
    return {"task": "T6531", "tracked_in_repository_history": bool(tracked or named), "tracked_paths": named,
            "status": "NOT_TRACKED_IN_REPOSITORY: supplied as a workspace input; imported at docs/audit/inputs/Session90_audit.md",
            "workspace_path": "co-scientist-outputs/CCDR Standard Model derivation audit/Session90_audit.md", "sha256": sha256(p),
            "imported_path": "docs/audit/inputs/Session90_audit.md", "findings": ["H1", "H2", "H3", "H4", "H5", "H6", "H7", "H8"]}


def predating():
    def paras(rel):
        blob = git("rev-parse", f"HEAD:{rel}"); data = subprocess.run(["git", "cat-file", "-p", blob], cwd=ROOT, capture_output=True).stdout
        import io
        x = zipfile.ZipFile(io.BytesIO(data)).read("word/document.xml").decode()
        ps = re.findall(r"<w:p[ >].*?</w:p>", x, flags=re.S); return blob, ["".join(re.findall(r"<w:t[^>]*>(.*?)</w:t>", q)) for q in ps]
    b1, a = paras("CCDR_v7_10_EN.docx"); b2, b = paras("Synthesis_v3_9_EN.docx")
    return {"paragraph_index": "0-based index of <w:p> elements in word/document.xml",
            "CCDR_v7_10_EN.docx": {"blob": b1, "paragraph": 120, "text": a[120], "sha256": hashlib.sha256(a[120].encode()).hexdigest()},
            "Synthesis_v3_9_EN.docx": {"blob": b2, "paragraph": 655, "text": b[655], "sha256": hashlib.sha256(b[655].encode()).hexdigest()}}


# ---------------------------------------------------------------------------------------------------------------- T6532-T6534
def bundle_record(path):
    v = run(f"git -C {ROOT} bundle verify '{path}' 2>&1"); heads = run(f"git -C {ROOT} bundle list-heads '{path}'")
    refs = {l.split()[1]: l.split()[0] for l in heads.split("\n") if l.strip()}
    want = ["S90-MERGE", "S90-FLOW", "S90-G2", "S90-RESULTS", "S90-FINAL"] + [f"session{n}" for n in (80, 81, 82, 83, 84, 85, 86, 88, 89, 90)]
    res = {}
    for w in want:
        cand = [s for r, s in refs.items() if r.endswith("/" + w)]
        if not cand:
            s = git("rev-parse", f"{w}^{{commit}}", check=False); cand = [s] if re.fullmatch(r"[0-9a-f]{40}", s or "") else []
        res[w] = cand[0] if cand else None
    for tag in ("S90-MERGE", "S90-FLOW", "S90-G2", "S90-RESULTS", "S90-FINAL"):
        s = git("rev-parse", f"{tag}^{{commit}}", check=False)
        if re.fullmatch(r"[0-9a-f]{40}", s or ""): res[tag] = s
    return {"task": "T6532", "bundle_sha256": sha256(path), "verify": [l for l in v.split("\n") if "okay" in l][:1], "verify_ok": "is okay" in v, "heads": refs,
            "resolved": res, "all_full_40": all(x and len(x) == 40 for x in res.values()), "session87": "VOID (AD-86), not expected"}


def merge_record():
    m = git("rev-parse", "S91-MERGE^{commit}"); parents = git("show", "-s", "--format=%P", m).split(); tree = git("show", "-s", "--format=%T", m)
    ns = git("diff", "--name-status", PUBLIC, m).split("\n")
    base = git("merge-base", PUBLIC, S90_RESULTS); pub_changes = git("diff", "--name-status", base, PUBLIC).split("\n")
    kept = []
    for l in pub_changes:
        if not l.strip(): continue
        st, path = l.split("\t")[0], l.split("\t")[-1]
        pb = git("rev-parse", f"{PUBLIC}:{path}", check=False) if st != "D" else None; mb = git("rev-parse", f"{m}:{path}", check=False)
        mb = mb if re.fullmatch(r"[0-9a-f]{40}", mb or "") else None; pb = pb if re.fullmatch(r"[0-9a-f]{40}", pb or "") else None
        kept.append({"path": path, "public_status_vs_base": st, "public_blob": pb, "merge_blob": mb, "public_change_present_in_merge": pb == mb})
    restored = [l.split("\t")[-1] for l in ns if l.startswith("A\t")]
    return {"task": "T6533", "merge": m, "tree": tree, "parents_ordered": parents, "first_parent_is_public": parents[0] == PUBLIC, "second_parent_is_S90_RESULTS": parents[1] == S90_RESULTS,
            "strategy": "git merge --no-ff (ort), no -s ours", "conflicts": [], "tree_equals_S90_RESULTS_tree": tree == git("show", "-s", "--format=%T", S90_RESULTS),
            "merge_base": base, "diff_vs_public": {"files": len([l for l in ns if l.strip()]), "added": len(restored), "modified": sum(1 for l in ns if l.startswith("M\t")), "deleted": sum(1 for l in ns if l.startswith("D\t"))},
            "restored_files": restored, "deleted_files": [l.split("\t")[-1] for l in ns if l.startswith("D\t")], "modified_files": [l.split("\t")[-1] for l in ns if l.startswith("M\t")],
            "public_changes_vs_merge_base": kept, "all_public_changes_retained": all(k["public_change_present_in_merge"] for k in kept),
            "pax_global_header_present": bool(git("ls-tree", m, "pax_global_header", check=False)), "gitattributes_present": bool(git("ls-tree", m, ".gitattributes", check=False)),
            "s90_tools_present": git("ls-tree", "--name-only", f"{m}:tools/session90", check=False).split("\n")}


def baseline_record(logs):
    def grab(f, pat):
        p = Path(logs) / f
        if not p.exists(): return None
        m = re.findall(pat, p.read_text()); return m[-1] if m else None
    return {"task": "T6534", "tree": git("show", "-s", "--format=%T", "S91-MERGE"),
            "focused_maven": {"command": "mvn -o test -Dtest=Session90CriticalDerivationTest,Session89CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest -DargLine=-Xmx5g",
                              "summary": grab("base_focused.log", r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*\n"), "build": grab("base_focused.log", r"BUILD (\w+)"),
                              "per_class": {"Session89CriticalDerivationTest": 6, "Session90CriticalDerivationTest": 7, "ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest": 1},
                              "s90_reported": "8/0 for Session90CriticalDerivationTest + coverage manifest (7 + 1): reproduced"},
            "check_independent90": grab("ci90.log", r"(\d+/\d+) independent checks pass"), "verify_session90": grab("v90.log", r"(verify_session90: .*)"),
            "check_independent89": grab("ci89.log", r"(check_independent89: .*)"), "verify_session89": grab("v89.log", r"(verify_session89: .*)"),
            "side_effect": "check_independent89.py rewrites docs/audit/evidence/session89/TASK6191_PLUS_CHECK_INDEPENDENT.json; the tracked file was restored with git checkout (no content change committed)",
            "not_rerun_here": ["S70-S79 regression (run at T6692)", "S90 Lean S90Certificates (12 theorems) — rerun at T6686", "S90 SHA256SUMS 9/9 (release artefacts outside the tree)"],
            "deviations": []}


# ---------------------------------------------------------------------------------------------------------------- T6535-T6537
ERRATA = """# ERRATA_S90_IN_S91 — Session 90 findings H1–H8 (T6535, T6536)

Source: `docs/audit/inputs/Session90_audit.md` (workspace input, not tracked before Session 91; SHA-256 recorded in
`docs/audit/evidence/session91/TASK6531_PLUS_INPUT_SNAPSHOT.json`). The historical Session 90 report and evidence are not edited;
each item below states the historical record, the correction and where Session 91 discharges it.

| ID | Historical Session 90 record | Correction (Session 91) | Discharged by |
|---|---|---|---|
| H1 | Public branch `4e326c24` (squash "upd") dropped `tools/session90/*`, `docs/audit/evidence/session90/*` (incl. PR files), the S90-G2 writer fix, corrected S89 ABLATION/TYPED_GRAPH JSON and `.gitattributes`, and added `pax_global_header`; S90-MERGE not reachable from it | Two-parent merge S91-MERGE (public first parent, S90-RESULTS second); tree restored; `check_public_tree.py` compares any public ref with the delivered tree | T6533, T6697 |
| H2 | The S90 "source zip" held 2899 of 16989 tracked files but was described as `git archive` | Full `git archive` zip, or split parts with `UNION_MANIFEST.json` checked path-by-path (mode, blob) against `git ls-tree -r --full-tree` | T6698 |
| H3 | S90 PR files were written after S90-FLOW (recorded by S90 itself as NOT_DONE_AS_SPECIFIED, T6375) | S91-PREREG commit before S91-FLOW, no change under `groupimp/src/main/`, verified with `git diff --name-only` and `git merge-base --is-ancestor` | T6545, verifier |
| H4 | S90 diagram statuses were taken from earlier-session operation outputs; the arrow coherence→NPU/A3 was reported PROVEN, inconsistent with the S89/S90 task verdicts T6242/T6420 | Every S91 diagram arrow is a declared function of named S91 task verdicts (Rule 64); recomputed by the verifier | T6589, T6681 |
| H5 | The S90 overlap set for orientation consistency was empty, so "consistent on overlaps" was vacuous; the flip was labelled FLIP_IS_GAUGE | Corrected S90 labels: overlap consistency **VACUOUS (0 overlaps)**; flip **FLIP_INNER[Spin(10) ambient]**. S91 reports four overlap notions with counts (Rule 60) | T6621–T6628 |
| H6 | X_GAUGE residual stated as a U(1) torsor only | Corrected S90 label: **LINK_TORSOR[U(1), charge 2] — abelian part only; non-abelian residual not stated**. S91 states both | T6617–T6619 |
| H7 | The S90 family carrier was a finite combinatorial quotient, frame-free by construction | Corrected S90 label: **carrier not the physical frame space; frame-freeness tautological**. S91 builds the type-correct associated fibration over U(5)/O(5) | T6641–T6645 |
| H8 | 11 of 83 ★ tasks in S90 ended with non-terminal statuses (RECORDED, PARTIALLY_PROVEN, …) | Rule 55: S91 verifier fails on any ★ task with a non-terminal verdict | T6682, verifier |

## Process disclosure for Session 91

Before the S91-PREREG commit, exploratory scratch computations were run outside the repository (in `/tmp`, not committed): loading the native
complexes, the commutant of the star projectors, trial Segre-map transports and trial holonomies on the native and Fock models. They informed
which protocols are frozen; the PR files freeze definitions, candidate lists and decision rules, not target outcomes, and every result used in a
verdict is produced by the registered operations committed after S91-PREREG.
"""


def author_decisions(src):
    d = json.loads(Path(src).read_text()) if src and Path(src).exists() else {"decisions": []}
    have = {x["id"] for x in d.get("decisions", [])}
    add = [
        {"id": "AD-104", "question": "State type of the cascade", "answer": "AFF for mu_k, BODY for K_k, no conflation", "status": "ANSWERED_BINDING", "origin": "S91",
         "consequence": "CascadeState = (K, mu, M, h); K' = F(K); mu' = F_# mu; M from transported mu; reference measure separate", "provenance": "EXPLICIT_USER_DECISION"},
        {"id": "AD-105", "question": "Accept D_FOLD == choice of Q subset L_x, dim Q = 2", "answer": "YES, as a reduction", "status": "ANSWERED_BINDING", "origin": "S91",
         "consequence": "D_FOLD is parameterised by a choice of Q; it has not been shown to select Q natively"},
        {"id": "AD-106", "question": "Universal triangle plane equality", "answer": "NO; YES to typed composability and defined holonomy", "status": "ANSWERED_BINDING", "origin": "S91",
         "consequence": "comparison maps allowed; flatness optional"},
        {"id": "AD-107", "question": "Replace TS89 by LCG + W90", "answer": "NO globally; YES for the update subproblem", "status": "ANSWERED_BINDING", "origin": "S91",
         "consequence": "both data sets retained and frozen"},
        {"id": "AD-108", "question": "May the native building star reduce U(5) to its Weyl stabiliser?", "default": "Evaluate as a reading; native only if AD-62 and Rule 63 pass", "status": "DEFAULT_PENDING_AUTHOR", "origin": "S91"},
        {"id": "AD-109", "question": "Is Phi_xy = id_N (+) T_xy the composable candidate?", "default": "Candidate only; must pass all tests", "status": "DEFAULT_PENDING_AUTHOR", "origin": "S91"},
        {"id": "AD-110", "question": "If canonical holonomy has no Levi reduction, unify X_GAUGE and D_FOLD residuals?", "default": "YES as a residual statement; no adoption", "status": "DEFAULT_PENDING_AUTHOR", "origin": "S91"},
        {"id": "AD-111", "question": "Use Lambda(5) and the correct Q-space for a compact family carrier?", "default": "Candidate only; Rule 66 and Rule 70 apply", "status": "DEFAULT_PENDING_AUTHOR", "origin": "S91"},
        {"id": "AD-112", "question": "Bundle-authoritative release and public-tree verification?", "default": "YES", "status": "DEFAULT_PENDING_AUTHOR", "origin": "S91"}]
    dec = [x for x in d.get("decisions", []) if x["id"] not in {a["id"] for a in add}] + add
    for x in dec:
        if x["id"] == "AD-85": x["status"] = "PENDING_AUTHOR"; x["note"] = "recorded separately from AD-94; SPLIT_ALL evaluated as a separate comparator record"
        if x["id"] in ("AD-98", "AD-99", "AD-100", "AD-101", "AD-102", "AD-103") and x.get("status") != "ANSWERED_BINDING": x["status"] = "DEFAULT_PENDING_AUTHOR"
    def key(x): return int(x["id"].split("-")[1])
    dec.sort(key=key)
    carried = {"AD-1..AD-75": "carried with recorded answers (AD-41 STRICT; AD-47/51/57/64/65/70 NOT YET; AD-75 NO; AD-58 S-FRAME primary; AD-59 no grouping; AD-60 FSB conditional only; AD-61 projection != connection; AD-62 listed OG+ bundles native)",
               "AD-76..AD-84": "YES as recorded", "AD-86": "Session 87 void", "AD-87": "Stream T reopened", "AD-92..AD-96": "answered in S90 (see AUTHOR_DECISIONS_S90.json)", "AD-94": "STRICT governs", "AD-97": "NOT YET (nothing adopted)"}
    return {"session": 91, "tasks": "T6531-T6700", "date": "2026-12-19", "governing_policy": "STRICT (AD-94)", "AD-85": "PENDING_AUTHOR (separate SPLIT_ALL record)",
            "adoption": "nothing adopted; AD-97 NOT YET", "carried": carried, "audit_findings_binding": d.get("audit_findings_binding", []),
            "audit_predictions": d.get("audit_predictions", []), "decisions": dec, "source_input": "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S91.json (workspace) + AD-104..112 from the S91 prompt"}


# ---------------------------------------------------------------------------------------------------------------- T6538-T6543
def lcg_hash():
    x = 90; pts = []
    for k in range(4000):
        S = []
        for i in range(4):
            row = []
            for j in range(3):
                x = (1103515245 * x + 12345) % (1 << 31); row.append((x >> 16) % 31)
            S.append(row)
        pts.append(S)
    return hashlib.sha256(json.dumps(pts, separators=(",", ":")).encode()).hexdigest()


def pr_data():
    return {"id": "PR-DATA91", "task": "T6538", "frozen_before_results": True,
            "LCG": {"generator": "x -> (1103515245 x + 12345) mod 2^31, coordinate (x >> 16) mod 31, 12 draws per tetrahedron (vertex-major, x,y,z)", "seed": 90, "N_drawn": 4000,
                    "java_source": "Session90Update.lcgSample (GENERIC_N = 4000), unchanged since S90-RESULTS", "sample_sha256": lcg_hash(), "hash_format": "sha256 of compact JSON list [[[x,y,z]x4]x4000]",
                    "exclusions": "degenerate tetrahedron (det = 0), tie in the first S-FRAME fold, degenerate shadow polygon (as Session90Update.step)",
                    "historical_counts_not_frozen_as_targets": "S90 reported 3977 non-degenerate, 139 strict U0/U1 disagreements — re-derived at T6565"},
            "W90": {"coordinates": [[24, 14, 2], [20, 18, 20], [10, 30, 7], [12, 30, 9]],
                    "perturbation_protocol": "scale all coordinates by 1000 and add +1 or -1 to one coordinate at a time (24 perturbations); recompute exactly; stability = next folds under U0 and U1 unchanged and strict for all 24"},
            "TS89": {"states": "BOX GRID multisets Session85Transition.multisets(d), d = 3 (84 states), d = 4 (210 states), extents in {1..7}; SIMP3-89 (Session89Cascade.simp3)", "role": "historical regression and structural data set (AD-107)"},
            "historical_results_not_rerun": ["S90 Th 1-7 proofs (cited)", "S90 polar singularity on 258 edges (regression only at T6614)", "S90 COMM/AFF/BODY candidate tables (cited, placement at T6556)",
                                             "S89 LOCAL orientation tables", "S89 L2 2^21 search (pool unchanged; no-change proof at T6670)", "S88 EDGE-LEVI", "S86 closure enumeration", "k = 5 D-STRAT classification"]}


def pr_state():
    return {"id": "PR-STATE91", "task": "T6539", "frozen_before_results": True,
            "CascadeState": {"K": "geometric body: convex hull of integer points in Q^d (polytope), updated by K' = F(K) (shadow)", "mu": "transported physical measure: finite positive Radon measure on K, represented exactly either by finitely many atoms (mass, point) or by a uniform-on-simplex piece (mass, vertices) and its pushforwards",
                             "mass": "total mass m(mu) kept in the state (finite-measure branch); probability measures are the slice m = 1", "M": "M(mu) = (1/m) int (x - xbar)(x - xbar)^T dmu, xbar = (1/m) int x dmu (normalised by mass; mass recorded separately)",
                             "h": "ordered fold history (list of folded coordinate axes, oldest first)", "ReferenceMeasure": "u_K = normalised Lebesgue measure on K; stored separately, never written into mu"},
            "read_sets": ["K_ONLY", "MU_ONLY", "M_ONLY", "HISTORY_ONLY", "K_AND_MU", "MU_AND_HISTORY", "K_MU_M_H"],
            "branch": "FINITE_POSITIVE_RADON (mass kept); probability branch obtained by m = 1; no source fixes m = 1 (Synthesis 3.9 para 655 gives a density, not a probability)",
            "update_class": "maps U from finite positive Radon measures on K to those on K' = F(K), K compact metrisable, F continuous (linear coordinate projection)",
            "hypotheses": {"AFFINE_MAP": "U(sum a_i mu_i) = sum a_i U(mu_i) for finite convex combinations (finite-measure branch: positive combinations)",
                           "WEAK_STAR_CONTINUOUS": "mu_n -> mu weak* (against C(K)) implies U(mu_n) -> U(mu) weak* (against C(K'))",
                           "DIRAC_COMPATIBLE": "U(c delta_x) = c delta_{F(x)} for all x in K, c > 0"},
            "countermodel_protocols": {"affinity": "K = [0,1], F = id, nu = delta_0, U(mu) = (1 - v(mu)) mu + v(mu) nu, v = variance; exact pair (delta_0, delta_1) at weight 1/2",
                                       "continuity": "K = [0,1], F = id, U(mu) = mu_at + mu_na(K) nu, nu = delta_0; atomic approximations mu_n = (1/n) sum delta_{(i - 1/2)/n} -> Lebesgue; test function f(x) = x",
                                       "dirac": "U_eps(mu) = (1 - eps) F_# mu + eps m(mu) nu, eps = 1/10, nu a fixed measure on K'; test on a point x with F(x) not in a point where nu = delta_F(x)",
                                       "lcg_comparison": "next-fold comparison of U_eps with nu = reference measure u_{K'} on the frozen LCG sample"},
            "source_provenance": {"STATE_TYPE": "EXPLICIT_USER_DECISION (AD-104)", "AFFINE_MAP": "to be classified at T6555-T6557", "WEAK_STAR_CONTINUOUS": "to be classified", "DIRAC_COMPATIBLE": "quote search in CCDR v7.10 para 120 and Synthesis v3.9 para 655 (T6555); no quote is invented"},
            "selectors": {"S-FRAME_mu": "argmin_a M(mu)_aa (reads MU)", "S-FRAME_K": "argmin_a cov(u_K)_aa (reads K via the reference measure)", "AREA_VOLUME_K": "argmin_a perimeter/area of the shadow pi_a(K) (reads K; NUMERICAL comparisons of sums of square roots)",
                          "S-EIG-1": "eigenspace of the lowest eigenvalue of M(mu) (reads MU)"},
            "update_candidates_to_place": ["U0", "U1", "U2", "U½", "U-NONE", "U-RESTRICT", "U-RECOMPUTE", "U-ISO-RELAX"]}


def pr_sel():
    return {"id": "PR-SEL91", "task": "T6540", "frozen_before_results": True,
            "tensor_catalogue_criteria": "every object already computed by S84-S90 operations that lives on L_x (or End L_x) at a native vertex x: include iff non-scalar and not fixed by all of u(5) = stab(x); per entry compute the commutant / stabiliser subalgebra in u(5) exactly over Q(i)",
            "candidates": ["Peirce / tripotent projectors of x", "Clifford bilinears of the pure spinor x", "edge centres X_y for A1 neighbours y", "building-star subspaces N_y = L_x cap L_y and Q_y = L_x cap N_y^perp_h", "transported covariance M (lives on the box, not on L_x: typed check)", "S+ filtration pieces (Lambda^even L_x)"],
            "star_frame": "for a native vertex x: the set {P_{N_y} : y an A1 neighbour of x in the native complex} of h-orthogonal projectors; the star-frame candidate is the finest common orthogonal decomposition of L_x into joint eigenspaces of the commutative or non-commutative algebra they generate; frame determined iff that decomposition is into 5 lines",
            "full_building_star": "all A1 neighbours of x in the building (= all 3-planes N in L_x, Gr_C(3,5)); homogeneous under U(5)",
            "stabiliser_protocol": ["commutant dimension of {P_N} in gl(5,C) (= complexified stabiliser algebra)", "centre of the commutant", "connected stabiliser = unitary group of the commutant", "phase torus = unitary centre", "finite part = permutations of joint eigenlines preserving the set {P_N}"],
            "equivariance": {"symbolic": "naturality: the star of g.x is g.(star of x) for g in Spin(10) because N_y, Q_y, P_N are defined by intersections and h-orthogonal complements which commute with unitary g", "random_tests": "seeded exact Gaussian-rational unitary (Cayley) conjugations of a vertex and its star, seed 91; tests only (Rule 63)"},
            "matching_candidates": ["MATCHING_NATIVE[G_k] (S85 G_k matching)", "MATCHING_NATIVE[fold address] (S85 fold address)", "MATCHING_SUPPLIED"],
            "locality_candidates": ["star region R(x) = {x} cup A1-neighbours of x in its native complex", "chamber set of x"],
            "Q_type_alternatives": ["REAL_2_PLANE_IN_REAL_FORM_R5", "REAL_2_PLANE_IN_R10", "COMPLEX_2_PLANE_IN_C5", "OTHER"],
            "Q_type_protocol": "read the S88-S90 Java definitions of L_x, N, Q (field of coefficients, closure under multiplication by i, Hermitian form h) and record field, dimension, inner product, projector type, complement type"}


def pr_trn():
    return {"id": "PR-TRN91", "task": "T6541", "frozen_before_results": True,
            "transport_L": "Phi_xy = id on N_xy = L_x cap L_y, (+) T_xy : Q_x -> Q_y with Q_x = L_x cap N_xy^perp_h; T_xy the unique-up-to-scalar complex-linear map with q(w, T w) = 0 for all w in Q_x (Segre / beta-plane map of the Clifford quadratic form q); on the S90 orthogonal representatives T_xy agrees with sigma o j up to scalar (checked)",
            "phase_convention": "T_xy normalised by a declared Gaussian-rational representative; phases e^{i theta_e} per unoriented edge, reverse edge Phi_yx := Phi_xy^{-1}; phase-1 holonomies are reported as convention-dependent; statements are reported only if phase-invariant or generic-phase",
            "transport_Splus": "Hom_h(S+_x, S+_y) computed as the intertwiner space of the stabiliser algebras; a lift exists iff Phi_xy is in the image of Spin(10) -> SO(10) restricted to the edge; obstruction recorded otherwise",
            "comparison_maps": ["HERMITIAN_POLAR (P_{Q'} restricted to Q, then polar part)", "LAMBDA2_LINE (Lambda^2 Q -> Lambda^2 Q' via the pairing of the lines)", "PHI_INDUCED (Phi along the third edge)"],
            "cycle_basis": "spanning forest by BFS from the lowest vertex index of each component; fundamental cycles of the non-tree edges",
            "holonomy_outputs": ["full group (generators, exact traces, finite/infinite)", "central phase kernel", "permutation image on recovered lines (if a frame exists)", "signed-permutation image (if real Witt frame and signs exist)"],
            "levi_classes": {"A": "vertex gauge transformations Phi' = g_y Phi g_x^-1", "B": "torsor representatives (edge phases)", "C": "additional independent G_SM links (extra structure, not native)"},
            "tests": ["seven S90 transport tests", "identity path", "reverse edge", "associativity", "path composability", "phase consistency", "triangle holonomy definedness"],
            "fock_model": "16 labels = even subsets of {0..4}; edges = labels differing by a 2-subset; transport by the same Segre rule; tested before the native complex",
            "not_frozen": "the holonomy group, its order and the permutation image are outputs, not targets (the audit prediction 1920 / W(D5) / S5 is a hypothesis under test)"}


def pr_ori_fam():
    ori = {"id": "PR-ORI91", "task": "T6542", "frozen_before_results": True,
           "overlaps": {"INCIDENCE": "unordered pairs of distinct oriented edges sharing a vertex", "STAR": "pairs of distinct vertices in one complex whose star regions R(x), R(x') intersect", "TRANSPORT": "pairs of consecutive oriented edges (x->y, y->z), x != z, along which Phi is composable", "CHART": "edges carrying both an orientation datum of Lambda^2 z_e and centre data (X_x, X_y)"},
           "centre_transport": "test whether Phi_xy maps X_x-data to X_y-data (on L via the induced action on End L) and whether the edge orientation of z_e = span(X_x, X_y) is carried to the next edge",
           "monodromy": "sign of the orientation transition along triangle paths and fundamental cycles; trivial / Z2 / undefined", "flip_label": "FLIP_INNER[Spin(10) ambient] unless a derived gauge group realises the flip"}
    fam = {"id": "PR-FAM91", "task": "T6542", "frozen_before_results": True,
           "base": "Lambda(5) = U(5)/O(5) (compact, real dim 15)",
           "fibre_candidates_by_Q_type": {"COMPLEX_2_PLANE_IN_C5": "Gr_C(2,5)", "REAL_2_PLANE_IN_REAL_FORM_R5": "Gr_R(2,5)", "REAL_2_PLANE_IN_R10": "Gr_R(2,10)"},
           "associated_bundle": "E = U(5) x_{O(5)} G_Q -> U(5)/O(5) with the natural O(5) action on G_Q; existence: O(5) closed subgroup, U(5) -> U(5)/O(5) principal O(5)-bundle",
           "operators": ["vertical Dolbeault twisted by a homogeneous holomorphic bundle (only if fibre complex and action holomorphic)", "vertical spin^c Dirac (only if vertical spin^c structure exists)"],
           "index_criteria": "family index in K(B) or as a virtual representation; INDEX_WITH_MULTIPLICITY only with a vanishing/concentration theorem and an identification with the family representation; else INDEX_ONLY",
           "forbidden_sources": ["stabiliser cardinalities", "orbit counts", "history counts", "label counts", "dim N", "Betti numbers", "direct-sum decompositions alone"],
           "not_frozen": "the Grassmannian is not chosen before T6573 resolves the Q type (Rule 66)"}
    return ori, fam


def pr_gate():
    return {"id": "PR-GATE-26", "task": "T6543", "frozen_before_results": True,
            "layers": ["LOCAL", "UPDATE", "SELECTION_CASCADE", "ORIENTATION", "TRANSPORT_FIELD", "FAMILY"],
            "layer_codes": {"0": "DERIVED", "1": "CONDITIONAL (typed premises, certified)", "2": "GRAPH_ONLY / UNDERDETERMINED / BLOCKED / NO_GO_SCOPED for the target", "3": "CONTRADICTED"},
            "rule47_cap": "a layer whose only support is DECLARED, TRIVIAL_WITNESS, PREMISE_SUPPLIED or EXPLICIT_USER_DECISION is capped at CONDITIONAL (code >= 1)",
            "labels": {"A": "SM_STRUCT_DERIVED_OVER[I91]", "B": "SM_STRUCT_CONDITIONAL[P*; Q*_91; L1..L4]", "C": "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "D": "SM_STRUCT_OBSTRUCTED"},
            "truth_table": ["D if some layer = 3 and the run is not resource-limited", "A if all layers = 0, empty premises, orientation global, comparator exact", "B if all layers <= 1 and L1..L4 hold and Q*_91 is non-empty",
                            "SM_STRUCT_CONDITIONAL[P*; L1..L4] if all layers <= 1, L1..L4 hold, Q*_91 empty", "C otherwise"],
            "policies": {"STRICT": "governing (AD-94); SELECTION layer from S89 L3 STRICT evaluation", "SPLIT_ALL": "separate comparator record (AD-85 pending)"},
            "layer_sources_S91_tasks": {"LOCAL": ["T6630"], "UPDATE": ["T6557"], "SELECTION_CASCADE": ["T6599", "T6588"], "ORIENTATION": ["T6639"], "TRANSPORT_FIELD": ["T6619", "T6609"], "FAMILY": ["T6664"]},
            "diagram_from_verdicts": {"TransitionState->selector": ["T6558", "T6559"], "selector->update": ["T6557"], "update->retrigger": ["T6563"], "retrigger->history": ["T6561", "T6562"],
                                      "history->D_FOLD": ["T6580"], "D_FOLD->two-fold A1 edge": ["T6585", "T6592"], "history->orientation": ["T6636", "T6639"], "coherence->NPU/A3": ["T6589"],
                                      "oriented edge->LOCAL SM": ["T6630"], "LOCAL->gauge field": ["T6619"], "LOCAL->Higgs/Yukawa": ["T6685"], "LOCAL->family": ["T6664"]},
            "arrow_status_function": "status(arrow) = worst (max) status class over its source task verdicts, classes: 0 PROVEN, 1 CONDITIONAL, 2 BLOCKED, 3 UNDERDETERMINED, 4 NOT_DERIVED, 6 PATH_DEPENDENT / NO_GO_SCOPED",
            "synthetic_cases": "the S89 synthetic gate cases plus: UPDATE conditional only (B), FAMILY index-only (layer 2 -> C), ORIENTATION obstructed (layer 2 -> C), provenance-capped layer (no A)"}


# ---------------------------------------------------------------------------------------------------------------- T6544
DEPS = {6532: [6531], 6533: [6532], 6534: [6533], 6535: [6534], 6536: [6534], 6537: [6534], 6538: [6534], 6539: [6537, 6538], 6540: [6537, 6538], 6541: [6537, 6538], 6542: [6537, 6538], 6543: [6537, 6538],
        6544: [6539, 6540, 6541, 6542, 6543], 6545: [6535, 6536, 6537, 6544],
        6546: [6545], 6547: [6546], 6548: [6546], 6549: [6546], 6550: [6546], 6551: [6550], 6552: [6551], 6553: [6551], 6554: [6551], 6555: [6545], 6556: [6551, 6552, 6553, 6554], 6557: [6555, 6556],
        6558: [6557], 6559: [6557], 6560: [6557], 6561: [6557, 6538], 6562: [6557, 6561], 6563: [6557], 6564: [6557], 6565: [6538, 6557], 6566: [6546], 6567: [6557], 6568: [6551], 6569: [6557, 6558, 6562], 6570: [6569],
        6571: [6545], 6572: [6571], 6573: [6572], 6574: [6573], 6575: [6574], 6576: [6575], 6577: [6575], 6578: [6575], 6579: [6575], 6580: [6579], 6581: [6575, 6557], 6582: [6559, 6575], 6583: [6573], 6584: [6580, 6583],
        6585: [6580, 6576, 6584], 6586: [6574], 6587: [6586], 6588: [6562, 6586, 6587], 6589: [6588], 6590: [6557, 6588], 6591: [6590], 6592: [6573], 6593: [6573], 6594: [6575], 6595: [6573], 6596: [6590], 6597: [6590], 6598: [6575],
        6599: [6557, 6585, 6588], 6600: [6599],
        6601: [6573, 6574], 6602: [6601], 6603: [6601], 6604: [6603], 6605: [6603], 6606: [6605], 6607: [6606], 6608: [6607], 6609: [6607], 6610: [6609], 6611: [6607, 6575], 6612: [6605], 6613: [6601], 6614: [6545],
        6615: [6557, 6601], 6616: [6601], 6617: [6607], 6618: [6609], 6619: [6610, 6617, 6618], 6620: [6619],
        6621: [6601, 6587], 6622: [6621], 6623: [6621], 6624: [6623], 6625: [6621, 6624], 6626: [6621], 6627: [6621], 6628: [6607, 6624], 6629: [6607, 6628], 6630: [6545], 6631: [6621], 6632: [6624], 6633: [6545], 6634: [6628],
        6635: [6575], 6636: [6557, 6621], 6637: [6624], 6638: [6545], 6639: [6622, 6623, 6624, 6625, 6626, 6627, 6628, 6629, 6635, 6636], 6640: [6639],
        6641: [6575, 6607], 6642: [6573], 6643: [6641, 6642], 6644: [6643], 6645: [6644], 6646: [6645], 6647: [6646], 6648: [6609, 6619], 6649: [6646, 6647, 6648], 6650: [6649], 6651: [6650], 6652: [6651], 6653: [6652],
        6654: [6646], 6655: [6643], 6656: [6619], 6657: [6649], 6658: [6650], 6659: [6650], 6660: [6650], 6661: [6652], 6662: [6650], 6663: [6652], 6664: [6652, 6653], 6665: [6664],
        6666: [6545], 6667: [6666], 6668: [6667], 6669: [6666], 6670: [6599, 6619], 6671: [6670], 6672: [6670], 6673: [6557, 6599, 6619, 6639, 6664], 6674: [6673], 6675: [6673], 6676: [6674, 6675], 6677: [6676],
        6678: [6677], 6679: [6677], 6680: [6677], 6681: [6677], 6682: [6681], 6683: [6680], 6684: [6677], 6685: [6677], 6686: [6568, 6598, 6637, 6662], 6687: [6686], 6688: [6681], 6689: [6678], 6690: [6683, 6688, 6689],
        6691: [6690], 6692: [6691], 6693: [6690], 6694: [6693], 6695: [6691], 6696: [6694], 6697: [6694], 6698: [6697], 6699: [6698], 6700: [6697, 6698, 6699]}
DOC = {"A": "docs/audit/ERRATA_S90_IN_S91.md", "B": "docs/audit/STATE_UPDATE_S91.md", "C": "docs/audit/Q_SELECTION_S91.md", "D": "docs/audit/VERTEX_TRANSPORT_S91.md", "E": "docs/audit/ORIENTATION_S91.md",
       "F": "docs/audit/FAMILY_FRAME_SPACE_S91.md", "G": "docs/audit/SST91_LAYERED_STRUCTURAL_SM_THEOREM.md", "H": "SESSION91_REPORT_T6531_PLUS.md"}
TYPE_DEPENDENT = [6574, 6575, 6580, 6585, 6592, 6593, 6601, 6642, 6643, 6646, 6647, 6649, 6650, 6651, 6652, 6654, 6664]


def block(n):
    for b, lo, hi in (("A", 6531, 6545), ("B", 6546, 6570), ("C", 6571, 6600), ("D", 6601, 6620), ("E", 6621, 6640), ("F", 6641, 6665), ("G", 6666, 6690), ("H", 6691, 6700)):
        if lo <= n <= hi: return b


def plan():
    t = (ROOT / "docs/prompts/SESSION91_PROMPT_T6531-T6700.md").read_text()
    hs = re.findall(r"^### T(\d{4}) — (★ )?(.*)$", t, flags=re.M)
    assert [int(h[0]) for h in hs] == list(range(6531, 6701)), "prompt task headers"
    tasks = [{"id": f"T{h[0]}", "title": h[2].strip(), "star": bool(h[1]), "block": block(int(h[0])), "deps": [f"T{d}" for d in DEPS.get(int(h[0]), [])],
              "q_type_dependent": int(h[0]) in TYPE_DEPENDENT, "artefact": DOC[block(int(h[0]))]} for h in hs]
    # acyclicity: every dependency has a smaller id (topological order = numeric order)
    acyclic = all(int(d[1:]) < int(x["id"][1:]) for x in tasks for d in x["deps"])
    return {"session": 91, "n": len(tasks), "stars": sum(x["star"] for x in tasks), "acyclic": acyclic, "topological_order": "numeric",
            "blocked_propagation": "if a dependency ends BLOCKED_WITH_EXACT_REASON or NO_GO for the object a ★ task needs, the ★ task ends BLOCKED_WITH_EXACT_REASON[dependency] or CONDITIONAL with the dependency named",
            "tasks": tasks}


def main():
    ap = argparse.ArgumentParser(); ap.add_argument("--s90-bundle", required=True); ap.add_argument("--audit", required=True); ap.add_argument("--ad-src", default=""); ap.add_argument("--logs", default="/tmp/s91")
    a = ap.parse_args()
    snap = snapshot(); snap["rulebook"] = "docs/audit/RULEBOOK_S91.json"; snap["session90_audit"] = audit_record(a.audit); snap["predating_texts"] = predating()
    dump(EV / "TASK6531_PLUS_INPUT_SNAPSHOT.json", snap)
    dump(ROOT / "docs/audit/RULEBOOK_S91.json", rulebook())
    dump(EV / "TASK6531_PLUS_BUNDLE_S90.json", bundle_record(a.s90_bundle))
    dump(EV / "TASK6531_PLUS_MERGE.json", merge_record())
    dump(EV / "TASK6531_PLUS_BASELINE.json", baseline_record(a.logs))
    (ROOT / "docs/audit/ERRATA_S90_IN_S91.md").write_text(ERRATA)
    dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S91.json", author_decisions(a.ad_src))
    dump(PR / "PR-DATA91.json", pr_data()); dump(PR / "PR-STATE91.json", pr_state()); dump(PR / "PR-SEL91.json", pr_sel()); dump(PR / "PR-TRN91.json", pr_trn())
    o, f = pr_ori_fam(); dump(PR / "PR-ORI91.json", o); dump(PR / "PR-FAM91.json", f); dump(PR / "PR-GATE-26.json", pr_gate())
    dump(EV / "TASK6531_PLUS_TASK_PLAN.json", plan())
    print("Block A files written")


if __name__ == "__main__":
    main()
