#!/usr/bin/env python3
"""One NEW C1 exact reconstruction. No predecessor verifier/test is imported.
Explicit matrix shapes include 0 x m and n x 0. Input I/native cochain maps
are consumed as exported native library data, not re-derived physical geometry.
"""
import argparse,datetime,hashlib,json,pathlib
from fractions import Fraction as F
from dataclasses import dataclass
@dataclass(frozen=True)
class Z:
 r:F=F(0)
 i:F=F(0)
 def __post_init__(self):object.__setattr__(self,'r',F(self.r));object.__setattr__(self,'i',F(self.i))
 def __add__(a,b):
  if not isinstance(b,Z):b=Z(b)
  return Z(a.r+b.r,a.i+b.i)
 __radd__=__add__
 def __neg__(a):return Z(-a.r,-a.i)
 def __sub__(a,b):return a+-b
 def __mul__(a,b):
  if not isinstance(b,Z):b=Z(b)
  return Z(a.r*b.r-a.i*b.i,a.r*b.i+a.i*b.r)
 __rmul__=__mul__
 def __truediv__(a,b):
  if not isinstance(b,Z):b=Z(b)
  den=b.r*b.r+b.i*b.i
  return Z((a.r*b.r+a.i*b.i)/den,(a.i*b.r-a.r*b.i)/den)
 def bar(a):return Z(a.r,-a.i)
 def __bool__(a):return bool(a.r or a.i)
class M:
 def __init__(a,r,c,rows=None):
  a.r,a.c=r,c;a.d=[[Z() for j in range(c)] for i in range(r)] if rows is None else [row[:] for row in rows]
  assert len(a.d)==r and all(len(row)==c for row in a.d)
 def copy(a):return M(a.r,a.c,a.d)
 def __add__(a,b):
  assert (a.r,a.c)==(b.r,b.c)
  return M(a.r,a.c,[[x+y for x,y in zip(ar,br)] for ar,br in zip(a.d,b.d)])
 def __neg__(a):return a.scale(Z(-1))
 def __sub__(a,b):return a+-b
 def scale(a,z):return M(a.r,a.c,[[v*z for v in row] for row in a.d])
 def __matmul__(a,b):
  assert a.c==b.r,('shape',a.r,a.c,b.r,b.c)
  bt=b.T();return M(a.r,b.c,[[sum((x*y for x,y in zip(ar,bc)),Z()) for bc in bt.d] for ar in a.d])
 def T(a):return M(a.c,a.r,[[a.d[i][j] for i in range(a.r)] for j in range(a.c)])
 def C(a):return M(a.r,a.c,[[v.bar() for v in row] for row in a.d])
 def H(a):return a.T().C()
 def put(a,r,c,b):
  for i,row in enumerate(b.d):
   for j,v in enumerate(row):a.d[r+i][c+j]=v
  return a
 def sub(a,r,n,c,m):return M(n,m,[row[c:c+m] for row in a.d[r:r+n]])
 def iszero(a):return not any(v for row in a.d for v in row)
 def __eq__(a,b):return isinstance(b,M) and (a.r,a.c,a.d)==(b.r,b.c,b.d)
def eye(n):
 a=M(n,n)
 for i in range(n):a.d[i][i]=Z(1)
 return a
def dec(x):
 a=M(x['rows'],x['columns'])
 for i,j,r,s in x['entries']:a.d[i][j]=Z(r,s)
 return a
def kron(a,q):
 b=M(a.r*q,a.c*q)
 for i in range(a.r):
  for j in range(a.c):
   for k in range(q):b.d[i*q+k][j*q+k]=a.d[i][j]
 return b
