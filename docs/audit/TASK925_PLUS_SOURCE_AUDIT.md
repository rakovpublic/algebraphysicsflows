# Session 38 — source, provenance and verification audit

> Infrastructure disclosure: the workspace became unavailable and the sandbox restarted around16:28–16:30 UTC, interrupting the initial full runs. The clean committed baseline has97 completed suites/591 tests with no failures/errors/skips in those completed XML files, but no full completion/exit marker; it is INCOMPLETE, not PASS. The final-source full suites were retried in `retry-final-*`. The separate baseline evidence gap must not be hidden by a final-source pass.

**Final-source result:** offline Maven clean verify1944 tests/266 suites,0 failures/errors/skips, BUILD SUCCESS; Python442 OK; catalog/coverage/probe/diff exit0. All955 final source hashes match,0 mismatches. Exact committed baseline Python432 OK, but the baseline Maven gap above remains. Local passing tests do not change GitHub CI NOT_RUN.

## Exact live base

`git ls-remote https://github.com/rakovpublic/algebraphysicsflows.git refs/heads/ccdr-derivation-audit` dynamically resolved `f71d2e89122a9eb00750d9d2cf1b52ce505733b2`; it had not advanced beyond the expected commit when work began. An isolated clean clone was used exclusively for the committed-tree rerun; a separate isolated clone received Session38 changes. No user worktree was overwritten. No commit, push, merge, rebase, reset or cherry-pick occurred.

* Tree: `09d4c40a489f5c8ad49e14227003207381ca3bf4`.
* Parent: `b17c5c0be40411ed4ba3c8ca393d837323f44e37`.
* Author and committer: `Your Name <you@example.com>` (placeholder).
* Author/commit time: `2026-12-11T17:22:23+02:00`, exactly `2026-12-11T15:22:23Z`.
* Message: `upd`; GitHub verification reason `unsigned`; no signature.
* Exact parent diff retained in the verification-evidence archive. It changes30 paths,3357 insertions and54 deletions. It is NOT reapplied.
* Final committed HEAD remains the input HEAD. The Session38 deliverable is an intentional uncommitted change set, so there is no new final Git tree object or remote final commit to query. Working-source SHA256 manifest and patch, not a fictitious commit, identify it.

The Session37 source-audit table actually names the PARENT b17c5c0 and its timestamp `2026-12-11T15:53:05+02:00=13:53:05Z`; querying that parent's Git object confirms the table exactly. This is not a conflicting time for f71d2e8. Historical Session37 execution was on b17c5c0, with then-uncommitted output. That output is now committed in f71d2e8. Historical execution descriptions and the original CRLF manifest remain historical evidence; they are not rewritten as though Session37 ran on f71d2e8.

## Raw committed-blob manifest reconciliation

The original `TASK919_PLUS_SOURCE_MANIFEST.json` has953 paths and aggregate SHA256 `a39634d6dd4848c635edbf797d12edb025970d4ca01b557ec866b12c3229e621`.

Session38 enumerated raw objects with `git ls-tree -rz --full-tree HEAD` and read each historical source blob with `git cat-file blob <object>`. SHA256 was computed on those bytes, not the Git SHA1, a filename, or checkout bytes. Results:

*953 present;6 raw historical-hash matches;947 mismatches;0 missing;0 extra in the stated scoped source set.
* All947 mismatches match exactly after converting committed LF text to CRLF. There are no unexplained content mismatches.
* The original working-tree manifest is preserved without regeneration.
* `TASK919_PLUS_COMMITTED_TREE_SOURCE_MANIFEST.json` contains every raw hash, mismatch classification, complete excluded path list, aggregate definition and the exact tested commit/tree.
* The new final working-source manifest uses raw current file bytes and includes the Java/Python/tests/catalog/coverage source set; it is distinct from committed-object provenance. Its aggregate is SHA256 over LF-joined, lexicographically sorted `path sha256` strings, with no final newline. It excludes build products and reports; the exact excluded scope is recorded. A separate deliverable checksum list binds archives, report and patch.

A normalized-byte explanation does not retroactively prove historical test execution. The absent original Session37 verification JSON is not fabricated. `TASK919_PLUS_COMMITTED_TREE_VERIFICATION.json` records a NEW test run on the clean exact commit, with logs/XML. `TASK919_PLUS_VERIFICATION_SUMMARY.json` is an explicitly scoped pointer/current reconstruction, not invented historical totals.

## Existing architecture, no duplicate engine

The new native closure/decomposition, projectivisation, low-CE bridge and actual Dixon-table tests stay in `FiniteAlgebraFieldAction`. The regular-bimodule Dirac constructor extends `FiniteDiracSpectralAction`, whose existing first-order decomposition supplies the classification owner. Local Whitney integration extends `SimplicialCochain`. Six operations are registered in the existing `CCDRFinitePathAlgebra` builder and exposed by `DAOModuleFlow` / `TwoTierFlow`, using the real MathTool/AlgebraFlow execution mechanism.

The CE bridge derives structure constants from actual8x8 matrices, then calls existing `LieSuperElement.Structure.chevalleyEilenberg` / `SemiFreeDGA`. No duplicate CE solver, registry, BV engine or connection engine was introduced. The Python controls are independent validation, not an alternative production engine. They reuse earlier independent elementary Fraction and Cayley–Dickson definitions, never Java certificate output.

## Operation contracts and capacity

