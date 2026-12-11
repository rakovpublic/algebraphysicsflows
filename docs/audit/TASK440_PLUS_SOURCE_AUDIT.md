# Session 21: source audit for Tasks 440–713

## 1. Provenance (T440)

**Input commit.**
- HEAD: `f89f61732ed0c3cccf18b5ea957eb08ea9f6c437`
- Tree: `a25c1b54e7d8a3e5353da5654234e044f6bf2d3b`
- Parent: `a0f6a28`
- Author and committer: placeholder "Your Name <you@example.com>", dated 2026-12-09 00:26 +0200, message "upd".

**Verification.** Applying `session20.patch` to a0f6a28 reproduces tree a25c1b54 exactly. Session 20 is therefore committed verbatim. The patch was not re-applied this session, and neither was the S19 patch.

**Stale wording.** Session 20's documents and `AUTONOMOUS_RESEARCH_STATUS.json` describe S20 as "uncommitted against a0f6a28". That is stale. Correction blocks have been appended to:
- `SESSION20_REPORT_Tasks306-439.md`
- `NEXT_SESSION_CHECKPOINT_TASK440_PLUS.md`
- `TASK306_PLUS_SOURCE_AUDIT.md`

The S20 status block is moved into `historical_previous_status.session20`. The history was not rewritten.

**This session.** Session 21 is delivered as an uncommitted patch against f89f617 (`session21.patch`). Commit with the placeholder identity was refused. Nothing was pushed.

## 2. Session 20 claims re-audited

| S20 item | S21 finding |
|---|---|
| T346/T348 "J has no native selector" | Stands for the **point** (gauge, T442′) and the **orientation** (T443). The **orbit type** is selected by least G₂-breaking (T441′). The no-go has been sharpened, not withdrawn |
| T353 "one chirality" input | Replaced by chiral protection (T460), a physical requirement (no bare mass) |
| T359 hypercharge 2-plane | Refined: there are three anomaly-free planes (T507), and the Majorana channel selects one ray (T509) |
| T365 order-zero failure | Explained by T476: the diagonal module forces commutativity |
| T382 𝕆-factor derivations | Completed by T590: full Der = 26, no odd derivations |
| T335 constant 7 | Improved to 5 in 2D and generalised to d = 4 (T491). Neither constant is optimal (Neuberger: 2 + √2 per pair) |
| **T402** "order not recoverable from the SJ positive part" | **Incorrect as stated.** iΔ is purely imaginary Hermitian, so Im W = Δ/2 (T612). The order is recoverable when labels are kept |

## 3. Session 21 code (self-audit)

**Inputs.** Every op takes only structural inputs: the variant number, lattice size, gauge group N, rational precision denominator, seed, permutation and sample count.

**Not hardcoded in the selection logic.** SM hypercharges, N_g = 3, e₇ (as a physical choice), orientation, Z₆, Yukawas, radius and boundary coupling are not hardcoded. The details:
- **Reference charges.** Y_SM and B−L appear only as reference charges. They are used to *test membership* of computed rays and planes; the planes and rays themselves are computed from the anomaly equations and the Majorana census.
- **e₇.** Used as a gauge representative after T442′ proves the point is gauge.
- **Orientation.** The L-orientation is a labelled convention (T443).

**Shared versus specific.**
- DA/O-specific ops are not exposed on `TwoTierFlow`, and the Two-Tier op is not exposed on `DAOModuleFlow`. Both are asserted by `notExposed` in the JUnit.
- The shared ops (C, E, F) are algebra-blind.

**Limitations.**
- In 4D, op C runs no inertia certificates. The flags are 0 and the index entry is −1; this is documented in the javadoc.
- Op D identifies Der ≅ sl₂(ℂ)⁴ ⊕ ℝ² only through the Killing inertia and dimensions, plus the 2026-12-05 exact decomposition. The isomorphism type is not certified natively in S21.
- Op B's KO census uses the standard sign table and the mapping kod = ε==1 ? (ε″==1 ? 0 : 6) : (ε″==1 ? 4 : 2).

**Independent controls.** None of them calls Java.
- Cayley–Dickson octonions, a different basis and sign convention: g₂, Casimir, conjugation, and the crossed-product derivations.
- Sector rules from representation theory: protection, the cubic and the rays.
- Floating-point first-order systems.
- A numpy lattice identity in d = 2 and 4.
- Brute force over all permutation orders with n ≤ 6.
- Random Hermitian samples for the CFS conjugation.

## 4. Literature checks

- **HJL (NPB 552, 1999, 363).** Their 4D bound H² ≥ 1 − 30ε (r = 1, m = 1) coincides with T491 for d = 4. T491 is a reproduction in 4D and new only as a uniform-in-d statement with the 2D constant 5.
- **Neuberger (hep-lat/9911004).** Gives sharper constants, so optimality is not claimed.
- **Chamseddine–Connes; Barrett.** KO dimension 6 and the Majorana νν term are standard there as inputs or via classification. T509 and T660 derive KO 6 from the Majorana-channel hypothesis for odd N_g, inside the DA/O sector model.
- **Boyle–Farnsworth.** Their non-associative 𝕆 bimodule is a different route; no result is imported. T476 is consistent with their remark that the diagonal real structure trivialises order zero.
- **Dubois-Violette–Todorov.** J₃(𝕆) and three generations are recorded only as a CONJECTURE route for N_g (T525). Nothing is used.
