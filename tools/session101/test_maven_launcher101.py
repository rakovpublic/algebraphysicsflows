#!/usr/bin/env python3
"""Final-gate-only launcher functional controls using an explicit mock,never Java/Maven acceptance."""
import fcntl,json,os,subprocess,tempfile,unittest
from pathlib import Path
import xml.etree.ElementTree as ET

ROOT=Path(__file__).resolve().parents[2]
PRIVATE=Path('/tmp/s101v2-isolated')
MOCK='''#!/usr/bin/env python3
import fcntl,json,os,sys
from pathlib import Path
with Path('/tmp/s101v2-isolated/maven.lock').open('a+') as other:
    try:
        fcntl.flock(other.fileno(),fcntl.LOCK_EX|fcntl.LOCK_NB)
        held=False
    except BlockingIOError:
        held=True
print(json.dumps({'scope':'MOCK_LAUNCHER_ONLY_NO_MAVEN_JVM','cwd':os.getcwd(),'arguments':sys.argv[1:],'maven_opts':os.environ.get('MAVEN_OPTS'),'inherited_own_lock_held':held}))
'''


class LauncherControls(unittest.TestCase):
    def setUp(self):
        self.temp=tempfile.TemporaryDirectory(prefix='s101-launcher-mock-')
        self.base=Path(self.temp.name);bin=self.base/'bin';bin.mkdir();(bin/'mvn').write_text(MOCK);(bin/'mvn').chmod(0o755);(bin/'java').write_text('#!/bin/sh\nexit 0\n');(bin/'java').chmod(0o755)
        self.env=dict(os.environ,PATH=str(bin)+os.pathsep+os.environ.get('PATH',''),JAVA_HOME=str(self.base),MAVEN_OPTS='',JAVA_TOOL_OPTIONS='',JDK_JAVA_OPTIONS='',_JAVA_OPTIONS='')
    def tearDown(self):
        self.temp.cleanup()
    def invoke(self,*args,**env):
        return subprocess.run(['bash',str(ROOT/'tools/session101/maven101.sh')]+list(args),cwd=ROOT/'groupimp',env=dict(self.env,**env),capture_output=True,text=True,timeout=20)
    def successful(self,*args,**env):
        result=self.invoke(*args,**env);self.assertEqual(0,result.returncode,result.stderr);doc=json.loads(result.stdout);self.assertEqual('MOCK_LAUNCHER_ONLY_NO_MAVEN_JVM',doc['scope']);return doc
    def testActualPomOffersPrivateDirectoryPropertyWithoutChangingExternalDefault(self):
        ns={'m':'http://maven.apache.org/POM/4.0.0'};root=ET.parse(ROOT/'groupimp/pom.xml').getroot();self.assertEqual('${project.basedir}/target',root.find('m:properties/m:s101.build.directory',ns).text);self.assertEqual('${s101.build.directory}',root.find('m:build/m:directory',ns).text)
    def testPrivateBuildActualModuleAndLockSurviveExec(self):
        doc=self.successful('-B','test');self.assertEqual(str(ROOT/'groupimp'),doc['cwd']);self.assertIn('-Ds101.build.directory=/tmp/s101v2-isolated/build',doc['arguments']);self.assertTrue(doc['inherited_own_lock_held']);self.assertIn('-Dthreads=1',doc['arguments']);self.assertIn('-DforkCount=1',doc['arguments'])
    def testExistingSmallerHeapPreservedAndForkDefaultCapped(self):
        doc=self.successful('-B','test',MAVEN_OPTS='-Xmx256m');self.assertTrue(doc['maven_opts'].endswith('-Xmx268435456'));self.assertIn('-DargLine= -Xmx1024m',doc['arguments'])
    def testOversizeHeapRejectedBeforeAnyMockMaven(self):
        for value in ('-Xmx2g','-XX:MaxHeapSize=2048m'):
            result=self.invoke('-B','test',MAVEN_OPTS=value);self.assertEqual(2,result.returncode);self.assertNotIn('MOCK_LAUNCHER',result.stdout)
        self.assertEqual(2,self.invoke('-DargLine=-Xmx2g','test').returncode)
        self.assertEqual(2,self.invoke('test',_JAVA_OPTIONS='-Xmx2g').returncode)
    def testAllowedForkHeapAndArgumentsRetained(self):
        doc=self.successful('-DargLine=-ea -Xmx768m','-Dtest=DeclaredCase','test');self.assertIn('-DargLine=-ea -Xmx768m',doc['arguments']);self.assertIn('-Dtest=DeclaredCase',doc['arguments'])
    def testAlternatePomAndBuildEscapeReject(self):
        for args in [('-f','pom.xml','test'),('--file=other.xml','test'),('-Ds101.build.directory=target','test')]:
            result=self.invoke(*args);self.assertEqual(2,result.returncode);self.assertNotIn('MOCK_LAUNCHER',result.stdout)
    def testMavenFailureFlagsNotMistakenForAlternatePom(self):
        self.successful('-fae','-B','test')
    def testBusyOwnLockRejectsWithoutStoppingAnything(self):
        PRIVATE.mkdir(exist_ok=True,parents=True)
        with (PRIVATE/'maven.lock').open('a+') as lock:
            fcntl.flock(lock.fileno(),fcntl.LOCK_EX|fcntl.LOCK_NB);result=self.invoke('-B','test');self.assertEqual(2,result.returncode);self.assertIn('no process was stopped',result.stderr);self.assertNotIn('MOCK_LAUNCHER',result.stdout)


if __name__=='__main__':
    unittest.main()