def rref(a):
 b=a.copy();piv=[];i=0
 for j in range(b.c):
  candidates=[k for k in range(i,b.r) if b.d[k][j]]
  if not candidates:continue
  k=candidates[0];b.d[i],b.d[k]=b.d[k],b.d[i];z=b.d[i][j];b.d[i]=[v/z for v in b.d[i]]
  for k in range(b.r):
   if k!=i:
    z=b.d[k][j];b.d[k]=[x-z*y for x,y in zip(b.d[k],b.d[i])]
  piv.append(j);i+=1
  if i==b.r:break
 return b,piv
def rank(a):return len(rref(a)[1])
def kernel(a):
 rr,pv=rref(a);free=[j for j in range(a.c) if j not in pv];k=M(a.c,len(free))
 for j,f in enumerate(free):
  k.d[f][j]=Z(1)
  for i,p in enumerate(pv):k.d[p][j]=-rr.d[i][f]
 return k
def inv(a):
 assert a.r==a.c
 aug=M(a.r,2*a.c).put(0,0,a).put(0,a.c,eye(a.r));rr,pv=rref(aug);assert pv==list(range(a.r));return rr.sub(0,a.r,a.c,a.c)
def catrows(*blocks):
 c=blocks[0].c;out=M(sum(b.r for b in blocks),c);off=0
 for b in blocks:assert b.c==c;out.put(off,0,b);off+=b.r
 return out
counts={'matrix_equalities':0,'matrix_entries':0,'scalar_assertions':0,'polynomial_equalities':0,'binding_checks':0}
def eq(a,b,label):
 assert a==b,label;counts['matrix_equalities']+=1;counts['matrix_entries']+=a.r*a.c
 return a
def ck(x,label):assert x,label;counts['scalar_assertions']+=1
def peq(a,b,label):assert a==b,label;counts['polynomial_equalities']+=1
def act(z):
 n,r,q=z['n'],z['r'],z['q'];i,m,g,x,d=(dec(z[k]) for k in ['I','M','G','X','D']);b=m.H()@g@d;h=(b-b.T()).scale(Z(*z['alpha']));e=x@kron(i,q);hr=e.T()@h@e
 eq(h,dec(z['H']),'new full Hessian from input D/J/G/alpha');eq(hr,dec(z['reduced_H']),'new reduced odd Hessian')
 return {'n':n,'r':r,'q':q,'I':i,'M':m,'G':g,'X':x,'D':d,'B':b,'H':h,'E':e,'HR':hr,'alpha':Z(*z['alpha'])}
