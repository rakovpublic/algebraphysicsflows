#!/usr/bin/env python3
"""Independent exact reconstruction from graph/local equipment, NOT exported D/L.
Reuses existing independent Q(i) arithmetic and the existing S122 sign/action
proof. Compares a second spanning forest and the FULL vertex endomorphism kernel.
No physical connection, family or gauge-group identification is inferred.
"""
import argparse,copy,datetime,hashlib,json,pathlib
from fractions import Fraction as F
import independent122 as base
M,Z,eye,dec,rank,kernel,inv=base.M,base.Z,base.eye,base.dec,base.rank,base.kernel,base.inv
check,eq=base.check,base.eq

def diag(ms):
 n=sum(x.r for x in ms);m=sum(x.c for x in ms);a=M(n,m);i=j=0
 for x in ms:a.put(i,j,x);i+=x.r;j+=x.c
 return a

def block(a,r,n,c,m):return M(n,m,[row[c:c+m] for row in a.d[r:r+n]])
def plusput(a,r,c,b):
 for i in range(b.r):
  for j in range(b.c):a.d[r+i][c+j]=a.d[r+i][c+j]+b.d[i][j]
def together(a,b):
 check(a.r==b.r,'same ambient image domain');c=M(a.r,a.c+b.c);c.put(0,0,a);c.put(0,a.c,b);return c
def same_image(a,b,label):check(a.r==b.r and a.c==b.c and rank(a)==a.c and rank(b)==b.c and rank(together(a,b))==a.c,label)

def forest(n,q,edges,us,reverse=False):
 comp=[-1]*n;fs=[None]*n;roots=[]
 for root in (reversed(range(n)) if reverse else range(n)):
  if comp[root]>=0:continue
  ci=len(roots);roots.append(root);comp[root]=ci;fs[root]=eye(q);todo=[root]
  while todo:
   v=todo.pop(0)
   for e in (reversed(range(len(edges))) if reverse else range(len(edges))):
    s,t=edges[e];w=-1;step=None
    if s==v:w=t;step=inv(us[e])
    elif t==v:w=s;step=us[e]
    if w>=0 and comp[w]<0:comp[w]=ci;fs[w]=step@fs[v];todo.append(w)
 c=len(roots);embed=M(n*q,c*q);cycles=M(max(1,len(edges)*q),c*q);hol=[]
 for v in range(n):embed.put(v*q,comp[v]*q,fs[v])
 for e,(s,t) in enumerate(edges):
  h=inv(fs[s])@us[e]@fs[t];hol.append(h);cycles.put(e*q,comp[s]*q,h-eye(q))
 return comp,roots,fs,embed,cycles,hol

