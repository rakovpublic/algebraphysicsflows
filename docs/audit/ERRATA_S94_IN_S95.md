# Errata to the Session 94 record, recorded in Session 95 (T7215-T7218)

The S94 record (S94-FINAL `5d8c6426cd19e35a6b11f7d95873b19bdec2db62`, tree `d5dd896a190472d25b328d70eb00cb0ed3de59ae`) is immutable. These errata are binding on S95 and are implemented by S95 computations; nothing in the S94 tree is rewritten.

## N1 - upload channel (T7215)

Public head `b8f6c2687e5743a51d8dae8f1862905877a08082` (re-fetched) differs from S94-FINAL in 114 paths. Classes by path (computed by `tools/session95/preregister95.py`):

- RESTORED_CONTENT (new directories / docs paths dropped by the web upload):
  - `docs/audit/inputs/Session92_audit.md` (A)
  - `docs/prompts/SESSION93_PROMPT_T6871-T7040.md` (A)
  - `docs/prompts/SESSION94_PROMPT_T7041-T7210.md` (A)
  - `mathematics-coverage/concepts-00.json` (A)
  - `mathematics-coverage/concepts-01.json` (A)
  - `mathematics-coverage/concepts-02.json` (A)
  - `mathematics-coverage/concepts-03.json` (A)
  - `mathematics-coverage/concepts-04.json` (A)
  - `mathematics-coverage/concepts-05.json` (A)
  - `mathematics-coverage/index.json` (A)
- UNTRACKED_MONOLITH (stale tracked `mathematics-coverage.json`, removed by the merge):
  - `mathematics-coverage.json` (D)
- EXTRA_REMOVED:
  - `pax_global_header` (D)
- DOTFILE:
  - `.gitattributes` (A)
  - `.gitignore` (M)
- MODE: 100 paths (file-mode-only differences; listed in `docs/audit/evidence/session95/preregistration/MERGE_S95.json`)
- CONTENT_DIFF: 0 paths (listed in MERGE_S95.json)

This is the third session running (S92, S93, S94) in which the GitHub web upload dropped new directories and docs paths. The primary channel is `git push` from `session95.bundle` (Rule 127).

## N2 - T7166 is HARD_CODED (T7216)

`groupimp/src/main/java/mathematics/jordan/Session94Transition.java` line 69: `if (fam == 0) { t.row(7166, k, true, k - 1);`.
The row writes the literal `true` and the formula `k - 1` instead of a computed Morse index. The enclosing loop `for (int fam = 0; fam < 2; fam++) for (int k = 3; k <= 5; k++) { Poly u = fam == 0 ? boxU(k, 4) : ellU(k, 4); Poly c = chi(u, k);` (line 65) runs over the *geometry* (box / ellipsoid), not over a deformation family, so the reported "both families" claim mixes two axes (Rule 122). Reclassified `HARD_CODED`; repaired by T7327-T7329 (source-derived homogeneity, axis separation) and policed by Rule 121.

## N3 - T7134 is METHOD_INVALID (T7216)

`groupimp/src/main/java/mathematics/jordan/Session94Spectral.java` line 196: `if (b.doublets > 0) hd++; if (b.doubletHalf > 0) hh++; hmx = Math.max(hmx, b.doublets); if (b.doubletHalf == 1 && b.doublets == 1) h1++; if (b.dReal > 0) { if (b.triplets > 0) lq++; else nolq++; }`.
The criterion counts sector-pair *blocks* (`doublets`) and requires exactly one doublet block of |Y| = 1/2. The Chamseddine-Connes one-Higgs model itself has four doublet Yukawa blocks (nu-L, e-L, u-Q, d-Q), so the criterion rejects the comparator. Reclassified `METHOD_INVALID`; repaired by T7296-T7302 (irreducible summands of the fluctuation module, Rule 123).

## N4 - T7171 is TAUTOLOGICAL (T7217)

`groupimp/src/main/java/mathematics/jordan/Session94Transition.java` line 101: `t.row(7171, k, r, tested, strict, true); }`. Under the KK normalisation G_(k-r) = G_k / mu(fibre) the post-event ratio equals the pre-event ratio identically; the re-trigger claim carries no information. Repaired by T7338-T7340 (full f-dependent post-event map, Rules 124 and 132).

## N5 - A3 lies in the SL5 nullcone (T7217)

The one-line configuration (all labels equal) is destabilised by a one-parameter subgroup, so every non-constant SL5 invariant vanishes on it: SL5-invariant selectors are blind to A3 (Rule 117). Implemented in T7259-T7262.

## N6 - the 17 holonomy components are disconnected (T7217)

S94 T7064/T7066 computed holonomy per component; the components share no native transport, so a vacuum-fibre Q needs native inter-component gluing data. Decided in T7241-T7243.

## N7 - infrastructure gaps (T7218)

Toeplitz-only C*-layer (`OperatorAlgebraCStarAlgebra`), Wedderburn types in T7064 *inferred* from (dim A, commutant, centre) instead of certified by idempotents and matrix units, `BoundedLInfinityAlgebra` bounded to dim <= 4 / arity <= 3, Groebner only in `groebner-84` / NC completion. Addressed by the three new concrete algebras (AD-153), T7226-T7295.

## N8 - chi_k convention unlabelled (T7218)

S94 used chi_k without stating whether k counts spatial axes (literal CCDR v7.10 blob `6ed06504` pandoc line 39: "V is a k-dimensional spatial region", measure d^{k}x at line 45) or follows AD-121 (n = k - 1 spatial; the 5 -> 4 specialisation uses d^{k-1}x dt). Both readings are computed separately in T7327-T7328 (AD-155).

## N9 - T7107 moduli are a real-isometry artefact (T7218)

`groupimp/src/main/java/mathematics/jordan/Session94Carrier.java` line 123: `t.row(7107, 2, 1, w1.real.numerator().longValue(), w2.real.numerator().longValue(), w1.imaginary.signum() == 0 && w2.imaginary.signum() == 0 && !w1.equals(w2)); t.row(7107, 3, 3); t.row(7107, 4, 6);`. The Kaehler-angle moduli exist for real-linear isometric embeddings S_x -> L_R; under the Hermitian isometry condition (totally real image) U(5) acts transitively on ordered orthonormal real n-frames and the moduli collapse to one orbit. Repaired in T7283-T7289 (AD-160, Rule 129).
