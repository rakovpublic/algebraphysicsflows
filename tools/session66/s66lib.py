"""Session 66 helper: the Session 65 Python layer tables and non-stacked ensemble generator (copied from tools/session65/verify_session65.py, no Java input)."""
import itertools
from fractions import Fraction as F
from collections import Counter
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / "session65"))
import s65lib as L
tau = {'p0': (0, 0, 0), 'p1': (1, 0, 0), 'p2': (0, 1, 0), 'p3': (0, 0, 1), 'w': (F(1, 4), F(1, 4), F(1, 4))}
T = ['p0', 'p1', 'p2', 'p3']; sides = [set(T) - {x} for x in T]; sub = [(set(T) - {x}) | {'w'} for x in T]
B = {'a': (1, 0, 0), 'b': (0, 1, 0), 'c': (-1, -1, 0), 'd': (0, 0, 1), 'e': (0, 0, -1)}
T0 = [{'a', 'b', 'c', 'd'}, {'a', 'b', 'c', 'e'}]; T1 = [{'a', 'b', 'd', 'e'}, {'b', 'c', 'd', 'e'}, {'a', 'c', 'd', 'e'}]
bs = [{'a', 'b', 'd'}, {'b', 'c', 'd'}, {'a', 'c', 'd'}, {'a', 'b', 'e'}, {'b', 'c', 'e'}, {'a', 'c', 'e'}]
LY = {'tau_stay': L.enumerate_layers(tau, None, [T], [T], sides), 'tau_up': L.enumerate_layers(tau, None, [T], sub, sides),
      'tau_down': L.enumerate_layers(tau, None, sub, [T], sides), 'B_stay': L.enumerate_layers(B, None, T0, T0, bs),
      'B_flip': L.enumerate_layers(B, None, T0, T1, bs), 'B_unflip': L.enumerate_layers(B, None, T1, T0, bs)}
TE = [(a, b) for a, b in itertools.combinations(T, 2)]
BE = [('a', 'b'), ('b', 'c'), ('a', 'c'), ('a', 'd'), ('b', 'd'), ('c', 'd'), ('a', 'e'), ('b', 'e'), ('c', 'e')]
def pat(Lr, SE):
    E = set()
    for S in Lr:
        for p, q in itertools.combinations(S, 2):
            if p[1] != q[1]: E.add((p, q) if p[1] == 0 else (q, p))
    return tuple(1 if ((x, 0), (y, 1)) in E else 0 for x, y in SE)
def n32(Lr): return sum(1 for S in Lr if sum(1 for p in S if p[1] == 0) in (2, 3))
reg = {0: ('tau_stay', T, 'tau_stay'), 1: ('tau_up', T, 'tau_down'), 2: ('B_stay', 'abcde', 'B_stay'), 3: ('B_flip', 'abcde', 'B_unflip'), 4: ('B_unflip', 'abcde', 'B_flip')}
expect = {0: (24, 24, 0, {2: 24}), 1: (96, 24, 0, {2: 24, 4: 24, 6: 24, 8: 24}), 2: (208, 100, 0, {4: 96, 6: 112}), 3: (250, 84, 18, {4: 86, 6: 164}), 4: (250, 84, 18, {4: 86, 6: 164})}
TAB = {}
for r, (key, vs, rkey) in reg.items():
    SE = TE if r < 2 else BE; C = Counter(pat(x, SE) for x in LY[key]); h = Counter(n32(x) for x in LY[key])
    Cr = Counter(pat(x, SE) for x in LY[rkey]); trc = all(Cr.get(tuple(1 - x for x in p), 0) == n for p, n in C.items()) and sum(Cr.values()) == sum(C.values())
    tops = set()
    for o in itertools.permutations(vs):
        rk = {v: i for i, v in enumerate(o)}; tops.add(tuple(1 if rk[x] < rk[y] else 0 for x, y in SE))
    z = sum(1 for p in tops if C.get(p, 0) == 0)
    e = expect[r]
    TAB[key] = {}
    for x in LY[key]: TAB[key].setdefault(pat(x, SE), []).append(x)

