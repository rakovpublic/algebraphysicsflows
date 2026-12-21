#!/usr/bin/env python3
"""Session 100 preregistration (Block A, T8061-T8075). One-shot administrative writer, run once before the first S100 production (FLOW) commit.

Writes docs/audit/evidence/session100/preregistration/*_S100.json, docs/audit/AUTHOR_DECISIONS_S100.json, docs/audit/RULEBOOK_S100.json and docs/audit/CORRECTIONS_S100.md.
Every value is either read from the repository / bundle / source bytes at run time or is an observed value of the preflight commands listed in DISCLOSURE_S100.json.
The SF1 and CD1 witnesses are computed here with exact rational arithmetic (fractions) before any production code exists (T8072).

Usage (repository root): python3 tools/session100/preregister100.py --bundle /path/session99.bundle --live-ref live/ccdr-derivation-audit --audit-ledger /path/AUTHOR_DECISIONS_S100.json
"""
import argparse, hashlib, json, re, subprocess, sys
from fractions import Fraction as F
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session100/preregistration"
PROMPT = "docs/prompts/SESSION100_PROMPT_T8061-T8230_UPDATED.md"
PROMPT_ORIG = "docs/prompts/SESSION100_PROMPT_T8061-T8230.md"
DATE = "2026-12-21"


def sh(*a, cwd=ROOT):
    return subprocess.run(a, cwd=cwd, check=True, capture_output=True, text=True).stdout.strip()


def sha(p):
    return hashlib.sha256(Path(p).read_bytes()).hexdigest()


def dump(name, obj):
    OUT.mkdir(parents=True, exist_ok=True)
    (OUT / name).write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")


def fr(x):
    return str(x.numerator) if x.denominator == 1 else f"{x.numerator}/{x.denominator}"


# ------------------------------------------------------------------------------------------------ T8061 / T8062 / T8064
def snapshot(live_ref):
    head = sh("git", "rev-parse", live_ref)
    return {"task": "T8061", "remote": "https://github.com/rakovpublic/algebraphysicsflows", "branch": "ccdr-derivation-audit", "ref": live_ref,
            "live_head": head, "live_tree": sh("git", "rev-parse", head + "^{tree}"), "live_parents": sh("git", "log", "-1", "--format=%P", head).split(),
            "live_commit_time": sh("git", "log", "-1", "--format=%cI", head), "live_author_time": sh("git", "log", "-1", "--format=%aI", head),
            "live_subject": sh("git", "log", "-1", "--format=%s", head), "groupimp_tree_live": sh("git", "rev-parse", head + ":groupimp"),
            "groupimp_tree_S99_FINAL": sh("git", "rev-parse", "S99-FINAL:groupimp"),
            "expected": {"head": "fa02f96d", "parent": "bc3a78d", "root_tree": "0e702278", "groupimp_tree": "0ac95497"},
            "expected_matches": {"head": head.startswith("fa02f96d"), "parent": sh("git", "log", "-1", "--format=%P", head).startswith("bc3a78d"),
                                 "root_tree": sh("git", "rev-parse", head + "^{tree}").startswith("0e702278"), "groupimp_tree": sh("git", "rev-parse", head + ":groupimp").startswith("0ac95497")},
            "default_branch_relation": "live/HEAD -> live/ccdr-derivation-audit (the inspected branch is the remote default)",
            "dirty_state": "a fresh clone has no working-tree changes; the live tree itself differs from S99-FINAL (see MERGE_S100.json)"}


def diff_vs_final(live_ref):
    rows = sh("git", "diff", "--name-status", "S99-FINAL", live_ref).splitlines()
    out = {"A": [], "D": [], "M": []}
    for r in rows:
        k, p = r.split("\t", 1)
        out[k[0]].append(p)
    modes = [l.split("\t", 1)[1] for l in sh("git", "diff", "--raw", "S99-FINAL", live_ref).splitlines() if l.split()[0][1:] != l.split()[1] and l.split()[4] == "M"]
    content = [p for p in out["M"] if sh("git", "rev-parse", "S99-FINAL:" + p) != sh("git", "rev-parse", live_ref + ":" + p)]
    big = [p for p in out["A"] if int(sh("git", "cat-file", "-s", live_ref + ":" + p)) >= 20 * 1024 * 1024]
    return out, modes, content, big


