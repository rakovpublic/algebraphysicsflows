# SM_DERIVATION_FAILURES

Failures and negative results are preserved. Nothing here was rewritten as a success.

## F1 — Full two-tier embedding

- **Claim:** \((\mathbb C\otimes\mathbb H\otimes\mathbb O)\rtimes\mathbb Z_2\) embeds injectively and multiplicatively into the associative HMN ring.
- **Status:** `FALSIFIED`.
- **Reason:** injective multiplicative maps into associative targets force associativity. The source has \([i,j,l]=(ij)l-i(jl)=2KL\neq0\).
- **Evidence:** `TwoTierEmbeddingObstructionTest`, `TwistedHahnMalcevNeumannStructureTest`.
- **Consequence:** the full-embedding claim fails for all Two-Tier paths (`CDT-TwoTier`, `CST-TwoTier`, `CFS-TwoTier`). Those paths now exist only as finite toy bridges (`FINITE_TOY_ONLY`).

## F2 — Raw Dixon commutator as a gauge Lie algebra

- **Claim:** the commutator of the 64-coordinate Dixon algebra is a Lie algebra.
- **Status:** `FALSIFIED` (Jacobi).
- **Exact result:** commutator span is 63-dimensional over Q and closed under the commutator, but Jacobi fails on 7424 triples; first witness at span indices (0,1,3).
- **Evidence:** `DixonCommutatorClosureTest`.
- **Consequence:** the raw commutator cannot be reported as a derived gauge Lie algebra.

## F3 — Uncommitted refactor destroyed verified computations (historical; repaired)

- **Observed at session start:** the working tree had 70+ compile errors and had replaced `RestrictedColorStabilizer` (348 lines) with a placeholder, `DerivedGaugeObstruction` with `return true`/`return false`, deleted `dot` operations, and replaced `RationalDixonZ2Algebra` with a duplicate octonion carrier.
- **Repair:** archived the diff to `C:\Users\dmytr\AppData\Local\Temp\opencode\sm_archive\tracked_changes.patch`; restored tracked files to committed baseline `2dda921`; quarantined non-compiling untracked scaffolding under `groupimp/docs/quarantine/2026-12-02_broken_scaffold/`.
- **Verification:** `mvn -f groupimp/pom.xml test` → 969 tests, 0 failures.
- **Do not** re-apply the archived patch wholesale.

## F4 — Placeholder “derivation” classes

- Quarantined classes hardcoded results, e.g. heat-kernel coefficients \(1,1/2,1/4\), `checkAnomaly()` returning `false`, and flows returning `Rational.ONE` regardless of input.
- These are preserved only as historical artifacts and are not compiled or treated as derivations.

## F8 — The Standard Model gauge group is not derived from CCDR

- **Claim investigated:** CCDR supplies the gauge group and the one-generation fermion representation.
- **Status:** `NOT_ESTABLISHED` as a derivation; `IMPLEMENTED_AND_VERIFIED` only as a supplied-content consistency module.
- **What is proven:** the 16 supplied left-handed Weyl states carry an exact, anomaly-free `su(3) x su(2) x u(1)` representation with the correct Casimirs, trace form, charges, and no charged gauge-invariant Dirac bilinear (`StandardModelGaugeModuleTest`).
- **What is not proven:** that these states, charges or gauge factors follow from the CCDR algebra. The historical joint representation remains `FALSIFIED` (`DerivedGaugeObstruction`, `CCDRGaugeResolutionTest`).

## F9 — CST: finite toy model, not a continuum derivation

- **Status:** `IMPLEMENTED_AND_VERIFIED` for finite posets and the Myrheim–Meyer estimator; continuum limit, causal-set dynamics and a CCDR-derived CST branch are `NOT_IMPLEMENTED`.
- **Evidence:** `FiniteCausalSetTest`, `MyrheimMeyerDimension`.
- **Limit:** the estimator is defined for manifold-like causal sets; an arbitrary finite poset need not have an integer dimension, and no sprinkling-to-manifold theorem is claimed here.

## F10 — CFS: 2×2 toy model cannot exhibit lightlike pairs

- **Status:** `IMPLEMENTED_AND_VERIFIED` for Finster's causal Lagrangian on the exactly computable 2×2, \(n=1\) case; the full causal fermion system and its continuum limit are `NOT_IMPLEMENTED`.
- **Evidence:** `FiniteCausalFermionSystemTest`.
- **Limit:** for 2×2 operators a non-real conjugate pair always has equal modulus, so lightlike separation cannot occur. The class reports only spacelike/timelike; it does not silently invent a lightlike branch.

## F11 — Finite spectral action: no curvature expansion or duality theorem

- **Status:** the heat kernel of the implemented finite operator is `PROVEN` (\(\operatorname{Tr}e^{-tD^2}=128e^{-t}\), \(a_{2n}=128\)); orientability (Hochschild cycle), Poincaré duality and a continuum Seeley–DeWitt curvature expansion are `NOT_IMPLEMENTED`.
- **Evidence:** `FiniteSpectralActionAuditTest`.
- **Limit:** because \(D^2=I\), every even moment has the same trace; the finite model cannot by itself recover \(a_2\sim\int R\) or \(a_4\). Claiming otherwise would be fabricated.

## F12 — CKM and Yukawa inputs are supplied, not derived

