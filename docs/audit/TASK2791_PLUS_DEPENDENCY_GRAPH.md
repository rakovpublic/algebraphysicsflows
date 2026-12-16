# Session 69 algebraic dependency graph (T2915)

Edges `A -> B` mean "B uses A". **T** = theorem dependency (mathematical), **C** = code dependency. Each node carries its status from `TASK2791_PLUS_TASK_RECORDS.json`.

## Theorem dependencies
| From | To | Kind | Status of the arrow |
|---|---|---|---|
| Pair identity (T2809) + kappa compatibility (T2819) | Hermitian triple identity (T2820, T2846, T2870) | T | PROVEN (standard derivation; exhaustive/sampled checks) |
| Hermitian triple + tripotent (T2827) | Peirce projectors and rules (T2830-T2832) | T | PROVEN_COMPUTER_ASSISTED per tripotent |
| Albert Peirce of E00/E22 (T2850) | bi-Cayley = W_1/2(E22) (T2852-T2853) | T | PROVEN_COMPUTER_ASSISTED |
| Albert frame rank 3 (T2829) + Peirce-0 corner (T2851) | rank 3 -> 2 (T2856) | T | PROVEN_COMPUTER_ASSISTED (Jordan rank only) |
| inn(bi-Cayley) (T2873) | D5 + C (T2874), compact form (T2875) | T | PROVEN_COMPUTER_ASSISTED (Lie algebra) |
| D5 + irreducible W (T2877) | half-spin identification | T | PROVEN_COMPUTER_ASSISTED (Lie algebra) |
| Lie algebra data | Spin(10)xU(1)/Z4 (T2880-T2881) | T | **BLOCKED** (weights/central elements missing) |
| colinear pair (T2885) + Peirce rules | 6-dim subtriple (T2886) | T | PROVEN_COMPUTER_ASSISTED |
| 6-dim subtriple | ≅ M_{3,2}(C) (T2887) | T | **OPEN** |
| g'' sectors (T2890) | Z6 kernel (T2889) | T | CONDITIONAL (primitive charge lattice) |
| TKK (T2896-T2897) | e6 (T2898), e7 (T2899) | T | PROVEN_COMPUTER_ASSISTED (classification + discriminators) |
| Der(Albert) (T2859) | f4 | T | PROVEN_COMPUTER_ASSISTED |
| Jordan rank | spatial dimension (T2858, T2925, T2941, T2957) | T | **UNDERDETERMINED** |
| tripotent equivalence (T2893) | three families | T | **NOT AN ARROW** (T2894 NO_GO_SCOPED) |
| path functionals | dynamical tripotent selection (T2922, T2939, T2953) | T | **OPEN / UNDERDETERMINED** |

## Code dependencies
`Qi`, `RationalEchelon`, `ModPrimeRank`, `Bioctonion` -> `JordanPairStructure` -> `ExceptionalJordanPairs` -> `JordanTripleAnalysis` -> `ExactLieAlgebra` -> `ExceptionalLieCertificates` -> `BiCayleyStandardModelChain` -> `Session69Certificates` -> {`ExceptionalJordanPairAlgebra` (21 ops), `CCDRFinitePathSession69Operations` (3 ops, via `Session69CausalJordanPaths`)} -> `DAOModuleFlow` (16 flows) -> tests.