def bundle_record(bundle, manifest):
    refs = [l.split() for l in sh("git", "bundle", "list-heads", bundle).splitlines()]
    ok = subprocess.run(["git", "bundle", "verify", bundle], cwd=ROOT, capture_output=True, text=True)
    names = [r[1] for r in refs]
    need = [f"refs/heads/session{s}" for s in list(range(80, 87)) + list(range(88, 100))] + ["refs/heads/session97-wip"]
    chain = {}
    for t in ["S99-MERGE", "S99-PREREG", "S99-FLOW", "S99-FLOW-FIX", "S99-RESULTS", "S99-VERIFY", "S99-FINAL"]:
        try:
            c = sh("git", "rev-parse", t + "^{commit}")
            chain[t] = {"commit": c, "tree": sh("git", "rev-parse", c + "^{tree}"), "parents": sh("git", "log", "-1", "--format=%P", c).split(),
                        "ancestor_of_FINAL": subprocess.run(["git", "merge-base", "--is-ancestor", c, "S99-FINAL"], cwd=ROOT).returncode == 0}
        except subprocess.CalledProcessError:
            chain[t] = "ABSENT"
    rel = [p for p in sh("git", "ls-tree", "-r", "--name-only", "S99-FINAL").splitlines() if re.search(r"RELEASE.*S99", p)]
    return {"task": "T8062", "file": "session99.bundle", "sha256": sha(bundle), "expected_sha256_prefix_suffix": "119da6fb...5255121",
            "prompt_prefix_matches": sha(bundle).startswith("119da6fb"), "prompt_suffix_as_written_matches": sha(bundle).endswith("5255121"),
            "prompt_abbreviation_note": "the prompt abbreviates the hash as 119da6fb...5255121; the actual full hash ends ...52255121 (prefix matches; the abbreviated suffix drops a digit). The full hash is authenticated against the S99 release manifest below.",
            "release_manifest_file": "workspace delivery co-scientist-outputs/Session 99 Maven and Java toolchain check/" + Path(manifest).name, "release_manifest_sha256": sha(manifest), "release_manifest_bundle_sha256": json.loads(Path(manifest).read_text(encoding="utf-8"))["sha256"]["session99.bundle"] if "sha256" in json.loads(Path(manifest).read_text(encoding="utf-8")) else None,
            "git_bundle_verify": "OK" if ok.returncode == 0 else "FAILED", "complete_history": "The bundle records a complete history" in (ok.stdout + ok.stderr),
            "refs": len(refs), "branches": sum(1 for n in names if n.startswith("refs/heads/")), "tags": sum(1 for n in names if n.startswith("refs/tags/")),
            "required_branches_present": {n: n in names for n in need}, "chain": chain,
            "S99_FINAL_tree": sh("git", "rev-parse", "S99-FINAL^{tree}"), "S99_FINAL_groupimp_tree": sh("git", "rev-parse", "S99-FINAL:groupimp"),
            "release_manifest": {"paths_in_S99_FINAL": rel, "note": "RELEASE_S99.json is not tracked; the release manifest is the workspace delivery RELEASE_S99.json next to the bundle; the tracked plan is "
                                 "docs/audit/evidence/session99/RELEASE_PLAN_S99.json"}}


# ------------------------------------------------------------------------------------------------ T8070 quote pack
def quotes(ccdr_txt):
    lines = Path(ccdr_txt).read_text(encoding="utf-8").split("\n")
    old = json.loads((ROOT / "docs/audit/evidence/session99/preregistration/SOURCE_QUOTES_S99.json").read_text(encoding="utf-8"))
    rows = []
    for q in old["quotes"]:
        ln = lines[q["line"] - 1]
        h = hashlib.sha256(ln.encode("utf-8")).hexdigest()
        rows.append({"id": q["id"], "line": q["line"], "text": q["text"], "about": q.get("about"), "line_sha256_recomputed": h, "line_sha256_S99": q["line_sha256"],
                     "hash_reverified": h == q["line_sha256"], "text_in_line": q["text"] in ln})
    new = [("Q100-3.6", 139, "§3.6 round residual boundary (relaxation of the residual to a round (k−1)-sphere)"),
           ("Q100-3.7-scope", 227, "§3.7 scope: residual relaxes to the round (k−1)-sphere; folding rule open"),
           ("Q100-3.7.2b-1", 243, "§3.7.2 bridging proposition: header"), ("Q100-3.7.2b-2", 245, "§3.7.2 U_a"), ("Q100-3.7.2b-3", 247, "§3.7.2 omega_a / M_ab"),
           ("Q100-3.7.2b-4", 249, "§3.7.2 bridging proposition: statement"), ("Q100-3.7.2b-5", 251, "§3.7.2 l_a ≈ l_0(1 + c_g U_a/U_0)"),
           ("Q100-3.7.2b-6", 253, "§3.7.2 I_{k−1} = A_{k−2}(∂V')/V_{k−1}^{(k−2)/(k−1)}"), ("Q100-3.7.2b-7", 255, "§3.7.2 slab limit"),
           ("Q100-3.7.2b-8", 257, "§3.7.2 argmin U_a = argmin I_{k−1} (the bridge equality falsified by SF1)"), ("Q100-3.7.2b-9", 259, "§3.7.2 OP19 status of c_g"),
           ("Q100-3.7.3-0", 265, "§3.7.3 heading: chirality"), ("Q100-3.7.3-1", 267, "§3.7.3 fact"), ("Q100-3.7.3-2", 269, "§3.7.3 Step 1: 5D Dirac fermion non-chiral"),
           ("Q100-3.7.3-3", 271, "§3.7.3 Step 2: S1/Z2 orbifold, P: psi -> eps_5 gamma5 psi(-y), Weyl zero mode"), ("Q100-3.7.3-4", 273, "§3.7.3 Step 3: orientation"),
           ("Q100-3.7.3-5", 275, "§3.7.3 Step 3 continued"), ("Q100-3.7.3-6", 277, "§3.7.3 continued"), ("Q100-3.7.3-7", 279, "§3.7.3 Step 4: SU(2)_L from H"),
           ("Q100-OP19", 299, "OP19 open problem"), ("Q100-1.3", 63, "§1.3 thermodynamic time direction (re-quoted)")]
    nrows = []
    for i, n, about in new:
        ln = lines[n - 1]
        nrows.append({"id": i, "line": n, "text": ln[:400], "text_truncated": len(ln) > 400, "about": about, "line_sha256": hashlib.sha256(ln.encode("utf-8")).hexdigest(), "nonempty": bool(ln.strip())})
    kw = {}
    for k in ["fermion", "spinor", "Lorentz", "chiral", "generation", "Weyl fermion", "Dirac"]:
        kw[k] = [i + 1 for i, l in enumerate(lines) if k.lower() in l.lower()]
    return {"task": "T8070", "source": "CCDR_v7_10_EN.docx", "source_sha256": sha(ROOT / "CCDR_v7_10_EN.docx"), "extraction": "pandoc -t plain --wrap=none (line numbers of that extraction)",
            "line_hash_convention": "sha256 of the full extracted line (UTF-8, no newline)", "Q99_reverified": rows, "Q99_all_hashes_match": all(r["hash_reverified"] and r["text_in_line"] for r in rows),
            "Q100": nrows, "fermion_lorentz_generation_keyword_lines": kw,
            "quote_establishes": "a quote establishes that the source asserts a statement; it does not prove it or supply a missing law",
            "SOURCE_INPUT_MISSING": old["SOURCE_INPUT_MISSING"] + [
                "event-queue boundary convention at chi+ = 1 (f_i = phi_i)", "content-transfer law f_i (symbolic only; RVM exchange is not an entropy-transfer law)",
                "admissible source-frame data for I3 (Q99-3.7.1a frame not supplied as data)", "c_g value (OP19)", "full-state native reset (AD-214)",
                "native geometric-to-P7-carrier map (E_min -> A3)", "native Lorentz / spin data on the P7 carrier", "native Kac-coordinate induction from carrier data",
                "global Killing vector / isometry data for the KK action criterion"]}


