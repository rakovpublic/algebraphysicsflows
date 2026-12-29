# Complete committed-source and archive binding

## Why this binding is separate from a workspace posthash

The first verification launch SHA256-bound every actual Java source, every Python
verification-tool source and the module POM: 2,233 files. The owned worktree's
Java sources/POM were not edited during or after its Maven executions. The
focused default Maven lifecycle and broader tests are recorded separately.

A full serial workspace posthash was stopped after excessive remote-filesystem
I/O. A second all-file concurrent preflight was also stopped before it launched
Maven, rather than claiming a completed gate. Neither is reported as a successful
all-source before/after freeze.

The accepted release instead uses the immutable Git snapshot: every committed
source blob is compared to that complete launch manifest, allowing ONLY the two
explicitly recorded verification-tool repairs. All Java/POM hashes must match
exactly. The repaired independent verifier is run directly and its changed bytes
are pinned. The final ZIP is checked entry-by-entry against the final Git tree,
and its complete source map must match this binding. This is a complete
committed-source/ZIP equality check, **not** a claim that a cancelled workspace
posthash completed or that every runtime resource received a new SHA256 check.
No build directory, compiled class or JUnit report is included in the source ZIP.

## Reproduce the final committed-source check

Run from a clean repository root after checking out the delivery commit (or
initializing the exact source ZIP as described in REPRODUCE.md):

```python
import subprocess,pathlib,tarfile,io,hashlib,json
binding=json.loads(pathlib.Path('docs/audit/session123/evidence/GIT_SOURCE_BINDING.json').read_text())
raw=subprocess.check_output(['git','archive','--format=tar','HEAD',
                             'groupimp/src','tools','groupimp/pom.xml'])
actual={}
with tarfile.open(fileobj=io.BytesIO(raw),mode='r:') as archive:
    for item in archive:
        name=item.name
        selected=(name=='groupimp/pom.xml' or
                  (name.startswith('groupimp/src/') and name.endswith('.java')) or
                  (name.startswith('tools/') and name.endswith('.py')))
        if item.isfile() and selected:
            actual[name]=hashlib.sha256(archive.extractfile(item).read()).hexdigest()
assert actual==binding['source_sha256']
subprocess.run(['git','diff','--exit-code','HEAD','--',
                'groupimp/src','tools','groupimp/pom.xml'],check=True)
print('COMPLETE COMMITTED SOURCE MAP MATCH',len(actual))
```

The release binding outside the ZIP records final commit/tree, ZIP SHA256,
entry/blob/mode checks, the complete source-map comparison and dry-run patch
validation. Its final Git tree may include later evidence/docs commits; the
production and verification source blobs must remain identical to the code
snapshot identified by this certificate. The ZIP comment also carries the
archive commit ID.
