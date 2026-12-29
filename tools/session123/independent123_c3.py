#!/usr/bin/env python3
"""Independent source-projector reconstruction and complete ambient kernel solve.
Uses prior standalone Q(i)/BIT Clifford arithmetic, never Java solver outputs as
premises. Old native geometry is SHA/full-object pinned; NEW projector centralizers
are freshly solved. Faithful coefficient reduction checks all full equipment and
solves all NINE completed laws on S+conjugate(S), retaining every scalar unknown.
"""
import argparse,pathlib,json,hashlib,copy,datetime,collections,sys
root=pathlib.Path(__file__).resolve().parents[2];sys.path.insert(0,str(root/'tools/session123'))
import independent123_c2 as h
c,n,s=h.c,h.n,h.s
M,Z,mm,eye,dec,inv,rank,kernel=h.M,h.Z,h.mm,h.eye,h.dec,h.inv,h.rank,h.kernel
counts=collections.Counter();SIX=['scalar-kinetic','scalar-potential','operator-base','operator-affine','pairing','profile']
def ck(ok,label):
 counts['assertions']+=1
 if not ok:raise AssertionError(label)
def eq(a,b,label):
 counts['matrix_equalities']+=1;counts['matrix_entries']+=a.r*a.c;ck(a==b,label)
def same(a,b,label):
 ck((a.r,a.c)==(b.r,b.c) and rank(a)==a.c and rank(b)==b.c and rank(n.cat(a,b))==a.c,label)
def tr(a):return sum((a.d[i][i] for i in range(a.r)),Z())
def constraint_rows(a):
 # Use the EXISTING standalone real-row monic/proportional deduplicator.
 # It preserves every null condition; complex rows keep the legacy path.
 if any(z.i for row in a.d for z in row):return a
 reduced=n.trim([[z.r for z in row] for row in a.d],a.c)
 counts['constraint_rows_before']+=a.r;counts['constraint_rows_after']+=reduced.r
 return reduced

def enable_constraint_normalization():
 global kernel
 original=kernel
 def reduced_kernel(a):return original(constraint_rows(a))
 examples=[M(4,3,[[Z(1),Z(2),Z()],[Z(2),Z(4),Z()],[Z(),Z(),Z()],[Z(),Z(1),Z(1)]]),M(0,3),M(3,2),eye(3),M(2,3,[[Z(0,1),Z(0,2),Z()],[Z(0,2),Z(0,4),Z()]])]
 for a in examples:eq(reduced_kernel(a),original(a),'existing row normalization preserves legacy exact kernel')
 counts['constraint_normalization_primitive_crosschecks']=len(examples)
 kernel=reduced_kernel;h.kernel=reduced_kernel

def compact(a):
 rr,piv=n.rref(constraint_rows(a));return M(len(piv),a.c,rr.d[:len(piv)]) if piv else M(1,a.c)
def projection(p):
 norm=sum((v.bar()*v for row in p.d for v in row),Z());ck(norm.r>0 and not norm.i,'nonzero native spinor norm');return mm(p,p.H()).scale(Z(1)/norm)
def stab(ps):
 rows=[]
 for p in ps:
  cs=[c.comm(p,x) for x in n.SP]
  for i in range(p.r):
   for j in range(p.c):
    for part in ['r','i']:
     row=[Z(getattr(a.d[i][j],part)) for a in cs]
     if any(row):rows.append(row)
 return compact(M(len(rows),len(n.SP),rows))