| Operation | Input | Output/scope |
|---|---|---|
|native-spectral-bimodule-certificate|[epsilon,s,m], epsilon/s ±1, integer m1..10000|13x8 exact certificate; external complexification; block sizes/multiplicities; min12 witness; inherited-grading nonzero D impossible|
|regular-ko6-dirac|n x2n rational [Re X\|Im X], n1..12|realification4n² x4n² of chosen regular-bimodule D_X; parameter-dependent, not native selection|
|gf3-projective-line|nonzero rational3-vector|rank-one orthogonal projector xx^t/(x^t x); supplied-input equivariance, not a native axis|
|six-block-ce-certificate|[epsilon,mode], mode0 GF1 nonzero Y,1 GF1+ nonzero Y,2 maximal centre|3x8 exact low CE results with trivial block coefficient module; no local4D descent|
|dixon-theta-fold-module-certificate|[s], s ±1|2x8 actual nonassociative table/Theta/nuclear-module and strict-compression obstruction|
|whitney-normalized-mass|positive symmetric4x4 Gram matrix, integer k0..4|local Whitney mass divided by simplex volume; no native global assembly or convergence|

Existing T919/T920 numerical operation contracts remain backward-compatible. The T920 interpretation is corrected: scalar commutant excludes a globally fixed invariant line, NOT the nonconstant equivariant input-dependent projectivisation. Its numerical rank3 is the span of vector plus orbit tangents, not tangent dimension2. The theorem, comments, test name, task records and current/dependent matrices were corrected. The historical manifest itself was not changed.

The tools reject invalid shapes/signs/zero projective input/indefinite metrics rather than inventing output. The regular matrices are parameterized constructions on the specified full-algebra representation; no SM matrices or charge tables were added. The only discrete kernel charges in the new independent test come from the existing actual anomaly-locus solver and native Casimir centre characters.

## Verification, failed diagnostics and final scope

The environment is a provisioned Temurin JDK17.0.21.1+2 and Maven3.9.11 under the existing toolchain directory, with Java8 source/target; Python3.14.4 on x86_64 Linux6.12.119-fly. Absence from PATH was not treated as unavailability. Full Maven builds use the project POM, never manual javac as a substitute. The official continuation probe internally compiles its own existing probe as designed.

Early diagnostics are preserved honestly:

1. A typed flow initially used the wrong binary method and failed compilation; changed to the existing same-result-type custom-member operation.
2. The first CE bridge hit RationalSuperMatrix's representation-size4 bound. It was corrected to derive native brackets and use the existing size16 structure-constant presentation; no capacity was silently enlarged or truncated.
3. The first independent complex-Dirac dimension test mishandled the antilinearity in `C T* C`. Correcting it gives the SAME transpose-skew condition on real and imaginary parts; arbitrary n2 solutions have real dimension3+3. The production constructor's exact KO equations already passed.
4. An initial full Python diagnostic used the old continuation fixture (3411 operations) against the regenerated catalog (3417). The official `continuation_native_probe.py --output docs/audit/CONTINUATION_MATHEMATICS_PROBE.json` updates that fixture. A mere stdout run of the probe does not write it. This was corrected, not bypassed by editing counts.

The targeted new Java class passed10 tests with no failures/errors/skips after those corrections. Final full-suite counts and exact exit codes are ONLY authoritative in `TASK925_PLUS_VERIFICATION_SUMMARY.json`; baseline committed-tree totals are separately authoritative in `TASK919_PLUS_COMMITTED_TREE_VERIFICATION.json`. Raw command logs and XML are retained. No Session36 count is copied into Session37 fields.

The official catalog reports3417 operations and134 builders; coverage validates3958 scoped concepts and191 domain descriptors,9 extension proposals. These are registry scopes, not physical derivation percentages. Synchronization used the repository's own runnable catalog, sync tool, coverage generator and probe output option. No generated count was hand-edited.

## GitHub CI is separate

Separate queries were made for exact-commit Actions runs, check-runs and combined commit statuses: all counts0, combined state pending. Branch tree has no `.github/workflows` files. The API inventory does contain one ACTIVE generated `Dependabot Updates` workflow at `dynamic/dependabot/dependabot-updates`; this is not a project test run on the commit. Branch metadata reports `protected:false`, protection disabled and required checks off/empty. Dedicated protection and required-check endpoints return401 without authentication; their inaccessible content is not claimed independently. Full endpoint URLs, HTTP codes and bodies are in `TASK925_PLUS_CI_EVIDENCE.json`. Local success is not GitHub success. The uncommitted Session38 change set has no remote commit on which Actions could run.

## Artifact use and next frontier

An additional actual-product audit through Maven-compiled RationalDixonZ2 (JShell, no manual javac) proves `(p e1)^2=0 != p(e1^2)=-p`, and `(p e1)(p e2)=(e3+i_C e7)/2` is nonzero in the opposite fold, not in Im(L_p). Thus nonclosure of the fold image is checked on the actual product, not inferred merely from non-nuclearity. Evidence: native-fold-additional.log.

The source ZIP is a compact source/research snapshot, excluding .git, targets, binary dependencies and bulky historical raw artifacts; the patch is the complete auditable Session38 delta against exact f71d2e8. Apply only after checking the base and whether these changes have already landed. The evidence archive retains exact parent diff, logs, XML and manifests without bloating the source ZIP.

Next T925.D is NOT another doubling: inspect `s36Carrier` / `nativeSpectralBimoduleCertificate` and `regularKO6Dirac`, with the new JUnit and independent controls, to find a genuinely native grading/enlargement avoiding Gamma=pi(z), or prove a category-scoped obstruction. All T925–T934 overall remain PARTIAL/OPEN, SM NOT_DERIVED, P1–P6 OPEN, gates0/36.
