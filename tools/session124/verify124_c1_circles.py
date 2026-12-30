#!/usr/bin/env python3
"""Verify primitive circle periods and quotiented characters from the exact E1 certificate."""
import argparse, hashlib, json, math
from pathlib import Path
from fractions import Fraction
from independent124 import n,M,Z,mm,eye,sparse_rank as rank


def decode(x,cols):return M(len(x),cols,[[Z(Fraction(z[0]),Fraction(z[1])) for z in row] for row in x])


def axis_spectrum(X, bound):
    d={m:X.r-rank(X-eye(X.r).scale(Z(0,m))) for m in range(-bound,bound+1)}
    assert sum(d.values())==X.r
    return {m:k for m,k in d.items() if k}


def main():
    ap=argparse.ArgumentParser();ap.add_argument('--e1',required=True);ap.add_argument('--receipt',required=True);args=ap.parse_args()
    raw=Path(args.e1).read_bytes();d=json.loads(raw);out={}
    for i,v in d['sources'].items():
        if not v['quotient_isotropy_image_dimension']:continue
        c=v['ambient_stabilizer_basis_for_quotient_matrices'];dms=v['non_orbit_first_order_quotient'];mats=v['quotient_isotropy_matrices'];A=decode(c,len(mats))
        operators=[decode(m,dms) for m in mats];j=next(s for s,x in enumerate(operators) if not x.iszero())
        col=n.column(A,j);axes=[(n.PAIRS[k],row[0],n.SP[k]) for k,row in enumerate(col.d) if row[0]]
        assert all(z.i==0 and z.r.denominator==1 and mm(g,g)==eye(g.r).scale(Z(-1)) for _,z,g in axes)
        assert len({a for (x,y),_,_ in axes for a in (x,y)})==2*len(axes)
        X=n.lin(n.SP,col);ambient=axis_spectrum(X,int(sum(abs(z.r) for _,z,_ in axes)))
        gcd=math.gcd(*ambient);assert gcd>0
        # By E1 the representation is compact and reconstructs from actual ambient generators.
        # exp(2 pi X/gcd)=1 in the faithful half-spin. On this quotient its integral weights
        # are therefore imaginary eigenvalues divided by gcd.
        Y=operators[j].scale(Z(Fraction(1,gcd))); bound=max(0,math.ceil(max(sum(abs(z.r)+abs(z.i) for z in row) for row in Y.d)))
        quotient=axis_spectrum(Y,bound)
        out[i]={'ambient_coefficients':[[x,y,str(z.r)] for (x,y),z,_ in axes],'ambient_spin_spectrum_over_i':ambient,
                'ambient_circle_period_over_2pi':str(Fraction(1,gcd)),'primitive_circle_quotient_character':quotient,
                'circle_kernel_order':math.gcd(*quotient),'basis_index':j,'full_connected_stabilizer_circle':len(mats)==1}
    Path(args.receipt).write_text(json.dumps({'status':'PASS','scope':'actual displayed native Spin circles only; not physical charge normalization','e1_sha256':hashlib.sha256(raw).hexdigest(),'circles':out},indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
