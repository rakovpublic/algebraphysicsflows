"""Session 70 (T2961-T3130) generator: nine-path typed graph, gates, monotonicity, task records, audit documents and PATH_STATUS blocks.
Inputs: docs/audit/TASK2621_PLUS_TYPED_GRAPH.json (Session 68 export), tools/session70/records70.py, the Session 70 prompt task texts
(docs/audit/SESSION70_PROMPT_T2961-T3130.md), and docs/audit/evidence/session70/verify_session70.json when present.
Usage: python3 tools/session70/write_session70.py"""
import copy, hashlib, itertools, json, re, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(Path(__file__).resolve().parent))
from records70 import R, NG  # noqa: E402

DATE, HEAD, PARENT = "2026-12-16", "ad2461c8", "df5d735f"
HEAD_FULL = subprocess.run(["git", "rev-parse", "HEAD"], cwd=ROOT, capture_output=True, text=True).stdout.strip()
AUD = ROOT / "docs/audit"; EVD = AUD / "evidence/session70"; EVD.mkdir(parents=True, exist_ok=True)
CI = "CI_NOT_RUN \u2014 Co-Scientist cannot launch CI in this session."
ENUM = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"]
DECISIONS = {"X1a": "PROVISIONAL", "X3": "PROVISIONAL", "X4": "ADOPTED", "others": "NONE", "decided_by": "author", "date": "2026-12-15"}
def dump(p, obj): Path(p).parent.mkdir(parents=True, exist_ok=True); Path(p).write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n")

# =========================================================================================== typed graph
S68 = json.loads((AUD / "TASK2621_PLUS_TYPED_GRAPH.json").read_text())
base = {n["id"]: n for n in S68["nodes"]}
NEW = []
def N(i, kind="NODE", own="PROVED", regime="FINITE_EXACT", all_of=(), any_of=(), cont=(), scope="", tasks="", adoption="-", level="A"):
    path = i.split(".")[0] if not i.startswith(("SHARED", "COIN", "MAP", "X.")) else ("SHARED" if i.startswith("SHARED") else "COIN" if i.startswith("COIN") else "MAP" if i.startswith("MAP") else "X")
    if i.startswith("MAP.CDT_dynamics"): path = "P7"
    NEW.append(dict(id=i, path=path, layer=i.split(".")[1] if path in ("P1", "P7", "P8", "P9") and len(i.split(".")) > 2 else kind, regime=regime, kind=kind, own_claim=own,
                    grade="EXACT" if own == "PROVED" else own, all_of=list(all_of), any_of=[list(a) for a in any_of], continuum_required=list(cont), level=level,
                    source="Session 70 " + tasks, op="-", scope=scope, adoption=adoption))
# extensions X10-X13
for k in ("P7", "P8", "P9"): N("X.X10." + k, "EXT", "INPUT", "SCENARIO", scope="tripotent/frame selection on " + k, tasks="T2969", adoption="NONE", level="X")
N("X.X11", "EXT", "INPUT", "SCENARIO", scope="charge lattice / hypercharge normalisation (resolved natively: Z6, T3044; kept for audit)", tasks="T2969, T3044", adoption="NONE", level="X")
for k in ("P7", "P8", "P9"): N("X.X12." + k, "EXT", "INPUT", "SCENARIO", scope="SpatialDimensionBridge on " + k, tasks="T2969", adoption="NONE", level="X")
N("X.X13", "EXT", "INPUT", "SCENARIO", scope="H3(C) -> H3(O) embedding unit (P9)", tasks="T2969, T3109", adoption="NONE", level="X")
# P1 Block B/C/D
N("P1.L0.coupling_dictionary", all_of=["P1.L0.ensemble_stacked", "P1.L0.action_map"], scope="W = (zu)^-20 Q(I + u^-3 A)Q", tasks="T2976-T2977")
N("P1.L0.m2_compatibility_finite", all_of=["P1.L0.coupling_dictionary", "P1.L0.m1rep_positivity_finite"], scope="x = 1/4, u = 1.1 q_m, m <= 5 exact", tasks="T2978")
N("P1.L0.m2_trajectory_m67", own="NUMERICAL", regime="NUMERICAL_FINITE", scope="u*(6), u*(7) numerical", tasks="T2980")
N("P1.L0.entropy_window", all_of=["P1.L0.ensemble_stacked"], scope="mu in [10000/5189, 256/27]", tasks="T2981-T2982")
N("P1.L0.sector_parity", own="NO_GO_SCOPED", scope="no diagonal symmetry quotient removes the negative mode, m <= 6", tasks="T2983")
N("P1.L0.delta_inertia", own="NO_GO_SCOPED", scope="Delta acts by congruence on layered transfers", tasks="T2984")
N("P1.L2.product_ko_value", all_of=["P1.L2.product_ko"], regime="ALGEBRAIC", scope="KO 2 mod 8, signs (-,+,-)", tasks="T3012")
N("P1.L5.commutant_flux_anomaly", own="NO_GO_SCOPED", scope="no uniform anomaly-free commutant U(1) flux", tasks="T3026")
# SHARED (EJP algebra, path-neutral)
for i, own, sc, t in [("global_form", "PROVED", "(Spin(10) x U(1))/Z4", "T3041-T3043"), ("z6_native", "PROVED", "kernel Z6 from the weight lattice", "T3044"),
                      ("subtriple_m32", "PROVED", "colinear subtriple = M_{3,2}(C)", "T3045-T3046"), ("peirce0_higgs", "PROVED", "Peirce-0 = 10 = H + H~ + T + Tbar", "T3047, T3050"),
                      ("real_form_native", "UNDERDETERMINED", "native kappa not g''-compatible on A0", "T3048"), ("doublet_triplet", "OPEN", "doublet-triplet splitting", "T3049"),
                      ("chirality", "PROVED", "W complex (Hom(W,W*) = 1)", "T3051"), ("structure_group", "PROVED", "structure-group covariance", "T3053"),
                      ("freudenthal", "OPEN", "56-dim FTS", "T3054"), ("yukawa_so10", "PROVED", "unique so(10) Yukawa", "T3060"),
                      ("families_native", "NO_GO_SCOPED", "no three g''-isomorphic copies in the frame", "T3058")]:
    N("SHARED." + i, own=own, regime="ALGEBRAIC", scope=sc, tasks=t)
