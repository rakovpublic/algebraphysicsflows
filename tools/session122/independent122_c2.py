#!/usr/bin/env python3
"""Reconstruct native Clifford/pure-spinor configurations, not producer verdicts.
Uses existing independent M/Z exact arithmetic and Gaussian elimination. Sparse
products below only skip exact zeros in those same existing matrix types.
"""
import argparse,copy,datetime,hashlib,json,pathlib,itertools
from fractions import Fraction as F
import independent122 as b
M,Z,eye,dec,rank,kernel,inv,rref=b.M,b.Z,b.eye,b.dec,b.rank,b.kernel,b.inv,b.rref
ck,eq=b.check,b.eq

def mm(a,c):
 ck(a.c==c.r,'exact product shape');o=M(a.r,c.c)
 for i,row in enumerate(a.d):
  for k,x in enumerate(row):
   if x:
    for j,y in enumerate(c.d[k]):
     if y:o.d[i][j]=o.d[i][j]+x*y
 return o

def cat(a,c):
 ck(a.r==c.r,'same image ambient');return M(a.r,a.c+c.c).put(0,0,a).put(0,a.c,c)
def same(a,c,label):ck((a.r,a.c)==(c.r,c.c) and rank(a)==a.c and rank(c)==c.c and rank(cat(a,c))==a.c,label)
def image(a):
 _,pv=rref(a);return M(a.r,len(pv),[[row[j] for j in pv] for row in a.d])
def column(a,j):return a.sub(0,a.r,j,1)
def trim(rows,n):
 unique=set()
 for row in rows:
  first=next((z for z in row if z),None)
  if first is not None:unique.add(tuple(z/first for z in row))
 return M(len(unique),n,[[Z(z) for z in row] for row in sorted(unique)]) if unique else M(1,n)
def realrows(values,n):
 rows=[]
 for i in range(len(values[0])):
  rows.append([v[i].r for v in values]);rows.append([v[i].i for v in values])
 return trim(rows,n)
def canonical(a):
 rr,pv=rref(a);return rr.sub(0,len(pv),0,a.c) if pv else M(1,a.c)
def equations(points,point=False):
 rows=[]
 for p in points:
  den=b.tr(mm(p.H(),p));vals=[]
  for s in SP:
   v=mm(s,p)
   if not point:v=v-p.scale(b.tr(mm(p.H(),v))/den)
   vals.append([v.d[i][0] for i in range(16)])
  z=realrows(vals,45);rows.extend(z.d)
 # Rows already have rational Z entries; normalize via real fractions only.
 return canonical(trim([[z.r for z in row] for row in rows],45))
def matrixeq(values):return canonical(realrows([[z for row in a.d for z in row] for a in values],45))
def lin(gs,c):
 o=M(gs[0].r,gs[0].c)
 for i,row in enumerate(c.d):
  if row[0]:o=o+gs[i].scale(row[0])
 return o
EVEN=[m for m in range(32) if m.bit_count()%2==0]
W=[];A=[]
for i in range(5):
 w=M(32,32);a=M(32,32)
 for m in range(32):
  sign=(-1)**((m&((1<<i)-1)).bit_count())
  if m&(1<<i):a.d[m^(1<<i)][m]=Z(sign)
  else:w.d[m|(1<<i)][m]=Z(sign)
 W.append(w);A.append(a)
GA=[W[i]+A[i] for i in range(5)]+[(W[i]-A[i]).scale(Z(0,1)) for i in range(5)]
PAIRS=list(itertools.combinations(range(10),2));SP=[];VP=[]
for a,c in PAIRS:
 t=mm(GA[a],GA[c]);SP.append(M(16,16,[[t.d[i][j] for j in EVEN] for i in EVEN]));f=[]
 for k in [a,c]:
  x=M(10,1);x.d[k%5][0]=Z(1) if k<5 else Z(0,1);x.d[k%5+5][0]=Z(1) if k<5 else Z(0,-1);f.append(x)
 VP.append(mm(f[0],f[1].H())-mm(f[1],f[0].H()))