def geometry(z,prior):
 src=z['source'];c.native_spin(src,prior);labels=dec(src['labels']);ps=[projection(n.column(labels,v)) for v in range(labels.c)];aggregate=eye(labels.r)
 for p in ps:aggregate=aggregate+p
 gram=M(len(ps),len(ps),[[tr(mm(p,q)) for q in ps] for p in ps]);te,ae=stab(ps),stab([aggregate]);tb,ab=kernel(te),kernel(ae)
 for x,y in zip(z['projectors'],ps):eq(dec(x),y,'normalized actual-spin projector')
 ck(len(z['projectors'])==len(ps),'all actual labels retained')
 for key,want in [('aggregate',aggregate),('gram',gram),('tuple_equations',te),('aggregate_equations',ae)]:eq(dec(z[key]),want,'source construction '+key)
 for key,want in [('tuple_basis',tb),('aggregate_basis',ab)]:same(dec(z[key]),want,'complete ambient kernel '+key)
 same(tb,dec(src['ray']),'fresh projector solve versus inherited native ray geometry');ck(z['projector_span_rank']==rank(gram),'actual projector span rank')
 for p in ps:eq(mm(p,p),p,'idempotence');eq(p.H(),p,'Hermitian');ck(tr(p)==Z(1),'rank-one trace')
 rr,piv=n.rref(labels);I=M(labels.c,len(piv),[[rr.d[j][i] for j in range(len(piv))] for i in range(labels.c)]);R=M(len(piv),labels.c)
 for i,j in enumerate(piv):R.d[i][j]=Z(1)
 return dict(src=src,ps=ps,Q=aggregate,G=gram,te=te,ae=ae,tb=tb,ab=ab,I=I,R=R)
def compare_geometry(z,g):
 for key,want in [('aggregate',g['Q']),('gram',g['G']),('tuple_equations',g['te']),('aggregate_equations',g['ae'])]:eq(dec(z[key]),want,'recheck '+key)
 for x,y in zip(z['projectors'],g['ps']):eq(dec(x),y,'recheck projector')
 same(dec(z['tuple_basis']),g['tb'],'recheck full tuple kernel');same(dec(z['aggregate_basis']),g['ab'],'recheck full aggregate kernel');ck(z['projector_span_rank']==rank(g['G']),'recheck projector rank')
def potential(m,policy):
 out={}
 if policy=='LABEL_QUARTIC':
  for i in range(m):k=[0]*m;k[i]=4;out[tuple(k)]=c.F(1)
 elif policy=='RADIAL_QUARTIC':
  for i in range(m):
   for j in range(m):k=[0]*m;k[i]+=2;k[j]+=2;out[tuple(k)]=out.get(tuple(k),0)+1
 else:raise AssertionError('unknown explicit scalar policy')
 return out
def context(N,m,J,G,D,K,V,alpha):
 H=[]
 for d in D:b=mm(J.H(),mm(G,d));H.append((b-b.T()).scale(alpha))
 return dict(N=N,q=N,m=m,J=J,G=G,D=D,H=H,E=eye(N),R=eye(N),K=K,V=V,alpha=alpha)
def compare_restriction_spaces(z,e,label):
 ck(z['native_dimension']==e['d'] and z['parameter_dimension']==e['p'],'actual complete parameter space '+label)
 for k in s.STRICT:same(kernel(dec(z['laws'][k])),kernel(e['laws'][k]),label+' full coefficient-law kernel '+k)
 for key,want in [('basis',e['B']),('action_basis',e['AB']),('native_image',e['image'])]:same(dec(z[key]),want,label+' maximal '+key)
 same(kernel(dec(z['equations'])),e['B'],label+' stacked strict law kernel');same(kernel(dec(z['action_equations'])),e['AB'],label+' stacked action law kernel');ck(z['dimension']==e['B'].c and z['action_dimension']==e['AB'].c and z['native_image_dimension']==e['image'].c and z['scalar_only_dimension']==e['B'].c-e['image'].c,'maximal dimensions '+label)
