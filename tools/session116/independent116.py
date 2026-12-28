#!/usr/bin/env python3
"""One combined S116 reconstruction and semantics leg; no predecessor imports.
Exact sparse Gaussian-rational arithmetic, only for independent verification.
No Java verdict/status is used as mathematical evidence.
"""
import argparse, json, hashlib, pathlib, traceback, time
from fractions import Fraction as F
from collections import defaultdict
Z=(F(0),F(0)); O=(F(1),F(0)); I=(F(0),F(1))
def za(a,b):return (a[0]+b[0],a[1]+b[1])
def zn(a):return (-a[0],-a[1])
def zm(a,b):return (a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def zc(a):return (a[0],-a[1])
def zd(a,b):
 n=b[0]*b[0]+b[1]*b[1]; c=zm(a,zc(b));return(c[0]/n,c[1]/n)
def sc(a,q):return {k:zm(v,q) for k,v in a.items() if zm(v,q)!=Z}
def add(a,b):
 c=dict(a)
 for k,v in b.items():
  w=za(c.get(k,Z),v)
  if w==Z:c.pop(k,None)
  else:c[k]=w
 return c
def neg(a):return {k:zn(v) for k,v in a.items()}
def mul(a,b):
 br=defaultdict(list)
 for (i,j),v in b.items():br[i].append((j,v))
 c={}
 for (i,t),v in a.items():
  for j,w in br[t]:
   k=(i,j);u=za(c.get(k,Z),zm(v,w))
   if u==Z:c.pop(k,None)
   else:c[k]=u
 return c
def comm(a,b):return add(mul(a,b),neg(mul(b,a)))
def conj(a):return {k:zc(v) for k,v in a.items()}
def trans(a):return {(j,i):v for (i,j),v in a.items()}
def eye(n):return {(i,i):O for i in range(n)}
def unit(i,j):return {(i,j):O}
def h(n,i):return {(i,i):O,(n-1,n-1):zn(O)}
def tr(a,b):
 s=Z
 for (i,j),v in a.items():s=za(s,zm(v,b.get((j,i),Z)))
 return s
def unpack(a):return {(i,j):(F(r),F(s)) for i,j,r,s in a['entries']}
def dense(a):return {(i,j):(F(v[0]),F(v[1])) for i,r in enumerate(a) for j,v in enumerate(r) if F(v[0]) or F(v[1])}
COUNTS={'matrix_identities':0,'entry_comparisons':0,'semantic_assertions':0,'private_parent_claims':0}
def eq(a,b,n,label):
 COUNTS['matrix_identities']+=1;COUNTS['entry_comparisons']+=n*n
 if a!=b:raise AssertionError(label+': '+str(list(set(a.items())^set(b.items()))[:4]))
def sem(x,label):
 COUNTS['semantic_assertions']+=1
 if not x:raise AssertionError(label)
def lie_action(n,i,j,mask):
 if not(mask>>j&1) or (mask>>i&1):return None,0
 rem=mask^(1<<j);sg=-1 if ((mask&((1<<j)-1)).bit_count()+(rem&((1<<i)-1)).bit_count())%2 else 1
 return rem|(1<<i),sg
def run(args):
 root=pathlib.Path('.');freeze=json.loads(pathlib.Path(args.freeze).read_text())
 for p,s in freeze['files'].items():sem(hashlib.sha256((root/p).read_bytes()).hexdigest()==s,'as-used '+p)
 for x in freeze['authority_files']:sem(hashlib.sha256(pathlib.Path(x['path']).read_bytes()).hexdigest()==x['sha256'],'authority '+x['path'])
 ledger=json.loads((root/'docs/audit/session116/SESSION116_TASK_LEDGER.json').read_text());sem([x['id'] for x in ledger['assertions']]==['T'+str(i) for i in range(9818,9962)],'all144 exact IDs, no collision or status closure')
 prov=json.loads((root/'docs/audit/session116/SESSION116_INPUT_PROVENANCE.json').read_text());sem(len(prov['historical_rows'])==102,'102 stable row references');sem(len({r['row_uid'] for r in prov['historical_rows']})==102,'unique historical occurrences including duplicate E25')
 sem(ledger['family_decision']=='UNRESOLVED_FAMILY_SELECTION','no physical claim promotion');sem(not ledger['full_S_proved'],'no full S');sem(prov['new_adoptions']==[],'no adoption')
 raw=json.loads(pathlib.Path(args.export).read_text());a5={k:unpack(v) for k,v in raw['a5'].items()};a2={k:unpack(v) for k,v in raw['a2'].items()};br={tuple(map(int,k.split(','))):unpack(v) for k,v in raw['branch'].items()}
 # Faithful source full56 NEW Lie-map and centralizer equations.
 for n,ss in [(6,a5),(3,a2)]:
  def image(x):
   z={}
   for (i,j),v in x.items():
    if i==j and i==n-1:continue
    z=add(z,sc(ss[f'{i},h' if i==j else f'{i},{j}'],v))
   return z
  gens=[unit(i,i+1) for i in range(n-1)]+[unit(i+1,i) for i in range(n-1)]
  basis=[unit(i,j) for i in range(n) for j in range(n) if i!=j]+[h(n,i) for i in range(n-1)]
  for x in gens:
   for y in basis:eq(comm(image(x),image(y)),image(comm(x,y)),56,'actual sl'+str(n)+' brackets')
 for i in range(5):
  for j in range(2):eq(comm(a5[f'{i},{i+1}'],a2[f'{j},{j+1}']),{},56,'actual different A5/A2 commute')
 # Complete new mixed actions, including zeros and triplet/dual signs.
 for (degree,mask,k),v in br.items():
  for i in range(5):
   for a,b in [(i,i+1),(i+1,i)]:
    target,sign=lie_action(6,a,b,mask);expected={} if target is None else sc(br[degree,target,k],(F(sign),F(0)))
    eq(comm(a5[f'{a},{b}'],v),expected,56,'full exterior action')
  for i in range(3):
   for j in range(3):
    if i==j:continue
    expected=br[degree,mask,i] if degree==2 and k==j else neg(br[degree,mask,j]) if degree==4 and k==i else {}
    eq(comm(a2[f'{i},{j}'],v),expected,56,'triplet/dual action')
 # All trace retractions: compare every new mixed basis vector, not samples.
 for key,v in br.items():
  degree,mask,k=key
  for other,w in br.items():
   expected=Z
   if degree+other[0]==6 and (mask^other[1])==63 and k==other[2]:expected=tr(br[2,mask if degree==2 else other[1],0],br[4,other[1] if degree==2 else mask,0]);sem(expected!=Z,'nonzero actual dual evaluation')
   sem(tr(v,w)==expected,'complete factored trace pairing')
 # Actual E_beta/F_beta Cartan obstruction, never a producer flag.
 eq(comm(a2['1,2'],a2['2,1']),add(a2['1,h'],neg(a2.get('2,h',{}))),56,'root-Cartan obstruction')
 sem(bool(comm(a2['1,2'],a2['2,1'])),'nonzero Cartan absent from96 sum')
 # Source-real A5 involution and noncompact chart. No compact-E7 replacement.
 H={}
 for i in range(3):H[i,3+i]=I;H[3+i,i]=zn(I)
 def a5im(x):
  z={}
  for (i,j),v in x.items():
   if i==j and i==5:continue
   z=add(z,sc(a5[f'{i},h' if i==j else f'{i},{j}'],v))
  return z
 for i in range(5):
  x=unit(i,i+1);tau=neg(mul(H,mul(trans(conj(x)),H)));eq(conj(a5im(x)),a5im(tau),56,'actual source real form')
 y={(i,i):(F(0),F(3 if i<2 else -2)) for i in range(5)}
 sem(a5im(y)!=conj(a5im(y)),'actual conventional compact hypercharge chart is not source real')
 # Independently reconstruct canonical Fock Clifford factors. These are inputs
 # to the NEW D7 comparison, not an old Clifford-classification replay.
 full=unpack(raw['full_fock']);fi=unpack(raw['full_fock_inverse']);eq(mul(fi,full),eye(32),32,'new actual full Fock inverse')
 gs=[]
 for r in range(10):
  j=r//2;g={}
  for mask in range(32):
   sign=-1 if (mask&((1<<j)-1)).bit_count()%2 else 1
   target=mask^(1<<j)
   z=(F(sign),F(0)) if r%2==0 else (F(0),F(sign*(-1 if mask>>j&1 else 1)))
   g[target,mask]=z
  gs.append(mul(fi,mul(g,full)))
 B=eye(32)
 for j in range(0,10,2):
  # canonical gamma, before the actual Fock change
  can=mul(full,mul(gs[j],fi));B=mul(B,can)
 c10=mul(fi,mul(B,conj(full)));eq(c10,unpack(raw['c10']),32,'new internal reality formula');eq(mul(c10,conj(c10)),eye(32),32,'internal real square')
 for g in gs:eq(mul(c10,conj(g)),mul(g,c10),32,'internal reality Clifford compatibility')
 c4=unpack(raw['c4']);g4=[dense(x) for x in raw['gamma4']];eq(mul(c4,conj(c4)),eye(4),4,'Lorentz real square')
 for g in g4:eq(mul(c4,conj(g)),neg(mul(g,c4)),4,'Lorentz real Clifford sign')
 # The sign combination is what makes the14D real involution commute.
 grade={(i,i):(F((-1)**i.bit_count()),F(0)) for i in range(32)}
 eq(mul(c10,grade),neg(mul(grade,c10)),32,'internal chirality exchange')
 for g in gs:eq(mul(grade,g),neg(mul(g,grade)),32,'transported Clifford odd parity')
 sem(len(br)==90 and len(a5)==35 and len(a2)==8,'actual independent source images, dimensions consequences of maps')
 return {'status':'PASS','counts':COUNTS,'scope':'NEW full56 embeddings/actions/trace retractions, root obstruction, actual Fock and D7 reality factors; source semantic bindings; no predecessor replay','not_checked':['private Java identity/discovery (Java only)','physical U/eligibility/commonB','native Weyl/mirror/scalar/domain or fullP7 selection','unimplemented global/flag source-arrow laws']}
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--freeze',required=True);p.add_argument('--out',required=True);a=p.parse_args();start=time.time()
 try:r=run(a)
 except Exception as ex:r={'status':'FAIL','error':str(ex),'traceback':traceback.format_exc(),'counts':COUNTS}
 r.update(elapsed_seconds=time.time()-start,freeze_sha256=hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest());pathlib.Path(a.out).parent.mkdir(parents=True,exist_ok=True);pathlib.Path(a.out).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
if __name__=='__main__':main()