def singular(z):
 a=act(z);q=a['q'];n=a['n']*q;l=a['r']*q;m=n-l;nn=kernel(a['I'].H());eq(nn,dec(z['source_N']),'actual counting complement basis')
 s0=M(a['n'],a['n']).put(0,0,a['I']).put(0,a['r'],nn);s=a['X']@kron(s0,q);si=inv(s);eq(s,dec(z['split']),'full X-framed source split');eq(si,dec(z['inverse_split']),'inverse full split');blocks=s.T()@a['H']@s;eq(blocks,dec(z['desired_blocks']),'fixture block realization, not a physical source choice')
 aa,b,c,e=(blocks.sub(0,l,0,l),blocks.sub(0,l,l,m),blocks.sub(l,m,0,l),blocks.sub(l,m,l,m));eq(e,dec(z['normal']),'normal coefficient');pv=rref(e)[1];nr=len(pv);ck(pv==z['normal_pivots'],'computed principal pivot indices');ck(nr==z['normal_rank'],'computed normal rank');z0=kernel(e);eq(z0,dec(z['normal_kernel']),'full normal kernel')
 ep=M(nr,nr,[[e.d[i][j] for j in pv] for i in pv]);f=M(m,m);ei=inv(ep)
 for i,pi in enumerate(pv):
  for j,pj in enumerate(pv):f.d[pi][pj]=ei.d[i][j]
 eq(f,dec(z['partial_inverse']),'computed principal partial inverse');eq(e@f@e,e,'EFE=E');eq(f@e@f,f,'FEF=F');eq(f.T(),-f,'alternating partial inverse');eq(e@z0,M(m,z0.c),'all null normal fields retained')
 compat=z0.T()@c;schur=aa-b@f@c;k=l+z0.c;saddle=M(k,k).put(0,0,schur).put(0,l,b@z0).put(l,0,compat);lift=s@M(n,k).put(0,0,eye(l)).put(l,0,-(f@c)).put(l,l,z0)
 for name,value in [('compatibility',compat),('schur',schur),('saddle',saddle),('lift',lift)]:eq(value,dec(z[name]),name)
 eq(lift.T()@a['H']@lift,saddle,'full saddle action pullback');ker=kernel(saddle);eq(ker,dec(z['kernel']),'retained Euler kernel');eq(lift@ker,dec(z['full_kernel']),'full Euler kernel reconstruction');eq(a['H']@lift@ker,M(n,ker.c),'full Euler equations');ck(rank(a['H'])==nr+rank(saddle),'full stationary rank identity');ck(kernel(a['H']).c==ker.c,'full kernel surjectivity dimension');ck(rank(lift)==k,'stationary lift injective')
 # Stronger complete congruence: no pseudoinverse deletion of null fields.
 u=M(m,nr)
 for j,p in enumerate(pv):u.d[p][j]=Z(1)
 total=M(n,n).put(0,0,lift).put(0,k,s@M(n,nr).put(l,0,u));diag=M(n,n).put(0,0,saddle).put(k,k,ep)
 eq(total.T()@a['H']@total,diag,'full nondegenerate-plus-retained congruence');ck(rank(total)==n,'complete invertible stationary change of variables')
 if z['label']=='zero_normal_coupled':ck(not compat.iszero(),'null normals really impose constraints')
 if z['label']=='empty_normal':ck(m==0 and z0.c==0,'zero-row normal shape retained')
 if z['label']=='full_normal_nonsingular_schur':ck(ker.c==0,'zero-column stationary kernel exercised')
 return a

def arrow(z):
 c,f=act(z['coarse']),act(z['fine']);q=c['q'];j=dec(z['J_native']);tn=inv(c['I'].H()@c['I'])@c['I'].H()@j@f['I'];eq(tn,dec(z['T_native']),'native family map in the actual generated image');a=c['X']@kron(j,q)@inv(f['X']);t=kron(tn,q)
 od=a@f['D']-c['D']@a;jd=c['M']@a.C()-a@f['M'];gd=f['G']-a.H()@c['G']@a;bd=f['B']-a.T()@c['B']@a;hd=f['H']-a.T()@c['H']@a;rd=f['HR']-t.T()@c['HR']@t;inc=a@f['E']-c['E']@t
 for name,value in [('A',a),('T',t),('inclusion_defect',inc),('D_defect',od),('J_defect',jd),('G_defect',gd),('B_defect',bd),('H_defect',hd),('reduced_H_defect',rd)]:eq(value,dec(z[name]),'native arrow '+name)
 eq(inc,M(c['n']*q,f['r']*q),'native cochain inclusion commutes')
 eq(bd,f['M'].H()@gd@f['D']+f['M'].H()@a.H()@c['G']@od-jd.H()@c['G']@c['D']@a,'exact D/J/G three-defect decomposition')
 eq(hd,(bd-bd.T()).scale(f['alpha'])+(a.T()@(c['B']-c['B'].T())@a).scale(f['alpha']-c['alpha']),'normalization-aware odd defect decomposition')
 eq(rd,f['E'].T()@hd@f['E'],'reduced defect is full defect on actual image')
 if z['label']=='full_action_pulled_despite_pairing_defect':ck(hd.iszero() and not gd.iszero(),'metric compatibility sufficient but not necessary for this odd action')
 if z['label']=='rank_losing_nondegenerate_reduced_action_fails':ck(rank(f['HR'])==f['HR'].c and rank(t)<f['HR'].c and not rd.iszero(),'actual reduced rank loss obstructs action descent')
 if z['label']=='simultaneous_full_D_J_G_frame_compatibility':ck(od.iszero() and jd.iszero() and gd.iszero() and hd.iszero(),'simultaneous D/J/G compatibility implies action compatibility at equal alpha')
 if z['label']=='normalization_not_silently_identified':ck(bd.iszero() and not hd.iszero(),'normalization really matters')
 return {'A':a,'T':t,'D':od,'J':jd,'G':gd,'B':bd,'H':hd,'R':rd,'jnative':j,'tnative':tn}
