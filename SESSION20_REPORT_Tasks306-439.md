# Session 20 report — Tasks 306–439

**Repository:** `rakovpublic/algebraphysicsflows`, branch `ccdr-derivation-audit`. **Input HEAD:** `a0f6a28bf5aa5066f4da9cbc4d3d8f8fa0219343`
(= b57e61f + session19.patch, byte-exact; placeholder identity, message "upd"). **Output:** an uncommitted Session 20 delta
(`session20.patch`). No commit (only the placeholder identity is configured), no push, no history rewrite. All test results are **local**;
no remote CI run exists.

## 1. Headline
* **The Standard Model is not derived on any path.** None of the 36 gate cells N1–N6 × P1–P6 passes.
* **Critical blocker (P1, now a theorem):** the native octonion data cannot select the complex structure J or the chirality orientation.
  The 1344 signed-permutation automorphisms act transitively on all 14 units ±e_i (T348), and the Cl(8) volume element has opposite
  signs for left and right multiplication (T346). Every downstream SM structure inherits these two choices.
* **New positive P1 results:**
  1. A native simplicial CDT spinor overlap: frames, genuine spin structures and a Gauss-form Wilson–Dirac operator, with
     Ind = −Q_exact on flat and curved carriers and along a vertex-insertion sequence (P5, finite).
  2. A proved admissibility bound for the 2D square torus: H² ≥ 1 − 7ε for any U(N) field, so the index is stable for ε < 1/7 (T335).
* **Conditional DA/O results:**
  - Given "the weak action is chiral", the global SU(2) anomaly leaves exactly the SM pattern and its mirror (T353).
  - The anomaly-free native u(1) family is the plane span(Y_SM, B−L), and y_ν is not fixed (T359).
  - Z₆ holds only on special branches (T360).
  - All even KO-dimensions are realisable on V ⊕ V̄ (T364).
  - Order zero is impossible with the associative envelope (T365).
* **Other paths:**
  - SU(3) fibres inherit every U(1) parity wall (T369, P2).
  - For n = 2 split CFS, Q_B = (4/3)(Q_S + Q_C), and the expected Q_B = 2Q_S is false (T374, P3/P6).
  - The octonion-factor derivations of the actual Two-Tier crossed product are so(4), with no su(3) (T382, P4).
  - No relation-preserving CFS→CST map exists: the native timelike graph can be an induced C₅ (T403).

## 2. What changed
Seven native operations in `CCDRFinitePathAlgebra`, owned by `FiniteAlgebraFieldAction` / `FiniteCausalFermionSystem`, exposed through
`DAOModuleFlow` and/or `TwoTierFlow`:
- the DA/O-only op is absent from `TwoTierFlow`;
- the Two-Tier-only op is absent from `DAOModuleFlow`.

There are 9 JUnit tests (`Task306To439CampaignExactTest`) and 12 independent Python controls (`tools/test_task306_plus_independent.py`)
using different methods: float eigenvalues, a Cayley–Dickson octonion model, brute-force kernels and full 4×4 spectra. The catalogue was
regenerated from the native registry (2195 operations / 83 builders). Manifest: `docs/audit/TASK306_PLUS_CHANGED_FILES.txt`.

## 3. Results by path (details: `docs/audit/TASK306_PLUS_MATHEMATICAL_RESULTS.md`)
| path | strongest result | grade | blocker |
|---|---|---|---|
| P1 CDT–DA/O | simplicial spinor overlap index; T335 gap bound; selection/chirality census; anomaly-free family; KO | P4/P5 (finite or conditional) | J/orientation selector (T348/T346); first order (T365); continuum |
| P2 CST–DA/O | SU(3) walls lift U(1) walls; SU(2) wall-free (T369) | P4/P5 | no CST spinor/Dirac (371/372) |
| P3 CFS–DA/O | n = 2 split mirror identity (T374) | P4/P5 | no KKT/minimiser theory n = 2; no CFS module |
| P4 CDT–Two-Tier | Der (𝕆-factor) of crossed product = so(4) (T382) | P4/P5 | no su(3) by derivations; enlarged actions supplied |
| P5 CST–Two-Tier | ℍ factor wall-free, ℂ factor walls | P4 | Dixon CST module open |
| P6 CFS–Two-Tier | T374 applies; boundary coefficient free | P4 | no selecting functional |

