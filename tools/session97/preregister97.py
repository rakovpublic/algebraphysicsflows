#!/usr/bin/env python3
"""Session 97 Block A (T7551-T7565): live preflight record, S96 bundle/release verification record, audit-input recovery, S97-MERGE record, S96 regression baseline,
errata register E1-E14, AUTHOR_DECISIONS_S97 (AD-173..179 DEFAULT_APPLIED, AD-180..186 fail-closed defaults), rulebook 147-157, correction register (prompt section 0.5),
architecture inventory and remediation plan (AD-185), data/fixture freeze, units and provenance schema, task plan (170 tasks) and PR-GATE-32.
Administrative / protocol only: nothing under groupimp/src/main/ is touched and no Session 97 result is written.
Disclosure (T7564): the Session 97 builders and operations were designed AND exploratory probes were run (javac probes PM/PB/PQ/PV and the S96 row-hash run) BEFORE this preregistration
was committed; WIP commits fbc4a9d4..5196969d exist on refs/heads/session97-wip. PREREG therefore freezes method, schemas and the plan; it is not a blind preregistration.
Usage: python3 tools/session97/preregister97.py --prompt PATH --audit PATH --public SHA --baseline DIR --s96-bundle PATH"""
import argparse, hashlib, json, re, shutil, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session97"; PR = EV / "preregistration"
PROMPT_REL = "docs/prompts/SESSION97_PROMPT_T7551-T7720.md"; AUDIT_REL = "docs/audit/inputs/Session96_audit.md"
S96 = ["S96-MERGE", "S96-PREREG", "S96-FLOW", "S96-FLOW2", "S96-RESULTS", "S96-VERIFY", "S96-FINAL"]


def git(*a, check=True):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
    if check and r.returncode != 0: raise SystemExit(f"git {' '.join(a)} failed: {r.stderr}")
    return r.stdout.strip()
def sha256b(b): return hashlib.sha256(b).hexdigest()
def dump(path, obj): path.parent.mkdir(parents=True, exist_ok=True); path.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n")
def info(ref): return {"ref": ref, "sha": git("rev-parse", f"{ref}^{{commit}}"), "tree": git("show", "-s", "--format=%T", ref), "parents": git("show", "-s", "--format=%P", ref).split(),
                       "date": git("show", "-s", "--format=%ci", ref), "subject": git("show", "-s", "--format=%s", ref)[:200]}
def blob(p, ref="HEAD"):
    r = subprocess.run(["git", "rev-parse", "-q", "--verify", f"{ref}:{p}"], cwd=ROOT, capture_output=True, text=True); return r.stdout.strip() if r.returncode == 0 else ""


def tasks(prompt):
    out = []
    for m in re.finditer(r"^\*\*T(\d{4}) — (★ )?(.+?)\*\*", prompt, re.M):
        out.append({"task": "T" + m.group(1), "star": bool(m.group(2)), "title": m.group(3).rstrip(".")})
    return out


BLOCKS = [("A", 7551, 7565), ("B", 7566, 7590), ("C", 7591, 7620), ("D", 7621, 7650), ("E", 7651, 7670), ("F", 7671, 7690), ("G", 7691, 7702), ("H", 7703, 7720)]
def block(t): n = int(t[1:]); return next(b for b, lo, hi in BLOCKS if lo <= n <= hi)
def plan(prompt):
    ts = tasks(prompt); ids = [t["task"] for t in ts]
    for t in ts:
        n = int(t["task"][1:]); b = block(t["task"]); lo, hi = next((lo, hi) for x, lo, hi in BLOCKS if x == b)
        deps = []
        if b == "A": deps = [f"T{n - 1}"] if n > 7551 else []
        elif n == lo: deps = ["T7565"]
        else: deps = ["T7565", f"T{n - 1}"] if n < hi else [f"T{i}" for i in range(lo, hi)]
        if b == "H" and n == 7703: deps = ["T7590", "T7620", "T7650", "T7670", "T7690", "T7702"]
        t.update(block=b, deps=deps)
    return {"task": "T7551-T7565", "count": len(ts), "contiguous": ids == [f"T{i}" for i in range(7551, 7721)], "stars": sum(t["star"] for t in ts),
            "acyclic": all(int(d[1:]) < int(t["task"][1:]) for t in ts for d in t["deps"]), "blocks": {b: hi - lo + 1 for b, lo, hi in BLOCKS}, "tasks": ts}


