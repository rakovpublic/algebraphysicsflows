# Session 20 — source audit (Tasks 306–313) and provenance reconciliation

## 1. Provenance (Tasks 306–308)

| item | value |
|---|---|
| branch | `ccdr-derivation-audit` (fetched 2026-12-08 ~21:15 UTC) |
| HEAD | `a0f6a28bf5aa5066f4da9cbc4d3d8f8fa0219343` |
| tree | `f00a08a6eb31dfe742d48fefe33e2ebb6a76a43b` |
| parent | `b57e61f86faaa5bd1d844f915c2f9c46e594f4ff` |
| author / committer | `Your Name <you@example.com>` (placeholder identity, unsigned), 2026-12-08 23:02:21 +0200, message "upd" |
| reconstruction | `git apply session19.patch` on b57e61f (patch sha256 a9d4c815…) reproduces tree f00a08a6 **byte-exactly** |
| file hashes | all 11 Session 19 changed-file sha256 values in `TASK242_PLUS_VERIFICATION_SUMMARY.json` match HEAD; aggregate source hash `bbfbad34…118a9f` reproduced |

**Conclusion.** Session 19 is fully committed in a0f6a28 (by someone using the placeholder identity; not by this agent). `session19.patch`
must **not** be re-applied. The S19 report, the S19 checkpoint, the S19 source audit and `AUTONOMOUS_RESEARCH_STATUS.json` said
"uncommitted"; correction blocks were appended (history preserved, scientific content untouched). Session 20 makes no commit (no valid
identity is configured; the placeholder identity is refused), no push, no history rewrite. No remote CI run was observed; all results are local.

**Baseline (Task 307, clean clone of a0f6a28, local):** `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` → 1636 tests,
208 suites, 0 failures/errors/skips, BUILD SUCCESS, exit 0, 2272 s. Python, catalog and coverage baseline: see
`TASK306_PLUS_VERIFICATION_SUMMARY.json`.

## 2. Exact charge and overlap (prompt §3.1)

| method | verdict |
|---|---|
| `compareArg`, `argCarry`, `exactWinding` | correct exact principal-argument arithmetic (no floating point); `exactWinding` rejects non-closed products |
| `rationalUnitApprox` | produces an exactly unimodular rational point; it approximates the requested angle with denominator 64 — the field actually certified is the rational one |
| `cdtOverlapExactChargeCertificate` | certifies the charge **of the realised rational field**; it does not certify that the requested flux was realised admissibly. New exact example (T336): L = 8, Q = 1 realised field has ε ≈ 0.379 although the ideal field has ε ≈ 0.098 |
| `exactHermitianInertia`, `exactGap` | exact Sylvester inertia; `exactGap(h, δ)` ⇔ no eigenvalue in (−δ, δ); correct |
| admissibility | S19 had only counterexamples; Session 20 adds a sufficient condition (T335, 2D square torus, ε < 1/7) with exact identity checks |
| 4D (`cdtOverlap4dExactIndexCertificate`) | restricted abelian product fields; no nonabelian 4D family, no general CDT statement (unchanged; Tasks 337–339 open) |

## 3. Sign function and Ginsparg–Wilson (prompt §3.2)
`cdtOverlapSignEnclosureCertificate`: float Newton candidate → dyadic Hermitian X → exact a-posteriori theorem T245.1
‖X − sign H‖₂ ≤ ‖R‖_F + η² + η (R = X² − 1, η = ‖[X,H]‖_F/(2δ)). Re-checked: the Sylvester bound for the off-diagonal block, positivity of
X₊₊ from (XH + HX)/2 > 0, and |x − 1| ≤ |x² − 1| are correct. What is established:

| statement | status |
|---|---|
| existence of sign(H) | exact (certified gap δ) |
| X ≈ sign(H) | exact upper bound on ‖X − sign H‖₂ |
| X² = 1 | **false** in general; only ‖X² − 1‖ bounded |
| GW for the true sign | exact identity (sign H² = 1) — not a computation on X |
| GW for X | exact *residual* identity γ₅D_X + D_Xγ₅ − D_Xγ₅D_X = −γ₅(X² − 1) |
| index | exact (|tr X − sig H| ≤ nε < 1, and sig H by exact inertia) |
| locality | finite certified bounds; no uniform-in-refinement statement |

The Javadoc already uses this language; the true sign matrix is **not** materialised. T331 (Session 20) adds the exact criterion for when a
rational closed form exists (CRT on the minimal polynomial); generically it does not.

## 4. DA/O module (`octonionChiralModuleCertificate`, prompt §3.3)

| line item | finding |
|---|---|
| g₂, su(3) = Stab(e₇) | computed natively (exact) |
| J = L_{e7} | **chosen**; Session 20 proves no native selector exists (T348: Aut-orbit of e₇ is all 14 ±e_i) |
| 𝕆²_L ⊕ 𝕆²_R | chosen module; Cl(8) doubling forced, but the L/R orientation is a choice (T346: ε_L = −ε_R) |
| row 1 entries 8, 8/7, 1 (singlet-doublet data) and 4 (Weyl doublets) | **hard-coded literals** in the returned matrix, not computed by the method. Session 20's `octonion-selection-chirality-certificate` computes the doublet number (4) from the Casimir trace |
| `yukawaMoments` coefficient list {1, 2, 3, 1/2, −2/3} | **chosen illustrative parameters**; not predictions, not derived |
| hypercharge | Y_SM supplied as a candidate and selected by imposed y_ν = 0 / component factor; Session 20: the native anomaly-free family is span(Y_SM, B−L) with y_ν free (T359) |
| Z₆ | holds for Y_SM; not for the whole anomaly-free family (T360 table) |
| first order | not established; associative envelope makes order-zero impossible (T365) |

Correction policy: the S19 method is left unchanged (its outputs are pinned by S19 tests); this audit and the Session 20 results document
label the literals and coefficients. No public API was changed.

## 5. Session 20 code (self-audit)
* All new operations compute on actual repository carriers: `FiniteCausalTriangulation` strips, `RationalOctonion`, `RationalDixonZ2`,
  native `FiniteCausalFermionSystem.of/causalType`, `FiniteCausalSet.gaussianDeterminant/perfectMatchings`.
* No new registry, engine, dispatcher or arithmetic library; helpers are private methods next to their callers.
* DA/O-only (`octonion-selection-chirality-certificate`) is absent from `TwoTierFlow`; Two-Tier-only (`two-tier-crossed-derivation-certificate`)
  is absent from `DAOModuleFlow`; both checked by reflection in JUnit.
* Inputs that are choices are labelled in Javadoc: Wick shapes α, mass m, Wilson r, area-weighted inner product, J, orientation, the 𝕆-factor
  ansatz for derivations, the split subclass for n = 2 CFS.
* Floating point: none in the new operations.

---
**Correction (Session 21, T440).** The Session 20 delta is **committed**, as `f89f61732ed0c3cccf18b5ea957eb08ea9f6c437` (tree `a25c1b54`, parent a0f6a28, placeholder author, message "upd"). That commit equals a0f6a28 + session20.patch byte-for-byte. Statements above that call Session 20 "uncommitted against a0f6a28" are historical. S20 T402 ("order not recoverable from the SJ positive part") is corrected by S21 T612 (Im W = Δ/2). See `docs/audit/TASK440_PLUS_SOURCE_AUDIT.md`.
