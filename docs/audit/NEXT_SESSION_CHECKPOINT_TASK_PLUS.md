# Next-session checkpoint (Tasks 719+)

**Baseline.** `98a2e3f2fb567422d829b10702c3325ddd0cd193` (tree
`e044961376ca3a5975a8340ceff048fb2e5b46d5`).  Session 22 delta is uncommitted; see
`TASK714_PLUS_CHANGED_FILES.txt` and the patch hash manifest.

**Status.** No Standard Model derivation; no N1-N6 gate passes (36/36).  P1 remains
the lead path, entirely conditional on H1-H8.

## Priority queue

1. **T716 sharp constant.**  Prove or refute `P >= -eps_p` for unitary U(1) and SU(2)
   links.  The exact identity and the uniform-flux asymptotic family are in place.
   A proof would give `H^2 >= 1-eps` (2D) and `1-6 eps` (4D); a single
   counterexample would demote the conjecture and restore the T491 constants.
2. **T714 split uniqueness.**  Determine whether every order-zero bimodule on the
   six-sector module is equivalent to the exhibited `rho/sigma` split.  The current
   certificate proves only that the diagonal fails and that one split commutes.
3. **T718/H1.**  Look for a larger structure (split bimodule, two-tier crossed
   product) in which a Clifford-equivariant H1 channel exists.  The octonion
   `Cl(0,7)` sector alone is a no-go.
4. **T717 `H_triality`.**  Try to derive the slot-permutation action from an
   independent native structure.  If it cannot be derived, keep `N_g = 3` as a
   hypothesis and do not report it as a result.
5. **T715/H7.**  Find a native argument that excludes `Pi_0` (left-blind plane)
   without assuming H7.  The anomaly and Z6 parts are settled.
6. **T491 extension.**  Simplicial and uniform-in-refinement versions of the pairwise
   identity and bound; currently only hypercubic 2D/4D.
7. **P4 audit.**  Re-examine the T590-T592 "full Der = 26" claim beyond the
   block-diagonal C/H-trivial ansatz; record whether the restriction is complete.
8. **CST/CFS.**  Overlap-type index (T553), weaker CFS->CST reconstruction, and the
   orientation no-go (T571) remain open; no Session 22 result transfers.
9. **Layer swaps.**  No new maps.  Keep foundation and construction swaps separate;
   do not call a forgetful map an equivalence.

## Do not repeat

- Do not re-apply `session19.patch`, `session20.patch` or `session21.patch`.
- Do not re-run the old T716 ratio scans that ignored the corner plaquette; they are
  invalid.
- Do not report `c = 1`, `N_g = 3`, H1, or split uniqueness as derived.
- Do not use the oscillating-crystallisation branch swap.  `nu = 0.00508 +- 0.0012`
  is unchanged.
- Do not transfer DA/O-only results to the Two-Tier construction.

## Verification commands

```
mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify
OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'
python3 tools/sync_native_catalog.py --check
python3 tools/coverage.py --check
git diff --check
```

## Deliverables of Session 22

- `SESSION22_REPORT_Tasks714_PLUS.md`
- `docs/audit/TASK714_PLUS_MATHEMATICAL_RESULTS.md`
- `docs/audit/TASK714_PLUS_PROOF_DEPENDENCIES.json`
- `docs/audit/TASK714_PLUS_SIX_PATH_MATRIX.json`
- `docs/audit/TASK714_PLUS_SIX_BY_LAYER_MATRIX.json`
- `docs/audit/TASK714_PLUS_SUBSTITUTION_GRAPH.json`
- `docs/audit/TASK714_PLUS_VERIFICATION_SUMMARY.json`
- `docs/audit/TASK714_PLUS_SOURCE_AUDIT.md`
- `docs/audit/TASK714_PLUS_CHANGED_FILES.txt`
- this checkpoint