N("SHARED.anomaly_free", all_of=["SHARED.chirality"], regime="ALGEBRAIC", scope="Tr Y = Tr Y^3 = mixed = 0, Witten even", tasks="T3052")
# coincidence nodes: no outgoing edges, no evidential weight
N("COIN.sector_table", "COINCIDENCE", all_of=["SHARED.chirality", "P1.L2.internal_carrier"], regime="ALGEBRAIC", scope="16 = one SM generation + nu^c in both P1 and EJP", tasks="T3064", level="none")
N("COIN.higgs_doublets", "COINCIDENCE", all_of=["SHARED.peirce0_higgs", "P1.L4.higgs_fluctuations"], regime="ALGEBRAIC", scope="Higgs doublets in Peirce-0 and in Omega^1", tasks="T3064", level="none")
# MAP CDT dynamics -> P7
N("MAP.CDT_dynamics->P7", "MAP", all_of=["P1.L0.action_map", "X.X1a", "X.X3", "X.X4"], scope="imports the CDT ensemble only (no D0, Y, Majorana)", tasks="T3070")
# P7/P8/P9
spec = {"P7": dict(action="Wilson plaquette action", sel="T3072-T3075", tr="T3067-T3068", sp="T3077", t0="T3066"),
        "P8": dict(action="BD-type action", sel="T3093", tr="T3087-T3089", sp="T3096", t0="T3086"),
        "P9": dict(action="CFS-type spectral action", sel="T3108", tr="T3103-T3105", sp="T3111", t0="T3101")}
for k, s in spec.items():
    N(k + ".L0.carrier", scope="Albert-pair fibre / H3(O) carrier", tasks=s["t0"])
    N(k + ".L1.transport", all_of=[k + ".L0.carrier"], scope="structure-group transport (per link)" if k != "P9" else "F4-invariant spectral data", tasks=s["tr"])
    N(k + ".L1.gauge_covariance", all_of=[k + ".L1.transport"], scope="holonomy covariance / invariance", tasks=s["tr"])
    N(k + ".L0.action", all_of=[k + ".L0.carrier"], scope=s["action"], tasks=s["tr"])
    N(k + ".L2.selector_native", own="UNDERDETERMINED", scope="F4/S3-degenerate minimisers", tasks=s["sel"])
    N(k + ".L2.selector", all_of=[k + ".L0.action"], any_of=[[k + ".L2.selector_native"], ["X.X10." + k]], scope="selected tripotent", tasks=s["sel"])
    N(k + ".L2.spatial_native", own="UNDERDETERMINED", scope="no natural spatial map", tasks=s["sp"])
    N(k + ".L2.spatial", any_of=[[k + ".L2.spatial_native"], ["X.X12." + k]], scope="SpatialDimensionBridge", tasks=s["sp"])
    car = [k + ".L0.carrier"] + (["P9.L0.embedding"] if k == "P9" else [])
    N(k + ".L3.matter_W", all_of=car + [k + ".L2.selector", k + ".L1.transport", "SHARED.chirality"], scope="W at a selected vertex", tasks="T3081")
    N(k + ".L3.anomaly_free", all_of=[k + ".L3.matter_W", "SHARED.anomaly_free"], scope="anomaly-free W", tasks="T3117")
    N(k + ".L3.gauge_local", all_of=[k + ".L1.gauge_covariance", k + ".L2.selector", "SHARED.global_form"], scope="g'' local gauge via stabiliser", tasks="T3081")
    N(k + ".L4.higgs", all_of=car + [k + ".L2.selector", "SHARED.peirce0_higgs"], scope="Peirce-0 Higgs carrier", tasks="T3082")
    N(k + ".L4.one_doublet", all_of=[k + ".L4.higgs", "SHARED.real_form_native", "SHARED.doublet_triplet"], scope="one real doublet, split from triplets", tasks="T3048-T3049")
    N(k + ".L4.ewsb", own="OPEN", scope="EWSB", tasks="-")
    N(k + ".L5.families", any_of=[["SHARED.families_native"]], scope="three families", tasks="T3058")
    N(k + ".L6.yukawa", all_of=[k + ".L3.matter_W", k + ".L4.higgs", "SHARED.yukawa_so10"], scope="Yukawa structure", tasks="T3059-T3060")
    N(k + ".CONT.dynamics", own="OPEN", regime="CONTINUUM", scope="continuum / dynamics", tasks="-")
    N(k + ".L6.gauge_kinetic", regime="CONTINUUM", all_of=[k + ".L0.action", k + ".CONT.dynamics"], cont=[k + ".CONT.dynamics"], scope="gauge kinetic term", tasks="T3069")
    for g, deps, sc in [("N1", [k + ".L3.matter_W", k + ".L3.anomaly_free"], "chiral fermion carrier"), ("N2", [k + ".L3.gauge_local"], "gauge group"),
                        ("N3", [k + ".L5.families", k + ".L3.matter_W"], "three families"), ("N4", [k + ".L4.one_doublet", k + ".L4.ewsb"], "Higgs / EWSB"),
                        ("N5", [k + ".L6.yukawa"], "Yukawa"), ("N6", [k + ".L6.gauge_kinetic"], "gauge kinetic (continuum)")]:
        N(k + "." + g, "GATE", all_of=deps, regime="CONTINUUM" if g == "N6" else "FINITE_EXACT", scope=sc, tasks="T3116")
    N(k + ".LEVEL_A", "SINK", regime="CONTINUUM", all_of=[k + ".N1", k + ".N2", k + ".N3", k + ".N4", k + ".CONT.dynamics", k + ".L2.spatial"], scope="Level A", tasks="T3116")
