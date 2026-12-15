#!/usr/bin/env python3
"""Session 67 typed six-path graph: independent Python implementation of the propagation rules of
groupimp/src/main/java/mathematics/topology/Session67TypedGraph.java, reading the same specification
groupimp/src/main/resources/mathematics/session67-typed-graph.tsv.

Usage: python3 tools/session67/typed_graph.py --export docs/audit/TASK2121_PLUS_TYPED_GRAPH.json --md docs/audit/TASK2121_PLUS_TYPED_GRAPH.md
"""
import itertools
import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
SPEC = ROOT / "groupimp/src/main/resources/mathematics/session67-typed-graph.tsv"
STATUS = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
OWN_CODE = {"NUMERICAL": 2, "FALSIFIED": 3, "NO_GO_SCOPED": 4, "UNDERDETERMINED": 5, "BLOCKED": 6, "OPEN": 7}


def _split(s, sep):
    return [] if s in ("-", "") else [x.strip() for x in s.split(sep) if x.strip()]


class Graph:
    def __init__(self, rows):
        self.nodes, self.by, self.ext = [], {}, []
        for r in rows:
            n = dict(zip(["id", "path", "layer", "regime", "kind", "own", "grade", "all_of", "any_of", "creq", "level", "source", "op", "scope"], r))
            n["all"] = _split(n["all_of"], ","); n["any"] = [_split(a, ",") for a in _split(n["any_of"], "|")]; n["cr"] = set(_split(n["creq"], ","))
            assert n["id"] not in self.by, n["id"]
            self.nodes.append(n); self.by[n["id"]] = n
            if n["kind"] == "EXT": self.ext.append(n["id"])
        self._st = {}
        self.violations = self.validate()

    @staticmethod
    def load(path=SPEC):
        rows = [l.rstrip("\n").split("\t") for l in open(path, encoding="utf-8") if l.strip() and not l.startswith("#")]
        assert all(len(r) == 14 for r in rows)
        return Graph(rows)

    def deps(self, n):
        return n["all"] + [d for a in n["any"] for d in a]

    def validate(self):
        v = []
        for n in self.nodes:
            for d in self.deps(n):
                m = self.by.get(d)
                if m is None: v.append(f"missing:{n['id']}->{d}"); continue
                if n["path"] != m["path"] and "X" not in (n["path"], m["path"]) and n["kind"] != "MAP": v.append(f"cross-path-without-map:{n['id']}->{d}")
            for c in n["cr"]:
                if c not in self.deps(n): v.append(f"continuum-req-not-dependency:{n['id']}->{c}")
        col = {}
        def cyc(i):
            if i in col: return col[i] == 1
            col[i] = 1
            if any(d in self.by and cyc(d) for d in self.deps(self.by[i])): return True
            col[i] = 2; return False
        for n in self.nodes:
            if cyc(n["id"]): v.append("cycle:" + n["id"]); break
        return v

    # ---- propagation (status, conditions)
    def status(self, i):
        if i in self._st: return self._st[i]
        n = self.by[i]; own = n["own"]
        if own == "INPUT": r = (1, frozenset([i]))
        elif own in OWN_CODE: r = (OWN_CODE[own], frozenset())
        elif own == "PROVED":
            k, c = self.requirement(n)
            r = (6, frozenset()) if k == 2 else (2, frozenset()) if k == 1 else ((0, frozenset()) if not c else (1, frozenset(c)))
        else: raise ValueError(own)
        self._st[i] = r; return r

    def dep(self, n, d):
        m = self.by.get(d)
        if m is None or (d in n["cr"] and m["regime"] != "CONTINUUM"): return (2, frozenset())
        s, c = self.status(d)
        return (0, frozenset()) if s == 0 else (0, c) if s == 1 else (1, frozenset()) if s == 2 else (2, frozenset())

    def conj(self, n, ds):
        k, c = 0, set()
        for d in ds:
            x = self.dep(n, d); k = max(k, x[0]); c |= x[1]
        return (k, frozenset(c) if k == 0 else frozenset())

    def requirement(self, n):
        k, c = self.conj(n, n["all"])
        if n["any"]:
            best = min((self.conj(n, a) for a in n["any"]), key=lambda r: (r[0], len(r[1]), ",".join(sorted(r[1]))))
            k = max(k, best[0]); c = (c | best[1]) if k == 0 else frozenset()
        return k, c

    # ---- scenario predicate
    def sat(self, i, S, fp=frozenset(), ff=frozenset(), memo=None):
        memo = {} if memo is None else memo
        if i in memo: return memo[i]
        n = self.by[i]
        if i in ff: v = False
        elif n["own"] == "INPUT": v = i in S
        elif n["own"] != "PROVED" and i not in fp: v = False
        else:
            v = all(self.sdep(n, d, S, fp, ff, memo) for d in n["all"])
            if v and n["any"]: v = any(all(self.sdep(n, d, S, fp, ff, memo) for d in a) for a in n["any"])
        memo[i] = v; return v

    def sdep(self, n, d, S, fp, ff, memo):
        m = self.by.get(d)
        if m is None or (d in n["cr"] and m["regime"] != "CONTINUUM"): return False
        return self.sat(d, S, fp, ff, memo)

    def scenario(self, mask):
        return frozenset(e for k, e in enumerate(self.ext) if mask >> k & 1)

    def changed(self, mask):
        S = self.scenario(mask); m0, m1 = {}, {}
        return {n["id"] for n in self.nodes if n["kind"] != "EXT" and self.sat(n["id"], S, memo=m1) and not self.sat(n["id"], frozenset(), memo=m0)}

    def ancestors(self, i):
        out, st = set(), [i]
        while st:
            for d in self.deps(self.by[st.pop()]):
                if d not in out: out.add(d); st.append(d)
        return out

    def min_repair(self, sink, maxk=8):
        S = self.scenario((1 << len(self.ext)) - 1)
        cand = sorted(a for a in self.ancestors(sink) if self.by[a]["own"] not in ("PROVED", "INPUT"))
        for k in range(0, min(maxk, len(cand)) + 1):
            for c in itertools.combinations(cand, k):
                if self.sat(sink, S, fp=frozenset(c)): return list(c)
        return None

    def cut_candidates(self, sink):
        return sorted(a for a in self.ancestors(sink) if self.by[a]["kind"] not in ("EXT", "GATE", "SINK"))

    def min_cut(self, sink, maxk=4):
        S = self.scenario((1 << len(self.ext)) - 1); every = frozenset(self.by)
        cand = self.cut_candidates(sink)
        for k in range(1, maxk + 1):
            for c in itertools.combinations(cand, k):
                if not self.sat(sink, S, fp=every, ff=frozenset(c)): return list(c)
        return None

    def single_cuts(self, sink):
        S = self.scenario((1 << len(self.ext)) - 1); every = frozenset(self.by)
        return [a for a in self.cut_candidates(sink) if not self.sat(sink, S, fp=every, ff=frozenset([a]))]

    def minimal_scenario(self, gate):
        E = len(self.ext)
        for size in range(E + 1):
            for m in range(1 << E):
                if bin(m).count("1") == size and self.sat(gate, self.scenario(m)): return size, m
        return -1, -1


