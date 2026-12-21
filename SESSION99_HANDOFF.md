Session 99 handoff: next task T8061, next AD AD-212; STRICT 0/10, SPLIT_ALL 1/10; AD-97 NOT YET; CI_NOT_RUN; branch session99 (not pushed).

- chain: MERGE fde22ca4 -> PREREG ac472477 -> FLOW 80e597d8 -> FLOW-FIX 63e3d4a3 -> RESULTS / VERIFY / FINAL (RELEASE_S99.json).
- live head at start: bc3a78ded10a834bfa192e0b0dd038c289ed01b1 (refresh before S100; do not assume).
- verification: Maven focused 25 tests / 0 failing; s98 10 tests / 0 failing; s97 10 tests / 0 failing; s96 9 tests / 0 failing; s95 9 tests / 0 failing; s94 9 tests / 0 failing; s88_93 42 tests / 0 failing; s80_86 57 tests / 0 failing; s70_79 69 tests / 0 failing; all1880 1 tests / 1 failing; checker 117/117; verifier 218/218 checks, mutants 76/76 killed.
- open: native reset map, directional saturation data, nonlinear local update law, non-root Q data, A3 selection, chirality assignment (AD-212..AD-217 with defaults).
- reproduce: `bash tools/session99/reproduce99.sh` (add `--export` to regenerate evidence99.json through DAOModuleFlow).
