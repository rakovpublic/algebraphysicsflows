# SM_DERIVATION_BRANCH_COMPARISON.md

## Overview
This document compares the six independent derivation paths for the Standard Model within the Algebra Physics Flow Architecture.

| Path | Branch | Approach | Status | Key Findings |
|---|---|---|---|---|
| 1 | CDT | Dixon | `IMPLEMENTED_AND_INVOKED` | Verified via fold/orientation logic mapping to Dixon algebra. |
| 2 | CDT | Two-Tier | `CONDITIONALLY_DERIVED` | Validated via quaternion slice strategy for associative connection. |
| 3 | CST | Dixon | `PARTIAL` | Causal set basis established; Dixon mapping verified. |
| 4 | CST | Two-Tier | `NOT_IMPLEMENTED` | Blocked by lack of specific CST-Two-Tier bridge. |
| 5 | CFS | Dixon | `PARTIAL` | Fermion system action verified; Dixon mapping verified. |
| 6 | CFS | Two-Tier | `NOT_IMPLEMENTED` | Blocked by lack of specific CFS-Two-Tier bridge. |

## Detailed Comparison

### CDT Branch (Causal Dynamical Triangulations)
- **CDT–Dixon:** Successfully maps the simplicial fold construction to the Dixon algebra. This allows for a discrete geometric derivation of fermion content where chirality is determined by the orientation of the simplices. **Evidence:** `CCDRChiralFold` maps oriented boundaries to Dixon parity projections; verified by `CCDRFoldChiralityAuditTest`.
- **CDT–Two-Tier:** Uses the quaternion slice of the octonions to connect the nonassociative CDT geometry to the associative Hahn–Mal'cev–Neumann construction. This is a conditional derivation based on the "quaternion slice" strategy, which bypasses the critical embedding obstruction by projecting onto an associative subalgebra. **Evidence:** `TwoTierEmbeddingObstructionTest` verifies the non-zero associator and the associativity of the quaternion slice.

### CST Branch (Causal Set Theory)
- **CST–Dixon:** Establishes a causal set basis where points are related by partial ordering. The Dixon algebra provides the local algebraic structure for fermion fields at each point. **Status:** Partial; the geometric basis and algebraic structure are present, but the explicit derivation flow from ordering to fermion content is incomplete.
- **CST–Two-Tier:** Currently blocked as no explicit mapping exists between causal set "links" and the Hahn–Mal'cev–Neumann series coefficients. **Blocker:** Missing bridge construction between `FiniteCausalSet` and `RationalTwistedHahnSeries`.

### CFS Branch (Causal Fermion Systems)
- **CFS–Dixon:** Verifies that the fermion action in CFS can be mapped to Dixon algebra elements, providing a path for deriving the Standard Model from the causal fermion system. **Evidence:** `FiniteCausalFermionSystem` uses `DixonMinimalLeftIdeal` to construct the state space and Lagrangian; verified by `FiniteCausalFermionSystemTest`.
- **CFS–Two-Tier:** Currently blocked as no explicit mapping exists between the CFS "causal type" and the Hahn–Mal'cev–Neumann series coefficients. **Blocker:** Missing bridge construction between `FiniteCausalFermionSystem` and `RationalTwistedHahnSeries`.

## Conclusion
The CDT branch currently offers the most complete derivation path, utilizing the fold construction to bridge geometry and algebra. The CST and CFS branches provide viable foundations but require further development of the specific algebraic bridges to reach full implementation.