def analyse(g):
    E = len(g.ext); ALL = (1 << E) - 1
    st = {n["id"]: g.status(n["id"]) for n in g.nodes}
    counts = [sum(1 for v in st.values() if v[0] == k) for k in range(8)]
    single = [g.changed(1 << i) for i in range(E)]
    syn = [[0 if i == j else len(g.changed((1 << i) | (1 << j))) - len(single[i] | single[j]) for j in range(E)] for i in range(E)]
    gates = {}
    for p in range(1, 7):
        for k in range(1, 7):
            gid = f"P{p}.N{k}"; size, mask = g.minimal_scenario(gid)
            gates[gid] = {"status": STATUS[st[gid][0]], "conditions": sorted(st[gid][1]), "sat_none": g.sat(gid, frozenset()), "sat_all": g.sat(gid, g.scenario(ALL)),
                          "minimal_scenario_size": size, "minimal_scenario": sorted(g.scenario(mask)) if mask >= 0 else None, "level": g.by[gid]["level"]}
    Sall = g.scenario(ALL); memo = {}
    not_sat_all = sorted(n["id"] for n in g.nodes if n["kind"] != "EXT" and not g.sat(n["id"], Sall, memo=memo))
    rep = g.min_repair("P1.LEVEL_A"); cut = g.min_cut("P1.LEVEL_A"); singles = g.single_cuts("P1.LEVEL_A")
    return {"counts": dict(zip(STATUS, counts)), "statuses": st, "single": single, "synergy": syn, "gates": gates, "not_sat_all": not_sat_all,
            "repair": rep, "cut": cut, "single_cuts": singles}


