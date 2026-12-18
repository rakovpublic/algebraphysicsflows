HISTORY: session88.bundle carries refs session80, session81, session82, session83, session84, session85, session86 and session88 (Session87 history was not supplied and is NOT included, so 'refs session80..88' cannot be claimed); bundle verification, fresh-clone and ZIP/tree equality are run after S88-FINAL by verify_session88.py --bundle and recorded in verify_session88_bundle.json and SHA256SUMS beside the archive. The author should fast-forward ccdr-derivation-audit to the session88 ref. Do not upload a squashed snapshot; if uploading a ZIP, use algebraphysicsflows_session88_source.zip (git archive of S88-FINAL).

# Session 88 handoff

- Terminal: **SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]** (STRICT, binding); SPLIT_ALL alternative SM_STRUCT_CONDITIONAL[P*; L1..L4] pending AD-85.
- Failing layer L3, atom SEL_B (LORENTZ clause (bosonic Lorentz-scalar): B88 / M88 carry no Lorentz structure; AD-66 split…).
- Commit chain: S88-PREREG → S88-FLOW → S88-RESULTS → S88-VERIFY → S88-FINAL (tags).
- Session87: not supplied; nothing fabricated.
- focused: mvn -o test -Dtest=Session88CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest -DargLine=-Xmx5g: Tests run: 8, Failures: 0, Errors: 0, Skipped: 0 (exit 0, 177 s)
- regression: mvn -o test -Dtest=Session7*CriticalDerivationTest,Session8*CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest -DargLine=-Xmx5g: Tests run: 134, Failures: 0, Errors: 0, Skipped: 0 (18 critical-derivation classes S70-S86, S88 + manifest; exit 0, 693 s)
- independent: check_independent88 24/24 PASS
- verify: verify_session88 (tree mode, at S88-VERIFY): 29/29 PASS, mutations 22/22; bundle mode run after S88-FINAL (verify_session88_bundle.json beside the archive)
- zip: algebraphysicsflows_session88_source.zip is built after tagging by git archive S88-FINAL; tree/zip blob equality checked by verify_session88.py --bundle (result in verify_session88_bundle.json beside the archive, not inside this tree)
- bundle: session88.bundle (refs session80..86 + session88, tags S84-S88) is built after tagging; checked by verify_session88.py --bundle (bundle verify + fresh clone at S88-FINAL); Session87 history not supplied
- sha: SHA256SUMS written beside the deliverables after tagging (sha256sum -c recorded outside this tree)
- Next task pointer: **T6191**.
