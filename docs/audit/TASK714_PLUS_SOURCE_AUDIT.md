# Session 22: source audit for Tasks 714+

> **Authoritative correction from Session 23.** The input below was `98a2e3f`, but the actual Session 23 starting commit is `f15b95c`, parent `98a2e3f`, containing all 36 files of the Session 22 delta. Both author and committer are `Your Name <you@example.com>`. No `session22.patch` is present; the only patch-like tracked file found is the older `docs/audit/evidence/mandate/implementation.patch`, not a Session 22 delivery. The historical T714 verification summary/changed-files manifest do not exist in this tree. No historical test artefacts are invented. See the new T719 source audit and verification summary for observed local evidence. The block-diagonal caveat is not accurate for the actual all-128-weight native Two-Tier implementation; T725 rechecks completeness independently in exact rationals.

## 1. Provenance

**Input commit.** HEAD `98a2e3f2fb567422d829b10702c3325ddd0cd193`, tree
`e044961376ca3a5975a8340ceff048fb2e5b46d5`, parent `f89f617`.  The working tree was
clean at the start of the session; Session 21 is already committed and the
`session21.patch`, `session20.patch` and `session19.patch` files were **not**
re-applied.

**Toolchain.** Java 17.0.4.1, Maven 3.9.11 (offline), Python 3.13.12, numpy 2.4.3,
sympy available for the independent controls.

**Historical delivery claim, corrected.** Session 22 is committed in the current branch as `f15b95c` under placeholder metadata. The previous uncommitted/no-placeholder statement was false for the observed branch. Session 23 neither creates another such commit nor rewrites/pushes history.

## 2. Code changes

| File | Change |
|---|---|
| `groupimp/src/main/java/mathematics/topology/FiniteAlgebraFieldAction.java` | T714-T718 certificates, +302 lines (net of the Javadoc corrections) |
| `groupimp/src/main/java/algebra/concrete/CCDRFinitePathAlgebra.java` | five `unary` registrations, +21 lines |
| `groupimp/src/main/java/algebraflow/imp/DAOModuleFlow.java` | T714-T718 facades, +20 lines |
| `groupimp/src/main/java/algebraflow/imp/TwoTierFlow.java` | T716 shared facade only, +8 lines |
| `groupimp/src/test/java/mathematics/numbers/Task714PlusSession22Test.java` | new JUnit class, 5 exact tests |
| `tools/test_task714_plus_independent.py` | new independent controls, 6 tests |
| `tools/session22/` | exploratory exact/numerical scripts kept as evidence |

No new engine, operation family, algebra builder or domain descriptor was created.
Every certificate goes through the existing `unary` registration mechanism and the
typed `DAOModuleFlow` / `TwoTierFlow` facades.

## 3. Inputs and hardcoding audit

* **T714.** The 16-dimensional module, its sector ordering and the SM gauge action
  are explicit inputs.  The certificate computes the commutant, the invariant-form
  space, the diagonal failure and the split commutator from those inputs.  The
  statement "the diagonal is excluded" is unconditional; "every order-zero solution
  is split" is not claimed.  The Y_SM vector is used as the module's hypercharge, not
  as a conclusion.
* **T715.** The anomaly polynomial is evaluated on the integer box
  `Q, a, b in [-2,2]` and compared with the symbolic polynomial `18 Q (b^2-a^2)`.
  The charge vector `Y_SM` is used only for membership and for the Z6 census; the
  three anomaly planes are computed from the equations.  No `Z6` value is assumed:
  `globalQuotientOrder` enumerates the kernel.  The neutral-ray flags at the SM point
  are tests of the derived `a = 3Q` solution, not independent inputs.
* **T716.** Inputs are `L`, `Q`, `den`, `seed`.  The uniform-flux family and the
  random family are generated internally.  The plaquette defect is computed from the
  link variables; no constant is assumed in the inertia test.  The constant 5 and
  the 4D coefficient 6 are printed as reference values, not used to define the
  PSD test.
* **T717.** The J3(O) basis, the symmetrized product and the cyclic shift are
  structural.  The reference charge vector `(1,2,3,5,7,11)` is arbitrary and is used
  only to test N_g-homogeneity.  The exhaustive permutation check is independent of
  the Albert algebra.  `H_triality` is named as an input.
