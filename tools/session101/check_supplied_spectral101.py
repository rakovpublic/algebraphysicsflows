#!/usr/bin/env python3
"""Independently recompute supplied finite Gaussian-rational spectral relations; no solver or native inference."""
from fractions import Fraction as Q
from pathlib import Path
import argparse,copy,hashlib,json,re
ZERO=(Q(0),Q(0));ONE=(Q(1),Q(0))
def za(a,b):return(a[0]+b[0],a[1]+b[1])
def zm(a,b):return(a[0]*b[0]-a[1]*b[1],a[0]*b[1]+a[1]*b[0])
def parse(raw,n):
 if not isinstance(raw,list)or len(raw)!=n or any(not isinstance(row,list)or len(row)!=n for row in raw):raise ValueError('Square finite matrix shape required')
 out=[]
 for row in raw:
  rr=[]
  for z in row:
   if not isinstance(z,list)or len(z)!=2 or any(not isinstance(v,str)or len(v)>10000 for v in z):raise ValueError('Exact bounded-string Gaussian pair required')
   rr.append((Q(z[0]),Q(z[1])))
  out.append(rr)
 return out
def ident(n):return[[ONE if i==j else ZERO for j in range(n)]for i in range(n)]
def add(a,b):return[[za(x,y)for x,y in zip(ar,br)]for ar,br in zip(a,b)]
def scale(a,s):return[[(x*s,y*s)for x,y in row]for row in a]
def minus(a,b):return add(a,scale(b,-1))
def mul(a,b):
 n=len(a);out=[[ZERO for _ in range(n)]for _ in range(n)]
 for i in range(n):
  for j in range(n):
   for k in range(n):out[i][j]=za(out[i][j],zm(a[i][k],b[k][j]))
 return out
def conj(a):return[[(x,-y)for x,y in row]for row in a]
def trans(a):return[list(row)for row in zip(*a)]
def adj(a):return trans(conj(a))
def comm(a,b):return minus(mul(a,b),mul(b,a))
def zero(a):return all(z==ZERO for row in a for z in row)
def dump(x):return json.dumps(x,ensure_ascii=False,separators=(',',':'))
def sha(s):return hashlib.sha256(s.encode()).hexdigest()
ASSUMPTIONS=['Supplied H=C^n,1<=n<=8;entire finite Hilbert-space operator domain;supplied represented generators,antiunitary and optional grading','No source-native fermionic module,spacetime Spin action,connection,descent,analytic index or anomaly derivation']
SCOPE='FINITE_SUPPLIED_AXIOM_VERIFICATION_NOT_NATIVE_FERMION_OR_ANALYTIC_INDEX'

