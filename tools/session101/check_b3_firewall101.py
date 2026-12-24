#!/usr/bin/env python3
"""Independent exact checks of bounded raw B3 inputs;not native-physics/all-session acceptance.
Uses only Python Fraction and elementary matrix identities,not Java verdicts as oracles.
The supported observation corpus has rational spectra and dimensions <=3.
"""
from pathlib import Path
from fractions import Fraction as Q
from math import isqrt,prod
import argparse,json,hashlib,copy
checks=[]
def check(k,b):checks.append({'id':k,'pass':bool(b)})
def mat(x):return None if x is None else [[Q(v)for v in r]for r in x]
def tr(a):return sum(a[i][i]for i in range(len(a)))
def ident(n):return [[Q(i==j)for j in range(n)]for i in range(n)]
def transpose(a):return [list(x)for x in zip(*a)]
def mul(a,b):return [[sum(x*y for x,y in zip(r,c))for c in zip(*b)]for r in a]
def dot(x,y):return sum(a*b for a,b in zip(x,y))
def apply(a,x):return [dot(r,x)for r in a]
def rank(a):
 a=[r[:]for r in a];r=0
 for c in range(len(a[0])):
  pivot=next((i for i in range(r,len(a))if a[i][c]),None)
  if pivot is None:continue
  a[r],a[pivot]=a[pivot],a[r];v=a[r][c];a[r]=[x/v for x in a[r]]
  for i in range(len(a)):
   if i!=r:
    v=a[i][c];a[i]=[x-v*y for x,y in zip(a[i],a[r])]
  r+=1
 return r

def inv(a):
 n=len(a);x=[r[:]+s for r,s in zip(a,ident(n))]
 for c in range(n):
  p=next(i for i in range(c,n)if x[i][c]);x[c],x[p]=x[p],x[c];v=x[c][c];x[c]=[z/v for z in x[c]]
  for i in range(n):
   if i!=c:
    v=x[i][c];x[i]=[z-v*w for z,w in zip(x[i],x[c])]
 return [r[n:]for r in x]
def det(a):
 if len(a)==1:return a[0][0]
 return sum((-1)**j*a[0][j]*det([[v for k,v in enumerate(r)if k!=j]for r in a[1:]])for j in range(len(a)))
def minimum(g,u):
 n=len(g);m=mul(inv(g),u)
 if all(not m[i][j]for i in range(n)for j in range(n)if i!=j):value=min(m[i][i]for i in range(n))
 elif n==2:
  t=tr(m);d=det(m);disc=t*t-4*d;rn=isqrt(disc.numerator);rd=isqrt(disc.denominator)
  if Q(rn*rn,rd*rd)!=disc:raise ValueError('bounded checker requires rational observed roots')
  value=(t-Q(rn,rd))/2
 else:raise ValueError('unsupported bounded observation spectrum')
 nullity=n-rank([[u[i][j]-value*g[i][j]for j in range(n)]for i in range(n)])
 return value,nullity

def verify_frame(row):
 label='frame.'+row['case'];g,u,f=map(mat,(row['g'],row['U'],row['frame']));c=row['result']['certificate'];n=len(g)
 check(label+'.g_symmetric',g==transpose(g));check(label+'.g_positive',all(det([r[:k]for r in g[:k]])>0 for k in range(1,n+1)))
 check(label+'.frame_presence',c['frame_supplied']==(f is not None));check(label+'.tensor_presence',c['tensor_supplied']==(u is not None));check(label+'.no_saturation',all(k not in c for k in ['q_sat','chi_D','chi_a','directional_saturation']))
 if f is None or u is None:
  expected='FRAME_DATA_ABSENT'if f is None else'UNDERDETERMINED';check(label+'.missing_no_ranks','q_frame'not in c and'q_sel'not in c)
 else:
  check(label+'.orthonormal',mul(mul(f,g),transpose(f))==ident(n));check(label+'.raw_g',mat(c['g'])==g);check(label+'.raw_U',mat(c['U'])==u);check(label+'.raw_frame',mat(c['frame'])==f)
  vals=[dot(v,apply(u,v))for v in f];low,qsel=minimum(g,u);mn=min(vals);axes=[i for i,x in enumerate(vals)if x==mn];eigen=all(apply(u,v)==[value*x for x in apply(g,v)]for v,value in zip(f,vals));attains=mn==low
  expected='EIGENFRAME_CASE'if eigen else'FRAME_AXIS_SELECTION'
  check(label+'.values',[Q(x)for x in c['frame_values']]==vals);check(label+'.minimum',Q(c['frame_min'])==mn);check(label+'.lambda_min',Q(c['lambda_min'])==low);check(label+'.Rayleigh',mn>=low and c['rayleigh_bound_holds']);check(label+'.q_frame',c['q_frame']==len(axes));check(label+'.axes',c['argmin_frame_axes']==axes);check(label+'.q_sel',c['q_sel']==qsel);check(label+'.eigenframe',c['eigenframe']==eigen);check(label+'.attainment',c['frame_attains_lambda_min']==attains);check(label+'.rank_identification',c['q_frame_identified_with_q_sel']==(eigen and attains and len(axes)==qsel));check(label+'.reading',c['reading']==('EIGENFRAME'if eigen else'FIXED_SOURCE_FRAME'))
 check(label+'.classification',row['classification']==expected)

