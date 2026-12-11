# Next-session checkpoint — Task 440+

## Start procedure
1. Fetch `ccdr-derivation-audit`, record HEAD/tree/parent/author.
   - If HEAD = `a0f6a28bf5aa5066f4da9cbc4d3d8f8fa0219343` and the Session 20 files are absent
     (e.g. `docs/audit/TASK306_PLUS_MATHEMATICAL_RESULTS.md`), run `git apply --index session20.patch` and compare the sha256 values in
     `TASK306_PLUS_VERIFICATION_SUMMARY.json`.
   - If HEAD is a later commit containing Session 20, verify the hashes and **do not** re-apply.
   - Session 19 is already in a0f6a28: never apply `session19.patch` again.
2. Toolchain: Temurin 17 + Maven 3.9.11 offline (source/target 8). If they are not on PATH, look for a provisioned toolchain before
   declaring Java unavailable. Baseline cost: Maven `clean verify` ≈ 25–40 min, Python ≈ 11 min.
3. Expected final state of Session 20: 1645 JUnit tests / 209 suites, 301 Python tests, catalog 2195/83, coverage 2685/112/9.

## State of the six paths (no SM derived; no gate passes)
* **P1:** native simplicial overlap (finite, P5) and the T335 gap bound (2D square torus).
  - J and orientation are unselectable from Aut(𝕆) data (T348/T346).
  - The weak chiral pattern is conditional (T353).
  - Hypercharge is a free 2-plane (T359).
  - KO-dimension is free (T364).
  - Order zero fails with the associative envelope (T365).
* **P2:** SU(3) walls lift U(1) walls (T369); no CST spinors.
* **P3/P6:** n = 2 split identity Q_B = (4/3)(Q_S + Q_C) (T374); no minimiser theory.
* **P4:** Der (𝕆 factor) of the crossed product is so(4) (T382). **P5:** fibre statement only.
* **Foundation swap:** CFS→CST no-go (T403).

## Priority queue (Task 440+)
1. **P1 critical:** the only way past T348/T346 is a **new CCDR input** that breaks Aut(𝕆) (e.g. a distinguished unit from the
   foundation, or a dynamical selection functional). Formulate candidates and prove or refute that each is native. Do not re-run the
   symmetry census; it is complete.
2. **P1:**
   - Extend T335 to the simplicial operator (a curvature/holonomy-defect bound on the triangle graph).
   - Then a uniform-in-refinement statement.
   - 4D: the abelian product family exists; next is a nonabelian SU(2) instanton-like rational family with exact inertia (cost:
     ≥ 288-dimensional matrices; budget ≈ 1 h per field).
3. **P1:** implement the T331 CRT criterion as a native certificate (minimal polynomial factor test over ℚ) to decide rational
   closed-form sign(H).
4. **P1:** first order. Choose a proper associative subalgebra explicitly (label it as an input) and classify the D satisfying
   first order on V ⊕ V̄ with the T364 J's.
5. **P2:** a CST spinor/Dirac candidate (371/372); prove or refute the converse of T369.
6. **P3:** KKT and global minimisers for n = 2 split measures; the non-split n = 2 support.
7. **P4:** non-derivation actions on the crossed product (a classification of su(3) actions compatible with α̂). Keep them
   separate from DA/O.
8. **Layer swaps 406–421:** all are open or partial; pick GFT↔EPRL or TN→HaPPY growing slices.

## Rules to keep
* Native framework only (Algebra → registered op → DAO/TwoTier facade).
* DA/O and Two-Tier stay separate.
* CFS ≠ CFT.
* No oscillating-crystallisation swap.
* ν = 0.00508 ± 0.0012 unchanged.
* SM data only as reference.
* Grades P0–P5.
* Label chosen inputs.
* No commit with the placeholder identity, and no push.

---
**Correction (Session 21, T440).** The Session 20 delta is **committed**, as `f89f61732ed0c3cccf18b5ea957eb08ea9f6c437` (tree `a25c1b54`, parent a0f6a28, placeholder author, message "upd"). That commit equals a0f6a28 + session20.patch byte-for-byte. Statements above that call Session 20 "uncommitted against a0f6a28" are historical. S20 T402 ("order not recoverable from the SJ positive part") is corrected by S21 T612 (Im W = Δ/2). See `docs/audit/TASK440_PLUS_SOURCE_AUDIT.md`.