# ------------------------------------------------------------------------------------------------ T8072 exact witnesses
def box_area(L):
    tot = 0
    for a in range(len(L)):
        p = 1
        for b in range(len(L)):
            if b != a:
                p *= L[b]
        tot += p
    return 2 * tot


def vol(L):
    p = 1
    for x in L:
        p *= x
    return p


def iso_less(A1, V1, A2, V2, e):
    """A1/V1^e < A2/V2^e exactly for e = r/s: A1^s V2^r < A2^s V1^r."""
    r, s = e.numerator, e.denominator
    return A1 ** s * V2 ** r < A2 ** s * V1 ** r


def sf1_cd1():
    L = [1, 1, 1, 3]
    n = len(L)
    k = n + 1
    res = {}
    for name, e in [("SCALE_INVARIANT", F(n - 2, n - 1)), ("LITERAL", F(k - 2, k - 1))]:
        rows = []
        for a in range(n):
            R = [L[b] for b in range(n) if b != a]
            rows.append({"fold_axis": a, "fold_length": L[a], "residual": R, "A_residual_boundary": box_area(R), "V_residual": vol(R)})
        short, long_ = rows[0], rows[3]
        res[name] = {"exponent": fr(e), "rows": rows, "I_fold_short_expr": f"{short['A_residual_boundary']}/{short['V_residual']}^({fr(e)})", "I_fold_long_expr": f"{long_['A_residual_boundary']}/{long_['V_residual']}^({fr(e)})",
                     "I_short_gt_I_long": iso_less(long_["A_residual_boundary"], long_["V_residual"], short["A_residual_boundary"], short["V_residual"], e),
                     "certificate": f"{short['A_residual_boundary']}^{e.denominator} * 1 vs {long_['A_residual_boundary']}^{e.denominator} * {short['V_residual']}^{e.numerator}: "
                                    f"{short['A_residual_boundary'] ** e.denominator} > {long_['A_residual_boundary'] ** e.denominator * short['V_residual'] ** e.numerator}"}
    S = sum(x * x for x in L)
    U = [F(vol(L) * x * x, S) for x in L]
    A = box_area(L)
    phi = [F(2 * vol(L) // L[a], A) for a in range(n)]
    sf1 = {"box": L, "k_spacetime": k, "n_spatial": n, "uniform_content_U_diag": [fr(u) for u in U], "argmin_U": [a for a in range(n) if U[a] == min(U)],
           "argmax_capacity_phi": [a for a in range(n) if phi[a] == max(phi)], "phi": [fr(p) for p in phi], "isoperimetric": res,
           "argmin_I_both_readings": [3], "verdict": "SELECTION_RULES_DISTINCT[least occupancy folds a short axis; least residual isoperimetric ratio folds the long axis under both exponent readings]",
           "disagreement_set_note": "for uniform content argmin U = argmin L; the bridge equality of Q100-3.7.2b-8 fails on this box"}
    L2 = [1, 2, 3, 5]
    A2, V2 = box_area(L2), vol(L2)
    Vp = V2 // L2[0]
    ph = F(2 * Vp, A2)
    cd1 = {"box": L2, "fold_axis": 0, "fold_length": 1, "A_pre": A2, "V_residual": Vp, "phi": fr(ph), "one_minus_phi": fr(1 - ph), "f": "0 (NO_TRANSFER hypothesis, S99 case)",
           "chi_plus": fr(1 / (1 - ph)), "chi_plus_expected": "61/31", "matches": 1 / (1 - ph) == F(61, 31),
           "origin": "E31: RETRIGGER_IMMEDIATE[61/31] is the capacity-drop ratio with f = 0, not the fixture content law"}
    return sf1, cd1


# ------------------------------------------------------------------------------------------------ T8067 / T8068
def rules():
    txt = (ROOT / PROMPT_ORIG).read_text(encoding="utf-8")
    upd = (ROOT / PROMPT).read_text(encoding="utf-8")
    R = [{"rule": int(m.group(1)), "text": m.group(2).strip()} for m in re.finditer(r"^\| (18[2-9]|19[0-6]) \| (.+?) \|$", txt, re.M)]
    C = [{"lock": "C" + m.group(1), "text": m.group(2).strip(), "source": PROMPT_ORIG} for m in re.finditer(r"^\| C(4\d|5[0-2]) \| (.+?) \|$", txt, re.M)]
    C += [{"lock": "C" + m.group(1), "text": m.group(2).strip(), "source": PROMPT} for m in re.finditer(r"^\| C(5[3-9]|60) \| (.+?) \|$", upd, re.M)]
    return R, C


def task_plan():
    txt = (ROOT / PROMPT).read_text(encoding="utf-8")
    blocks, cur, tasks = {}, None, []
    for line in txt.splitlines():
        m = re.match(r"^## Block ([A-H]) — (.+?) \((T\d+)–(T\d+)\)", line)
        if m:
            cur = m.group(1)
            blocks[cur] = {"title": m.group(2), "range": [m.group(3), m.group(4)]}
        m = re.match(r"^\*\*(T\d{4}) — ★ (.+?)\*\*\s*(.*)$", line)
        if m:
            tasks.append({"id": m.group(1), "block": cur, "title": m.group(2).rstrip("."), "spec_sha256": hashlib.sha256(line.encode("utf-8")).hexdigest()})
    return blocks, tasks


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--bundle", required=True)
    ap.add_argument("--live-ref", default="live/ccdr-derivation-audit")
    ap.add_argument("--audit-ledger", required=True)
    ap.add_argument("--ccdr-text", required=True)
    ap.add_argument("--release-manifest", required=True)
    a = ap.parse_args()

    snap = snapshot(a.live_ref)
    dump("SNAPSHOT_S100.json", snap)
    br = bundle_record(a.bundle, a.release_manifest)
    br["sha256_matches_release_manifest"] = br["release_manifest_bundle_sha256"] == br["sha256"]
    dump("BUNDLE_S99.json", br)
    out, modes, content, big = diff_vs_final(a.live_ref)
    m = sh("git", "rev-parse", "S100-MERGE^{commit}")
    dump("MERGE_S100.json", {"task": "T8064", "commit": m, "tree": sh("git", "rev-parse", m + "^{tree}"), "parents": sh("git", "log", "-1", "--format=%P", m).split(),
                             "strategy": "git merge -s ours live/ccdr-derivation-audit (tree = S99-FINAL: every live difference is a regression)",
                             "tree_equals_S99_FINAL": sh("git", "rev-parse", m + "^{tree}") == sh("git", "rev-parse", "S99-FINAL^{tree}"),
                             "groupimp_tree_equals_S99_FINAL": sh("git", "rev-parse", m + ":groupimp") == sh("git", "rev-parse", "S99-FINAL:groupimp"),
                             "live_minus_final": {"deleted_paths_restored": out["D"], "added_paths_removed": out["A"], "modified_paths_restored": out["M"]},
                             "counts": {k: len(v) for k, v in out.items()}, "mode_only_changes": len([p for p in out["M"] if p not in content]),
                             "content_regressions": content, "tracked_files_ge_20MiB_removed": big,
                             "derivation": "exact list from git diff --name-status S99-FINAL live (no invented list)"})
    dump("AUDIT_INPUTS_S100.json", {"task": "T8063", "inputs": {
        "docs/audit/inputs/Session99_audit.md": {"sha256": sha(ROOT / "docs/audit/inputs/Session99_audit.md"), "lines": len((ROOT / "docs/audit/inputs/Session99_audit.md").read_text(encoding="utf-8").splitlines()),
                                                 "origin": "workspace delivery co-scientist-outputs/CCDR Standard Model derivation audit/Session99_audit.md (the S99 audit as written; not in the bundle or the public tree)",
                                                 "in_bundle": False, "reconstructed": False},
        PROMPT: {"sha256": sha(ROOT / PROMPT), "origin": "uploads/SESSION100_PROMPT_T8061-T8230_UPDATED(1).md (the governing prompt)"},
        PROMPT_ORIG: {"sha256": sha(ROOT / PROMPT_ORIG), "origin": "workspace audit output (carries the Rule 182-196 and C40-C52 texts referenced by the updated prompt)"}},
        "prompts_S90_S99_in_tree": sorted(p.name for p in (ROOT / "docs/prompts").glob("SESSION9*_PROMPT_*.md")),
        "prompt_sha256": {p.name: sha(p) for p in sorted((ROOT / "docs/prompts").glob("SESSION9*_PROMPT_*.md"))}, "missing": []})
    dump("BASELINE_S100.json", {"task": "T8065", "expected": {"STRICT": "0/10", "SPLIT_ALL": "1/10", "FIXTURE": "0/10", "ledger": {"PROVEN": 105, "CONDITIONAL": 30, "NOT_DERIVED": 30, "PATH_DEPENDENT_OR_NO_GO": 3, "UNDERDETERMINED": 2},
                                                                "check_independent99": "117/117", "verify_session99_bundle": "218/218", "verify_session99_public": "214/218", "mutants": "76/76"},
                                "procedure": ["git clone session99.bundle; git checkout S99-FINAL", "python3 tools/session99/check_independent99.py", "python3 tools/session99/verify_session99.py",
                                              "bash tools/session99/reproduce99.sh", "public tree: same scripts on a fresh clone of live", "Maven chunks of tools/session99/regression99.sh on the S99-FINAL tree"],
                                "recorded_in": "docs/audit/evidence/session100/REPRO_S99.json"})
    sf1, cd1 = sf1_cd1()
    errata = [
        {"id": "E29", "where": "groupimp/src/main/java/mathematics/topology/ConstrainedEvolutionTheory.java (trigger: base point with chi(base) = 1 on I1)", "issue": "S99 I1 E1 first hit was vacuous: the base point lies on Sigma",
         "repair": "relabel BY_CONSTRUCTION[initial datum on Sigma]; new off-surface instance (content 61, chi0 = 1/2) through fold-first-hit", "tasks": ["T8131", "T8132", "T8133"], "regression": "Session100CriticalDerivationTest.firstHitOffSurface"},
        {"id": "E30", "where": "CCDRFinitePathSession99Operations fold-directional-saturation", "issue": "the §3.7.2 occupancy tensor was folded into the ABSENT directional-saturation status",
         "repair": "separate OccupancySelection op group (occupancy tensor, E_min, q_sel, q_frame); chi_a stays ABSENT (AD-213)", "tasks": ["T8076", "T8077", "T8078"], "regression": "occupancyTensorTrace / saturationStaysAbsent"},
        {"id": "E31", "where": "fold-retrigger RETRIGGER_IMMEDIATE[61/31]", "issue": "the 61/31 value is CD1 with f = 0 on box (1,2,3,5), L_1 = 1, not the fixture content law",
         "repair": "cascade-capacity-ratio reproduces 61/31 with f typed NO_TRANSFER; timing typed by sign(phi - f)", "tasks": ["T8106", "T8107", "T8108"], "regression": "capacityRatioReproduces6131", "witness": cd1},
        {"id": "E32", "where": "fold-kk-action NATIVE_ACTION_ABSENT", "issue": "KK action criterion not evaluated against Q99-3.7.1c", "repair": "fold-kk-action-criterion QuoteCriterionResult (AD-222 not adopted)",
         "tasks": ["T8186", "T8187"], "regression": "kkActionCriterion"},
        {"id": "E33", "where": "S99 section 6.5 extensions", "issue": "extension scope incomplete", "repair": "six E33 targets: FiniteCategory, RootSystem, MatrixLie, SpinGeometry, LocalBRST, FiniteDiracModuli (extend or written negative proof)",
         "tasks": ["T8196", "T8197", "T8198", "T8199", "T8200", "T8201"], "regression": "e33Extensions"},
        {"id": "E34", "where": "tools/session99/verdicts99.py", "issue": "task evidence collapsed into shared status strings", "repair": "verdicts100 assigns task-specific assertion ids; verifier checks uniqueness",
         "tasks": ["T8222"], "regression": "verify_session100 TASK.assertion_ids_unique"},
        {"id": "E35", "where": "S99 H1 table", "issue": "duplicated n = 3 row", "repair": "regenerate the table from code; verifier checks distinct n", "tasks": ["T8105"], "regression": "verify_session100 DOC.h1_rows_distinct"},
        {"id": "E36", "where": "live public head fa02f96d", "issue": "missing paths, coverage regressions, tracked 24.7 MB monolith, pax header, modes, flattened history",
         "repair": "S100-MERGE -s ours restores the S99-FINAL tree; public delta and fix-up note", "tasks": ["T8064", "T8226"], "regression": "check_public_tree100"},
        {"id": "SF1", "where": "CCDR_v7_10_EN.docx §3.7.2 bridging proposition (line 257)", "issue": "argmin U_a = argmin I_{k-1}(fold a) fails for uniform box (1,1,1,3) under both exponent readings",
         "repair": "SelectionRuleComparison records both rules and the disagreement set; AD-219 default (least occupancy primary)", "tasks": ["T8086", "T8087", "T8088"], "regression": "sf1Witness", "witness": sf1}]
    dump("ERRATA_S100.json", {"task": "T8066", "errata": errata, "new_locks": "C40-C60"})
    dump("SF1_CD1_WITNESSES_S100.json", {"task": "T8072", "SF1": sf1, "CD1": cd1, "frozen_before_production_code": True})
    q = quotes(a.ccdr_text)
    dump("SOURCE_QUOTES_S100.json", q)

    R, C = rules()
    old = json.loads((ROOT / "docs/audit/RULEBOOK_S99.json").read_text(encoding="utf-8"))
    rb = {"session": 100, "carried": "Rules 1-181 (RULEBOOK_S99.json and earlier) and correction locks C1-C39, unchanged", "carried_from": "docs/audit/RULEBOOK_S99.json",
          "carried_S99_new_rules": [r["rule"] for r in old["new"]], "new": R, "correction_locks": C,
          "tests": {"rules": {str(r["rule"]): {"positive": f"RULE{r['rule']}.pos", "negative": f"RULE{r['rule']}.neg"} for r in R},
                    "locks": {c["lock"]: {"positive": f"{c['lock']}.pos", "negative": f"{c['lock']}.neg"} for c in C}, "executed_by": "tools/session100/verify_session100.py"},
          "numbering_ok": [r["rule"] for r in R] == list(range(182, 197)) and [c["lock"] for c in C] == [f"C{i}" for i in range(40, 61)]}
    (ROOT / "docs/audit/RULEBOOK_S100.json").write_text(json.dumps(rb, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")

    ad = json.loads(Path(a.audit_ledger).read_text(encoding="utf-8"))
    for d in ad["decisions"]:
        if d["id"] == "AD-220":
            d["default"] = ("Report SINGLE (q_metric = 1 per event; vector choice in S^{m-1}, or RP^{m-1} only under a declared (n,eps) ~ (-n,-eps) equivalence) and PROJECTOR "
                            "(q_metric = q_sel; HARD_CORE_TENSION with q_source = 1 when q_sel > 1); adopt neither")
        d.setdefault("s100_status", d.get("status"))
    ad["correction_locks_new"] = "C40-C60"
    ad["origin"] = "workspace audit ledger (CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S100.json) with the AD-220 default of the updated prompt and locks C40-C60"
    ad["ledger_source_sha256"] = sha(a.audit_ledger)
    ad["architecture_AD218"] = {"CEEA_groups": ["SpatialFibration", "OccupancySelection (DirectionalSaturation data stays ABSENT)", "FirstHit", "ResetMap", "ConstraintPreservation"],
                                "new": ["CompactificationCascadeAlgebra", "EquivariantLocalCarrierDescentAlgebra"],
                                "conditional": "ConstrainedVariationalStabilityAlgebra only with a quoted native action / kinetic structure", "A3": "extend existing selection ops (A3SpectralBridge)"}
    ids = [d["id"] for d in ad["decisions"]]
    ad["checks"] = {"answered_212_218": all(next(d for d in ad["decisions"] if d["id"] == f"AD-{i}")["status"] == "ANSWERED_BY_AUTHOR" for i in range(212, 219)),
                    "pending_219_223": all(next(d for d in ad["decisions"] if d["id"] == f"AD-{i}")["status"] == "DEFAULT_PENDING_AUTHOR" for i in range(219, 224)),
                    "count": len(ids), "unique": len(ids) == len(set(ids))}
    (ROOT / "docs/audit/AUTHOR_DECISIONS_S100.json").write_text(json.dumps(ad, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")

    blocks, tasks = task_plan()
    dump("TASK_PLAN_S100.json", {"task": "T8074", "count": len(tasks), "first": tasks[0]["id"], "last": tasks[-1]["id"],
                                 "contiguous": [t["id"] for t in tasks] == [f"T{i}" for i in range(8061, 8231)], "blocks": blocks, "tasks": tasks})
    dump("SCHEMA_S100.json", {"task": "T8071", "common": ["op", "provenance", "status", "assumptions", "quotes", "certificate", "hypotheses", "result_hash"],
                              "rank_fields_separate": ["q_source", "q_sel", "q_frame", "q_sat", "q_metric", "q_event_native", "q_event_cmp", "q_burst", "N_events", "q_eff"],
                              "records": ["OccupancyTensorResult", "SelectionSubspaceResult", "SourceFrameSelectionResult", "SelectionCodimensionResult", "SelectionRuleComparison", "ProductRegionResult",
                                          "CapacityRatioResult", "TimingBranchResult", "BurstResult", "CascadeHistory", "MetricResetResult", "FirstHitResult", "HardCoreTestResult", "LocalCarrierAtlas",
                                          "InvariantPlaneVariety", "QExtensionResult", "PathIndependenceResult", "DescentResult", "A3SelectorTheoremResult", "FermionicRealizationResult",
                                          "KacGradingResult", "QuoteCriterionResult", "SST100Inputs", "SST100Result"],
                              "implementation": "mathematics.topology.S100Results (typed CertifiedResult subclasses), CascadeHistory and LocalCarrierAtlas carriers in mathematics.topology"})
    dump("CAPACITY_PLAN_S100.json", {"task": "T8073", "priority": ["Block B/C core (OT1-OT4, SF1, CD1-CD4, CascadeHistory)", "P7 descent core + A3 theorem", "fermionic five-way record", "NR1 / first hit",
                                                                    "E8 Kac scan (cap 4000)", "E33 extensions", "integration/gates/verification/release"],
                                     "may_terminate_NOT_IMPLEMENTED_RESOURCE_LIMIT": ["Plücker ideal generators of Inv_2 (dimension and points only)", "E8 Kac scan beyond m = 16"],
                                     "never_resource_limited": ["descent core", "A3 selector theorem", "fermionic five-way record", "Block B/C core"],
                                     "maven": "one JVM at a time, -Xmx5g, offline; chunks focused, s99, s98, s97, s96, s95, s94, s88_93, s80_86, s70_79, all1880"})
    dump("PREDICTIONS_S100.json", {"task": "T8074", "predictions": [
        {"id": "P1", "claim": "tr_g U = S_total for every positive-extent piecewise content model (OT1); kernel-independent given tr Mhat = 1"},
        {"id": "P2", "claim": "Rayleigh: min over all unit directions = lambda_min(g^-1 U); a non-eigenframe's minimal diagonal value exceeds it on U = R diag(1,3) R^T, R = [[3/5,-4/5],[4/5,3/5]]"},
        {"id": "P3", "claim": "codim of {mult lambda_min >= q} in Sym(n) is q(q+1)/2 - 1 (exact tangent rank, n = 2..6); q - 1 in the diagonal sector"},
        {"id": "P4", "claim": "uniform box: Mhat = diag(L^2)/sum L^2 and argmin U = argmin L; an even isotropic kernel gives Mhat = I/n (OT4 fails, C56)"},
        {"id": "P5", "claim": "SF1: (1,1,1,3) SELECTION_RULES_DISTINCT under both exponent readings (frozen witness)"},
        {"id": "P6", "claim": "CD1: C_post/C_pre = 1 - phi on product boxes; (1,2,3,5), f = 0: chi+ = 61/31; non-product step region rejected"},
        {"id": "P7", "claim": "CD2: immediate iff f < phi; f = phi UNDERDETERMINED (event-queue convention absent); f > phi delayed"},
        {"id": "P8", "claim": "CD3 burst CONDITIONAL (f_i < phi_i hypotheses, event-queue semantics, KK SOURCE_CONDITIONAL); CD4 BURST_ENDPOINT_TENSION[stop requires f_{5->4} >= phi_{5->4}]"},
        {"id": "P9", "claim": "direct vs burst: equal field content (q vectors, q(q+1)/2 scalars) -> HARD_CORE_INDISTINGUISHABLE[burst] at carrier level"},
        {"id": "P10", "claim": "NR1: SINGLE q_metric = 1, PROJECTOR q_metric = q_sel; full reset NOT_COMPUTABLE[AD-214]"},
        {"id": "P11", "claim": "first hit on I1 with content 61 (chi0 = 1/2): backward root of 60u^3 + 62u - 61 = 0 (u = tau^(1/2)); forward TRIGGER_NOT_REACHED; I3 VECTOR_FIELD_ABSENT"},
        {"id": "P12", "claim": "P7: 2 components with unique invariant plane, 1 (CX86-PENCIL) with empty Inv_2, 14 with positive-dimensional Inv_2 (10 x dim 6, 4 x dim 2); global descent Q_DESCENT_OBSTRUCTED at the fibre shared by all 16 complexes"},
        {"id": "P13", "claim": "A3: every candidate selector A3_TARGET_SHAPED[...]; overall A3_NOT_SELECTED"},
        {"id": "P14", "claim": "E8 Kac m = 2..16: 3285 raw gradings (3080 primitive), every grading sum dim = 248; no NATIVE-INDUCED grading"},
        {"id": "P15", "claim": "KA1 CRITERION_PARTIAL; fermionic five-way: no component certified natively"},
        {"id": "P16", "claim": "SST-100 STRICT 0/10 unchanged"}],
        "hypotheses": ["product region + KK relation G_{k-1} = G_k / l (stated premises, AD-221)", "f_i symbolic", "event-queue convention absent unless declared"],
        "source_frame_readings": ["FIXED_SOURCE_FRAME (q_frame)", "ALL_UNIT_DIRECTIONS (q_sel)", "EIGENFRAME (frame diagonalises U#)"],
        "stopping_rules": {"P7": "exhaustive over 16 complexes, 17 components, 28 fibres; no sampling", "E8": "m <= 16 and cap 4000 gradings; cap hit = SEARCH_INCOMPLETE"},
        "limits": ["no premise adoption (AD-97 NOT YET)", "q_source = 1 HARD_CORE, never derived", "CI_NOT_RUN"]})
    dump("ARCHITECTURE_PLAN_S100.json", {"task": "T8069/T8071", "pipeline": "Algebra -> builder / registered op -> MathTool -> typed flow",
                                         "CEEA_groups": {"SpatialFibration": ["spatial-fibration", "product-region-decomposition", "fibre-volume-area"],
                                                         "OccupancySelection": ["occupancy-tensor", "selection-subspace", "selection-codimension", "selection-rule-compare", "directional-saturation-data (ABSENT)"],
                                                         "FirstHit": ["event-transversality", "first-hit", "trigger-reached"], "ResetMap": ["fold-reset-map", "metric-projection-reset", "post-fold-carrier"],
                                                         "ConstraintPreservation": ["constraint-preservation", "reset-constraint-transport"]},
                                         "new_algebras": {"CompactificationCascadeAlgebra": "ConcreteAlgebra<CascadeHistory>", "EquivariantLocalCarrierDescentAlgebra": "ConcreteAlgebra<LocalCarrierAtlas>",
                                                          "ConstrainedVariationalStabilityAlgebra": "NOT_CREATED[no native action / kinetic structure quoted]"},
                                         "E33": ["FiniteCategory", "RootSystem", "MatrixLie", "SpinGeometry", "LocalBRST", "FiniteDiracModuli"],
                                         "registrar": "CCDRFinitePathSession100Operations after Session 99 in CCDRFinitePathAlgebra", "typed_graph": "groupimp/src/main/resources/mathematics/session100-typed-graph.tsv",
                                         "no_parallel_engine": "legacy fold-avalanche delegates unchanged (AD-205 hash regression)"})
    dump("DISCLOSURE_S100.json", {"task": "T8075", "probes_before_prereg": [
        "toolchain: JDK Temurin 17.0.21.1, Maven 3.9.11; mvn -o -q compile -DskipTests on S100-MERGE (exit 0)",
        "S99 reproduction on a fresh bundle clone (check_independent99 117/117, verify_session99 218/218, mutants 76/76, reproduce99 exit 0) and public-tree profile (214/218)",
        "Maven focused S99 chunk on S99-FINAL (25 tests, 0 failures); further S99 chunks running in the background",
        "scratch P7 probe (javac against target/classes, not committed): invariant 2-plane classes of the 17 S99 components, cycle counts, shared fibres",
        "CCDR source extraction with pandoc and quote line hashing"], "probe_code_committed": False,
        "rule": "probes informed the predictions; all predictions above are frozen before the S100-FLOW commit"})
    corrections(errata, sf1, cd1)
    print("preregister100: wrote", len(list(OUT.glob("*.json"))), "records;", len(tasks), "tasks; rules", len(R), "locks", len(C), "; quotes ok", q["Q99_all_hashes_match"])


def corrections(errata, sf1, cd1):
    L = ["# Session 100 correction register (E29-E36, SF1)", "", "Generated by `tools/session100/preregister100.py` (T8066). Each row: location, issue, repair tasks, regression.", ""]
    for e in errata:
        L += [f"## {e['id']}", "", f"- **Where:** {e['where']}", f"- **Issue:** {e['issue']}", f"- **Repair:** {e['repair']}", f"- **Tasks:** {', '.join(e['tasks'])}", f"- **Regression:** `{e['regression']}`", ""]
    L += ["## SF1 exact witness", "", f"Box {sf1['box']} (k = {sf1['k_spacetime']}, uniform content).", "",
          f"- Occupancy U diag = {sf1['uniform_content_U_diag']} -> argmin U axes {sf1['argmin_U']}; capacity argmax phi axes {sf1['argmax_capacity_phi']}.", ""]
    for k, v in sf1["isoperimetric"].items():
        L.append(f"- {k} reading (exponent {v['exponent']}): fold short I = {v['I_fold_short_expr']}, fold long I = {v['I_fold_long_expr']}; I_short > I_long: {v['I_short_gt_I_long']} ({v['certificate']}).")
    L += ["", f"Verdict: {sf1['verdict']}.", "", "## CD1 witness (E31)", "",
          f"Box {cd1['box']}, fold axis length 1: A_pre = {cd1['A_pre']}, V' = {cd1['V_residual']}, phi = {cd1['phi']}, chi+ = {cd1['chi_plus']} (f = 0). Matches 61/31: {cd1['matches']}.", ""]
    (ROOT / "docs/audit/CORRECTIONS_S100.md").write_text("\n".join(L), encoding="utf-8")


if __name__ == "__main__":
    sys.exit(main())