def reconstruct(x):
 n,q=x['n'],x['q'];edges=x['edges'];m=len(edges);N=n*q;check(n>0 and q>0,'nonempty actual finite coefficient carrier');check(all(len(a)==2 and all(isinstance(v,int) and 0<=v<n for v in a) for a in edges),'actual edge endpoints')
 gs,ms,xs,gams=[list(map(dec,x[k])) for k in ['local_G','local_M','local_X','local_gamma']];us,cs=[list(map(dec,x[k])) for k in ['links','odd']];ws=list(map(F,x['weights']));r=F(x['r']);check(r>=0,'nonnegative finite Wilson parameter');check(all(len(a)==n for a in [gs,ms,xs,gams]) and len(us)==len(cs)==len(ws)==m,'all and only actual local input slots')
 check(x['real_square'] in [-1,1],'actual represented real square')
 for v in range(n):
  conj_m=M(q,q,[[z.bar() for z in row] for row in ms[v].d]);eq(ms[v]@conj_m,eye(q).scale(Z(x['real_square'])),'actual represented J square')
  check(all((a.r,a.c)==(q,q) for a in [gs[v],ms[v],xs[v],gams[v]]),'local shapes');base.positive(gs[v]);eq(gams[v]@gams[v],eye(q),'grading involution');eq(gams[v].H()@gs[v],gs[v]@gams[v],'actual weighted local grading');check(rank(xs[v])==q,'invertible inclusion frame');eq(ms[v].H()@gs[v]@ms[v],M(q,q,[[z.bar() for z in row] for row in gs[v].d]),'represented real anti-isometry')
 G,gamma=diag(gs),diag(gams);B=M(m*q,N);W=M(m*q,m*q);Q=M(N,N)
 for e,(s,t) in enumerate(edges):
  check(ws[e]>0,'strictly positive edge weight');u,c=us[e],cs[e];check((u.r,u.c)==(q,q) and (c.r,c.c)==(q,q),'edge shapes');eq(u.H()@gs[s]@u,gs[t],'metric compatible link');eq(gams[s]@u,u@gams[t],'graded link');eq(c.H()@gs[s],gs[s]@c,'self-adjoint edge coefficient');eq(gams[s]@c+c@gams[s],M(q,q),'odd edge coefficient')
  plusput(B,e*q,s*q,eye(q));plusput(B,e*q,t*q,u.scale(Z(-1)));W.put(e*q,e*q,gs[s].scale(Z(ws[e])));a=(c@u).scale(Z(ws[e]));plusput(Q,s*q,t*q,a);plusput(Q,t*q,s*q,(inv(gs[t])@a.H()@gs[s]).scale(Z(-1)))
  conj_u=M(q,q,[[z.bar() for z in row] for row in u.d]);eq(u@ms[t]-ms[s]@conj_u,dec(x['real_defects'][e]),'actual unprojected J/link compatibility defect')
 L=inv(G)@B.H()@W@B;D=Q+L.scale(Z(r));eq(G,dec(x['G']),'assembled metric');eq(gamma,dec(x['gamma']),'assembled grading');eq(B,dec(x['B']),'covariant incidence from actual edges/links');eq(W,dec(x['edge_metric']),'edge Gram matrix');eq(L,dec(x['L']),'Laplacian rebuilt, not exported L as premise');eq(Q,dec(x['Q']),'odd metric-skew edge kinetic matrix');eq(D,dec(x['D_W']),'full Wilson-type matrix from LOCAL data only')
 eq(L.H()@G,G@L,'metric-self-adjoint positive Laplacian');eq(L@gamma,gamma@L,'even Laplacian');eq(Q.H()@G+G@Q,M(N,N),'skew kinetic term');eq(Q@gamma+gamma@Q,M(N,N),'odd kinetic term');eq(inv(G)@D.H()@G,gamma@D@gamma,'gamma-Hermiticity of assembled full operator')
 R=L.scale(Z(r))-eye(N).scale(Z(F(1,2)));H=gamma@(D-eye(N).scale(Z(F(1,2))));h2=R@R-Q@Q+R@Q-Q@R;eq(H@H,h2,'general noncommuting H square WITH r[L,Q]');eq(h2,dec(x['H2_at_half']),'actual exported general square')
 comp,roots,fs,E,C,hol=forest(n,q,edges,us);check(comp==x['component_of'] and roots==x['roots'] and len(roots)==x['components'],'independent graph components/forest roots');eq(E,dec(x['forest_embedding']),'independently rebuilt forward forest paths');eq(C,dec(x['cycle_equations']),'actual cycle fixed-vector equations')
 for e,h in enumerate(hol):eq(h,dec(x['holonomies'][e]),'based holonomy from actual ordered links')
 P=E@kernel(C);exported=dec(x['parallel_basis']);same_image(P,exported,'complete exported parallel kernel');eq(B@P,M(m*q,P.c),'all actual edge-parallel equations');check(rank(L)==rank(B) and P.c==N-rank(L)==x['parallel_dimension'],'positive factorization and MAXIMAL actual kernel, not chosen profiles');same_image(kernel(L),P,'direct independent Laplacian kernel')
 _,_,_,E2,C2,_=forest(n,q,edges,us,True);same_image(P,E2@kernel(C2),'opposite root/edge-order forest yields identical global parallel subspace')
 nc=len(roots);A=M(max(1,m*q*q),nc*q*q);full=M(max(1,m*q*q),n*q*q)
 for e,(s,t) in enumerate(edges):
  for i in range(q):
   for j in range(q):
    u= M(q,q);u.d[i][j]=Z(1);c=u@hol[e]-hol[e]@u;left=u@us[e];right=(us[e]@u).scale(Z(-1))
    for a in range(q):
     for b in range(q):
      row=e*q*q+a*q+b;A.d[row][comp[s]*q*q+i*q+j]=c.d[a][b];full.d[row][s*q*q+i*q+j]=full.d[row][s*q*q+i*q+j]+left.d[a][b];full.d[row][t*q*q+i*q+j]=full.d[row][t*q*q+i*q+j]+right.d[a][b]
 eq(A,dec(x['endomorphism_equations']),'complete simultaneous root cycle commutant equations');K=kernel(A);Kb=dec(x['endomorphism_basis']);same_image(K,Kb,'maximal complex endomorphism root basis');check(K.c==x['endomorphism_dimension']==n*q*q-rank(full),'root restriction isomorphism with FULL vertex edge-intertwiner kernel')
 for col in range(K.c):
  local=[]
  for v in range(n):
   root=M(q,q,[[K.d[comp[v]*q*q+i*q+j][col] for j in range(q)] for i in range(q)]);local.append(fs[v]@root@inv(fs[v]))
  X=diag(local);eq(X@L,L@X,'full reconstructed parallel endomorphism commutes with L')
  for e,(s,t) in enumerate(edges):eq(local[s]@us[e],us[e]@local[t],'actual endomorphism edge square, no projection')
 return {'D':D,'L':L,'Q':Q,'G':G,'P':P,'gamma':gamma,'inputs':x,'summary':{'label':x['label'],'dimension':N,'components':nc,'parallel_dimension':P.c,'endomorphism_dimension':K.c,'noncommuting_L_Q':L@Q!=Q@L}}

