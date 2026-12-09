# Session 21 report: Tasks 440–713

**Context.**
- Branch: `ccdr-derivation-audit`.
- Input: HEAD `f89f61732ed0c3cccf18b5ea957eb08ea9f6c437`, which is Session 20 committed verbatim.
- Delivery: an uncommitted `session21.patch` against f89f617. Nothing was committed with the placeholder identity, nothing was pushed, and the session19/session20 patches were not re-applied.

## 1. Headline

**No Standard Model is derived on any path, and no N1–N6 gate passes (36/36).** P1 (CDT–DA/O) received about 55% of the tasks and made the largest conditional progress of the campaign so far.

- **Complex structure (T441′–T443).** The Aut(𝕆) obstruction of S20 (T346/T348) splits into three parts:
  - the orbit type {±L_u, ±R_u} is *selected* by least G₂-breaking, with a complete proof;
  - the point inside the orbit is gauge;
  - the L/R orientation is a convention: a no-go for every g₂-built functional, because conjugation commutes with g₂ and sends L_u to −R_u.
- **Chiral protection (T460).** "No gauge-invariant bare mass" forces the SM doublet pattern up to per-block conventions. This replaces the S20 "one chirality" input.
- **Hypercharge (T507/T509/T660).** The anomaly variety of the commutant is three planes, with cubic 18Q(b² − a²). Assume anomaly freedom, a Majorana channel, and that the charge is not left-blind. Then Y = Y_SM up to sign, normalisation and the R-label swap. KO dimension 6 is forced for odd N_g.
- **Order zero and first order (T476/T478/T665).** The diagonal module trivialises order zero, which explains T365. On the split bimodule, first order gives the SM Yukawa block shape, and its gauge u(1) plane equals the anomaly plane Π_SM.
- **Generations (T525).** No selection: every constraint is N_g-homogeneous.
- **CDT layer (T491).** An exact identity H² = 1 + Σ P_{μν} holds in any d.
  - 2D bound: 1 − 5ε, which improves S20's 1 − 7ε.
  - 4D bound: 1 − 30ε, which reproduces Hernández–Jansen–Lüscher.
  - The optimal constant is open; Neuberger's is sharper.
- **Conditional synthesis T680.** Under the labelled hypotheses H1–H8, the one-generation SM gauge representation and its Yukawa block shape follow. N_g, the coefficients, the Higgs potential, Z₆ and the continuum limit do not.

## 2. Other paths and swaps

- **P2/P5 (CST).** A site-local chirality grading exists iff the height is ≤ 2 (T551). Non-flat U(2) fibres lift the obstruction; flat fibres do not (T552). Finite indices are mere counts (T553).
- **P3/P6 (CFS).** The CFS action is invariant under complex conjugation, and that conjugation is not inner, so the action cannot select an orientation (T571).
- **P4 (Two-Tier).** The full derivation algebra of the actual crossed product is 26 = A_O(12) + B_H(12) + Z(2), with Killing (6, 6) on each ideal and no odd derivations. Hence there is no su(3) (T590–T592).
- **Swaps.**
  - SJ: Im W = Δ/2, so the order is recoverable when labels are kept. This **corrects S20 T402**.
  - CDT→CFS: the sea projector reconstructs the overlap operator and its index (T615).
  - Layer swaps: no new maps.
  - Optional branches: no interfaces. ν = 0.00508 ± 0.0012 is unchanged.

## 3. What changed (code)

- **Six native operations.** They live in `CCDRFinitePathAlgebra`, with owner methods in `FiniteAlgebraFieldAction`.
  - DA/O only: A and B.
  - Two-Tier only: D.
  - Shared: C, E, F.
- **Facades.** Added to `DAOModuleFlow` and `TwoTierFlow`.
- **Catalog.** Six catalog lines added. The native catalog now has 2201 operations / 83 builders, and coverage is 2691 / 112 / 9.
- **Tests.**
  - JUnit: `Task440To713CampaignExactTest` (6 tests, all via the typed flows, with `notExposed` separation checks).
  - Python: `tools/test_task440_plus_independent.py` (11 independent controls).

## 4. Verification (local; no remote CI)

See `docs/audit/TASK440_PLUS_VERIFICATION_SUMMARY.json`.

| check | result |
|---|---|
| Baseline f89f617, `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` | 1645 tests / 209 suites, 0 failures, BUILD SUCCESS (34:07) |
| Session 21 tree, same command | **1651 tests / 210 suites, 0 failures / 0 errors / 0 skipped, BUILD SUCCESS** (22:01) |
| `OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'` | **312 OK** (301 + 11 new) |
| `python3 tools/sync_native_catalog.py --check` | pass (2201 / 83) |
| `python3 tools/coverage.py --check` | pass (2691 / 112 / 9) |
| `git diff --check` | clean |

## 5. Effort accounting (task allocation, not measured time)

| block | tasks | share |
|---|---|---|
| P1 | 440–549 and 654–693 (150) | ≈ 55% |
| P2/P5 CST | 550–569 (20) | 7% |
| P3/P6 CFS | 570–589 (20) | 7% |
| P4 Two-Tier | 590–609 (20) | 7% |
| Foundation swaps | 610–629 (20) | 7% |
| Layer swaps and optional branches | 630–653 (24) | 9% |
| Verification and documents | 694–713 (20) | 7% |

## 6. Not done (open)

- Simplicial or uniform-in-refinement extension of T491 (N1).
- Native replacements for H1–H8.
- N_g.
- An overlap-type CST index.
- The weaker CFS→CST reconstruction.
- Non-derivation su(3) actions on the Two-Tier algebra.
- All layer swaps.

See `docs/audit/NEXT_SESSION_CHECKPOINT_TASK714_PLUS.md`.
