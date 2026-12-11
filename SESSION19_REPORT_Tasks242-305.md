# Session 19 report — CCDR → Standard Model algebraic derivation campaign, Tasks 242–305

**Input:** `ccdr-derivation-audit` @ `b57e61f86faaa5bd1d844f915c2f9c46e594f4ff` (tree `0f50791b…`, parent `420f1939`, committed 2026-12-08 21:33 +0200
by the placeholder identity `Your Name <you@example.com>`, unsigned, message "upd"). **Output:** the same committed HEAD plus an **uncommitted**
Session 19 delta (`session19.patch`). No commit was made because no valid identity is configured; no history rewrite, no push.
Verification below is **local** (Temurin 17.0.21.1, Maven 3.9.11, offline). **No remote CI exists** for this branch.

## 1. Session 18 reconciliation (T242)
`session18.patch` applied to `420f1939` reproduces tree `0f50791…` byte-for-byte: Session 18 is committed verbatim in `b57e61f`; nothing is
pending; the patch was not re-applied. Report, checkpoint and source audit of Session 18 now carry correction notes. Baseline on unmodified
`b57e61f`: Maven **1 624 tests / 207 suites / 0 failures, errors, skips** (2 444 s) — reproduces the Session 18 figure.
Mathematical errata fixed in source and docs: modular Pfaffian lift valid for **N ≤ 25** (not 40) with runtime guard; Wilson Var μ_f = **9/20**;
Theorem 216.1(iv) **false** (p = (3,0,1,2)) — replaced by the perfect-2-matching theorem T216.1′; overlap charge certification moved to exact code.

## 2. Main results (P1 CDT–DA/O first)
* **Exact overlap charge (T243/T246/T252):** no floating point anywhere: exact principal-argument carries on ℚ(i) certify the integer charge of the
  rational field actually used; Ind = −Q holds as an equality of two certified integers on 14 configurations (U(1) q = 1,2,3; U(2); U(3)),
  with gauge covariance, C, reflection, doubler windows and all four spin sectors. Exact counterexamples outside admissibility (T253).
* **Certified sign(H) and GW (T245/T254):** a-posteriori enclosure theorem; ε ≈ 2.6·10⁻⁸ at L = 3; exact GW identity for the candidate; index
  from the trace; locality bound proved but non-informative at these sizes; sign H not ultralocal (exact lower bound).
* **Exact 4D index (T250/T251):** 3×3×2×2 tori: Ind = −Q₁₂Q₃₄ exactly, C-even, gauge invariant; 2⁴ is an exact finite-size exception.
* **Cubical ≠ simplicial (T247):** cohomology agrees, but no isometric Kähler–Dirac intertwiner exists (exact eigen-multiplicity defects); the
  overlap stays labelled "framed torus".
* **DA/O chiral module (T249, T261–T270), conditional on the chosen V = 𝕆²_L ⊕ 𝕆²_R:** Cl(8) grading forces 𝕆²; commutant u(2)⊕u(2); anomaly
  cubic = 18 y_Q(y_e − y_d + 4y_Q)(y_e + y_d + 2y_Q); Y_SM selected by y_ν = 0 within span(Y_SM, B−L); Z₆ on the full module; Higgs =
  colour-commuting L→R intertwiners (1,2)_{±1/2}; Yukawa 2+2; stabiliser Q = T₃ + Y with charges {−1, −1/3, 0, 2/3}; generations free.
* **Other paths:** CST fibre classification (real/quaternionic fibres have no parity walls, T275/T277); Two-Tier boundary coefficient is a free
  1-dim parameter (T280); foundation swaps with explicit maps or no-go statements (T284–T289); layer swaps mostly open (T290–T305).

## 3. Task table
See `docs/audit/TASK242_PLUS_MATHEMATICAL_RESULTS.md` §A (64 rows: status, grade, result, limitation).

## 4. Software
Production files changed: `FiniteAlgebraFieldAction.java` (+≈570 lines), `FiniteCausalSet.java` (+≈110), `CCDRFinitePathAlgebra.java` (+6 ops),
`DAOModuleFlow.java` (+6 facades), `TwoTierFlow.java` (+5 shared facades; the octonion op is DA/O-only and its absence from Two-Tier is tested).
New ops: `cdt-overlap-exact-charge-certificate`, `cdt-overlap-sign-enclosure-certificate`, `cdt-overlap-4d-exact-index-certificate`,
`cubical-simplicial-kahler-dirac-certificate`, `octonion-chiral-module-certificate` (DA/O only), `cst-gauged-pauli-jordan-support-theorem`.
Tests: `Task242To305CampaignExactTest` (12 JUnit, through both flows where exposed). Independent controls: `tools/test_task242_plus_independent.py`
(14: interval-arithmetic Arg, realified Fraction LDL, Kronecker-built 4D gammas, Tutte brute force + Leibniz, vertex-triple simplicial complex +
Fourier spectrum, own-Fano tensor-identity commutants, Dynkin-index anomaly checks, constituent counting; floats only where labelled P1).

## 5. Verification (local, final tree)
* Maven `clean verify`: exit 0 — **1 636 tests / 208 suites, 0 failures/errors/skips**, 1 405 s (new suite 12 tests, 138 s).
* Python: exit 0 — **289 tests** OK (634 s; 14 new).
* `python3 tools/sync_native_catalog.py --check`: OK — 2 188 operations / 83 builders.
* `python3 tools/coverage.py --check`: OK — 2 678 concepts / 112 domains / 9 extensions.
* Tree identity: source/test/tools hash `bbfbad34…a9f` identical at test time and at packaging; the full work tree differs only by documentation written after the run.
* Unverified: closed-form sign H; larger 4D tori; sharp admissibility constant; every P0 item in the table.

## 6. Standard Model assessment
**No N1–N6 gate is satisfied on any of the six paths.** P1 carries the most structure (partial N2/N4/N5/N6, conditional on the chosen module and
chirality assignment). This is not a derivation of the Standard Model.

## 7. Next
`docs/audit/NEXT_SESSION_CHECKPOINT_TASK306_PLUS.md`. First incomplete derivation: native simplicial Wilson–Dirac operator with frame data on a
CDT triangulation (T247/T248 → T255), then T278 (CFS n = 2) and T272/T276 (Two-Tier carriers).


---
## Provenance correction (appended in Session 20, 2026-12-08)
The statement above that Session 19 is "uncommitted" is **out of date**. The live branch `ccdr-derivation-audit` contains commit
`a0f6a28bf5aa5066f4da9cbc4d3d8f8fa0219343` (parent b57e61f, tree f00a08a6eb31dfe742d48fefe33e2ebb6a76a43b, author/committer the placeholder
identity `Your Name <you@example.com>`, 2026-12-08 23:02:21 +0200, message "upd"). It equals b57e61f + `session19.patch` byte-exactly and all
Session 19 file hashes match. **Do not re-apply `session19.patch`.** Session 19's scientific content is unchanged by this note.
See `docs/audit/TASK306_PLUS_SOURCE_AUDIT.md`.
