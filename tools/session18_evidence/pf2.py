import itertools, collections
from pf_explore import pf, mat
N=6; k=3
inv=[p for p in itertools.permutations(range(N)) if pf(mat(p))!=0]
S=set(inv)
print(collections.Counter(p[0] for p in inv))
print(collections.Counter(p.index(0) for p in inv))
# test: invariance under various operations
def rev(p): return tuple(N-1-x for x in reversed(p))
def inv_(p): q=[0]*N; [q.__setitem__(v,i) for i,v in enumerate(p)]; return tuple(q)
print(all(rev(p) in S for p in S), all(inv_(p) in S for p in S))
# conjugate (reverse positions only) -> complement order
def cj(p): return tuple(reversed(p))
print(sum(cj(p) in S for p in S))
# Is S a union of classes of "pair-swaps"? test swapping adjacent values / positions
def swap_pos(p,i): q=list(p); q[i],q[i+1]=q[i+1],q[i]; return tuple(q)
for i in range(N-1):
    print('pos swap',i,sum(swap_pos(p,i) in S for p in S))
