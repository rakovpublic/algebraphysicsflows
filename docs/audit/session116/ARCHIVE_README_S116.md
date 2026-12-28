# Session116 source archive

This ZIP is produced with `git archive` from the final owned delivery commit. Its filename and ZIP comment bind that commit. It contains `groupimp/pom.xml`, all main/test source and resources, the new S116 controls, and current S116 proofs/records/receipts. No build/target/cache/Surefire tree or Git object history is included.

The same original workspace Git project retains every owned commit. The immutable public predecessor is:

`https://github.com/rakovpublic/algebraphysicsflows/tree/8d36d174cffee0b76dcd87a9433ebd729d147506`

Historical prefix records resolve by the exact commit/path/SHA256/JSON-pointer references in the S116 records; they are intentionally not recursively copied into this ZIP. For example, obtain a historical record with `git show <commit>:<path>` in the original project or use its immutable GitHub blob URL. Source authority uploads remain user-owned workspace files with exact hash bindings, not redistributed here.

## What passed

As-used code/test/control source commit `901d340ac3be91d928b68fce2daff8e632b84543`, C1 freeze commit `83e2997f`. Four selected Java tests and the combined independent reconstruction passed after the sole grouped repair; C0's failures are preserved. See VERIFICATION_S116.json for exact commands, counts, binds and limits.

## Reproduction caveat

The current proof/ledger/verification documents are post-gate annotations. Their bytes intentionally differ from their as-used freeze versions. Running the independent driver directly against current annotated documents is NOT a reproduction of that freeze. Resolve its as-used input versions from the specified original Git commits and authority bindings first. The ZIP preserves source and evidence, not a claim of a second acceptance launch or a self-contained copy of all historical inputs.

Java source can be built from the archived `groupimp/pom.xml` with an established JDK/Maven/dependency installation. The shipped launch runner records the actual cached toolchain and original workspace input layout; those paths are not portable package-manager configuration. No build or test is run when this archive is opened.

This is accepted relative algebraic work, **not** a complete source-relative Standard Model derivation or full implementation of every S116 clause. The derivation§11 and handoff list both genuine unfinished finite comparisons and missing physical source implications.
