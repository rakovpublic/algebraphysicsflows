#!/usr/bin/env python3
"""Maven-only S122 source/action pipeline verification with exact Python replay.
An existing build directory may be reused AFTER the recorded unchanged S121
baseline; incremental compilation is explicit and never called a fresh build.
All export/fixture paths are supplied and failures/partial broad runs retained.
"""
import argparse,datetime,hashlib,json,os,pathlib,signal,subprocess,sys,time,xml.etree.ElementTree as ET
p=argparse.ArgumentParser();p.add_argument('--evidence',required=True);p.add_argument('--build',required=True);p.add_argument('--maven',default='mvn');p.add_argument('--m2');p.add_argument('--tests',default='Session122OverlapSourceTest');p.add_argument('--timeout',type=int,default=0);p.add_argument('--no-independent',action='store_true');a=p.parse_args()
w=pathlib.Path(__file__).resolve().parents[2];e=pathlib.Path(a.evidence).resolve();build=pathlib.Path(a.build).resolve();e.mkdir(parents=True,exist_ok=True)
if (e/'receipt.json').exists():raise RuntimeError('Choose a new evidence epoch; preserve previous receipts')
exports=e/'exports';exports.mkdir(exist_ok=True)
files=['groupimp/src/main/java/mathematics/jordan/Session122OverlapSource.java','groupimp/src/main/java/algebra/concrete/CCDRSession120Operations.java','groupimp/src/main/java/mathematics/jordan/Session107TypedGraph.java','groupimp/src/test/java/mathematics/jordan/Session122OverlapSourceTest.java','groupimp/src/test/java/mathematics/jordan/Session113GraphAssertions.java','groupimp/src/test/java/mathematics/jordan/Session99CriticalDerivationTest.java','groupimp/src/main/java/mathematics/jordan/Session121ActionSymmetry.java','groupimp/src/main/java/mathematics/jordan/Session121GradedAnomalies.java','groupimp/src/main/java/mathematics/jordan/Session120SourceFermionAction.java','tools/session122/independent122.py','tools/session122/verify122.py','tools/session120/independent120_c1.py','groupimp/pom.xml']
hashes={f:hashlib.sha256((w/f).read_bytes()).hexdigest() for f in files}
props=['s109.exports','s110.exports','s111.exports','s112.exports','s113.exports','s114.exports','s114c.exports','s115.exports','s115c.exports','s115d.exports','s116.exports','s116c.exports','s116e.exports','s117.exports','s117c1.exports','s118.exports','s118c1.exports','s119.exports','s119.c1.exports','s119.c2.exports','s120.exports','s120.c1.exports','s121.exports','s122.exports']
cmd=[a.maven,'-o']+(['-Dmaven.repo.local='+str(pathlib.Path(a.m2).resolve())] if a.m2 else [])+['-Ds101.build.directory='+str(build),'-Dmaven.compiler.useIncrementalCompilation=false']+([] if a.tests=='ALL' else ['-Dtest='+a.tests])+['-D'+k+'='+str(exports) for k in props]+['-Ds103.inputs='+str(w/'docs/audit/session103/inputs'),'-DargLine=-Xmx1800m','test']
commands=[cmd]
if not a.no_independent:commands.append([sys.executable,str(w/'tools/session122/independent122.py'),'--export',str(exports/'S122_OVERLAPS.json'),'--receipt',str(e/'independent.json')])
r={'status':'RUNNING','started_utc':datetime.datetime.now(datetime.timezone.utc).isoformat(),'worktree':str(w),'head_at_launch':subprocess.check_output(['git','rev-parse','HEAD'],cwd=w,text=True).strip(),'inputs':hashes,'commands':commands,'runs':[],'build_reuse_explicit':build.exists(),'tests_selector':a.tests,'timeout_seconds':a.timeout};clock=time.monotonic();clock_start_epoch=time.time()
def save():(e/'receipt.json').write_text(json.dumps(r,indent=2)+'\n')
save()
try:
 for i,command in enumerate(commands):
  logpath=e/('maven.log' if i==0 else 'independent.log');timed=False
  with logpath.open('w') as log:
   proc=subprocess.Popen(command,cwd=w/'groupimp' if i==0 else w,stdout=log,stderr=subprocess.STDOUT,start_new_session=True)
   try:rc=proc.wait(timeout=a.timeout if a.timeout and i==0 else None)
   except subprocess.TimeoutExpired:
    timed=True;os.killpg(proc.pid,signal.SIGTERM)
    try:rc=proc.wait(timeout=30)
    except subprocess.TimeoutExpired:os.killpg(proc.pid,signal.SIGKILL);rc=proc.wait()
  r['runs'].append({'command_index':i,'returncode':rc,'timed_out':timed,'log_sha256':hashlib.sha256(logpath.read_bytes()).hexdigest()});save()
  if rc or timed:break
 r['input_hashes_unchanged']=all(hashlib.sha256((w/f).read_bytes()).hexdigest()==h for f,h in hashes.items())
 reports=[]
 for path in (build/'surefire-reports').glob('TEST-*.xml'):
  # A reused build holds older reports too: count ONLY this run's updated reports.
  if path.stat().st_mtime<clock_start_epoch:continue
  try:
   root=ET.parse(path).getroot();reports.append({'class':root.attrib['name'],**{k:int(root.attrib.get(k,0)) for k in ['tests','failures','errors','skipped']}})
  except Exception as exc:reports.append({'file':path.name,'parse_error':str(exc)})
 r['completed_classes']=reports;r['completed_totals']={k:sum(x.get(k,0) for x in reports) for k in ['tests','failures','errors','skipped']}
 r['status']='PASS' if len(r['runs'])==len(commands) and all(x['returncode']==0 and not x['timed_out'] for x in r['runs']) and r['input_hashes_unchanged'] else ('PARTIAL_TIMEOUT' if any(x['timed_out'] for x in r['runs']) else 'FAIL')
except BaseException as ex:r['status']='ERROR';r['error']=repr(ex);raise
finally:
 r['elapsed_seconds']=time.monotonic()-clock;r['finished_utc']=datetime.datetime.now(datetime.timezone.utc).isoformat();save();(e/'DONE').write_text(r['status']+'\n')
print(json.dumps(r,indent=2));raise SystemExit(0 if r['status']=='PASS' else 1)