N("P7.L1.kappa_reversal", all_of=["P7.L0.carrier"], scope="time reversal = kappa", tasks="T3071")
N("P7.L1.refinement_transport", all_of=["P7.L1.transport"], scope="transported refinement 0 defects", tasks="T3078")
N("P7.L2.async_rule", all_of=["P7.L0.carrier"], scope="order-independent local rule", tasks="T3079")
N("P7.L0.dynamics_import", all_of=["MAP.CDT_dynamics->P7"], scope="CDT ensemble on the P7 base", tasks="T3070")
N("P8.L1.summed_operator", own="NO_GO_SCOPED", scope="multi-link sums fail", tasks="T3087")
N("P8.L1.green_operator", own="NO_GO_SCOPED", scope="causal Green operator", tasks="T3090")
N("P8.MAP.cst_cdt", own="UNDERDETERMINED", scope="no CST->CDT map", tasks="T3097")
N("P8.L1.sprinkling_stats", own="NUMERICAL", regime="NUMERICAL_FINITE", scope="2D sprinklings", tasks="T3095")
N("P9.L0.embedding_native", own="UNDERDETERMINED", scope="unit not fixed by action (G2)", tasks="T3109")
N("P9.L0.embedding", any_of=[["P9.L0.embedding_native"], ["X.X13"]], scope="H3(C) in H3(O)", tasks="T3109")
N("P9.L1.euler_lagrange", all_of=["P9.L0.action"], scope="EL residual 0", tasks="T3105")
N("P9.L2.minimisers_small", all_of=["P9.L0.action"], scope="N <= 4 exact", tasks="T3106")
N("P9.L2.minimisers_n6", own="NUMERICAL", regime="NUMERICAL_FINITE", scope="N = 6 numerical", tasks="T3106")
# the P7 Level-A sink needs the imported CDT ensemble (MAP carrying X1a/X3/X4)
for n in NEW:
    if n["id"] == "P7.LEVEL_A": n["all_of"].append("P7.L0.dynamics_import")
nodes = copy.deepcopy(base)
for n in NEW: assert n["id"] not in nodes, n["id"]; nodes[n["id"]] = n
for n in nodes.values():
    for d in n["all_of"] + [x for a in n["any_of"] for x in a]: assert d in nodes, (n["id"], d)

OWN = {"NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"}
def prop(E):
    st = {}
    def get(i):
        if i in st: return st[i]
        nd = nodes[i]; own = nd["own_claim"]
        if own == "INPUT":
            r = ("CONDITIONAL", frozenset([i[2:] + ":" + (nd["adoption"] if nd["adoption"] != "NONE" else "SCENARIO")])) if i in E else ("OPEN", frozenset())
        elif own in OWN: r = (own, frozenset())
        else:
            def sup(d):
                m = nodes[d]
                if d in nd["continuum_required"] and m["regime"] != "CONTINUUM": return (2, None)
                s, c = get(d); return (0, c) if s in ("DERIVED", "CONDITIONAL") else (1, None) if s == "NUMERICAL" else (2, None)
            def br(ds):
                o = [sup(d) for d in ds]; w = max([x[0] for x in o], default=0); return (w, frozenset().union(*[x[1] for x in o]) if w == 0 and o else frozenset())
            w, c = br(nd["all_of"])
            if nd["any_of"]:
                b = min((br(a) for a in nd["any_of"]), key=lambda t: (t[0], len(t[1]), ",".join(sorted(t[1]))))
                w = max(w, b[0]); c = c | b[1] if w == 0 else frozenset()
            r = ("BLOCKED", frozenset()) if w == 2 else ("NUMERICAL", frozenset()) if w == 1 else (("DERIVED", frozenset()) if not c else ("CONDITIONAL", c))
        st[i] = r; return r
    for i in nodes: get(i)
    return st
EXT = sorted(i for i, n in nodes.items() if n["kind"] == "EXT")
AUTHOR = {i for i in EXT if nodes[i]["adoption"] not in ("NONE", "-")}
assert AUTHOR == {"X.X1a", "X.X3", "X.X4"}
SA, SX, S0 = prop(AUTHOR), prop(set(EXT)), prop(set())
# S68 nodes must keep their S68 statuses (Session 70 adds nodes; it does not rewire S68 nodes)
s68_same = all(SA[i][0] == base[i]["status_author"] and SX[i][0] == base[i]["status_all_extensions"] for i in base)
for i, n in nodes.items():
    n["status_author"], n["n_conditions_author"] = SA[i][0], len(SA[i][1]); n["conditions_author"] = sorted(SA[i][1])
    n["status_all_extensions"], n["n_conditions_all_extensions"] = SX[i][0], len(SX[i][1])
GATES = sorted(i for i, n in nodes.items() if n["kind"] == "GATE"); SINKS = sorted(i for i, n in nodes.items() if n["kind"] == "SINK")
assert len(GATES) == 54, len(GATES)
# monotonicity (certified reduction)
RANK = {"OPEN": 0, "BLOCKED": 0, "NUMERICAL": 1, "CONDITIONAL": 2, "DERIVED": 2}
def cone(e):
    out, todo = set(), [e]
    while todo:
        x = todo.pop()
        for i, n in nodes.items():
            if i not in out and (x in n["all_of"] or any(x in a for a in n["any_of"])): out.add(i); todo.append(i)
    return out
P79 = {i for i, n in nodes.items() if n["path"] in ("P7", "P8", "P9")}
MON = [e for e in EXT if cone(e) & P79]
OTHER = [e for e in EXT if e not in MON]
disjoint = all(not (cone(e) & P79) for e in OTHER)
viol, nchecks = 0, 0
for fixed in (AUTHOR & set(OTHER), set(OTHER)):
    cache = {}
    for bits in range(1 << len(MON)):
        S = {MON[j] for j in range(len(MON)) if bits >> j & 1} | fixed; cache[bits] = {i: RANK.get(s[0], -1) for i, s in prop(S).items()}
    for bits in range(1 << len(MON)):
        for j in range(len(MON)):
            if not bits >> j & 1:
                a, b = cache[bits], cache[bits | 1 << j]; nchecks += 1
                viol += sum(1 for i in nodes if a[i] >= 0 and b[i] < a[i])
