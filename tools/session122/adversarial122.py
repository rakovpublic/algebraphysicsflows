#!/usr/bin/env python3
"""Reject mathematically corrupted S122 input/export packets independently.
No Java verifier outputs or desired physics are used as reconstruction premises.
"""
import argparse,copy,hashlib,json,pathlib
import independent122 as replay

def entry(x,key,value='999'):
 x[key]['entries'].append([0,0,value,'0'])

def main():
 p=argparse.ArgumentParser();p.add_argument('--export',required=True);p.add_argument('--receipt',required=True);a=p.parse_args();source=pathlib.Path(a.export);data=json.loads(source.read_text());base=data['overlaps'][0];replay.reconstruct(base)
 controls=[]
 for key in ['H','epsilon','D','modified_gamma','raw_B','odd_hessian','spectral_square','spectral_double']:
  controls.append(('corrupted_'+key,base,lambda x,k=key:entry(x,k)))
 controls += [
  ('nonpositive_actual_pairing',base,lambda x:entry(x,'G','-1')),
  ('corrupted_actual_Wilson_input',base,lambda x:entry(x,'D_W')),
  ('wrong_sign_certificate',base,lambda x:x.update(polynomial=['0','-19/30','0','1/30'])),
  ('false_index',base,lambda x:x.update(index='99')),
  ('false_zero_dimension',base,lambda x:x.update(zero_modes=x['zero_modes']+1)),
  ('incomplete_zero_basis',next(x for x in data['overlaps'] if x['label']=='index_control_1'),lambda x:x['zero_basis'].update(entries=[]))]
 results=[]
 for label,original,mutate in controls:
  x=copy.deepcopy(original);mutate(x)
  try:replay.reconstruct(x)
  except AssertionError as exc:results.append({'control':label,'rejected':True,'failed_mathematical_check':str(exc)})
  else:raise AssertionError('CORRUPTION ACCEPTED: '+label)
 out={'status':'PASS','scope':'Independent corrupted finite-input/export rejection, not physical source certification','export_sha256':hashlib.sha256(source.read_bytes()).hexdigest(),'rejected_controls':len(results),'controls':results};pathlib.Path(a.receipt).write_text(json.dumps(out,indent=2)+'\n');print(json.dumps(out,indent=2))
if __name__=='__main__':main()
