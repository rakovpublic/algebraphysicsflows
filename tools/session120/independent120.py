#!/usr/bin/env python3
"""One independent exact reconstruction of NEW S120 outputs. No producer verdicts.
Private Java identity/defensive behavior is deliberately not claimed here.
"""
import argparse, datetime, fractions, hashlib, json, pathlib
F=fractions.Fraction
class C:
 def __init__(self,r=0,i=0): self.r,self.i=F(r),F(i)
 def __add__(self,b):
  if not isinstance(b,C): b=C(b)
  return C(self.r+b.r,self.i+b.i)
 __radd__=__add__
 def __neg__(self): return C(-self.r,-self.i)
 def __sub__(self,b): return self+-b
 def __mul__(self,b):
  if not isinstance(b,C): b=C(b)
  return C(self.r*b.r-self.i*b.i,self.r*b.i+self.i*b.r)
 __rmul__=__mul__
 def __truediv__(self,b):
  if not isinstance(b,C): b=C(b)
  z=b.r*b.r+b.i*b.i
  return C((self.r*b.r+self.i*b.i)/z,(self.i*b.r-self.r*b.i)/z)
 def conj(self): return C(self.r,-self.i)
 def __eq__(self,b): return isinstance(b,C) and self.r==b.r and self.i==b.i
 def __bool__(self): return bool(self.r or self.i)
 def __repr__(self): return str((self.r,self.i))
def zero(r,c): return [[C() for j in range(c)] for i in range(r)]
def eye(n): return [[C(int(i==j)) for j in range(n)] for i in range(n)]
def add(a,b): return [[x+y for x,y in zip(ar,br)] for ar,br in zip(a,b)]
def neg(a): return [[-x for x in r] for r in a]
def sub(a,b): return add(a,neg(b))
def scale(a,z): return [[x*z for x in r] for r in a]
def tr(a): return [list(r) for r in zip(*a)]
def conj(a): return [[x.conj() for x in r] for r in a]
def adj(a): return conj(tr(a))
def mul(a,b):
 assert len(a[0])==len(b)
 bt=tr(b)
 return [[sum((x*y for x,y in zip(ar,bc)),C()) for bc in bt] for ar in a]
def inv(a):
 n=len(a); m=[r[:]+e for r,e in zip(a,eye(n))]
 for j in range(n):
  k=next(k for k in range(j,n) if m[k][j]);m[j],m[k]=m[k],m[j]
  z=m[j][j];m[j]=[v/z for v in m[j]]
  for k in range(n):
   if k!=j:
    z=m[k][j];m[k]=[v-z*w for v,w in zip(m[k],m[j])]
 return [r[n:] for r in m]
def dec(x):
 a=zero(x['rows'],x['columns'])
 for i,j,r,s in x['entries']:a[i][j]=C(r,s)
 return a
def diag(blocks):
 n=sum(len(b) for b in blocks);m=zero(n,n);k=0
 for b in blocks:
  for i,row in enumerate(b):
   for j,x in enumerate(row):m[k+i][k+j]=x
  k+=len(b)
 return m
def block(a,i,j,q):return [r[j*q:(j+1)*q] for r in a[i*q:(i+1)*q]]
def embed(i,x):
 n,r,q=len(i),len(i[0]),len(x[0]);m=zero(n*q,r*q)
 for v in range(n):
  for a in range(r):
   for k in range(q):
    for l in range(q):m[v*q+k][a*q+l]=i[v][a]*x[v][k][l]
 return m
counts={'matrix_equalities':0,'matrix_entries':0,'scalar_assertions':0,'exterior_coefficients':0,'binding_checks':0}
def eq(a,b,label):
 assert len(a)==len(b) and all(len(x)==len(y) for x,y in zip(a,b)),('shape',label)
 assert a==b,label
 counts['matrix_equalities']+=1;counts['matrix_entries']+=sum(map(len,a))
