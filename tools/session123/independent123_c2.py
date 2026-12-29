#!/usr/bin/env python3
"""Independent exact completed-profile/action reconstruction.
Native geometry is full-object/SHA-bound to its prior independent certificate.
New profiles, J/G/D/H, nine-law kernels, leakage and right-source center are
reconstructed from original finite inputs. Sparse row assembly skips only exact
zeros; no producer equation, verdict, kernel or target SM table is a premise.
"""
import argparse,pathlib,json,sys,hashlib,copy,datetime,collections,itertools
root=pathlib.Path(__file__).resolve().parents[2];sys.path.insert(0,str(root/'tools/session123'))
import independent123_c1 as c
n=c.n;s=c.previous;M,Z,mm,eye,dec,inv,rank,kernel=c.M,c.Z,c.mm,c.eye,c.dec,c.inv,c.rank,c.kernel
counts=collections.Counter()
def ck(ok,label):
 counts['assertions']+=1
 if not ok:raise AssertionError(label)
def eq(a,b,label):
 counts['matrix_equalities']+=1;counts['matrix_entries']+=a.r*a.c;ck(a==b,label)
def enable_exact_zero_reuse():
 # Z is an immutable frozen dataclass. Reusing exact zero and applying only
 # 0+x=x, 0*x=0 and conjugate(real)=real avoids millions of Fraction(0)
 # allocations. The original Z arithmetic and elimination are unchanged.
 zero=Z();a=M(2,2,[[Z(1,1),zero],[Z(2),Z(3,-1)]]);b=M(2,2,[[Z(-1,-1),Z(2)],[zero,Z(1,1)]]);factor=Z(c.F(1,3),c.F(-2,5));want=[a+b,a-b,-a,a.scale(factor),a.scale(zero),a.C(),mm(a,b),inv(a)]
 def init(x,r,cols,rows=None):
  x.r,x.c=r,cols;x.d=[[zero]*cols for _ in range(r)] if rows is None else [row[:] for row in rows];assert len(x.d)==r and all(len(row)==cols for row in x.d)
 def add(x,y):
  assert (x.r,x.c)==(y.r,y.c)
  return M(x.r,x.c,[[u if not v else v if not u else u+v for u,v in zip(ar,br)] for ar,br in zip(x.d,y.d)])
 def scale(x,z):return M(x.r,x.c) if not z else M(x.r,x.c,[[v*z if v else zero for v in row] for row in x.d])
 def conjugate(x):return M(x.r,x.c,[[v.bar() if v.i else v for v in row] for row in x.d])
 M.__init__,M.__add__,M.scale,M.C=init,add,scale,conjugate
 got=[a+b,a-b,-a,a.scale(factor),a.scale(zero),a.C(),mm(a,b),inv(a)]
 for x,y in zip(got,want):eq(x,y,'exact-zero shortcut agrees with original standalone primitive')
 counts['exact_zero_primitive_crosschecks']=len(want)
