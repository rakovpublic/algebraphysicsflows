# TREE RECONCILIATION — public HEAD 012be2a9 vs verified Session 80 bundle tip 49e9db4e (T4831–T4834)

Recomputed in Session 81 on 2026-12-17 (not copied from the prior audit).

* Public branch `ccdr-derivation-audit` HEAD: `012be2a917ee64e3b4e46c883e75265ee296f78a`, parent `f34352b94e32866890e57d7ec3b4e760120d3632`, tree `e25d2af79649067837aaff88ad9570479268bbe4`, message "upd" (unchanged from the prompt's observation). Tracked files: 16460.
* `session80.bundle` (sha256 f738f9479ab651783343da1397ef417ccbbec15c6eb818e83ba4740d19eb3c28): `git bundle verify` OK; heads `session80 = 49e9db4e0e16e9132a5de35d6d6f3feaa65c6d36`, `session79 = bb9e8c57e4c7f2dd808f776bd8ab90a2502dff0e`; prerequisites `ef086728a1b34a1ec28bb0b7097f4746e57461f7`, `55cbaaf85eac898826df017572fca6004465364f` present. Chain resolved from bundle objects: 49e9db4e ← d0ff0eed ← f9a21552 ← eadc4160 ← 3d2e84f1 (parents f34352b9, bb9e8c57); bb9e8c57 ← 071dfb48. Tracked files at 49e9db4e: 16460.
* 49e9db4e is **not** an ancestor of 012be2a9 (the public HEAD is a squashed upload on f34352b9). Both objects exist locally, so S81-PREREG is a genuine two-parent merge (first parent 012be2a9, second parent 49e9db4e) that keeps the 49e9db4e tree; no fabricated parent.

## Path-by-path difference (71 files changed, 6 insertions(+), 1 deletion(-))
* Content: `.gitattributes` present in 49e9db4e, absent in 012be2a9 (3 lines); `pax_global_header` present in 012be2a9 only (tar metadata, deleted); `.gitignore` differs by one duplicated `pax_global_header` ignore stanza. No other blob differs.
* Modes: 68 paths are 100644 in 012be2a9 and 100755 in 49e9db4e (executable bits lost by the web upload), including the pre-commit hook `tools/hooks/pre-commit`.
* Symlinks / submodules: none in either tree.

## Hygiene applied in S81-PREREG (T4834)
Tree of 49e9db4e kept: `.gitattributes` restored, `pax_global_header` removed (and ignored), 68 executable modes restored, hook `tools/hooks/pre-commit` executable (100755). Input tree preserved as first parent; nothing discarded.

## Name-status list
```
A	.gitattributes
M	.gitignore
D	pax_global_header
M	tools/hooks/pre-commit
M	tools/session73/check_pairs73.py
M	tools/session73/check_signs73.py
M	tools/session73/check_tree.py
M	tools/session73/preregister.py
M	tools/session73/records73.py
M	tools/session73/run_p1_stack.sh
M	tools/session73/verify_session73.py
M	tools/session73/write_session73.py
M	tools/session74/check_spectral74.py
M	tools/session74/check_spinor74.py
M	tools/session74/preregister.py
M	tools/session74/records74.py
M	tools/session74/register_ops74.py
M	tools/session74/run_p1_stack.sh
M	tools/session74/verify_session74.py
M	tools/session74/write_session74.py
M	tools/session75/check_independent75.py
M	tools/session75/preregister.py
M	tools/session75/provenance75.py
M	tools/session75/records75.py
M	tools/session75/register_ops75.py
M	tools/session75/verify_session75.py
M	tools/session75/write_session75.py
M	tools/session76/check_independent76.py
M	tools/session76/preregister.py
M	tools/session76/records76.py
M	tools/session76/register_ops76.py
M	tools/session76/upload_manifest.py
M	tools/session76/verify_session76.py
M	tools/session76/write_session76.py
M	tools/session77/check_independent77.py
M	tools/session77/preregister.py
M	tools/session77/records77.py
M	tools/session77/records77_ab.py
M	tools/session77/records77_dh.py
M	tools/session77/records77_head.py
M	tools/session77/register_ops77.py
M	tools/session77/upload_manifest.py
M	tools/session77/verify_session77.py
M	tools/session77/write_session77.py
M	tools/session78/check_independent78.py
M	tools/session78/preregister.py
M	tools/session78/records78.py
M	tools/session78/records78_ab.py
M	tools/session78/records78_dh.py
M	tools/session78/records78_head.py
M	tools/session78/register_ops78.py
M	tools/session78/upload_manifest.py
M	tools/session78/verify_session78.py
M	tools/session78/write_session78.py
M	tools/session79/check_independent79.py
M	tools/session79/preregister.py
M	tools/session79/records79.py
M	tools/session79/records79_ac.py
M	tools/session79/records79_dh.py
M	tools/session79/records79_head.py
M	tools/session79/register_ops79.py
M	tools/session79/upload_manifest.py
M	tools/session79/verify_session79.py
M	tools/session79/write_session79.py
M	tools/session80/check_independent80.py
M	tools/session80/preregister.py
M	tools/session80/records80.py
M	tools/session80/register_ops80.py
M	tools/session80/upload_manifest.py
M	tools/session80/verify_session80.py
M	tools/session80/write_session80.py
```

## Mode-restored paths
```
tools/hooks/pre-commit
tools/session73/check_pairs73.py
tools/session73/check_signs73.py
tools/session73/check_tree.py
tools/session73/preregister.py
tools/session73/records73.py
tools/session73/run_p1_stack.sh
tools/session73/verify_session73.py
tools/session73/write_session73.py
tools/session74/check_spectral74.py
tools/session74/check_spinor74.py
tools/session74/preregister.py
tools/session74/records74.py
tools/session74/register_ops74.py
tools/session74/run_p1_stack.sh
tools/session74/verify_session74.py
tools/session74/write_session74.py
tools/session75/check_independent75.py
tools/session75/preregister.py
tools/session75/provenance75.py
tools/session75/records75.py
tools/session75/register_ops75.py
tools/session75/verify_session75.py
tools/session75/write_session75.py
tools/session76/check_independent76.py
tools/session76/preregister.py
tools/session76/records76.py
tools/session76/register_ops76.py
tools/session76/upload_manifest.py
tools/session76/verify_session76.py
tools/session76/write_session76.py
tools/session77/check_independent77.py
tools/session77/preregister.py
tools/session77/records77.py
tools/session77/records77_ab.py
tools/session77/records77_dh.py
tools/session77/records77_head.py
tools/session77/register_ops77.py
tools/session77/upload_manifest.py
tools/session77/verify_session77.py
tools/session77/write_session77.py
tools/session78/check_independent78.py
tools/session78/preregister.py
tools/session78/records78.py
tools/session78/records78_ab.py
tools/session78/records78_dh.py
tools/session78/records78_head.py
tools/session78/register_ops78.py
tools/session78/upload_manifest.py
tools/session78/verify_session78.py
tools/session78/write_session78.py
tools/session79/check_independent79.py
tools/session79/preregister.py
tools/session79/records79.py
tools/session79/records79_ac.py
tools/session79/records79_dh.py
tools/session79/records79_head.py
tools/session79/register_ops79.py
tools/session79/upload_manifest.py
tools/session79/verify_session79.py
tools/session79/write_session79.py
tools/session80/check_independent80.py
tools/session80/preregister.py
tools/session80/records80.py
tools/session80/register_ops80.py
tools/session80/upload_manifest.py
tools/session80/verify_session80.py
tools/session80/write_session80.py
```