- **Status:** exact mathematical audits `IMPLEMENTED_AND_VERIFIED`; derivation from CCDR `NOT_ESTABLISHED`.
- **Proven:** exact unitarity and the Jarlskog identity for the standard parametrisation, and \(m_f^2=y_f^2v^2/2\) with its exact inverse (`CkmMixingAuditTest`, `StandardModelYukawaSectorTest`).
- **Not proven:** the numerical angles, CP phase, Yukawa couplings or fermion masses. They remain fitted/supplied inputs, consistent with the earlier Phase E classification.

## F13 — The E3 associator quotient is not faithful and is trivial for the octonions

- **Status:** `IMPLEMENTED_AND_VERIFIED` on finite examples; it does not reopen the full Tier-1-to-Tier-2 embedding.
- **Exact result:** a 3-dimensional witness quotients to a 2-dimensional associative algebra, but the octonion associator ideal is the whole algebra, so the octonion quotient is zero (`AssociativeQuotientTest`).
- **Consequence:** the quotient removes the associator obstruction by discarding information; it is an alternative construction, not an embedding.

## F14 — The finite propagator has no massless pole

- **Status:** the Euclidean propagator of the implemented finite operator is `PROVEN`:
  \((D^2+m^2I)^{-1}=I/(1+m^2)\) for \(m^2\ge 0\) (`FinitePropagatorAuditTest`).
- **Limit:** because \(D^2=I\), the denominator at \(m^2=0\) is \(1\), not \(0\). The finite
  model therefore has no massless pole and does not produce a continuum lightlike
  propagator. Any physical massless pole must come from additional structure, not from
  this finite \(D\).

## F5 — Chiral zero modes from the finite Dirac operator

- **Claim:** the finite Dirac operator supplies chiral zero modes.
- **Status:** `FALSIFIED`.
- **Exact result:** the implemented `D` is a sign-one involution, so \(D^2=I\), \(\operatorname{rank}D=128\), and \(\ker D=\{0\}\). No zero modes exist.
- **Evidence:** `FiniteDiracZeroModeAuditTest`.

## F6 — Fold chirality identified with Dirac grading

- **Claim:** `CCDRChiralFold` selects the chirality used by the finite Dirac triple.
- **Status:** `FALSIFIED`.
- **Exact result:** the fold selects crossed-product block parity, while `gamma` grades the octonion index. The fold-even block contains both \(\gamma=+1\) and \(\gamma=-1\) directions.
- **Evidence:** `CCDRFoldChiralityAuditTest`.

## F7 — Joint Standard Model gauge representation on the occupation module

- **Claim:** the historical construction yields \(SU(3)\times SU(2)_L\times U(1)_Y\) with correct fermion representations.
- **Status:** `FALSIFIED` (adopted from the committed historical audit, re-verified in the baseline suite).
- **Reasons:** the weak adjoint has no doublet; the proposed weak plane is not invariant; dictionary hypercharge does not commute with color; the color derivations do not commute with the finite Dirac data; the occupation module is complex dimension 8 while the color module is two copies of the 8-dim octonion module.
- **Evidence:** `CCDRGaugeResolutionTest` (18 tests), `DerivedGaugeObstruction`.

## F15 — Colour su(3) does not extend to the Two-Tier crossed product by fixing u

- **Claim:** the compact colour stabilizer \(su(3)_l\subset\operatorname{Der}(\mathbb O)\) acts on the Two-Tier crossed product by fixing the C2 generator \(u\).
- **Status:** `FALSIFIED`.
- **Exact result:** the colour stabilizer has dimension 8. \(\operatorname{Der}(\mathbb O\rtimes\mathbb Z_2)\) has dimension 7, and every one of its derivations annihilates \(u\), so restriction to the even block \(\mathbb O\) is injective with a 7-dimensional image in \(\operatorname{Der}(\mathbb O)\). The colour stabilizer cannot be contained in that 7-dimensional image.
- **Consequence:** the natural octonionic colour action does not pass to the crossed product by fixing \(u\). A different extension, if it exists, is not implemented.
- **Evidence:** `TwoTierDerivationAlgebraTest`, `OctonionDerivationAlgebraTest`.

## F16 — The full Two-Tier algebra has no nontrivial associative quotient

- **Claim:** quotienting the full Two-Tier algebra by its associator ideal leaves a nontrivial associative algebra that could serve as a Tier-2 target.
- **Status:** `FALSIFIED`.
- **Exact result:** the two-sided associator ideal generated by the witness \([i,j,l]\) closes to all 128 rational dimensions. Hence \(\operatorname{Ass}(A)=A\) and \(A/\operatorname{Ass}(A)=0\).
- **Consequence:** the E3 quotient is trivial for the full algebra, not only for the octonions. The universal associative envelope also collapses. No faithful associative quotient of the full algebra exists.
- **Evidence:** `TwoTierMultiplicationAlgebraTest`.

## F17 — A parity shortcut removes the associator obstruction

- **Claim:** because the crossed product is Z2-graded, some parity pattern of arguments forces the associator to vanish, so the obstruction is confined to a removable corner.
- **Status:** `FALSIFIED`.
- **Exact result:** all eight parity patterns EEE, EEO, EOE, EOO, OEE, OEO, OOE and OOO admit explicit nonzero associator witnesses. The full associator span is 112, with codimension 16, in both crossed-product blocks.
- **Consequence:** there is no parity shortcut. The obstruction is genuinely present throughout the algebra.
- **Evidence:** `TwoTierMultiplicationAlgebraTest`.