def pencil(z,g):
 co=z['completion'];o=co['original'];a=o['action'];src=o['source'];ck(src==g['src'],'identical actual source input');m=len(g['ps']);q=g['Q'].r;ck(a['m']==m and a['n']==m and a['q']==q,'derived scalar coordinates, not a Higgs count');V=potential(m,z['potential_policy']);ck(s.poly(a['V'])==V,'actual declared scalar potential');eq(dec(a['K']),eye(m),'source-label kinetic comparison');D=[g['Q']]+g['ps'];alpha=Z(*a['alpha'][0]);frames=list(map(dec,a['X']));ui=inv(dec(o['coefficient_to_spin']));bs=[mm(f,ui) for f in frames];bis=list(map(inv,bs));E=mm(s.diag(frames),s.kron(dec(a['I']),q));R=mm(s.kron(dec(a['R']),q),inv(s.diag(frames)));rawD=[s.diag([mm(b,mm(d,bi)) for b,bi in zip(bs,bis)]) for d in D];J=s.diag([mm(b,bi.C()) for b,bi in zip(bs,bis)]);G=s.diag([mm(bi.H(),bi) for bi in bis]);eq(s.diag(list(map(dec,a['M']))),J,'actual derived original J');eq(s.diag(list(map(dec,a['G']))),G,'actual transported native Hermitian metric')
 eq(dec(a['I']),g['I'],'actual label-derived source inclusion');eq(dec(a['R']),g['R'],'actual pivot retraction')
 for x,y in zip(a['D'],rawD):eq(dec(x),y,'actual source-generated operator, not supplied identity')
 ck(len(a['D'])==m+1,'all labelled affine coefficients');old=context(q,m,eye(q),eye(q),D,eye(m),a['V'],alpha);print('  solve full ambient original coefficient laws',flush=True);oe=h.restricted(old,n.SP);compare_restriction_spaces(z['ambient_original'],oe,'ambient original')
 eps=co['square'];ck(eps in (-1,1) and co['lift']=='OPERATOR','explicit operator completion');zero=M(q,q);jc=h.swap(q,eps);dc=[h.double(d,q) for d in D];ce=context(2*q,m,jc,eye(2*q),dc,eye(m),a['V'],alpha);xs=[h.double(x,q) for x in n.SP];print('  solve ALL NINE completed ambient coefficient laws',flush=True);complete=h.restricted(ce,xs);same(complete['B'],kernel(s.join(oe['laws'],SIX,oe['p'])),'independent nine-law completion agrees with proved six-law theorem');same(dec(z['basis']),complete['B'],'maximal completed AMBIENT joint kernel');same(kernel(dec(z['equations'])),complete['B'],'actual ambient equations have exactly that kernel');same(dec(z['native_image']),complete['image'],'ambient native projection');fixed=kernel(complete['T'].sub(0,complete['T'].r,0,len(n.SP)));same(dec(z['fixed_scalar_kernel']),fixed,'all fixed-scalar directions, not just an inclusion');same(fixed,g['tb'],'fixed-scalar kernel is exact projector tuple stabilizer');ck(z['dimension']==complete['B'].c and z['native_image_dimension']==complete['image'].c and z['scalar_only_dimension']==complete['B'].c-complete['image'].c,'ambient dimensions');ck(z['native_image_equals_ray']==((complete['image'].r,complete['image'].c)==(g['tb'].r,g['tb'].c) and rank(n.cat(complete['image'],g['tb']))==g['tb'].c),'actual ray/native-image equality verdict')
 if z['potential_policy']=='LABEL_QUARTIC':ck(not any(v for row in complete['B'].d[len(n.SP):] for v in row),'zero scalar mixing DERIVED from polynomial, not omitted')
 N=m*q;ej=h.blocks(M(N,N),eye(N),eye(N).scale(Z(eps)),M(N,N),q);eg=h.double(G,q);ed=[h.double(d,q) for d in rawD];ee=h.profile(E,q);er=h.retract(R,q);actual=h.context(co['equipment']);
 ck(s.poly(co['equipment']['V'])==V and actual['m']==m and actual['alpha']==alpha,'identical complete scalar context, not just its symmetry')
 for key,want in [('J',ej),('G',eg),('E',ee),('R',er),('K',eye(m))]:eq(actual[key],want,'full completed actual equipment '+key)
 for x,y in zip(actual['D'],ed):eq(x,y,'full completed source operator')
 ck(len(actual['D'])==len(ed),'all completed coefficients');
 for x,d,rawH in zip(actual['H'],ed,co['equipment']['H']):b=mm(ej.H(),mm(eg,d));want=(b-b.T()).scale(alpha);eq(x,want,'full completed derived Hessian');eq(dec(rawH),want,'exported raw completed Hessian')
 ck(co['operator_preserves'],'all actual source coefficients preserve profile');
 for d,l in zip(ed,co['operator_leakages']):want=mm(d,ee)-mm(ee,mm(er,mm(d,ee)));eq(dec(l),want,'full leakage');ck(not any(v for row in want.d for v in row),'no hidden operator leakage')
 hs,ls=h.original_fields(o,{src['complex']:src});
 for key,oldfields in [('hom_fields',hs),('left_fields',ls)]:
  for x,y in zip(co[key],oldfields):eq(dec(x),h.double(y,q),'actual completed represented native field')
 rays=[n.lin(n.SP,n.column(dec(src['ray']),j)) for j in range(dec(src['ray']).c)];ph=dec(src['phases']);ck(all(row==ph.d[0] for row in ph.d),'executed source has common ray character, not assumed generally');left=[h.double(x,q) for x in rays];chirality=M(2*q,2*q)
 for i in range(q):chirality.d[i][i]=Z(1);chirality.d[q+i][q+i]=Z(-1)
 hom=[x-chirality.scale(Z(0,ph.d[0][j].r)) for j,x in enumerate(left)]
 for key,fields in [('left',left),('hom',hom)]:print('  native '+key+' all-law coefficient solve',flush=True);ne=h.restricted(ce,fields);compare_restriction_spaces(co[key],ne,'completed native '+key)
 return dict(complete=complete,old=oe,fixed=fixed)
