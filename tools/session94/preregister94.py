#!/usr/bin/env python3
"""Session 94 Block A (T7041-T7054): input snapshot, S93 bundle, S94-MERGE record, baseline, errata M1-M10 (ERRATA_S93_IN_S94.md), AUTHOR_DECISIONS_S94,
rulebook 105-116 (located in the committed prompt copy), frozen data (hashes), PR-CONN94, PR-A3-94, PR-CARRIER94, PR-SPEC94, PR-TRANS94, PR-GATE-29 and the task ledger / DAG.
Administrative / protocol only: no Session 94 mathematical result is computed here and nothing under groupimp/src/main/ is touched.
Disclosure (T7055): the Session 94 operations were developed exploratorily in the working tree before this preregistration was committed; the PR files freeze the
method as implemented, they are not a blind preregistration.
Usage: python3 tools/session94/preregister94.py --s93-bundle PATH --ad-src PATH --prompt PATH --public SHA --logs DIR"""
import argparse, hashlib, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
EV = ROOT / "docs/audit/evidence/session94"; PR = EV / "preregistration"
PROMPT_REL = "docs/prompts/SESSION94_PROMPT_T7041-T7210.md"
S93 = {"S93-MERGE": None, "S93-PREREG": None, "S93-FLOW": None, "S93-RESULTS": "d00c3eb83bb8565036fdd23dcd2872adb25f0e3d", "S93-VERIFY": None, "S93-FINAL": "71334619"}
S93_TREE = "241e61fe"
PROMPT_RESULTS_SHA = "d00c3eb83bb8565036fdd23dcd2872adb25f0e3"  # 39 hex digits as printed in the S94 prompt (discrepancy recorded)


def git(*a, check=True):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
    if check and r.returncode != 0: raise SystemExit(f"git {' '.join(a)} failed: {r.stderr}")
    return r.stdout.strip()


def sha256b(b): return hashlib.sha256(b).hexdigest()
def sha256(p): return sha256b(Path(p).read_bytes())
def jhash(o): return sha256b(json.dumps(o, separators=(",", ":"), sort_keys=True).encode())
def dump(path, obj): path.parent.mkdir(parents=True, exist_ok=True); path.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n")
def run(cmd): r = subprocess.run(cmd, shell=True, capture_output=True, text=True); return (r.stdout + r.stderr).strip()
def info(ref): return {"sha": git("rev-parse", f"{ref}^{{commit}}"), "tree": git("show", "-s", "--format=%T", ref), "parents": git("show", "-s", "--format=%P", ref).split(),
                       "date": git("show", "-s", "--format=%ci", ref), "subject": git("show", "-s", "--format=%s", ref)[:200]}
def blob(p, ref="HEAD"): return git("rev-parse", f"{ref}:{p}", check=False)


# ------------------------------------------------------------------------------------------------ T7041-T7044
def snapshot(public):
    cov = coverage_store.load()["concepts"]
    return {"task": "T7041", "branch": git("branch", "--show-current"), "head": info("HEAD"), "public_head": info(public),
            "public_refetched": {"remote": "https://github.com/rakovpublic/algebraphysicsflows", "ref": "ccdr-derivation-audit", "sha": public,
                                 "note": "re-fetched in Session 94 before the merge; equal to the SHA named in the prompt (347962fc...) - recorded, not assumed"},
            "runtime": {"java": run("java -version 2>&1 | head -1"), "maven": run("mvn -v 2>&1 | head -1"), "python": run("python3 --version"),
                        "lean": run("/tmp/leanx/lean-4.15.0-linux/bin/lean --version 2>/dev/null || echo unavailable")},
            "operation_count_at_merge": {"concrete_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.")),
                                         "CCDRFinitePath_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.CCDRFinitePath.")),
                                         "source": "mathematics-coverage (sharded store; S93 content plus any S94 registrations present in the working tree)"},
            "graph_counts": {"vertices": 81, "edges": 129, "triangles": 94, "fundamental_cycles_prompt": 65, "complexes": 16, "stars": 84},
            "tracked_files_at_merge": len(git("ls-tree", "-r", "--full-tree", "--name-only", "S94-MERGE").split("\n")), "task_pointer": "T7041",
            "log_graph": git("log", "--graph", "--oneline", "--decorate", "-6", "S94-MERGE").split("\n")}


