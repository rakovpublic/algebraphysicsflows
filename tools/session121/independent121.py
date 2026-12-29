#!/usr/bin/env python3
"""Independent exact reconstruction of S121 from finite INPUT matrices.
Only Q(i) arithmetic primitives are reused from the standalone S120 Python
library; no Java implementation or expected-output table is imported.
I/R and the finite supplied D/M/G/X/K/V are consumed inputs, not recovered
physical geometry. All kernels, polynomial equations, brackets, trace forms
and graded anomaly tensors are reconstructed here.
"""
import argparse, collections, datetime, hashlib, json, pathlib, sys
from fractions import Fraction as F
sys.path.insert(0,str(pathlib.Path(__file__).resolve().parents[1]/'session120'))
from independent120_c1 import M,Z,eye,dec,rank,kernel,rref,inv,kron
counts=collections.Counter()
def check(ok,label):
 counts['scalar_assertions']+=1
 if not ok:raise AssertionError(label)
def eq(a,b,label):
 counts['matrix_equalities']+=1;counts['matrix_entries']+=a.r*a.c
 if a!=b:raise AssertionError(label+f' shapes {(a.r,a.c)} {(b.r,b.c)}')
def trace(a):return sum((a.d[i][i] for i in range(a.r)),Z())
def comm(a,b):return a@b-b@a
def diag(xs):
 out=M(sum(x.r for x in xs),sum(x.c for x in xs));r=c=0
 for x in xs:out.put(r,c,x);r+=x.r;c+=x.c
 return out
def cols(vs,n):return M(n,len(vs),[[v[i] for v in vs] for i in range(n)])
def column(a,j):return [row[j] for row in a.d]
def flat(a):return [Z(t) for row in a.d for z in row for t in (z.r,z.i)]
def trim(a):return M(sum(any(row) for row in a.d),a.c,[row for row in a.d if any(row)])
def join(laws,keys,ambient):
 rows=[row for key in keys for row in laws[key].d]
 return M(len(rows),ambient,rows) if rows else M(1,ambient)
def unpack(u,n,q,m):
 x=M(n*q,n*q);s=M(m,m);k=0
 for v in range(n):
  for i in range(q):
   for j in range(q):x.d[v*q+i][v*q+j]=Z(u[k].r,u[k+1].r);k+=2
 for i in range(m):
  for j in range(m):s.d[i][j]=u[k];k+=1
 assert k==len(u) and not any(z.i for z in u)
 return x,s
def pack(x,s,n,q):
 out=[]
 for v in range(n):
  for i in range(q):
   for j in range(q):out.extend([Z(x.d[v*q+i][v*q+j].r),Z(x.d[v*q+i][v*q+j].i)])
 out.extend(z for row in s.d for z in row);return out
def solve(a,v):
 if a.c==0:assert not any(v);return []
 aug=M(a.r,a.c+1)
 aug.put(0,0,a)
 for i,z in enumerate(v):aug.d[i][a.c]=z
 rr,piv=rref(aug);assert piv==list(range(a.c));return [rr.d[i][a.c] for i in range(a.c)]
def positive(a):
 b=a.copy()
 for k in range(b.r):
  if b.d[k][k].i or b.d[k][k].r<=0:return False
  for i in range(k+1,b.r):
   for j in range(k+1,b.r):b.d[i][j]=b.d[i][j]-b.d[i][k]*b.d[k][j]/b.d[k][k]
 return True
def poly(p):return {tuple(k):F(v) for k,v in p['terms'] if F(v)}
def potential_variations(p,m):
 out=[[{} for j in range(m)] for i in range(m)]
 for key,val in p.items():
  for i in range(m):
   if not key[i]:continue
   for j in range(m):
    power=list(key);power[i]-=1;power[j]+=1;t=tuple(power)
    out[i][j][t]=out[i][j].get(t,F(0))+val*key[i]
 for row in out:
  for d in row:
   for key in list(d):
    if not d[key]:del d[key]
 return out