def composition(z):
 a,b,c=(arrow(z[k]) for k in ['first','next','composite']);eq(c['A'],a['A']@b['A'],'ordered full map composition');eq(c['T'],a['T']@b['T'],'ordered reduced map composition');eq(c['jnative'],a['jnative']@b['jnative'],'actual native cochain composite');eq(c['tnative'],a['tnative']@b['tnative'],'actual native family composite')
 eq(c['D'],a['A']@b['D']+a['D']@b['A'],'D defect composite');eq(c['J'],a['J']@b['A'].C()+a['A']@b['J'],'J defect composite');eq(c['G'],b['G']+b['A'].H()@a['G']@b['A'],'pairing defect composite')
 for name in ['B','H']:eq(c[name],b[name]+b['A'].T()@a[name]@b['A'],name+' defect composite')
 eq(c['R'],b['R']+b['T'].T()@a['R']@b['T'],'reduced H defect composite')
def poly(z):return {tuple(p):F(v) for p,v in z['terms'] if F(v)}
def padd(a,b):
 c=dict(a)
 for k,v in b.items():
  c[k]=c.get(k,F(0))+v
  if not c[k]:del c[k]
 return c
def pmul(a,b):
 c={}
 for p,v in a.items():
  for q,w in b.items():
   k=tuple(x+y for x,y in zip(p,q));c[k]=c.get(k,F(0))+v*w
 return {k:v for k,v in c.items() if v}
def partial(p,j):return {tuple(x-(i==j) for i,x in enumerate(e)):v*e[j] for e,v in p.items() if e[j]}
def substitute_linear(p,s):
 result={}
 for powers,v in p.items():
  term={tuple([0]*s.c):v}
  for j,power in enumerate(powers):
   linear={tuple(int(k==c) for k in range(s.c)):s.d[j][c].r for c in range(s.c) if s.d[j][c]}
   for dummy in range(power):term=pmul(term,linear)
  result=padd(result,term)
 return result
