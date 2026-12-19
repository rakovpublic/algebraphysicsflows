# WEB_UPLOAD_FIXUP — manual steps after a GitHub web-UI upload (T6884, Rule 97)

The preferred route is `git fetch session93.bundle session93 && git push origin session93:ccdr-derivation-audit`, which preserves modes and dotfiles.
If the release is uploaded through the GitHub web UI instead (as Session 92 was, K1):

1. Upload the contents of `PUBLIC_DELTA_S93.zip` on top of the current public head (or the full archive parts).
2. Delete `pax_global_header` in the web UI if it appears at the repository root.
3. Create / edit `.gitattributes` and `.gitignore` in the web editor with the contents shipped in `PUBLIC_DELTA_S93.zip` (dotfiles are often skipped by drag-and-drop).
4. Delete every path listed in `DELETE_LIST.txt`.
5. Executable modes cannot be set in the web UI. Every tool is invoked through an explicit interpreter (`python3 …`, `bash …`), so modes are not load-bearing;
   `MODES.txt` lists the paths that are 100755 in FINAL.
6. Check: `python3 tools/session93/check_public_tree.py --profile WEB_UPLOAD <new public head> S93-FINAL` — CONTENT must PASS; MODE-only (and fixed DOTFILE) differences are expected.