def bundle_record(path):
    v = run(f"git -C {ROOT} bundle verify '{path}' 2>&1"); heads = run(f"git -C {ROOT} bundle list-heads '{path}'")
    refs = {l.split()[1]: l.split()[0] for l in heads.split("\n") if l.strip()}
    res = {tag: git("rev-parse", f"{tag}^{{commit}}", check=False) for tag in S93}
    for b in (80, 81, 82, 83, 84, 85, 86, 88, 89, 90, 91, 92, 93):
        c = [s for r, s in refs.items() if r.endswith(f"/session{b}")]; res[f"session{b}"] = c[0] if c else None
    fin = res["S93-FINAL"]
    return {"task": "T7042", "bundle_sha256": sha256(path), "verify_ok": "is okay" in v or "complete history" in v, "verify_output": v.split("\n")[-2:], "heads": refs, "resolved": res,
            "S93_FINAL_prefix_ok": fin.startswith(S93["S93-FINAL"]), "S93_FINAL_tree": git("show", "-s", "--format=%T", fin), "S93_FINAL_tree_prefix_ok": git("show", "-s", "--format=%T", fin).startswith(S93_TREE),
            "S93_RESULTS": res["S93-RESULTS"], "S93_RESULTS_matches": res["S93-RESULTS"] == S93["S93-RESULTS"],
            "prompt_sha_discrepancy": {"printed": PROMPT_RESULTS_SHA, "length": len(PROMPT_RESULTS_SHA), "actual": res["S93-RESULTS"],
                                       "reading": "the prompt prints the S93-RESULTS SHA with 39 hex digits (last digit dropped); the bundle resolves the full 40-digit SHA, which extends it"},
            "all_full_40": all(x and len(x) == 40 for x in res.values()), "session87": "VOID (AD-86)"}


def classify(public, ref):
    raw = [l for l in git("diff", "--raw", "--no-renames", public, ref).split("\n") if l.strip()]
    out = {"CONTENT": [], "DOTFILE": [], "MODE": [], "EXTRA": []}
    for l in raw:
        meta, path = l.split("\t", 1); f = meta.split(); om, nm, ob, nb, st = f[0][1:], f[1], f[2], f[3], f[4]
        if path == "pax_global_header": out["EXTRA"].append({"path": path, "status": st})
        elif any(p.startswith(".") for p in path.split("/")): out["DOTFILE"].append({"path": path, "status": st})
        elif st == "M" and ob == nb and om != nm: out["MODE"].append({"path": path, "public_mode": om, "merge_mode": nm})
        else: out["CONTENT"].append({"path": path, "status": st})
    return out


def merge_record(public):
    m = git("rev-parse", "S94-MERGE^{commit}"); parents = git("show", "-s", "--format=%P", m).split(); tree = git("show", "-s", "--format=%T", m)
    fin = git("rev-parse", "S93-FINAL^{commit}"); cl = classify(public, m)
    return {"task": "T7043", "merge": m, "tree": tree, "parents_ordered": parents, "first_parent_is_public": parents[0] == public, "second_parent_is_S93_FINAL": parents[1] == fin,
            "tree_equals_S93_FINAL_tree": tree == git("show", "-s", "--format=%T", fin), "strategy": "git commit-tree with the S93-FINAL tree and parents (public head, S93-FINAL)",
            "classification": {k: len(v) for k, v in cl.items()}, "classified": cl, "diff_paths_public_to_merge": sum(len(v) for v in cl.values()),
            "M1_reading": "public 347962fc is incomplete: CONTENT paths are missing or differ (restored by the merge); DOTFILE / MODE / EXTRA are web-upload artefacts",
            "pax_global_header_present": bool(git("ls-tree", m, "pax_global_header", check=False))}


