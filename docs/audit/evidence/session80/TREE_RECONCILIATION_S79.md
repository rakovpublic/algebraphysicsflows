# Tree reconciliation: public HEAD f34352b9 vs verified Session 79 bundle tip bb9e8c57 (T4661–T4664, T4824)

* Public branch `ccdr-derivation-audit` fetched 2026-12-17 ~16:00Z: HEAD `f34352b94e32866890e57d7ec3b4e760120d3632` (unchanged from the prompt), single parent `a9c0ceb5d54e89d059eb49555f7b260c62f89e5e`, tree `5d26e50cd18ff6a303ebc3b23f30d982031c60ee`, 16408 tracked paths, no submodules, no symlinks changed.
* Session 79 bundle (Co-Scientist output folder "Session 79 Maven Java toolchain check/session79.bundle", sha256 `dcb9b539a9c69bf10b032446b1eeb3c2d694f9d77cecababc5a113c2b86c6b45`): `git bundle verify` OK (prerequisite f2a210e4 present); refs session79 = `bb9e8c57e4c7f2dd808f776bd8ab90a2502dff0e`, session78 = 92b6ccbb, session77 = cd82deed, session76-results = 202e9853, session75-results = 4a80296a, session74-results = 92de968e. bb9e8c57 resolves locally (parent 071dfb48, grandparent 83fc4a0b with parents a9c0ceb5 + 92b6ccbb); it is not on GitHub (the published commit is a one-parent squash).
* `git diff bb9e8c57 f34352b9`: **no content difference** in any file; 63 hygiene differences, all recomputed here: `.gitattributes` deleted, `pax_global_header` added, and **61** executable-mode flips 100755 → 100644 (list below). The S79 prompt's "61" is confirmed by this recomputation, not copied.
* Repair in S80-PREREG: `.gitattributes` restored byte-identical from bb9e8c57, `pax_global_header` removed, the 61 modes restored to 100755; `.gitignore` now ignores `pax_global_header` (recurrence prevention together with `tools/hooks/pre-commit`). After the repair the S80-PREREG tree differs from bb9e8c57 only by the Session 80 preregistration files and the `.gitignore` line.
* S80-PREREG parents: first `f34352b9` (live HEAD), second `bb9e8c57` (restores the Session 79 ancestry 83fc4a0b < 071dfb48 < bb9e8c57).

## The 61 restored executable modes
- `tools/hooks/pre-commit`
- `tools/session73/check_pairs73.py`
- `tools/session73/check_signs73.py`
- `tools/session73/check_tree.py`
- `tools/session73/preregister.py`
- `tools/session73/records73.py`
- `tools/session73/run_p1_stack.sh`
- `tools/session73/verify_session73.py`
- `tools/session73/write_session73.py`
- `tools/session74/check_spectral74.py`
- `tools/session74/check_spinor74.py`
- `tools/session74/preregister.py`
- `tools/session74/records74.py`
- `tools/session74/register_ops74.py`
- `tools/session74/run_p1_stack.sh`
- `tools/session74/verify_session74.py`
- `tools/session74/write_session74.py`
- `tools/session75/check_independent75.py`
- `tools/session75/preregister.py`
- `tools/session75/provenance75.py`
- `tools/session75/records75.py`
- `tools/session75/register_ops75.py`
- `tools/session75/verify_session75.py`
- `tools/session75/write_session75.py`
- `tools/session76/check_independent76.py`
- `tools/session76/preregister.py`
- `tools/session76/records76.py`
- `tools/session76/register_ops76.py`
- `tools/session76/upload_manifest.py`
- `tools/session76/verify_session76.py`
- `tools/session76/write_session76.py`
- `tools/session77/check_independent77.py`
- `tools/session77/preregister.py`
- `tools/session77/records77.py`
- `tools/session77/records77_ab.py`
- `tools/session77/records77_dh.py`
- `tools/session77/records77_head.py`
- `tools/session77/register_ops77.py`
- `tools/session77/upload_manifest.py`
- `tools/session77/verify_session77.py`
- `tools/session77/write_session77.py`
- `tools/session78/check_independent78.py`
- `tools/session78/preregister.py`
- `tools/session78/records78.py`
- `tools/session78/records78_ab.py`
- `tools/session78/records78_dh.py`
- `tools/session78/records78_head.py`
- `tools/session78/register_ops78.py`
- `tools/session78/upload_manifest.py`
- `tools/session78/verify_session78.py`
- `tools/session78/write_session78.py`
- `tools/session79/check_independent79.py`
- `tools/session79/preregister.py`
- `tools/session79/records79.py`
- `tools/session79/records79_ac.py`
- `tools/session79/records79_dh.py`
- `tools/session79/records79_head.py`
- `tools/session79/register_ops79.py`
- `tools/session79/upload_manifest.py`
- `tools/session79/verify_session79.py`
- `tools/session79/write_session79.py`
