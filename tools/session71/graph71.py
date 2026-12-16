"""Session 71 helper for the document writer: loads the Java typed-graph JSON and re-evaluates it for arbitrary extension sets
(same rules as mathematics.topology.Session71TypedGraph.Eval and Session71StructGate.component; the verifier keeps its own copy)."""
import json
from pathlib import Path

STATUS = ["DERIVED", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED", "OPEN"]
CODE = ["NATIVE", "ORBIT_INVARIANT", "CONDITIONAL_ON", "NO_GO", "OPEN"]
PATHS = ["P1", "P2", "P3", "P4", "P5", "P6", "P7", "P8", "P9"]


class Graph:
    def __init__(self, path):
        self.G = json.loads(Path(path).read_text()); self.nodes = {n["id"]: n for n in self.G["nodes"]}
        self.ext = [n["id"] for n in self.G["nodes"] if n["kind"] == "EXT"]

    def author(self): return {x for x in self.ext if self.nodes[x]["adoption"] != "NONE"}

    def ev(self, E): return Ev(self.nodes, set(E))

    def struct(self, E):
        ev = self.ev(E); out = {}
        for p in PATHS:
            comps = {}; blocking = []; good_all = True; only_cond = True
            for s in range(1, 12):
                i = "%s.STRUCT.S%d" % (p, s); st = ev.status(i); orb = any(self.nodes[x]["orbit"] for x in ev.cone(i)); bl = []
                if st == 0: code = 1 if orb else 0; lab = CODE[code]
                elif st == 1: code = 2; lab = "CONDITIONAL_ON[" + ", ".join(sorted(ev.cd[i])) + "]"
                else:
                    bl = sorted(ev.blockers(i)); labels = sorted({self.nodes[b]["own_claim"] for b in bl} & {"NO_GO_SCOPED", "UNDERDETERMINED", "FALSIFIED"})
                    code = 3 if labels else 4; lab = "NO_GO[" + "|".join(labels) + "]" if labels else "OPEN"
                comps["S%d" % s] = {"code": code, "status": lab, "blockers": bl}
                if code > 1: good_all = False; blocking.append("S%d" % s)
                if code >= 3: only_cond = False
            out[p] = {"outcome": "STRUCTURAL_SM_DERIVED" if good_all else "STRUCTURAL_SM_CONDITIONAL" if only_cond else "BLOCKED", "blocking": blocking, "components": comps}
        return out


class Ev:
    def __init__(s, nodes, E): s.nodes = nodes; s.E = E; s.st = {}; s.cd = {}

    def status(s, i):
        if i in s.st: return s.st[i]
        n = s.nodes[i]; o = n["own_claim"]; c = set()
        if o == "INPUT":
            if i in s.E: v = 1; c.add(i[2:] + ":" + ("SCENARIO" if n["adoption"] == "NONE" else n["adoption"]))
            else: v = 7
        elif o == "PROVED":
            k, rc = s.req(n); v = 6 if k == 2 else 2 if k == 1 else 0 if not rc else 1
            if v == 1: c |= rc
        else: v = {"NUMERICAL": 2, "FALSIFIED": 3, "NO_GO_SCOPED": 4, "UNDERDETERMINED": 5, "BLOCKED": 6, "OPEN": 7}[o]
        s.st[i] = v; s.cd[i] = c; return v

    def dep(s, n, d):
        m = s.nodes.get(d)
        if m is None or (d in n["continuum_required"] and m["regime"] != "CONTINUUM"): return 2, set()
        v = s.status(d); return (0, set()) if v == 0 else (0, set(s.cd[d])) if v == 1 else (1, set()) if v == 2 else (2, set())

    def conj(s, n, ds):
        k = 0; c = set()
        for d in ds: kk, cc = s.dep(n, d); k = max(k, kk); c |= cc
        return (k, c if k == 0 else set())

    def best(s, n):
        bk, bc, bi = 3, None, -1
        for i, alt in enumerate(n["any_of"]):
            k, a = s.conj(n, alt)
            if bc is None or k < bk or (k == bk and (len(a) < len(bc) or (len(a) == len(bc) and ",".join(sorted(a)) < ",".join(sorted(bc))))): bk, bc, bi = k, a, i
        return bi

    def req(s, n):
        k, c = s.conj(n, n["all_of"])
        if n["any_of"]:
            k2, c2 = s.conj(n, n["any_of"][s.best(n)]); k = max(k, k2); c = c | c2
            if k: c = set()
        return k, c

    def cone(s, i):
        out = []; todo = [i]
        while todo:
            x = todo.pop()
            if x in out: continue
            out.append(x)
            if s.status(x) > 1: continue
            n = s.nodes[x]; todo += list(n["all_of"]) + (list(n["any_of"][s.best(n)]) if n["any_of"] else [])
        return out

    def blockers(s, i, seen=None):
        seen = set() if seen is None else seen
        if i in seen: return set()
        seen.add(i); n = s.nodes[i]
        if s.status(i) <= 1: return set()
        if n["own_claim"] != "PROVED": return {i}
        out = set()
        for d in n["all_of"]: out |= s.blockers(d, seen)
        if n["any_of"]:
            b = None
            for alt in n["any_of"]:
                o = set()
                for d in alt: o |= s.blockers(d, set(seen))
                if b is None or len(o) < len(b): b = o
            out |= b
        for c in n["continuum_required"]:
            if s.nodes[c]["regime"] != "CONTINUUM": out.add(c)
        return out
