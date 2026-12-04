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

---

# Source-Verified Architecture Map

## Approach A: DA/O (Octonionic Division Algebra)

| Class | Responsibility | Mathematical Operation | Production Usage | Associated Tests | Missing/Incomplete |
|---|---|---|---|---|---|
| `RationalOctonion` | Carrier object for the 8D Cayley-Dickson basis. | Coordinates, norm, conjugation, real/imaginary parts. | Core carrier for DA/O. | `NativeOctonionAlgebraTest` | None identified. |
| `RationalOctonionAlgebra` | The primary octonionic algebra implementation. | Nonassociative multiplication, division, left-multiplication matrix. | Basis for DA/O derivations and representations. | `NativeOctonionAlgebraTest` | None identified. |
| `RationalDixonZ2Algebra` | Implementation of the crossed product $(Q(i) \otimes H(Q) \otimes O(Q)) \rtimes \mathbb{Z}_2$. | Nonassociative multiplication with $\alpha$ involution. | Basis for Dixon-related constructions. | `NativeDixonZ2AlgebraTest` | None identified. |
| `RationalOctonionDerivations` | Inner derivations $D_{ab}=[L_a,L_b]+[L_a,R_b]+[R_a,R_b]$ of $\mathbb{O}(\mathbb{Q})$. | Exact 8x8 rational derivations; $su(3)$ stabilizer candidates fixing $l=e_4$; quaternion adjoint generators; $u(1)$ phase generator. | Supplies the DA/O derivation and stabilizer candidates. | `RationalOctonionDerivationsTest`, `DAO_GaugeEmergenceTest` | Does not by itself construct a gauge representation or a Standard Model derivation. |
| `OctonionDerivationAlgebra` | Exact structure of $\operatorname{Der}(\mathbb{O})$. | 21 inner derivations, span 14, closure, Jacobi, compact trace form, 8-dimensional compact $su(3)$ stabilizer, Casimir $4/3$. | Verifies the DA/O Lie-algebra layer. | `OctonionDerivationAlgebraTest` | None for the finite derivation algebra. |
| `RationalOctonionRepresentationLift` | **Supplied** block-diagonal 16x16 consistency module. | Places supplied $su(3)$, $su(2)$, $u(1)$ generators in disjoint blocks. | Consistency check only; the cross-block commutators vanish by construction. | `DAO_GaugeEmergenceTest` | Not derived from $\operatorname{Der}(\mathbb{O})$ or $\operatorname{Der}(A)$; no embedding into the Two-Tier algebra. |
| `DixonMinimalLeftIdeal` | Construction of a minimal left ideal. | Representation space for fermions. | Occupation-space construction. | None identified. | Proof of 16 states pending. |

## Approach B: Two-Tier Hybrid Algebra

