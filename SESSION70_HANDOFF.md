# Session 70 handoff

- **Input:** `ad2461c8` on `ccdr-derivation-audit`. **Output:** local commit on top of it (see `git log -1`). **Next task: T3131.**
- **Status:** SM NOT_DERIVED; 0/54 gates; author state X1a/X3 PROVISIONAL, X4 ADOPTED, others NONE (X10–X13 added as NONE); author_approved false.
- **Verification:** compile EXIT 0; focused Maven 33/33 (5:30); `verify_session70.py` 23/23; `verify_session68.py` 12/12; catalogue 4131/144; CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## What changed the picture
1. M-2 (finite) is no longer an obstruction: positivity (κ4) and convergence (x = e^(κ0/2−6κ4)) are independent couplings (F70-1 falsifies the S68 T2649 restatement).
2. EJP global form (Spin(10)×U(1))/Z4 is certified; X11 resolved natively; Peirce-0 = vector 10 carries SM Higgs quantum numbers.
3. P7–P9 transport works, but every F4-invariant selector is degenerate: X10 is the decisive input for all three EJP paths.

## Open, in order
1. T3001 — X5 route (b) on the product carrier (Block C was not executed; recorded deviation).
2. Exact u*(6), u*(7) (T2980 NUMERICAL); uniform-in-m M-2.
3. Native g''-compatible real structure on A0 or a no-go (T3048); doublet–triplet splitting (T3049).
4. Non-F4-invariant path-native selector or a no-go (X10.P7/P8/P9).
5. Blocks C/D remainder; T2966 λ₁ reconciliation; Freudenthal 56 (T3054).

## How to rerun
```
source env (JDK 17, Maven 3.9.11); mvn -o -q -DskipTests test-compile
mvn -o -B -f groupimp/pom.xml -Dtest='Session70CriticalDerivationTest,JordanPairGenericExactTest,AlbertJordanPairExactTest,BiCayleyJordanPairExactTest,ExceptionalJordanTripleFlowTest,Session69CausalPathsTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest' -Dsurefire.failIfNoSpecifiedTests=false test
python3 tools/session70/verify_session70.py        # 23 checks, ~4 min (--quick available)
python3 tools/session70/write_session70.py         # regenerates graph, records, audit docs, PATH_STATUS blocks
```
Never commit `pax_global_header` (do not use `git add -f`).