def nativepoint(v):
 om=dec(v['omega']);ck((om.r,om.c)==(5,5) and v['chart'] in [0,1],'native chart input');o=M(32,32)
 for i in range(5):
  for j in range(i+1,5):
   if om.d[i][j]:o=o+mm(W[i],W[j]).scale(om.d[i][j])
 p=column(eye(32)+o+mm(o,o).scale(Z(F(1,2))),0)
 if v['chart']:p=mm(GA[0],mm(GA[1],p))
 for i in range(32):
  if i not in EVEN:ck(not p.d[i][0],'native even spinor')
 return p,M(16,1,[[p.d[i][0]] for i in EVEN])
def projector(p):
 cols=[mm(g,p) for g in W+A];h=M(32,10,[[cols[j].d[i][0] for j in range(10)] for i in range(32)]);l=kernel(h);ck(l.c==5,'pure-spinor annihilator is actually maximal isotropic');return mm(l,mm(inv(mm(l.H(),l)),l.H()))
def bracket(x,y):
 out=M(45,1);lookup={p:i for i,p in enumerate(PAIRS)}
 def term(a,c,z):
  if a==c:return
  if a>c:a,c,z=c,a,-z
  k=lookup[a,c];out.d[k][0]=out.d[k][0]+z
 for i,(a,c) in enumerate(PAIRS):
  if not x.d[i][0]:continue
  for j,(d,e) in enumerate(PAIRS):
   if not y.d[j][0]:continue
   z=x.d[i][0]*y.d[j][0]*Z(2)
   if c==d:term(a,e,z)
   if a==d:term(c,e,-z)
   if c==e:term(a,d,-z)
   if a==e:term(c,d,z)
 return out

def reconstruct(x):
 points=[];ps=[]
 for i,v in enumerate(x['vertices']):
  p,s=nativepoint(v);points.append(s);pr=projector(p);eq(pr,dec(x['native_projectors'][i]),'original annihilator projector rebuilt from bit Clifford model');ps.append(pr)
 labels=M(16,len(points),[[p.d[i][0] for p in points] for i in range(16)]);eq(labels,dec(x['labels']),'native labels independently generated from original chart/omega data');_,pv=rref(labels);w=M(16,len(pv),[[row[j] for j in pv] for row in labels.d]);wr=mm(inv(mm(w.H(),w)),w.H());eq(w,dec(x['span']),'actual old source pivot span');eq(wr,dec(x['span_retraction']),'actual source span inverse');ck(w.c==x['seed_rank'],'source-generated rank, not an input family target')
 er,ep=equations(points),equations(points,True);es=matrixeq([mm(eye(16)-mm(w,wr),mm(g,w)) for g in SP]);g,pt,sl=kernel(er),kernel(ep),kernel(es)
 for name,actual in [('ray',g),('point',pt),('span_lie',sl)]:same(actual,dec(x[name]),'MAXIMAL '+name+' from all original native labels')
 for key in ['ray','point','span_lie','center','derived']:ck(all(not z.i for row in dec(x[key]).d for z in row),'real native Lie coordinates: '+key)
 g=dec(x['ray']);d=g.c;ck((d,pt.c,sl.c)==(x['ray_dimension'],x['point_dimension'],x['span_dimension']),'actual three distinct isotropy dimensions');fibre=matrixeq([M(1,sum(p.r*p.c for p in ps),[[z for p in ps for row in (mm(v,p)-mm(p,v)).d for z in row]]) for v in VP]);same(kernel(fibre),g,'independent vector annihilator-projector versus spin ray equality')
 phase=M(len(points),d);sg=[];xs=[];trace=M(1,d);probe=dec(x['probe'])
 for a in range(d):
  xx=lin(SP,column(g,a));sx=mm(wr,mm(xx,w));xs.append(xx);sg.append(sx);eq(mm(w,sx),mm(xx,w),'full seed-span invariance');eq(mm(xx,w)-mm(w,sx),M(16,w.c),'actual seed is fixed by conjugation action');ck(b.tr(xx)==Z(),'native Spin representation excludes iI')
  for v,p in enumerate(points):
   z=b.tr(mm(p.H(),mm(xx,p)))/b.tr(mm(p.H(),p));ck(not z.r,'actual skew-Hermitian ray phase');eq(mm(xx,p),p.scale(z),'complete ray eigen-equation');phase.d[v][a]=Z(z.i)
  trace.d[0][a]=Z(-16)*b.tr(sx);eq(mm(xx,probe)-mm(probe,sx),dec(x['probe_actions'][a]),'actual full Hom action includes the RIGHT seed action')
 eq(phase,dec(x['phases']),'all native phase characters');eq(trace,dec(x['module_trace']),'actual induced Hom trace, not left-only Spin trace');ck(rank(phase)==d-pt.c==x['phase_rank'],'EXACT vector-fixing character kernel');same(mm(g,kernel(phase)),pt,'point basis equals kernel of native phase character')
 seen=set();nc=0
 for root in range(len(points)):
  if root in seen:continue
  nc+=1;todo=[root];seen.add(root)
  while todo:
   u=todo.pop()
   for v in range(len(points)):
    if b.tr(mm(points[u].H(),points[v])):
     ck(phase.d[u]==phase.d[v],'nonorthogonal native rays share their phase character')
     if v not in seen:seen.add(v);todo.append(v)
 ck(nc==x['gram_components'] and rank(phase)<=nc,'native Gram connectivity phase bound')
 # Closure and complete center/derived computed in INDEPENDENT native coordinates.
 _,selected=rref(g.T());left=inv(M(d,d,[[g.d[i][j] for j in range(d)] for i in selected]));br=[];centerrows=[]
 for a in range(d):
  for c in range(d):
   z=bracket(column(g,a),column(g,c));co=mm(left,M(d,1,[[z.d[i][0]] for i in selected]));eq(mm(g,co),z,'actual native bracket closure, no projection');br.append(co)
 for a in range(d):
  for k in range(d):centerrows.append([br[c*d+a].d[k][0].r for c in range(d)])
 center=kernel(trim(centerrows,d));der=image(M(d,d*d,[[br[j].d[i][0] for j in range(d*d)] for i in range(d)]));same(center,dec(x['center']),'complete center kernel');same(der,dec(x['derived']),'complete commutator image');eq(mm(phase,der),M(len(points),der.c),'ray characters vanish on derived algebra');ck(center.c==x['center_dimension'] and der.c==x['derived_dimension'],'native center/derived dimensions')
 return {'x':x,'points':points,'ps':ps,'labels':labels,'w':w,'wr':wr,'eq':er,'g':g,'phase':phase,'xs':xs,'sg':sg,'trace':trace}

