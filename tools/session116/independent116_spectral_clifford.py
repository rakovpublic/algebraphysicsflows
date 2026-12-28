#!/usr/bin/env python3
"""New E0 reconstruction. Import ONLY existing sparse arithmetic definitions;
never invoke a predecessor run()/main()/test/checker cohort. All counters fresh.
Old A5/A2/90 matrices are immutable matched bases, not a replayed Lie census.
"""
import argparse,json,pathlib,hashlib,time,traceback
from independent116_continuation import F,Z,ONE,II,C,plus,minus,times,bar,div,add,neg,sub,scale,conj,transpose,adj,mul,comm,eye,block,unpack,eq,scalar,sem,inverse,masks,exterior_lie,linear,EV,OD
for k in C:C[k]=0
def fromcols(cols):return{(i,j):v for j,c in enumerate(cols) for (i,t),v in c.items()}
def hload(h):return(h['chirality'],unpack(h['even']),unpack(h['odd']))
def heq(a,b,label):scalar(a[0]==b[0],label+' chirality');eq(a[1],b[1],16,2,label+' even');eq(a[2],b[2],16,2,label+' odd')
def hadd(a,b):
 scalar(a[0]==b[0],'same chiral sum');return(a[0],add(a[1],b[1]),add(a[2],b[2]))
def hscale(a,z):return(a[0],scale(a[1],z),scale(a[2],z))
def hinternal(m,h):return(h[0],mul(block(m,EV,EV),h[1]),mul(block(m,OD,OD),h[2]))
def hspace(m,h,flip=False):
 se=0 if h[0]==1 else 2;so=2-se;te=2-se if flip else se;to=2-so if flip else so
 return(-h[0] if flip else h[0],mul(h[1],transpose(block(m,[te,te+1],[se,se+1]))),mul(h[2],transpose(block(m,[to,to+1],[so,so+1]))))
def hcharge(r,c4,h):
 se=0 if h[0]==1 else 2;so=2-se
 e=mul(block(r,EV,OD),mul(conj(h[2]),transpose(block(c4,[se,se+1],[so,so+1]))));o=mul(block(r,OD,EV),mul(conj(h[1]),transpose(block(c4,[so,so+1],[se,se+1]))));return(h[0],e,o)
def dirac(h,partials,potential,omega,g4):
 total=(-h[0],{},{});
 for mu in range(4):
  spin={};k=0
  for a in range(4):
   for b in range(a+1,4):spin=add(spin,scale(mul(g4[a],g4[b]),(F(omega[mu][k])/2,F(0))));k+=1
  nabla=hadd(partials[mu],hadd(hinternal(potential[mu],h),hspace(spin,h)))
  total=hadd(total,hscale(hspace(g4[mu],nabla,True),II))
 return total
def density(k,g0,h,out):
 y=hspace(g0,out,True);p=add(mul(adj(h[1]),mul(block(k,EV,EV),y[1])),mul(adj(h[2]),mul(block(k,OD,OD),y[2])))
 return plus(p.get((0,0),Z),p.get((1,1),Z))