def names(sig, link):
    x, y, z = L.bits(sig); p, q = L.bits(link); return {'a': x, 'b': y, 'c': z, 'd': p, 'e': q}
def label_pattern(nm): return tuple(1 if nm[x] < nm[y] else 0 for x, y in BE)
def pick(Ls): return min(Ls, key=lambda x: (n32(x), sorted(sorted(S) for S in x)))
def flip_options(K):
    out = []
    for s, U, Kn in L.flips23(K):
        nm = names(s, U); Ls = TAB['B_flip'].get(label_pattern(nm), [])
        if Ls: out.append((3, s, U, Kn, nm, pick(Ls)))
    for s, U, Kn in L.flips32(K):
        nm = names(U, s); Ls = TAB['B_unflip'].get(label_pattern(nm), [])
        if Ls: out.append((4, s, U, Kn, nm, pick(Ls)))
    return out
def xconfigs(TT, m, cap):
    out = []; slices = [L.bnd(3)]; layers = []
    def grow():
        if len(out) >= cap: return
        t = len(layers); K = slices[t]; opts = [(0, 0, 0, K, None, None)]
        if L.nverts(K) < 5 + m:
            w = L.vmask(K).bit_length()
            for x in K: opts.append((1, x, w, L.stellar(K, x, w), None, None))
        for (w, U) in L.removable(K): opts.append((2, U, w, L.remove(K, w, U), None, None))
        opts += flip_options(K)
        for o in opts:
            nx = o[3]
            if t == TT - 1 and nx != slices[0]: continue
            if L.nverts(nx) - 5 > TT - 1 - t: continue
            layers.append(o)
            if t < TT - 1: slices.append(nx)
            if t == TT - 1: out.append((list(slices), list(layers)))
            else: grow()
            layers.pop()
            if t < TT - 1: slices.pop()
            if len(out) >= cap: return
    grow(); return out
def xbuild(slices, layers, TT):
    tops = []
    for t in range(TT):
        typ, tau_, w, _, nm, Lr = layers[t]; u = (t + 1) % TT; base = slices[u] if typ == 2 else slices[t]; region = set()
        if typ in (3, 4):
            for S in Lr:
                lv0 = [p for p in S if p[1] == 0]
                if len(lv0) == 4: region.add(frozenset(nm[p[0]] for p in lv0))
            for S in Lr: tops.append(tuple(sorted(L.gid(nm[p[0]], t if p[1] == 0 else u) for p in S)))
        for fct in base:
            cv = L.bits(fct)
            if typ in (3, 4) and frozenset(cv) in region: continue
            for i in range(4):
                if typ == 1 and fct == tau_ and i == 0:
                    for j in range(4): tops.append(tuple(sorted([L.gid(cv[0], t), L.gid(w, u)] + [L.gid(cv[a], u) for a in range(4) if a != j])))
                    continue
                if typ == 2 and fct == tau_ and i == 3:
                    for j in range(4): tops.append(tuple(sorted([L.gid(w, t), L.gid(cv[3], u)] + [L.gid(cv[a], t) for a in range(4) if a != j])))
                    continue
                tops.append(tuple(sorted([L.gid(cv[a], t) for a in range(i + 1)] + [L.gid(cv[a], u) for a in range(i, 4)])))
    return tops
def gf2rank(rws):
    rk = 0; piv = {}
    for r in rws:
        while r:
            h = r.bit_length() - 1
            if h in piv: r ^= piv[h]
            else: piv[h] = r; rk += 1; break
    return rk
def betti(tops):
    fs = [set() for _ in range(5)]
    for s in tops:
        for k in range(1, 6):
            for c in itertools.combinations(s, k): fs[k - 1].add(c)
    idx = [{f: i for i, f in enumerate(sorted(Fs))} for Fs in fs]; rk = [0] * 6
    for k in range(1, 5):
        rw = []
        for f in fs[k]:
            r = 0
            for i in range(len(f)): r |= 1 << idx[k - 1][f[:i] + f[i + 1:]]
            rw.append(r)
        rk[k] = gf2rank(rw)
    return [len(fs[k]) - rk[k] - rk[k + 1] for k in range(5)]