# single-extension changes from the author state and repair sets for P7-P9 sinks
single = {}
for e in EXT:
    if e in AUTHOR: continue
    st = prop(AUTHOR | {e}); single[e[2:]] = sorted(i for i in nodes if st[i][0] != SA[i][0])
def blockers(i, st, seen=None):
    seen = set() if seen is None else seen
    if i in seen: return set()
    seen.add(i); n = nodes[i]
    if st[i][0] in ("DERIVED", "CONDITIONAL"): return set()
    if n["own_claim"] != "PROVED": return {i}
    out = set()
    for d in n["all_of"]: out |= blockers(d, st, seen)
    if n["any_of"]:
        opts = [set().union(*[blockers(d, st, set(seen)) for d in a]) for a in n["any_of"]]
        out |= min(opts, key=len)
    if n["continuum_required"]: out |= {d for d in n["continuum_required"] if nodes[d]["regime"] != "CONTINUUM"}
    return out
repair = {s: sorted(blockers(s, SX)) for s in SINKS}
gate_tab = {g: dict(path=nodes[g]["path"], scope=nodes[g]["scope"], author=SA[g][0], all_extensions=SX[g][0], conditions_all=sorted(SX[g][1]),
                    blocking_author=sorted(blockers(g, SA))) for g in GATES}
CA, CX = Counter(SA[i][0] for i in nodes), Counter(SX[i][0] for i in nodes)
nedges = sum(len(n["all_of"]) + sum(len(a) for a in n["any_of"]) for n in nodes.values())
kinds = Counter(n["kind"] for n in nodes.values())
TG = {"session": 70, "tasks": "T2961-T3130", "generator": "tools/session70/write_session70.py", "basis": "docs/audit/TASK2621_PLUS_TYPED_GRAPH.json (Session 68: 203 nodes, 259 edges)",
      "n_nodes": len(nodes), "n_edges": nedges, "delta_vs_session68": {"nodes": len(nodes) - len(base), "edges": nedges - 259}, "kinds": dict(kinds),
      "extensions": EXT, "author_decisions": DECISIONS, "author_approved": False, "status_semantics": S68["status_semantics"] + " COINCIDENCE nodes have no outgoing edges.",
      "session68_nodes_unchanged": s68_same, "counts_author_state": dict(CA), "counts_all_extensions": dict(CX),
      "gates": gate_tab, "gates_derived_author": sum(1 for g in GATES if SA[g][0] == "DERIVED"), "gates_total": 54,
      "monotonicity": {"method": "certified reduction: exhaustive over subsets of the extensions whose cone meets P7-P9, other extensions fixed (author state; all on)",
                       "exhaustive_extensions": [e[2:] for e in MON], "subsets_per_base": 1 << len(MON), "other_extensions_cones_disjoint_from_P7_P9": disjoint,
                       "edge_checks": nchecks, "violations": viol},
      "single_extension_changes_from_author_state": {k: len(v) for k, v in single.items()}, "single_extension_changed_nodes": single,
      "minimum_blocker_sets_all_extensions": repair, "SM": "NOT_DERIVED", "SM_gates_derived": 0, "SM_gates_total": 54,
      "nodes": [nodes[i] for i in nodes]}
dump(AUD / "TASK2961_PLUS_TYPED_GRAPH.json", TG)
sch = json.loads((AUD / "TASK2621_PLUS_TYPED_GRAPH.schema.json").read_text()); sch["title"] = "TASK2961_PLUS_TYPED_GRAPH"; sch["properties"]["session"] = {"const": 70}
it = sch["properties"]["nodes"]["items"]["properties"]; it["kind"]["enum"] = ["NODE", "MAP", "EXT", "GATE", "SINK", "COINCIDENCE"]
dump(AUD / "TASK2961_PLUS_TYPED_GRAPH.schema.json", sch)
# schema self-check (enums)
for n in nodes.values():
    for f in ("kind", "regime", "own_claim", "adoption", "status_author", "status_all_extensions"): assert n[f] in it[f]["enum"], (n["id"], f, n[f])
PD = {"session": 70, "proof_dependencies": {i: {"all_of": n["all_of"], "any_of": n["any_of"], "continuum_required": n["continuum_required"]} for i, n in nodes.items() if n["id"] not in base}}
dump(AUD / "TASK2961_PLUS_PROOF_DEPENDENCIES.json", PD)