# section 0.8 vocabulary for the export; the TSV/Java labels are kept in regime_tsv / evidence_grade_tsv (relabelling only, no propagation change:
# propagation tests regime == CONTINUUM, which is unchanged)
REGIME = {"FINITE_EXACT": "FINITE_EXACT", "CONTINUUM": "CONTINUUM", "ALGEBRAIC": "FINITE_EXACT", "NUMERICAL_FINITE": "FINITE_ENSEMBLE", "SCENARIO": "NOT_APPLICABLE"}


def grade(n):
    g = n["grade"]
    if g == "EXACT": return "EXACT_FINITE_CERTIFICATE"
    return {"NUMERICAL": "NUMERICAL", "DECLARED_INPUT": "DECLARED_INPUT", "NONE": "NONE"}[g]


EXT_NAMES = ["X1a", "X1b", "X2", "X3", "X4", "X5", "X6", "X7a", "X7b", "X8", "X9"]
INDEPENDENT = [("X4", e, "scaling countermodel: all data dimensionless in lattice units; rescaling a leaves every other scenario fixed")
               for e in EXT_NAMES if e != "X4"] + \
    [("X2", e, "measure product countermodel: M0 vs M1 branch weights differ (<N0> at m=1, T=3, (1/2,1/3,1/2)); the other scenario is measure-independent")
     for e in ("X1a", "X1b", "X3", "X5", "X6", "X7a", "X7b", "X8")] + \
    [("X7b", "X8", "sigma witnesses: S^2 single-flux class gives sigma = 0 (unweighted) and the weighted w=3 class gives sigma != 0 with the family index unchanged"),
     ("X8", "X9", "radion witnesses: S^2 flux with Lambda C/B^2 = 1/2 >= 1/3 has no minimum; Casimir x^(n+2) term gives dS without flux")]
IMPLIED = [("X1b", "X1a", "definitional: a coupling point of the Regge/count action presupposes the count action"),
           ("X7b", "X7a", "definitional: sigma != 0 is a vev of the Majorana block")]


def independence():
    ind = {frozenset(p[:2]) for p in INDEPENDENT}; imp = {frozenset(p[:2]) for p in IMPLIED}
    unk = [list(p) for p in itertools.combinations(EXT_NAMES, 2) if frozenset(p) not in ind | imp]
    return {"semantics": "pairwise relation recorded only with a proof/countermodel inside the stated scoped classes (CCDRFinitePath.extension-independence-67); otherwise unknown",
            "independent": [{"pair": [a, b], "witness": w} for a, b, w in INDEPENDENT],
            "implied": [{"from": a, "to": b, "reason": w} for a, b, w in IMPLIED], "contradicted": [], "unknown": unk,
            "counts": {"independent": len(INDEPENDENT), "implied": len(IMPLIED), "contradicted": 0, "unknown": len(unk)},
            "largest_proved_pairwise_independent_set": ["X2", "X4", "X7b", "X8"],
            "independent_of_all_others_jointly": {"X4": "PROVED (scaling)", "others": "UNKNOWN: joint consistency of all other scenarios not established (T2489)"},
            "minimal_level_A_union": ["X5", "X6", "X7a", "X7b", "X8"], "minimal_level_B": "undefined: no Level-B gate satisfiable with all extensions"}


