# Session 78 bundle vs published snapshot a9c0ceb: path-by-path tree reconciliation (T4491-T4493, administrative)

- Live public HEAD (branch ccdr-derivation-audit, fetched 2026-12-17T13:56Z): a9c0ceb5d54e89d059eb49555f7b260c62f89e5e, ONE parent f4cdfe2273911aa6317d2e5d37b75730274c70df, tree 2e783e3c8921e064eb8c5fbc36d2dabdb40129eb, commit message 'upd'; clean clone (git status --porcelain empty).
- Bundle: session78.bundle sha256 57bd54f12068d3ac1571628cbd42ea5cdb32842de0ee38de030de53e9e13a851; `git bundle verify` OK (prerequisites 55cbaaf85eac898826df017572fca6004465364f, f2a210e40430346c3749c919a0139b34cc1bea98 present in the live clone).
- Bundle heads:
  - 92b6ccbbb1defb68910c3fb06e77928a5723389d refs/heads/session78
  - cd82deed32df3bdc7bd0b67a914ef0b5cf2a9637 refs/heads/session77
  - 202e9853c31afdc3f666e0b40405cc11d32a953b refs/heads/session76-results
  - 4a80296a6ba03df43b61cd1affe89e83b470f0d2 refs/heads/session75-results
  - 92de968e7ebed567faceb376cf3bd2a17889cc0e refs/heads/session74-results
- Full hashes: S78-VERIFY 92b6ccbbb1defb68910c3fb06e77928a5723389d; S78-RESULTS e3b9c4eb9c92dbe84c8f86ddf80d3c53cd6b287a; S78-PREREG 6ee648fcd96c265fbd4b6b832f97085b2fb7fd9a (parents f4cdfe2273911aa6317d2e5d37b75730274c70df cd82deed32df3bdc7bd0b67a914ef0b5cf2a9637).
- Order: 6ee648fc < e3b9c4eb < 92b6ccbb (merge-base --is-ancestor true). Reachable from 92b6ccbb: session77 cd82deed, session76-results 202e9853, session75-results 4a80296a, f4cdfe22. session74-results 92de968e is a bundle ref but NOT an ancestor of 92b6ccbb (S75 was built on the squashed upload 55cbaaf); it stays reachable through its ref.
- 92b6ccbb is NOT an ancestor of a9c0ceb (the published snapshot is a one-parent squash on f4cdfe22). Ancestry is therefore restored by the S79-PREREG merge commit: first parent a9c0ceb (live HEAD), second parent 92b6ccbb (bundle tip), tree = bundle-tip tree + pre-registration files.
- Bundle tip tree 196e3878fca3700e46d09405e99ace64ff5838e1 vs published tree 2e783e3c8921e064eb8c5fbc36d2dabdb40129eb: 53 paths differ; content differences: 0. The handoff's reported count (41 modes) is NOT the actual count: the actual tree comparison gives 51 executable-mode drops, 1 deleted .gitattributes, 1 added pax_global_header.
- Symlinks / submodules: none in either tree (git ls-tree modes are only 100644 and 100755).

| change (bundle -> published) | path | resolution in S79-PREREG |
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
| M :100755 100644 | `tools/session78/check_independent78.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/preregister.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/records78.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/records78_ab.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/records78_dh.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/records78_head.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/register_ops78.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/upload_manifest.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/verify_session78.py` | mode 100755 restored |
| M :100755 100644 | `tools/session78/write_session78.py` | mode 100755 restored |