def run(args):
 f=json.loads(pathlib.Path(args.freeze).read_text())
 for p,s in f['files'].items():sem(hashlib.sha256(pathlib.Path(p).read_bytes()).hexdigest()==s,'as-used '+p)
 for p in f['authority_files']:sem(hashlib.sha256(pathlib.Path(p['path']).read_bytes()).hexdigest()==p['sha256'],'unchanged authority')
 sem(f['selected_class']=='Session116SpectralCliffordTest','new selected cohort only')
 x=json.loads(pathlib.Path(args.export).read_text());old=json.loads(pathlib.Path(f['previous_A5_export']).read_text());prior=json.loads(pathlib.Path(f['previous_D0_export']).read_text())
 a5={k:unpack(v) for k,v in old['a5'].items()};a2={k:unpack(v) for k,v in old['a2'].items()};br={tuple(map(int,k.split(','))):unpack(v) for k,v in old['branch'].items()};basis=[];labels=[]
 for n,ss in [(6,a5),(3,a2)]:
  for i in range(n):
   for j in range(n):
    if i!=j or i<n-1:basis.append(ss[f'{i},h' if i==j else f'{i},{j}']);labels.append(('a5' if n==6 else 'a2',i,j))
 for degree in [2,4]:
  for mask in masks(6,degree):
   for k in range(3):basis.append(br[degree,mask,k]);labels.append(('mixed',degree,k))
 sem(len(basis)==133,'matched actual independent basis count')
 coeff=unpack(x['coefficients']);probe=linear(basis,coeff);eq(probe,unpack(x['probe']),56,56,'full-support adjoint probe')
 dims=[];family_dims=[];polynomial_degrees=[]
 for case in x['spectral']:
  ls=list(map(F,case['lambda']));scalar(sum(ls)==0,'tracezero real Cartan')
  h=add(scale(a2['0,h'],(F(0),ls[0])),scale(a2['1,h'],(F(0),ls[1])));eq(h,unpack(case['h']),56,56,'actual source Cartan inclusion');eq(h,conj(h),56,56,'source-real Cartan');eq(add(adj(h),h),{},56,56,'actual compact skew-Hermitian Cartan, HS not Killing')
  p={};v={};d={};rank=0;ss=set()
  for j,(b,label) in enumerate(zip(basis,labels)):
   kind,i,k=label;w=F(0) if kind=='a5' or kind=='a2' and i==k else ls[i]-ls[k] if kind=='a2' else ls[k]*(1 if i==2 else -1)
   eq(comm(h,b),scale(b,(F(0),w)),56,56,'new ad(h) spectral equation, complete133 matched basis')
   z=coeff.get((j,0),Z)
   if w:
    rank+=1;ss.add(w*w);p=add(p,scale(b,z));v=add(v,scale(b,div(z,(F(0),w))));d=add(d,scale(b,times(z,(F(0),w))))
  q=probe
  for s in sorted(ss):q=add(q,scale(comm(h,comm(h,q)),(1/s,F(0))))
  eq(p,unpack(case['image']),56,56,'actual spectral image on full-support probe');eq(sub(probe,p),unpack(case['kernel']),56,56,'actual zero spectral projection');eq(v,unpack(case['preimage']),56,56,'partial inverse on actual source image');eq(d,unpack(case['derivative']),56,56,'actual source bracket on full probe');eq(comm(h,v),p,56,56,'bracket partial inverse identity');eq(q,unpack(case['polynomial_zero']),56,56,'bracket-only polynomial projection');eq(q,sub(probe,p),56,56,'polynomial equals exact kernel projection');hs=mul(adj(p),q);scalar(sum((hs.get((i,i),Z)[0] for i in range(56)),F(0))==0 and sum((hs.get((i,i),Z)[1] for i in range(56)),F(0))==0,'actual HS image/kernel orthogonality')
  scalar(rank==case['image_dimension'] and 133-rank==case['kernel_dimension'],'rank/nullity CONSEQUENCES not premises');scalar(sorted(ss)==list(map(F,case['frequency_squares'])),'distinct spectral frequency squares')
  fr=[30*(ls[k]!=0)+2*(ls[(k+1)%3]!=ls[(k+2)%3]) for k in range(3)];scalar(fr==case['family_ranks'],'actual complete/incomplete family ranks');delta=F(1)
  for i in range(3):
   delta*=ls[i]**2
   for j in range(i+1,3):delta*=(ls[i]-ls[j])**2
  scalar(delta==F(case['discriminant']),'Weyl-invariant discriminant');scalar((delta!=0)==(fr==[32,32,32]),'exact complete-algebraic-family criterion')
  dims.append(rank);family_dims.append(fr);polynomial_degrees.append(2*len(ss))
 # Nontrivial repeated-eigenvalue Weyl covariance, not generic rank96 tautology.
 u=mul(add(eye(56),a2['0,2']),mul(sub(eye(56),a2['2,0']),add(eye(56),a2['0,2'])));ui=mul(sub(eye(56),a2['0,2']),mul(add(eye(56),a2['2,0']),sub(eye(56),a2['0,2'])));o=x['observations'];eq(mul(u,mul(probe,ui)),unpack(o['weyl_input']),56,56,'actual source Weyl input');eq(mul(u,mul(unpack(x['spectral'][1]['image']),ui)),unpack(o['weyl_image']),56,56,'actual degenerate-stratum Weyl image')
 get=lambda k:unpack(x[k]);R=get('R');eq(R,unpack(prior['source_R']),32,32,'matched source-real input');Fock=get('Fock');Fi=inverse(Fock,32);can=[]
 for r in range(10):
  j=r//2;g={}
  for mask in range(32):
   s=-1 if (mask&((1<<j)-1)).bit_count()%2 else 1;g[mask^(1<<j),mask]=(F(s),F(0)) if r%2==0 else (F(0),F(s*(-1 if mask>>j&1 else 1)))
  can.append(g)
 # Pair creators use native WITT (wedge,contraction) coordinates, NOT the
 # Euclidean10 indices of can[]. Keep the two existing conventions distinct.
 cop=[]
 for r in range(10):
  j=r%5;g={}
  for mask in range(32):
   if bool(mask>>j&1)!=(r>=5):continue
   s=-1 if (mask&((1<<j)-1)).bit_count()%2 else 1;g[mask^(1<<j),mask]=(F(s),F(0))
  cop.append(g)
 creator=get('creator');eq(creator,unpack(prior['target_creator']),10,5,'matched actual transported creator');vac=get('vacuum');cols=[]
 for mask in range(32):
  col=vac
  for j in range(4,-1,-1):
   if mask>>j&1:
    gamma={}
    for r in range(10):gamma=add(gamma,scale(cop[r],creator.get((r,j),Z)))
    col=mul(gamma,col)
  cols.append(col)
 eq(fromcols(cols),Fock,32,32,'actual creator/vacuum full Fock map, reconstructed')
 oldgamma=[mul(Fi,mul(g,Fock)) for g in can];B=eye(32)
 for j in range(0,10,2):B=mul(B,can[j])
 c10=mul(Fi,mul(B,conj(Fock)));eq(c10,get('C10'),32,32,'actual conventional charge from canonical factors')
 ao=mul(block(c10,OD,EV),inverse(block(R,OD,EV),16));A=eye(32)
 for i in range(16):
  for j in range(16):
   A.pop((OD[i],OD[j]),None)
   if (i,j) in ao:A[OD[i],OD[j]]=ao[i,j]
 Ai=inverse(A,32);eq(A,get('A'),32,32,'explicit parity comparison');eq(Ai,get('Ai'),32,32,'actual inverse comparison');eq(mul(A,R),mul(c10,conj(A)),32,32,'source/conventional anti-linear square');scalar(A!=eye(32),'comparison changes, not fixed-real-structure equality')
 G=mul(adj(A),mul(adj(Fock),mul(Fock,A)));eq(G,get('metric'),32,32,'transported positive Gram metric');eq(mul(adj(R),mul(G,R)),conj(G),32,32,'source antiunitarity with new metric');eq(sub(get('equipped_metric'),G),get('metric_difference'),32,32,'equipped and Clifford metrics NOT silently identified')
 gs=[];nonzero_metric_defects=0
 for j,g in enumerate(oldgamma):
  eq(g,unpack(x['gamma_old'][j]),32,32,'matched old Clifford factor');s=mul(Ai,mul(g,A));gs.append(s);eq(s,unpack(x['gamma_source'][j]),32,32,'actual transported source gamma');eq(mul(R,conj(s)),mul(s,R),32,32,'new source-real internal Clifford square');eq(mul(adj(s),G),mul(G,s),32,32,'new internal Clifford metric');K=get('equipped_metric');defect=sub(mul(adj(s),K),mul(K,s));eq(defect,unpack(x['equipped_metric_defects'][j]),32,32,'actual retained equipped-metric defect');nonzero_metric_defects+=bool(defect)
 grade={(i,i):(F((-1)**i.bit_count()),F(0)) for i in range(32)}
 for i,g in enumerate(gs):
  eq(mul(grade,g),neg(mul(g,grade)),32,32,'source Clifford grading')
  for j,h in enumerate(gs):eq(add(mul(g,h),mul(h,g)),scale(eye(32),(F(2),F(0))) if i==j else {},32,32,'new complete internal Clifford relations')
 for raw,previous in zip(o['gauge_generators'],prior['creator_generators']):
  rho=exterior_lie(unpack(previous));eq(rho,unpack(raw),32,32,'actual matched compact gauge action');eq(mul(A,rho),mul(rho,A),32,32,'new gauge comparison intertwiner');eq(add(mul(adj(rho),G),mul(G,rho)),{},32,32,'new metric compact gauge invariance')
 # Only factored16x2 fields. Independent ordinary4D and first-jet formulas.
 g4=[unpack(g) for g in x['gamma4']];c4=get('C4');h=hload(o['field']);partials=list(map(hload,o['partial']));output=hload(o['dirac']);U=unpack(prior['normalizer']);Ui=inverse(U,5)
 def gauge(w,c,t):
  m={}
  for (i,j),v in w.items():m[i,j]=v
  for (i,j),v in c.items():m[i+2,j+2]=v
  for i in range(5):m=add(m,{(i,i):(F(0),F(t)*(3 if i<2 else -2))})
  return exterior_lie(mul(Ui,mul(m,U)))
 potentials=[]
 for mu,raw in enumerate(o['potential']):
  p=gauge(unpack(o['potential_weak'][mu]),unpack(o['potential_colour'][mu]),o['potential_theta'][mu]);eq(p,unpack(raw),32,32,'actual compact connection component');potentials.append(p)
 computed=dirac(h,partials,potentials,o['omega'],g4);heq(computed,output,'actual local first-jet Dirac output');charged=hcharge(R,c4,h);heq(charged,hload(o['source_charge']),'direct source tensor Lorentz charge');heq(dirac(charged,[hcharge(R,c4,p) for p in partials],potentials,o['omega'],g4),hcharge(R,c4,output),'source-charge reality of i gamma covariant derivative')
 scalar(density(G,g4[0],h,output)==tuple(map(F,o['kinetic_density'])),'actual kinetic pairing')
 X=gauge(unpack(o['gauge_parameter_weak']),unpack(o['gauge_parameter_colour']),o['gauge_parameter_theta']);eq(X,unpack(o['gauge_parameter']),32,32,'actual local gauge parameter');dx=[];da=[]
 for mu in range(4):
  q=gauge(unpack(o['gauge_derivative_weak'][mu]),unpack(o['gauge_derivative_colour'][mu]),o['gauge_derivative_theta'][mu]);dx.append(q);delta=sub(comm(X,potentials[mu]),q);da.append(delta);eq(delta,unpack(o['delta_potential'][mu]),32,32,'inhomogeneous local connection variation')
 dh=hinternal(X,h);dp=[hadd(hinternal(X,p),hinternal(dx[mu],h)) for mu,p in enumerate(partials)];zeros=[(h[0],{},{}) for mu in range(4)];omega0=[[0]*6 for mu in range(4)];lhs=hadd(dirac(dh,dp,potentials,o['omega'],g4),dirac(h,zeros,da,omega0,g4));rhs=hinternal(X,output);heq(lhs,rhs,'full local infinitesimal gauge covariance with derivative of parameter');heq(lhs,hload(o['gauge_variation_output']),'actual Java inhomogeneous variation output');scalar(plus(density(G,g4[0],dh,output),density(G,g4[0],h,rhs))==Z,'local infinitesimal kinetic pairing covariance')
 return {'status':'PASS','counts':C,'spectral_image_dimensions':dims,'family_ranks':family_dims,'zero_polynomial_degrees':polynomial_degrees,'nonzero_equipped_metric_defects':nonzero_metric_defects,'actual_local_first_jet':True,'physical_U_or_selector_proved':False,'full_SM_proved':False,'scope':'new ad(h) on complete133 matched basis plus full-support probes; changed Clifford comparison and factored conditional first-jet equations; no old Lie census or private Java identity claims'}
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--freeze',required=True);p.add_argument('--out',required=True);a=p.parse_args();start=time.time()
 try:r=run(a)
 except Exception as e:r={'status':'FAIL','error':str(e),'traceback':traceback.format_exc(),'counts':C}
 r.update(elapsed_seconds=time.time()-start,freeze_sha256=hashlib.sha256(pathlib.Path(a.freeze).read_bytes()).hexdigest());out=pathlib.Path(a.out);out.parent.mkdir(parents=True,exist_ok=True);out.write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
if __name__=='__main__':main()