def site(i,q,bar=False):return (i//q)*2*q+i%q+(q if bar else 0)
def blocks(a,b,c_,d,q):
 out=M(2*a.r,2*a.c)
 for i in range(a.r):
  for j in range(a.c):
   out.d[site(i,q)][site(j,q)]=a.d[i][j];out.d[site(i,q)][site(j,q,True)]=b.d[i][j];out.d[site(i,q,True)][site(j,q)]=c_.d[i][j];out.d[site(i,q,True)][site(j,q,True)]=d.d[i][j]
 return out
def double(a,q):return blocks(a,M(a.r,a.c),M(a.r,a.c),a.C(),q)
def profile(a,q,bar=True):
 out=M(2*a.r,2*a.c)
 for i in range(a.r):
  for j in range(a.c):out.d[site(i,q)][j]=a.d[i][j];out.d[site(i,q,True)][a.c+j]=a.d[i][j].bar() if bar else a.d[i][j]
 return out
def retract(a,q,bar=True):return profile(a.T(),q,bar).T()
def swap(r,eps):
 x=M(2*r,2*r)
 for i in range(r):x.d[i][r+i]=Z(1);x.d[r+i][i]=Z(eps)
 return x
def context(z):
 q=z['q'];N=z['n']*q;J=s.diag(list(map(dec,z['M'])));G=s.diag(list(map(dec,z['G'])));D=list(map(dec,z['D']));alpha=Z(*z['alpha'][0])
 if 'embedding' in z:E,R=dec(z['embedding']),dec(z['retraction'])
 else:
  f=s.diag(list(map(dec,z['X'])));E=mm(f,s.kron(dec(z['I']),q));R=mm(s.kron(dec(z['R']),q),inv(f))
 H=[]
 for d in D:
  b=mm(J.H(),mm(G,d));H.append((b-b.T()).scale(alpha))
 return dict(N=N,q=q,m=z['m'],J=J,G=G,D=D,H=H,E=E,R=R,K=dec(z['K']),V=z['V'],alpha=alpha)
def restricted(e,xs):
 # Stream exact nonzero real/imaginary coefficient rows instead of retaining
 # a dense collection of mostly-zero 2N^2 by parameter arrays for every law.
 N,m=e['N'],e['m'];p=len(xs)+m*m;D,H,J,G,E,R,K=[e[k] for k in ['D','H','J','G','E','R','K']];P=mm(E,R);variations=s.potential_variations(s.poly(e['V']),m);powers=sorted(set(k for row in variations for d in row for k in d));rows={k:{} for k in s.STRICT};zero=Z()
 def append(key,parts,col):
  offset=0
  for a in parts:
   for i,row in enumerate(a.d):
    for j,z in enumerate(row):
     if z:
      for part,val in enumerate((z.r,z.i)):
       if val:rows[key].setdefault(offset+2*(i*a.c+j)+part,[zero]*p)[col]=Z(val)
   offset+=2*a.r*a.c
 for col in range(p):
  x=xs[col] if col<len(xs) else M(N,N);t=M(m,m)
  if col>=len(xs):t.d[(col-len(xs))//m][(col-len(xs))%m]=Z(1)
  odd=[];op=[]
  for b in range(m):
   h=mm(x.T(),H[b+1])+mm(H[b+1],x);d=c.comm(D[b+1],x)
   for a in range(m):h=h+H[a+1].scale(t.d[a][b]);d=d+D[a+1].scale(t.d[a][b])
   odd.append(h);op.append(d)
  append('odd-base',[mm(x.T(),H[0])+mm(H[0],x)],col);append('odd-affine',odd,col);append('scalar-kinetic',[mm(t.T(),K)+mm(K,t)],col)
  for k,power in enumerate(powers):
   val=sum((t.d[a][b]*Z(variations[a][b].get(power,0)) for a in range(m) for b in range(m)),Z())
   if val:rows['scalar-potential'].setdefault(k,[zero]*p)[col]=val
  append('operator-base',[c.comm(D[0],x)],col);append('operator-affine',op,col);append('real-structure',[mm(J,x.C())-mm(x,J)],col);append('pairing',[mm(x.H(),G)+mm(G,x)],col);append('profile',[mm(eye(N)-P,mm(x,E))],col)
 laws={k:M(len(v),p,[v[i] for i in sorted(v)]) for k,v in rows.items()};A=s.join(laws,s.ACTION,p);T=s.join(laws,s.STRICT,p);B=kernel(T);AB=kernel(A);image=n.image(B.sub(0,len(xs),0,B.c));return dict(laws=laws,A=A,T=T,B=B,AB=AB,image=image,d=len(xs),p=p,m=m,N=N)
def original_fields(z,prior):
 src=z['source'];spin=c.native_spin(src,prior);a=z['action'];q=a['q'];U=dec(z['coefficient_to_spin']);ui=inv(U);ph=dec(src['phases']);hs=[];ls=[]
 for k,x in enumerate(spin):
  h=[];l=[]
  for v,f in enumerate(map(dec,a['X'])):
   f=mm(f,ui);fi=inv(f);l.append(mm(f,mm(x,fi)));h.append(mm(f,mm(x-eye(q).scale(Z(0,ph.d[v][k].r)),fi)))
  hs.append(s.diag(h));ls.append(s.diag(l))
 for got,want in zip(z['hom_fields'],hs):eq(dec(got),want,'original Hom fields from bit Clifford')
 for got,want in zip(z['left_fields'],ls):eq(dec(got),want,'original left fields from bit Clifford')
 return hs,ls

def expected(z,prior):
 original=z['original'];o=context(original['action']);q=o['q'];N=o['N'];eps=z['square'];ck(eps in (-1,1) and z['lift'] in ('OPERATOR','ODD_ACTION'),'explicit legal lift and sign');hs,ls=original_fields(original,prior);zero=M(N,N);J=blocks(zero,eye(N),eye(N).scale(Z(eps)),zero,q);G=double(o['G'],q);E=profile(o['E'],q);R=retract(o['R'],q);D=[]
 for d in o['D']:
  if z['lift']=='OPERATOR':D.append(double(d,q))
  else:
   t=mm(inv(o['J']),d);D.append(blocks(zero,t.C(),t.scale(Z(eps)),zero,q))
 e=dict(N=2*N,q=2*q,m=o['m'],J=J,G=G,E=E,R=R,D=D,K=o['K'],V=o['V'],alpha=o['alpha']);H=[]
 for d in D:
  b=mm(J.H(),mm(G,d));H.append((b-b.T()).scale(o['alpha']))
 e['H']=H;eq(mm(R,E),eye(E.c),'entire actual split completed profile');eq(mm(J,J.C()),eye(2*N).scale(Z(eps)),'completed J square');PJ=swap(o['E'].c,eps);eq(mm(J,E.C()),mm(E,PJ),'actual conjugated source/profile J square');eq(mm(J.H(),mm(G,J)),G.C(),'anti-isometry, not metric adoption');wrong=profile(o['E'],q,False);wr=retract(o['R'],q,False);naiveProfile=mm(eye(2*N)-mm(wrong,wr),mm(J,wrong.C()));hc=[double(x,q) for x in hs];lc=[double(x,q) for x in ls];ph=dec(original['source']['phases']);naive=[]
 for k,l in enumerate(lc):
  v=l.copy()
  for site_ in range(original['action']['n']):
   for i in range(2*q):v.d[site_*2*q+i][site_*2*q+i]=v.d[site_*2*q+i][site_*2*q+i]-Z(0,ph.d[site_][k].r)
  naive.append(v)
 print('  reconstruct maximal Hom',flush=True);he=restricted(e,hc);print('  reconstruct maximal left',flush=True);le=restricted(e,lc)
 print('  compare exact original/reduced kernels',flush=True)
 for key,xs,ce in [('hom',hs,he),('left',ls,le)]:
  old=restricted(o,xs);c.check_restriction(original[key],old)
  if z['lift']=='ODD_ACTION':c.same(old['AB'],ce['AB'],'exact action-only kernel preserved, not necessarily strict kernel')
  else:
   six=['scalar-kinetic','scalar-potential','operator-base','operator-affine','pairing','profile'];c.same(kernel(s.join(old['laws'],six,old['p'])),ce['B'],'operator completion strict kernel is EXACT six-law original kernel, no old-J restriction')
 if z['lift']=='ODD_ACTION':
  for k,d in enumerate(o['D']):
   raw=mm(o['J'].H(),mm(o['G'],d));low=(raw-raw.T()).C().scale(o['alpha']);eq(H[k],blocks(o['H'][k],zero,zero,low,q),'exact odd transport includes complex normalization')
 volume=eye(16)
 for a in range(0,10,2):volume=mm(volume,n.SP[n.PAIRS.index((a,a+1))])
 vl=[];ui=inv(dec(original['coefficient_to_spin']))
 for f in map(dec,original['action']['X']):
  f=mm(f,ui);vl.append(mm(f,mm(volume,inv(f))))
 vl=s.diag(vl);scalar=volume.d[0][0];leftVolume=double(vl,q);homVolume=double(vl.scale(Z(1)/scalar),q);naiveVolume=leftVolume.scale(Z(1)/scalar);globalDefect=mm(J,naiveVolume.C())-mm(naiveVolume,J);eq(homVolume,eye(2*N),'correct conjugated right source cancels primitive center');ck(rank(globalDefect)==2*N,'naive common right source breaks global J at full rank');leaks=[mm(d,E)-mm(E,mm(R,mm(d,E))) for d in D]
 return dict(e=e,hom=he,left=le,hc=hc,lc=lc,naive=naive,profile_J=PJ,naive_profile_J_defect=naiveProfile,left_volume=leftVolume,hom_volume=homVolume,naive_volume=naiveVolume,naive_global_J_defect=globalDefect,leaks=leaks)
def check(z,e):
 actual=context(z['equipment']);want=e['e']
 for k in ['J','G','E','R','K']:eq(actual[k],want[k],'actual completed equipment '+k)
 for k in ['D','H']:
  ck(len(actual[k])==len(want[k]),'all affine coefficients '+k)
  for x,y in zip(actual[k],want[k]):eq(x,y,'actual completed '+k)
 for x,y in zip(z['equipment']['H'],want['H']):eq(dec(x),y,'exported full raw odd Hessian')
 for k in ['hom','left']:c.check_restriction(z[k],e[k])
 for key,expectedKey in [('hom_fields','hc'),('left_fields','lc'),('naive_hom_fields','naive')]:
  ck(len(z[key])==len(e[expectedKey]),'complete native basis '+key)
  for x,y in zip(z[key],e[expectedKey]):eq(dec(x),y,'complete field '+key)
 for k in ['profile_J','naive_profile_J_defect','left_volume','hom_volume','naive_volume','naive_global_J_defect']:eq(dec(z[k]),e[k],'actual '+k)
 ck(len(z['operator_leakages'])==len(e['leaks']),'all operator leakages')
 for x,y in zip(z['operator_leakages'],e['leaks']):eq(dec(x),y,'actual operator leakage')
 ck(z['operator_preserves']==all(not any(v for row in a.d for v in row) for a in e['leaks']),'no false profile operator descent')
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);args=p.parse_args();enable_exact_zero_reuse();ep=pathlib.Path(args.export);data=json.loads(ep.read_text());pp=root/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';v=json.loads((root/'docs/audit/session123/VERIFICATION.json').read_text());ck(hashlib.sha256(pp.read_bytes()).hexdigest()==v['accepted_independent_native']['receipt']['export_sha256'],'inherited independent native geometry SHA pin');prior={x['source']['complex']:x['source'] for x in json.loads(pp.read_text())['configurations']};es=[]
 for z in data['cases']:print('S123C2',z['label'],flush=True);e=expected(z,prior);check(z,e);es.append(e)
 ck(len(es)==4 and {(z['lift'],z['square']) for z in data['cases']}=={('OPERATOR',-1),('OPERATOR',1),('ODD_ACTION',-1),('ODD_ACTION',1)},'all four actual lift/sign combinations');ck(any(rank(x['naive_profile_J_defect']) for x in es),'actual complex-profile counterexample');ck(any(not z['operator_preserves'] for z in data['cases']),'operator leakage retained as real boundary');positive=dict(counts);neg=[]
 def reject(label,index,change):
  z=copy.deepcopy(data['cases'][index]);change(z)
  try:check(z,es[index])
  except (AssertionError,KeyError,IndexError,ValueError):neg.append(label);return
  raise AssertionError('corruption survived '+label)
 reject('wrong_conjugate_profile',0,lambda z:c.bump(z['equipment']['embedding']));reject('wrong_profile_retraction',0,lambda z:c.bump(z['equipment']['retraction']));reject('wrong_J_sign',0,lambda z:c.bump(z['equipment']['M'][0]));reject('wrong_metric',0,lambda z:c.bump(z['equipment']['G'][0]));reject('wrong_operator_lift',0,lambda z:c.bump(z['equipment']['D'][0]));reject('wrong_full_Hessian',0,lambda z:c.bump(z['equipment']['H'][0]));reject('wrong_Hom_kernel',0,lambda z:c.wreck_kernel(z['hom']['basis']));reject('missing_profile_law',0,lambda z:z['hom']['laws'].pop('profile'));reject('naive_right_source',0,lambda z:z.update(hom_fields=z['naive_hom_fields']));reject('hide_profile_conjugation_defect',1,lambda z:z['naive_profile_J_defect'].update(entries=[]));reject('hide_operator_leakage',2,lambda z:z.update(operator_preserves=True));reject('hide_global_right_phase',0,lambda z:z['naive_global_J_defect'].update(entries=[]))
 rebase=copy.deepcopy(data['cases'][0]);
 for x in rebase['hom']['basis']['entries']:
  if x[1]==0:x[2]=str(2*c.F(x[2]));x[3]=str(2*c.F(x[3]))
 check(rebase,es[0]);out={'status':'PASS','cases':len(es),'positive_counts':positive,'corruptions_rejected':neg,'legitimate_basis_changes_accepted':1,'export_sha256':hashlib.sha256(ep.read_bytes()).hexdigest(),'prior_native_geometry_reuse':'Full-object and SHA equality to prior independent geometry; no fresh isotropy re-solve','dimensions':[{'label':z['label'],'Hom':z['hom']['dimension'],'left':z['left']['dimension'],'native_ray':z['original']['source']['ray_dimension'],'operator_preserves':z['operator_preserves']} for z in data['cases']],'scope':data['scope'],'utc':datetime.datetime.now(datetime.timezone.utc).isoformat()};pathlib.Path(args.receipt).write_text(json.dumps(out,indent=2)+'\n');print(json.dumps(out,indent=2))
if __name__=='__main__':main()
