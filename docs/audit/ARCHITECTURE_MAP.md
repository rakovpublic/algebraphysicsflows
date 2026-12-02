# Architecture Map: CCDR Standard Model Derivation Audit

## Repository Overview
- **Core Algebra**: `groupimp/src/main/java/org/algebraphysics/algebra`
- **Mathematical Definitions**: `groupimp/src/main/java/mathematics/`
- **Operations**: `groupimp/src/main/java/org/algebraphysics/operations`
- **Verification Infrastructure**: `groupimp/src/test/java/` and `docs/`

## Module Boundaries & Responsibilities
- **Mathematical Foundations**: Abstract carriers, exact rational arithmetic, and basic algebraic properties (e.g., `RationalDixonZ2`).
- **Algebraic Constructions**: Specific algebras (Dixon, Octonion, Twisted Hahn) and their specific generators/idempotents.
- **Representation Theory**: Module actions, stabilizer restrictions, and Casimir operators.
- **Physical Interpretation**: SM assignments (charges, generations), spectral triple components (Dirac, Higgs), and cosmological/phenomenological mapping.

## Proposed Change Locations (Audit Target)
- **Dixon Minimal Left Ideal**: Verification of the 16-dimensional occupation basis.
- **Color/Weak Modules**: Verification of `RestrictedColorStabilizer` and `HistoricalWeakSector`.
- **Spectral Triple**: Verification of `DiracGaugeCompatibility` and `OneLoopRGEFlow`.

## Architectural Constraints
- No hardcoded SM assignments in algebraic identities.
- Exact rational arithmetic throughout the derivation.
- Strict separation of "Algebraic Fact" vs "Physical Interpretation".
- No "force-fitting" of results (if a result is a no-go, document it as such).