def centralratio(g):
 d=g.c;_,sel=rref(g.T());left=inv(M(d,d,[[g.d[i][j] for j in range(d)] for i in sel]));co=[]
 for a in range(d):
  for c in range(d):
   z=bracket(column(g,c),column(g,a));co.append(mm(left,M(d,1,[[z.d[i][0]] for i in sel])))
 rows=[[co[a*d+c].d[k][0].r for c in range(d)] for a in range(d) for k in range(d)];cen=kernel(trim(rows,d))
 if cen.c!=1:return None
 z=lin(SP,mm(g,cen));z2=mm(z,z);a=b.tr(z2);c=b.tr(mm(z2,z2));ck(not a.i and not c.i and a.r<0,'actual compact one-dimensional central action');return str(c.r/(a.r*a.r))

def edge(x,by):
 s=by[x['complex']];a,c=x['first'],x['second'];ck([min(a,c),max(a,c)] in s['x']['edges'],'actual original A1 edge, not an invented pair');p,q=s['points'][a],s['points'][c];o=q-p.scale(b.tr(mm(p.H(),q))/b.tr(mm(p.H(),p)));er=equations([p,q]);eo=equations([p,o])
 pp=equations([p],True);rr=equations([o]);em=canonical(M(pp.r+rr.r,45).put(0,0,pp).put(pp.r,0,rr));ec=canonical(M(er.r+em.r,45).put(0,0,er).put(er.r,0,em))
 for name,e in [('raw',er),('orthogonal',eo),('marked',em),('intersection',ec)]:same(kernel(e),dec(x[name]),'complete independently reconstructed native/marked '+name)
 marked=dec(x['marked']);dr=mm(er,marked);ds=mm(s['eq'],marked)
 eq(dr,dec(x['marked_raw_defect']),'actual canonical marked/raw defect, not just its rank');eq(ds,dec(x['marked_source_defect']),'actual canonical full-source defect');ck(dr.iszero()==x['marked_preserves_raw'] and ds.iszero()==x['marked_preserves_source'],'not relabelled dimension agreement')
 rawratio,markedratio=centralratio(dec(x['raw'])),centralratio(marked);ck(rawratio==x['raw_center_moment'] and markedratio==x['marked_center_moment'],'normalization-independent ACTUAL central representation moments');return {'complex':x['complex'],'edge':[a,c],**{n:dec(x[n]).c for n in ['raw','orthogonal','marked','intersection']},'raw_center_moment':rawratio,'marked_center_moment':markedratio}
