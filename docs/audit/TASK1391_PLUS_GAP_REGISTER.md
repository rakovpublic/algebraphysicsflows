# T1392 — Session 58 gap register (P1 only)

Input `45fef8c` (Session 57 content). Each Session 57 open node is mapped to the Session 58 capability that addresses it, with the outcome. Status labels follow the project's controlled vocabulary.

| Session 57 gap (graph node) | missing capability | Session 58 capability | outcome |
|---|---|---|---|
| Bridge over Q (2), needs √(−γ) | exact field extension and linear algebra over K | `ExactScalarExtension`, `NumberFieldMatrix(K)` (new builder), `native-bridge-extension-58` | CONDITIONAL over the **adjoined** L_σ = Q(√−γ_σ) (type-dependent: Q(√3) or Q(√2)) with a **supplied** colour identification ψ |
| Real structure / KO dimension | graded real spectral checks over K | `NumberFieldSpectralCertificate`, `graded-real-spectral-p1-58` | NO_GO (scoped): order zero fails for Ĵ and ĴΓ |
| Rank jump (T1365), no cause | h-adjoint analysis over the domain | `rank-jump-classification-58`, `carrier-scan-58`, 216-carrier scan | PROVEN_COMPUTER_ASSISTED: M = h⁻¹D₀ᵀhD₀ |
| Weak uniqueness, domain | representation theory (intertwiners, isotypes, centre) | `MatrixLieAlgebra` extensions, `weak-domain-audit-58` | equal types only; scope corrected for mixed types |
| Gauge group global form | weights, characters, congruence classes | `RootSystem` extensions, `gauge-group-charge-lattice-58` | kernel of order 6; CONDITIONAL on the ray |
| Anomalies via characters | characters | `anomaly-character-audit-58` | PROVEN_AND_IMPLEMENTED (1183 components agree) |
| S-odd datum (hypercharge ray) | wider candidate list | `s-odd-selector-search-58` | NO_GO on equal types; mixed carriers separate the rays but are not SM-like (F58-1) |
| Higgs orbit | continuous invariant theory | `PolynomialLieInvariants`, `higgs-orbit-invariants-58` | CONDITIONAL (truncated potential) |
| B−L breaking | — | `b-minus-l-majorana-audit-58` | NO_GO (scoped): allowed, not native |
| Flavour / CP | — | `yukawa-flavour-audit-58` | NO_GO (scoped): one family |
| Non-abelian jet BV (T1384 partial) | antifield BV, CE complexes | `ExactGradedComplex`, `LocalBRSTCohomology` antifield mode, `bv-p1-sector-58` | bounded sectors PROVEN_COMPUTER_ASSISTED; all weights OPEN |
| Generations (order-3 datum) | equivariant index | `EquivariantFiniteIndex.chiralIndexCertificate`, `equivariant-index-p1-58` | BLOCKED_WITH_EXACT_REASON |
| 4D chirality, internal geometry, ℓ/N, RVM–KK action, couplings | geometry | — | unchanged (OPEN / BLOCKED); not addressed by this session |

P2–P6 are untouched.