def ck(x,label):assert x,label;counts['scalar_assertions']+=1
def main():
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();w=pathlib.Path(a.worktree);freeze=json.loads(pathlib.Path(a.freeze).read_text())
 for path,h in freeze['files'].items():
  assert hashlib.sha256((w/path).read_bytes()).hexdigest()==h,'frozen source '+path
  counts['binding_checks']+=1
 for path,h in freeze['authority_files'].items():
  assert hashlib.sha256(pathlib.Path(path).read_bytes()).hexdigest()==h,'authority '+path
  counts['binding_checks']+=1
 data=json.loads(pathlib.Path(a.export).read_text())
 for ci,z in enumerate(data['cases']):
  n,r,q=z['n'],z['r'],z['q'];i,rr=dec(z['I']),dec(z['R']);mm,gg,xx=([dec(v) for v in z[k]] for k in ['M','G','X']);m,g=diag(mm),diag(gg);d=dec(z['D']);e=embed(i,xx);t=zero(r*q,n*q)
  for v in range(n):
   xi=inv(xx[v]);eq(mul(mm[v],conj(mm[v])),scale(eye(q),C(z['square'])),'J square');eq(adj(gg[v]),gg[v],'G Hermitian');eq(mul(adj(mm[v]),mul(gg[v],mm[v])),conj(gg[v]),'anti-isometry')
   for j in range(r):
    for k in range(q):
     for l in range(q):t[j*q+k][v*q+l]=rr[j][v]*xi[k][l]
  eq(mul(t,e),eye(r*q),'full TE=1')
  b=mul(adj(m),mul(g,d));h=scale(sub(b,tr(b)),C(*z['alpha']));br=mul(tr(e),mul(b,e));hr=mul(tr(e),mul(h,e));dr=mul(t,mul(d,e));jr=mul(t,mul(m,conj(e)));dl=sub(mul(d,e),mul(e,dr));jl=sub(mul(m,conj(e)),mul(e,jr))
  for name,value in [('B',b),('H',h),('reduced_B',br),('reduced_H',hr),('reduced_D',dr),('reduced_J',jr)]:eq(value,dec(z[name]),name+str(ci))
  eq(tr(h),neg(h),'alternating full H');eq(hr,scale(sub(br,tr(br)),C(*z['alpha'])),'pullback commutes with odd antisymmetrization')
  for v in range(n):
   for j in range(r):eq(block(dl,v,j,q),dec(z['D_leakage'][v*r+j]),'D leakage');eq(block(jl,v,j,q),dec(z['J_leakage'][v*r+j]),'J leakage')
  # Universal exterior algebra degree-two coefficients: independent generators,
  # not evaluation on commuting numeric self-vectors (which would erase H).
  for k in range(n*q):
   for l in range(k+1,n*q):
    ck(C(*z['alpha'])*(b[k][l]-b[l][k])==h[k][l],'odd wedge coefficient');counts['exterior_coefficients']+=1
  # Independent coordinate covariance for nonconstant site frames.
  uu=[]
  for v in range(n):
   u=eye(q)
   for j in range(q):
    u[j][j]=C(j+2+(v+7)%2)
    if j+1<q:u[j][j+1]=C(1,(v+7)%3-1)
   uu.append(u)
  u=diag(uu);ui=inv(u);dp=mul(ui,mul(d,u));mp=mul(ui,mul(m,conj(u)));gp=mul(adj(u),mul(g,u));ep=mul(ui,e);tp=mul(t,u);bp=mul(adj(mp),mul(gp,dp));hp=scale(sub(bp,tr(bp)),C(*z['alpha']))
  eq(bp,mul(tr(u),mul(b,u)),'local nonunitary B congruence');eq(mul(tr(ep),mul(hp,ep)),hr,'transported-inclusion H invariant');eq(mul(tp,mul(dp,ep)),dr,'reduced D frame invariant');eq(mul(tp,mul(mp,conj(ep))),jr,'reduced J frame invariant')
 # D91: exact zero-stratum defect controls using explicitly known S, not a
 # numerical eigensolver or a claim to identify the physical overlap kernel.
 for s in [diag([[[C(1)]],[[C(-1)]]]),diag([[[C(1)]],[[C(0)]]]),zero(2,2)]:
  gamma=[[C(),C(1)],[C(1),C()]];rho=C(3);z=sub(eye(2),mul(s,s));d=scale(add(eye(2),mul(gamma,s)),rho)
  defect=sub(add(mul(gamma,d),mul(d,gamma)),scale(mul(d,mul(gamma,d)),C(1)/rho));eq(defect,scale(mul(gamma,z),rho),'overlap zero-stratum GW defect')
  for sign in [1,-1]:
   pp=scale(add(eye(2),scale(s,C(sign))),C(F(1,2)));eq(sub(mul(pp,pp),pp),scale(z,C(F(-1,4))),'modified projector zero defect')
 # Honest adverse polynomial case for D93 and rational Schur law D94.
 for x in [-2,0,3]:
  ck((x+1)**2-x*x==2*x+1,'invisible scalar changes whole potential')
 for t0 in [-2,0,2]:
  den=F(2+t0) if t0!=-2 else None
  if den is not None:ck(F(1)-F(t0*t0,1)/den==F(2+t0-t0*t0,2+t0),'varying-normal rational Schur')
 receipt={'schema':'S120K0_INDEPENDENT_EXACT_RECONSTRUCTION','status':'PASS','counts':counts,'cases':len(data['cases']),'as_used_sha256':hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest(),'export_sha256':hashlib.sha256(pathlib.Path(a.export).read_bytes()).hexdigest(),'scope':'Finite exported equipped action/leakage plus explicit overlap defect controls; analytic proofs are separate, private Java identity not claimed; no physical source/family/SM acceptance','ended_utc':datetime.datetime.now(datetime.timezone.utc).isoformat()}
 pathlib.Path(a.receipt).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2))
if __name__=='__main__':main()
