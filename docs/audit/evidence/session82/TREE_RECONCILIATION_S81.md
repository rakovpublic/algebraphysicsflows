# TREE RECONCILIATION — public HEAD 5044d5f7 vs verified Session 81 bundle tip 05d0594e (T5001–T5003)

Recomputed in Session 82 on 2026-12-17 (not copied from the prior audit).

* Public branch `ccdr-derivation-audit` HEAD: `5044d5f765b6b80dfe0de1d016c590d4e9085aa4`, parent `012be2a917ee64e3b4e46c883e75265ee296f78a`, tree `8dd3096557248d73af4438f41d83d1845d507d43`, message "upd". Tracked files: 16519.
* `session81.bundle` (sha256 f7919ab2ec75fbb660fda118a5c8203571c04d97e096cbf2bff824613a0341c5): `git bundle verify` OK; heads `session81 = 05d0594eb74de3a6ddef76128c50015d07ef6973`, `session80 = 49e9db4e0e16e9132a5de35d6d6f3feaa65c6d36`, `session79 = bb9e8c57e4c7f2dd808f776bd8ab90a2502dff0e`. Chain: 05d0594e ← 7f36a1d9 ← d7696a03 (parents 012be2a9, 49e9db4e). Tracked files at 05d0594e: 16519.
* 05d0594e is **not** an ancestor of 5044d5f7 (the public HEAD is a squashed upload on 012be2a9). Both objects exist locally, so S82-PREREG is a genuine two-parent merge (first parent 5044d5f7, second parent 05d0594e) that keeps the 05d0594e tree; no fabricated parent.

## Path-by-path difference (78 files changed, 6 insertions(+), 1 deletion(-))
* Content: `.gitattributes` present in 05d0594e, absent in 5044d5f7; `pax_global_header` present in 5044d5f7 only (tar metadata); `.gitignore` differs by one duplicated `pax_global_header` stanza. No other blob differs.
* Modes: 75 paths are 100644 in 5044d5f7 and 100755 in 05d0594e (executable bits lost by the web upload), including `tools/hooks/pre-commit`.
* Symlinks / submodules: none in either tree.

## Hygiene applied in S82-PREREG
Tree of 05d0594e kept: `.gitattributes` restored, `pax_global_header` removed (and ignored), 75 executable modes restored. Input tree preserved as first parent; nothing discarded.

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
M	tools/session81/check_independent81.py
M	tools/session81/preregister.py
M	tools/session81/records81.py
M	tools/session81/register_ops81.py
M	tools/session81/upload_manifest.py
M	tools/session81/verify_session81.py
M	tools/session81/write_session81.py
```
