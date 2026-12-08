from itertools import permutations, product
from moments import periodic_strip
def auts(L):
    times,tris=periodic_strip(L); S=set(tris); lay=[[v for v in range(len(times)) if times[v]==t] for t in range(len(L))]
    cnt=0; rev=0
    for ps in product(*[list(permutations(l)) for l in lay]):
        m={}
        for l,p in zip(lay,ps): m.update(zip(l,p))
        if all(tuple(sorted(m[x] for x in t)) in S for t in tris): cnt+=1
    # time-reversing automorphisms (only if palindromic layer sizes)
    if L==L[::-1]:
        for ps in product(*[list(permutations(l)) for l in lay[::-1]]):
            m={}
            for l,p in zip(lay,ps): m.update(zip(l,p))
            if all(tuple(sorted(m[x] for x in t)) in S for t in tris): rev+=1
    return cnt,rev
for L in ([3,3,3],[3,5,4],[4,4,4],[3,4,3]): print(L,'time-preserving auts, time-reversing auts =',auts(L))
