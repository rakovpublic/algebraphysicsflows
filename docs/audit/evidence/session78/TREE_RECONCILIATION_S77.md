# Session 77 bundle vs published snapshot: path-by-path tree reconciliation (T4321-T4323, administrative)

- Live public HEAD: f4cdfe2273911aa6317d2e5d37b75730274c70df (parent d2861775d2dc3ccc8995948080d450f4e2da2988; tree 42cce80d2cd7a8ac5c82354e35f52c461f4f6af1), fetched 2026-12-17T12:10:40Z
- Bundle: session77.bundle sha256 3dc3188b9c346472929c5f682ed4d841c767ee7664c3dc201471b277298f3ad9; git bundle verify OK (prerequisites 55cbaaf85eac898826df017572fca6004465364f, f2a210e40430346c3749c919a0139b34cc1bea98 present)
- Bundle heads:
  - cd82deed32df3bdc7bd0b67a914ef0b5cf2a9637 refs/heads/ccdr-derivation-audit
  - cd82deed32df3bdc7bd0b67a914ef0b5cf2a9637 HEAD
  - 202e9853c31afdc3f666e0b40405cc11d32a953b refs/heads/session76-results
  - 4a80296a6ba03df43b61cd1affe89e83b470f0d2 refs/heads/session75-results
  - 92de968e7ebed567faceb376cf3bd2a17889cc0e refs/heads/session74-results
- Full hashes: S77-VERIFY-RECORD cd82deed32df3bdc7bd0b67a914ef0b5cf2a9637; S77-RESULTS 9bec4f9b2744d75e4bfe2ab52cdc764efb248466; S77-PREREG 58f39808a52fcc456d476149d381f2c1e009328d (parents d2861775 + 202e9853)
- Order: 58f39808 < 9bec4f9b < cd82deed (git merge-base --is-ancestor: both true). session76-results 202e9853 and session75-results 4a80296a reachable from cd82deed; session74-results 92de968e is present in the bundle as a ref but is NOT an ancestor of cd82deed (S75 was built on the squashed upload 55cbaaf); it stays reachable through its ref.
- cd82deed is NOT an ancestor of f4cdfe22 (published snapshot is a one-parent upload on d2861775).
- Bundle tip tree 338a74276cf23387c560f472a37972e3aea8343b vs published tree 42cce80d2cd7a8ac5c82354e35f52c461f4f6af1: 43 paths differ, all hygiene, zero content changes:

| change (bundle -> published) | path | resolution in S78-PREREG |
|---|---|---|
| D :100644 000000 | `.gitattributes` | restored (.gitattributes keeps evidence/prompt bytes) |
| A :000000 100644 | `pax_global_header` | removed (tar pax header, not a source file) |
| M :100755 100644 | `tools/hooks/pre-commit` | mode 100755 restored |
| M :100755 100644 | `tools/session73/check_pairs73.py` | mode 100755 restored |
| M :100755 100644 | `tools/session73/check_signs73.py` | mode 100755 restored |
| M :100755 100644 | `tools/session73/check_tree.py` | mode 100755 restored |
| M :100755 100644 | `tools/session73/preregister.py` | mode 100755 restored |
| M :100755 100644 | `tools/session73/records73.py` | mode 100755 restored |
| M :100755 100644 | `tools/session73/run_p1_stack.sh` | mode 100755 restored |
| M :100755 100644 | `tools/session73/verify_session73.py` | mode 100755 restored |
| M :100755 100644 | `tools/session73/write_session73.py` | mode 100755 restored |
| M :100755 100644 | `tools/session74/check_spectral74.py` | mode 100755 restored |
| M :100755 100644 | `tools/session74/check_spinor74.py` | mode 100755 restored |
| M :100755 100644 | `tools/session74/preregister.py` | mode 100755 restored |
| M :100755 100644 | `tools/session74/records74.py` | mode 100755 restored |
| M :100755 100644 | `tools/session74/register_ops74.py` | mode 100755 restored |
| M :100755 100644 | `tools/session74/run_p1_stack.sh` | mode 100755 restored |
| M :100755 100644 | `tools/session74/verify_session74.py` | mode 100755 restored |
| M :100755 100644 | `tools/session74/write_session74.py` | mode 100755 restored |
| M :100755 100644 | `tools/session75/check_independent75.py` | mode 100755 restored |
| M :100755 100644 | `tools/session75/preregister.py` | mode 100755 restored |
| M :100755 100644 | `tools/session75/provenance75.py` | mode 100755 restored |
| M :100755 100644 | `tools/session75/records75.py` | mode 100755 restored |
| M :100755 100644 | `tools/session75/register_ops75.py` | mode 100755 restored |
| M :100755 100644 | `tools/session75/verify_session75.py` | mode 100755 restored |
| M :100755 100644 | `tools/session75/write_session75.py` | mode 100755 restored |
| M :100755 100644 | `tools/session76/check_independent76.py` | mode 100755 restored |
| M :100755 100644 | `tools/session76/preregister.py` | mode 100755 restored |
| M :100755 100644 | `tools/session76/records76.py` | mode 100755 restored |
| M :100755 100644 | `tools/session76/register_ops76.py` | mode 100755 restored |
| M :100755 100644 | `tools/session76/upload_manifest.py` | mode 100755 restored |
| M :100755 100644 | `tools/session76/verify_session76.py` | mode 100755 restored |
| M :100755 100644 | `tools/session76/write_session76.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/check_independent77.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/preregister.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/records77.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/records77_ab.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/records77_dh.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/records77_head.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/register_ops77.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/upload_manifest.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/verify_session77.py` | mode 100755 restored |
| M :100755 100644 | `tools/session77/write_session77.py` | mode 100755 restored |

Resolution: S78-PREREG has first parent f4cdfe22 (live public HEAD) and second parent cd82deed (verified bundle tip); its base tree is the bundle tip tree (identical content to f4cdfe22, with hygiene restored). Both histories are preserved; no file content was chosen between trees because none differs.