* **T718.** The octonion table and the left multiplications are native.  su(3) is
  computed as `Stab_{g2}(e7)` from the exact derivation nullspace.  No representation
  content is inserted: singlet and complement dimensions come from the nullspace,
  and the `3 + 3bar` identification uses only the standard su(3) branching of a
  6-dimensional representation with commutant `C^2`.

## 4. Defects found and corrected during the session

1. **T716 link indexing.** The first version built `T0[t*2+a][s*2+a]` instead of
   `T0[s*2+a][t*2+a]`, so the exact identity flag was 0.  The T0/T1 construction now
   matches T491 line by line; the identity flag is 1 on `L = 3, 4` and on the random
   family.
2. **T716 defect definition.** Earlier ratio scans used the maximum **link**
   deviation, which ignores the corner plaquette.  The valid comparison uses the
   maximum **plaquette** defect `eps_p`.  With `eps_p` the uniform-flux ratio is
   0.920 (L=4), 0.966 (L=6), 0.982 (L=8); the old scans that ignored the corner were
   invalid and are not used as evidence.
3. **T718 commutant miscomparison.** The first version compared the full Clifford
   commutant (1) with the singlet contribution (`sing^2 = 4`) and reported a failure.
   The corrected check computes the su(3) commutant separately: 6 = 4 (singlets)
   + 2 (complement), as required for `1 + 1 + 3 + 3bar`.
4. **T717 triality convention.** The initial candidate `A[(i+2)%3][(j+2)%3]` was
   the inverse slot cycle and its fixed-space count was misread.  The correct
   automorphism is the simultaneous cyclic entry shift
   `A[(i+1)%3][(j+1)%3]`; it has fixed dimension 9 and 9 signed orbits of size 3.
   The earlier 27/18 probes are superseded and were removed.
5. **T715 documentation.** The Javadoc and the checkpoint summary had `u` and `d`
   interchanged in the neutral-singlet ray.  The correct values are `u = 4Q`,
   `d = -2Q`; the implementation already used the correct flags.
6. **T714 wording.** The Javadoc said the split bimodule H8 was "derived".  It now
   says the diagonal is excluded and one split is exhibited; uniqueness is OPEN.

## 5. Independence of the controls

`tools/test_task714_plus_independent.py` never calls Java.  It builds a
Cayley-Dickson octonion table from scratch (a different basis and sign convention),
uses `Fraction` exact arithmetic and sympy ranks, a 16-dimensional sector model for
the SM commutant and invariant form, and a numpy lattice for the overlap ratio.  It
does not reuse the native octonion table, the native nullspace solver or the native
`globalQuotientOrder`.

## 6. Verification

The former final-verification pointer is not supported by a file in the committed tree: `TASK714_PLUS_VERIFICATION_SUMMARY.json` is absent. Historical final commands/counts are therefore not certified by that missing artefact. Session 23 reruns are separately recorded.  During development the following
non-final runs were observed and are retained as development evidence, not as
success claims:

* `Task714TempPrintTest` (temporary, removed): T714-T718 print runs, used to debug
  the identity and the su(3) commutant.
* `OctonionTrialityProbeTest` (temporary, removed): candidate triality maps.
* `Task714PlusSession22Test` first run: one failure, `expected 9 but was 8`, caused
  by an off-by-one column assertion in the test, not by the certificate; corrected
  and re-run green.

## 7. Residual limitations

* T716 sharp constant `c = 1` is a CONJECTURE.  The certificate can only verify
  exact inertia and a certified ratio interval on the supplied sample.
* T714 does not prove uniqueness of the split bimodule.
* T717 does not prove that no conceivable `N_g`-distinguishing functional exists;
  the no-go is scoped to the functionals used in Sessions 19-21.
* T718 is a no-go for deriving H1 from the octonion Clifford sector on `O`; it does
  not rule out H1 from a larger structure.
* T590-T592's "full Der = 26" remains subject to the block-diagonal ansatz caveat
  recorded in the Session 21 source audit; Session 22 did not extend it.