def verify_model(row,index):
 a=[Q(x)for x in row['input_vector']];n,k=int(a[0]),int(a[1]);L=a[2:2+n];p=int(a[2+n]);position=3+n;pieces=[]
 for _ in range(p):rho=a[position];lo=a[position+1:position+1+n];hi=a[position+1+n:position+1+2*n];pieces.append((rho,[h-l for h,l in zip(hi,lo)]));position+=1+2*n
 if p==0:pieces=[(Q(1),L)]
 label='model.'+str(index);c=row['occupancy']['certificate'];total=sum(rho*prod(ext)for rho,ext in pieces);excluded=[i for i,(_,ext)in enumerate(pieces)if not prod(ext)]
 check(label+'.total_content',Q(c['S_total'])==total);check(label+'.zero_support',c['excluded_zero_measure_pieces']==excluded);check(label+'.branch',c['measure_branch']==('SIGNED'if any(rho<0 for rho,_ in pieces)else'POSITIVE_MEASURE'));check(label+'.no_saturation',all(x not in c for x in ['q_sat','chi_D','chi_a','directional_saturation']))
 if k==1:
  check(label+'.unspecified_kernel','U'not in c)
  if'selection'in row:check(label+'.no_selection','q_sel'not in row['selection']['certificate']and row['classification']=='UNDERDETERMINED')
  return
 u=[[Q(0)for _ in range(n)]for _ in range(n)]
 for rho,ext in pieces:
  if not prod(ext):continue
  normalizer=sum(x*x for x in ext);check(label+'.support_normalizer.'+str(ext),normalizer>0)
  weights=[x*x/normalizer for x in ext]if k==0 else[Q(1,n)]*n;check(label+'.normalized_kernel.'+str(ext),sum(weights)==1)
  for i in range(n):u[i][i]+=rho*prod(ext)*weights[i]
 check(label+'.tensor',mat(c['U'])==u);check(label+'.trace_identity',Q(c['trace'])==tr(u)==total and c['trace_identity'])
 if'selection'in row:
  low,qsel=minimum(ident(n),u);s=row['selection']['certificate'];check(label+'.selection_q',s['q_sel']==qsel);check(label+'.selection_min',Q(s['lambda_min'])==low);check(label+'.selection_type',row['classification']=='CONTINUOUS_SPECTRAL_SELECTION');check(label+'.selection_no_qsat','q_sat'not in s)
 if row['kind']=='nonuniform':
  check(label+'.specified_witness',[u[i][i]for i in range(n)]==[Q(300,1001),Q(3,1001),Q(2700,1001)]);check(label+'.least_axis',min(range(n),key=lambda i:u[i][i])==1)
  area=2*sum(prod(L[j]for j in range(n)if j!=i)for i in range(n));phis=[2*prod(L[j]for j in range(n)if j!=i)/area for i in range(n)];check(label+'.area22',area==22);check(label+'.capacity_mismatch',phis[0]==Q(6,11)and phis[1]==Q(3,11))

def verify(rows):
 for i,row in enumerate(rows):
  if row['kind']=='frame':verify_frame(row)
  else:verify_model(row,i)

def main():
 p=argparse.ArgumentParser();p.add_argument('observations');p.add_argument('--output',required=True);a=p.parse_args();raw=Path(a.observations).read_bytes();data=json.loads(raw);rows=data['rows'];check('actual_case_count',len(rows)==19);verify(rows);baseline=len(checks)
 # Falsification controls for this independent checker,not claimed production PIT mutants.
 controls=[]
 for change in ['q_frame','q_sel','eigenframe','frame_attains_lambda_min','classification','q_sat']:
  altered=copy.deepcopy(rows);r=next(x for x in altered if x.get('case')=='rotated');c=r['result']['certificate']
  if change=='classification':r['classification']='EIGENFRAME_CASE'
  elif change=='q_sat':c[change]=1
  elif isinstance(c[change],bool):c[change]=not c[change]
  else:c[change]+=1
  start=len(checks);verify(altered);caught=any(not x['pass']for x in checks[start:]);del checks[start:];controls.append({'field':change,'detected':caught});check('checker_falsifier.'+change,caught)
 out={'profile':'INDEPENDENT_FRACTION_B3_OBSERVED_INPUTS_NOT_NATIVE_PHYSICS','status':'PASS'if all(c['pass']for c in checks)else'FAIL','input_sha256':hashlib.sha256(raw).hexdigest(),'checker_sha256':hashlib.sha256(Path(__file__).read_bytes()).hexdigest(),'actual_cases':len(rows),'baseline_assertions':baseline,'assertions':len(checks),'failures':sum(not x['pass']for x in checks),'checks':checks,'checker_falsification_controls':controls,'full_170_acceptance':False,'generic_equation_solver':False,'domain':'Supplied rational matrices of dimension<=3 and declared finite piece-moment/isotropic kernels;no native input/law/adoption inferred'};Path(a.output).write_text(json.dumps(out,indent=2)+'\n');print(out['status'],out['assertions'],'checks',out['failures'],'failures');raise SystemExit(out['status']!='PASS')
if __name__=='__main__':main()
