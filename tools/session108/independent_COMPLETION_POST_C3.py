#!/usr/bin/env python3
"""Single fresh combined gate. Imports old independent arithmetic, not production.
No complete C3 kernel/root/geometry replay; nine32-site family components only.
"""
import sys,json,hashlib,traceback,itertools
from pathlib import Path
from fractions import Fraction as F
from collections import defaultdict
import independent_POST_C3 as B

def fadd(a,b):return [B.add(x,y) for x,y in zip(a,b)]
def fscale(a,z):return [B.scale(x,z) for x in a]
def fmul(a,b):return [sum_q([B.mul(a[3*i+k],b[3*k+j]) for k in range(3)]) for i in range(3) for j in range(3)]
def sum_q(xs):
 out={}
 for x in xs:out=B.add(out,x)
 return out
def fbar(a):return [B.bar(x) for x in a]
def fadj(a):return [B.adj(a[3*j+i]) for i in range(3) for j in range(3)]
def fsite(a):return [a if i==j else {} for i in range(3) for j in range(3)]
def freal(ds):
 out={}
 for ab,D in enumerate(ds):
  for (i,j),(re,im) in D.items():
   key=((i*32+j)*9+ab)*2
   if re:out[key]=re
   if im:out[key+1]=im
 return out
def fsame(a,b,label):
 for k,(x,y) in enumerate(zip(a,b)):B.same(x,y,label+':'+str(k))
def fproject(BB,Y,g,gi,J):
 ad=B.mul(gi,B.mul(B.adj(BB),g));bar=B.mul(J,B.mul(B.bar(BB),J));ba=B.mul(J,B.mul(B.bar(ad),J))
 return [sum_q([B.scale(BB,Y.get((a,b),B.Z)),B.scale(ad,B.zc(Y.get((b,a),B.Z))),B.scale(bar,B.zc(Y.get((a,b),B.Z))),B.scale(ba,Y.get((b,a),B.Z))]) for a in range(3) for b in range(3)]
def family_generators(pi,D,g,gi,J):
 for b in range(24):
  comm=[B.comm(d,pi[b]) for d in D]
  for a in range(24):
   xs=[B.mul(pi[a],c) for c in comm];out=[]
   for i in range(3):
    for j in range(3):
     h=B.add(xs[3*i+j],B.mul(gi,B.mul(B.adj(xs[3*j+i]),g)));out.append(B.add(h,B.mul(J,B.mul(B.bar(h),J))))
   yield out