codes = ["DERIVED", "CONDITIONAL", "NUMERICAL", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
def cnt(c): return ", ".join("%s %d" % (k, c[k]) for k in codes if c[k])
md = ["# TASK2961+ typed graph (Session 70)", "", "Generated by `tools/session70/write_session70.py` from the Session 68 export plus the Session 69/70 records. %d nodes, %d edges (S68: 203 / 259)." % (len(nodes), nedges),
      "", "Kinds: " + ", ".join("%s %d" % kv for kv in sorted(kinds.items())) + ".", "", "Author state (X1a PROVISIONAL, X3 PROVISIONAL, X4 ADOPTED, others NONE): " + cnt(CA) + ".",
      "All-extensions counterfactual: " + cnt(CX) + ".", "", "Session 68 nodes keep their Session 68 statuses: %s." % s68_same,
      "", "Monotonicity: %d edge checks over 2^%d subsets x 2 bases, %d violations; extensions outside the exhaustive set have cones disjoint from P7-P9: %s." % (nchecks, len(MON), viol, disjoint),
      "", "## Gates (54)", "", "| Gate | Scope | Author | All extensions | Blocking nodes (author) |", "|---|---|---|---|---|"]
for g in GATES: md.append("| %s | %s | %s | %s | %s |" % (g, nodes[g]["scope"], SA[g][0], SX[g][0], ", ".join(gate_tab[g]["blocking_author"][:6]) + (" ..." if len(gate_tab[g]["blocking_author"]) > 6 else "")))
md += ["", "## Level-A blocker sets in the all-extensions counterfactual", ""] + ["- **%s**: %s" % (s, ", ".join(v)) for s, v in repair.items()]
md += ["", "## Session 70 nodes", "", "| Node | Kind | Own claim | Author | All ext. | Scope | Tasks |", "|---|---|---|---|---|---|---|"]
for n in NEW: md.append("| %s | %s | %s | %s | %s | %s | %s |" % (n["id"], n["kind"], n["own_claim"], n["status_author"], n["status_all_extensions"], n["scope"], n["source"].replace("Session 70 ", "")))
(AUD / "TASK2961_PLUS_TYPED_GRAPH.md").write_text("\n".join(md) + "\n")

# =========================================================================================== task records
PROMPT = (AUD / "SESSION70_PROMPT_T2961-T3130.md").read_text()
texts = {int(m.group(1)): m.group(2).strip() for m in re.finditer(r"\*\*T(\d{4})\.\*\*\s*(.*?)(?=\n\s*[-*]?\s*\*\*T\d{4}\.\*\*|\n#|\Z)", PROMPT, re.S)}
def block(t):
    for b, lo, hi in [("A", 2961, 2975), ("B", 2976, 3000), ("C", 3001, 3025), ("D", 3026, 3040), ("E", 3041, 3065), ("F", 3066, 3085), ("G", 3086, 3100), ("H", 3101, 3115), ("I", 3116, 3130)]:
        if lo <= t <= hi: return b
VER = None
vp = EVD / "verify_session70.json"
if vp.exists(): VER = json.loads(vp.read_text())
tasks = []
for t in range(2961, 3131):
    x = R[t]; tt = texts.get(t, "")
    title = re.split(r"(?<=[.;:])\s", tt, maxsplit=1)[0][:160] if tt else ""
    tasks.append({"id": "T%d" % t, "block": block(t), "title": title, "task_text": tt, "classification": x["classification"],
                  "no_go_sublabel": x["sub"], "no_go_scope": x["scope"], "conditional_on": x["cond"],
                  "regime": x["regime"] or ("FINITE_EXACT" if x["classification"] in ("PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "NO_GO", "FALSIFIED") else
                                            "NUMERICAL" if x["classification"] == "NUMERICAL" else "-"),
                  "level": "A" if block(t) not in ("A", "I") else "META", "path": x["path"], "statement": x["statement"], "source_operation": x["source_operation"],
                  "test_evidence": ("groupimp/src/test/java/mathematics/jordan/Session70CriticalDerivationTest.java#" + x["test"]) if x["test"] else None,
                  "independent_verification": ("tools/session70/verify_session70.py checks " + ", ".join(map(str, x["ver"]))) if x["ver"] else None})
missing_text = [x["id"] for x in tasks if not x["task_text"]]
for x in tasks:
    assert x["classification"] in ENUM
    assert (x["classification"] == "NO_GO") == (x["no_go_sublabel"] is not None), x["id"]
    if x["classification"] == "NO_GO": assert x["no_go_scope"], x["id"]
    if x["classification"] == "CONDITIONAL": assert x["conditional_on"], x["id"]
SC = Counter(x["classification"] for x in tasks); BC = Counter(x["block"] for x in tasks); PCn = Counter(x["path"] for x in tasks)
REC = {"session": 70, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": "ad2461c8f", "input_parent": "df5d735f", "SM": "NOT_DERIVED", "gates_passed": "0/54",
       "author_decisions": DECISIONS, "author_approved": False, "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "next_task": "T3131", "enum": ENUM,
       "no_go_sublabels": ["UNDERDETERMINED", "NO_GO_SCOPED"], "status_counts": dict(SC), "block_counts": dict(BC), "path_counts": dict(PCn),
       "prompt_source": "docs/audit/SESSION70_PROMPT_T2961-T3130.md", "task_text_missing": missing_text, "tasks": tasks}
dump(ROOT / "TASK2961_PLUS_TASK_RECORDS.json", REC)

BLOCK = {"session": 70, "blockers": [
    {"id": "B70-1", "tasks": ["T2980"], "reason": "exact u*(6), u*(7): exact rational LDL on 174/969 states exceeded the 10-minute budget", "next": "modular / interval Cholesky certificate"},
    {"id": "B70-2", "tasks": ["T3001-T3023"], "reason": "Block C not executed: S63 Q(sqrt5, sqrt13) spinor transport and product-triple stack not loaded within budget", "next": "T3001"},
    {"id": "B70-3", "tasks": ["T3027-T3039"], "reason": "Block D not executed (priority)", "next": "T3027"},
    {"id": "B70-4", "tasks": ["T2966"], "reason": "S66 lambda_1 run configuration not recorded in repository docs", "next": "re-run S66 and S68 lambda_1 on one stored mesh"},
    {"id": "B70-5", "tasks": ["T3073", "T3093", "T3108"], "reason": "F4/S3-invariant actions cannot select a frame (structural)", "next": "a non-invariant but path-native selector or a no-go for all native data"}]}
dump(ROOT / "BLOCKER_REGISTER.json", BLOCK)
FALS = {"session": 70, "falsifications": [
    {"id": "F70-1", "task": "T2979", "falsifies": "T2649 restatement 'convergence needs kappa4 > ln mu' (S68)", "evidence": "coupling dictionary: the entropic bound constrains x = e^(kappa0/2 - 6 kappa4), not u = e^-kappa4; the S67 J1 statement kappa4 < -ln u*(m) is correct",
     "operation": "CCDRFinitePath.coupling-dictionary-70 / m2-decision-70"}],
    "carried": ["F69 T2844 (literal Albert formula, 1512/10206)", "F69 T2863 (literal column reading, 100,800 / 245,952)"],
    "notes": [{"id": "C11", "task": "T2973", "note": "paper arXiv:2607.10833v1 assigns Z4 (eqs. 70, 77) and Z2 (eq. 73) to the same group; the computation certifies Z4. Recorded as a source inconsistency, not a CCDR falsification."}]}
dump(ROOT / "FALSIFICATIONS.json", FALS)

# =========================================================================================== extension register v5 and audit docs
XR = json.loads((AUD / "TASK2621_PLUS_EXTENSION_REGISTER.json").read_text())
XR.update({"schema": "extension_register_v5", "session": 70, "date": DATE, "basis_head": "ad2461c8"})
newx = []
for k in ("P7", "P8", "P9"):
    newx.append({"id": "X10." + k, "graph_node": "X.X10." + k, "candidate_content": "explicit tripotent / frame selection on " + k, "logical_need": "UNDERDETERMINED: F4/S3-invariant actions have degenerate minimisers",
                 "adoption_state": "NONE", "evidence": [spec[k]["sel"]], "native_attack": spec[k]["sel"], "session70_outcome": "UNDERDETERMINED", "scope": k})
newx.append({"id": "X11", "graph_node": "X.X11", "candidate_content": "charge lattice / hypercharge normalisation", "logical_need": "resolved natively: faithful charges from the weight lattice give Z6 (T3044)",
             "adoption_state": "NONE", "native_resolution": "NATIVE_RESOLUTION (T3044); no node depends on X11", "evidence": ["T3041-T3044"], "session70_outcome": "RESOLVED_NATIVELY", "scope": "SHARED"})
for k in ("P7", "P8", "P9"):
    newx.append({"id": "X12." + k, "graph_node": "X.X12." + k, "candidate_content": "SpatialDimensionBridge (carrier, structure-preserving map, naturality) on " + k,
                 "logical_need": "UNDERDETERMINED per section 0.6", "adoption_state": "NONE", "evidence": [spec[k]["sp"]], "native_attack": spec[k]["sp"], "session70_outcome": "UNDERDETERMINED", "scope": k})
newx.append({"id": "X13", "graph_node": "X.X13", "candidate_content": "unit of the H3(C) -> H3(O) embedding", "logical_need": "UNDERDETERMINED: G2 transitive on the unit S^6 and action-preserving",
             "adoption_state": "NONE", "evidence": ["T3109"], "native_attack": "T3109", "session70_outcome": "UNDERDETERMINED", "scope": "P9"})
XR["extensions"] = [e for e in XR["extensions"] if not e["id"].startswith(("X10", "X11", "X12", "X13"))] + newx
XR["session70_note"] = "Adoption states unchanged (X1a PROVISIONAL, X3 PROVISIONAL, X4 ADOPTED, others NONE). X10-X13 added with state NONE."
XR["single_extension_change_sizes_session70"] = TG["single_extension_changes_from_author_state"]
dump(AUD / "TASK2961_PLUS_EXTENSION_REGISTER.json", XR)

ADP = ["# Author Decision Packet v3 (Session 70)", "", "No adoption state was changed by Co-Scientist. Author state: X1a PROVISIONAL, X3 PROVISIONAL, X4 ADOPTED, all others NONE.", "",
       "| Extension | State | Content | Session 70 native attack | Outcome | Nodes changed if enabled alone |", "|---|---|---|---|---|---|"]
ATT = {"X1b": "-", "X2": "T2997 (scenario invariance)", "X5": "T3001 (not executed)", "X6": "T3004-T3006 (not executed)", "X7a": "T3008 (not executed)", "X7b": "T3027-T3031 (not executed)",
       "X8": "T3026 (abelian flux no-go), T3058 (EJP frame no-go)", "X9": "T3034 (not executed)", "H1": "T3048 (EJP analogue: UNDERDETERMINED)", "H2": "-", "Y1": "T3060 (unique so(10) Yukawa; flavour not addressed)"}
for e in XR["extensions"]:
    st = e.get("adoption_state", "NONE")
    if st != "NONE": continue
    ADP.append("| %s | NONE | %s | %s | %s | %d |" % (e["id"], e["candidate_content"][:90], e.get("native_attack", ATT.get(e["id"], "-")), e.get("session70_outcome", "unchanged"), TG["single_extension_changes_from_author_state"].get(e["id"], 0)))
ADP += ["", "Decisions requested: (1) X10.P7/P8/P9 — either declare a selection boundary condition or accept that P7-P9 stop before matter content; (2) X13 — fix the embedding unit by convention (no physical content, G2-equivalent);",
        "(3) X12.* — supply an independent spatial carrier if a 3->2 claim is wanted; (4) X11 can be closed as natively resolved."]
(AUD / "TASK2961_PLUS_AUTHOR_DECISION_PACKET.md").write_text("\n".join(ADP) + "\n")

BASE = {"session": 70, "date": DATE, "branch": "ccdr-derivation-audit", "input_head": HEAD, "parent": PARENT, "grandparent": "1f01d25a", "tracked_files_at_input": 15782,
        "toolchain": {"java": "Temurin 17.0.21", "maven": "3.9.11", "offline_repo": True, "baseline_test_compile": "EXIT 0, 21.8 s"},
        "session68_counts": {"tasks": 170, "typed_graph": "203 nodes / 259 edges", "gates": "0/36"}, "session69_counts": {"tasks": 170, "records_normalised": 15},
        "pax_global_header": "tracked at input (9th recurrence); removed from index; .gitignore line kept",
        "audit_findings": {"C1": "M-2 dictionary missing -> T2976-T2979 (resolved: dictionary exact, F70-1)", "C2": "u*(7) -> T2980 NUMERICAL", "C3": "check 6b misnamed -> renamed (T2965)",
                           "C4": "selector degeneracy -> X10 UNDERDETERMINED", "C5": "lambda_1 discrepancy -> T2966 OPEN", "C6": "top-level NO_GO_SCOPED/UNDERDETERMINED in S69 records -> normalised (T2964)",
                           "C7": "typed graph six paths -> nine (T2967)", "C8": "global form -> Z4 certified (T3043)", "C9": "Z6 convention -> native (T3044)",
                           "C10": "Peirce-0 Higgs -> vector 10 (T3047)", "C11": "paper Z2/Z4 inconsistency confirmed verbatim (T2973)"},
        "adoption_states": DECISIONS, "new_extensions": ["X10.P7", "X10.P8", "X10.P9", "X11", "X12.P7", "X12.P8", "X12.P9", "X13"],
        "timing": {"test_budget_per_method_s": 600, "focused_invocation": "5:30 min"}}
dump(AUD / "TASK2961_PLUS_BASELINE.json", BASE)

SCN = {"session": 70, "states": {"author": {"extensions": sorted(e[2:] for e in AUTHOR), "counts": dict(CA), "gates_derived": 0},
                                 "all_extensions": {"counts": dict(CX), "gates_derived": sum(1 for g in GATES if SX[g][0] == "DERIVED"), "gates_conditional": sum(1 for g in GATES if SX[g][0] == "CONDITIONAL")},
                                 "none": {"counts": dict(Counter(S0[i][0] for i in nodes))}},
       "per_path_gates": {p: {g.split(".")[1]: (SA[g][0], SX[g][0]) for g in GATES if g.startswith(p + ".")} for p in ["P%d" % i for i in range(1, 10)]},
       "block_B_scenario_invariance": {"robust_across_X2": ["coupling dictionary", "positivity/convergence independence", "sector parity no-go", "Delta inertia no-go", "entropy window"],
                                       "depends_on_X2_representative": ["trajectory values q_m, u*(m)"]}}
dump(AUD / "TASK2961_PLUS_SCENARIO_MATRIX.json", SCN)

MR = """# TASK2961+ mathematical results (Session 70)

All statements are exact unless marked NUMERICAL. Operations are in the native catalogue (4131 operations, 144 builders).

## Block B — P1 measure and M-2 (finite)

1. **Coupling dictionary (T2976).** With y = e^(kappa0/2+3Delta), z = e^-(kappa4+Delta), u = e^-kappa4 the stacked layered weight is W = (zu)^-20 Q (I + u^-3 A) Q, Q = diag(x^n0), x = y z^3 u^3 = e^(kappa0/2 - 6 kappa4). Checked exactly on 16/35/104/449 closed configurations (m <= 4, T = 4).
2. **Independence (T2977).** inertia(W) = inertia(I + u^-3 A) (Sylvester); the Jacobian of (ln u, ln x) in (kappa0, kappa4) is 1/2. Positivity is a condition on kappa4, convergence a condition on x.
3. **M-2 finite compatibility (T2978).** u_m = 1.1 q_m, x = 1/4, with certified q_m = 0.346682, 0.555911, 0.8466, 1.228157, 1.626002 (m = 1..5). NUMERICAL: u*(6) = 1.966898, u*(7) = 2.214534 (lambda_max(A_7) = 10.86043).
4. **F70-1 (T2979).** S67 J1 (kappa4 < -ln u*(m)) is correct; the S68 restatement "convergence needs kappa4 > ln mu" (T2649) is falsified.
5. **Entropy window (T2981-T2982).** Per-n0 classes 1,1,1,3,7,30,131,795 bounded by slot trees 1,5,30,200,1425,10626,81900,647280; caterpillar lower bound mu >= 10000/5189; mu in [1.927, 256/27].
6. **Sector parity (T2983).** S A S = -A, support graph connected (m <= 6): no diagonal symmetry quotient removes the negative mode (NO_GO_SCOPED).
7. **Delta (T2984).** Delta acts by congruence; cannot change inertia (NO_GO_SCOPED).
8. **Correlation length (T2985, NUMERICAL).** xi = 0.3607 at x = 1/4 for m = 4, 5, 6; <n0> = 5.00.

## Block C/D

- Product KO = 2 mod 8, signs (-,+,-) (T3012, PARTIALLY_PROVEN). Uniform commutant flux is anomalous for every non-zero multiple of F (T3026, NO_GO_SCOPED). Other C/D tasks not executed.

## Block E — shared exceptional algebra

- Cartan of so(10)+u(1): 40 roots, D5; W highest weight [1,0,0,0,0] (S+). Centre Z4; K0 = (Spin(10) x U(1))/Z4 (T3041-T3043). Faithful SM kernel Z6 from the weight lattice (T3044).
- 6-dim colinear subtriple = M_{3,2}(C) by classification (T3045-T3046).
- Albert 27 = 16_1 + 10_-2 + 1_4 (e6-traceless); Peirce-0 10 = (1,2)_-1/2 + (3,1)_-1/3 + (3bar,1)_1/3 + (1,2)_1/2 (T3047, T3050).
- Native kappa commutes with a 9-dim subalgebra of g'' only: real doublet count UNDERDETERMINED (T3048); Hom_g''(A0,A0) = 4, Hom_L = 1: doublet-triplet splitting OPEN (T3049).
- W chiral (Hom_g''(W, W*) = 1) and anomaly-free (T3051-T3052). Structure-group identities 0 failures (T3053).
- Invariant W x W x A0 trilinears: g'' 9, so(10) 1, k 0 (T3059-T3060). Frame Peirce-1/2 spaces span 24, overlaps 8: no three copies (T3058).

## Blocks F-H — P7, P8, P9

- P7: link transport U_s exact on all 14 edges of [3,2]; holonomy covariance and trace invariance; kappa = time reversal; transported refinement 0 defects (S69 midpoint 16); asynchronous rule order-independent; selector minimisers S3-invariant (3 at beta = -1, 108 at beta = +1 of 729).
- P8: per-link transport exact; summed operator at >= 2 past links fails (6 defects); interval restriction a morphism, averaging not (64); Green operator neither homomorphism nor derivation; BD selector degenerate (6 / 12 / 27 minimisers).
- P9: U_e f = tau e, CFS Lagrangian tau^2/2, F4-invariant; EL residual 0; minimisers N = 3 (0) and N = 4 (2/27) attain the bound; frames F4-conjugate; unit not fixed (G2).
"""
(AUD / "TASK2961_PLUS_MATHEMATICAL_RESULTS.md").write_text(MR)
GAP = ["# TASK2961+ gap register (Session 70)", "", "| Gap | Path | Tasks | State | Next |", "|---|---|---|---|---|",
       "| Exact u*(6), u*(7) | P1 | T2980 | NUMERICAL | modular/interval LDL |", "| Uniform-in-m M-2 (continuum) | P1 | T2978, T3000 | OPEN | growth of u*(m) vs a trajectory family |",
       "| X5 route (b) | P1 | T3001 | OPEN (not executed) | Q(sqrt5, sqrt13) spinor transport |", "| Block C fluctuations/X6/X7a/H1 | P1 | T3002-T3023 | OPEN (not executed) | after T3001 |",
       "| Block D families/radion/Y1 | P1 | T3027-T3039 | OPEN (not executed) | - |", "| lambda_1 reconciliation | P1 | T2966 | OPEN | stored mesh re-run |",
       "| Real-form doublet count | SHARED | T3048 | UNDERDETERMINED | native g''-compatible real structure or no-go |", "| Doublet-triplet splitting | SHARED | T3049 | OPEN | - |",
       "| Freudenthal 56 | SHARED | T3054 | OPEN | e7 action |", "| Families | SHARED/P1 | T3058, T3026 | NO_GO_SCOPED | triality constructions |",
       "| Selection X10.P7/P8/P9 | P7-P9 | T3073, T3093, T3108 | UNDERDETERMINED | non-invariant native selector or no-go |",
       "| Spatial bridge X12.* | P7-P9 | T3077, T3096, T3111 | UNDERDETERMINED | independent spatial carrier |", "| Embedding unit X13 | P9 | T3109 | UNDERDETERMINED | convention |",
       "| Continuum/dynamics nodes | P1-P9 | - | OPEN | - |"]
(AUD / "TASK2961_PLUS_GAP_REGISTER.md").write_text("\n".join(GAP) + "\n")
LB = {"session": 70, "level_B_predictions": [], "note": "No Level-B prediction is issued: 0/54 gates are DERIVED and SM is NOT_DERIVED. Session 70 produced no number intended for comparison with experiment; "
      "the M-2 trajectory values, xi and mu bounds are model-internal."}
dump(AUD / "TASK2961_PLUS_LEVEL_B_PREDICTIONS.json", LB)
(AUD / "TASK2961_PLUS_LEVEL_B_PREDICTIONS.md").write_text("# Level-B predictions (Session 70)\n\nNone. " + LB["note"] + "\n")

VS = {"session": 70, "ci": CI, "full_suites": "NOT_RUN_RESOURCE_LIMIT", "compile": "mvn -o -q -DskipTests compile/test-compile: EXIT 0",
      "focused_maven": {"command": "mvn -o -B -f groupimp/pom.xml -Dtest='Session70CriticalDerivationTest,JordanPairGenericExactTest,AlbertJordanPairExactTest,BiCayleyJordanPairExactTest,ExceptionalJordanTripleFlowTest,Session69CausalPathsTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' -Dsurefire.failIfNoSpecifiedTests=false test",
                        "tests": 33, "failures": 0, "errors": 0, "wall": "5:30 min", "session70_class": "6/6"},
      "catalogue": {"operations": 4131, "builders": 144, "new_operations": 14, "sync_native_catalog": "PASS", "coverage_check": "PASS"},
      "typed_graph": {"nodes": len(nodes), "edges": nedges, "gates": 54, "gates_derived_author": 0, "monotonicity_violations": viol, "session68_nodes_unchanged": s68_same},
      "verify_session70": ({"passed": VER.get("n_pass"), "total": VER.get("n_checks"), "seconds": VER.get("seconds"), "quick": VER.get("quick")} if VER else "see docs/audit/evidence/session70/verify_session70.json"),
      "records": {"tasks": 170, "status_counts": dict(SC)}}
dump(AUD / "TASK2961_PLUS_VERIFICATION_SUMMARY.json", VS)

# =========================================================================================== PATH_STATUS blocks
DIRS = {"P1": "CDT_DAO", "P2": "CST_DAO", "P3": "CFS_DAO", "P4": "CDT_TWOTIER", "P5": "CST_TWOTIER", "P6": "CFS_TWOTIER", "P7": "CDT_EJP", "P8": "CST_EJP", "P9": "CFS_EJP"}
BEG = "<!-- BEGIN SESSION70 TYPED-GRAPH STATUS (generated by tools/session70/write_session70.py; do not edit) -->"; END = "<!-- END SESSION70 TYPED-GRAPH STATUS -->"
for p, d in DIRS.items():
    f = ROOT / "docs/derivations" / d / "PATH_STATUS.md"; old = f.read_text() if f.exists() else "# " + p + "\n"
    pn = [n for n in nodes.values() if n["path"] == p]
    L = [BEG, "", "## Session 70 — typed graph status (T2961–T3130; input ad2461c8)", "",
         "Author state: " + cnt(Counter(n["status_author"] for n in pn)) + ". All-extensions counterfactual: " + cnt(Counter(n["status_all_extensions"] for n in pn)) + ".", "",
         "| Gate | Scope | Author | All extensions |", "|---|---|---|---|"]
    L += ["| %s | %s | %s | %s |" % (g, nodes[g]["scope"], SA[g][0], SX[g][0]) for g in GATES if g.startswith(p + ".")]
    s70 = [n for n in NEW if n["path"] == p]
    if s70:
        L += ["", "Session 70 nodes:", ""] + ["- `%s` (%s): %s — author %s" % (n["id"], n["source"].replace("Session 70 ", ""), n["scope"], n["status_author"]) for n in s70]
    else:
        L += ["", "No Session 70 task targeted this path; statuses carried from Session 68."]
    if p in ("P7", "P8", "P9"):
        L += ["", "Shared exceptional-algebra results (path-neutral, enter only through `%s.L0.carrier` at a selected vertex): global form (Spin(10) x U(1))/Z4; Peirce-0 = vector 10; W chiral and anomaly-free; unique so(10) Yukawa; real-form doublet count UNDERDETERMINED; families NO_GO_SCOPED." % p]
    L += ["", END]
    blk = "\n".join(L)
    new = re.sub(re.escape(BEG) + ".*?" + re.escape(END), lambda m: blk, old, flags=re.S) if BEG in old else blk + "\n\n" + old
    f.write_text(new)

print(json.dumps({"nodes": len(nodes), "edges": nedges, "kinds": dict(kinds), "author": dict(CA), "all": dict(CX), "s68_same": s68_same, "monotonicity": [nchecks, viol, disjoint, [e[2:] for e in MON]],
                  "gates_derived_author": TG["gates_derived_author"], "gates_all": dict(Counter(SX[g][0] for g in GATES)), "status_counts": dict(SC), "missing_text": missing_text,
                  "repair": repair}, indent=0))
