# SM_DERIVATION_BRANCH_COMPARISON.md

## Active comparison — 2026-12-07

Baseline 4e864c3e8f15de1bc2f0a521cb958c5e8153a214. The table below is historical finite-component classification; its old path numbering is not the mandate's current order. Current ordering is CDT/CST/CFS–DA/O followed by CDT/CST/CFS–Two-Tier.

All six now have explicit **finite weak tensor actions** on O(Q)-valued or actual Dixon-Z2-valued fields with their own CDT cochain, CST order-link or CFS weight-Hessian source. These are not independently selected physical matter couplings. See `docs/derivations/SM_SYNTHESIS/FINITE_FIELD_ACTIONS_AND_OBSTRUCTIONS.md` for the six separate definitions, faithful linear representation, exact quotient condition and proofs excluding nonzero scalar mixing as a pointwise-product derivation. CFS constrained smooth-chart diagnostics are a shared spacetime result, not a DA/O–Two-Tier identification. The three Two-Tier paths additionally cannot obtain su(3) from the ordinary 26D derivations alone; the larger ternary space is separately split by the new exact radical/image certificate as gl_16(Q) plus ordinary Der(A), but its physical compact/global gauge selection remains unresolved.

**Zero complete physical SM derivations; no cross-path equivalence inferred.**

## Overview
This document compares the six independent derivation paths for the Standard Model within the Algebra Physics Flow Architecture.

| Path | Branch | Approach | Status | Key Findings |
|---|---|---|---|---|
| 1 | CDT | Dixon | `PARTIALLY_IMPLEMENTED` | Shared Dixon algebra, finite 1+1 causal triangulation, finite Dirac; no CDT dynamics or continuum limit. |
| 2 | CDT | Two-Tier | `FINITE_TOY_ONLY` | Full multiplicative embedding `FALSIFIED`; finite volume-profile toy bridge only. |
| 3 | CST | Dixon | `FINITE_TOY_ONLY` | Exact finite causal sets and estimator; no continuum limit or dynamics. |
| 4 | CST | Two-Tier | `FINITE_TOY_ONLY` | Full embedding `FALSIFIED`; finite causal-order toy bridge only. |
| 5 | CFS | Dixon | `FINITE_TOY_ONLY` | Exact finite \(2\times2\), \(n=1\) fermion system; no continuum limit. |
| 6 | CFS | Two-Tier | `FINITE_TOY_ONLY` | Full embedding `FALSIFIED`; finite spectral toy bridge only. |

## Detailed Comparison

### CDT Branch (Causal Dynamical Triangulations)
- **CDT–Dixon:** A finite 1+1 causal triangulation (`FiniteCausalTriangulation`) supplies vertex times, causal triangles, a spatial-volume profile, spatial/timelike edges and the induced causal set. The Dixon algebra is the shared carrier. **Status:** `PARTIALLY_IMPLEMENTED`; no sum over triangulations, Regge action, transfer matrix or continuum limit. **Evidence:** `NativeDixonZ2AlgebraTest`, `FiniteCausalTriangulationTest`, `CCDRFoldChiralityAuditTest`.
- **CDT–Two-Tier:** The full multiplicative embedding is `FALSIFIED` by the exact associator. A finite toy bridge (`CdtTwoTierDerivation`) maps the canonical volume profile plus simplicial/causal counts modulo four. It is non-faithful and has no continuum limit. **Status:** `FINITE_TOY_ONLY`. **Evidence:** `CdtTwoTierDerivationTest`, `TwoTierEmbeddingObstructionTest`.

### CST Branch (Causal Set Theory)
- **CST–Dixon:** Establishes exact finite causal sets with reflexive-transitive closure, intervals, links and chains, plus the Myrheim–Meyer dimension estimator. **Status:** `FINITE_TOY_ONLY`; no continuum limit, sprinkling theorem, causal-set dynamics or CCDR-derived CST branch. **Evidence:** `FiniteCausalSetTest`, `MyrheimMeyerDimension`.
- **CST–Two-Tier:** The full embedding is `FALSIFIED`. A finite toy bridge (`CstTwoTierDerivation`) maps an isomorphism-invariant causal-order signature (relations, links, 3-chains) modulo four. It is four-valued and non-faithful. **Status:** `FINITE_TOY_ONLY`. **Evidence:** `CstTwoTierDerivationTest`.

### CFS Branch (Causal Fermion Systems)
- **CFS–Dixon:** Verifies the exact \(2\times2\), \(n=1\) Finster causal Lagrangian and its branches. **Status:** `FINITE_TOY_ONLY`; no full causal fermion system, no lightlike separation at \(2\times2\), no continuum limit. **Evidence:** `FiniteCausalFermionSystemTest`.
- **CFS–Two-Tier:** The full embedding is `FALSIFIED`. A finite toy bridge (`CFSTwoTierDerivation`) uses the spacelike pair count, causal action, boundedness, trace constraint and third-order trace modulo four. The third-order trace is not fixed by the pair spectra. **Status:** `FINITE_TOY_ONLY`. **Evidence:** `CFSTwoTierDerivationTest`.

## Conclusion
No branch is complete. CDT–Dixon is the most developed (`PARTIALLY_IMPLEMENTED`); the CST and CFS Dixon branches and all three Two-Tier branches are `FINITE_TOY_ONLY`. The full Tier-1-to-Tier-2 multiplicative embedding is `FALSIFIED`; the surviving bridges are additive or non-faithful finite toys. No Standard Model derivation is claimed.