def verify(data):
 base.counts.clear();check(len(data['connections'])>0,'nonempty actual native export');rows={}
 for x in data['connections']:
  check(x['label'] not in rows,'unique case labels');rows[x['label']]=reconstruct(x)
 for fr in data['frames']:
  a,b=rows[fr['from']],rows[fr['to']];ts=list(map(dec,fr['T']));T=diag(ts);Ti=inv(T)
  for name in ['D','L','Q','gamma']:eq(b[name],Ti@a[name]@T,'all-equipment '+name+' naturality')
  eq(b['G'],T.H()@a['G']@T,'metric congruence');same_image(Ti@a['P'],b['P'],'parallel image covariance')
  ax,bx=a['inputs'],b['inputs']
  for v,t in enumerate(ts):
   conjt=M(t.r,t.c,[[z.bar() for z in row] for row in t.d]);eq(dec(bx['local_M'][v]),inv(t)@dec(ax['local_M'][v])@conjt,'same represented J under complex frame');eq(dec(bx['local_X'][v]),inv(t)@dec(ax['local_X'][v]),'same profile inclusion frame')
  for e,(s,t) in enumerate(ax['edges']):eq(dec(bx['links'][e]),inv(ts[s])@dec(ax['links'][e])@ts[t],'actual source link coordinate arrow');eq(dec(bx['odd'][e]),inv(ts[s])@dec(ax['odd'][e])@ts[s],'actual odd edge coefficient arrow')
 for x in data['overlaps']:
  s=rows[x['connection_label']];sx=s['inputs'];eq(s['D'],dec(x['D_W']),'assembled source-to-overlap FULL matrix parent');eq(s['G'],dec(x['G']),'same assembled metric parent');eq(s['gamma'],dec(x['gamma']),'same actual grading parent');eq(diag(list(map(dec,sx['local_M']))),dec(x['M']),'same represented J parent');check(F(sx['normalization'][0])==F(x['alpha']) and F(sx['normalization'][1])==0,'same actual action normalization for this real-normalized control')
  for a,b in zip(sx['local_X'],x['actual_input_frames']):eq(dec(a),dec(b),'same actual full profile inclusion frames')
  base.reconstruct(x)
 return {'status':'PASS','counts':dict(base.counts),'connections':[v['summary'] for v in rows.values()],'overlap_cases':len(data['overlaps']),'scope':'Structural finite source-edge/equipped holonomy and same-parent overlap only; no native link, family or physical SM selection'}

def change_cell(x,delta=1):
 a=dec(x);a.d[0][0]=a.d[0][0]+Z(delta);return {'rows':a.r,'columns':a.c,'entries':[[i,j,str(a.d[i][j].r),str(a.d[i][j].i)] for i in range(a.r) for j in range(a.c) if a.d[i][j]]}
def zero_column(x):
 y=copy.deepcopy(x);y['entries']=[row for row in y['entries'] if row[1]!=0];return y

def corruptions(data):
 changes=[]
 for key in ['B','L','Q','D_W','cycle_equations','parallel_basis','endomorphism_equations','H2_at_half']:
  changes.append((key,lambda d,k=key:d['connections'][0].__setitem__(k,change_cell(d['connections'][0][k]))))
 changes.extend([('incomplete_endomorphism_basis',lambda d:d['connections'][0].__setitem__('endomorphism_basis',zero_column(d['connections'][0]['endomorphism_basis']))),('zero_edge_weight',lambda d:d['connections'][0]['weights'].__setitem__(0,'0')),('nonisometric_link',lambda d:d['connections'][0]['links'].__setitem__(0,change_cell(d['connections'][0]['links'][0]))),('even_edge_coefficient',lambda d:d['connections'][0]['odd'].__setitem__(0,change_cell(d['connections'][0]['odd'][0]))),('forged_parallel_dimension',lambda d:d['connections'][0].__setitem__('parallel_dimension',999)),('forged_endomorphism_dimension',lambda d:d['connections'][0].__setitem__('endomorphism_dimension',999)),('false_real_defect',lambda d:d['connections'][3]['real_defects'].__setitem__(0,change_cell(d['connections'][3]['real_defects'][0]))),('wrong_frame',lambda d:d['frames'][0]['T'].__setitem__(0,change_cell(d['frames'][0]['T'][0]))),('detached_overlap',lambda d:d['overlaps'][0].__setitem__('D_W',change_cell(d['overlaps'][0]['D_W'])))])
 rejected=[]
 for label,mutate in changes:
  bad=copy.deepcopy(data);mutate(bad)
  try:verify(bad)
  except (AssertionError,ValueError,ZeroDivisionError):rejected.append(label)
  else:raise AssertionError('corrupted native packet accepted: '+label)
 return {'status':'PASS','rejected':len(rejected),'controls':rejected}

def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);p.add_argument('--adversarial',action='store_true');a=p.parse_args();path=pathlib.Path(a.export);data=json.loads(path.read_text());r=corruptions(data) if a.adversarial else verify(data);r['export_sha256']=hashlib.sha256(path.read_bytes()).hexdigest();r['utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();target=pathlib.Path(a.receipt);assert not target.exists(),'preserve previous epoch';target.write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2))
if __name__=='__main__':main()