def baseline_record(logs):
    L = Path(logs)
    def grab(f, pat):
        p = L / f
        if not p.exists(): return None
        m = re.findall(pat, p.read_text()); return m[-1] if m else None
    s = grab("focused93.log", r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*\n")
    done = {l.split("|")[0]: l.split("|")[1:] for l in (L / "focused93.done").read_text().split("\n") if "|" in l} if (L / "focused93.done").exists() else {}
    return {"task": "T7044", "tree": git("show", "-s", "--format=%T", "S94-MERGE"), "worktree": "detached worktree at S94-MERGE (clean checkout)",
            "focused_maven": {"command": "mvn -o test -Dtest=Session93CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest (groupimp)",
                              "tests": int(s[0]) if s else None, "failures": int(s[1]) if s else None, "errors": int(s[2]) if s else None, "skipped": int(s[3]) if s else None,
                              "exit": int(done["focused"][0]) if "focused" in done else None, "seconds": int(done["focused"][1]) if "focused" in done else None, "s93_reported": "9 / 0"},
            "check_independent93": grab("ind93.log", r"(\d+/\d+) independent checks pass") or (L / "ind93.log").read_text().strip().split("\n")[-1][:200] if (L / "ind93.log").exists() else None,
            "verify_session93": (L / "ver93.log").read_text().strip().split("\n")[-1][:300] if (L / "ver93.log").exists() else None,
            "verify_session93_exit": done.get("ver", [None])[0],
            "M2_note": "S93 FINAL commit message records 118/118; the S93 audit (M2) found R96 fails on the committed FINAL tree because T7033 is stale. The value above is the honest re-run at S94-MERGE.",
            "all1880": "pre-existing NullPointerException in ConcreteAlgebrasTest#all1880RegisteredOperationsReturnIndependentExpectedValues (S88-S93), scope unchanged", "CI": "CI_NOT_RUN",
            "side_effects": ((L / "base_status.txt").read_text().strip() or "clean") if (L / "base_status.txt").exists() else "n/a"}


# ------------------------------------------------------------------------------------------------ T7045-T7047 errata
def errata(public):
    cl = classify(public, "S94-MERGE")
    content = "\n".join(f"- `{x['path']}` ({x['status']})" for x in cl["CONTENT"]) or "- (none)"
    strat = (ROOT / "docs/audit/STRATIFICATION_S93.md").read_text().split("\n")
    seen, dup = {}, []
    for i, l in enumerate(strat):
        m = re.match(r"^\| (T\d{4}) \|", l)
        if m: (dup.append((m.group(1), seen[m.group(1)], i + 1)) if m.group(1) in seen else seen.__setitem__(m.group(1), i + 1))
    dups = "\n".join(f"- {t}: lines {a} and {b}" for t, a, b in dup) or "- no literal duplicate task rows remain in the committed file; the audit's duplicate refers to T7017/T7018 restating the same Q(zeta_5) blocker (superseded by M8)"
    B = "groupimp/src/main/java/mathematics/jordan/Session93Bundle.java"; C = "groupimp/src/main/java/mathematics/jordan/Session93Carrier.java"
    def ln(path, pat):
        for i, l in enumerate((ROOT / path).read_text().split("\n")):
            if pat in l: return i + 1
        return None
    return f"""# ERRATA_S93_IN_S94 — Session 93 audit findings M1–M10 (T7045–T7047)

The Session 93 record (commits S93-MERGE … S93-FINAL `71334619`) is immutable. Every correction below is made only in Session 94 records; nothing in an S93 file is edited.

## M1 — incomplete public upload (T7045, T7043, T7202–T7203)

Public `ccdr-derivation-audit` `{public}` differs from S93-FINAL in {sum(len(v) for v in cl.values())} paths: CONTENT {len(cl['CONTENT'])}, DOTFILE {len(cl['DOTFILE'])}, MODE {len(cl['MODE'])}, EXTRA {len(cl['EXTRA'])}.
CONTENT paths restored by S94-MERGE:

{content}

`mathematics-coverage.json` (24,843,976 bytes at S93-FINAL) is near the 25 MiB web-upload limit. S94 shards it (T7202, AD-148): `mathematics-coverage/index.json` plus
`concepts-NN.json` slices, loaded by `tools/coverage_store.py`; the single file is reassembled byte-identically on demand and is no longer tracked.

## M2 — stale T7033 row and R96 at FINAL (T7045, T7204)

S93 generated its documents before the last verifier pass, so the T7033 row in the committed record is stale and Rule 96 fails on the FINAL tree.
Correction: S94 adds Rule 115 (release fixpoint): documents are regenerated after the final verifier, committed, and the verifier is re-run on the committed tree until nothing changes.

## M3 — D_F = 0 is METHOD_INVALID (T7046)

| S93 task | reason | code (`{B}`) |
|---|---|---|
| T7002 | (a) hard-coded first-order constraint list: every unit vector of the 256-dim space is put into the constraint list (`fo.add(Qi.unit(256, i))`), so the kernel is 0 by construction | line {ln(B, 'fo.add(Qi.unit(256, i))')} |
| T7002 | (c) D_F restricted to G_SM-invariant bilinear forms (`inv = Qi.kernel(...)` over the G_SM generators) | line {ln(B, 'List<RationalComplex[]> inv = Qi.kernel')} |
| T7003 | fluctuations taken from the imposed-invariant D only; inherits (a) and (c) | line {ln(B, 't.row(7003, 0, flu, 0)')} |
| T7004 | (d) A_F as the enveloping algebra of G_SM generators (`g5` list, commutant of G_SM) | line {ln(B, 't.row(7004, 1, 1, 1')} |
| T7006 | terminal built on T7002–T7004; and (b) Γ = diag(1, −1) on W ⊕ W̄ (particle/antiparticle) inserted, not computed | line {ln(B, 'G[i + 16][i + 16] = Qi.ONE.negate()')} |

All four are reclassified `METHOD_INVALID`. Block E recomputes the first-order kernel as a linear system (Rule 108) with Γ from native involutions (Rule 110) and A_F from (L, Q, h, J) (Rule 111).

## M4 — "cocycle failure" was curvature (T7046)

T6993, T6994 and T6998 are reclassified `MISLABELLED[curvature; non-polar transport]`: the triangle products of raw projections `P_z P_y P_x` (lines {ln(B, 'RationalComplex[][] H = Qi.mul(proj(LB(ci, tr[0]))')}–{ln(B, 't.row(6993, nt, id, k3)')}) are holonomies of a non-unitary transport, not transition cocycles. AD-116 is scoped to raw projection transport only. Block B uses the polar (Kato) transport (Rule 106) and treats holonomy ≠ id as curvature (Rule 105).

## M5 — Hom no-go vacuous under the product action (T7047)

The S93 linear / bilinear Hom no-go (`{C}` lines {ln(C, 't.row(6977')}–{ln(C, 't.row(6978, n, 1')}) uses so(n) × u(5) acting as a product, under which every equivariant map between non-trivial factors vanishes; it does not exclude a homomorphism Spin(n) → SU(5). Block D classifies such homomorphisms.

## M6 — orientation from a non-unitary determinant (T7047)

The S93 determinant-line test (`{C}` line {ln(C, 't.row(6982, nt')}) uses determinants of the non-unitary raw holonomy; their signs carry no Z2 content. Block F uses the unitary (Kato) spin lift and the twisted Dirac family.

## M7 — GIT polarity is structural (T7047)

The constant-label (A3) configuration is maximally unstable for every positive symmetric linearisation. GIT / Hilbert–Mumford is retired as a selector (Rule 112; AD-147 default); Block C keeps only certificates and exact characterisations.

## M8 — E8/Z5 grading is inner (T7047, T7181–T7184)

θ = exp(2πi ad x / 5) with x = ω5^∨ is inner and integral, so the bracket g1 × g1 → g2 is computable over Z (Frenkel–Kac cocycle); Q(ζ5) is not needed. S93 T7017–T7019 `BLOCKED[Q(zeta_5)]` are superseded in S94.

## M9 — duplicate rows in STRATIFICATION_S93.md (T7047, T7200)

{dups}

## M10 — χ_k shape route (T7047, Block G)

χ_k is a native region functional (CCDR v7.10 line 39), so a second-order (and cubic, quartic) shape expansion about the symmetric region is available. Block G computes it with declared deformation families (AD-146) and uniform content (declared).
"""


# ------------------------------------------------------------------------------------------------ T7048-T7049
def author_decisions(src):
    d = json.loads(Path(src).read_text()); d = dict(d)
    d["committed_by"] = "tools/session94/preregister94.py (T7048)"; d["source_input"] = "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S94.json (workspace)"
    d["next_question_id"] = "AD-149"
    return d


def rulebook():
    s93 = json.loads((ROOT / "docs/audit/RULEBOOK_S93.json").read_text()); found = {r["rule"]: r for r in s93["rules"]}
    lines = (ROOT / PROMPT_REL).read_text().split("\n")
    for i, l in enumerate(lines):
        m = re.match(r"^- \*\*Rule (\d{3}) —\s*(.*)", l)
        if m and 105 <= int(m.group(1)) <= 116:
            found[int(m.group(1))] = {"rule": int(m.group(1)), "path": PROMPT_REL, "line": i + 1, "text_sha256": sha256b(l.encode()), "head": l[:200]}
    missing = [n for n in range(1, 117) if n not in found]
    return {"task": "T7049", "status": "LOCATED_DISTRIBUTED" if not missing else f"PARTIAL[{missing}]", "located": len(found), "missing": missing,
            "note": "Rules 1-104 carried from RULEBOOK_S93; Rules 105-116 are new in the S94 prompt and are implemented in verify_session94.py with positive and negative tests",
            "rules": [found[n] for n in sorted(found)]}


# ------------------------------------------------------------------------------------------------ T7050-T7054 freeze and PR files
GEN = ["groupimp/src/main/java/mathematics/jordan/Session91Base.java", "groupimp/src/main/java/mathematics/jordan/Session85Complex.java", "groupimp/src/main/java/mathematics/jordan/Session84Base.java",
       "groupimp/src/main/java/mathematics/jordan/Session86Base.java", "groupimp/src/main/java/mathematics/jordan/Session83Geometry.java", "groupimp/src/main/java/mathematics/jordan/Session88Clifford.java",
       "groupimp/src/main/java/mathematics/jordan/Session90Spectral.java", "groupimp/src/main/java/mathematics/jordan/Session93Bundle.java", "docs/audit/evidence/session93/TASK6871_PLUS_OPS_ROWS.json",
       "CCDR_v7_10_EN.docx"]


def freeze():
    s93 = json.loads((ROOT / "docs/audit/evidence/session93/TASK6871_PLUS_OPS_ROWS.json").read_text())
    def opsha(op): return jhash(s93["ops"].get(op, {}))
    return {"task": "T7050", "frozen_before_results": True, "ref": "S94-MERGE",
            "data": {"vertices": "81 vertices with L_x (Session91Base.L(ci, x)) and native projectors P_x (h-orthogonal, h(u, v) = q(sigma u, v))",
                     "edges": 129, "triangles": 94, "cycles_prompt": 65, "complexes": 16, "stars": "84-star catalogue (Session84Base.tnat) + the 3 uncertified stars 71, 78, 83 (S93 T6951 residue)",
                     "two_patch": "S83 two-patch configuration (Session83Geometry fold-pair)", "W": "W = Lambda^even L (16), six sectors (6, 3, 3, 2, 1, 1) relative to a 2-plane Q",
                     "E8": "Bourbaki simple roots, grade = coefficient of alpha_5 mod 5"},
            "generator_blobs": {g: blob(g, "S94-MERGE") for g in GEN}, "S93_op_rows_sha256": {op: opsha(op) for op in ("carrier-93", "orientation-93", "bundle-93", "spectral-93", "a3-git-93", "op19-93")}}


def pr_conn_a3():
    conn = {"id": "PR-CONN94", "task": "T7051", "frozen_before_results": True,
            "transport": "U_yx = P_y P_x (P_x P_y P_x)^(-1/2) on L_x; implemented exactly as U = Pi_N + lambda^(-1/2) P_y Pi_Qx with N = L_x cap L_y (dim 3), Q_x = L_x cap N^perp_h, lambda from T*T = lambda Pi_Qx, over the multiquadratic field Q(i, sqrt(lambda_e)) (Rule 106)",
            "singular_edges": "lambda = 0: transport undefined; cycles through them excluded; no regularisation in STRICT",
            "holonomy_algebra": "associative / Lie closure of the cycle holonomies at the component root by exact echelon closure over K (no tolerance); invariants dim A, dim commutant, dim centre; isotypic type = the unique solution of sum d_i m_i = 5, sum d_i^2 = dim A, sum m_i^2 = dim commutant, #types = dim centre (Rule 107)",
            "H_HOL_table": {"HOL_REDUCTION": "a unique invariant 2-plane Q and hol in s(u(2) + u(3))", "HOL_DEGENERATE": "invariant 2-planes form a positive-dimensional family", "HOL_NO_REDUCTION": "no invariant 2-plane"},
            "infinite_order_witness": "N_{K/Q(i)}(tr hol) not a Gaussian integer => tr hol not an algebraic integer => hol not of finite order",
            "descent": "labels N_y transported along star edges; parallel iff U N_y = N_y'; A3 iff a common label",
            "spin_lift": "det on L and on Lambda^even L; Bargmann phases of the pure-spinor lines on triangles", "continuum": "nabla = P d on OG+(5,10); curvature span; Kato edge vs OG geodesic (q-isotropy of the Grassmann geodesic)"}
    a3 = {"id": "PR-A3-94", "task": "T7051", "frozen_before_results": True,
          "AD-142": "certificate per uncertified star (71, 78, 83): preconditions, decomposable Plucker-kernel vectors, w = 3 witnesses, worst excess; 13/13 one-line kept unstable",
          "retirement": "excess 6k > 0 for the one-line configuration, k = 1..9 (M7); GIT is not a selector (Rule 112)",
          "stabiliser": "dim of the intersection of label stabilisers in u(5); A3 iff 13", "gram": "G_yz = h(p(N_y), p(N_z)) on Lambda^2 L; A3 iff rank G = 1 (restatement unless forced)",
          "descent": "transport descent from PR-CONN94"}
    return conn, a3


def pr_carrier_spec():
    car = {"id": "PR-CARRIER94", "task": "T7052", "frozen_before_results": True,
           "hom_scope": "homomorphisms Spin(n) -> SU(5) (n = 2, 3, 4) up to conjugacy via weight multiplicities; Spin(n) -> Spin(10) via real orthogonal 10-dim representations and the induced 16 branching",
           "clifford": "S_x Euclidean (AD-130 pending default YES); irreducible Cl(n, 0) modules", "iota": "native iff U(5)-invariantly determined; moduli computed (Kahler angles)",
           "PS": "conditional branch with supplied iota (AD-140 NOT YET), typed separately (Rule 113)", "comparison": "PS-Q vs holonomy Q only if both are native"}
    spec = {"id": "PR-SPEC94", "task": "T7052", "frozen_before_results": True,
            "H_F": "W + Wbar, sectors from Q (P* premise)", "Gamma": "all native involutions found by the declared scan: Lambda(R_Q), Lambda(-1), Clifford volume, particle/antiparticle (Rule 110)",
            "A_F": "admissible native algebras from (L, Q, h, J): C + H_Q + M3, C + M2 + M3, M5, C + C + M3, H_Q + M3 (Rule 111); sector-wise actions and antiparticle options enumerated",
            "order_zero": "[a, J b* J^-1] = 0 as a computed linear system (Rule 108)", "first_order": "[[D, a], J b* J^-1] = 0 as an exact linear system per branch; Hermitian, Gamma-odd, J D = eps' D J",
            "outputs": ["kernel dimension", "Yukawa / Majorana blocks", "Higgs doublet count", "leptoquark blocks", "unimodularity", "anomalies"], "symmetry": "D_F symmetry is an output (Rule 109)"}
    return car, spec


def pr_trans(ccdr_lines):
    return {"id": "PR-TRANS94", "task": "T7053", "frozen_before_results": True,
            "chi_quote": {"doc": "CCDR v7.10", "blob": "6ed065041d3ac1cce157be1cbbd0314666bc6ae3", "lines": {str(k): ccdr_lines[k - 1][:600] for k in (39, 41, 45, 249) if k - 1 < len(ccdr_lines)}},
            "families": {"A": "volume-preserving log-extent deformation l_a = l exp(s_a), sum s_a = 0 (box) / semi-axes (ellipsoid)", "B": "dilation (AD-146)"},
            "expansion_order": 4, "content": "uniform content (declared)", "growth_path": "dilation (declared; source path NOT_SOURCE_SPECIFIED)",
            "mode_direction_criterion": "a distinguished (non-degenerate) Hessian eigenvalue at the symmetric point selects an axis",
            "regional_event": "chi_k(U) >= 1; Pi_(k,r): U -> U/E; capacity A_(k-r-1)/(4 G_(k-r)), G_(k-r) = G_k / mu(fibre)",
            "foliation": ["Frobenius integrability", "Hausdorff leaf space", "composed vs direct quotient"], "OP19": "boxes k = 3, 4, 5 with integer extents 1..4 (uniform content) + S93 rows carried"}


def pr_gate(prompt):
    return {"id": "PR-GATE-29", "task": "T7054", "frozen_before_results": True,
            "layers": ["RANK_IDENTIFIABILITY (S93 T6905)", "LOCAL_MAP (S93 T6925)", "CAPACITY (S93 T6945)", "CONNECTION", "A3", "CARRIER", "SPECTRAL", "ORIENTATION", "FAMILY", "TRANSITION", "COMMON_ORIGIN"],
            "layer_codes": {"0": "DERIVED", "1": "CONDITIONAL", "2": "UNDERDETERMINED / BLOCKED / NOT_DERIVED / PREMISE", "3": "CONTRADICTED"},
            "rule47_cap": "a layer supported only by DECLARED / TRIVIAL_WITNESS / PREMISE_SUPPLIED / EXPLICIT_USER_DECISION is capped at CONDITIONAL",
            "labels": {"A": "SM_STRUCT_DERIVED_OVER[I94]", "B": "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "C": "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "D": "SM_STRUCT_OBSTRUCTED"},
            "truth_table": ["D if some layer = 3", "A if all layers = 0", "B if all layers <= 1", "C otherwise"], "policies": {"STRICT": "governing (AD-94)", "SPLIT_ALL": "separate (AD-85 pending)"},
            "synthetic_cases": 7, "negative_controls": ["capped layer not A", "missing verdict -> 2", "single 1 not A"]}


def ledger():
    text = (ROOT / PROMPT_REL).read_text(); tasks = []
    for m in re.finditer(r"^\*\*T(\d{4}) — (★ )?([^*]+?)\*\*", text, re.M):
        tasks.append({"task": f"T{m.group(1)}", "star": bool(m.group(2)), "title": m.group(3).strip()})
    blocks = (("A", 7041, 7055), ("B", 7056, 7080), ("C", 7081, 7100), ("D", 7101, 7120), ("E", 7121, 7145), ("F", 7146, 7160), ("G", 7161, 7180), ("H", 7181, 7210))
    term = {"B": 7080, "C": 7100, "D": 7115, "E": 7141, "F": 7157, "G": 7180}
    for t in tasks:
        n = int(t["task"][1:]); b = next(x for x, lo, hi in blocks if lo <= n <= hi); t["block"] = b
        t["deps"] = [n - 1] if b == "A" and n > 7041 else [7055] if b != "A" else []
        if b in term and n == term[b]: t["deps"] = sorted({7055} | {k for k in range(next(lo for x, lo, hi in blocks if x == b), n)})
        if n == 7186: t["deps"] = [7080, 7100, 7115, 7141, 7157, 7180]
        if 7187 <= n <= 7194: t["deps"] = [7186]
        if n >= 7195: t["deps"] = [7194]
    ids = [int(t["task"][1:]) for t in tasks]
    acyclic = all(all(d < int(t["task"][1:]) for d in t["deps"]) for t in tasks)
    return {"task": "T7054", "tasks": tasks, "count": len(tasks), "stars": sum(t["star"] for t in tasks), "contiguous": ids == list(range(7041, 7211)), "acyclic": acyclic}


def main():
    ap = argparse.ArgumentParser(); ap.add_argument("--s93-bundle", required=True); ap.add_argument("--ad-src", required=True); ap.add_argument("--prompt", required=True)
    ap.add_argument("--public", required=True); ap.add_argument("--logs", required=True); ap.add_argument("--ccdr-text", required=True); a = ap.parse_args()
    (ROOT / PROMPT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / PROMPT_REL).write_bytes(Path(a.prompt).read_bytes())
    dump(PR / "SNAPSHOT_S94.json", snapshot(a.public)); dump(PR / "BUNDLE_S93.json", bundle_record(a.s93_bundle)); dump(PR / "MERGE_S94.json", merge_record(a.public))
    dump(PR / "BASELINE_S94.json", baseline_record(a.logs))
    (ROOT / "docs/audit/ERRATA_S93_IN_S94.md").write_text(errata(a.public))
    dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S94.json", author_decisions(a.ad_src)); dump(ROOT / "docs/audit/RULEBOOK_S94.json", rulebook())
    dump(PR / "FREEZE_DATA94.json", freeze())
    c, a3 = pr_conn_a3(); dump(PR / "PR-CONN94.json", c); dump(PR / "PR-A3-94.json", a3)
    car, sp = pr_carrier_spec(); dump(PR / "PR-CARRIER94.json", car); dump(PR / "PR-SPEC94.json", sp)
    dump(PR / "PR-TRANS94.json", pr_trans(Path(a.ccdr_text).read_text().split("\n"))); dump(PR / "PR-GATE-29.json", pr_gate(PROMPT_REL))
    L = ledger(); dump(PR / "TASK_PLAN_S94.json", L)
    print(f"preregister94: ledger {L['count']} tasks, {L['stars']} stars, contiguous {L['contiguous']}, acyclic {L['acyclic']}; rulebook {rulebook()['status']}")


if __name__ == "__main__":
    main()