def verify(folder):
 checks=[];records=[]
 def ck(key,value):checks.append({'id':key,'pass':bool(value)})
 def audit(doc,label,depth=0):
  if depth>8:raise ValueError('Transport depth exceeds8')
  c=doc['certificate'];x=c['inputs'];n=x['dimension'];ko=x['ko_dimension'];ck(label+'.dimension',type(n)is int and 1<=n<=8);ck(label+'.ko',type(ko)is int and 0<=ko<=7)
  if type(n)is not int or not 1<=n<=8 or type(ko)is not int or not 0<=ko<=7:raise ValueError('Invalid dimension/KO input')
  if not isinstance(x['generators'],list)or not 1<=len(x['generators'])<=8:raise ValueError('Finite generator cap1..8')
  ck(label+'.certificate_fields',set(c)=={'schema','scope','inputs','star_generator_count','residuals','finite_relations_hold','finite_positive_verifier_implemented','native_positive_verifier_implemented','native_fermionic_module_derived','analytic_index_claimed','operator_domain','transport_depth','transport_kind','transport_parent_hash','transport_parent_payload','basis_W','execution'});ck(label+'.input_fields',set(x)=={'dimension','ko_dimension','D','U','gamma','generators'});ck(label+'.integer_metadata',type(c['star_generator_count'])is int and type(c['transport_depth'])is int and 0<=c['transport_depth']<=8)
  d=parse(x['D'],n);u=parse(x['U'],n);g=None if x['gamma']is None else parse(x['gamma'],n);generators=[parse(a,n)for a in x['generators']];ck(label+'.generators',1<=len(generators)<=8 and len({tuple(tuple(row)for row in a)for a in generators})==len(generators));ck(label+'.ko_parity',(g is not None)==(ko%2==0));unit=ident(n);byj=lambda a:mul(mul(u,conj(a)),adj(u));eps=(1,1,-1,-1,-1,-1,1,1)[ko];epsd=(1,-1,1,1,1,-1,1,1)[ko]
  residuals={'unitarity':minus(mul(u,adj(u)),unit),'J_square':minus(mul(u,conj(u)),scale(unit,eps)),'D_self_adjoint':minus(adj(d),d),'J_D':minus(byj(d),scale(d,epsd))}
  ck(label+'.typed_domain.unitarity',zero(residuals['unitarity']));ck(label+'.typed_domain.J_square',zero(residuals['J_square']));ck(label+'.typed_domain.D_self_adjoint',zero(residuals['D_self_adjoint']))
  if g is not None:
   residuals.update(gamma_square=minus(mul(g,g),unit),gamma_self_adjoint=minus(adj(g),g),gamma_D=add(mul(g,d),mul(d,g)),J_gamma=minus(byj(g),scale(g,1 if ko%4==0 else-1)))
   for i,a in enumerate(generators):residuals['gamma_rep_'+str(i)]=comm(g,a)
   for role in('gamma_square','gamma_self_adjoint','gamma_D')+tuple('gamma_rep_'+str(i)for i in range(len(generators))):ck(label+'.typed_domain.'+role,zero(residuals[role]))
  star=list(generators)
  for a in generators:
   if adj(a)not in star:star.append(adj(a))
  for i,a in enumerate(star):
   for j,b in enumerate(star):opposite=byj(adj(b));residuals['order_zero_'+str(i)+'_'+str(j)]=comm(a,opposite);residuals['first_order_'+str(i)+'_'+str(j)]=comm(comm(d,a),opposite)
  ck(label+'.star_count',c['star_generator_count']==len(star));ck(label+'.residual_names',set(c['residuals'])==set(residuals))
  for name,actual in residuals.items():
   row=c['residuals'].get(name,{});ck(label+'.'+name+'.fields',set(row)=={'matrix','zero'});ck(label+'.'+name+'.matrix',parse(row['matrix'],n)==actual);ck(label+'.'+name+'.zero',row.get('zero')is zero(actual))
  verdict=all(zero(v)for v in residuals.values());ck(label+'.computed_verdict',c['finite_relations_hold']is verdict);ck(label+'.status',doc['status']==('SUPPLIED_FINITE_REAL_TRIPLE_VERIFIED'if verdict else'SUPPLIED_FINITE_REAL_TRIPLE_RELATIONS_FAIL'));ck(label+'.provenance',doc['provenance']=='PREMISE_SUPPLIED');ck(label+'.schema',c['schema']=='SuppliedFiniteRealTriple-v1'and c['scope']==SCOPE);ck(label+'.assumptions',doc['assumptions']==ASSUMPTIONS and doc['source_quotes']==[]);ck(label+'.hypotheses',doc['hypotheses']=={'actual supplied finite matrix data':'PASS','finite operator domain specified;no native physical promotion':'PASS'});ck(label+'.physical_firewall',c['finite_positive_verifier_implemented']is True and all(c[k]is False for k in('native_positive_verifier_implemented','native_fermionic_module_derived','analytic_index_claimed')));ck(label+'.domain',c['operator_domain']=='entire supplied finite Hilbert space C^n');e=c['execution'];payload=copy.deepcopy(doc);payload['certificate'].pop('execution');payload=dump(payload)
  if c['transport_parent_payload']is None:
   ck(label+'.root',c['transport_parent_hash']is None and c['basis_W']is None and c['transport_depth']==0 and c['transport_kind']=='NONE');ck(label+'.operation',doc['operation']=='ComplexOperator(Qi).certify-real-triple');expected='SuppliedFiniteRealTriple-v1\n'+dump(x)
  else:
   raw_parent=c['transport_parent_payload'];ck(label+'.parent_hash',sha(raw_parent)==c['transport_parent_hash']);parent=json.loads(raw_parent);p=audit(parent,label+'.parent',depth+1);w=parse(c['basis_W'],n);ck(label+'.W_unitary',mul(w,adj(w))==unit);ck(label+'.parent_dimensions',n==p['n']and ko==p['ko']);transform=lambda a:mul(mul(w,a),adj(w));ck(label+'.D_covariant',d==transform(p['D']));ck(label+'.generators_covariant',generators==[transform(a)for a in p['generators']]);ck(label+'.gamma_covariant',g==(None if p['gamma']is None else transform(p['gamma'])));ck(label+'.antiunitary_covariant',u==mul(mul(w,p['U']),trans(w)));ck(label+'.verdict_preserved',verdict is p['verdict']);ck(label+'.depth',c['transport_depth']==parent['certificate']['transport_depth']+1 and 1<=c['transport_depth']<=8);ck(label+'.transport_scope',c['transport_kind']=='UNITARY_BASIS_COVARIANCE_ONLY_NOT_DESCENT_OR_INDEX');ck(label+'.operation',doc['operation']=='ComplexOperator(Qi).transport-real-triple-certificate');expected='SuppliedFiniteRealTripleTransport-v1\n'+c['transport_parent_hash']+'\n'+dump(c['basis_W'])
  ck(label+'.input_canonical',e['input_canonical']==expected);ck(label+'.operation_id',e['operation_id']==doc['operation']);ck(label+'.run',re.fullmatch(re.escape(doc['operation'])+r':[1-9][0-9]*',e['run_id'])is not None);ck(label+'.execution_scope',e['region']=='supplied-finite-real-spectral-data'and e['provenance']==doc['provenance']=='PREMISE_SUPPLIED');ck(label+'.input_hash',e['input_hash']==sha(expected));ck(label+'.payload_hash',e['payload_sha256']==sha(payload));ck(label+'.output_hash',e['output_hash']==sha(doc['operation']+'\n'+sha(expected)+'\n'+e['region']+'\n'+doc['provenance']+'\n'+payload))
  return {'n':n,'ko':ko,'D':d,'U':u,'gamma':g,'generators':generators,'verdict':verdict}
 paths=sorted(Path(folder).glob('*.json'))
 if not paths:raise ValueError('No actual finite spectral observations')
 for path in paths:
  if path.stat().st_size>16*1024*1024:raise ValueError('Observation exceeds16MiB')
  result=audit(json.loads(path.read_text()),path.stem);records.append({'observation':path.name,'independent_finite_relations_hold':result['verdict'],'sha256':hashlib.sha256(path.read_bytes()).hexdigest()})
 return {'profile':'INDEPENDENT_SUPPLIED_FINITE_SPECTRAL_RELATIONS_AND_BASIS_COVARIANCE','status':'PASS_SCOPED_FINITE_DATA'if all(c['pass']for c in checks)else'FAIL','checks':checks,'passed':sum(c['pass']for c in checks),'total':len(checks),'records':records,'observations':len(records),'uses_Java_expected_values_as_oracles':False,'native_positive_verifier_implemented':False,'native_physical_arrows_newly_closed':0,'full_170_acceptance':False,'scope':'Existing supplied finite-matrix axioms and exact unitary change of basis only;no native fermion,manifold,descent,analytic index,anomaly or general solver claim.'}
def main(argv=None):
 p=argparse.ArgumentParser();p.add_argument('--observations',required=True,type=Path);p.add_argument('--output',required=True,type=Path);a=p.parse_args(argv)
 try:r=verify(a.observations)
 except Exception as e:r={'status':'ERROR','error_type':type(e).__name__,'error':str(e),'full_170_acceptance':False}
 a.output.parent.mkdir(exist_ok=True,parents=True);a.output.write_text(json.dumps(r,indent=2)+'\n');print(r['status'],r.get('passed'),r.get('total'));return 0 if r['status']=='PASS_SCOPED_FINITE_DATA'else 1
if __name__=='__main__':raise SystemExit(main())