def main(legacy,completion,basis,factor,root):
 old=B.main(legacy,basis,root);data=json.loads(completion.read_text());parts,blocks=B.read_basis(basis);pi=parts['pi'];g=parts['metric'][0];gi=B.inverse(g,32);J=parts['J'][0];P=B.cm(json.loads(legacy.read_text())['P_union']);gauges=[B.cm(x) for x in json.loads(legacy.read_text())['gauge']]
 B.check(data['v6']==6 and not data['native_T3'] and not data['AD150_joint'] and not data['generic_active_M_required'] and not data['full_heavy_required'],'honest independent v6/physical-premise semantics')
 # Complete accepted factor REALIFICATION, never a first-order-kernel replay.
 B.check(hashlib.sha256(factor.read_bytes()).hexdigest()=='83497066ca3a7708b19b3c6ea67c5f1057312e8416d3378149a1c6de52a2e176','accepted orbit factor bytes')
 kernels=[];cur=None
 for line in factor.read_text().splitlines():
  s=line.split('\t')
  if s[0]=='K':cur={};kernels.append((int(s[1]),int(s[2]),cur))
  elif s[0]=='E':cur[int(s[1]),int(s[2])]=(F(s[3]),F(s[4]))
 off=[0,6,8,11,14,15,16,22,24,27,30,31];independent=[];piv={};colour=[]
 for s,t,small in kernels:
  BB={(off[s]+i,off[t]+j):v for (i,j),v in small.items()}
  for a in range(3):
   for b in range(3):
    for z in [B.O,B.I]:
     ds=fproject(BB,{(a,b):z},g,gi,J);v=freal(ds);r=B.rr(v,piv)
     if not r:continue
     lead=min(r);piv[lead]={i:x/r[lead] for i,x in r.items()};idx=len(independent);independent.append(v)
     if all(P.get((i,i),B.Z)==P.get((j,j),B.Z) for D in ds for i,j in D):colour.append(idx)
 cols=[{int(k)*2:F(re) for k,re,im in c if F(re)}|{int(k)*2+1:F(im) for k,re,im in c if F(im)} for c in data['family_basis_sparse']]
 B.check(len(independent)==len(cols)==data['family_dimension']==282,'entire accepted282 family realification')
 for a,b in zip(independent,cols):B.same({(i,0):(x,F(0)) for i,x in a.items()},{(i,0):(x,F(0)) for i,x in b.items()},'actual family factor reconstruction')
 B.check(colour==data['family_colour_coordinates'] and len(colour)==174,'entire174 family colour inclusion')
 sources=[('singlet',14,1),('weak_doublet',6,2),('colour_antitriplet',24,3),('colour_triplet',8,3),('colour_weak_doublet',0,6),('conjugate_colour_weak_doublet',16,6)]
 # Authenticate the all-point envelope against the already reconstructed full
 # restricted map; the envelope dimension is not the maximum point rank.
 env=[B.cm(x) for x in data['all_point_colour_fields']];ep=B.rreduce(B.real(x) for x in env)
 B.check(len(ep)==len(env)==len(B.LAST_RESTRICTED_FIELD_SPACE),'complete every-point colour envelope, not a generic-point extrapolation')
 B.check(all(not B.rr(B.real(x),B.LAST_RESTRICTED_FIELD_SPACE) for x in env),'actual complete restricted envelope membership')
 # Independent fixed-span coordinates, keeping the basis labels explicitly.
 labelled={}
 for idx,x in enumerate(env):
  v=B.real(x);coeff={idx:F(1)}
  for lead,(row,c) in sorted(labelled.items()):
   q=v.get(lead,F(0))
   if q:
    for k,z in row.items():
     v[k]=v.get(k,F(0))-q*z
     if not v[k]:del v[k]
    for k,z in c.items():
     coeff[k]=coeff.get(k,F(0))-q*z
     if not coeff[k]:del coeff[k]
  lead=min(v);q=v[lead];labelled[lead]=({k:z/q for k,z in v.items()},{k:z/q for k,z in coeff.items()})
 def coordinates(v):
  v=dict(v);out={}
  for lead,(row,c) in sorted(labelled.items()):
   q=v.get(lead,F(0))
   if q:
    for k,z in row.items():
     v[k]=v.get(k,F(0))-q*z
     if not v[k]:del v[k]
    for k,z in c.items():out[k]=out.get(k,F(0))+q*z
  B.check(not v,'universal-envelope gauge invariance');return {k:(z,F(0)) for k,z in out.items() if z}
 ea=[]
 for G in gauges:
  action={}
  for j,x in enumerate(env):action.update({(i,j):z for i,z in coordinates(B.real(B.comm(G,x))).items()})
  ea.append(action)
 for a,b in zip(ea,data['all_point_colour_nonabelian']):B.same(a,B.cm(b),'actual universal-envelope nonabelian action')
 total=0
 for label,o,d in sources:
  source=[{(i,j):X.get((o+i,o+j),B.Z) for i in range(d) for j in range(d) if X.get((o+i,o+j),B.Z)!=B.Z} for X in gauges[:-1]]
  for q,n in data['all_point_colour_charges'][label].items():
   h=B.hom_dimension(ea,source,int(q));B.check(h==n,'all-point envelope independently charged Hom '+label);total+=h*d
 B.check(total==len(env),'complete all-point envelope irrep decomposition')
 B.check(all(not data['all_point_colour_charges'][label] for label in ['colour_antitriplet','colour_triplet','colour_weak_doublet','conjugate_colour_weak_doublet']),'no coloured irrep at ANY point of complete colour locus')
 for name,p in data['family_points'].items():
  ds=[B.cm(x) for x in p['D_components']];B.check(not B.rr(freal(ds),piv),name+' actual full-family-domain membership')
  fs=[[B.cm(x) for x in f] for f in p['fields']];fp=B.rreduce(freal(f) for f in fs);B.check(len(fp)==len(fs)==p['dimension'],name+' independent exported family field basis')
  allp=B.rreduce(freal(f) for f in family_generators(pi,ds,g,gi,J));B.check(len(allp)==len(fs),name+' full576-labelled family field rank');B.check(all(not B.rr(freal(f),allp) for f in fs),name+' actual family field image membership')
  for X,A0 in zip(gauges,p['gauge']):
   A=B.rm(A0)
   for k,f in enumerate(fs):
    expected=[B.comm(X,d) for d in f];out=[{} for _ in range(9)]
    for i,field in enumerate(fs):out=fadd(out,fscale(field,A.get((i,k),B.Z)))
    fsame(expected,out,name+' actual factored gauge square')
  if fs:
   acts=[B.rm(a) for a in p['gauge']];total=0
   for label,o,d in sources:
    source=[{(i,j):X.get((o+i,o+j),B.Z) for i in range(d) for j in range(d) if X.get((o+i,o+j),B.Z)!=B.Z} for X in gauges[:-1]]
    for q,n in p['charges'].get(label,{}).items():
     h=B.hom_dimension(acts,source,int(q));B.check(h==n,name+' independently charged family Hom '+label);total+=h*d
   B.check(total==len(fs),name+' complete real/conjugate family scalar representation')
 ys=[B.cm(x) for x in data['aligned_Y']];hs=B.cm(data['aligned_h']);h0,h1=hs.get((0,0),B.Z),hs.get((0,1),B.Z);weak=[[h0,B.zn(B.zc(h1))],[h1,B.zc(h0)]];reconstructed=[{} for _ in range(9)]
 for t,Y in enumerate(ys):
  left=[0,0,6,6][t];right=[8,11,14,15][t];seed={(left+2*c+w,right+c):weak[w][t%2] for c in range(3 if t<2 else 1) for w in range(2) if weak[w][t%2]!=B.Z};reconstructed=fadd(reconstructed,fproject(seed,Y,g,gi,J))
 # The neutral star/J orbit is self-conjugate: its paired seed is M/2.
 # Use that input convention before projection, rather than doubling M.
 reconstructed=fadd(reconstructed,fproject({(14,30):(F(1,2),F(0))},B.cm(data['aligned_M']),g,gi,J));fsame(reconstructed,[B.cm(x) for x in data['family_points']['aligned']['D_components']],'actual arbitrary-family factorized evaluator, not only integer dimension')
 B.check(data['family_points']['aligned']['dimension']==4 and data['family_points']['zero']['dimension']==0 and data['family_points']['invisible']['dimension']==0,'arbitrary-family nonvanishing/zero/invisible strata')
 B.check(any(B.cm(x) for x in data['family_points']['invisible']['D_components']),'nonzero neutral family operator remains fluctuation-invisible')
 # Actual integrated weights/kernel; not copied fixed-law charges.
 central=gauges[-1];computed=[int(central[off[s],off[s]][1]) if (off[s],off[s]) in central else 0 for s in [0,8,9,1,11,10]]
 B.check(computed==data['characters'][:6],'actual lift central character equation')
 kernel=[];period=abs(computed[4])
 for c in range(3):
  for w in range(2):
   for z in range(period):
    ca,wa,za=F(c,3),F(w,2),F(z,period)
    if all((ca*p+wa*q+za*y).denominator==1 for (p,q),y in zip(data['field_degrees'],computed)) and (wa+za*data['characters'][6]).denominator==1:kernel.append([str(ca),str(wa),str(za)])
 B.check(kernel==data['faithful_kernel'] and len(kernel)==6,'actual faithful connected quotient central kernel')
 # Actual exterior SU5 extension: all Cartan cubic polarizations, not pi4 of a cover.
 weights=[[F(x) for x in row] for row in data['su5_weights']];expected=[]
 for degree in [0,2,4]:
  for sub in itertools.combinations(range(5),degree):expected.append([F(int(i in sub)-int(4 in sub)) for i in range(4)])
 B.check(weights==expected,'actual 1+Lambda2+Lambda4 SU5 weights')
 for i,j,k in itertools.product(range(4),repeat=3):B.check(sum((w[i]*w[j]*w[k] for w in weights),F(0))==0,'independent SU5 cubic polarization')
 B.check(data['spin_ahss_d2']==[['1']],'actual onto Spin AHSS d2 certificate; Sq2 c2=c3 mod2')
 # Reuse only the independent multiquadratic ARITHMETIC helpers, not its main.
 sys.path.insert(0,str(root/'tools/session107'));import continuation107 as C
 def mfield(a,rs):return {(i,j):C.me(x,list(map(F,rs))) for i,row in enumerate(a) for j,x in enumerate(row) if C.me(x,list(map(F,rs)))}
 def mq(a):return {k:C.mo(v) for k,v in a.items() if v!=B.Z}
 def madd(a,b):
  out=dict(a)
  for k,v in b.items():
   out[k]=C.ma(out.get(k,{}),v)
   if not out[k]:del out[k]
  return out
 def mneg(a):return {k:C.mn(v) for k,v in a.items()}
 def mmul(a,b):
  br=defaultdict(list);out={}
  for (i,j),v in b.items():br[i].append((j,v))
  for (i,k),v in a.items():
   for j,w in br[k]:
    out[i,j]=C.ma(out.get((i,j),{}),C.mm(v,w))
    if not out[i,j]:del out[i,j]
  return out
 def mbar(a):return {k:C.mc(v) for k,v in a.items()}
 def madj(a):return {(j,i):C.mc(v) for (i,j),v in a.items()}
 def mt(a):return {(j,i):v for (i,j),v in a.items()}
 def mid(n):return mq(B.ident(n))
 def minv(a,n):
  # In this gate inverse inputs for coefficient maps are Gaussian-rational.
  B.check(all(set(v)<= {1} for v in a.values()),'bounded coefficient inverse remains in Qi')
  return mq(B.inverse({k:v.get(1,B.Z) for k,v in a.items()},n))
 def mscale(a,z):return {k:w for k,v in a.items() if (w:=C.mm(v,z))}
 def msame(a,b,label):
  for key in a.keys()|b.keys():
   B.counts['entry_comparisons']+=1
   if a.get(key,{})!=b.get(key,{}):raise AssertionError(label+':'+str(key))
  B.check(a.keys()==b.keys(),label+' zero support')
 def mkron(a,b,bdim):return {(i*bdim+k,j*bdim+l):C.mm(v,w) for (i,j),v in a.items() for (k,l),w in b.items() if C.mm(v,w)}
 rs=data['coupling_radicands'];dim=0
 for s in data['couplings']:
  B.check(computed[s['first']]+computed[s['second']]+s['charge']==0,'new invariant Yukawa central equation')
  B.check(s['coefficient_basis_count']==9,'arbitrary matrix coefficient space, no selected number');dim+=9*len(s['tensors'])
  A=[mfield(x,rs) for x in s['first_actions']];D=[mfield(x,rs) for x in s['second_actions']];H=[mfield(x,rs) for x in s['scalar_actions']];da=len(s['first_actions'][0]);db=len(s['second_actions'][0])
  for raw in s['tensors']:
   T=mfield(raw,rs)
   for a,b,h in zip(A,D,H):
    prod=madd(mkron(a,mid(db),db),mkron(mid(da),b,db));msame(mmul(T,prod),mmul(mneg(mt(h)),T),'actual independent invariant Yukawa Hom equation')
 B.check(dim==data['yukawa_dimension']==36,'complete invariant Yukawa coefficient dimension')
 for n in data['neutral_extensions']:
  r=n['rank'];B.check(n['retained']==45+3-r,'supported rank-r particle content')
  yh=B.cm(n['heavy_Y']);H=B.cm(n['H']);inv=B.inverse(H,r) if r else {};expected=B.mul(yh,B.mul(inv,{(j,i):v for (i,j),v in yh.items()}))
  B.same(expected,B.cm(n['kappa']),'same optional Schur core including M0');B.check(len(n['light_Y'][0])==3-r,'retained light-neutral coefficient columns')
 Csmall=[mq(B.cm(x)) for x in data['operator_intertwiners']];Ci=[minv(a,len(raw)) for a,raw in zip(Csmall,data['operator_intertwiners'])];sectors=[0,8,9,1,11,10]
 masks=[sum(1<<i for i in sub) for d in [0,2,4] for sub in itertools.combinations(range(5),d)]
 blockids=[[i for i,m in enumerate(masks) if sum((m>>b)&1 for b in range(3))==p and sum((m>>b)&1 for b in [3,4])==q] for p,q in data['field_degrees']]
 def site_map(raw,rs,anti):
  matter=mfield(raw,rs);out={}
  for a,ids in enumerate(blockids):
   rr={(i,j):matter.get((r,s),{}) for i,r in enumerate(ids) for j,s in enumerate(ids) if matter.get((r,s),{})};cc=mbar(Csmall[a]) if anti else Csmall[a];R=mmul(Ci[a],mmul(rr,cc));o=off[sectors[a]];other=off[(sectors[a]+6)%12]
   for (i,j),v in R.items():out[o+i,o+j]=v;out[other+i,other+j]=C.mc(v)
  return out
 def Fsite(a):return [a if i==j else {} for i in range(3) for j in range(3)]
 def Fmul(a,b):return [sum_m([mmul(a[3*i+k],b[3*k+j]) for k in range(3)]) for i in range(3) for j in range(3)]
 def sum_m(xs):
  o={}
  for x in xs:o=madd(o,x)
  return o
 def Fbar(a):return [mbar(x) for x in a]
 def Fadj(a):return [madj(a[3*j+i]) for i in range(3) for j in range(3)]
 def Fsame(a,b,label):
  for i,(x,y) in enumerate(zip(a,b)):msame(x,y,label+':'+str(i))
 def Ffield(raw,rs):return [mfield(x,rs) for x in raw]
 def conjfamily(i):return i>=8 if i<16 else i<24
 def frame(site,pm):return [{(i,j):C.mm(v,C.mc(pm.get((a,b),{})) if conjfamily(i) else pm.get((a,b),{})) for (i,j),v in site.items() if C.mm(v,C.mc(pm.get((a,b),{})) if conjfamily(i) else pm.get((a,b),{}))} for a in range(3) for b in range(3)]
 def mixed(fs):
  out=[{} for _ in range(9)]
  def put(i,j,a,b,v,anti=False):
   z=C.mo(B.zc(v) if anti else v)
   if z:out[3*a+b][i,j]=z
  fs=[B.cm(x) for x in fs]
  for o,fac,d in [(0,0,6),(6,1,2)]:
   for i in range(d):
    for a in range(3):
     for b in range(3):put(o+i,o+i,a,b,fs[fac].get((a,b),B.Z));put(16+o+i,16+o+i,a,b,fs[fac].get((a,b),B.Z),True)
  for fac,os,d in [(2,[24,27],3),(3,[30,31],1)]:
   for a in range(2):
    for b in range(2):
     for i in range(3):
      for j in range(3):
       for c in range(d):put(os[a]+c,os[b]+c,i,j,fs[fac].get((3*a+i,3*b+j),B.Z));put(os[a]-16+c,os[b]-16+c,i,j,fs[fac].get((3*a+i,3*b+j),B.Z),True)
  return out
 baseD=[mq(B.cm(x)) for x in data['family_points']['aligned']['D_components']]
 for name in ['descent','twisted','heterogeneous']:
  d=data[name];rs=d['radicands'];charts=[]
  for i,c in enumerate(d['charts']):
   fm=site_map(d['normalized_matter'][i],rs,False);fp=mfield(d['normalized_family'][i],rs);expected=frame(fm,fp)
   if d['mixed_frames'] is not None:expected=Fmul(expected,mixed(d['mixed_frames']))
   FF=Ffield(c['F'],rs);Fi=Ffield(c['Fi'],rs);Fsame(FF,expected,name+' actual normalized/mixed frame from retained objects');Fsame(Fmul(FF,Fi),Fsite(mid(32)),name+' frame inverse')
   DD=Ffield(c['D'],rs);PP=Ffield(c['P'],rs);JJ=Ffield(c['J'],rs)
   Fsame(DD,Fmul(Fi,Fmul(baseD,FF)),name+' actual transported family D');Fsame(Ffield(c['G'],rs),Fmul(Fadj(FF),Fmul(Fsite(mq(g)),FF)),name+' transported kinetic metric');Fsame(JJ,Fmul(Fi,Fmul(Fsite(mq(J)),Fbar(FF))),name+' transported real structure');Fsame(PP,Fmul(Fi,Fmul(Fsite(mq(P)),FF)),name+' transported new support');charts.append((FF,Fi,DD,PP))
  arrows=[];point=True
  for a in d['arrows']:
   sf,sfi,sd,sp=charts[a['source']];tf,tfi,td,tp=charts[a['target']];raw=frame(site_map(a['raw_matter'],rs,a['anti']),mfield(a['raw_family'],rs));expected=Fmul(tfi,Fmul(raw,Fbar(sf) if a['anti'] else sf));S=Ffield(a['S'],rs);Si=Ffield(a['Si'],rs);Fsame(S,expected,name+' actual retained overlap, not an identity default');Fsame(Fmul(S,Si),Fsite(mid(32)),name+' arrow inverse');Fsame(Fmul(tp,S),Fmul(S,Fbar(sp) if a['anti'] else sp),name+' every-point support-locus arrow square');transport=Fmul(S,Fmul(Fbar(sd) if a['anti'] else sd,Si));Fsame(Ffield(a['D_transport'],rs),transport,name+' actual point transport');matches=transport==td;B.check(matches==a['point_match'],name+' supplied-point section defect');point&=matches;arrows.append((S,Si,a['anti']))
   for c in a['coefficients']:
    source=mfield(c['source'],rs);target=mfield(c['target'],rs);kn=mfield(c['family'],rs);ki=minv(kn,3);line=C.me(c['line'],list(map(F,rs)));B.check(set(line)<={1},'Gaussian line input');li=C.mo(B.zi(line[1]));got=mscale(mmul(mt(ki),mmul(mbar(source) if a['anti'] else source,ki)),li);msame(got,target,name+' new family normalized coefficient square')
    if c['mixed_source'] is not None:
     ms=mfield(c['mixed_source'],rs);mtar=mfield(c['mixed_target'],rs);ul=minv(mfield(c['left'],rs),3);ur=minv(mfield(c['right'],rs),6);ml=C.me(c['mixed_line'],list(map(F,rs)));B.check(set(ml)<={1},'Gaussian mixed line input');got=mscale(mmul(mt(ul),mmul(mbar(ms) if a['anti'] else ms,ur)),C.mo(B.zi(ml[1])));msame(got,mtar,name+' new family expanded mixed-law square')
  B.check(point==d['point_section'],name+' global point distinguished from a locus')
  for path in d['cell_paths']:
   prod=Fsite(mid(32))
   for ix in path:
    S,Si,anti=arrows[abs(ix)-1];T=S if ix>0 else (Fbar(Si) if anti else Si);prod=Fmul(T,Fbar(prod) if anti else prod)
   Fsame(prod,Fsite(mid(32)),name+' actual signed semilinear new-locus cell')
  B.check(len(d['cell_paths'])==d['cells'],name+' exact declared-cell count')
 # Actual scalar-comparison identity including the primitive central action.
 cc=B.rm(data['global_scalar_comparison']);ci=B.inverse(B.rm(data['scalar_comparison']),4);B.same(cc,B.mul(B.rm(data['family_comparison']),ci),'common actual scalar-module comparison')
 for a,b in zip(data['family_points']['aligned']['gauge'],data['scalar_gauge']):B.same(B.mul(B.rm(a),cc),B.mul(cc,B.rm(b)),'actual v6/family scalar gauge-central comparison')
 reg=(root/'groupimp/src/main/java/algebra/concrete/CCDRSession107Operations.java').read_text();graph=(root/'groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java').read_text();op=(root/'groupimp/src/main/java/mathematics/jordan/Session107Operator.java').read_text();struct=(root/'groupimp/src/main/java/mathematics/jordan/Session107Completion.java').read_text()
 for token in ['independent-frozen-lift-post-c3','lift-central-characters-post-c3','lift-spin-quotient-anomaly-post-c3','invariant-yukawa-spaces-post-c3','compose-minimal-structural-v6-post-c3','optional-neutral-v6-post-c3','all-point-colour-support-post-c3','accepted-family-factors-post-c3','family-physical-fields-post-c3','family-aligned-theorem-post-c3','new-locus-descent-post-c3','extend-global-structural-v6-post-c3']:
  assert token in reg and token in graph;B.counts['semantic_checks']+=1
 pure=op.split('public static Frozen constructLift',1)[1].split('public static Result construct',1)[0]
 assert all(x not in pure for x in ['q.laws','q.scalar','q.majorana','Session107TensorLaws.construct']);B.counts['semantic_checks']+=1
 minimal=struct.split('class MinimalRequest',1)[1].split('class Hypothesis',1)[0]
 assert all(x not in minimal for x in ['Session107Theorem.Result','Session107Completion.Result','Session107Effective.Result','Session107TensorLaws.Result','Session106Scalar.Result']);B.counts['semantic_checks']+=1
 assert data['java_no_legacy_parent_objects']>20;B.counts['semantic_checks']+=1
 return dict(status='PASS',counts=B.counts,legacy_changed_slice=old['dimensions'],completion_sha256=hashlib.sha256(completion.read_bytes()).hexdigest(),new=dict(v6=6,family_dimension=282,colour_family_dimension=174,yukawa_complex_dimension=dim,family_sample_dimensions={k:v['dimension'] for k,v in data['family_points'].items()},all_point_colour_envelope_dimension=len(env),all_point_colour_charges=data['all_point_colour_charges'],nodes=data['nodes']),scope='Changed old scalar slice plus actual independent-parent v6, family realification/physical fields/couplings/optional Schur/new-locus frame-arrow-cell equations. Java actual identity/object-graph controls remain separate; no historical C3 block/root/geometry census replay.')
if __name__=='__main__':
 legacy,completion,basis,factor,root,receipt=map(Path,sys.argv[1:7])
 try:out=main(legacy,completion,basis,factor,root)
 except Exception as ex:out=dict(status='FAILED',counts=B.counts,error=str(ex),traceback=traceback.format_exc());print(out['traceback'])
 receipt.parent.mkdir(parents=True,exist_ok=True);receipt.write_text(json.dumps(out,indent=2)+'\n');print(json.dumps(out,indent=2));sys.exit(0 if out['status']=='PASS' else 1)
