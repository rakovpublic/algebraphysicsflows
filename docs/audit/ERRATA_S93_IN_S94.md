# ERRATA_S93_IN_S94 — Session 93 audit findings M1–M10 (T7045–T7047)

The Session 93 record (commits S93-MERGE … S93-FINAL `71334619`) is immutable. Every correction below is made only in Session 94 records; nothing in an S93 file is edited.

## M1 — incomplete public upload (T7045, T7043, T7202–T7203)

Public `ccdr-derivation-audit` `347962fcba53dc4e9b1c18d2accf6cce1920dfdf` differs from S93-FINAL in 106 paths: CONTENT 3, DOTFILE 2, MODE 100, EXTRA 1.
CONTENT paths restored by S94-MERGE:

- `docs/audit/inputs/Session92_audit.md` (A)
- `docs/prompts/SESSION93_PROMPT_T6871-T7040.md` (A)
- `mathematics-coverage.json` (M)

`mathematics-coverage.json` (24,843,976 bytes at S93-FINAL) is near the 25 MiB web-upload limit. S94 shards it (T7202, AD-148): `mathematics-coverage/index.json` plus
`concepts-NN.json` slices, loaded by `tools/coverage_store.py`; the single file is reassembled byte-identically on demand and is no longer tracked.

## M2 — stale T7033 row and R96 at FINAL (T7045, T7204)

S93 generated its documents before the last verifier pass, so the T7033 row in the committed record is stale and Rule 96 fails on the FINAL tree.
Correction: S94 adds Rule 115 (release fixpoint): documents are regenerated after the final verifier, committed, and the verifier is re-run on the committed tree until nothing changes.

## M3 — D_F = 0 is METHOD_INVALID (T7046)

| S93 task | reason | code (`groupimp/src/main/java/mathematics/jordan/Session93Bundle.java`) |
|---|---|---|
| T7002 | (a) hard-coded first-order constraint list: every unit vector of the 256-dim space is put into the constraint list (`fo.add(Qi.unit(256, i))`), so the kernel is 0 by construction | line 92 |
| T7002 | (c) D_F restricted to G_SM-invariant bilinear forms (`inv = Qi.kernel(...)` over the G_SM generators) | line 90 |
| T7003 | fluctuations taken from the imposed-invariant D only; inherits (a) and (c) | line 95 |
| T7004 | (d) A_F as the enveloping algebra of G_SM generators (`g5` list, commutant of G_SM) | line 97 |
| T7006 | terminal built on T7002–T7004; and (b) Γ = diag(1, −1) on W ⊕ W̄ (particle/antiparticle) inserted, not computed | line 78 |

All four are reclassified `METHOD_INVALID`. Block E recomputes the first-order kernel as a linear system (Rule 108) with Γ from native involutions (Rule 110) and A_F from (L, Q, h, J) (Rule 111).

## M4 — "cocycle failure" was curvature (T7046)

T6993, T6994 and T6998 are reclassified `MISLABELLED[curvature; non-polar transport]`: the triangle products of raw projections `P_z P_y P_x` (lines 39–41) are holonomies of a non-unitary transport, not transition cocycles. AD-116 is scoped to raw projection transport only. Block B uses the polar (Kato) transport (Rule 106) and treats holonomy ≠ id as curvature (Rule 105).

## M5 — Hom no-go vacuous under the product action (T7047)

The S93 linear / bilinear Hom no-go (`groupimp/src/main/java/mathematics/jordan/Session93Carrier.java` lines 70–72) uses so(n) × u(5) acting as a product, under which every equivariant map between non-trivial factors vanishes; it does not exclude a homomorphism Spin(n) → SU(5). Block D classifies such homomorphisms.

## M6 — orientation from a non-unitary determinant (T7047)

The S93 determinant-line test (`groupimp/src/main/java/mathematics/jordan/Session93Carrier.java` line 92) uses determinants of the non-unitary raw holonomy; their signs carry no Z2 content. Block F uses the unitary (Kato) spin lift and the twisted Dirac family.

## M7 — GIT polarity is structural (T7047)

The constant-label (A3) configuration is maximally unstable for every positive symmetric linearisation. GIT / Hilbert–Mumford is retired as a selector (Rule 112; AD-147 default); Block C keeps only certificates and exact characterisations.

## M8 — E8/Z5 grading is inner (T7047, T7181–T7184)

θ = exp(2πi ad x / 5) with x = ω5^∨ is inner and integral, so the bracket g1 × g1 → g2 is computable over Z (Frenkel–Kac cocycle); Q(ζ5) is not needed. S93 T7017–T7019 `BLOCKED[Q(zeta_5)]` are superseded in S94.

## M9 — duplicate rows in STRATIFICATION_S93.md (T7047, T7200)

- no literal duplicate task rows remain in the committed file; the audit's duplicate refers to T7017/T7018 restating the same Q(zeta_5) blocker (superseded by M8)

## M10 — χ_k shape route (T7047, Block G)

χ_k is a native region functional (CCDR v7.10 line 39), so a second-order (and cubic, quartic) shape expansion about the symmetric region is available. Block G computes it with declared deformation families (AD-146) and uniform content (declared).