def arrow(z,objects):
 f,t=objects[z['from']],objects[z['to']];v=z['vertices'];nf,nt=len(f['ps']),len(t['ps']);q=f['Q'].r;ck(len(v)==nf,'all actual source vertices');L=M(nf,nt);counts_=M(nt,1)
 for i,j in enumerate(v):ck(0<=j<nt,'actual target vertex');eq(f['ps'][i],t['ps'][j],'actual ray-preserving native label');L.d[i][j]=Z(1);counts_.d[j][0]=counts_.d[j][0]+Z(1)
 weighted=eye(q)
 for i,p in enumerate(t['ps']):weighted=weighted+p.scale(counts_.d[i][0])
 eq(f['Q'],weighted,'weighted moment naturality');ud=f['Q']-t['Q'];kd=eye(nf)-mm(L,L.T())
 # Actual source split maps are computed from label rows, not inferred from dimensions.
 def split(g):
  labels=dec(g['src']['labels']);rr,piv=n.rref(labels);I=M(labels.c,len(piv),[[rr.d[j][i] for j in range(len(piv))] for i in range(labels.c)]);R=M(len(piv),labels.c)
  for i,j in enumerate(piv):R.d[i][j]=Z(1)
  return h.profile(s.kron(I,q),q),h.retract(s.kron(R,q),q)
 ef,rf=split(f);et,rt=split(t);T=s.kron(L,2*q);P=mm(rf,mm(T,et));eq(mm(ef,P),mm(T,et),'actual completed-profile pullback square');jf,jt=h.swap(ef.c//2,-1),h.swap(et.c//2,-1);eq(mm(jf,P.C()),mm(P,jt),'completed J/profile arrow');df=h.double(s.diag([f['Q'] for _ in range(nf)]),q);dt=h.double(s.diag([t['Q'] for _ in range(nt)]),q);od=mm(df,T)-mm(T,dt);pd=mm(rf,mm(od,et));eq(mm(df,T),mm(T,h.double(s.diag([weighted for _ in range(nt)]),q)),'actual weighted full-field operator square')
 for key,want in [('counts',counts_),('unweighted_defect',ud),('scalar_push',L.T()),('kinetic_defect',kd),('field_pullback',T),('profile_pullback',P),('operator_defect',od),('profile_operator_defect',pd)]:eq(dec(z[key]),want,'actual native-arrow '+key)
 ck(z['unweighted_natural']==(rank(ud)==0),'unweighted naturality verdict');ck(z['scalar_kinetic_natural']==(rank(kd)==0),'scalar kinetic verdict');return dict(ud=ud,od=od,pd=pd)
def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);args=p.parse_args();h.enable_exact_zero_reuse();enable_constraint_normalization();ep=pathlib.Path(args.export);data=json.loads(ep.read_text());pin=root/'docs/audit/session123/evidence/S123_NATIVE_CHARACTERS.json';v=json.loads((root/'docs/audit/session123/VERIFICATION.json').read_text());ck(hashlib.sha256(pin.read_bytes()).hexdigest()==v['accepted_independent_native']['receipt']['export_sha256'],'prior native input certificate pin');prior={z['source']['complex']:z['source'] for z in json.loads(pin.read_text())['configurations']};objects={}
 for z in data['geometry']:ci=z['source']['complex'];print('GEOMETRY',ci,flush=True);objects[ci]=geometry(z,prior)
 ck(set(objects)==set(prior),'entire existing native catalog');results=[]
 for z in data['pencils']:print('PENCIL',z['label'],flush=True);results.append(pencil(z,objects[z['completion']['original']['source']['complex']]))
 ck(len(results)==2 and {z['potential_policy'] for z in data['pencils']}=={'RADIAL_QUARTIC','LABEL_QUARTIC'},'both explicit scalar policies');as_=[arrow(z,objects) for z in data['arrows']];ck(len(as_)==3 and any(rank(a['pd']) for a in as_),'actual nonzero operator defect survives profile restriction');positive=dict(counts);neg=[]
 def reject(label,run):
  try:run()
  except (AssertionError,KeyError,IndexError,ValueError):neg.append(label);return
  raise AssertionError('corruption survived '+label)
 for label,key in [('wrong_projector','projectors'),('wrong_aggregate','aggregate'),('wrong_Gram','gram'),('wrong_tuple_equation','tuple_equations'),('wrong_aggregate_kernel','aggregate_basis')]:
  z=copy.deepcopy(data['geometry'][0]);c.wreck_kernel(z[key]) if key=='aggregate_basis' else c.bump(z[key][0] if key=='projectors' else z[key]);reject(label,lambda z=z:compare_geometry(z,objects[0]))
 for label,key in [('hide_weight_counts','counts'),('hide_unweighted_defect','unweighted_defect'),('hide_full_operator_defect','operator_defect'),('hide_profile_operator_defect','profile_operator_defect'),('wrong_profile_arrow','profile_pullback')]:
  z=copy.deepcopy(data['arrows'][0]);c.bump(z[key]);reject(label,lambda z=z:arrow(z,objects))
 z=copy.deepcopy(data['pencils'][0]);c.wreck_kernel(z['basis']);reject('wrong_complete_ambient_kernel',lambda:same(dec(z['basis']),results[0]['complete']['B'],'corrupt ambient kernel'));z=copy.deepcopy(data['pencils'][0]);z['native_image_equals_ray']=not z['native_image_equals_ray'];expected=(results[0]['complete']['image'].c==objects[0]['tb'].c and rank(n.cat(results[0]['complete']['image'],objects[0]['tb']))==objects[0]['tb'].c);reject('false_ray_equality',lambda:ck(z['native_image_equals_ray']==expected,'false equality'))
 z=copy.deepcopy(data['geometry'][0]);
 for entry in z['tuple_basis']['entries']:
  if entry[1]==0:entry[2]=str(2*c.F(entry[2]));entry[3]=str(2*c.F(entry[3]))
 compare_geometry(z,objects[0]);out={'status':'PASS','geometry_cases':len(objects),'pencil_cases':len(results),'native_arrows':len(as_),'positive_counts':positive,'corruptions_rejected':neg,'legitimate_rebasings_accepted':1,'exact_zero_primitive_crosschecks':h.counts['exact_zero_primitive_crosschecks'],'constraint_normalization_primitive_crosschecks':counts['constraint_normalization_primitive_crosschecks'],'constraint_normalization':'Existing standalone monic/proportional real-row deduplication before UNCHANGED legacy Gaussian kernel; complex rows use unchanged path. All nine law defects and every scalar variable remain.','export_sha256':hashlib.sha256(ep.read_bytes()).hexdigest(),'pencil_dimensions':[{'label':z['label'],'dimension':e['complete']['B'].c,'native_image':e['complete']['image'].c,'fixed_scalar':e['fixed'].c} for z,e in zip(data['pencils'],results)],'aggregate_dimensions':[{'complex':i,'tuple':g['tb'].c,'aggregate':g['ab'].c,'projector_span':rank(g['G'])} for i,g in objects.items()],'method':'Fresh full ambient projector solves; all equipment checked in full field coordinates; independent nine-law full-ambient coefficient solve using proved faithful repeated-block/profile reduction, all scalar mixing retained; no Java equations/verdict as premise','native_input_reuse':'Full-object/SHA prior geometry pin; fresh projector centralizer solve, not a fresh original-ray/pure-spinor geometry solve','utc':datetime.datetime.now(datetime.timezone.utc).isoformat()};pathlib.Path(args.receipt).write_text(json.dumps(out,indent=2)+'\n');print(json.dumps(out,indent=2))
if __name__=='__main__':main()
