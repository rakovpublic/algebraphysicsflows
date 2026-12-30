#!/usr/bin/env python3
"""Symbolically compare the native vacuum-edge equations with the five Plücker quadrics."""
import argparse,hashlib,itertools,json
from pathlib import Path
from independent124_c2 import M,Z,col,eye,check,COUNTS,rank,n
from independent124_c1 import BETA,at,annihilation
EVEN=n.EVEN


def parity(a,b):return (-1)**sum((b&((1<<i)-1)).bit_count() for i in range(5) if a>>i&1)


def main():
    p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args();q=len(EVEN)
    v=col(eye(q),EVEN.index(0));A=at(v); four=[i for i,a in enumerate(EVEN) if a.bit_count()==4]; small=[i for i,a in enumerate(EVEN) if a.bit_count()<=2]
    check(rank(A)==5 and all(not A.d[j][i] for j in range(A.r) for i in small),'mixed vacuum polarization is exactly vanishing of all four-form coefficients')
    pure=[]; exterior=[];mon=list(itertools.combinations_with_replacement(small,2))
    for x in BETA:pure.append([x.d[a][b] if a==b else x.d[a][b]+x.d[b][a] for a,b in mon])
    for i in four:
        exterior.append([Z(2*parity(EVEN[a],EVEN[b])) if EVEN[a].bit_count()==EVEN[b].bit_count()==2 and (EVEN[a]&EVEN[b])==0 and (EVEN[a]|EVEN[b])==EVEN[i] else Z(0) for a,b in mon])
    B=M(len(pure),len(mon),pure).T();E=M(len(exterior),len(mon),exterior).T();
    check(rank(E)==rank(B)==rank(n.cat(B,E))==5,'native self-polarization on scalar plus two-form equals the full five Plücker quadrics')
    for a in range(5):
        for c in range(a+1,5):
            u=col(eye(q),EVEN.index((1<<a)|(1<<c)));D=annihilation(v+u);C=annihilation(v);
            check(rank(M(32,10,C.d+D.d))==7,'basis decomposable two-form gives the predicted common three-plane')
    Path(args.receipt).write_text(json.dumps({'status':'PASS','vacuum_mixed_rank':5,'quadratic_monomials':len(mon),'plucker_rank':5,'basis_edges':10,'counts':dict(COUNTS),
        'verifier_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest()},sort_keys=True,indent=2)+'\n')

if __name__=='__main__':main()
