#!/usr/bin/env python3
"""Functional controls for the strict rational/algebraic certificate bridge."""
import argparse,copy,hashlib,json,subprocess,sys,tempfile
from pathlib import Path
p=argparse.ArgumentParser();p.add_argument('--observations',required=True,type=Path);p.add_argument('--algebraic-observations',required=True,type=Path);p.add_argument('--output',required=True,type=Path);args=p.parse_args()
primary=[json.loads(x)for x in args.observations.read_text().splitlines()if x.strip()];certificates=[json.loads(x)for x in args.algebraic_observations.read_text().splitlines()if x.strip()];checker=Path(__file__).with_name('check_spectral_wave101.py');cases=[]
def exercise(name,rows,algebraic,expected):
 with tempfile.TemporaryDirectory()as directory:
  root=Path(directory);raw=root/'observations.jsonl';raw.write_text(''.join(json.dumps(x)+'\n'for x in rows));proof=root/'algebraic.jsonl';proof.write_text(''.join(json.dumps(x)+'\n'for x in (certificates if algebraic is None else algebraic)));out=root/'result.json';command=[sys.executable,str(checker),'--observations',str(raw),'--output',str(out)]
  if name!='missing_algebraic_certificate':command+=['--algebraic-observations',str(proof)]
  run=subprocess.run(command,capture_output=True,text=True,timeout=600);record={'case':name,'expected_exit_success':expected,'actual_exit_code':run.returncode,'pass':(run.returncode==0)==expected,'stdout':run.stdout.strip(),'stderr_tail':run.stderr[-1600:]};cases.append(record)
exercise('unaltered_actual_exports',primary,certificates,True)
exercise('missing_algebraic_certificate',primary,certificates,False)
def changed():
 rows=copy.deepcopy(primary);return rows,next(x for x in rows if x['label']=='algebraic_gap')
rows,o=changed();o['q_sel']=o['q_sel']+1;exercise('wrong_selected_multiplicity',rows,certificates,False)
rows,o=changed();o['cut']=0;exercise('wrong_cut_with_same_payload',rows,certificates,False)
rows,o=changed();o['payload_canonical']+=';unproved-change';o['output_sha256']=hashlib.sha256((o['operation']+'\n'+o['input_sha256']+'\n'+o['region']+'\n'+o['provenance']+'\n'+o['payload_canonical']).encode()).hexdigest();exercise('altered_payload_with_recomputed_hash',rows,certificates,False)
proof=copy.deepcopy(certificates);proof[0]['coefficients'][0]['c'][0][0]='0';exercise('invalid_algebraic_projector_certificate',primary,proof,False)
result={'profile':'SPECTRAL_BRIDGE_FUNCTIONAL_CHECKER_CONTROLS_NOT_PRODUCTION_MUTANTS','status':'PASS'if all(x['pass']for x in cases)else'FAIL','cases':cases,'passed':sum(x['pass']for x in cases),'total':len(cases),'production_or_java_tests_modified':False,'checker_sha256':hashlib.sha256(checker.read_bytes()).hexdigest()};args.output.write_text(json.dumps(result,indent=2)+'\n');print(result['status'],result['passed'],'/',result['total']);sys.exit(0 if result['status']=='PASS'else 1)