| Class | Responsibility | Mathematical Operation | Production Usage | Associated Tests | Missing/Incomplete |
|---|---|---|---|---|---|
| `RationalTwistedHahnSeries` | Represented rational-function subring of the twisted Hahn completion. | Twisted multiplication; restricted quaternion-slice maps `toDixonZ2` and `projectChi5ToOneInDixon` (t=1). | Tier-1 represented subring. | `TwistedHahnMalcevNeumannStructureTest` | No general additive map from this subring to all 128 Dixon coordinates. |
| `RationalTwistedLatticeAlgebra` | Finite-support twisted skew group algebra $H(\mathbb{Q})*_{\sigma,\tau}\mathbb{Z}^N$. | Exact lattice multiplication, cocycle, and the operational boundary fold `foldParityClassesToDixonBoundary`. | Finite-support Tier-1 carrier of the additive boundary fold. | `TwoTierBoundaryFoldTest`, `CCDRDerivationUpgradeTest` | Finite-support only; not the full Hahn completion. |
| `RationalTwistedHahnMalcevNeumannAlgebra` | Concrete-algebra wrapper for the represented Hahn series. | Twisted multiplication through the wrapper. | Runtime algebra operations. | `NativeTwistedHahnMalcevNeumannTest` | Inherits the restricted bridge domain. |
| `RationalTwistedLatticeAlgebraFamily` | Concrete-algebra wrapper for the finite-support lattice algebra. | Twisted lattice multiplication through the wrapper. | Runtime algebra operations. | `ConcreteAlgebrasTest` | Finite-support only. |
| `RationalDixonZ2` | Tier-2 boundary representation. | Exact 128-coordinate crossed-product algebra. | Target of the additive boundary fold. | `NativeDixonZ2AlgebraTest`, `DixonZ2GradingTest` | Nonassociative; no associative quotient. |
| `CCDRChiralFold` | Internal crossed-product block projection. | `projectDixonParity`: 128 -> 64 block projection; additive, idempotent, not surjective onto 128, not multiplicative. | Chirality audit. | `TwoTierParityFoldTest` | Not the operational Tier-1-to-Tier-2 map. |
| `TwoTierBridge` | Restricted Tier-2 -> Tier-1 map. | Defined only on the complex scalar slice; rejects octonion/crossed-product content. | Scalar-slice bridge for causal/symmetry flows. | `TwoTierBridgePropertyTest`, `TwoTierBridgeTest` | Domain restriction is intentional; the full multiplicative embedding is `FALSIFIED`. |
| `FullTwoTierDerivationAlgebra` | Full derivation algebra of the 128-dimensional Two-Tier algebra. | Exact $\dim \operatorname{Der}(A)=26$, mixed $16$, grading $18+8$, centre $2$, derived $24$, trace/Killing ranks, colour-restriction image $6$. | Verifies the Two-Tier derivation and obstruction. | `FullTwoTierDerivationAlgebraTest` | Does not classify abstract $su(3)$ subalgebras; the negative colour result concerns the inherited stabilizer. |
| `CstTwoTierDerivation` | Finite CST -> Two-Tier toy bridge. | Causal-order signature (relations, links, 3-chains) mod 4. | Finite toy only. | `CstTwoTierDerivationTest` | No continuum limit, no derivation. |
| `CFSTwoTierDerivation` | Finite CFS -> Two-Tier toy bridge. | Operator/spectral signature (action, boundedness, trace constraint, third-order trace) mod 4. | Finite toy only. | `CFSTwoTierDerivationTest` | Four-valued toy; not an algebra homomorphism. |
| `FiniteCausalTriangulation` | Finite 1+1 causal triangulation. | Vertex times, causal triangles, volume profile, spatial/timelike/boundary edges, induced causal set. | CDT toy carrier. | `FiniteCausalTriangulationTest` | No sum over triangulations, Regge action, or continuum limit. |
| `CdtTwoTierDerivation` | Finite CDT -> Two-Tier toy bridge. | Triangulation signature (volume profile plus simplicial and causal counts) mod 4. | Finite toy only. | `CdtTwoTierDerivationTest` | No CDT dynamics or continuum limit. |

## Summary of Findings
- **DA/O** has an exact finite octonion algebra and an exact derivation algebra: $\operatorname{Der}(\mathbb{O})$ is 14-dimensional and compact, with an 8-dimensional compact $su(3)$ stabilizer. The 16x16 gauge module is **supplied**, not derived.
- **Two-Tier** has an operational additive boundary map `foldParityClassesToDixonBoundary` from the finite-support twisted lattice algebra onto all 128 Dixon coordinates (rank at least five). It is additive and surjective but not multiplicative; the full multiplicative embedding remains `FALSIFIED`.
- `CCDRChiralFold.projectDixonParity` is a different, internal 128 -> 64 block projection, not the Tier-1-to-Tier-2 map.
- The full derivation algebra result is $\dim \operatorname{Der}(A)=26$ with 16 mixed derivations. The restriction image of $\operatorname{Der}(A)$ on $\mathbb{O}$ is 6-dimensional, so the inherited 8-dimensional colour $su(3)$ does not extend. This is not a classification of every abstract $su(3)$ subalgebra.
- **Bridge**: `TwoTierBridge` is restricted to the complex scalar slice and is not a full algebra homomorphism.
- The CFS, CST and CDT Two-Tier mappings are finite toys; they do not derive Standard Model structure and have no continuum limit.