Foundation swaps: CFS→CST no-go is new (T403); the other five edges are unchanged or sharpened. Layer swaps: no new map; statuses
re-audited (SSM→LGT now admissibility-controlled in 2D). Optional branches: no algebraic interface; ν unchanged; the oscillating-crystallisation
swap is excluded.

## 4. Audit findings (details: `docs/audit/TASK306_PLUS_SOURCE_AUDIT.md`)
* Session 19 is committed (a0f6a28). The "uncommitted" statements have been corrected by appended blocks.
* In S19 `octonionChiralModuleCertificate`, the entries 8, 8/7, 1 and 4 are hard-coded literals, and the `yukawaMoments` coefficients
  {1, 2, 3, 1/2, −2/3} are chosen parameters. Both are now labelled; the S19 method is unchanged.
* The S19 sign enclosure is correct as stated:
  - it never claims X² = 1;
  - Ginsparg–Wilson (GW) is exact only for the true sign function;
  - X satisfies an exact residual identity.
* The S19 exact charge certifies the realised rational field, not admissibility. The L = 8, Q = 1 field has ε ≈ 0.379.

## 5. Verification (local)
| check | baseline a0f6a28 | final (a0f6a28 + Session 20) |
|---|---|---|
| Maven `clean verify` | 1636 tests / 208 suites, 0 fail, 2272 s | **1645 / 209, 0 fail/err/skip, BUILD SUCCESS, exit 0, 1246 s** |
| Python discover | 289 OK, 656 s | **301 OK, exit 0, 445 s** |
| catalog `--check` | 2188 / 83 | 2195 / 83 |
| coverage `--check` | 2678 / 112 / 9 | 2685 / 112 / 9 |
| `git diff --check` | — | clean |

## 6. Effort accounting (approximate, not measured)
| area | share |
|---|---|
| P1 CDT–DA/O (simplicial carrier/spin/operator/index, T335, DA/O selection/chirality/anomaly/KO certificate) | ≈ 60 % |
| P2 (T369) | ≈ 7 % |
| P3 + P6 (T374) | ≈ 8 % |
| P4 + P5 (T382, fibre statement) | ≈ 8 % |
| foundation/layer swaps (T403, graph re-audit) | ≈ 5 % |
| provenance, source audit, verification, documentation | ≈ 12 % |

## 7. Not done (open, P0)
* 4D: larger tori, the nonabelian 4D index, and 4D charge beyond certified fields (337–339).
* Locality (340–342).
* Nonabelian simplicial transports (329).
* Simplicial admissibility constant.
* T331: the criterion is proved but not implemented; T332 was not improved.
* CST spinors (371/372).
* n = 2 KKT/minimisers (375/376).
* CFS DA/O module (378/379).
* Two-Tier Dirac (385/386).
* Dixon CST module (390–392).
* Layer maps (406–421).
* Optional branches.

Next: `docs/audit/NEXT_SESSION_CHECKPOINT_TASK440_PLUS.md`.

---
**Correction (Session 21, T440).** The Session 20 delta is **committed**, as `f89f61732ed0c3cccf18b5ea957eb08ea9f6c437` (tree `a25c1b54`, parent a0f6a28, placeholder author, message "upd"). That commit equals a0f6a28 + session20.patch byte-for-byte. Statements above that call Session 20 "uncommitted against a0f6a28" are historical. S20 T402 ("order not recoverable from the SJ positive part") is corrected by S21 T612 (Im W = Δ/2). See `docs/audit/TASK440_PLUS_SOURCE_AUDIT.md`.