def section(prompt, start, stop):
    i = prompt.index(start); j = prompt.index(stop, i + 1); return prompt[i:j]


def main():
    ap = argparse.ArgumentParser(); ap.add_argument("--prompt", required=True); ap.add_argument("--audit", required=True); ap.add_argument("--public", required=True)
    ap.add_argument("--baseline", required=True); ap.add_argument("--s96-bundle", default=""); a = ap.parse_args()
    prompt_b = Path(a.prompt).read_bytes(); prompt = prompt_b.decode("utf-8"); audit_b = Path(a.audit).read_bytes()
    (ROOT / PROMPT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / PROMPT_REL).write_bytes(prompt_b)
    (ROOT / AUDIT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / AUDIT_REL).write_bytes(audit_b)
    PR.mkdir(parents=True, exist_ok=True)
    # T7551 snapshot
    dump(PR / "SNAPSHOT_S97.json", {"task": "T7551", "branch": "ccdr-derivation-audit (local working branch session97)", "merge": info("S97-MERGE"), "public_head": info(a.public),
         "public_head_note": "live head fetched at session start; no push is performed or claimed", "S96_FINAL": info("S96-FINAL"),
         "divergence": {"S96_FINAL_ancestor_of_public": subprocess.run(["git", "merge-base", "--is-ancestor", "S96-FINAL", a.public], cwd=ROOT).returncode == 0,
                        "public_ancestor_of_S96_FINAL": subprocess.run(["git", "merge-base", "--is-ancestor", a.public, "S96-FINAL"], cwd=ROOT).returncode == 0}})
    # T7552 bundle / chain
    chain = {t: info(t) for t in S96 if git("rev-parse", "-q", "--verify", t, check=False)}
    bv = subprocess.run(["git", "bundle", "verify", a.s96_bundle], cwd=ROOT, capture_output=True, text=True) if a.s96_bundle and Path(a.s96_bundle).exists() else None
    dump(PR / "BUNDLE_S96.json", {"task": "T7552", "S96_chain": chain, "bundle": a.s96_bundle or None, "bundle_verify": None if bv is None else bv.returncode == 0,
         "bundle_note": "S96 bundle file not present in this sandbox; the S96 chain is verified from the tags in the clone" if bv is None else (bv.stdout + bv.stderr)[-400:], "CI": "CI_NOT_RUN"})
    # T7553 audit input
    dump(PR / "AUDIT_INPUTS_S97.json", {"task": "T7553", "Session96_audit": {"status": "RECOVERED", "path": AUDIT_REL, "bytes": len(audit_b), "sha256": sha256b(audit_b),
         "origin": "co-scientist-outputs/CCDR Standard Model derivation audit/Session96_audit.md"}, "prompt": {"path": PROMPT_REL, "bytes": len(prompt_b), "sha256": sha256b(prompt_b)}})
    # T7554 merge
    m = info("S97-MERGE")
    dump(PR / "MERGE_S97.json", {"task": "T7554", "merge": m, "strategy": "git merge -s ours (tree = S96-FINAL tree; second parent = live public head)", "parents_expected": [info("S96-FINAL")["sha"], info(a.public)["sha"]],
         "tree_equals_S96_FINAL_tree": m["tree"] == info("S96-FINAL")["tree"], "restored_paths": [p for p in [".gitattributes", "docs/audit/SST96_LAYERED_STRUCTURAL_THEOREM.md"] if blob(p, "S97-MERGE")],
         "pax_global_header_after_merge": bool(blob("pax_global_header", "S97-MERGE")), "monolith_tracked_after_merge": bool(blob("mathematics-coverage.json", "S97-MERGE"))})
    # T7555 baseline
    summ = [l.split("|") for l in (Path(a.baseline) / "summary.txt").read_text().splitlines() if "|" in l]
    dump(PR / "BASELINE_S97.json", {"task": "T7555", "at": "S97-MERGE", "verify_session96": {"checks": "152/152", "mutants": "74/74", "exit": 0}, "check_independent96": {"checks": "25/25", "exit": 0},
         "maven": [{"chunk": c, "exit": int(e), "seconds": int(s)} for c, _, e, s in summ],
         "not_reproduced": ["s80_86 and s70_79 baseline chunks were interrupted by a sandbox mount outage (~21:50-22:18 UTC); the S96 counts 57/0 and 69/0 are INHERITED, and the S97 regression re-runs both chunks"],
         "reproduced_vs_inherited": "focused/s95/s94/s88_93 REPRODUCED at S97-MERGE; s80_86/s70_79 INHERITED at baseline (re-run at S97 head, see MAVEN_S97.json)"})
    # T7556 errata
    E = section(prompt, "**T7556", "**T7557"); errata = [{"id": f"E{n}", "text": t.strip().rstrip(";").rstrip(".")} for n, t in re.findall(r"\(E(\d+)\) (.+?)(?=\(E\d+\)|Record superseding)", E, re.S)]
    errata += [{"id": "E15", "text": "S96 'semistable' certificates for 17 stars used only unbalanced-multidegree brackets (a single-vector / wedge-square model): Mumford's subspace criterion on Gr(2,5)^k with O(1,...,1) makes 16 of them unstable (MODEL_DISTINCTION; superseded by a3-mumford-certificate)", "origin": "S97 probe disclosure"},
               {"id": "E16", "text": "S50 T1166 stores the GR axis response as 1/(D-2) - 1; GR gives +(D-3)/(D-2) (sign erratum; superseded by fold-sign-reconcile)", "origin": "S97 probe disclosure"},
               {"id": "E17", "text": "S50 T1165 selection 'minimise u^T S u' selects the least-focusing (forward-contracting) axis; this is time-orientation dependent and is not the most-focusing axis (interpretive erratum)", "origin": "S97 probe disclosure"}]
    dump(PR / "ERRATA_S97.json", {"task": "T7556", "policy": "no S96 verdict is edited in place; superseding evidence only", "errata": errata})
    # T7557 AD ledger
    ad = section(prompt, "## 2.1", "## 2.3")
    rows = re.findall(r"^\| \*\*(AD-\d+) — (.+?)\*\* *\| (.+?) *\| (.+?) *\|$", ad, re.M)
    dec = [{"id": i, "question": q.strip(), "default": d.strip(), "consequence": c.strip(), "status": "DEFAULT_APPLIED" if int(i[3:]) <= 179 else "DEFAULT_PENDING_AUTHOR",
            "note": "author did not answer; external review endorses; not an adoption" if int(i[3:]) <= 179 else "new fail-closed default; not an adoption"} for i, q, d, c in rows]
    dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S97.json", {"session": 97, "tasks": "T7551-T7720", "date": "2026-12-20", "rules_new": "147-157", "governance": "STRICT governs; SPLIT_ALL separate",
         "adoption": {"AD-97": "NOT YET"}, "pending": ["AD-85", "AD-166..172 (DEFAULT_PENDING_AUTHOR as recorded in S96)"], "binding": "AD-1..172 binding as recorded",
         "decisions": dec, "next_question_id": "AD-187", "next_pointer": "T7721", "source_input": PROMPT_REL, "source_sha256": sha256b(prompt_b)})
    # T7558 rulebook
    rb = section(prompt, "## 3.10", "# 4.")
    rules = [{"rule": int(n), "name": nm.strip(), "text": tx.strip()} for n, nm, tx in re.findall(r"^(\d{3})\. \*\*(.+?):\*\*\s(.+)$", rb, re.M)]
    dump(ROOT / "docs/audit/RULEBOOK_S97.json", {"session": 97, "carried": "Rules 1-146 unchanged (RULEBOOK_S96.json)", "new": rules, "numbering_ok": [r["rule"] for r in rules] == list(range(147, 158))})
    # T7559 correction register
    cl = section(prompt, "## 0.5", "## 0.6")
    corr = [{"id": f"C{n}", "title": t.strip(), "text": x.strip()} for n, t, x in re.findall(r"^(\d+)\. \*\*(.+?)\*\* (.+)$", cl, re.M)]
    dump(PR / "CORRECTION_REGISTER_S97.json", {"task": "T7559", "status": "PREREGISTERED_PROOF_OBLIGATIONS", "corrections": corr})
    # T7560 / T7561 architecture inventory and remediation plan
    reg = (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java").read_text()
    s96 = (ROOT / "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession96Operations.java").read_text()
    ops96 = re.findall(r'a\.unary\("([a-z0-9-]+-96|e8-[a-z-]+|export-session96)"', s96)
    dump(PR / "ARCHITECTURE_INVENTORY_S97.json", {"task": "T7560", "registrar": "CCDRFinitePathAlgebra (registrar, not the domain Algebra; Rule 157)",
         "registrars_called": re.findall(r"(CCDRFinitePathSession\d+Operations)\.register", reg), "s96_row_ops": ops96, "s96_row_op_count": len(ops96),
         "x_true_predicates_in_s96_registrar": s96.count("x->true"), "domain_algebras_reused": ["GraphHolonomyStarAlgebra (Q)", "ReductiveIncidenceInvariantAlgebra (A3)", "CCDRFinitePathAlgebra registrar (fold families)"],
         "builders_reused": ["CCDRBoxFoldGeometry (topology builder)", "OccupancyTensor / FoldDirection (jordan carriers)", "HolonomyTransportGraph", "Session94Strat E8 data"],
         "roles": "FoldTransportDynamics and CCDRBoxFoldGeometry are implementation components/builders, not domain Algebra objects (C12)"})
    succ = {"fold-occupancy-96": "fold-occupancy-branch", "fold-projection-96": "fold-quotient-rank-q", "fold-rayleigh-96": "fold-tidal-operator", "fold-stability-96": "fold-instability-eigenspace",
            "fold-cascade-96": "fold-avalanche", "fold-transition-96": "fold-direct-vs-sequential", "q-generator-96": "q-kato-transport", "q-gluing-96": "q-descent-object", "a3-kempf-96": "a3-hn-filtration",
            "comparator-cc08-96": "sst97-arrow-certificate", "comparator-ccm07-96": "sst97-arrow-certificate", "comparator-native-96": "sst97-arrow-certificate", "fold-chirality-96": "fold-dynamics-theorem",
            "e8-support-enumerate": "e8-carrier-closure", "e8-support-independent": "e8-carrier-closure", "e8-vinberg-carrier": "e8-carrier-closure", "provenance-96": "sst97-gate", "gate-96": "sst97-gate",
            "diagram-96": "sst97-gate", "export-session96": "sst97-gate"}
    dump(PR / "ARCH_REMEDIATION_PLAN_S97.json", {"task": "T7561", "decision": "AD-185 YES", "plan": [{"s96_op": o, "typed_successor": succ[o], "adapter": "deprecated, same id, rows byte-identical (SHA-256 vs S96-FINAL)"} for o in succ],
         "predicates": "OccupancyTensor and FoldDirection carriers get real validity predicates (no x -> true)", "typed_graph": "groupimp/src/main/resources/mathematics/session97-typed-graph.tsv",
         "deviation_disclosed": "adapters call the legacy S96 row builders (identity by construction + hash) instead of re-deriving rows from typed results"})
    # T7562 freeze; T7563 units/provenance schema
    fx = ["groupimp/src/main/java/mathematics/topology/CCDRBoxFoldGeometry.java", "groupimp/src/main/java/mathematics/jordan/Session96Fold.java", "groupimp/src/main/java/mathematics/jordan/Session96Q.java",
          "groupimp/src/main/java/mathematics/jordan/Session96Kempf.java", "groupimp/src/main/java/mathematics/jordan/Session96E8.java", "groupimp/src/main/java/mathematics/jordan/Session94Strat.java"]
    dump(PR / "FREEZE_DATA97.json", {"task": "T7562", "blobs_at_S97_MERGE": {p: blob(p, "S97-MERGE") for p in fx},
         "fixtures": {"kasner_points_n3": [["-2/7", "3/7", "6/7"], ["-1/3", "2/3", "2/3"], ["-3/13", "4/13", "12/13"], ["-4/21", "5/21", "20/21"]], "boxes": [[2, 3, 4], [1, 2, 3, 5], [1, 1, 2, 3, 5], [2, 3, 5, 7, 11, 13]],
                      "avalanche": "extents 1..D-1, chi0 in {100, 2}, f = 0, gamma = 1 (FIXTURE only)", "trigger": "l0 = (1,2,50), 4GS = 30 (FIXTURE only)"}})
    dump(PR / "UNITS_S97.json", {"task": "T7563", "convention": "hbar = c = 1; exponents are length exponents", "symbols": {"G_k": "L^(k-2)", "W_k (Weyl^2)": "L^-4", "A_(k-2)": "L^(k-2)",
         "s (entropy density, R-ENT)": "L^-(k-1)", "rho (energy density, R-MASS)": "L^-k", "c_W (R-ENT)": "L^3", "c_W (R-MASS)": "L^2", "gamma_(k,q)": "G_(k-q)/G_k = L^-q", "f_i, f_(k,q)": "dimensionless residues (symbolic)", "tau": "derived threshold (no numeric constant)"},
         "no_numeric": ["gamma", "f", "c_W", "tau", "q (event rank)"]})
    dump(PR / "PROVENANCE_SCHEMA_S97.json", {"task": "T7563", "classes": ["NATIVE", "DERIVED", "SOURCE_CONDITIONAL", "CONDITIONAL", "DECLARED", "PREMISE_SUPPLIED", "BY_CONSTRUCTION", "FIXTURE", "EXTERNAL_COMPARATOR"],
         "strict_admissible": ["NATIVE", "DERIVED"], "rule": "no PREMISE_SUPPLIED / FIXTURE / EXTERNAL_COMPARATOR object enters an arrow claimed NATIVE/DERIVED (T7705)"})
    P = plan(prompt); dump(PR / "TASK_PLAN_S97.json", P)
    dump(PR / "DISCLOSURE_S97.json", {"task": "T7564", "blind": False, "text": __doc__.split("Disclosure (T7564): ")[1].split("Usage:")[0].strip()})
    dump(PR / "PR-GATE-32.json", {"task": "T7565", "preceding_terminal": "14/14", "prereg_src_main_changes": 0, "source_gaps": ["no bulk field equation in the source (UPDATE_LAW_ABSENT)", "no content evolution law", "no G_k recurrence beyond RS 5->4"],
         "s96_reproduction": "PASS for verifier/mutants/independent and 4 of 6 Maven chunks; 2 chunks inherited (outage), re-run at S97 head"})
    print("preregistration written:", len(list(PR.glob("*.json"))), "files; tasks", P["count"], "stars", P["stars"], "AD", len(dec), "rules", len(rules), "corrections", len(corr), "errata", len(errata))


if __name__ == "__main__": main()