def arrow(x,by):
 f,t=by[x['from']],by[x['to']];am=M(len(x['vertices']),len(t['points']))
 for i,j in enumerate(x['vertices']):eq(f['points'][i],t['points'][j],'actual old label-preserving arrow');am.d[i][j]=Z(1)
 lm=dec(x['lie']);seed=mm(t['wr'],f['w']);eq(seed,dec(x['seed']),'actual old generated-family map equals seed inclusion');eq(mm(t['w'],seed),f['w'],'actual native seed inclusion');eq(mm(f['g'],lm),t['g'],'complete contravariant Lie inclusion');eq(mm(f['phase'],lm),mm(am,t['phase']),'actual native character square');c=dec(x['C']);eq(mm(c,seed),dec(x['pullback']),'actual Hom restriction on full coefficient module')
 for j in range(t['g'].c):
  sf=mm(f['wr'],mm(t['xs'][j],f['w']));eq(mm(t['sg'][j],seed),mm(seed,sf),'induced seed module intertwining');eq(mm(t['xs'][j],mm(c,seed))-mm(mm(c,seed),sf),mm(mm(t['xs'][j],c)-mm(c,t['sg'][j]),seed),'full Hom module naturality')

def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();path=pathlib.Path(a.export);data=json.loads(path.read_text());by={};results=[]
 for x in data['configurations']:
  print('native configuration',x['complex'],x['source_id'],flush=True);by[x['complex']]=reconstruct(x);results.append({k:x[k] for k in ['complex','source_id','seed_rank','ray_dimension','point_dimension','span_dimension','phase_rank','gram_components','center_dimension','derived_dimension']})
 ck(sorted(by)==list(range(16)),'complete frozen 16-object existing native catalog');edge_results=[edge(x,by) for x in data['edge_comparisons']]
 for x in data['arrows']:arrow(x,by)
 accepted=dict(b.counts);rejected=[]
 def negative(label,x,change,fn):
  z=copy.deepcopy(x);change(z)
  try:fn(z)
  except (AssertionError,ValueError,ZeroDivisionError,IndexError,StopIteration):rejected.append(label);return
  raise AssertionError('corruption survived: '+label)
 def bump(m):m['entries'].append([0,0,'999','0'])
 first=data['configurations'][0]
 for key in ['labels','native_projectors','phases','module_trace','probe_actions']:
  negative('corrupt_'+key,first,lambda z,k=key:bump(z[k][0] if k in ['native_projectors','probe_actions'] else z[k]),reconstruct)
 negative('marked_equals_raw_same_dimension',data['edge_comparisons'][0],lambda z:z.__setitem__('marked',copy.deepcopy(z['raw'])),lambda z:edge(z,by))
 negative('forged_equal_central_representation_moment',data['edge_comparisons'][0],lambda z:z.__setitem__('marked_center_moment',z['raw_center_moment']),lambda z:edge(z,by))
 negative('wrong_native_seed_arrow',data['arrows'][0],lambda z:bump(z['seed']),lambda z:arrow(z,by))
 negative('wrong_native_lie_arrow',data['arrows'][0],lambda z:bump(z['lie']),lambda z:arrow(z,by))
 r={'status':'PASS','scope':'actual finite native configuration, phase and source Hom representation; no physical gauge/background/phase adoption','export_sha256':hashlib.sha256(path.read_bytes()).hexdigest(),'positive_counts':accepted,'configurations':results,'edge_comparisons':edge_results,'native_arrows':len(data['arrows']),'corruption_controls_rejected':rejected,'utc':datetime.datetime.now(datetime.timezone.utc).isoformat()};pathlib.Path(a.receipt).write_text(json.dumps(r,indent=2)+'\n');print(json.dumps(r,indent=2))
if __name__=='__main__':main()