def export(g, a, path_json, path_md):
    E = len(g.ext)
    nodes = []
    for idx, n in enumerate(g.nodes):
        s, c = a["statuses"][n["id"]]
        nodes.append({"index": idx, "id": n["id"], "path": n["path"], "layer": n["layer"], "regime": REGIME[n["regime"]], "regime_tsv": n["regime"], "kind": n["kind"], "own_claim": n["own"],
                      "evidence_grade": grade(n), "evidence_grade_tsv": n["grade"],
                      "all_of": n["all"], "any_of": n["any"], "continuum_required": sorted(n["cr"]), "level": n["level"], "source": n["source"], "operation": n["op"], "scope": n["scope"],
                      "status": STATUS[s], "conditional_on": sorted(c), "sat_without_extensions": g.sat(n["id"], frozenset()),
                      "sat_with_all_extensions": g.sat(n["id"], g.scenario((1 << E) - 1))})
    out = {"schema": "docs/audit/TASK2121_PLUS_TYPED_GRAPH.schema.json", "session": 67, "generated_by": "tools/session67/typed_graph.py",
           "specification": "groupimp/src/main/resources/mathematics/session67-typed-graph.tsv", "java_operation": "CCDRFinitePath.typed-graph-67 / extension-register-67",
           "status_codes": STATUS, "rules": {
               "own_not_proved": "status = own claim (NUMERICAL, FALSIFIED, NO_GO_SCOPED, UNDERDETERMINED, BLOCKED, OPEN); INPUT (extension) = CONDITIONAL on itself",
               "own_proved": "AND over all_of and the best any_of alternative: failing -> BLOCKED, numerical -> NUMERICAL, conditions -> CONDITIONAL(union), else DERIVED",
               "continuum": "a dependency listed in continuum_required holds only if its regime is CONTINUUM",
               "cross_path": "dependencies across P1..P6 only from MAP nodes",
               "scenario": "sat(n,S): counterfactual predicate, never changes statuses; author_approved = false"},
           "n_nodes": len(g.nodes), "n_edges": sum(len(g.deps(n)) for n in g.nodes), "violations": g.violations, "status_counts": a["counts"],
           "extensions": g.ext, "nodes": nodes, "gates": a["gates"],
           "load_bearing_single": {g.ext[i]: sorted(a["single"][i]) for i in range(E)},
           "pairwise_synergy": {f"{g.ext[i]}+{g.ext[j]}": a["synergy"][i][j] for i in range(E) for j in range(i + 1, E) if a["synergy"][i][j] != 0},
           "not_sat_with_all_extensions": a["not_sat_all"], "P1_minimum_repair_set_all_extensions": a["repair"], "P1_structural_minimum_cut": a["cut"],
           "P1_single_node_cuts": a["single_cuts"], "gates_passed_without_extensions": sum(1 for v in a["gates"].values() if v["status"] == "DERIVED"),
           "extension_independence": independence(), "SM": "NOT_DERIVED", "author_approved": False}
    Path(path_json).write_text(json.dumps(out, indent=1) + "\n")
    L = ["# Session 67 path status (generated)", "", "Generated by `tools/session67/typed_graph.py` from `session67-typed-graph.tsv`; do not edit by hand.", "",
         f"Nodes {len(g.nodes)}, edges {out['n_edges']}, violations {len(g.violations)}. Status counts: " + ", ".join(f"{k} {v}" for k, v in a["counts"].items()) + ".", "",
         "Gates N1–N6 (status without extensions / satisfied with all eleven extensions as a counterfactual scenario):", "",
         "| Path | N1 | N2 | N3 | N4 | N5 | N6 |", "|---|---|---|---|---|---|---|"]
    for p in range(1, 7):
        cells = []
        for k in range(1, 7):
            gg = a["gates"][f"P{p}.N{k}"]; cells.append(f"{gg['status']} / {'sat' if gg['sat_all'] else 'not sat'}")
        L.append(f"| P{p} | " + " | ".join(cells) + " |")
    L += ["", "Gates passed without extensions: 0/36. SM: NOT_DERIVED. Scenario rows are counterfactual (`author_approved = false`).", "",
          "P1 minimum repair set with all extensions enabled: " + ", ".join(a["repair"] or []) + ".", "",
          "P1 single-node structural cuts (non-gate): " + ", ".join(a["single_cuts"]) + ".", ""]
    Path(path_md).write_text("\n".join(L))


if __name__ == "__main__":
    g = Graph.load(); a = analyse(g)
    if "--export" in sys.argv:
        export(g, a, sys.argv[sys.argv.index("--export") + 1], sys.argv[sys.argv.index("--md") + 1])
    print(json.dumps({"counts": a["counts"], "violations": g.violations, "repair": a["repair"], "cut": a["cut"], "single_cuts": a["single_cuts"],
                      "synergy_nonzero": {f"{g.ext[i]}+{g.ext[j]}": a["synergy"][i][j] for i in range(len(g.ext)) for j in range(i + 1, len(g.ext)) if a["synergy"][i][j]},
                      "single_changed": [len(s) for s in a["single"]], "not_sat_all": len(a["not_sat_all"])}, indent=1))