ACTION=['odd-base','odd-affine','scalar-kinetic','scalar-potential']
STRICT=ACTION+['operator-base','operator-affine','real-structure','pairing','profile']
def reconstruct(z):
 n,q,m=z['n'],z['q'],z['m'];N=n*q;ambient=2*n*q*q+m*m
 D=list(map(dec,z['D']));G=diag(list(map(dec,z['G'])));J=diag(list(map(dec,z['M'])));X=diag(list(map(dec,z['X'])));I,R=dec(z['I']),dec(z['R']);K=dec(z['K']);alpha=Z(*z['alpha'][0]);E=X@kron(I,q);P=E@kron(R,q)@inv(X)
 H=[]
 for d in D:
  b=J.H()@G@d;H.append((b-b.T()).scale(alpha))
 pv=potential_variations(poly(z['V']),m);powers=sorted(set(key for row in pv for d in row for key in d))
 def defects(u):
  x,s=unpack(u,n,q,m)
  hs=[];ds=[]
  for b in range(m):
   h=x.T()@H[b+1]+H[b+1]@x;d=comm(D[b+1],x)
   for a in range(m):h=h+H[a+1].scale(s.d[a][b]);d=d+D[a+1].scale(s.d[a][b])
   hs+=flat(h);ds+=flat(d)
  return {'odd-base':flat(x.T()@H[0]+H[0]@x),'odd-affine':hs,'scalar-kinetic':flat(s.T()@K+K@s),'scalar-potential':[sum((s.d[a][b]*Z(pv[a][b].get(power,F(0))) for a in range(m) for b in range(m)),Z()) for power in powers],'operator-base':flat(comm(D[0],x)),'operator-affine':ds,'real-structure':flat(J@x.C()-x@J),'pairing':flat(x.H()@G+G@x),'profile':flat((eye(N)-P)@x@E)}
 columns=[defects([Z(int(c==j)) for c in range(ambient)]) for j in range(ambient)]
 laws={key:trim(cols([c[key] for c in columns],len(columns[0][key]))) for key in STRICT}
 for key in STRICT:eq(laws[key],dec(z['laws'][key]),'independent '+key+' equations '+z['label'])
 A=join(laws,ACTION,ambient);T=join(laws,STRICT,ambient);B=kernel(T);AB=kernel(A);d=B.c
 eq(A,dec(z['action_equations']),'action-only equations');eq(T,dec(z['equations']),'strict same-object equations');eq(B,dec(z['basis']),'maximal REAL strict kernel');eq(AB,dec(z['action_basis']),'maximal REAL action-only kernel');eq(T@B,M(T.r,d),'strict basis annihilation');check(d==z['dimension'] and AB.c==z['action_dimension'],'rank-nullity dimensions')
 generators=[unpack(column(B,a),n,q,m) for a in range(d)];C={}
 expected={(a,b):[Z(*v) for v in vs] for a,b,vs in z['brackets']}
 gram=M(d,d)
 for a,(x,s) in enumerate(generators):
  check(all(not any(v) for v in defects(column(B,a)).values()),'all same-object laws on each computed generator')
  for b,(y,t) in enumerate(generators):
   vector=pack(comm(x,y),comm(s,t),n,q);coeff=solve(B,vector);C[a,b]=coeff
   eq(cols([coeff],d),cols([expected[a,b]],d),'bracket coordinates independently solved')
   eq(B@cols([coeff],d),cols([vector],ambient),'no projection: whole commutator reconstructed')
   gram.d[a][b]=Z(-(trace(x@y)+trace(s@t)).r)
 for a in range(d):
  for b in range(d):
   for c in range(d):
    jac=[sum((C[b,c][j]*C[a,j][k]+C[c,a][j]*C[b,j][k]+C[a,b][j]*C[c,j][k] for j in range(d)),Z()) for k in range(d)]
    check(not any(jac),'Jacobi identity on independently reconstructed bracket')
    check(not sum((C[a,b][j]*gram.d[j][c]+C[a,c][j]*gram.d[b][j] for j in range(d)),Z()),'ad invariant trace form')
 eq(gram,dec(z['gram']),'faithful joint representation trace Gram')
 if d:
  ad=M(d*d,d)
  for a in range(d):
   for b in range(d):
    for k in range(d):ad.d[a*d+k][b]=C[a,b][k]
  center=kernel(ad);der=cols([C[a,b] for a in range(d) for b in range(d)],d);derived_rank=rank(der)
  eq(center,dec(z['center']),'actual center kernel');check(derived_rank==z['derived_dimension'],'actual derived subalgebra rank');check(rank(dec(z['derived']))==derived_rank,'exported derived basis rank')
 else:check(z['center_dimension']==z['derived_dimension']==0,'zero algebra has zero center/derived dimension')
 certificate='ZERO_ALGEBRA' if not d else ('POSITIVE_DEFINITE_AD_INVARIANT_TRACE_FORM' if positive(gram) else 'NOT_CERTIFIED_BY_TRACE_FORM')
 check(certificate==z['compact_certificate'],'no forced compact real form')
 return dict(B=B,T=T,generators=generators,C=C,n=n,q=q,m=m,N=N,dimension=d)