def scalar(z):
 base=act(z['base']);cs=[act(a) for a in z['interactions']];m=len(cs);n=base['H'].r;fm=M(n*(n-1),m)
 for col,a in enumerate(cs):
  for key in ['I','M','G','X']:eq(a[key],base[key],'same finite affine action data '+key)
  row=0
  for i in range(n):
   for j in range(i+1,n):fm.d[row][col]=Z(a['H'].d[i][j].r);fm.d[row+1][col]=Z(a['H'].d[i][j].i);row+=2
 k=dec(z['kinetic']);eq(k,k.T(),'real symmetric kinetic input');eq(k,k.C(),'kinetic coefficients are real');p=poly(z['potential']);ders=[partial(p,j) for j in range(m)];mons=sorted(set().union(*(d.keys() for d in ders)));ck([list(key) for key in mons]==z['derivative_monomials'],'complete derivative monomial union');pm=M(len(mons),m,[[Z(d.get(key,F(0))) for d in ders] for key in mons]);a=catrows(fm,k,pm);rr,pv=rref(a);t=len(pv);rad=kernel(a);q=rr.sub(0,t,0,m);s=M(m,t)
 for j,i in enumerate(pv):s.d[i][j]=Z(1)
 kq=s.T()@k@s;hqs=[]
 for c in range(t):
  h=M(n,n)
  for j in range(m):h=h+cs[j]['H'].scale(s.d[j][c])
  hqs.append(h)
 for name,value in [('fermion_equations',fm),('potential_equations',pm),('equations',a),('radical',rad),('Q',q),('S',s),('quotient_kinetic',kq)]:eq(value,dec(z[name]),'whole specified scalar action '+name)
 ck(rank(fm)==z['fermion_rank'],'real fermion rank, not complex scalar rank');ck(rad.c==z['radical_dimension'] and t==z['quotient_dimension'],'maximal scalar radical/quotient dimensions');eq(a@rad,M(a.r,rad.c),'all local scalar invisibility equations');eq(k@rad,M(m,rad.c),'kinetic invisibility');eq(q@rad,M(t,rad.c),'quotient kernel');eq(q@s,eye(t),'actual quotient section');eq(k,q.T()@kq@q,'complete kinetic reconstruction')
 for c,h in enumerate(hqs):eq(h,dec(z['quotient_H'][c]),'quotient full odd coefficient')
 for j in range(m):
  h=M(n,n)
  for c in range(t):h=h+hqs[c].scale(q.d[c][j])
  eq(h,cs[j]['H'],'full fermion action reconstruction, not only profile')
 pq=substitute_linear(p,s)
 if t:peq(pq,poly(z['quotient_potential']),'exact nonlinear quotient potential')
 else:ck(z['quotient_potential'] is None and all(sum(key)==0 for key in p),'honest point quotient');peq(pq,{():F(z['constant'])} if F(z['constant']) else {},'point potential value')
 peq(p,substitute_linear(pq,q),'whole potential exact reconstruction')
 if z['label']=='profile_invisible_full_fermion_visible':ck(cs[0]['HR'].iszero() and rank(fm)==1 and t==1,'profile-only false scalar deletion rejected')
 if z['label']=='real_scalar_coordinates_distinguish_H_and_iH':ck(rank(fm)==2,'real versus complex scalar radical distinguished')

def main():
 p=argparse.ArgumentParser();p.add_argument('--worktree',required=True);p.add_argument('--freeze',required=True);p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);args=p.parse_args();w=pathlib.Path(args.worktree);fp=pathlib.Path(args.freeze);freeze=json.loads(fp.read_text());assert freeze['epoch']=='S120C1K0'
 for name,h in freeze['files'].items():
  assert hashlib.sha256((w/name).read_bytes()).hexdigest()==h,'frozen continuation input '+name;counts['binding_checks']+=1
 for name,h in freeze['authority_files'].items():
  assert hashlib.sha256(pathlib.Path(name).read_bytes()).hexdigest()==h,'authority input '+name;counts['binding_checks']+=1
 ep=pathlib.Path(args.export);data=json.loads(ep.read_text())
 for z in data['singular']:singular(z)
 for z in data['arrows']:arrow(z)
 composition(data['composition'])
 for z in data['scalar']:scalar(z)
 receipt={'schema':'S120C1K0_NEW_INDEPENDENT_EXACT_RECONSTRUCTION','status':'PASS','counts':counts,'cases':{'singular':len(data['singular']),'native_arrows':len(data['arrows'])+3,'scalar':len(data['scalar'])},'as_used_sha256':hashlib.sha256(fp.read_bytes()).hexdigest(),'export_sha256':hashlib.sha256(ep.read_bytes()).hexdigest(),'predecessor_acceptance_called':False,'scope':'NEW specified finite actions only. Native I/cochain maps are consumed inputs; private Java owner/identity/defensive controls remain Java-only. No actual physical source identification, full P7 repair, uniform three, one-Higgs, or full S.','ended_utc':datetime.datetime.now(datetime.timezone.utc).isoformat()}
 pathlib.Path(args.receipt).write_text(json.dumps(receipt,indent=2)+'\n');print(json.dumps(receipt,indent=2))
if __name__=='__main__':main()
