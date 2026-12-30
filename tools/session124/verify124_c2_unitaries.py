#!/usr/bin/env python3
"""Exact inequivalent, norm-preserving complex-linear declared blocks on the two actual nonzero residual sources."""
import argparse,json,hashlib
from fractions import Fraction as F
from pathlib import Path
from independent124_c2 import ROOT,n,M,Z,mm,eye,obj,build,relation,col,check,COUNTS


def power(z,k):
 if k<0:return power(Z(1)/z,-k)
 u=Z(1)
 for _ in range(k):u=u*z
 return u


def main():
 p=argparse.ArgumentParser();p.add_argument('--receipt',required=True);args=p.parse_args()
 raw=ROOT/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';cir=ROOT/'docs/audit/session124/continuation1/evidence/SPIN_CIRCLES.json';data=json.loads(raw.read_bytes())['configurations'];prior=json.loads(cir.read_bytes())['circles'];out={}
 for k,z in prior.items():
  src=next(a['source'] for a in data if a['source']['complex']==int(k));g=obj(src);b=build(g);q=g['points'][0].r
  X=M(q,q)
  for i,j,r in z['ambient_coefficients']:X=X+n.SP[n.PAIRS.index((i,j))].scale(Z(F(r)))
  check(all(not X.d[i][j] for i in range(q) for j in range(q) if i!=j),'actual circle generator diagonal in native spin basis')
  weights=[int(X.d[i][i].i) for i in range(q)];check(all(not X.d[i][i].r and X.d[i][i].i==weights[i] for i in range(q)),'actual integral basis weights')
  occupied={weights[i] for v in g['points'] for i in range(q) if v.d[i][0]};check(len(occupied)==1,'actual common integral ray character'); lam=next(iter(occupied))
  u=Z(F(3,5),F(4,5));D=M(q,q)
  for i,w in enumerate(weights):D.d[i][i]=power(u,w-lam)
  check(mm(D.H(),D)==eye(q),'unitary rational two-real-coordinate blocks')
  d,A,B=relation(g,g,b,b,[lambda v:mm(D,v)]*len(g['points']));
  check(d['total_relation'] and d['single_valued'] and d['real_admissible_lifts']==d['real_all_affine_lifts'],'all-lift total norm-preserving complex-linear comparator')
  check(A!=B,'declared unitary acts differently from identity on the actual orbit quotient')
  out[k]={'common_ray_weight':lam,'parameter':['3/5','4/5'],'actual_block_weights':[w-lam for w in weights],
          'nonidentity_quotient_phase':[str(power(u,-4).r),str(power(u,-4).i)],'relation':d}
 Path(args.receipt).write_text(json.dumps({'status':'PASS','source_chart_sha256':hashlib.sha256(raw.read_bytes()).hexdigest(),'previous_circle_sha256':hashlib.sha256(cir.read_bytes()).hexdigest(),'results':out,'counts':dict(COUNTS)},indent=2,sort_keys=True)+'\n')

if __name__=='__main__':main()