def anomalies(z,results):
 s=results[z['symmetry_index']];d=s['dimension'];C=dec(z['chirality']);N=s['N'];eq(C@C,eye(N),'supplied chirality involution');check(rank(eye(N)+C)==z['positive'] and rank(eye(N)-C)==z['negative'],'complete grading split')
 linear=[];cubic={}
 expected={(a,b,c):Z(r,i) for a,b,c,r,i in z['cubic']}
 for a,(x,_) in enumerate(s['generators']):
  eq(comm(C,x),M(N,N),'grading preserves actual representation');value=trace(C@x);linear.append(value);check(value==Z(*z['linear'][a]),'mixed gravitational trace independently computed')
  for b,(y,_) in enumerate(s['generators']):
   for c,(v,_) in enumerate(s['generators']):cubic[a,b,c]=trace(C@x@(y@v+v@y));check(cubic[a,b,c]==expected[a,b,c],'actual cubic trace independently computed')
 for a in range(d):
  for b in range(d):
   check(not sum((s['C'][a,b][j]*linear[j] for j in range(d)),Z()),'linear Ward identity')
   for c in range(d):
    check(cubic[a,b,c]==cubic[b,a,c]==cubic[a,c,b],'cubic permutation symmetry')
    for e in range(d):check(not sum((s['C'][a,b][j]*cubic[j,c,e]+s['C'][a,c][j]*cubic[b,j,e]+s['C'][a,e][j]*cubic[b,c,j] for j in range(d)),Z()),'cubic Ward identity')
 check((not any(linear) and not any(cubic.values()))==z['local_zero'],'local cancellation is computed, not default success')
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);args=p.parse_args();ep=pathlib.Path(args.export);data=json.loads(ep.read_text());results=[reconstruct(z) for z in data['symmetries']]
 for z in data['anomalies']:anomalies(z,results)
 check(any(not z['local_zero'] for z in data['anomalies']),'nonzero anomaly control present');check(any(z['local_zero'] for z in data['anomalies']),'zero anomaly control present');check(any(z['action_dimension']>z['dimension'] for z in data['symmetries']),'action equality not upgraded to D/J/pairing compatibility');check(any(z['compact_certificate']=='NOT_CERTIFIED_BY_TRACE_FORM' for z in data['symmetries']),'indefinite/degenerate trace control present')
 receipt={'status':'PASS','schema':'S121_INDEPENDENT_EXACT_SAME_OBJECT_RECONSTRUCTION','counts':dict(counts),'symmetry_cases':len(results),'anomaly_cases':len(data['anomalies']),'dimensions':[{key:z[key] for key in ('label','dimension','action_dimension','center_dimension','derived_dimension','compact_certificate')} for z in data['symmetries']],'export_sha256':hashlib.sha256(ep.read_bytes()).hexdigest(),'scope':data['scope'],'finished_utc':datetime.datetime.now(datetime.timezone.utc).isoformat()};pathlib.Path(args.receipt).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2))
if __name__=='__main__':main()
